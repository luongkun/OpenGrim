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

public record VM(boolean li, double Yv, KO rE, List<pD> wN, d1 Bn, E8 hc) {
   public static final VM W;
   private static final long a = odd.UP(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[21];
   private static final String[] c = new String[21];

   public VM(boolean li, double Yv, KO rE, List<pD> wN, d1 Bn, E8 hc) {
      long var8 = a ^ 56000515230132L;
      super();
      Yv = a<"£">(null, Yv, 6652162461020379761L, var8);
      Objects.requireNonNull(rE, null);
      wN = List.copyOf(Objects.requireNonNull(wN, null));
      Objects.requireNonNull(Bn, null);
      Objects.requireNonNull(hc, null);
      this.li = li;
      this.Yv = Yv;
      this.rE = rE;
      this.wN = wN;
      this.Bn = Bn;
      this.hc = hc;
   }

   public static VM w(od var0) {
      long var1 = a ^ 73858555958325L;
      return a<"£">(new Wi(Objects.requireNonNull(var0, null)), -4480756674074814007L, var1);
   }

   public static VM q(pD var0) {
      long var1 = a ^ 91818432370234L;
      return a<"j">(W, List.of(Objects.requireNonNull(var0, null)), -8946367096828647262L, var1);
   }

   public static VM R() {
      return W;
   }

   public static VM l() {
      long var0 = a ^ 35111600603221L;
      return a<"j">(a<"£">(6176413682290418252L, var0), 6174512340030562496L, var0);
   }

   public static VM K() {
      long var0 = a ^ 71418835979361L;
      return a<"j">(a<"£">(6450096528813616760L, var0), 6450142448097026551L, var0);
   }

   public VM X(boolean var1) {
      return new VM(var1, this.Yv, this.rE, this.wN, this.Bn, this.hc);
   }

   public VM m(double var1) {
      return new VM(this.li, var1, this.rE, this.wN, this.Bn, this.hc);
   }

   public VM s(KO var1) {
      return new VM(this.li, this.Yv, var1, this.wN, this.Bn, this.hc);
   }

   public VM D(pD... var1) {
      long var2 = a ^ 130016193124754L;
      return a<"j">(this, List.of(var1), -8327090583746959606L, var2);
   }

   public VM R(List<? extends pD> var1) {
      return new VM(this.li, this.Yv, this.rE, List.copyOf(var1), this.Bn, this.hc);
   }

   public VM e(d1 var1) {
      return new VM(this.li, this.Yv, this.rE, this.wN, var1, this.hc);
   }

   public VM y(E8 var1) {
      return new VM(this.li, this.Yv, this.rE, this.wN, this.Bn, var1);
   }

   public oI F(List<Ag> var1, List<g0> var2) {
      return new oI(this.li, this.Yv, this.rE, this.wN, var1, var2, this.Bn, this.hc);
   }

   static {
      long var0 = a ^ 84429063082064L;
      a();
      W = new VM(true, 1.0, a<"l">(5023163697284465143L, var0), List.of(), a<"l">(5022336606400146010L, var0), a<"l">(5023071136630833927L, var0));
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
         case 0 -> 31;
         case 1 -> 51;
         case 2 -> 63;
         case 3 -> 30;
         case 4 -> 13;
         case 5 -> 26;
         case 6 -> 53;
         case 7 -> 55;
         case 8 -> 54;
         case 9 -> 3;
         case 10 -> 37;
         case 11 -> 60;
         case 12 -> 47;
         case 13 -> 57;
         case 14 -> 38;
         case 15 -> 42;
         case 16 -> 27;
         case 17 -> 33;
         case 18 -> 45;
         case 19 -> 56;
         case 20 -> 21;
         case 21 -> 10;
         case 22 -> 59;
         case 23 -> 43;
         case 24 -> 48;
         case 25 -> 18;
         case 26 -> 44;
         case 27 -> 34;
         case 28 -> 22;
         case 29 -> 25;
         case 30 -> 5;
         case 31 -> 35;
         case 32 -> 15;
         case 33 -> 8;
         case 34 -> 6;
         case 35 -> 28;
         case 36 -> 20;
         case 37 -> 4;
         case 38 -> 50;
         case 39 -> 41;
         case 40 -> 0;
         case 41 -> 24;
         case 42 -> 40;
         case 43 -> 39;
         case 44 -> 46;
         case 45 -> 2;
         case 46 -> 1;
         case 47 -> 19;
         case 48 -> 7;
         case 49 -> 62;
         case 50 -> 17;
         case 51 -> 52;
         case 52 -> 49;
         case 53 -> 14;
         case 54 -> 23;
         case 55 -> 16;
         case 56 -> 58;
         case 57 -> 29;
         case 58 -> 12;
         case 59 -> 11;
         case 60 -> 32;
         case 61 -> 61;
         case 62 -> 36;
         default -> 9;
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
      b[0] = "J;5/";
      b[1] = "\u00062\u0017*f\u0019\u0018:\re\u0004\u0005\u001f'";
      b[2] = "_*oQ";
      b[3] = "S\u007fh<";
      b[4] = "J~x\u0016";
      b[5] = "1n\"V";
      b[6] = "V\u001d\u0010K";
      b[7] = "*2tn";
      b[8] = "\u0007=\u001e\u001e";
      b[9] = "L\u001c_\u00195nG\u0013NVHvT\u0014G\u001f";
      b[10] = double.class;
      c[10] = "java/lang/Double";
      b[11] = "m,}:\"/f#luC!m(h/";
      b[12] = "317eR4(hq\u001feR&o)vRii>*\u001f[2/+\"y@kiQ";
      b[13] = "{c\u007f\u001e\u0010\ry}sTm\u0017A!c_\u0001[&gqW\u0011f";
      b[14] = "C/(va4\u0005= f\\:x'yb&>\u001e< $\\";
      b[15] = "xH\u0007te\u000f3[Fs\\\bC\u0012_vgQ$YL7`";
      b[16] = "b5~9e5$'v)X9Y=/-\"??&vkX";
      b[17] = "\u0007U*\u0015\u00196KH0\u0018cs:\t)\u0016\f`]]%GS\u000b\u0005Y#\u0011Rk\u000b\u000b\u007f\u0012c4T[w\u0018\u0003:\u0006\u0007t)";
      b[18] = "{\u0013n&?\u0005v\u0012{)\u000fiG@h>~\bzMi+q";
      b[19] = "{-\rf\u001dS{5Z;pZGn\u001b1NS*n\u0003f\u0013";
      b[20] = "I@ #n\u0016R\u0019fYzp\u0014[)$\u007fJCG9a\u0003\u0014MX\"4e\u000f\u0014\u001eX";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, VM.class.getClassLoader());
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
            var12 = b(805657808391763L, 0L);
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
            var23 = b(805657808391763L, 0L);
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
            var23 = b(805657808391763L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 195 && var8 != 239 && var8 != 'l' && var8 != 'A') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'j') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 163) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 195) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 239) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'l') {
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
         throw new RuntimeException("a/VM" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
