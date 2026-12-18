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

public class Le extends L5 {
   private final double[] u = new double[1];
   private final double[] Q = new double[1];
   private final double[] x = new double[1];
   private final double[] U = new double[1];
   private static boolean H;
   private static final long a = odd.tN(MethodHandles.lookup().lookupClass());
   private static final Object[] e = new Object[37];
   private static final String[] f = new String[37];

   private Le(sy var1) {
      super(var1);
   }

   public static Le T(A1 var0, float var1, MH var2, vZ var3) {
      long var4 = a ^ 112590822957768L;
      return new Le(new sy(var0, var3, b<"Þ">(var2, 1, 5861000624521165564L, var4), new double[]{var1}));
   }

   public float D() {
      long var1 = a ^ 130372006632851L;
      return (float)b<"X">(b<"Ü">(this, 7927456132943742098L, var1), 0, 7926603713987829823L, var1);
   }

   public float G() {
      long var1 = a ^ 132894315811298L;
      return (float)b<"X">(b<"Ü">(this, 2482315822689863907L, var1), 0, 2485054472488379850L, var1);
   }

   public float W() {
      long var1 = a ^ 91863668102141L;
      return (float)b<"X">(b<"Ü">(this, -6886603855217276164L, var1), 0, -6886650701101877563L, var1);
   }

   public void s(float var1, t var2) {
      long var3 = a ^ 137534580092205L;
      this.u[0] = var1;
      b<"X">(b<"Ü">(this, -2396494594134756308L, var3), this.u, var2, -2397034659860911029L, var3);
   }

   public void t(float var1, t var2, long var3) {
      long var5 = a ^ 90814891645066L;
      this.u[0] = var1;
      b<"X">(b<"Ü">(this, -1505645577341959797L, var5), this.u, var2, var3, -1507527843597516269L, var5);
   }

   public void M(float var1, CFO var2, float var3) {
      long var4 = a ^ 54465858385223L;
      this.u[0] = var1;
      this.Q[0] = var3;
      b<"X">(b<"Ü">(this, -8730302360114795450L, var4), this.u, var2, this.Q, -8730757102025692025L, var4);
   }

   public void I(float var1) {
      long var2 = a ^ 84813894330829L;
      this.u[0] = var1;
      b<"X">(b<"Ü">(this, -7323485315703410484L, var2), this.u, -7323648255868902645L, var2);
   }

   public void h(N0 var1) {
      long var2 = a ^ 52555770137400L;
      b<"X">(b<"Ü">(this, 4082691217349726777L, var2), var1, 4082100641811466761L, var2);
   }

   public void m(float var1, zy var2) {
      long var3 = a ^ 72092138111752L;
      this.u[0] = var1;
      b<"X">(b<"Ü">(this, 3501773397803063817L, var3), this.u, var2, 3502002206717157291L, var3);
   }

   public void n(float var1, zy var2, float var3, float var4, CFO var5) {
      long var6 = a ^ 37208226439385L;
      this.Q[0] = var1;
      this.x[0] = var3;
      this.U[0] = var4;
      b<"X">(b<"Ü">(this, 1389831197732960728L, var6), this.Q, var2, this.x, this.U, var5, 1388937444861381026L, var6);
   }

   public static void e(boolean var0) {
      H = var0;
   }

   public static boolean P() {
      return H;
   }

   public static boolean Q() {
      boolean var0 = P();
      return !var0;
   }

