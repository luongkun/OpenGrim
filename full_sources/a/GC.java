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
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.Nullable;

public class GC {
   private static final long a = odd.Sc(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[8];
   private static final String[] c = new String[8];

   public static @Nullable Identifier G(AbstractClientPlayer var0) {
      long var1 = a ^ 21845897704051L;
      long var3 = var1 ^ 135914536648093L;
      boolean var10000 = a<"à">(3509242506453667819L, var1);
      v var6 = Cr.y(su.K(var0));
      boolean var5 = var10000;
      Identifier var7 = E(var0, var6);

      label45: {
         try {
            if (var5) {
               return var7;
            }

            if (var7 == null) {
               break label45;
            }
         } catch (Pl var9) {
            throw a<"à">(var9, 3509388561907788642L, var1);
         }

         return var7;
      }

      try {
         if (X(var0)) {
            return x(new Object[]{var6, var3});
         }
      } catch (Pl var8) {
         throw a<"à">(var8, 3509388561907788642L, var1);
      }

      return null;
   }

   public static @Nullable Identifier E(AbstractClientPlayer param0, @Nullable v param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/GC.a J
      // 03: ldc2_w 121856586130424
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 7217823771670
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w 7005613507970658309
      // 14: lload 2
      // 15: invokedynamic à (JJ)Z bsm=a/GC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: istore 6
      // 1c: aload 0
      // 1d: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 20: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 23: if_acmpeq 32
      // 26: aconst_null
      // 27: areturn
      // 28: ldc2_w 7005533114318093033
      // 2b: lload 2
      // 2c: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/GC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: athrow
      // 32: ldc a/uo
      // 34: invokestatic a/_P.H (Ljava/lang/Class;)La/xC;
      // 37: checkcast a/uo
      // 3a: astore 7
      // 3c: aload 7
      // 3e: iload 6
      // 40: ifeq 55
      // 43: ifnull 95
      // 46: goto 53
      // 49: ldc2_w 7005533114318093033
      // 4c: lload 2
      // 4d: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/GC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: aload 7
      // 55: invokevirtual a/uo.L ()Z
      // 58: ifeq 95
      // 5b: aload 1
      // 5c: lload 4
      // 5e: bipush 2
      // 5f: anewarray 4
      // 62: dup_x2
      // 63: dup_x2
      // 64: pop
      // 65: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 68: bipush 1
      // 69: swap
      // 6a: aastore
      // 6b: dup_x1
      // 6c: swap
      // 6d: bipush 0
      // 6e: swap
      // 6f: aastore
      // 70: invokestatic a/GC.x ([Ljava/lang/Object;)Lnet/minecraft/resources/Identifier;
      // 73: iload 6
      // 75: ifeq a9
      // 78: goto 85
      // 7b: ldc2_w 7005533114318093033
      // 7e: lload 2
      // 7f: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/GC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: athrow
      // 85: ifnull a1
      // 88: goto 95
      // 8b: ldc2_w 7005533114318093033
      // 8e: lload 2
      // 8f: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/GC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: athrow
      // 95: aconst_null
      // 96: areturn
      // 97: ldc2_w 7005533114318093033
      // 9a: lload 2
      // 9b: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/GC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0: athrow
      // a1: aload 7
      // a3: invokevirtual a/uo.Z ()La/D7;
      // a6: invokestatic a/sU.X (La/D7;)Lnet/minecraft/resources/Identifier;
      // a9: areturn
      // try (14 -> 20): 20 a/Pl
      // try (28 -> 32): 33 a/Pl
      // try (38 -> 59): 60 a/Pl
      // try (40 -> 65): 66 a/Pl
      // try (64 -> 72): 72 a/Pl
   }

   public static boolean X(AbstractClientPlayer var0) {
      long var1 = a ^ 117042986011273L;
      boolean var3 = a<"à">(597057744020535057L, var1);

      try {
         if (var0 == V3.p.player) {
            return true;
         }
      } catch (Pl var7) {
         throw a<"à">(var7, 597188611933672344L, var1);
      }

      uo var4 = _P.H(uo.class);

      uo var10000;
      label38: {
         try {
            var10000 = var4;
            if (var3) {
               break label38;
            }

            if (var4 == null) {
               return false;
            }
         } catch (Pl var6) {
            throw a<"à">(var6, 597188611933672344L, var1);
         }

         var10000 = var4;
      }

      try {
         boolean var8 = var10000.L();
         if (var3) {
            return var8;
         }

         if (var8) {
            return true;
         }
      } catch (Pl var5) {
         throw a<"à">(var5, 597188611933672344L, var1);
      }

      return false;
   }

   public static boolean r() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/GC.a J
      // 03: ldc2_w 135293713070378
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w -294355045106678606
      // 0b: lload 0
      // 0c: invokedynamic à (JJ)Z bsm=a/GC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: ldc a/uo
      // 13: invokestatic a/_P.H (Ljava/lang/Class;)La/xC;
      // 16: checkcast a/uo
      // 19: astore 3
      // 1a: istore 2
      // 1b: aload 3
      // 1c: iload 2
      // 1d: ifne 31
      // 20: ifnull 7a
      // 23: goto 30
      // 26: ldc2_w -294226428292440005
      // 29: lload 0
      // 2a: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/GC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: aload 3
      // 31: iload 2
      // 32: ifne 5c
      // 35: invokevirtual a/uo.L ()Z
      // 38: ifeq 7a
      // 3b: goto 48
      // 3e: ldc2_w -294226428292440005
      // 41: lload 0
      // 42: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/GC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: aload 3
      // 49: invokevirtual a/uo.h ()La/AQ;
      // 4c: invokevirtual a/AQ.f ()Ljava/lang/Object;
      // 4f: goto 5c
      // 52: ldc2_w -294226428292440005
      // 55: lload 0
      // 56: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/GC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: checkcast java/lang/Boolean
      // 5f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 62: iload 2
      // 63: ifne 77
      // 66: ifeq 7a
      // 69: goto 76
      // 6c: ldc2_w -294226428292440005
      // 6f: lload 0
      // 70: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/GC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: athrow
      // 76: bipush 1
      // 77: goto 7b
      // 7a: bipush 0
      // 7b: ireturn
      // try (12 -> 16): 17 a/Pl
      // try (22 -> 26): 27 a/Pl
      // try (24 -> 34): 35 a/Pl
      // try (39 -> 44): 45 a/Pl
   }

