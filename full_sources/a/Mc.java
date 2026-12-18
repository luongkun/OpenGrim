package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentMap;
import native.Loader;

public class Mc {
   public static int g;
   private static int r;
   private final C0U f;
   private final jV U;
   private int[] G;
   private int[] x;
   private int[] c;
   private double[] D;
   private double[] y;
   private int[] O;
   private byte[] N;
   private int[] k;
   private int[] Q;
   private int[] I;
   private long[] s;
   private int[] X;
   private boolean[] M;
   private int n;
   private static long a;
   private static String[] b;
   private static ConcurrentMap d;
   private static Map e;
   private static long[] h;
   private static ConcurrentMap i;
   private static Map j;
   private static Object[] l;
   private static String[] m;

   public Mc(C0U param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Mc.a J
      // 03: ldc2_w 105538071358241
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 8247577034836528885
      // 0b: lload 3
      // 0c: invokedynamic X (JJ)Z bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 5
      // 13: iload 5
      // 15: aload 0
      // 16: invokespecial java/lang/Object.<init> ()V
      // 19: ifeq aa
      // 1c: iload 2
      // 1d: bipush 1
      // 1e: if_icmpge 36
      // 21: new java/lang/IllegalArgumentException
      // 24: dup
      // 25: iload 2
      // 26: pop
      // 27: aconst_null
      // 28: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 2b: athrow
      // 2c: ldc2_w 8248095094829531161
      // 2f: lload 3
      // 30: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: aload 1
      // 38: aconst_null
      // 39: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 3c: checkcast a/C0U
      // 3f: putfield a/Mc.f La/C0U;
      // 42: aload 0
      // 43: new a/jV
      // 46: dup
      // 47: iload 2
      // 48: bipush -1
      // 49: invokespecial a/jV.<init> (II)V
      // 4c: putfield a/Mc.U La/jV;
      // 4f: aload 0
      // 50: iload 2
      // 51: newarray 10
      // 53: putfield a/Mc.G [I
      // 56: aload 0
      // 57: iload 2
      // 58: newarray 10
      // 5a: putfield a/Mc.x [I
      // 5d: aload 0
      // 5e: iload 2
      // 5f: newarray 10
      // 61: putfield a/Mc.c [I
      // 64: aload 0
      // 65: iload 2
      // 66: newarray 7
      // 68: putfield a/Mc.D [D
      // 6b: aload 0
      // 6c: iload 2
      // 6d: newarray 7
      // 6f: putfield a/Mc.y [D
      // 72: aload 0
      // 73: iload 2
      // 74: newarray 10
      // 76: putfield a/Mc.O [I
      // 79: aload 0
      // 7a: iload 2
      // 7b: newarray 8
      // 7d: putfield a/Mc.N [B
      // 80: aload 0
      // 81: iload 2
      // 82: newarray 10
      // 84: putfield a/Mc.k [I
      // 87: aload 0
      // 88: iload 2
      // 89: newarray 10
      // 8b: putfield a/Mc.Q [I
      // 8e: aload 0
      // 8f: iload 2
      // 90: newarray 10
      // 92: putfield a/Mc.I [I
      // 95: aload 0
      // 96: iload 2
      // 97: newarray 11
      // 99: putfield a/Mc.s [J
      // 9c: aload 0
      // 9d: iload 2
      // 9e: newarray 10
      // a0: putfield a/Mc.X [I
      // a3: aload 0
      // a4: iload 2
      // a5: newarray 4
      // a7: putfield a/Mc.M [Z
      // aa: iload 5
      // ac: ifne e0
      // af: ldc2_w 8248318242920057714
      // b2: lload 3
      // b3: invokedynamic X (JJ)Z bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b8: ifeq d6
      // bb: goto c8
      // be: ldc2_w 8248095094829531161
      // c1: lload 3
      // c2: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c7: athrow
      // c8: bipush 0
      // c9: goto d7
      // cc: ldc2_w 8248095094829531161
      // cf: lload 3
      // d0: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d5: athrow
      // d6: bipush 1
      // d7: ldc2_w 8247268626773653945
      // da: lload 3
      // db: invokedynamic X (ZJJ)V bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e0: return
      // try (12 -> 22): 22 java/lang/IllegalArgumentException
      // try (91 -> 97): 98 java/lang/IllegalArgumentException
      // try (93 -> 104): 104 java/lang/IllegalArgumentException
   }

   public native int b(int var1, int var2, int var3);

   public int Y(int var1, int var2, int var3) {
      long var4 = a ^ 116483563269764L;
      return c<"r">(this.U, c<"X">(var1, var2, var3, -5201599682320206036L, var4), -5201287341615975422L, var4);
   }

   private native boolean J(Object[] var1);

   public native int e();

