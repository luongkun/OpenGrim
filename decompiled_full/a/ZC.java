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

public class ZC extends Z2<qA> {
   public static final ZC W;
   private static final long a = odd.xK(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[35];
   private static final String[] g = new String[35];

   private ZC(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"u">(14960, 7797516693293931222L ^ var1),
            List.of(
               new rr(
                  a<"u">(8214, 3154705975844044985L ^ var1),
                  new lR(b<"d">(5850486165287271982L, var1), a<"u">(10040, 2597740786582292368L ^ var1), false),
                  false
               ),
               new rr(a<"u">(25370, 4533003775308088243L ^ var1), new lR(b<"d">(5854055145184578026L, var1), null, false), false)
            ),
            List.of(
               new Bn(a<"u">(25537, 321424624024863597L ^ var1), new lR(b<"d">(5850486165287271982L, var1), a<"u">(10040, 2597740786582292368L ^ var1), false)),
               new Bn(a<"u">(28090, 7439282066747182359L ^ var1), null),
               new Bn(a<"u">(10308, 8856705956653140202L ^ var1), null),
               new Bn(a<"u">(9949, 8270436544357041782L ^ var1), null),
               new Bn(a<"u">(20010, 274821717423681165L ^ var1), null),
               new Bn(a<"u">(20416, 8087606723567218538L ^ var1), null),
               new Bn(a<"u">(22850, 402596050662488551L ^ var1), null),
               new Bn(a<"u">(32537, 948930980561084349L ^ var1), null),
               new Bn(a<"u">(19189, 2368399871047002709L ^ var1), null)
            )
         ),
         qA.class
      );
   }

   @Override
   public List<_A<?>> d() {
      long var1 = a ^ 95665638734621L;
      return List.of(b<"d">(8628444683553492368L, var1));
   }

   public My x(qA var1, int var2) {
      long var3 = a ^ 138155256720777L;

      try {
         switch (var2) {
            case 0:
               return b<"À">(var1, -6833621644752774434L, var3);
            case 1:
               return b<"À">(var1, -6835324197436140498L, var3);
            default:
               throw b<"F">(this, var2, -6833889638187482555L, var3);
         }
      } catch (Pl var5) {
         throw b<"Ê">(var5, -6833850746088377691L, var3);
      }
   }

   public f3 b(qA var1, int var2) {
      long var3 = a ^ 43860024535941L;

      try {
         switch (var2) {
            case 0:
               return b<"À">(var1, 2820901366886421131L, var3);
            case 1:
               return b<"À">(var1, 2820540349104245419L, var3);
            case 2:
               return b<"À">(var1, 2821374345675123891L, var3);
            case 3:
               return b<"À">(var1, 2820484004143400673L, var3);
            case 4:
               return b<"À">(var1, 2821276700632533945L, var3);
            case 5:
               return b<"À">(var1, 2821223500667914677L, var3);
            case 6:
               return b<"À">(var1, 2821346885409279767L, var3);
            case 7:
               return b<"À">(var1, 2820863826521556602L, var3);
            case 8:
               return b<"À">(var1, 2821120914454648055L, var3);
            default:
               throw b<"F">(this, var2, 2821476840477493464L, var3);
         }
      } catch (Pl var5) {
         throw b<"Ê">(var5, 2820681293395899561L, var3);
      }
   }

   public qA C() {
      return new qA();
   }

   static {
      long var9 = a ^ 18670763400313L;
      long var11 = var9 ^ 20580534062400L;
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
      String var4 = "k\rm5a¢Â\u0091|Çé\"íª,à\u0010À]pü\u0011aUÅð\u001a\u001e£\u0002\u0002¥# \u000b±\u0080æi\u0099\u009eKå«\u008dÖ\u0016S\u0016I\b\rÞ02\u0091^·YÑW9Ox5(\u0010&omçA¦\u0015\u0093DÛ°1£öÇ\u009c \u001fTtÎ`¦\\ü^J2}7Õà)\u0087\u001fm\u0080\u0082²\u0080Æ\u0005\u0099\u009ed\u001a¥Ð\u0007 HØ·pªÑ\u0013èH¿:\u0096à\u008f\u0089³°!\u0006¤²c´mÄ\u001eq\u0006W\u009e\u000e| Ö1e\u0003¼ä\u009fdì+:3\u001cs>\"\u0082bEÊ;Ýdã^Æ\t*P\u00051\u0004 ÚÛ=«ã°\u008e1\b·\u0014Ïoø\u009bÍ\u0089ï]Ï{\u009b:úp°\u0099N\u0084£\u008f\t\u0018Ü\u0085i\u0099xâÚ\u008f|\u0089\u00891AÚ\fÎ|Aù\u008f9y\u0012\u0006 Ë|Ä\u008f4Õ¶\u00167¡¿,\u0012T\u0080\u0090&ÑÁ\u0085Ö\u009c¤\u0015\u008c\u008fÊ¨+ÜRt Ý\u0006ïÉE\u0090\\\u0000ý\u009eù\u009enAh¶\u0082!î LS0Y\u0089X\u007fú2¼;\u0006";
      int var6 = "k\rm5a¢Â\u0091|Çé\"íª,à\u0010À]pü\u0011aUÅð\u001a\u001e£\u0002\u0002¥# \u000b±\u0080æi\u0099\u009eKå«\u008dÖ\u0016S\u0016I\b\rÞ02\u0091^·YÑW9Ox5(\u0010&omçA¦\u0015\u0093DÛ°1£öÇ\u009c \u001fTtÎ`¦\\ü^J2}7Õà)\u0087\u001fm\u0080\u0082²\u0080Æ\u0005\u0099\u009ed\u001a¥Ð\u0007 HØ·pªÑ\u0013èH¿:\u0096à\u008f\u0089³°!\u0006¤²c´mÄ\u001eq\u0006W\u009e\u000e| Ö1e\u0003¼ä\u009fdì+:3\u001cs>\"\u0082bEÊ;Ýdã^Æ\t*P\u00051\u0004 ÚÛ=«ã°\u008e1\b·\u0014Ïoø\u009bÍ\u0089ï]Ï{\u009b:úp°\u0099N\u0084£\u008f\t\u0018Ü\u0085i\u0099xâÚ\u008f|\u0089\u00891AÚ\fÎ|Aù\u008f9y\u0012\u0006 Ë|Ä\u008f4Õ¶\u00167¡¿,\u0012T\u0080\u0090&ÑÁ\u0085Ö\u009c¤\u0015\u008c\u008fÊ¨+ÜRt Ý\u0006ïÉE\u0090\\\u0000ý\u009eù\u009enAh¶\u0082!î LS0Y\u0089X\u007fú2¼;\u0006"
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
                     W = new ZC(var11);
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

                  var4 = "ðë\u009c=¾\u001da[D\u0012\u0010\u0097\u0001!ã\u009cÌ:\u001eúU\u0081\u008bÙ\u0010\u0092\u0088\u0096\u0091Jm|ÈLd§æs'ù¤";
                  var6 = "ðë\u009c=¾\u001da[D\u0012\u0010\u0097\u0001!ã\u009cÌ:\u001eúU\u0081\u008bÙ\u0010\u0092\u0088\u0096\u0091Jm|ÈLd§æs'ù¤".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 29077;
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
         throw new RuntimeException("a/ZC", var11);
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
         throw new RuntimeException("a/ZC" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 41;
         case 1 -> 29;
         case 2 -> 10;
         case 3 -> 56;
         case 4 -> 33;
         case 5 -> 46;
         case 6 -> 36;
         case 7 -> 42;
         case 8 -> 30;
         case 9 -> 49;
         case 10 -> 43;
         case 11 -> 53;
         case 12 -> 44;
         case 13 -> 6;
         case 14 -> 48;
         case 15 -> 5;
         case 16 -> 60;
         case 17 -> 2;
         case 18 -> 40;
         case 19 -> 0;
         case 20 -> 59;
         case 21 -> 18;
         case 22 -> 25;
         case 23 -> 20;
         case 24 -> 9;
         case 25 -> 13;
         case 26 -> 17;
         case 27 -> 21;
         case 28 -> 11;
         case 29 -> 14;
         case 30 -> 27;
         case 31 -> 8;
         case 32 -> 22;
         case 33 -> 19;
         case 34 -> 7;
         case 35 -> 37;
         case 36 -> 63;
         case 37 -> 24;
         case 38 -> 47;
         case 39 -> 1;
         case 40 -> 45;
         case 41 -> 51;
         case 42 -> 3;
         case 43 -> 52;
         case 44 -> 34;
         case 45 -> 57;
         case 46 -> 55;
         case 47 -> 26;
         case 48 -> 23;
         case 49 -> 39;
         case 50 -> 16;
         case 51 -> 38;
         case 52 -> 50;
         case 53 -> 61;
         case 54 -> 35;
         case 55 -> 54;
         case 56 -> 15;
         case 57 -> 31;
         case 58 -> 12;
         case 59 -> 4;
         case 60 -> 28;
         case 61 -> 62;
         case 62 -> 32;
         default -> 58;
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
      f[0] = "\u0004zkr";
      f[1] = "lg7S";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "@\u0014ge";
      f[4] = "\u0014@|\u001d";
      f[5] = "\b\u0012\u0005H";
      f[6] = ";]\\Y";
      f[7] = "H=B^@MC2S\u0011'OF9Lp\u001bUm:vP\u001bOF/qG\rDR(]P\u0000";
      f[8] = "#\u0010*b";
      f[9] = "*\u001f\u0011!";
      f[10] = "\u007fa*Y";
      f[11] = "1\by:";
      f[12] = "W\tnz";
      f[13] = "QQ;3";
      f[14] = ">W\\\u0006\u0016Z5XMIwT>SI\u0013";
      f[15] = "{k/NP\u001dghg(\u0010p#%=P\u0004\u0015|x#\u0010`Ium'A\u001dK%m!(Z\bu{cE\t\u0000\"n_";
      f[16] = "Rhq\u0011|6Nk9w&[\n&c\u000f(>U{}OLb\\ny\u001e1`\fn\u007fwv*Z-xI/*Jt\u0001";
      f[17] = "\"\u0019V\nAZv\u0007\u0010\u0005>b\u001cD\u0015\u000e\u0001Q|\u0001\u000f\u0015F";
      f[18] = " Fs\u0007/ftX5\bPy\u001e\u001b0\u0003om~^*\u0018(";
      f[19] = "\u0004\bA_E%V\u0006QL)25PIQF'[\u0002GAU";
      f[20] = "\u001dr\u0014mD;\u0001q\\\u000b\u001dV@o\u0019q\u0010iFr\u0005:tj\u001ep\u001eoKl\u0003lU\u000b";
      f[21] = "XMgI|\u0002DN//\u0013o\u0000]nW%\u0012\u0002\rnQLRPHt\u0017!\n@_s/";
      f[22] = "\u007f;8e[*+%~j$\fAf{a\u001b!!#az\\";
      f[23] = "2\u0019X80qmDFxTqL(\n+4wtTH~/%";
      f[24] = ">\nfp]\u0017w\u0010'o7)\u0005R<6H\u0011i\u001b&wW";
      f[25] = "!k\u0010\u001b0:~6\u000e[T:\\ZLYi' `\u0013\u00130\"";
      f[26] = "\\\u007fR\u0000OF\ba\u0014\u000f0`\u001d\u001dW\u001aW\u001f\u000f}\u0012\u0000LX";
      f[27] = ":\u0018\u001dLA\u0000n\u0006[C>\u001e\u0004E^H\u0001\u000bd\u0000DSF";
      f[28] = "sS\u0016V8a'MPYGhM\u000eURxj-KOI?";
      f[29] = "\u0016\u0007\u00015_aB\u0019G: V(ZB1\u001fjH\u001fX*X";
      f[30] = "q'N\u001f\u0002\u001f%9\b\u0010}\u0018Oz\r\u001bB\u0014/?\u0017\u0000\u0005";
      f[31] = "1A\u000b(\u0011'-BCN@JiQ\u00026H7k\u0001\u00020!w9D\u0018vL/)S\u001fN";
      f[32] = "Q3E)^\u0015\u0003=U:21`kM']\u0017\u000e9C7N";
      f[33] = "3_M;\"\u0003gA\u000b4]\"\r\u0002K$d]v_\u00065m";
      f[34] = ")k/\u001dc05hg{\u0018]q%=\u000378.x#CS";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, ZC.class.getClassLoader());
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
            var12 = f(1047142490159085L, 0L);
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
            var23 = f(1047142490159085L, 0L);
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
            var23 = f(1047142490159085L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 192 && var8 != 'P' && var8 != 'd' && var8 != 'S') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'F') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 202) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 192) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'P') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'd') {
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
         throw new RuntimeException("a/ZC" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
