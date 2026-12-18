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

public class wq {
   public static final wq p;
   private int g;
   private int s;
   private int Z;
   private static final long b = odd.Fb(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map f = new HashMap(13);
   private static final long i;
   private static final Object[] r = new Object[7];
   private static final String[] u = new String[7];

   public wq(int var1, int var2, int var3) {
      this.g = var1;
      this.s = var2;
      this.Z = var3;
   }

   public int W() {
      return this.g;
   }

   public int O() {
      return this.s;
   }

   public int S() {
      return this.Z;
   }

   protected wq m(int var1) {
      this.g = var1;
      return this;
   }

   protected wq N(int var1) {
      this.s = var1;
      return this;
   }

   protected wq K(int var1) {
      this.Z = var1;
      return this;
   }

   public wq K() {
      return this.u(iq.w, 1);
   }

   public wq u(iq var1, int var2) {
      try {
         if (var2 == 0) {
            return this;
         }
      } catch (Pl var3) {
         throw b(var3);
      }

      return new wq(this.W() + var1.K() * var2, this.O() + var1.s() * var2, this.S() + var1.V() * var2);
   }

   public double G(wq var1) {
      double var2 = (double)this.W() - var1.W();
      double var4 = (double)this.O() - var1.O();
      double var6 = (double)this.S() - var1.S();
      return var2 * var2 + var4 * var4 + var6 * var6;
   }

   public int H(CU var1) {
      return var1.M(this.g, this.s, this.Z);
   }

   @Override
   public boolean equals(Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/wq.b J
      // 03: ldc2_w 34214740188474
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -1121059857683682735
      // 0b: lload 2
      // 0c: invokedynamic Ë (JJ)[La/AY; bsm=a/wq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 4
      // 16: ifnonnull 37
      // 19: aload 1
      // 1a: if_acmpne 36
      // 1d: goto 2a
      // 20: ldc2_w -1120901206204681649
      // 23: lload 2
      // 24: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/wq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: bipush 1
      // 2b: ireturn
      // 2c: ldc2_w -1120901206204681649
      // 2f: lload 2
      // 30: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/wq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: aload 4
      // 39: ifnonnull 5d
      // 3c: instanceof a/wq
      // 3f: ifeq e7
      // 42: goto 4f
      // 45: ldc2_w -1120901206204681649
      // 48: lload 2
      // 49: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/wq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: aload 1
      // 50: goto 5d
      // 53: ldc2_w -1120901206204681649
      // 56: lload 2
      // 57: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/wq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: checkcast a/wq
      // 60: astore 5
      // 62: aload 0
      // 63: aload 4
      // 65: ifnonnull 8e
      // 68: invokevirtual a/wq.W ()I
      // 6b: aload 5
      // 6d: invokevirtual a/wq.W ()I
      // 70: if_icmpne e7
      // 73: goto 80
      // 76: ldc2_w -1120901206204681649
      // 79: lload 2
      // 7a: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/wq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: athrow
      // 80: aload 0
      // 81: goto 8e
      // 84: ldc2_w -1120901206204681649
      // 87: lload 2
      // 88: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/wq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: athrow
      // 8e: aload 4
      // 90: ifnonnull b9
      // 93: invokevirtual a/wq.O ()I
      // 96: aload 5
      // 98: invokevirtual a/wq.O ()I
      // 9b: if_icmpne e7
      // 9e: goto ab
      // a1: ldc2_w -1120901206204681649
      // a4: lload 2
      // a5: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/wq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: athrow
      // ab: aload 0
      // ac: goto b9
      // af: ldc2_w -1120901206204681649
      // b2: lload 2
      // b3: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/wq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b8: athrow
      // b9: invokevirtual a/wq.S ()I
      // bc: aload 4
      // be: ifnonnull e4
      // c1: aload 5
      // c3: invokevirtual a/wq.S ()I
      // c6: if_icmpne e7
      // c9: goto d6
      // cc: ldc2_w -1120901206204681649
      // cf: lload 2
      // d0: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/wq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d5: athrow
      // d6: bipush 1
      // d7: goto e4
      // da: ldc2_w -1120901206204681649
      // dd: lload 2
      // de: invokedynamic Ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/wq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e3: athrow
      // e4: goto e8
      // e7: bipush 0
      // e8: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 20): 20 a/Pl
      // try (25 -> 29): 30 a/Pl
      // try (27 -> 35): 36 a/Pl
      // try (42 -> 49): 50 a/Pl
      // try (45 -> 55): 56 a/Pl
      // try (60 -> 66): 67 a/Pl
      // try (62 -> 72): 73 a/Pl
      // try (77 -> 83): 84 a/Pl
      // try (80 -> 89): 90 a/Pl
   }

   @Override
   public int hashCode() {
      long var1 = b ^ 57271037264383L;
      return (this.O() + this.S() * (int)i) * (int)i + this.W();
   }

   public String c() {
      long var1 = b ^ 125438415602406L;
      return this.W() + a<"b">(1288, 3807284162679075039L ^ var1) + this.O() + a<"b">(1288, 3807284162679075039L ^ var1) + this.S();
   }

   @Override
   public String toString() {
      long var1 = b ^ 23967267293805L;
      String var10000 = this.getClass().getSimpleName();
      int var10001 = this.W();
      int var3 = this.S();
      int var4 = this.O();
      int var5 = var10001;
      return var10000
         + a<"b">(14583, 1829091157278836138L ^ var1)
         + var5
         + a<"b">(14159, 7856213222841403921L ^ var1)
         + var4
         + a<"b">(26302, 6440059586180094945L ^ var1)
         + var3
         + "}";
   }

   static {
      a();
      long var5 = b ^ 134237055644096L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[4];
      int var12 = 0;
      String var11 = "°\u0080MAºC\u008b;©'¸VNtbC\u0010ÿëÉ[ Ô\u0000QÁ%¤æ%M\u008b\u0099";
      int var13 = "°\u0080MAºC\u008b;©'¸VNtbC\u0010ÿëÉ[ Ô\u0000QÁ%¤æ%M\u008b\u0099".length();
      char var10 = 16;
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var11.substring(++var17, var17 + var10);
         byte var10001 = -1;

         while (true) {
            byte[] var15 = var7.doFinal(var18.getBytes("ISO-8859-1"));
            String var26 = a(var15).intern();
            switch (var10001) {
               case 0:
                  var14[var12++] = var26;
                  if ((var17 += var10) >= var13) {
                     c = var14;
                     d = new ConcurrentHashMap();
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 5605619370590820889L;
                     byte[] var4 = var0.doFinal(
                        new byte[]{
                           (byte)(var2 >>> 56),
                           (byte)(var2 >>> 48),
                           (byte)(var2 >>> 40),
                           (byte)(var2 >>> 32),
                           (byte)(var2 >>> 24),
                           (byte)(var2 >>> 16),
                           (byte)(var2 >>> 8),
                           (byte)var2
                        }
                     );
                     long var30 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     var10001 = -1;
                     i = var30;
                     p = new wq(0, 0, 0);
                     return;
                  }

                  var10 = var11.charAt(var17);
                  break;
               default:
                  var14[var12++] = var26;
                  if ((var17 += var10) < var13) {
                     var10 = var11.charAt(var17);
                     continue label37;
                  }

                  var11 = "*6ú\u000e\u00873<\u0010GPØ°¦, X\u0010XVÜK\\\u0089\u000fgy\u0000úE\u009bï«H";
                  var13 = "*6ú\u000e\u00873<\u0010GPØ°¦, X\u0010XVÜK\\\u0089\u000fgy\u0000úE\u009bï«H".length();
                  var10 = 16;
                  var17 = -1;
            }

            var18 = var11.substring(++var17, var17 + var10);
            var10001 = 0;
         }
      }
   }

