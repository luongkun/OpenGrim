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
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class kw extends Z2<IF> {
   public static final kw j;
   private static final long a = odd.hX(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[28];
   private static final String[] g = new String[28];

   private kw(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"y">(25327, 5280608810833408302L ^ var1),
            List.of(new rr(a<"y">(27766, 8915698090556784560L ^ var1), new lR(b<"w">(-8437248256449176205L, var1), null, false), false)),
            List.of(
               new Bn(a<"y">(29181, 4319883899717182010L ^ var1), null),
               new Bn(a<"y">(11235, 4481325839230810150L ^ var1), null),
               new Bn(a<"y">(10187, 5975046304467268617L ^ var1), null),
               new Bn(a<"y">(22353, 7538062450862310556L ^ var1), null),
               new Bn(a<"y">(27020, 12845675081235016L ^ var1), null),
               new Bn(a<"y">(31564, 3781222101553899648L ^ var1), null),
               new Bn(a<"y">(3391, 1148646382570905343L ^ var1), null),
               new Bn(a<"y">(2403, 5210515347646356128L ^ var1), null)
            )
         ),
         IF.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My E(IF var1, int var2) {
      long var3 = a ^ 131179713225602L;

      try {
         switch (var2) {
            case 0:
               return b<"v">(var1, -5784039093033987705L, var3);
         }
      } catch (Pl var5) {
         throw b<"£">(var5, -5784624468391701413L, var3);
      }

      throw b<"ï">(this, var2, -5784299429171797108L, var3);
   }

   public f3 l(IF var1, int var2) {
      long var3 = a ^ 72331520426102L;

      try {
         switch (var2) {
            case 0:
               return b<"v">(var1, 886135908533700711L, var3);
            case 1:
               return b<"v">(var1, 886842291785290021L, var3);
            case 2:
               return b<"v">(var1, 885893879280481522L, var3);
            case 3:
               return b<"v">(var1, 886599280961379217L, var3);
            case 4:
               return b<"v">(var1, 886502075277464757L, var3);
            case 5:
               return b<"v">(var1, 886742455412758739L, var3);
            case 6:
               return b<"v">(var1, 886250621681768389L, var3);
            case 7:
               return b<"v">(var1, 886388857134031657L, var3);
            default:
               throw b<"ï">(this, var2, 885817512181996543L, var3);
         }
      } catch (Pl var5) {
         throw b<"£">(var5, 886316563347240879L, var3);
      }
   }

   public IF a() {
      return new IF();
   }

   static {
      long var9 = a ^ 137831008456810L;
      long var11 = var9 ^ 58169829415553L;
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[10];
      int var5 = 0;
      String var4 = "â\u0018äèH¨8\u0089\"#x\u001f\u001a\t¬Ò\\º\tã\u0006ÁQ´ :\u0001K®¥\u0091¯\u0092FßÈ{¯\u0085uêi#©(\u001e\u0089êÆùË\u0002\u009e\u0005h\u0014\u0003\u0010â,pÖ\u0019&³#\u001d-;MÒ\u0001\u0001\u0016 ôÏ~öï»'fæ\u001f,£\u0092`\u0001dÚÑCê\u0087ü\bP\u008a\u0083\u0006£ëül\u008e\u0010«ÿÄ\u0093\u0082ù\\ÉNÚÒm( Vì \u009fï\u0098±\u00195Dïºý.\u009f õ\u009f7§_\u0087Ûr\"Ë[¸\u0013:ï0Æ/b\u0010át\u008fi<\u0098|ó±¿&\u009eò¨Ût\u0018 ×\u009bò·&5öÓ÷·Ó;\u0099gÐË;8J\u008aBì\u0094";
      int var6 = "â\u0018äèH¨8\u0089\"#x\u001f\u001a\t¬Ò\\º\tã\u0006ÁQ´ :\u0001K®¥\u0091¯\u0092FßÈ{¯\u0085uêi#©(\u001e\u0089êÆùË\u0002\u009e\u0005h\u0014\u0003\u0010â,pÖ\u0019&³#\u001d-;MÒ\u0001\u0001\u0016 ôÏ~öï»'fæ\u001f,£\u0092`\u0001dÚÑCê\u0087ü\bP\u008a\u0083\u0006£ëül\u008e\u0010«ÿÄ\u0093\u0082ù\\ÉNÚÒm( Vì \u009fï\u0098±\u00195Dïºý.\u009f õ\u009f7§_\u0087Ûr\"Ë[¸\u0013:ï0Æ/b\u0010át\u008fi<\u0098|ó±¿&\u009eò¨Ût\u0018 ×\u009bò·&5öÓ÷·Ó;\u0099gÐË;8J\u008aBì\u0094"
         .length();
      char var3 = 24;
      int var14 = -1;

      label27:
      while (true) {
         String var15 = var4.substring(++var14, var14 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var15.getBytes("ISO-8859-1"));
            String var21 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var21;
                  if ((var14 += var3) >= var6) {
                     c = var7;
                     d = new ConcurrentHashMap();
                     j = new kw(var11);
                     return;
                  }

                  var3 = var4.charAt(var14);
                  break;
               default:
                  var7[var5++] = var21;
                  if ((var14 += var3) < var6) {
                     var3 = var4.charAt(var14);
                     continue label27;
                  }

                  var4 = "«T4b\u000efË¤\u0000\u0087\u0085»î¿Xçec/v\u0016\u001dm\u0011\u00181IÔõr\u0094\u008ayµ4ä\u0018\u000bCC6\u0084Ü\u0014ühl\u008f÷";
                  var6 = "«T4b\u000efË¤\u0000\u0087\u0085»î¿Xçec/v\u0016\u001dm\u0011\u00181IÔõr\u0094\u008ayµ4ä\u0018\u000bCC6\u0084Ü\u0014ühl\u008f÷"
                     .length();
                  var3 = 24;
                  var14 = -1;
            }

            var15 = var4.substring(++var14, var14 + var3);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 6446;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = d.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])e.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/kw", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = c[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = d.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/kw" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 17;
         case 1 -> 16;
         case 2 -> 9;
         case 3 -> 51;
         case 4 -> 52;
         case 5 -> 40;
         case 6 -> 18;
         case 7 -> 54;
         case 8 -> 55;
         case 9 -> 63;
         case 10 -> 14;
         case 11 -> 15;
         case 12 -> 42;
         case 13 -> 25;
         case 14 -> 28;
         case 15 -> 35;
         case 16 -> 45;
         case 17 -> 34;
         case 18 -> 31;
         case 19 -> 21;
         case 20 -> 7;
         case 21 -> 24;
         case 22 -> 32;
         case 23 -> 29;
         case 24 -> 47;
         case 25 -> 8;
         case 26 -> 62;
         case 27 -> 56;
         case 28 -> 22;
         case 29 -> 61;
         case 30 -> 5;
         case 31 -> 57;
         case 32 -> 48;
         case 33 -> 1;
         case 34 -> 59;
         case 35 -> 49;
         case 36 -> 19;
         case 37 -> 53;
         case 38 -> 2;
         case 39 -> 11;
         case 40 -> 20;
         case 41 -> 37;
         case 42 -> 0;
         case 43 -> 58;
         case 44 -> 36;
         case 45 -> 13;
         case 46 -> 44;
         case 47 -> 10;
         case 48 -> 12;
         case 49 -> 33;
         case 50 -> 27;
         case 51 -> 4;
         case 52 -> 6;
         case 53 -> 41;
         case 54 -> 46;
         case 55 -> 23;
         case 56 -> 26;
         case 57 -> 3;
         case 58 -> 38;
         case 59 -> 43;
         case 60 -> 30;
         case 61 -> 39;
         case 62 -> 50;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      f[0] = "^\u007f{\u0005";
      f[1] = "r\u0014\u0015[";
      f[2] = "O\ba\u001f";
      f[3] = "`Ut\u0019";
      f[4] = int.class;
      g[4] = "java/lang/Integer";
      f[5] = "M?\u0006$\u0006-F0\u0017ka/C;\b\n]5h82*]/C-5=K$W*\u0019*F";
      f[6] = "\nwy7";
      f[7] = "/h\u0003\\";
      f[8] = "z\u0014\u0014d";
      f[9] = "+w$\u0001";
      f[10] = "\u000bp\u0006;";
      f[11] = ">,{\u007f\u001bh5#j0zf>(nj";
      f[12] = "],n\u001f|e_)v\u001d\u0004}d+pA4#\u0001js\u001ee\u001cX+3N5r\u0014sf\u0019\u0004";
      f[13] = "9|)\r&jj}p\fJ]\u0005#(Os?zptC&";
      f[14] = "D}}KH\u000fI-#%\u000bkD}}KH\u000fI-#";
      f[15] = "GRx2PtEW`0(d~Ved\u0018=@\u000fd5Y\r";
      f[16] = "6/\u000b:6\u0018e.R;Z\b\np\nxcMu#Vt6";
      f[17] = "v\f4lkGt\t,n\u0013ZO\b):#\u000eqQ(kb>uM4`,[4Nk1\u0013\u0000\"Zkk.C\u007f@4P";
      f[18] = "vd\u00190Sl%e@1?EJ;\u0018r\u000695hD~S";
      f[19] = "q\"\r&\u0004\u0015s'\u0015$|\u0005H%\u000ee\u0017\u001d\"\u007f\u0003h@lr~\u0010q\r\u0006(s\u001d&|";
      f[20] = "\u000fM0\u0015{C\\Li\u0014\u0017jL/j\r+\u0013\u000fP9Q'F";
      f[21] = "r9DFx\t!8\u001dG\u0014\u0018NfE\u0004-\\15\u0019\bx";
      f[22] = "\u0014F+3R\u0013\u0016C31*'-B6e\u001aZ\u0013\u001b74[j\u0017\u0007+?\u0015\u000fV\u0004tn*UCC9mK\u0005A\u0014'\u000f";
      f[23] = "_\u001e\u0000JH7\f\u001fYK$1cA\u0001\b\u001db\u001c\u0012]\u0004H";
      f[24] = "\u001dlkX\u0015\f\u001fisZm*$ku\u0006]JA*vY\fu\u0018k6\t\\\u001bT3c^m";
      f[25] = "\u001b\fZ\u001cErH\r\u0003\u001d)J'S[^\u0010'X\u0000\u0007RE";
      f[26] = "jg^An\\9f\u0007@\u0002TV8_\u0003;\t)k\u0003\u000fn";
      f[27] = "m9Q\u0018:|>8\b\u0019VRQfY\b&v?dI\u0004.";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, kw.class.getClassLoader());
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(835869220287414L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(835869220287414L, 0L);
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
            var23 = f(835869220287414L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'v' && var8 != 'R' && var8 != 'w' && var8 != 221) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 239) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 163) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'v') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'R') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'w') {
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
         throw new RuntimeException("a/kw" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
