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
import java.util.List;
import java.util.Map;
import java.util.Objects;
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

public class N3<M> {
   private gM U;
   private final PC<?> w;
   private final jR B;
   private final jU<l0> Q;
   private final List<l0> b;
   private long P;
   private boolean D;
   private boolean z;
   private long d;
   private boolean a;
   private boolean q;
   private boolean L;
   private int T;
   private float r;
   private float n;
   private boolean H;
   private boolean A;
   private @Nullable I6 i;
   final R5 this$0;
   private static final long c = odd.LT(MethodHandles.lookup().lookupClass());
   private static final long[] e;
   private static final ConcurrentMap f;
   private static final Map g = new HashMap(13);
   private static final Object[] h = new Object[109];
   private static final String[] j = new String[109];

   private N3(R5 var1, gM var2, PC var3, long var4, jR var6) {
      var4 = c ^ var4;
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
      this.Q = new jU<>();
      this.b = new ArrayList<>();
      this.r = 1.0F;
      this.n = 1.0F;
      this.H = (boolean)a<"b">(11055, 9104455063950438218L ^ var4);
      this.U = var2;
      this.w = var3;
      this.B = var6;
   }

   public void w(gM param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/N3.c J
      // 003: ldc2_w 107424017589345
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 87001544882156
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 66526512879889
      // 014: lxor
      // 015: lstore 6
      // 017: dup2
      // 018: ldc2_w 30684756502946
      // 01b: lxor
      // 01c: lstore 8
      // 01e: dup2
      // 01f: ldc2_w 44846751137110
      // 022: lxor
      // 023: lstore 10
      // 025: dup2
      // 026: ldc2_w 48993790374386
      // 029: lxor
      // 02a: lstore 12
      // 02c: dup2
      // 02d: ldc2_w 28140146065177
      // 030: lxor
      // 031: lstore 14
      // 033: pop2
      // 034: ldc2_w 4386434898502062993
      // 037: lload 2
      // 038: invokedynamic Ü (JJ)[Ljava/lang/String; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: aload 0
      // 03e: getfield a/N3.this$0 La/R5;
      // 041: lload 12
      // 043: bipush 1
      // 044: anewarray 5
      // 047: dup_x2
      // 048: dup_x2
      // 049: pop
      // 04a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 04d: bipush 0
      // 04e: swap
      // 04f: aastore
      // 050: ldc2_w 4379093725930330593
      // 053: lload 2
      // 054: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: astore 16
      // 05b: aload 0
      // 05c: getfield a/N3.L Z
      // 05f: ifeq 075
      // 062: new java/lang/IllegalStateException
      // 065: dup
      // 066: aconst_null
      // 067: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 06a: athrow
      // 06b: ldc2_w 4378165499695790072
      // 06e: lload 2
      // 06f: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: athrow
      // 075: aload 1
      // 076: aload 16
      // 078: ifnonnull 0dc
      // 07b: ldc2_w 4378217264964420008
      // 07e: lload 2
      // 07f: invokedynamic I (Ljava/lang/Object;JJ)La/PC; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: aload 0
      // 085: getfield a/N3.U La/gM;
      // 088: ldc2_w 4378217264964420008
      // 08b: lload 2
      // 08c: invokedynamic I (Ljava/lang/Object;JJ)La/PC; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: if_acmpeq 0bf
      // 094: goto 0a1
      // 097: ldc2_w 4378165499695790072
      // 09a: lload 2
      // 09b: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: athrow
      // 0a1: new java/lang/IllegalArgumentException
      // 0a4: dup
      // 0a5: aload 1
      // 0a6: ldc2_w 4379635060363477959
      // 0a9: lload 2
      // 0aa: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: pop
      // 0b0: aconst_null
      // 0b1: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 0b4: athrow
      // 0b5: ldc2_w 4378165499695790072
      // 0b8: lload 2
      // 0b9: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: aload 1
      // 0c0: lload 10
      // 0c2: bipush 1
      // 0c3: anewarray 5
      // 0c6: dup_x2
      // 0c7: dup_x2
      // 0c8: pop
      // 0c9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0cc: bipush 0
      // 0cd: swap
      // 0ce: aastore
      // 0cf: ldc2_w 4380812189587281673
      // 0d2: lload 2
      // 0d3: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: aload 0
      // 0d9: getfield a/N3.U La/gM;
      // 0dc: astore 17
      // 0de: aload 0
      // 0df: getfield a/N3.b Ljava/util/List;
      // 0e2: invokeinterface java/util/List.size ()I 1
      // 0e7: bipush 1
      // 0e8: isub
      // 0e9: istore 18
      // 0eb: iload 18
      // 0ed: iflt 1ab
      // 0f0: aload 0
      // 0f1: getfield a/N3.b Ljava/util/List;
      // 0f4: iload 18
      // 0f6: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0fb: checkcast a/l0
      // 0fe: astore 19
      // 100: aload 16
      // 102: ifnonnull 1b0
      // 105: aload 19
      // 107: aload 16
      // 109: ifnonnull 17c
      // 10c: goto 119
      // 10f: ldc2_w 4378165499695790072
      // 112: lload 2
      // 113: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: athrow
      // 119: lload 14
      // 11b: bipush 1
      // 11c: anewarray 5
      // 11f: dup_x2
      // 120: dup_x2
      // 121: pop
      // 122: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 125: bipush 0
      // 126: swap
      // 127: aastore
      // 128: ldc2_w 4379603707343907575
      // 12b: lload 2
      // 12c: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: ifeq 16d
      // 134: goto 141
      // 137: ldc2_w 4378165499695790072
      // 13a: lload 2
      // 13b: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: athrow
      // 141: aload 19
      // 143: lload 6
      // 145: bipush 1
      // 146: anewarray 5
      // 149: dup_x2
      // 14a: dup_x2
      // 14b: pop
      // 14c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 14f: bipush 0
      // 150: swap
      // 151: aastore
      // 152: ldc2_w 4385532850519352027
      // 155: lload 2
      // 156: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: aload 16
      // 15d: ifnull 1a3
      // 160: goto 16d
      // 163: ldc2_w 4378165499695790072
      // 166: lload 2
      // 167: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: athrow
      // 16d: aload 19
      // 16f: goto 17c
      // 172: ldc2_w 4378165499695790072
      // 175: lload 2
      // 176: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: athrow
      // 17c: ldc2_w 4386176714039485676
      // 17f: lload 2
      // 180: invokedynamic E (Ljava/lang/Object;JJ)La/LH; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: aload 1
      // 186: lload 4
      // 188: bipush 2
      // 189: anewarray 5
      // 18c: dup_x2
      // 18d: dup_x2
      // 18e: pop
      // 18f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 192: bipush 1
      // 193: swap
      // 194: aastore
      // 195: dup_x1
      // 196: swap
      // 197: bipush 0
      // 198: swap
      // 199: aastore
      // 19a: ldc2_w 4379707264518881213
      // 19d: lload 2
      // 19e: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: iinc 18 -1
      // 1a6: aload 16
      // 1a8: ifnull 0eb
      // 1ab: aload 0
      // 1ac: aload 1
      // 1ad: putfield a/N3.U La/gM;
      // 1b0: goto 217
      // 1b3: astore 19
      // 1b5: bipush 0
      // 1b6: iload 18
      // 1b8: invokestatic java/lang/Math.max (II)I
      // 1bb: istore 20
      // 1bd: iload 20
      // 1bf: aload 0
      // 1c0: getfield a/N3.b Ljava/util/List;
      // 1c3: invokeinterface java/util/List.size ()I 1
      // 1c8: if_icmpge 200
      // 1cb: aload 0
      // 1cc: getfield a/N3.b Ljava/util/List;
      // 1cf: iload 20
      // 1d1: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 1d6: checkcast a/l0
      // 1d9: lload 8
      // 1db: aload 17
      // 1dd: bipush 2
      // 1de: anewarray 5
      // 1e1: dup_x1
      // 1e2: swap
      // 1e3: bipush 1
      // 1e4: swap
      // 1e5: aastore
      // 1e6: dup_x2
      // 1e7: dup_x2
      // 1e8: pop
      // 1e9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ec: bipush 0
      // 1ed: swap
      // 1ee: aastore
      // 1ef: ldc2_w 4378580991345901205
      // 1f2: lload 2
      // 1f3: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: aload 16
      // 1fa: iinc 20 1
      // 1fd: ifnull 1bd
      // 200: new java/lang/IllegalStateException
      // 203: dup
      // 204: aload 17
      // 206: ldc2_w 4379635060363477959
      // 209: lload 2
      // 20a: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20f: pop
      // 210: aconst_null
      // 211: aload 19
      // 213: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 216: athrow
      // 217: return
      // try (152 -> 174): 175 java/lang/RuntimeException
      // try (133 -> 168): 169 java/lang/RuntimeException
      // try (125 -> 147): 148 java/lang/RuntimeException
      // try (123 -> 128): 129 java/lang/RuntimeException
      // try (64 -> 88): 88 java/lang/RuntimeException
      // try (61 -> 73): 74 java/lang/RuntimeException
      // try (49 -> 57): 57 java/lang/RuntimeException
      // try (115 -> 207): 208 java/lang/RuntimeException
   }

