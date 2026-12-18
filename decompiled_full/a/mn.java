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

public class mn {
   public static final long N;
   private static final long X;
   public final HO d;
   public final LA E;
   public final HO Z;
   public final LA J;
   public final LA b;
   public final L0 f;
   public final L0 T;
   public final HO z;
   public final LM<CJY> o;
   private long x;
   private static AY[] l;
   private static final long a = odd.NH(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap e;
   private static final Map g = new HashMap(13);
   private static final long[] h;
   private static final ConcurrentMap i;
   private static final Map j;
   private static final Object[] k = new Object[12];
   private static final String[] m = new String[12];

   public mn(Uj var1) {
      long var2 = a ^ 60817138232963L;
      super();
      this.x = b<"h">(14229, 5638948511853873645L ^ var2);
      this.d = var1.u(false);
      this.E = var1.O(a<"h">(10420, 1771863640438859578L ^ var2));
      this.Z = var1.u(false);
      this.J = var1.O(a<"h">(10420, 1771863640438859578L ^ var2));
      this.b = var1.O(a<"h">(8450, 4376096860570250893L ^ var2));
      this.f = var1.Y(0.0F);
      this.T = var1.Y(0.0F);
      this.z = var1.u(true);
      this.o = var1.c(4);
   }

   public void X(L3 var1) {
      this.O(var1, aZ.P());
   }

   public void O(L3 param1, long param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/mn.a J
      // 003: ldc2_w 125767357565259
      // 006: lxor
      // 007: lstore 4
      // 009: aload 0
      // 00a: getfield a/mn.E La/LA;
      // 00d: aload 1
      // 00e: invokevirtual a/L3.Ux ()Ljava/lang/String;
      // 011: invokevirtual a/LA.M (Ljava/lang/CharSequence;)V
      // 014: aload 0
      // 015: getfield a/mn.Z La/HO;
      // 018: aload 1
      // 019: invokevirtual a/L3.RL ()Z
      // 01c: invokevirtual a/HO.B (Z)V
      // 01f: ldc2_w 3603869009201201704
      // 022: lload 4
      // 024: invokedynamic X (JJ)[La/AY; bsm=a/mn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: aload 0
      // 02a: getfield a/mn.J La/LA;
      // 02d: aload 1
      // 02e: invokevirtual a/L3.US ()Ljava/lang/String;
      // 031: invokevirtual a/LA.M (Ljava/lang/CharSequence;)V
      // 034: astore 6
      // 036: aload 0
      // 037: getfield a/mn.b La/LA;
      // 03a: aload 1
      // 03b: invokevirtual a/L3.Up ()Ljava/lang/String;
      // 03e: invokevirtual a/LA.M (Ljava/lang/CharSequence;)V
      // 041: aload 1
      // 042: aload 6
      // 044: ifnull 07d
      // 047: invokevirtual a/L3.XX ()F
      // 04a: invokestatic java/lang/Float.isFinite (F)Z
      // 04d: ifeq 07c
      // 050: goto 05e
      // 053: ldc2_w 3603777494826117938
      // 056: lload 4
      // 058: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/mn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: athrow
      // 05e: aload 0
      // 05f: getfield a/mn.f La/L0;
      // 062: aload 1
      // 063: invokevirtual a/L3.XX ()F
      // 066: fconst_0
      // 067: fconst_1
      // 068: invokestatic java/lang/Math.clamp (FFF)F
      // 06b: invokevirtual a/L0.T (F)V
      // 06e: goto 07c
      // 071: ldc2_w 3603777494826117938
      // 074: lload 4
      // 076: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/mn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: athrow
      // 07c: aload 1
      // 07d: invokevirtual a/L3.X9 ()F
      // 080: invokestatic java/lang/Float.isFinite (F)Z
      // 083: aload 6
      // 085: ifnull 0f8
      // 088: ifeq 0b7
      // 08b: goto 099
      // 08e: ldc2_w 3603777494826117938
      // 091: lload 4
      // 093: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/mn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: athrow
      // 099: aload 0
      // 09a: getfield a/mn.T La/L0;
      // 09d: aload 1
      // 09e: invokevirtual a/L3.X9 ()F
      // 0a1: fconst_0
      // 0a2: fconst_1
      // 0a3: invokestatic java/lang/Math.clamp (FFF)F
      // 0a6: invokevirtual a/L0.T (F)V
      // 0a9: goto 0b7
      // 0ac: ldc2_w 3603777494826117938
      // 0af: lload 4
      // 0b1: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/mn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: athrow
      // 0b7: aload 0
      // 0b8: getfield a/mn.z La/HO;
      // 0bb: aload 1
      // 0bc: invokevirtual a/L3.RA ()Z
      // 0bf: aload 6
      // 0c1: ifnull 127
      // 0c4: invokevirtual a/HO.B (Z)V
      // 0c7: aload 0
      // 0c8: getfield a/mn.o La/LM;
      // 0cb: aload 1
      // 0cc: invokevirtual a/L3.fL ()Ljava/util/List;
      // 0cf: invokedynamic applyAsInt ()Ljava/util/function/ToIntFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)I, a/CJY.AR ()I, (La/CJY;)I ]
      // 0d4: invokevirtual a/LM.N (Ljava/util/List;Ljava/util/function/ToIntFunction;)V
      // 0d7: aload 0
      // 0d8: getfield a/mn.x J
      // 0db: sipush 14229
      // 0de: ldc2_w 5639022378156764709
      // 0e1: lload 4
      // 0e3: lxor
      // 0e4: invokedynamic h (IJ)J bsm=a/mn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: lcmp
      // 0ea: goto 0f8
      // 0ed: ldc2_w 3603777494826117938
      // 0f0: lload 4
      // 0f2: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/mn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: athrow
      // 0f8: ifne 10e
      // 0fb: aload 0
      // 0fc: lload 2
      // 0fd: putfield a/mn.x J
      // 100: goto 10e
      // 103: ldc2_w 3603777494826117938
      // 106: lload 4
      // 108: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/mn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: athrow
      // 10e: aload 0
      // 10f: getfield a/mn.d La/HO;
      // 112: lload 2
      // 113: aload 0
      // 114: getfield a/mn.x J
      // 117: lsub
      // 118: sipush 1616
      // 11b: ldc2_w 8066676269540057058
      // 11e: lload 4
      // 120: lxor
      // 121: invokedynamic h (IJ)J bsm=a/mn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: lcmp
      // 127: aload 6
      // 129: ifnull 13e
      // 12c: iflt 141
      // 12f: goto 13d
      // 132: ldc2_w 3603777494826117938
      // 135: lload 4
      // 137: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/mn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: athrow
      // 13d: bipush 1
      // 13e: goto 142
      // 141: bipush 0
      // 142: invokevirtual a/HO.B (Z)V
      // 145: ldc2_w 3603957162761042477
      // 148: lload 4
      // 14a: invokedynamic X (JJ)Z bsm=a/mn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: ifne 16e
      // 152: bipush 5
      // 153: anewarray 231
      // 156: ldc2_w 3603800934241288340
      // 159: lload 4
      // 15b: invokedynamic X (Ljava/lang/Object;JJ)V bsm=a/mn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: goto 16e
      // 163: ldc2_w 3603777494826117938
      // 166: lload 4
      // 168: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/mn.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: athrow
      // 16e: return
      // try (23 -> 34): 35 a/Pl
      // try (31 -> 47): 48 a/Pl
      // try (53 -> 58): 59 a/Pl
      // try (57 -> 71): 72 a/Pl
      // try (76 -> 97): 98 a/Pl
      // try (102 -> 106): 107 a/Pl
      // try (123 -> 126): 127 a/Pl
      // try (134 -> 144): 145 a/Pl
   }

   public void u() {
      long var1 = a ^ 89738646138280L;
      this.d.B(false);
      this.x = b<"h">(14229, 5639059815533578950L ^ var1);
   }

   public static void q(AY[] var0) {
      l = var0;
   }

   public static AY[] d() {
      return l;
   }

   static {
      long var22 = a ^ 139732509751101L;
      a();
      AY[] var10000 = new AY[2];
      c<"X">(var10000, 5509389637268487906L, var22);
      Cipher var11;
      Cipher var25 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var22 << var12 * 8 >>> 56);
      }

