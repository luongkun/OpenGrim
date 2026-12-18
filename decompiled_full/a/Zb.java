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

public class Zb extends Z2<Ic> {
   public static final Zb m;
   private static final long a = odd.FJ(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final ConcurrentMap g;
   private static final Map i;
   private static final Object[] j = new Object[50];
   private static final String[] l = new String[50];

   private Zb(long var1) {
      var1 = a ^ var1;
      String var10003 = a<"x">(14755, 6314134737827898201L ^ var1);
      rr[] var10004 = new rr[b<"l">(3803, 476996941505285150L ^ var1)];
      var10004[0] = new rr(a<"x">(19453, 8909798454948843788L ^ var1), new lR(d<"à">(-7760956900882123759L, var1), null, false), false);
      var10004[1] = new rr(a<"x">(7293, 5391516536170055302L ^ var1), new lR(d<"à">(-7760956900882123759L, var1), null, false), false);
      var10004[2] = new rr(a<"x">(25314, 1960822373235652625L ^ var1), new lR(d<"à">(-7760956900882123759L, var1), null, false), false);
      var10004[3] = new rr(a<"x">(9282, 6148818927775628963L ^ var1), new lR(d<"à">(-7760956900882123759L, var1), null, false), false);
      var10004[4] = new rr(a<"x">(28820, 615781485506128498L ^ var1), new lR(d<"à">(-7760956900882123759L, var1), null, false), false);
      var10004[5] = new rr(a<"x">(16971, 2175913420393404584L ^ var1), new lR(d<"à">(-7760956900882123759L, var1), null, false), false);
      var10004[b<"l">(1520, 2115050594040629040L ^ var1)] = new rr(
         a<"x">(24062, 4176252471208658718L ^ var1), new lR(d<"à">(-7760956900882123759L, var1), null, false), false
      );
      var10004[b<"l">(11400, 1272027044452658764L ^ var1)] = new rr(
         a<"x">(11207, 8411417045169123616L ^ var1), new lR(d<"à">(-7760956900882123759L, var1), null, false), false
      );
      var10004[b<"l">(20323, 1133053476327427493L ^ var1)] = new rr(
         a<"x">(16308, 2733461740821587265L ^ var1), new lR(d<"à">(-7760956900882123759L, var1), null, false), false
      );
      var10004[b<"l">(3530, 8613924117547863817L ^ var1)] = new rr(
         a<"x">(9474, 8811528720723591158L ^ var1), new lR(d<"à">(-7760956900882123759L, var1), null, false), false
      );
      var10004[b<"l">(255, 3246620620994527806L ^ var1)] = new rr(
         a<"x">(13988, 9120429170147077211L ^ var1), new lR(d<"à">(-7761342559897384550L, var1), a<"x">(7954, 2257757828175660522L ^ var1), true), false
      );
      var10004[b<"l">(5353, 5455031937405539883L ^ var1)] = new rr(
         a<"x">(29111, 1460591429622459209L ^ var1), new lR(d<"à">(-7760956900882123759L, var1), null, false), false
      );
      var10004[b<"l">(11462, 330709860670041601L ^ var1)] = new rr(
         a<"x">(2208, 1861175270227186262L ^ var1), new lR(d<"à">(-7762279840117148390L, var1), null, false), false
      );
      super(
         new C7(
            var10003,
            List.of(var10004),
            List.of(
               new Bn(a<"x">(20197, 408118392277619733L ^ var1), null),
               new Bn(a<"x">(1987, 2244592120344452414L ^ var1), null),
               new Bn(a<"x">(18444, 605015460124775152L ^ var1), null),
               new Bn(a<"x">(23100, 4577020601441108190L ^ var1), null),
               new Bn(a<"x">(28482, 5185326429956535728L ^ var1), null),
               new Bn(a<"x">(11788, 8857247191275123944L ^ var1), null),
               new Bn(a<"x">(806, 5294971660430055903L ^ var1), null),
               new Bn(a<"x">(8002, 362018243547891116L ^ var1), null),
               new Bn(a<"x">(8282, 5523598528441531053L ^ var1), null),
               new Bn(a<"x">(19954, 3403092726092846871L ^ var1), null)
            )
         ),
         Ic.class
      );
   }

   @Override
   public List<_A<?>> d() {
      long var1 = a ^ 103321450668313L;
      return List.of(d<"à">(8625272541754361368L, var1));
   }

   public My g(Ic var1, int var2) {
      long var3 = a ^ 71954398662672L;

      try {
         switch (var2) {
            case 0:
               return d<"è">(var1, 5097260665582892351L, var3);
            case 1:
               return d<"è">(var1, 5096331163942602074L, var3);
            case 2:
               return d<"è">(var1, 5095132689385233332L, var3);
            case 3:
               return d<"è">(var1, 5095428070778181008L, var3);
            case 4:
               return d<"è">(var1, 5095611177262646791L, var3);
            case 5:
               return d<"è">(var1, 5095847886573712957L, var3);
            case 6:
               return d<"è">(var1, 5096586120774576633L, var3);
            case 7:
               return d<"è">(var1, 5095314873482375021L, var3);
            case 8:
               return d<"è">(var1, 5095928143281337345L, var3);
            case 9:
               return d<"è">(var1, 5096729542619064122L, var3);
            case 10:
               return d<"è">(var1, 5094744802362153089L, var3);
            case 11:
               return d<"è">(var1, 5096245402571255402L, var3);
            case 12:
               return d<"è">(var1, 5096192800036316563L, var3);
            default:
               throw d<"A">(this, var2, 5094806302283321611L, var3);
         }
      } catch (Pl var5) {
         throw d<"ò">(var5, 5095638366856754034L, var3);
      }
   }

   public f3 z(Ic var1, int var2) {
      long var3 = a ^ 128446164375889L;

      try {
         switch (var2) {
            case 0:
               return d<"è">(var1, 1151196999240785406L, var3);
            case 1:
               return d<"è">(var1, 1151746876471262974L, var3);
            case 2:
               return d<"è">(var1, 1149575047858609454L, var3);
            case 3:
               return d<"è">(var1, 1151489127865962978L, var3);
            case 4:
               return d<"è">(var1, 1151375653206372308L, var3);
            case 5:
               return d<"è">(var1, 1150303962423836504L, var3);
            case 6:
               return d<"è">(var1, 1151590366806355166L, var3);
            case 7:
               return d<"è">(var1, 1150050228635855841L, var3);
            case 8:
               return d<"è">(var1, 1149977984611021338L, var3);
            case 9:
               return d<"è">(var1, 1150335628518367950L, var3);
            default:
               throw d<"A">(this, var2, 1150510705600454489L, var3);
         }
      } catch (Pl var5) {
         throw d<"ò">(var5, 1150227408189028915L, var3);
      }
   }

   public Ic K() {
      return new Ic();
   }

   static {
      long var20 = a ^ 135912160491806L;
      long var22 = var20 ^ 23364414106972L;
      a();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[25];
      int var16 = 0;
      String var15 = "j³`½bèe7^ÎFÑ_³pÀ \u0006t\u001e\u0086ÅQ6d,\u0080\u0010\nj\u0090h_Ñm¹Vø\u009bÂÊQ8u\u0091%²\u0010à\u0010\u008bA´O@\u0090þB¯D\u008aÕ\"ìÅË\u0018 H¼¡\u0019Ò§p¥áþ0\u0083ÅÑÉö\u0088\u008a\u0016Á±\u007fµ \u0089V2Q\u0003c<6:èª\u0099\u0000\u001eçßÑ\u000eÙ»ùÁ\u0016ë5\u0094\u0000\u0082\u009céJÞ\u0018»µY\u008b'ê\u0006eBq¦\u0014\u008er«Æ`ò\u00ad\u008f\u0001W¼]\u0010lú\u0016Ã\u009be+Ký\u001a÷Ø\u0005W!Î T*VQ\u000ejê'§\u009eSÉ&üL<Kj¬j\u0000Sd|=x±½Åâoz\u0010[\nDµØyUv\u0099Îû9'OÐ\u0094\u0010bê\u0097g\u008fX+îÑ£hö+a\u000fZ Ò¹Góabb.b°Iå\báèFÑü\u0088t\u0094\u008e>\u009aY\u0010íbÃ\\à³ ÚÌñ!\r\u0013\u0090Tëóg¢6\u0092rò\u008aï\u0012g«;¡:cû\u000e,'\u0015÷:\u0018\u0092tó\u001d^Ùº÷¬3t5\u0012ÉkÓ>f\u0002\u008d\u0090\u0093] \u0010\u008e\u0080\u009a4\u000fÚMÆ\\\u009a\u009aÜM¢Ä!\u0010¨<\u0090\u0095ú[°ÛdÌ\u008ag\fÜ=\u0010 9\u008f~£Gm`Ê¦bÄKVæ®hYØ[f5Õ?O³\"·q\u0010\u0091¨\b @eEº \u0001¿#¤^¾³îh\u0088;OU`ï:%\u001e]E\u0080\u009d¡PÓN\u0002\u0010±»jG\u0018¾¬kâ0\u000fYf6óÓ ôj\u0010\u0013AEÙ3\u0000\u0014=kW$ëá\u0095yâ\u009d\u001f\u0088²\u009ckí0Õú\u0007[ª\u0010Èª^É\u0010FÒX\u00ad`\u000b\u0094AcÂl\u0010ô'7)=\u009c¥jH0\u0010c{ \u0080Â \u009aòZI¹{üÐ\u001cÂkÆ\u0099³\u0014\u001d\u00852É¤jz®¡\u000f'\u0014\u0010Íµ\u008c=\u0010\b\u0095ê£·²&\u0000þð!±\u0013\u0004\u0096Í";
      int var17 = "j³`½bèe7^ÎFÑ_³pÀ \u0006t\u001e\u0086ÅQ6d,\u0080\u0010\nj\u0090h_Ñm¹Vø\u009bÂÊQ8u\u0091%²\u0010à\u0010\u008bA´O@\u0090þB¯D\u008aÕ\"ìÅË\u0018 H¼¡\u0019Ò§p¥áþ0\u0083ÅÑÉö\u0088\u008a\u0016Á±\u007fµ \u0089V2Q\u0003c<6:èª\u0099\u0000\u001eçßÑ\u000eÙ»ùÁ\u0016ë5\u0094\u0000\u0082\u009céJÞ\u0018»µY\u008b'ê\u0006eBq¦\u0014\u008er«Æ`ò\u00ad\u008f\u0001W¼]\u0010lú\u0016Ã\u009be+Ký\u001a÷Ø\u0005W!Î T*VQ\u000ejê'§\u009eSÉ&üL<Kj¬j\u0000Sd|=x±½Åâoz\u0010[\nDµØyUv\u0099Îû9'OÐ\u0094\u0010bê\u0097g\u008fX+îÑ£hö+a\u000fZ Ò¹Góabb.b°Iå\báèFÑü\u0088t\u0094\u008e>\u009aY\u0010íbÃ\\à³ ÚÌñ!\r\u0013\u0090Tëóg¢6\u0092rò\u008aï\u0012g«;¡:cû\u000e,'\u0015÷:\u0018\u0092tó\u001d^Ùº÷¬3t5\u0012ÉkÓ>f\u0002\u008d\u0090\u0093] \u0010\u008e\u0080\u009a4\u000fÚMÆ\\\u009a\u009aÜM¢Ä!\u0010¨<\u0090\u0095ú[°ÛdÌ\u008ag\fÜ=\u0010 9\u008f~£Gm`Ê¦bÄKVæ®hYØ[f5Õ?O³\"·q\u0010\u0091¨\b @eEº \u0001¿#¤^¾³îh\u0088;OU`ï:%\u001e]E\u0080\u009d¡PÓN\u0002\u0010±»jG\u0018¾¬kâ0\u000fYf6óÓ ôj\u0010\u0013AEÙ3\u0000\u0014=kW$ëá\u0095yâ\u009d\u001f\u0088²\u009ckí0Õú\u0007[ª\u0010Èª^É\u0010FÒX\u00ad`\u000b\u0094AcÂl\u0010ô'7)=\u009c¥jH0\u0010c{ \u0080Â \u009aòZI¹{üÐ\u001cÂkÆ\u0099³\u0014\u001d\u00852É¤jz®¡\u000f'\u0014\u0010Íµ\u008c=\u0010\b\u0095ê£·²&\u0000þð!±\u0013\u0004\u0096Í"
         .length();
      char var14 = 16;
      int var26 = -1;

      label54:
      while (true) {
         String var27 = var15.substring(++var26, var26 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var27.getBytes("ISO-8859-1"));
            String var38 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var38;
                  if ((var26 += var14) >= var17) {
                     c = var18;
                     d = new ConcurrentHashMap();
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[8];
                     int var3 = 0;
                     String var4 = "µ¨^E.Î'§\u009b¯¸®\u0015 m58$-\u0006\u0092\u0001B\u0081w\u0099ÆÑl\u0017(,+\u0010\u0099´\u0000P¾8±\u009c\nÕ¶;¥!";
                     int var5 = "µ¨^E.Î'§\u009b¯¸®\u0015 m58$-\u0006\u0092\u0001B\u0081w\u0099ÆÑl\u0017(,+\u0010\u0099´\u0000P¾8±\u009c\nÕ¶;¥!".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var30 = var6;
                        var10001 = var3++;
                        long var42 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var45 = -1;

                        while (true) {
                           long var8 = var42;
                           byte[] var10 = var0.doFinal(
                              new byte[]{
                                 (byte)(var8 >>> 56),
                                 (byte)(var8 >>> 48),
                                 (byte)(var8 >>> 40),
                                 (byte)(var8 >>> 32),
                                 (byte)(var8 >>> 24),
                                 (byte)(var8 >>> 16),
                                 (byte)(var8 >>> 8),
                                 (byte)var8
                              }
                           );
                           long var47 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var45) {
                              case 0:
                                 var30[var10001] = var47;
                                 if (var2 >= var5) {
                                    f = var6;
                                    g = new ConcurrentHashMap();
                                    m = new Zb(var22);
                                    return;
                                 }
                                 break;
                              default:
                                 var30[var10001] = var47;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "\u001cJ}þÎ\u009dk\u001e¡\fGZ_Ó\u0014L";
                                 var5 = "\u001cJ}þÎ\u009dk\u001e¡\fGZ_Ó\u0014L".length();
                                 var2 = 0;
                           }

                           byte var36 = var2;
                           var2 += 8;
                           var7 = var4.substring(var36, var2).getBytes("ISO-8859-1");
                           var30 = var6;
                           var10001 = var3++;
                           var42 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var45 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var26);
                  break;
               default:
                  var18[var16++] = var38;
                  if ((var26 += var14) < var17) {
                     var14 = var15.charAt(var26);
                     continue label54;
                  }

                  var15 = "\u008bG=y\u008cm;¼\\¨\u0087w\u0001#6<\u0010køÌg\u008döÐf'\u001b)\u0089NùD\u0082";
                  var17 = "\u008bG=y\u008cm;¼\\¨\u0087w\u0001#6<\u0010køÌg\u008döÐf'\u001b)\u0089NùD\u0082".length();
                  var14 = 16;
                  var26 = -1;
            }

            var27 = var15.substring(++var26, var26 + var14);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 3764;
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
         throw new RuntimeException("a/Zb", var11);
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
         throw new RuntimeException("a/Zb" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 22144;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = g.get(var14);
      if (var10000 != null) {
         return (Integer)var10000;
      }

      byte[] var4 = new byte[]{
         (byte)(var1 >>> 56),
         (byte)(var1 >>> 48),
         (byte)(var1 >>> 40),
         (byte)(var1 >>> 32),
         (byte)(var1 >>> 24),
         (byte)(var1 >>> 16),
         (byte)(var1 >>> 8),
         (byte)var1
      };
      long var5 = f[var3];
      byte[] var7 = new byte[]{
         (byte)(var5 >>> 56),
         (byte)(var5 >>> 48),
         (byte)(var5 >>> 40),
         (byte)(var5 >>> 32),
         (byte)(var5 >>> 24),
         (byte)(var5 >>> 16),
         (byte)(var5 >>> 8),
         (byte)var5
      };
      Long var8 = Thread.currentThread().threadId();
      Object[] var9 = (Object[])i.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            i.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/Zb", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = g.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int a(int var0, long var1, int var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Zb" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      }

      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 24;
         case 1 -> 49;
         case 2 -> 41;
         case 3 -> 40;
         case 4 -> 27;
         case 5 -> 38;
         case 6 -> 31;
         case 7 -> 18;
         case 8 -> 42;
         case 9 -> 7;
         case 10 -> 28;
         case 11 -> 25;
         case 12 -> 37;
         case 13 -> 32;
         case 14 -> 43;
         case 15 -> 12;
         case 16 -> 8;
         case 17 -> 39;
         case 18 -> 22;
         case 19 -> 61;
         case 20 -> 15;
         case 21 -> 44;
         case 22 -> 54;
         case 23 -> 6;
         case 24 -> 13;
         case 25 -> 0;
         case 26 -> 29;
         case 27 -> 36;
         case 28 -> 48;
         case 29 -> 20;
         case 30 -> 56;
         case 31 -> 59;
         case 32 -> 26;
         case 33 -> 55;
         case 34 -> 2;
         case 35 -> 47;
         case 36 -> 60;
         case 37 -> 5;
         case 38 -> 33;
         case 39 -> 14;
         case 40 -> 53;
         case 41 -> 63;
         case 42 -> 57;
         case 43 -> 45;
         case 44 -> 1;
         case 45 -> 10;
         case 46 -> 9;
         case 47 -> 34;
         case 48 -> 3;
         case 49 -> 58;
         case 50 -> 19;
         case 51 -> 51;
         case 52 -> 21;
         case 53 -> 35;
         case 54 -> 4;
         case 55 -> 23;
         case 56 -> 46;
         case 57 -> 17;
         case 58 -> 11;
         case 59 -> 30;
         case 60 -> 50;
         case 61 -> 62;
         case 62 -> 52;
         default -> 16;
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

      l[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      j[0] = "\u0011q{6";
      j[1] = "6\u001dyW";
      j[2] = "\u0005\u001a#\b";
      j[3] = int.class;
      l[3] = "java/lang/Integer";
      j[4] = "\u001fU$\u0015";
      j[5] = ",\u007f\u0014r";
      j[6] = "o\u0004Iq";
      j[7] = "e\u00062\u0010";
      j[8] = "E%0UoPN*!\u001a\bRK!>{4H`\"\u0004[4RK7\u0003L\"Y_0/[/";
      j[9] = ">13X";
      j[10] = "\u0002\u0005C3";
      j[11] = "c=\b$";
      j[12] = "lB\u0015@";
      j[13] = "fB^R";
      j[14] = ";97^";
      j[15] = "g7Yp";
      j[16] = "l.,xbNg!=7\u0003@l*9m";
      j[17] = "q/\u000bu[\u0013,q\u001a5buJq\u001f#\u0012M, \u001d+\u001e";
      j[18] = ")\u0000\r=];oE\u0012z1\u001a\u0016B\u0015 I+j\u0004P?\u000e";
      j[19] = "\u000b\u000f\"\"TnW\u0012 :>PE`( QuIX$)^`";
      j[20] = "?<uu6,l1|p\u0007M\u0006m\u007f+~q<g|6e\u0012;1o<<n;mr.\u0007";
      j[21] = "\\GBJ1\u001c\u000fF\r\u001d\t\u0007$9B\u001bb\u001e\u001cZC\u000e2\u0001";
      j[22] = "\u0004kU'+\rWj\u001ap\u0013\u0016j\u0015Xpt\u001c[s\tr|\u0010";
      j[23] = "\u0012\u001f+OAoOA:\u000fx\u0017)A?\u0019\b1O\u0010=\u0011\u0004";
      j[24] = ".\u0012wZz-}\u001f~_Kz\u0017D\u007f_\"ih\u0006w\u001e'\u0013*\u0012*\b1lh\u001ak\rK";
      j[25] = "$>%5\u0006vx#'-lHkQ/7\u0003mfi#>\fx";
      j[26] = "GB%~h\r\u001a\u001c4>Qu\u0003 a#6E\u001aF0!>I";
      j[27] = "5ovf}#h1g&Dc\u000e1b04}h``88";
      j[28] = "E_Kv@7\u0016RBsqh|\u000eA(\bjF\u0004B5\u0013\tARQ?JuA\u000eL-q";
      j[29] = "NkQ!13\u0012vS9[\r\u0011\u0004[#4(\f<W*;=";
      j[30] = "#\u0011?-\n\u0001p\u001c6(;|\u001aC\"'\u0000\u0007{\u0010#hW?";
      j[31] = "\u001dw+M\u0011\u0001Aj)U{?a\u0018!O\u0014\u001a_ -F\u001b\u000f";
      j[32] = "/!dL%\u0018| +\u001b\u001d\u0003\u007f_d\u000eo\u0017jejIl\u001c";
      j[33] = "yX\u0000vW$?\u001d\u001f1;\u0012F\u001a\u0018kC4:\\]t\u0004";
      j[34] = "W\u0001sr\u0004%\u000b\u001cqjn\u001b\u0017nyp\u0001>\u0015Vuy\u000e+";
      j[35] = ")9p\u0017LWu$r\u000f&iMVz\u0015ILknv\u001cFY";
      j[36] = "4I6)\r7i\u0017'i4H\u000f\u001b)wHs7\u0017 x]";
      j[37] = "9-\"Timj,m\u0003Qv\\S#\b>p|k/\u00011e";
      j[38] = "S5Cw3\\\u000ekR7\n\u001dhkW!z\u0002\u000e:U)v";
      j[39] = "Jel\u0010K6\f sW'3u't\r_&\ta1\u0012\u0018";
      j[40] = "W\u001e\u001c$f\u0015\u0004\u0013\u0015!WDnL\u0001.l\u0013\u000f\u001f\u0000a;+T\u001c\u001af4\u0011^\u001f\u0007}W\u0014T\u001e\u0016#+JS\f\u0006\u001f";
      j[41] = "\u0001p[\u0013/\u000eRq\u0014D\u0017\u0015U\u000eZOx\u0013D6VFw\u0006";
      j[42] = "``yTX\u007f<}{L2A&\u000f\u007f]Uh8i._]d";
      j[43] = "0\u007fi[#Fm!x\u001b\u001a\u0011\u000b!}\rj\u0018mp\u007f\u0005f";
      j[44] = "`S\u000f<\u000e\u0017=\r\u001e|7~[\r\u001bjGI=\\\u0019bK";
      j[45] = "MG*\u007fV\u0005\u0001\\-\r\\|MG*\u007fV\u0005\u0001\\-";
      j[46] = "7!LNP=j\u007f]\u000eid\f\u007fX\u0018\u0019cj.Z\u0010\u0015";
      j[47] = "9{:\u0001\u0006\u007f(zr\u001f8x,\u0005s\u0019Wn,=\u007f\u0010X{";
      j[48] = "YAC\tfm\nLJ\fW!`\u0013^\u0003lk\u0001@_L;SZCEK4iP@XPWhZT\\\t21\rV^2";
      j[49] = "O5lSH>\u0013(nK\"\u0000\u0014ZfQM%\rbjXB0";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4], false, Zb.class.getClassLoader());
            j[var4] = var5;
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = l[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            j[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  j[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(1144654664643517L, 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = l[var4];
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
            j[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(1144654664643517L, 0L);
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
                  j[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(1144654664643517L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 232 && var8 != 'w' && var8 != 224 && var8 != 'B') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)j[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'A') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 242) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)j[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 232) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'w') {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Zb" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
