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

public class ky extends Z2<qi> {
   public static final ky r;
   private static final long a = odd.XV(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[36];
   private static final String[] g = new String[36];

   private ky(int var1, char var2, char var3) {
      long var4 = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      super(
         new C7(
            a<"o">(31433, 2263820813978724234L ^ var4),
            List.of(
               new rr(a<"o">(32552, 3794991355164746346L ^ var4), new lR(b<"Ä">(36065326034961315L, var4), null, false), false),
               new rr(a<"o">(19365, 3827549712857257709L ^ var4), new lR(b<"Ä">(37060731137444796L, var4), null, false), false)
            ),
            List.of(
               new Bn(a<"o">(20852, 4677694684819409969L ^ var4), null),
               new Bn(a<"o">(15273, 9054839052699412200L ^ var4), null),
               new Bn(a<"o">(17287, 4504117396435558089L ^ var4), null),
               new Bn(a<"o">(10091, 2794087342101051940L ^ var4), null),
               new Bn(a<"o">(10238, 6071977820179610295L ^ var4), null),
               new Bn(a<"o">(25696, 1906064016664328480L ^ var4), null),
               new Bn(a<"o">(4301, 5616607774747495808L ^ var4), null),
               new Bn(a<"o">(16177, 562825556167565946L ^ var4), null),
               new Bn(a<"o">(2652, 4031790894755223312L ^ var4), new lR(b<"Ä">(40514573369432656L, var4), a<"o">(9159, 638128861649649293L ^ var4), false))
            )
         ),
         qi.class
      );
   }

   @Override
   public List<_A<?>> d() {
      long var1 = a ^ 137550518052595L;
      return List.of(b<"Ä">(8628216059773414175L, var1));
   }

   public My h(qi var1, int var2) {
      long var3 = a ^ 61689758520552L;

      try {
         switch (var2) {
            case 0:
               return b<"p">(var1, -8815948394779665111L, var3);
            case 1:
               return b<"p">(var1, -8814717674457955061L, var3);
            default:
               throw b<"b">(this, var2, -8814825743780839056L, var3);
         }
      } catch (Pl var5) {
         throw b<"A">(var5, -8816301199729285227L, var3);
      }
   }

   public f3 V(qi var1, int var2) {
      long var3 = a ^ 104747303388085L;

      try {
         switch (var2) {
            case 0:
               return b<"p">(var1, 5979341087312074462L, var3);
            case 1:
               return b<"p">(var1, 5978994832920888635L, var3);
            case 2:
               return b<"p">(var1, 5980094372414674538L, var3);
            case 3:
               return b<"p">(var1, 5978927568312496846L, var3);
            case 4:
               return b<"p">(var1, 5978752504337518515L, var3);
            case 5:
               return b<"p">(var1, 5979060244819829123L, var3);
            case 6:
               return b<"p">(var1, 5979402735821261287L, var3);
            case 7:
               return b<"p">(var1, 5978552829243393804L, var3);
            case 8:
               return b<"p">(var1, 5978064008263822820L, var3);
            default:
               throw b<"b">(this, var2, 5978639447543634900L, var3);
         }
      } catch (Pl var5) {
         throw b<"A">(var5, 5979464851702083784L, var3);
      }
   }

   public qi q() {
      return new qi();
   }

   static {
      long var9 = a ^ 126191571259333L;
      long var10001 = var9 ^ 12890459361090L;
      int var11 = (int)((var9 ^ 12890459361090L) >>> 32);
      int var12 = (int)((var9 ^ 12890459361090L) << 32 >>> 48);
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
      String[] var7 = new String[13];
      int var5 = 0;
      String var4 = "-\u000fe¨ÿ\u0013\u00ad£Q-ÖÔæPC×Ò\u008b3S\u0012°ôü%7Ö9c\u000b©T ¢\u0095_]æºIÙ\u0005Í÷-µqþGbk¸1R4¦q/ÛØ\u0087c\u0001ý3\u0010\u00009o\u0015\u0018e\u0018<×\u008dRwfÁùç\u0010ä\u001a3p7\u0090îÍñÐ»LJò½Å\u0018äçÙ\u0005,\u001e\u00846\u0003YPD!Õó\u0017uc6P ô\u001f\u0096\u0010w§GÝ\u00854\u0081¯n+\u001c\u0015\u0088óí¼ Ð,\u000e¢u\u0007\u008f\u009c2\u009f¼\u0002(æø\u0099%P\u0010#tQQX=\u0093^\u000e?Y\u0095\u0096 ß\u009e\u00ad-r¬(»( \u0011âÊ¯¾7ÏòOhó´\u0089Q%\u009b,¾Äj\u000bÃ\u0018\u0092\u0017\u0097¥Ê\u0093ÓH³\u0089[\u0085\u001b\u0016\n\u001bM¹¯¨zY\u007f\n\u0018ïÛÖ·\u0095pKÍ½ä\u001d\u008a\u0003¼[2Æ½\u008d7\\\u00ad\u00adV\u0018\u001e\u007fhÆ\\«×*ðB\u00adð(21Ér\u0088Ú#¶õ\u008cI";
      int var6 = "-\u000fe¨ÿ\u0013\u00ad£Q-ÖÔæPC×Ò\u008b3S\u0012°ôü%7Ö9c\u000b©T ¢\u0095_]æºIÙ\u0005Í÷-µqþGbk¸1R4¦q/ÛØ\u0087c\u0001ý3\u0010\u00009o\u0015\u0018e\u0018<×\u008dRwfÁùç\u0010ä\u001a3p7\u0090îÍñÐ»LJò½Å\u0018äçÙ\u0005,\u001e\u00846\u0003YPD!Õó\u0017uc6P ô\u001f\u0096\u0010w§GÝ\u00854\u0081¯n+\u001c\u0015\u0088óí¼ Ð,\u000e¢u\u0007\u008f\u009c2\u009f¼\u0002(æø\u0099%P\u0010#tQQX=\u0093^\u000e?Y\u0095\u0096 ß\u009e\u00ad-r¬(»( \u0011âÊ¯¾7ÏòOhó´\u0089Q%\u009b,¾Äj\u000bÃ\u0018\u0092\u0017\u0097¥Ê\u0093ÓH³\u0089[\u0085\u001b\u0016\n\u001bM¹¯¨zY\u007f\n\u0018ïÛÖ·\u0095pKÍ½ä\u001d\u008a\u0003¼[2Æ½\u008d7\\\u00ad\u00adV\u0018\u001e\u007fhÆ\\«×*ðB\u00adð(21Ér\u0088Ú#¶õ\u008cI"
         .length();
      char var3 = ' ';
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
                     r = new ky(var11, (char)var12, (char)var13);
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

                  var4 = "Gb\u0088\u001bÒäÀ'5\"_ÀWJ^\u0003\u0010ú¬üFø(i\u008c»\rD\u0017\u001cô\u0018·";
                  var6 = "Gb\u0088\u001bÒäÀ'5\"_ÀWJ^\u0003\u0010ú¬üFø(i\u008c»\rD\u0017\u001cô\u0018·".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 7630;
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
         throw new RuntimeException("a/ky", var11);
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
         throw new RuntimeException("a/ky" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 30;
         case 1 -> 21;
         case 2 -> 37;
         case 3 -> 59;
         case 4 -> 60;
         case 5 -> 61;
         case 6 -> 52;
         case 7 -> 49;
         case 8 -> 18;
         case 9 -> 2;
         case 10 -> 26;
         case 11 -> 9;
         case 12 -> 12;
         case 13 -> 17;
         case 14 -> 51;
         case 15 -> 62;
         case 16 -> 20;
         case 17 -> 36;
         case 18 -> 14;
         case 19 -> 11;
         case 20 -> 43;
         case 21 -> 42;
         case 22 -> 48;
         case 23 -> 6;
         case 24 -> 38;
         case 25 -> 10;
         case 26 -> 63;
         case 27 -> 32;
         case 28 -> 19;
         case 29 -> 16;
         case 30 -> 13;
         case 31 -> 53;
         case 32 -> 8;
         case 33 -> 31;
         case 34 -> 22;
         case 35 -> 41;
         case 36 -> 25;
         case 37 -> 23;
         case 38 -> 4;
         case 39 -> 7;
         case 40 -> 35;
         case 41 -> 40;
         case 42 -> 47;
         case 43 -> 50;
         case 44 -> 57;
         case 45 -> 3;
         case 46 -> 28;
         case 47 -> 34;
         case 48 -> 55;
         case 49 -> 33;
         case 50 -> 56;
         case 51 -> 44;
         case 52 -> 45;
         case 53 -> 24;
         case 54 -> 5;
         case 55 -> 29;
         case 56 -> 46;
         case 57 -> 15;
         case 58 -> 54;
         case 59 -> 0;
         case 60 -> 58;
         case 61 -> 39;
         case 62 -> 1;
         default -> 27;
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
      f[0] = "j\u00032D";
      f[1] = ";\u001c`>";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "\u001awuy";
      f[4] = "\u0019@Y^";
      f[5] = "^\u0013]T";
      f[6] = "\u001e\u001cF\u0014";
      f[7] = "\u0005\u0006-O";
      f[8] = "}|)M\u0018evs8\u0002\u007fgsx'cC}X{\u001dCCgsn\u001aTUlgi6CX";
      f[9] = ";6@ ";
      f[10] = "EZ5z";
      f[11] = "hPC\u0018";
      f[12] = "\u007f&*\u0010";
      f[13] = "5yUs";
      f[14] = "\n6[!`N\u00019Jn\u0001@\n2N4";
      f[15] = "*{8{kgub9>\u0000E\u00117#o8w w)am";
      f[16] = "_\u0018\u001ea_q\u0016B\u0004\u001bQJV\u0014E!W-VC\u0017`1s\u000bB\u0006dP{\u0005\u0007\u0005\u001b\u000e7\f\u0002\u0016zVwSD|";
      f[17] = "\u0005:p1J\u0012\u0005m\"p,0FQyl@\u000fLl&t\u001d\u0018";
      f[18] = "ZHt0\u0011~\u0005Quuz{a\u0004o$BnPDe*\u0017";
      f[19] = "f\tUE\u0005=gVM^a\u007fY\u0006\u001bF\u001cbb\u0007D^\u0007";
      f[20] = "\u0002'*Uw0K}0/p\u000b\u000f)qN|k\u000e=.R\u00196[y)Jy7O&5/";
      f[21] = "Y(=L@r\u00061<\t+Nbd&X\u0013bS$,VF";
      f[22] = "1YK\u0011\u001blx\u0003Qk+W8U\u0010Q\u001308\u0002B\u0010une\u0003S\u0014\u0014fkFPkO<?L\u0012UOkdW)";
      f[23] = "\u001c7 X.\u007f\u00179,X\u0014o'<a\u0012/8Z7o\u001e/";
      f[24] = "\u007f\u0018,\t1\\6B6s>gv\u001bs\t \u0006~\u00156\n_Z+\u0019%\r>\u001d7Eps";
      f[25] = "\u001b\u000fq \u0015ID\u0016pe~u_\u007f0<\u0010\rLNp6\u001eX";
      f[26] = "uYNIt^*@O\f\u001fZN\u0015U]'N\u007fU_Sr";
      f[27] = "76\u0012x\u001a\u0018~l\b\u0002\r#>:I8\u0012D>m\u001byt";
      f[28] = "\u0011\"E8AfN;D}*u*n^,\u0012v\u001b.T\"G";
      f[29] = "o\u0019Z.:GnFB5^\u0013P\u0016\u0014-#\u0018k\u0017K58";
      f[30] = "d\f\f\\3\u0013;\u0015\r\u0019X>_@\u0017H`\u0003n\u0000\u001dF5";
      f[31] = "U\r\u0005\u007f\u001bz\n\u0014\u0004:pgnA\u001ekHj_\u0001\u0014e\u001d";
      f[32] = "\u0012\u000b\u0003$\u001ca\u0012\\QezCq`\u0004}\u0019}S\u000bGe\u0007w";
      f[33] = "V\u0017C\u00112-\u001fMYk\u0003\u0016_\u0014\u001c\u0011#wW\u001aY\u0012\\+\u0002\u0016J\u0015=l\u001eJ\u001fk";
      f[34] = "\btBWrs\t+ZL\u0016\u00027{\fTk,\fzSLp";
      f[35] = "V{}Y\u001fW\tb|\u001ctlm:;J\u000f\u001b\u0007l}S\u0018";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, ky.class.getClassLoader());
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
            var12 = f(1020482788325573L, 0L);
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
            var23 = f(1020482788325573L, 0L);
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
            var23 = f(1020482788325573L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'p' && var8 != 164 && var8 != 196 && var8 != 'f') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'b') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'A') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'p') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 164) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 196) {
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
         throw new RuntimeException("a/ky" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