   public int Y(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Mc.a J
      // 03: ldc2_w 94849320975649
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 127188979462333
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -1984594152040670987
      // 14: lload 2
      // 15: invokedynamic X (JJ)Z bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: istore 6
      // 1c: getstatic a/Mc.R Z
      // 1f: iload 6
      // 21: ifeq ab
      // 24: ifne a5
      // 27: goto 34
      // 2a: ldc2_w -1984091313319881191
      // 2d: lload 2
      // 2e: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: athrow
      // 34: aload 0
      // 35: iload 6
      // 37: ifeq a6
      // 3a: goto 47
      // 3d: ldc2_w -1984091313319881191
      // 40: lload 2
      // 41: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: iload 1
      // 48: lload 4
      // 4a: bipush 2
      // 4b: anewarray 4
      // 4e: dup_x2
      // 4f: dup_x2
      // 50: pop
      // 51: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 54: bipush 1
      // 55: swap
      // 56: aastore
      // 57: dup_x1
      // 58: swap
      // 59: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5c: bipush 0
      // 5d: swap
      // 5e: aastore
      // 5f: invokevirtual a/Mc.J ([Ljava/lang/Object;)Z
      // 62: ifne a5
      // 65: goto 72
      // 68: ldc2_w -1984091313319881191
      // 6b: lload 2
      // 6c: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: athrow
      // 72: new java/lang/AssertionError
      // 75: dup
      // 76: iload 1
      // 77: sipush 12362
      // 7a: ldc2_w 2680153358087211314
      // 7d: lload 2
      // 7e: lxor
      // 7f: invokedynamic s (IJ)Ljava/lang/String; bsm=a/Mc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: swap
      // 85: sipush 10902
      // 88: ldc2_w 8580439100817265644
      // 8b: lload 2
      // 8c: lxor
      // 8d: invokedynamic s (IJ)Ljava/lang/String; bsm=a/Mc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 97: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 9a: athrow
      // 9b: ldc2_w -1984091313319881191
      // 9e: lload 2
      // 9f: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: athrow
      // a5: aload 0
      // a6: getfield a/Mc.G [I
      // a9: iload 1
      // aa: iaload
      // ab: ireturn
      // try (14 -> 18): 19 java/lang/IllegalArgumentException
      // try (17 -> 26): 27 java/lang/IllegalArgumentException
      // try (23 -> 50): 51 java/lang/IllegalArgumentException
      // try (31 -> 72): 72 java/lang/IllegalArgumentException
   }

   public int H(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Mc.a J
      // 03: ldc2_w 53401858057514
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 23636264249526
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w 4358966502521471230
      // 14: lload 2
      // 15: invokedynamic X (JJ)Z bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: istore 6
      // 1c: getstatic a/Mc.R Z
      // 1f: iload 6
      // 21: ifeq ab
      // 24: ifne a5
      // 27: goto 34
      // 2a: ldc2_w 4358483489406029330
      // 2d: lload 2
      // 2e: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: athrow
      // 34: aload 0
      // 35: iload 6
      // 37: ifeq a6
      // 3a: goto 47
      // 3d: ldc2_w 4358483489406029330
      // 40: lload 2
      // 41: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: iload 1
      // 48: lload 4
      // 4a: bipush 2
      // 4b: anewarray 4
      // 4e: dup_x2
      // 4f: dup_x2
      // 50: pop
      // 51: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 54: bipush 1
      // 55: swap
      // 56: aastore
      // 57: dup_x1
      // 58: swap
      // 59: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5c: bipush 0
      // 5d: swap
      // 5e: aastore
      // 5f: invokevirtual a/Mc.J ([Ljava/lang/Object;)Z
      // 62: ifne a5
      // 65: goto 72
      // 68: ldc2_w 4358483489406029330
      // 6b: lload 2
      // 6c: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: athrow
      // 72: new java/lang/AssertionError
      // 75: dup
      // 76: iload 1
      // 77: sipush 12362
      // 7a: ldc2_w 2680125104755118393
      // 7d: lload 2
      // 7e: lxor
      // 7f: invokedynamic s (IJ)Ljava/lang/String; bsm=a/Mc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: swap
      // 85: sipush 10902
      // 88: ldc2_w 8580396555990141927
      // 8b: lload 2
      // 8c: lxor
      // 8d: invokedynamic s (IJ)Ljava/lang/String; bsm=a/Mc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 97: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 9a: athrow
      // 9b: ldc2_w 4358483489406029330
      // 9e: lload 2
      // 9f: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: athrow
      // a5: aload 0
      // a6: getfield a/Mc.x [I
      // a9: iload 1
      // aa: iaload
      // ab: ireturn
      // try (14 -> 18): 19 java/lang/IllegalArgumentException
      // try (17 -> 26): 27 java/lang/IllegalArgumentException
      // try (23 -> 50): 51 java/lang/IllegalArgumentException
      // try (31 -> 72): 72 java/lang/IllegalArgumentException
   }

