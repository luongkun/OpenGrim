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
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

class wP implements Consumer<So> {
   private final Consumer<RE> b;
   private final l3 g;
   private final CNw R;
   private w8 c;
   private @Nullable pD n;
   private @Nullable yZ q;
   private boolean i;
   private double S;
   private boolean L;
   private static final long a = odd.rq(MethodHandles.lookup().lookupClass());
   private static final String d;
   private static final long[] e;
   private static final ConcurrentMap f;
   private static final Map h;
   private static final Object[] j = new Object[7];
   private static final String[] k = new String[7];

   private wP(char var1, char var2, int var3) {
      long var4 = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ a;
      long var6 = var4 ^ 35928831499778L;
      super();
      this.b = this::J;
      this.g = new l3();
      this.R = new CNw(od.L);
      this.c = w8.r;
   }

   wP j(Object[] var1) {
      pD var3 = (pD)var1[2];
      boolean var4 = (Boolean)var1[3];
      long var8 = (Long)var1[5];
      w8 var2 = (w8)var1[1];
      double var6 = (Double)var1[4];
      l3 var5 = (l3)var1[0];
      var8 = a ^ var8;
      long var10 = var8 ^ 52146333996006L;
      Object[] var10009 = new Object[]{null, null, null, null, null, null, var6};
      var10009[5] = var4;
      var10009[4] = null;
      var10009[3] = var10;
      var10009[2] = var3;
      var10009[1] = var2;
      var10009[0] = var5;
      return this.G(var10009);
   }

   wP W(Object[] var1) {
      pD var4 = (pD)var1[3];
      l3 var3 = (l3)var1[0];
      yZ var2 = (yZ)var1[2];
      long var5 = (Long)var1[1];
      var5 = a ^ var5;
      long var7 = var5 ^ 54366052483294L;
      w8 var10002 = w8.K;
      Object[] var10009 = new Object[]{null, null, null, null, null, null, 0.0};
      var10009[5] = false;
      var10009[4] = var2;
      var10009[3] = var7;
      var10009[2] = var4;
      var10009[1] = var10002;
      var10009[0] = var3;
      return this.G(var10009);
   }

   wP z(Object[] var1) {
      long var4 = (Long)var1[0];
      l3 var6 = (l3)var1[1];
      double var2 = (Double)var1[3];
      boolean var7 = (Boolean)var1[2];
      var4 = a ^ var4;
      long var8 = var4 ^ 69786314481184L;
      w8 var10002 = w8.r;
      Object[] var10009 = new Object[]{null, null, null, null, null, null, var2};
      var10009[5] = var7;
      var10009[4] = null;
      var10009[3] = var8;
      var10009[2] = null;
      var10009[1] = var10002;
      var10009[0] = var6;
      this.G(var10009);
      this.L = (boolean)a<"e">(32143, 8329872124346254563L ^ var4);
      return this;
   }

   private wP G(Object[] var1) {
      long var6 = (Long)var1[3];
      l3 var9 = (l3)var1[0];
      var6 = a ^ var6;
      this.g.k(new Object[]{var9});
      this.c = (w8)var1[1];
      this.n = (pD)var1[2];
      this.q = (yZ)var1[4];
      this.i = (Boolean)var1[5];
      this.S = (Double)var1[6];
      this.L = (boolean)a<"e">(8675, 1761743505272582147L ^ var6);
      return this;
   }

   public void a(So param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/wP.a J
      // 03: ldc2_w 63189853646403
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -7426545900846580665
      // 0b: lload 2
      // 0c: invokedynamic B (JJ)[Ljava/lang/String; bsm=a/wP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 4
      // 15: aload 0
      // 16: getfield a/wP.q La/yZ;
      // 19: astore 5
      // 1b: ifnonnull 48
      // 1e: aload 5
      // 20: ifnull 4d
      // 23: goto 30
      // 26: ldc2_w -7426616407600008497
      // 29: lload 2
      // 2a: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/wP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: aload 1
      // 31: getstatic a/wP.d Ljava/lang/String;
      // 34: aload 5
      // 36: invokeinterface a/So.X (Ljava/lang/String;La/yZ;)V 3
      // 3b: goto 48
      // 3e: ldc2_w -7426616407600008497
      // 41: lload 2
      // 42: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/wP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: aload 4
      // 4a: ifnull 77
      // 4d: aload 0
      // 4e: getfield a/wP.L Z
      // 51: ifne 77
      // 54: goto 61
      // 57: ldc2_w -7426616407600008497
      // 5a: lload 2
      // 5b: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/wP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: aload 1
      // 62: getstatic a/wP.d Ljava/lang/String;
      // 65: invokeinterface a/So.D (Ljava/lang/String;)V 2
      // 6a: goto 77
      // 6d: ldc2_w -7426616407600008497
      // 70: lload 2
      // 71: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/wP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: athrow
      // 77: aload 1
      // 78: aload 0
      // 79: getfield a/wP.b Ljava/util/function/Consumer;
      // 7c: invokeinterface a/So.H (Ljava/util/function/Consumer;)V 2
      // 81: return
      // try (12 -> 15): 16 a/Pl
      // try (13 -> 24): 25 a/Pl
      // try (29 -> 34): 35 a/Pl
      // try (31 -> 42): 43 a/Pl
   }