      var25.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var17 = new long[2];
      int var14 = 0;
      String var15 = "%\u0097.lÒ ÅT\u0088yÿNeÛ\u0011ß";
      int var16 = "%\u0097.lÒ ÅT\u0088yÿNeÛ\u0011ß".length();
      byte var13 = 0;

      do {
         int var10001 = var13;
         var13 += 8;
         byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
         var10001 = var14++;
         long var19 = (var18[0] & 255L) << 56
            | (var18[1] & 255L) << 48
            | (var18[2] & 255L) << 40
            | (var18[3] & 255L) << 32
            | (var18[4] & 255L) << 24
            | (var18[5] & 255L) << 16
            | (var18[6] & 255L) << 8
            | var18[7] & 255L;
         byte[] var21 = var11.doFinal(
            new byte[]{
               (byte)(var19 >>> 56),
               (byte)(var19 >>> 48),
               (byte)(var19 >>> 40),
               (byte)(var19 >>> 32),
               (byte)(var19 >>> 24),
               (byte)(var19 >>> 16),
               (byte)(var19 >>> 8),
               (byte)var19
            }
         );
         long var10004 = (var21[0] & 255L) << 56
            | (var21[1] & 255L) << 48
            | (var21[2] & 255L) << 40
            | (var21[3] & 255L) << 32
            | (var21[4] & 255L) << 24
            | (var21[5] & 255L) << 16
            | (var21[6] & 255L) << 8
            | var21[7] & 255L;
         byte var35 = -1;
         var17[var10001] = var10004;
      } while (var13 < var16);

