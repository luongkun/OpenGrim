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
import java.util.function.BooleanSupplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class dX implements Ct {
   private final Object V;
   private final BooleanSupplier d;
   private boolean C;
   private boolean h;
   private static final long a = odd.oz(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[7];
   private static final String[] g = new String[7];

   dX(Object var1, BooleanSupplier var2) {
      this.V = var1;
      this.d = var2;
   }

   @Override
   public boolean y(wn var1) {
      return Tk.N(Tk::K);
   }

   @Override
   public mz l(wn param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/dX.a J
      // 03: ldc2_w 119516951004672
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -4964969399452705539
      // 0b: lload 2
      // 0c: invokedynamic ª (JJ)[Ljava/lang/String; bsm=a/dX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 4
      // 16: ifnonnull 3a
      // 19: getfield a/dX.h Z
      // 1c: ifne 56
      // 1f: goto 2c
      // 22: ldc2_w -4965153538887472649
      // 25: lload 2
      // 26: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/dX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: aload 0
      // 2d: goto 3a
      // 30: ldc2_w -4965153538887472649
      // 33: lload 2
      // 34: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/dX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: getfield a/dX.d Ljava/util/function/BooleanSupplier;
      // 3d: invokeinterface java/util/function/BooleanSupplier.getAsBoolean ()Z 1
      // 42: ifeq 56
      // 45: aload 1
      // 46: invokevirtual a/wn.BY ()La/mz;
      // 49: goto 57
      // 4c: ldc2_w -4965153538887472649
      // 4f: lload 2
      // 50: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/dX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: aconst_null
      // 57: areturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 19): 20 a/Pl
      // try (24 -> 30): 30 a/Pl
   }

   @Override
   public boolean t(wn param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/dX.a J
      // 003: ldc2_w 14086710388408
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 29328037788361
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 97929227363061
      // 014: lxor
      // 015: lstore 6
      // 017: pop2
      // 018: ldc2_w 1990734933426535493
      // 01b: lload 2
      // 01c: invokedynamic ª (JJ)[Ljava/lang/String; bsm=a/dX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: astore 8
      // 023: aload 0
      // 024: aload 8
      // 026: ifnonnull 04a
      // 029: getfield a/dX.h Z
      // 02c: ifeq 04f
      // 02f: goto 03c
      // 032: ldc2_w 1990691457394018639
      // 035: lload 2
      // 036: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/dX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: athrow
      // 03c: aload 0
      // 03d: goto 04a
      // 040: ldc2_w 1990691457394018639
      // 043: lload 2
      // 044: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/dX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: athrow
      // 04a: invokevirtual a/dX.S ()V
      // 04d: bipush 0
      // 04e: ireturn
      // 04f: invokestatic a/_P.I ()La/t6;
      // 052: astore 9
      // 054: aload 9
      // 056: aload 0
      // 057: getfield a/dX.V Ljava/lang/Object;
      // 05a: invokevirtual a/t6.v (Ljava/lang/Object;)Z
      // 05d: aload 8
      // 05f: ifnonnull 0a0
      // 062: ifne 090
      // 065: goto 072
      // 068: ldc2_w 1990691457394018639
      // 06b: lload 2
      // 06c: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/dX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: athrow
      // 072: aload 0
      // 073: lload 6
      // 075: bipush 1
      // 076: anewarray 4
      // 079: dup_x2
      // 07a: dup_x2
      // 07b: pop
      // 07c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 07f: bipush 0
      // 080: swap
      // 081: aastore
      // 082: invokevirtual a/dX.j ([Ljava/lang/Object;)Z
      // 085: ireturn
      // 086: ldc2_w 1990691457394018639
      // 089: lload 2
      // 08a: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/dX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: athrow
      // 090: getstatic a/an.L La/mx;
      // 093: invokeinterface a/mx.B ()La/z1; 1
      // 098: invokeinterface a/z1.N ()La/Pg; 1
      // 09d: invokestatic a/Tk.K (La/Pg;)Z
      // 0a0: aload 8
      // 0a2: ifnonnull 0ca
      // 0a5: ifne 0c1
      // 0a8: goto 0b5
      // 0ab: ldc2_w 1990691457394018639
      // 0ae: lload 2
      // 0af: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/dX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: athrow
      // 0b5: bipush 0
      // 0b6: ireturn
      // 0b7: ldc2_w 1990691457394018639
      // 0ba: lload 2
      // 0bb: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/dX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: athrow
      // 0c1: aload 0
      // 0c2: getfield a/dX.d Ljava/util/function/BooleanSupplier;
      // 0c5: invokeinterface java/util/function/BooleanSupplier.getAsBoolean ()Z 1
      // 0ca: aload 8
      // 0cc: ifnonnull 128
      // 0cf: ifeq 11a
      // 0d2: goto 0df
      // 0d5: ldc2_w 1990691457394018639
      // 0d8: lload 2
      // 0d9: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/dX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: athrow
      // 0df: aload 0
      // 0e0: aload 8
      // 0e2: ifnonnull 133
      // 0e5: goto 0f2
      // 0e8: ldc2_w 1990691457394018639
      // 0eb: lload 2
      // 0ec: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/dX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: athrow
      // 0f2: aload 1
      // 0f3: lload 4
      // 0f5: bipush 2
      // 0f6: anewarray 4
      // 0f9: dup_x2
      // 0fa: dup_x2
      // 0fb: pop
      // 0fc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ff: bipush 1
      // 100: swap
      // 101: aastore
      // 102: dup_x1
      // 103: swap
      // 104: bipush 0
      // 105: swap
      // 106: aastore
      // 107: invokevirtual a/dX.a ([Ljava/lang/Object;)Z
      // 10a: ifne 129
      // 10d: goto 11a
      // 110: ldc2_w 1990691457394018639
      // 113: lload 2
      // 114: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/dX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: athrow
      // 11a: bipush 1
      // 11b: goto 128
      // 11e: ldc2_w 1990691457394018639
      // 121: lload 2
      // 122: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/dX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: athrow
      // 128: ireturn
      // 129: aload 9
      // 12b: aload 0
      // 12c: getfield a/dX.V Ljava/lang/Object;
      // 12f: invokevirtual a/t6.j (Ljava/lang/Object;)V
      // 132: aload 0
      // 133: sipush 22604
      // 136: ldc2_w 7480937623937139657
      // 139: lload 2
      // 13a: lxor
      // 13b: invokedynamic e (IJ)I bsm=a/dX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: putfield a/dX.h Z
      // 143: bipush 1
      // 144: ireturn
      // try (18 -> 23): 24 a/Pl
      // try (21 -> 29): 30 a/Pl
      // try (39 -> 46): 47 a/Pl
      // try (45 -> 64): 64 a/Pl
      // try (72 -> 75): 76 a/Pl
      // try (74 -> 82): 82 a/Pl
      // try (89 -> 92): 93 a/Pl
      // try (91 -> 100): 101 a/Pl
      // try (97 -> 123): 124 a/Pl
      // try (105 -> 129): 130 a/Pl
   }

   @Override
   public boolean B() {
      return true;
   }

   @Override
   public void S() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/dX.a J
      // 03: ldc2_w 124381722002431
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 4532871993449273602
      // 0b: lload 1
      // 0c: invokedynamic ª (JJ)[Ljava/lang/String; bsm=a/dX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 53
      // 17: getfield a/dX.C Z
      // 1a: ifeq 41
      // 1d: goto 2a
      // 20: ldc2_w 4532633904362105864
      // 23: lload 1
      // 24: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/dX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: invokestatic a/_P.I ()La/t6;
      // 2d: aload 0
      // 2e: getfield a/dX.V Ljava/lang/Object;
      // 31: invokevirtual a/t6.j (Ljava/lang/Object;)V
      // 34: goto 41
      // 37: ldc2_w 4532633904362105864
      // 3a: lload 1
      // 3b: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/dX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: aload 0
      // 42: sipush 17283
      // 45: ldc2_w 3486406673593335104
      // 48: lload 1
      // 49: lxor
      // 4a: invokedynamic e (IJ)I bsm=a/dX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: putfield a/dX.C Z
      // 52: aload 0
      // 53: sipush 17283
      // 56: ldc2_w 3486406673593335104
      // 59: lload 1
      // 5a: lxor
      // 5b: invokedynamic e (IJ)I bsm=a/dX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: putfield a/dX.h Z
      // 63: return
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 22): 23 a/Pl
   }

   private boolean j(Object[] param1) {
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
      // 0c: getstatic a/dX.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 309881537211163561
      // 15: lload 2
      // 16: invokedynamic ª (JJ)[Ljava/lang/String; bsm=a/dX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 4
      // 1f: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/Tk.K (La/Pg;)Z, (La/Pg;)Z ]
      // 24: aload 0
      // 25: getfield a/dX.V Ljava/lang/Object;
      // 28: invokestatic a/Tk.u (Ljava/lang/Object;)Ljava/util/function/Predicate;
      // 2b: invokestatic a/Tk.a (Ljava/util/function/Predicate;Ljava/util/function/Predicate;)La/M3;
      // 2e: astore 5
      // 30: ifnonnull 78
      // 33: aload 5
      // 35: ifnonnull 51
      // 38: goto 45
      // 3b: ldc2_w 309677550631982755
      // 3e: lload 2
      // 3f: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/dX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: bipush 0
      // 46: ireturn
      // 47: ldc2_w 309677550631982755
      // 4a: lload 2
      // 4b: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/dX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: aload 0
      // 52: sipush 22604
      // 55: ldc2_w 7480980771664419877
      // 58: lload 2
      // 59: lxor
      // 5a: invokedynamic e (IJ)I bsm=a/dX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: putfield a/dX.C Z
      // 62: invokestatic a/_P.I ()La/t6;
      // 65: aload 0
      // 66: getfield a/dX.V Ljava/lang/Object;
      // 69: aload 5
      // 6b: invokestatic a/Lf.s (La/M3;)La/RK;
      // 6e: invokevirtual a/RK.f ()La/Lf;
      // 71: getstatic a/Priority.CRITICAL La/Priority;
      // 74: invokevirtual a/t6.C (Ljava/lang/Object;La/Lf;La/Priority;)Z
      // 77: pop
      // 78: bipush 1
      // 79: ireturn
      // try (23 -> 26): 27 a/Pl
      // try (24 -> 33): 33 a/Pl
   }

   private boolean a(Object[] param1) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/dX.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 6661008710051380117
      // 15: lload 2
      // 16: invokedynamic ª (JJ)[Ljava/lang/String; bsm=a/dX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: getstatic a/an.L La/mx;
      // 1e: invokeinterface a/mx.B ()La/z1; 1
      // 23: getstatic a/an.L La/mx;
      // 26: invokeinterface a/mx.B ()La/z1; 1
      // 2b: invokeinterface a/z1.N ()La/Pg; 1
      // 30: invokestatic a/_P.n ()La/ER;
      // 33: invokevirtual a/ER.y ()La/TU;
      // 36: invokestatic a/it.m (La/zr;La/Pg;La/TU;)La/DB;
      // 39: astore 6
      // 3b: astore 5
      // 3d: aload 6
      // 3f: ifnonnull 4e
      // 42: bipush 0
      // 43: ireturn
      // 44: ldc2_w 6660948832091393695
      // 47: lload 2
      // 48: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/dX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: getstatic a/an.L La/mx;
      // 51: invokeinterface a/mx.j ()La/CE2; 1
      // 56: getstatic a/an.L La/mx;
      // 59: invokeinterface a/mx.B ()La/z1; 1
      // 5e: aload 6
      // 60: invokestatic a/_0.x (La/il;La/SI;La/DB;)La/_0;
      // 63: bipush 1
      // 64: invokevirtual a/_0.L (Z)La/_0;
      // 67: astore 7
      // 69: aload 7
      // 6b: invokestatic a/tK.r (La/_0;)La/K4;
      // 6e: invokevirtual a/K4.iL ()La/la;
      // 71: astore 8
      // 73: aload 8
      // 75: aload 5
      // 77: ifnonnull 9c
      // 7a: instanceof a/lh
      // 7d: ifeq d0
      // 80: goto 8d
      // 83: ldc2_w 6660948832091393695
      // 86: lload 2
      // 87: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/dX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: athrow
      // 8d: aload 8
      // 8f: goto 9c
      // 92: ldc2_w 6660948832091393695
      // 95: lload 2
      // 96: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/dX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: athrow
      // 9c: checkcast a/lh
      // 9f: astore 9
      // a1: aload 1
      // a2: bipush 0
      // a3: aaload
      // a4: checkcast a/wn
      // a7: invokevirtual a/wn.Pi ()La/wX;
      // aa: invokestatic a/eF.g (La/wX;)Ljava/util/List;
      // ad: aload 9
      // af: invokevirtual a/lh.L ()La/SI;
      // b2: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // b7: aload 5
      // b9: ifnonnull cd
      // bc: ifeq d0
      // bf: goto cc
      // c2: ldc2_w 6660948832091393695
      // c5: lload 2
      // c6: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/dX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cb: athrow
      // cc: bipush 1
      // cd: goto d1
      // d0: bipush 0
      // d1: ireturn
      // try (25 -> 29): 29 a/Pl
      // try (46 -> 51): 52 a/Pl
      // try (49 -> 57): 58 a/Pl
      // try (64 -> 76): 77 a/Pl
   }

   static {
      a();
      long var0 = a ^ 40897329113440L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[2];
      int var5 = 0;
      String var6 = "\u009dþ¢-=\u009fJÐ~B\u0002®\u001cÙ\u009f\u0007";
      int var7 = "\u009dþ¢-=\u009fJÐ~B\u0002®\u001cÙ\u009f\u0007".length();
      byte var4 = 0;

      do {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         var10001 = var5++;
         long var10 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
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
         long var10004 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var14 = -1;
         var8[var10001] = var10004;
      } while (var4 < var7);

      b = var8;
      c = new ConcurrentHashMap();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 37;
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
      Object[] var9 = (Object[])e.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/dX", var15);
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
         throw new RuntimeException("a/dX" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 53;
         case 1 -> 27;
         case 2 -> 15;
         case 3 -> 57;
         case 4 -> 58;
         case 5 -> 42;
         case 6 -> 6;
         case 7 -> 52;
         case 8 -> 44;
         case 9 -> 40;
         case 10 -> 45;
         case 11 -> 59;
         case 12 -> 30;
         case 13 -> 35;
         case 14 -> 46;
         case 15 -> 36;
         case 16 -> 61;
         case 17 -> 0;
         case 18 -> 48;
         case 19 -> 5;
         case 20 -> 1;
         case 21 -> 62;
         case 22 -> 7;
         case 23 -> 54;
         case 24 -> 47;
         case 25 -> 10;
         case 26 -> 4;
         case 27 -> 51;
         case 28 -> 19;
         case 29 -> 31;
         case 30 -> 55;
         case 31 -> 63;
         case 32 -> 21;
         case 33 -> 28;
         case 34 -> 14;
         case 35 -> 2;
         case 36 -> 60;
         case 37 -> 38;
         case 38 -> 22;
         case 39 -> 13;
         case 40 -> 23;
         case 41 -> 12;
         case 42 -> 49;
         case 43 -> 9;
         case 44 -> 3;
         case 45 -> 18;
         case 46 -> 8;
         case 47 -> 34;
         case 48 -> 37;
         case 49 -> 41;
         case 50 -> 43;
         case 51 -> 16;
         case 52 -> 24;
         case 53 -> 33;
         case 54 -> 29;
         case 55 -> 20;
         case 56 -> 26;
         case 57 -> 56;
         case 58 -> 11;
         case 59 -> 50;
         case 60 -> 39;
         case 61 -> 25;
         case 62 -> 17;
         default -> 32;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      f[0] = "W\u0006hf";
      f[1] = "K\u0005@\u001b";
      f[2] = "Y&,\u0005";
      f[3] = "lB-0WQ\u0019b&?F\u001edz58OW\f";
      f[4] = "@K{Z\u0004fKDj\u0015eh@OnO";
      f[5] = "X\u0016\u001ctoR\\B\\\u000ezl^KU?x\u0014\u0002\u0017\b5\u0013U^K]ek\t\u0002\u0016W\u000e";
      f[6] = "\u0017gh \u001d3Lee!%\u0005.?d8O+J:3*UJ";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, dX.class.getClassLoader());
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  f[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(323897018345778L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(323897018345778L, 0L);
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
                  f[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(323897018345778L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 240 && var8 != 'B' && var8 != 's' && var8 != 'g') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'O') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 170) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 240) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'B') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 's') {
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
         throw new RuntimeException("a/dX" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
