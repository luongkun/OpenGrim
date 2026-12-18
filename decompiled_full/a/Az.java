package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import lombok.Generated;

public class Az extends Aa {
   private final AG I;
   private final bN H;
   private final bN R;
   private final AG N;
   private static final long c = odd.jE(MethodHandles.lookup().lookupClass());
   private static final String e;
   private static final long[] q;
   private static final ConcurrentMap s;
   private static final Map t;

   public Az(xr var1) {
      long var2 = c ^ 51822235149312L;
      super(
         var1,
         N9.N(
            new int[]{
               c<"y">(6531, 8906181796369694943L ^ var2),
               c<"y">(22466, 8824174846299524761L ^ var2),
               c<"y">(29535, 8683103107572296197L ^ var2),
               c<"y">(15918, 4408099785753601913L ^ var2),
               c<"y">(15918, 4408099785753601913L ^ var2)
            }
         )
      );
      int[] var10003 = new int[c<"y">(3293, 4199916596179998100L ^ var2)];
      var10003[0] = c<"y">(12629, 1232042194896922650L ^ var2);
      var10003[1] = c<"y">(15069, 5346274377259852702L ^ var2);
      var10003[2] = c<"y">(22384, 5244057191569051194L ^ var2);
      var10003[3] = c<"y">(28982, 207562374106277986L ^ var2);
      var10003[4] = c<"y">(44, 2970443974754277741L ^ var2);
      var10003[5] = c<"y">(19946, 3608292302079481012L ^ var2);
      var10003[c<"y">(9559, 4546140975484091394L ^ var2)] = c<"y">(27075, 1105430311016591516L ^ var2);
      var10003[c<"y">(20833, 120292021686257715L ^ var2)] = c<"y">(22466, 8824174846299524761L ^ var2);
      var10003[c<"y">(29373, 4002237613969828843L ^ var2)] = c<"y">(27075, 1105430311016591516L ^ var2);
      var10003[c<"y">(4010, 2600310396830783223L ^ var2)] = c<"y">(14338, 1190098410922549595L ^ var2);
      this.I = new AG(N9.N(var10003)).<AG>w(od.Z(0.0F, 0.0F, 0.0F, 0.0F)).F(false);
      var10003 = new int[c<"y">(12138, 6266757134383429164L ^ var2)];
      var10003[0] = c<"y">(17751, 7458509815057505303L ^ var2);
      var10003[1] = c<"y">(15069, 5346274377259852702L ^ var2);
      var10003[2] = c<"y">(23030, 6629227788933775539L ^ var2);
      var10003[3] = c<"y">(27682, 3412444419625350506L ^ var2);
      var10003[4] = c<"y">(28982, 207562374106277986L ^ var2);
      var10003[5] = c<"y">(44, 2970443974754277741L ^ var2);
      var10003[c<"y">(9559, 4546140975484091394L ^ var2)] = c<"y">(32162, 735740583518790889L ^ var2);
      var10003[c<"y">(20833, 120292021686257715L ^ var2)] = c<"y">(22384, 5244057191569051194L ^ var2);
      var10003[c<"y">(29373, 4002237613969828843L ^ var2)] = c<"y">(23030, 6629227788933775539L ^ var2);
      var10003[c<"y">(4010, 2600310396830783223L ^ var2)] = c<"y">(22466, 8824174846299524761L ^ var2);
      var10003[c<"y">(3293, 4199916596179998100L ^ var2)] = c<"y">(6723, 7867929482348299024L ^ var2);
      this.H = new bN(N9.N(var10003)).N(1.0).j(-180.0).B(180.0).F(-45.0).P(e);
      var10003 = new int[c<"y">(1117, 5145030453736086796L ^ var2)];
      var10003[0] = c<"y">(17751, 7458509815057505303L ^ var2);
      var10003[1] = c<"y">(15069, 5346274377259852702L ^ var2);
      var10003[2] = c<"y">(23030, 6629227788933775539L ^ var2);
      var10003[3] = c<"y">(27682, 3412444419625350506L ^ var2);
      var10003[4] = c<"y">(28982, 207562374106277986L ^ var2);
      var10003[5] = c<"y">(44, 2970443974754277741L ^ var2);
      var10003[c<"y">(9559, 4546140975484091394L ^ var2)] = c<"y">(27783, 1299182328378455511L ^ var2);
      var10003[c<"y">(20833, 120292021686257715L ^ var2)] = c<"y">(22384, 5244057191569051194L ^ var2);
      var10003[c<"y">(29373, 4002237613969828843L ^ var2)] = c<"y">(28982, 207562374106277986L ^ var2);
      var10003[c<"y">(4010, 2600310396830783223L ^ var2)] = c<"y">(6723, 7867929482348299024L ^ var2);
      var10003[c<"y">(3293, 4199916596179998100L ^ var2)] = c<"y">(22384, 5244057191569051194L ^ var2);
      var10003[c<"y">(12138, 6266757134383429164L ^ var2)] = c<"y">(15918, 4408099785753601913L ^ var2);
      var10003[c<"y">(13116, 6306908535954090610L ^ var2)] = c<"y">(15069, 5346274377259852702L ^ var2);
      var10003[c<"y">(14538, 1049710532431225234L ^ var2)] = c<"y">(28982, 207562374106277986L ^ var2);
      var10003[c<"y">(10075, 1072117573590203926L ^ var2)] = c<"y">(16467, 5033076682389412113L ^ var2);
      this.R = new bN(N9.N(var10003)).N(1.0).j(0.0).B(100.0).F(0.0);
      var10003 = new int[c<"y">(12138, 6266757134383429164L ^ var2)];
      var10003[0] = c<"y">(7067, 8650579394468250335L ^ var2);
      var10003[1] = c<"y">(6723, 7867929482348299024L ^ var2);
      var10003[2] = c<"y">(27486, 8660254983390949913L ^ var2);
      var10003[3] = c<"y">(6723, 7867929482348299024L ^ var2);
      var10003[4] = c<"y">(22466, 8824174846299524761L ^ var2);
      var10003[5] = c<"y">(44, 2970443974754277741L ^ var2);
      var10003[c<"y">(9559, 4546140975484091394L ^ var2)] = c<"y">(19946, 3608292302079481012L ^ var2);
      var10003[c<"y">(20833, 120292021686257715L ^ var2)] = c<"y">(27075, 1105430311016591516L ^ var2);
      var10003[c<"y">(29373, 4002237613969828843L ^ var2)] = c<"y">(22466, 8824174846299524761L ^ var2);
      var10003[c<"y">(4010, 2600310396830783223L ^ var2)] = c<"y">(27075, 1105430311016591516L ^ var2);
      var10003[c<"y">(3293, 4199916596179998100L ^ var2)] = c<"y">(14338, 1190098410922549595L ^ var2);
      this.N = new AG(N9.N(var10003)).<AG>w(od.Z(255.0F, 255.0F, 255.0F, 204.0F)).F(false);
      this.d().F(50.0);
      this.l().j(1.0).F(20.0);
      this.v().F(0.0);
      this.m().F(30.0);
      this.V(this.E());
      this.u(this.I, this.H, this.R, this.N);
   }

