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

public class uI extends xC {
   private final bN A;
   private final AQ p;
   private static final long a = odd.WA(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map f;

   public uI() {
      long var1 = a ^ 86834853552511L;
      super(eu.B(a<"f">(4427, 4491478474436452368L ^ var1), false, zO.z));
      int[] var10004 = new int[a<"f">(12922, 8480408834933752610L ^ var1)];
      var10004[0] = a<"f">(31857, 8021330144861244707L ^ var1);
      var10004[1] = a<"f">(30279, 8753313202019256091L ^ var1);
      var10004[2] = a<"f">(16754, 4498992989524946978L ^ var1);
      var10004[3] = a<"f">(30643, 2691596485673764580L ^ var1);
      var10004[4] = a<"f">(18636, 8357318564249532819L ^ var1);
      var10004[5] = a<"f">(2345, 8758760637322147964L ^ var1);
      var10004[a<"f">(16322, 9095872716313333393L ^ var1)] = a<"f">(2137, 3971487965374167303L ^ var1);
      var10004[a<"f">(14506, 8945530047669340656L ^ var1)] = a<"f">(29989, 214278846721541229L ^ var1);
      this.A = new bN(this, N9.N(var10004)).N(1.0).j(4.0).B(100.0).F(4.0).P(b);
      var10004 = new int[a<"f">(14506, 8945530047669340656L ^ var1)];
      var10004[0] = a<"f">(23634, 8039308226544168219L ^ var1);
      var10004[1] = a<"f">(24252, 8415007252272213985L ^ var1);
      var10004[2] = a<"f">(11794, 3282274576130744132L ^ var1);
      var10004[3] = a<"f">(12926, 4344452705290683183L ^ var1);
      var10004[4] = a<"f">(7949, 8754084780406550105L ^ var1);
      var10004[5] = a<"f">(30279, 8753313202019256091L ^ var1);
      var10004[a<"f">(16322, 9095872716313333393L ^ var1)] = a<"f">(8515, 4374819941064609818L ^ var1);
      this.p = new AQ(this, N9.N(var10004)).A(false);
   }

   @Generated
   public bN F() {
      return this.A;
   }

   @Generated
   public AQ u() {
      return this.p;
   }

   static {
      long var11 = a ^ 18805475975474L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal("±FYs\u0016§h<".getBytes("ISO-8859-1"));
      String var22 = a(var15).intern();
      int var10001 = -1;
      b = var22;
      f = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[18];
      int var3 = 0;
      String var4 = "hN>JÐ\u0080ªõ\u001bÍé¨m=ÖN]\u0007\u0003Å8¹Áù\u0016fK®_'\u0087w\u0094¸\r±µX\u000fÝðX·×îq¼´¢ö(hïx\u001c\u009aijD\rG`£¿'\u008a\t\u0094\u000fÔÚ÷y.Rù=u¨å\u0001(\u001cÕlC6\u009d A\u0088?\u001e]$C\u007f¯<%§\u0082:N§\u009eqí\u0085\u001bür\u0084Y4' ^X\u001fè]eÉ\u0015³_+";
      int var5 = "hN>JÐ\u0080ªõ\u001bÍé¨m=ÖN]\u0007\u0003Å8¹Áù\u0016fK®_'\u0087w\u0094¸\r±µX\u000fÝðX·×îq¼´¢ö(hïx\u001c\u009aijD\rG`£¿'\u008a\t\u0094\u000fÔÚ÷y.Rù=u¨å\u0001(\u001cÕlC6\u009d A\u0088?\u001e]$C\u007f¯<%§\u0082:N§\u009eqí\u0085\u001bür\u0084Y4' ^X\u001fè]eÉ\u0015³_+"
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
                     c = var6;
                     d = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var18[var10001] = var29;
                  if (var2 < var5) {
                     continue label29;
                  }

                  var4 = "RnCo³Á¨³5~pô\u0012Txª";
                  var5 = "RnCo³Á¨³5~pô\u0012Txª".length();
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 12067;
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
      Object[] var9 = (Object[])f.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            f.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/uI", var15);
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

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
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
         throw new RuntimeException("a/uI" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
