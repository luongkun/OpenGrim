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

public class uL extends xC {
   private final bA d;
   private final AI G;
   private final bZ N;
   private final ri X;
   private final ri j;
   private final bu D;
   private final rR a;
   private final rR L;
   private final bA J;
   private final AI z;
   private static long b;
   private static long[] c;
   private static ConcurrentMap f;
   private static Map g;
   private static Object[] h;
   private static String[] k;

   public uL() {
      long var1 = b ^ 34915346255769L;
      super(eu.B(a<"m">(22781, 7771622622855728667L ^ var1), false, zO.z));
      int[] var10003 = new int[a<"m">(28319, 601492454905460853L ^ var1)];
      var10003[0] = a<"m">(19544, 4855380030001289900L ^ var1);
      var10003[1] = a<"m">(19201, 4355439682954141161L ^ var1);
      var10003[2] = a<"m">(19201, 4355439682954141161L ^ var1);
      var10003[3] = a<"m">(1512, 3423483506288186122L ^ var1);
      var10003[4] = a<"m">(30133, 3342104990652441413L ^ var1);
      var10003[5] = a<"m">(15037, 171177097813060679L ^ var1);
      var10003[a<"m">(25801, 2111023050167661118L ^ var1)] = a<"m">(5923, 5377640428469567964L ^ var1);
      var10003[a<"m">(30683, 3047825933602005307L ^ var1)] = a<"m">(7420, 8674035584871221764L ^ var1);
      var10003[a<"m">(6003, 5129027936376701335L ^ var1)] = a<"m">(27372, 3043925201505631261L ^ var1);
      var10003[a<"m">(32675, 7990330311800400252L ^ var1)] = a<"m">(25794, 5547496160230486561L ^ var1);
      var10003[a<"m">(19099, 5376962817952324718L ^ var1)] = a<"m">(15037, 171177097813060679L ^ var1);
      var10003[a<"m">(17719, 1719618582545798106L ^ var1)] = a<"m">(23737, 4985958114054670922L ^ var1);
      var10003[a<"m">(15847, 7361059381107682059L ^ var1)] = a<"m">(26956, 7003712674752380841L ^ var1);
      this.d = b<"Ä">(b<"Ä">(new bA(b<"ä">(var10003, -795010411188420522L, var1)), CFi.Z, -794893210434090565L, var1), -795843461948938511L, var1);
      int[] var10004 = new int[a<"m">(6003, 5129027936376701335L ^ var1)];
      var10004[0] = a<"m">(19798, 8063541205381258169L ^ var1);
      var10004[1] = a<"m">(30973, 2432454000022105620L ^ var1);
      var10004[2] = a<"m">(25794, 5547496160230486561L ^ var1);
      var10004[3] = a<"m">(3283, 863538289111030333L ^ var1);
      var10004[4] = a<"m">(25794, 5547496160230486561L ^ var1);
      var10004[5] = a<"m">(3283, 863538289111030333L ^ var1);
      var10004[a<"m">(25801, 2111023050167661118L ^ var1)] = a<"m">(15037, 171177097813060679L ^ var1);
      var10004[a<"m">(30683, 3047825933602005307L ^ var1)] = a<"m">(26956, 7003712674752380841L ^ var1);
      this.G = b<"Ä">(new AI(this, b<"ä">(var10004, -795010411188420522L, var1)), new AY[]{this.d}, -798534738445510053L, var1);
      var10003 = new int[a<"m">(25801, 2111023050167661118L ^ var1)];
      var10003[0] = a<"m">(27372, 3043925201505631261L ^ var1);
      var10003[1] = a<"m">(7398, 2845151709761358394L ^ var1);
      var10003[2] = a<"m">(30973, 2432454000022105620L ^ var1);
      var10003[3] = a<"m">(1512, 3423483506288186122L ^ var1);
      var10003[4] = a<"m">(7613, 839818069462502223L ^ var1);
      var10003[5] = a<"m">(15037, 171177097813060679L ^ var1);
      this.N = new bZ(b<"ä">(var10003, -795010411188420522L, var1));
      this.X = new ri(
         this.N,
         b<"ä">(
            new int[]{a<"m">(19544, 4855380030001289900L ^ var1), a<"m">(19201, 4355439682954141161L ^ var1), a<"m">(19201, 4355439682954141161L ^ var1)},
            -795010411188420522L,
            var1
         )
      );
      bZ var4 = this.N;
      var10004 = new int[a<"m">(32675, 7990330311800400252L ^ var1)];
      var10004[0] = a<"m">(11723, 743112063283395360L ^ var1);
      var10004[1] = a<"m">(16462, 2742203370475460265L ^ var1);
      var10004[2] = a<"m">(15037, 171177097813060679L ^ var1);
      var10004[3] = a<"m">(24010, 7566765068155423542L ^ var1);
      var10004[4] = a<"m">(3283, 863538289111030333L ^ var1);
      var10004[5] = a<"m">(21365, 7356488889550013838L ^ var1);
      var10004[a<"m">(25801, 2111023050167661118L ^ var1)] = a<"m">(3283, 863538289111030333L ^ var1);
      var10004[a<"m">(30683, 3047825933602005307L ^ var1)] = a<"m">(15037, 171177097813060679L ^ var1);
      var10004[a<"m">(6003, 5129027936376701335L ^ var1)] = a<"m">(5923, 5377640428469567964L ^ var1);
      this.j = new ri(var4, b<"ä">(var10004, -795010411188420522L, var1));
      var10003 = new int[a<"m">(30683, 3047825933602005307L ^ var1)];
      var10003[0] = a<"m">(31991, 6746827270549350921L ^ var1);
      var10003[1] = a<"m">(1512, 3423483506288186122L ^ var1);
      var10003[2] = a<"m">(7613, 839818069462502223L ^ var1);
      var10003[3] = a<"m">(4021, 7813512713170016579L ^ var1);
      var10003[4] = a<"m">(7420, 8674035584871221764L ^ var1);
      var10003[5] = a<"m">(22523, 5818750618137854234L ^ var1);
      var10003[a<"m">(25801, 2111023050167661118L ^ var1)] = a<"m">(30973, 2432454000022105620L ^ var1);
      this.D = b<"Ä">(new bu(b<"ä">(var10003, -795010411188420522L, var1)), 1, -798266971343904939L, var1);
      this.a = b<"Ä">(
         new rR(
            this.D,
            b<"ä">(
               new int[]{
                  a<"m">(1445, 7068339044093449083L ^ var1),
                  a<"m">(19201, 4355439682954141161L ^ var1),
                  a<"m">(1452, 7118424037950837585L ^ var1),
                  a<"m">(24010, 7566765068155423542L ^ var1),
                  a<"m">(15037, 171177097813060679L ^ var1)
               },
               -795010411188420522L,
               var1
            )
         ),
         -798899538812206737L,
         var1
      );
      this.L = b<"Ä">(
         new rR(
            this.D,
            b<"ä">(
               new int[]{
                  a<"m">(10963, 1578342852902157354L ^ var1),
                  a<"m">(7613, 839818069462502223L ^ var1),
                  a<"m">(15037, 171177097813060679L ^ var1),
                  a<"m">(1452, 7118424037950837585L ^ var1),
                  a<"m">(4021, 7813512713170016579L ^ var1)
               },
               -795010411188420522L,
               var1
            )
         ),
         -798899538812206737L,
         var1
      );
      var10003 = new int[a<"m">(25801, 2111023050167661118L ^ var1)];
      var10003[0] = a<"m">(10963, 1578342852902157354L ^ var1);
      var10003[1] = a<"m">(19201, 4355439682954141161L ^ var1);
      var10003[2] = a<"m">(1512, 3423483506288186122L ^ var1);
      var10003[3] = a<"m">(24010, 7566765068155423542L ^ var1);
      var10003[4] = a<"m">(4021, 7813512713170016579L ^ var1);
      var10003[5] = a<"m">(26956, 7003712674752380841L ^ var1);
      this.J = b<"Ä">(
         b<"Ä">(new bA(b<"ä">(var10003, -795010411188420522L, var1)), CFi.X, -794893210434090565L, var1),
         b<"ä">(new CNH[]{b<"T">(-796880697344563675L, var1), b<"T">(-795899272554839796L, var1)}, -799122507406398813L, var1),
         -795413150010117355L,
         var1
      );
      var10004 = new int[a<"m">(25801, 2111023050167661118L ^ var1)];
      var10004[0] = a<"m">(10963, 1578342852902157354L ^ var1);
      var10004[1] = a<"m">(19201, 4355439682954141161L ^ var1);
      var10004[2] = a<"m">(1512, 3423483506288186122L ^ var1);
      var10004[3] = a<"m">(24010, 7566765068155423542L ^ var1);
      var10004[4] = a<"m">(4021, 7813512713170016579L ^ var1);
      var10004[5] = a<"m">(26956, 7003712674752380841L ^ var1);
      this.z = b<"Ä">(new AI(this, b<"ä">(var10004, -795010411188420522L, var1)), new AY[]{this.N, this.D, this.J}, -798534738445510053L, var1);
      b<"Ä">(this.J, this.j::P, -795234613241637952L, var1);
   }