   public @Nullable Jl Z(OB param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/N3.c J
      // 03: ldc2_w 45249096745232
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 103076707100700
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w 1850689004948272864
      // 14: lload 2
      // 15: invokedynamic Ü (JJ)[Ljava/lang/String; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: bipush 0
      // 1b: istore 7
      // 1d: astore 6
      // 1f: iload 7
      // 21: aload 0
      // 22: getfield a/N3.b Ljava/util/List;
      // 25: invokeinterface java/util/List.size ()I 1
      // 2a: if_icmpge 90
      // 2d: aload 0
      // 2e: getfield a/N3.b Ljava/util/List;
      // 31: iload 7
      // 33: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 38: checkcast a/l0
      // 3b: ldc2_w 1850870524202697117
      // 3e: lload 2
      // 3f: invokedynamic E (Ljava/lang/Object;JJ)La/LH; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: aload 1
      // 45: lload 4
      // 47: bipush 2
      // 48: anewarray 5
      // 4b: dup_x2
      // 4c: dup_x2
      // 4d: pop
      // 4e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 51: bipush 1
      // 52: swap
      // 53: aastore
      // 54: dup_x1
      // 55: swap
      // 56: bipush 0
      // 57: swap
      // 58: aastore
      // 59: ldc2_w 1850912680728440099
      // 5c: lload 2
      // 5d: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Jl; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: astore 8
      // 64: aload 6
      // 66: ifnonnull 8b
      // 69: aload 8
      // 6b: ifnull 88
      // 6e: goto 7b
      // 71: ldc2_w 1851848918602797705
      // 74: lload 2
      // 75: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: aload 8
      // 7d: areturn
      // 7e: ldc2_w 1851848918602797705
      // 81: lload 2
      // 82: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: athrow
      // 88: iinc 7 1
      // 8b: aload 6
      // 8d: ifnull 1f
      // 90: aconst_null
      // 91: areturn
      // try (49 -> 53): 54 java/lang/RuntimeException
      // try (51 -> 60): 60 java/lang/RuntimeException
   }

   public @Nullable M H(@Nullable OB param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/N3.c J
      // 003: ldc2_w 100778052903961
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 39085293649761
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: ldc2_w -241077444688981015
      // 014: lload 2
      // 015: invokedynamic Ü (JJ)[Ljava/lang/String; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: aload 1
      // 01b: astore 7
      // 01d: astore 6
      // 01f: aload 7
      // 021: ifnull 075
      // 024: aload 7
      // 026: aload 6
      // 028: ifnonnull 077
      // 02b: aload 6
      // 02d: ifnonnull 077
      // 030: goto 03d
      // 033: ldc2_w -235765766000003200
      // 036: lload 2
      // 037: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: athrow
      // 03d: ldc2_w -238491053319599573
      // 040: lload 2
      // 041: invokedynamic I (Ljava/lang/Object;JJ)La/OB; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: aload 0
      // 047: getfield a/N3.this$0 La/R5;
      // 04a: ldc2_w -235270118947967387
      // 04d: lload 2
      // 04e: invokedynamic E (Ljava/lang/Object;JJ)La/II; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: if_acmpeq 075
      // 056: goto 063
      // 059: ldc2_w -235765766000003200
      // 05c: lload 2
      // 05d: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: athrow
      // 063: aload 7
      // 065: ldc2_w -238491053319599573
      // 068: lload 2
      // 069: invokedynamic I (Ljava/lang/Object;JJ)La/OB; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: astore 7
      // 070: aload 6
      // 072: ifnull 01f
      // 075: aload 7
      // 077: ifnonnull 086
      // 07a: aconst_null
      // 07b: areturn
      // 07c: ldc2_w -235765766000003200
      // 07f: lload 2
      // 080: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: athrow
      // 086: bipush 0
      // 087: istore 8
      // 089: iload 8
      // 08b: aload 0
      // 08c: getfield a/N3.b Ljava/util/List;
      // 08f: invokeinterface java/util/List.size ()I 1
      // 094: if_icmpge 126
      // 097: aload 0
      // 098: getfield a/N3.b Ljava/util/List;
      // 09b: iload 8
      // 09d: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0a2: checkcast a/l0
      // 0a5: astore 9
      // 0a7: aload 6
      // 0a9: ifnonnull 121
      // 0ac: aload 9
      // 0ae: ldc2_w -241808867558317728
      // 0b1: lload 2
      // 0b2: invokedynamic E (Ljava/lang/Object;JJ)La/I8; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: aload 7
      // 0b9: if_acmpne 11e
      // 0bc: goto 0c9
      // 0bf: ldc2_w -235765766000003200
      // 0c2: lload 2
      // 0c3: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: athrow
      // 0c9: aload 9
      // 0cb: aload 6
      // 0cd: ifnonnull 11d
      // 0d0: goto 0dd
      // 0d3: ldc2_w -235765766000003200
      // 0d6: lload 2
      // 0d7: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: athrow
      // 0dd: lload 4
      // 0df: bipush 1
      // 0e0: anewarray 5
      // 0e3: dup_x2
      // 0e4: dup_x2
      // 0e5: pop
      // 0e6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e9: bipush 0
      // 0ea: swap
      // 0eb: aastore
      // 0ec: ldc2_w -234397988299707761
      // 0ef: lload 2
      // 0f0: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: ifne 11e
      // 0f8: goto 105
      // 0fb: ldc2_w -235765766000003200
      // 0fe: lload 2
      // 0ff: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: athrow
      // 105: aload 9
      // 107: ldc2_w -235506238163385335
      // 10a: lload 2
      // 10b: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: goto 11d
      // 113: ldc2_w -235765766000003200
      // 116: lload 2
      // 117: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: athrow
      // 11d: areturn
      // 11e: iinc 8 1
      // 121: aload 6
      // 123: ifnull 089
      // 126: aconst_null
      // 127: areturn
      // try (18 -> 23): 24 java/lang/RuntimeException
      // try (21 -> 37): 38 java/lang/RuntimeException
      // try (50 -> 53): 53 java/lang/RuntimeException
      // try (70 -> 78): 79 java/lang/RuntimeException
      // try (72 -> 86): 87 java/lang/RuntimeException
      // try (83 -> 105): 106 java/lang/RuntimeException
      // try (91 -> 114): 115 java/lang/RuntimeException
   }

   public boolean f() {
      return this.L;
   }

   public int U() {
      return this.b.size();
   }

   public boolean v() {
      return this.a;
   }

   public void b(boolean var1) {
      long var2 = c ^ 130097181447831L;
      String[] var10000 = b<"Ü">(-3591153763551387289L, var2);
      this.a = var1;
      String[] var4 = var10000;
      int var5 = 0;

      while (var5 < this.b.size()) {
         b<"I">(b<"I">(b<"E">(this.b.get(var5), -3590844554491227154L, var2), -3587247833748474038L, var2), var1, -3589116577454466166L, var2);
         var5++;
         if (var4 != null) {
            break;
         }
      }
   }

   public int f() {
      return this.T;
   }

   public void J(int var1) {
      long var2 = c ^ 15775874794623L;
      String[] var10000 = b<"Ü">(6683852734494864271L, var2);
      this.T = var1;
      String[] var4 = var10000;
      int var5 = 0;

      while (var5 < this.b.size()) {
         b<"I">(b<"E">(this.this$0, 6690786519566061059L, var2), b<"E">(this.b.get(var5), 6684109222831390982L, var2), var1, 6689742637938019873L, var2);
         var5++;
         if (var4 != null) {
            break;
         }
      }
   }

   public float L() {
      return this.r;
   }

   public void S(float param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/N3.c J
      // 003: ldc2_w 42013746439513
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 4460807499440820905
      // 00b: lload 2
      // 00c: invokedynamic Ü (JJ)[Ljava/lang/String; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: fload 1
      // 014: fconst_0
      // 015: fcmpl
      // 016: dup
      // 017: istore 6
      // 019: aload 4
      // 01b: ifnonnull 062
      // 01e: ifle 045
      // 021: goto 02e
      // 024: ldc2_w 4465910391116592832
      // 027: lload 2
      // 028: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: athrow
      // 02e: iload 6
      // 030: sipush 3366
      // 033: ldc2_w 6626250692601459246
      // 036: lload 2
      // 037: lxor
      // 038: invokedynamic b (IJ)I bsm=a/N3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: ixor
      // 03e: istore 7
      // 040: aload 4
      // 042: ifnull 166
      // 045: iload 6
      // 047: sipush 859
      // 04a: ldc2_w 4372810994347490399
      // 04d: lload 2
      // 04e: lxor
      // 04f: invokedynamic b (IJ)I bsm=a/N3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: ixor
      // 055: goto 062
      // 058: ldc2_w 4465910391116592832
      // 05b: lload 2
      // 05c: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: athrow
      // 062: istore 7
      // 064: aload 4
      // 066: ifnull 166
      // 069: fload 1
      // 06a: ldc_w Infinity
      // 06d: fcmpg
      // 06e: aload 4
      // 070: ifnonnull 0ba
      // 073: goto 080
      // 076: ldc2_w 4465910391116592832
      // 079: lload 2
      // 07a: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: athrow
      // 080: dup
      // 081: istore 6
      // 083: iflt 09d
      // 086: iload 6
      // 088: sipush 7154
      // 08b: ldc2_w 7950879741640221940
      // 08e: lload 2
      // 08f: lxor
      // 090: invokedynamic b (IJ)I bsm=a/N3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: ixor
      // 096: istore 7
      // 098: aload 4
      // 09a: ifnull 166
      // 09d: iload 6
      // 09f: sipush 32517
      // 0a2: ldc2_w 5245420019467370498
      // 0a5: lload 2
      // 0a6: lxor
      // 0a7: invokedynamic b (IJ)I bsm=a/N3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: ixor
      // 0ad: goto 0ba
      // 0b0: ldc2_w 4465910391116592832
      // 0b3: lload 2
      // 0b4: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: athrow
      // 0ba: istore 7
      // 0bc: aload 4
      // 0be: ifnull 166
      // 0c1: new java/lang/IllegalArgumentException
      // 0c4: dup
      // 0c5: fload 1
      // 0c6: pop
      // 0c7: aconst_null
      // 0c8: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 0cb: athrow
      // 0cc: fload 1
      // 0cd: aload 0
      // 0ce: getfield a/N3.r F
      // 0d1: fcmpl
      // 0d2: dup
      // 0d3: aload 4
      // 0d5: ifnonnull 110
      // 0d8: istore 6
      // 0da: ifne 0f4
      // 0dd: iload 6
      // 0df: sipush 25626
      // 0e2: ldc2_w 9097271993954294544
      // 0e5: lload 2
      // 0e6: lxor
      // 0e7: invokedynamic b (IJ)I bsm=a/N3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: ixor
      // 0ed: istore 7
      // 0ef: aload 4
      // 0f1: ifnull 166
      // 0f4: iload 6
      // 0f6: sipush 13645
      // 0f9: ldc2_w 4990077074312464974
      // 0fc: lload 2
      // 0fd: lxor
      // 0fe: invokedynamic b (IJ)I bsm=a/N3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: goto 110
      // 106: ldc2_w 4465910391116592832
      // 109: lload 2
      // 10a: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: athrow
      // 110: ixor
      // 111: istore 7
      // 113: aload 4
      // 115: ifnull 166
      // 118: return
      // 119: aload 0
      // 11a: fload 1
      // 11b: putfield a/N3.r F
      // 11e: bipush 0
      // 11f: istore 5
      // 121: iload 5
      // 123: aload 0
      // 124: getfield a/N3.b Ljava/util/List;
      // 127: invokeinterface java/util/List.size ()I 1
      // 12c: if_icmpge 165
      // 12f: aload 0
      // 130: getfield a/N3.this$0 La/R5;
      // 133: ldc2_w 4466544491740950309
      // 136: lload 2
      // 137: invokedynamic E (Ljava/lang/Object;JJ)La/II; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: aload 0
      // 13d: getfield a/N3.b Ljava/util/List;
      // 140: iload 5
      // 142: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 147: checkcast a/l0
      // 14a: ldc2_w 4459849525376344096
      // 14d: lload 2
      // 14e: invokedynamic E (Ljava/lang/Object;JJ)La/I8; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: fload 1
      // 154: ldc2_w 4463763491622373672
      // 157: lload 2
      // 158: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;FJJ)V bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: aload 4
      // 15f: iinc 5 1
      // 162: ifnull 121
      // 165: return
      // 166: iload 7
      // 168: iload 6
      // 16a: ixor
      // 16b: sipush 3366
      // 16e: ldc2_w 6626250692601459246
      // 171: lload 2
      // 172: lxor
      // 173: invokedynamic b (IJ)I bsm=a/N3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: ixor
      // 179: tableswitch 39 0 5 -272 -184 -96 -97 -184 -173
      // 1a0: aconst_null
      // 1a1: athrow
      // try (13 -> 16): 17 java/lang/RuntimeException
      // try (29 -> 38): 39 java/lang/RuntimeException
      // try (44 -> 51): 52 java/lang/RuntimeException
      // try (67 -> 76): 77 java/lang/RuntimeException
      // try (108 -> 116): 117 java/lang/RuntimeException
   }

