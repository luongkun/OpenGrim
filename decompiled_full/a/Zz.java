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

public class Zz extends Z2<qt> {
   public static final Zz u;
   private static final long a = odd.pJ(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[34];
   private static final String[] g = new String[34];

   private Zz(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"y">(421, 207593730729930584L ^ var1),
            List.of(
               new rr(
                  a<"y">(10678, 6370314832470361920L ^ var1), new lR(b<"Ü">(6360859188694387934L, var1), a<"y">(6737, 305924260440405163L ^ var1), true), false
               ),
               new rr(a<"y">(24711, 6273321263575404152L ^ var1), new lR(b<"Ü">(6362014052874613739L, var1), null, false), false),
               new rr(a<"y">(8299, 1644846102847147678L ^ var1), new lR(b<"Ü">(6362014052874613739L, var1), null, false), false)
            ),
            List.of(
               new Bn(a<"y">(24111, 8142911534009004243L ^ var1), null),
               new Bn(a<"y">(20222, 4807632839611129869L ^ var1), null),
               new Bn(a<"y">(28307, 7608865938669076577L ^ var1), null),
               new Bn(a<"y">(13935, 7516680368054622353L ^ var1), null),
               new Bn(a<"y">(2208, 4478675244324382289L ^ var1), null),
               new Bn(a<"y">(32189, 6786675606634763085L ^ var1), null),
               new Bn(a<"y">(10727, 8865860867974186771L ^ var1), null),
               new Bn(a<"y">(18356, 6044334545791035715L ^ var1), null)
            )
         ),
         qt.class
      );
   }

   @Override
   public List<_A<?>> d() {
      long var1 = a ^ 56624646935209L;
      return List.of(b<"Ü">(8628089771251831642L, var1));
   }

   public My x(qt var1, int var2) {
      long var3 = a ^ 130631840056271L;

      try {
         switch (var2) {
            case 0:
               return b<"Ø">(var1, 7411481097995064554L, var3);
            case 1:
               return b<"Ø">(var1, 7410222565469386938L, var3);
            case 2:
               return b<"Ø">(var1, 7411033646002587960L, var3);
            default:
               throw b<"z">(this, var2, 7411321171190290821L, var3);
         }
      } catch (Pl var5) {
         throw b<"ê">(var5, 7410751242668120558L, var3);
      }
   }

   public f3 I(qt var1, int var2) {
      long var3 = a ^ 127604503379994L;

      try {
         switch (var2) {
            case 0:
               return b<"Ø">(var1, -6554716174871834266L, var3);
            case 1:
               return b<"Ø">(var1, -6553683249494313683L, var3);
            case 2:
               return b<"Ø">(var1, -6554831643807638352L, var3);
            case 3:
               return b<"Ø">(var1, -6553417661614845828L, var3);
            case 4:
               return b<"Ø">(var1, -6553556909676478331L, var3);
            case 5:
               return b<"Ø">(var1, -6553804047793737008L, var3);
            case 6:
               return b<"Ø">(var1, -6553275868594082357L, var3);
            case 7:
               return b<"Ø">(var1, -6553031372384123919L, var3);
            default:
               throw b<"z">(this, var2, -6553338765752326625L, var3);
         }
      } catch (Pl var5) {
         throw b<"ê">(var5, -6553506854248359365L, var3);
      }
   }

   public qt w() {
      return new qt();
   }

   static {
      long var9 = a ^ 67421535434716L;
      long var11 = var9 ^ 117864074719122L;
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
      String var4 = "\u0005©ìæ\u008aN\u0010Ó~Ç¯f\u0090ÒX\u0018\u0010\u0003\u0086Ö®Ë\u009e\u009b»\u009a\u0002¨Ý\u0018ºÁï\u0018\bÇ\u009fåB4íÀO}UE à«[i¼Ni\\F\u0098¸\u0010âÔZz\u000f#\u008fì8eAn\u0002Ê©Á\u0018Ç%N*\u0087\u000f\u0006\u00025u#SëTÙ¦.;è h\u001c`6\u0018<\u0013\u008f\u008aÎ(êÂÿr{õµ\u0083ª\u0012\u0092\u0013\u001fÖá¿³\u0016 ¯ïsC&-¤Ô-\u009cìc\u0099Ì\u000e\\É\u0014Î=x\u0094\u0002lÈ\u001d\u0007\u0011\u0001D4ò\u0018®¥÷ç\u00872\u008dÌ·Æ\u0088\u0016\u0096°ÃíO*\u001eËÉ\u0084\u0086M\u0018'®êÄêsàQ÷ Æd\u000b ½ö\u0090<âBX+Zö\u0018\n\u0088*hÆ¹¹ï\r¡G\b·©ýÐ\u0013Y\u0018tÎ\u008dÁO\u0010}ãá\u007f\u0000®û*5,\u008b\u0014Î\\×\r";
      int var6 = "\u0005©ìæ\u008aN\u0010Ó~Ç¯f\u0090ÒX\u0018\u0010\u0003\u0086Ö®Ë\u009e\u009b»\u009a\u0002¨Ý\u0018ºÁï\u0018\bÇ\u009fåB4íÀO}UE à«[i¼Ni\\F\u0098¸\u0010âÔZz\u000f#\u008fì8eAn\u0002Ê©Á\u0018Ç%N*\u0087\u000f\u0006\u00025u#SëTÙ¦.;è h\u001c`6\u0018<\u0013\u008f\u008aÎ(êÂÿr{õµ\u0083ª\u0012\u0092\u0013\u001fÖá¿³\u0016 ¯ïsC&-¤Ô-\u009cìc\u0099Ì\u000e\\É\u0014Î=x\u0094\u0002lÈ\u001d\u0007\u0011\u0001D4ò\u0018®¥÷ç\u00872\u008dÌ·Æ\u0088\u0016\u0096°ÃíO*\u001eËÉ\u0084\u0086M\u0018'®êÄêsàQ÷ Æd\u000b ½ö\u0090<âBX+Zö\u0018\n\u0088*hÆ¹¹ï\r¡G\b·©ýÐ\u0013Y\u0018tÎ\u008dÁO\u0010}ãá\u007f\u0000®û*5,\u008b\u0014Î\\×\r"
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
                     u = new Zz(var11);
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

                  var4 = "\u0000\u0084e¸R6¤\u0090\b°Ø\u00ad\u007f`\u001eê`\u0001\u009cÓMðÃß\u0010Y\f\u0004ç\t±\nñª&\u0002ÙPôÑ²";
                  var6 = "\u0000\u0084e¸R6¤\u0090\b°Ø\u00ad\u007f`\u001eê`\u0001\u009cÓMðÃß\u0010Y\f\u0004ç\t±\nñª&\u0002ÙPôÑ²".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 14008;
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
         throw new RuntimeException("a/Zz", var11);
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
         throw new RuntimeException("a/Zz" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 5;
         case 1 -> 38;
         case 2 -> 33;
         case 3 -> 43;
         case 4 -> 22;
         case 5 -> 13;
         case 6 -> 51;
         case 7 -> 50;
         case 8 -> 49;
         case 9 -> 37;
         case 10 -> 7;
         case 11 -> 1;
         case 12 -> 14;
         case 13 -> 24;
         case 14 -> 41;
         case 15 -> 0;
         case 16 -> 11;
         case 17 -> 48;
         case 18 -> 32;
         case 19 -> 46;
         case 20 -> 40;
         case 21 -> 60;
         case 22 -> 9;
         case 23 -> 58;
         case 24 -> 39;
         case 25 -> 23;
         case 26 -> 20;
         case 27 -> 36;
         case 28 -> 34;
         case 29 -> 42;
         case 30 -> 57;
         case 31 -> 63;
         case 32 -> 8;
         case 33 -> 3;
         case 34 -> 53;
         case 35 -> 2;
         case 36 -> 27;
         case 37 -> 17;
         case 38 -> 26;
         case 39 -> 16;
         case 40 -> 28;
         case 41 -> 52;
         case 42 -> 31;
         case 43 -> 44;
         case 44 -> 55;
         case 45 -> 10;
         case 46 -> 56;
         case 47 -> 30;
         case 48 -> 4;
         case 49 -> 25;
         case 50 -> 62;
         case 51 -> 61;
         case 52 -> 19;
         case 53 -> 47;
         case 54 -> 18;
         case 55 -> 59;
         case 56 -> 45;
         case 57 -> 35;
         case 58 -> 12;
         case 59 -> 54;
         case 60 -> 21;
         case 61 -> 15;
         case 62 -> 6;
         default -> 29;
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
      f[0] = "\u000b;\u001fN";
      f[1] = "#^s1";
      f[2] = "l\u000bl\u0005";
      f[3] = "@*6T";
      f[4] = int.class;
      g[4] = "java/lang/Integer";
      f[5] = "ItETq=B{T\u001b\u0016?GpKz*%lsqZ*?GfvM<4SaZZ1";
      f[6] = "(E\u00185";
      f[7] = "X\u001eCS";
      f[8] = "Z\nYB";
      f[9] = "(g\u0000\f";
      f[10] = "r%\u001aZ";
      f[11] = "Xb B";
      f[12] = "\rnk$";
      f[13] = "\"\u001aoY,/)\u0015~\u0016M!\"\u001ezL";
      f[14] = "#`6P\tR%d*.=;18!N\u0013V$c4";
      f[15] = "J\f\u0011@;?L\b\r>(VXT\u0006^!;M\u000f\u0013";
      f[16] = ":f\u0013/.Qye\r}_T\u0006 \bud\\zc\u000bk6";
      f[17] = "\fm\u000b|\u001a7O4A`{\u00076oJpKdM*\u0010oDX\r1\u001cs\t?\f2\u001dd{";
      f[18] = "sDW\u0003fz0\u001d\u001d\u001f\u0007jI@]\u00078d#\u0004OGf\u0015";
      f[19] = "\u0012oaG(CV}!\u0019YVE\u001e$\u001eeQD/tD(X";
      f[20] = "U95:<lS=)D\u0016\u0005Ga\"$&hR:7";
      f[21] = "a3\u00105C<$+^8=\u001b\\nO`W8&+W.Z";
      f[22] = "giFio\u007f$0\fu\u000e`]mLm1a7)^-o\u0010fjO'2k#0P(\u000e./a_-5r&hG\u0017";
      f[23] = "C\u0001^\u0019%\u0015E\u0005Bg\u000f\u0003 \u0019\n\u0015/\fM\fQ\u0000";
      f[24] = "Q)j2z:W-vLhSCq},`>V*h";
      f[25] = ".\u0003i\u00157wmZ#\tVq\u0014\u0000vR3#$Jt\u0015g\u0018.^+\u000em(d\\lZV";
      f[26] = "\u001dl7*2<\u001bh+T7U\u000f4 4(8\u001ao5";
      f[27] = "7\u000b\u0011%\u001aftR[9{h\r\tP)K5vL\n6D\t6W\u0006*\tn7T\u0007={";
      f[28] = "7\u0004\u001eqdS1\u0000\u0002\u000f_:%\\\to~W0\u0007\u001c";
      f[29] = "LH;\tF$\bZ{W71(9qY^.KHpZQ/";
      f[30] = "}*#\u001a\u0016\u001b{.?d\u001dror4\u0004\f\u001fz)!";
      f[31] = "\n(\u0018\u0014t\fIqR\b\u0015\"0,\u0012\u0010*\u0012Zh\u0000Ptc\u000b+\u0011Z)\u0018Nq\u000eU\u0015]Nc_\u0007j[Hz\u001ej";
      f[32] = "<'H7\u000f)\u007f$Ve~\u001f\u0000aSmE$|\"Ps\u0017";
      f[33] = "yc`pJ1\u007fg|\u000egX*eln\u001a)+fco";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, Zz.class.getClassLoader());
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
            var12 = f(953801239942378L, 0L);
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
            var23 = f(953801239942378L, 0L);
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
            var23 = f(953801239942378L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 216 && var8 != 'V' && var8 != 220 && var8 != 'k') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'z') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 234) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 216) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'V') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 220) {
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
         throw new RuntimeException("a/Zz" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
