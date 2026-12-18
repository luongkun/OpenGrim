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
import java.util.HashMap;
import java.util.Iterator;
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

public class bq extends AY {
   public static int P;
   public static int e;
   private static final int j;
   private static final int[] R;
   private static final String D;
   private static final String x;
   private static final String n;
   private static final String H;
   private static final String o;
   private static final String V;
   private final List<aS> w;
   private final List<aS> s;
   private static final long a = odd.AD(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map i = new HashMap(13);
   private static final long[] k;
   private static final ConcurrentMap p;
   private static final Map q;
   private static final Object[] t = new Object[13];
   private static final String[] v = new String[13];

   public bq(xr param1, N9 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bq.a J
      // 03: ldc2_w 69424269070116
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 26316784717100
      // 0d: lxor
      // 0e: lstore 5
      // 10: pop2
      // 11: aload 0
      // 12: aload 1
      // 13: aload 2
      // 14: invokespecial a/AY.<init> (La/xr;La/N9;)V
      // 17: ldc2_w -8803799030370788458
      // 1a: lload 3
      // 1b: invokedynamic ¤ (JJ)Ljava/lang/String; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: aload 0
      // 21: new java/util/ArrayList
      // 24: dup
      // 25: invokespecial java/util/ArrayList.<init> ()V
      // 28: putfield a/bq.w Ljava/util/List;
      // 2b: aload 0
      // 2c: aload 0
      // 2d: getfield a/bq.w Ljava/util/List;
      // 30: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
      // 33: putfield a/bq.s Ljava/util/List;
      // 36: astore 7
      // 38: aload 0
      // 39: lload 5
      // 3b: bipush 1
      // 3c: anewarray 80
      // 3f: dup_x2
      // 40: dup_x2
      // 41: pop
      // 42: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 45: bipush 0
      // 46: swap
      // 47: aastore
      // 48: invokevirtual a/bq.Y ([Ljava/lang/Object;)V
      // 4b: aload 7
      // 4d: ifnull 81
      // 50: ldc2_w -8803861235262744404
      // 53: lload 3
      // 54: invokedynamic ¤ (JJ)Z bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: ifeq 77
      // 5c: goto 69
      // 5f: ldc2_w -8803617460887735805
      // 62: lload 3
      // 63: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: bipush 0
      // 6a: goto 78
      // 6d: ldc2_w -8803617460887735805
      // 70: lload 3
      // 71: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: athrow
      // 77: bipush 1
      // 78: ldc2_w -8803740015080859388
      // 7b: lload 3
      // 7c: invokedynamic ¤ (ZJJ)V bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: return
      // try (28 -> 46): 47 java/lang/IllegalArgumentException
      // try (42 -> 53): 53 java/lang/IllegalArgumentException
   }

   public List<aS> Q() {
      return this.s;
   }

   public aS H() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bq.a J
      // 03: ldc2_w 8834572750194
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 78631547258926
      // 0d: lxor
      // 0e: lstore 3
      // 0f: dup2
      // 10: ldc2_w 16871316545809
      // 13: lxor
      // 14: lstore 5
      // 16: pop2
      // 17: ldc2_w 541742855633607104
      // 1a: lload 1
      // 1b: invokedynamic ¤ (JJ)Ljava/lang/String; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: astore 7
      // 22: aload 0
      // 23: aload 7
      // 25: ifnonnull 50
      // 28: getfield a/bq.w Ljava/util/List;
      // 2b: invokeinterface java/util/List.size ()I 1
      // 30: getstatic a/bq.P I
      // 33: if_icmplt 4f
      // 36: goto 43
      // 39: ldc2_w 541966585555562581
      // 3c: lload 1
      // 3d: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: aconst_null
      // 44: areturn
      // 45: ldc2_w 541966585555562581
      // 48: lload 1
      // 49: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: aload 0
      // 50: aload 0
      // 51: lload 5
      // 53: bipush 1
      // 54: anewarray 80
      // 57: dup_x2
      // 58: dup_x2
      // 59: pop
      // 5a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5d: bipush 0
      // 5e: swap
      // 5f: aastore
      // 60: invokevirtual a/bq.f ([Ljava/lang/Object;)[I
      // 63: lload 3
      // 64: dup2_x1
      // 65: pop2
      // 66: getstatic a/fS.NONE La/fS;
      // 69: bipush 1
      // 6a: invokestatic java/util/List.of ()Ljava/util/List;
      // 6d: bipush 5
      // 6e: anewarray 80
      // 71: dup_x1
      // 72: swap
      // 73: bipush 4
      // 74: swap
      // 75: aastore
      // 76: dup_x1
      // 77: swap
      // 78: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 7b: bipush 3
      // 7c: swap
      // 7d: aastore
      // 7e: dup_x1
      // 7f: swap
      // 80: bipush 2
      // 81: swap
      // 82: aastore
      // 83: dup_x1
      // 84: swap
      // 85: bipush 1
      // 86: swap
      // 87: aastore
      // 88: dup_x2
      // 89: dup_x2
      // 8a: pop
      // 8b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8e: bipush 0
      // 8f: swap
      // 90: aastore
      // 91: invokevirtual a/bq.q ([Ljava/lang/Object;)La/aS;
      // 94: astore 8
      // 96: aload 0
      // 97: getfield a/bq.w Ljava/util/List;
      // 9a: aload 8
      // 9c: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // a1: pop
      // a2: aload 0
      // a3: invokevirtual a/bq.c ()V
      // a6: aload 8
      // a8: areturn
      // try (18 -> 25): 26 java/lang/IllegalArgumentException
      // try (21 -> 32): 32 java/lang/IllegalArgumentException
   }

   public boolean s(aS param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bq.a J
      // 03: ldc2_w 22650006418230
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 4161524864049588100
      // 0b: lload 2
      // 0c: invokedynamic ¤ (JJ)Ljava/lang/String; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/bq.w Ljava/util/List;
      // 15: aload 1
      // 16: invokeinterface java/util/List.remove (Ljava/lang/Object;)Z 2
      // 1b: istore 5
      // 1d: astore 4
      // 1f: iload 5
      // 21: aload 4
      // 23: ifnonnull 49
      // 26: ifeq 47
      // 29: goto 36
      // 2c: ldc2_w 4161729772351622673
      // 2f: lload 2
      // 30: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: invokevirtual a/bq.c ()V
      // 3a: goto 47
      // 3d: ldc2_w 4161729772351622673
      // 40: lload 2
      // 41: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: iload 5
      // 49: ireturn
      // try (13 -> 17): 18 java/lang/IllegalArgumentException
      // try (16 -> 24): 25 java/lang/IllegalArgumentException
   }

   public void Q(aS param1, int[] param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bq.a J
      // 03: ldc2_w 2295315587061
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 122492246159527
      // 0d: lxor
      // 0e: lstore 5
      // 10: pop2
      // 11: ldc2_w 6125918448591555399
      // 14: lload 3
      // 15: invokedynamic ¤ (JJ)Ljava/lang/String; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: astore 7
      // 1c: aload 0
      // 1d: getfield a/bq.w Ljava/util/List;
      // 20: aload 1
      // 21: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 26: ifne 34
      // 29: return
      // 2a: ldc2_w 6125592181660050130
      // 2d: lload 3
      // 2e: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: athrow
      // 34: lload 5
      // 36: aload 2
      // 37: getstatic a/bq.R [I
      // 3a: bipush 3
      // 3b: anewarray 80
      // 3e: dup_x1
      // 3f: swap
      // 40: bipush 2
      // 41: swap
      // 42: aastore
      // 43: dup_x1
      // 44: swap
      // 45: bipush 1
      // 46: swap
      // 47: aastore
      // 48: dup_x2
      // 49: dup_x2
      // 4a: pop
      // 4b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4e: bipush 0
      // 4f: swap
      // 50: aastore
      // 51: invokestatic a/bq.V ([Ljava/lang/Object;)[I
      // 54: astore 8
      // 56: aload 7
      // 58: ifnonnull 8a
      // 5b: aload 1
      // 5c: invokevirtual a/aS.r ()[I
      // 5f: aload 8
      // 61: invokestatic java/util/Arrays.equals ([I[I)Z
      // 64: ifeq 7f
      // 67: goto 74
      // 6a: ldc2_w 6125592181660050130
      // 6d: lload 3
      // 6e: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: athrow
      // 74: return
      // 75: ldc2_w 6125592181660050130
      // 78: lload 3
      // 79: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: athrow
      // 7f: aload 1
      // 80: aload 8
      // 82: invokevirtual a/aS.u ([I)La/aS;
      // 85: pop
      // 86: aload 0
      // 87: invokevirtual a/bq.c ()V
      // 8a: return
      // try (14 -> 20): 20 java/lang/IllegalArgumentException
      // try (48 -> 55): 56 java/lang/IllegalArgumentException
      // try (50 -> 61): 61 java/lang/IllegalArgumentException
   }