   private static @Nullable Identifier x(Object @Nullable [] param0) {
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
      // 04: checkcast a/v
      // 07: astore 1
      // 08: dup
      // 09: bipush 1
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 2
      // 12: pop
      // 13: getstatic a/GC.a J
      // 16: lload 2
      // 17: lxor
      // 18: lstore 2
      // 19: ldc2_w -3463321350225174830
      // 1c: lload 2
      // 1d: invokedynamic à (JJ)Z bsm=a/GC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: istore 4
      // 24: getstatic a/xP.P La/xP;
      // 27: aload 1
      // 28: iload 4
      // 2a: ifeq 4c
      // 2d: ifnonnull 4b
      // 30: goto 3d
      // 33: ldc2_w -3463381866770082754
      // 36: lload 2
      // 37: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/GC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aconst_null
      // 3e: goto 52
      // 41: ldc2_w -3463381866770082754
      // 44: lload 2
      // 45: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/GC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: aload 1
      // 4c: getstatic a/Fd.b La/Fd;
      // 4f: invokevirtual a/v.U (La/Fd;)La/Fx;
      // 52: invokevirtual a/xP.O (La/Fx;)Lnet/minecraft/resources/Identifier;
      // 55: areturn
      // try (21 -> 26): 27 a/Pl
      // try (25 -> 33): 33 a/Pl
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
         case 0 -> 32;
         case 1 -> 56;
         case 2 -> 37;
         case 3 -> 2;
         case 4 -> 13;
         case 5 -> 46;
         case 6 -> 28;
         case 7 -> 0;
         case 8 -> 38;
         case 9 -> 50;
         case 10 -> 22;
         case 11 -> 52;
         case 12 -> 62;
         case 13 -> 8;
         case 14 -> 29;
         case 15 -> 26;
         case 16 -> 59;
         case 17 -> 58;
         case 18 -> 43;
         case 19 -> 45;
         case 20 -> 53;
         case 21 -> 18;
         case 22 -> 3;
         case 23 -> 54;
         case 24 -> 61;
         case 25 -> 11;
         case 26 -> 7;
         case 27 -> 15;
         case 28 -> 10;
         case 29 -> 33;
         case 30 -> 31;
         case 31 -> 44;
         case 32 -> 25;
         case 33 -> 23;
         case 34 -> 49;
         case 35 -> 48;
         case 36 -> 17;
         case 37 -> 4;
         case 38 -> 27;
         case 39 -> 12;
         case 40 -> 6;
         case 41 -> 24;
         case 42 -> 47;
         case 43 -> 39;
         case 44 -> 63;
         case 45 -> 21;
         case 46 -> 9;
         case 47 -> 1;
         case 48 -> 20;
         case 49 -> 42;
         case 50 -> 30;
         case 51 -> 35;
         case 52 -> 5;
         case 53 -> 51;
         case 54 -> 57;
         case 55 -> 55;
         case 56 -> 36;
         case 57 -> 60;
         case 58 -> 34;
         case 59 -> 40;
         case 60 -> 41;
         case 61 -> 16;
         case 62 -> 14;
         default -> 19;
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
      b[0] = "\"\u001c<0";
      b[1] = boolean.class;
      c[1] = "java/lang/Boolean";
      b[2] = "\u0017Hid";
      b[3] = "\u0017\u0001\u0000\b";
      b[4] = "YFw79'RIfxX)YBb\"";
      b[5] = "3zy65\u001ddaaM3%!%.);\u001aef`M";
      b[6] = "\u0003\u000b:9m\u0014T\u0010\"Bp,\u0011Tm&c\u0013U\u0017#B";
      b[7] = "A\u001bvKl\u0014\n\u0016mI\u0006FxArWoC\u0016\u0018u\u001bz/B\u001ffNjA\u001b\u0018*[\u0006";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, GC.class.getClassLoader());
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
            var12 = b(301280175641176L, 0L);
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
            var23 = b(301280175641176L, 0L);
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
            var23 = b(301280175641176L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'T' && var8 != 163 && var8 != 203 && var8 != 181) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'U') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 224) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'T') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 163) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 203) {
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
         throw new RuntimeException("a/GC" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
