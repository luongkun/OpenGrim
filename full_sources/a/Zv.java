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

public class Zv extends Z2<Ox> {
   public static final Zv T;
   private static final long a = odd.wn(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[36];
   private static final String[] g = new String[36];

   private Zv(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"d">(11736, 4256803843558955615L ^ var1),
            List.of(
               new rr(a<"d">(7049, 3370361559432424459L ^ var1), new lR(b<"à">(2939820820002364430L, var1), null, false), false),
               new rr(a<"d">(14773, 7996221403750026814L ^ var1), new lR(b<"à">(2939820820002364430L, var1), null, false), false),
               new rr(a<"d">(28002, 4594062540710779617L ^ var1), new lR(b<"à">(2940737851173769087L, var1), null, false), false),
               new rr(a<"d">(12451, 853236724893042471L ^ var1), new lR(b<"à">(2940596288983053909L, var1), null, false), false),
               new rr(a<"d">(13761, 5613158434791932481L ^ var1), new lR(b<"à">(2939820820002364430L, var1), null, false), false)
            ),
            List.of(
               new Bn(a<"d">(11037, 7675573710872108187L ^ var1), null),
               new Bn(a<"d">(11916, 7029842657392089357L ^ var1), null),
               new Bn(a<"d">(3555, 5117349281749531244L ^ var1), null),
               new Bn(a<"d">(17054, 3587443701255583003L ^ var1), null),
               new Bn(a<"d">(22370, 535259057637728494L ^ var1), null),
               new Bn(a<"d">(144, 7626876917798827805L ^ var1), null),
               new Bn(a<"d">(28065, 4407371349011896879L ^ var1), null),
               new Bn(a<"d">(2708, 4101628481023769886L ^ var1), null)
            )
         ),
         Ox.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My I(Ox var1, int var2) {
      long var3 = a ^ 78669286155493L;

      try {
         switch (var2) {
            case 0:
               return b<"Ñ">(var1, 4444397835545324073L, var3);
            case 1:
               return b<"Ñ">(var1, 4443800512561431508L, var3);
            case 2:
               return b<"Ñ">(var1, 4442388489739447023L, var3);
            case 3:
               return b<"Ñ">(var1, 4442505837576183800L, var3);
            case 4:
               return b<"Ñ">(var1, 4444461681244105168L, var3);
            default:
               throw b<"$">(this, var2, 4443907690571267178L, var3);
         }
      } catch (Pl var5) {
         throw b<"U">(var5, 4442247474201542242L, var3);
      }
   }

   public f3 b(Ox var1, int var2) {
      long var3 = a ^ 95508573255924L;

      try {
         switch (var2) {
            case 0:
               return b<"Ñ">(var1, -2180916310087760153L, var3);
            case 1:
               return b<"Ñ">(var1, -2182163638438106575L, var3);
            case 2:
               return b<"Ñ">(var1, -2181057583868780020L, var3);
            case 3:
               return b<"Ñ">(var1, -2181446305630133111L, var3);
            case 4:
               return b<"Ñ">(var1, -2181558618701902195L, var3);
            case 5:
               return b<"Ñ">(var1, -2181804315530779676L, var3);
            case 6:
               return b<"Ñ">(var1, -2181342681546979960L, var3);
            case 7:
               return b<"Ñ">(var1, -2181628115410427482L, var3);
            default:
               throw b<"$">(this, var2, -2181727665573082308L, var3);
         }
      } catch (Pl var5) {
         throw b<"U">(var5, -2182247063962033549L, var3);
      }
   }

   public Ox H() {
      return new Ox();
   }

   static {
      long var9 = a ^ 102023448904436L;
      long var11 = var9 ^ 121235358837311L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[14];
      int var5 = 0;
      String var4 = "\u0014\u008a\u001fFr\u0084){\u0081\u0005l¼\u007f\u000fé\u009d\u0018¯ªéÕÔø\u0014\f[\u009c\u0018\u009b¯\u001eâ\u00ad\u000e\u009ezë¾D23\u0010\u0010z\u0014×ê\"÷´×9\u0093CSú\u0085\u0081 5Íä\u0080Y~\u00167üSþ¿ï\u007fü\u0012V\u0089\u00070\tÝ\u0002>À\u008a/%S²\u0016;\u0010î³¡ç\u0093ªJ\u0018·\"\u001b¶À\u008a÷I\u0018¨wJw[4v\u008a0,8q\u0016É\u00845\u0001\u0084S*\u008e\u008cv? TÉ©ÈòÌî\u0093\u000b\u0006ÙQ\u0094Ê²·cú\u0091|\u0016Åë¸©gv\u0001l&pÓ `O½\u0012Õ}ð\u000f-R\u0090pà'\u0001Fíê¬ÞsÌáHT\u008c,IxÚô0 ¬CÍ§sS{Â\u0004!ê¼\u0005uæªh2jæ\u0088;\u000bHAJ\u0096ÿ \u001f4?\u0018fQãÁ\u009bÑ\u0087\r\u0005°q ¯2\u000eÿ}\u0013Jó\u0015\u008e¿° ,\u0006®\u001aÌ¸<.r\u0082û*5÷ZÓ\r(\u001f>e\t¹\u008bÇ\u0011®IÿR*D sü¶u\u0096Ö?òy\u001fÖò\u00ad*kÊ\u0001é8Jo¼Ð\u0082\u009c8Ù÷8pÔ>";
      int var6 = "\u0014\u008a\u001fFr\u0084){\u0081\u0005l¼\u007f\u000fé\u009d\u0018¯ªéÕÔø\u0014\f[\u009c\u0018\u009b¯\u001eâ\u00ad\u000e\u009ezë¾D23\u0010\u0010z\u0014×ê\"÷´×9\u0093CSú\u0085\u0081 5Íä\u0080Y~\u00167üSþ¿ï\u007fü\u0012V\u0089\u00070\tÝ\u0002>À\u008a/%S²\u0016;\u0010î³¡ç\u0093ªJ\u0018·\"\u001b¶À\u008a÷I\u0018¨wJw[4v\u008a0,8q\u0016É\u00845\u0001\u0084S*\u008e\u008cv? TÉ©ÈòÌî\u0093\u000b\u0006ÙQ\u0094Ê²·cú\u0091|\u0016Åë¸©gv\u0001l&pÓ `O½\u0012Õ}ð\u000f-R\u0090pà'\u0001Fíê¬ÞsÌáHT\u008c,IxÚô0 ¬CÍ§sS{Â\u0004!ê¼\u0005uæªh2jæ\u0088;\u000bHAJ\u0096ÿ \u001f4?\u0018fQãÁ\u009bÑ\u0087\r\u0005°q ¯2\u000eÿ}\u0013Jó\u0015\u008e¿° ,\u0006®\u001aÌ¸<.r\u0082û*5÷ZÓ\r(\u001f>e\t¹\u008bÇ\u0011®IÿR*D sü¶u\u0096Ö?òy\u001fÖò\u00ad*kÊ\u0001é8Jo¼Ð\u0082\u009c8Ù÷8pÔ>"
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
                     T = new Zv(var11);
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

                  var4 = ":Dx-/eµînÄò\u0002\u0016\u0087g¼\u0018\u0006Ýè\fj\u0080\u008a=èçãn§\u0006c«\u0089eò¬\nÐa4";
                  var6 = ":Dx-/eµînÄò\u0002\u0016\u0087g¼\u0018\u0006Ýè\fj\u0080\u008a=èçãn§\u0006c«\u0089eò¬\nÐa4".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 24397;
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
         throw new RuntimeException("a/Zv", var11);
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
         throw new RuntimeException("a/Zv" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 27;
         case 1 -> 44;
         case 2 -> 31;
         case 3 -> 22;
         case 4 -> 8;
         case 5 -> 47;
         case 6 -> 26;
         case 7 -> 54;
         case 8 -> 19;
         case 9 -> 34;
         case 10 -> 46;
         case 11 -> 63;
         case 12 -> 37;
         case 13 -> 12;
         case 14 -> 57;
         case 15 -> 49;
         case 16 -> 33;
         case 17 -> 48;
         case 18 -> 30;
         case 19 -> 21;
         case 20 -> 52;
         case 21 -> 13;
         case 22 -> 50;
         case 23 -> 55;
         case 24 -> 29;
         case 25 -> 32;
         case 26 -> 3;
         case 27 -> 60;
         case 28 -> 53;
         case 29 -> 62;
         case 30 -> 45;
         case 31 -> 5;
         case 32 -> 43;
         case 33 -> 16;
         case 34 -> 58;
         case 35 -> 41;
         case 36 -> 56;
         case 37 -> 7;
         case 38 -> 38;
         case 39 -> 18;
         case 40 -> 1;
         case 41 -> 51;
         case 42 -> 14;
         case 43 -> 6;
         case 44 -> 42;
         case 45 -> 36;
         case 46 -> 28;
         case 47 -> 24;
         case 48 -> 35;
         case 49 -> 17;
         case 50 -> 0;
         case 51 -> 39;
         case 52 -> 11;
         case 53 -> 61;
         case 54 -> 25;
         case 55 -> 4;
         case 56 -> 20;
         case 57 -> 15;
         case 58 -> 40;
         case 59 -> 2;
         case 60 -> 10;
         case 61 -> 59;
         case 62 -> 23;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      f[0] = "\u0012\n|'";
      f[1] = "w,\nL";
      f[2] = "-@\u0013\b";
      f[3] = int.class;
      g[3] = "java/lang/Integer";
      f[4] = "\u0017\u000e\u007f`\u007f\\\u001c\u0001n/\u0018^\u0019\nqN$D2\tKn$^\u0019\u001cLy2U\r\u001b`n?";
      f[5] = "\u000bq y";
      f[6] = "$\u001dZ=";
      f[7] = "\u0007&\u001eC";
      f[8] = "/\b\u0003'";
      f[9] = "ha,a";
      f[10] = "\u0013tf$";
      f[11] = "\f)!}";
      f[12] = "9~\\D";
      f[13] = "x8{t\u0003Ms7j;bCx<na";
      f[14] = "b\u000fWdg\u0018l\u001f+j&ceXV$\u007f\u001fl\u000fA+";
      f[15] = "\u001eqg+j\u0007\u0010a\u001b%g|\u0019&fkr\u0000\u0010qqd";
      f[16] = "/9+uz\u0007(?<t\u0007%\u0010x)4:\u0005o\u007f/#;";
      f[17] = "-\u0005^M\bJ-\u001cGOrp\u0011\\^\b\u001c_o\u0017Z\u0003\u000f";
      f[18] = "G\u0019T\u000b4Q@\u001fC\nIWxXVJtS\u0007_P]u";
      f[19] = "\u007fy0,1!\u007f`).K<C 0i%4=k4b6";
      f[20] = "y6U\nzD'2OOJv@uZL4J;{J0";
      f[21] = "f}m\u0014IFfdt\u00163bZ$mQ]S$oiZN";
      f[22] = "\u0005WoE\"'\u000bG\u0013K\u0019\\\u0002\u0000n\u0005: \u000bWy\n";
      f[23] = ".\u0013<`TWp\u0017&%dz\u0017T67\rD{\u00179;\u001c%,U2j\u0005\u001ev\u00031'd";
      f[24] = "G\u00190aE@\u0019\u001d*$us~Z?'\u000bN\u0005T/[O\\\u0013\r57\fS\u001f\u001cTdE_\u0006_)$E\u0003\u0010d";
      f[25] = "\u0018\u0006\u001eR\u0010\u0017\u0018\u001f\u0007Pj3[oE\u0005\u0013\u001dU\u0011\u000e\u0001\u0018\u000e";
      f[26] = "7-ToGe74Mm=y\u000btT*Spu?P!@";
      f[27] = "hz i=\u0017hc9kG\u001cT# ,)\u0002*h$':";
      f[28] = "\bp1u!=Vt+0\u0011%13>3o3J=.O+!\\d4#h.PuUqu!Kd'0/s\u000f\r";
      f[29] = "([ v<R/]7wAB\u0017\u001a\"7|Ph\u001d$ }";
      f[30] = "\u0000b;/\u0004!\u0000{\"-~\u0014<;;j\u00104Bp?a\u0003";
      f[31] = "hZ\u0013_\"26^\t\u001a\u0012!Q\u001d\u0019\b{!=^\u0016\u0004j@j\u001c\u001dUs{0J\u001e\u0018\u0012";
      f[32] = "\u0003\u0007\u0005&il]\u0003\u001fcYw:A\u0004m3'VK_ne\u001e\u0001\u001f\u0010v`r\u000bD\u0013 Y";
      f[33] = "sk49\b\u001dsr-;r\u0018O24|\u001c\b1y0w\u000f";
      f[34] = "zB\u0006\u0012nCz[\u001f\u0010\u0014`F\u0017\u001c_oA$TQ\u0010k";
      f[35] = "L(1nA4B8M`}OL{3.\u0006q\u001e/3\u007f";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, Zv.class.getClassLoader());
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
            var12 = f(925271069615551L, 0L);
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
            var23 = f(925271069615551L, 0L);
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
            var23 = f(925271069615551L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 209 && var8 != 208 && var8 != 224 && var8 != 210) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == '$') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'U') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 209) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 208) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 224) {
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
         throw new RuntimeException("a/Zv" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