      c = var17;
      e = new ConcurrentHashMap();
      j = new HashMap(13);
      Cipher var0;
      Cipher var26 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var22 << var1 * 8 >>> 56);
      }

      var26.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[4];
      int var3 = 0;
      String var4 = "{=<Æ¾*\u0002Wpl~xÆª\u000fÿ";
      int var5 = "{=<Æ¾*\u0002Wpl~xÆª\u000fÿ".length();
      byte var2 = 0;

      label31:
      while (true) {
         int var29 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var29, var2).getBytes("ISO-8859-1");
         long[] var27 = var6;
         var29 = var3++;
         long var33 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var37 = -1;

         while (true) {
            long var8 = var33;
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
            long var40 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var37) {
               case 0:
                  var27[var29] = var40;
                  if (var2 >= var5) {
                     h = var6;
                     i = new ConcurrentHashMap();
                     N = b<"h">(28452, var22 ^ 1266732743299303649L);
                     X = b<"h">(17365, var22 ^ 3836767581745685522L);
                     return;
                  }
                  break;
               default:
                  var27[var29] = var40;
                  if (var2 < var5) {
                     continue label31;
                  }

                  var4 = "áþ\u0016\u0082/µêÌ\u0081¯\u000fGèK:w";
                  var5 = "áþ\u0016\u0082/µêÌ\u0081¯\u000fGèK:w".length();
                  var2 = 0;
            }

            byte var31 = var2;
            var2 += 8;
            var7 = var4.substring(var31, var2).getBytes("ISO-8859-1");
            var27 = var6;
            var29 = var3++;
            var33 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var37 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 23110;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = e.get(var14);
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
      Object[] var9 = (Object[])g.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            g.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/mn", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = e.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/mn" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 11187;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = i.get(var14);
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
      long var5 = h[var3];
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
      Object[] var9 = (Object[])j.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            j.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/mn", var15);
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
      var10000 = i.putIfAbsent(var14, var17);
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

   private static long b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/mn" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (m[var4] != null) {
         return var4;
      }

      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 59;
         case 1 -> 25;
         case 2 -> 57;
         case 3 -> 46;
         case 4 -> 39;
         case 5 -> 18;
         case 6 -> 55;
         case 7 -> 58;
         case 8 -> 14;
         case 9 -> 26;
         case 10 -> 24;
         case 11 -> 9;
         case 12 -> 49;
         case 13 -> 6;
         case 14 -> 48;
         case 15 -> 2;
         case 16 -> 27;
         case 17 -> 60;
         case 18 -> 16;
         case 19 -> 47;
         case 20 -> 10;
         case 21 -> 29;
         case 22 -> 28;
         case 23 -> 1;
         case 24 -> 52;
         case 25 -> 19;
         case 26 -> 17;
         case 27 -> 45;
         case 28 -> 53;
         case 29 -> 7;
         case 30 -> 51;
         case 31 -> 62;
         case 32 -> 61;
         case 33 -> 15;
         case 34 -> 22;
         case 35 -> 37;
         case 36 -> 44;
         case 37 -> 11;
         case 38 -> 31;
         case 39 -> 36;
         case 40 -> 41;
         case 41 -> 23;
         case 42 -> 8;
         case 43 -> 43;
         case 44 -> 35;
         case 45 -> 34;
         case 46 -> 42;
         case 47 -> 30;
         case 48 -> 21;
         case 49 -> 3;
         case 50 -> 0;
         case 51 -> 40;
         case 52 -> 12;
         case 53 -> 32;
         case 54 -> 13;
         case 55 -> 56;
         case 56 -> 20;
         case 57 -> 50;
         case 58 -> 54;
         case 59 -> 4;
         case 60 -> 63;
         case 61 -> 5;
         case 62 -> 38;
         default -> 33;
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

      m[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      k[0] = "OOf+";
      k[1] = "E3'\u0011\u0012p%";
      k[2] = void.class;
      m[2] = "java/lang/Void";
      k[3] = "NuN\u0005";
      k[4] = "{8hAl\u001a\u001b";
      k[5] = "!]mx";
      k[6] = boolean.class;
      m[6] = "java/lang/Boolean";
      k[7] = "i%/qY~b*>>8pi!:d";
      k[8] = "/5\r_@64s\u0000f[R\u007f;W\u001eGb!f\u000e\u0000\"h~o\u0014X\u001f=+2\u001ef";
      k[9] = "E;\u0001\u0003A@^}\f:J$\u00148ZS\u001e@^{\u0006E#\u001e\u0013=\u000b\u0007GTPa\u001d:";
      k[10] = "\u0004t?\u0015mMC4=^\r`?2g\u001ccE\u0004jl\u00077)";
      k[11] = "\"jO\\7J9,Be9.rd\u0015\u001d0\u001e,9L\u0003U";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(m[var4], false, mn.class.getClassLoader());
            k[var4] = var5;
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = m[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            k[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  k[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(538552961177288L, 0L);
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = m[var4];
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
            k[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(538552961177288L, 0L);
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
                  k[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(538552961177288L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'P' && var8 != 'k' && var8 != 'b' && var8 != 199) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)k[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 255) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'X') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)k[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'P') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'k') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'b') {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/mn" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
