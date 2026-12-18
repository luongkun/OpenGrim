package a;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuSampler;
import java.io.IOException;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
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
import lombok.Generated;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.resources.Identifier;

public class R3 extends AbstractTexture {
   private static final int W;
   private final int Y;
   private final int G;
   private static final long a = odd.sr(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[12];
   private static final String[] f = new String[12];

   public R3(byte[] var1) {
      long var2 = a ^ 21196742777233L;
      long var4 = var2 ^ 101410096346517L;
      super();

      NativeImage var6;
      try {
         var6 = NativeImage.read(var1);
      } catch (IOException var11) {
         throw new IllegalStateException(null, var11);
      } finally {
         Arrays.fill(var1, (byte)0);
      }

      this.Y = var6.getWidth();
      this.G = var6.getHeight();
      this.C(new Object[]{var4, var6});
   }

   public R3(NativeImage var1) {
      long var2 = a ^ 117345229583152L;
      long var4 = var2 ^ 41530994695988L;
      super();
      this.Y = var1.getWidth();
      this.G = var1.getHeight();
      this.C(new Object[]{var4, var1});
   }

   R3(int param1, int param2, int param3, int param4, short param5, zn param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: iload 3
      // 01: i2l
      // 02: bipush 32
      // 04: lshl
      // 05: iload 4
      // 07: i2l
      // 08: bipush 48
      // 0a: lshl
      // 0b: bipush 32
      // 0d: lushr
      // 0e: lor
      // 0f: iload 5
      // 11: i2l
      // 12: bipush 48
      // 14: lshl
      // 15: bipush 48
      // 17: lushr
      // 18: lor
      // 19: getstatic a/R3.a J
      // 1c: lxor
      // 1d: lstore 7
      // 1f: aload 0
      // 20: invokespecial net/minecraft/client/renderer/texture/AbstractTexture.<init> ()V
      // 23: ldc2_w 5482819086302495451
      // 26: lload 7
      // 28: invokedynamic õ (JJ)Z bsm=a/R3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: aload 0
      // 2e: iload 1
      // 2f: putfield a/R3.Y I
      // 32: aload 0
      // 33: iload 2
      // 34: putfield a/R3.G I
      // 37: istore 9
      // 39: aload 0
      // 3a: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 3d: sipush 6829
      // 40: ldc2_w 7801520689056600829
      // 43: lload 7
      // 45: lxor
      // 46: invokedynamic v (IJ)I bsm=a/R3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: invokestatic a/J1.K (I)Ljava/lang/String;
      // 4e: bipush 5
      // 4f: getstatic com/mojang/blaze3d/GpuFormat.RGBA8_UNORM Lcom/mojang/blaze3d/GpuFormat;
      // 52: iload 1
      // 53: iload 2
      // 54: bipush 1
      // 55: bipush 1
      // 56: invokevirtual com/mojang/blaze3d/systems/GpuDevice.createTexture (Ljava/lang/String;ILcom/mojang/blaze3d/GpuFormat;IIII)Lcom/mojang/blaze3d/textures/GpuTexture;
      // 59: putfield a/R3.texture Lcom/mojang/blaze3d/textures/GpuTexture;
      // 5c: aload 0
      // 5d: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 60: aload 0
      // 61: getfield a/R3.texture Lcom/mojang/blaze3d/textures/GpuTexture;
      // 64: invokevirtual com/mojang/blaze3d/systems/GpuDevice.createTextureView (Lcom/mojang/blaze3d/textures/GpuTexture;)Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 67: putfield a/R3.textureView Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 6a: aload 6
      // 6c: aload 0
      // 6d: getfield a/R3.texture Lcom/mojang/blaze3d/textures/GpuTexture;
      // 70: invokeinterface a/zn.T (Lcom/mojang/blaze3d/textures/GpuTexture;)V 2
      // 75: goto 93
      // 78: astore 10
      // 7a: aload 0
      // 7b: getfield a/R3.textureView Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 7e: invokevirtual com/mojang/blaze3d/textures/GpuTextureView.close ()V
      // 81: aload 0
      // 82: getfield a/R3.texture Lcom/mojang/blaze3d/textures/GpuTexture;
      // 85: invokevirtual com/mojang/blaze3d/textures/GpuTexture.close ()V
      // 88: new java/lang/IllegalStateException
      // 8b: dup
      // 8c: aconst_null
      // 8d: aload 10
      // 8f: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 92: athrow
      // 93: iload 9
      // 95: iload 4
      // 97: iflt a7
      // 9a: ifne d2
      // 9d: ldc2_w 5482450525968023570
      // a0: lload 7
      // a2: invokedynamic õ (JJ)Z bsm=a/R3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: ifeq c7
      // aa: goto b8
      // ad: ldc2_w 5482650028144423824
      // b0: lload 7
      // b2: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/R3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7: athrow
      // b8: bipush 0
      // b9: goto c8
      // bc: ldc2_w 5482650028144423824
      // bf: lload 7
      // c1: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/R3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c6: athrow
      // c7: bipush 1
      // c8: ldc2_w 5482626376465534819
      // cb: lload 7
      // cd: invokedynamic õ (ZJJ)V bsm=a/R3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d2: return
      // try (55 -> 59): 60 java/io/IOException
      // try (73 -> 81): 82 java/io/IOException
      // try (77 -> 88): 88 java/io/IOException
   }

   public R3(int param1, int param2, int[] param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/R3.a J
      // 03: ldc2_w 49849431142831
      // 06: lxor
      // 07: lstore 4
      // 09: lload 4
      // 0b: dup2
      // 0c: ldc2_w 107934024768939
      // 0f: lxor
      // 10: lstore 6
      // 12: pop2
      // 13: aload 0
      // 14: invokespecial net/minecraft/client/renderer/texture/AbstractTexture.<init> ()V
      // 17: aload 0
      // 18: iload 1
      // 19: putfield a/R3.Y I
      // 1c: aload 0
      // 1d: iload 2
      // 1e: putfield a/R3.G I
      // 21: ldc2_w -6726485630780429205
      // 24: lload 4
      // 26: invokedynamic õ (JJ)Z bsm=a/R3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: new com/mojang/blaze3d/platform/NativeImage
      // 2e: dup
      // 2f: iload 1
      // 30: iload 2
      // 31: bipush 0
      // 32: invokespecial com/mojang/blaze3d/platform/NativeImage.<init> (IIZ)V
      // 35: astore 9
      // 37: bipush 0
      // 38: istore 10
      // 3a: istore 8
      // 3c: iload 10
      // 3e: iload 2
      // 3f: if_icmpge 85
      // 42: iload 8
      // 44: ifeq 9f
      // 47: bipush 0
      // 48: istore 11
      // 4a: iload 11
      // 4c: iload 1
      // 4d: if_icmpge 7d
      // 50: aload 9
      // 52: iload 11
      // 54: iload 10
      // 56: aload 3
      // 57: iload 10
      // 59: iload 1
      // 5a: imul
      // 5b: iload 11
      // 5d: iadd
      // 5e: iaload
      // 5f: invokevirtual com/mojang/blaze3d/platform/NativeImage.setPixel (III)V
      // 62: iload 8
      // 64: ifeq 80
      // 67: iinc 11 1
      // 6a: iload 8
      // 6c: ifne 4a
      // 6f: goto 7d
      // 72: ldc2_w -6726667848987468512
      // 75: lload 4
      // 77: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/R3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: athrow
      // 7d: iinc 10 1
      // 80: iload 8
      // 82: ifne 3c
      // 85: aload 0
      // 86: lload 6
      // 88: aload 9
      // 8a: bipush 2
      // 8b: anewarray 65
      // 8e: dup_x1
      // 8f: swap
      // 90: bipush 1
      // 91: swap
      // 92: aastore
      // 93: dup_x2
      // 94: dup_x2
      // 95: pop
      // 96: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 99: bipush 0
      // 9a: swap
      // 9b: aastore
      // 9c: invokevirtual a/R3.C ([Ljava/lang/Object;)V
      // 9f: ldc2_w -6726748740006138206
      // a2: lload 4
      // a4: invokedynamic õ (JJ)Z bsm=a/R3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a9: ifne d9
      // ac: iload 8
      // ae: ifeq ce
      // b1: goto bf
      // b4: ldc2_w -6726667848987468512
      // b7: lload 4
      // b9: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/R3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: athrow
      // bf: bipush 0
      // c0: goto cf
      // c3: ldc2_w -6726667848987468512
      // c6: lload 4
      // c8: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/R3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cd: athrow
      // ce: bipush 1
      // cf: ldc2_w -6726428098218068421
      // d2: lload 4
      // d4: invokedynamic õ (ZJJ)V bsm=a/R3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d9: return
      // try (41 -> 57): 58 java/lang/IllegalStateException
      // try (83 -> 89): 90 java/lang/IllegalStateException
      // try (87 -> 96): 96 java/lang/IllegalStateException
   }

   private void C(Object[] var1) {
      long var2 = (Long)var1[0];
      NativeImage var4 = (NativeImage)var1[1];
      var2 = a ^ var2;
      this.texture = RenderSystem.getDevice().createTexture(J1.K(a<"v">(6829, 7801520599615943405L ^ var2)), 5, GpuFormat.RGBA8_UNORM, this.Y, this.G, 1, 1);
      this.textureView = RenderSystem.getDevice().createTextureView(this.texture);
      RenderSystem.getDevice().createCommandEncoder().writeToTexture(this.texture, var4);
      var4.close();
   }

   public Identifier d() {
      long var1 = a ^ 81838601763625L;
      return this.X(J1.K(a<"v">(2774, 7255718612261791411L ^ var1)));
   }

   public Identifier X(String var1) {
      Identifier var2 = Identifier.parse(var1);
      V3.p.getTextureManager().register(var2, this);
      return var2;
   }

   public void I(GpuSampler var1) {
      this.sampler = var1;
   }

   @Generated
   public int Z() {
      return this.Y;
   }

   @Generated
   public int t() {
      return this.G;
   }

   static {
      a();
      long var0 = a ^ 91001986775493L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[3];
      int var5 = 0;
      String var6 = "\u0097Ú kÃ>\u0012\u009dËú\u001d\u008d\bò}Ê¡Zà¢õ4]j";
      int var7 = "\u0097Ú kÃ>\u0012\u009dËú\u001d\u008d\bò}Ê¡Zà¢õ4]j".length();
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
      W = a<"v">(27376, var0 ^ 189962444443845752L);
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 1094;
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
         throw new RuntimeException("a/R3", var15);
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
         throw new RuntimeException("a/R3" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 2;
         case 1 -> 56;
         case 2 -> 38;
         case 3 -> 10;
         case 4 -> 20;
         case 5 -> 26;
         case 6 -> 21;
         case 7 -> 61;
         case 8 -> 19;
         case 9 -> 27;
         case 10 -> 45;
         case 11 -> 49;
         case 12 -> 35;
         case 13 -> 14;
         case 14 -> 46;
         case 15 -> 5;
         case 16 -> 41;
         case 17 -> 8;
         case 18 -> 23;
         case 19 -> 59;
         case 20 -> 52;
         case 21 -> 34;
         case 22 -> 48;
         case 23 -> 47;
         case 24 -> 37;
         case 25 -> 32;
         case 26 -> 4;
         case 27 -> 42;
         case 28 -> 55;
         case 29 -> 54;
         case 30 -> 36;
         case 31 -> 12;
         case 32 -> 33;
         case 33 -> 17;
         case 34 -> 9;
         case 35 -> 28;
         case 36 -> 6;
         case 37 -> 62;
         case 38 -> 40;
         case 39 -> 0;
         case 40 -> 43;
         case 41 -> 50;
         case 42 -> 11;
         case 43 -> 60;
         case 44 -> 44;
         case 45 -> 24;
         case 46 -> 63;
         case 47 -> 58;
         case 48 -> 30;
         case 49 -> 57;
         case 50 -> 22;
         case 51 -> 25;
         case 52 -> 16;
         case 53 -> 31;
         case 54 -> 53;
         case 55 -> 15;
         case 56 -> 1;
         case 57 -> 39;
         case 58 -> 29;
         case 59 -> 18;
         case 60 -> 51;
         case 61 -> 3;
         case 62 -> 13;
         default -> 7;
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
      e[0] = "i\u0006\u001dQ";
      e[1] = "cxWU+ghwF\u001a@sj|Q@ldg";
      e[2] = "\u001e) D";
      e[3] = boolean.class;
      f[3] = "java/lang/Boolean";
      e[4] = void.class;
      f[4] = "java/lang/Void";
      e[5] = "{LBI";
      e[6] = "@GY6\u0011\u000bKHHyp\u0005@CL#";
      e[7] = "8=\u0015\"1\u0018<%\rg\u00016\u0003|\r=9\u000e;)\bbk\u007f";
      e[8] = "~,~G)'s\"d,&D!$lI??`-cJO}r$c\\4<{+`,";
      e[9] = "?4BgB\u0004;,Z\"r\u001b\u0004uZxJ\u0012< _'\u0018c?#]~\u0011\b~,\u0019,r";
      e[10] = "D\u0012\u0018\u000f\bfDRZ\u001fiD}Q\u001f\nQjE\u0004\u001aU\u0003\u001b";
      e[11] = "HM+3ugH\ri#\u0014hq\u000e,6,kI[)i~\u001aJX+0wq\u000bWob\u0014";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, R3.class.getClassLoader());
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
            var12 = b(424808674111496L, 0L);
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
            var23 = b(424808674111496L, 0L);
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
            var23 = b(424808674111496L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 194 && var8 != 198 && var8 != 213 && var8 != 'r') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 235) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 245) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 194) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 198) {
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
         throw new RuntimeException("a/R3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
