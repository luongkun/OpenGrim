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

public class Zi extends Z2<qX> {
   public static final Zi A;
   private static final long a = odd.XL(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[34];
   private static final String[] g = new String[34];

   private Zi(char var1, int var2, int var3) {
      long var4 = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      super(
         new C7(
            a<"n">(20611, 7210517966374489350L ^ var4),
            List.of(
               new rr(a<"n">(9236, 5587047377853725077L ^ var4), new lR(b<"Å">(-7805053944390571376L, var4), null, false), false),
               new rr(
                  a<"n">(29889, 197974358797838657L ^ var4),
                  new lR(b<"Å">(-7805379609299300893L, var4), a<"n">(10217, 2892971807688374895L ^ var4), true),
                  false
               ),
               new rr(a<"n">(17731, 8653847911322900686L ^ var4), new lR(b<"Å">(-7805053944390571376L, var4), null, false), false)
            ),
            List.of(
               new Bn(a<"n">(5271, 4654701658488080656L ^ var4), null),
               new Bn(a<"n">(13218, 4087399979920043561L ^ var4), null),
               new Bn(a<"n">(25871, 7063976249321158789L ^ var4), null),
               new Bn(a<"n">(30910, 8222849424764691773L ^ var4), null),
               new Bn(a<"n">(24990, 5744222713152076823L ^ var4), null),
               new Bn(a<"n">(8773, 807431707107377089L ^ var4), null),
               new Bn(a<"n">(28387, 8004556593049170795L ^ var4), null),
               new Bn(a<"n">(32261, 5534066921603195783L ^ var4), null)
            )
         ),
         qX.class
      );
   }

   @Override
   public List<_A<?>> d() {
      long var1 = a ^ 67530569841789L;
      return List.of(b<"Å">(8627703848210455548L, var1));
   }

   public My K(qX var1, int var2) {
      long var3 = a ^ 140568424994110L;

      try {
         switch (var2) {
            case 0:
               return b<"Z">(var1, -2381510544588206851L, var3);
            case 1:
               return b<"Z">(var1, -2378973978677420174L, var3);
            case 2:
               return b<"Z">(var1, -2379900937169914567L, var3);
            default:
               throw b<"P">(this, var2, -2377968591362297639L, var3);
         }
      } catch (Pl var5) {
         throw b<"Á">(var5, -2378365717039359759L, var3);
      }
   }

   public f3 E(qX var1, int var2) {
      long var3 = a ^ 54266260804679L;

      try {
         switch (var2) {
            case 0:
               return b<"Z">(var1, -2340167453047196231L, var3);
            case 1:
               return b<"Z">(var1, -2340396593051982083L, var3);
            case 2:
               return b<"Z">(var1, -2340064774499446137L, var3);
            case 3:
               return b<"Z">(var1, -2340501021731174213L, var3);
            case 4:
               return b<"Z">(var1, -2339692220266153131L, var3);
            case 5:
               return b<"Z">(var1, -2340556827689733691L, var3);
            case 6:
               return b<"Z">(var1, -2339788097499386622L, var3);
            case 7:
               return b<"Z">(var1, -2339674827423876927L, var3);
            default:
               throw b<"P">(this, var2, -2340622624065855123L, var3);
         }
      } catch (Pl var5) {
         throw b<"Á">(var5, -2339876771444434552L, var3);
      }
   }

   public qX X() {
      return new qX();
   }

   static {
      long var9 = a ^ 37667850716125L;
      long var10001 = var9 ^ 99631611121783L;
      int var11 = (int)((var9 ^ 99631611121783L) >>> 48);
      int var12 = (int)((var9 ^ 99631611121783L) << 16 >>> 32);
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
      String var4 = "¬Óñ\u0002\u001aÍ¨ñ\bØ°\\îH¼;Y{ðHo5\"È\u0010#Pæ\u000eé2Ö\u008a+\u009d(-ó/³\\ Eá\u009e\u0006¤\u00ad^G9íKo\t\u0084\u008d¦\u009e¹\u0099ä\u0013Ö(A¨k\u0096\u001b\u0083:èç\u0010Jáû«\u009a*\u0089~sÇm\u0004}\u0017\u0015\u0000\u0010/-Ï\u0000ö\u0091èE\u008c\u0089\u0007¯\"Ê;l rÛ$±\u0083Ì·£Ô\u0006\u00ad\u0088ábÍÒZQKQ®÷\u008e\u009c¥jM~G8\u00adl\u0010y è;fÇQ\u0002äï\u008b\u008d\u0085\u0018\b\u00ad\u0010\u0098\u001da>Äd.\u0095cø\u0019ë\u000b&60 MB:±À»dGíd*v\u001f\u0093cx|2Ñ[)nÆ@;@¯ªÌÎ\r\u0080 \u0014D»·ý\u0012\u001dK\u0005ë²,\u0007êßÇHrz&{ãc\u0089¬õ\u0000\u009a÷fÉX ÌFÊ¿\u008ev\u0002\u0092©òælÙr\u0081\u00854\u008d%ò\u00adW\u0016¥\u0088bÞ¬9ä-×";
      int var6 = "¬Óñ\u0002\u001aÍ¨ñ\bØ°\\îH¼;Y{ðHo5\"È\u0010#Pæ\u000eé2Ö\u008a+\u009d(-ó/³\\ Eá\u009e\u0006¤\u00ad^G9íKo\t\u0084\u008d¦\u009e¹\u0099ä\u0013Ö(A¨k\u0096\u001b\u0083:èç\u0010Jáû«\u009a*\u0089~sÇm\u0004}\u0017\u0015\u0000\u0010/-Ï\u0000ö\u0091èE\u008c\u0089\u0007¯\"Ê;l rÛ$±\u0083Ì·£Ô\u0006\u00ad\u0088ábÍÒZQKQ®÷\u008e\u009c¥jM~G8\u00adl\u0010y è;fÇQ\u0002äï\u008b\u008d\u0085\u0018\b\u00ad\u0010\u0098\u001da>Äd.\u0095cø\u0019ë\u000b&60 MB:±À»dGíd*v\u001f\u0093cx|2Ñ[)nÆ@;@¯ªÌÎ\r\u0080 \u0014D»·ý\u0012\u001dK\u0005ë²,\u0007êßÇHrz&{ãc\u0089¬õ\u0000\u009a÷fÉX ÌFÊ¿\u008ev\u0002\u0092©òælÙr\u0081\u00854\u008d%ò\u00adW\u0016¥\u0088bÞ¬9ä-×"
         .length();
      char var3 = 24;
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
                     A = new Zi((char)var11, var12, var13);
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

                  var4 = "ñ\\Áâñlß\u007f»óíP7\n\u0003%½)\u0004\u008bh¶|\u0010©Åa\u0016[ïUm\u00103eà\u0092íç\\Âuq\u0097\nõ\u0080ÈÖ";
                  var6 = "ñ\\Áâñlß\u007f»óíP7\n\u0003%½)\u0004\u008bh¶|\u0010©Åa\u0016[ïUm\u00103eà\u0092íç\\Âuq\u0097\nõ\u0080ÈÖ".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 3627;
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
         throw new RuntimeException("a/Zi", var11);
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
         throw new RuntimeException("a/Zi" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 52;
         case 1 -> 41;
         case 2 -> 44;
         case 3 -> 4;
         case 4 -> 16;
         case 5 -> 19;
         case 6 -> 14;
         case 7 -> 59;
         case 8 -> 37;
         case 9 -> 22;
         case 10 -> 0;
         case 11 -> 15;
         case 12 -> 47;
         case 13 -> 29;
         case 14 -> 53;
         case 15 -> 21;
         case 16 -> 27;
         case 17 -> 3;
         case 18 -> 43;
         case 19 -> 48;
         case 20 -> 11;
         case 21 -> 42;
         case 22 -> 61;
         case 23 -> 32;
         case 24 -> 13;
         case 25 -> 46;
         case 26 -> 62;
         case 27 -> 31;
         case 28 -> 24;
         case 29 -> 25;
         case 30 -> 34;
         case 31 -> 50;
         case 32 -> 57;
         case 33 -> 20;
         case 34 -> 26;
         case 35 -> 60;
         case 36 -> 51;
         case 37 -> 7;
         case 38 -> 56;
         case 39 -> 8;
         case 40 -> 63;
         case 41 -> 28;
         case 42 -> 40;
         case 43 -> 18;
         case 44 -> 6;
         case 45 -> 58;
         case 46 -> 12;
         case 47 -> 30;
         case 48 -> 10;
         case 49 -> 49;
         case 50 -> 2;
         case 51 -> 36;
         case 52 -> 33;
         case 53 -> 23;
         case 54 -> 55;
         case 55 -> 54;
         case 56 -> 39;
         case 57 -> 38;
         case 58 -> 45;
         case 59 -> 1;
         case 60 -> 17;
         case 61 -> 5;
         case 62 -> 9;
         default -> 35;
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
      f[0] = "D\u001e-\u0003";
      f[1] = "\noWL";
      f[2] = "J\rYe";
      f[3] = int.class;
      g[3] = "java/lang/Integer";
      f[4] = "\u00156aG\"\u0014\u001e9p\bE\u0016\u001b2oiy\f01UIy\u0016\u001b$R^o\u001d\u000f#~Ib";
      f[5] = "#99\u001f";
      f[6] = "i\u0007G4";
      f[7] = ".N42";
      f[8] = "{D4*";
      f[9] = "DSt.";
      f[10] = "l4%\u001e";
      f[11] = "{j*\u001c";
      f[12] = "~A\u000bR";
      f[13] = "\u001apjt\u001b'\u0011\u007f{;z)\u001at\u007fa";
      f[14] = "IXyKOO\u0006\u0007$\u00146HyQ\u007fK\t[\u0014\u001e \u0016V";
      f[15] = "xD\u001c\u0013\"ys\u0013\u0004*\u000e\u0015\u001c\u0004\u001dIbunN\u000eJ";
      f[16] = "\u0018!3\u0011:\u0000Y%!\u0012\u0003 %}nF}\u0002O# In";
      f[17] = "P0l'\u0018f\u00114~$!aml1p_d\u00072\u007f\u007fL";
      f[18] = "rv~\"Mr9.1!2sB\"*pPu:ir?S";
      f[19] = "v*w`#L)#\"/RwL(%+8O4`#qc(vlvb,\u0013t\"k(R";
      f[20] = ">-+Nq-\u007f)9MH\u0013\u0003qv\u00196/i/8\u0016%";
      f[21] = "#15Mx\u0013|8`\u0002\t\u001e\u00192<Ff\u001d#j6Apw\"l\"RcMzf%D\t";
      f[22] = "Hl+X\u0005_\th9[<a\n\u000ey\u000f\r_\td'A\u0002L";
      f[23] = "%ZK{q8d^YxH>\u0018\u0006\u0016,6:rXX#%";
      f[24] = "\u0001t\u001f\u0013\u0019>^}J\\h;;vMX\u0002=C>K\u0002YZ\u00012\u001e\u0011\u0016a\u0003|\u0003[h";
      f[25] = "~;7>3\u0016!2bqB?Dga2{\u000etl6*BHz81):\u0000|bjN}O$<9<>\u0000$n[";
      f[26] = "y7\u0004\u0018Gw83\u0016\u001b~fDkYO\u0000u.5\u0017@\u0013";
      f[27] = "\u0019\u0000\u0000\u0018j0X\u0004\u0012\u001bS\u001f$\\]O-2N\u0002\u0013@>";
      f[28] = "\tdaS\u0019K\u00023yj5Ambz\b\u0001\u0002\u0015&v\u0010\u001c";
      f[29] = "vzhSa+7~zPX4K&5\u0004&)!x{\u000b5";
      f[30] = "\u001f'\u0000uk`@.U:\u001aG%{Vy#x\u0015p\u0001a\u001a>\u001b$\u0006bbv\u001d~]\u0005$8E~\u0006{~4A#l";
      f[31] = "F\bs'EO\rP<$:}v\\'uXH\u000e\u0017\u007f:[";
      f[32] = "0X\u001aG?\u0006q\\\bD\u0006?\r@\u000bB:D\u007f\n\u0018A";
      f[33] = "#6$Mb2|?q\u0002\u0013\u0006\u0019jrA**)a%Y\u0013";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, Zi.class.getClassLoader());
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
            var12 = f(963700591503978L, 0L);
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
            var23 = f(963700591503978L, 0L);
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
            var23 = f(963700591503978L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'Z' && var8 != 'H' && var8 != 197 && var8 != 'x') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'P') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 193) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Z') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'H') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 197) {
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
         throw new RuntimeException("a/Zi" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
