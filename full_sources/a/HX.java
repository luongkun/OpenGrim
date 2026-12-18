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
import java.util.List;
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
import org.jspecify.annotations.Nullable;

public class HX<T> {
   private final int X;
   private final List<T> s;
   private final Map<T, Integer> G;
   private @Nullable T i;
   private int F;
   private boolean x;
   private static final long a = odd.nR(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final ConcurrentMap f;
   private static final Map g;
   private static final Object[] h = new Object[16];
   private static final String[] j = new String[16];

   public HX(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/HX.a J
      // 03: ldc2_w 77781166760494
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -1114551148667002317
      // 0b: lload 2
      // 0c: invokedynamic Z (JJ)Z bsm=a/HX.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: iload 4
      // 15: aload 0
      // 16: invokespecial java/lang/Object.<init> ()V
      // 19: ifne 51
      // 1c: aload 0
      // 1d: new java/util/IdentityHashMap
      // 20: dup
      // 21: invokespecial java/util/IdentityHashMap.<init> ()V
      // 24: putfield a/HX.G Ljava/util/Map;
      // 27: iload 1
      // 28: ifgt 40
      // 2b: new java/lang/IllegalArgumentException
      // 2e: dup
      // 2f: iload 1
      // 30: pop
      // 31: aconst_null
      // 32: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 35: athrow
      // 36: ldc2_w -1114271765344264344
      // 39: lload 2
      // 3a: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HX.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: aload 0
      // 41: iload 1
      // 42: putfield a/HX.X I
      // 45: aload 0
      // 46: new java/util/ArrayList
      // 49: dup
      // 4a: iload 1
      // 4b: invokespecial java/util/ArrayList.<init> (I)V
      // 4e: putfield a/HX.s Ljava/util/List;
      // 51: iload 4
      // 53: ifeq 87
      // 56: ldc2_w -1114488326989850559
      // 59: lload 2
      // 5a: invokedynamic Z (JJ)Z bsm=a/HX.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: ifeq 7d
      // 62: goto 6f
      // 65: ldc2_w -1114271765344264344
      // 68: lload 2
      // 69: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HX.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: bipush 0
      // 70: goto 7e
      // 73: ldc2_w -1114271765344264344
      // 76: lload 2
      // 77: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HX.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: athrow
      // 7d: bipush 1
      // 7e: ldc2_w -1114579907216883162
      // 81: lload 2
      // 82: invokedynamic Z (ZJJ)V bsm=a/HX.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: return
      // try (12 -> 26): 26 java/lang/IllegalArgumentException
      // try (39 -> 45): 46 java/lang/IllegalArgumentException
      // try (41 -> 52): 52 java/lang/IllegalArgumentException
   }

   public int B(T param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/HX.a J
      // 003: ldc2_w 96955191472694
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 102347403265016
      // 00d: lxor
      // 00e: dup2
      // 00f: bipush 32
      // 011: lushr
      // 012: l2i
      // 013: istore 4
      // 015: dup2
      // 016: bipush 32
      // 018: lshl
      // 019: bipush 48
      // 01b: lushr
      // 01c: l2i
      // 01d: istore 5
      // 01f: dup2
      // 020: bipush 48
      // 022: lshl
      // 023: bipush 48
      // 025: lushr
      // 026: l2i
      // 027: istore 6
      // 029: pop2
      // 02a: pop2
      // 02b: ldc2_w 6958317591486970482
      // 02e: lload 2
      // 02f: invokedynamic Z (JJ)Z bsm=a/HX.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: istore 7
      // 036: aload 0
      // 037: iload 7
      // 039: ifeq 08f
      // 03c: getfield a/HX.x Z
      // 03f: ifeq 085
      // 042: goto 04f
      // 045: ldc2_w 6958432133082238832
      // 048: lload 2
      // 049: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HX.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: athrow
      // 04f: aload 1
      // 050: iload 7
      // 052: ifeq 08f
      // 055: goto 062
      // 058: ldc2_w 6958432133082238832
      // 05b: lload 2
      // 05c: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HX.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: athrow
      // 062: aload 0
      // 063: getfield a/HX.i Ljava/lang/Object;
      // 066: if_acmpne 085
      // 069: goto 076
      // 06c: ldc2_w 6958432133082238832
      // 06f: lload 2
      // 070: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HX.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: athrow
      // 076: aload 0
      // 077: getfield a/HX.F I
      // 07a: ireturn
      // 07b: ldc2_w 6958432133082238832
      // 07e: lload 2
      // 07f: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HX.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: athrow
      // 085: aload 0
      // 086: getfield a/HX.G Ljava/util/Map;
      // 089: aload 1
      // 08a: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 08f: checkcast java/lang/Integer
      // 092: astore 8
      // 094: iload 7
      // 096: ifeq 0f9
      // 099: aload 8
      // 09b: ifnull 0ff
      // 09e: goto 0ab
      // 0a1: ldc2_w 6958432133082238832
      // 0a4: lload 2
      // 0a5: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HX.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: athrow
      // 0ab: aload 0
      // 0ac: aload 1
      // 0ad: aload 8
      // 0af: invokevirtual java/lang/Integer.intValue ()I
      // 0b2: iload 4
      // 0b4: iload 5
      // 0b6: i2s
      // 0b7: iload 6
      // 0b9: i2c
      // 0ba: bipush 5
      // 0bb: anewarray 5
      // 0be: dup_x1
      // 0bf: swap
      // 0c0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c3: bipush 4
      // 0c4: swap
      // 0c5: aastore
      // 0c6: dup_x1
      // 0c7: swap
      // 0c8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0cb: bipush 3
      // 0cc: swap
      // 0cd: aastore
      // 0ce: dup_x1
      // 0cf: swap
      // 0d0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d3: bipush 2
      // 0d4: swap
      // 0d5: aastore
      // 0d6: dup_x1
      // 0d7: swap
      // 0d8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0db: bipush 1
      // 0dc: swap
      // 0dd: aastore
      // 0de: dup_x1
      // 0df: swap
      // 0e0: bipush 0
      // 0e1: swap
      // 0e2: aastore
      // 0e3: ldc2_w 6958541734050464291
      // 0e6: lload 2
      // 0e7: invokedynamic ì (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/HX.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: goto 0f9
      // 0ef: ldc2_w 6958432133082238832
      // 0f2: lload 2
      // 0f3: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HX.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: athrow
      // 0f9: aload 8
      // 0fb: invokevirtual java/lang/Integer.intValue ()I
      // 0fe: ireturn
      // 0ff: aload 0
      // 100: iload 7
      // 102: ifeq 12e
      // 105: getfield a/HX.s Ljava/util/List;
      // 108: invokeinterface java/util/List.size ()I 1
      // 10d: aload 0
      // 10e: getfield a/HX.X I
      // 111: if_icmpne 12d
      // 114: goto 121
      // 117: ldc2_w 6958432133082238832
      // 11a: lload 2
      // 11b: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HX.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: athrow
      // 121: bipush -1
      // 122: ireturn
      // 123: ldc2_w 6958432133082238832
      // 126: lload 2
      // 127: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HX.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: athrow
      // 12d: aload 0
      // 12e: getfield a/HX.s Ljava/util/List;
      // 131: invokeinterface java/util/List.size ()I 1
      // 136: istore 9
      // 138: iload 7
      // 13a: ifeq 20b
      // 13d: getstatic a/HX.W Z
      // 140: ifne 1b2
      // 143: goto 150
      // 146: ldc2_w 6958432133082238832
      // 149: lload 2
      // 14a: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HX.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: athrow
      // 150: iload 9
      // 152: iload 7
      // 154: ifeq 20d
      // 157: goto 164
      // 15a: ldc2_w 6958432133082238832
      // 15d: lload 2
      // 15e: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HX.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: athrow
      // 164: aload 0
      // 165: getfield a/HX.X I
      // 168: if_icmplt 1b2
      // 16b: goto 178
      // 16e: ldc2_w 6958432133082238832
      // 171: lload 2
      // 172: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HX.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: athrow
      // 178: new java/lang/AssertionError
      // 17b: dup
      // 17c: iload 9
      // 17e: aload 0
      // 17f: getfield a/HX.X I
      // 182: sipush 30149
      // 185: ldc2_w 6395183542922119765
      // 188: lload 2
      // 189: lxor
      // 18a: invokedynamic a (IJ)Ljava/lang/String; bsm=a/HX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: dup_x2
      // 190: pop
      // 191: sipush 16861
      // 194: ldc2_w 7885198220475186764
      // 197: lload 2
      // 198: lxor
      // 199: invokedynamic a (IJ)Ljava/lang/String; bsm=a/HX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: swap
      // 19f: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001" ]
      // 1a4: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 1a7: athrow
      // 1a8: ldc2_w 6958432133082238832
      // 1ab: lload 2
      // 1ac: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HX.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: athrow
      // 1b2: aload 0
      // 1b3: getfield a/HX.s Ljava/util/List;
      // 1b6: aload 1
      // 1b7: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1bc: pop
      // 1bd: aload 0
      // 1be: getfield a/HX.G Ljava/util/Map;
      // 1c1: aload 1
      // 1c2: iload 9
      // 1c4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1c7: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 1cc: pop
      // 1cd: aload 0
      // 1ce: aload 1
      // 1cf: iload 9
      // 1d1: iload 4
      // 1d3: iload 5
      // 1d5: i2s
      // 1d6: iload 6
      // 1d8: i2c
      // 1d9: bipush 5
      // 1da: anewarray 5
      // 1dd: dup_x1
      // 1de: swap
      // 1df: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1e2: bipush 4
      // 1e3: swap
      // 1e4: aastore
      // 1e5: dup_x1
      // 1e6: swap
      // 1e7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1ea: bipush 3
      // 1eb: swap
      // 1ec: aastore
      // 1ed: dup_x1
      // 1ee: swap
      // 1ef: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1f2: bipush 2
      // 1f3: swap
      // 1f4: aastore
      // 1f5: dup_x1
      // 1f6: swap
      // 1f7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1fa: bipush 1
      // 1fb: swap
      // 1fc: aastore
      // 1fd: dup_x1
      // 1fe: swap
      // 1ff: bipush 0
      // 200: swap
      // 201: aastore
      // 202: ldc2_w 6958541734050464291
      // 205: lload 2
      // 206: invokedynamic ì (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/HX.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: iload 9
      // 20d: ireturn
      // try (33 -> 38): 39 java/lang/IllegalArgumentException
      // try (36 -> 46): 47 java/lang/IllegalArgumentException
      // try (43 -> 54): 55 java/lang/IllegalArgumentException
      // try (51 -> 62): 62 java/lang/IllegalArgumentException
      // try (72 -> 76): 77 java/lang/IllegalArgumentException
      // try (74 -> 124): 125 java/lang/IllegalArgumentException
      // try (132 -> 140): 141 java/lang/IllegalArgumentException
      // try (135 -> 147): 147 java/lang/IllegalArgumentException
      // try (155 -> 159): 160 java/lang/IllegalArgumentException
      // try (157 -> 167): 168 java/lang/IllegalArgumentException
      // try (164 -> 175): 176 java/lang/IllegalArgumentException
      // try (172 -> 201): 201 java/lang/IllegalArgumentException
   }

   public List<T> g() {
      return List.copyOf(this.s);
   }

   public void h() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/HX.a J
      // 03: ldc2_w 23780434999431
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: getfield a/HX.s Ljava/util/List;
      // 0c: invokeinterface java/util/List.clear ()V 1
      // 11: ldc2_w 3035889547384778947
      // 14: lload 1
      // 15: invokedynamic Z (JJ)Z bsm=a/HX.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: aload 0
      // 1b: getfield a/HX.G Ljava/util/Map;
      // 1e: invokeinterface java/util/Map.clear ()V 1
      // 23: istore 3
      // 24: aload 0
      // 25: aconst_null
      // 26: putfield a/HX.i Ljava/lang/Object;
      // 29: aload 0
      // 2a: sipush 12866
      // 2d: ldc2_w 1679684758253268349
      // 30: lload 1
      // 31: lxor
      // 32: invokedynamic e (IJ)I bsm=a/HX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: putfield a/HX.x Z
      // 3a: ldc2_w 3035554250617897692
      // 3d: lload 1
      // 3e: invokedynamic Z (JJ)Z bsm=a/HX.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: ifne 6f
      // 46: iload 3
      // 47: ifeq 65
      // 4a: goto 57
      // 4d: ldc2_w 3035457651054577089
      // 50: lload 1
      // 51: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HX.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: bipush 0
      // 58: goto 66
      // 5b: ldc2_w 3035457651054577089
      // 5e: lload 1
      // 5f: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HX.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: bipush 1
      // 66: ldc2_w 3035616609385247998
      // 69: lload 1
      // 6a: invokedynamic Z (ZJJ)V bsm=a/HX.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: return
      // try (14 -> 30): 31 java/lang/IllegalArgumentException
      // try (28 -> 37): 37 java/lang/IllegalArgumentException
   }

