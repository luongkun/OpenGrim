package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.AbstractMap.SimpleImmutableEntry;
import org.jspecify.annotations.Nullable;

public class W0 {
   private static final long a = odd.Zj(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[55];
   private static final String[] c = new String[55];

   public static @Nullable mz r(mz param0, mz param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/W0.a J
      // 003: ldc2_w 62003407629995
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 31889693982039
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: ldc2_w 6621923927352538692
      // 014: lload 2
      // 015: invokedynamic æ (JJ)I bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: aload 1
      // 01b: aload 0
      // 01c: ldc2_w 6623486472720611157
      // 01f: lload 2
      // 020: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mz; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 025: astore 10
      // 027: istore 9
      // 029: aload 10
      // 02b: iload 9
      // 02d: ifeq 05a
      // 030: ldc2_w 6623225045043772871
      // 033: lload 2
      // 034: invokedynamic ê (Ljava/lang/Object;JJ)D bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: ldc2_w 1.0E-12
      // 03c: dcmpg
      // 03d: ifgt 059
      // 040: goto 04d
      // 043: ldc2_w 6623256833039111644
      // 046: lload 2
      // 047: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: athrow
      // 04d: aconst_null
      // 04e: areturn
      // 04f: ldc2_w 6623256833039111644
      // 052: lload 2
      // 053: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: athrow
      // 059: aload 0
      // 05a: aload 1
      // 05b: ldc 0.5
      // 05d: fstore 6
      // 05f: astore 7
      // 061: astore 8
      // 063: lload 4
      // 065: aload 8
      // 067: aload 7
      // 069: fload 6
      // 06b: bipush 4
      // 06c: anewarray 4
      // 06f: dup_x1
      // 070: swap
      // 071: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 074: bipush 3
      // 075: swap
      // 076: aastore
      // 077: dup_x1
      // 078: swap
      // 079: bipush 2
      // 07a: swap
      // 07b: aastore
      // 07c: dup_x1
      // 07d: swap
      // 07e: bipush 1
      // 07f: swap
      // 080: aastore
      // 081: dup_x2
      // 082: dup_x2
      // 083: pop
      // 084: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 087: bipush 0
      // 088: swap
      // 089: aastore
      // 08a: ldc2_w 6621702181596302031
      // 08d: lload 2
      // 08e: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: astore 11
      // 095: aload 0
      // 096: astore 12
      // 098: aload 0
      // 099: aload 10
      // 09b: ldc2_w -1000.0
      // 09e: ldc2_w 6622828899996054361
      // 0a1: lload 2
      // 0a2: invokedynamic ê (Ljava/lang/Object;DJJ)La/mz; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: ldc2_w 6623114549747778129
      // 0aa: lload 2
      // 0ab: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mz; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: astore 13
      // 0b2: aload 1
      // 0b3: aload 10
      // 0b5: ldc2_w 1000.0
      // 0b8: ldc2_w 6622828899996054361
      // 0bb: lload 2
      // 0bc: invokedynamic ê (Ljava/lang/Object;DJJ)La/mz; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: ldc2_w 6623114549747778129
      // 0c4: lload 2
      // 0c5: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mz; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: astore 14
      // 0cc: new java/util/ArrayList
      // 0cf: dup
      // 0d0: invokespecial java/util/ArrayList.<init> ()V
      // 0d3: astore 15
      // 0d5: aload 11
      // 0d7: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0dc: astore 16
      // 0de: aload 16
      // 0e0: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0e5: ifeq 137
      // 0e8: aload 16
      // 0ea: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0ef: checkcast a/W5
      // 0f2: astore 17
      // 0f4: iload 9
      // 0f6: ifeq 160
      // 0f9: aload 17
      // 0fb: aload 12
      // 0fd: goto 10a
      // 100: ldc2_w 6623256833039111644
      // 103: lload 2
      // 104: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: athrow
      // 10a: ldc2_w 6624423393521497886
      // 10d: lload 2
      // 10e: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: iload 9
      // 115: ifeq 131
      // 118: ifeq 132
      // 11b: aload 15
      // 11d: aload 17
      // 11f: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 124: goto 131
      // 127: ldc2_w 6623256833039111644
      // 12a: lload 2
      // 12b: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: athrow
      // 131: pop
      // 132: iload 9
      // 134: ifne 0de
      // 137: aload 15
      // 139: iload 9
      // 13b: ifeq 162
      // 13e: invokeinterface java/util/List.isEmpty ()Z 1
      // 143: ifeq 160
      // 146: goto 153
      // 149: ldc2_w 6623256833039111644
      // 14c: lload 2
      // 14d: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: athrow
      // 153: aload 12
      // 155: areturn
      // 156: ldc2_w 6623256833039111644
      // 159: lload 2
      // 15a: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: athrow
      // 160: aload 15
      // 162: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 167: astore 16
      // 169: aload 16
      // 16b: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 170: ifeq 1a4
      // 173: aload 16
      // 175: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 17a: checkcast a/W5
      // 17d: astore 17
      // 17f: aload 17
      // 181: aload 1
      // 182: iload 9
      // 184: ifeq 10a
      // 187: ldc2_w 6624423393521497886
      // 18a: lload 2
      // 18b: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: ifeq 19f
      // 193: aconst_null
      // 194: areturn
      // 195: ldc2_w 6623256833039111644
      // 198: lload 2
      // 199: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: athrow
      // 19f: iload 9
      // 1a1: ifne 169
      // 1a4: aconst_null
      // 1a5: astore 16
      // 1a7: ldc2_w Infinity
      // 1aa: dstore 17
      // 1ac: aload 15
      // 1ae: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 1b3: astore 19
      // 1b5: aload 19
      // 1b7: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1bc: ifeq 254
      // 1bf: aload 19
      // 1c1: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1c6: checkcast a/W5
      // 1c9: astore 20
      // 1cb: iload 9
      // 1cd: aload 20
      // 1cf: aload 14
      // 1d1: aload 13
      // 1d3: ldc2_w 6624685782801675716
      // 1d6: lload 2
      // 1d7: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/Optional; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dc: astore 21
      // 1de: ifeq 262
      // 1e1: aload 21
      // 1e3: iload 9
      // 1e5: ifeq 21a
      // 1e8: goto 1f5
      // 1eb: ldc2_w 6623256833039111644
      // 1ee: lload 2
      // 1ef: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: athrow
      // 1f5: invokevirtual java/util/Optional.isPresent ()Z
      // 1f8: ifeq 24f
      // 1fb: goto 208
      // 1fe: ldc2_w 6623256833039111644
      // 201: lload 2
      // 202: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 207: athrow
      // 208: aload 21
      // 20a: invokevirtual java/util/Optional.get ()Ljava/lang/Object;
      // 20d: goto 21a
      // 210: ldc2_w 6623256833039111644
      // 213: lload 2
      // 214: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 219: athrow
      // 21a: checkcast a/mz
      // 21d: astore 22
      // 21f: iload 9
      // 221: aload 22
      // 223: aload 1
      // 224: ldc2_w 6623388026485134040
      // 227: lload 2
      // 228: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22d: dstore 23
      // 22f: ifeq 24b
      // 232: dload 23
      // 234: dload 17
      // 236: dcmpg
      // 237: ifge 24f
      // 23a: goto 247
      // 23d: ldc2_w 6623256833039111644
      // 240: lload 2
      // 241: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 246: athrow
      // 247: aload 22
      // 249: astore 16
      // 24b: dload 23
      // 24d: dstore 17
      // 24f: iload 9
      // 251: ifne 1b5
      // 254: aload 16
      // 256: astore 12
      // 258: aload 11
      // 25a: aload 15
      // 25c: invokeinterface java/util/List.removeAll (Ljava/util/Collection;)Z 2
      // 261: pop
      // 262: goto 0cc
      // try (20 -> 29): 30 a/Pl
      // try (23 -> 36): 36 a/Pl
      // try (115 -> 119): 120 a/Pl
      // try (129 -> 133): 134 a/Pl
      // try (141 -> 146): 147 a/Pl
      // try (144 -> 153): 153 a/Pl
      // try (171 -> 177): 177 a/Pl
      // try (205 -> 209): 210 a/Pl
      // try (206 -> 216): 217 a/Pl
      // try (214 -> 223): 224 a/Pl
      // try (237 -> 242): 243 a/Pl
   }

   private static List M(Object[] param0) {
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
      // 004: checkcast java/lang/Float
      // 007: invokevirtual java/lang/Float.floatValue ()F
      // 00a: fstore 5
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 2
      // 016: dup
      // 017: bipush 1
      // 018: aaload
      // 019: checkcast a/mz
      // 01c: astore 4
      // 01e: dup
      // 01f: bipush 2
      // 020: aaload
      // 021: checkcast a/mz
      // 024: astore 1
      // 025: pop
      // 026: getstatic a/W0.a J
      // 029: lload 2
      // 02a: lxor
      // 02b: lstore 2
      // 02c: ldc2_w -7783729308827569188
      // 02f: lload 2
      // 030: invokedynamic Ë (JJ)La/mx; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: ldc2_w -7784543612000722894
      // 038: lload 2
      // 039: invokedynamic ê (Ljava/lang/Object;JJ)La/z1; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: ldc2_w -7786368974291888824
      // 041: lload 2
      // 042: invokedynamic Ë (JJ)La/ot; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: ldc2_w -7784926294796649926
      // 04a: lload 2
      // 04b: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AP; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: aload 4
      // 052: ldc2_w -7786438545915894860
      // 055: lload 2
      // 056: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)La/W5; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: astore 7
      // 05d: ldc2_w -7786690867098350288
      // 060: lload 2
      // 061: invokedynamic æ (JJ)I bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: ldc2_w -7783729308827569188
      // 069: lload 2
      // 06a: invokedynamic Ë (JJ)La/mx; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: ldc2_w -7784543612000722894
      // 072: lload 2
      // 073: invokedynamic ê (Ljava/lang/Object;JJ)La/z1; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: ldc2_w -7786368974291888824
      // 07b: lload 2
      // 07c: invokedynamic Ë (JJ)La/ot; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: ldc2_w -7784926294796649926
      // 084: lload 2
      // 085: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AP; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: aload 1
      // 08b: ldc2_w -7786438545915894860
      // 08e: lload 2
      // 08f: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)La/W5; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: astore 8
      // 096: aload 7
      // 098: aload 8
      // 09a: ldc2_w -7783430503215733726
      // 09d: lload 2
      // 09e: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)La/W5; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: astore 9
      // 0a5: aload 9
      // 0a7: ldc2_w -7783572694942542570
      // 0aa: lload 2
      // 0ab: invokedynamic û (Ljava/lang/Object;JJ)D bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: ldc2_w 0.3
      // 0b3: dsub
      // 0b4: ldc2_w 1.0E-7
      // 0b7: dsub
      // 0b8: aload 9
      // 0ba: ldc2_w -7783779113283269454
      // 0bd: lload 2
      // 0be: invokedynamic û (Ljava/lang/Object;JJ)D bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: fload 5
      // 0c5: f2d
      // 0c6: dsub
      // 0c7: ldc2_w 1.0E-7
      // 0ca: dsub
      // 0cb: aload 9
      // 0cd: ldc2_w -7784861020254975443
      // 0d0: lload 2
      // 0d1: invokedynamic û (Ljava/lang/Object;JJ)D bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: ldc2_w 0.3
      // 0d9: dsub
      // 0da: ldc2_w 1.0E-7
      // 0dd: dsub
      // 0de: ldc2_w -7783506154090946629
      // 0e1: lload 2
      // 0e2: invokedynamic æ (DDDJJ)La/wX; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: astore 10
      // 0e9: istore 6
      // 0eb: aload 9
      // 0ed: ldc2_w -7785454344384226541
      // 0f0: lload 2
      // 0f1: invokedynamic û (Ljava/lang/Object;JJ)D bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: ldc2_w 0.3
      // 0f9: dadd
      // 0fa: ldc2_w 1.0E-7
      // 0fd: dadd
      // 0fe: aload 9
      // 100: ldc2_w -7783779113283269454
      // 103: lload 2
      // 104: invokedynamic û (Ljava/lang/Object;JJ)D bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: ldc2_w 1.0E-7
      // 10c: dadd
      // 10d: aload 9
      // 10f: ldc2_w -7784786183517182245
      // 112: lload 2
      // 113: invokedynamic û (Ljava/lang/Object;JJ)D bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: ldc2_w 0.3
      // 11b: dadd
      // 11c: ldc2_w 1.0E-7
      // 11f: dadd
      // 120: ldc2_w -7783506154090946629
      // 123: lload 2
      // 124: invokedynamic æ (DDDJJ)La/wX; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: astore 11
      // 12b: aload 1
      // 12c: aload 4
      // 12e: ldc2_w -7785465810455281846
      // 131: lload 2
      // 132: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mz; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: astore 12
      // 139: aload 4
      // 13b: aload 12
      // 13d: ldc2_w -1000.0
      // 140: ldc2_w -7784997483784668346
      // 143: lload 2
      // 144: invokedynamic ê (Ljava/lang/Object;DJJ)La/mz; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: ldc2_w -7785274234230486450
      // 14c: lload 2
      // 14d: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mz; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: astore 13
      // 154: aload 1
      // 155: aload 12
      // 157: ldc2_w 1000.0
      // 15a: ldc2_w -7784997483784668346
      // 15d: lload 2
      // 15e: invokedynamic ê (Ljava/lang/Object;DJJ)La/mz; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: ldc2_w -7785274234230486450
      // 166: lload 2
      // 167: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mz; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: astore 14
      // 16e: new java/util/ArrayList
      // 171: dup
      // 172: invokespecial java/util/ArrayList.<init> ()V
      // 175: astore 15
      // 177: aload 10
      // 179: aload 11
      // 17b: ldc2_w -7784640695035004946
      // 17e: lload 2
      // 17f: invokedynamic æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Iterable; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 189: astore 16
      // 18b: aload 16
      // 18d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 192: ifeq 2cb
      // 195: aload 16
      // 197: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 19c: checkcast a/wX
      // 19f: astore 17
      // 1a1: ldc2_w -7783729308827569188
      // 1a4: lload 2
      // 1a5: invokedynamic Ë (JJ)La/mx; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: ldc2_w -7783399336333517669
      // 1ad: lload 2
      // 1ae: invokedynamic ê (Ljava/lang/Object;JJ)La/CE2; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: aload 17
      // 1b5: ldc2_w -7784730115266415416
      // 1b8: lload 2
      // 1b9: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)La/i9; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: ldc2_w -7783729308827569188
      // 1c1: lload 2
      // 1c2: invokedynamic Ë (JJ)La/mx; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: ldc2_w -7783399336333517669
      // 1ca: lload 2
      // 1cb: invokedynamic ê (Ljava/lang/Object;JJ)La/CE2; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: aload 17
      // 1d2: ldc2_w -7784523865168503353
      // 1d5: lload 2
      // 1d6: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)La/Kr; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: astore 18
      // 1dd: aload 18
      // 1df: ldc2_w -7786610884803214636
      // 1e2: lload 2
      // 1e3: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 1ed: astore 19
      // 1ef: aload 19
      // 1f1: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1f6: ifeq 2c0
      // 1f9: aload 19
      // 1fb: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 200: checkcast a/W5
      // 203: astore 20
      // 205: iload 6
      // 207: ifne 18b
      // 20a: new a/W5
      // 20d: dup
      // 20e: aload 20
      // 210: ldc2_w -7783572694942542570
      // 213: lload 2
      // 214: invokedynamic û (Ljava/lang/Object;JJ)D bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 219: ldc2_w 0.3
      // 21c: dsub
      // 21d: aload 20
      // 21f: ldc2_w -7783779113283269454
      // 222: lload 2
      // 223: invokedynamic û (Ljava/lang/Object;JJ)D bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 228: dconst_1
      // 229: dsub
      // 22a: aload 20
      // 22c: ldc2_w -7784861020254975443
      // 22f: lload 2
      // 230: invokedynamic û (Ljava/lang/Object;JJ)D bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 235: ldc2_w 0.3
      // 238: dsub
      // 239: aload 20
      // 23b: ldc2_w -7785454344384226541
      // 23e: lload 2
      // 23f: invokedynamic û (Ljava/lang/Object;JJ)D bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: ldc2_w 0.3
      // 247: dadd
      // 248: aload 20
      // 24a: ldc2_w -7785097353542040392
      // 24d: lload 2
      // 24e: invokedynamic û (Ljava/lang/Object;JJ)D bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 253: fload 5
      // 255: f2d
      // 256: dadd
      // 257: ldc2_w 0.05
      // 25a: dadd
      // 25b: aload 20
      // 25d: ldc2_w -7784786183517182245
      // 260: lload 2
      // 261: invokedynamic û (Ljava/lang/Object;JJ)D bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 266: ldc2_w 0.3
      // 269: dadd
      // 26a: invokespecial a/W5.<init> (DDDDDD)V
      // 26d: aload 17
      // 26f: ldc2_w -7786453062819881722
      // 272: lload 2
      // 273: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)La/W5; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 278: lconst_0
      // 279: lload 2
      // 27a: lcmp
      // 27b: ifgt 19c
      // 27e: astore 21
      // 280: aload 21
      // 282: aload 13
      // 284: aload 14
      // 286: ldc2_w -7785370536346427059
      // 289: lload 2
      // 28a: invokedynamic æ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28f: iload 6
      // 291: ifne 2ba
      // 294: ifeq 2bb
      // 297: goto 2a4
      // 29a: ldc2_w -7785130300900024893
      // 29d: lload 2
      // 29e: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a3: athrow
      // 2a4: aload 15
      // 2a6: aload 21
      // 2a8: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 2ad: goto 2ba
      // 2b0: ldc2_w -7785130300900024893
      // 2b3: lload 2
      // 2b4: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/W0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b9: athrow
      // 2ba: pop
      // 2bb: iload 6
      // 2bd: ifeq 1ef
      // 2c0: lconst_1
      // 2c1: lload 2
      // 2c2: lcmp
      // 2c3: ifge 18b
      // 2c6: iload 6
      // 2c8: ifeq 18b
      // 2cb: aload 15
      // 2cd: lload 2
      // 2ce: lconst_0
      // 2cf: lcmp
      // 2d0: ifle 19c
      // 2d3: areturn
      // try (258 -> 267): 268 a/Pl
      // try (266 -> 275): 276 a/Pl
   }

   static {
      a();
   }

   private static Pl a(Pl var0) {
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
         case 0 -> 45;
         case 1 -> 24;
         case 2 -> 52;
         case 3 -> 27;
         case 4 -> 23;
         case 5 -> 26;
         case 6 -> 19;
         case 7 -> 55;
         case 8 -> 3;
         case 9 -> 42;
         case 10 -> 59;
         case 11 -> 4;
         case 12 -> 2;
         case 13 -> 16;
         case 14 -> 60;
         case 15 -> 28;
         case 16 -> 49;
         case 17 -> 48;
         case 18 -> 47;
         case 19 -> 22;
         case 20 -> 31;
         case 21 -> 29;
         case 22 -> 25;
         case 23 -> 39;
         case 24 -> 58;
         case 25 -> 54;
         case 26 -> 43;
         case 27 -> 7;
         case 28 -> 50;
         case 29 -> 14;
         case 30 -> 9;
         case 31 -> 6;
         case 32 -> 21;
         case 33 -> 36;
         case 34 -> 32;
         case 35 -> 56;
         case 36 -> 51;
         case 37 -> 20;
         case 38 -> 40;
         case 39 -> 11;
         case 40 -> 57;
         case 41 -> 30;
         case 42 -> 37;
         case 43 -> 41;
         case 44 -> 44;
         case 45 -> 53;
         case 46 -> 0;
         case 47 -> 38;
         case 48 -> 10;
         case 49 -> 18;
         case 50 -> 35;
         case 51 -> 34;
         case 52 -> 5;
         case 53 -> 63;
         case 54 -> 62;
         case 55 -> 1;
         case 56 -> 8;
         case 57 -> 12;
         case 58 -> 46;
         case 59 -> 61;
         case 60 -> 15;
         case 61 -> 17;
         case 62 -> 13;
         default -> 33;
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
      b[0] = "8|VM";
      b[1] = "MEG\u000e\u0010\u001e8eL\u0001\u0001QYkG\n\u0005\u000b-";
      b[2] = "9s42Rr'{.}0n f";
      b[3] = "\u0006MU4";
      b[4] = int.class;
      c[4] = "java/lang/Integer";
      b[5] = "3l3}";
      b[6] = double.class;
      c[6] = "java/lang/Double";
      b[7] = "|u&^";
      b[8] = "oq7z\u001d8qy-5|=qy.uR!";
      b[9] = "98Fk";
      b[10] = boolean.class;
      c[10] = "java/lang/Boolean";
      b[11] = "P:>[";
      b[12] = "\u001fiH!";
      b[13] = "Wo\tV";
      b[14] = "~rd(X";
      b[15] = "(|7us";
      b[16] = "&\u001a%\u0013";
      b[17] = "I\u0014\u001b\u000e";
      b[18] = "\u001e49o";
      b[19] = "L\u0004\u0003X";
      b[20] = "3\".L~\u00108-?\u0003\u0019\b<19O<\u0019";
      b[21] = "`e-v";
      b[22] = " vS_";
      b[23] = "o\u0011@x[[d\u001eQ7:Uo\u0015Um";
      b[24] = "?(\u0005oox0~\u000b\u0015G\u001cl)\u0017$apip\by\u0002%)z\u0000up$<kC\u0015";
      b[25] = "}?\nF}\\$?Z\u001b\u0017_Ar\u0012Dk\\y5\u0016\u001fq";
      b[26] = "*w\r9h\u0017ny\fg\u00140\u00159\u0005#k\u0017e8Pnd";
      b[27] = "Rz,OH7\u0003/)\u00070Gh.'\u0000^u\u0019/;FB\f";
      b[28] = "Ia Z\u0011#\u0010ap\u0007{\nu,8X\u0007#Mk<\u0003\u001d";
      b[29] = "\bh\\!\u0019v^-\\baS9kG9\u001dk\u0001,Cb\u0007\u0010\u0005.^%\u001a(B*\u0005?a,@7B\"YkDlXYP/[/F?\u0006j[l>";
      b[30] = "\u0002.M+99[.\u001dvS\u0013>c](1(E:]xlB\u0002.M+99[.\u001dvS";
      b[31] = "\u0017QV\u0016\u001bA\u0016\u0004\u001b\u0019xS'RA\u0007H\f]]T\u0017\u00051";
      b[32] = "50O\u0012\u0014\u001b7,I\u0014rr\u000enMINM>lQOH+2,HR\t\u0013u(\u0013Hr";
      b[33] = ";OE7\\79SC1:m\u0000\u0011Gl\u0006a0\u0013[j\u0000\u0007;OE7\\79SC1:";
      b[34] = "j\u0000c\u0005\u0011\"3\u00003X{\u0004VM{\u0007\u0007\"n\n\u007f\\\u001d";
      b[35] = ",\u0005*q\\l~\u0006*\u007f?IEC>|]a>\u001a>,\u0000\u000b~\u001a(!Y;|\u0006.'?0 \u0018s{\u000f2<\u001eu\u001d\u0000a5\u0002%g\u0001d;\u0005O";
      b[36] = "\n\u0000BDh=\b\u001cDB\u000ep1^@\u001f2k\u0001\\\\\u00194\r\n\u0000BDh=\b\u001cDB\u000e";
      b[37] = "X1G\u000bOAZ-A\r)8chYWU\n[/]\fOq";
      b[38] = "1P-q\u0001k>\u0006#\u000b\u0005\u000fe\fnj\u0000b!\u0002b`l1<W3g\u0001u2[9\u000b";
      b[39] = "v\u007f$\u0000DO/\u007ft].uJ2<\u0002ROru8YH";
      b[40] = "f/\rCW\u001ad3\u000bE1u]v\u0013\u001fMQe1\u0017DW*f/\rCW\u001ad3\u000bE1";
      b[41] = "&iRGTy1cR\u000b+ALf\u0004D\u0012\"0tTSH\u001e'n\u000fWH&.=V\t+";
      b[42] = "\\m1\u001fQ\"\u0005maB;2` )\u001dG\"Xg-F]";
      b[43] = "lo\u0014\u0019:f5oDDPQP\"\f\u001b,fhe\b@6";
      b[44] = "ic-my@fv= D`\u00008|?<Bfn9?\u007f:l`zd-U9w24D";
      b[45] = "u)\tRg\u000f#l\t\u0011\u001f*D'THg\u0011\"q\u0011H$iu)\tRg\u000f#l\t\u0011\u001f\u0004(+\u0010Mm\u0004\u007f,[*";
      b[46] = "v\u0004[%T^wQ\u0016*7dF\u0004BgFQ!\u0013Hg\n.";
      b[47] = "@\"OJjM\u00155\u0007\u001a\u0003I,&\u0015\u001dzATqK\u0001;\"\u001dt\u0014\u000b{DK1\u0014H\u0003LO/\b\u00032OA \u0007s";
      b[48] = "gF\u000b.q#6\u0013\u000ef\t\u007f]\u0012\u0000aga,\u0013\u001c'{\u0018";
      b[49] = "!n2\f\tN\"`=\u0003y\u0014O4*\u001b\u0003\u001f=5?\n@\u007f";
      b[50] = "k\u001f{zV\f2\u001f+'<\rWU\u007f\u007f\u0000\u0011gWcy\u0006wl\u000b}$ZGn\u0017{\"<J3\u0001ce\\H5Pf\u0018";
      b[51] = "Q7IHz\u0006\b7\u0019\u0015\u0010\u0001mw\u0017Hh\u0005\u000b!RH+}Q7IHz\u0006\b7\u0019\u0015\u0010";
      b[52] = "u\u0002[u].|Q\u0002+>{\u001eZ^s\u0002p.XBu\u0004\u0016\"\u0010ZvTm{\u0010\n+>";
      b[53] = " \\\u0012cc\n2\f\u00059_*K\\\u000b(fJ7N[?<";
      b[54] = "2_^[V+k_\u000e\u0006<*\u000e\u0015Z^\u00006>\u0017FX\u0006P1DODV*0AAC<";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, W0.class.getClassLoader());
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
            var12 = b(1633020302773209L, 0L);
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
            var23 = b(1633020302773209L, 0L);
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
            var23 = b(1633020302773209L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 251 && var8 != 'B' && var8 != 203 && var8 != 253) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 234) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 230) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 251) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'B') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 203) {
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
         throw new RuntimeException("a/W0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
