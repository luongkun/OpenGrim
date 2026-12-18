package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;

public record gI(t nP, t n0) {
   public static final gI o;
   public static final gI s;
   public static final gI L;
   private static final Object[] a = new Object[10];
   private static final String[] b = new String[10];

   public gI(t nP, t n0) {
      Objects.requireNonNull(nP, null);
      Objects.requireNonNull(n0, null);
      this.nP = nP;
      this.n0 = n0;
   }

   public t J(boolean var1) {
      return var1 ? this.nP : this.n0;
   }

   static {
      long var0 = odd.oc(MethodHandles.lookup().lookupClass()) ^ 138418093621821L;
      a();
      o = new gI(
         a<"L">(300L, a<"j">(-7387614496537465368L, var0), -7387476373111154407L, var0),
         a<"L">(300L, a<"j">(-7387582008945213040L, var0), -7387476373111154407L, var0)
      );
      s = new gI(
         a<"L">(300L, a<"j">(-7387862048426977325L, var0), -7387476373111154407L, var0),
         a<"L">(300L, a<"j">(-7387683470326962290L, var0), -7387476373111154407L, var0)
      );
      L = new gI(
         a<"L">(250L, a<"j">(-7387862048426977325L, var0), -7387476373111154407L, var0),
         a<"L">(250L, a<"j">(-7387683470326962290L, var0), -7387476373111154407L, var0)
      );
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (b[var4] != null) {
         return var4;
      }

      Object var5 = a[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 34;
         case 1 -> 22;
         case 2 -> 8;
         case 3 -> 9;
         case 4 -> 50;
         case 5 -> 58;
         case 6 -> 39;
         case 7 -> 36;
         case 8 -> 54;
         case 9 -> 26;
         case 10 -> 14;
         case 11 -> 47;
         case 12 -> 56;
         case 13 -> 52;
         case 14 -> 35;
         case 15 -> 28;
         case 16 -> 27;
         case 17 -> 62;
         case 18 -> 44;
         case 19 -> 11;
         case 20 -> 42;
         case 21 -> 10;
         case 22 -> 5;
         case 23 -> 40;
         case 24 -> 19;
         case 25 -> 18;
         case 26 -> 30;
         case 27 -> 29;
         case 28 -> 0;
         case 29 -> 15;
         case 30 -> 41;
         case 31 -> 57;
         case 32 -> 55;
         case 33 -> 3;
         case 34 -> 33;
         case 35 -> 4;
         case 36 -> 7;
         case 37 -> 32;
         case 38 -> 21;
         case 39 -> 51;
         case 40 -> 43;
         case 41 -> 16;
         case 42 -> 63;
         case 43 -> 61;
         case 44 -> 37;
         case 45 -> 38;
         case 46 -> 23;
         case 47 -> 45;
         case 48 -> 13;
         case 49 -> 31;
         case 50 -> 12;
         case 51 -> 53;
         case 52 -> 20;
         case 53 -> 59;
         case 54 -> 48;
         case 55 -> 17;
         case 56 -> 24;
         case 57 -> 1;
         case 58 -> 6;
         case 59 -> 2;
         case 60 -> 46;
         case 61 -> 60;
         case 62 -> 25;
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

      b[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      a[0] = "pDgh";
      a[1] = "mz{j";
      a[2] = "}O \u000b";
      a[3] = long.class;
      b[3] = "java/lang/Long";
      a[4] = "vK\u0017:l\u001a}D\u0006u\r\u0014vO\u0002/";
      a[5] = "\u0014coIq~K z*Z\u0011\u0000`}\u0013lz\u000f;c";
      a[6] = "r\u0005;\u001a\u001cj-F.y5\u0005f\u0006)@\u0001ni]7";
      a[7] = "\u0000\u000bpo\n\u000e_He\f\u0017a\u0014\bb5\u0017\n\u001bS|";
      a[8] = "m-\u0002+\u001d1mpR7b\u001aW/\u0006y\u0007*7w\u0017)\u001cC'-\n|\r((v\u0014EX{<{\u00167X&lgi";
      a[9] = "2_~ge1m\u001ck\u0004m^&\\l=x5)\u0007r";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = a[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(b[var4], false, gI.class.getClassLoader());
            a[var4] = var5;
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
      Object var5 = a[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = b[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            a[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  a[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(287608441433100L, 0L);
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
      Object var5 = a[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = b[var4];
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
            a[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(287608441433100L, 0L);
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
                  a[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(287608441433100L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 198 && var8 != 199 && var8 != 'j' && var8 != 'a') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)a[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 255) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'L') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)a[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 198) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 199) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'j') {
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
         throw new RuntimeException("a/gI" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
