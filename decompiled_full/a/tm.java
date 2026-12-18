package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class tm {
   static int i;
   private static mz[] z;
   private static mz[] D;
   private static mz[] N;
   private static W5 s;
   private static long a;
   private static Object[] b;
   private static String[] c;

   static CPd D(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast a/iq
      // 007: astore 4
      // 009: dup
      // 00a: bipush 2
      // 00b: aaload
      // 00c: checkcast a/wX
      // 00f: astore 3
      // 010: dup
      // 011: bipush 0
      // 012: aaload
      // 013: checkcast java/lang/Long
      // 016: invokevirtual java/lang/Long.longValue ()J
      // 019: lstore 1
      // 01a: dup
      // 01b: bipush 1
      // 01c: aaload
      // 01d: checkcast a/bf
      // 020: astore 5
      // 022: pop
      // 023: getstatic a/tm.a J
      // 026: lload 1
      // 027: lxor
      // 028: lstore 1
      // 029: lload 1
      // 02a: dup2
      // 02b: ldc2_w 11325108705277
      // 02e: lxor
      // 02f: lstore 6
      // 031: pop2
      // 032: ldc2_w -2859549547173809914
      // 035: lload 1
      // 036: invokedynamic d (JJ)[Ljava/lang/String; bsm=a/tm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: aload 5
      // 03d: aload 3
      // 03e: ldc2_w -2859076027132666973
      // 041: lload 1
      // 042: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)La/i9; bsm=a/tm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: aload 5
      // 049: aload 3
      // 04a: ldc2_w -2859172042813874081
      // 04d: lload 1
      // 04e: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)La/Kr; bsm=a/tm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: astore 9
      // 055: astore 8
      // 057: aload 9
      // 059: aload 8
      // 05b: ifnonnull 089
      // 05e: ldc2_w -2858932541914553664
      // 061: lload 1
      // 062: invokedynamic Ò (Ljava/lang/Object;JJ)Z bsm=a/tm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: ifeq 087
      // 06a: goto 077
      // 06d: ldc2_w -2859500010582159571
      // 070: lload 1
      // 071: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/tm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: athrow
      // 077: getstatic a/tm.s La/W5;
      // 07a: goto 092
      // 07d: ldc2_w -2859500010582159571
      // 080: lload 1
      // 081: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/tm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: athrow
      // 087: aload 9
      // 089: ldc2_w -2855452545076621608
      // 08c: lload 1
      // 08d: invokedynamic Ò (Ljava/lang/Object;JJ)La/W5; bsm=a/tm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: astore 10
      // 094: new a/mz
      // 097: dup
      // 098: aload 3
      // 099: ldc2_w -2859107861623541502
      // 09c: lload 1
      // 09d: invokedynamic Ò (Ljava/lang/Object;JJ)I bsm=a/tm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: i2d
      // 0a3: aload 10
      // 0a5: ldc2_w -2858777627532022432
      // 0a8: lload 1
      // 0a9: invokedynamic e (Ljava/lang/Object;JJ)D bsm=a/tm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: aload 10
      // 0b0: ldc2_w -2858951701397861531
      // 0b3: lload 1
      // 0b4: invokedynamic e (Ljava/lang/Object;JJ)D bsm=a/tm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: aload 4
      // 0bb: ldc2_w -2859380858177788196
      // 0be: lload 1
      // 0bf: invokedynamic Ò (Ljava/lang/Object;JJ)I bsm=a/tm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: lload 6
      // 0c6: bipush 4
      // 0c7: anewarray 4
      // 0ca: dup_x2
      // 0cb: dup_x2
      // 0cc: pop
      // 0cd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d0: bipush 3
      // 0d1: swap
      // 0d2: aastore
      // 0d3: dup_x1
      // 0d4: swap
      // 0d5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d8: bipush 2
      // 0d9: swap
      // 0da: aastore
      // 0db: dup_x2
      // 0dc: dup_x2
      // 0dd: pop
      // 0de: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0e1: bipush 1
      // 0e2: swap
      // 0e3: aastore
      // 0e4: dup_x2
      // 0e5: dup_x2
      // 0e6: pop
      // 0e7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0ea: bipush 0
      // 0eb: swap
      // 0ec: aastore
      // 0ed: invokestatic a/tm.e ([Ljava/lang/Object;)D
      // 0f0: dadd
      // 0f1: aload 3
      // 0f2: ldc2_w -2859616963345873781
      // 0f5: lload 1
      // 0f6: invokedynamic Ò (Ljava/lang/Object;JJ)I bsm=a/tm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: i2d
      // 0fc: aload 10
      // 0fe: ldc2_w -2858447058434481617
      // 101: lload 1
      // 102: invokedynamic e (Ljava/lang/Object;JJ)D bsm=a/tm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: aload 10
      // 109: ldc2_w -2859760896669229469
      // 10c: lload 1
      // 10d: invokedynamic e (Ljava/lang/Object;JJ)D bsm=a/tm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: aload 4
      // 114: ldc2_w -2858669784976724956
      // 117: lload 1
      // 118: invokedynamic Ò (Ljava/lang/Object;JJ)I bsm=a/tm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: lload 6
      // 11f: bipush 4
      // 120: anewarray 4
      // 123: dup_x2
      // 124: dup_x2
      // 125: pop
      // 126: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 129: bipush 3
      // 12a: swap
      // 12b: aastore
      // 12c: dup_x1
      // 12d: swap
      // 12e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 131: bipush 2
      // 132: swap
      // 133: aastore
      // 134: dup_x2
      // 135: dup_x2
      // 136: pop
      // 137: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 13a: bipush 1
      // 13b: swap
      // 13c: aastore
      // 13d: dup_x2
      // 13e: dup_x2
      // 13f: pop
      // 140: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 143: bipush 0
      // 144: swap
      // 145: aastore
      // 146: invokestatic a/tm.e ([Ljava/lang/Object;)D
      // 149: dadd
      // 14a: aload 3
      // 14b: ldc2_w -2859659591347118316
      // 14e: lload 1
      // 14f: invokedynamic Ò (Ljava/lang/Object;JJ)I bsm=a/tm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: i2d
      // 155: aload 10
      // 157: ldc2_w -2855519199538830413
      // 15a: lload 1
      // 15b: invokedynamic e (Ljava/lang/Object;JJ)D bsm=a/tm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: aload 10
      // 162: ldc2_w -2858844739653303291
      // 165: lload 1
      // 166: invokedynamic e (Ljava/lang/Object;JJ)D bsm=a/tm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: aload 4
      // 16d: ldc2_w -2859270769195541410
      // 170: lload 1
      // 171: invokedynamic Ò (Ljava/lang/Object;JJ)I bsm=a/tm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: lload 6
      // 178: bipush 4
      // 179: anewarray 4
      // 17c: dup_x2
      // 17d: dup_x2
      // 17e: pop
      // 17f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 182: bipush 3
      // 183: swap
      // 184: aastore
      // 185: dup_x1
      // 186: swap
      // 187: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 18a: bipush 2
      // 18b: swap
      // 18c: aastore
      // 18d: dup_x2
      // 18e: dup_x2
      // 18f: pop
      // 190: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 193: bipush 1
      // 194: swap
      // 195: aastore
      // 196: dup_x2
      // 197: dup_x2
      // 198: pop
      // 199: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 19c: bipush 0
      // 19d: swap
      // 19e: aastore
      // 19f: invokestatic a/tm.e ([Ljava/lang/Object;)D
      // 1a2: dadd
      // 1a3: invokespecial a/mz.<init> (DDD)V
      // 1a6: astore 11
      // 1a8: new a/mz
      // 1ab: dup
      // 1ac: aload 4
      // 1ae: ldc2_w -2859380858177788196
      // 1b1: lload 1
      // 1b2: invokedynamic Ò (Ljava/lang/Object;JJ)I bsm=a/tm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: ifne 1de
      // 1ba: aload 10
      // 1bc: ldc2_w -2858951701397861531
      // 1bf: lload 1
      // 1c0: invokedynamic e (Ljava/lang/Object;JJ)D bsm=a/tm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: aload 10
      // 1c7: ldc2_w -2858777627532022432
      // 1ca: lload 1
      // 1cb: invokedynamic e (Ljava/lang/Object;JJ)D bsm=a/tm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: dsub
      // 1d1: goto 1df
      // 1d4: ldc2_w -2859500010582159571
      // 1d7: lload 1
      // 1d8: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/tm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: athrow
      // 1de: dconst_0
      // 1df: aload 4
      // 1e1: ldc2_w -2858669784976724956
      // 1e4: lload 1
      // 1e5: invokedynamic Ò (Ljava/lang/Object;JJ)I bsm=a/tm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ea: ifne 207
      // 1ed: aload 10
      // 1ef: ldc2_w -2859760896669229469
      // 1f2: lload 1
      // 1f3: invokedynamic e (Ljava/lang/Object;JJ)D bsm=a/tm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: aload 10
      // 1fa: ldc2_w -2858447058434481617
      // 1fd: lload 1
      // 1fe: invokedynamic e (Ljava/lang/Object;JJ)D bsm=a/tm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 203: dsub
      // 204: goto 208
      // 207: dconst_0
      // 208: aload 4
      // 20a: ldc2_w -2859270769195541410
      // 20d: lload 1
      // 20e: invokedynamic Ò (Ljava/lang/Object;JJ)I bsm=a/tm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 213: ifne 230
      // 216: aload 10
      // 218: ldc2_w -2858844739653303291
      // 21b: lload 1
      // 21c: invokedynamic e (Ljava/lang/Object;JJ)D bsm=a/tm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: aload 10
      // 223: ldc2_w -2855519199538830413
      // 226: lload 1
      // 227: invokedynamic e (Ljava/lang/Object;JJ)D bsm=a/tm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22c: dsub
      // 22d: goto 231
      // 230: dconst_0
      // 231: invokespecial a/mz.<init> (DDD)V
      // 234: astore 12
      // 236: new a/CPd
      // 239: dup
      // 23a: aload 11
      // 23c: aload 12
      // 23e: getstatic a/CEc.E [I
      // 241: aload 4
      // 243: ldc2_w -2859298556832214114
      // 246: lload 1
      // 247: invokedynamic Ò (Ljava/lang/Object;JJ)La/CU; bsm=a/tm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24c: invokevirtual a/CU.ordinal ()I
      // 24f: iaload
      // 250: tableswitch 28 1 3 48 54 60
      // 26c: new java/lang/MatchException
      // 26f: dup
      // 270: aconst_null
      // 271: aconst_null
      // 272: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 275: athrow
      // 276: ldc2_w -2859500010582159571
      // 279: lload 1
      // 27a: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/tm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27f: athrow
      // 280: getstatic a/tm.z [La/mz;
      // 283: goto 28f
      // 286: getstatic a/tm.D [La/mz;
      // 289: goto 28f
      // 28c: getstatic a/tm.N [La/mz;
      // 28f: invokespecial a/CPd.<init> (La/mz;La/mz;[La/mz;)V
      // 292: areturn
      // try (48 -> 55): 56 java/lang/MatchException
      // try (51 -> 62): 62 java/lang/MatchException
      // try (222 -> 239): 239 java/lang/MatchException
      // try (278 -> 296): 296 java/lang/MatchException
   }

   private static native double e(Object[] var0);

   static {
      Loader.initClass(tm.class);
      _102b47cd50014e341f01e1f17acbac91();
   }

   private static native MatchException a(MatchException var0);

   private static native int a(long var0, long var2);

   private static native void a();

   private static native Class b(long var0, long var2);

   private static native Field a(Class var0, String var1, Class var2);

   private static native Field b(Class var0, String var1, Class var2);

   private static native Field c(long var0, long var2);

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(long var0, long var2);

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native void _102b47cd50014e341f01e1f17acbac91();
}
