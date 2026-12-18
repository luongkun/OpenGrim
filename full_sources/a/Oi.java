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
import org.jspecify.annotations.Nullable;

public class Oi extends OB {
   private static final float oS = 14.0F;
   private static final IO og = new IO(c1.p, 1.0F);
   private @Nullable Po oN;
   private @Nullable Is oG;
   private @Nullable pD ow;
   private G4 ok = G4.H;
   private static final long ab = odd.fF(MethodHandles.lookup().lookupClass());
   private static final Object[] bb = new Object[7];
   private static final String[] db = new String[7];

   @Override
   protected void l(MQ var1, long var2, Po var4) {
      this.oN = var4;
   }

   @Override
   protected void I(float var1, float var2, float var3, float var4) {
      this.I(Math.clamp(14.0F, var1, var2), Math.clamp(14.0F, var3, var4));
      this.ok = G4.k(Math.min(this.P(), this.s()) / 2.0F);
   }

   @Override
   protected int W() {
      return 0;
   }

   @Override
   public void A(KN param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Oi.ab J
      // 03: ldc2_w 49139954570639
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -6776725760927490308
      // 0b: lload 2
      // 0c: invokedynamic b (JJ)[I bsm=a/Oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/Oi.oN La/Po;
      // 15: astore 5
      // 17: astore 4
      // 19: aload 5
      // 1b: aload 4
      // 1d: ifnonnull 33
      // 20: ifnonnull 31
      // 23: goto 30
      // 26: ldc2_w -6776548350794162740
      // 29: lload 2
      // 2a: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: return
      // 31: aload 5
      // 33: getstatic a/Oi.og La/IO;
      // 36: invokevirtual a/Po.A (La/IO;)La/pD;
      // 39: astore 6
      // 3b: aload 0
      // 3c: aload 4
      // 3e: ifnonnull 78
      // 41: getfield a/Oi.oG La/Is;
      // 44: ifnull 6a
      // 47: goto 54
      // 4a: ldc2_w -6776548350794162740
      // 4d: lload 2
      // 4e: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: aload 6
      // 56: aload 0
      // 57: getfield a/Oi.ow La/pD;
      // 5a: if_acmpeq ca
      // 5d: goto 6a
      // 60: ldc2_w -6776548350794162740
      // 63: lload 2
      // 64: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: athrow
      // 6a: aload 0
      // 6b: goto 78
      // 6e: ldc2_w -6776548350794162740
      // 71: lload 2
      // 72: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: aload 5
      // 7a: aload 6
      // 7c: aload 4
      // 7e: ifnonnull a3
      // 81: instanceof a/sz
      // 84: ifeq bc
      // 87: goto 94
      // 8a: ldc2_w -6776548350794162740
      // 8d: lload 2
      // 8e: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: athrow
      // 94: aload 6
      // 96: goto a3
      // 99: ldc2_w -6776548350794162740
      // 9c: lload 2
      // 9d: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: athrow
      // a3: checkcast a/sz
      // a6: astore 7
      // a8: aload 7
      // aa: invokestatic a/C0b.k (La/pD;)La/od;
      // ad: bipush 1
      // ae: anewarray 110
      // b1: dup_x1
      // b2: swap
      // b3: bipush 0
      // b4: swap
      // b5: aastore
      // b6: invokestatic a/Oi.m ([Ljava/lang/Object;)La/pD;
      // b9: goto be
      // bc: aload 6
      // be: invokevirtual a/Po.q (La/pD;)La/Is;
      // c1: putfield a/Oi.oG La/Is;
      // c4: aload 0
      // c5: aload 6
      // c7: putfield a/Oi.ow La/pD;
      // ca: aload 1
      // cb: fconst_0
      // cc: fconst_0
      // cd: aload 0
      // ce: invokevirtual a/Oi.P ()F
      // d1: aload 0
      // d2: invokevirtual a/Oi.s ()F
      // d5: aload 0
      // d6: getfield a/Oi.ok La/G4;
      // d9: aload 0
      // da: getfield a/Oi.oG La/Is;
      // dd: invokeinterface a/KN.R (FFFFLa/G4;La/Is;)V 7
      // e2: return
      // try (11 -> 15): 16 a/Pl
      // try (25 -> 30): 31 a/Pl
      // try (28 -> 39): 40 a/Pl
      // try (35 -> 45): 46 a/Pl
      // try (50 -> 56): 57 a/Pl
      // try (54 -> 62): 63 a/Pl
   }

   private static pD m(Object[] var0) {
      od var1 = (od)var0[0];
      od var2 = var1.u(od.T, 0.4F);
      return Km.C(var1, var2, var2, var1.u(od.T, 0.2F));
   }

   static {
      c();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (db[var4] != null) {
         return var4;
      }

      Object var5 = bb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 6;
         case 1 -> 20;
         case 2 -> 15;
         case 3 -> 22;
         case 4 -> 16;
         case 5 -> 19;
         case 6 -> 50;
         case 7 -> 58;
         case 8 -> 35;
         case 9 -> 32;
         case 10 -> 39;
         case 11 -> 56;
         case 12 -> 25;
         case 13 -> 21;
         case 14 -> 49;
         case 15 -> 37;
         case 16 -> 54;
         case 17 -> 60;
         case 18 -> 17;
         case 19 -> 40;
         case 20 -> 18;
         case 21 -> 53;
         case 22 -> 62;
         case 23 -> 23;
         case 24 -> 2;
         case 25 -> 52;
         case 26 -> 8;
         case 27 -> 61;
         case 28 -> 27;
         case 29 -> 13;
         case 30 -> 30;
         case 31 -> 55;
         case 32 -> 36;
         case 33 -> 29;
         case 34 -> 12;
         case 35 -> 46;
         case 36 -> 26;
         case 37 -> 31;
         case 38 -> 33;
         case 39 -> 42;
         case 40 -> 34;
         case 41 -> 5;
         case 42 -> 41;
         case 43 -> 38;
         case 44 -> 24;
         case 45 -> 3;
         case 46 -> 44;
         case 47 -> 63;
         case 48 -> 48;
         case 49 -> 9;
         case 50 -> 45;
         case 51 -> 28;
         case 52 -> 59;
         case 53 -> 14;
         case 54 -> 7;
         case 55 -> 11;
         case 56 -> 4;
         case 57 -> 10;
         case 58 -> 0;
         case 59 -> 57;
         case 60 -> 51;
         case 61 -> 47;
         case 62 -> 1;
         default -> 43;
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

      db[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      bb[0] = "x^RC";
      bb[1] = "m!=n";
      bb[2] = "<Rz {";
      bb[3] = "\u001fv";
      bb[4] = "\u0010H3\u001fFA\u001bG\"P'O\u0010L&\n";
      bb[5] = "\u00101I'\u0019\u0017B.]ee\u000e)qYa\u001dKJpO5\u001dp";
      bb[6] = ".#9y\"\u007fr%1\u00123\u001bv sv4u~zx{Z\"qle|4*+gh\u0012";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = bb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(db[var4], false, Oi.class.getClassLoader());
            bb[var4] = var5;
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
      Object var5 = bb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = db[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            bb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  bb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(321970556601421L, 0L);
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
      Object var5 = bb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = db[var4];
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
            bb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(321970556601421L, 0L);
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
                  bb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(321970556601421L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 170 && var8 != 232 && var8 != 196 && var8 != 223) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)bb[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 219) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'b') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)bb[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 170) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 232) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 196) {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Oi" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
