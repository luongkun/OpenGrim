package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.List;
import java.util.AbstractMap.SimpleImmutableEntry;

public record yY(List<O1> _P, List<Ei> _f, List<B> _6) implements FO {
   private static final long a = odd.HQ(MethodHandles.lookup().lookupClass());
   private static final Object[] c = new Object[20];
   private static final String[] f = new String[20];

   public yY(List<O1> _P, List<Ei> _f, List<B> _6) {
      long var4 = a ^ 122596153525515L;
      super();
      _P = b<"Î">(null, _P, 3676067750656900303L, var4);
      _f = b<"Î">(null, _f, 3676067750656900303L, var4);
      _6 = b<"Î">(null, _6, 3676067750656900303L, var4);
      if (_P.isEmpty()) {
         throw new IllegalArgumentException((String)null);
      }

      HashSet var6 = new HashSet();

      for (O1 var8 : _P) {
         if (!var6.add(b<"u">(var8, 3676554980385176286L, var4))) {
            b<"u">(var8, 3676554980385176286L, var4);
            throw new IllegalArgumentException((String)null);
         }
      }

      for (Ei var15 : _f) {
         if (!var6.contains(b<"u">(var15, 3676220881186776309L, var4)) || !var6.contains(b<"u">(var15, 3675860084475245355L, var4))) {
            b<"u">(var15, 3676220881186776309L, var4);
            b<"u">(var15, 3675860084475245355L, var4);
            throw new IllegalArgumentException((String)null);
         }
      }

      int var14 = _f.size();

      for (B var9 : _6) {
         if (b<"u">(var9, 3675952110880654857L, var4).stream().anyMatch(var1x -> var1x >= var14)) {
            String.valueOf(b<"u">(var9, 3675952110880654857L, var4));
            throw new IllegalArgumentException((String)null);
         }
      }

      this._P = _P;
      this._f = _f;
      this._6 = _6;
   }

   @Override
   public ls l() {
      long var1 = a ^ 116923042159003L;
      double var3 = Double.POSITIVE_INFINITY;
      double var5 = Double.POSITIVE_INFINITY;
      double var7 = Double.NEGATIVE_INFINITY;
      double var9 = Double.NEGATIVE_INFINITY;

      for (int var11 = 0; var11 < this._P.size(); var11++) {
         pL var12 = b<"u">(this._P.get(var11), 8040145514285823610L, var1);
         var3 = Math.min(var3, b<"u">(var12, 8040564656362484861L, var1));
         var5 = Math.min(var5, b<"u">(var12, 8039783339699082895L, var1));
         var7 = Math.max(var7, b<"u">(var12, 8040564656362484861L, var1));
         var9 = Math.max(var9, b<"u">(var12, 8039783339699082895L, var1));
      }

      for (int var15 = 0; var15 < this._f.size(); var15++) {
         Ei var16 = this._f.get(var15);
         pL var13 = b<"u">(var16, 8040032733473581492L, var1);
         if (var13 != null) {
            var3 = Math.min(var3, b<"u">(var13, 8040564656362484861L, var1));
            var5 = Math.min(var5, b<"u">(var13, 8039783339699082895L, var1));
            var7 = Math.max(var7, b<"u">(var13, 8040564656362484861L, var1));
            var9 = Math.max(var9, b<"u">(var13, 8039783339699082895L, var1));
         }

         pL var14 = b<"u">(var16, 8040325125622781816L, var1);
         if (var14 != null) {
            var3 = Math.min(var3, b<"u">(var14, 8040564656362484861L, var1));
            var5 = Math.min(var5, b<"u">(var14, 8039783339699082895L, var1));
            var7 = Math.max(var7, b<"u">(var14, 8040564656362484861L, var1));
            var9 = Math.max(var9, b<"u">(var14, 8039783339699082895L, var1));
         }
      }

      return new ls(var3, var5, var7, var9);
   }

