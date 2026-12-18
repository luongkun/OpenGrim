package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;
import native.Loader;

public enum lk {
   U,
   t,
   K,
   L,
   h,
   M;

   private static long a;
   private static long b;
   private static Object[] d;
   private static String[] e;

   boolean d(Object[] param1) {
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
      // 0c: getstatic a/lk.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 6972557662851139461
      // 15: lload 2
      // 16: invokedynamic $ (JJ)[Ljava/lang/String; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 0
      // 1e: aload 4
      // 20: ifnonnull 44
      // 23: getstatic a/lk.t La/lk;
      // 26: if_acmpeq 70
      // 29: goto 36
      // 2c: ldc2_w 6973578769331577428
      // 2f: lload 2
      // 30: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: goto 44
      // 3a: ldc2_w 6973578769331577428
      // 3d: lload 2
      // 3e: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: athrow
      // 44: aload 4
      // 46: ifnonnull 6a
      // 49: getstatic a/lk.K La/lk;
      // 4c: if_acmpeq 70
      // 4f: goto 5c
      // 52: ldc2_w 6973578769331577428
      // 55: lload 2
      // 56: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: aload 0
      // 5d: goto 6a
      // 60: ldc2_w 6973578769331577428
      // 63: lload 2
      // 64: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: athrow
      // 6a: getstatic a/lk.h La/lk;
      // 6d: if_acmpne 7e
      // 70: bipush 1
      // 71: goto 7f
      // 74: ldc2_w 6973578769331577428
      // 77: lload 2
      // 78: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: athrow
      // 7e: bipush 0
      // 7f: ireturn
      // try (16 -> 21): 22 java/lang/MatchException
      // try (19 -> 27): 28 java/lang/MatchException
      // try (32 -> 36): 37 java/lang/MatchException
      // try (34 -> 42): 43 java/lang/MatchException
      // try (47 -> 51): 51 java/lang/MatchException
   }

   public CNH b(i9 var1, i9 var2) {
      long var3 = a ^ 130558459105378L;

      try {
         switch (this) {
            case U:
            case L:
               return a<"Ç">(5131163920131610121L, var3);
            case t:
            case K:
            case M:
               return a<"É">(
                  a<"É">(a<"$">(5131453051951454488L, var3), 5130997404384791189L, var3),
                  a<"É">(a<"$">(var2, 5130105955886115139L, var3), 5132654977541992767L, var3),
                  5131353421427828823L,
                  var3
               );
            case h:
               return a<"$">(var1, var2, 5129639580741930602L, var3);
            default:
               throw new MatchException(null, null);
         }
      } catch (MatchException var5) {
         throw a<"$">(var5, 5130461965558531488L, var3);
      }
   }

