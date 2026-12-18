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
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;
import org.jspecify.annotations.Nullable;

public class gF {
   private final Tz p;
   private final TO Z;
   private final E6 f;
   private @Nullable U_ j;
   private @Nullable cg a;
   private @Nullable Po q;
   private final List<Runnable> J = new ArrayList<>();
   private final List<NS> x = new ArrayList<>();
   private static String[] M;
   private static final long b = odd.IM(MethodHandles.lookup().lookupClass());
   private static final Object[] c = new Object[9];
   private static final String[] d = new String[9];

   public gF(Tz var1, TO var2, E6 var3) {
      this.p = Objects.requireNonNull(var1, null);
      this.Z = Objects.requireNonNull(var2, null);
      this.f = Objects.requireNonNull(var3, null);
   }

   public gF(tl var1, TO var2, E6 var3) {
      this(new Tz(var1), var2, var3);
   }

   public void L(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/gF.b J
      // 03: ldc2_w 129412820991446
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 1363399117317343793
      // 0b: lload 3
      // 0c: invokedynamic ñ (JJ)[Ljava/lang/String; bsm=a/gF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: aload 0
      // 14: aload 5
      // 16: ifnull 57
      // 19: getfield a/gF.p La/Tz;
      // 1c: lload 1
      // 1d: invokevirtual a/Tz.e (J)V
      // 20: aload 0
      // 21: getfield a/gF.j La/U_;
      // 24: ifnonnull 56
      // 27: goto 34
      // 2a: ldc2_w 1363382561979208401
      // 2d: lload 3
      // 2e: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/gF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: athrow
      // 34: aload 0
      // 35: new a/U_
      // 38: dup
      // 39: aload 0
      // 3a: getfield a/gF.p La/Tz;
      // 3d: invokevirtual a/Tz.I ()La/A1;
      // 40: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 43: invokespecial a/U_.<init> (La/A1;Ljava/lang/Thread;)V
      // 46: putfield a/gF.j La/U_;
      // 49: goto 56
      // 4c: ldc2_w 1363382561979208401
      // 4f: lload 3
      // 50: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/gF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: aload 0
      // 57: getfield a/gF.J Ljava/util/List;
      // 5a: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 5f: astore 6
      // 61: aload 6
      // 63: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 68: ifeq 95
      // 6b: aload 6
      // 6d: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 72: checkcast java/lang/Runnable
      // 75: astore 7
      // 77: aload 5
      // 79: ifnull 9c
      // 7c: aload 7
      // 7e: invokeinterface java/lang/Runnable.run ()V 1
      // 83: aload 5
      // 85: ifnonnull 61
      // 88: goto 95
      // 8b: ldc2_w 1363382561979208401
      // 8e: lload 3
      // 8f: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/gF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: athrow
      // 95: aload 0
      // 96: getfield a/gF.j La/U_;
      // 99: invokevirtual a/U_.T ()V
      // 9c: return
      // try (8 -> 17): 18 java/lang/IllegalStateException
      // try (11 -> 31): 32 java/lang/IllegalStateException
      // try (47 -> 53): 54 java/lang/IllegalStateException
   }

   public void S(NS param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/gF.b J
      // 03: ldc2_w 73506269016611
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -2513304155398027836
      // 0b: lload 2
      // 0c: invokedynamic ñ (JJ)[Ljava/lang/String; bsm=a/gF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/gF.x Ljava/util/List;
      // 15: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 1a: astore 5
      // 1c: astore 4
      // 1e: aload 5
      // 20: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 25: ifeq 62
      // 28: aload 5
      // 2a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 2f: checkcast a/NS
      // 32: astore 6
      // 34: aload 4
      // 36: ifnull 6d
      // 39: aload 6
      // 3b: invokevirtual a/NS.Zw ()La/BV;
      // 3e: aload 1
      // 3f: invokevirtual a/NS.Zw ()La/BV;
      // 42: if_acmpne 5d
      // 45: goto 52
      // 48: ldc2_w -2513428198741549788
      // 4b: lload 2
      // 4c: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/gF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: return
      // 53: ldc2_w -2513428198741549788
      // 56: lload 2
      // 57: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/gF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: aload 4
      // 5f: ifnonnull 1e
      // 62: aload 0
      // 63: getfield a/gF.x Ljava/util/List;
      // 66: aload 1
      // 67: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 6c: pop
      // 6d: return
      // try (19 -> 26): 27 java/lang/IllegalStateException
      // try (21 -> 32): 32 java/lang/IllegalStateException
   }

