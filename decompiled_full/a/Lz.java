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

public non-sealed class Lz implements IL {
   private final yj V;
   private final PK n;
   private static int F;
   private static final long a = odd.SN(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[15];
   private static final String[] c = new String[15];

   Lz(yj var1, PK var2) {
      this.V = var1;
      this.n = var2;
   }

   @Override
   public double G(double param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Lz.a J
      // 03: ldc2_w 23692715761462
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 59212031510768
      // 0d: lxor
      // 0e: lstore 5
      // 10: pop2
      // 11: ldc2_w -6357639202846419260
      // 14: lload 3
      // 15: invokedynamic Ò (JJ)I bsm=a/Lz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: istore 7
      // 1c: dload 1
      // 1d: iload 7
      // 1f: ifeq 42
      // 22: invokestatic java/lang/Double.isNaN (D)Z
      // 25: ifeq 41
      // 28: goto 35
      // 2b: ldc2_w -6357551208088865863
      // 2e: lload 3
      // 2f: invokedynamic Ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/Lz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: dload 1
      // 36: dreturn
      // 37: ldc2_w -6357551208088865863
      // 3a: lload 3
      // 3b: invokedynamic Ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/Lz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: dload 1
      // 42: iload 7
      // 44: ifeq 66
      // 47: dconst_0
      // 48: dcmpg
      // 49: ifgt 65
      // 4c: goto 59
      // 4f: ldc2_w -6357551208088865863
      // 52: lload 3
      // 53: invokedynamic Ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/Lz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: dconst_0
      // 5a: dreturn
      // 5b: ldc2_w -6357551208088865863
      // 5e: lload 3
      // 5f: invokedynamic Ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/Lz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: dload 1
      // 66: iload 7
      // 68: ifeq b8
      // 6b: dconst_1
      // 6c: dcmpl
      // 6d: iflt 89
      // 70: goto 7d
      // 73: ldc2_w -6357551208088865863
      // 76: lload 3
      // 77: invokedynamic Ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/Lz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: athrow
      // 7d: dconst_1
      // 7e: dreturn
      // 7f: ldc2_w -6357551208088865863
      // 82: lload 3
      // 83: invokedynamic Ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/Lz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: athrow
      // 89: aload 0
      // 8a: getfield a/Lz.n La/PK;
      // 8d: aload 0
      // 8e: getfield a/Lz.V La/yj;
      // 91: dload 1
      // 92: lload 5
      // 94: bipush 3
      // 95: anewarray 4
      // 98: dup_x2
      // 99: dup_x2
      // 9a: pop
      // 9b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9e: bipush 2
      // 9f: swap
      // a0: aastore
      // a1: dup_x2
      // a2: dup_x2
      // a3: pop
      // a4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a7: bipush 1
      // a8: swap
      // a9: aastore
      // aa: dup_x1
      // ab: swap
      // ac: bipush 0
      // ad: swap
      // ae: aastore
      // af: ldc2_w -6357689171784604504
      // b2: lload 3
      // b3: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/Lz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b8: dreturn
      // try (14 -> 19): 20 a/Pl
      // try (17 -> 26): 26 a/Pl
      // try (31 -> 36): 37 a/Pl
      // try (33 -> 43): 43 a/Pl
      // try (48 -> 53): 54 a/Pl
      // try (50 -> 60): 60 a/Pl
   }

   @Override
   public double t(double param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Lz.a J
      // 03: ldc2_w 130203870737179
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 4884533910419
      // 0d: lxor
      // 0e: lstore 5
      // 10: pop2
      // 11: ldc2_w 858144107811915012
      // 14: lload 3
      // 15: invokedynamic Ò (JJ)I bsm=a/Lz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: istore 7
      // 1c: dload 1
      // 1d: iload 7
      // 1f: ifne 42
      // 22: invokestatic java/lang/Double.isNaN (D)Z
      // 25: ifeq 41
      // 28: goto 35
      // 2b: ldc2_w 857956874079657876
      // 2e: lload 3
      // 2f: invokedynamic Ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/Lz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: dload 1
      // 36: dreturn
      // 37: ldc2_w 857956874079657876
      // 3a: lload 3
      // 3b: invokedynamic Ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/Lz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: dload 1
      // 42: iload 7
      // 44: ifne 8c
      // 47: dconst_0
      // 48: dcmpg
      // 49: iflt 7e
      // 4c: goto 59
      // 4f: ldc2_w 857956874079657876
      // 52: lload 3
      // 53: invokedynamic Ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/Lz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: dload 1
      // 5a: iload 7
      // 5c: ifne bc
      // 5f: goto 6c
      // 62: ldc2_w 857956874079657876
      // 65: lload 3
      // 66: invokedynamic Ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/Lz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: dconst_1
      // 6d: dcmpl
      // 6e: ifle 8d
      // 71: goto 7e
      // 74: ldc2_w 857956874079657876
      // 77: lload 3
      // 78: invokedynamic Ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/Lz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: athrow
      // 7e: dconst_0
      // 7f: goto 8c
      // 82: ldc2_w 857956874079657876
      // 85: lload 3
      // 86: invokedynamic Ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/Lz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: athrow
      // 8c: dreturn
      // 8d: aload 0
      // 8e: getfield a/Lz.n La/PK;
      // 91: aload 0
      // 92: getfield a/Lz.V La/yj;
      // 95: dload 1
      // 96: lload 5
      // 98: bipush 3
      // 99: anewarray 4
      // 9c: dup_x2
      // 9d: dup_x2
      // 9e: pop
      // 9f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a2: bipush 2
      // a3: swap
      // a4: aastore
      // a5: dup_x2
      // a6: dup_x2
      // a7: pop
      // a8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // ab: bipush 1
      // ac: swap
      // ad: aastore
      // ae: dup_x1
      // af: swap
      // b0: bipush 0
      // b1: swap
      // b2: aastore
      // b3: ldc2_w 858310889773493936
      // b6: lload 3
      // b7: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/Lz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc: dreturn
      // try (14 -> 19): 20 a/Pl
      // try (17 -> 26): 26 a/Pl
      // try (31 -> 36): 37 a/Pl
      // try (33 -> 44): 45 a/Pl
      // try (41 -> 52): 53 a/Pl
      // try (49 -> 58): 59 a/Pl
   }

   public static void O(int var0) {
      F = var0;
   }

   public static int r() {
      return F;
   }

   public static int u() {
      int var0 = r();
      return var0 == 0 ? 103 : 0;
   }

   static {
      long var0 = a ^ 1393214149616L;
      a();
      if (a<"Ò">(7711064283091376642L, var0) == 0) {
         a<"Ò">(1, 7710930638792868390L, var0);
      }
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
         case 0 -> 46;
         case 1 -> 35;
         case 2 -> 59;
         case 3 -> 38;
         case 4 -> 57;
         case 5 -> 2;
         case 6 -> 20;
         case 7 -> 8;
         case 8 -> 25;
         case 9 -> 34;
         case 10 -> 42;
         case 11 -> 47;
         case 12 -> 63;
         case 13 -> 12;
         case 14 -> 37;
         case 15 -> 24;
         case 16 -> 3;
         case 17 -> 6;
         case 18 -> 52;
         case 19 -> 45;
         case 20 -> 43;
         case 21 -> 36;
         case 22 -> 29;
         case 23 -> 58;
         case 24 -> 27;
         case 25 -> 55;
         case 26 -> 18;
         case 27 -> 22;
         case 28 -> 15;
         case 29 -> 50;
         case 30 -> 21;
         case 31 -> 32;
         case 32 -> 0;
         case 33 -> 51;
         case 34 -> 56;
         case 35 -> 48;
         case 36 -> 54;
         case 37 -> 53;
         case 38 -> 16;
         case 39 -> 14;
         case 40 -> 17;
         case 41 -> 26;
         case 42 -> 39;
         case 43 -> 41;
         case 44 -> 23;
         case 45 -> 62;
         case 46 -> 4;
         case 47 -> 44;
         case 48 -> 30;
         case 49 -> 1;
         case 50 -> 10;
         case 51 -> 7;
         case 52 -> 19;
         case 53 -> 11;
         case 54 -> 9;
         case 55 -> 33;
         case 56 -> 60;
         case 57 -> 13;
         case 58 -> 61;
         case 59 -> 28;
         case 60 -> 31;
         case 61 -> 40;
         case 62 -> 5;
         default -> 49;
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
      b[0] = "\u00078.\u0000";
      b[1] = "\u0016e\n\u0018#\u0004cE\u0001\u00172K\u0002K\n\u001c6\u0011v";
      b[2] = double.class;
      c[2] = "java/lang/Double";
      b[3] = "wgHw";
      b[4] = "A0+ ";
      b[5] = int.class;
      c[5] = "java/lang/Integer";
      b[6] = void.class;
      c[6] = "java/lang/Void";
      b[7] = "D\u0000@0^d1 K?O+P.@4Kq$";
      b[8] = "dw\u0012g\u0018!ox\u0003(y/ds\u0007r";
      b[9] = "GcDr2'Am@\u000f4]Dg]2,bG<BrLd\t>\u0011e\":\u000bcN\u000f";
      b[10] = "wYO\np\u001cqWKwaft]VJnYw\u0006I\n\u000e_9\u0004\u001a\u001d`\u0001;YEw";
      b[11] = "v\u000f\u0015%\u00047>\u0001\u001a49JL\u0002KlAqwD\t,\t\rp\u000f\u0012l\u0000c>UF49";
      b[12] = ":\u0002ncOcr\farr0\u0000\b`tI2?Q|'\u001dY;^b \u0019fbB1tr";
      b[13] = ">}`v\u0002evsog?%\u0004p>?G#?6|\u007f\u000f_";
      b[14] = "\nUb@AtB[mQ|30X<\t\u00042\u000b\u001e~ILN";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, Lz.class.getClassLoader());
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
            var12 = b(626290808516082L, 0L);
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
            var23 = b(626290808516082L, 0L);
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
            var23 = b(626290808516082L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'n' && var8 != 206 && var8 != 165 && var8 != 170) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 251) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 210) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'n') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 206) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 165) {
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
         throw new RuntimeException("a/Lz" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
