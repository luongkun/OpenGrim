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

public class Lx {
   private static final yj j = new tV(1);
   private static final yj ie = new ba();
   private static final yj Z = new tV(2);
   private static final yj m = new tV(3);
   private static final yj X = new tV(4);
   private static final yj H = new tV(5);
   private static final yj R = new C0C();
   private static final yj y = new sp();
   private static final yj T = new CPi(1.70158);
   private static final yj iP = new CPi(2.70158);
   private static final yj v = new CPi(2.5949095);
   private static final yj l = new Lw(0.3);
   private static final yj I = new Lw(0.45);
   private static final yj B = new aF();
   private static final yj C = new m5();
   public static final IL d;
   public static final IL f;
   public static final IL G;
   public static final IL o;
   public static final IL p;
   public static final IL h;
   public static final IL c;
   public static final IL i;
   public static final IL w;
   public static final IL J;
   public static final IL A;
   public static final IL O;
   public static final IL g;
   public static final IL Q;
   public static final IL z;
   public static final IL t;
   public static final IL L;
   public static final IL K;
   public static final IL a;
   public static final IL b;
   public static final IL u;
   public static final IL k;
   public static final IL F;
   public static final IL W;
   public static final IL P;
   public static final IL U;
   public static final IL V;
   public static final IL r;
   public static final IL S;
   public static final IL D;
   public static final IL q;
   public static final IL e;
   public static final IL E;
   public static final IL N;
   public static final IL s;
   public static final IL Y;
   public static final IL M;
   public static final IL n;
   public static final IL x;
   private static final long ab = odd.JN(MethodHandles.lookup().lookupClass());
   private static final Object[] bb = new Object[16];
   private static final String[] cb = new String[16];

   private static IL w(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = ab ^ var1;
      return new Lz((yj)var0[1], a<"Ã">(-3368412921546215291L, var1));
   }

   private static IL U(Object[] var0) {
      long var2 = (Long)var0[0];
      var2 = ab ^ var2;
      return new Lz((yj)var0[1], a<"Ã">(-1340483493913551298L, var2));
   }

   private static IL f(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = ab ^ var1;
      return new Lz((yj)var0[1], a<"Ã">(-1012629260816772932L, var1));
   }

