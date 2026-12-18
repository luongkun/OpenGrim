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

public class N4 {
   private static final long Q;
   private final G4 k;
   private final double[] W;
   private @Nullable CJs M;
   private @Nullable Po J;
   private long P;
   private static final long a = odd.xU(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[41];
   private static final String[] f = new String[41];

   public N4() {
      long var1 = a ^ 96456066503785L;
      super();
      this.k = b<"j">(14.0, 6209569111627931595L, var1);
      this.W = new double[4];
   }

   public void k(long var1) {
      this.P = var1;
   }

   public void a(KN param1, Po param2, long param3, float param5, float param6, float param7) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/N4.a J
      // 003: ldc2_w 5480438323792
      // 006: lxor
      // 007: lstore 8
      // 009: ldc2_w -7488217514980875304
      // 00c: lload 8
      // 00e: invokedynamic j (JJ)Ljava/lang/String; bsm=a/N4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 10
      // 015: aload 10
      // 017: aload 0
      // 018: getfield a/N4.M La/CJs;
      // 01b: astore 11
      // 01d: ifnonnull 0a3
      // 020: aload 11
      // 022: ifnull 05c
      // 025: goto 033
      // 028: ldc2_w -7486456857640698165
      // 02b: lload 8
      // 02d: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/N4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: athrow
      // 033: aload 2
      // 034: aload 10
      // 036: ifnonnull 06b
      // 039: goto 047
      // 03c: ldc2_w -7486456857640698165
      // 03f: lload 8
      // 041: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/N4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: athrow
      // 047: aload 0
      // 048: getfield a/N4.J La/Po;
      // 04b: if_acmpeq 0a8
      // 04e: goto 05c
      // 051: ldc2_w -7486456857640698165
      // 054: lload 8
      // 056: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/N4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: athrow
      // 05c: aload 2
      // 05d: goto 06b
      // 060: ldc2_w -7486456857640698165
      // 063: lload 8
      // 065: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/N4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: athrow
      // 06b: ldc2_w -7486784522594462625
      // 06e: lload 8
      // 070: invokedynamic I (JJ)La/od; bsm=a/N4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: ldc2_w 0.3921568691730499
      // 078: ldc2_w -7488006652992873726
      // 07b: lload 8
      // 07d: invokedynamic F (Ljava/lang/Object;DJJ)La/od; bsm=a/N4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: dconst_0
      // 083: dconst_0
      // 084: ldc2_w 0.5
      // 087: ldc2_w -7488343272594369773
      // 08a: lload 8
      // 08c: invokedynamic j (Ljava/lang/Object;DDDJJ)La/MU; bsm=a/N4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: ldc2_w -7486249807736019280
      // 094: lload 8
      // 096: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;JJ)La/CJs; bsm=a/N4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: astore 11
      // 09d: aload 0
      // 09e: aload 11
      // 0a0: putfield a/N4.M La/CJs;
      // 0a3: aload 0
      // 0a4: aload 2
      // 0a5: putfield a/N4.J La/Po;
      // 0a8: lload 3
      // 0a9: aload 0
      // 0aa: getfield a/N4.P J
      // 0ad: lsub
      // 0ae: sipush 31881
      // 0b1: ldc2_w 4237356331611032545
      // 0b4: lload 8
      // 0b6: lxor
      // 0b7: invokedynamic k (IJ)J bsm=a/N4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: invokestatic java/lang/Math.floorMod (JJ)J
      // 0bf: l2d
      // 0c0: ldc2_w 1.5E9
      // 0c3: ddiv
      // 0c4: dstore 12
      // 0c6: ldc2_w -7488125077269001438
      // 0c9: lload 8
      // 0cb: invokedynamic I (JJ)La/IL; bsm=a/N4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: dload 12
      // 0d2: ldc2_w -7487690141188898815
      // 0d5: lload 8
      // 0d7: invokedynamic F (Ljava/lang/Object;DJJ)D bsm=a/N4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: d2f
      // 0dd: ldc 2.2
      // 0df: fmul
      // 0e0: ldc 0.5
      // 0e2: fsub
      // 0e3: fstore 14
      // 0e5: fload 14
      // 0e7: f2d
      // 0e8: dconst_0
      // 0e9: ldc2_w 0.5
      // 0ec: aload 0
      // 0ed: getfield a/N4.W [D
      // 0f0: ldc2_w -7487826142380372673
      // 0f3: lload 8
      // 0f5: invokedynamic j (DDDLjava/lang/Object;JJ)V bsm=a/N4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: bipush 0
      // 0fb: istore 15
      // 0fd: iload 15
      // 0ff: aload 0
      // 100: getfield a/N4.W [D
      // 103: arraylength
      // 104: if_icmpge 15e
      // 107: aload 11
      // 109: iload 15
      // 10b: aload 0
      // 10c: getfield a/N4.W [D
      // 10f: iload 15
      // 111: daload
      // 112: ldc2_w -7488033920330190979
      // 115: lload 8
      // 117: invokedynamic F (Ljava/lang/Object;IDJJ)V bsm=a/N4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: aload 10
      // 11e: ifnonnull 1ac
      // 121: iinc 15 1
      // 124: aload 10
      // 126: ifnull 0fd
      // 129: goto 137
      // 12c: ldc2_w -7486456857640698165
      // 12f: lload 8
      // 131: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/N4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: athrow
      // 137: ldc2_w -7486179017830500131
      // 13a: lload 8
      // 13c: invokedynamic j (JJ)Z bsm=a/N4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: ifeq 153
      // 144: bipush 0
      // 145: goto 154
      // 148: ldc2_w -7486456857640698165
      // 14b: lload 8
      // 14d: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/N4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: athrow
      // 153: bipush 1
      // 154: ldc2_w -7486476165816986709
      // 157: lload 8
      // 159: invokedynamic j (ZJJ)V bsm=a/N4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: aload 11
      // 160: fload 7
      // 162: fconst_0
      // 163: fconst_1
      // 164: invokestatic java/lang/Math.clamp (FFF)F
      // 167: f2d
      // 168: ldc2_w -7486134704705686326
      // 16b: lload 8
      // 16d: invokedynamic F (Ljava/lang/Object;DJJ)V bsm=a/N4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: aload 1
      // 173: ldc2_w -7488264396395021875
      // 176: lload 8
      // 178: invokedynamic F (Ljava/lang/Object;JJ)V bsm=a/N4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: aload 1
      // 17e: ldc 7.0
      // 180: ldc2_w -7486577250496441243
      // 183: lload 8
      // 185: invokedynamic F (Ljava/lang/Object;FJJ)V bsm=a/N4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: aload 1
      // 18b: fconst_0
      // 18c: fconst_0
      // 18d: fload 5
      // 18f: fload 6
      // 191: aload 0
      // 192: getfield a/N4.k La/G4;
      // 195: aload 11
      // 197: ldc2_w -7486367227946423219
      // 19a: lload 8
      // 19c: invokedynamic F (Ljava/lang/Object;FFFFLjava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/N4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: aload 1
      // 1a2: ldc2_w -7486637916859208415
      // 1a5: lload 8
      // 1a7: invokedynamic F (Ljava/lang/Object;JJ)V bsm=a/N4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: return
      // try (12 -> 15): 16 a/Pl
      // try (13 -> 23): 24 a/Pl
      // try (20 -> 31): 32 a/Pl
      // try (28 -> 37): 38 a/Pl
      // try (108 -> 122): 123 a/Pl
      // try (127 -> 133): 133 a/Pl
   }

