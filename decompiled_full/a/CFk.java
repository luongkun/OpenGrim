package a;

import com.mojang.blaze3d.ProjectionType;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.Lighting.Entry;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.gui.Font.DisplayMode;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.Projection;
import net.minecraft.client.renderer.ProjectionMatrixBuffer;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix3x2fc;
import org.joml.Matrix4f;
import org.joml.Quaternionf;

public class CFk {
   private static final float J = 20.0F;
   private static Ki A;
   private static final o7 X;
   private static final Projection g;
   private static final ProjectionMatrixBuffer V;
   private static final long a = odd.au(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] c = new Object[7];
   private static final String[] d = new String[7];

   public static void k(Matrix3x2fc var0, PlayerModel var1, Identifier var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      long var10 = a ^ 64932670405218L;
      long var10001 = var10 ^ 42344252322238L;
      int var12 = (int)((var10 ^ 42344252322238L) >>> 48);
      int var13 = (int)((var10 ^ 42344252322238L) << 16 >>> 48);
      int var14 = (int)(var10001 << 32 >>> 32);
      long var15 = var10 ^ 106796807116264L;
      Entry var10006 = Entry.PLAYER_SKIN;
      Object[] var10009 = new Object[]{null, null, null, null, null, var9, var10006, (Consumer<S_>)var9x -> {
         long var10x = ((long)var0x << 48 | (long)var3x << 48 >>> 16 | (long)var14 << 32 >>> 32) ^ a;
         long var12x = var10x ^ 33551091110611L;
         Ki var10000 = var9x.JF();
         float var10003 = var9x.M2() / 2.0F;
         float var10004 = (var9 + 20.0F) * var9x.Mb();
         float var10005 = var3 * var9x.Mb();
         Object[] var10010 = new Object[]{null, null, null, null, null, null, null, null, var5};
         var10010[7] = var12x;
         var10010[6] = var4;
         var10010[5] = var10005;
         var10010[4] = var10004;
         var10010[3] = var10003;
         var10010[2] = var2;
         var10010[1] = var1;
         var10010[0] = var10000;
         q(var10010);
      }};
      var10009[4] = var8;
      var10009[3] = var15;
      var10009[2] = var7;
      var10009[1] = var6;
      var10009[0] = var0;
      X(var10009);
   }

   public static void y(RenderTarget var0, List<Mz> var1, float var2, float var3) {
      long var4 = a ^ 97334450478434L;
      long var6 = var4 ^ 88937185974164L;
      long var8 = var4 ^ 138819332543011L;
      g.setupOrtho(-1000.0F, 1000.0F, var0.width, var0.height, true);
      GpuTextureView var10000 = var0.getColorTextureView();
      GpuTextureView var10001 = var0.getDepthTextureView();
      GpuBufferSlice var10002 = V.getBuffer(g);
      Entry var10004 = Entry.ENTITY_IN_UI;
      C(new Object[]{var10000, var10001, var10002, var6, var10004, (Consumer<Ki>)var5 -> {
         var8 = a ^ var8;
         int[] var10000x = a<"ô">(5710732855301912565L, var8);
         Iterator var7 = var1.iterator();
         int[] var6x = var10000x;

         while (var7.hasNext()) {
            Mz var8x = (Mz)var7.next();
            PoseStack var9 = new PoseStack();
            var9.scale(var2, var2, 1.0F);
            var9.translate(var8x.kM(), var8x.kl(), 0.0F);
            var9.scale(var3, var3, 1.0F);
            var5.u().submitText(var9, 0.0F, 0.0F, CPv.n(var8x.kR()).getVisualOrderText(), var8x.gI(), DisplayMode.NORMAL, (int)b, var8x.IN().m(), 0, 0);
            if (var6x != null) {
               break;
            }
         }
      }});
   }

   private static void q(Object[] var0) {
      long var9 = (Long)var0[7];
      PlayerModel var8 = (PlayerModel)var0[1];
      float var2 = (Float)var0[5];
      var9 = a ^ var9;
      PoseStack var11 = new PoseStack();
      var11.translate((Float)var0[3], (Float)var0[4], 0.0F);
      var11.scale(var2, var2, var2);
      var11.translate(0.0F, -0.0625F, 0.0F);
      var11.last().pose().rotateAround(Axis.XP.rotationDegrees((Float)var0[6]), 0.0F, -1.0625F, 0.0F);
      var11.mulPose(Axis.YP.rotationDegrees((Float)var0[8]));
      var11.mulPose(new Matrix4f().scaling(1.0F, 1.0F, -1.0F));
      var11.translate(0.0F, -1.5F, 0.0F);
      jm var12 = jm.I();
      RenderType var13 = var12.n(var8.renderType((Identifier)var0[2]));
      ((Ki)var0[0]).s(var8, var11, var13, (int)b, OverlayTexture.NO_OVERLAY, var12.Y());
   }

