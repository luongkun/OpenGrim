package a;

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
import java.util.ArrayList;
import java.util.List;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.model.object.equipment.ShieldModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemDisplayContext;
import org.joml.Matrix4f;
import org.jspecify.annotations.Nullable;

public class RW {
   private static final Identifier r;
   private static final List<CNT> R;
   private static @Nullable Player k;
   private static @Nullable ItemDisplayContext W;
   private static @Nullable Ki p;
   private static final BK w;
   private static final long a = odd.fu(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[56];
   private static final String[] c = new String[56];

   public static void v(@Nullable Player var0) {
      k = var0;
   }

   public static void o(@Nullable ItemDisplayContext var0) {
      W = var0;
   }

   public static void k() {
      W = null;
   }

   public static void l(ShieldModel param0, PoseStack param1, SubmitNodeCollector param2, int param3, int param4, U0 param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/RW.a J
      // 03: ldc2_w 20468706199428
      // 06: lxor
      // 07: lstore 6
      // 09: lload 6
      // 0b: dup2
      // 0c: ldc2_w 23921117116064
      // 0f: lxor
      // 10: lstore 8
      // 12: pop2
      // 13: ldc2_w -8206081722489946630
      // 16: lload 6
      // 18: invokedynamic w (JJ)Z bsm=a/RW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: istore 10
      // 1f: ldc2_w -8206582590838217397
      // 22: lload 6
      // 24: invokedynamic w (JJ)Z bsm=a/RW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: ifeq 38
      // 2c: return
      // 2d: ldc2_w -8207417996660911296
      // 30: lload 6
      // 32: invokedynamic w (Ljava/lang/Object;JJ)La/Pl; bsm=a/RW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: lload 8
      // 3a: bipush 1
      // 3b: anewarray 4
      // 3e: dup_x2
      // 3f: dup_x2
      // 40: pop
      // 41: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 44: bipush 0
      // 45: swap
      // 46: aastore
      // 47: ldc2_w -8206182827217552042
      // 4a: lload 6
      // 4c: invokedynamic w (Ljava/lang/Object;JJ)Lnet/minecraft/world/entity/player/Player; bsm=a/RW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: astore 11
      // 53: iload 10
      // 55: aload 5
      // 57: aload 11
      // 59: ldc2_w -8205793689661082206
      // 5c: lload 6
      // 5e: invokedynamic w (Ljava/lang/Object;JJ)La/CEs; bsm=a/RW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: ldc2_w -8207502901870554006
      // 66: lload 6
      // 68: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/od; bsm=a/RW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: astore 12
      // 6f: ifeq b3
      // 72: aload 12
      // 74: ldc2_w -8207565249250214846
      // 77: lload 6
      // 79: invokedynamic õ (Ljava/lang/Object;JJ)Z bsm=a/RW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: ifeq 9b
      // 81: goto 8f
      // 84: ldc2_w -8207417996660911296
      // 87: lload 6
      // 89: invokedynamic w (Ljava/lang/Object;JJ)La/Pl; bsm=a/RW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: athrow
      // 8f: return
      // 90: ldc2_w -8207417996660911296
      // 93: lload 6
      // 95: invokedynamic w (Ljava/lang/Object;JJ)La/Pl; bsm=a/RW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: athrow
      // 9b: aload 2
      // 9c: aload 1
      // 9d: getstatic a/RW.r Lnet/minecraft/resources/Identifier;
      // a0: invokestatic net/minecraft/client/renderer/rendertype/RenderTypes.entityTranslucent (Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/rendertype/RenderType;
      // a3: aload 0
      // a4: iload 3
      // a5: iload 4
      // a7: aload 12
      // a9: invokedynamic render (Lnet/minecraft/client/model/object/equipment/ShieldModel;IILa/od;)Lnet/minecraft/client/renderer/SubmitNodeCollector$CustomGeometryRenderer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Lcom/mojang/blaze3d/vertex/PoseStack$Pose;Lcom/mojang/blaze3d/vertex/VertexConsumer;)V, a/RW.lambda$submit$0 (Lnet/minecraft/client/model/object/equipment/ShieldModel;IILa/od;Lcom/mojang/blaze3d/vertex/PoseStack$Pose;Lcom/mojang/blaze3d/vertex/VertexConsumer;)V, (Lcom/mojang/blaze3d/vertex/PoseStack$Pose;Lcom/mojang/blaze3d/vertex/VertexConsumer;)V ]
      // ae: invokeinterface net/minecraft/client/renderer/SubmitNodeCollector.submitCustomGeometry (Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;Lnet/minecraft/client/renderer/SubmitNodeCollector$CustomGeometryRenderer;)V 4
      // b3: return
      // try (14 -> 19): 19 a/Pl
      // try (47 -> 53): 54 a/Pl
      // try (48 -> 59): 59 a/Pl
   }

   public static void F() {
      long var0 = a ^ 9301597326508L;
      long var2 = var0 ^ 104615880889327L;
      boolean var4 = a<"w">(4987242694573618898L, var0);

      try {
         if (R.isEmpty()) {
            return;
         }
      } catch (Pl var8) {
         throw a<"w">(var8, 4985905046130595944L, var0);
      }

      ArrayList var5 = new ArrayList<>(R);
      R.clear();

      for (CNT var7 : var5) {
         a<"w">(a<"õ">(w, (Runnable)() -> {
            var2 = a ^ var2;
            long var3 = var2 ^ 83086962660565L;
            ShieldModel var10000 = a<"õ">(var7, -6968287671936499301L, var2);
            PoseStack var10001 = a<"õ">(var7, -6969068402793747731L, var2);
            Matrix4f var10002 = a<"õ">(var7, -6967465682770312894L, var2);
            int var10003 = a<"õ">(var7, -6967512628128900401L, var2);
            Object[] var10007 = new Object[]{null, null, null, null, null, a<"õ">(var7, -6968937246002796068L, var2)};
            var10007[4] = var3;
            var10007[3] = var10003;
            var10007[2] = var10002;
            var10007[1] = var10001;
            var10007[0] = var10000;
            a<"w">(var10007, -6968509096427202148L, var2);
         }, true, 4987734950963006282L, var0), a<"w">(a<"õ">(var7, 4986657664136600825L, var0), 0.0F, 4986755723553566871L, var0), 4985968146136102648L, var0);
         if (!var4) {
            break;
         }
      }
   }

   public static void X() {
      R.clear();
   }

   private static @Nullable Player K(Object[] param0) {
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
      // 0c: getstatic a/RW.a J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: ldc2_w 8155868561570579147
      // 15: lload 1
      // 16: invokedynamic w (JJ)Z bsm=a/RW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: istore 3
      // 1c: ldc2_w 8154165181372052560
      // 1f: lload 1
      // 20: invokedynamic Å (JJ)Lnet/minecraft/client/Minecraft; bsm=a/RW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 28: ifnonnull 37
      // 2b: aconst_null
      // 2c: areturn
      // 2d: ldc2_w 8153828461983116401
      // 30: lload 1
      // 31: invokedynamic w (Ljava/lang/Object;JJ)La/Pl; bsm=a/RW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: getstatic a/RW.W Lnet/minecraft/world/item/ItemDisplayContext;
      // 3a: astore 4
      // 3c: aload 4
      // 3e: lload 1
      // 3f: lconst_0
      // 40: lcmp
      // 41: ifle 68
      // 44: iload 3
      // 45: ifeq 68
      // 48: ifnonnull 66
      // 4b: goto 58
      // 4e: ldc2_w 8153828461983116401
      // 51: lload 1
      // 52: invokedynamic w (Ljava/lang/Object;JJ)La/Pl; bsm=a/RW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: getstatic a/RW.k Lnet/minecraft/world/entity/player/Player;
      // 5b: areturn
      // 5c: ldc2_w 8153828461983116401
      // 5f: lload 1
      // 60: invokedynamic w (Ljava/lang/Object;JJ)La/Pl; bsm=a/RW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: aload 4
      // 68: iload 3
      // 69: ifeq 8e
      // 6c: invokevirtual net/minecraft/world/item/ItemDisplayContext.firstPerson ()Z
      // 6f: ifne 94
      // 72: goto 7f
      // 75: ldc2_w 8153828461983116401
      // 78: lload 1
      // 79: invokedynamic w (Ljava/lang/Object;JJ)La/Pl; bsm=a/RW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: athrow
      // 7f: aload 4
      // 81: goto 8e
      // 84: ldc2_w 8153828461983116401
      // 87: lload 1
      // 88: invokedynamic w (Ljava/lang/Object;JJ)La/Pl; bsm=a/RW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: athrow
      // 8e: getstatic net/minecraft/world/item/ItemDisplayContext.GUI Lnet/minecraft/world/item/ItemDisplayContext;
      // 91: if_acmpne ab
      // 94: ldc2_w 8154165181372052560
      // 97: lload 1
      // 98: invokedynamic Å (JJ)Lnet/minecraft/client/Minecraft; bsm=a/RW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // a0: areturn
      // a1: ldc2_w 8153828461983116401
      // a4: lload 1
      // a5: invokedynamic w (Ljava/lang/Object;JJ)La/Pl; bsm=a/RW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: athrow
      // ab: getstatic a/RW.k Lnet/minecraft/world/entity/player/Player;
      // ae: areturn
      // try (16 -> 23): 23 a/Pl
      // try (29 -> 37): 38 a/Pl
      // try (36 -> 44): 44 a/Pl
      // try (49 -> 53): 54 a/Pl
      // try (51 -> 59): 60 a/Pl
      // try (64 -> 71): 71 a/Pl
   }

   private static void L(Object[] var0) {
      PoseStack var7 = (PoseStack)var0[1];
      long var1 = (Long)var0[4];
      var1 = a ^ var1;
      long var8 = var1 ^ 134889819435031L;
      Ki var10 = a<"w">(new Object[]{var8}, 4759639772081825205L, var1);
      RenderSystem.getModelViewStack().pushMatrix().identity().mul((Matrix4f)var0[2]);
      var7.pushPose();

      try {
         a<"õ">(
            var10,
            (ShieldModel)var0[0],
            var7,
            RenderTypes.entityTranslucent(r),
            (Integer)var0[3],
            (Integer)var0[5],
            a<"õ">(a<"Å">(4760120329712713259L, var1), 4759275585306850183L, var1),
            4759375435566578662L,
            var1
         );
      } finally {
         try {
            a<"õ">(var10, 4759124333706806827L, var1);
         } finally {
            var7.popPose();
            RenderSystem.getModelViewStack().popMatrix();
         }
      }
   }

   private static Ki X(Object[] param0) {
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
      // 0c: getstatic a/RW.a J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: ldc2_w -321700430021515114
      // 15: lload 1
      // 16: invokedynamic w (JJ)Z bsm=a/RW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: istore 3
      // 1c: getstatic a/RW.p La/Ki;
      // 1f: iload 3
      // 20: ifne 4d
      // 23: ifnonnull 4a
      // 26: goto 33
      // 29: ldc2_w -320504366352849196
      // 2c: lload 1
      // 2d: invokedynamic w (Ljava/lang/Object;JJ)La/Pl; bsm=a/RW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: new a/Ki
      // 36: dup
      // 37: invokespecial a/Ki.<init> ()V
      // 3a: putstatic a/RW.p La/Ki;
      // 3d: goto 4a
      // 40: ldc2_w -320504366352849196
      // 43: lload 1
      // 44: invokedynamic w (Ljava/lang/Object;JJ)La/Pl; bsm=a/RW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: getstatic a/RW.p La/Ki;
      // 4d: areturn
      // try (16 -> 20): 21 a/Pl
      // try (19 -> 29): 30 a/Pl
   }

   static {
      long var4 = a ^ 69990821424162L;
      a();
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var4 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var4 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var3 = var1.doFinal(
         "\u0084\u000ePK6\u0019õ\u0002íç^]\u00101ºs\u0080L\u0081PµÛÿ_|\u009e£\u0089µ\u0089\u0002\u0080âv\n\u0081\u0092\u0016\bCG[[hgô£Ý\u0015e\u0093\u00168±çÛ"
            .getBytes("ISO-8859-1")
      );
      String var6 = a(var3).intern();
      byte var10001 = -1;
      String var0 = var6;
      r = Identifier.withDefaultNamespace(var0);
      R = new ArrayList<>();
      w = new BK();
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

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      }

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 62;
         case 1 -> 11;
         case 2 -> 16;
         case 3 -> 23;
         case 4 -> 5;
         case 5 -> 40;
         case 6 -> 27;
         case 7 -> 2;
         case 8 -> 13;
         case 9 -> 54;
         case 10 -> 42;
         case 11 -> 20;
         case 12 -> 36;
         case 13 -> 58;
         case 14 -> 50;
         case 15 -> 52;
         case 16 -> 51;
         case 17 -> 26;
         case 18 -> 47;
         case 19 -> 15;
         case 20 -> 31;
         case 21 -> 4;
         case 22 -> 8;
         case 23 -> 57;
         case 24 -> 29;
         case 25 -> 35;
         case 26 -> 0;
         case 27 -> 21;
         case 28 -> 39;
         case 29 -> 38;
         case 30 -> 24;
         case 31 -> 34;
         case 32 -> 55;
         case 33 -> 63;
         case 34 -> 28;
         case 35 -> 9;
         case 36 -> 37;
         case 37 -> 3;
         case 38 -> 44;
         case 39 -> 32;
         case 40 -> 30;
         case 41 -> 41;
         case 42 -> 18;
         case 43 -> 19;
         case 44 -> 7;
         case 45 -> 25;
         case 46 -> 60;
         case 47 -> 53;
         case 48 -> 10;
         case 49 -> 14;
         case 50 -> 43;
         case 51 -> 46;
         case 52 -> 17;
         case 53 -> 59;
         case 54 -> 12;
         case 55 -> 49;
         case 56 -> 48;
         case 57 -> 1;
         case 58 -> 61;
         case 59 -> 33;
         case 60 -> 6;
         case 61 -> 45;
         case 62 -> 56;
         default -> 22;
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

      c[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      b[0] = "VWt&\\";
      b[1] = "\u000e8]=Tg\u000e8JaXh\u0014sJ\u007fPk\u000e)\u0007~Vj\u00051\u0007|[d\u0005>]=\\\u007f\u00154Y~\\`\u0014sz{Pk\f9d|]k\f";
      b[2] = ":\u0016W#";
      b[3] = "\u0014T`W\u007fbatkXn-\u0000z`Sjwt";
      b[4] = void.class;
      c[4] = "java/lang/Void";
      b[5] = int.class;
      c[5] = "java/lang/Integer";
      b[6] = "\ntaG-k\u0003zb\u000enf\u0005zv\fs`Gmi\u001b4a\u00115\\\u00063a:om\n+";
      b[7] = ":g7\f\u0004k8y~o\u000fp'|(\u0016\b";
      b[8] = ",p\u0001,";
      b[9] = boolean.class;
      c[9] = "java/lang/Boolean";
      b[10] = "\u001aVon";
      b[11] = "~\u007fZ~";
      b[12] = "}K=+6!}K*w:.g\u0000*i2-}ZgH2&vM;d=<";
      b[13] = "{f\u0012<Ur\u000eF\u00193D=oH\u00128@g\u001b";
      b[14] = "DOA&q\u007fDOVz}p^\u0004BgnzN\u0004Pfh\u007f^S\u001bxpwSOG&LzKSPz";
      b[15] = "y\u0018\u001ex";
      b[16] = "}\u0012o\r";
      b[17] = "\u0017\u0003>bz";
      b[18] = "\u001f\u0010ym";
      b[19] = "en,$";
      b[20] = "{o\u000b\u0002";
      b[21] = float.class;
      c[21] = "java/lang/Float";
      b[22] = "#mq&";
      b[23] = "$\n\n%O\u0014/\u0005\u001bj3\r \u0005\u001d&\r\u001d";
      b[24] = "OCtF";
      b[25] = "\u0004bP|";
      b[26] = "s3\u0017\u000b";
      b[27] = "y\u0000lbCZ\f gmR\u0015m.lfVO\u0019";
      b[28] = "X\u0015pT";
      b[29] = "\u0014Ma_DJ\u0014Mv\u0003HE\u000e\u0006v\u001d@F\u0014\\;\u001cFG\u001fD;<FG\u001fD";
      b[30] = "c\u00011P,]c\u0001&\f RyJ&\u0012(Qc\u0010k\f$Zi\u00017\u001b3\u001a\u007f\u0001+\u001a$Fy\u001d5\u001bofh\n!\u001b3`t\u0014 ";
      b[31] = "]2l\u0012i}V=}]\bs]6y\u0007";
      b[32] = "b<\u0013?M\u0002lc\u0015c2:\u000e5\u001c1V\u0019j;C7\n";
      b[33] = "46\u0010_OFk?\u0015Pw&\tq\u001bW\u000f\u0013c?\u0002P\u000fx";
      b[34] = "_,[U,J\u0016?Y_Nhf/_^ \u0012\f&PR4+\u000f}UJrRW,I\u000eN";
      b[35] = "\u000b\u000b\u0017L\u001ft\u000e\u0016\u0013']#e\u001a_KVtZ\u0017KG/";
      b[36] = "jd`Z<xib?MN\u0002\u00037sV6-iyjQ6F";
      b[37] = "9Sc\"(\u0017<NgIV\u0010WS<#|V3]c% )";
      b[38] = "\f+\u0005v\u001e/E8\u0007||\n5(\u0001}\u0012w_!\u000eq\u0006N\u000eu\u0000)\u001a6[0\u0017-|";
      b[39] = "\u001f\u0011(#N\u0015\tFp%5=rD-0Q\u000b\u0016Jr6\rt\u001c\u00120%\f\u0013\u0000\u0019%>5\u0019KH1!T\u000f\u001c\u00107Z";
      b[40] = "3\u0005\"Oe96\u0018&$>L]R|Hh|&\u0006w\u001bo\u0007";
      b[41] = "K\u001d8\u0000!yL\te\u001b]^!\u00184\u0006$!X@e\u001a`\u001dK\u000fa\u000e<g\u0010\nb\n]";
      b[42] = "\u0018\u0001\u001f\u001f`\u001bJ]JT\u001d\tv\u000bH\fe\u0019\u000b_B\u0014gxH\u0014\u0019\u001dv\u0012\u0006\r\u001e\u001d\u001d\u0018\u001cTB\u0005,\u001d\u0014\u000f\u001ee";
      b[43] = "^Vk?}\u0013\u0017Ei5\u001f\"gUo4qK\r\\`8er\u0005Yz\"\"C\f\u000ba;\u001f";
      b[44] = "CW`i;\u0005M\bf5D\u0004/\tnay\u001aT]e2~a";
      b[45] = "Ps\u0007Xp~\u000fz\u0002WH-m4\fP0+\u0007z\u0015W0@";
      b[46] = "#;\u001b?\\\u0011&&\u001fT+\u0012Mk[%VIrj\u00113\u0013/";
      b[47] = "=I\u001c\u0018\u0003\u001d4\u001b\u0007\u0001>W_DS\u001cCQ;\u0017]\bO,c]\u0013YX\u0013b\u0017\u0005\u001c>HbN\u0010\\TC-_\u001fc\u0005H3\u001a\u0019\u0018QC`\u001dbXZ@b\\\u0019\fQ\u0013e'Y\u0007R\u0011$\\\r\f\u0001\u0016_\u001c]\t\u0007J'I\u0018\u001e\u0003,";
      b[48] = "_G~7|X\u0016T|=\u001ePf\u0019}oyT\u0003]q-f9YJ/6s\\\u001dFm)\u001e";
      b[49] = "+|!_l%.b3M\t9@u1T`%:.4WdD,z%Uv \"%#\t\t";
      b[50] = "o(}y0\u0010fzf`\rN\r}<h4Gu(y\u007f0!";
      b[51] = "\u00065!j_>\u0017bht'Bf9l-Zy\td3.N\u0005\u000ba0k\\d\u001d6hm'>Y2it_k\u001c%m\u0012";
      b[52] = "[W\u0012Sal^J\u00168:\u001b5\u0000LTl)NTG\u0007kR";
      b[53] = "!N\u001fe\rop\u0016\u001bp}/\u001e\u001b\u001cl\u001fnyA\u0019(\u0016";
      b[54] = "\\\b\u0010\u0010?WRW\u0016L@\u007f0S\n\u001f8XZ\u001d\u0013\u001883";
      b[55] = "J\u0012fJ\nAO\u000fb!w\u001c$Cf\u001a\u0007OD\u000e\"F\u0007\u007f";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, RW.class.getClassLoader());
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            b[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  b[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(2246820777099209L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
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
            b[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(2246820777099209L, 0L);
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
                  b[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(2246820777099209L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 206 && var8 != 228 && var8 != 197 && var8 != 'W') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 245) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'w') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 206) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 228) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 197) {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/RW" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
