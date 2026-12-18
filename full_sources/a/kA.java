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

public class kA extends Z2<qm> {
   public static final kA D;
   private static final long a = odd.rV(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[33];
   private static final String[] g = new String[33];

   private kA(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"s">(482, 2904434833228017806L ^ var1),
            List.of(
               new rr(a<"s">(28008, 8621989564144704517L ^ var1), new lR(b<"c">(-2361366563995068339L, var1), null, false), false),
               new rr(a<"s">(32350, 7745875830246756159L ^ var1), new lR(b<"c">(-2361366563995068339L, var1), null, false), false)
            ),
            List.of(
               new Bn(a<"s">(23401, 5718064242374109703L ^ var1), null),
               new Bn(a<"s">(21474, 4987889711172870784L ^ var1), null),
               new Bn(a<"s">(1130, 3691244901705299213L ^ var1), null),
               new Bn(a<"s">(9805, 1418400163831060269L ^ var1), null),
               new Bn(a<"s">(5806, 7441107898184869837L ^ var1), null),
               new Bn(a<"s">(5726, 365522444373862200L ^ var1), null),
               new Bn(a<"s">(10988, 2385708554061880196L ^ var1), null),
               new Bn(a<"s">(20381, 6109844960382549753L ^ var1), new lR(b<"c">(-2359924100588335212L, var1), null, false)),
               new Bn(a<"s">(11404, 288298889169280489L ^ var1), null),
               new Bn(a<"s">(10947, 3052158109846182828L ^ var1), null)
            )
         ),
         qm.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My W(qm var1, int var2) {
      long var3 = a ^ 62641872923107L;

      try {
         switch (var2) {
            case 0:
               return b<"Ò">(var1, 4301876193224525007L, var3);
            case 1:
               return b<"Ò">(var1, 4301439361467207559L, var3);
            default:
               throw b<"y">(this, var2, 4304933970309615288L, var3);
         }
      } catch (Pl var5) {
         throw b<"ü">(var5, 4301508391317611358L, var3);
      }
   }

   public f3 p(qm var1, int var2) {
      long var3 = a ^ 25549596845486L;

      try {
         switch (var2) {
            case 0:
               return b<"Ò">(var1, -5188870114023786468L, var3);
            case 1:
               return b<"Ò">(var1, -5190177659008498591L, var3);
            case 2:
               return b<"Ò">(var1, -5189071674227429166L, var3);
            case 3:
               return b<"Ò">(var1, -5190266911110544252L, var3);
            case 4:
               return b<"Ò">(var1, -5188788194538840711L, var3);
            case 5:
               return b<"Ò">(var1, -5188435435857818850L, var3);
            case 6:
               return b<"Ò">(var1, -5189230969606477812L, var3);
            case 7:
               return b<"Ò">(var1, -5188948104741032245L, var3);
            case 8:
               return b<"Ò">(var1, -5188202057467428857L, var3);
            case 9:
               return b<"Ò">(var1, -5188546968654809807L, var3);
            default:
               throw b<"y">(this, var2, -5188694330578002127L, var3);
         }
      } catch (Pl var5) {
         throw b<"ü">(var5, -5188383358351528173L, var3);
      }
   }

   public qm g() {
      return new qm();
   }

   static {
      long var9 = a ^ 95565700855304L;
      long var11 = var9 ^ 105893062191409L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[13];
      int var5 = 0;
      String var4 = "V'Ì\u000bY01Ä\u008c\u008f\t/íÆ,Ã 87Få¦\u0015\u009c\nZEÇq$Vö\u0017\u009b\u0096ì\u008e±¹\u001du\"=Í:¹l*K ¤Ä\u0002l\u0088^5:&Uñ·dÓ\u0014S&\u0082GÉ¸$k\u009d\u008e\u0016x¯Å\u009d z\u0018\u000eµÿr\u0089\u0095°ûg)Q\u00adÐòù'Ø\u0095¨ánc10\u0018\u008aV>k+â\u0082§R\u0012ªV<âU¯\u0016º\u0084\u0080sÞ¯Ú \n\u001d/U®Nbø\u0081ª\u0095Yª?\u008fi#\u00956\u0094·mò¸Ócñã\u0084ÏÀ\u0082\u0010 tã_\u0006×\u0083æCÅü©h\u0080¿\u0012 *XO\u00904¤S#\u0087ìf³4W\u0084Ì¼H\u0018¥<\u001fCcì\u009f\rªÐ\"\u008f[ å5´Ë,ä{\u0019/\u0011ä\u009f2ðH]ð³®\u0017/\u000e@°ø|T]\u008d\u00969\u00ad\u0018F\u0097\u001eL\u001e¾2\u001d»þ\rä\u0091&r#\u0083\u0013\u000b\u0097\u009b\u009c¶¸\u0010eùÅÂuú >\u008cÈÍ}Ñ\u0010\u009bÒ";
      int var6 = "V'Ì\u000bY01Ä\u008c\u008f\t/íÆ,Ã 87Få¦\u0015\u009c\nZEÇq$Vö\u0017\u009b\u0096ì\u008e±¹\u001du\"=Í:¹l*K ¤Ä\u0002l\u0088^5:&Uñ·dÓ\u0014S&\u0082GÉ¸$k\u009d\u008e\u0016x¯Å\u009d z\u0018\u000eµÿr\u0089\u0095°ûg)Q\u00adÐòù'Ø\u0095¨ánc10\u0018\u008aV>k+â\u0082§R\u0012ªV<âU¯\u0016º\u0084\u0080sÞ¯Ú \n\u001d/U®Nbø\u0081ª\u0095Yª?\u008fi#\u00956\u0094·mò¸Ócñã\u0084ÏÀ\u0082\u0010 tã_\u0006×\u0083æCÅü©h\u0080¿\u0012 *XO\u00904¤S#\u0087ìf³4W\u0084Ì¼H\u0018¥<\u001fCcì\u009f\rªÐ\"\u008f[ å5´Ë,ä{\u0019/\u0011ä\u009f2ðH]ð³®\u0017/\u000e@°ø|T]\u008d\u00969\u00ad\u0018F\u0097\u001eL\u001e¾2\u001d»þ\rä\u0091&r#\u0083\u0013\u000b\u0097\u009b\u009c¶¸\u0010eùÅÂuú >\u008cÈÍ}Ñ\u0010\u009bÒ"
         .length();
      char var3 = 16;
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
                     D = new kA(var11);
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

                  var4 = "ÙoØùÉ¸Ð±<û(!\u001f¯~\r Fv\u0082».\u0096\u009dR\u0006\rÊÕ\rZéUá\u0005RáüÅH\u001a\u009daDIÅ!Ñ\u0004";
                  var6 = "ÙoØùÉ¸Ð±<û(!\u001f¯~\r Fv\u0082».\u0096\u009dR\u0006\rÊÕ\rZéUá\u0005RáüÅH\u001a\u009daDIÅ!Ñ\u0004".length();
                  var3 = 16;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 28253;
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
         throw new RuntimeException("a/kA", var11);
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
         throw new RuntimeException("a/kA" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 19;
         case 1 -> 0;
         case 2 -> 22;
         case 3 -> 20;
         case 4 -> 2;
         case 5 -> 56;
         case 6 -> 50;
         case 7 -> 51;
         case 8 -> 58;
         case 9 -> 47;
         case 10 -> 57;
         case 11 -> 13;
         case 12 -> 1;
         case 13 -> 60;
         case 14 -> 3;
         case 15 -> 5;
         case 16 -> 44;
         case 17 -> 21;
         case 18 -> 38;
         case 19 -> 27;
         case 20 -> 43;
         case 21 -> 7;
         case 22 -> 15;
         case 23 -> 28;
         case 24 -> 52;
         case 25 -> 46;
         case 26 -> 35;
         case 27 -> 61;
         case 28 -> 45;
         case 29 -> 32;
         case 30 -> 48;
         case 31 -> 6;
         case 32 -> 62;
         case 33 -> 59;
         case 34 -> 9;
         case 35 -> 31;
         case 36 -> 55;
         case 37 -> 39;
         case 38 -> 40;
         case 39 -> 37;
         case 40 -> 10;
         case 41 -> 29;
         case 42 -> 26;
         case 43 -> 17;
         case 44 -> 8;
         case 45 -> 12;
         case 46 -> 25;
         case 47 -> 34;
         case 48 -> 53;
         case 49 -> 42;
         case 50 -> 49;
         case 51 -> 18;
         case 52 -> 33;
         case 53 -> 36;
         case 54 -> 24;
         case 55 -> 41;
         case 56 -> 23;
         case 57 -> 16;
         case 58 -> 30;
         case 59 -> 4;
         case 60 -> 54;
         case 61 -> 63;
         case 62 -> 11;
         default -> 14;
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

   private static void a() {
      f[0] = "|\u0016\u001f\u0018";
      f[1] = "j\u0005O[";
      f[2] = "9]s\u001d";
      f[3] = "4#$*";
      f[4] = "\u001fB7\u0019";
      f[5] = int.class;
      g[5] = "java/lang/Integer";
      f[6] = "c|VR\u001cnhsG\u001d{lmxX|GvF{b\\GlmneKQgyiI\\\\";
      f[7] = "~\u001b\u001d\u0006";
      f[8] = "\u0018npD";
      f[9] = "\u001c{\u0013\r";
      f[10] = ":h#\u0002";
      f[11] = "8\u001eT-";
      f[12] = "(y5Bbo#v$\r\u0003a(} W";
      f[13] = "`%>{O6>) k>\u0019[&u}N{#e'yU";
      f[14] = "hS!O0\u0002nV-L\r\u001aV\u00143@i^7\u00126Lj";
      f[15] = "\fU3/D\tRY-?5\u00017Vx)EDO\u0015*-^";
      f[16] = "S\u0003Pl0JIU\u0019\u0011c1H\u001e\u000e~f]\u000bV\u0005\u0011u@Q\u0000\u0004}6\bZo";
      f[17] = "\"H^!J\n8\u001e\u0017\\\u001fq\u007fJ\u0001>\u0002\u001f%\\\u0004>p";
      f[18] = "\u0018D<Q\u0014Y\u0002\u0012u,V\"EFcN\\L\u001fPfN.\u0019\u0005X`K_\\\u000e\u00105,\u0012\\\u0019Z|JA\u001c\u001e\u0016\u0004";
      f[19] = ">\u0013XoC>`\u001fF\u007f2\u000f\u0005\u0010\u0013iBs}SAmY";
      f[20] = "TYS`\fDN\u000f\u001a\u001dW?\u000bL\u001byQNNGS,6\u0003QYZlOULK\u0014\u001d";
      f[21] = ".I\u0010H$?t_\u0015HV2-'MC78iH\u0012\u0016i#";
      f[22] = "\u007fb/!$[!n11Uj;^`x1Zx&#*5A";
      f[23] = "(\u000fN*C_v\u0003P:2V\u0013\f\u0005,B\u0012kOW(Y";
      f[24] = "h\u0017\u0019<\u0003\u00112\u0001\u001c<q\u001c\byA&\u0014\u0019`\b\u001ce\u0016A";
      f[25] = "2N\u001c>\u0011UhX\u0019>cXB Dg\u0007K7X\u00075\u0003P";
      f[26] = "g*R\u001a0\u000f9&L\nA\u0011\\)\u0019\u001c1B$jK\u0018*";
      f[27] = "qBvK6fwGzH\u000bDO\u0005dDo:.\u0003aHl";
      f[28] = "#\u00030P\u007fG}\u000f.@\u000eg\u0018\u0000{V~\n`C)Re";
      f[29] = "b\u0011a\u0015G\u0010xG(h\"k?\u0013>\n\u000f\u0005e\u0005;\n}P\u007f\r=\u000f\f\u0015tEhh@\u0015>\u00179\u0015\u001fP?\fY";
      f[30] = "'\u0018T>\fiy\u0014J.}y\u001c\u001b\u001f8\r$dXM<\u0016";
      f[31] = "T@zc3j\nLdsB\\oFc`+e\u0000\u00196>0";
      f[32] = ":5E\u0013Z\u007f c\fn?\u0004e \r\n\u0007u +E_`8?5L\u001f\u0019n\"'\u0002n";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, kA.class.getClassLoader());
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
            var12 = f(856257215754521L, 0L);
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
            var23 = f(856257215754521L, 0L);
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
            var23 = f(856257215754521L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 210 && var8 != 223 && var8 != 'c' && var8 != 'j') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'y') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 252) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 210) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 223) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'c') {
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
         throw new RuntimeException("a/kA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
