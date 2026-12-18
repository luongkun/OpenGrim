package a;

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
import java.util.AbstractMap.SimpleImmutableEntry;
import net.minecraft.client.Camera;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix3x2fc;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.jspecify.annotations.Nullable;

public class C02 {
   private static Matrix4f m = new Matrix4f();
   private static Matrix4f S = new Matrix4f();
   private static Matrix4f U = new Matrix4f();
   private static PoseStack v = new PoseStack();
   private static final long a = odd.yt(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   public static void b(Matrix4f var0, Matrix4f var1, PoseStack var2) {
      m = new Matrix4f(var0);
      S = new Matrix4f(var1);
      v = var2;
      U = new Matrix4f(var2.last().pose());
   }

   public static Matrix4f F() {
      return new Matrix4f(S);
   }

   public static PoseStack h() {
      return v;
   }

   public static Matrix4f M() {
      return new Matrix4f(S).mul(m).mul(U);
   }

   public static Matrix4f J(Matrix4f var0) {
      return var0.set(S).mul(m).mul(U);
   }

   public static Matrix4f S(Matrix3x2fc var0) {
      try {
         if (var0 == null) {
            return new Matrix4f();
         }
      } catch (Pl var1) {
         throw a(var1);
      }

      return new Matrix4f(var0.m00(), var0.m01(), 0.0F, 0.0F, var0.m10(), var0.m11(), 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, var0.m20(), var0.m21(), 0.0F, 1.0F);
   }

   public static PoseStack u(Matrix3x2fc var0) {
      PoseStack var1 = new PoseStack();
      var1.mulPose(S(var0));
      return var1;
   }

   public static Matrix3x2fStack c(@Nullable Matrix3x2fc var0) {
      Matrix3x2fStack var1 = new Matrix3x2fStack();

      try {
         if (var0 != null) {
            var1.set(var0);
         }

         return var1;
      } catch (Pl var2) {
         throw a(var2);
      }
   }

   public static PoseStack A(Vec3 var0) {
      PoseStack var1 = new PoseStack();
      Camera var2 = V3.p.gameRenderer.mainCamera();
      var1.mulPose(Axis.XP.rotationDegrees(var2.xRot()));
      var1.mulPose(Axis.YP.rotationDegrees(var2.yRot() + 180.0F));
      Vec3 var3 = var0.subtract(var2.position());
      var1.translate(var3);
      return var1;
   }

   public static PoseStack F(double var0, double var2, double var4) {
      return A(new Vec3(var0, var2, var4));
   }

   public static void W(PoseStack var0) {
      Camera var1 = V3.p.gameRenderer.mainCamera();
      var0.mulPose(var1.rotation());
   }

   public static void F(PoseStack var0, Vec3 var1) {
      Camera var2 = V3.p.gameRenderer.mainCamera();
      Vec3 var3 = var2.position();
      Vec3 var4 = var1.subtract(var3);
      var0.translate(var4);
   }

   public static void Z(PoseStack var0, double var1) {
      var0.translate(var1, var1, var1);
   }

   public static void O(PoseStack var0) {
      Camera var1 = V3.p.gameRenderer.mainCamera();
      var0.mulPose(Axis.YP.rotationDegrees(-var1.yRot()));
      var0.mulPose(Axis.XP.rotationDegrees(var1.xRot()));
   }

   public static void Q(PoseStack var0, float var1, float var2, float var3, float var4) {
      var0.translate(var1, var2, var3);
      var0.mulPose(Axis.ZP.rotationDegrees(var4));
      var0.translate(-var1, -var2, var3);
   }

   public static Vec2 P(Vec3 var0) {
      long var1 = a ^ 41304932056454L;
      long var3 = var1 ^ 59972400751660L;
      Camera var5 = V3.p.gameRenderer.mainCamera();
      Vec3 var6 = var5.position();
      float var7 = (float)(var0.x - var6.x);
      float var8 = (float)(var0.y - var6.y);
      float var9 = (float)(var0.z - var6.z);
      Vector4f var10 = new Vector4f(var7, var8, var9, 1.0F);
      var10.mul(U).mul(m).mul(S);
      return f(new Object[]{var3, var10, G6.y()});
   }

   static Vec2 f(Object[] var0) {
      long var2 = (Long)var0[0];
      nW var4 = (nW)var0[2];
      Vector4f var1 = (Vector4f)var0[1];
      var2 = a ^ var2;
      long var10001 = var2 ^ 95542469074352L;
      int var5 = (int)((var2 ^ 95542469074352L) >>> 48);
      int var6 = (int)((var2 ^ 95542469074352L) << 16 >>> 32);
      int var7 = (int)(var10001 << 48 >>> 48);

      try {
         char var10 = (char)var5;
         Object[] var10006 = new Object[]{null, null, null, null, Integer.valueOf((char)var7)};
         var10006[3] = var6;
         var10006[2] = var4;
         var10006[1] = Integer.valueOf(var10);
         var10006[0] = var1;
         if (!v(var10006)) {
            return null;
         }
      } catch (Pl var8) {
         throw a<"Ç">(var8, -2761940524153772788L, var2);
      }

      return new Vec2(var1.x, var1.y);
   }

   public static void a(Vector4f var0, QI var1) {
      long var2 = a ^ 128897572569040L;
      long var10001 = var2 ^ 33761816524374L;
      int var4 = (int)((var2 ^ 33761816524374L) >>> 48);
      int var5 = (int)((var2 ^ 33761816524374L) << 16 >>> 32);
      int var6 = (int)(var10001 << 48 >>> 48);

      try {
         nW var8 = G6.y();
         char var10003 = (char)var4;
         Object[] var10006 = new Object[]{null, null, null, null, Integer.valueOf((char)var6)};
         var10006[3] = var5;
         var10006[2] = var8;
         var10006[1] = Integer.valueOf(var10003);
         var10006[0] = var0;
         if (v(var10006)) {
            var1.Z(var0.x, var0.y);
         }
      } catch (Pl var7) {
         throw a<"Ç">(var7, 8236474503001296618L, var2);
      }
   }

   private static boolean v(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 3
      // 00b: dup
      // 00c: bipush 4
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 2
      // 015: dup
      // 016: bipush 3
      // 017: aaload
      // 018: checkcast java/lang/Integer
      // 01b: invokevirtual java/lang/Integer.intValue ()I
      // 01e: istore 5
      // 020: dup
      // 021: bipush 2
      // 022: aaload
      // 023: checkcast a/nW
      // 026: astore 1
      // 027: dup
      // 028: bipush 0
      // 029: aaload
      // 02a: checkcast org/joml/Vector4f
      // 02d: astore 4
      // 02f: pop
      // 030: iload 3
      // 031: i2l
      // 032: bipush 48
      // 034: lshl
      // 035: iload 5
      // 037: i2l
      // 038: bipush 32
      // 03a: lshl
      // 03b: bipush 16
      // 03d: lushr
      // 03e: lor
      // 03f: iload 2
      // 040: i2l
      // 041: bipush 48
      // 043: lshl
      // 044: bipush 48
      // 046: lushr
      // 047: lor
      // 048: getstatic a/C02.a J
      // 04b: lxor
      // 04c: lstore 6
      // 04e: ldc2_w -3925152205880878142
      // 051: lload 6
      // 053: invokedynamic Ç (JJ)Ljava/lang/String; bsm=a/C02.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: astore 8
      // 05a: aload 4
      // 05c: getfield org/joml/Vector4f.w F
      // 05f: invokestatic java/lang/Float.isFinite (F)Z
      // 062: aload 8
      // 064: ifnonnull 0b2
      // 067: ifeq 0a3
      // 06a: goto 078
      // 06d: ldc2_w -3924916556370938592
      // 070: lload 6
      // 072: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/C02.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: athrow
      // 078: aload 4
      // 07a: aload 8
      // 07c: ifnonnull 0bd
      // 07f: goto 08d
      // 082: ldc2_w -3924916556370938592
      // 085: lload 6
      // 087: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/C02.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: athrow
      // 08d: getfield org/joml/Vector4f.w F
      // 090: fconst_0
      // 091: fcmpg
      // 092: ifgt 0b3
      // 095: goto 0a3
      // 098: ldc2_w -3924916556370938592
      // 09b: lload 6
      // 09d: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/C02.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: athrow
      // 0a3: bipush 0
      // 0a4: goto 0b2
      // 0a7: ldc2_w -3924916556370938592
      // 0aa: lload 6
      // 0ac: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/C02.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: athrow
      // 0b2: ireturn
      // 0b3: aload 4
      // 0b5: aload 4
      // 0b7: getfield org/joml/Vector4f.w F
      // 0ba: invokevirtual org/joml/Vector4f.div (F)Lorg/joml/Vector4f;
      // 0bd: astore 9
      // 0bf: aload 9
      // 0c1: getfield org/joml/Vector4f.x F
      // 0c4: fconst_1
      // 0c5: fadd
      // 0c6: fconst_2
      // 0c7: fdiv
      // 0c8: aload 1
      // 0c9: invokevirtual a/nW.sY ()F
      // 0cc: fmul
      // 0cd: fstore 10
      // 0cf: fconst_1
      // 0d0: aload 9
      // 0d2: getfield org/joml/Vector4f.y F
      // 0d5: fsub
      // 0d6: fconst_2
      // 0d7: fdiv
      // 0d8: aload 1
      // 0d9: invokevirtual a/nW.s8 ()F
      // 0dc: fmul
      // 0dd: fstore 11
      // 0df: aload 4
      // 0e1: fload 10
      // 0e3: putfield org/joml/Vector4f.x F
      // 0e6: aload 4
      // 0e8: fload 11
      // 0ea: putfield org/joml/Vector4f.y F
      // 0ed: fload 10
      // 0ef: iload 5
      // 0f1: ifle 11d
      // 0f4: aload 8
      // 0f6: ifnonnull 11d
      // 0f9: invokestatic java/lang/Float.isFinite (F)Z
      // 0fc: ifeq 13a
      // 0ff: goto 10d
      // 102: ldc2_w -3924916556370938592
      // 105: lload 6
      // 107: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/C02.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: athrow
      // 10d: fload 11
      // 10f: goto 11d
      // 112: ldc2_w -3924916556370938592
      // 115: lload 6
      // 117: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/C02.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: athrow
      // 11d: invokestatic java/lang/Float.isFinite (F)Z
      // 120: aload 8
      // 122: ifnonnull 137
      // 125: ifeq 13a
      // 128: goto 136
      // 12b: ldc2_w -3924916556370938592
      // 12e: lload 6
      // 130: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/C02.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: athrow
      // 136: bipush 1
      // 137: goto 13b
      // 13a: bipush 0
      // 13b: ireturn
      // try (55 -> 61): 62 a/Pl
      // try (60 -> 69): 70 a/Pl
      // try (66 -> 78): 79 a/Pl
      // try (74 -> 84): 85 a/Pl
      // try (115 -> 128): 129 a/Pl
      // try (126 -> 134): 135 a/Pl
      // try (139 -> 143): 144 a/Pl
   }

   static {
      a();
   }

   private static Pl a(Pl var0) {
      return var0;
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
         case 0 -> 20;
         case 1 -> 29;
         case 2 -> 16;
         case 3 -> 13;
         case 4 -> 51;
         case 5 -> 21;
         case 6 -> 5;
         case 7 -> 55;
         case 8 -> 43;
         case 9 -> 41;
         case 10 -> 26;
         case 11 -> 53;
         case 12 -> 46;
         case 13 -> 34;
         case 14 -> 60;
         case 15 -> 56;
         case 16 -> 12;
         case 17 -> 50;
         case 18 -> 31;
         case 19 -> 32;
         case 20 -> 28;
         case 21 -> 2;
         case 22 -> 49;
         case 23 -> 37;
         case 24 -> 3;
         case 25 -> 59;
         case 26 -> 10;
         case 27 -> 11;
         case 28 -> 4;
         case 29 -> 58;
         case 30 -> 24;
         case 31 -> 8;
         case 32 -> 22;
         case 33 -> 54;
         case 34 -> 62;
         case 35 -> 57;
         case 36 -> 44;
         case 37 -> 7;
         case 38 -> 0;
         case 39 -> 1;
         case 40 -> 63;
         case 41 -> 17;
         case 42 -> 30;
         case 43 -> 19;
         case 44 -> 6;
         case 45 -> 36;
         case 46 -> 23;
         case 47 -> 61;
         case 48 -> 14;
         case 49 -> 45;
         case 50 -> 47;
         case 51 -> 38;
         case 52 -> 40;
         case 53 -> 9;
         case 54 -> 35;
         case 55 -> 33;
         case 56 -> 27;
         case 57 -> 18;
         case 58 -> 25;
         case 59 -> 48;
         case 60 -> 39;
         case 61 -> 52;
         case 62 -> 42;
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

      c[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      b[0] = "6\u0005T\u000bY";
      b[1] = "Aj<2";
      b[2] = "\u0001)\u0010\u0004";
      b[3] = "-H\u001f@\u0000z&G\u000e\u000f}b5@\u0007F";
      b[4] = "iN\u0016i3:bA\u0007&R4iJ\u0003|";
      b[5] = "]E+e\u0005e\u0019\u00105baagF,x\u000ef\t\u0015(w\u000f\u0001";
      b[6] = "s,\u001bP9Z,&\rk!e*,\u0000\u00043\u001cn4\u001b\u0010H\\z/\u0005\u00101\u0018b4\u0011k";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, C02.class.getClassLoader());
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
            var12 = b(286993198701939L, 0L);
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
            var23 = b(286993198701939L, 0L);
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
            var23 = b(286993198701939L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 214 && var8 != 'D' && var8 != 'A' && var8 != 240) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'F') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 199) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 214) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'D') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'A') {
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
         throw new RuntimeException("a/C02" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