   public int O(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Mc.a J
      // 03: ldc2_w 47449463457747
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 16256880069199
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -7023411541840374487
      // 14: lload 2
      // 15: invokedynamic X (JJ)Z bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: istore 6
      // 1c: getstatic a/Mc.R Z
      // 1f: iload 6
      // 21: ifne ab
      // 24: ifne a5
      // 27: goto 34
      // 2a: ldc2_w -7024091417872028437
      // 2d: lload 2
      // 2e: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: athrow
      // 34: aload 0
      // 35: iload 6
      // 37: ifne a6
      // 3a: goto 47
      // 3d: ldc2_w -7024091417872028437
      // 40: lload 2
      // 41: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: iload 1
      // 48: lload 4
      // 4a: bipush 2
      // 4b: anewarray 4
      // 4e: dup_x2
      // 4f: dup_x2
      // 50: pop
      // 51: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 54: bipush 1
      // 55: swap
      // 56: aastore
      // 57: dup_x1
      // 58: swap
      // 59: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5c: bipush 0
      // 5d: swap
      // 5e: aastore
      // 5f: invokevirtual a/Mc.J ([Ljava/lang/Object;)Z
      // 62: ifne a5
      // 65: goto 72
      // 68: ldc2_w -7024091417872028437
      // 6b: lload 2
      // 6c: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: athrow
      // 72: new java/lang/AssertionError
      // 75: dup
      // 76: iload 1
      // 77: sipush 12362
      // 7a: ldc2_w 2680112519856829376
      // 7d: lload 2
      // 7e: lxor
      // 7f: invokedynamic s (IJ)Ljava/lang/String; bsm=a/Mc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: swap
      // 85: sipush 10902
      // 88: ldc2_w 8580389193772607774
      // 8b: lload 2
      // 8c: lxor
      // 8d: invokedynamic s (IJ)Ljava/lang/String; bsm=a/Mc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 97: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 9a: athrow
      // 9b: ldc2_w -7024091417872028437
      // 9e: lload 2
      // 9f: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: athrow
      // a5: aload 0
      // a6: getfield a/Mc.c [I
      // a9: iload 1
      // aa: iaload
      // ab: ireturn
      // try (14 -> 18): 19 java/lang/IllegalArgumentException
      // try (17 -> 26): 27 java/lang/IllegalArgumentException
      // try (23 -> 50): 51 java/lang/IllegalArgumentException
      // try (31 -> 72): 72 java/lang/IllegalArgumentException
   }

   public double r(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Mc.a J
      // 03: ldc2_w 84656571681604
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 115517659006680
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -7921634163068642882
      // 14: lload 2
      // 15: invokedynamic X (JJ)Z bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: istore 6
      // 1c: getstatic a/Mc.R Z
      // 1f: iload 6
      // 21: ifne 6f
      // 24: ifne a5
      // 27: goto 34
      // 2a: ldc2_w -7921253629005782916
      // 2d: lload 2
      // 2e: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: athrow
      // 34: aload 0
      // 35: iload 6
      // 37: ifne a6
      // 3a: goto 47
      // 3d: ldc2_w -7921253629005782916
      // 40: lload 2
      // 41: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: iload 1
      // 48: lload 4
      // 4a: bipush 2
      // 4b: anewarray 4
      // 4e: dup_x2
      // 4f: dup_x2
      // 50: pop
      // 51: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 54: bipush 1
      // 55: swap
      // 56: aastore
      // 57: dup_x1
      // 58: swap
      // 59: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5c: bipush 0
      // 5d: swap
      // 5e: aastore
      // 5f: invokevirtual a/Mc.J ([Ljava/lang/Object;)Z
      // 62: goto 6f
      // 65: ldc2_w -7921253629005782916
      // 68: lload 2
      // 69: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: ifne a5
      // 72: new java/lang/AssertionError
      // 75: dup
      // 76: iload 1
      // 77: sipush 12362
      // 7a: ldc2_w 2680147527942848343
      // 7d: lload 2
      // 7e: lxor
      // 7f: invokedynamic s (IJ)Ljava/lang/String; bsm=a/Mc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: swap
      // 85: sipush 10902
      // 88: ldc2_w 8580427509519263113
      // 8b: lload 2
      // 8c: lxor
      // 8d: invokedynamic s (IJ)Ljava/lang/String; bsm=a/Mc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 97: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 9a: athrow
      // 9b: ldc2_w -7921253629005782916
      // 9e: lload 2
      // 9f: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: athrow
      // a5: aload 0
      // a6: getfield a/Mc.D [D
      // a9: iload 1
      // aa: daload
      // ab: dreturn
      // try (14 -> 18): 19 java/lang/IllegalArgumentException
      // try (17 -> 26): 27 java/lang/IllegalArgumentException
      // try (23 -> 49): 50 java/lang/IllegalArgumentException
      // try (54 -> 72): 72 java/lang/IllegalArgumentException
   }

