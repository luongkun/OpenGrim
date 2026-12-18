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

public class A9 extends AU {
   private final bZ q;
   private final ri A;
   private final ri i;
   private final ri C;
   private final AG s;
   private static final long a = odd.XD(MethodHandles.lookup().lookupClass());
   private static final long[] d;
   private static final ConcurrentMap t;
   private static final Map v = new HashMap(13);

   public A9(xr var1) {
      long var2 = a ^ 1629845616344L;
      int[] var10002 = new int[c<"v">(6357, 321166526775538549L ^ var2)];
      var10002[0] = c<"v">(23633, 2183166400235501561L ^ var2);
      var10002[1] = c<"v">(17237, 3076444436455319778L ^ var2);
      var10002[2] = c<"v">(1876, 8081811902638796004L ^ var2);
      var10002[3] = c<"v">(25913, 3902390538667150991L ^ var2);
      var10002[4] = c<"v">(17237, 3076444436455319778L ^ var2);
      var10002[5] = c<"v">(447, 2905283183081925131L ^ var2);
      var10002[c<"v">(4538, 4925267840902740500L ^ var2)] = c<"v">(29943, 183704480829955923L ^ var2);
      var10002[c<"v">(9826, 5228541494251326913L ^ var2)] = c<"v">(10, 4329345271557761953L ^ var2);
      var10002[c<"v">(6739, 4144046258399785471L ^ var2)] = c<"v">(21611, 5155511115191517142L ^ var2);
      var10002[c<"v">(633, 6661261700894861791L ^ var2)] = c<"v">(18133, 5886185461325229436L ^ var2);
      var10002[c<"v">(22635, 3355946480805934037L ^ var2)] = c<"v">(13449, 6724445016618573622L ^ var2);
      var10002[c<"v">(1526, 2154449037509635675L ^ var2)] = c<"v">(28615, 2119964385221559405L ^ var2);
      var10002[c<"v">(23532, 7279601883736600670L ^ var2)] = c<"v">(13449, 6724445016618573622L ^ var2);
      var10002[c<"v">(21972, 2563277102186561125L ^ var2)] = c<"v">(21611, 5155511115191517142L ^ var2);
      var10002[c<"v">(18124, 5909249866995658089L ^ var2)] = c<"v">(1876, 8081811902638796004L ^ var2);
      super(var1, N9.N(var10002));
      int[] var10003 = new int[c<"v">(1526, 2154449037509635675L ^ var2)];
      var10003[0] = c<"v">(23633, 2183166400235501561L ^ var2);
      var10003[1] = c<"v">(17237, 3076444436455319778L ^ var2);
      var10003[2] = c<"v">(1876, 8081811902638796004L ^ var2);
      var10003[3] = c<"v">(25913, 3902390538667150991L ^ var2);
      var10003[4] = c<"v">(17237, 3076444436455319778L ^ var2);
      var10003[5] = c<"v">(447, 2905283183081925131L ^ var2);
      var10003[c<"v">(4538, 4925267840902740500L ^ var2)] = c<"v">(29943, 183704480829955923L ^ var2);
      var10003[c<"v">(9826, 5228541494251326913L ^ var2)] = c<"v">(11666, 2436461737293809193L ^ var2);
      var10003[c<"v">(6739, 4144046258399785471L ^ var2)] = c<"v">(21611, 5155511115191517142L ^ var2);
      var10003[c<"v">(633, 6661261700894861791L ^ var2)] = c<"v">(25913, 3902390538667150991L ^ var2);
      var10003[c<"v">(22635, 3355946480805934037L ^ var2)] = c<"v">(17237, 3076444436455319778L ^ var2);
      this.q = new bZ(N9.N(var10003));
      this.A = new ri(
         this.q,
         N9.N(
            new int[]{
               c<"v">(8826, 7373263837640657353L ^ var2),
               c<"v">(14545, 2978815389315699571L ^ var2),
               c<"v">(21611, 5155511115191517142L ^ var2),
               c<"v">(1707, 5749258419961277726L ^ var2)
            }
         )
      );
      bZ var4 = this.q;
      int[] var10004 = new int[c<"v">(6739, 4144046258399785471L ^ var2)];
      var10004[0] = c<"v">(16433, 85901883873520525L ^ var2);
      var10004[1] = c<"v">(17237, 3076444436455319778L ^ var2);
      var10004[2] = c<"v">(23944, 6417627466932581929L ^ var2);
      var10004[3] = c<"v">(28615, 2119964385221559405L ^ var2);
      var10004[4] = c<"v">(1380, 1214522464270757579L ^ var2);
      var10004[5] = c<"v">(447, 2905283183081925131L ^ var2);
      var10004[c<"v">(4538, 4925267840902740500L ^ var2)] = c<"v">(17237, 3076444436455319778L ^ var2);
      var10004[c<"v">(9826, 5228541494251326913L ^ var2)] = c<"v">(25913, 3902390538667150991L ^ var2);
      this.i = new ri(var4, N9.N(var10004));
      bZ var5 = this.q;
      var10004 = new int[c<"v">(21972, 2563277102186561125L ^ var2)];
      var10004[0] = c<"v">(8826, 7373263837640657353L ^ var2);
      var10004[1] = c<"v">(14545, 2978815389315699571L ^ var2);
      var10004[2] = c<"v">(21611, 5155511115191517142L ^ var2);
      var10004[3] = c<"v">(1707, 5749258419961277726L ^ var2);
      var10004[4] = c<"v">(29943, 183704480829955923L ^ var2);
      var10004[5] = c<"v">(16433, 85901883873520525L ^ var2);
      var10004[c<"v">(4538, 4925267840902740500L ^ var2)] = c<"v">(17237, 3076444436455319778L ^ var2);
      var10004[c<"v">(9826, 5228541494251326913L ^ var2)] = c<"v">(23944, 6417627466932581929L ^ var2);
      var10004[c<"v">(6739, 4144046258399785471L ^ var2)] = c<"v">(28615, 2119964385221559405L ^ var2);
      var10004[c<"v">(633, 6661261700894861791L ^ var2)] = c<"v">(1380, 1214522464270757579L ^ var2);
      var10004[c<"v">(22635, 3355946480805934037L ^ var2)] = c<"v">(447, 2905283183081925131L ^ var2);
      var10004[c<"v">(1526, 2154449037509635675L ^ var2)] = c<"v">(17237, 3076444436455319778L ^ var2);
      var10004[c<"v">(23532, 7279601883736600670L ^ var2)] = c<"v">(25913, 3902390538667150991L ^ var2);
      this.C = new ri(var5, N9.N(var10004));
      var10003 = new int[c<"v">(18124, 5909249866995658089L ^ var2)];
      var10003[0] = c<"v">(10, 4329345271557761953L ^ var2);
      var10003[1] = c<"v">(21611, 5155511115191517142L ^ var2);
      var10003[2] = c<"v">(18133, 5886185461325229436L ^ var2);
      var10003[3] = c<"v">(13449, 6724445016618573622L ^ var2);
      var10003[4] = c<"v">(28615, 2119964385221559405L ^ var2);
      var10003[5] = c<"v">(13449, 6724445016618573622L ^ var2);
      var10003[c<"v">(4538, 4925267840902740500L ^ var2)] = c<"v">(21611, 5155511115191517142L ^ var2);
      var10003[c<"v">(9826, 5228541494251326913L ^ var2)] = c<"v">(1876, 8081811902638796004L ^ var2);
      var10003[c<"v">(6739, 4144046258399785471L ^ var2)] = c<"v">(29943, 183704480829955923L ^ var2);
      var10003[c<"v">(633, 6661261700894861791L ^ var2)] = c<"v">(25336, 5555076726070397279L ^ var2);
      var10003[c<"v">(22635, 3355946480805934037L ^ var2)] = c<"v">(21611, 5155511115191517142L ^ var2);
      var10003[c<"v">(1526, 2154449037509635675L ^ var2)] = c<"v">(14545, 2978815389315699571L ^ var2);
      var10003[c<"v">(23532, 7279601883736600670L ^ var2)] = c<"v">(21611, 5155511115191517142L ^ var2);
      var10003[c<"v">(21972, 2563277102186561125L ^ var2)] = c<"v">(447, 2905283183081925131L ^ var2);
      this.s = new AG(N9.N(var10003)).<AG>w(C0b.S(_P.y().e().z())).F(false);
      this.u(this.q, this.s);
   }