   static void m(Object[] var0) {
      float var11 = (Float)var0[6];
      Quaternionf var5 = (Quaternionf)var0[4];
      float var7 = (Float)var0[8];
      float var1 = (Float)var0[10];
      Quaternionf var2 = (Quaternionf)var0[5];
      float var4 = (Float)var0[9];
      Matrix3x2fc var6 = (Matrix3x2fc)var0[0];
      EntityRenderState var12 = (EntityRenderState)var0[1];
      float var8 = (Float)var0[2];
      Vec3 var3 = (Vec3)var0[3];
      long var9 = (Long)var0[7];
      var9 = a ^ var9;
      long var10001 = var9 ^ 43246440420863L;
      int var13 = (int)((var9 ^ 43246440420863L) >>> 32);
      int var14 = (int)((var9 ^ 43246440420863L) << 32 >>> 48);
      int var15 = (int)(var10001 << 48 >>> 48);
      long var16 = var9 ^ 43471506993534L;
      Entry var10006 = Entry.ENTITY_IN_UI;
      Object[] var10009 = new Object[]{null, null, null, null, null, var1, var10006, (Consumer<S_>)var8x -> {
         long var9x = ((long)var13 << 32 | (long)var2x << 48 >>> 32 | (long)var15 << 48 >>> 48) ^ a;
         var12.lightCoords = (int)b;
         PoseStack var11x = new PoseStack();
         var11x.translate(var8x.M2() / 2.0F, var8x.MD() / 2.0F, 0.0F);
         float var12x = var8 * var8x.Mb();
         var11x.scale(var12x, var12x, -var12x);
         var11x.translate(var3);
         var11x.mulPose(var5);
         var11x.mulPose(Axis.ZP.rotationDegrees(180.0F));
         CameraRenderState var13x = new CameraRenderState();

         try {
            if (var2 != null) {
               var13x.orientation = var2.conjugate(new Quaternionf()).rotateY((float) Math.PI);
            }
         } catch (Pl var16x) {
            throw a<"ô">(var16x, -3816179123485396231L, var9x);
         }

         EntityRenderDispatcher var14x = V3.p.getEntityRenderDispatcher();
         CJo var15x = new CJo(var8x.JF().u(), jm.I());
         var14x.submit(var12, var13x, 0.0, 0.0, 0.0, var11x, var15x);
         GE.b.b(var12, 0.0, 0.0, 0.0, var11x, var15x);
      }};
      var10009[4] = var4;
      var10009[3] = var16;
      var10009[2] = var7;
      var10009[1] = var11;
      var10009[0] = var6;
      X(var10009);
   }

   private static void X(Object[] var0) {
      Consumer var5 = (Consumer)var0[7];
      float var6 = (Float)var0[5];
      Entry var8 = (Entry)var0[6];
      long var2 = (Long)var0[3];
      float var7 = (Float)var0[4];
      float var9 = (Float)var0[1];
      float var1 = (Float)var0[2];
      var2 = a ^ var2;
      long var10 = var2 ^ 14696338198316L;
      long var12 = var2 ^ 55453224608515L;
      int var14 = Math.max(1, V3.p.getWindow().getGuiScale());
      float var15 = var7 + 40.0F;
      float var16 = var6 + 40.0F;
      int var17 = Math.max(1, (int)Math.ceil(var15 * var14));
      int var18 = Math.max(1, (int)Math.ceil(var16 * var14));
      o7 var10000 = X;
      Object[] var10005 = new Object[]{null, null, var12};
      var10005[1] = var18;
      var10005[0] = var17;
      var10000.L(var10005);
      C(
         new Object[]{
            X.K(new Object[0]),
            X.c(new Object[0]),
            X.L(new Object[0]).getBuffer(X.d(new Object[0])),
            var10,
            var8,
            (Consumer<Ki>)var4 -> var5.accept(new S_(var4, var17, var18, var14))
         }
      );
      sr.I(
         La.j(C02.c((Matrix3x2fc)var0[0])),
         La.a(X.A(new Object[0])),
         var9 - 20.0F,
         var1 - 20.0F,
         var15,
         var16,
         N8.K,
         0.0F,
         1.0F,
         X.G(new Object[]{var17}),
         X.A(new Object[]{var18}),
         od.T,
         1.5
      );
   }

   private static void C(Object[] var0) {
      long var1 = (Long)var0[3];
      Consumer var5 = (Consumer)var0[5];
      var1 = a ^ var1;
      long var8 = var1 ^ 76533670342358L;
      GpuTextureView var10 = RenderSystem.outputColorTextureOverride;
      GpuTextureView var11 = RenderSystem.outputDepthTextureOverride;
      GpuBufferSlice var12 = RenderSystem.getProjectionMatrixBuffer();
      ProjectionType var13 = RenderSystem.getProjectionType();
      Ki var14 = b(new Object[]{var8});

      try {
         RenderSystem.outputColorTextureOverride = (GpuTextureView)var0[0];
         RenderSystem.outputDepthTextureOverride = (GpuTextureView)var0[1];
         RenderSystem.setProjectionMatrix((GpuBufferSlice)var0[2], ProjectionType.ORTHOGRAPHIC);
         V3.p.gameRenderer.lighting().setupFor((Entry)var0[4]);
         CJB.R(() -> {
            try {
               var5.accept(var14);
            } finally {
               var14.g();
            }
         });
      } finally {
         V3.p.gameRenderer.lighting().setupFor(Entry.ITEMS_3D);
         RenderSystem.outputColorTextureOverride = var10;
         RenderSystem.outputDepthTextureOverride = var11;
         RenderSystem.setProjectionMatrix(var12, var13);
      }
   }

