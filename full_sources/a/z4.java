package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.VarHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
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

class z4 {
   private static final jR[] r;
   private static final My[] x;
   private static final t5[] H;
   private static final VarHandle e;
   private static final VarHandle u;
   private final LH m;
   private final Uj Y;
   private final ld X;
   private final jU<Nn> L;
   private final List<Nn> k;
   private final List<vr> a;
   private final wx y;
   long h;
   private final i2 o;
   private final CFF G;
   private yw b;
   private byte[] t;
   private final WE U;
   private long[] f;
   private long[] D;
   private int N;
   private static final long c = odd.AT(MethodHandles.lookup().lookupClass());
   private static final long[] d;
   private static final ConcurrentMap g;
   private static final Map i = new HashMap(13);
   private static final long[] j;
   private static final ConcurrentMap l;
   private static final Map n;
   private static final Object[] p = new Object[249];
   private static final String[] q = new String[249];

   z4(LH var1, yw var2, Uj var3, ld var4, long var5, WA var7, CFF var8) {
      var5 = c ^ var5;
      long var9 = var5 ^ 98391335493955L;
      long var11 = var5 ^ 22116277039673L;
      long var13 = var5 ^ 127518133990527L;
      long var15 = var5 ^ 21924305511641L;
      super();
      this.L = new jU<>();
      this.k = new ArrayList<>();
      this.a = new ArrayList<>();
      this.y = new wx(var13);
      this.o = c<"È">("", 2037408898458332482L, var5);
      this.t = new byte[a<"r">(27698, 5412621573535569117L ^ var5)];
      this.U = new WE(var9);
      this.f = new long[a<"r">(30872, 3132953464773640314L ^ var5)];
      this.D = new long[a<"r">(30872, 3132953464773640314L ^ var5)];
      this.m = var1;
      this.b = var2;
      this.Y = var3;
      this.X = var4;
      this.G = var8;
      Nn var17 = new Nn(this, 1L, null, var11, null, var7, null);
      jU var10000 = this.L;
      Object[] var10005 = new Object[]{null, var17, var15};
      var10005[0] = 1L;
      c<"I">(var10000, var10005, 2043312009602370360L, var5);
      this.k.add(var17);
   }

   void X(Object[] param1) {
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
      // 0c: getstatic a/z4.c J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -1142236922425003809
      // 15: lload 2
      // 16: invokedynamic È (JJ)[Ljava/lang/String; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 0
      // 1c: aload 1
      // 1d: bipush 1
      // 1e: aaload
      // 1f: checkcast a/yw
      // 22: putfield a/z4.b La/yw;
      // 25: bipush 0
      // 26: istore 6
      // 28: astore 5
      // 2a: iload 6
      // 2c: aload 0
      // 2d: getfield a/z4.k Ljava/util/List;
      // 30: invokeinterface java/util/List.size ()I 1
      // 35: if_icmpge 5c
      // 38: aload 0
      // 39: getfield a/z4.k Ljava/util/List;
      // 3c: iload 6
      // 3e: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 43: checkcast a/Nn
      // 46: ldc2_w -1140212892703711821
      // 49: lload 2
      // 4a: invokedynamic k (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: invokeinterface java/util/List.clear ()V 1
      // 54: aload 5
      // 56: iinc 6 1
      // 59: ifnull 2a
      // 5c: lload 2
      // 5d: ldc2_w -6524724379764211763
      // 60: lcmp
      // 61: ifle 54
      // 64: return
   }