   public double V(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Mc.a J
      // 03: ldc2_w 134967691148339
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 104652056867247
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -1916454670762485273
      // 14: lload 2
      // 15: invokedynamic X (JJ)Z bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: istore 6
      // 1c: getstatic a/Mc.R Z
      // 1f: iload 6
      // 21: ifeq 6f
      // 24: ifne a5
      // 27: goto 34
      // 2a: ldc2_w -1917060141933570293
      // 2d: lload 2
      // 2e: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: athrow
      // 34: aload 0
      // 35: iload 6
      // 37: ifeq a6
      // 3a: goto 47
      // 3d: ldc2_w -1917060141933570293
      // 40: lload 2
      // 41: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: iload 1
      // 48: lload 4
      // 4a: bipush 2
      // 4b: anewarray 4
      // 4e: dup_x2
      // 4f: dup_x2
      // 50: pop
      // 51: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 54: bipush 1
      // 55: swap
      // 56: aastore
      // 57: dup_x1
      // 58: swap
      // 59: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5c: bipush 0
      // 5d: swap
      // 5e: aastore
      // 5f: invokevirtual a/Mc.J ([Ljava/lang/Object;)Z
      // 62: goto 6f
      // 65: ldc2_w -1917060141933570293
      // 68: lload 2
      // 69: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: ifne a5
      // 72: new java/lang/AssertionError
      // 75: dup
      // 76: iload 1
      // 77: sipush 12362
      // 7a: ldc2_w 2680202272541493280
      // 7d: lload 2
      // 7e: lxor
      // 7f: invokedynamic s (IJ)Ljava/lang/String; bsm=a/Mc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: swap
      // 85: sipush 10902
      // 88: ldc2_w 8580478130111238910
      // 8b: lload 2
      // 8c: lxor
      // 8d: invokedynamic s (IJ)Ljava/lang/String; bsm=a/Mc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 97: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 9a: athrow
      // 9b: ldc2_w -1917060141933570293
      // 9e: lload 2
      // 9f: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: athrow
      // a5: aload 0
      // a6: getfield a/Mc.y [D
      // a9: iload 1
      // aa: daload
      // ab: dreturn
      // try (14 -> 18): 19 java/lang/IllegalArgumentException
      // try (17 -> 26): 27 java/lang/IllegalArgumentException
      // try (23 -> 49): 50 java/lang/IllegalArgumentException
      // try (54 -> 72): 72 java/lang/IllegalArgumentException
   }

   public int j(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Mc.a J
      // 03: ldc2_w 34226847834722
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 64663534350334
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -345080346040973386
      // 14: lload 2
      // 15: invokedynamic X (JJ)Z bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: istore 6
      // 1c: getstatic a/Mc.R Z
      // 1f: iload 6
      // 21: ifeq ab
      // 24: ifne a5
      // 27: goto 34
      // 2a: ldc2_w -345547828578268838
      // 2d: lload 2
      // 2e: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: athrow
      // 34: aload 0
      // 35: iload 6
      // 37: ifeq a6
      // 3a: goto 47
      // 3d: ldc2_w -345547828578268838
      // 40: lload 2
      // 41: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: iload 1
      // 48: lload 4
      // 4a: bipush 2
      // 4b: anewarray 4
      // 4e: dup_x2
      // 4f: dup_x2
      // 50: pop
      // 51: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 54: bipush 1
      // 55: swap
      // 56: aastore
      // 57: dup_x1
      // 58: swap
      // 59: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5c: bipush 0
      // 5d: swap
      // 5e: aastore
      // 5f: invokevirtual a/Mc.J ([Ljava/lang/Object;)Z
      // 62: ifne a5
      // 65: goto 72
      // 68: ldc2_w -345547828578268838
      // 6b: lload 2
      // 6c: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: athrow
      // 72: new java/lang/AssertionError
      // 75: dup
      // 76: iload 1
      // 77: sipush 12362
      // 7a: ldc2_w 2680090540885005937
      // 7d: lload 2
      // 7e: lxor
      // 7f: invokedynamic s (IJ)Ljava/lang/String; bsm=a/Mc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: swap
      // 85: sipush 10902
      // 88: ldc2_w 8580376006825331887
      // 8b: lload 2
      // 8c: lxor
      // 8d: invokedynamic s (IJ)Ljava/lang/String; bsm=a/Mc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 97: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 9a: athrow
      // 9b: ldc2_w -345547828578268838
      // 9e: lload 2
      // 9f: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: athrow
      // a5: aload 0
      // a6: getfield a/Mc.O [I
      // a9: iload 1
      // aa: iaload
      // ab: ireturn
      // try (14 -> 18): 19 java/lang/IllegalArgumentException
      // try (17 -> 26): 27 java/lang/IllegalArgumentException
      // try (23 -> 50): 51 java/lang/IllegalArgumentException
      // try (31 -> 72): 72 java/lang/IllegalArgumentException
   }