   static {
      b();
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 29;
         case 1 -> 55;
         case 2 -> 59;
         case 3 -> 3;
         case 4 -> 40;
         case 5 -> 33;
         case 6 -> 2;
         case 7 -> 42;
         case 8 -> 18;
         case 9 -> 39;
         case 10 -> 4;
         case 11 -> 47;
         case 12 -> 5;
         case 13 -> 34;
         case 14 -> 28;
         case 15 -> 19;
         case 16 -> 14;
         case 17 -> 25;
         case 18 -> 1;
         case 19 -> 45;
         case 20 -> 41;
         case 21 -> 62;
         case 22 -> 51;
         case 23 -> 17;
         case 24 -> 10;
         case 25 -> 57;
         case 26 -> 49;
         case 27 -> 58;
         case 28 -> 6;
         case 29 -> 20;
         case 30 -> 16;
         case 31 -> 53;
         case 32 -> 24;
         case 33 -> 15;
         case 34 -> 13;
         case 35 -> 8;
         case 36 -> 11;
         case 37 -> 22;
         case 38 -> 32;
         case 39 -> 60;
         case 40 -> 37;
         case 41 -> 61;
         case 42 -> 30;
         case 43 -> 38;
         case 44 -> 44;
         case 45 -> 12;
         case 46 -> 27;
         case 47 -> 52;
         case 48 -> 0;
         case 49 -> 46;
         case 50 -> 26;
         case 51 -> 43;
         case 52 -> 54;
         case 53 -> 36;
         case 54 -> 21;
         case 55 -> 50;
         case 56 -> 31;
         case 57 -> 63;
         case 58 -> 56;
         case 59 -> 48;
         case 60 -> 9;
         case 61 -> 7;
         case 62 -> 23;
         default -> 35;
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
      c[0] = "h@\u000e\f";
      c[1] = "8\u0016\n\u0011";
      c[2] = ")\"3R";
      c[3] = double.class;
      f[3] = "java/lang/Double";
      c[4] = int.class;
      f[4] = "java/lang/Integer";
      c[5] = "\\xHA";
      c[6] = "y\u001esO@fr\u0011b\u0000=~a\u0016kI";
      c[7] = "J\u001f\u000bt1ZT\u0017\u0011;SFS\n";
      c[8] = "\u0004q9";
      c[9] = "Fj,A\u0000\u0012Me=\u000ea\u001cFn9T";
      c[10] = "\u000f;`u\u0001_\u0014xa\f\u0005kd{'h\u0007^\u001c2-tG1";
      c[11] = "F\u001f\u0006<\\R\u0002HVf&\u0017B!W|\u001f\u0017\u0014S\bn_X\u007f";
      c[12] = "}Ew6~\u0007 \u000eou\u0005{F\u0002}a<\u0001 Cp`l>{\u000fh}}C/F)b\u0005\u0003wEi\u007fxW>\u0004v\u0007";
      c[13] = "6\u0003%'m?-@$^r;]Ag5.+f\u00050etQ";
      c[14] = "Zk<\u001az:\nw<\r\u0019 Z\teN} \fq,Da`c";
      c[15] = "YU*r74\tI*eT\u0017:7q#?k\u001a\f5to1`";
      c[16] = "\u0017\n\u0012#1ZS]ByK\u001fb4Ccr\u001fEF\u001cq2P.";
      c[17] = "3'AE\u001dLc;AR~VWE\u0018\u0011\u001aVe=Q\u001b\u0006\u0016\n";
      c[18] = "2<2XDiw mY>#RDnSE(w9:\u001a\u00047\u000f";
      c[19] = "!b6'\n\u0016q~60i5g\u0000mv\u0002Ib;)!R\u0013\u0018";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, yY.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(653845427547047L, 0L);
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
      Object var5 = c[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(653845427547047L, 0L);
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
                  c[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(653845427547047L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 237 && var8 != 't' && var8 != 219 && var8 != 252) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'u') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 206) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 237) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 't') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 219) {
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
         throw new RuntimeException("a/yY" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