   void u(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 6
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 2
      // 016: dup
      // 017: bipush 1
      // 018: aaload
      // 019: checkcast java/lang/Long
      // 01c: invokevirtual java/lang/Long.longValue ()J
      // 01f: lstore 4
      // 021: pop
      // 022: getstatic a/z4.c J
      // 025: lload 4
      // 027: lxor
      // 028: lstore 4
      // 02a: lload 4
      // 02c: dup2
      // 02d: ldc2_w 111791353966706
      // 030: lxor
      // 031: lstore 7
      // 033: dup2
      // 034: ldc2_w 58844255146374
      // 037: lxor
      // 038: lstore 9
      // 03a: dup2
      // 03b: ldc2_w 15113915477053
      // 03e: lxor
      // 03f: lstore 11
      // 041: dup2
      // 042: ldc2_w 33083467811876
      // 045: lxor
      // 046: lstore 13
      // 048: dup2
      // 049: ldc2_w 33037777617555
      // 04c: lxor
      // 04d: lstore 15
      // 04f: dup2
      // 050: ldc2_w 70279208977947
      // 053: lxor
      // 054: lstore 17
      // 056: dup2
      // 057: ldc2_w 89193596933161
      // 05a: lxor
      // 05b: dup2
      // 05c: bipush 32
      // 05e: lushr
      // 05f: lstore 19
      // 061: dup2
      // 062: bipush 32
      // 064: lshl
      // 065: bipush 32
      // 067: lushr
      // 068: l2i
      // 069: istore 21
      // 06b: pop2
      // 06c: dup2
      // 06d: ldc2_w 61894312053078
      // 070: lxor
      // 071: lstore 22
      // 073: dup2
      // 074: ldc2_w 81114909953019
      // 077: lxor
      // 078: lstore 24
      // 07a: dup2
      // 07b: ldc2_w 78760223366744
      // 07e: lxor
      // 07f: lstore 26
      // 081: dup2
      // 082: ldc2_w 8555138702480
      // 085: lxor
      // 086: lstore 28
      // 088: dup2
      // 089: ldc2_w 60036051999324
      // 08c: lxor
      // 08d: lstore 30
      // 08f: dup2
      // 090: ldc2_w 14016426387815
      // 093: lxor
      // 094: lstore 32
      // 096: dup2
      // 097: ldc2_w 73092717940907
      // 09a: lxor
      // 09b: lstore 34
      // 09d: dup2
      // 09e: ldc2_w 15779426902835
      // 0a1: lxor
      // 0a2: lstore 36
      // 0a4: dup2
      // 0a5: ldc2_w 41562649656140
      // 0a8: lxor
      // 0a9: lstore 38
      // 0ab: dup2
      // 0ac: ldc2_w 132682841832029
      // 0af: lxor
      // 0b0: lstore 40
      // 0b2: dup2
      // 0b3: ldc2_w 64316458972431
      // 0b6: lxor
      // 0b7: lstore 42
      // 0b9: dup2
      // 0ba: ldc2_w 107145550557676
      // 0bd: lxor
      // 0be: lstore 44
      // 0c0: dup2
      // 0c1: ldc2_w 85576382300660
      // 0c4: lxor
      // 0c5: dup2
      // 0c6: bipush 48
      // 0c8: lushr
      // 0c9: l2i
      // 0ca: istore 46
      // 0cc: dup2
      // 0cd: bipush 16
      // 0cf: lshl
      // 0d0: bipush 48
      // 0d2: lushr
      // 0d3: l2i
      // 0d4: istore 47
      // 0d6: dup2
      // 0d7: bipush 32
      // 0d9: lshl
      // 0da: bipush 32
      // 0dc: lushr
      // 0dd: l2i
      // 0de: istore 48
      // 0e0: pop2
      // 0e1: dup2
      // 0e2: ldc2_w 29082173333429
      // 0e5: lxor
      // 0e6: lstore 49
      // 0e8: pop2
      // 0e9: ldc2_w 3310038304441920789
      // 0ec: lload 4
      // 0ee: invokedynamic È (JJ)[Ljava/lang/String; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: astore 57
      // 0f5: iload 6
      // 0f7: aload 0
      // 0f8: getfield a/z4.t [B
      // 0fb: arraylength
      // 0fc: if_icmple 11f
      // 0ff: aload 0
      // 100: iload 6
      // 102: bipush 2
      // 103: aload 0
      // 104: getfield a/z4.t [B
      // 107: arraylength
      // 108: imul
      // 109: invokestatic java/lang/Math.max (II)I
      // 10c: newarray 8
      // 10e: putfield a/z4.t [B
      // 111: goto 11f
      // 114: ldc2_w 3309252268494296115
      // 117: lload 4
      // 119: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: athrow
      // 11f: aload 0
      // 120: getfield a/z4.U La/WE;
      // 123: lload 2
      // 124: iload 6
      // 126: i2l
      // 127: lload 24
      // 129: bipush 3
      // 12a: anewarray 4
      // 12d: dup_x2
      // 12e: dup_x2
      // 12f: pop
      // 130: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 133: bipush 2
      // 134: swap
      // 135: aastore
      // 136: dup_x2
      // 137: dup_x2
      // 138: pop
      // 139: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 13c: bipush 1
      // 13d: swap
      // 13e: aastore
      // 13f: dup_x2
      // 140: dup_x2
      // 141: pop
      // 142: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 145: bipush 0
      // 146: swap
      // 147: aastore
      // 148: ldc2_w 3311033437259800614
      // 14b: lload 4
      // 14d: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/foreign/MemorySegment; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: getstatic java/lang/foreign/ValueLayout.JAVA_BYTE Ljava/lang/foreign/ValueLayout$OfByte;
      // 155: lconst_0
      // 156: aload 0
      // 157: getfield a/z4.t [B
      // 15a: bipush 0
      // 15b: iload 6
      // 15d: invokestatic java/lang/foreign/MemorySegment.copy (Ljava/lang/foreign/MemorySegment;Ljava/lang/foreign/ValueLayout;JLjava/lang/Object;II)V
      // 160: lconst_0
      // 161: lstore 58
      // 163: lload 58
      // 165: iload 6
      // 167: i2l
      // 168: lcmp
      // 169: ifge 351
      // 16c: iload 6
      // 16e: aload 57
      // 170: ifnonnull 1e7
      // 173: i2l
      // 174: lload 58
      // 176: lsub
      // 177: aload 57
      // 179: ifnonnull 359
      // 17c: goto 18a
      // 17f: ldc2_w 3309252268494296115
      // 182: lload 4
      // 184: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: athrow
      // 18a: sipush 32670
      // 18d: ldc2_w 4318718588679625584
      // 190: lload 4
      // 192: lxor
      // 193: invokedynamic r (IJ)J bsm=a/z4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: lcmp
      // 199: ifge 1be
      // 19c: goto 1aa
      // 19f: ldc2_w 3309252268494296115
      // 1a2: lload 4
      // 1a4: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: athrow
      // 1aa: new java/lang/IllegalArgumentException
      // 1ad: dup
      // 1ae: aconst_null
      // 1af: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 1b2: athrow
      // 1b3: ldc2_w 3309252268494296115
      // 1b6: lload 4
      // 1b8: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: athrow
      // 1be: aload 0
      // 1bf: lload 58
      // 1c1: sipush 2624
      // 1c4: ldc2_w 8438348161906994858
      // 1c7: lload 4
      // 1c9: lxor
      // 1ca: invokedynamic r (IJ)J bsm=a/z4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: ladd
      // 1d0: bipush 1
      // 1d1: anewarray 4
      // 1d4: dup_x2
      // 1d5: dup_x2
      // 1d6: pop
      // 1d7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1da: bipush 0
      // 1db: swap
      // 1dc: aastore
      // 1dd: ldc2_w 3310094429546190374
      // 1e0: lload 4
      // 1e2: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e7: istore 60
      // 1e9: iload 60
      // 1eb: lload 4
      // 1ed: lconst_0
      // 1ee: lcmp
      // 1ef: ifle 24a
      // 1f2: aload 57
      // 1f4: ifnonnull 24a
      // 1f7: sipush 12044
      // 1fa: ldc2_w 1365428239130519104
      // 1fd: lload 4
      // 1ff: lxor
      // 200: invokedynamic r (IJ)I bsm=a/z4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 205: if_icmplt 24d
      // 208: goto 216
      // 20b: ldc2_w 3309252268494296115
      // 20e: lload 4
      // 210: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 215: athrow
      // 216: iload 60
      // 218: ldc2_w -4709838873179087469
      // 21b: lload 4
      // 21d: lcmp
      // 21e: ifge 297
      // 221: aload 57
      // 223: ifnonnull 297
      // 226: goto 234
      // 229: ldc2_w 3309252268494296115
      // 22c: lload 4
      // 22e: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 233: athrow
      // 234: i2l
      // 235: iload 6
      // 237: i2l
      // 238: lload 58
      // 23a: lsub
      // 23b: lcmp
      // 23c: goto 24a
      // 23f: ldc2_w 3309252268494296115
      // 242: lload 4
      // 244: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 249: athrow
      // 24a: ifle 261
      // 24d: new java/lang/IllegalArgumentException
      // 250: dup
      // 251: aconst_null
      // 252: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 255: athrow
      // 256: ldc2_w 3309252268494296115
      // 259: lload 4
      // 25b: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 260: athrow
      // 261: aload 0
      // 262: aload 57
      // 264: ldc2_w -7630584285459933329
      // 267: lload 4
      // 269: lcmp
      // 26a: ifge 27f
      // 26d: ifnonnull 2f8
      // 270: lload 58
      // 272: bipush 1
      // 273: anewarray 4
      // 276: dup_x2
      // 277: dup_x2
      // 278: pop
      // 279: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 27c: bipush 0
      // 27d: swap
      // 27e: aastore
      // 27f: ldc2_w 3310094429546190374
      // 282: lload 4
      // 284: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 289: goto 297
      // 28c: ldc2_w 3309252268494296115
      // 28f: lload 4
      // 291: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 296: athrow
      // 297: bipush 4
      // 298: if_icmpne 344
      // 29b: aload 0
      // 29c: getfield a/z4.L La/jU;
      // 29f: aload 0
      // 2a0: lload 58
      // 2a2: sipush 22367
      // 2a5: ldc2_w 2921424777024484274
      // 2a8: lload 4
      // 2aa: lxor
      // 2ab: invokedynamic r (IJ)J bsm=a/z4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b0: ladd
      // 2b1: bipush 1
      // 2b2: anewarray 4
      // 2b5: dup_x2
      // 2b6: dup_x2
      // 2b7: pop
      // 2b8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2bb: bipush 0
      // 2bc: swap
      // 2bd: aastore
      // 2be: ldc2_w 3309481880306101443
      // 2c1: lload 4
      // 2c3: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c8: lload 30
      // 2ca: bipush 2
      // 2cb: anewarray 4
      // 2ce: dup_x2
      // 2cf: dup_x2
      // 2d0: pop
      // 2d1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2d4: bipush 1
      // 2d5: swap
      // 2d6: aastore
      // 2d7: dup_x2
      // 2d8: dup_x2
      // 2d9: pop
      // 2da: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2dd: bipush 0
      // 2de: swap
      // 2df: aastore
      // 2e0: ldc2_w 3312095246341466820
      // 2e3: lload 4
      // 2e5: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ea: goto 2f8
      // 2ed: ldc2_w 3309252268494296115
      // 2f0: lload 4
      // 2f2: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f7: athrow
      // 2f8: checkcast a/Nn
      // 2fb: astore 61
      // 2fd: aload 57
      // 2ff: lload 4
      // 301: lconst_0
      // 302: lcmp
      // 303: iflt 34e
      // 306: ifnonnull 34c
      // 309: aload 61
      // 30b: ifnull 344
      // 30e: goto 31c
      // 311: ldc2_w 3309252268494296115
      // 314: lload 4
      // 316: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31b: athrow
      // 31c: aload 61
      // 31e: sipush 10020
      // 321: ldc2_w 8264222105284406895
      // 324: lload 4
      // 326: lxor
      // 327: invokedynamic r (IJ)I bsm=a/z4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32c: ldc2_w 3313130559811790343
      // 32f: lload 4
      // 331: invokedynamic i (Ljava/lang/Object;ZJJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 336: goto 344
      // 339: ldc2_w 3309252268494296115
      // 33c: lload 4
      // 33e: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 343: athrow
      // 344: lload 58
      // 346: iload 60
      // 348: i2l
      // 349: ladd
      // 34a: lstore 58
      // 34c: aload 57
      // 34e: ifnull 163
      // 351: lconst_1
      // 352: lload 4
      // 354: lcmp
      // 355: ifgt 16c
      // 358: lconst_0
      // 359: lstore 58
      // 35b: lload 58
      // 35d: iload 6
      // 35f: i2l
      // 360: lcmp
      // 361: ifge e2d
      // 364: iload 6
      // 366: aload 57
      // 368: lload 4
      // 36a: lconst_1
      // 36b: lcmp
      // 36c: iflt 374
      // 36f: ifnonnull e37
      // 372: aload 57
      // 374: ifnonnull 3d7
      // 377: goto 385
      // 37a: ldc2_w 3309252268494296115
      // 37d: lload 4
      // 37f: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 384: athrow
      // 385: i2l
      // 386: lload 58
      // 388: lsub
      // 389: sipush 32670
      // 38c: ldc2_w 4318718588679625584
      // 38f: lload 4
      // 391: lxor
      // 392: invokedynamic r (IJ)J bsm=a/z4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 397: lcmp
      // 398: ifge 3bd
      // 39b: goto 3a9
      // 39e: ldc2_w 3309252268494296115
      // 3a1: lload 4
      // 3a3: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a8: athrow
      // 3a9: new java/lang/IllegalArgumentException
      // 3ac: dup
      // 3ad: aconst_null
      // 3ae: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 3b1: athrow
      // 3b2: ldc2_w 3309252268494296115
      // 3b5: lload 4
      // 3b7: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bc: athrow
      // 3bd: aload 0
      // 3be: lload 58
      // 3c0: bipush 1
      // 3c1: anewarray 4
      // 3c4: dup_x2
      // 3c5: dup_x2
      // 3c6: pop
      // 3c7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3ca: bipush 0
      // 3cb: swap
      // 3cc: aastore
      // 3cd: ldc2_w 3310094429546190374
      // 3d0: lload 4
      // 3d2: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d7: istore 60
      // 3d9: aload 0
      // 3da: lload 58
      // 3dc: sipush 2624
      // 3df: ldc2_w 8438348161906994858
      // 3e2: lload 4
      // 3e4: lxor
      // 3e5: invokedynamic r (IJ)J bsm=a/z4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ea: ladd
      // 3eb: bipush 1
      // 3ec: anewarray 4
      // 3ef: dup_x2
      // 3f0: dup_x2
      // 3f1: pop
      // 3f2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3f5: bipush 0
      // 3f6: swap
      // 3f7: aastore
      // 3f8: ldc2_w 3310094429546190374
      // 3fb: lload 4
      // 3fd: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 402: istore 61
      // 404: iload 61
      // 406: lload 4
      // 408: ldc2_w -4968002482681470212
      // 40b: lcmp
      // 40c: iflt 45e
      // 40f: aload 57
      // 411: ifnonnull 45e
      // 414: sipush 12044
      // 417: ldc2_w 1365428239130519104
      // 41a: lload 4
      // 41c: lxor
      // 41d: invokedynamic r (IJ)I bsm=a/z4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 422: if_icmplt 461
      // 425: goto 433
      // 428: ldc2_w 3309252268494296115
      // 42b: lload 4
      // 42d: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 432: athrow
      // 433: iload 61
      // 435: i2l
      // 436: aload 57
      // 438: ifnonnull 49e
      // 43b: goto 449
      // 43e: ldc2_w 3309252268494296115
      // 441: lload 4
      // 443: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 448: athrow
      // 449: iload 6
      // 44b: i2l
      // 44c: lload 58
      // 44e: lsub
      // 44f: lcmp
      // 450: goto 45e
      // 453: ldc2_w 3309252268494296115
      // 456: lload 4
      // 458: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45d: athrow
      // 45e: ifle 475
      // 461: new java/lang/IllegalArgumentException
      // 464: dup
      // 465: aconst_null
      // 466: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 469: athrow
      // 46a: ldc2_w 3309252268494296115
      // 46d: lload 4
      // 46f: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 474: athrow
      // 475: aload 0
      // 476: lload 58
      // 478: sipush 22367
      // 47b: ldc2_w 2921424777024484274
      // 47e: lload 4
      // 480: lxor
      // 481: invokedynamic r (IJ)J bsm=a/z4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 486: ladd
      // 487: bipush 1
      // 488: anewarray 4
      // 48b: dup_x2
      // 48c: dup_x2
      // 48d: pop
      // 48e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 491: bipush 0
      // 492: swap
      // 493: aastore
      // 494: ldc2_w 3309481880306101443
      // 497: lload 4
      // 499: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49e: lstore 62
      // 4a0: aload 57
      // 4a2: aload 0
      // 4a3: lload 58
      // 4a5: sipush 26077
      // 4a8: ldc2_w 6051468144983310650
      // 4ab: lload 4
      // 4ad: lxor
      // 4ae: invokedynamic r (IJ)J bsm=a/z4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b3: ladd
      // 4b4: bipush 1
      // 4b5: anewarray 4
      // 4b8: dup_x2
      // 4b9: dup_x2
      // 4ba: pop
      // 4bb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4be: bipush 0
      // 4bf: swap
      // 4c0: aastore
      // 4c1: ldc2_w 3309481880306101443
      // 4c4: lload 4
      // 4c6: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4cb: lstore 64
      // 4cd: aload 0
      // 4ce: lload 58
      // 4d0: sipush 28866
      // 4d3: ldc2_w 7946622153279149102
      // 4d6: lload 4
      // 4d8: lxor
      // 4d9: invokedynamic r (IJ)J bsm=a/z4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4de: ladd
      // 4df: bipush 1
      // 4e0: anewarray 4
      // 4e3: dup_x2
      // 4e4: dup_x2
      // 4e5: pop
      // 4e6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4e9: bipush 0
      // 4ea: swap
      // 4eb: aastore
      // 4ec: ldc2_w 3310094429546190374
      // 4ef: lload 4
      // 4f1: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f6: istore 66
      // 4f8: aload 0
      // 4f9: lload 58
      // 4fb: sipush 19482
      // 4fe: ldc2_w 8294422425245821169
      // 501: lload 4
      // 503: lxor
      // 504: invokedynamic r (IJ)J bsm=a/z4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 509: ladd
      // 50a: bipush 1
      // 50b: anewarray 4
      // 50e: dup_x2
      // 50f: dup_x2
      // 510: pop
      // 511: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 514: bipush 0
      // 515: swap
      // 516: aastore
      // 517: ldc2_w 3310094429546190374
      // 51a: lload 4
      // 51c: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 521: istore 67
      // 523: aload 0
      // 524: lload 58
      // 526: sipush 7634
      // 529: ldc2_w 5289001177383631165
      // 52c: lload 4
      // 52e: lxor
      // 52f: invokedynamic r (IJ)J bsm=a/z4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 534: ladd
      // 535: bipush 1
      // 536: anewarray 4
      // 539: dup_x2
      // 53a: dup_x2
      // 53b: pop
      // 53c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 53f: bipush 0
      // 540: swap
      // 541: aastore
      // 542: ldc2_w 3310094429546190374
      // 545: lload 4
      // 547: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54c: istore 68
      // 54e: lload 58
      // 550: sipush 32670
      // 553: ldc2_w 4318718588679625584
      // 556: lload 4
      // 558: lxor
      // 559: invokedynamic r (IJ)J bsm=a/z4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55e: ladd
      // 55f: lstore 69
      // 561: lconst_0
      // 562: lload 4
      // 564: lcmp
      // 565: ifge 615
      // 568: ifnonnull 613
      // 56b: iload 60
      // 56d: tableswitch 2204 0 16 94 178 295 401 495 558 700 808 913 1054 1205 1322 1447 1740 1890 1969 2021
      // 5c0: ldc2_w 3309252268494296115
      // 5c3: lload 4
      // 5c5: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ca: athrow
      // 5cb: aload 0
      // 5cc: lload 62
      // 5ce: lload 64
      // 5d0: iload 66
      // 5d2: lload 7
      // 5d4: bipush 4
      // 5d5: anewarray 4
      // 5d8: dup_x2
      // 5d9: dup_x2
      // 5da: pop
      // 5db: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5de: bipush 3
      // 5df: swap
      // 5e0: aastore
      // 5e1: dup_x1
      // 5e2: swap
      // 5e3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5e6: bipush 2
      // 5e7: swap
      // 5e8: aastore
      // 5e9: dup_x2
      // 5ea: dup_x2
      // 5eb: pop
      // 5ec: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5ef: bipush 1
      // 5f0: swap
      // 5f1: aastore
      // 5f2: dup_x2
      // 5f3: dup_x2
      // 5f4: pop
      // 5f5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5f8: bipush 0
      // 5f9: swap
      // 5fa: aastore
      // 5fb: ldc2_w 3308950042365983070
      // 5fe: lload 4
      // 600: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 605: goto 613
      // 608: ldc2_w 3309252268494296115
      // 60b: lload 4
      // 60d: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 612: athrow
      // 613: aload 57
      // 615: lconst_1
      // 616: lload 4
      // 618: lcmp
      // 619: ifgt e2a
      // 61c: ifnull e20
      // 61f: aload 0
      // 620: lload 62
      // 622: lload 64
      // 624: iload 66
      // 626: lload 13
      // 628: iload 67
      // 62a: iload 68
      // 62c: lload 69
      // 62e: bipush 7
      // 630: anewarray 4
      // 633: dup_x2
      // 634: dup_x2
      // 635: pop
      // 636: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 639: bipush 6
      // 63b: swap
      // 63c: aastore
      // 63d: dup_x1
      // 63e: swap
      // 63f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 642: bipush 5
      // 643: swap
      // 644: aastore
      // 645: dup_x1
      // 646: swap
      // 647: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 64a: bipush 4
      // 64b: swap
      // 64c: aastore
      // 64d: dup_x2
      // 64e: dup_x2
      // 64f: pop
      // 650: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 653: bipush 3
      // 654: swap
      // 655: aastore
      // 656: dup_x1
      // 657: swap
      // 658: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 65b: bipush 2
      // 65c: swap
      // 65d: aastore
      // 65e: dup_x2
      // 65f: dup_x2
      // 660: pop
      // 661: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 664: bipush 1
      // 665: swap
      // 666: aastore
      // 667: dup_x2
      // 668: dup_x2
      // 669: pop
      // 66a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 66d: bipush 0
      // 66e: swap
      // 66f: aastore
      // 670: ldc2_w 3309415721532347406
      // 673: lload 4
      // 675: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67a: lconst_1
      // 67b: lload 4
      // 67d: lcmp
      // 67e: ifgt e28
      // 681: aload 57
      // 683: ifnull e20
      // 686: goto 694
      // 689: ldc2_w 3309252268494296115
      // 68c: lload 4
      // 68e: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 693: athrow
      // 694: aload 0
      // 695: lload 62
      // 697: lload 64
      // 699: iload 46
      // 69b: i2c
      // 69c: iload 66
      // 69e: iload 47
      // 6a0: i2s
      // 6a1: iload 48
      // 6a3: bipush 6
      // 6a5: anewarray 4
      // 6a8: dup_x1
      // 6a9: swap
      // 6aa: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 6ad: bipush 5
      // 6ae: swap
      // 6af: aastore
      // 6b0: dup_x1
      // 6b1: swap
      // 6b2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 6b5: bipush 4
      // 6b6: swap
      // 6b7: aastore
      // 6b8: dup_x1
      // 6b9: swap
      // 6ba: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 6bd: bipush 3
      // 6be: swap
      // 6bf: aastore
      // 6c0: dup_x1
      // 6c1: swap
      // 6c2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 6c5: bipush 2
      // 6c6: swap
      // 6c7: aastore
      // 6c8: dup_x2
      // 6c9: dup_x2
      // 6ca: pop
      // 6cb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6ce: bipush 1
      // 6cf: swap
      // 6d0: aastore
      // 6d1: dup_x2
      // 6d2: dup_x2
      // 6d3: pop
      // 6d4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6d7: bipush 0
      // 6d8: swap
      // 6d9: aastore
      // 6da: ldc2_w 3306231589073885555
      // 6dd: lload 4
      // 6df: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e4: lload 4
      // 6e6: lconst_1
      // 6e7: lcmp
      // 6e8: iflt e28
      // 6eb: aload 57
      // 6ed: ifnull e20
      // 6f0: goto 6fe
      // 6f3: ldc2_w 3309252268494296115
      // 6f6: lload 4
      // 6f8: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6fd: athrow
      // 6fe: aload 0
      // 6ff: lload 62
      // 701: iload 68
      // 703: ifeq 728
      // 706: goto 714
      // 709: ldc2_w 3309252268494296115
      // 70c: lload 4
      // 70e: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 713: athrow
      // 714: getstatic a/z4.r [La/jR;
      // 717: iload 67
      // 719: aaload
      // 71a: goto 729
      // 71d: ldc2_w 3309252268494296115
      // 720: lload 4
      // 722: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 727: athrow
      // 728: aconst_null
      // 729: lload 44
      // 72b: bipush 3
      // 72c: anewarray 4
      // 72f: dup_x2
      // 730: dup_x2
      // 731: pop
      // 732: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 735: bipush 2
      // 736: swap
      // 737: aastore
      // 738: dup_x1
      // 739: swap
      // 73a: bipush 1
      // 73b: swap
      // 73c: aastore
      // 73d: dup_x2
      // 73e: dup_x2
      // 73f: pop
      // 740: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 743: bipush 0
      // 744: swap
      // 745: aastore
      // 746: ldc2_w 3312992766927875811
      // 749: lload 4
      // 74b: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 750: lload 4
      // 752: lconst_1
      // 753: lcmp
      // 754: ifle e28
      // 757: aload 57
      // 759: ifnull e20
      // 75c: aload 0
      // 75d: lload 62
      // 75f: lload 11
      // 761: bipush 2
      // 762: anewarray 4
      // 765: dup_x2
      // 766: dup_x2
      // 767: pop
      // 768: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 76b: bipush 1
      // 76c: swap
      // 76d: aastore
      // 76e: dup_x2
      // 76f: dup_x2
      // 770: pop
      // 771: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 774: bipush 0
      // 775: swap
      // 776: aastore
      // 777: ldc2_w 3309574955420027865
      // 77a: lload 4
      // 77c: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 781: lconst_1
      // 782: lload 4
      // 784: lcmp
      // 785: ifgt e28
      // 788: aload 57
      // 78a: ifnull e20
      // 78d: goto 79b
      // 790: ldc2_w 3309252268494296115
      // 793: lload 4
      // 795: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79a: athrow
      // 79b: aload 0
      // 79c: aload 0
      // 79d: lload 62
      // 79f: lload 28
      // 7a1: bipush 2
      // 7a2: anewarray 4
      // 7a5: dup_x2
      // 7a6: dup_x2
      // 7a7: pop
      // 7a8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7ab: bipush 1
      // 7ac: swap
      // 7ad: aastore
      // 7ae: dup_x2
      // 7af: dup_x2
      // 7b0: pop
      // 7b1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7b4: bipush 0
      // 7b5: swap
      // 7b6: aastore
      // 7b7: ldc2_w 3308624649918189733
      // 7ba: lload 4
      // 7bc: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Nn; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c1: iload 66
      // 7c3: lload 26
      // 7c5: bipush 2
      // 7c6: anewarray 4
      // 7c9: dup_x2
      // 7ca: dup_x2
      // 7cb: pop
      // 7cc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7cf: bipush 1
      // 7d0: swap
      // 7d1: aastore
      // 7d2: dup_x1
      // 7d3: swap
      // 7d4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 7d7: bipush 0
      // 7d8: swap
      // 7d9: aastore
      // 7da: ldc2_w 3307282082936549364
      // 7dd: lload 4
      // 7df: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)La/My; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e4: lload 22
      // 7e6: dup2_x1
      // 7e7: pop2
      // 7e8: lload 69
      // 7ea: bipush 3
      // 7eb: anewarray 4
      // 7ee: dup_x2
      // 7ef: dup_x2
      // 7f0: pop
      // 7f1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7f4: bipush 2
      // 7f5: swap
      // 7f6: aastore
      // 7f7: dup_x1
      // 7f8: swap
      // 7f9: bipush 1
      // 7fa: swap
      // 7fb: aastore
      // 7fc: dup_x2
      // 7fd: dup_x2
      // 7fe: pop
      // 7ff: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 802: bipush 0
      // 803: swap
      // 804: aastore
      // 805: ldc2_w 3307963287989087107
      // 808: lload 4
      // 80a: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80f: lload 4
      // 811: lconst_1
      // 812: lcmp
      // 813: iflt e28
      // 816: aload 57
      // 818: ifnull e20
      // 81b: goto 829
      // 81e: ldc2_w 3309252268494296115
      // 821: lload 4
      // 823: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 828: athrow
      // 829: aload 0
      // 82a: lload 62
      // 82c: lload 28
      // 82e: bipush 2
      // 82f: anewarray 4
      // 832: dup_x2
      // 833: dup_x2
      // 834: pop
      // 835: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 838: bipush 1
      // 839: swap
      // 83a: aastore
      // 83b: dup_x2
      // 83c: dup_x2
      // 83d: pop
      // 83e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 841: bipush 0
      // 842: swap
      // 843: aastore
      // 844: ldc2_w 3308624649918189733
      // 847: lload 4
      // 849: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Nn; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84e: iload 66
      // 850: lload 26
      // 852: bipush 2
      // 853: anewarray 4
      // 856: dup_x2
      // 857: dup_x2
      // 858: pop
      // 859: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 85c: bipush 1
      // 85d: swap
      // 85e: aastore
      // 85f: dup_x1
      // 860: swap
      // 861: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 864: bipush 0
      // 865: swap
      // 866: aastore
      // 867: ldc2_w 3307282082936549364
      // 86a: lload 4
      // 86c: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)La/My; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 871: ldc2_w 3308367618938041966
      // 874: lload 4
      // 876: invokedynamic I (Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87b: lconst_0
      // 87c: lload 4
      // 87e: lcmp
      // 87f: ifge e28
      // 882: aload 57
      // 884: ifnull e20
      // 887: goto 895
      // 88a: ldc2_w 3309252268494296115
      // 88d: lload 4
      // 88f: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 894: athrow
      // 895: aload 0
      // 896: aload 0
      // 897: lload 62
      // 899: lload 28
      // 89b: bipush 2
      // 89c: anewarray 4
      // 89f: dup_x2
      // 8a0: dup_x2
      // 8a1: pop
      // 8a2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8a5: bipush 1
      // 8a6: swap
      // 8a7: aastore
      // 8a8: dup_x2
      // 8a9: dup_x2
      // 8aa: pop
      // 8ab: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8ae: bipush 0
      // 8af: swap
      // 8b0: aastore
      // 8b1: ldc2_w 3308624649918189733
      // 8b4: lload 4
      // 8b6: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Nn; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8bb: lload 69
      // 8bd: lload 36
      // 8bf: bipush 3
      // 8c0: anewarray 4
      // 8c3: dup_x2
      // 8c4: dup_x2
      // 8c5: pop
      // 8c6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8c9: bipush 2
      // 8ca: swap
      // 8cb: aastore
      // 8cc: dup_x2
      // 8cd: dup_x2
      // 8ce: pop
      // 8cf: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8d2: bipush 1
      // 8d3: swap
      // 8d4: aastore
      // 8d5: dup_x1
      // 8d6: swap
      // 8d7: bipush 0
      // 8d8: swap
      // 8d9: aastore
      // 8da: ldc2_w 3311924734507303205
      // 8dd: lload 4
      // 8df: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e4: lconst_0
      // 8e5: lload 4
      // 8e7: lcmp
      // 8e8: ifge e28
      // 8eb: aload 57
      // 8ed: ifnull e20
      // 8f0: goto 8fe
      // 8f3: ldc2_w 3309252268494296115
      // 8f6: lload 4
      // 8f8: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8fd: athrow
      // 8fe: aload 0
      // 8ff: aload 0
      // 900: lload 62
      // 902: lload 28
      // 904: bipush 2
      // 905: anewarray 4
      // 908: dup_x2
      // 909: dup_x2
      // 90a: pop
      // 90b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 90e: bipush 1
      // 90f: swap
      // 910: aastore
      // 911: dup_x2
      // 912: dup_x2
      // 913: pop
      // 914: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 917: bipush 0
      // 918: swap
      // 919: aastore
      // 91a: ldc2_w 3308624649918189733
      // 91d: lload 4
      // 91f: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Nn; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 924: iload 66
      // 926: iload 68
      // 928: aload 57
      // 92a: ifnonnull 94d
      // 92d: goto 93b
      // 930: ldc2_w 3309252268494296115
      // 933: lload 4
      // 935: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93a: athrow
      // 93b: ifeq 950
      // 93e: goto 94c
      // 941: ldc2_w 3309252268494296115
      // 944: lload 4
      // 946: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94b: athrow
      // 94c: bipush 1
      // 94d: goto 951
      // 950: bipush 0
      // 951: lload 42
      // 953: bipush 4
      // 954: anewarray 4
      // 957: dup_x2
      // 958: dup_x2
      // 959: pop
      // 95a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 95d: bipush 3
      // 95e: swap
      // 95f: aastore
      // 960: dup_x1
      // 961: swap
      // 962: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 965: bipush 2
      // 966: swap
      // 967: aastore
      // 968: dup_x1
      // 969: swap
      // 96a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 96d: bipush 1
      // 96e: swap
      // 96f: aastore
      // 970: dup_x1
      // 971: swap
      // 972: bipush 0
      // 973: swap
      // 974: aastore
      // 975: ldc2_w 3308823373647345401
      // 978: lload 4
      // 97a: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97f: lconst_0
      // 980: lload 4
      // 982: lcmp
      // 983: ifge e28
      // 986: aload 57
      // 988: ifnull e20
      // 98b: aload 0
      // 98c: aload 0
      // 98d: lload 62
      // 98f: lload 28
      // 991: bipush 2
      // 992: anewarray 4
      // 995: dup_x2
      // 996: dup_x2
      // 997: pop
      // 998: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 99b: bipush 1
      // 99c: swap
      // 99d: aastore
      // 99e: dup_x2
      // 99f: dup_x2
      // 9a0: pop
      // 9a1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9a4: bipush 0
      // 9a5: swap
      // 9a6: aastore
      // 9a7: ldc2_w 3308624649918189733
      // 9aa: lload 4
      // 9ac: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Nn; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b1: iload 66
      // 9b3: iload 68
      // 9b5: aload 57
      // 9b7: ifnonnull 9da
      // 9ba: goto 9c8
      // 9bd: ldc2_w 3309252268494296115
      // 9c0: lload 4
      // 9c2: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c7: athrow
      // 9c8: ifeq 9dd
      // 9cb: goto 9d9
      // 9ce: ldc2_w 3309252268494296115
      // 9d1: lload 4
      // 9d3: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d8: athrow
      // 9d9: bipush 1
      // 9da: goto 9de
      // 9dd: bipush 0
      // 9de: lload 19
      // 9e0: iload 21
      // 9e2: bipush 5
      // 9e3: anewarray 4
      // 9e6: dup_x1
      // 9e7: swap
      // 9e8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 9eb: bipush 4
      // 9ec: swap
      // 9ed: aastore
      // 9ee: dup_x2
      // 9ef: dup_x2
      // 9f0: pop
      // 9f1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9f4: bipush 3
      // 9f5: swap
      // 9f6: aastore
      // 9f7: dup_x1
      // 9f8: swap
      // 9f9: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 9fc: bipush 2
      // 9fd: swap
      // 9fe: aastore
      // 9ff: dup_x1
      // a00: swap
      // a01: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // a04: bipush 1
      // a05: swap
      // a06: aastore
      // a07: dup_x1
      // a08: swap
      // a09: bipush 0
      // a0a: swap
      // a0b: aastore
      // a0c: ldc2_w 3305897754106657681
      // a0f: lload 4
      // a11: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a16: lconst_1
      // a17: lload 4
      // a19: lcmp
      // a1a: ifgt e28
      // a1d: aload 57
      // a1f: ifnull e20
      // a22: aload 0
      // a23: aload 0
      // a24: lload 62
      // a26: lload 28
      // a28: bipush 2
      // a29: anewarray 4
      // a2c: dup_x2
      // a2d: dup_x2
      // a2e: pop
      // a2f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a32: bipush 1
      // a33: swap
      // a34: aastore
      // a35: dup_x2
      // a36: dup_x2
      // a37: pop
      // a38: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a3b: bipush 0
      // a3c: swap
      // a3d: aastore
      // a3e: ldc2_w 3308624649918189733
      // a41: lload 4
      // a43: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Nn; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a48: lload 9
      // a4a: dup2_x1
      // a4b: pop2
      // a4c: iload 67
      // a4e: lload 69
      // a50: bipush 4
      // a51: anewarray 4
      // a54: dup_x2
      // a55: dup_x2
      // a56: pop
      // a57: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a5a: bipush 3
      // a5b: swap
      // a5c: aastore
      // a5d: dup_x1
      // a5e: swap
      // a5f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // a62: bipush 2
      // a63: swap
      // a64: aastore
      // a65: dup_x1
      // a66: swap
      // a67: bipush 1
      // a68: swap
      // a69: aastore
      // a6a: dup_x2
      // a6b: dup_x2
      // a6c: pop
      // a6d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a70: bipush 0
      // a71: swap
      // a72: aastore
      // a73: ldc2_w 3307767291026637744
      // a76: lload 4
      // a78: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7d: lload 4
      // a7f: lconst_1
      // a80: lcmp
      // a81: iflt e28
      // a84: aload 57
      // a86: ifnull e20
      // a89: goto a97
      // a8c: ldc2_w 3309252268494296115
      // a8f: lload 4
      // a91: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a96: athrow
      // a97: aload 0
      // a98: aload 0
      // a99: lload 62
      // a9b: lload 28
      // a9d: bipush 2
      // a9e: anewarray 4
      // aa1: dup_x2
      // aa2: dup_x2
      // aa3: pop
      // aa4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // aa7: bipush 1
      // aa8: swap
      // aa9: aastore
      // aaa: dup_x2
      // aab: dup_x2
      // aac: pop
      // aad: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // ab0: bipush 0
      // ab1: swap
      // ab2: aastore
      // ab3: ldc2_w 3308624649918189733
      // ab6: lload 4
      // ab8: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Nn; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // abd: iload 68
      // abf: iload 67
      // ac1: lload 69
      // ac3: lload 49
      // ac5: bipush 5
      // ac6: anewarray 4
      // ac9: dup_x2
      // aca: dup_x2
      // acb: pop
      // acc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // acf: bipush 4
      // ad0: swap
      // ad1: aastore
      // ad2: dup_x2
      // ad3: dup_x2
      // ad4: pop
      // ad5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // ad8: bipush 3
      // ad9: swap
      // ada: aastore
      // adb: dup_x1
      // adc: swap
      // add: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // ae0: bipush 2
      // ae1: swap
      // ae2: aastore
      // ae3: dup_x1
      // ae4: swap
      // ae5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // ae8: bipush 1
      // ae9: swap
      // aea: aastore
      // aeb: dup_x1
      // aec: swap
      // aed: bipush 0
      // aee: swap
      // aef: aastore
      // af0: ldc2_w 3310918609422490132
      // af3: lload 4
      // af5: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // afa: lconst_0
      // afb: lload 4
      // afd: lcmp
      // afe: ifgt e28
      // b01: aload 57
      // b03: ifnull e20
      // b06: goto b14
      // b09: ldc2_w 3309252268494296115
      // b0c: lload 4
      // b0e: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b13: athrow
      // b14: aload 0
      // b15: lload 62
      // b17: lload 28
      // b19: bipush 2
      // b1a: anewarray 4
      // b1d: dup_x2
      // b1e: dup_x2
      // b1f: pop
      // b20: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b23: bipush 1
      // b24: swap
      // b25: aastore
      // b26: dup_x2
      // b27: dup_x2
      // b28: pop
      // b29: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b2c: bipush 0
      // b2d: swap
      // b2e: aastore
      // b2f: ldc2_w 3308624649918189733
      // b32: lload 4
      // b34: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Nn; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b39: ldc2_w 3311384200911921407
      // b3c: lload 4
      // b3e: invokedynamic k (Ljava/lang/Object;JJ)La/vr; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b43: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // b46: checkcast a/vr
      // b49: astore 71
      // b4b: aload 71
      // b4d: iload 66
      // b4f: ldc2_w 3312521639481372148
      // b52: lload 4
      // b54: invokedynamic i (Ljava/lang/Object;IJJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b59: aload 71
      // b5b: aload 0
      // b5c: lload 69
      // b5e: bipush 1
      // b5f: anewarray 4
      // b62: dup_x2
      // b63: dup_x2
      // b64: pop
      // b65: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b68: bipush 0
      // b69: swap
      // b6a: aastore
      // b6b: ldc2_w 3309481880306101443
      // b6e: lload 4
      // b70: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b75: ldc2_w 3312339998006707917
      // b78: lload 4
      // b7a: invokedynamic i (Ljava/lang/Object;JJJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7f: aload 71
      // b81: aload 0
      // b82: getfield a/z4.X La/ld;
      // b85: aload 0
      // b86: lload 69
      // b88: sipush 22367
      // b8b: ldc2_w 2921424777024484274
      // b8e: lload 4
      // b90: lxor
      // b91: invokedynamic r (IJ)J bsm=a/z4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b96: ladd
      // b97: bipush 1
      // b98: anewarray 4
      // b9b: dup_x2
      // b9c: dup_x2
      // b9d: pop
      // b9e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // ba1: bipush 0
      // ba2: swap
      // ba3: aastore
      // ba4: ldc2_w 3309481880306101443
      // ba7: lload 4
      // ba9: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bae: lload 15
      // bb0: bipush 2
      // bb1: anewarray 4
      // bb4: dup_x2
      // bb5: dup_x2
      // bb6: pop
      // bb7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // bba: bipush 1
      // bbb: swap
      // bbc: aastore
      // bbd: dup_x2
      // bbe: dup_x2
      // bbf: pop
      // bc0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // bc3: bipush 0
      // bc4: swap
      // bc5: aastore
      // bc6: ldc2_w 3307018024539230715
      // bc9: lload 4
      // bcb: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd0: checkcast a/LM
      // bd3: ldc2_w 3305731275189646414
      // bd6: lload 4
      // bd8: invokedynamic i (Ljava/lang/Object;La/LM;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bdd: aload 71
      // bdf: dup
      // be0: ldc2_w 3306411133541706398
      // be3: lload 4
      // be5: invokedynamic k (Ljava/lang/Object;JJ)Z bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bea: iload 68
      // bec: aload 57
      // bee: ifnonnull c03
      // bf1: ifeq c06
      // bf4: goto c02
      // bf7: ldc2_w 3309252268494296115
      // bfa: lload 4
      // bfc: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c01: athrow
      // c02: bipush 1
      // c03: goto c07
      // c06: bipush 0
      // c07: ior
      // c08: ldc2_w 3306411133541706398
      // c0b: lload 4
      // c0d: invokedynamic i (Ljava/lang/Object;ZJJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c12: lconst_1
      // c13: lload 4
      // c15: lcmp
      // c16: ifge e28
      // c19: aload 57
      // c1b: aload 71
      // c1d: lload 38
      // c1f: bipush 1
      // c20: anewarray 4
      // c23: dup_x2
      // c24: dup_x2
      // c25: pop
      // c26: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c29: bipush 0
      // c2a: swap
      // c2b: aastore
      // c2c: ldc2_w 3310739234679028553
      // c2f: lload 4
      // c31: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c36: ifnull e20
      // c39: aload 0
      // c3a: aload 0
      // c3b: lload 62
      // c3d: lload 28
      // c3f: bipush 2
      // c40: anewarray 4
      // c43: dup_x2
      // c44: dup_x2
      // c45: pop
      // c46: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c49: bipush 1
      // c4a: swap
      // c4b: aastore
      // c4c: dup_x2
      // c4d: dup_x2
      // c4e: pop
      // c4f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c52: bipush 0
      // c53: swap
      // c54: aastore
      // c55: ldc2_w 3308624649918189733
      // c58: lload 4
      // c5a: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Nn; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c5f: lload 32
      // c61: dup2_x1
      // c62: pop2
      // c63: iload 66
      // c65: iload 67
      // c67: aload 0
      // c68: lload 69
      // c6a: bipush 1
      // c6b: anewarray 4
      // c6e: dup_x2
      // c6f: dup_x2
      // c70: pop
      // c71: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c74: bipush 0
      // c75: swap
      // c76: aastore
      // c77: ldc2_w 3310094429546190374
      // c7a: lload 4
      // c7c: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c81: bipush 5
      // c82: anewarray 4
      // c85: dup_x1
      // c86: swap
      // c87: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // c8a: bipush 4
      // c8b: swap
      // c8c: aastore
      // c8d: dup_x1
      // c8e: swap
      // c8f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // c92: bipush 3
      // c93: swap
      // c94: aastore
      // c95: dup_x1
      // c96: swap
      // c97: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // c9a: bipush 2
      // c9b: swap
      // c9c: aastore
      // c9d: dup_x1
      // c9e: swap
      // c9f: bipush 1
      // ca0: swap
      // ca1: aastore
      // ca2: dup_x2
      // ca3: dup_x2
      // ca4: pop
      // ca5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // ca8: bipush 0
      // ca9: swap
      // caa: aastore
      // cab: ldc2_w 3307255489660006104
      // cae: lload 4
      // cb0: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cb5: lload 4
      // cb7: lconst_1
      // cb8: lcmp
      // cb9: ifle e28
      // cbc: aload 57
      // cbe: ifnull e20
      // cc1: goto ccf
      // cc4: ldc2_w 3309252268494296115
      // cc7: lload 4
      // cc9: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cce: athrow
      // ccf: aload 0
      // cd0: lload 62
      // cd2: lload 28
      // cd4: bipush 2
      // cd5: anewarray 4
      // cd8: dup_x2
      // cd9: dup_x2
      // cda: pop
      // cdb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // cde: bipush 1
      // cdf: swap
      // ce0: aastore
      // ce1: dup_x2
      // ce2: dup_x2
      // ce3: pop
      // ce4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // ce7: bipush 0
      // ce8: swap
      // ce9: aastore
      // cea: ldc2_w 3308624649918189733
      // ced: lload 4
      // cef: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Nn; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cf4: astore 71
      // cf6: aload 57
      // cf8: aload 71
      // cfa: iload 66
      // cfc: ldc2_w 3312944307212631685
      // cff: lload 4
      // d01: invokedynamic i (Ljava/lang/Object;IJJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d06: lconst_0
      // d07: lload 4
      // d09: lcmp
      // d0a: ifgt e2a
      // d0d: aload 71
      // d0f: iload 67
      // d11: ldc2_w 3305660879470998689
      // d14: lload 4
      // d16: invokedynamic i (Ljava/lang/Object;IJJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d1b: ifnull e20
      // d1e: aload 0
      // d1f: lload 34
      // d21: bipush 1
      // d22: anewarray 4
      // d25: dup_x2
      // d26: dup_x2
      // d27: pop
      // d28: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // d2b: bipush 0
      // d2c: swap
      // d2d: aastore
      // d2e: ldc2_w 3309709992768578334
      // d31: lload 4
      // d33: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d38: lload 4
      // d3a: lconst_1
      // d3b: lcmp
      // d3c: ifle e28
      // d3f: aload 57
      // d41: ifnull e20
      // d44: goto d52
      // d47: ldc2_w 3309252268494296115
      // d4a: lload 4
      // d4c: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d51: athrow
      // d52: aload 0
      // d53: aload 0
      // d54: lload 62
      // d56: lload 28
      // d58: bipush 2
      // d59: anewarray 4
      // d5c: dup_x2
      // d5d: dup_x2
      // d5e: pop
      // d5f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // d62: bipush 1
      // d63: swap
      // d64: aastore
      // d65: dup_x2
      // d66: dup_x2
      // d67: pop
      // d68: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // d6b: bipush 0
      // d6c: swap
      // d6d: aastore
      // d6e: ldc2_w 3308624649918189733
      // d71: lload 4
      // d73: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Nn; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d78: iload 66
      // d7a: iload 67
      // d7c: iload 68
      // d7e: aload 57
      // d80: ifnonnull da3
      // d83: goto d91
      // d86: ldc2_w 3309252268494296115
      // d89: lload 4
      // d8b: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d90: athrow
      // d91: ifeq da6
      // d94: goto da2
      // d97: ldc2_w 3309252268494296115
      // d9a: lload 4
      // d9c: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // da1: athrow
      // da2: bipush 1
      // da3: goto da7
      // da6: bipush 0
      // da7: lload 69
      // da9: lstore 51
      // dab: istore 53
      // dad: istore 54
      // daf: istore 55
      // db1: astore 56
      // db3: lload 17
      // db5: aload 56
      // db7: iload 55
      // db9: iload 54
      // dbb: iload 53
      // dbd: lload 51
      // dbf: bipush 6
      // dc1: anewarray 4
      // dc4: dup_x2
      // dc5: dup_x2
      // dc6: pop
      // dc7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // dca: bipush 5
      // dcb: swap
      // dcc: aastore
      // dcd: dup_x1
      // dce: swap
      // dcf: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // dd2: bipush 4
      // dd3: swap
      // dd4: aastore
      // dd5: dup_x1
      // dd6: swap
      // dd7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // dda: bipush 3
      // ddb: swap
      // ddc: aastore
      // ddd: dup_x1
      // dde: swap
      // ddf: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // de2: bipush 2
      // de3: swap
      // de4: aastore
      // de5: dup_x1
      // de6: swap
      // de7: bipush 1
      // de8: swap
      // de9: aastore
      // dea: dup_x2
      // deb: dup_x2
      // dec: pop
      // ded: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // df0: bipush 0
      // df1: swap
      // df2: aastore
      // df3: ldc2_w 3307632289883274923
      // df6: lload 4
      // df8: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dfd: lconst_1
      // dfe: lload 4
      // e00: lcmp
      // e01: ifge e28
      // e04: aload 57
      // e06: ifnull e20
      // e09: new java/lang/IllegalArgumentException
      // e0c: dup
      // e0d: iload 60
      // e0f: pop
      // e10: aconst_null
      // e11: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // e14: athrow
      // e15: ldc2_w 3309252268494296115
      // e18: lload 4
      // e1a: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e1f: athrow
      // e20: lload 58
      // e22: iload 61
      // e24: i2l
      // e25: ladd
      // e26: lstore 58
      // e28: aload 57
      // e2a: ifnull 35b
      // e2d: ldc2_w 9034537082037332924
      // e30: lload 4
      // e32: lcmp
      // e33: ifle 364
      // e36: bipush 0
      // e37: istore 60
      // e39: iload 60
      // e3b: aload 0
      // e3c: getfield a/z4.a Ljava/util/List;
      // e3f: invokeinterface java/util/List.size ()I 1
      // e44: if_icmpge ecb
      // e47: aload 0
      // e48: getfield a/z4.a Ljava/util/List;
      // e4b: iload 60
      // e4d: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // e52: checkcast a/vr
      // e55: astore 61
      // e57: aload 57
      // e59: lload 4
      // e5b: lconst_1
      // e5c: lcmp
      // e5d: ifle e65
      // e60: ifnonnull edb
      // e63: aload 57
      // e65: lload 4
      // e67: lconst_1
      // e68: lcmp
      // e69: ifle ec8
      // e6c: ifnonnull ec6
      // e6f: goto e7d
      // e72: ldc2_w 3309252268494296115
      // e75: lload 4
      // e77: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e7c: athrow
      // e7d: aload 61
      // e7f: ldc2_w 3308534936692999724
      // e82: lload 4
      // e84: invokedynamic k (Ljava/lang/Object;JJ)Z bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e89: ifeq ec3
      // e8c: goto e9a
      // e8f: ldc2_w 3309252268494296115
      // e92: lload 4
      // e94: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e99: athrow
      // e9a: aload 61
      // e9c: lload 40
      // e9e: bipush 1
      // e9f: anewarray 4
      // ea2: dup_x2
      // ea3: dup_x2
      // ea4: pop
      // ea5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // ea8: bipush 0
      // ea9: swap
      // eaa: aastore
      // eab: ldc2_w 3308200297109450454
      // eae: lload 4
      // eb0: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // eb5: goto ec3
      // eb8: ldc2_w 3309252268494296115
      // ebb: lload 4
      // ebd: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ec2: athrow
      // ec3: iinc 60 1
      // ec6: aload 57
      // ec8: ifnull e39
      // ecb: aload 0
      // ecc: getfield a/z4.a Ljava/util/List;
      // ecf: lload 4
      // ed1: lconst_1
      // ed2: lcmp
      // ed3: ifle e52
      // ed6: invokeinterface java/util/List.clear ()V 1
      // edb: return
      // try (144 -> 159): 160 java/lang/IllegalArgumentException
      // try (210 -> 218): 219 java/lang/IllegalArgumentException
      // try (213 -> 230): 231 java/lang/IllegalArgumentException
      // try (223 -> 240): 240 java/lang/IllegalArgumentException
      // try (265 -> 278): 279 java/lang/IllegalArgumentException
      // try (272 -> 290): 291 java/lang/IllegalArgumentException
      // try (283 -> 301): 302 java/lang/IllegalArgumentException
      // try (306 -> 312): 312 java/lang/IllegalArgumentException
      // try (316 -> 336): 337 java/lang/IllegalArgumentException
      // try (341 -> 385): 386 java/lang/IllegalArgumentException
      // try (392 -> 400): 401 java/lang/IllegalArgumentException
      // try (398 -> 414): 415 java/lang/IllegalArgumentException
      // try (437 -> 446): 447 java/lang/IllegalArgumentException
      // try (444 -> 461): 462 java/lang/IllegalArgumentException
      // try (451 -> 471): 471 java/lang/IllegalArgumentException
      // try (511 -> 524): 525 java/lang/IllegalArgumentException
      // try (518 -> 533): 534 java/lang/IllegalArgumentException
      // try (529 -> 543): 544 java/lang/IllegalArgumentException
      // try (548 -> 554): 554 java/lang/IllegalArgumentException
      // try (676 -> 679): 679 java/lang/IllegalArgumentException
      // try (677 -> 720): 721 java/lang/IllegalArgumentException
      // try (725 -> 796): 797 java/lang/IllegalArgumentException
      // try (731 -> 859): 860 java/lang/IllegalArgumentException
      // try (801 -> 868): 869 java/lang/IllegalArgumentException
      // try (864 -> 877): 877 java/lang/IllegalArgumentException
      // try (882 -> 941): 942 java/lang/IllegalArgumentException
      // try (913 -> 1023): 1024 java/lang/IllegalArgumentException
      // try (946 -> 1079): 1080 java/lang/IllegalArgumentException
      // try (1028 -> 1139): 1140 java/lang/IllegalArgumentException
      // try (1084 -> 1171): 1172 java/lang/IllegalArgumentException
      // try (1144 -> 1177): 1178 java/lang/IllegalArgumentException
      // try (1185 -> 1248): 1249 java/lang/IllegalArgumentException
      // try (1221 -> 1254): 1255 java/lang/IllegalArgumentException
      // try (1262 -> 1369): 1370 java/lang/IllegalArgumentException
      // try (1305 -> 1443): 1444 java/lang/IllegalArgumentException
      // try (1476 -> 1555): 1556 java/lang/IllegalArgumentException
      // try (1563 -> 1670): 1671 java/lang/IllegalArgumentException
      // try (1698 -> 1734): 1735 java/lang/IllegalArgumentException
      // try (1714 -> 1767): 1768 java/lang/IllegalArgumentException
      // try (1739 -> 1773): 1774 java/lang/IllegalArgumentException
      // try (1787 -> 1848): 1848 java/lang/IllegalArgumentException
      // try (1876 -> 1888): 1889 java/lang/IllegalArgumentException
      // try (1882 -> 1898): 1899 java/lang/IllegalArgumentException
      // try (1893 -> 1917): 1918 java/lang/IllegalArgumentException
   }

