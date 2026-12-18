package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;

public record gQ(JH UR, List<FO> Rr) implements FO {
   private static final long a = odd.tQ(MethodHandles.lookup().lookupClass());
   private static final Object[] c = new Object[13];
   private static final String[] f = new String[13];

   public gQ(JH UR, List<FO> Rr) {
      long var3 = a ^ 32025402416296L;
      super();
      Objects.requireNonNull(UR, null);
      Rr = b<"H">(null, Rr, 1478148115441175089L, var3);
      if (Rr.size() < 2) {
         Rr.size();
         throw new IllegalArgumentException((String)null);
      }

      this.UR = UR;
      this.Rr = Rr;
   }

   @Override
   public ls l() {
      long var1 = a ^ 126819513755582L;
      ls var3 = b<"ú">(this.Rr.getFirst(), 8040493917475816376L, var1);
      if (this.UR == b<"Ò">(8040867173858535558L, var1)) {
         return var3;
      }

      for (int var4 = 1; var4 < this.Rr.size(); var4++) {
         ls var5 = b<"ú">(this.Rr.get(var4), 8040493917475816376L, var1);
         var3 = this.UR == b<"Ò">(8040420769037487698L, var1) ? b<"ú">(var3, var5, 8040056823083426950L, var1) : b<"ú">(var3, var5, 8040558582535735302L, var1);
      }

      return var3;
   }

   static {
      b();
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 55;
         case 1 -> 14;
         case 2 -> 10;
         case 3 -> 58;
         case 4 -> 3;
         case 5 -> 53;
         case 6 -> 40;
         case 7 -> 30;
         case 8 -> 23;
         case 9 -> 43;
         case 10 -> 45;
         case 11 -> 28;
         case 12 -> 39;
         case 13 -> 12;
         case 14 -> 62;
         case 15 -> 11;
         case 16 -> 41;
         case 17 -> 35;
         case 18 -> 24;
         case 19 -> 22;
         case 20 -> 16;
         case 21 -> 0;
         case 22 -> 20;
         case 23 -> 29;
         case 24 -> 37;
         case 25 -> 56;
         case 26 -> 7;
         case 27 -> 5;
         case 28 -> 48;
         case 29 -> 50;
         case 30 -> 17;
         case 31 -> 31;
         case 32 -> 44;
         case 33 -> 18;
         case 34 -> 34;
         case 35 -> 19;
         case 36 -> 6;
         case 37 -> 8;
         case 38 -> 63;
         case 39 -> 49;
         case 40 -> 27;
         case 41 -> 13;
         case 42 -> 32;
         case 43 -> 51;
         case 44 -> 4;
         case 45 -> 52;
         case 46 -> 2;
         case 47 -> 61;
         case 48 -> 47;
         case 49 -> 21;
         case 50 -> 1;
         case 51 -> 60;
         case 52 -> 33;
         case 53 -> 54;
         case 54 -> 25;
         case 55 -> 26;
         case 56 -> 38;
         case 57 -> 42;
         case 58 -> 9;
         case 59 -> 15;
         case 60 -> 46;
         case 61 -> 57;
         case 62 -> 59;
         default -> 36;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      c[0] = "y5\u001f\u0013";
      c[1] = "\rc\\$`_\u0006lMk\u001dG\u0015kD\"";
      c[2] = "ljqz*Mrbk5HQu\u007f";
      c[3] = "\\Sj\r";
      c[4] = "=Hpi";
      c[5] = "\u0006\nVF";
      c[6] = "e&u:_<n)du>2e\"`/";
      c[7] = "4\u001bX\u0007JJ3\bJ\u0004q7\u000fI]\u0015\u000fO1NN\u0007\f";
      c[8] = ";\t\u0010wDsb\u0007\u0017\u0010k\u0011!\u0011\biR,&DE\u0010\u0017\u007f$\u0012\u0000a\u0011o\"\fz)@h:\u000f\u000b/Pn$u";
      c[9] = "\u001f\t\u0003\u0003 #\u0018\u001a\u0011\u0000\u001br$[\u0006\u0011e&\u001a\\\u0015\u0003f";
      c[10] = ":ij\u001a0L:&3^\\G\u0001!j\u001a&Sl\"9Yf#";
      c[11] = "V>\u0011Q8gUmR\u0011HAl:WS2z\u00019\u0004\u0010r\nV>\u0011Q8gUmR\u0011H";
      c[12] = "cO\u0005I\u0013\u0003`\u001cF\tc\u0011YKCK\u0019\u001e4H\u0010\bYncO\u0005I\u0013\u0003`\u001cF\tc";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, gQ.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(472891582026243L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(472891582026243L, 0L);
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
            var23 = f(472891582026243L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'f' && var8 != 'i' && var8 != 210 && var8 != 237) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 250) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'H') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'f') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'i') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 210) {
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
         throw new RuntimeException("a/gQ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