   public br k(br var1) {
      CNW var10000;
      label34: {
         label33: {
            try {
               switch (this.q.X()) {
                  case 1:
                     var10000 = CNW.C;
                     break label34;
                  case 2:
                     break label33;
               }
            } catch (Pl var4) {
               throw a(var4);
            }

            var10000 = CNW.o;
            break label34;
         }

         var10000 = CNW.w;
      }

      CNW var2 = var10000;

      od var10001;
      CNW var10002;
      try {
         var5 = var1.v();
         var10001 = C0b.k(this.s.C());
         var10002 = var2;
         if (var2 == CNW.o) {
            return var5.z(var10001, var2, 0.0F);
         }
      } catch (Pl var3) {
         throw a(var3);
      }

      return var5.z(var10001, var10002, 0.5F);
   }

   @Generated
   public bZ j() {
      return this.q;
   }

   @Generated
   public ri Y() {
      return this.A;
   }

   @Generated
   public ri D() {
      return this.i;
   }

   @Generated
   public ri O() {
      return this.C;
   }

   @Generated
   public AG t() {
      return this.s;
   }

   static {
      long var0 = a ^ 90356777913855L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[29];
      int var5 = 0;
      String var6 = "°;\u0090¬\u0013+Èv\u0090\u000fÖ\u000eþÚ\u0085\u0094g\u008bLö\u008eªÏ\u0087QÛ Ëß\u008cI(\u0094C\u0086HÁ \u0013\u0014ìaå±×ò\u0086\u0005B\u001b\u008f¶\u0083cÌf¸\u00adÃ°Ý\r¡^z\u000f\u009c\u0003¬¤V\u009bò\t\u0082\u0015»OµA\u008c¬¥\u0016\u0017=äõà]Û´æ\u0012\u0085_½\u00020¹0\u0088(\u009d8\u0098\u0017\u0094\u009dpõ\u0010Ë%T®\u0094Y\u0013xªæ>è\u0013s¾v\u0011\t\u00886dýf~ËÆ\u008f1si:=ÁË,j&8\u0087\u008a\u0090\bÇ§s\u0014:~\u0014[ÀJèà1\u0083\u009fº\u007f7!_\u0095äf\u0098à\u009cgÏ\u007f\u009fN\u0005Þô\u0081×\u0098g\u001c\t4\u001cjq\u008dw²>>÷á0<\u009a0'\\~4;*û";
      int var7 = "°;\u0090¬\u0013+Èv\u0090\u000fÖ\u000eþÚ\u0085\u0094g\u008bLö\u008eªÏ\u0087QÛ Ëß\u008cI(\u0094C\u0086HÁ \u0013\u0014ìaå±×ò\u0086\u0005B\u001b\u008f¶\u0083cÌf¸\u00adÃ°Ý\r¡^z\u000f\u009c\u0003¬¤V\u009bò\t\u0082\u0015»OµA\u008c¬¥\u0016\u0017=äõà]Û´æ\u0012\u0085_½\u00020¹0\u0088(\u009d8\u0098\u0017\u0094\u009dpõ\u0010Ë%T®\u0094Y\u0013xªæ>è\u0013s¾v\u0011\t\u00886dýf~ËÆ\u008f1si:=ÁË,j&8\u0087\u008a\u0090\bÇ§s\u0014:~\u0014[ÀJèà1\u0083\u009fº\u007f7!_\u0095äf\u0098à\u009cgÏ\u007f\u009fN\u0005Þô\u0081×\u0098g\u001c\t4\u001cjq\u008dw²>>÷á0<\u009a0'\\~4;*û"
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
                     t = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "âÅ\u007fÊ¶ðÌýÝãª©%Ç\u0005Á";
                  var7 = "âÅ\u007fÊ¶ðÌýÝãª©%Ç\u0005Á".length();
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

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 16564;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = t.get(var14);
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
      Object[] var9 = (Object[])v.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            v.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/A9", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = t.putIfAbsent(var14, var17);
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

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = c(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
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
         throw new RuntimeException("a/A9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
