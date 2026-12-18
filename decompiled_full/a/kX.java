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

public class kX extends Z2<qT> {
   public static final kX w;
   private static final long a = odd.BV(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[36];
   private static final String[] g = new String[36];

   private kX(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"t">(26165, 3934597622348166540L ^ var1),
            List.of(
               new rr(a<"t">(7540, 874148110914277071L ^ var1), new lR(b<"k">(-962967282980854286L, var1), null, false), false),
               new rr(a<"t">(16751, 7881492397709791967L ^ var1), new lR(b<"k">(-962967282980854286L, var1), null, false), false),
               new rr(a<"t">(14828, 3861471918453484112L ^ var1), new lR(b<"k">(-963437189431931171L, var1), null, false), false),
               new rr(a<"t">(2247, 3956846223438830452L ^ var1), new lR(b<"k">(-962967282980854286L, var1), null, false), false),
               new rr(a<"t">(8608, 7368638880885862934L ^ var1), new lR(b<"k">(-962967282980854286L, var1), null, false), false)
            ),
            List.of(
               new Bn(a<"t">(11452, 1452381327649603330L ^ var1), new lR(b<"k">(-962967282980854286L, var1), null, false)),
               new Bn(a<"t">(4003, 33958592643259409L ^ var1), null),
               new Bn(a<"t">(17149, 6505106264390832458L ^ var1), null),
               new Bn(a<"t">(14245, 5752898258035074077L ^ var1), null),
               new Bn(a<"t">(2404, 106559513453845200L ^ var1), null),
               new Bn(a<"t">(21837, 1957657469540140792L ^ var1), null),
               new Bn(a<"t">(7433, 2310339522623524534L ^ var1), null),
               new Bn(a<"t">(20849, 2553023589219369664L ^ var1), null),
               new Bn(a<"t">(12681, 7697952814014292531L ^ var1), null)
            )
         ),
         qT.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My v(qT var1, int var2) {
      long var3 = a ^ 127133099416405L;

      try {
         switch (var2) {
            case 0:
               return b<"g">(var1, 2299576454292276063L, var3);
            case 1:
               return b<"g">(var1, 2299146258404775507L, var3);
            case 2:
               return b<"g">(var1, 2299027152642268292L, var3);
            case 3:
               return b<"g">(var1, 2299496095453439016L, var3);
            case 4:
               return b<"g">(var1, 2299706618679159416L, var3);
            default:
               throw b<"w">(this, var2, 2299160262923206869L, var3);
         }
      } catch (Pl var5) {
         throw b<"í">(var5, 2299747177417483556L, var3);
      }
   }

   public f3 l(qT var1, int var2) {
      long var3 = a ^ 58177108984403L;

      try {
         switch (var2) {
            case 0:
               return b<"g">(var1, -8724098032606215003L, var3);
            case 1:
               return b<"g">(var1, -8724178554671192577L, var3);
            case 2:
               return b<"g">(var1, -8727655581744419986L, var3);
            case 3:
               return b<"g">(var1, -8724990383807159085L, var3);
            case 4:
               return b<"g">(var1, -8723590859737998380L, var3);
            case 5:
               return b<"g">(var1, -8724437926628825153L, var3);
            case 6:
               return b<"g">(var1, -8723828637686046759L, var3);
            case 7:
               return b<"g">(var1, -8724109171418086168L, var3);
            case 8:
               return b<"g">(var1, -8724360281555330677L, var3);
            default:
               throw b<"w">(this, var2, -8724920744913699889L, var3);
         }
      } catch (Pl var5) {
         throw b<"í">(var5, -8724580139041702878L, var3);
      }
   }

   public qT N() {
      return new qT();
   }

   static {
      long var9 = a ^ 70639661059487L;
      long var11 = var9 ^ 7587481943866L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[15];
      int var5 = 0;
      String var4 = "\u0091\u0093G·\u007fJcnä³Ôã \u0086\u0000\u008f\u0010\u0011\u0013trN\u0098Î7í¹·÷bAÈå\u0010Íù$K\u0018¡øøcJ\u0088~ûï(e \u0080:\u0094\u000b»\u0084Ñ|ì\u0087hÒ\u0082£d³ÁI\u008f«[6MID\u0095\u001c9\u0089@Ò\u001b\u0010\f\u0080©¨\u008fà°ÓÕ\u000ekTÀRâ\u0082 <\u0018\u0018\u000b$È°ó\u009aæ(üá\u008d \u0012,ø,K.ofkî Ýè\u001c\u008aì» 8§\u0001 rÀ*\u0098ñ\u0001iw]1¾x\u0085\u0001è::\u0083ÅÖ%A2\u001a\u0094q\u001c\u0018 \u0005\n\u009dÍ\u0004\u0017\u0018è.«RçÔ¢Ï3cAá\u0005`\u000bé;ödûÖ±ù%Ç\u00106C2\u009c§S\u0004:L\u0014¼ã\u00805\u0003H\u0010Òí¶åV\u0015äs;!\u0092k\u0092UX! /\u0096à!Q5\u0091ßÞ\fjÅ\u0010ßÞc[G\u0002_¹OÀ±\u0097Ã&\u0085\"\u0085ÌÝ\u0010t\u0086~ºì¸Â\u000fV¯\u0017)Ìnã4\u0010è\u009fÆAÈFÓÚ\u008eÊ\\\u0005J&bC";
      int var6 = "\u0091\u0093G·\u007fJcnä³Ôã \u0086\u0000\u008f\u0010\u0011\u0013trN\u0098Î7í¹·÷bAÈå\u0010Íù$K\u0018¡øøcJ\u0088~ûï(e \u0080:\u0094\u000b»\u0084Ñ|ì\u0087hÒ\u0082£d³ÁI\u008f«[6MID\u0095\u001c9\u0089@Ò\u001b\u0010\f\u0080©¨\u008fà°ÓÕ\u000ekTÀRâ\u0082 <\u0018\u0018\u000b$È°ó\u009aæ(üá\u008d \u0012,ø,K.ofkî Ýè\u001c\u008aì» 8§\u0001 rÀ*\u0098ñ\u0001iw]1¾x\u0085\u0001è::\u0083ÅÖ%A2\u001a\u0094q\u001c\u0018 \u0005\n\u009dÍ\u0004\u0017\u0018è.«RçÔ¢Ï3cAá\u0005`\u000bé;ödûÖ±ù%Ç\u00106C2\u009c§S\u0004:L\u0014¼ã\u00805\u0003H\u0010Òí¶åV\u0015äs;!\u0092k\u0092UX! /\u0096à!Q5\u0091ßÞ\fjÅ\u0010ßÞc[G\u0002_¹OÀ±\u0097Ã&\u0085\"\u0085ÌÝ\u0010t\u0086~ºì¸Â\u000fV¯\u0017)Ìnã4\u0010è\u009fÆAÈFÓÚ\u008eÊ\\\u0005J&bC"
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
                     w = new kX(var11);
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

                  var4 = "\u0090ú\u001fÊ\u0015ÉyÜ]\u000eÙ¹jèÏõÁQ9\u0096Mm:b?(Õõ\u0013!»§\u0018ÿú\u001fµI\u0088;3\u0006\u0001(\u0017\u0007üÊz_Tõ³\rÉz×";
                  var6 = "\u0090ú\u001fÊ\u0015ÉyÜ]\u000eÙ¹jèÏõÁQ9\u0096Mm:b?(Õõ\u0013!»§\u0018ÿú\u001fµI\u0088;3\u0006\u0001(\u0017\u0007üÊz_Tõ³\rÉz×".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 8471;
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
         throw new RuntimeException("a/kX", var11);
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
         throw new RuntimeException("a/kX" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 60;
         case 1 -> 39;
         case 2 -> 32;
         case 3 -> 25;
         case 4 -> 12;
         case 5 -> 44;
         case 6 -> 63;
         case 7 -> 15;
         case 8 -> 0;
         case 9 -> 19;
         case 10 -> 37;
         case 11 -> 24;
         case 12 -> 55;
         case 13 -> 3;
         case 14 -> 35;
         case 15 -> 7;
         case 16 -> 50;
         case 17 -> 16;
         case 18 -> 36;
         case 19 -> 20;
         case 20 -> 34;
         case 21 -> 23;
         case 22 -> 49;
         case 23 -> 6;
         case 24 -> 46;
         case 25 -> 28;
         case 26 -> 17;
         case 27 -> 4;
         case 28 -> 54;
         case 29 -> 59;
         case 30 -> 21;
         case 31 -> 27;
         case 32 -> 9;
         case 33 -> 13;
         case 34 -> 1;
         case 35 -> 52;
         case 36 -> 42;
         case 37 -> 53;
         case 38 -> 22;
         case 39 -> 41;
         case 40 -> 61;
         case 41 -> 38;
         case 42 -> 8;
         case 43 -> 5;
         case 44 -> 33;
         case 45 -> 18;
         case 46 -> 62;
         case 47 -> 2;
         case 48 -> 26;
         case 49 -> 11;
         case 50 -> 47;
         case 51 -> 57;
         case 52 -> 40;
         case 53 -> 14;
         case 54 -> 45;
         case 55 -> 43;
         case 56 -> 31;
         case 57 -> 30;
         case 58 -> 29;
         case 59 -> 58;
         case 60 -> 10;
         case 61 -> 48;
         case 62 -> 56;
         default -> 51;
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
      f[0] = ">hrp";
      f[1] = "x1N6";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "]o)\u0018";
      f[4] = ">\u001ck\u000fpc5\u0013z@\u0017a0\u0018e!+{\u001b\u001b_\u0001+a0\u000eX\u0016=j$\tt\u00010";
      f[5] = "/D\u001dO";
      f[6] = " VVT";
      f[7] = "h9@G";
      f[8] = "`m\b\u007f";
      f[9] = "\u0012\u001fC\u0011";
      f[10] = "^\u0019RN";
      f[11] = "n(Cd";
      f[12] = "e*Kf";
      f[13] = "\u0002\u001ddCr\u0013\t\u0012u\f\u0013\u001d\u0002\u0019qV";
      f[14] = " @^h\b!m\t\u001f\u0015\r\u0018(IQy\u0006|)ECml#(T\u001ci\nqmXX\u0015";
      f[15] = "_\u0002n<%w\u0001\u001b5~\u001f[dLa9ehTA18p";
      f[16] = "v{N(\ru(b\u0015j7~M5A-Mj}8\u0011,X";
      f[17] = "Kj'\u001dT\u001e\u0010i/@o\u0016{ 3KWT\n{0C\n";
      f[18] = "\u007f\r1\u007f\u0005TnO0\u000f9{\u0002\u000e03ALxYs4D";
      f[19] = "\u000bgt!c4U~/cY\u00060){$#+\u0000$+%6";
      f[20] = "HU~\u0012\u001a\u007fY\u0017\u007fb&|5U-\u001c\u001dpRTt\u0006X";
      f[21] = "{KJs?\u00186\u0002\u000b\u000e2!wNS~4\u001a{Y\nq[\u001c7UEa`\u0010 \fJ\u000e";
      f[22] = "b\u001a,'\u001a6<\u0003we \u0004&hpw\u001a>4X}'\u001b+";
      f[23] = "\u0010V2n(TNOi,\u0012^+\u0018=khK\u001b\u0015mj}";
      f[24] = "W~q,\u0006@\u001a70Q$y\u001b8>!\u0018\u001a\nz?Q";
      f[25] = "Ai\u00062NgP+\u0007BrN<iU<Ih[h\f&\f";
      f[26] = ";J\u0003d\t\u0019*\b\u0002\u00145\u0005FJPj\u000e\u0016!K\tpK";
      f[27] = "]\"\u0015\u0018\u001eU\u0003;NZ$Hfl\u001a\u001d^JVaJ\u001cK";
      f[28] = "\u000b)B'.n\u001akCW\u00124v)\u0011))a\u0011(H3l";
      f[29] = "t{h\u0014B\u001b92)iy\"|rg\u0005LF}~u\u0011&\u0019|o*\u0015@K9cni";
      f[30] = "_\u000bg\u00056W\u0004\boX\rIoAsS5\u001d\u001e\u001ap[h";
      f[31] = "r)/yM\u0007,0t;w$Ig |\r\u0018yjp}\u0018";
      f[32] = "t%b;{c9l#F{Z8c-6e9)!,F&+51w\"'''%\u001d|s:\u007f?x?t(x]";
      f[33] = "XIks\u001f#\u0006P01%0c\u0007dv_<S\n4wJ";
      f[34] = "\u0015E5S~TX\ft.dmY\u0003z^`\u000eHA{.#\u001cTQ J\"\u0010FEJ\u0011e\u0002[_#P%\nZ=";
      f[35] = "5\u001fVs\u007fHk\u0006\r1E}\u000eR\u0007)$\u0001iQU2&";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, kX.class.getClassLoader());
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
            var12 = f(968614598805813L, 0L);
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
            var23 = f(968614598805813L, 0L);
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
            var23 = f(968614598805813L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'g' && var8 != 193 && var8 != 'k' && var8 != 'S') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'w') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 237) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'g') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 193) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'k') {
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
         throw new RuntimeException("a/kX" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