   int t(Object[] var1) {
      return this.N;
   }

   void B(Object[] param1) {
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
      // 0c: getstatic a/z4.c J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 119193492038400
      // 17: lxor
      // 18: lstore 4
      // 1a: pop2
      // 1b: ldc2_w 7112588312991179342
      // 1e: lload 2
      // 1f: invokedynamic È (JJ)[Ljava/lang/String; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: aload 0
      // 25: getfield a/z4.N I
      // 28: istore 7
      // 2a: aload 0
      // 2b: sipush 25723
      // 2e: ldc2_w 242134191951897211
      // 31: lload 2
      // 32: lxor
      // 33: invokedynamic r (IJ)I bsm=a/z4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: putfield a/z4.N I
      // 3b: bipush 0
      // 3c: istore 8
      // 3e: astore 6
      // 40: iload 8
      // 42: iload 7
      // 44: if_icmpge 8b
      // 47: aload 0
      // 48: getfield a/z4.m La/LH;
      // 4b: aload 0
      // 4c: getfield a/z4.f [J
      // 4f: iload 8
      // 51: laload
      // 52: aload 0
      // 53: getfield a/z4.D [J
      // 56: iload 8
      // 58: laload
      // 59: lload 4
      // 5b: bipush 3
      // 5c: anewarray 4
      // 5f: dup_x2
      // 60: dup_x2
      // 61: pop
      // 62: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 65: bipush 2
      // 66: swap
      // 67: aastore
      // 68: dup_x2
      // 69: dup_x2
      // 6a: pop
      // 6b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6e: bipush 1
      // 6f: swap
      // 70: aastore
      // 71: dup_x2
      // 72: dup_x2
      // 73: pop
      // 74: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 77: bipush 0
      // 78: swap
      // 79: aastore
      // 7a: ldc2_w 7114032649745265449
      // 7d: lload 2
      // 7e: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: aload 6
      // 85: iinc 8 1
      // 88: ifnull 40
      // 8b: lconst_1
      // 8c: lload 2
      // 8d: lcmp
      // 8e: ifge 83
      // 91: return
   }

   @Nullable Jl B(Object[] param1) {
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
      // 04: checkcast a/OB
      // 07: astore 4
      // 09: dup
      // 0a: bipush 0
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 2
      // 13: pop
      // 14: getstatic a/z4.c J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: ldc2_w 7966733781858070133
      // 1d: lload 2
      // 1e: invokedynamic È (JJ)[Ljava/lang/String; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: bipush 0
      // 24: istore 6
      // 26: astore 5
      // 28: iload 6
      // 2a: aload 0
      // 2b: getfield a/z4.k Ljava/util/List;
      // 2e: invokeinterface java/util/List.size ()I 1
      // 33: if_icmpge db
      // 36: aload 0
      // 37: getfield a/z4.k Ljava/util/List;
      // 3a: iload 6
      // 3c: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 41: checkcast a/Nn
      // 44: astore 7
      // 46: aload 5
      // 48: lload 2
      // 49: lconst_1
      // 4a: lcmp
      // 4b: ifle d8
      // 4e: ifnonnull d6
      // 51: aload 7
      // 53: ldc2_w 7969356180196701309
      // 56: lload 2
      // 57: invokedynamic k (Ljava/lang/Object;JJ)La/OB; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: aload 4
      // 5e: if_acmpne d3
      // 61: goto 6e
      // 64: ldc2_w 7965965047697594195
      // 67: lload 2
      // 68: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: aload 7
      // 70: ldc2_w 7969657398295854565
      // 73: lload 2
      // 74: invokedynamic k (Ljava/lang/Object;JJ)I bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: ifge 97
      // 7c: goto 89
      // 7f: ldc2_w 7965965047697594195
      // 82: lload 2
      // 83: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: athrow
      // 89: aconst_null
      // 8a: goto d2
      // 8d: ldc2_w 7965965047697594195
      // 90: lload 2
      // 91: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: athrow
      // 97: new a/Jl
      // 9a: dup
      // 9b: aload 0
      // 9c: getfield a/z4.b La/yw;
      // 9f: ldc2_w 7965469073974431936
      // a2: lload 2
      // a3: invokedynamic I (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: aload 7
      // aa: ldc2_w 7969657398295854565
      // ad: lload 2
      // ae: invokedynamic k (Ljava/lang/Object;JJ)I bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // b8: checkcast a/gM
      // bb: ldc2_w 7968273041556324785
      // be: lload 2
      // bf: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c4: aload 7
      // c6: ldc2_w 7962374485791045569
      // c9: lload 2
      // ca: invokedynamic k (Ljava/lang/Object;JJ)I bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cf: invokespecial a/Jl.<init> (Ljava/lang/String;I)V
      // d2: areturn
      // d3: iinc 6 1
      // d6: aload 5
      // d8: ifnull 28
      // db: aconst_null
      // dc: areturn
      // try (34 -> 46): 47 java/lang/IllegalArgumentException
      // try (40 -> 56): 57 java/lang/IllegalArgumentException
      // try (51 -> 63): 63 java/lang/IllegalArgumentException
   }

   void q(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = c ^ var2;
      long var4 = var2 ^ 84060474817623L;
      long var6 = var2 ^ 13574838023194L;
      long var8 = var2 ^ 105560035341885L;
      c<"I">(this.G, new Object[]{var8}, 5559361139217586734L, var2);
      Object[] var10004 = new Object[]{null, var4};
      var10004[0] = 1L;
      c<"I">(c<"k">(c<"I">(this, var10004, 5561333261709668450L, var2), 5565218148957915358L, var2), new Object[]{var6}, 5563928795865666650L, var2);
      this.k.clear();
      this.N = a<"r">(25723, 242089757166063079L ^ var2);
   }

   private void h(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = c ^ var2;
      long var4 = var2 ^ 119199135254518L;
      long var6 = var2 ^ 112219636217691L;
      long var8 = var2 ^ 48663317778363L;
      Object[] var10004 = new Object[]{null, var4};
      var10004[0] = 1L;
      Nn var11 = c<"I">(this, var10004, -5292588040065905725L, var2);
      String[] var10000 = c<"È">(-5293429535429101965L, var2);
      int var12 = 1;
      String[] var10 = var10000;

      label55: {
         label54:
         while (true) {
            if (var12 < this.k.size()) {
               do {
                  try {
                     var17 = this.k.get(var12);
                     if (var10 != null) {
                        break label54;
                     }

                     c<"i">(var17, (boolean)a<"r">(10020, 8264107063244092681L ^ var2), -5288086751019057823L, var2);
                     var12++;
                     if (var10 == null) {
                        continue label54;
                     }
                  } catch (IllegalArgumentException var14) {
                     throw c<"È">(var14, -5293215236447301803L, var2);
                  }
               } while (1L > var2);
            }

            var12 = this.k.size() - 1;

            label41:
            while (var12 > 0) {
               while (true) {
                  try {
                     var18 = this;
                     Object[] var10001 = var10;
                     if (var2 > 1L) {
                        if (var10 != null) {
                           break label55;
                        }

                        long var19 = c<"k">(this.k.get(var12), -5287963014901066802L, var2);
                        var10004 = new Object[]{null, var6};
                        var10001 = var10004;
                        var10004[0] = var19;
                     }

                     c<"I">(this, var10001, -5292974974778568513L, var2);
                     var12--;
                     if (var10 == null) {
                        break;
                     }
                  } catch (IllegalArgumentException var13) {
                     throw c<"È">(var13, -5293215236447301803L, var2);
                  }

                  if (0L <= var2) {
                     break label41;
                  }
               }
            }

            var17 = var11;
            break;
         }

         c<"I">(c<"k">(var17, -5288773587986975873L, var2), new Object[]{var8}, -5289992504957784069L, var2);
         var18 = this;
      }

      var18.N = a<"r">(25723, 242124843213141574L ^ var2);
   }

   private void P(Object[] var1) {
      long var7 = (Long)var1[1];
      long var5 = (Long)var1[0];
      int var4 = (Integer)var1[2];
      long var2 = (Long)var1[3];
      var2 = c ^ var2;
      long var9 = var2 ^ 83285800740655L;
      long var11 = var2 ^ 13885406558250L;
      long var13 = var2 ^ 12425543724746L;
      Object[] var10004 = new Object[]{null, var9};
      var10004[0] = var7;
      Nn var15 = c<"I">(this, var10004, -7613945475193361638L, var2);
      WA var16 = c<"I">(c<"k">(var15, -7619061808541903962L, var2), new Object[]{var4}, -7614462260615298939L, var2);
      Nn var17 = new Nn(this, var5, var15, var11, null, var16, null);
      jU var10000 = this.L;
      Object[] var10005 = new Object[]{null, var17, var13};
      var10005[0] = var5;
      c<"I">(var10000, var10005, -7617744418731458261L, var2);
      c<"i">(var17, this.k.size(), -7613840762830933748L, var2);
      this.k.add(var17);
   }

   private void W(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 6
      // 004: aaload
      // 005: checkcast java/lang/Long
      // 008: invokevirtual java/lang/Long.longValue ()J
      // 00b: lstore 6
      // 00d: dup
      // 00e: bipush 4
      // 00f: aaload
      // 010: checkcast java/lang/Integer
      // 013: invokevirtual java/lang/Integer.intValue ()I
      // 016: istore 11
      // 018: dup
      // 019: bipush 5
      // 01a: aaload
      // 01b: checkcast java/lang/Integer
      // 01e: invokevirtual java/lang/Integer.intValue ()I
      // 021: istore 12
      // 023: dup
      // 024: bipush 3
      // 025: aaload
      // 026: checkcast java/lang/Long
      // 029: invokevirtual java/lang/Long.longValue ()J
      // 02c: lstore 8
      // 02e: dup
      // 02f: bipush 1
      // 030: aaload
      // 031: checkcast java/lang/Long
      // 034: invokevirtual java/lang/Long.longValue ()J
      // 037: lstore 4
      // 039: dup
      // 03a: bipush 0
      // 03b: aaload
      // 03c: checkcast java/lang/Long
      // 03f: invokevirtual java/lang/Long.longValue ()J
      // 042: lstore 2
      // 043: dup
      // 044: bipush 2
      // 045: aaload
      // 046: checkcast java/lang/Integer
      // 049: invokevirtual java/lang/Integer.intValue ()I
      // 04c: istore 10
      // 04e: pop
      // 04f: getstatic a/z4.c J
      // 052: lload 8
      // 054: lxor
      // 055: lstore 8
      // 057: lload 8
      // 059: dup2
      // 05a: ldc2_w 52801643780985
      // 05d: lxor
      // 05e: lstore 13
      // 060: dup2
      // 061: ldc2_w 45964836963706
      // 064: lxor
      // 065: lstore 15
      // 067: dup2
      // 068: ldc2_w 82399040522605
      // 06b: lxor
      // 06c: lstore 17
      // 06e: dup2
      // 06f: ldc2_w 29997321157060
      // 072: lxor
      // 073: dup2
      // 074: bipush 8
      // 076: lushr
      // 077: lstore 19
      // 079: dup2
      // 07a: bipush 56
      // 07c: lshl
      // 07d: bipush 56
      // 07f: lushr
      // 080: l2i
      // 081: istore 21
      // 083: pop2
      // 084: dup2
      // 085: ldc2_w 11069575813876
      // 088: lxor
      // 089: lstore 22
      // 08b: dup2
      // 08c: ldc2_w 130955047093372
      // 08f: lxor
      // 090: lstore 24
      // 092: dup2
      // 093: ldc2_w 40821273636631
      // 096: lxor
      // 097: lstore 26
      // 099: dup2
      // 09a: ldc2_w 124208973042332
      // 09d: lxor
      // 09e: lstore 28
      // 0a0: pop2
      // 0a1: ldc2_w 7639980248452967164
      // 0a4: lload 8
      // 0a6: invokedynamic È (JJ)[Ljava/lang/String; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: astore 30
      // 0ad: lload 4
      // 0af: lconst_0
      // 0b0: lcmp
      // 0b1: ifne 0c3
      // 0b4: aconst_null
      // 0b5: goto 0e8
      // 0b8: ldc2_w 7639763742891856858
      // 0bb: lload 8
      // 0bd: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: athrow
      // 0c3: aload 0
      // 0c4: lload 4
      // 0c6: lload 13
      // 0c8: bipush 2
      // 0c9: anewarray 4
      // 0cc: dup_x2
      // 0cd: dup_x2
      // 0ce: pop
      // 0cf: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d2: bipush 1
      // 0d3: swap
      // 0d4: aastore
      // 0d5: dup_x2
      // 0d6: dup_x2
      // 0d7: pop
      // 0d8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0db: bipush 0
      // 0dc: swap
      // 0dd: aastore
      // 0de: ldc2_w 7639142172159235916
      // 0e1: lload 8
      // 0e3: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Nn; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: astore 31
      // 0ea: iload 11
      // 0ec: iflt 118
      // 0ef: aload 0
      // 0f0: getfield a/z4.b La/yw;
      // 0f3: ldc2_w 7643728400788933148
      // 0f6: lload 8
      // 0f8: invokedynamic k (Ljava/lang/Object;JJ)La/KI; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: ldc2_w 7643335748202523678
      // 100: lload 8
      // 102: invokedynamic k (Ljava/lang/Object;JJ)[La/Z2; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: iload 11
      // 109: aaload
      // 10a: goto 119
      // 10d: ldc2_w 7639763742891856858
      // 110: lload 8
      // 112: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: aconst_null
      // 119: astore 32
      // 11b: aconst_null
      // 11c: astore 34
      // 11e: bipush 0
      // 11f: istore 35
      // 121: iload 11
      // 123: bipush -1
      // 124: swap
      // 125: dup_x1
      // 126: istore 37
      // 128: aload 30
      // 12a: ifnonnull 17d
      // 12d: if_icmpne 15f
      // 130: goto 13e
      // 133: ldc2_w 7639763742891856858
      // 136: lload 8
      // 138: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: athrow
      // 13e: iload 37
      // 140: sipush 1516
      // 143: ldc2_w 6809111538881760068
      // 146: ldc2_w 8808392238882114256
      // 149: lload 8
      // 14b: lcmp
      // 14c: ifle 16a
      // 14f: lload 8
      // 151: lxor
      // 152: invokedynamic r (IJ)I bsm=a/z4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: ixor
      // 158: istore 38
      // 15a: aload 30
      // 15c: ifnull 5fc
      // 15f: iload 37
      // 161: sipush 21793
      // 164: ldc2_w 4825935742114356109
      // 167: lload 8
      // 169: lxor
      // 16a: invokedynamic r (IJ)I bsm=a/z4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: goto 17d
      // 172: ldc2_w 7639763742891856858
      // 175: lload 8
      // 177: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: athrow
      // 17d: ixor
      // 17e: istore 38
      // 180: lload 8
      // 182: lconst_1
      // 183: lcmp
      // 184: iflt 18c
      // 187: aload 30
      // 189: ifnull 5fc
      // 18c: aload 0
      // 18d: lload 6
      // 18f: bipush 1
      // 190: anewarray 4
      // 193: dup_x2
      // 194: dup_x2
      // 195: pop
      // 196: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 199: bipush 0
      // 19a: swap
      // 19b: aastore
      // 19c: ldc2_w 7640047369783988687
      // 19f: lload 8
      // 1a1: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: istore 36
      // 1a8: aload 30
      // 1aa: iload 36
      // 1ac: istore 35
      // 1ae: new a/It
      // 1b1: dup
      // 1b2: new a/_E
      // 1b5: dup
      // 1b6: aload 0
      // 1b7: lload 6
      // 1b9: sipush 2624
      // 1bc: ldc2_w 8438407818720127299
      // 1bf: lload 8
      // 1c1: lxor
      // 1c2: invokedynamic r (IJ)J bsm=a/z4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: ladd
      // 1c8: lload 19
      // 1ca: iload 21
      // 1cc: i2b
      // 1cd: bipush 3
      // 1ce: anewarray 4
      // 1d1: dup_x1
      // 1d2: swap
      // 1d3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1d6: bipush 2
      // 1d7: swap
      // 1d8: aastore
      // 1d9: dup_x2
      // 1da: dup_x2
      // 1db: pop
      // 1dc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1df: bipush 1
      // 1e0: swap
      // 1e1: aastore
      // 1e2: dup_x2
      // 1e3: dup_x2
      // 1e4: pop
      // 1e5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e8: bipush 0
      // 1e9: swap
      // 1ea: aastore
      // 1eb: ldc2_w 7646278217475458794
      // 1ee: lload 8
      // 1f0: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f5: aload 0
      // 1f6: getfield a/z4.b La/yw;
      // 1f9: ldc2_w 7643728400788933148
      // 1fc: lload 8
      // 1fe: invokedynamic k (Ljava/lang/Object;JJ)La/KI; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 203: ldc2_w 7640382670761256983
      // 206: lload 8
      // 208: invokedynamic k (Ljava/lang/Object;JJ)[La/_A; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20d: iload 36
      // 20f: bipush 1
      // 210: isub
      // 211: aaload
      // 212: ldc2_w 7642762323940997429
      // 215: lload 8
      // 217: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/Class; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21c: invokespecial a/_E.<init> (Ljava/lang/String;Ljava/lang/Class;)V
      // 21f: invokespecial a/It.<init> (La/_E;)V
      // 222: astore 33
      // 224: ifnull 4bc
      // 227: iload 11
      // 229: sipush 26140
      // 22c: ldc2_w 1065333860603717810
      // 22f: lload 8
      // 231: lxor
      // 232: invokedynamic r (IJ)I bsm=a/z4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 237: aload 30
      // 239: ifnonnull 29e
      // 23c: lload 8
      // 23e: lconst_1
      // 23f: lcmp
      // 240: iflt 60f
      // 243: goto 251
      // 246: ldc2_w 7639763742891856858
      // 249: lload 8
      // 24b: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 250: athrow
      // 251: swap
      // 252: ldc2_w -6941642119242960117
      // 255: lload 8
      // 257: lcmp
      // 258: ifge 290
      // 25b: dup_x1
      // 25c: istore 37
      // 25e: if_icmpne 280
      // 261: iload 37
      // 263: lload 8
      // 265: lconst_0
      // 266: lcmp
      // 267: iflt 610
      // 26a: sipush 6802
      // 26d: ldc2_w 2320891408506655794
      // 270: lload 8
      // 272: lxor
      // 273: invokedynamic r (IJ)I bsm=a/z4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 278: ixor
      // 279: istore 38
      // 27b: aload 30
      // 27d: ifnull 5fc
      // 280: iload 37
      // 282: sipush 30470
      // 285: ldc2_w 2729365167118678450
      // 288: lload 8
      // 28a: lxor
      // 28b: invokedynamic r (IJ)I bsm=a/z4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 290: goto 29e
      // 293: ldc2_w 7639763742891856858
      // 296: lload 8
      // 298: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29d: athrow
      // 29e: ixor
      // 29f: lload 8
      // 2a1: lconst_0
      // 2a2: lcmp
      // 2a3: iflt 610
      // 2a6: istore 38
      // 2a8: aload 30
      // 2aa: ifnull 5fc
      // 2ad: aload 0
      // 2ae: lload 6
      // 2b0: bipush 1
      // 2b1: anewarray 4
      // 2b4: dup_x2
      // 2b5: dup_x2
      // 2b6: pop
      // 2b7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2ba: bipush 0
      // 2bb: swap
      // 2bc: aastore
      // 2bd: ldc2_w 7640047369783988687
      // 2c0: lload 8
      // 2c2: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c7: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 2ca: fstore 36
      // 2cc: new a/vr
      // 2cf: dup
      // 2d0: lload 22
      // 2d2: aload 0
      // 2d3: lload 2
      // 2d4: invokespecial a/vr.<init> (JLa/z4;J)V
      // 2d7: astore 34
      // 2d9: aload 34
      // 2db: lload 8
      // 2dd: ldc2_w -3891452570768561590
      // 2e0: lcmp
      // 2e1: ifle 353
      // 2e4: aload 30
      // 2e6: ifnonnull 407
      // 2e9: aload 0
      // 2ea: lload 6
      // 2ec: sipush 22367
      // 2ef: ldc2_w 2921371166455755867
      // 2f2: lload 8
      // 2f4: lxor
      // 2f5: invokedynamic r (IJ)J bsm=a/z4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fa: ladd
      // 2fb: bipush 1
      // 2fc: anewarray 4
      // 2ff: dup_x2
      // 300: dup_x2
      // 301: pop
      // 302: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 305: bipush 0
      // 306: swap
      // 307: aastore
      // 308: ldc2_w 7640047369783988687
      // 30b: lload 8
      // 30d: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 312: ldc2_w 7642968259367315997
      // 315: lload 8
      // 317: invokedynamic i (Ljava/lang/Object;IJJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31c: aload 34
      // 31e: aload 0
      // 31f: lload 6
      // 321: sipush 27950
      // 324: ldc2_w 4988532253745860142
      // 327: lload 8
      // 329: lxor
      // 32a: invokedynamic r (IJ)J bsm=a/z4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32f: ladd
      // 330: bipush 1
      // 331: anewarray 4
      // 334: dup_x2
      // 335: dup_x2
      // 336: pop
      // 337: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 33a: bipush 0
      // 33b: swap
      // 33c: aastore
      // 33d: ldc2_w 7639393588853664554
      // 340: lload 8
      // 342: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 347: ldc2_w 7646826773371044132
      // 34a: lload 8
      // 34c: invokedynamic i (Ljava/lang/Object;JJJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 351: aload 34
      // 353: aload 0
      // 354: getfield a/z4.X La/ld;
      // 357: aload 0
      // 358: lload 6
      // 35a: sipush 25764
      // 35d: ldc2_w 1657197005191727013
      // 360: lload 8
      // 362: lxor
      // 363: invokedynamic r (IJ)J bsm=a/z4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 368: ladd
      // 369: bipush 1
      // 36a: anewarray 4
      // 36d: dup_x2
      // 36e: dup_x2
      // 36f: pop
      // 370: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 373: bipush 0
      // 374: swap
      // 375: aastore
      // 376: ldc2_w 7639393588853664554
      // 379: lload 8
      // 37b: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 380: lload 15
      // 382: bipush 2
      // 383: anewarray 4
      // 386: dup_x2
      // 387: dup_x2
      // 388: pop
      // 389: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 38c: bipush 1
      // 38d: swap
      // 38e: aastore
      // 38f: dup_x2
      // 390: dup_x2
      // 391: pop
      // 392: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 395: bipush 0
      // 396: swap
      // 397: aastore
      // 398: ldc2_w 7641997913681417746
      // 39b: lload 8
      // 39d: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a2: checkcast a/LM
      // 3a5: ldc2_w 7640751315301938087
      // 3a8: lload 8
      // 3aa: invokedynamic i (Ljava/lang/Object;La/LM;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3af: aload 0
      // 3b0: lload 6
      // 3b2: sipush 2624
      // 3b5: ldc2_w 8438407818720127299
      // 3b8: lload 8
      // 3ba: lxor
      // 3bb: invokedynamic r (IJ)J bsm=a/z4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c0: ladd
      // 3c1: bipush 1
      // 3c2: anewarray 4
      // 3c5: dup_x2
      // 3c6: dup_x2
      // 3c7: pop
      // 3c8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3cb: bipush 0
      // 3cc: swap
      // 3cd: aastore
      // 3ce: ldc2_w 7640047369783988687
      // 3d1: lload 8
      // 3d3: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d8: ifeq 405
      // 3db: goto 3e9
      // 3de: ldc2_w 7639763742891856858
      // 3e1: lload 8
      // 3e3: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e8: athrow
      // 3e9: aload 34
      // 3eb: fload 36
      // 3ed: ldc2_w 7645627154063676356
      // 3f0: lload 8
      // 3f2: invokedynamic È (Ljava/lang/Object;FJJ)La/Io; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f7: goto 413
      // 3fa: ldc2_w 7639763742891856858
      // 3fd: lload 8
      // 3ff: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 404: athrow
      // 405: aload 34
      // 407: fload 36
      // 409: ldc2_w 7642607915519740361
      // 40c: lload 8
      // 40e: invokedynamic È (Ljava/lang/Object;FJJ)La/Io; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 413: astore 33
      // 415: aload 34
      // 417: aload 33
      // 419: checkcast a/Io
      // 41c: ldc2_w 7639533987525666817
      // 41f: lload 8
      // 421: invokedynamic i (Ljava/lang/Object;La/Io;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 426: goto 4bc
      // 429: iload 11
      // 42b: aload 30
      // 42d: ifnonnull 48a
      // 430: sipush 17146
      // 433: ldc2_w 5646083910885559373
      // 436: lload 8
      // 438: lload 8
      // 43a: lconst_1
      // 43b: lcmp
      // 43c: ifle 475
      // 43f: lxor
      // 440: invokedynamic r (IJ)I bsm=a/z4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 445: swap
      // 446: dup_x1
      // 447: istore 37
      // 449: if_icmpne 46b
      // 44c: iload 37
      // 44e: sipush 14557
      // 451: ldc2_w 4161351487075464830
      // 454: lload 8
      // 456: lconst_1
      // 457: lcmp
      // 458: ifle 60a
      // 45b: lload 8
      // 45d: lxor
      // 45e: invokedynamic r (IJ)I bsm=a/z4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 463: ixor
      // 464: istore 38
      // 466: aload 30
      // 468: ifnull 5fc
      // 46b: iload 37
      // 46d: sipush 12119
      // 470: ldc2_w 1001999899132994018
      // 473: lload 8
      // 475: lxor
      // 476: invokedynamic r (IJ)I bsm=a/z4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47b: ixor
      // 47c: goto 48a
      // 47f: ldc2_w 7639763742891856858
      // 482: lload 8
      // 484: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 489: athrow
      // 48a: istore 38
      // 48c: aload 30
      // 48e: ifnull 5fc
      // 491: new a/q6
      // 494: dup
      // 495: invokespecial a/q6.<init> ()V
      // 498: ldc2_w -5393414346817665156
      // 49b: lload 8
      // 49d: lcmp
      // 49e: ifge 4ba
      // 4a1: astore 33
      // 4a3: aload 30
      // 4a5: ifnull 4bc
      // 4a8: aload 32
      // 4aa: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 4ad: checkcast a/Z2
      // 4b0: ldc2_w 7645689275426280385
      // 4b3: lload 8
      // 4b5: invokedynamic I (Ljava/lang/Object;JJ)La/OB; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ba: astore 33
      // 4bc: iload 11
      // 4be: sipush 17146
      // 4c1: ldc2_w 5646083910885559373
      // 4c4: lload 8
      // 4c6: lxor
      // 4c7: invokedynamic r (IJ)I bsm=a/z4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4cc: if_icmpeq 4fa
      // 4cf: aload 33
      // 4d1: aload 0
      // 4d2: getfield a/z4.b La/yw;
      // 4d5: ldc2_w 7641472133049692496
      // 4d8: lload 8
      // 4da: invokedynamic k (Ljava/lang/Object;JJ)[La/i2; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4df: iload 12
      // 4e1: aaload
      // 4e2: ldc2_w 7646174607093378543
      // 4e5: lload 8
      // 4e7: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ec: goto 4fa
      // 4ef: ldc2_w 7639763742891856858
      // 4f2: lload 8
      // 4f4: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f9: athrow
      // 4fa: new a/Nn
      // 4fd: dup
      // 4fe: aload 0
      // 4ff: lload 2
      // 500: aload 31
      // 502: lload 24
      // 504: aload 33
      // 506: lload 17
      // 508: aload 33
      // 50a: bipush 2
      // 50b: anewarray 4
      // 50e: dup_x1
      // 50f: swap
      // 510: bipush 1
      // 511: swap
      // 512: aastore
      // 513: dup_x2
      // 514: dup_x2
      // 515: pop
      // 516: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 519: bipush 0
      // 51a: swap
      // 51b: aastore
      // 51c: ldc2_w 7641546426303914388
      // 51f: lload 8
      // 521: invokedynamic È (Ljava/lang/Object;JJ)La/WA; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 526: aload 32
      // 528: invokespecial a/Nn.<init> (La/z4;JLa/Nn;JLa/OB;La/WA;La/Z2;)V
      // 52b: astore 36
      // 52d: lconst_1
      // 52e: lload 8
      // 530: lcmp
      // 531: ifge 5a4
      // 534: aload 36
      // 536: aload 30
      // 538: ifnonnull 5c7
      // 53b: aload 34
      // 53d: ldc2_w 7646357493522261782
      // 540: lload 8
      // 542: invokedynamic i (Ljava/lang/Object;La/vr;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 547: aload 36
      // 549: iload 35
      // 54b: ldc2_w 7646864730977047206
      // 54e: lload 8
      // 550: invokedynamic i (Ljava/lang/Object;IJJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 555: aload 0
      // 556: getfield a/z4.L La/jU;
      // 559: lload 2
      // 55a: aload 36
      // 55c: lload 28
      // 55e: bipush 3
      // 55f: anewarray 4
      // 562: dup_x2
      // 563: dup_x2
      // 564: pop
      // 565: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 568: bipush 2
      // 569: swap
      // 56a: aastore
      // 56b: dup_x1
      // 56c: swap
      // 56d: bipush 1
      // 56e: swap
      // 56f: aastore
      // 570: dup_x2
      // 571: dup_x2
      // 572: pop
      // 573: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 576: bipush 0
      // 577: swap
      // 578: aastore
      // 579: ldc2_w 7646600298985028989
      // 57c: lload 8
      // 57e: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 583: aload 36
      // 585: aload 0
      // 586: getfield a/z4.k Ljava/util/List;
      // 589: invokeinterface java/util/List.size ()I 1
      // 58e: ldc2_w 7638192448597609818
      // 591: lload 8
      // 593: invokedynamic i (Ljava/lang/Object;IJJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 598: aload 0
      // 599: getfield a/z4.k Ljava/util/List;
      // 59c: aload 36
      // 59e: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 5a3: pop
      // 5a4: aload 31
      // 5a6: ifnull 5fb
      // 5a9: goto 5b7
      // 5ac: ldc2_w 7639763742891856858
      // 5af: lload 8
      // 5b1: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b6: athrow
      // 5b7: aload 31
      // 5b9: goto 5c7
      // 5bc: ldc2_w 7639763742891856858
      // 5bf: lload 8
      // 5c1: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c6: athrow
      // 5c7: ldc2_w 7644257962859737072
      // 5ca: lload 8
      // 5cc: invokedynamic k (Ljava/lang/Object;JJ)La/WA; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d1: iload 10
      // 5d3: aload 33
      // 5d5: lload 26
      // 5d7: bipush 3
      // 5d8: anewarray 4
      // 5db: dup_x2
      // 5dc: dup_x2
      // 5dd: pop
      // 5de: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5e1: bipush 2
      // 5e2: swap
      // 5e3: aastore
      // 5e4: dup_x1
      // 5e5: swap
      // 5e6: bipush 1
      // 5e7: swap
      // 5e8: aastore
      // 5e9: dup_x1
      // 5ea: swap
      // 5eb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5ee: bipush 0
      // 5ef: swap
      // 5f0: aastore
      // 5f1: ldc2_w 7646694113741908873
      // 5f4: lload 8
      // 5f6: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5fb: return
      // 5fc: iload 38
      // 5fe: iload 37
      // 600: ixor
      // 601: sipush 1516
      // 604: ldc2_w 6809111538881760068
      // 607: lload 8
      // 609: lxor
      // 60a: invokedynamic r (IJ)I bsm=a/z4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60f: ixor
      // 610: tableswitch 40 0 5 -1156 -867 -383 -360 -487 -1001
      // 638: aconst_null
      // 639: athrow
      // try (97 -> 103): 103 java/lang/IllegalArgumentException
      // try (130 -> 143): 143 java/lang/IllegalArgumentException
      // try (158 -> 161): 162 java/lang/IllegalArgumentException
      // try (178 -> 186): 187 java/lang/IllegalArgumentException
      // try (275 -> 284): 289 java/lang/IllegalArgumentException
      // try (313 -> 321): 322 java/lang/IllegalArgumentException
      // try (357 -> 479): 480 java/lang/IllegalArgumentException
      // try (364 -> 490): 490 java/lang/IllegalArgumentException
      // try (535 -> 544): 545 java/lang/IllegalArgumentException
      // try (569 -> 587): 588 java/lang/IllegalArgumentException
      // try (625 -> 680): 681 java/lang/IllegalArgumentException
      // try (628 -> 686): 687 java/lang/IllegalArgumentException
   }