   public static lk L(i9 param0, i9 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/lk.a J
      // 003: ldc2_w 127778859091910
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 139618250188671
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 98383780883944
      // 014: lxor
      // 015: lstore 6
      // 017: pop2
      // 018: ldc2_w 1194489368892143573
      // 01b: lload 2
      // 01c: invokedynamic $ (JJ)[Ljava/lang/String; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: astore 8
      // 023: aload 1
      // 024: aload 8
      // 026: ifnonnull 0ba
      // 029: ldc2_w 1195562398390047251
      // 02c: lload 2
      // 02d: invokedynamic É (Ljava/lang/Object;JJ)Z bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: ifeq 0b9
      // 035: goto 042
      // 038: ldc2_w 1195439007116726788
      // 03b: lload 2
      // 03c: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: athrow
      // 042: aload 0
      // 043: ldc2_w 1194732737689496026
      // 046: lload 2
      // 047: invokedynamic É (Ljava/lang/Object;JJ)Z bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: aload 8
      // 04e: ifnonnull 0a2
      // 051: goto 05e
      // 054: ldc2_w 1195439007116726788
      // 057: lload 2
      // 058: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: athrow
      // 05e: ifne 0a5
      // 061: goto 06e
      // 064: ldc2_w 1195439007116726788
      // 067: lload 2
      // 068: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: athrow
      // 06e: ldc2_w 1194183788536221372
      // 071: lload 2
      // 072: invokedynamic $ (JJ)La/ia; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: ldc2_w 1193722718573092145
      // 07a: lload 2
      // 07b: invokedynamic É (Ljava/lang/Object;JJ)La/CE3; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: aload 0
      // 081: ldc2_w 1197632091678156443
      // 084: lload 2
      // 085: invokedynamic É (Ljava/lang/Object;JJ)La/CNM; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: ldc2_w 1195055716780896558
      // 08d: lload 2
      // 08e: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: fconst_0
      // 094: fcmpg
      // 095: goto 0a2
      // 098: ldc2_w 1195439007116726788
      // 09b: lload 2
      // 09c: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: athrow
      // 0a2: ifge 0b5
      // 0a5: getstatic a/lk.U La/lk;
      // 0a8: goto 0b8
      // 0ab: ldc2_w 1195439007116726788
      // 0ae: lload 2
      // 0af: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: athrow
      // 0b5: getstatic a/lk.M La/lk;
      // 0b8: areturn
      // 0b9: aload 0
      // 0ba: aload 8
      // 0bc: ifnonnull 0e8
      // 0bf: aload 1
      // 0c0: ldc2_w 1193611515584041246
      // 0c3: lload 2
      // 0c4: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: ifeq 0e7
      // 0cc: goto 0d9
      // 0cf: ldc2_w 1195439007116726788
      // 0d2: lload 2
      // 0d3: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: athrow
      // 0d9: getstatic a/lk.U La/lk;
      // 0dc: areturn
      // 0dd: ldc2_w 1195439007116726788
      // 0e0: lload 2
      // 0e1: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: athrow
      // 0e7: aload 0
      // 0e8: aload 8
      // 0ea: ifnonnull 11f
      // 0ed: aload 1
      // 0ee: ldc2_w 1194622190825920974
      // 0f1: lload 2
      // 0f2: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/CNH; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: ldc2_w 1193890333829398957
      // 0fa: lload 2
      // 0fb: invokedynamic Ç (JJ)La/CNH; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: if_acmpeq 11e
      // 103: goto 110
      // 106: ldc2_w 1195439007116726788
      // 109: lload 2
      // 10a: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: athrow
      // 110: getstatic a/lk.h La/lk;
      // 113: areturn
      // 114: ldc2_w 1195439007116726788
      // 117: lload 2
      // 118: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: athrow
      // 11e: aload 1
      // 11f: aload 8
      // 121: ifnonnull 1be
      // 124: ldc2_w 1194954293251631787
      // 127: lload 2
      // 128: invokedynamic $ (Ljava/lang/Object;JJ)Z bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: ifeq 1b4
      // 130: goto 13d
      // 133: ldc2_w 1195439007116726788
      // 136: lload 2
      // 137: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: athrow
      // 13d: aload 0
      // 13e: ldc2_w 1194732737689496026
      // 141: lload 2
      // 142: invokedynamic É (Ljava/lang/Object;JJ)Z bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: aload 8
      // 149: ifnonnull 19d
      // 14c: goto 159
      // 14f: ldc2_w 1195439007116726788
      // 152: lload 2
      // 153: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: athrow
      // 159: ifne 1a0
      // 15c: goto 169
      // 15f: ldc2_w 1195439007116726788
      // 162: lload 2
      // 163: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: athrow
      // 169: ldc2_w 1194183788536221372
      // 16c: lload 2
      // 16d: invokedynamic $ (JJ)La/ia; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: ldc2_w 1193722718573092145
      // 175: lload 2
      // 176: invokedynamic É (Ljava/lang/Object;JJ)La/CE3; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: aload 0
      // 17c: ldc2_w 1197632091678156443
      // 17f: lload 2
      // 180: invokedynamic É (Ljava/lang/Object;JJ)La/CNM; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: ldc2_w 1195055716780896558
      // 188: lload 2
      // 189: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: fconst_0
      // 18f: fcmpg
      // 190: goto 19d
      // 193: ldc2_w 1195439007116726788
      // 196: lload 2
      // 197: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: athrow
      // 19d: ifge 1b0
      // 1a0: getstatic a/lk.U La/lk;
      // 1a3: goto 1b3
      // 1a6: ldc2_w 1195439007116726788
      // 1a9: lload 2
      // 1aa: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: athrow
      // 1b0: getstatic a/lk.M La/lk;
      // 1b3: areturn
      // 1b4: aload 1
      // 1b5: ldc2_w 1195088494664842983
      // 1b8: lload 2
      // 1b9: invokedynamic $ (Ljava/lang/Object;JJ)La/i9; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: aload 8
      // 1c0: ifnonnull 204
      // 1c3: ldc2_w 1197632091678156443
      // 1c6: lload 2
      // 1c7: invokedynamic É (Ljava/lang/Object;JJ)La/CNM; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: lload 4
      // 1ce: dup2_x1
      // 1cf: pop2
      // 1d0: bipush 2
      // 1d1: anewarray 164
      // 1d4: dup_x1
      // 1d5: swap
      // 1d6: bipush 1
      // 1d7: swap
      // 1d8: aastore
      // 1d9: dup_x2
      // 1da: dup_x2
      // 1db: pop
      // 1dc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1df: bipush 0
      // 1e0: swap
      // 1e1: aastore
      // 1e2: invokestatic a/lk.O ([Ljava/lang/Object;)Z
      // 1e5: ifeq 203
      // 1e8: goto 1f5
      // 1eb: ldc2_w 1195439007116726788
      // 1ee: lload 2
      // 1ef: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: athrow
      // 1f5: getstatic a/lk.U La/lk;
      // 1f8: areturn
      // 1f9: ldc2_w 1195439007116726788
      // 1fc: lload 2
      // 1fd: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: athrow
      // 203: aload 0
      // 204: aload 8
      // 206: ifnonnull 2a5
      // 209: ldc2_w 1197632091678156443
      // 20c: lload 2
      // 20d: invokedynamic É (Ljava/lang/Object;JJ)La/CNM; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 212: aload 1
      // 213: ldc2_w 1197632091678156443
      // 216: lload 2
      // 217: invokedynamic É (Ljava/lang/Object;JJ)La/CNM; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21c: if_acmpeq 2a4
      // 21f: goto 22c
      // 222: ldc2_w 1195439007116726788
      // 225: lload 2
      // 226: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22b: athrow
      // 22c: aload 0
      // 22d: ldc2_w 1194732737689496026
      // 230: lload 2
      // 231: invokedynamic É (Ljava/lang/Object;JJ)Z bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 236: aload 8
      // 238: ifnonnull 28d
      // 23b: goto 248
      // 23e: ldc2_w 1195439007116726788
      // 241: lload 2
      // 242: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 247: athrow
      // 248: ifeq 266
      // 24b: goto 258
      // 24e: ldc2_w 1195439007116726788
      // 251: lload 2
      // 252: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 257: athrow
      // 258: getstatic a/lk.t La/lk;
      // 25b: areturn
      // 25c: ldc2_w 1195439007116726788
      // 25f: lload 2
      // 260: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 265: athrow
      // 266: ldc2_w 1194183788536221372
      // 269: lload 2
      // 26a: invokedynamic $ (JJ)La/ia; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26f: ldc2_w 1193722718573092145
      // 272: lload 2
      // 273: invokedynamic É (Ljava/lang/Object;JJ)La/CE3; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 278: aload 0
      // 279: ldc2_w 1197632091678156443
      // 27c: lload 2
      // 27d: invokedynamic É (Ljava/lang/Object;JJ)La/CNM; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 282: ldc2_w 1195055716780896558
      // 285: lload 2
      // 286: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28b: fconst_0
      // 28c: fcmpg
      // 28d: ifge 2a0
      // 290: getstatic a/lk.U La/lk;
      // 293: goto 2a3
      // 296: ldc2_w 1195439007116726788
      // 299: lload 2
      // 29a: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/lk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29f: athrow
      // 2a0: getstatic a/lk.M La/lk;
      // 2a3: areturn
      // 2a4: aload 0
      // 2a5: aload 1
      // 2a6: lload 6
      // 2a8: bipush 3
      // 2a9: anewarray 164
      // 2ac: dup_x2
      // 2ad: dup_x2
      // 2ae: pop
      // 2af: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2b2: bipush 2
      // 2b3: swap
      // 2b4: aastore
      // 2b5: dup_x1
      // 2b6: swap
      // 2b7: bipush 1
      // 2b8: swap
      // 2b9: aastore
      // 2ba: dup_x1
      // 2bb: swap
      // 2bc: bipush 0
      // 2bd: swap
      // 2be: aastore
      // 2bf: invokestatic a/lk.w ([Ljava/lang/Object;)La/lk;
      // 2c2: areturn
      // try (18 -> 25): 26 java/lang/MatchException
      // try (21 -> 36): 37 java/lang/MatchException
      // try (30 -> 42): 43 java/lang/MatchException
      // try (41 -> 62): 63 java/lang/MatchException
      // try (67 -> 70): 70 java/lang/MatchException
      // try (77 -> 84): 85 java/lang/MatchException
      // try (79 -> 91): 91 java/lang/MatchException
      // try (96 -> 106): 107 java/lang/MatchException
      // try (98 -> 113): 113 java/lang/MatchException
      // try (118 -> 124): 125 java/lang/MatchException
      // try (120 -> 135): 136 java/lang/MatchException
      // try (129 -> 141): 142 java/lang/MatchException
      // try (140 -> 161): 162 java/lang/MatchException
      // try (166 -> 169): 169 java/lang/MatchException
      // try (179 -> 203): 204 java/lang/MatchException
      // try (181 -> 210): 210 java/lang/MatchException
      // try (215 -> 225): 226 java/lang/MatchException
      // try (217 -> 236): 237 java/lang/MatchException
      // try (230 -> 242): 243 java/lang/MatchException
      // try (241 -> 249): 249 java/lang/MatchException
      // try (268 -> 271): 271 java/lang/MatchException
   }

   private static native boolean O(Object[] var0);

   public static native boolean j(i9 var0, i9 var1);

   public static native int c(i9 var0, i9 var1);

   private static native lk w(Object[] var0);

   private static native boolean A(Object[] var0);

   private static native lk C(Object[] var0);

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(lk.class);
      _48de278ccca8532b541a8232ee7709bf();
   }

   private static native MatchException a(MatchException var0);

   private static native String a(byte[] var0);

   private static native int a(long var0, long var2);

   private static native void a();

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4], false, lk.class.getClassLoader());
            d[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static native Field a(Class var0, String var1, Class var2);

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

   private static native Field c(long var0, long var2);

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = e[var4];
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
            d[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1985534388357226L, 0L);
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
                  d[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(1985534388357226L, 0L);
         }
      }
   }

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native void _48de278ccca8532b541a8232ee7709bf();
}
