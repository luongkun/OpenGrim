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
import org.jspecify.annotations.Nullable;

public record PF(mz AV, mz A2) {
   private static final long a = odd.dk(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[16];
   private static final String[] c = new String[16];

   public PF(mz AV, mz A2) {
      long var3 = a ^ 84738854659472L;
      super();
      A2 = a<"ò">(A2, -5306775056141723722L, var3);
      if (a<"ý">(a<"ò">(A2, -5307121174958615262L, var3), 0.0, -5307038466852834305L, var3)) {
         throw new IllegalArgumentException((String)null);
      }

      this.AV = AV;
      this.A2 = A2;
   }

   public static PF P(mz var0, mz var1, mz var2) {
      long var3 = a ^ 2609790515390L;
      return new PF(var0, a<"ò">(var1, var2, -1479571621997087363L, var3));
   }

   public @Nullable mz y(na var1) {
      long var2 = a ^ 67127307001453L;
      double var4 = a<"ò">(a<"ò">(var1, -3628232630013553655L, var2), this.A2, -3628690980699137004L, var2);
      if (a<"ý">(var4, 0.0, -3628515101717673982L, var2)) {
         return null;
      }

      double var6 = (
            a<"ò">(this.AV, this.A2, -3628690980699137004L, var2) - a<"ò">(a<"ò">(var1, -3628429899819560147L, var2), this.A2, -3628690980699137004L, var2)
         )
         / var4;
      return Double.isFinite(var6) ? a<"ò">(var1, var6, -3628354111299487996L, var2) : null;
   }

   public na n(PF var1) {
      long var2 = a ^ 33178834898760L;
      mz var4 = var1.A2;
      mz var5 = this.A2;
      mz var6 = a<"ò">(var4, var5, 2054095529525412491L, var2);
      double var7 = a<"ò">(var6, 2053925465451462650L, var2);
      if (a<"ý">(var7, 0.0, 2054151178745846055L, var2)) {
         return null;
      }

      double var9 = a<"ò">(var4, var1.AV, 2054045943256403249L, var2);
      double var11 = a<"ò">(var5, this.AV, 2054045943256403249L, var2);
      mz var13 = a<"ò">(
         a<"ò">(
            a<"ò">(a<"ò">(var5, var6, 2054095529525412491L, var2), var9, 2053846149556608205L, var2),
            a<"ò">(a<"ò">(var6, var4, 2054095529525412491L, var2), var11, 2053846149556608205L, var2),
            2054396720665521067L,
            var2
         ),
         1.0 / var7,
         2053846149556608205L,
         var2
      );
      return new na(var13, var6);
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
         case 0 -> 43;
         case 1 -> 38;
         case 2 -> 39;
         case 3 -> 55;
         case 4 -> 27;
         case 5 -> 59;
         case 6 -> 26;
         case 7 -> 56;
         case 8 -> 3;
         case 9 -> 18;
         case 10 -> 63;
         case 11 -> 4;
         case 12 -> 8;
         case 13 -> 6;
         case 14 -> 45;
         case 15 -> 32;
         case 16 -> 35;
         case 17 -> 53;
         case 18 -> 14;
         case 19 -> 34;
         case 20 -> 52;
         case 21 -> 2;
         case 22 -> 28;
         case 23 -> 36;
         case 24 -> 12;
         case 25 -> 7;
         case 26 -> 57;
         case 27 -> 13;
         case 28 -> 51;
         case 29 -> 47;
         case 30 -> 58;
         case 31 -> 33;
         case 32 -> 16;
         case 33 -> 0;
         case 34 -> 41;
         case 35 -> 20;
         case 36 -> 61;
         case 37 -> 44;
         case 38 -> 42;
         case 39 -> 10;
         case 40 -> 21;
         case 41 -> 5;
         case 42 -> 17;
         case 43 -> 62;
         case 44 -> 37;
         case 45 -> 24;
         case 46 -> 19;
         case 47 -> 31;
         case 48 -> 60;
         case 49 -> 11;
         case 50 -> 15;
         case 51 -> 48;
         case 52 -> 40;
         case 53 -> 22;
         case 54 -> 29;
         case 55 -> 50;
         case 56 -> 49;
         case 57 -> 23;
         case 58 -> 30;
         case 59 -> 46;
         case 60 -> 25;
         case 61 -> 9;
         case 62 -> 1;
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
      b[0] = "ln![";
      b[1] = double.class;
      c[1] = "java/lang/Double";
      b[2] = "[P\u0014\u0012";
      b[3] = boolean.class;
      c[3] = "java/lang/Boolean";
      b[4] = "Yc2^";
      b[5] = "H\u0003oM<+C\f~\u0002]%H\u0007zX";
      b[6] = "7\u0004\u0005XA\u00040YGiEb7\u0004\u0005XA\u00040YGi[\u0003jTB\u000f\\^(e";
      b[7] = "\u001fk3n`U\u00186q_R3\u001fk3n`U\u00186q_";
      b[8] = "\t3'Uj \u000enedZF\u0015+aZp9\u0015<wd";
      b[9] = "E@,mgKB\u001dn\\\\-E@,mgKB\u001dn\\aT^\u001fq#aCH!";
      b[10] = "6PJ\u0015C\u00101\r\b$fv6PJ\u0015C\u00101\r\b$Y\u0017k\u0000\rB^J)1";
      b[11] = "5\u000f!':Fk\bwdS?\f\u0011g&m\u001fs\u0011p0S\u0003u\u0016 =,\u0003b\u0000\u001ed>\u00167^.e:\u0001fn";
      b[12] = "yf?@I\u0000.k3D+\u0019\u000bZ.\u0019\u0015H;<)DWy";
      b[13] = "\u0011\u001e\"\u0012;\u000fF\u0013.\u0016Y(*])Rg\u0015U]>DY\u0015K\u001caS?\u0012\u0016^P";
      b[14] = "\u0005\\>h\u001cU\u0002\u0001|Y:3\u0019Dxg\u0006L\u0019SnY\u0006RX\fy?\u0001\u000f\u001a=";
      b[15] = "TQ?\u0011i\u000e\u0003\\3\u0015\u000b\u0017Um.H5F\u0016\u000b)\u0015ww";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, PF.class.getClassLoader());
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
            var12 = b(380396238935907L, 0L);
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
            var23 = b(380396238935907L, 0L);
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
            var23 = b(380396238935907L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'h' && var8 != 'O' && var8 != 204 && var8 != 209) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 242) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 253) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'h') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'O') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 204) {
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
         throw new RuntimeException("a/PF" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