   private void f(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 5
      // 016: dup
      // 017: bipush 3
      // 018: aaload
      // 019: checkcast java/lang/Integer
      // 01c: invokevirtual java/lang/Integer.intValue ()I
      // 01f: istore 8
      // 021: dup
      // 022: bipush 5
      // 023: aaload
      // 024: checkcast java/lang/Integer
      // 027: invokevirtual java/lang/Integer.intValue ()I
      // 02a: istore 9
      // 02c: dup
      // 02d: bipush 4
      // 02e: aaload
      // 02f: checkcast java/lang/Integer
      // 032: invokevirtual java/lang/Integer.intValue ()I
      // 035: istore 7
      // 037: dup
      // 038: bipush 0
      // 039: aaload
      // 03a: checkcast java/lang/Long
      // 03d: invokevirtual java/lang/Long.longValue ()J
      // 040: lstore 3
      // 041: pop
      // 042: iload 2
      // 043: i2l
      // 044: bipush 48
      // 046: lshl
      // 047: iload 7
      // 049: i2l
      // 04a: bipush 48
      // 04c: lshl
      // 04d: bipush 16
      // 04f: lushr
      // 050: lor
      // 051: iload 9
      // 053: i2l
      // 054: bipush 32
      // 056: lshl
      // 057: bipush 32
      // 059: lushr
      // 05a: lor
      // 05b: getstatic a/z4.c J
      // 05e: lxor
      // 05f: lstore 10
      // 061: lload 10
      // 063: dup2
      // 064: ldc2_w 10798152453331
      // 067: lxor
      // 068: lstore 12
      // 06a: dup2
      // 06b: ldc2_w 61301307036855
      // 06e: lxor
      // 06f: lstore 14
      // 071: dup2
      // 072: ldc2_w 109709616879273
      // 075: lxor
      // 076: lstore 16
      // 078: dup2
      // 079: ldc2_w 26093621399999
      // 07c: lxor
      // 07d: lstore 18
      // 07f: dup2
      // 080: ldc2_w 64368811643456
      // 083: lxor
      // 084: lstore 20
      // 086: dup2
      // 087: ldc2_w 51816594695524
      // 08a: lxor
      // 08b: lstore 22
      // 08d: dup2
      // 08e: ldc2_w 130714712744647
      // 091: lxor
      // 092: lstore 24
      // 094: pop2
      // 095: ldc2_w -1740928998024894676
      // 098: lload 10
      // 09a: invokedynamic È (JJ)[Ljava/lang/String; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: aload 0
      // 0a0: lload 3
      // 0a1: lload 16
      // 0a3: bipush 2
      // 0a4: anewarray 4
      // 0a7: dup_x2
      // 0a8: dup_x2
      // 0a9: pop
      // 0aa: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ad: bipush 1
      // 0ae: swap
      // 0af: aastore
      // 0b0: dup_x2
      // 0b1: dup_x2
      // 0b2: pop
      // 0b3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b6: bipush 0
      // 0b7: swap
      // 0b8: aastore
      // 0b9: ldc2_w -1741770905429255524
      // 0bc: lload 10
      // 0be: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Nn; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: astore 27
      // 0c5: astore 26
      // 0c7: aload 0
      // 0c8: lload 5
      // 0ca: lload 16
      // 0cc: bipush 2
      // 0cd: anewarray 4
      // 0d0: dup_x2
      // 0d1: dup_x2
      // 0d2: pop
      // 0d3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d6: bipush 1
      // 0d7: swap
      // 0d8: aastore
      // 0d9: dup_x2
      // 0da: dup_x2
      // 0db: pop
      // 0dc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0df: bipush 0
      // 0e0: swap
      // 0e1: aastore
      // 0e2: ldc2_w -1741770905429255524
      // 0e5: lload 10
      // 0e7: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Nn; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: astore 28
      // 0ee: aload 27
      // 0f0: aload 26
      // 0f2: ifnonnull 1e7
      // 0f5: ldc2_w -1746926759766541020
      // 0f8: lload 10
      // 0fa: invokedynamic k (Ljava/lang/Object;JJ)La/OB; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: ifnonnull 1b5
      // 102: goto 110
      // 105: ldc2_w -1741284025559097846
      // 108: lload 10
      // 10a: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: athrow
      // 110: aload 27
      // 112: iload 7
      // 114: iflt 1e7
      // 117: aload 26
      // 119: ifnonnull 1e7
      // 11c: goto 12a
      // 11f: ldc2_w -1741284025559097846
      // 122: lload 10
      // 124: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: athrow
      // 12a: ldc2_w -1745831089740307936
      // 12d: lload 10
      // 12f: invokedynamic k (Ljava/lang/Object;JJ)La/WA; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: lload 22
      // 136: bipush 1
      // 137: anewarray 4
      // 13a: dup_x2
      // 13b: dup_x2
      // 13c: pop
      // 13d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 140: bipush 0
      // 141: swap
      // 142: aastore
      // 143: ldc2_w -1745674706704976050
      // 146: lload 10
      // 148: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: ifeq 1b5
      // 150: goto 15e
      // 153: ldc2_w -1741284025559097846
      // 156: lload 10
      // 158: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: athrow
      // 15e: aload 28
      // 160: iload 2
      // 161: iflt 3af
      // 164: ldc2_w -1745831089740307936
      // 167: lload 10
      // 169: invokedynamic k (Ljava/lang/Object;JJ)La/WA; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: iload 8
      // 170: aload 27
      // 172: ldc2_w -1745831089740307936
      // 175: lload 10
      // 177: invokedynamic k (Ljava/lang/Object;JJ)La/WA; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: lload 12
      // 17e: bipush 3
      // 17f: anewarray 4
      // 182: dup_x2
      // 183: dup_x2
      // 184: pop
      // 185: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 188: bipush 2
      // 189: swap
      // 18a: aastore
      // 18b: dup_x1
      // 18c: swap
      // 18d: bipush 1
      // 18e: swap
      // 18f: aastore
      // 190: dup_x1
      // 191: swap
      // 192: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 195: bipush 0
      // 196: swap
      // 197: aastore
      // 198: ldc2_w -1738985936826984924
      // 19b: lload 10
      // 19d: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: aload 26
      // 1a4: ifnull 3ad
      // 1a7: goto 1b5
      // 1aa: ldc2_w -1741284025559097846
      // 1ad: lload 10
      // 1af: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: athrow
      // 1b5: aload 27
      // 1b7: iload 9
      // 1b9: ifgt 285
      // 1bc: aload 26
      // 1be: ifnonnull 285
      // 1c1: goto 1cf
      // 1c4: ldc2_w -1741284025559097846
      // 1c7: lload 10
      // 1c9: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: athrow
      // 1cf: ldc2_w -1746894097778370359
      // 1d2: lload 10
      // 1d4: invokedynamic k (Ljava/lang/Object;JJ)La/Nn; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: goto 1e7
      // 1dc: ldc2_w -1741284025559097846
      // 1df: lload 10
      // 1e1: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: athrow
      // 1e7: aload 28
      // 1e9: if_acmpne 254
      // 1ec: aload 28
      // 1ee: iload 2
      // 1ef: iflt 3af
      // 1f2: ldc2_w -1745831089740307936
      // 1f5: lload 10
      // 1f7: invokedynamic k (Ljava/lang/Object;JJ)La/WA; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fc: aload 27
      // 1fe: lload 20
      // 200: bipush 1
      // 201: anewarray 4
      // 204: dup_x2
      // 205: dup_x2
      // 206: pop
      // 207: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 20a: bipush 0
      // 20b: swap
      // 20c: aastore
      // 20d: ldc2_w -1740143899817435780
      // 210: lload 10
      // 212: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 217: lload 14
      // 219: dup2_x1
      // 21a: pop2
      // 21b: iload 8
      // 21d: bipush 3
      // 21e: anewarray 4
      // 221: dup_x1
      // 222: swap
      // 223: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 226: bipush 2
      // 227: swap
      // 228: aastore
      // 229: dup_x1
      // 22a: swap
      // 22b: bipush 1
      // 22c: swap
      // 22d: aastore
      // 22e: dup_x2
      // 22f: dup_x2
      // 230: pop
      // 231: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 234: bipush 0
      // 235: swap
      // 236: aastore
      // 237: ldc2_w -1747373765613805242
      // 23a: lload 10
      // 23c: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 241: aload 26
      // 243: ifnull 3ad
      // 246: goto 254
      // 249: ldc2_w -1741284025559097846
      // 24c: lload 10
      // 24e: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 253: athrow
      // 254: aload 27
      // 256: iload 2
      // 257: iflt 2e7
      // 25a: aload 26
      // 25c: ifnonnull 2e7
      // 25f: goto 26d
      // 262: ldc2_w -1741284025559097846
      // 265: lload 10
      // 267: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26c: athrow
      // 26d: ldc2_w -1746894097778370359
      // 270: lload 10
      // 272: invokedynamic k (Ljava/lang/Object;JJ)La/Nn; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 277: goto 285
      // 27a: ldc2_w -1741284025559097846
      // 27d: lload 10
      // 27f: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 284: athrow
      // 285: ifnull 2e5
      // 288: aload 27
      // 28a: ldc2_w -1746894097778370359
      // 28d: lload 10
      // 28f: invokedynamic k (Ljava/lang/Object;JJ)La/Nn; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 294: ldc2_w -1745831089740307936
      // 297: lload 10
      // 299: invokedynamic k (Ljava/lang/Object;JJ)La/WA; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29e: aload 27
      // 2a0: lload 20
      // 2a2: bipush 1
      // 2a3: anewarray 4
      // 2a6: dup_x2
      // 2a7: dup_x2
      // 2a8: pop
      // 2a9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2ac: bipush 0
      // 2ad: swap
      // 2ae: aastore
      // 2af: ldc2_w -1740143899817435780
      // 2b2: lload 10
      // 2b4: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b9: lload 18
      // 2bb: bipush 2
      // 2bc: anewarray 4
      // 2bf: dup_x2
      // 2c0: dup_x2
      // 2c1: pop
      // 2c2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2c5: bipush 1
      // 2c6: swap
      // 2c7: aastore
      // 2c8: dup_x1
      // 2c9: swap
      // 2ca: bipush 0
      // 2cb: swap
      // 2cc: aastore
      // 2cd: ldc2_w -1746533189905907154
      // 2d0: lload 10
      // 2d2: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d7: goto 2e5
      // 2da: ldc2_w -1741284025559097846
      // 2dd: lload 10
      // 2df: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e4: athrow
      // 2e5: aload 27
      // 2e7: aload 26
      // 2e9: ifnonnull 36f
      // 2ec: ldc2_w -1746926759766541020
      // 2ef: lload 10
      // 2f1: invokedynamic k (Ljava/lang/Object;JJ)La/OB; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f6: ifnonnull 35f
      // 2f9: goto 307
      // 2fc: ldc2_w -1741284025559097846
      // 2ff: lload 10
      // 301: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 306: athrow
      // 307: aload 28
      // 309: iload 7
      // 30b: ifle 3af
      // 30e: ldc2_w -1745831089740307936
      // 311: lload 10
      // 313: invokedynamic k (Ljava/lang/Object;JJ)La/WA; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 318: iload 8
      // 31a: aload 27
      // 31c: ldc2_w -1745831089740307936
      // 31f: lload 10
      // 321: invokedynamic k (Ljava/lang/Object;JJ)La/WA; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 326: lload 12
      // 328: bipush 3
      // 329: anewarray 4
      // 32c: dup_x2
      // 32d: dup_x2
      // 32e: pop
      // 32f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 332: bipush 2
      // 333: swap
      // 334: aastore
      // 335: dup_x1
      // 336: swap
      // 337: bipush 1
      // 338: swap
      // 339: aastore
      // 33a: dup_x1
      // 33b: swap
      // 33c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 33f: bipush 0
      // 340: swap
      // 341: aastore
      // 342: ldc2_w -1738985936826984924
      // 345: lload 10
      // 347: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34c: aload 26
      // 34e: ifnull 3ad
      // 351: goto 35f
      // 354: ldc2_w -1741284025559097846
      // 357: lload 10
      // 359: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35e: athrow
      // 35f: aload 28
      // 361: goto 36f
      // 364: ldc2_w -1741284025559097846
      // 367: lload 10
      // 369: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36e: athrow
      // 36f: ldc2_w -1745831089740307936
      // 372: lload 10
      // 374: invokedynamic k (Ljava/lang/Object;JJ)La/WA; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 379: iload 8
      // 37b: aload 27
      // 37d: ldc2_w -1746926759766541020
      // 380: lload 10
      // 382: invokedynamic k (Ljava/lang/Object;JJ)La/OB; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 387: lload 24
      // 389: bipush 3
      // 38a: anewarray 4
      // 38d: dup_x2
      // 38e: dup_x2
      // 38f: pop
      // 390: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 393: bipush 2
      // 394: swap
      // 395: aastore
      // 396: dup_x1
      // 397: swap
      // 398: bipush 1
      // 399: swap
      // 39a: aastore
      // 39b: dup_x1
      // 39c: swap
      // 39d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3a0: bipush 0
      // 3a1: swap
      // 3a2: aastore
      // 3a3: ldc2_w -1743227263200090535
      // 3a6: lload 10
      // 3a8: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ad: aload 27
      // 3af: aload 28
      // 3b1: ldc2_w -1746894097778370359
      // 3b4: lload 10
      // 3b6: invokedynamic i (Ljava/lang/Object;La/Nn;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bb: return
      // try (139 -> 146): 147 java/lang/IllegalArgumentException
      // try (142 -> 156): 157 java/lang/IllegalArgumentException
      // try (151 -> 178): 179 java/lang/IllegalArgumentException
      // try (161 -> 220): 221 java/lang/IllegalArgumentException
      // try (183 -> 230): 231 java/lang/IllegalArgumentException
      // try (225 -> 238): 239 java/lang/IllegalArgumentException
      // try (243 -> 294): 295 java/lang/IllegalArgumentException
      // try (245 -> 304): 305 java/lang/IllegalArgumentException
      // try (299 -> 312): 313 java/lang/IllegalArgumentException
      // try (317 -> 357): 358 java/lang/IllegalArgumentException
      // try (363 -> 369): 370 java/lang/IllegalArgumentException
      // try (365 -> 411): 412 java/lang/IllegalArgumentException
      // try (374 -> 417): 418 java/lang/IllegalArgumentException
   }

   private void d(Object[] param1) {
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
      // 004: checkcast a/jR
      // 007: astore 2
      // 008: dup
      // 009: bipush 2
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 5
      // 013: dup
      // 014: bipush 0
      // 015: aaload
      // 016: checkcast java/lang/Long
      // 019: invokevirtual java/lang/Long.longValue ()J
      // 01c: lstore 3
      // 01d: pop
      // 01e: getstatic a/z4.c J
      // 021: lload 5
      // 023: lxor
      // 024: lstore 5
      // 026: lload 5
      // 028: dup2
      // 029: ldc2_w 56577365847895
      // 02c: lxor
      // 02d: lstore 7
      // 02f: dup2
      // 030: ldc2_w 87281437943473
      // 033: lxor
      // 034: lstore 9
      // 036: dup2
      // 037: ldc2_w 131987096838210
      // 03a: lxor
      // 03b: lstore 11
      // 03d: dup2
      // 03e: ldc2_w 64997563326887
      // 041: lxor
      // 042: lstore 13
      // 044: dup2
      // 045: ldc2_w 30676945299595
      // 048: lxor
      // 049: lstore 15
      // 04b: dup2
      // 04c: ldc2_w 4739596665550
      // 04f: lxor
      // 050: lstore 17
      // 052: pop2
      // 053: ldc2_w 6327230830706431796
      // 056: lload 5
      // 058: invokedynamic È (JJ)[Ljava/lang/String; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: aload 0
      // 05e: lload 3
      // 05f: lload 9
      // 061: bipush 2
      // 062: anewarray 4
      // 065: dup_x2
      // 066: dup_x2
      // 067: pop
      // 068: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 06b: bipush 1
      // 06c: swap
      // 06d: aastore
      // 06e: dup_x2
      // 06f: dup_x2
      // 070: pop
      // 071: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 074: bipush 0
      // 075: swap
      // 076: aastore
      // 077: ldc2_w 6326379010249190020
      // 07a: lload 5
      // 07c: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Nn; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: astore 20
      // 083: astore 19
      // 085: aload 20
      // 087: aload 19
      // 089: ifnonnull 0b5
      // 08c: ldc2_w 6330343316128082129
      // 08f: lload 5
      // 091: invokedynamic k (Ljava/lang/Object;JJ)La/Nn; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: ifnonnull 0b3
      // 099: goto 0a7
      // 09c: ldc2_w 6326884306951630354
      // 09f: lload 5
      // 0a1: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: athrow
      // 0a7: return
      // 0a8: ldc2_w 6326884306951630354
      // 0ab: lload 5
      // 0ad: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: athrow
      // 0b3: aload 20
      // 0b5: aload 19
      // 0b7: ifnonnull 1fe
      // 0ba: ldc2_w 6330240250783796540
      // 0bd: lconst_1
      // 0be: lload 5
      // 0c0: lcmp
      // 0c1: ifgt 1e9
      // 0c4: lload 5
      // 0c6: invokedynamic k (Ljava/lang/Object;JJ)La/OB; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: ifnonnull 1e4
      // 0ce: goto 0dc
      // 0d1: ldc2_w 6326884306951630354
      // 0d4: lload 5
      // 0d6: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: athrow
      // 0dc: aload 20
      // 0de: ldc2_w 6330343316128082129
      // 0e1: lload 5
      // 0e3: invokedynamic k (Ljava/lang/Object;JJ)La/Nn; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: ldc2_w 6331396393983709752
      // 0eb: lload 5
      // 0ed: invokedynamic k (Ljava/lang/Object;JJ)La/WA; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: astore 21
      // 0f4: aload 21
      // 0f6: aload 20
      // 0f8: ldc2_w 6331396393983709752
      // 0fb: lload 5
      // 0fd: invokedynamic k (Ljava/lang/Object;JJ)La/WA; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: lload 7
      // 104: bipush 2
      // 105: anewarray 4
      // 108: dup_x2
      // 109: dup_x2
      // 10a: pop
      // 10b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10e: bipush 1
      // 10f: swap
      // 110: aastore
      // 111: dup_x1
      // 112: swap
      // 113: bipush 0
      // 114: swap
      // 115: aastore
      // 116: ldc2_w 6326123588335199178
      // 119: lload 5
      // 11b: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: istore 22
      // 122: aload 2
      // 123: lload 5
      // 125: lconst_0
      // 126: lcmp
      // 127: iflt 141
      // 12a: aload 19
      // 12c: ifnonnull 141
      // 12f: ifnull 1ab
      // 132: goto 140
      // 135: ldc2_w 6326884306951630354
      // 138: lload 5
      // 13a: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: athrow
      // 140: aload 2
      // 141: aload 21
      // 143: lload 17
      // 145: dup2_x2
      // 146: pop2
      // 147: bipush 3
      // 148: anewarray 4
      // 14b: dup_x1
      // 14c: swap
      // 14d: bipush 2
      // 14e: swap
      // 14f: aastore
      // 150: dup_x1
      // 151: swap
      // 152: bipush 1
      // 153: swap
      // 154: aastore
      // 155: dup_x2
      // 156: dup_x2
      // 157: pop
      // 158: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 15b: bipush 0
      // 15c: swap
      // 15d: aastore
      // 15e: ldc2_w 6331629589621871195
      // 161: lload 5
      // 163: invokedynamic È (Ljava/lang/Object;JJ)Z bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: ifeq 1ab
      // 16b: aload 21
      // 16d: iload 22
      // 16f: lload 11
      // 171: bipush 2
      // 172: anewarray 4
      // 175: dup_x2
      // 176: dup_x2
      // 177: pop
      // 178: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 17b: bipush 1
      // 17c: swap
      // 17d: aastore
      // 17e: dup_x1
      // 17f: swap
      // 180: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 183: bipush 0
      // 184: swap
      // 185: aastore
      // 186: ldc2_w 6331730896700971282
      // 189: lload 5
      // 18b: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)La/WA; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: pop
      // 191: lconst_0
      // 192: lload 5
      // 194: lcmp
      // 195: ifgt 1df
      // 198: aload 19
      // 19a: ifnull 1df
      // 19d: goto 1ab
      // 1a0: ldc2_w 6326884306951630354
      // 1a3: lload 5
      // 1a5: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: athrow
      // 1ab: aload 21
      // 1ad: iload 22
      // 1af: lload 15
      // 1b1: bipush 2
      // 1b2: anewarray 4
      // 1b5: dup_x2
      // 1b6: dup_x2
      // 1b7: pop
      // 1b8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1bb: bipush 1
      // 1bc: swap
      // 1bd: aastore
      // 1be: dup_x1
      // 1bf: swap
      // 1c0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1c3: bipush 0
      // 1c4: swap
      // 1c5: aastore
      // 1c6: ldc2_w 6332042993220423012
      // 1c9: lload 5
      // 1cb: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)La/WA; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: pop
      // 1d1: goto 1df
      // 1d4: ldc2_w 6326884306951630354
      // 1d7: lload 5
      // 1d9: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1de: athrow
      // 1df: aload 19
      // 1e1: ifnull 232
      // 1e4: aload 20
      // 1e6: ldc2_w 6330343316128082129
      // 1e9: lload 5
      // 1eb: invokedynamic k (Ljava/lang/Object;JJ)La/Nn; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0: goto 1fe
      // 1f3: ldc2_w 6326884306951630354
      // 1f6: lload 5
      // 1f8: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fd: athrow
      // 1fe: ldc2_w 6331396393983709752
      // 201: lload 5
      // 203: invokedynamic k (Ljava/lang/Object;JJ)La/WA; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 208: aload 20
      // 20a: ldc2_w 6330240250783796540
      // 20d: lload 5
      // 20f: invokedynamic k (Ljava/lang/Object;JJ)La/OB; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: lload 13
      // 216: bipush 2
      // 217: anewarray 4
      // 21a: dup_x2
      // 21b: dup_x2
      // 21c: pop
      // 21d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 220: bipush 1
      // 221: swap
      // 222: aastore
      // 223: dup_x1
      // 224: swap
      // 225: bipush 0
      // 226: swap
      // 227: aastore
      // 228: ldc2_w 6330721833114808886
      // 22b: lload 5
      // 22d: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: return
      // try (76 -> 83): 84 java/lang/IllegalArgumentException
      // try (79 -> 89): 89 java/lang/IllegalArgumentException
      // try (94 -> 104): 105 java/lang/IllegalArgumentException
      // try (141 -> 149): 150 java/lang/IllegalArgumentException
      // try (155 -> 210): 211 java/lang/IllegalArgumentException
      // try (182 -> 237): 238 java/lang/IllegalArgumentException
      // try (242 -> 248): 249 java/lang/IllegalArgumentException
   }

