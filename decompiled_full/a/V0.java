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

public class V0 {
   private static final vQ k;
   private static final CFO C;
   private static final long A;
   private static final CFO Q;
   private final ZE Y;
   private final Le n;
   private final Le s;
   private final Le Z;
   private boolean X;
   private long W;
   private static final long a = odd.en(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map e;
   private static final Object[] f = new Object[26];
   private static final String[] g = new String[26];

   public V0() {
      this(new ZE());
   }

   public V0(ZE var1) {
      long var2 = a ^ 8763482493576L;
      super();
      this.W = a<"g">(22158, 8895053082028901623L ^ var2);
      this.Y = var1;
      this.n = b<"Ù">(var1, 0.0F, 1143617381672280363L, var2);
      this.s = b<"Ù">(var1, 1.0F, 1143617381672280363L, var2);
      this.Z = b<"Ù">(var1, 0.0F, 1143455413796917422L, var2);
   }

   public void c() {
      long var1 = a ^ 20499708343303L;
      this.X = (boolean)((int)b);
   }

   public void Y(int var1) {
      long var2 = a ^ 62743573440890L;
      CFO var4 = C;
      b<"Ù">(this.s, 1.1F, var4, -851843655770823254L, var2);
      b<"Ù">(this.Z, 4.0F * var1, var4, -851843655770823254L, var2);
      this.W = b<"Ù">(this.Y, -851799067283591091L, var2) + a<"g">(15453, 2960141782528988628L ^ var2);
   }

   public void Y(boolean param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/V0.a J
      // 03: ldc2_w 18329403905731
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 834574059806080606
      // 0b: lload 3
      // 0c: invokedynamic n (JJ)I bsm=a/V0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: dup
      // 13: getfield a/V0.X Z
      // 16: iload 2
      // 17: iand
      // 18: putfield a/V0.X Z
      // 1b: istore 5
      // 1d: aload 0
      // 1e: getfield a/V0.n La/Le;
      // 21: aload 0
      // 22: getfield a/V0.X Z
      // 25: iload 5
      // 27: ifne 3b
      // 2a: ifeq 4c
      // 2d: goto 3a
      // 30: ldc2_w 834907143779537047
      // 33: lload 3
      // 34: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/V0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: iload 1
      // 3b: ifeq 4c
      // 3e: fconst_1
      // 3f: goto 4d
      // 42: ldc2_w 834907143779537047
      // 45: lload 3
      // 46: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/V0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: fconst_0
      // 4d: getstatic a/V0.k La/vQ;
      // 50: ldc2_w 834446923588950547
      // 53: lload 3
      // 54: invokedynamic Ù (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/V0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: aload 0
      // 5a: getfield a/V0.W J
      // 5d: lconst_0
      // 5e: iload 5
      // 60: ifne 92
      // 63: lcmp
      // 64: iflt cc
      // 67: goto 74
      // 6a: ldc2_w 834907143779537047
      // 6d: lload 3
      // 6e: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/V0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: athrow
      // 74: aload 0
      // 75: getfield a/V0.Y La/ZE;
      // 78: ldc2_w 834543592885096436
      // 7b: lload 3
      // 7c: invokedynamic Ù (Ljava/lang/Object;JJ)J bsm=a/V0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: aload 0
      // 82: getfield a/V0.W J
      // 85: goto 92
      // 88: ldc2_w 834907143779537047
      // 8b: lload 3
      // 8c: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/V0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91: athrow
      // 92: lcmp
      // 93: iflt cc
      // 96: getstatic a/V0.Q La/CFO;
      // 99: astore 6
      // 9b: aload 0
      // 9c: getfield a/V0.s La/Le;
      // 9f: fconst_1
      // a0: aload 6
      // a2: ldc2_w 834446923588950547
      // a5: lload 3
      // a6: invokedynamic Ù (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/V0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab: aload 0
      // ac: getfield a/V0.Z La/Le;
      // af: fconst_0
      // b0: aload 6
      // b2: ldc2_w 834446923588950547
      // b5: lload 3
      // b6: invokedynamic Ù (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/V0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb: aload 0
      // bc: sipush 22158
      // bf: ldc2_w 8895036929541308604
      // c2: lload 3
      // c3: lxor
      // c4: invokedynamic g (IJ)J bsm=a/V0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c9: putfield a/V0.W J
      // cc: return
      // try (14 -> 21): 22 a/Pl
      // try (27 -> 30): 30 a/Pl
      // try (35 -> 46): 47 a/Pl
      // try (44 -> 58): 59 a/Pl
   }

   public float p() {
      long var1 = a ^ 78241530365608L;
      return (1.0F - 0.07999998F * b<"Ù">(this.n, 2016833464414029130L, var1)) * b<"Ù">(this.s, 2016833464414029130L, var1);
   }

   public float A() {
      long var1 = a ^ 122868923127697L;
      return b<"Ù">(this.Z, -8447605221099613069L, var1);
   }

   static {
      long var16 = a ^ 40084818846013L;
      a();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var16 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var13 = 462264777757499264L;
      byte[] var15 = var11.doFinal(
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
      long var24 = (var15[0] & 255L) << 56
         | (var15[1] & 255L) << 48
         | (var15[2] & 255L) << 40
         | (var15[3] & 255L) << 32
         | (var15[4] & 255L) << 24
         | (var15[5] & 255L) << 16
         | (var15[6] & 255L) << 8
         | var15[7] & 255L;
      int var10001 = -1;
      b = var24;
      e = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[4];
      int var3 = 0;
      String var4 = "í¦1\u0017\u0091\u009fÝ\u0084PNH\u0096\u0087q±\u009d";
      int var5 = "í¦1\u0017\u0091\u009fÝ\u0084PNH\u0096\u0087q±\u009d".length();
      byte var2 = 0;

      label29:
      while (true) {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var20 = var6;
         var10001 = var3++;
         long var26 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var29 = -1;

         while (true) {
            long var8 = var26;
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
            long var31 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var29) {
               case 0:
                  var20[var10001] = var31;
                  if (var2 >= var5) {
                     c = var6;
                     d = new ConcurrentHashMap();
                     A = a<"g">(29621, var16 ^ 603144069358752378L);
                     k = b<"n">(a<"g">(1714, 2376682775584171903L ^ var16), b<"C">(-4869989359182579946L, var16), -4870019210682841194L, var16);
                     C = b<"n">(0.15, 0.76, -4869640588785908490L, var16);
                     Q = b<"n">(0.22, 0.84, -4869640588785908490L, var16);
                     return;
                  }
                  break;
               default:
                  var20[var10001] = var31;
                  if (var2 < var5) {
                     continue label29;
                  }

                  var4 = "L¼Í\u0002«{\u0093j\u0093^Ëþ\u0005|gl";
                  var5 = "L¼Í\u0002«{\u0093j\u0093^Ëþ\u0005|gl".length();
                  var2 = 0;
            }

            byte var23 = var2;
            var2 += 8;
            var7 = var4.substring(var23, var2).getBytes("ISO-8859-1");
            var20 = var6;
            var10001 = var3++;
            var26 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var29 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static long a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 23968;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = d.get(var14);
      if (var10000 != null) {
         return (Long)var10000;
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
         throw new RuntimeException("a/V0", var15);
      }

      long var16 = (var10[0] & 255L) << 56
         | (var10[1] & 255L) << 48
         | (var10[2] & 255L) << 40
         | (var10[3] & 255L) << 32
         | (var10[4] & 255L) << 24
         | (var10[5] & 255L) << 16
         | (var10[6] & 255L) << 8
         | var10[7] & 255L;
      Long var17 = var16;
      var10000 = d.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Long)var10000;
   }

   private static long a(int var0, long var1, long var3, int var5, long var6) {
      if (var0 == var5 && var1 == var6) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static long a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = a(var4, var5);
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
         throw new RuntimeException("a/V0" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 29;
         case 1 -> 61;
         case 2 -> 9;
         case 3 -> 53;
         case 4 -> 54;
         case 5 -> 5;
         case 6 -> 56;
         case 7 -> 38;
         case 8 -> 58;
         case 9 -> 3;
         case 10 -> 7;
         case 11 -> 8;
         case 12 -> 17;
         case 13 -> 26;
         case 14 -> 32;
         case 15 -> 30;
         case 16 -> 2;
         case 17 -> 42;
         case 18 -> 18;
         case 19 -> 50;
         case 20 -> 46;
         case 21 -> 55;
         case 22 -> 20;
         case 23 -> 57;
         case 24 -> 37;
         case 25 -> 39;
         case 26 -> 47;
         case 27 -> 24;
         case 28 -> 40;
         case 29 -> 62;
         case 30 -> 31;
         case 31 -> 33;
         case 32 -> 13;
         case 33 -> 45;
         case 34 -> 35;
         case 35 -> 0;
         case 36 -> 15;
         case 37 -> 43;
         case 38 -> 34;
         case 39 -> 27;
         case 40 -> 23;
         case 41 -> 16;
         case 42 -> 36;
         case 43 -> 28;
         case 44 -> 25;
         case 45 -> 10;
         case 46 -> 44;
         case 47 -> 60;
         case 48 -> 22;
         case 49 -> 14;
         case 50 -> 63;
         case 51 -> 51;
         case 52 -> 4;
         case 53 -> 1;
         case 54 -> 48;
         case 55 -> 49;
         case 56 -> 21;
         case 57 -> 52;
         case 58 -> 19;
         case 59 -> 41;
         case 60 -> 59;
         case 61 -> 11;
         case 62 -> 12;
         default -> 6;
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
      f[0] = "whk+";
      f[1] = float.class;
      g[1] = "java/lang/Float";
      f[2] = "v\b!G";
      f[3] = long.class;
      g[3] = "java/lang/Long";
      f[4] = "\u0014\u001a`";
      f[5] = void.class;
      g[5] = "java/lang/Void";
      f[6] = "\u0003\u0014\u001aJj";
      f[7] = double.class;
      g[7] = "java/lang/Double";
      f[8] = "J]\\O";
      f[9] = "FpU\u0000";
      f[10] = "v73h";
      f[11] = "\u0019z]\f";
      f[12] = int.class;
      g[12] = "java/lang/Integer";
      f[13] = "db[E";
      f[14] = "b\u0002&+";
      f[15] = " C\u0013\u000fF\u0010+L\u0002@'\u001e G\u0006\u001a";
      f[16] = "}Y8/\u001a+.J5\u007fh\u0005@\u0017gk\n)=\u00156{\u0006";
      f[17] = "*\u001b\n Q]$\b\tn1k\u0015@\u0001!\bH.\u0004\fb_2+\u0014K=RO)E[11\rtAN?^\u0003gB\u0000_";
      f[18] = "\u0015jFi\t-_7F\u001b\u0011]\u0014;\u0003\"\u000bfP6@uq";
      f[19] = "N8r,|\u0016\n/}\"\u001f\u0004w)b\"{A\b*u/\u001fD\u001cer,~\u0018\u0010;rS$\r\u0019ncne\u001c\u0006*\u0018";
      f[20] = "E\u0018\"KP/\u000fE\"9E_\u0002\u0003h]\u0016 \u0001\u0014e9\u00112\u0014\u0006zPU%\u001b\b\u0019";
      f[21] = "9T\u0014U\u001dz0D\u0011\u0013%\\\t\u000e\u0005\u000eB&hSAR_\u0018";
      f[22] = "\\\u001b]v>\u0019\u0016F]\u0004=i\u001b\u0000\u0017`x\u0016\u0018\u0017\u001a\u0004\u007f\u0004\r\u0005\u0005m;\u0013\u0002\u000bf";
      f[23] = "%ndGPWe10\u00036-\u0019l4G_\u0004z*`A\fm$lwP_\u000eb8q\u00036Q&<w_\f\u0011yh39";
      f[24] = "HaqTn\u0018\fv~Z\r=qpaZiO\u000esvW\r";
      f[25] = "|\u0005\toQ\u00114Q\u0001m*\u0012M[\u00108Q\n&\bRlW{|\u0012\u0005.[\u0010/PQ(*";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, V0.class.getClassLoader());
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
            var12 = b(1093994729766545L, 0L);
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
            var23 = b(1093994729766545L, 0L);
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
            var23 = b(1093994729766545L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 229 && var8 != 163 && var8 != 'C' && var8 != 186) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 217) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'n') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 229) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 163) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'C') {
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
         throw new RuntimeException("a/V0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