   public void f(BV var1) {
      long var2 = b ^ 5719365170817L;
      long var10001 = var2 ^ 50358356947610L;
      int var4 = (int)((var2 ^ 50358356947610L) >>> 32);
      int var5 = (int)((var2 ^ 50358356947610L) << 32 >>> 56);
      int var6 = (int)(var10001 << 40 >>> 40);
      this.x.removeIf(var4x -> {
         long var5x = ((long)var4 << 32 | (long)var2x << 56 >>> 32 | (long)var6 << 40 >>> 40) ^ b;

         try {
            if (var4x.Zw() == var1) {
               return true;
            }
         } catch (IllegalStateException var7) {
            throw a<"ñ">(var7, -8927616290425732064L, var5x);
         }

         return false;
      });
   }

   public List<NS> U() {
      return Collections.unmodifiableList(this.x);
   }

   public void Z(Runnable var1) {
      this.J.add(Objects.requireNonNull(var1, null));
   }

   public void k(boolean var1) {
      this.p.K(var1);
   }

   public A1 K() {
      return this.p.I();
   }

   public cg S() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/gF.b J
      // 03: ldc2_w 131768318342582
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -2698845698115255727
      // 0b: lload 1
      // 0c: invokedynamic ñ (JJ)[Ljava/lang/String; bsm=a/gF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnull 8e
      // 17: getfield a/gF.a La/cg;
      // 1a: ifnonnull 8d
      // 1d: goto 2a
      // 20: ldc2_w -2698861982331938127
      // 23: lload 1
      // 24: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/gF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: aload 0
      // 2c: getfield a/gF.Z La/TO;
      // 2f: astore 5
      // 31: aload 5
      // 33: aload 3
      // 34: ifnull 59
      // 37: instanceof a/nm
      // 3a: ifeq 78
      // 3d: goto 4a
      // 40: ldc2_w -2698861982331938127
      // 43: lload 1
      // 44: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/gF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: aload 5
      // 4c: goto 59
      // 4f: ldc2_w -2698861982331938127
      // 52: lload 1
      // 53: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/gF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: checkcast a/nm
      // 5c: astore 4
      // 5e: new a/cg
      // 61: dup
      // 62: aload 0
      // 63: getfield a/gF.p La/Tz;
      // 66: invokevirtual a/Tz.I ()La/A1;
      // 69: aload 0
      // 6a: getfield a/gF.f La/E6;
      // 6d: aload 4
      // 6f: invokevirtual a/nm.o ()La/Wf;
      // 72: invokespecial a/cg.<init> (La/A1;La/E6;La/Wf;)V
      // 75: goto 8a
      // 78: new a/cg
      // 7b: dup
      // 7c: aload 0
      // 7d: getfield a/gF.p La/Tz;
      // 80: invokevirtual a/Tz.I ()La/A1;
      // 83: aload 0
      // 84: getfield a/gF.f La/E6;
      // 87: invokespecial a/cg.<init> (La/A1;La/E6;)V
      // 8a: putfield a/gF.a La/cg;
      // 8d: aload 0
      // 8e: getfield a/gF.a La/cg;
      // 91: areturn
      // try (8 -> 13): 14 java/lang/IllegalStateException
      // try (22 -> 27): 28 java/lang/IllegalStateException
      // try (25 -> 33): 34 java/lang/IllegalStateException
   }

   public Po a() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/gF.b J
      // 03: ldc2_w 13561215291133
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -2179533723805222630
      // 0b: lload 1
      // 0c: invokedynamic ñ (JJ)[Ljava/lang/String; bsm=a/gF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnull 4b
      // 17: getfield a/gF.q La/Po;
      // 1a: ifnonnull 4a
      // 1d: goto 2a
      // 20: ldc2_w -2179517020521274886
      // 23: lload 1
      // 24: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/gF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: new a/Po
      // 2e: dup
      // 2f: aload 0
      // 30: getfield a/gF.Z La/TO;
      // 33: aload 0
      // 34: invokevirtual a/gF.S ()La/cg;
      // 37: invokespecial a/Po.<init> (La/TO;La/se;)V
      // 3a: putfield a/gF.q La/Po;
      // 3d: goto 4a
      // 40: ldc2_w -2179517020521274886
      // 43: lload 1
      // 44: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/gF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: aload 0
      // 4b: getfield a/gF.q La/Po;
      // 4e: areturn
      // try (8 -> 13): 14 java/lang/IllegalStateException
      // try (11 -> 27): 28 java/lang/IllegalStateException
   }

   public void T() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/gF.b J
      // 03: ldc2_w 131694022337022
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -3547774158410951143
      // 0b: lload 1
      // 0c: invokedynamic ñ (JJ)[Ljava/lang/String; bsm=a/gF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnull 38
      // 17: getfield a/gF.a La/cg;
      // 1a: ifnull 3e
      // 1d: goto 2a
      // 20: ldc2_w -3547790585967849735
      // 23: lload 1
      // 24: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/gF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: goto 38
      // 2e: ldc2_w -3547790585967849735
      // 31: lload 1
      // 32: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/gF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: getfield a/gF.a La/cg;
      // 3b: invokevirtual a/cg.e ()V
      // 3e: return
      // try (8 -> 13): 14 java/lang/IllegalStateException
      // try (11 -> 19): 20 java/lang/IllegalStateException
   }

   public U_ h() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/gF.b J
      // 03: ldc2_w 92191892446221
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 8300382793308924906
      // 0b: lload 1
      // 0c: invokedynamic ñ (JJ)[Ljava/lang/String; bsm=a/gF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnull 3e
      // 17: getfield a/gF.j La/U_;
      // 1a: ifnonnull 3d
      // 1d: goto 2a
      // 20: ldc2_w 8300296141682176778
      // 23: lload 1
      // 24: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/gF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: new java/lang/IllegalStateException
      // 2d: dup
      // 2e: aconst_null
      // 2f: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 32: athrow
      // 33: ldc2_w 8300296141682176778
      // 36: lload 1
      // 37: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/gF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 0
      // 3e: getfield a/gF.j La/U_;
      // 41: areturn
      // try (8 -> 13): 14 java/lang/IllegalStateException
      // try (11 -> 23): 23 java/lang/IllegalStateException
   }

   public static void w(String[] var0) {
      M = var0;
   }

   public static String[] M() {
      return M;
   }

   static {
      long var0 = b ^ 47410825536420L;
      b();
      if (a<"ñ">(5519613156698838083L, var0) == null) {
         a<"ñ">(new String[2], 5519824861897852130L, var0);
      }
   }

   private static IllegalStateException a(IllegalStateException var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 63;
         case 1 -> 9;
         case 2 -> 25;
         case 3 -> 0;
         case 4 -> 39;
         case 5 -> 16;
         case 6 -> 36;
         case 7 -> 62;
         case 8 -> 18;
         case 9 -> 57;
         case 10 -> 15;
         case 11 -> 43;
         case 12 -> 40;
         case 13 -> 47;
         case 14 -> 35;
         case 15 -> 58;
         case 16 -> 44;
         case 17 -> 46;
         case 18 -> 61;
         case 19 -> 14;
         case 20 -> 51;
         case 21 -> 31;
         case 22 -> 52;
         case 23 -> 29;
         case 24 -> 7;
         case 25 -> 38;
         case 26 -> 53;
         case 27 -> 8;
         case 28 -> 23;
         case 29 -> 30;
         case 30 -> 59;
         case 31 -> 4;
         case 32 -> 20;
         case 33 -> 48;
         case 34 -> 55;
         case 35 -> 50;
         case 36 -> 34;
         case 37 -> 6;
         case 38 -> 49;
         case 39 -> 56;
         case 40 -> 3;
         case 41 -> 10;
         case 42 -> 24;
         case 43 -> 45;
         case 44 -> 54;
         case 45 -> 11;
         case 46 -> 26;
         case 47 -> 17;
         case 48 -> 27;
         case 49 -> 60;
         case 50 -> 37;
         case 51 -> 2;
         case 52 -> 1;
         case 53 -> 19;
         case 54 -> 13;
         case 55 -> 32;
         case 56 -> 33;
         case 57 -> 5;
         case 58 -> 42;
         case 59 -> 12;
         case 60 -> 28;
         case 61 -> 22;
         case 62 -> 41;
         default -> 21;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      c[0] = "v\u001b\n,";
      c[1] = "\u007fp~^4=t\u007fo\u0011S=yto^v\u0002ap|Z_)vtxKs>{";
      c[2] = "0F\n-\u0017\u0019Ef\u0001\"\u0006V8~\u0012%\u000f\u001fP";
      c[3] = ">\u0013\fw\u0017CK3\u0007x\u0006\f6+\u0014\u007f\u000fE^";
      c[4] = void.class;
      d[4] = "java/lang/Void";
      c[5] = "g>k>#Zl1zqBTg:~+";
      c[6] = "|G\b@\u0014Xh\u0006\u00120\u001b=dA\u0003M\u0014\fg\u0014\u00000\u000e\u0007v\u0006\u000b\u0001\rRu{";
      c[7] = "_]v\u0013B;K\u001clca^\u0001[n\t[$J\u001fx\u001f$";
      c[8] = ">Y|\u00069,*\u0018fv I`_d\u001c 3+\u001br\n_r3\b}\u001adxb[rv";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, gF.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(418425180047546L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(418425180047546L, 0L);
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
                  c[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(418425180047546L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 165 && var8 != 'e' && var8 != 196 && var8 != 'T') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'I') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 241) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 165) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'e') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 196) {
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
         throw new RuntimeException("a/gF" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
