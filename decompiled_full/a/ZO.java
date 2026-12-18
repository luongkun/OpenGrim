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

public class ZO extends Z2<qo> {
   public static final ZO f;
   private static final long a = odd.JU(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] g = new Object[36];
   private static final String[] i = new String[36];

   private ZO(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"b">(18216, 5356108694223921509L ^ var1),
            List.of(
               new rr(a<"b">(16136, 3166235241736952129L ^ var1), new lR(b<"Ó">(9074023808785150003L, var1), null, false), false),
               new rr(a<"b">(3947, 5692756560441239853L ^ var1), new lR(b<"Ó">(9074023808785150003L, var1), null, false), false),
               new rr(a<"b">(24224, 5360300979728529643L ^ var1), new lR(b<"Ó">(9074023808785150003L, var1), null, false), false),
               new rr(a<"b">(15396, 3568330301113686636L ^ var1), new lR(b<"Ó">(9074393769239136830L, var1), null, false), false)
            ),
            List.of(
               new Bn(a<"b">(26667, 7970217245881601636L ^ var1), null),
               new Bn(a<"b">(18578, 8649071493984956119L ^ var1), null),
               new Bn(a<"b">(7908, 6788672046366455968L ^ var1), null),
               new Bn(a<"b">(23433, 8172173967234579909L ^ var1), null),
               new Bn(a<"b">(27891, 1797265190604245693L ^ var1), null),
               new Bn(a<"b">(31719, 8195164657081884069L ^ var1), null),
               new Bn(a<"b">(29164, 149025684604950445L ^ var1), null),
               new Bn(a<"b">(27367, 3976687432403586208L ^ var1), new lR(b<"Ó">(9074023808785150003L, var1), null, false)),
               new Bn(a<"b">(924, 2432964814329931228L ^ var1), new lR(b<"Ó">(9074023808785150003L, var1), null, false)),
               new Bn(a<"b">(9917, 7016602663380599038L ^ var1), null)
            )
         ),
         qo.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My S(qo var1, int var2) {
      long var3 = a ^ 104599011080256L;

      try {
         switch (var2) {
            case 0:
               return b<"Ø">(var1, -9136104271621707527L, var3);
            case 1:
               return b<"Ø">(var1, -9137643357229550512L, var3);
            case 2:
               return b<"Ø">(var1, -9135620162187030193L, var3);
            case 3:
               return b<"Ø">(var1, -9134437312343733131L, var3);
            default:
               throw b<"x">(this, var2, -9134516280422379554L, var3);
         }
      } catch (Pl var5) {
         throw b<"Ú">(var5, -9136334495613085638L, var3);
      }
   }

   public f3 G(qo var1, int var2) {
      long var3 = a ^ 39468902504827L;

      try {
         switch (var2) {
            case 0:
               return b<"Ø">(var1, 6920910517554191694L, var3);
            case 1:
               return b<"Ø">(var1, 6921914042377714870L, var3);
            case 2:
               return b<"Ø">(var1, 6920769506628023497L, var3);
            case 3:
               return b<"Ø">(var1, 6921628948527855206L, var3);
            case 4:
               return b<"Ø">(var1, 6921742393565990933L, var3);
            case 5:
               return b<"Ø">(var1, 6921986589476176517L, var3);
            case 6:
               return b<"Ø">(var1, 6921337083850185721L, var3);
            case 7:
               return b<"Ø">(var1, 6921033010368939317L, var3);
            case 8:
               return b<"Ø">(var1, 6917556473147090452L, var3);
            case 9:
               return b<"Ø">(var1, 6921504105415753911L, var3);
            default:
               throw b<"x">(this, var2, 6921453705948343975L, var3);
         }
      } catch (Pl var5) {
         throw b<"Ú">(var5, 6921545453236025601L, var3);
      }
   }

   public qo I() {
      return new qo();
   }

