package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import lombok.Generated;
import native.Loader;

public class gt {
   private final Map<Class<? extends xC>, xC> F = new LinkedHashMap<>();
   private final ClassValue<xC> p = new s8(this);
   private static boolean x;
   private static long a;
   private static String b;
   private static Object[] c;
   private static String[] d;

   public native void R();

   private native void R(Object[] var1);

   @EventHandler(priority = Priority.CRITICAL)
   public void S(Yh param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/gt.a J
      // 003: ldc2_w 82536393780294
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 28082038104910
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: ldc2_w -6304633196603133527
      // 014: lload 2
      // 015: invokedynamic ¥ (JJ)[I bsm=a/gt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: astore 6
      // 01c: ldc2_w -6301547931746261253
      // 01f: lload 2
      // 020: invokedynamic ¥ (JJ)La/CNx; bsm=a/gt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 025: invokevirtual a/CNx.y ()Z
      // 028: ifeq 036
      // 02b: return
      // 02c: ldc2_w -6301621145031848115
      // 02f: lload 2
      // 030: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/gt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: athrow
      // 036: aload 1
      // 037: ldc2_w -6303975533708975368
      // 03a: lload 2
      // 03b: invokedynamic Ä (Ljava/lang/Object;JJ)La/LD; bsm=a/gt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: astore 7
      // 042: aload 1
      // 043: ldc2_w -6301415172311630629
      // 046: lload 2
      // 047: invokedynamic Ä (Ljava/lang/Object;JJ)La/fS; bsm=a/gt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: astore 8
      // 04e: aload 0
      // 04f: aload 6
      // 051: ifnull 0aa
      // 054: aload 7
      // 056: aload 8
      // 058: lload 4
      // 05a: bipush 3
      // 05b: anewarray 4
      // 05e: dup_x2
      // 05f: dup_x2
      // 060: pop
      // 061: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 064: bipush 2
      // 065: swap
      // 066: aastore
      // 067: dup_x1
      // 068: swap
      // 069: bipush 1
      // 06a: swap
      // 06b: aastore
      // 06c: dup_x1
      // 06d: swap
      // 06e: bipush 0
      // 06f: swap
      // 070: aastore
      // 071: invokevirtual a/gt.W ([Ljava/lang/Object;)Z
      // 074: ifeq 08f
      // 077: goto 084
      // 07a: ldc2_w -6301621145031848115
      // 07d: lload 2
      // 07e: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/gt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: athrow
      // 084: return
      // 085: ldc2_w -6301621145031848115
      // 088: lload 2
      // 089: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/gt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: ldc2_w -6304488063378851486
      // 092: lload 2
      // 093: invokedynamic ¥ (JJ)La/ia; bsm=a/gt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: ldc2_w -6304474660010930873
      // 09b: lload 2
      // 09c: invokedynamic Ä (Ljava/lang/Object;JJ)La/eq; bsm=a/gt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: ldc2_w -6304241749505540303
      // 0a4: lload 2
      // 0a5: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/gt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: instanceof a/lK
      // 0ad: ifeq 0bb
      // 0b0: return
      // 0b1: ldc2_w -6301621145031848115
      // 0b4: lload 2
      // 0b5: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/gt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: athrow
      // 0bb: aload 7
      // 0bd: getstatic a/LD.z La/LD;
      // 0c0: if_acmpne 0f8
      // 0c3: ldc2_w -6304147279492367986
      // 0c6: lload 2
      // 0c7: invokedynamic ¥ (JJ)La/UY; bsm=a/gt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: aload 8
      // 0ce: invokevirtual a/UY.W (La/fS;)Z
      // 0d1: aload 6
      // 0d3: ifnull 0f6
      // 0d6: goto 0e3
      // 0d9: ldc2_w -6301621145031848115
      // 0dc: lload 2
      // 0dd: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/gt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: athrow
      // 0e3: ifeq 0f8
      // 0e6: goto 0f3
      // 0e9: ldc2_w -6301621145031848115
      // 0ec: lload 2
      // 0ed: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/gt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: athrow
      // 0f3: invokestatic a/yJ.Y ()Z
      // 0f6: pop
      // 0f7: return
      // 0f8: ldc2_w -6304611158893209255
      // 0fb: lload 2
      // 0fc: invokedynamic À (JJ)La/mx; bsm=a/gt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: ldc2_w -6304300408320026255
      // 104: lload 2
      // 105: invokedynamic Ä (Ljava/lang/Object;JJ)La/CE2; bsm=a/gt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: ifnonnull 118
      // 10d: return
      // 10e: ldc2_w -6301621145031848115
      // 111: lload 2
      // 112: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/gt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: ldc2_w -6301547931746261253
      // 11b: lload 2
      // 11c: invokedynamic ¥ (JJ)La/CNx; bsm=a/gt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: aload 8
      // 123: aload 7
      // 125: invokevirtual a/CNx.V (La/fS;La/LD;)V
      // 128: return
      // try (14 -> 20): 20 java/lang/IllegalStateException
      // try (34 -> 61): 62 java/lang/IllegalStateException
      // try (37 -> 67): 67 java/lang/IllegalStateException
      // try (80 -> 83): 83 java/lang/IllegalStateException
      // try (87 -> 97): 98 java/lang/IllegalStateException
      // try (90 -> 103): 104 java/lang/IllegalStateException
      // try (111 -> 119): 119 java/lang/IllegalStateException
   }

   private native boolean W(Object[] var1);

   public native void N(xC var1);

   public native void W(xC var1, iD var2);

   public List<xC> e(Predicate<xC> var1) {
      return this.F.values().stream().filter(var1).toList();
   }

   public <T extends xC> T m(Class<T> var1) {
      return (T)var1.cast(this.p.get(var1));
   }

   @Generated
   public native Map<Class<? extends xC>, xC> L();

   @Generated
   public ClassValue<xC> m() {
      return this.p;
   }

   public static void h(boolean var0) {
      x = var0;
   }

   public static boolean n() {
      return x;
   }

   public static boolean T() {
      boolean var0 = n();
      return !var0;
   }

   static {
      Loader.initClass(gt.class);
      _3728518d9df9ce5e89ab475f43c199ae();
   }

   private static native Exception a(Exception var0);

   private static native String a(byte[] var0);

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

   private static native void _3728518d9df9ce5e89ab475f43c199ae();
}
