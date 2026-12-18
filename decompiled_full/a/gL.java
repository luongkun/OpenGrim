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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class gL extends g3<gL> {
   private final G4 h;
   private final double X;
   private final double m;
   private static final long a = odd.LP(MethodHandles.lookup().lookupClass());
   private static final String c;
   private static final Object[] f = new Object[29];
   private static final String[] i = new String[29];

   private gL(G4 var1, double var2, long var4, double var6, oZ var8) {
      var4 = a ^ var4;
      super(var8);
      this.h = Objects.requireNonNull(var1, null);
      this.X = c<"h">(null, var2, 6132287285496255877L, var4);
      this.m = c<"h">(null, var6, 6132287285496255877L, var4);
   }

   static gL U(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      long var3 = var1 ^ 132380054577868L;
      return new gL(c<"C">(3142173051763970253L, var1), 0.0, var3, 1.5, c<"C">(3141744043232181721L, var1));
   }

   public gL v(G4 var1) {
      long var2 = a ^ 54070764553353L;
      long var4 = var2 ^ 49016353362325L;
      return new gL(var1, this.X, var4, this.m, c<"ä">(this, 6395116771619464653L, var2));
   }

   public gL x(double var1) {
      long var3 = a ^ 116686030485736L;
      long var5 = var3 ^ 131502294167028L;
      return new gL(this.h, var1, var5, this.m, c<"ä">(this, 2639496269815749036L, var3));
   }

   public gL N(double var1) {
      long var3 = a ^ 137900422383870L;
      long var5 = var3 ^ 106457866608098L;
      return new gL(this.h, this.X, var5, var1, c<"ä">(this, 6104427620559186362L, var3));
   }

   protected gL e(oZ var1) {
      long var2 = a ^ 68464177707738L;
      long var4 = var2 ^ 39571012169670L;
      return new gL(this.h, this.X, var4, this.m, var1);
   }

   @Override
   protected TD p(p3 var1, CN7 var2) {
      long var3 = a ^ 64331262877384L;
      long var5 = var3 ^ 117033977888377L;
      xu var7 = c<"h">(var1, var2, -4431291250120015296L, var3);
      Lr var10002 = c<"ä">(
         this,
         var1,
         c,
         c<"ä">(var2, -4431508354504622988L, var3),
         c<"ä">(var2, -4430425417384766385L, var3),
         c<"ä">(this, var7, -4431364343457650136L, var3),
         -4431057599139904952L,
         var3
      );
      float var10003 = c<"ä">(var2, -4430551558042865251L, var3);
      float var10005 = c<"ä">(var2, -4430846628574828979L, var3);
      G4 var10006 = this.h;
      double var10007 = this.X;
      Object[] var10011 = new Object[]{null, null, null, null, null, this.m, null};
      var10011[4] = var10007;
      var10011[3] = var10006;
      var10011[2] = var10005;
      var10011[1] = var5;
      var10011[0] = var10003;
      return new e_(var10002, c<"h">(var10011, -4431141056233445951L, var3));
   }

   static {
      c();
      long var0 = a ^ 74246143643085L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("\u008c\"V\u0014Ü\u009e\u0082:Ú:PÍ©ÎR\u0012Ã¼®Î*ü/\u008b4\u000b\u000eÆÈ»\u008fó".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      c = var5;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 4;
         case 1 -> 22;
         case 2 -> 3;
         case 3 -> 53;
         case 4 -> 30;
         case 5 -> 13;
         case 6 -> 1;
         case 7 -> 16;
         case 8 -> 43;
         case 9 -> 45;
         case 10 -> 41;
         case 11 -> 60;
         case 12 -> 32;
         case 13 -> 17;
         case 14 -> 19;
         case 15 -> 48;
         case 16 -> 59;
         case 17 -> 6;
         case 18 -> 51;
         case 19 -> 55;
         case 20 -> 47;
         case 21 -> 15;
         case 22 -> 26;
         case 23 -> 34;
         case 24 -> 11;
         case 25 -> 20;
         case 26 -> 36;
         case 27 -> 52;
         case 28 -> 2;
         case 29 -> 31;
         case 30 -> 56;
         case 31 -> 37;
         case 32 -> 5;
         case 33 -> 57;
         case 34 -> 42;
         case 35 -> 58;
         case 36 -> 21;
         case 37 -> 61;
         case 38 -> 23;
         case 39 -> 14;
         case 40 -> 12;
         case 41 -> 49;
         case 42 -> 44;
         case 43 -> 62;
         case 44 -> 10;
         case 45 -> 25;
         case 46 -> 29;
         case 47 -> 46;
         case 48 -> 40;
         case 49 -> 63;
         case 50 -> 9;
         case 51 -> 8;
         case 52 -> 7;
         case 53 -> 39;
         case 54 -> 18;
         case 55 -> 54;
         case 56 -> 24;
         case 57 -> 33;
         case 58 -> 28;
         case 59 -> 50;
         case 60 -> 27;
         case 61 -> 35;
         case 62 -> 0;
         default -> 38;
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

      i[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      f[0] = "vh\t\u0019";
      f[1] = "F\u001arl$\r3:yc5BR4rh1\u0018&";
      f[2] = "\tZJ,";
      f[3] = "AL\u0006u";
      f[4] = "$\by\u007f";
      f[5] = "\b08p\u0002P\u0003?)?\u007fH\u00108 v";
      f[6] = float.class;
      i[6] = "java/lang/Float";
      f[7] = "XU\u0013W";
      f[8] = "3a\u0011n";
      f[9] = "F:5b)";
      f[10] = "W\u0000r>";
      f[11] = "\nP_v";
      f[12] = "s0Ph";
      f[13] = double.class;
      i[13] = "java/lang/Double";
      f[14] = "}:%s";
      f[15] = "`g|.p!khma\u0011/`ci;";
      f[16] = "Kj]j|+W R\u0016\u001cH\u0015j@\u007f\u007f9R>X-BqK \\rrvWkT\u0016";
      f[17] = "u\u0007(g\u0016K1[g&g\u0011OU-zZ\u000f$\u001c{s^v";
      f[18] = "Vc%\u0000\u0002h\u001f5,\u0004{~fk~^Fz\r\"(WB";
      f[19] = ":Y\u0012$#\u0013~\u0005]eRQ\u0000\u0001T=kGoEUkc.;[\u0015?jH9\u0004I0R\u0012e[P86\u0017\u007f@JZnK`DM>kQ{^/f#OrF\u0012++L>;\u001296To\u0000\u001e#/\u0016\u0000";
      f[20] = " \u001ca\u0017J~d@.V;.\u001aNd\n\u0006:q\u00072\u0003\u0002C \u001ca\u0017J~d@.V;";
      f[21] = "Q[o;\u0015\u0019^\u0003:2s\u0019o\u000en<\f\u0005\u000b\u000bt'\u0016g";
      f[22] = "\"@\u0019\n-r\"\u0013\b\r_Z\u001d\u0013\u001a\u0011fzrW\u001bGn\u0013#@\u0005\u00119m,\u0018P\u0018_,tQ\u001d\u0004>,'@\u001av";
      f[23] = "4c\"*0\u0010p?mkA|\u000e>v,=_o>%=:-2p~&<\u0010\u007fx}jA";
      f[24] = "MhO,y(\\kO/IS$=Mj1#\u001f,Nj2";
      f[25] = "t\u0007|\u001d0\u00199\u000et\fW\u0003DLx]2G\"N'\u0001=\u007fu\u001d)\u0006:\u001f&\u0010)\u0016WN.Fy\n7\u001d#Fig";
      f[26] = "\u0003W3pxE\f\u000ffy\u001e_=\u00022waYY\u0007(l{;";
      f[27] = "=)_|$\n2q\nuB\u001f\u0003|^{=\u0016gyD`'t";
      f[28] = "\u0010'\u001cvRM\u001f\u007fI\u007f4U.r\u001dqKQJw\u0007jQ3";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, gL.class.getClassLoader());
            f[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = f(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  f[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(1114263057629424L, 0L);
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = f(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = e(var23, var10, var15, var13, var14);
         if (var26 != null) {
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(1114263057629424L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = f(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  f[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(1114263057629424L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'K' && var8 != 'a' && var8 != 'C' && var8 != 'u') {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 228) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'h') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'K') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'a') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'C') {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/gL" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
