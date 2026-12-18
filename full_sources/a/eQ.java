package a;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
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

class eQ {
   final Arena H;
   final MemorySegment j;
   long T;
   private final MethodHandle v;
   private static final long a = odd.zT(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final ConcurrentMap f;
   private static final Map g;
   private static final Object[] h = new Object[20];
   private static final String[] i = new String[20];

   eQ(Arena var1, long var2) {
      var2 = a ^ var2;
      long var4 = var2 ^ 9548572122583L;
      super();
      this.H = var1;
      this.j = var1.allocate(b<"l">(12888, 769955596954985931L ^ var2), b<"l">(23646, 3090052165021600718L ^ var2));
      this.v = c<"¥">(new Object[]{var4}, 8700036695522058892L, var2);
      c<"Á">(this, new Object[]{a<"f">(15948, 2452878222971656958L ^ var2)}, 8700066175744249671L, var2);
      if (c<"Á">(this, new Object[0], 8699635268173099476L, var2) != b<"l">(19916, 5065759154976561758L ^ var2)) {
         throw new IllegalStateException((String)null);
      }
   }

   MemorySegment m(Object[] var1) {
      int var2 = (Integer)var1[0];
      this.j.fill((byte)0);
      this.j.set(ValueLayout.JAVA_LONG, 0L, var2);
      return this.j;
   }

   void w(Object[] var1) {
      int var2 = (Integer)var1[0];
      this.j.setAtIndex(ValueLayout.JAVA_LONG, var2, (Long)var1[1]);
   }

   long k(Object[] var1) {
      this.T++;

      try {
         return (long)this.v.invokeExact((MemorySegment)this.j);
      } catch (RuntimeException | Error var3) {
         throw var3;
      } catch (Throwable var4) {
         throw new IllegalStateException(null, var4);
      }
   }

   String X(Object[] param1) {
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
      // 0c: getstatic a/eQ.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -7097869119427247896
      // 15: lload 2
      // 16: invokedynamic ¥ (JJ)[Ljava/lang/String; bsm=a/eQ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 0
      // 1c: sipush 4354
      // 1f: ldc2_w 6846477928727810165
      // 22: lload 2
      // 23: lxor
      // 24: invokedynamic f (IJ)I bsm=a/eQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: bipush 1
      // 2a: anewarray 4
      // 2d: dup_x1
      // 2e: swap
      // 2f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 32: bipush 0
      // 33: swap
      // 34: aastore
      // 35: ldc2_w -7099781642820883837
      // 38: lload 2
      // 39: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/foreign/MemorySegment; bsm=a/eQ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: pop
      // 3f: aload 0
      // 40: bipush 0
      // 41: anewarray 4
      // 44: ldc2_w -7097943429218823152
      // 47: lload 2
      // 48: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/eQ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: lstore 5
      // 4f: astore 4
      // 51: lload 5
      // 53: aload 4
      // 55: ifnonnull 7b
      // 58: lconst_0
      // 59: lcmp
      // 5a: ifne 79
      // 5d: goto 6a
      // 60: ldc2_w -7097769454109120332
      // 63: lload 2
      // 64: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/eQ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: athrow
      // 6a: ldc ""
      // 6c: goto 96
      // 6f: ldc2_w -7097769454109120332
      // 72: lload 2
      // 73: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/eQ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: lload 5
      // 7b: invokestatic java/lang/foreign/MemorySegment.ofAddress (J)Ljava/lang/foreign/MemorySegment;
      // 7e: sipush 27490
      // 81: ldc2_w 3208113731988543799
      // 84: lload 2
      // 85: lxor
      // 86: invokedynamic l (IJ)J bsm=a/eQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: invokeinterface java/lang/foreign/MemorySegment.reinterpret (J)Ljava/lang/foreign/MemorySegment; 3
      // 90: lconst_0
      // 91: invokeinterface java/lang/foreign/MemorySegment.getString (J)Ljava/lang/String; 3
      // 96: areturn
      // try (41 -> 47): 48 java/lang/IllegalStateException
      // try (44 -> 54): 54 java/lang/IllegalStateException
   }

   void x(Object[] var1) {
      long var4 = (Long)var1[1];
      long var2 = (Long)var1[0];
      var4 = a ^ var4;
      long var6 = var4 ^ 88060857354589L;
      if (var2 != 0L) {
         String var8 = c<"Á">(this, new Object[]{var6}, 7605936842470314911L, var4);

         IllegalStateException var10000;
         IllegalStateException var10001;
         Object var10002;
         label19: {
            try {
               var10000 = new IllegalStateException;
               var10001 = var10000;
               if (var8.isEmpty()) {
                  var10002 = null;
                  break label19;
               }
            } catch (IllegalStateException var9) {
               throw c<"¥">(var9, 7605978837216844870L, var4);
            }

            var10002 = null;
         }

         var10001./* $VF: Unable to resugar constructor */<init>((String)var10002);
         throw var10000;
      }
   }

   static {
      a();
      long var11 = a ^ 107211487151189L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var19 = new long[2];
      int var16 = 0;
      String var17 = "\u001b/\u0092@\u008c¼RÍªÌ\\±3ö2G";
      int var18 = "\u001b/\u0092@\u008c¼RÍªÌ\\±3ö2G".length();
      byte var15 = 0;

      do {
         int var10001 = var15;
         var15 += 8;
         byte[] var20 = var17.substring(var10001, var15).getBytes("ISO-8859-1");
         var10001 = var16++;
         long var21 = (var20[0] & 255L) << 56
            | (var20[1] & 255L) << 48
            | (var20[2] & 255L) << 40
            | (var20[3] & 255L) << 32
            | (var20[4] & 255L) << 24
            | (var20[5] & 255L) << 16
            | (var20[6] & 255L) << 8
            | var20[7] & 255L;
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
         long var10004 = (var23[0] & 255L) << 56
            | (var23[1] & 255L) << 48
            | (var23[2] & 255L) << 40
            | (var23[3] & 255L) << 32
            | (var23[4] & 255L) << 24
            | (var23[5] & 255L) << 16
            | (var23[6] & 255L) << 8
            | var23[7] & 255L;
         byte var34 = -1;
         var19[var10001] = var10004;
      } while (var15 < var18);

      b = var19;
      c = new ConcurrentHashMap();
      g = new HashMap(13);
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
      String var4 = "\u0019ãÔøÄ«|+«\\k\u0017×®0z";
      int var5 = "\u0019ãÔøÄ«|+«\\k\u0017×®0z".length();
      byte var2 = 0;

      label31:
      while (true) {
         int var28 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var28, var2).getBytes("ISO-8859-1");
         long[] var26 = var6;
         var28 = var3++;
         long var32 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var36 = -1;

         while (true) {
            long var8 = var32;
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
            long var39 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var36) {
               case 0:
                  var26[var28] = var39;
                  if (var2 >= var5) {
                     e = var6;
                     f = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var26[var28] = var39;
                  if (var2 < var5) {
                     continue label31;
                  }

                  var4 = "Ü5Î\u0013\u008b¯·Î\u0091½êLi \u0083ù";
                  var5 = "Ü5Î\u0013\u008b¯·Î\u0091½êLi \u0083ù".length();
                  var2 = 0;
            }

            byte var30 = var2;
            var2 += 8;
            var7 = var4.substring(var30, var2).getBytes("ISO-8859-1");
            var26 = var6;
            var28 = var3++;
            var32 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var36 = 0;
         }
      }
   }

