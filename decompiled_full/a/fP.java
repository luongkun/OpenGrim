package a;

import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
import java.lang.foreign.ValueLayout.OfLong;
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
import java.util.Objects;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

class fP implements DA {
   private MemorySegment L;
   private int W;
   private wx[] j;
   private WE[] m;
   final ld this$0;
   private static final long a = odd.oT(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[21];
   private static final String[] f = new String[21];

   private fP(ld var1) {
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
      this.L = MemorySegment.NULL;
      this.j = new wx[0];
      this.m = new WE[0];
   }

   void l(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 2
      // 0d: aaload
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 4
      // 16: pop
      // 17: getstatic a/fP.a J
      // 1a: lload 2
      // 1b: lxor
      // 1c: lstore 2
      // 1d: lload 2
      // 1e: dup2
      // 1f: ldc2_w 46546507373401
      // 22: lxor
      // 23: lstore 6
      // 25: dup2
      // 26: ldc2_w 909753208421
      // 29: lxor
      // 2a: lstore 8
      // 2c: pop2
      // 2d: ldc2_w 7385151126849678624
      // 30: lload 2
      // 31: invokedynamic µ (JJ)[Ljava/lang/String; bsm=a/fP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: astore 10
      // 38: aload 0
      // 39: aload 10
      // 3b: ifnonnull 72
      // 3e: aload 1
      // 3f: bipush 0
      // 40: aaload
      // 41: checkcast java/lang/foreign/MemorySegment
      // 44: putfield a/fP.L Ljava/lang/foreign/MemorySegment;
      // 47: aload 0
      // 48: iload 4
      // 4a: putfield a/fP.W I
      // 4d: iload 4
      // 4f: aload 0
      // 50: getfield a/fP.j [La/wx;
      // 53: arraylength
      // 54: if_icmple cb
      // 57: goto 64
      // 5a: ldc2_w 7384797290764439494
      // 5d: lload 2
      // 5e: invokedynamic µ (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/fP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: aload 0
      // 65: goto 72
      // 68: ldc2_w 7384797290764439494
      // 6b: lload 2
      // 6c: invokedynamic µ (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/fP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: athrow
      // 72: getfield a/fP.j [La/wx;
      // 75: arraylength
      // 76: istore 11
      // 78: aload 0
      // 79: aload 0
      // 7a: getfield a/fP.j [La/wx;
      // 7d: iload 4
      // 7f: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
      // 82: checkcast [La/wx;
      // 85: putfield a/fP.j [La/wx;
      // 88: aload 0
      // 89: aload 0
      // 8a: getfield a/fP.m [La/WE;
      // 8d: iload 4
      // 8f: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
      // 92: checkcast [La/WE;
      // 95: putfield a/fP.m [La/WE;
      // 98: iload 11
      // 9a: istore 12
      // 9c: iload 12
      // 9e: iload 4
      // a0: if_icmpge cb
      // a3: aload 0
      // a4: getfield a/fP.j [La/wx;
      // a7: iload 12
      // a9: new a/wx
      // ac: dup
      // ad: lload 8
      // af: invokespecial a/wx.<init> (J)V
      // b2: aastore
      // b3: aload 10
      // b5: aload 0
      // b6: getfield a/fP.m [La/WE;
      // b9: iload 12
      // bb: new a/WE
      // be: dup
      // bf: lload 6
      // c1: invokespecial a/WE.<init> (J)V
      // c4: aastore
      // c5: iinc 12 1
      // c8: ifnull 9c
      // cb: return
      // try (32 -> 48): 49 java/lang/IllegalStateException
      // try (35 -> 54): 55 java/lang/IllegalStateException
   }

   private long a(Object[] var1) {
      int var3 = (Integer)var1[0];
      int var2 = (Integer)var1[2];
      long var4 = (Long)var1[1];
      var4 = a ^ var4;
      Objects.checkIndex(var3, this.W);
      long var6 = a<"z">(25135, 800576102765290119L ^ var4) * var3;

      try {
         if (this.L.get(ValueLayout.JAVA_INT, var6) != var2) {
            throw new IllegalStateException((String)null);
         } else {
            return var6;
         }
      } catch (IllegalStateException var8) {
         throw b<"µ">(var8, -5919094706753715103L, var4);
      }
   }

   @Override
   public boolean G(int var1) {
      long var2 = a ^ 92139247485310L;
      long var4 = var2 ^ 53914100395169L;
      String[] var6 = b<"µ">(6906036797296759946L, var2);

      try {
         MemorySegment var10000 = this.L;
         OfLong var10001 = ValueLayout.JAVA_LONG;
         Object[] var10007 = new Object[]{null, null, 0};
         var10007[1] = var4;
         var10007[0] = var1;
         long var9;
         int var8 = (var9 = var10000.get(var10001, b<"Ë">(this, var10007, 6904527256327568818L, var2) + a<"z">(6295, 1266235788277901877L ^ var2)) - 0L) == 0L
            ? 0
            : (var9 < 0L ? -1 : 1);
         if (var6 != null) {
            return (boolean)var8;
         }

         if (var8) {
            return true;
         }
      } catch (IllegalStateException var7) {
         throw b<"µ">(var7, 6905823836006856300L, var2);
      }

      return false;
   }

   @Override
   public int a(int var1) {
      long var2 = a ^ 49973787500964L;
      long var4 = var2 ^ 87649008913531L;
      MemorySegment var10000 = this.L;
      OfLong var10001 = ValueLayout.JAVA_LONG;
      Object[] var10007 = new Object[]{null, null, 1};
      var10007[1] = var4;
      var10007[0] = var1;
      return (int)var10000.get(var10001, b<"Ë">(this, var10007, -4680453553470317208L, var2) + a<"z">(6295, 1266333939131681519L ^ var2));
   }

   @Override
   public float t(int var1) {
      long var2 = a ^ 112513783215852L;
      long var4 = var2 ^ 5019302894387L;
      MemorySegment var10000 = this.L;
      OfLong var10001 = ValueLayout.JAVA_LONG;
      Object[] var10007 = new Object[]{null, null, 2};
      var10007[1] = var4;
      var10007[0] = var1;
      return Float.intBitsToFloat((int)var10000.get(var10001, b<"Ë">(this, var10007, 2901439031741073952L, var2) + a<"z">(6295, 1266258226445917607L ^ var2)));
   }

   @Override
   public CharSequence L(int var1) {
      long var2 = a ^ 78507504509283L;
      long var4 = var2 ^ 86592499240864L;
      long var6 = var2 ^ 2964218010106L;
      long var8 = var2 ^ 41381980245180L;
      Object[] var10005 = new Object[]{null, null, 3};
      var10005[1] = var8;
      var10005[0] = var1;
      long var10 = b<"Ë">(this, var10005, -4626082615330415185L, var2);
      int var12 = this.L.get(ValueLayout.JAVA_INT, var10 + a<"z">(2428, 1257246207089023943L ^ var2));
      long var13 = this.L.get(ValueLayout.JAVA_LONG, var10 + a<"z">(800, 8089528113964913049L ^ var2));
      wx var10000 = this.j[var1];
      WE var10001 = this.m[var1];
      long var10003 = a<"z">(25434, 822449057490792928L ^ var2) * var12;
      Object[] var10006 = new Object[]{null, null, var6};
      var10006[1] = var10003;
      var10006[0] = var13;
      MemorySegment var15 = b<"Ë">(var10001, var10006, -4626567026188167062L, var2);
      var10006 = new Object[]{null, null, null, var4};
      var10006[2] = var12;
      var10006[1] = 0L;
      var10006[0] = var15;
      return b<"Ë">(var10000, var10006, -4626352404103856867L, var2);
   }

   @Override
   public @Nullable Object U(int var1) {
      long var2 = a ^ 23984471965773L;
      long var4 = var2 ^ 8584410165692L;
      long var6 = var2 ^ 130929330630034L;
      ld var10000 = this.this$0;
      MemorySegment var10001 = this.L;
      OfLong var10002 = ValueLayout.JAVA_LONG;
      Object[] var10008 = new Object[]{null, null, 4};
      var10008[1] = var6;
      var10008[0] = var1;
      long var8 = var10001.get(var10002, b<"Ë">(this, var10008, 2225491703162961025L, var2) + a<"z">(6295, 1266308233681939206L ^ var2));
      Object[] var10004 = new Object[]{null, var4};
      var10004[0] = var8;
      return b<"Ë">(var10000, var10004, 2226451416872345979L, var2);
   }

   static {
      a();
      long var0 = a ^ 76801933396727L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[5];
      int var5 = 0;
      String var6 = "]v\u007f¤z¥yb=(ª\u0085\u0081oClm\u009f \u0004ÆV\u0004ì";
      int var7 = "]v\u007f¤z¥yb=(ª\u0085\u0081oClm\u009f \u0004ÆV\u0004ì".length();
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
                     b = var8;
                     c = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "ã1\u0086ñg\u009bî\u009a\u0088EJ½×=þ\u0080";
                  var7 = "ã1\u0086ñg\u009bî\u009a\u0088EJ½×=þ\u0080".length();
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

   private static IllegalStateException a(IllegalStateException var0) {
      return var0;
   }

   private static long a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 11636;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = c.get(var14);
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
      long var5 = b[var3];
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
      Object[] var9 = (Object[])d.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/fP", var15);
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
      var10000 = c.putIfAbsent(var14, var17);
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

   private static long a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = a(var4, var5);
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
         throw new RuntimeException("a/fP" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 2;
         case 1 -> 4;
         case 2 -> 63;
         case 3 -> 58;
         case 4 -> 59;
         case 5 -> 22;
         case 6 -> 53;
         case 7 -> 57;
         case 8 -> 14;
         case 9 -> 7;
         case 10 -> 15;
         case 11 -> 9;
         case 12 -> 60;
         case 13 -> 32;
         case 14 -> 61;
         case 15 -> 50;
         case 16 -> 44;
         case 17 -> 10;
         case 18 -> 31;
         case 19 -> 0;
         case 20 -> 20;
         case 21 -> 39;
         case 22 -> 27;
         case 23 -> 49;
         case 24 -> 5;
         case 25 -> 28;
         case 26 -> 25;
         case 27 -> 21;
         case 28 -> 23;
         case 29 -> 52;
         case 30 -> 3;
         case 31 -> 35;
         case 32 -> 42;
         case 33 -> 6;
         case 34 -> 30;
         case 35 -> 43;
         case 36 -> 56;
         case 37 -> 47;
         case 38 -> 11;
         case 39 -> 29;
         case 40 -> 55;
         case 41 -> 26;
         case 42 -> 45;
         case 43 -> 51;
         case 44 -> 13;
         case 45 -> 18;
         case 46 -> 40;
         case 47 -> 1;
         case 48 -> 8;
         case 49 -> 37;
         case 50 -> 12;
         case 51 -> 46;
         case 52 -> 19;
         case 53 -> 54;
         case 54 -> 34;
         case 55 -> 36;
         case 56 -> 17;
         case 57 -> 24;
         case 58 -> 41;
         case 59 -> 38;
         case 60 -> 62;
         case 61 -> 33;
         case 62 -> 48;
         default -> 16;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      e[0] = "?(}K";
      e[1] = "b\u001b0\u0006\u00100\u0017;;\t\u0001\u007fv50\u0002\u0005%\u0002";
      e[2] = long.class;
      f[2] = "java/lang/Long";
      e[3] = "Nx^;";
      e[4] = "5\u0019R_\u001eU@9YP\u000f\u001a!7R[\u000b@U";
      e[5] = "D=\fp\nNO2\u001d?BM\\9\u0013vJ\fc9\u0017~V[}9\u001d|ALZ";
      e[6] = "\bs\fC";
      e[7] = "3j\u0010.:XFJ\u001b!+\u0017'D\u0010*/MS";
      e[8] = "\u00162g\u001bz;\u001d=vT\u0017?\u001d!B\u001f%\"\u0019=r\u001f";
      e[9] = "m;][";
      e[10] = "Ay\nR:\u001c4Y\u0001]+SUW\nV/\t!";
      e[11] = "au\u0017hp\u0002jz\u0006'\u0011\faq\u0002}";
      e[12] = "DCC\\I+OLR\u0013.+BGR\\\u000b\u0014ZCAX\"?MGEI\u000e(@";
      e[13] = "6<7!";
      e[14] = ">s\u0003\u000f\u0015&KS\b\u0000\u0004i6K\u001b\u0007\r ^";
      e[15] = "lAca\n}3\u0013'\u001cRG0\tia^!i\n*v;~k\u0015=-Z~l\u0015:\u001c";
      e[16] = "\u0002\u0015\u0002slI]D\u0000w\u0012;8GM!o\u001d^\u001eNbxx\u0003\u0019@{\u007f\tCG\u0002u\u0012";
      e[17] = "o~w\u0012p\u00060,3o(<=!,\u001d'V<|&SA\fk'>\t+\r6-po";
      e[18] = "\u0011<taDm\u0017%/m|@/d=3\u0001bI=>p\u0016\u0007\u0010=.;\u0019yS<rh|";
      e[19] = "+\u0007\u0014v\rWi\n\u0005hig\u0017]\u0004>\u0014Cq\u0004\u0007}\u0003&*\u0013\u0010nQVk\u0000\u001ari";
      e[20] = "\b'\u000e-%6U.\u000b~\u001a\u001e96\t)+1P$]+k\\";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, fP.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  e[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(780118814065043L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(780118814065043L, 0L);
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
                  e[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(780118814065043L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'Y' && var8 != 'j' && var8 != 'x' && var8 != 164) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 203) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 181) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Y') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'j') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'x') {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/fP" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
