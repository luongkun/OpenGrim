package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import lombok.Generated;
import native.Loader;

public class Rp {
   private wX f;
   private mz I;
   private iq x;
   private static String[] Z;
   private static long a;
   private static Object[] b;
   private static String[] c;

   @Generated
   public native void N(wX var1);

   @Generated
   public native void q(mz var1);

   @Generated
   public native void I(iq var1);

   @Generated
   public native wX H();

   @Generated
   public native mz U();

   @Generated
   public native iq E();

   @Generated
   public Rp(wX param1, mz param2, iq param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Rp.a J
      // 03: ldc2_w 129923951512672
      // 06: lxor
      // 07: lstore 4
      // 09: aload 0
      // 0a: invokespecial java/lang/Object.<init> ()V
      // 0d: ldc2_w 2137693370554499110
      // 10: lload 4
      // 12: invokedynamic Ï (JJ)[Ljava/lang/String; bsm=a/Rp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17: aload 0
      // 18: aload 1
      // 19: putfield a/Rp.f La/wX;
      // 1c: astore 6
      // 1e: aload 0
      // 1f: aload 2
      // 20: putfield a/Rp.I La/mz;
      // 23: aload 0
      // 24: aload 3
      // 25: putfield a/Rp.x La/iq;
      // 28: aload 6
      // 2a: ifnull 62
      // 2d: ldc2_w 2137543854598512521
      // 30: lload 4
      // 32: invokedynamic Ï (JJ)Z bsm=a/Rp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: ifeq 57
      // 3a: goto 48
      // 3d: ldc2_w 2137651822884015124
      // 40: lload 4
      // 42: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/Rp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: bipush 0
      // 49: goto 58
      // 4c: ldc2_w 2137651822884015124
      // 4f: lload 4
      // 51: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/Rp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: bipush 1
      // 58: ldc2_w 2137797287337654702
      // 5b: lload 4
      // 5d: invokedynamic Ï (ZJJ)V bsm=a/Rp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: return
      // try (13 -> 25): 26 a/Pl
      // try (21 -> 32): 32 a/Pl
   }

   public static void y(String[] var0) {
      Z = var0;
   }

   public static String[] V() {
      return Z;
   }

   static {
      Loader.initClass(Rp.class);
      _48b8a52aa9cdc878d361bfa69cddaeee();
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

   private static native void _48b8a52aa9cdc878d361bfa69cddaeee();
}
