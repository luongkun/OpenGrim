package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import lombok.Generated;
import native.Loader;

public class db {
   private final Map<nx, aY> K;
   private static String z;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public db() {
      long var1 = a ^ 56359654965100L;
      long var3 = var1 ^ 84631606619016L;
      String var10000 = a<"é">(-8947393710695766039L, var1);
      super();
      this.K = new EnumMap<>(nx.class);
      String var5 = var10000;

      for (nx var9 : nx.values()) {
         this.K.put(var9, new aY(this.X(new Object[]{var3}), 1.0F, false));
         if (var5 == null) {
            break;
         }
      }
   }

   public List<x5> n(nx param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/db.a J
      // 03: ldc2_w 62097001191106
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 86119094208932
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -6162485686865883577
      // 14: lload 2
      // 15: invokedynamic é (JJ)Ljava/lang/String; bsm=a/db.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: aload 0
      // 1b: aload 1
      // 1c: lload 4
      // 1e: bipush 2
      // 1f: anewarray 4
      // 22: dup_x2
      // 23: dup_x2
      // 24: pop
      // 25: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 28: bipush 1
      // 29: swap
      // 2a: aastore
      // 2b: dup_x1
      // 2c: swap
      // 2d: bipush 0
      // 2e: swap
      // 2f: aastore
      // 30: invokevirtual a/db.q ([Ljava/lang/Object;)La/aY;
      // 33: astore 7
      // 35: astore 6
      // 37: aload 7
      // 39: aload 6
      // 3b: ifnull 60
      // 3e: ifnonnull 5e
      // 41: goto 4e
      // 44: ldc2_w -6163718763397151622
      // 47: lload 2
      // 48: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/db.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: invokestatic java/util/List.of ()Ljava/util/List;
      // 51: goto 63
      // 54: ldc2_w -6163718763397151622
      // 57: lload 2
      // 58: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/db.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: aload 7
      // 60: invokevirtual a/aY.y ()Ljava/util/List;
      // 63: areturn
      // try (33 -> 37): 38 a/Pl
      // try (36 -> 44): 44 a/Pl
   }

   public native tR m();

   public native OL o(nx var1);

   public native void N(tR var1);

   public native void C(nx var1, OL var2);

   public native boolean j(nx var1);

   public native float R(nx var1);

   public native void x(nx var1, boolean var2);

   public native void Y(nx var1, float var2);

   private native void c(Object[] var1);

   private native float z(Object[] var1);

   private native List X(Object[] var1);

   private native C0E R(Object[] var1);

   private native void E(Object[] var1);

   private aY q(Object[] param1) {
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
      // 04: checkcast a/nx
      // 07: astore 2
      // 08: dup
      // 09: bipush 1
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 3
      // 12: pop
      // 13: getstatic a/db.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: ldc2_w 6872804277704325980
      // 1c: lload 3
      // 1d: invokedynamic é (JJ)Ljava/lang/String; bsm=a/db.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: astore 5
      // 24: aload 2
      // 25: aload 5
      // 27: ifnull 52
      // 2a: ifnonnull 48
      // 2d: goto 3a
      // 30: ldc2_w 6876286937846149473
      // 33: lload 3
      // 34: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/db.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aconst_null
      // 3b: goto 55
      // 3e: ldc2_w 6876286937846149473
      // 41: lload 3
      // 42: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/db.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: aload 0
      // 49: getfield a/db.K Ljava/util/Map;
      // 4c: aload 2
      // 4d: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 52: checkcast a/aY
      // 55: areturn
      // try (21 -> 25): 26 a/Pl
      // try (24 -> 32): 32 a/Pl
   }

   @Generated
   public native Map<nx, aY> A();

   public static void g(String var0) {
      z = var0;
   }

   public static String s() {
      return z;
   }

   static {
      Loader.initClass(db.class);
      _8f2ae44b3ed634b86132e656e4395b2c();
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

   private static native void _8f2ae44b3ed634b86132e656e4395b2c();
}