   private static Pl b(Pl var0) {
      return var0;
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 23160;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = d.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])f.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            f.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/wq", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = c[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = d.putIfAbsent(var10, var13);
      if (var10000 == null) {
         var10000 = var13;
      }

      return (String)var10000;
   }

   private static String a(int var0, long var1, String var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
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
         throw new RuntimeException("a/wq" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (u[var4] != null) {
         return var4;
      }

      Object var5 = r[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 47;
         case 1 -> 12;
         case 2 -> 36;
         case 3 -> 57;
         case 4 -> 18;
         case 5 -> 48;
         case 6 -> 19;
         case 7 -> 35;
         case 8 -> 23;
         case 9 -> 37;
         case 10 -> 8;
         case 11 -> 21;
         case 12 -> 41;
         case 13 -> 55;
         case 14 -> 30;
         case 15 -> 25;
         case 16 -> 15;
         case 17 -> 58;
         case 18 -> 34;
         case 19 -> 45;
         case 20 -> 5;
         case 21 -> 7;
         case 22 -> 60;
         case 23 -> 26;
         case 24 -> 46;
         case 25 -> 54;
         case 26 -> 49;
         case 27 -> 31;
         case 28 -> 38;
         case 29 -> 2;
         case 30 -> 3;
         case 31 -> 4;
         case 32 -> 62;
         case 33 -> 11;
         case 34 -> 53;
         case 35 -> 59;
         case 36 -> 63;
         case 37 -> 13;
         case 38 -> 14;
         case 39 -> 32;
         case 40 -> 39;
         case 41 -> 0;
         case 42 -> 43;
         case 43 -> 44;
         case 44 -> 33;
         case 45 -> 16;
         case 46 -> 9;
         case 47 -> 17;
         case 48 -> 6;
         case 49 -> 1;
         case 50 -> 20;
         case 51 -> 61;
         case 52 -> 22;
         case 53 -> 56;
         case 54 -> 42;
         case 55 -> 24;
         case 56 -> 10;
         case 57 -> 40;
         case 58 -> 29;
         case 59 -> 28;
         case 60 -> 50;
         case 61 -> 51;
         case 62 -> 52;
         default -> 27;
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

      u[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      r[0] = "qD[U";
      r[1] = "F!eFpQ&";
      r[2] = "\u0019q8M";
      r[3] = ",#-=";
      r[4] = "\u001ep2\u0001\u0018\u0017\u0015\u007f#Ny\u0019\u001et'\u0014";
      r[5] = "\u00062x=B\u0001\r| \f\fo\u001a!;m\u0013\u000e\t}y\f";
      r[6] = "m|5\f\u0002M3j3\f|MT+5\f\u0006Ck-o\u000e\u0019'ns/\u000e\u0018\u0018h)-\u0011|";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = r[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(u[var4], false, wq.class.getClassLoader());
            r[var4] = var5;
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
      Object var5 = r[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = u[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            r[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  r[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(313065750981790L, 0L);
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
      Object var5 = r[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = u[var4];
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
            r[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(313065750981790L, 0L);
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
                  r[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(313065750981790L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 249 && var8 != 'q' && var8 != 165 && var8 != 193) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)r[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'B') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 203) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)r[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 249) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'q') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 165) {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/wq" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
