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

public enum Kk {
   z,
   Q,
   V,
   h,
   T,
   I,
   B,
   S,
   v,
   g,
   s,
   o;

   private final boolean G;
   private final CNG K;
   private final CNG Z;
   private final CNG a;
   private final CNG k;
   private static final long b = odd.Ir(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map e;

   Kk(boolean var3, CNG var4, CNG var5, CNG var6, CNG var7) {
      this.G = var3;
      this.K = var4;
      this.Z = var5;
      this.a = var6;
      this.k = var7;
   }

   public CNG q() {
      return this.K;
   }

   public CNG p() {
      return this.Z;
   }

   public CNG o() {
      return this.a;
   }

   public CNG i() {
      return this.k;
   }

   @Generated
   public boolean W() {
      return this.G;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var20 = b ^ 17261091416869L;
      long var22 = var20 ^ 96850261648695L;
      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)(var20 << var13 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var11 = new String[12];
      int var17 = 0;
      String var16 = ".øÚþd¨4æ*)cá;V\u0082Ï\u0018$<»³@[\u0003m\u009dÊ\u00ad\u0005Ü}l\u008c)H´\u001eYÐ.\u0088\b\u009cò®¬\u0084«¶\u0000\u0010¬1\u0014esº\u0018\u0003/:Þ\u001f|\u0013Èd\u0018Îu\u0093V\u0003wI«w4\u009b¾8ó\u001c»\u001dÏÎU[u\u0014ã\bÍ(N$\t¤Ù[\u0018$<»³@[\u0003mß@gOv³\u009a\u009fß°éd_Hr7\u0010X\u009bk\u008bÚÁ©\u00063SSÈþÞqØ\u0010X\u009bk\u008bÚÁ©\u0006%ñqÙÉ)!&\u0010þk¨éúbQ#4\u009fÅ\u0001\u0087N\u001c©";
      int var18 = ".øÚþd¨4æ*)cá;V\u0082Ï\u0018$<»³@[\u0003m\u009dÊ\u00ad\u0005Ü}l\u008c)H´\u001eYÐ.\u0088\b\u009cò®¬\u0084«¶\u0000\u0010¬1\u0014esº\u0018\u0003/:Þ\u001f|\u0013Èd\u0018Îu\u0093V\u0003wI«w4\u009b¾8ó\u001c»\u001dÏÎU[u\u0014ã\bÍ(N$\t¤Ù[\u0018$<»³@[\u0003mß@gOv³\u009a\u009fß°éd_Hr7\u0010X\u009bk\u008bÚÁ©\u00063SSÈþÞqØ\u0010X\u009bk\u008bÚÁ©\u0006%ñqÙÉ)!&\u0010þk¨éúbQ#4\u009fÅ\u0001\u0087N\u001c©"
         .length();
      char var15 = 16;
      int var26 = -1;

      label54:
      while (true) {
         String var27 = var16.substring(++var26, var26 + var15);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var12.doFinal(var27.getBytes("ISO-8859-1"));
            String var38 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var11[var17++] = var38;
                  if ((var26 += var15) >= var18) {
                     e = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[7];
                     int var3 = 0;
                     String var4 = "éÒù8\fòßFÉq¤ß\u0001C\u009c\u0080\f×Ð\u0011E{\u000bÖ\b\u009bÖxüE\u0081\u0096u\u008djpÛ\u0003u\u0095";
                     int var5 = "éÒù8\fòßFÉq¤ß\u0001C\u009c\u0080\f×Ð\u0011E{\u000bÖ\b\u009bÖxüE\u0081\u0096u\u008djpÛ\u0003u\u0095".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var30 = var6;
                        var10001 = var3++;
                        long var42 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var45 = -1;

                        while (true) {
                           long var8 = var42;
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
                           long var47 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var45) {
                              case 0:
                                 var30[var10001] = var47;
                                 if (var2 >= var5) {
                                    c = var6;
                                    d = new ConcurrentHashMap();
                                    z = new Kk(false, CNG.s, CNG.w, CNG.s, CNG.w);
                                    Q = new Kk(true, CNG.m, CNG.a, CNG.s, CNG.a);
                                    V = new Kk(true, CNG.m, CNG.a, CNG.s, CNG.w);
                                    h = new Kk(true, CNG.m, CNG.s, CNG.s, CNG.s);
                                    T = new Kk(true, CNG.s, CNG.s, CNG.s, CNG.s);
                                    I = new Kk(true, CNG.s, CNG.a, CNG.s, CNG.a);
                                    B = new Kk(true, CNG.D, CNG.w, CNG.w, CNG.s);
                                    S = new Kk(true, CNG.w, CNG.m, CNG.w, CNG.m);
                                    v = new Kk(true, CNG.w, CNG.a, CNG.w, CNG.a);
                                    g = new Kk(true, CNG.u, CNG.w, CNG.s, CNG.a);
                                    s = new Kk(true, CNG.Q, CNG.s, CNG.s, CNG.a);
                                    o = new Kk(true, CNG.m, CNG.s, CNG.s, CNG.a);
                                    return;
                                 }
                                 break;
                              default:
                                 var30[var10001] = var47;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "Éå¡î\r|Mh÷ Awõçm.";
                                 var5 = "Éå¡î\r|Mh÷ Awõçm.".length();
                                 var2 = 0;
                           }

                           byte var36 = var2;
                           var2 += 8;
                           var7 = var4.substring(var36, var2).getBytes("ISO-8859-1");
                           var30 = var6;
                           var10001 = var3++;
                           var42 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var45 = 0;
                        }
                     }
                  }

                  var15 = var16.charAt(var26);
                  break;
               default:
                  var11[var17++] = var38;
                  if ((var26 += var15) < var18) {
                     var15 = var16.charAt(var26);
                     continue label54;
                  }

                  var16 = "/¬µ\u0092\u007fíe\u00953h£©¬±hÏ\b\u0098¯RØO\u0080ÝI";
                  var18 = "/¬µ\u0092\u007fíe\u00953h£©¬±hÏ\b\u0098¯RØO\u0080ÝI".length();
                  var15 = 16;
                  var26 = -1;
            }

            var27 = var16.substring(++var26, var26 + var15);
            var10001 = 0;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 5940;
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
         throw new RuntimeException("a/Kk", var15);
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
         throw new RuntimeException("a/Kk" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
