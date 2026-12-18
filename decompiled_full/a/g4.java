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

public class g4 extends gT<g4> {
   private float v;
   private float e;
   private float T;
   private float S;
   private static final long a = odd.MP(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final Object[] c = new Object[21];
   private static final String[] d = new String[21];

   public static g4 I() {
      return new g4();
   }

   public static g4 R(CN7 var0) {
      long var1 = a ^ 94065183803303L;
      Objects.requireNonNull(var0, null);
      return c<"Ñ">(
         c<"Ô">(7200102754302091465L, var1),
         c<"Ñ">(var0, 7200010633419934918L, var1),
         c<"Ñ">(var0, 7200267280816336554L, var1),
         c<"Ñ">(var0, 7200291035955370936L, var1),
         c<"Ñ">(var0, 7200459826211388468L, var1),
         7199785693405565317L,
         var1
      );
   }

   public static gz X() {
      long var0 = a ^ 37297054775282L;
      long var2 = var0 ^ 83190582325052L;
      return c<"Ô">(new Object[]{var2}, -3189089942951518562L, var0);
   }

   public g4 Z(float var1, float var2, float var3, float var4) {
      long var5 = a ^ 59414748921889L;
      c<"Ñ">(this, -6599300386951593264L, var5);
      this.v = var1;
      this.e = var2;
      this.T = var3;
      this.S = var4;
      return this;
   }

   @Override
   protected TD p(p3 var1, CN7 var2) {
      long var3 = a ^ 58566571026122L;
      return new e_(
         c<"Ñ">(this, var1, b, this.v, this.e, c<"Ñ">(this, -4429761297979312015L, var3), -4431135135979646649L, var3),
         new CEG(Math.max(this.T, 0.0F), Math.max(this.S, 0.0F))
      );
   }

   static {
      a();
      long var0 = a ^ 119285815019378L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("â:ÝÌ*Ý\u0015Ô\u0000\u0018u>4\u0081l\u008fåUÞCÍ\u0016\"Þ".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      b = var5;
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
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 37;
         case 1 -> 9;
         case 2 -> 5;
         case 3 -> 3;
         case 4 -> 1;
         case 5 -> 39;
         case 6 -> 35;
         case 7 -> 49;
         case 8 -> 7;
         case 9 -> 27;
         case 10 -> 33;
         case 11 -> 20;
         case 12 -> 38;
         case 13 -> 46;
         case 14 -> 61;
         case 15 -> 58;
         case 16 -> 44;
         case 17 -> 16;
         case 18 -> 0;
         case 19 -> 8;
         case 20 -> 25;
         case 21 -> 50;
         case 22 -> 48;
         case 23 -> 11;
         case 24 -> 24;
         case 25 -> 26;
         case 26 -> 17;
         case 27 -> 43;
         case 28 -> 54;
         case 29 -> 10;
         case 30 -> 2;
         case 31 -> 62;
         case 32 -> 63;
         case 33 -> 4;
         case 34 -> 42;
         case 35 -> 60;
         case 36 -> 12;
         case 37 -> 41;
         case 38 -> 53;
         case 39 -> 47;
         case 40 -> 15;
         case 41 -> 29;
         case 42 -> 18;
         case 43 -> 32;
         case 44 -> 28;
         case 45 -> 57;
         case 46 -> 14;
         case 47 -> 45;
         case 48 -> 22;
         case 49 -> 40;
         case 50 -> 56;
         case 51 -> 31;
         case 52 -> 34;
         case 53 -> 59;
         case 54 -> 23;
         case 55 -> 36;
         case 56 -> 6;
         case 57 -> 52;
         case 58 -> 30;
         case 59 -> 13;
         case 60 -> 19;
         case 61 -> 51;
         case 62 -> 21;
         default -> 55;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      c[0] = "\u001c\u0003>\u0000";
      c[1] = float.class;
      d[1] = "java/lang/Float";
      c[2] = "\u0003`\u0012c#";
      c[3] = "Z'\u0013\u0018";
      c[4] = "J^\u000f\u00170XAQ\u001eXM@RV\u0017\u0011";
      c[5] = "S\u001aD\u001a";
      c[6] = "8)Tt";
      c[7] = "\n\u001dT`";
      c[8] = "S\u001d0,E\t&=;#TFG30(P\u001c3";
      c[9] = void.class;
      d[9] = "java/lang/Void";
      c[10] = "A\b\u0006&BOJ\u0007\u0017i#AA\f\u00133";
      c[11] = ")\u0007k\u007fNS'\u0011w\u001av=3M)!T\f&\u001dj\u001a]\frGa+H\\1|h+\u001c\u0006:M}{_=3M)!T\f&\u001dj\u001aGF0\u0019{tIP,|";
      c[12] = "~\u000e\u0014\u0011Y\\p\u0018\btK2!NP\u0017_\tl\u0018S\u00193";
      c[13] = "|x>1<c!*?p\u0001aA,3l0\"=)n}c\u001a|x>1<c!*?p\u0001";
      c[14] = "\u0014Wc\u0015D\u0013R\u0006&_'\t-A*\u0017\u001c\u0007\u001cTzT'";
      c[15] = "DEQq\neJSM\u0014!\u000bDEQq\neJSM\u0014";
      c[16] = "%+m\u001c\u0014w+=qy\u0001\u0019|;-\u0018Gy)<k\u001c~\"w3}\u001f\u0013}\";'y\u0007(~kgH\u0012x=PnHF\"6a{\u0018\u0005\u0019zk)\u001a\u0012\"7=*\u0014~%\"ll\u0001\u0001f+9(y";
      c[17] = "5\u0014\u007fv\u000f`sE:<l`\f\u00026tWt=\u0017f7l";
      c[18] = "w.\u000f~*M1\u007fJ4IBN8F|rY\u007f-\u0016?I";
      c[19] = "nz0\u0002ta`l,gg\u000f3d1\u0017{rjdu\u0005\u001e";
      c[20] = "/]\rAS9i\fH\u000b0;\u0016KDC\u000b-'^\u0014\u00000";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, g4.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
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
            var12 = j(764307233051356L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(764307233051356L, 0L);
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
            var23 = j(764307233051356L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'Y' && var8 != 'D' && var8 != 'f' && var8 != 226) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 209) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 212) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Y') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'D') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'f') {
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
         throw new RuntimeException("a/g4" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