   public boolean s(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Mc.a J
      // 03: ldc2_w 26727801729291
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 67764463434903
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w 2909044085790184671
      // 14: lload 2
      // 15: invokedynamic X (JJ)Z bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: istore 6
      // 1c: getstatic a/Mc.R Z
      // 1f: iload 6
      // 21: ifeq ab
      // 24: ifne a5
      // 27: goto 34
      // 2a: ldc2_w 2908579317733956147
      // 2d: lload 2
      // 2e: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: athrow
      // 34: aload 0
      // 35: iload 6
      // 37: ifeq a6
      // 3a: goto 47
      // 3d: ldc2_w 2908579317733956147
      // 40: lload 2
      // 41: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: iload 1
      // 48: lload 4
      // 4a: bipush 2
      // 4b: anewarray 4
      // 4e: dup_x2
      // 4f: dup_x2
      // 50: pop
      // 51: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 54: bipush 1
      // 55: swap
      // 56: aastore
      // 57: dup_x1
      // 58: swap
      // 59: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5c: bipush 0
      // 5d: swap
      // 5e: aastore
      // 5f: invokevirtual a/Mc.J ([Ljava/lang/Object;)Z
      // 62: ifne a5
      // 65: goto 72
      // 68: ldc2_w 2908579317733956147
      // 6b: lload 2
      // 6c: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: athrow
      // 72: new java/lang/AssertionError
      // 75: dup
      // 76: iload 1
      // 77: sipush 12362
      // 7a: ldc2_w 2680098400643187992
      // 7d: lload 2
      // 7e: lxor
      // 7f: invokedynamic s (IJ)Ljava/lang/String; bsm=a/Mc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: swap
      // 85: sipush 10902
      // 88: ldc2_w 8580370947320586182
      // 8b: lload 2
      // 8c: lxor
      // 8d: invokedynamic s (IJ)Ljava/lang/String; bsm=a/Mc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 97: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 9a: athrow
      // 9b: ldc2_w 2908579317733956147
      // 9e: lload 2
      // 9f: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: athrow
      // a5: aload 0
      // a6: getfield a/Mc.O [I
      // a9: iload 1
      // aa: iaload
      // ab: iload 6
      // ad: ifeq cf
      // b0: bipush -1
      // b1: if_icmpeq d2
      // b4: goto c1
      // b7: ldc2_w 2908579317733956147
      // ba: lload 2
      // bb: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c0: athrow
      // c1: bipush 1
      // c2: goto cf
      // c5: ldc2_w 2908579317733956147
      // c8: lload 2
      // c9: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ce: athrow
      // cf: goto d3
      // d2: bipush 0
      // d3: ireturn
      // try (14 -> 18): 19 java/lang/IllegalArgumentException
      // try (17 -> 26): 27 java/lang/IllegalArgumentException
      // try (23 -> 50): 51 java/lang/IllegalArgumentException
      // try (31 -> 72): 72 java/lang/IllegalArgumentException
      // try (80 -> 84): 85 java/lang/IllegalArgumentException
      // try (82 -> 90): 91 java/lang/IllegalArgumentException
   }

