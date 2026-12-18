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
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.renderer.fog.environment.FogEnvironment;
import net.minecraft.util.ARGB;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.material.FogType;
import org.jspecify.annotations.NonNull;

public class Ex extends FogEnvironment {
   private static String[] E;
   private static final long a = odd.It(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[9];
   private static final String[] c = new String[9];

   public boolean isApplicable(FogType param1, @NonNull Entity param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Ex.a J
      // 03: ldc2_w 97428544358103
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 4274453486434476981
      // 0b: lload 3
      // 0c: invokedynamic o (JJ)[Ljava/lang/String; bsm=a/Ex.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: ldc a/u6
      // 15: invokestatic a/_P.H (Ljava/lang/Class;)La/xC;
      // 18: checkcast a/u6
      // 1b: astore 6
      // 1d: aload 6
      // 1f: aload 5
      // 21: ifnonnull 36
      // 24: ifnull 7c
      // 27: goto 34
      // 2a: ldc2_w 4274619591825272610
      // 2d: lload 3
      // 2e: invokedynamic o (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Ex.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: athrow
      // 34: aload 6
      // 36: aload 5
      // 38: ifnonnull 5d
      // 3b: invokevirtual a/u6.L ()Z
      // 3e: ifeq 7c
      // 41: goto 4e
      // 44: ldc2_w 4274619591825272610
      // 47: lload 3
      // 48: invokedynamic o (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Ex.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: aload 6
      // 50: goto 5d
      // 53: ldc2_w 4274619591825272610
      // 56: lload 3
      // 57: invokedynamic o (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Ex.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: invokevirtual a/u6.y ()La/AU;
      // 60: invokevirtual a/AU.F ()Z
      // 63: aload 5
      // 65: ifnonnull 79
      // 68: ifeq 7c
      // 6b: goto 78
      // 6e: ldc2_w 4274619591825272610
      // 71: lload 3
      // 72: invokedynamic o (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Ex.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: bipush 1
      // 79: goto 7d
      // 7c: bipush 0
      // 7d: ireturn
      // 7e: astore 6
      // 80: bipush 0
      // 81: ireturn
      // try (37 -> 42): 43 java/lang/Throwable
      // try (24 -> 32): 33 java/lang/Throwable
      // try (22 -> 26): 27 java/lang/Throwable
      // try (12 -> 16): 17 java/lang/Throwable
      // try (8 -> 50): 51 java/lang/Throwable
   }

   public void setupFog(@NonNull FogData param1, @NonNull Camera param2, @NonNull ClientLevel param3, float param4, @NonNull DeltaTracker param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Ex.a J
      // 03: ldc2_w 36053293885722
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w 6096906989166267512
      // 0c: lload 6
      // 0e: invokedynamic o (JJ)[Ljava/lang/String; bsm=a/Ex.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 8
      // 15: ldc a/u6
      // 17: invokestatic a/_P.H (Ljava/lang/Class;)La/xC;
      // 1a: checkcast a/u6
      // 1d: astore 9
      // 1f: aload 9
      // 21: aload 8
      // 23: ifnonnull 3a
      // 26: ifnonnull 38
      // 29: goto 37
      // 2c: ldc2_w 6097600705049837807
      // 2f: lload 6
      // 31: invokedynamic o (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Ex.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: return
      // 38: aload 9
      // 3a: aload 8
      // 3c: ifnonnull 81
      // 3f: invokevirtual a/u6.b ()Z
      // 42: ifeq 7f
      // 45: goto 53
      // 48: ldc2_w 6097600705049837807
      // 4b: lload 6
      // 4d: invokedynamic o (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Ex.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: ldc 3.4028235E38
      // 55: fstore 10
      // 57: ldc 3.4028235E38
      // 59: fstore 11
      // 5b: aload 1
      // 5c: fload 10
      // 5e: putfield net/minecraft/client/renderer/fog/FogData.environmentalStart F
      // 61: aload 1
      // 62: fload 11
      // 64: putfield net/minecraft/client/renderer/fog/FogData.environmentalEnd F
      // 67: aload 1
      // 68: fload 10
      // 6a: putfield net/minecraft/client/renderer/fog/FogData.renderDistanceStart F
      // 6d: aload 1
      // 6e: fload 11
      // 70: putfield net/minecraft/client/renderer/fog/FogData.renderDistanceEnd F
      // 73: aload 1
      // 74: fload 11
      // 76: putfield net/minecraft/client/renderer/fog/FogData.skyEnd F
      // 79: aload 1
      // 7a: fload 11
      // 7c: putfield net/minecraft/client/renderer/fog/FogData.cloudEnd F
      // 7f: aload 9
      // 81: aload 8
      // 83: ifnonnull aa
      // 86: invokevirtual a/u6.f ()Z
      // 89: ifeq e2
      // 8c: goto 9a
      // 8f: ldc2_w 6097600705049837807
      // 92: lload 6
      // 94: invokedynamic o (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Ex.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: athrow
      // 9a: aload 9
      // 9c: goto aa
      // 9f: ldc2_w 6097600705049837807
      // a2: lload 6
      // a4: invokedynamic o (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Ex.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a9: athrow
      // aa: invokevirtual a/u6.X ()La/bJ;
      // ad: bipush 0
      // ae: invokevirtual a/bJ.s (I)F
      // b1: fstore 10
      // b3: aload 9
      // b5: invokevirtual a/u6.X ()La/bJ;
      // b8: bipush 1
      // b9: invokevirtual a/bJ.s (I)F
      // bc: fstore 11
      // be: aload 1
      // bf: fload 10
      // c1: putfield net/minecraft/client/renderer/fog/FogData.environmentalStart F
      // c4: aload 1
      // c5: fload 11
      // c7: putfield net/minecraft/client/renderer/fog/FogData.environmentalEnd F
      // ca: aload 1
      // cb: fload 10
      // cd: putfield net/minecraft/client/renderer/fog/FogData.renderDistanceStart F
      // d0: aload 1
      // d1: fload 11
      // d3: putfield net/minecraft/client/renderer/fog/FogData.renderDistanceEnd F
      // d6: aload 1
      // d7: fload 11
      // d9: putfield net/minecraft/client/renderer/fog/FogData.skyEnd F
      // dc: aload 1
      // dd: fload 11
      // df: putfield net/minecraft/client/renderer/fog/FogData.cloudEnd F
      // e2: goto e7
      // e5: astore 9
      // e7: return
      // try (12 -> 16): 17 java/lang/Throwable
      // try (8 -> 21): 98 java/lang/Throwable
      // try (57 -> 65): 66 java/lang/Throwable
      // try (55 -> 59): 60 java/lang/Throwable
      // try (23 -> 27): 28 java/lang/Throwable
      // try (22 -> 97): 98 java/lang/Throwable
   }

   public boolean providesColor() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Ex.a J
      // 03: ldc2_w 12018415567138
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 4369822866271134784
      // 0b: lload 1
      // 0c: invokedynamic o (JJ)[Ljava/lang/String; bsm=a/Ex.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: ldc a/u6
      // 14: invokestatic a/_P.H (Ljava/lang/Class;)La/xC;
      // 17: checkcast a/u6
      // 1a: astore 4
      // 1c: aload 4
      // 1e: aload 3
      // 1f: ifnonnull 34
      // 22: ifnull 75
      // 25: goto 32
      // 28: ldc2_w 4370512184036862167
      // 2b: lload 1
      // 2c: invokedynamic o (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Ex.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: athrow
      // 32: aload 4
      // 34: aload 3
      // 35: ifnonnull 5a
      // 38: invokevirtual a/u6.L ()Z
      // 3b: ifeq 75
      // 3e: goto 4b
      // 41: ldc2_w 4370512184036862167
      // 44: lload 1
      // 45: invokedynamic o (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Ex.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: aload 4
      // 4d: goto 5a
      // 50: ldc2_w 4370512184036862167
      // 53: lload 1
      // 54: invokedynamic o (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Ex.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: invokevirtual a/u6.f ()Z
      // 5d: aload 3
      // 5e: ifnonnull 72
      // 61: ifeq 75
      // 64: goto 71
      // 67: ldc2_w 4370512184036862167
      // 6a: lload 1
      // 6b: invokedynamic o (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Ex.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: athrow
      // 71: bipush 1
      // 72: goto 76
      // 75: bipush 0
      // 76: ireturn
      // 77: astore 4
      // 79: bipush 0
      // 7a: ireturn
      // try (37 -> 41): 42 java/lang/Throwable
      // try (24 -> 32): 33 java/lang/Throwable
      // try (22 -> 26): 27 java/lang/Throwable
      // try (12 -> 16): 17 java/lang/Throwable
      // try (8 -> 49): 50 java/lang/Throwable
   }

