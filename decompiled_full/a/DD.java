package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class DD {
   private final tw t;
   private final Consumer<So> J;
   private final Consumer<RE> D;
   private final Consumer<So> P;
   private final Runnable Q;
   private final Runnable K;
   private @Nullable rq S;
   private @Nullable rq k;
   private @Nullable rq i;
   private @Nullable rq I;
   private @Nullable rq n;
   private int o;
   private int q;
   private float l;
   private float V;
   private float r;
   private static String[] M;
   private static final long a = odd.at(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[12];
   private static final String[] f = new String[12];

   public DD() {
      long var1 = a ^ 23654397726247L;
      long var3 = var1 ^ 14204698927539L;
      long var5 = var1 ^ 26196941814124L;
      int var7 = (int)((var1 ^ 70921673300510L) >>> 32);
      int var8 = (int)((var1 ^ 70921673300510L) << 32 >>> 32);
      long var9 = var1 ^ 79598049040106L;
      super();
      this.t = new tw();
      this.J = this::i;
      this.D = this::y;
      this.P = this::A;
      this.Q = this::c;
      this.K = this::B;
   }

   void w(Object[] var1) {
      this.S = (rq)var1[0];
      this.k = (rq)var1[1];
      this.i = (rq)var1[2];
      this.l = (Float)var1[3];

      try {
         CJB.M((VX)var1[4], this.Q);
      } finally {
         this.S = null;
         this.k = null;
         this.i = null;
      }
   }

   void M(Object[] var1) {
      long var8 = (Long)var1[1];
      var8 = a ^ var8;
      b<"ñ">(-8894066916619008917L, var8);
      this.i = (rq)var1[0];
      this.I = (rq)var1[2];
      this.o = (Integer)var1[3];
      this.q = (Integer)var1[4];
      this.l = (Float)var1[5];

      try {
         CJB.M((VX)var1[6], this.K);
      } finally {
         this.i = null;
         this.I = null;
      }

      try {
         byte var10000 = b<"ñ">(-8894197733046872312L, var8);
         if (0L < var8) {
            if (var10000 != 0) {
               return;
            }

            var10000 = 5;
         }

         b<"ñ">(new String[var10000], -8894127111619710937L, var8);
      } catch (Pl var15) {
         throw b<"ñ">(var15, -8894306416868528529L, var8);
      }
   }

   void Y(Object[] var1) {
      int var4 = (Integer)var1[2];
      rq var3 = (rq)var1[1];
      rq var2 = (rq)var1[0];
      int var5 = (Integer)var1[3];
      n_ var10001 = n_.i;
      Object[] var10007 = new Object[]{null, null, null, null, var5};
      var10007[3] = var4;
      var10007[2] = var3;
      var10007[1] = var2;
      var10007[0] = var10001;
      this.h(var10007);
   }

   void A(Object[] var1) {
      rq var3 = (rq)var1[1];
      rq var2 = (rq)var1[0];
      n_ var10001 = n_.J;
      Object[] var10007 = new Object[]{null, null, null, null, var3.n()};
      var10007[3] = var3.T();
      var10007[2] = var3;
      var10007[1] = var2;
      var10007[0] = var10001;
      this.h(var10007);
   }

   void P(Object[] var1) {
      rq var4 = (rq)var1[2];
      n_ var3 = (n_)var1[0];
      rq var2 = (rq)var1[1];
      Object[] var10007 = new Object[]{null, null, null, null, var4.n()};
      var10007[3] = var4.T();
      var10007[2] = var4;
      var10007[1] = var2;
      var10007[0] = var3;
      this.h(var10007);
   }

   private void h(Object[] var1) {
      this.n = (rq)var1[1];

      try {
         ia.N().K().K((n_)var1[0], (rq)var1[2], (Integer)var1[3], (Integer)var1[4], this.P);
      } finally {
         this.n = null;
      }
   }

   private void c(long var1) {
      var1 = a ^ var1;
      String[] var3 = b<"ñ">(-1182566507229827220L, var1);
      String[] var10000 = var3;
      rq var4 = this.S;

      label26: {
         label25: {
            try {
               if (var10000 == null) {
                  return;
               }

               var7 = this;
               if (var1 <= 0L) {
                  break label26;
               }

               if (this.k == null) {
                  break label25;
               }
            } catch (Pl var5) {
               throw b<"ñ">(var5, -1182669659480619672L, var1);
            }

            rq var10002 = this.k;
            Object[] var10006 = new Object[]{null, null, null, this.k.n()};
            var10006[2] = this.k.T();
            var10006[1] = var10002;
            var10006[0] = var4;
            this.Y(var10006);
            var4 = this.k;
         }

         var7 = this;
      }

      rq var8 = this.i;
      int var10003 = this.i.T();
      int var10004 = this.i.n();
      Object[] var10008 = new Object[]{null, null, null, null, null, 0.0F};
      var10008[4] = 1.0F;
      var10008[3] = var10004;
      var10008[2] = var10003;
      var10008[1] = var8;
      var10008[0] = var4;
      var7.m(var10008);
   }

   private void B() {
      rq var10001 = this.i;
      rq var10002 = this.I;
      int var10003 = this.o;
      int var10004 = this.q;
      Object[] var10008 = new Object[]{null, null, null, null, null, 1.0F};
      var10008[4] = 0.0F;
      var10008[3] = var10004;
      var10008[2] = var10003;
      var10008[1] = var10002;
      var10008[0] = var10001;
      this.m(var10008);
   }

   private void m(Object[] var1) {
      this.t.X(this.l);
      this.n = (rq)var1[0];
      this.V = (Float)var1[4];
      this.r = (Float)var1[5];

      try {
         ia.N().K().K(n_.x, (rq)var1[1], (Integer)var1[2], (Integer)var1[3], this.J);
      } finally {
         this.n = null;
      }
   }

   private void i(long var1, So var3) {
      var1 = a ^ var1;
      var3.W(a<"f">(20930, 1219944839675983885L ^ var1), this.n.T(), CB.Y);
      var3.H(this.D);
   }

   private void y(long var1, RE var3) {
      var1 = a ^ var1;
      var3.l(a<"f">(3348, 629225375018928985L ^ var1), 1.0F / this.n.T(), 1.0F / this.n.n());
      var3.l(a<"f">(19507, 9068657613042289275L ^ var1), this.V, this.r);
      var3.O(a<"f">(22550, 5410359043221134941L ^ var1), this.t.R());
      var3.N(a<"f">(8702, 8219612692297705396L ^ var1), this.t.R());
      var3.f(a<"f">(28382, 669715928024197266L ^ var1), this.t.k());
   }

   private void A(int var1, int var2, So var3) {
      long var4 = ((long)var1 << 32 | (long)var2 << 32 >>> 32) ^ a;
      var3.W(a<"f">(20930, 1219993972789271423L ^ var4), this.n.T(), CB.Y);
   }

   public static void z(String[] var0) {
      M = var0;
   }

   public static String[] r() {
      return M;
   }

   static {
      long var9 = a ^ 92014498653849L;
      a();
      String[] var10000 = new String[5];
      b<"ñ">(var10000, -793055264664453048L, var9);
      Cipher var0;
      Cipher var13 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var13.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[6];
      int var5 = 0;
      String var4 = "\u000b\u009e=b\u0087\u008b\u007f\u0015Õ\u00ad\u0010¢\u0013~Û1\u009f¸\u00885ä½<WÃ\u0012^!qô\u008fÔ (tá\u0092\u000frÂ\u0080Ñä[Þm\u00109XVôé\u008d5©Õyä²uÚ-Þ\u0089¥ \u0012&¾T\u000e}*'{½_&\u009d\u0004b1aÖ/,\b\u0098Mð;Ø¶&'0CÔ\u0018\u0084ÙKW^¹Ýí\fyé\u009bÐ\u0092Q<12>\u0088Ã\u0090ÝÂ";
      int var6 = "\u000b\u009e=b\u0087\u008b\u007f\u0015Õ\u00ad\u0010¢\u0013~Û1\u009f¸\u00885ä½<WÃ\u0012^!qô\u008fÔ (tá\u0092\u000frÂ\u0080Ñä[Þm\u00109XVôé\u008d5©Õyä²uÚ-Þ\u0089¥ \u0012&¾T\u000e}*'{½_&\u009d\u0004b1aÖ/,\b\u0098Mð;Ø¶&'0CÔ\u0018\u0084ÙKW^¹Ýí\fyé\u009bÐ\u0092Q<12>\u0088Ã\u0090ÝÂ"
         .length();
      char var3 = ' ';
      int var12 = -1;

      label27:
      while (true) {
         String var14 = var4.substring(++var12, var12 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var14.getBytes("ISO-8859-1"));
            String var20 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var20;
                  if ((var12 += var3) >= var6) {
                     b = var7;
                     c = new ConcurrentHashMap();
                     return;
                  }

                  var3 = var4.charAt(var12);
                  break;
               default:
                  var7[var5++] = var20;
                  if ((var12 += var3) < var6) {
                     var3 = var4.charAt(var12);
                     continue label27;
                  }

                  var4 = "£ \u0013þC ñ0\u0085§®m7ù\u0011@ xÈ°o\nËº´áü\u0010\u001f9EA'UØ9ÔX\u0006râA\u0085QAUÝN{";
                  var6 = "£ \u0013þC ñ0\u0085§®m7ù\u0011@ xÈ°o\nËº´áü\u0010\u001f9EA'UØ9ÔX\u0006râA\u0085QAUÝN{".length();
                  var3 = 16;
                  var12 = -1;
            }

            var14 = var4.substring(++var12, var12 + var3);
            var10001 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 7813;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])d.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/DD", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = b[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = c.putIfAbsent(var10, var13);
      if (var10000 == null) {
         var10000 = var13;
      }

      return (String)var10000;
   }

   private static String a(int var0, long var1, String var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/DD" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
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
         case 0 -> 50;
         case 1 -> 38;
         case 2 -> 26;
         case 3 -> 16;
         case 4 -> 8;
         case 5 -> 51;
         case 6 -> 55;
         case 7 -> 10;
         case 8 -> 58;
         case 9 -> 63;
         case 10 -> 25;
         case 11 -> 15;
         case 12 -> 7;
         case 13 -> 60;
         case 14 -> 12;
         case 15 -> 37;
         case 16 -> 42;
         case 17 -> 11;
         case 18 -> 5;
         case 19 -> 40;
         case 20 -> 59;
         case 21 -> 47;
         case 22 -> 48;
         case 23 -> 36;
         case 24 -> 41;
         case 25 -> 1;
         case 26 -> 56;
         case 27 -> 33;
         case 28 -> 14;
         case 29 -> 35;
         case 30 -> 49;
         case 31 -> 31;
         case 32 -> 62;
         case 33 -> 17;
         case 34 -> 23;
         case 35 -> 57;
         case 36 -> 54;
         case 37 -> 2;
         case 38 -> 4;
         case 39 -> 44;
         case 40 -> 21;
         case 41 -> 29;
         case 42 -> 13;
         case 43 -> 43;
         case 44 -> 45;
         case 45 -> 0;
         case 46 -> 46;
         case 47 -> 3;
         case 48 -> 19;
         case 49 -> 24;
         case 50 -> 22;
         case 51 -> 39;
         case 52 -> 6;
         case 53 -> 61;
         case 54 -> 28;
         case 55 -> 18;
         case 56 -> 52;
         case 57 -> 34;
         case 58 -> 32;
         case 59 -> 53;
         case 60 -> 20;
         case 61 -> 9;
         case 62 -> 27;
         default -> 30;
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

   private static void a() {
      e[0] = "_\u0001\u0016\t";
      e[1] = "t\u001dR^\u0012\u001a\u0001=YQ\u0003U|%JV\n\u001c\u0014";
      e[2] = void.class;
      f[2] = "java/lang/Void";
      e[3] = "\fe}R";
      e[4] = boolean.class;
      f[4] = "java/lang/Boolean";
      e[5] = "u;\u0004|";
      e[6] = "-;Hw\u0011wX\u001bCx\u00008%\u0003P\u007f\tqM";
      e[7] = "\u0001Q.)$O\n^?fEA\u0001U;<";
      e[8] = "O\ti@(f\tZ.\u0015\u0010Mu\r|Eu>\tTaDt\u0004";
      e[9] = "\u0014$s0(EGerP1\u007f\u0012f$*<\u0019\u0016<>+XC\u0017984>GM#9P";
      e[10] = "_\u001f|\u0005yJ\f^}espY\u001e=\nqA\u0007\u00181\u001a\t";
      e[11] = "RX\u0004ZLM\u0001\u0019\u0005:NwTYEUDF\n_IE<N\u0010QNFA\u0017S\u001fT:";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, DD.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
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
            var12 = b(558882331661377L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(558882331661377L, 0L);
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
            var23 = b(558882331661377L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 208 && var8 != 217 && var8 != 222 && var8 != 'l') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 229) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 241) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 208) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 217) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 222) {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/DD" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
