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
import java.util.List;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;

public record oZ(r1 CE, List<m8> Rf, CJ cw) {
   static final oZ u = new oZ(var0 -> {
      long var1 = oZ.a ^ 1496557274770L;
      return a<"É">(a<"L">(-2368044480487074887L, var1), -2367837868822116267L, var1);
   }, List.of(), var0 -> List.of());
   private static final long a = odd.DP(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[25];
   private static final String[] c = new String[25];

   public oZ(r1 CE, List<m8> Rf, CJ cw) {
      Objects.requireNonNull(CE, null);
      Rf = List.copyOf(Objects.requireNonNull(Rf, null));
      Objects.requireNonNull(cw, null);
      this.CE = CE;
      this.Rf = Rf;
      this.cw = cw;
   }

   oZ q(r1 var1) {
      return new oZ(Objects.requireNonNull(var1, null), this.Rf, this.cw);
   }

   oZ o(m8 var1) {
      ArrayList var2 = new ArrayList<>(this.Rf);
      var2.add(Objects.requireNonNull(var1, null));
      return new oZ(this.CE, var2, this.cw);
   }

   oZ y(List<? extends m8> var1) {
      return new oZ(this.CE, List.copyOf(var1), this.cw);
   }

   oZ C(CJ var1) {
      return new oZ(this.CE, this.Rf, Objects.requireNonNull(var1, null));
   }

   oI h(xu var1) {
      long var2 = a ^ 45145908574110L;
      ArrayList var4 = new ArrayList(this.Rf.size());

      for (m8 var6 : this.Rf) {
         var4.add(Objects.requireNonNull(a<"õ">(var6, var1, -1283669216609368071L, var2), null));
      }

      return a<"É">(
         Objects.requireNonNull(a<"õ">(this.CE, var1, -1284064300847747433L, var2), null),
         var4,
         Objects.requireNonNull(a<"õ">(this.cw, var1, -1285606806498635408L, var2), null),
         -1284243942654010281L,
         var2
      );
   }

   static oI X(VM var0, List<? extends LG> var1, List<? extends KT> var2) {
      long var3 = a ^ 137182178180432L;
      ArrayList var5 = new ArrayList(var1.size());

      for (LG var7 : var1) {
         a<"õ">(Objects.requireNonNull(var7, null), -1954306618499033541L, var3).ifPresent(var5::add);
      }

      ArrayList var10 = new ArrayList(var2.size());

      for (KT var8 : var2) {
         g0 var9 = a<"õ">(Objects.requireNonNull(var8, null), -1954059597869030272L, var3);
         if (a<"õ">(var9, -1954558683229516557L, var3)) {
            var10.add(var9);
         }
      }

      return a<"õ">(Objects.requireNonNull(var0, null), var5, var10, -1954399394359176576L, var3);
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
         case 0 -> 1;
         case 1 -> 53;
         case 2 -> 33;
         case 3 -> 48;
         case 4 -> 35;
         case 5 -> 54;
         case 6 -> 23;
         case 7 -> 13;
         case 8 -> 44;
         case 9 -> 46;
         case 10 -> 24;
         case 11 -> 21;
         case 12 -> 32;
         case 13 -> 40;
         case 14 -> 50;
         case 15 -> 62;
         case 16 -> 26;
         case 17 -> 11;
         case 18 -> 6;
         case 19 -> 47;
         case 20 -> 56;
         case 21 -> 7;
         case 22 -> 2;
         case 23 -> 57;
         case 24 -> 63;
         case 25 -> 59;
         case 26 -> 15;
         case 27 -> 14;
         case 28 -> 52;
         case 29 -> 39;
         case 30 -> 31;
         case 31 -> 5;
         case 32 -> 0;
         case 33 -> 43;
         case 34 -> 61;
         case 35 -> 29;
         case 36 -> 37;
         case 37 -> 22;
         case 38 -> 9;
         case 39 -> 34;
         case 40 -> 3;
         case 41 -> 17;
         case 42 -> 42;
         case 43 -> 51;
         case 44 -> 49;
         case 45 -> 16;
         case 46 -> 55;
         case 47 -> 25;
         case 48 -> 19;
         case 49 -> 58;
         case 50 -> 10;
         case 51 -> 28;
         case 52 -> 20;
         case 53 -> 12;
         case 54 -> 4;
         case 55 -> 60;
         case 56 -> 41;
         case 57 -> 27;
         case 58 -> 18;
         case 59 -> 45;
         case 60 -> 38;
         case 61 -> 8;
         case 62 -> 30;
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

      c[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      b[0] = "(\b0\r";
      b[1] = boolean.class;
      c[1] = "java/lang/Boolean";
      b[2] = "rnTg";
      b[3] = "8\u000btO(@&\u0003n\u0000J\\!\u001e";
      b[4] = "FT\u000fh";
      b[5] = "<p\u007fn";
      b[6] = " ;.\r";
      b[7] = "I\u001e\\\u0010EqW\u0016F_$tW\u0016E\u001f\nh";
      b[8] = "Aj\u00172";
      b[9] = "4mGv";
      b[10] = "r:`3";
      b[11] = "C\u0003[C";
      b[12] = "q$\\q";
      b[13] = "!\u0002~\u000f";
      b[14] = " \u0002]$5=+\rLkT3 \u0006H1";
      b[15] = "\u001c\u000b=4B6XPm\"|\u0007\"\u0005cv\u001deX\u0001w\"\u0018Y\u0018Z95\re@\n<*|";
      b[16] = "`.!K\t\u00040'1N6\\Pz'IW\t*~3\u001dR5l-)\u0012RN78&\u00146";
      b[17] = "u#\u007f_l /! F\u001cMDyrGbau#p\u0018{";
      b[18] = "-h\u001b\u0016\u001e\n)i\u001a\u0016\u007fL\u0014?\u0014O\u0001C%e\u0016\u0010\u00183-h\u001b\u0016\u001e\n)i\u001a\u0016\u007f";
      b[19] = "\u001bPP(\u0010\"AML1l\u0018 TX)\u0003 \u0018UJdl";
      b[20] = "<5\tQrQ='D>m\b!>\u0012Z~icc\u0017Xs\u0004:;\u0003@\u0013";
      b[21] = "?{T7\u0017I~)I2~v\u0000/Oq\u001f\u0005z+[%\u001a99wOq\u001f\u0000=vNq~";
      b[22] = "\u000f\f0\u0013.q\u000b\r1\u0013O\u00066P5\u001239\n\be\u0017,H\f\u000bjP>tT[oOOrF\u000b6O=yJW:,";
      b[23] = "v(\u00100TB-=\u001f60XJ|\u001ad\fWrxK%Y9";
      b[24] = "l!\u0005N\b&l'K\u00100\bSg\\\u001b\u000f9jc]\u001a\u000fXi?\u0004\u0003Ad1o\u0001\u001c0b2`F\u000e\f:beY\u007f\n(2<Y\r\u0001$n0:";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, oZ.class.getClassLoader());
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
            var12 = b(987731705548241L, 0L);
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
            var23 = b(987731705548241L, 0L);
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
            var23 = b(987731705548241L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 241 && var8 != 'W' && var8 != 'L' && var8 != 'G') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 245) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 201) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 241) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'W') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'L') {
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
         throw new RuntimeException("a/oZ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