   private void J(long param1, RE param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/wP.a J
      // 003: lload 1
      // 004: lxor
      // 005: lstore 1
      // 006: lload 1
      // 007: dup2
      // 008: ldc2_w 128758227202802
      // 00b: lxor
      // 00c: lstore 4
      // 00e: dup2
      // 00f: ldc2_w 47739502992809
      // 012: lxor
      // 013: lstore 6
      // 015: pop2
      // 016: ldc2_w -5245297664199634020
      // 019: lload 1
      // 01a: invokedynamic B (JJ)[Ljava/lang/String; bsm=a/wP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01f: astore 8
      // 021: aload 0
      // 022: aload 8
      // 024: ifnonnull 0c4
      // 027: getfield a/wP.L Z
      // 02a: ifeq 07f
      // 02d: goto 03a
      // 030: ldc2_w -5245508357543961324
      // 033: lload 1
      // 034: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/wP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: athrow
      // 03a: aload 3
      // 03b: aload 0
      // 03c: getfield a/wP.g La/l3;
      // 03f: aload 0
      // 040: getfield a/wP.i Z
      // 043: aload 0
      // 044: getfield a/wP.S D
      // 047: lload 4
      // 049: bipush 5
      // 04a: anewarray 5
      // 04d: dup_x2
      // 04e: dup_x2
      // 04f: pop
      // 050: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 053: bipush 4
      // 054: swap
      // 055: aastore
      // 056: dup_x2
      // 057: dup_x2
      // 058: pop
      // 059: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 05c: bipush 3
      // 05d: swap
      // 05e: aastore
      // 05f: dup_x1
      // 060: swap
      // 061: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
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
      // 071: invokestatic a/wR.y ([Ljava/lang/Object;)V
      // 074: return
      // 075: ldc2_w -5245508357543961324
      // 078: lload 1
      // 079: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/wP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: athrow
      // 07f: lload 6
      // 081: aload 3
      // 082: aload 0
      // 083: getfield a/wP.g La/l3;
      // 086: aload 0
      // 087: getfield a/wP.i Z
      // 08a: aload 0
      // 08b: getfield a/wP.S D
      // 08e: aload 0
      // 08f: getfield a/wP.c La/w8;
      // 092: bipush 6
      // 094: anewarray 5
      // 097: dup_x1
      // 098: swap
      // 099: bipush 5
      // 09a: swap
      // 09b: aastore
      // 09c: dup_x2
      // 09d: dup_x2
      // 09e: pop
      // 09f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0a2: bipush 4
      // 0a3: swap
      // 0a4: aastore
      // 0a5: dup_x1
      // 0a6: swap
      // 0a7: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0aa: bipush 3
      // 0ab: swap
      // 0ac: aastore
      // 0ad: dup_x1
      // 0ae: swap
      // 0af: bipush 2
      // 0b0: swap
      // 0b1: aastore
      // 0b2: dup_x1
      // 0b3: swap
      // 0b4: bipush 1
      // 0b5: swap
      // 0b6: aastore
      // 0b7: dup_x2
      // 0b8: dup_x2
      // 0b9: pop
      // 0ba: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0bd: bipush 0
      // 0be: swap
      // 0bf: aastore
      // 0c0: invokestatic a/wR.q ([Ljava/lang/Object;)V
      // 0c3: aload 0
      // 0c4: aload 8
      // 0c6: lconst_0
      // 0c7: lload 1
      // 0c8: lcmp
      // 0c9: ifgt 11e
      // 0cc: ifnonnull 11c
      // 0cf: getfield a/wP.q La/yZ;
      // 0d2: ifnull 10e
      // 0d5: goto 0e2
      // 0d8: ldc2_w -5245508357543961324
      // 0db: lload 1
      // 0dc: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/wP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: athrow
      // 0e2: aload 0
      // 0e3: getfield a/wP.R La/CNw;
      // 0e6: aload 0
      // 0e7: getfield a/wP.n La/pD;
      // 0ea: aconst_null
      // 0eb: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 0ee: checkcast a/pD
      // 0f1: invokevirtual a/CNw.D (La/pD;)V
      // 0f4: aload 8
      // 0f6: aload 3
      // 0f7: aload 0
      // 0f8: getfield a/wP.R La/CNw;
      // 0fb: invokestatic a/Ww.x (La/RE;La/CNw;)V
      // 0fe: ifnull 15e
      // 101: goto 10e
      // 104: ldc2_w -5245508357543961324
      // 107: lload 1
      // 108: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/wP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: athrow
      // 10e: aload 0
      // 10f: goto 11c
      // 112: ldc2_w -5245508357543961324
      // 115: lload 1
      // 116: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/wP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: athrow
      // 11c: aload 8
      // 11e: ifnonnull 145
      // 121: getfield a/wP.c La/w8;
      // 124: invokevirtual a/w8.R ()Z
      // 127: ifeq 15e
      // 12a: goto 137
      // 12d: ldc2_w -5245508357543961324
      // 130: lload 1
      // 131: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/wP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: athrow
      // 137: aload 0
      // 138: goto 145
      // 13b: ldc2_w -5245508357543961324
      // 13e: lload 1
      // 13f: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/wP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: athrow
      // 145: getfield a/wP.R La/CNw;
      // 148: aload 0
      // 149: getfield a/wP.n La/pD;
      // 14c: aconst_null
      // 14d: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 150: checkcast a/pD
      // 153: invokevirtual a/CNw.D (La/pD;)V
      // 156: aload 3
      // 157: aload 0
      // 158: getfield a/wP.R La/CNw;
      // 15b: invokestatic a/Ww.L (La/RE;La/CNw;)V
      // 15e: return
      // try (18 -> 23): 24 a/Pl
      // try (21 -> 70): 70 a/Pl
      // try (123 -> 131): 132 a/Pl
      // try (129 -> 150): 151 a/Pl
      // try (136 -> 156): 157 a/Pl
      // try (161 -> 166): 167 a/Pl
      // try (163 -> 172): 173 a/Pl
   }