   public VY r(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Mc.a J
      // 03: ldc2_w 61900997177597
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 32585297657185
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w 3001966006792590633
      // 14: lload 2
      // 15: invokedynamic X (JJ)Z bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: istore 6
      // 1c: getstatic a/Mc.R Z
      // 1f: iload 6
      // 21: ifeq ab
      // 24: ifne a5
      // 27: goto 34
      // 2a: ldc2_w 3002627140748745669
      // 2d: lload 2
      // 2e: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: athrow
      // 34: aload 0
      // 35: iload 6
      // 37: ifeq a6
      // 3a: goto 47
      // 3d: ldc2_w 3002627140748745669
      // 40: lload 2
      // 41: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: iload 1
      // 48: lload 4
      // 4a: bipush 2
      // 4b: anewarray 4
      // 4e: dup_x2
      // 4f: dup_x2
      // 50: pop
      // 51: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 54: bipush 1
      // 55: swap
      // 56: aastore
      // 57: dup_x1
      // 58: swap
      // 59: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5c: bipush 0
      // 5d: swap
      // 5e: aastore
      // 5f: invokevirtual a/Mc.J ([Ljava/lang/Object;)Z
      // 62: ifne a5
      // 65: goto 72
      // 68: ldc2_w 3002627140748745669
      // 6b: lload 2
      // 6c: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: athrow
      // 72: new java/lang/AssertionError
      // 75: dup
      // 76: iload 1
      // 77: sipush 12362
      // 7a: ldc2_w 2680133572756243694
      // 7d: lload 2
      // 7e: lxor
      // 7f: invokedynamic s (IJ)Ljava/lang/String; bsm=a/Mc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: swap
      // 85: sipush 10902
      // 88: ldc2_w 8580406125649862192
      // 8b: lload 2
      // 8c: lxor
      // 8d: invokedynamic s (IJ)Ljava/lang/String; bsm=a/Mc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 97: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 9a: athrow
      // 9b: ldc2_w 3002627140748745669
      // 9e: lload 2
      // 9f: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: athrow
      // a5: aload 0
      // a6: getfield a/Mc.N [B
      // a9: iload 1
      // aa: baload
      // ab: istore 7
      // ad: iload 7
      // af: ifge c0
      // b2: aconst_null
      // b3: goto cc
      // b6: ldc2_w 3002627140748745669
      // b9: lload 2
      // ba: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf: athrow
      // c0: ldc2_w 3001845720275067221
      // c3: lload 2
      // c4: invokedynamic X (JJ)[La/VY; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c9: iload 7
      // cb: aaload
      // cc: areturn
      // try (14 -> 18): 19 java/lang/IllegalArgumentException
      // try (17 -> 26): 27 java/lang/IllegalArgumentException
      // try (23 -> 50): 51 java/lang/IllegalArgumentException
      // try (31 -> 72): 72 java/lang/IllegalArgumentException
      // try (81 -> 85): 85 java/lang/IllegalArgumentException
   }

   public int V(int var1) {
      return this.X[var1];
   }

   public int d(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Mc.a J
      // 03: ldc2_w 56325203462476
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 25102244332752
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w 1159724577646423192
      // 14: lload 2
      // 15: invokedynamic X (JJ)Z bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: istore 6
      // 1c: getstatic a/Mc.R Z
      // 1f: iload 6
      // 21: ifeq ab
      // 24: ifne a5
      // 27: goto 34
      // 2a: ldc2_w 1160365265369342580
      // 2d: lload 2
      // 2e: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: athrow
      // 34: aload 0
      // 35: iload 6
      // 37: ifeq a6
      // 3a: goto 47
      // 3d: ldc2_w 1160365265369342580
      // 40: lload 2
      // 41: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: iload 1
      // 48: lload 4
      // 4a: bipush 2
      // 4b: anewarray 4
      // 4e: dup_x2
      // 4f: dup_x2
      // 50: pop
      // 51: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 54: bipush 1
      // 55: swap
      // 56: aastore
      // 57: dup_x1
      // 58: swap
      // 59: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5c: bipush 0
      // 5d: swap
      // 5e: aastore
      // 5f: invokevirtual a/Mc.J ([Ljava/lang/Object;)Z
      // 62: ifne a5
      // 65: goto 72
      // 68: ldc2_w 1160365265369342580
      // 6b: lload 2
      // 6c: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: athrow
      // 72: new java/lang/AssertionError
      // 75: dup
      // 76: iload 1
      // 77: sipush 12362
      // 7a: ldc2_w 2680121434259340639
      // 7d: lload 2
      // 7e: lxor
      // 7f: invokedynamic s (IJ)Ljava/lang/String; bsm=a/Mc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: swap
      // 85: sipush 10902
      // 88: ldc2_w 8580398112160229249
      // 8b: lload 2
      // 8c: lxor
      // 8d: invokedynamic s (IJ)Ljava/lang/String; bsm=a/Mc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 97: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 9a: athrow
      // 9b: ldc2_w 1160365265369342580
      // 9e: lload 2
      // 9f: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: athrow
      // a5: aload 0
      // a6: getfield a/Mc.k [I
      // a9: iload 1
      // aa: iaload
      // ab: ireturn
      // try (14 -> 18): 19 java/lang/IllegalArgumentException
      // try (17 -> 26): 27 java/lang/IllegalArgumentException
      // try (23 -> 50): 51 java/lang/IllegalArgumentException
      // try (31 -> 72): 72 java/lang/IllegalArgumentException
   }