   public void Z(a9 var1) {
      ia.N()
         .z()
         .m(
            var1,
            new yl(this.d().O(), this.l().O(), this.h().O(), this.v().O(), C0b.k(this.I.C()).u(), this.H.O(), this.R.O(), C0b.k(this.N.C()).u(), this.m().O())
         );
   }

   @Generated
   public AG E() {
      return this.I;
   }

   @Generated
   public bN a() {
      return this.H;
   }

   @Generated
   public bN K() {
      return this.R;
   }

   @Generated
   public AG O() {
      return this.N;
   }

   static {
      long var11 = c ^ 71782563112338L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal("t¡\u0089?ô¿\u0003\u0010".getBytes("ISO-8859-1"));
      String var22 = b(var15).intern();
      int var10001 = -1;
      e = var22;
      t = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[31];
      int var3 = 0;
      String var4 = "\u009bÚP\u009bsAçw\u0007°ñ>Q k|Þ\u008c^\u0016m\u001f1\u001e\u0005VÝcÊÞ½pA©øX,\u008b¤*ÍD\u001dÌ\u0090\rk\u0006³ÍöUÖÑ%óøT ;dê\u009d\u0081\t!%AÄ<\u0080Ê\u000eç³×¡\u009b½sã\u0001þ\u0094\u0090s\u008cU\u008aÉ\u0098³\u008aKD\u0096\u0011L\u0011<\u000bÞ\u008füvZ\u001b\u001fµw\u0093\u0007ä }ÊE\\\u0083«\u0007¸ò\u001dyà¾\u0018\u0010Äè»dZ\u0081¶^¯\u008a\u00840a@\u0089 Ð\u0014¶!\u0019¹`\u0017G}{Þ\u0088Çè\u001d#!\u000b=l£\u008etv±Æý\u001aÇ\u008eª\u001fþáü¹Û1Å\u00816Ú$m\u0089«l©\u008eï`PxpU\u0096Ì\u0083>\u009ct1Bw\u009bJ·×\u0095×\u0017lÙYS\u009azG4ï\u001f\t#\u001e\u000e\u0019";
      int var5 = "\u009bÚP\u009bsAçw\u0007°ñ>Q k|Þ\u008c^\u0016m\u001f1\u001e\u0005VÝcÊÞ½pA©øX,\u008b¤*ÍD\u001dÌ\u0090\rk\u0006³ÍöUÖÑ%óøT ;dê\u009d\u0081\t!%AÄ<\u0080Ê\u000eç³×¡\u009b½sã\u0001þ\u0094\u0090s\u008cU\u008aÉ\u0098³\u008aKD\u0096\u0011L\u0011<\u000bÞ\u008füvZ\u001b\u001fµw\u0093\u0007ä }ÊE\\\u0083«\u0007¸ò\u001dyà¾\u0018\u0010Äè»dZ\u0081¶^¯\u008a\u00840a@\u0089 Ð\u0014¶!\u0019¹`\u0017G}{Þ\u0088Çè\u001d#!\u000b=l£\u008etv±Æý\u001aÇ\u008eª\u001fþáü¹Û1Å\u00816Ú$m\u0089«l©\u008eï`PxpU\u0096Ì\u0083>\u009ct1Bw\u009bJ·×\u0095×\u0017lÙYS\u009azG4ï\u001f\t#\u001e\u000e\u0019"
         .length();
      byte var2 = 0;

      label29:
      while (true) {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var18 = var6;
         var10001 = var3++;
         long var24 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var27 = -1;

         while (true) {
            long var8 = var24;
            byte[] var10 = var0.doFinal(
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
            long var29 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var27) {
               case 0:
                  var18[var10001] = var29;
                  if (var2 >= var5) {
                     q = var6;
                     s = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var18[var10001] = var29;
                  if (var2 < var5) {
                     continue label29;
                  }

                  var4 = "\u009e¶8G\u0080\u0088ÎRÜþThqy8ç";
                  var5 = "\u009e¶8G\u0080\u0088ÎRÜþThqy8ç".length();
                  var2 = 0;
            }

            byte var21 = var2;
            var2 += 8;
            var7 = var4.substring(var21, var2).getBytes("ISO-8859-1");
            var18 = var6;
            var10001 = var3++;
            var24 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var27 = 0;
         }
      }
   }

   private static String b(byte[] var0) {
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

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 916;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = s.get(var14);
      if (var10000 != null) {
         return (Integer)var10000;
      }

      byte[] var4 = new byte[]{
         (byte)(var1 >>> 56),
         (byte)(var1 >>> 48),
         (byte)(var1 >>> 40),
         (byte)(var1 >>> 32),
         (byte)(var1 >>> 24),
         (byte)(var1 >>> 16),
         (byte)(var1 >>> 8),
         (byte)var1
      };
      long var5 = q[var3];
      byte[] var7 = new byte[]{
         (byte)(var5 >>> 56),
         (byte)(var5 >>> 48),
         (byte)(var5 >>> 40),
         (byte)(var5 >>> 32),
         (byte)(var5 >>> 24),
         (byte)(var5 >>> 16),
         (byte)(var5 >>> 8),
         (byte)var5
      };
      Long var8 = Thread.currentThread().threadId();
      Object[] var9 = (Object[])t.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            t.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/Az", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = s.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int b(int var0, long var1, int var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = c(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("b", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Az" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