   public float i() {
      return this.n;
   }

   public void y(float param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/N3.c J
      // 003: ldc2_w 106415501175157
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -1023515344383615355
      // 00b: lload 2
      // 00c: invokedynamic Ü (JJ)[Ljava/lang/String; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: fload 1
      // 014: fconst_0
      // 015: fcmpl
      // 016: dup
      // 017: istore 6
      // 019: aload 4
      // 01b: ifnonnull 062
      // 01e: iflt 045
      // 021: goto 02e
      // 024: ldc2_w -1020523640125310228
      // 027: lload 2
      // 028: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: athrow
      // 02e: iload 6
      // 030: sipush 25041
      // 033: ldc2_w 4071228920786588412
      // 036: lload 2
      // 037: lxor
      // 038: invokedynamic b (IJ)I bsm=a/N3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: ixor
      // 03e: istore 7
      // 040: aload 4
      // 042: ifnull 117
      // 045: iload 6
      // 047: sipush 22228
      // 04a: ldc2_w 7595324005631632883
      // 04d: lload 2
      // 04e: lxor
      // 04f: invokedynamic b (IJ)I bsm=a/N3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: ixor
      // 055: goto 062
      // 058: ldc2_w -1020523640125310228
      // 05b: lload 2
      // 05c: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: athrow
      // 062: istore 7
      // 064: aload 4
      // 066: ifnull 117
      // 069: fload 1
      // 06a: fconst_1
      // 06b: fcmpg
      // 06c: aload 4
      // 06e: ifnonnull 0b8
      // 071: goto 07e
      // 074: ldc2_w -1020523640125310228
      // 077: lload 2
      // 078: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: athrow
      // 07e: dup
      // 07f: istore 6
      // 081: ifle 09b
      // 084: iload 6
      // 086: sipush 1135
      // 089: ldc2_w 7914166552987531078
      // 08c: lload 2
      // 08d: lxor
      // 08e: invokedynamic b (IJ)I bsm=a/N3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: ixor
      // 094: istore 7
      // 096: aload 4
      // 098: ifnull 117
      // 09b: iload 6
      // 09d: sipush 21303
      // 0a0: ldc2_w 5401687334165651483
      // 0a3: lload 2
      // 0a4: lxor
      // 0a5: invokedynamic b (IJ)I bsm=a/N3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: ixor
      // 0ab: goto 0b8
      // 0ae: ldc2_w -1020523640125310228
      // 0b1: lload 2
      // 0b2: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: athrow
      // 0b8: istore 7
      // 0ba: aload 4
      // 0bc: ifnull 117
      // 0bf: new java/lang/IllegalArgumentException
      // 0c2: dup
      // 0c3: fload 1
      // 0c4: pop
      // 0c5: aconst_null
      // 0c6: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 0c9: athrow
      // 0ca: aload 0
      // 0cb: fload 1
      // 0cc: putfield a/N3.n F
      // 0cf: bipush 0
      // 0d0: istore 5
      // 0d2: iload 5
      // 0d4: aload 0
      // 0d5: getfield a/N3.b Ljava/util/List;
      // 0d8: invokeinterface java/util/List.size ()I 1
      // 0dd: if_icmpge 116
      // 0e0: aload 0
      // 0e1: getfield a/N3.this$0 La/R5;
      // 0e4: ldc2_w -1022285838522146039
      // 0e7: lload 2
      // 0e8: invokedynamic E (Ljava/lang/Object;JJ)La/II; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: aload 0
      // 0ee: getfield a/N3.b Ljava/util/List;
      // 0f1: iload 5
      // 0f3: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0f8: checkcast a/l0
      // 0fb: ldc2_w -1024331982088459252
      // 0fe: lload 2
      // 0ff: invokedynamic E (Ljava/lang/Object;JJ)La/I8; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: fload 1
      // 105: ldc2_w -1020993711851409119
      // 108: lload 2
      // 109: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;FJJ)V bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: aload 4
      // 110: iinc 5 1
      // 113: ifnull 0d2
      // 116: return
      // 117: iload 7
      // 119: iload 6
      // 11b: ixor
      // 11c: sipush 22228
      // 11f: ldc2_w 7595324005631632883
      // 122: lload 2
      // 123: lxor
      // 124: invokedynamic b (IJ)I bsm=a/N3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: ixor
      // 12a: tableswitch 30 0 3 -107 -96 -193 -107
      // 148: aconst_null
      // 149: athrow
      // try (13 -> 16): 17 java/lang/RuntimeException
      // try (29 -> 38): 39 java/lang/RuntimeException
      // try (44 -> 51): 52 java/lang/RuntimeException
      // try (67 -> 76): 77 java/lang/RuntimeException
   }

   public boolean F() {
      return this.H;
   }

   public void U(boolean var1) {
      long var2 = c ^ 13451904630603L;
      String[] var10000 = b<"Ü">(-6343932763611068229L, var2);
      this.H = var1;
      int var5 = 0;
      String[] var4 = var10000;

      while (var5 < this.b.size()) {
         b<"I">(b<"E">(this.this$0, -6346011099826752201L, var2), b<"E">(this.b.get(var5), -6343676825833440718L, var2), var1, -6349529609442188400L, var2);
         var5++;
         if (var4 != null) {
            break;
         }
      }
   }

   public boolean V() {
      return this.A;
   }

   public void s(boolean var1) {
      long var2 = c ^ 124065081558888L;
      String[] var10000 = b<"Ü">(2294212553437524120L, var2);
      this.A = var1;
      String[] var4 = var10000;
      int var5 = 0;

      while (var5 < this.b.size()) {
         b<"I">(b<"E">(this.this$0, 2291501447067553044L, var2), b<"E">(this.b.get(var5), 2293958816027591185L, var2), var1, 2290659023744299069L, var2);
         var5++;
         if (var4 != null) {
            break;
         }
      }
   }

   public void M(@Nullable I6 var1) {
      this.i = var1;
   }

   public boolean o() {
      return this.q;
   }

   public void j(boolean var1) {
      long var2 = c ^ 140304512590235L;
      String[] var10000 = b<"Ü">(-5105497149918079381L, var2);
      this.q = (boolean)var1;
      String[] var4 = var10000;

      label28: {
         try {
            var8 = var1;
            if (var4 != null) {
               break label28;
            }

            if (var1 != 0) {
               return;
            }
         } catch (RuntimeException var7) {
            throw b<"Ü">(var7, -5100255676744699390L, var2);
         }

         var8 = 0;
      }

      int var5 = var8;

      while (var5 < this.b.size()) {
         l0 var6 = this.b.get(var5);
         b<"I">(b<"E">(this.this$0, -5098634284420371481L, var2), b<"E">(var6, -5105173024713415454L, var2), false, -5105368282094814828L, var2);
         var5++;
         if (var4 != null) {
            break;
         }
      }
   }