   public int G(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Mc.a J
      // 03: ldc2_w 50673965685209
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 13163443295301
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -4571767854400369885
      // 14: lload 2
      // 15: invokedynamic X (JJ)Z bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: istore 6
      // 1c: getstatic a/Mc.R Z
      // 1f: iload 6
      // 21: ifne ab
      // 24: ifne a5
      // 27: goto 34
      // 2a: ldc2_w -4571312897085574431
      // 2d: lload 2
      // 2e: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: athrow
      // 34: aload 0
      // 35: iload 6
      // 37: ifne a6
      // 3a: goto 47
      // 3d: ldc2_w -4571312897085574431
      // 40: lload 2
      // 41: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: iload 1
      // 48: lload 4
      // 4a: bipush 2
      // 4b: anewarray 4
      // 4e: dup_x2
      // 4f: dup_x2
      // 50: pop
      // 51: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 54: bipush 1
      // 55: swap
      // 56: aastore
      // 57: dup_x1
      // 58: swap
      // 59: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5c: bipush 0
      // 5d: swap
      // 5e: aastore
      // 5f: invokevirtual a/Mc.J ([Ljava/lang/Object;)Z
      // 62: ifne a5
      // 65: goto 72
      // 68: ldc2_w -4571312897085574431
      // 6b: lload 2
      // 6c: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: athrow
      // 72: new java/lang/AssertionError
      // 75: dup
      // 76: iload 1
      // 77: sipush 12362
      // 7a: ldc2_w 2680109151592902090
      // 7d: lload 2
      // 7e: lxor
      // 7f: invokedynamic s (IJ)Ljava/lang/String; bsm=a/Mc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: swap
      // 85: sipush 10902
      // 88: ldc2_w 8580394898584893204
      // 8b: lload 2
      // 8c: lxor
      // 8d: invokedynamic s (IJ)Ljava/lang/String; bsm=a/Mc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 97: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 9a: athrow
      // 9b: ldc2_w -4571312897085574431
      // 9e: lload 2
      // 9f: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: athrow
      // a5: aload 0
      // a6: getfield a/Mc.Q [I
      // a9: iload 1
      // aa: iaload
      // ab: ireturn
      // try (14 -> 18): 19 java/lang/IllegalArgumentException
      // try (17 -> 26): 27 java/lang/IllegalArgumentException
      // try (23 -> 50): 51 java/lang/IllegalArgumentException
      // try (31 -> 72): 72 java/lang/IllegalArgumentException
   }

   public int B(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Mc.a J
      // 03: ldc2_w 4850077603066
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -8237615844046261970
      // 0b: lload 2
      // 0c: invokedynamic X (JJ)Z bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: getstatic a/Mc.R Z
      // 16: iload 4
      // 18: ifeq 8d
      // 1b: ifne 87
      // 1e: goto 2b
      // 21: ldc2_w -8238133354368385086
      // 24: lload 2
      // 25: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: athrow
      // 2b: aload 0
      // 2c: getfield a/Mc.Q [I
      // 2f: iload 1
      // 30: iload 4
      // 32: ifeq 8c
      // 35: goto 42
      // 38: ldc2_w -8238133354368385086
      // 3b: lload 2
      // 3c: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: iaload
      // 43: iload 1
      // 44: if_icmpeq 87
      // 47: goto 54
      // 4a: ldc2_w -8238133354368385086
      // 4d: lload 2
      // 4e: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: new java/lang/AssertionError
      // 57: dup
      // 58: iload 1
      // 59: sipush 12362
      // 5c: ldc2_w 2680067760111329513
      // 5f: lload 2
      // 60: lxor
      // 61: invokedynamic s (IJ)Ljava/lang/String; bsm=a/Mc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: swap
      // 67: sipush 16113
      // 6a: ldc2_w 2710754999300632147
      // 6d: lload 2
      // 6e: lxor
      // 6f: invokedynamic s (IJ)Ljava/lang/String; bsm=a/Mc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 79: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 7c: athrow
      // 7d: ldc2_w -8238133354368385086
      // 80: lload 2
      // 81: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: athrow
      // 87: aload 0
      // 88: getfield a/Mc.I [I
      // 8b: iload 1
      // 8c: iaload
      // 8d: ireturn
      // try (8 -> 12): 13 java/lang/IllegalArgumentException
      // try (11 -> 22): 23 java/lang/IllegalArgumentException
      // try (17 -> 30): 31 java/lang/IllegalArgumentException
      // try (27 -> 52): 52 java/lang/IllegalArgumentException
   }

