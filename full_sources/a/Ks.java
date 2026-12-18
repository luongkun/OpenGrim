package a;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.AbstractMap.SimpleImmutableEntry;
import native.Loader;

public class Ks {
   private static Map<RenderPipeline, dv> x;
   private static Set<dv> y;
   private static Set<RenderPipeline> R;
   private static long a;
   private static long b;
   private static Object[] c;
   private static String[] d;

   public static native void P(RenderPipeline var0, dv var1);

   public static native void Y(RenderPipeline var0, RenderPipeline var1);

   public static void c(RenderPipeline param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Ks.a J
      // 03: ldc2_w 134057272031356
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 1503526707490217782
      // 0b: lload 1
      // 0c: invokedynamic b (JJ)Z bsm=a/Ks.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: getstatic a/Ks.R Ljava/util/Set;
      // 15: aload 0
      // 16: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 1b: iload 3
      // 1c: ifne 45
      // 1f: ifne 48
      // 22: goto 2f
      // 25: ldc2_w 1503591317766927430
      // 28: lload 1
      // 29: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/Ks.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: getstatic a/Ks.x Ljava/util/Map;
      // 32: aload 0
      // 33: invokeinterface java/util/Map.containsKey (Ljava/lang/Object;)Z 2
      // 38: goto 45
      // 3b: ldc2_w 1503591317766927430
      // 3e: lload 1
      // 3f: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/Ks.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: ifne 49
      // 48: return
      // 49: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 4c: aload 0
      // 4d: invokevirtual com/mojang/blaze3d/systems/GpuDevice.precompilePipeline (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)Lcom/mojang/blaze3d/pipeline/CompiledRenderPipeline;
      // 50: astore 4
      // 52: iload 3
      // 53: ifne 99
      // 56: aload 4
      // 58: invokeinterface com/mojang/blaze3d/pipeline/CompiledRenderPipeline.isValid ()Z 1
      // 5d: ifne 8f
      // 60: goto 6d
      // 63: ldc2_w 1503591317766927430
      // 66: lload 1
      // 67: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/Ks.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: new java/lang/IllegalStateException
      // 70: dup
      // 71: aload 0
      // 72: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline.getLocation ()Lnet/minecraft/resources/Identifier;
      // 75: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 78: pop
      // 79: aconst_null
      // 7a: aload 0
      // 7b: invokevirtual com/mojang/blaze3d/pipeline/RenderPipeline.getLocation ()Lnet/minecraft/resources/Identifier;
      // 7e: invokestatic a/c0.S (Lnet/minecraft/resources/Identifier;)Ljava/lang/IllegalArgumentException;
      // 81: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 84: athrow
      // 85: ldc2_w 1503591317766927430
      // 88: lload 1
      // 89: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/Ks.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: athrow
      // 8f: getstatic a/Ks.R Ljava/util/Set;
      // 92: aload 0
      // 93: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 98: pop
      // 99: return
      // try (8 -> 14): 15 java/lang/IllegalStateException
      // try (13 -> 22): 23 java/lang/IllegalStateException
      // try (33 -> 38): 39 java/lang/IllegalStateException
      // try (35 -> 55): 55 java/lang/IllegalStateException
   }

   public static native void d();

   public static void R() {
      long var0 = a ^ 50006018237778L;
      long var2 = var0 ^ 65424532299417L;
      boolean var10000 = a<"b">(717142188192186904L, var0);
      Iterator var5 = y.iterator();
      boolean var4 = var10000;

      while (var5.hasNext()) {
         dv var6 = (dv)var5.next();
         a<"G">(var6, new Object[]{var2}, 716967789252293762L, var0);
         if (var4) {
            break;
         }
      }
   }

   public static native void K();

   static {
      Loader.initClass(Ks.class);
      _aef6858b5bea0103623a00cee2038073();
   }

   private static native IllegalStateException a(IllegalStateException var0);

   private static native int a(long var0, long var2);

   private static native void a();

   private static native Class b(long var0, long var2);

   private static native Field a(Class var0, String var1, Class var2);

   private static native Field b(Class var0, String var1, Class var2);

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var13, var8);
                  return var13;
               }
            }
         }

         if (var12.getName().equals("java.lang.Object")) {
            StringBuffer var19 = new StringBuffer();
            var19.append("NoSuchFieldException in ").append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
            throw new RuntimeException(var19.toString());
         }

         var12 = var12.getSuperclass();
         if (var12 == null) {
            var12 = b(518823338778500L, 0L);
         }
      }
   }

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(long var0, long var2);

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native void _aef6858b5bea0103623a00cee2038073();
}
