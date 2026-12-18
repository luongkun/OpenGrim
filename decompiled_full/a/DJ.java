package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;

public class DJ {
   private mK L;
   private static AY[] V;
   private static final long a = odd.Qj(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[53];
   private static final String[] c = new String[53];

   public boolean R(F_ param1, He param2, boolean param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/DJ.a J
      // 03: ldc2_w 17285627903406
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w -561876469081508928
      // 0c: lload 4
      // 0e: invokedynamic T (JJ)[La/AY; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 6
      // 15: aload 0
      // 16: ldc2_w -560321081059746136
      // 19: lload 4
      // 1b: invokedynamic o (Ljava/lang/Object;JJ)Z bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: aload 6
      // 22: ifnull 91
      // 25: ifeq 90
      // 28: goto 36
      // 2b: ldc2_w -560734199385797588
      // 2e: lload 4
      // 30: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: ldc2_w -560348763526695951
      // 3a: lload 4
      // 3c: invokedynamic o (Ljava/lang/Object;JJ)La/wX; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: ldc2_w -560258715644815747
      // 44: lload 4
      // 46: invokedynamic T (Ljava/lang/Object;JJ)La/jF; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: aload 1
      // 4c: ldc2_w -561091951361229518
      // 4f: lload 4
      // 51: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)La/jF; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: iload 3
      // 57: ldc2_w -561414047326970874
      // 5a: lload 4
      // 5c: invokedynamic o (Ljava/lang/Object;ZJJ)La/jF; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: aload 2
      // 62: ldc2_w -561151098811077007
      // 65: lload 4
      // 67: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)La/jF; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: aload 0
      // 6d: getfield a/DJ.L La/mK;
      // 70: ldc2_w -560819036304527159
      // 73: lload 4
      // 75: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)La/jF; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: ldc2_w -561208708938245507
      // 7d: lload 4
      // 7f: invokedynamic o (Ljava/lang/Object;JJ)Z bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: ireturn
      // 85: ldc2_w -560734199385797588
      // 88: lload 4
      // 8a: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: athrow
      // 90: bipush 0
      // 91: ireturn
      // try (8 -> 15): 16 a/Pl
      // try (14 -> 48): 48 a/Pl
   }

   public void f(F_ param1, He param2, boolean param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/DJ.a J
      // 03: ldc2_w 13314122448735
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w -377506358846361295
      // 0c: lload 4
      // 0e: invokedynamic T (JJ)[La/AY; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 6
      // 15: aload 0
      // 16: aload 6
      // 18: ifnull 45
      // 1b: ldc2_w -375956760433173415
      // 1e: lload 4
      // 20: invokedynamic o (Ljava/lang/Object;JJ)Z bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: ifeq b0
      // 28: goto 36
      // 2b: ldc2_w -376370990624649507
      // 2e: lload 4
      // 30: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: goto 45
      // 3a: ldc2_w -376370990624649507
      // 3d: lload 4
      // 3f: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: ldc2_w -375981953434423040
      // 48: lload 4
      // 4a: invokedynamic o (Ljava/lang/Object;JJ)La/wX; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: ldc2_w -375896594583612276
      // 52: lload 4
      // 54: invokedynamic T (Ljava/lang/Object;JJ)La/jF; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: aload 1
      // 5a: ldc2_w -376162218154885181
      // 5d: lload 4
      // 5f: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)La/jF; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: iload 3
      // 65: ldc2_w -377045328658604297
      // 68: lload 4
      // 6a: invokedynamic o (Ljava/lang/Object;ZJJ)La/jF; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/DJ.lambda$refresh$0 (La/i9;)Z, (La/i9;)Z ]
      // 74: ldc2_w -377607610064469538
      // 77: lload 4
      // 79: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)La/jF; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: aload 2
      // 7f: ldc2_w -376218042373788544
      // 82: lload 4
      // 84: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)La/jF; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: aload 0
      // 8a: getfield a/DJ.L La/mK;
      // 8d: ldc2_w -376453343436426696
      // 90: lload 4
      // 92: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)La/jF; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: ldc2_w -375570574058890640
      // 9a: lload 4
      // 9c: invokedynamic o (Ljava/lang/Object;JJ)La/mK; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: astore 7
      // a3: aload 0
      // a4: aload 7
      // a6: ldc2_w -376813780568864448
      // a9: lload 4
      // ab: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0: return
      // try (8 -> 15): 16 a/Pl
      // try (11 -> 21): 22 a/Pl
   }

   public boolean X() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/DJ.a J
      // 03: ldc2_w 126036176839108
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -6604056830080995414
      // 0b: lload 1
      // 0c: invokedynamic T (JJ)[La/AY; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: ldc2_w -6606598424371973948
      // 15: lload 1
      // 16: invokedynamic H (JJ)La/mx; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 3
      // 1c: ifnull 51
      // 1f: ldc2_w -6602329314784150454
      // 22: lload 1
      // 23: invokedynamic o (Ljava/lang/Object;JJ)La/z1; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: ifnonnull 48
      // 2b: goto 38
      // 2e: ldc2_w -6602943156008054714
      // 31: lload 1
      // 32: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: ldc2_w 4.5
      // 3b: goto 65
      // 3e: ldc2_w -6602943156008054714
      // 41: lload 1
      // 42: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: ldc2_w -6606598424371973948
      // 4b: lload 1
      // 4c: invokedynamic H (JJ)La/mx; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: ldc2_w -6602329314784150454
      // 54: lload 1
      // 55: invokedynamic o (Ljava/lang/Object;JJ)La/z1; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: ldc2_w -6604002689202360184
      // 5d: lload 1
      // 5e: invokedynamic o (Ljava/lang/Object;JJ)D bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: d2f
      // 64: f2d
      // 65: dstore 4
      // 67: aload 0
      // 68: dload 4
      // 6a: ldc2_w -6603037013150173157
      // 6d: lload 1
      // 6e: invokedynamic o (Ljava/lang/Object;DJJ)Z bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: ireturn
      // try (8 -> 17): 18 a/Pl
      // try (13 -> 24): 24 a/Pl
   }