   static {
      a();
      long var0 = a ^ 55580214246728L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[2];
      int var5 = 0;
      String var6 = "oÍ.ñ\u008ew\u0003\tÜo<\u0012.N1â";
      int var7 = "oÍ.ñ\u008ew\u0003\tÜo<\u0012.N1â".length();
      byte var4 = 0;

      do {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         var10001 = var5++;
         long var10 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte[] var12 = var2.doFinal(
            new byte[]{
               (byte)(var10 >>> 56),
               (byte)(var10 >>> 48),
               (byte)(var10 >>> 40),
               (byte)(var10 >>> 32),
               (byte)(var10 >>> 24),
               (byte)(var10 >>> 16),
               (byte)(var10 >>> 8),
               (byte)var10
            }
         );
         long var10004 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var14 = -1;
         var8[var10001] = var10004;
      } while (var4 < var7);

      b = var8;
      c = new ConcurrentHashMap();
      Q = a<"k">(24975, var0 ^ 1303903552227471870L);
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static long a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 28533;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = c.get(var14);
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
      Object[] var9 = (Object[])d.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/N4", var15);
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
      var10000 = c.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/N4" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 27;
         case 1 -> 11;
         case 2 -> 47;
         case 3 -> 23;
         case 4 -> 55;
         case 5 -> 58;
         case 6 -> 20;
         case 7 -> 41;
         case 8 -> 9;
         case 9 -> 22;
         case 10 -> 5;
         case 11 -> 3;
         case 12 -> 26;
         case 13 -> 49;
         case 14 -> 45;
         case 15 -> 21;
         case 16 -> 19;
         case 17 -> 0;
         case 18 -> 25;
         case 19 -> 48;
         case 20 -> 4;
         case 21 -> 1;
         case 22 -> 51;
         case 23 -> 15;
         case 24 -> 6;
         case 25 -> 57;
         case 26 -> 61;
         case 27 -> 53;
         case 28 -> 56;
         case 29 -> 24;
         case 30 -> 37;
         case 31 -> 52;
         case 32 -> 30;
         case 33 -> 10;
         case 34 -> 59;
         case 35 -> 36;
         case 36 -> 44;
         case 37 -> 28;
         case 38 -> 18;
         case 39 -> 38;
         case 40 -> 29;
         case 41 -> 13;
         case 42 -> 14;
         case 43 -> 43;
         case 44 -> 54;
         case 45 -> 32;
         case 46 -> 31;
         case 47 -> 12;
         case 48 -> 34;
         case 49 -> 42;
         case 50 -> 60;
         case 51 -> 35;
         case 52 -> 40;
         case 53 -> 63;
         case 54 -> 46;
         case 55 -> 8;
         case 56 -> 16;
         case 57 -> 33;
         case 58 -> 17;
         case 59 -> 62;
         case 60 -> 50;
         case 61 -> 7;
         case 62 -> 2;
         default -> 39;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      e[0] = "x%\u0011\u0002";
      e[1] = "H\u001f#\u001d";
      e[2] = float.class;
      f[2] = "java/lang/Float";
      e[3] = void.class;
      f[3] = "java/lang/Void";
      e[4] = "8jy\u0002";
      e[5] = "\u000f\u0013?\u0012";
      e[6] = "j*oz";
      e[7] = boolean.class;
      f[7] = "java/lang/Boolean";
      e[8] = "yUE\u0015";
      e[9] = "x\u0006&\u0016";
      e[10] = "\u0003Q^/v";
      e[11] = "_\u000b\u0017\u001b";
      e[12] = "K4(W";
      e[13] = double.class;
      f[13] = "java/lang/Double";
      e[14] = "'Q\u0011H";
      e[15] = "8\u0013at";
      e[16] = "d,\u0018\u0012";
      e[17] = "z\u001f\f\u0017";
      e[18] = "\b\u0012DD";
      e[19] = " M892J+B)vOR8E ?";
      e[20] = int.class;
      f[20] = "java/lang/Integer";
      e[21] = "\u0019R";
      e[22] = "\r\u0012u6\u0007\u0011\u0006\u001ddyf\u001f\r\u0016`#";
      e[23] = "w\u0014\u0005CxY*\u001aN?D3w\u0014\u0005CxY*\u001aN";
      e[24] = "\u000e\b\u0015|\n+\u0011O\u001f\u0005\nJL\u0006\u0002;R7\u0011\u0017\u001czip\u000fH\u0006c\u000e#\u0005\u0012\b\u0005";
      e[25] = "h$i\u007f\\cwcc\u0006G\u0002) :xYez*`v?";
      e[26] = "h\\9\u0017/!<To\u000bK,S\u000e~[$;7Z`\f%EhK0\u00045!<Ug\u0005K";
      e[27] = "\u00186sA%BF04@\u0018@$pu\u0004cZU-!\u0013c8\u001e7u\u0004~_M=/\n\u0018";
      e[28] = "t\u0000T!fO7\u0003]qX\u000fJ\u0007\u0002('\u001dpF\u00125&wuT\u0000w6K:^\u0003'X";
      e[29] = "c|z5\u000f$|;pL6E!rmrW8|cs3l|hx)w\u0011!yfhLU5b<,1\b$|}\u0017u\u001c?&9j(\r!g\u0002(*\u000f}`:z5U}\u00182np\u001e t=+4\u0011E\"x)2\n\"qrs<l";
      e[30] = "mNX\bH\u001f\"D[X&MR\u0012YU\u0019ImLEQL#hY\u000bM@D;SQC&";
      e[31] = "LD9,\nM\u0012B~-7Wp\u0002?iLU\u0001_k~L7";
      e[32] = "C1uAgs\\v\u007f8^\u0012\u00025&FbuQ?|H\u0004";
      e[33] = "7R2\u001b\u0014\u0018!@\u007f\u001au.^[i\u0012\t\u001e4\u0006gYuO2_<\tJ\u0011.[icD\u00128\u0006i\\\u001a\u000e<S\u0003R\u0019\u0018aS<\f\u0005\u001c49j\u0005\u0011\u0007&UmS\u001f\u001d^";
      e[34] = "r\rP/Kpt\u0013B\"rj\u0018\u0004E:\u000e&q\u0014P-\u0017";
      e[35] = "sz*\u0004=qg;yYEu\u0018i!V<w#4x\t?\u0012";
      e[36] = "MTBW\u0013q\u0010Z\t+\u0010\u001b\u001eRU\u0014\u0019$@NQAsyEOOK\u0019$K\u00043";
      e[37] = "Q\u000f\u0017\u0010_\u0018\u001e\u0005\u0014@1tn\u000f\u0015O\\E\u001f\u0018\u0015G@$_\u000e\u001c\u0014[\u001b\u0001\u0012\u0018A1\u001e\u0014\\\u0004MVM\u001e\u0006\n+";
      e[38] = "z\u0012\u0018<dhl\u0000U=\u0005t\u0013HE\":d,\u0016Y&o\u000e\"\u0015O{o1|\tK.\u0005?\u007f\u001f\u0016.:ac\u001bCDhwl\u001e\u0011y?ql\u0002)~\u007f0m\u001fN-ujcy";
      e[39] = "2~qg\u0019t`a+ga/\r)~9^&2wb=\u000bL2~qg\u0019t`a+ga";
      e[40] = "z\u0012nS.fj\u0007yJ\u0012@\u0010]yI-e/\u0003eMx\u000f!\u0000s\u0010x0\u007f\u001cwE\u0012";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, N4.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  e[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(1601896488071091L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1601896488071091L, 0L);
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
                  e[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(1601896488071091L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'e' && var8 != 201 && var8 != 'I' && var8 != 't') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'F') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'j') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'e') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 201) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'I') {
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
         throw new RuntimeException("a/N4" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
