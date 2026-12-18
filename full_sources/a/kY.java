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

public class kY extends Z2<IJ> {
   public static final kY X;
   private static final long a = odd.bX(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[34];
   private static final String[] g = new String[34];

   private kY(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"r">(4504, 4019964037228849537L ^ var1),
            List.of(
               new rr(a<"r">(337, 8456190104786991434L ^ var1), new lR(b<"r">(-8773555376837768553L, var1), null, false), false),
               new rr(a<"r">(1696, 8774238670897217201L ^ var1), new lR(b<"r">(-8774457478874746254L, var1), null, false), false),
               new rr(a<"r">(5979, 6176281001690722117L ^ var1), new lR(b<"r">(-8773555376837768553L, var1), null, false), false),
               new rr("x", new lR(b<"r">(-8773555376837768553L, var1), null, false), false),
               new rr("y", new lR(b<"r">(-8773555376837768553L, var1), null, false), false)
            ),
            List.of(
               new Bn(a<"r">(9028, 540810288279313246L ^ var1), null),
               new Bn(a<"r">(14151, 8381084950878834522L ^ var1), null),
               new Bn(a<"r">(14430, 2005343166143086657L ^ var1), null),
               new Bn(a<"r">(26794, 3249062128958705848L ^ var1), null),
               new Bn(a<"r">(1393, 5455359038213750121L ^ var1), null),
               new Bn(a<"r">(18364, 8731789887953420204L ^ var1), null),
               new Bn(a<"r">(6853, 8673705446040822489L ^ var1), null),
               new Bn(a<"r">(28088, 1032985369737860523L ^ var1), null)
            )
         ),
         IJ.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My J(IJ var1, int var2) {
      long var3 = a ^ 111297426397681L;

      try {
         switch (var2) {
            case 0:
               return b<"Y">(var1, -1004011543923065962L, var3);
            case 1:
               return b<"Y">(var1, -1000067617167131993L, var3);
            case 2:
               return b<"Y">(var1, -1003696338353236833L, var3);
            case 3:
               return b<"Y">(var1, -1003600880440168782L, var3);
            case 4:
               return b<"Y">(var1, -1003296498600945643L, var3);
            default:
               throw b<"Ó">(this, var2, -1003201593611280184L, var3);
         }
      } catch (Pl var5) {
         throw b<"a">(var5, -1003407531428941253L, var3);
      }
   }

   public f3 U(IJ var1, int var2) {
      long var3 = a ^ 59359160026368L;

      try {
         switch (var2) {
            case 0:
               return b<"Y">(var1, -5843992902794774960L, var3);
            case 1:
               return b<"Y">(var1, -5841724894400156858L, var3);
            case 2:
               return b<"Y">(var1, -5844183188757633837L, var3);
            case 3:
               return b<"Y">(var1, -5845342319284538202L, var3);
            case 4:
               return b<"Y">(var1, -5845668856373493703L, var3);
            case 5:
               return b<"Y">(var1, -5845152401913458387L, var3);
            case 6:
               return b<"Y">(var1, -5844683145442505094L, var3);
            case 7:
               return b<"Y">(var1, -5844610276266050690L, var3);
            default:
               throw b<"Ó">(this, var2, -5845394779923738615L, var3);
         }
      } catch (Pl var5) {
         throw b<"a">(var5, -5844969800101744950L, var3);
      }
   }

   public IJ c() {
      return new IJ();
   }

   static {
      long var9 = a ^ 122280049059301L;
      long var11 = var9 ^ 42304960177116L;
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
      String var4 = "Z\u009dl>F\u0010\u0081J-áím£\u001f'\u0014\u0010A²>Å$\u001b.çã Ù!1\u000b\u001f7 ®ð°X\u0080\u0005H\bî\u0019WÐC\u0093 \u0006\u0005UÅ\u0000®Ã!§^¸\"ÁÔË\u0019è\u0010ío4ìvã©jr\u00adgè£ÿ½\u0006\u0010M\u0094³ªÖ\t1\u0094;Ú{\u008f\u009eÍë\\\u0018 <\u0003\u0091¿èw\u0084\u0011\u0010þî! \u0002P&ï§ûK7l\u00ad\u0018dë\u000b\u0013\u0003ò}V%\u0085Ð[®½$\u0010\u0015uÔêÂ\u0082\tl \u009cv\u001aQ\u000e'\u0091gû_\u008d4ýÞuä\u009e\u0098\u008dZFÔË\u008cKH\u0080DÁæLI\u0018A°\u0002È}\\7\u0003\u0004äá\u0083UÝ5\u0013õþ\u0085d$\u0004;P\u0010O\u0011\r\u001c:ó\u0098ÀÓ6v©µ7\u0002ý";
      int var6 = "Z\u009dl>F\u0010\u0081J-áím£\u001f'\u0014\u0010A²>Å$\u001b.çã Ù!1\u000b\u001f7 ®ð°X\u0080\u0005H\bî\u0019WÐC\u0093 \u0006\u0005UÅ\u0000®Ã!§^¸\"ÁÔË\u0019è\u0010ío4ìvã©jr\u00adgè£ÿ½\u0006\u0010M\u0094³ªÖ\t1\u0094;Ú{\u008f\u009eÍë\\\u0018 <\u0003\u0091¿èw\u0084\u0011\u0010þî! \u0002P&ï§ûK7l\u00ad\u0018dë\u000b\u0013\u0003ò}V%\u0085Ð[®½$\u0010\u0015uÔêÂ\u0082\tl \u009cv\u001aQ\u000e'\u0091gû_\u008d4ýÞuä\u009e\u0098\u008dZFÔË\u008cKH\u0080DÁæLI\u0018A°\u0002È}\\7\u0003\u0004äá\u0083UÝ5\u0013õþ\u0085d$\u0004;P\u0010O\u0011\r\u001c:ó\u0098ÀÓ6v©µ7\u0002ý"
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
                     X = new kY(var11);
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

                  var4 = "\u009cx3ä\u0092\u0089Æ\f*»è`B«9\u00add¸î\u0010rz\u000f\u009aöQc> ñ;\t ñ}Ò@\u0001¤òz\u001e\u0010õ¥\u008eÝ\u0096\fPÌüý\u000bN\u009a\u0080a³Ï\u008foY&ï";
                  var6 = "\u009cx3ä\u0092\u0089Æ\f*»è`B«9\u00add¸î\u0010rz\u000f\u009aöQc> ñ;\t ñ}Ò@\u0001¤òz\u001e\u0010õ¥\u008eÝ\u0096\fPÌüý\u000bN\u009a\u0080a³Ï\u008foY&ï"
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 32291;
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
         throw new RuntimeException("a/kY", var11);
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
         throw new RuntimeException("a/kY" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 19;
         case 1 -> 24;
         case 2 -> 62;
         case 3 -> 6;
         case 4 -> 1;
         case 5 -> 38;
         case 6 -> 28;
         case 7 -> 36;
         case 8 -> 39;
         case 9 -> 7;
         case 10 -> 52;
         case 11 -> 14;
         case 12 -> 63;
         case 13 -> 4;
         case 14 -> 34;
         case 15 -> 12;
         case 16 -> 40;
         case 17 -> 35;
         case 18 -> 29;
         case 19 -> 27;
         case 20 -> 32;
         case 21 -> 49;
         case 22 -> 9;
         case 23 -> 54;
         case 24 -> 17;
         case 25 -> 55;
         case 26 -> 15;
         case 27 -> 10;
         case 28 -> 25;
         case 29 -> 41;
         case 30 -> 45;
         case 31 -> 30;
         case 32 -> 51;
         case 33 -> 21;
         case 34 -> 43;
         case 35 -> 57;
         case 36 -> 50;
         case 37 -> 58;
         case 38 -> 44;
         case 39 -> 33;
         case 40 -> 0;
         case 41 -> 42;
         case 42 -> 37;
         case 43 -> 5;
         case 44 -> 13;
         case 45 -> 20;
         case 46 -> 31;
         case 47 -> 8;
         case 48 -> 59;
         case 49 -> 22;
         case 50 -> 3;
         case 51 -> 47;
         case 52 -> 46;
         case 53 -> 2;
         case 54 -> 60;
         case 55 -> 48;
         case 56 -> 23;
         case 57 -> 53;
         case 58 -> 56;
         case 59 -> 26;
         case 60 -> 16;
         case 61 -> 11;
         case 62 -> 18;
         default -> 61;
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
      f[0] = "p\u007f\u0012-";
      f[1] = "x*\u001aY";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "q\u0014Y>";
      f[4] = "Z<cu";
      f[5] = "\u0004&eR";
      f[6] = "\u0006\u00040\u0014";
      f[7] = ">\u0016S\u001e\u0003\u00025\u0019BQd\u00000\u0012]0X\u001a\u001b\u0011g\u0010X\u00000\u0004`\u0007N\u000b$\u0003L\u0010C";
      f[8] = "H\u0015\u0012\u0016";
      f[9] = "\u001a\u001e\n?";
      f[10] = "ZZ-O";
      f[11] = "i\u0018\r2";
      f[12] = "\u0005/\u0002IVy\u000e \u0013\u00067w\u0005+\u0017\\";
      f[13] = "w{Af\u0010mth\u0011\"~AI4E`\u0015y;<\u0013|\u0000";
      f[14] = "yU\u0003X]g+D\u0000V&`B\u0014\u0014KXb<F\u0005HV";
      f[15] = "\b\u0006.(\u0010\u0001\u000b\u0015~l~\n6I*.\u0015\u0015DA|2\u0000";
      f[16] = "\u000bY.~\u007f\u0002U\u0014J\u0012\u0010I\u001c\u0003:,nD\u0016YJvsZ\u001a\u001d-3bH\u0002epsmJ^T4%yRd";
      f[17] = "KmR2\u0004=\u0015 6jk;\u0014(Th\u0002jT2M\u0003W7]3]j\u0006wG*6";
      f[18] = "\u000eGzi\u000b\u0014P\n\u001e\u0007d\u0017\u0002\u0019` \u0003R\u0013\u000bxXYO^\u0012'#\u001aV\u0010\u0019\u001e";
      f[19] = "$]`_\"\u0001)W:/ \u0010U\u0018\u007fF?\u00032^t\u0010'";
      f[20] = "SC8kv\u007f^Ib\u001btL\"\u0006'rk}E@,$s";
      f[21] = "B\u000fl~N\u0016O\u00056\u000eL\u00153JsgS\u0014T\fx1K";
      f[22] = "z5heKry&8!%@DzlcNf6r:\u007f[";
      f[23] = "/Ri?}r,A9{\u0013@n-gyikw_o/u~";
      f[24] = "Z KG?!Y3\u001b\u0003Q+doOA:5\u0016g\u0019]/";
      f[25] = "uF.\u0002b\u0001xLtr`\u001c\u0004\u00031\u001b\u007f\u0003cE:Mg";
      f[26] = "\u0003Ac!6o]\f\u0007{Y$\u0014\u001bws')\u001eA\u0007";
      f[27] = "q\u001e\u0017B\u001d^/Ss\u0012r]}@\r\u000b\u0015\u0018lR\u0015sO\u0005!KJ\b\f\u001co@s";
      f[28] = "B\u000f\u001a8~^A\u001cJ|\u0010C|@\u001e>{J\u000eHH\"n";
      f[29] = ":zy\ncShkz\u0004\u0018B\u0001;n\u0019fV\u007fi\u007f\u001ah";
      f[30] = ";#Qd9\ten5\u0017VB,yE6(O&#5l5Q*gR)$C2\u001f\u000f%fNha\r$9LT";
      f[31] = "C_<a\u0003K@Ll%mh}\u00108g\u0006_\u000f\u0018n{\u0013";
      f[32] = "$8\u0011N*\u001b'+A\nD\b\u001aw\u0015H/\u000fh\u007fCT:";
      f[33] = "]q\u0001Ka\\^bQ\u000f\u000fic1_\u000fuN\u00014\u0002Y?";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, kY.class.getClassLoader());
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
            var12 = f(844519703496104L, 0L);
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
            var23 = f(844519703496104L, 0L);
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
            var23 = f(844519703496104L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'Y' && var8 != 230 && var8 != 'r' && var8 != 249) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 211) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'a') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Y') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 230) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'r') {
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
         throw new RuntimeException("a/kY" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
