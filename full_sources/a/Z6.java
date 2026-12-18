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

public class Z6 extends Z2<qg> {
   public static final Z6 U;
   private static final long a = odd.cM(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[31];
   private static final String[] g = new String[31];

   private Z6(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"l">(25204, 8703330885662321476L ^ var1),
            List.of(
               new rr(a<"l">(21050, 3316224018886138636L ^ var1), new lR(b<"Q">(5523879743684353665L, var1), null, false), false),
               new rr(a<"l">(24302, 2051579851675965402L ^ var1), new lR(b<"Q">(5525725392088984086L, var1), null, false), false)
            ),
            List.of(
               new Bn(a<"l">(27439, 2212758541979623956L ^ var1), null),
               new Bn(a<"l">(12941, 4820753775524477884L ^ var1), null),
               new Bn(a<"l">(11645, 4467581073891845198L ^ var1), null),
               new Bn(a<"l">(20452, 3155230381569574611L ^ var1), null),
               new Bn(a<"l">(1775, 8477100913723658197L ^ var1), null),
               new Bn(a<"l">(8162, 4308323928014509776L ^ var1), null),
               new Bn(a<"l">(16015, 5224891039911507894L ^ var1), null),
               new Bn(a<"l">(14678, 2843854841420574819L ^ var1), null)
            )
         ),
         qg.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My T(qg var1, int var2) {
      long var3 = a ^ 4842838770477L;

      try {
         switch (var2) {
            case 0:
               return b<"ª">(var1, -7395356681651172383L, var3);
            case 1:
               return b<"ª">(var1, -7395442883003134308L, var3);
            default:
               throw b<"q">(this, var2, -7395491035564150390L, var3);
         }
      } catch (Pl var5) {
         throw b<"ë">(var5, -7395996175694621982L, var3);
      }
   }

   public f3 h(qg var1, int var2) {
      long var3 = a ^ 9769496910881L;

      try {
         switch (var2) {
            case 0:
               return b<"ª">(var1, 5068490680410773330L, var3);
            case 1:
               return b<"ª">(var1, 5067472544927109210L, var3);
            case 2:
               return b<"ª">(var1, 5068326743172194889L, var3);
            case 3:
               return b<"ª">(var1, 5066819970781725382L, var3);
            case 4:
               return b<"ª">(var1, 5066700944271072463L, var3);
            case 5:
               return b<"ª">(var1, 5067399745465234045L, var3);
            case 6:
               return b<"ª">(var1, 5066945783708066606L, var3);
            case 7:
               return b<"ª">(var1, 5066657732047766152L, var3);
            default:
               throw b<"q">(this, var2, 5067595218887588068L, var3);
         }
      } catch (Pl var5) {
         throw b<"ë">(var5, 5066593753982619118L, var3);
      }
   }

   public qg F() {
      return new qg();
   }

   static {
      long var9 = a ^ 55089669115258L;
      long var11 = var9 ^ 130796824019409L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[11];
      int var5 = 0;
      String var4 = "\u008f#éÌ`h\nÍá`~ÛD@r^?\u000b 0\u008fÓñ\u0005Ú.\u008fÓ¥É¥Õ\u0018U¯¦\u00946\u007f\u0004+J\u0010\u0014Y0\u001f)\u007fá\u0011\u009dVï4¦;\u0018\u0087Sr\u0001\u0005Na¶ÆóM}<\u0092Y\u0004\u0084¥\u0007zKQ¨\u008e HâÅ\u008bBöåú\u0096LË÷¯¿klOÓEzÀ>w\u0014rU\u0014¡\u0017ëHq\u0018z²²,*%7Ê:á¿-\u0012\u0090w\n#§\u0019å÷\u0013Pµ\u0010U¹`\u0019\u0001L¡}î\u0000©ßL\t\u001bÍ\u0010\u0089B`Wç¤\u008eÉwû@ÆüÁç¨\u0018Þgþú,\u008d³O¨i°\u00831N*þ2à§ÄÀ$¯\u001c\u0010}¿æ\fí\u0089É+ \u009c,Ì\u009fä\u0006Î";
      int var6 = "\u008f#éÌ`h\nÍá`~ÛD@r^?\u000b 0\u008fÓñ\u0005Ú.\u008fÓ¥É¥Õ\u0018U¯¦\u00946\u007f\u0004+J\u0010\u0014Y0\u001f)\u007fá\u0011\u009dVï4¦;\u0018\u0087Sr\u0001\u0005Na¶ÆóM}<\u0092Y\u0004\u0084¥\u0007zKQ¨\u008e HâÅ\u008bBöåú\u0096LË÷¯¿klOÓEzÀ>w\u0014rU\u0014¡\u0017ëHq\u0018z²²,*%7Ê:á¿-\u0012\u0090w\n#§\u0019å÷\u0013Pµ\u0010U¹`\u0019\u0001L¡}î\u0000©ßL\t\u001bÍ\u0010\u0089B`Wç¤\u008eÉwû@ÆüÁç¨\u0018Þgþú,\u008d³O¨i°\u00831N*þ2à§ÄÀ$¯\u001c\u0010}¿æ\fí\u0089É+ \u009c,Ì\u009fä\u0006Î"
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
                     U = new Z6(var11);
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

                  var4 = "Eo\u0088IW¸4òã\u0001xï f»¿\u0097Òq\u000eýÀr´\u0018\"üh·\u0086sÀj8xÄj\u009coÔCF=¦ýgW\u0090\u0084";
                  var6 = "Eo\u0088IW¸4òã\u0001xï f»¿\u0097Òq\u000eýÀr´\u0018\"üh·\u0086sÀj8xÄj\u009coÔCF=¦ýgW\u0090\u0084".length();
                  var3 = 24;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 1432;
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
         throw new RuntimeException("a/Z6", var11);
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
         throw new RuntimeException("a/Z6" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 15;
         case 1 -> 39;
         case 2 -> 8;
         case 3 -> 35;
         case 4 -> 34;
         case 5 -> 40;
         case 6 -> 59;
         case 7 -> 42;
         case 8 -> 63;
         case 9 -> 50;
         case 10 -> 62;
         case 11 -> 24;
         case 12 -> 27;
         case 13 -> 52;
         case 14 -> 21;
         case 15 -> 45;
         case 16 -> 47;
         case 17 -> 12;
         case 18 -> 41;
         case 19 -> 17;
         case 20 -> 49;
         case 21 -> 4;
         case 22 -> 29;
         case 23 -> 3;
         case 24 -> 1;
         case 25 -> 28;
         case 26 -> 26;
         case 27 -> 51;
         case 28 -> 31;
         case 29 -> 18;
         case 30 -> 32;
         case 31 -> 10;
         case 32 -> 56;
         case 33 -> 43;
         case 34 -> 48;
         case 35 -> 46;
         case 36 -> 22;
         case 37 -> 36;
         case 38 -> 20;
         case 39 -> 13;
         case 40 -> 54;
         case 41 -> 7;
         case 42 -> 37;
         case 43 -> 38;
         case 44 -> 11;
         case 45 -> 0;
         case 46 -> 60;
         case 47 -> 6;
         case 48 -> 5;
         case 49 -> 25;
         case 50 -> 53;
         case 51 -> 9;
         case 52 -> 14;
         case 53 -> 33;
         case 54 -> 30;
         case 55 -> 58;
         case 56 -> 16;
         case 57 -> 61;
         case 58 -> 55;
         case 59 -> 23;
         case 60 -> 44;
         case 61 -> 57;
         case 62 -> 19;
         default -> 2;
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
      f[0] = "4\u001b\u001c\"";
      f[1] = "Sk-5";
      f[2] = "0E;U";
      f[3] = "\r\u0013ex";
      f[4] = int.class;
      g[4] = "java/lang/Integer";
      f[5] = "\r\"\u0016\u0003P_\u0006-\u0007L7]\u0003&\u0018-\u000bG(%\"\r\u000b]\u00030%\u001a\u001dV\u00177\t\r\u0010";
      f[6] = ".Q>(";
      f[7] = "J\u0018\f)";
      f[8] = "X\u001cG\u0010";
      f[9] = "\u0013\b\bJ";
      f[10] = "nhg\u0015";
      f[11] = "\u0001\u001f\u0006S";
      f[12] = "\">*$\u0002c)1;kcm\":?1";
      f[13] = "\u0003-?\u000e%_\u0011n02CaW,2Od\u001e\u0000o7\u000f";
      f[14] = "|`\u00004L\u0006 eP q*C0\u0000%\u000fJ2l\u0005u\u001b";
      f[15] = "E|ig4_W?f[ua\u0011}d&u\u001eF>af";
      f[16] = "L\u0005\u0011\u0014\u0010l\u0010\u0000A\u0000-dsU\u0011\u0005S \u0002\t\u0014UG";
      f[17] = "q{}\u0011vAc8r-\u000e\u007f%zpP7\u0000r9u\u0010";
      f[18] = "J`;&t[\t~?xM9s.){*\b\u0010,}&!eIo{x ^\u0016){wMZ\u0015wx')ZI*$G";
      f[19] = "M$*u}x\u000e:.+D\u0019tl)*{+O3o*tFO+;s/\u007f\u001e6.sD";
      f[20] = "_\u000e\u001f\u001f^%\u001c\u0010\u001bAgrfF\n\u0014\f~\r\u000e\u001fB\t\u001b\\\u0017\u000b\u0015\u0002p\u0014\u0002]\u0010g";
      f[21] = "0(\u0015\f6l\"k\u001a0N-]-J_s+\"z\tZ3";
      f[22] = "CErn\u0005,Q\u0006}RE\u0012\u0017D\u007f/Dm@\u0007zo";
      f[23] = "\u001c\u001fV-dh\u000e\\Y\u00113VH\u001e[l%)\u001f]^,";
      f[24] = "zv6Lc%h59p\n\u001b.w;\r\"dy4>M";
      f[25] = "; J\u001a<Y)cE&ego!G[}\u00188bB\u001b";
      f[26] = "rRW(|71LSvEhK\u001aTwzdpE\u0012wu\tp]F..0!@S.E";
      f[27] = "=A\rT'\f~_\t\n\u001eR\u0004\u000f\u001f\ty_g\rKTr2>NM\ns\ta\bM\u0005\u001e\f}\b\u0016Xa^}AN5";
      f[28] = "$b.\u0001A16!!=>\u000fu/3\\Gu5e/\u0001";
      f[29] = "\u001a\u0006Jcmp\u0018R\u0017h\u0000\\\u007fjKu\u007f/Y\u0000\b;qu";
      f[30] = "!b_:r\u007fb|[dK\u000f\u0018,Mg,,{.\u0019:'A";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, Z6.class.getClassLoader());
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
            var12 = f(865659782817585L, 0L);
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
            var23 = f(865659782817585L, 0L);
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
            var23 = f(865659782817585L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 170 && var8 != 'a' && var8 != 'Q' && var8 != 'h') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'q') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 235) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 170) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'a') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Q') {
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
         throw new RuntimeException("a/Z6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
