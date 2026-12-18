package a;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.platform.Lighting.Entry;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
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
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ProjectionMatrixBuffer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.renderer.item.TrackingItemStackRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;

public class Qs {
   private static final int d;
   private static final int W;
   private static final float D = 16.0F;
   private static final float C = 0.5F;
   public static final float b = 32.0F;
   private static final ProjectionMatrixBuffer Z;
   private static final N_ v;
   private static final mP m;
   private static @Nullable Lq M;
   private static boolean f;
   private static final long a = odd.Rt(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap e;
   private static final Map g;
   private static final Object[] h = new Object[7];
   private static final String[] i = new String[7];

   public static void A(_F var0, Item var1, float var2, float var3, float var4) {
      D(var0, var1.getDefaultInstance(), var2, var3, var4);
   }

   public static void D(_F var0, ItemStack var1, float var2, float var3, float var4) {
      t(var0, var1, var2, var3, var4, 1.0F);
   }

   public static void t(_F param0, ItemStack param1, float param2, float param3, float param4, float param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Qs.a J
      // 03: ldc2_w 43484757748416
      // 06: lxor
      // 07: lstore 6
      // 09: lload 6
      // 0b: dup2
      // 0c: ldc2_w 25232890927217
      // 0f: lxor
      // 10: lstore 8
      // 12: dup2
      // 13: ldc2_w 68632552857986
      // 16: lxor
      // 17: lstore 10
      // 19: pop2
      // 1a: aload 0
      // 1b: aload 1
      // 1c: lload 8
      // 1e: bipush 3
      // 1f: anewarray 4
      // 22: dup_x2
      // 23: dup_x2
      // 24: pop
      // 25: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 28: bipush 2
      // 29: swap
      // 2a: aastore
      // 2b: dup_x1
      // 2c: swap
      // 2d: bipush 1
      // 2e: swap
      // 2f: aastore
      // 30: dup_x1
      // 31: swap
      // 32: bipush 0
      // 33: swap
      // 34: aastore
      // 35: invokestatic a/Qs.C ([Ljava/lang/Object;)La/iS;
      // 38: astore 12
      // 3a: getstatic a/Qs.v La/N_;
      // 3d: invokevirtual a/N_.P ()La/gd;
      // 40: astore 13
      // 42: aload 12
      // 44: ifnull 5a
      // 47: aload 13
      // 49: ifnonnull 66
      // 4c: goto 5a
      // 4f: ldc2_w -3031076490071734161
      // 52: lload 6
      // 54: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: return
      // 5b: ldc2_w -3031076490071734161
      // 5e: lload 6
      // 60: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: lload 10
      // 68: bipush 1
      // 69: anewarray 4
      // 6c: dup_x2
      // 6d: dup_x2
      // 6e: pop
      // 6f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 72: bipush 0
      // 73: swap
      // 74: aastore
      // 75: invokestatic a/zu.Y ([Ljava/lang/Object;)La/od;
      // 78: fload 5
      // 7a: fconst_0
      // 7b: fconst_1
      // 7c: invokestatic java/lang/Math.clamp (FFF)F
      // 7f: f2d
      // 80: invokevirtual a/od.k (D)La/od;
      // 83: astore 14
      // 85: aload 13
      // 87: invokestatic a/La.a (Lnet/minecraft/client/renderer/texture/AbstractTexture;)La/yZ;
      // 8a: invokestatic a/gW.J (La/yZ;)La/yR;
      // 8d: astore 15
      // 8f: aload 0
      // 90: fload 2
      // 91: fload 3
      // 92: fload 4
      // 94: aload 0
      // 95: aload 15
      // 97: aload 12
      // 99: aload 14
      // 9b: invokedynamic run (La/_F;La/yR;La/iS;La/od;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/Qs.lambda$drawItem$0 (La/_F;La/yR;La/iS;La/od;)V, ()V ]
      // a0: bipush 5
      // a1: anewarray 4
      // a4: dup_x1
      // a5: swap
      // a6: bipush 4
      // a7: swap
      // a8: aastore
      // a9: dup_x1
      // aa: swap
      // ab: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // ae: bipush 3
      // af: swap
      // b0: aastore
      // b1: dup_x1
      // b2: swap
      // b3: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // b6: bipush 2
      // b7: swap
      // b8: aastore
      // b9: dup_x1
      // ba: swap
      // bb: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // be: bipush 1
      // bf: swap
      // c0: aastore
      // c1: dup_x1
      // c2: swap
      // c3: bipush 0
      // c4: swap
      // c5: aastore
      // c6: invokestatic a/Qs.D ([Ljava/lang/Object;)V
      // c9: return
      // try (41 -> 45): 46 a/Pl
      // try (43 -> 51): 51 a/Pl
   }

   public static boolean e(_F param0, ItemStack param1, ME param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Qs.a J
      // 03: ldc2_w 116241666253202
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 97611573908259
      // 0d: lxor
      // 0e: lstore 5
      // 10: pop2
      // 11: aload 0
      // 12: aload 1
      // 13: lload 5
      // 15: bipush 3
      // 16: anewarray 4
      // 19: dup_x2
      // 1a: dup_x2
      // 1b: pop
      // 1c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1f: bipush 2
      // 20: swap
      // 21: aastore
      // 22: dup_x1
      // 23: swap
      // 24: bipush 1
      // 25: swap
      // 26: aastore
      // 27: dup_x1
      // 28: swap
      // 29: bipush 0
      // 2a: swap
      // 2b: aastore
      // 2c: invokestatic a/Qs.C ([Ljava/lang/Object;)La/iS;
      // 2f: astore 7
      // 31: getstatic a/Qs.v La/N_;
      // 34: invokevirtual a/N_.P ()La/gd;
      // 37: astore 8
      // 39: aload 7
      // 3b: ifnull 50
      // 3e: aload 8
      // 40: ifnonnull 5c
      // 43: goto 50
      // 46: ldc2_w -7008377508122016963
      // 49: lload 3
      // 4a: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: bipush 0
      // 51: ireturn
      // 52: ldc2_w -7008377508122016963
      // 55: lload 3
      // 56: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: aload 2
      // 5d: aload 8
      // 5f: invokestatic a/La.a (Lnet/minecraft/client/renderer/texture/AbstractTexture;)La/yZ;
      // 62: aload 7
      // 64: invokevirtual a/iS._W ()F
      // 67: aload 7
      // 69: invokevirtual a/iS._U ()F
      // 6c: aload 7
      // 6e: invokevirtual a/iS._l ()F
      // 71: aload 7
      // 73: invokevirtual a/iS._O ()F
      // 76: bipush -1
      // 77: invokevirtual a/ME.Q (La/yZ;FFFFI)La/ME;
      // 7a: pop
      // 7b: bipush 1
      // 7c: ireturn
      // try (37 -> 41): 42 a/Pl
      // try (39 -> 48): 48 a/Pl
   }

   public static boolean V(_F param0, ItemStack param1, ME param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Qs.a J
      // 03: ldc2_w 23378090291056
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 5791535077866182861
      // 0b: lload 3
      // 0c: invokedynamic ó (JJ)Ljava/lang/String; bsm=a/Qs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: aload 1
      // 14: invokevirtual net/minecraft/world/item/ItemStack.isEmpty ()Z
      // 17: aload 5
      // 19: ifnonnull 5e
      // 1c: ifne 5d
      // 1f: goto 2c
      // 22: ldc2_w 5791419330662043103
      // 25: lload 3
      // 26: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: getstatic a/Qs.v La/N_;
      // 2f: getstatic a/Qs.m La/mP;
      // 32: aload 1
      // 33: invokevirtual a/mP.L (Lnet/minecraft/world/item/ItemStack;)Lnet/minecraft/client/renderer/item/TrackingItemStackRenderState;
      // 36: ldc 16.0
      // 38: invokevirtual a/N_.p (Lnet/minecraft/client/renderer/item/TrackingItemStackRenderState;F)Z
      // 3b: aload 5
      // 3d: ifnonnull 65
      // 40: goto 4d
      // 43: ldc2_w 5791419330662043103
      // 46: lload 3
      // 47: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: ifne 5f
      // 50: goto 5d
      // 53: ldc2_w 5791419330662043103
      // 56: lload 3
      // 57: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: bipush 0
      // 5e: ireturn
      // 5f: aload 0
      // 60: aload 1
      // 61: aload 2
      // 62: invokestatic a/Qs.e (La/_F;Lnet/minecraft/world/item/ItemStack;La/ME;)Z
      // 65: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (12 -> 26): 27 a/Pl
      // try (18 -> 32): 33 a/Pl
   }

   private static @Nullable iS C(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 1
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast net/minecraft/world/item/ItemStack
      // 11: astore 3
      // 12: dup
      // 13: bipush 0
      // 14: aaload
      // 15: checkcast a/_F
      // 18: astore 4
      // 1a: pop
      // 1b: getstatic a/Qs.a J
      // 1e: lload 1
      // 1f: lxor
      // 20: lstore 1
      // 21: lload 1
      // 22: dup2
      // 23: ldc2_w 82100408915384
      // 26: lxor
      // 27: lstore 5
      // 29: pop2
      // 2a: ldc2_w -959063132282996190
      // 2d: lload 1
      // 2e: invokedynamic ó (JJ)Ljava/lang/String; bsm=a/Qs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: astore 7
      // 35: aload 3
      // 36: invokevirtual net/minecraft/world/item/ItemStack.isEmpty ()Z
      // 39: ifeq 48
      // 3c: aconst_null
      // 3d: areturn
      // 3e: ldc2_w -959176096383389904
      // 41: lload 1
      // 42: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: getstatic a/Qs.m La/mP;
      // 4b: aload 3
      // 4c: invokevirtual a/mP.L (Lnet/minecraft/world/item/ItemStack;)Lnet/minecraft/client/renderer/item/TrackingItemStackRenderState;
      // 4f: astore 8
      // 51: getstatic a/Qs.v La/N_;
      // 54: aload 8
      // 56: ldc 16.0
      // 58: aload 4
      // 5a: dup
      // 5b: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 5e: pop
      // 5f: invokedynamic run (La/_F;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/_F.y ()V, ()V ]
      // 64: invokevirtual a/N_.P (Lnet/minecraft/client/renderer/item/TrackingItemStackRenderState;FLjava/lang/Runnable;)La/i;
      // 67: astore 9
      // 69: aload 9
      // 6b: aload 7
      // 6d: ifnonnull cf
      // 70: invokevirtual a/i.cx ()Z
      // 73: ifeq cd
      // 76: goto 83
      // 79: ldc2_w -959176096383389904
      // 7c: lload 1
      // 7d: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: athrow
      // 83: lload 5
      // 85: aload 8
      // 87: aload 9
      // 89: invokevirtual a/i.NX ()La/iS;
      // 8c: bipush 3
      // 8d: anewarray 4
      // 90: dup_x1
      // 91: swap
      // 92: bipush 2
      // 93: swap
      // 94: aastore
      // 95: dup_x1
      // 96: swap
      // 97: bipush 1
      // 98: swap
      // 99: aastore
      // 9a: dup_x2
      // 9b: dup_x2
      // 9c: pop
      // 9d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a0: bipush 0
      // a1: swap
      // a2: aastore
      // a3: invokestatic a/Qs.a ([Ljava/lang/Object;)Z
      // a6: ifne c2
      // a9: goto b6
      // ac: ldc2_w -959176096383389904
      // af: lload 1
      // b0: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5: athrow
      // b6: aconst_null
      // b7: areturn
      // b8: ldc2_w -959176096383389904
      // bb: lload 1
      // bc: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c1: athrow
      // c2: getstatic a/Qs.v La/N_;
      // c5: aload 9
      // c7: invokevirtual a/i.d3 ()Ljava/lang/Object;
      // ca: invokevirtual a/N_.m (Ljava/lang/Object;)V
      // cd: aload 9
      // cf: invokevirtual a/i.NX ()La/iS;
      // d2: areturn
      // try (32 -> 37): 37 a/Pl
      // try (55 -> 60): 61 a/Pl
      // try (58 -> 90): 91 a/Pl
      // try (65 -> 97): 97 a/Pl
   }

   public static void H(_F var0, ItemStack var1, float var2, float var3, float var4, float var5) {
      C(var0, var1, var2, var3, var4, var5, null);
   }

   public static void C(_F var0, ItemStack var1, float var2, float var3, float var4, float var5, @Nullable wi var6) {
      long var7 = a ^ 121296685471265L;
      long var9 = var7 ^ 129693824926301L;
      long var11 = var7 ^ 131626835025251L;

      try {
         if (var1.isEmpty()) {
            return;
         }
      } catch (Pl var14) {
         throw b<"ó">(var14, -6265006118847843186L, var7);
      }

      od var13 = zu.Y(new Object[]{var11}).k((double)Math.clamp(var5, 0.0F, 1.0F));
      Object[] var10006 = new Object[]{null, null, null, var4, (Runnable)() -> {
         var9 = a ^ var9;
         long var6x = var9 ^ 113484129766826L;
         long var8 = var9 ^ 1893468192936L;
         long var10 = var9 ^ 95941821143543L;
         l(new Object[]{var0, var1, var13, var6x});
         x(new Object[]{var0, var8, var1, var13});
         L(new Object[]{var0, var1, var6, var13, var10});
      }};
      var10006[2] = var3;
      var10006[1] = var2;
      var10006[0] = var0;
      D(var10006);
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void K() {
      long var0 = a ^ 130059506576050L;
      String var2 = b<"ó">(6169308603679874319L, var0);

      try {
         if (f) {
            return;
         }
      } catch (Pl var9) {
         throw b<"ó">(var9, 6169124691048204317L, var0);
      }

      Lq var3 = M;
      if (var2 == null) {
         boolean var7 = false /* VF: Semaphore variable */;

         try {
            var7 = true;
            if (var3 != null) {
               var3.J9().close();
               M = null;
               var7 = false;
            } else {
               var7 = false;
            }
         } finally {
            if (var7) {
               m.j();
               long var10001 = 7689270564573877176L ^ var0;
               v.close();
               Z.close();
               f = (boolean)a<"h">(23337, var10001);
            }
         }

         m.j();
         v.close();
         long var13 = 7689270564573877176L ^ var0;
         Z.close();
         f = (boolean)a<"h">(23337, var13);
      }
   }

   private static void D(Object[] var0) {
      float var2 = (Float)var0[3];
      Runnable var4 = (Runnable)var0[4];
      _F var3 = (_F)var0[0];
      var3.l();

      try {
         var3.x((Float)var0[1], (Float)var0[2]);
         var3.g(var2, var2);
         zu.Y(new Object[]{var4});
      } finally {
         var3.k();
      }
   }

   private static boolean a(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast a/iS
      // 007: astore 1
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 3
      // 012: dup
      // 013: bipush 1
      // 014: aaload
      // 015: checkcast net/minecraft/client/renderer/item/TrackingItemStackRenderState
      // 018: astore 2
      // 019: pop
      // 01a: getstatic a/Qs.a J
      // 01d: lload 3
      // 01e: lxor
      // 01f: lstore 3
      // 020: lload 3
      // 021: dup2
      // 022: ldc2_w 133067419859502
      // 025: lxor
      // 026: dup2
      // 027: bipush 16
      // 029: lushr
      // 02a: lstore 5
      // 02c: dup2
      // 02d: bipush 48
      // 02f: lshl
      // 030: bipush 48
      // 032: lushr
      // 033: l2i
      // 034: istore 7
      // 036: pop2
      // 037: dup2
      // 038: ldc2_w 73187842970471
      // 03b: lxor
      // 03c: lstore 8
      // 03e: pop2
      // 03f: ldc2_w 6351980798774972596
      // 042: lload 3
      // 043: invokedynamic ó (JJ)Ljava/lang/String; bsm=a/Qs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: getstatic a/Qs.v La/N_;
      // 04b: invokevirtual a/N_.P ()La/gd;
      // 04e: astore 11
      // 050: astore 10
      // 052: getstatic a/Qs.v La/N_;
      // 055: invokevirtual a/N_.T ()Lcom/mojang/blaze3d/textures/GpuTexture;
      // 058: astore 12
      // 05a: getstatic a/Qs.v La/N_;
      // 05d: invokevirtual a/N_.P ()Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 060: astore 13
      // 062: aload 11
      // 064: ifnull 0b1
      // 067: aload 12
      // 069: ifnull 0b1
      // 06c: goto 079
      // 06f: ldc2_w 6351816707384346022
      // 072: lload 3
      // 073: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: athrow
      // 079: aload 13
      // 07b: ifnull 0b1
      // 07e: goto 08b
      // 081: ldc2_w 6351816707384346022
      // 084: lload 3
      // 085: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: athrow
      // 08b: aload 2
      // 08c: invokevirtual net/minecraft/client/renderer/item/TrackingItemStackRenderState.isEmpty ()Z
      // 08f: aload 10
      // 091: ifnonnull 0c3
      // 094: goto 0a1
      // 097: ldc2_w 6351816707384346022
      // 09a: lload 3
      // 09b: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: athrow
      // 0a1: ifeq 0bd
      // 0a4: goto 0b1
      // 0a7: ldc2_w 6351816707384346022
      // 0aa: lload 3
      // 0ab: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: athrow
      // 0b1: bipush 0
      // 0b2: ireturn
      // 0b3: ldc2_w 6351816707384346022
      // 0b6: lload 3
      // 0b7: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: athrow
      // 0bd: getstatic a/Qs.v La/N_;
      // 0c0: invokevirtual a/N_.x ()I
      // 0c3: istore 14
      // 0c5: getstatic a/Qs.v La/N_;
      // 0c8: invokevirtual a/N_.X ()I
      // 0cb: istore 15
      // 0cd: iload 14
      // 0cf: aload 1
      // 0d0: invokevirtual a/iS.C0 ()I
      // 0d3: isub
      // 0d4: iload 15
      // 0d6: isub
      // 0d7: istore 16
      // 0d9: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 0dc: invokevirtual com/mojang/blaze3d/systems/GpuDevice.createCommandEncoder ()Lcom/mojang/blaze3d/systems/CommandEncoder;
      // 0df: astore 17
      // 0e1: aload 17
      // 0e3: aload 11
      // 0e5: invokevirtual a/gd.a ()Lcom/mojang/blaze3d/textures/GpuTexture;
      // 0e8: getstatic net/minecraft/client/gui/render/GuiRenderer.CLEAR_COLOR Lorg/joml/Vector4fc;
      // 0eb: aload 12
      // 0ed: dconst_0
      // 0ee: aload 1
      // 0ef: invokevirtual a/iS.CW ()I
      // 0f2: iload 16
      // 0f4: iload 15
      // 0f6: iload 15
      // 0f8: invokevirtual com/mojang/blaze3d/systems/CommandEncoder.clearColorAndDepthTextures (Lcom/mojang/blaze3d/textures/GpuTexture;Lorg/joml/Vector4fc;Lcom/mojang/blaze3d/textures/GpuTexture;DIIII)V
      // 0fb: getstatic com/mojang/blaze3d/systems/RenderSystem.outputColorTextureOverride Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 0fe: astore 18
      // 100: getstatic com/mojang/blaze3d/systems/RenderSystem.outputDepthTextureOverride Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 103: astore 19
      // 105: invokestatic com/mojang/blaze3d/systems/RenderSystem.getProjectionMatrixBuffer ()Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
      // 108: astore 20
      // 10a: invokestatic com/mojang/blaze3d/systems/RenderSystem.getProjectionType ()Lcom/mojang/blaze3d/ProjectionType;
      // 10d: astore 21
      // 10f: aload 11
      // 111: invokevirtual a/gd.getTextureView ()Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 114: putstatic com/mojang/blaze3d/systems/RenderSystem.outputColorTextureOverride Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 117: aload 10
      // 119: aload 13
      // 11b: putstatic com/mojang/blaze3d/systems/RenderSystem.outputDepthTextureOverride Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 11e: getstatic a/Qs.v La/N_;
      // 121: invokevirtual a/N_.e ()Lnet/minecraft/client/renderer/ProjectionMatrixBuffer;
      // 124: getstatic a/Qs.v La/N_;
      // 127: invokevirtual a/N_.G ()Lnet/minecraft/client/renderer/Projection;
      // 12a: invokevirtual net/minecraft/client/renderer/ProjectionMatrixBuffer.getBuffer (Lnet/minecraft/client/renderer/Projection;)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
      // 12d: getstatic com/mojang/blaze3d/ProjectionType.ORTHOGRAPHIC Lcom/mojang/blaze3d/ProjectionType;
      // 130: invokestatic com/mojang/blaze3d/systems/RenderSystem.setProjectionMatrix (Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lcom/mojang/blaze3d/ProjectionType;)V
      // 133: new com/mojang/blaze3d/vertex/PoseStack
      // 136: dup
      // 137: invokespecial com/mojang/blaze3d/vertex/PoseStack.<init> ()V
      // 13a: astore 22
      // 13c: aload 22
      // 13e: invokevirtual com/mojang/blaze3d/vertex/PoseStack.pushPose ()V
      // 141: aload 22
      // 143: aload 1
      // 144: invokevirtual a/iS.CW ()I
      // 147: i2f
      // 148: iload 15
      // 14a: i2f
      // 14b: fconst_2
      // 14c: fdiv
      // 14d: fadd
      // 14e: aload 1
      // 14f: invokevirtual a/iS.C0 ()I
      // 152: i2f
      // 153: iload 15
      // 155: i2f
      // 156: fconst_2
      // 157: fdiv
      // 158: fadd
      // 159: fconst_0
      // 15a: invokevirtual com/mojang/blaze3d/vertex/PoseStack.translate (FFF)V
      // 15d: aload 22
      // 15f: iload 15
      // 161: i2f
      // 162: iload 15
      // 164: ineg
      // 165: i2f
      // 166: iload 15
      // 168: i2f
      // 169: invokevirtual com/mojang/blaze3d/vertex/PoseStack.scale (FFF)V
      // 16c: aload 2
      // 16d: lload 8
      // 16f: bipush 2
      // 170: anewarray 4
      // 173: dup_x2
      // 174: dup_x2
      // 175: pop
      // 176: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 179: bipush 1
      // 17a: swap
      // 17b: aastore
      // 17c: dup_x1
      // 17d: swap
      // 17e: bipush 0
      // 17f: swap
      // 180: aastore
      // 181: invokestatic a/Qs.x ([Ljava/lang/Object;)Z
      // 184: istore 23
      // 186: ifnonnull 1ed
      // 189: aload 2
      // 18a: aload 22
      // 18c: lload 5
      // 18e: iload 7
      // 190: i2c
      // 191: invokedynamic run (Lnet/minecraft/client/renderer/item/TrackingItemStackRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;JC)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/Qs.lambda$uploadAtlasEntry$0 (Lnet/minecraft/client/renderer/item/TrackingItemStackRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;JC)V, ()V ]
      // 196: invokestatic a/CJB.R (Ljava/lang/Runnable;)V
      // 199: lload 3
      // 19a: lconst_0
      // 19b: lcmp
      // 19c: ifle 1ed
      // 19f: aload 22
      // 1a1: invokevirtual com/mojang/blaze3d/vertex/PoseStack.popPose ()V
      // 1a4: iload 23
      // 1a6: ifeq 1dc
      // 1a9: bipush 0
      // 1aa: anewarray 4
      // 1ad: invokestatic a/Qs.A ([Ljava/lang/Object;)V
      // 1b0: goto 1dc
      // 1b3: astore 24
      // 1b5: aload 22
      // 1b7: invokevirtual com/mojang/blaze3d/vertex/PoseStack.popPose ()V
      // 1ba: lload 3
      // 1bb: lconst_1
      // 1bc: lcmp
      // 1bd: ifle 1cc
      // 1c0: iload 23
      // 1c2: ifeq 1d9
      // 1c5: bipush 0
      // 1c6: anewarray 4
      // 1c9: invokestatic a/Qs.A ([Ljava/lang/Object;)V
      // 1cc: goto 1d9
      // 1cf: ldc2_w 6351816707384346022
      // 1d2: lload 3
      // 1d3: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d8: athrow
      // 1d9: aload 24
      // 1db: athrow
      // 1dc: aload 18
      // 1de: putstatic com/mojang/blaze3d/systems/RenderSystem.outputColorTextureOverride Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 1e1: aload 19
      // 1e3: putstatic com/mojang/blaze3d/systems/RenderSystem.outputDepthTextureOverride Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 1e6: aload 20
      // 1e8: aload 21
      // 1ea: invokestatic com/mojang/blaze3d/systems/RenderSystem.setProjectionMatrix (Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lcom/mojang/blaze3d/ProjectionType;)V
      // 1ed: goto 206
      // 1f0: astore 25
      // 1f2: aload 18
      // 1f4: putstatic com/mojang/blaze3d/systems/RenderSystem.outputColorTextureOverride Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 1f7: aload 19
      // 1f9: putstatic com/mojang/blaze3d/systems/RenderSystem.outputDepthTextureOverride Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 1fc: aload 20
      // 1fe: aload 21
      // 200: invokestatic com/mojang/blaze3d/systems/RenderSystem.setProjectionMatrix (Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lcom/mojang/blaze3d/ProjectionType;)V
      // 203: aload 25
      // 205: athrow
      // 206: bipush 1
      // 207: ireturn
      // try (81 -> 89): 89 a/Pl
      // try (72 -> 82): 83 a/Pl
      // try (65 -> 76): 77 a/Pl
      // try (58 -> 67): 68 a/Pl
      // try (56 -> 60): 61 a/Pl
      // try (195 -> 206): 214 null
      // try (214 -> 215): 214 null
      // try (215 -> 226): 227 a/Pl
      // try (129 -> 233): 241 null
      // try (241 -> 242): 241 null
   }

   private static boolean x(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/Qs.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -5444938730482860803
      // 15: lload 2
      // 16: invokedynamic ó (JJ)Ljava/lang/String; bsm=a/Qs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 0
      // 1e: bipush 0
      // 1f: aaload
      // 20: checkcast net/minecraft/client/renderer/item/TrackingItemStackRenderState
      // 23: invokevirtual net/minecraft/client/renderer/item/TrackingItemStackRenderState.usesBlockLight ()Z
      // 26: aload 4
      // 28: ifnonnull 3c
      // 2b: ifne 3f
      // 2e: goto 3b
      // 31: ldc2_w -5445034093805704721
      // 34: lload 2
      // 35: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: bipush 1
      // 3c: goto 40
      // 3f: bipush 0
      // 40: istore 5
      // 42: lload 2
      // 43: lconst_1
      // 44: lcmp
      // 45: iflt 7b
      // 48: aload 4
      // 4a: ifnonnull 7b
      // 4d: iload 5
      // 4f: ifeq 80
      // 52: goto 5f
      // 55: ldc2_w -5445034093805704721
      // 58: lload 2
      // 59: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 62: getfield net/minecraft/client/Minecraft.gameRenderer Lnet/minecraft/client/renderer/GameRenderer;
      // 65: invokevirtual net/minecraft/client/renderer/GameRenderer.lighting ()Lcom/mojang/blaze3d/platform/Lighting;
      // 68: getstatic com/mojang/blaze3d/platform/Lighting$Entry.ITEMS_FLAT Lcom/mojang/blaze3d/platform/Lighting$Entry;
      // 6b: invokevirtual com/mojang/blaze3d/platform/Lighting.setupFor (Lcom/mojang/blaze3d/platform/Lighting$Entry;)V
      // 6e: goto 7b
      // 71: ldc2_w -5445034093805704721
      // 74: lload 2
      // 75: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: aload 4
      // 7d: ifnull 9c
      // 80: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 83: getfield net/minecraft/client/Minecraft.gameRenderer Lnet/minecraft/client/renderer/GameRenderer;
      // 86: invokevirtual net/minecraft/client/renderer/GameRenderer.lighting ()Lcom/mojang/blaze3d/platform/Lighting;
      // 89: getstatic com/mojang/blaze3d/platform/Lighting$Entry.ITEMS_3D Lcom/mojang/blaze3d/platform/Lighting$Entry;
      // 8c: invokevirtual com/mojang/blaze3d/platform/Lighting.setupFor (Lcom/mojang/blaze3d/platform/Lighting$Entry;)V
      // 8f: goto 9c
      // 92: ldc2_w -5445034093805704721
      // 95: lload 2
      // 96: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: athrow
      // 9c: iload 5
      // 9e: ireturn
      // try (16 -> 24): 25 a/Pl
      // try (37 -> 41): 42 a/Pl
      // try (39 -> 51): 52 a/Pl
      // try (56 -> 63): 64 a/Pl
   }

   private static void A(Object[] var0) {
      Minecraft.getInstance().gameRenderer.lighting().setupFor(Entry.ITEMS_3D);
   }

   private static void M(Object[] var0) {
      long var4 = (Long)var0[2];
      var4 = a ^ var4;
      ((TrackingItemStackRenderState)var0[0])
         .submit((PoseStack)var0[1], (SubmitNodeCollector)var0[3], a<"h">(17599, 2548022588692817715L ^ var4), OverlayTexture.NO_OVERLAY, 0);
   }

   private static void l(Object[] var0) {
      ItemStack var5 = (ItemStack)var0[1];
      long var3 = (Long)var0[3];
      od var1 = (od)var0[2];
      _F var2 = (_F)var0[0];
      var3 = a ^ var3;
      long var6 = var3 ^ 95927245391435L;

      try {
         if (!var5.isBarVisible()) {
            return;
         }
      } catch (Pl var9) {
         throw b<"ó">(var9, -1803365220411786375L, var3);
      }

      N8 var8 = N8.M(1.4F);
      var2.X(4.0F, 26.0F, 26.0F, 3.0F, var8, zu.a(new Object[]{od.Y.k(0.3F), var6, var1}), 0.5F);
      var2.X(
         4.0F,
         26.0F,
         32.0F * var5.getBarWidth() / 16.0F,
         3.0F,
         var8,
         zu.a(new Object[]{od.A(a<"h">(10666, 8731296386054738520L ^ var3) | var5.getBarColor()), var6, var1}),
         0.5F
      );
   }

   private static void x(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast a/od
      // 007: astore 5
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 1
      // 013: pop
      // 014: getstatic a/Qs.a J
      // 017: lload 1
      // 018: lxor
      // 019: lstore 1
      // 01a: lload 1
      // 01b: dup2
      // 01c: ldc2_w 54634184117065
      // 01f: lxor
      // 020: lstore 6
      // 022: pop2
      // 023: ldc2_w 3169308359141811049
      // 026: lload 1
      // 027: invokedynamic ó (JJ)Ljava/lang/String; bsm=a/Qs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: astore 8
      // 02e: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 031: aload 8
      // 033: ifnonnull 05a
      // 036: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 039: ifnonnull 057
      // 03c: goto 049
      // 03f: ldc2_w 3169212991556974203
      // 042: lload 1
      // 043: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: athrow
      // 049: fconst_0
      // 04a: goto 075
      // 04d: ldc2_w 3169212991556974203
      // 050: lload 1
      // 051: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: athrow
      // 057: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 05a: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 05d: invokevirtual net/minecraft/client/player/LocalPlayer.getCooldowns ()Lnet/minecraft/world/item/ItemCooldowns;
      // 060: aload 0
      // 061: bipush 2
      // 062: aaload
      // 063: checkcast net/minecraft/world/item/ItemStack
      // 066: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 069: invokevirtual net/minecraft/client/Minecraft.getDeltaTracker ()Lnet/minecraft/client/DeltaTracker;
      // 06c: bipush 1
      // 06d: invokeinterface net/minecraft/client/DeltaTracker.getGameTimeDeltaPartialTick (Z)F 2
      // 072: invokevirtual net/minecraft/world/item/ItemCooldowns.getCooldownPercent (Lnet/minecraft/world/item/ItemStack;F)F
      // 075: fstore 9
      // 077: fload 9
      // 079: lload 1
      // 07a: lconst_1
      // 07b: lcmp
      // 07c: ifle 0a8
      // 07f: fconst_0
      // 080: aload 8
      // 082: ifnonnull 0a7
      // 085: fcmpg
      // 086: ifgt 0a1
      // 089: goto 096
      // 08c: ldc2_w 3169212991556974203
      // 08f: lload 1
      // 090: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: return
      // 097: ldc2_w 3169212991556974203
      // 09a: lload 1
      // 09b: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: athrow
      // 0a1: ldc 32.0
      // 0a3: fconst_1
      // 0a4: fload 9
      // 0a6: fsub
      // 0a7: fmul
      // 0a8: invokestatic net/minecraft/util/Mth.floor (F)I
      // 0ab: istore 10
      // 0ad: iload 10
      // 0af: ldc 32.0
      // 0b1: fload 9
      // 0b3: fmul
      // 0b4: invokestatic net/minecraft/util/Mth.ceil (F)I
      // 0b7: iadd
      // 0b8: istore 11
      // 0ba: aload 0
      // 0bb: bipush 0
      // 0bc: aaload
      // 0bd: checkcast a/_F
      // 0c0: fconst_0
      // 0c1: iload 10
      // 0c3: i2f
      // 0c4: ldc 32.0
      // 0c6: iload 11
      // 0c8: iload 10
      // 0ca: isub
      // 0cb: i2f
      // 0cc: getstatic a/N8.K La/N8;
      // 0cf: sipush 20219
      // 0d2: ldc2_w 4959237233599510541
      // 0d5: lload 1
      // 0d6: lxor
      // 0d7: invokedynamic h (IJ)I bsm=a/Qs.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: invokestatic a/od.A (I)La/od;
      // 0df: lload 6
      // 0e1: aload 5
      // 0e3: bipush 3
      // 0e4: anewarray 4
      // 0e7: dup_x1
      // 0e8: swap
      // 0e9: bipush 2
      // 0ea: swap
      // 0eb: aastore
      // 0ec: dup_x2
      // 0ed: dup_x2
      // 0ee: pop
      // 0ef: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f2: bipush 1
      // 0f3: swap
      // 0f4: aastore
      // 0f5: dup_x1
      // 0f6: swap
      // 0f7: bipush 0
      // 0f8: swap
      // 0f9: aastore
      // 0fa: invokestatic a/zu.a ([Ljava/lang/Object;)La/od;
      // 0fd: invokevirtual a/_F.W (FFFFLa/N8;La/pD;)V
      // 100: return
      // try (27 -> 32): 33 a/Pl
      // try (30 -> 39): 39 a/Pl
      // try (56 -> 66): 67 a/Pl
      // try (64 -> 72): 72 a/Pl
   }

   private static void L(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 4
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 5
      // 0c: dup
      // 0d: bipush 2
      // 0e: aaload
      // 0f: checkcast a/wi
      // 12: astore 1
      // 13: dup
      // 14: bipush 1
      // 15: aaload
      // 16: checkcast net/minecraft/world/item/ItemStack
      // 19: astore 2
      // 1a: pop
      // 1b: getstatic a/Qs.a J
      // 1e: lload 5
      // 20: lxor
      // 21: lstore 5
      // 23: ldc2_w -962376329112176074
      // 26: lload 5
      // 28: invokedynamic ó (JJ)Ljava/lang/String; bsm=a/Qs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: astore 7
      // 2f: aload 2
      // 30: aload 7
      // 32: ifnonnull 57
      // 35: invokevirtual net/minecraft/world/item/ItemStack.getCount ()I
      // 38: bipush 1
      // 39: if_icmpne 56
      // 3c: goto 4a
      // 3f: ldc2_w -962617386314584284
      // 42: lload 5
      // 44: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: return
      // 4b: ldc2_w -962617386314584284
      // 4e: lload 5
      // 50: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: aload 2
      // 57: invokevirtual net/minecraft/world/item/ItemStack.getCount ()I
      // 5a: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 5d: astore 8
      // 5f: aload 1
      // 60: aload 7
      // 62: ifnonnull 77
      // 65: ifnull 7a
      // 68: goto 76
      // 6b: ldc2_w -962617386314584284
      // 6e: lload 5
      // 70: invokedynamic ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: athrow
      // 76: aload 1
      // 77: goto 82
      // 7a: getstatic a/Gp.E La/FZ;
      // 7d: ldc 16.0
      // 7f: invokevirtual a/FZ.M (F)La/wi;
      // 82: astore 9
      // 84: aload 0
      // 85: bipush 0
      // 86: aaload
      // 87: checkcast a/_F
      // 8a: aload 9
      // 8c: aload 8
      // 8e: ldc 32.0
      // 90: aload 9
      // 92: aload 8
      // 94: invokevirtual a/wi.G (Ljava/lang/String;)F
      // 97: fsub
      // 98: ldc 32.0
      // 9a: aload 9
      // 9c: invokevirtual a/wi.D ()F
      // 9f: fsub
      // a0: aload 0
      // a1: bipush 3
      // a2: aaload
      // a3: checkcast a/od
      // a6: invokevirtual a/_F.p (La/wi;Ljava/lang/String;FFLa/pD;)V
      // a9: return
      // try (26 -> 32): 33 a/Pl
      // try (29 -> 38): 38 a/Pl
      // try (46 -> 50): 51 a/Pl
   }

   private static Lq J(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      String var3 = b<"ó">(-8899793619839726353L, var1);

      try {
         if (var3 != null) {
            return M;
         }

         if (M != null) {
            return M;
         }
      } catch (Pl var5) {
         throw b<"ó">(var5, -8899816969445385731L, var1);
      }

      SubmitNodeStorage var4 = new SubmitNodeStorage();
      M = new Lq(
         var4,
         new FeatureRenderDispatcher(
            V3.p.gameRenderer.renderBuffers(), V3.p.getModelManager(), V3.p.getAtlasManager(), V3.p.font, V3.p.gameRenderer.gameRenderState()
         )
      );
      return M;
   }

   static {
      long var15 = a ^ 1049020389272L;
      a();
      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var15 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)(var15 << var13 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var14 = var12.doFinal("V\u008e\u0006ª)\u008b'pdI\u0018Æ8Ë\r2".getBytes("ISO-8859-1"));
      String var23 = a(var14).intern();
      int var10001 = -1;
      String var11 = var23;
      g = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var15 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var15 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[6];
      int var3 = 0;
      String var4 = "n,Ðy Ä\u0097o\u0091\u0005\u0007\blâ¶øí\u009eGæÑñÿã¯H\u0011LT\u008cÇ2";
      int var5 = "n,Ðy Ä\u0097o\u0091\u0005\u0007\blâ¶øí\u009eGæÑñÿã¯H\u0011LT\u008cÇ2".length();
      byte var2 = 0;

      label29:
      while (true) {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var19 = var6;
         var10001 = var3++;
         long var25 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var28 = -1;

         while (true) {
            long var8 = var25;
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
            long var30 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var28) {
               case 0:
                  var19[var10001] = var30;
                  if (var2 >= var5) {
                     c = var6;
                     e = new ConcurrentHashMap();
                     d = a<"h">(32214, var15 ^ 9199722373777721451L);
                     W = RenderSystem.getDevice().getDeviceInfo().limits().maxTextureSizeForFormat(GpuFormat.RGBA8_UNORM);
                     Z = new ProjectionMatrixBuffer(var11);
                     v = new N_(Z, a<"h">(11746, 8078052338703259741L ^ var15), W);
                     m = new mP();
                     return;
                  }
                  break;
               default:
                  var19[var10001] = var30;
                  if (var2 < var5) {
                     continue label29;
                  }

                  var4 = "Éaj2w\u0017ï6Vß\fV\u0086D¢ä";
                  var5 = "Éaj2w\u0017ï6Vß\fV\u0086D¢ä".length();
                  var2 = 0;
            }

            byte var22 = var2;
            var2 += 8;
            var7 = var4.substring(var22, var2).getBytes("ISO-8859-1");
            var19 = var6;
            var10001 = var3++;
            var25 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var28 = 0;
         }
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 7432;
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
         throw new RuntimeException("a/Qs", var15);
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
         throw new RuntimeException("a/Qs" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      }

      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 55;
         case 1 -> 31;
         case 2 -> 11;
         case 3 -> 23;
         case 4 -> 61;
         case 5 -> 40;
         case 6 -> 41;
         case 7 -> 26;
         case 8 -> 28;
         case 9 -> 21;
         case 10 -> 43;
         case 11 -> 22;
         case 12 -> 25;
         case 13 -> 49;
         case 14 -> 24;
         case 15 -> 0;
         case 16 -> 30;
         case 17 -> 47;
         case 18 -> 29;
         case 19 -> 33;
         case 20 -> 53;
         case 21 -> 9;
         case 22 -> 59;
         case 23 -> 48;
         case 24 -> 12;
         case 25 -> 27;
         case 26 -> 58;
         case 27 -> 1;
         case 28 -> 18;
         case 29 -> 6;
         case 30 -> 44;
         case 31 -> 54;
         case 32 -> 32;
         case 33 -> 13;
         case 34 -> 51;
         case 35 -> 56;
         case 36 -> 50;
         case 37 -> 39;
         case 38 -> 5;
         case 39 -> 62;
         case 40 -> 16;
         case 41 -> 34;
         case 42 -> 2;
         case 43 -> 35;
         case 44 -> 7;
         case 45 -> 3;
         case 46 -> 57;
         case 47 -> 63;
         case 48 -> 42;
         case 49 -> 45;
         case 50 -> 60;
         case 51 -> 19;
         case 52 -> 20;
         case 53 -> 46;
         case 54 -> 8;
         case 55 -> 17;
         case 56 -> 37;
         case 57 -> 15;
         case 58 -> 14;
         case 59 -> 38;
         case 60 -> 4;
         case 61 -> 36;
         case 62 -> 10;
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

      i[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      h[0] = "}YWM";
      h[1] = "!7~j";
      h[2] = ";S\u007fb";
      h[3] = "J7\u007fDUmA8n\u000b(uR?gB";
      h[4] = "0A[_\u001b\u0017;NJ\u0010z\u00190ENJ";
      h[5] = "2.hVCG&\"s-N}g-4_KAn|s\u0015'D`+~A\u001bM1l4-";
      h[6] = "f'\\e&\u00032'\u0014jV)_~Va=\u001a`(\ni$h";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, Qs.class.getClassLoader());
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            h[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  h[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(307986112835364L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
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
            h[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(307986112835364L, 0L);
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
                  h[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(307986112835364L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 181 && var8 != 207 && var8 != 192 && var8 != 'E') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 238) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 243) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 181) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 207) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 192) {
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
         throw new RuntimeException("a/Qs" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
