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

public class Ax extends AI {
   private final AG a;
   private final bN w;
   private final bN U;
   private final bN H;
   private static final long c = odd.hE(MethodHandles.lookup().lookupClass());
   private static final long[] d;
   private static final ConcurrentMap e;
   private static final Map i = new HashMap(13);

   public Ax(xr var1) {
      long var2 = c ^ 78852708871384L;
      int[] var10002 = new int[b<"g">(24027, 7944847701301986361L ^ var2)];
      var10002[0] = b<"g">(8641, 6977037631967721525L ^ var2);
      var10002[1] = b<"g">(5349, 1488566880797183245L ^ var2);
      var10002[2] = b<"g">(13394, 5823801575474720181L ^ var2);
      var10002[3] = b<"g">(28309, 8410724390471874400L ^ var2);
      var10002[4] = b<"g">(475, 7163071871479765026L ^ var2);
      var10002[5] = b<"g">(26074, 6722373287787412520L ^ var2);
      super(var1, N9.N(var10002));
      this.a = new AG(
            N9.N(
               new int[]{
                  b<"g">(14547, 3239901064882348335L ^ var2),
                  b<"g">(12425, 3969745254688188776L ^ var2),
                  b<"g">(4714, 4268987626265693079L ^ var2),
                  b<"g">(9382, 2068109176681659735L ^ var2)
               }
            )
         )
         .<AG>w(od.Z(216.0F, 216.0F, 230.0F, 255.0F))
         .F(false);
      int[] var10003 = new int[b<"g">(8557, 1526884813492320410L ^ var2)];
      var10003[0] = b<"g">(23456, 8272157857620165203L ^ var2);
      var10003[1] = b<"g">(12425, 3969745254688188776L ^ var2);
      var10003[2] = b<"g">(475, 7163071871479765026L ^ var2);
      var10003[3] = b<"g">(15902, 3925118671154472942L ^ var2);
      var10003[4] = b<"g">(15463, 2149202289473185181L ^ var2);
      var10003[5] = b<"g">(5349, 1488566880797183245L ^ var2);
      var10003[b<"g">(24027, 7944847701301986361L ^ var2)] = b<"g">(421, 4300935743259269187L ^ var2);
      var10003[b<"g">(17863, 3504081631730965539L ^ var2)] = b<"g">(13394, 5823801575474720181L ^ var2);
      var10003[b<"g">(10134, 7248759393991392886L ^ var2)] = b<"g">(31924, 904717410021188951L ^ var2);
      var10003[b<"g">(29138, 5399811039610578980L ^ var2)] = b<"g">(4714, 4268987626265693079L ^ var2);
      var10003[b<"g">(28500, 7662621885454595754L ^ var2)] = b<"g">(26074, 6722373287787412520L ^ var2);
      var10003[b<"g">(9825, 8169612687393849242L ^ var2)] = b<"g">(4292, 89865301864728892L ^ var2);
      var10003[b<"g">(20650, 69420996682811713L ^ var2)] = b<"g">(4292, 89865301864728892L ^ var2);
      this.w = new bN(N9.N(var10003)).N(0.5).j(1.0).B(10.0).F(3.0);
      var10003 = new int[b<"g">(8557, 1526884813492320410L ^ var2)];
      var10003[0] = b<"g">(23456, 8272157857620165203L ^ var2);
      var10003[1] = b<"g">(12425, 3969745254688188776L ^ var2);
      var10003[2] = b<"g">(475, 7163071871479765026L ^ var2);
      var10003[3] = b<"g">(15902, 3925118671154472942L ^ var2);
      var10003[4] = b<"g">(12964, 5182381149453642573L ^ var2);
      var10003[5] = b<"g">(4714, 4268987626265693079L ^ var2);
      var10003[b<"g">(24027, 7944847701301986361L ^ var2)] = b<"g">(9382, 2068109176681659735L ^ var2);
      var10003[b<"g">(17863, 3504081631730965539L ^ var2)] = b<"g">(26074, 6722373287787412520L ^ var2);
      var10003[b<"g">(10134, 7248759393991392886L ^ var2)] = b<"g">(4714, 4268987626265693079L ^ var2);
      var10003[b<"g">(29138, 5399811039610578980L ^ var2)] = b<"g">(4292, 89865301864728892L ^ var2);
      var10003[b<"g">(28500, 7662621885454595754L ^ var2)] = b<"g">(12425, 3969745254688188776L ^ var2);
      var10003[b<"g">(9825, 8169612687393849242L ^ var2)] = b<"g">(9382, 2068109176681659735L ^ var2);
      var10003[b<"g">(20650, 69420996682811713L ^ var2)] = b<"g">(12673, 2276776530220443748L ^ var2);
      this.U = new bN(N9.N(var10003)).N(0.1).j(0.0).B(3.0).F(2.0);
      this.H = new bN(
            N9.N(
               new int[]{
                  b<"g">(15463, 2149202289473185181L ^ var2),
                  b<"g">(31924, 904717410021188951L ^ var2),
                  b<"g">(26074, 6722373287787412520L ^ var2),
                  b<"g">(26074, 6722373287787412520L ^ var2),
                  b<"g">(25380, 2750461608516532955L ^ var2)
               }
            )
         )
         .N(0.1)
         .j(0.1)
         .B(5.0)
         .F(1.0);
      this.u(this.a, this.w, this.U, this.H);
   }

