package a;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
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
import net.minecraft.client.renderer.Projection;
import net.minecraft.client.renderer.ProjectionMatrixBuffer;
import net.minecraft.client.renderer.texture.AbstractTexture;

class o7 implements AutoCloseable {
   private static final float M = -1000.0F;
   private static final float m = 1000.0F;
   private static final int C;
   private final Projection E;
   private final ProjectionMatrixBuffer z;
   private CE9 Q;
   private GpuTexture d;
   private GpuTextureView f;
   private int k;
   private int Z;
   private static final long a = odd.bu(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final long[] g;
   private static final ConcurrentMap h;
   private static final Map i;
   private static final Object[] j = new Object[7];
   private static final String[] l = new String[7];

   private o7(long var1) {
      var1 = a ^ var1;
      super();
      this.E = new Projection();
      this.z = new ProjectionMatrixBuffer(a<"b">(27527, 4889834405833977993L ^ var1));
   }

   void L(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: pop
      // 00c: getstatic a/o7.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 68085419636866
      // 017: lxor
      // 018: dup2
      // 019: bipush 48
      // 01b: lushr
      // 01c: l2i
      // 01d: istore 6
      // 01f: dup2
      // 020: bipush 16
      // 022: lshl
      // 023: bipush 32
      // 025: lushr
      // 026: l2i
      // 027: istore 7
      // 029: dup2
      // 02a: bipush 48
      // 02c: lshl
      // 02d: bipush 48
      // 02f: lushr
      // 030: l2i
      // 031: istore 8
      // 033: pop2
      // 034: pop2
      // 035: ldc2_w 2761465101880559612
      // 038: lload 2
      // 039: invokedynamic â (JJ)[I bsm=a/o7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: bipush 1
      // 03f: aload 1
      // 040: bipush 0
      // 041: aaload
      // 042: checkcast java/lang/Integer
      // 045: invokevirtual java/lang/Integer.intValue ()I
      // 048: invokestatic java/lang/Math.max (II)I
      // 04b: istore 10
      // 04d: bipush 1
      // 04e: aload 1
      // 04f: bipush 1
      // 050: aaload
      // 051: checkcast java/lang/Integer
      // 054: invokevirtual java/lang/Integer.intValue ()I
      // 057: invokestatic java/lang/Math.max (II)I
      // 05a: istore 11
      // 05c: astore 9
      // 05e: aload 0
      // 05f: aload 9
      // 061: ifnonnull 0d5
      // 064: getfield a/o7.Q La/CE9;
      // 067: ifnull 0c7
      // 06a: goto 077
      // 06d: ldc2_w 2761377237098227643
      // 070: lload 2
      // 071: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/o7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: athrow
      // 077: aload 0
      // 078: aload 9
      // 07a: ifnonnull 0d5
      // 07d: goto 08a
      // 080: ldc2_w 2761377237098227643
      // 083: lload 2
      // 084: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/o7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: athrow
      // 08a: getfield a/o7.k I
      // 08d: iload 10
      // 08f: if_icmplt 0c7
      // 092: goto 09f
      // 095: ldc2_w 2761377237098227643
      // 098: lload 2
      // 099: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/o7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: athrow
      // 09f: aload 0
      // 0a0: aload 9
      // 0a2: ifnonnull 0d5
      // 0a5: goto 0b2
      // 0a8: ldc2_w 2761377237098227643
      // 0ab: lload 2
      // 0ac: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/o7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: athrow
      // 0b2: getfield a/o7.Z I
      // 0b5: iload 11
      // 0b7: if_icmpge 13e
      // 0ba: goto 0c7
      // 0bd: ldc2_w 2761377237098227643
      // 0c0: lload 2
      // 0c1: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/o7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: athrow
      // 0c7: aload 0
      // 0c8: goto 0d5
      // 0cb: ldc2_w 2761377237098227643
      // 0ce: lload 2
      // 0cf: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/o7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: athrow
      // 0d5: aload 0
      // 0d6: getfield a/o7.k I
      // 0d9: iload 10
      // 0db: sipush 22718
      // 0de: ldc2_w 7937955696578901550
      // 0e1: lload 2
      // 0e2: lxor
      // 0e3: invokedynamic v (IJ)I bsm=a/o7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: invokestatic net/minecraft/util/Mth.roundToward (II)I
      // 0eb: invokestatic java/lang/Math.max (II)I
      // 0ee: aload 0
      // 0ef: getfield a/o7.Z I
      // 0f2: iload 11
      // 0f4: sipush 22718
      // 0f7: ldc2_w 7937955696578901550
      // 0fa: lload 2
      // 0fb: lxor
      // 0fc: invokedynamic v (IJ)I bsm=a/o7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: invokestatic net/minecraft/util/Mth.roundToward (II)I
      // 104: invokestatic java/lang/Math.max (II)I
      // 107: iload 6
      // 109: i2c
      // 10a: swap
      // 10b: iload 7
      // 10d: iload 8
      // 10f: bipush 5
      // 110: anewarray 4
      // 113: dup_x1
      // 114: swap
      // 115: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 118: bipush 4
      // 119: swap
      // 11a: aastore
      // 11b: dup_x1
      // 11c: swap
      // 11d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 120: bipush 3
      // 121: swap
      // 122: aastore
      // 123: dup_x1
      // 124: swap
      // 125: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 128: bipush 2
      // 129: swap
      // 12a: aastore
      // 12b: dup_x1
      // 12c: swap
      // 12d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 130: bipush 1
      // 131: swap
      // 132: aastore
      // 133: dup_x1
      // 134: swap
      // 135: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 138: bipush 0
      // 139: swap
      // 13a: aastore
      // 13b: invokevirtual a/o7.n ([Ljava/lang/Object;)V
      // 13e: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 141: invokevirtual com/mojang/blaze3d/systems/GpuDevice.createCommandEncoder ()Lcom/mojang/blaze3d/systems/CommandEncoder;
      // 144: aload 0
      // 145: getfield a/o7.Q La/CE9;
      // 148: bipush 0
      // 149: anewarray 4
      // 14c: invokevirtual a/CE9.w ([Ljava/lang/Object;)Lcom/mojang/blaze3d/textures/GpuTexture;
      // 14f: getstatic net/minecraft/client/gui/render/GuiRenderer.CLEAR_COLOR Lorg/joml/Vector4fc;
      // 152: aload 0
      // 153: getfield a/o7.d Lcom/mojang/blaze3d/textures/GpuTexture;
      // 156: dconst_0
      // 157: bipush 0
      // 158: aload 0
      // 159: getfield a/o7.Z I
      // 15c: iload 11
      // 15e: isub
      // 15f: iload 10
      // 161: iload 11
      // 163: invokevirtual com/mojang/blaze3d/systems/CommandEncoder.clearColorAndDepthTextures (Lcom/mojang/blaze3d/textures/GpuTexture;Lorg/joml/Vector4fc;Lcom/mojang/blaze3d/textures/GpuTexture;DIIII)V
      // 166: return
      // try (57 -> 62): 63 a/Pl
      // try (60 -> 70): 71 a/Pl
      // try (67 -> 78): 79 a/Pl
      // try (75 -> 86): 87 a/Pl
      // try (83 -> 94): 95 a/Pl
      // try (91 -> 100): 101 a/Pl
   }

   float G(Object[] var1) {
      int var2 = (Integer)var1[0];
      return (float)var2 / this.k;
   }

   float A(Object[] var1) {
      int var2 = (Integer)var1[0];
      return (float)(this.Z - var2) / this.Z;
   }

   AbstractTexture A(Object[] var1) {
      return this.Q;
   }

   GpuTextureView K(Object[] var1) {
      return this.Q.getTextureView();
   }

   GpuTextureView c(Object[] var1) {
      return this.f;
   }

   Projection d(Object[] var1) {
      return this.E;
   }

   ProjectionMatrixBuffer L(Object[] var1) {
      return this.z;
   }

   private void n(Object[] var1) {
      int var2 = (Integer)var1[1];
      int var5 = (Integer)var1[3];
      int var4 = (Integer)var1[4];
      int var3 = (Integer)var1[0];
      int var6 = (Integer)var1[2];
      long var7 = ((long)var2 << 48 | (long)var5 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ a;
      long var9 = var7 ^ 47838618655610L;
      long var11 = var7 ^ 43380612282501L;
      this.S(new Object[]{var11});
      this.k = var3;
      this.Z = var6;
      this.Q = new CE9(var9, var3, var6);
      this.d = RenderSystem.getDevice()
         .createTexture(a<"b">(25906, 8057180558975061669L ^ var7), b<"v">(29916, 2133603168742590487L ^ var7), GpuFormat.D32_FLOAT, var3, var6, 1, 1);
      this.f = RenderSystem.getDevice().createTextureView(this.d);
      this.E.setupOrtho(-1000.0F, 1000.0F, var3, var6, true);
   }

   private void S(Object[] param1) {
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
      // 0c: getstatic a/o7.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 7373988501396047867
      // 15: lload 2
      // 16: invokedynamic â (JJ)[I bsm=a/o7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 0
      // 1e: aload 4
      // 20: ifnonnull 50
      // 23: getfield a/o7.Q La/CE9;
      // 26: ifnull 4f
      // 29: goto 36
      // 2c: ldc2_w 7373935683551537084
      // 2f: lload 2
      // 30: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/o7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: getfield a/o7.Q La/CE9;
      // 3a: invokevirtual a/CE9.close ()V
      // 3d: aload 0
      // 3e: aconst_null
      // 3f: putfield a/o7.Q La/CE9;
      // 42: goto 4f
      // 45: ldc2_w 7373935683551537084
      // 48: lload 2
      // 49: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/o7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: aload 0
      // 50: aload 4
      // 52: lconst_1
      // 53: lload 2
      // 54: lcmp
      // 55: ifgt 8a
      // 58: ifnonnull 88
      // 5b: getfield a/o7.f Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 5e: ifnull 87
      // 61: goto 6e
      // 64: ldc2_w 7373935683551537084
      // 67: lload 2
      // 68: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/o7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: aload 0
      // 6f: getfield a/o7.f Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 72: invokevirtual com/mojang/blaze3d/textures/GpuTextureView.close ()V
      // 75: aload 0
      // 76: aconst_null
      // 77: putfield a/o7.f Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 7a: goto 87
      // 7d: ldc2_w 7373935683551537084
      // 80: lload 2
      // 81: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/o7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: athrow
      // 87: aload 0
      // 88: aload 4
      // 8a: ifnonnull b5
      // 8d: getfield a/o7.d Lcom/mojang/blaze3d/textures/GpuTexture;
      // 90: ifnull b9
      // 93: goto a0
      // 96: ldc2_w 7373935683551537084
      // 99: lload 2
      // 9a: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/o7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f: athrow
      // a0: aload 0
      // a1: getfield a/o7.d Lcom/mojang/blaze3d/textures/GpuTexture;
      // a4: invokevirtual com/mojang/blaze3d/textures/GpuTexture.close ()V
      // a7: aload 0
      // a8: goto b5
      // ab: ldc2_w 7373935683551537084
      // ae: lload 2
      // af: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/o7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4: athrow
      // b5: aconst_null
      // b6: putfield a/o7.d Lcom/mojang/blaze3d/textures/GpuTexture;
      // b9: return
      // try (16 -> 21): 22 a/Pl
      // try (19 -> 32): 33 a/Pl
      // try (38 -> 46): 47 a/Pl
      // try (44 -> 57): 58 a/Pl
      // try (63 -> 67): 68 a/Pl
      // try (65 -> 76): 77 a/Pl
   }

   @Override
   public void close() {
      long var1 = a ^ 56991972071705L;
      long var3 = var1 ^ 26197058092877L;
      this.S(new Object[]{var3});
      this.z.close();
   }

   static {
      a();
      long var11 = a ^ 81809702657206L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[2];
      int var18 = 0;
      String var17 = "RòwFå\u000e\u007fXP\u0006,\u000b`GÜRh¾Ú¦û\u0093\u009a\u008e#ù0Å\u0082µ\u0003ú\fÇP=\u0086ÑV\u0097 \u008dà\u009a<mÈqã2\u009c\u0080\u008c\u0099ãþÂJÐ''\u0007W½´\u0006\b\u009dðO+Q.";
      int var19 = "RòwFå\u000e\u007fXP\u0006,\u000b`GÜRh¾Ú¦û\u0093\u009a\u008e#ù0Å\u0082µ\u0003ú\fÇP=\u0086ÑV\u0097 \u008dà\u009a<mÈqã2\u009c\u0080\u008c\u0099ãþÂJÐ''\u0007W½´\u0006\b\u009dðO+Q."
         .length();
      char var16 = '(';
      int var15 = -1;

      while (true) {
         byte[] var21 = var13.doFinal(var17.substring(++var15, var15 + var16).getBytes("ISO-8859-1"));
         String var27 = a(var21).intern();
         int var10001 = -1;
         var20[var18++] = var27;
         if ((var15 += var16) >= var19) {
            b = var20;
            c = new ConcurrentHashMap();
            i = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[3];
            int var3 = 0;
            String var4 = "Ú¬Ï-Ò\u007fê^\u0090+aÀ$`¼ü4@jô\u0082\u0018\u008a0";
            int var5 = "Ú¬Ï-Ò\u007fê^\u0090+aÀ$`¼ü4@jô\u0082\u0018\u008a0".length();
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
               byte var31 = -1;
               var6[var10001] = var10004;
            } while (var2 < var5);

            g = var6;
            h = new ConcurrentHashMap();
            C = b<"v">(21064, var11 ^ 9166923342687317221L);
            return;
         }

         var16 = var17.charAt(var15);
      }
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 24476;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])e.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/o7", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = b[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = c.putIfAbsent(var10, var13);
      if (var10000 == null) {
         var10000 = var13;
      }

