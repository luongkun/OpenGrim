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
import org.jspecify.annotations.Nullable;

public record CFj(int Qo, int QR, List<C0x> JU, @Nullable vl ib) {
   private static final long a = odd.ag(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[33];
   private static final String[] c = new String[33];

   public CFj(int Qo, int QR, List<C0x> JU, @Nullable vl ib) {
      JU = List.copyOf(Objects.requireNonNull(JU, null));
      this.Qo = Qo;
      this.QR = QR;
      this.JU = JU;
      this.ib = ib;
   }

   public double V() {
      long var1 = a ^ 43059409980809L;
      double var3 = 0.0;

      for (C0x var6 : this.JU) {
         var3 += a<"y">(var6, -7038896298562701505L, var1);
      }

      return var3;
   }

   public long F() {
      long var1 = a ^ 11611335269099L;
      return a<"ô">(this.Qo, this.QR, 662154767557200292L, var1);
   }

   public double I() {
      return (this.Qo << 4) + 8.0;
   }

   public double g() {
      return (this.QR << 4) + 8.0;
   }

   public float U(mz var1) {
      long var2 = a ^ 32093823144922L;
      double var4 = a<"y">(this, 668066165125515L, var2) - a<"s">(var1, 477613611166998L, var2);
      double var6 = a<"y">(this, 545537854394314L, var2) - a<"s">(var1, 942066546628753L, var2);
      return (float)(a<"ô">(var6, var4, 89566221425011L, var2) * 180.0F / (float)Math.PI) - 90.0F;
   }

   public String A(mz var1) {
      long var2 = a ^ 109248911713012L;
      return a<"ô">(a<"y">(this, var1, -5679912274107097970L, var2), -5679523468729316128L, var2);
   }

   public int L(mz var1) {
      long var2 = a ^ 19684929891906L;
      double var4 = a<"y">(this, 9050637993141341203L, var2) - a<"s">(var1, 9050474607421640846L, var2);
      double var6 = a<"y">(this, 9050543097312227922L, var2) - a<"s">(var1, 9050920350408287497L, var2);
      return (int)Math.round(Math.sqrt(var4 * var4 + var6 * var6));
   }

   public String O() {
      long var1 = a ^ 7177772754730L;
      if (this.ib == null) {
         return "";
      } else {
         return a<"y">(this.ib, -796921501297942338L, var1) == a<"y">(this.ib, -795568627603912805L, var1)
            ? String.valueOf(a<"y">(this.ib, -796921501297942338L, var1))
            : a<"y">(this.ib, -796921501297942338L, var1) + ".." + a<"y">(this.ib, -795568627603912805L, var1);
      }
   }

   public CFj F(C0x var1) {
      ArrayList var2 = new ArrayList(this.JU.size() + 1);
      var2.addAll(this.JU);
      var2.add(Objects.requireNonNull(var1, null));
      return new CFj(this.Qo, this.QR, var2, this.ib);
   }

   public double c(CFr var1) {
      long var2 = a ^ 58818928986960L;
      double var4 = a<"y">(this, -2843714974733302011L, var2);
      if (!(var4 > 0.0)) {
         return 0.0;
      }

      double var6 = 0.0;

      for (C0x var9 : this.JU) {
         if (a<"y">(var9, -2843788064621727067L, var2) == var1) {
            var6 += a<"y">(var9, -2843526961126182426L, var2);
         }
      }

      return var6 / var4;
   }

   public @Nullable CFr Y() {
      long var1 = a ^ 119250349697124L;
      CFr var3 = null;
      double var4 = 0.0;
      boolean var6 = false;

      for (CFr var10 : a<"ô">(4300946270453883255L, var1)) {
         double var11 = a<"y">(this, var10, 4304865730077796064L, var1);
         if (var11 > var4) {
            var3 = var10;
            var4 = var11;
            var6 = false;
         } else if (var11 > 0.0 && var11 == var4) {
            var6 = true;
         }
      }

      return var6 ? null : var3;
   }

   public String v() {
      long var1 = a ^ 98419074577992L;
      CFr var3 = a<"y">(this, 2707505486058217245L, var1);
      return var3 == null ? "Mixed" : a<"y">(var3, 2706790755897956055L, var1);
   }

   public String l() {
      long var1 = a ^ 138819082682092L;
      CFr var3 = a<"y">(this, -1353654778348103751L, var1);
      return var3 == null ? "magnifyingglass" : a<"y">(var3, -1353494068497443399L, var1);
   }

   public float C(double var1) {
      long var3 = a ^ 121478576603390L;
      return (float)Math.clamp((a<"y">(this, -7843226244582323029L, var3) - var1) / (var1 * 3.0), 0.0, 1.0);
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
         case 0 -> 16;
         case 1 -> 14;
         case 2 -> 9;
         case 3 -> 15;
         case 4 -> 62;
         case 5 -> 41;
         case 6 -> 38;
         case 7 -> 51;
         case 8 -> 29;
         case 9 -> 42;
         case 10 -> 40;
         case 11 -> 19;
         case 12 -> 24;
         case 13 -> 63;
         case 14 -> 3;
         case 15 -> 57;
         case 16 -> 25;
         case 17 -> 46;
         case 18 -> 33;
         case 19 -> 44;
         case 20 -> 1;
         case 21 -> 12;
         case 22 -> 8;
         case 23 -> 32;
         case 24 -> 21;
         case 25 -> 35;
         case 26 -> 50;
         case 27 -> 6;
         case 28 -> 31;
         case 29 -> 49;
         case 30 -> 30;
         case 31 -> 22;
         case 32 -> 47;
         case 33 -> 28;
         case 34 -> 5;
         case 35 -> 39;
         case 36 -> 52;
         case 37 -> 18;
         case 38 -> 26;
         case 39 -> 58;
         case 40 -> 36;
         case 41 -> 23;
         case 42 -> 37;
         case 43 -> 61;
         case 44 -> 10;
         case 45 -> 45;
         case 46 -> 34;
         case 47 -> 55;
         case 48 -> 56;
         case 49 -> 7;
         case 50 -> 11;
         case 51 -> 53;
         case 52 -> 13;
         case 53 -> 17;
         case 54 -> 0;
         case 55 -> 4;
         case 56 -> 60;
         case 57 -> 2;
         case 58 -> 59;
         case 59 -> 43;
         case 60 -> 27;
         case 61 -> 20;
         case 62 -> 54;
         default -> 48;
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
      b[0] = "` d0V";
      b[1] = ".`[ZN";
      b[2] = "yXg}U\u001arWv2(\u0002aP\u007f{";
      b[3] = "oP\u0006";
      b[4] = int.class;
      c[4] = "java/lang/Integer";
      b[5] = long.class;
      c[5] = "java/lang/Long";
      b[6] = double.class;
      c[6] = "java/lang/Double";
      b[7] = "\u0004[{Q";
      b[8] = "23\u0018r";
      b[9] = "p<:8A";
      b[10] = "$v&\b";
      b[11] = "\u0017[}l\u0019t>,";
      b[12] = float.class;
      c[12] = "java/lang/Float";
      b[13] = "Gw\u0005";
      b[14] = "\fP\u0003Xz[\u0007_\u0012\u0017\u001bU\fT\u0016M";
      b[15] = "GWm$\u0001D\u0011\b=/>u\u00152<?[RHN<fDZx";
      b[16] = "  \u0014%\u000b\u0012+=\u0006Irmx8\u0017tPT\u007fdK$3";
      b[17] = "`7\u0003\u00035[';C\u0017ELYeE@|_h&G\u00037\"";
      b[18] = "\u0019~7d7WGd0yGrb\u0019ql|QW`6`<E'";
      b[19] = "'\u0015\u0000\u000b\u0000\f,\b\u0012ges~Z\u001d\u0007\u0004J;\u000eY\u001c8C\"\u0000R\u0005W\u001d:W\u001bg";
      b[20] = ">K_P*5{\u001f\u001bK\u0016P\u0003FFQ+o:A\u001a\r{";
      b[21] = "54da!,>)v\rGSm,g0zjjp;`\u0019";
      b[22] = "\u001b\"\u0013i`CE8\u0014t\u0010UyEPlq\u0005F|W0-U%";
      b[23] = "Nq.U/JEl<9|5\u0013dwDgLTh7P\u0017\tLnqZ.\u000e\u00102!9";
      b[24] = "Ikjo?=\r;j5\u0000\u0003wh70= NoklmCK20lczLnl<\u0000\u007f\u00115l29xMi<Q";
      b[25] = "@W!T!m\u001f\f$HGrq\u0005<Ewv\u001e[$\u0012>\u0014HHc\u0017:%\u000bJ \\G";
      b[26] = "z!\u0015E4Z,~EN\u000bk{DD^nLu8D\u0007qDE";
      b[27] = "\u0014\u0018\u0007~p#\u001f\u0005\u0015\u0012\u0019\\I\r^o8%\u000e\u0001\u001e{H";
      b[28] = "H\u0005\u001b|(7\u0000\rB`K/rQM{,m\u000eQ\u0014d$]I\u0003Ay{!IZ^qKf\u0011\n\u001ec04\u0018\u0011B\u001e";
      b[29] = "tEC\u001e+\u001a3I\u0003\n['M\u0017\u0005]b\u001e|T\u0007\u001e)c";
      b[30] = "\n^#k3G\u0001C1\u0007d8RF :h\u0001U\u001a|j\u000b";
      b[31] = "q]FEg84\t\u0002^[eLP_DfbuW\u0003\u00186";
      b[32] = "u\u001a'f]N2\u0016gr-I%\u0015avV7s\u000fv$HW1\u000faa-";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, CFj.class.getClassLoader());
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
            var12 = b(1017077078738801L, 0L);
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
            var23 = b(1017077078738801L, 0L);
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
            var23 = b(1017077078738801L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 's' && var8 != 216 && var8 != 'x' && var8 != 'r') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'y') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 244) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 's') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 216) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'x') {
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
         throw new RuntimeException("a/CFj" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
