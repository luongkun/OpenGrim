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

public record dL(CEO DU, sE ME, wY wK, double b4, CJF Nk, ek p4, List<nr> vk) {
   private static final long a = odd.eS(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[19];
   private static final String[] c = new String[19];

   public dL(CEO DU, sE ME, wY wK, double b4, CJF Nk, ek p4, List<nr> vk) {
      long var9 = a ^ 3566297466393L;
      super();
      Objects.requireNonNull(DU, null);
      Objects.requireNonNull(ME, null);
      Objects.requireNonNull(wK, null);
      a<"j">(null, b4, 1732194854693206321L, var9);
      if (wK == a<"A">(1731894785090085997L, var9) && b4 < 1.0) {
         throw new IllegalArgumentException((String)null);
      }

      Objects.requireNonNull(Nk, null);
      Objects.requireNonNull(p4, null);
      vk = a<"j">(null, vk, 1731975901585077558L, var9);
      double var11 = -1.0;

      for (nr var14 : vk) {
         if (a<"ÿ">(var14, 1732117396559432100L, var9) < var11) {
            a<"ÿ">(var14, 1732117396559432100L, var9);
            throw new IllegalArgumentException((String)null);
         }

         var11 = a<"ÿ">(var14, 1732117396559432100L, var9);
      }

      this.DU = DU;
      this.ME = ME;
      this.wK = wK;
      this.b4 = b4;
      this.Nk = Nk;
      this.p4 = p4;
      this.vk = vk;
   }

   public static dL w(double var0) {
      long var2 = a ^ 44377480522904L;
      return new dL(
         a<"A">(-5580101914936724534L, var2),
         a<"A">(-5580092731152815638L, var2),
         a<"A">(-5581712269035188500L, var2),
         4.0,
         a<"j">(var0, -5580221952007034398L, var2),
         a<"A">(-5582082266228740071L, var2),
         List.of()
      );
   }

   static {
      a();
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
         case 0 -> 38;
         case 1 -> 20;
         case 2 -> 34;
         case 3 -> 16;
         case 4 -> 6;
         case 5 -> 24;
         case 6 -> 43;
         case 7 -> 50;
         case 8 -> 53;
         case 9 -> 17;
         case 10 -> 63;
         case 11 -> 58;
         case 12 -> 14;
         case 13 -> 35;
         case 14 -> 61;
         case 15 -> 44;
         case 16 -> 8;
         case 17 -> 12;
         case 18 -> 46;
         case 19 -> 54;
         case 20 -> 52;
         case 21 -> 60;
         case 22 -> 18;
         case 23 -> 42;
         case 24 -> 4;
         case 25 -> 3;
         case 26 -> 30;
         case 27 -> 33;
         case 28 -> 27;
         case 29 -> 62;
         case 30 -> 40;
         case 31 -> 32;
         case 32 -> 41;
         case 33 -> 19;
         case 34 -> 22;
         case 35 -> 0;
         case 36 -> 37;
         case 37 -> 23;
         case 38 -> 9;
         case 39 -> 25;
         case 40 -> 29;
         case 41 -> 36;
         case 42 -> 28;
         case 43 -> 51;
         case 44 -> 59;
         case 45 -> 11;
         case 46 -> 39;
         case 47 -> 5;
         case 48 -> 55;
         case 49 -> 1;
         case 50 -> 15;
         case 51 -> 7;
         case 52 -> 49;
         case 53 -> 10;
         case 54 -> 47;
         case 55 -> 21;
         case 56 -> 2;
         case 57 -> 57;
         case 58 -> 45;
         case 59 -> 48;
         case 60 -> 13;
         case 61 -> 26;
         case 62 -> 56;
         default -> 31;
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
      b[0] = "-\\'i";
      b[1] = "y8T\tX";
      b[2] = "m\u007f?\u000e";
      b[3] = "?9\u007f\rZ";
      b[4] = double.class;
      c[4] = "java/lang/Double";
      b[5] = "\r:<.";
      b[6] = "\u0014g\u0005x";
      b[7] = "\u000bS=q\u001fT\u0000\\,>bL\u0013[%w";
      b[8] = "RhX\u00103+L`B_Q7K}";
      b[9] = "\u001bh?b";
      b[10] = "\u001e\u00171BT.\u0015\u0018 \r5 \u001e\u0013$W";
      b[11] = "\u001ecL\u0003'\u001a^j\u0014\u0006H}$`\u0015\u0001*H\u0019 \u001cY/";
      b[12] = "S_\u001a3\\w\u0014K\u00002-Jo\r\u000fbIe\u0004A\rn@\u000fRS\u00183\u001ct\tK\u001bm-2\fH]?Vi\u0014K\u0003\u000e";
      b[13] = "\n\u000ba(3\u000fS\u0000e\u0012\u0007l\n\u000ba(3\u000fS\u0000e";
      b[14] = " \u0010~)rp~\u0010yb\u000ep.r8:th\"\u00113<lh\u001e";
      b[15] = "`w\r)l~'c\u0017(\u001dj\\%\u0018xyl7i\u001atp\u0006gq\re!elw\u0015e\u001d=5b\u0006(~63z\u0006\u0014";
      b[16] = "Rq<MJD\u0001x*TtIhz,P\u0005\u001b\u000bq*H\u0005'Rq<MJD\u0001x*Tt";
      b[17] = "^Z$}NU\u0017K\"$rsg\u000fp&\u0011\r\u0003Fa H";
      b[18] = "\u0017|>*kJ@r9 \u0007`,5-(d^Tb#/n";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, dL.class.getClassLoader());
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
            var12 = b(758092066691837L, 0L);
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
            var23 = b(758092066691837L, 0L);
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
            var23 = b(758092066691837L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 253 && var8 != 233 && var8 != 'A' && var8 != 'L') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 255) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'j') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 253) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 233) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'A') {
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
         throw new RuntimeException("a/dL" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