   public void Z(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/N3.c J
      // 003: ldc2_w 112950099395688
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 47858377904635
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 7761203445050
      // 014: lxor
      // 015: lstore 7
      // 017: pop2
      // 018: ldc2_w -2533635132121517160
      // 01b: lload 3
      // 01c: invokedynamic Ü (JJ)[Ljava/lang/String; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: astore 9
      // 023: aload 0
      // 024: aload 9
      // 026: ifnonnull 08f
      // 029: getfield a/N3.this$0 La/R5;
      // 02c: lload 5
      // 02e: bipush 1
      // 02f: anewarray 5
      // 032: dup_x2
      // 033: dup_x2
      // 034: pop
      // 035: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 038: bipush 0
      // 039: swap
      // 03a: aastore
      // 03b: ldc2_w -2536461710070515224
      // 03e: lload 3
      // 03f: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: aload 0
      // 045: getfield a/N3.L Z
      // 048: ifeq 06b
      // 04b: goto 058
      // 04e: ldc2_w -2536835717886568463
      // 051: lload 3
      // 052: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: athrow
      // 058: new java/lang/IllegalStateException
      // 05b: dup
      // 05c: aconst_null
      // 05d: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 060: athrow
      // 061: ldc2_w -2536835717886568463
      // 064: lload 3
      // 065: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: athrow
      // 06b: aload 0
      // 06c: aload 9
      // 06e: ifnonnull 0d7
      // 071: sipush 17584
      // 074: ldc2_w 7345570643554441864
      // 077: lload 3
      // 078: lxor
      // 079: invokedynamic b (IJ)I bsm=a/N3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: putfield a/N3.z Z
      // 081: aload 0
      // 082: goto 08f
      // 085: ldc2_w -2536835717886568463
      // 088: lload 3
      // 089: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: getfield a/N3.D Z
      // 092: ifeq 0ab
      // 095: lload 1
      // 096: aload 0
      // 097: getfield a/N3.P J
      // 09a: lcmp
      // 09b: ifeq 0e7
      // 09e: goto 0ab
      // 0a1: ldc2_w -2536835717886568463
      // 0a4: lload 3
      // 0a5: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: athrow
      // 0ab: aload 0
      // 0ac: lload 7
      // 0ae: bipush 1
      // 0af: anewarray 5
      // 0b2: dup_x2
      // 0b3: dup_x2
      // 0b4: pop
      // 0b5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b8: bipush 0
      // 0b9: swap
      // 0ba: aastore
      // 0bb: ldc2_w -2535613450099408467
      // 0be: lload 3
      // 0bf: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: aload 0
      // 0c5: lload 1
      // 0c6: putfield a/N3.P J
      // 0c9: aload 0
      // 0ca: goto 0d7
      // 0cd: ldc2_w -2536835717886568463
      // 0d0: lload 3
      // 0d1: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: athrow
      // 0d7: sipush 11055
      // 0da: ldc2_w 9104577016892421404
      // 0dd: lload 3
      // 0de: lxor
      // 0df: invokedynamic b (IJ)I bsm=a/N3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: putfield a/N3.D Z
      // 0e7: aload 0
      // 0e8: sipush 11055
      // 0eb: ldc2_w 9104577016892421404
      // 0ee: lload 3
      // 0ef: lxor
      // 0f0: invokedynamic b (IJ)I bsm=a/N3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: putfield a/N3.z Z
      // 0f8: aload 0
      // 0f9: dup
      // 0fa: getfield a/N3.d J
      // 0fd: lconst_1
      // 0fe: ladd
      // 0ff: putfield a/N3.d J
      // 102: return
      // try (18 -> 38): 39 java/lang/RuntimeException
      // try (21 -> 48): 48 java/lang/RuntimeException
      // try (52 -> 62): 63 java/lang/RuntimeException
      // try (67 -> 74): 75 java/lang/RuntimeException
      // try (69 -> 97): 98 java/lang/RuntimeException
   }

