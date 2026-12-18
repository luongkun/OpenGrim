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

public enum pK {
   private static final long a = odd.DR(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[32];
   private static final String[] c = new String[32];

   public static boolean U(pD param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/pK.a J
      // 003: ldc2_w 98653828170467
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 73111381376702
      // 00d: lxor
      // 00e: lstore 3
      // 00f: pop2
      // 010: ldc2_w -4104234684245662299
      // 013: lload 1
      // 014: invokedynamic ä (JJ)[Ljava/lang/String; bsm=a/pK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019: astore 5
      // 01b: aload 0
      // 01c: aload 5
      // 01e: ifnonnull 057
      // 021: ldc2_w -4104292136389773087
      // 024: lload 1
      // 025: invokedynamic R (Ljava/lang/Object;JJ)La/m; bsm=a/pK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: ldc2_w -4104582762959479345
      // 02d: lload 1
      // 02e: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/pK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: dconst_1
      // 034: dcmpg
      // 035: ifge 051
      // 038: goto 045
      // 03b: ldc2_w -4104788728399992489
      // 03e: lload 1
      // 03f: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/pK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: athrow
      // 045: bipush 1
      // 046: ireturn
      // 047: ldc2_w -4104788728399992489
      // 04a: lload 1
      // 04b: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/pK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: athrow
      // 051: aload 0
      // 052: dup
      // 053: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 056: pop
      // 057: astore 6
      // 059: bipush 0
      // 05a: istore 7
      // 05c: aload 6
      // 05e: aload 5
      // 060: ifnonnull 232
      // 063: iload 7
      // 065: invokedynamic typeSwitch (La/pD;I)I bsm=java/lang/runtime/SwitchBootstraps.typeSwitch (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ a/sz, a/MU, a/Bc, a/CPb, a/DT, a/RO, a/C3, a/ny ]
      // 06a: tableswitch 56 0 7 76 144 184 410 421 432 443 454
      // 098: ldc2_w -4104788728399992489
      // 09b: lload 1
      // 09c: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/pK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: athrow
      // 0a2: new java/lang/MatchException
      // 0a5: dup
      // 0a6: aconst_null
      // 0a7: aconst_null
      // 0a8: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 0ab: athrow
      // 0ac: ldc2_w -4104788728399992489
      // 0af: lload 1
      // 0b0: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/pK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: athrow
      // 0b6: aload 6
      // 0b8: checkcast a/sz
      // 0bb: astore 8
      // 0bd: aload 8
      // 0bf: ldc2_w -4104874210028906508
      // 0c2: lload 1
      // 0c3: invokedynamic R (Ljava/lang/Object;JJ)La/od; bsm=a/pK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: ldc2_w -4104970261323217173
      // 0cb: lload 1
      // 0cc: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/pK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: dconst_1
      // 0d2: dcmpg
      // 0d3: aload 5
      // 0d5: ifnonnull 0f7
      // 0d8: ifge 0f6
      // 0db: goto 0e8
      // 0de: ldc2_w -4104788728399992489
      // 0e1: lload 1
      // 0e2: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/pK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: athrow
      // 0e8: bipush 1
      // 0e9: goto 238
      // 0ec: ldc2_w -4104788728399992489
      // 0ef: lload 1
      // 0f0: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/pK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: athrow
      // 0f6: bipush 0
      // 0f7: goto 238
      // 0fa: aload 6
      // 0fc: checkcast a/MU
      // 0ff: astore 9
      // 101: aload 9
      // 103: lload 3
      // 104: bipush 2
      // 105: anewarray 117
      // 108: dup_x2
      // 109: dup_x2
      // 10a: pop
      // 10b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10e: bipush 1
      // 10f: swap
      // 110: aastore
      // 111: dup_x1
      // 112: swap
      // 113: bipush 0
      // 114: swap
      // 115: aastore
      // 116: ldc2_w -4104167644486985472
      // 119: lload 1
      // 11a: invokedynamic ä (Ljava/lang/Object;JJ)Z bsm=a/pK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: goto 238
      // 122: aload 6
      // 124: checkcast a/Bc
      // 127: astore 10
      // 129: aload 10
      // 12b: ldc2_w -4104687473525314840
      // 12e: lload 1
      // 12f: invokedynamic R (Ljava/lang/Object;JJ)La/od; bsm=a/pK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: ldc2_w -4104970261323217173
      // 137: lload 1
      // 138: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/pK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: dconst_1
      // 13e: dcmpg
      // 13f: aload 5
      // 141: ifnonnull 1fd
      // 144: iflt 1fc
      // 147: goto 154
      // 14a: ldc2_w -4104788728399992489
      // 14d: lload 1
      // 14e: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/pK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: athrow
      // 154: aload 10
      // 156: ldc2_w -4104109270538309558
      // 159: lload 1
      // 15a: invokedynamic R (Ljava/lang/Object;JJ)La/od; bsm=a/pK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: ldc2_w -4104970261323217173
      // 162: lload 1
      // 163: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/pK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: dconst_1
      // 169: dcmpg
      // 16a: aload 5
      // 16c: ifnonnull 1fd
      // 16f: goto 17c
      // 172: ldc2_w -4104788728399992489
      // 175: lload 1
      // 176: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/pK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: athrow
      // 17c: iflt 1fc
      // 17f: goto 18c
      // 182: ldc2_w -4104788728399992489
      // 185: lload 1
      // 186: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/pK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: athrow
      // 18c: aload 10
      // 18e: ldc2_w -4104951821320163003
      // 191: lload 1
      // 192: invokedynamic R (Ljava/lang/Object;JJ)La/od; bsm=a/pK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: ldc2_w -4104970261323217173
      // 19a: lload 1
      // 19b: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/pK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0: dconst_1
      // 1a1: dcmpg
      // 1a2: aload 5
      // 1a4: ifnonnull 1fd
      // 1a7: goto 1b4
      // 1aa: ldc2_w -4104788728399992489
      // 1ad: lload 1
      // 1ae: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/pK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: athrow
      // 1b4: iflt 1fc
      // 1b7: goto 1c4
      // 1ba: ldc2_w -4104788728399992489
      // 1bd: lload 1
      // 1be: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/pK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: athrow
      // 1c4: aload 10
      // 1c6: ldc2_w -4103908347233753950
      // 1c9: lload 1
      // 1ca: invokedynamic R (Ljava/lang/Object;JJ)La/od; bsm=a/pK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: ldc2_w -4104970261323217173
      // 1d2: lload 1
      // 1d3: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/pK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d8: dconst_1
      // 1d9: dcmpg
      // 1da: aload 5
      // 1dc: ifnonnull 201
      // 1df: goto 1ec
      // 1e2: ldc2_w -4104788728399992489
      // 1e5: lload 1
      // 1e6: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/pK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: athrow
      // 1ec: ifge 200
      // 1ef: goto 1fc
      // 1f2: ldc2_w -4104788728399992489
      // 1f5: lload 1
      // 1f6: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/pK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fb: athrow
      // 1fc: bipush 1
      // 1fd: goto 238
      // 200: bipush 0
      // 201: goto 238
      // 204: aload 6
      // 206: checkcast a/CPb
      // 209: astore 11
      // 20b: bipush 1
      // 20c: goto 238
      // 20f: aload 6
      // 211: checkcast a/DT
      // 214: astore 12
      // 216: bipush 1
      // 217: goto 238
      // 21a: aload 6
      // 21c: checkcast a/RO
      // 21f: astore 13
      // 221: bipush 1
      // 222: goto 238
      // 225: aload 6
      // 227: checkcast a/C3
      // 22a: astore 14
      // 22c: bipush 1
      // 22d: goto 238
      // 230: aload 6
      // 232: checkcast a/ny
      // 235: astore 15
      // 237: bipush 0
      // 238: ireturn
      // try (14 -> 26): 27 java/lang/MatchException
      // try (17 -> 33): 33 java/lang/MatchException
      // try (44 -> 50): 50 java/lang/MatchException
      // try (47 -> 60): 60 java/lang/MatchException
      // try (67 -> 79): 80 java/lang/MatchException
      // try (78 -> 86): 86 java/lang/MatchException
      // try (118 -> 130): 131 java/lang/MatchException
      // try (129 -> 146): 147 java/lang/MatchException
      // try (135 -> 152): 153 java/lang/MatchException
      // try (151 -> 168): 169 java/lang/MatchException
      // try (157 -> 174): 175 java/lang/MatchException
      // try (173 -> 190): 191 java/lang/MatchException
      // try (179 -> 196): 197 java/lang/MatchException
   }

   private static boolean a(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/pK.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: aload 0
      // 13: bipush 0
      // 14: aaload
      // 15: checkcast a/MU
      // 18: ldc2_w 4349040978268771655
      // 1b: lload 2
      // 1c: invokedynamic R (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/pK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: astore 5
      // 23: ldc2_w 4348759926448250614
      // 26: lload 2
      // 27: invokedynamic ä (JJ)[Ljava/lang/String; bsm=a/pK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: bipush 0
      // 2d: istore 6
      // 2f: astore 4
      // 31: iload 6
      // 33: aload 5
      // 35: invokeinterface java/util/List.size ()I 1
      // 3a: if_icmpge 94
      // 3d: aload 5
      // 3f: iload 6
      // 41: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 46: checkcast a/b5
      // 49: ldc2_w 4348402855839486320
      // 4c: lload 2
      // 4d: invokedynamic R (Ljava/lang/Object;JJ)La/od; bsm=a/pK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: ldc2_w 4349075482564394424
      // 55: lload 2
      // 56: invokedynamic R (Ljava/lang/Object;JJ)D bsm=a/pK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: dconst_1
      // 5c: dcmpg
      // 5d: aload 4
      // 5f: lload 2
      // 60: lconst_0
      // 61: lcmp
      // 62: iflt 6a
      // 65: ifnonnull 9b
      // 68: aload 4
      // 6a: ifnonnull 8b
      // 6d: goto 7a
      // 70: ldc2_w 4349331782100128260
      // 73: lload 2
      // 74: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/pK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: athrow
      // 7a: ifge 8c
      // 7d: goto 8a
      // 80: ldc2_w 4349331782100128260
      // 83: lload 2
      // 84: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/pK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: athrow
      // 8a: bipush 1
      // 8b: ireturn
      // 8c: iinc 6 1
      // 8f: aload 4
      // 91: ifnull 31
      // 94: lconst_0
      // 95: lload 2
      // 96: lcmp
      // 97: ifgt 3d
      // 9a: bipush 0
      // 9b: ireturn
      // try (30 -> 50): 51 java/lang/MatchException
      // try (48 -> 56): 57 java/lang/MatchException
   }

   static {
      long var0 = a ^ 137836551644836L;
      a();
   }

   private static MatchException a(MatchException var0) {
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
         case 0 -> 62;
         case 1 -> 2;
         case 2 -> 8;
         case 3 -> 53;
         case 4 -> 21;
         case 5 -> 24;
         case 6 -> 54;
         case 7 -> 45;
         case 8 -> 32;
         case 9 -> 5;
         case 10 -> 51;
         case 11 -> 50;
         case 12 -> 37;
         case 13 -> 40;
         case 14 -> 10;
         case 15 -> 23;
         case 16 -> 43;
         case 17 -> 63;
         case 18 -> 0;
         case 19 -> 59;
         case 20 -> 29;
         case 21 -> 20;
         case 22 -> 36;
         case 23 -> 12;
         case 24 -> 6;
         case 25 -> 22;
         case 26 -> 17;
         case 27 -> 16;
         case 28 -> 34;
         case 29 -> 15;
         case 30 -> 19;
         case 31 -> 47;
         case 32 -> 33;
         case 33 -> 60;
         case 34 -> 1;
         case 35 -> 25;
         case 36 -> 58;
         case 37 -> 18;
         case 38 -> 46;
         case 39 -> 35;
         case 40 -> 52;
         case 41 -> 57;
         case 42 -> 42;
         case 43 -> 3;
         case 44 -> 48;
         case 45 -> 30;
         case 46 -> 41;
         case 47 -> 38;
         case 48 -> 11;
         case 49 -> 61;
         case 50 -> 55;
         case 51 -> 31;
         case 52 -> 39;
         case 53 -> 26;
         case 54 -> 14;
         case 55 -> 27;
         case 56 -> 4;
         case 57 -> 49;
         case 58 -> 7;
         case 59 -> 13;
         case 60 -> 44;
         case 61 -> 28;
         case 62 -> 56;
         default -> 9;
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
      b[0] = ")3s\u001d";
      b[1] = "\u0013_\u0014";
      b[2] = "\u0003\u0014V\u0007F";
      b[3] = "k\u000b\u0010<N\u0018\u001e+\u001b3_Wc3\b4V\u001e\u000b";
      b[4] = "~w\u000eH";
      b[5] = "\u000e\u0012\u0007@H\u001e{2\fOYQ\u001a<\u0007D]\u000bn";
      b[6] = boolean.class;
      c[6] = "java/lang/Boolean";
      b[7] = "iv\u0016\u0018";
      b[8] = "|\u00022/";
      b[9] = double.class;
      c[9] = "java/lang/Double";
      b[10] = "WOB\u001c";
      b[11] = "\u0004\u0018lS\u0013(\u000f\u0017}\u001cp%\u001a\u001arwE'\u000b\tn[R*";
      b[12] = "^\u00151!";
      b[13] = "ZP2p";
      b[14] = "^fG\u000b70@n]DU,Gs";
      b[15] = "\u0017B\u000e?F\u0004bb\u00050WK\u0003l\u000e;S\u0011w";
      b[16] = "\u0015\u0002Al[<u";
      b[17] = "{\u000fk\u000e\f}p\u0000zAms{\u000b~\u001b";
      b[18] = "\u0006\u0003f|\u000f\u001cK\\vC\u000e\u001c]@d9\n\u0007WC\tzHZ\u0005Vs(F\u0018P8";
      b[19] = "\u0003X\u001d]UDJ\u000eZZ4M:\u0004G\u0003ES\u0007@@SU*";
      b[20] = "\"f\u001bEJ|j|\fD:e\u0018~\u0013\u0018Avin\f\u0016Q\f$kB\u001dE5aj\u0010Z:";
      b[21] = "\\DTU2P\u0010]TCVs\u001d%V_6Z\\Y\f\u0002(^a";
      b[22] = "\u0012W)WAe\\Q}\u001c9^S.*HYj\u001fRp\u0015Gn\"";
      b[23] = "BPQ\u0017Av\u000eIQ\u0001%U\u00191S\u001dE|BM\t@[x\u007f";
      b[24] = "\u001bL\u001bJcLA\u0011\u0005N^Qy(EA,HT\u0017\u0017G4]&";
      b[25] = "\u001f\b;n\n!S\u0011;xn\u0002Pi9d\u000e+\u001f\u0015c9\u0010/\"";
      b[26] = "\u001a0\u0012D\u001e4T9QH`+%gI\u0014\u0006tY=\u0014\n\u0002I";
      b[27] = "\u0010\u0002]r8EX\u0018JsH\\*LCa\"XJHC)w5\u0015\u000bJz%U\u0011\u000b\u0002/H";
      b[28] = "\u001d\u007fV0*5QfV&N\u0016~\u001eT:.?\u001db\u000eg0; ";
      b[29] = "0\t\u0018\u001dY-x\u0013\u000f\u001c)>\n\u0011\u0010@R'{\u0001\u000fNB]`\u0016\u001f\u0005\u0013;u\u0011\u001e\u0000)";
      b[30] = ".v\u0004Eii|xF\u0010\u0007SlH\u0006\u0017ukewT\u0011m~\u0017";
      b[31] = "\u007f$l\b,`pri\u0016A|\u0019Od\u001c;y.?:\u0003:kN";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, pK.class.getClassLoader());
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
            var12 = b(1212085321772748L, 0L);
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
            var23 = b(1212085321772748L, 0L);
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
            var23 = b(1212085321772748L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 209 && var8 != 195 && var8 != 'd' && var8 != 223) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'R') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 228) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 209) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 195) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'd') {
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
         throw new RuntimeException("a/pK" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
