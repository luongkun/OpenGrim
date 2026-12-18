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
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class IH extends ID {
   private static final float Wi = 0.5F;
   public final fb<od> Wf;
   public final fb<od> Wx;
   public final fL Wo;
   private final Vd Wj;
   private final Consumer<od> Wb;
   private float WF;
   private float WN;
   private od W7;
   private boolean Wu;
   private boolean WS;
   private @Nullable Le Wq;
   private static final long ab = odd.LL(MethodHandles.lookup().lookupClass());
   private static final long[] pb;
   private static final ConcurrentMap rb;
   private static final Map tb = new HashMap(13);
   private static final long ub;
   private static final Object[] vb = new Object[87];
   private static final String[] wb = new String[87];

   public IH() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/IH.ab J
      // 03: ldc2_w 32594295390090
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 92619199998283
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: aload 0
      // 11: invokespecial a/ID.<init> ()V
      // 14: aload 0
      // 15: new a/fb
      // 18: dup
      // 19: invokespecial a/fb.<init> ()V
      // 1c: putfield a/IH.Wf La/fb;
      // 1f: aload 0
      // 20: new a/fb
      // 23: dup
      // 24: invokespecial a/fb.<init> ()V
      // 27: putfield a/IH.Wx La/fb;
      // 2a: aload 0
      // 2b: new a/fL
      // 2e: dup
      // 2f: invokespecial a/fL.<init> ()V
      // 32: putfield a/IH.Wo La/fL;
      // 35: ldc2_w 380579552743670840
      // 38: lload 1
      // 39: invokedynamic Ð (JJ)[I bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: aload 0
      // 3f: new a/Vd
      // 42: dup
      // 43: aload 0
      // 44: invokespecial a/Vd.<init> (La/IH;)V
      // 47: putfield a/IH.Wj La/Vd;
      // 4a: aload 0
      // 4b: aload 0
      // 4c: lload 3
      // 4d: invokedynamic accept (La/IH;J)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, a/IH.i (JLa/od;)V, (La/od;)V ]
      // 52: putfield a/IH.Wb Ljava/util/function/Consumer;
      // 55: astore 5
      // 57: aload 0
      // 58: ldc NaN
      // 5a: putfield a/IH.WF F
      // 5d: aload 0
      // 5e: ldc NaN
      // 60: putfield a/IH.WN F
      // 63: aload 0
      // 64: ldc2_w 382046684809011457
      // 67: lload 1
      // 68: invokedynamic î (JJ)La/od; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: putfield a/IH.W7 La/od;
      // 70: aload 5
      // 72: ifnonnull a6
      // 75: ldc2_w 384656573322732215
      // 78: lload 1
      // 79: invokedynamic Ð (JJ)Z bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: ifeq 9c
      // 81: goto 8e
      // 84: ldc2_w 382006839778033890
      // 87: lload 1
      // 88: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: athrow
      // 8e: bipush 0
      // 8f: goto 9d
      // 92: ldc2_w 382006839778033890
      // 95: lload 1
      // 96: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: athrow
      // 9c: bipush 1
      // 9d: ldc2_w 384167689807456703
      // a0: lload 1
      // a1: invokedynamic Ð (ZJJ)V bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: return
      // try (42 -> 59): 60 java/lang/UnsupportedOperationException
      // try (55 -> 66): 66 java/lang/UnsupportedOperationException
   }

   @Override
   protected void I(float param1, float param2, float param3, float param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/IH.ab J
      // 003: ldc2_w 45793716238534
      // 006: lxor
      // 007: lstore 5
      // 009: lload 5
      // 00b: dup2
      // 00c: ldc2_w 109455653956073
      // 00f: lxor
      // 010: dup2
      // 011: bipush 32
      // 013: lushr
      // 014: l2i
      // 015: istore 7
      // 017: dup2
      // 018: bipush 32
      // 01a: lshl
      // 01b: bipush 48
      // 01d: lushr
      // 01e: l2i
      // 01f: istore 8
      // 021: dup2
      // 022: bipush 48
      // 024: lshl
      // 025: bipush 48
      // 027: lushr
      // 028: l2i
      // 029: istore 9
      // 02b: pop2
      // 02c: pop2
      // 02d: ldc2_w -9078092376185650316
      // 030: lload 5
      // 032: invokedynamic Ð (JJ)[I bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: astore 10
      // 039: fload 2
      // 03a: aload 10
      // 03c: ifnull 062
      // 03f: invokestatic java/lang/Float.isFinite (F)Z
      // 042: ifeq 065
      // 045: goto 053
      // 048: ldc2_w -9078943278586869842
      // 04b: lload 5
      // 04d: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: athrow
      // 053: fload 2
      // 054: goto 062
      // 057: ldc2_w -9078943278586869842
      // 05a: lload 5
      // 05c: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: athrow
      // 062: goto 066
      // 065: fload 1
      // 066: fstore 11
      // 068: fload 4
      // 06a: aload 10
      // 06c: ifnull 093
      // 06f: invokestatic java/lang/Float.isFinite (F)Z
      // 072: ifeq 096
      // 075: goto 083
      // 078: ldc2_w -9078943278586869842
      // 07b: lload 5
      // 07d: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: athrow
      // 083: fload 4
      // 085: goto 093
      // 088: ldc2_w -9078943278586869842
      // 08b: lload 5
      // 08d: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: athrow
      // 093: goto 097
      // 096: fload 3
      // 097: fstore 12
      // 099: aload 0
      // 09a: fload 11
      // 09c: fload 12
      // 09e: ldc2_w -9077675868444863721
      // 0a1: lload 5
      // 0a3: invokedynamic Ë (Ljava/lang/Object;FFJJ)V bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: bipush 0
      // 0a9: istore 13
      // 0ab: iload 13
      // 0ad: aload 0
      // 0ae: ldc2_w -9077630058371751734
      // 0b1: lload 5
      // 0b3: invokedynamic Ë (Ljava/lang/Object;JJ)I bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: if_icmpge 171
      // 0bb: aload 0
      // 0bc: aload 10
      // 0be: ifnull 172
      // 0c1: iload 13
      // 0c3: ldc2_w -9071400656147712010
      // 0c6: lload 5
      // 0c8: invokedynamic Ë (Ljava/lang/Object;IJJ)La/OB; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: astore 14
      // 0cf: aload 14
      // 0d1: fconst_0
      // 0d2: ldc Infinity
      // 0d4: fconst_0
      // 0d5: ldc Infinity
      // 0d7: ldc2_w -9071916216268923885
      // 0da: lload 5
      // 0dc: invokedynamic Ë (Ljava/lang/Object;FFFFJJ)V bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: aload 0
      // 0e2: aload 14
      // 0e4: aload 0
      // 0e5: aload 10
      // 0e7: ifnull 11d
      // 0ea: getfield a/IH.WF F
      // 0ed: invokestatic java/lang/Float.isNaN (F)Z
      // 0f0: ifeq 11c
      // 0f3: goto 101
      // 0f6: ldc2_w -9078943278586869842
      // 0f9: lload 5
      // 0fb: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: athrow
      // 101: aload 14
      // 103: ldc2_w -9070630289071245240
      // 106: lload 5
      // 108: invokedynamic Ë (Ljava/lang/Object;JJ)F bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: fneg
      // 10e: goto 120
      // 111: ldc2_w -9078943278586869842
      // 114: lload 5
      // 116: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: athrow
      // 11c: aload 0
      // 11d: getfield a/IH.WF F
      // 120: aload 0
      // 121: aload 10
      // 123: ifnull 159
      // 126: getfield a/IH.WN F
      // 129: invokestatic java/lang/Float.isNaN (F)Z
      // 12c: ifeq 158
      // 12f: goto 13d
      // 132: ldc2_w -9078943278586869842
      // 135: lload 5
      // 137: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: athrow
      // 13d: aload 14
      // 13f: ldc2_w -9077324933058595911
      // 142: lload 5
      // 144: invokedynamic Ë (Ljava/lang/Object;JJ)F bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: fneg
      // 14a: goto 15f
      // 14d: ldc2_w -9078943278586869842
      // 150: lload 5
      // 152: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: athrow
      // 158: aload 0
      // 159: getfield a/IH.WN F
      // 15c: ldc 20.0
      // 15e: fadd
      // 15f: ldc2_w -9071581434364357504
      // 162: lload 5
      // 164: invokedynamic Ë (Ljava/lang/Object;Ljava/lang/Object;FFJJ)V bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: aload 10
      // 16b: iinc 13 1
      // 16e: ifnonnull 0ab
      // 171: aload 0
      // 172: aload 10
      // 174: ifnull 19a
      // 177: getfield a/IH.Wq La/Le;
      // 17a: ifnonnull 1f3
      // 17d: goto 18b
      // 180: ldc2_w -9078943278586869842
      // 183: lload 5
      // 185: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: athrow
      // 18b: aload 0
      // 18c: goto 19a
      // 18f: ldc2_w -9078943278586869842
      // 192: lload 5
      // 194: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: athrow
      // 19a: aload 10
      // 19c: ifnull 1c5
      // 19f: getfield a/IH.WF F
      // 1a2: invokestatic java/lang/Float.isNaN (F)Z
      // 1a5: ifne 1f3
      // 1a8: goto 1b6
      // 1ab: ldc2_w -9078943278586869842
      // 1ae: lload 5
      // 1b0: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: athrow
      // 1b6: aload 0
      // 1b7: goto 1c5
      // 1ba: ldc2_w -9078943278586869842
      // 1bd: lload 5
      // 1bf: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: athrow
      // 1c5: iload 7
      // 1c7: iload 8
      // 1c9: i2c
      // 1ca: iload 9
      // 1cc: i2c
      // 1cd: bipush 3
      // 1ce: anewarray 200
      // 1d1: dup_x1
      // 1d2: swap
      // 1d3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1d6: bipush 2
      // 1d7: swap
      // 1d8: aastore
      // 1d9: dup_x1
      // 1da: swap
      // 1db: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1de: bipush 1
      // 1df: swap
      // 1e0: aastore
      // 1e1: dup_x1
      // 1e2: swap
      // 1e3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1e6: bipush 0
      // 1e7: swap
      // 1e8: aastore
      // 1e9: ldc2_w -9072066606352426767
      // 1ec: lload 5
      // 1ee: invokedynamic Ë (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: ldc2_w -9071979290374770729
      // 1f6: lload 5
      // 1f8: invokedynamic Ð (JJ)Z bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fd: ifeq 21b
      // 200: bipush 3
      // 201: newarray 10
      // 203: ldc2_w -9070574116348310405
      // 206: lload 5
      // 208: invokedynamic Ð (Ljava/lang/Object;JJ)V bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20d: goto 21b
      // 210: ldc2_w -9078943278586869842
      // 213: lload 5
      // 215: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21a: athrow
      // 21b: return
      // try (33 -> 38): 39 java/lang/UnsupportedOperationException
      // try (36 -> 44): 45 java/lang/UnsupportedOperationException
      // try (52 -> 57): 58 java/lang/UnsupportedOperationException
      // try (55 -> 63): 64 java/lang/UnsupportedOperationException
      // try (93 -> 109): 110 java/lang/UnsupportedOperationException
      // try (106 -> 120): 120 java/lang/UnsupportedOperationException
      // try (126 -> 132): 133 java/lang/UnsupportedOperationException
      // try (129 -> 143): 143 java/lang/UnsupportedOperationException
      // try (158 -> 162): 163 java/lang/UnsupportedOperationException
      // try (160 -> 168): 169 java/lang/UnsupportedOperationException
      // try (173 -> 178): 179 java/lang/UnsupportedOperationException
      // try (175 -> 184): 185 java/lang/UnsupportedOperationException
      // try (217 -> 226): 227 java/lang/UnsupportedOperationException
   }

   @Override
   protected void M(CFK param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/IH.ab J
      // 003: ldc2_w 124163619662523
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 5798800547163410697
      // 00b: lload 2
      // 00c: invokedynamic Ð (JJ)[I bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 0
      // 012: aload 1
      // 013: invokespecial a/ID.M (La/CFK;)V
      // 016: astore 4
      // 018: aload 1
      // 019: ldc2_w 5799267871601009628
      // 01c: lload 2
      // 01d: invokedynamic Ë (Ljava/lang/Object;JJ)La/tI; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: ldc2_w 5792830058346698491
      // 025: lload 2
      // 026: invokedynamic î (JJ)La/tI; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: if_acmpne 039
      // 02e: return
      // 02f: ldc2_w 5799585717527582163
      // 032: lload 2
      // 033: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: athrow
      // 039: ldc2_w 5792464838792923883
      // 03c: lload 2
      // 03d: invokedynamic î (JJ)[I bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: aload 1
      // 043: ldc2_w 5792588904385291594
      // 046: lload 2
      // 047: invokedynamic Ë (Ljava/lang/Object;JJ)La/n8; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: invokevirtual a/n8.ordinal ()I
      // 04f: iaload
      // 050: lookupswitch 228 2 1 28 2 101
      // 06c: aload 0
      // 06d: aload 1
      // 06e: ldc2_w 5798702486354066239
      // 071: lload 2
      // 072: invokedynamic Ë (Ljava/lang/Object;JJ)F bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: putfield a/IH.WF F
      // 07a: aload 4
      // 07c: aload 0
      // 07d: aload 1
      // 07e: ldc2_w 5793309575136288379
      // 081: lload 2
      // 082: invokedynamic Ë (Ljava/lang/Object;JJ)F bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: putfield a/IH.WN F
      // 08a: aload 0
      // 08b: sipush 2290
      // 08e: ldc2_w 6213084328551461822
      // 091: lload 2
      // 092: lxor
      // 093: invokedynamic w (IJ)I bsm=a/IH.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: putfield a/IH.WS Z
      // 09b: aload 0
      // 09c: ldc2_w 5799688399115520084
      // 09f: lload 2
      // 0a0: invokedynamic Ë (Ljava/lang/Object;JJ)V bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: ifnonnull 134
      // 0a8: goto 0b5
      // 0ab: ldc2_w 5799585717527582163
      // 0ae: lload 2
      // 0af: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: athrow
      // 0b5: aload 1
      // 0b6: ldc2_w 5799014095701969781
      // 0b9: lload 2
      // 0ba: invokedynamic Ë (Ljava/lang/Object;JJ)V bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: aload 4
      // 0c1: ifnull 131
      // 0c4: goto 0d1
      // 0c7: ldc2_w 5799585717527582163
      // 0ca: lload 2
      // 0cb: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: athrow
      // 0d1: aload 1
      // 0d2: ldc2_w 5798437647797834581
      // 0d5: lload 2
      // 0d6: invokedynamic Ë (Ljava/lang/Object;JJ)La/fS; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: ldc2_w 5799496226050950374
      // 0de: lload 2
      // 0df: invokedynamic î (JJ)La/fS; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: if_acmpne 117
      // 0e7: goto 0f4
      // 0ea: ldc2_w 5799585717527582163
      // 0ed: lload 2
      // 0ee: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: athrow
      // 0f4: aload 0
      // 0f5: getfield a/IH.Wx La/fb;
      // 0f8: aload 0
      // 0f9: getfield a/IH.W7 La/od;
      // 0fc: ldc2_w 5799100797212430820
      // 0ff: lload 2
      // 100: invokedynamic Ë (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: aload 4
      // 107: ifnonnull 134
      // 10a: goto 117
      // 10d: ldc2_w 5799585717527582163
      // 110: lload 2
      // 111: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: athrow
      // 117: aload 0
      // 118: getfield a/IH.Wo La/fL;
      // 11b: ldc2_w 5798907809812680701
      // 11e: lload 2
      // 11f: invokedynamic Ë (Ljava/lang/Object;JJ)V bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: goto 131
      // 127: ldc2_w 5799585717527582163
      // 12a: lload 2
      // 12b: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: athrow
      // 131: goto 134
      // 134: return
      // try (11 -> 20): 20 java/lang/UnsupportedOperationException
      // try (24 -> 59): 60 java/lang/UnsupportedOperationException
      // try (34 -> 70): 71 java/lang/UnsupportedOperationException
      // try (64 -> 83): 84 java/lang/UnsupportedOperationException
      // try (75 -> 97): 98 java/lang/UnsupportedOperationException
      // try (88 -> 107): 108 java/lang/UnsupportedOperationException
   }

   @Override
   public void A(KN param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/IH.ab J
      // 03: ldc2_w 14703074106151
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 37015821304735
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -6781004946847833963
      // 14: lload 2
      // 15: invokedynamic Ð (JJ)[I bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: astore 6
      // 1c: aload 0
      // 1d: aload 6
      // 1f: ifnull 59
      // 22: aload 1
      // 23: invokespecial a/ID.A (La/KN;)V
      // 26: aload 0
      // 27: getfield a/IH.WS Z
      // 2a: ifeq 89
      // 2d: goto 3a
      // 30: ldc2_w -6782357500108020657
      // 33: lload 2
      // 34: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aload 0
      // 3b: sipush 7890
      // 3e: ldc2_w 4805496993104843779
      // 41: lload 2
      // 42: lxor
      // 43: invokedynamic w (IJ)I bsm=a/IH.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: putfield a/IH.WS Z
      // 4b: aload 0
      // 4c: goto 59
      // 4f: ldc2_w -6782357500108020657
      // 52: lload 2
      // 53: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: aload 0
      // 5a: getfield a/IH.WF F
      // 5d: aload 0
      // 5e: getfield a/IH.WN F
      // 61: lload 4
      // 63: bipush 3
      // 64: anewarray 200
      // 67: dup_x2
      // 68: dup_x2
      // 69: pop
      // 6a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6d: bipush 2
      // 6e: swap
      // 6f: aastore
      // 70: dup_x1
      // 71: swap
      // 72: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 75: bipush 1
      // 76: swap
      // 77: aastore
      // 78: dup_x1
      // 79: swap
      // 7a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 7d: bipush 0
      // 7e: swap
      // 7f: aastore
      // 80: ldc2_w -6774685321831679118
      // 83: lload 2
      // 84: invokedynamic Ë (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: return
      // try (14 -> 22): 23 java/lang/UnsupportedOperationException
      // try (17 -> 35): 36 java/lang/UnsupportedOperationException
   }

   private void w(Object[] var1) {
      float var5 = (Float)var1[1];
      long var3 = (Long)var1[2];
      float var2 = (Float)var1[0];
      var3 = ab ^ var3;

      try {
         double var6 = f<"Ð">(1779793419160586374L, var3);
         nQ var8 = f<"Ë">(f<"Ð">(1781143464478895694L, var3), 1780126756333414972L, var3);
         int var9 = Math.clamp((int)(var2 * var6), 0, Math.max(0, f<"Ë">(var8, 1780377953514209209L, var3) - 1));
         int var10 = Math.clamp((int)(f<"Ë">(var8, 1779962954928512036L, var3) - var5 * var6), 0, Math.max(0, f<"Ë">(var8, 1779962954928512036L, var3) - 1));
         f<"Ë">(var8, var9, var10, this.Wb, 1779899820651375188L, var3);
      } catch (UnsupportedOperationException var11) {
      }
   }

   private void i(long param1, od param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/IH.ab J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: ldc2_w 1644161530876811169
      // 09: lload 1
      // 0a: invokedynamic Ð (JJ)[I bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f: astore 4
      // 11: aload 4
      // 13: aload 3
      // 14: ldc2_w 255.0
      // 17: ldc2_w 1644444355581674136
      // 1a: lload 1
      // 1b: invokedynamic Ë (Ljava/lang/Object;DJJ)La/od; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: astore 5
      // 22: ifnull 82
      // 25: aload 0
      // 26: lconst_0
      // 27: lload 1
      // 28: lcmp
      // 29: ifge 70
      // 2c: getfield a/IH.Wu Z
      // 2f: ifeq 5e
      // 32: goto 3f
      // 35: ldc2_w 1644942065360655227
      // 38: lload 1
      // 39: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: aload 5
      // 41: aload 0
      // 42: getfield a/IH.W7 La/od;
      // 45: ldc2_w 1644691370319902746
      // 48: lload 1
      // 49: invokedynamic Ë (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: ifne 91
      // 51: goto 5e
      // 54: ldc2_w 1644942065360655227
      // 57: lload 1
      // 58: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: aload 0
      // 5f: sipush 2290
      // 62: ldc2_w 6213007241668818198
      // 65: lload 1
      // 66: lxor
      // 67: invokedynamic w (IJ)I bsm=a/IH.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: putfield a/IH.Wu Z
      // 6f: aload 0
      // 70: aload 5
      // 72: putfield a/IH.W7 La/od;
      // 75: goto 82
      // 78: ldc2_w 1644942065360655227
      // 7b: lload 1
      // 7c: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: athrow
      // 82: aload 0
      // 83: getfield a/IH.Wf La/fb;
      // 86: aload 5
      // 88: ldc2_w 1644602348762978124
      // 8b: lload 1
      // 8c: invokedynamic Ë (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91: return
      // try (15 -> 23): 24 java/lang/UnsupportedOperationException
      // try (16 -> 35): 36 java/lang/UnsupportedOperationException
      // try (28 -> 50): 51 java/lang/UnsupportedOperationException
   }

   private void Q(Object[] param1) {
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
      // 00a: istore 3
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 2
      // 015: dup
      // 016: bipush 0
      // 017: aaload
      // 018: checkcast java/lang/Integer
      // 01b: invokevirtual java/lang/Integer.intValue ()I
      // 01e: istore 4
      // 020: pop
      // 021: iload 4
      // 023: i2l
      // 024: bipush 32
      // 026: lshl
      // 027: iload 2
      // 028: i2l
      // 029: bipush 48
      // 02b: lshl
      // 02c: bipush 32
      // 02e: lushr
      // 02f: lor
      // 030: iload 3
      // 031: i2l
      // 032: bipush 48
      // 034: lshl
      // 035: bipush 48
      // 037: lushr
      // 038: lor
      // 039: getstatic a/IH.ab J
      // 03c: lxor
      // 03d: lstore 5
      // 03f: ldc2_w 1242781847269625935
      // 042: lload 5
      // 044: invokedynamic Ð (JJ)[I bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: aload 0
      // 04a: ldc2_w 1241756370162983521
      // 04d: lload 5
      // 04f: invokedynamic Ë (Ljava/lang/Object;JJ)La/f; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: astore 8
      // 056: astore 7
      // 058: aload 8
      // 05a: aload 7
      // 05c: ifnull 072
      // 05f: ifnull 092
      // 062: goto 070
      // 065: ldc2_w 1241306456337306773
      // 068: lload 5
      // 06a: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: athrow
      // 070: aload 8
      // 072: aload 7
      // 074: ifnull 0a0
      // 077: ldc2_w 1241658180505556000
      // 07a: lload 5
      // 07c: invokedynamic Ë (Ljava/lang/Object;JJ)Z bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: ifeq 09e
      // 084: goto 092
      // 087: ldc2_w 1241306456337306773
      // 08a: lload 5
      // 08c: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: athrow
      // 092: return
      // 093: ldc2_w 1241306456337306773
      // 096: lload 5
      // 098: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/UnsupportedOperationException; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: athrow
      // 09e: aload 8
      // 0a0: ldc2_w 1242926569130499521
      // 0a3: lload 5
      // 0a5: invokedynamic Ë (Ljava/lang/Object;JJ)La/A1; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: fconst_0
      // 0ab: ldc2_w 1234911378168029974
      // 0ae: lload 5
      // 0b0: invokedynamic î (JJ)La/MH; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: aload 8
      // 0b7: ldc2_w 1234528110966951560
      // 0ba: lload 5
      // 0bc: invokedynamic Ë (Ljava/lang/Object;JJ)La/vZ; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: ldc2_w 1242497646936010140
      // 0c4: lload 5
      // 0c6: invokedynamic Ð (Ljava/lang/Object;FLjava/lang/Object;Ljava/lang/Object;JJ)La/Le; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: astore 9
      // 0cd: aload 9
      // 0cf: fconst_1
      // 0d0: getstatic a/IH.ub J
      // 0d3: ldc2_w 1235532948257753777
      // 0d6: lload 5
      // 0d8: invokedynamic î (JJ)La/IL; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: ldc2_w 1242046308470954932
      // 0e0: lload 5
      // 0e2: invokedynamic Ð (JLjava/lang/Object;JJ)La/vQ; bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: ldc2_w 1233991339977162327
      // 0ea: lload 5
      // 0ec: invokedynamic Ë (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: aload 0
      // 0f2: aload 9
      // 0f4: putfield a/IH.Wq La/Le;
      // 0f7: aload 0
      // 0f8: getfield a/IH.Wj La/Vd;
      // 0fb: ldc2_w 1241631949579737210
      // 0fe: lload 5
      // 100: invokedynamic Ë (Ljava/lang/Object;JJ)Z bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: pop
      // 106: aload 8
      // 108: aload 0
      // 109: getfield a/IH.Wj La/Vd;
      // 10c: ldc2_w 1241858511344399755
      // 10f: lload 5
      // 111: invokedynamic Ë (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/IH.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: return
      // try (50 -> 54): 55 java/lang/UnsupportedOperationException
      // try (60 -> 66): 67 java/lang/UnsupportedOperationException
      // try (62 -> 72): 72 java/lang/UnsupportedOperationException
   }

   static {
      r();
      long var5 = ab ^ 69308020609006L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var13 = new long[2];
      int var10 = 0;
      String var11 = "\u0099õó3Y}µ°Óód¼Ù\u0092×\u009e";
      int var12 = "\u0099õó3Y}µ°Óód¼Ù\u0092×\u009e".length();
      byte var9 = 0;

      do {
         int var10001 = var9;
         var9 += 8;
         byte[] var14 = var11.substring(var10001, var9).getBytes("ISO-8859-1");
         var10001 = var10++;
         long var15 = (var14[0] & 255L) << 56
            | (var14[1] & 255L) << 48
            | (var14[2] & 255L) << 40
            | (var14[3] & 255L) << 32
            | (var14[4] & 255L) << 24
            | (var14[5] & 255L) << 16
            | (var14[6] & 255L) << 8
            | var14[7] & 255L;
         byte[] var17 = var7.doFinal(
            new byte[]{
               (byte)(var15 >>> 56),
               (byte)(var15 >>> 48),
               (byte)(var15 >>> 40),
               (byte)(var15 >>> 32),
               (byte)(var15 >>> 24),
               (byte)(var15 >>> 16),
               (byte)(var15 >>> 8),
               (byte)var15
            }
         );
         long var10004 = (var17[0] & 255L) << 56
            | (var17[1] & 255L) << 48
            | (var17[2] & 255L) << 40
            | (var17[3] & 255L) << 32
            | (var17[4] & 255L) << 24
            | (var17[5] & 255L) << 16
            | (var17[6] & 255L) << 8
            | var17[7] & 255L;
         byte var23 = -1;
         var13[var10001] = var10004;
      } while (var9 < var12);

      pb = var13;
      rb = new ConcurrentHashMap();
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -6499162943937750289L;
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
      long var22 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      byte var20 = -1;
      ub = var22;
   }

   private static UnsupportedOperationException a(UnsupportedOperationException var0) {
      return var0;
   }

   private static int e(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 27428;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = rb.get(var14);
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
      long var5 = pb[var3];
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
      Object[] var9 = (Object[])tb.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            tb.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/IH", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = rb.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int c(int var0, long var1, int var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static int e(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = e(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("c", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/IH" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int q(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (wb[var4] != null) {
         return var4;
      }

      Object var5 = vb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 15;
         case 1 -> 8;
         case 2 -> 56;
         case 3 -> 17;
         case 4 -> 12;
         case 5 -> 47;
         case 6 -> 38;
         case 7 -> 23;
         case 8 -> 44;
         case 9 -> 7;
         case 10 -> 20;
         case 11 -> 59;
         case 12 -> 21;
         case 13 -> 63;
         case 14 -> 61;
         case 15 -> 36;
         case 16 -> 42;
         case 17 -> 37;
         case 18 -> 1;
         case 19 -> 24;
         case 20 -> 5;
         case 21 -> 60;
         case 22 -> 57;
         case 23 -> 18;
         case 24 -> 31;
         case 25 -> 46;
         case 26 -> 29;
         case 27 -> 6;
         case 28 -> 62;
         case 29 -> 10;
         case 30 -> 45;
         case 31 -> 55;
         case 32 -> 9;
         case 33 -> 50;
         case 34 -> 13;
         case 35 -> 4;
         case 36 -> 49;
         case 37 -> 48;
         case 38 -> 25;
         case 39 -> 27;
         case 40 -> 41;
         case 41 -> 32;
         case 42 -> 39;
         case 43 -> 2;
         case 44 -> 26;
         case 45 -> 22;
         case 46 -> 30;
         case 47 -> 34;
         case 48 -> 35;
         case 49 -> 43;
         case 50 -> 0;
         case 51 -> 28;
         case 52 -> 53;
         case 53 -> 40;
         case 54 -> 14;
         case 55 -> 51;
         case 56 -> 58;
         case 57 -> 3;
         case 58 -> 54;
         case 59 -> 11;
         case 60 -> 33;
         case 61 -> 19;
         case 62 -> 52;
         default -> 16;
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

      wb[var4] = new String(var13);
      return var4;
   }

   private static void r() {
      vb[0] = "c\u000b`D";
      vb[1] = ":\u0019";
      vb[2] = "\u0017{";
      vb[3] = void.class;
      wb[3] = "java/lang/Void";
      vb[4] = "T\u0012Uo";
      vb[5] = float.class;
      wb[5] = "java/lang/Float";
      vb[6] = "\u0012j\u001aB";
      vb[7] = int.class;
      wb[7] = "java/lang/Integer";
      vb[8] = "Fc>\u0019";
      vb[9] = boolean.class;
      wb[9] = "java/lang/Boolean";
      vb[10] = "X81\u000bXq-\u0018:\u0004I>L\u00161\u000fMd8";
      vb[11] = "\u0007ih\u0001ew\ffyN\u001eu\u001e}n\u0010$i\u0019mz/;~\u001fij\t$u(p}\u0005;o\u0004gp";
      vb[12] = "<\u0011)\u0016A3I1\"\u0019P|(?)\u0012T&\\";
      vb[13] = "x\bp-";
      vb[14] = "?FdJ";
      vb[15] = double.class;
      wb[15] = "java/lang/Double";
      vb[16] = "><;^";
      vb[17] = "\u001cX\u001d\u0002\tW\u0002P\u0007MAW\u0018Z\u001f\nHLXz\u0004\rTW\u001b\\\u0019";
      vb[18] = "`\"H'";
      vb[19] = "jt\u0019\u0004_";
      vb[20] = "n4Z'";
      vb[21] = "fRH5";
      vb[22] = "tb";
      vb[23] = "m\u007fUO";
      vb[24] = "+\u0018\u001ei";
      vb[25] = "\t^U ";
      vb[26] = "E\u000bX_";
      vb[27] = "?\u001b742!4\u0014&{S/?\u001f\"!";
      vb[28] = "\u0007\u0007~k";
      vb[29] = "^y\u0014t";
      vb[30] = "`$\u0017";
      vb[31] = "W?e\u0019";
      vb[32] = "F\u001a\u001c\u0015";
      vb[33] = "Jz]8";
      vb[34] = "gT\u0014\\";
      vb[35] = "E\u001dD\u0014";
      vb[36] = long.class;
      wb[36] = "java/lang/Long";
      vb[37] = "\u0014<o|";
      vb[38] = "Y\u0006>\u0017";
      vb[39] = "ZL'";
      vb[40] = ";9\u0019D\u001527*\u0004Kp\fY9\u0002UAo!$\u001dJO";
      vb[41] = "Q5S\t\nGL0\u0012\u00004 = ]UU\u0019Vp\u0010P\t}";
      vb[42] = "sy\u001c6m^*c\bIWc!g\u00106s\u001d-\u007f\u00191\u0010Y ;Y1\u007fZ3;^I";
      vb[43] = "\u007f\u0011^\u001c?P7\u0011\rF[kEU\u0017\u00199S/_\u001e\u0018%3";
      vb[44] = "-S-#VN;\u000booi=D\u0005o/R\b5\u0004.i\tw";
      vb[45] = "\u0016\u0002cM]JB\u00128R!i|UpSEH\u0003\u00188K\u001a8@\u001bzOQG\rSb\u0010!S\u0016\u0004<ZY\u0001\u001dRa+\u001bWARzD\u0018DAU\u0002";
      vb[46] = "EZ\u00034\u001a{\u0011JX+fU/\r\u0010*\u0002yP@X2]\t";
      vb[47] = "\f\u0012\u0018*L\u0004Z\u0018Kr* a\u001a@;U\u0004\u001f\u0016X2R";
      vb[48] = "2?[{4\u0018+kHr]nWd\u0018t/Km}Lg&";
      vb[49] = "q1m3/\t|o<7@-@58o&\u00132a(49o";
      vb[50] = "7\u001ep~z2zUj.K!\nRq&.i`\u000b1:%Y0\u00033z363\u00103}K";
      vb[51] = "\u0006t\u00168?M\u001bqW1\u0001\bj7Q1c\u0017\u0000=X0\u007fw";
      vb[52] = "g,ziK\b3<!v7\u0001\r{iwS\nr6!o\fz";
      vb[53] = "\u0010T+<?w\u000bX<1\u0004TpZ7?u\"\u001eA;(x";
      vb[54] = "2oI.n\\\u007f$S~_W\u000f#Hv:\u0007ez\bj17";
      vb[55] = "1n\rNiF4}\rJ\nc\r1\bI2VjdH\u001d7:7nJHrU4}JO\n";
      vb[56] = "6\u0007a\u000e\u0016;3\u0014a\nu8\nXd\tM+m\r$]HG0\u0007&\b\r(3\u0014&\u000fu";
      vb[57] = "\u0007~Tc~6O~\u00079\u001a/=:\u001dfx5W0\u0014gdU\u0006x\u000bkz?\fq\nw\u001anDn\u0006ipdMo\u001a\t!,Rc\u0004c+%S\u007fd3uh\u0006y\u000b0fh\u0001\u0001";
      vb[58] = "QG\t\u001d/6\\C\u0012@\u0017K5L\u0016\u0014y4ETW\u0000u\u000f";
      vb[59] = "&\u001e\u000bz\u0017-kU\u0011*&\u000f\u001bR\n\"Cvq\u000bJ>HF";
      vb[60] = "\u0000\u0019\u0014+J|\u0005\n\u0014/)A<L\u0011&Cd_\u0004\u0011u\u0019\u0000\u0007\u000f\u0001tIj\r\u0006\u0000h);E\u0019\fvC1L\u0018\u0010\u0016\u0013o\u0001M\u0016y\u0010|\u0001Jn";
      vb[61] = "R'%F)\u0012M*0ZN\u00137l;O,\b]f2N0hMf9P \u0019\u000b2.\u001bNRXjyX!QKj~ ";
      vb[62] = "dS\u0017\u001a\"4a@\u0017\u001eA\u000bX\u0000\u001f_%8'MWGzHbC]M%+*C\u000e\u0017A";
      vb[63] = "6\u0001O.\n\u0018;_\u001e*e8\u0007^\u001f-X\u0011aSA|\\~";
      vb[64] = "y|Z\u0001-)dy\u001b\b\u0013K\u0015?\u001d\bqs\u007f5\u0014\tm\u0013";
      vb[65] = "\u001fCm\u0000\rcFYy\u007f\u0002^M]a\u0000\u0013 AEh\u0007p";
      vb[66] = "xIvo<PuMm2\u0004\u0011\u001c@r{g\u0014g\u0015t1`i";
      vb[67] = "<\u001a[4\u007fZl\u0003G\"\u001f\u0006SDZr$\u001c<GIr#d";
      vb[68] = "4Dv,T*)A7%jKXS8&\u0005k`E/t[\u0010";
      vb[69] = "6C\u0015@\u0000[)N\u0000\\g}SW\u0017V\u0004\\(\u0002\u0011\u001c\u0003!hJ\u001dD\u0007KbC\u001cXgDmN\u0000O]]9]\t&\u0001_>]IV\u0019\u001e*QrC\u0017F5T\b\\\u001aS)3";
      vb[70] = "A\u000e^-\u007fYD\u001d^)\u001cU}]VhxU\u0002\u0010\u001ep'%";
      vb[71] = "_]4vIwZN4r*Jc\t7$Hk\t\u0003>%T\u000bXK!)JaRB 5*1\f\u000fu3E2\u001f\u000frK";
      vb[72] = "3\fdD\u001aH.\t%M$4_\u00144PUI1\u000f8GXr";
      vb[73] = "VI~\u0012SuBJz\u0018)zDRjMR\u0017_\u0010xNJlP\u001eaR))BHf\u0019Cp\u0002Tm)";
      vb[74] = "Z\"Y\u0002:K\u0012\"\nX^S`f\u0010\u0007<H\nl\u0019\u0006 (";
      vb[75] = "kYV7jO}N\u0004i\u00112Cta\u0015F3IgfX~\u0007hFA`h\u0010:\u0018";
      vb[76] = "<_X`\u00175!Z\u0019i)dP\u001d\t;\u0012w?\u001e\u001a;\u0015\u000f";
      vb[77] = "w>^\u000fl%c=Z\u0005\u0016\"\u001c2\u001bJ-8m3Z\fvGw>^\u000fl%c=Z\u0005\u0016";
      vb[78] = "7R.\u0017294\t?\u0012Y=VTp\f>0-[~\u0015\"SlYrL!<oJrKY";
      vb[79] = "1q\u0007|m\u00010b\u0003fW4VyUd3Wf1\u000e8jm5x_3o\u0015(g@=W\n&8@8;\u000b5<Z\u0002";
      vb[80] = "P`1\u007fbf]d*\"Z\u001243/|?o^jo`4_";
      vb[81] = " \u0010lN\n_7_ ]{lY\u001f.S\u001e\u000e3FnO\u0015>";
      vb[82] = "|[[_\u00173q_@\u0002/D\u0018OZ\nV5!D_U\u001f\n\"Y\u0007\u0000We!J\u0007\u0007/";
      vb[83] = "^v/LZm[e/H9hb}8\u0010])[p<\u000b\u0000\u0011";
      vb[84] = "\\\u0004x\u0016\u007ftH\u0007|\u001c\u0005G7\tcP>lU\u001d`T4";
      vb[85] = "D\u001d-\u0001aMA\u000e-\u0005\u0002XxM0\fc\r\u001d\u0016/[g1G\u0015g]>T\u001c\n0Y\u0002";
      vb[86] = "wMpjEOr^pn&SK\u0018ej\u001dK$\u001bvj\u001a3";
   }

   private static Class r(long var0, long var2) {
      Class var5 = null;
      int var4 = q(var0, var2);
      Object var6 = vb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(wb[var4], false, IH.class.getClassLoader());
            vb[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field i(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field j(Class var0, String var1, Class var2) {
      Field var3 = i(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = j(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field s(long var0, long var2) {
      int var4 = q(var0, var2);
      Object var5 = vb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = wb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = r(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = r(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = i(var12, var10, var11);
         if (var13 != null) {
            vb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = j(var14[var15], var10, var11);
               if (var13 != null) {
                  vb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = r(1951634642441176L, 0L);
         }
      }
   }

   private static Method i(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method j(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = i(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = j(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method t(long var0, long var2) {
      int var4 = q(var0, var2);
      Object var5 = vb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = wb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = r(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = r(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = i(var23, var10, var15, var13, var14);
         if (var26 != null) {
            vb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = r(1951634642441176L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = j(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  vb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = r(1951634642441176L, 0L);
         }
      }
   }

   private static MethodHandle e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'r' && var8 != '$' && var8 != 238 && var8 != 201) {
            var11 = t(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)vb[q(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 203) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 208) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = s(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)vb[q(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'r') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == '$') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 238) {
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

   private static Object e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = e(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite f(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/IH" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
