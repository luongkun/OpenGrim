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
import org.jspecify.annotations.Nullable;

public class sW implements FE {
   private static int w;
   private static long a;
   private static String[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static long[] e;
   private static ConcurrentMap f;
   private static Map g;
   private static long h;
   private static Object[] i;
   private static String[] j;

   @Override
   public native boolean y(sG var1);

   @Override
   public @Nullable Nh x(String param1, sG param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/sW.a J
      // 003: ldc2_w 24494265017644
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 53209871461666
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 95967102848399
      // 014: lxor
      // 015: lstore 7
      // 017: dup2
      // 018: ldc2_w 71585417519167
      // 01b: lxor
      // 01c: lstore 9
      // 01e: pop2
      // 01f: ldc2_w -8813695713913564748
      // 022: lload 3
      // 023: invokedynamic f (JJ)Ljava/lang/String; bsm=a/sW.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: aload 2
      // 029: lload 5
      // 02b: bipush 2
      // 02c: anewarray 4
      // 02f: dup_x2
      // 030: dup_x2
      // 031: pop
      // 032: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 035: bipush 1
      // 036: swap
      // 037: aastore
      // 038: dup_x1
      // 039: swap
      // 03a: bipush 0
      // 03b: swap
      // 03c: aastore
      // 03d: invokestatic a/sW.Q ([Ljava/lang/Object;)La/sG;
      // 040: astore 12
      // 042: astore 11
      // 044: aload 12
      // 046: aload 11
      // 048: ifnull 068
      // 04b: ifnonnull 067
      // 04e: goto 05b
      // 051: ldc2_w -8813650953957714954
      // 054: lload 3
      // 055: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/sW.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: athrow
      // 05b: aconst_null
      // 05c: areturn
      // 05d: ldc2_w -8813650953957714954
      // 060: lload 3
      // 061: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/sW.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: athrow
      // 067: aload 2
      // 068: aload 11
      // 06a: ifnull 0b7
      // 06d: sipush 19750
      // 070: ldc2_w 7742194810058502904
      // 073: lload 3
      // 074: lxor
      // 075: invokedynamic g (IJ)Ljava/lang/String; bsm=a/sW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: ldc2_w -8813955698356261196
      // 07d: lload 3
      // 07e: invokedynamic q (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/sW.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: ifeq 0ba
      // 086: goto 093
      // 089: ldc2_w -8813650953957714954
      // 08c: lload 3
      // 08d: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/sW.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: athrow
      // 093: aload 2
      // 094: sipush 19750
      // 097: ldc2_w 7742194810058502904
      // 09a: lload 3
      // 09b: lxor
      // 09c: invokedynamic g (IJ)Ljava/lang/String; bsm=a/sW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: ldc2_w -8817978514060163197
      // 0a4: lload 3
      // 0a5: invokedynamic q (Ljava/lang/Object;Ljava/lang/Object;JJ)La/sG; bsm=a/sW.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: goto 0b7
      // 0ad: ldc2_w -8813650953957714954
      // 0b0: lload 3
      // 0b1: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/sW.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: athrow
      // 0b7: goto 0bb
      // 0ba: aload 2
      // 0bb: astore 13
      // 0bd: new a/wq
      // 0c0: dup
      // 0c1: aload 13
      // 0c3: sipush 16983
      // 0c6: ldc2_w 6919340854264495496
      // 0c9: lload 3
      // 0ca: lxor
      // 0cb: invokedynamic g (IJ)Ljava/lang/String; bsm=a/sW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: bipush 0
      // 0d1: ldc2_w -8814152769237789194
      // 0d4: lload 3
      // 0d5: invokedynamic q (Ljava/lang/Object;Ljava/lang/Object;SJJ)S bsm=a/sW.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: aload 13
      // 0dc: sipush 20562
      // 0df: ldc2_w 4078432291997872014
      // 0e2: lload 3
      // 0e3: lxor
      // 0e4: invokedynamic g (IJ)Ljava/lang/String; bsm=a/sW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: bipush 0
      // 0ea: ldc2_w -8814152769237789194
      // 0ed: lload 3
      // 0ee: invokedynamic q (Ljava/lang/Object;Ljava/lang/Object;SJJ)S bsm=a/sW.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: aload 13
      // 0f5: sipush 18619
      // 0f8: ldc2_w 3917123966427494243
      // 0fb: lload 3
      // 0fc: lxor
      // 0fd: invokedynamic g (IJ)Ljava/lang/String; bsm=a/sW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: bipush 0
      // 103: ldc2_w -8814152769237789194
      // 106: lload 3
      // 107: invokedynamic q (Ljava/lang/Object;Ljava/lang/Object;SJJ)S bsm=a/sW.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: invokespecial a/wq.<init> (III)V
      // 10f: astore 14
      // 111: aload 14
      // 113: ldc2_w -8814024360973573613
      // 116: lload 3
      // 117: invokedynamic q (Ljava/lang/Object;JJ)I bsm=a/sW.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: i2l
      // 11d: aload 14
      // 11f: ldc2_w -8814478435859933063
      // 122: lload 3
      // 123: invokedynamic q (Ljava/lang/Object;JJ)I bsm=a/sW.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: i2l
      // 129: lmul
      // 12a: aload 14
      // 12c: ldc2_w -8814322593616897335
      // 12f: lload 3
      // 130: invokedynamic q (Ljava/lang/Object;JJ)I bsm=a/sW.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: i2l
      // 136: lmul
      // 137: lstore 15
      // 139: lload 15
      // 13b: lconst_0
      // 13c: lcmp
      // 13d: dup
      // 13e: istore 26
      // 140: aload 11
      // 142: ifnull 189
      // 145: ifle 16c
      // 148: goto 155
      // 14b: ldc2_w -8813650953957714954
      // 14e: lload 3
      // 14f: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/sW.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: athrow
      // 155: iload 26
      // 157: sipush 2787
      // 15a: ldc2_w 2086203981498581411
      // 15d: lload 3
      // 15e: lxor
      // 15f: invokedynamic i (IJ)I bsm=a/sW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: ixor
      // 165: istore 27
      // 167: aload 11
      // 169: ifnonnull 41e
      // 16c: iload 26
      // 16e: sipush 15965
      // 171: ldc2_w 6295762305397896472
      // 174: lload 3
      // 175: lxor
      // 176: invokedynamic i (IJ)I bsm=a/sW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: ixor
      // 17c: goto 189
      // 17f: ldc2_w -8813650953957714954
      // 182: lload 3
      // 183: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/sW.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: athrow
      // 189: istore 27
      // 18b: aload 11
      // 18d: ifnonnull 41e
      // 190: lload 15
      // 192: getstatic a/sW.h J
      // 195: lcmp
      // 196: dup
      // 197: aload 11
      // 199: ifnull 1e1
      // 19c: goto 1a9
      // 19f: ldc2_w -8813650953957714954
      // 1a2: lload 3
      // 1a3: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/sW.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: athrow
      // 1a9: istore 26
      // 1ab: ifle 1c5
      // 1ae: iload 26
      // 1b0: sipush 18929
      // 1b3: ldc2_w 5426212198335464119
      // 1b6: lload 3
      // 1b7: lxor
      // 1b8: invokedynamic i (IJ)I bsm=a/sW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: ixor
      // 1be: istore 27
      // 1c0: aload 11
      // 1c2: ifnonnull 41e
      // 1c5: iload 26
      // 1c7: sipush 25754
      // 1ca: ldc2_w 7884011941090029528
      // 1cd: lload 3
      // 1ce: lxor
      // 1cf: invokedynamic i (IJ)I bsm=a/sW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: goto 1e1
      // 1d7: ldc2_w -8813650953957714954
      // 1da: lload 3
      // 1db: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/sW.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e0: athrow
      // 1e1: ixor
      // 1e2: istore 27
      // 1e4: aload 11
      // 1e6: ifnonnull 41e
      // 1e9: aconst_null
      // 1ea: areturn
      // 1eb: aload 12
      // 1ed: sipush 23319
      // 1f0: ldc2_w 1454327611711481034
      // 1f3: lload 3
      // 1f4: lxor
      // 1f5: invokedynamic g (IJ)Ljava/lang/String; bsm=a/sW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fa: ldc2_w -8817880683289565138
      // 1fd: lload 3
      // 1fe: invokedynamic q (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/Optional; bsm=a/sW.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 203: aconst_null
      // 204: invokevirtual java/util/Optional.orElse (Ljava/lang/Object;)Ljava/lang/Object;
      // 207: checkcast [B
      // 20a: astore 17
      // 20c: aload 17
      // 20e: ifnonnull 21d
      // 211: aconst_null
      // 212: areturn
      // 213: ldc2_w -8813650953957714954
      // 216: lload 3
      // 217: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/sW.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21c: athrow
      // 21d: aload 12
      // 21f: sipush 28723
      // 222: ldc2_w 6146305421878120426
      // 225: lload 3
      // 226: lxor
      // 227: invokedynamic g (IJ)Ljava/lang/String; bsm=a/sW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22c: ldc2_w -8817978514060163197
      // 22f: lload 3
      // 230: invokedynamic q (Ljava/lang/Object;Ljava/lang/Object;JJ)La/sG; bsm=a/sW.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 235: lload 7
      // 237: dup2_x1
      // 238: pop2
      // 239: bipush 2
      // 23a: anewarray 4
      // 23d: dup_x1
      // 23e: swap
      // 23f: bipush 1
      // 240: swap
      // 241: aastore
      // 242: dup_x2
      // 243: dup_x2
      // 244: pop
      // 245: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 248: bipush 0
      // 249: swap
      // 24a: aastore
      // 24b: invokestatic a/sW.D ([Ljava/lang/Object;)[La/i9;
      // 24e: astore 18
      // 250: aload 18
      // 252: arraylength
      // 253: ifne 262
      // 256: aconst_null
      // 257: areturn
      // 258: ldc2_w -8813650953957714954
      // 25b: lload 3
      // 25c: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/sW.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 261: athrow
      // 262: ldc2_w -8814448386213226775
      // 265: lload 3
      // 266: invokedynamic f (JJ)La/ia; bsm=a/sW.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26b: ldc2_w -8813844101001041272
      // 26e: lload 3
      // 26f: invokedynamic q (Ljava/lang/Object;JJ)La/CE3; bsm=a/sW.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 274: ldc2_w -8814065547760049459
      // 277: lload 3
      // 278: invokedynamic j (JJ)La/CNM; bsm=a/sW.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27d: ldc2_w -8813768778468062665
      // 280: lload 3
      // 281: invokedynamic q (Ljava/lang/Object;Ljava/lang/Object;JJ)La/i9; bsm=a/sW.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 286: astore 19
      // 288: lload 15
      // 28a: l2i
      // 28b: anewarray 177
      // 28e: astore 20
      // 290: aload 20
      // 292: aload 19
      // 294: invokestatic java/util/Arrays.fill ([Ljava/lang/Object;Ljava/lang/Object;)V
      // 297: bipush 0
      // 298: istore 21
      // 29a: bipush 0
      // 29b: istore 22
      // 29d: iload 22
      // 29f: i2l
      // 2a0: lload 15
      // 2a2: lcmp
      // 2a3: ifge 411
      // 2a6: iload 21
      // 2a8: aload 11
      // 2aa: ifnull 2ce
      // 2ad: aload 17
      // 2af: arraylength
      // 2b0: if_icmpge 411
      // 2b3: goto 2c0
      // 2b6: ldc2_w -8813650953957714954
      // 2b9: lload 3
      // 2ba: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/sW.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bf: athrow
      // 2c0: bipush 0
      // 2c1: goto 2ce
      // 2c4: ldc2_w -8813650953957714954
      // 2c7: lload 3
      // 2c8: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/sW.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cd: athrow
      // 2ce: istore 23
      // 2d0: bipush 0
      // 2d1: istore 24
      // 2d3: iload 21
      // 2d5: aload 17
      // 2d7: arraylength
      // 2d8: if_icmpge 379
      // 2db: aload 17
      // 2dd: iload 21
      // 2df: iinc 21 1
      // 2e2: baload
      // 2e3: istore 25
      // 2e5: aload 11
      // 2e7: iload 24
      // 2e9: iload 25
      // 2eb: sipush 26700
      // 2ee: ldc2_w 3361210010027746056
      // 2f1: lload 3
      // 2f2: lxor
      // 2f3: invokedynamic i (IJ)I bsm=a/sW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f8: iand
      // 2f9: iload 23
      // 2fb: ishl
      // 2fc: ior
      // 2fd: istore 24
      // 2ff: ifnull 40c
      // 302: aload 11
      // 304: ifnull 356
      // 307: goto 314
      // 30a: ldc2_w -8813650953957714954
      // 30d: lload 3
      // 30e: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/sW.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 313: athrow
      // 314: iload 25
      // 316: sipush 5907
      // 319: ldc2_w 1086342924380052564
      // 31c: lload 3
      // 31d: lxor
      // 31e: invokedynamic i (IJ)I bsm=a/sW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 323: iand
      // 324: ifne 346
      // 327: goto 334
      // 32a: ldc2_w -8813650953957714954
      // 32d: lload 3
      // 32e: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/sW.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 333: athrow
      // 334: aload 11
      // 336: ifnonnull 379
      // 339: goto 346
      // 33c: ldc2_w -8813650953957714954
      // 33f: lload 3
      // 340: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/sW.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 345: athrow
      // 346: iinc 23 7
      // 349: goto 356
      // 34c: ldc2_w -8813650953957714954
      // 34f: lload 3
      // 350: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/sW.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 355: athrow
      // 356: iload 23
      // 358: sipush 25575
      // 35b: ldc2_w 506897656523876518
      // 35e: lload 3
      // 35f: lxor
      // 360: invokedynamic i (IJ)I bsm=a/sW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 365: if_icmple 374
      // 368: aconst_null
      // 369: areturn
      // 36a: ldc2_w -8813650953957714954
      // 36d: lload 3
      // 36e: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/sW.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 373: athrow
      // 374: aload 11
      // 376: ifnonnull 2d3
      // 379: iload 24
      // 37b: aload 11
      // 37d: ifnull 392
      // 380: iflt 409
      // 383: goto 390
      // 386: ldc2_w -8813650953957714954
      // 389: lload 3
      // 38a: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/sW.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38f: athrow
      // 390: iload 24
      // 392: aload 18
      // 394: arraylength
      // 395: if_icmpge 409
      // 398: aload 18
      // 39a: aload 11
      // 39c: ifnull 3e0
      // 39f: goto 3ac
      // 3a2: ldc2_w -8813650953957714954
      // 3a5: lload 3
      // 3a6: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/sW.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ab: athrow
      // 3ac: iload 24
      // 3ae: aaload
      // 3af: ifnonnull 3d1
      // 3b2: goto 3bf
      // 3b5: ldc2_w -8813650953957714954
      // 3b8: lload 3
      // 3b9: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/sW.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3be: athrow
      // 3bf: aload 11
      // 3c1: ifnonnull 409
      // 3c4: goto 3d1
      // 3c7: ldc2_w -8813650953957714954
      // 3ca: lload 3
      // 3cb: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/sW.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d0: athrow
      // 3d1: aload 20
      // 3d3: goto 3e0
      // 3d6: ldc2_w -8813650953957714954
      // 3d9: lload 3
      // 3da: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/sW.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3df: athrow
      // 3e0: iload 22
      // 3e2: lload 9
      // 3e4: aload 14
      // 3e6: bipush 3
      // 3e7: anewarray 4
      // 3ea: dup_x1
      // 3eb: swap
      // 3ec: bipush 2
      // 3ed: swap
      // 3ee: aastore
      // 3ef: dup_x2
      // 3f0: dup_x2
      // 3f1: pop
      // 3f2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3f5: bipush 1
      // 3f6: swap
      // 3f7: aastore
      // 3f8: dup_x1
      // 3f9: swap
      // 3fa: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3fd: bipush 0
      // 3fe: swap
      // 3ff: aastore
      // 400: invokestatic a/sW.A ([Ljava/lang/Object;)I
      // 403: aload 18
      // 405: iload 24
      // 407: aaload
      // 408: aastore
      // 409: iinc 22 1
      // 40c: aload 11
      // 40e: ifnonnull 29d
      // 411: new a/Nh
      // 414: dup
      // 415: aload 1
      // 416: aload 14
      // 418: aload 20
      // 41a: invokespecial a/Nh.<init> (Ljava/lang/String;La/wq;[La/i9;)V
      // 41d: areturn
      // 41e: iload 27
      // 420: iload 26
      // 422: ixor
      // 423: sipush 18929
      // 426: ldc2_w 5426212198335464119
      // 429: lload 3
      // 42a: lxor
      // 42b: invokedynamic i (IJ)I bsm=a/sW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 430: ixor
      // 431: tableswitch 31 0 3 -584 -584 -673 -582
      // 450: aconst_null
      // 451: athrow
      // try (40 -> 44): 45 a/Pl
      // try (43 -> 51): 51 a/Pl
      // try (56 -> 67): 68 a/Pl
      // try (58 -> 81): 82 a/Pl
      // try (146 -> 149): 150 a/Pl
      // try (162 -> 171): 172 a/Pl
      // try (177 -> 185): 186 a/Pl
      // try (200 -> 208): 209 a/Pl
      // try (232 -> 236): 236 a/Pl
      // try (268 -> 273): 273 a/Pl
      // try (306 -> 312): 313 a/Pl
      // try (309 -> 318): 319 a/Pl
      // try (348 -> 351): 352 a/Pl
      // try (349 -> 364): 365 a/Pl
      // try (356 -> 371): 372 a/Pl
      // try (369 -> 377): 378 a/Pl
      // try (382 -> 391): 391 a/Pl
      // try (397 -> 401): 402 a/Pl
      // try (407 -> 413): 414 a/Pl
      // try (410 -> 421): 422 a/Pl
      // try (418 -> 428): 429 a/Pl
      // try (426 -> 434): 435 a/Pl
   }

   private static native int A(Object[] var0);

   private static native i9[] D(Object[] var0);

   private static native @Nullable i9 V(Object[] var0);

   private static native @Nullable sG Q(Object[] var0);

   static {
      Loader.initClass(sW.class);
      _a92a247520c3f482923c60402f6a684c();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int b(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native void _a92a247520c3f482923c60402f6a684c();
}