   private void E(Object[] param1) {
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
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 4
      // 016: pop
      // 017: getstatic a/z4.c J
      // 01a: lload 4
      // 01c: lxor
      // 01d: lstore 4
      // 01f: lload 4
      // 021: dup2
      // 022: ldc2_w 39230045715296
      // 025: lxor
      // 026: lstore 6
      // 028: dup2
      // 029: ldc2_w 96556556926070
      // 02c: lxor
      // 02d: lstore 8
      // 02f: dup2
      // 030: ldc2_w 109429544989485
      // 033: lxor
      // 034: lstore 10
      // 036: dup2
      // 037: ldc2_w 135107833331593
      // 03a: lxor
      // 03b: lstore 12
      // 03d: dup2
      // 03e: ldc2_w 122364892678317
      // 041: lxor
      // 042: lstore 14
      // 044: dup2
      // 045: ldc2_w 43221602961466
      // 048: lxor
      // 049: lstore 16
      // 04b: dup2
      // 04c: ldc2_w 94201729862133
      // 04f: lxor
      // 050: lstore 18
      // 052: dup2
      // 053: ldc2_w 36747413730695
      // 056: lxor
      // 057: lstore 20
      // 059: dup2
      // 05a: ldc2_w 139143661474990
      // 05d: lxor
      // 05e: lstore 22
      // 060: dup2
      // 061: ldc2_w 32666827771020
      // 064: lxor
      // 065: lstore 24
      // 067: pop2
      // 068: aload 0
      // 069: lload 2
      // 06a: lload 6
      // 06c: bipush 2
      // 06d: anewarray 4
      // 070: dup_x2
      // 071: dup_x2
      // 072: pop
      // 073: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 076: bipush 1
      // 077: swap
      // 078: aastore
      // 079: dup_x2
      // 07a: dup_x2
      // 07b: pop
      // 07c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 07f: bipush 0
      // 080: swap
      // 081: aastore
      // 082: ldc2_w -8495269953148471467
      // 085: lload 4
      // 087: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Nn; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: astore 27
      // 08e: ldc2_w -8493865696004748571
      // 091: lload 4
      // 093: invokedynamic È (JJ)[Ljava/lang/String; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: aload 27
      // 09a: lload 24
      // 09c: bipush 1
      // 09d: anewarray 4
      // 0a0: dup_x2
      // 0a1: dup_x2
      // 0a2: pop
      // 0a3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a6: bipush 0
      // 0a7: swap
      // 0a8: aastore
      // 0a9: ldc2_w -8498732950613632631
      // 0ac: lload 4
      // 0ae: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: astore 26
      // 0b5: aload 27
      // 0b7: ldc2_w -8502008113014467587
      // 0ba: lload 4
      // 0bc: invokedynamic k (Ljava/lang/Object;JJ)La/lJ; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: astore 28
      // 0c3: aload 28
      // 0c5: aload 26
      // 0c7: ifnonnull 0dd
      // 0ca: ifnull 187
      // 0cd: goto 0db
      // 0d0: ldc2_w -8494643158746745917
      // 0d3: lload 4
      // 0d5: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: athrow
      // 0db: aload 28
      // 0dd: aload 26
      // 0df: lconst_0
      // 0e0: lload 4
      // 0e2: lcmp
      // 0e3: ifge 0ff
      // 0e6: ifnonnull 173
      // 0e9: lload 18
      // 0eb: bipush 1
      // 0ec: anewarray 4
      // 0ef: dup_x2
      // 0f0: dup_x2
      // 0f1: pop
      // 0f2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f5: bipush 0
      // 0f6: lconst_0
      // 0f7: lload 4
      // 0f9: lcmp
      // 0fa: ifgt 157
      // 0fd: swap
      // 0fe: aastore
      // 0ff: ldc2_w -8499575779348778391
      // 102: lload 4
      // 104: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: ifeq 148
      // 10c: goto 11a
      // 10f: ldc2_w -8494643158746745917
      // 112: lload 4
      // 114: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: athrow
      // 11a: aload 28
      // 11c: lload 20
      // 11e: bipush 1
      // 11f: anewarray 4
      // 122: dup_x2
      // 123: dup_x2
      // 124: pop
      // 125: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 128: bipush 0
      // 129: swap
      // 12a: aastore
      // 12b: ldc2_w -8501257273050453507
      // 12e: lload 4
      // 130: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: aload 26
      // 137: ifnull 187
      // 13a: goto 148
      // 13d: ldc2_w -8494643158746745917
      // 140: lload 4
      // 142: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: athrow
      // 148: aload 28
      // 14a: lload 22
      // 14c: bipush 1
      // 14d: anewarray 4
      // 150: dup_x2
      // 151: dup_x2
      // 152: pop
      // 153: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 156: bipush 0
      // 157: swap
      // 158: aastore
      // 159: ldc2_w -8501511081318535941
      // 15c: lload 4
      // 15e: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: aload 28
      // 165: goto 173
      // 168: ldc2_w -8494643158746745917
      // 16b: lload 4
      // 16d: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: athrow
      // 173: ldc2_w -8499016439305607286
      // 176: lload 4
      // 178: invokedynamic k (Ljava/lang/Object;JJ)La/Uj; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: ldc2_w -8499341567439862394
      // 180: lload 4
      // 182: invokedynamic I (Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: aload 27
      // 189: ldc2_w -8500393144280419072
      // 18c: lload 4
      // 18e: invokedynamic k (Ljava/lang/Object;JJ)La/Nn; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: astore 29
      // 195: aload 29
      // 197: ifnull 1f0
      // 19a: aload 29
      // 19c: aload 26
      // 19e: lload 4
      // 1a0: lconst_0
      // 1a1: lcmp
      // 1a2: ifle 1aa
      // 1a5: ifnonnull 1fb
      // 1a8: aload 26
      // 1aa: lload 4
      // 1ac: lconst_1
      // 1ad: lcmp
      // 1ae: iflt 1fd
      // 1b1: ifnonnull 1fb
      // 1b4: goto 1c2
      // 1b7: ldc2_w -8494643158746745917
      // 1ba: lload 4
      // 1bc: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: athrow
      // 1c2: ldc2_w -8500285687332613907
      // 1c5: lload 4
      // 1c7: invokedynamic k (Ljava/lang/Object;JJ)La/OB; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: ifnonnull 1f0
      // 1cf: goto 1dd
      // 1d2: ldc2_w -8494643158746745917
      // 1d5: lload 4
      // 1d7: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dc: athrow
      // 1dd: aload 29
      // 1df: ldc2_w -8500393144280419072
      // 1e2: lload 4
      // 1e4: invokedynamic k (Ljava/lang/Object;JJ)La/Nn; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: astore 29
      // 1eb: aload 26
      // 1ed: ifnull 195
      // 1f0: lload 4
      // 1f2: ldc2_w -1825770748176132950
      // 1f5: lcmp
      // 1f6: iflt 237
      // 1f9: aload 29
      // 1fb: aload 26
      // 1fd: ifnonnull 213
      // 200: ifnull 237
      // 203: goto 211
      // 206: ldc2_w -8494643158746745917
      // 209: lload 4
      // 20b: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 210: athrow
      // 211: aload 29
      // 213: ldc2_w -8499771499658214921
      // 216: lload 4
      // 218: invokedynamic k (Ljava/lang/Object;JJ)Z bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21d: aload 26
      // 21f: ifnonnull 234
      // 222: ifeq 237
      // 225: goto 233
      // 228: ldc2_w -8494643158746745917
      // 22b: lload 4
      // 22d: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: athrow
      // 233: bipush 1
      // 234: goto 238
      // 237: bipush 0
      // 238: istore 30
      // 23a: iload 30
      // 23c: dup
      // 23d: istore 32
      // 23f: aload 26
      // 241: ifnonnull 293
      // 244: ifne 274
      // 247: goto 255
      // 24a: ldc2_w -8494643158746745917
      // 24d: lload 4
      // 24f: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: athrow
      // 255: iload 32
      // 257: sipush 19444
      // 25a: ldc2_w 6055917000795465030
      // 25d: lload 4
      // 25f: lxor
      // 260: invokedynamic r (IJ)I bsm=a/z4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 265: lload 4
      // 267: lconst_1
      // 268: lcmp
      // 269: iflt 284
      // 26c: ixor
      // 26d: istore 33
      // 26f: aload 26
      // 271: ifnull 4eb
      // 274: iload 32
      // 276: sipush 24816
      // 279: ldc2_w 5501360904113655375
      // 27c: lload 4
      // 27e: lxor
      // 27f: invokedynamic r (IJ)I bsm=a/z4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 284: ixor
      // 285: goto 293
      // 288: ldc2_w -8494643158746745917
      // 28b: lload 4
      // 28d: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 292: athrow
      // 293: istore 33
      // 295: ldc2_w 537104021380096827
      // 298: lload 4
      // 29a: lcmp
      // 29b: iflt 2a3
      // 29e: aload 26
      // 2a0: ifnull 4eb
      // 2a3: aload 27
      // 2a5: aload 26
      // 2a7: ifnonnull 333
      // 2aa: lload 4
      // 2ac: lconst_0
      // 2ad: lcmp
      // 2ae: iflt 333
      // 2b1: goto 2bf
      // 2b4: ldc2_w -8494643158746745917
      // 2b7: lload 4
      // 2b9: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2be: athrow
      // 2bf: ldc2_w -8500285687332613907
      // 2c2: lload 4
      // 2c4: invokedynamic k (Ljava/lang/Object;JJ)La/OB; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c9: ifnonnull 30d
      // 2cc: goto 2da
      // 2cf: ldc2_w -8494643158746745917
      // 2d2: lload 4
      // 2d4: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d9: athrow
      // 2da: aload 27
      // 2dc: ldc2_w -8499190017833545751
      // 2df: lload 4
      // 2e1: invokedynamic k (Ljava/lang/Object;JJ)La/WA; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e6: lload 10
      // 2e8: bipush 1
      // 2e9: anewarray 4
      // 2ec: dup_x2
      // 2ed: dup_x2
      // 2ee: pop
      // 2ef: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2f2: bipush 0
      // 2f3: swap
      // 2f4: aastore
      // 2f5: ldc2_w -8502686021170883731
      // 2f8: lload 4
      // 2fa: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ff: goto 30d
      // 302: ldc2_w -8494643158746745917
      // 305: lload 4
      // 307: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30c: athrow
      // 30d: aload 27
      // 30f: lconst_1
      // 310: lload 4
      // 312: lcmp
      // 313: ifgt 325
      // 316: aload 26
      // 318: ifnonnull 489
      // 31b: ldc2_w -8500393144280419072
      // 31e: lload 4
      // 320: invokedynamic k (Ljava/lang/Object;JJ)La/Nn; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 325: goto 333
      // 328: ldc2_w -8494643158746745917
      // 32b: lload 4
      // 32d: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 332: athrow
      // 333: ifnull 456
      // 336: aload 27
      // 338: aload 26
      // 33a: ifnonnull 413
      // 33d: goto 34b
      // 340: ldc2_w -8494643158746745917
      // 343: lload 4
      // 345: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34a: athrow
      // 34b: ldc2_w -8500285687332613907
      // 34e: lconst_0
      // 34f: lload 4
      // 351: lcmp
      // 352: ifge 40c
      // 355: lload 4
      // 357: invokedynamic k (Ljava/lang/Object;JJ)La/OB; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35c: ifnonnull 407
      // 35f: goto 36d
      // 362: ldc2_w -8494643158746745917
      // 365: lload 4
      // 367: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36c: athrow
      // 36d: aload 27
      // 36f: ldc2_w -8499190017833545751
      // 372: lload 4
      // 374: invokedynamic k (Ljava/lang/Object;JJ)La/WA; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 379: lload 14
      // 37b: bipush 1
      // 37c: anewarray 4
      // 37f: dup_x2
      // 380: dup_x2
      // 381: pop
      // 382: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 385: bipush 0
      // 386: swap
      // 387: aastore
      // 388: ldc2_w -8498470135165003129
      // 38b: lload 4
      // 38d: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 392: lload 4
      // 394: lconst_1
      // 395: lcmp
      // 396: iflt 3f9
      // 399: dup
      // 39a: aload 26
      // 39c: ifnonnull 3f8
      // 39f: goto 3ad
      // 3a2: ldc2_w -8494643158746745917
      // 3a5: lload 4
      // 3a7: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ac: athrow
      // 3ad: istore 32
      // 3af: lload 4
      // 3b1: lconst_0
      // 3b2: lcmp
      // 3b3: ifle 3dc
      // 3b6: ifne 3da
      // 3b9: iload 32
      // 3bb: sipush 24917
      // 3be: ldc2_w 7323883094025244653
      // 3c1: lload 4
      // 3c3: lload 4
      // 3c5: ldc2_w 1473925687324767257
      // 3c8: lcmp
      // 3c9: ifge 4f8
      // 3cc: lxor
      // 3cd: invokedynamic r (IJ)I bsm=a/z4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d2: ixor
      // 3d3: istore 33
      // 3d5: aload 26
      // 3d7: ifnull 4eb
      // 3da: iload 32
      // 3dc: sipush 22740
      // 3df: ldc2_w 809044058734474875
      // 3e2: lload 4
      // 3e4: lxor
      // 3e5: invokedynamic r (IJ)I bsm=a/z4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ea: goto 3f8
      // 3ed: ldc2_w -8494643158746745917
      // 3f0: lload 4
      // 3f2: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f7: athrow
      // 3f8: ixor
      // 3f9: lconst_0
      // 3fa: lload 4
      // 3fc: lcmp
      // 3fd: ifgt 4ff
      // 400: istore 33
      // 402: aload 26
      // 404: ifnull 4eb
      // 407: aload 27
      // 409: ldc2_w -8500393144280419072
      // 40c: lload 4
      // 40e: invokedynamic k (Ljava/lang/Object;JJ)La/Nn; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 413: ldc2_w -8499190017833545751
      // 416: lload 4
      // 418: invokedynamic k (Ljava/lang/Object;JJ)La/WA; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41d: aload 27
      // 41f: lload 12
      // 421: bipush 1
      // 422: anewarray 4
      // 425: dup_x2
      // 426: dup_x2
      // 427: pop
      // 428: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 42b: bipush 0
      // 42c: swap
      // 42d: aastore
      // 42e: ldc2_w -8498147095174188875
      // 431: lload 4
      // 433: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 438: lload 8
      // 43a: bipush 2
      // 43b: anewarray 4
      // 43e: dup_x2
      // 43f: dup_x2
      // 440: pop
      // 441: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 444: bipush 1
      // 445: swap
      // 446: aastore
      // 447: dup_x1
      // 448: swap
      // 449: bipush 0
      // 44a: swap
      // 44b: aastore
      // 44c: ldc2_w -8499892032637702169
      // 44f: lload 4
      // 451: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 456: aload 0
      // 457: getfield a/z4.L La/jU;
      // 45a: lload 2
      // 45b: lload 16
      // 45d: bipush 2
      // 45e: anewarray 4
      // 461: dup_x2
      // 462: dup_x2
      // 463: pop
      // 464: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 467: bipush 1
      // 468: swap
      // 469: aastore
      // 46a: dup_x2
      // 46b: dup_x2
      // 46c: pop
      // 46d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 470: bipush 0
      // 471: swap
      // 472: aastore
      // 473: ldc2_w -8499274497152070173
      // 476: lload 4
      // 478: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47d: aload 0
      // 47e: getfield a/z4.k Ljava/util/List;
      // 481: invokeinterface java/util/List.removeLast ()Ljava/lang/Object; 1
      // 486: checkcast a/Nn
      // 489: astore 31
      // 48b: lconst_0
      // 48c: lload 4
      // 48e: lcmp
      // 48f: ifge 497
      // 492: aload 26
      // 494: ifnonnull 4d2
      // 497: aload 31
      // 499: aload 27
      // 49b: if_acmpeq 4ea
      // 49e: goto 4ac
      // 4a1: ldc2_w -8494643158746745917
      // 4a4: lload 4
      // 4a6: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ab: athrow
      // 4ac: aload 0
      // 4ad: getfield a/z4.k Ljava/util/List;
      // 4b0: aload 27
      // 4b2: ldc2_w -8495657826277675709
      // 4b5: lload 4
      // 4b7: invokedynamic k (Ljava/lang/Object;JJ)I bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4bc: aload 31
      // 4be: invokeinterface java/util/List.set (ILjava/lang/Object;)Ljava/lang/Object; 3
      // 4c3: pop
      // 4c4: goto 4d2
      // 4c7: ldc2_w -8494643158746745917
      // 4ca: lload 4
      // 4cc: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d1: athrow
      // 4d2: aload 31
      // 4d4: aload 27
      // 4d6: ldc2_w -8495657826277675709
      // 4d9: lload 4
      // 4db: invokedynamic k (Ljava/lang/Object;JJ)I bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e0: ldc2_w -8495657826277675709
      // 4e3: lload 4
      // 4e5: invokedynamic i (Ljava/lang/Object;IJJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ea: return
      // 4eb: iload 33
      // 4ed: iload 32
      // 4ef: ixor
      // 4f0: sipush 22740
      // 4f3: ldc2_w 809044058734474875
      // 4f6: lload 4
      // 4f8: lxor
      // 4f9: invokedynamic r (IJ)I bsm=a/z4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4fe: ixor
      // 4ff: tableswitch 29 0 3 -169 -169 -248 -604
      // 51c: aconst_null
      // 51d: athrow
      // try (106 -> 110): 111 java/lang/IllegalArgumentException
      // try (116 -> 140): 141 java/lang/IllegalArgumentException
      // try (122 -> 161): 162 java/lang/IllegalArgumentException
      // try (145 -> 181): 182 java/lang/IllegalArgumentException
      // try (199 -> 212): 213 java/lang/IllegalArgumentException
      // try (206 -> 221): 222 java/lang/IllegalArgumentException
      // try (238 -> 241): 242 java/lang/IllegalArgumentException
      // try (247 -> 253): 254 java/lang/IllegalArgumentException
      // try (265 -> 268): 269 java/lang/IllegalArgumentException
      // try (285 -> 294): 295 java/lang/IllegalArgumentException
      // try (304 -> 309): 314 java/lang/IllegalArgumentException
      // try (306 -> 322): 323 java/lang/IllegalArgumentException
      // try (318 -> 344): 345 java/lang/IllegalArgumentException
      // try (349 -> 359): 360 java/lang/IllegalArgumentException
      // try (364 -> 368): 369 java/lang/IllegalArgumentException
      // try (365 -> 381): 382 java/lang/IllegalArgumentException
      // try (373 -> 410): 411 java/lang/IllegalArgumentException
      // try (433 -> 441): 442 java/lang/IllegalArgumentException
      // try (525 -> 530): 531 java/lang/IllegalArgumentException
      // try (527 -> 544): 545 java/lang/IllegalArgumentException
   }

   private void l(Object[] param1) {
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
      // 004: checkcast a/My
      // 007: astore 6
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 4
      // 014: dup
      // 015: bipush 2
      // 016: aaload
      // 017: checkcast java/lang/Long
      // 01a: invokevirtual java/lang/Long.longValue ()J
      // 01d: lstore 2
      // 01e: pop
      // 01f: getstatic a/z4.c J
      // 022: lload 4
      // 024: lxor
      // 025: lstore 4
      // 027: lload 4
      // 029: dup2
      // 02a: ldc2_w 17120710918152
      // 02d: lxor
      // 02e: lstore 7
      // 030: dup2
      // 031: ldc2_w 86699490999106
      // 034: lxor
      // 035: lstore 9
      // 037: pop2
      // 038: ldc2_w 8031202171844898702
      // 03b: lload 4
      // 03d: invokedynamic È (JJ)[Ljava/lang/String; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: aload 0
      // 043: lload 2
      // 044: bipush 1
      // 045: anewarray 4
      // 048: dup_x2
      // 049: dup_x2
      // 04a: pop
      // 04b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 04e: bipush 0
      // 04f: swap
      // 050: aastore
      // 051: ldc2_w 8031255994745148605
      // 054: lload 4
      // 056: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: istore 12
      // 05d: astore 11
      // 05f: aload 0
      // 060: lload 2
      // 061: sipush 22367
      // 064: ldc2_w 2921408739565826345
      // 067: lload 4
      // 069: lxor
      // 06a: invokedynamic r (IJ)J bsm=a/z4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: ladd
      // 070: bipush 1
      // 071: anewarray 4
      // 074: dup_x2
      // 075: dup_x2
      // 076: pop
      // 077: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 07a: bipush 0
      // 07b: swap
      // 07c: aastore
      // 07d: ldc2_w 8031806694313422424
      // 080: lload 4
      // 082: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: lstore 13
      // 089: aload 6
      // 08b: aload 11
      // 08d: ifnonnull 0b4
      // 090: instanceof a/MW
      // 093: ifeq 0be
      // 096: goto 0a4
      // 099: ldc2_w 8032102837873366696
      // 09c: lload 4
      // 09e: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: athrow
      // 0a4: aload 6
      // 0a6: goto 0b4
      // 0a9: ldc2_w 8032102837873366696
      // 0ac: lload 4
      // 0ae: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: athrow
      // 0b4: checkcast a/MW
      // 0b7: astore 16
      // 0b9: aload 16
      // 0bb: goto 0bf
      // 0be: aconst_null
      // 0bf: astore 15
      // 0c1: lload 4
      // 0c3: lconst_1
      // 0c4: lcmp
      // 0c5: iflt 0ec
      // 0c8: iload 12
      // 0ca: tableswitch 416 0 4 34 106 143 183 339
      // 0ec: aload 6
      // 0ee: checkcast a/M8
      // 0f1: lload 13
      // 0f3: lconst_0
      // 0f4: lcmp
      // 0f5: aload 11
      // 0f7: ifnonnull 11a
      // 0fa: goto 108
      // 0fd: ldc2_w 8032102837873366696
      // 100: lload 4
      // 102: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: athrow
      // 108: ifeq 11d
      // 10b: goto 119
      // 10e: ldc2_w 8032102837873366696
      // 111: lload 4
      // 113: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: athrow
      // 119: bipush 1
      // 11a: goto 11e
      // 11d: bipush 0
      // 11e: ldc2_w 8033555261554987845
      // 121: lload 4
      // 123: invokedynamic I (Ljava/lang/Object;ZJJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: lconst_1
      // 129: lload 4
      // 12b: lcmp
      // 12c: ifge 146
      // 12f: aload 11
      // 131: ifnull 281
      // 134: aload 6
      // 136: checkcast a/Mo
      // 139: lload 13
      // 13b: l2i
      // 13c: ldc2_w 8032289698872869970
      // 13f: lload 4
      // 141: invokedynamic I (Ljava/lang/Object;IJJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: aload 11
      // 148: ifnull 281
      // 14b: goto 159
      // 14e: ldc2_w 8032102837873366696
      // 151: lload 4
      // 153: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: athrow
      // 159: aload 6
      // 15b: checkcast a/Mk
      // 15e: lload 13
      // 160: l2i
      // 161: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 164: ldc2_w 8032408595521305775
      // 167: lload 4
      // 169: invokedynamic I (Ljava/lang/Object;FJJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: aload 11
      // 170: ifnull 281
      // 173: goto 181
      // 176: ldc2_w 8032102837873366696
      // 179: lload 4
      // 17b: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: athrow
      // 181: aload 0
      // 182: lload 2
      // 183: sipush 26077
      // 186: ldc2_w 6051487326088577953
      // 189: lload 4
      // 18b: lxor
      // 18c: invokedynamic r (IJ)J bsm=a/z4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: ladd
      // 192: bipush 1
      // 193: anewarray 4
      // 196: dup_x2
      // 197: dup_x2
      // 198: pop
      // 199: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19c: bipush 0
      // 19d: swap
      // 19e: aastore
      // 19f: ldc2_w 8031255994745148605
      // 1a2: lload 4
      // 1a4: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: istore 16
      // 1ab: ldc2_w 4392259538117769633
      // 1ae: lload 4
      // 1b0: lcmp
      // 1b1: ifle 257
      // 1b4: aload 11
      // 1b6: aload 0
      // 1b7: dup
      // 1b8: getfield a/z4.h J
      // 1bb: iload 16
      // 1bd: i2l
      // 1be: ladd
      // 1bf: putfield a/z4.h J
      // 1c2: aload 6
      // 1c4: checkcast a/MY
      // 1c7: aload 0
      // 1c8: getfield a/z4.y La/wx;
      // 1cb: aload 0
      // 1cc: getfield a/z4.t [B
      // 1cf: lload 2
      // 1d0: l2i
      // 1d1: sipush 30065
      // 1d4: ldc2_w 6740572633486065322
      // 1d7: lload 4
      // 1d9: lxor
      // 1da: invokedynamic r (IJ)I bsm=a/z4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: iadd
      // 1e0: iload 16
      // 1e2: lload 9
      // 1e4: bipush 4
      // 1e5: anewarray 4
      // 1e8: dup_x2
      // 1e9: dup_x2
      // 1ea: pop
      // 1eb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ee: bipush 3
      // 1ef: swap
      // 1f0: aastore
      // 1f1: dup_x1
      // 1f2: swap
      // 1f3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1f6: bipush 2
      // 1f7: swap
      // 1f8: aastore
      // 1f9: dup_x1
      // 1fa: swap
      // 1fb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1fe: bipush 1
      // 1ff: swap
      // 200: aastore
      // 201: dup_x1
      // 202: swap
      // 203: bipush 0
      // 204: swap
      // 205: aastore
      // 206: ldc2_w 8027284388936926362
      // 209: lload 4
      // 20b: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/CharSequence; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 210: ldc2_w 8034152698677578045
      // 213: lload 4
      // 215: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21a: ifnull 281
      // 21d: aload 15
      // 21f: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 222: checkcast a/MW
      // 225: aload 0
      // 226: getfield a/z4.X La/ld;
      // 229: lload 13
      // 22b: lload 7
      // 22d: bipush 2
      // 22e: anewarray 4
      // 231: dup_x2
      // 232: dup_x2
      // 233: pop
      // 234: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 237: bipush 1
      // 238: swap
      // 239: aastore
      // 23a: dup_x2
      // 23b: dup_x2
      // 23c: pop
      // 23d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 240: bipush 0
      // 241: swap
      // 242: aastore
      // 243: ldc2_w 8034407171924087648
      // 246: lload 4
      // 248: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24d: ldc2_w 8029251887610568855
      // 250: lload 4
      // 252: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 257: aload 11
      // 259: ifnull 281
      // 25c: goto 26a
      // 25f: ldc2_w 8032102837873366696
      // 262: lload 4
      // 264: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 269: athrow
      // 26a: new java/lang/IllegalArgumentException
      // 26d: dup
      // 26e: iload 12
      // 270: pop
      // 271: aconst_null
      // 272: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 275: athrow
      // 276: ldc2_w 8032102837873366696
      // 279: lload 4
      // 27b: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 280: athrow
      // 281: return
      // try (73 -> 78): 79 java/lang/IllegalArgumentException
      // try (76 -> 84): 85 java/lang/IllegalArgumentException
      // try (99 -> 108): 109 java/lang/IllegalArgumentException
      // try (101 -> 114): 115 java/lang/IllegalArgumentException
      // try (122 -> 140): 141 java/lang/IllegalArgumentException
      // try (131 -> 155): 156 java/lang/IllegalArgumentException
      // try (185 -> 273): 274 java/lang/IllegalArgumentException
      // try (242 -> 285): 285 java/lang/IllegalArgumentException
   }

