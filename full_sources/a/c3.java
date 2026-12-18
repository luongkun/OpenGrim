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
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.function.IntFunction;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class c3 {
   private static final int n;
   private final IntFunction<int @Nullable []> B;
   private final AtomicReferenceArray<int[]> N;
   private final AtomicIntegerArray G;
   private volatile int v;
   private long e;
   private static final long a = odd.tu(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long f;
   private static final Object[] g = new Object[8];
   private static final String[] h = new String[8];

   c3(long/* @Nullable */ var1, IntFunction var3) {
      var1 = a ^ var1;
      super();
      this.N = new AtomicReferenceArray<>(a<"w">(30478, 2194151497277886547L ^ var1));
      this.G = new AtomicIntegerArray(a<"w">(30478, 2194151497277886547L ^ var1));
      this.v = a<"w">(2261, 977683351542378377L ^ var1);
      this.e = System.nanoTime();
      this.B = var3;
   }

   void K(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/c3.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -5750878142389178958
      // 15: lload 2
      // 16: invokedynamic u (JJ)I bsm=a/c3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: istore 4
      // 1d: iload 4
      // 1f: invokestatic java/lang/System.nanoTime ()J
      // 22: lstore 5
      // 24: ifeq 53
      // 27: lload 5
      // 29: aload 0
      // 2a: getfield a/c3.e J
      // 2d: lsub
      // 2e: getstatic a/c3.f J
      // 31: lcmp
      // 32: ifge 4d
      // 35: goto 42
      // 38: ldc2_w -5750906767789339878
      // 3b: lload 2
      // 3c: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/c3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: return
      // 43: ldc2_w -5750906767789339878
      // 46: lload 2
      // 47: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/c3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: aload 0
      // 4e: lload 5
      // 50: putfield a/c3.e J
      // 53: aload 0
      // 54: getfield a/c3.v I
      // 57: bipush 1
      // 58: iadd
      // 59: istore 7
      // 5b: aload 0
      // 5c: iload 7
      // 5e: iload 4
      // 60: ifeq 74
      // 63: ifne 77
      // 66: goto 73
      // 69: ldc2_w -5750906767789339878
      // 6c: lload 2
      // 6d: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/c3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: athrow
      // 73: bipush 1
      // 74: goto 79
      // 77: iload 7
      // 79: putfield a/c3.v I
      // 7c: return
      // try (19 -> 27): 28 a/Pl
      // try (20 -> 33): 33 a/Pl
      // try (45 -> 50): 51 a/Pl
   }

   int @Nullable [] y(Object[] param1) {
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
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 2
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 3
      // 15: pop
      // 16: getstatic a/c3.a J
      // 19: lload 3
      // 1a: lxor
      // 1b: lstore 3
      // 1c: ldc2_w 4064056137844709883
      // 1f: lload 3
      // 20: invokedynamic u (JJ)I bsm=a/c3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: istore 5
      // 27: iload 2
      // 28: iload 5
      // 2a: ifne 3e
      // 2d: iflt 66
      // 30: goto 3d
      // 33: ldc2_w 4064082244140417868
      // 36: lload 3
      // 37: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/c3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: iload 2
      // 3e: iload 5
      // 40: lload 3
      // 41: lconst_1
      // 42: lcmp
      // 43: ifle 56
      // 46: ifne 82
      // 49: sipush 30478
      // 4c: ldc2_w 2194152329708714427
      // 4f: lload 3
      // 50: lxor
      // 51: invokedynamic w (IJ)I bsm=a/c3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: if_icmplt 7e
      // 59: goto 66
      // 5c: ldc2_w 4064082244140417868
      // 5f: lload 3
      // 60: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/c3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: aload 0
      // 67: getfield a/c3.B Ljava/util/function/IntFunction;
      // 6a: iload 2
      // 6b: invokeinterface java/util/function/IntFunction.apply (I)Ljava/lang/Object; 2
      // 70: checkcast [I
      // 73: areturn
      // 74: ldc2_w 4064082244140417868
      // 77: lload 3
      // 78: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/c3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: athrow
      // 7e: aload 0
      // 7f: getfield a/c3.v I
      // 82: istore 6
      // 84: aload 0
      // 85: iload 5
      // 87: ifne d7
      // 8a: getfield a/c3.G Ljava/util/concurrent/atomic/AtomicIntegerArray;
      // 8d: iload 2
      // 8e: invokevirtual java/util/concurrent/atomic/AtomicIntegerArray.get (I)I
      // 91: iload 6
      // 93: if_icmpeq cf
      // 96: goto a3
      // 99: ldc2_w 4064082244140417868
      // 9c: lload 3
      // 9d: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/c3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: athrow
      // a3: aload 0
      // a4: getfield a/c3.N Ljava/util/concurrent/atomic/AtomicReferenceArray;
      // a7: iload 2
      // a8: aload 0
      // a9: getfield a/c3.B Ljava/util/function/IntFunction;
      // ac: iload 2
      // ad: invokeinterface java/util/function/IntFunction.apply (I)Ljava/lang/Object; 2
      // b2: checkcast [I
      // b5: invokevirtual java/util/concurrent/atomic/AtomicReferenceArray.set (ILjava/lang/Object;)V
      // b8: aload 0
      // b9: getfield a/c3.G Ljava/util/concurrent/atomic/AtomicIntegerArray;
      // bc: iload 2
      // bd: iload 6
      // bf: invokevirtual java/util/concurrent/atomic/AtomicIntegerArray.set (II)V
      // c2: goto cf
      // c5: ldc2_w 4064082244140417868
      // c8: lload 3
      // c9: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/c3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ce: athrow
      // cf: aload 0
      // d0: getfield a/c3.N Ljava/util/concurrent/atomic/AtomicReferenceArray;
      // d3: iload 2
      // d4: invokevirtual java/util/concurrent/atomic/AtomicReferenceArray.get (I)Ljava/lang/Object;
      // d7: checkcast [I
      // da: areturn
      // try (22 -> 26): 27 a/Pl
      // try (32 -> 44): 45 a/Pl
      // try (38 -> 55): 55 a/Pl
      // try (62 -> 70): 71 a/Pl
      // try (65 -> 89): 90 a/Pl
   }

   static {
      a();
      long var5 = a ^ 87078738702289L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var13 = new long[3];
      int var10 = 0;
      String var11 = "Fb\u0003Ö\u0082\u0004\\©»Æ¸\u00928\\Õß\u0005/V!B\r±§";
      int var12 = "Fb\u0003Ö\u0082\u0004\\©»Æ¸\u00928\\Õß\u0005/V!B\r±§".length();
      byte var9 = 0;

      do {
         int var10001 = var9;
         var9 += 8;
         byte[] var14 = var11.substring(var10001, var9).getBytes("ISO-8859-1");
         var10001 = var10++;
         long var15 = (var14[0] & 255L) << 56
            | (var14[1] & 255L) << 48
            | (var14[2] & 255L) << 40
            | (var14[3] & 255L) << 32
            | (var14[4] & 255L) << 24
            | (var14[5] & 255L) << 16
            | (var14[6] & 255L) << 8
            | var14[7] & 255L;
         byte[] var17 = var7.doFinal(
            new byte[]{
               (byte)(var15 >>> 56),
               (byte)(var15 >>> 48),
               (byte)(var15 >>> 40),
               (byte)(var15 >>> 32),
               (byte)(var15 >>> 24),
               (byte)(var15 >>> 16),
               (byte)(var15 >>> 8),
               (byte)var15
            }
         );
         long var10004 = (var17[0] & 255L) << 56
            | (var17[1] & 255L) << 48
            | (var17[2] & 255L) << 40
            | (var17[3] & 255L) << 32
            | (var17[4] & 255L) << 24
            | (var17[5] & 255L) << 16
            | (var17[6] & 255L) << 8
            | var17[7] & 255L;
         byte var23 = -1;
         var13[var10001] = var10004;
      } while (var9 < var12);

      b = var13;
      c = new ConcurrentHashMap();
      n = a<"w">(18587, var5 ^ 2615829303101937480L);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 1676756153693000554L;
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
      long var22 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      byte var20 = -1;
      f = var22;
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 30418;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = c.get(var14);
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
         throw new RuntimeException("a/c3", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = c.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/c3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      }

      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 30;
         case 1 -> 13;
         case 2 -> 40;
         case 3 -> 9;
         case 4 -> 60;
         case 5 -> 29;
         case 6 -> 57;
         case 7 -> 5;
         case 8 -> 22;
         case 9 -> 14;
         case 10 -> 54;
         case 11 -> 20;
         case 12 -> 53;
         case 13 -> 2;
         case 14 -> 12;
         case 15 -> 24;
         case 16 -> 46;
         case 17 -> 62;
         case 18 -> 6;
         case 19 -> 59;
         case 20 -> 39;
         case 21 -> 31;
         case 22 -> 3;
         case 23 -> 44;
         case 24 -> 18;
         case 25 -> 50;
         case 26 -> 37;
         case 27 -> 36;
         case 28 -> 33;
         case 29 -> 8;
         case 30 -> 0;
         case 31 -> 32;
         case 32 -> 27;
         case 33 -> 51;
         case 34 -> 43;
         case 35 -> 45;
         case 36 -> 58;
         case 37 -> 15;
         case 38 -> 47;
         case 39 -> 7;
         case 40 -> 26;
         case 41 -> 48;
         case 42 -> 16;
         case 43 -> 11;
         case 44 -> 25;
         case 45 -> 1;
         case 46 -> 52;
         case 47 -> 35;
         case 48 -> 4;
         case 49 -> 23;
         case 50 -> 49;
         case 51 -> 38;
         case 52 -> 21;
         case 53 -> 10;
         case 54 -> 28;
         case 55 -> 34;
         case 56 -> 17;
         case 57 -> 55;
         case 58 -> 41;
         case 59 -> 19;
         case 60 -> 42;
         case 61 -> 56;
         case 62 -> 63;
         default -> 61;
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

      h[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      g[0] = "\u0002|$2";
      g[1] = int.class;
      h[1] = "java/lang/Integer";
      g[2] = "i\r|S";
      g[3] = "Ew?z";
      g[4] = "*_.\u0018ij!P?W\bd*[;\r";
      g[5] = "\u0012tM\u001af\u001e\u000eo\u001dq]f\u00044D\u001cp[\u0004jDq";
      g[6] = "\u001dm{q\u0005\"]wu3nz$31g\u0014oZbz1\u000f\u0013\u001e2`w\u0012mOy6ln";
      g[7] = "\u001d&}7D\u000f\u0001=-\\mw\u000bft1RJ\u000b8t\\";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, c3.class.getClassLoader());
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            g[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  g[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(306685338300963L, 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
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
            g[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(306685338300963L, 0L);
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
                  g[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(306685338300963L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 235 && var8 != 251 && var8 != 163 && var8 != 'O') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 248) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'u') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 235) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 251) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 163) {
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
         throw new RuntimeException("a/c3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