   static {
      long var9 = a ^ 9193776448995L;
      long var11 = var9 ^ 60748867827721L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[15];
      int var5 = 0;
      String var4 = "\túK\u0005ñ\u001e3\u009b«¶®\\²®\u0090*\u0004\u008a\u0003r\u008eÚÿlàÕíýX|\u0007Þ ÖâsB/»å+\f¤ë ~RØ \u0010\u001bñh\u0014R\u008b\u001e¡S\"®¢\u009dæ\u008c k/ý9k\u009c>h-£\u0084¦ìXéiå\u00ad/quÎ\u0005\u0016\u008côìøZ\u0088¿d\u0010³\u001bz\u0090ÖÑtHªFiºFà\u0015\u0004\u0018\u009bÐõ]m\u0007³µ:\u001cïåóe\u00160ªìÇ\u0085³n®·\u0018\u0012¬\u0082Í\u009d\u0096|8¯4ªµ%\u0012\u0019Ë\u0084.¦Ë\u0012\r6@\u0010\u0084µ`§TÚ\\êC©M\u0087´²¢\u0080 $\u009eqè\u0089º÷\u0007«ëµñ4na'?\u0007Ë\u0087³¯d¾kT4²\u000eß%\u0006 P\u0018ì\u0086\u0014ì½\u0091Ó\u00807úCÂ\n²ä\u009e\u00ad©ÒÛL÷í+®\u0007î¬\u00164\u0018\u0086Ø@´ñ\u009dâ\u001bGQ\u0090)2ê^i\u0098\n4é:=\u0085\u0097\u0010\u0006)\u008aö²Òâ\u000e\u0089ù\u0003m1_\u0089H\u0018çÝ\t)Z33Ø×|>|Mvôn\u0018ç·\u0000Ñ\táQ\u0018\u0012Í4ííU8*ev\b´[\u009cÚ\u0089Y4/~õ¢Ú÷";
      int var6 = "\túK\u0005ñ\u001e3\u009b«¶®\\²®\u0090*\u0004\u008a\u0003r\u008eÚÿlàÕíýX|\u0007Þ ÖâsB/»å+\f¤ë ~RØ \u0010\u001bñh\u0014R\u008b\u001e¡S\"®¢\u009dæ\u008c k/ý9k\u009c>h-£\u0084¦ìXéiå\u00ad/quÎ\u0005\u0016\u008côìøZ\u0088¿d\u0010³\u001bz\u0090ÖÑtHªFiºFà\u0015\u0004\u0018\u009bÐõ]m\u0007³µ:\u001cïåóe\u00160ªìÇ\u0085³n®·\u0018\u0012¬\u0082Í\u009d\u0096|8¯4ªµ%\u0012\u0019Ë\u0084.¦Ë\u0012\r6@\u0010\u0084µ`§TÚ\\êC©M\u0087´²¢\u0080 $\u009eqè\u0089º÷\u0007«ëµñ4na'?\u0007Ë\u0087³¯d¾kT4²\u000eß%\u0006 P\u0018ì\u0086\u0014ì½\u0091Ó\u00807úCÂ\n²ä\u009e\u00ad©ÒÛL÷í+®\u0007î¬\u00164\u0018\u0086Ø@´ñ\u009dâ\u001bGQ\u0090)2ê^i\u0098\n4é:=\u0085\u0097\u0010\u0006)\u008aö²Òâ\u000e\u0089ù\u0003m1_\u0089H\u0018çÝ\t)Z33Ø×|>|Mvôn\u0018ç·\u0000Ñ\táQ\u0018\u0012Í4ííU8*ev\b´[\u009cÚ\u0089Y4/~õ¢Ú÷"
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
                     c = var7;
                     d = new ConcurrentHashMap();
                     f = new ZO(var11);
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

                  var4 = "\u0085Â¨a³\u0002\u009bà3h\u008ewÕÿMÕ\u008eÅv\u0015ahã¡\u0080:Í»\u008cÞ5Í\u0018þ8à}¼l$)²\u009e\u0082\u0004à~§ÉùC2ä<{\u009bú";
                  var6 = "\u0085Â¨a³\u0002\u009bà3h\u008ewÕÿMÕ\u008eÅv\u0015ahã¡\u0080:Í»\u008cÞ5Í\u0018þ8à}¼l$)²\u009e\u0082\u0004à~§ÉùC2ä<{\u009bú".length();
                  var3 = ' ';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 7087;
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
         throw new RuntimeException("a/ZO", var11);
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
         throw new RuntimeException("a/ZO" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 36;
         case 1 -> 48;
         case 2 -> 61;
         case 3 -> 1;
         case 4 -> 57;
         case 5 -> 39;
         case 6 -> 22;
         case 7 -> 30;
         case 8 -> 4;
         case 9 -> 53;
         case 10 -> 14;
         case 11 -> 32;
         case 12 -> 27;
         case 13 -> 11;
         case 14 -> 31;
         case 15 -> 47;
         case 16 -> 49;
         case 17 -> 62;
         case 18 -> 21;
         case 19 -> 13;
         case 20 -> 7;
         case 21 -> 50;
         case 22 -> 10;
         case 23 -> 45;
         case 24 -> 28;
         case 25 -> 12;
         case 26 -> 60;
         case 27 -> 46;
         case 28 -> 44;
         case 29 -> 17;
         case 30 -> 25;
         case 31 -> 19;
         case 32 -> 51;
         case 33 -> 24;
         case 34 -> 20;
         case 35 -> 41;
         case 36 -> 29;
         case 37 -> 35;
         case 38 -> 37;
         case 39 -> 5;
         case 40 -> 34;
         case 41 -> 2;
         case 42 -> 33;
         case 43 -> 52;
         case 44 -> 54;
         case 45 -> 3;
         case 46 -> 42;
         case 47 -> 43;
         case 48 -> 16;
         case 49 -> 23;
         case 50 -> 26;
         case 51 -> 8;
         case 52 -> 59;
         case 53 -> 58;
         case 54 -> 18;
         case 55 -> 55;
         case 56 -> 9;
         case 57 -> 63;
         case 58 -> 0;
         case 59 -> 15;
         case 60 -> 40;
         case 61 -> 6;
         case 62 -> 56;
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

   private static void a() {
      g[0] = "&VgC";
      g[1] = "C%9\u0018";
      g[2] = "xZCW";
      g[3] = "\t1\u00185";
      g[4] = int.class;
      i[4] = "java/lang/Integer";
      g[5] = "F+{!j1M$jn\r3H/u\u000f1)c,O/13H9H8'8\\>d/*";
      g[6] = "%\u000b1u";
      g[7] = "\u0001a\u0001\n";
      g[8] = "U'\u0002\u0005";
      g[9] = "qG8W";
      g[10] = "^jd<";
      g[11] = "'\u0017\u0002>";
      g[12] = "@)*\u0012";
      g[13] = "tg\r\u0002L,\u007fh\u001cM-\"tc\u0018\u0017";
      g[14] = "~\u0000A.\u000eU\u007fAB\u0016S\\\u0018\u0003\u0012k\u0006\u0002g\u0002\u0013']";
      g[15] = "B\u0007C\u001duE\u0004\u001cOV\u0012d~^R\u001e|\u0007\u0002P[Yo";
      g[16] = "tg`/\u0015zu&c\u0017H,\u0012b2/BslflqF";
      g[17] = "k!\u0001$#o-:\roDiWx\u0010'*-+v\u0019`9";
      g[18] = "\u0012~\\t \bIcU(_M\"*S{;K\u001eqNrg";
      g[19] = "k?\u001c\u001b\\$j~\u001f#\u0001\u000f\r<O^Tsr=N\u0012\u000f";
      g[20] = "]X\u001aL\u0004Q\\\u0019\u0019tYd;[I\t\f\u0006DZHEW";
      g[21] = "+f\u0013s:N\"n\fkP)\u0012f[`hC\u007fg\u001acPHlr\u00008o\u000f};\u0010\u0002nL\u007f8\u001fpaK\u007f1a";
      g[22] = "v&E'z\u001e\u007f.Z?\u0010COzI$q\u0018p=Xma\"t#R&}\u001c/xG;\u0010";
      g[23] = ":6J!\u0018\u0006|-Fj\u007f9\u0006o[\"\u0011DzaRe\u0002";
      g[24] = "A\b(\u0013FOH\u00007\u000b,\u001axT#\u000f\u0010\u0001\u0018T \u0003VsB\u00177^^\u0013B\u0014;\u0018,";
      g[25] = "j\u0016\u0006-zd,\r\nf\u001d[)qQn%uk\r_gbf";
      g[26] = "\u000bBXJR\rMYT\u00015\n7\u001bII[OK\u0015@\u000eH";
      g[27] = "f-\u0001\u0018i? 6\rS\u000e/Zt\u0010\u001b`}&z\u0019\\s";
      g[28] = "\u001brt`?\u0007\u0012zkxUz\"r<sm\nOs}pU";
      g[29] = "\u0007.JV\u001e\u0013\\3C\na@7zEY\u0005P\u000b!XPY";
      g[30] = "IE`st\u0014\u000f^l8\u0013:u\u001cqp}V\t\u0012x7n";
      g[31] = "\u001b \u0012\"nq];\u001ei\to'y\u0003!g3[w\nft";
      g[32] = "m\u001c\u0014qKsd\u0014\u000bi!\u0000T\u001c\\b\u0019~9\u001d\u001da!u*\b\u0007:\u001e2;A\u0017\u0000\u001e):\u001c]`\u0019>j\u001bf";
      g[33] = "\u0002\u001a\u00009Bn\u0003[\u0003\u0001\u001fRd\u001fR9\u0015g\u001a\u001b\fg\u0011";
      g[34] = "'+xs\u0010v.#gkz\u0015\u001ewtp\u001bp!0e9\u000bJ%.or\u0017t~uzoz";
      g[35] = ";!\rj4p}:\u0001!SH\u0007{\u0005k4`8&\u000f>(";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, ZO.class.getClassLoader());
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
            var12 = f(917522950195697L, 0L);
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
            var23 = f(917522950195697L, 0L);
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
            var23 = f(917522950195697L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 216 && var8 != 'n' && var8 != 211 && var8 != 208) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)g[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'x') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 218) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)g[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 216) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'n') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 211) {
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
         throw new RuntimeException("a/ZO" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
