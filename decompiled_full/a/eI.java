package a;

import com.mojang.blaze3d.platform.NativeImage;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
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
import net.minecraft.client.gui.Hud;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.client.resources.model.sprite.Material.Baked;
import net.minecraft.resources.Identifier;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;

public class eI implements Lb {
   public static final eI m;
   private final Al r = new Al();
   private final ME X = new ME();
   private @Nullable PlayerModel B;
   private static final long a = odd.no(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[8];
   private static final String[] f = new String[8];

   @Override
   public void P(_F var1, Pg var2, float var3, float var4, float var5, float var6) {
      Qs.t(var1, zd.U(var2), var3, var4, var5, var6);
   }

   @Override
   public void j(_F var1, Pg var2, float var3, float var4, float var5, float var6, @Nullable wi var7) {
      Qs.C(var1, zd.U(var2), var3, var4, var5, var6, var7);
   }

   @Override
   public void Z(_F var1, CEs var2, float var3, float var4, float var5, N8 var6, pD var7) {
      this.r.Z(var1, (AbstractClientPlayer)su.H(var2), var3, var4, var5, var6, var7);
   }

   @Override
   public void S(_F var1, String var2, float var3, float var4, float var5, N8 var6, pD var7) {
      long var8 = a ^ 138583793162717L;
      long var10 = var8 ^ 95807482858546L;
      this.r.E(var1, B(new Object[]{var2, var10}), var3, var4, var5, var6, var7);
   }

   @Override
   public void l(_F var1, float var2, float var3, float var4, N8 var5, pD var6) {
      this.r.n(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public void m(_F var1, String var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      long var9 = a ^ 91122061160763L;
      long var11 = var9 ^ 36104091279183L;
      long var13 = var9 ^ 136100621247700L;
      aM.N(var1, this.l(new Object[]{var11}), B(new Object[]{var2, var13}), var3, var4, var5, var6).y(var6 / 2.125F).E(var7, var8).O();
   }

   @Override
   public boolean E(_F var1, CNH var2, ME var3) {
      return Qs.V(var1, zd.U(ia.N().J().F(var2)), var3);
   }

   @Override
   public void S(_F var1, CNH var2) {
      Qs.e(var1, zd.U(ia.N().J().F(var2)), this.X);
   }

   @Override
   public boolean U(_F var1, Pg var2, ME var3) {
      return Qs.V(var1, zd.U(var2), var3);
   }

   @Override
   public void c(_F var1, Pg var2) {
      Qs.e(var1, zd.U(var2), this.X);
   }

   @Override
   public boolean S(String var1, ME var2) {
      long var3 = a ^ 35494106546707L;
      long var5 = var3 ^ 10309979084796L;
      var2.Q(La.a(this.r.y(V3.p.getTextureManager().getTexture(B(new Object[]{var1, var5})))), 0.0F, 1.0F, 1.0F, 0.0F, -1);
      return true;
   }

   @Override
   public void G(jI var1, int var2, int var3, float var4, float var5, List<Mz> var6) {
      CFk.y(La.g(var1), var6, var4, var5);
   }

   @Override
   public boolean I(ME var1) {
      var1.Q(La.a(this.r.y(V3.p.getTextureManager().getTexture(DefaultPlayerSkin.getDefaultSkin().body().texturePath()))), 0.0F, 1.0F, 1.0F, 0.0F, -1);
      return true;
   }

   @Override
   public boolean h(CN2 var1, ME var2) {
      TextureAtlasSprite var3 = V3.p.getAtlasManager().getAtlasOrThrow(CJW.t).getSprite(Hud.getMobEffectSprite(q.n(var1)));
      var2.Q(La.a(V3.p.getTextureManager().getTexture(var3.atlasLocation())), var3.getU0(), var3.getV0(), var3.getU1(), var3.getV1(), -1);
      return true;
   }

   private PlayerModel l(Object[] param1) {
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
      // 0c: getstatic a/eI.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 3347825561454323020
      // 15: lload 2
      // 16: invokedynamic ë (JJ)I bsm=a/eI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: istore 4
      // 1d: aload 0
      // 1e: iload 4
      // 20: ifne 5c
      // 23: getfield a/eI.B Lnet/minecraft/client/model/player/PlayerModel;
      // 26: ifnonnull 5b
      // 29: goto 36
      // 2c: ldc2_w 3347778475180677380
      // 2f: lload 2
      // 30: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/eI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: new net/minecraft/client/model/player/PlayerModel
      // 3a: dup
      // 3b: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 3e: invokevirtual net/minecraft/client/Minecraft.getEntityModels ()Lnet/minecraft/client/model/geom/EntityModelSet;
      // 41: getstatic net/minecraft/client/model/geom/ModelLayers.PLAYER_SLIM Lnet/minecraft/client/model/geom/ModelLayerLocation;
      // 44: invokevirtual net/minecraft/client/model/geom/EntityModelSet.bakeLayer (Lnet/minecraft/client/model/geom/ModelLayerLocation;)Lnet/minecraft/client/model/geom/ModelPart;
      // 47: bipush 1
      // 48: invokespecial net/minecraft/client/model/player/PlayerModel.<init> (Lnet/minecraft/client/model/geom/ModelPart;Z)V
      // 4b: putfield a/eI.B Lnet/minecraft/client/model/player/PlayerModel;
      // 4e: goto 5b
      // 51: ldc2_w 3347778475180677380
      // 54: lload 2
      // 55: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/eI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: aload 0
      // 5c: getfield a/eI.B Lnet/minecraft/client/model/player/PlayerModel;
      // 5f: areturn
      // try (16 -> 21): 22 java/lang/RuntimeException
      // try (19 -> 36): 37 java/lang/RuntimeException
   }

   @Override
   public void M(_F var1, a_ var2, float var3, float var4, float var5, float var6, boolean var7) {
      AvatarRenderState var8 = Vh.C(V3.p.player, var1.i());
      Vh.M(var8, 180.0F, var7);
      Dr.J(var8, var2);
      Ns.D(var1, var8, var3, var4, var5, var5).b(var6).b(0.0F, 0.45F, 0.0F).A();
   }

   @Override
   public void x(_F var1, CN2 var2, float var3, float var4, float var5, od var6) {
      TextureAtlasSprite var7 = V3.p.getAtlasManager().getAtlasOrThrow(CJW.t).getSprite(Hud.getMobEffectSprite(q.n(var2)));
      yR var8 = gW.J(La.a(V3.p.getTextureManager().getTexture(var7.atlasLocation())));
      var1.j(var8, var3, var4, var5, var5, var7.getU0(), var7.getV0(), var7.getU1(), var7.getV1(), var6);
   }

   @Override
   public void Y(_F var1, Bd var2, float var3, float var4, int var5, boolean var6) {
      CNJ.G(var1, V3.p.font, CPv.n(var2), var3, var4, var5, var6);
   }

   @Override
   public int E(Bd var1) {
      return V3.p.font.width(CPv.n(var1));
   }

   @Override
   public int Z(String var1) {
      return V3.p.font.width(var1);
   }

   @Override
   public @Nullable CM e(CNH var1) {
      long var2 = a ^ 131722862990691L;
      int var4 = b<"ë">(-1097934317771208794L, var2);

      try {
         ItemStackRenderState var5 = new ItemStackRenderState();
         V3.p.getItemModelResolver().updateForTopItem(var5, new ItemStack(CuZ.g(var1)), ItemDisplayContext.GUI, V3.p.level, V3.p.player, 0);
         Baked var6 = var5.pickParticleMaterial(RandomSource.create(0L));

         Baked var10000;
         label140: {
            try {
               var10000 = var6;
               if (var4 == 0) {
                  break label140;
               }

               if (var6 == null) {
                  return null;
               }
            } catch (Throwable var23) {
               throw b<"ë">(var23, -1097809191632566350L, var2);
            }

            var10000 = var6;
         }

         Identifier var7 = var10000.sprite().contents().name();
         Identifier var8 = Identifier.tryParse(
            var7.getNamespace() + a<"l">(10881, 8427292000682647083L ^ var2) + var7.getPath() + a<"l">(21153, 6152543119317952010L ^ var2)
         );
         InputStream var9 = V3.p.getResourceManager().open(var8);

         CM var25;
         try {
            label148: {
               NativeImage var10 = NativeImage.read(var9);

               try {
                  int[] var11 = new int[var10.getWidth() * var10.getHeight()];
                  int var12 = 0;

                  while (var12 < var10.getHeight()) {
                     int var13 = 0;

                     while (true) {
                        if (var13 < var10.getWidth()) {
                           try {
                              var11[var13 + var12 * var10.getWidth()] = var10.getPixel(var13, var12);
                              if (var4 == 0) {
                                 break;
                              }

                              var13++;
                              if (var4 != 0) {
                                 continue;
                              }
                           } catch (Throwable var19) {
                              throw b<"ë">(var19, -1097809191632566350L, var2);
                           }
                        }

                        var12++;
                        break;
                     }

                     if (var4 == 0) {
                        break;
                     }
                  }

                  var25 = new CM(var10.getWidth(), var10.getHeight(), var11);
               } catch (Throwable var20) {
                  try {
                     if (var4 == 0 || var10 == null) {
                        throw var20;
                     }
                  } catch (Throwable var17) {
                     throw b<"ë">(var17, -1097809191632566350L, var2);
                  }

                  try {
                     var10.close();
                  } catch (Throwable var15) {
                     var20.addSuppressed(var15);
                  }

                  throw var20;
               }

               label127: {
                  try {
                     var26 = var10;
                     if (var4 == 0) {
                        break label127;
                     }

                     if (var10 == null) {
                        break label148;
                     }
                  } catch (Throwable var21) {
                     throw b<"ë">(var21, -1097809191632566350L, var2);
                  }

                  var26 = var10;
               }

               var26.close();
            }
         } catch (Throwable var22) {
            try {
               if (var4 == 0 || var9 == null) {
                  throw var22;
               }
            } catch (Throwable var16) {
               throw b<"ë">(var16, -1097809191632566350L, var2);
            }

            try {
               var9.close();
            } catch (Throwable var14) {
               var22.addSuppressed(var14);
            }

            throw var22;
         }

         label97: {
            try {
               var27 = var9;
               if (var4 == 0) {
                  break label97;
               }

               if (var9 == null) {
                  return var25;
               }
            } catch (Throwable var18) {
               throw b<"ë">(var18, -1097809191632566350L, var2);
            }

            var27 = var9;
         }

         var27.close();
         return var25;
      } catch (IOException | RuntimeException var24) {
         return null;
      }
   }

   public void F() {
      this.r.close();
   }

   private static Identifier B(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/String
      // 07: astore 1
      // 08: dup
      // 09: bipush 1
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 2
      // 12: pop
      // 13: getstatic a/eI.a J
      // 16: lload 2
      // 17: lxor
      // 18: lstore 2
      // 19: lload 2
      // 1a: dup2
      // 1b: ldc2_w 98677399538794
      // 1e: lxor
      // 1f: lstore 4
      // 21: pop2
      // 22: ldc2_w -3031345851559812469
      // 25: lload 2
      // 26: invokedynamic ë (JJ)I bsm=a/eI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: lload 4
      // 2d: aload 1
      // 2e: bipush 2
      // 2f: anewarray 4
      // 32: dup_x1
      // 33: swap
      // 34: bipush 1
      // 35: swap
      // 36: aastore
      // 37: dup_x2
      // 38: dup_x2
      // 39: pop
      // 3a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3d: bipush 0
      // 3e: swap
      // 3f: aastore
      // 40: invokestatic a/eI.C ([Ljava/lang/Object;)Lnet/minecraft/client/player/AbstractClientPlayer;
      // 43: astore 7
      // 45: istore 6
      // 47: aload 7
      // 49: iload 6
      // 4b: ifeq 60
      // 4e: ifnull 6c
      // 51: goto 5e
      // 54: ldc2_w -3031228387777568097
      // 57: lload 2
      // 58: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/eI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: aload 7
      // 60: invokevirtual net/minecraft/client/player/AbstractClientPlayer.getSkin ()Lnet/minecraft/world/entity/player/PlayerSkin;
      // 63: invokevirtual net/minecraft/world/entity/player/PlayerSkin.body ()Lnet/minecraft/core/ClientAsset$Texture;
      // 66: invokeinterface net/minecraft/core/ClientAsset$Texture.texturePath ()Lnet/minecraft/resources/Identifier; 1
      // 6b: areturn
      // 6c: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 6f: iload 6
      // 71: ifeq a2
      // 74: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 77: ifnonnull 9f
      // 7a: goto 87
      // 7d: ldc2_w -3031228387777568097
      // 80: lload 2
      // 81: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/eI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: athrow
      // 87: invokestatic net/minecraft/client/resources/DefaultPlayerSkin.getDefaultSkin ()Lnet/minecraft/world/entity/player/PlayerSkin;
      // 8a: invokevirtual net/minecraft/world/entity/player/PlayerSkin.body ()Lnet/minecraft/core/ClientAsset$Texture;
      // 8d: invokeinterface net/minecraft/core/ClientAsset$Texture.texturePath ()Lnet/minecraft/resources/Identifier; 1
      // 92: goto b0
      // 95: ldc2_w -3031228387777568097
      // 98: lload 2
      // 99: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/eI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e: athrow
      // 9f: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // a2: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // a5: invokevirtual net/minecraft/client/player/LocalPlayer.getSkin ()Lnet/minecraft/world/entity/player/PlayerSkin;
      // a8: invokevirtual net/minecraft/world/entity/player/PlayerSkin.body ()Lnet/minecraft/core/ClientAsset$Texture;
      // ab: invokeinterface net/minecraft/core/ClientAsset$Texture.texturePath ()Lnet/minecraft/resources/Identifier; 1
      // b0: astore 8
      // b2: invokestatic a/_P.O ()La/C2;
      // b5: astore 9
      // b7: aload 9
      // b9: iload 6
      // bb: ifeq df
      // be: ifnonnull dd
      // c1: goto ce
      // c4: ldc2_w -3031228387777568097
      // c7: lload 2
      // c8: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/eI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cd: athrow
      // ce: aload 8
      // d0: goto eb
      // d3: ldc2_w -3031228387777568097
      // d6: lload 2
      // d7: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/eI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dc: athrow
      // dd: aload 9
      // df: aload 1
      // e0: aload 8
      // e2: invokestatic a/sU.F (Lnet/minecraft/resources/Identifier;)La/D7;
      // e5: invokevirtual a/C2.r (Ljava/lang/String;La/D7;)La/D7;
      // e8: invokestatic a/sU.X (La/D7;)Lnet/minecraft/resources/Identifier;
      // eb: areturn
      // try (45 -> 49): 50 java/lang/RuntimeException
      // try (59 -> 64): 65 java/lang/RuntimeException
      // try (62 -> 73): 73 java/lang/RuntimeException
      // try (85 -> 89): 90 java/lang/RuntimeException
      // try (88 -> 96): 96 java/lang/RuntimeException
   }

   private static @Nullable AbstractClientPlayer C(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 1
      // 0b: pop
      // 0c: getstatic a/eI.a J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: ldc2_w -277635119917631716
      // 15: lload 1
      // 16: invokedynamic ë (JJ)I bsm=a/eI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: istore 4
      // 1d: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 20: iload 4
      // 22: ifne 47
      // 25: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 28: ifnonnull 44
      // 2b: goto 38
      // 2e: ldc2_w -277592596128199852
      // 31: lload 1
      // 32: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/eI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: aconst_null
      // 39: areturn
      // 3a: ldc2_w -277592596128199852
      // 3d: lload 1
      // 3e: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/eI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: athrow
      // 44: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 47: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 4a: invokevirtual net/minecraft/client/multiplayer/ClientLevel.players ()Ljava/util/List;
      // 4d: astore 5
      // 4f: bipush 0
      // 50: istore 6
      // 52: iload 6
      // 54: aload 5
      // 56: invokeinterface java/util/List.size ()I 1
      // 5b: if_icmpge ac
      // 5e: aload 5
      // 60: iload 6
      // 62: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 67: checkcast net/minecraft/client/player/AbstractClientPlayer
      // 6a: astore 7
      // 6c: iload 4
      // 6e: lload 1
      // 6f: ldc2_w -6332460031085821939
      // 72: lcmp
      // 73: iflt a9
      // 76: ifne a7
      // 79: aload 7
      // 7b: invokevirtual net/minecraft/client/player/AbstractClientPlayer.getGameProfile ()Lcom/mojang/authlib/GameProfile;
      // 7e: invokevirtual com/mojang/authlib/GameProfile.name ()Ljava/lang/String;
      // 81: aload 0
      // 82: bipush 1
      // 83: aaload
      // 84: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 87: ifeq a4
      // 8a: goto 97
      // 8d: ldc2_w -277592596128199852
      // 90: lload 1
      // 91: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/eI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: athrow
      // 97: aload 7
      // 99: areturn
      // 9a: ldc2_w -277592596128199852
      // 9d: lload 1
      // 9e: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/eI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: athrow
      // a4: iinc 6 1
      // a7: iload 4
      // a9: ifeq 52
      // ac: aconst_null
      // ad: areturn
      // try (16 -> 21): 22 java/lang/RuntimeException
      // try (19 -> 28): 28 java/lang/RuntimeException
      // try (47 -> 61): 62 java/lang/RuntimeException
      // try (53 -> 68): 68 java/lang/RuntimeException
   }

   static {
      a();
      long var0 = a ^ 15724309495048L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[2];
      int var7 = 0;
      String var6 = "j\u0085YxïpH_#\u0001\nE÷\u008a»¢ \u0086|óM|1§e«=\u0005¥Á~£\u008fÔ\u0090,»öi'óÛ\u0016\u00013ªÈ\u0016÷";
      int var8 = "j\u0085YxïpH_#\u0001\nE÷\u008a»¢ \u0086|óM|1§e«=\u0005¥Á~£\u008fÔ\u0090,»öi'óÛ\u0016\u00013ªÈ\u0016÷".length();
      char var5 = 16;
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            b = var9;
            c = new ConcurrentHashMap();
            m = new eI();
            return;
         }

         var5 = var6.charAt(var4);
      }
   }

   private static Throwable a(Throwable var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 17513;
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
         throw new RuntimeException("a/eI", var11);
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
         throw new RuntimeException("a/eI" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 47;
         case 1 -> 41;
         case 2 -> 54;
         case 3 -> 58;
         case 4 -> 8;
         case 5 -> 22;
         case 6 -> 61;
         case 7 -> 23;
         case 8 -> 52;
         case 9 -> 16;
         case 10 -> 34;
         case 11 -> 42;
         case 12 -> 15;
         case 13 -> 20;
         case 14 -> 6;
         case 15 -> 51;
         case 16 -> 46;
         case 17 -> 43;
         case 18 -> 45;
         case 19 -> 31;
         case 20 -> 30;
         case 21 -> 5;
         case 22 -> 39;
         case 23 -> 53;
         case 24 -> 28;
         case 25 -> 55;
         case 26 -> 56;
         case 27 -> 27;
         case 28 -> 9;
         case 29 -> 17;
         case 30 -> 21;
         case 31 -> 19;
         case 32 -> 13;
         case 33 -> 25;
         case 34 -> 37;
         case 35 -> 24;
         case 36 -> 48;
         case 37 -> 2;
         case 38 -> 7;
         case 39 -> 44;
         case 40 -> 40;
         case 41 -> 29;
         case 42 -> 62;
         case 43 -> 11;
         case 44 -> 35;
         case 45 -> 4;
         case 46 -> 50;
         case 47 -> 3;
         case 48 -> 60;
         case 49 -> 0;
         case 50 -> 12;
         case 51 -> 57;
         case 52 -> 36;
         case 53 -> 32;
         case 54 -> 38;
         case 55 -> 26;
         case 56 -> 59;
         case 57 -> 18;
         case 58 -> 49;
         case 59 -> 14;
         case 60 -> 10;
         case 61 -> 63;
         case 62 -> 33;
         default -> 1;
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
      e[0] = "\u001air3";
      e[1] = "`KW3UYkDF|/]xEV3\u0019Yo";
      e[2] = "Vi\u001c?";
      e[3] = int.class;
      f[3] = "java/lang/Integer";
      e[4] = "cFnB\u000fshI\u007f\rn}cB{W";
      e[5] = "qU2%\u0019'\"Ruya\u000eH\u0012-~\u0007m)U \u007f\u0013W";
      e[6] = "[isu{U\bn4)\u0003Ub.l.e\u001f\u0003ia/q%";
      e[7] = "\u000bXO\u0013\u0005\u0002\t\u0001\u000eoS<R\u0004[\u0014\n\u0003\u0016NN\n:\u0005SYE_\u0005A\u0019L[o";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, eI.class.getClassLoader());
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
            var12 = b(343575167128485L, 0L);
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
            var23 = b(343575167128485L, 0L);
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
            var23 = b(343575167128485L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 206 && var8 != 237 && var8 != 'W' && var8 != 'J') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 199) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 235) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 206) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 237) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'W') {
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
         throw new RuntimeException("a/eI" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
