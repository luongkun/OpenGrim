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
import org.jspecify.annotations.Nullable;

public class Qe {
   private final String I;
   private final @Nullable String p;
   private @Nullable Map<String, Qe> C;
   private long X;
   private long T;
   private long O;
   private long P;
   private long B;
   private long z;
   private long u;
   private long l;
   private long j;
   private boolean c;
   private static AY[] K;
   private static final long a = odd.uO(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final long f;
   private static final Object[] g = new Object[9];
   private static final String[] h = new String[9];

   Qe(String var1, @Nullable String var2) {
      this.I = var1;
      this.p = var2;
   }

   String N(Object[] var1) {
      return this.I;
   }

   @Nullable String B(Object[] var1) {
      return this.p;
   }

   @Nullable Qe b(Object[] param1) {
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
      // 0a: lstore 3
      // 0b: pop
      // 0c: getstatic a/Qe.a J
      // 0f: lload 3
      // 10: lxor
      // 11: lstore 3
      // 12: ldc2_w -387420043643657633
      // 15: lload 3
      // 16: invokedynamic b (JJ)[La/AY; bsm=a/Qe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 5
      // 1d: aload 0
      // 1e: aload 5
      // 20: ifnonnull 58
      // 23: getfield a/Qe.C Ljava/util/Map;
      // 26: lload 3
      // 27: ldc2_w 576515438119843324
      // 2a: lcmp
      // 2b: ifgt 50
      // 2e: ifnonnull 4c
      // 31: goto 3e
      // 34: ldc2_w -388398345735697531
      // 37: lload 3
      // 38: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: aconst_null
      // 3f: goto 5b
      // 42: ldc2_w -388398345735697531
      // 45: lload 3
      // 46: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: aload 0
      // 4d: getfield a/Qe.C Ljava/util/Map;
      // 50: aload 1
      // 51: bipush 1
      // 52: aaload
      // 53: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 58: checkcast a/Qe
      // 5b: areturn
      // try (16 -> 25): 26 a/Pl
      // try (19 -> 32): 32 a/Pl
   }

   void n(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 4
      // 0c: pop
      // 0d: getstatic a/Qe.a J
      // 10: lload 4
      // 12: lxor
      // 13: lstore 4
      // 15: ldc2_w 1960391133795255284
      // 18: lload 4
      // 1a: invokedynamic b (JJ)[La/AY; bsm=a/Qe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f: astore 6
      // 21: aload 0
      // 22: aload 6
      // 24: ifnonnull 6a
      // 27: getfield a/Qe.C Ljava/util/Map;
      // 2a: lload 4
      // 2c: lconst_0
      // 2d: lcmp
      // 2e: iflt 5f
      // 31: ifnonnull 5b
      // 34: goto 42
      // 37: ldc2_w 1961052790883281454
      // 3a: lload 4
      // 3c: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: aload 0
      // 43: new java/util/HashMap
      // 46: dup
      // 47: invokespecial java/util/HashMap.<init> ()V
      // 4a: putfield a/Qe.C Ljava/util/Map;
      // 4d: goto 5b
      // 50: ldc2_w 1961052790883281454
      // 53: lload 4
      // 55: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: aload 0
      // 5c: getfield a/Qe.C Ljava/util/Map;
      // 5f: aload 1
      // 60: bipush 0
      // 61: aaload
      // 62: aload 1
      // 63: bipush 1
      // 64: aaload
      // 65: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 6a: pop
      // 6b: return
      // try (16 -> 25): 26 a/Pl
      // try (19 -> 35): 36 a/Pl
   }

   void E(Object[] var1) {
      long var2 = (Long)var1[0];
      this.X += var2;
   }

   void e(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = (Long)var1[1];
      var4 = a ^ var4;
      this.P += var2;
      this.c = (boolean)a<"a">(1511, 7606947476651001158L ^ var4);
   }

   void j(Object[] var1) {
      this.z++;
   }

   void M(Object[] var1) {
      this.l++;
   }

   void B(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      this.T = this.T + this.X;
      this.O = Math.max(this.O, this.X);
      this.X = f;
      this.u = this.u + this.z;
      this.z = f;
      this.j = this.j + this.l;
      this.l = f;
   }

   void k(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      this.B = this.B + this.P;
      this.P = f;
   }

   boolean D(Object[] param1) {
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
      // 0c: getstatic a/Qe.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -6524123804315959883
      // 15: lload 2
      // 16: invokedynamic b (JJ)[La/AY; bsm=a/Qe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 0
      // 1e: getfield a/Qe.T J
      // 21: lconst_0
      // 22: lcmp
      // 23: aload 4
      // 25: ifnonnull af
      // 28: ifgt ae
      // 2b: goto 38
      // 2e: ldc2_w -6523994361305213841
      // 31: lload 2
      // 32: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: aload 0
      // 39: getfield a/Qe.c Z
      // 3c: aload 4
      // 3e: ifnonnull af
      // 41: goto 4e
      // 44: ldc2_w -6523994361305213841
      // 47: lload 2
      // 48: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: ifne ae
      // 51: goto 5e
      // 54: ldc2_w -6523994361305213841
      // 57: lload 2
      // 58: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: aload 0
      // 5f: getfield a/Qe.u J
      // 62: lconst_0
      // 63: lcmp
      // 64: aload 4
      // 66: ifnonnull af
      // 69: goto 76
      // 6c: ldc2_w -6523994361305213841
      // 6f: lload 2
      // 70: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: athrow
      // 76: ifgt ae
      // 79: goto 86
      // 7c: ldc2_w -6523994361305213841
      // 7f: lload 2
      // 80: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: athrow
      // 86: aload 0
      // 87: getfield a/Qe.j J
      // 8a: lconst_0
      // 8b: lcmp
      // 8c: aload 4
      // 8e: ifnonnull af
      // 91: goto 9e
      // 94: ldc2_w -6523994361305213841
      // 97: lload 2
      // 98: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d: athrow
      // 9e: ifle b2
      // a1: goto ae
      // a4: ldc2_w -6523994361305213841
      // a7: lload 2
      // a8: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad: athrow
      // ae: bipush 1
      // af: goto b3
      // b2: bipush 0
      // b3: ireturn
      // try (16 -> 23): 24 a/Pl
      // try (22 -> 32): 33 a/Pl
      // try (28 -> 38): 39 a/Pl
      // try (37 -> 49): 50 a/Pl
      // try (43 -> 55): 56 a/Pl
      // try (54 -> 66): 67 a/Pl
      // try (60 -> 72): 73 a/Pl
   }

   long k(Object[] var1) {
      return this.T;
   }

   long Y(Object[] var1) {
      return this.u;
   }

   long G(Object[] var1) {
      return this.j;
   }

   long K(Object[] var1) {
      return this.O;
   }

   long t(Object[] var1) {
      return this.B;
   }

   boolean J(Object[] var1) {
      return this.c;
   }

   void L(Object[] var1) {
      int var3 = (Integer)var1[1];
      int var2 = (Integer)var1[2];
      int var4 = (Integer)var1[0];
      long var5 = ((long)var4 << 32 | (long)var3 << 48 >>> 32 | (long)var2 << 48 >>> 48) ^ a;
      this.T = f;
      this.O = f;
      this.B = f;
      this.c = (boolean)a<"a">(613, 2045892038286863971L ^ var5);
      this.u = f;
      this.j = f;
   }

   public static void x(AY[] var0) {
      K = var0;
   }

   public static AY[] Z() {
      return K;
   }

   static {
      long var16 = a ^ 123377717926178L;
      a();
      b<"b">(null, -7448149477112547358L, var16);
      Cipher var5;
      Cipher var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)(var16 << var6 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var11 = new long[2];
      int var8 = 0;
      String var9 = " \u001fJ¿[%b]0\u009d~\b*\u0098²\\";
      int var10 = " \u001fJ¿[%b]0\u009d~\b*\u0098²\\".length();
      byte var7 = 0;

      do {
         int var10001 = var7;
         var7 += 8;
         byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
         var10001 = var8++;
         long var13 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte[] var15 = var5.doFinal(
            new byte[]{
               (byte)(var13 >>> 56),
               (byte)(var13 >>> 48),
               (byte)(var13 >>> 40),
               (byte)(var13 >>> 32),
               (byte)(var13 >>> 24),
               (byte)(var13 >>> 16),
               (byte)(var13 >>> 8),
               (byte)var13
            }
         );
         long var10004 = (var15[0] & 255L) << 56
            | (var15[1] & 255L) << 48
            | (var15[2] & 255L) << 40
            | (var15[3] & 255L) << 32
            | (var15[4] & 255L) << 24
            | (var15[5] & 255L) << 16
            | (var15[6] & 255L) << 8
            | var15[7] & 255L;
         byte var23 = -1;
         var11[var10001] = var10004;
      } while (var7 < var10);

      b = var11;
      d = new ConcurrentHashMap();
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 4624300200058957110L;
      byte[] var4 = var0.doFinal(
         new byte[]{
            (byte)(var2 >>> 56),
            (byte)(var2 >>> 48),
            (byte)(var2 >>> 40),
            (byte)(var2 >>> 32),
            (byte)(var2 >>> 24),
            (byte)(var2 >>> 16),
            (byte)(var2 >>> 8),
            (byte)var2
         }
      );
      long var22 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      byte var20 = -1;
      f = var22;
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 25184;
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
      long var5 = b[var3];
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
         throw new RuntimeException("a/Qe", var15);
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
         throw new RuntimeException("a/Qe" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      }

      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 8;
         case 1 -> 57;
         case 2 -> 33;
         case 3 -> 52;
         case 4 -> 62;
         case 5 -> 35;
         case 6 -> 50;
         case 7 -> 56;
         case 8 -> 7;
         case 9 -> 15;
         case 10 -> 25;
         case 11 -> 45;
         case 12 -> 39;
         case 13 -> 29;
         case 14 -> 60;
         case 15 -> 20;
         case 16 -> 18;
         case 17 -> 16;
         case 18 -> 41;
         case 19 -> 0;
         case 20 -> 54;
         case 21 -> 36;
         case 22 -> 27;
         case 23 -> 46;
         case 24 -> 4;
         case 25 -> 23;
         case 26 -> 26;
         case 27 -> 2;
         case 28 -> 19;
         case 29 -> 34;
         case 30 -> 44;
         case 31 -> 13;
         case 32 -> 32;
         case 33 -> 11;
         case 34 -> 48;
         case 35 -> 10;
         case 36 -> 55;
         case 37 -> 61;
         case 38 -> 9;
         case 39 -> 22;
         case 40 -> 1;
         case 41 -> 47;
         case 42 -> 14;
         case 43 -> 30;
         case 44 -> 21;
         case 45 -> 42;
         case 46 -> 6;
         case 47 -> 12;
         case 48 -> 49;
         case 49 -> 63;
         case 50 -> 51;
         case 51 -> 53;
         case 52 -> 59;
         case 53 -> 43;
         case 54 -> 28;
         case 55 -> 31;
         case 56 -> 58;
         case 57 -> 37;
         case 58 -> 40;
         case 59 -> 3;
         case 60 -> 5;
         case 61 -> 38;
         case 62 -> 24;
         default -> 17;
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

      h[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      g[0] = "F\u0011+H";
      g[1] = "aMi8\u001fU\u0001";
      g[2] = "Wz,2";
      g[3] = "\u0010G~5;@p";
      g[4] = void.class;
      h[4] = "java/lang/Void";
      g[5] = "2C\u001d\u001d}-9L\fR\u001c#2G\b\b";
      g[6] = "\u0014(9jquH)y\u0015X\u001aC(~(xh@,0,\n";
      g[7] = "t\r6YPa(\fv&[\u000e#\rq\u001bY| \t?\u001f+4fM5D\u001b?'\u00197&";
      g[8] = "U@h<Y\u0004\tA(CKk\u0002\u0002jy\u0018\u0002\u0003\u00062s\"Q\u0002\u0003kyKP\u0006[aC";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, Qe.class.getClassLoader());
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            g[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  g[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(390199622249413L, 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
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
            g[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(390199622249413L, 0L);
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
                  g[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(390199622249413L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'n' && var8 != 'q' && var8 != 204 && var8 != 'P') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'V') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'b') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'n') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'q') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 204) {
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
         throw new RuntimeException("a/Qe" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
