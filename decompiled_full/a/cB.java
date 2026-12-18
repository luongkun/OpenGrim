package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class cB {
   private static final oD[] m;
   private static J R;
   private static J e;
   private final Dw A;
   private final Runnable c;
   private final List<F5> L;
   private final List<F5> O;
   private static final long a = odd.CL(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final Object[] d = new Object[13];
   private static final String[] f = new String[13];

   public cB() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/cB.a J
      // 03: ldc2_w 135335641108239
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 105674610944289
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: aload 0
      // 11: invokespecial java/lang/Object.<init> ()V
      // 14: ldc2_w 5122951351062497596
      // 17: lload 1
      // 18: invokedynamic â (JJ)I bsm=a/cB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: aload 0
      // 1e: new a/Dw
      // 21: dup
      // 22: invokespecial a/Dw.<init> ()V
      // 25: putfield a/cB.A La/Dw;
      // 28: istore 5
      // 2a: aload 0
      // 2b: aload 0
      // 2c: getfield a/cB.A La/Dw;
      // 2f: dup
      // 30: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 33: pop
      // 34: lload 3
      // 35: invokedynamic run (La/Dw;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/Dw.U (J)V, ()V ]
      // 3a: putfield a/cB.c Ljava/lang/Runnable;
      // 3d: aload 0
      // 3e: new a/CFL
      // 41: dup
      // 42: invokespecial a/CFL.<init> ()V
      // 45: new a/ts
      // 48: dup
      // 49: invokespecial a/ts.<init> ()V
      // 4c: invokestatic java/util/List.of (Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;
      // 4f: putfield a/cB.L Ljava/util/List;
      // 52: aload 0
      // 53: new java/util/ArrayList
      // 56: dup
      // 57: invokespecial java/util/ArrayList.<init> ()V
      // 5a: putfield a/cB.O Ljava/util/List;
      // 5d: iload 5
      // 5f: ifne 93
      // 62: ldc2_w 5123249705807255880
      // 65: lload 1
      // 66: invokedynamic â (JJ)Z bsm=a/cB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: ifeq 89
      // 6e: goto 7b
      // 71: ldc2_w 5123128276295642894
      // 74: lload 1
      // 75: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/cB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: bipush 0
      // 7c: goto 8a
      // 7f: ldc2_w 5123128276295642894
      // 82: lload 1
      // 83: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/cB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: athrow
      // 89: bipush 1
      // 8a: ldc2_w 5123403163741063042
      // 8d: lload 1
      // 8e: invokedynamic â (ZJJ)V bsm=a/cB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: return
      // try (21 -> 50): 51 a/Pl
      // try (46 -> 57): 57 a/Pl
   }

   public static void J() {
      QO.f(new cB());
   }

   public static J M() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/cB.a J
      // 03: ldc2_w 116603714967513
      // 06: lxor
      // 07: lstore 0
      // 08: lload 0
      // 09: dup2
      // 0a: ldc2_w 88881968635533
      // 0d: lxor
      // 0e: lstore 2
      // 0f: pop2
      // 10: ldc2_w -6931479601740590614
      // 13: lload 0
      // 14: invokedynamic â (JJ)I bsm=a/cB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: istore 4
      // 1b: getstatic a/cB.R La/J;
      // 1e: iload 4
      // 20: ifeq 57
      // 23: ifnonnull 54
      // 26: goto 33
      // 29: ldc2_w -6931300287490639912
      // 2c: lload 0
      // 2d: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/cB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: lload 2
      // 34: bipush 1
      // 35: anewarray 4
      // 38: dup_x2
      // 39: dup_x2
      // 3a: pop
      // 3b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3e: bipush 0
      // 3f: swap
      // 40: aastore
      // 41: invokestatic a/J.N ([Ljava/lang/Object;)La/J;
      // 44: putstatic a/cB.R La/J;
      // 47: goto 54
      // 4a: ldc2_w -6931300287490639912
      // 4d: lload 0
      // 4e: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/cB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: getstatic a/cB.R La/J;
      // 57: areturn
      // try (14 -> 18): 19 a/Pl
      // try (17 -> 35): 36 a/Pl
   }

   public static J u() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/cB.a J
      // 03: ldc2_w 127531217827614
      // 06: lxor
      // 07: lstore 0
      // 08: lload 0
      // 09: dup2
      // 0a: ldc2_w 80434902335050
      // 0d: lxor
      // 0e: lstore 2
      // 0f: pop2
      // 10: ldc2_w -4681093827601108691
      // 13: lload 0
      // 14: invokedynamic â (JJ)I bsm=a/cB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: istore 4
      // 1b: getstatic a/cB.e La/J;
      // 1e: iload 4
      // 20: ifeq 57
      // 23: ifnonnull 54
      // 26: goto 33
      // 29: ldc2_w -4681479797692197089
      // 2c: lload 0
      // 2d: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/cB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: lload 2
      // 34: bipush 1
      // 35: anewarray 4
      // 38: dup_x2
      // 39: dup_x2
      // 3a: pop
      // 3b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3e: bipush 0
      // 3f: swap
      // 40: aastore
      // 41: invokestatic a/J.N ([Ljava/lang/Object;)La/J;
      // 44: putstatic a/cB.e La/J;
      // 47: goto 54
      // 4a: ldc2_w -4681479797692197089
      // 4d: lload 0
      // 4e: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/cB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: getstatic a/cB.e La/J;
      // 57: areturn
      // try (14 -> 18): 19 a/Pl
      // try (17 -> 35): 36 a/Pl
   }

   public static void W() {
      R = null;
   }

   @EventHandler(priority = Priority.CRITICAL)
   public void q(Y5 var1) {
      e = null;
   }

   @EventHandler(priority = Priority.HIGH)
   public void W(Ys var1) {
      long var2 = a ^ 86199190640628L;
      long var4 = var2 ^ 136567488106254L;
      this.s(new Object[]{cC.A, var1, var4});
   }

   @EventHandler(priority = Priority.HIGH)
   public void v(Y_ var1) {
      long var2 = a ^ 93042396165137L;
      long var4 = var2 ^ 113042839203051L;
      this.s(new Object[]{cC.o, var1, var4});
   }

   @EventHandler(priority = Priority.HIGH)
   public void C(Yd var1) {
      long var2 = a ^ 44505923784388L;
      long var4 = var2 ^ 28770366494270L;
      this.A.d(new Object[]{var1.a()});
      this.s(new Object[]{cC.W, null, var4});
   }

   private void s(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast a/Y6
      // 007: astore 5
      // 009: dup
      // 00a: bipush 2
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 3
      // 013: dup
      // 014: bipush 0
      // 015: aaload
      // 016: checkcast a/cC
      // 019: astore 2
      // 01a: pop
      // 01b: getstatic a/cB.a J
      // 01e: lload 3
      // 01f: lxor
      // 020: lstore 3
      // 021: lload 3
      // 022: dup2
      // 023: ldc2_w 86563272587580
      // 026: lxor
      // 027: lstore 6
      // 029: dup2
      // 02a: ldc2_w 8135460474415
      // 02d: lxor
      // 02e: lstore 8
      // 030: dup2
      // 031: ldc2_w 119895463803273
      // 034: lxor
      // 035: lstore 10
      // 037: pop2
      // 038: ldc2_w -7423959234842689624
      // 03b: lload 3
      // 03c: invokedynamic â (JJ)I bsm=a/cB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: aload 0
      // 042: getfield a/cB.O Ljava/util/List;
      // 045: invokeinterface java/util/List.clear ()V 1
      // 04a: istore 12
      // 04c: invokestatic a/_P.w ()La/gt;
      // 04f: invokevirtual a/gt.L ()Ljava/util/Map;
      // 052: invokeinterface java/util/Map.values ()Ljava/util/Collection; 1
      // 057: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 05c: astore 13
      // 05e: aload 13
      // 060: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 065: ifeq 0f5
      // 068: aload 13
      // 06a: lconst_1
      // 06b: lload 3
      // 06c: lcmp
      // 06d: ifgt 07a
      // 070: iload 12
      // 072: ifne 104
      // 075: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 07a: checkcast a/xC
      // 07d: astore 14
      // 07f: aload 14
      // 081: iload 12
      // 083: ifne 0b0
      // 086: instanceof a/F5
      // 089: ldc2_w -5127253526934153674
      // 08c: lload 3
      // 08d: lcmp
      // 08e: ifge 0f2
      // 091: ifeq 0f0
      // 094: goto 0a1
      // 097: ldc2_w -7424060132280848145
      // 09a: lload 3
      // 09b: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/cB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: athrow
      // 0a1: aload 14
      // 0a3: goto 0b0
      // 0a6: ldc2_w -7424060132280848145
      // 0a9: lload 3
      // 0aa: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/cB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: athrow
      // 0b0: checkcast a/F5
      // 0b3: astore 15
      // 0b5: aload 14
      // 0b7: invokevirtual a/xC.L ()Z
      // 0ba: lload 3
      // 0bb: lconst_1
      // 0bc: lcmp
      // 0bd: ifle 0f2
      // 0c0: ifeq 0f0
      // 0c3: aload 0
      // 0c4: lload 6
      // 0c6: aload 15
      // 0c8: aload 2
      // 0c9: bipush 3
      // 0ca: anewarray 4
      // 0cd: dup_x1
      // 0ce: swap
      // 0cf: bipush 2
      // 0d0: swap
      // 0d1: aastore
      // 0d2: dup_x1
      // 0d3: swap
      // 0d4: bipush 1
      // 0d5: swap
      // 0d6: aastore
      // 0d7: dup_x2
      // 0d8: dup_x2
      // 0d9: pop
      // 0da: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0dd: bipush 0
      // 0de: swap
      // 0df: aastore
      // 0e0: invokevirtual a/cB.R ([Ljava/lang/Object;)V
      // 0e3: goto 0f0
      // 0e6: ldc2_w -7424060132280848145
      // 0e9: lload 3
      // 0ea: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/cB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: athrow
      // 0f0: iload 12
      // 0f2: ifeq 05e
      // 0f5: lconst_0
      // 0f6: lload 3
      // 0f7: lcmp
      // 0f8: ifge 106
      // 0fb: aload 0
      // 0fc: getfield a/cB.L Ljava/util/List;
      // 0ff: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 104: astore 13
      // 106: aload 13
      // 108: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 10d: ifeq 163
      // 110: aload 13
      // 112: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 117: checkcast a/F5
      // 11a: astore 14
      // 11c: iload 12
      // 11e: ldc2_w 3902155162782133305
      // 121: lload 3
      // 122: lcmp
      // 123: iflt 1ed
      // 126: aload 0
      // 127: lload 6
      // 129: aload 14
      // 12b: aload 2
      // 12c: bipush 3
      // 12d: anewarray 4
      // 130: dup_x1
      // 131: swap
      // 132: bipush 2
      // 133: swap
      // 134: aastore
      // 135: dup_x1
      // 136: swap
      // 137: bipush 1
      // 138: swap
      // 139: aastore
      // 13a: dup_x2
      // 13b: dup_x2
      // 13c: pop
      // 13d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 140: bipush 0
      // 141: swap
      // 142: aastore
      // 143: invokevirtual a/cB.R ([Ljava/lang/Object;)V
      // 146: ifne 1e4
      // 149: iload 12
      // 14b: ifeq 106
      // 14e: ldc2_w 3863253385249973196
      // 151: lload 3
      // 152: lcmp
      // 153: iflt 11c
      // 156: goto 163
      // 159: ldc2_w -7424060132280848145
      // 15c: lload 3
      // 15d: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/cB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: athrow
      // 163: aload 0
      // 164: invokestatic a/_P.x ()La/CuN;
      // 167: lload 6
      // 169: dup2_x1
      // 16a: pop2
      // 16b: aload 2
      // 16c: bipush 3
      // 16d: anewarray 4
      // 170: dup_x1
      // 171: swap
      // 172: bipush 2
      // 173: swap
      // 174: aastore
      // 175: dup_x1
      // 176: swap
      // 177: bipush 1
      // 178: swap
      // 179: aastore
      // 17a: dup_x2
      // 17b: dup_x2
      // 17c: pop
      // 17d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 180: bipush 0
      // 181: swap
      // 182: aastore
      // 183: invokevirtual a/cB.R ([Ljava/lang/Object;)V
      // 186: lload 3
      // 187: lconst_1
      // 188: lcmp
      // 189: ifle 1fb
      // 18c: aload 0
      // 18d: invokestatic a/_P.x ()La/oN;
      // 190: lload 6
      // 192: dup2_x1
      // 193: pop2
      // 194: aload 2
      // 195: bipush 3
      // 196: anewarray 4
      // 199: dup_x1
      // 19a: swap
      // 19b: bipush 2
      // 19c: swap
      // 19d: aastore
      // 19e: dup_x1
      // 19f: swap
      // 1a0: bipush 1
      // 1a1: swap
      // 1a2: aastore
      // 1a3: dup_x2
      // 1a4: dup_x2
      // 1a5: pop
      // 1a6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1a9: bipush 0
      // 1aa: swap
      // 1ab: aastore
      // 1ac: invokevirtual a/cB.R ([Ljava/lang/Object;)V
      // 1af: aload 0
      // 1b0: iload 12
      // 1b2: ifne 1f1
      // 1b5: invokestatic a/_P.O ()La/Ho;
      // 1b8: lload 6
      // 1ba: dup2_x1
      // 1bb: pop2
      // 1bc: aload 2
      // 1bd: bipush 3
      // 1be: anewarray 4
      // 1c1: dup_x1
      // 1c2: swap
      // 1c3: bipush 2
      // 1c4: swap
      // 1c5: aastore
      // 1c6: dup_x1
      // 1c7: swap
      // 1c8: bipush 1
      // 1c9: swap
      // 1ca: aastore
      // 1cb: dup_x2
      // 1cc: dup_x2
      // 1cd: pop
      // 1ce: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d1: bipush 0
      // 1d2: swap
      // 1d3: aastore
      // 1d4: invokevirtual a/cB.R ([Ljava/lang/Object;)V
      // 1d7: goto 1e4
      // 1da: ldc2_w -7424060132280848145
      // 1dd: lload 3
      // 1de: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/cB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: athrow
      // 1e4: aload 0
      // 1e5: getfield a/cB.O Ljava/util/List;
      // 1e8: invokeinterface java/util/List.isEmpty ()Z 1
      // 1ed: ifeq 1fc
      // 1f0: aload 0
      // 1f1: getfield a/cB.A La/Dw;
      // 1f4: bipush 0
      // 1f5: anewarray 4
      // 1f8: invokevirtual a/Dw.n ([Ljava/lang/Object;)V
      // 1fb: return
      // 1fc: aload 5
      // 1fe: ifnonnull 232
      // 201: aload 0
      // 202: lload 3
      // 203: lconst_1
      // 204: lcmp
      // 205: ifle 24c
      // 208: aload 2
      // 209: lload 8
      // 20b: bipush 2
      // 20c: anewarray 4
      // 20f: dup_x2
      // 210: dup_x2
      // 211: pop
      // 212: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 215: bipush 1
      // 216: swap
      // 217: aastore
      // 218: dup_x1
      // 219: swap
      // 21a: bipush 0
      // 21b: swap
      // 21c: aastore
      // 21d: invokevirtual a/cB.r ([Ljava/lang/Object;)V
      // 220: iload 12
      // 222: ifeq 24b
      // 225: goto 232
      // 228: ldc2_w -7424060132280848145
      // 22b: lload 3
      // 22c: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/cB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 231: athrow
      // 232: aload 0
      // 233: aload 2
      // 234: lload 10
      // 236: invokedynamic run (La/cB;La/cC;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/cB.lambda$dispatch$0 (La/cC;J)V, ()V ]
      // 23b: invokestatic a/Hm.U (Ljava/lang/Runnable;)V
      // 23e: goto 24b
      // 241: ldc2_w -7424060132280848145
      // 244: lload 3
      // 245: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/cB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24a: athrow
      // 24b: aload 0
      // 24c: getfield a/cB.A La/Dw;
      // 24f: bipush 0
      // 250: anewarray 4
      // 253: invokevirtual a/Dw.n ([Ljava/lang/Object;)V
      // 256: goto 269
      // 259: astore 16
      // 25b: aload 0
      // 25c: getfield a/cB.A La/Dw;
      // 25f: bipush 0
      // 260: anewarray 4
      // 263: invokevirtual a/Dw.n ([Ljava/lang/Object;)V
      // 266: aload 16
      // 268: athrow
      // 269: return
      // try (177 -> 261): 262 a/Pl
      // try (136 -> 168): 173 a/Pl
      // try (83 -> 114): 115 a/Pl
      // try (64 -> 76): 77 a/Pl
      // try (61 -> 70): 71 a/Pl
      // try (266 -> 270): 323 null
      // try (278 -> 312): 313 a/Pl
      // try (276 -> 302): 303 a/Pl
      // try (276 -> 317): 323 null
      // try (323 -> 324): 323 null
   }

   private void R(Object @Nullable [] var1) {
      F5 var5 = (F5)var1[1];
      long var3 = (Long)var1[0];
      var3 = a ^ var3;
      int var6 = a<"â">(7624988758198331381L, var3);

      F5 var10000;
      label26: {
         try {
            var10000 = var5;
            if (var6 == 0) {
               break label26;
            }

            if (var5 == null) {
               return;
            }
         } catch (Pl var8) {
            throw a<"â">(var8, 7624600740474798535L, var3);
         }

         var10000 = var5;
      }

      try {
         if (var10000.f((cC)var1[2]) != null) {
            this.O.add(var5);
         }
      } catch (Pl var7) {
         throw a<"â">(var7, 7624600740474798535L, var3);
      }
   }

   private void r(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast a/cC
      // 011: astore 2
      // 012: pop
      // 013: getstatic a/cB.a J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: ldc2_w -2395300113457770266
      // 01c: lload 3
      // 01d: invokedynamic â (JJ)I bsm=a/cB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: invokestatic a/cB.M ()La/J;
      // 025: astore 6
      // 027: getstatic a/cB.m [La/oD;
      // 02a: astore 7
      // 02c: aload 7
      // 02e: arraylength
      // 02f: istore 8
      // 031: bipush 0
      // 032: istore 9
      // 034: istore 5
      // 036: iload 9
      // 038: iload 8
      // 03a: if_icmpge 0fa
      // 03d: aload 7
      // 03f: iload 9
      // 041: aaload
      // 042: astore 10
      // 044: iload 5
      // 046: ifeq 10a
      // 049: aload 0
      // 04a: getfield a/cB.O Ljava/util/List;
      // 04d: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 052: astore 11
      // 054: aload 11
      // 056: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 05b: ifeq 0ec
      // 05e: aload 11
      // 060: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 065: checkcast a/F5
      // 068: astore 12
      // 06a: iload 5
      // 06c: lload 3
      // 06d: lconst_1
      // 06e: lcmp
      // 06f: ifle 0f7
      // 072: ifeq 0f5
      // 075: aload 12
      // 077: iload 5
      // 079: ifeq 0b0
      // 07c: goto 089
      // 07f: ldc2_w -2394986847650842924
      // 082: lload 3
      // 083: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/cB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: athrow
      // 089: aload 2
      // 08a: invokeinterface a/F5.f (La/cC;)La/oD; 2
      // 08f: aload 10
      // 091: if_acmpne 0e7
      // 094: goto 0a1
      // 097: ldc2_w -2394986847650842924
      // 09a: lload 3
      // 09b: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/cB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: athrow
      // 0a1: aload 12
      // 0a3: goto 0b0
      // 0a6: ldc2_w -2394986847650842924
      // 0a9: lload 3
      // 0aa: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/cB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: athrow
      // 0b0: invokestatic a/oR.X (Ljava/lang/Object;)J
      // 0b3: lstore 13
      // 0b5: aload 12
      // 0b7: aload 0
      // 0b8: aload 12
      // 0ba: aload 2
      // 0bb: aload 6
      // 0bd: invokedynamic get (La/cB;La/F5;La/cC;La/J;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/cB.lambda$submit$0 (La/F5;La/cC;La/J;)Ljava/lang/Object;, ()Ljava/lang/Object; ]
      // 0c2: invokestatic a/QO.w (Ljava/lang/Object;Ljava/util/function/Supplier;)Ljava/lang/Object;
      // 0c5: pop
      // 0c6: lload 13
      // 0c8: invokestatic a/oR.D (J)V
      // 0cb: goto 0e7
      // 0ce: astore 15
      // 0d0: aload 15
      // 0d2: invokestatic a/H9.y (Ljava/lang/Throwable;)V
      // 0d5: lload 13
      // 0d7: invokestatic a/oR.D (J)V
      // 0da: goto 0e7
      // 0dd: astore 16
      // 0df: lload 13
      // 0e1: invokestatic a/oR.D (J)V
      // 0e4: aload 16
      // 0e6: athrow
      // 0e7: iload 5
      // 0e9: ifne 054
      // 0ec: lload 3
      // 0ed: lconst_1
      // 0ee: lcmp
      // 0ef: iflt 0f5
      // 0f2: iinc 9 1
      // 0f5: iload 5
      // 0f7: ifne 036
      // 0fa: lconst_0
      // 0fb: lload 3
      // 0fc: lcmp
      // 0fd: ifge 10a
      // 100: getstatic a/cB.b Ljava/lang/String;
      // 103: aload 0
      // 104: getfield a/cB.c Ljava/lang/Runnable;
      // 107: invokestatic a/oR.s (Ljava/lang/String;Ljava/lang/Runnable;)V
      // 10a: return
      // try (64 -> 74): 75 java/lang/Throwable
      // try (56 -> 68): 69 java/lang/Throwable
      // try (50 -> 59): 60 java/lang/Throwable
      // try (81 -> 89): 92 java/lang/Throwable
      // try (81 -> 89): 98 null
      // try (92 -> 95): 98 null
      // try (98 -> 99): 98 null
   }

   static {
      a();
      long var0 = a ^ 23492747240464L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("î±`N¥\u0004\u009eä\u009dÍþGàáµ¡".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      b = var5;
      m = oD.values();
   }

   private static Throwable a(Throwable var0) {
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

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 21;
         case 1 -> 50;
         case 2 -> 10;
         case 3 -> 49;
         case 4 -> 23;
         case 5 -> 37;
         case 6 -> 25;
         case 7 -> 43;
         case 8 -> 16;
         case 9 -> 45;
         case 10 -> 17;
         case 11 -> 20;
         case 12 -> 40;
         case 13 -> 47;
         case 14 -> 56;
         case 15 -> 13;
         case 16 -> 33;
         case 17 -> 8;
         case 18 -> 4;
         case 19 -> 5;
         case 20 -> 11;
         case 21 -> 62;
         case 22 -> 58;
         case 23 -> 18;
         case 24 -> 31;
         case 25 -> 59;
         case 26 -> 12;
         case 27 -> 55;
         case 28 -> 24;
         case 29 -> 19;
         case 30 -> 27;
         case 31 -> 41;
         case 32 -> 14;
         case 33 -> 61;
         case 34 -> 22;
         case 35 -> 39;
         case 36 -> 63;
         case 37 -> 29;
         case 38 -> 2;
         case 39 -> 51;
         case 40 -> 32;
         case 41 -> 9;
         case 42 -> 1;
         case 43 -> 0;
         case 44 -> 38;
         case 45 -> 34;
         case 46 -> 57;
         case 47 -> 36;
         case 48 -> 52;
         case 49 -> 30;
         case 50 -> 60;
         case 51 -> 53;
         case 52 -> 6;
         case 53 -> 42;
         case 54 -> 46;
         case 55 -> 15;
         case 56 -> 48;
         case 57 -> 35;
         case 58 -> 26;
         case 59 -> 7;
         case 60 -> 44;
         case 61 -> 3;
         case 62 -> 28;
         default -> 54;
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
      d[0] = "\u001c\\Yc";
      d[1] = "\u001d=\u0006I^n\u00162\u0017\u0006$j\u00053\u0007I\u0012n\u0012";
      d[2] = "> 5y";
      d[3] = int.class;
      f[3] = "java/lang/Integer";
      d[4] = "DE4\u0017";
      d[5] = boolean.class;
      f[5] = "java/lang/Boolean";
      d[6] = void.class;
      f[6] = "java/lang/Void";
      d[7] = "v\u000eF\u001a\u0006{}\u0001WUguv\nS\u000f";
      d[8] = "[Gv\u0000,B]\u0011j^\u001cj`\u0011l\u001axD\r\u0013v_$#";
      d[9] = "[SB=Y\u0018YT\\GN|\f\u0012J}UC\rV\u0013v'E\u000eM\u00145\u0018DJ\u0014\u001fG";
      d[10] = "Hf/\u001ce\u001cN03BU\u0005s05\u00061\u001a\u001e2/Cm}Obf\u001e*\u0007Iu4\u0000U";
      d[11] = " 'F\u0010i}!-W\u001f\u0010X\u0019~@T|x)+JPw\u0014";
      d[12] = "\u001c?HD}v\u001d5YK\u0004^%fN\u0000hs\u00153D\u0004c\u001f";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, cB.class.getClassLoader());
            d[var4] = var5;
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
      Object var5 = d[var4];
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
            d[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  d[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(538419671687473L, 0L);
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
      Object var5 = d[var4];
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
            d[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(538419671687473L, 0L);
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
                  d[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(538419671687473L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 212 && var8 != 'f' && var8 != 210 && var8 != 'T') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 228) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 226) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 212) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'f') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 210) {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/cB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
