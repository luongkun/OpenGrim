package a;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.resources.Identifier;
import org.joml.Vector4f;

public class Al implements AutoCloseable {
   private static final int t;
   private static final int y;
   private static final long U;
   private static final float v = 64.0F;
   private final Map<GpuTexture, xy> x;
   private final gB p;
   private static final long a = odd.Xt(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final ConcurrentMap f;
   private static final Map g;
   private static final long[] h;
   private static final ConcurrentMap i;
   private static final Map j;
   private static final Object[] k = new Object[7];
   private static final String[] l = new String[7];

   public Al() {
      long var1 = a ^ 127973949206008L;
      super();
      this.x = new LinkedHashMap<>(b<"v">(4309, 7948959026537097701L ^ var1), 0.75F, true);
      this.p = gB.R();
   }

   public void Z(_F var1, AbstractClientPlayer var2, float var3, float var4, float var5, N8 var6, pD var7) {
      this.E(var1, var2.getSkin().body().texturePath(), var3, var4, var5, var6, var7);
   }

   public void E(_F var1, Identifier var2, float var3, float var4, float var5, N8 var6, pD var7) {
      this.O(var1, V3.p.getTextureManager().getTexture(var2), var3, var4, var5, var6, var7);
   }

   public void n(_F var1, float var2, float var3, float var4, N8 var5, pD var6) {
      long var7 = a ^ 47500196971957L;
      var1.Z(Fh.h(a<"l">(14640, 2581584363676681761L ^ var7)), var2, var3, var4, var4, var5, var6);
   }

   public void O(_F var1, AbstractTexture var2, float var3, float var4, float var5, N8 var6, pD var7) {
      long var8 = a ^ 121226465150256L;
      long var10 = var8 ^ 96137011156789L;
      int[] var12 = d<"X">(-2871373270013797364L, var8);

      N8 var10000;
      label22: {
         label21: {
            try {
               var10000 = var6;
               if (var12 != null) {
                  break label22;
               }

               if (var6 == null) {
                  break label21;
               }
            } catch (Pl var14) {
               throw d<"X">(var14, -2871585377538204109L, var8);
            }

            var10000 = var6;
            break label22;
         }

         var10000 = N8.K;
      }

      N8 var13 = var10000;
      this.p
         .c(gW.J(La.a(this.f(new Object[]{var2, var10}))), var3, var4, var5, var5)
         .L(new G4(var13.BH(), var13.Bp(), var13.BP(), var13.BR()))
         .z(0.0F, 1.0F, 1.0F, 0.0F)
         .P(var7)
         .k(var1);
   }

   public AbstractTexture y(AbstractTexture var1) {
      long var2 = a ^ 114491794281392L;
      long var4 = var2 ^ 89127730577845L;
      return this.f(new Object[]{Objects.requireNonNull(var1, null), var4});
   }

   private xy f(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast net/minecraft/client/renderer/texture/AbstractTexture
      // 11: astore 4
      // 13: pop
      // 14: getstatic a/Al.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: lload 2
      // 1b: dup2
      // 1c: ldc2_w 109646438038184
      // 1f: lxor
      // 20: lstore 5
      // 22: dup2
      // 23: ldc2_w 61994574622389
      // 26: lxor
      // 27: lstore 7
      // 29: pop2
      // 2a: ldc2_w -3313358981900954066
      // 2d: lload 2
      // 2e: invokedynamic X (JJ)[I bsm=a/Al.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: aload 4
      // 35: invokevirtual net/minecraft/client/renderer/texture/AbstractTexture.getTexture ()Lcom/mojang/blaze3d/textures/GpuTexture;
      // 38: astore 10
      // 3a: astore 9
      // 3c: invokestatic java/lang/System.nanoTime ()J
      // 3f: lstore 11
      // 41: aload 9
      // 43: aload 0
      // 44: getfield a/Al.x Ljava/util/Map;
      // 47: aload 10
      // 49: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 4e: checkcast a/xy
      // 51: astore 13
      // 53: ifnonnull d1
      // 56: aload 13
      // 58: lconst_1
      // 59: lload 2
      // 5a: lcmp
      // 5b: ifge b2
      // 5e: ifnull 82
      // 61: goto 6e
      // 64: ldc2_w -3313430074915154927
      // 67: lload 2
      // 68: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/Al.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: aload 13
      // 70: lload 11
      // 72: putfield a/xy.c J
      // 75: aload 13
      // 77: areturn
      // 78: ldc2_w -3313430074915154927
      // 7b: lload 2
      // 7c: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/Al.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: athrow
      // 82: aload 0
      // 83: aload 4
      // 85: lload 5
      // 87: bipush 2
      // 88: anewarray 4
      // 8b: dup_x2
      // 8c: dup_x2
      // 8d: pop
      // 8e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 91: bipush 1
      // 92: swap
      // 93: aastore
      // 94: dup_x1
      // 95: swap
      // 96: bipush 0
      // 97: swap
      // 98: aastore
      // 99: invokevirtual a/Al.D ([Ljava/lang/Object;)La/xy;
      // 9c: astore 13
      // 9e: aload 13
      // a0: lload 11
      // a2: putfield a/xy.c J
      // a5: aload 0
      // a6: getfield a/Al.x Ljava/util/Map;
      // a9: aload 10
      // ab: aload 13
      // ad: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // b2: pop
      // b3: aload 0
      // b4: lload 11
      // b6: lload 7
      // b8: bipush 2
      // b9: anewarray 4
      // bc: dup_x2
      // bd: dup_x2
      // be: pop
      // bf: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c2: bipush 1
      // c3: swap
      // c4: aastore
      // c5: dup_x2
      // c6: dup_x2
      // c7: pop
      // c8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // cb: bipush 0
      // cc: swap
      // cd: aastore
      // ce: invokevirtual a/Al.s ([Ljava/lang/Object;)V
      // d1: aload 13
      // d3: areturn
      // try (43 -> 50): 51 a/Pl
      // try (44 -> 60): 60 a/Pl
   }

   private void s(Object[] param1) {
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
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 4
      // 16: pop
      // 17: getstatic a/Al.a J
      // 1a: lload 4
      // 1c: lxor
      // 1d: lstore 4
      // 1f: ldc2_w -6798541851617270388
      // 22: lload 4
      // 24: invokedynamic X (JJ)[I bsm=a/Al.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: aload 0
      // 2a: getfield a/Al.x Ljava/util/Map;
      // 2d: invokeinterface java/util/Map.values ()Ljava/util/Collection; 1
      // 32: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 37: astore 7
      // 39: astore 6
      // 3b: aload 0
      // 3c: getfield a/Al.x Ljava/util/Map;
      // 3f: invokeinterface java/util/Map.size ()I 1
      // 44: sipush 928
      // 47: ldc2_w 795527292696947674
      // 4a: lload 4
      // 4c: lxor
      // 4d: invokedynamic v (IJ)I bsm=a/Al.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: if_icmple b3
      // 55: aload 7
      // 57: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 5c: checkcast a/xy
      // 5f: astore 8
      // 61: aload 6
      // 63: lload 4
      // 65: ldc2_w -8102681995034020039
      // 68: lcmp
      // 69: iflt b0
      // 6c: ifnonnull ae
      // 6f: lload 2
      // 70: aload 8
      // 72: getfield a/xy.c J
      // 75: lsub
      // 76: sipush 26550
      // 79: ldc2_w 4550589130704526521
      // 7c: lload 4
      // 7e: lxor
      // 7f: invokedynamic m (IJ)J bsm=a/Al.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: lcmp
      // 85: ifge a2
      // 88: goto 96
      // 8b: ldc2_w -6798610945332582477
      // 8e: lload 4
      // 90: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/Al.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: athrow
      // 96: return
      // 97: ldc2_w -6798610945332582477
      // 9a: lload 4
      // 9c: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/Al.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: athrow
      // a2: aload 8
      // a4: invokevirtual a/xy.close ()V
      // a7: aload 7
      // a9: invokeinterface java/util/Iterator.remove ()V 1
      // ae: aload 6
      // b0: ifnull 3b
      // b3: return
      // try (40 -> 57): 58 a/Pl
      // try (46 -> 63): 63 a/Pl
   }

   private xy D(Object[] var1) {
      long var2 = (Long)var1[1];
      AbstractTexture var4 = (AbstractTexture)var1[0];
      var2 = a ^ var2;
      long var5 = var2 ^ 4258532994187L;
      long var7 = var2 ^ 108036320546271L;
      xy var9 = new xy(var7);
      RenderSystem.getDevice().createCommandEncoder().clearColorTexture(var9.getTexture(), new Vector4f(0.0F));
      fo.o(1.0F);
      Object[] var10009 = new Object[]{null, null, null, null, null, null, 16.0F};
      var10009[5] = 16.0F;
      var10009[4] = 8.0F;
      var10009[3] = var5;
      var10009[2] = 8.0F;
      var10009[1] = var4;
      var10009[0] = var9;
      this.J(var10009);
      var10009 = new Object[]{null, null, null, null, null, null, 16.0F};
      var10009[5] = 48.0F;
      var10009[4] = 8.0F;
      var10009[3] = var5;
      var10009[2] = 40.0F;
      var10009[1] = var4;
      var10009[0] = var9;
      this.J(var10009);
      fo.Q();
      return var9;
   }

   private void J(Object[] var1) {
      float var9 = (Float)var1[5];
      float var3 = (Float)var1[4];
      AbstractTexture var2 = (AbstractTexture)var1[1];
      long var4 = (Long)var1[3];
      float var7 = (Float)var1[2];
      float var6 = (Float)var1[6];
      var4 = a ^ var4;
      long var10 = var4 ^ 63183310389350L;
      VI.Q(QD.J(n_.H), ((xy)var1[0]).getTextureView(), var7 / 64.0F, var3 / 64.0F, var9 / 64.0F, var6 / 64.0F, var3x -> {
         var10 = a ^ var10;
         var3x.bindTexture(a<"l">(12284, 6373348922103714073L ^ var10), var2.getTextureView(), var2.getSampler());
      });
   }

   @Override
   public void close() {
      this.x.values().forEach(AbstractTexture::close);
      this.x.clear();
   }

   static {
      a();
      long var22 = a ^ 126589926233643L;
      Cipher var24;
      Cipher var10000 = var24 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var25 = 1; var25 < 8; var25++) {
         var10003[var25] = (byte)(var22 << var25 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var31 = new String[2];
      int var29 = 0;
      String var28 = "âØ\u009f\u0003>\u0011\u0001\u009eye\u008e²Ù\fgv\u000f=\u0018âãû¼\u001d²q\u0016\u0097aäç®\u0010\u0086\u0004¬IO9\u001b\bÿ\\\u0099n§]#Ø";
      int var30 = "âØ\u009f\u0003>\u0011\u0001\u009eye\u008e²Ù\fgv\u000f=\u0018âãû¼\u001d²q\u0016\u0097aäç®\u0010\u0086\u0004¬IO9\u001b\bÿ\\\u0099n§]#Ø"
         .length();
      char var27 = ' ';
      int var26 = -1;

      while (true) {
         byte[] var32 = var24.doFinal(var28.substring(++var26, var26 + var27).getBytes("ISO-8859-1"));
         String var44 = a(var32).intern();
         int var10001 = -1;
         var31[var29++] = var44;
         if ((var26 += var27) >= var30) {
            b = var31;
            c = new ConcurrentHashMap();
            g = new HashMap(13);
            Cipher var11;
            var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var12 = 1; var12 < 8; var12++) {
               var10003[var12] = (byte)(var22 << var12 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var17 = new long[4];
            int var14 = 0;
            String var15 = "Î\u009d;¬Ùx´\u0084\u008aÃk\r©3\u001d\u000f";
            int var16 = "Î\u009d;¬Ùx´\u0084\u008aÃk\r©3\u001d\u000f".length();
            byte var13 = 0;

            label50:
            while (true) {
               var10001 = var13;
               var13 += 8;
               byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
               long[] var36 = var17;
               var10001 = var14++;
               long var47 = (var18[0] & 255L) << 56
                  | (var18[1] & 255L) << 48
                  | (var18[2] & 255L) << 40
                  | (var18[3] & 255L) << 32
                  | (var18[4] & 255L) << 24
                  | (var18[5] & 255L) << 16
                  | (var18[6] & 255L) << 8
                  | var18[7] & 255L;
               byte var51 = -1;

               while (true) {
                  long var19 = var47;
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
                  long var55 = (var21[0] & 255L) << 56
                     | (var21[1] & 255L) << 48
                     | (var21[2] & 255L) << 40
                     | (var21[3] & 255L) << 32
                     | (var21[4] & 255L) << 24
                     | (var21[5] & 255L) << 16
                     | (var21[6] & 255L) << 8
                     | var21[7] & 255L;
                  switch (var51) {
                     case 0:
                        var36[var10001] = var55;
                        if (var13 >= var16) {
                           e = var17;
                           f = new ConcurrentHashMap();
                           y = b<"v">(29533, var22 ^ 6818127432136208829L);
                           t = b<"v">(19432, var22 ^ 7191936722374002954L);
                           j = new HashMap(13);
                           Cipher var0;
                           var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                           var10002 = SecretKeyFactory.getInstance("DES");
                           var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                           for (int var1 = 1; var1 < 8; var1++) {
                              var10003[var1] = (byte)(var22 << var1 * 8 >>> 56);
                           }

                           var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                           long[] var6 = new long[2];
                           int var3 = 0;
                           String var4 = "ªe\u0087Q6\u008b\u0089Ø4$\u0099I8¼\n<";
                           int var5 = "ªe\u0087Q6\u008b\u0089Ø4$\u0099I8¼\n<".length();
                           byte var2 = 0;

                           do {
                              int var42 = var2;
                              var2 += 8;
                              byte[] var7 = var4.substring(var42, var2).getBytes("ISO-8859-1");
                              var42 = var3++;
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
                              var55 = (var10[0] & 255L) << 56
                                 | (var10[1] & 255L) << 48
                                 | (var10[2] & 255L) << 40
                                 | (var10[3] & 255L) << 32
                                 | (var10[4] & 255L) << 24
                                 | (var10[5] & 255L) << 16
                                 | (var10[6] & 255L) << 8
                                 | var10[7] & 255L;
                              byte var54 = -1;
                              var6[var42] = var55;
                           } while (var2 < var5);

                           h = var6;
                           i = new ConcurrentHashMap();
                           U = c<"m">(30018, var22 ^ 726611579557094615L);
                           return;
                        }
                        break;
                     default:
                        var36[var10001] = var55;
                        if (var13 < var16) {
                           continue label50;
                        }

                        var15 = "¿<öß+ÎÛ\u001b5.\r\u001a`(Ú\u0013";
                        var16 = "¿<öß+ÎÛ\u001b5.\r\u001a`(Ú\u0013".length();
                        var13 = 0;
                  }

                  byte var41 = var13;
                  var13 += 8;
                  var18 = var15.substring(var41, var13).getBytes("ISO-8859-1");
                  var36 = var17;
                  var10001 = var14++;
                  var47 = (var18[0] & 255L) << 56
                     | (var18[1] & 255L) << 48
                     | (var18[2] & 255L) << 40
                     | (var18[3] & 255L) << 32
                     | (var18[4] & 255L) << 24
                     | (var18[5] & 255L) << 16
                     | (var18[6] & 255L) << 8
                     | var18[7] & 255L;
                  var51 = 0;
               }
            }
         }

         var27 = var28.charAt(var26);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 10162;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])d.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/Al", var11);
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
         throw new RuntimeException("a/Al" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 18911;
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
         throw new RuntimeException("a/Al", var15);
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
         throw new RuntimeException("a/Al" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 23208;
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
         throw new RuntimeException("a/Al", var15);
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

   private static long c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = c(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Al" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      }

      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 32;
         case 1 -> 25;
         case 2 -> 7;
         case 3 -> 8;
         case 4 -> 4;
         case 5 -> 46;
         case 6 -> 49;
         case 7 -> 11;
         case 8 -> 57;
         case 9 -> 26;
         case 10 -> 17;
         case 11 -> 21;
         case 12 -> 51;
         case 13 -> 52;
         case 14 -> 41;
         case 15 -> 54;
         case 16 -> 1;
         case 17 -> 50;
         case 18 -> 12;
         case 19 -> 22;
         case 20 -> 39;
         case 21 -> 48;
         case 22 -> 55;
         case 23 -> 28;
         case 24 -> 3;
         case 25 -> 45;
         case 26 -> 20;
         case 27 -> 16;
         case 28 -> 56;
         case 29 -> 60;
         case 30 -> 14;
         case 31 -> 47;
         case 32 -> 24;
         case 33 -> 2;
         case 34 -> 33;
         case 35 -> 62;
         case 36 -> 5;
         case 37 -> 27;
         case 38 -> 61;
         case 39 -> 59;
         case 40 -> 13;
         case 41 -> 34;
         case 42 -> 53;
         case 43 -> 10;
         case 44 -> 63;
         case 45 -> 36;
         case 46 -> 29;
         case 47 -> 18;
         case 48 -> 23;
         case 49 -> 15;
         case 50 -> 30;
         case 51 -> 42;
         case 52 -> 44;
         case 53 -> 0;
         case 54 -> 19;
         case 55 -> 35;
         case 56 -> 43;
         case 57 -> 40;
         case 58 -> 38;
         case 59 -> 9;
         case 60 -> 6;
         case 61 -> 31;
         case 62 -> 58;
         default -> 37;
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
      k[0] = "lf\u0018\u007f";
      k[1] = "}6A\u0017";
      k[2] = "\u00068/y";
      k[3] = "S6";
      k[4] = "z\"[K/\\q-J\u0004NRz&N^";
      k[5] = "A\u001d8rDfA\u000f#K\u001d\f\u0018N;(LiM\u001am9t5\u0011\u0019?s\u0011`EO.K";
      k[6] = ";lY7\u0013Jd4\u000f&vn\u00024],H\u0012;p\u0006!\u001b)";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4], false, Al.class.getClassLoader());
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
            var12 = b(305626038540254L, 0L);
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
            k[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(305626038540254L, 0L);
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
            var23 = b(305626038540254L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'g' && var8 != 'V' && var8 != 'Q' && var8 != 208) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)k[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 210) {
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
            if (var8 == 'g') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'V') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Q') {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Al" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
