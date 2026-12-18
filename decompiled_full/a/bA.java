package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Function;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class bA extends A7<Set<jW>, bA> {
   private static final String w = "#";
   private static final String R;
   private static final String C;
   private sw d;
   private int V;
   private boolean B;
   private List<CNc> J;
   private final Lp<jW> n;
   private static int P;
   private static final long a = odd.zD(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap e;
   private static final Map i = new HashMap(13);
   private static final long[] j;
   private static final ConcurrentMap k;
   private static final Map o;
   private static final Object[] p = new Object[12];
   private static final String[] q = new String[12];

   public bA(N9 var1) {
      long var2 = a ^ 69648022102892L;
      super(var1, Set.of());
      this.d = sw.M;
      this.V = c<"o">(31070, 4776363468588518225L ^ var2);
      this.B = (boolean)c<"o">(9914, 241479409663366326L ^ var2);
      this.n = new Lp<>(var1x -> this.y(var1x));
   }

   public bA(xr var1, N9 var2) {
      long var3 = a ^ 109769231116876L;
      super(var1, var2, Set.of());
      this.d = sw.M;
      this.V = c<"o">(31070, 4776438804116783729L ^ var3);
      this.B = (boolean)c<"o">(9914, 241422740028169622L ^ var3);
      this.n = new Lp<>(var1x -> this.y(var1x));
   }

   public bA K(jW... var1) {
      return this.d(new LinkedHashSet<>(Arrays.asList(var1)));
   }

   public bA J(Set<jW> var1, jW... var2) {
      LinkedHashSet var3 = new LinkedHashSet(var1);
      Collections.addAll(var3, var2);
      return this.d(var3);
   }

   public Set<jW> a() {
      return this.d.R();
   }

   public bA d(Set<jW> var1) {
      long var2 = a ^ 63547841321339L;
      long var4 = var2 ^ 99216572595755L;
      this.d = new sw(var1);
      this.n.O(this.d::m);
      this.A(this.f());
      this.C(new Object[]{var4});
      return this;
   }

   public bA L(jW... var1) {
      this.J = null;
      return this.A(new LinkedHashSet<>(Arrays.asList(var1)));
   }

   @SafeVarargs
   public final bA x(CNc... param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bA.a J
      // 03: ldc2_w 97995032920948
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 64697058599972
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w 8183256703318267847
      // 14: lload 2
      // 15: invokedynamic x (JJ)I bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: istore 6
      // 1c: aload 0
      // 1d: aload 1
      // 1e: iload 6
      // 20: ifne 43
      // 23: arraylength
      // 24: ifne 42
      // 27: goto 34
      // 2a: ldc2_w 8183148359047247967
      // 2d: lload 2
      // 2e: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: athrow
      // 34: aconst_null
      // 35: goto 46
      // 38: ldc2_w 8183148359047247967
      // 3b: lload 2
      // 3c: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: aload 1
      // 43: invokestatic java/util/List.of ([Ljava/lang/Object;)Ljava/util/List;
      // 46: putfield a/bA.J Ljava/util/List;
      // 49: aload 0
      // 4a: invokestatic java/util/Set.of ()Ljava/util/Set;
      // 4d: invokevirtual a/bA.A (Ljava/lang/Object;)La/A7;
      // 50: pop
      // 51: aload 0
      // 52: lload 4
      // 54: bipush 1
      // 55: anewarray 182
      // 58: dup_x2
      // 59: dup_x2
      // 5a: pop
      // 5b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5e: bipush 0
      // 5f: swap
      // 60: aastore
      // 61: invokevirtual a/bA.C ([Ljava/lang/Object;)V
      // 64: aload 0
      // 65: areturn
      // try (14 -> 20): 21 a/Pl
      // try (18 -> 27): 27 a/Pl
   }

   public Set<jW> R() {
      long var1 = a ^ 108821334576984L;
      long var3 = var1 ^ 1167072389128L;
      this.C(new Object[]{var3});
      return this.f();
   }

   public bA R() {
      this.J = null;
      return this.A(this.d.R());
   }

   public bA w(int var1) {
      long var2 = a ^ 136719397437644L;
      int var4 = f<"x">(-5608984961636871041L, var2);

      bA var10000;
      int var10001;
      label22: {
         label21: {
            try {
               var10000 = this;
               var10001 = var1;
               if (var4 != 0) {
                  break label22;
               }

               if (var1 <= 0) {
                  break label21;
               }
            } catch (Pl var5) {
               throw f<"x">(var5, -5609154807690806297L, var2);
            }

            var10001 = var1;
            break label22;
         }

         var10001 = c<"o">(31070, 4776434937825634545L ^ var2);
      }

      var10000.V = var10001;
      return this.A(this.f());
   }

   public bA E(boolean var1) {
      this.B = var1;
      return this.A(this.f());
   }

   public bA i() {
      long var1 = a ^ 135999119769721L;
      this.V = c<"o">(9914, 241414092633077667L ^ var1);
      this.B = (boolean)c<"o">(3522, 5127660084925488346L ^ var1);
      return this.A(this.f());
   }

   public bA Q(Function<jW, List<AY>> var1) {
      this.n.A(var1);
      return this;
   }

   public boolean g(jW param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bA.a J
      // 03: ldc2_w 64473315036790
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -4858637300534060347
      // 0b: lload 2
      // 0c: invokedynamic x (JJ)I bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 0
      // 14: iload 4
      // 16: ifne 3e
      // 19: getfield a/bA.d La/sw;
      // 1c: aload 1
      // 1d: invokevirtual a/sw.B (La/jW;)La/jW;
      // 20: ifnull 5d
      // 23: goto 30
      // 26: ldc2_w -4858819325974399651
      // 29: lload 2
      // 2a: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: aload 0
      // 31: goto 3e
      // 34: ldc2_w -4858819325974399651
      // 37: lload 2
      // 38: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: getfield a/bA.n La/Lp;
      // 41: invokevirtual a/Lp.O ()Z
      // 44: iload 4
      // 46: ifne 5a
      // 49: ifeq 5d
      // 4c: goto 59
      // 4f: ldc2_w -4858819325974399651
      // 52: lload 2
      // 53: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: bipush 1
      // 5a: goto 5e
      // 5d: bipush 0
      // 5e: ireturn
      // try (8 -> 15): 16 a/Pl
      // try (11 -> 21): 22 a/Pl
      // try (26 -> 31): 32 a/Pl
   }

   public List<AY> R(jW param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bA.a J
      // 03: ldc2_w 55212122658146
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -6375215214068284975
      // 0b: lload 2
      // 0c: invokedynamic x (JJ)I bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/bA.d La/sw;
      // 15: aload 1
      // 16: invokevirtual a/sw.B (La/jW;)La/jW;
      // 19: astore 5
      // 1b: istore 4
      // 1d: aload 5
      // 1f: ifnull 4b
      // 22: aload 0
      // 23: iload 4
      // 25: ifne 5c
      // 28: goto 35
      // 2b: ldc2_w -6375398307019018679
      // 2e: lload 2
      // 2f: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: getfield a/bA.n La/Lp;
      // 38: invokevirtual a/Lp.O ()Z
      // 3b: ifne 5b
      // 3e: goto 4b
      // 41: ldc2_w -6375398307019018679
      // 44: lload 2
      // 45: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: invokestatic java/util/List.of ()Ljava/util/List;
      // 4e: goto 64
      // 51: ldc2_w -6375398307019018679
      // 54: lload 2
      // 55: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: aload 0
      // 5c: getfield a/bA.n La/Lp;
      // 5f: aload 5
      // 61: invokevirtual a/Lp.C (Ljava/lang/Object;)Ljava/util/List;
      // 64: areturn
      // try (13 -> 18): 19 a/Pl
      // try (15 -> 26): 27 a/Pl
      // try (23 -> 33): 33 a/Pl
   }

   public List<AY> x() {
      return this.n.g();
   }

   @Override
   public List<AY> H() {
      return this.n.g();
   }

   @Override
   public List<Er> R() {
      return this.n.D(var0 -> a.cb.q(var0.K()));
   }

   public void Z(jW param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bA.a J
      // 03: ldc2_w 21565715184854
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 123602227190662
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: aload 0
      // 12: lload 4
      // 14: bipush 1
      // 15: anewarray 182
      // 18: dup_x2
      // 19: dup_x2
      // 1a: pop
      // 1b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e: bipush 0
      // 1f: swap
      // 20: aastore
      // 21: invokevirtual a/bA.C ([Ljava/lang/Object;)V
      // 24: ldc2_w 1023006308901800077
      // 27: lload 2
      // 28: invokedynamic x (JJ)I bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: aload 0
      // 2e: aconst_null
      // 2f: putfield a/bA.J Ljava/util/List;
      // 32: istore 6
      // 34: aload 0
      // 35: getfield a/bA.d La/sw;
      // 38: aload 1
      // 39: invokevirtual a/sw.B (La/jW;)La/jW;
      // 3c: astore 7
      // 3e: aload 7
      // 40: iload 6
      // 42: ifeq 66
      // 45: ifnull 73
      // 48: goto 55
      // 4b: ldc2_w 1022924795752122365
      // 4e: lload 2
      // 4f: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: aload 0
      // 56: invokevirtual a/bA.f ()Ljava/lang/Object;
      // 59: goto 66
      // 5c: ldc2_w 1022924795752122365
      // 5f: lload 2
      // 60: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: checkcast java/util/Set
      // 69: aload 7
      // 6b: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 70: ifeq 7e
      // 73: return
      // 74: ldc2_w 1022924795752122365
      // 77: lload 2
      // 78: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: athrow
      // 7e: new java/util/LinkedHashSet
      // 81: dup
      // 82: aload 0
      // 83: invokevirtual a/bA.f ()Ljava/lang/Object;
      // 86: checkcast java/util/Collection
      // 89: invokespecial java/util/LinkedHashSet.<init> (Ljava/util/Collection;)V
      // 8c: astore 8
      // 8e: aload 8
      // 90: aload 7
      // 92: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 97: pop
      // 98: aload 0
      // 99: aload 8
      // 9b: invokevirtual a/bA.A (Ljava/lang/Object;)La/A7;
      // 9e: pop
      // 9f: return
      // try (34 -> 38): 39 a/Pl
      // try (37 -> 45): 46 a/Pl
      // try (50 -> 55): 55 a/Pl
   }

   public void d(CNc param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bA.a J
      // 03: ldc2_w 34049249858490
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 137443238212842
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -6818868428161464567
      // 14: lload 2
      // 15: invokedynamic x (JJ)I bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: istore 6
      // 1c: new java/util/ArrayList
      // 1f: dup
      // 20: aload 0
      // 21: getfield a/bA.J Ljava/util/List;
      // 24: ifnonnull 37
      // 27: invokestatic java/util/List.of ()Ljava/util/List;
      // 2a: goto 3b
      // 2d: ldc2_w -6818971261930755951
      // 30: lload 2
      // 31: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: aload 0
      // 38: getfield a/bA.J Ljava/util/List;
      // 3b: invokespecial java/util/ArrayList.<init> (Ljava/util/Collection;)V
      // 3e: astore 7
      // 40: iload 6
      // 42: ifne 8f
      // 45: aload 7
      // 47: aload 1
      // 48: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 4d: ifne 73
      // 50: goto 5d
      // 53: ldc2_w -6818971261930755951
      // 56: lload 2
      // 57: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: aload 7
      // 5f: aload 1
      // 60: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 65: pop
      // 66: goto 73
      // 69: ldc2_w -6818971261930755951
      // 6c: lload 2
      // 6d: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: athrow
      // 73: aload 0
      // 74: aload 7
      // 76: invokestatic java/util/List.copyOf (Ljava/util/Collection;)Ljava/util/List;
      // 79: putfield a/bA.J Ljava/util/List;
      // 7c: aload 0
      // 7d: lload 4
      // 7f: bipush 1
      // 80: anewarray 182
      // 83: dup_x2
      // 84: dup_x2
      // 85: pop
      // 86: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 89: bipush 0
      // 8a: swap
      // 8b: aastore
      // 8c: invokevirtual a/bA.C ([Ljava/lang/Object;)V
      // 8f: return
      // try (14 -> 21): 21 a/Pl
      // try (29 -> 35): 36 a/Pl
      // try (31 -> 44): 45 a/Pl
   }

   public void Y(jW param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bA.a J
      // 03: ldc2_w 88931792213414
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 56166393639670
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -6394493895400758787
      // 14: lload 2
      // 15: invokedynamic x (JJ)I bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: aload 0
      // 1b: lload 4
      // 1d: bipush 1
      // 1e: anewarray 182
      // 21: dup_x2
      // 22: dup_x2
      // 23: pop
      // 24: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 27: bipush 0
      // 28: swap
      // 29: aastore
      // 2a: invokevirtual a/bA.C ([Ljava/lang/Object;)V
      // 2d: istore 6
      // 2f: aload 0
      // 30: aconst_null
      // 31: putfield a/bA.J Ljava/util/List;
      // 34: aload 0
      // 35: getfield a/bA.d La/sw;
      // 38: aload 1
      // 39: invokevirtual a/sw.B (La/jW;)La/jW;
      // 3c: astore 7
      // 3e: aload 7
      // 40: iload 6
      // 42: ifeq 78
      // 45: ifnull c8
      // 48: goto 55
      // 4b: ldc2_w -6394429972406718835
      // 4e: lload 2
      // 4f: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: aload 0
      // 56: iload 6
      // 58: ifeq 93
      // 5b: goto 68
      // 5e: ldc2_w -6394429972406718835
      // 61: lload 2
      // 62: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: invokevirtual a/bA.f ()Ljava/lang/Object;
      // 6b: goto 78
      // 6e: ldc2_w -6394429972406718835
      // 71: lload 2
      // 72: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: checkcast java/util/Set
      // 7b: aload 7
      // 7d: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 82: ifeq c8
      // 85: aload 0
      // 86: goto 93
      // 89: ldc2_w -6394429972406718835
      // 8c: lload 2
      // 8d: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: athrow
      // 93: iload 6
      // 95: ifeq bc
      // 98: getfield a/bA.B Z
      // 9b: ifne d3
      // 9e: goto ab
      // a1: ldc2_w -6394429972406718835
      // a4: lload 2
      // a5: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: athrow
      // ab: aload 0
      // ac: invokevirtual a/bA.f ()Ljava/lang/Object;
      // af: goto bc
      // b2: ldc2_w -6394429972406718835
      // b5: lload 2
      // b6: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb: athrow
      // bc: checkcast java/util/Set
      // bf: invokeinterface java/util/Set.size ()I 1
      // c4: bipush 1
      // c5: if_icmpne d3
      // c8: return
      // c9: ldc2_w -6394429972406718835
      // cc: lload 2
      // cd: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d2: athrow
      // d3: new java/util/LinkedHashSet
      // d6: dup
      // d7: aload 0
      // d8: invokevirtual a/bA.f ()Ljava/lang/Object;
      // db: checkcast java/util/Collection
      // de: invokespecial java/util/LinkedHashSet.<init> (Ljava/util/Collection;)V
      // e1: astore 8
      // e3: aload 8
      // e5: aload 7
      // e7: invokeinterface java/util/Set.remove (Ljava/lang/Object;)Z 2
      // ec: pop
      // ed: aload 0
      // ee: aload 8
      // f0: invokevirtual a/bA.A (Ljava/lang/Object;)La/A7;
      // f3: pop
      // f4: return
      // try (34 -> 38): 39 a/Pl
      // try (37 -> 46): 47 a/Pl
      // try (43 -> 52): 53 a/Pl
      // try (57 -> 62): 63 a/Pl
      // try (67 -> 71): 72 a/Pl
      // try (69 -> 78): 79 a/Pl
      // try (83 -> 88): 88 a/Pl
   }

   public boolean m(jW param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/bA.a J
      // 003: ldc2_w 71018913667730
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 38895946153410
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: ldc2_w -1696130984828293431
      // 014: lload 2
      // 015: invokedynamic x (JJ)I bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: aload 0
      // 01b: lload 4
      // 01d: bipush 1
      // 01e: anewarray 182
      // 021: dup_x2
      // 022: dup_x2
      // 023: pop
      // 024: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 027: bipush 0
      // 028: swap
      // 029: aastore
      // 02a: invokevirtual a/bA.C ([Ljava/lang/Object;)V
      // 02d: istore 6
      // 02f: aload 1
      // 030: iload 6
      // 032: ifeq 070
      // 035: ifnull 062
      // 038: goto 045
      // 03b: ldc2_w -1696032261806530119
      // 03e: lload 2
      // 03f: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: athrow
      // 045: aload 0
      // 046: invokevirtual a/bA.f ()Ljava/lang/Object;
      // 049: checkcast java/util/Set
      // 04c: aload 1
      // 04d: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 052: ifeq 083
      // 055: goto 062
      // 058: ldc2_w -1696032261806530119
      // 05b: lload 2
      // 05c: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: athrow
      // 062: aload 1
      // 063: goto 070
      // 066: ldc2_w -1696032261806530119
      // 069: lload 2
      // 06a: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: athrow
      // 070: ifnull 081
      // 073: bipush 1
      // 074: goto 082
      // 077: ldc2_w -1696032261806530119
      // 07a: lload 2
      // 07b: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: athrow
      // 081: bipush 0
      // 082: ireturn
      // 083: aload 1
      // 084: iload 6
      // 086: ifeq 0b3
      // 089: invokevirtual a/jW.Rt ()La/CN1;
      // 08c: ifnonnull 0a8
      // 08f: goto 09c
      // 092: ldc2_w -1696032261806530119
      // 095: lload 2
      // 096: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: athrow
      // 09c: bipush 0
      // 09d: ireturn
      // 09e: ldc2_w -1696032261806530119
      // 0a1: lload 2
      // 0a2: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: athrow
      // 0a8: aload 0
      // 0a9: getfield a/bA.d La/sw;
      // 0ac: aload 1
      // 0ad: invokevirtual a/jW.N ()Ljava/lang/String;
      // 0b0: invokevirtual a/sw.n (Ljava/lang/String;)La/jW;
      // 0b3: astore 7
      // 0b5: aload 7
      // 0b7: iload 6
      // 0b9: ifeq 0dd
      // 0bc: ifnull 100
      // 0bf: goto 0cc
      // 0c2: ldc2_w -1696032261806530119
      // 0c5: lload 2
      // 0c6: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: athrow
      // 0cc: aload 0
      // 0cd: invokevirtual a/bA.f ()Ljava/lang/Object;
      // 0d0: goto 0dd
      // 0d3: ldc2_w -1696032261806530119
      // 0d6: lload 2
      // 0d7: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: athrow
      // 0dd: checkcast java/util/Set
      // 0e0: aload 7
      // 0e2: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 0e7: iload 6
      // 0e9: ifeq 0fd
      // 0ec: ifeq 100
      // 0ef: goto 0fc
      // 0f2: ldc2_w -1696032261806530119
      // 0f5: lload 2
      // 0f6: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: athrow
      // 0fc: bipush 1
      // 0fd: goto 101
      // 100: bipush 0
      // 101: ireturn
      // try (26 -> 30): 31 a/Pl
      // try (29 -> 41): 42 a/Pl
      // try (35 -> 47): 48 a/Pl
      // try (52 -> 55): 55 a/Pl
      // try (61 -> 66): 67 a/Pl
      // try (64 -> 73): 73 a/Pl
      // try (83 -> 87): 88 a/Pl
      // try (86 -> 94): 95 a/Pl
      // try (99 -> 105): 106 a/Pl
   }

   public boolean N(Pg param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bA.a J
      // 03: ldc2_w 57901768330063
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 96061310364703
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -5067862512640393452
      // 14: lload 2
      // 15: invokedynamic x (JJ)I bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: aload 0
      // 1b: lload 4
      // 1d: bipush 1
      // 1e: anewarray 182
      // 21: dup_x2
      // 22: dup_x2
      // 23: pop
      // 24: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 27: bipush 0
      // 28: swap
      // 29: aastore
      // 2a: invokevirtual a/bA.C ([Ljava/lang/Object;)V
      // 2d: istore 6
      // 2f: aload 0
      // 30: invokevirtual a/bA.f ()Ljava/lang/Object;
      // 33: checkcast java/util/Set
      // 36: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 3b: astore 7
      // 3d: aload 7
      // 3f: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 44: ifeq 87
      // 47: aload 7
      // 49: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 4e: checkcast a/jW
      // 51: astore 8
      // 53: aload 8
      // 55: aload 1
      // 56: invokevirtual a/jW.x (La/Pg;)Z
      // 59: iload 6
      // 5b: ifeq 88
      // 5e: iload 6
      // 60: ifeq 81
      // 63: goto 70
      // 66: ldc2_w -5067939797345947548
      // 69: lload 2
      // 6a: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: ifeq 82
      // 73: goto 80
      // 76: ldc2_w -5067939797345947548
      // 79: lload 2
      // 7a: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: athrow
      // 80: bipush 1
      // 81: ireturn
      // 82: iload 6
      // 84: ifne 3d
      // 87: bipush 0
      // 88: ireturn
      // try (38 -> 45): 46 a/Pl
      // try (43 -> 51): 52 a/Pl
   }

   public boolean Q(CNH param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bA.a J
      // 03: ldc2_w 110597190667712
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 8113735461520
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -4673604078912472677
      // 14: lload 2
      // 15: invokedynamic x (JJ)I bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: aload 0
      // 1b: lload 4
      // 1d: bipush 1
      // 1e: anewarray 182
      // 21: dup_x2
      // 22: dup_x2
      // 23: pop
      // 24: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 27: bipush 0
      // 28: swap
      // 29: aastore
      // 2a: invokevirtual a/bA.C ([Ljava/lang/Object;)V
      // 2d: aload 0
      // 2e: getfield a/bA.d La/sw;
      // 31: aload 1
      // 32: invokevirtual a/sw.m (La/CNH;)La/jW;
      // 35: astore 7
      // 37: istore 6
      // 39: aload 7
      // 3b: iload 6
      // 3d: ifeq 61
      // 40: ifnull 84
      // 43: goto 50
      // 46: ldc2_w -4673505347401992469
      // 49: lload 2
      // 4a: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: aload 0
      // 51: invokevirtual a/bA.f ()Ljava/lang/Object;
      // 54: goto 61
      // 57: ldc2_w -4673505347401992469
      // 5a: lload 2
      // 5b: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: checkcast java/util/Set
      // 64: aload 7
      // 66: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 6b: iload 6
      // 6d: ifeq 81
      // 70: ifeq 84
      // 73: goto 80
      // 76: ldc2_w -4673505347401992469
      // 79: lload 2
      // 7a: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: athrow
      // 80: bipush 1
      // 81: goto 85
      // 84: bipush 0
      // 85: ireturn
      // try (31 -> 35): 36 a/Pl
      // try (34 -> 42): 43 a/Pl
      // try (47 -> 53): 54 a/Pl
   }

   public boolean M(CNM var1) {
      CNH var2 = ia.N().w().z(var1);

      try {
         if (var2 == LC.w) {
            return this.m(jW.C(var1));
         }
      } catch (Pl var3) {
         throw a(var3);
      }

      return this.Q(var2);
   }

   public boolean m(i9 var1) {
      return this.M(var1.O());
   }

   protected Set<jW> h(Set<jW> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/bA.a J
      // 003: ldc2_w 114595995781688
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -514525859306619293
      // 00b: lload 2
      // 00c: invokedynamic x (JJ)I bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: new java/util/LinkedHashSet
      // 014: dup
      // 015: invokespecial java/util/LinkedHashSet.<init> ()V
      // 018: astore 5
      // 01a: istore 4
      // 01c: aload 1
      // 01d: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 022: astore 6
      // 024: aload 6
      // 026: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 02b: ifeq 08c
      // 02e: aload 6
      // 030: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 035: checkcast a/jW
      // 038: astore 7
      // 03a: iload 4
      // 03c: ifeq 0c5
      // 03f: aload 7
      // 041: ifnonnull 05f
      // 044: goto 051
      // 047: ldc2_w -514444951658204909
      // 04a: lload 2
      // 04b: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: athrow
      // 051: aconst_null
      // 052: goto 06b
      // 055: ldc2_w -514444951658204909
      // 058: lload 2
      // 059: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: athrow
      // 05f: aload 0
      // 060: getfield a/bA.d La/sw;
      // 063: aload 7
      // 065: invokevirtual a/jW.N ()Ljava/lang/String;
      // 068: invokevirtual a/sw.n (Ljava/lang/String;)La/jW;
      // 06b: astore 8
      // 06d: aload 8
      // 06f: ifnull 087
      // 072: aload 5
      // 074: aload 8
      // 076: invokevirtual java/util/LinkedHashSet.add (Ljava/lang/Object;)Z
      // 079: pop
      // 07a: goto 087
      // 07d: ldc2_w -514444951658204909
      // 080: lload 2
      // 081: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: athrow
      // 087: iload 4
      // 089: ifne 024
      // 08c: aload 5
      // 08e: invokevirtual java/util/LinkedHashSet.size ()I
      // 091: aload 0
      // 092: getfield a/bA.V I
      // 095: if_icmple 0c5
      // 098: aload 5
      // 09a: invokevirtual java/util/LinkedHashSet.iterator ()Ljava/util/Iterator;
      // 09d: astore 6
      // 09f: iload 4
      // 0a1: aload 6
      // 0a3: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0a8: pop
      // 0a9: aload 6
      // 0ab: invokeinterface java/util/Iterator.remove ()V 1
      // 0b0: ifeq 128
      // 0b3: iload 4
      // 0b5: ifne 08c
      // 0b8: goto 0c5
      // 0bb: ldc2_w -514444951658204909
      // 0be: lload 2
      // 0bf: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: athrow
      // 0c5: aload 0
      // 0c6: getfield a/bA.B Z
      // 0c9: iload 4
      // 0cb: ifeq 13f
      // 0ce: ifne 128
      // 0d1: goto 0de
      // 0d4: ldc2_w -514444951658204909
      // 0d7: lload 2
      // 0d8: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: athrow
      // 0de: aload 5
      // 0e0: iload 4
      // 0e2: ifeq 12a
      // 0e5: goto 0f2
      // 0e8: ldc2_w -514444951658204909
      // 0eb: lload 2
      // 0ec: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: athrow
      // 0f2: invokevirtual java/util/LinkedHashSet.isEmpty ()Z
      // 0f5: ifeq 128
      // 0f8: goto 105
      // 0fb: ldc2_w -514444951658204909
      // 0fe: lload 2
      // 0ff: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: athrow
      // 105: aload 0
      // 106: getfield a/bA.d La/sw;
      // 109: invokevirtual a/sw.t ()La/jW;
      // 10c: astore 6
      // 10e: aload 6
      // 110: ifnull 128
      // 113: aload 5
      // 115: aload 6
      // 117: invokevirtual java/util/LinkedHashSet.add (Ljava/lang/Object;)Z
      // 11a: pop
      // 11b: goto 128
      // 11e: ldc2_w -514444951658204909
      // 121: lload 2
      // 122: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: athrow
      // 128: aload 5
      // 12a: iload 4
      // 12c: ifeq 154
      // 12f: invokevirtual java/util/LinkedHashSet.isEmpty ()Z
      // 132: goto 13f
      // 135: ldc2_w -514444951658204909
      // 138: lload 2
      // 139: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: athrow
      // 13f: ifeq 152
      // 142: invokestatic java/util/Set.of ()Ljava/util/Set;
      // 145: goto 157
      // 148: ldc2_w -514444951658204909
      // 14b: lload 2
      // 14c: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: athrow
      // 152: aload 5
      // 154: invokestatic java/util/Collections.unmodifiableSet (Ljava/util/Set;)Ljava/util/Set;
      // 157: ldc2_w -513441274706978424
      // 15a: lload 2
      // 15b: invokedynamic x (JJ)Z bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: ifne 17e
      // 163: iinc 4 1
      // 166: iload 4
      // 168: ldc2_w -514354243790678086
      // 16b: lload 2
      // 16c: invokedynamic x (IJJ)V bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: goto 17e
      // 174: ldc2_w -514444951658204909
      // 177: lload 2
      // 178: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: athrow
      // 17e: areturn
      // try (22 -> 26): 27 a/Pl
      // try (24 -> 33): 33 a/Pl
      // try (43 -> 49): 50 a/Pl
      // try (64 -> 73): 74 a/Pl
      // try (78 -> 83): 84 a/Pl
      // try (82 -> 91): 92 a/Pl
      // try (88 -> 98): 99 a/Pl
      // try (107 -> 113): 114 a/Pl
      // try (119 -> 122): 123 a/Pl
      // try (127 -> 130): 130 a/Pl
      // try (136 -> 145): 146 a/Pl
   }

   @Override
   protected CJQ j() {
      long var1 = a ^ 6905171249899L;
      long var3 = var1 ^ 83150707933821L;
      CJG var5 = this.o(new Object[]{var3});

      try {
         if (!this.n.O()) {
            return var5;
         }
      } catch (Pl var7) {
         throw f<"x">(var7, 8651200977865798080L, var1);
      }

      C0E var6 = new C0E();
      var6.w(b<"m">(1713, 3847428227663039137L ^ var1), var5);
      var6.w(b<"m">(937, 398734183289032634L ^ var1), this.n.K(this.d::m, jW::N));
      return var6;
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
      // 00: getstatic a/bA.a J
      // 03: ldc2_w 14983272012948
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 49752118513700
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -1265353037763508185
      // 14: lload 2
      // 15: invokedynamic x (JJ)I bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: istore 6
      // 1c: aload 1
      // 1d: iload 6
      // 1f: ifne 5a
      // 22: invokevirtual a/CJQ.p ()Z
      // 25: ifne 59
      // 28: goto 35
      // 2b: ldc2_w -1265451489716901953
      // 2e: lload 2
      // 2f: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: aload 0
      // 36: aload 1
      // 37: lload 4
      // 39: bipush 2
      // 3a: anewarray 182
      // 3d: dup_x2
      // 3e: dup_x2
      // 3f: pop
      // 40: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 43: bipush 1
      // 44: swap
      // 45: aastore
      // 46: dup_x1
      // 47: swap
      // 48: bipush 0
      // 49: swap
      // 4a: aastore
      // 4b: invokevirtual a/bA.K ([Ljava/lang/Object;)V
      // 4e: return
      // 4f: ldc2_w -1265451489716901953
      // 52: lload 2
      // 53: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: aload 1
      // 5a: invokevirtual a/CJQ.e ()La/C0E;
      // 5d: astore 7
      // 5f: iload 6
      // 61: ifne e4
      // 64: aload 7
      // 66: sipush 1713
      // 69: ldc2_w 3847415973513927902
      // 6c: lload 2
      // 6d: lxor
      // 6e: invokedynamic m (IJ)Ljava/lang/String; bsm=a/bA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: invokevirtual a/C0E.M (Ljava/lang/String;)Z
      // 76: ifeq bd
      // 79: goto 86
      // 7c: ldc2_w -1265451489716901953
      // 7f: lload 2
      // 80: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: athrow
      // 86: aload 0
      // 87: aload 7
      // 89: sipush 1713
      // 8c: ldc2_w 3847415973513927902
      // 8f: lload 2
      // 90: lxor
      // 91: invokedynamic m (IJ)Ljava/lang/String; bsm=a/bA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: invokevirtual a/C0E.k (Ljava/lang/String;)La/CJQ;
      // 99: lload 4
      // 9b: bipush 2
      // 9c: anewarray 182
      // 9f: dup_x2
      // a0: dup_x2
      // a1: pop
      // a2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a5: bipush 1
      // a6: swap
      // a7: aastore
      // a8: dup_x1
      // a9: swap
      // aa: bipush 0
      // ab: swap
      // ac: aastore
      // ad: invokevirtual a/bA.K ([Ljava/lang/Object;)V
      // b0: goto bd
      // b3: ldc2_w -1265451489716901953
      // b6: lload 2
      // b7: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc: athrow
      // bd: aload 0
      // be: getfield a/bA.n La/Lp;
      // c1: aload 7
      // c3: sipush 937
      // c6: ldc2_w 398741498082040261
      // c9: lload 2
      // ca: lxor
      // cb: invokedynamic m (IJ)Ljava/lang/String; bsm=a/bA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d0: invokevirtual a/C0E.k (Ljava/lang/String;)La/CJQ;
      // d3: aload 0
      // d4: getfield a/bA.d La/sw;
      // d7: dup
      // d8: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // db: pop
      // dc: invokedynamic apply (La/sw;)Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/sw.n (Ljava/lang/String;)La/jW;, (Ljava/lang/String;)La/jW; ]
      // e1: invokevirtual a/Lp.E (La/CJQ;Ljava/util/function/Function;)V
      // e4: return
      // try (14 -> 19): 20 a/Pl
      // try (17 -> 43): 43 a/Pl
      // try (50 -> 60): 61 a/Pl
      // try (52 -> 89): 90 a/Pl
   }

   private void K(Object[] param1) {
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
      // 004: checkcast a/CJQ
      // 007: astore 4
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: getstatic a/bA.a J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: lload 2
      // 01b: dup2
      // 01c: ldc2_w 119167265369889
      // 01f: lxor
      // 020: lstore 5
      // 022: dup2
      // 023: ldc2_w 33533662894342
      // 026: lxor
      // 027: lstore 7
      // 029: pop2
      // 02a: ldc2_w -3696860713464395251
      // 02d: lload 2
      // 02e: invokedynamic x (JJ)I bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: istore 9
      // 035: aload 4
      // 037: invokevirtual a/CJQ.G ()Z
      // 03a: ifne 048
      // 03d: return
      // 03e: ldc2_w -3696814573761444483
      // 041: lload 2
      // 042: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: athrow
      // 048: new java/util/ArrayList
      // 04b: dup
      // 04c: invokespecial java/util/ArrayList.<init> ()V
      // 04f: astore 10
      // 051: new java/util/LinkedHashSet
      // 054: dup
      // 055: invokespecial java/util/LinkedHashSet.<init> ()V
      // 058: astore 11
      // 05a: aload 4
      // 05c: invokevirtual a/CJQ.n ()La/CJG;
      // 05f: invokevirtual a/CJG.iterator ()Ljava/util/Iterator;
      // 062: astore 12
      // 064: aload 12
      // 066: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 06b: ifeq 132
      // 06e: aload 12
      // 070: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 075: checkcast a/CJQ
      // 078: astore 13
      // 07a: iload 9
      // 07c: ifeq 187
      // 07f: aload 13
      // 081: invokevirtual a/CJQ.s ()Ljava/lang/String;
      // 084: astore 14
      // 086: aload 14
      // 088: iload 9
      // 08a: ifeq 0b1
      // 08d: ldc "#"
      // 08f: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 092: ifeq 0fe
      // 095: goto 0a2
      // 098: ldc2_w -3696814573761444483
      // 09b: lload 2
      // 09c: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: athrow
      // 0a2: aload 14
      // 0a4: goto 0b1
      // 0a7: ldc2_w -3696814573761444483
      // 0aa: lload 2
      // 0ab: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: athrow
      // 0b1: lload 5
      // 0b3: dup2_x1
      // 0b4: pop2
      // 0b5: bipush 2
      // 0b6: anewarray 182
      // 0b9: dup_x1
      // 0ba: swap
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
      // 0c7: invokestatic a/bA.I ([Ljava/lang/Object;)La/CNc;
      // 0ca: astore 15
      // 0cc: iload 9
      // 0ce: lconst_1
      // 0cf: lload 2
      // 0d0: lcmp
      // 0d1: ifgt 0f5
      // 0d4: ifeq 0f3
      // 0d7: aload 15
      // 0d9: ifnull 064
      // 0dc: goto 0e9
      // 0df: ldc2_w -3696814573761444483
      // 0e2: lload 2
      // 0e3: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: athrow
      // 0e9: aload 10
      // 0eb: aload 15
      // 0ed: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0f2: pop
      // 0f3: iload 9
      // 0f5: lconst_1
      // 0f6: lload 2
      // 0f7: lcmp
      // 0f8: ifgt 06b
      // 0fb: ifne 064
      // 0fe: aload 0
      // 0ff: getfield a/bA.d La/sw;
      // 102: aload 14
      // 104: invokevirtual a/sw.n (Ljava/lang/String;)La/jW;
      // 107: astore 15
      // 109: ldc2_w 5386961387121752851
      // 10c: lload 2
      // 10d: lcmp
      // 10e: iflt 120
      // 111: aload 15
      // 113: ifnull 12d
      // 116: aload 11
      // 118: aload 15
      // 11a: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 11f: pop
      // 120: goto 12d
      // 123: ldc2_w -3696814573761444483
      // 126: lload 2
      // 127: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: athrow
      // 12d: iload 9
      // 12f: ifne 064
      // 132: ldc2_w -9152258148760780517
      // 135: lload 2
      // 136: lcmp
      // 137: ifge 187
      // 13a: aload 0
      // 13b: aload 10
      // 13d: iload 9
      // 13f: ifeq 167
      // 142: invokeinterface java/util/List.isEmpty ()Z 1
      // 147: ifeq 165
      // 14a: goto 157
      // 14d: ldc2_w -3696814573761444483
      // 150: lload 2
      // 151: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: athrow
      // 157: aconst_null
      // 158: goto 16a
      // 15b: ldc2_w -3696814573761444483
      // 15e: lload 2
      // 15f: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: athrow
      // 165: aload 10
      // 167: invokestatic java/util/List.copyOf (Ljava/util/Collection;)Ljava/util/List;
      // 16a: putfield a/bA.J Ljava/util/List;
      // 16d: aload 0
      // 16e: aload 11
      // 170: invokevirtual a/bA.A (Ljava/lang/Object;)La/A7;
      // 173: pop
      // 174: aload 0
      // 175: lload 7
      // 177: bipush 1
      // 178: anewarray 182
      // 17b: dup_x2
      // 17c: dup_x2
      // 17d: pop
      // 17e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 181: bipush 0
      // 182: swap
      // 183: aastore
      // 184: invokevirtual a/bA.C ([Ljava/lang/Object;)V
      // 187: return
      // try (31 -> 35): 35 a/Pl
      // try (63 -> 69): 70 a/Pl
      // try (66 -> 75): 76 a/Pl
      // try (99 -> 107): 108 a/Pl
      // try (131 -> 137): 138 a/Pl
      // try (144 -> 154): 155 a/Pl
      // try (152 -> 161): 161 a/Pl
   }

   private CJG o(Object[] param1) {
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
      // 00c: getstatic a/bA.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 126475512388896
      // 017: lxor
      // 018: lstore 4
      // 01a: pop2
      // 01b: ldc2_w 5229960430240247491
      // 01e: lload 2
      // 01f: invokedynamic x (JJ)I bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: aload 0
      // 025: lload 4
      // 027: bipush 1
      // 028: anewarray 182
      // 02b: dup_x2
      // 02c: dup_x2
      // 02d: pop
      // 02e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 031: bipush 0
      // 032: swap
      // 033: aastore
      // 034: invokevirtual a/bA.C ([Ljava/lang/Object;)V
      // 037: istore 6
      // 039: new a/CJG
      // 03c: dup
      // 03d: invokespecial a/CJG.<init> ()V
      // 040: astore 7
      // 042: aload 0
      // 043: iload 6
      // 045: ifne 0b5
      // 048: getfield a/bA.J Ljava/util/List;
      // 04b: ifnull 0b1
      // 04e: goto 05b
      // 051: ldc2_w 5229853186614608219
      // 054: lload 2
      // 055: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: athrow
      // 05b: aload 0
      // 05c: getfield a/bA.J Ljava/util/List;
      // 05f: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 064: astore 8
      // 066: aload 8
      // 068: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 06d: ifeq 0b1
      // 070: aload 8
      // 072: lload 2
      // 073: lconst_0
      // 074: lcmp
      // 075: iflt 0c1
      // 078: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 07d: checkcast a/CNc
      // 080: astore 9
      // 082: iload 6
      // 084: ifne 0bf
      // 087: aload 7
      // 089: aload 9
      // 08b: invokevirtual a/CNc.O ()La/D7;
      // 08e: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 091: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "#\u0001" ]
      // 096: invokevirtual a/CJG.R (Ljava/lang/String;)V
      // 099: iload 6
      // 09b: ifeq 066
      // 09e: lload 2
      // 09f: lconst_0
      // 0a0: lcmp
      // 0a1: ifle 082
      // 0a4: goto 0b1
      // 0a7: ldc2_w 5229853186614608219
      // 0aa: lload 2
      // 0ab: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: athrow
      // 0b1: aload 0
      // 0b2: invokevirtual a/bA.f ()Ljava/lang/Object;
      // 0b5: checkcast java/util/Set
      // 0b8: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 0bd: astore 8
      // 0bf: aload 8
      // 0c1: lconst_1
      // 0c2: lload 2
      // 0c3: lcmp
      // 0c4: ifge 0d6
      // 0c7: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0cc: ifeq 13e
      // 0cf: aload 8
      // 0d1: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0d6: checkcast a/jW
      // 0d9: astore 9
      // 0db: aload 9
      // 0dd: invokevirtual a/jW.c ()Ljava/lang/Object;
      // 0e0: astore 11
      // 0e2: aload 11
      // 0e4: iload 6
      // 0e6: ifne 10b
      // 0e9: instanceof java/lang/Integer
      // 0ec: ifeq 122
      // 0ef: goto 0fc
      // 0f2: ldc2_w 5229853186614608219
      // 0f5: lload 2
      // 0f6: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: athrow
      // 0fc: aload 11
      // 0fe: goto 10b
      // 101: ldc2_w 5229853186614608219
      // 104: lload 2
      // 105: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: athrow
      // 10b: checkcast java/lang/Integer
      // 10e: astore 10
      // 110: iload 6
      // 112: lconst_0
      // 113: lload 2
      // 114: lcmp
      // 115: ifge 13b
      // 118: aload 7
      // 11a: aload 10
      // 11c: invokevirtual a/CJG.L (Ljava/lang/Number;)V
      // 11f: ifeq 139
      // 122: aload 7
      // 124: aload 9
      // 126: invokevirtual a/jW.N ()Ljava/lang/String;
      // 129: invokevirtual a/CJG.R (Ljava/lang/String;)V
      // 12c: goto 139
      // 12f: ldc2_w 5229853186614608219
      // 132: lload 2
      // 133: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: athrow
      // 139: iload 6
      // 13b: ifeq 0bf
      // 13e: aload 7
      // 140: ldc2_w -2965682426296773878
      // 143: lload 2
      // 144: lcmp
      // 145: ifge 0d6
      // 148: areturn
      // try (38 -> 43): 44 a/Pl
      // try (63 -> 73): 78 a/Pl
      // try (101 -> 106): 107 a/Pl
      // try (104 -> 112): 113 a/Pl
      // try (119 -> 132): 133 a/Pl
   }

   private static CNc I(Object[] param0) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/bA.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 5869827778789619490
      // 15: lload 2
      // 16: invokedynamic x (JJ)I bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 0
      // 1c: bipush 1
      // 1d: aaload
      // 1e: checkcast java/lang/String
      // 21: ldc "#"
      // 23: invokevirtual java/lang/String.length ()I
      // 26: invokevirtual java/lang/String.substring (I)Ljava/lang/String;
      // 29: invokestatic a/D7.m (Ljava/lang/String;)La/D7;
      // 2c: astore 5
      // 2e: istore 4
      // 30: aload 5
      // 32: iload 4
      // 34: ifne 57
      // 37: ifnonnull 55
      // 3a: goto 47
      // 3d: ldc2_w 5869729412659009722
      // 40: lload 2
      // 41: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: aconst_null
      // 48: goto 5a
      // 4b: ldc2_w 5869729412659009722
      // 4e: lload 2
      // 4f: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: aload 5
      // 57: invokestatic a/CNc.X (La/D7;)La/CNc;
      // 5a: areturn
      // try (25 -> 29): 30 a/Pl
      // try (28 -> 36): 36 a/Pl
   }

   private void C(Object[] param1) {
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
      // 00c: getstatic a/bA.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: ldc2_w -6389865298238095099
      // 015: lload 2
      // 016: invokedynamic x (JJ)I bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b: istore 4
      // 01d: aload 0
      // 01e: getfield a/bA.J Ljava/util/List;
      // 021: ifnonnull 02f
      // 024: return
      // 025: ldc2_w -6390038515985011043
      // 028: lload 2
      // 029: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: athrow
      // 02f: new java/util/LinkedHashSet
      // 032: dup
      // 033: aload 0
      // 034: invokevirtual a/bA.f ()Ljava/lang/Object;
      // 037: checkcast java/util/Collection
      // 03a: invokespecial java/util/LinkedHashSet.<init> (Ljava/util/Collection;)V
      // 03d: astore 5
      // 03f: bipush 0
      // 040: istore 6
      // 042: aload 0
      // 043: getfield a/bA.d La/sw;
      // 046: invokevirtual a/sw.R ()Ljava/util/Set;
      // 049: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 04e: astore 7
      // 050: aload 7
      // 052: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 057: ifeq 121
      // 05a: aload 7
      // 05c: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 061: checkcast a/jW
      // 064: astore 8
      // 066: iload 4
      // 068: ifne 145
      // 06b: aload 8
      // 06d: invokevirtual a/jW.Ak ()La/CNM;
      // 070: ifnull 08b
      // 073: iload 4
      // 075: lconst_1
      // 076: lload 2
      // 077: lcmp
      // 078: ifge 057
      // 07b: ifeq 050
      // 07e: goto 08b
      // 081: ldc2_w -6390038515985011043
      // 084: lload 2
      // 085: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: athrow
      // 08b: aload 0
      // 08c: getfield a/bA.J Ljava/util/List;
      // 08f: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 094: astore 9
      // 096: aload 9
      // 098: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 09d: ifeq 11c
      // 0a0: aload 9
      // 0a2: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0a7: checkcast a/CNc
      // 0aa: astore 10
      // 0ac: lload 2
      // 0ad: lconst_0
      // 0ae: lcmp
      // 0af: ifle 0f9
      // 0b2: iload 4
      // 0b4: ifne 0f9
      // 0b7: invokestatic a/ia.N ()La/ia;
      // 0ba: invokeinterface a/ia.J ()La/vW; 1
      // 0bf: iload 4
      // 0c1: ifne 061
      // 0c4: lconst_1
      // 0c5: lload 2
      // 0c6: lcmp
      // 0c7: ifge 061
      // 0ca: goto 0d7
      // 0cd: ldc2_w -6390038515985011043
      // 0d0: lload 2
      // 0d1: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: athrow
      // 0d7: aload 8
      // 0d9: invokevirtual a/jW.oT ()La/CNH;
      // 0dc: aload 10
      // 0de: invokeinterface a/vW.y (La/CNH;La/CNc;)Z 3
      // 0e3: lload 2
      // 0e4: lconst_1
      // 0e5: lcmp
      // 0e6: iflt 106
      // 0e9: ifeq 104
      // 0ec: aload 5
      // 0ee: aload 8
      // 0f0: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 0f5: pop
      // 0f6: bipush 1
      // 0f7: istore 6
      // 0f9: iload 4
      // 0fb: lconst_1
      // 0fc: lload 2
      // 0fd: lcmp
      // 0fe: ifge 11e
      // 101: ifeq 11c
      // 104: iload 4
      // 106: ifeq 096
      // 109: lconst_1
      // 10a: lload 2
      // 10b: lcmp
      // 10c: ifge 0b2
      // 10f: goto 11c
      // 112: ldc2_w -6390038515985011043
      // 115: lload 2
      // 116: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: athrow
      // 11c: iload 4
      // 11e: ifeq 050
      // 121: lload 2
      // 122: ldc2_w -8443601393001777246
      // 125: lcmp
      // 126: iflt 145
      // 129: iload 6
      // 12b: ifne 139
      // 12e: return
      // 12f: ldc2_w -6390038515985011043
      // 132: lload 2
      // 133: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/bA.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: athrow
      // 139: aload 0
      // 13a: aconst_null
      // 13b: putfield a/bA.J Ljava/util/List;
      // 13e: aload 0
      // 13f: aload 5
      // 141: invokevirtual a/bA.A (Ljava/lang/Object;)La/A7;
      // 144: pop
      // 145: return
      // try (16 -> 20): 20 a/Pl
      // try (47 -> 56): 57 a/Pl
      // try (76 -> 82): 87 a/Pl
      // try (106 -> 114): 119 a/Pl
      // try (125 -> 132): 132 a/Pl
   }

   public static void k(int var0) {
      P = var0;
   }

   public static int v() {
      return P;
   }

   public static int V() {
      int var0 = v();
      return var0 == 0 ? 23 : 0;
   }

   static {
      long var20 = a ^ 46453428071346L;
      b();
      f<"x">(93, -2785784727113599440L, var20);
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[4];
      int var16 = 0;
      String var15 = "Ìuùm\u009d<}ËÔ~J\u001d2R\u0081\u008b\u0005à\r½í¦!»:6%¥\u0081¾\nÀ\u0010ïx«Ö0\u0098pAáXw`C&\u0080â";
      int var17 = "Ìuùm\u009d<}ËÔ~J\u001d2R\u0081\u008b\u0005à\r½í¦!»:6%¥\u0081¾\nÀ\u0010ïx«Ö0\u0098pAáXw`C&\u0080â".length();
      char var14 = ' ';
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var15.substring(++var23, var23 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = b(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var33;
                  if ((var23 += var14) >= var17) {
                     c = var18;
                     e = new ConcurrentHashMap();
                     R = b<"m">(25328, 6988472039041224635L ^ var20);
                     C = b<"m">(17019, 8792574130509508403L ^ var20);
                     o = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "\u001dÎ\u0013êF-8ØºÐÕ»O&ñæà\u0000\u001e<Gké\u007f";
                     int var5 = "\u001dÎ\u0013êF-8ØºÐÕ»O&ñæà\u0000\u001e<Gké\u007f".length();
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
                        byte var38 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     j = var6;
                     k = new ConcurrentHashMap();
                     return;
                  }

                  var14 = var15.charAt(var23);
                  break;
               default:
                  var18[var16++] = var33;
                  if ((var23 += var14) < var17) {
                     var14 = var15.charAt(var23);
                     continue label45;
                  }

                  var15 = "?z\u001aá¿¿\u009aþò\u0090¥ 8µHf«\u0018ñ\u009db~¤@\u0010\u0084<\u0080\u0093\b»q\u0096×\u0089Ý\u001d\u008fñÃd";
                  var17 = "?z\u001aá¿¿\u009aþò\u0090¥ 8µHf«\u0018ñ\u009db~¤@\u0010\u0084<\u0080\u0093\b»q\u0096×\u0089Ý\u001d\u008fñÃd".length();
                  var14 = 24;
                  var23 = -1;
            }

            var24 = var15.substring(++var23, var23 + var14);
            var10001 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 29725;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = e.get(var10);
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
         throw new RuntimeException("a/bA", var11);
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
      var10000 = e.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/bA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 25479;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = k.get(var14);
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
      Object[] var9 = (Object[])o.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            o.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/bA", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = k.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/bA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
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
         case 0 -> 33;
         case 1 -> 17;
         case 2 -> 28;
         case 3 -> 51;
         case 4 -> 9;
         case 5 -> 20;
         case 6 -> 52;
         case 7 -> 55;
         case 8 -> 43;
         case 9 -> 27;
         case 10 -> 30;
         case 11 -> 37;
         case 12 -> 25;
         case 13 -> 21;
         case 14 -> 42;
         case 15 -> 54;
         case 16 -> 12;
         case 17 -> 26;
         case 18 -> 44;
         case 19 -> 10;
         case 20 -> 22;
         case 21 -> 58;
         case 22 -> 29;
         case 23 -> 18;
         case 24 -> 4;
         case 25 -> 38;
         case 26 -> 41;
         case 27 -> 57;
         case 28 -> 49;
         case 29 -> 61;
         case 30 -> 48;
         case 31 -> 14;
         case 32 -> 31;
         case 33 -> 15;
         case 34 -> 1;
         case 35 -> 63;
         case 36 -> 23;
         case 37 -> 62;
         case 38 -> 35;
         case 39 -> 24;
         case 40 -> 45;
         case 41 -> 6;
         case 42 -> 0;
         case 43 -> 7;
         case 44 -> 40;
         case 45 -> 8;
         case 46 -> 5;
         case 47 -> 16;
         case 48 -> 56;
         case 49 -> 11;
         case 50 -> 59;
         case 51 -> 3;
         case 52 -> 46;
         case 53 -> 13;
         case 54 -> 39;
         case 55 -> 19;
         case 56 -> 36;
         case 57 -> 34;
         case 58 -> 32;
         case 59 -> 2;
         case 60 -> 53;
         case 61 -> 50;
         case 62 -> 60;
         default -> 47;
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

   private static void b() {
      p[0] = "\u0003d\t\b";
      p[1] = "o,;\u0007";
      p[2] = int.class;
      q[2] = "java/lang/Integer";
      p[3] = "pU\u0001Z";
      p[4] = boolean.class;
      q[4] = "java/lang/Boolean";
      p[5] = void.class;
      q[5] = "java/lang/Void";
      p[6] = "8\fIIzB3\u0003X\u0006\u001bL8\b\\\\";
      p[7] = "~_'FR9u\u0004mJ=\bDZ#VG?\"\u0004 G_A";
      p[8] = "6iY\u001b;p\"7\u0001'!\u000fg7\u001aU0w&h]\u0019_";
      p[9] = "}uD\u0018\u0001Pi+\u001c$\f//#\u0011\u0014\u0015\u0013\u007f-\u0004Ke\u0016&}OTYF(h\u0010$";
      p[10] = "\u001e_oc+:\n\u00017_,EO\u0001,- =\u000e^kaOyN\u00005?sy\u0010Y)_";
      p[11] = ">\u0019Dwxj*G\u001cKB\u0015oG\u00079sm.\u0018@u\u001c";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = p[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(q[var4], false, bA.class.getClassLoader());
            p[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = f(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = q[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            p[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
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
            var12 = j(461767731134683L, 0L);
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = f(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = q[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = e(var23, var10, var15, var13, var14);
         if (var26 != null) {
            p[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(461767731134683L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = f(var27[var18], var10, var15, var13, var14);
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
            var23 = j(461767731134683L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'p' && var8 != 'i' && var8 != 244 && var8 != 'l') {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)p[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'I') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'x') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)p[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'p') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'i') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 244) {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite f(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/bA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
