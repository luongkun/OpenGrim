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

public class A6 extends AI {
   private final AG c;
   private final bN s;
   private final bN o;
   private final AQ J;
   private static final long a = odd.mE(MethodHandles.lookup().lookupClass());
   private static final long[] d;
   private static final ConcurrentMap e;
   private static final Map i = new HashMap(13);

   public A6(xr var1) {
      long var2 = a ^ 27200499191391L;
      int[] var10002 = new int[b<"j">(14063, 4877881203329774096L ^ var2)];
      var10002[0] = b<"j">(14851, 9038409685078490874L ^ var2);
      var10002[1] = b<"j">(12323, 5175574766681666777L ^ var2);
      var10002[2] = b<"j">(4054, 3187961245610904357L ^ var2);
      var10002[3] = b<"j">(4054, 3187961245610904357L ^ var2);
      var10002[4] = b<"j">(21640, 7130917344020451440L ^ var2);
      var10002[5] = b<"j">(4054, 3187961245610904357L ^ var2);
      super(var1, N9.N(var10002));
      this.c = new AG(
            N9.N(
               new int[]{
                  b<"j">(16904, 1991646994663196404L ^ var2),
                  b<"j">(12323, 5175574766681666777L ^ var2),
                  b<"j">(15400, 3502746530623895769L ^ var2),
                  b<"j">(15847, 1767546488395872533L ^ var2)
               }
            )
         )
         .<AG>w(od.T)
         .<AG>F(false)
         .J(false);
      int[] var10003 = new int[b<"j">(16062, 7960641922992978506L ^ var2)];
      var10003[0] = b<"j">(2555, 1047395971101068555L ^ var2);
      var10003[1] = b<"j">(5482, 8110386202279874972L ^ var2);
      var10003[2] = b<"j">(7666, 4511316653078386951L ^ var2);
      var10003[3] = b<"j">(4244, 7110368962727449723L ^ var2);
      var10003[4] = b<"j">(12323, 5175574766681666777L ^ var2);
      var10003[5] = b<"j">(15847, 1767546488395872533L ^ var2);
      var10003[b<"j">(14063, 4877881203329774096L ^ var2)] = b<"j">(23818, 5232746489738189303L ^ var2);
      this.s = new bN(N9.N(var10003)).N(0.01).j(0.0).B(1.0).F(0.19);
      this.o = new bN(
            N9.N(
               new int[]{
                  b<"j">(12039, 6741830324027206652L ^ var2),
                  b<"j">(10784, 1308529417276272334L ^ var2),
                  b<"j">(8639, 2757168156889425217L ^ var2),
                  b<"j">(4054, 3187961245610904357L ^ var2)
               }
            )
         )
         .N(1.0)
         .j(0.0)
         .B(100.0)
         .F(30.0);
      this.J = new AQ(
            N9.N(
               new int[]{
                  b<"j">(12564, 9044101785198835171L ^ var2),
                  b<"j">(10784, 1308529417276272334L ^ var2),
                  b<"j">(12323, 5175574766681666777L ^ var2),
                  b<"j">(5482, 8110386202279874972L ^ var2)
               }
            )
         )
         .A(true);
      this.u(this.c, this.s, this.o, this.J);
   }

   public void C(a9 var1) {
      ia.N().z().I(var1, new eB(C0b.k(this.c.C()).u(), this.s.O(), F6.i(this.o.O()), this.J.f()));
   }

   @Generated
   public AG m() {
      return this.c;
   }

   @Generated
   public bN O() {
      return this.s;
   }

   @Generated
   public bN l() {
      return this.o;
   }

   @Generated
   public AQ z() {
      return this.J;
   }

   static {
      long var0 = a ^ 98706583845887L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[18];
      int var5 = 0;
      String var6 = "P\u0097\u0092¤É4+\u009f\u007f|ÿ\u0002@m`}d*zV3½\u009aW\u009f{Æ\u0083×Ü\u001eÊ|éJ\u008bH¾\bØ?m[\u009a!âëÚ¦\u0084}Á¹`\u0082\u0006j}Âî\u0080ómàF\u001b\u0019µ1N}c\n±\u009f~\u001c\u0094Ç\\\u001amNi>RÂ²í÷È$Ó 1\u009b±N²â#\u009duý\u009e\u0083|\u0006ó¸)j5Ü\u0081kú\u0013ÿv6iÛ¼¾NWa";
      int var7 = "P\u0097\u0092¤É4+\u009f\u007f|ÿ\u0002@m`}d*zV3½\u009aW\u009f{Æ\u0083×Ü\u001eÊ|éJ\u008bH¾\bØ?m[\u009a!âëÚ¦\u0084}Á¹`\u0082\u0006j}Âî\u0080ómàF\u001b\u0019µ1N}c\n±\u009f~\u001c\u0094Ç\\\u001amNi>RÂ²í÷È$Ó 1\u009b±N²â#\u009duý\u009e\u0083|\u0006ó¸)j5Ü\u0081kú\u0013ÿv6iÛ¼¾NWa"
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

                  var6 = "\u0007àÝ] Ö\u0085Þ|\u0083®|\u008c²õÒ";
                  var7 = "\u0007àÝ] Ö\u0085Þ|\u0083®|\u008c²õÒ".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 22847;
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
         throw new RuntimeException("a/A6", var15);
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
         throw new RuntimeException("a/A6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
