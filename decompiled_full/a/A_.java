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
import lombok.Generated;

public class A_ extends AI {
   private final AG p;
   private final bN q;
   private final bN K;
   private final bN w;
   private final bN v;
   private final bN Z;
   private final bN Q;
   private final bN T;
   private static final long a = odd.nE(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] i = new Object[13];
   private static final String[] j = new String[13];

   public A_(xr var1) {
      long var2 = a ^ 61184146968845L;
      c<"T">(-2424366078851312004L, var2);
      super(
         var1,
         N9.N(
            new int[]{
               b<"v">(23457, 7841095807206781877L ^ var2),
               b<"v">(18944, 5863489944077230613L ^ var2),
               b<"v">(23489, 3690357028852003806L ^ var2),
               b<"v">(16658, 1714272509226772741L ^ var2),
               b<"v">(18225, 7373127875035000630L ^ var2)
            }
         )
      );
      this.p = new AG(
            N9.N(
               new int[]{
                  b<"v">(5758, 659856831706119776L ^ var2),
                  b<"v">(3560, 4360766443910997491L ^ var2),
                  b<"v">(29944, 2070866236058459379L ^ var2),
                  b<"v">(3560, 4360766443910997491L ^ var2),
                  b<"v">(18225, 7373127875035000630L ^ var2)
               }
            )
         )
         .<AG>w(od.Z(25.0F, 76.0F, 178.0F, 255.0F))
         .F(false);
      int[] var10004 = new int[b<"v">(11796, 6737805937264100869L ^ var2)];
      var10004[0] = b<"v">(590, 626353047086672452L ^ var2);
      var10004[1] = b<"v">(29944, 2070866236058459379L ^ var2);
      var10004[2] = b<"v">(3560, 4360766443910997491L ^ var2);
      var10004[3] = b<"v">(26099, 5066064480629313022L ^ var2);
      var10004[4] = b<"v">(24483, 5341466641724307373L ^ var2);
      var10004[5] = b<"v">(27046, 465464395103388095L ^ var2);
      var10004[b<"v">(22286, 7786593641468034844L ^ var2)] = b<"v">(30037, 7753321700672920904L ^ var2);
      var10004[b<"v">(111, 2944701084728535147L ^ var2)] = b<"v">(16658, 1714272509226772741L ^ var2);
      var10004[b<"v">(22551, 491799627902677014L ^ var2)] = b<"v">(16658, 1714272509226772741L ^ var2);
      var10004[b<"v">(8417, 2267029713946773737L ^ var2)] = b<"v">(1570, 8189220365545975329L ^ var2);
      this.q = new bN(N9.N(var10004)).N(0.1).j(0.1).B(5.0).F(1.0);

      try {
         int[] var10003 = new int[b<"v">(11796, 6737805937264100869L ^ var2)];
         var10003[0] = b<"v">(590, 626353047086672452L ^ var2);
         var10003[1] = b<"v">(29944, 2070866236058459379L ^ var2);
         var10003[2] = b<"v">(3560, 4360766443910997491L ^ var2);
         var10003[3] = b<"v">(26099, 5066064480629313022L ^ var2);
         var10003[4] = b<"v">(24483, 5341466641724307373L ^ var2);
         var10003[5] = b<"v">(27046, 465464395103388095L ^ var2);
         var10003[b<"v">(22286, 7786593641468034844L ^ var2)] = b<"v">(11161, 412290388546421663L ^ var2);
         var10003[b<"v">(111, 2944701084728535147L ^ var2)] = b<"v">(18944, 5863489944077230613L ^ var2);
         var10003[b<"v">(22551, 491799627902677014L ^ var2)] = b<"v">(29944, 2070866236058459379L ^ var2);
         var10003[b<"v">(8417, 2267029713946773737L ^ var2)] = b<"v">(16658, 1714272509226772741L ^ var2);
         this.K = new bN(N9.N(var10003)).N(0.5).j(1.0).B(10.0).F(3.0);
         var10003 = new int[b<"v">(2504, 1717210853051212234L ^ var2)];
         var10003[0] = b<"v">(23457, 7841095807206781877L ^ var2);
         var10003[1] = b<"v">(18944, 5863489944077230613L ^ var2);
         var10003[2] = b<"v">(14544, 8436714326731133128L ^ var2);
         var10003[3] = b<"v">(16658, 1714272509226772741L ^ var2);
         var10003[4] = b<"v">(24483, 5341466641724307373L ^ var2);
         var10003[5] = b<"v">(27400, 6998624368911827713L ^ var2);
         var10003[b<"v">(22286, 7786593641468034844L ^ var2)] = b<"v">(16658, 1714272509226772741L ^ var2);
         var10003[b<"v">(111, 2944701084728535147L ^ var2)] = b<"v">(19797, 8646376860221891920L ^ var2);
         var10003[b<"v">(22551, 491799627902677014L ^ var2)] = b<"v">(15536, 5000222662293165216L ^ var2);
         var10003[b<"v">(8417, 2267029713946773737L ^ var2)] = b<"v">(17806, 934609921860332942L ^ var2);
         var10003[b<"v">(11796, 6737805937264100869L ^ var2)] = b<"v">(23489, 3690357028852003806L ^ var2);
         this.w = new bN(N9.N(var10003)).N(0.05).j(0.1).B(1.5).F(0.5);
         var10003 = new int[b<"v">(11796, 6737805937264100869L ^ var2)];
         var10003[0] = b<"v">(5758, 659856831706119776L ^ var2);
         var10003[1] = b<"v">(17806, 934609921860332942L ^ var2);
         var10003[2] = b<"v">(3560, 4360766443910997491L ^ var2);
         var10003[3] = b<"v">(30037, 7753321700672920904L ^ var2);
         var10003[4] = b<"v">(30037, 7753321700672920904L ^ var2);
         var10003[5] = b<"v">(19797, 8646376860221891920L ^ var2);
         var10003[b<"v">(22286, 7786593641468034844L ^ var2)] = b<"v">(4039, 7049518666919356369L ^ var2);
         var10003[b<"v">(111, 2944701084728535147L ^ var2)] = b<"v">(16658, 1714272509226772741L ^ var2);
         var10003[b<"v">(22551, 491799627902677014L ^ var2)] = b<"v">(7046, 3679106215029322633L ^ var2);
         var10003[b<"v">(8417, 2267029713946773737L ^ var2)] = b<"v">(7046, 3679106215029322633L ^ var2);
         this.v = new bN(N9.N(var10003)).N(0.5).j(1.0).B(8.0).F(3.0);
         var10003 = new int[b<"v">(8417, 2267029713946773737L ^ var2)];
         var10003[0] = b<"v">(23457, 7841095807206781877L ^ var2);
         var10003[1] = b<"v">(18944, 5863489944077230613L ^ var2);
         var10003[2] = b<"v">(14544, 8436714326731133128L ^ var2);
         var10003[3] = b<"v">(16658, 1714272509226772741L ^ var2);
         var10003[4] = b<"v">(24483, 5341466641724307373L ^ var2);
         var10003[5] = b<"v">(590, 626353047086672452L ^ var2);
         var10003[b<"v">(22286, 7786593641468034844L ^ var2)] = b<"v">(18225, 7373127875035000630L ^ var2);
         var10003[b<"v">(111, 2944701084728535147L ^ var2)] = b<"v">(16658, 1714272509226772741L ^ var2);
         var10003[b<"v">(22551, 491799627902677014L ^ var2)] = b<"v">(15021, 851974059341681335L ^ var2);
         this.Z = new bN(N9.N(var10003)).N(0.01).j(0.05).B(1.0).F(0.24);
         var10003 = new int[b<"v">(11796, 6737805937264100869L ^ var2)];
         var10003[0] = b<"v">(25444, 7398039659563305847L ^ var2);
         var10003[1] = b<"v">(16658, 1714272509226772741L ^ var2);
         var10003[2] = b<"v">(16480, 7790204356398639212L ^ var2);
         var10003[3] = b<"v">(18225, 7373127875035000630L ^ var2);
         var10003[4] = b<"v">(18944, 5863489944077230613L ^ var2);
         var10003[5] = b<"v">(11161, 412290388546421663L ^ var2);
         var10003[b<"v">(22286, 7786593641468034844L ^ var2)] = b<"v">(23489, 3690357028852003806L ^ var2);
         var10003[b<"v">(111, 2944701084728535147L ^ var2)] = b<"v">(19797, 8646376860221891920L ^ var2);
         var10003[b<"v">(22551, 491799627902677014L ^ var2)] = b<"v">(3560, 4360766443910997491L ^ var2);
         var10003[b<"v">(8417, 2267029713946773737L ^ var2)] = b<"v">(4039, 7049518666919356369L ^ var2);
         this.Q = new bN(N9.N(var10003)).N(1.0).j(0.0).B(100.0).F(30.0);
         var10003 = new int[b<"v">(22551, 491799627902677014L ^ var2)];
         var10003[0] = b<"v">(27046, 465464395103388095L ^ var2);
         var10003[1] = b<"v">(30037, 7753321700672920904L ^ var2);
         var10003[2] = b<"v">(16658, 1714272509226772741L ^ var2);
         var10003[3] = b<"v">(11161, 412290388546421663L ^ var2);
         var10003[4] = b<"v">(26158, 8836596921729830450L ^ var2);
         var10003[5] = b<"v">(29944, 2070866236058459379L ^ var2);
         var10003[b<"v">(22286, 7786593641468034844L ^ var2)] = b<"v">(18944, 5863489944077230613L ^ var2);
         var10003[b<"v">(111, 2944701084728535147L ^ var2)] = b<"v">(18225, 7373127875035000630L ^ var2);
         this.T = new bN(N9.N(var10003)).N(0.1).j(0.0).B(2.0).F(0.6);
         AY[] var10001 = new AY[b<"v">(22551, 491799627902677014L ^ var2)];
         var10001[0] = this.p;
         var10001[1] = this.q;
         var10001[2] = this.K;
         var10001[3] = this.w;
         var10001[4] = this.v;
         var10001[5] = this.Z;
         var10001[b<"v">(22286, 7786593641468034844L ^ var2)] = this.Q;
         var10001[b<"v">(111, 2944701084728535147L ^ var2)] = this.T;
         this.u(var10001);
         if (c<"T">(-2424278878563502889L, var2)) {
            c<"T">(new int[3], -2424504557805377074L, var2);
         }
      } catch (Pl var5) {
         throw c<"T">(var5, -2424457375529581426L, var2);
      }
   }

