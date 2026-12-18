package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;

class Vh {
   private static final long a = odd.oo(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] c = new Object[7];
   private static final String[] d = new String[7];

   private Vh() {
   }

   public static AvatarRenderState C(AbstractClientPlayer var0, float var1) {
      AvatarRenderer var2 = V3.p.getEntityRenderDispatcher().getPlayerRenderer(var0);
      AvatarRenderState var3 = new AvatarRenderState();
      var2.extractRenderState(var0, var3, var1);
      return var3;
   }

   public static void M(AvatarRenderState param0, float param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Vh.a J
      // 03: ldc2_w 52506726179315
      // 06: lxor
      // 07: lstore 3
      // 08: aload 0
      // 09: aconst_null
      // 0a: putfield net/minecraft/client/renderer/entity/state/AvatarRenderState.nameTag Lnet/minecraft/network/chat/Component;
      // 0d: aload 0
      // 0e: fload 1
      // 0f: putfield net/minecraft/client/renderer/entity/state/AvatarRenderState.bodyRot F
      // 12: aload 0
      // 13: fconst_0
      // 14: putfield net/minecraft/client/renderer/entity/state/AvatarRenderState.yRot F
      // 17: aload 0
      // 18: fconst_0
      // 19: putfield net/minecraft/client/renderer/entity/state/AvatarRenderState.xRot F
      // 1c: aload 0
      // 1d: fconst_0
      // 1e: putfield net/minecraft/client/renderer/entity/state/AvatarRenderState.walkAnimationSpeed F
      // 21: ldc2_w -4867510591519559247
      // 24: lload 3
      // 25: invokedynamic $ (JJ)I bsm=a/Vh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: aload 0
      // 2b: fconst_0
      // 2c: putfield net/minecraft/client/renderer/entity/state/AvatarRenderState.walkAnimationPos F
      // 2f: istore 5
      // 31: aload 0
      // 32: fconst_0
      // 33: iload 5
      // 35: ifeq 8d
      // 38: putfield net/minecraft/client/renderer/entity/state/AvatarRenderState.swimAmount F
      // 3b: aload 0
      // 3c: bipush 0
      // 3d: putfield net/minecraft/client/renderer/entity/state/AvatarRenderState.isCrouching Z
      // 40: aload 0
      // 41: bipush 0
      // 42: putfield net/minecraft/client/renderer/entity/state/AvatarRenderState.isFallFlying Z
      // 45: aload 0
      // 46: bipush 0
      // 47: putfield net/minecraft/client/renderer/entity/state/AvatarRenderState.isVisuallySwimming Z
      // 4a: aload 0
      // 4b: bipush 0
      // 4c: putfield net/minecraft/client/renderer/entity/state/AvatarRenderState.isPassenger Z
      // 4f: aload 0
      // 50: fconst_0
      // 51: putfield net/minecraft/client/renderer/entity/state/AvatarRenderState.fallFlyingTimeInTicks F
      // 54: aload 0
      // 55: bipush 0
      // 56: putfield net/minecraft/client/renderer/entity/state/AvatarRenderState.shouldApplyFlyingYRot Z
      // 59: aload 0
      // 5a: fconst_0
      // 5b: putfield net/minecraft/client/renderer/entity/state/AvatarRenderState.flyingYRot F
      // 5e: aload 0
      // 5f: bipush 0
      // 60: putfield net/minecraft/client/renderer/entity/state/AvatarRenderState.isUpsideDown Z
      // 63: aload 0
      // 64: iload 2
      // 65: ifeq 90
      // 68: goto 75
      // 6b: ldc2_w -4867270422883375477
      // 6e: lload 3
      // 6f: invokedynamic $ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: athrow
      // 75: invokestatic java/lang/System.currentTimeMillis ()J
      // 78: getstatic a/Vh.b J
      // 7b: lrem
      // 7c: l2f
      // 7d: ldc 50.0
      // 7f: fdiv
      // 80: goto 8d
      // 83: ldc2_w -4867270422883375477
      // 86: lload 3
      // 87: invokedynamic $ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: athrow
      // 8d: goto 91
      // 90: fconst_0
      // 91: putfield net/minecraft/client/renderer/entity/state/AvatarRenderState.ageInTicks F
      // 94: return
      // try (26 -> 58): 59 a/Pl
      // try (30 -> 69): 70 a/Pl
   }

   static {
      a();
      long var0 = a ^ 32149931777329L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -202771459399355065L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)(var4 >>> 56),
            (byte)(var4 >>> 48),
            (byte)(var4 >>> 40),
            (byte)(var4 >>> 32),
            (byte)(var4 >>> 24),
            (byte)(var4 >>> 16),
            (byte)(var4 >>> 8),
            (byte)var4
         }
      );
      long var7 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var10001 = -1;
      b = var7;
   }

   private static Pl a(Pl var0) {
      return var0;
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
         case 0 -> 44;
         case 1 -> 1;
         case 2 -> 61;
         case 3 -> 15;
         case 4 -> 28;
         case 5 -> 50;
         case 6 -> 17;
         case 7 -> 54;
         case 8 -> 31;
         case 9 -> 58;
         case 10 -> 63;
         case 11 -> 55;
         case 12 -> 52;
         case 13 -> 8;
         case 14 -> 5;
         case 15 -> 62;
         case 16 -> 16;
         case 17 -> 20;
         case 18 -> 46;
         case 19 -> 2;
         case 20 -> 49;
         case 21 -> 37;
         case 22 -> 38;
         case 23 -> 10;
         case 24 -> 11;
         case 25 -> 18;
         case 26 -> 0;
         case 27 -> 29;
         case 28 -> 40;
         case 29 -> 48;
         case 30 -> 13;
         case 31 -> 7;
         case 32 -> 36;
         case 33 -> 34;
         case 34 -> 35;
         case 35 -> 60;
         case 36 -> 19;
         case 37 -> 14;
         case 38 -> 41;
         case 39 -> 51;
         case 40 -> 22;
         case 41 -> 32;
         case 42 -> 3;
         case 43 -> 45;
         case 44 -> 21;
         case 45 -> 23;
         case 46 -> 4;
         case 47 -> 57;
         case 48 -> 33;
         case 49 -> 26;
         case 50 -> 39;
         case 51 -> 24;
         case 52 -> 47;
         case 53 -> 9;
         case 54 -> 25;
         case 55 -> 56;
         case 56 -> 42;
         case 57 -> 59;
         case 58 -> 30;
         case 59 -> 27;
         case 60 -> 43;
         case 61 -> 6;
         case 62 -> 53;
         default -> 12;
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
      c[0] = "0r07";
      c[1] = int.class;
      d[1] = "java/lang/Integer";
      c[2] = "!Qy>";
      c[3] = "\u0014?-J";
      c[4] = "IU{\u000fI\u0000BZj@(\u000eIQn\u001a";
      c[5] = "xpCk0I,c\u0007UX9x.T0mA$t\\;\u0001";
      c[6] = "Epr\u0013M0\u00187yYt!|6)M\u001e6Bt$R\u0015HFl&H\nv\u0004a9Ct";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, Vh.class.getClassLoader());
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
            var12 = b(296405149121403L, 0L);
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
            var23 = b(296405149121403L, 0L);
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
            var23 = b(296405149121403L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'u' && var8 != 162 && var8 != 'b' && var8 != 163) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 222) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == '$') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'u') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 162) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'b') {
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
         throw new RuntimeException("a/Vh" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