   @EventHandler
   public void X(J6 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/uL.b J
      // 003: ldc2_w 60255679360497
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 90792184746424
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: ldc2_w 6241186627367082956
      // 014: lload 2
      // 015: invokedynamic ä (JJ)Z bsm=a/uL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: istore 6
      // 01c: aload 0
      // 01d: iload 6
      // 01f: ifne 047
      // 022: ldc2_w 6233618915115986957
      // 025: lload 2
      // 026: invokedynamic Ä (Ljava/lang/Object;JJ)Z bsm=a/uL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: ifne 046
      // 02e: goto 03b
      // 031: ldc2_w 6240257644720311675
      // 034: lload 2
      // 035: invokedynamic ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/uL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: athrow
      // 03b: return
      // 03c: ldc2_w 6240257644720311675
      // 03f: lload 2
      // 040: invokedynamic ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/uL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: athrow
      // 046: aload 0
      // 047: iload 6
      // 049: ifne 07a
      // 04c: lload 4
      // 04e: bipush 1
      // 04f: anewarray 298
      // 052: dup_x2
      // 053: dup_x2
      // 054: pop
      // 055: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 058: bipush 0
      // 059: swap
      // 05a: aastore
      // 05b: invokevirtual a/uL.B ([Ljava/lang/Object;)Z
      // 05e: ifne 079
      // 061: goto 06e
      // 064: ldc2_w 6240257644720311675
      // 067: lload 2
      // 068: invokedynamic ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/uL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: athrow
      // 06e: return
      // 06f: ldc2_w 6240257644720311675
      // 072: lload 2
      // 073: invokedynamic ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/uL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: athrow
      // 079: aload 0
      // 07a: iload 6
      // 07c: ifne 0a9
      // 07f: getfield a/uL.j La/ri;
      // 082: ldc2_w 6233085031264643047
      // 085: lload 2
      // 086: invokedynamic Ä (Ljava/lang/Object;JJ)Z bsm=a/uL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: ifeq 0d6
      // 08e: goto 09b
      // 091: ldc2_w 6240257644720311675
      // 094: lload 2
      // 095: invokedynamic ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/uL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: athrow
      // 09b: aload 0
      // 09c: goto 0a9
      // 09f: ldc2_w 6240257644720311675
      // 0a2: lload 2
      // 0a3: invokedynamic ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/uL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: athrow
      // 0a9: getfield a/uL.J La/bA;
      // 0ac: aload 1
      // 0ad: ldc2_w 6233988356872610517
      // 0b0: lload 2
      // 0b1: invokedynamic Ä (Ljava/lang/Object;JJ)La/i9; bsm=a/uL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: ldc2_w 6240150942180169648
      // 0b9: lload 2
      // 0ba: invokedynamic Ä (Ljava/lang/Object;JJ)La/CNM; bsm=a/uL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: ldc2_w 6233158041945615383
      // 0c2: lload 2
      // 0c3: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/uL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: ifne 0d6
      // 0cb: return
      // 0cc: ldc2_w 6240257644720311675
      // 0cf: lload 2
      // 0d0: invokedynamic ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/uL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: athrow
      // 0d6: aload 1
      // 0d7: bipush 1
      // 0d8: ldc2_w 6241219287575167433
      // 0db: lload 2
      // 0dc: invokedynamic Ä (Ljava/lang/Object;ZJJ)V bsm=a/uL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: aload 1
      // 0e2: ldc2_w 6241339520797459436
      // 0e5: lload 2
      // 0e6: invokedynamic ä (JJ)La/ia; bsm=a/uL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: ldc2_w 6233562145281324636
      // 0ee: lload 2
      // 0ef: invokedynamic Ä (Ljava/lang/Object;JJ)La/C0e; bsm=a/uL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: ldc2_w 6233903680966448430
      // 0f7: lload 2
      // 0f8: invokedynamic Ä (Ljava/lang/Object;JJ)La/Kr; bsm=a/uL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: ldc2_w 6241749650513599734
      // 100: lload 2
      // 101: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/uL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: return
      // try (14 -> 21): 22 a/Pl
      // try (17 -> 27): 27 a/Pl
      // try (32 -> 46): 47 a/Pl
      // try (34 -> 52): 52 a/Pl
      // try (57 -> 64): 65 a/Pl
      // try (59 -> 70): 71 a/Pl
      // try (75 -> 88): 88 a/Pl
   }

