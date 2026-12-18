package capture;

import java.io.File;
import java.lang.instrument.ClassFileTransformer;
import java.lang.instrument.Instrumentation;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.ProtectionDomain;
import java.util.HashSet;
import java.util.Set;
import java.util.jar.JarFile;

import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;

/**
 * Premain agent: for every target class (from grim.capture.targets file,
 * dotted names, one per line, tab-separated extra columns allowed), injects
 * at the entry of every non-native method that takes long parameters a call
 * to Capture.record(...) for each long argument.
 *
 * This captures the runtime salt parameters that native factory methods pass
 * into private constructors / decoder helpers - the values needed to finish
 * decoding the remaining encrypted literals offline.
 */
public final class CaptureAgent {

    private CaptureAgent() { }

    public static void premain(String args, Instrumentation inst) {
        try {
            appendAsmJars(inst);
            // NOTE: do NOT append ASM (or this jar) to the bootstrap loader:
            // Fabric's LibClassifier aborts startup when ASM is bootstrap-visible
            // ("missing loader library ASM"). Instead, Transformer defines
            // capture.Capture directly into each target class's own loader
            // (Knot) at transform time - see ensureCaptureDefined.
            Set<String> targets = readTargets();
            System.err.println("[grim-capture] targets=" + targets.size());
            inst.addTransformer(new Transformer(targets), false);
        } catch (Throwable t) {
            System.err.println("[grim-capture] premain failed: " + t);
        }
    }

    private static void appendAsmJars(Instrumentation inst) {
        String base = System.getProperty("grim.asm.dir");
        if (base == null) {
            String appdata = System.getenv("APPDATA");
            base = appdata + File.separator + ".minecraft" + File.separator
                    + "libraries" + File.separator + "org" + File.separator + "ow2"
                    + File.separator + "asm";
        }
        String[] arts = {"asm", "asm-tree", "asm-commons", "asm-analysis", "asm-util"};
        for (String art : arts) {
            File dir = new File(base, art);
            File[] vers = dir.listFiles(File::isDirectory);
            if (vers == null) continue;
            for (File v : vers) {
                File jar = new File(v, art + "-" + v.getName() + ".jar");
                if (jar.isFile()) {
                    try {
                        inst.appendToSystemClassLoaderSearch(new JarFile(jar));
                        System.err.println("[grim-capture] asm: " + jar);
                    } catch (Exception e) {
                        System.err.println("[grim-capture] asm jar failed " + jar + ": " + e);
                    }
                    break;
                }
            }
        }
    }

    private static Set<String> readTargets() throws Exception {
        String path = System.getProperty("grim.capture.targets");
        Set<String> targets = new HashSet<>();
        if (path == null) return targets;
        for (String line : Files.readAllLines(Paths.get(path), StandardCharsets.UTF_8)) {
            String name = line.split("\t")[0].trim().replace('.', '/');
            if (!name.isEmpty() && name.charAt(0) == '﻿') name = name.substring(1);
            if (!name.isEmpty()) targets.add(name);
        }
        return targets;
    }

    public static final class Transformer implements ClassFileTransformer {
        private final Set<String> targets;

        public Transformer(Set<String> targets) {
            this.targets = targets;
        }

        /**
         * Define capture.Capture into the target class's loader (Knot), so the
         * injected record() calls resolve. Requires
         * --add-opens java.base/java.lang=ALL-UNNAMED for reflective defineClass.
         */
        private void ensureCaptureDefined(ClassLoader loader) {
            if (loader == null) return;
            try {
                loader.loadClass("capture.Capture");
                return;
            } catch (Throwable ignored) { }
            synchronized (loader) {
                try {
                    loader.loadClass("capture.Capture");
                    return;
                } catch (Throwable ignored) { }
                try {
                    byte[] capBytes;
                    try (java.io.InputStream in = CaptureAgent.class
                            .getResourceAsStream("/capture/Capture.class")) {
                        capBytes = in.readAllBytes();
                    }
                    java.lang.reflect.Method def = ClassLoader.class.getDeclaredMethod(
                            "defineClass", String.class, byte[].class, int.class, int.class);
                    def.setAccessible(true);
                    def.invoke(loader, "capture.Capture", capBytes, 0, capBytes.length);
                    System.err.println("[grim-capture] defined capture.Capture into " + loader);
                } catch (Throwable t) {
                    System.err.println("[grim-capture] could not define capture.Capture: " + t);
                }
            }
        }

        @Override
        public byte[] transform(ClassLoader loader, String className, Class<?> classBeingRedefined,
                                 ProtectionDomain domain, byte[] bytes) {
            if (className == null || !targets.contains(className)) return null;
            try {
                ensureCaptureDefined(loader);
                ClassReader cr = new ClassReader(bytes);
                ClassWriter cw = new ClassWriter(cr, ClassWriter.COMPUTE_MAXS);
                ClassVisitor cv = new ClassVisitor(Opcodes.ASM9, cw) {
                    @Override
                    public MethodVisitor visitMethod(int access, String name, String desc,
                                                     String sig, String[] exc) {
                        MethodVisitor mv = super.visitMethod(access, name, desc, sig, exc);
                        if (mv == null) return null;
                        if ((access & (Opcodes.ACC_NATIVE | Opcodes.ACC_ABSTRACT)) != 0) return mv;
                        Type[] params = Type.getArgumentTypes(desc);
                        boolean anyLong = false;
                        for (Type t : params) if (t.getSort() == Type.LONG) { anyLong = true; break; }
                        if (!anyLong) return mv;
                        final boolean isStatic = (access & Opcodes.ACC_STATIC) != 0;
                        final String clsName = className;
                        return new MethodVisitor(Opcodes.ASM9, mv) {
                            @Override
                            public void visitCode() {
                                super.visitCode();
                                int slot = isStatic ? 0 : 1;
                                int ordinal = 0;
                                for (Type t : params) {
                                    if (t.getSort() == Type.LONG) {
                                        mv.visitLdcInsn(clsName);
                                        mv.visitLdcInsn(name);
                                        mv.visitLdcInsn(desc);
                                        mv.visitLdcInsn(ordinal);
                                        mv.visitVarInsn(Opcodes.LLOAD, slot);
                                        mv.visitMethodInsn(Opcodes.INVOKESTATIC,
                                                "capture/Capture", "record",
                                                "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJ)V",
                                                false);
                                        ordinal++;
                                    }
                                    slot += t.getSize();
                                }
                            }

                            @Override
                            public void visitMaxs(int maxStack, int maxLocals) {
                                super.visitMaxs(Math.max(maxStack, 8), maxLocals);
                            }
                        };
                    }
                };
                cr.accept(cv, 0);
                System.err.println("[grim-capture] transformed " + className);
                return cw.toByteArray();
            } catch (Throwable t) {
                System.err.println("[grim-capture] transform failed " + className + ": " + t);
                return null;
            }
        }
    }
}
