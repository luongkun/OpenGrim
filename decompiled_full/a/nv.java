package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class nv {
   private static i9 Y;
   private final Rx E;
   private final ST h;
   private final NL G;
   private final Tn Z;
   private final Da v;
   private final j2 S;
   private final List<wX> a = new ArrayList<>();
   private @Nullable wX J;
   private static long b;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map e;
   private static Object[] f;
   private static String[] g;

   nv(Rx var1, ST var2, NL var3, Tn var4, Da var5, j2 var6) {
      this.E = Objects.requireNonNull(var1, null);
      this.h = Objects.requireNonNull(var2, null);
      this.G = Objects.requireNonNull(var3, null);
      this.Z = Objects.requireNonNull(var4, null);
      this.v = Objects.requireNonNull(var5, null);
      this.S = Objects.requireNonNull(var6, null);
   }

   native boolean Z(Object[] var1);

   native void I(Object[] var1);

   private void a(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 3
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast a/tt
      // 011: astore 4
      // 013: dup
      // 014: bipush 4
      // 015: aaload
      // 016: checkcast java/lang/Long
      // 019: invokevirtual java/lang/Long.longValue ()J
      // 01c: lstore 6
      // 01e: dup
      // 01f: bipush 2
      // 020: aaload
      // 021: checkcast a/iP
      // 024: astore 5
      // 026: dup
      // 027: bipush 0
      // 028: aaload
      // 029: checkcast a/bf
      // 02c: astore 2
      // 02d: pop
      // 02e: getstatic a/nv.b J
      // 031: lload 6
      // 033: lxor
      // 034: lstore 6
      // 036: lload 6
      // 038: dup2
      // 039: ldc2_w 3218593113858
      // 03c: lxor
      // 03d: lstore 8
      // 03f: dup2
      // 040: ldc2_w 94078364870898
      // 043: lxor
      // 044: lstore 10
      // 046: dup2
      // 047: ldc2_w 82227639513596
      // 04a: lxor
      // 04b: lstore 12
      // 04d: pop2
      // 04e: ldc2_w 9046165422628650516
      // 051: lload 6
      // 053: invokedynamic h (JJ)[Ljava/lang/String; bsm=a/nv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: aload 0
      // 059: getfield a/nv.a Ljava/util/List;
      // 05c: invokeinterface java/util/List.clear ()V 1
      // 061: astore 14
      // 063: bipush 0
      // 064: istore 15
      // 066: iload 15
      // 068: aload 5
      // 06a: bipush 0
      // 06b: anewarray 4
      // 06e: ldc2_w 9046047315756250535
      // 071: lload 6
      // 073: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/nv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: if_icmpge 26b
      // 07b: aload 5
      // 07d: iload 15
      // 07f: bipush 1
      // 080: anewarray 4
      // 083: dup_x1
      // 084: swap
      // 085: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 088: bipush 0
      // 089: swap
      // 08a: aastore
      // 08b: ldc2_w 9049492880460325541
      // 08e: lload 6
      // 090: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;JJ)La/C0P; bsm=a/nv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: bipush 0
      // 096: anewarray 4
      // 099: ldc2_w 9046379171100844231
      // 09c: lload 6
      // 09e: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;JJ)La/wX; bsm=a/nv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: astore 16
      // 0a5: aload 14
      // 0a7: aload 16
      // 0a9: ldc2_w 9046509520891244328
      // 0ac: lload 6
      // 0ae: invokedynamic Â (Ljava/lang/Object;JJ)I bsm=a/nv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: iload 3
      // 0b4: isub
      // 0b5: istore 17
      // 0b7: lload 6
      // 0b9: lconst_0
      // 0ba: lcmp
      // 0bb: iflt 268
      // 0be: ifnonnull 266
      // 0c1: iload 17
      // 0c3: iflt 25c
      // 0c6: goto 0d4
      // 0c9: ldc2_w 9046239041584463479
      // 0cc: lload 6
      // 0ce: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/nv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: athrow
      // 0d4: iload 17
      // 0d6: aload 14
      // 0d8: ifnonnull 13a
      // 0db: goto 0e9
      // 0de: ldc2_w 9046239041584463479
      // 0e1: lload 6
      // 0e3: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/nv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: athrow
      // 0e9: bipush 1
      // 0ea: if_icmpgt 25c
      // 0ed: goto 0fb
      // 0f0: ldc2_w 9046239041584463479
      // 0f3: lload 6
      // 0f5: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/nv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: athrow
      // 0fb: aload 2
      // 0fc: lconst_0
      // 0fd: lload 6
      // 0ff: lcmp
      // 100: ifgt 13e
      // 103: aload 14
      // 105: ifnonnull 13e
      // 108: goto 116
      // 10b: ldc2_w 9046239041584463479
      // 10e: lload 6
      // 110: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/nv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: athrow
      // 116: aload 16
      // 118: ldc2_w 9047103934925656485
      // 11b: lload 6
      // 11d: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;JJ)La/i9; bsm=a/nv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: ldc2_w 9049844786297950867
      // 125: lload 6
      // 127: invokedynamic Â (Ljava/lang/Object;JJ)Z bsm=a/nv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: goto 13a
      // 12f: ldc2_w 9046239041584463479
      // 132: lload 6
      // 134: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/nv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: athrow
      // 13a: ifne 25c
      // 13d: aload 2
      // 13e: aload 16
      // 140: lload 8
      // 142: dup2_x2
      // 143: pop2
      // 144: bipush 3
      // 145: anewarray 4
      // 148: dup_x1
      // 149: swap
      // 14a: bipush 2
      // 14b: swap
      // 14c: aastore
      // 14d: dup_x1
      // 14e: swap
      // 14f: bipush 1
      // 150: swap
      // 151: aastore
      // 152: dup_x2
      // 153: dup_x2
      // 154: pop
      // 155: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 158: bipush 0
      // 159: swap
      // 15a: aastore
      // 15b: ldc2_w 9047042677287015218
      // 15e: lload 6
      // 160: invokedynamic h (Ljava/lang/Object;JJ)Z bsm=a/nv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: ifne 17b
      // 168: aload 14
      // 16a: ifnull 25c
      // 16d: goto 17b
      // 170: ldc2_w 9046239041584463479
      // 173: lload 6
      // 175: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/nv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: athrow
      // 17b: ldc2_w 9045991398812152776
      // 17e: lload 6
      // 180: invokedynamic æ (JJ)La/Ca; bsm=a/nv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: ldc2_w 9046874749651542260
      // 188: lload 6
      // 18a: invokedynamic Â (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=a/nv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: astore 18
      // 191: aload 18
      // 193: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 198: ifeq 25c
      // 19b: aload 18
      // 19d: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1a2: checkcast a/iq
      // 1a5: astore 19
      // 1a7: aload 14
      // 1a9: ifnonnull 266
      // 1ac: aload 16
      // 1ae: aload 19
      // 1b0: ldc2_w 9049723796914095722
      // 1b3: lload 6
      // 1b5: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;JJ)La/wX; bsm=a/nv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: iload 17
      // 1bc: ldc2_w 9045530309279459740
      // 1bf: lload 6
      // 1c1: invokedynamic Â (Ljava/lang/Object;IJJ)La/wX; bsm=a/nv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c6: astore 20
      // 1c8: aload 0
      // 1c9: ldc2_w 8390512617431896737
      // 1cc: lload 6
      // 1ce: lcmp
      // 1cf: iflt 21d
      // 1d2: aload 14
      // 1d4: ifnonnull 21d
      // 1d7: aload 2
      // 1d8: aload 4
      // 1da: lload 10
      // 1dc: aload 20
      // 1de: bipush 4
      // 1df: anewarray 4
      // 1e2: dup_x1
      // 1e3: swap
      // 1e4: bipush 3
      // 1e5: swap
      // 1e6: aastore
      // 1e7: dup_x2
      // 1e8: dup_x2
      // 1e9: pop
      // 1ea: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ed: bipush 2
      // 1ee: swap
      // 1ef: aastore
      // 1f0: dup_x1
      // 1f1: swap
      // 1f2: bipush 1
      // 1f3: swap
      // 1f4: aastore
      // 1f5: dup_x1
      // 1f6: swap
      // 1f7: bipush 0
      // 1f8: swap
      // 1f9: aastore
      // 1fa: invokevirtual a/nv.f ([Ljava/lang/Object;)Z
      // 1fd: ifeq 257
      // 200: goto 20e
      // 203: ldc2_w 9046239041584463479
      // 206: lload 6
      // 208: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/nv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20d: athrow
      // 20e: aload 0
      // 20f: goto 21d
      // 212: ldc2_w 9046239041584463479
      // 215: lload 6
      // 217: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/nv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21c: athrow
      // 21d: getfield a/nv.a Ljava/util/List;
      // 220: aload 20
      // 222: aload 14
      // 224: ifnonnull 251
      // 227: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 22c: ifne 257
      // 22f: goto 23d
      // 232: ldc2_w 9046239041584463479
      // 235: lload 6
      // 237: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/nv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23c: athrow
      // 23d: aload 0
      // 23e: getfield a/nv.a Ljava/util/List;
      // 241: aload 20
      // 243: goto 251
      // 246: ldc2_w 9046239041584463479
      // 249: lload 6
      // 24b: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/nv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 250: athrow
      // 251: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 256: pop
      // 257: aload 14
      // 259: ifnull 191
      // 25c: lload 6
      // 25e: lconst_1
      // 25f: lcmp
      // 260: iflt 266
      // 263: iinc 15 1
      // 266: aload 14
      // 268: ifnull 066
      // 26b: aload 0
      // 26c: getfield a/nv.h La/ST;
      // 26f: ldc2_w 9045907062405214001
      // 272: lload 6
      // 274: invokedynamic Â (Ljava/lang/Object;JJ)La/mz; bsm=a/nv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 279: astore 15
      // 27b: aload 0
      // 27c: getfield a/nv.a Ljava/util/List;
      // 27f: aload 15
      // 281: lload 12
      // 283: invokedynamic applyAsDouble (La/mz;J)Ljava/util/function/ToDoubleFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)D, a/nv.lambda$gather$0 (La/mz;JLa/wX;)D, (La/wX;)D ]
      // 288: invokestatic java/util/Comparator.comparingDouble (Ljava/util/function/ToDoubleFunction;)Ljava/util/Comparator;
      // 28b: invokeinterface java/util/List.sort (Ljava/util/Comparator;)V 2
      // 290: return
      // try (95 -> 98): 99 a/Pl
      // try (96 -> 106): 107 a/Pl
      // try (103 -> 113): 114 a/Pl
      // try (111 -> 125): 126 a/Pl
      // try (118 -> 137): 138 a/Pl
      // try (144 -> 173): 174 a/Pl
      // try (204 -> 241): 242 a/Pl
      // try (211 -> 247): 248 a/Pl
      // try (252 -> 258): 259 a/Pl
      // try (256 -> 266): 267 a/Pl
   }

   private native boolean f(Object[] var1);

   private native boolean I(Object[] var1);

   private native boolean y(Object[] var1);

   private native boolean c(Object[] var1);

   private static native boolean s(Object[] var0);

   static {
      Loader.initClass(nv.class);
      _c629bc719f98fa468b14b4c579db4aaa();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 6805;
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
         throw new RuntimeException("a/nv", var15);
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
         throw new RuntimeException("a/nv" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 63;
         case 1 -> 5;
         case 2 -> 54;
         case 3 -> 30;
         case 4 -> 0;
         case 5 -> 16;
         case 6 -> 25;
         case 7 -> 19;
         case 8 -> 22;
         case 9 -> 52;
         case 10 -> 59;
         case 11 -> 55;
         case 12 -> 8;
         case 13 -> 61;
         case 14 -> 36;
         case 15 -> 46;
         case 16 -> 62;
         case 17 -> 31;
         case 18 -> 44;
         case 19 -> 33;
         case 20 -> 57;
         case 21 -> 49;
         case 22 -> 53;
         case 23 -> 37;
         case 24 -> 7;
         case 25 -> 21;
         case 26 -> 11;
         case 27 -> 9;
         case 28 -> 4;
         case 29 -> 42;
         case 30 -> 40;
         case 31 -> 17;
         case 32 -> 26;
         case 33 -> 39;
         case 34 -> 50;
         case 35 -> 56;
         case 36 -> 18;
         case 37 -> 41;
         case 38 -> 10;
         case 39 -> 34;
         case 40 -> 1;
         case 41 -> 58;
         case 42 -> 60;
         case 43 -> 45;
         case 44 -> 51;
         case 45 -> 3;
         case 46 -> 35;
         case 47 -> 13;
         case 48 -> 15;
         case 49 -> 48;
         case 50 -> 23;
         case 51 -> 47;
         case 52 -> 27;
         case 53 -> 29;
         case 54 -> 38;
         case 55 -> 28;
         case 56 -> 6;
         case 57 -> 2;
         case 58 -> 20;
         case 59 -> 32;
         case 60 -> 43;
         case 61 -> 14;
         case 62 -> 12;
         default -> 24;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      f[0] = "\tWxV";
      f[1] = "qhI\u0019";
      f[2] = "\u0007C=\u0019";
      f[3] = "`M2d4s\u0015m9k%<tc2`!f\u0000";
      f[4] = void.class;
      g[4] = "java/lang/Void";
      f[5] = "TMsh";
      f[6] = boolean.class;
      g[6] = "java/lang/Boolean";
      f[7] = int.class;
      g[7] = "java/lang/Integer";
      f[8] = "PYj\u0003";
      f[9] = "ITOQ\\j<tD^M%AlWYDl)";
      f[10] = "z\u0013:\u000e";
      f[11] = "wIr$";
      f[12] = "Z\u0011>\\";
      f[13] = "n\u0018}\u0002";
      f[14] = "RO15";
      f[15] = "q\u0004<@";
      f[16] = "I=f|T\u001b<\u001dmsET]\u0013fxA\u000e)";
      f[17] = "Eun$";
      f[18] = "=lx=\"%#dbrE$2\u007fo(c\"";
      f[19] = "lBgt";
      f[20] = " #\u0013l)FU\u0003\u0018c8\t4\r\u0013h<S@";
      f[21] = "\u0014Kn4\u0003";
      f[22] = ":\u001f\u000e1DsO?\u0005>U<.1\u000e5QfZ";
      f[23] = "C\u0001\u001f5aR6!\u0014:p\u001dW/\u001f1tG#";
      f[24] = "QqE\u001c";
      f[25] = double.class;
      g[25] = "java/lang/Double";
      f[26] = "'~Jh";
      f[27] = "Y-ug";
      f[28] = "sp\nV";
      f[29] = "bk\u001e!";
      f[30] = "}M&\u0007";
      f[31] = "\u007f0a\ff";
      f[32] = "/6v(U";
      f[33] = "\u001e9}O";
      f[34] = "q\u001aIK\nr\u0004:BD\u001b=e4IO\u001fg\u0011";
      f[35] = "*\u0007\u0007;";
      f[36] = "\r>sD\u0002\nx\u001exK\u0013E\u0019\u0010s@\u0017\u001fm";
      f[37] = "t#cY";
      f[38] = "i}\u001a`SVbr\u000b/2Xiy\u000fu";
      f[39] = "N|G;s+H>\u001b~If-z_y*r\u0011=D\u007f;\u0017";
      f[40] = "lzIC5Y>`TN\u0004\u0006\\iP\u0016>\u001d=:\b\u0017=alzIC5Y>`TN\u0004";
      f[41] = "W\u007f1bd(\u0005e,oUIg33q8!_a)l5\u0010\u0007g00:+]nuhU";
      f[42] = "/\u0018S\u001b>%s\u001dE\u0000CG\u001eAA\f&{!EH\\?\u001d/\u0007B\u001a!&.\u0007Q\u0018C";
      f[43] = "\u007f8\n\u0015 \u0017ng\bEG_\u0016%T\u0010.Q(-\u0013Q|/*!\u0014K\"\u0013m:\u0012ZG";
      f[44] = "no6\u0005\r\f3d3\u0018v3q\u00069\u0002\b\u0014u9;\u0007L\u0014";
      f[45] = "7PBHG<?\u0000\u0015Q+NPCF\u001bBrnK\u0001Z\u0010\flG\u0006@N0+\\\u0000Q+";
      f[46] = "k%BG;])$HB\nR(5CIvT.XRGqZn<\u0004QkST";
      f[47] = "\"\\1\u001f^B$J2[4EAUl\u001bSC?J`\u000bH:";
      f[48] = "+9\u001d\u000bu\u001em;\u001f\n\t_Sf\u0007\u0007lElb\u000eWu#o#\u0012\u000bl\u001f(8\u0014\u001a\t";
      f[49] = "t\u0010\"Uta~\r\"\u0017\u0006C\u0019\u000evPob'\u00061\u0011=\u001c \u001c&\r`#$\u0015v\u0014\u0006";
      f[50] = "\u0010F\u0013D\u0017?\u0014OC]q_)\u0015\u0016N\u0014f\u0016\u0011\u001f\u001e\r\u0000";
      f[51] = "ETM\fd#A]\u001d\u0015\u0002[|\u0003HPrzLZY\b;\u001c";
      f[52] = "V%:hN0\u0013ste\u007fth! c\u0012h\u0010%wf\u0011\u000b";
      f[53] = "\u0016[i\u0004\u001awC\u0003fEw[zG&\u0001\u001eyDOa@L\u0007GU I\u00117\u001eDx\u0000w";
      f[54] = "(\njsH}q\t~|%m\u0013Op}@j,Ky-Y\f\"\tskG7#\t`i%";
      f[55] = "\tF \u001c\u0005=\fV!\u0002x80\u000buQ\u0006?KW.\u0003\u0002Q\u000f\u000fr\u0013\u0016*ST \u0017x";
      f[56] = "\u001e\u0001CLLs\u0018\u0017@\b&M}\u000eB_Xa\u0005\bT\\\u001c\u000b";
      f[57] = "D\u0014zr$\u0006E\u0014ipFVuZss>@M\u0006ve%=L\u0001|n \u0002H\b,wF^O\u000f.1zX\rSk\u000b";
      f[58] = "\\<\u0006EYu\u001e=\f@hdc~\u0000Y\u000f*\r<\u0001S\n";
      f[59] = "\u0011M h=l\bTDP\u0005&\rZ)(=t\u0017G$\u0019";
      f[60] = "U\u001fvukEL\u0006\u0012fS\u0006_\u0019wbl\u0002VIn\u0004";
      f[61] = ":j1C\u0019]>caZ\u007f\u001a\u0003=4\u001f\u000f\u00043d%GFb:j1C\u0019]>caZ\u007f";
      f[62] = "\u000e\u0002j\u0014}l\t\u000bo\u0015G;o\ng\n\"6P\u000enZ;PSOr\u0006\"l\u0014Tt\u0017G";
      f[63] = "UR}E+\u000f\u000f\u0002/\bG\n3\u0017~\u0000.\b\r\u001f9A|v\u000f\u0013>[\"JH\b8JG";
      f[64] = "{M\u001dq]w~]\u001co rBGL8Ie|O\u000by\u001b\u001bx@\u001e=Cu(P\t? ";
      f[65] = "A\u0007\t\u001a\u0002UE\u000eY\u0003d+x\u0007\u001aO\u0007[\tR\u0002\u0000\tjA\u0007\t\u001a\u0002UE\u000eY\u0003d";
      f[66] = "^\u00051\u0016\u0007>\u0006C0\u0018>\u001f<\u000e6\u0011G9\u0007\u000f6\u0002E[\r@ \u0001\\`\f@3\u0003>9\u0006G'A[a@F)x";
      f[67] = "\t3Js8;\b3YqZ`8p_u9e\u00047Ds(\u0000";
      f[68] = "ry$\u0006\u007f\u0006'!+G\u00120\u001eek\u0003{\b m,B)vs{?\u0006`\u000byf?D\u0012";
      f[69] = "\u001fr\nHzE\u0000~\u001aS\u0003ez&\u0015QcDE$\u0010\u0015c;K=\u0019Va\u0000J=\nT\u0003";
      f[70] = "\u0014`F'B\u000bMcR(/#/%\\)J\u001c\u0010!UySz\u0013`I%JFT{O4/";
      f[71] = "f\u0014yV|gb\u001d)O\u001a\u0000_G|\\\u007f>`Cu\ffX";
      f[72] = "\u0010\u0011Ca\u000f`I\u0012Wnbm+TYo\u0007w\u0014PP?\u001e\u0011\u0017\u0011Lc\u0007-P\nJrb";
   }

   private static native Class b(long var0, long var2);

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static native Field b(Class var0, String var1, Class var2);

   private static native Field c(long var0, long var2);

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

   private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(long var0, long var2);

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 231 && var8 != 210 && var8 != 230 && var8 != 'U') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 194) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'h') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 231) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 210) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 230) {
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

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _c629bc719f98fa468b14b4c579db4aaa();
}
