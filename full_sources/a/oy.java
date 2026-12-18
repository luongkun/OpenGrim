package a;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.pipeline.TextureTarget;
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

class oy extends TextureTarget {
   private final boolean X;
   private boolean C;
   private static final long a = odd.iv(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[19];
   private static final String[] f = new String[19];

   oy(long var1, String var3, boolean var4) {
      var1 = a ^ var1;
      long var5 = var1 ^ 19312477922111L;
      long var7 = var1 ^ 32411341485816L;
      super(
         var3,
         b<"v">(-7448086098593983864L, var1).getWindow().getWidth(),
         b<"v">(-7448086098593983864L, var1).getWindow().getHeight(),
         var4,
         GpuFormat.RGBA8_UNORM
      );
      this.X = var4;
      b<"Ò">(this, new Object[]{var5}, -7447594189295779510L, var1);
      b<"Z">(-7447727400782895330L, var1);
      b<"Ò">(this, new Object[]{var7}, -7447646249668637923L, var1);

      try {
         if (b<"Z">(-7448035878648703595L, var1)) {
            b<"Z">("YJ7dUc", -7447782319715742192L, var1);
         }
      } catch (Pl var10) {
         throw b<"Z">(var10, -7447905238727491004L, var1);
      }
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
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/oy.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 17867900200408
      // 17: lxor
      // 18: lstore 4
      // 1a: pop2
      // 1b: ldc2_w 5441569194044994622
      // 1e: lload 2
      // 1f: invokedynamic Z (JJ)Ljava/lang/String; bsm=a/oy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: ldc2_w 5441219290971832744
      // 27: lload 2
      // 28: invokedynamic v (JJ)Lnet/minecraft/client/Minecraft; bsm=a/oy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: getfield net/minecraft/client/Minecraft.gameRenderer Lnet/minecraft/client/renderer/GameRenderer;
      // 30: invokevirtual net/minecraft/client/renderer/GameRenderer.mainRenderTarget ()Lcom/mojang/blaze3d/pipeline/RenderTarget;
      // 33: astore 7
      // 35: astore 6
      // 37: aload 7
      // 39: getfield com/mojang/blaze3d/pipeline/RenderTarget.width I
      // 3c: istore 8
      // 3e: aload 7
      // 40: getfield com/mojang/blaze3d/pipeline/RenderTarget.height I
      // 43: istore 9
      // 45: iload 8
      // 47: aload 6
      // 49: ifnonnull 5e
      // 4c: ifle 73
      // 4f: goto 5c
      // 52: ldc2_w 5441391370042757476
      // 55: lload 2
      // 56: invokedynamic Z (Ljava/lang/Object;JJ)La/Pl; bsm=a/oy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: iload 9
      // 5e: aload 6
      // 60: ifnonnull 76
      // 63: ifgt 74
      // 66: goto 73
      // 69: ldc2_w 5441391370042757476
      // 6c: lload 2
      // 6d: invokedynamic Z (Ljava/lang/Object;JJ)La/Pl; bsm=a/oy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: athrow
      // 73: return
      // 74: iload 8
      // 76: aload 0
      // 77: lconst_0
      // 78: lload 2
      // 79: lcmp
      // 7a: ifge a5
      // 7d: aload 6
      // 7f: ifnonnull a5
      // 82: getfield a/oy.width I
      // 85: if_icmpne ab
      // 88: goto 95
      // 8b: ldc2_w 5441391370042757476
      // 8e: lload 2
      // 8f: invokedynamic Z (Ljava/lang/Object;JJ)La/Pl; bsm=a/oy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: athrow
      // 95: iload 9
      // 97: aload 0
      // 98: goto a5
      // 9b: ldc2_w 5441391370042757476
      // 9e: lload 2
      // 9f: invokedynamic Z (Ljava/lang/Object;JJ)La/Pl; bsm=a/oy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: athrow
      // a5: getfield a/oy.height I
      // a8: if_icmpeq d9
      // ab: aload 0
      // ac: iload 8
      // ae: iload 9
      // b0: invokevirtual a/oy.resize (II)V
      // b3: aload 0
      // b4: lload 4
      // b6: bipush 1
      // b7: anewarray 67
      // ba: dup_x2
      // bb: dup_x2
      // bc: pop
      // bd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c0: bipush 0
      // c1: swap
      // c2: aastore
      // c3: ldc2_w 5441659017386383421
      // c6: lload 2
      // c7: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/oy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cc: goto d9
      // cf: ldc2_w 5441391370042757476
      // d2: lload 2
      // d3: invokedynamic Z (Ljava/lang/Object;JJ)La/Pl; bsm=a/oy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d8: athrow
      // d9: return
      // try (34 -> 38): 39 a/Pl
      // try (44 -> 47): 48 a/Pl
      // try (54 -> 63): 64 a/Pl
      // try (61 -> 70): 71 a/Pl
      // try (75 -> 95): 96 a/Pl
   }

   void B(Object[] param1) {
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
      // 0c: getstatic a/oy.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 6792372388871709177
      // 15: lload 2
      // 16: invokedynamic Z (JJ)Ljava/lang/String; bsm=a/oy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 4
      // 1f: aload 0
      // 20: invokevirtual a/oy.getColorTexture ()Lcom/mojang/blaze3d/textures/GpuTexture;
      // 23: astore 5
      // 25: ifnonnull 58
      // 28: aload 5
      // 2a: ifnonnull 59
      // 2d: goto 3a
      // 30: ldc2_w 6792756954329138339
      // 33: lload 2
      // 34: invokedynamic Z (Ljava/lang/Object;JJ)La/Pl; bsm=a/oy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aload 0
      // 3b: sipush 29993
      // 3e: ldc2_w 4379464812834019245
      // 41: lload 2
      // 42: lxor
      // 43: invokedynamic p (IJ)I bsm=a/oy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: putfield a/oy.C Z
      // 4b: goto 58
      // 4e: ldc2_w 6792756954329138339
      // 51: lload 2
      // 52: invokedynamic Z (Ljava/lang/Object;JJ)La/Pl; bsm=a/oy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: return
      // 59: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 5c: invokevirtual com/mojang/blaze3d/systems/GpuDevice.createCommandEncoder ()Lcom/mojang/blaze3d/systems/CommandEncoder;
      // 5f: astore 6
      // 61: aload 0
      // 62: ldc2_w 8988249330127181914
      // 65: lload 2
      // 66: lcmp
      // 67: iflt 90
      // 6a: aload 4
      // 6c: ifnonnull 90
      // 6f: getfield a/oy.X Z
      // 72: ifeq bd
      // 75: goto 82
      // 78: ldc2_w 6792756954329138339
      // 7b: lload 2
      // 7c: invokedynamic Z (Ljava/lang/Object;JJ)La/Pl; bsm=a/oy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: athrow
      // 82: aload 0
      // 83: goto 90
      // 86: ldc2_w 6792756954329138339
      // 89: lload 2
      // 8a: invokedynamic Z (Ljava/lang/Object;JJ)La/Pl; bsm=a/oy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: athrow
      // 90: invokevirtual a/oy.getDepthTexture ()Lcom/mojang/blaze3d/textures/GpuTexture;
      // 93: ifnull bd
      // 96: aload 6
      // 98: aload 5
      // 9a: getstatic net/minecraft/client/gui/render/GuiRenderer.CLEAR_COLOR Lorg/joml/Vector4fc;
      // 9d: aload 0
      // 9e: invokevirtual a/oy.getDepthTexture ()Lcom/mojang/blaze3d/textures/GpuTexture;
      // a1: dconst_0
      // a2: invokevirtual com/mojang/blaze3d/systems/CommandEncoder.clearColorAndDepthTextures (Lcom/mojang/blaze3d/textures/GpuTexture;Lorg/joml/Vector4fc;Lcom/mojang/blaze3d/textures/GpuTexture;D)V
      // a5: lconst_0
      // a6: lload 2
      // a7: lcmp
      // a8: ifgt e5
      // ab: aload 4
      // ad: ifnull d4
      // b0: goto bd
      // b3: ldc2_w 6792756954329138339
      // b6: lload 2
      // b7: invokedynamic Z (Ljava/lang/Object;JJ)La/Pl; bsm=a/oy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc: athrow
      // bd: aload 6
      // bf: aload 5
      // c1: getstatic net/minecraft/client/gui/render/GuiRenderer.CLEAR_COLOR Lorg/joml/Vector4fc;
      // c4: invokevirtual com/mojang/blaze3d/systems/CommandEncoder.clearColorTexture (Lcom/mojang/blaze3d/textures/GpuTexture;Lorg/joml/Vector4fc;)V
      // c7: goto d4
      // ca: ldc2_w 6792756954329138339
      // cd: lload 2
      // ce: invokedynamic Z (Ljava/lang/Object;JJ)La/Pl; bsm=a/oy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d3: athrow
      // d4: aload 0
      // d5: sipush 29993
      // d8: ldc2_w 4379464812834019245
      // db: lload 2
      // dc: lxor
      // dd: invokedynamic p (IJ)I bsm=a/oy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e2: putfield a/oy.C Z
      // e5: return
      // try (20 -> 23): 24 a/Pl
      // try (21 -> 35): 36 a/Pl
      // try (44 -> 53): 54 a/Pl
      // try (51 -> 59): 60 a/Pl
      // try (64 -> 79): 80 a/Pl
      // try (66 -> 88): 89 a/Pl
   }

   boolean K(Object[] var1) {
      return this.C;
   }

   void e(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      this.C = (boolean)a<"p">(30454, 5733649644645235579L ^ var2);
   }

   static {
      a();
      long var0 = a ^ 75143573207857L;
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
      String var6 = ".\u0007ðìR\u0097h*\u0005Æ\u001a°\u0088z\u0002&";
      int var7 = ".\u0007ðìR\u0097h*\u0005Æ\u001a°\u0088z\u0002&".length();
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
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31941;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = c.get(var14);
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
         throw new RuntimeException("a/oy", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = c.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/oy" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 57;
         case 1 -> 53;
         case 2 -> 4;
         case 3 -> 37;
         case 4 -> 5;
         case 5 -> 16;
         case 6 -> 49;
         case 7 -> 18;
         case 8 -> 60;
         case 9 -> 61;
         case 10 -> 17;
         case 11 -> 25;
         case 12 -> 21;
         case 13 -> 35;
         case 14 -> 20;
         case 15 -> 26;
         case 16 -> 44;
         case 17 -> 15;
         case 18 -> 41;
         case 19 -> 0;
         case 20 -> 23;
         case 21 -> 38;
         case 22 -> 43;
         case 23 -> 8;
         case 24 -> 40;
         case 25 -> 1;
         case 26 -> 54;
         case 27 -> 13;
         case 28 -> 2;
         case 29 -> 42;
         case 30 -> 62;
         case 31 -> 56;
         case 32 -> 19;
         case 33 -> 48;
         case 34 -> 52;
         case 35 -> 3;
         case 36 -> 55;
         case 37 -> 30;
         case 38 -> 12;
         case 39 -> 31;
         case 40 -> 9;
         case 41 -> 7;
         case 42 -> 29;
         case 43 -> 33;
         case 44 -> 39;
         case 45 -> 63;
         case 46 -> 34;
         case 47 -> 51;
         case 48 -> 10;
         case 49 -> 27;
         case 50 -> 22;
         case 51 -> 14;
         case 52 -> 58;
         case 53 -> 36;
         case 54 -> 6;
         case 55 -> 47;
         case 56 -> 59;
         case 57 -> 46;
         case 58 -> 45;
         case 59 -> 32;
         case 60 -> 50;
         case 61 -> 28;
         case 62 -> 11;
         default -> 24;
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
      e[0] = "\nRfn";
      e[1] = "T%\u001ex\u0014,_*\u000f7i4L-\u0006~";
      e[2] = "P&_!";
      e[3] = boolean.class;
      f[3] = "java/lang/Boolean";
      e[4] = void.class;
      f[4] = "java/lang/Void";
      e[5] = "R@1t";
      e[6] = "\u0010y/o\b\u0015eY$`\u0019Z\u0004W/k\u001d\u0000p";
      e[7] = "\u001c&&Q<(i\u0006-^-g\b\b&U)=|";
      e[8] = "jL]j";
      e[9] = "}z\u0018$b\u001c}z\u000fxn\u0013g1\u000fff\u0010}kBGf\u001bv|\u001eki\u0001";
      e[10] = "\bW\u0006\u000b";
      e[11] = "\u000f\u0011z[\u0013.\u0004\u001ek\u0014r \u000f\u0015oN";
      e[12] = "'\u0007v\u0010[C\u007f\u001drwc:'Fr\r\u001cT\"\n{\u0016 \u0000nGeI\\Vz\b\"w";
      e[13] = "\u0000q\u0017`$`Xk\u0013\u0007\u0019\u0019\u00000\u0013}cw\u0005|\u001af_";
      e[14] = "G\u00102Gb.E\u001f\"\u001c\u0000Y|L<H\u007fj\u0015Ht\u001dk\u0013F\u0000}Z>o\u0010\u00142\u001d\u0000";
      e[15] = "7s6fyx5|&=\u001b#\f/8id<e+p<pE6cy{%9`w6<\u001b";
      e[16] = "M5H\u0011Me@?EAsfpoMG\u0011q\u0016aR\u0014L";
      e[17] = "\u0003 [M8DH'\u001bKT\u001c9\"\u0019\u0014l\u0015\u0001&DB%|";
      e[18] = "]#p}He_,`&*1f|dpM$\u000f3~\u007f\u0014XY)g~V1\u00163h'*";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, oy.class.getClassLoader());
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
            var12 = b(804152671216072L, 0L);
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
            var23 = b(804152671216072L, 0L);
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
            var23 = b(804152671216072L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 211 && var8 != 218 && var8 != 'v' && var8 != 'p') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 210) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'Z') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 211) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 218) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'v') {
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
         throw new RuntimeException("a/oy" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
