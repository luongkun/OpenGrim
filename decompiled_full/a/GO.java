package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import native.Loader;

public class GO {
   private static int I;
   private static int d;
   private final au P = new au();
   private final jB R = new jB();
   private final wg v = new wg();
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map e;
   private static Object[] f;
   private static String[] g;

   native boolean F(Object[] var1);

   native boolean t(Object[] var1);

   private static native boolean i(Object[] var0);

   private boolean q(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast a/wX
      // 007: astore 7
      // 009: dup
      // 00a: bipush 2
      // 00b: aaload
      // 00c: checkcast a/tt
      // 00f: astore 2
      // 010: dup
      // 011: bipush 1
      // 012: aaload
      // 013: checkcast a/bf
      // 016: astore 6
      // 018: dup
      // 019: bipush 4
      // 01a: aaload
      // 01b: checkcast a/wX
      // 01e: astore 3
      // 01f: dup
      // 020: bipush 0
      // 021: aaload
      // 022: checkcast java/lang/Long
      // 025: invokevirtual java/lang/Long.longValue ()J
      // 028: lstore 4
      // 02a: pop
      // 02b: getstatic a/GO.a J
      // 02e: lload 4
      // 030: lxor
      // 031: lstore 4
      // 033: lload 4
      // 035: dup2
      // 036: ldc2_w 94933998448207
      // 039: lxor
      // 03a: lstore 8
      // 03c: pop2
      // 03d: aload 0
      // 03e: getfield a/GO.P La/au;
      // 041: ldc2_w 3556161862137639198
      // 044: lload 4
      // 046: invokedynamic Õ (Ljava/lang/Object;JJ)V bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: ldc2_w 3556134067472107784
      // 04e: lload 4
      // 050: invokedynamic R (JJ)[Ljava/lang/String; bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: aload 0
      // 056: getfield a/GO.R La/jB;
      // 059: ldc2_w 3557336799887735103
      // 05c: lload 4
      // 05e: invokedynamic Õ (Ljava/lang/Object;JJ)V bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: aload 0
      // 064: getfield a/GO.R La/jB;
      // 067: aload 7
      // 069: ldc2_w 3556770576852224792
      // 06c: lload 4
      // 06e: invokedynamic Õ (Ljava/lang/Object;JJ)J bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: ldc2_w 3557555172616205632
      // 076: lload 4
      // 078: invokedynamic Õ (Ljava/lang/Object;JJJ)Z bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: pop
      // 07e: astore 10
      // 080: aload 0
      // 081: getfield a/GO.P La/au;
      // 084: aload 7
      // 086: ldc2_w 3556770576852224792
      // 089: lload 4
      // 08b: invokedynamic Õ (Ljava/lang/Object;JJ)J bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: ldc2_w 3557057189192864452
      // 093: lload 4
      // 095: invokedynamic Õ (Ljava/lang/Object;JJJ)V bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: aload 3
      // 09b: ldc2_w 3556770576852224792
      // 09e: lload 4
      // 0a0: invokedynamic Õ (Ljava/lang/Object;JJ)J bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: lstore 11
      // 0a7: aload 0
      // 0a8: getfield a/GO.P La/au;
      // 0ab: ldc2_w 3557220641316658434
      // 0ae: lload 4
      // 0b0: invokedynamic Õ (Ljava/lang/Object;JJ)Z bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: ifne 3c0
      // 0b8: aload 0
      // 0b9: getfield a/GO.P La/au;
      // 0bc: ldc2_w 3554604111393393016
      // 0bf: lload 4
      // 0c1: invokedynamic Õ (Ljava/lang/Object;JJ)J bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: lstore 13
      // 0c8: ldc2_w 3557088272231487417
      // 0cb: lload 4
      // 0cd: invokedynamic R (JJ)[La/iq; bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: astore 15
      // 0d4: aload 15
      // 0d6: arraylength
      // 0d7: aload 10
      // 0d9: ifnonnull 3c8
      // 0dc: istore 16
      // 0de: bipush 0
      // 0df: istore 17
      // 0e1: iload 17
      // 0e3: iload 16
      // 0e5: if_icmpge 3b4
      // 0e8: aload 15
      // 0ea: iload 17
      // 0ec: aaload
      // 0ed: astore 18
      // 0ef: aload 10
      // 0f1: aload 0
      // 0f2: getfield a/GO.v La/wg;
      // 0f5: lload 13
      // 0f7: ldc2_w 3556064095601790876
      // 0fa: lload 4
      // 0fc: invokedynamic R (JJJ)I bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: aload 18
      // 103: ldc2_w 3556696659583884749
      // 106: lload 4
      // 108: invokedynamic Õ (Ljava/lang/Object;JJ)I bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: iadd
      // 10e: lload 13
      // 110: ldc2_w 3549436826169669607
      // 113: lload 4
      // 115: invokedynamic R (JJJ)I bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: aload 18
      // 11c: ldc2_w 3557821825628541274
      // 11f: lload 4
      // 121: invokedynamic Õ (Ljava/lang/Object;JJ)I bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: iadd
      // 127: lload 13
      // 129: ldc2_w 3557173693659332839
      // 12c: lload 4
      // 12e: invokedynamic R (JJJ)I bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: aload 18
      // 135: ldc2_w 3556238083439862350
      // 138: lload 4
      // 13a: invokedynamic Õ (Ljava/lang/Object;JJ)I bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: iadd
      // 140: ldc2_w 3549757766612332498
      // 143: lload 4
      // 145: invokedynamic Õ (Ljava/lang/Object;IIIJJ)La/wg; bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: pop
      // 14b: ifnonnull 0a7
      // 14e: aload 0
      // 14f: getfield a/GO.v La/wg;
      // 152: ldc2_w 3549923691248648429
      // 155: lload 4
      // 157: invokedynamic Õ (Ljava/lang/Object;JJ)J bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: lstore 19
      // 15e: lload 4
      // 160: lconst_1
      // 161: lcmp
      // 162: iflt 0d4
      // 165: aload 10
      // 167: ldc2_w 8866083963619944784
      // 16a: lload 4
      // 16c: lcmp
      // 16d: ifle 3b1
      // 170: ifnonnull 3af
      // 173: lload 19
      // 175: lload 11
      // 177: lcmp
      // 178: ifeq 3ac
      // 17b: goto 189
      // 17e: ldc2_w 3549687118631727614
      // 181: lload 4
      // 183: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: athrow
      // 189: aload 6
      // 18b: aload 0
      // 18c: getfield a/GO.v La/wg;
      // 18f: ldc2_w 3556479610260921613
      // 192: lload 4
      // 194: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/i9; bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: aload 6
      // 19b: aload 0
      // 19c: getfield a/GO.v La/wg;
      // 19f: ldc2_w 3557418644389130605
      // 1a2: lload 4
      // 1a4: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)La/Kr; bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: ldc2_w 3554517257093331526
      // 1ac: lload 4
      // 1ae: invokedynamic Õ (Ljava/lang/Object;JJ)Z bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: lload 4
      // 1b5: ldc2_w 775046195928320375
      // 1b8: lcmp
      // 1b9: ifge 1fe
      // 1bc: aload 10
      // 1be: ifnonnull 1fe
      // 1c1: goto 1cf
      // 1c4: ldc2_w 3549687118631727614
      // 1c7: lload 4
      // 1c9: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: athrow
      // 1cf: ifeq 3ac
      // 1d2: goto 1e0
      // 1d5: ldc2_w 3549687118631727614
      // 1d8: lload 4
      // 1da: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: athrow
      // 1e0: aload 0
      // 1e1: getfield a/GO.R La/jB;
      // 1e4: lload 19
      // 1e6: ldc2_w 3557555172616205632
      // 1e9: lload 4
      // 1eb: invokedynamic Õ (Ljava/lang/Object;JJJ)Z bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0: goto 1fe
      // 1f3: ldc2_w 3549687118631727614
      // 1f6: lload 4
      // 1f8: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fd: athrow
      // 1fe: aload 10
      // 200: lload 4
      // 202: ldc2_w -5549008458148919998
      // 205: lcmp
      // 206: iflt 268
      // 209: ifnonnull 266
      // 20c: ifne 230
      // 20f: goto 21d
      // 212: ldc2_w 3549687118631727614
      // 215: lload 4
      // 217: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21c: athrow
      // 21d: aload 10
      // 21f: ifnull 3ac
      // 222: goto 230
      // 225: ldc2_w 3549687118631727614
      // 228: lload 4
      // 22a: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22f: athrow
      // 230: aload 6
      // 232: lload 8
      // 234: aload 2
      // 235: aload 0
      // 236: getfield a/GO.v La/wg;
      // 239: bipush 4
      // 23a: anewarray 4
      // 23d: dup_x1
      // 23e: swap
      // 23f: bipush 3
      // 240: swap
      // 241: aastore
      // 242: dup_x1
      // 243: swap
      // 244: bipush 2
      // 245: swap
      // 246: aastore
      // 247: dup_x2
      // 248: dup_x2
      // 249: pop
      // 24a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 24d: bipush 1
      // 24e: swap
      // 24f: aastore
      // 250: dup_x1
      // 251: swap
      // 252: bipush 0
      // 253: swap
      // 254: aastore
      // 255: invokestatic a/GO.D ([Ljava/lang/Object;)Z
      // 258: goto 266
      // 25b: ldc2_w 3549687118631727614
      // 25e: lload 4
      // 260: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 265: athrow
      // 266: aload 10
      // 268: ifnonnull 39b
      // 26b: ifeq 38c
      // 26e: goto 27c
      // 271: ldc2_w 3549687118631727614
      // 274: lload 4
      // 276: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27b: athrow
      // 27c: aload 0
      // 27d: getfield a/GO.R La/jB;
      // 280: ldc2_w 3555944140603287309
      // 283: lload 4
      // 285: invokedynamic Õ (Ljava/lang/Object;JJ)I bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28a: aload 10
      // 28c: ifnonnull 39b
      // 28f: goto 29d
      // 292: ldc2_w 3549687118631727614
      // 295: lload 4
      // 297: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29c: athrow
      // 29d: sipush 8172
      // 2a0: ldc2_w 1899036891192332318
      // 2a3: lload 4
      // 2a5: lxor
      // 2a6: invokedynamic s (IJ)I bsm=a/GO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ab: if_icmpgt 38c
      // 2ae: goto 2bc
      // 2b1: ldc2_w 3549687118631727614
      // 2b4: lload 4
      // 2b6: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bb: athrow
      // 2bc: aload 0
      // 2bd: getfield a/GO.R La/jB;
      // 2c0: aload 0
      // 2c1: getfield a/GO.v La/wg;
      // 2c4: ldc2_w 3555709154223805443
      // 2c7: lload 4
      // 2c9: invokedynamic Õ (Ljava/lang/Object;JJ)I bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ce: aload 0
      // 2cf: getfield a/GO.v La/wg;
      // 2d2: ldc2_w 3556546936769591218
      // 2d5: lload 4
      // 2d7: invokedynamic Õ (Ljava/lang/Object;JJ)I bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2dc: bipush 1
      // 2dd: iadd
      // 2de: aload 0
      // 2df: getfield a/GO.v La/wg;
      // 2e2: ldc2_w 3556896994393860298
      // 2e5: lload 4
      // 2e7: invokedynamic Õ (Ljava/lang/Object;JJ)I bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ec: ldc2_w 3557649031242300770
      // 2ef: lload 4
      // 2f1: invokedynamic R (IIIJJ)J bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f6: ldc2_w 3555808207684795078
      // 2f9: lload 4
      // 2fb: invokedynamic Õ (Ljava/lang/Object;JJJ)Z bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 300: aload 10
      // 302: ifnonnull 39b
      // 305: goto 313
      // 308: ldc2_w 3549687118631727614
      // 30b: lload 4
      // 30d: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 312: athrow
      // 313: ifne 38c
      // 316: goto 324
      // 319: ldc2_w 3549687118631727614
      // 31c: lload 4
      // 31e: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 323: athrow
      // 324: aload 0
      // 325: aload 10
      // 327: ifnonnull 39d
      // 32a: goto 338
      // 32d: ldc2_w 3549687118631727614
      // 330: lload 4
      // 332: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 337: athrow
      // 338: getfield a/GO.R La/jB;
      // 33b: aload 0
      // 33c: getfield a/GO.v La/wg;
      // 33f: ldc2_w 3555709154223805443
      // 342: lload 4
      // 344: invokedynamic Õ (Ljava/lang/Object;JJ)I bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 349: aload 0
      // 34a: getfield a/GO.v La/wg;
      // 34d: ldc2_w 3556546936769591218
      // 350: lload 4
      // 352: invokedynamic Õ (Ljava/lang/Object;JJ)I bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 357: bipush 1
      // 358: isub
      // 359: aload 0
      // 35a: getfield a/GO.v La/wg;
      // 35d: ldc2_w 3556896994393860298
      // 360: lload 4
      // 362: invokedynamic Õ (Ljava/lang/Object;JJ)I bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 367: ldc2_w 3557649031242300770
      // 36a: lload 4
      // 36c: invokedynamic R (IIIJJ)J bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 371: ldc2_w 3555808207684795078
      // 374: lload 4
      // 376: invokedynamic Õ (Ljava/lang/Object;JJJ)Z bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37b: ifeq 39c
      // 37e: goto 38c
      // 381: ldc2_w 3549687118631727614
      // 384: lload 4
      // 386: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38b: athrow
      // 38c: bipush 1
      // 38d: goto 39b
      // 390: ldc2_w 3549687118631727614
      // 393: lload 4
      // 395: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39a: athrow
      // 39b: ireturn
      // 39c: aload 0
      // 39d: getfield a/GO.P La/au;
      // 3a0: lload 19
      // 3a2: ldc2_w 3557057189192864452
      // 3a5: lload 4
      // 3a7: invokedynamic Õ (Ljava/lang/Object;JJJ)V bsm=a/GO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ac: iinc 17 1
      // 3af: aload 10
      // 3b1: ifnull 0e1
      // 3b4: lconst_0
      // 3b5: lload 4
      // 3b7: lcmp
      // 3b8: ifgt 0a7
      // 3bb: aload 10
      // 3bd: ifnull 0a7
      // 3c0: lconst_1
      // 3c1: lload 4
      // 3c3: lcmp
      // 3c4: ifgt 0b8
      // 3c7: bipush 0
      // 3c8: ireturn
      // try (148 -> 161): 162 a/Pl
      // try (157 -> 187): 188 a/Pl
      // try (166 -> 193): 194 a/Pl
      // try (192 -> 204): 205 a/Pl
      // try (209 -> 216): 217 a/Pl
      // try (215 -> 223): 224 a/Pl
      // try (221 -> 258): 259 a/Pl
      // try (263 -> 266): 267 a/Pl
      // try (265 -> 278): 279 a/Pl
      // try (271 -> 289): 290 a/Pl
      // try (283 -> 321): 322 a/Pl
      // try (294 -> 327): 328 a/Pl
      // try (326 -> 335): 336 a/Pl
      // try (332 -> 365): 366 a/Pl
      // try (340 -> 371): 372 a/Pl
   }

   private static native boolean D(Object[] var0);

   static {
      Loader.initClass(GO.class);
      _a0e2a803e28e4eb16b5343a75f0758ed();
   }

   private static native Pl a(Pl var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _a0e2a803e28e4eb16b5343a75f0758ed();
}