   public void Z(aS param1, fS param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bq.a J
      // 03: ldc2_w 126216892545662
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 8108962585291583180
      // 0b: lload 3
      // 0c: invokedynamic ¤ (JJ)Ljava/lang/String; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: aload 0
      // 14: getfield a/bq.w Ljava/util/List;
      // 17: aload 1
      // 18: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 1d: ifeq 47
      // 20: aload 1
      // 21: invokevirtual a/aS.E ()La/fS;
      // 24: aload 5
      // 26: ifnonnull 53
      // 29: goto 36
      // 2c: ldc2_w 8109023045805590361
      // 2f: lload 3
      // 30: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 2
      // 37: if_acmpne 52
      // 3a: goto 47
      // 3d: ldc2_w 8109023045805590361
      // 40: lload 3
      // 41: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: return
      // 48: ldc2_w 8109023045805590361
      // 4b: lload 3
      // 4c: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: aload 2
      // 53: getstatic a/fS.NONE La/fS;
      // 56: if_acmpeq e7
      // 59: aload 0
      // 5a: getfield a/bq.w Ljava/util/List;
      // 5d: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 62: astore 6
      // 64: aload 6
      // 66: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 6b: ifeq e7
      // 6e: aload 6
      // 70: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 75: checkcast a/aS
      // 78: astore 7
      // 7a: aload 5
      // 7c: ifnonnull f1
      // 7f: aload 7
      // 81: aload 5
      // 83: ifnonnull b3
      // 86: goto 93
      // 89: ldc2_w 8109023045805590361
      // 8c: lload 3
      // 8d: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: athrow
      // 93: aload 1
      // 94: if_acmpeq e2
      // 97: goto a4
      // 9a: ldc2_w 8109023045805590361
      // 9d: lload 3
      // 9e: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: athrow
      // a4: aload 7
      // a6: goto b3
      // a9: ldc2_w 8109023045805590361
      // ac: lload 3
      // ad: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2: athrow
      // b3: aload 5
      // b5: ifnonnull e1
      // b8: invokevirtual a/aS.E ()La/fS;
      // bb: aload 2
      // bc: if_acmpne e2
      // bf: goto cc
      // c2: ldc2_w 8109023045805590361
      // c5: lload 3
      // c6: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cb: athrow
      // cc: aload 7
      // ce: getstatic a/fS.NONE La/fS;
      // d1: invokevirtual a/aS.G (La/fS;)La/aS;
      // d4: goto e1
      // d7: ldc2_w 8109023045805590361
      // da: lload 3
      // db: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e0: athrow
      // e1: pop
      // e2: aload 5
      // e4: ifnull 64
      // e7: aload 1
      // e8: aload 2
      // e9: invokevirtual a/aS.G (La/fS;)La/aS;
      // ec: pop
      // ed: aload 0
      // ee: invokevirtual a/bq.c ()V
      // f1: return
      // try (8 -> 17): 18 java/lang/IllegalArgumentException
      // try (13 -> 24): 25 java/lang/IllegalArgumentException
      // try (22 -> 30): 30 java/lang/IllegalArgumentException
      // try (48 -> 53): 54 java/lang/IllegalArgumentException
      // try (50 -> 60): 61 java/lang/IllegalArgumentException
      // try (58 -> 66): 67 java/lang/IllegalArgumentException
      // try (71 -> 76): 77 java/lang/IllegalArgumentException
      // try (73 -> 84): 85 java/lang/IllegalArgumentException
   }

   public LX Y(aS param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bq.a J
      // 03: ldc2_w 60473103471533
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 122995165957107
      // 0d: lxor
      // 0e: dup2
      // 0f: bipush 32
      // 11: lushr
      // 12: l2i
      // 13: istore 4
      // 15: dup2
      // 16: bipush 32
      // 18: lshl
      // 19: bipush 48
      // 1b: lushr
      // 1c: l2i
      // 1d: istore 5
      // 1f: dup2
      // 20: bipush 48
      // 22: lshl
      // 23: bipush 48
      // 25: lushr
      // 26: l2i
      // 27: istore 6
      // 29: pop2
      // 2a: pop2
      // 2b: ldc2_w -2784466232715360481
      // 2e: lload 2
      // 2f: invokedynamic ¤ (JJ)Ljava/lang/String; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: astore 7
      // 36: aload 0
      // 37: getfield a/bq.w Ljava/util/List;
      // 3a: aload 7
      // 3c: ifnonnull 66
      // 3f: aload 1
      // 40: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 45: ifeq 71
      // 48: goto 55
      // 4b: ldc2_w -2784828430823166326
      // 4e: lload 2
      // 4f: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: aload 1
      // 56: invokevirtual a/aS.K ()Ljava/util/List;
      // 59: goto 66
      // 5c: ldc2_w -2784828430823166326
      // 5f: lload 2
      // 60: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: invokeinterface java/util/List.size ()I 1
      // 6b: getstatic a/bq.e I
      // 6e: if_icmplt 7d
      // 71: aconst_null
      // 72: areturn
      // 73: ldc2_w -2784828430823166326
      // 76: lload 2
      // 77: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: athrow
      // 7d: aload 0
      // 7e: bipush 0
      // 7f: iload 4
      // 81: iload 5
      // 83: iload 6
      // 85: i2s
      // 86: bipush 4
      // 87: anewarray 80
      // 8a: dup_x1
      // 8b: swap
      // 8c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 8f: bipush 3
      // 90: swap
      // 91: aastore
      // 92: dup_x1
      // 93: swap
      // 94: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 97: bipush 2
      // 98: swap
      // 99: aastore
      // 9a: dup_x1
      // 9b: swap
      // 9c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 9f: bipush 1
      // a0: swap
      // a1: aastore
      // a2: dup_x1
      // a3: swap
      // a4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // a7: bipush 0
      // a8: swap
      // a9: aastore
      // aa: invokevirtual a/bq.E ([Ljava/lang/Object;)La/LX;
      // ad: astore 8
      // af: aload 1
      // b0: aload 8
      // b2: invokevirtual a/aS.B (La/LX;)V
      // b5: aload 0
      // b6: invokevirtual a/bq.c ()V
      // b9: aload 8
      // bb: areturn
      // try (33 -> 40): 41 java/lang/IllegalArgumentException
      // try (37 -> 47): 48 java/lang/IllegalArgumentException
      // try (52 -> 57): 57 java/lang/IllegalArgumentException
   }