   static {
      long var0 = ab ^ 21415092115100L;
      long var2 = var0 ^ 114281123850093L;
      long var4 = var0 ^ 56333191855099L;
      long var6 = var0 ^ 4981552089054L;
      a();
      d = a<"t">(0.25, 0.1, 0.25, 1.0, -6043307718159339618L, var0);
      f = a<"t">(0.42, 0.0, 1.0, 1.0, -6043307718159339618L, var0);
      G = a<"t">(0.0, 0.0, 0.58, 1.0, -6043307718159339618L, var0);
      o = a<"t">(0.42, 0.0, 0.58, 1.0, -6043307718159339618L, var0);
      p = a<"t">(0.45, 1.45, 0.49, 1.15, -6043307718159339618L, var0);
      yj var10001 = j;
      h = a<"t">(new Object[]{var6, var10001}, -6043484955797929952L, var0);
      var10001 = ie;
      c = a<"t">(new Object[]{var6, var10001}, -6043484955797929952L, var0);
      var10001 = ie;
      i = a<"t">(new Object[]{var4, var10001}, -6043369795271617194L, var0);
      var10001 = ie;
      w = a<"t">(new Object[]{var2, var10001}, -6043760912027253999L, var0);
      var10001 = Z;
      J = a<"t">(new Object[]{var6, var10001}, -6043484955797929952L, var0);
      var10001 = Z;
      A = a<"t">(new Object[]{var4, var10001}, -6043369795271617194L, var0);
      var10001 = Z;
      O = a<"t">(new Object[]{var2, var10001}, -6043760912027253999L, var0);
      var10001 = m;
      g = a<"t">(new Object[]{var6, var10001}, -6043484955797929952L, var0);
      var10001 = m;
      Q = a<"t">(new Object[]{var4, var10001}, -6043369795271617194L, var0);
      var10001 = m;
      z = a<"t">(new Object[]{var2, var10001}, -6043760912027253999L, var0);
      var10001 = X;
      t = a<"t">(new Object[]{var6, var10001}, -6043484955797929952L, var0);
      var10001 = X;
      L = a<"t">(new Object[]{var4, var10001}, -6043369795271617194L, var0);
      var10001 = X;
      K = a<"t">(new Object[]{var2, var10001}, -6043760912027253999L, var0);
      var10001 = H;
      a = a<"t">(new Object[]{var6, var10001}, -6043484955797929952L, var0);
      var10001 = H;
      b = a<"t">(new Object[]{var4, var10001}, -6043369795271617194L, var0);
      var10001 = H;
      u = a<"t">(new Object[]{var2, var10001}, -6043760912027253999L, var0);
      var10001 = R;
      k = a<"t">(new Object[]{var6, var10001}, -6043484955797929952L, var0);
      var10001 = R;
      F = a<"t">(new Object[]{var4, var10001}, -6043369795271617194L, var0);
      var10001 = R;
      W = a<"t">(new Object[]{var2, var10001}, -6043760912027253999L, var0);
      var10001 = y;
      P = a<"t">(new Object[]{var6, var10001}, -6043484955797929952L, var0);
      var10001 = y;
      U = a<"t">(new Object[]{var4, var10001}, -6043369795271617194L, var0);
      var10001 = y;
      V = a<"t">(new Object[]{var2, var10001}, -6043760912027253999L, var0);
      var10001 = T;
      r = a<"t">(new Object[]{var6, var10001}, -6043484955797929952L, var0);
      var10001 = T;
      S = a<"t">(new Object[]{var4, var10001}, -6043369795271617194L, var0);
      var10001 = iP;
      D = a<"t">(new Object[]{var6, var10001}, -6043484955797929952L, var0);
      var10001 = iP;
      q = a<"t">(new Object[]{var4, var10001}, -6043369795271617194L, var0);
      var10001 = v;
      e = a<"t">(new Object[]{var2, var10001}, -6043760912027253999L, var0);
      var10001 = l;
      E = a<"t">(new Object[]{var6, var10001}, -6043484955797929952L, var0);
      var10001 = l;
      N = a<"t">(new Object[]{var4, var10001}, -6043369795271617194L, var0);
      var10001 = I;
      s = a<"t">(new Object[]{var2, var10001}, -6043760912027253999L, var0);
      var10001 = B;
      Y = a<"t">(new Object[]{var4, var10001}, -6043369795271617194L, var0);
      var10001 = B;
      M = a<"t">(new Object[]{var6, var10001}, -6043484955797929952L, var0);
      var10001 = B;
      n = a<"t">(new Object[]{var2, var10001}, -6043760912027253999L, var0);
      var10001 = C;
      x = a<"t">(new Object[]{var2, var10001}, -6043760912027253999L, var0);
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (cb[var4] != null) {
         return var4;
      }

      Object var5 = bb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 63;
         case 1 -> 29;
         case 2 -> 11;
         case 3 -> 37;
         case 4 -> 5;
         case 5 -> 50;
         case 6 -> 54;
         case 7 -> 24;
         case 8 -> 45;
         case 9 -> 59;
         case 10 -> 18;
         case 11 -> 13;
         case 12 -> 62;
         case 13 -> 30;
         case 14 -> 40;
         case 15 -> 2;
         case 16 -> 16;
         case 17 -> 26;
         case 18 -> 52;
         case 19 -> 20;
         case 20 -> 61;
         case 21 -> 28;
         case 22 -> 23;
         case 23 -> 10;
         case 24 -> 58;
         case 25 -> 25;
         case 26 -> 36;
         case 27 -> 47;
         case 28 -> 43;
         case 29 -> 35;
         case 30 -> 31;
         case 31 -> 60;
         case 32 -> 27;
         case 33 -> 39;
         case 34 -> 46;
         case 35 -> 6;
         case 36 -> 38;
         case 37 -> 12;
         case 38 -> 0;
         case 39 -> 32;
         case 40 -> 53;
         case 41 -> 56;
         case 42 -> 14;
         case 43 -> 33;
         case 44 -> 41;
         case 45 -> 15;
         case 46 -> 48;
         case 47 -> 9;
         case 48 -> 8;
         case 49 -> 51;
         case 50 -> 17;
         case 51 -> 19;
         case 52 -> 7;
         case 53 -> 22;
         case 54 -> 44;
         case 55 -> 42;
         case 56 -> 57;
         case 57 -> 55;
         case 58 -> 34;
         case 59 -> 1;
         case 60 -> 21;
         case 61 -> 49;
         case 62 -> 3;
         default -> 4;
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

      cb[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      bb[0] = "N\u0002@?";
      bb[1] = "yVmB";
      bb[2] = "RIk\u0017h.'i`\u0018yaFgk\u0013};2";
      bb[3] = "t\u0018\u0004z";
      bb[4] = "N6\u0013Ksv;\u0016\u0018Db9Z\u0018\u0013Ofc.";
      bb[5] = "H`\u00033";
      bb[6] = double.class;
      cb[6] = "java/lang/Double";
      bb[7] = "\u000fW<)R&zw7&Ci\u001by<-G3o";
      bb[8] = "$YbwuE/Vs8\u0014K$]wb";
      bb[9] = "d\u0000\u000b5\u000e}0N\u001c.2i]\r[~\u000f<;P\u00048^\u0007gZY\"\u0002z6\tX#2";
      bb[10] = "Oy'\u001aMK\u0005}:$u:Oy'\u001aMK\u0005}:";
      bb[11] = "'<!\fS\\m8<2x-'<!\fS\\m8<";
      bb[12] = "k)Y7XL!-D\tD=k)Y7XL!-D";
      bb[13] = "\u0018\u0006\u001eE\u001d!LH\t^!$!\u000bN\u000e\u001c`GV\u0011HM[\u001b\\LR\u0011&J\u000fMS!";
      bb[14] = "oFE\u0011qR)\u0015\u0017\n\txT\u0018\u0004\u0012u\u00039O\u000f\u0017n>h^\u0005\u00154S?U\u0000\u000e\t\u0002._\u0002TdU%Z\u0019i5D/XC\u0004bO*C~Rk\u0005,\\\u0012\u00148W7$";
      bb[15] = "\u000e\u0012K\u0012u1Z\\\\\tI\u00167\u001f\u001bYtpQBD\u001f%K\rH\u0019\u0005y6\\\u001b\u0018\u0004I";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = bb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(cb[var4], false, Lx.class.getClassLoader());
            bb[var4] = var5;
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
      Object var5 = bb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = cb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            bb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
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
            var12 = b(589505355778271L, 0L);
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
      Object var5 = bb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = cb[var4];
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
            bb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(589505355778271L, 0L);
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
            var23 = b(589505355778271L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 201 && var8 != 'J' && var8 != 195 && var8 != 'z') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)bb[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'a') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 't') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)bb[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 201) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'J') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 195) {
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
         throw new RuntimeException("a/Lx" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