   private void P(Object[] var1) {
      int var3 = (Integer)var1[2];
      int var5 = (Integer)var1[4];
      int var4 = (Integer)var1[3];
      long var7 = ((long)var3 << 32 | (long)var4 << 48 >>> 32 | (long)var5 << 48 >>> 48) ^ a;
      this.i = (T)var1[0];
      this.F = (Integer)var1[1];
      this.x = (boolean)b<"e">(13155, 8949143368853125041L ^ var7);
   }

   static {
      a();
      long var11 = a ^ 24824945520899L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[2];
      int var18 = 0;
      String var17 = "DÌ<å\u0094a\u0013\u0017¼l!\u0002±dª(²¿\\\u0016\u0014_l\u0004T6¶Íò<½:\u0018lýõ\u0084¦/\u0087Q\b)¡´\u008eAE\u0013¯ÛíÚeb¸\u0095";
      int var19 = "DÌ<å\u0094a\u0013\u0017¼l!\u0002±dª(²¿\\\u0016\u0014_l\u0004T6¶Íò<½:\u0018lýõ\u0084¦/\u0087Q\b)¡´\u008eAE\u0013¯ÛíÚeb¸\u0095".length();
      char var16 = ' ';
      int var15 = -1;

      while (true) {
         byte[] var21 = var13.doFinal(var17.substring(++var15, var15 + var16).getBytes("ISO-8859-1"));
         String var29 = a(var21).intern();
         int var10001 = -1;
         var20[var18++] = var29;
         if ((var15 += var16) >= var19) {
            b = var20;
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
            long[] var6 = new long[2];
            int var3 = 0;
            String var4 = "àc[²\u009f\rä\u0089Xbzc_&Z«";
            int var5 = "àc[²\u009f\rä\u0089Xbzc_&Z«".length();
            byte var2 = 0;

            do {
               var10001 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
               var10001 = var3++;
               long var8 = (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L;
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
               long var10004 = (var10[0] & 255L) << 56
                  | (var10[1] & 255L) << 48
                  | (var10[2] & 255L) << 40
                  | (var10[3] & 255L) << 32
                  | (var10[4] & 255L) << 24
                  | (var10[5] & 255L) << 16
                  | (var10[6] & 255L) << 8
                  | var10[7] & 255L;
               byte var33 = -1;
               var6[var10001] = var10004;
            } while (var2 < var5);

            e = var6;
            f = new ConcurrentHashMap();

            label33: {
               try {
                  if (!HX.class.desiredAssertionStatus()) {
                     var25 = true;
                     break label33;
                  }
               } catch (IllegalArgumentException var22) {
                  throw a(var22);
               }

               var25 = false;
            }

            W = var25;
            return;
         }

         var16 = var17.charAt(var15);
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 7939;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])d.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/HX", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = b[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = c.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/HX" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 29981;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = f.get(var14);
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
         throw new RuntimeException("a/HX", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = f.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/HX" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      }

      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 39;
         case 1 -> 21;
         case 2 -> 48;
         case 3 -> 1;
         case 4 -> 53;
         case 5 -> 63;
         case 6 -> 27;
         case 7 -> 62;
         case 8 -> 55;
         case 9 -> 2;
         case 10 -> 5;
         case 11 -> 41;
         case 12 -> 28;
         case 13 -> 29;
         case 14 -> 47;
         case 15 -> 8;
         case 16 -> 26;
         case 17 -> 13;
         case 18 -> 34;
         case 19 -> 0;
         case 20 -> 30;
         case 21 -> 61;
         case 22 -> 15;
         case 23 -> 25;
         case 24 -> 11;
         case 25 -> 17;
         case 26 -> 18;
         case 27 -> 49;
         case 28 -> 37;
         case 29 -> 23;
         case 30 -> 19;
         case 31 -> 51;
         case 32 -> 6;
         case 33 -> 16;
         case 34 -> 33;
         case 35 -> 9;
         case 36 -> 46;
         case 37 -> 44;
         case 38 -> 4;
         case 39 -> 60;
         case 40 -> 45;
         case 41 -> 10;
         case 42 -> 3;
         case 43 -> 38;
         case 44 -> 22;
         case 45 -> 32;
         case 46 -> 14;
         case 47 -> 50;
         case 48 -> 12;
         case 49 -> 57;
         case 50 -> 24;
         case 51 -> 52;
         case 52 -> 40;
         case 53 -> 54;
         case 54 -> 20;
         case 55 -> 56;
         case 56 -> 31;
         case 57 -> 36;
         case 58 -> 59;
         case 59 -> 35;
         case 60 -> 58;
         case 61 -> 7;
         case 62 -> 42;
         default -> 43;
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

      j[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      h[0] = "p\u0012g\u0004";
      h[1] = "FX9rM(MW(=*(@\\(r\u000f\u0005^^:~\u0006*X|7p\u00064XP }";
      h[2] = "dpZ\u0017";
      h[3] = boolean.class;
      j[3] = "java/lang/Boolean";
      h[4] = "!kh\u0011";
      h[5] = void.class;
      j[5] = "java/lang/Void";
      h[6] = "&e\u000fVK\u001bSE\u0004YZT2K\u000fR^\u000eF";
      h[7] = "CchO5!Hly\u0000T/Cg}Z";
      h[8] = "k(7\u00103~+3i/%@bl;@7{;nqWLydcdTw f)s/";
      h[9] = "v#\u0017N\u001bk*n\u001f\u0010$\u0018M%\u0018\u0016Z4w/\u001eH@Q";
      h[10] = "kobr_.*=!m2\u0001R;%tL4h1#*VQiahvY/iqq(2";
      h[11] = "\u001e\u0000)\u0001m3^\u001bw>J\r\u0012FmW`f^A%\u0006\u00126N\twUl6^\u0010)>";
      h[12] = ")7stuThe0k\u0018`\u0010c4rfN*i2,|+";
      h[13] = "Xa.um\u0010\u0004,&+RRcg!-,OYm's6*X=l/9TX-uqR";
      h[14] = "\u0016{<TmCW)\u007fK\u0000^//{R~Y\u0015%}\fd<";
      h[15] = ":W^F. f\u001aV\u0018\u0011z\u0001QQ\u001eo\u007f;[W@u\u001a";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4], false, HX.class.getClassLoader());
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

      String var6 = j[var4];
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
            var12 = b(526716180736389L, 0L);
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

      String var6 = j[var4];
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
            var23 = b(526716180736389L, 0L);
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
            var23 = b(526716180736389L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 232 && var8 != 235 && var8 != 207 && var8 != 253) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 236) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'Z') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 232) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 235) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 207) {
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
         throw new RuntimeException("a/HX" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
