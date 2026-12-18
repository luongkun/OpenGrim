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

public class Zj extends Z2<qy> {
   public static final Zj Z;
   private static final long a = odd.qM(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[35];
   private static final String[] g = new String[35];

   private Zj(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"d">(11605, 1933561109780484428L ^ var1),
            List.of(
               new rr(a<"d">(27252, 5485801867612755562L ^ var1), new lR(b<"Ì">(-2681621981367187317L, var1), null, false), false),
               new rr(a<"d">(28660, 8606935955509449707L ^ var1), new lR(b<"Ì">(-2680655528695399696L, var1), null, false), false),
               new rr(a<"d">(24709, 6635837745028701336L ^ var1), new lR(b<"Ì">(-2679866364244989662L, var1), null, false), false),
               new rr(a<"d">(3850, 6977597220751897370L ^ var1), new lR(b<"Ì">(-2680655528695399696L, var1), null, false), false)
            ),
            List.of(
               new Bn(a<"d">(8449, 1244653481588546836L ^ var1), null),
               new Bn(a<"d">(4315, 1525465454759963849L ^ var1), null),
               new Bn(a<"d">(30270, 3840591243600103981L ^ var1), null),
               new Bn(a<"d">(7158, 5847898385872185313L ^ var1), null),
               new Bn(a<"d">(23307, 728407190288869146L ^ var1), null),
               new Bn(a<"d">(11207, 2900940409062545363L ^ var1), null),
               new Bn(a<"d">(188, 1917736174174567594L ^ var1), null),
               new Bn(a<"d">(6046, 3499194128762268546L ^ var1), null)
            )
         ),
         qy.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My y(qy var1, int var2) {
      long var3 = a ^ 10381683290839L;

      try {
         switch (var2) {
            case 0:
               return b<"j">(var1, -2888130661278702021L, var3);
            case 1:
               return b<"j">(var1, -2887977425651370084L, var3);
            case 2:
               return b<"j">(var1, -2888192101239721542L, var3);
            case 3:
               return b<"j">(var1, -2889556192318343856L, var3);
            default:
               throw b<"ö">(this, var2, -2889740184422623804L, var3);
         }
      } catch (Pl var5) {
         throw b<"¤">(var5, -2889975048847578399L, var3);
      }
   }

   public f3 h(qy var1, int var2) {
      long var3 = a ^ 112068632172956L;

      try {
         switch (var2) {
            case 0:
               return b<"j">(var1, 8983720125917590650L, var3);
            case 1:
               return b<"j">(var1, 8984603924604889637L, var3);
            case 2:
               return b<"j">(var1, 8983523005360216004L, var3);
            case 3:
               return b<"j">(var1, 8984304709931940431L, var3);
            case 4:
               return b<"j">(var1, 8984150867176009071L, var3);
            case 5:
               return b<"j">(var1, 8984531582879630976L, var3);
            case 6:
               return b<"j">(var1, 8984044433121744900L, var3);
            case 7:
               return b<"j">(var1, 8984086279915177456L, var3);
            default:
               throw b<"ö">(this, var2, 8983598618230275905L, var3);
         }
      } catch (Pl var5) {
         throw b<"¤">(var5, 8984632453230166442L, var3);
      }
   }

   public qy e() {
      return new qy();
   }

   static {
      long var9 = a ^ 23135552560349L;
      long var11 = var9 ^ 85180492187158L;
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
      String var4 = "?|l\u008ab×S\rÃ¼Æ3\u000f\u000f\u0003L \u00853\u0019\b\u009f@K·ÖPÞ\u0096Í[4Òm\u0007`ãâvÓnÿ\u0089±.\u0095ð\u0086Ú\u00182Ü%,Æ®ÿOÝ \u0089ÖZ\u0018\u001e¼¦Ã\u0001æ\u009bx&`\u0018#,\u0015&Up\"ï\u0016dÎ\u0013rq\u00ad\u0004\u0014\u0019\bÜtá\u001ao\u0018õ{«W)\u0092\u0082\u0002b/È¸zUçãñq´\u0098WB8\u008f\u0010_\u001fØÃ1*üº)\u008fL\u008dBøä¯\u0018Ú«ç\u0096¼Aò\u0006(\b0Üf·\u009aÓ\u0094\u0017ø«qGà`\u0018\u0018è·d\u0081Ö\u009e= szà\u001dqJC+=¶¶V\u00ad÷\u0082 \u0083âcÜ\u0018\t\u0096Ð@¹&ôMÛH\u0016)\u001dp\u0085?(û{<S)¶:[{P\u0010OéLucP9s\u009f9\u000fÎ¿ÛÂã\u0010äÄ2\u0083\u008bM<Õá\u0011ØP3åU\u009e";
      int var6 = "?|l\u008ab×S\rÃ¼Æ3\u000f\u000f\u0003L \u00853\u0019\b\u009f@K·ÖPÞ\u0096Í[4Òm\u0007`ãâvÓnÿ\u0089±.\u0095ð\u0086Ú\u00182Ü%,Æ®ÿOÝ \u0089ÖZ\u0018\u001e¼¦Ã\u0001æ\u009bx&`\u0018#,\u0015&Up\"ï\u0016dÎ\u0013rq\u00ad\u0004\u0014\u0019\bÜtá\u001ao\u0018õ{«W)\u0092\u0082\u0002b/È¸zUçãñq´\u0098WB8\u008f\u0010_\u001fØÃ1*üº)\u008fL\u008dBøä¯\u0018Ú«ç\u0096¼Aò\u0006(\b0Üf·\u009aÓ\u0094\u0017ø«qGà`\u0018\u0018è·d\u0081Ö\u009e= szà\u001dqJC+=¶¶V\u00ad÷\u0082 \u0083âcÜ\u0018\t\u0096Ð@¹&ôMÛH\u0016)\u001dp\u0085?(û{<S)¶:[{P\u0010OéLucP9s\u009f9\u000fÎ¿ÛÂã\u0010äÄ2\u0083\u008bM<Õá\u0011ØP3åU\u009e"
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
                     Z = new Zj(var11);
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

                  var4 = "q¹éUPqÇ\u0086Êð-AÆ^!l\u0018\u0085èÙ\u000eÃÇ®\u0010Ý¶\u00adÇ£'ë£¹\u008b\u008eÁ\u0013@oõ";
                  var6 = "q¹éUPqÇ\u0086Êð-AÆ^!l\u0018\u0085èÙ\u000eÃÇ®\u0010Ý¶\u00adÇ£'ë£¹\u008b\u008eÁ\u0013@oõ".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 9950;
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
         throw new RuntimeException("a/Zj", var11);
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
         throw new RuntimeException("a/Zj" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 9;
         case 1 -> 1;
         case 2 -> 42;
         case 3 -> 52;
         case 4 -> 39;
         case 5 -> 49;
         case 6 -> 44;
         case 7 -> 10;
         case 8 -> 60;
         case 9 -> 2;
         case 10 -> 35;
         case 11 -> 5;
         case 12 -> 51;
         case 13 -> 24;
         case 14 -> 62;
         case 15 -> 26;
         case 16 -> 18;
         case 17 -> 47;
         case 18 -> 23;
         case 19 -> 59;
         case 20 -> 55;
         case 21 -> 30;
         case 22 -> 57;
         case 23 -> 45;
         case 24 -> 25;
         case 25 -> 40;
         case 26 -> 38;
         case 27 -> 27;
         case 28 -> 22;
         case 29 -> 32;
         case 30 -> 54;
         case 31 -> 37;
         case 32 -> 48;
         case 33 -> 43;
         case 34 -> 16;
         case 35 -> 19;
         case 36 -> 7;
         case 37 -> 21;
         case 38 -> 29;
         case 39 -> 6;
         case 40 -> 14;
         case 41 -> 11;
         case 42 -> 3;
         case 43 -> 53;
         case 44 -> 15;
         case 45 -> 46;
         case 46 -> 61;
         case 47 -> 8;
         case 48 -> 36;
         case 49 -> 34;
         case 50 -> 50;
         case 51 -> 17;
         case 52 -> 33;
         case 53 -> 41;
         case 54 -> 63;
         case 55 -> 13;
         case 56 -> 28;
         case 57 -> 4;
         case 58 -> 12;
         case 59 -> 0;
         case 60 -> 56;
         case 61 -> 58;
         case 62 -> 31;
         default -> 20;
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
      f[0] = "#0bg";
      f[1] = "Iz\u001f\u0017";
      f[2] = "R\u0019\u00115";
      f[3] = "UtrF";
      f[4] = int.class;
      g[4] = "java/lang/Integer";
      f[5] = "RA\u0019$gYYN\bk\u0000[\\E\u0017\n<AwF-*<[\\S*=*PHT\u0006*'";
      f[6] = ";\u001c E";
      f[7] = "\n\u001d\u0010l";
      f[8] = "g\u0007U,";
      f[9] = "\u00129\tm";
      f[10] = "}1|F";
      f[11] = "\f\u0007n$";
      f[12] = "/#\u0011`";
      f[13] = "w\u0011g7r0|\u001evx\u0013>w\u0015r\"";
      f[14] = "^_=5\u000boQ\u001a>S:\u0003^_=5\u000boQ\u001a>";
      f[15] = "#Q{vj\u0000,YfIJ:jR,ps\u0002!^|&";
      f[16] = "KsH^%T\u001abQ\f\\_q&QC3C\u0000s_P6>JdB_g\u0005\u0018#BP\\";
      f[17] = "4&B\\%';cA:0K4&B\\%';cA";
      f[18] = "4'\u00173\u0017\u0010;/\n\f\u0010*}$@5\u000e\u00126(\u0010c";
      f[19] = "\u0013\u001b)^V\u0003B\n0\f/\u0018)H?XP\u0012Y\u0004zSFi\u0013\u00041]R\u0018F\n\"X/YO\u0004qN\u0015\u0002BM*2";
      f[20] = "Fx>Kp\n\u0017i'\u0019\t\r|+(Mv\u001b\fgmF``";
      f[21] = ",h|d@Y`-wr;hI\u0017(|V\u0014.vx`ZC";
      f[22] = "#B\bU0\u001b,J\u0015j\u000e!jA_S)\u0019!M\u000f\u0005";
      f[23] = "\u001ao\u0019\u0004N,\u0015g\u0004;pij2\u0019\u000b\tqRy\u0015[_";
      f[24] = "2\u0019\u000fx\u000f/=\u0011\u0012G\t\u0015{\u001aX~\u0016-0\u0016\b(";
      f[25] = "\u001d\u0016\u0014)\u0010]L\u0007\r{iW'E\u0002/\u0016LW\tG$\u00007\u001d\t\f*\u0014FH\u0007\u001f/i\t\u001f\u0004F?\u001bG]\u000b\u0000E";
      f[26] = "\u0016,c(sm\u0019$~\u0017bW_/4.jo\u0014#dx";
      f[27] = "u&QRuE$7H\u0000\fpOsHOcR>&F\\f/t1[S7\u0014&v[\\\f";
      f[28] = "p78^BE\u007fr;8A)p78^BE\u007fr;";
      f[29] = "[N@M-=TF]r\u0002\u0007\u0012M\u0017K4?YAG\u001d";
      f[30] = "E\\q!\u000ejJTl\u001e\u0011P\f_&'\u0017hGSvq";
      f[31] = " \u001a\u001cs)\u0002q\u000b\u0005!P\u0001\u001aIJv?\u000bkNE{,h&J\u001cp3\u0019!E\u0011cP";
      f[32] = "v\u0011tj88:T\u007f|C\t)n!/$5;\u000bax|+";
      f[33] = "S>TpG\f\\6IO~6\u0013fN>FX\u0018;H\u007f";
      f[34] = "M^ppx2\u0001\u001b{f\u0003\u0003\u0017!$hn\u007fO@ttb(";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, Zj.class.getClassLoader());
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
            var12 = f(979228533393682L, 0L);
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
            var23 = f(979228533393682L, 0L);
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
            var23 = f(979228533393682L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'j' && var8 != 'I' && var8 != 204 && var8 != 'w') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 246) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 164) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'j') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'I') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 204) {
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
         throw new RuntimeException("a/Zj" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