   static {
      long var0 = a ^ 99567171376412L;
      b();
      if (!b<"Þ">(2778144498429135912L, var0)) {
         b<"Þ">(true, 2777707123974484582L, var0);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 14;
         case 1 -> 3;
         case 2 -> 38;
         case 3 -> 53;
         case 4 -> 58;
         case 5 -> 43;
         case 6 -> 45;
         case 7 -> 21;
         case 8 -> 4;
         case 9 -> 39;
         case 10 -> 1;
         case 11 -> 0;
         case 12 -> 20;
         case 13 -> 30;
         case 14 -> 57;
         case 15 -> 63;
         case 16 -> 37;
         case 17 -> 62;
         case 18 -> 19;
         case 19 -> 33;
         case 20 -> 17;
         case 21 -> 51;
         case 22 -> 6;
         case 23 -> 11;
         case 24 -> 12;
         case 25 -> 46;
         case 26 -> 47;
         case 27 -> 13;
         case 28 -> 32;
         case 29 -> 52;
         case 30 -> 42;
         case 31 -> 56;
         case 32 -> 7;
         case 33 -> 35;
         case 34 -> 55;
         case 35 -> 48;
         case 36 -> 26;
         case 37 -> 36;
         case 38 -> 15;
         case 39 -> 8;
         case 40 -> 2;
         case 41 -> 49;
         case 42 -> 54;
         case 43 -> 27;
         case 44 -> 23;
         case 45 -> 40;
         case 46 -> 10;
         case 47 -> 28;
         case 48 -> 34;
         case 49 -> 41;
         case 50 -> 50;
         case 51 -> 18;
         case 52 -> 9;
         case 53 -> 44;
         case 54 -> 16;
         case 55 -> 61;
         case 56 -> 31;
         case 57 -> 25;
         case 58 -> 29;
         case 59 -> 22;
         case 60 -> 5;
         case 61 -> 59;
         case 62 -> 24;
         default -> 60;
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
      e[0] = "-\r\u001cp";
      e[1] = "p2";
      e[2] = void.class;
      f[2] = "java/lang/Void";
      e[3] = ".\u000b\u0016m";
      e[4] = "zx";
      e[5] = "Q~G\u0006";
      e[6] = "we";
      e[7] = "\u0012+:";
      e[8] = "uo";
      e[9] = "y9\u0001:l";
      e[10] = "\u0011\u000b";
      e[11] = "-J";
      e[12] = "B(";
      e[13] = "\u0017\u0007";
      e[14] = "}\u0001";
      e[15] = long.class;
      f[15] = "java/lang/Long";
      e[16] = int.class;
      f[16] = "java/lang/Integer";
      e[17] = double.class;
      f[17] = "java/lang/Double";
      e[18] = "\u00158qs";
      e[19] = "\u0013iCe";
      e[20] = ",z:`";
      e[21] = boolean.class;
      f[21] = "java/lang/Boolean";
      e[22] = "*F\u0018\u0014\u000b?!I\t[j1*B\r\u0001";
      e[23] = "\"P6g\u0012\u0010q\u001e,\r6w*G\"p\u0013H#N7si\u001cz\\3q\u000eN)Q(\r";
      e[24] = "\\Guz4J\u000f\to\u00105-WUbh)GST5zO\u0014XKhn4\u0010_Cf\u0010";
      e[25] = "\u001e\u0000)WwhDZqB\u001e<$\tmBw7\u0014\u0014h\u0015#Q\u001d\u0002dJ`*\u0019\u0005lD\u001e";
      e[26] = "Y)SJze\ngI |\u0002Q>G]{=X7R^\u0001i\u0001%V\\f;R(M ";
      e[27] = "`qX\u0005\\N:+\u0000\u00105:Zw\u0019\u0005_\f=$W\u001f";
      e[28] = "e\bn\u0005CT6FtoQ3n\u001ay\u0017^Yj\u001b.\u00058\u000e=\u001dl\r\u0001^h\u0015)o\u0001Uu\u0011j\u0014\u0005R}\u001f\u0014";
      e[29] = "[;#*=?\bu9@\u001fXP)48 2T(c*FfRy+/!&R76@/4T=?*+5\u0003/Yy *^;\"}'\"PE";
      e[30] = "S\u0002@J[\u0010\u0000LZ DwX\u0010WXF\u001d\\\u0011\u0000J K\f\u0010PR_M\u000b\u001dX \u0019\u0011C\u001bD[\u001d\u0016K\u0015:";
      e[31] = "\u0005sk\ryT_)3\u0018\u00105?z/\u0018y\u000b\u000fg*O-m";
      e[32] = "-\u0005v'_\u0006~KlMNa&\u0017a5B\u000b\"\u00166'$\\u\u0010t/\u001d\f \u00181MM\u00022\u0016h*\u001f\u00060\u0001\ftB\u0013(\u0005wpE\u001b&{";
      e[33] = "u\u001e\u000bdD\u0019w\\N$!>\u0019L\u0018pK\u0007'ALeH|sH\u0019b[CzA\fa!\u0010&]\fzD\u0012d\u0018L\u001f";
      e[34] = "X/DI~S\u000ba^#{4P8P^\u007f\u000bY1E]\u0005_\u0000#A_b\rS.Z#";
      e[35] = "G]\u0017M/q\u0014\u0013\r'\u000b\u0016NR\u0007D*&\u001bB\u0011\u001aT/CQ\nY/+DY\u0004'";
      e[36] = "gu\u0000#G\u00034;\u001aIUdlg\u00171Z\u000ehf@#<X8g\u0010;C^?j\u0018IU\bhs\u001c#Q\t?az P\t}m\u0010$Q^o\u000bD\"\u0000\u0016jl\u0004\"N\u000b\u00052\u001c;[\u001a~6\u001b3Ud";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, Le.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  e[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(1596172326858121L, 0L);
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
      Object var5 = e[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(1596172326858121L, 0L);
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
                  e[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(1596172326858121L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 220 && var8 != 'j' && var8 != 209 && var8 != 244) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'X') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 222) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 220) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'j') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 209) {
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
         throw new RuntimeException("a/Le" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
