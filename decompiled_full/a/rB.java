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

public class rB extends r3 {
   private static final long c = odd.lG(MethodHandles.lookup().lookupClass());
   private static final String d;
   private static final long[] g;
   private static final ConcurrentMap i;
   private static final Map j;

   public rB(bu var1) {
      long var2 = c ^ 94697886794139L;
      int[] var10002 = new int[a<"b">(28920, 6964237147658951282L ^ var2)];
      var10002[0] = a<"b">(9169, 4857108558441728351L ^ var2);
      var10002[1] = a<"b">(27071, 3951399611304903466L ^ var2);
      var10002[2] = a<"b">(20741, 7425858694431751060L ^ var2);
      var10002[3] = a<"b">(4855, 2261765748702804074L ^ var2);
      var10002[4] = a<"b">(29791, 1876735022660460244L ^ var2);
      var10002[5] = a<"b">(24394, 2140216489046783449L ^ var2);
      var10002[a<"b">(20757, 7136448781552106378L ^ var2)] = a<"b">(18164, 7260524381443140714L ^ var2);
      var10002[a<"b">(16127, 5277737058283181157L ^ var2)] = a<"b">(16352, 364396319281730924L ^ var2);
      var10002[a<"b">(30731, 3492359439368000146L ^ var2)] = a<"b">(31176, 1339946687715119956L ^ var2);
      var10002[a<"b">(14212, 6294598322694380809L ^ var2)] = a<"b">(24394, 2140216489046783449L ^ var2);
      var10002[a<"b">(20770, 5036703077742885805L ^ var2)] = a<"b">(22925, 5321634923039470367L ^ var2);
      var10002[a<"b">(31262, 9080520196080963721L ^ var2)] = a<"b">(6079, 2968962535804796203L ^ var2);
      var10002[a<"b">(10768, 956697646350680192L ^ var2)] = a<"b">(22925, 5321634923039470367L ^ var2);
      var10002[a<"b">(13234, 3884714169962191146L ^ var2)] = a<"b">(24394, 2140216489046783449L ^ var2);
      var10002[a<"b">(32436, 3588029546181170210L ^ var2)] = a<"b">(30439, 6809140139951168636L ^ var2);
      super(var1, N9.N(var10002));
   }

   @Override
   public CN5 n(cp var1) {
      return var1.X;
   }

   @Override
   public boolean z() {
      return TV.I();
   }

   @Override
   public void F(cp var1) {
      long var2 = c ^ 84867970605875L;
      var1.X.I("s", TV.f(), d, U, true, 0);
   }

   static {
      long var11 = c ^ 119762113671710L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal("¾«H\u007fÊÚ\u0005\u0003T¿}IMº»\u009b".getBytes("ISO-8859-1"));
      String var22 = a(var15).intern();
      int var10001 = -1;
      d = var22;
      j = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[22];
      int var3 = 0;
      String var4 = "9¤\u0016\u0007Ö\"\u0000§\u0080ÇmæÉ/¤ê/¬\u0010EÓÚèUL\u0086\u0098%\u001fÝ\u001eãLugÒÿ§q.8£&i4\u001dH7û\u007fÓ¾Ûôh9 ¨¼\u0084õ,\fù:MiôÎ¤\u0002\u00ad\f\u0089P¤0º\u009a\fZÐ9¬ö\u0005Â\u00919ÁÛ¹É Ø¶\u0092!²r\u0091\u009dÑ§,uÚ\u0018\u0007ÐÎV\u007f©À=Wu\u0087ýâûyYNü.>\u0017à\u0089¿Æ{Sc»\u0016õEÔ\u008bM^iÐ\u0004M¢\u0000ddÒÀ\n´\u0011Ç~Ï";
      int var5 = "9¤\u0016\u0007Ö\"\u0000§\u0080ÇmæÉ/¤ê/¬\u0010EÓÚèUL\u0086\u0098%\u001fÝ\u001eãLugÒÿ§q.8£&i4\u001dH7û\u007fÓ¾Ûôh9 ¨¼\u0084õ,\fù:MiôÎ¤\u0002\u00ad\f\u0089P¤0º\u009a\fZÐ9¬ö\u0005Â\u00919ÁÛ¹É Ø¶\u0092!²r\u0091\u009dÑ§,uÚ\u0018\u0007ÐÎV\u007f©À=Wu\u0087ýâûyYNü.>\u0017à\u0089¿Æ{Sc»\u0016õEÔ\u008bM^iÐ\u0004M¢\u0000ddÒÀ\n´\u0011Ç~Ï"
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
                     g = var6;
                     i = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var18[var10001] = var29;
                  if (var2 < var5) {
                     continue label29;
                  }

                  var4 = "'R%Ï&;|dW\u00ad\u001b\u0013_8\u0007\u0018";
                  var5 = "'R%Ï&;|dW\u00ad\u001b\u0013_8\u0007\u0018".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 32075;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = i.get(var14);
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
      long var5 = g[var3];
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
      Object[] var9 = (Object[])j.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            j.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/rB", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = i.putIfAbsent(var14, var17);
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

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("b", 0, var4, var5, var7));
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
         throw new RuntimeException("a/rB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
