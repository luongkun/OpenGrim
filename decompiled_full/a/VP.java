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
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class VP {
   private static final Map<String, IL> G;
   private static final long a = odd.kd(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final ConcurrentMap f;
   private static final Map g;
   private static final Object[] h = new Object[8];
   private static final String[] i = new String[8];

   public static @Nullable pI z(C0E param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/VP.a J
      // 003: ldc2_w 37949249644769
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 36201369059285
      // 00d: lxor
      // 00e: lstore 3
      // 00f: dup2
      // 010: ldc2_w 10699847885264
      // 013: lxor
      // 014: dup2
      // 015: bipush 48
      // 017: lushr
      // 018: l2i
      // 019: istore 5
      // 01b: dup2
      // 01c: bipush 16
      // 01e: lshl
      // 01f: bipush 32
      // 021: lushr
      // 022: l2i
      // 023: istore 6
      // 025: dup2
      // 026: bipush 48
      // 028: lshl
      // 029: bipush 48
      // 02b: lushr
      // 02c: l2i
      // 02d: istore 7
      // 02f: pop2
      // 030: dup2
      // 031: ldc2_w 79791091979236
      // 034: lxor
      // 035: lstore 8
      // 037: pop2
      // 038: ldc2_w 8031529627258803576
      // 03b: lload 1
      // 03c: invokedynamic K (JJ)I bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: istore 10
      // 043: aload 0
      // 044: iload 10
      // 046: ifne 066
      // 049: ifnonnull 065
      // 04c: goto 059
      // 04f: ldc2_w 8031427952535180958
      // 052: lload 1
      // 053: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: athrow
      // 059: aconst_null
      // 05a: areturn
      // 05b: ldc2_w 8031427952535180958
      // 05e: lload 1
      // 05f: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: athrow
      // 065: aload 0
      // 066: sipush 26296
      // 069: ldc2_w 4349355950148542051
      // 06c: lload 1
      // 06d: lxor
      // 06e: invokedynamic c (IJ)Ljava/lang/String; bsm=a/VP.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: bipush -1
      // 074: invokestatic a/kd.q (La/C0E;Ljava/lang/String;I)I
      // 077: istore 11
      // 079: iload 11
      // 07b: ifgt 080
      // 07e: aconst_null
      // 07f: areturn
      // 080: aload 0
      // 081: sipush 20769
      // 084: ldc2_w 78734466924177915
      // 087: lload 1
      // 088: lxor
      // 089: invokedynamic c (IJ)Ljava/lang/String; bsm=a/VP.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: invokevirtual a/C0E.k (Ljava/lang/String;)La/CJQ;
      // 091: iload 5
      // 093: i2c
      // 094: iload 6
      // 096: iload 7
      // 098: bipush 4
      // 099: anewarray 4
      // 09c: dup_x1
      // 09d: swap
      // 09e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a1: bipush 3
      // 0a2: swap
      // 0a3: aastore
      // 0a4: dup_x1
      // 0a5: swap
      // 0a6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a9: bipush 2
      // 0aa: swap
      // 0ab: aastore
      // 0ac: dup_x1
      // 0ad: swap
      // 0ae: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0b1: bipush 1
      // 0b2: swap
      // 0b3: aastore
      // 0b4: dup_x1
      // 0b5: swap
      // 0b6: bipush 0
      // 0b7: swap
      // 0b8: aastore
      // 0b9: invokestatic a/VP.A ([Ljava/lang/Object;)La/Ph;
      // 0bc: astore 12
      // 0be: aload 12
      // 0c0: bipush 0
      // 0c1: anewarray 4
      // 0c4: invokevirtual a/Ph.a ([Ljava/lang/Object;)Z
      // 0c7: ifeq 0cc
      // 0ca: aconst_null
      // 0cb: areturn
      // 0cc: new a/pI
      // 0cf: dup
      // 0d0: iload 11
      // 0d2: lload 3
      // 0d3: aload 12
      // 0d5: aload 0
      // 0d6: sipush 1182
      // 0d9: ldc2_w 173998320359554124
      // 0dc: lload 1
      // 0dd: lxor
      // 0de: invokedynamic c (IJ)Ljava/lang/String; bsm=a/VP.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: invokevirtual a/C0E.k (Ljava/lang/String;)La/CJQ;
      // 0e6: iload 5
      // 0e8: i2c
      // 0e9: iload 6
      // 0eb: iload 7
      // 0ed: bipush 4
      // 0ee: anewarray 4
      // 0f1: dup_x1
      // 0f2: swap
      // 0f3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f6: bipush 3
      // 0f7: swap
      // 0f8: aastore
      // 0f9: dup_x1
      // 0fa: swap
      // 0fb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0fe: bipush 2
      // 0ff: swap
      // 100: aastore
      // 101: dup_x1
      // 102: swap
      // 103: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 106: bipush 1
      // 107: swap
      // 108: aastore
      // 109: dup_x1
      // 10a: swap
      // 10b: bipush 0
      // 10c: swap
      // 10d: aastore
      // 10e: invokestatic a/VP.A ([Ljava/lang/Object;)La/Ph;
      // 111: aload 0
      // 112: sipush 6222
      // 115: ldc2_w 7589064208143098000
      // 118: lload 1
      // 119: lxor
      // 11a: invokedynamic c (IJ)Ljava/lang/String; bsm=a/VP.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: invokevirtual a/C0E.k (Ljava/lang/String;)La/CJQ;
      // 122: lload 8
      // 124: dup2_x1
      // 125: pop2
      // 126: bipush 2
      // 127: anewarray 4
      // 12a: dup_x1
      // 12b: swap
      // 12c: bipush 1
      // 12d: swap
      // 12e: aastore
      // 12f: dup_x2
      // 130: dup_x2
      // 131: pop
      // 132: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 135: bipush 0
      // 136: swap
      // 137: aastore
      // 138: invokestatic a/VP.O ([Ljava/lang/Object;)La/CJ7;
      // 13b: invokespecial a/pI.<init> (IJLa/Ph;La/Ph;La/CJ7;)V
      // 13e: areturn
      // 13f: astore 11
      // 141: aconst_null
      // 142: areturn
      // try (44 -> 52): 52 java/lang/RuntimeException
      // try (41 -> 45): 46 java/lang/RuntimeException
      // try (56 -> 68): 183 java/lang/RuntimeException
      // try (69 -> 113): 183 java/lang/RuntimeException
      // try (114 -> 182): 183 java/lang/RuntimeException
   }

   private static Ph A(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 3
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 4
      // 016: dup
      // 017: bipush 0
      // 018: aaload
      // 019: checkcast a/CJQ
      // 01c: astore 1
      // 01d: dup
      // 01e: bipush 1
      // 01f: aaload
      // 020: checkcast java/lang/Integer
      // 023: invokevirtual java/lang/Integer.intValue ()I
      // 026: istore 3
      // 027: pop
      // 028: iload 3
      // 029: i2l
      // 02a: bipush 48
      // 02c: lshl
      // 02d: iload 2
      // 02e: i2l
      // 02f: bipush 32
      // 031: lshl
      // 032: bipush 16
      // 034: lushr
      // 035: lor
      // 036: iload 4
      // 038: i2l
      // 039: bipush 48
      // 03b: lshl
      // 03c: bipush 48
      // 03e: lushr
      // 03f: lor
      // 040: getstatic a/VP.a J
      // 043: lxor
      // 044: lstore 5
      // 046: lload 5
      // 048: dup2
      // 049: ldc2_w 131039577764899
      // 04c: lxor
      // 04d: lstore 7
      // 04f: dup2
      // 050: ldc2_w 2721141676344
      // 053: lxor
      // 054: lstore 9
      // 056: dup2
      // 057: ldc2_w 126288882270070
      // 05a: lxor
      // 05b: lstore 11
      // 05d: pop2
      // 05e: ldc2_w -8561066537066748618
      // 061: lload 5
      // 063: invokedynamic K (JJ)I bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: new java/util/EnumMap
      // 06b: dup
      // 06c: ldc a/pw
      // 06e: invokespecial java/util/EnumMap.<init> (Ljava/lang/Class;)V
      // 071: astore 14
      // 073: istore 13
      // 075: aload 1
      // 076: iload 13
      // 078: ifeq 08d
      // 07b: ifnull 0a6
      // 07e: goto 08c
      // 081: ldc2_w -8561258478911524645
      // 084: lload 5
      // 086: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: athrow
      // 08c: aload 1
      // 08d: iload 13
      // 08f: ifeq 0bf
      // 092: invokevirtual a/CJQ.G ()Z
      // 095: ifne 0be
      // 098: goto 0a6
      // 09b: ldc2_w -8561258478911524645
      // 09e: lload 5
      // 0a0: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: athrow
      // 0a6: new a/Ph
      // 0a9: dup
      // 0aa: aload 14
      // 0ac: invokestatic java/util/Collections.unmodifiableMap (Ljava/util/Map;)Ljava/util/Map;
      // 0af: invokespecial a/Ph.<init> (Ljava/util/Map;)V
      // 0b2: areturn
      // 0b3: ldc2_w -8561258478911524645
      // 0b6: lload 5
      // 0b8: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: athrow
      // 0be: aload 1
      // 0bf: invokevirtual a/CJQ.n ()La/CJG;
      // 0c2: invokevirtual a/CJG.iterator ()Ljava/util/Iterator;
      // 0c5: astore 15
      // 0c7: aload 15
      // 0c9: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0ce: ifeq 24c
      // 0d1: aload 15
      // 0d3: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0d8: checkcast a/CJQ
      // 0db: astore 16
      // 0dd: iload 3
      // 0de: iflt 0e6
      // 0e1: iload 13
      // 0e3: ifeq 25c
      // 0e6: aload 16
      // 0e8: iload 13
      // 0ea: ifeq 128
      // 0ed: goto 0fb
      // 0f0: ldc2_w -8561258478911524645
      // 0f3: lload 5
      // 0f5: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: athrow
      // 0fb: invokevirtual a/CJQ.p ()Z
      // 0fe: ifne 126
      // 101: goto 10f
      // 104: ldc2_w -8561258478911524645
      // 107: lload 5
      // 109: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: athrow
      // 10f: iload 13
      // 111: iload 2
      // 112: ifle 0ce
      // 115: ifne 0c7
      // 118: goto 126
      // 11b: ldc2_w -8561258478911524645
      // 11e: lload 5
      // 120: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: athrow
      // 126: aload 16
      // 128: invokevirtual a/CJQ.e ()La/C0E;
      // 12b: astore 17
      // 12d: aload 17
      // 12f: sipush 28030
      // 132: ldc2_w 4107691126104536048
      // 135: lload 5
      // 137: lxor
      // 138: invokedynamic c (IJ)Ljava/lang/String; bsm=a/VP.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: invokestatic a/kd.X (La/C0E;Ljava/lang/String;)Ljava/lang/String;
      // 140: lload 11
      // 142: dup2_x1
      // 143: pop2
      // 144: bipush 2
      // 145: anewarray 4
      // 148: dup_x1
      // 149: swap
      // 14a: bipush 1
      // 14b: swap
      // 14c: aastore
      // 14d: dup_x2
      // 14e: dup_x2
      // 14f: pop
      // 150: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 153: bipush 0
      // 154: swap
      // 155: aastore
      // 156: invokestatic a/pw.U ([Ljava/lang/Object;)La/pw;
      // 159: astore 18
      // 15b: aload 17
      // 15d: sipush 13873
      // 160: ldc2_w 7470487997715540132
      // 163: lload 5
      // 165: lxor
      // 166: invokedynamic c (IJ)Ljava/lang/String; bsm=a/VP.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: invokestatic a/kd.X (La/C0E;Ljava/lang/String;)Ljava/lang/String;
      // 16e: lload 7
      // 170: dup2_x1
      // 171: pop2
      // 172: bipush 2
      // 173: anewarray 4
      // 176: dup_x1
      // 177: swap
      // 178: bipush 1
      // 179: swap
      // 17a: aastore
      // 17b: dup_x2
      // 17c: dup_x2
      // 17d: pop
      // 17e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 181: bipush 0
      // 182: swap
      // 183: aastore
      // 184: invokestatic a/mV.n ([Ljava/lang/Object;)La/mV;
      // 187: astore 19
      // 189: aload 18
      // 18b: ifnull 0c7
      // 18e: aload 19
      // 190: ifnonnull 1ab
      // 193: iload 13
      // 195: iload 4
      // 197: ifle 0ce
      // 19a: ifne 0c7
      // 19d: goto 1ab
      // 1a0: ldc2_w -8561258478911524645
      // 1a3: lload 5
      // 1a5: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: athrow
      // 1ab: aload 17
      // 1ad: sipush 7765
      // 1b0: ldc2_w 7113976902580945093
      // 1b3: lload 5
      // 1b5: lxor
      // 1b6: invokedynamic c (IJ)Ljava/lang/String; bsm=a/VP.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bb: invokevirtual a/C0E.k (Ljava/lang/String;)La/CJQ;
      // 1be: lload 9
      // 1c0: dup2_x1
      // 1c1: pop2
      // 1c2: bipush 2
      // 1c3: anewarray 4
      // 1c6: dup_x1
      // 1c7: swap
      // 1c8: bipush 1
      // 1c9: swap
      // 1ca: aastore
      // 1cb: dup_x2
      // 1cc: dup_x2
      // 1cd: pop
      // 1ce: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d1: bipush 0
      // 1d2: swap
      // 1d3: aastore
      // 1d4: invokestatic a/VP.H ([Ljava/lang/Object;)La/N0;
      // 1d7: astore 20
      // 1d9: iload 13
      // 1db: iload 3
      // 1dc: iflt 249
      // 1df: ifeq 247
      // 1e2: aload 20
      // 1e4: iload 3
      // 1e5: iflt 246
      // 1e8: ifnonnull 211
      // 1eb: goto 1f9
      // 1ee: ldc2_w -8561258478911524645
      // 1f1: lload 5
      // 1f3: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: athrow
      // 1f9: iload 13
      // 1fb: iload 4
      // 1fd: iflt 0ce
      // 200: ifne 0c7
      // 203: goto 211
      // 206: ldc2_w -8561258478911524645
      // 209: lload 5
      // 20b: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 210: athrow
      // 211: aload 14
      // 213: aload 18
      // 215: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/VP.lambda$readTracks$0 (La/pw;)Ljava/util/Map;, (La/pw;)Ljava/util/Map; ]
      // 21a: invokeinterface java/util/Map.computeIfAbsent (Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object; 3
      // 21f: checkcast java/util/Map
      // 222: aload 19
      // 224: new a/nL
      // 227: dup
      // 228: aload 20
      // 22a: aload 17
      // 22c: sipush 17504
      // 22f: ldc2_w 6797298571168520940
      // 232: lload 5
      // 234: lxor
      // 235: invokedynamic c (IJ)Ljava/lang/String; bsm=a/VP.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23a: bipush 0
      // 23b: invokestatic a/kd.q (La/C0E;Ljava/lang/String;I)I
      // 23e: invokespecial a/nL.<init> (La/N0;I)V
      // 241: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 246: pop
      // 247: iload 13
      // 249: ifne 0c7
      // 24c: aload 14
      // 24e: iload 2
      // 24f: iflt 0d8
      // 252: invokedynamic apply ()Ljava/util/function/BiFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, a/VP.lambda$readTracks$1 (La/pw;Ljava/util/Map;)Ljava/util/Map;, (La/pw;Ljava/util/Map;)Ljava/util/Map; ]
      // 257: invokeinterface java/util/Map.replaceAll (Ljava/util/function/BiFunction;)V 2
      // 25c: new a/Ph
      // 25f: dup
      // 260: aload 14
      // 262: invokestatic java/util/Collections.unmodifiableMap (Ljava/util/Map;)Ljava/util/Map;
      // 265: invokespecial a/Ph.<init> (Ljava/util/Map;)V
      // 268: areturn
      // try (69 -> 73): 74 java/lang/RuntimeException
      // try (79 -> 83): 84 java/lang/RuntimeException
      // try (81 -> 94): 94 java/lang/RuntimeException
      // try (111 -> 116): 117 java/lang/RuntimeException
      // try (113 -> 123): 124 java/lang/RuntimeException
      // try (121 -> 132): 133 java/lang/RuntimeException
      // try (194 -> 200): 201 java/lang/RuntimeException
      // try (231 -> 239): 240 java/lang/RuntimeException
      // try (235 -> 248): 249 java/lang/RuntimeException
   }

   private static @Nullable N0 H(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 1
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast a/CJQ
      // 011: astore 3
      // 012: pop
      // 013: getstatic a/VP.a J
      // 016: lload 1
      // 017: lxor
      // 018: lstore 1
      // 019: lload 1
      // 01a: dup2
      // 01b: ldc2_w 66918449314565
      // 01e: lxor
      // 01f: lstore 4
      // 021: pop2
      // 022: ldc2_w 6313450172777364379
      // 025: lload 1
      // 026: invokedynamic K (JJ)I bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: istore 6
      // 02d: aload 3
      // 02e: iload 6
      // 030: ifeq 044
      // 033: ifnull 04a
      // 036: goto 043
      // 039: ldc2_w 6313297813351411318
      // 03c: lload 1
      // 03d: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: athrow
      // 043: aload 3
      // 044: invokevirtual a/CJQ.G ()Z
      // 047: ifne 056
      // 04a: aconst_null
      // 04b: areturn
      // 04c: ldc2_w 6313297813351411318
      // 04f: lload 1
      // 050: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: athrow
      // 056: new java/util/ArrayList
      // 059: dup
      // 05a: invokespecial java/util/ArrayList.<init> ()V
      // 05d: astore 7
      // 05f: aload 3
      // 060: checkcast a/CJG
      // 063: invokevirtual a/CJG.iterator ()Ljava/util/Iterator;
      // 066: astore 8
      // 068: aload 8
      // 06a: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 06f: ifeq 202
      // 072: aload 8
      // 074: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 079: checkcast a/CJQ
      // 07c: astore 9
      // 07e: iload 6
      // 080: ifeq 232
      // 083: aload 9
      // 085: iload 6
      // 087: ifeq 0c4
      // 08a: goto 097
      // 08d: ldc2_w 6313297813351411318
      // 090: lload 1
      // 091: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: athrow
      // 097: invokevirtual a/CJQ.G ()Z
      // 09a: ifne 0c2
      // 09d: goto 0aa
      // 0a0: ldc2_w 6313297813351411318
      // 0a3: lload 1
      // 0a4: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: athrow
      // 0aa: iload 6
      // 0ac: lconst_1
      // 0ad: lload 1
      // 0ae: lcmp
      // 0af: ifge 06f
      // 0b2: ifne 068
      // 0b5: goto 0c2
      // 0b8: ldc2_w 6313297813351411318
      // 0bb: lload 1
      // 0bc: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: athrow
      // 0c2: aload 9
      // 0c4: invokevirtual a/CJQ.n ()La/CJG;
      // 0c7: astore 10
      // 0c9: aload 10
      // 0cb: invokevirtual a/CJG.G ()I
      // 0ce: lload 1
      // 0cf: ldc2_w -4363302386715983059
      // 0d2: lcmp
      // 0d3: iflt 0dc
      // 0d6: bipush 3
      // 0d7: if_icmpge 0f2
      // 0da: iload 6
      // 0dc: lload 1
      // 0dd: lconst_0
      // 0de: lcmp
      // 0df: ifle 06f
      // 0e2: ifne 068
      // 0e5: goto 0f2
      // 0e8: ldc2_w 6313297813351411318
      // 0eb: lload 1
      // 0ec: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: athrow
      // 0f2: new a/MA
      // 0f5: dup
      // 0f6: aload 10
      // 0f8: bipush 0
      // 0f9: invokevirtual a/CJG.F (I)La/CJQ;
      // 0fc: invokevirtual a/CJQ.Q ()I
      // 0ff: aload 10
      // 101: bipush 1
      // 102: invokevirtual a/CJG.F (I)La/CJQ;
      // 105: invokevirtual a/CJQ.C ()F
      // 108: f2d
      // 109: getstatic a/VP.G Ljava/util/Map;
      // 10c: aload 10
      // 10e: bipush 2
      // 10f: invokevirtual a/CJG.F (I)La/CJQ;
      // 112: invokevirtual a/CJQ.s ()Ljava/lang/String;
      // 115: getstatic a/Lx.h La/IL;
      // 118: invokeinterface java/util/Map.getOrDefault (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 11d: checkcast a/IL
      // 120: invokespecial a/MA.<init> (IDLa/IL;)V
      // 123: astore 11
      // 125: lconst_1
      // 126: lload 1
      // 127: lcmp
      // 128: ifgt 19e
      // 12b: iload 6
      // 12d: ifeq 19e
      // 130: aload 7
      // 132: lload 1
      // 133: lconst_1
      // 134: lcmp
      // 135: ifle 189
      // 138: invokeinterface java/util/List.isEmpty ()Z 1
      // 13d: ifne 187
      // 140: goto 14d
      // 143: ldc2_w 6313297813351411318
      // 146: lload 1
      // 147: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: athrow
      // 14d: aload 7
      // 14f: invokeinterface java/util/List.getLast ()Ljava/lang/Object; 1
      // 154: checkcast a/MA
      // 157: invokevirtual a/MA.OY ()I
      // 15a: lload 1
      // 15b: lconst_1
      // 15c: lcmp
      // 15d: iflt 1d5
      // 160: iload 6
      // 162: ifeq 1d5
      // 165: goto 172
      // 168: ldc2_w 6313297813351411318
      // 16b: lload 1
      // 16c: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: athrow
      // 172: aload 11
      // 174: invokevirtual a/MA.OY ()I
      // 177: if_icmpge 1a9
      // 17a: goto 187
      // 17d: ldc2_w 6313297813351411318
      // 180: lload 1
      // 181: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: athrow
      // 187: aload 7
      // 189: aload 11
      // 18b: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 190: pop
      // 191: goto 19e
      // 194: ldc2_w 6313297813351411318
      // 197: lload 1
      // 198: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: athrow
      // 19e: iload 6
      // 1a0: lconst_0
      // 1a1: lload 1
      // 1a2: lcmp
      // 1a3: ifgt 1ff
      // 1a6: ifne 1fd
      // 1a9: aload 7
      // 1ab: iload 6
      // 1ad: ifeq 1fc
      // 1b0: goto 1bd
      // 1b3: ldc2_w 6313297813351411318
      // 1b6: lload 1
      // 1b7: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: athrow
      // 1bd: invokeinterface java/util/List.getLast ()Ljava/lang/Object; 1
      // 1c2: checkcast a/MA
      // 1c5: invokevirtual a/MA.OY ()I
      // 1c8: goto 1d5
      // 1cb: ldc2_w 6313297813351411318
      // 1ce: lload 1
      // 1cf: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: athrow
      // 1d5: aload 11
      // 1d7: invokevirtual a/MA.OY ()I
      // 1da: if_icmpne 1fd
      // 1dd: aload 7
      // 1df: aload 7
      // 1e1: invokeinterface java/util/List.size ()I 1
      // 1e6: bipush 1
      // 1e7: isub
      // 1e8: aload 11
      // 1ea: invokeinterface java/util/List.set (ILjava/lang/Object;)Ljava/lang/Object; 3
      // 1ef: goto 1fc
      // 1f2: ldc2_w 6313297813351411318
      // 1f5: lload 1
      // 1f6: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fb: athrow
      // 1fc: pop
      // 1fd: iload 6
      // 1ff: ifne 068
      // 202: lload 1
      // 203: lconst_1
      // 204: lcmp
      // 205: ifle 232
      // 208: aload 7
      // 20a: iload 6
      // 20c: ifeq 234
      // 20f: invokeinterface java/util/List.isEmpty ()Z 1
      // 214: ifeq 232
      // 217: goto 224
      // 21a: ldc2_w 6313297813351411318
      // 21d: lload 1
      // 21e: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: athrow
      // 224: aconst_null
      // 225: goto 24b
      // 228: ldc2_w 6313297813351411318
      // 22b: lload 1
      // 22c: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 231: athrow
      // 232: aload 7
      // 234: lload 4
      // 236: bipush 2
      // 237: anewarray 4
      // 23a: dup_x2
      // 23b: dup_x2
      // 23c: pop
      // 23d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 240: bipush 1
      // 241: swap
      // 242: aastore
      // 243: dup_x1
      // 244: swap
      // 245: bipush 0
      // 246: swap
      // 247: aastore
      // 248: invokestatic a/VP.v ([Ljava/lang/Object;)La/N0;
      // 24b: areturn
      // try (27 -> 31): 32 java/lang/RuntimeException
      // try (37 -> 41): 41 java/lang/RuntimeException
      // try (60 -> 65): 66 java/lang/RuntimeException
      // try (62 -> 72): 73 java/lang/RuntimeException
      // try (70 -> 83): 84 java/lang/RuntimeException
      // try (91 -> 105): 106 java/lang/RuntimeException
      // try (135 -> 144): 145 java/lang/RuntimeException
      // try (137 -> 159): 160 java/lang/RuntimeException
      // try (149 -> 167): 168 java/lang/RuntimeException
      // try (164 -> 176): 177 java/lang/RuntimeException
      // try (181 -> 190): 191 java/lang/RuntimeException
      // try (187 -> 198): 199 java/lang/RuntimeException
      // try (203 -> 213): 214 java/lang/RuntimeException
      // try (221 -> 230): 231 java/lang/RuntimeException
      // try (228 -> 237): 237 java/lang/RuntimeException
   }

   private static N0 v(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 1
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast java/util/List
      // 011: astore 3
      // 012: pop
      // 013: getstatic a/VP.a J
      // 016: lload 1
      // 017: lxor
      // 018: lstore 1
      // 019: ldc2_w 3102301675347251456
      // 01c: lload 1
      // 01d: invokedynamic K (JJ)I bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: aload 3
      // 023: invokeinterface java/util/List.getFirst ()Ljava/lang/Object; 1
      // 028: checkcast a/MA
      // 02b: astore 5
      // 02d: istore 4
      // 02f: bipush 1
      // 030: newarray 7
      // 032: dup
      // 033: bipush 0
      // 034: aload 5
      // 036: invokevirtual a/MA.tm ()D
      // 039: dastore
      // 03a: invokestatic a/N0.l ([D)La/mA;
      // 03d: astore 6
      // 03f: aload 5
      // 041: invokevirtual a/MA.OY ()I
      // 044: dup
      // 045: istore 9
      // 047: iload 4
      // 049: ifne 096
      // 04c: ifgt 079
      // 04f: goto 05c
      // 052: ldc2_w 3102261478810833638
      // 055: lload 1
      // 056: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: athrow
      // 05c: iload 9
      // 05e: sipush 23971
      // 061: ldc2_w 2476364903976144843
      // 064: lload 1
      // 065: lxor
      // 066: invokedynamic a (IJ)I bsm=a/VP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: ixor
      // 06c: istore 10
      // 06e: iload 4
      // 070: lconst_1
      // 071: lload 1
      // 072: lcmp
      // 073: ifge 1b8
      // 076: ifeq 1a5
      // 079: iload 9
      // 07b: sipush 29602
      // 07e: ldc2_w 6556387383141573063
      // 081: lload 1
      // 082: lxor
      // 083: invokedynamic a (IJ)I bsm=a/VP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: ixor
      // 089: goto 096
      // 08c: ldc2_w 3102261478810833638
      // 08f: lload 1
      // 090: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: istore 10
      // 098: iload 4
      // 09a: lload 1
      // 09b: lconst_0
      // 09c: lcmp
      // 09d: iflt 1b8
      // 0a0: ifeq 1a5
      // 0a3: aload 3
      // 0a4: invokeinterface java/util/List.size ()I 1
      // 0a9: bipush 1
      // 0aa: swap
      // 0ab: iload 4
      // 0ad: ifne 10a
      // 0b0: ldc2_w -680704659312324556
      // 0b3: lload 1
      // 0b4: lcmp
      // 0b5: ifgt 1b7
      // 0b8: goto 0c5
      // 0bb: ldc2_w 3102261478810833638
      // 0be: lload 1
      // 0bf: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: athrow
      // 0c5: dup_x1
      // 0c6: istore 9
      // 0c8: lload 1
      // 0c9: lconst_0
      // 0ca: lcmp
      // 0cb: ifle 0fd
      // 0ce: if_icmpne 0ee
      // 0d1: iload 9
      // 0d3: sipush 5298
      // 0d6: ldc2_w 6071439124366903006
      // 0d9: lconst_0
      // 0da: lload 1
      // 0db: lcmp
      // 0dc: ifgt 1b2
      // 0df: lload 1
      // 0e0: lxor
      // 0e1: invokedynamic a (IJ)I bsm=a/VP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: ixor
      // 0e7: istore 10
      // 0e9: iload 4
      // 0eb: ifeq 1a5
      // 0ee: iload 9
      // 0f0: sipush 14763
      // 0f3: ldc2_w 4640402566899100613
      // 0f6: lload 1
      // 0f7: lxor
      // 0f8: invokedynamic a (IJ)I bsm=a/VP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: goto 10a
      // 100: ldc2_w 3102261478810833638
      // 103: lload 1
      // 104: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: athrow
      // 10a: ixor
      // 10b: lload 1
      // 10c: lconst_1
      // 10d: lcmp
      // 10e: ifle 1b8
      // 111: istore 10
      // 113: iload 4
      // 115: ifeq 1a5
      // 118: aload 6
      // 11a: aload 5
      // 11c: invokevirtual a/MA.OY ()I
      // 11f: bipush 1
      // 120: invokestatic java/lang/Math.max (II)I
      // 123: i2l
      // 124: bipush 1
      // 125: newarray 7
      // 127: dup
      // 128: bipush 0
      // 129: aload 5
      // 12b: invokevirtual a/MA.tm ()D
      // 12e: dastore
      // 12f: invokevirtual a/mA.v (J[D)La/mA;
      // 132: pop
      // 133: bipush 1
      // 134: istore 7
      // 136: iload 7
      // 138: aload 3
      // 139: invokeinterface java/util/List.size ()I 1
      // 13e: if_icmpge 19f
      // 141: aload 3
      // 142: iload 7
      // 144: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 149: checkcast a/MA
      // 14c: astore 8
      // 14e: lload 1
      // 14f: ldc2_w -2860266209899353500
      // 152: lcmp
      // 153: ifle 182
      // 156: aload 6
      // 158: iload 4
      // 15a: ifne 1a1
      // 15d: aload 8
      // 15f: invokevirtual a/MA.OY ()I
      // 162: i2l
      // 163: aload 3
      // 164: iload 7
      // 166: bipush 1
      // 167: isub
      // 168: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 16d: checkcast a/MA
      // 170: invokevirtual a/MA.ag ()La/IL;
      // 173: bipush 1
      // 174: newarray 7
      // 176: dup
      // 177: bipush 0
      // 178: aload 8
      // 17a: invokevirtual a/MA.tm ()D
      // 17d: dastore
      // 17e: invokevirtual a/mA.u (JLa/IL;[D)La/mA;
      // 181: pop
      // 182: iload 4
      // 184: iinc 7 1
      // 187: ifeq 136
      // 18a: lload 1
      // 18b: ldc2_w 7335082967338367590
      // 18e: lcmp
      // 18f: ifgt 156
      // 192: goto 19f
      // 195: ldc2_w 3102261478810833638
      // 198: lload 1
      // 199: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: athrow
      // 19f: aload 6
      // 1a1: invokevirtual a/mA.k ()La/N0;
      // 1a4: areturn
      // 1a5: iload 10
      // 1a7: iload 9
      // 1a9: ixor
      // 1aa: sipush 5298
      // 1ad: ldc2_w 6071439124366903006
      // 1b0: lload 1
      // 1b1: lxor
      // 1b2: invokedynamic a (IJ)I bsm=a/VP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: ixor
      // 1b8: tableswitch 32 0 3 -160 -277 -160 -133
      // 1d8: aconst_null
      // 1d9: athrow
      // try (38 -> 41): 42 java/lang/RuntimeException
      // try (54 -> 67): 68 java/lang/RuntimeException
      // try (73 -> 85): 90 java/lang/RuntimeException
      // try (113 -> 121): 122 java/lang/RuntimeException
      // try (164 -> 189): 194 java/lang/RuntimeException
   }

   private static CJ7 O(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast a/CJQ
      // 007: astore 3
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 1
      // 012: pop
      // 013: getstatic a/VP.a J
      // 016: lload 1
      // 017: lxor
      // 018: lstore 1
      // 019: lload 1
      // 01a: dup2
      // 01b: ldc2_w 59393096517143
      // 01e: lxor
      // 01f: lstore 4
      // 021: dup2
      // 022: ldc2_w 57111872998722
      // 025: lxor
      // 026: lstore 6
      // 028: pop2
      // 029: ldc2_w -358905470331338487
      // 02c: lload 1
      // 02d: invokedynamic K (JJ)I bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: new java/util/EnumMap
      // 035: dup
      // 036: ldc a/pw
      // 038: invokespecial java/util/EnumMap.<init> (Ljava/lang/Class;)V
      // 03b: astore 9
      // 03d: istore 8
      // 03f: aload 3
      // 040: iload 8
      // 042: ifne 056
      // 045: ifnull 06e
      // 048: goto 055
      // 04b: ldc2_w -359146748771499281
      // 04e: lload 1
      // 04f: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: athrow
      // 055: aload 3
      // 056: iload 8
      // 058: ifne 086
      // 05b: invokevirtual a/CJQ.G ()Z
      // 05e: ifne 085
      // 061: goto 06e
      // 064: ldc2_w -359146748771499281
      // 067: lload 1
      // 068: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: athrow
      // 06e: new a/CJ7
      // 071: dup
      // 072: aload 9
      // 074: invokestatic java/util/Collections.unmodifiableMap (Ljava/util/Map;)Ljava/util/Map;
      // 077: invokespecial a/CJ7.<init> (Ljava/util/Map;)V
      // 07a: areturn
      // 07b: ldc2_w -359146748771499281
      // 07e: lload 1
      // 07f: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: athrow
      // 085: aload 3
      // 086: invokevirtual a/CJQ.n ()La/CJG;
      // 089: invokevirtual a/CJG.iterator ()Ljava/util/Iterator;
      // 08c: astore 10
      // 08e: aload 10
      // 090: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 095: ifeq 1b6
      // 098: aload 10
      // 09a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 09f: checkcast a/CJQ
      // 0a2: astore 11
      // 0a4: lconst_1
      // 0a5: lload 1
      // 0a6: lcmp
      // 0a7: ifge 0af
      // 0aa: iload 8
      // 0ac: ifne 1c8
      // 0af: aload 11
      // 0b1: iload 8
      // 0b3: ifne 0f0
      // 0b6: goto 0c3
      // 0b9: ldc2_w -359146748771499281
      // 0bc: lload 1
      // 0bd: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: athrow
      // 0c3: invokevirtual a/CJQ.p ()Z
      // 0c6: ifne 0ee
      // 0c9: goto 0d6
      // 0cc: ldc2_w -359146748771499281
      // 0cf: lload 1
      // 0d0: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: athrow
      // 0d6: iload 8
      // 0d8: lconst_1
      // 0d9: lload 1
      // 0da: lcmp
      // 0db: ifge 095
      // 0de: ifeq 08e
      // 0e1: goto 0ee
      // 0e4: ldc2_w -359146748771499281
      // 0e7: lload 1
      // 0e8: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: athrow
      // 0ee: aload 11
      // 0f0: invokevirtual a/CJQ.e ()La/C0E;
      // 0f3: astore 12
      // 0f5: aload 12
      // 0f7: sipush 28030
      // 0fa: ldc2_w 4107619836273377732
      // 0fd: lload 1
      // 0fe: lxor
      // 0ff: invokedynamic c (IJ)Ljava/lang/String; bsm=a/VP.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: invokestatic a/kd.X (La/C0E;Ljava/lang/String;)Ljava/lang/String;
      // 107: lload 6
      // 109: dup2_x1
      // 10a: pop2
      // 10b: bipush 2
      // 10c: anewarray 4
      // 10f: dup_x1
      // 110: swap
      // 111: bipush 1
      // 112: swap
      // 113: aastore
      // 114: dup_x2
      // 115: dup_x2
      // 116: pop
      // 117: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11a: bipush 0
      // 11b: swap
      // 11c: aastore
      // 11d: invokestatic a/pw.U ([Ljava/lang/Object;)La/pw;
      // 120: astore 13
      // 122: aload 12
      // 124: sipush 13873
      // 127: ldc2_w 7470557445106375312
      // 12a: lload 1
      // 12b: lxor
      // 12c: invokedynamic c (IJ)Ljava/lang/String; bsm=a/VP.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: invokestatic a/kd.X (La/C0E;Ljava/lang/String;)Ljava/lang/String;
      // 134: lload 4
      // 136: dup2_x1
      // 137: pop2
      // 138: bipush 2
      // 139: anewarray 4
      // 13c: dup_x1
      // 13d: swap
      // 13e: bipush 1
      // 13f: swap
      // 140: aastore
      // 141: dup_x2
      // 142: dup_x2
      // 143: pop
      // 144: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 147: bipush 0
      // 148: swap
      // 149: aastore
      // 14a: invokestatic a/mV.n ([Ljava/lang/Object;)La/mV;
      // 14d: astore 14
      // 14f: aload 12
      // 151: sipush 31133
      // 154: ldc2_w 7666591899771295028
      // 157: lload 1
      // 158: lxor
      // 159: invokedynamic c (IJ)Ljava/lang/String; bsm=a/VP.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: invokestatic a/kd.L (La/C0E;Ljava/lang/String;)F
      // 161: fstore 15
      // 163: aload 13
      // 165: ifnull 08e
      // 168: aload 14
      // 16a: ifnull 08e
      // 16d: fload 15
      // 16f: invokestatic java/lang/Float.isNaN (F)Z
      // 172: lconst_0
      // 173: lload 1
      // 174: lcmp
      // 175: ifgt 1b3
      // 178: ifeq 193
      // 17b: iload 8
      // 17d: lload 1
      // 17e: lconst_0
      // 17f: lcmp
      // 180: iflt 095
      // 183: ifeq 08e
      // 186: goto 193
      // 189: ldc2_w -359146748771499281
      // 18c: lload 1
      // 18d: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/VP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: athrow
      // 193: aload 9
      // 195: aload 13
      // 197: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/VP.lambda$readPreview$0 (La/pw;)Ljava/util/Map;, (La/pw;)Ljava/util/Map; ]
      // 19c: invokeinterface java/util/Map.computeIfAbsent (Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object; 3
      // 1a1: checkcast java/util/Map
      // 1a4: aload 14
      // 1a6: fload 15
      // 1a8: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1ab: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 1b0: pop
      // 1b1: iload 8
      // 1b3: ifeq 08e
      // 1b6: lconst_0
      // 1b7: lload 1
      // 1b8: lcmp
      // 1b9: ifgt 1c8
      // 1bc: aload 9
      // 1be: invokedynamic apply ()Ljava/util/function/BiFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, a/VP.lambda$readPreview$1 (La/pw;Ljava/util/Map;)Ljava/util/Map;, (La/pw;Ljava/util/Map;)Ljava/util/Map; ]
      // 1c3: invokeinterface java/util/Map.replaceAll (Ljava/util/function/BiFunction;)V 2
      // 1c8: new a/CJ7
      // 1cb: dup
      // 1cc: aload 9
      // 1ce: invokestatic java/util/Collections.unmodifiableMap (Ljava/util/Map;)Ljava/util/Map;
      // 1d1: invokespecial a/CJ7.<init> (Ljava/util/Map;)V
      // 1d4: areturn
      // try (36 -> 40): 41 java/lang/RuntimeException
      // try (46 -> 50): 51 java/lang/RuntimeException
      // try (48 -> 61): 61 java/lang/RuntimeException
      // try (80 -> 85): 86 java/lang/RuntimeException
      // try (82 -> 92): 93 java/lang/RuntimeException
      // try (90 -> 103): 104 java/lang/RuntimeException
      // try (175 -> 188): 189 java/lang/RuntimeException
   }

   static {
      long var20 = a ^ 128724377172666L;
      a();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[19];
      int var16 = 0;
      String var15 = "\u008b$ö\u0087x·FÝÇÄTíh¤äÆ¨\u0090'`\u0011Ûý#Ë¹}\u009cT^ëß\u0010ï\r)\u0012Ä\u0093¬¡\fk|Ùe\u0088\u0002\u008f\u0018\u0081Í&«¶\u0017Æ3i\u00066Ã8rp´\u0089\u0001b6ÉÍ\u001a\u0001\u0010è\u0096ìóÊÌnõ[1î\u0090\u008d\u0000#\u008f(\u0095\u008b\rîQrµEÛaÏ\u0098öÒ\u0089\u0094\u0000ú£\t\u009b\u0016\u000bñ\u009f`\u0002\u008aN\u008cjtyä\u001c\b\u0019a¥; 2ãÑN\u001fm¬CäìJ[]\u0085\u0014Leü\u0001Ë_e|¿VÚ\u0013\u001a.Ï\u007fb(ù2°õÙ)Ü«¡x<I_ý\u0019\u0003\u001bwXÊ\u0080¿A\u0016ÿ\u001c\u0091kÍ-z£\u001d\u0001»+\u0001§J\u0005\u0010\u00833\u0094O\nxv\u0080\u0005ý\u008f¼\u0017í\u0004\u0017\u0010\u0014\u0003àõ}f\u0089ôW®½Pi¯çq\u0010sJ%v¹\u0089Ù´Vs[YµJ,¤\u0018.9l\u000b¢p\u009bl/L÷\u009c`\u0015\u001fî\u0014lJO¸M ä\u0010²\u0096%5\u0019\u0091\u0007\u008fNBÿ\u0093qcÑ\u001e\u0010&LâÕ\u0092£\u0014ÉP¤\u001b.ÎÕx8\u0018jþY)+±À%ð\u000eÅ¼b\u001e±·\u001c\u0097¯8¤<¹H Ù\u0085\u00867\u009aýÖ\u0012\u0081Éwp\u0004ådÕ\u000bÝ3\u0013\u0093{¡÷é.|á7VÃ\u001e \u0007\u0010¡\u008bÒ\u000f;K\u009d<0õÄxì\"õµ\u001eÂNÜ\u0081.\u0093ÐË3ÿ\u009bk§\u00103Üªt^LÇ«\u0018\u0001Èd\u0092\u0097\r\u001d";
      int var17 = "\u008b$ö\u0087x·FÝÇÄTíh¤äÆ¨\u0090'`\u0011Ûý#Ë¹}\u009cT^ëß\u0010ï\r)\u0012Ä\u0093¬¡\fk|Ùe\u0088\u0002\u008f\u0018\u0081Í&«¶\u0017Æ3i\u00066Ã8rp´\u0089\u0001b6ÉÍ\u001a\u0001\u0010è\u0096ìóÊÌnõ[1î\u0090\u008d\u0000#\u008f(\u0095\u008b\rîQrµEÛaÏ\u0098öÒ\u0089\u0094\u0000ú£\t\u009b\u0016\u000bñ\u009f`\u0002\u008aN\u008cjtyä\u001c\b\u0019a¥; 2ãÑN\u001fm¬CäìJ[]\u0085\u0014Leü\u0001Ë_e|¿VÚ\u0013\u001a.Ï\u007fb(ù2°õÙ)Ü«¡x<I_ý\u0019\u0003\u001bwXÊ\u0080¿A\u0016ÿ\u001c\u0091kÍ-z£\u001d\u0001»+\u0001§J\u0005\u0010\u00833\u0094O\nxv\u0080\u0005ý\u008f¼\u0017í\u0004\u0017\u0010\u0014\u0003àõ}f\u0089ôW®½Pi¯çq\u0010sJ%v¹\u0089Ù´Vs[YµJ,¤\u0018.9l\u000b¢p\u009bl/L÷\u009c`\u0015\u001fî\u0014lJO¸M ä\u0010²\u0096%5\u0019\u0091\u0007\u008fNBÿ\u0093qcÑ\u001e\u0010&LâÕ\u0092£\u0014ÉP¤\u001b.ÎÕx8\u0018jþY)+±À%ð\u000eÅ¼b\u001e±·\u001c\u0097¯8¤<¹H Ù\u0085\u00867\u009aýÖ\u0012\u0081Éwp\u0004ådÕ\u000bÝ3\u0013\u0093{¡÷é.|á7VÃ\u001e \u0007\u0010¡\u008bÒ\u000f;K\u009d<0õÄxì\"õµ\u001eÂNÜ\u0081.\u0093ÐË3ÿ\u009bk§\u00103Üªt^LÇ«\u0018\u0001Èd\u0092\u0097\r\u001d"
         .length();
      char var14 = ' ';
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var15.substring(++var24, var24 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var25.getBytes("ISO-8859-1"));
            String var37 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var37;
                  if ((var24 += var14) >= var17) {
                     b = var18;
                     c = new ConcurrentHashMap();
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[9];
                     int var3 = 0;
                     String var4 = "\u0098ö\u0082¼X¶Ùñzi¢Åv_Ë}\u00adbªºZWÓÒ¾Möë£µ.\r\u0016Ç·\u0085»pQ\u007f¦\fÁ\u0013\u0086ô\u0004¥\u0013\u001b)cåøÕk";
                     int var5 = "\u0098ö\u0082¼X¶Ùñzi¢Åv_Ë}\u00adbªºZWÓÒ¾Möë£µ.\r\u0016Ç·\u0085»pQ\u007f¦\fÁ\u0013\u0086ô\u0004¥\u0013\u001b)cåøÕk".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var41 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var44 = -1;

                        while (true) {
                           long var8 = var41;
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
                           long var46 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var44) {
                              case 0:
                                 var28[var10001] = var46;
                                 if (var2 >= var5) {
                                    e = var6;
                                    f = new ConcurrentHashMap();
                                    Entry[] var29 = new Entry[b<"a">(20387, 5485329425760144367L ^ var20)];
                                    var29[0] = Map.entry(a<"c">(9330, 7315752076707041016L ^ var20), Lx.h);
                                    var29[1] = Map.entry(a<"c">(30148, 6895433263596199752L ^ var20), Lx.c);
                                    var29[2] = Map.entry(a<"c">(30390, 7772431552992697406L ^ var20), Lx.i);
                                    var29[3] = Map.entry(a<"c">(2114, 4829242392261403334L ^ var20), Lx.w);
                                    var29[4] = Map.entry(a<"c">(22030, 3645126265329679489L ^ var20), Lx.J);
                                    var29[5] = Map.entry(a<"c">(2233, 3124519599522882110L ^ var20), Lx.A);
                                    var29[b<"a">(20614, 859341745228240072L ^ var20)] = Map.entry(a<"c">(28698, 3435277388197583497L ^ var20), Lx.O);
                                    var29[b<"a">(27466, 2690398771874393859L ^ var20)] = Map.entry(a<"c">(1981, 3837823452698062143L ^ var20), Lx.g);
                                    var29[b<"a">(27004, 4298202657624943924L ^ var20)] = Map.entry(a<"c">(12375, 2167960393695959770L ^ var20), Lx.Q);
                                    var29[b<"a">(15562, 5374044248749357184L ^ var20)] = Map.entry(a<"c">(27269, 9126823928371167235L ^ var20), Lx.z);
                                    G = Map.ofEntries(var29);
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var46;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "\u0098?wÇ\u001d0ÒÑV\u0086iì8K\bã";
                                 var5 = "\u0098?wÇ\u001d0ÒÑV\u0086iì8K\bã".length();
                                 var2 = 0;
                           }

                           byte var35 = var2;
                           var2 += 8;
                           var7 = var4.substring(var35, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var41 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var44 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var24);
                  break;
               default:
                  var18[var16++] = var37;
                  if ((var24 += var14) < var17) {
                     var14 = var15.charAt(var24);
                     continue label54;
                  }

                  var15 = "\u0011\u007f_{2*woFý½öò\u008bê\u001ek/n\u0098\u0015@qÃ\u0088'FJÙÝì\u0093¡¶p~«(\u0006\u000b\u0082ü\u001cKqã ð\u0010\u0001lòÎÑÌ´<j,ëB\u008bá`O";
                  var17 = "\u0011\u007f_{2*woFý½öò\u008bê\u001ek/n\u0098\u0015@qÃ\u0088'FJÙÝì\u0093¡¶p~«(\u0006\u000b\u0082ü\u001cKqã ð\u0010\u0001lòÎÑÌ´<j,ëB\u008bá`O"
                     .length();
                  var14 = '0';
                  var24 = -1;
            }

            var25 = var15.substring(++var24, var24 + var14);
            var10001 = 0;
         }
      }
   }

   private static RuntimeException a(RuntimeException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 22445;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])d.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/VP", var11);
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
      var10000 = c.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/VP" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31073;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = f.get(var14);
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
      long var5 = e[var3];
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
      Object[] var9 = (Object[])g.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            g.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/VP", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = f.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/VP" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      }

      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 17;
         case 1 -> 12;
         case 2 -> 35;
         case 3 -> 6;
         case 4 -> 16;
         case 5 -> 61;
         case 6 -> 28;
         case 7 -> 56;
         case 8 -> 48;
         case 9 -> 51;
         case 10 -> 23;
         case 11 -> 25;
         case 12 -> 1;
         case 13 -> 11;
         case 14 -> 41;
         case 15 -> 14;
         case 16 -> 32;
         case 17 -> 19;
         case 18 -> 38;
         case 19 -> 37;
         case 20 -> 54;
         case 21 -> 0;
         case 22 -> 47;
         case 23 -> 59;
         case 24 -> 21;
         case 25 -> 10;
         case 26 -> 15;
         case 27 -> 53;
         case 28 -> 5;
         case 29 -> 8;
         case 30 -> 24;
         case 31 -> 4;
         case 32 -> 45;
         case 33 -> 13;
         case 34 -> 43;
         case 35 -> 20;
         case 36 -> 27;
         case 37 -> 2;
         case 38 -> 3;
         case 39 -> 36;
         case 40 -> 62;
         case 41 -> 63;
         case 42 -> 18;
         case 43 -> 22;
         case 44 -> 33;
         case 45 -> 31;
         case 46 -> 34;
         case 47 -> 26;
         case 48 -> 42;
         case 49 -> 40;
         case 50 -> 9;
         case 51 -> 55;
         case 52 -> 30;
         case 53 -> 39;
         case 54 -> 44;
         case 55 -> 50;
         case 56 -> 52;
         case 57 -> 57;
         case 58 -> 46;
         case 59 -> 60;
         case 60 -> 58;
         case 61 -> 29;
         case 62 -> 49;
         default -> 7;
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

      i[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      h[0] = "\u0012\u0001oE";
      h[1] = int.class;
      i[1] = "java/lang/Integer";
      h[2] = "zrW\u000f";
      h[3] = "@\u0004 Fs K\u000b1\t\u000f9D\u0011?J8\tR\u00063W)%E\u000b";
      h[4] = "=\f;h-d6\u0003*'Lj=\b.}";
      h[5] = "D%Oy\u000f\f\u0011>\u0013qa\u0001}zKpX\u0004@pO~\u0002hG}\u001b$\rUMy\u0015~a";
      h[6] = "*A\u0010=(o#\u0003\u001d\u00034WpL\u0011ev13\u000fO{O";
      h[7] = "\u0004a\u000f.UY\r#\u0002\u0010ka^l\u000ev\u000b\u0007\u001d/Ph2";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, VP.class.getClassLoader());
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            h[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  h[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(337304883462665L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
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
            h[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(337304883462665L, 0L);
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
                  h[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(337304883462665L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 163 && var8 != 'l' && var8 != 'j' && var8 != 208) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 219) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'K') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 163) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'l') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'j') {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/VP" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
