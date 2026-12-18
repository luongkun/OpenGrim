package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;

public class eH {
   private final M o;
   private final int[] G;
   private static String[] y;
   private static final long a = odd.em(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[13];
   private static final String[] c = new String[13];

   private eH(M var1, int[] var2) {
      this.o = var1;
      this.G = var2;
   }

   public static eH j(oH var0) {
      long var1 = a ^ 98744574232817L;
      long var3 = var1 ^ 98283682277887L;
      Objects.requireNonNull(var0, null);
      BitSet var5 = new BitSet();
      DW.e(var0, var3x -> {
         var3 = a ^ var3;
         long var4 = var3 ^ 124789323831744L;
         R(new Object[]{var4, var5, var3x});
      });
      return new eH(var0.h(), var5.stream().toArray());
   }

   static eH a(Object[] var0) {
      long var2 = (Long)var0[1];
      Collection var4 = (Collection)var0[2];
      M var1 = (M)var0[0];
      var2 = a ^ var2;
      Objects.requireNonNull(var1, null);
      String[] var10000 = a<"Ü">(1850740622647774662L, var2);
      Objects.requireNonNull(var4, null);
      String[] var5 = var10000;
      BitSet var6 = new BitSet();

      label38:
      for (CNM var8 : var4) {
         while (true) {
            var6.set(var8.s());
            if (var5 == null) {
               continue label38;
            }

            try {
               if (var2 < 0L) {
                  continue;
               }

               var11 = a<"Ü">(1850422931683929443L, var2);
               if (1L > var2) {
                  break;
               }

               if (var11) {
                  var11 = false;
                  break;
               }
            } catch (Pl var9) {
               throw a<"Ü">(var9, 1850550213209520863L, var2);
            }

            var11 = true;
            break;
         }

         a<"Ü">(var11, 1850569582048888031L, var2);
         break;
      }

      return new eH(var1, var6.stream().toArray());
   }

   public static eH D(yV var0) {
      long var1 = a ^ 99789263393584L;
      long var3 = var1 ^ 23474270877428L;
      a<"Ü">(-3947380163886211759L, var1);
      Objects.requireNonNull(var0, null);
      BitSet var6 = new BitSet();

      try {
         DW.s(var0, var3x -> {
            var3 = a ^ var3;
            long var4 = var3 ^ 68492110306570L;
            R(new Object[]{var4, var6, var3x});
         });
         eH var10000 = new eH(var0.W(), var6.stream().toArray());
         if (!a<"Ü">(-3947064534339142156L, var1)) {
            a<"Ü">(new String[3], -3946862319918612238L, var1);
         }

         return var10000;
      } catch (Pl var7) {
         throw a<"Ü">(var7, -3947042300671186360L, var1);
      }
   }

   public M Z() {
      return this.o;
   }

   public boolean Y(CNM var1) {
      long var2 = a ^ 91566172445835L;
      String[] var10000 = a<"Ü">(-8754119023469931798L, var2);
      Objects.requireNonNull(var1, null);
      String[] var4 = var10000;

      try {
         int var6 = Arrays.binarySearch(this.G, var1.s());
         if (var4 != null) {
            return (boolean)var6;
         }

         if (var6 >= 0) {
            return true;
         }
      } catch (Pl var5) {
         throw a<"Ü">(var5, -8754363849874086413L, var2);
      }

      return false;
   }

   public int t() {
      return this.G.length;
   }

   private static void R(Object[] var0) {
      long var3 = (Long)var0[0];
      i9 var1 = (i9)var0[2];
      var3 = a ^ var3;

      try {
         if (!var1.m()) {
            ((BitSet)var0[1]).set(var1.O().s());
         }
      } catch (Pl var5) {
         throw a<"Ü">(var5, -2105605577643556426L, var3);
      }
   }

   public static void H(String[] var0) {
      y = var0;
   }

   public static String[] k() {
      return y;
   }

   static {
      long var0 = a ^ 84775138596455L;
      a();
      if (a<"Ü">(-8327435553666574330L, var0) != null) {
         a<"Ü">(new String[3], -8327443258590509659L, var0);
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
         case 0 -> 36;
         case 1 -> 22;
         case 2 -> 10;
         case 3 -> 8;
         case 4 -> 46;
         case 5 -> 55;
         case 6 -> 45;
         case 7 -> 32;
         case 8 -> 18;
         case 9 -> 62;
         case 10 -> 27;
         case 11 -> 33;
         case 12 -> 1;
         case 13 -> 5;
         case 14 -> 25;
         case 15 -> 20;
         case 16 -> 16;
         case 17 -> 23;
         case 18 -> 41;
         case 19 -> 57;
         case 20 -> 19;
         case 21 -> 63;
         case 22 -> 61;
         case 23 -> 9;
         case 24 -> 42;
         case 25 -> 30;
         case 26 -> 35;
         case 27 -> 13;
         case 28 -> 50;
         case 29 -> 44;
         case 30 -> 4;
         case 31 -> 43;
         case 32 -> 11;
         case 33 -> 37;
         case 34 -> 56;
         case 35 -> 39;
         case 36 -> 40;
         case 37 -> 31;
         case 38 -> 54;
         case 39 -> 3;
         case 40 -> 59;
         case 41 -> 6;
         case 42 -> 48;
         case 43 -> 29;
         case 44 -> 17;
         case 45 -> 7;
         case 46 -> 34;
         case 47 -> 15;
         case 48 -> 0;
         case 49 -> 51;
         case 50 -> 58;
         case 51 -> 24;
         case 52 -> 12;
         case 53 -> 2;
         case 54 -> 38;
         case 55 -> 49;
         case 56 -> 53;
         case 57 -> 47;
         case 58 -> 28;
         case 59 -> 21;
         case 60 -> 60;
         case 61 -> 26;
         case 62 -> 52;
         default -> 14;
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
      b[0] = "ZH\u001e\u000b";
      b[1] = "B\u0001{\u0005";
      b[2] = "Qt\u0012\u0001\u0012($T\u0019\u000e\u0003gYL\n\t\n.1";
      b[3] = void.class;
      c[3] = "java/lang/Void";
      b[4] = "F\u001fu]<53?~R-zN'mU$3&";
      b[5] = "\u0015b/\t";
      b[6] = boolean.class;
      c[6] = "java/lang/Boolean";
      b[7] = "M\t\u0004h*\u0012F\u0006\u0015'K\u001cM\r\u0011}";
      b[8] = "`J\"|M\u007fgGc7#P[\u0006!7Jx8Xco\u001c\u0019";
      b[9] = "e|\u00160qBj|\u0004\u0000h>m(^qs\u0003)\"\u0012d\u0001\u0007>r\u001fr<C4>\n\u0000";
      b[10] = ".5?Fl-)8~\r\u00023\u0015y<\rk*v'~U=K/ $\\87j*;G\u0002";
      b[11] = "<0&[}O304kM36g#\u0010|J0hgR\r\thk5QqLbt.k";
      b[12] = "di$_j ki6oy\\n>!\u0014k%h1eV\u001a";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, eH.class.getClassLoader());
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
            var12 = b(543054874774675L, 0L);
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
            var23 = b(543054874774675L, 0L);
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
            var23 = b(543054874774675L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 254 && var8 != 208 && var8 != 165 && var8 != 'B') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 163) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 220) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 254) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 208) {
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
         throw new RuntimeException("a/eH" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
