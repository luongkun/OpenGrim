package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

class jH {
   private int l;
   private static long a;
   private static Object[] b;
   private static String[] c;

   private jH(int var1) {
      this.l = Math.max(0, var1);
   }

   private native int Y(Object[] var1);

   private void n(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/jH.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -3260625538939724110
      // 15: lload 2
      // 16: invokedynamic J (JJ)[La/AY; bsm=a/jH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 0
      // 1e: aload 4
      // 20: ifnonnull 44
      // 23: getfield a/jH.l I
      // 26: ifle 4d
      // 29: goto 36
      // 2c: ldc2_w -3260852605655074971
      // 2f: lload 2
      // 30: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/jH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: goto 44
      // 3a: ldc2_w -3260852605655074971
      // 3d: lload 2
      // 3e: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/jH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: athrow
      // 44: dup
      // 45: getfield a/jH.l I
      // 48: bipush 1
      // 49: isub
      // 4a: putfield a/jH.l I
      // 4d: return
      // try (16 -> 21): 22 a/Pl
      // try (19 -> 27): 28 a/Pl
   }

   private boolean f(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      AY[] var4 = a<"J">(-5024643199784372663L, var2);

      try {
         if (var4 != null) {
            return (boolean)this.l;
         }

         if (this.l <= 0) {
            return true;
         }
      } catch (Pl var5) {
         throw a<"J">(var5, -5024873501678444642L, var2);
      }

      return false;
   }

   static {
      Loader.initClass(jH.class);
      _b9b0313d60820b8c55d0eee100be05a0();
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

   private static native void _b9b0313d60820b8c55d0eee100be05a0();
}
