package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.AbstractMap.SimpleImmutableEntry;

public class vC {
   private final List<fJ> c;
   private final int s;
   private final int S;
   private final Kj a;
   private static int[] R;
   private static final long b = odd.km(MethodHandles.lookup().lookupClass());
   private static final Object[] d = new Object[9];
   private static final String[] e = new String[9];

   private vC(C4 var1) {
      this.c = List.copyOf(var1.y);
      this.s = var1.p;
      this.S = var1.n;
      this.a = var1.d;
   }

   public static C4 Q() {
      long var0 = b ^ 11638234910808L;
      long var10001 = var0 ^ 28017951579144L;
      int var2 = (int)((var0 ^ 28017951579144L) >>> 32);
      int var3 = (int)((var0 ^ 28017951579144L) << 32 >>> 48);
      int var4 = (int)(var10001 << 48 >>> 48);
      return new C4(var2, var3, var4);
   }

   public List<fJ> j() {
      return this.c;
   }

   public int E() {
      return this.s;
   }

   public int f() {
      return this.S;
   }

   public Kj v() {
      return this.a;
   }

   public List<CNM> G() {
      long var1 = b ^ 119223039518057L;
      int[] var10000 = a<"M">(7035504255686167713L, var1);
      ArrayList var4 = new ArrayList(this.c.size());
      int[] var3 = var10000;
      Iterator var5 = this.c.iterator();

      while (true) {
         if (var5.hasNext()) {
            fJ var6 = (fJ)var5.next();

            try {
               var8 = var4;
               if (var3 != null) {
                  break;
               }

               var4.add(var6.gZ());
               if (var3 == null) {
                  continue;
               }
            } catch (Pl var7) {
               throw a<"M">(var7, 7034805104824058197L, var1);
            }
         }

         var8 = var4;
         break;
      }

      return var8;
   }

   public static void s(int[] var0) {
      R = var0;
   }

   public static int[] m() {
      return R;
   }

   static {
      long var0 = b ^ 107212636742735L;
      a();
      if (a<"M">(-2268358231666995833L, var0) != null) {
         a<"M">(new int[3], -2267854812518030934L, var0);
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (e[var4] != null) {
         return var4;
      }

      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 4;
         case 1 -> 36;
         case 2 -> 1;
         case 3 -> 23;
         case 4 -> 21;
         case 5 -> 15;
         case 6 -> 19;
         case 7 -> 41;
         case 8 -> 37;
         case 9 -> 10;
         case 10 -> 59;
         case 11 -> 32;
         case 12 -> 42;
         case 13 -> 12;
         case 14 -> 20;
         case 15 -> 60;
         case 16 -> 7;
         case 17 -> 39;
         case 18 -> 38;
         case 19 -> 49;
         case 20 -> 24;
         case 21 -> 33;
         case 22 -> 35;
         case 23 -> 48;
         case 24 -> 28;
         case 25 -> 62;
         case 26 -> 46;
         case 27 -> 26;
         case 28 -> 30;
         case 29 -> 43;
         case 30 -> 51;
         case 31 -> 27;
         case 32 -> 58;
         case 33 -> 31;
         case 34 -> 6;
         case 35 -> 52;
         case 36 -> 11;
         case 37 -> 29;
         case 38 -> 45;
         case 39 -> 17;
         case 40 -> 5;
         case 41 -> 34;
         case 42 -> 55;
         case 43 -> 44;
         case 44 -> 13;
         case 45 -> 22;
         case 46 -> 57;
         case 47 -> 18;
         case 48 -> 40;
         case 49 -> 54;
         case 50 -> 3;
         case 51 -> 0;
         case 52 -> 16;
         case 53 -> 2;
         case 54 -> 56;
         case 55 -> 25;
         case 56 -> 9;
         case 57 -> 50;
         case 58 -> 14;
         case 59 -> 47;
         case 60 -> 63;
         case 61 -> 61;
         case 62 -> 8;
         default -> 53;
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

      e[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      d[0] = "^8o#";
      d[1] = "]A";
      d[2] = void.class;
      e[2] = "java/lang/Void";
      d[3] = "}<";
      d[4] = "\u0001#H\u0004";
      d[5] = "4V\u001e)0%?Y\u000ffQ+4R\u000b<";
      d[6] = "7%\u0010J[\u000fo\"F&Uo15DVEPg<LD<Tc8P_\u0003\u0002j0B&";
      d[7] = "\u0015\tH}<\u0016M\u000e\u001e\u0011 v\u0012\u001aDqd\u000bP\u001fGp[OROD~5\u001bV\u000e\u001d\u0011";
      d[8] = "J\u0010\u000fh!\u001c\u0012\u0017Y\u0004#|M\u0003\u0003dy\u0001\u000f\u0006\u0000eF";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4], false, vC.class.getClassLoader());
            d[var4] = var5;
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = e[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            d[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  d[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(378290543714540L, 0L);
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = e[var4];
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
            d[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(378290543714540L, 0L);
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
                  d[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(378290543714540L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 231 && var8 != 237 && var8 != 238 && var8 != 239) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 225) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'M') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 231) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 237) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 238) {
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
         throw new RuntimeException("a/vC" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
