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

public class Z7 extends Z2<ql> {
   public static final Z7 o;
   private static final long a = odd.wM(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[37];
   private static final String[] g = new String[37];

   private Z7(short var1, short var2, int var3) {
      long var4 = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ a;
      super(
         new C7(
            a<"a">(14661, 4287273929261646197L ^ var4),
            List.of(
               new rr(a<"a">(27774, 8928563664511095879L ^ var4), new lR(b<"É">(5811036363622056211L, var4), null, false), false),
               new rr(a<"a">(3054, 8302041040967119836L ^ var4), new lR(b<"É">(5811485237782251932L, var4), null, false), false),
               new rr(a<"a">(12216, 5777464842947139470L ^ var4), new lR(b<"É">(5810652743358770149L, var4), null, false), false),
               new rr(a<"a">(18853, 7197628921423524244L ^ var4), new lR(b<"É">(5811723592036002962L, var4), null, false), false)
            ),
            List.of(
               new Bn(a<"a">(28960, 841962687698258204L ^ var4), null),
               new Bn(a<"a">(5895, 687592754609303354L ^ var4), null),
               new Bn(a<"a">(6638, 5235597018802758109L ^ var4), null),
               new Bn(a<"a">(30610, 8520777976935337893L ^ var4), null),
               new Bn(a<"a">(13358, 5085569504206523419L ^ var4), null),
               new Bn(a<"a">(4200, 1037975860126459991L ^ var4), null),
               new Bn(a<"a">(13840, 4226328413761867310L ^ var4), null),
               new Bn(a<"a">(1502, 1728165682057952746L ^ var4), null)
            )
         ),
         ql.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My I(ql var1, int var2) {
      long var3 = a ^ 108398878414254L;

      try {
         switch (var2) {
            case 0:
               return b<"X">(var1, 8470378896286857008L, var3);
            case 1:
               return b<"X">(var1, 8470476714150453702L, var3);
            case 2:
               return b<"X">(var1, 8467304410706717245L, var3);
            case 3:
               return b<"X">(var1, 8470201144178307873L, var3);
            default:
               throw b<"q">(this, var2, 8466839869461756303L, var3);
         }
      } catch (Pl var5) {
         throw b<"ó">(var5, 8467124765063842613L, var3);
      }
   }

   public f3 Y(ql var1, int var2) {
      long var3 = a ^ 99221580793415L;

      try {
         switch (var2) {
            case 0:
               return b<"X">(var1, -1843676194685185149L, var3);
            case 1:
               return b<"X">(var1, -1844976277958336138L, var3);
            case 2:
               return b<"X">(var1, -1843923503038331825L, var3);
            case 3:
               return b<"X">(var1, -1843194683301674966L, var3);
            case 4:
               return b<"X">(var1, -1843279879196910869L, var3);
            case 5:
               return b<"X">(var1, -1843447770141243301L, var3);
            case 6:
               return b<"X">(var1, -1844074347231248029L, var3);
            case 7:
               return b<"X">(var1, -1843367143446520749L, var3);
            default:
               throw b<"q">(this, var2, -1843507875814652202L, var3);
         }
      } catch (Pl var5) {
         throw b<"ó">(var5, -1844085819435083556L, var3);
      }
   }

   public ql o() {
      return new ql();
   }

   static {
      long var9 = a ^ 58286791150424L;
      long var10001 = var9 ^ 81686131907576L;
      int var11 = (int)((var9 ^ 81686131907576L) >>> 48);
      int var12 = (int)((var9 ^ 81686131907576L) << 16 >>> 48);
      int var13 = (int)(var10001 << 32 >>> 32);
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
      String var4 = "ã§\u0096\u009co5_Û\u001f\u001a~P®ý¯\u0013\u008dQZ3ëÓ\u0083ò\u0012\u00923\u008c°oä±\u0010ð\u0086\u0099qÌ³QËK'ÿ\u0085\u0016`\u0005\u009d ÅUyGm\u0005úUâKå.\u0005V\u0093c}\u00adb()ûï\u009f\fö\u0080b%ìÁI\u0010h\u009bÂ3Ø¡7\u001eÝ,<,\u0002âÇ_\u0010´ÛÖ®ÄÒñ&ZM°Fã\u0090ë\u0097\u0018M~9Z<\u001f/pÔ\u0017\u009dõr@Edv[E\u0010¼L\u0002\u0096\u0018[\u0005.ÝV«è\u001aù¤ÚÃõ$\u008coü\u0084ï=%\nu÷\u0010]Ä\u00918n\u000feL¶P\u0088'û~\u008fÎ\u0018¨ °Ê\u0010òÛ\u0088}·\n\u009e\u0083³Ê\u008e¼°AõkTºT\u0010\u0085]\u007f\u0000±\u007f\u0017î1*1¦\u0002ÿÒ\u000f \u0094\u009d\u0082Gà$\u009d\u0084m\u0093a\u0007¬\u0016Ð&ÔtW\u0018û\u007f \u008a\u0096I>c4\u0097\u0017\u0088";
      int var6 = "ã§\u0096\u009co5_Û\u001f\u001a~P®ý¯\u0013\u008dQZ3ëÓ\u0083ò\u0012\u00923\u008c°oä±\u0010ð\u0086\u0099qÌ³QËK'ÿ\u0085\u0016`\u0005\u009d ÅUyGm\u0005úUâKå.\u0005V\u0093c}\u00adb()ûï\u009f\fö\u0080b%ìÁI\u0010h\u009bÂ3Ø¡7\u001eÝ,<,\u0002âÇ_\u0010´ÛÖ®ÄÒñ&ZM°Fã\u0090ë\u0097\u0018M~9Z<\u001f/pÔ\u0017\u009dõr@Edv[E\u0010¼L\u0002\u0096\u0018[\u0005.ÝV«è\u001aù¤ÚÃõ$\u008coü\u0084ï=%\nu÷\u0010]Ä\u00918n\u000feL¶P\u0088'û~\u008fÎ\u0018¨ °Ê\u0010òÛ\u0088}·\n\u009e\u0083³Ê\u008e¼°AõkTºT\u0010\u0085]\u007f\u0000±\u007f\u0017î1*1¦\u0002ÿÒ\u000f \u0094\u009d\u0082Gà$\u009d\u0084m\u0093a\u0007¬\u0016Ð&ÔtW\u0018û\u007f \u008a\u0096I>c4\u0097\u0017\u0088"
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
                     o = new Z7((short)var11, (short)var12, var13);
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

                  var4 = "%\u0015\u000f£+,ûÕ×>\u009b}\u001cÀpX\u0004çøoµ+@ÓVu\u0012#O¢\u009cÚ Ì\u0089ï8db\u0084¦\u001fï´ø¡ü\u0092,\týz¨9ªø$\bÉ-£i z¥";
                  var6 = "%\u0015\u000f£+,ûÕ×>\u009b}\u001cÀpX\u0004çøoµ+@ÓVu\u0012#O¢\u009cÚ Ì\u0089ï8db\u0084¦\u001fï´ø¡ü\u0092,\týz¨9ªø$\bÉ-£i z¥".length();
                  var3 = ' ';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 26773;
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
         throw new RuntimeException("a/Z7", var11);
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
         throw new RuntimeException("a/Z7" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 24;
         case 1 -> 23;
         case 2 -> 50;
         case 3 -> 19;
         case 4 -> 9;
         case 5 -> 43;
         case 6 -> 29;
         case 7 -> 53;
         case 8 -> 12;
         case 9 -> 55;
         case 10 -> 3;
         case 11 -> 16;
         case 12 -> 54;
         case 13 -> 37;
         case 14 -> 59;
         case 15 -> 7;
         case 16 -> 15;
         case 17 -> 62;
         case 18 -> 34;
         case 19 -> 60;
         case 20 -> 33;
         case 21 -> 30;
         case 22 -> 26;
         case 23 -> 51;
         case 24 -> 13;
         case 25 -> 10;
         case 26 -> 22;
         case 27 -> 27;
         case 28 -> 35;
         case 29 -> 5;
         case 30 -> 31;
         case 31 -> 21;
         case 32 -> 58;
         case 33 -> 40;
         case 34 -> 38;
         case 35 -> 20;
         case 36 -> 52;
         case 37 -> 25;
         case 38 -> 14;
         case 39 -> 47;
         case 40 -> 6;
         case 41 -> 44;
         case 42 -> 56;
         case 43 -> 46;
         case 44 -> 2;
         case 45 -> 39;
         case 46 -> 48;
         case 47 -> 4;
         case 48 -> 63;
         case 49 -> 61;
         case 50 -> 42;
         case 51 -> 8;
         case 52 -> 17;
         case 53 -> 49;
         case 54 -> 45;
         case 55 -> 36;
         case 56 -> 28;
         case 57 -> 57;
         case 58 -> 18;
         case 59 -> 1;
         case 60 -> 32;
         case 61 -> 0;
         case 62 -> 41;
         default -> 11;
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
      f[0] = "2tXw";
      f[1] = "I<\u0014V";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "\u0014\f_\u0003";
      f[4] = "2JdS\u0018x9Eu\u001c\u007fz<Nj}C`\u0017MP]Cz<XWJUq(_{]X";
      f[5] = "\u000f42]";
      f[6] = "l8\u0007C";
      f[7] = "{C\u0011\u0010";
      f[8] = "vzCt";
      f[9] = "7iTM";
      f[10] = "[bE/";
      f[11] = "H1CO";
      f[12] = "A\u000f\u0001\u0006";
      f[13] = "7-u;";
      f[14] = "_+\u0002|1QT$\u00133P__/\u0017i";
      f[15] = "{P;&\u0006\\1_w.lfK\u0011{s\bQ,[t?\u0000";
      f[16] = "<a\u00020x\u000e~bU3\u0006:\u00013Z/;\u0004<`C\"z";
      f[17] = "DY9LO\u001eR\u0007m|)y\u0017\u0006.\u000e\u0006\u0017\u0016[8\rvC^\u001b;\u0006\u0018\u0002\u001e\u000f=|";
      f[18] = "$\u0007m}mpn\b!u\u0007n\u0014F-(c}s\f\"dk";
      f[19] = "y\u000bs\u007f,?;\b$|R,DY+`o5y\n2m.";
      f[20] = "\u0012QQRFw\u0004\u000f\u0005b>\u0010AS\u0005\u000b\u000e!\u0012\u0010\u0002\f\u007f)\u001f\u0010M\u0012\u0011(B\u0006Nb@j\u001e\u000e\u0004X\u0004rF\n?";
      f[21] = "\u0012!uJ{\u0011\u0004\u007f!z+vC`%\u0013|\t\u0018e\u007f\u0014BM\u0001'rD=\u0016\u0004}uz";
      f[22] = "lp]\u0002`4.s\n\u0001\u001e\u001eQ\"\u0005\u001d#>lq\u001c\u0010b";
      f[23] = "^fj\u001ef \r%m\u0019\u0017U(\\lIu!\rg-\n,}";
      f[24] = "NO_Z\u0007Y\fL\bYys\f,RG\u001f\u000e\u0013\u0011\u0001^\u0012O";
      f[25] = "\u0011G.\u0018,\u0005SDy\u001bR\u0017,\u0015v\u0007o\u000f\u0011Fo\n.";
      f[26] = "X\n\u000e)PC\u001a\tY*.FeXV6\u0013IX\u000bO;R";
      f[27] = "0a\u001eAPSznRI:[\u0000 ^\u0014^^gjQXV";
      f[28] = "f\u0019>\u0014!\u0012,\u0016r\u001cK6VX~A/\u001f1\u0012q\r'";
      f[29] = "\r|E\u0002h_\u001b\"\u0011268^~\u0011[ \t\r=\u0016\\Q";
      f[30] = "$lJ\f8l22\u001e<`\u000bw3]NqevnKM\u00011>.HFop~:N<";
      f[31] = "\f:ja6xN9=bHC1h2~ur\f;+s4";
      f[32] = "n>S>s\u001b=}T9\u0002n\u0007\u0004U'2\u00153?\u00179cV";
      f[33] = "~iVn\u001d\u001a<j\u0001mc\u0011C;\u000eq^\u0010~h\u0017|\u001f";
      f[34] = "1f4\u0019j\u0018'8`)\u0002\u007fbd`@\"N1'gGSF<'(Y=Ga1+)i\u0007bg&[+\r6aZ";
      f[35] = ":NOb\u000bNxM\u0018auc\u0007\u0013\u0016%\u001b\u00197_L!I";
      f[36] = " JD\u0010z$s\tC\u0017\u000bQapA\u0014fef\u001d\u0019F:(";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, Z7.class.getClassLoader());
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
            var12 = f(1019417273247596L, 0L);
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
            var23 = f(1019417273247596L, 0L);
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
            var23 = f(1019417273247596L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'X' && var8 != 'A' && var8 != 201 && var8 != 'V') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'q') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 243) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'X') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'A') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 201) {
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
         throw new RuntimeException("a/Z7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
