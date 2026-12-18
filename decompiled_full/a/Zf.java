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

public class Zf extends Z2<q1> {
   public static final Zf L;
   private static final long a = odd.mM(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[32];
   private static final String[] g = new String[32];

   private Zf(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"h">(13955, 6363654850844500451L ^ var1),
            List.of(
               new rr(a<"h">(3863, 6405558749673527411L ^ var1), new lR(b<"î">(-8945616742884192802L, var1), null, false), false),
               new rr(a<"h">(1399, 5395346625370952217L ^ var1), new lR(b<"î">(-8944969035247004866L, var1), null, false), false),
               new rr(a<"h">(14196, 1095542267120099349L ^ var1), new lR(b<"î">(-8944969035247004866L, var1), null, false), false)
            ),
            List.of(
               new Bn(a<"h">(7041, 1757087342219660516L ^ var1), null),
               new Bn(a<"h">(30904, 8132246125826404311L ^ var1), null),
               new Bn(a<"h">(6173, 8525438253098864511L ^ var1), null),
               new Bn(a<"h">(16618, 2484278122324055943L ^ var1), null),
               new Bn(a<"h">(12656, 5201386394716513820L ^ var1), null),
               new Bn(a<"h">(17720, 7814951250421076571L ^ var1), null),
               new Bn(a<"h">(2797, 7565702663432838538L ^ var1), null),
               new Bn(a<"h">(817, 2557834489593042007L ^ var1), null)
            )
         ),
         q1.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My c(q1 var1, int var2) {
      long var3 = a ^ 94610311443980L;

      try {
         switch (var2) {
            case 0:
               return b<"ò">(var1, 1038363080220722653L, var3);
            case 1:
               return b<"ò">(var1, 1038489301598919911L, var3);
            case 2:
               return b<"ò">(var1, 1039186358029105422L, var3);
            default:
               throw b<"Å">(this, var2, 1039715932244673407L, var3);
         }
      } catch (Pl var5) {
         throw b<"h">(var5, 1038570468449007521L, var3);
      }
   }

   public f3 q(q1 var1, int var2) {
      long var3 = a ^ 68337931782450L;

      try {
         switch (var2) {
            case 0:
               return b<"ò">(var1, 8166256312174084638L, var3);
            case 1:
               return b<"ò">(var1, 8166893860544732243L, var3);
            case 2:
               return b<"ò">(var1, 8165893571885290052L, var3);
            case 3:
               return b<"ò">(var1, 8166854573364500180L, var3);
            case 4:
               return b<"ò">(var1, 8166645023821357203L, var3);
            case 5:
               return b<"ò">(var1, 8166988835543371194L, var3);
            case 6:
               return b<"ò">(var1, 8166366407716207560L, var3);
            case 7:
               return b<"ò">(var1, 8166503592542623177L, var3);
            default:
               throw b<"Å">(this, var2, 8166765949833580191L, var3);
         }
      } catch (Pl var5) {
         throw b<"h">(var5, 8167232284340668575L, var3);
      }
   }

   public q1 l() {
      return new q1();
   }

   static {
      long var9 = a ^ 63339009064998L;
      long var11 = var9 ^ 78896929260543L;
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
      String var4 = "óÁãÅg\u0013\u00ad\u0012·n\u0000ä©\u00ad¬\fé\u0096\u009c  \u009e²\u0082\u0010\u0016\u0082Ã?\u008bS\u0014Ø\"Î÷saWT¢\u0010¼³â¿<\n7@\n¯\u0010ö¨uÿ\f\u0010G¦ÛY\u0001+&\u0093\u0015êÃÊ\u0082 ôe\u0018\u008b\u0006+)P#wBýÓTa\u008e~Æ\u0014ßIÁ\u0091$2~¯\u0018AhH\u008f÷Õ\u000bó\u0018v²¶Q:Ä Í)øÑe\u0014ïû\u00109&Ã3'-PüQú*6«\u0019ÕE 7\u0087þ°\u0014çwÐÇh÷×b\u008b\u0001½Dh72júl\u0007\u0017gü¦d¥Í\u0086\u0018ÔT\u0003¡§Õ«\"Có,\u008cõ¿Î\u008eyy-|\u0012D\f-\u0018\u0092ÄÝ(¢²é\u0017±\u0003!ÿwôuce\u0093a´¤T!\u009a";
      int var6 = "óÁãÅg\u0013\u00ad\u0012·n\u0000ä©\u00ad¬\fé\u0096\u009c  \u009e²\u0082\u0010\u0016\u0082Ã?\u008bS\u0014Ø\"Î÷saWT¢\u0010¼³â¿<\n7@\n¯\u0010ö¨uÿ\f\u0010G¦ÛY\u0001+&\u0093\u0015êÃÊ\u0082 ôe\u0018\u008b\u0006+)P#wBýÓTa\u008e~Æ\u0014ßIÁ\u0091$2~¯\u0018AhH\u008f÷Õ\u000bó\u0018v²¶Q:Ä Í)øÑe\u0014ïû\u00109&Ã3'-PüQú*6«\u0019ÕE 7\u0087þ°\u0014çwÐÇh÷×b\u008b\u0001½Dh72júl\u0007\u0017gü¦d¥Í\u0086\u0018ÔT\u0003¡§Õ«\"Có,\u008cõ¿Î\u008eyy-|\u0012D\f-\u0018\u0092ÄÝ(¢²é\u0017±\u0003!ÿwôuce\u0093a´¤T!\u009a"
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
                     c = var7;
                     d = new ConcurrentHashMap();
                     L = new Zf(var11);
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

                  var4 = "7³8x;\u0017;Á\u0092\u0091>Â»\u0005ïõ¤\u0000\u0084\u001bA\u000eëX\u0018¡Ô\u000eH\u009ahb×¶ÅäSµâþZ¨lY´ÊÑ h";
                  var6 = "7³8x;\u0017;Á\u0092\u0091>Â»\u0005ïõ¤\u0000\u0084\u001bA\u000eëX\u0018¡Ô\u000eH\u009ahb×¶ÅäSµâþZ¨lY´ÊÑ h".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 5310;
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
         throw new RuntimeException("a/Zf", var11);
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
         throw new RuntimeException("a/Zf" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 1 -> 59;
         case 2 -> 2;
         case 3 -> 37;
         case 4 -> 7;
         case 5 -> 20;
         case 6 -> 46;
         case 7 -> 56;
         case 8 -> 52;
         case 9 -> 63;
         case 10 -> 57;
         case 11 -> 19;
         case 12 -> 16;
         case 13 -> 4;
         case 14 -> 50;
         case 15 -> 23;
         case 16 -> 54;
         case 17 -> 14;
         case 18 -> 24;
         case 19 -> 26;
         case 20 -> 27;
         case 21 -> 28;
         case 22 -> 49;
         case 23 -> 43;
         case 24 -> 40;
         case 25 -> 48;
         case 26 -> 9;
         case 27 -> 33;
         case 28 -> 47;
         case 29 -> 45;
         case 30 -> 5;
         case 31 -> 12;
         case 32 -> 55;
         case 33 -> 6;
         case 34 -> 31;
         case 35 -> 32;
         case 36 -> 60;
         case 37 -> 34;
         case 38 -> 53;
         case 39 -> 41;
         case 40 -> 29;
         case 41 -> 18;
         case 42 -> 62;
         case 43 -> 21;
         case 44 -> 38;
         case 45 -> 58;
         case 46 -> 13;
         case 47 -> 36;
         case 48 -> 1;
         case 49 -> 35;
         case 50 -> 22;
         case 51 -> 42;
         case 52 -> 8;
         case 53 -> 25;
         case 54 -> 11;
         case 55 -> 17;
         case 56 -> 10;
         case 57 -> 15;
         case 58 -> 0;
         case 59 -> 61;
         case 60 -> 3;
         case 61 -> 44;
         case 62 -> 51;
         default -> 39;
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
      f[0] = "\n\u007fy0";
      f[1] = "\u0006WN\u0003";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "\\gSm";
      f[4] = "J\u0004^J)?A\u000bO\u0005N=D\u0000Pdr'o\u0003jDr=D\u0016mSd6P\u0011ADi";
      f[5] = "m$D~";
      f[6] = "o7\u0006\u007f";
      f[7] = "]p_\u0015";
      f[8] = "7)jI";
      f[9] = "6\u0015 g";
      f[10] = "\u0004\u0006`\u0013";
      f[11] = "\u001d%2m";
      f[12] = "8DSUG_3KB\u001a&Q8@F@";
      f[13] = "\u0013|_N^\b\u001ex^A&*.+\u001fNZ\tLhEGA";
      f[14] = "#wS^\u0010<b \u001e\u0000j\u0018\u0013.\u0005XS?joR\u0015\r";
      f[15] = "&zt-j:\u007fiwM\\\n#d2|b;qbn,\u00031w`is8dvh\u007fM";
      f[16] = "hiH78DemI8@AU>\b7<E7}R>'";
      f[17] = "9%%)j/xrhw\u0010/\t|s/),p=$bw";
      f[18] = "c6Lm\u001c\u001bn2Mbd'^a\fm\u0018\u001a<\"Vd\u0003";
      f[19] = "\u000bCj6=ZRPiV0jHGck.\u0007J^lV";
      f[20] = "=\u0005I8\u000f\u007fd\u0016JX\rO~\u0001@e\u001c\"|\u0018OX_/<JSi\r)`\u001a2b\u00064g\u0012@6\u0006)<{";
      f[21] = "\u001aD\u0002\u0006Q\u0005\u0017@\u0003\t)9X-LPO\u0005ZO\u000f\nF\u001e";
      f[22] = "6\u001c<\u0005\nn;\u0018=\nrj\u000bK|\u0005\u000eoi\b&\f\u0015";
      f[23] = "(LIz\u00110*UFG\u0013;W\rJ)Pb6\u000fY;R";
      f[24] = "\u007fJ0Zk$rN1U\u00137B\u001dpZo% ^*St";
      f[25] = "\b=\r\u00021\u0018Q.\u000eb9(\r#KS9\u0019_%\u0017\u0003X\u0013Y'\u0010\\cFX/\u0006b";
      f[26] = "E\u0013n.\u0017,H\u0017o!o\u0001xD..\u0013-\u001a\u0007t'\b";
      f[27] = "z\rR\u001fC(w\tS\u0010;5GZ\u0012\u001fG)%\u0019H\u0016\\";
      f[28] = "ys5jaJ{j:Wc\u001b\u00065)*$Ftq:k#";
      f[29] = "Js8g\u001f'Gw9hg\u001cw!9o\\d\u0016#*}^";
      f[30] = "d=2a5\b=.1\u000158e88ndCb-u?\\\u0005#2&9'\u00026\u007fw\u0001";
      f[31] = "6X^\u0003AeoK]cQUu\\W^R8wEXc\u001157\u0017DRC3kG%\\\u0014n2E\\\u0002Qnh&";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, Zf.class.getClassLoader());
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
            var12 = f(888808784220524L, 0L);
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
            var23 = f(888808784220524L, 0L);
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
            var23 = f(888808784220524L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 242 && var8 != 211 && var8 != 238 && var8 != 236) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 197) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'h') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 242) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 211) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 238) {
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
         throw new RuntimeException("a/Zf" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
