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

public class kq extends Z2<qL> {
   public static final kq v;
   private static final long a = odd.xV(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[38];
   private static final String[] g = new String[38];

   private kq(long var1, int var3) {
      long var4 = (var1 << 32 | (long)var3 << 32 >>> 32) ^ a;
      super(
         new C7(
            a<"x">(7940, 6325020818071416412L ^ var4),
            List.of(
               new rr(a<"x">(2090, 8418862877051746666L ^ var4), new lR(b<"U">(7399433911296194309L, var4), null, false), false),
               new rr(a<"x">(22844, 1856655628490352765L ^ var4), new lR(b<"U">(7399433911296194309L, var4), null, false), false),
               new rr(a<"x">(15285, 1668937761918569211L ^ var4), new lR(b<"U">(7399433911296194309L, var4), null, false), false),
               new rr(a<"x">(24399, 351001810584219146L ^ var4), new lR(b<"U">(7399433911296194309L, var4), null, false), false),
               new rr(a<"x">(5689, 2731892106030770034L ^ var4), new lR(b<"U">(7400059766827304024L, var4), null, false), false),
               new rr(a<"x">(29768, 6151129379800745226L ^ var4), new lR(b<"U">(7399433911296194309L, var4), null, false), false)
            ),
            List.of(
               new Bn(a<"x">(8895, 4117622377432503286L ^ var4), new lR(b<"U">(7399433911296194309L, var4), null, false)),
               new Bn(a<"x">(18107, 7694722300228089847L ^ var4), new lR(b<"U">(7399433911296194309L, var4), null, false)),
               new Bn(a<"x">(13767, 2199837849816188032L ^ var4), null),
               new Bn(a<"x">(27693, 8766892408844787051L ^ var4), null),
               new Bn(a<"x">(21596, 7726825753624618259L ^ var4), null),
               new Bn(a<"x">(29029, 2140710326957834280L ^ var4), null),
               new Bn(a<"x">(18705, 246447692940359771L ^ var4), null),
               new Bn(a<"x">(30731, 8378996376327424335L ^ var4), null),
               new Bn(a<"x">(25012, 2525324823304769788L ^ var4), null),
               new Bn(a<"x">(5544, 254503548583732459L ^ var4), null)
            )
         ),
         qL.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My w(qL var1, int var2) {
      long var3 = a ^ 75237178860526L;

      try {
         switch (var2) {
            case 0:
               return b<"h">(var1, 163282256394435052L, var3);
            case 1:
               return b<"h">(var1, 165050695281114194L, var3);
            case 2:
               return b<"h">(var1, 163760898790504584L, var3);
            case 3:
               return b<"h">(var1, 164117958697240363L, var3);
            case 4:
               return b<"h">(var1, 164986779193573166L, var3);
            case 5:
               return b<"h">(var1, 165345381186472530L, var3);
            default:
               throw b<"ö">(this, var2, 164053443729975221L, var3);
         }
      } catch (Pl var5) {
         throw b<"O">(var5, 163622135447106039L, var3);
      }
   }

   public f3 p(qL var1, int var2) {
      long var3 = a ^ 119629634836624L;

      try {
         switch (var2) {
            case 0:
               return b<"h">(var1, 8733898929140409954L, var3);
            case 1:
               return b<"h">(var1, 8735427188496673788L, var3);
            case 2:
               return b<"h">(var1, 8736630702262854653L, var3);
            case 3:
               return b<"h">(var1, 8735514169206757883L, var3);
            case 4:
               return b<"h">(var1, 8736696851314760346L, var3);
            case 5:
               return b<"h">(var1, 8734904453971271263L, var3);
            case 6:
               return b<"h">(var1, 8734772817966667811L, var3);
            case 7:
               return b<"h">(var1, 8735756919222875929L, var3);
            case 8:
               return b<"h">(var1, 8735218092058326871L, var3);
            case 9:
               return b<"h">(var1, 8734841572629901792L, var3);
            default:
               throw b<"ö">(this, var2, 8735265173226166436L, var3);
         }
      } catch (Pl var5) {
         throw b<"O">(var5, 8735687880200243849L, var3);
      }
   }

   public qL p() {
      return new qL();
   }

   static {
      long var9 = a ^ 90791114501104L;
      long var11 = (var9 ^ 26388955499846L) >>> 32;
      int var13 = (int)((var9 ^ 26388955499846L) << 32 >>> 32);
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[17];
      int var5 = 0;
      String var4 = "«¿y\b\u0095M¡P+\u009b|·(MµlÌ§úFt\u000eN± .ú\u0007\u008c¨Ó/¾\u00043F\u009aô\u0014\u0080x\u001c Ë\u001e.\t7\u0080\u0003ÌYÓÖõ·\u0013 É{Hïò\u0090ZJ§\u0080ÂN=\u0015]!è}RÆ\u0093í\u001e>JN\u0093©Uërz\u0018\u001b\u0004ñ}FÇFy=ì3ìo¤Û³ÑwªD\u0093\u009a\u001e\t \rù\u009c º)mÕ\u009b\u008e\u0083^×\u009dòz:Çü®û¸úüVÃ\u0012 Ý\\®½ \u009e[ÕøuJ\\+ö,E\u0017\u0015û{pT6LÖ_\u009f°ë\u00040%{O÷ \u009a\u0010P÷T\u0089Þë±õÆúéø«Ú'-\u0018ë`\u0088¬§\u001aÐ0u^`8\u00adá^\u0012,(\u0084\u009aaÚ§ª\u0010\u009cNfêÖ\u001eâ\u0001b3Ï ÿ{wð\u0010\u0011ØÃ¹\u009fAû\u0005õFÊ¬Âã\\í\u0010<¬\u007f4²\u0093¬\u001e\u00adûH¢\u00800\u001cH\u0010\u001cÖ®k\u0001?®2WzJ\u0083\u001a/>b \u0090ðèÚ\u0006xVÎT´\u007f¶cKµ\u0010é~±dN«¥ð×Rì¶Ö\u0089YD\u0010¥\u001b\u001f¼Öö¾Êl\u009bìð$;NÚ Þ\u008cÔlÂlß\u0096\u008c¦\u0001Û}*%O:PE½\u009b¦:\u000b\tÅ\u0017~«ì'\u000e";
      int var6 = "«¿y\b\u0095M¡P+\u009b|·(MµlÌ§úFt\u000eN± .ú\u0007\u008c¨Ó/¾\u00043F\u009aô\u0014\u0080x\u001c Ë\u001e.\t7\u0080\u0003ÌYÓÖõ·\u0013 É{Hïò\u0090ZJ§\u0080ÂN=\u0015]!è}RÆ\u0093í\u001e>JN\u0093©Uërz\u0018\u001b\u0004ñ}FÇFy=ì3ìo¤Û³ÑwªD\u0093\u009a\u001e\t \rù\u009c º)mÕ\u009b\u008e\u0083^×\u009dòz:Çü®û¸úüVÃ\u0012 Ý\\®½ \u009e[ÕøuJ\\+ö,E\u0017\u0015û{pT6LÖ_\u009f°ë\u00040%{O÷ \u009a\u0010P÷T\u0089Þë±õÆúéø«Ú'-\u0018ë`\u0088¬§\u001aÐ0u^`8\u00adá^\u0012,(\u0084\u009aaÚ§ª\u0010\u009cNfêÖ\u001eâ\u0001b3Ï ÿ{wð\u0010\u0011ØÃ¹\u009fAû\u0005õFÊ¬Âã\\í\u0010<¬\u007f4²\u0093¬\u001e\u00adûH¢\u00800\u001cH\u0010\u001cÖ®k\u0001?®2WzJ\u0083\u001a/>b \u0090ðèÚ\u0006xVÎT´\u007f¶cKµ\u0010é~±dN«¥ð×Rì¶Ö\u0089YD\u0010¥\u001b\u001f¼Öö¾Êl\u009bìð$;NÚ Þ\u008cÔlÂlß\u0096\u008c¦\u0001Û}*%O:PE½\u009b¦:\u000b\tÅ\u0017~«ì'\u000e"
         .length();
      char var3 = 24;
      int var15 = -1;

      label27:
      while (true) {
         String var16 = var4.substring(++var15, var15 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var16.getBytes("ISO-8859-1"));
            String var22 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var22;
                  if ((var15 += var3) >= var6) {
                     c = var7;
                     d = new ConcurrentHashMap();
                     v = new kq(var11, var13);
                     return;
                  }

                  var3 = var4.charAt(var15);
                  break;
               default:
                  var7[var5++] = var22;
                  if ((var15 += var3) < var6) {
                     var3 = var4.charAt(var15);
                     continue label27;
                  }

                  var4 = "¶\u0007J\u0003£Úä\u009b\u0015{<\u000f³\u009fØ¬\u0018·:\u0089áÏ7f\u0013ÕÚ\u0015=ßV¼'Ã\u001c¦&\nî\u0080á";
                  var6 = "¶\u0007J\u0003£Úä\u009b\u0015{<\u000f³\u009fØ¬\u0018·:\u0089áÏ7f\u0013ÕÚ\u0015=ßV¼'Ã\u001c¦&\nî\u0080á".length();
                  var3 = 16;
                  var15 = -1;
            }

            var16 = var4.substring(++var15, var15 + var3);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 6142;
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
         throw new RuntimeException("a/kq", var11);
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
         throw new RuntimeException("a/kq" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 5;
         case 1 -> 40;
         case 2 -> 30;
         case 3 -> 21;
         case 4 -> 44;
         case 5 -> 58;
         case 6 -> 15;
         case 7 -> 53;
         case 8 -> 8;
         case 9 -> 46;
         case 10 -> 29;
         case 11 -> 18;
         case 12 -> 13;
         case 13 -> 54;
         case 14 -> 48;
         case 15 -> 33;
         case 16 -> 39;
         case 17 -> 45;
         case 18 -> 3;
         case 19 -> 9;
         case 20 -> 17;
         case 21 -> 28;
         case 22 -> 31;
         case 23 -> 42;
         case 24 -> 0;
         case 25 -> 10;
         case 26 -> 47;
         case 27 -> 11;
         case 28 -> 60;
         case 29 -> 32;
         case 30 -> 1;
         case 31 -> 25;
         case 32 -> 7;
         case 33 -> 41;
         case 34 -> 2;
         case 35 -> 4;
         case 36 -> 55;
         case 37 -> 34;
         case 38 -> 16;
         case 39 -> 19;
         case 40 -> 35;
         case 41 -> 52;
         case 42 -> 57;
         case 43 -> 56;
         case 44 -> 50;
         case 45 -> 51;
         case 46 -> 37;
         case 47 -> 24;
         case 48 -> 22;
         case 49 -> 63;
         case 50 -> 27;
         case 51 -> 6;
         case 52 -> 38;
         case 53 -> 59;
         case 54 -> 14;
         case 55 -> 49;
         case 56 -> 36;
         case 57 -> 23;
         case 58 -> 43;
         case 59 -> 12;
         case 60 -> 20;
         case 61 -> 61;
         case 62 -> 26;
         default -> 62;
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
      f[0] = "[4QN";
      f[1] = "etMj";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "3,\u0001E";
      f[4] = "E\u0001_\u001e";
      f[5] = "X6N\n";
      f[6] = "\u0012\\OhA\u001a\u0019S^'&\u0018\u001cXAF\u001a\u00027[{f\u001a\u0018\u001cN|q\f\u0013\bIPf\u0001";
      f[7] = "7(F8";
      f[8] = "o1?{";
      f[9] = "^m\u0003 ";
      f[10] = "M\u00130\u0015";
      f[11] = "B~4`";
      f[12] = "[V9\u0014";
      f[13] = "qEJe5(zJ[*T&qA_p";
      f[14] = "$%h^\u0016a anQ*T\u001f /ZVsxuiZR";
      f[15] = "HbYlCaL&_c\u007fssg\u001eh\u0003s\u00142Xh\u0007";
      f[16] = "\u0007K3;:\u0010^K.>H\u00189\t?!\"\u0013HP?<'";
      f[17] = "xe;\u001es\u000e:39\u000e\u00014xTb\n}\u0005p)9\\h\u001f";
      f[18] = "rz9QxW=z*7fmz=9\u0006k\u0010 4z\u000f\u0007Q u&\bj\r95&7";
      f[19] = "Tw\u0011\u000263P3\u0017\r\n\u0018orV\u0006v!\b'\u0010\u0006r";
      f[20] = "\u001a\u0017[IWL\u001eS]Fkg^.\u001dKP[XIH\rP_";
      f[21] = "e`!0\fwa$'?0d^ef4Le90 4H";
      f[22] = "aCJoDl.CY\tdVi\u0004J8W+3\r\t1;j3LU6V6*\fU\t";
      f[23] = "{\t4<)R\u007fM23\u0015V@\fs8i@'Y58m";
      f[24] = "\u00022\u0018\bN4M2\u000bnX\u000e\u000elR\b]4O6S\u001013R=\u0004\u0002\u000br\b<\u001cn";
      f[25] = "{{\u0016!~m\"{\u000b$\fsE9\u001a;fn4`\u001a&c";
      f[26] = ">kxY(A|=zIZ{eZ!M&J6'z\u001b3P";
      f[27] = "\u0003cf\u001b1n\u0007'`\u0014\rT8f!\u001fq|_3g\u001fu";
      f[28] = "%J{+\u000fxg\u001cy;}Bx{  \u0017v \u0002d#\u000f}";
      f[29] = "!*\u0003xA\u001ac|\u0001h3 &\u001bZlO\u0011)f\u0001:Z\u000b";
      f[30] = "L\u000f\u001c\u001a,~HK\u001a\u0015\u0010tw\n[\u001ell\u0010_\u001d\u001eh";
      f[31] = "de_v\u007f\u0012+eL\u0010\u007f(lkCjrI.=Az\u0000\u0011- \u0014|}K$c\u001d\u00100L64\u001aua\u0017$4%";
      f[32] = "\u0019+M~\u0012\u0000[}On`:R\u001a\u0014j\u001c\u000b\u0011gO<\t\u0011";
      f[33] = "6/\u000f<A5ty\r,3\u000fB\u001eT7Y;3g\u00104A0";
      f[34] = "D\u0006^U\u0018G\u000b\u0006M3\u001f}L\bBI\u0015\u001c\u000e^@Yg";
      f[35] = "n\u001b\u0014QV[!\u001b\u00077Qaf\u0015\bM[\u0000$C\n])X'^_[T\u0002.\u001dV7\u0013Q<[\u0004\nG_/[n";
      f[36] = "\u0003d\u0000=$\u001aA2\u0002-V VUY)*\u0011\u000b(\u0002\u007f?\u000b";
      f[37] = "8ew9E\u0007<!q6y+\u0003csl\u001b\u00113gsv\u0017";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, kq.class.getClassLoader());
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
            var12 = f(947971974472430L, 0L);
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
            var23 = f(947971974472430L, 0L);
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
            var23 = f(947971974472430L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'h' && var8 != 'p' && var8 != 'U' && var8 != 198) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 246) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'O') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'h') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'p') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'U') {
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
         throw new RuntimeException("a/kq" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
