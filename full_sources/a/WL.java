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
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

public class WL {
   private static final int o;
   private static final float[][] C;
   private static final long a = odd.ls(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map e;
   private static final Object[] f = new Object[13];
   private static final String[] g = new String[13];

   public static void B(Vec3 param0, float param1, int param2, yR param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/WL.a J
      // 03: ldc2_w 1083176012787
      // 06: lxor
      // 07: lstore 4
      // 09: lload 4
      // 0b: dup2
      // 0c: ldc2_w 107898041784277
      // 0f: lxor
      // 10: dup2
      // 11: bipush 48
      // 13: lushr
      // 14: l2i
      // 15: istore 6
      // 17: dup2
      // 18: bipush 16
      // 1a: lshl
      // 1b: bipush 48
      // 1d: lushr
      // 1e: l2i
      // 1f: istore 7
      // 21: dup2
      // 22: bipush 32
      // 24: lshl
      // 25: bipush 32
      // 27: lushr
      // 28: l2i
      // 29: istore 8
      // 2b: pop2
      // 2c: pop2
      // 2d: ldc2_w -3743494300891098559
      // 30: lload 4
      // 32: invokedynamic Â (JJ)Z bsm=a/WL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: aload 3
      // 38: invokestatic a/gW.z (La/yR;)La/yZ;
      // 3b: astore 10
      // 3d: invokestatic a/C02.h ()Lcom/mojang/blaze3d/vertex/PoseStack;
      // 40: astore 11
      // 42: istore 9
      // 44: aload 11
      // 46: invokevirtual com/mojang/blaze3d/vertex/PoseStack.pushPose ()V
      // 49: aload 11
      // 4b: aload 0
      // 4c: invokestatic a/C02.F (Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/world/phys/Vec3;)V
      // 4f: aload 11
      // 51: getstatic com/mojang/math/Axis.XP Lcom/mojang/math/Axis;
      // 54: ldc 90.0
      // 56: invokeinterface com/mojang/math/Axis.rotationDegrees (F)Lorg/joml/Quaternionf; 2
      // 5b: invokevirtual com/mojang/blaze3d/vertex/PoseStack.mulPose (Lorg/joml/Quaternionfc;)V
      // 5e: aload 11
      // 60: invokevirtual com/mojang/blaze3d/vertex/PoseStack.last ()Lcom/mojang/blaze3d/vertex/PoseStack$Pose;
      // 63: invokevirtual com/mojang/blaze3d/vertex/PoseStack$Pose.pose ()Lorg/joml/Matrix4f;
      // 66: invokestatic a/ZN.x (Lorg/joml/Matrix4fc;)La/g8;
      // 69: astore 12
      // 6b: aload 11
      // 6d: invokevirtual com/mojang/blaze3d/vertex/PoseStack.popPose ()V
      // 70: goto 7d
      // 73: astore 13
      // 75: aload 11
      // 77: invokevirtual com/mojang/blaze3d/vertex/PoseStack.popPose ()V
      // 7a: aload 13
      // 7c: athrow
      // 7d: new a/kB
      // 80: dup
      // 81: getstatic a/DV.q La/DV;
      // 84: getstatic a/n_.gB La/n_;
      // 87: aload 10
      // 89: iload 6
      // 8b: i2s
      // 8c: aload 10
      // 8e: iload 7
      // 90: i2c
      // 91: iload 8
      // 93: invokedynamic accept (SLa/yZ;CI)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, a/WL.lambda$renderTextured$0 (SLa/yZ;CILa/So;)V, (La/So;)V ]
      // 98: new a/Mh
      // 9b: dup
      // 9c: aload 12
      // 9e: fload 1
      // 9f: iload 2
      // a0: invokespecial a/Mh.<init> (La/g8;FI)V
      // a3: invokespecial a/kB.<init> (La/DV;La/n_;Ljava/lang/Object;Ljava/util/function/Consumer;La/r9;)V
      // a6: invokestatic a/C.z (La/C0J;)V
      // a9: ldc2_w -3743294182112440507
      // ac: lload 4
      // ae: invokedynamic Â (JJ)Z bsm=a/WL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: ifeq e3
      // b6: iload 9
      // b8: ifeq d8
      // bb: goto c9
      // be: ldc2_w -3742517075909627858
      // c1: lload 4
      // c3: invokedynamic Â (Ljava/lang/Object;JJ)La/Pl; bsm=a/WL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c8: athrow
      // c9: bipush 0
      // ca: goto d9
      // cd: ldc2_w -3742517075909627858
      // d0: lload 4
      // d2: invokedynamic Â (Ljava/lang/Object;JJ)La/Pl; bsm=a/WL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d7: athrow
      // d8: bipush 1
      // d9: ldc2_w -3743392554791771709
      // dc: lload 4
      // de: invokedynamic Â (ZJJ)V bsm=a/WL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e3: return
      // try (38 -> 53): 56 null
      // try (56 -> 57): 56 null
      // try (61 -> 87): 88 a/Pl
      // try (85 -> 94): 94 a/Pl
   }

   public static void J(Entity param0, int param1, float param2, float param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/WL.a J
      // 003: ldc2_w 108371035030186
      // 006: lxor
      // 007: lstore 4
      // 009: fload 3
      // 00a: invokestatic a/Gf.u (F)F
      // 00d: f2d
      // 00e: dstore 7
      // 010: dconst_1
      // 011: dload 7
      // 013: ldc2_w 0.44999998807907104
      // 016: dsub
      // 017: invokestatic java/lang/Math.sin (D)D
      // 01a: dadd
      // 01b: invokestatic java/lang/Math.abs (D)D
      // 01e: ldc2_w 2.0
      // 021: ddiv
      // 022: dstore 9
      // 024: dconst_1
      // 025: dload 7
      // 027: invokestatic java/lang/Math.sin (D)D
      // 02a: dadd
      // 02b: invokestatic java/lang/Math.abs (D)D
      // 02e: ldc2_w 2.0
      // 031: ddiv
      // 032: dstore 11
      // 034: aload 0
      // 035: fload 3
      // 036: invokevirtual net/minecraft/world/entity/Entity.getPosition (F)Lnet/minecraft/world/phys/Vec3;
      // 039: dconst_0
      // 03a: dload 9
      // 03c: aload 0
      // 03d: invokevirtual net/minecraft/world/entity/Entity.getBbHeight ()F
      // 040: f2d
      // 041: dmul
      // 042: dconst_0
      // 043: invokevirtual net/minecraft/world/phys/Vec3.add (DDD)Lnet/minecraft/world/phys/Vec3;
      // 046: astore 13
      // 048: ldc2_w -8838913486022433758
      // 04b: lload 4
      // 04d: invokedynamic Â (JJ)Z bsm=a/WL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 055: getfield net/minecraft/client/Minecraft.gameRenderer Lnet/minecraft/client/renderer/GameRenderer;
      // 058: invokevirtual net/minecraft/client/renderer/GameRenderer.mainCamera ()Lnet/minecraft/client/Camera;
      // 05b: invokevirtual net/minecraft/client/Camera.position ()Lnet/minecraft/world/phys/Vec3;
      // 05e: astore 14
      // 060: istore 6
      // 062: aload 13
      // 064: aload 14
      // 066: invokevirtual net/minecraft/world/phys/Vec3.subtract (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 069: astore 15
      // 06b: aload 0
      // 06c: getfield net/minecraft/world/entity/Entity.yOld D
      // 06f: aload 0
      // 070: invokevirtual net/minecraft/world/entity/Entity.getY ()D
      // 073: aload 0
      // 074: getfield net/minecraft/world/entity/Entity.yOld D
      // 077: dsub
      // 078: fload 3
      // 079: f2d
      // 07a: dmul
      // 07b: dadd
      // 07c: aload 14
      // 07e: getfield net/minecraft/world/phys/Vec3.y D
      // 081: dsub
      // 082: dload 11
      // 084: aload 0
      // 085: invokevirtual net/minecraft/world/entity/Entity.getBbHeight ()F
      // 088: f2d
      // 089: dmul
      // 08a: dadd
      // 08b: dstore 16
      // 08d: invokestatic a/C02.h ()Lcom/mojang/blaze3d/vertex/PoseStack;
      // 090: invokevirtual com/mojang/blaze3d/vertex/PoseStack.last ()Lcom/mojang/blaze3d/vertex/PoseStack$Pose;
      // 093: invokevirtual com/mojang/blaze3d/vertex/PoseStack$Pose.pose ()Lorg/joml/Matrix4f;
      // 096: invokestatic a/ZN.x (Lorg/joml/Matrix4fc;)La/g8;
      // 099: astore 18
      // 09b: new a/md
      // 09e: dup
      // 09f: aload 18
      // 0a1: aload 15
      // 0a3: dload 16
      // 0a5: d2f
      // 0a6: aload 0
      // 0a7: invokevirtual net/minecraft/world/entity/Entity.getBbWidth ()F
      // 0aa: fload 2
      // 0ab: iload 1
      // 0ac: sipush 5845
      // 0af: ldc2_w 700141280430626427
      // 0b2: lload 4
      // 0b4: lxor
      // 0b5: invokedynamic q (IJ)I bsm=a/WL.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: invokestatic a/Kf.d (II)I
      // 0bd: iload 1
      // 0be: bipush 0
      // 0bf: invokestatic a/Kf.d (II)I
      // 0c2: invokespecial a/md.<init> (La/g8;Lnet/minecraft/world/phys/Vec3;FFFII)V
      // 0c5: astore 19
      // 0c7: new a/kB
      // 0ca: dup
      // 0cb: getstatic a/DV.q La/DV;
      // 0ce: getstatic a/n_.F La/n_;
      // 0d1: aconst_null
      // 0d2: aconst_null
      // 0d3: aload 19
      // 0d5: invokespecial a/kB.<init> (La/DV;La/n_;Ljava/lang/Object;Ljava/util/function/Consumer;La/r9;)V
      // 0d8: invokestatic a/C.z (La/C0J;)V
      // 0db: iload 6
      // 0dd: ifne 115
      // 0e0: ldc2_w -8839361372711516644
      // 0e3: lload 4
      // 0e5: invokedynamic Â (JJ)Z bsm=a/WL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: ifeq 10a
      // 0ed: goto 0fb
      // 0f0: ldc2_w -8838724521846572681
      // 0f3: lload 4
      // 0f5: invokedynamic Â (Ljava/lang/Object;JJ)La/Pl; bsm=a/WL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: athrow
      // 0fb: bipush 0
      // 0fc: goto 10b
      // 0ff: ldc2_w -8838724521846572681
      // 102: lload 4
      // 104: invokedynamic Â (Ljava/lang/Object;JJ)La/Pl; bsm=a/WL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: athrow
      // 10a: bipush 1
      // 10b: ldc2_w -8839028270976550653
      // 10e: lload 4
      // 110: invokedynamic Â (ZJJ)V bsm=a/WL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: return
      // try (98 -> 113): 114 a/Pl
      // try (109 -> 120): 120 a/Pl
   }

   static {
      a();
      long var11 = a ^ 117733470820266L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal("\u0015è}\u008a\u008f9\u0087\u0087\u00916\u000bHÑ<P`".getBytes("ISO-8859-1"));
      String var19 = a(var15).intern();
      int var10001 = -1;
      b = var19;
      e = new HashMap(13);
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
      String var4 = "m!\u0007Ø\u0086Üp\u0092$ì\u0088ó\u009cRM%";
      int var5 = "m!\u0007Ø\u0086Üp\u0092$ì\u0088ó\u009cRM%".length();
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

      c = var6;
      d = new ConcurrentHashMap();
      o = a<"q">(20316, var11 ^ 2840411213563108083L);
      C = new float[][]{{0.0F, 1.0F}, {1.0F, 1.0F}, {1.0F, 0.0F}, {0.0F, 0.0F}};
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 1529;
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
         throw new RuntimeException("a/WL", var15);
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
         throw new RuntimeException("a/WL" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 1 -> 1;
         case 2 -> 55;
         case 3 -> 17;
         case 4 -> 28;
         case 5 -> 26;
         case 6 -> 9;
         case 7 -> 14;
         case 8 -> 16;
         case 9 -> 53;
         case 10 -> 42;
         case 11 -> 52;
         case 12 -> 33;
         case 13 -> 47;
         case 14 -> 39;
         case 15 -> 25;
         case 16 -> 0;
         case 17 -> 37;
         case 18 -> 38;
         case 19 -> 44;
         case 20 -> 49;
         case 21 -> 31;
         case 22 -> 13;
         case 23 -> 18;
         case 24 -> 12;
         case 25 -> 23;
         case 26 -> 63;
         case 27 -> 50;
         case 28 -> 20;
         case 29 -> 19;
         case 30 -> 21;
         case 31 -> 32;
         case 32 -> 7;
         case 33 -> 54;
         case 34 -> 6;
         case 35 -> 40;
         case 36 -> 46;
         case 37 -> 56;
         case 38 -> 61;
         case 39 -> 62;
         case 40 -> 3;
         case 41 -> 30;
         case 42 -> 5;
         case 43 -> 10;
         case 44 -> 57;
         case 45 -> 59;
         case 46 -> 43;
         case 47 -> 2;
         case 48 -> 4;
         case 49 -> 24;
         case 50 -> 34;
         case 51 -> 45;
         case 52 -> 22;
         case 53 -> 8;
         case 54 -> 11;
         case 55 -> 60;
         case 56 -> 41;
         case 57 -> 58;
         case 58 -> 36;
         case 59 -> 35;
         case 60 -> 27;
         case 61 -> 48;
         case 62 -> 51;
         default -> 15;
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
      f[0] = "&\n~\u0017";
      f[1] = boolean.class;
      g[1] = "java/lang/Boolean";
      f[2] = void.class;
      g[2] = "java/lang/Void";
      f[3] = "\u0019B6t";
      f[4] = "\u001e_\u0003_";
      f[5] = "+\u001d\u0012\u000f";
      f[6] = "\u001d7GQ\rE\u00168V\u001elK\u001d3RD";
      f[7] = "r`\u001eCnI/&\u0010W^\u001fIe\u000f]0F1:AZ4vr!\u001e]n\u000e-o\u0019Y^";
      f[8] = "\u000f\u000b~].W\u000e\u0019 \u0016AU5[$\u00158\u001d\n\u0010bI1-\f\u0010`B/BX\u0000~FA";
      f[9] = "8%<\u001dvE.%(t\\+ox\u007f\r(\u0014$>#\u0004\u0018";
      f[10] = "Gn\u001c-bQQn\bDr?\u00103_=<\u0000[u\u00034\f";
      f[11] = ">P\u0006v^L(P\u0012\u001f~\"i\rEf\u0000\u001d\"K\u0019o0\u001b\"I\u0012q_O2W\u0016\u001f";
      f[12] = "{<Ysb8z.\u00078\r\"Al\u0003;tr~'Eg}B";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, WL.class.getClassLoader());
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
            var12 = b(462547743645895L, 0L);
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
            var23 = b(462547743645895L, 0L);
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
            var23 = b(462547743645895L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 165 && var8 != 170 && var8 != 'T' && var8 != 251) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 229) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 194) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 165) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 170) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'T') {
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
         throw new RuntimeException("a/WL" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
