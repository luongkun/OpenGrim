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

public class kv extends Z2<qh> {
   public static final kv t;
   private static final long a = odd.oV(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[36];
   private static final String[] g = new String[36];

   private kv(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"q">(12466, 3799659151693048574L ^ var1),
            List.of(
               new rr(a<"q">(25274, 1914176626636241141L ^ var1), new lR(b<"ç">(-2063149567544147076L, var1), null, false), false),
               new rr(a<"q">(4308, 8539957894151457437L ^ var1), new lR(b<"ç">(-2063344557728054664L, var1), null, false), false),
               new rr(a<"q">(2199, 1677447023679361746L ^ var1), new lR(b<"ç">(-2063344557728054664L, var1), null, false), false),
               new rr(a<"q">(22596, 275738951277150726L ^ var1), new lR(b<"ç">(-2062679252262285384L, var1), null, false), false),
               new rr(a<"q">(251, 2949470150333225649L ^ var1), new lR(b<"ç">(-2063149567544147076L, var1), null, false), false)
            ),
            List.of(
               new Bn(a<"q">(28813, 402127598701521610L ^ var1), null),
               new Bn(a<"q">(25730, 2133934699864014540L ^ var1), null),
               new Bn(a<"q">(26891, 6204229927389901638L ^ var1), null),
               new Bn(a<"q">(10528, 8580991484038312803L ^ var1), null),
               new Bn(a<"q">(17939, 4933253677491854427L ^ var1), null),
               new Bn(a<"q">(25492, 6326852455525104082L ^ var1), null),
               new Bn(a<"q">(15487, 8765135404410922555L ^ var1), null),
               new Bn(a<"q">(22557, 209904844307825238L ^ var1), null)
            )
         ),
         qh.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My O(qh var1, int var2) {
      long var3 = a ^ 134240880360270L;

      try {
         switch (var2) {
            case 0:
               return b<"ð">(var1, 7273499048583932365L, var3);
            case 1:
               return b<"ð">(var1, 7276999869013817944L, var3);
            case 2:
               return b<"ð">(var1, 7277248531562777460L, var3);
            case 3:
               return b<"ð">(var1, 7274286496723736764L, var3);
            case 4:
               return b<"ð">(var1, 7273832443754371251L, var3);
            default:
               throw b<"£">(this, var2, 7277095596612699053L, var3);
         }
      } catch (Pl var5) {
         throw b<"ñ">(var5, 7275279949606628277L, var3);
      }
   }

   public f3 U(qh var1, int var2) {
      long var3 = a ^ 75080792855800L;

      try {
         switch (var2) {
            case 0:
               return b<"ð">(var1, 5424402212731795500L, var3);
            case 1:
               return b<"ð">(var1, 5423626863190366879L, var3);
            case 2:
               return b<"ð">(var1, 5424323010913054974L, var3);
            case 3:
               return b<"ð">(var1, 5423883709038104304L, var3);
            case 4:
               return b<"ð">(var1, 5423743827485491898L, var3);
            case 5:
               return b<"ð">(var1, 5423579517426319749L, var3);
            case 6:
               return b<"ð">(var1, 5424126346347954933L, var3);
            case 7:
               return b<"ð">(var1, 5424288842236760689L, var3);
            default:
               throw b<"£">(this, var2, 5424047408994843449L, var3);
         }
      } catch (Pl var5) {
         throw b<"ñ">(var5, 5422548146034246659L, var3);
      }
   }

   public qh h() {
      return new qh();
   }

   static {
      long var9 = a ^ 27116948056275L;
      long var11 = var9 ^ 53429885701002L;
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
      String var4 = "=y§\u0091bÉÊ7øª¥\u0007´Slj Õ\u00ad\u001a\\\u009a\b\u00983\u0086lÊ\u0094ê_µ¨\u0012\b\u0081L#±B\u0000\u008eÿùC1Ãuä ò\u001e\u001cæ\r\u0002e<\u00adêän\u001fp40\"«c\u001d¦\u0095¯ïP\f<\u0011Âº©\u009e\u0010D\u00947ô\u001eµ¸ªÅ\u009aj}Á°ýø\u0010H¹Jit;IØù\u009c?.ÁÀ\u0098x\u00101qkµ\u008bsàó.\u0088ª&0\u0015S\u0010\u0010ájÕyòÜ³-\u008aj¨·\u0019\u001c\u0083y U^]®âiKle\b\u009b\u0014ÕÈ®8\u0083ÂtV9\u001að\u00adôâÂÖ\u0014$IÁ\u0010\u001fË\u0003×\u0092í[V\u0098\u0092Ê|£\u009dàé I\u0094)ÌöA|¯ÅõÒZ\u008b/À\u007ftV\u0082¯rzÐ-~h\u0084Í%\u008d\u0015L\u0018\u0093\u001b7\u0099QãìA\u0085cÍ]~jÙ\u0003\u009d$B#ÃÃ\u0003\u0090\u0018W¬\u0089\u0006\u0088~®\trp\u0012\u001bû¬[üèÍ³j\u000f\u0017ZÞ";
      int var6 = "=y§\u0091bÉÊ7øª¥\u0007´Slj Õ\u00ad\u001a\\\u009a\b\u00983\u0086lÊ\u0094ê_µ¨\u0012\b\u0081L#±B\u0000\u008eÿùC1Ãuä ò\u001e\u001cæ\r\u0002e<\u00adêän\u001fp40\"«c\u001d¦\u0095¯ïP\f<\u0011Âº©\u009e\u0010D\u00947ô\u001eµ¸ªÅ\u009aj}Á°ýø\u0010H¹Jit;IØù\u009c?.ÁÀ\u0098x\u00101qkµ\u008bsàó.\u0088ª&0\u0015S\u0010\u0010ájÕyòÜ³-\u008aj¨·\u0019\u001c\u0083y U^]®âiKle\b\u009b\u0014ÕÈ®8\u0083ÂtV9\u001að\u00adôâÂÖ\u0014$IÁ\u0010\u001fË\u0003×\u0092í[V\u0098\u0092Ê|£\u009dàé I\u0094)ÌöA|¯ÅõÒZ\u008b/À\u007ftV\u0082¯rzÐ-~h\u0084Í%\u008d\u0015L\u0018\u0093\u001b7\u0099QãìA\u0085cÍ]~jÙ\u0003\u009d$B#ÃÃ\u0003\u0090\u0018W¬\u0089\u0006\u0088~®\trp\u0012\u001bû¬[üèÍ³j\u000f\u0017ZÞ"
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
                     t = new kv(var11);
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

                  var4 = "bÊà §\u008fwæ±bÿ\u0087.ßP(\u000fÓº`uU%F5\u008fÉ\u009d\u0099g\u0092í\u0010\tj¿\u0012ÿ+\u0092'\u0087g\u009böHhk8";
                  var6 = "bÊà §\u008fwæ±bÿ\u0087.ßP(\u000fÓº`uU%F5\u008fÉ\u009d\u0099g\u0092í\u0010\tj¿\u0012ÿ+\u0092'\u0087g\u009böHhk8".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 14614;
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
         throw new RuntimeException("a/kv", var11);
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
         throw new RuntimeException("a/kv" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 0;
         case 1 -> 5;
         case 2 -> 30;
         case 3 -> 6;
         case 4 -> 8;
         case 5 -> 57;
         case 6 -> 16;
         case 7 -> 15;
         case 8 -> 21;
         case 9 -> 12;
         case 10 -> 20;
         case 11 -> 42;
         case 12 -> 49;
         case 13 -> 61;
         case 14 -> 53;
         case 15 -> 35;
         case 16 -> 4;
         case 17 -> 10;
         case 18 -> 48;
         case 19 -> 28;
         case 20 -> 13;
         case 21 -> 11;
         case 22 -> 27;
         case 23 -> 2;
         case 24 -> 58;
         case 25 -> 23;
         case 26 -> 50;
         case 27 -> 25;
         case 28 -> 40;
         case 29 -> 38;
         case 30 -> 3;
         case 31 -> 51;
         case 32 -> 41;
         case 33 -> 32;
         case 34 -> 43;
         case 35 -> 37;
         case 36 -> 34;
         case 37 -> 9;
         case 38 -> 18;
         case 39 -> 63;
         case 40 -> 14;
         case 41 -> 24;
         case 42 -> 46;
         case 43 -> 29;
         case 44 -> 56;
         case 45 -> 60;
         case 46 -> 17;
         case 47 -> 54;
         case 48 -> 55;
         case 49 -> 19;
         case 50 -> 59;
         case 51 -> 26;
         case 52 -> 31;
         case 53 -> 45;
         case 54 -> 62;
         case 55 -> 22;
         case 56 -> 47;
         case 57 -> 44;
         case 58 -> 1;
         case 59 -> 39;
         case 60 -> 52;
         case 61 -> 7;
         case 62 -> 33;
         default -> 36;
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
      f[0] = "l\u000fGt";
      f[1] = "r=v\u001b";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "\u0007\u0015m3";
      f[4] = "\nhf{";
      f[5] = "\u001bxo(";
      f[6] = "N& u";
      f[7] = "$\u0010\u001e&g{/\u001f\u000fi\u0000y*\u0014\u0010\b<c\u0001\u0017*(<y*\u0002-?*r>\u0005\u0001('";
      f[8] = "NUDx";
      f[9] = "iZ.]";
      f[10] = "\u0005W$\u000b";
      f[11] = "v7mV";
      f[12] = "_Z?V";
      f[13] = "\"lVuGk)cG:&e\"hC`";
      f[14] = "n\u0003Oj0Fn\f\rP\u0016#kGR6h\u0018;\u0010\b\"Q\u001a?AL\")C-L^PkZ9\u001c\n?oN<\u00112";
      f[15] = "\u001f[SumK\u001fT\u0011Oe.\u0018\u001eK2i\u0016X_P1\f\u0015\u0019AS*4UXZPO";
      f[16] = "\u001a9Z%\u001f\u001aG<_``x&<[gZ\u001eD~[%P";
      f[17] = "\u0007#\u00043,PZ&\u0001vS\u0015;&\u0005qiTYd\u00053c";
      f[18] = "}$:1Nq>!0.-uBa&/Uo?\"#%J";
      f[19] = "eyj\u0003Fv5.0\u0017\u007f\u000b$B4\\\u0004|\"\u007ft\u0014\u0006(";
      f[20] = "tg\u001b 9\u0007thY\u001a9bqu[d*\u001a(gVvX_!$\u0006jb\u0018& \u0004\u001a";
      f[21] = "xRH\bq\u001d%WMM\u000eaDWIJ4\u0019&\u0015I\b>";
      f[22] = "\u000b\u001c?#9\u0015[Ke7\u0000h]'a|{\u001fL\u001a!4yK";
      f[23] = "J\n#\ny:\u0017\u000f&O\u0006F\t3s\u0018;<NQ1\u0018y6";
      f[24] = "z}\u001f\"zG'x\u001ag\u0005\u0003Fx\u001e`?C$:\u001e\"5";
      f[25] = "\\+aw_\f\f|;cfq(\u0010?u\u001cK\u0006+qq^W";
      f[26] = ":\u0010NE\u0011:g\u0015K\u0000ni\u0006\u0015O\u0007T>dWOE^";
      f[27] = "_\u00138\u0003T2\u001c\u00162\u001c7 `V$\u001dO,\u001d\u0015!\u0017P";
      f[28] = "5\u0002,0Shv\u0007&/0V\nG0.Hvw\u00045$W";
      f[29] = "x\u001f^\u000f,8%\u001a[JSUD\u001a_Mi<&X_\u000fc";
      f[30] = "z\u007fmEf~'zh\u0000\u0019#Fzl\u0007#z$8lE)";
      f[31] = "tT38T;t[q\u0002U^q\u0010.d\fe!Gtp5";
      f[32] = "\bb+x\u0018*X5ql!W[Yt B-U#.oEr";
      f[33] = "\u001d\u001e\\>%;\u001d\u0011\u001e\u0004\u001b^\u0018\f\u001cz6&A\u001e\u0011hDcH]At~$OYC\u0004";
      f[34] = "\u0000|?(6\u0011\u0000s}\u0012\nt\u00058\"tnOUox`WMQ><`/\u0014C3.\u0012g\u0004\u0007h%whN^`B";
      f[35] = "y\u001eg&Sr$\u001bbc,\tE\u00185:\u0010*?Bz=O";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, kv.class.getClassLoader());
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
            var12 = f(966515401376032L, 0L);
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
            var23 = f(966515401376032L, 0L);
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
            var23 = f(966515401376032L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 240 && var8 != 221 && var8 != 231 && var8 != 'w') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 163) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 241) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 240) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 221) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 231) {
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
         throw new RuntimeException("a/kv" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
