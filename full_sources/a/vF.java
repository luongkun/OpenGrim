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

class vF implements CharSequence {
   final MY this$0;
   private static final long a = odd.zU(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[16];
   private static final String[] c = new String[16];

   private vF(MY var1) {
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
   }

   @Override
   public int length() {
      long var1 = a ^ 111028132176551L;
      return a<"ü">(a<"e">(this.this$0, -2357542924748630280L, var1), -2357629926326341532L, var1);
   }

   @Override
   public char charAt(int var1) {
      long var2 = a ^ 47967538549057L;
      return a<"ü">(a<"e">(this.this$0, -6003830011849136866L, var2), var1, -6003400454838719339L, var2);
   }

   @Override
   public CharSequence subSequence(int var1, int var2) {
      long var3 = a ^ 131430003583570L;
      String var10000 = a<"Ý">(1710388955799930113L, var3);
      Objects.checkFromToIndex(var1, var2, a<"ü">(a<"e">(this.this$0, 1710594082684968461L, var3), 1710549138576324753L, var3));
      String var5 = var10000;
      StringBuilder var6 = new StringBuilder(var2 - var1);
      int var7 = var1;

      while (true) {
         if (var7 < var2) {
            try {
               var9 = var6;
               if (var5 != null) {
                  break;
               }

               var6.append(a<"ü">(a<"e">(this.this$0, 1710594082684968461L, var3), var7, 1710522605655480198L, var3));
               var7++;
               if (var5 == null) {
                  continue;
               }
            } catch (Pl var8) {
               throw a<"Ý">(var8, 1710789688401274946L, var3);
            }
         }

         var9 = var6;
         break;
      }

      return var9.toString();
   }

   @Override
   public String toString() {
      long var1 = a ^ 105433970963089L;
      return a<"ü">(this, 0, a<"ü">(a<"e">(this.this$0, -3495241714524928306L, var1), -3495286938888380334L, var1), -3495162696747859430L, var1).toString();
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
         case 0 -> 45;
         case 1 -> 18;
         case 2 -> 13;
         case 3 -> 33;
         case 4 -> 41;
         case 5 -> 22;
         case 6 -> 60;
         case 7 -> 35;
         case 8 -> 48;
         case 9 -> 21;
         case 10 -> 57;
         case 11 -> 38;
         case 12 -> 25;
         case 13 -> 7;
         case 14 -> 17;
         case 15 -> 40;
         case 16 -> 42;
         case 17 -> 61;
         case 18 -> 24;
         case 19 -> 3;
         case 20 -> 47;
         case 21 -> 37;
         case 22 -> 43;
         case 23 -> 50;
         case 24 -> 5;
         case 25 -> 12;
         case 26 -> 26;
         case 27 -> 53;
         case 28 -> 14;
         case 29 -> 4;
         case 30 -> 16;
         case 31 -> 15;
         case 32 -> 20;
         case 33 -> 8;
         case 34 -> 2;
         case 35 -> 29;
         case 36 -> 11;
         case 37 -> 34;
         case 38 -> 6;
         case 39 -> 56;
         case 40 -> 27;
         case 41 -> 39;
         case 42 -> 0;
         case 43 -> 36;
         case 44 -> 28;
         case 45 -> 1;
         case 46 -> 49;
         case 47 -> 62;
         case 48 -> 46;
         case 49 -> 10;
         case 50 -> 44;
         case 51 -> 32;
         case 52 -> 30;
         case 53 -> 58;
         case 54 -> 52;
         case 55 -> 19;
         case 56 -> 63;
         case 57 -> 55;
         case 58 -> 59;
         case 59 -> 23;
         case 60 -> 9;
         case 61 -> 31;
         case 62 -> 51;
         default -> 54;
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
      b[0] = "'f\u001d+";
      b[1] = "#izq";
      b[2] = ")\u0016`5";
      b[3] = int.class;
      c[3] = "java/lang/Integer";
      b[4] = "hyPKw\u0019cvA\u0004\u001a\u001dcjuO(\u0000gvEO";
      b[5] = char.class;
      c[5] = "java/lang/Character";
      b[6] = "l!6i";
      b[7] = "DWz0\u0006)OXk\u007f{1\\_b6";
      b[8] = "{-Z=";
      b[9] = "\u0011m?d9\u0010\u001ab.+X\u001e\u0011i*q";
      b[10] = "\u0005n\u0014g;aLn\u001byTA<k\u0015p+#\u0003kGe*\u001c\u00075OpmfV8\u001dnT";
      b[11] = "{\u0007\u0011I\u0002`%\u0014OIcjGQ\u0012\u0004\u001dg%W\u0012^R\r";
      b[12] = "?\u0011E:\\}9\u0010EA3\u0002?C[1\r\u007fvCT/";
      b[13] = "'}zGF\u0007n}uY)>\u001ex{PVE!x)EWz";
      b[14] = "n\u001e\u001c[V\t=\u001f@\u0003l\u0000WG[\u0011\r\rh\u0003\u001c^\u0010ij\u0000Q\u0000\bV.G\u001e\u001dl";
      b[15] = "6!~V\\Se \"\u000efHr/\u0018\u0001\u001fNb#(\u0001f\tl\"<SY\t>7=l\\Ph:|S\\\u0002};CV\u0019Mt\"&\u0006\u0003W5E";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, vF.class.getClassLoader());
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
            var12 = b(668507796835841L, 0L);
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
            var23 = b(668507796835841L, 0L);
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
            var23 = b(668507796835841L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'e' && var8 != 245 && var8 != 203 && var8 != 'S') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 252) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 221) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'e') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 245) {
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
         throw new RuntimeException("a/vF" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