   private static IllegalStateException a(IllegalStateException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 7180;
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
         throw new RuntimeException("a/eQ", var15);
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
         throw new RuntimeException("a/eQ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 12077;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = f.get(var14);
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
      long var5 = e[var3];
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
      Object[] var9 = (Object[])g.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            g.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/eQ", var15);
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
      var10000 = f.putIfAbsent(var14, var17);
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

   private static long b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = b(var4, var5);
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
         throw new RuntimeException("a/eQ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      }

      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 19;
         case 1 -> 25;
         case 2 -> 22;
         case 3 -> 9;
         case 4 -> 4;
         case 5 -> 5;
         case 6 -> 41;
         case 7 -> 16;
         case 8 -> 37;
         case 9 -> 49;
         case 10 -> 45;
         case 11 -> 31;
         case 12 -> 60;
         case 13 -> 39;
         case 14 -> 11;
         case 15 -> 32;
         case 16 -> 27;
         case 17 -> 48;
         case 18 -> 62;
         case 19 -> 36;
         case 20 -> 63;
         case 21 -> 8;
         case 22 -> 56;
         case 23 -> 6;
         case 24 -> 44;
         case 25 -> 26;
         case 26 -> 35;
         case 27 -> 33;
         case 28 -> 12;
         case 29 -> 59;
         case 30 -> 42;
         case 31 -> 51;
         case 32 -> 15;
         case 33 -> 24;
         case 34 -> 47;
         case 35 -> 53;
         case 36 -> 40;
         case 37 -> 28;
         case 38 -> 29;
         case 39 -> 57;
         case 40 -> 17;
         case 41 -> 46;
         case 42 -> 61;
         case 43 -> 10;
         case 44 -> 50;
         case 45 -> 43;
         case 46 -> 23;
         case 47 -> 30;
         case 48 -> 18;
         case 49 -> 13;
         case 50 -> 7;
         case 51 -> 21;
         case 52 -> 20;
         case 53 -> 58;
         case 54 -> 55;
         case 55 -> 54;
         case 56 -> 1;
         case 57 -> 52;
         case 58 -> 3;
         case 59 -> 2;
         case 60 -> 34;
         case 61 -> 38;
         case 62 -> 14;
         default -> 0;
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

      i[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      h[0] = "\fu[\u007f";
      h[1] = "l\u0007w1\u0010\u0011\u0019'|>\u0001^x)w5\u0005\u0004\f";
      h[2] = "n=\u0015f\u001c>e2\u0004)T=v9\n`\\|I9\u000eh@+W9\u0004jW<p";
      h[3] = "o\u0003\u0013\u0014";
      h[4] = "\u0012\u001aYN}\u0012g:RAl]\u001a\"AFe\u0014r";
      h[5] = "\u001c\nIwUGi*BxD\b\b$Is@R|";
      h[6] = long.class;
      i[6] = "java/lang/Long";
      h[7] = "\u001a\u0002'\u0016-W\u0011\r6YJW\u001c\u00066\u0016oh\u0004\u0002%\u0012FC\u0013\u0006!\u0003jT\u001e";
      h[8] = "6u6\u0006\u000b\u0002CU=\t\u001aM\"[6\u0002\u001e\u0017V";
      h[9] = "\u001bZH$@O\u0010UYk=W\u0003RP\"";
      h[10] = ":\nFB";
      h[11] = "3\u0011\b\rwLF1\u0003\u0002f\u0003'?\b\tbYS";
      h[12] = "\u000e4I}R~\u0005;X2\u0015|\u0012:TyR_\u0001!Ws\u0018Z\u0005;[p\u0019";
      h[13] = "kxd\u000f,=`wu@M3k|q\u001a";
      h[14] = "{A\u0012\u0017p{'U\u001ah)E-\u0013\u001cU5?-VL\u0013L|`\u0019\u000f\u0004!:|H\u001fh";
      h[15] = "aRhqO|cVi2(G^\r9&\u0015n$\r|vS\u0017nEf=P.>\u0002y=(";
      h[16] = "IBMuF}\u0015VE\n\u0019C\u001f\u0010C7\u00039\u001fU\u0013qz\u007fJPSf\u0016:\u0014\u001bS\n";
      h[17] = ":vE\u000e~\u0010zy\u0013V\u0019#\u0000s\u0015\u0003'\np'\u0004\u0014ga";
      h[18] = "8\u001ei*\u0006 d\naUS\u001ecOq:Pl;Lr?:#f\ba?H{e\u000bdU";
      h[19] = "MN\u0006\u000bzF\u0011Z\u000et\u0016x\u001b\u001c\bI?\u0002\u001bYX\u000fFF@\u0018Y\u0018?\u0003MU\\t";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, eQ.class.getClassLoader());
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            h[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  h[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(964356093497842L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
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
            h[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(964356093497842L, 0L);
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
                  h[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(964356093497842L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'a' && var8 != 'z' && var8 != 205 && var8 != 'q') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 193) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 165) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'a') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'z') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 205) {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/eQ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