   public boolean j(double param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/DJ.a J
      // 03: ldc2_w 60645557387279
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 84310286345712
      // 0d: lxor
      // 0e: lstore 5
      // 10: pop2
      // 11: ldc2_w -4210046770041008543
      // 14: lload 3
      // 15: invokedynamic T (JJ)[La/AY; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: astore 7
      // 1c: aload 0
      // 1d: aload 7
      // 1f: ifnull 49
      // 22: ldc2_w -4208492481637555447
      // 25: lload 3
      // 26: invokedynamic o (Ljava/lang/Object;JJ)Z bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: ifeq 7e
      // 2e: goto 3b
      // 31: ldc2_w -4208922093873499763
      // 34: lload 3
      // 35: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: aload 0
      // 3c: goto 49
      // 3f: ldc2_w -4208922093873499763
      // 42: lload 3
      // 43: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: lload 5
      // 4b: bipush 1
      // 4c: anewarray 4
      // 4f: dup_x2
      // 50: dup_x2
      // 51: pop
      // 52: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 55: bipush 0
      // 56: swap
      // 57: aastore
      // 58: ldc2_w -4210262868486224897
      // 5b: lload 3
      // 5c: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)La/W5; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: dload 1
      // 62: invokestatic a/F2.P (La/W5;D)Z
      // 65: aload 7
      // 67: ifnull 7b
      // 6a: ifeq 7e
      // 6d: goto 7a
      // 70: ldc2_w -4208922093873499763
      // 73: lload 3
      // 74: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: athrow
      // 7a: bipush 1
      // 7b: goto 7f
      // 7e: bipush 0
      // 7f: ireturn
      // try (14 -> 21): 22 a/Pl
      // try (17 -> 27): 28 a/Pl
      // try (32 -> 50): 51 a/Pl
   }

