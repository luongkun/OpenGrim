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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public abstract class Os extends OB {
   public static final float X5 = 30.0F;
   public static final float XE = 328.0F;
   public static final float XO = 30.0F;
   private static final vQ X3;
   private static final vQ Xl;
   public final M8 XF = new M8(this, false, Kw.e);
   public final MW<@Nullable Ib> XL = new MW<>(this, null, Kw.H);
   private final VC Xq = new VC(this);
   private @Nullable ZE Xz;
   private @Nullable f XH;
   private @Nullable Le XT;
   private @Nullable Le Xo;
   private float Xu = 30.0F;
   private float Xn = 30.0F;
   private static final long ab = odd.vF(MethodHandles.lookup().lookupClass());
   private static final Object[] mb = new Object[7];
   private static final String[] pb = new String[7];

   protected abstract void L();

   protected void F(ZE var1) {
   }

   @Override
   protected final void I(float var1, float var2, float var3, float var4) {
      this.L();
      this.I(Math.clamp(this.Xu, var1, var2), Math.clamp(this.Xn, var3, var4));
   }

   @Override
   protected int W() {
      return 0;
   }

   protected final @Nullable ZE O() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Os.ab J
      // 003: ldc2_w 37343056349945
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -7523339933260695772
      // 00b: lload 1
      // 00c: invokedynamic G (JJ)[I bsm=a/Os.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 0
      // 012: invokevirtual a/Os.q ()La/f;
      // 015: astore 4
      // 017: astore 3
      // 018: aload 4
      // 01a: aload 3
      // 01b: ifnonnull 030
      // 01e: ifnull 036
      // 021: goto 02e
      // 024: ldc2_w -7523431304392284796
      // 027: lload 1
      // 028: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Os.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: athrow
      // 02e: aload 4
      // 030: invokevirtual a/f.E ()Z
      // 033: ifeq 042
      // 036: aconst_null
      // 037: areturn
      // 038: ldc2_w -7523431304392284796
      // 03b: lload 1
      // 03c: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Os.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: athrow
      // 042: aload 0
      // 043: aload 3
      // 044: ifnonnull 09f
      // 047: getfield a/Os.Xz La/ZE;
      // 04a: ifnull 081
      // 04d: goto 05a
      // 050: ldc2_w -7523431304392284796
      // 053: lload 1
      // 054: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Os.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: athrow
      // 05a: aload 0
      // 05b: aload 3
      // 05c: ifnonnull 0f5
      // 05f: goto 06c
      // 062: ldc2_w -7523431304392284796
      // 065: lload 1
      // 066: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Os.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: athrow
      // 06c: getfield a/Os.XH La/f;
      // 06f: aload 4
      // 071: if_acmpeq 0f4
      // 074: goto 081
      // 077: ldc2_w -7523431304392284796
      // 07a: lload 1
      // 07b: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Os.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: athrow
      // 081: aload 0
      // 082: new a/ZE
      // 085: dup
      // 086: aload 4
      // 088: invokevirtual a/f.p ()La/A1;
      // 08b: invokespecial a/ZE.<init> (La/A1;)V
      // 08e: putfield a/Os.Xz La/ZE;
      // 091: aload 0
      // 092: goto 09f
      // 095: ldc2_w -7523431304392284796
      // 098: lload 1
      // 099: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Os.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: athrow
      // 09f: aload 0
      // 0a0: getfield a/Os.Xz La/ZE;
      // 0a3: aload 0
      // 0a4: getfield a/Os.O La/M8;
      // 0a7: invokevirtual a/M8.U ()Z
      // 0aa: ifeq 0bb
      // 0ad: fconst_1
      // 0ae: goto 0bc
      // 0b1: ldc2_w -7523431304392284796
      // 0b4: lload 1
      // 0b5: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Os.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: athrow
      // 0bb: fconst_0
      // 0bc: invokevirtual a/ZE.s (F)La/Le;
      // 0bf: putfield a/Os.XT La/Le;
      // 0c2: aload 0
      // 0c3: aload 0
      // 0c4: getfield a/Os.Xz La/ZE;
      // 0c7: aload 0
      // 0c8: getfield a/Os.XF La/M8;
      // 0cb: invokevirtual a/M8.U ()Z
      // 0ce: ifeq 0df
      // 0d1: fconst_1
      // 0d2: goto 0e0
      // 0d5: ldc2_w -7523431304392284796
      // 0d8: lload 1
      // 0d9: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Os.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: athrow
      // 0df: fconst_0
      // 0e0: invokevirtual a/ZE.s (F)La/Le;
      // 0e3: putfield a/Os.Xo La/Le;
      // 0e6: aload 0
      // 0e7: aload 4
      // 0e9: putfield a/Os.XH La/f;
      // 0ec: aload 0
      // 0ed: aload 0
      // 0ee: getfield a/Os.Xz La/ZE;
      // 0f1: invokevirtual a/Os.F (La/ZE;)V
      // 0f4: aload 0
      // 0f5: getfield a/Os.XT La/Le;
      // 0f8: aload 0
      // 0f9: getfield a/Os.O La/M8;
      // 0fc: invokevirtual a/M8.U ()Z
      // 0ff: ifeq 110
      // 102: fconst_1
      // 103: goto 111
      // 106: ldc2_w -7523431304392284796
      // 109: lload 1
      // 10a: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Os.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: athrow
      // 110: fconst_0
      // 111: getstatic a/Os.X3 La/vQ;
      // 114: invokevirtual a/Le.s (FLa/t;)V
      // 117: aload 0
      // 118: getfield a/Os.Xo La/Le;
      // 11b: aload 0
      // 11c: getfield a/Os.XF La/M8;
      // 11f: invokevirtual a/M8.U ()Z
      // 122: ifeq 133
      // 125: fconst_1
      // 126: goto 134
      // 129: ldc2_w -7523431304392284796
      // 12c: lload 1
      // 12d: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Os.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: athrow
      // 133: fconst_0
      // 134: getstatic a/Os.Xl La/vQ;
      // 137: invokevirtual a/Le.s (FLa/t;)V
      // 13a: aload 0
      // 13b: getfield a/Os.Xu F
      // 13e: fstore 5
      // 140: aload 0
      // 141: getfield a/Os.Xn F
      // 144: fstore 6
      // 146: aload 0
      // 147: invokevirtual a/Os.L ()V
      // 14a: fload 5
      // 14c: aload 3
      // 14d: ifnonnull 174
      // 150: aload 0
      // 151: getfield a/Os.Xu F
      // 154: fcmpl
      // 155: ifne 17c
      // 158: goto 165
      // 15b: ldc2_w -7523431304392284796
      // 15e: lload 1
      // 15f: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Os.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: athrow
      // 165: fload 6
      // 167: goto 174
      // 16a: ldc2_w -7523431304392284796
      // 16d: lload 1
      // 16e: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Os.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: athrow
      // 174: aload 0
      // 175: getfield a/Os.Xn F
      // 178: fcmpl
      // 179: ifeq 192
      // 17c: aload 4
      // 17e: aload 0
      // 17f: getfield a/Os.Xq La/VC;
      // 182: invokevirtual a/f.F (La/Vb;)V
      // 185: goto 192
      // 188: ldc2_w -7523431304392284796
      // 18b: lload 1
      // 18c: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Os.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: athrow
      // 192: aload 0
      // 193: getfield a/Os.Xz La/ZE;
      // 196: areturn
      // try (11 -> 15): 16 a/Pl
      // try (21 -> 25): 25 a/Pl
      // try (29 -> 34): 35 a/Pl
      // try (32 -> 42): 43 a/Pl
      // try (39 -> 50): 51 a/Pl
      // try (47 -> 63): 64 a/Pl
      // try (68 -> 76): 76 a/Pl
      // try (81 -> 92): 92 a/Pl
      // try (107 -> 114): 114 a/Pl
      // try (119 -> 129): 129 a/Pl
      // try (142 -> 151): 152 a/Pl
      // try (147 -> 157): 158 a/Pl
      // try (162 -> 170): 171 a/Pl
   }

   protected final float E() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Os.ab J
      // 03: ldc2_w 360347776886
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -1578340602649425237
      // 0b: lload 1
      // 0c: invokedynamic G (JJ)[I bsm=a/Os.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 39
      // 17: getfield a/Os.XT La/Le;
      // 1a: ifnonnull 38
      // 1d: goto 2a
      // 20: ldc2_w -1578433932291368949
      // 23: lload 1
      // 24: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Os.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: fconst_0
      // 2b: goto 3f
      // 2e: ldc2_w -1578433932291368949
      // 31: lload 1
      // 32: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Os.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: aload 0
      // 39: getfield a/Os.XT La/Le;
      // 3c: invokevirtual a/Le.D ()F
      // 3f: freturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 20): 20 a/Pl
   }

   protected final float c() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Os.ab J
      // 03: ldc2_w 32769515680501
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 3430482926426427176
      // 0b: lload 1
      // 0c: invokedynamic G (JJ)[I bsm=a/Os.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 54
      // 17: getfield a/Os.Xo La/Le;
      // 1a: ifnonnull 53
      // 1d: goto 2a
      // 20: ldc2_w 3430435793450589576
      // 23: lload 1
      // 24: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Os.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: getfield a/Os.XF La/M8;
      // 2e: invokevirtual a/M8.U ()Z
      // 31: ifeq 4f
      // 34: goto 41
      // 37: ldc2_w 3430435793450589576
      // 3a: lload 1
      // 3b: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Os.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: fconst_1
      // 42: goto 5a
      // 45: ldc2_w 3430435793450589576
      // 48: lload 1
      // 49: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Os.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: fconst_0
      // 50: goto 5a
      // 53: aload 0
      // 54: getfield a/Os.Xo La/Le;
      // 57: invokevirtual a/Le.D ()F
      // 5a: freturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 22): 23 a/Pl
      // try (18 -> 29): 29 a/Pl
   }

   protected final float u() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Os.ab J
      // 03: ldc2_w 113085790307304
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 2199723780366646837
      // 0b: lload 1
      // 0c: invokedynamic G (JJ)[I bsm=a/Os.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/Os.XL La/MW;
      // 15: invokevirtual a/MW.a ()Ljava/lang/Object;
      // 18: checkcast a/Ib
      // 1b: astore 4
      // 1d: astore 3
      // 1e: aload 4
      // 20: aload 3
      // 21: ifnonnull 47
      // 24: ifnonnull 45
      // 27: goto 34
      // 2a: ldc2_w 2199480899960269973
      // 2d: lload 1
      // 2e: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Os.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: athrow
      // 34: aload 0
      // 35: invokevirtual a/Os.s ()F
      // 38: goto 4e
      // 3b: ldc2_w 2199480899960269973
      // 3e: lload 1
      // 3f: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Os.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: aload 4
      // 47: bipush 0
      // 48: anewarray 200
      // 4b: invokevirtual a/Ib.m ([Ljava/lang/Object;)F
      // 4e: freturn
      // try (13 -> 17): 18 a/Pl
      // try (16 -> 25): 25 a/Pl
   }

   protected final float D() {
      return 8.0F + 12.0F * this.c();
   }

   protected final float U() {
      return 14.0F + 38.0F * this.c();
   }

   protected final float R() {
      return this.D() - 20.0F + 20.0F * this.E();
   }

   protected final float T() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Os.ab J
      // 03: ldc2_w 100785386707297
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 292664086457197756
      // 0b: lload 1
      // 0c: invokedynamic G (JJ)[I bsm=a/Os.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 3f
      // 17: getfield a/Os.XF La/M8;
      // 1a: invokevirtual a/M8.U ()Z
      // 1d: ifeq 3e
      // 20: goto 2d
      // 23: ldc2_w 292484702841042460
      // 26: lload 1
      // 27: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Os.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: athrow
      // 2d: aload 0
      // 2e: invokevirtual a/Os.D ()F
      // 31: goto 49
      // 34: ldc2_w 292484702841042460
      // 37: lload 1
      // 38: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Os.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: aload 0
      // 3f: invokevirtual a/Os.u ()F
      // 42: aload 0
      // 43: invokevirtual a/Os.U ()F
      // 46: fsub
      // 47: fconst_2
      // 48: fdiv
      // 49: freturn
      // try (8 -> 14): 15 a/Pl
      // try (11 -> 22): 22 a/Pl
   }

   protected final float I() {
      return 30.0F - 40.0F * (1.0F - this.E()) + 58.0F * this.c();
   }

   protected final float L(float var1) {
      float var2 = (30.0F - var1) / 2.0F;
      return var2 + (32.0F - var2) * this.c();
   }

   protected final float V() {
      return 40.0F + 48.0F * this.c();
   }

   protected final float f() {
      return 10.0F + 38.0F * this.c();
   }

   protected final void s(float var1, float var2) {
      this.Xu = var1;
      this.Xn = var2;
   }

   static {
      long var11 = ab ^ 73107735326090L;
      n();
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var11 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var0 = new long[2];
      int var4 = 0;
      String var5 = "ú:ì\u0019óá\u001aCe\u008a\u0083,³\u0080áf";
      int var6 = "ú:ì\u0019óá\u001aCe\u008a\u0083,³\u0080áf".length();
      byte var3 = 0;

      do {
         int var10001 = var3;
         var3 += 8;
         byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
         var10001 = var4++;
         long var8 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte[] var10 = var1.doFinal(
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
         byte var14 = -1;
         var0[var10001] = var10004;
      } while (var3 < var6);

      X3 = vQ.Q(var0[1], Lx.F);
      Xl = vQ.Q(var0[0], Lx.w);
   }

   private static Pl b(Pl var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (pb[var4] != null) {
         return var4;
      }

      Object var5 = mb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 36;
         case 1 -> 6;
         case 2 -> 28;
         case 3 -> 45;
         case 4 -> 15;
         case 5 -> 51;
         case 6 -> 39;
         case 7 -> 33;
         case 8 -> 13;
         case 9 -> 0;
         case 10 -> 56;
         case 11 -> 9;
         case 12 -> 41;
         case 13 -> 26;
         case 14 -> 63;
         case 15 -> 58;
         case 16 -> 12;
         case 17 -> 50;
         case 18 -> 7;
         case 19 -> 43;
         case 20 -> 4;
         case 21 -> 54;
         case 22 -> 48;
         case 23 -> 11;
         case 24 -> 62;
         case 25 -> 21;
         case 26 -> 38;
         case 27 -> 57;
         case 28 -> 19;
         case 29 -> 34;
         case 30 -> 40;
         case 31 -> 18;
         case 32 -> 2;
         case 33 -> 49;
         case 34 -> 24;
         case 35 -> 59;
         case 36 -> 52;
         case 37 -> 25;
         case 38 -> 47;
         case 39 -> 29;
         case 40 -> 8;
         case 41 -> 17;
         case 42 -> 31;
         case 43 -> 46;
         case 44 -> 42;
         case 45 -> 10;
         case 46 -> 55;
         case 47 -> 53;
         case 48 -> 23;
         case 49 -> 30;
         case 50 -> 32;
         case 51 -> 60;
         case 52 -> 37;
         case 53 -> 5;
         case 54 -> 16;
         case 55 -> 20;
         case 56 -> 61;
         case 57 -> 44;
         case 58 -> 14;
         case 59 -> 27;
         case 60 -> 1;
         case 61 -> 3;
         case 62 -> 35;
         default -> 22;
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

      pb[var4] = new String(var13);
      return var4;
   }

   private static void n() {
      mb[0] = ".H\u000e\u0000";
      mb[1] = "^i@[";
      mb[2] = "'\u001d+VH";
      mb[3] = "of";
      mb[4] = "q\u0016\u0007[\u001e\u001fz\u0019\u0016\u0014\u007f\u0011q\u0012\u0012N";
      mb[5] = "\u0007G<?/7\u0007\u0018m\u0002;\u000fCW?8=jEY3\u0002)q\u0006\u0013ng/\u007f\n)";
      mb[6] = "*{)\u0001\tUs~z\u00047F\u0010xpAOF}$a\u0002S8";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = mb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(pb[var4], false, Os.class.getClassLoader());
            mb[var4] = var5;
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
      Object var5 = mb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = pb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            mb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  mb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(292165984298511L, 0L);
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
      Object var5 = mb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = pb[var4];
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
            mb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(292165984298511L, 0L);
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
                  mb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(292165984298511L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'D' && var8 != 234 && var8 != 226 && var8 != 245) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)mb[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 250) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'G') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)mb[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'D') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 234) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 226) {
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

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Os" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