   public void Y(a9 var1, boolean var2) {
      ia.N().z().a(var1, var2, new fB(C0b.k(this.p.C()).u(), this.q.O(), this.K.O(), this.Q.O(), this.T.O(), this.w.O(), this.v.O(), this.Z.O()));
   }

   @Generated
   public AG k() {
      return this.p;
   }

   @Generated
   public bN O() {
      return this.q;
   }

   @Generated
   public bN Z() {
      return this.K;
   }

   @Generated
   public bN c() {
      return this.w;
   }

   @Generated
   public bN u() {
      return this.v;
   }

   @Generated
   public bN b() {
      return this.Z;
   }

   @Generated
   public bN R() {
      return this.Q;
   }

   @Generated
   public bN f() {
      return this.T;
   }

   static {
      a();
      long var0 = a ^ 118368676028735L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[32];
      int var5 = 0;
      String var6 = "Ë5Ðñü&è\u001aa\u001bä¢\u009b\u0007Dø\u0015á?ØFs\u0080(¸ø$C÷FÎØ(ë,c\u0091Àzð?çÕ§\u009cñUX\u008a\u008a\u009e\u00ad¼+|¤\u001f\u0097\u0081\u000edi\u0088ò\r\u000eÜ é´Sy(\u0019gæwÉçÀ\u0097SJE¦\u008a\u0095Ñ\u009fâbre#ãkMs^«|\f\u0001´\u0087¥-\u0015ü\u001a\u009cbi#ÌÔ\u0002{»Z9Z\u0007JùÏø>O\u0005¨_Z\u001aøSJ|\u008aDà*r\u009cÔÐá\u0014\u0016þ¿\u0014\u0099ä\u008f\u001fÉNzÊ\u0096w»Ôé\u009dPÅÎö2\u0014û¾Ì:ª)¼5n\u0007\u0093'\u009c°ÓFCMc\u0093\u0013v\u0081d6\u0016é\u0095§¦UðoP=ù\u001c\u0014\u0006\u0013ì¤æ\u0011D¥V\u000eQwi\u009b\u0090nç3\u008a/F\\\u0001zvvÄó\t.";
      int var7 = "Ë5Ðñü&è\u001aa\u001bä¢\u009b\u0007Dø\u0015á?ØFs\u0080(¸ø$C÷FÎØ(ë,c\u0091Àzð?çÕ§\u009cñUX\u008a\u008a\u009e\u00ad¼+|¤\u001f\u0097\u0081\u000edi\u0088ò\r\u000eÜ é´Sy(\u0019gæwÉçÀ\u0097SJE¦\u008a\u0095Ñ\u009fâbre#ãkMs^«|\f\u0001´\u0087¥-\u0015ü\u001a\u009cbi#ÌÔ\u0002{»Z9Z\u0007JùÏø>O\u0005¨_Z\u001aøSJ|\u008aDà*r\u009cÔÐá\u0014\u0016þ¿\u0014\u0099ä\u008f\u001fÉNzÊ\u0096w»Ôé\u009dPÅÎö2\u0014û¾Ì:ª)¼5n\u0007\u0093'\u009c°ÓFCMc\u0093\u0013v\u0081d6\u0016é\u0095§¦UðoP=ù\u001c\u0014\u0006\u0013ì¤æ\u0011D¥V\u000eQwi\u009b\u0090nç3\u008a/F\\\u0001zvvÄó\t."
         .length();
      byte var4 = 0;

      label23:
      while (true) {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         long[] var14 = var8;
         var10001 = var5++;
         long var17 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var10 = var17;
            byte[] var12 = var2.doFinal(
               new byte[]{
                  (byte)(var10 >>> 56),
                  (byte)(var10 >>> 48),
                  (byte)(var10 >>> 40),
                  (byte)(var10 >>> 32),
                  (byte)(var10 >>> 24),
                  (byte)(var10 >>> 16),
                  (byte)(var10 >>> 8),
                  (byte)var10
               }
            );
            long var21 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var4 >= var7) {
                     c = var8;
                     d = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "¯;\u008e\u008c\u0019\u001c\u0089\u0090b1[\u009d¸\u0081\u008a+";
                  var7 = "¯;\u008e\u008c\u0019\u001c\u0089\u0090b1[\u009d¸\u0081\u008a+".length();
                  var4 = 0;
            }

            byte var16 = var4;
            var4 += 8;
            var9 = var6.substring(var16, var4).getBytes("ISO-8859-1");
            var14 = var8;
            var10001 = var5++;
            var17 = (var9[0] & 255L) << 56
               | (var9[1] & 255L) << 48
               | (var9[2] & 255L) << 40
               | (var9[3] & 255L) << 32
               | (var9[4] & 255L) << 24
               | (var9[5] & 255L) << 16
               | (var9[6] & 255L) << 8
               | var9[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 30281;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = d.get(var14);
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
      long var5 = c[var3];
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
      Object[] var9 = (Object[])e.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/A_", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = d.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int a(int var0, long var1, int var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/A_" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      }

      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 29;
         case 1 -> 16;
         case 2 -> 26;
         case 3 -> 48;
         case 4 -> 59;
         case 5 -> 1;
         case 6 -> 2;
         case 7 -> 61;
         case 8 -> 21;
         case 9 -> 28;
         case 10 -> 30;
         case 11 -> 6;
         case 12 -> 20;
         case 13 -> 14;
         case 14 -> 51;
         case 15 -> 12;
         case 16 -> 4;
         case 17 -> 47;
         case 18 -> 41;
         case 19 -> 3;
         case 20 -> 27;
         case 21 -> 5;
         case 22 -> 38;
         case 23 -> 13;
         case 24 -> 25;
         case 25 -> 24;
         case 26 -> 55;
         case 27 -> 53;
         case 28 -> 50;
         case 29 -> 36;
         case 30 -> 37;
         case 31 -> 35;
         case 32 -> 43;
         case 33 -> 23;
         case 34 -> 42;
         case 35 -> 32;
         case 36 -> 44;
         case 37 -> 33;
         case 38 -> 56;
         case 39 -> 17;
         case 40 -> 54;
         case 41 -> 31;
         case 42 -> 52;
         case 43 -> 22;
         case 44 -> 58;
         case 45 -> 62;
         case 46 -> 19;
         case 47 -> 15;
         case 48 -> 11;
         case 49 -> 45;
         case 50 -> 34;
         case 51 -> 9;
         case 52 -> 40;
         case 53 -> 60;
         case 54 -> 8;
         case 55 -> 57;
         case 56 -> 10;
         case 57 -> 18;
         case 58 -> 49;
         case 59 -> 46;
         case 60 -> 0;
         case 61 -> 63;
         case 62 -> 7;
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

      j[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      i[0] = "\u00183!I";
      i[1] = boolean.class;
      j[1] = "java/lang/Boolean";
      i[2] = "O\u0012-\u0019";
      i[3] = "}^";
      i[4] = void.class;
      j[4] = "java/lang/Void";
      i[5] = "G=o\u0002";
      i[6] = "0W`\u001b";
      i[7] = "-Y";
      i[8] = "\f\u007f57Ug\u0007p$x4i\f{ \"";
      i[9] = "\u001a>0mf\u001e\u0013>6a^*#\u007f(k>I\\/'1?u\u0019<1>`\u0004\u001e )5^";
      i[10] = "tJ\u001cRz\u0007pO\f\u000f\u001cTHN\u0006\u0017rA-\u0002\u0004\u0001$=t\t\u0005\u0001`X8\u000b\u0013W\u001c";
      i[11] = "E\u0001`-NqL\u0001f!vJ|@x+\u0016&\u0003\u0010wq\u0017\u001a";
      i[12] = "=epk\"l=`p\f/\t?7n<>r:>{fO";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4], false, A_.class.getClassLoader());
            i[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = f(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            i[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  i[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(594963297786952L, 0L);
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = f(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = e(var23, var10, var15, var13, var14);
         if (var26 != null) {
            i[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(594963297786952L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = f(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  i[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(594963297786952L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 239 && var8 != 214 && var8 != 212 && var8 != 'Z') {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'q') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'T') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 239) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 214) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 212) {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/A_" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
