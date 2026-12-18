package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Comparator;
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
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;

public class q implements ew {
   private static final int b;
   private final Comparator<rE> w;
   private static final long a = odd.Yn(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[7];
   private static final String[] g = new String[7];

   public q() {
      long var1 = a ^ 42472497222728L;
      long var10001 = var1 ^ 98490971727845L;
      int var3 = (int)((var1 ^ 98490971727845L) >>> 48);
      int var4 = (int)((var1 ^ 98490971727845L) << 16 >>> 48);
      int var5 = (int)(var10001 << 32 >>> 32);
      super();
      this.w = this::W;
   }

   @Override
   public zt w(CN2 var1) {
      try {
         switch (CPe.h[((MobEffect)n(var1).value()).getCategory().ordinal()]) {
            case 1:
               return zt.r;
            case 2:
               return zt.g;
            case 3:
               return zt.x;
            default:
               throw new MatchException(null, null);
         }
      } catch (MatchException var2) {
         throw a(var2);
      }
   }

   @Override
   public Bd P(CN2 var1) {
      return new CPv(((MobEffect)n(var1).value()).getDisplayName());
   }

   @Override
   public int r(CN2 var1) {
      return ((MobEffect)n(var1).value()).getColor();
   }

   @Override
   public Comparator<rE> n() {
      return this.w;
   }

   public static CN2 S(Holder<MobEffect> var0) {
      return (CN2)p9.V.u(new Object[]{(MobEffect)var0.value()});
   }

   public static Holder<MobEffect> n(CN2 var0) {
      long var1 = a ^ 40527697213393L;
      long var3 = var1 ^ 90161226473152L;
      return p9.V.F(new Object[]{var3, var0});
   }

   public static rE f(MobEffectInstance var0) {
      return new rE(S(var0.getEffect()), var0.getDuration(), var0.getAmplifier(), var0.isAmbient(), var0.isVisible(), var0.showIcon());
   }

   public static MobEffectInstance O(rE var0) {
      return new MobEffectInstance(n(var0.f()), var0.C(), var0.G(), var0.i(), var0.Y(), var0.X());
   }

   private int W(short param1, short param2, int param3, rE param4, rE param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: iload 1
      // 001: i2l
      // 002: bipush 48
      // 004: lshl
      // 005: iload 2
      // 006: i2l
      // 007: bipush 48
      // 009: lshl
      // 00a: bipush 16
      // 00c: lushr
      // 00d: lor
      // 00e: iload 3
      // 00f: i2l
      // 010: bipush 32
      // 012: lshl
      // 013: bipush 32
      // 015: lushr
      // 016: lor
      // 017: getstatic a/q.a J
      // 01a: lxor
      // 01b: lstore 6
      // 01d: ldc2_w 3723592851881998623
      // 020: lload 6
      // 022: invokedynamic $ (JJ)I bsm=a/q.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: aload 4
      // 029: invokevirtual a/rE.i ()Z
      // 02c: aload 5
      // 02e: invokevirtual a/rE.i ()Z
      // 031: invokestatic java/lang/Boolean.compare (ZZ)I
      // 034: istore 9
      // 036: istore 8
      // 038: aload 4
      // 03a: iload 8
      // 03c: ifeq 071
      // 03f: invokevirtual a/rE.C ()I
      // 042: sipush 26707
      // 045: ldc2_w 7952908888325185992
      // 048: lload 6
      // 04a: lxor
      // 04b: invokedynamic b (IJ)I bsm=a/q.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: if_icmple 0ae
      // 053: goto 061
      // 056: ldc2_w 3723374162865342783
      // 059: lload 6
      // 05b: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/q.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: athrow
      // 061: aload 5
      // 063: goto 071
      // 066: ldc2_w 3723374162865342783
      // 069: lload 6
      // 06b: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/q.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: athrow
      // 071: invokevirtual a/rE.C ()I
      // 074: iload 8
      // 076: iload 2
      // 077: iflt 08b
      // 07a: ifeq 0ab
      // 07d: sipush 26707
      // 080: ldc2_w 7952908888325185992
      // 083: lload 6
      // 085: lxor
      // 086: invokedynamic b (IJ)I bsm=a/q.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: if_icmple 0ae
      // 08e: goto 09c
      // 091: ldc2_w 3723374162865342783
      // 094: lload 6
      // 096: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/q.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: athrow
      // 09c: bipush 1
      // 09d: goto 0ab
      // 0a0: ldc2_w 3723374162865342783
      // 0a3: lload 6
      // 0a5: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/q.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: athrow
      // 0ab: goto 0af
      // 0ae: bipush 0
      // 0af: istore 10
      // 0b1: iload 9
      // 0b3: iload 8
      // 0b5: ifeq 173
      // 0b8: ifne 171
      // 0bb: goto 0c9
      // 0be: ldc2_w 3723374162865342783
      // 0c1: lload 6
      // 0c3: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/q.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: athrow
      // 0c9: iload 10
      // 0cb: iload 8
      // 0cd: ifeq 173
      // 0d0: goto 0de
      // 0d3: ldc2_w 3723374162865342783
      // 0d6: lload 6
      // 0d8: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/q.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: athrow
      // 0de: ifne 171
      // 0e1: goto 0ef
      // 0e4: ldc2_w 3723374162865342783
      // 0e7: lload 6
      // 0e9: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/q.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: athrow
      // 0ef: aload 4
      // 0f1: iload 8
      // 0f3: ifeq 143
      // 0f6: goto 104
      // 0f9: ldc2_w 3723374162865342783
      // 0fc: lload 6
      // 0fe: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/q.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: athrow
      // 104: invokevirtual a/rE.i ()Z
      // 107: ifeq 141
      // 10a: goto 118
      // 10d: ldc2_w 3723374162865342783
      // 110: lload 6
      // 112: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/q.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: aload 5
      // 11a: invokevirtual a/rE.i ()Z
      // 11d: iload 8
      // 11f: ifeq 173
      // 122: goto 130
      // 125: ldc2_w 3723374162865342783
      // 128: lload 6
      // 12a: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/q.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: athrow
      // 130: ifne 171
      // 133: goto 141
      // 136: ldc2_w 3723374162865342783
      // 139: lload 6
      // 13b: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/q.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: athrow
      // 141: aload 4
      // 143: invokevirtual a/rE.o ()Z
      // 146: iload 1
      // 147: iflt 173
      // 14a: iload 8
      // 14c: ifeq 173
      // 14f: aload 5
      // 151: invokevirtual a/rE.o ()Z
      // 154: iload 1
      // 155: iflt 16c
      // 158: invokestatic java/lang/Boolean.compare (ZZ)I
      // 15b: istore 9
      // 15d: iload 9
      // 15f: ifne 171
      // 162: aload 4
      // 164: invokevirtual a/rE.C ()I
      // 167: aload 5
      // 169: invokevirtual a/rE.C ()I
      // 16c: invokestatic java/lang/Integer.compare (II)I
      // 16f: istore 9
      // 171: iload 9
      // 173: iload 8
      // 175: iload 3
      // 176: ifle 1af
      // 179: ifeq 1a6
      // 17c: ifeq 19d
      // 17f: goto 18d
      // 182: ldc2_w 3723374162865342783
      // 185: lload 6
      // 187: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/q.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: athrow
      // 18d: iload 9
      // 18f: goto 1b2
      // 192: ldc2_w 3723374162865342783
      // 195: lload 6
      // 197: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/q.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: athrow
      // 19d: aload 0
      // 19e: aload 4
      // 1a0: invokevirtual a/rE.f ()La/CN2;
      // 1a3: invokevirtual a/q.r (La/CN2;)I
      // 1a6: aload 0
      // 1a7: aload 5
      // 1a9: invokevirtual a/rE.f ()La/CN2;
      // 1ac: invokevirtual a/q.r (La/CN2;)I
      // 1af: invokestatic java/lang/Integer.compare (II)I
      // 1b2: ireturn
      // try (31 -> 41): 42 java/lang/MatchException
      // try (34 -> 47): 48 java/lang/MatchException
      // try (52 -> 63): 64 java/lang/MatchException
      // try (57 -> 69): 70 java/lang/MatchException
      // try (77 -> 81): 82 java/lang/MatchException
      // try (80 -> 89): 90 java/lang/MatchException
      // try (86 -> 95): 96 java/lang/MatchException
      // try (94 -> 103): 104 java/lang/MatchException
      // try (100 -> 110): 111 java/lang/MatchException
      // try (108 -> 119): 120 java/lang/MatchException
      // try (115 -> 125): 126 java/lang/MatchException
      // try (151 -> 156): 157 java/lang/MatchException
      // try (155 -> 163): 163 java/lang/MatchException
   }

   static {
      a();
      long var0 = a ^ 89207182583006L;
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
      String var6 = "\u0011øÛñ\u001eð,¤[Â\u008a\u008c\u001f|\u0007\u009d";
      int var7 = "\u0011øÛñ\u001eð,¤[Â\u008a\u008c\u001f|\u0007\u009d".length();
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

      c = var8;
      d = new ConcurrentHashMap();
      b = a<"b">(19789, var0 ^ 4864255015612771121L);
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 14902;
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
         throw new RuntimeException("a/q", var15);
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
         throw new RuntimeException("a/q" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 49;
         case 1 -> 19;
         case 2 -> 45;
         case 3 -> 35;
         case 4 -> 6;
         case 5 -> 54;
         case 6 -> 16;
         case 7 -> 4;
         case 8 -> 50;
         case 9 -> 61;
         case 10 -> 3;
         case 11 -> 29;
         case 12 -> 18;
         case 13 -> 47;
         case 14 -> 10;
         case 15 -> 7;
         case 16 -> 37;
         case 17 -> 9;
         case 18 -> 26;
         case 19 -> 32;
         case 20 -> 59;
         case 21 -> 25;
         case 22 -> 39;
         case 23 -> 44;
         case 24 -> 41;
         case 25 -> 53;
         case 26 -> 20;
         case 27 -> 36;
         case 28 -> 51;
         case 29 -> 22;
         case 30 -> 63;
         case 31 -> 1;
         case 32 -> 38;
         case 33 -> 17;
         case 34 -> 48;
         case 35 -> 40;
         case 36 -> 0;
         case 37 -> 12;
         case 38 -> 11;
         case 39 -> 57;
         case 40 -> 2;
         case 41 -> 58;
         case 42 -> 15;
         case 43 -> 23;
         case 44 -> 62;
         case 45 -> 42;
         case 46 -> 55;
         case 47 -> 30;
         case 48 -> 52;
         case 49 -> 46;
         case 50 -> 27;
         case 51 -> 33;
         case 52 -> 5;
         case 53 -> 43;
         case 54 -> 14;
         case 55 -> 60;
         case 56 -> 8;
         case 57 -> 34;
         case 58 -> 13;
         case 59 -> 56;
         case 60 -> 24;
         case 61 -> 21;
         case 62 -> 31;
         default -> 28;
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
      f[0] = "\u0002$j";
      f[1] = "\u001c&\u0005H\u00066\u0017)\u0014\u0007e;\u0002$\u001blP9\u00137\u0007@G4";
      f[2] = "t${E";
      f[3] = int.class;
      g[3] = "java/lang/Integer";
      f[4] = "${Pt\u00061/tA;g?$\u007fEa";
      f[5] = "^2p#R\u0015\u0002fq\u001f\u0000vG\u007ftf\u0019\u0006[qr\u001f\u0016\u0006Xvdo\n\b^\u000f";
      f[6] = "mHb/>\u00025\n#zS)WK}-)\u0014=\u001d}vbp";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, q.class.getClassLoader());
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
            var12 = b(289218117639664L, 0L);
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
            var23 = b(289218117639664L, 0L);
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
            var23 = b(289218117639664L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 186 && var8 != 222 && var8 != 213 && var8 != 198) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'k') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == '$') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 186) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 222) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 213) {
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
         throw new RuntimeException("a/q" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
