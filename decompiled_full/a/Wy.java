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
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class Wy<T> {
   private static final int z;
   private static final int m;
   private static final int h;
   private static final Wy<?> S;
   private final double[] x;
   private final Object[] N;
   private final List<LT> Q;
   private static final long a = odd.SO(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[29];
   private static final String[] f = new String[29];

   private Wy(double[] var1, Object[] var2, List<LT> var3) {
      this.x = var1;
      this.N = var2;
      this.Q = var3;
   }

   public static <T> Wy<T> N() {
      return (Wy<T>)S;
   }

   public static <T> C0S<T> n() {
      return new C0S<>();
   }

   public int Y() {
      return this.N.length;
   }

   public void Y(Consumer<? super T> var1) {
      long var2 = a ^ 40384991213818L;
      boolean var10000 = b<"È">(-3967538850584420653L, var2);
      Object[] var5 = this.N;
      boolean var4 = var10000;

      for (Object var8 : var5) {
         var1.accept(var8);
         if (var4) {
            break;
         }
      }
   }

   public void e(wl var1, Consumer<? super T> var2) {
      long var3 = a ^ 49459204218448L;
      long var5 = var3 ^ 110307939467354L;
      boolean var10000 = b<"È">(-5883266616290379655L, var3);
      Iterator var8 = this.Q.iterator();
      boolean var7 = var10000;

      while (var8.hasNext()) {
         LT var9 = (LT)var8.next();
         b<"Ä">(this, new Object[]{var9, var1, var2, var5}, -5883470900558186041L, var3);
         if (var7) {
            break;
         }
      }
   }

   private void g(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/util/function/Consumer
      // 007: astore 5
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast a/LT
      // 00f: astore 6
      // 011: dup
      // 012: bipush 3
      // 013: aaload
      // 014: checkcast java/lang/Long
      // 017: invokevirtual java/lang/Long.longValue ()J
      // 01a: lstore 2
      // 01b: dup
      // 01c: bipush 1
      // 01d: aaload
      // 01e: checkcast a/wl
      // 021: astore 4
      // 023: pop
      // 024: getstatic a/Wy.a J
      // 027: lload 2
      // 028: lxor
      // 029: lstore 2
      // 02a: lload 2
      // 02b: dup2
      // 02c: ldc2_w 109088620605455
      // 02f: lxor
      // 030: lstore 7
      // 032: dup2
      // 033: ldc2_w 74289549573036
      // 036: lxor
      // 037: lstore 9
      // 039: dup2
      // 03a: ldc2_w 16112228168358
      // 03d: lxor
      // 03e: lstore 11
      // 040: pop2
      // 041: ldc2_w 2166081108937951276
      // 044: lload 2
      // 045: invokedynamic È (JJ)Z bsm=a/Wy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: aload 4
      // 04c: aload 6
      // 04e: ldc2_w 2166144237924471312
      // 051: lload 2
      // 052: invokedynamic Ä (Ljava/lang/Object;JJ)La/fV; bsm=a/Wy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: ldc2_w 2165961578866374364
      // 05a: lload 2
      // 05b: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)La/w1; bsm=a/Wy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: astore 14
      // 062: istore 13
      // 064: aload 14
      // 066: iload 13
      // 068: ifne 091
      // 06b: ldc2_w 2165145492959478274
      // 06e: lload 2
      // 06f: invokedynamic F (JJ)La/w1; bsm=a/Wy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: if_acmpne 08f
      // 077: goto 084
      // 07a: ldc2_w 2165804482814596779
      // 07d: lload 2
      // 07e: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: athrow
      // 084: return
      // 085: ldc2_w 2165804482814596779
      // 088: lload 2
      // 089: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: aload 14
      // 091: ldc2_w 2165890287727167174
      // 094: lload 2
      // 095: invokedynamic F (JJ)La/w1; bsm=a/Wy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: if_acmpne 0ee
      // 09d: aload 0
      // 09e: aload 6
      // 0a0: ldc2_w 2165729697496902337
      // 0a3: lload 2
      // 0a4: invokedynamic Ä (Ljava/lang/Object;JJ)I bsm=a/Wy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: aload 6
      // 0ab: ldc2_w 2165180847372710181
      // 0ae: lload 2
      // 0af: invokedynamic Ä (Ljava/lang/Object;JJ)I bsm=a/Wy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: lload 9
      // 0b6: aload 5
      // 0b8: bipush 4
      // 0b9: anewarray 5
      // 0bc: dup_x1
      // 0bd: swap
      // 0be: bipush 3
      // 0bf: swap
      // 0c0: aastore
      // 0c1: dup_x2
      // 0c2: dup_x2
      // 0c3: pop
      // 0c4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c7: bipush 2
      // 0c8: swap
      // 0c9: aastore
      // 0ca: dup_x1
      // 0cb: swap
      // 0cc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0cf: bipush 1
      // 0d0: swap
      // 0d1: aastore
      // 0d2: dup_x1
      // 0d3: swap
      // 0d4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d7: bipush 0
      // 0d8: swap
      // 0d9: aastore
      // 0da: ldc2_w 2166228118229260886
      // 0dd: lload 2
      // 0de: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Wy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: return
      // 0e4: ldc2_w 2165804482814596779
      // 0e7: lload 2
      // 0e8: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: athrow
      // 0ee: aload 6
      // 0f0: iload 13
      // 0f2: ifne 14e
      // 0f5: ldc2_w 2165861325318318079
      // 0f8: lload 2
      // 0f9: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/Wy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: invokeinterface java/util/List.isEmpty ()Z 1
      // 103: ifeq 14c
      // 106: goto 113
      // 109: ldc2_w 2165804482814596779
      // 10c: lload 2
      // 10d: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: athrow
      // 113: aload 0
      // 114: lload 11
      // 116: aload 6
      // 118: aload 4
      // 11a: aload 5
      // 11c: bipush 4
      // 11d: anewarray 5
      // 120: dup_x1
      // 121: swap
      // 122: bipush 3
      // 123: swap
      // 124: aastore
      // 125: dup_x1
      // 126: swap
      // 127: bipush 2
      // 128: swap
      // 129: aastore
      // 12a: dup_x1
      // 12b: swap
      // 12c: bipush 1
      // 12d: swap
      // 12e: aastore
      // 12f: dup_x2
      // 130: dup_x2
      // 131: pop
      // 132: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 135: bipush 0
      // 136: swap
      // 137: aastore
      // 138: ldc2_w 2165385694468951489
      // 13b: lload 2
      // 13c: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Wy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: return
      // 142: ldc2_w 2165804482814596779
      // 145: lload 2
      // 146: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: athrow
      // 14c: aload 6
      // 14e: ldc2_w 2165861325318318079
      // 151: lload 2
      // 152: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/Wy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 15c: astore 15
      // 15e: aload 15
      // 160: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 165: ifeq 1a7
      // 168: aload 15
      // 16a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 16f: checkcast a/LT
      // 172: astore 16
      // 174: iload 13
      // 176: aload 0
      // 177: aload 16
      // 179: aload 4
      // 17b: aload 5
      // 17d: lload 7
      // 17f: bipush 4
      // 180: anewarray 5
      // 183: dup_x2
      // 184: dup_x2
      // 185: pop
      // 186: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 189: bipush 3
      // 18a: swap
      // 18b: aastore
      // 18c: dup_x1
      // 18d: swap
      // 18e: bipush 2
      // 18f: swap
      // 190: aastore
      // 191: dup_x1
      // 192: swap
      // 193: bipush 1
      // 194: swap
      // 195: aastore
      // 196: dup_x1
      // 197: swap
      // 198: bipush 0
      // 199: swap
      // 19a: aastore
      // 19b: ldc2_w 2165300166361811346
      // 19e: lload 2
      // 19f: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Wy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: ifeq 15e
      // 1a7: return
      // try (54 -> 61): 62 a/Pl
      // try (57 -> 67): 67 a/Pl
      // try (72 -> 117): 117 a/Pl
      // try (121 -> 129): 130 a/Pl
      // try (124 -> 167): 167 a/Pl
   }

   private void H(Object[] param1) {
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
      // 04: checkcast a/LT
      // 07: astore 3
      // 08: dup
      // 09: bipush 0
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 4
      // 13: pop
      // 14: getstatic a/Wy.a J
      // 17: lload 4
      // 19: lxor
      // 1a: lstore 4
      // 1c: ldc2_w 2064367005136734853
      // 1f: lload 4
      // 21: invokedynamic È (JJ)Z bsm=a/Wy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: aload 3
      // 27: ldc2_w 2064718181691893864
      // 2a: lload 4
      // 2c: invokedynamic Ä (Ljava/lang/Object;JJ)I bsm=a/Wy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: istore 8
      // 33: istore 7
      // 35: iload 8
      // 37: aload 3
      // 38: ldc2_w 2064101161874043788
      // 3b: lload 4
      // 3d: invokedynamic Ä (Ljava/lang/Object;JJ)I bsm=a/Wy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: if_icmpge e3
      // 45: iload 8
      // 47: sipush 20932
      // 4a: ldc2_w 7354895838328912728
      // 4d: lload 4
      // 4f: lxor
      // 50: invokedynamic h (IJ)I bsm=a/Wy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: imul
      // 56: istore 9
      // 58: iload 7
      // 5a: lload 4
      // 5c: ldc2_w -4503164862008957589
      // 5f: lcmp
      // 60: iflt e0
      // 63: ifne de
      // 66: aload 1
      // 67: bipush 2
      // 68: aaload
      // 69: checkcast a/wl
      // 6c: aload 0
      // 6d: getfield a/Wy.x [D
      // 70: iload 9
      // 72: daload
      // 73: aload 0
      // 74: getfield a/Wy.x [D
      // 77: iload 9
      // 79: bipush 1
      // 7a: iadd
      // 7b: daload
      // 7c: aload 0
      // 7d: getfield a/Wy.x [D
      // 80: iload 9
      // 82: bipush 2
      // 83: iadd
      // 84: daload
      // 85: aload 0
      // 86: getfield a/Wy.x [D
      // 89: iload 9
      // 8b: bipush 3
      // 8c: iadd
      // 8d: daload
      // 8e: aload 0
      // 8f: getfield a/Wy.x [D
      // 92: iload 9
      // 94: bipush 4
      // 95: iadd
      // 96: daload
      // 97: aload 0
      // 98: getfield a/Wy.x [D
      // 9b: iload 9
      // 9d: bipush 5
      // 9e: iadd
      // 9f: daload
      // a0: ldc2_w 2063835853375714181
      // a3: lload 4
      // a5: invokedynamic Ä (Ljava/lang/Object;DDDDDDJJ)Z bsm=a/Wy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: ifeq db
      // ad: goto bb
      // b0: ldc2_w 2064643295979820034
      // b3: lload 4
      // b5: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ba: athrow
      // bb: aload 1
      // bc: bipush 3
      // bd: aaload
      // be: checkcast java/util/function/Consumer
      // c1: aload 0
      // c2: getfield a/Wy.N [Ljava/lang/Object;
      // c5: iload 8
      // c7: aaload
      // c8: invokeinterface java/util/function/Consumer.accept (Ljava/lang/Object;)V 2
      // cd: goto db
      // d0: ldc2_w 2064643295979820034
      // d3: lload 4
      // d5: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // da: athrow
      // db: iinc 8 1
      // de: iload 7
      // e0: ifeq 35
      // e3: return
      // try (40 -> 88): 89 a/Pl
      // try (46 -> 102): 103 a/Pl
   }

   private void s(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Could not find destination nodes for stat id {Do}:16 from source 13_tail
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.setEdges(FlattenStatementsHelper.java:563)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.buildDirectGraph(FlattenStatementsHelper.java:50)
      //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SFormsConstructor.splitVariables(SFormsConstructor.java:74)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:54)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:43)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:317)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 4
      // 0c: dup
      // 0d: bipush 1
      // 0e: aaload
      // 0f: checkcast java/lang/Integer
      // 12: invokevirtual java/lang/Integer.intValue ()I
      // 15: istore 6
      // 17: dup
      // 18: bipush 2
      // 19: aaload
      // 1a: checkcast java/lang/Long
      // 1d: invokevirtual java/lang/Long.longValue ()J
      // 20: lstore 2
      // 21: pop
      // 22: getstatic a/Wy.a J
      // 25: lload 2
      // 26: lxor
      // 27: lstore 2
      // 28: ldc2_w -7661652190600969329
      // 2b: lload 2
      // 2c: invokedynamic È (JJ)Z bsm=a/Wy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: iload 4
      // 33: istore 8
      // 35: istore 7
      // 37: iload 8
      // 39: iload 6
      // 3b: if_icmpge 58
      // 3e: aload 1
      // 3f: bipush 3
      // 40: aaload
      // 41: checkcast java/util/function/Consumer
      // 44: aload 0
      // 45: getfield a/Wy.N [Ljava/lang/Object;
      // 48: iload 8
      // 4a: aaload
      // 4b: invokeinterface java/util/function/Consumer.accept (Ljava/lang/Object;)V 2
      // 50: iload 7
      // 52: iinc 8 1
      // 55: ifeq 37
      // 58: lload 2
      // 59: lconst_0
      // 5a: lcmp
      // 5b: iflt 50
      // 5e: return
   }

   static {
      a();
      long var0 = a ^ 118219793554121L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[4];
      int var5 = 0;
      String var6 = "\u0017\u008f\u0011ïp\u008dlg9\n\u0001?\u0091H}Ù";
      int var7 = "\u0017\u008f\u0011ïp\u008dlg9\n\u0001?\u0091H}Ù".length();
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
                     z = a<"h">(4860, var0 ^ 6896222701789056518L);
                     m = a<"h">(20692, var0 ^ 5923839446614920236L);
                     h = a<"h">(30558, var0 ^ 6970476108872510373L);
                     S = new Wy(new double[0], new Object[0], List.of());
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "¿\u0093ÈcÖ\u0011_æ\f\u009c\u0081(M\u0090è\u009d";
                  var7 = "¿\u0093ÈcÖ\u0011_æ\f\u009c\u0081(M\u0090è\u009d".length();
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

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 13884;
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
         throw new RuntimeException("a/Wy", var15);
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
         throw new RuntimeException("a/Wy" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 29;
         case 1 -> 53;
         case 2 -> 8;
         case 3 -> 32;
         case 4 -> 60;
         case 5 -> 21;
         case 6 -> 36;
         case 7 -> 3;
         case 8 -> 2;
         case 9 -> 31;
         case 10 -> 37;
         case 11 -> 46;
         case 12 -> 19;
         case 13 -> 20;
         case 14 -> 39;
         case 15 -> 24;
         case 16 -> 41;
         case 17 -> 55;
         case 18 -> 47;
         case 19 -> 49;
         case 20 -> 61;
         case 21 -> 26;
         case 22 -> 40;
         case 23 -> 14;
         case 24 -> 52;
         case 25 -> 7;
         case 26 -> 48;
         case 27 -> 10;
         case 28 -> 62;
         case 29 -> 23;
         case 30 -> 43;
         case 31 -> 4;
         case 32 -> 27;
         case 33 -> 15;
         case 34 -> 38;
         case 35 -> 42;
         case 36 -> 50;
         case 37 -> 17;
         case 38 -> 44;
         case 39 -> 34;
         case 40 -> 18;
         case 41 -> 45;
         case 42 -> 28;
         case 43 -> 54;
         case 44 -> 6;
         case 45 -> 13;
         case 46 -> 59;
         case 47 -> 0;
         case 48 -> 5;
         case 49 -> 30;
         case 50 -> 16;
         case 51 -> 11;
         case 52 -> 33;
         case 53 -> 63;
         case 54 -> 22;
         case 55 -> 12;
         case 56 -> 25;
         case 57 -> 1;
         case 58 -> 58;
         case 59 -> 51;
         case 60 -> 35;
         case 61 -> 56;
         case 62 -> 9;
         default -> 57;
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
      e[0] = "\nQV6";
      e[1] = "\u0002UoM";
      e[2] = "\"Q\u007f]";
      e[3] = int.class;
      f[3] = "java/lang/Integer";
      e[4] = "A+QP/";
      e[5] = boolean.class;
      f[5] = "java/lang/Boolean";
      e[6] = "^hSq";
      e[7] = double.class;
      f[7] = "java/lang/Double";
      e[8] = "vG9Kf$\u0003g2Dwkbi9Os1\u0016";
      e[9] = void.class;
      f[9] = "java/lang/Void";
      e[10] = "{5;F";
      e[11] = "\u001eV`\u0019n\u0013\u0000^zV\f\u000f\u0007C";
      e[12] = "?\u001b\u0013 ";
      e[13] = "j\"w(yQ\u001f\u0002|'h\u001e~\fw,lD\n";
      e[14] = "\u00047!z\f$q\u0017*u\u001dk\u0010\u0019!~\u00191d";
      e[15] = "\u0002(;\u0003rO\t'*L\u0013A\u0002,.\u0016";
      e[16] = "6R7\u0004\u0012x$J:h\u001f\u0006a\u0015!\u000f\u0013l:Y<\u001av?dS<\r\u001cd(N)h";
      e[17] = "m\u0003\f'W5o\u001a\u000f2m\u00017sV.\u0011w;B\u0011-PrT";
      e[18] = "0\u000bK\u001abFiN_\u0018\u001eS\u000f\u000e\u0000W\"EpWEC ";
      e[19] = "I\u0016\u0013\r@\u0006K\u000f\u0010\u0018z,\u000bfCS\u0003\u0012\u0014\u000fO\u0003\u0018\u000ep";
      e[20] = "W46H~k\u0000mj\u0010\u001cjl?tDpi\u00074q\u0014d\u0006";
      e[21] = "*g;H@Uj#h[ I\u0016/h\bOZh!cD\u001e%)%u\b\\Zp`a\n ";
      e[22] = "\u001b\u001f\u0001a\u00179\t\u0007\f\r\bG\u001cZ\bg\u0014{\u0012USosy\u0016\u0006\u0010h\u000e:N\u0019\u0006\r";
      e[23] = "K)B\u0013=cI0A\u0006\u0007B1Y\u0012\u0010;v\r'\u001c\u001bw'r";
      e[24] = "Tu'\u0003\f}Vl$\u00166I=\u0005}\nJ?\u00024:\t\u000b:m";
      e[25] = "#+f7Z\tznr5&7\u001c.-z\u001a\ncwhn\u0018";
      e[26] = "$x\trvH6`\u0004\u001eR6#=\u0000tu\n-2[|\u0012\b)a\u0018{oKq~\u000e\u001e";
      e[27] = "J\u0005\u00117JyX\u001d\u001c[A\u0007M@\u00181I;COC9.9G\u001c\u0000>Sz\u001f\u0003\u0016[";
      e[28] = "\u0017B*bJ\u0012W\u0006yq*\u0013+\u0007~ G_KVmy\u0011b\u0016Q+s\u0017\u0002GBr%*_@\u0004x#J\u000eS].\u001e\u0017\t\u0015W(~F\u001aL\u0001\u0015#A\\F\u0007urR\u0005\u0010:(u\u0014\u000f\u0016ZyfMY+\u0001hsF\r@\nm#Rb";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, Wy.class.getClassLoader());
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
            var12 = b(1086274479733049L, 0L);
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
            var23 = b(1086274479733049L, 0L);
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
            var23 = b(1086274479733049L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'o' && var8 != 't' && var8 != 'F' && var8 != 225) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 196) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 200) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'o') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 't') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'F') {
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
         throw new RuntimeException("a/Wy" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
