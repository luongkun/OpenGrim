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

public class kP extends Z2<qe> {
   public static final kP c;
   private static final long a = odd.ZU(MethodHandles.lookup().lookupClass());
   private static final String[] d;
   private static final ConcurrentMap e;
   private static final Map f = new HashMap(13);
   private static final Object[] g = new Object[33];
   private static final String[] i = new String[33];

   private kP(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"t">(17076, 2313482564784597916L ^ var1),
            List.of(
               new rr(
                  a<"t">(26305, 4618961858003472355L ^ var1),
                  new lR(b<"u">(-5423723580211318933L, var1), a<"t">(30809, 3510923984969732464L ^ var1), true),
                  false
               ),
               new rr(a<"t">(16015, 5858621744617609134L ^ var1), new lR(b<"u">(-5424582913916410083L, var1), null, false), false)
            ),
            List.of(
               new Bn(a<"t">(6766, 5858894797642756928L ^ var1), null),
               new Bn(a<"t">(19889, 7704903690887144606L ^ var1), null),
               new Bn(a<"t">(24598, 6109467228366080314L ^ var1), null),
               new Bn(a<"t">(9500, 5537903311450885180L ^ var1), null),
               new Bn(a<"t">(11884, 4245968066086061895L ^ var1), null),
               new Bn(a<"t">(15007, 1767356947527488444L ^ var1), null),
               new Bn(a<"t">(29815, 5785596715316583770L ^ var1), null),
               new Bn(a<"t">(2429, 2033165390172381271L ^ var1), null)
            )
         ),
         qe.class
      );
   }

   @Override
   public List<_A<?>> d() {
      long var1 = a ^ 7333038378896L;
      return List.of(b<"u">(8628105369845825916L, var1));
   }

   public My g(qe var1, int var2) {
      long var3 = a ^ 122346388886330L;

      try {
         switch (var2) {
            case 0:
               return b<"B">(var1, 3104247908084143842L, var3);
            case 1:
               return b<"B">(var1, 3104611491860007098L, var3);
            default:
               throw b<"å">(this, var2, 3105817386919341076L, var3);
         }
      } catch (Pl var5) {
         throw b<"ä">(var5, 3103404986501168454L, var3);
      }
   }

   public f3 Z(qe var1, int var2) {
      long var3 = a ^ 792400590908L;

      try {
         switch (var2) {
            case 0:
               return b<"B">(var1, -4607092167431806942L, var3);
            case 1:
               return b<"B">(var1, -4606450607962354631L, var3);
            case 2:
               return b<"B">(var1, -4605049952287188950L, var3);
            case 3:
               return b<"B">(var1, -4606519323205441679L, var3);
            case 4:
               return b<"B">(var1, -4606725974534369355L, var3);
            case 5:
               return b<"B">(var1, -4606613588646292548L, var3);
            case 6:
               return b<"B">(var1, -4606991000376608798L, var3);
            case 7:
               return b<"B">(var1, -4606684959065551289L, var3);
            default:
               throw b<"å">(this, var2, -4606787638056372304L, var3);
         }
      } catch (Pl var5) {
         throw b<"ä">(var5, -4604950852487211456L, var3);
      }
   }

   public qe L() {
      return new qe();
   }

   static {
      long var9 = a ^ 598672750280L;
      long var11 = var9 ^ 126287969026676L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[12];
      int var5 = 0;
      String var4 = "x\u0095\u0083Ò¦\u0096Ñkclúö²H<¦ -àË\u0001ðß?zí\b\u000bÆ½Û2áAøºMtSuwY_iì\"\u0006\u0005|\u0010iÛ»\u0088KÁ»Õ.\u0099¿\u0090IæBR\u0010\u00878¾uÑê7Dg\u0013.DÝºë%\u0010Ü\u0017ÌBúÎ=\u0081«éÄ\u0003\u00877\u001eê \u008f\u001eass\r#\u00adAÛ\u000b2íJR\u000erA®pµÁ\u0084oÕ\u0080(õî\u009dÀ#\u0018n\u0013ø\u0017h=C§\u0010°¥\u0093´wKxOÕ·\nD»s\u001e\u0018MÃÉ\u008bq\u0017\u0012¬\u008aÇ(5¶?W¥\nE<ÓMî´j\u0010\u001a\u0014q[ãDÚs\t\u0001²©M\u001d\u0000\u0083\u0018Ê\u008c5\r\u0090çâ\u0086\u000fMiº\u0006ÜH0\u0090\u0016ð`¾øïn";
      int var6 = "x\u0095\u0083Ò¦\u0096Ñkclúö²H<¦ -àË\u0001ðß?zí\b\u000bÆ½Û2áAøºMtSuwY_iì\"\u0006\u0005|\u0010iÛ»\u0088KÁ»Õ.\u0099¿\u0090IæBR\u0010\u00878¾uÑê7Dg\u0013.DÝºë%\u0010Ü\u0017ÌBúÎ=\u0081«éÄ\u0003\u00877\u001eê \u008f\u001eass\r#\u00adAÛ\u000b2íJR\u000erA®pµÁ\u0084oÕ\u0080(õî\u009dÀ#\u0018n\u0013ø\u0017h=C§\u0010°¥\u0093´wKxOÕ·\nD»s\u001e\u0018MÃÉ\u008bq\u0017\u0012¬\u008aÇ(5¶?W¥\nE<ÓMî´j\u0010\u001a\u0014q[ãDÚs\t\u0001²©M\u001d\u0000\u0083\u0018Ê\u008c5\r\u0090çâ\u0086\u000fMiº\u0006ÜH0\u0090\u0016ð`¾øïn"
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
                     d = var7;
                     e = new ConcurrentHashMap();
                     c = new kP(var11);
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

                  var4 = ">\rÐ\u0096d\u0094\u0080³\u0013h\u001fmþ\u0087\u008bö1Ø°^\u0011}{r4þSøÊ\u009b\u009aþ\u0018\u000b[ÃÆ[\u0099\u008eI´\u0014\u0089+X¢è4\u0095èåº\u0003^\u00026";
                  var6 = ">\rÐ\u0096d\u0094\u0080³\u0013h\u001fmþ\u0087\u008bö1Ø°^\u0011}{r4þSøÊ\u009b\u009aþ\u0018\u000b[ÃÆ[\u0099\u008eI´\u0014\u0089+X¢è4\u0095èåº\u0003^\u00026"
                     .length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 23958;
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
         throw new RuntimeException("a/kP", var11);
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
         throw new RuntimeException("a/kP" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 17;
         case 1 -> 20;
         case 2 -> 32;
         case 3 -> 44;
         case 4 -> 35;
         case 5 -> 12;
         case 6 -> 57;
         case 7 -> 36;
         case 8 -> 46;
         case 9 -> 0;
         case 10 -> 50;
         case 11 -> 19;
         case 12 -> 9;
         case 13 -> 49;
         case 14 -> 53;
         case 15 -> 47;
         case 16 -> 26;
         case 17 -> 21;
         case 18 -> 29;
         case 19 -> 52;
         case 20 -> 62;
         case 21 -> 48;
         case 22 -> 1;
         case 23 -> 51;
         case 24 -> 42;
         case 25 -> 31;
         case 26 -> 33;
         case 27 -> 43;
         case 28 -> 3;
         case 29 -> 39;
         case 30 -> 13;
         case 31 -> 63;
         case 32 -> 40;
         case 33 -> 25;
         case 34 -> 24;
         case 35 -> 56;
         case 36 -> 61;
         case 37 -> 7;
         case 38 -> 55;
         case 39 -> 34;
         case 40 -> 37;
         case 41 -> 2;
         case 42 -> 27;
         case 43 -> 41;
         case 44 -> 59;
         case 45 -> 11;
         case 46 -> 45;
         case 47 -> 10;
         case 48 -> 4;
         case 49 -> 30;
         case 50 -> 6;
         case 51 -> 23;
         case 52 -> 54;
         case 53 -> 38;
         case 54 -> 58;
         case 55 -> 18;
         case 56 -> 5;
         case 57 -> 22;
         case 58 -> 14;
         case 59 -> 15;
         case 60 -> 60;
         case 61 -> 16;
         case 62 -> 28;
         default -> 8;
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
      g[0] = "DG\bl";
      g[1] = "gU\u0019\u000e";
      g[2] = "~(.^";
      g[3] = "]\u0007g\u0011";
      g[4] = "TtZW";
      g[5] = "6zy?";
      g[6] = int.class;
      i[6] = "java/lang/Integer";
      g[7] = "/yNn\u001c\u001b$v_!{\u0019!}@@G\u0003\n~z`G\u0019!k}wQ\u00125lQ`\\";
      g[8] = "{#\u0004T";
      g[9] = "Rz<\u001d";
      g[10] = "l(|\f";
      g[11] = "G&1\u0006";
      g[12] = "mz/\r";
      g[13] = "*\u000b=\u0005]\u001a!\u0004,J<\u0014*\u000f(\u0010";
      g[14] = "HI=\u0002pG\u0011O;zf'NNh\u00170K\u0005HwG\u000f\u001eL\u001bkEcUJ\u0004;z";
      g[15] = "UB_`,]_\u0001\u000fs\u0016zo\r\u001do(\u0019\u001fL\u000fc\u007f";
      g[16] = "\u00038\u000b\u0016.c\t{[\u0005\u0014c9wI\u0019*'I6[\u0015}";
      g[17] = "-s\u0014\u0005Cse.M\u001f,o\u001dyJ\u001aWyx1\u0017CM";
      g[18] = "\u000eE\\r\u0018(WCZ\n5H\b\u0016[sWqI@\u0003kgtW\u0012\u0002q\u0007,V\u0006\r\nXwT\u0019[0\u001e5J\u001cg";
      g[19] = "}TH\u0000X\u0000w\u0017\u0018\u0013b9G\u001b\n\u000f\\D7Z\u0018\u0003\u000b";
      g[20] = "s\u0004w\u0019J\u001a*\u0002qaTzp^'\u0004N\u001a(_3\u000b5GsJ&\u001cD\u0014.C7a";
      g[21] = "q*\u0016R\r^\">BOhbAg\u0002]\u000eZ 4\u0016\t\u0013";
      g[22] = "0Md/6J:\u000e4<\fsu?b;n\r7O#)bZ";
      g[23] = "\u000f!F\u001d[\u001a\u0005b\u0016\u000ea\u001b5n\u0004\u0012_^E/\u0016\u001e\b";
      g[24] = "[\u000btip(QH$zJ>aD6ftl\u0011\u0005$j#";
      g[25] = "-|578z'?e$\u0002R\u00173w8<>gre4k";
      g[26] = "\u0012:V\u007fnzSl\u000eg^,FUPf }Zh\u000f\u007f\"'";
      g[27] = "M\u001dx6@vG^(%znwR:9D2\u0007\u0013(5\u0013";
      g[28] = "F\u000f~\u001a\f\u0014\u001f\txb\u001ct@\\y\u001bCM\u0001\n!\u0003sH\u001fX \u0019\u0013\u0010\u001eL/bM\u0012\u001b\f|\u0000\u0003\u0006\u0016\u0002E";
      g[29] = "\u001c4\u007f?j@Ti&%\u0005o,>! ~JIv|yd";
      g[30] = "$l)\u000eTC}j/vo#\"?.\u000f\u001b\u001aciv\u0017+";
      g[31] = "\"=I\n\u000bk(~\u0019\u00191U\u0018t\u0016\u0005\u000bi\u007fwI\tI";
      g[32] = "\u00029AC*=[?G;\n]\u0001c\u0011^.=Yb\u0005QU`\u0002w\u0010F$3_~\u0001;";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, kP.class.getClassLoader());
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
            var12 = f(962110213409303L, 0L);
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
            var23 = f(962110213409303L, 0L);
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
            var23 = f(962110213409303L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'B' && var8 != 232 && var8 != 'u' && var8 != 'b') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)g[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 229) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 228) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)g[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'B') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 232) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'u') {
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
         throw new RuntimeException("a/kP" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