   public static void x() {
      X.close();
      V.close();
   }

   private static Ki b(Object[] param0) {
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
      // 0c: getstatic a/CFk.a J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: ldc2_w -3570882366902978876
      // 15: lload 1
      // 16: invokedynamic ô (JJ)[I bsm=a/CFk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 3
      // 1c: getstatic a/CFk.A La/Ki;
      // 1f: aload 3
      // 20: ifnonnull 4d
      // 23: ifnonnull 4a
      // 26: goto 33
      // 29: ldc2_w -3570935227006568574
      // 2c: lload 1
      // 2d: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: new a/Ki
      // 36: dup
      // 37: invokespecial a/Ki.<init> ()V
      // 3a: putstatic a/CFk.A La/Ki;
      // 3d: goto 4a
      // 40: ldc2_w -3570935227006568574
      // 43: lload 1
      // 44: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: getstatic a/CFk.A La/Ki;
      // 4d: areturn
      // try (16 -> 20): 21 a/Pl
      // try (19 -> 29): 30 a/Pl
   }

   static {
      long var9 = a ^ 27133386327478L;
      long var11 = var9 ^ 90152343585199L;
      a();
      Cipher var6;
      Cipher var10000 = var6 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var7 = 1; var7 < 8; var7++) {
         var10003[var7] = (byte)(var9 << var7 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var8 = var6.doFinal("{ík°\rö¤U:ï®\u001dµ-Üê".getBytes("ISO-8859-1"));
      String var15 = a(var8).intern();
      byte var10001 = -1;
      String var5 = var15;
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -8879425699534307575L;
      byte[] var4 = var0.doFinal(
         new byte[]{
            (byte)(var2 >>> 56),
            (byte)(var2 >>> 48),
            (byte)(var2 >>> 40),
            (byte)(var2 >>> 32),
            (byte)(var2 >>> 24),
            (byte)(var2 >>> 16),
            (byte)(var2 >>> 8),
            (byte)var2
         }
      );
      long var17 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      var10001 = -1;
      b = var17;
      X = new o7(var11);
      g = new Projection();
      V = new ProjectionMatrixBuffer(var5);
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
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 29;
         case 1 -> 50;
         case 2 -> 45;
         case 3 -> 48;
         case 4 -> 7;
         case 5 -> 52;
         case 6 -> 36;
         case 7 -> 40;
         case 8 -> 10;
         case 9 -> 27;
         case 10 -> 24;
         case 11 -> 60;
         case 12 -> 62;
         case 13 -> 59;
         case 14 -> 42;
         case 15 -> 39;
         case 16 -> 11;
         case 17 -> 44;
         case 18 -> 30;
         case 19 -> 47;
         case 20 -> 46;
         case 21 -> 1;
         case 22 -> 15;
         case 23 -> 43;
         case 24 -> 4;
         case 25 -> 57;
         case 26 -> 3;
         case 27 -> 33;
         case 28 -> 37;
         case 29 -> 9;
         case 30 -> 21;
         case 31 -> 58;
         case 32 -> 38;
         case 33 -> 18;
         case 34 -> 63;
         case 35 -> 20;
         case 36 -> 5;
         case 37 -> 8;
         case 38 -> 22;
         case 39 -> 23;
         case 40 -> 13;
         case 41 -> 53;
         case 42 -> 6;
         case 43 -> 12;
         case 44 -> 51;
         case 45 -> 56;
         case 46 -> 2;
         case 47 -> 16;
         case 48 -> 54;
         case 49 -> 49;
         case 50 -> 17;
         case 51 -> 0;
         case 52 -> 28;
         case 53 -> 61;
         case 54 -> 35;
         case 55 -> 14;
         case 56 -> 26;
         case 57 -> 31;
         case 58 -> 55;
         case 59 -> 19;
         case 60 -> 34;
         case 61 -> 41;
         case 62 -> 32;
         default -> 25;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      c[0] = ";;?eu";
      c[1] = "-D&[";
      c[2] = "FpO?";
      c[3] = "3\u001f";
      c[4] = "^V[/O\u0010UYJ`.\u001e^RN:";
      c[5] = "0\\q\u0010=e/T#v3Y \u000fy\tb(bBlv$e5L*\u0007f( 3";
      c[6] = "R7~?S\u0013\u0012q=qikh5pq\u000b\\R`9u\u0003,";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, CFk.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(298132936034476L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(298132936034476L, 0L);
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
                  c[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(298132936034476L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 209 && var8 != 't' && var8 != 212 && var8 != 'c') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'V') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 244) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 209) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 't') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 212) {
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
         throw new RuntimeException("a/CFk" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
