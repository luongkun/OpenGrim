package a;

import com.google.common.collect.MapMaker;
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
import java.util.function.Function;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

class fe<K, V> {
   private static final int m;
   private final ConcurrentMap<K, V> o;
   private final CJK<?, ?>[] J;
   private final Function<K, V> U;
   private static final long a = odd.jp(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[8];
   private static final String[] f = new String[8];

   fe(long var1, Function var3) {
      var1 = a ^ var1;
      super();
      this.o = new MapMaker().weakKeys().weakValues().makeMap();
      this.J = new CJK[a<"z">(18913, 7909995969098483231L ^ var1)];
      this.U = var3;
   }

   Object s(Object[] param1) {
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
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: astore 4
      // 10: pop
      // 11: getstatic a/fe.a J
      // 14: lload 2
      // 15: lxor
      // 16: lstore 2
      // 17: lload 2
      // 18: dup2
      // 19: ldc2_w 20946888760909
      // 1c: lxor
      // 1d: lstore 5
      // 1f: pop2
      // 20: aload 4
      // 22: invokestatic java/lang/System.identityHashCode (Ljava/lang/Object;)I
      // 25: sipush 18438
      // 28: ldc2_w 8627290877258688589
      // 2b: lload 2
      // 2c: lxor
      // 2d: invokedynamic z (IJ)I bsm=a/fe.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: iand
      // 33: istore 8
      // 35: ldc2_w 3968292790890985335
      // 38: lload 2
      // 39: invokedynamic a (JJ)I bsm=a/fe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: aload 0
      // 3f: getfield a/fe.J [La/CJK;
      // 42: iload 8
      // 44: aaload
      // 45: astore 9
      // 47: istore 7
      // 49: aload 9
      // 4b: iload 7
      // 4d: ifeq da
      // 50: ifnull c0
      // 53: goto 60
      // 56: ldc2_w 3968456625286856656
      // 59: lload 2
      // 5a: invokedynamic a (Ljava/lang/Object;JJ)La/Pl; bsm=a/fe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: athrow
      // 60: aload 9
      // 62: iload 7
      // 64: ifeq da
      // 67: goto 74
      // 6a: ldc2_w 3968456625286856656
      // 6d: lload 2
      // 6e: invokedynamic a (Ljava/lang/Object;JJ)La/Pl; bsm=a/fe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: athrow
      // 74: getfield a/CJK.x Ljava/lang/ref/WeakReference;
      // 77: invokevirtual java/lang/ref/WeakReference.get ()Ljava/lang/Object;
      // 7a: aload 4
      // 7c: if_acmpne c0
      // 7f: goto 8c
      // 82: ldc2_w 3968456625286856656
      // 85: lload 2
      // 86: invokedynamic a (Ljava/lang/Object;JJ)La/Pl; bsm=a/fe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: athrow
      // 8c: aload 9
      // 8e: getfield a/CJK.o Ljava/lang/ref/WeakReference;
      // 91: iload 7
      // 93: ifeq da
      // 96: goto a3
      // 99: ldc2_w 3968456625286856656
      // 9c: lload 2
      // 9d: invokedynamic a (Ljava/lang/Object;JJ)La/Pl; bsm=a/fe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: athrow
      // a3: invokevirtual java/lang/ref/WeakReference.get ()Ljava/lang/Object;
      // a6: astore 10
      // a8: aload 10
      // aa: lload 2
      // ab: lconst_0
      // ac: lcmp
      // ad: iflt b5
      // b0: ifnull c0
      // b3: aload 10
      // b5: areturn
      // b6: ldc2_w 3968456625286856656
      // b9: lload 2
      // ba: invokedynamic a (Ljava/lang/Object;JJ)La/Pl; bsm=a/fe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf: athrow
      // c0: aload 0
      // c1: lload 5
      // c3: aload 4
      // c5: bipush 2
      // c6: anewarray 5
      // c9: dup_x1
      // ca: swap
      // cb: bipush 1
      // cc: swap
      // cd: aastore
      // ce: dup_x2
      // cf: dup_x2
      // d0: pop
      // d1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // d4: bipush 0
      // d5: swap
      // d6: aastore
      // d7: invokevirtual a/fe.c ([Ljava/lang/Object;)Ljava/lang/Object;
      // da: astore 10
      // dc: aload 0
      // dd: getfield a/fe.J [La/CJK;
      // e0: iload 8
      // e2: new a/CJK
      // e5: dup
      // e6: aload 4
      // e8: aload 10
      // ea: invokespecial a/CJK.<init> (Ljava/lang/Object;Ljava/lang/Object;)V
      // ed: aastore
      // ee: aload 10
      // f0: areturn
      // try (40 -> 44): 45 a/Pl
      // try (43 -> 52): 53 a/Pl
      // try (49 -> 61): 62 a/Pl
      // try (57 -> 70): 71 a/Pl
      // try (77 -> 85): 85 a/Pl
   }

   private Object c(Object[] param1) {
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
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: astore 2
      // 0f: pop
      // 10: getstatic a/fe.a J
      // 13: lload 3
      // 14: lxor
      // 15: lstore 3
      // 16: ldc2_w 6984459373615598923
      // 19: lload 3
      // 1a: invokedynamic a (JJ)I bsm=a/fe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f: aload 0
      // 20: getfield a/fe.o Ljava/util/concurrent/ConcurrentMap;
      // 23: aload 2
      // 24: invokeinterface java/util/concurrent/ConcurrentMap.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 29: astore 6
      // 2b: istore 5
      // 2d: aload 6
      // 2f: iload 5
      // 31: ifne 5b
      // 34: ifnull 51
      // 37: goto 44
      // 3a: ldc2_w 6984386325845698607
      // 3d: lload 3
      // 3e: invokedynamic a (Ljava/lang/Object;JJ)La/Pl; bsm=a/fe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: athrow
      // 44: aload 6
      // 46: areturn
      // 47: ldc2_w 6984386325845698607
      // 4a: lload 3
      // 4b: invokedynamic a (Ljava/lang/Object;JJ)La/Pl; bsm=a/fe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: aload 0
      // 52: getfield a/fe.U Ljava/util/function/Function;
      // 55: aload 2
      // 56: invokeinterface java/util/function/Function.apply (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 5b: astore 7
      // 5d: aload 0
      // 5e: getfield a/fe.o Ljava/util/concurrent/ConcurrentMap;
      // 61: aload 2
      // 62: aload 7
      // 64: invokeinterface java/util/concurrent/ConcurrentMap.putIfAbsent (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 69: astore 8
      // 6b: aload 8
      // 6d: iload 5
      // 6f: ifne 84
      // 72: ifnull 87
      // 75: goto 82
      // 78: ldc2_w 6984386325845698607
      // 7b: lload 3
      // 7c: invokedynamic a (Ljava/lang/Object;JJ)La/Pl; bsm=a/fe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: athrow
      // 82: aload 8
      // 84: goto 89
      // 87: aload 7
      // 89: areturn
      // try (25 -> 29): 30 a/Pl
      // try (28 -> 36): 36 a/Pl
      // try (51 -> 55): 56 a/Pl
   }

   static {
      a();
      long var0 = a ^ 88531142756679L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[3];
      int var5 = 0;
      String var6 = "`\u0093ÑÄ\u009a\u0007!ô)1\u0015fËBtô«ä$1\u0005,à1";
      int var7 = "`\u0093ÑÄ\u009a\u0007!ô)1\u0015fËBtô«ä$1\u0005,à1".length();
      byte var4 = 0;

      do {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         var10001 = var5++;
         long var10 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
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
         long var10004 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var14 = -1;
         var8[var10001] = var10004;
      } while (var4 < var7);

      b = var8;
      c = new ConcurrentHashMap();
      m = a<"z">(25759, var0 ^ 8944334531087037235L);
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 5976;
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
         throw new RuntimeException("a/fe", var15);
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
         throw new RuntimeException("a/fe" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 31;
         case 1 -> 45;
         case 2 -> 17;
         case 3 -> 52;
         case 4 -> 4;
         case 5 -> 1;
         case 6 -> 11;
         case 7 -> 18;
         case 8 -> 42;
         case 9 -> 37;
         case 10 -> 29;
         case 11 -> 14;
         case 12 -> 15;
         case 13 -> 50;
         case 14 -> 20;
         case 15 -> 58;
         case 16 -> 28;
         case 17 -> 36;
         case 18 -> 43;
         case 19 -> 40;
         case 20 -> 12;
         case 21 -> 55;
         case 22 -> 0;
         case 23 -> 27;
         case 24 -> 41;
         case 25 -> 62;
         case 26 -> 61;
         case 27 -> 8;
         case 28 -> 7;
         case 29 -> 9;
         case 30 -> 16;
         case 31 -> 59;
         case 32 -> 23;
         case 33 -> 57;
         case 34 -> 30;
         case 35 -> 24;
         case 36 -> 32;
         case 37 -> 35;
         case 38 -> 6;
         case 39 -> 56;
         case 40 -> 44;
         case 41 -> 49;
         case 42 -> 34;
         case 43 -> 46;
         case 44 -> 10;
         case 45 -> 3;
         case 46 -> 2;
         case 47 -> 48;
         case 48 -> 51;
         case 49 -> 19;
         case 50 -> 60;
         case 51 -> 5;
         case 52 -> 54;
         case 53 -> 25;
         case 54 -> 53;
         case 55 -> 13;
         case 56 -> 22;
         case 57 -> 38;
         case 58 -> 33;
         case 59 -> 21;
         case 60 -> 47;
         case 61 -> 26;
         case 62 -> 63;
         default -> 39;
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
      e[0] = "yPw-";
      e[1] = int.class;
      f[1] = "java/lang/Integer";
      e[2] = "\u0016c\u0000#";
      e[3] = "KW2\u000b";
      e[4] = "\u0003C\u0015\u0007\u000eT\bL\u0004HoZ\u0003G\u0000\u0012";
      e[5] = "O\u000fi\u0010,SJ\u0017+-\u0013.\n\u0013xF5@L\u000eh-";
      e[6] = "cw\u001cSxX'5\u0002[\u0003\\Z4\u000b_lM;m\u0000\bm5`b\f[{T9i[Z\u0003";
      e[7] = "D\u0003\u0011\u001e,{A\u001bS#:\u0006\u0001\u001f\u0000H5hG\u0002\u0010#";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, fe.class.getClassLoader());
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
            var12 = b(281767307206615L, 0L);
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
            var23 = b(281767307206615L, 0L);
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
            var23 = b(281767307206615L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'm' && var8 != 251 && var8 != 'h' && var8 != 249) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'b') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'a') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'm') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 251) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'h') {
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
         throw new RuntimeException("a/fe" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
