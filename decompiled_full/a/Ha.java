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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class Ha {
   private static final vQ X;
   private static final vQ c;
   private static final vQ v;
   private static final vQ Z;
   private static final float q = 32.0F;
   private static final float s = 16.0F;
   private static final float K = 50.0F;
   private static final float j = 42.0F;
   private static final float G = 80.0F;
   private static final float F = 144.0F;
   private static final float C = 208.0F;
   private static final float w = 32.0F;
   private static final float k = 40.0F;
   private static final float R = 272.0F;
   private static final float V = 100.0F;
   private static final float p = 255.0F;
   private static final long L;
   private static final float f = 90.0F;
   private static final float t = 4.0F;
   private final Hp l = new Hp();
   private final ZE O;
   private final V0 W;
   private final V0 n;
   private final V0 y;
   private final V0 N;
   private final V0 o;
   private final Le B;
   private final Le Y;
   private final Le U;
   private final Le e;
   private final Le T;
   private final Le S;
   private final me E = new me();
   private final me d = new me();
   private final me i = new me();
   private final me J = new me();
   private final me m = new me();
   private @Nullable nP r;
   private static final long a = odd.NF(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap g;
   private static final Map h = new HashMap(13);
   private static final long[] u;
   private static final ConcurrentMap x;
   private static final Map z;
   private static final long[] A;
   private static final ConcurrentMap D;
   private static final Map H;
   private static final Object[] I = new Object[15];
   private static final String[] M = new String[15];

   Ha(ZE var1) {
      this.O = var1;
      this.W = new V0(var1);
      this.n = new V0(var1);
      this.y = new V0(var1);
      this.N = new V0(var1);
      this.o = new V0(var1);
      this.B = var1.s(0.0F);
      this.Y = var1.s(0.0F);
      this.U = var1.s(0.0F);
      this.e = var1.s(0.0F);
      this.T = var1.s(0.0F);
      this.S = var1.s(0.0F);
   }

   void T(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 7
      // 004: aaload
      // 005: checkcast java/lang/Boolean
      // 008: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 00b: istore 7
      // 00d: dup
      // 00e: bipush 3
      // 00f: aaload
      // 010: checkcast java/lang/Boolean
      // 013: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 016: istore 8
      // 018: dup
      // 019: bipush 1
      // 01a: aaload
      // 01b: checkcast java/lang/Float
      // 01e: invokevirtual java/lang/Float.floatValue ()F
      // 021: fstore 4
      // 023: dup
      // 024: bipush 4
      // 025: aaload
      // 026: checkcast java/lang/Float
      // 029: invokevirtual java/lang/Float.floatValue ()F
      // 02c: fstore 2
      // 02d: dup
      // 02e: bipush 2
      // 02f: aaload
      // 030: checkcast java/lang/Boolean
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: istore 6
      // 038: dup
      // 039: bipush 6
      // 03b: aaload
      // 03c: checkcast java/lang/Boolean
      // 03f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 042: istore 3
      // 043: dup
      // 044: bipush 0
      // 045: aaload
      // 046: checkcast java/lang/Float
      // 049: invokevirtual java/lang/Float.floatValue ()F
      // 04c: fstore 5
      // 04e: dup
      // 04f: bipush 5
      // 050: aaload
      // 051: checkcast java/lang/Long
      // 054: invokevirtual java/lang/Long.longValue ()J
      // 057: lstore 9
      // 059: pop
      // 05a: getstatic a/Ha.a J
      // 05d: lload 9
      // 05f: lxor
      // 060: lstore 9
      // 062: lload 9
      // 064: dup2
      // 065: ldc2_w 87169269689424
      // 068: lxor
      // 069: lstore 11
      // 06b: pop2
      // 06c: ldc2_w 8557220514617822240
      // 06f: lload 9
      // 071: invokedynamic ù (JJ)[La/AY; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: fload 2
      // 077: ldc 50.0
      // 079: fsub
      // 07a: fstore 14
      // 07c: astore 13
      // 07e: fload 2
      // 07f: ldc 42.0
      // 081: fsub
      // 082: fstore 15
      // 084: iload 6
      // 086: dup
      // 087: istore 20
      // 089: aload 13
      // 08b: ifnull 0dd
      // 08e: ifeq 0be
      // 091: goto 09f
      // 094: ldc2_w 8556911947252752686
      // 097: lload 9
      // 099: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: athrow
      // 09f: iload 20
      // 0a1: sipush 2688
      // 0a4: lload 9
      // 0a6: lconst_1
      // 0a7: lcmp
      // 0a8: ifle 0ce
      // 0ab: ldc2_w 63846494439756578
      // 0ae: lload 9
      // 0b0: lxor
      // 0b1: invokedynamic q (IJ)I bsm=a/Ha.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: ixor
      // 0b7: istore 21
      // 0b9: aload 13
      // 0bb: ifnonnull 50d
      // 0be: iload 20
      // 0c0: sipush 24601
      // 0c3: ldc2_w 7761062526285658554
      // 0c6: lload 9
      // 0c8: lxor
      // 0c9: invokedynamic q (IJ)I bsm=a/Ha.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: ixor
      // 0cf: goto 0dd
      // 0d2: ldc2_w 8556911947252752686
      // 0d5: lload 9
      // 0d7: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: athrow
      // 0dd: istore 21
      // 0df: aload 13
      // 0e1: lload 9
      // 0e3: lconst_0
      // 0e4: lcmp
      // 0e5: ifle 12d
      // 0e8: ifnonnull 50d
      // 0eb: lload 11
      // 0ed: fload 5
      // 0ef: fload 4
      // 0f1: ldc 80.0
      // 0f3: fload 14
      // 0f5: ldc 32.0
      // 0f7: bipush 6
      // 0f9: anewarray 4
      // 0fc: dup_x1
      // 0fd: swap
      // 0fe: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 101: bipush 5
      // 102: swap
      // 103: aastore
      // 104: dup_x1
      // 105: swap
      // 106: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 109: bipush 4
      // 10a: swap
      // 10b: aastore
      // 10c: dup_x1
      // 10d: swap
      // 10e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 111: bipush 3
      // 112: swap
      // 113: aastore
      // 114: dup_x1
      // 115: swap
      // 116: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 119: bipush 2
      // 11a: swap
      // 11b: aastore
      // 11c: dup_x1
      // 11d: swap
      // 11e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 121: bipush 1
      // 122: swap
      // 123: aastore
      // 124: dup_x2
      // 125: dup_x2
      // 126: pop
      // 127: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 12a: bipush 0
      // 12b: swap
      // 12c: aastore
      // 12d: invokestatic a/Ha.M ([Ljava/lang/Object;)Z
      // 130: aload 13
      // 132: ifnull 197
      // 135: lload 9
      // 137: lconst_1
      // 138: lcmp
      // 139: iflt 521
      // 13c: goto 14a
      // 13f: ldc2_w 8556911947252752686
      // 142: lload 9
      // 144: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: athrow
      // 14a: dup
      // 14b: ldc2_w 4313770064454125949
      // 14e: lload 9
      // 150: lcmp
      // 151: iflt 188
      // 154: istore 20
      // 156: ifeq 178
      // 159: iload 20
      // 15b: sipush 5816
      // 15e: lload 9
      // 160: lconst_0
      // 161: lcmp
      // 162: ifle 520
      // 165: ldc2_w 4576049813219430169
      // 168: lload 9
      // 16a: lxor
      // 16b: invokedynamic q (IJ)I bsm=a/Ha.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: ixor
      // 171: istore 21
      // 173: aload 13
      // 175: ifnonnull 50d
      // 178: iload 20
      // 17a: sipush 17706
      // 17d: ldc2_w 4686363416544681098
      // 180: lload 9
      // 182: lxor
      // 183: invokedynamic q (IJ)I bsm=a/Ha.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: ixor
      // 189: goto 197
      // 18c: ldc2_w 8556911947252752686
      // 18f: lload 9
      // 191: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: athrow
      // 197: istore 21
      // 199: aload 13
      // 19b: ifnonnull 50d
      // 19e: bipush 1
      // 19f: goto 1ae
      // 1a2: ldc2_w 8556911947252752686
      // 1a5: lload 9
      // 1a7: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: athrow
      // 1ad: bipush 0
      // 1ae: istore 16
      // 1b0: iload 6
      // 1b2: lconst_0
      // 1b3: lload 9
      // 1b5: lcmp
      // 1b6: ifge 222
      // 1b9: aload 13
      // 1bb: ifnull 222
      // 1be: ifeq 23c
      // 1c1: goto 1cf
      // 1c4: ldc2_w 8556911947252752686
      // 1c7: lload 9
      // 1c9: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: athrow
      // 1cf: lload 11
      // 1d1: fload 5
      // 1d3: fload 4
      // 1d5: ldc 144.0
      // 1d7: fload 14
      // 1d9: ldc 32.0
      // 1db: bipush 6
      // 1dd: anewarray 4
      // 1e0: dup_x1
      // 1e1: swap
      // 1e2: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1e5: bipush 5
      // 1e6: swap
      // 1e7: aastore
      // 1e8: dup_x1
      // 1e9: swap
      // 1ea: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1ed: bipush 4
      // 1ee: swap
      // 1ef: aastore
      // 1f0: dup_x1
      // 1f1: swap
      // 1f2: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1f5: bipush 3
      // 1f6: swap
      // 1f7: aastore
      // 1f8: dup_x1
      // 1f9: swap
      // 1fa: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1fd: bipush 2
      // 1fe: swap
      // 1ff: aastore
      // 200: dup_x1
      // 201: swap
      // 202: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 205: bipush 1
      // 206: swap
      // 207: aastore
      // 208: dup_x2
      // 209: dup_x2
      // 20a: pop
      // 20b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 20e: bipush 0
      // 20f: swap
      // 210: aastore
      // 211: invokestatic a/Ha.M ([Ljava/lang/Object;)Z
      // 214: goto 222
      // 217: ldc2_w 8556911947252752686
      // 21a: lload 9
      // 21c: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: athrow
      // 222: aload 13
      // 224: ifnull 239
      // 227: ifeq 23c
      // 22a: goto 238
      // 22d: ldc2_w 8556911947252752686
      // 230: lload 9
      // 232: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 237: athrow
      // 238: bipush 1
      // 239: goto 23d
      // 23c: bipush 0
      // 23d: istore 17
      // 23f: iload 6
      // 241: lload 9
      // 243: ldc2_w 432284071457171188
      // 246: lcmp
      // 247: ifge 2b3
      // 24a: aload 13
      // 24c: ifnull 2b3
      // 24f: ifeq 2cd
      // 252: goto 260
      // 255: ldc2_w 8556911947252752686
      // 258: lload 9
      // 25a: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25f: athrow
      // 260: lload 11
      // 262: fload 5
      // 264: fload 4
      // 266: ldc 208.0
      // 268: fload 14
      // 26a: ldc 32.0
      // 26c: bipush 6
      // 26e: anewarray 4
      // 271: dup_x1
      // 272: swap
      // 273: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 276: bipush 5
      // 277: swap
      // 278: aastore
      // 279: dup_x1
      // 27a: swap
      // 27b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 27e: bipush 4
      // 27f: swap
      // 280: aastore
      // 281: dup_x1
      // 282: swap
      // 283: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 286: bipush 3
      // 287: swap
      // 288: aastore
      // 289: dup_x1
      // 28a: swap
      // 28b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 28e: bipush 2
      // 28f: swap
      // 290: aastore
      // 291: dup_x1
      // 292: swap
      // 293: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 296: bipush 1
      // 297: swap
      // 298: aastore
      // 299: dup_x2
      // 29a: dup_x2
      // 29b: pop
      // 29c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 29f: bipush 0
      // 2a0: swap
      // 2a1: aastore
      // 2a2: invokestatic a/Ha.M ([Ljava/lang/Object;)Z
      // 2a5: goto 2b3
      // 2a8: ldc2_w 8556911947252752686
      // 2ab: lload 9
      // 2ad: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b2: athrow
      // 2b3: aload 13
      // 2b5: ifnull 2ca
      // 2b8: ifeq 2cd
      // 2bb: goto 2c9
      // 2be: ldc2_w 8556911947252752686
      // 2c1: lload 9
      // 2c3: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c8: athrow
      // 2c9: bipush 1
      // 2ca: goto 2ce
      // 2cd: bipush 0
      // 2ce: istore 18
      // 2d0: iload 6
      // 2d2: lload 9
      // 2d4: ldc2_w -348599000714124244
      // 2d7: lcmp
      // 2d8: ifle 344
      // 2db: aload 13
      // 2dd: ifnull 344
      // 2e0: ifeq 35e
      // 2e3: goto 2f1
      // 2e6: ldc2_w 8556911947252752686
      // 2e9: lload 9
      // 2eb: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f0: athrow
      // 2f1: lload 11
      // 2f3: fload 5
      // 2f5: fload 4
      // 2f7: ldc 32.0
      // 2f9: fload 14
      // 2fb: ldc 32.0
      // 2fd: bipush 6
      // 2ff: anewarray 4
      // 302: dup_x1
      // 303: swap
      // 304: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 307: bipush 5
      // 308: swap
      // 309: aastore
      // 30a: dup_x1
      // 30b: swap
      // 30c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 30f: bipush 4
      // 310: swap
      // 311: aastore
      // 312: dup_x1
      // 313: swap
      // 314: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 317: bipush 3
      // 318: swap
      // 319: aastore
      // 31a: dup_x1
      // 31b: swap
      // 31c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 31f: bipush 2
      // 320: swap
      // 321: aastore
      // 322: dup_x1
      // 323: swap
      // 324: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 327: bipush 1
      // 328: swap
      // 329: aastore
      // 32a: dup_x2
      // 32b: dup_x2
      // 32c: pop
      // 32d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 330: bipush 0
      // 331: swap
      // 332: aastore
      // 333: invokestatic a/Ha.M ([Ljava/lang/Object;)Z
      // 336: goto 344
      // 339: ldc2_w 8556911947252752686
      // 33c: lload 9
      // 33e: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 343: athrow
      // 344: aload 13
      // 346: ifnull 35b
      // 349: ifeq 35e
      // 34c: goto 35a
      // 34f: ldc2_w 8556911947252752686
      // 352: lload 9
      // 354: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 359: athrow
      // 35a: bipush 1
      // 35b: goto 35f
      // 35e: bipush 0
      // 35f: istore 19
      // 361: aload 0
      // 362: getfield a/Ha.W La/V0;
      // 365: iload 16
      // 367: iload 8
      // 369: invokevirtual a/V0.Y (ZZ)V
      // 36c: aload 0
      // 36d: getfield a/Ha.n La/V0;
      // 370: iload 17
      // 372: iload 8
      // 374: invokevirtual a/V0.Y (ZZ)V
      // 377: aload 0
      // 378: getfield a/Ha.y La/V0;
      // 37b: iload 18
      // 37d: lload 9
      // 37f: lconst_1
      // 380: lcmp
      // 381: ifle 3f8
      // 384: aload 13
      // 386: ifnull 3f8
      // 389: iload 8
      // 38b: invokevirtual a/V0.Y (ZZ)V
      // 38e: aload 0
      // 38f: getfield a/Ha.N La/V0;
      // 392: iload 6
      // 394: ifeq 412
      // 397: goto 3a5
      // 39a: ldc2_w 8556911947252752686
      // 39d: lload 9
      // 39f: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a4: athrow
      // 3a5: lload 11
      // 3a7: fload 5
      // 3a9: fload 4
      // 3ab: ldc 272.0
      // 3ad: fload 15
      // 3af: ldc 16.0
      // 3b1: bipush 6
      // 3b3: anewarray 4
      // 3b6: dup_x1
      // 3b7: swap
      // 3b8: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3bb: bipush 5
      // 3bc: swap
      // 3bd: aastore
      // 3be: dup_x1
      // 3bf: swap
      // 3c0: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3c3: bipush 4
      // 3c4: swap
      // 3c5: aastore
      // 3c6: dup_x1
      // 3c7: swap
      // 3c8: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3cb: bipush 3
      // 3cc: swap
      // 3cd: aastore
      // 3ce: dup_x1
      // 3cf: swap
      // 3d0: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3d3: bipush 2
      // 3d4: swap
      // 3d5: aastore
      // 3d6: dup_x1
      // 3d7: swap
      // 3d8: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3db: bipush 1
      // 3dc: swap
      // 3dd: aastore
      // 3de: dup_x2
      // 3df: dup_x2
      // 3e0: pop
      // 3e1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3e4: bipush 0
      // 3e5: swap
      // 3e6: aastore
      // 3e7: invokestatic a/Ha.M ([Ljava/lang/Object;)Z
      // 3ea: goto 3f8
      // 3ed: ldc2_w 8556911947252752686
      // 3f0: lload 9
      // 3f2: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f7: athrow
      // 3f8: aload 13
      // 3fa: ifnull 40f
      // 3fd: ifeq 412
      // 400: goto 40e
      // 403: ldc2_w 8556911947252752686
      // 406: lload 9
      // 408: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40d: athrow
      // 40e: bipush 1
      // 40f: goto 413
      // 412: bipush 0
      // 413: iload 8
      // 415: invokevirtual a/V0.Y (ZZ)V
      // 418: aload 0
      // 419: getfield a/Ha.o La/V0;
      // 41c: iload 19
      // 41e: iload 8
      // 420: invokevirtual a/V0.Y (ZZ)V
      // 423: aload 0
      // 424: getfield a/Ha.B La/Le;
      // 427: iload 16
      // 429: ifeq 43b
      // 42c: fconst_1
      // 42d: goto 43c
      // 430: ldc2_w 8556911947252752686
      // 433: lload 9
      // 435: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43a: athrow
      // 43b: fconst_0
      // 43c: getstatic a/Ha.X La/vQ;
      // 43f: invokevirtual a/Le.s (FLa/t;)V
      // 442: aload 0
      // 443: getfield a/Ha.Y La/Le;
      // 446: iload 17
      // 448: ifeq 45a
      // 44b: fconst_1
      // 44c: goto 45b
      // 44f: ldc2_w 8556911947252752686
      // 452: lload 9
      // 454: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 459: athrow
      // 45a: fconst_0
      // 45b: getstatic a/Ha.X La/vQ;
      // 45e: invokevirtual a/Le.s (FLa/t;)V
      // 461: aload 0
      // 462: getfield a/Ha.U La/Le;
      // 465: iload 18
      // 467: ifeq 479
      // 46a: fconst_1
      // 46b: goto 47a
      // 46e: ldc2_w 8556911947252752686
      // 471: lload 9
      // 473: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 478: athrow
      // 479: fconst_0
      // 47a: getstatic a/Ha.X La/vQ;
      // 47d: invokevirtual a/Le.s (FLa/t;)V
      // 480: aload 0
      // 481: getfield a/Ha.e La/Le;
      // 484: iload 19
      // 486: ifeq 498
      // 489: fconst_1
      // 48a: goto 499
      // 48d: ldc2_w 8556911947252752686
      // 490: lload 9
      // 492: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 497: athrow
      // 498: fconst_0
      // 499: getstatic a/Ha.X La/vQ;
      // 49c: invokevirtual a/Le.s (FLa/t;)V
      // 49f: aload 0
      // 4a0: getfield a/Ha.T La/Le;
      // 4a3: iload 3
      // 4a4: ifeq 4b6
      // 4a7: fconst_1
      // 4a8: goto 4b7
      // 4ab: ldc2_w 8556911947252752686
      // 4ae: lload 9
      // 4b0: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b5: athrow
      // 4b6: fconst_0
      // 4b7: getstatic a/Ha.c La/vQ;
      // 4ba: invokevirtual a/Le.s (FLa/t;)V
      // 4bd: aload 0
      // 4be: getfield a/Ha.S La/Le;
      // 4c1: iload 7
      // 4c3: ifeq 4d5
      // 4c6: fconst_1
      // 4c7: goto 4d6
      // 4ca: ldc2_w 8556911947252752686
      // 4cd: lload 9
      // 4cf: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d4: athrow
      // 4d5: fconst_0
      // 4d6: getstatic a/Ha.Z La/vQ;
      // 4d9: invokevirtual a/Le.s (FLa/t;)V
      // 4dc: lconst_0
      // 4dd: lload 9
      // 4df: lcmp
      // 4e0: ifge 4fe
      // 4e3: ldc2_w 8557296665798886193
      // 4e6: lload 9
      // 4e8: invokedynamic ù (JJ)Z bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ed: ifne 50c
      // 4f0: bipush 2
      // 4f1: anewarray 229
      // 4f4: ldc2_w 8556885667980522472
      // 4f7: lload 9
      // 4f9: invokedynamic ù (Ljava/lang/Object;JJ)V bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4fe: goto 50c
      // 501: ldc2_w 8556911947252752686
      // 504: lload 9
      // 506: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50b: athrow
      // 50c: return
      // 50d: iload 21
      // 50f: iload 20
      // 511: ixor
      // 512: sipush 17706
      // 515: ldc2_w 4686363416544681098
      // 518: lload 9
      // 51a: lxor
      // 51b: invokedynamic q (IJ)I bsm=a/Ha.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 520: ixor
      // 521: tableswitch 31 0 3 -884 -884 -1078 -899
      // 540: aconst_null
      // 541: athrow
      // try (75 -> 78): 79 a/Pl
      // try (95 -> 104): 105 a/Pl
      // try (110 -> 164): 169 a/Pl
      // try (192 -> 201): 202 a/Pl
      // try (207 -> 211): 211 a/Pl
      // try (217 -> 225): 226 a/Pl
      // try (224 -> 276): 277 a/Pl
      // try (281 -> 284): 285 a/Pl
      // try (293 -> 301): 302 a/Pl
      // try (300 -> 352): 353 a/Pl
      // try (357 -> 360): 361 a/Pl
      // try (369 -> 377): 378 a/Pl
      // try (376 -> 428): 429 a/Pl
      // try (433 -> 436): 437 a/Pl
      // try (445 -> 470): 471 a/Pl
      // try (464 -> 521): 522 a/Pl
      // try (526 -> 529): 530 a/Pl
      // try (537 -> 550): 550 a/Pl
      // try (555 -> 563): 563 a/Pl
      // try (568 -> 576): 576 a/Pl
      // try (581 -> 589): 589 a/Pl
      // try (594 -> 602): 602 a/Pl
      // try (607 -> 615): 615 a/Pl
      // try (620 -> 635): 636 a/Pl
   }

   void s(Object[] param1) {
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
      // 004: checkcast java/lang/Float
      // 007: invokevirtual java/lang/Float.floatValue ()F
      // 00a: fstore 7
      // 00c: dup
      // 00d: bipush 7
      // 00f: aaload
      // 010: checkcast java/lang/Integer
      // 013: invokevirtual java/lang/Integer.intValue ()I
      // 016: istore 2
      // 017: dup
      // 018: bipush 3
      // 019: aaload
      // 01a: checkcast a/pD
      // 01d: astore 9
      // 01f: dup
      // 020: bipush 0
      // 021: aaload
      // 022: checkcast a/KN
      // 025: astore 6
      // 027: dup
      // 028: bipush 6
      // 02a: aaload
      // 02b: checkcast java/lang/Long
      // 02e: invokevirtual java/lang/Long.longValue ()J
      // 031: lstore 4
      // 033: dup
      // 034: bipush 5
      // 035: aaload
      // 036: checkcast java/lang/Float
      // 039: invokevirtual java/lang/Float.floatValue ()F
      // 03c: fstore 10
      // 03e: dup
      // 03f: bipush 1
      // 040: aaload
      // 041: checkcast a/Po
      // 044: astore 3
      // 045: pop
      // 046: getstatic a/Ha.a J
      // 049: lload 4
      // 04b: lxor
      // 04c: lstore 4
      // 04e: lload 4
      // 050: dup2
      // 051: ldc2_w 89341790575280
      // 054: lxor
      // 055: lstore 11
      // 057: dup2
      // 058: ldc2_w 25210734610189
      // 05b: lxor
      // 05c: lstore 13
      // 05e: pop2
      // 05f: fload 10
      // 061: ldc 50.0
      // 063: fsub
      // 064: fstore 16
      // 066: fload 10
      // 068: ldc 42.0
      // 06a: fsub
      // 06b: fstore 17
      // 06d: aload 0
      // 06e: lload 13
      // 070: aload 6
      // 072: aload 3
      // 073: aload 0
      // 074: getfield a/Ha.E La/me;
      // 077: sipush 21150
      // 07a: ldc2_w 3735547883765794910
      // 07d: lload 4
      // 07f: lxor
      // 080: invokedynamic i (IJ)Ljava/lang/String; bsm=a/Ha.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: aload 0
      // 086: getfield a/Ha.W La/V0;
      // 089: ldc 80.0
      // 08b: fload 16
      // 08d: fconst_0
      // 08e: fconst_1
      // 08f: aload 9
      // 091: ldc 255.0
      // 093: ldc 100.0
      // 095: aload 0
      // 096: getfield a/Ha.B La/Le;
      // 099: invokevirtual a/Le.D ()F
      // 09c: fmul
      // 09d: fsub
      // 09e: fload 7
      // 0a0: fmul
      // 0a1: f2d
      // 0a2: invokeinterface a/pD.B (D)La/pD; 3
      // 0a7: bipush 11
      // 0a9: anewarray 4
      // 0ac: dup_x1
      // 0ad: swap
      // 0ae: bipush 10
      // 0b0: swap
      // 0b1: aastore
      // 0b2: dup_x1
      // 0b3: swap
      // 0b4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0b7: bipush 9
      // 0b9: swap
      // 0ba: aastore
      // 0bb: dup_x1
      // 0bc: swap
      // 0bd: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0c0: bipush 8
      // 0c2: swap
      // 0c3: aastore
      // 0c4: dup_x1
      // 0c5: swap
      // 0c6: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0c9: bipush 7
      // 0cb: swap
      // 0cc: aastore
      // 0cd: dup_x1
      // 0ce: swap
      // 0cf: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0d2: bipush 6
      // 0d4: swap
      // 0d5: aastore
      // 0d6: dup_x1
      // 0d7: swap
      // 0d8: bipush 5
      // 0d9: swap
      // 0da: aastore
      // 0db: dup_x1
      // 0dc: swap
      // 0dd: bipush 4
      // 0de: swap
      // 0df: aastore
      // 0e0: dup_x1
      // 0e1: swap
      // 0e2: bipush 3
      // 0e3: swap
      // 0e4: aastore
      // 0e5: dup_x1
      // 0e6: swap
      // 0e7: bipush 2
      // 0e8: swap
      // 0e9: aastore
      // 0ea: dup_x1
      // 0eb: swap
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
      // 0f8: invokevirtual a/Ha.a ([Ljava/lang/Object;)V
      // 0fb: aload 0
      // 0fc: getfield a/Ha.T La/Le;
      // 0ff: invokevirtual a/Le.D ()F
      // 102: fstore 18
      // 104: ldc2_w 7387598569936526439
      // 107: lload 4
      // 109: invokedynamic ù (JJ)[La/AY; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: ldc 100.0
      // 110: aload 0
      // 111: getfield a/Ha.Y La/Le;
      // 114: invokevirtual a/Le.D ()F
      // 117: fmul
      // 118: fstore 19
      // 11a: aload 0
      // 11b: lload 13
      // 11d: aload 6
      // 11f: aload 3
      // 120: aload 0
      // 121: getfield a/Ha.i La/me;
      // 124: sipush 24033
      // 127: ldc2_w 1808858380136253221
      // 12a: lload 4
      // 12c: lxor
      // 12d: invokedynamic i (IJ)Ljava/lang/String; bsm=a/Ha.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: aload 0
      // 133: getfield a/Ha.n La/V0;
      // 136: ldc 144.0
      // 138: fload 16
      // 13a: ldc 90.0
      // 13c: fload 18
      // 13e: fmul
      // 13f: fconst_1
      // 140: fload 18
      // 142: fsub
      // 143: aload 9
      // 145: ldc 255.0
      // 147: fconst_1
      // 148: fload 18
      // 14a: fsub
      // 14b: fmul
      // 14c: fload 19
      // 14e: fsub
      // 14f: fload 7
      // 151: fmul
      // 152: f2d
      // 153: invokeinterface a/pD.B (D)La/pD; 3
      // 158: bipush 11
      // 15a: anewarray 4
      // 15d: dup_x1
      // 15e: swap
      // 15f: bipush 10
      // 161: swap
      // 162: aastore
      // 163: dup_x1
      // 164: swap
      // 165: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 168: bipush 9
      // 16a: swap
      // 16b: aastore
      // 16c: dup_x1
      // 16d: swap
      // 16e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 171: bipush 8
      // 173: swap
      // 174: aastore
      // 175: dup_x1
      // 176: swap
      // 177: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 17a: bipush 7
      // 17c: swap
      // 17d: aastore
      // 17e: dup_x1
      // 17f: swap
      // 180: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 183: bipush 6
      // 185: swap
      // 186: aastore
      // 187: dup_x1
      // 188: swap
      // 189: bipush 5
      // 18a: swap
      // 18b: aastore
      // 18c: dup_x1
      // 18d: swap
      // 18e: bipush 4
      // 18f: swap
      // 190: aastore
      // 191: dup_x1
      // 192: swap
      // 193: bipush 3
      // 194: swap
      // 195: aastore
      // 196: dup_x1
      // 197: swap
      // 198: bipush 2
      // 199: swap
      // 19a: aastore
      // 19b: dup_x1
      // 19c: swap
      // 19d: bipush 1
      // 19e: swap
      // 19f: aastore
      // 1a0: dup_x2
      // 1a1: dup_x2
      // 1a2: pop
      // 1a3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1a6: bipush 0
      // 1a7: swap
      // 1a8: aastore
      // 1a9: invokevirtual a/Ha.a ([Ljava/lang/Object;)V
      // 1ac: astore 15
      // 1ae: aload 0
      // 1af: aload 15
      // 1b1: ifnull 34f
      // 1b4: lload 13
      // 1b6: aload 6
      // 1b8: aload 3
      // 1b9: aload 0
      // 1ba: getfield a/Ha.J La/me;
      // 1bd: sipush 32034
      // 1c0: ldc2_w 56793498138912743
      // 1c3: lload 4
      // 1c5: lxor
      // 1c6: invokedynamic i (IJ)Ljava/lang/String; bsm=a/Ha.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cb: aload 0
      // 1cc: getfield a/Ha.n La/V0;
      // 1cf: ldc 144.0
      // 1d1: fload 16
      // 1d3: ldc_w -90.0
      // 1d6: ldc 90.0
      // 1d8: fload 18
      // 1da: fmul
      // 1db: fadd
      // 1dc: fload 18
      // 1de: aload 9
      // 1e0: ldc 255.0
      // 1e2: fload 18
      // 1e4: fmul
      // 1e5: fload 19
      // 1e7: fsub
      // 1e8: fload 7
      // 1ea: fmul
      // 1eb: f2d
      // 1ec: invokeinterface a/pD.B (D)La/pD; 3
      // 1f1: bipush 11
      // 1f3: anewarray 4
      // 1f6: dup_x1
      // 1f7: swap
      // 1f8: bipush 10
      // 1fa: swap
      // 1fb: aastore
      // 1fc: dup_x1
      // 1fd: swap
      // 1fe: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 201: bipush 9
      // 203: swap
      // 204: aastore
      // 205: dup_x1
      // 206: swap
      // 207: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 20a: bipush 8
      // 20c: swap
      // 20d: aastore
      // 20e: dup_x1
      // 20f: swap
      // 210: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 213: bipush 7
      // 215: swap
      // 216: aastore
      // 217: dup_x1
      // 218: swap
      // 219: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 21c: bipush 6
      // 21e: swap
      // 21f: aastore
      // 220: dup_x1
      // 221: swap
      // 222: bipush 5
      // 223: swap
      // 224: aastore
      // 225: dup_x1
      // 226: swap
      // 227: bipush 4
      // 228: swap
      // 229: aastore
      // 22a: dup_x1
      // 22b: swap
      // 22c: bipush 3
      // 22d: swap
      // 22e: aastore
      // 22f: dup_x1
      // 230: swap
      // 231: bipush 2
      // 232: swap
      // 233: aastore
      // 234: dup_x1
      // 235: swap
      // 236: bipush 1
      // 237: swap
      // 238: aastore
      // 239: dup_x2
      // 23a: dup_x2
      // 23b: pop
      // 23c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 23f: bipush 0
      // 240: swap
      // 241: aastore
      // 242: invokevirtual a/Ha.a ([Ljava/lang/Object;)V
      // 245: aload 0
      // 246: lload 13
      // 248: aload 6
      // 24a: aload 3
      // 24b: aload 0
      // 24c: getfield a/Ha.d La/me;
      // 24f: sipush 7853
      // 252: ldc2_w 3451061691161330794
      // 255: lload 4
      // 257: lxor
      // 258: invokedynamic i (IJ)Ljava/lang/String; bsm=a/Ha.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25d: aload 0
      // 25e: getfield a/Ha.y La/V0;
      // 261: ldc 208.0
      // 263: fload 16
      // 265: fconst_0
      // 266: fconst_1
      // 267: aload 9
      // 269: ldc 255.0
      // 26b: ldc 100.0
      // 26d: aload 0
      // 26e: getfield a/Ha.U La/Le;
      // 271: invokevirtual a/Le.D ()F
      // 274: fmul
      // 275: fsub
      // 276: fload 7
      // 278: fmul
      // 279: f2d
      // 27a: invokeinterface a/pD.B (D)La/pD; 3
      // 27f: bipush 11
      // 281: anewarray 4
      // 284: dup_x1
      // 285: swap
      // 286: bipush 10
      // 288: swap
      // 289: aastore
      // 28a: dup_x1
      // 28b: swap
      // 28c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 28f: bipush 9
      // 291: swap
      // 292: aastore
      // 293: dup_x1
      // 294: swap
      // 295: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 298: bipush 8
      // 29a: swap
      // 29b: aastore
      // 29c: dup_x1
      // 29d: swap
      // 29e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2a1: bipush 7
      // 2a3: swap
      // 2a4: aastore
      // 2a5: dup_x1
      // 2a6: swap
      // 2a7: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2aa: bipush 6
      // 2ac: swap
      // 2ad: aastore
      // 2ae: dup_x1
      // 2af: swap
      // 2b0: bipush 5
      // 2b1: swap
      // 2b2: aastore
      // 2b3: dup_x1
      // 2b4: swap
      // 2b5: bipush 4
      // 2b6: swap
      // 2b7: aastore
      // 2b8: dup_x1
      // 2b9: swap
      // 2ba: bipush 3
      // 2bb: swap
      // 2bc: aastore
      // 2bd: dup_x1
      // 2be: swap
      // 2bf: bipush 2
      // 2c0: swap
      // 2c1: aastore
      // 2c2: dup_x1
      // 2c3: swap
      // 2c4: bipush 1
      // 2c5: swap
      // 2c6: aastore
      // 2c7: dup_x2
      // 2c8: dup_x2
      // 2c9: pop
      // 2ca: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2cd: bipush 0
      // 2ce: swap
      // 2cf: aastore
      // 2d0: invokevirtual a/Ha.a ([Ljava/lang/Object;)V
      // 2d3: aload 0
      // 2d4: aload 6
      // 2d6: aload 3
      // 2d7: aload 9
      // 2d9: fload 7
      // 2db: fload 16
      // 2dd: fload 17
      // 2df: lload 11
      // 2e1: bipush 7
      // 2e3: anewarray 4
      // 2e6: dup_x2
      // 2e7: dup_x2
      // 2e8: pop
      // 2e9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2ec: bipush 6
      // 2ee: swap
      // 2ef: aastore
      // 2f0: dup_x1
      // 2f1: swap
      // 2f2: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2f5: bipush 5
      // 2f6: swap
      // 2f7: aastore
      // 2f8: dup_x1
      // 2f9: swap
      // 2fa: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2fd: bipush 4
      // 2fe: swap
      // 2ff: aastore
      // 300: dup_x1
      // 301: swap
      // 302: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 305: bipush 3
      // 306: swap
      // 307: aastore
      // 308: dup_x1
      // 309: swap
      // 30a: bipush 2
      // 30b: swap
      // 30c: aastore
      // 30d: dup_x1
      // 30e: swap
      // 30f: bipush 1
      // 310: swap
      // 311: aastore
      // 312: dup_x1
      // 313: swap
      // 314: bipush 0
      // 315: swap
      // 316: aastore
      // 317: invokevirtual a/Ha.h ([Ljava/lang/Object;)V
      // 31a: aload 0
      // 31b: getfield a/Ha.r La/nP;
      // 31e: ifnonnull 34e
      // 321: goto 32f
      // 324: ldc2_w 7387906072149815657
      // 327: lload 4
      // 329: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32e: athrow
      // 32f: aload 0
      // 330: aload 3
      // 331: getstatic a/od.L La/od;
      // 334: aload 1
      // 335: bipush 2
      // 336: aaload
      // 337: checkcast a/vZ
      // 33a: invokevirtual a/Po.x (La/pD;La/vZ;)La/nP;
      // 33d: putfield a/Ha.r La/nP;
      // 340: goto 34e
      // 343: ldc2_w 7387906072149815657
      // 346: lload 4
      // 348: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34d: athrow
      // 34e: aload 0
      // 34f: getfield a/Ha.r La/nP;
      // 352: iload 2
      // 353: lload 4
      // 355: lconst_1
      // 356: lcmp
      // 357: ifle 380
      // 35a: aload 15
      // 35c: ifnull 380
      // 35f: bipush 1
      // 360: if_icmpeq 384
      // 363: goto 371
      // 366: ldc2_w 7387906072149815657
      // 369: lload 4
      // 36b: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 370: athrow
      // 371: iload 2
      // 372: goto 380
      // 375: ldc2_w 7387906072149815657
      // 378: lload 4
      // 37a: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37f: athrow
      // 380: bipush 2
      // 381: if_icmpne 39c
      // 384: aload 9
      // 386: fload 7
      // 388: f2d
      // 389: invokeinterface a/pD.c (D)La/pD; 3
      // 38e: goto 3aa
      // 391: ldc2_w 7387906072149815657
      // 394: lload 4
      // 396: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39b: athrow
      // 39c: aload 9
      // 39e: ldc_w 0.5
      // 3a1: fload 7
      // 3a3: fmul
      // 3a4: f2d
      // 3a5: invokeinterface a/pD.c (D)La/pD; 3
      // 3aa: getstatic a/Ha.v La/vQ;
      // 3ad: invokeinterface a/nP.Q (La/pD;La/t;)V 3
      // 3b2: aload 0
      // 3b3: getfield a/Ha.m La/me;
      // 3b6: aload 3
      // 3b7: iload 2
      // 3b8: lload 4
      // 3ba: lconst_0
      // 3bb: lcmp
      // 3bc: ifle 3e2
      // 3bf: bipush 2
      // 3c0: if_icmpne 3df
      // 3c3: sipush 21511
      // 3c6: ldc2_w 8986436046090211009
      // 3c9: lload 4
      // 3cb: lxor
      // 3cc: invokedynamic i (IJ)Ljava/lang/String; bsm=a/Ha.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d1: goto 3ed
      // 3d4: ldc2_w 7387906072149815657
      // 3d7: lload 4
      // 3d9: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3de: athrow
      // 3df: sipush 20654
      // 3e2: ldc2_w 6819903820759370351
      // 3e5: lload 4
      // 3e7: lxor
      // 3e8: invokedynamic i (IJ)Ljava/lang/String; bsm=a/Ha.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ed: ldc 16.0
      // 3ef: invokevirtual a/me.R (La/Po;Ljava/lang/String;F)Z
      // 3f2: ifeq 456
      // 3f5: aload 6
      // 3f7: aload 0
      // 3f8: getfield a/Ha.N La/V0;
      // 3fb: ldc 272.0
      // 3fd: fload 17
      // 3ff: ldc 16.0
      // 401: bipush 5
      // 402: anewarray 4
      // 405: dup_x1
      // 406: swap
      // 407: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 40a: bipush 4
      // 40b: swap
      // 40c: aastore
      // 40d: dup_x1
      // 40e: swap
      // 40f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 412: bipush 3
      // 413: swap
      // 414: aastore
      // 415: dup_x1
      // 416: swap
      // 417: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 41a: bipush 2
      // 41b: swap
      // 41c: aastore
      // 41d: dup_x1
      // 41e: swap
      // 41f: bipush 1
      // 420: swap
      // 421: aastore
      // 422: dup_x1
      // 423: swap
      // 424: bipush 0
      // 425: swap
      // 426: aastore
      // 427: invokestatic a/Ha.R ([Ljava/lang/Object;)V
      // 42a: aload 0
      // 42b: getfield a/Ha.m La/me;
      // 42e: aload 6
      // 430: ldc 272.0
      // 432: fload 17
      // 434: ldc 16.0
      // 436: ldc 16.0
      // 438: fconst_0
      // 439: fconst_1
      // 43a: aload 0
      // 43b: getfield a/Ha.r La/nP;
      // 43e: invokevirtual a/me.u (La/KN;FFFFFFLa/Is;)V
      // 441: aload 6
      // 443: invokeinterface a/KN.p ()V 1
      // 448: goto 456
      // 44b: ldc2_w 7387906072149815657
      // 44e: lload 4
      // 450: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 455: athrow
      // 456: aload 15
      // 458: ifnonnull 490
      // 45b: ldc2_w 7388113642377200069
      // 45e: lload 4
      // 460: invokedynamic ù (JJ)Z bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 465: ifeq 485
      // 468: goto 476
      // 46b: ldc2_w 7387906072149815657
      // 46e: lload 4
      // 470: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 475: athrow
      // 476: bipush 0
      // 477: goto 486
      // 47a: ldc2_w 7387906072149815657
      // 47d: lload 4
      // 47f: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 484: athrow
      // 485: bipush 1
      // 486: ldc2_w 7387747598707147633
      // 489: lload 4
      // 48b: invokedynamic ù (ZJJ)V bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 490: return
      // try (267 -> 511): 512 a/Pl
      // try (270 -> 525): 526 a/Pl
      // try (531 -> 541): 542 a/Pl
      // try (539 -> 547): 548 a/Pl
      // try (552 -> 559): 559 a/Pl
      // try (569 -> 587): 587 a/Pl
      // try (596 -> 650): 651 a/Pl
      // try (655 -> 661): 662 a/Pl
      // try (657 -> 668): 668 a/Pl
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Nullable CJa m(Object[] var1) {
      long var27;
      label139: {
         float var2 = (Float)var1[1];
         float var5 = (Float)var1[2];
         long var3 = (Long)var1[0];
         float var6 = (Float)var1[3];
         var27 = a ^ var3;
         long var7 = var27 ^ 22431318198782L;
         AY[] var10000 = d<"ù">(6012025785578236302L, var27);
         float var15 = var6 - 50.0F;
         float var16 = var6 - 42.0F;
         AY[] var14 = var10000;
         float var48 = var2;
         if (var14 != null) {
            float var9 = 32.0F;
            float var10 = var15;
            float var11 = 80.0F;
            float var12 = var5;
            float var13 = var2;
            if (0L > var27) {
               break label139;
            }

            try {
               Object[] var10007 = new Object[]{null, null, null, null, null, var9};
               var10007[4] = var10;
               var10007[3] = var11;
               var10007[2] = var12;
               var10007[1] = var13;
               var10007[0] = var7;
               if (M(var10007)) {
                  this.W.c();
                  this.W.Y(-1);
                  break label139;
               }
            } catch (Pl var26) {
               throw d<"ù">(var26, 6011770269114418304L, var27);
            }

            var48 = var2;
         }

         label140: {
            float var10001 = var5;
            AY[] var10002 = var14;
            if (1L <= var27) {
               if (var14 != null) {
                  float var28 = 32.0F;
                  float var32 = var15;
                  float var36 = 144.0F;
                  float var40 = var5;
                  float var44 = var48;
                  if (1L > var27) {
                     break label140;
                  }

                  try {
                     Object[] var50 = new Object[]{null, null, null, null, null, var28};
                     var50[4] = var32;
                     var50[3] = var36;
                     var50[2] = var40;
                     var50[1] = var44;
                     var50[0] = var7;
                     if (M(var50)) {
                        this.n.c();
                        break label140;
                     }
                  } catch (Pl var25) {
                     throw d<"ù">(var25, 6011770269114418304L, var27);
                  }

                  var48 = var2;
                  var10001 = var5;
               }

               var10002 = var14;
            }

            label142: {
               if (var10002 != null) {
                  float var29 = 32.0F;
                  float var33 = var15;
                  float var37 = 208.0F;
                  float var41 = var10001;
                  float var45 = var48;
                  if (var27 < 1L) {
                     break label142;
                  }

                  try {
                     Object[] var51 = new Object[]{null, null, null, null, null, var29};
                     var51[4] = var33;
                     var51[3] = var37;
                     var51[2] = var41;
                     var51[1] = var45;
                     var51[0] = var7;
                     if (M(var51)) {
                        this.y.c();
                        this.y.Y(1);
                        break label142;
                     }
                  } catch (Pl var24) {
                     throw d<"ù">(var24, 6011770269114418304L, var27);
                  }

                  var48 = var2;
                  var10001 = var5;
               }

               label143: {
                  float var49 = 272.0F;
                  float var10003 = var16;
                  if (var14 != null) {
                     float var30 = 16.0F;
                     float var34 = var16;
                     float var38 = 272.0F;
                     float var42 = var10001;
                     float var46 = var48;
                     if (var27 <= 1L) {
                        break label143;
                     }

                     try {
                        Object[] var52 = new Object[]{null, null, null, null, null, var30};
                        var52[4] = var34;
                        var52[3] = var38;
                        var52[2] = var42;
                        var52[1] = var46;
                        var52[0] = var7;
                        if (M(var52)) {
                           this.N.c();
                           break label143;
                        }
                     } catch (Pl var23) {
                        throw d<"ù">(var23, 6011770269114418304L, var27);
                     }

                     var48 = var2;
                     var10001 = var5;
                     var49 = 32.0F;
                     var10003 = var15;
                  }

                  float var31 = 32.0F;
                  float var35 = var10003;
                  float var39 = var49;
                  float var43 = var10001;
                  float var47 = var48;
                  if (2530646349805374469L >= var27) {
                     try {
                        Object[] var53 = new Object[]{null, null, null, null, null, var31};
                        var53[4] = var35;
                        var53[3] = var39;
                        var53[2] = var43;
                        var53[1] = var47;
                        var53[0] = var7;
                        if (!M(var53)) {
                           return null;
                        }

                        this.o.c();
                     } catch (Pl var22) {
                        throw d<"ù">(var22, 6011770269114418304L, var27);
                     }
                  }

                  try {
                     return CJa.I;
                  } catch (Pl var21) {
                     throw d<"ù">(var21, 6011770269114418304L, var27);
                  }
               }

               try {
                  return CJa.k;
               } catch (Pl var20) {
                  throw d<"ù">(var20, 6011770269114418304L, var27);
               }
            }

            try {
               return CJa.W;
            } catch (Pl var19) {
               throw d<"ù">(var19, 6011770269114418304L, var27);
            }
         }

         try {
            return CJa.G;
         } catch (Pl var18) {
            throw d<"ù">(var18, 6011770269114418304L, var27);
         }
      }

      try {
         return CJa.p;
      } catch (Pl var17) {
         throw d<"ù">(var17, 6011770269114418304L, var27);
      }
   }

   private void h(Object[] param1) {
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
      // 004: checkcast a/Po
      // 007: astore 6
      // 009: dup
      // 00a: bipush 3
      // 00b: aaload
      // 00c: checkcast java/lang/Float
      // 00f: invokevirtual java/lang/Float.floatValue ()F
      // 012: fstore 4
      // 014: dup
      // 015: bipush 5
      // 016: aaload
      // 017: checkcast java/lang/Float
      // 01a: invokevirtual java/lang/Float.floatValue ()F
      // 01d: fstore 7
      // 01f: dup
      // 020: bipush 2
      // 021: aaload
      // 022: checkcast a/pD
      // 025: astore 5
      // 027: dup
      // 028: bipush 6
      // 02a: aaload
      // 02b: checkcast java/lang/Long
      // 02e: invokevirtual java/lang/Long.longValue ()J
      // 031: lstore 2
      // 032: dup
      // 033: bipush 4
      // 034: aaload
      // 035: checkcast java/lang/Float
      // 038: invokevirtual java/lang/Float.floatValue ()F
      // 03b: fstore 9
      // 03d: dup
      // 03e: bipush 0
      // 03f: aaload
      // 040: checkcast a/KN
      // 043: astore 8
      // 045: pop
      // 046: getstatic a/Ha.a J
      // 049: lload 2
      // 04a: lxor
      // 04b: lstore 2
      // 04c: ldc2_w 8222751853627640060
      // 04f: lload 2
      // 050: invokedynamic ù (JJ)[La/AY; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: astore 10
      // 057: aload 10
      // 059: aload 0
      // 05a: getfield a/Ha.S La/Le;
      // 05d: invokevirtual a/Le.D ()F
      // 060: fstore 11
      // 062: ifnull 108
      // 065: fload 11
      // 067: ldc_w 0.01
      // 06a: fcmpl
      // 06b: ifle 0d3
      // 06e: goto 07b
      // 071: ldc2_w 8222461943602603506
      // 074: lload 2
      // 075: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: athrow
      // 07b: aload 0
      // 07c: getfield a/Ha.O La/ZE;
      // 07f: invokevirtual a/ZE.h ()J
      // 082: sipush 4438
      // 085: ldc2_w 7496553101875406556
      // 088: lload 2
      // 089: lxor
      // 08a: invokedynamic q (IJ)J bsm=a/Ha.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: lrem
      // 090: l2f
      // 091: ldc_w 9.0E8
      // 094: fdiv
      // 095: ldc 4.0
      // 097: fmul
      // 098: ldc 90.0
      // 09a: fmul
      // 09b: ldc 90.0
      // 09d: fsub
      // 09e: fstore 12
      // 0a0: aload 8
      // 0a2: ldc_w 48.0
      // 0a5: fload 7
      // 0a7: ldc_w 8.0
      // 0aa: fadd
      // 0ab: ldc_w 8.0
      // 0ae: fconst_2
      // 0af: fload 12
      // 0b1: fload 12
      // 0b3: ldc_w 270.0
      // 0b6: fadd
      // 0b7: aload 6
      // 0b9: aload 5
      // 0bb: ldc_w 220.0
      // 0be: fload 11
      // 0c0: fmul
      // 0c1: fload 4
      // 0c3: fmul
      // 0c4: f2d
      // 0c5: invokeinterface a/pD.B (D)La/pD; 3
      // 0ca: invokevirtual a/Po.q (La/pD;)La/Is;
      // 0cd: invokeinterface a/KN.L (FFFFFFLa/Is;)V 8
      // 0d2: return
      // 0d3: aload 8
      // 0d5: aload 0
      // 0d6: getfield a/Ha.o La/V0;
      // 0d9: ldc 32.0
      // 0db: fload 9
      // 0dd: ldc 32.0
      // 0df: bipush 5
      // 0e0: anewarray 4
      // 0e3: dup_x1
      // 0e4: swap
      // 0e5: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0e8: bipush 4
      // 0e9: swap
      // 0ea: aastore
      // 0eb: dup_x1
      // 0ec: swap
      // 0ed: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0f0: bipush 3
      // 0f1: swap
      // 0f2: aastore
      // 0f3: dup_x1
      // 0f4: swap
      // 0f5: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0f8: bipush 2
      // 0f9: swap
      // 0fa: aastore
      // 0fb: dup_x1
      // 0fc: swap
      // 0fd: bipush 1
      // 0fe: swap
      // 0ff: aastore
      // 100: dup_x1
      // 101: swap
      // 102: bipush 0
      // 103: swap
      // 104: aastore
      // 105: invokestatic a/Ha.R ([Ljava/lang/Object;)V
      // 108: ldc_w 1.5
      // 10b: fconst_2
      // 10c: invokestatic java/lang/Math.max (FF)F
      // 10f: fstore 12
      // 111: ldc 16.0
      // 113: fload 12
      // 115: ldc 4.0
      // 117: fmul
      // 118: fsub
      // 119: ldc_w 3.0
      // 11c: fdiv
      // 11d: fstore 13
      // 11f: ldc_w 10.666667
      // 122: fstore 14
      // 124: ldc 40.0
      // 126: ldc 16.0
      // 128: fload 14
      // 12a: fsub
      // 12b: fconst_2
      // 12c: fdiv
      // 12d: fadd
      // 12e: fstore 15
      // 130: aload 0
      // 131: getfield a/Ha.l La/Hp;
      // 134: fload 12
      // 136: fconst_2
      // 137: fdiv
      // 138: f2d
      // 139: invokevirtual a/Hp.d (D)La/G4;
      // 13c: astore 16
      // 13e: aload 6
      // 140: aload 5
      // 142: ldc 255.0
      // 144: ldc 100.0
      // 146: aload 0
      // 147: getfield a/Ha.e La/Le;
      // 14a: invokevirtual a/Le.D ()F
      // 14d: fmul
      // 14e: fsub
      // 14f: fload 4
      // 151: fmul
      // 152: f2d
      // 153: invokeinterface a/pD.B (D)La/pD; 3
      // 158: invokevirtual a/Po.q (La/pD;)La/Is;
      // 15b: astore 17
      // 15d: bipush 0
      // 15e: istore 18
      // 160: iload 18
      // 162: i2f
      // 163: ldc 4.0
      // 165: fcmpg
      // 166: ifge 210
      // 169: aload 10
      // 16b: ifnull 21d
      // 16e: iload 18
      // 170: aload 10
      // 172: ifnull 1a2
      // 175: goto 182
      // 178: ldc2_w 8222461943602603506
      // 17b: lload 2
      // 17c: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: athrow
      // 182: bipush 2
      // 183: irem
      // 184: ifne 1a5
      // 187: goto 194
      // 18a: ldc2_w 8222461943602603506
      // 18d: lload 2
      // 18e: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: athrow
      // 194: bipush 1
      // 195: goto 1a2
      // 198: ldc2_w 8222461943602603506
      // 19b: lload 2
      // 19c: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: athrow
      // 1a2: goto 1a6
      // 1a5: bipush 0
      // 1a6: istore 19
      // 1a8: aload 8
      // 1aa: iload 19
      // 1ac: ifeq 1be
      // 1af: ldc 40.0
      // 1b1: goto 1c0
      // 1b4: ldc2_w 8222461943602603506
      // 1b7: lload 2
      // 1b8: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: athrow
      // 1be: fload 15
      // 1c0: fload 7
      // 1c2: lconst_0
      // 1c3: lload 2
      // 1c4: lcmp
      // 1c5: ifgt 1d7
      // 1c8: fload 12
      // 1ca: fload 13
      // 1cc: fadd
      // 1cd: aload 10
      // 1cf: ifnull 1f8
      // 1d2: iload 18
      // 1d4: i2f
      // 1d5: fmul
      // 1d6: fadd
      // 1d7: iload 19
      // 1d9: ifeq 1fb
      // 1dc: goto 1e9
      // 1df: ldc2_w 8222461943602603506
      // 1e2: lload 2
      // 1e3: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: athrow
      // 1e9: ldc 16.0
      // 1eb: goto 1f8
      // 1ee: ldc2_w 8222461943602603506
      // 1f1: lload 2
      // 1f2: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: athrow
      // 1f8: goto 1fd
      // 1fb: fload 14
      // 1fd: fload 12
      // 1ff: aload 16
      // 201: aload 17
      // 203: invokeinterface a/KN.R (FFFFLa/G4;La/Is;)V 7
      // 208: aload 10
      // 20a: iinc 18 1
      // 20d: ifnonnull 160
      // 210: lload 2
      // 211: lconst_1
      // 212: lcmp
      // 213: iflt 169
      // 216: aload 8
      // 218: invokeinterface a/KN.p ()V 1
      // 21d: return
      // try (54 -> 59): 60 a/Pl
      // try (195 -> 200): 201 a/Pl
      // try (197 -> 208): 209 a/Pl
      // try (205 -> 214): 215 a/Pl
      // try (222 -> 227): 227 a/Pl
      // try (232 -> 248): 249 a/Pl
      // try (242 -> 254): 255 a/Pl
   }

   private void a(Object[] param1) {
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
      // 04: checkcast a/KN
      // 07: astore 13
      // 09: dup
      // 0a: bipush 6
      // 0c: aaload
      // 0d: checkcast java/lang/Float
      // 10: invokevirtual java/lang/Float.floatValue ()F
      // 13: fstore 5
      // 15: dup
      // 16: bipush 0
      // 17: aaload
      // 18: checkcast java/lang/Long
      // 1b: invokevirtual java/lang/Long.longValue ()J
      // 1e: lstore 7
      // 20: dup
      // 21: bipush 5
      // 22: aaload
      // 23: checkcast a/V0
      // 26: astore 10
      // 28: dup
      // 29: bipush 3
      // 2a: aaload
      // 2b: checkcast a/me
      // 2e: astore 3
      // 2f: dup
      // 30: bipush 2
      // 31: aaload
      // 32: checkcast a/Po
      // 35: astore 4
      // 37: dup
      // 38: bipush 7
      // 3a: aaload
      // 3b: checkcast java/lang/Float
      // 3e: invokevirtual java/lang/Float.floatValue ()F
      // 41: fstore 11
      // 43: pop
      // 44: getstatic a/Ha.a J
      // 47: lload 7
      // 49: lxor
      // 4a: lstore 7
      // 4c: ldc2_w 3431833707285599553
      // 4f: lload 7
      // 51: invokedynamic ù (JJ)[La/AY; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: astore 14
      // 58: aload 3
      // 59: aload 14
      // 5b: ifnull bc
      // 5e: aload 4
      // 60: aload 1
      // 61: bipush 4
      // 62: aaload
      // 63: checkcast java/lang/String
      // 66: ldc 32.0
      // 68: invokevirtual a/me.R (La/Po;Ljava/lang/String;F)Z
      // 6b: ifne 88
      // 6e: goto 7c
      // 71: ldc2_w 3432106025120479311
      // 74: lload 7
      // 76: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: athrow
      // 7c: return
      // 7d: ldc2_w 3432106025120479311
      // 80: lload 7
      // 82: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: athrow
      // 88: aload 13
      // 8a: aload 10
      // 8c: fload 5
      // 8e: fload 11
      // 90: ldc 32.0
      // 92: bipush 5
      // 93: anewarray 4
      // 96: dup_x1
      // 97: swap
      // 98: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 9b: bipush 4
      // 9c: swap
      // 9d: aastore
      // 9e: dup_x1
      // 9f: swap
      // a0: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // a3: bipush 3
      // a4: swap
      // a5: aastore
      // a6: dup_x1
      // a7: swap
      // a8: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // ab: bipush 2
      // ac: swap
      // ad: aastore
      // ae: dup_x1
      // af: swap
      // b0: bipush 1
      // b1: swap
      // b2: aastore
      // b3: dup_x1
      // b4: swap
      // b5: bipush 0
      // b6: swap
      // b7: aastore
      // b8: invokestatic a/Ha.R ([Ljava/lang/Object;)V
      // bb: aload 3
      // bc: aload 13
      // be: fload 5
      // c0: fload 11
      // c2: ldc 32.0
      // c4: ldc 32.0
      // c6: aload 1
      // c7: bipush 8
      // c9: aaload
      // ca: checkcast java/lang/Float
      // cd: invokevirtual java/lang/Float.floatValue ()F
      // d0: aload 1
      // d1: bipush 9
      // d3: aaload
      // d4: checkcast java/lang/Float
      // d7: invokevirtual java/lang/Float.floatValue ()F
      // da: aload 4
      // dc: aload 1
      // dd: bipush 10
      // df: aaload
      // e0: checkcast a/pD
      // e3: invokevirtual a/Po.q (La/pD;)La/Is;
      // e6: invokevirtual a/me.u (La/KN;FFFFFFLa/Is;)V
      // e9: aload 13
      // eb: invokeinterface a/KN.p ()V 1
      // f0: return
      // try (48 -> 59): 60 a/Pl
      // try (51 -> 65): 65 a/Pl
   }

   private static void R(Object[] var0) {
      float var1 = (Float)var0[3];
      V0 var4 = (V0)var0[1];
      float var5 = (Float)var0[4];
      float var3 = (Float)var0[2];
      KN var2 = (KN)var0[0];
      float var6 = var3 + var5 / 2.0F;
      float var7 = var1 + var5 / 2.0F;
      var2.R();
      var2.j(var4.A() + var6, var7);
      var2.V(var4.p(), var4.p());
      var2.j(-var6, -var7);
   }

   private static boolean M(Object[] param0) {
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
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Float
      // 11: invokevirtual java/lang/Float.floatValue ()F
      // 14: fstore 5
      // 16: dup
      // 17: bipush 3
      // 18: aaload
      // 19: checkcast java/lang/Float
      // 1c: invokevirtual java/lang/Float.floatValue ()F
      // 1f: fstore 7
      // 21: dup
      // 22: bipush 4
      // 23: aaload
      // 24: checkcast java/lang/Float
      // 27: invokevirtual java/lang/Float.floatValue ()F
      // 2a: fstore 4
      // 2c: dup
      // 2d: bipush 5
      // 2e: aaload
      // 2f: checkcast java/lang/Float
      // 32: invokevirtual java/lang/Float.floatValue ()F
      // 35: fstore 1
      // 36: dup
      // 37: bipush 2
      // 38: aaload
      // 39: checkcast java/lang/Float
      // 3c: invokevirtual java/lang/Float.floatValue ()F
      // 3f: fstore 6
      // 41: pop
      // 42: getstatic a/Ha.a J
      // 45: lload 2
      // 46: lxor
      // 47: lstore 2
      // 48: ldc2_w 6105284890880126555
      // 4b: lload 2
      // 4c: invokedynamic ù (JJ)[La/AY; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: astore 8
      // 53: fload 5
      // 55: aload 8
      // 57: ifnull 7c
      // 5a: fload 7
      // 5c: fcmpl
      // 5d: iflt f6
      // 60: goto 6d
      // 63: ldc2_w 6105558308226646869
      // 66: lload 2
      // 67: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: fload 5
      // 6f: goto 7c
      // 72: ldc2_w 6105558308226646869
      // 75: lload 2
      // 76: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: athrow
      // 7c: fload 7
      // 7e: lload 2
      // 7f: lconst_0
      // 80: lcmp
      // 81: iflt c5
      // 84: fload 1
      // 85: fadd
      // 86: aload 8
      // 88: ifnull c5
      // 8b: fcmpg
      // 8c: ifgt f6
      // 8f: goto 9c
      // 92: ldc2_w 6105558308226646869
      // 95: lload 2
      // 96: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: athrow
      // 9c: fload 6
      // 9e: lconst_1
      // 9f: lload 2
      // a0: lcmp
      // a1: ifgt d8
      // a4: aload 8
      // a6: ifnull d8
      // a9: goto b6
      // ac: ldc2_w 6105558308226646869
      // af: lload 2
      // b0: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5: athrow
      // b6: fload 4
      // b8: goto c5
      // bb: ldc2_w 6105558308226646869
      // be: lload 2
      // bf: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c4: athrow
      // c5: fcmpl
      // c6: iflt f6
      // c9: fload 6
      // cb: goto d8
      // ce: ldc2_w 6105558308226646869
      // d1: lload 2
      // d2: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d7: athrow
      // d8: fload 4
      // da: fload 1
      // db: fadd
      // dc: fcmpg
      // dd: aload 8
      // df: ifnull f3
      // e2: ifgt f6
      // e5: goto f2
      // e8: ldc2_w 6105558308226646869
      // eb: lload 2
      // ec: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ha.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f1: athrow
      // f2: bipush 1
      // f3: goto f7
      // f6: bipush 0
      // f7: ireturn
      // try (46 -> 52): 53 a/Pl
      // try (49 -> 58): 59 a/Pl
      // try (63 -> 74): 75 a/Pl
      // try (72 -> 86): 87 a/Pl
      // try (79 -> 92): 93 a/Pl
      // try (97 -> 100): 101 a/Pl
      // try (105 -> 112): 113 a/Pl
   }

   static {
      long var31 = a ^ 35233016589765L;
      a();
      Cipher var22;
      Cipher var10000 = var22 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var23 = 1; var23 < 8; var23++) {
         var10003[var23] = (byte)(var31 << var23 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var29 = new String[6];
      int var27 = 0;
      String var26 = "J¹Hßtð ºÊVÛ\u0018Í¶\u0092\u0016E03é\u000fB¦\u0080%\u0014ì\u001c\u000b\\\u0018' Ã\"H³¨íÓ\u0013¤e[gÑ)\f¡çÈÏ\t±\u0016ñ\u0085!0\u009dÊ´,m\u0094\u0010\u008cê³\u000bø\u0011á¡\t\u0080\\´\b_¿\u001e ¨êaµÿ\u0095Ú\u001cá\f2\u000f¨\u0085DN\u0005¤\t\u0018«\u0087í\u0007r~\u00828:oLÏ";
      int var28 = "J¹Hßtð ºÊVÛ\u0018Í¶\u0092\u0016E03é\u000fB¦\u0080%\u0014ì\u001c\u000b\\\u0018' Ã\"H³¨íÓ\u0013¤e[gÑ)\f¡çÈÏ\t±\u0016ñ\u0085!0\u009dÊ´,m\u0094\u0010\u008cê³\u000bø\u0011á¡\t\u0080\\´\b_¿\u001e ¨êaµÿ\u0095Ú\u001cá\f2\u000f¨\u0085DN\u0005¤\t\u0018«\u0087í\u0007r~\u00828:oLÏ"
         .length();
      char var25 = ' ';
      int var36 = -1;

      label81:
      while (true) {
         String var37 = var26.substring(++var36, var36 + var25);
         int var10001 = -1;

         while (true) {
            byte[] var30 = var22.doFinal(var37.getBytes("ISO-8859-1"));
            String var53 = a(var30).intern();
            switch (var10001) {
               case 0:
                  var29[var27++] = var53;
                  if ((var36 += var25) >= var28) {
                     b = var29;
                     g = new ConcurrentHashMap();
                     z = new HashMap(13);
                     Cipher var11;
                     var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var12 = 1; var12 < 8; var12++) {
                        var10003[var12] = (byte)(var31 << var12 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var17 = new long[4];
                     int var14 = 0;
                     String var15 = "¢Ì\u0017*ù\u0095\u0014\u0001X\u009cçÖ4\u0081À2";
                     int var16 = "¢Ì\u0017*ù\u0095\u0014\u0001X\u009cçÖ4\u0081À2".length();
                     byte var13 = 0;

                     label63:
                     while (true) {
                        var10001 = var13;
                        var13 += 8;
                        byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
                        long[] var40 = var17;
                        var10001 = var14++;
                        long var57 = (var18[0] & 255L) << 56
                           | (var18[1] & 255L) << 48
                           | (var18[2] & 255L) << 40
                           | (var18[3] & 255L) << 32
                           | (var18[4] & 255L) << 24
                           | (var18[5] & 255L) << 16
                           | (var18[6] & 255L) << 8
                           | var18[7] & 255L;
                        byte var63 = -1;

                        while (true) {
                           long var19 = var57;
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
                           long var68 = (var21[0] & 255L) << 56
                              | (var21[1] & 255L) << 48
                              | (var21[2] & 255L) << 40
                              | (var21[3] & 255L) << 32
                              | (var21[4] & 255L) << 24
                              | (var21[5] & 255L) << 16
                              | (var21[6] & 255L) << 8
                              | var21[7] & 255L;
                           switch (var63) {
                              case 0:
                                 var40[var10001] = var68;
                                 if (var13 >= var16) {
                                    u = var17;
                                    x = new ConcurrentHashMap();
                                    H = new HashMap(13);
                                    Cipher var0;
                                    var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)(var31 << var1 * 8 >>> 56);
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long[] var6 = new long[5];
                                    int var3 = 0;
                                    String var4 = "s9Ø\u000b8Á¤ò0ü^ap\u0086§lzÑkÍWÌ0\u0090";
                                    int var5 = "s9Ø\u000b8Á¤ò0ü^ap\u0086§lzÑkÍWÌ0\u0090".length();
                                    byte var2 = 0;

                                    label47:
                                    while (true) {
                                       int var49 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var49, var2).getBytes("ISO-8859-1");
                                       long[] var42 = var6;
                                       var49 = var3++;
                                       long var60 = (var7[0] & 255L) << 56
                                          | (var7[1] & 255L) << 48
                                          | (var7[2] & 255L) << 40
                                          | (var7[3] & 255L) << 32
                                          | (var7[4] & 255L) << 24
                                          | (var7[5] & 255L) << 16
                                          | (var7[6] & 255L) << 8
                                          | var7[7] & 255L;
                                       byte var66 = -1;

                                       while (true) {
                                          long var8 = var60;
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
                                          var68 = (var10[0] & 255L) << 56
                                             | (var10[1] & 255L) << 48
                                             | (var10[2] & 255L) << 40
                                             | (var10[3] & 255L) << 32
                                             | (var10[4] & 255L) << 24
                                             | (var10[5] & 255L) << 16
                                             | (var10[6] & 255L) << 8
                                             | var10[7] & 255L;
                                          switch (var66) {
                                             case 0:
                                                var42[var49] = var68;
                                                if (var2 >= var5) {
                                                   A = var6;
                                                   D = new ConcurrentHashMap();
                                                   L = c<"q">(28194, var31 ^ 272744481987758168L);
                                                   X = vQ.Q(c<"q">(13241, 5269753955199210945L ^ var31), Lx.w);
                                                   c = vQ.Q(c<"q">(13241, 5269753955199210945L ^ var31), Lx.F);
                                                   v = vQ.Q(c<"q">(26107, 4664635741014721410L ^ var31), Lx.h);
                                                   Z = vQ.Q(c<"q">(20956, 4858999576087213984L ^ var31), Lx.w);
                                                   return;
                                                }
                                                break;
                                             default:
                                                var42[var49] = var68;
                                                if (var2 < var5) {
                                                   continue label47;
                                                }

                                                var4 = "ÀÔ\u0083\u0010®H\u0087\u0094\u0082¡}Å÷Ð×f";
                                                var5 = "ÀÔ\u0083\u0010®H\u0087\u0094\u0082¡}Å÷Ð×f".length();
                                                var2 = 0;
                                          }

                                          byte var51 = var2;
                                          var2 += 8;
                                          var7 = var4.substring(var51, var2).getBytes("ISO-8859-1");
                                          var42 = var6;
                                          var49 = var3++;
                                          var60 = (var7[0] & 255L) << 56
                                             | (var7[1] & 255L) << 48
                                             | (var7[2] & 255L) << 40
                                             | (var7[3] & 255L) << 32
                                             | (var7[4] & 255L) << 24
                                             | (var7[5] & 255L) << 16
                                             | (var7[6] & 255L) << 8
                                             | var7[7] & 255L;
                                          var66 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 var40[var10001] = var68;
                                 if (var13 < var16) {
                                    continue label63;
                                 }

                                 var15 = "4Íp\u0089¢«Ál2\b_\u0094&º\u0017³";
                                 var16 = "4Íp\u0089¢«Ál2\b_\u0094&º\u0017³".length();
                                 var13 = 0;
                           }

                           byte var48 = var13;
                           var13 += 8;
                           var18 = var15.substring(var48, var13).getBytes("ISO-8859-1");
                           var40 = var17;
                           var10001 = var14++;
                           var57 = (var18[0] & 255L) << 56
                              | (var18[1] & 255L) << 48
                              | (var18[2] & 255L) << 40
                              | (var18[3] & 255L) << 32
                              | (var18[4] & 255L) << 24
                              | (var18[5] & 255L) << 16
                              | (var18[6] & 255L) << 8
                              | var18[7] & 255L;
                           var63 = 0;
                        }
                     }
                  }

                  var25 = var26.charAt(var36);
                  break;
               default:
                  var29[var27++] = var53;
                  if ((var36 += var25) < var28) {
                     var25 = var26.charAt(var36);
                     continue label81;
                  }

                  var26 = " db \u0080\u007f´ô\u0013Ö°n\u0006\u0081\u0091\u0099 /\u0013aØZNibÌÿQ¿1\u0000ìj³3ð6Bôòs\u009b³b´ý!©Y";
                  var28 = " db \u0080\u007f´ô\u0013Ö°n\u0006\u0081\u0091\u0099 /\u0013aØZNibÌÿQ¿1\u0000ìj³3ð6Bôòs\u009b³b´ý!©Y".length();
                  var25 = 16;
                  var36 = -1;
            }

            var37 = var26.substring(++var36, var36 + var25);
            var10001 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 15425;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = g.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])h.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            h.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/Ha", var11);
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
      var10000 = g.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/Ha" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 12130;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = x.get(var14);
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
      long var5 = u[var3];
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
      Object[] var9 = (Object[])z.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            z.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/Ha", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = x.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/Ha" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 1430;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = D.get(var14);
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
      long var5 = A[var3];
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
      Object[] var9 = (Object[])H.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            H.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/Ha", var15);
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
      var10000 = D.putIfAbsent(var14, var17);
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

   private static long c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = c(var4, var5);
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
         throw new RuntimeException("a/Ha" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (M[var4] != null) {
         return var4;
      }

      Object var5 = I[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 38;
         case 1 -> 24;
         case 2 -> 16;
         case 3 -> 28;
         case 4 -> 23;
         case 5 -> 53;
         case 6 -> 60;
         case 7 -> 55;
         case 8 -> 31;
         case 9 -> 48;
         case 10 -> 50;
         case 11 -> 35;
         case 12 -> 0;
         case 13 -> 26;
         case 14 -> 21;
         case 15 -> 44;
         case 16 -> 25;
         case 17 -> 8;
         case 18 -> 62;
         case 19 -> 14;
         case 20 -> 43;
         case 21 -> 46;
         case 22 -> 1;
         case 23 -> 54;
         case 24 -> 61;
         case 25 -> 11;
         case 26 -> 9;
         case 27 -> 13;
         case 28 -> 51;
         case 29 -> 52;
         case 30 -> 39;
         case 31 -> 15;
         case 32 -> 41;
         case 33 -> 34;
         case 34 -> 7;
         case 35 -> 20;
         case 36 -> 5;
         case 37 -> 17;
         case 38 -> 2;
         case 39 -> 37;
         case 40 -> 30;
         case 41 -> 42;
         case 42 -> 56;
         case 43 -> 57;
         case 44 -> 12;
         case 45 -> 3;
         case 46 -> 19;
         case 47 -> 49;
         case 48 -> 63;
         case 49 -> 45;
         case 50 -> 40;
         case 51 -> 32;
         case 52 -> 36;
         case 53 -> 58;
         case 54 -> 27;
         case 55 -> 47;
         case 56 -> 59;
         case 57 -> 33;
         case 58 -> 22;
         case 59 -> 29;
         case 60 -> 6;
         case 61 -> 18;
         case 62 -> 10;
         default -> 4;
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

      M[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      I[0] = "hh\"2c";
      I[1] = ">\u0011k\n/l^";
      I[2] = "*MXo";
      I[3] = "oMv\u0013";
      I[4] = "-UWd";
      I[5] = boolean.class;
      M[5] = "java/lang/Boolean";
      I[6] = void.class;
      M[6] = "java/lang/Void";
      I[7] = "#A\u0013XF;C";
      I[8] = "\u007fJ\u001a2\u0002htE\u000b}cf\u007fN\u000f'";
      I[9] = "y87Z6,+bp4\u0012B{\"/_>0y13RT";
      I[10] = "-/\"6\"5tkh?A\u0011\u0016*.>$asp*5:X";
      I[11] = "bn\u0000\"H(;*J++=Yk\f*N|<1\b!PEe4RvD+g<\ry+";
      I[12] = "L\\!/`M\u001e\u0006fAL#NF9*hQLU%'\u0002\u001f\u0011[b.l\u001d\u0019\u0004mA";
      I[13] = "MD(qI\u001dEG>$&\rt\u001c5fG\u001e\u0015J?w]dNB*|\\\u0005\u0018H;f&";
      I[14] = "BN|\u001dBy\u001b\n6\u0014!tyKp\u0015D-\u001c\u0011t\u001eZ\u0014";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = I[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(M[var4], false, Ha.class.getClassLoader());
            I[var4] = var5;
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
      Object var5 = I[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = M[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            I[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  I[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(616459836642820L, 0L);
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
      Object var5 = I[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = M[var4];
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
            I[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(616459836642820L, 0L);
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
                  I[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(616459836642820L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 205 && var8 != 'j' && var8 != 232 && var8 != 222) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)I[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 236) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 249) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)I[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 205) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'j') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 232) {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Ha" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
