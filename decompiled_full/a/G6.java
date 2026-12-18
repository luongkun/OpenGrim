package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class G6 {
   private static boolean G;
   private static double b;
   private static nW z;
   private static nW m;
   private static nW C;
   private static final long a = odd.br(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[7];
   private static final String[] g = new String[7];

   public static void c(double param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/G6.a J
      // 03: ldc2_w 130786988523213
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -1920005559093259254
      // 0b: lload 2
      // 0c: invokedynamic ñ (JJ)[La/AY; bsm=a/G6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 4
      // 15: sipush 29030
      // 18: ldc2_w 2413722659726714932
      // 1b: lload 2
      // 1c: lxor
      // 1d: invokedynamic y (IJ)I bsm=a/G6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: putstatic a/G6.G Z
      // 25: ifnull 4e
      // 28: getstatic a/G6.b D
      // 2b: dload 0
      // 2c: dcmpl
      // 2d: ifeq 52
      // 30: goto 3d
      // 33: ldc2_w -1920221835762131392
      // 36: lload 2
      // 37: invokedynamic ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/G6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: dload 0
      // 3e: putstatic a/G6.b D
      // 41: goto 4e
      // 44: ldc2_w -1920221835762131392
      // 47: lload 2
      // 48: invokedynamic ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/G6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: aconst_null
      // 4f: putstatic a/G6.C La/nW;
      // 52: return
      // try (8 -> 20): 21 a/Pl
      // try (16 -> 27): 28 a/Pl
   }

   public static void u() {
      long var0 = a ^ 124513800612236L;
      G = (boolean)a<"y">(13648, 7070929888601193282L ^ var0);
   }

   public static void Q() {
      z = null;
      m = null;
      C = null;
   }

   public static double B() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/G6.a J
      // 03: ldc2_w 116230603860346
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w -941856671676791875
      // 0b: lload 0
      // 0c: invokedynamic ñ (JJ)[La/AY; bsm=a/G6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 2
      // 12: getstatic a/G6.G Z
      // 15: aload 2
      // 16: ifnull 45
      // 19: ifeq 39
      // 1c: goto 29
      // 1f: ldc2_w -942062459364832777
      // 22: lload 0
      // 23: invokedynamic ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/G6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: athrow
      // 29: getstatic a/G6.b D
      // 2c: goto 46
      // 2f: ldc2_w -942062459364832777
      // 32: lload 0
      // 33: invokedynamic ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/G6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: bipush 0
      // 3a: anewarray 4
      // 3d: invokestatic a/G6.l ([Ljava/lang/Object;)La/nQ;
      // 40: invokeinterface a/nQ.f ()I 1
      // 45: i2d
      // 46: dreturn
      // try (8 -> 12): 13 a/Pl
      // try (11 -> 19): 19 a/Pl
   }

   public static nW y() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/G6.a J
      // 03: ldc2_w 89237874073651
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w -313876726942954764
      // 0b: lload 0
      // 0c: invokedynamic ñ (JJ)[La/AY; bsm=a/G6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 2
      // 12: getstatic a/G6.G Z
      // 15: ifeq 63
      // 18: getstatic a/G6.C La/nW;
      // 1b: aload 2
      // 1c: ifnull 62
      // 1f: goto 2c
      // 22: ldc2_w -314082435039625026
      // 25: lload 0
      // 26: invokedynamic ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/G6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: ifnonnull 5f
      // 2f: goto 3c
      // 32: ldc2_w -314082435039625026
      // 35: lload 0
      // 36: invokedynamic ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/G6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: getstatic a/G6.b D
      // 3f: bipush 1
      // 40: anewarray 4
      // 43: dup_x2
      // 44: dup_x2
      // 45: pop
      // 46: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 49: bipush 0
      // 4a: swap
      // 4b: aastore
      // 4c: invokestatic a/G6.f ([Ljava/lang/Object;)La/nW;
      // 4f: putstatic a/G6.C La/nW;
      // 52: goto 5f
      // 55: ldc2_w -314082435039625026
      // 58: lload 0
      // 59: invokedynamic ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/G6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: getstatic a/G6.C La/nW;
      // 62: areturn
      // 63: getstatic a/G6.m La/nW;
      // 66: aload 2
      // 67: ifnull aa
      // 6a: ifnonnull a7
      // 6d: goto 7a
      // 70: ldc2_w -314082435039625026
      // 73: lload 0
      // 74: invokedynamic ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/G6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: athrow
      // 7a: bipush 0
      // 7b: anewarray 4
      // 7e: invokestatic a/G6.l ([Ljava/lang/Object;)La/nQ;
      // 81: invokeinterface a/nQ.f ()I 1
      // 86: i2d
      // 87: bipush 1
      // 88: anewarray 4
      // 8b: dup_x2
      // 8c: dup_x2
      // 8d: pop
      // 8e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 91: bipush 0
      // 92: swap
      // 93: aastore
      // 94: invokestatic a/G6.f ([Ljava/lang/Object;)La/nW;
      // 97: putstatic a/G6.m La/nW;
      // 9a: goto a7
      // 9d: ldc2_w -314082435039625026
      // a0: lload 0
      // a1: invokedynamic ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/G6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: athrow
      // a7: getstatic a/G6.m La/nW;
      // aa: areturn
      // try (8 -> 13): 14 a/Pl
      // try (10 -> 19): 20 a/Pl
      // try (18 -> 36): 37 a/Pl
      // try (43 -> 47): 48 a/Pl
      // try (46 -> 68): 69 a/Pl
   }

   public static nW L() {
      long var0 = a ^ 84397787290272L;
      AY[] var2 = b<"ñ">(-9135552752361607065L, var0);

      try {
         if (var2 == null) {
            return z;
         }

         if (z != null) {
            return z;
         }
      } catch (Pl var4) {
         throw b<"ñ">(var4, -9135769155126986195L, var0);
      }

      nQ var3 = l(new Object[0]);
      z = new nW(var3.s(), var3.T());
      return z;
   }

   private static nW f(Object[] var0) {
      nQ var3 = l(new Object[0]);
      return z(var3.s(), var3.T(), (Double)var0[0]);
   }

   public static nW z(double var0, double var2, double var4) {
      return new nW((float)(var0 / var4), (float)(var2 / var4));
   }

   public static C0B f() {
      long var0 = a ^ 132162853660664L;
      long var2 = var0 ^ 96377448733970L;
      return i(new Object[]{y(), var2});
   }

   public static C0B f(double var0) {
      return new C0B(Q(var0), s(var0));
   }

   public static float Q(double var0) {
      long var2 = a ^ 69583152735266L;
      long var4 = var2 ^ 131417718864788L;
      Object[] var10003 = new Object[]{null, (float)(l(new Object[0]).s() / var0)};
      var10003[0] = var4;
      return r(var10003);
   }

   public static float s(double var0) {
      long var2 = a ^ 48639743778910L;
      long var4 = var2 ^ 2169364197383L;
      float var10000 = (float)(l(new Object[0]).T() / var0);
      Object[] var10003 = new Object[]{null, var4};
      var10003[0] = var10000;
      return W(var10003);
   }

   private static C0B i(Object[] var0) {
      nW var1 = (nW)var0[0];
      long var2 = (Long)var0[1];
      var2 = a ^ var2;
      long var4 = var2 ^ 69207817629989L;
      long var6 = var2 ^ 101135683731146L;
      Object[] var10005 = new Object[]{null, var1.sY()};
      var10005[0] = var6;
      float var10002 = r(var10005);
      float var10003 = var1.s8();
      Object[] var10006 = new Object[]{null, var4};
      var10006[0] = var10003;
      return new C0B(var10002, W(var10006));
   }

   private static float r(Object[] var0) {
      long var2 = (Long)var0[0];
      float var1 = (Float)var0[1];
      var2 = a ^ var2;
      long var4 = var2 ^ 29624558553203L;
      nQ var6 = l(new Object[0]);
      double var10000 = var6.X() * var1;
      int var10001 = var6.z();
      Object[] var10005 = new Object[]{null, null, var6.s()};
      var10005[1] = var4;
      var10005[0] = var10001;
      return (float)(var10000 / f(var10005));
   }

   private static float W(Object[] var0) {
      long var1 = (Long)var0[1];
      float var3 = (Float)var0[0];
      var1 = a ^ var1;
      long var4 = var1 ^ 140717333153692L;
      nQ var6 = l(new Object[0]);
      double var10000 = var6.f() * var3;
      int var10001 = var6.o();
      Object[] var10005 = new Object[]{null, null, var6.T()};
      var10005[1] = var4;
      var10005[0] = var10001;
      return (float)(var10000 / f(var10005));
   }

   private static int f(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 4
      // 0c: dup
      // 0d: bipush 1
      // 0e: aaload
      // 0f: checkcast java/lang/Long
      // 12: invokevirtual java/lang/Long.longValue ()J
      // 15: lstore 1
      // 16: pop
      // 17: getstatic a/G6.a J
      // 1a: lload 1
      // 1b: lxor
      // 1c: lstore 1
      // 1d: ldc2_w -3723665656656839422
      // 20: lload 1
      // 21: invokedynamic ñ (JJ)[La/AY; bsm=a/G6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: astore 5
      // 28: iload 4
      // 2a: aload 5
      // 2c: ifnull 59
      // 2f: ifle 4c
      // 32: goto 3f
      // 35: ldc2_w -3723873639138969784
      // 38: lload 1
      // 39: invokedynamic ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/G6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: iload 4
      // 41: ireturn
      // 42: ldc2_w -3723873639138969784
      // 45: lload 1
      // 46: invokedynamic ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/G6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: aload 0
      // 4d: bipush 2
      // 4e: aaload
      // 4f: checkcast java/lang/Integer
      // 52: invokevirtual java/lang/Integer.intValue ()I
      // 55: bipush 1
      // 56: invokestatic java/lang/Math.max (II)I
      // 59: ireturn
      // try (22 -> 26): 27 a/Pl
      // try (25 -> 33): 33 a/Pl
   }

   private static nQ l(Object[] var0) {
      return ia.N().J();
   }

   static {
      long var11 = a ^ 136015642347284L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = "9\nbK³Óo:ü\u0006\u0086Úy\u0018[ù";
      int var5 = "9\nbK³Óo:ü\u0006\u0086Úy\u0018[ù".length();
      byte var2 = 0;

      do {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         var10001 = var3++;
         long var8 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte[] var10 = var0.doFinal(
            new byte[]{
               (byte)(var8 >>> 56),
               (byte)(var8 >>> 48),
               (byte)(var8 >>> 40),
               (byte)(var8 >>> 32),
               (byte)(var8 >>> 24),
               (byte)(var8 >>> 16),
               (byte)(var8 >>> 8),
               (byte)var8
            }
         );
         long var10004 = (var10[0] & 255L) << 56
            | (var10[1] & 255L) << 48
            | (var10[2] & 255L) << 40
            | (var10[3] & 255L) << 32
            | (var10[4] & 255L) << 24
            | (var10[5] & 255L) << 16
            | (var10[6] & 255L) << 8
            | var10[7] & 255L;
         byte var14 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      c = var6;
      d = new ConcurrentHashMap();
      G = (boolean)a<"y">(13648, 7070923883621455322L ^ var11);
      b = 1.0;
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31752;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = d.get(var14);
      if (var10000 != null) {
         return (Integer)var10000;
      }

      byte[] var4 = new byte[]{
         (byte)(var1 >>> 56),
         (byte)(var1 >>> 48),
         (byte)(var1 >>> 40),
         (byte)(var1 >>> 32),
         (byte)(var1 >>> 24),
         (byte)(var1 >>> 16),
         (byte)(var1 >>> 8),
         (byte)var1
      };
      long var5 = c[var3];
      byte[] var7 = new byte[]{
         (byte)(var5 >>> 56),
         (byte)(var5 >>> 48),
         (byte)(var5 >>> 40),
         (byte)(var5 >>> 32),
         (byte)(var5 >>> 24),
         (byte)(var5 >>> 16),
         (byte)(var5 >>> 8),
         (byte)var5
      };
      Long var8 = Thread.currentThread().threadId();
      Object[] var9 = (Object[])e.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/G6", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = d.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int a(int var0, long var1, int var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/G6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 3;
         case 1 -> 54;
         case 2 -> 16;
         case 3 -> 34;
         case 4 -> 15;
         case 5 -> 27;
         case 6 -> 33;
         case 7 -> 30;
         case 8 -> 17;
         case 9 -> 18;
         case 10 -> 6;
         case 11 -> 4;
         case 12 -> 25;
         case 13 -> 47;
         case 14 -> 19;
         case 15 -> 20;
         case 16 -> 40;
         case 17 -> 42;
         case 18 -> 26;
         case 19 -> 50;
         case 20 -> 29;
         case 21 -> 37;
         case 22 -> 28;
         case 23 -> 61;
         case 24 -> 38;
         case 25 -> 9;
         case 26 -> 58;
         case 27 -> 46;
         case 28 -> 35;
         case 29 -> 7;
         case 30 -> 21;
         case 31 -> 31;
         case 32 -> 56;
         case 33 -> 11;
         case 34 -> 22;
         case 35 -> 39;
         case 36 -> 48;
         case 37 -> 1;
         case 38 -> 59;
         case 39 -> 53;
         case 40 -> 5;
         case 41 -> 63;
         case 42 -> 36;
         case 43 -> 14;
         case 44 -> 55;
         case 45 -> 62;
         case 46 -> 43;
         case 47 -> 8;
         case 48 -> 32;
         case 49 -> 0;
         case 50 -> 49;
         case 51 -> 10;
         case 52 -> 60;
         case 53 -> 12;
         case 54 -> 45;
         case 55 -> 13;
         case 56 -> 52;
         case 57 -> 24;
         case 58 -> 23;
         case 59 -> 57;
         case 60 -> 51;
         case 61 -> 44;
         case 62 -> 2;
         default -> 41;
      };
      int[] var7 = new int[6];

      for (int var8 = 0; var8 < 6; var8++) {
         int var9 = 7 * (5 - var8);
         int var10 = (int)(var0 >>> var9 & 127L);
         var10 -= var6;
         if (var10 < 0) {
            var10 += 128;
         }

         var7[var8] = var10;
      }

      char[] var13 = ((String)var5).toCharArray();

      for (int var14 = 0; var14 < var13.length; var14++) {
         int var16 = var7[var14 % var7.length];
         if (var16 == 0) {
            break;
         }

         var13[var14] = (char)(var13[var14] ^ var16);
      }

      g[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      f[0] = "/zs\f";
      f[1] = "\u0014]\u0018P$\nt";
      f[2] = ">}5R";
      f[3] = "n-~\u000e";
      f[4] = "r\u001cy(o)y\u0013hg\u000e'r\u0018l=";
      f[5] = "\u001c\u0016Ke*oJ\u001aOvT`%I[.ovB\u000bNnk\t\u001f\u001e\r.+n]\u000bM*T";
      f[6] = "tpw\u0006NAp%1zy\"sst\u0015\n[-,h\u001a3";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, G6.class.getClassLoader());
            f[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = b(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  f[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(300410478143572L, 0L);
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
      label33:
      for (Method var8 : var0.getDeclaredMethods()) {
         if (var8.getName().equals(var1) && var8.getReturnType() == var2) {
            Class[] var9 = var8.getParameterTypes();
            if (var9.length == var3) {
               for (int var10 = 0; var10 < var3; var10++) {
                  if (var9[var10] != var4[var10]) {
                     continue label33;
                  }
               }

               return var8;
            }
         }
      }

      return null;
   }

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = b(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      int var11 = -1;
      int var12 = var9;

      do {
         var11++;
         var12++;
      } while ((var12 = var6.indexOf(8, var12)) > -1);

      int var13;
      Class[] var14 = new Class[var13 = var11 - 1];
      Class var15 = null;
      var12 = var9 + 1;

      for (int var16 = 0; var16 < var11; var16++) {
         int var17 = var6.indexOf(8, var12);
         var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = a(var23, var10, var15, var13, var14);
         if (var26 != null) {
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(300410478143572L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = b(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  f[var4] = new SimpleImmutableEntry<>(var19, var8);
                  return var19;
               }
            }
         }

         if (var23.getName().equals("java.lang.Object")) {
            StringBuffer var28 = new StringBuffer();
            var28.append("NoSuchMethodException in ").append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
            int var29 = 0;

            while (var29 < var13) {
               var28.append(var14[var29].getName());
               if (++var29 < var13) {
                  var28.append(", ");
               }
            }

            var28.append(')');
            throw new RuntimeException(var28.toString());
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(300410478143572L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 238 && var8 != 'U' && var8 != 228 && var8 != 'C') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 249) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 241) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 238) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'U') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 228) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments(var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append(" : ")
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : " null "))
            .append(" : ")
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/G6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