   public long k(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Mc.a J
      // 03: ldc2_w 127071105370166
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 5864404557102783180
      // 0b: lload 2
      // 0c: invokedynamic X (JJ)Z bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: getstatic a/Mc.R Z
      // 16: iload 4
      // 18: ifne 50
      // 1b: ifne 87
      // 1e: goto 2b
      // 21: ldc2_w 5863742410557547278
      // 24: lload 2
      // 25: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: athrow
      // 2b: aload 0
      // 2c: iload 4
      // 2e: ifne 88
      // 31: goto 3e
      // 34: ldc2_w 5863742410557547278
      // 37: lload 2
      // 38: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: getfield a/Mc.Q [I
      // 41: iload 1
      // 42: iaload
      // 43: goto 50
      // 46: ldc2_w 5863742410557547278
      // 49: lload 2
      // 4a: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: iload 1
      // 51: if_icmpeq 87
      // 54: new java/lang/AssertionError
      // 57: dup
      // 58: iload 1
      // 59: sipush 12362
      // 5c: ldc2_w 2680192181235776549
      // 5f: lload 2
      // 60: lxor
      // 61: invokedynamic s (IJ)Ljava/lang/String; bsm=a/Mc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: swap
      // 67: sipush 16113
      // 6a: ldc2_w 2710884076739523231
      // 6d: lload 2
      // 6e: lxor
      // 6f: invokedynamic s (IJ)Ljava/lang/String; bsm=a/Mc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 79: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 7c: athrow
      // 7d: ldc2_w 5863742410557547278
      // 80: lload 2
      // 81: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: athrow
      // 87: aload 0
      // 88: getfield a/Mc.s [J
      // 8b: iload 1
      // 8c: laload
      // 8d: lreturn
      // try (8 -> 12): 13 java/lang/IllegalArgumentException
      // try (11 -> 20): 21 java/lang/IllegalArgumentException
      // try (17 -> 28): 29 java/lang/IllegalArgumentException
      // try (33 -> 52): 52 java/lang/IllegalArgumentException
   }

   public boolean U(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Mc.a J
      // 03: ldc2_w 27673677406269
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 66820804701601
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -5086280974503382329
      // 14: lload 2
      // 15: invokedynamic X (JJ)Z bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: istore 6
      // 1c: getstatic a/Mc.R Z
      // 1f: iload 6
      // 21: ifne ab
      // 24: ifne a5
      // 27: goto 34
      // 2a: ldc2_w -5085874464554349819
      // 2d: lload 2
      // 2e: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: athrow
      // 34: aload 0
      // 35: iload 6
      // 37: ifne a6
      // 3a: goto 47
      // 3d: ldc2_w -5085874464554349819
      // 40: lload 2
      // 41: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: iload 1
      // 48: lload 4
      // 4a: bipush 2
      // 4b: anewarray 4
      // 4e: dup_x2
      // 4f: dup_x2
      // 50: pop
      // 51: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 54: bipush 1
      // 55: swap
      // 56: aastore
      // 57: dup_x1
      // 58: swap
      // 59: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5c: bipush 0
      // 5d: swap
      // 5e: aastore
      // 5f: invokevirtual a/Mc.J ([Ljava/lang/Object;)Z
      // 62: ifne a5
      // 65: goto 72
      // 68: ldc2_w -5085874464554349819
      // 6b: lload 2
      // 6c: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: athrow
      // 72: new java/lang/AssertionError
      // 75: dup
      // 76: iload 1
      // 77: sipush 12362
      // 7a: ldc2_w 2680097181854635054
      // 7d: lload 2
      // 7e: lxor
      // 7f: invokedynamic s (IJ)Ljava/lang/String; bsm=a/Mc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: swap
      // 85: sipush 10902
      // 88: ldc2_w 8580369451775856368
      // 8b: lload 2
      // 8c: lxor
      // 8d: invokedynamic s (IJ)Ljava/lang/String; bsm=a/Mc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 97: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 9a: athrow
      // 9b: ldc2_w -5085874464554349819
      // 9e: lload 2
      // 9f: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Mc.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: athrow
      // a5: aload 0
      // a6: getfield a/Mc.M [Z
      // a9: iload 1
      // aa: baload
      // ab: ireturn
      // try (14 -> 18): 19 java/lang/IllegalArgumentException
      // try (17 -> 26): 27 java/lang/IllegalArgumentException
      // try (23 -> 50): 51 java/lang/IllegalArgumentException
      // try (31 -> 72): 72 java/lang/IllegalArgumentException
   }

   public void Z(int var1) {
      this.M[var1] = true;
   }

   public void Q(int var1) {
      this.D[var1] = 0.0;
   }

   public native void n(int var1, int var2, VY var3, double var4, int var6, int var7);

   public native void K();

   private native void t(Object[] var1);

   static {
      Loader.initClass(Mc.class);
      _0d9147c7d3efb493d9fc86f6f00ca5d5();
   }

   private static native IllegalArgumentException a(IllegalArgumentException var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int b(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native int a(long var0, long var2);

   private static native void a();

   private static native Class b(long var0, long var2);

   private static native Field a(Class var0, String var1, Class var2);

   private static native Field b(Class var0, String var1, Class var2);

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = m[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            l[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  l[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(1004000353262363L, 0L);
         }
      }
   }

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = m[var4];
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
            l[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1004000353262363L, 0L);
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
                  l[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(1004000353262363L, 0L);
         }
      }
   }

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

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
         throw new RuntimeException("a/Mc" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static native void _0d9147c7d3efb493d9fc86f6f00ca5d5();
}