   @EventHandler
   public void w(Jf param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/uL.b J
      // 03: ldc2_w 70164731707858
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -4990499424941115409
      // 0b: lload 2
      // 0c: invokedynamic ä (JJ)Z bsm=a/uL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 0
      // 14: iload 4
      // 16: ifne 3e
      // 19: ldc2_w -4998632208843334610
      // 1c: lload 2
      // 1d: invokedynamic Ä (Ljava/lang/Object;JJ)Z bsm=a/uL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: ifne 3d
      // 25: goto 32
      // 28: ldc2_w -4991448131120029352
      // 2b: lload 2
      // 2c: invokedynamic ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/uL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: athrow
      // 32: return
      // 33: ldc2_w -4991448131120029352
      // 36: lload 2
      // 37: invokedynamic ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/uL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 0
      // 3e: getfield a/uL.d La/bA;
      // 41: ldc2_w -4991247455071453921
      // 44: lload 2
      // 45: invokedynamic T (JJ)La/mx; bsm=a/uL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: ldc2_w -4990291628508246065
      // 4d: lload 2
      // 4e: invokedynamic Ä (Ljava/lang/Object;JJ)La/z1; bsm=a/uL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: ldc2_w -4998479847125099377
      // 56: lload 2
      // 57: invokedynamic Ä (Ljava/lang/Object;JJ)La/Pg; bsm=a/uL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: ldc2_w -4991607772518783574
      // 5f: lload 2
      // 60: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/uL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: ifne 73
      // 68: return
      // 69: ldc2_w -4991448131120029352
      // 6c: lload 2
      // 6d: invokedynamic ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/uL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: athrow
      // 73: aload 1
      // 74: ldc2_w -4991485262012549307
      // 77: lload 2
      // 78: invokedynamic Ä (Ljava/lang/Object;JJ)F bsm=a/uL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: fstore 5
      // 7f: ldc2_w -4991247455071453921
      // 82: lload 2
      // 83: invokedynamic T (JJ)La/mx; bsm=a/uL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: ldc2_w -4990291628508246065
      // 8b: lload 2
      // 8c: invokedynamic Ä (Ljava/lang/Object;JJ)La/z1; bsm=a/uL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91: ldc2_w -4998365785381042806
      // 94: lload 2
      // 95: invokedynamic Ä (Ljava/lang/Object;JJ)D bsm=a/uL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: dstore 6
      // 9c: ldc2_w -4991247455071453921
      // 9f: lload 2
      // a0: invokedynamic T (JJ)La/mx; bsm=a/uL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: ldc2_w -4990244264041841182
      // a8: lload 2
      // a9: invokedynamic Ä (Ljava/lang/Object;JJ)La/SI; bsm=a/uL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae: astore 8
      // b0: ldc2_w -4991247455071453921
      // b3: lload 2
      // b4: invokedynamic T (JJ)La/mx; bsm=a/uL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9: ldc2_w -4990348869066248241
      // bc: lload 2
      // bd: invokedynamic ä (JJ)La/ia; bsm=a/uL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c2: ldc2_w -4998339074417823112
      // c5: lload 2
      // c6: invokedynamic Ä (Ljava/lang/Object;JJ)La/n7; bsm=a/uL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cb: aload 8
      // cd: dload 6
      // cf: fload 5
      // d1: bipush 0
      // d2: ldc2_w -4990664612132236074
      // d5: lload 2
      // d6: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;DFZJJ)La/la; bsm=a/uL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // db: ldc2_w -4998082294500266378
      // de: lload 2
      // df: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/uL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e4: aload 1
      // e5: bipush 1
      // e6: ldc2_w -4991022833046701190
      // e9: lload 2
      // ea: invokedynamic Ä (Ljava/lang/Object;ZJJ)V bsm=a/uL.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ef: return
      // try (8 -> 15): 16 a/Pl
      // try (11 -> 21): 21 a/Pl
      // try (26 -> 41): 41 a/Pl
   }

   private native boolean B(Object[] var1);

   static {
      Loader.initClass(uL.class);
      _e9e20a2d9193e08d07194d9695e400f6();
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

   private static native void _e9e20a2d9193e08d07194d9695e400f6();
}