   public void l(a9 var1, boolean var2) {
      ia.N().z().G(var1, var2, new JA(C0b.k(this.a.C()).u(), this.w.O(), this.U.O(), this.H.O()));
   }

   @Generated
   public AG J() {
      return this.a;
   }

   @Generated
   public bN g() {
      return this.w;
   }

   @Generated
   public bN Y() {
      return this.U;
   }

   @Generated
   public bN A() {
      return this.H;
   }

   static {
      long var0 = c ^ 134746084714621L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[27];
      int var5 = 0;
      String var6 = "ùb\u0012òä\u0017^\u0088Ó¿(*\u001doTÁ\u008e\u0081ßqîõ\u001c\u009c¤ºØ\u0090Ä»0µuW¢=ç(o´\u0094\u0016£\"×é\u0084DW+B±Kî\u008aÜÎÖXh\u008f;ä\u0082\u0012÷\u0016r#)Z\u0093ûCTO\u0017\b\u0000®\u0012´ìW]»G»[lo\u00018\u0015&-8Ý80\u0005¿\u0092J`\u00961Ã8¦m_PÛ8éXÈ.2dy³²\u0097a\u0019õJÑâ\f\u0085üNá\u0081ËUG×ê¶\u0001í\u000f\u0004\u0007æ\u008b\u009bÃyÎëáÅuÎä¡\u0010\u0006WÌÕ\u0017\"ÈÙ[öê¹J©íí\\[»\u0083\u0015Ø\u0087FÎ0\u001a[ è@&\u0003|M\u0080ÀR";
      int var7 = "ùb\u0012òä\u0017^\u0088Ó¿(*\u001doTÁ\u008e\u0081ßqîõ\u001c\u009c¤ºØ\u0090Ä»0µuW¢=ç(o´\u0094\u0016£\"×é\u0084DW+B±Kî\u008aÜÎÖXh\u008f;ä\u0082\u0012÷\u0016r#)Z\u0093ûCTO\u0017\b\u0000®\u0012´ìW]»G»[lo\u00018\u0015&-8Ý80\u0005¿\u0092J`\u00961Ã8¦m_PÛ8éXÈ.2dy³²\u0097a\u0019õJÑâ\f\u0085üNá\u0081ËUG×ê¶\u0001í\u000f\u0004\u0007æ\u008b\u009bÃyÎëáÅuÎä¡\u0010\u0006WÌÕ\u0017\"ÈÙ[öê¹J©íí\\[»\u0083\u0015Ø\u0087FÎ0\u001a[ è@&\u0003|M\u0080ÀR"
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
                     d = var8;
                     e = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "Ã_\u009b}@\u009dõ8èã\u00103p\u009fºS";
                  var7 = "Ã_\u009b}@\u009dõ8èã\u00103p\u009fºS".length();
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

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 12451;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = e.get(var14);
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
      long var5 = d[var3];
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
      Object[] var9 = (Object[])i.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            i.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/Ax", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = e.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/Ax" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
