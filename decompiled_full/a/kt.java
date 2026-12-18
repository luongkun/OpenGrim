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

public class kt extends Z2<q3> {
   public static final kt m;
   private static final long a = odd.hV(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[39];
   private static final String[] g = new String[39];

   private kt(byte var1, long var2) {
      long var4 = ((long)var1 << 56 | var2 << 8 >>> 8) ^ a;
      super(
         new C7(
            a<"c">(29368, 1266610025361438663L ^ var4),
            List.of(
               new rr(
                  a<"c">(23952, 2165656681099090146L ^ var4),
                  new lR(b<"L">(-5591427216706304825L, var4), a<"c">(21519, 411431771921437042L ^ var4), true),
                  false
               ),
               new rr(a<"c">(30997, 4841564743964523627L ^ var4), new lR(b<"L">(-5590915367593895393L, var4), null, false), false),
               new rr(a<"c">(4286, 1550976682804909517L ^ var4), new lR(b<"L">(-5590472753147607934L, var4), null, false), false),
               new rr(a<"c">(29368, 1266610025361438663L ^ var4), new lR(b<"L">(-5590527362123994514L, var4), null, false), false)
            ),
            List.of(
               new Bn(a<"c">(9904, 6978338038447416257L ^ var4), null),
               new Bn(a<"c">(27544, 409154446137945832L ^ var4), null),
               new Bn(a<"c">(25106, 4570530976967780202L ^ var4), null),
               new Bn(a<"c">(31887, 92245628839590387L ^ var4), null),
               new Bn(a<"c">(16932, 459392897679279967L ^ var4), null),
               new Bn(a<"c">(25772, 1453817819270570453L ^ var4), null),
               new Bn(a<"c">(31496, 4854189096575139454L ^ var4), null),
               new Bn(a<"c">(24453, 1371782244826897151L ^ var4), null)
            )
         ),
         q3.class
      );
   }

   @Override
   public List<_A<?>> d() {
      long var1 = a ^ 87381748812796L;
      return List.of(b<"L">(8628238208912965532L, var1));
   }

   public My q(q3 var1, int var2) {
      long var3 = a ^ 46504382330950L;

      try {
         switch (var2) {
            case 0:
               return b<"m">(var1, 290298194171787845L, var3);
            case 1:
               return b<"m">(var1, 291482130203889455L, var3);
            case 2:
               return b<"m">(var1, 291422497555556935L, var3);
            case 3:
               return b<"m">(var1, 290063927211157435L, var3);
            default:
               throw b<"Ç">(this, var2, 289429002047285603L, var3);
         }
      } catch (Pl var5) {
         throw b<"Ý">(var5, 289889660046257587L, var3);
      }
   }

   public f3 q(q3 var1, int var2) {
      long var3 = a ^ 85682872045701L;

      try {
         switch (var2) {
            case 0:
               return b<"m">(var1, -5997553065601150329L, var3);
            case 1:
               return b<"m">(var1, -5996226878057456967L, var3);
            case 2:
               return b<"m">(var1, -5997384653325132483L, var3);
            case 3:
               return b<"m">(var1, -5997015346932553315L, var3);
            case 4:
               return b<"m">(var1, -5996660050347492773L, var3);
            case 5:
               return b<"m">(var1, -5996836493799733746L, var3);
            case 6:
               return b<"m">(var1, -5996753071468037949L, var3);
            case 7:
               return b<"m">(var1, -5996558176236810533L, var3);
            default:
               throw b<"Ç">(this, var2, -5996035334304585965L, var3);
         }
      } catch (Pl var5) {
         throw b<"Ý">(var5, -5996962117900892816L, var3);
      }
   }

   public q3 u() {
      return new q3();
   }

   static {
      long var9 = a ^ 2789162710039L;
      int var11 = (int)((var9 ^ 79749427742329L) >>> 56);
      long var12 = (var9 ^ 79749427742329L) << 8 >>> 8;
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
      String var4 = "Bùqj\u008a³\u009d\u009eR¹RÈé\u007f\\\u0094 )\u0017/æ\u000egí\u000eNÔ\u009c°RÁ\u0086zR?ÐQ\n\u009eÜ&ëc9=çêG{\u00185\u0014\u0017\u007f\u008fä®«ôÂe6\"øµ\u009f/#¼Ò<ðmr\u0018×²º\u007fDì\u009aÕj1\u0088â\u009d{\u009bÝ^7DBä#I·\u0010\u00046È¹J\u0015µ\u0098¾çt_d±\u0007/\u0010\ré89\u001d²\u0017ÁÓ\u0098-_ú\u0087Ôê\u0018\u0089WÕ¼ýGmº\u008a$°\u007fæ\u009d\u008d.\u001b\u000b\u0086Üéq \u000b\u0010s0qEx\u001e1\u008eÊ\u008aN?8Ä§\u001c\u0010ß\t®Òº qó[ R´\u001fRóH d\u0002Åÿ2`ßóÝ\u0014Î\u0016T~88\u0000¦\u0086W®\u0092ß8ç\u007fD±â6e' Ö@o\u0017\u0088À\u0097à/¤BË\u008e\u0087\u00995ö«óU\u0099ÃhÈÖÄøÅ'uL\u0000";
      int var6 = "Bùqj\u008a³\u009d\u009eR¹RÈé\u007f\\\u0094 )\u0017/æ\u000egí\u000eNÔ\u009c°RÁ\u0086zR?ÐQ\n\u009eÜ&ëc9=çêG{\u00185\u0014\u0017\u007f\u008fä®«ôÂe6\"øµ\u009f/#¼Ò<ðmr\u0018×²º\u007fDì\u009aÕj1\u0088â\u009d{\u009bÝ^7DBä#I·\u0010\u00046È¹J\u0015µ\u0098¾çt_d±\u0007/\u0010\ré89\u001d²\u0017ÁÓ\u0098-_ú\u0087Ôê\u0018\u0089WÕ¼ýGmº\u008a$°\u007fæ\u009d\u008d.\u001b\u000b\u0086Üéq \u000b\u0010s0qEx\u001e1\u008eÊ\u008aN?8Ä§\u001c\u0010ß\t®Òº qó[ R´\u001fRóH d\u0002Åÿ2`ßóÝ\u0014Î\u0016T~88\u0000¦\u0086W®\u0092ß8ç\u007fD±â6e' Ö@o\u0017\u0088À\u0097à/¤BË\u008e\u0087\u00995ö«óU\u0099ÃhÈÖÄøÅ'uL\u0000"
         .length();
      char var3 = 16;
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
                     m = new kt((byte)var11, var12);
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

                  var4 = "Á\u008e\u0085«\u008f¢\u009fªü\u009fô¤)9_V Æ8¤ÌÔDìÊ\u0004\u001a\u0012\ty\fHn\u009cë\u0094\u001eÙW6ÑÂü\u0081\u0092[è(~";
                  var6 = "Á\u008e\u0085«\u008f¢\u009fªü\u009fô¤)9_V Æ8¤ÌÔDìÊ\u0004\u001a\u0012\ty\fHn\u009cë\u0094\u001eÙW6ÑÂü\u0081\u0092[è(~".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 14100;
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
         throw new RuntimeException("a/kt", var11);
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
         throw new RuntimeException("a/kt" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 36;
         case 1 -> 21;
         case 2 -> 49;
         case 3 -> 16;
         case 4 -> 34;
         case 5 -> 50;
         case 6 -> 45;
         case 7 -> 55;
         case 8 -> 4;
         case 9 -> 12;
         case 10 -> 58;
         case 11 -> 6;
         case 12 -> 56;
         case 13 -> 40;
         case 14 -> 43;
         case 15 -> 9;
         case 16 -> 14;
         case 17 -> 10;
         case 18 -> 2;
         case 19 -> 17;
         case 20 -> 11;
         case 21 -> 20;
         case 22 -> 42;
         case 23 -> 28;
         case 24 -> 31;
         case 25 -> 29;
         case 26 -> 63;
         case 27 -> 35;
         case 28 -> 7;
         case 29 -> 39;
         case 30 -> 0;
         case 31 -> 26;
         case 32 -> 54;
         case 33 -> 15;
         case 34 -> 27;
         case 35 -> 53;
         case 36 -> 18;
         case 37 -> 41;
         case 38 -> 44;
         case 39 -> 61;
         case 40 -> 19;
         case 41 -> 51;
         case 42 -> 8;
         case 43 -> 23;
         case 44 -> 3;
         case 45 -> 57;
         case 46 -> 52;
         case 47 -> 22;
         case 48 -> 62;
         case 49 -> 32;
         case 50 -> 48;
         case 51 -> 59;
         case 52 -> 60;
         case 53 -> 30;
         case 54 -> 1;
         case 55 -> 46;
         case 56 -> 38;
         case 57 -> 13;
         case 58 -> 37;
         case 59 -> 24;
         case 60 -> 47;
         case 61 -> 5;
         case 62 -> 25;
         default -> 33;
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
      f[0] = "*k\u0005\u001e";
      f[1] = "I|\u0002\u0015";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "g\u0000\\`";
      f[4] = "DRXF";
      f[5] = "_\t`+";
      f[6] = "\u0006@\\w";
      f[7] = "\f(\fJ";
      f[8] = "2\u0003F ";
      f[9] = "\u0006+{\u001c";
      f[10] = "\u00046@IKn\u000f9Q\u0006,l\n2Ng\u0010v!1tG\u0010l\n$sP\u0006g\u001e#_G\u000b";
      f[11] = "A\b\r`";
      f[12] = "e]jY";
      f[13] = "+ h`";
      f[14] = "y\u0014Z9";
      f[15] = "\u000e7DU~\u0002\u00058U\u001a\u001f\f\u000e3Q@";
      f[16] = "bF0\u0014M\u0003?Fk\b/\"^\u0014nV]\u001d\"In\rA";
      f[17] = "}APSW\u0018'\u0016EGi,@\u0016\\\u0007S\u001d N\\[\u0017";
      f[18] = "\u001bZ_M\u0005P[\u0018KvrXaV\f\u0007@\u0011\\\u001dK\u001aR";
      f[19] = "H\u0001+\u0014? \u0015\u0001p\b]%tSuV/>\b\u000eu\r3";
      f[20] = "\u001e\u001b%FN DL0Rp3#L)\u0012J%C\u0014)N\u000e";
      f[21] = "MC\u0017c`R\r\u0001\u0003X\u0017W7O\u0004;bMJ\u001fG?3";
      f[22] = "c${RX7>%'h\u001eP t)SZ*`6=h^\"(,sV\u0016n=(BR\u001fi:s3\u0013\u0002 3H";
      f[23] = "\u0011$\u0006mX\u001cJ4Sfb+*e\u0017f\u0002L@>\u00073\t";
      f[24] = "^P'\u001eA3\u0004\u00072\n\u007f\u0019c\u0007+JE6\u0003_+\u0016\u0001";
      f[25] = "%&F(\u0000Qx'\u001a\u0012`6%8\rv\u000e\bmt\u0018r?\t~-\u0013hFMlv\u001a\u0012";
      f[26] = "%4|j&\u0004\u007fci~\u0018.g^=u#Tw>eu\u007f\u0010";
      f[27] = "N0K<I\u000e\u0014g^(w\u001csgGhM\u000b\u0013?G4\t";
      f[28] = "\u0015xB\u0003kMO/W\u0017UH(/NWoHHwN\u000b+";
      f[29] = "\u0013\u0010Lp^!N\u0010\u0017l<2/B\u00122N?S\u001f\u0012iR";
      f[30] = "7\u000b6 \t[m\\#47`\n\\:t\r^j\u0004:(I";
      f[31] = "\u0011^6L\u0014nL_jvB\t\u0016I\u007f\u0013RgFUbM+7SBj\u000fEgO_4v";
      f[32] = "h.[KVR5/\u0007q\u00105+~\tJTOk<\u001dqPG#&SO\u0018\u000b6\"bJ\u0003P;\"\u001e\u001e\u0000Y4B";
      f[33] = "c\u001ab8n\u00069Mw,P\r^Mnlj\u0003>\u0015n0.";
      f[34] = "\u0015%\u0001w?,H$]MaK\u0015;J)1u]w_-\u0000tN.T7y0\\u]M";
      f[35] = "eN_\u0007Qt8O\u0003=\u0013\u0013&\u001e\r\u0006Sif\\\u0019=";
      f[36] = "Ue\u0013\u0017V\f\beH\u000b4:i7MUF\u0012\u0015jM\u000eZ";
      f[37] = " 0)Sj'zg<GT\n\u001dk1C%&#e9\\e";
      f[38] = "80Pi6hxrDRAvB=K.2n+g\u0000)z";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, kt.class.getClassLoader());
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
            var12 = f(1074227924698666L, 0L);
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
            var23 = f(1074227924698666L, 0L);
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
            var23 = f(1074227924698666L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'm' && var8 != 164 && var8 != 'L' && var8 != 'x') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 199) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 221) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'm') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 164) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'L') {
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
         throw new RuntimeException("a/kt" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
