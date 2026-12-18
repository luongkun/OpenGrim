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

public class k0 extends Z2<q5> {
   public static final k0 c;
   private static final long a = odd.VU(MethodHandles.lookup().lookupClass());
   private static final String[] d;
   private static final ConcurrentMap e;
   private static final Map f = new HashMap(13);
   private static final Object[] g = new Object[34];
   private static final String[] i = new String[34];

   private k0(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"y">(17318, 8884079125673749693L ^ var1),
            List.of(
               new rr(a<"y">(18323, 6162047861242931335L ^ var1), new lR(b<"K">(7501954981773184445L, var1), null, false), false),
               new rr(
                  a<"y">(28994, 1196480944865156689L ^ var1),
                  new lR(b<"K">(7498608130259119149L, var1), a<"y">(25017, 5798260359090769580L ^ var1), false),
                  false
               ),
               new rr(a<"y">(25266, 6363477258880552362L ^ var1), new lR(b<"K">(7501954981773184445L, var1), null, false), false)
            ),
            List.of(
               new Bn(a<"y">(30092, 5824142397507213974L ^ var1), null),
               new Bn(a<"y">(16873, 6816050622334119673L ^ var1), null),
               new Bn(a<"y">(16536, 8128442243586862986L ^ var1), null),
               new Bn(a<"y">(356, 8343052177153683061L ^ var1), null),
               new Bn(a<"y">(27012, 470177841232610963L ^ var1), null),
               new Bn(a<"y">(15722, 2712571489977815676L ^ var1), null),
               new Bn(a<"y">(27062, 8047654436512794283L ^ var1), null),
               new Bn(a<"y">(19117, 221367590556116404L ^ var1), null)
            )
         ),
         q5.class
      );
   }

   @Override
   public List<_A<?>> d() {
      long var1 = a ^ 41417400164591L;
      return List.of(b<"K">(8627948249749626481L, var1));
   }

   public My W(q5 var1, int var2) {
      long var3 = a ^ 90349637724282L;

      try {
         switch (var2) {
            case 0:
               return b<"Õ">(var1, 4552831072781703693L, var3);
            case 1:
               return b<"Õ">(var1, 4551720536806949419L, var3);
            case 2:
               return b<"Õ">(var1, 4550171268375283606L, var3);
            default:
               throw b<"m">(this, var2, 4551326963096858028L, var3);
         }
      } catch (Pl var5) {
         throw b<"ì">(var5, 4551889397080434451L, var3);
      }
   }

   public f3 b(q5 var1, int var2) {
      long var3 = a ^ 109552055723953L;

      try {
         switch (var2) {
            case 0:
               return b<"Õ">(var1, 8134137357625308115L, var3);
            case 1:
               return b<"Õ">(var1, 8133880525302873796L, var3);
            case 2:
               return b<"Õ">(var1, 8135093083669899518L, var3);
            case 3:
               return b<"Õ">(var1, 8133569061279602585L, var3);
            case 4:
               return b<"Õ">(var1, 8134515691814559130L, var3);
            case 5:
               return b<"Õ">(var1, 8133841186785672096L, var3);
            case 6:
               return b<"Õ">(var1, 8134411684129423948L, var3);
            case 7:
               return b<"Õ">(var1, 8134421769955293962L, var3);
            default:
               throw b<"m">(this, var2, 8134601740214714765L, var3);
         }
      } catch (Pl var5) {
         throw b<"ì">(var5, 8133710680626489560L, var3);
      }
   }

   public q5 t() {
      return new q5();
   }

   static {
      long var9 = a ^ 3014792818456L;
      long var11 = var9 ^ 90080924059392L;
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
      String var4 = "\u009bÑF\n¾\u0001NF\u0089ú!(¬sù9\u009c\u000fº¤ÕªÐÿq\u0098AxÆ*\u001c1\u0018\u008cC7Í\u007f\u0014·\u0081Ä`¤\u00864Zm\u0085\u0001Zäë'\u0095\u0085\u000f\u0010 \u0018\u0095'^\u008c>à³ðð\u0015PaÍ\u009e\u0018ì-\u009c\u0092\u008dâ\u000e\u0086\u0005Ä§\t¨-\u0090\röA9½F\rå\u0012\u0010KÏÏ\u0015ôý\u001dÃÔqYÅwµê\u0095 ¢_X\u00164\u009f¿ÐY-¾´Ð\u008e;6¹_&A¤¢ûXÛb\u009cÊèÙgä \u0096\"\u0085\u0015\u008b\u001a ò\u0081ó\fCî«O\u0000¼Ñò`»2¹\u001a+R\u0095\u0007Ùkßç\u0018°ñ\u0080á´\u0016î\u0092\u00ad\u0092}¤\u001b\u008alQ@æÏ×,®Ú´\u00106ö?\u0018âZ\u0085C\u00197Nü¹íy/\u0018~ÖL \u001cu\u0095r)èl¡\u0018ùî7\u001bÇ¥\\ªÅ\u0001æ\u0010\u0081Q\u001a_ó\u0004LóÝÉ¾\u0013!\u0081d\u0006";
      int var6 = "\u009bÑF\n¾\u0001NF\u0089ú!(¬sù9\u009c\u000fº¤ÕªÐÿq\u0098AxÆ*\u001c1\u0018\u008cC7Í\u007f\u0014·\u0081Ä`¤\u00864Zm\u0085\u0001Zäë'\u0095\u0085\u000f\u0010 \u0018\u0095'^\u008c>à³ðð\u0015PaÍ\u009e\u0018ì-\u009c\u0092\u008dâ\u000e\u0086\u0005Ä§\t¨-\u0090\röA9½F\rå\u0012\u0010KÏÏ\u0015ôý\u001dÃÔqYÅwµê\u0095 ¢_X\u00164\u009f¿ÐY-¾´Ð\u008e;6¹_&A¤¢ûXÛb\u009cÊèÙgä \u0096\"\u0085\u0015\u008b\u001a ò\u0081ó\fCî«O\u0000¼Ñò`»2¹\u001a+R\u0095\u0007Ùkßç\u0018°ñ\u0080á´\u0016î\u0092\u00ad\u0092}¤\u001b\u008alQ@æÏ×,®Ú´\u00106ö?\u0018âZ\u0085C\u00197Nü¹íy/\u0018~ÖL \u001cu\u0095r)èl¡\u0018ùî7\u001bÇ¥\\ªÅ\u0001æ\u0010\u0081Q\u001a_ó\u0004LóÝÉ¾\u0013!\u0081d\u0006"
         .length();
      char var3 = ' ';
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
                     d = var7;
                     e = new ConcurrentHashMap();
                     c = new k0(var11);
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

                  var4 = "Q{Ì\u008díµ\u0084\u008a9\u009ch\u0093¿\u008f:6\u0018ê0Ð¦ÓS*±{\u008f/B½ý\u001b¾9wzé¾!\u009d\u008c";
                  var6 = "Q{Ì\u008díµ\u0084\u008a9\u009ch\u0093¿\u008f:6\u0018ê0Ð¦ÓS*±{\u008f/B½ý\u001b¾9wzé¾!\u009d\u008c".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 1801;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = e.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])f.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            f.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/k0", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = d[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = e.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/k0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      }

      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 57;
         case 1 -> 4;
         case 2 -> 54;
         case 3 -> 30;
         case 4 -> 47;
         case 5 -> 59;
         case 6 -> 15;
         case 7 -> 16;
         case 8 -> 61;
         case 9 -> 51;
         case 10 -> 39;
         case 11 -> 36;
         case 12 -> 25;
         case 13 -> 10;
         case 14 -> 40;
         case 15 -> 58;
         case 16 -> 37;
         case 17 -> 63;
         case 18 -> 38;
         case 19 -> 35;
         case 20 -> 33;
         case 21 -> 55;
         case 22 -> 44;
         case 23 -> 56;
         case 24 -> 9;
         case 25 -> 1;
         case 26 -> 42;
         case 27 -> 22;
         case 28 -> 23;
         case 29 -> 34;
         case 30 -> 32;
         case 31 -> 6;
         case 32 -> 13;
         case 33 -> 12;
         case 34 -> 53;
         case 35 -> 49;
         case 36 -> 27;
         case 37 -> 48;
         case 38 -> 2;
         case 39 -> 62;
         case 40 -> 29;
         case 41 -> 17;
         case 42 -> 24;
         case 43 -> 45;
         case 44 -> 31;
         case 45 -> 46;
         case 46 -> 5;
         case 47 -> 20;
         case 48 -> 11;
         case 49 -> 52;
         case 50 -> 3;
         case 51 -> 60;
         case 52 -> 21;
         case 53 -> 0;
         case 54 -> 14;
         case 55 -> 43;
         case 56 -> 8;
         case 57 -> 19;
         case 58 -> 50;
         case 59 -> 18;
         case 60 -> 26;
         case 61 -> 41;
         case 62 -> 7;
         default -> 28;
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

   private static void a() {
      g[0] = "\u0016\u0015R\t";
      g[1] = "2k`-";
      g[2] = int.class;
      i[2] = "java/lang/Integer";
      g[3] = "8#,\u001e";
      g[4] = "\r(\u001dZ";
      g[5] = "l:%.";
      g[6] = "^Vc^";
      g[7] = "\u0002dl\u001e\u001fZ\tk}QxX\f`b0DB'cX\u0010DX\fv_\u0007RS\u0018qs\u0010_";
      g[8] = "k|O8";
      g[9] = "\tw0\u0017";
      g[10] = "Lp`h";
      g[11] = "f6}@";
      g[12] = "d]\u001eR";
      g[13] = "m\u0019\";B\u0003f\u00163t#\rm\u001d7.";
      g[14] = "74HB+0n?\u0007\u001e\u0017Q\fjIB*}q+\u000bMx";
      g[15] = "3~\f\u0013\u000bd-%\u001axl*L$\u000e\u0013Pf6\u007f\u0016DF";
      g[16] = "`V\u001bQUa;\rZN3d[U\u001a\u0014O{'\u000eAUP";
      g[17] = "\u0018MN@W%AF\u0001\u001ckc#\u0013O@Vh^R\rO\u0004";
      g[18] = "WA=\bo\u000b\\\u0005w7Qj\u000f@4PlRP\u0001xX\u000eW__#^eTVQ!7";
      g[19] = "x%\u007fW[ax&$@)aHl?\u0000Gm6l<[P";
      g[20] = "6MC;x&oF\fgDY\r\u0013B;ykpR\u00004+";
      g[21] = "M5\u0001}Eq\u0014>N!y\u000e\tW\u0002'\u001ds\u0004*Ce\u0012!";
      g[22] = "*}s/\u001e{sv<s\"<\u0011#r/\u001f6lb0 M";
      g[23] = "w(\r,&1|lG\u0013&P/)\u0004t%hphH|Gm\u007f6\u0013z,nv8\u0011\u0013";
      g[24] = "\"\n&\u001a\u0001Q{\u0001iF=\u0001\u0019T'\u001a\u0000\u001cd\u0015e\u0015R";
      g[25] = "RFA\\I\u0002Y\u0002\u000bcwcL]]\b\u0017\u001dR\u0006Kc\u0011\u001dA^X[N\\\rV:Y\u0017YQK]\u001e\u0013\\Y9";
      g[26] = "DCWDxvO\u0007\u001d{p\u0017\u001b\u0001^\u0006#vT@I\u0004\u0019)\u0018NQAxfYYS{";
      g[27] = "n\u001c \u0001l=eXj>q\\p\u0007<U2\"n\\*>";
      g[28] = "!.v\tZ)x%9UfG\u001apw\t[dg15\u0006\t";
      g[29] = "OFX\u001aQ\\\u0016M\u0017Fm\u0002t\u0018Y\u001aP\u0011\tY\u001b\u0015\u0002";
      g[30] = "DDY\u007furO\u0000\u0013@~\u0013Z_E++mD\u0004S@-mW\\@xr,\u001bT\"\u007fja_QK>r.N;";
      g[31] = "g}nt@uy&x\u001f'G\u0018&hcN5$\"0p\u0010";
      g[32] = "\n\u0018`d\u000eyQC!{hO1\u001ba!\u0014cM@:`\u000b";
      g[33] = "9W%x\u007f\"`\\j$CZ\u0002\u000b\u007fw'axPg 1";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, k0.class.getClassLoader());
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            g[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  g[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(925144264476949L, 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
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
            g[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(925144264476949L, 0L);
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
                  g[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(925144264476949L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 213 && var8 != 196 && var8 != 'K' && var8 != 238) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)g[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'm') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 236) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)g[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 213) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 196) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'K') {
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
         throw new RuntimeException("a/k0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
