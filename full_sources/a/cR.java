package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import net.minecraft.world.entity.player.PlayerModelType;
import net.minecraft.world.entity.player.PlayerSkin;

public class cR {
   private static final lI<lT, PlayerModelType> p;
   private static final long a = odd.Yo(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   public static PlayerSkin J(Sl param0, PlayerSkin param1, UUID param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/cR.a J
      // 03: ldc2_w 56060457955503
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 364400808078424717
      // 0b: lload 3
      // 0c: invokedynamic ù (JJ)I bsm=a/cR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: dup
      // 13: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 16: pop
      // 17: astore 6
      // 19: istore 5
      // 1b: bipush 0
      // 1c: istore 7
      // 1e: aload 6
      // 20: iload 5
      // 22: ifeq dd
      // 25: iload 7
      // 27: invokedynamic typeSwitch (La/Sl;I)I bsm=java/lang/runtime/SwitchBootstraps.typeSwitch (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ a/of, a/CNm, a/vO ]
      // 2c: tableswitch 38 0 2 58 125 175
      // 48: ldc2_w 364324790756756740
      // 4b: lload 3
      // 4c: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/cR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: new java/lang/MatchException
      // 55: dup
      // 56: aconst_null
      // 57: aconst_null
      // 58: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 5b: athrow
      // 5c: ldc2_w 364324790756756740
      // 5f: lload 3
      // 60: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/cR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: aload 6
      // 68: checkcast a/of
      // 6b: astore 8
      // 6d: new net/minecraft/world/entity/player/PlayerSkin
      // 70: dup
      // 71: new net/minecraft/core/ClientAsset$ResourceTexture
      // 74: dup
      // 75: aload 8
      // 77: invokevirtual a/of.Wl ()La/D7;
      // 7a: invokestatic a/sU.X (La/D7;)Lnet/minecraft/resources/Identifier;
      // 7d: invokespecial net/minecraft/core/ClientAsset$ResourceTexture.<init> (Lnet/minecraft/resources/Identifier;)V
      // 80: aload 1
      // 81: invokevirtual net/minecraft/world/entity/player/PlayerSkin.cape ()Lnet/minecraft/core/ClientAsset$Texture;
      // 84: aload 1
      // 85: invokevirtual net/minecraft/world/entity/player/PlayerSkin.elytra ()Lnet/minecraft/core/ClientAsset$Texture;
      // 88: getstatic a/cR.p La/lI;
      // 8b: aload 8
      // 8d: invokevirtual a/of.Tk ()La/lT;
      // 90: bipush 1
      // 91: anewarray 4
      // 94: dup_x1
      // 95: swap
      // 96: bipush 0
      // 97: swap
      // 98: aastore
      // 99: invokevirtual a/lI.P ([Ljava/lang/Object;)Ljava/lang/Enum;
      // 9c: checkcast net/minecraft/world/entity/player/PlayerModelType
      // 9f: aload 1
      // a0: invokevirtual net/minecraft/world/entity/player/PlayerSkin.secure ()Z
      // a3: invokespecial net/minecraft/world/entity/player/PlayerSkin.<init> (Lnet/minecraft/core/ClientAsset$Texture;Lnet/minecraft/core/ClientAsset$Texture;Lnet/minecraft/core/ClientAsset$Texture;Lnet/minecraft/world/entity/player/PlayerModelType;Z)V
      // a6: goto e6
      // a9: aload 6
      // ab: checkcast a/CNm
      // ae: astore 9
      // b0: new net/minecraft/world/entity/player/PlayerSkin
      // b3: dup
      // b4: new net/minecraft/core/ClientAsset$DownloadedTexture
      // b7: dup
      // b8: aload 9
      // ba: invokevirtual a/CNm.E2 ()La/D7;
      // bd: invokestatic a/sU.X (La/D7;)Lnet/minecraft/resources/Identifier;
      // c0: aload 9
      // c2: invokevirtual a/CNm.LF ()Ljava/lang/String;
      // c5: invokespecial net/minecraft/core/ClientAsset$DownloadedTexture.<init> (Lnet/minecraft/resources/Identifier;Ljava/lang/String;)V
      // c8: aload 1
      // c9: invokevirtual net/minecraft/world/entity/player/PlayerSkin.cape ()Lnet/minecraft/core/ClientAsset$Texture;
      // cc: aload 1
      // cd: invokevirtual net/minecraft/world/entity/player/PlayerSkin.elytra ()Lnet/minecraft/core/ClientAsset$Texture;
      // d0: aload 1
      // d1: invokevirtual net/minecraft/world/entity/player/PlayerSkin.model ()Lnet/minecraft/world/entity/player/PlayerModelType;
      // d4: bipush 0
      // d5: invokespecial net/minecraft/world/entity/player/PlayerSkin.<init> (Lnet/minecraft/core/ClientAsset$Texture;Lnet/minecraft/core/ClientAsset$Texture;Lnet/minecraft/core/ClientAsset$Texture;Lnet/minecraft/world/entity/player/PlayerModelType;Z)V
      // d8: goto e6
      // db: aload 6
      // dd: checkcast a/vO
      // e0: astore 10
      // e2: aload 2
      // e3: invokestatic net/minecraft/client/resources/DefaultPlayerSkin.get (Ljava/util/UUID;)Lnet/minecraft/world/entity/player/PlayerSkin;
      // e6: areturn
      // try (15 -> 21): 21 java/lang/MatchException
      // try (18 -> 31): 31 java/lang/MatchException
   }

   static {
      long var0 = a ^ 73363253012788L;
      long var2 = var0 ^ 101158033320202L;
      a();
      p = new lI<>(var2, lT.class, PlayerModelType.class);
   }

   private static MatchException a(MatchException var0) {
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
         case 0 -> 10;
         case 1 -> 49;
         case 2 -> 39;
         case 3 -> 38;
         case 4 -> 12;
         case 5 -> 40;
         case 6 -> 22;
         case 7 -> 50;
         case 8 -> 1;
         case 9 -> 23;
         case 10 -> 42;
         case 11 -> 53;
         case 12 -> 58;
         case 13 -> 43;
         case 14 -> 18;
         case 15 -> 32;
         case 16 -> 34;
         case 17 -> 46;
         case 18 -> 5;
         case 19 -> 41;
         case 20 -> 29;
         case 21 -> 45;
         case 22 -> 26;
         case 23 -> 2;
         case 24 -> 51;
         case 25 -> 24;
         case 26 -> 44;
         case 27 -> 36;
         case 28 -> 11;
         case 29 -> 13;
         case 30 -> 8;
         case 31 -> 57;
         case 32 -> 0;
         case 33 -> 9;
         case 34 -> 25;
         case 35 -> 52;
         case 36 -> 31;
         case 37 -> 20;
         case 38 -> 47;
         case 39 -> 48;
         case 40 -> 55;
         case 41 -> 16;
         case 42 -> 56;
         case 43 -> 37;
         case 44 -> 61;
         case 45 -> 3;
         case 46 -> 21;
         case 47 -> 14;
         case 48 -> 62;
         case 49 -> 27;
         case 50 -> 17;
         case 51 -> 63;
         case 52 -> 30;
         case 53 -> 54;
         case 54 -> 59;
         case 55 -> 33;
         case 56 -> 35;
         case 57 -> 15;
         case 58 -> 6;
         case 59 -> 60;
         case 60 -> 4;
         case 61 -> 28;
         case 62 -> 19;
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

      c[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      b[0] = "V \u0010F";
      b[1] = "6:,ehr=5=*\u000b\u007f(82A>}9+.m)p";
      b[2] = "X\u0006?1";
      b[3] = int.class;
      c[3] = "java/lang/Integer";
      b[4] = "\u000f\u001c\u0006\u0013_A\u0004\u0013\u0017\\>O\u000f\u0018\u0013\u0006";
      b[5] = "K*Dwg4\fnS\u000fi\u000bOjCd>g\u000b-\u0010r\u00002J;E1lv\rhS\u000f";
      b[6] = "\u000f\tnN rG\u0013hKJ\u00146J7\t!sLOmC(M";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, cR.class.getClassLoader());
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
            var12 = b(312094616585155L, 0L);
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
            var23 = b(312094616585155L, 0L);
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
            var23 = b(312094616585155L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 's' && var8 != 242 && var8 != 206 && var8 != 'y') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'n') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 249) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 's') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 242) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 206) {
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
         throw new RuntimeException("a/cR" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