      return (String)var10000;
   }

   private static String a(int var0, long var1, String var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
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
         throw new RuntimeException("a/o7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 18625;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = h.get(var14);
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
      long var5 = g[var3];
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
      Object[] var9 = (Object[])i.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            i.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/o7", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = h.putIfAbsent(var14, var17);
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

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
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
         throw new RuntimeException("a/o7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      }

      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 44;
         case 1 -> 39;
         case 2 -> 62;
         case 3 -> 7;
         case 4 -> 16;
         case 5 -> 34;
         case 6 -> 2;
         case 7 -> 60;
         case 8 -> 49;
         case 9 -> 20;
         case 10 -> 13;
         case 11 -> 26;
         case 12 -> 33;
         case 13 -> 27;
         case 14 -> 29;
         case 15 -> 59;
         case 16 -> 54;
         case 17 -> 1;
         case 18 -> 14;
         case 19 -> 37;
         case 20 -> 18;
         case 21 -> 35;
         case 22 -> 40;
         case 23 -> 51;
         case 24 -> 22;
         case 25 -> 48;
         case 26 -> 43;
         case 27 -> 24;
         case 28 -> 12;
         case 29 -> 9;
         case 30 -> 30;
         case 31 -> 52;
         case 32 -> 25;
         case 33 -> 42;
         case 34 -> 50;
         case 35 -> 63;
         case 36 -> 57;
         case 37 -> 31;
         case 38 -> 46;
         case 39 -> 8;
         case 40 -> 5;
         case 41 -> 3;
         case 42 -> 32;
         case 43 -> 36;
         case 44 -> 6;
         case 45 -> 17;
         case 46 -> 15;
         case 47 -> 11;
         case 48 -> 47;
         case 49 -> 4;
         case 50 -> 28;
         case 51 -> 38;
         case 52 -> 19;
         case 53 -> 56;
         case 54 -> 53;
         case 55 -> 0;
         case 56 -> 55;
         case 57 -> 41;
         case 58 -> 23;
         case 59 -> 21;
         case 60 -> 45;
         case 61 -> 10;
         case 62 -> 61;
         default -> 58;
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

      l[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      j[0] = ")pFQ";
      j[1] = "s2\n\f";
      j[2] = "T\u0018MX";
      j[3] = "Up";
      j[4] = "@?9MpxK0(\u0002\u0011v@;,X";
      j[5] = "TVd/9OV\u00034L1=\u000b\\25!EJ\b04X\u0004\u0002Ts5 EVVrL";
      j[6] = "\u0001U06p\u001c[\u0005ec\f?8\u00000>h\tTZ?f|x";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4], false, o7.class.getClassLoader());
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

      String var6 = l[var4];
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
            var12 = b(327374143911329L, 0L);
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

      String var6 = l[var4];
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
            var23 = b(327374143911329L, 0L);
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
            var23 = b(327374143911329L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 198 && var8 != 'Y' && var8 != 240 && var8 != 163) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)j[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 201) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 226) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)j[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 198) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'Y') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 240) {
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
         throw new RuntimeException("a/o7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