   public M V(long param1, double param3, double param5, double param7) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/N3.c J
      // 003: ldc2_w 26122185262567
      // 006: lxor
      // 007: lstore 9
      // 009: lload 9
      // 00b: dup2
      // 00c: ldc2_w 127489333737072
      // 00f: lxor
      // 010: lstore 11
      // 012: dup2
      // 013: ldc2_w 139541586725623
      // 016: lxor
      // 017: lstore 13
      // 019: dup2
      // 01a: ldc2_w 44785088522950
      // 01d: lxor
      // 01e: lstore 15
      // 020: dup2
      // 021: ldc2_w 134933924950540
      // 024: lxor
      // 025: lstore 17
      // 027: dup2
      // 028: ldc2_w 123035555372703
      // 02b: lxor
      // 02c: lstore 19
      // 02e: pop2
      // 02f: ldc2_w 6726628783667671575
      // 032: lload 9
      // 034: invokedynamic Ü (JJ)[Ljava/lang/String; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: astore 21
      // 03b: aload 0
      // 03c: aload 21
      // 03e: ifnonnull 090
      // 041: getfield a/N3.z Z
      // 044: ifne 069
      // 047: goto 055
      // 04a: ldc2_w 6720540673671861886
      // 04d: lload 9
      // 04f: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: athrow
      // 055: new java/lang/IllegalStateException
      // 058: dup
      // 059: aconst_null
      // 05a: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 05d: athrow
      // 05e: ldc2_w 6720540673671861886
      // 061: lload 9
      // 063: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: athrow
      // 069: aload 0
      // 06a: getfield a/N3.Q La/jU;
      // 06d: lload 1
      // 06e: lload 15
      // 070: bipush 2
      // 071: anewarray 5
      // 074: dup_x2
      // 075: dup_x2
      // 076: pop
      // 077: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 07a: bipush 1
      // 07b: swap
      // 07c: aastore
      // 07d: dup_x2
      // 07e: dup_x2
      // 07f: pop
      // 080: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 083: bipush 0
      // 084: swap
      // 085: aastore
      // 086: ldc2_w 6719496313769725430
      // 089: lload 9
      // 08b: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: checkcast a/l0
      // 093: astore 22
      // 095: aload 22
      // 097: aload 21
      // 099: ifnonnull 0e8
      // 09c: ifnonnull 0d8
      // 09f: goto 0ad
      // 0a2: ldc2_w 6720540673671861886
      // 0a5: lload 9
      // 0a7: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: athrow
      // 0ad: aload 0
      // 0ae: lload 1
      // 0af: lload 13
      // 0b1: bipush 2
      // 0b2: anewarray 5
      // 0b5: dup_x2
      // 0b6: dup_x2
      // 0b7: pop
      // 0b8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0bb: bipush 1
      // 0bc: swap
      // 0bd: aastore
      // 0be: dup_x2
      // 0bf: dup_x2
      // 0c0: pop
      // 0c1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c4: bipush 0
      // 0c5: swap
      // 0c6: aastore
      // 0c7: ldc2_w 6726415749687385019
      // 0ca: lload 9
      // 0cc: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)La/l0; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: astore 22
      // 0d3: aload 21
      // 0d5: ifnull 17f
      // 0d8: aload 22
      // 0da: goto 0e8
      // 0dd: ldc2_w 6720540673671861886
      // 0e0: lload 9
      // 0e2: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: athrow
      // 0e8: aload 21
      // 0ea: ifnonnull 1f6
      // 0ed: lload 19
      // 0ef: bipush 1
      // 0f0: anewarray 5
      // 0f3: dup_x2
      // 0f4: dup_x2
      // 0f5: pop
      // 0f6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f9: bipush 0
      // 0fa: swap
      // 0fb: aastore
      // 0fc: ldc2_w 6719665517982763889
      // 0ff: lload 9
      // 101: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: ifeq 17f
      // 109: goto 117
      // 10c: ldc2_w 6720540673671861886
      // 10f: lload 9
      // 111: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: athrow
      // 117: aload 22
      // 119: ldc2_w 6723138299415841864
      // 11c: lload 9
      // 11e: invokedynamic E (Ljava/lang/Object;JJ)La/WA; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: bipush 0
      // 124: aload 22
      // 126: ldc2_w 6721467689873374944
      // 129: lload 9
      // 12b: invokedynamic E (Ljava/lang/Object;JJ)La/WA; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: lload 11
      // 132: bipush 3
      // 133: anewarray 5
      // 136: dup_x2
      // 137: dup_x2
      // 138: pop
      // 139: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 13c: bipush 2
      // 13d: swap
      // 13e: aastore
      // 13f: dup_x1
      // 140: swap
      // 141: bipush 1
      // 142: swap
      // 143: aastore
      // 144: dup_x1
      // 145: swap
      // 146: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 149: bipush 0
      // 14a: swap
      // 14b: aastore
      // 14c: ldc2_w 6720115808446467955
      // 14f: lload 9
      // 151: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: aload 22
      // 158: lload 17
      // 15a: bipush 1
      // 15b: anewarray 5
      // 15e: dup_x2
      // 15f: dup_x2
      // 160: pop
      // 161: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 164: bipush 0
      // 165: swap
      // 166: aastore
      // 167: ldc2_w 6722755174268805170
      // 16a: lload 9
      // 16c: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: goto 17f
      // 174: ldc2_w 6720540673671861886
      // 177: lload 9
      // 179: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: athrow
      // 17f: aload 22
      // 181: aload 0
      // 182: getfield a/N3.d J
      // 185: ldc2_w 6721497358527274689
      // 188: lload 9
      // 18a: invokedynamic ã (Ljava/lang/Object;JJJ)V bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: aload 22
      // 191: dload 3
      // 192: ldc2_w 6722936529496541501
      // 195: lload 9
      // 197: invokedynamic ã (Ljava/lang/Object;DJJ)V bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: aload 22
      // 19e: dload 5
      // 1a0: ldc2_w 6727118773823261236
      // 1a3: lload 9
      // 1a5: invokedynamic ã (Ljava/lang/Object;DJJ)V bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: aload 22
      // 1ac: aload 21
      // 1ae: ifnonnull 2ff
      // 1b1: dload 7
      // 1b3: ldc2_w 6723060395593538620
      // 1b6: lload 9
      // 1b8: invokedynamic ã (Ljava/lang/Object;DJJ)V bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: aload 0
      // 1be: getfield a/N3.this$0 La/R5;
      // 1c1: ldc2_w 6720051761262759835
      // 1c4: lload 9
      // 1c6: invokedynamic E (Ljava/lang/Object;JJ)La/II; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cb: aload 22
      // 1cd: ldc2_w 6726865428711997598
      // 1d0: lload 9
      // 1d2: invokedynamic E (Ljava/lang/Object;JJ)La/I8; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d7: dload 3
      // 1d8: dload 5
      // 1da: dload 7
      // 1dc: ldc2_w 6722975262948083986
      // 1df: lload 9
      // 1e1: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;DDDJJ)V bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: aload 22
      // 1e8: goto 1f6
      // 1eb: ldc2_w 6720540673671861886
      // 1ee: lload 9
      // 1f0: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f5: athrow
      // 1f6: ldc2_w 6723700821262364657
      // 1f9: lload 9
      // 1fb: invokedynamic E (Ljava/lang/Object;JJ)Z bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 200: ifeq 2f3
      // 203: aload 22
      // 205: sipush 17584
      // 208: ldc2_w 7345587513429728007
      // 20b: lload 9
      // 20d: lxor
      // 20e: invokedynamic b (IJ)I bsm=a/N3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 213: ldc2_w 6723700821262364657
      // 216: lload 9
      // 218: invokedynamic ã (Ljava/lang/Object;ZJJ)V bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21d: aload 0
      // 21e: getfield a/N3.this$0 La/R5;
      // 221: ldc2_w 6720051761262759835
      // 224: lload 9
      // 226: invokedynamic E (Ljava/lang/Object;JJ)La/II; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22b: aload 22
      // 22d: ldc2_w 6726865428711997598
      // 230: lload 9
      // 232: invokedynamic E (Ljava/lang/Object;JJ)La/I8; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 237: aload 0
      // 238: getfield a/N3.T I
      // 23b: ldc2_w 6723492607196893113
      // 23e: lload 9
      // 240: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;IJJ)V bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 245: aload 0
      // 246: getfield a/N3.this$0 La/R5;
      // 249: ldc2_w 6720051761262759835
      // 24c: lload 9
      // 24e: invokedynamic E (Ljava/lang/Object;JJ)La/II; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 253: aload 22
      // 255: ldc2_w 6726865428711997598
      // 258: lload 9
      // 25a: invokedynamic E (Ljava/lang/Object;JJ)La/I8; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25f: aload 0
      // 260: getfield a/N3.r F
      // 263: ldc2_w 6722828379440949654
      // 266: lload 9
      // 268: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;FJJ)V bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26d: aload 0
      // 26e: getfield a/N3.this$0 La/R5;
      // 271: ldc2_w 6720051761262759835
      // 274: lload 9
      // 276: invokedynamic E (Ljava/lang/Object;JJ)La/II; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27b: aload 22
      // 27d: ldc2_w 6726865428711997598
      // 280: lload 9
      // 282: invokedynamic E (Ljava/lang/Object;JJ)La/I8; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 287: aload 0
      // 288: getfield a/N3.n F
      // 28b: ldc2_w 6721275728966966707
      // 28e: lload 9
      // 290: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;FJJ)V bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 295: aload 0
      // 296: getfield a/N3.this$0 La/R5;
      // 299: ldc2_w 6720051761262759835
      // 29c: lload 9
      // 29e: invokedynamic E (Ljava/lang/Object;JJ)La/II; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a3: aload 22
      // 2a5: ldc2_w 6726865428711997598
      // 2a8: lload 9
      // 2aa: invokedynamic E (Ljava/lang/Object;JJ)La/I8; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2af: aload 0
      // 2b0: getfield a/N3.H Z
      // 2b3: ldc2_w 6723288788790040892
      // 2b6: lload 9
      // 2b8: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bd: aload 0
      // 2be: getfield a/N3.this$0 La/R5;
      // 2c1: ldc2_w 6720051761262759835
      // 2c4: lload 9
      // 2c6: invokedynamic E (Ljava/lang/Object;JJ)La/II; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cb: aload 22
      // 2cd: ldc2_w 6726865428711997598
      // 2d0: lload 9
      // 2d2: invokedynamic E (Ljava/lang/Object;JJ)La/I8; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d7: aload 0
      // 2d8: getfield a/N3.A Z
      // 2db: ldc2_w 6720893651508867762
      // 2de: lload 9
      // 2e0: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e5: goto 2f3
      // 2e8: ldc2_w 6720540673671861886
      // 2eb: lload 9
      // 2ed: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f2: athrow
      // 2f3: aload 22
      // 2f5: ldc2_w 6720809049127626231
      // 2f8: lload 9
      // 2fa: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ff: areturn
      // try (30 -> 35): 36 java/lang/RuntimeException
      // try (33 -> 45): 45 java/lang/RuntimeException
      // try (74 -> 78): 79 java/lang/RuntimeException
      // try (106 -> 109): 110 java/lang/RuntimeException
      // try (114 -> 130): 131 java/lang/RuntimeException
      // try (116 -> 182): 183 java/lang/RuntimeException
      // try (187 -> 226): 227 java/lang/RuntimeException
      // try (231 -> 314): 315 java/lang/RuntimeException
   }

   public void o() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/N3.c J
      // 003: ldc2_w 109062034619347
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 61120126167511
      // 00d: lxor
      // 00e: lstore 3
      // 00f: dup2
      // 010: ldc2_w 99501870060749
      // 013: lxor
      // 014: lstore 5
      // 016: dup2
      // 017: ldc2_w 19503896007680
      // 01a: lxor
      // 01b: lstore 7
      // 01d: dup2
      // 01e: ldc2_w 68178454988451
      // 021: lxor
      // 022: lstore 9
      // 024: dup2
      // 025: ldc2_w 29774908268715
      // 028: lxor
      // 029: lstore 11
      // 02b: pop2
      // 02c: ldc2_w 7164591281692986403
      // 02f: lload 1
      // 030: invokedynamic Ü (JJ)[Ljava/lang/String; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: astore 13
      // 037: aload 0
      // 038: aload 13
      // 03a: ifnonnull 075
      // 03d: getfield a/N3.z Z
      // 040: ifne 063
      // 043: goto 050
      // 046: ldc2_w 7165329056383150154
      // 049: lload 1
      // 04a: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: athrow
      // 050: new java/lang/IllegalStateException
      // 053: dup
      // 054: aconst_null
      // 055: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 058: athrow
      // 059: ldc2_w 7165329056383150154
      // 05c: lload 1
      // 05d: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: athrow
      // 063: aload 0
      // 064: sipush 17584
      // 067: ldc2_w 7345564636021794099
      // 06a: lload 1
      // 06b: lxor
      // 06c: invokedynamic b (IJ)I bsm=a/N3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: putfield a/N3.z Z
      // 074: aload 0
      // 075: getfield a/N3.b Ljava/util/List;
      // 078: invokeinterface java/util/List.size ()I 1
      // 07d: bipush 1
      // 07e: isub
      // 07f: istore 14
      // 081: iload 14
      // 083: iflt 1e1
      // 086: iload 14
      // 088: aload 0
      // 089: getfield a/N3.b Ljava/util/List;
      // 08c: invokeinterface java/util/List.size ()I 1
      // 091: if_icmplt 0a6
      // 094: aload 13
      // 096: ifnull 1d9
      // 099: goto 0a6
      // 09c: ldc2_w 7165329056383150154
      // 09f: lload 1
      // 0a0: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: athrow
      // 0a6: aload 0
      // 0a7: getfield a/N3.b Ljava/util/List;
      // 0aa: iload 14
      // 0ac: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0b1: checkcast a/l0
      // 0b4: astore 15
      // 0b6: aload 13
      // 0b8: ifnonnull 1dc
      // 0bb: aload 15
      // 0bd: ldc2_w 7166347197933986037
      // 0c0: lload 1
      // 0c1: invokedynamic E (Ljava/lang/Object;JJ)J bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: aload 0
      // 0c7: getfield a/N3.d J
      // 0ca: lcmp
      // 0cb: ifeq 1d9
      // 0ce: goto 0db
      // 0d1: ldc2_w 7165329056383150154
      // 0d4: lload 1
      // 0d5: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: athrow
      // 0db: aload 15
      // 0dd: lload 11
      // 0df: bipush 1
      // 0e0: anewarray 5
      // 0e3: dup_x2
      // 0e4: dup_x2
      // 0e5: pop
      // 0e6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e9: bipush 0
      // 0ea: swap
      // 0eb: aastore
      // 0ec: ldc2_w 7166767273696032069
      // 0ef: lload 1
      // 0f0: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: aload 13
      // 0f7: ifnonnull 156
      // 0fa: goto 107
      // 0fd: ldc2_w 7165329056383150154
      // 100: lload 1
      // 101: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: athrow
      // 107: ifne 1d9
      // 10a: goto 117
      // 10d: ldc2_w 7165329056383150154
      // 110: lload 1
      // 111: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: athrow
      // 117: aload 0
      // 118: getfield a/N3.B La/jR;
      // 11b: aload 15
      // 11d: ldc2_w 7167784863389938300
      // 120: lload 1
      // 121: invokedynamic E (Ljava/lang/Object;JJ)La/WA; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: lload 3
      // 127: dup2_x1
      // 128: pop2
      // 129: bipush 3
      // 12a: anewarray 5
      // 12d: dup_x1
      // 12e: swap
      // 12f: bipush 2
      // 130: swap
      // 131: aastore
      // 132: dup_x2
      // 133: dup_x2
      // 134: pop
      // 135: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 138: bipush 1
      // 139: swap
      // 13a: aastore
      // 13b: dup_x1
      // 13c: swap
      // 13d: bipush 0
      // 13e: swap
      // 13f: aastore
      // 140: ldc2_w 7168088107926697310
      // 143: lload 1
      // 144: invokedynamic Ü (Ljava/lang/Object;JJ)Z bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: goto 156
      // 14c: ldc2_w 7165329056383150154
      // 14f: lload 1
      // 150: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: athrow
      // 156: ifeq 1b2
      // 159: aload 15
      // 15b: ldc2_w 7167784863389938300
      // 15e: lload 1
      // 15f: invokedynamic E (Ljava/lang/Object;JJ)La/WA; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: bipush 0
      // 165: lload 5
      // 167: bipush 2
      // 168: anewarray 5
      // 16b: dup_x2
      // 16c: dup_x2
      // 16d: pop
      // 16e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 171: bipush 1
      // 172: swap
      // 173: aastore
      // 174: dup_x1
      // 175: swap
      // 176: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 179: bipush 0
      // 17a: swap
      // 17b: aastore
      // 17c: ldc2_w 7165070893514394310
      // 17f: lload 1
      // 180: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)La/WA; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: pop
      // 186: aload 13
      // 188: aload 15
      // 18a: lload 7
      // 18c: bipush 1
      // 18d: anewarray 5
      // 190: dup_x2
      // 191: dup_x2
      // 192: pop
      // 193: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 196: bipush 0
      // 197: swap
      // 198: aastore
      // 199: ldc2_w 7166488761457479311
      // 19c: lload 1
      // 19d: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: ifnull 1d9
      // 1a5: goto 1b2
      // 1a8: ldc2_w 7165329056383150154
      // 1ab: lload 1
      // 1ac: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: athrow
      // 1b2: aload 15
      // 1b4: lload 9
      // 1b6: bipush 1
      // 1b7: anewarray 5
      // 1ba: dup_x2
      // 1bb: dup_x2
      // 1bc: pop
      // 1bd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1c0: bipush 0
      // 1c1: swap
      // 1c2: aastore
      // 1c3: ldc2_w 7164814034158452073
      // 1c6: lload 1
      // 1c7: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: goto 1d9
      // 1cf: ldc2_w 7165329056383150154
      // 1d2: lload 1
      // 1d3: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d8: athrow
      // 1d9: iinc 14 -1
      // 1dc: aload 13
      // 1de: ifnull 081
      // 1e1: return
      // try (30 -> 35): 36 java/lang/RuntimeException
      // try (33 -> 45): 45 java/lang/RuntimeException
      // try (64 -> 71): 72 java/lang/RuntimeException
      // try (82 -> 92): 93 java/lang/RuntimeException
      // try (84 -> 113): 114 java/lang/RuntimeException
      // try (97 -> 119): 120 java/lang/RuntimeException
      // try (118 -> 155): 156 java/lang/RuntimeException
      // try (160 -> 202): 203 java/lang/RuntimeException
      // try (161 -> 221): 222 java/lang/RuntimeException
   }

   public void P() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/N3.c J
      // 03: ldc2_w 94970689460854
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 61388563079972
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w 200560401237847430
      // 13: lload 1
      // 14: invokedynamic Ü (JJ)[Ljava/lang/String; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: astore 5
      // 1b: aload 0
      // 1c: aload 5
      // 1e: ifnonnull 7a
      // 21: getfield a/N3.L Z
      // 24: ifeq 3f
      // 27: goto 34
      // 2a: ldc2_w 204185360306129391
      // 2d: lload 1
      // 2e: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: athrow
      // 34: return
      // 35: ldc2_w 204185360306129391
      // 38: lload 1
      // 39: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: aload 0
      // 40: sipush 11055
      // 43: ldc2_w 9104523991639796482
      // 46: lload 1
      // 47: lxor
      // 48: invokedynamic b (IJ)I bsm=a/N3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: putfield a/N3.L Z
      // 50: aload 0
      // 51: sipush 17584
      // 54: ldc2_w 7345517565938058390
      // 57: lload 1
      // 58: lxor
      // 59: invokedynamic b (IJ)I bsm=a/N3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: putfield a/N3.z Z
      // 61: aload 0
      // 62: lload 3
      // 63: bipush 1
      // 64: anewarray 5
      // 67: dup_x2
      // 68: dup_x2
      // 69: pop
      // 6a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6d: bipush 0
      // 6e: swap
      // 6f: aastore
      // 70: ldc2_w 203086233451601843
      // 73: lload 1
      // 74: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: aload 0
      // 7a: getfield a/N3.this$0 La/R5;
      // 7d: ldc2_w 200447357361475782
      // 80: lload 1
      // 81: invokedynamic E (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: aload 0
      // 87: invokeinterface java/util/List.remove (Ljava/lang/Object;)Z 2
      // 8c: pop
      // 8d: return
      // try (14 -> 19): 20 java/lang/RuntimeException
      // try (17 -> 25): 25 java/lang/RuntimeException
   }

   private l0 L(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = (Long)var1[1];
      var4 = c ^ var4;
      long var6 = var4 ^ 24020692442855L;
      long var8 = var4 ^ 111650332978266L;
      long var10 = var4 ^ 87151057896170L;
      long var12 = var4 ^ 29263381372633L;
      long var14 = var4 ^ 105060207081387L;
      long var16 = var4 ^ 126993483493676L;
      Uj var18 = b<"I">(b<"E">(this.this$0, -8140466523246149005L, var4), -8141934552627436223L, var4);
      I8 var19 = new I8();

      try {
         Object var20 = b<"I">(b<"E">(this.this$0, -8141604024667435190L, var4), this.w, var18, -8141980324629911028L, var4);
         b<"I">(b<"I">(var19, -8141401945683216770L, var4), this.a, -8141238790332278082L, var4);
         b<"I">(b<"E">(this.this$0, -8140698462479655457L, var4), var19, -8134140045632366460L, var4);
         WA var21 = b<"Ü">(new Object[]{var8, var19}, -8140353848434092460L, var4);
         l0 var22 = new l0(this.this$0, this, var2, var18, var21, b<"I">(var21, new Object[]{0}, -8133995870502697193L, var4), var10, var20, var19);
         b<"I">(this, new Object[]{var22, var6}, -8140798069196879423L, var4);
         this.b.add(var22);
         jU var10000 = this.Q;
         Object[] var10005 = new Object[]{null, var22, var14};
         var10005[0] = var2;
         b<"I">(var10000, var10005, -8141027662227649147L, var4);
         b<"I">(var22, new Object[]{var12}, -8140472399562240807L, var4);
         return var22;
      } catch (RuntimeException var23) {
         b<"I">(this.this$0, new Object[]{var19, var16}, -8140606267477514292L, var4);
         b<"I">(var18, -8133684535026902441L, var4);
         throw var23;
      }
   }

   private void l(Object[] var1) {
      long var3 = (Long)var1[1];
      l0 var2 = (l0)var1[0];
      var3 = c ^ var3;
      long var10001 = var3 ^ 76879798656006L;
      int var5 = (int)((var3 ^ 76879798656006L) >>> 48);
      int var6 = (int)((var3 ^ 76879798656006L) << 16 >>> 32);
      int var7 = (int)(var10001 << 48 >>> 48);
      b<"ã">(
         var2,
         new LH(
            (short)var5,
            this.U,
            var6,
            b<"E">(var2, 669570999420605582L, var3),
            b<"E">(var2, 672400101337100154L, var3),
            var7,
            b<"E">(var2, 673033546252200688L, var3),
            b<"E">(var2, 672178548690891049L, var3),
            b<"E">(var2, 672574602150015463L, var3)
         ),
         669005801480900986L,
         var3
      );
   }

   private void v(Object[] param1) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/N3.c J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 75830040943761
      // 17: lxor
      // 18: lstore 4
      // 1a: pop2
      // 1b: ldc2_w 8745928053904627217
      // 1e: lload 2
      // 1f: invokedynamic Ü (JJ)[Ljava/lang/String; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: astore 6
      // 26: aload 0
      // 27: getfield a/N3.b Ljava/util/List;
      // 2a: invokeinterface java/util/List.isEmpty ()Z 1
      // 2f: ifne 5b
      // 32: aload 0
      // 33: getfield a/N3.b Ljava/util/List;
      // 36: invokeinterface java/util/List.getLast ()Ljava/lang/Object; 1
      // 3b: checkcast a/l0
      // 3e: lload 4
      // 40: bipush 1
      // 41: anewarray 5
      // 44: dup_x2
      // 45: dup_x2
      // 46: pop
      // 47: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4a: bipush 0
      // 4b: swap
      // 4c: aastore
      // 4d: ldc2_w 8745131288506099547
      // 50: lload 2
      // 51: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: aload 6
      // 58: ifnull 26
      // 5b: lload 2
      // 5c: lconst_0
      // 5d: lcmp
      // 5e: iflt 56
      // 61: return
   }

   private void o(Object[] param1) {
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
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast a/l0
      // 011: astore 2
      // 012: pop
      // 013: getstatic a/N3.c J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: lload 3
      // 01a: dup2
      // 01b: ldc2_w 42792164971115
      // 01e: lxor
      // 01f: lstore 5
      // 021: dup2
      // 022: ldc2_w 21252219430909
      // 025: lxor
      // 026: lstore 7
      // 028: dup2
      // 029: ldc2_w 94464321475115
      // 02c: lxor
      // 02d: lstore 9
      // 02f: dup2
      // 030: ldc2_w 136022618938309
      // 033: lxor
      // 034: lstore 11
      // 036: pop2
      // 037: ldc2_w 7346716164571908794
      // 03a: lload 3
      // 03b: invokedynamic Ü (JJ)[Ljava/lang/String; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: astore 13
      // 042: aload 0
      // 043: getfield a/N3.this$0 La/R5;
      // 046: aload 13
      // 048: ifnonnull 112
      // 04b: dup
      // 04c: ldc2_w 7341765012068078850
      // 04f: lload 3
      // 050: invokedynamic E (Ljava/lang/Object;JJ)I bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: aload 2
      // 056: ldc2_w 7346967870059036103
      // 059: lload 3
      // 05a: invokedynamic E (Ljava/lang/Object;JJ)La/LH; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: lload 9
      // 061: bipush 1
      // 062: anewarray 5
      // 065: dup_x2
      // 066: dup_x2
      // 067: pop
      // 068: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 06b: bipush 0
      // 06c: swap
      // 06d: aastore
      // 06e: ldc2_w 7344135057402809391
      // 071: lload 3
      // 072: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: iadd
      // 078: ldc2_w 7341765012068078850
      // 07b: lload 3
      // 07c: invokedynamic ã (Ljava/lang/Object;IJJ)V bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: aload 0
      // 082: lload 3
      // 083: lconst_1
      // 084: lcmp
      // 085: ifle 10f
      // 088: getfield a/N3.b Ljava/util/List;
      // 08b: aload 2
      // 08c: invokeinterface java/util/List.remove (Ljava/lang/Object;)Z 2
      // 091: pop
      // 092: aload 0
      // 093: getfield a/N3.Q La/jU;
      // 096: aload 2
      // 097: ldc2_w 7344055311839954357
      // 09a: lload 3
      // 09b: invokedynamic E (Ljava/lang/Object;JJ)J bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: lload 5
      // 0a2: bipush 2
      // 0a3: anewarray 5
      // 0a6: dup_x2
      // 0a7: dup_x2
      // 0a8: pop
      // 0a9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ac: bipush 1
      // 0ad: swap
      // 0ae: aastore
      // 0af: dup_x2
      // 0b0: dup_x2
      // 0b1: pop
      // 0b2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b5: bipush 0
      // 0b6: swap
      // 0b7: aastore
      // 0b8: ldc2_w 7344663026060670299
      // 0bb: lload 3
      // 0bc: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: aload 2
      // 0c2: if_acmpne 10e
      // 0c5: goto 0d2
      // 0c8: ldc2_w 7343442941765398227
      // 0cb: lload 3
      // 0cc: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: athrow
      // 0d2: aload 0
      // 0d3: getfield a/N3.Q La/jU;
      // 0d6: aload 2
      // 0d7: ldc2_w 7344055311839954357
      // 0da: lload 3
      // 0db: invokedynamic E (Ljava/lang/Object;JJ)J bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: lload 7
      // 0e2: bipush 2
      // 0e3: anewarray 5
      // 0e6: dup_x2
      // 0e7: dup_x2
      // 0e8: pop
      // 0e9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ec: bipush 1
      // 0ed: swap
      // 0ee: aastore
      // 0ef: dup_x2
      // 0f0: dup_x2
      // 0f1: pop
      // 0f2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f5: bipush 0
      // 0f6: swap
      // 0f7: aastore
      // 0f8: ldc2_w 7347311391913425797
      // 0fb: lload 3
      // 0fc: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: goto 10e
      // 104: ldc2_w 7343442941765398227
      // 107: lload 3
      // 108: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: athrow
      // 10e: aload 0
      // 10f: getfield a/N3.this$0 La/R5;
      // 112: aload 2
      // 113: ldc2_w 7347532801999910963
      // 116: lload 3
      // 117: invokedynamic E (Ljava/lang/Object;JJ)La/I8; bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: lload 11
      // 11e: bipush 2
      // 11f: anewarray 5
      // 122: dup_x2
      // 123: dup_x2
      // 124: pop
      // 125: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 128: bipush 1
      // 129: swap
      // 12a: aastore
      // 12b: dup_x1
      // 12c: swap
      // 12d: bipush 0
      // 12e: swap
      // 12f: aastore
      // 130: ldc2_w 7345311011952774437
      // 133: lload 3
      // 134: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/N3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: return
      // try (39 -> 105): 106 java/lang/RuntimeException
      // try (43 -> 136): 137 java/lang/RuntimeException
   }

   private jR e(Object[] var1) {
      return this.B;
   }

   static {
      a();
      long var0 = c ^ 44710847477317L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[12];
      int var5 = 0;
      String var6 = "ÞA5¾\u0080Ks\u0097òÚbJE×Ì¯Æs\u009b*\u0093\u0015I\u001eR/\u008f7\u0097\u0012^¡fÉð«\u0017\u0003øX«¸\fÙ¬\tå!M©:\u0082\u00ad\u001dIr\u008c\u0093Û°È2ý,ÅßÊ{\u0087vêëp?È\u000bÃÔRÂ";
      int var7 = "ÞA5¾\u0080Ks\u0097òÚbJE×Ì¯Æs\u009b*\u0093\u0015I\u001eR/\u008f7\u0097\u0012^¡fÉð«\u0017\u0003øX«¸\fÙ¬\tå!M©:\u0082\u00ad\u001dIr\u008c\u0093Û°È2ý,ÅßÊ{\u0087vêëp?È\u000bÃÔRÂ"
         .length();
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
                     e = var8;
                     f = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "ôú©5²8i\fD&\u001aS£ g=";
                  var7 = "ôú©5²8i\fD&\u001aS£ g=".length();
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

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 745;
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
         throw new RuntimeException("a/N3", var15);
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
         throw new RuntimeException("a/N3" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 6;
         case 1 -> 31;
         case 2 -> 26;
         case 3 -> 10;
         case 4 -> 18;
         case 5 -> 28;
         case 6 -> 33;
         case 7 -> 51;
         case 8 -> 53;
         case 9 -> 56;
         case 10 -> 19;
         case 11 -> 9;
         case 12 -> 7;
         case 13 -> 22;
         case 14 -> 60;
         case 15 -> 59;
         case 16 -> 62;
         case 17 -> 40;
         case 18 -> 3;
         case 19 -> 50;
         case 20 -> 41;
         case 21 -> 25;
         case 22 -> 20;
         case 23 -> 63;
         case 24 -> 30;
         case 25 -> 42;
         case 26 -> 46;
         case 27 -> 27;
         case 28 -> 29;
         case 29 -> 47;
         case 30 -> 14;
         case 31 -> 21;
         case 32 -> 55;
         case 33 -> 24;
         case 34 -> 57;
         case 35 -> 12;
         case 36 -> 52;
         case 37 -> 36;
         case 38 -> 11;
         case 39 -> 48;
         case 40 -> 39;
         case 41 -> 5;
         case 42 -> 49;
         case 43 -> 32;
         case 44 -> 38;
         case 45 -> 58;
         case 46 -> 0;
         case 47 -> 8;
         case 48 -> 45;
         case 49 -> 43;
         case 50 -> 35;
         case 51 -> 16;
         case 52 -> 44;
         case 53 -> 61;
         case 54 -> 34;
         case 55 -> 1;
         case 56 -> 2;
         case 57 -> 15;
         case 58 -> 13;
         case 59 -> 23;
         case 60 -> 4;
         case 61 -> 54;
         case 62 -> 17;
         default -> 37;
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
      h[0] = "\u0010_G{";
      h[1] = "\u0003F&Ue}vf-Zt2\u000b~>]}{c";
      h[2] = "ARE,";
      h[3] = "^\f\\F";
      h[4] = "\u0010\u0010MU";
      h[5] = "K&\u001e:";
      h[6] = int.class;
      j[6] = "java/lang/Integer";
      h[7] = void.class;
      j[7] = "java/lang/Void";
      h[8] = "=\u0018\u000f,\u0018nH8\u0004#\t!)6\u000f(\r{]";
      h[9] = "Q\u0014hB\u0001";
      h[10] = "!\u0006c#";
      h[11] = boolean.class;
      j[11] = "java/lang/Boolean";
      h[12] = "\u0017\u0019'#";
      h[13] = "\u0013vff\u000f\u001efVmi\u001eQ\u0007Xfb\u001a\u000bs";
      h[14] = "U@,G";
      h[15] = "D\u0013l(\u000eY13g'\u001f\u0016P=l,\u001bL$";
      h[16] = "/q\u0011&";
      h[17] = "\u0001BB\u001c";
      h[18] = "..\u0006\u00181\r%!\u0017WP\u0003.*\u0013\r";
      h[19] = "\u0013b !";
      h[20] = ":aAD\u001blOAJK\n#.OA@\u000eyZ";
      h[21] = "\n7^7`3\u007f\u0017U8q|\u001e\u0019^3u&j";
      h[22] = "i9K=x\u0004\u001c\u0019@2iK}\u0017K9m\u0011\t";
      h[23] = "\u0013J\u007f\u00137`fjt\u001c&/\u0007d\u007f\u0017\"us";
      h[24] = "(24 \u00197#=%oe.,'+,R\u001e:0'1C2-=";
      h[25] = "M\u001bE{`A8;Ntq\u000eY5E\u007fuT-";
      h[26] = "!X\u00049\u0017\u0016?P\u001evu\n8M";
      h[27] = "|QKq\u001d\u000f\tq@~\f@h\u007fKu\b\u001a\u001c";
      h[28] = "r\u0001\t:";
      h[29] = "v =3";
      h[30] = "\u001b^\u000b\f\u0015;\u0010Q\u001aCh#\u0003V\u0013\n";
      h[31] = "`\u0017\u000f*59\u00157\u0004%$vt9\u000f. ,\u0000";
      h[32] = "\u000e\u0019OIA\u000b{9DFPD\u001a7OMT\u001en";
      h[33] = "Fz\u0005D\u0018Q3Z\u000eK\t\u001eRT\u0005@\rD&";
      h[34] = "\\a\fi@\u0016)A\u0007fQYHO\fmU\u0003<";
      h[35] = "]WJL\u0005";
      h[36] = "!\u0005\u0003M\r3T%\bB\u001c|5+\u0003I\u0018&A";
      h[37] = "l[\u001dC";
      h[38] = double.class;
      j[38] = "java/lang/Double";
      h[39] = float.class;
      j[39] = "java/lang/Float";
      h[40] = long.class;
      j[40] = "java/lang/Long";
      h[41] = "\u000bI\u001aVB\u0002~i\u0011YSM\u001fg\u001aRW\u0017k";
      h[42] = "G:c3wL2\u001ah<f\u0003S\u0014c7bY'";
      h[43] = "U\u001f)\u001a2G ?\"\u0015#\bA1)\u001e'R5";
      h[44] = "|1<+,\u0016\t\u00117$=Yh\u001f</9\u0003\u001c";
      h[45] = "W.eq*W\"\u000en~;\u0018C\u0000eu?B7";
      h[46] = "\u001b<\u0016Y)bn\u001c\u001dV8-\u000f\u0012\u0016]<w{";
      h[47] = "\u000f\u001du>\u0013Cz=~1\u0002\f\u001b3u:\u0006Vo";
      h[48] = "czb\u0017e5\u0016Zi\u0018tzwTb\u0013p \u0003";
      h[49] = "\u001a68w\u007f\u001ao\u00163xnU\u000e\u00188sj\u000fz";
      h[50] = "d\u0010LN\u0000$6\u0013CK=\u001b\u0006\u0013\u0016\u0011\u0003=h\u000b\u0019\u001aVD~\u001bC\u0012X;~\tM\f=";
      h[51] = "\u0015\u0018\u0016\\DT^A\u001e\u0013(F/\u001f\u000f\u001c\u0010\u001bOM\f\u0013\u0015";
      h[52] = "\u0012\u0014l&o\u0010\u0002\u000bi\u001fLq\u0018T}du\u000e\u0018\u0007*m";
      h[53] = "\u000f\\/Eo0\u0018V%\u0014W\rcL{\u001ai0\rTt\u0011<IYXu\u0002;;\u0012\u0001}MW";
      h[54] = "/\u0014v\f,W?\u000bs5\u00136<[s\u000e-K!\u0016`5";
      h[55] = "tEgHf\u0006<\f#\u0006\u000b\u0005NF9\u001d0\u0004uD9\u001fk`r\r#\u0005o\n-\u0018<\u0019\u000b";
      h[56] = ".\u0019KT\nDfP\u000f\u001agr\u0014\u001a\u0015\u0001\\F/\u0018\u0015\u0003\u0007\"$\u001d\u001eX\\X~[\u001a\u000bg\u001edY\u0006\f\rAqF\u001ah";
      h[57] = "d7\u000f.\u0007Y5hQ;\u007f\b\rwR-A\u001fco]&\u0014fd7\u000f.\u0007Y5hQ;\u007f";
      h[58] = "\u0002)q+l/Ipyd\u0000<8=\u007f3>$V%p8k]\u0004<b%d7[)}9\u0000";
      h[59] = "Z![\u0002O@\u0011xSM#p`\u007f\u000e\u0017OS\r\"\u000f\u0006Z";
      h[60] = "\u001cd0{\u0012vHv9<+9v#-\u007fZ,\u001c|8`FH";
      h[61] = "\u001b?JuUOJ`\u0014`-9r\u007f\u0017v\u0013\t\u001cg\u0018}Fp\u001b?JuUOJ`\u0014`-";
      h[62] = "5ddW\u0011\n8xnO,/\u0005mqZ\u0012\u0015ku~QGl9llLH\u0006fysP,";
      h[63] = "/\u001a[~E)dCS1)#\u0015\u0006K=\u0015>w\u0018Q<N";
      h[64] = "\u00025M\u000f2)IlE@^087L\r3fC7\u0017\n3";
      h[65] = ".\tNw^s9\u0003D&fcB\u0007\u000e=\u0006o~\u0018\u00125\u0017\n-\u0019\r/\u000362\u0005\u0005>f";
      h[66] = "\u001bzE\u0005'4\u0005m\u0014\t^?x~V\u00130`\u001e}U\u001b2^";
      h[67] = "+\u0018\u0011\u0003/G`A\u0019LCW\u0011\u0017\u0001\u0011?\f/C\u0013\u0018x";
      h[68] = "\u0006YpV%)N\u00104\u0018H,<Z.\u0003s+\u0007X.\u0001(O\f]%Zs5V\u001b!\tHsL\u0019=\u000e\",Y\u0006!j";
      h[69] = "ff^\t0|-?VF\\t\\o\u000f\r7s$y\r\u00156";
      h[70] = "]fgg \r\u001ck'a\u00194cg.`wU\u0005d-huk\tv:x U]d3?\u0019\u0007Yv<ya\u0011[n=\u0004";
      h[71] = "#E\u0013T3`h\u001c\u001b\u001b_U\u0019Q\u001dLakwI\u0012G4\u0012%P\u0000Z;xzE\u001fF_";
      h[72] = "{\u0004\r/]?0]\u0005`1\u0002A\u001a^;S|'X\\1V";
      h[73] = "\u0010q\u001fn\u0007\u0005Dc\u0016)>~z`\t\u007fB\u0002D4\u001bv\u0005;";
      h[74] = "\u0000eH\r5XH,\fCXr:f\u0016XcZ\u0001d\u0016Z8>@<\u000f\u0000:EV%JIX\u0002J%\u0005U2]_:\u00191";
      h[75] = "Z(\u000eEw-\b+\u0001@J<8+T\u001at4V3[\u0011!M\u0004'\f\u0011.7ZfW\u0000J";
      h[76] = "Y\u0014F\\p{\u0012MN\u0013\u001cdc\u0018\u001c\u001bxq\\ICEm";
      h[77] = "MikT4r]vnm7\u0013\u0018r \u000epuY\u007f`\b";
      h[78] = "|-L`33!,]uR=G,Bt;<*l\\s4^";
      h[79] = "\u001d3\u0011zaiVj\u00195\r]'-Bno*Ao@dj";
      h[80] = "4\u0015,N[\u00019\t&Vf6\u0004\u001c9CX\u001ej\u00046H\rghW'O\u001b\u001f~U?Nf";
      h[81] = "I1\u001a&Y+\u0002h\u0012i56s%\u0014>\u000b \u001d=\u001b5^YO$\t(Q3\u00101\u001645";
      h[82] = "=kpf*'*az7\u0012 Q{$9,'?c+2y^mz9/v42o&3\u0012";
      h[83] = "i\u0003 <tD)\u001d'3\u0016TVWd<&\u0012,\r\"8u)j\u0017 $rC5\u0002?8\u0016";
      h[84] = "okp@GlbwzXzo_beMDs1zjF\u0011\nccx[\u001e`<vgGz";
      h[85] = "g,bSj},uj\u001c\u0006H]8lK8v3 c@m\u000fmu`\u001c=u73dO\u0006";
      h[86] = "3v\u0016m\u0003k-aGazpP{\r~\u0019h; \rf\u0000\u0001";
      h[87] = "\u0016D\u001c`l*DG\u0013eQ\ttGF?o3\u001a_I4:JHF[)5 \u0017SD5Q";
      h[88] = "\u0019t\u007f\u001fsY\tkz&n8H<8\u001ac^\u0000u|T";
      h[89] = "Z|,\nO2Mv&[w/6lxUI2Xtw^\u001cK\nmeC\u0013!Uxz_w";
      h[90] = "\u0002/x@UB\u00120}yO#\u0018:dGQM\u00005o\u0012(\u001f\u0019'r\u001dB@\f8ny";
      h[91] = "\u007f+\u0013}q3.tMh\tp\u0016kN~7uxsAub\f*jShmfu\u007fLt\t";
      h[92] = "O\b0\rr9_\u001754AXN\u0003&H6f\u001a\u0011/\u000f";
      h[93] = "\u00135\u001c$:ZXl\u0014kVn)!\u0012<hQG9\u001d7=(\u0015 \u000f*2BJ5\u00106V";
      h[94] = " \u0012bgQd0\rg^h\u0005:\u0007~`Uk\"\bu5,9;\u001ah:Ff.\u0005t^";
      h[95] = "]o9\nR\u0003\f0g\u001f*z4/d\t\u0014EZ7k\u0002A<]o9\nR\u0003\f0g\u001f*";
      h[96] = "\u0005`faTdM)\"/9k?c84\u0002f\u0004a86Y\u0002E9!l[yS d%9>O +9SaZ?7]";
      h[97] = "0~y\b(B{'qGDs\njw\u0010zIdrx\u001b/06kj\u0006 Zi~u\u001aD";
      h[98] = "!(dadqia /\tS\u001b+:42s ):6i\u0017bkdalu|qe:\tn`,d8kpz-?]pl',=?nv&wXayojt2>lpv\u0010";
      h[99] = "UJN'\u0019D\u001e\u0013Fhu\u007foV^dIS\rHDe\u0012";
      h[100] = "+Yp\u0011|h`\u0000x^\u0010E\u0011U*Vtb.\u0004u\ba";
      h[101] = "REC\u00137C\u0019\u001cK\\[@hYSPgT\nGIQ<";
      h[102] = "]>\u0004\u0010\u0015>\u0015w@^x\u0004g=ZEC<\\?ZG\u0018XW:Q\u001cC\"\r|UOxd\u0017~IH\u0012;\u0002aU,";
      h[103] = "}yW]'8cn\u0006Q^\u0019\u001efXH`+p~WC5R\"gE^:8}rZB^";
      h[104] = "J\f*3\u0010DJW-3-{-\u001729\u0013FC\u000f=2F?\u001dZ>n\u0016EG\u001c:=-";
      h[105] = "dp|KM;toyrJZ3}:\u001eT m<a\u000f";
      h[106] = "\u0018!^W%n\u001a!\\\fA\f#xU\u0005z1\u0018zU\u0007!U";
      h[107] = "u\u001e'\u001cg$=WcR\n\u000fO\u001dyI1&t\u001fyKjBs[&Ln8-\u001a}]\n~?^jD`!*Av ";
      h[108] = "\u0006\u001c\u001a}?aME\u00122SC<IMkc(F\u0013\u000bo0";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4], false, N3.class.getClassLoader());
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
            var12 = b(1328143831723163L, 0L);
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
            var23 = b(1328143831723163L, 0L);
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
            var23 = b(1328143831723163L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'E' && var8 != 227 && var8 != 199 && var8 != 237) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'I') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 220) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'E') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 227) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 199) {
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
         throw new RuntimeException("a/N3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
