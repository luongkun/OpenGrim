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

public class Zh extends Z2<Ig> {
   public static final Zh r;
   private static final long a = odd.sJ(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[40];
   private static final String[] g = new String[40];

   private Zh(int var1, char var2, short var3) {
      long var4 = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      super(
         new C7(
            a<"u">(9654, 6809131706977160965L ^ var4),
            List.of(
               new rr(a<"u">(3193, 3391746138447423176L ^ var4), new lR(b<"p">(4655425757629755768L, var4), null, false), false),
               new rr(a<"u">(13384, 5146781935597362942L ^ var4), new lR(b<"p">(4655425757629755768L, var4), null, false), false),
               new rr(a<"u">(14332, 5310668146282241356L ^ var4), new lR(b<"p">(4655425757629755768L, var4), null, false), false),
               new rr(a<"u">(16663, 2280897589661690803L ^ var4), new lR(b<"p">(4655425757629755768L, var4), null, false), false),
               new rr(a<"u">(32170, 6839768836698298135L ^ var4), new lR(b<"p">(4655425757629755768L, var4), null, false), false),
               new rr(a<"u">(30906, 8914134929311453724L ^ var4), new lR(b<"p">(4655425757629755768L, var4), null, false), false),
               new rr(a<"u">(27480, 2381366695044923878L ^ var4), new lR(b<"p">(4655425757629755768L, var4), null, false), false),
               new rr(a<"u">(5979, 5341978468574969327L ^ var4), new lR(b<"p">(4655425757629755768L, var4), null, false), false),
               new rr(a<"u">(14067, 7428068538024467530L ^ var4), new lR(b<"p">(4655425757629755768L, var4), null, false), false)
            ),
            List.of(
               new Bn(a<"u">(15619, 7965837484758833081L ^ var4), null),
               new Bn(a<"u">(10560, 5345289660032156668L ^ var4), null),
               new Bn(a<"u">(11344, 3731228958603642600L ^ var4), null),
               new Bn(a<"u">(14945, 8917497723872678099L ^ var4), null),
               new Bn(a<"u">(29077, 3393147485988739874L ^ var4), null),
               new Bn(a<"u">(15047, 7311884316861796450L ^ var4), null),
               new Bn(a<"u">(10523, 6416091550766302112L ^ var4), null),
               new Bn(a<"u">(20586, 1602801097737435853L ^ var4), null),
               new Bn(a<"u">(32534, 4646630290548676003L ^ var4), null),
               new Bn(a<"u">(21107, 1708258404302682316L ^ var4), new lR(b<"p">(4654913846982885095L, var4), null, false))
            )
         ),
         Ig.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My p(Ig var1, int var2) {
      long var3 = a ^ 101235153644364L;

      try {
         switch (var2) {
            case 0:
               return b<"Ï">(var1, 8983827413636373639L, var3);
            case 1:
               return b<"Ï">(var1, 8981159304961884654L, var3);
            case 2:
               return b<"Ï">(var1, 8982101592084236700L, var3);
            case 3:
               return b<"Ï">(var1, 8981047144188148969L, var3);
            case 4:
               return b<"Ï">(var1, 8980642748149143869L, var3);
            case 5:
               return b<"Ï">(var1, 8983662915176646351L, var3);
            case 6:
               return b<"Ï">(var1, 8980256826132549132L, var3);
            case 7:
               return b<"Ï">(var1, 8981247407781608541L, var3);
            case 8:
               return b<"Ï">(var1, 8981199611719124816L, var3);
            default:
               throw b<"Å">(this, var2, 8983697110234476138L, var3);
         }
      } catch (Pl var5) {
         throw b<"ì">(var5, 8981020319502229665L, var3);
      }
   }

   public f3 f(Ig var1, int var2) {
      long var3 = a ^ 39116519912732L;

      try {
         switch (var2) {
            case 0:
               return b<"Ï">(var1, 7130023978616563814L, var3);
            case 1:
               return b<"Ï">(var1, 7132689261976767808L, var3);
            case 2:
               return b<"Ï">(var1, 7131145969360157555L, var3);
            case 3:
               return b<"Ï">(var1, 7132889706423670110L, var3);
            case 4:
               return b<"Ï">(var1, 7133127432726236725L, var3);
            case 5:
               return b<"Ï">(var1, 7129295477348644753L, var3);
            case 6:
               return b<"Ï">(var1, 7133020184294301284L, var3);
            case 7:
               return b<"Ï">(var1, 7129485457024563706L, var3);
            case 8:
               return b<"Ï">(var1, 7129652235234390887L, var3);
            case 9:
               return var1.dD;
            default:
               throw b<"Å">(this, var2, 7132961680651092847L, var3);
         }
      } catch (Pl var5) {
         throw b<"ì">(var5, 7129903978672291569L, var3);
      }
   }

   public Ig t() {
      return new Ig();
   }

   static {
      long var9 = a ^ 124474505430258L;
      long var10001 = var9 ^ 126935517185134L;
      int var11 = (int)((var9 ^ 126935517185134L) >>> 32);
      int var12 = (int)((var9 ^ 126935517185134L) << 32 >>> 48);
      int var13 = (int)(var10001 << 48 >>> 48);
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[20];
      int var5 = 0;
      String var4 = "º\u008bõ\u0017\u001e6¹ß÷\u001dùÜ¦8+ª\u0018p\u0007Ý\u0016a\u0084êÛ-ÎÍÖ\u0012\u0014Æ²-\u0094Ý\u000bÃB®\n UdGÂ¨\u0013OEüjã\u0015[¿ú$¹b\u009d\u008d§¯\u009f\u008f~\u0007ÿq\u008b\u000e3\u001c\u0010\u0087`¯\tGQ~Í£-\u000b\u0087\u0013\u008fíR\u0010+À\u00960\u009a\u0010±>,pÞ\u0099h\u000e\u0012*\u0018,\u0013C\u0086â\u008eÍÌ\u0013¯¦×8\u0000mKs\u0005\u0095\u0087ìE\u0005\u00ad µû\u0095SÄé\u0013DÝvóÈø%ºÓ\u0003\u0007Tp-åFØìÆX0\u008317Ù W\u0000\tÉ \u0098GPî\u0014\u008dS+\u0019©\u0010µùewl\u0007\u008beµ(Íaâ-\u0003\u0089\u0010\u0016>÷Ú\u0018q{\u0010¶Þ{E«gv\u0010\u0010\u0099KQ£\u0016vÊ\u0081\u008fÃI¡\u0011»lc ¢YeDáîÑiQ±'\u009b ÞáÚÓ~ä'f)\u0091 \u0014n4N_Ù\tþ Ãví&\u001d~Ì?Zû\u0090?\u00adÚ\u0014ò¯À\u0099(\"\u0004\n¿¤à9Î:5\u0016\u001f\u0010<\u0015µAæW¾\u0013òK\u0084$f°\u0084\u0088 BÕ\u008a¨o\u0019\u008f2ÕU^Ô.-\u0097\u001c·ýn\u0084HM\n>\u0012\u00043\u0086ç\u0014ì¯\u0018Ûõ\u00963U¡ß\u0002\u007f\u0093Ð¨°ÁÒ\u001cZç\u0083äí\u0085Û*\u0010üCyCtÿ¸uw(îw¥%l\n\u0010ÀpqÏÑÞI\u0098í\u001dg\u0089\nsC\u000b ä\u0012|\u0093Ù\b+\u007f/\u0096\u0099\u0011<:¨×Ã\u0011ó\u0092ß-Qd\u0086)ã[®2nö";
      int var6 = "º\u008bõ\u0017\u001e6¹ß÷\u001dùÜ¦8+ª\u0018p\u0007Ý\u0016a\u0084êÛ-ÎÍÖ\u0012\u0014Æ²-\u0094Ý\u000bÃB®\n UdGÂ¨\u0013OEüjã\u0015[¿ú$¹b\u009d\u008d§¯\u009f\u008f~\u0007ÿq\u008b\u000e3\u001c\u0010\u0087`¯\tGQ~Í£-\u000b\u0087\u0013\u008fíR\u0010+À\u00960\u009a\u0010±>,pÞ\u0099h\u000e\u0012*\u0018,\u0013C\u0086â\u008eÍÌ\u0013¯¦×8\u0000mKs\u0005\u0095\u0087ìE\u0005\u00ad µû\u0095SÄé\u0013DÝvóÈø%ºÓ\u0003\u0007Tp-åFØìÆX0\u008317Ù W\u0000\tÉ \u0098GPî\u0014\u008dS+\u0019©\u0010µùewl\u0007\u008beµ(Íaâ-\u0003\u0089\u0010\u0016>÷Ú\u0018q{\u0010¶Þ{E«gv\u0010\u0010\u0099KQ£\u0016vÊ\u0081\u008fÃI¡\u0011»lc ¢YeDáîÑiQ±'\u009b ÞáÚÓ~ä'f)\u0091 \u0014n4N_Ù\tþ Ãví&\u001d~Ì?Zû\u0090?\u00adÚ\u0014ò¯À\u0099(\"\u0004\n¿¤à9Î:5\u0016\u001f\u0010<\u0015µAæW¾\u0013òK\u0084$f°\u0084\u0088 BÕ\u008a¨o\u0019\u008f2ÕU^Ô.-\u0097\u001c·ýn\u0084HM\n>\u0012\u00043\u0086ç\u0014ì¯\u0018Ûõ\u00963U¡ß\u0002\u007f\u0093Ð¨°ÁÒ\u001cZç\u0083äí\u0085Û*\u0010üCyCtÿ¸uw(îw¥%l\n\u0010ÀpqÏÑÞI\u0098í\u001dg\u0089\nsC\u000b ä\u0012|\u0093Ù\b+\u007f/\u0096\u0099\u0011<:¨×Ã\u0011ó\u0092ß-Qd\u0086)ã[®2nö"
         .length();
      char var3 = 16;
      int var15 = -1;

      label27:
      while (true) {
         String var16 = var4.substring(++var15, var15 + var3);
         byte var18 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var16.getBytes("ISO-8859-1"));
            String var23 = a(var8).intern();
            switch (var18) {
               case 0:
                  var7[var5++] = var23;
                  if ((var15 += var3) >= var6) {
                     c = var7;
                     d = new ConcurrentHashMap();
                     r = new Zh(var11, (char)var12, (short)var13);
                     return;
                  }

                  var3 = var4.charAt(var15);
                  break;
               default:
                  var7[var5++] = var23;
                  if ((var15 += var3) < var6) {
                     var3 = var4.charAt(var15);
                     continue label27;
                  }

                  var4 = "\u0083¨\u0085¯ï\u0017WrZ\u0098«4¬\u009c\u008dÍ YÈ9\u0013\u0095\u001dí8^ôÿ\u007f\u007fné\u000bÑa½¿Þe\u001d=êb*!wz\u0087æ";
                  var6 = "\u0083¨\u0085¯ï\u0017WrZ\u0098«4¬\u009c\u008dÍ YÈ9\u0013\u0095\u001dí8^ôÿ\u007f\u007fné\u000bÑa½¿Þe\u001d=êb*!wz\u0087æ".length();
                  var3 = 16;
                  var15 = -1;
            }

            var16 = var4.substring(++var15, var15 + var3);
            var18 = 0;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 27178;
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
         throw new RuntimeException("a/Zh", var11);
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
         throw new RuntimeException("a/Zh" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 26;
         case 1 -> 6;
         case 2 -> 28;
         case 3 -> 61;
         case 4 -> 37;
         case 5 -> 63;
         case 6 -> 57;
         case 7 -> 24;
         case 8 -> 49;
         case 9 -> 45;
         case 10 -> 39;
         case 11 -> 31;
         case 12 -> 2;
         case 13 -> 7;
         case 14 -> 33;
         case 15 -> 53;
         case 16 -> 22;
         case 17 -> 54;
         case 18 -> 50;
         case 19 -> 46;
         case 20 -> 11;
         case 21 -> 21;
         case 22 -> 12;
         case 23 -> 42;
         case 24 -> 34;
         case 25 -> 29;
         case 26 -> 32;
         case 27 -> 44;
         case 28 -> 52;
         case 29 -> 17;
         case 30 -> 13;
         case 31 -> 18;
         case 32 -> 47;
         case 33 -> 60;
         case 34 -> 40;
         case 35 -> 8;
         case 36 -> 1;
         case 37 -> 43;
         case 38 -> 36;
         case 39 -> 20;
         case 40 -> 25;
         case 41 -> 56;
         case 42 -> 4;
         case 43 -> 48;
         case 44 -> 41;
         case 45 -> 59;
         case 46 -> 14;
         case 47 -> 5;
         case 48 -> 23;
         case 49 -> 10;
         case 50 -> 3;
         case 51 -> 27;
         case 52 -> 15;
         case 53 -> 19;
         case 54 -> 35;
         case 55 -> 9;
         case 56 -> 0;
         case 57 -> 30;
         case 58 -> 51;
         case 59 -> 58;
         case 60 -> 55;
         case 61 -> 38;
         case 62 -> 62;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      f[0] = "\f7YX";
      f[1] = "p\\j\n";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "~$<G";
      f[4] = ":\u001cPm";
      f[5] = "o~(\u000e";
      f[6] = "m2zx";
      f[7] = "\"\u000f\u001b'";
      f[8] = "yRe$";
      f[9] = "3\u001fyme\u00038\u0010h\"\u0002\u0001=\u001bwC>\u001b\u0016\u0018Mc>\u0001=\rJt(\n)\nfc%";
      f[10] = "O\u001d|V";
      f[11] = "\u000b^\u00165";
      f[12] = "sd9\u0005";
      f[13] = "WxW3\b\u0007\\wF|i\tW|B&";
      f[14] = "%e^47\t &\u0005=\u00074\u001ak\u000f\"v\u0010 `N\"6";
      f[15] = "^\u007f\u0005r7}\t|E2OG\u0015\u001a\u0005{weYaCc&\"";
      f[16] = "Lu\u0012,(W\u0014n\u001d\u0015a8\u001c9_+uYF\u007f\u001c+\u0019\u0001CyA~x]IuH\u0015#\u0003E\u007fH$b\u0001\u00198\"";
      f[17] = "Z.p#\u001d\u0015_m+*-6e !5\\\f_+`5\u001c";
      f[18] = "ACi07\u007f\u0016@)pOE\u000b&i9wgF]/!& ";
      f[19] = "=H$<Q38\u000b\u007f5a\u0010}v~`\u0010!xLu!\u0010a";
      f[20] = "\u0007\"3=;V\u0002ah4\u000bM8,b+zO\u0002'#+:";
      f[21] = "@r0'_\u0018\u0017qpg'\"\u001a\u00170.\u001f\u0000Glv6NG";
      f[22] = "\u00146^q\tO\u0017#\u001d/s1.s[6N\b\u0013pNu\u0010";
      f[23] = "MFI\u001fk,\u0015]F&&C\u001d\n\u0004\u00186\"GLG\u0018Z";
      f[24] = "\u0004Unl7xSV.,OB}0new`\u0003K(}&'";
      f[25] = "O\u0007\u000226|\u0018\u0004BrNF\nb\u0002;vdH\u0019D#'#";
      f[26] = "d\u001e>\b7.3\u001d~HO\u0014\u0005{>\u0001w6c\u0000x\u0019&q";
      f[27] = "*$\u001fRR\n/gD[b.\u0015&\r\r\u0019Un`\u0015\\^";
      f[28] = "$h$Y\u0006e|s+`Y\nt$i^[k.b*^73+dw\u000bVo!h~`\u0007m(ts\u001dI1\"\u007f\u0014";
      f[29] = "~\u001a\u001ck4r}\u000f_5N6D_\u0019,s5y\\\fo-";
      f[30] = "\u0013v\f\u001e9\u0014\u00165W\u0017\t\u000e,x]\bx\r\u0016s\u001c\b8";
      f[31] = "O\u0012\u0003&8*\u0017\t\f\u001f`E\u001b^\\#l/Y\\\u000fv\tx\u0018\u000f\u000fzc:\u001a\\Z\u001f";
      f[32] = "\u0002>-}\u001d\u001cZ%\"DMsR*c'G\u0012\u000e o.,M\u0015/-\u007fC\u0016\u0006tfD";
      f[33] = "z9bM3\u0014-:\"\rK.9\\n\u0007:\u0006;feF:F";
      f[34] = "\u0019\u0013f\u0005%o\u001cP=\f\u0015c&\u001d7\u0013dv\u001c\u0016v\u0013$";
      f[35] = "\n\b\r&c\u0018\u000fKV/S*5\u0006\\0\"\u0001\u000f\r\u001d0b";
      f[36] = "K]F\u0006\u0018\u001dN\u001e\u001d\u000f(\u001ftS\u0017\u0010Y\u0004NXV\u0010\u0019";
      f[37] = "RT\u007fJ&VW[rT@\\\u00137~HxMSL8P)\n";
      f[38] = "M~\bf$ \u0015e\u0007_JO\u001djF<~.A`J5\u0015qZo\bdz*I4C_";
      f[39] = "5\u0015NWr\u000fb\u0016\u000e\u0017\n5kpN^2\u00172\u000b\bFcP";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, Zh.class.getClassLoader());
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
            var12 = f(966798644062487L, 0L);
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
            var23 = f(966798644062487L, 0L);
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
            var23 = f(966798644062487L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 207 && var8 != 'T' && var8 != 'p' && var8 != 'X') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 197) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 236) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 207) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'T') {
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
         throw new RuntimeException("a/Zh" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
