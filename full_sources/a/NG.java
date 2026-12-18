package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class NG {
   private final Runnable I;
   private volatile IR h = IR.J;
   private zD k;
   private static long a;
   private static Object[] b;
   private static String[] c;

   protected NG(Runnable var1) {
      this.I = var1;
   }

   public final native IR u();

   public final native int z();

   public final native boolean i();

   public final boolean O() {
      try {
         if (this.h == IR.N) {
            return true;
         }
      } catch (Pl var1) {
         throw a(var1);
      }

      return false;
   }

   public final void O() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/NG.a J
      // 03: ldc2_w 130503840454355
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -2163168519663941287
      // 0b: lload 1
      // 0c: invokedynamic æ (JJ)[I bsm=a/NG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 38
      // 17: invokevirtual a/NG.i ()Z
      // 1a: ifne 40
      // 1d: goto 2a
      // 20: ldc2_w -2163403403029392608
      // 23: lload 1
      // 24: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/NG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: goto 38
      // 2e: ldc2_w -2163403403029392608
      // 31: lload 1
      // 32: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/NG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: getfield a/NG.I Ljava/lang/Runnable;
      // 3b: invokeinterface java/lang/Runnable.run ()V 1
      // 40: return
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 19): 20 a/Pl
   }

   protected final native void o(IR var1);

   protected final native void p(zD var1);

   static {
      Loader.initClass(NG.class);
      _67718331971ae92ed633fd912d707495();
   }

   private static native Pl a(Pl var0);

   private static native int a(long var0, long var2);

   private static native void a();

   private static native Class b(long var0, long var2);

   private static native Field a(Class var0, String var1, Class var2);

   private static native Field b(Class var0, String var1, Class var2);

   private static native Field c(long var0, long var2);

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(long var0, long var2);

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native void _67718331971ae92ed633fd912d707495();
}
