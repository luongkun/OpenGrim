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
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class wX extends wq {
   public static final wX e;
   private static final int T;
   private static final int l;
   private static final long h;
   private static final long M;
   private static final long t;
   private static final int U;
   private static final int S;
   private static final long a = odd.sb(MethodHandles.lookup().lookupClass());
   private static final long[] j;
   private static final ConcurrentMap k;
   private static final Map m = new HashMap(13);
   private static final long[] n;
   private static final ConcurrentMap o;
   private static final Map q;
   private static final Object[] v = new Object[7];
   private static final String[] w = new String[7];

   public wX(int var1, int var2, int var3) {
      super(var1, var2, var3);
   }

   public wX(wq var1) {
      this(var1.W(), var1.O(), var1.S());
   }

   public static int t(long var0) {
      long var2 = a ^ 34705269289119L;
      return (int)(var0 << 0 >> b<"l">(29004, 4952719280504282891L ^ var2));
   }

   public static int z(long var0) {
      long var2 = a ^ 120544885327354L;
      return (int)(var0 << b<"l">(10492, 4216042526054740955L ^ var2) >> b<"l">(10492, 4216042526054740955L ^ var2));
   }

   public static int W(long var0) {
      long var2 = a ^ 140217508643143L;
      return (int)(var0 << b<"l">(27023, 2955763999968081430L ^ var2) >> b<"l">(29004, 4952824788735995603L ^ var2));
   }

   public static wX k(long var0) {
      return new wX(t(var0), z(var0), W(var0));
   }

   public static wX K(double var0, double var2, double var4) {
      return new wX((int)Math.floor(var0), (int)Math.floor(var2), (int)Math.floor(var4));
   }

   public static wX h(CR var0) {
      return K(var0.E(), var0.F(), var0.b());
   }

   public long Z() {
      return m(this.W(), this.O(), this.S());
   }

   public static long m(int var0, int var1, int var2) {
      long var3 = a ^ 54018662529971L;
      return (var0 & c<"y">(7462, 1325501304758939475L ^ var3)) << b<"l">(29004, 4952755902615655463L ^ var3)
         | var1 & c<"y">(26326, 587098294687847585L ^ var3)
         | (var2 & c<"y">(7462, 1325501304758939475L ^ var3)) << b<"l">(279, 1807836750242735229L ^ var3);
   }

   public wX z(int var1, int var2, int var3) {
      long var4 = a ^ 28545891636901L;
      AY[] var6 = e<"õ">(8427123249632718055L, var4);

      int var10000;
      label41: {
         try {
            var10000 = var1;
            if (var6 != null) {
               break label41;
            }

            if (var1 != 0) {
               return new wX(this.W() + var1, this.O() + var2, this.S() + var3);
            }
         } catch (Pl var9) {
            throw e<"õ">(var9, 8427295849432576175L, var4);
         }

         var10000 = var2;
      }

      label33: {
         try {
            if (var6 != null) {
               break label33;
            }

            if (var10000 != 0) {
               return new wX(this.W() + var1, this.O() + var2, this.S() + var3);
            }
         } catch (Pl var8) {
            throw e<"õ">(var8, 8427295849432576175L, var4);
         }

         var10000 = var3;
      }

      try {
         if (var10000 == 0) {
            return this;
         }
      } catch (Pl var7) {
         throw e<"õ">(var7, 8427295849432576175L, var4);
      }

      return new wX(this.W() + var1, this.O() + var2, this.S() + var3);
   }

   public wX C(wq var1) {
      return this.z(var1.W(), var1.O(), var1.S());
   }

   public wX P() {
      return this.I(iq.w);
   }

   public wX e(int var1) {
      return this.O(iq.w, var1);
   }

   public wX W() {
      return this.I(iq.b);
   }

   public wX p(int var1) {
      return this.O(iq.b, var1);
   }

   public wX h() {
      return this.I(iq.M);
   }

   public wX R() {
      return this.I(iq.D);
   }

   public wX V() {
      return this.I(iq.o);
   }

   public wX Z() {
      return this.I(iq.Y);
   }

   public wX U(int var1) {
      return this.O(iq.M, var1);
   }

   public wX j(int var1) {
      return this.O(iq.D, var1);
   }

   public wX H(int var1) {
      return this.O(iq.o, var1);
   }

   public wX m(int var1) {
      return this.O(iq.Y, var1);
   }

   public wX I(iq var1) {
      return new wX(this.W() + var1.K(), this.O() + var1.s(), this.S() + var1.V());
   }

   public wX O(iq var1, int var2) {
      try {
         if (var2 == 0) {
            return this;
         }
      } catch (Pl var3) {
         throw a(var3);
      }

      return new wX(this.W() + var1.K() * var2, this.O() + var1.s() * var2, this.S() + var1.V() * var2);
   }

   public wX o(CU var1, int var2) {
      try {
         if (var2 == 0) {
            return this;
         }
      } catch (Pl var6) {
         throw a(var6);
      }

      int var10000;
      label50: {
         try {
            if (var1 == CU.h) {
               var10000 = var2;
               break label50;
            }
         } catch (Pl var9) {
            throw a(var9);
         }

         var10000 = 0;
      }

      int var3 = var10000;

      label42: {
         try {
            if (var1 == CU.G) {
               var10000 = var2;
               break label42;
            }
         } catch (Pl var8) {
            throw a(var8);
         }

         var10000 = 0;
      }

      int var4 = var10000;

      label34: {
         try {
            if (var1 == CU.V) {
               var10000 = var2;
               break label34;
            }
         } catch (Pl var7) {
            throw a(var7);
         }

         var10000 = 0;
      }

      int var5 = var10000;
      return new wX(this.W() + var3, this.O() + var4, this.S() + var5);
   }

   public wX q(int var1) {
      return new wX(this.W(), var1, this.S());
   }

   public wX D() {
      return this;
   }

   public static Iterable<wX> K(wX var0, wX var1) {
      int var10000 = Math.min(var0.W(), var1.W());
      int var10001 = Math.min(var0.O(), var1.O());
      int var10002 = Math.min(var0.S(), var1.S());
      int var10003 = Math.max(var0.W(), var1.W());
      Object[] var10007 = new Object[]{null, null, null, null, null, Math.max(var0.S(), var1.S())};
      var10007[4] = Math.max(var0.O(), var1.O());
      var10007[3] = var10003;
      var10007[2] = var10002;
      var10007[1] = var10001;
      var10007[0] = var10000;
      return h(var10007);
   }

   public static Stream<wX> F(wX var0, wX var1) {
      return StreamSupport.stream(K(var0, var1).spliterator(), false);
   }

   public static Stream<wX> U(W5 var0) {
      int var10000 = (int)Math.floor(var0.Z);
      int var10001 = (int)Math.floor(var0.p);
      int var10002 = (int)Math.floor(var0.c);
      int var10003 = (int)Math.floor(var0.U);
      int var10004 = (int)Math.floor(var0.I);
      Object[] var10007 = new Object[]{null, null, null, null, null, (int)Math.floor(var0.D)};
      var10007[4] = var10004;
      var10007[3] = var10003;
      var10007[2] = var10002;
      var10007[1] = var10001;
      var10007[0] = var10000;
      return StreamSupport.stream(h(var10007).spliterator(), false);
   }

   private static Iterable h(Object[] var0) {
      int var2 = (Integer)var0[4];
      int var6 = (Integer)var0[2];
      int var1 = (Integer)var0[0];
      int var5 = (Integer)var0[5];
      int var3 = (Integer)var0[3];
      int var4 = (Integer)var0[1];
      int var7 = var3 - var1 + 1;
      int var8 = var2 - var4 + 1;
      int var9 = var5 - var6 + 1;
      int var10 = var7 * var8 * var9;
      return () -> new bw(var10, var7, var8, var1, var4, var6);
   }

   static {
      b();
      long var11 = a ^ 122900679619398L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var19 = new long[7];
      int var16 = 0;
      String var17 = "*\u0017b¾m\u0081mëû\u001b\u00074¤¤çû´áñ\u009c¦ô ?~3\u001fòã#kJðN²©\u0094¤vÛ";
      int var18 = "*\u0017b¾m\u0081mëû\u001b\u00074¤¤çû´áñ\u009c¦ô ?~3\u001fòã#kJðN²©\u0094¤vÛ".length();
      byte var15 = 0;

      label50:
      while (true) {
         int var10001 = var15;
         var15 += 8;
         byte[] var20 = var17.substring(var10001, var15).getBytes("ISO-8859-1");
         long[] var26 = var19;
         var10001 = var16++;
         long var34 = (var20[0] & 255L) << 56
            | (var20[1] & 255L) << 48
            | (var20[2] & 255L) << 40
            | (var20[3] & 255L) << 32
            | (var20[4] & 255L) << 24
            | (var20[5] & 255L) << 16
            | (var20[6] & 255L) << 8
            | var20[7] & 255L;
         byte var39 = -1;

         while (true) {
            long var21 = var34;
            byte[] var23 = var13.doFinal(
               new byte[]{
                  (byte)(var21 >>> 56),
                  (byte)(var21 >>> 48),
                  (byte)(var21 >>> 40),
                  (byte)(var21 >>> 32),
                  (byte)(var21 >>> 24),
                  (byte)(var21 >>> 16),
                  (byte)(var21 >>> 8),
                  (byte)var21
               }
            );
            long var44 = (var23[0] & 255L) << 56
               | (var23[1] & 255L) << 48
               | (var23[2] & 255L) << 40
               | (var23[3] & 255L) << 32
               | (var23[4] & 255L) << 24
               | (var23[5] & 255L) << 16
               | (var23[6] & 255L) << 8
               | var23[7] & 255L;
            switch (var39) {
               case 0:
                  var26[var10001] = var44;
                  if (var15 >= var18) {
                     j = var19;
                     k = new ConcurrentHashMap();
                     U = b<"l">(21245, var11 ^ 7346579660828000097L);
                     l = b<"l">(21245, var11 ^ 7346579660828000097L);
                     S = b<"l">(20613, var11 ^ 4894044842987175192L);
                     T = b<"l">(10537, var11 ^ 2461784324856726704L);
                     q = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[4];
                     int var3 = 0;
                     String var4 = "³cß÷\u0086\"pz\u0016\u0091`çZ\u0000¿9";
                     int var5 = "³cß÷\u0086\"pz\u0016\u0091`çZ\u0000¿9".length();
                     byte var2 = 0;

                     label34:
                     while (true) {
                        int var31 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var31, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var31 = var3++;
                        long var37 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var42 = -1;

                        while (true) {
                           long var8 = var37;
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
                           var44 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var42) {
                              case 0:
                                 var28[var31] = var44;
                                 if (var2 >= var5) {
                                    n = var6;
                                    o = new ConcurrentHashMap();
                                    M = c<"y">(17857, var11 ^ 1474132142305050434L);
                                    h = c<"y">(18448, var11 ^ 5767091036702143121L);
                                    t = c<"y">(18448, var11 ^ 5767091036702143121L);
                                    e = new wX(0, 0, 0);
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var31] = var44;
                                 if (var2 < var5) {
                                    continue label34;
                                 }

                                 var4 = "\u0018\u0006\u0082ÓÜ\u009d\u0015'\\\u0081¤%ü\u009e\f<";
                                 var5 = "\u0018\u0006\u0082ÓÜ\u009d\u0015'\\\u0081¤%ü\u009e\f<".length();
                                 var2 = 0;
                           }

                           byte var33 = var2;
                           var2 += 8;
                           var7 = var4.substring(var33, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var31 = var3++;
                           var37 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var42 = 0;
                        }
                     }
                  }
                  break;
               default:
                  var26[var10001] = var44;
                  if (var15 < var18) {
                     continue label50;
                  }

                  var17 = "´÷2FÌ\u0082\u0019nU\u0085\u0015¢íVÉq";
                  var18 = "´÷2FÌ\u0082\u0019nU\u0085\u0015¢íVÉq".length();
                  var15 = 0;
            }

            byte var30 = var15;
            var15 += 8;
            var20 = var17.substring(var30, var15).getBytes("ISO-8859-1");
            var26 = var19;
            var10001 = var16++;
            var34 = (var20[0] & 255L) << 56
               | (var20[1] & 255L) << 48
               | (var20[2] & 255L) << 40
               | (var20[3] & 255L) << 32
               | (var20[4] & 255L) << 24
               | (var20[5] & 255L) << 16
               | (var20[6] & 255L) << 8
               | var20[7] & 255L;
            var39 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31884;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = k.get(var14);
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
      long var5 = j[var3];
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
      Object[] var9 = (Object[])m.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            m.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/wX", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = k.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/wX" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 11152;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = o.get(var14);
      if (var10000 != null) {
         return (Long)var10000;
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
      long var5 = n[var3];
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
      Object[] var9 = (Object[])q.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            q.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/wX", var15);
      }

      long var16 = (var10[0] & 255L) << 56
         | (var10[1] & 255L) << 48
         | (var10[2] & 255L) << 40
         | (var10[3] & 255L) << 32
         | (var10[4] & 255L) << 24
         | (var10[5] & 255L) << 16
         | (var10[6] & 255L) << 8
         | var10[7] & 255L;
      Long var17 = var16;
      var10000 = o.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Long)var10000;
   }

   private static long a(int var0, long var1, long var3, int var5, long var6) {
      if (var0 == var5 && var1 == var6) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static long c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = c(var4, var5);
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
         throw new RuntimeException("a/wX" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (w[var4] != null) {
         return var4;
      }

      Object var5 = v[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 58;
         case 1 -> 53;
         case 2 -> 46;
         case 3 -> 20;
         case 4 -> 8;
         case 5 -> 24;
         case 6 -> 21;
         case 7 -> 6;
         case 8 -> 51;
         case 9 -> 29;
         case 10 -> 7;
         case 11 -> 62;
         case 12 -> 12;
         case 13 -> 28;
         case 14 -> 38;
         case 15 -> 40;
         case 16 -> 54;
         case 17 -> 47;
         case 18 -> 1;
         case 19 -> 31;
         case 20 -> 2;
         case 21 -> 61;
         case 22 -> 25;
         case 23 -> 18;
         case 24 -> 56;
         case 25 -> 35;
         case 26 -> 22;
         case 27 -> 57;
         case 28 -> 55;
         case 29 -> 16;
         case 30 -> 44;
         case 31 -> 14;
         case 32 -> 17;
         case 33 -> 45;
         case 34 -> 27;
         case 35 -> 39;
         case 36 -> 26;
         case 37 -> 60;
         case 38 -> 37;
         case 39 -> 15;
         case 40 -> 48;
         case 41 -> 30;
         case 42 -> 4;
         case 43 -> 19;
         case 44 -> 9;
         case 45 -> 13;
         case 46 -> 34;
         case 47 -> 11;
         case 48 -> 63;
         case 49 -> 33;
         case 50 -> 41;
         case 51 -> 42;
         case 52 -> 36;
         case 53 -> 50;
         case 54 -> 32;
         case 55 -> 0;
         case 56 -> 43;
         case 57 -> 5;
         case 58 -> 49;
         case 59 -> 10;
         case 60 -> 23;
         case 61 -> 59;
         case 62 -> 3;
         default -> 52;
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

      w[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      v[0] = "-K\u00191";
      v[1] = "IM%~";
      v[2] = "S~\u001ef";
      v[3] = "`\u0010\u0017\u000e*A\u0000";
      v[4] = "JVu%J+AYdj+%JR`0";
      v[5] = "\u001e-\u0003;c@H.\r5\u0019\u0000'o\u000b7k@]'\u001af~~";
      v[6] = "pw\u000e;\u0012,b3\u000eQ\u0014B+4\u00027\r2*}\u001b<}{*o\u0007!\rzcv\fQ";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = v[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(w[var4], false, wX.class.getClassLoader());
            v[var4] = var5;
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
      Object var5 = v[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = w[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            v[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  v[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(323175956627684L, 0L);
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
      Object var5 = v[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = w[var4];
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
            v[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(323175956627684L, 0L);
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
                  v[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(323175956627684L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'Y' && var8 != 'Z' && var8 != 253 && var8 != 236) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)v[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 186) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 245) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)v[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Y') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'Z') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 253) {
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

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/wX" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
