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
import java.util.concurrent.atomic.AtomicLong;

public class Gp {
   private static final AtomicLong I = new AtomicLong();
   public static FZ A;
   public static FZ E;
   public static FZ k;
   public static FZ R;
   public static FZ m;
   public static FZ J;
   private static final long a = odd.Gs(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[12];
   private static final String[] c = new String[12];

   public static long a() {
      return I.get();
   }

   static void w(Object[] var0) {
      I.incrementAndGet();
   }

   public static void T() {
      long var0 = a ^ 38977385635159L;
      long var2 = var0 ^ 11027307679980L;
      I.incrementAndGet();
      FZ var10001 = A;
      r(new Object[]{var2, var10001});
      var10001 = E;
      r(new Object[]{var2, var10001});
      a<"Ç">(1366271109718921625L, var0);
      FZ var10002 = k;
      r(new Object[]{var2, var10002});

      try {
         var10001 = R;
         r(new Object[]{var2, var10001});
         var10001 = m;
         r(new Object[]{var2, var10001});
         var10001 = J;
         r(new Object[]{var2, var10001});
         J = null;
         m = null;
         R = null;
         k = null;
         E = null;
         A = null;
         if (!a<"Ç">(1366090654516871879L, var0)) {
            a<"Ç">("QSc2fc", 1366185829253376556L, var0);
         }
      } catch (Pl var5) {
         throw a<"Ç">(var5, 1366042863733327515L, var0);
      }
   }

   private static void r(Object[] var0) {
      long var2 = (Long)var0[0];
      FZ var1 = (FZ)var0[1];
      var2 = a ^ var2;
      String var4 = a<"Ç">(5600694565101735637L, var2);

      FZ var10000;
      label20: {
         try {
            var10000 = var1;
            if (var4 != null) {
               break label20;
            }

            if (var1 == null) {
               return;
            }
         } catch (Pl var5) {
            throw a<"Ç">(var5, 5600642724190296535L, var2);
         }

         var10000 = var1;
      }

      var10000.m();
   }

   static {
      b();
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
         case 0 -> 30;
         case 1 -> 41;
         case 2 -> 19;
         case 3 -> 10;
         case 4 -> 57;
         case 5 -> 45;
         case 6 -> 28;
         case 7 -> 63;
         case 8 -> 47;
         case 9 -> 32;
         case 10 -> 5;
         case 11 -> 61;
         case 12 -> 29;
         case 13 -> 11;
         case 14 -> 60;
         case 15 -> 20;
         case 16 -> 16;
         case 17 -> 53;
         case 18 -> 13;
         case 19 -> 58;
         case 20 -> 50;
         case 21 -> 33;
         case 22 -> 38;
         case 23 -> 36;
         case 24 -> 22;
         case 25 -> 3;
         case 26 -> 46;
         case 27 -> 1;
         case 28 -> 23;
         case 29 -> 52;
         case 30 -> 21;
         case 31 -> 27;
         case 32 -> 31;
         case 33 -> 0;
         case 34 -> 25;
         case 35 -> 43;
         case 36 -> 9;
         case 37 -> 37;
         case 38 -> 2;
         case 39 -> 56;
         case 40 -> 40;
         case 41 -> 12;
         case 42 -> 18;
         case 43 -> 49;
         case 44 -> 4;
         case 45 -> 51;
         case 46 -> 39;
         case 47 -> 54;
         case 48 -> 34;
         case 49 -> 7;
         case 50 -> 14;
         case 51 -> 55;
         case 52 -> 26;
         case 53 -> 6;
         case 54 -> 24;
         case 55 -> 44;
         case 56 -> 17;
         case 57 -> 62;
         case 58 -> 59;
         case 59 -> 42;
         case 60 -> 35;
         case 61 -> 48;
         case 62 -> 15;
         default -> 8;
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

   private static void b() {
      b[0] = "\t\u0004\u0019\u0006";
      b[1] = boolean.class;
      c[1] = "java/lang/Boolean";
      b[2] = "-`\\w";
      b[3] = "\u0004G\u0012]";
      b[4] = "\u0005ZX\u0005";
      b[5] = "i&\u0011/h=b)\u0000`\u0015%q.\t)";
      b[6] = void.class;
      c[6] = "java/lang/Void";
      b[7] = "'\u000fToLS,\u0000E -]'\u000bAz";
      b[8] = "D]\\HW\u0018HHH-\"{Q^ZM\u001b\t_\u000eZ-";
      b[9] = "qVo\u0010G_:Wg\u000e~[H\u001ch\u000e\u000eB/O<\u0019\u00052rBi\u001b\u000eU!\u0016~\u0010~";
      b[10] = "bY=\n\u001d#)M*\u001eo!X\u001d-\\Q\"8\u001a$\u000fRG";
      b[11] = "\u0011EG;--ZQP/_*+\u0001Wma,K\u0006^>bI\u0017BJ.\"yTS]a_";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, Gp.class.getClassLoader());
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
            var12 = b(513714722324057L, 0L);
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
            var23 = b(513714722324057L, 0L);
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
            var23 = b(513714722324057L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 220 && var8 != 241 && var8 != 200 && var8 != 'O') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'f') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 199) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 220) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 241) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 200) {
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
         throw new RuntimeException("a/Gp" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
