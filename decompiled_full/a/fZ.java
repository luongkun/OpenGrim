package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import native.Loader;

public class fZ {
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] f;

   public static i9 M(i9 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/fZ.a J
      // 03: ldc2_w 78941878492421
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 68941739161073
      // 0d: lxor
      // 0e: lstore 3
      // 0f: dup2
      // 10: ldc2_w 57033330838394
      // 13: lxor
      // 14: lstore 5
      // 16: pop2
      // 17: ldc2_w 2575785195626810041
      // 1a: lload 1
      // 1b: invokedynamic Ï (JJ)[Ljava/lang/String; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: astore 7
      // 22: lload 3
      // 23: aload 0
      // 24: bipush 2
      // 25: anewarray 4
      // 28: dup_x1
      // 29: swap
      // 2a: bipush 1
      // 2b: swap
      // 2c: aastore
      // 2d: dup_x2
      // 2e: dup_x2
      // 2f: pop
      // 30: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 33: bipush 0
      // 34: swap
      // 35: aastore
      // 36: invokestatic a/fZ.p ([Ljava/lang/Object;)La/CNH;
      // 39: aload 7
      // 3b: ifnonnull b2
      // 3e: ldc2_w 2574753570982000781
      // 41: lload 1
      // 42: invokedynamic Ü (JJ)La/CNH; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: if_acmpeq 86
      // 4a: goto 57
      // 4d: ldc2_w 2572789825065472024
      // 50: lload 1
      // 51: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: ldc2_w 2576036733260812942
      // 5a: lload 1
      // 5b: invokedynamic Ï (JJ)La/ia; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: ldc2_w 2574366291175971559
      // 63: lload 1
      // 64: invokedynamic Ë (Ljava/lang/Object;JJ)La/CE3; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: ldc2_w 2573933001614808927
      // 6c: lload 1
      // 6d: invokedynamic Ü (JJ)La/CNM; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: ldc2_w 2567904200308807300
      // 75: lload 1
      // 76: invokedynamic Ë (Ljava/lang/Object;Ljava/lang/Object;JJ)La/i9; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: areturn
      // 7c: ldc2_w 2572789825065472024
      // 7f: lload 1
      // 80: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: athrow
      // 86: aload 0
      // 87: aload 7
      // 89: ifnonnull cc
      // 8c: lload 5
      // 8e: dup2_x1
      // 8f: pop2
      // 90: bipush 2
      // 91: anewarray 4
      // 94: dup_x1
      // 95: swap
      // 96: bipush 1
      // 97: swap
      // 98: aastore
      // 99: dup_x2
      // 9a: dup_x2
      // 9b: pop
      // 9c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9f: bipush 0
      // a0: swap
      // a1: aastore
      // a2: invokestatic a/fZ.v ([Ljava/lang/Object;)La/CNH;
      // a5: goto b2
      // a8: ldc2_w 2572789825065472024
      // ab: lload 1
      // ac: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1: athrow
      // b2: ldc2_w 2574753570982000781
      // b5: lload 1
      // b6: invokedynamic Ü (JJ)La/CNH; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb: if_acmpne cf
      // be: aload 0
      // bf: goto cc
      // c2: ldc2_w 2572789825065472024
      // c5: lload 1
      // c6: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cb: athrow
      // cc: goto f3
      // cf: ldc2_w 2576036733260812942
      // d2: lload 1
      // d3: invokedynamic Ï (JJ)La/ia; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d8: ldc2_w 2574366291175971559
      // db: lload 1
      // dc: invokedynamic Ë (Ljava/lang/Object;JJ)La/CE3; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e1: ldc2_w 2572869411798744147
      // e4: lload 1
      // e5: invokedynamic Ü (JJ)La/CNM; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ea: ldc2_w 2567904200308807300
      // ed: lload 1
      // ee: invokedynamic Ë (Ljava/lang/Object;Ljava/lang/Object;JJ)La/i9; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f3: areturn
      // try (18 -> 41): 42 a/Pl
      // try (37 -> 59): 59 a/Pl
      // try (63 -> 84): 85 a/Pl
      // try (89 -> 94): 95 a/Pl
   }

   public static CNH S(i9 param0, i9 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/fZ.a J
      // 003: ldc2_w 49133520052098
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 94353510709110
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 97567829297661
      // 014: lxor
      // 015: lstore 6
      // 017: pop2
      // 018: ldc2_w 7005469749499496510
      // 01b: lload 2
      // 01c: invokedynamic Ï (JJ)[Ljava/lang/String; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: astore 8
      // 023: aload 0
      // 024: ldc2_w 7007347095820932568
      // 027: lload 2
      // 028: invokedynamic Ü (JJ)La/CNM; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: aload 8
      // 02f: ifnonnull 078
      // 032: ldc2_w 7006750877824889977
      // 035: lload 2
      // 036: invokedynamic Ë (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: ifeq 06e
      // 03e: goto 04b
      // 041: ldc2_w 7003952656601715359
      // 044: lload 2
      // 045: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: athrow
      // 04b: lload 4
      // 04d: aload 1
      // 04e: bipush 2
      // 04f: anewarray 4
      // 052: dup_x1
      // 053: swap
      // 054: bipush 1
      // 055: swap
      // 056: aastore
      // 057: dup_x2
      // 058: dup_x2
      // 059: pop
      // 05a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 05d: bipush 0
      // 05e: swap
      // 05f: aastore
      // 060: invokestatic a/fZ.p ([Ljava/lang/Object;)La/CNH;
      // 063: areturn
      // 064: ldc2_w 7003952656601715359
      // 067: lload 2
      // 068: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: athrow
      // 06e: aload 0
      // 06f: ldc2_w 7004153479788314324
      // 072: lload 2
      // 073: invokedynamic Ü (JJ)La/CNM; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: aload 8
      // 07a: ifnonnull 0d5
      // 07d: ldc2_w 7006750877824889977
      // 080: lload 2
      // 081: invokedynamic Ë (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: ifeq 0b9
      // 089: goto 096
      // 08c: ldc2_w 7003952656601715359
      // 08f: lload 2
      // 090: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: lload 6
      // 098: aload 1
      // 099: bipush 2
      // 09a: anewarray 4
      // 09d: dup_x1
      // 09e: swap
      // 09f: bipush 1
      // 0a0: swap
      // 0a1: aastore
      // 0a2: dup_x2
      // 0a3: dup_x2
      // 0a4: pop
      // 0a5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a8: bipush 0
      // 0a9: swap
      // 0aa: aastore
      // 0ab: invokestatic a/fZ.v ([Ljava/lang/Object;)La/CNH;
      // 0ae: areturn
      // 0af: ldc2_w 7003952656601715359
      // 0b2: lload 2
      // 0b3: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: athrow
      // 0b9: aload 1
      // 0ba: aload 8
      // 0bc: ifnonnull 11c
      // 0bf: ldc2_w 6999725534555076998
      // 0c2: lload 2
      // 0c3: invokedynamic Ü (JJ)La/CNM; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: goto 0d5
      // 0cb: ldc2_w 7003952656601715359
      // 0ce: lload 2
      // 0cf: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: athrow
      // 0d5: ldc2_w 7006750877824889977
      // 0d8: lload 2
      // 0d9: invokedynamic Ë (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: ifeq 11b
      // 0e1: aload 0
      // 0e2: ldc2_w 7000112763123444626
      // 0e5: lload 2
      // 0e6: invokedynamic Ë (Ljava/lang/Object;JJ)Z bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: ifeq 111
      // 0ee: goto 0fb
      // 0f1: ldc2_w 7003952656601715359
      // 0f4: lload 2
      // 0f5: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: athrow
      // 0fb: ldc2_w 7006929087031384366
      // 0fe: lload 2
      // 0ff: invokedynamic Ü (JJ)La/CNH; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: goto 11a
      // 107: ldc2_w 7003952656601715359
      // 10a: lload 2
      // 10b: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: athrow
      // 111: ldc2_w 7006536525197261322
      // 114: lload 2
      // 115: invokedynamic Ü (JJ)La/CNH; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: areturn
      // 11b: aload 0
      // 11c: aload 8
      // 11e: ifnonnull 148
      // 121: ldc2_w 7006193991668137517
      // 124: lload 2
      // 125: invokedynamic Ë (Ljava/lang/Object;JJ)Z bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: ifeq 16f
      // 12d: goto 13a
      // 130: ldc2_w 7003952656601715359
      // 133: lload 2
      // 134: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: athrow
      // 13a: aload 0
      // 13b: goto 148
      // 13e: ldc2_w 7003952656601715359
      // 141: lload 2
      // 142: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: athrow
      // 148: aload 8
      // 14a: ifnonnull 184
      // 14d: ldc2_w 7006072606182904632
      // 150: lload 2
      // 151: invokedynamic Ë (Ljava/lang/Object;JJ)La/n4; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: ldc2_w 7006178284622165785
      // 159: lload 2
      // 15a: invokedynamic Ë (Ljava/lang/Object;JJ)Z bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: ifeq 183
      // 162: goto 16f
      // 165: ldc2_w 7003952656601715359
      // 168: lload 2
      // 169: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: athrow
      // 16f: ldc2_w 7006536525197261322
      // 172: lload 2
      // 173: invokedynamic Ü (JJ)La/CNH; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: areturn
      // 179: ldc2_w 7003952656601715359
      // 17c: lload 2
      // 17d: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: athrow
      // 183: aload 1
      // 184: aload 8
      // 186: ifnonnull 1b9
      // 189: ldc2_w 7003849138444837654
      // 18c: lload 2
      // 18d: invokedynamic Ï (Ljava/lang/Object;JJ)Z bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: ifeq 1b8
      // 195: goto 1a2
      // 198: ldc2_w 7003952656601715359
      // 19b: lload 2
      // 19c: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: athrow
      // 1a2: ldc2_w 7006453278312551041
      // 1a5: lload 2
      // 1a6: invokedynamic Ü (JJ)La/CNH; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: goto 1e4
      // 1ae: ldc2_w 7003952656601715359
      // 1b1: lload 2
      // 1b2: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: athrow
      // 1b8: aload 1
      // 1b9: ldc2_w 7005741675613745166
      // 1bc: lload 2
      // 1bd: invokedynamic Ï (Ljava/lang/Object;JJ)Z bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: ifeq 1db
      // 1c5: ldc2_w 7005784950681781430
      // 1c8: lload 2
      // 1c9: invokedynamic Ü (JJ)La/CNH; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: goto 1e4
      // 1d1: ldc2_w 7003952656601715359
      // 1d4: lload 2
      // 1d5: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: athrow
      // 1db: ldc2_w 7006536525197261322
      // 1de: lload 2
      // 1df: invokedynamic Ü (JJ)La/CNH; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: areturn
      // try (18 -> 28): 29 a/Pl
      // try (24 -> 51): 51 a/Pl
      // try (59 -> 65): 66 a/Pl
      // try (61 -> 88): 88 a/Pl
      // try (92 -> 98): 99 a/Pl
      // try (103 -> 112): 113 a/Pl
      // try (107 -> 121): 121 a/Pl
      // try (130 -> 136): 137 a/Pl
      // try (132 -> 142): 143 a/Pl
      // try (147 -> 156): 157 a/Pl
      // try (149 -> 165): 165 a/Pl
      // try (170 -> 176): 177 a/Pl
      // try (172 -> 185): 185 a/Pl
      // try (190 -> 198): 198 a/Pl
   }

   public static native List<GJ> r(bf var0, wX var1, i9 var2);

   public static boolean f(i9 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/fZ.a J
      // 03: ldc2_w 140272403627585
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 70719087401101821
      // 0b: lload 1
      // 0c: invokedynamic Ï (JJ)[Ljava/lang/String; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w 65115783900600389
      // 16: lload 1
      // 17: invokedynamic Ü (JJ)La/CNM; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c: ldc2_w 71962970315347386
      // 1f: lload 1
      // 20: invokedynamic Ë (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: aload 3
      // 26: ifnonnull 5f
      // 29: ifne 5e
      // 2c: goto 39
      // 2f: ldc2_w 67653952605156188
      // 32: lload 1
      // 33: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: aload 0
      // 3a: invokestatic a/fZ.u (La/i9;)Z
      // 3d: aload 3
      // 3e: ifnonnull 5f
      // 41: goto 4e
      // 44: ldc2_w 67653952605156188
      // 47: lload 1
      // 48: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: ifeq 62
      // 51: goto 5e
      // 54: ldc2_w 67653952605156188
      // 57: lload 1
      // 58: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: bipush 1
      // 5f: goto 63
      // 62: bipush 0
      // 63: ireturn
      // try (8 -> 18): 19 a/Pl
      // try (17 -> 27): 28 a/Pl
      // try (23 -> 33): 34 a/Pl
   }

   private static native CNH p(Object[] var0);

   private static native CNH v(Object[] var0);

   public static native boolean H(CJT var0, Pg var1);

   public static boolean S(i9 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/fZ.a J
      // 03: ldc2_w 34244312535917
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -5920159744261208879
      // 0b: lload 1
      // 0c: invokedynamic Ï (JJ)[Ljava/lang/String; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 47
      // 17: ldc2_w -5920904109559617668
      // 1a: lload 1
      // 1b: invokedynamic Ü (JJ)La/CNM; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: ldc2_w -5921167781964842858
      // 23: lload 1
      // 24: invokedynamic Ë (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: ifeq 71
      // 2c: goto 39
      // 2f: ldc2_w -5918791627313127824
      // 32: lload 1
      // 33: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: aload 0
      // 3a: goto 47
      // 3d: ldc2_w -5918791627313127824
      // 40: lload 1
      // 41: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: ldc2_w -5920647599622758441
      // 4a: lload 1
      // 4b: invokedynamic Ë (Ljava/lang/Object;JJ)La/n4; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: ldc2_w -5920613322064757770
      // 53: lload 1
      // 54: invokedynamic Ë (Ljava/lang/Object;JJ)Z bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: aload 3
      // 5a: ifnonnull 6e
      // 5d: ifeq 71
      // 60: goto 6d
      // 63: ldc2_w -5918791627313127824
      // 66: lload 1
      // 67: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: bipush 1
      // 6e: goto 72
      // 71: bipush 0
      // 72: ireturn
      // try (8 -> 18): 19 a/Pl
      // try (11 -> 24): 25 a/Pl
      // try (29 -> 38): 39 a/Pl
   }

   public static boolean h(i9 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/fZ.a J
      // 03: ldc2_w 77576923589984
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 1430464350129421020
      // 0b: lload 1
      // 0c: invokedynamic Ï (JJ)[Ljava/lang/String; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 47
      // 17: ldc2_w 1431961230920012337
      // 1a: lload 1
      // 1b: invokedynamic Ü (JJ)La/CNM; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: ldc2_w 1431741080416798363
      // 23: lload 1
      // 24: invokedynamic Ë (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: ifeq 71
      // 2c: goto 39
      // 2f: ldc2_w 1428032459338768509
      // 32: lload 1
      // 33: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: aload 0
      // 3a: goto 47
      // 3d: ldc2_w 1428032459338768509
      // 40: lload 1
      // 41: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: ldc2_w 1430169734759571930
      // 4a: lload 1
      // 4b: invokedynamic Ë (Ljava/lang/Object;JJ)La/n4; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: ldc2_w 1430060170885383675
      // 53: lload 1
      // 54: invokedynamic Ë (Ljava/lang/Object;JJ)Z bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: aload 3
      // 5a: ifnonnull 6e
      // 5d: ifeq 71
      // 60: goto 6d
      // 63: ldc2_w 1428032459338768509
      // 66: lload 1
      // 67: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/fZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: bipush 1
      // 6e: goto 72
      // 71: bipush 0
      // 72: ireturn
      // try (8 -> 18): 19 a/Pl
      // try (11 -> 24): 25 a/Pl
      // try (29 -> 38): 39 a/Pl
   }

   public static native boolean u(i9 var0);

   static {
      Loader.initClass(fZ.class);
      _07ab6549e65cd2287e36d77f61e26bd3();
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

   private static native void _07ab6549e65cd2287e36d77f61e26bd3();
}
