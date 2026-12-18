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
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class Fv {
   private final CE4 x;
   private final wW U;
   private final AtomicReference<@Nullable Object> t;
   private final List<EH<O>> o;
   private final List<EH<N3<?>>> S;
   private @Nullable yw p;
   private volatile @Nullable yw s;
   private volatile boolean m;
   private volatile long q;
   private volatile boolean X;
   private volatile long Y;
   private @Nullable CPP H;
   private static String[] P;
   private static final long a = odd.EM(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final ConcurrentMap f;
   private static final Map g;
   private static final long h;
   private static final Object[] i = new Object[10];
   private static final String[] j = new String[10];

   public Fv(CE4 var1, wW var2) {
      long var3 = a ^ 109182327821982L;
      long var5 = var3 ^ 73465684932756L;
      super();
      this.t = new AtomicReference<>();
      this.o = new ArrayList<>();
      this.S = new ArrayList<>();
      A0.S(new Object[]{var5});
      this.x = Objects.requireNonNull(var1, null);
      this.U = Objects.requireNonNull(var2, null);
   }

   public Fv(CE4 var1, gF var2, wW var3) {
      this(var1, var3);
      var2.Z(this::L);
   }

   public static CE4 A(Consumer<CE4> var0) {
      CE4 var1 = new CE4();
      sN.s(var1);
      var1.v(ZQ.J);
      var1.v(Zj.Z);
      var1.v(Z_.B);
      var1.v(Z6.U);
      var1.v(Zm.j);
      var1.v(Zd.X);
      var1.v(Zf.L);
      var1.v(Zp.m);
      var1.v(ZB.w);
      var0.accept(var1);
      return var1;
   }

   public CE4 h() {
      return this.x;
   }

   public gM a(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Fv.a J
      // 03: ldc2_w 77632253419915
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 14242761710488
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -7242057319523517814
      // 14: lload 2
      // 15: invokedynamic X (JJ)[Ljava/lang/String; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: aload 0
      // 1b: lload 4
      // 1d: bipush 1
      // 1e: anewarray 4
      // 21: dup_x2
      // 22: dup_x2
      // 23: pop
      // 24: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 27: bipush 0
      // 28: swap
      // 29: aastore
      // 2a: invokevirtual a/Fv.v ([Ljava/lang/Object;)La/yw;
      // 2d: aload 1
      // 2e: invokevirtual a/yw.W (Ljava/lang/String;)La/gM;
      // 31: astore 7
      // 33: astore 6
      // 35: aload 7
      // 37: aload 6
      // 39: ifnull 63
      // 3c: ifnonnull 61
      // 3f: goto 4c
      // 42: ldc2_w -7242757913339116370
      // 45: lload 2
      // 46: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: new java/lang/IllegalStateException
      // 4f: dup
      // 50: aconst_null
      // 51: pop
      // 52: aconst_null
      // 53: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 56: athrow
      // 57: ldc2_w -7242757913339116370
      // 5a: lload 2
      // 5b: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: aload 7
      // 63: areturn
      // try (29 -> 33): 34 java/lang/IllegalStateException
      // try (32 -> 45): 45 java/lang/IllegalStateException
   }

   public O x(Pe var1, String var2, OB var3) {
      O var4 = O.t(var1, this.x, this.a(var2), var3);
      this.o.add(new EH<>(var2, var4));
      return var4;
   }

   public O t(Pe var1, String var2, OB var3, Object var4) {
      O var5 = O.K(var1, this.x, this.a(var2), var3, var4);
      this.o.add(new EH<>(var2, var5));
      return var5;
   }

   public <M> N3<M> z(R5 var1, String var2, Class<M> var3, jR var4) {
      N3 var5 = var1.K(this.a(var2), var3, var4);
      this.S.add(new EH<>(var2, var5));
      return var5;
   }

   public @Nullable Jl r(OB param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Fv.a J
      // 003: ldc2_w 104088513816586
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -3243133734050909429
      // 00b: lload 2
      // 00c: invokedynamic X (JJ)[Ljava/lang/String; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 0
      // 012: getfield a/Fv.o Ljava/util/List;
      // 015: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 01a: astore 5
      // 01c: astore 4
      // 01e: aload 5
      // 020: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 025: ifeq 0a1
      // 028: aload 5
      // 02a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 02f: checkcast a/EH
      // 032: astore 6
      // 034: aload 6
      // 036: aload 4
      // 038: ifnull 0d9
      // 03b: invokevirtual a/EH.sK ()Ljava/lang/Object;
      // 03e: aload 4
      // 040: ifnull 079
      // 043: goto 050
      // 046: ldc2_w -3243270968415449809
      // 049: lload 2
      // 04a: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: athrow
      // 050: checkcast a/O
      // 053: invokevirtual a/O.s ()Z
      // 056: ifeq 074
      // 059: goto 066
      // 05c: ldc2_w -3243270968415449809
      // 05f: lload 2
      // 060: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: athrow
      // 066: aconst_null
      // 067: goto 080
      // 06a: ldc2_w -3243270968415449809
      // 06d: lload 2
      // 06e: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: athrow
      // 074: aload 6
      // 076: invokevirtual a/EH.sK ()Ljava/lang/Object;
      // 079: checkcast a/O
      // 07c: aload 1
      // 07d: invokevirtual a/O.O (La/OB;)La/Jl;
      // 080: astore 7
      // 082: aload 7
      // 084: aload 4
      // 086: ifnull 09b
      // 089: ifnull 09c
      // 08c: goto 099
      // 08f: ldc2_w -3243270968415449809
      // 092: lload 2
      // 093: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: athrow
      // 099: aload 7
      // 09b: areturn
      // 09c: aload 4
      // 09e: ifnonnull 01e
      // 0a1: aload 0
      // 0a2: getfield a/Fv.S Ljava/util/List;
      // 0a5: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0aa: astore 5
      // 0ac: aload 5
      // 0ae: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0b3: ifeq 11d
      // 0b6: aload 5
      // 0b8: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0bd: checkcast a/EH
      // 0c0: astore 6
      // 0c2: aload 6
      // 0c4: aload 4
      // 0c6: ifnull 0f5
      // 0c9: invokevirtual a/EH.sK ()Ljava/lang/Object;
      // 0cc: goto 0d9
      // 0cf: ldc2_w -3243270968415449809
      // 0d2: lload 2
      // 0d3: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: athrow
      // 0d9: checkcast a/N3
      // 0dc: invokevirtual a/N3.f ()Z
      // 0df: ifeq 0f0
      // 0e2: aconst_null
      // 0e3: goto 0fc
      // 0e6: ldc2_w -3243270968415449809
      // 0e9: lload 2
      // 0ea: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: athrow
      // 0f0: aload 6
      // 0f2: invokevirtual a/EH.sK ()Ljava/lang/Object;
      // 0f5: checkcast a/N3
      // 0f8: aload 1
      // 0f9: invokevirtual a/N3.Z (La/OB;)La/Jl;
      // 0fc: astore 7
      // 0fe: aload 7
      // 100: aload 4
      // 102: ifnull 117
      // 105: ifnull 118
      // 108: goto 115
      // 10b: ldc2_w -3243270968415449809
      // 10e: lload 2
      // 10f: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: athrow
      // 115: aload 7
      // 117: areturn
      // 118: aload 4
      // 11a: ifnonnull 0ac
      // 11d: aconst_null
      // 11e: areturn
      // try (19 -> 25): 26 java/lang/IllegalStateException
      // try (22 -> 33): 34 java/lang/IllegalStateException
      // try (30 -> 40): 40 java/lang/IllegalStateException
      // try (50 -> 54): 55 java/lang/IllegalStateException
      // try (74 -> 78): 79 java/lang/IllegalStateException
      // try (83 -> 88): 88 java/lang/IllegalStateException
      // try (98 -> 102): 103 java/lang/IllegalStateException
   }

   public void g(@Nullable CPP var1) {
      this.H = var1;
   }

   public void C() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Fv.a J
      // 03: ldc2_w 13067398932921
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 1390845125273383608
      // 0b: lload 1
      // 0c: invokedynamic X (JJ)[Ljava/lang/String; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnull 38
      // 17: getfield a/Fv.m Z
      // 1a: ifne 68
      // 1d: goto 2a
      // 20: ldc2_w 1391264239532723356
      // 23: lload 1
      // 24: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: goto 38
      // 2e: ldc2_w 1391264239532723356
      // 31: lload 1
      // 32: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: aload 3
      // 39: ifnull 5d
      // 3c: getfield a/Fv.s La/yw;
      // 3f: ifnonnull 68
      // 42: goto 4f
      // 45: ldc2_w 1391264239532723356
      // 48: lload 1
      // 49: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: aload 0
      // 50: goto 5d
      // 53: ldc2_w 1391264239532723356
      // 56: lload 1
      // 57: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: aload 0
      // 5e: bipush 0
      // 5f: anewarray 4
      // 62: invokevirtual a/Fv.x ([Ljava/lang/Object;)La/yw;
      // 65: putfield a/Fv.s La/yw;
      // 68: return
      // try (8 -> 13): 14 java/lang/IllegalStateException
      // try (11 -> 19): 20 java/lang/IllegalStateException
      // try (24 -> 28): 29 java/lang/IllegalStateException
      // try (26 -> 34): 35 java/lang/IllegalStateException
   }

   public void p(yw var1) {
      long var2 = a ^ 133879808488863L;
      this.m = (boolean)b<"h">(22132, 481974519817531224L ^ var2);
      this.t.set(Objects.requireNonNull(var1, null));
   }

   public void m(String var1) {
      long var2 = a ^ 69690841750396L;
      this.m = (boolean)b<"h">(22132, 481911431759118779L ^ var2);
      this.t.set(new pU(Objects.requireNonNull(var1, null)));
   }

   public void L() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Fv.a J
      // 003: ldc2_w 76874755135712
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 11330633202881
      // 00d: lxor
      // 00e: lstore 3
      // 00f: pop2
      // 010: aload 0
      // 011: lload 3
      // 012: bipush 1
      // 013: anewarray 4
      // 016: dup_x2
      // 017: dup_x2
      // 018: pop
      // 019: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 01c: bipush 0
      // 01d: swap
      // 01e: aastore
      // 01f: invokevirtual a/Fv.Z ([Ljava/lang/Object;)V
      // 022: ldc2_w 2455596823836083169
      // 025: lload 1
      // 026: invokedynamic X (JJ)[Ljava/lang/String; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: aload 0
      // 02c: getfield a/Fv.t Ljava/util/concurrent/atomic/AtomicReference;
      // 02f: aconst_null
      // 030: invokevirtual java/util/concurrent/atomic/AtomicReference.getAndSet (Ljava/lang/Object;)Ljava/lang/Object;
      // 033: astore 6
      // 035: astore 5
      // 037: aload 6
      // 039: aload 5
      // 03b: ifnull 051
      // 03e: ifnonnull 04f
      // 041: goto 04e
      // 044: ldc2_w 2456587689023929797
      // 047: lload 1
      // 048: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: athrow
      // 04e: return
      // 04f: aload 6
      // 051: aload 5
      // 053: ifnull 09c
      // 056: instanceof a/pU
      // 059: ifeq 09a
      // 05c: goto 069
      // 05f: ldc2_w 2456587689023929797
      // 062: lload 1
      // 063: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: athrow
      // 069: aload 6
      // 06b: checkcast a/pU
      // 06e: astore 7
      // 070: aload 0
      // 071: getfield a/Fv.H La/CPP;
      // 074: astore 8
      // 076: aload 8
      // 078: aload 5
      // 07a: ifnull 08f
      // 07d: ifnull 099
      // 080: goto 08d
      // 083: ldc2_w 2456587689023929797
      // 086: lload 1
      // 087: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: athrow
      // 08d: aload 8
      // 08f: aload 7
      // 091: invokevirtual a/pU.RP ()Ljava/lang/String;
      // 094: invokeinterface a/CPP.Z (Ljava/lang/String;)V 2
      // 099: return
      // 09a: aload 6
      // 09c: checkcast a/yw
      // 09f: astore 7
      // 0a1: aload 0
      // 0a2: aload 7
      // 0a4: putfield a/Fv.p La/yw;
      // 0a7: new java/util/ArrayList
      // 0aa: dup
      // 0ab: invokespecial java/util/ArrayList.<init> ()V
      // 0ae: astore 8
      // 0b0: bipush 0
      // 0b1: istore 9
      // 0b3: aload 0
      // 0b4: getfield a/Fv.o Ljava/util/List;
      // 0b7: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/Fv.lambda$apply$0 (La/EH;)Z, (La/EH;)Z ]
      // 0bc: invokeinterface java/util/List.removeIf (Ljava/util/function/Predicate;)Z 2
      // 0c1: pop
      // 0c2: aload 0
      // 0c3: getfield a/Fv.o Ljava/util/List;
      // 0c6: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0cb: astore 10
      // 0cd: aload 10
      // 0cf: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0d4: ifeq 188
      // 0d7: aload 10
      // 0d9: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0de: checkcast a/EH
      // 0e1: astore 11
      // 0e3: aload 5
      // 0e5: aload 7
      // 0e7: aload 11
      // 0e9: invokevirtual a/EH.bl ()Ljava/lang/String;
      // 0ec: invokevirtual a/yw.W (Ljava/lang/String;)La/gM;
      // 0ef: astore 12
      // 0f1: ifnull 197
      // 0f4: aload 5
      // 0f6: ifnull 159
      // 0f9: goto 106
      // 0fc: ldc2_w 2456587689023929797
      // 0ff: lload 1
      // 100: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: athrow
      // 106: aload 12
      // 108: ifnonnull 149
      // 10b: goto 118
      // 10e: ldc2_w 2456587689023929797
      // 111: lload 1
      // 112: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: aload 8
      // 11a: aload 11
      // 11c: invokevirtual a/EH.bl ()Ljava/lang/String;
      // 11f: sipush 22493
      // 122: ldc2_w 5396083877941198951
      // 125: lload 1
      // 126: lxor
      // 127: invokedynamic m (IJ)Ljava/lang/String; bsm=a/Fv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 131: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 136: pop
      // 137: aload 5
      // 139: ifnonnull 0cd
      // 13c: goto 149
      // 13f: ldc2_w 2456587689023929797
      // 142: lload 1
      // 143: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: athrow
      // 149: aload 11
      // 14b: invokevirtual a/EH.sK ()Ljava/lang/Object;
      // 14e: checkcast a/O
      // 151: aload 12
      // 153: invokevirtual a/O.Y (La/gM;)V
      // 156: iinc 9 1
      // 159: goto 183
      // 15c: astore 13
      // 15e: aload 8
      // 160: aload 11
      // 162: invokevirtual a/EH.bl ()Ljava/lang/String;
      // 165: aload 13
      // 167: invokevirtual java/lang/RuntimeException.getMessage ()Ljava/lang/String;
      // 16a: sipush 18527
      // 16d: ldc2_w 2041014326778847207
      // 170: lload 1
      // 171: lxor
      // 172: invokedynamic m (IJ)Ljava/lang/String; bsm=a/Fv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: swap
      // 178: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 17d: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 182: pop
      // 183: aload 5
      // 185: ifnonnull 0cd
      // 188: aload 0
      // 189: getfield a/Fv.S Ljava/util/List;
      // 18c: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/Fv.lambda$apply$1 (La/EH;)Z, (La/EH;)Z ]
      // 191: invokeinterface java/util/List.removeIf (Ljava/util/function/Predicate;)Z 2
      // 196: pop
      // 197: aload 0
      // 198: getfield a/Fv.S Ljava/util/List;
      // 19b: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 1a0: astore 10
      // 1a2: aload 10
      // 1a4: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1a9: ifeq 24b
      // 1ac: aload 10
      // 1ae: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1b3: checkcast a/EH
      // 1b6: astore 11
      // 1b8: aload 5
      // 1ba: aload 7
      // 1bc: aload 11
      // 1be: invokevirtual a/EH.bl ()Ljava/lang/String;
      // 1c1: invokevirtual a/yw.W (Ljava/lang/String;)La/gM;
      // 1c4: astore 12
      // 1c6: ifnull 21c
      // 1c9: aload 12
      // 1cb: ifnonnull 20c
      // 1ce: goto 1db
      // 1d1: ldc2_w 2456587689023929797
      // 1d4: lload 1
      // 1d5: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: athrow
      // 1db: aload 8
      // 1dd: aload 11
      // 1df: invokevirtual a/EH.bl ()Ljava/lang/String;
      // 1e2: sipush 22493
      // 1e5: ldc2_w 5396083877941198951
      // 1e8: lload 1
      // 1e9: lxor
      // 1ea: invokedynamic m (IJ)Ljava/lang/String; bsm=a/Fv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 1f4: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1f9: pop
      // 1fa: aload 5
      // 1fc: ifnonnull 1a2
      // 1ff: goto 20c
      // 202: ldc2_w 2456587689023929797
      // 205: lload 1
      // 206: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: athrow
      // 20c: aload 11
      // 20e: invokevirtual a/EH.sK ()Ljava/lang/Object;
      // 211: checkcast a/N3
      // 214: aload 12
      // 216: invokevirtual a/N3.w (La/gM;)V
      // 219: iinc 9 1
      // 21c: goto 246
      // 21f: astore 13
      // 221: aload 8
      // 223: aload 11
      // 225: invokevirtual a/EH.bl ()Ljava/lang/String;
      // 228: aload 13
      // 22a: invokevirtual java/lang/RuntimeException.getMessage ()Ljava/lang/String;
      // 22d: sipush 18527
      // 230: ldc2_w 2041014326778847207
      // 233: lload 1
      // 234: lxor
      // 235: invokedynamic m (IJ)Ljava/lang/String; bsm=a/Fv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23a: swap
      // 23b: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 240: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 245: pop
      // 246: aload 5
      // 248: ifnonnull 1a2
      // 24b: aload 0
      // 24c: getfield a/Fv.H La/CPP;
      // 24f: astore 10
      // 251: aload 10
      // 253: aload 5
      // 255: ifnull 26a
      // 258: ifnull 276
      // 25b: goto 268
      // 25e: ldc2_w 2456587689023929797
      // 261: lload 1
      // 262: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 267: athrow
      // 268: aload 10
      // 26a: iload 9
      // 26c: aload 8
      // 26e: invokestatic java/util/List.copyOf (Ljava/util/Collection;)Ljava/util/List;
      // 271: invokeinterface a/CPP.o (ILjava/util/List;)V 3
      // 276: return
      // try (113 -> 133): 134 java/lang/RuntimeException
      // try (106 -> 115): 116 java/lang/RuntimeException
      // try (105 -> 108): 109 java/lang/RuntimeException
      // try (57 -> 61): 62 java/lang/RuntimeException
      // try (42 -> 46): 47 java/lang/RuntimeException
      // try (31 -> 35): 36 java/lang/RuntimeException
      // try (138 -> 144): 145 java/lang/RuntimeException
      // try (185 -> 205): 206 java/lang/RuntimeException
      // try (184 -> 187): 188 java/lang/RuntimeException
      // try (210 -> 216): 217 java/lang/RuntimeException
      // try (237 -> 241): 242 java/lang/RuntimeException
   }

   private yw v(Object[] param1) {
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
      // 00b: pop
      // 00c: getstatic a/Fv.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: ldc2_w -427517092521960476
      // 015: lload 2
      // 016: invokedynamic X (JJ)[Ljava/lang/String; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b: astore 4
      // 01d: aload 0
      // 01e: aload 4
      // 020: ifnull 06e
      // 023: getfield a/Fv.p La/yw;
      // 026: ifnonnull 06d
      // 029: goto 036
      // 02c: ldc2_w -427100576147331648
      // 02f: lload 2
      // 030: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: athrow
      // 036: aload 0
      // 037: aload 4
      // 039: ifnull 06e
      // 03c: goto 049
      // 03f: ldc2_w -427100576147331648
      // 042: lload 2
      // 043: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: athrow
      // 049: getfield a/Fv.m Z
      // 04c: ifeq 06d
      // 04f: goto 05c
      // 052: ldc2_w -427100576147331648
      // 055: lload 2
      // 056: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: athrow
      // 05c: aload 0
      // 05d: invokevirtual a/Fv.L ()V
      // 060: goto 06d
      // 063: ldc2_w -427100576147331648
      // 066: lload 2
      // 067: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: athrow
      // 06d: aload 0
      // 06e: getfield a/Fv.p La/yw;
      // 071: astore 5
      // 073: aload 5
      // 075: aload 4
      // 077: ifnull 104
      // 07a: ifnonnull 102
      // 07d: goto 08a
      // 080: ldc2_w -427100576147331648
      // 083: lload 2
      // 084: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: athrow
      // 08a: aload 0
      // 08b: aload 4
      // 08d: ifnull 0c4
      // 090: goto 09d
      // 093: ldc2_w -427100576147331648
      // 096: lload 2
      // 097: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: athrow
      // 09d: getfield a/Fv.m Z
      // 0a0: ifeq 0c3
      // 0a3: goto 0b0
      // 0a6: ldc2_w -427100576147331648
      // 0a9: lload 2
      // 0aa: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: athrow
      // 0b0: new java/lang/IllegalStateException
      // 0b3: dup
      // 0b4: aconst_null
      // 0b5: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 0b8: athrow
      // 0b9: ldc2_w -427100576147331648
      // 0bc: lload 2
      // 0bd: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: athrow
      // 0c3: aload 0
      // 0c4: getfield a/Fv.s La/yw;
      // 0c7: astore 6
      // 0c9: aload 6
      // 0cb: aload 4
      // 0cd: ifnull 0f5
      // 0d0: ifnonnull 0f8
      // 0d3: goto 0e0
      // 0d6: ldc2_w -427100576147331648
      // 0d9: lload 2
      // 0da: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: athrow
      // 0e0: aload 0
      // 0e1: bipush 0
      // 0e2: anewarray 4
      // 0e5: invokevirtual a/Fv.x ([Ljava/lang/Object;)La/yw;
      // 0e8: goto 0f5
      // 0eb: ldc2_w -427100576147331648
      // 0ee: lload 2
      // 0ef: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: athrow
      // 0f5: goto 0fa
      // 0f8: aload 6
      // 0fa: astore 5
      // 0fc: aload 0
      // 0fd: aload 5
      // 0ff: putfield a/Fv.p La/yw;
      // 102: aload 5
      // 104: areturn
      // try (16 -> 21): 22 java/lang/IllegalStateException
      // try (19 -> 29): 30 java/lang/IllegalStateException
      // try (26 -> 36): 37 java/lang/IllegalStateException
      // try (34 -> 43): 44 java/lang/IllegalStateException
      // try (51 -> 55): 56 java/lang/IllegalStateException
      // try (54 -> 63): 64 java/lang/IllegalStateException
      // try (60 -> 70): 71 java/lang/IllegalStateException
      // try (68 -> 80): 80 java/lang/IllegalStateException
      // try (87 -> 91): 92 java/lang/IllegalStateException
      // try (90 -> 100): 101 java/lang/IllegalStateException
   }

   private yw x(Object[] var1) {
      long var2 = this.U.n();
      yw var4 = this.U.d(this.x);
      this.q = var2;
      return var4;
   }

   private void Z(Object[] param1) {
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
      // 00b: pop
      // 00c: getstatic a/Fv.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 103802751788444
      // 017: lxor
      // 018: lstore 4
      // 01a: pop2
      // 01b: ldc2_w 2603963165818799574
      // 01e: lload 2
      // 01f: invokedynamic X (JJ)[Ljava/lang/String; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: astore 6
      // 026: aload 0
      // 027: aload 6
      // 029: ifnull 04d
      // 02c: getfield a/Fv.m Z
      // 02f: ifne 0f5
      // 032: goto 03f
      // 035: ldc2_w 2603264762168572914
      // 038: lload 2
      // 039: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: athrow
      // 03f: aload 0
      // 040: goto 04d
      // 043: ldc2_w 2603264762168572914
      // 046: lload 2
      // 047: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: athrow
      // 04d: aload 6
      // 04f: ifnull 073
      // 052: getfield a/Fv.p La/yw;
      // 055: ifnull 0f5
      // 058: goto 065
      // 05b: ldc2_w 2603264762168572914
      // 05e: lload 2
      // 05f: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: athrow
      // 065: aload 0
      // 066: goto 073
      // 069: ldc2_w 2603264762168572914
      // 06c: lload 2
      // 06d: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: athrow
      // 073: getfield a/Fv.X Z
      // 076: lload 2
      // 077: ldc2_w -8516737793105688771
      // 07a: lcmp
      // 07b: iflt 0c2
      // 07e: aload 6
      // 080: ifnull 0c2
      // 083: ifne 0f5
      // 086: goto 093
      // 089: ldc2_w 2603264762168572914
      // 08c: lload 2
      // 08d: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: athrow
      // 093: invokestatic java/lang/System.nanoTime ()J
      // 096: lload 2
      // 097: ldc2_w -1525679311140043538
      // 09a: lcmp
      // 09b: iflt 0ed
      // 09e: aload 6
      // 0a0: ifnull 0ed
      // 0a3: goto 0b0
      // 0a6: ldc2_w 2603264762168572914
      // 0a9: lload 2
      // 0aa: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: athrow
      // 0b0: aload 0
      // 0b1: getfield a/Fv.Y J
      // 0b4: lcmp
      // 0b5: goto 0c2
      // 0b8: ldc2_w 2603264762168572914
      // 0bb: lload 2
      // 0bc: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: athrow
      // 0c2: iflt 0f5
      // 0c5: aload 0
      // 0c6: aload 6
      // 0c8: ifnull 101
      // 0cb: goto 0d8
      // 0ce: ldc2_w 2603264762168572914
      // 0d1: lload 2
      // 0d2: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: athrow
      // 0d8: getfield a/Fv.U La/wW;
      // 0db: invokeinterface a/wW.n ()J 1
      // 0e0: goto 0ed
      // 0e3: ldc2_w 2603264762168572914
      // 0e6: lload 2
      // 0e7: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: athrow
      // 0ed: aload 0
      // 0ee: getfield a/Fv.q J
      // 0f1: lcmp
      // 0f2: ifne 100
      // 0f5: return
      // 0f6: ldc2_w 2603264762168572914
      // 0f9: lload 2
      // 0fa: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Fv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: athrow
      // 100: aload 0
      // 101: sipush 22132
      // 104: ldc2_w 481963855943156752
      // 107: lload 2
      // 108: lxor
      // 109: invokedynamic h (IJ)I bsm=a/Fv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: putfield a/Fv.X Z
      // 111: invokestatic java/lang/Thread.ofPlatform ()Ljava/lang/Thread$Builder$OfPlatform;
      // 114: invokeinterface java/lang/Thread$Builder$OfPlatform.daemon ()Ljava/lang/Thread$Builder$OfPlatform; 1
      // 119: aload 0
      // 11a: lload 4
      // 11c: invokedynamic run (La/Fv;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/Fv.lambda$renew$0 (J)V, ()V ]
      // 121: invokeinterface java/lang/Thread$Builder$OfPlatform.start (Ljava/lang/Runnable;)Ljava/lang/Thread; 2
      // 126: pop
      // 127: return
      // try (22 -> 27): 28 java/lang/IllegalStateException
      // try (25 -> 33): 34 java/lang/IllegalStateException
      // try (38 -> 42): 43 java/lang/IllegalStateException
      // try (40 -> 48): 49 java/lang/IllegalStateException
      // try (53 -> 61): 62 java/lang/IllegalStateException
      // try (60 -> 73): 74 java/lang/IllegalStateException
      // try (66 -> 81): 82 java/lang/IllegalStateException
      // try (86 -> 90): 91 java/lang/IllegalStateException
      // try (87 -> 97): 98 java/lang/IllegalStateException
      // try (102 -> 107): 107 java/lang/IllegalStateException
   }

   public static void V(String[] var0) {
      P = var0;
   }

   public static String[] P() {
      return P;
   }

   static {
      long var25 = a ^ 124204213568058L;
      a();
      String[] var10000 = new String[3];
      c<"X">(var10000, 8704987354874346273L, var25);
      Cipher var16;
      Cipher var28 = var16 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var17 = 1; var17 < 8; var17++) {
         var10003[var17] = (byte)(var25 << var17 * 8 >>> 56);
      }

      var28.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var23 = new String[3];
      int var21 = 0;
      String var20 = "-/ñ\u008a\u0080ÆÖ«<ÿø\u0085}\u0010õE\u00988\r\u0089ôc\u0095NþKOµ\u001f7^õ_D\u009a'3\u008d·ï/ª©ðÄW\u0084¼®ÐX\u0000È\u008fM |\u008bf\u009fLO6N\u0017ÿ\u0099¢\u0094\u0086¹\u0010\u0002À`CF ª$äù0\u0095Â-\u000fô\u0084´öI&\u0096\nÙ\u0098¼ûõêäj\u0082>(\u0015X)\u0005ù\np1[\u008b¡\u009bó8?Õço\u0002\u0080ìó.\u000fçµjë'þ\u0002í\u0002l\u0011A\f\u001eäÂ¯$z4ëü\u001aOØ\u001cãò¿Ì|ÐdÕ\u0005\u007fo\u001bëHØBh;Ã\u001fPÈ+;:¸¥\u001f}\u0000\u009d\b¥\u0097Äø\u008fbÐ\u008c\u0001\u008e\u008a;ÐVÕ\u0015u\u001aü\fÞ\u001e>\u000e\u0080\u0086×\u000bL\u0086\u0010ZáÅ\u0002 q\n\u0092eµÈ0OßSMG\r\u0004XâdE";
      int var22 = "-/ñ\u008a\u0080ÆÖ«<ÿø\u0085}\u0010õE\u00988\r\u0089ôc\u0095NþKOµ\u001f7^õ_D\u009a'3\u008d·ï/ª©ðÄW\u0084¼®ÐX\u0000È\u008fM |\u008bf\u009fLO6N\u0017ÿ\u0099¢\u0094\u0086¹\u0010\u0002À`CF ª$äù0\u0095Â-\u000fô\u0084´öI&\u0096\nÙ\u0098¼ûõêäj\u0082>(\u0015X)\u0005ù\np1[\u008b¡\u009bó8?Õço\u0002\u0080ìó.\u000fçµjë'þ\u0002í\u0002l\u0011A\f\u001eäÂ¯$z4ëü\u001aOØ\u001cãò¿Ì|ÐdÕ\u0005\u007fo\u001bëHØBh;Ã\u001fPÈ+;:¸¥\u001f}\u0000\u009d\b¥\u0097Äø\u008fbÐ\u008c\u0001\u008e\u008a;ÐVÕ\u0015u\u001aü\fÞ\u001e>\u000e\u0080\u0086×\u000bL\u0086\u0010ZáÅ\u0002 q\n\u0092eµÈ0OßSMG\r\u0004XâdE"
         .length();
      char var19 = 16;
      int var18 = -1;

      while (true) {
         byte[] var24 = var16.doFinal(var20.substring(++var18, var18 + var19).getBytes("ISO-8859-1"));
         String var35 = a(var24).intern();
         int var10001 = -1;
         var23[var21++] = var35;
         if ((var18 += var19) >= var22) {
            b = var23;
            c = new ConcurrentHashMap();
            g = new HashMap(13);
            Cipher var5;
            Cipher var29 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var6 = 1; var6 < 8; var6++) {
               var10003[var6] = (byte)(var25 << var6 * 8 >>> 56);
            }

            var29.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var11 = new long[2];
            int var8 = 0;
            String var9 = "-\u001e?%\u0095`\u0081°æÜ÷3u\u0090\u0098z";
            int var10 = "-\u001e?%\u0095`\u0081°æÜ÷3u\u0090\u0098z".length();
            byte var7 = 0;

            do {
               var10001 = var7;
               var7 += 8;
               byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
               var10001 = var8++;
               long var13 = (var12[0] & 255L) << 56
                  | (var12[1] & 255L) << 48
                  | (var12[2] & 255L) << 40
                  | (var12[3] & 255L) << 32
                  | (var12[4] & 255L) << 24
                  | (var12[5] & 255L) << 16
                  | (var12[6] & 255L) << 8
                  | var12[7] & 255L;
               byte[] var15 = var5.doFinal(
                  new byte[]{
                     (byte)(var13 >>> 56),
                     (byte)(var13 >>> 48),
                     (byte)(var13 >>> 40),
                     (byte)(var13 >>> 32),
                     (byte)(var13 >>> 24),
                     (byte)(var13 >>> 16),
                     (byte)(var13 >>> 8),
                     (byte)var13
                  }
               );
               long var10004 = (var15[0] & 255L) << 56
                  | (var15[1] & 255L) << 48
                  | (var15[2] & 255L) << 40
                  | (var15[3] & 255L) << 32
                  | (var15[4] & 255L) << 24
                  | (var15[5] & 255L) << 16
                  | (var15[6] & 255L) << 8
                  | var15[7] & 255L;
               byte var41 = -1;
               var11[var10001] = var10004;
            } while (var7 < var10);

            e = var11;
            f = new ConcurrentHashMap();
            Cipher var0;
            Cipher var30 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var25 << var1 * 8 >>> 56);
            }

            var30.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long var2 = 4134087076061095341L;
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
            long var39 = (var4[0] & 255L) << 56
               | (var4[1] & 255L) << 48
               | (var4[2] & 255L) << 40
               | (var4[3] & 255L) << 32
               | (var4[4] & 255L) << 24
               | (var4[5] & 255L) << 16
               | (var4[6] & 255L) << 8
               | var4[7] & 255L;
            byte var34 = -1;
            h = var39;
            return;
         }

         var19 = var20.charAt(var18);
      }
   }

   private static RuntimeException a(RuntimeException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 13742;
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
         throw new RuntimeException("a/Fv", var11);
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
         throw new RuntimeException("a/Fv" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 13892;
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
         throw new RuntimeException("a/Fv", var15);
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
         throw new RuntimeException("a/Fv" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      }

      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 23;
         case 1 -> 58;
         case 2 -> 14;
         case 3 -> 55;
         case 4 -> 38;
         case 5 -> 17;
         case 6 -> 9;
         case 7 -> 10;
         case 8 -> 40;
         case 9 -> 57;
         case 10 -> 51;
         case 11 -> 18;
         case 12 -> 0;
         case 13 -> 4;
         case 14 -> 26;
         case 15 -> 35;
         case 16 -> 11;
         case 17 -> 1;
         case 18 -> 43;
         case 19 -> 3;
         case 20 -> 44;
         case 21 -> 62;
         case 22 -> 61;
         case 23 -> 16;
         case 24 -> 30;
         case 25 -> 36;
         case 26 -> 39;
         case 27 -> 13;
         case 28 -> 53;
         case 29 -> 49;
         case 30 -> 29;
         case 31 -> 45;
         case 32 -> 22;
         case 33 -> 42;
         case 34 -> 52;
         case 35 -> 20;
         case 36 -> 54;
         case 37 -> 7;
         case 38 -> 48;
         case 39 -> 19;
         case 40 -> 41;
         case 41 -> 15;
         case 42 -> 24;
         case 43 -> 8;
         case 44 -> 34;
         case 45 -> 25;
         case 46 -> 60;
         case 47 -> 6;
         case 48 -> 63;
         case 49 -> 59;
         case 50 -> 12;
         case 51 -> 31;
         case 52 -> 37;
         case 53 -> 47;
         case 54 -> 56;
         case 55 -> 33;
         case 56 -> 32;
         case 57 -> 2;
         case 58 -> 5;
         case 59 -> 27;
         case 60 -> 28;
         case 61 -> 46;
         case 62 -> 21;
         default -> 50;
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
      i[0] = "?\u0005=\u001f";
      i[1] = "0\"_~ CE\u0002Tq1\f8\u001aGv8EP";
      i[2] = void.class;
      j[2] = "java/lang/Void";
      i[3] = "\u0016M\u0001T'S\u001dB\u0010\u001b[J\u0012X\u001eXlz\u0004O\u0012E}V\u0013B";
      i[4] = "zh\u0016\\";
      i[5] = "\u00105\u001fQOje\u0015\u0014^^%\u0018\r\u0007YWlp";
      i[6] = "\u001fdLU,+\u0014k]\u001aM%\u001f`Y@";
      i[7] = "\u001a\b\u001c\u000f\u00034\u0012\u0006\u000fd[FM\bC\u001c\u000b,\u0010\u0012D\u00012|\u001d_\u0006]X!\u0007X\u001bd";
      i[8] = "86YJI,08J!&^n'BG\u0013g-`^\u001axg*>D\u0011B7'1[!";
      i[9] = "'\u001d\u001dWN[d\u001cCP>'\u001dV\tKX\t$\u0015NW\u0005b";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4], false, Fv.class.getClassLoader());
            i[var4] = var5;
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
      Object var5 = i[var4];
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
            i[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  i[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(474889573041487L, 0L);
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
      Object var5 = i[var4];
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
            i[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(474889573041487L, 0L);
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
                  i[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(474889573041487L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 229 && var8 != 'R' && var8 != 242 && var8 != 'r') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'K') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'X') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 229) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'R') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 242) {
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
         throw new RuntimeException("a/Fv" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
