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

public class Xx extends PC<rv> {
   public static final Xx o;
   private static final long a = odd.fL(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[20];
   private static final String[] g = new String[20];

   private Xx(long var1) {
      var1 = a ^ var1;
      super(
         new ma(
            a<"r">(25775, 7994217370100401681L ^ var1),
            List.of(
               new CNr(a<"r">(18324, 4807320079979423020L ^ var1), new lR(b<"à">(-1210868665479852954L, var1), null, false), true),
               new CNr(a<"r">(13034, 7053526346532474960L ^ var1), new lR(b<"à">(-1210868665479852954L, var1), null, false), true)
            ),
            List.of(new Fn(a<"r">(8419, 4988891982646952543L ^ var1), List.of()), new Fn(a<"r">(17736, 4412032776164583420L ^ var1), List.of())),
            List.of(
               new eg(a<"r">(5374, 1481089431509169733L ^ var1), a<"r">(28114, 2983212369612574573L ^ var1)),
               new eg(a<"r">(188, 4562594936237482501L ^ var1), a<"r">(25254, 8443371844298407963L ^ var1))
            )
         ),
         rv.class
      );
   }

   @Override
   public List<_A<?>> s() {
      return List.of();
   }

   public HQ h(rv var1, int var2) {
      long var3 = a ^ 131942988702428L;

      try {
         switch (var2) {
            case 0:
               return var1.Y;
            case 1:
               return var1.n;
            default:
               throw b<"v">(this, var2, -6171709918035926442L, var3);
         }
      } catch (Pl var5) {
         throw b<"S">(var5, -6171880920620294595L, var3);
      }
   }

   public void w(rv param1, int param2, DA param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Xx.a J
      // 03: ldc2_w 45484408671356
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w -4251806432904110597
      // 0c: lload 4
      // 0e: invokedynamic S (JJ)[Ljava/lang/String; bsm=a/Xx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 6
      // 15: iload 2
      // 16: lookupswitch 72 2 0 26 1 49
      // 30: aload 1
      // 31: invokevirtual a/rv.s ()V
      // 34: aload 6
      // 36: ifnonnull 76
      // 39: goto 47
      // 3c: ldc2_w -4253295398248517475
      // 3f: lload 4
      // 41: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: aload 1
      // 48: invokevirtual a/rv.T ()V
      // 4b: aload 6
      // 4d: ifnonnull 76
      // 50: goto 5e
      // 53: ldc2_w -4253295398248517475
      // 56: lload 4
      // 58: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: aload 0
      // 5f: iload 2
      // 60: ldc2_w -4253317348133019673
      // 63: lload 4
      // 65: invokedynamic v (Ljava/lang/Object;IJJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/Xx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: athrow
      // 6b: ldc2_w -4253295398248517475
      // 6e: lload 4
      // 70: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: athrow
      // 76: return
      // try (8 -> 14): 15 a/Pl
      // try (10 -> 23): 24 a/Pl
      // try (19 -> 34): 34 a/Pl
   }

   public Object t(rv var1, int var2) {
      long var3 = a ^ 113170848287901L;

      try {
         switch (var2) {
            case 0:
               return var1.X;
            case 1:
               return var1.f;
            default:
               throw b<"v">(this, var2, 4906920873575296919L, var3);
         }
      } catch (Pl var5) {
         throw b<"S">(var5, 4906687106797301884L, var3);
      }
   }

   static {
      long var9 = a ^ 139278918310308L;
      long var11 = var9 ^ 33744210998933L;
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[9];
      int var5 = 0;
      String var4 = "dù\u0094\u0086\u008dv¤~\f\u0015±\u009e_ ç>ßÏÖ\u009fºú9^ \u008cI½Z·w ô\u0093 ~\u0003\n\u0086\u0092ó¤«ÔÕª¢Tõ3%¢\u0098ß»Õ§ \u0007\u0088PKÃ\rF\u009fÒõ\\µTÇ\u008c\u001d9*ô¤\u0083E]\u0089ÚÃÐ½Mq0È \u0086æ\u008bl\"ý*2\u0016\u001b¨)\u0005¶E\u008e0êfÔ)ÉQÀa4qæ\u0018Wò\u0098\u0018vÞ\u008b\b%ÔäéTÙ\u0084\u0091Ñ@KR`\u008ceüø\u0084\r\u0093\u0010Q\u0013í¨}\u0010ª%\u0082k\u008b\u009bðv|Ï fiMùÉ\u0013ÄWf\u0098R_\u007fª \u0091\nU2\u008a¶a=|9a\u0085ÀXï*ð";
      int var6 = "dù\u0094\u0086\u008dv¤~\f\u0015±\u009e_ ç>ßÏÖ\u009fºú9^ \u008cI½Z·w ô\u0093 ~\u0003\n\u0086\u0092ó¤«ÔÕª¢Tõ3%¢\u0098ß»Õ§ \u0007\u0088PKÃ\rF\u009fÒõ\\µTÇ\u008c\u001d9*ô¤\u0083E]\u0089ÚÃÐ½Mq0È \u0086æ\u008bl\"ý*2\u0016\u001b¨)\u0005¶E\u008e0êfÔ)ÉQÀa4qæ\u0018Wò\u0098\u0018vÞ\u008b\b%ÔäéTÙ\u0084\u0091Ñ@KR`\u008ceüø\u0084\r\u0093\u0010Q\u0013í¨}\u0010ª%\u0082k\u008b\u009bðv|Ï fiMùÉ\u0013ÄWf\u0098R_\u007fª \u0091\nU2\u008a¶a=|9a\u0085ÀXï*ð"
         .length();
      char var3 = 24;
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
                     b = var7;
                     c = new ConcurrentHashMap();
                     o = new Xx(var11);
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

                  var4 = "\u0084 /Û\u00ad\u0000(Á¬eÄ\u00168 DÓ\u0010¨æÌÜ\tÅÏv|á4\u0007\u000b\u0088 w";
                  var6 = "\u0084 /Û\u00ad\u0000(Á¬eÄ\u00168 DÓ\u0010¨æÌÜ\tÅÏv|á4\u0007\u000b\u0088 w".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 3469;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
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
         throw new RuntimeException("a/Xx", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = b[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = c.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/Xx" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 59;
         case 1 -> 35;
         case 2 -> 38;
         case 3 -> 24;
         case 4 -> 32;
         case 5 -> 43;
         case 6 -> 27;
         case 7 -> 15;
         case 8 -> 18;
         case 9 -> 14;
         case 10 -> 0;
         case 11 -> 50;
         case 12 -> 28;
         case 13 -> 23;
         case 14 -> 46;
         case 15 -> 36;
         case 16 -> 13;
         case 17 -> 40;
         case 18 -> 1;
         case 19 -> 11;
         case 20 -> 29;
         case 21 -> 51;
         case 22 -> 26;
         case 23 -> 34;
         case 24 -> 30;
         case 25 -> 21;
         case 26 -> 62;
         case 27 -> 52;
         case 28 -> 57;
         case 29 -> 3;
         case 30 -> 17;
         case 31 -> 39;
         case 32 -> 10;
         case 33 -> 55;
         case 34 -> 53;
         case 35 -> 44;
         case 36 -> 2;
         case 37 -> 33;
         case 38 -> 9;
         case 39 -> 41;
         case 40 -> 45;
         case 41 -> 16;
         case 42 -> 37;
         case 43 -> 12;
         case 44 -> 47;
         case 45 -> 20;
         case 46 -> 58;
         case 47 -> 48;
         case 48 -> 5;
         case 49 -> 4;
         case 50 -> 49;
         case 51 -> 6;
         case 52 -> 22;
         case 53 -> 63;
         case 54 -> 60;
         case 55 -> 8;
         case 56 -> 19;
         case 57 -> 42;
         case 58 -> 31;
         case 59 -> 61;
         case 60 -> 7;
         case 61 -> 56;
         case 62 -> 25;
         default -> 54;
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

   private static void b() {
      f[0] = "k\t2\b";
      f[1] = "z\u0017`,";
      f[2] = "o\u0014Cq";
      f[3] = "ad~3\u0018\u0010\u0014Du<\t_i\\f;\u0000\u0016\u0001";
      f[4] = int.class;
      g[4] = "java/lang/Integer";
      f[5] = "\u00001f\u000ej\f\u000b>wA\r\u000e\u000e5h 1\u0014%6R\u00001\u000e\u000e#U\u0017'\u0005\u001a$y\u0000*";
      f[6] = "o).^7Cd&?\u0011VMo-;K";
      f[7] = "tj(b";
      f[8] = void.class;
      g[8] = "java/lang/Void";
      f[9] = ".4&\u000e";
      f[10] = "\u0001sn\u0005";
      f[11] = "\u000fm(dngVy6\u001a(^Vq0!9e\u0005k'+TeSu:#5d\u001d~ \u001aha\u001et) *o\u000bbY";
      f[12] = "O}X}{U\u0016iF\u0003>l\u0016a@8,WE{W2AW\u0013eJ: V]nP\u0003|P^:Ws=RLf)>?\nLzLxp\u0007\u0014\u0003";
      f[13] = ",'\u0019)\n{/yCf1;\u0013%\u0015'\u000ey*&K}A";
      f[14] = "\u007fOG^ge,UPT\n\u0018F\u0017\u0015\u0001m -\\P^s^";
      f[15] = "\u0015%uyx\nL1k\u0007\"3L9m</\b\u001f#z6B\bI=g>#\t\u00076}\u0007|\\\u001f;z=;^\u001b)\u0004";
      f[16] = "z\u0016J}\u0015:#\u0002T\u0003a\u0003!T]`\u0016b \u001aVz/8`\u0013Wh\u0010j~\rB\u0003";
      f[17] = "\u0006>\bU\u001d\u0016_*\u0016+N/_x\u001dT\u001aR\u0001/\u001e\u0017'\u0016^$\u0006\u0016ZH\t'E+";
      f[18] = "Jaj\\\u001cS\u0013ut\"~j\u0011#}A\u001f\u000b\u0010mv[&QPdwI\u0019\u0003Nzb\"";
      f[19] = "y\u000f\u007fP84 \u001ba.h\r\"MhM;l#\u0003cW\u00026c\nbE=d}\u0014w.";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, Xx.class.getClassLoader());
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
            var12 = f(428706220583014L, 0L);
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
            var23 = f(428706220583014L, 0L);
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
            var23 = f(428706220583014L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 254 && var8 != 'z' && var8 != 224 && var8 != 233) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'v') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'S') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 254) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'z') {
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
         throw new RuntimeException("a/Xx" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