   public boolean j(aS param1, LX param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bq.a J
      // 03: ldc2_w 9503158959406
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -587534013089027684
      // 0b: lload 3
      // 0c: invokedynamic ¤ (JJ)Ljava/lang/String; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: aload 0
      // 14: getfield a/bq.w Ljava/util/List;
      // 17: aload 1
      // 18: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 1d: aload 5
      // 1f: ifnonnull 43
      // 22: ifne 3e
      // 25: goto 32
      // 28: ldc2_w -587311761123688439
      // 2b: lload 3
      // 2c: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: athrow
      // 32: bipush 0
      // 33: ireturn
      // 34: ldc2_w -587311761123688439
      // 37: lload 3
      // 38: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: aload 1
      // 3f: aload 2
      // 40: invokevirtual a/aS.H (La/LX;)Z
      // 43: istore 6
      // 45: iload 6
      // 47: aload 5
      // 49: ifnonnull 6f
      // 4c: ifeq 6d
      // 4f: goto 5c
      // 52: ldc2_w -587311761123688439
      // 55: lload 3
      // 56: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: aload 0
      // 5d: invokevirtual a/bq.c ()V
      // 60: goto 6d
      // 63: ldc2_w -587311761123688439
      // 66: lload 3
      // 67: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: iload 6
      // 6f: ireturn
      // try (8 -> 15): 16 java/lang/IllegalArgumentException
      // try (14 -> 22): 22 java/lang/IllegalArgumentException
      // try (30 -> 34): 35 java/lang/IllegalArgumentException
      // try (33 -> 41): 42 java/lang/IllegalArgumentException
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public void K(aS var1, LX var2, int var3) {
      long var4 = a ^ 94658844163890L;
      long var6 = var4 ^ 52375961995348L;
      String var8 = d<"¤">(-737193554137289856L, var4);

      int var10000;
      label50: {
         try {
            var10000 = this.I(new Object[]{var6, var1, var2});
            if (var8 != null) {
               break label50;
            }

            if (var10000 == 0) {
               return;
            }
         } catch (IllegalArgumentException var14) {
            throw d<"¤">(var14, -737132783830416875L, var4);
         }

         var10000 = var1.K().indexOf(var2);
      }

      int var9 = var10000;
      int var10 = Math.clamp(var3, 0, var1.K().size() - 1);

      label39: {
         label38: {
            label37: {
               try {
                  var10000 = var9;
                  if (var8 != null) {
                     break label37;
                  }

                  if (var9 < 0) {
                     break label38;
                  }
               } catch (IllegalArgumentException var13) {
                  throw d<"¤">(var13, -737132783830416875L, var4);
               }

               var10000 = var9;
            }

            try {
               if (var10000 != var10) {
                  break label39;
               }
            } catch (IllegalArgumentException var12) {
               throw d<"¤">(var12, -737132783830416875L, var4);
            }
         }

         try {
            return;
         } catch (IllegalArgumentException var11) {
            throw d<"¤">(var11, -737132783830416875L, var4);
         }
      }

      var1.D(var9, var10);
      this.c();
   }

   public void W(aS param1, LX param2, xk param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bq.a J
      // 03: ldc2_w 63246884612516
      // 06: lxor
      // 07: lstore 4
      // 09: lload 4
      // 0b: dup2
      // 0c: ldc2_w 70575176081090
      // 0f: lxor
      // 10: lstore 6
      // 12: pop2
      // 13: aload 0
      // 14: lload 6
      // 16: aload 1
      // 17: aload 2
      // 18: bipush 3
      // 19: anewarray 80
      // 1c: dup_x1
      // 1d: swap
      // 1e: bipush 2
      // 1f: swap
      // 20: aastore
      // 21: dup_x1
      // 22: swap
      // 23: bipush 1
      // 24: swap
      // 25: aastore
      // 26: dup_x2
      // 27: dup_x2
      // 28: pop
      // 29: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2c: bipush 0
      // 2d: swap
      // 2e: aastore
      // 2f: invokevirtual a/bq.I ([Ljava/lang/Object;)Z
      // 32: ifeq 5d
      // 35: aload 3
      // 36: ifnull 5d
      // 39: goto 47
      // 3c: ldc2_w 2545450996133172355
      // 3f: lload 4
      // 41: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: aload 2
      // 48: aload 3
      // 49: invokevirtual a/LX.m (La/xk;)Z
      // 4c: ifne 69
      // 4f: goto 5d
      // 52: ldc2_w 2545450996133172355
      // 55: lload 4
      // 57: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: return
      // 5e: ldc2_w 2545450996133172355
      // 61: lload 4
      // 63: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: aload 0
      // 6a: invokevirtual a/bq.c ()V
      // 6d: return
      // try (10 -> 37): 38 java/lang/IllegalArgumentException
      // try (35 -> 46): 47 java/lang/IllegalArgumentException
      // try (42 -> 52): 52 java/lang/IllegalArgumentException
   }

   @Override
   protected CJQ j() {
      long var1 = a ^ 16287711785721L;
      String var10000 = d<"¤">(8651325383359194699L, var1);
      CJG var4 = new CJG();
      String var3 = var10000;
      Iterator var5 = this.w.iterator();

      label42:
      while (true) {
         if (var5.hasNext()) {
            aS var6 = (aS)var5.next();
            C0E var7 = new C0E();
            var7.w(b<"g">(28124, 7882368914761421826L ^ var1), kd.E(var6.r()));
            C0E var13 = var7;
            String var10001 = b<"g">(8901, 2874644101210692378L ^ var1);
            int var10002 = var6.E().S();

            CJG var8;
            label37:
            while (true) {
               var13.n(var10001, var10002);
               var7.z(b<"g">(14563, 5505114070569992496L ^ var1), var6.u().f());
               var14 = new CJG();
               if (var3 != null) {
                  break label42;
               }

               var8 = var14;
               Iterator var9 = var6.K().iterator();

               while (true) {
                  if (!var9.hasNext()) {
                     break label37;
                  }

                  LX var10 = (LX)var9.next();
                  C0E var11 = new C0E();
                  var13 = var11;
                  var10001 = b<"g">(25443, 8356742976131144370L ^ var1);
                  var10002 = var10.I().indexOf(var10.l());
                  if (var3 != null) {
                     break;
                  }

                  var11.n(var10001, var10002);
                  var11.w(b<"g">(10221, 4628165339453349425L ^ var1), Xj.p(var10.l().c()));
                  var8.e(var11);
                  if (var3 != null) {
                     break label37;
                  }
               }
            }

            var7.w(b<"g">(28048, 6820353932001055821L ^ var1), var8);
            var4.e(var7);
            if (var3 == null) {
               continue;
            }
         }

         var14 = var4;
         break;
      }

      try {
         if (!d<"¤">(8651229262872241521L, var1)) {
            d<"¤">("GHeGe", 8651181521986209791L, var1);
         }

         return var14;
      } catch (IllegalArgumentException var12) {
         throw d<"¤">(var12, 8650981007773650910L, var1);
      }
   }

   @Override
   protected void r(CJQ param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/bq.a J
      // 003: ldc2_w 5735586653318
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 112445193218934
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 82172580569562
      // 014: lxor
      // 015: lstore 6
      // 017: dup2
      // 018: ldc2_w 114653920447444
      // 01b: lxor
      // 01c: lstore 8
      // 01e: dup2
      // 01f: ldc2_w 37720875250294
      // 022: lxor
      // 023: lstore 10
      // 025: pop2
      // 026: ldc2_w -1265329533168553932
      // 029: lload 2
      // 02a: invokedynamic ¤ (JJ)Ljava/lang/String; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: astore 12
      // 031: aload 1
      // 032: invokevirtual a/CJQ.G ()Z
      // 035: ifne 043
      // 038: return
      // 039: ldc2_w -1265090917427881567
      // 03c: lload 2
      // 03d: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: athrow
      // 043: new java/util/ArrayList
      // 046: dup
      // 047: invokespecial java/util/ArrayList.<init> ()V
      // 04a: astore 13
      // 04c: aload 1
      // 04d: invokevirtual a/CJQ.n ()La/CJG;
      // 050: invokevirtual a/CJG.iterator ()Ljava/util/Iterator;
      // 053: astore 14
      // 055: aload 14
      // 057: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 05c: ifeq 1bd
      // 05f: aload 14
      // 061: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 066: checkcast a/CJQ
      // 069: astore 15
      // 06b: aload 12
      // 06d: ifnonnull 1ef
      // 070: aload 13
      // 072: aload 12
      // 074: ifnonnull 1e3
      // 077: goto 084
      // 07a: ldc2_w -1265090917427881567
      // 07d: lload 2
      // 07e: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: athrow
      // 084: invokeinterface java/util/List.size ()I 1
      // 089: getstatic a/bq.P I
      // 08c: if_icmpge 1bd
      // 08f: goto 09c
      // 092: ldc2_w -1265090917427881567
      // 095: lload 2
      // 096: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: athrow
      // 09c: aload 15
      // 09e: aload 12
      // 0a0: ifnonnull 0e4
      // 0a3: goto 0b0
      // 0a6: ldc2_w -1265090917427881567
      // 0a9: lload 2
      // 0aa: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: athrow
      // 0b0: invokevirtual a/CJQ.p ()Z
      // 0b3: ifne 0d5
      // 0b6: goto 0c3
      // 0b9: ldc2_w -1265090917427881567
      // 0bc: lload 2
      // 0bd: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: athrow
      // 0c3: aload 12
      // 0c5: ifnull 1bd
      // 0c8: goto 0d5
      // 0cb: ldc2_w -1265090917427881567
      // 0ce: lload 2
      // 0cf: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: athrow
      // 0d5: aload 15
      // 0d7: goto 0e4
      // 0da: ldc2_w -1265090917427881567
      // 0dd: lload 2
      // 0de: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: athrow
      // 0e4: invokevirtual a/CJQ.e ()La/C0E;
      // 0e7: astore 16
      // 0e9: aload 12
      // 0eb: aload 16
      // 0ed: sipush 28124
      // 0f0: ldc2_w 7882362733955580541
      // 0f3: lload 2
      // 0f4: lxor
      // 0f5: invokedynamic g (IJ)Ljava/lang/String; bsm=a/bq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: invokestatic a/kd.O (La/C0E;Ljava/lang/String;)[I
      // 0fd: astore 17
      // 0ff: aload 16
      // 101: sipush 8901
      // 104: ldc2_w 2874636263234293093
      // 107: lload 2
      // 108: lxor
      // 109: invokedynamic g (IJ)Ljava/lang/String; bsm=a/bq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: getstatic a/fS.NONE La/fS;
      // 111: invokevirtual a/fS.S ()I
      // 114: invokestatic a/kd.q (La/C0E;Ljava/lang/String;I)I
      // 117: invokestatic a/fS.O (I)La/fS;
      // 11a: astore 18
      // 11c: aload 16
      // 11e: sipush 14563
      // 121: ldc2_w 5505109530457462607
      // 124: lload 2
      // 125: lxor
      // 126: invokedynamic g (IJ)Ljava/lang/String; bsm=a/bq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: bipush 1
      // 12c: invokestatic a/kd.y (La/C0E;Ljava/lang/String;Z)Z
      // 12f: istore 19
      // 131: aload 0
      // 132: aload 16
      // 134: sipush 28048
      // 137: ldc2_w 6820358745923519026
      // 13a: lload 2
      // 13b: lxor
      // 13c: invokedynamic g (IJ)Ljava/lang/String; bsm=a/bq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: invokevirtual a/C0E.k (Ljava/lang/String;)La/CJQ;
      // 144: lload 4
      // 146: dup2_x1
      // 147: pop2
      // 148: bipush 2
      // 149: anewarray 80
      // 14c: dup_x1
      // 14d: swap
      // 14e: bipush 1
      // 14f: swap
      // 150: aastore
      // 151: dup_x2
      // 152: dup_x2
      // 153: pop
      // 154: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 157: bipush 0
      // 158: swap
      // 159: aastore
      // 15a: invokevirtual a/bq.h ([Ljava/lang/Object;)Ljava/util/List;
      // 15d: astore 20
      // 15f: aload 13
      // 161: aload 0
      // 162: lload 8
      // 164: aload 17
      // 166: getstatic a/bq.R [I
      // 169: bipush 3
      // 16a: anewarray 80
      // 16d: dup_x1
      // 16e: swap
      // 16f: bipush 2
      // 170: swap
      // 171: aastore
      // 172: dup_x1
      // 173: swap
      // 174: bipush 1
      // 175: swap
      // 176: aastore
      // 177: dup_x2
      // 178: dup_x2
      // 179: pop
      // 17a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 17d: bipush 0
      // 17e: swap
      // 17f: aastore
      // 180: invokestatic a/bq.V ([Ljava/lang/Object;)[I
      // 183: lload 6
      // 185: dup2_x1
      // 186: pop2
      // 187: aload 18
      // 189: iload 19
      // 18b: aload 20
      // 18d: bipush 5
      // 18e: anewarray 80
      // 191: dup_x1
      // 192: swap
      // 193: bipush 4
      // 194: swap
      // 195: aastore
      // 196: dup_x1
      // 197: swap
      // 198: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 19b: bipush 3
      // 19c: swap
      // 19d: aastore
      // 19e: dup_x1
      // 19f: swap
      // 1a0: bipush 2
      // 1a1: swap
      // 1a2: aastore
      // 1a3: dup_x1
      // 1a4: swap
      // 1a5: bipush 1
      // 1a6: swap
      // 1a7: aastore
      // 1a8: dup_x2
      // 1a9: dup_x2
      // 1aa: pop
      // 1ab: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ae: bipush 0
      // 1af: swap
      // 1b0: aastore
      // 1b1: invokevirtual a/bq.q ([Ljava/lang/Object;)La/aS;
      // 1b4: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1b9: pop
      // 1ba: ifnull 055
      // 1bd: aload 13
      // 1bf: lload 10
      // 1c1: bipush 2
      // 1c2: anewarray 80
      // 1c5: dup_x2
      // 1c6: dup_x2
      // 1c7: pop
      // 1c8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1cb: bipush 1
      // 1cc: swap
      // 1cd: aastore
      // 1ce: dup_x1
      // 1cf: swap
      // 1d0: bipush 0
      // 1d1: swap
      // 1d2: aastore
      // 1d3: invokestatic a/bq.A ([Ljava/lang/Object;)V
      // 1d6: aload 0
      // 1d7: getfield a/bq.w Ljava/util/List;
      // 1da: invokeinterface java/util/List.clear ()V 1
      // 1df: aload 0
      // 1e0: getfield a/bq.w Ljava/util/List;
      // 1e3: aload 13
      // 1e5: invokeinterface java/util/List.addAll (Ljava/util/Collection;)Z 2
      // 1ea: pop
      // 1eb: aload 0
      // 1ec: invokevirtual a/bq.c ()V
      // 1ef: return
      // try (26 -> 30): 30 java/lang/IllegalArgumentException
      // try (49 -> 54): 55 java/lang/IllegalArgumentException
      // try (51 -> 62): 63 java/lang/IllegalArgumentException
      // try (59 -> 70): 71 java/lang/IllegalArgumentException
      // try (67 -> 77): 78 java/lang/IllegalArgumentException
      // try (75 -> 84): 85 java/lang/IllegalArgumentException
      // try (82 -> 90): 91 java/lang/IllegalArgumentException
   }

   private List h(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast a/CJQ
      // 011: astore 4
      // 013: pop
      // 014: getstatic a/bq.a J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: lload 2
      // 01b: dup2
      // 01c: ldc2_w 122945190190426
      // 01f: lxor
      // 020: dup2
      // 021: bipush 32
      // 023: lushr
      // 024: l2i
      // 025: istore 5
      // 027: dup2
      // 028: bipush 32
      // 02a: lshl
      // 02b: bipush 48
      // 02d: lushr
      // 02e: l2i
      // 02f: istore 6
      // 031: dup2
      // 032: bipush 48
      // 034: lshl
      // 035: bipush 48
      // 037: lushr
      // 038: l2i
      // 039: istore 7
      // 03b: pop2
      // 03c: pop2
      // 03d: ldc2_w -8074225453384068682
      // 040: lload 2
      // 041: invokedynamic ¤ (JJ)Ljava/lang/String; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: new java/util/ArrayList
      // 049: dup
      // 04a: invokespecial java/util/ArrayList.<init> ()V
      // 04d: astore 9
      // 04f: astore 8
      // 051: aload 4
      // 053: aload 8
      // 055: ifnonnull 06a
      // 058: ifnull 082
      // 05b: goto 068
      // 05e: ldc2_w -8074024736936544221
      // 061: lload 2
      // 062: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: athrow
      // 068: aload 4
      // 06a: aload 8
      // 06c: ifnonnull 091
      // 06f: invokevirtual a/CJQ.G ()Z
      // 072: ifne 08f
      // 075: goto 082
      // 078: ldc2_w -8074024736936544221
      // 07b: lload 2
      // 07c: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: athrow
      // 082: aload 9
      // 084: areturn
      // 085: ldc2_w -8074024736936544221
      // 088: lload 2
      // 089: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: aload 4
      // 091: invokevirtual a/CJQ.n ()La/CJG;
      // 094: invokevirtual a/CJG.iterator ()Ljava/util/Iterator;
      // 097: astore 10
      // 099: aload 10
      // 09b: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0a0: ifeq 1ac
      // 0a3: aload 10
      // 0a5: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0aa: checkcast a/CJQ
      // 0ad: astore 11
      // 0af: aload 9
      // 0b1: aload 8
      // 0b3: lconst_1
      // 0b4: lload 2
      // 0b5: lcmp
      // 0b6: ifge 0be
      // 0b9: ifnonnull 1ae
      // 0bc: aload 8
      // 0be: ifnonnull 1ae
      // 0c1: goto 0ce
      // 0c4: ldc2_w -8074024736936544221
      // 0c7: lload 2
      // 0c8: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: athrow
      // 0ce: invokeinterface java/util/List.size ()I 1
      // 0d3: getstatic a/bq.e I
      // 0d6: if_icmpge 1ac
      // 0d9: goto 0e6
      // 0dc: ldc2_w -8074024736936544221
      // 0df: lload 2
      // 0e0: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: athrow
      // 0e6: aload 11
      // 0e8: aload 8
      // 0ea: ifnonnull 12e
      // 0ed: goto 0fa
      // 0f0: ldc2_w -8074024736936544221
      // 0f3: lload 2
      // 0f4: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: athrow
      // 0fa: invokevirtual a/CJQ.p ()Z
      // 0fd: ifne 11f
      // 100: goto 10d
      // 103: ldc2_w -8074024736936544221
      // 106: lload 2
      // 107: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: athrow
      // 10d: aload 8
      // 10f: ifnull 1ac
      // 112: goto 11f
      // 115: ldc2_w -8074024736936544221
      // 118: lload 2
      // 119: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: athrow
      // 11f: aload 11
      // 121: goto 12e
      // 124: ldc2_w -8074024736936544221
      // 127: lload 2
      // 128: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: athrow
      // 12e: invokevirtual a/CJQ.e ()La/C0E;
      // 131: astore 12
      // 133: aload 12
      // 135: sipush 25443
      // 138: ldc2_w 8356751635436301647
      // 13b: lload 2
      // 13c: lxor
      // 13d: invokedynamic g (IJ)Ljava/lang/String; bsm=a/bq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: bipush -1
      // 143: invokestatic a/kd.q (La/C0E;Ljava/lang/String;I)I
      // 146: istore 13
      // 148: aload 0
      // 149: iload 13
      // 14b: iload 5
      // 14d: iload 6
      // 14f: iload 7
      // 151: i2s
      // 152: bipush 4
      // 153: anewarray 80
      // 156: dup_x1
      // 157: swap
      // 158: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 15b: bipush 3
      // 15c: swap
      // 15d: aastore
      // 15e: dup_x1
      // 15f: swap
      // 160: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 163: bipush 2
      // 164: swap
      // 165: aastore
      // 166: dup_x1
      // 167: swap
      // 168: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 16b: bipush 1
      // 16c: swap
      // 16d: aastore
      // 16e: dup_x1
      // 16f: swap
      // 170: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 173: bipush 0
      // 174: swap
      // 175: aastore
      // 176: invokevirtual a/bq.E ([Ljava/lang/Object;)La/LX;
      // 179: astore 14
      // 17b: aload 14
      // 17d: invokevirtual a/LX.l ()La/xk;
      // 180: invokevirtual a/xk.c ()Ljava/util/List;
      // 183: aload 12
      // 185: sipush 10221
      // 188: ldc2_w 4628209449947212236
      // 18b: lload 2
      // 18c: lxor
      // 18d: invokedynamic g (IJ)Ljava/lang/String; bsm=a/bq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: invokevirtual a/C0E.k (Ljava/lang/String;)La/CJQ;
      // 195: invokestatic a/Xj.z (Ljava/lang/Iterable;La/CJQ;)V
      // 198: aload 9
      // 19a: aload 14
      // 19c: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1a1: pop
      // 1a2: goto 1a7
      // 1a5: astore 14
      // 1a7: aload 8
      // 1a9: ifnull 099
      // 1ac: aload 9
      // 1ae: areturn
      // try (123 -> 131): 132 java/lang/IllegalArgumentException
      // try (116 -> 125): 126 java/lang/IllegalArgumentException
      // try (108 -> 118): 119 java/lang/IllegalArgumentException
      // try (100 -> 111): 112 java/lang/IllegalArgumentException
      // try (93 -> 103): 104 java/lang/IllegalArgumentException
      // try (86 -> 95): 96 java/lang/IllegalArgumentException
      // try (62 -> 71): 71 java/lang/IllegalArgumentException
      // try (60 -> 64): 65 java/lang/IllegalArgumentException
      // try (50 -> 54): 55 java/lang/IllegalArgumentException
      // try (147 -> 196): 197 java/lang/IllegalArgumentException
   }

   private void Y(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 11046791714561L;
      List var10000 = this.w;
      int[] var10002 = N9.N(
            new int[]{
               c<"h">(19385, 3762812201503693435L ^ var2),
               c<"h">(14871, 4737189058963794885L ^ var2),
               c<"h">(12789, 4103554968913371190L ^ var2),
               c<"h">(3036, 1425355075304249858L ^ var2),
               c<"h">(21291, 6592092338317165296L ^ var2)
            }
         )
         .k();
      jW var10003 = jW.N(LC.l);
      Object[] var10007 = new Object[]{null, null, null, true};
      var10007[2] = var4;
      var10007[1] = var10003;
      var10007[0] = var10002;
      var10000.add(this.m(var10007));
      var10000 = this.w;
      var10002 = new int[c<"h">(16436, 2090504886914552295L ^ var2)];
      var10002[0] = c<"h">(10693, 9127466127922329620L ^ var2);
      var10002[1] = c<"h">(20985, 5710015465035202593L ^ var2);
      var10002[2] = c<"h">(3036, 1425355075304249858L ^ var2);
      var10002[3] = c<"h">(14871, 4737189058963794885L ^ var2);
      var10002[4] = c<"h">(22822, 7007349825706756327L ^ var2);
      var10002[5] = c<"h">(31847, 3034763662402563505L ^ var2);
      var10002[c<"h">(24957, 4680975805243469992L ^ var2)] = c<"h">(3036, 1425355075304249858L ^ var2);
      var10002[c<"h">(3596, 1394873097976340435L ^ var2)] = c<"h">(27801, 3172588484058725696L ^ var2);
      var10002 = N9.N(var10002).k();
      var10003 = jW.N(LC.M9);
      var10007 = new Object[]{null, null, null, false};
      var10007[2] = var4;
      var10007[1] = var10003;
      var10007[0] = var10002;
      var10000.add(this.m(var10007));
      var10000 = this.w;
      var10002 = new int[c<"h">(24957, 4680975805243469992L ^ var2)];
      var10002[0] = c<"h">(19385, 3762812201503693435L ^ var2);
      var10002[1] = c<"h">(31847, 3034763662402563505L ^ var2);
      var10002[2] = c<"h">(17292, 5025044873209352780L ^ var2);
      var10002[3] = c<"h">(20985, 5710015465035202593L ^ var2);
      var10002[4] = c<"h">(31847, 3034763662402563505L ^ var2);
      var10002[5] = c<"h">(5714, 8081358796844484488L ^ var2);
      var10002 = N9.N(var10002).k();
      var10003 = jW.j(LC.d, O8.S);
      var10007 = new Object[]{null, null, null, true};
      var10007[2] = var4;
      var10007[1] = var10003;
      var10007[0] = var10002;
      var10000.add(this.m(var10007));
   }

   private aS m(Object[] var1) {
      long var5 = (Long)var1[2];
      jW var3 = (jW)var1[1];
      int[] var4 = (int[])var1[0];
      boolean var2 = (Boolean)var1[3];
      var5 = a ^ var5;
      long var7 = var5 ^ 120174972014677L;
      long var10001 = var5 ^ 136226641481047L;
      int var9 = (int)((var5 ^ 136226641481047L) >>> 32);
      int var10 = (int)((var5 ^ 136226641481047L) << 32 >>> 48);
      int var11 = (int)(var10001 << 48 >>> 48);
      Object[] var10006 = new Object[]{null, null, null, Integer.valueOf((short)var11)};
      var10006[2] = var10;
      var10006[1] = var9;
      var10006[0] = 0;
      LX var13 = this.E(var10006);
      String var10000 = d<"¤">(-2305980935741357637L, var5);
      xI var14 = var13.v(xI.class);
      var14.h().L(var3);
      var13.m(var14);
      Object[] var10007 = new Object[]{null, null, null, Integer.valueOf((short)var11)};
      var10007[2] = var10;
      var10007[1] = var9;
      var10007[0] = 0;
      LX var15 = this.E(var10007);
      String var12 = var10000;
      var15.v(xU.class).J().P(M3.i);
      var10000 = var12;
      ArrayList var16 = new ArrayList();

      label26: {
         label25: {
            try {
               var16.add(var13);
               if (var10000 != null || var5 <= 0L) {
                  break label26;
               }

               if (!var2) {
                  break label25;
               }
            } catch (IllegalArgumentException var18) {
               throw d<"¤">(var18, -2306307607438137298L, var5);
            }

            var10006 = new Object[]{null, null, null, Integer.valueOf((short)var11)};
            var10006[2] = var10;
            var10006[1] = var9;
            var10006[0] = 0;
            LX var17 = this.E(var10006);
            var17.m(var17.v(xY.class));
            var16.add(var17);
         }

         var16.add(var15);
      }

      var10007 = new Object[]{null, var4, fS.NONE, true, var16};
      var10007[0] = var7;
      return this.q(var10007);
   }

   private aS q(Object[] var1) {
      long var5 = (Long)var1[0];
      var5 = a ^ var5;
      long var8 = var5 ^ 12470529683559L;
      aS var10 = new aS((int[])var1[1], (fS)var1[2], (Boolean)var1[3], (List<LX>)var1[4]);
      this.F(new Object[]{var10.u(), var8});
      return var10;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private LX E(Object[] var1) {
      int var2 = (Integer)var1[1];
      int var4 = (Integer)var1[3];
      int var5 = (Integer)var1[2];
      long var6 = ((long)var2 << 32 | (long)var5 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ a;
      long var8 = var6 ^ 32978158382437L;
      String var10000 = d<"¤">(-2856217935725050344L, var6);
      LX var11 = new LX((Integer)var1[0]);
      Iterator var12 = var11.I().iterator();
      String var10 = var10000;

      while (true) {
         Object var16;
         if (var12.hasNext()) {
            var16 = var12.next();
         } else {
            var16 = var11;
            if (var2 > 0) {
               return var11;
            }
         }

         label42:
         while (true) {
            xk var13 = (xk)var16;

            do {
               for (AY var15 : var13.c()) {
                  var16 = this;
                  if (var10 != null) {
                     continue label42;
                  }

                  this.F(new Object[]{var15, var8});
                  if (var2 <= 0 || var10 != null) {
                     break;
                  }
               }
            } while (var5 <= 0);

            if (var10 == null) {
               break;
            }

            var16 = var11;
            if (var2 > 0) {
               return var11;
            }
         }
      }
   }

   private void F(Object[] var1) {
      long var3 = (Long)var1[1];
      AY var2 = (AY)var1[0];
      var3 = a ^ var3;
      long var5 = var3 ^ 94009766775540L;
      String var10000 = d<"¤">(-4625789911127481975L, var3);
      bq var8 = this;
      var2.Z(() -> var8.c());
      String var7 = var10000;

      for (AY var9 : var2.H()) {
         this.F(new Object[]{var9, var5});
         if (var7 != null) {
            break;
         }
      }
   }

   private boolean I(Object[] param1) {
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
      // 04: checkcast a/aS
      // 07: astore 2
      // 08: dup
      // 09: bipush 0
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 4
      // 13: pop
      // 14: getstatic a/bq.a J
      // 17: lload 4
      // 19: lxor
      // 1a: lstore 4
      // 1c: ldc2_w -620216381602961120
      // 1f: lload 4
      // 21: invokedynamic ¤ (JJ)Ljava/lang/String; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: astore 6
      // 28: aload 0
      // 29: getfield a/bq.w Ljava/util/List;
      // 2c: aload 6
      // 2e: ifnonnull 5a
      // 31: aload 2
      // 32: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 37: ifeq 7c
      // 3a: goto 48
      // 3d: ldc2_w -619993159528398667
      // 40: lload 4
      // 42: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: aload 2
      // 49: invokevirtual a/aS.K ()Ljava/util/List;
      // 4c: goto 5a
      // 4f: ldc2_w -619993159528398667
      // 52: lload 4
      // 54: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: aload 1
      // 5b: bipush 2
      // 5c: aaload
      // 5d: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 62: aload 6
      // 64: ifnonnull 79
      // 67: ifeq 7c
      // 6a: goto 78
      // 6d: ldc2_w -619993159528398667
      // 70: lload 4
      // 72: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: bipush 1
      // 79: goto 7d
      // 7c: bipush 0
      // 7d: ireturn
      // try (21 -> 28): 29 java/lang/IllegalArgumentException
      // try (25 -> 35): 36 java/lang/IllegalArgumentException
      // try (40 -> 47): 48 java/lang/IllegalArgumentException
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private int[] f(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 79195156751022L;
      String var10000 = d<"¤">(7809789970862895653L, var2);
      int var7 = this.w.size() + 1;
      int var9 = var7;
      String var6 = var10000;
      C8 var12 = N9.k();
      int[] var10001 = new int[c<"h">(3596, 1394913201981354424L ^ var2)];
      var10001[0] = c<"h">(30381, 6807182129751427346L ^ var2);
      var10001[1] = c<"h">(19581, 1170655855523083211L ^ var2);
      var10001[2] = c<"h">(17292, 5025071791634365479L ^ var2);
      var10001[3] = c<"h">(20985, 5710040222852460106L ^ var2);
      var10001[4] = c<"h">(31847, 3034734432654033882L ^ var2);
      var10001[5] = c<"h">(5714, 8081408925940705763L ^ var2);
      var10001[c<"h">(24957, 4680934541559668419L ^ var2)] = c<"h">(17285, 8054889373201284158L ^ var2);
      int[] var8 = N9.N(var12.b(var10001).B(var9).o()).k();

      label28:
      while (true) {
         if (this.A(new Object[]{var4, var8})) {
            var7++;
         } else if (1L <= var2) {
            var16 = var8;
            break;
         }

         do {
            int var10 = var7;
            if (var2 >= 1L) {
               C8 var13 = N9.k();
               var10001 = new int[c<"h">(3596, 1394913201981354424L ^ var2)];
               var10001[0] = c<"h">(30381, 6807182129751427346L ^ var2);
               var10001[1] = c<"h">(19581, 1170655855523083211L ^ var2);
               var10001[2] = c<"h">(17292, 5025071791634365479L ^ var2);
               var10001[3] = c<"h">(20985, 5710040222852460106L ^ var2);
               var10001[4] = c<"h">(31847, 3034734432654033882L ^ var2);
               var10001[5] = c<"h">(5714, 8081408925940705763L ^ var2);
               var10001[c<"h">(24957, 4680934541559668419L ^ var2)] = c<"h">(17285, 8054889373201284158L ^ var2);
               int[] var14 = var13.b(var10001).B(var10).o();
               if (var6 != null) {
                  return var14;
               }

               var8 = N9.N(var14).k();
            }

            if (var6 == null) {
               continue label28;
            }
         } while (1L > var2);

         var16 = var8;
         break;
      }

      return var16;
   }

   private boolean A(Object[] param1) {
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
      // 0e: checkcast [I
      // 11: astore 4
      // 13: pop
      // 14: getstatic a/bq.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: lload 2
      // 1b: dup2
      // 1c: ldc2_w 59431993838037
      // 1f: lxor
      // 20: lstore 5
      // 22: pop2
      // 23: ldc2_w -4306585702723855745
      // 26: lload 2
      // 27: invokedynamic ¤ (JJ)Ljava/lang/String; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: aload 0
      // 2d: getfield a/bq.w Ljava/util/List;
      // 30: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 35: astore 8
      // 37: astore 7
      // 39: aload 8
      // 3b: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 40: ifeq a8
      // 43: aload 8
      // 45: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 4a: checkcast a/aS
      // 4d: astore 9
      // 4f: aload 9
      // 51: invokevirtual a/aS.r ()[I
      // 54: aload 4
      // 56: lload 5
      // 58: bipush 3
      // 59: anewarray 80
      // 5c: dup_x2
      // 5d: dup_x2
      // 5e: pop
      // 5f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 62: bipush 2
      // 63: swap
      // 64: aastore
      // 65: dup_x1
      // 66: swap
      // 67: bipush 1
      // 68: swap
      // 69: aastore
      // 6a: dup_x1
      // 6b: swap
      // 6c: bipush 0
      // 6d: swap
      // 6e: aastore
      // 6f: invokestatic a/bq.C ([Ljava/lang/Object;)Z
      // 72: aload 7
      // 74: lload 2
      // 75: ldc2_w 2216290183526878729
      // 78: lcmp
      // 79: ifgt 81
      // 7c: ifnonnull a9
      // 7f: aload 7
      // 81: ifnonnull a2
      // 84: goto 91
      // 87: ldc2_w -4307071940510583830
      // 8a: lload 2
      // 8b: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: athrow
      // 91: ifeq a3
      // 94: goto a1
      // 97: ldc2_w -4307071940510583830
      // 9a: lload 2
      // 9b: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0: athrow
      // a1: bipush 1
      // a2: ireturn
      // a3: aload 7
      // a5: ifnull 39
      // a8: bipush 0
      // a9: ireturn
      // try (38 -> 70): 71 java/lang/IllegalArgumentException
      // try (68 -> 76): 77 java/lang/IllegalArgumentException
   }

   private static boolean C(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast [I
      // 11: astore 2
      // 12: dup
      // 13: bipush 1
      // 14: aaload
      // 15: checkcast [I
      // 18: astore 1
      // 19: pop
      // 1a: getstatic a/bq.a J
      // 1d: lload 3
      // 1e: lxor
      // 1f: lstore 3
      // 20: ldc2_w 5123562089855506782
      // 23: lload 3
      // 24: invokedynamic ¤ (JJ)Ljava/lang/String; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: astore 5
      // 2b: aload 2
      // 2c: arraylength
      // 2d: aload 5
      // 2f: ifnonnull 51
      // 32: aload 1
      // 33: arraylength
      // 34: if_icmpeq 50
      // 37: goto 44
      // 3a: ldc2_w 5123785131557974219
      // 3d: lload 3
      // 3e: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: athrow
      // 44: bipush 0
      // 45: ireturn
      // 46: ldc2_w 5123785131557974219
      // 49: lload 3
      // 4a: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: bipush 0
      // 51: istore 6
      // 53: iload 6
      // 55: aload 2
      // 56: arraylength
      // 57: if_icmpge ac
      // 5a: aload 2
      // 5b: iload 6
      // 5d: iaload
      // 5e: aload 5
      // 60: lconst_0
      // 61: lload 3
      // 62: lcmp
      // 63: ifgt 6b
      // 66: ifnonnull b3
      // 69: aload 5
      // 6b: ifnonnull a3
      // 6e: goto 7b
      // 71: ldc2_w 5123785131557974219
      // 74: lload 3
      // 75: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: invokestatic java/lang/Character.toLowerCase (I)I
      // 7e: aload 1
      // 7f: iload 6
      // 81: iaload
      // 82: invokestatic java/lang/Character.toLowerCase (I)I
      // 85: if_icmpeq a4
      // 88: goto 95
      // 8b: ldc2_w 5123785131557974219
      // 8e: lload 3
      // 8f: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: athrow
      // 95: bipush 0
      // 96: goto a3
      // 99: ldc2_w 5123785131557974219
      // 9c: lload 3
      // 9d: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: athrow
      // a3: ireturn
      // a4: iinc 6 1
      // a7: aload 5
      // a9: ifnull 53
      // ac: lconst_0
      // ad: lload 3
      // ae: lcmp
      // af: ifge 5a
      // b2: bipush 1
      // b3: ireturn
      // try (26 -> 33): 34 java/lang/IllegalArgumentException
      // try (30 -> 40): 40 java/lang/IllegalArgumentException
      // try (50 -> 61): 62 java/lang/IllegalArgumentException
      // try (59 -> 72): 73 java/lang/IllegalArgumentException
      // try (66 -> 78): 79 java/lang/IllegalArgumentException
   }

   private static int[] V(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast [I
      // 007: astore 2
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 3
      // 012: dup
      // 013: bipush 2
      // 014: aaload
      // 015: checkcast [I
      // 018: astore 1
      // 019: pop
      // 01a: getstatic a/bq.a J
      // 01d: lload 3
      // 01e: lxor
      // 01f: lstore 3
      // 020: ldc2_w -5813979198810803948
      // 023: lload 3
      // 024: invokedynamic ¤ (JJ)Ljava/lang/String; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: astore 5
      // 02b: aload 2
      // 02c: aload 5
      // 02e: ifnonnull 088
      // 031: ifnull 065
      // 034: goto 041
      // 037: ldc2_w -5813791677058312063
      // 03a: lload 3
      // 03b: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: athrow
      // 041: aload 2
      // 042: arraylength
      // 043: aload 5
      // 045: ifnonnull 08a
      // 048: goto 055
      // 04b: ldc2_w -5813791677058312063
      // 04e: lload 3
      // 04f: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: athrow
      // 055: ifne 089
      // 058: goto 065
      // 05b: ldc2_w -5813791677058312063
      // 05e: lload 3
      // 05f: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: athrow
      // 065: aload 1
      // 066: aload 1
      // 067: arraylength
      // 068: sipush 17285
      // 06b: ldc2_w 8054931011895885583
      // 06e: lload 3
      // 06f: lxor
      // 070: invokedynamic h (IJ)I bsm=a/bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: invokestatic java/lang/Math.min (II)I
      // 078: invokestatic java/util/Arrays.copyOf ([II)[I
      // 07b: goto 088
      // 07e: ldc2_w -5813791677058312063
      // 081: lload 3
      // 082: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: athrow
      // 088: areturn
      // 089: bipush 0
      // 08a: istore 6
      // 08c: iload 6
      // 08e: aload 2
      // 08f: arraylength
      // 090: if_icmpge 0e2
      // 093: aload 2
      // 094: aload 5
      // 096: lconst_0
      // 097: lload 3
      // 098: lcmp
      // 099: ifgt 0a1
      // 09c: ifnonnull 0e3
      // 09f: aload 5
      // 0a1: ifnonnull 0e3
      // 0a4: goto 0b1
      // 0a7: ldc2_w -5813791677058312063
      // 0aa: lload 3
      // 0ab: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: athrow
      // 0b1: iload 6
      // 0b3: iaload
      // 0b4: invokestatic java/lang/Character.isWhitespace (I)Z
      // 0b7: ifeq 0e2
      // 0ba: goto 0c7
      // 0bd: ldc2_w -5813791677058312063
      // 0c0: lload 3
      // 0c1: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: athrow
      // 0c7: iinc 6 1
      // 0ca: aload 5
      // 0cc: ifnull 08c
      // 0cf: lconst_0
      // 0d0: lload 3
      // 0d1: lcmp
      // 0d2: ifgt 0e2
      // 0d5: goto 0e2
      // 0d8: ldc2_w -5813791677058312063
      // 0db: lload 3
      // 0dc: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: athrow
      // 0e2: aload 2
      // 0e3: arraylength
      // 0e4: istore 7
      // 0e6: iload 7
      // 0e8: iload 6
      // 0ea: if_icmple 144
      // 0ed: aload 2
      // 0ee: lload 3
      // 0ef: lconst_0
      // 0f0: lcmp
      // 0f1: iflt 187
      // 0f4: iload 7
      // 0f6: bipush 1
      // 0f7: aload 5
      // 0f9: ifnonnull 184
      // 0fc: isub
      // 0fd: iaload
      // 0fe: lconst_1
      // 0ff: lload 3
      // 100: lcmp
      // 101: ifgt 146
      // 104: aload 5
      // 106: ifnonnull 146
      // 109: goto 116
      // 10c: ldc2_w -5813791677058312063
      // 10f: lload 3
      // 110: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: athrow
      // 116: invokestatic java/lang/Character.isWhitespace (I)Z
      // 119: ifeq 144
      // 11c: goto 129
      // 11f: ldc2_w -5813791677058312063
      // 122: lload 3
      // 123: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: athrow
      // 129: iinc 7 -1
      // 12c: aload 5
      // 12e: ifnull 0e6
      // 131: lconst_1
      // 132: lload 3
      // 133: lcmp
      // 134: ifgt 16c
      // 137: goto 144
      // 13a: ldc2_w -5813791677058312063
      // 13d: lload 3
      // 13e: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: athrow
      // 144: iload 6
      // 146: iload 7
      // 148: if_icmpne 16c
      // 14b: aload 1
      // 14c: aload 1
      // 14d: arraylength
      // 14e: sipush 17285
      // 151: ldc2_w 8054931011895885583
      // 154: lload 3
      // 155: lxor
      // 156: invokedynamic h (IJ)I bsm=a/bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: invokestatic java/lang/Math.min (II)I
      // 15e: invokestatic java/util/Arrays.copyOf ([II)[I
      // 161: areturn
      // 162: ldc2_w -5813791677058312063
      // 165: lload 3
      // 166: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: athrow
      // 16c: aload 2
      // 16d: iload 6
      // 16f: iload 7
      // 171: iload 6
      // 173: sipush 17285
      // 176: ldc2_w 8054931011895885583
      // 179: lload 3
      // 17a: lxor
      // 17b: invokedynamic h (IJ)I bsm=a/bq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: iadd
      // 181: invokestatic java/lang/Math.min (II)I
      // 184: invokestatic java/util/Arrays.copyOfRange ([III)[I
      // 187: areturn
      // try (26 -> 30): 31 java/lang/IllegalArgumentException
      // try (29 -> 39): 40 java/lang/IllegalArgumentException
      // try (35 -> 45): 46 java/lang/IllegalArgumentException
      // try (44 -> 60): 61 java/lang/IllegalArgumentException
      // try (72 -> 81): 82 java/lang/IllegalArgumentException
      // try (79 -> 90): 91 java/lang/IllegalArgumentException
      // try (86 -> 98): 103 java/lang/IllegalArgumentException
      // try (113 -> 130): 131 java/lang/IllegalArgumentException
      // try (122 -> 137): 138 java/lang/IllegalArgumentException
      // try (135 -> 145): 150 java/lang/IllegalArgumentException
      // try (155 -> 168): 168 java/lang/IllegalArgumentException
   }

   private static void A(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/bq.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: new java/util/HashSet
      // 15: dup
      // 16: invokespecial java/util/HashSet.<init> ()V
      // 19: astore 5
      // 1b: ldc2_w 6265301687434660022
      // 1e: lload 2
      // 1f: invokedynamic ¤ (JJ)Ljava/lang/String; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: aload 0
      // 25: bipush 0
      // 26: aaload
      // 27: checkcast java/util/List
      // 2a: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 2f: astore 6
      // 31: astore 4
      // 33: aload 6
      // 35: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 3a: ifeq 8b
      // 3d: aload 6
      // 3f: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 44: checkcast a/aS
      // 47: astore 7
      // 49: aload 7
      // 4b: invokevirtual a/aS.E ()La/fS;
      // 4e: getstatic a/fS.NONE La/fS;
      // 51: if_acmpeq 86
      // 54: aload 5
      // 56: aload 7
      // 58: invokevirtual a/aS.E ()La/fS;
      // 5b: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 60: ifne 86
      // 63: goto 70
      // 66: ldc2_w 6265361735666688291
      // 69: lload 2
      // 6a: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: aload 7
      // 72: getstatic a/fS.NONE La/fS;
      // 75: invokevirtual a/aS.G (La/fS;)La/aS;
      // 78: pop
      // 79: goto 86
      // 7c: ldc2_w 6265361735666688291
      // 7f: lload 2
      // 80: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/bq.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: athrow
      // 86: aload 4
      // 88: ifnull 33
      // 8b: return
      // try (33 -> 42): 43 java/lang/IllegalArgumentException
      // try (37 -> 51): 52 java/lang/IllegalArgumentException
   }

   static {
      long var20 = a ^ 133742160196422L;
      a();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[12];
      int var16 = 0;
      String var15 = "Sº¼Cý0ª\u0013K\u0014\u0012\u007f\bmC\u0001î\t\u008b\u0003V6z\u0016D¬\u0004R4ýîý\u0010f|¾p\u0088\u0099ì+Æò\u000exü;3à\u0018\u0010/LdØÎ\u001dìÝR¬\u0002!Ð\u009e\u008e¾á8GS \u001aÀ\u0010\u008aÈZ\u008fÉÎä\u009c\u0083â\u0083Xy\u009aõ±\u0010\u0085?\u0007\u000b\u0012½(j¥\u0011ÆÊ÷ü&\u0000\u0010æ\\yí\u0005¨\u0015\u00859\\\u0014\u0018\u0096ª*\u0019 w\u0086Û{{åc\u0087éÑú\fqeNw>©g8ïDÉ\u0015\u0011Ðõ:¦À\u001ai\u0010\u0089Bú>\u00adf\u0017+\u0091\u0080i\u0013¸¹\u009cÈ\u0010\u001e\u0002Oö6çãô\u0096sj,\u0019\u0010 Ø\u0010\u0086Øÿ\u009a\u0088½èNqÿ\u0094íV\u001dWH";
      int var17 = "Sº¼Cý0ª\u0013K\u0014\u0012\u007f\bmC\u0001î\t\u008b\u0003V6z\u0016D¬\u0004R4ýîý\u0010f|¾p\u0088\u0099ì+Æò\u000exü;3à\u0018\u0010/LdØÎ\u001dìÝR¬\u0002!Ð\u009e\u008e¾á8GS \u001aÀ\u0010\u008aÈZ\u008fÉÎä\u009c\u0083â\u0083Xy\u009aõ±\u0010\u0085?\u0007\u000b\u0012½(j¥\u0011ÆÊ÷ü&\u0000\u0010æ\\yí\u0005¨\u0015\u00859\\\u0014\u0018\u0096ª*\u0019 w\u0086Û{{åc\u0087éÑú\fqeNw>©g8ïDÉ\u0015\u0011Ðõ:¦À\u001ai\u0010\u0089Bú>\u00adf\u0017+\u0091\u0080i\u0013¸¹\u009cÈ\u0010\u001e\u0002Oö6çãô\u0096sj,\u0019\u0010 Ø\u0010\u0086Øÿ\u009a\u0088½èNqÿ\u0094íV\u001dWH"
         .length();
      char var14 = ' ';
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var15.substring(++var24, var24 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var25.getBytes("ISO-8859-1"));
            String var37 = b(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var37;
                  if ((var24 += var14) >= var17) {
                     c = var18;
                     d = new ConcurrentHashMap();
                     H = b<"g">(30501, 4635837540510650186L ^ var20);
                     x = b<"g">(9509, 4761602760035081544L ^ var20);
                     n = b<"g">(14045, 6583980459295346363L ^ var20);
                     o = b<"g">(31951, 5418160059130332330L ^ var20);
                     D = b<"g">(26880, 2069223858965959012L ^ var20);
                     V = b<"g">(31033, 3565765516832424286L ^ var20);
                     q = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[20];
                     int var3 = 0;
                     String var4 = "okð¾\u001eØ\u0091.(Â}\thG£\u000b\u0012Ð£¹\u0080ó\u0019Á!jx\u0016Y\u0093\u0090`c5íÁ?K\u008d\u0018MÓ{¦Â\u000e\"\u001aX¼ÏºÐFWÓ°\u0084é÷¶ éìñ\u0005øê\u0016¬ÏçÐ|yÇ+v©ëeÛ7Ç\u0090®eê\u0082\u0085WN¡Ë\u008fâF\u0095àC\u001aË¬Æ8\u0014¬.c²\u009fY\u0000Jf´±h(ÿÚý|dIM7ét\u009f!U\u0094;»ãr½w\u00ad\u001ej47";
                     int var5 = "okð¾\u001eØ\u0091.(Â}\thG£\u000b\u0012Ð£¹\u0080ó\u0019Á!jx\u0016Y\u0093\u0090`c5íÁ?K\u008d\u0018MÓ{¦Â\u000e\"\u001aX¼ÏºÐFWÓ°\u0084é÷¶ éìñ\u0005øê\u0016¬ÏçÐ|yÇ+v©ëeÛ7Ç\u0090®eê\u0082\u0085WN¡Ë\u008fâF\u0095àC\u001aË¬Æ8\u0014¬.c²\u009fY\u0000Jf´±h(ÿÚý|dIM7ét\u009f!U\u0094;»ãr½w\u00ad\u001ej47"
                        .length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var41 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var44 = -1;

                        while (true) {
                           long var8 = var41;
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
                           long var46 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var44) {
                              case 0:
                                 var28[var10001] = var46;
                                 if (var2 >= var5) {
                                    k = var6;
                                    p = new ConcurrentHashMap();
                                    j = c<"h">(23476, var20 ^ 3257351331813061074L);
                                    P = c<"h">(5188, 6043173177028525609L ^ var20);
                                    e = c<"h">(5188, 6043173177028525609L ^ var20);
                                    int[] var29 = new int[c<"h">(24957, 4680979826594630418L ^ var20)];
                                    var29[0] = c<"h">(30381, 6807141803264629955L ^ var20);
                                    var29[1] = c<"h">(19581, 1170700880708331034L ^ var20);
                                    var29[2] = c<"h">(17292, 5025048894057736694L ^ var20);
                                    var29[3] = c<"h">(20985, 5710010343869414299L ^ var20);
                                    var29[4] = c<"h">(31847, 3034759366038902283L ^ var20);
                                    var29[5] = c<"h">(5714, 8081364190598118450L ^ var20);
                                    R = N9.N(var29).k();
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var46;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "0Uj\u0099.|\u0084\u0098 \u00adõ7\u008bt~¡";
                                 var5 = "0Uj\u0099.|\u0084\u0098 \u00adõ7\u008bt~¡".length();
                                 var2 = 0;
                           }

                           byte var35 = var2;
                           var2 += 8;
                           var7 = var4.substring(var35, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var41 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var44 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var24);
                  break;
               default:
                  var18[var16++] = var37;
                  if ((var24 += var14) < var17) {
                     var14 = var15.charAt(var24);
                     continue label54;
                  }

                  var15 = "¦\u009e!,«\u0099ß\u0084n\\\u008fàÄN\u0091é\u0018\u000fÙ\u0019\u009a\u009eT\u000fÓ_\b\t¯]!?g*ÇÊ\u009f`\u009b\u00922";
                  var17 = "¦\u009e!,«\u0099ß\u0084n\\\u008fàÄN\u0091é\u0018\u000fÙ\u0019\u009a\u009eT\u000fÓ_\b\t¯]!?g*ÇÊ\u009f`\u009b\u00922".length();
                  var14 = 16;
                  var24 = -1;
            }

            var25 = var15.substring(++var24, var24 + var14);
            var10001 = 0;
         }
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 471;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = d.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])i.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            i.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/bq", var11);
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
      String var13 = b(((Cipher)var4[0]).doFinal(var9));
      var10000 = d.putIfAbsent(var10, var13);
      if (var10000 == null) {
         var10000 = var13;
      }

      return (String)var10000;
   }

   private static String b(int var0, long var1, String var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("b", 0, var4, var5, var7));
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
         throw new RuntimeException("a/bq" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 5080;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = p.get(var14);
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
      long var5 = k[var3];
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
      Object[] var9 = (Object[])q.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            q.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/bq", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = p.putIfAbsent(var14, var17);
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

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = c(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/bq" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (v[var4] != null) {
         return var4;
      }

      Object var5 = t[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 58;
         case 1 -> 56;
         case 2 -> 51;
         case 3 -> 54;
         case 4 -> 63;
         case 5 -> 61;
         case 6 -> 29;
         case 7 -> 6;
         case 8 -> 47;
         case 9 -> 25;
         case 10 -> 37;
         case 11 -> 8;
         case 12 -> 27;
         case 13 -> 40;
         case 14 -> 18;
         case 15 -> 7;
         case 16 -> 9;
         case 17 -> 4;
         case 18 -> 28;
         case 19 -> 20;
         case 20 -> 11;
         case 21 -> 52;
         case 22 -> 43;
         case 23 -> 49;
         case 24 -> 30;
         case 25 -> 31;
         case 26 -> 35;
         case 27 -> 39;
         case 28 -> 45;
         case 29 -> 14;
         case 30 -> 57;
         case 31 -> 22;
         case 32 -> 3;
         case 33 -> 19;
         case 34 -> 60;
         case 35 -> 16;
         case 36 -> 12;
         case 37 -> 38;
         case 38 -> 42;
         case 39 -> 44;
         case 40 -> 10;
         case 41 -> 32;
         case 42 -> 48;
         case 43 -> 36;
         case 44 -> 1;
         case 45 -> 26;
         case 46 -> 2;
         case 47 -> 5;
         case 48 -> 0;
         case 49 -> 41;
         case 50 -> 55;
         case 51 -> 21;
         case 52 -> 46;
         case 53 -> 59;
         case 54 -> 23;
         case 55 -> 62;
         case 56 -> 15;
         case 57 -> 50;
         case 58 -> 13;
         case 59 -> 34;
         case 60 -> 53;
         case 61 -> 33;
         case 62 -> 24;
         default -> 17;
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

      v[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      t[0] = "Qf;]";
      t[1] = "J49[U5A;(\u0014(-R<!]";
      t[2] = "=47\u0019";
      t[3] = "8ix\u001f9;3fiP^;>mi\u001f{\u0016 o{\u0013r9&Mv\u001dr'&aa\u0010";
      t[4] = "jN.\u0014";
      t[5] = boolean.class;
      v[5] = "java/lang/Boolean";
      t[6] = void.class;
      v[6] = "java/lang/Void";
      t[7] = "V\u001dYMH']\u0012H\u0002))V\u0019LX";
      t[8] = "jF\u0013fl0?P\u0014}\f\u0007Q\u0016\u0011!e 6Q\u0014%qN";
      t[9] = "P\u000eS|`,UD]\u0003(MT\u0015@}f?\u0014\u0012XaZq\u0001\u0002Hj6s\u0011D\u0002\u0003";
      t[10] = "A9U5\\9\u0014/R.<?ziWrU)\u001d.RvAGF>O1U+D.\t{<";
      t[11] = "-\r_N)L(GQ1m-)\u0016LO/_i\u0011TS\u0013";
      t[12] = "\u000fQ6lV~_Y*4o*6\u000f##_xMXg.\u0015C\fM*bT8[\t'(o";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = t[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(v[var4], false, bq.class.getClassLoader());
            t[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = d(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = t[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = v[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            t[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  t[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(513826998356601L, 0L);
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = d(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = t[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = v[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = c(var23, var10, var15, var13, var14);
         if (var26 != null) {
            t[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(513826998356601L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = d(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  t[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(513826998356601L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'J' && var8 != 'x' && var8 != 'V' && var8 != 'h') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)t[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'G') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 164) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)t[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'J') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'x') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'V') {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/bq" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
