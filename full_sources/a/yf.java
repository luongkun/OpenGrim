package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class yf {
   public static final String e;
   public static final String M;
   public static final int C;
   public static final int V;
   public static final int h;
   public static final int T;
   public static final int O;
   public static final int UG;
   public static final int L;
   public static final int R;
   public static final int B;
   public static final int Uy;
   public static final int U0;
   public static final int b;
   public static final int F;
   public static final int U6;
   public static final int UD;
   public static final int k;
   public static final int Uf;
   public static final int Ue;
   public static final int Uk;
   public static final int UO;
   public static final int UU;
   public static final int Ul;
   public static final int g;
   public static final int UJ;
   public static final int E;
   public static final int K;
   public static final int Ux;
   public static final int S;
   public static final int s;
   public static final int m;
   public static final int UL;
   public static final int c;
   public static final int Ua;
   public static final int j;
   public static final int H;
   public static final int U1;
   public static final int p;
   public static final int l;
   public static final int Y;
   public static final int G;
   public static final int r;
   public static final int Uw;
   public static final int UT;
   public static final int UH;
   public static final int UQ;
   public static final int Uh;
   public static final int Uj;
   public static final int Ub;
   public static final int n;
   public static final int UY;
   public static final int U3;
   public static final int Uv;
   public static final int y;
   public static final int A;
   public static final int J;
   public static final int Ud;
   public static final int a;
   public static final int U5;
   public static final int f;
   public static final int U4;
   public static final int Z;
   public static final int P;
   public static final int US;
   public static final int D;
   public static final int U;
   public static final int d;
   public static final int u;
   public static final int U2;
   public static final int t;
   public static final int X;
   public static final int q;
   public static final int UF;
   public static final int UZ;
   public static final int x;
   public static final int Ut;
   public static final int Uu;
   public static final int z;
   public static final int Up;
   public static final int I;
   public static final int Ug;
   public static final int Q;
   public static final int W;
   public static final int i;
   public static final int N;
   public static final int UE;
   public static final int o;
   public static final int w;
   public static final int UK;
   public static final int UI;
   public static final int UC;
   public static final int v;
   private static String[] UA;
   private static final Object[] ab = new Object[7];
   private static final String[] bb = new String[7];

   public static void f(String[] var0) {
      UA = var0;
   }

   public static String[] S() {
      return UA;
   }

   static {
      long var20 = odd.xS(MethodHandles.lookup().lookupClass()) ^ 105897263436644L;
      a();
      if (a<"î">(-5316758451378207358L, var20) == null) {
         a<"î">(new String[2], -5316540808151330915L, var20);
      }

      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)(var20 << var13 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var11 = new String[2];
      int var17 = 0;
      String var16 = "<ÉÇ\u0012¼\u008c#í\b¡j\u0084\u0085È=Zî";
      int var18 = "<ÉÇ\u0012¼\u008c#í\b¡j\u0084\u0085È=Zî".length();
      char var15 = '\b';
      int var14 = -1;

      while (true) {
         byte[] var19 = var12.doFinal(var16.substring(++var14, var14 + var15).getBytes("ISO-8859-1"));
         String var30 = a(var19).intern();
         int var10001 = -1;
         var11[var17++] = var30;
         if ((var14 += var15) >= var18) {
            e = var11[1];
            M = var11[0];
            Cipher var1;
            var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var2 = 1; var2 < 8; var2++) {
               var10003[var2] = (byte)(var20 << var2 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var0 = new long[54];
            int var4 = 0;
            String var5 = "\u000b\u007f?\u000e}P3A\fË\u0088ñ\u0092`eÞÊ©\u0089 A´*¶³X*T\r\u001fM\u0082ñ 1©þíëFHsõÜøábnþËVLG®Ê/Íø¬F\u0094U¥Ô\u0001ROaè5\tPé4ü\u0095ºÞÁd\u001aÄuRãá\u000e,Fb\u0018x<×\u0001I\u009a\u0086C\u000bØNÁ\u008c@\rkÎî[xgÖj\u0095\u001dà1BP(çºÚ4u$\u001bj\u000bËÿ \f\u0002Ó\u0080\u0011X\u0088I4f+\u001e»vü\u009aýz\u009c\u009f$-¼À½éÂô\u0080Z\u001f\rv¹a\u0013\u0098Yò\u0091\u0095\u0086´e^¦E\u009caVÚf\u0002\u0097\u009fÍ\u001dÖÙ\u0001ªÈ¸>ic\u008e\u0099¾!°+pqùÐÿõ¹r\u0000¹>\f2Þ)Ù\u0090F¶Áy\u008eY¼J\u001cÅ\u0019ô§´\u0013_\u008f¢á\u0005\u008fh<5³\u0011\u0011*ë,\u0098¡ï³\\n$\u0080½élhël\u0094\u0085½´\u008f(\t8ÒÉÂÕ\u0090H\u0080O\\ñ\u008fK3\u001cÚ\fÑ\t¨X¢¬Rê[×{ruþ\u009c¼@æ X\u0082\u001cç\u008c\u0016K@Â\u0097;\u0086\u000b&\u009c\u0017ó\u0016%\u009eI©\u0082¡\u0090®\u0086È\u0093\u009b0\u0083\u0098z\u0081\u0084¢\u0093Ý<{ª¥.«þ\u001f9\u0007»&\u0089N\u009d\u0093g\u000eËÉ;Dª¨\u0087ý¿\u000bvn\\\u001aa¡\\ö\"¾\u0099\u0092(1\u0011ÁµuE\u0083±çÁvä\u000e\u008d\u0086ã.\u000f\u000e\u008a]\u0018\u0018\u0083^\u0091Q";
            int var6 = "\u000b\u007f?\u000e}P3A\fË\u0088ñ\u0092`eÞÊ©\u0089 A´*¶³X*T\r\u001fM\u0082ñ 1©þíëFHsõÜøábnþËVLG®Ê/Íø¬F\u0094U¥Ô\u0001ROaè5\tPé4ü\u0095ºÞÁd\u001aÄuRãá\u000e,Fb\u0018x<×\u0001I\u009a\u0086C\u000bØNÁ\u008c@\rkÎî[xgÖj\u0095\u001dà1BP(çºÚ4u$\u001bj\u000bËÿ \f\u0002Ó\u0080\u0011X\u0088I4f+\u001e»vü\u009aýz\u009c\u009f$-¼À½éÂô\u0080Z\u001f\rv¹a\u0013\u0098Yò\u0091\u0095\u0086´e^¦E\u009caVÚf\u0002\u0097\u009fÍ\u001dÖÙ\u0001ªÈ¸>ic\u008e\u0099¾!°+pqùÐÿõ¹r\u0000¹>\f2Þ)Ù\u0090F¶Áy\u008eY¼J\u001cÅ\u0019ô§´\u0013_\u008f¢á\u0005\u008fh<5³\u0011\u0011*ë,\u0098¡ï³\\n$\u0080½élhël\u0094\u0085½´\u008f(\t8ÒÉÂÕ\u0090H\u0080O\\ñ\u008fK3\u001cÚ\fÑ\t¨X¢¬Rê[×{ruþ\u009c¼@æ X\u0082\u001cç\u008c\u0016K@Â\u0097;\u0086\u000b&\u009c\u0017ó\u0016%\u009eI©\u0082¡\u0090®\u0086È\u0093\u009b0\u0083\u0098z\u0081\u0084¢\u0093Ý<{ª¥.«þ\u001f9\u0007»&\u0089N\u009d\u0093g\u000eËÉ;Dª¨\u0087ý¿\u000bvn\\\u001aa¡\\ö\"¾\u0099\u0092(1\u0011ÁµuE\u0083±çÁvä\u000e\u008d\u0086ã.\u000f\u000e\u008a]\u0018\u0018\u0083^\u0091Q"
               .length();
            byte var3 = 0;

            label36:
            while (true) {
               var10001 = var3;
               var3 += 8;
               byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
               long[] var25 = var0;
               var10001 = var4++;
               long var33 = (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L;
               byte var36 = -1;

               while (true) {
                  long var8 = var33;
                  byte[] var10 = var1.doFinal(
                     new byte[]{
                        (byte)(var8 >>> 56),
                        (byte)(var8 >>> 48),
                        (byte)(var8 >>> 40),
                        (byte)(var8 >>> 32),
                        (byte)(var8 >>> 24),
                        (byte)(var8 >>> 16),
                        (byte)(var8 >>> 8),
                        (byte)var8
                     }
                  );
                  long var38 = (var10[0] & 255L) << 56
                     | (var10[1] & 255L) << 48
                     | (var10[2] & 255L) << 40
                     | (var10[3] & 255L) << 32
                     | (var10[4] & 255L) << 24
                     | (var10[5] & 255L) << 16
                     | (var10[6] & 255L) << 8
                     | var10[7] & 255L;
                  switch (var36) {
                     case 0:
                        var25[var10001] = var38;
                        if (var3 >= var6) {
                           UY = (int)var0[20];
                           Uv = (int)var0[53];
                           U2 = (int)var0[0];
                           Y = (int)var0[10];
                           Ut = (int)var0[39];
                           k = (int)var0[30];
                           UC = (int)var0[27];
                           L = (int)var0[48];
                           Ua = (int)var0[30];
                           D = (int)var0[7];
                           R = (int)var0[34];
                           UZ = (int)var0[13];
                           Ub = (int)var0[9];
                           s = (int)var0[4];
                           W = (int)var0[5];
                           m = (int)var0[41];
                           l = (int)var0[31];
                           x = (int)var0[45];
                           UL = (int)var0[31];
                           Up = (int)var0[21];
                           I = (int)var0[34];
                           N = (int)var0[38];
                           Ue = (int)var0[3];
                           p = (int)var0[30];
                           U0 = (int)var0[31];
                           UI = (int)var0[33];
                           E = (int)var0[30];
                           UU = (int)var0[3];
                           V = (int)var0[30];
                           U = (int)var0[14];
                           UF = (int)var0[35];
                           UK = (int)var0[44];
                           Ux = (int)var0[10];
                           h = (int)var0[52];
                           b = (int)var0[10];
                           UO = (int)var0[31];
                           UD = (int)var0[41];
                           U5 = (int)var0[15];
                           t = (int)var0[43];
                           O = (int)var0[50];
                           UQ = (int)var0[8];
                           A = (int)var0[22];
                           g = (int)var0[31];
                           K = (int)var0[31];
                           Z = (int)var0[12];
                           B = (int)var0[38];
                           z = (int)var0[37];
                           c = (int)var0[3];
                           Uy = (int)var0[30];
                           a = (int)var0[42];
                           o = (int)var0[40];
                           F = (int)var0[8];
                           G = (int)var0[8];
                           r = (int)var0[4];
                           US = (int)var0[6];
                           Uf = (int)var0[18];
                           Ud = (int)var0[26];
                           Uk = (int)var0[30];
                           UT = (int)var0[31];
                           d = (int)var0[28];
                           Uu = (int)var0[25];
                           Ul = (int)var0[30];
                           U1 = (int)var0[3];
                           Uj = (int)var0[41];
                           i = (int)var0[51];
                           Q = (int)var0[23];
                           S = (int)var0[8];
                           P = (int)var0[24];
                           u = (int)var0[48];
                           q = (int)var0[16];
                           UH = (int)var0[10];
                           n = (int)var0[46];
                           j = (int)var0[3];
                           w = (int)var0[2];
                           v = (int)var0[47];
                           C = (int)var0[19];
                           f = (int)var0[29];
                           T = (int)var0[30];
                           UJ = (int)var0[3];
                           Uw = (int)var0[30];
                           Uh = (int)var0[4];
                           J = (int)var0[52];
                           y = (int)var0[17];
                           UE = (int)var0[36];
                           X = (int)var0[11];
                           H = (int)var0[30];
                           U4 = (int)var0[1];
                           Ug = (int)var0[32];
                           UG = (int)var0[17];
                           U3 = (int)var0[49];
                           U6 = (int)var0[4];
                           return;
                        }
                        break;
                     default:
                        var25[var10001] = var38;
                        if (var3 < var6) {
                           continue label36;
                        }

                        var5 = "DI\u0098ß4ªîlÈ\u0082\u0093\u0015R\u008egé";
                        var6 = "DI\u0098ß4ªîlÈ\u0082\u0093\u0015R\u008egé".length();
                        var3 = 0;
                  }

                  byte var29 = var3;
                  var3 += 8;
                  var7 = var5.substring(var29, var3).getBytes("ISO-8859-1");
                  var25 = var0;
                  var10001 = var4++;
                  var33 = (var7[0] & 255L) << 56
                     | (var7[1] & 255L) << 48
                     | (var7[2] & 255L) << 40
                     | (var7[3] & 255L) << 32
                     | (var7[4] & 255L) << 24
                     | (var7[5] & 255L) << 16
                     | (var7[6] & 255L) << 8
                     | var7[7] & 255L;
                  var36 = 0;
               }
            }
         }

         var15 = var16.charAt(var14);
      }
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

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (bb[var4] != null) {
         return var4;
      }

      Object var5 = ab[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 13;
         case 1 -> 33;
         case 2 -> 22;
         case 3 -> 32;
         case 4 -> 25;
         case 5 -> 49;
         case 6 -> 42;
         case 7 -> 21;
         case 8 -> 10;
         case 9 -> 52;
         case 10 -> 16;
         case 11 -> 4;
         case 12 -> 31;
         case 13 -> 56;
         case 14 -> 43;
         case 15 -> 53;
         case 16 -> 7;
         case 17 -> 44;
         case 18 -> 11;
         case 19 -> 54;
         case 20 -> 0;
         case 21 -> 20;
         case 22 -> 63;
         case 23 -> 46;
         case 24 -> 41;
         case 25 -> 18;
         case 26 -> 35;
         case 27 -> 36;
         case 28 -> 3;
         case 29 -> 1;
         case 30 -> 2;
         case 31 -> 19;
         case 32 -> 30;
         case 33 -> 14;
         case 34 -> 8;
         case 35 -> 27;
         case 36 -> 9;
         case 37 -> 5;
         case 38 -> 34;
         case 39 -> 17;
         case 40 -> 58;
         case 41 -> 47;
         case 42 -> 6;
         case 43 -> 12;
         case 44 -> 48;
         case 45 -> 15;
         case 46 -> 37;
         case 47 -> 59;
         case 48 -> 55;
         case 49 -> 62;
         case 50 -> 57;
         case 51 -> 40;
         case 52 -> 29;
         case 53 -> 50;
         case 54 -> 60;
         case 55 -> 26;
         case 56 -> 51;
         case 57 -> 24;
         case 58 -> 45;
         case 59 -> 28;
         case 60 -> 39;
         case 61 -> 61;
         case 62 -> 38;
         default -> 23;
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

      bb[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      ab[0] = "\u0015H^b";
      ab[1] = "\u000e\u0015yS\u001aS{5r\\\u000b\u001c\u0006-a[\u0002Un";
      ab[2] = "Us\u007f.D\u000b St!UD]Kg&\\\r5";
      ab[3] = void.class;
      bb[3] = "java/lang/Void";
      ab[4] = "7\u0019r\u0010\f9<\u0016c_m77\u001dg\u0005";
      ab[5] = "co.R\u0002Fi`)63%7~<D\n\u001f2ik_h";
      ab[6] = "Q:\u0000\r:{[5\u0007i>\u0018\u0005+\u0012\u001b2\"\u0000<E\u0000P\"\u00020\u0002\u0005/{W1\u0003i";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = ab[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(bb[var4], false, yf.class.getClassLoader());
            ab[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = b(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = ab[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = bb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            ab[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  ab[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(348076349434762L, 0L);
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = b(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = ab[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = bb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = a(var23, var10, var15, var13, var14);
         if (var26 != null) {
            ab[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(348076349434762L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = b(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  ab[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(348076349434762L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 255 && var8 != 'Z' && var8 != 219 && var8 != 232) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)ab[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 196) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 238) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)ab[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 255) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'Z') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 219) {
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

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/yf" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