   public int getBaseColor(@NonNull ClientLevel var1, @NonNull Camera var2, int var3, float var4) {
      long var5 = a ^ 48413285305399L;
      String[] var7 = a<"o">(8192501102201022805L, var5);

      try {
         u6 var8 = _P.H(u6.class);

         u6 var10000;
         label27: {
            try {
               var10000 = var8;
               if (var7 != null) {
                  break label27;
               }

               if (var8 == null) {
                  return -1;
               }
            } catch (Throwable var10) {
               throw a<"o">(var10, 8192623087578047938L, var5);
            }

            var10000 = var8;
         }

         float[] var9 = Kf.U(C0b.k(var10000.v().C()).m());
         return ARGB.colorFromFloat(var9[3], var9[0], var9[1], var9[2]);
      } catch (Throwable var11) {
         return -1;
      }
   }

   public static void I(String[] var0) {
      E = var0;
   }

   public static String[] Z() {
      return E;
   }

   static {
      long var0 = a ^ 94531922954518L;
      a();
      if (a<"o">(3787779801564867700L, var0) != null) {
         a<"o">(new String[3], 3787675924910942361L, var0);
      }
   }

   private static Throwable a(Throwable var0) {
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
         case 0 -> 49;
         case 1 -> 33;
         case 2 -> 27;
         case 3 -> 29;
         case 4 -> 28;
         case 5 -> 44;
         case 6 -> 54;
         case 7 -> 3;
         case 8 -> 30;
         case 9 -> 47;
         case 10 -> 23;
         case 11 -> 58;
         case 12 -> 11;
         case 13 -> 37;
         case 14 -> 10;
         case 15 -> 13;
         case 16 -> 56;
         case 17 -> 31;
         case 18 -> 48;
         case 19 -> 42;
         case 20 -> 55;
         case 21 -> 45;
         case 22 -> 39;
         case 23 -> 40;
         case 24 -> 14;
         case 25 -> 46;
         case 26 -> 62;
         case 27 -> 59;
         case 28 -> 50;
         case 29 -> 53;
         case 30 -> 22;
         case 31 -> 26;
         case 32 -> 51;
         case 33 -> 21;
         case 34 -> 20;
         case 35 -> 32;
         case 36 -> 2;
         case 37 -> 52;
         case 38 -> 34;
         case 39 -> 0;
         case 40 -> 18;
         case 41 -> 57;
         case 42 -> 36;
         case 43 -> 60;
         case 44 -> 24;
         case 45 -> 16;
         case 46 -> 41;
         case 47 -> 61;
         case 48 -> 12;
         case 49 -> 5;
         case 50 -> 25;
         case 51 -> 38;
         case 52 -> 43;
         case 53 -> 6;
         case 54 -> 17;
         case 55 -> 8;
         case 56 -> 35;
         case 57 -> 9;
         case 58 -> 15;
         case 59 -> 63;
         case 60 -> 1;
         case 61 -> 19;
         case 62 -> 4;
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
      b[0] = "_\bd-";
      b[1] = "Co\u0014\n\u001cUH`\u0005EfQ[a\u0015\nPUL";
      b[2] = "OIQ\u0012Dc:iZ\u001dU,GqI\u001a\\e/";
      b[3] = "!p^}pmTPUra\")HFuhkA";
      b[4] = void.class;
      c[4] = "java/lang/Void";
      b[5] = "JH%9K\u0013AG4v*\u001dJL0,";
      b[6] = "m<r%|$v:j]GY04o6qec<d?\u0015";
      b[7] = "XjFoH\fCl^\u0017`q\u0005b[|EMVjPu!KA:Wk^\u0010S8\u0003\u0017";
      b[8] = "\u001e2\bWD\u001a\u00054\u0010/Dg@7JD\u0016\u0005\u001bcK\u0014-^\u0015f\u001c\u0014O\u0005AgL/";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, Ex.class.getClassLoader());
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
            var12 = b(411964153220404L, 0L);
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
            var23 = b(411964153220404L, 0L);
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
            var23 = b(411964153220404L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 194 && var8 != 'Q' && var8 != 240 && var8 != 'l') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'J') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'o') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 194) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'Q') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 240) {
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
         throw new RuntimeException("a/Ex" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
