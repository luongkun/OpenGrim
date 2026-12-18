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
import java.util.function.Supplier;

public class TC implements WN {
   private int[] A;
   private String c;
   private Supplier<pI> K;
   private static final long b = odd.od(MethodHandles.lookup().lookupClass());
   private static final Object[] j = new Object[13];
   private static final String[] k = new String[13];

   public TC(int[] param1, String param2, Supplier<pI> param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/TC.b J
      // 03: ldc2_w 79062535531694
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w 1887696469214548498
      // 0c: lload 4
      // 0e: invokedynamic Ì (JJ)I bsm=a/TC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: aload 0
      // 14: invokespecial java/lang/Object.<init> ()V
      // 17: aload 0
      // 18: aload 1
      // 19: putfield a/TC.A [I
      // 1c: istore 6
      // 1e: aload 0
      // 1f: aload 2
      // 20: iload 6
      // 22: ifne 47
      // 25: ifnonnull 46
      // 28: goto 36
      // 2b: ldc2_w 1887800262768722598
      // 2e: lload 4
      // 30: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/TC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: ldc ""
      // 38: goto 4a
      // 3b: ldc2_w 1887800262768722598
      // 3e: lload 4
      // 40: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/TC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: aload 2
      // 47: invokevirtual java/lang/String.trim ()Ljava/lang/String;
      // 4a: putfield a/TC.c Ljava/lang/String;
      // 4d: aload 0
      // 4e: aload 3
      // 4f: putfield a/TC.K Ljava/util/function/Supplier;
      // 52: iload 6
      // 54: ifeq 8c
      // 57: ldc2_w 1887942362396934850
      // 5a: lload 4
      // 5c: invokedynamic Ì (JJ)Z bsm=a/TC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: ifeq 81
      // 64: goto 72
      // 67: ldc2_w 1887800262768722598
      // 6a: lload 4
      // 6c: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/TC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: athrow
      // 72: bipush 0
      // 73: goto 82
      // 76: ldc2_w 1887800262768722598
      // 79: lload 4
      // 7b: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/TC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: athrow
      // 81: bipush 1
      // 82: ldc2_w 1887623778721488285
      // 85: lload 4
      // 87: invokedynamic Ì (ZJJ)V bsm=a/TC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: return
      // try (13 -> 18): 19 a/Pl
      // try (17 -> 25): 25 a/Pl
      // try (31 -> 41): 42 a/Pl
      // try (37 -> 48): 48 a/Pl
   }

   @Override
   public int[] l() {
      return this.A;
   }

