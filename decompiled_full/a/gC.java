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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class gC extends gT<gC> {
   private pL V;
   private pL S;
   private pL q;
   private pL d;
   private double E;
   private static final long a = odd.AP(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final Object[] c = new Object[19];
   private static final String[] e = new String[19];

   public gC() {
      long var1 = a ^ 2180649053600L;
      super();
      this.V = c<"p">(4460294058160185698L, var1);
      this.S = c<"p">(4460294058160185698L, var1);
      this.q = c<"p">(4460294058160185698L, var1);
      this.d = c<"p">(4460294058160185698L, var1);
      this.E = 1.5;
   }

   public static gC d() {
      long var0 = a ^ 1066990264138L;
      return (gC)c<"µ">(new gC(), c<"W">(-8139241399843002675L, var0), -8139450403058302379L, var0);
   }

   public static gC F(pL var0, pL var1, pL var2, pL var3) {
      long var4 = a ^ 140310142956676L;
      return c<"µ">(c<"W">(7260587562141124979L, var4), var0, var1, var2, var3, 7261248052152503542L, var4);
   }

   public gC j(pL var1, pL var2, pL var3, pL var4) {
      long var5 = a ^ 19280787320261L;
      c<"µ">(this, 9044588550558942430L, var5);
      c<"µ">(this, c<"W">(9044506110561457218L, var5), 9044861423244882138L, var5);
      this.V = var1;
      this.S = var2;
      this.q = var3;
      this.d = var4;
      this.E = 1.5;
      return this;
   }

   public gC O(double var1) {
      this.E = var1;
      return this;
   }

   @Override
   protected TD p(p3 var1, CN7 var2) {
      long var3 = a ^ 127808497259207L;
      return new e_(
         c<"µ">(this, var1, b, 0.0F, 0.0F, c<"µ">(this, -4431227035374315399L, var3), -4429741098530672973L, var3),
         new By(this.V, this.S, this.q, this.d, this.E)
      );
   }

   static {
      a();
      long var0 = a ^ 32426052043515L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("83Ðn>AìáR=sý9\u008b ßÍA+,]²U\u0098".getBytes("ISO-8859-1"));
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
      if (e[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 57;
         case 1 -> 0;
         case 2 -> 38;
         case 3 -> 40;
         case 4 -> 24;
         case 5 -> 8;
         case 6 -> 13;
         case 7 -> 39;
         case 8 -> 59;
         case 9 -> 11;
         case 10 -> 16;
         case 11 -> 49;
         case 12 -> 42;
         case 13 -> 32;
         case 14 -> 55;
         case 15 -> 36;
         case 16 -> 15;
         case 17 -> 43;
         case 18 -> 9;
         case 19 -> 33;
         case 20 -> 61;
         case 21 -> 54;
         case 22 -> 12;
         case 23 -> 50;
         case 24 -> 25;
         case 25 -> 31;
         case 26 -> 58;
         case 27 -> 46;
         case 28 -> 56;
         case 29 -> 44;
         case 30 -> 63;
         case 31 -> 30;
         case 32 -> 53;
         case 33 -> 52;
         case 34 -> 7;
         case 35 -> 14;
         case 36 -> 47;
         case 37 -> 6;
         case 38 -> 17;
         case 39 -> 22;
         case 40 -> 1;
         case 41 -> 34;
         case 42 -> 29;
         case 43 -> 21;
         case 44 -> 23;
         case 45 -> 62;
         case 46 -> 45;
         case 47 -> 18;
         case 48 -> 20;
         case 49 -> 5;
         case 50 -> 28;
         case 51 -> 37;
         case 52 -> 3;
         case 53 -> 19;
         case 54 -> 10;
         case 55 -> 4;
         case 56 -> 60;
         case 57 -> 35;
         case 58 -> 51;
         case 59 -> 27;
         case 60 -> 26;
         case 61 -> 48;
         case 62 -> 41;
         default -> 2;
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

      e[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      c[0] = "\u0013`\u0001Q";
      c[1] = "\u0017\u0019&'";
      c[2] = "JW\u00137";
      c[3] = void.class;
      e[3] = "java/lang/Void";
      c[4] = "yZr.";
      c[5] = "\u0004-\u0001XDh\u000f\"\u0010\u00179p\u001c%\u0019^";
      c[6] = float.class;
      e[6] = "java/lang/Float";
      c[7] = "u'j!";
      c[8] = "'J\u0015N";
      c[9] = "G\u000f~\r";
      c[10] = "_\u001fj;zZT\u0010{t\u001bT_\u001b\u007f.";
      c[11] = "\u0000wP\tdo\u0007s\u00048VPD0\u0011U#)T/S8'hF#\u0014Vq4T)n";
      c[12] = "h1\u0014AC'o5@pE\u0018n7\u001a\nD($dFL:#3i\u001a\u001dD}'dRp\u0006)dlN\u0015X|94*L\u000b)0mO\u0012^th\t\u0017LPbkuGM]#U7\u0014\u000fW%8yW\u0014[\u0018";
      c[13] = "GH\u000f_T2@L[nO\rD\u0016]\u0004N|\u0018\t_\u0016-3\u001c\u001c[\r\\o\u0003\u001eIn\u0013k\u0016\u001aR\u001fOt\u0014\b1PKa\u0010\u0013@\fTc\u0002p\fV\u0013<\u0003O\u000bRG\r";
      c[14] = "cV(G(asIj*L\u0018cV(G(asIj*";
      c[15] = ")\n]\u001a\u001fb.\u000e\t+\u001f]._\u0018S\t=n\\^Sf";
      c[16] = "-F\u0004C~%qY\u0006Q\u001d\f\u0013\u001e\u000eEw7bB\u0011Ge";
      c[17] = "\u000fq\u0014:\fs\bu@\u000b\rL\u000fu@qK0_tM0u";
      c[18] = "jI}O7\u0017mM)~\"(jI}O7\u0017mM)~";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4], false, gC.class.getClassLoader());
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

      String var6 = e[var4];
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
            var12 = j(768639043223779L, 0L);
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

      String var6 = e[var4];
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
            var23 = j(768639043223779L, 0L);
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
            var23 = j(768639043223779L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 208 && var8 != 'o' && var8 != 'p' && var8 != 'z') {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 181) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'W') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 208) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'o') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'p') {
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
         throw new RuntimeException("a/gC" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
