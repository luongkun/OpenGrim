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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class Pk {
   private final OB Z;
   private int A;
   private dm S;
   private boolean j;
   private boolean F;
   private boolean d;
   private @Nullable String p;
   private float z;
   private float G;
   private float Q;
   private float N;
   private float D;
   private float o;
   private float L;
   private float O;
   private float v;
   private float x;
   private float a;
   private float K;
   private float k;
   private float i;
   private float P;
   private float E;
   private float m;
   private float Y;
   private float n;
   private float R;
   private float q;
   private float H;
   private static String t;
   private static final long b = odd.EU(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap e;
   private static final Map f = new HashMap(13);
   private static final long g;
   private static final Object[] h = new Object[29];
   private static final String[] l = new String[29];

   Pk(OB var1, long var2) {
      var2 = b ^ var2;
      super();
      this.S = b<"Ã">(3734275706903444129L, var2);
      this.j = (boolean)((int)g);
      this.F = (boolean)((int)g);
      this.z = 1.0F;
      this.N = 1.0F;
      this.D = 1.0F;
      this.v = 1.0F;
      this.x = 1.0F;
      this.K = 0.5F;
      this.k = 0.5F;
      this.i = 1.0F;
      this.m = 1.0F;
      this.Y = 1.0F;
      this.n = Float.NaN;
      this.R = Float.NaN;
      this.Z = var1;
   }

   public float u() {
      return this.i;
   }

   public float I() {
      return this.P;
   }

   public float U() {
      return this.E;
   }

   public float r() {
      return this.m;
   }

   public float a() {
      return this.Y;
   }

   public void y(float param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Pk.b J
      // 03: ldc2_w 112004945624388
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 7719298557940706004
      // 0b: lload 2
      // 0c: invokedynamic E (JJ)Ljava/lang/String; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: fload 1
      // 14: aload 4
      // 16: ifnonnull 39
      // 19: fconst_0
      // 1a: fcmpl
      // 1b: iflt 50
      // 1e: goto 2b
      // 21: ldc2_w 7719944623283984546
      // 24: lload 2
      // 25: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: athrow
      // 2b: fload 1
      // 2c: goto 39
      // 2f: ldc2_w 7719944623283984546
      // 32: lload 2
      // 33: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: aload 4
      // 3b: ifnonnull 66
      // 3e: fconst_1
      // 3f: fcmpg
      // 40: ifle 65
      // 43: goto 50
      // 46: ldc2_w 7719944623283984546
      // 49: lload 2
      // 4a: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: new java/lang/IllegalArgumentException
      // 53: dup
      // 54: fload 1
      // 55: pop
      // 56: aconst_null
      // 57: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 5a: athrow
      // 5b: ldc2_w 7719944623283984546
      // 5e: lload 2
      // 5f: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: fload 1
      // 66: aload 0
      // 67: getfield a/Pk.Y F
      // 6a: fcmpl
      // 6b: ifeq 8d
      // 6e: aload 0
      // 6f: fload 1
      // 70: putfield a/Pk.Y F
      // 73: aload 0
      // 74: getfield a/Pk.Z La/OB;
      // 77: ldc2_w 7720047760004271626
      // 7a: lload 2
      // 7b: invokedynamic h (Ljava/lang/Object;JJ)V bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: goto 8d
      // 83: ldc2_w 7719944623283984546
      // 86: lload 2
      // 87: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: athrow
      // 8d: return
      // try (8 -> 14): 15 java/lang/IllegalArgumentException
      // try (11 -> 20): 21 java/lang/IllegalArgumentException
      // try (25 -> 30): 31 java/lang/IllegalArgumentException
      // try (27 -> 42): 42 java/lang/IllegalArgumentException
      // try (47 -> 59): 60 java/lang/IllegalArgumentException
   }

   public float o() {
      return this.n;
   }

   public float M() {
      return this.R;
   }

   public void d(float param1, float param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Pk.b J
      // 03: ldc2_w 20829397633990
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -7088100611436422058
      // 0b: lload 3
      // 0c: invokedynamic E (JJ)Ljava/lang/String; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: fload 1
      // 14: aload 5
      // 16: ifnonnull 3e
      // 19: invokestatic java/lang/Float.isNaN (F)Z
      // 1c: fload 2
      // 1d: invokestatic java/lang/Float.isNaN (F)Z
      // 20: if_icmpne 7c
      // 23: goto 30
      // 26: ldc2_w -7088463967019815392
      // 29: lload 3
      // 2a: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: fload 1
      // 31: goto 3e
      // 34: ldc2_w -7088463967019815392
      // 37: lload 3
      // 38: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: aload 5
      // 40: ifnonnull 64
      // 43: invokestatic java/lang/Float.isInfinite (F)Z
      // 46: ifne 7c
      // 49: goto 56
      // 4c: ldc2_w -7088463967019815392
      // 4f: lload 3
      // 50: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: fload 2
      // 57: goto 64
      // 5a: ldc2_w -7088463967019815392
      // 5d: lload 3
      // 5e: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: aload 5
      // 66: ifnonnull 94
      // 69: invokestatic java/lang/Float.isInfinite (F)Z
      // 6c: ifeq 93
      // 6f: goto 7c
      // 72: ldc2_w -7088463967019815392
      // 75: lload 3
      // 76: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: athrow
      // 7c: new java/lang/IllegalArgumentException
      // 7f: dup
      // 80: fload 1
      // 81: fload 2
      // 82: pop
      // 83: pop
      // 84: aconst_null
      // 85: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 88: athrow
      // 89: ldc2_w -7088463967019815392
      // 8c: lload 3
      // 8d: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: athrow
      // 93: fload 1
      // 94: aload 0
      // 95: aload 5
      // 97: ifnonnull bf
      // 9a: getfield a/Pk.n F
      // 9d: invokestatic java/lang/Float.compare (FF)I
      // a0: ifne c8
      // a3: goto b0
      // a6: ldc2_w -7088463967019815392
      // a9: lload 3
      // aa: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af: athrow
      // b0: fload 2
      // b1: aload 0
      // b2: goto bf
      // b5: ldc2_w -7088463967019815392
      // b8: lload 3
      // b9: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: athrow
      // bf: getfield a/Pk.R F
      // c2: invokestatic java/lang/Float.compare (FF)I
      // c5: ifeq ec
      // c8: aload 0
      // c9: fload 1
      // ca: putfield a/Pk.n F
      // cd: aload 0
      // ce: fload 2
      // cf: putfield a/Pk.R F
      // d2: aload 0
      // d3: getfield a/Pk.Z La/OB;
      // d6: ldc2_w -7088268174298367864
      // d9: lload 3
      // da: invokedynamic h (Ljava/lang/Object;JJ)V bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // df: goto ec
      // e2: ldc2_w -7088463967019815392
      // e5: lload 3
      // e6: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // eb: athrow
      // ec: return
      // try (8 -> 15): 16 java/lang/IllegalArgumentException
      // try (11 -> 21): 22 java/lang/IllegalArgumentException
      // try (26 -> 30): 31 java/lang/IllegalArgumentException
      // try (28 -> 36): 37 java/lang/IllegalArgumentException
      // try (41 -> 45): 46 java/lang/IllegalArgumentException
      // try (43 -> 59): 59 java/lang/IllegalArgumentException
      // try (64 -> 70): 71 java/lang/IllegalArgumentException
      // try (67 -> 77): 78 java/lang/IllegalArgumentException
      // try (82 -> 96): 97 java/lang/IllegalArgumentException
   }

   public void x(float param1, float param2, float param3, float param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Pk.b J
      // 003: ldc2_w 105045260494642
      // 006: lxor
      // 007: lstore 5
      // 009: lload 5
      // 00b: dup2
      // 00c: ldc2_w 130155386014571
      // 00f: lxor
      // 010: lstore 7
      // 012: pop2
      // 013: ldc2_w -5668255720782597982
      // 016: lload 5
      // 018: invokedynamic E (JJ)Ljava/lang/String; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: astore 9
      // 01f: fload 1
      // 020: aload 9
      // 022: ifnonnull 047
      // 025: fconst_0
      // 026: fcmpl
      // 027: iflt 05f
      // 02a: goto 038
      // 02d: ldc2_w -5668630137502465324
      // 030: lload 5
      // 032: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: athrow
      // 038: fload 1
      // 039: goto 047
      // 03c: ldc2_w -5668630137502465324
      // 03f: lload 5
      // 041: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: athrow
      // 047: fconst_1
      // 048: aload 9
      // 04a: ifnonnull 078
      // 04d: fcmpg
      // 04e: ifle 075
      // 051: goto 05f
      // 054: ldc2_w -5668630137502465324
      // 057: lload 5
      // 059: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: athrow
      // 05f: new java/lang/IllegalArgumentException
      // 062: dup
      // 063: fload 1
      // 064: pop
      // 065: aconst_null
      // 066: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 069: athrow
      // 06a: ldc2_w -5668630137502465324
      // 06d: lload 5
      // 06f: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: athrow
      // 075: fload 4
      // 077: fconst_0
      // 078: aload 9
      // 07a: ifnonnull 0b4
      // 07d: fcmpl
      // 07e: iflt 0b8
      // 081: goto 08f
      // 084: ldc2_w -5668630137502465324
      // 087: lload 5
      // 089: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: fload 4
      // 091: aload 9
      // 093: ifnonnull 14f
      // 096: goto 0a4
      // 099: ldc2_w -5668630137502465324
      // 09c: lload 5
      // 09e: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: athrow
      // 0a4: ldc Infinity
      // 0a6: goto 0b4
      // 0a9: ldc2_w -5668630137502465324
      // 0ac: lload 5
      // 0ae: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: athrow
      // 0b4: fcmpg
      // 0b5: iflt 0cf
      // 0b8: new java/lang/IllegalArgumentException
      // 0bb: dup
      // 0bc: fload 4
      // 0be: pop
      // 0bf: aconst_null
      // 0c0: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 0c3: athrow
      // 0c4: ldc2_w -5668630137502465324
      // 0c7: lload 5
      // 0c9: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: athrow
      // 0cf: fload 2
      // 0d0: sipush 9024
      // 0d3: ldc2_w 5763562540661306475
      // 0d6: lload 5
      // 0d8: lxor
      // 0d9: invokedynamic b (IJ)Ljava/lang/String; bsm=a/Pk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: lload 7
      // 0e0: bipush 3
      // 0e1: anewarray 4
      // 0e4: dup_x2
      // 0e5: dup_x2
      // 0e6: pop
      // 0e7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ea: bipush 2
      // 0eb: swap
      // 0ec: aastore
      // 0ed: dup_x1
      // 0ee: swap
      // 0ef: bipush 1
      // 0f0: swap
      // 0f1: aastore
      // 0f2: dup_x1
      // 0f3: swap
      // 0f4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0f7: bipush 0
      // 0f8: swap
      // 0f9: aastore
      // 0fa: ldc2_w -5668081437329166037
      // 0fd: lload 5
      // 0ff: invokedynamic E (Ljava/lang/Object;JJ)F bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: pop
      // 105: aload 9
      // 107: ifnonnull 1e6
      // 10a: fload 3
      // 10b: sipush 9024
      // 10e: ldc2_w 5763562540661306475
      // 111: lload 5
      // 113: lxor
      // 114: invokedynamic b (IJ)Ljava/lang/String; bsm=a/Pk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: lload 7
      // 11b: bipush 3
      // 11c: anewarray 4
      // 11f: dup_x2
      // 120: dup_x2
      // 121: pop
      // 122: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 125: bipush 2
      // 126: swap
      // 127: aastore
      // 128: dup_x1
      // 129: swap
      // 12a: bipush 1
      // 12b: swap
      // 12c: aastore
      // 12d: dup_x1
      // 12e: swap
      // 12f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 132: bipush 0
      // 133: swap
      // 134: aastore
      // 135: ldc2_w -5668081437329166037
      // 138: lload 5
      // 13a: invokedynamic E (Ljava/lang/Object;JJ)F bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: pop
      // 140: fload 1
      // 141: goto 14f
      // 144: ldc2_w -5668630137502465324
      // 147: lload 5
      // 149: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: athrow
      // 14f: aload 0
      // 150: getfield a/Pk.i F
      // 153: fcmpl
      // 154: ifne 1c3
      // 157: fload 2
      // 158: aload 0
      // 159: aload 9
      // 15b: ifnonnull 1a4
      // 15e: goto 16c
      // 161: ldc2_w -5668630137502465324
      // 164: lload 5
      // 166: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: athrow
      // 16c: getfield a/Pk.P F
      // 16f: fcmpl
      // 170: ifne 1c3
      // 173: goto 181
      // 176: ldc2_w -5668630137502465324
      // 179: lload 5
      // 17b: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: athrow
      // 181: fload 3
      // 182: aload 9
      // 184: ifnonnull 1bb
      // 187: goto 195
      // 18a: ldc2_w -5668630137502465324
      // 18d: lload 5
      // 18f: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: athrow
      // 195: aload 0
      // 196: goto 1a4
      // 199: ldc2_w -5668630137502465324
      // 19c: lload 5
      // 19e: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: athrow
      // 1a4: getfield a/Pk.E F
      // 1a7: fcmpl
      // 1a8: ifne 1c3
      // 1ab: fload 4
      // 1ad: goto 1bb
      // 1b0: ldc2_w -5668630137502465324
      // 1b3: lload 5
      // 1b5: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: athrow
      // 1bb: aload 0
      // 1bc: getfield a/Pk.m F
      // 1bf: fcmpl
      // 1c0: ifeq 1f4
      // 1c3: aload 0
      // 1c4: fload 1
      // 1c5: putfield a/Pk.i F
      // 1c8: aload 0
      // 1c9: fload 2
      // 1ca: putfield a/Pk.P F
      // 1cd: aload 0
      // 1ce: fload 3
      // 1cf: putfield a/Pk.E F
      // 1d2: aload 0
      // 1d3: fload 4
      // 1d5: putfield a/Pk.m F
      // 1d8: goto 1e6
      // 1db: ldc2_w -5668630137502465324
      // 1de: lload 5
      // 1e0: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: athrow
      // 1e6: aload 0
      // 1e7: getfield a/Pk.Z La/OB;
      // 1ea: ldc2_w -5668584016055757700
      // 1ed: lload 5
      // 1ef: invokedynamic h (Ljava/lang/Object;JJ)V bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: return
      // try (14 -> 20): 21 java/lang/IllegalArgumentException
      // try (17 -> 26): 27 java/lang/IllegalArgumentException
      // try (31 -> 36): 37 java/lang/IllegalArgumentException
      // try (34 -> 48): 48 java/lang/IllegalArgumentException
      // try (54 -> 58): 59 java/lang/IllegalArgumentException
      // try (56 -> 66): 67 java/lang/IllegalArgumentException
      // try (63 -> 72): 73 java/lang/IllegalArgumentException
      // try (77 -> 86): 86 java/lang/IllegalArgumentException
      // try (90 -> 155): 156 java/lang/IllegalArgumentException
      // try (160 -> 168): 169 java/lang/IllegalArgumentException
      // try (164 -> 176): 177 java/lang/IllegalArgumentException
      // try (173 -> 184): 185 java/lang/IllegalArgumentException
      // try (181 -> 190): 191 java/lang/IllegalArgumentException
      // try (195 -> 199): 200 java/lang/IllegalArgumentException
      // try (204 -> 220): 221 java/lang/IllegalArgumentException
   }

   public float E() {
      return this.q;
   }

   public float n() {
      return this.H;
   }

   public void N(float param1, float param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Pk.b J
      // 03: ldc2_w 130841654745932
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 104548542265109
      // 0d: lxor
      // 0e: lstore 5
      // 10: pop2
      // 11: ldc2_w 948119880632683740
      // 14: lload 3
      // 15: invokedynamic E (JJ)Ljava/lang/String; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: astore 7
      // 1c: aload 7
      // 1e: fload 1
      // 1f: sipush 32651
      // 22: ldc2_w 3363545750097401048
      // 25: lload 3
      // 26: lxor
      // 27: invokedynamic b (IJ)Ljava/lang/String; bsm=a/Pk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: lload 5
      // 2e: bipush 3
      // 2f: anewarray 4
      // 32: dup_x2
      // 33: dup_x2
      // 34: pop
      // 35: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 38: bipush 2
      // 39: swap
      // 3a: aastore
      // 3b: dup_x1
      // 3c: swap
      // 3d: bipush 1
      // 3e: swap
      // 3f: aastore
      // 40: dup_x1
      // 41: swap
      // 42: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 45: bipush 0
      // 46: swap
      // 47: aastore
      // 48: ldc2_w 948223778166918485
      // 4b: lload 3
      // 4c: invokedynamic E (Ljava/lang/Object;JJ)F bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: pop
      // 52: ifnonnull cc
      // 55: fload 2
      // 56: sipush 32651
      // 59: ldc2_w 3363545750097401048
      // 5c: lload 3
      // 5d: lxor
      // 5e: invokedynamic b (IJ)Ljava/lang/String; bsm=a/Pk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: lload 5
      // 65: bipush 3
      // 66: anewarray 4
      // 69: dup_x2
      // 6a: dup_x2
      // 6b: pop
      // 6c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6f: bipush 2
      // 70: swap
      // 71: aastore
      // 72: dup_x1
      // 73: swap
      // 74: bipush 1
      // 75: swap
      // 76: aastore
      // 77: dup_x1
      // 78: swap
      // 79: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 7c: bipush 0
      // 7d: swap
      // 7e: aastore
      // 7f: ldc2_w 948223778166918485
      // 82: lload 3
      // 83: invokedynamic E (Ljava/lang/Object;JJ)F bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: pop
      // 89: fload 1
      // 8a: aload 0
      // 8b: getfield a/Pk.q F
      // 8e: fcmpl
      // 8f: ifne b5
      // 92: goto 9f
      // 95: ldc2_w 948803330969321130
      // 98: lload 3
      // 99: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e: athrow
      // 9f: fload 2
      // a0: aload 0
      // a1: getfield a/Pk.H F
      // a4: fcmpl
      // a5: ifeq d9
      // a8: goto b5
      // ab: ldc2_w 948803330969321130
      // ae: lload 3
      // af: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4: athrow
      // b5: aload 0
      // b6: fload 1
      // b7: putfield a/Pk.q F
      // ba: aload 0
      // bb: fload 2
      // bc: putfield a/Pk.H F
      // bf: goto cc
      // c2: ldc2_w 948803330969321130
      // c5: lload 3
      // c6: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cb: athrow
      // cc: aload 0
      // cd: getfield a/Pk.Z La/OB;
      // d0: ldc2_w 948867165400836098
      // d3: lload 3
      // d4: invokedynamic h (Ljava/lang/Object;JJ)V bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d9: return
      // try (14 -> 83): 84 java/lang/IllegalArgumentException
      // try (47 -> 93): 94 java/lang/IllegalArgumentException
      // try (88 -> 104): 105 java/lang/IllegalArgumentException
   }

   public int O() {
      return this.A;
   }

   public void z(int var1) {
      long var2 = b ^ 9916504657015L;

      try {
         if (var1 != this.A) {
            this.A = var1;
            b<"h">(this.Z, -7345207230337843667L, var2);
         }
      } catch (IllegalArgumentException var4) {
         throw b<"E">(var4, -7344899982777603695L, var2);
      }
   }

   public dm Z() {
      return this.S;
   }

   public void z(dm param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Pk.b J
      // 03: ldc2_w 53663919685148
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -1695569854257682036
      // 0b: lload 2
      // 0c: invokedynamic E (JJ)Ljava/lang/String; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 1
      // 14: aload 4
      // 16: ifnonnull 86
      // 19: aconst_null
      // 1a: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 1d: pop
      // 1e: aload 1
      // 1f: ldc2_w -1694816961150951159
      // 22: lload 2
      // 23: invokedynamic Ã (JJ)La/dm; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: if_acmpne 85
      // 2b: goto 38
      // 2e: ldc2_w -1694877747397600262
      // 31: lload 2
      // 32: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: aload 0
      // 39: getfield a/Pk.Z La/OB;
      // 3c: ldc2_w -1695228594272691810
      // 3f: lload 2
      // 40: invokedynamic h (Ljava/lang/Object;JJ)Z bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: aload 4
      // 47: ifnonnull 8f
      // 4a: goto 57
      // 4d: ldc2_w -1694877747397600262
      // 50: lload 2
      // 51: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: ifeq 85
      // 5a: goto 67
      // 5d: ldc2_w -1694877747397600262
      // 60: lload 2
      // 61: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: new java/lang/IllegalArgumentException
      // 6a: dup
      // 6b: aload 0
      // 6c: getfield a/Pk.Z La/OB;
      // 6f: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 72: invokevirtual java/lang/Class.getSimpleName ()Ljava/lang/String;
      // 75: pop
      // 76: aconst_null
      // 77: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 7a: athrow
      // 7b: ldc2_w -1694877747397600262
      // 7e: lload 2
      // 7f: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: athrow
      // 85: aload 1
      // 86: aload 0
      // 87: getfield a/Pk.S La/dm;
      // 8a: invokeinterface a/dm.equals (Ljava/lang/Object;)Z 2
      // 8f: ifne b1
      // 92: aload 0
      // 93: aload 1
      // 94: putfield a/Pk.S La/dm;
      // 97: aload 0
      // 98: getfield a/Pk.Z La/OB;
      // 9b: ldc2_w -1694570367781794746
      // 9e: lload 2
      // 9f: invokedynamic h (Ljava/lang/Object;JJ)V bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: goto b1
      // a7: ldc2_w -1694877747397600262
      // aa: lload 2
      // ab: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0: athrow
      // b1: return
      // try (8 -> 19): 20 java/lang/IllegalArgumentException
      // try (11 -> 31): 32 java/lang/IllegalArgumentException
      // try (24 -> 37): 38 java/lang/IllegalArgumentException
      // try (36 -> 52): 52 java/lang/IllegalArgumentException
      // try (60 -> 69): 70 java/lang/IllegalArgumentException
   }

   public boolean G() {
      return this.j;
   }

   public void b(boolean var1) {
      long var2 = b ^ 90532427473118L;

      try {
         if (var1 != this.j) {
            this.j = var1;
            b<"h">(this.Z, 8555097264786641540L, var2);
         }
      } catch (IllegalArgumentException var4) {
         throw b<"E">(var4, 8554859290795853112L, var2);
      }
   }

   public boolean s() {
      return this.F;
   }

   public void u(boolean var1) {
      long var2 = b ^ 94589423883556L;

      try {
         if (var1 != this.F) {
            this.F = var1;
            b<"h">(this.Z, -4376430167150909570L, var2);
         }
      } catch (IllegalArgumentException var4) {
         throw b<"E">(var4, -4376668281801871166L, var2);
      }
   }

   public boolean K() {
      return this.d;
   }

   public void p(boolean var1) {
      long var2 = b ^ 2634783783704L;

      try {
         if (var1 != this.d) {
            this.d = var1;
            b<"h">(this.Z, -5944857536326678206L, var2);
         }
      } catch (IllegalArgumentException var4) {
         throw b<"E">(var4, -5945130836299768066L, var2);
      }
   }

   public @Nullable String W() {
      return this.p;
   }

   public void f(@Nullable String var1) {
      this.p = var1;
   }

   public float R() {
      return this.z;
   }

   public void j(float param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Pk.b J
      // 03: ldc2_w 61927791921117
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 5888782721253675085
      // 0b: lload 2
      // 0c: invokedynamic E (JJ)Ljava/lang/String; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: fload 1
      // 14: fconst_0
      // 15: aload 4
      // 17: ifnonnull 3a
      // 1a: fcmpl
      // 1b: iflt 50
      // 1e: goto 2b
      // 21: ldc2_w 5889473797306868283
      // 24: lload 2
      // 25: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: athrow
      // 2b: fload 1
      // 2c: fconst_1
      // 2d: goto 3a
      // 30: ldc2_w 5889473797306868283
      // 33: lload 2
      // 34: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aload 4
      // 3c: ifnonnull 6a
      // 3f: fcmpg
      // 40: ifle 65
      // 43: goto 50
      // 46: ldc2_w 5889473797306868283
      // 49: lload 2
      // 4a: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: new java/lang/IllegalArgumentException
      // 53: dup
      // 54: fload 1
      // 55: pop
      // 56: aconst_null
      // 57: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 5a: athrow
      // 5b: ldc2_w 5889473797306868283
      // 5e: lload 2
      // 5f: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: fload 1
      // 66: aload 0
      // 67: getfield a/Pk.z F
      // 6a: fcmpl
      // 6b: ifeq 8d
      // 6e: aload 0
      // 6f: fload 1
      // 70: putfield a/Pk.z F
      // 73: aload 0
      // 74: getfield a/Pk.Z La/OB;
      // 77: ldc2_w 5889093154160768147
      // 7a: lload 2
      // 7b: invokedynamic h (Ljava/lang/Object;JJ)V bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: goto 8d
      // 83: ldc2_w 5889473797306868283
      // 86: lload 2
      // 87: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: athrow
      // 8d: return
      // try (8 -> 14): 15 java/lang/IllegalArgumentException
      // try (12 -> 21): 22 java/lang/IllegalArgumentException
      // try (26 -> 30): 31 java/lang/IllegalArgumentException
      // try (28 -> 42): 42 java/lang/IllegalArgumentException
      // try (49 -> 59): 60 java/lang/IllegalArgumentException
   }

   public float y() {
      return this.G;
   }

   public float k() {
      return this.L;
   }

   public void q(float var1) {
      long var2 = b ^ 48301692835566L;
      long var4 = var2 ^ 28476859700066L;
      Object[] var10005 = new Object[]{null, null, var1};
      var10005[1] = var1;
      var10005[0] = var4;
      b<"h">(this, var10005, 38627312758826955L, var2);
   }

   void B(Object[] param1) {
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
      // 004: checkcast java/lang/Float
      // 007: invokevirtual java/lang/Float.floatValue ()F
      // 00a: fstore 2
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 4
      // 016: dup
      // 017: bipush 1
      // 018: aaload
      // 019: checkcast java/lang/Float
      // 01c: invokevirtual java/lang/Float.floatValue ()F
      // 01f: fstore 3
      // 020: pop
      // 021: getstatic a/Pk.b J
      // 024: lload 4
      // 026: lxor
      // 027: lstore 4
      // 029: lload 4
      // 02b: dup2
      // 02c: ldc2_w 93445128273847
      // 02f: lxor
      // 030: lstore 6
      // 032: pop2
      // 033: ldc2_w 399252364077089918
      // 036: lload 4
      // 038: invokedynamic E (JJ)Ljava/lang/String; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: astore 8
      // 03f: aload 8
      // 041: fload 2
      // 042: sipush 12254
      // 045: ldc2_w 3491686000234187822
      // 048: lload 4
      // 04a: lxor
      // 04b: invokedynamic b (IJ)Ljava/lang/String; bsm=a/Pk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: lload 6
      // 052: bipush 3
      // 053: anewarray 4
      // 056: dup_x2
      // 057: dup_x2
      // 058: pop
      // 059: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 05c: bipush 2
      // 05d: swap
      // 05e: aastore
      // 05f: dup_x1
      // 060: swap
      // 061: bipush 1
      // 062: swap
      // 063: aastore
      // 064: dup_x1
      // 065: swap
      // 066: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 069: bipush 0
      // 06a: swap
      // 06b: aastore
      // 06c: ldc2_w 399359572762150391
      // 06f: lload 4
      // 071: invokedynamic E (Ljava/lang/Object;JJ)F bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: pop
      // 077: ifnonnull 0f4
      // 07a: fload 3
      // 07b: sipush 12254
      // 07e: ldc2_w 3491686000234187822
      // 081: lload 4
      // 083: lxor
      // 084: invokedynamic b (IJ)Ljava/lang/String; bsm=a/Pk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: lload 6
      // 08b: bipush 3
      // 08c: anewarray 4
      // 08f: dup_x2
      // 090: dup_x2
      // 091: pop
      // 092: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 095: bipush 2
      // 096: swap
      // 097: aastore
      // 098: dup_x1
      // 099: swap
      // 09a: bipush 1
      // 09b: swap
      // 09c: aastore
      // 09d: dup_x1
      // 09e: swap
      // 09f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0a2: bipush 0
      // 0a3: swap
      // 0a4: aastore
      // 0a5: ldc2_w 399359572762150391
      // 0a8: lload 4
      // 0aa: invokedynamic E (Ljava/lang/Object;JJ)F bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: aload 0
      // 0b0: getfield a/Pk.G F
      // 0b3: fcmpl
      // 0b4: ifne 0dc
      // 0b7: goto 0c5
      // 0ba: ldc2_w 398806545677563400
      // 0bd: lload 4
      // 0bf: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: athrow
      // 0c5: fload 2
      // 0c6: aload 0
      // 0c7: getfield a/Pk.L F
      // 0ca: fcmpl
      // 0cb: ifeq 102
      // 0ce: goto 0dc
      // 0d1: ldc2_w 398806545677563400
      // 0d4: lload 4
      // 0d6: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: athrow
      // 0dc: aload 0
      // 0dd: fload 3
      // 0de: putfield a/Pk.G F
      // 0e1: aload 0
      // 0e2: fload 2
      // 0e3: putfield a/Pk.L F
      // 0e6: goto 0f4
      // 0e9: ldc2_w 398806545677563400
      // 0ec: lload 4
      // 0ee: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: athrow
      // 0f4: aload 0
      // 0f5: getfield a/Pk.Z La/OB;
      // 0f8: ldc2_w 398856923168612512
      // 0fb: lload 4
      // 0fd: invokedynamic h (Ljava/lang/Object;JJ)V bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: return
      // try (34 -> 101): 102 java/lang/IllegalArgumentException
      // try (67 -> 111): 112 java/lang/IllegalArgumentException
      // try (106 -> 122): 123 java/lang/IllegalArgumentException
   }

   public float T() {
      return this.Q;
   }

   public float d() {
      return this.O;
   }

   public void t(float var1) {
      long var2 = b ^ 140530938665682L;
      long var4 = var2 ^ 65910163394880L;
      Object[] var10005 = new Object[]{null, null, var1};
      var10005[1] = var1;
      var10005[0] = var4;
      b<"h">(this, var10005, -8307430709420381062L, var2);
   }

   void b(Object[] param1) {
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
      // 0e: checkcast java/lang/Float
      // 11: invokevirtual java/lang/Float.floatValue ()F
      // 14: fstore 4
      // 16: dup
      // 17: bipush 2
      // 18: aaload
      // 19: checkcast java/lang/Float
      // 1c: invokevirtual java/lang/Float.floatValue ()F
      // 1f: fstore 5
      // 21: pop
      // 22: getstatic a/Pk.b J
      // 25: lload 2
      // 26: lxor
      // 27: lstore 2
      // 28: lload 2
      // 29: dup2
      // 2a: ldc2_w 38254078701993
      // 2d: lxor
      // 2e: lstore 6
      // 30: pop2
      // 31: ldc2_w -8389049562569618848
      // 34: lload 2
      // 35: invokedynamic E (JJ)Ljava/lang/String; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: astore 8
      // 3c: aload 8
      // 3e: fload 5
      // 40: sipush 12254
      // 43: ldc2_w 3491560594253890096
      // 46: lload 2
      // 47: lxor
      // 48: invokedynamic b (IJ)Ljava/lang/String; bsm=a/Pk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: lload 6
      // 4f: bipush 3
      // 50: anewarray 4
      // 53: dup_x2
      // 54: dup_x2
      // 55: pop
      // 56: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 59: bipush 2
      // 5a: swap
      // 5b: aastore
      // 5c: dup_x1
      // 5d: swap
      // 5e: bipush 1
      // 5f: swap
      // 60: aastore
      // 61: dup_x1
      // 62: swap
      // 63: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 66: bipush 0
      // 67: swap
      // 68: aastore
      // 69: ldc2_w -8388876400101471255
      // 6c: lload 2
      // 6d: invokedynamic E (Ljava/lang/Object;JJ)F bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: pop
      // 73: ifnonnull ef
      // 76: fload 4
      // 78: sipush 12254
      // 7b: ldc2_w 3491560594253890096
      // 7e: lload 2
      // 7f: lxor
      // 80: invokedynamic b (IJ)Ljava/lang/String; bsm=a/Pk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: lload 6
      // 87: bipush 3
      // 88: anewarray 4
      // 8b: dup_x2
      // 8c: dup_x2
      // 8d: pop
      // 8e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 91: bipush 2
      // 92: swap
      // 93: aastore
      // 94: dup_x1
      // 95: swap
      // 96: bipush 1
      // 97: swap
      // 98: aastore
      // 99: dup_x1
      // 9a: swap
      // 9b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 9e: bipush 0
      // 9f: swap
      // a0: aastore
      // a1: ldc2_w -8388876400101471255
      // a4: lload 2
      // a5: invokedynamic E (Ljava/lang/Object;JJ)F bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: aload 0
      // ab: getfield a/Pk.Q F
      // ae: fcmpl
      // af: ifne d6
      // b2: goto bf
      // b5: ldc2_w -8388325636462168042
      // b8: lload 2
      // b9: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: athrow
      // bf: fload 5
      // c1: aload 0
      // c2: getfield a/Pk.O F
      // c5: fcmpl
      // c6: ifeq fc
      // c9: goto d6
      // cc: ldc2_w -8388325636462168042
      // cf: lload 2
      // d0: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d5: athrow
      // d6: aload 0
      // d7: fload 4
      // d9: putfield a/Pk.Q F
      // dc: aload 0
      // dd: fload 5
      // df: putfield a/Pk.O F
      // e2: goto ef
      // e5: ldc2_w -8388325636462168042
      // e8: lload 2
      // e9: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ee: athrow
      // ef: aload 0
      // f0: getfield a/Pk.Z La/OB;
      // f3: ldc2_w -8388112135309021506
      // f6: lload 2
      // f7: invokedynamic h (Ljava/lang/Object;JJ)V bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // fc: return
      // try (34 -> 101): 102 java/lang/IllegalArgumentException
      // try (67 -> 111): 112 java/lang/IllegalArgumentException
      // try (106 -> 122): 123 java/lang/IllegalArgumentException
   }

   public float B() {
      return this.N;
   }

   public float S() {
      return this.v;
   }

   public void u(float var1) {
      long var2 = b ^ 5889694137651L;
      long var4 = var2 ^ 39792559774722L;
      Object[] var10005 = new Object[]{null, null, var1};
      var10005[1] = var1;
      var10005[0] = var4;
      b<"h">(this, var10005, 3122432425991263589L, var2);
   }

   void A(Object[] param1) {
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
      // 00a: lstore 4
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast java/lang/Float
      // 012: invokevirtual java/lang/Float.floatValue ()F
      // 015: fstore 2
      // 016: dup
      // 017: bipush 2
      // 018: aaload
      // 019: checkcast java/lang/Float
      // 01c: invokevirtual java/lang/Float.floatValue ()F
      // 01f: fstore 3
      // 020: pop
      // 021: getstatic a/Pk.b J
      // 024: lload 4
      // 026: lxor
      // 027: lstore 4
      // 029: lload 4
      // 02b: dup2
      // 02c: ldc2_w 78748624591626
      // 02f: lxor
      // 030: lstore 6
      // 032: pop2
      // 033: ldc2_w -6829851173933391677
      // 036: lload 4
      // 038: invokedynamic E (JJ)Ljava/lang/String; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: astore 8
      // 03f: aload 8
      // 041: fload 3
      // 042: sipush 21521
      // 045: ldc2_w 4781122104134079322
      // 048: lload 4
      // 04a: lxor
      // 04b: invokedynamic b (IJ)Ljava/lang/String; bsm=a/Pk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: lload 6
      // 052: bipush 3
      // 053: anewarray 4
      // 056: dup_x2
      // 057: dup_x2
      // 058: pop
      // 059: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 05c: bipush 2
      // 05d: swap
      // 05e: aastore
      // 05f: dup_x1
      // 060: swap
      // 061: bipush 1
      // 062: swap
      // 063: aastore
      // 064: dup_x1
      // 065: swap
      // 066: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 069: bipush 0
      // 06a: swap
      // 06b: aastore
      // 06c: ldc2_w -6829748376183676598
      // 06f: lload 4
      // 071: invokedynamic E (Ljava/lang/Object;JJ)F bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: pop
      // 077: ifnonnull 0f4
      // 07a: fload 2
      // 07b: sipush 21521
      // 07e: ldc2_w 4781122104134079322
      // 081: lload 4
      // 083: lxor
      // 084: invokedynamic b (IJ)Ljava/lang/String; bsm=a/Pk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: lload 6
      // 08b: bipush 3
      // 08c: anewarray 4
      // 08f: dup_x2
      // 090: dup_x2
      // 091: pop
      // 092: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 095: bipush 2
      // 096: swap
      // 097: aastore
      // 098: dup_x1
      // 099: swap
      // 09a: bipush 1
      // 09b: swap
      // 09c: aastore
      // 09d: dup_x1
      // 09e: swap
      // 09f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0a2: bipush 0
      // 0a3: swap
      // 0a4: aastore
      // 0a5: ldc2_w -6829748376183676598
      // 0a8: lload 4
      // 0aa: invokedynamic E (Ljava/lang/Object;JJ)F bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: aload 0
      // 0b0: getfield a/Pk.N F
      // 0b3: fcmpl
      // 0b4: ifne 0dc
      // 0b7: goto 0c5
      // 0ba: ldc2_w -6830329976075545931
      // 0bd: lload 4
      // 0bf: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: athrow
      // 0c5: fload 3
      // 0c6: aload 0
      // 0c7: getfield a/Pk.v F
      // 0ca: fcmpl
      // 0cb: ifeq 102
      // 0ce: goto 0dc
      // 0d1: ldc2_w -6830329976075545931
      // 0d4: lload 4
      // 0d6: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: athrow
      // 0dc: aload 0
      // 0dd: fload 2
      // 0de: putfield a/Pk.N F
      // 0e1: aload 0
      // 0e2: fload 3
      // 0e3: putfield a/Pk.v F
      // 0e6: goto 0f4
      // 0e9: ldc2_w -6830329976075545931
      // 0ec: lload 4
      // 0ee: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: athrow
      // 0f4: aload 0
      // 0f5: getfield a/Pk.Z La/OB;
      // 0f8: ldc2_w -6830811499816221667
      // 0fb: lload 4
      // 0fd: invokedynamic h (Ljava/lang/Object;JJ)V bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: return
      // try (34 -> 101): 102 java/lang/IllegalArgumentException
      // try (67 -> 111): 112 java/lang/IllegalArgumentException
      // try (106 -> 122): 123 java/lang/IllegalArgumentException
   }

   public float Q() {
      return this.D;
   }

   public float p() {
      return this.x;
   }

   public void G(float var1) {
      long var2 = b ^ 108688556668349L;
      long var4 = var2 ^ 286530377532L;
      Object[] var10005 = new Object[]{null, null, var4};
      var10005[1] = var1;
      var10005[0] = var1;
      b<"h">(this, var10005, -2028003374500510746L, var2);
   }

   void U(Object[] param1) {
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
      // 04: checkcast java/lang/Float
      // 07: invokevirtual java/lang/Float.floatValue ()F
      // 0a: fstore 5
      // 0c: dup
      // 0d: bipush 1
      // 0e: aaload
      // 0f: checkcast java/lang/Float
      // 12: invokevirtual java/lang/Float.floatValue ()F
      // 15: fstore 4
      // 17: dup
      // 18: bipush 2
      // 19: aaload
      // 1a: checkcast java/lang/Long
      // 1d: invokevirtual java/lang/Long.longValue ()J
      // 20: lstore 2
      // 21: pop
      // 22: getstatic a/Pk.b J
      // 25: lload 2
      // 26: lxor
      // 27: lstore 2
      // 28: lload 2
      // 29: dup2
      // 2a: ldc2_w 4862033860794
      // 2d: lxor
      // 2e: lstore 6
      // 30: pop2
      // 31: ldc2_w 2488024904967709555
      // 34: lload 2
      // 35: invokedynamic E (JJ)Ljava/lang/String; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: astore 8
      // 3c: aload 8
      // 3e: fload 4
      // 40: sipush 21521
      // 43: ldc2_w 4781053466529796330
      // 46: lload 2
      // 47: lxor
      // 48: invokedynamic b (IJ)Ljava/lang/String; bsm=a/Pk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: lload 6
      // 4f: bipush 3
      // 50: anewarray 4
      // 53: dup_x2
      // 54: dup_x2
      // 55: pop
      // 56: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 59: bipush 2
      // 5a: swap
      // 5b: aastore
      // 5c: dup_x1
      // 5d: swap
      // 5e: bipush 1
      // 5f: swap
      // 60: aastore
      // 61: dup_x1
      // 62: swap
      // 63: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 66: bipush 0
      // 67: swap
      // 68: aastore
      // 69: ldc2_w 2488133217455170298
      // 6c: lload 2
      // 6d: invokedynamic E (Ljava/lang/Object;JJ)F bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: pop
      // 73: ifnonnull ef
      // 76: fload 5
      // 78: sipush 21521
      // 7b: ldc2_w 4781053466529796330
      // 7e: lload 2
      // 7f: lxor
      // 80: invokedynamic b (IJ)Ljava/lang/String; bsm=a/Pk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: lload 6
      // 87: bipush 3
      // 88: anewarray 4
      // 8b: dup_x2
      // 8c: dup_x2
      // 8d: pop
      // 8e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 91: bipush 2
      // 92: swap
      // 93: aastore
      // 94: dup_x1
      // 95: swap
      // 96: bipush 1
      // 97: swap
      // 98: aastore
      // 99: dup_x1
      // 9a: swap
      // 9b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 9e: bipush 0
      // 9f: swap
      // a0: aastore
      // a1: ldc2_w 2488133217455170298
      // a4: lload 2
      // a5: invokedynamic E (Ljava/lang/Object;JJ)F bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: aload 0
      // ab: getfield a/Pk.D F
      // ae: fcmpl
      // af: ifne d6
      // b2: goto bf
      // b5: ldc2_w 2487544866412040453
      // b8: lload 2
      // b9: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: athrow
      // bf: fload 4
      // c1: aload 0
      // c2: getfield a/Pk.x F
      // c5: fcmpl
      // c6: ifeq fc
      // c9: goto d6
      // cc: ldc2_w 2487544866412040453
      // cf: lload 2
      // d0: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d5: athrow
      // d6: aload 0
      // d7: fload 5
      // d9: putfield a/Pk.D F
      // dc: aload 0
      // dd: fload 4
      // df: putfield a/Pk.x F
      // e2: goto ef
      // e5: ldc2_w 2487544866412040453
      // e8: lload 2
      // e9: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ee: athrow
      // ef: aload 0
      // f0: getfield a/Pk.Z La/OB;
      // f3: ldc2_w 2487208357409818541
      // f6: lload 2
      // f7: invokedynamic h (Ljava/lang/Object;JJ)V bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // fc: return
      // try (34 -> 101): 102 java/lang/IllegalArgumentException
      // try (67 -> 111): 112 java/lang/IllegalArgumentException
      // try (106 -> 122): 123 java/lang/IllegalArgumentException
   }

   public float L() {
      return this.o;
   }

   public float s() {
      return this.a;
   }

   public void U(float var1) {
      long var2 = b ^ 14049215350361L;
      long var4 = var2 ^ 12790883059159L;
      Object[] var10005 = new Object[]{null, null, var1};
      var10005[1] = var1;
      var10005[0] = var4;
      b<"h">(this, var10005, -3441349069154909308L, var2);
   }

   void k(Object[] param1) {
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
      // 04: checkcast java/lang/Float
      // 07: invokevirtual java/lang/Float.floatValue ()F
      // 0a: fstore 4
      // 0c: dup
      // 0d: bipush 2
      // 0e: aaload
      // 0f: checkcast java/lang/Float
      // 12: invokevirtual java/lang/Float.floatValue ()F
      // 15: fstore 5
      // 17: dup
      // 18: bipush 0
      // 19: aaload
      // 1a: checkcast java/lang/Long
      // 1d: invokevirtual java/lang/Long.longValue ()J
      // 20: lstore 2
      // 21: pop
      // 22: getstatic a/Pk.b J
      // 25: lload 2
      // 26: lxor
      // 27: lstore 2
      // 28: lload 2
      // 29: dup2
      // 2a: ldc2_w 107278585772469
      // 2d: lxor
      // 2e: lstore 6
      // 30: pop2
      // 31: ldc2_w 254550710268379772
      // 34: lload 2
      // 35: invokedynamic E (JJ)Ljava/lang/String; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: astore 8
      // 3c: aload 8
      // 3e: fload 5
      // 40: sipush 11238
      // 43: ldc2_w 4242159401273642512
      // 46: lload 2
      // 47: lxor
      // 48: invokedynamic b (IJ)Ljava/lang/String; bsm=a/Pk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: lload 6
      // 4f: bipush 3
      // 50: anewarray 4
      // 53: dup_x2
      // 54: dup_x2
      // 55: pop
      // 56: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 59: bipush 2
      // 5a: swap
      // 5b: aastore
      // 5c: dup_x1
      // 5d: swap
      // 5e: bipush 1
      // 5f: swap
      // 60: aastore
      // 61: dup_x1
      // 62: swap
      // 63: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 66: bipush 0
      // 67: swap
      // 68: aastore
      // 69: ldc2_w 254728287965791221
      // 6c: lload 2
      // 6d: invokedynamic E (Ljava/lang/Object;JJ)F bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: pop
      // 73: ifnonnull ef
      // 76: fload 4
      // 78: sipush 11238
      // 7b: ldc2_w 4242159401273642512
      // 7e: lload 2
      // 7f: lxor
      // 80: invokedynamic b (IJ)Ljava/lang/String; bsm=a/Pk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: lload 6
      // 87: bipush 3
      // 88: anewarray 4
      // 8b: dup_x2
      // 8c: dup_x2
      // 8d: pop
      // 8e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 91: bipush 2
      // 92: swap
      // 93: aastore
      // 94: dup_x1
      // 95: swap
      // 96: bipush 1
      // 97: swap
      // 98: aastore
      // 99: dup_x1
      // 9a: swap
      // 9b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 9e: bipush 0
      // 9f: swap
      // a0: aastore
      // a1: ldc2_w 254728287965791221
      // a4: lload 2
      // a5: invokedynamic E (Ljava/lang/Object;JJ)F bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: aload 0
      // ab: getfield a/Pk.o F
      // ae: fcmpl
      // af: ifne d6
      // b2: goto bf
      // b5: ldc2_w 255277041591791626
      // b8: lload 2
      // b9: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: athrow
      // bf: fload 5
      // c1: aload 0
      // c2: getfield a/Pk.a F
      // c5: fcmpl
      // c6: ifeq fc
      // c9: goto d6
      // cc: ldc2_w 255277041591791626
      // cf: lload 2
      // d0: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d5: athrow
      // d6: aload 0
      // d7: fload 4
      // d9: putfield a/Pk.o F
      // dc: aload 0
      // dd: fload 5
      // df: putfield a/Pk.a F
      // e2: goto ef
      // e5: ldc2_w 255277041591791626
      // e8: lload 2
      // e9: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ee: athrow
      // ef: aload 0
      // f0: getfield a/Pk.Z La/OB;
      // f3: ldc2_w 255354082913003170
      // f6: lload 2
      // f7: invokedynamic h (Ljava/lang/Object;JJ)V bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // fc: return
      // try (34 -> 101): 102 java/lang/IllegalArgumentException
      // try (67 -> 111): 112 java/lang/IllegalArgumentException
      // try (106 -> 122): 123 java/lang/IllegalArgumentException
   }

   public float c() {
      return this.K;
   }

   public void Y(float var1) {
      long var2 = b ^ 112559237072855L;
      long var4 = var2 ^ 87646688045966L;

      try {
         Object[] var10004 = new Object[]{null, a<"b">(32486, 7280721082010323242L ^ var2), var4};
         var10004[0] = var1;
         if (b<"E">(var10004, -3336089663600717362L, var2) != this.K) {
            this.K = var1;
            b<"h">(this.Z, -3337135403354131303L, var2);
         }
      } catch (IllegalArgumentException var6) {
         throw b<"E">(var6, -3336671192627027407L, var2);
      }
   }

   public float i() {
      return this.k;
   }

   public void O(float var1) {
      long var2 = b ^ 46761176983407L;
      long var4 = var2 ^ 3773258042166L;

      try {
         Object[] var10004 = new Object[]{null, a<"b">(32486, 7280664628188424594L ^ var2), var4};
         var10004[0] = var1;
         if (b<"E">(var10004, -5689285513262239370L, var2) != this.k) {
            this.k = var1;
            b<"h">(this.Z, -5690208174285384671L, var2);
         }
      } catch (IllegalArgumentException var6) {
         throw b<"E">(var6, -5689858449669651831L, var2);
      }
   }

   private static float Y(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Float
      // 07: invokevirtual java/lang/Float.floatValue ()F
      // 0a: fstore 3
      // 0b: dup
      // 0c: bipush 2
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 1
      // 15: pop
      // 16: getstatic a/Pk.b J
      // 19: lload 1
      // 1a: lxor
      // 1b: lstore 1
      // 1c: ldc2_w 7809090061324692907
      // 1f: lload 1
      // 20: invokedynamic E (JJ)Ljava/lang/String; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: astore 4
      // 27: fload 3
      // 28: aload 4
      // 2a: ifnonnull 58
      // 2d: invokestatic java/lang/Float.isFinite (F)Z
      // 30: ifne 57
      // 33: goto 40
      // 36: ldc2_w 7808612356567621597
      // 39: lload 1
      // 3a: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: new java/lang/IllegalArgumentException
      // 43: dup
      // 44: aconst_null
      // 45: fload 3
      // 46: pop
      // 47: pop
      // 48: aconst_null
      // 49: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 4c: athrow
      // 4d: ldc2_w 7808612356567621597
      // 50: lload 1
      // 51: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pk.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: fload 3
      // 58: freturn
      // try (22 -> 27): 28 java/lang/IllegalArgumentException
      // try (25 -> 41): 41 java/lang/IllegalArgumentException
   }

   public static void V(String var0) {
      t = var0;
   }

   public static String m() {
      return t;
   }

   static {
      long var14 = b ^ 82237803067920L;
      b();
      b<"E">(null, -6019194141776174947L, var14);
      Cipher var5;
      Cipher var10000 = var5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)(var14 << var6 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var12 = new String[6];
      int var10 = 0;
      String var9 = "©tæ¦²X\u008b\u001c½¶*\u0092©jè\u008cU\u0095Ð\u0017¨\u009eÁ\u0084#y\u0086½\u008fÚ¦é \u0010&\u008a¦I¼ÀµPV\u0090ø41@õ\u001fö\u001c\u0097\u0006\u001bXÈ\u009cÀ·\u0005\u008ea¾¬\u0010ê\u009bæÞ$´&yà¯UèæÁ\u0083ü(ù¸óøE\u0016\u000b\u0007\u001d\u0013ÜÓ®æ§ñÍ\u008c¦ä®\u008f\u0001]\u0013Aéeàý\fÍ\u0097!\b¯³$\u0013i";
      int var11 = "©tæ¦²X\u008b\u001c½¶*\u0092©jè\u008cU\u0095Ð\u0017¨\u009eÁ\u0084#y\u0086½\u008fÚ¦é \u0010&\u008a¦I¼ÀµPV\u0090ø41@õ\u001fö\u001c\u0097\u0006\u001bXÈ\u009cÀ·\u0005\u008ea¾¬\u0010ê\u009bæÞ$´&yà¯UèæÁ\u0083ü(ù¸óøE\u0016\u000b\u0007\u001d\u0013ÜÓ®æ§ñÍ\u008c¦ä®\u008f\u0001]\u0013Aéeàý\fÍ\u0097!\b¯³$\u0013i"
         .length();
      char var8 = ' ';
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var9.substring(++var17, var17 + var8);
         byte var10001 = -1;

         while (true) {
            byte[] var13 = var5.doFinal(var18.getBytes("ISO-8859-1"));
            String var26 = a(var13).intern();
            switch (var10001) {
               case 0:
                  var12[var10++] = var26;
                  if ((var17 += var8) >= var11) {
                     c = var12;
                     e = new ConcurrentHashMap();
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 9059035397426924460L;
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
                     long var30 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     var10001 = -1;
                     g = var30;
                     return;
                  }

                  var8 = var9.charAt(var17);
                  break;
               default:
                  var12[var10++] = var26;
                  if ((var17 += var8) < var11) {
                     var8 = var9.charAt(var17);
                     continue label37;
                  }

                  var9 = "#ÖGsJ]t\u001dÄcÙ\u0003^_x\rÆ\u0014+ýa\u0018RÞ\u0093\u000e*_µöÉ® ü\"«Ið\u0014\u009fùµL\u0095(¤út\u008fi£\u0016\u00ad¹±¿\u0018º\u0092\u0000\u0015g}t\u0092";
                  var11 = "#ÖGsJ]t\u001dÄcÙ\u0003^_x\rÆ\u0014+ýa\u0018RÞ\u0093\u000e*_µöÉ® ü\"«Ið\u0014\u009fùµL\u0095(¤út\u008fi£\u0016\u00ad¹±¿\u0018º\u0092\u0000\u0015g}t\u0092"
                     .length();
                  var8 = ' ';
                  var17 = -1;
            }

            var18 = var9.substring(++var17, var17 + var8);
            var10001 = 0;
         }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 26232;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = e.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])f.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            f.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/Pk", var11);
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
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = e.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/Pk" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      }

      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 8;
         case 1 -> 55;
         case 2 -> 37;
         case 3 -> 6;
         case 4 -> 3;
         case 5 -> 43;
         case 6 -> 27;
         case 7 -> 38;
         case 8 -> 16;
         case 9 -> 10;
         case 10 -> 46;
         case 11 -> 2;
         case 12 -> 56;
         case 13 -> 22;
         case 14 -> 28;
         case 15 -> 63;
         case 16 -> 53;
         case 17 -> 44;
         case 18 -> 32;
         case 19 -> 7;
         case 20 -> 12;
         case 21 -> 60;
         case 22 -> 35;
         case 23 -> 5;
         case 24 -> 24;
         case 25 -> 18;
         case 26 -> 57;
         case 27 -> 42;
         case 28 -> 31;
         case 29 -> 50;
         case 30 -> 33;
         case 31 -> 62;
         case 32 -> 58;
         case 33 -> 25;
         case 34 -> 4;
         case 35 -> 61;
         case 36 -> 40;
         case 37 -> 20;
         case 38 -> 11;
         case 39 -> 51;
         case 40 -> 23;
         case 41 -> 41;
         case 42 -> 14;
         case 43 -> 54;
         case 44 -> 34;
         case 45 -> 30;
         case 46 -> 47;
         case 47 -> 26;
         case 48 -> 48;
         case 49 -> 9;
         case 50 -> 39;
         case 51 -> 59;
         case 52 -> 36;
         case 53 -> 0;
         case 54 -> 49;
         case 55 -> 13;
         case 56 -> 29;
         case 57 -> 17;
         case 58 -> 52;
         case 59 -> 21;
         case 60 -> 15;
         case 61 -> 45;
         case 62 -> 1;
         default -> 19;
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

      l[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      h[0] = "AY*6";
      h[1] = "9]+{\u0017g2R:4pg?Y:{UJ![(w\\e'y%y\\{'U2t";
      h[2] = "\u000f\u000edH";
      h[3] = void.class;
      l[3] = "java/lang/Void";
      h[4] = "8r\t\u0010";
      h[5] = "\u0014\u0001\u001b[\u0016G\u001f\u000e\n\u0014k_\f\t\u0003]";
      h[6] = "t;\u00134u\n\u0001\u001b\u0018;dE`\u0015\u00130`\u001f\u0014";
      h[7] = "'3gB3ER\u0013lM\"\n3\u001dgF&PG";
      h[8] = float.class;
      l[8] = "java/lang/Float";
      h[9] = "\u0010\u000ezM^-e.qBOb\u0004 zIK8p";
      h[10] = "w\r=k";
      h[11] = "\u0007'Nr3jr\u0007E}\"%\u0013\tNv&\u007fg";
      h[12] = "{f\u001e?\u0003x\u000eF\u00150\u00127oH\u001e;\u0016m\u001b";
      h[13] = boolean.class;
      l[13] = "java/lang/Boolean";
      h[14] = " ~)v3`U^\"y\"/4P)r&u@";
      h[15] = "(\u001b/n\u001cZ#\u0014>!}T(\u001f:{";
      h[16] = "\u001af\u00173\u0016i\u0019o\u001eUq\u0015Hn\u0003jA)\bh\u0012?,/\u0001,C0\u0013e\u0003*AU";
      h[17] = "Xu\u0016%B\\[|\u001fC1 \n}\u0002|\u0015\u001cJ{\u0013)x\u001aC?B&GPA9@C";
      h[18] = "ujC4\u0000!%oF;x\u0011Jm\u0005*\u0018%6=\u0000/\u0017";
      h[19] = "p\"Vv\u0001$s+_\u0010RX*n[n\u0005`h>\u0007 ;a/5B.\u0003#\u007fi\f\u0010";
      h[20] = "Bf\u0005JC#\t \u0012P<t{#\u0006\u0016\u0002{Di\u0004\u0010\u0000\u001e";
      h[21] = "\u0004(KI{6\u0007!B/\u000bJV _\u0010,v\u0016&NEAp\u001fb\u001fJ~:\u001dd\u001d/";
      h[22] = "MG\r|mANN\u0004\u001a\t=\u0012\u000e\u0004y<\u0003\u001f\u000b\u0004vW\u0007V\rY\u007fhMT\u000b[\u001a";
      h[23] = "\b\u0007Q\u0007S!CAF\u001d,{1BR[\u0012y\u000e\bP]\u0010\u001c";
      h[24] = "8nJ*\u0003N;gCLS2jf^sT\u000e*`O&9\b#$\u001e)\u0006B!\"\u001cL";
      h[25] = "D1\u0007\u001aN_C`\u0006Xv\u0002\u007f2QI\u0015\u000eA?TI\u001ae";
      h[26] = "\u000b|~`Fx\buw\u0006\u001f\u0004Ytj9\u00118\u0019r{l|>\u00106*cCt\u00120(\u0006";
      h[27] = "rhof_\u001cqaf\u00004` `{?\b\\`fjje^!'h{\u0003\u0006c\u007fn\u0000";
      h[28] = "K-\n!B\u0007\u0000k\u001d;=frcJ(_\u0005H+\n8\r:";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4], false, Pk.class.getClassLoader());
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

      String var6 = l[var4];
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
            var12 = b(1067943887482077L, 0L);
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

      String var6 = l[var4];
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
            var23 = b(1067943887482077L, 0L);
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
            var23 = b(1067943887482077L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 236 && var8 != 219 && var8 != 195 && var8 != 'H') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'h') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'E') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 236) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 219) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 195) {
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
         throw new RuntimeException("a/Pk" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