   @Override
   public String Q() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/TC.b J
      // 03: ldc2_w 116131509974839
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 4731980944829090187
      // 0b: lload 1
      // 0c: invokedynamic Ì (JJ)I bsm=a/TC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifne 3f
      // 17: getfield a/TC.c Ljava/lang/String;
      // 1a: invokevirtual java/lang/String.isBlank ()Z
      // 1d: ifeq 3e
      // 20: goto 2d
      // 23: ldc2_w 4732155249325136191
      // 26: lload 1
      // 27: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/TC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: athrow
      // 2d: aload 0
      // 2e: invokespecial a/WN.Q ()Ljava/lang/String;
      // 31: goto 42
      // 34: ldc2_w 4732155249325136191
      // 37: lload 1
      // 38: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/TC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: aload 0
      // 3f: getfield a/TC.c Ljava/lang/String;
      // 42: areturn
      // try (8 -> 14): 15 a/Pl
      // try (11 -> 22): 22 a/Pl
   }

   @Override
   public a_ Y() {
      long var1 = b ^ 78280453158955L;
      long var3 = var1 ^ 26682357523186L;
      return new oc(this, var3, this.K);
   }

   @Override
   public void c(CN4 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/TC.b J
      // 03: ldc2_w 84834148617255
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 8843813251379143496
      // 0b: lload 2
      // 0c: invokedynamic Ì (JJ)I bsm=a/TC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/TC.K Ljava/util/function/Supplier;
      // 15: invokeinterface java/util/function/Supplier.get ()Ljava/lang/Object; 1
      // 1a: checkcast a/pI
      // 1d: astore 5
      // 1f: istore 4
      // 21: aload 1
      // 22: ifnull 49
      // 25: aload 5
      // 27: iload 4
      // 29: ifeq 4c
      // 2c: goto 39
      // 2f: ldc2_w 8843902646456377903
      // 32: lload 2
      // 33: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/TC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: ifnonnull 4a
      // 3c: goto 49
      // 3f: ldc2_w 8843902646456377903
      // 42: lload 2
      // 43: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/TC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: return
      // 4a: aload 5
      // 4c: new a/LU
      // 4f: dup
      // 50: aload 1
      // 51: fconst_1
      // 52: invokespecial a/LU.<init> (La/CN4;F)V
      // 55: invokevirtual a/pI.Y (La/LU;)V
      // 58: return
      // try (13 -> 18): 19 a/Pl
      // try (15 -> 24): 25 a/Pl
   }

   static {
      b();
   }

   private static Pl b(Pl var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      }

      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 59;
         case 1 -> 43;
         case 2 -> 23;
         case 3 -> 57;
         case 4 -> 19;
         case 5 -> 50;
         case 6 -> 33;
         case 7 -> 35;
         case 8 -> 51;
         case 9 -> 44;
         case 10 -> 0;
         case 11 -> 40;
         case 12 -> 1;
         case 13 -> 39;
         case 14 -> 15;
         case 15 -> 14;
         case 16 -> 45;
         case 17 -> 53;
         case 18 -> 61;
         case 19 -> 32;
         case 20 -> 36;
         case 21 -> 60;
         case 22 -> 31;
         case 23 -> 28;
         case 24 -> 16;
         case 25 -> 37;
         case 26 -> 2;
         case 27 -> 55;
         case 28 -> 18;
         case 29 -> 41;
         case 30 -> 47;
         case 31 -> 42;
         case 32 -> 38;
         case 33 -> 7;
         case 34 -> 12;
         case 35 -> 49;
         case 36 -> 10;
         case 37 -> 13;
         case 38 -> 27;
         case 39 -> 52;
         case 40 -> 20;
         case 41 -> 56;
         case 42 -> 17;
         case 43 -> 58;
         case 44 -> 62;
         case 45 -> 48;
         case 46 -> 11;
         case 47 -> 4;
         case 48 -> 34;
         case 49 -> 30;
         case 50 -> 8;
         case 51 -> 5;
         case 52 -> 54;
         case 53 -> 9;
         case 54 -> 6;
         case 55 -> 29;
         case 56 -> 22;
         case 57 -> 21;
         case 58 -> 63;
         case 59 -> 46;
         case 60 -> 26;
         case 61 -> 25;
         case 62 -> 3;
         default -> 24;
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

      k[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      j[0] = "6p8\u0013";
      j[1] = int.class;
      k[1] = "java/lang/Integer";
      j[2] = "IxN#";
      j[3] = "z_~8";
      j[4] = "8/q\u0003";
      j[5] = boolean.class;
      k[5] = "java/lang/Boolean";
      j[6] = void.class;
      k[6] = "java/lang/Void";
      j[7] = "\u0004X\u0006%\u0015\u0014\u000fW\u0017jt\u001a\u0004\\\u00130";
      j[8] = "-\u0002\tN`\u001d8\u0000\u0013p&o3]\u0005\u0017#W5]\u000bp";
      j[9] = "-r\u0011\u0006\u0012{/qTR{a\u0016t\u0016\u0002\u001fdk~\u0014\u0014\u001d\u0019*!\u0014SGvg)\n\u0015{";
      j[10] = "\u0007mlRz6@h~\u0011\u0015`>/z\u0015~oWxn\u000ej\n\u0004se\u0007pcSg~\u0013\u0015";
      j[11] = "y\u0015\b+,-l\u0017\u0012\u0015H_gJ\u0004rogaJ\n\u0015";
      j[12] = "\f\u0005P{\u001fU\u000e\u0006\u0015/vW7\u0003W\u007f\u0012JJ\tUi\u00107";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4], false, TC.class.getClassLoader());
            j[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = d(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            j[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  j[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(545654947949202L, 0L);
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = d(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = c(var23, var10, var15, var13, var14);
         if (var26 != null) {
            j[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(545654947949202L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = d(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  j[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(545654947949202L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 202 && var8 != 227 && var8 != 'U' && var8 != 'B') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)j[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'x') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 204) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)j[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 202) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 227) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'U') {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/TC" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