   public boolean B(mz param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/DJ.a J
      // 03: ldc2_w 125714885098980
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 10790692018203
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -5153897280614780022
      // 14: lload 2
      // 15: invokedynamic T (JJ)[La/AY; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: astore 6
      // 1c: aload 0
      // 1d: aload 6
      // 1f: ifnull 49
      // 22: ldc2_w -5155729745595261214
      // 25: lload 2
      // 26: invokedynamic o (Ljava/lang/Object;JJ)Z bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: ifeq 84
      // 2e: goto 3b
      // 31: ldc2_w -5152783342921970586
      // 34: lload 2
      // 35: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: aload 0
      // 3c: goto 49
      // 3f: ldc2_w -5152783342921970586
      // 42: lload 2
      // 43: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: lload 4
      // 4b: bipush 1
      // 4c: anewarray 4
      // 4f: dup_x2
      // 50: dup_x2
      // 51: pop
      // 52: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 55: bipush 0
      // 56: swap
      // 57: aastore
      // 58: ldc2_w -5153981353810002412
      // 5b: lload 2
      // 5c: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)La/W5; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: aload 1
      // 62: ldc2_w -5154247230960112770
      // 65: lload 2
      // 66: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: aload 6
      // 6d: ifnull 81
      // 70: ifeq 84
      // 73: goto 80
      // 76: ldc2_w -5152783342921970586
      // 79: lload 2
      // 7a: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: athrow
      // 80: bipush 1
      // 81: goto 85
      // 84: bipush 0
      // 85: ireturn
      // try (14 -> 21): 22 a/Pl
      // try (17 -> 27): 28 a/Pl
      // try (32 -> 52): 53 a/Pl
   }

   public void w(mK var1) {
      long var2 = a ^ 129258150458624L;

      try {
         if (var1 == null) {
            a<"o">(this, 8114000719822006642L, var2);
            return;
         }
      } catch (Pl var4) {
         throw a<"T">(var4, 8113697626016433282L, var2);
      }

      this.L = var1;
   }

   public void h(lz var1) {
      long var2 = a ^ 6988417729147L;

      DJ var10000;
      mK var10001;
      label17: {
         try {
            var10000 = this;
            if (var1 == null) {
               var10001 = null;
               break label17;
            }
         } catch (Pl var4) {
            throw a<"T">(var4, 568252713078338553L, var2);
         }

         var10001 = new mK(a<"o">(var1, 568143691471365506L, var2), var1);
      }

      var10000.L = var10001;
   }

   public void n() {
      this.L = null;
   }

   public boolean h() {
      try {
         if (this.L != null) {
            return true;
         }
      } catch (Pl var1) {
         throw a(var1);
      }

      return false;
   }