   static {
      a();
      long var11 = a ^ 88231862485744L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal("-ÕÅ\u0098\u008eDM\u0092ÞÇ\u0018\\\bq¤\u008a".getBytes("ISO-8859-1"));
      String var19 = a(var15).intern();
      int var10001 = -1;
      d = var19;
      h = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = "µ·\u0084.\u0086\u0011:!³ßú@\u0003Sl\u008d";
      int var5 = "µ·\u0084.\u0086\u0011:!³ßú@\u0003Sl\u008d".length();
      byte var2 = 0;

      do {
         var10001 = var2;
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
         byte var22 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      e = var6;
      f = new ConcurrentHashMap();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 10594;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = f.get(var14);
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
      long var5 = e[var3];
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
      Object[] var9 = (Object[])h.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            h.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/wP", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = f.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/wP" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      }

      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 2;
         case 1 -> 46;
         case 2 -> 33;
         case 3 -> 21;
         case 4 -> 17;
         case 5 -> 61;
         case 6 -> 29;
         case 7 -> 4;
         case 8 -> 63;
         case 9 -> 39;
         case 10 -> 31;
         case 11 -> 48;
         case 12 -> 23;
         case 13 -> 0;
         case 14 -> 10;
         case 15 -> 59;
         case 16 -> 34;
         case 17 -> 25;
         case 18 -> 42;
         case 19 -> 28;
         case 20 -> 20;
         case 21 -> 53;
         case 22 -> 47;
         case 23 -> 3;
         case 24 -> 37;
         case 25 -> 16;
         case 26 -> 5;
         case 27 -> 1;
         case 28 -> 12;
         case 29 -> 62;
         case 30 -> 22;
         case 31 -> 8;
         case 32 -> 7;
         case 33 -> 27;
         case 34 -> 44;
         case 35 -> 55;
         case 36 -> 51;
         case 37 -> 35;
         case 38 -> 60;
         case 39 -> 54;
         case 40 -> 32;
         case 41 -> 11;
         case 42 -> 38;
         case 43 -> 24;
         case 44 -> 41;
         case 45 -> 18;
         case 46 -> 9;
         case 47 -> 49;
         case 48 -> 14;
         case 49 -> 26;
         case 50 -> 13;
         case 51 -> 56;
         case 52 -> 58;
         case 53 -> 15;
         case 54 -> 30;
         case 55 -> 50;
         case 56 -> 43;
         case 57 -> 40;
         case 58 -> 6;
         case 59 -> 57;
         case 60 -> 19;
         case 61 -> 45;
         case 62 -> 36;
         default -> 52;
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

      k[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      j[0] = "\u0013d\r\u001e";
      j[1] = "Dhl\u001e";
      j[2] = "Ka0\u001b";
      j[3] = "\rs)\u007f}\u000bxS\"plD\u0005K1we\rm";
      j[4] = "\u0013B\u0000vOX\u0018M\u00119.V\u0013F\u0015c";
      j[5] = "]t^Xr\u0015\u0005y\u001e3wk\u0000/\u001aM}\u000bWhMI\u001eR\u0004+]P~\u0005C|Y3";
      j[6] = "` ^\u0018At<&\u001e]?}Y~\u0016\u001aPm6.VLR\u001f";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4], false, wP.class.getClassLoader());
            j[var4] = var5;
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            j[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  j[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(285711408722358L, 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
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
            j[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(285711408722358L, 0L);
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
                  j[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(285711408722358L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 229 && var8 != 164 && var8 != 239 && var8 != 249) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)j[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 194) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'B') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)j[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 229) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 164) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 239) {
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
         throw new RuntimeException("a/wP" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
