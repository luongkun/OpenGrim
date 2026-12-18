package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class ON {
   private final Predicate<Pg> K;
   private final Set<wX> A;
   private t9 S;
   private boolean T;
   private static boolean p;
   private static final long a = odd.rk(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[140];
   private static final String[] f = new String[140];

   public ON() {
      this(null);
   }

   public ON(Predicate<Pg> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/ON.a J
      // 03: ldc2_w 1792249295125
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 126645866862935
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: aload 0
      // 12: invokespecial java/lang/Object.<init> ()V
      // 15: ldc2_w -6314233425078169034
      // 18: lload 2
      // 19: invokedynamic Ì (JJ)Z bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e: aload 0
      // 1f: new java/util/LinkedHashSet
      // 22: dup
      // 23: invokespecial java/util/LinkedHashSet.<init> ()V
      // 26: putfield a/ON.A Ljava/util/Set;
      // 29: istore 6
      // 2b: aload 0
      // 2c: aload 1
      // 2d: lload 4
      // 2f: invokedynamic test (Ljava/util/function/Predicate;J)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/ON.lambda$new$0 (Ljava/util/function/Predicate;JLa/Pg;)Z, (La/Pg;)Z ]
      // 34: putfield a/ON.K Ljava/util/function/Predicate;
      // 37: iload 6
      // 39: ifne 6d
      // 3c: ldc2_w -6316432706755999826
      // 3f: lload 2
      // 40: invokedynamic Ì (JJ)Z bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: ifeq 63
      // 48: goto 55
      // 4b: ldc2_w -6316334788693534197
      // 4e: lload 2
      // 4f: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: bipush 0
      // 56: goto 64
      // 59: ldc2_w -6316334788693534197
      // 5c: lload 2
      // 5d: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: bipush 1
      // 64: ldc2_w -6322033048476315139
      // 67: lload 2
      // 68: invokedynamic Ì (ZJJ)V bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: return
      // try (21 -> 32): 33 a/Pl
      // try (28 -> 39): 39 a/Pl
   }

   public ON V(boolean var1) {
      this.T = var1;
      return this;
   }

   public ON u(wX var1) {
      try {
         if (var1 != null) {
            this.A.add(var1);
         }

         return this;
      } catch (Pl var2) {
         throw a(var2);
      }
   }

   public ON O(Collection<wX> var1) {
      long var2 = a ^ 15723101215906L;
      boolean var4 = b<"Ì">(-8795868691864877063L, var2);

      Collection var10000;
      label20: {
         try {
            var10000 = var1;
            if (var4) {
               break label20;
            }

            if (var1 == null) {
               return this;
            }
         } catch (Pl var5) {
            throw b<"Ì">(var5, -8799803787938629700L, var2);
         }

         var10000 = var1;
      }

      var10000.stream().filter(Objects::nonNull).forEach(this.A::add);
      return this;
   }

   public void z() {
      this.A.clear();
   }

   public void x(mz var1) {
      long var2 = a ^ 46147075294916L;
      b<"µ">(this, var1, b<"µ">(b<"ï">(-6952294405071694051L, var2), -6951299800216581670L, var2), -6950016984836445587L, var2);
   }

   public void q(mz var1, CEs var2) {
      long var3 = a ^ 111551082788040L;
      this.S = b<"µ">(this, var1, var2, -5943081870087706191L, var3);
   }

   public void A(mz var1, CEs var2, Predicate<wX> var3) {
      long var4 = a ^ 106658256785817L;
      this.S = b<"µ">(this, var1, var2, var3, 5251927579711784710L, var4);
   }

   public void V(mz var1, CEs var2, BiPredicate<wX, CNH> var3) {
      long var4 = a ^ 4004730184274L;
      this.S = b<"µ">(this, var1, var2, var3, 8864274153502777843L, var4);
   }

   public t9 E(mz var1, CEs var2) {
      long var3 = a ^ 92419894220738L;
      return b<"µ">(this, var1, var2, (BiPredicate)null, 5662271349843268707L, var3);
   }

   public t9 G(mz param1, CEs param2, Predicate<wX> param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/ON.a J
      // 03: ldc2_w 43683990521848
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w -7010725897413452637
      // 0c: lload 4
      // 0e: invokedynamic Ì (JJ)Z bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: istore 6
      // 15: aload 0
      // 16: aload 1
      // 17: aload 2
      // 18: aload 3
      // 19: iload 6
      // 1b: ifne 3f
      // 1e: ifnonnull 3e
      // 21: goto 2f
      // 24: ldc2_w -7009016219702924058
      // 27: lload 4
      // 29: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: aconst_null
      // 30: goto 44
      // 33: ldc2_w -7009016219702924058
      // 36: lload 4
      // 38: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: aload 3
      // 3f: invokedynamic test (Ljava/util/function/Predicate;)Ljava/util/function/BiPredicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Z, a/ON.lambda$findPlacement$0 (Ljava/util/function/Predicate;La/wX;La/CNH;)Z, (La/wX;La/CNH;)Z ]
      // 44: ldc2_w -7012634042263911335
      // 47: lload 4
      // 49: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)La/t9; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: areturn
      // try (8 -> 15): 16 a/Pl
      // try (14 -> 22): 22 a/Pl
   }

   public @Nullable t9 k(mz param1, CEs param2, BiPredicate<wX, CNH> param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/ON.a J
      // 003: ldc2_w 77820430439182
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 108787786716180
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 74249288292746
      // 016: lxor
      // 017: dup2
      // 018: bipush 16
      // 01a: lushr
      // 01b: lstore 8
      // 01d: dup2
      // 01e: bipush 48
      // 020: lshl
      // 021: bipush 48
      // 023: lushr
      // 024: l2i
      // 025: istore 10
      // 027: pop2
      // 028: dup2
      // 029: ldc2_w 67761709483136
      // 02c: lxor
      // 02d: dup2
      // 02e: bipush 32
      // 030: lushr
      // 031: l2i
      // 032: istore 11
      // 034: dup2
      // 035: bipush 32
      // 037: lshl
      // 038: bipush 40
      // 03a: lushr
      // 03b: l2i
      // 03c: istore 12
      // 03e: dup2
      // 03f: bipush 56
      // 041: lshl
      // 042: bipush 56
      // 044: lushr
      // 045: l2i
      // 046: istore 13
      // 048: pop2
      // 049: dup2
      // 04a: ldc2_w 71404954591915
      // 04d: lxor
      // 04e: lstore 14
      // 050: dup2
      // 051: ldc2_w 125603047925571
      // 054: lxor
      // 055: dup2
      // 056: bipush 16
      // 058: lushr
      // 059: lstore 16
      // 05b: dup2
      // 05c: bipush 48
      // 05e: lshl
      // 05f: bipush 48
      // 061: lushr
      // 062: l2i
      // 063: istore 18
      // 065: pop2
      // 066: dup2
      // 067: ldc2_w 44880689059724
      // 06a: lxor
      // 06b: lstore 19
      // 06d: dup2
      // 06e: ldc2_w 91836392404237
      // 071: lxor
      // 072: lstore 21
      // 074: pop2
      // 075: ldc2_w -8483636828192346067
      // 078: lload 4
      // 07a: invokedynamic Ì (JJ)Z bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: istore 23
      // 081: aload 1
      // 082: ifnull 0f4
      // 085: aload 2
      // 086: ifnull 0f4
      // 089: goto 097
      // 08c: ldc2_w -8481235093622884336
      // 08f: lload 4
      // 091: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: athrow
      // 097: ldc2_w -8480821066948738345
      // 09a: lload 4
      // 09c: invokedynamic ï (JJ)La/mx; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: iload 23
      // 0a3: ifeq 0e7
      // 0a6: goto 0b4
      // 0a9: ldc2_w -8481235093622884336
      // 0ac: lload 4
      // 0ae: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: athrow
      // 0b4: ldc2_w -8484101547888485360
      // 0b7: lload 4
      // 0b9: invokedynamic µ (Ljava/lang/Object;JJ)La/z1; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: ifnull 0f4
      // 0c1: goto 0cf
      // 0c4: ldc2_w -8481235093622884336
      // 0c7: lload 4
      // 0c9: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: athrow
      // 0cf: ldc2_w -8480821066948738345
      // 0d2: lload 4
      // 0d4: invokedynamic ï (JJ)La/mx; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: goto 0e7
      // 0dc: ldc2_w -8481235093622884336
      // 0df: lload 4
      // 0e1: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: athrow
      // 0e7: ldc2_w -8481084011730553357
      // 0ea: lload 4
      // 0ec: invokedynamic µ (Ljava/lang/Object;JJ)La/CE2; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: ifnonnull 101
      // 0f4: aconst_null
      // 0f5: areturn
      // 0f6: ldc2_w -8481235093622884336
      // 0f9: lload 4
      // 0fb: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: athrow
      // 101: aload 0
      // 102: aload 1
      // 103: aload 2
      // 104: lload 14
      // 106: bipush 3
      // 107: anewarray 4
      // 10a: dup_x2
      // 10b: dup_x2
      // 10c: pop
      // 10d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 110: bipush 2
      // 111: swap
      // 112: aastore
      // 113: dup_x1
      // 114: swap
      // 115: bipush 1
      // 116: swap
      // 117: aastore
      // 118: dup_x1
      // 119: swap
      // 11a: bipush 0
      // 11b: swap
      // 11c: aastore
      // 11d: ldc2_w -8477577168353762108
      // 120: lload 4
      // 122: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: astore 24
      // 129: aload 0
      // 12a: lload 21
      // 12c: bipush 1
      // 12d: anewarray 4
      // 130: dup_x2
      // 131: dup_x2
      // 132: pop
      // 133: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 136: bipush 0
      // 137: swap
      // 138: aastore
      // 139: ldc2_w -8469342796265920301
      // 13c: lload 4
      // 13e: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/CNH; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: astore 25
      // 145: aload 25
      // 147: ifnonnull 157
      // 14a: aconst_null
      // 14b: areturn
      // 14c: ldc2_w -8481235093622884336
      // 14f: lload 4
      // 151: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: athrow
      // 157: aload 24
      // 159: invokeinterface java/util/List.stream ()Ljava/util/stream/Stream; 1
      // 15e: aload 0
      // 15f: lload 6
      // 161: invokedynamic test (La/ON;J)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/ON.L (JLa/wX;)Z, (La/wX;)Z ]
      // 166: invokeinterface java/util/stream/Stream.filter (Ljava/util/function/Predicate;)Ljava/util/stream/Stream; 2
      // 16b: aload 0
      // 16c: iload 11
      // 16e: iload 12
      // 170: aload 1
      // 171: aload 2
      // 172: iload 13
      // 174: i2b
      // 175: invokedynamic applyAsDouble (La/ON;IILa/mz;La/CEs;B)Ljava/util/function/ToDoubleFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)D, a/ON.lambda$findPlacement$1 (IILa/mz;La/CEs;BLa/wX;)D, (La/wX;)D ]
      // 17a: invokeinterface java/util/stream/Stream.mapToDouble (Ljava/util/function/ToDoubleFunction;)Ljava/util/stream/DoubleStream; 2
      // 17f: invokeinterface java/util/stream/DoubleStream.max ()Ljava/util/OptionalDouble; 1
      // 184: dconst_0
      // 185: invokevirtual java/util/OptionalDouble.orElse (D)D
      // 188: dstore 26
      // 18a: ldc2_w -8483752740639146703
      // 18d: lload 4
      // 18f: invokedynamic Ì (JJ)La/ia; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: ldc2_w -8481510545343295623
      // 197: lload 4
      // 199: invokedynamic µ (Ljava/lang/Object;JJ)La/CE3; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: ldc2_w -8483752740639146703
      // 1a1: lload 4
      // 1a3: invokedynamic Ì (JJ)La/ia; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: ldc2_w -8469553334464103848
      // 1ab: lload 4
      // 1ad: invokedynamic µ (Ljava/lang/Object;JJ)La/mE; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: aload 25
      // 1b4: ldc2_w -8481743170167192652
      // 1b7: lload 4
      // 1b9: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/CNM; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: ldc2_w -8484644840675106362
      // 1c1: lload 4
      // 1c3: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/i9; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: astore 28
      // 1ca: aload 3
      // 1cb: iload 23
      // 1cd: ifeq 1e6
      // 1d0: ifnonnull 1e9
      // 1d3: goto 1e1
      // 1d6: ldc2_w -8481235093622884336
      // 1d9: lload 4
      // 1db: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e0: athrow
      // 1e1: invokedynamic test ()Ljava/util/function/BiPredicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Z, a/ON.lambda$findPlacement$2 (La/wX;La/CNH;)Z, (La/wX;La/CNH;)Z ]
      // 1e6: goto 1ea
      // 1e9: aload 3
      // 1ea: astore 29
      // 1ec: aload 24
      // 1ee: invokeinterface java/util/List.stream ()Ljava/util/stream/Stream; 1
      // 1f3: aload 29
      // 1f5: aload 25
      // 1f7: invokedynamic test (Ljava/util/function/BiPredicate;La/CNH;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/ON.lambda$findPlacement$3 (Ljava/util/function/BiPredicate;La/CNH;La/wX;)Z, (La/wX;)Z ]
      // 1fc: invokeinterface java/util/stream/Stream.filter (Ljava/util/function/Predicate;)Ljava/util/stream/Stream; 2
      // 201: aload 0
      // 202: lload 16
      // 204: iload 18
      // 206: i2s
      // 207: aload 25
      // 209: invokedynamic apply (La/ON;JSLa/CNH;)Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/ON.lambda$findPlacement$4 (JSLa/CNH;La/wX;)La/t9;, (La/wX;)La/t9; ]
      // 20e: invokeinterface java/util/stream/Stream.map (Ljava/util/function/Function;)Ljava/util/stream/Stream; 2
      // 213: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, java/util/Objects.nonNull (Ljava/lang/Object;)Z, (La/t9;)Z ]
      // 218: invokeinterface java/util/stream/Stream.filter (Ljava/util/function/Predicate;)Ljava/util/stream/Stream; 2
      // 21d: aload 0
      // 21e: aload 28
      // 220: lload 19
      // 222: aload 1
      // 223: aload 2
      // 224: invokedynamic apply (La/ON;La/i9;JLa/mz;La/CEs;)Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/ON.lambda$findPlacement$5 (La/i9;JLa/mz;La/CEs;La/t9;)La/CEF;, (La/t9;)La/CEF; ]
      // 229: invokeinterface java/util/stream/Stream.map (Ljava/util/function/Function;)Ljava/util/stream/Stream; 2
      // 22e: lload 8
      // 230: dload 26
      // 232: iload 10
      // 234: i2s
      // 235: invokedynamic test (JDS)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/ON.lambda$findPlacement$6 (JDSLa/CEF;)Z, (La/CEF;)Z ]
      // 23a: invokeinterface java/util/stream/Stream.filter (Ljava/util/function/Predicate;)Ljava/util/stream/Stream; 2
      // 23f: invokedynamic applyAsDouble ()Ljava/util/function/ToDoubleFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)D, a/CEF.ni ()D, (La/CEF;)D ]
      // 244: invokestatic java/util/Comparator.comparingDouble (Ljava/util/function/ToDoubleFunction;)Ljava/util/Comparator;
      // 247: invokeinterface java/util/stream/Stream.max (Ljava/util/Comparator;)Ljava/util/Optional; 2
      // 24c: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/CEF.vv ()La/t9;, (La/CEF;)La/t9; ]
      // 251: invokevirtual java/util/Optional.map (Ljava/util/function/Function;)Ljava/util/Optional;
      // 254: aconst_null
      // 255: invokevirtual java/util/Optional.orElse (Ljava/lang/Object;)Ljava/lang/Object;
      // 258: checkcast a/t9
      // 25b: areturn
      // try (79 -> 83): 84 a/Pl
      // try (81 -> 93): 94 a/Pl
      // try (88 -> 102): 103 a/Pl
      // try (98 -> 110): 111 a/Pl
      // try (115 -> 121): 121 a/Pl
      // try (167 -> 171): 171 a/Pl
      // try (214 -> 218): 219 a/Pl
   }

   public void B() {
      this.S = null;
   }

   public boolean D() {
      try {
         if (this.S != null) {
            return true;
         }
      } catch (Pl var1) {
         throw a(var1);
      }

      return false;
   }

   public t9 w() {
      return this.S;
   }

   public mK t() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/ON.a J
      // 03: ldc2_w 59721757656236
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -2457168969814628465
      // 0b: lload 1
      // 0c: invokedynamic Ì (JJ)Z bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifeq 39
      // 17: getfield a/ON.S La/t9;
      // 1a: ifnonnull 38
      // 1d: goto 2a
      // 20: ldc2_w -2454768518361665614
      // 23: lload 1
      // 24: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aconst_null
      // 2b: goto 45
      // 2e: ldc2_w -2454768518361665614
      // 31: lload 1
      // 32: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: aload 0
      // 39: getfield a/ON.S La/t9;
      // 3c: ldc2_w -2457839043579499216
      // 3f: lload 1
      // 40: invokedynamic µ (Ljava/lang/Object;JJ)La/mK; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: areturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 20): 20 a/Pl
   }

   public wX x() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/ON.a J
      // 03: ldc2_w 54600953765070
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 5008833891566536597
      // 0b: lload 1
      // 0c: invokedynamic Ì (JJ)Z bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifne 41
      // 17: getfield a/ON.S La/t9;
      // 1a: ifnonnull 40
      // 1d: goto 2a
      // 20: ldc2_w 5011643200208582608
      // 23: lload 1
      // 24: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: ldc2_w 5010697678993904123
      // 2d: lload 1
      // 2e: invokedynamic ï (JJ)La/wX; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: goto 4d
      // 36: ldc2_w 5011643200208582608
      // 39: lload 1
      // 3a: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: aload 0
      // 41: getfield a/ON.S La/t9;
      // 44: ldc2_w 5012097326670171068
      // 47: lload 1
      // 48: invokedynamic µ (Ljava/lang/Object;JJ)La/wX; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: areturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 22): 22 a/Pl
   }

   public mz x() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/ON.a J
      // 03: ldc2_w 105189913368271
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -3493376945241246228
      // 0b: lload 1
      // 0c: invokedynamic Ì (JJ)Z bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifeq 41
      // 17: getfield a/ON.S La/t9;
      // 1a: ifnonnull 40
      // 1d: goto 2a
      // 20: ldc2_w -3490992351882461743
      // 23: lload 1
      // 24: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: ldc2_w -3479438421310339110
      // 2d: lload 1
      // 2e: invokedynamic ï (JJ)La/mz; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: goto 56
      // 36: ldc2_w -3490992351882461743
      // 39: lload 1
      // 3a: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: aload 0
      // 41: getfield a/ON.S La/t9;
      // 44: ldc2_w -3492706905433391277
      // 47: lload 1
      // 48: invokedynamic µ (Ljava/lang/Object;JJ)La/mK; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: ldc2_w -3492648316956767877
      // 50: lload 1
      // 51: invokedynamic µ (Ljava/lang/Object;JJ)La/mz; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: areturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 22): 22 a/Pl
   }

   public CNH W() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/ON.a J
      // 03: ldc2_w 96845417494135
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 8015580034406651220
      // 0b: lload 1
      // 0c: invokedynamic Ì (JJ)Z bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifeq 41
      // 17: getfield a/ON.S La/t9;
      // 1a: ifnonnull 40
      // 1d: goto 2a
      // 20: ldc2_w 8013459873598414185
      // 23: lload 1
      // 24: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: ldc2_w 8013145973520915313
      // 2d: lload 1
      // 2e: invokedynamic ï (JJ)La/CNH; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: goto 4d
      // 36: ldc2_w 8013459873598414185
      // 39: lload 1
      // 3a: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: aload 0
      // 41: getfield a/ON.S La/t9;
      // 44: ldc2_w 8002825674897632841
      // 47: lload 1
      // 48: invokedynamic µ (Ljava/lang/Object;JJ)La/CNH; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: areturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 22): 22 a/Pl
   }

   private List a(Object[] param1) {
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
      // 00f: checkcast a/CEs
      // 012: astore 2
      // 013: pop
      // 014: getstatic a/ON.a J
      // 017: lload 4
      // 019: lxor
      // 01a: lstore 4
      // 01c: lload 4
      // 01e: dup2
      // 01f: ldc2_w 3424454789454
      // 022: lxor
      // 023: dup2
      // 024: bipush 16
      // 026: lushr
      // 027: lstore 6
      // 029: dup2
      // 02a: bipush 48
      // 02c: lshl
      // 02d: bipush 48
      // 02f: lushr
      // 030: l2i
      // 031: istore 8
      // 033: pop2
      // 034: dup2
      // 035: ldc2_w 117591275713917
      // 038: lxor
      // 039: dup2
      // 03a: bipush 48
      // 03c: lushr
      // 03d: l2i
      // 03e: istore 9
      // 040: dup2
      // 041: bipush 16
      // 043: lshl
      // 044: bipush 32
      // 046: lushr
      // 047: l2i
      // 048: istore 10
      // 04a: dup2
      // 04b: bipush 48
      // 04d: lshl
      // 04e: bipush 48
      // 050: lushr
      // 051: l2i
      // 052: istore 11
      // 054: pop2
      // 055: pop2
      // 056: ldc2_w -1029616024948241441
      // 059: lload 4
      // 05b: invokedynamic Ì (JJ)Z bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: new java/util/ArrayList
      // 063: dup
      // 064: invokespecial java/util/ArrayList.<init> ()V
      // 067: astore 13
      // 069: istore 12
      // 06b: aload 1
      // 06c: bipush 0
      // 06d: aaload
      // 06e: checkcast a/mz
      // 071: aload 2
      // 072: ldc2_w -1031054986540362818
      // 075: lload 4
      // 077: invokedynamic µ (Ljava/lang/Object;JJ)La/mz; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: ldc2_w -1030169095735206572
      // 07f: lload 4
      // 081: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mz; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: astore 14
      // 088: aload 14
      // 08a: ldc2_w -1028720615327699514
      // 08d: lload 4
      // 08f: invokedynamic µ (Ljava/lang/Object;JJ)D bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: ldc2_w 9.999999747378752E-6
      // 097: dcmpg
      // 098: iload 12
      // 09a: ifeq 0c7
      // 09d: ifgt 0c6
      // 0a0: goto 0ae
      // 0a3: ldc2_w -1027214955025103902
      // 0a6: lload 4
      // 0a8: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: athrow
      // 0ae: ldc2_w -1030958510324653639
      // 0b1: lload 4
      // 0b3: invokedynamic ï (JJ)[La/iq; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: goto 0f0
      // 0bb: ldc2_w -1027214955025103902
      // 0be: lload 4
      // 0c0: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: athrow
      // 0c6: bipush 1
      // 0c7: anewarray 574
      // 0ca: dup
      // 0cb: bipush 0
      // 0cc: aload 14
      // 0ce: ldc2_w -1027551310060088036
      // 0d1: lload 4
      // 0d3: invokedynamic E (Ljava/lang/Object;JJ)D bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: dconst_0
      // 0d9: aload 14
      // 0db: ldc2_w -1029669929956030431
      // 0de: lload 4
      // 0e0: invokedynamic E (Ljava/lang/Object;JJ)D bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: ldc2_w -1027432142294158487
      // 0e8: lload 4
      // 0ea: invokedynamic Ì (DDDJJ)La/iq; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: aastore
      // 0f0: astore 15
      // 0f2: aload 2
      // 0f3: ldc2_w -1030512437283072785
      // 0f6: lload 4
      // 0f8: invokedynamic µ (Ljava/lang/Object;JJ)La/wX; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: astore 16
      // 0ff: aload 15
      // 101: astore 17
      // 103: aload 17
      // 105: arraylength
      // 106: istore 18
      // 108: bipush 0
      // 109: istore 19
      // 10b: iload 19
      // 10d: iload 18
      // 10f: if_icmpge 188
      // 112: aload 17
      // 114: iload 19
      // 116: aaload
      // 117: astore 20
      // 119: bipush 1
      // 11a: iload 12
      // 11c: ifeq 198
      // 11f: istore 21
      // 121: iload 21
      // 123: bipush 3
      // 124: if_icmpgt 180
      // 127: aload 16
      // 129: aload 20
      // 12b: iload 21
      // 12d: ldc2_w -1028266829458998261
      // 130: lload 4
      // 132: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;IJJ)La/wX; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: astore 22
      // 139: iload 12
      // 13b: lload 4
      // 13d: lconst_1
      // 13e: lcmp
      // 13f: iflt 185
      // 142: aload 13
      // 144: aload 22
      // 146: ldc2_w -1042854935661506207
      // 149: lload 4
      // 14b: invokedynamic µ (Ljava/lang/Object;JJ)La/wX; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 155: pop
      // 156: ifeq 183
      // 159: aload 13
      // 15b: aload 22
      // 15d: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 162: pop
      // 163: iload 12
      // 165: iinc 21 1
      // 168: ifne 121
      // 16b: lload 4
      // 16d: lconst_1
      // 16e: lcmp
      // 16f: iflt 139
      // 172: goto 180
      // 175: ldc2_w -1027214955025103902
      // 178: lload 4
      // 17a: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: athrow
      // 180: iinc 19 1
      // 183: iload 12
      // 185: ifne 10b
      // 188: aload 14
      // 18a: ldc2_w -1027551310060088036
      // 18d: lload 4
      // 18f: invokedynamic E (Ljava/lang/Object;JJ)D bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: invokestatic java/lang/Math.signum (D)D
      // 197: d2i
      // 198: istore 17
      // 19a: aload 14
      // 19c: ldc2_w -1029669929956030431
      // 19f: lload 4
      // 1a1: invokedynamic E (Ljava/lang/Object;JJ)D bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: invokestatic java/lang/Math.signum (D)D
      // 1a9: d2i
      // 1aa: istore 18
      // 1ac: aload 0
      // 1ad: getfield a/ON.T Z
      // 1b0: dup
      // 1b1: istore 23
      // 1b3: iload 12
      // 1b5: ifeq 207
      // 1b8: ifeq 1e8
      // 1bb: goto 1c9
      // 1be: ldc2_w -1027214955025103902
      // 1c1: lload 4
      // 1c3: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: athrow
      // 1c9: iload 23
      // 1cb: sipush 897
      // 1ce: ldc2_w 7087482486246633611
      // 1d1: lload 4
      // 1d3: lxor
      // 1d4: invokedynamic h (IJ)I bsm=a/ON.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: ixor
      // 1da: istore 24
      // 1dc: iload 12
      // 1de: lload 4
      // 1e0: lconst_1
      // 1e1: lcmp
      // 1e2: iflt 3ae
      // 1e5: ifne 39a
      // 1e8: iload 23
      // 1ea: sipush 18123
      // 1ed: ldc2_w 706667399115191749
      // 1f0: lload 4
      // 1f2: lxor
      // 1f3: invokedynamic h (IJ)I bsm=a/ON.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: ixor
      // 1f9: goto 207
      // 1fc: ldc2_w -1027214955025103902
      // 1ff: lload 4
      // 201: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: athrow
      // 207: istore 24
      // 209: iload 12
      // 20b: lload 4
      // 20d: lconst_1
      // 20e: lcmp
      // 20f: iflt 3ae
      // 212: ifne 39a
      // 215: iload 17
      // 217: iload 12
      // 219: ifeq 27c
      // 21c: lload 4
      // 21e: lconst_0
      // 21f: lcmp
      // 220: ifle 280
      // 223: goto 231
      // 226: ldc2_w -1027214955025103902
      // 229: lload 4
      // 22b: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 230: athrow
      // 231: dup
      // 232: lconst_0
      // 233: lload 4
      // 235: lcmp
      // 236: ifge 26d
      // 239: istore 23
      // 23b: ifeq 25d
      // 23e: iload 23
      // 240: sipush 16787
      // 243: lconst_0
      // 244: lload 4
      // 246: lcmp
      // 247: ifgt 3ad
      // 24a: ldc2_w 1790067720346874520
      // 24d: lload 4
      // 24f: lxor
      // 250: invokedynamic h (IJ)I bsm=a/ON.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 255: ixor
      // 256: istore 24
      // 258: iload 12
      // 25a: ifne 39a
      // 25d: iload 23
      // 25f: sipush 6327
      // 262: ldc2_w 2901352361939168190
      // 265: lload 4
      // 267: lxor
      // 268: invokedynamic h (IJ)I bsm=a/ON.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26d: ixor
      // 26e: goto 27c
      // 271: ldc2_w -1027214955025103902
      // 274: lload 4
      // 276: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27b: athrow
      // 27c: istore 24
      // 27e: iload 12
      // 280: lload 4
      // 282: lconst_1
      // 283: lcmp
      // 284: ifle 3ae
      // 287: ifne 39a
      // 28a: iload 18
      // 28c: dup
      // 28d: iload 12
      // 28f: ifeq 2f2
      // 292: lconst_0
      // 293: lload 4
      // 295: lcmp
      // 296: ifge 3ad
      // 299: goto 2a7
      // 29c: ldc2_w -1027214955025103902
      // 29f: lload 4
      // 2a1: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a6: athrow
      // 2a7: istore 23
      // 2a9: ldc2_w 3585890284787862258
      // 2ac: lload 4
      // 2ae: lcmp
      // 2af: ifle 2d6
      // 2b2: ifeq 2d4
      // 2b5: iload 23
      // 2b7: sipush 17618
      // 2ba: lconst_0
      // 2bb: lload 4
      // 2bd: lcmp
      // 2be: ifgt 3ad
      // 2c1: ldc2_w 3793514568662267869
      // 2c4: lload 4
      // 2c6: lxor
      // 2c7: invokedynamic h (IJ)I bsm=a/ON.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cc: ixor
      // 2cd: istore 24
      // 2cf: iload 12
      // 2d1: ifne 39a
      // 2d4: iload 23
      // 2d6: sipush 18761
      // 2d9: ldc2_w 1350366039902599745
      // 2dc: lload 4
      // 2de: lxor
      // 2df: invokedynamic h (IJ)I bsm=a/ON.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e4: goto 2f2
      // 2e7: ldc2_w -1027214955025103902
      // 2ea: lload 4
      // 2ec: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f1: athrow
      // 2f2: ixor
      // 2f3: lconst_1
      // 2f4: lload 4
      // 2f6: lcmp
      // 2f7: ifge 3ae
      // 2fa: istore 24
      // 2fc: iload 12
      // 2fe: ifne 39a
      // 301: bipush 1
      // 302: istore 19
      // 304: iload 19
      // 306: bipush 3
      // 307: if_icmpgt 36a
      // 30a: aload 16
      // 30c: iload 17
      // 30e: iload 19
      // 310: imul
      // 311: bipush 0
      // 312: iload 18
      // 314: iload 19
      // 316: imul
      // 317: ldc2_w -1029459204787090921
      // 31a: lload 4
      // 31c: invokedynamic µ (Ljava/lang/Object;IIIJJ)La/wX; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 321: astore 20
      // 323: lload 4
      // 325: lconst_0
      // 326: lcmp
      // 327: ifle 343
      // 32a: aload 13
      // 32c: iload 12
      // 32e: ifeq 399
      // 331: aload 20
      // 333: ldc2_w -1042854935661506207
      // 336: lload 4
      // 338: invokedynamic µ (Ljava/lang/Object;JJ)La/wX; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33d: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 342: pop
      // 343: iload 12
      // 345: aload 13
      // 347: aload 20
      // 349: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 34e: pop
      // 34f: iinc 19 1
      // 352: ifne 304
      // 355: lconst_1
      // 356: lload 4
      // 358: lcmp
      // 359: ifgt 32a
      // 35c: goto 36a
      // 35f: ldc2_w -1027214955025103902
      // 362: lload 4
      // 364: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 369: athrow
      // 36a: aload 13
      // 36c: invokeinterface java/util/List.stream ()Ljava/util/stream/Stream; 1
      // 371: aload 0
      // 372: iload 9
      // 374: i2s
      // 375: iload 10
      // 377: iload 11
      // 379: i2c
      // 37a: invokedynamic test (La/ON;SIC)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/ON.lambda$candidates$0 (SICLa/wX;)Z, (La/wX;)Z ]
      // 37f: invokeinterface java/util/stream/Stream.filter (Ljava/util/function/Predicate;)Ljava/util/stream/Stream; 2
      // 384: aload 2
      // 385: lload 6
      // 387: iload 8
      // 389: i2c
      // 38a: invokedynamic test (La/CEs;JC)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/ON.lambda$candidates$1 (La/CEs;JCLa/wX;)Z, (La/wX;)Z ]
      // 38f: invokeinterface java/util/stream/Stream.filter (Ljava/util/function/Predicate;)Ljava/util/stream/Stream; 2
      // 394: invokeinterface java/util/stream/Stream.toList ()Ljava/util/List; 1
      // 399: areturn
      // 39a: iload 24
      // 39c: iload 23
      // 39e: ixor
      // 39f: sipush 17618
      // 3a2: ldc2_w 3793514568662267869
      // 3a5: lload 4
      // 3a7: lxor
      // 3a8: invokedynamic h (IJ)I bsm=a/ON.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ad: ixor
      // 3ae: tableswitch 38 0 5 -173 -68 -68 -292 -68 -409
      // 3d4: aconst_null
      // 3d5: athrow
      // try (77 -> 86): 87 a/Pl
      // try (85 -> 95): 95 a/Pl
      // try (150 -> 170): 175 a/Pl
      // try (200 -> 203): 204 a/Pl
      // try (216 -> 229): 230 a/Pl
      // try (235 -> 244): 249 a/Pl
      // try (272 -> 281): 282 a/Pl
      // try (287 -> 297): 302 a/Pl
      // try (324 -> 332): 333 a/Pl
      // try (366 -> 382): 387 a/Pl
   }

   private t9 Q(Object[] var1) {
      wX var3 = (wX)var1[0];
      long var4 = (Long)var1[1];
      CNH var2 = (CNH)var1[2];
      var4 = a ^ var4;
      long var6 = var4 ^ 105452440198895L;
      mK var8 = b<"µ">(
         b<"µ">(
            b<"µ">(
               b<"µ">(b<"Ì">(var3, 5576948644281266483L, var4), b<"ï">(5577212091090462927L, var4), 5578360829379743936L, var4),
               i9::h,
               5579227065389463508L,
               var4
            ),
            (Predicate<iq>)var4x -> {
               var6 = a ^ var6;
               boolean var5 = b<"Ì">(781073825620134081L, var6);

               try {
                  boolean var10000x = this.A.contains(b<"µ">(var3, b<"µ">(var4x, 782446836337406818L, var6), 780784241707482835L, var6));
                  if (var5) {
                     return var10000x;
                  }

                  if (!var10000x) {
                     return true;
                  }
               } catch (Pl var6x) {
                  throw b<"Ì">(var6x, 781642349978351748L, var6);
               }

               return false;
            },
            5575816463736463631L,
            var4
         ),
         5579401711301169996L,
         var4
      );

      try {
         if (var8 == null) {
            return null;
         }
      } catch (Pl var10) {
         throw b<"Ì">(var10, 5579656903871446834L, var4);
      }

      M3 var14;
      label44: {
         label43: {
            try {
               var10000 = 5578948207813641717L;
               if (1L >= var4) {
                  break label43;
               }

               if (b<"µ">(
                  b<"µ">(b<"µ">(b<"ï">(5578948207813641717L, var4), 5575490894382242610L, var4), 5578682211362395222L, var4), var2, 5576447430582398441L, var4
               )) {
                  var14 = b<"ï">(5576231070888189581L, var4);
                  break label44;
               }
            } catch (Pl var12) {
               throw b<"Ì">(var12, 5579656903871446834L, var4);
            }

            var10000 = 5572964391557006531L;
         }

         var14 = b<"ï">(var10000, var4);
      }

      M3 var9 = var14;

      try {
         if (b<"Ì">(
               b<"µ">(b<"µ">(b<"Ì">(5575968911559703059L, var4), 5578589700984559759L, var4), var2, 5572526795825939072L, var4),
               var9,
               b<"µ">(var8, 5579498131095633099L, var4),
               5576412030738215080L,
               var4
            )
            == null) {
            return null;
         }
      } catch (Pl var11) {
         throw b<"Ì">(var11, 5579656903871446834L, var4);
      }

      return new t9(var3, var8, var2);
   }

   private boolean L(long param1, wX param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/ON.a J
      // 003: lload 1
      // 004: lxor
      // 005: lstore 1
      // 006: ldc2_w -4104692761570099872
      // 009: lload 1
      // 00a: invokedynamic Ì (JJ)Z bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00f: ldc2_w -4106384821917560934
      // 012: lload 1
      // 013: invokedynamic ï (JJ)La/mx; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 018: ldc2_w -4107280763196704578
      // 01b: lload 1
      // 01c: invokedynamic µ (Ljava/lang/Object;JJ)La/CE2; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: aload 3
      // 022: ldc2_w -4103002674237676932
      // 025: lload 1
      // 026: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/i9; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: astore 5
      // 02d: istore 4
      // 02f: aload 5
      // 031: ldc2_w -4090596115556259939
      // 034: lload 1
      // 035: invokedynamic µ (Ljava/lang/Object;JJ)Z bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: iload 4
      // 03c: ifeq 0a6
      // 03f: ifne 098
      // 042: goto 04f
      // 045: ldc2_w -4106795292348336803
      // 048: lload 1
      // 049: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: athrow
      // 04f: aload 5
      // 051: iload 4
      // 053: ifeq 0a9
      // 056: goto 063
      // 059: ldc2_w -4106795292348336803
      // 05c: lload 1
      // 05d: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: athrow
      // 063: ldc2_w -4106384821917560934
      // 066: lload 1
      // 067: invokedynamic ï (JJ)La/mx; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: ldc2_w -4107280763196704578
      // 06f: lload 1
      // 070: invokedynamic µ (Ljava/lang/Object;JJ)La/CE2; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: aload 3
      // 076: ldc2_w -4105696748526213255
      // 079: lload 1
      // 07a: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)La/Kr; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: ldc2_w -4106358646634796824
      // 082: lload 1
      // 083: invokedynamic µ (Ljava/lang/Object;JJ)Z bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: ifeq 0a7
      // 08b: goto 098
      // 08e: ldc2_w -4106795292348336803
      // 091: lload 1
      // 092: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: athrow
      // 098: bipush 0
      // 099: goto 0a6
      // 09c: ldc2_w -4106795292348336803
      // 09f: lload 1
      // 0a0: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: athrow
      // 0a6: ireturn
      // 0a7: aload 5
      // 0a9: ldc2_w -4101222450158779705
      // 0ac: lload 1
      // 0ad: invokedynamic µ (Ljava/lang/Object;JJ)La/CNM; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: astore 6
      // 0b4: aload 6
      // 0b6: ldc2_w -4105794000289759078
      // 0b9: lload 1
      // 0ba: invokedynamic ï (JJ)La/CNM; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: if_acmpeq 107
      // 0c2: ldc2_w -4103195724762075012
      // 0c5: lload 1
      // 0c6: invokedynamic Ì (JJ)La/ia; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: ldc2_w -4105385145970326988
      // 0ce: lload 1
      // 0cf: invokedynamic µ (Ljava/lang/Object;JJ)La/CE3; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: aload 6
      // 0d6: ldc2_w -4104530796159536061
      // 0d9: lload 1
      // 0da: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: fconst_0
      // 0e0: fcmpl
      // 0e1: iload 4
      // 0e3: ifeq 104
      // 0e6: goto 0f3
      // 0e9: ldc2_w -4106795292348336803
      // 0ec: lload 1
      // 0ed: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: athrow
      // 0f3: ifle 107
      // 0f6: goto 103
      // 0f9: ldc2_w -4106795292348336803
      // 0fc: lload 1
      // 0fd: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: athrow
      // 103: bipush 1
      // 104: goto 108
      // 107: bipush 0
      // 108: ireturn
      // try (19 -> 26): 27 a/Pl
      // try (25 -> 34): 35 a/Pl
      // try (31 -> 53): 54 a/Pl
      // try (39 -> 59): 60 a/Pl
      // try (70 -> 89): 90 a/Pl
      // try (75 -> 95): 96 a/Pl
   }

   private double H(Object[] var1) {
      CEs var6 = (CEs)var1[3];
      long var3 = (Long)var1[4];
      wX var2 = (wX)var1[0];
      mz var7 = (mz)var1[2];
      var3 = a ^ var3;
      int var8 = (int)((var3 ^ 75963876795183L) >>> 48);
      long var9 = (var3 ^ 75963876795183L) << 16 >>> 16;
      Kr var11 = b<"µ">((i9)var1[1], b<"µ">(b<"ï">(7813871638593397993L, var3), 7814664484618425293L, var3), var2, 7815681141365132298L, var3);

      try {
         if (b<"µ">(var11, 7813756936522630043L, var3)) {
            return 0.0;
         }
      } catch (Pl var16) {
         throw b<"Ì">(var16, 7814582534452485678L, var3);
      }

      double var12 = 1.0 - b<"Ì">(var7, b<"µ">(var6, 7816523175678235083L, var3), b<"Ì">(var6, 7814915248608939254L, var3), (Function<y_, lz>)var5 -> {
         long var6x = ((long)var0 << 48 | var9 << 16 >>> 16) ^ a;
         return b<"µ">(var11, b<"µ">(var5, 6197905020753727181L, var6x), b<"µ">(var5, 6197465635331175198L, var6x), var2, 6198875614576986623L, var6x);
      }, 7816849457121978438L, var3);
      double var14 = b<"µ">(b<"Ì">(var2, 7811010706086459747L, var3), b<"µ">(var6, 7814743668733986011L, var3), 7816348383429914842L, var3) * 0.001;
      return Math.max(0.0, var12 - var14);
   }

   private CNH v(Object[] param1) {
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
      // 0b: pop
      // 0c: getstatic a/ON.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 116471475647745
      // 17: lxor
      // 18: dup2
      // 19: bipush 48
      // 1b: lushr
      // 1c: l2i
      // 1d: istore 4
      // 1f: dup2
      // 20: bipush 16
      // 22: lshl
      // 23: bipush 48
      // 25: lushr
      // 26: l2i
      // 27: istore 5
      // 29: dup2
      // 2a: bipush 32
      // 2c: lshl
      // 2d: bipush 32
      // 2f: lushr
      // 30: l2i
      // 31: istore 6
      // 33: pop2
      // 34: pop2
      // 35: ldc2_w 2742695304646548601
      // 38: lload 2
      // 39: invokedynamic Ì (JJ)Z bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: ldc2_w 2742984387328502869
      // 41: lload 2
      // 42: invokedynamic Ì (JJ)La/Nt; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: invokestatic a/zP.V ()La/Nt;
      // 4a: invokevirtual a/Nt.M (La/Nt;)La/Nt;
      // 4d: aload 0
      // 4e: getfield a/ON.K Ljava/util/function/Predicate;
      // 51: iload 4
      // 53: i2s
      // 54: iload 5
      // 56: i2s
      // 57: iload 6
      // 59: invokedynamic applyAsDouble (SSI)Ljava/util/function/ToDoubleFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)D, a/ON.lambda$findProtectItem$0 (SSILa/Pg;)D, (La/Pg;)D ]
      // 5e: ldc2_w 2745416815827093256
      // 61: lload 2
      // 62: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)La/C0c; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: astore 8
      // 69: istore 7
      // 6b: aload 8
      // 6d: iload 7
      // 6f: ifeq 92
      // 72: ifnonnull 90
      // 75: goto 82
      // 78: ldc2_w 2745095738919572548
      // 7b: lload 2
      // 7c: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: athrow
      // 82: aconst_null
      // 83: goto a4
      // 86: ldc2_w 2745095738919572548
      // 89: lload 2
      // 8a: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: athrow
      // 90: aload 8
      // 92: ldc2_w 2747735313063181961
      // 95: lload 2
      // 96: invokedynamic µ (Ljava/lang/Object;JJ)La/Pg; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: ldc2_w 2747186034643510499
      // 9e: lload 2
      // 9f: invokedynamic µ (Ljava/lang/Object;JJ)La/CNH; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: areturn
      // try (58 -> 62): 63 a/Pl
      // try (61 -> 69): 69 a/Pl
   }

   public static boolean u(Pg var0) {
      long var1 = a ^ 59156085072860L;
      boolean var3 = b<"Ì">(-5003227024889137017L, var1);

      Pg var10000;
      label33: {
         try {
            var10000 = var0;
            if (var3) {
               break label33;
            }

            if (var0 == null) {
               return false;
            }
         } catch (Pl var5) {
            throw b<"Ì">(var5, -4999300608273626942L, var1);
         }

         var10000 = var0;
      }

      try {
         boolean var6 = b<"Ì">(b<"µ">(var10000, -5000799099384055707L, var1), -4997488550968463932L, var1);
         if (var3) {
            return var6;
         }

         if (var6) {
            return true;
         }
      } catch (Pl var4) {
         throw b<"Ì">(var4, -4999300608273626942L, var1);
      }

      return false;
   }

   public static boolean T(CNH param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/ON.a J
      // 003: ldc2_w 28426528812868
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -5328235149168063385
      // 00b: lload 1
      // 00c: invokedynamic Ì (JJ)Z bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: ldc2_w -5329455143424441989
      // 014: lload 1
      // 015: invokedynamic Ì (JJ)La/ia; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: ldc2_w -5315297586264898030
      // 01d: lload 1
      // 01e: invokedynamic µ (Ljava/lang/Object;JJ)La/mE; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: aload 0
      // 024: ldc2_w -5332098569523625986
      // 027: lload 1
      // 028: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/CNM; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: astore 4
      // 02f: istore 3
      // 030: aload 4
      // 032: iload 3
      // 033: ifeq 054
      // 036: ifnonnull 052
      // 039: goto 046
      // 03c: ldc2_w -5330354846119902118
      // 03f: lload 1
      // 040: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: athrow
      // 046: bipush 0
      // 047: ireturn
      // 048: ldc2_w -5330354846119902118
      // 04b: lload 1
      // 04c: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: athrow
      // 052: aload 4
      // 054: ldc2_w -5331637510027742819
      // 057: lload 1
      // 058: invokedynamic ï (JJ)La/CNM; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: if_acmpeq 118
      // 060: ldc2_w -5329455143424441989
      // 063: lload 1
      // 064: invokedynamic Ì (JJ)La/ia; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: ldc2_w -5331769356253695181
      // 06c: lload 1
      // 06d: invokedynamic µ (Ljava/lang/Object;JJ)La/CE3; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: iload 3
      // 073: ifeq 0f3
      // 076: goto 083
      // 079: ldc2_w -5330354846119902118
      // 07c: lload 1
      // 07d: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: athrow
      // 083: aload 4
      // 085: ldc2_w -5329408292474086004
      // 088: lload 1
      // 089: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/i9; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: ldc2_w -5329455143424441989
      // 091: lload 1
      // 092: invokedynamic Ì (JJ)La/ia; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: ldc2_w -5331769356253695181
      // 09a: lload 1
      // 09b: invokedynamic µ (Ljava/lang/Object;JJ)La/CE3; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: ldc2_w -5315069819916411052
      // 0a3: lload 1
      // 0a4: invokedynamic µ (Ljava/lang/Object;JJ)La/bf; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: ldc2_w -5331212408014986639
      // 0ac: lload 1
      // 0ad: invokedynamic ï (JJ)La/wX; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: ldc2_w -5331453278323009922
      // 0b5: lload 1
      // 0b6: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)La/Kr; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: ldc2_w -5331077356250211857
      // 0be: lload 1
      // 0bf: invokedynamic µ (Ljava/lang/Object;JJ)Z bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: ifne 118
      // 0c7: goto 0d4
      // 0ca: ldc2_w -5330354846119902118
      // 0cd: lload 1
      // 0ce: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: athrow
      // 0d4: ldc2_w -5329455143424441989
      // 0d7: lload 1
      // 0d8: invokedynamic Ì (JJ)La/ia; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: ldc2_w -5331769356253695181
      // 0e0: lload 1
      // 0e1: invokedynamic µ (Ljava/lang/Object;JJ)La/CE3; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: goto 0f3
      // 0e9: ldc2_w -5330354846119902118
      // 0ec: lload 1
      // 0ed: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: athrow
      // 0f3: aload 4
      // 0f5: ldc2_w -5328115639638096572
      // 0f8: lload 1
      // 0f9: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: fconst_0
      // 0ff: fcmpl
      // 100: iload 3
      // 101: ifeq 115
      // 104: ifle 118
      // 107: goto 114
      // 10a: ldc2_w -5330354846119902118
      // 10d: lload 1
      // 10e: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: athrow
      // 114: bipush 1
      // 115: goto 119
      // 118: bipush 0
      // 119: ireturn
      // try (19 -> 23): 24 a/Pl
      // try (22 -> 30): 30 a/Pl
      // try (35 -> 47): 48 a/Pl
      // try (39 -> 75): 76 a/Pl
      // try (52 -> 86): 87 a/Pl
      // try (91 -> 100): 101 a/Pl
   }

   public static float a(CNH param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/ON.a J
      // 03: ldc2_w 36167134579475
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -3287659961802076088
      // 0b: lload 1
      // 0c: invokedynamic Ì (JJ)Z bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: ldc2_w -3287977411838368468
      // 14: lload 1
      // 15: invokedynamic Ì (JJ)La/ia; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: ldc2_w -3284394890944585147
      // 1d: lload 1
      // 1e: invokedynamic µ (Ljava/lang/Object;JJ)La/mE; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: aload 0
      // 24: ldc2_w -3289970081672488023
      // 27: lload 1
      // 28: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/CNM; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: astore 4
      // 2f: istore 3
      // 30: aload 4
      // 32: ifnull 5f
      // 35: ldc2_w -3287977411838368468
      // 38: lload 1
      // 39: invokedynamic Ì (JJ)La/ia; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: ldc2_w -3290168447153203356
      // 41: lload 1
      // 42: invokedynamic µ (Ljava/lang/Object;JJ)La/CE3; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: aload 4
      // 49: ldc2_w -3289454908382093037
      // 4c: lload 1
      // 4d: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: goto 60
      // 55: ldc2_w -3291568669608468467
      // 58: lload 1
      // 59: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: fconst_0
      // 60: ldc2_w -3291668781885932120
      // 63: lload 1
      // 64: invokedynamic Ì (JJ)Z bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: ifne 95
      // 6c: iload 3
      // 6d: ifeq 8b
      // 70: goto 7d
      // 73: ldc2_w -3291568669608468467
      // 76: lload 1
      // 77: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: athrow
      // 7d: bipush 0
      // 7e: goto 8c
      // 81: ldc2_w -3291568669608468467
      // 84: lload 1
      // 85: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: athrow
      // 8b: bipush 1
      // 8c: ldc2_w -3288337603296630096
      // 8f: lload 1
      // 90: invokedynamic Ì (ZJJ)V bsm=a/ON.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: freturn
      // try (19 -> 32): 32 a/Pl
      // try (37 -> 43): 44 a/Pl
      // try (41 -> 50): 50 a/Pl
   }

   public static void Y(boolean var0) {
      p = var0;
   }

   public static boolean e() {
      return p;
   }

   public static boolean o() {
      boolean var0 = e();
      return !var0;
   }

   static {
      long var11 = a ^ 136641088622898L;
      a();
      b<"Ì">(true, -4000279498002468719L, var11);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[6];
      int var3 = 0;
      String var4 = "\u0019#Là³ÍPsµ\bÅÎê³yí\u0086\r3r\u0018vÆðé§\u009dîMMIß";
      int var5 = "\u0019#Là³ÍPsµ\bÅÎê³yí\u0086\r3r\u0018vÆðé§\u009dîMMIß".length();
      byte var2 = 0;

      label23:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var14 = var6;
         var10001 = var3++;
         long var17 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var8 = var17;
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
            long var21 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var2 >= var5) {
                     b = var6;
                     c = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "Ïu bÊ±½Ñ\u00adXìs\u0005p*I";
                  var5 = "Ïu bÊ±½Ñ\u00adXìs\u0005p*I".length();
                  var2 = 0;
            }

            byte var16 = var2;
            var2 += 8;
            var7 = var4.substring(var16, var2).getBytes("ISO-8859-1");
            var14 = var6;
            var10001 = var3++;
            var17 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 687;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = c.get(var14);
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
      long var5 = b[var3];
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
      Object[] var9 = (Object[])d.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/ON", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = c.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/ON" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 21;
         case 1 -> 24;
         case 2 -> 48;
         case 3 -> 5;
         case 4 -> 63;
         case 5 -> 22;
         case 6 -> 13;
         case 7 -> 49;
         case 8 -> 19;
         case 9 -> 33;
         case 10 -> 45;
         case 11 -> 55;
         case 12 -> 47;
         case 13 -> 31;
         case 14 -> 57;
         case 15 -> 38;
         case 16 -> 56;
         case 17 -> 58;
         case 18 -> 35;
         case 19 -> 59;
         case 20 -> 41;
         case 21 -> 62;
         case 22 -> 20;
         case 23 -> 32;
         case 24 -> 42;
         case 25 -> 15;
         case 26 -> 61;
         case 27 -> 6;
         case 28 -> 44;
         case 29 -> 4;
         case 30 -> 0;
         case 31 -> 29;
         case 32 -> 16;
         case 33 -> 14;
         case 34 -> 8;
         case 35 -> 54;
         case 36 -> 34;
         case 37 -> 18;
         case 38 -> 25;
         case 39 -> 52;
         case 40 -> 7;
         case 41 -> 46;
         case 42 -> 1;
         case 43 -> 11;
         case 44 -> 53;
         case 45 -> 43;
         case 46 -> 27;
         case 47 -> 23;
         case 48 -> 28;
         case 49 -> 39;
         case 50 -> 36;
         case 51 -> 12;
         case 52 -> 17;
         case 53 -> 60;
         case 54 -> 3;
         case 55 -> 40;
         case 56 -> 37;
         case 57 -> 51;
         case 58 -> 26;
         case 59 -> 2;
         case 60 -> 30;
         case 61 -> 50;
         case 62 -> 10;
         default -> 9;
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
      e[0] = "Q\u0014F\\";
      e[1] = "+Tzw1H5\\`8yH/Vx\u007fpSoe~s{T\"Txs";
      e[2] = "./p\u0017>\u001a0'jXv\u001a*-r\u001f\u007f\u0001j\u001ai2\u007f\u001a&\"c0e\u0001':o\u0019~";
      e[3] = "k}W\no";
      e[4] = "\u0013F/\u0007";
      e[5] = "1>\u0011a";
      e[6] = "tM\u0012D";
      e[7] = boolean.class;
      f[7] = "java/lang/Boolean";
      e[8] = "\u000bf\u0015Y";
      e[9] = "jb\u0006|e";
      e[10] = "5_`0";
      e[11] = ">dm:";
      e[12] = "g]9\u0002";
      e[13] = double.class;
      f[13] = "java/lang/Double";
      e[14] = "P/i;";
      e[15] = "kPV]\n=\u000b";
      e[16] = "+_\"O";
      e[17] = int.class;
      f[17] = "java/lang/Integer";
      e[18] = "\"|2\u001e^";
      e[19] = "u~Xm";
      e[20] = "j\u0002Gy";
      e[21] = void.class;
      f[21] = "java/lang/Void";
      e[22] = "\u0002\u0002Ng";
      e[23] = "\u0004\u0018*7JEq8!8[\n\u00106*3_Pd";
      e[24] = "%\u001bTF3\";\u0013N\tQ><\u000e";
      e[25] = "iy!\u0006";
      e[26] = "5err";
      e[27] = "\ru]8";
      e[28] = "Q[|p";
      e[29] = "nOM\f\u0018";
      e[30] = "H P\u0007";
      e[31] = "w1Y\u001c\\";
      e[32] = "1\u001b\"UG\u0010D;)ZV_%5\"QR\u0005Q";
      e[33] = "\u000f \u0003H6";
      e[34] = "p$G]";
      e[35] = "eK&}";
      e[36] = "\r\u001c }";
      e[37] = "!$d\u000b";
      e[38] = "^\fB[";
      e[39] = "'\u000e\u001et";
      e[40] = "\b\u0002z\u0010";
      e[41] = "JeihQrTms'\u0019rNgk`\u0010i\u000eBjg\u001csIkq";
      e[42] = float.class;
      f[42] = "java/lang/Float";
      e[43] = "s\u0007\\!";
      e[44] = "9\u0000i!]+'\bsn\u0015+=\u0002k)\u001c0}#v\u0010\u0001;7\b|!\u0007;";
      e[45] = "\u0017\u0001P\u007f.4b![p?{\u0003/P{;!w";
      e[46] = "H}YHT";
      e[47] = "l\u0013\fK";
      e[48] = "`FMp";
      e[49] = "\\a0r";
      e[50] = "n\u0011U4";
      e[51] = "4\u0004'=";
      e[52] = "\u0010Oy7";
      e[53] = ")(f}";
      e[54] = "lno ";
      e[55] = "\"7N\u0004";
      e[56] = "?-V\u0000D!J\r]\u000fUn+\u0003V\u0004Q4_";
      e[57] = "9dppA$2ka? *9`ee";
      e[58] = "\u0013\u001en>LfQ]x:!>(]=,]kS\u001a`!Zj(\u0004?7H'X\tf`DW";
      e[59] = "Y`dn\"gRbg<D` iz0t|]bx3&\u001a\u001dz;#)$GklnD";
      e[60] = "CfV\u0015K6]=\u001aP{</}\u001b]\u00057_:A\u001dG[CfV\u0015K6]=\u001aP{";
      e[61] = "\bEElPAJ\u0006Sh=\u00133SOsE@^M\u0014?\u0000p_\u0006\u0011kR\u0013\n\u0003M`=\rLNT>\u0004\u001cOV\u0013\u000f\rNM\u0002Qr\u0006LIR,";
      e[62] = "\u001a\u0005!1<8@\u0006c!\f\u0019|\u0005g)}d\u0019\u001b)0=^";
      e[63] = "q*\u001et6f{}\u00197F|\u001c|\t|;i\"&\u0018+v\u0004q$R37<l$S<F";
      e[64] = "d\\\u00024#\u0014yK\u000b%ZI\u0015MJ.+\u0017{\u0018\n%=(d\\\u00024#\u0014yK\u000b%Z";
      e[65] = "s5\u0001\u001e\u001dzmnM[-N\u001f:\u001e\u001aU'r$EV\u0010\u0017.3C\bI'gm\u0003Z-";
      e[66] = "\t\u0016N\u0007\u0007l\\\u0013\u0012\fhueV\u0003\rXi\u0018]\u0001\u000e\n\u000f";
      e[67] = "{2@Ax4ei\f\u0004H\u0005\u0017`Y\u0007&=')\u0007Gt";
      e[68] = "\u0006FzZ\u0010%\u0018\u001d6\u001f \"jIe^Xx\u0007W>\u0012\u001dH\u0006FzZ\u0010%\u0018\u001d6\u001f ";
      e[69] = "xNP\u0018(4sLTHU$.p@_du8\u001a\u0017Z$ H";
      e[70] = "{\u000b\u0018{\u0005?,\u000eX.u4\u0015\u001dJ;\rex\u0003\u0011wHU";
      e[71] = "\u0014\u0001\u001c)\u0007^VB\n-j\u0016/\u0017\u00166\u0012_B\tMzWoCBH.\u0005\f\u0016G\u0014%j\u0002JJ\u000b;R\u001fJK\u0004J";
      e[72] = "l)c<\u000fH;/d)kJW)j6QHo/ixk";
      e[73] = "\u0004v)-5bA-)0V_~y3<.=\u0013ghpk\r\u0007e>p0p\fg=\"Vw\u0002+<{h3\u0001*o@-l\u001bv?#)\u007f\u0005|P<27\u0000i=,gd\u0018\u0015";
      e[74] = "u62\u001eA\u001a7u$\u001a,BNrj\u0017\u0010Pw-4G\u0014+2(a\u0003PF\"}2\u001b,";
      e[75] = "^\u000eKt\u001f{\u001cM]pr\neM\u0018f\u000ev\u001e\nEk\tweEG)\u001c.U\f\u0019iNJ";
      e[76] = "npK\u001a;],3]\u001eV\u0001U7HH+\u0001kmY\u001ffl";
      e[77] = ">mZdh\f6vA0\u0018%Lx^hw\u00077pEs#";
      e[78] = "CZ\u0013+~b\u0016\u001a\u0018=A~)\u0001Q$0mTPW |\fBQ\u0014+ q\u0013W\u0010gAg\u0012\u0014\u001b;<6\u0014\u0010WZ+<P\u001bU4~|[\rj";
      e[79] = "Xc\"utEB`a/IE<f\"!8\u0006Yxl8x<@gf;5QP25#I";
      e[80] = "\u000fb\"FHo\u0012u+W1\u0011~ aT\\j\u0002r DRS\u000fb\"FHo\u0012u+W1";
      e[81] = "\u0014CZ\u0003\u001f\rL\\^\u001eu\u0013%XH\u001b\u001b\u001eZL\u000e\u0001\u0004";
      e[82] = "pc\u00020\b4w6\u00015o\u0011\u0012;\u0005k\t0q<Ph\fW";
      e[83] = "jK\u001b\u0003\u0001E(\b\r\u0007l9Q]\u0011\u001c\u0014D<CJPQt=\bO\u0004\u0003\u0017h\r\u0013\u000flDoOO\u001d\u0011OmK\u001f`";
      e[84] = "\u000b8\u0013\u0003=D\t(E\u0002\u0003uh9\u0018\u001cr\u0010\u0006lX\u0017d/\u000e6\u0010\u00193IT5R\t\u0003";
      e[85] = "jQ8]\u0010yw\u0010<@.\u0003\u000b\b4\u0003Lps\u0011 GPI";
      e[86] = "\t;5e\u0011KKx#a|\u001d2|67\u0001\u0017\f&'`Lz";
      e[87] = "^\u0019bZA\u0016\u000b\u001c>Q.\u001b2L<BVE_Rg\u000e\u0013u";
      e[88] = "\u001dN3cV0\u001b\n5xSOZvjs\u0003/G\u0014/b\u000f7$On;Ru\u001c\u001do0T$$\u0007geS~G\u0011j8\bO\u001dO.fRw\u001e\b'bUO";
      e[89] = "\"\u001f\u0019\u0007J\\`\\\u000f\u0003'4\u0019\\J\u0015[Qb\u001b\u0017\u0018\\P\u0019UN\u001a\u001a\u0010d^L\u001eJm";
      e[90] = "\u0014i\u001fpWnA)\u0014fhA~i\u001cc\u0003~\u000f(XnU\u0000\u0014i\u001fpWnA)\u0014fh";
      e[91] = "#3OPd\u0000f\"CH\u0007-\u001e\u007f\u0010Z;\u0019' N\n?b#+\u0010Mj\\y:G\u0000\u0007";
      e[92] = "tGs,\u0001T6\u0004e(l4O\u0000p~\u0011\bqZa)\\e\"X+1\u001d]?X*>l";
      e[93] = "8u\u0006Xb`\"vE\u0002_G\\p\u0006\f.#9nH\u0015n\u0019:p@\u0014o\u007f`s\u0002\u0004_";
      e[94] = "s\u001e\u000e @s!\u001f\u0005&\u0011K:'\r&@tp\u001f_'Kr!";
      e[95] = "3C1Ip|fFmB\u001fu_\u0010<Tn 1E|_x\u001f";
      e[96] = "M\u0010\u000b^.?P\u0007\u0002OW\u007f<RHL::@\u0000\t\\4\u0003M\u0010\u000b^.?P\u0007\u0002OW";
      e[97] = "h\u000b>\u000b'jvPrN\u0017c\u0004Y'Myc4\u0010y\r+";
      e[98] = "S0v'\u001ac\u0012t{qd^czn.\u000fl\u0012;*#Y\u0012";
      e[99] = "GJ\u001cw?i\u0006\u000e\u0011!ASw\u0001\u001b\"/|GHEb}\u0018FU@r%(\u000f\u000b\u0000 A)\u0012\u000e\u0010xq`LNB\u001cqb\u0015[\u0000m0&\u0018\r~";
      e[100] = "`I\u0001@\u0003\u0010{P\\\u0001s&\u0000S\u0002U\u0015\\0NCQ\b";
      e[101] = "a\u0003\u0016=5\u0014>^FoQ\u0015\u0006]\u001c2,\t8\u0007\read";
      e[102] = "&2g?xMyo7m\u001cbA=d}d\r,#?1!=-2{y,P3i7<\u001cWq(v>r\u00021#`\u0001m\r%o6b{\u0000x4\u0007";
      e[103] = "\u0006\"\u001cogT\r \u0018?\u001aVr\u001c\bbcX\tr]\"hN6";
      e[104] = "snu\u0003h;n/q\u001eVi\u00126w^05y4g\b1\u000b";
      e[105] = ":TfM\nI=J>@4D\u0004\u001b1D\b@=Do\u0014\f";
      e[106] = "|RE\u000bJ@zQ\u000b1\u007fx\u007f\u0007F\\\u0016\u0004-FVR/A:VXT\u0015\u0019/Q\n1\u0015\u001d\u007fVX\u000e\u001eD*\u00067";
      e[107] = "]5.:([\b0r1G}1`p\"?\b\\~+nz8";
      e[108] = "\bA\u0012\u0014Ns_DRA>|\r;R\u0018Z'WXD\u0015\u0007|f";
      e[109] = "\u0010w\u0001NI\u0001\r`\b_0^ab\u0003\u001c\fM\u000b5\u0006\\Y=";
      e[110] = "\u00070,\u001eU*Es:\u001a8r<v!\u001f\u0001bR27\u0003\u0001\u001b\u0000.'DAuD8;D8";
      e[111] = "\u0006Wa\u0005@Q\f\u0000fF0zk\u0001v\rM^U[gZ\u00003";
      e[112] = "?\u001c)Rr\u000e(\u0007t\t\u0014E7g!\u000ehM\u007f\n?U$\bO";
      e[113] = "i\u0011w\fFLwJ;Ivd\u0005CnJ\u0018E5\n0\nJ!";
      e[114] = "u6m$\u001e~rcn!yb\u0017h0<I nr3\u007f\u0013\u001d";
      e[115] = "\u0012ak3\u000bQWpg+hj/-49TH\u0016rjiP3";
      e[116] = "\"3\u0010E*T`p\u0006AG\u0018\u0019t\u000bH'\u0006{1\u001aD?e$#H[*[~2\u001f\u0016G";
      e[117] = "xo\u0018@5R<l\u0019\u0013\u000e\u0003\u0002n\u001a\u0013d\noi\u001e\u0017blxo\u0018@5R<l\u0019\u0013\u000e";
      e[118] = "M\u0010l\u0001(\u0013\nR}\u0005V\nS+-\u0004h\u0002V\u001bdZ(P2";
      e[119] = "sT\u0002\u0019\u007f='QV\u0002\u000f\"\u0017P\\\u00033$.\u000f\u0002S7_r\u0010\t\u00185:l^\u0010X\u000f";
      e[120] = "+\u0017\u001fD+{2\u0003[X\u0012NIOUHr`+\nDDj\u0003";
      e[121] = "Y\u0007\u0015im:^R\u0016l\n\u001b;\u0004\u0012>h;UX\u0019f;5;";
      e[122] = "\u0014:jR{\u007f\u0003!7\t\u001d4_Ab\u000ea<T,|U-yd";
      e[123] = "&>*~4!s~!h\u000b\"Ldcvzp\"1#}l";
      e[124] = "=1;%Y\u0016 &24 RL8$%OZ70?>\u001b*=1;%Y\u0016 &24 ";
      e[125] = "G\r\"{fN\f\t/3\u0001\b[0*5e\u0003\rU4{|C";
      e[126] = "'\u0010Y\u0000\n;}\u0013\u001b\u0010:6A\fX\u0003@7>\u0017\u0010\u0010@]+E\u0018\r\u00053~\u0005\u0013\u001b::\"\u0015_\u0018Je\u007fE\r|";
      e[127] = "9\r_B/MlMTT\u0010dS\r\\Q{]\"L\u0018\\-#8\u0006XBq^i\u0000\\\u000e\u0010IcDW\f~\u001c#OA3";
      e[128] = "\u0004Ekc\u00123F\u0006}g\u007f^?\u00013jCy\u0006^m:G\u0002\u0002U3}\u0012<XDd0\u007f";
      e[129] = "nK\u0006M\"\u007ftHE\u0017\u001f~\nRA\u0002eluI\t\u0011e\u0006";
      e[130] = "JtosVOT/#6fM&{pw\u001e\u0012Ke+;[";
      e[131] = "U7\u0001@\u0006$\t<Y\u0013\bJ\"\r\u000e\u0013\u000ev\u00174QM^rl0BL\u0004)\u000euS@\u001cJ";
      e[132] = "\r/m\u0005@5\nzn\u0000'\u001foqj\fW&\r%oXLV";
      e[133] = "~\t\u0000=\u0003o$\nB-3i\u0018QRpNd&\u000bC'\u0003\t";
      e[134] = "zxEn!LqzA>\\j\u0001F\u0005b6\r1\u007fZ<f\tJ";
      e[135] = "s(t\fxe1kb\b\u0015*Hk'\u001eih3,z\u0013niHl,\u0005)/q3rU-T";
      e[136] = "1-\u001c_\u000bYdm\u0017I4o[wUWE\b5\"\u0015\\S7";
      e[137] = ")(n<gH{)e:6pq\u0011m:gO*)?;lI{";
      e[138] = "<\u001ay\na\u0012~Yo\u000e\fl\u0007\fs\u0015t\u0013j\u0012(Y1#kY-\rc@>\\q\u0006\f\u001a<\u0011}PpH}\u0001si<\u001dy]m\u00147\u001f}\r\u0010";
      e[139] = "G$C\u0002O6L}\u0016R l}|\b\u0006@j\u001f9\u0019\nX\t";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, ON.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  e[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(4040952516264412L, 0L);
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
      Object var5 = e[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(4040952516264412L, 0L);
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
                  e[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(4040952516264412L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'E' && var8 != 252 && var8 != 239 && var8 != 'a') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 181) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 204) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'E') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 252) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 239) {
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
         throw new RuntimeException("a/ON" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