   private void m(Object[] param1) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 4
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 2
      // 016: dup
      // 017: bipush 0
      // 018: aaload
      // 019: checkcast a/Nn
      // 01c: astore 6
      // 01e: pop
      // 01f: getstatic a/z4.c J
      // 022: lload 4
      // 024: lxor
      // 025: lstore 4
      // 027: ldc2_w 365277287524877803
      // 02a: lload 4
      // 02c: invokedynamic È (JJ)[Ljava/lang/String; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: aload 0
      // 032: lload 2
      // 033: bipush 1
      // 034: anewarray 4
      // 037: dup_x2
      // 038: dup_x2
      // 039: pop
      // 03a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 03d: bipush 0
      // 03e: swap
      // 03f: aastore
      // 040: ldc2_w 365344441904119512
      // 043: lload 4
      // 045: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: istore 8
      // 04c: astore 7
      // 04e: iload 8
      // 050: aload 7
      // 052: ifnonnull 0c7
      // 055: bipush 1
      // 056: if_icmpne 0c6
      // 059: goto 067
      // 05c: ldc2_w 365623808473709773
      // 05f: lload 4
      // 061: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: athrow
      // 067: aload 6
      // 069: ldc2_w 362232813950427107
      // 06c: lload 4
      // 06e: invokedynamic k (Ljava/lang/Object;JJ)La/OB; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 076: checkcast a/OB
      // 079: aload 0
      // 07a: getfield a/z4.b La/yw;
      // 07d: ldc2_w 368422311898078791
      // 080: lload 4
      // 082: invokedynamic k (Ljava/lang/Object;JJ)[La/i2; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: aload 0
      // 088: lload 2
      // 089: sipush 2624
      // 08c: ldc2_w 8438390540454282836
      // 08f: lload 4
      // 091: lxor
      // 092: invokedynamic r (IJ)J bsm=a/z4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: ladd
      // 098: bipush 1
      // 099: anewarray 4
      // 09c: dup_x2
      // 09d: dup_x2
      // 09e: pop
      // 09f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a2: bipush 0
      // 0a3: swap
      // 0a4: aastore
      // 0a5: ldc2_w 365344441904119512
      // 0a8: lload 4
      // 0aa: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: aaload
      // 0b0: ldc2_w 363589822751949560
      // 0b3: lload 4
      // 0b5: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: return
      // 0bb: ldc2_w 365623808473709773
      // 0be: lload 4
      // 0c0: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: athrow
      // 0c6: bipush 0
      // 0c7: istore 9
      // 0c9: iload 9
      // 0cb: aload 6
      // 0cd: ldc2_w 367441640218355847
      // 0d0: lload 4
      // 0d2: invokedynamic k (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: invokeinterface java/util/List.size ()I 1
      // 0dc: if_icmpge 246
      // 0df: aload 6
      // 0e1: ldc2_w 367441640218355847
      // 0e4: lload 4
      // 0e6: invokedynamic k (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: iload 9
      // 0ed: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0f2: checkcast a/aI
      // 0f5: astore 10
      // 0f7: aload 10
      // 0f9: ldc2_w 367001471288625182
      // 0fc: lload 4
      // 0fe: invokedynamic k (Ljava/lang/Object;JJ)[I bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: aload 7
      // 105: ifnonnull 24a
      // 108: arraylength
      // 109: aload 7
      // 10b: ifnonnull 13e
      // 10e: goto 11c
      // 111: ldc2_w 365623808473709773
      // 114: lload 4
      // 116: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: athrow
      // 11c: iload 8
      // 11e: if_icmpne 141
      // 121: goto 12f
      // 124: ldc2_w 365623808473709773
      // 127: lload 4
      // 129: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: athrow
      // 12f: bipush 1
      // 130: goto 13e
      // 133: ldc2_w 365623808473709773
      // 136: lload 4
      // 138: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: athrow
      // 13e: goto 142
      // 141: bipush 0
      // 142: istore 11
      // 144: bipush 0
      // 145: istore 12
      // 147: iload 11
      // 149: ifeq 1fe
      // 14c: iload 12
      // 14e: aload 7
      // 150: lload 4
      // 152: lconst_1
      // 153: lcmp
      // 154: ifle 15c
      // 157: ifnonnull 207
      // 15a: aload 7
      // 15c: ifnonnull 207
      // 15f: goto 16d
      // 162: ldc2_w 365623808473709773
      // 165: lload 4
      // 167: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: athrow
      // 16d: iload 8
      // 16f: if_icmpge 1fe
      // 172: goto 180
      // 175: ldc2_w 365623808473709773
      // 178: lload 4
      // 17a: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: athrow
      // 180: aload 10
      // 182: ldc2_w 367001471288625182
      // 185: lload 4
      // 187: invokedynamic k (Ljava/lang/Object;JJ)[I bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: iload 12
      // 18e: iaload
      // 18f: aload 7
      // 191: ifnonnull 1f0
      // 194: goto 1a2
      // 197: ldc2_w 365623808473709773
      // 19a: lload 4
      // 19c: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: athrow
      // 1a2: aload 0
      // 1a3: lload 2
      // 1a4: sipush 2624
      // 1a7: ldc2_w 8438390540454282836
      // 1aa: lload 4
      // 1ac: lxor
      // 1ad: invokedynamic r (IJ)J bsm=a/z4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: iload 12
      // 1b4: bipush 1
      // 1b5: iadd
      // 1b6: i2l
      // 1b7: lmul
      // 1b8: ladd
      // 1b9: bipush 1
      // 1ba: anewarray 4
      // 1bd: dup_x2
      // 1be: dup_x2
      // 1bf: pop
      // 1c0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1c3: bipush 0
      // 1c4: swap
      // 1c5: aastore
      // 1c6: ldc2_w 365344441904119512
      // 1c9: lload 4
      // 1cb: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: if_icmpne 1f3
      // 1d3: goto 1e1
      // 1d6: ldc2_w 365623808473709773
      // 1d9: lload 4
      // 1db: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e0: athrow
      // 1e1: bipush 1
      // 1e2: goto 1f0
      // 1e5: ldc2_w 365623808473709773
      // 1e8: lload 4
      // 1ea: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: athrow
      // 1f0: goto 1f4
      // 1f3: bipush 0
      // 1f4: istore 11
      // 1f6: aload 7
      // 1f8: iinc 12 1
      // 1fb: ifnull 147
      // 1fe: lload 4
      // 200: lconst_1
      // 201: lcmp
      // 202: iflt 241
      // 205: iload 11
      // 207: ifeq 23e
      // 20a: aload 6
      // 20c: ldc2_w 362232813950427107
      // 20f: lload 4
      // 211: invokedynamic k (Ljava/lang/Object;JJ)La/OB; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 216: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 219: checkcast a/OB
      // 21c: aload 10
      // 21e: ldc2_w 364970857112152743
      // 221: lload 4
      // 223: invokedynamic k (Ljava/lang/Object;JJ)La/i2; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 228: ldc2_w 363589822751949560
      // 22b: lload 4
      // 22d: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: return
      // 233: ldc2_w 365623808473709773
      // 236: lload 4
      // 238: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23d: athrow
      // 23e: iinc 9 1
      // 241: aload 7
      // 243: ifnull 0c9
      // 246: iload 8
      // 248: newarray 10
      // 24a: astore 9
      // 24c: aload 0
      // 24d: getfield a/z4.o La/i2;
      // 250: astore 10
      // 252: bipush 0
      // 253: istore 11
      // 255: iload 11
      // 257: iload 8
      // 259: if_icmpge 2f3
      // 25c: aload 7
      // 25e: ifnonnull 335
      // 261: aload 9
      // 263: iload 11
      // 265: aload 0
      // 266: lload 2
      // 267: sipush 2624
      // 26a: ldc2_w 8438390540454282836
      // 26d: lload 4
      // 26f: lxor
      // 270: invokedynamic r (IJ)J bsm=a/z4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 275: iload 11
      // 277: bipush 1
      // 278: iadd
      // 279: i2l
      // 27a: lmul
      // 27b: ladd
      // 27c: bipush 1
      // 27d: anewarray 4
      // 280: dup_x2
      // 281: dup_x2
      // 282: pop
      // 283: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 286: bipush 0
      // 287: swap
      // 288: aastore
      // 289: ldc2_w 365344441904119512
      // 28c: lload 4
      // 28e: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 293: iastore
      // 294: iload 11
      // 296: ifne 2c9
      // 299: goto 2a7
      // 29c: ldc2_w 365623808473709773
      // 29f: lload 4
      // 2a1: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a6: athrow
      // 2a7: aload 0
      // 2a8: getfield a/z4.b La/yw;
      // 2ab: ldc2_w 368422311898078791
      // 2ae: lload 4
      // 2b0: invokedynamic k (Ljava/lang/Object;JJ)[La/i2; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b5: aload 9
      // 2b7: iload 11
      // 2b9: iaload
      // 2ba: aaload
      // 2bb: goto 2e9
      // 2be: ldc2_w 365623808473709773
      // 2c1: lload 4
      // 2c3: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c8: athrow
      // 2c9: aload 10
      // 2cb: aload 0
      // 2cc: getfield a/z4.b La/yw;
      // 2cf: ldc2_w 368422311898078791
      // 2d2: lload 4
      // 2d4: invokedynamic k (Ljava/lang/Object;JJ)[La/i2; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d9: aload 9
      // 2db: iload 11
      // 2dd: iaload
      // 2de: aaload
      // 2df: ldc2_w 364836679644355696
      // 2e2: lload 4
      // 2e4: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)La/i2; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e9: astore 10
      // 2eb: aload 7
      // 2ed: iinc 11 1
      // 2f0: ifnull 255
      // 2f3: aload 6
      // 2f5: ldc2_w 367441640218355847
      // 2f8: lload 4
      // 2fa: invokedynamic k (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ff: new a/aI
      // 302: dup
      // 303: aload 9
      // 305: aload 10
      // 307: invokespecial a/aI.<init> ([ILa/i2;)V
      // 30a: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 30f: pop
      // 310: lload 4
      // 312: lconst_0
      // 313: lcmp
      // 314: ifle 25c
      // 317: aload 6
      // 319: ldc2_w 362232813950427107
      // 31c: lload 4
      // 31e: invokedynamic k (Ljava/lang/Object;JJ)La/OB; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 323: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 326: checkcast a/OB
      // 329: aload 10
      // 32b: ldc2_w 363589822751949560
      // 32e: lload 4
      // 330: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 335: return
      // try (42 -> 47): 48 java/lang/IllegalArgumentException
      // try (45 -> 88): 88 java/lang/IllegalArgumentException
      // try (109 -> 118): 119 java/lang/IllegalArgumentException
      // try (115 -> 125): 126 java/lang/IllegalArgumentException
      // try (123 -> 131): 132 java/lang/IllegalArgumentException
      // try (143 -> 152): 153 java/lang/IllegalArgumentException
      // try (150 -> 159): 160 java/lang/IllegalArgumentException
      // try (157 -> 172): 173 java/lang/IllegalArgumentException
      // try (164 -> 203): 204 java/lang/IllegalArgumentException
      // try (177 -> 209): 210 java/lang/IllegalArgumentException
      // try (225 -> 240): 240 java/lang/IllegalArgumentException
      // try (258 -> 290): 291 java/lang/IllegalArgumentException
      // try (260 -> 305): 305 java/lang/IllegalArgumentException
   }

   private void w(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 6
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast a/Nn
      // 012: astore 5
      // 014: dup
      // 015: bipush 2
      // 016: aaload
      // 017: checkcast java/lang/Boolean
      // 01a: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 01d: istore 2
      // 01e: dup
      // 01f: bipush 3
      // 020: aaload
      // 021: checkcast java/lang/Long
      // 024: invokevirtual java/lang/Long.longValue ()J
      // 027: lstore 3
      // 028: pop
      // 029: getstatic a/z4.c J
      // 02c: lload 3
      // 02d: lxor
      // 02e: lstore 3
      // 02f: lload 3
      // 030: dup2
      // 031: ldc2_w 58317159824049
      // 034: lxor
      // 035: lstore 7
      // 037: dup2
      // 038: ldc2_w 60710255553949
      // 03b: lxor
      // 03c: lstore 9
      // 03e: dup2
      // 03f: ldc2_w 53353220067007
      // 042: lxor
      // 043: lstore 11
      // 045: dup2
      // 046: ldc2_w 23606800908992
      // 049: lxor
      // 04a: lstore 13
      // 04c: dup2
      // 04d: ldc2_w 61376321216574
      // 050: lxor
      // 051: lstore 15
      // 053: dup2
      // 054: ldc2_w 65266645498238
      // 057: lxor
      // 058: lstore 17
      // 05a: dup2
      // 05b: ldc2_w 31606583191362
      // 05e: lxor
      // 05f: dup2
      // 060: bipush 32
      // 062: lushr
      // 063: l2i
      // 064: istore 19
      // 066: dup2
      // 067: bipush 32
      // 069: lshl
      // 06a: bipush 56
      // 06c: lushr
      // 06d: l2i
      // 06e: istore 20
      // 070: dup2
      // 071: bipush 40
      // 073: lshl
      // 074: bipush 40
      // 076: lushr
      // 077: l2i
      // 078: istore 21
      // 07a: pop2
      // 07b: pop2
      // 07c: ldc2_w 1381916683142321111
      // 07f: lload 3
      // 080: invokedynamic È (JJ)[Ljava/lang/String; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: aload 5
      // 087: iload 6
      // 089: lload 17
      // 08b: bipush 2
      // 08c: anewarray 4
      // 08f: dup_x2
      // 090: dup_x2
      // 091: pop
      // 092: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 095: bipush 1
      // 096: swap
      // 097: aastore
      // 098: dup_x1
      // 099: swap
      // 09a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 09d: bipush 0
      // 09e: swap
      // 09f: aastore
      // 0a0: ldc2_w 1382383181912093233
      // 0a3: lload 3
      // 0a4: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)La/f3; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: astore 23
      // 0ab: astore 22
      // 0ad: iload 2
      // 0ae: ifeq 236
      // 0b1: aload 23
      // 0b3: dup
      // 0b4: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 0b7: pop
      // 0b8: astore 24
      // 0ba: bipush 0
      // 0bb: istore 25
      // 0bd: aload 24
      // 0bf: aload 22
      // 0c1: ifnonnull 1c2
      // 0c4: iload 25
      // 0c6: invokedynamic typeSwitch (La/f3;I)I bsm=java/lang/runtime/SwitchBootstraps.typeSwitch (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ a/fL, a/fh, a/fz, a/fa, a/fb ]
      // 0cb: tableswitch 43 0 4 63 104 145 186 232
      // 0ec: ldc2_w 1382254124784036593
      // 0ef: lload 3
      // 0f0: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: athrow
      // 0f6: new java/lang/MatchException
      // 0f9: dup
      // 0fa: aconst_null
      // 0fb: aconst_null
      // 0fc: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 0ff: athrow
      // 100: ldc2_w 1382254124784036593
      // 103: lload 3
      // 104: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: athrow
      // 10a: aload 24
      // 10c: checkcast a/fL
      // 10f: astore 26
      // 111: lconst_0
      // 112: lload 3
      // 113: lcmp
      // 114: ifgt 1de
      // 117: aload 22
      // 119: aload 26
      // 11b: aload 0
      // 11c: aload 5
      // 11e: iload 6
      // 120: lload 9
      // 122: invokedynamic run (La/z4;La/Nn;IJ)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/z4.lambda$listen$0 (La/Nn;IJ)V, ()V ]
      // 127: ldc2_w 1374604361651569555
      // 12a: lload 3
      // 12b: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: ifnull 1de
      // 133: aload 24
      // 135: checkcast a/fh
      // 138: astore 27
      // 13a: lload 3
      // 13b: lconst_0
      // 13c: lcmp
      // 13d: iflt 1de
      // 140: aload 22
      // 142: aload 27
      // 144: aload 0
      // 145: aload 5
      // 147: lload 11
      // 149: iload 6
      // 14b: invokedynamic accept (La/z4;La/Nn;JI)Ljava/util/function/IntConsumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (I)V, a/z4.lambda$listen$1 (La/Nn;JII)V, (I)V ]
      // 150: ldc2_w 1385746435413650809
      // 153: lload 3
      // 154: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: ifnull 1de
      // 15c: aload 24
      // 15e: checkcast a/fz
      // 161: astore 28
      // 163: lload 3
      // 164: lconst_0
      // 165: lcmp
      // 166: ifle 1de
      // 169: aload 22
      // 16b: aload 28
      // 16d: aload 0
      // 16e: aload 5
      // 170: lload 15
      // 172: iload 6
      // 174: invokedynamic s (La/z4;La/Nn;JI)La/Up; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (F)V, a/z4.lambda$listen$2 (La/Nn;JIF)V, (F)V ]
      // 179: ldc2_w 1381877147310166287
      // 17c: lload 3
      // 17d: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: ifnull 1de
      // 185: aload 24
      // 187: checkcast a/fa
      // 18a: astore 29
      // 18c: lconst_1
      // 18d: lload 3
      // 18e: lcmp
      // 18f: ifge 1de
      // 192: aload 22
      // 194: aload 29
      // 196: aload 0
      // 197: aload 5
      // 199: iload 19
      // 19b: iload 6
      // 19d: iload 20
      // 19f: i2b
      // 1a0: iload 21
      // 1a2: invokedynamic accept (La/z4;La/Nn;IIBI)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, a/z4.lambda$listen$3 (La/Nn;IIBILjava/lang/CharSequence;)V, (Ljava/lang/CharSequence;)V ]
      // 1a7: ldc2_w 1378222322468749625
      // 1aa: lload 3
      // 1ab: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: ifnull 1de
      // 1b3: aload 24
      // 1b5: goto 1c2
      // 1b8: ldc2_w 1382254124784036593
      // 1bb: lload 3
      // 1bc: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: athrow
      // 1c2: checkcast a/fb
      // 1c5: astore 30
      // 1c7: aload 30
      // 1c9: aload 0
      // 1ca: aload 5
      // 1cc: iload 6
      // 1ce: lload 13
      // 1d0: invokedynamic accept (La/z4;La/Nn;IJ)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, a/z4.lambda$listen$4 (La/Nn;IJLjava/lang/Object;)V, (Ljava/lang/Object;)V ]
      // 1d5: ldc2_w 1386028156781181602
      // 1d8: lload 3
      // 1d9: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1de: aload 5
      // 1e0: ldc2_w 1384581194638374221
      // 1e3: lload 3
      // 1e4: invokedynamic k (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: iload 6
      // 1eb: aload 22
      // 1ed: ifnonnull 222
      // 1f0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1f3: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 1f8: ifne 36a
      // 1fb: goto 208
      // 1fe: ldc2_w 1382254124784036593
      // 201: lload 3
      // 202: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 207: athrow
      // 208: aload 5
      // 20a: ldc2_w 1384581194638374221
      // 20d: lload 3
      // 20e: invokedynamic k (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 213: iload 6
      // 215: goto 222
      // 218: ldc2_w 1382254124784036593
      // 21b: lload 3
      // 21c: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: athrow
      // 222: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 225: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 22a: lconst_1
      // 22b: lload 3
      // 22c: lcmp
      // 22d: ifge 240
      // 230: pop
      // 231: aload 22
      // 233: ifnull 36a
      // 236: aload 23
      // 238: dup
      // 239: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 23c: pop
      // 23d: astore 24
      // 23f: bipush 0
      // 240: istore 25
      // 242: aload 24
      // 244: aload 22
      // 246: ifnonnull 31f
      // 249: iload 25
      // 24b: invokedynamic typeSwitch (La/f3;I)I bsm=java/lang/runtime/SwitchBootstraps.typeSwitch (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ a/fL, a/fh, a/fz, a/fa, a/fb ]
      // 250: tableswitch 46 0 4 66 98 130 160 192
      // 274: ldc2_w 1382254124784036593
      // 277: lload 3
      // 278: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27d: athrow
      // 27e: new java/lang/MatchException
      // 281: dup
      // 282: aconst_null
      // 283: aconst_null
      // 284: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 287: athrow
      // 288: ldc2_w 1382254124784036593
      // 28b: lload 3
      // 28c: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 291: athrow
      // 292: aload 24
      // 294: checkcast a/fL
      // 297: astore 26
      // 299: ldc2_w 6055282942845071792
      // 29c: lload 3
      // 29d: lcmp
      // 29e: iflt 346
      // 2a1: aload 22
      // 2a3: aload 26
      // 2a5: aconst_null
      // 2a6: ldc2_w 1374604361651569555
      // 2a9: lload 3
      // 2aa: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2af: ifnull 330
      // 2b2: aload 24
      // 2b4: checkcast a/fh
      // 2b7: astore 27
      // 2b9: lload 3
      // 2ba: ldc2_w 2056093633762109843
      // 2bd: lcmp
      // 2be: ifge 346
      // 2c1: aload 22
      // 2c3: aload 27
      // 2c5: aconst_null
      // 2c6: ldc2_w 1385746435413650809
      // 2c9: lload 3
      // 2ca: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cf: ifnull 330
      // 2d2: aload 24
      // 2d4: checkcast a/fz
      // 2d7: astore 28
      // 2d9: lconst_1
      // 2da: lload 3
      // 2db: lcmp
      // 2dc: ifge 346
      // 2df: aload 22
      // 2e1: aload 28
      // 2e3: aconst_null
      // 2e4: ldc2_w 1381877147310166287
      // 2e7: lload 3
      // 2e8: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ed: ifnull 330
      // 2f0: aload 24
      // 2f2: checkcast a/fa
      // 2f5: astore 29
      // 2f7: lload 3
      // 2f8: ldc2_w 469914002661775285
      // 2fb: lcmp
      // 2fc: ifge 346
      // 2ff: aload 22
      // 301: aload 29
      // 303: aconst_null
      // 304: ldc2_w 1378222322468749625
      // 307: lload 3
      // 308: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30d: ifnull 330
      // 310: aload 24
      // 312: goto 31f
      // 315: ldc2_w 1382254124784036593
      // 318: lload 3
      // 319: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31e: athrow
      // 31f: checkcast a/fb
      // 322: astore 30
      // 324: aload 30
      // 326: aconst_null
      // 327: ldc2_w 1386028156781181602
      // 32a: lload 3
      // 32b: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 330: aload 5
      // 332: ldc2_w 1384581194638374221
      // 335: lload 3
      // 336: invokedynamic k (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33b: iload 6
      // 33d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 340: invokeinterface java/util/List.remove (Ljava/lang/Object;)Z 2
      // 345: pop
      // 346: aload 5
      // 348: iload 6
      // 34a: lload 7
      // 34c: bipush 2
      // 34d: anewarray 4
      // 350: dup_x2
      // 351: dup_x2
      // 352: pop
      // 353: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 356: bipush 1
      // 357: swap
      // 358: aastore
      // 359: dup_x1
      // 35a: swap
      // 35b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 35e: bipush 0
      // 35f: swap
      // 360: aastore
      // 361: ldc2_w 1386527353470815368
      // 364: lload 3
      // 365: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36a: return
      // try (113 -> 119): 119 java/lang/IllegalArgumentException
      // try (116 -> 129): 129 java/lang/IllegalArgumentException
      // try (194 -> 209): 210 java/lang/IllegalArgumentException
      // try (225 -> 235): 236 java/lang/IllegalArgumentException
      // try (232 -> 245): 246 java/lang/IllegalArgumentException
      // try (266 -> 272): 272 java/lang/IllegalArgumentException
      // try (269 -> 282): 282 java/lang/IllegalArgumentException
      // try (335 -> 343): 344 java/lang/IllegalArgumentException
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Irreducible bytecode was duplicated to produce valid code
   private void J(Object[] var1) {
      long var3 = (Long)var1[0];
      long var8 = (Long)var1[5];
      int var2 = (Integer)var1[2];
      Nn var7 = (Nn)var1[1];
      boolean var5 = (Boolean)var1[4];
      var3 = c ^ var3;
      long var10 = var3 ^ 53463574743461L;
      long var12 = var3 ^ 67304248166470L;
      String[] var14 = c<"È">(-2289648906979794749L, var3);

      try {
         if (!var5) {
            Object[] var10004 = new Object[]{null, var10};
            var10004[0] = var2;
            c<"I">(var7, var10004, -2294044296669266020L, var3);
            return;
         }
      } catch (IllegalArgumentException var27) {
         throw c<"È">(var27, -2289300477173835291L, var3);
      }

      long var15 = c<"I">(this, new Object[]{var8}, -2289040257148690155L, var3);
      int var17 = c<"I">(this, new Object[]{var8 + b<"r">(22367, 2921405027660103268L ^ var3)}, -2289579688866063376L, var3);
      int[] var18 = new int[var17];
      int[] var19 = new int[var17];
      long[] var20 = new long[var17];
      int var21 = 0;

      label45:
      while (var21 < var17) {
         long var22 = var8 + b<"r">(27950, 4988566007641031697L ^ var3) + b<"r">(25764, 1657230210608319898L ^ var3) * var21;
         if (0L > var3) {
            try {
               var20[var21] = c<"I">(this, new Object[]{var22 + b<"r">(22367, 2921405027660103268L ^ var3)}, -2289040257148690155L, var3);
               var21++;
               if (var14 == null) {
                  continue;
               }
            } catch (IllegalArgumentException var26) {
               throw c<"È">(var26, -2289300477173835291L, var3);
            }

            if (0L < var3) {
               break;
            }
         }

         do {
            try {
               var18[var21] = c<"I">(this, new Object[]{var22}, -2289579688866063376L, var3);
               if (var14 != null) {
                  return;
               }

               var19[var21] = c<"I">(this, new Object[]{var22 + b<"r">(2624, 8438372197585691516L ^ var3)}, -2289579688866063376L, var3);
            } catch (IllegalArgumentException var25) {
               throw c<"È">(var25, -2289300477173835291L, var3);
            }

            try {
               var20[var21] = c<"I">(this, new Object[]{var22 + b<"r">(22367, 2921405027660103268L ^ var3)}, -2289040257148690155L, var3);
               var21++;
               if (var14 == null) {
                  continue label45;
               }
            } catch (IllegalArgumentException var24) {
               throw c<"È">(var24, -2289300477173835291L, var3);
            }
         } while (0L >= var3);
         break;
      }

      Object[] var10005 = new Object[]{null, var12, new t5(var15, (Integer)var1[3], var18, var19, var20)};
      var10005[0] = var2;
      c<"I">(var7, var10005, -2292929873797282200L, var3);
   }

   @Nullable t5 T(Object[] param1) {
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
      // 0a: lstore 5
      // 0c: dup
      // 0d: bipush 2
      // 0e: aaload
      // 0f: checkcast java/lang/Long
      // 12: invokevirtual java/lang/Long.longValue ()J
      // 15: lstore 2
      // 16: dup
      // 17: bipush 1
      // 18: aaload
      // 19: checkcast java/lang/Integer
      // 1c: invokevirtual java/lang/Integer.intValue ()I
      // 1f: istore 4
      // 21: pop
      // 22: getstatic a/z4.c J
      // 25: lload 2
      // 26: lxor
      // 27: lstore 2
      // 28: lload 2
      // 29: dup2
      // 2a: ldc2_w 112388488670590
      // 2d: lxor
      // 2e: lstore 7
      // 30: dup2
      // 31: ldc2_w 80537156708288
      // 34: lxor
      // 35: lstore 9
      // 37: pop2
      // 38: ldc2_w 1931427283949476407
      // 3b: lload 2
      // 3c: invokedynamic È (JJ)[Ljava/lang/String; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: aload 0
      // 42: getfield a/z4.L La/jU;
      // 45: lload 5
      // 47: lload 7
      // 49: bipush 2
      // 4a: anewarray 4
      // 4d: dup_x2
      // 4e: dup_x2
      // 4f: pop
      // 50: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 53: bipush 1
      // 54: swap
      // 55: aastore
      // 56: dup_x2
      // 57: dup_x2
      // 58: pop
      // 59: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5c: bipush 0
      // 5d: swap
      // 5e: aastore
      // 5f: ldc2_w 1933378743591329254
      // 62: lload 2
      // 63: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: checkcast a/Nn
      // 6b: astore 12
      // 6d: astore 11
      // 6f: aload 12
      // 71: aload 11
      // 73: ifnonnull 96
      // 76: ifnonnull 94
      // 79: goto 86
      // 7c: ldc2_w 1931626197817369361
      // 7f: lload 2
      // 80: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: athrow
      // 86: aconst_null
      // 87: goto b8
      // 8a: ldc2_w 1931626197817369361
      // 8d: lload 2
      // 8e: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: athrow
      // 94: aload 12
      // 96: lload 9
      // 98: iload 4
      // 9a: bipush 2
      // 9b: anewarray 4
      // 9e: dup_x1
      // 9f: swap
      // a0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // a3: bipush 1
      // a4: swap
      // a5: aastore
      // a6: dup_x2
      // a7: dup_x2
      // a8: pop
      // a9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // ac: bipush 0
      // ad: swap
      // ae: aastore
      // af: ldc2_w 1936419489994019309
      // b2: lload 2
      // b3: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)La/t5; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b8: areturn
      // try (63 -> 67): 68 java/lang/IllegalArgumentException
      // try (66 -> 74): 74 java/lang/IllegalArgumentException
   }

   private void D(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 4
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 7
      // 016: dup
      // 017: bipush 3
      // 018: aaload
      // 019: checkcast java/lang/Long
      // 01c: invokevirtual java/lang/Long.longValue ()J
      // 01f: lstore 5
      // 021: dup
      // 022: bipush 2
      // 023: aaload
      // 024: checkcast java/lang/Boolean
      // 027: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 02a: istore 4
      // 02c: dup
      // 02d: bipush 0
      // 02e: aaload
      // 02f: checkcast a/Nn
      // 032: astore 3
      // 033: pop
      // 034: lload 5
      // 036: bipush 32
      // 038: lshl
      // 039: iload 2
      // 03a: i2l
      // 03b: bipush 32
      // 03d: lshl
      // 03e: bipush 32
      // 040: lushr
      // 041: lor
      // 042: getstatic a/z4.c J
      // 045: lxor
      // 046: lstore 8
      // 048: lload 8
      // 04a: dup2
      // 04b: ldc2_w 10694098242476
      // 04e: lxor
      // 04f: lstore 10
      // 051: dup2
      // 052: ldc2_w 69725084910012
      // 055: lxor
      // 056: lstore 12
      // 058: pop2
      // 059: ldc2_w -1005456623873051919
      // 05c: lload 8
      // 05e: invokedynamic È (JJ)[Ljava/lang/String; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: aload 3
      // 064: iload 7
      // 066: lload 12
      // 068: bipush 2
      // 069: anewarray 4
      // 06c: dup_x2
      // 06d: dup_x2
      // 06e: pop
      // 06f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 072: bipush 1
      // 073: swap
      // 074: aastore
      // 075: dup_x1
      // 076: swap
      // 077: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 07a: bipush 0
      // 07b: swap
      // 07c: aastore
      // 07d: ldc2_w -1008336533197180912
      // 080: lload 8
      // 082: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)La/My; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: astore 15
      // 089: astore 14
      // 08b: aload 15
      // 08d: iload 4
      // 08f: ifeq 0ad
      // 092: aload 0
      // 093: aload 3
      // 094: iload 7
      // 096: lload 10
      // 098: aload 15
      // 09a: invokedynamic run (La/z4;La/Nn;IJLa/My;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/z4.lambda$twoWay$0 (La/Nn;IJLa/My;)V, ()V ]
      // 09f: goto 0ae
      // 0a2: ldc2_w -1006365760319403049
      // 0a5: lload 8
      // 0a7: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: athrow
      // 0ad: aconst_null
      // 0ae: ldc2_w -1006566622841491710
      // 0b1: lload 8
      // 0b3: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: iload 4
      // 0ba: aload 14
      // 0bc: ifnonnull 163
      // 0bf: ifeq 140
      // 0c2: goto 0d0
      // 0c5: ldc2_w -1006365760319403049
      // 0c8: lload 8
      // 0ca: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: athrow
      // 0d0: aload 3
      // 0d1: ldc2_w -1002576064077812690
      // 0d4: lload 8
      // 0d6: invokedynamic k (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: iload 7
      // 0dd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e0: lconst_1
      // 0e1: lload 5
      // 0e3: lcmp
      // 0e4: ifge 12e
      // 0e7: aload 14
      // 0e9: ifnonnull 12e
      // 0ec: goto 0fa
      // 0ef: ldc2_w -1006365760319403049
      // 0f2: lload 8
      // 0f4: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: athrow
      // 0fa: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 0ff: ifne 164
      // 102: goto 110
      // 105: ldc2_w -1006365760319403049
      // 108: lload 8
      // 10a: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: athrow
      // 110: aload 3
      // 111: ldc2_w -1002576064077812690
      // 114: lload 8
      // 116: invokedynamic k (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: iload 7
      // 11d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 120: goto 12e
      // 123: ldc2_w -1006365760319403049
      // 126: lload 8
      // 128: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: athrow
      // 12e: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 133: lconst_1
      // 134: lload 5
      // 136: lcmp
      // 137: ifge 155
      // 13a: pop
      // 13b: aload 14
      // 13d: ifnull 164
      // 140: aload 3
      // 141: ldc2_w -1002576064077812690
      // 144: lload 8
      // 146: invokedynamic k (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: iload 7
      // 14d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 150: invokeinterface java/util/List.remove (Ljava/lang/Object;)Z 2
      // 155: goto 163
      // 158: ldc2_w -1006365760319403049
      // 15b: lload 8
      // 15d: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: athrow
      // 163: pop
      // 164: return
      // try (80 -> 90): 90 java/lang/IllegalArgumentException
      // try (95 -> 102): 103 java/lang/IllegalArgumentException
      // try (101 -> 119): 120 java/lang/IllegalArgumentException
      // try (107 -> 126): 127 java/lang/IllegalArgumentException
      // try (124 -> 137): 138 java/lang/IllegalArgumentException
      // try (142 -> 157): 158 java/lang/IllegalArgumentException
   }

   private void g(Object[] var1) {
      Nn var2 = (Nn)var1[1];
      int var7 = (Integer)var1[2];
      long var5 = (Long)var1[3];
      long var3 = (Long)var1[0];
      var3 = c ^ var3;
      long var8 = var3 ^ 2595828766936L;
      long var10 = (var3 ^ 53713618068582L) >>> 8;
      int var12 = (int)((var3 ^ 53713618068582L) << 56 >>> 56);
      float var13 = Float.intBitsToFloat(c<"I">(this, new Object[]{var5}, 8621241024185224301L, var3));
      long var10001 = var5 + b<"r">(2624, 8438361011719058657L ^ var3);
      Object[] var10005 = new Object[]{null, null, Integer.valueOf((byte)var12)};
      var10005[1] = var10;
      var10005[0] = var10001;
      String var14 = c<"I">(this, var10005, 8628652882655877960L, var3);
      long var15 = var5
         + b<"r">(22367, 2921393648016681465L ^ var3)
         + c<"I">(this, new Object[]{var5 + b<"r">(2624, 8438361011719058657L ^ var3)}, 8621241024185224301L, var3);
      Object var10000 = this.X;
      var10001 = c<"I">(this, new Object[]{var15 + b<"r">(22367, 2921393648016681465L ^ var3)}, 8621781310873073288L, var3);
      Object[] var10004 = new Object[]{null, var8};
      var10004[0] = var10001;
      Object var17 = c<"I">(var10000, var10004, 8624392253172206512L, var3);

      label17: {
         try {
            var10000 = Objects.requireNonNull(c<"k">(var2, 8625469770177654102L, var3));
            if (var17 == null) {
               var22 = null;
               break label17;
            }
         } catch (IllegalArgumentException var18) {
            throw c<"È">(var18, 8622087850920136312L, var3);
         }

         var22 = new y3(
            new _E(var14, c<"I">(c<"k">(c<"k">(this.b, 8624905560554395582L, var3), 8622770530068624821L, var3)[var7 - 1], 8625132455848436887L, var3)),
            var17,
            var13
         );
      }

      c<"I">(var10000, var22, 8621029849224028871L, var3);
   }

   private void t(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 8
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast java/lang/Integer
      // 012: invokevirtual java/lang/Integer.intValue ()I
      // 015: istore 3
      // 016: dup
      // 017: bipush 4
      // 018: aaload
      // 019: checkcast java/lang/Long
      // 01c: invokevirtual java/lang/Long.longValue ()J
      // 01f: lstore 6
      // 021: dup
      // 022: bipush 0
      // 023: aaload
      // 024: checkcast a/Nn
      // 027: astore 2
      // 028: dup
      // 029: bipush 3
      // 02a: aaload
      // 02b: checkcast java/lang/Long
      // 02e: invokevirtual java/lang/Long.longValue ()J
      // 031: lstore 4
      // 033: pop
      // 034: getstatic a/z4.c J
      // 037: lload 6
      // 039: lxor
      // 03a: lstore 6
      // 03c: lload 6
      // 03e: dup2
      // 03f: ldc2_w 24074004695840
      // 042: lxor
      // 043: lstore 9
      // 045: dup2
      // 046: ldc2_w 80029597208278
      // 049: lxor
      // 04a: lstore 11
      // 04c: dup2
      // 04d: ldc2_w 95925906282222
      // 050: lxor
      // 051: lstore 13
      // 053: dup2
      // 054: ldc2_w 60087389832719
      // 057: lxor
      // 058: lstore 15
      // 05a: dup2
      // 05b: ldc2_w 24875815927912
      // 05e: lxor
      // 05f: dup2
      // 060: bipush 48
      // 062: lushr
      // 063: l2i
      // 064: istore 17
      // 066: dup2
      // 067: bipush 16
      // 069: lshl
      // 06a: bipush 16
      // 06c: lushr
      // 06d: lstore 18
      // 06f: pop2
      // 070: dup2
      // 071: ldc2_w 51810068385263
      // 074: lxor
      // 075: dup2
      // 076: bipush 48
      // 078: lushr
      // 079: l2i
      // 07a: istore 20
      // 07c: dup2
      // 07d: bipush 16
      // 07f: lshl
      // 080: bipush 48
      // 082: lushr
      // 083: l2i
      // 084: istore 21
      // 086: dup2
      // 087: bipush 32
      // 089: lshl
      // 08a: bipush 32
      // 08c: lushr
      // 08d: l2i
      // 08e: istore 22
      // 090: pop2
      // 091: pop2
      // 092: getstatic a/z4.r [La/jR;
      // 095: iload 8
      // 097: aaload
      // 098: astore 24
      // 09a: ldc2_w -461709211402847891
      // 09d: lload 6
      // 09f: invokedynamic È (JJ)[Ljava/lang/String; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: aload 0
      // 0a5: lload 4
      // 0a7: bipush 1
      // 0a8: anewarray 4
      // 0ab: dup_x2
      // 0ac: dup_x2
      // 0ad: pop
      // 0ae: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b1: bipush 0
      // 0b2: swap
      // 0b3: aastore
      // 0b4: ldc2_w -461650850731441570
      // 0b7: lload 6
      // 0b9: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: istore 25
      // 0c0: astore 23
      // 0c2: aload 0
      // 0c3: lload 4
      // 0c5: sipush 2624
      // 0c8: ldc2_w 8438403568309222098
      // 0cb: lload 6
      // 0cd: lxor
      // 0ce: invokedynamic r (IJ)J bsm=a/z4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: ladd
      // 0d4: bipush 1
      // 0d5: anewarray 4
      // 0d8: dup_x2
      // 0d9: dup_x2
      // 0da: pop
      // 0db: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0de: bipush 0
      // 0df: swap
      // 0e0: aastore
      // 0e1: ldc2_w -461650850731441570
      // 0e4: lload 6
      // 0e6: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: istore 26
      // 0ed: aload 0
      // 0ee: lload 4
      // 0f0: sipush 22367
      // 0f3: ldc2_w 2921375993458157514
      // 0f6: lload 6
      // 0f8: lxor
      // 0f9: invokedynamic r (IJ)J bsm=a/z4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: ladd
      // 0ff: bipush 1
      // 100: anewarray 4
      // 103: dup_x2
      // 104: dup_x2
      // 105: pop
      // 106: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 109: bipush 0
      // 10a: swap
      // 10b: aastore
      // 10c: ldc2_w -461650850731441570
      // 10f: lload 6
      // 111: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: istore 27
      // 118: aload 0
      // 119: lload 4
      // 11b: sipush 27950
      // 11e: ldc2_w 4988536767232433599
      // 121: lload 6
      // 123: lxor
      // 124: invokedynamic r (IJ)J bsm=a/z4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: ladd
      // 12a: bipush 1
      // 12b: anewarray 4
      // 12e: dup_x2
      // 12f: dup_x2
      // 130: pop
      // 131: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 134: bipush 0
      // 135: swap
      // 136: aastore
      // 137: ldc2_w -461650850731441570
      // 13a: lload 6
      // 13c: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: istore 28
      // 143: aload 0
      // 144: lload 4
      // 146: sipush 26077
      // 149: ldc2_w 6051449838479758658
      // 14c: lload 6
      // 14e: lxor
      // 14f: invokedynamic r (IJ)J bsm=a/z4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: ladd
      // 155: bipush 1
      // 156: anewarray 4
      // 159: dup_x2
      // 15a: dup_x2
      // 15b: pop
      // 15c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 15f: bipush 0
      // 160: swap
      // 161: aastore
      // 162: ldc2_w -461650850731441570
      // 165: lload 6
      // 167: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: aload 23
      // 16e: ifnonnull 183
      // 171: ifeq 186
      // 174: goto 182
      // 177: ldc2_w -462497744355934133
      // 17a: lload 6
      // 17c: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: athrow
      // 182: bipush 1
      // 183: goto 187
      // 186: bipush 0
      // 187: istore 29
      // 189: aload 0
      // 18a: lload 4
      // 18c: sipush 25764
      // 18f: ldc2_w 1657200969987904564
      // 192: lload 6
      // 194: lxor
      // 195: invokedynamic r (IJ)J bsm=a/z4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: ladd
      // 19b: bipush 1
      // 19c: anewarray 4
      // 19f: dup_x2
      // 1a0: dup_x2
      // 1a1: pop
      // 1a2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1a5: bipush 0
      // 1a6: swap
      // 1a7: aastore
      // 1a8: ldc2_w -461650850731441570
      // 1ab: lload 6
      // 1ad: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: istore 30
      // 1b4: aload 0
      // 1b5: lload 4
      // 1b7: sipush 28866
      // 1ba: ldc2_w 7946637933812432982
      // 1bd: lload 6
      // 1bf: lxor
      // 1c0: invokedynamic r (IJ)J bsm=a/z4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: ladd
      // 1c6: bipush 1
      // 1c7: anewarray 4
      // 1ca: dup_x2
      // 1cb: dup_x2
      // 1cc: pop
      // 1cd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d0: bipush 0
      // 1d1: swap
      // 1d2: aastore
      // 1d3: ldc2_w -462296692415235909
      // 1d6: lload 6
      // 1d8: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: lstore 31
      // 1df: aload 24
      // 1e1: ldc2_w -463074559750234203
      // 1e4: lload 6
      // 1e6: invokedynamic W (JJ)La/jR; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: if_acmpne 258
      // 1ee: aload 0
      // 1ef: getfield a/z4.b La/yw;
      // 1f2: iload 17
      // 1f4: i2c
      // 1f5: iload 25
      // 1f7: iload 26
      // 1f9: iload 27
      // 1fb: lload 18
      // 1fd: iload 28
      // 1ff: iload 29
      // 201: bipush 7
      // 203: anewarray 4
      // 206: dup_x1
      // 207: swap
      // 208: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 20b: bipush 6
      // 20d: swap
      // 20e: aastore
      // 20f: dup_x1
      // 210: swap
      // 211: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 214: bipush 5
      // 215: swap
      // 216: aastore
      // 217: dup_x2
      // 218: dup_x2
      // 219: pop
      // 21a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 21d: bipush 4
      // 21e: swap
      // 21f: aastore
      // 220: dup_x1
      // 221: swap
      // 222: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 225: bipush 3
      // 226: swap
      // 227: aastore
      // 228: dup_x1
      // 229: swap
      // 22a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 22d: bipush 2
      // 22e: swap
      // 22f: aastore
      // 230: dup_x1
      // 231: swap
      // 232: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 235: bipush 1
      // 236: swap
      // 237: aastore
      // 238: dup_x1
      // 239: swap
      // 23a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 23d: bipush 0
      // 23e: swap
      // 23f: aastore
      // 240: ldc2_w -459828052897923921
      // 243: lload 6
      // 245: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Ws; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24a: goto 259
      // 24d: ldc2_w -462497744355934133
      // 250: lload 6
      // 252: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 257: athrow
      // 258: aconst_null
      // 259: astore 33
      // 25b: aload 23
      // 25d: aload 2
      // 25e: ldc2_w -465318374150971275
      // 261: lload 6
      // 263: invokedynamic k (Ljava/lang/Object;JJ)La/lJ; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 268: astore 34
      // 26a: ifnonnull 322
      // 26d: aload 34
      // 26f: lconst_0
      // 270: lload 6
      // 272: lcmp
      // 273: ifge 320
      // 276: ifnull 2fb
      // 279: goto 287
      // 27c: ldc2_w -462497744355934133
      // 27f: lload 6
      // 281: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 286: athrow
      // 287: aload 34
      // 289: ldc2_w -466832460438072318
      // 28c: lload 6
      // 28e: invokedynamic k (Ljava/lang/Object;JJ)La/Uj; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 293: ldc2_w -462613241345416095
      // 296: lload 6
      // 298: invokedynamic I (Ljava/lang/Object;JJ)Z bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29d: dup
      // 29e: istore 35
      // 2a0: aload 23
      // 2a2: ifnonnull 2f4
      // 2a5: ifeq 2d5
      // 2a8: goto 2b6
      // 2ab: ldc2_w -462497744355934133
      // 2ae: lload 6
      // 2b0: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b5: athrow
      // 2b6: iload 35
      // 2b8: sipush 30069
      // 2bb: ldc2_w 76221452191328320
      // 2be: lload 6
      // 2c0: lxor
      // 2c1: lconst_1
      // 2c2: lload 6
      // 2c4: lcmp
      // 2c5: ifgt 2e0
      // 2c8: invokedynamic r (IJ)I bsm=a/z4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cd: ixor
      // 2ce: istore 36
      // 2d0: aload 23
      // 2d2: ifnull 4ea
      // 2d5: iload 35
      // 2d7: sipush 12130
      // 2da: ldc2_w 3548016783102521920
      // 2dd: lload 6
      // 2df: lxor
      // 2e0: invokedynamic r (IJ)I bsm=a/z4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e5: ixor
      // 2e6: goto 2f4
      // 2e9: ldc2_w -462497744355934133
      // 2ec: lload 6
      // 2ee: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f3: athrow
      // 2f4: istore 36
      // 2f6: aload 23
      // 2f8: ifnull 4ea
      // 2fb: new a/lJ
      // 2fe: dup
      // 2ff: aload 0
      // 300: aload 2
      // 301: aload 0
      // 302: getfield a/z4.Y La/Uj;
      // 305: ldc2_w -463720342379305165
      // 308: lload 6
      // 30a: invokedynamic I (Ljava/lang/Object;JJ)La/Uj; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30f: iload 20
      // 311: i2s
      // 312: swap
      // 313: iload 21
      // 315: i2c
      // 316: swap
      // 317: aload 24
      // 319: iload 22
      // 31b: aload 33
      // 31d: invokespecial a/lJ.<init> (La/z4;La/Nn;SCLa/Uj;La/jR;ILa/Ws;)V
      // 320: astore 34
      // 322: aload 2
      // 323: aload 34
      // 325: ldc2_w -465318374150971275
      // 328: lload 6
      // 32a: invokedynamic i (Ljava/lang/Object;La/lJ;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32f: aload 34
      // 331: lload 31
      // 333: ldc2_w -460406580727781135
      // 336: lload 6
      // 338: invokedynamic i (Ljava/lang/Object;JJJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33d: aload 23
      // 33f: ifnonnull 3c6
      // 342: aload 34
      // 344: aload 24
      // 346: aload 33
      // 348: bipush 2
      // 349: anewarray 4
      // 34c: dup_x1
      // 34d: swap
      // 34e: bipush 1
      // 34f: swap
      // 350: aastore
      // 351: dup_x1
      // 352: swap
      // 353: bipush 0
      // 354: swap
      // 355: aastore
      // 356: ldc2_w -468331824716676936
      // 359: lload 6
      // 35b: lconst_1
      // 35c: lload 6
      // 35e: lcmp
      // 35f: ifge 4bd
      // 362: lload 6
      // 364: lconst_0
      // 365: lcmp
      // 366: iflt 3b3
      // 369: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36e: iload 3
      // 36f: tableswitch 358 0 2 36 92 312
      // 388: ldc2_w -462497744355934133
      // 38b: lload 6
      // 38d: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 392: athrow
      // 393: aload 34
      // 395: lload 9
      // 397: iload 30
      // 399: bipush 2
      // 39a: anewarray 4
      // 39d: dup_x1
      // 39e: swap
      // 39f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3a2: bipush 1
      // 3a3: swap
      // 3a4: aastore
      // 3a5: dup_x2
      // 3a6: dup_x2
      // 3a7: pop
      // 3a8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3ab: bipush 0
      // 3ac: swap
      // 3ad: aastore
      // 3ae: ldc2_w -463593502842213121
      // 3b1: lload 6
      // 3b3: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b8: goto 3c6
      // 3bb: ldc2_w -462497744355934133
      // 3be: lload 6
      // 3c0: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c5: athrow
      // 3c6: aload 23
      // 3c8: ifnull 4e9
      // 3cb: aload 2
      // 3cc: ldc2_w -467010449830822815
      // 3cf: lload 6
      // 3d1: invokedynamic k (Ljava/lang/Object;JJ)La/WA; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d6: bipush 0
      // 3d7: anewarray 4
      // 3da: ldc2_w -459875371901295863
      // 3dd: lload 6
      // 3df: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e4: dup
      // 3e5: istore 35
      // 3e7: aload 23
      // 3e9: ifnonnull 43b
      // 3ec: ifeq 41c
      // 3ef: goto 3fd
      // 3f2: ldc2_w -462497744355934133
      // 3f5: lload 6
      // 3f7: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fc: athrow
      // 3fd: iload 35
      // 3ff: sipush 415
      // 402: ldc2_w 1598422245834988705
      // 405: lload 6
      // 407: lxor
      // 408: invokedynamic r (IJ)I bsm=a/z4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40d: lload 6
      // 40f: lconst_0
      // 410: lcmp
      // 411: iflt 42c
      // 414: ixor
      // 415: istore 36
      // 417: aload 23
      // 419: ifnull 4ea
      // 41c: iload 35
      // 41e: sipush 31495
      // 421: ldc2_w 1587103140900955707
      // 424: lload 6
      // 426: lxor
      // 427: invokedynamic r (IJ)I bsm=a/z4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42c: ixor
      // 42d: goto 43b
      // 430: ldc2_w -462497744355934133
      // 433: lload 6
      // 435: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43a: athrow
      // 43b: istore 36
      // 43d: lload 6
      // 43f: ldc2_w 244904304895190106
      // 442: lcmp
      // 443: ifge 466
      // 446: aload 23
      // 448: ifnull 4ea
      // 44b: aload 34
      // 44d: lload 11
      // 44f: bipush 1
      // 450: anewarray 4
      // 453: dup_x2
      // 454: dup_x2
      // 455: pop
      // 456: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 459: bipush 0
      // 45a: swap
      // 45b: aastore
      // 45c: ldc2_w -463749667759799586
      // 45f: lload 6
      // 461: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 466: aload 23
      // 468: ifnull 4e9
      // 46b: goto 479
      // 46e: ldc2_w -462497744355934133
      // 471: lload 6
      // 473: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 478: athrow
      // 479: aload 34
      // 47b: lload 15
      // 47d: bipush 1
      // 47e: anewarray 4
      // 481: dup_x2
      // 482: dup_x2
      // 483: pop
      // 484: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 487: bipush 0
      // 488: swap
      // 489: aastore
      // 48a: ldc2_w -464609354317604235
      // 48d: lload 6
      // 48f: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 494: aload 23
      // 496: ifnull 4e9
      // 499: goto 4a7
      // 49c: ldc2_w -462497744355934133
      // 49f: lload 6
      // 4a1: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a6: athrow
      // 4a7: aload 34
      // 4a9: lload 13
      // 4ab: bipush 1
      // 4ac: anewarray 4
      // 4af: dup_x2
      // 4b0: dup_x2
      // 4b1: pop
      // 4b2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4b5: bipush 0
      // 4b6: swap
      // 4b7: aastore
      // 4b8: ldc2_w -467246990594680526
      // 4bb: lload 6
      // 4bd: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c2: aload 23
      // 4c4: ifnull 4e9
      // 4c7: goto 4d5
      // 4ca: ldc2_w -462497744355934133
      // 4cd: lload 6
      // 4cf: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d4: athrow
      // 4d5: new java/lang/IllegalArgumentException
      // 4d8: dup
      // 4d9: aconst_null
      // 4da: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 4dd: athrow
      // 4de: ldc2_w -462497744355934133
      // 4e1: lload 6
      // 4e3: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e8: athrow
      // 4e9: return
      // 4ea: iload 36
      // 4ec: iload 35
      // 4ee: ixor
      // 4ef: sipush 12130
      // 4f2: ldc2_w 3548016783102521920
      // 4f5: lload 6
      // 4f7: lxor
      // 4f8: invokedynamic r (IJ)I bsm=a/z4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4fd: ixor
      // 4fe: tableswitch 30 0 3 -463 -179 -133 -515
      // 51c: aconst_null
      // 51d: athrow
      // try (177 -> 200): 201 java/lang/IllegalArgumentException
      // try (251 -> 315): 315 java/lang/IllegalArgumentException
      // try (327 -> 334): 335 java/lang/IllegalArgumentException
      // try (348 -> 351): 352 java/lang/IllegalArgumentException
      // try (368 -> 377): 378 java/lang/IllegalArgumentException
      // try (410 -> 445): 445 java/lang/IllegalArgumentException
      // try (417 -> 470): 471 java/lang/IllegalArgumentException
      // try (488 -> 491): 492 java/lang/IllegalArgumentException
      // try (508 -> 517): 518 java/lang/IllegalArgumentException
      // try (527 -> 545): 546 java/lang/IllegalArgumentException
      // try (529 -> 566): 567 java/lang/IllegalArgumentException
      // try (550 -> 587): 588 java/lang/IllegalArgumentException
      // try (571 -> 597): 597 java/lang/IllegalArgumentException
   }

   private void R(Object[] var1) {
      int var5 = (Integer)var1[4];
      Nn var7 = (Nn)var1[1];
      int var6 = (Integer)var1[2];
      long var2 = (Long)var1[0];
      int var4 = (Integer)var1[3];
      var2 = c ^ var2;
      long var8 = var2 ^ 62375992792746L;
      vr var10 = Objects.requireNonNull(c<"k">(var7, 1107396266449371733L, var2));
      Object[] var10006 = new Object[]{null, null, null, var5};
      var10006[2] = var4;
      var10006[1] = var8;
      var10006[0] = var6;
      c<"I">(var10, var10006, 1106024581020373008L, var2);
   }

   private Nn X(Object[] param1) {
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
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 4
      // 16: pop
      // 17: getstatic a/z4.c J
      // 1a: lload 4
      // 1c: lxor
      // 1d: lstore 4
      // 1f: lload 4
      // 21: dup2
      // 22: ldc2_w 26977577585921
      // 25: lxor
      // 26: lstore 6
      // 28: pop2
      // 29: ldc2_w 8841322944816888392
      // 2c: lload 4
      // 2e: invokedynamic È (JJ)[Ljava/lang/String; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: aload 0
      // 34: getfield a/z4.L La/jU;
      // 37: lload 2
      // 38: lload 6
      // 3a: bipush 2
      // 3b: anewarray 4
      // 3e: dup_x2
      // 3f: dup_x2
      // 40: pop
      // 41: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 44: bipush 1
      // 45: swap
      // 46: aastore
      // 47: dup_x2
      // 48: dup_x2
      // 49: pop
      // 4a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4d: bipush 0
      // 4e: swap
      // 4f: aastore
      // 50: ldc2_w 8839373128528379289
      // 53: lload 4
      // 55: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: checkcast a/Nn
      // 5d: astore 9
      // 5f: astore 8
      // 61: aload 9
      // 63: aload 8
      // 65: ifnonnull 91
      // 68: ifnonnull 8f
      // 6b: goto 79
      // 6e: ldc2_w 8841126220858016622
      // 71: lload 4
      // 73: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: new java/lang/IllegalArgumentException
      // 7c: dup
      // 7d: lload 2
      // 7e: pop2
      // 7f: aconst_null
      // 80: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 83: athrow
      // 84: ldc2_w 8841126220858016622
      // 87: lload 4
      // 89: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/z4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: athrow
      // 8f: aload 9
      // 91: areturn
      // try (53 -> 57): 58 java/lang/IllegalArgumentException
      // try (56 -> 69): 69 java/lang/IllegalArgumentException
   }

   private int S(Object[] var1) {
      return (int)e.get((byte[])this.t, (int)Math.toIntExact((Long)var1[0]));
   }

   private long K(Object[] var1) {
      return (long)u.get((byte[])this.t, (int)Math.toIntExact((Long)var1[0]));
   }

   private String o(Object[] var1) {
      long var3 = (Long)var1[0];
      int var2 = (Integer)var1[2];
      long var5 = (Long)var1[1];
      long var7 = (var5 << 8 | (long)var2 << 56 >>> 56) ^ c;
      int var9 = c<"I">(this, new Object[]{var3}, 1733837503895086022L, var7);
      return new String(this.t, Math.toIntExact(var3 + b<"r">(2624, 8438353374134033226L ^ var7)), var9, StandardCharsets.UTF_8);
   }

   static {
      long var22 = c ^ 97590500830180L;
      a();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var22 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var17 = new long[22];
      int var14 = 0;
      String var15 = "ó£Rúî{\u0001A\u0002 ·GßãåÿI¾¼\u0080L\u0096\tx.´\u0084Ã\u0016{]YÓd¿¿\t°§¡»üÚ¢`±\u0089\u009a'\u0096u·©\u009d\u000f^D4l}mæ\u0010ù¤Ý\u009d_2µ\\®®$±\u0002z4¨ ×ñ¼Ii\u0080°\u0084\u0082«[=Ûá\u0005ï\u008ad?qz»ã\u000bÙ\r\u009bºL\u0080 îÒk\u008c\u0016«r0T\u00153É\u009fò\u0011È\u000b:\rïÉà\u001aO!\u009d?\u008eÔ:\u0097\u001dH\u00129W\u0092o\u001fÎß\u0094F\u0082³\u0099\u0081&2";
      int var16 = "ó£Rúî{\u0001A\u0002 ·GßãåÿI¾¼\u0080L\u0096\tx.´\u0084Ã\u0016{]YÓd¿¿\t°§¡»üÚ¢`±\u0089\u009a'\u0096u·©\u009d\u000f^D4l}mæ\u0010ù¤Ý\u009d_2µ\\®®$±\u0002z4¨ ×ñ¼Ii\u0080°\u0084\u0082«[=Ûá\u0005ï\u008ad?qz»ã\u000bÙ\r\u009bºL\u0080 îÒk\u008c\u0016«r0T\u00153É\u009fò\u0011È\u000b:\rïÉà\u001aO!\u009d?\u008eÔ:\u0097\u001dH\u00129W\u0092o\u001fÎß\u0094F\u0082³\u0099\u0081&2"
         .length();
      byte var13 = 0;

      label50:
      while (true) {
         int var10001 = var13;
         var13 += 8;
         byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
         long[] var26 = var17;
         var10001 = var14++;
         long var34 = (var18[0] & 255L) << 56
            | (var18[1] & 255L) << 48
            | (var18[2] & 255L) << 40
            | (var18[3] & 255L) << 32
            | (var18[4] & 255L) << 24
            | (var18[5] & 255L) << 16
            | (var18[6] & 255L) << 8
            | var18[7] & 255L;
         byte var39 = -1;

         while (true) {
            long var19 = var34;
            byte[] var21 = var11.doFinal(
               new byte[]{
                  (byte)(var19 >>> 56),
                  (byte)(var19 >>> 48),
                  (byte)(var19 >>> 40),
                  (byte)(var19 >>> 32),
                  (byte)(var19 >>> 24),
                  (byte)(var19 >>> 16),
                  (byte)(var19 >>> 8),
                  (byte)var19
               }
            );
            long var44 = (var21[0] & 255L) << 56
               | (var21[1] & 255L) << 48
               | (var21[2] & 255L) << 40
               | (var21[3] & 255L) << 32
               | (var21[4] & 255L) << 24
               | (var21[5] & 255L) << 16
               | (var21[6] & 255L) << 8
               | var21[7] & 255L;
            switch (var39) {
               case 0:
                  var26[var10001] = var44;
                  if (var13 >= var16) {
                     d = var17;
                     g = new ConcurrentHashMap();
                     n = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var22 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[9];
                     int var3 = 0;
                     String var4 = "\u0006\u000eªÈí\u0014\u008eádq\u008aBT§\u0013Q²!5\u001b\u0019\u0000\u0014!Çz\u009eªæ©ä(«x\u00adkqø\u0097;\u008a6O¡¿þÏÙi\u00ad´d/¶\u001a×";
                     int var5 = "\u0006\u000eªÈí\u0014\u008eádq\u008aBT§\u0013Q²!5\u001b\u0019\u0000\u0014!Çz\u009eªæ©ä(«x\u00adkqø\u0097;\u008a6O¡¿þÏÙi\u00ad´d/¶\u001a×"
                        .length();
                     byte var2 = 0;

                     label34:
                     while (true) {
                        int var31 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var31, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var31 = var3++;
                        long var37 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var42 = -1;

                        while (true) {
                           long var8 = var37;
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
                           var44 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var42) {
                              case 0:
                                 var28[var31] = var44;
                                 if (var2 >= var5) {
                                    j = var6;
                                    l = new ConcurrentHashMap();
                                    r = c<"È">(2307759461853022975L, var22);
                                    x = new My[0];
                                    H = new t5[0];
                                    e = MethodHandles.byteArrayViewVarHandle(int[].class, ByteOrder.LITTLE_ENDIAN);
                                    u = MethodHandles.byteArrayViewVarHandle(long[].class, ByteOrder.LITTLE_ENDIAN);
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var31] = var44;
                                 if (var2 < var5) {
                                    continue label34;
                                 }

                                 var4 = "\u000e\r\u009fÈeO\b\u0015H\u000fº\u001d-ª(\u008d";
                                 var5 = "\u000e\r\u009fÈeO\b\u0015H\u000fº\u001d-ª(\u008d".length();
                                 var2 = 0;
                           }

                           byte var33 = var2;
                           var2 += 8;
                           var7 = var4.substring(var33, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var31 = var3++;
                           var37 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var42 = 0;
                        }
                     }
                  }
                  break;
               default:
                  var26[var10001] = var44;
                  if (var13 < var16) {
                     continue label50;
                  }

                  var15 = "~#}°À)ýªà\u001bìÅJ\u0005\u0087f";
                  var16 = "~#}°À)ýªà\u001bìÅJ\u0005\u0087f".length();
                  var13 = 0;
            }

            byte var30 = var13;
            var13 += 8;
            var18 = var15.substring(var30, var13).getBytes("ISO-8859-1");
            var26 = var17;
            var10001 = var14++;
            var34 = (var18[0] & 255L) << 56
               | (var18[1] & 255L) << 48
               | (var18[2] & 255L) << 40
               | (var18[3] & 255L) << 32
               | (var18[4] & 255L) << 24
               | (var18[5] & 255L) << 16
               | (var18[6] & 255L) << 8
               | var18[7] & 255L;
            var39 = 0;
         }
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 25729;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = g.get(var14);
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
      long var5 = d[var3];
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
      Object[] var9 = (Object[])i.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            i.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/z4", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = g.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/z4" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 18721;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = l.get(var14);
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
      long var5 = j[var3];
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
      Object[] var9 = (Object[])n.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            n.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/z4", var15);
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
      var10000 = l.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/z4" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (q[var4] != null) {
         return var4;
      }

      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 16;
         case 1 -> 27;
         case 2 -> 20;
         case 3 -> 5;
         case 4 -> 34;
         case 5 -> 40;
         case 6 -> 2;
         case 7 -> 44;
         case 8 -> 45;
         case 9 -> 17;
         case 10 -> 14;
         case 11 -> 48;
         case 12 -> 9;
         case 13 -> 11;
         case 14 -> 35;
         case 15 -> 58;
         case 16 -> 8;
         case 17 -> 50;
         case 18 -> 29;
         case 19 -> 1;
         case 20 -> 25;
         case 21 -> 12;
         case 22 -> 36;
         case 23 -> 26;
         case 24 -> 63;
         case 25 -> 60;
         case 26 -> 21;
         case 27 -> 31;
         case 28 -> 23;
         case 29 -> 49;
         case 30 -> 7;
         case 31 -> 28;
         case 32 -> 62;
         case 33 -> 15;
         case 34 -> 10;
         case 35 -> 59;
         case 36 -> 41;
         case 37 -> 24;
         case 38 -> 53;
         case 39 -> 43;
         case 40 -> 38;
         case 41 -> 32;
         case 42 -> 19;
         case 43 -> 22;
         case 44 -> 30;
         case 45 -> 39;
         case 46 -> 18;
         case 47 -> 56;
         case 48 -> 4;
         case 49 -> 42;
         case 50 -> 47;
         case 51 -> 33;
         case 52 -> 0;
         case 53 -> 57;
         case 54 -> 61;
         case 55 -> 6;
         case 56 -> 52;
         case 57 -> 37;
         case 58 -> 3;
         case 59 -> 54;
         case 60 -> 46;
         case 61 -> 51;
         case 62 -> 13;
         default -> 55;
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

      q[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      p[0] = "\u0004%uG";
      p[1] = long.class;
      q[1] = "java/lang/Long";
      p[2] = "%\n,\u0005";
      p[3] = "@+b1\u0017-5\u000bi>\u0006bT\u0005b5\u00028 ";
      p[4] = void.class;
      q[4] = "java/lang/Void";
      p[5] = "b\u0014-\u0013";
      p[6] = "X*ju?\u00188";
      p[7] = int.class;
      q[7] = "java/lang/Integer";
      p[8] = "Hun?";
      p[9] = " EdoneUeo`\u007f*4kdk{p@";
      p[10] = "j\u0016h\"";
      p[11] = "|4Vwi~\t\u0014]xx1h\u001aVs|k\u001c";
      p[12] = "%^mf";
      p[13] = " X#\u0010";
      p[14] = float.class;
      q[14] = "java/lang/Float";
      p[15] = "hol%";
      p[16] = "\u0006`\u000fo";
      p[17] = "\u0014,\u000b\u00026ga\f\u0000\r'(\u001c\u0014\u0013\n.at";
      p[18] = ",f01o\u001a'i!~\b\u001a*b!1-74`3=$\u00182B>3$\u00062n)>";
      p[19] = "\tMez";
      p[20] = "}\n&5\u0002f\b*-:\u0013)i$&1\u0017s\u001d";
      p[21] = "7!S I<B\u0001X/Xs#\u000fS$\\)W";
      p[22] = "Kp\u000b\u0003zW@\u007f\u001aL\u0007OSx\u0013\u0005";
      p[23] = "\tg h";
      p[24] = "7\u0003W-y]B#\\\"h\u0012#-W)lHW";
      p[25] = "\u000e\u0013W\u001a\u0000;\u0005\u001cFUa5\u000e\u0017B\u000f";
      p[26] = "LqY\f[v9QR\u0003J9X_Y\bNc,";
      p[27] = "}?</$)\b\u001f7 5fi\u0011<+1<\u001d";
      p[28] = "\u007fKU;";
      p[29] = "9\u007fk&";
      p[30] = "\u001e\u0000*KA\u0017k !DPX\n.*OT\u0002~";
      p[31] = "_%Tv";
      p[32] = "Y7\u00058\ty9";
      p[33] = "^\"MH\u0000O>";
      p[34] = "\u0016ow?";
      p[35] = "(j S";
      p[36] = "owjqu\u0019dx{>\u0018\u0019deo";
      p[37] = "N#\u0003H";
      p[38] = "ba\u0003#l\u001b\u0017A\b,}TvO\u0003'y\u000e\u0002";
      p[39] = "\u0006F2|";
      p[40] = " ynnz\u0013UYeak\\4Wnjo\u0006@";
      p[41] = "Pb\".\u0001\"%B)!\u0010mDL\"*\u001470";
      p[42] = "VwrB";
      p[43] = "F0LT3EM?]\u001bO\\B?[WqL";
      p[44] = "%T\u0004\u000f";
      p[45] = "3}:P";
      p[46] = "\\[5{";
      p[47] = "kRe\f9\fuZ\u007fCq\foPg\u0004x\u0017/p|\u0003d\flVa";
      p[48] = "\u0004?o\\";
      p[49] = "u7T*\u000e:\u0000\u0017_%\u001fua\u0019T.\u001b/\u0015";
      p[50] = "m}Bl";
      p[51] = "`&\u0001)z`\u0015\u0006\n&k/t\b\u0001-ou\u0000";
      p[52] = "YzN\bCIGrTG!U@o";
      p[53] = "\u001d \u0000E";
      p[54] = "L\u000f/yWmR\u000756\u001fmH\r-q\u0016v\b'7l:wH\u001d,u\u001cj";
      p[55] = "jJHs5\u0016\u001fjC|$Y~dHw \u0003\n";
      p[56] = "\\h0A\u0014\u0003)H;N\u0005LHF0E\u0001\u0016<";
      p[57] = "~&B^\u001e+\u000b\u0006IQ\u000fdj\bBZ\u000b>\u001e";
      p[58] = "\u001a\u0004M0\u0000Jo$F?\u0011\u0005\u000e*M4\u0015_z";
      p[59] = "lqaNT";
      p[60] = ")P\u0013|\u007f\\\\p\u0018sn\u0013=~\u0013xjII";
      p[61] = boolean.class;
      q[61] = "java/lang/Boolean";
      p[62] = "\nb\u001b-:[\u007fB\u0010\"+\u0014\u001eL\u001b)/Nj";
      p[63] = "siH#\u0015]\u0006IC,\u0004\u0012gGH'\u0000H\u0013";
      p[64] = ".\u0005I\u000f";
      p[65] = "BJU\nw#\"";
      p[66] = "e\u0017H&l\u0002\u00107C)}Mq9H\"y\u0017\u0005";
      p[67] = "4tTX fAT_W1) ZT\\5sT";
      p[68] = ">'CkfHK\u0007Hdw\u0007*\tCos]^";
      p[69] = "\u000b_mD";
      p[70] = "L\rw/+\u00029-| :MX#w+>\u0017,";
      p[71] = "*Woh4m_wdg%\">yol!xJ";
      p[72] = "\u007fxEv\u001a\u001b\nXNy\u000bTkVEr\u000f\u000e\u001f";
      p[73] = "I<r6";
      p[74] = "Y6\u001dG\u0018G,\u0016\u0016H\t\bM\u0018\u001dC\rR9";
      p[75] = "9h,V\bILH'Y\u0019\u0006-F,R\u001d\\Y";
      p[76] = "GOD@\bs2oOO\u0019<SaDD\u001df'";
      p[77] = "\f-+HC{y\r GR4\u0018\u0003+LVnl";
      p[78] = "\u000f?\u000f\u0014\u007f\u0006z\u001f\u0004\u001bnI\u001b\u0011\u000f\u0010j\u0013o";
      p[79] = "\u0007\u0017\u0014gc'r7\u001fhrh\u00139\u0014cv2g";
      p[80] = "<#;Ug(I\u00030Zvg(\r;Qr=\\";
      p[81] = "(:w@,0]\u001a|O=\u007f<\u0014wD9%H";
      p[82] = ")j\u0000Kb\u001f\\J\u000bDsP=D\u0000Ow\nI";
      p[83] = "ezOoXv\u0010ZD`I9qTOkMc\u0005";
      p[84] = "`'?0_4\u0015\u00074?N{t\t?4J!\u0000";
      p[85] = "Hejr";
      p[86] = "\u0002M=\u00168\u000fwm6\u0019)@\u0016c=\u0012-\u001ab";
      p[87] = "$u\u0002!Ft/z\u0013n\u000ew<q\u001d'\u00066\u0003q\u0019/\u001aa\u001dq\u0013-\rv:";
      p[88] = "E|\u0019|jA0\\\u0012s{\u000eQR\u0019x\u007fT%";
      p[89] = "cm\u0001lxd\u0016M\nci+wC\u0001hmq\u0003";
      p[90] = "M\u0005z06Y8%q?'\u0016Y+z4#L-";
      p[91] = "ra\u0013l[0\u0007A\u0018cJ\u007ffO\u0013hN%\u0012";
      p[92] = "\u001d!GO'Lh\u0001L@6\u0003\t\u000fGK2Y}";
      p[93] = "\ty\nY[\u0013|Y\u0001VJ\\\u001dW\n]N\u0006i";
      p[94] = "+@E\u0010@6^`N\u001fQy?nE\u0014U#K";
      p[95] = ":CN\t";
      p[96] = "K+\u001b\u0001";
      p[97] = ",[S[%rY{XT4=8uS_0gL";
      p[98] = "\u001bl,ge,nL'htc\u000fB,cp9{";
      p[99] = "h\"2Leg\u001d\u00029Ct(|\f2Hpr\b";
      p[100] = "ES\u0017-G 0s\u001c\"VoQ}\u0017)R5%";
      p[101] = "\u001c2=q:#i\u00126~+l\b\u001c=u/6|";
      p[102] = "\u0000|/P[ju\\$_J%\u0014R/TN\u007f`";
      p[103] = "b:J@+R\u0017\u001aAO:\u001dv\u0014JD>G\u0002";
      p[104] = "u_\u0017fD\f\u0000\u007f\u001ciUCaq\u0017bQ\u0019\u0015";
      p[105] = "3KE[Z\u001bFkNTKT'eE_O\u000eS";
      p[106] = "\u000ea]8(u{AV79:\u001aO]<=`n";
      p[107] = "rHk\u0000";
      p[108] = "Ea=X";
      p[109] = "}[~\u007f\u0013\u001f\b{up\u0002Piu~{\u0006\n\u001d";
      p[110] = "&=\u0018\u0013ZA-2\t\\7E-.=\u0017\u0005X)2\r\u0017";
      p[111] = "Z2\u0011\u0003";
      p[112] = "y0uj";
      p[113] = "Gs\"5";
      p[114] = "IYsb";
      p[115] = "\u000b*Z\u000b";
      p[116] = "q-VdQF\u0004\r]k@\te\u0003V`DS\u0011";
      p[117] = "Q\u0015\u0012K";
      p[118] = "D\f[\u000f\u001aG1,P\u0000\u000b\bP\"[\u000b\u000fR$";
      p[119] = "r5k,uf\u0007\u0015`#d)f\u001bk(`s\u0012";
      p[120] = "F\u0017? \u0003\t374/\u0012FR9?$\u0016\u001c&";
      p[121] = "\u0012'\u0002\\8\u000eg\u0007\tS)A\u0006\t\u0002X-\u001br";
      p[122] = "\u001aYc\u0005\rzoyh\n\u001c5\u000ewc\u0001\u0018oz";
      p[123] = "\u007f\u0007W\u001e/P\n'\\\u0011>\u001fk)W\u001a:E\u001f";
      p[124] = "?xT4oXJX_;~\u0017+VT0zM_";
      p[125] = "4O\u001en";
      p[126] = "Tb";
      p[127] = "\tnA&K\u000b\u001a\u007f[4{\u0004urUqC\u0004\u0014f@xKyNaDuKH\th\u0004#{";
      p[128] = "\u0003\u0019qK{/LN}_\u0005(<NnQ`6N\u001ey\u000bc/<OmL9x\r\bd\foH";
      p[129] = ",\u0000[\u0001 @v\u001b\u000b\u0005\u001eCO\u001aI\u0017c\u0012#@RGg,,\u0000[\u0001 @v\u001b\u000b\u0005\u001e";
      p[130] = "\u0001C:Z!\u0011@V& \nu\u0004_;E5\u0007THaF,u\u0003\b5I6\bS\b#QK";
      p[131] = "]\rgz\u0014\r\u0016\r{aBl\u0015\u0002\u0016~]\u0007\u001a^z$FW\u001e";
      p[132] = "\u0010\u0003KT\u001d\u001b\u000f\u0002ZNx\fm\u0001\u000fK\u0017\u0017P\u0013L\u0018\u0019gV\u0011L\u0014HV\u0011\u0018\fBx";
      p[133] = "\u0002\u0016fy\u0007rX\ryrcG`N>4Rb\rK45\n:`Oj4_;Q\bct\t\u000b";
      p[134] = "DpS\u001b'-\u000b'_\u000fY\u0011{'L\u0001<4\tw[[?-{ \u001b\u000f07\u0006p\u001b\u0019(J";
      p[135] = "'#1\u0007sD!33^CoM%:\u0000{Hw2.\u0001x-";
      p[136] = "\u0014e\u0000@\byK(\u0017\u0005VD_\u0018_\u0003S*C'VP\u0004.\u0011\u0018";
      p[137] = "R5D\u0001HrW3\u000eCpH;eXB\u001fo^'\r\u0010N";
      p[138] = "\u000fG!I;8@\u0010-]E60A1Q4c\bK0]x_[H0CygQI<\u000fE";
      p[139] = "8w\u0002}X\u001ehr\u001ed!\u0016T!\u0001bD\u0006&q\u00168G\u001fTw\u0000m_\u00012'\u0005qFx";
      p[140] = "\u0019\\\u0007\u0000\u0007QV\u000b\u000b\u0014yi&\u000b\u0018\u001a\u001cHT[\u000f@\u001fQ&\n\u001b\u0007E\u0006\u0017M\u0012G\u00136";
      p[141] = "A\u001c\u007fNT]\u0000\tc4B9D\u0000~Q@K\u0014\u0017$RY9\u000f\u0014|NRD\f\u0013!L>";
      p[142] = "\u0013\u001cAY4b\\KMMJH,K^C/{^\u001bI\u0019,b,J]^v5\u001d\rT\u001e \u0005";
      p[143] = "K[\u000f\u0012?;\u0004\f\u0003\u0006A\u001ft\f\u0010\b$\"\u0006\\\u0007R';t\u000fGW,6ID\u0019\b*\\";
      p[144] = "\u0003<i4|?\u0006:#vD\u0006je&%*1Ulur.c";
      p[145] = "I*T\\}m\u00131\u0004XC\\*=FB2{P:NXr\u0001I*T\\}m\u00131\u0004XC";
      p[146] = "\u001bL\u00036\u0004\u0013\u0012\f\n$\u0005s\\|U\u007fS\n\u001a\u001c\\?Z\u0018\u001b";
      p[147] = "*9Kx\u0001\u0007enGl\u007f0\u0015nTb\u001a\u001eg>C8\u0019\u0007\u0015kHc\u0005\nq*]\u007f\u007f";
      p[148] = "i0UT\n\u0012&gY@t\nVgJN\u0011\u000b$7]\u0014\u0012\u0012VfISHEg!@\u0013\u001eu";
      p[149] = "H;<\u001e0!L-gDU\r,{eZ.)E.4\u00136\",";
      p[150] = "2w\u0016\u000e}\u001d} \u001a\u001a\u0003\"\r \t\u0014f\u0004\u007fp\u001eNe\u001d\r!\n\t?J<f\u0003Iiz";
      p[151] = "0\u001cDL\u0013q`\u0019XUjl\\JGS\u000fi.\u001aP\t\fp\\M\u0010]\u0003j!\u001d\u0010K\u001b\u0017";
      p[152] = "cO\u0006{u\\1\b\f!?052Q-/U$@\u0001:uV=2P.2\fj\u0003\u0017'rZZ";
      p[153] = "x\f0g}#7[<s\u0003 G[/}f:5\u000b8'e#GZ,`?tv\u001d% iD";
      p[154] = ":Gj4Auh\u0000`n\u000b\u0019c:=b\u001b|}HmuA\u007fd:<a\u0006%3\u000b{hFs\u0003";
      p[155] = "\u0001\bE06c^ERuh^}u\u001a0`#\bHE}wfVu";
      p[156] = "\u0013\u0006w\"X\u0005R\u0013kX_a\u0011Mx1O\u001cAMn)";
      p[157] = "KVRmz4NP\u0018/B1\"\fNv'*P\\Y,$3\"\rMk~d\u0013JD+(T";
      p[158] = "v\u0016(\u0019g\u001a=\u00164\u00021{\u0016\u000bYD9\u001e-\u000b9\u0017>C&\u0018";
      p[159] = "So\\]\u0001w\u0018mQOS\u00128\u0002\u0003SE.Z3DZ\u0005xj";
      p[160] = "\\MgR3\u0003X[<\bV?8\u000ek\u000f3\u001bJ^|U0\u00028\u000e7Um\tJW{P=\u00148";
      p[161] = "\f\"y9oF\\'e \u0016f`tz&s^\u0012$m|pG`w),xN_~z{|\u001c`";
      p[162] = "-d$n@1o1v?=>\u001d8vxF4%y{kOTt3{}Dd}xvy=dp0r|X&%b#\u0001";
      p[163] = "\u000b#VLy\u0005B;\u001aD\u001d\u001b2z\u0007Gx\u0001@*\u0010\u001d{\u00182{\u0004Z!O\u0003<\r\u001aw\u007f";
      p[164] = "}883C\u0011<-$ICu{q 2G\u001c. i*L";
      p[165] = "\u0003&j0\u0011ILqf$ol<qu*\nPN!bp\tI<pv7S\u001e\r7\u007fw\u0005.";
      p[166] = "G_z.\tm\u001f\u001ei%\f\u000e\u001bb;{\r`\u0013]2(ZdAb9+\u001a2MS~\"Zd}";
      p[167] = "F($PS(\t\u007f(D- y\u007f;JH1\u000b/,\u0010K(y~8W\u0011\u007fH91\u0017GO";
      p[168] = "<F#\f.&n\u0001)VdJE;w\r+'o\u0006<St!";
      p[169] = "d\n\u0000~AfeVIf\u0006[\u00065\u0001+_egWGn_=;5\u0000yCgn\u0004Gp\u00031^";
      p[170] = "Vbk\u0014;n\blu\u0012GC8*f\f\"zJzqV!c8p`\u001d~|\u0001`h\u000e)\u0004";
      p[171] = "+\tQ*AN{\fM38TG_R5]V5\u000fEo^OG^Q(\u0004\u0018v\u0019XhR(";
      p[172] = "iGZ^1u _\u0016VUaP\u001e\u000bU0q\"N\u001c\u000f3hP\u001f\bHi?aX\u0001\b?\u000f";
      p[173] = "=& \u001b\nym#<\u0002sYQp#\u0004\u0016a# 4^\u0015xQ&\"\u000b\rf7v'\u0017\u0014\u001f";
      p[174] = "*t\u0006\t<xka\u001as\u0010\u001c/h\u0007\u0016(n\u007f\u007f]\u00151\u001c,h\u0002\u0013nygj\u000f\u0001<\u001c";
      p[175] = "\u001d`A>!\bR7M*_5\"7^$:\u0011PgI~9\b\"6]9c_\u0013qTy5o";
      p[176] = "\u0001\u0010mLv\u0007\u0012BvB\u0017g~\t4\u0017xD\u000e\u00143\u0017(8E\u0017r\u0015'\t\u0002\u001e2C\u0017";
      p[177] = "+\r16\"GdZ=\"\\N\u0014Z.,9^f\n9v:G\u0014[-1`\u0010%\u001c$q6 ";
      p[178] = "\u0005u&{u7\u0001c}!\u0010\u000eai<',=\u0005ezxa";
      p[179] = "Qmv0oITk<rWL849!9G\u0007=jv=\u0015";
      p[180] = "% /\u0002b6!r0\n$\nD\u001euS6cbc%S {\u001f%&\u0015e:.b/U3\n";
      p[181] = "qg!hP\b8\u007fm`4 H>pcQ\f:ng9R\u0015H?s~\bByxz>^r";
      p[182] = "<*Yt-\u0010<p\u0002<$`Y\u001a\u000et{\u001c\u007f*\u0007?v\u0018\u0006!\t2!P7f\u0000rw`";
      p[183] = "LG\u001cN3\u001c\u0007E\u0011\\ay%*\u0005C3A\bK\u0011V:Iu\u0011\u0016R7IDV\u001f\u0012ay";
      p[184] = "\u0002%\u0017\b6;\u0007#]J\u000e%k=\u001dLc`\t~\f\u0017~";
      p[185] = "cnrC\u0011\\\"{n948a%}P\u0006E1%kH";
      p[186] = "?]:i\u0001Ep\n6}\u007fn\u0000\n%s\u001a\\rZ2)\u0019E\u0000\u000b&nC\u00121L/.\u0015\"";
      p[187] = "\u000f58'\u0017gN $]\u001e\u0003\n)98\u0003qZ>c;\u001a\u0003P/(d\u0005:@';3}";
      p[188] = "\u00031`\u001brEJ),\u0013\u0016n:h1\u0010sAH8&JpX:i2\r*\u000f\u000b.;M|?";
      p[189] = "\u0011\t\u0000A\u0007uH\u001dQ\u000fcP*Q\u000e\u001a\u001f`HS\u0005\u0019\u0001";
      p[190] = ";\u0010+\u001e-v2P\"\f,\u0016|I \u001axm\u0002\u0019uVq.`Z{\u0015*v\u0002";
      p[191] = "@D4E\u0018G\u000b\u0012>NM,\tybNBI\u0007\u000b2Y\u0018J\u001eycM_\u0010IH$D\u001fFy";
      p[192] = "\u0018\u0002\u000bjfxY\u0017\u0017\u0010P\u001c\u001d\u001e\nurnM\tPvk\u001c\u001c\u001d\u0017,<-[\u0014Wz\f";
      p[193] = "*c=a\u0002~dv7g>cZwu'Qe*jr'\u0001\u0019ai3%\u000e(&`ss>";
      p[194] = "\u0004\u0010j6/\u0004M\b&>K3=I;=.\u0000O\u0019,g-\u0019=H8 wN\f\u000f1`!~";
      p[195] = "z7\u0005\u0010\r<*2\u0019\tt\u001f\u0016a\u0006\u000f\u0011$d1\u0011U\u0012=\u00167\u0007\u0000\n#pg\u0002\u001c\u0013Z";
      p[196] = "9f{M|KicgT\u0005IU0xR`S'`o\bcJU3+XkCj:x\u000fo\u0011U";
      p[197] = "bo$`9P)9.kl;\u001dRrkc^% \"|9]<Rq8iU5mxk>QgR";
      p[198] = "D!kQf%\u00054w+NAA=jNr3\u0011*0MkA@>w\u0017<p\u000777A\f";
      p[199] = ")j\r\u0010k\u0014yo\u0011\t\u0012;E<\u000e\u000fw\f7l\u0019Ut\u0015Ej\u000f\u0000l\u000b#:\n\u001cur";
      p[200] = "P\u001bh\u0019E#\u000fV\u007f\\\u001b\u001e\u0018f5\n\t\"YWr\u0003Iti";
      p[201] = "UTd_\n\u0018\u0007\u0013n\u0005@t/)3\tP\u0011\u0012[c\u001e\n\u0012\u000b)2\nMH\\\u0018u\u0003\r\u001el";
      p[202] = "#l>T4Nby\".#*pq0P'L t,I";
      p[203] = "\u001cc3Q9J\u0018f\"\\^o\"e1Q;RP5&\u000b8K\"d2Lb\u001c\u0013#;\f4,";
      p[204] = "[E9\u0011\u000bu\t\u00023KA\u0019\u00048mWVdR\u00052\u001aA!\f";
      p[205] = "[PRL\b;\u001aEN6=_^LSS\u001c-\u000e[\tP\u0005_Y\u001b]_\u001f\"\t\u001bKGb";
      p[206] = "\u000bkj%a\u0002J~v_mf\u000ewk:u\u0014^`19lfN}h-;\u0003Hcf:\u000b";
      p[207] = "ZJD$\u0015\u0012\u0019\u0018\u0019<J->qC5DH\u001e\u0003\u0013\"\u001eK\u0007qCdE\u0013Y\u0013\u0005!EK\u0005q";
      p[208] = "\u0019l\u000e(APIi\u001218Nu:\r7]H\u0007j\u001am^Qu;\u000e*\u0004\u0006D|\u0007jR6";
      p[209] = "M]eH\u0011a\u0002\ni\\ojr\nzR\nx\u0000Zm\b\tar\u000byOS6CLp\u000f\u0005\u0006";
      p[210] = "!\u001f\u0013.em%\tHt\u0000dE]\u0016}>o/\u0004\u0002,p";
      p[211] = "VB\u0014mv*\u0017W\b\u0017UNP\r\u001fyrqY^H} ";
      p[212] = "\"?\u000f\u0013l\"px\u0005I&N\\BXE6+e0\bRl(|B[\u0016< u}REk$'B";
      p[213] = "[f\u0015Y!3\u001as\t#1W]-KN!j\u0016s\u0014H";
      p[214] = "^|\u001e\u0014_\r\u001fi\u0002n[i[`\u001f\u000bK\u001b\u000bwE\bRiZc\u0002R\u0005X\u001djB\u00045";
      p[215] = "R#D `[\u000b7\u0015n\u0004Ci!D$j_\u0019%N\u007f:";
      p[216] = "\u007f}\u0016Y@Bz{\\\u001bxY\u0016 ]L\u0011_kp]Z\t";
      p[217] = "f\u0002/n\u000564E%4OZ=\u007fx8_?!\r(/\u0005<8\u007fy;BfoN>2\u00020_";
      p[218] = "\u0016`!_\u001fwWu=%\u0007\u0013Ks#\u0014\u0011j\u0011h<\u001f";
      p[219] = "=n9=\u001aT|{%G:0=n9=\u001aT|{%";
      p[220] = "|sZw\fO,vFnuC\u0010%Yh\u0010WbuN2\u0013N\u0010$ZuI\u0019!cS5\u001f)";
      p[221] = "x(9^o;=xa\u001a%P$\u0011i\u001a67}c?D&70\u0011kM+lq ,Dk:A";
      p[222] = "j>)j\na++5\u0010\u0006\u0005hu&y\u001dx8u0a";
      p[223] = "`,Okq\u001fb!\u00134\r\u0019\u00072\u0019(j\u0017d+\u00134hy";
      p[224] = "W~\u0003KZQ\u0018)\u000f_$Sh)\u001cQAH\u001ay\u000b\u000bBQh(\u001fL\u0018\u0006Yo\u0016\fN6";
      p[225] = "Gg\u00009/1\u0006r\u001cC\u001cUE,\u000f*8(\u0015,\u00192";
      p[226] = "Ss\u0016k\f1Wv\u0007fk\u0006mu\u0014k\u000e)\u001f%\u00031\r0m/\u0012zR/T?\u001ai\u0005W";
      p[227] = "\u000eK\u0013|mN\u0004G\n.r6hv\u0012|c\u000fLO\u0002tpX4M\u001ck/\u0006\u0005\n\u0015+y6";
      p[228] = "_\u0007J4y9\u0016\u001f\u0006<\u001d#f^\u001b?x=\u0014\u000e\fe{$f_\u0018\"!sW\u0018\u0011bwC";
      p[229] = "Y\u0006\u0007`v+]\u0003\u0016m\u0011(g\u0000\u0005`t3\u0015P\u0012:w*g\u0001\u0006}-}VF\u000f={M";
      p[230] = "T?p<t\u0019Q9:~L:=f;x!\u0013\u0000-e''";
      p[231] = "m\u000e'\t(j=\u000b;\u0010Qi\u0001X$\u00164rs\b3L7k\u0001Y'\u000bm<0\u001e.K;\f";
      p[232] = "a\r.\n\u0010e \u00182p!\u00017\u001c?\nBa2\u001auH";
      p[233] = "N\u001b~A.#\u0001LrUP#qLa[5:\u0003\u001cv\u00016#q\u0018uY!>\u000b\u001f}CaD";
      p[234] = "T\u0014\u001d\n)`WG\u0010X5\u000f\u001c\u007f\u001c\u0019-~\u0017\u0005\u001b\u00117>m";
      p[235] = "N&H{\u0010\u007f\u001caB!Z\u0013\u0011[\u001f-Jv\t)O:\u0010u\u0010[\u001e.W/GjY'\u0017yw";
      p[236] = "\u0010f\u0002\u001a)rB!\b@c\u001ew\u001bULs{Wi\u0005[)xN\u001bTOn\"\u0019*\u0013F.t)";
      p[237] = "\u0004\u0007MzriE\u0012Q\u0000^\r\u0002NU{vdW\u001f\u001cc}";
      p[238] = ";C\u0004<H\u0010r[H4,\u000b\u0002\u001aU7I\u0014pJBmJ\r\u0002\u001bV*\u0010Z3\\_jFj";
      p[239] = "\u0007\u0005E@5c]\u001eZKQDe\u0004^\u001a,$\t^EJ(\u001a^\t[Ma+\u0019\u0000\u001b\u001bQ";
      p[240] = "npM\u007fL\u001a/eQ\u0005X~h9U~H\u0017=h\u001cfC";
      p[241] = "W`jx(\u001aRf :\u0010\">:vcu\u0004Lja9v\u001d>;u~,J\u000f||>zz";
      p[242] = "Bz-!\u001cb\u0003o1[\u0015\u0006Dv `Mj\u00161*:\u0007";
      p[243] = "y^r\u00168V6\t~\u0002FMF\tm\f#O4YzV VF\bn\u0011z\u0001wOgQ,1";
      p[244] = "\u0004\u0007<\"\u0003\u0001\u0001\u0001v`;\u0005m] 9^\u001f\u001f\r7c]\u0006m\\#$\u0007Q\\\u001b*dQa";
      p[245] = "|%q&?(\"=.+nT\u0006C+/f1;1{8<2\"C(%z8?*v#}+?C";
      p[246] = "!\u0006\u001aj~M\"D\u0004'DvG\u0016\u0003xuS>L\u0018g~7";
      p[247] = "\u0017\u0015F\bIAU@\u0014Y4O'I\u0014\u001eOD\u001f\b\u0019\rF$NB\u0019\u001bM\u0014G\t\u0014\u001f4\u0014JA\u0010\u001aQV\u001f\u0013Ag";
      p[248] = "W0,\u007fX$\u000750f!-;f/`D<I68:G%;g,}\u001dr\n %=KB";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = p[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(q[var4], false, z4.class.getClassLoader());
            p[var4] = var5;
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
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = q[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            p[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  p[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(1762962291350367L, 0L);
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
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = q[var4];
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
            p[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1762962291350367L, 0L);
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
                  p[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(1762962291350367L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'k' && var8 != 'i' && var8 != 'W' && var8 != 193) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)p[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'I') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 200) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)p[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'k') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'i') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'W') {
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
         throw new RuntimeException("a/z4" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