   public void P() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/DJ.a J
      // 03: ldc2_w 89010442881734
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 5718321488489039016
      // 0b: lload 1
      // 0c: invokedynamic T (JJ)[La/AY; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: ldc2_w 5715780312756116422
      // 15: lload 1
      // 16: invokedynamic H (JJ)La/mx; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 3
      // 1c: ifnull 51
      // 1f: ldc2_w 5718993378133972808
      // 22: lload 1
      // 23: invokedynamic o (Ljava/lang/Object;JJ)La/z1; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: ifnonnull 48
      // 2b: goto 38
      // 2e: ldc2_w 5719431320578554692
      // 31: lload 1
      // 32: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: ldc_w 4.5
      // 3b: goto 64
      // 3e: ldc2_w 5719431320578554692
      // 41: lload 1
      // 42: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: ldc2_w 5715780312756116422
      // 4b: lload 1
      // 4c: invokedynamic H (JJ)La/mx; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: ldc2_w 5718993378133972808
      // 54: lload 1
      // 55: invokedynamic o (Ljava/lang/Object;JJ)La/z1; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: ldc2_w 5718442183900961674
      // 5d: lload 1
      // 5e: invokedynamic o (Ljava/lang/Object;JJ)D bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: d2f
      // 64: fstore 4
      // 66: aload 0
      // 67: fload 4
      // 69: ldc2_w 5718522920241611273
      // 6c: lload 1
      // 6d: invokedynamic o (Ljava/lang/Object;FJJ)V bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: return
      // try (8 -> 17): 18 a/Pl
      // try (13 -> 24): 24 a/Pl
   }

   public void M(float param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/DJ.a J
      // 03: ldc2_w 85495843202517
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 2326269936459459515
      // 0b: lload 2
      // 0c: invokedynamic T (JJ)[La/AY; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 4
      // 16: ifnull 3e
      // 19: ldc2_w 2324442934602991315
      // 1c: lload 2
      // 1d: invokedynamic o (Ljava/lang/Object;JJ)Z bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: ifne 3d
      // 25: goto 32
      // 28: ldc2_w 2327408065287722071
      // 2b: lload 2
      // 2c: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: athrow
      // 32: return
      // 33: ldc2_w 2327408065287722071
      // 36: lload 2
      // 37: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 0
      // 3e: aload 4
      // 40: ifnull 77
      // 43: getfield a/DJ.L La/mK;
      // 46: ldc2_w 2324818319948601211
      // 49: lload 2
      // 4a: invokedynamic o (Ljava/lang/Object;JJ)La/mz; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: fload 1
      // 50: ldc2_w 2327707324749526873
      // 53: lload 2
      // 54: invokedynamic T (Ljava/lang/Object;FJJ)Z bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: ifne 80
      // 5c: goto 69
      // 5f: ldc2_w 2327408065287722071
      // 62: lload 2
      // 63: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: aload 0
      // 6a: goto 77
      // 6d: ldc2_w 2327408065287722071
      // 70: lload 2
      // 71: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: athrow
      // 77: ldc2_w 2328221264066935207
      // 7a: lload 2
      // 7b: invokedynamic o (Ljava/lang/Object;JJ)V bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: return
      // try (8 -> 15): 16 a/Pl
      // try (11 -> 21): 21 a/Pl
      // try (26 -> 37): 38 a/Pl
      // try (28 -> 43): 44 a/Pl
   }

   public lz F() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/DJ.a J
      // 03: ldc2_w 110596350804013
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 410033701624155715
      // 0b: lload 1
      // 0c: invokedynamic T (JJ)[La/AY; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnull 39
      // 17: getfield a/DJ.L La/mK;
      // 1a: ifnonnull 38
      // 1d: goto 2a
      // 20: ldc2_w 411151489083617711
      // 23: lload 1
      // 24: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aconst_null
      // 2b: goto 45
      // 2e: ldc2_w 411151489083617711
      // 31: lload 1
      // 32: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: aload 0
      // 39: getfield a/DJ.L La/mK;
      // 3c: ldc2_w 412966061047443260
      // 3f: lload 1
      // 40: invokedynamic o (Ljava/lang/Object;JJ)La/lz; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: areturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 20): 20 a/Pl
   }

   public mK g() {
      return this.L;
   }

   public wX A() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/DJ.a J
      // 03: ldc2_w 55409761828084
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -5086273129255226726
      // 0b: lload 1
      // 0c: invokedynamic T (JJ)[La/AY; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnull 45
      // 17: ldc2_w -5088105302178717710
      // 1a: lload 1
      // 1b: invokedynamic o (Ljava/lang/Object;JJ)Z bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: ifne 44
      // 23: goto 30
      // 26: ldc2_w -5085158905409172106
      // 29: lload 1
      // 2a: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: ldc2_w -5084824615365591968
      // 33: lload 1
      // 34: invokedynamic H (JJ)La/wX; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: areturn
      // 3a: ldc2_w -5085158905409172106
      // 3d: lload 1
      // 3e: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: athrow
      // 44: aload 0
      // 45: getfield a/DJ.L La/mK;
      // 48: ldc2_w -5088253176157133679
      // 4b: lload 1
      // 4c: invokedynamic o (Ljava/lang/Object;JJ)La/wX; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: areturn
      // try (8 -> 15): 16 a/Pl
      // try (11 -> 24): 24 a/Pl
   }

   public mz j() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/DJ.a J
      // 03: ldc2_w 123498074581734
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -5801850461374471032
      // 0b: lload 1
      // 0c: invokedynamic T (JJ)[La/AY; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnull 3e
      // 17: ldc2_w -5804813258591499808
      // 1a: lload 1
      // 1b: invokedynamic o (Ljava/lang/Object;JJ)Z bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: ifeq 4d
      // 23: goto 30
      // 26: ldc2_w -5800740920536458396
      // 29: lload 1
      // 2a: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: aload 0
      // 31: goto 3e
      // 34: ldc2_w -5800740920536458396
      // 37: lload 1
      // 38: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: getfield a/DJ.L La/mK;
      // 41: ldc2_w -5805047140327892920
      // 44: lload 1
      // 45: invokedynamic o (Ljava/lang/Object;JJ)La/mz; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: goto 56
      // 4d: ldc2_w -5801527074545861098
      // 50: lload 1
      // 51: invokedynamic H (JJ)La/mz; bsm=a/DJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: areturn
      // try (8 -> 15): 16 a/Pl
      // try (11 -> 21): 22 a/Pl
   }

   private W5 x(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      return a<"T">(a<"o">(this.L, -1875673464023510336L, var2), 0.1F, 0.1F, 0.1F, -1876451072156945326L, var2);
   }

   public static void r(AY[] var0) {
      V = var0;
   }

   public static AY[] C() {
      return V;
   }

   static {
      long var0 = a ^ 6814226923995L;
      a();
      if (a<"T">(4919859190934556597L, var0) == null) {
         a<"T">(new AY[4], 4921562825030464841L, var0);
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      }

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 36;
         case 1 -> 5;
         case 2 -> 26;
         case 3 -> 11;
         case 4 -> 56;
         case 5 -> 2;
         case 6 -> 39;
         case 7 -> 8;
         case 8 -> 60;
         case 9 -> 16;
         case 10 -> 63;
         case 11 -> 52;
         case 12 -> 1;
         case 13 -> 42;
         case 14 -> 29;
         case 15 -> 20;
         case 16 -> 21;
         case 17 -> 48;
         case 18 -> 17;
         case 19 -> 41;
         case 20 -> 27;
         case 21 -> 18;
         case 22 -> 33;
         case 23 -> 22;
         case 24 -> 49;
         case 25 -> 57;
         case 26 -> 47;
         case 27 -> 51;
         case 28 -> 54;
         case 29 -> 12;
         case 30 -> 44;
         case 31 -> 53;
         case 32 -> 7;
         case 33 -> 3;
         case 34 -> 32;
         case 35 -> 31;
         case 36 -> 10;
         case 37 -> 19;
         case 38 -> 25;
         case 39 -> 37;
         case 40 -> 6;
         case 41 -> 50;
         case 42 -> 55;
         case 43 -> 59;
         case 44 -> 23;
         case 45 -> 38;
         case 46 -> 30;
         case 47 -> 45;
         case 48 -> 43;
         case 49 -> 62;
         case 50 -> 61;
         case 51 -> 58;
         case 52 -> 34;
         case 53 -> 24;
         case 54 -> 9;
         case 55 -> 13;
         case 56 -> 28;
         case 57 -> 40;
         case 58 -> 4;
         case 59 -> 46;
         case 60 -> 14;
         case 61 -> 35;
         case 62 -> 0;
         default -> 15;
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

      c[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      b[0] = "9\n/%";
      b[1] = "\\\u0001u}";
      b[2] = "J6\u0003K";
      b[3] = "\u0007+ft";
      b[4] = "\u007f:5\u001c";
      b[5] = boolean.class;
      c[5] = "java/lang/Boolean";
      b[6] = "dZ\u00152";
      b[7] = void.class;
      c[7] = "java/lang/Void";
      b[8] = "tdU\u001d#;jlORk;pfW\u0015b 0UQ\u0019i'}dW\u0019";
      b[9] = "xatm?W\u0018";
      b[10] = "y)s\u007f";
      b[11] = "j9V\u001dE\u0012\u001f\u0019]\u0012T]~\u0017V\u0019P\u0007\n";
      b[12] = "c\u00154l";
      b[13] = "\u00027\u000f2";
      b[14] = "\u0003)=Q";
      b[15] = "%hCm";
      b[16] = "g~Q;";
      b[17] = double.class;
      c[17] = "java/lang/Double";
      b[18] = "I{!";
      b[19] = float.class;
      c[19] = "java/lang/Float";
      b[20] = ",3Z\u0014";
      b[21] = "!'\u007fAVVA";
      b[22] = "#\u0007g\u0010\"E(\bv_CK#\u0003r\u0005";
      b[23] = "/:\u00186\u0015#(a\\-g\u001bFnQ#\u0000#)8\u001f|\u001f";
      b[24] = "To\\r4x\rm@#PNm,\u0016*29\fq\u0011\u007f`\u0007";
      b[25] = "\u001cP\u0017<TuER\u000bm0j%\u0012\u00061\tu\u001bV\fcS\n";
      b[26] = "6PeX7B!\u001ff<*!b\u0015:^u@?\u0012o\fKO&Hg@(XiK\u0003";
      b[27] = "vC\fY\u000et/A\u0010\bjqOW\u001fJ\u001bu&HBT\u0015\u000br\u0006L\u0004\r: \\\u000fVj";
      b[28] = "mkmg6]<`))RBQ6$,0A*voj\"#";
      b[29] = "\"[\u001d:X)sPYt<2u7\b8R2\"Z[+X5\u001e";
      b[30] = "\u0015\u0005%hOS\u0002J&\fP0G\u0017:~WN\u0016\u001c~03";
      b[31] = "Cry\u0018mL\u0012y=V\tT&\u001e:Q0PA\u007fgVe\u0002\u007f";
      b[32] = "$mBvDI}o^' T\u001d\u007fZ'BQ~uUq\u00196&t_._\bb~\rt ";
      b[33] = "F0\u0010\u000e%P\u0015#\u001a\t\u0019W*zER{\u0003K'B\u0007)=";
      b[34] = "<\u0001Z>z\u0018+NYZM{n\u0013E(b\u0005?\u0018\u0001f\u0006\u0015,\u0019X&e\u0002c\u001a<";
      b[35] = "\fUb\u0010G!UW~A#75\u0013x\u001dL;KAt\tL^\nG\u007f\u001eF XKk\u001e#";
      b[36] = "-<_1SN:s\\UL-x\"UlP\u0013<(\u00076/";
      b[37] = "\u0001m=w\u0002s\u0016\">\u0013.\u0010Vz`hNz\u0000\u007f;(~~\u0011u?o\u001di^v[";
      b[38] = "a:.S\u001f\u0005vu-7\u001bf5:+J\t\fi/wQc\bq\",K\u0000\u001f>!H";
      b[39] = "\u0018&g)JmK <%&Ht,0yDw\u000fl{?V\u0015\u0018x19F)Hdp=&.\u0014q9?\u0018j\u001e#c@";
      b[40] = "n`t-[\u00013g!\u007fe\rTavv\u0007^5<q#U";
      b[41] = ")3qEcc>|r!}\u0000|-{\u0018`>8')B\u001fn9+s]|yv(\u0017";
      b[42] = "s\nt\u0002ff%D+\u001d\u001aC\u001a\u0012/\u001e`wq\u001eq\u0007g\t";
      b[43] = "~\u0004\u001bx\u0010@uA\u001fn+XNJ\u0017>IG5\n\\x[%%\u0012\u0017eLF/\u001dA>+N'KE`HD(\u001d\u001e\u0007@L~\u0019@dJC(B'7T\u00191@B<\u0011\u001d'{";
      b[44] = "\u0000b+\\c$Y`7\r\u0007\u001e9w?\f~;\u0005'#Mz[\u0004'k\u0001`jV}(S\u0007";
      b[45] = "\f(n>=\u000fU*roY\u000f5ms&+\u0014K<xbep\bm.c>AZ7m1Y";
      b[46] = "\u0014x)F\u001fGT3oT}S%y \u001d\u001f^^9k[\r";
      b[47] = "\u0006A\u0006Lw<_C\u001a\u001d\u0013%?\u0005K\u001c/$\u000eW\u0011_}C";
      b[48] = "^P\u0012B\u001e0\u0007R\u000e\u0013z?g\u0016\u001d\u0019\u0011)_R\t@\u0010OWV_\\A*\\\u0013[Jz";
      b[49] = "\u0005\t\r,14\u0012F\u000eH1WV\u0006Vt$i\u0016NQvM9\u0015\u0011\u000f4..Z\u0012k";
      b[50] = "*\"'OuT&|>H\u000bx@u5\u0005iX#\u007f:S2?";
      b[51] = "ii\u0007/560k\u001b~Q\u0002P}\u0014< 79bI\".I";
      b[52] = "rKsO\u0012ky\u000ewY)tB\u0005\u007f\tKl9E4OY\u000eyT#\tV0=^qS)";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, DJ.class.getClassLoader());
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            b[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  b[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(1573296256651196L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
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
            b[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1573296256651196L, 0L);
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
                  b[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(1573296256651196L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 251 && var8 != 205 && var8 != 'H' && var8 != 'p') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'o') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'T') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 251) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 205) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'H') {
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
         throw new RuntimeException("a/DJ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
