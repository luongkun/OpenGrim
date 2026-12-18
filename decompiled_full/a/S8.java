package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ThreadLocalRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class S8 {
   private static final double F = 1.0E-9;
   private static final double o = 5.0;
   private static int G;
   private static final long a = odd.lk(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[190];
   private static final String[] f = new String[190];

   public static Comparator<wX> l(mz var0) {
      long var1 = a ^ 61247309214623L;
      long var3 = var1 ^ 75031877808169L;
      return Comparator.comparingDouble(var3x -> {
         var3 = a ^ var3;
         long var4 = var3 ^ 46070856802979L;
         return -b<"Þ">(new Object[]{var3x, var0, var4}, -8961552100116637238L, var3);
      });
   }

   public static Comparator<wX> W(na var0) {
      long var1 = a ^ 49172150243656L;
      long var3 = var1 ^ 61912427264191L;
      return Comparator.comparingDouble(var3x -> {
         var3 = a ^ var3;
         long var4 = var3 ^ 94651133507462L;
         return -b<"Þ">(new Object[]{var4, var3x, var0}, -6208154979689308164L, var3);
      });
   }

   public static mz k(wX param0, iq param1, mz param2, na param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/S8.a J
      // 003: ldc2_w 36056621240078
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 2866857323683
      // 00f: lxor
      // 010: lstore 6
      // 012: pop2
      // 013: ldc2_w -5137426983687854028
      // 016: lload 4
      // 018: invokedynamic Þ (JJ)I bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: ldc2_w -5134234048002115594
      // 020: lload 4
      // 022: invokedynamic S (JJ)La/mx; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: ldc2_w -5151553340279742468
      // 02a: lload 4
      // 02c: invokedynamic e (Ljava/lang/Object;JJ)La/CE2; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: aload 0
      // 032: ldc2_w -5135581562206265779
      // 035: lload 4
      // 037: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)La/i9; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: new a/ZP
      // 03f: dup
      // 040: aload 0
      // 041: aload 1
      // 042: invokespecial a/ZP.<init> (La/wX;La/iq;)V
      // 045: aload 2
      // 046: ldc2_w -5148236390322586335
      // 049: lload 4
      // 04b: invokedynamic S (JJ)La/Wl; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: aload 3
      // 051: lload 6
      // 053: bipush 6
      // 055: anewarray 4
      // 058: dup_x2
      // 059: dup_x2
      // 05a: pop
      // 05b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 05e: bipush 5
      // 05f: swap
      // 060: aastore
      // 061: dup_x1
      // 062: swap
      // 063: bipush 4
      // 064: swap
      // 065: aastore
      // 066: dup_x1
      // 067: swap
      // 068: bipush 3
      // 069: swap
      // 06a: aastore
      // 06b: dup_x1
      // 06c: swap
      // 06d: bipush 2
      // 06e: swap
      // 06f: aastore
      // 070: dup_x1
      // 071: swap
      // 072: bipush 1
      // 073: swap
      // 074: aastore
      // 075: dup_x1
      // 076: swap
      // 077: bipush 0
      // 078: swap
      // 079: aastore
      // 07a: ldc2_w -5151445098152608761
      // 07d: lload 4
      // 07f: invokedynamic Þ (Ljava/lang/Object;JJ)La/pp; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: astore 9
      // 086: istore 8
      // 088: aload 9
      // 08a: iload 8
      // 08c: ifne 0b1
      // 08f: ifnonnull 0af
      // 092: goto 0a0
      // 095: ldc2_w -5150988053798544501
      // 098: lload 4
      // 09a: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: athrow
      // 0a0: aconst_null
      // 0a1: goto 0d0
      // 0a4: ldc2_w -5150988053798544501
      // 0a7: lload 4
      // 0a9: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: athrow
      // 0af: aload 9
      // 0b1: ldc2_w -5135661066657061648
      // 0b4: lload 4
      // 0b6: invokedynamic e (Ljava/lang/Object;JJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: aload 0
      // 0bc: ldc2_w -5149249683715586323
      // 0bf: lload 4
      // 0c1: invokedynamic Þ (Ljava/lang/Object;JJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: ldc2_w -5149161619070774541
      // 0c9: lload 4
      // 0cb: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: iload 8
      // 0d2: ifeq 10a
      // 0d5: ldc2_w -5150450337790788149
      // 0d8: lload 4
      // 0da: invokedynamic Þ (JJ)Z bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: ifeq 0ff
      // 0e2: goto 0f0
      // 0e5: ldc2_w -5150988053798544501
      // 0e8: lload 4
      // 0ea: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: athrow
      // 0f0: bipush 0
      // 0f1: goto 100
      // 0f4: ldc2_w -5150988053798544501
      // 0f7: lload 4
      // 0f9: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: athrow
      // 0ff: bipush 1
      // 100: ldc2_w -5148984395260626108
      // 103: lload 4
      // 105: invokedynamic Þ (ZJJ)V bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: areturn
      // try (73 -> 77): 78 java/lang/MatchException
      // try (76 -> 84): 84 java/lang/MatchException
      // try (99 -> 105): 106 java/lang/MatchException
      // try (101 -> 112): 112 java/lang/MatchException
   }

   public static @Nullable Ff S(wX param0, List<wX> param1, Comparator<wX> param2, mz param3, ot param4, Pg param5, Wl param6, boolean param7, na param8) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/S8.a J
      // 003: ldc2_w 30351391780255
      // 006: lxor
      // 007: lstore 9
      // 009: lload 9
      // 00b: dup2
      // 00c: ldc2_w 130330521047796
      // 00f: lxor
      // 010: lstore 11
      // 012: dup2
      // 013: ldc2_w 63543302295090
      // 016: lxor
      // 017: lstore 13
      // 019: dup2
      // 01a: ldc2_w 54639355798331
      // 01d: lxor
      // 01e: lstore 15
      // 020: dup2
      // 021: ldc2_w 111696985043093
      // 024: lxor
      // 025: lstore 17
      // 027: dup2
      // 028: ldc2_w 97704494546737
      // 02b: lxor
      // 02c: lstore 19
      // 02e: pop2
      // 02f: ldc2_w -7339448812090275163
      // 032: lload 9
      // 034: invokedynamic Þ (JJ)I bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: ldc2_w -7336731011567643289
      // 03c: lload 9
      // 03e: invokedynamic S (JJ)La/mx; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: ldc2_w -7344461874989941395
      // 046: lload 9
      // 048: invokedynamic e (Ljava/lang/Object;JJ)La/CE2; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: aload 0
      // 04e: ldc2_w -7337625383923909412
      // 051: lload 9
      // 053: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)La/i9; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: astore 22
      // 05a: istore 21
      // 05c: lload 11
      // 05e: aload 22
      // 060: aload 0
      // 061: bipush 3
      // 062: anewarray 4
      // 065: dup_x1
      // 066: swap
      // 067: bipush 2
      // 068: swap
      // 069: aastore
      // 06a: dup_x1
      // 06b: swap
      // 06c: bipush 1
      // 06d: swap
      // 06e: aastore
      // 06f: dup_x2
      // 070: dup_x2
      // 071: pop
      // 072: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 075: bipush 0
      // 076: swap
      // 077: aastore
      // 078: ldc2_w -7343599828347322641
      // 07b: lload 9
      // 07d: invokedynamic Þ (Ljava/lang/Object;JJ)Z bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: ifeq 092
      // 085: aconst_null
      // 086: areturn
      // 087: ldc2_w -7343900986685277926
      // 08a: lload 9
      // 08c: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: athrow
      // 092: aload 3
      // 093: dconst_0
      // 094: ldc2_w -7336731011567643289
      // 097: lload 9
      // 099: invokedynamic S (JJ)La/mx; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: ldc2_w -7337225995739894708
      // 0a1: lload 9
      // 0a3: invokedynamic e (Ljava/lang/Object;JJ)La/z1; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: aload 4
      // 0aa: ldc2_w -7345324841557902042
      // 0ad: lload 9
      // 0af: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: f2d
      // 0b5: dconst_0
      // 0b6: ldc2_w -7339754625768904408
      // 0b9: lload 9
      // 0bb: invokedynamic e (Ljava/lang/Object;DDDJJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: astore 23
      // 0c2: new java/util/ArrayList
      // 0c5: dup
      // 0c6: aload 1
      // 0c7: invokespecial java/util/ArrayList.<init> (Ljava/util/Collection;)V
      // 0ca: astore 24
      // 0cc: aload 24
      // 0ce: lload 19
      // 0d0: aload 2
      // 0d1: aload 0
      // 0d2: invokedynamic compare (JLjava/util/Comparator;La/wX;)Ljava/util/Comparator; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)I, a/S8.lambda$find$0 (JLjava/util/Comparator;La/wX;La/wq;La/wq;)I, (La/wq;La/wq;)I ]
      // 0d7: invokeinterface java/util/List.sort (Ljava/util/Comparator;)V 2
      // 0dc: aload 24
      // 0de: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0e3: astore 25
      // 0e5: aload 25
      // 0e7: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0ec: ifeq 3d2
      // 0ef: aload 25
      // 0f1: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0f6: checkcast a/wq
      // 0f9: astore 26
      // 0fb: aload 0
      // 0fc: aload 26
      // 0fe: ldc2_w -7339176080194825911
      // 101: lload 9
      // 103: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)La/wX; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: astore 27
      // 10a: ldc2_w -7336731011567643289
      // 10d: lload 9
      // 10f: invokedynamic S (JJ)La/mx; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: ldc2_w -7344461874989941395
      // 117: lload 9
      // 119: invokedynamic e (Ljava/lang/Object;JJ)La/CE2; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: aload 27
      // 120: ldc2_w -7337625383923909412
      // 123: lload 9
      // 125: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)La/i9; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: astore 28
      // 12c: aload 28
      // 12e: iload 21
      // 130: ifne 180
      // 133: aload 27
      // 135: lload 11
      // 137: dup2_x2
      // 138: pop2
      // 139: bipush 3
      // 13a: anewarray 4
      // 13d: dup_x1
      // 13e: swap
      // 13f: bipush 2
      // 140: swap
      // 141: aastore
      // 142: dup_x1
      // 143: swap
      // 144: bipush 1
      // 145: swap
      // 146: aastore
      // 147: dup_x2
      // 148: dup_x2
      // 149: pop
      // 14a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 14d: bipush 0
      // 14e: swap
      // 14f: aastore
      // 150: ldc2_w -7343599828347322641
      // 153: lload 9
      // 155: invokedynamic Þ (Ljava/lang/Object;JJ)Z bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: ifeq 17e
      // 15d: goto 16b
      // 160: ldc2_w -7343900986685277926
      // 163: lload 9
      // 165: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: athrow
      // 16b: iload 21
      // 16d: ifeq 0e5
      // 170: goto 17e
      // 173: ldc2_w -7343900986685277926
      // 176: lload 9
      // 178: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: athrow
      // 17e: aload 28
      // 180: ldc2_w -7343366145719653962
      // 183: lload 9
      // 185: invokedynamic e (Ljava/lang/Object;JJ)Z bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: iload 21
      // 18c: ifne 1db
      // 18f: ifne 1da
      // 192: goto 1a0
      // 195: ldc2_w -7343900986685277926
      // 198: lload 9
      // 19a: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: athrow
      // 1a0: aload 28
      // 1a2: ldc2_w -7338980353309200158
      // 1a5: lload 9
      // 1a7: invokedynamic e (Ljava/lang/Object;JJ)La/n4; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: ldc2_w -7343531311622203598
      // 1af: lload 9
      // 1b1: invokedynamic e (Ljava/lang/Object;JJ)Z bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: iload 21
      // 1b8: ifne 1db
      // 1bb: goto 1c9
      // 1be: ldc2_w -7343900986685277926
      // 1c1: lload 9
      // 1c3: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: athrow
      // 1c9: ifne 1de
      // 1cc: goto 1da
      // 1cf: ldc2_w -7343900986685277926
      // 1d2: lload 9
      // 1d4: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: athrow
      // 1da: bipush 1
      // 1db: goto 1df
      // 1de: bipush 0
      // 1df: istore 29
      // 1e1: iload 29
      // 1e3: iload 21
      // 1e5: ifne 235
      // 1e8: ifne 24b
      // 1eb: goto 1f9
      // 1ee: ldc2_w -7343900986685277926
      // 1f1: lload 9
      // 1f3: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: athrow
      // 1f9: aload 28
      // 1fb: aload 27
      // 1fd: lload 15
      // 1ff: aload 5
      // 201: bipush 4
      // 202: anewarray 4
      // 205: dup_x1
      // 206: swap
      // 207: bipush 3
      // 208: swap
      // 209: aastore
      // 20a: dup_x2
      // 20b: dup_x2
      // 20c: pop
      // 20d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 210: bipush 2
      // 211: swap
      // 212: aastore
      // 213: dup_x1
      // 214: swap
      // 215: bipush 1
      // 216: swap
      // 217: aastore
      // 218: dup_x1
      // 219: swap
      // 21a: bipush 0
      // 21b: swap
      // 21c: aastore
      // 21d: ldc2_w -7337821415976774240
      // 220: lload 9
      // 222: invokedynamic Þ (Ljava/lang/Object;JJ)Z bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 227: goto 235
      // 22a: ldc2_w -7343900986685277926
      // 22d: lload 9
      // 22f: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 234: athrow
      // 235: ifne 24b
      // 238: iload 21
      // 23a: ifeq 0e5
      // 23d: goto 24b
      // 240: ldc2_w -7343900986685277926
      // 243: lload 9
      // 245: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24a: athrow
      // 24b: lload 17
      // 24d: aload 27
      // 24f: iload 29
      // 251: aload 23
      // 253: iload 7
      // 255: bipush 5
      // 256: anewarray 4
      // 259: dup_x1
      // 25a: swap
      // 25b: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 25e: bipush 4
      // 25f: swap
      // 260: aastore
      // 261: dup_x1
      // 262: swap
      // 263: bipush 3
      // 264: swap
      // 265: aastore
      // 266: dup_x1
      // 267: swap
      // 268: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 26b: bipush 2
      // 26c: swap
      // 26d: aastore
      // 26e: dup_x1
      // 26f: swap
      // 270: bipush 1
      // 271: swap
      // 272: aastore
      // 273: dup_x2
      // 274: dup_x2
      // 275: pop
      // 276: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 279: bipush 0
      // 27a: swap
      // 27b: aastore
      // 27c: ldc2_w -7336869095448560187
      // 27f: lload 9
      // 281: invokedynamic Þ (Ljava/lang/Object;JJ)La/ZP; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 286: astore 30
      // 288: aload 30
      // 28a: ifnonnull 2a0
      // 28d: iload 21
      // 28f: ifeq 0e5
      // 292: goto 2a0
      // 295: ldc2_w -7343900986685277926
      // 298: lload 9
      // 29a: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29f: athrow
      // 2a0: ldc2_w -7336731011567643289
      // 2a3: lload 9
      // 2a5: invokedynamic S (JJ)La/mx; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2aa: ldc2_w -7344461874989941395
      // 2ad: lload 9
      // 2af: invokedynamic e (Ljava/lang/Object;JJ)La/CE2; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b4: aload 30
      // 2b6: ldc2_w -7339949332825327984
      // 2b9: lload 9
      // 2bb: invokedynamic e (Ljava/lang/Object;JJ)La/wX; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c0: ldc2_w -7337625383923909412
      // 2c3: lload 9
      // 2c5: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)La/i9; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ca: aload 30
      // 2cc: aload 23
      // 2ce: aload 6
      // 2d0: aload 8
      // 2d2: lload 13
      // 2d4: bipush 6
      // 2d6: anewarray 4
      // 2d9: dup_x2
      // 2da: dup_x2
      // 2db: pop
      // 2dc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2df: bipush 5
      // 2e0: swap
      // 2e1: aastore
      // 2e2: dup_x1
      // 2e3: swap
      // 2e4: bipush 4
      // 2e5: swap
      // 2e6: aastore
      // 2e7: dup_x1
      // 2e8: swap
      // 2e9: bipush 3
      // 2ea: swap
      // 2eb: aastore
      // 2ec: dup_x1
      // 2ed: swap
      // 2ee: bipush 2
      // 2ef: swap
      // 2f0: aastore
      // 2f1: dup_x1
      // 2f2: swap
      // 2f3: bipush 1
      // 2f4: swap
      // 2f5: aastore
      // 2f6: dup_x1
      // 2f7: swap
      // 2f8: bipush 0
      // 2f9: swap
      // 2fa: aastore
      // 2fb: ldc2_w -7344429073141424490
      // 2fe: lload 9
      // 300: invokedynamic Þ (Ljava/lang/Object;JJ)La/pp; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 305: astore 31
      // 307: aload 31
      // 309: iload 21
      // 30b: ifne 334
      // 30e: ifnonnull 332
      // 311: goto 31f
      // 314: ldc2_w -7343900986685277926
      // 317: lload 9
      // 319: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31e: athrow
      // 31f: iload 21
      // 321: ifeq 0e5
      // 324: goto 332
      // 327: ldc2_w -7343900986685277926
      // 32a: lload 9
      // 32c: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 331: athrow
      // 332: aload 31
      // 334: ldc2_w -7337687424884079007
      // 337: lload 9
      // 339: invokedynamic e (Ljava/lang/Object;JJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33e: aload 30
      // 340: ldc2_w -7339949332825327984
      // 343: lload 9
      // 345: invokedynamic e (Ljava/lang/Object;JJ)La/wX; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34a: ldc2_w -7342261709125311364
      // 34d: lload 9
      // 34f: invokedynamic Þ (Ljava/lang/Object;JJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 354: ldc2_w -7342068504482074526
      // 357: lload 9
      // 359: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35e: astore 32
      // 360: new a/Ff
      // 363: dup
      // 364: aload 30
      // 366: ldc2_w -7339949332825327984
      // 369: lload 9
      // 36b: invokedynamic e (Ljava/lang/Object;JJ)La/wX; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 370: aload 27
      // 372: aload 31
      // 374: ldc2_w -7344900180651341598
      // 377: lload 9
      // 379: invokedynamic e (Ljava/lang/Object;JJ)La/iq; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37e: aload 30
      // 380: ldc2_w -7339949332825327984
      // 383: lload 9
      // 385: invokedynamic e (Ljava/lang/Object;JJ)La/wX; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38a: ldc2_w -7340136904633248927
      // 38d: lload 9
      // 38f: invokedynamic e (Ljava/lang/Object;JJ)I bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 394: i2d
      // 395: aload 31
      // 397: ldc2_w -7337722681194886526
      // 39a: lload 9
      // 39c: invokedynamic e (Ljava/lang/Object;JJ)La/ah; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a1: ldc2_w -7344075728840614739
      // 3a4: lload 9
      // 3a6: invokedynamic e (Ljava/lang/Object;JJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ab: ldc2_w -7341813547709940648
      // 3ae: lload 9
      // 3b0: invokedynamic º (Ljava/lang/Object;JJ)D bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b5: dadd
      // 3b6: aload 32
      // 3b8: aload 23
      // 3ba: ldc2_w -7342332308018204595
      // 3bd: lload 9
      // 3bf: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c4: ldc2_w -7345026965330729090
      // 3c7: lload 9
      // 3c9: invokedynamic Þ (Ljava/lang/Object;JJ)La/TU; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ce: invokespecial a/Ff.<init> (La/wX;La/wX;La/iq;DLa/TU;)V
      // 3d1: areturn
      // 3d2: aconst_null
      // 3d3: ldc2_w -7340631293435617522
      // 3d6: lload 9
      // 3d8: invokedynamic Þ (JJ)Z bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3dd: ifne 3fd
      // 3e0: iinc 21 1
      // 3e3: iload 21
      // 3e5: ldc2_w -7343714141736998260
      // 3e8: lload 9
      // 3ea: invokedynamic Þ (IJJ)V bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ef: goto 3fd
      // 3f2: ldc2_w -7343900986685277926
      // 3f5: lload 9
      // 3f7: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fc: athrow
      // 3fd: areturn
      // try (41 -> 69): 69 java/lang/MatchException
      // try (129 -> 159): 160 java/lang/MatchException
      // try (132 -> 166): 167 java/lang/MatchException
      // try (172 -> 178): 179 java/lang/MatchException
      // try (177 -> 192): 193 java/lang/MatchException
      // try (183 -> 198): 199 java/lang/MatchException
      // try (207 -> 211): 212 java/lang/MatchException
      // try (210 -> 247): 248 java/lang/MatchException
      // try (252 -> 255): 256 java/lang/MatchException
      // try (300 -> 304): 305 java/lang/MatchException
      // try (365 -> 369): 370 java/lang/MatchException
      // try (368 -> 376): 377 java/lang/MatchException
      // try (436 -> 446): 447 java/lang/MatchException
   }

   private static ZP I(Object[] param0) {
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
      // 00c: bipush 3
      // 00d: aaload
      // 00e: checkcast a/mz
      // 011: astore 4
      // 013: dup
      // 014: bipush 4
      // 015: aaload
      // 016: checkcast java/lang/Boolean
      // 019: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 01c: istore 5
      // 01e: dup
      // 01f: bipush 1
      // 020: aaload
      // 021: checkcast a/wX
      // 024: astore 6
      // 026: dup
      // 027: bipush 2
      // 028: aaload
      // 029: checkcast java/lang/Boolean
      // 02c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 02f: istore 3
      // 030: pop
      // 031: getstatic a/S8.a J
      // 034: lload 1
      // 035: lxor
      // 036: lstore 1
      // 037: lload 1
      // 038: dup2
      // 039: ldc2_w 60091196756501
      // 03c: lxor
      // 03d: lstore 7
      // 03f: pop2
      // 040: lload 7
      // 042: bipush 1
      // 043: anewarray 4
      // 046: dup_x2
      // 047: dup_x2
      // 048: pop
      // 049: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 04c: bipush 0
      // 04d: swap
      // 04e: aastore
      // 04f: ldc2_w 6707973362904643166
      // 052: lload 1
      // 053: invokedynamic Þ (Ljava/lang/Object;JJ)La/TU; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: astore 10
      // 05a: ldc2_w 6709024937451955430
      // 05d: lload 1
      // 05e: invokedynamic Þ (JJ)I bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: aconst_null
      // 064: astore 11
      // 066: istore 9
      // 068: ldc2_w Infinity
      // 06b: dstore 12
      // 06d: ldc2_w 6707694657034469568
      // 070: lload 1
      // 071: invokedynamic Þ (JJ)[La/iq; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: astore 14
      // 078: aload 14
      // 07a: arraylength
      // 07b: istore 15
      // 07d: bipush 0
      // 07e: istore 16
      // 080: iload 16
      // 082: iload 15
      // 084: if_icmpge 296
      // 087: aload 14
      // 089: iload 16
      // 08b: aaload
      // 08c: astore 17
      // 08e: iload 3
      // 08f: ifeq 0b5
      // 092: aload 6
      // 094: aload 17
      // 096: ldc2_w 6709498851161120932
      // 099: lload 1
      // 09a: invokedynamic e (Ljava/lang/Object;JJ)La/iq; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: ldc2_w 6711152285796485155
      // 0a2: lload 1
      // 0a3: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)La/wX; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: goto 0b7
      // 0ab: ldc2_w 6712356057290014248
      // 0ae: lload 1
      // 0af: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: athrow
      // 0b5: aload 6
      // 0b7: astore 18
      // 0b9: iload 3
      // 0ba: lload 1
      // 0bb: ldc2_w 5206603826993209439
      // 0be: lcmp
      // 0bf: ifgt 10a
      // 0c2: iload 9
      // 0c4: ifeq 10a
      // 0c7: ifeq 125
      // 0ca: goto 0d7
      // 0cd: ldc2_w 6712356057290014248
      // 0d0: lload 1
      // 0d1: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: athrow
      // 0d7: ldc2_w 6709412055111619157
      // 0da: lload 1
      // 0db: invokedynamic S (JJ)La/mx; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: ldc2_w 6710669544091744863
      // 0e3: lload 1
      // 0e4: invokedynamic e (Ljava/lang/Object;JJ)La/CE2; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: aload 18
      // 0eb: ldc2_w 6708578000807312366
      // 0ee: lload 1
      // 0ef: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)La/i9; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: ldc2_w 6707294061655186711
      // 0f7: lload 1
      // 0f8: invokedynamic e (Ljava/lang/Object;JJ)Z bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: goto 10a
      // 100: ldc2_w 6712356057290014248
      // 103: lload 1
      // 104: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: athrow
      // 10a: ifeq 125
      // 10d: iload 9
      // 10f: lload 1
      // 110: lconst_1
      // 111: lcmp
      // 112: iflt 293
      // 115: ifne 28e
      // 118: goto 125
      // 11b: ldc2_w 6712356057290014248
      // 11e: lload 1
      // 11f: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: athrow
      // 125: new a/ZP
      // 128: dup
      // 129: aload 18
      // 12b: aload 17
      // 12d: invokespecial a/ZP.<init> (La/wX;La/iq;)V
      // 130: astore 19
      // 132: aload 18
      // 134: ldc2_w 6713486760349560215
      // 137: lload 1
      // 138: invokedynamic Þ (Ljava/lang/Object;JJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: aload 17
      // 13f: ldc2_w 6710805768115861429
      // 142: lload 1
      // 143: invokedynamic e (Ljava/lang/Object;JJ)I bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: i2d
      // 149: ldc2_w 0.5
      // 14c: dmul
      // 14d: aload 17
      // 14f: ldc2_w 6713844244044254108
      // 152: lload 1
      // 153: invokedynamic e (Ljava/lang/Object;JJ)I bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: i2d
      // 159: ldc2_w 0.5
      // 15c: dmul
      // 15d: aload 17
      // 15f: ldc2_w 6706849261424975862
      // 162: lload 1
      // 163: invokedynamic e (Ljava/lang/Object;JJ)I bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: i2d
      // 169: ldc2_w 0.5
      // 16c: dmul
      // 16d: ldc2_w 6706379627177078298
      // 170: lload 1
      // 171: invokedynamic e (Ljava/lang/Object;DDDJJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: astore 20
      // 178: aload 4
      // 17a: aload 20
      // 17c: ldc2_w 6712869342846826367
      // 17f: lload 1
      // 180: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: astore 21
      // 187: aload 21
      // 189: new a/mz
      // 18c: dup
      // 18d: aload 17
      // 18f: ldc2_w 6710805768115861429
      // 192: lload 1
      // 193: invokedynamic e (Ljava/lang/Object;JJ)I bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: i2d
      // 199: aload 17
      // 19b: ldc2_w 6713844244044254108
      // 19e: lload 1
      // 19f: invokedynamic e (Ljava/lang/Object;JJ)I bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: i2d
      // 1a5: aload 17
      // 1a7: ldc2_w 6706849261424975862
      // 1aa: lload 1
      // 1ab: invokedynamic e (Ljava/lang/Object;JJ)I bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: i2d
      // 1b1: invokespecial a/mz.<init> (DDD)V
      // 1b4: ldc2_w 6713937855030405213
      // 1b7: lload 1
      // 1b8: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: aload 21
      // 1bf: ldc2_w 6709643002741766466
      // 1c2: lload 1
      // 1c3: invokedynamic e (Ljava/lang/Object;JJ)D bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: ddiv
      // 1c9: dstore 22
      // 1cb: iload 5
      // 1cd: lconst_1
      // 1ce: lload 1
      // 1cf: lcmp
      // 1d0: ifge 1f9
      // 1d3: iload 9
      // 1d5: ifeq 1f9
      // 1d8: ifne 214
      // 1db: goto 1e8
      // 1de: ldc2_w 6712356057290014248
      // 1e1: lload 1
      // 1e2: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e7: athrow
      // 1e8: dload 22
      // 1ea: dconst_0
      // 1eb: dcmpg
      // 1ec: goto 1f9
      // 1ef: ldc2_w 6712356057290014248
      // 1f2: lload 1
      // 1f3: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: athrow
      // 1f9: ifge 214
      // 1fc: iload 9
      // 1fe: lconst_0
      // 1ff: lload 1
      // 200: lcmp
      // 201: ifgt 293
      // 204: ifne 28e
      // 207: goto 214
      // 20a: ldc2_w 6712356057290014248
      // 20d: lload 1
      // 20e: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 213: athrow
      // 214: aload 20
      // 216: aload 4
      // 218: ldc2_w 6712869342846826367
      // 21b: lload 1
      // 21c: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: ldc2_w 6711230234001547340
      // 224: lload 1
      // 225: invokedynamic Þ (Ljava/lang/Object;JJ)La/TU; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22a: astore 24
      // 22c: iload 9
      // 22e: aload 10
      // 230: aload 24
      // 232: ldc2_w 6710454331163121653
      // 235: lload 1
      // 236: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23b: f2d
      // 23c: dstore 25
      // 23e: ifeq 28a
      // 241: aload 11
      // 243: lload 1
      // 244: lconst_0
      // 245: lcmp
      // 246: iflt 288
      // 249: ifnull 286
      // 24c: goto 259
      // 24f: ldc2_w 6712356057290014248
      // 252: lload 1
      // 253: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 258: athrow
      // 259: dload 25
      // 25b: iload 9
      // 25d: ifeq 28c
      // 260: goto 26d
      // 263: ldc2_w 6712356057290014248
      // 266: lload 1
      // 267: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26c: athrow
      // 26d: dload 12
      // 26f: dcmpg
      // 270: lload 1
      // 271: lconst_0
      // 272: lcmp
      // 273: iflt 293
      // 276: ifge 28e
      // 279: goto 286
      // 27c: ldc2_w 6712356057290014248
      // 27f: lload 1
      // 280: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 285: athrow
      // 286: aload 19
      // 288: astore 11
      // 28a: dload 25
      // 28c: dstore 12
      // 28e: iinc 16 1
      // 291: iload 9
      // 293: ifne 080
      // 296: aload 11
      // 298: areturn
      // try (78 -> 89): 89 java/lang/MatchException
      // try (95 -> 103): 104 java/lang/MatchException
      // try (102 -> 121): 122 java/lang/MatchException
      // try (126 -> 133): 134 java/lang/MatchException
      // try (207 -> 215): 216 java/lang/MatchException
      // try (214 -> 223): 224 java/lang/MatchException
      // try (228 -> 235): 236 java/lang/MatchException
      // try (257 -> 264): 265 java/lang/MatchException
      // try (258 -> 272): 273 java/lang/MatchException
      // try (269 -> 284): 285 java/lang/MatchException
   }

   private static pp q(Object[] param0) {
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
      // 004: checkcast a/Wl
      // 007: astore 3
      // 008: dup
      // 009: bipush 4
      // 00a: aaload
      // 00b: checkcast a/na
      // 00e: astore 2
      // 00f: dup
      // 010: bipush 5
      // 011: aaload
      // 012: checkcast java/lang/Long
      // 015: invokevirtual java/lang/Long.longValue ()J
      // 018: lstore 5
      // 01a: dup
      // 01b: bipush 2
      // 01c: aaload
      // 01d: checkcast a/mz
      // 020: astore 1
      // 021: dup
      // 022: bipush 1
      // 023: aaload
      // 024: checkcast a/ZP
      // 027: astore 4
      // 029: pop
      // 02a: getstatic a/S8.a J
      // 02d: lload 5
      // 02f: lxor
      // 030: lstore 5
      // 032: lload 5
      // 034: dup2
      // 035: ldc2_w 87677490454595
      // 038: lxor
      // 039: dup2
      // 03a: bipush 48
      // 03c: lushr
      // 03d: l2i
      // 03e: istore 8
      // 040: dup2
      // 041: bipush 16
      // 043: lshl
      // 044: bipush 16
      // 046: lushr
      // 047: lstore 9
      // 049: pop2
      // 04a: dup2
      // 04b: ldc2_w 46080279777281
      // 04e: lxor
      // 04f: lstore 11
      // 051: pop2
      // 052: ldc2_w -2039995534167231696
      // 055: lload 5
      // 057: invokedynamic Þ (JJ)I bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: aload 0
      // 05d: bipush 0
      // 05e: aaload
      // 05f: checkcast a/i9
      // 062: ldc2_w -2036820087648981774
      // 065: lload 5
      // 067: invokedynamic S (JJ)La/mx; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: ldc2_w -2051870967714200328
      // 06f: lload 5
      // 071: invokedynamic e (Ljava/lang/Object;JJ)La/CE2; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: aload 4
      // 078: ldc2_w -2038386703530275067
      // 07b: lload 5
      // 07d: invokedynamic e (Ljava/lang/Object;JJ)La/wX; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: ldc2_w -2036820087648981774
      // 085: lload 5
      // 087: invokedynamic S (JJ)La/mx; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: ldc2_w -2037422278617131559
      // 08f: lload 5
      // 091: invokedynamic e (Ljava/lang/Object;JJ)La/z1; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: ldc2_w -2038861149009441376
      // 099: lload 5
      // 09b: invokedynamic Þ (Ljava/lang/Object;JJ)La/nC; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: ldc2_w -2038085230031377363
      // 0a3: lload 5
      // 0a5: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)La/Kr; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: astore 14
      // 0ac: aconst_null
      // 0ad: astore 15
      // 0af: istore 13
      // 0b1: aload 14
      // 0b3: ldc2_w -2050804699399438412
      // 0b6: lload 5
      // 0b8: invokedynamic e (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0c2: astore 16
      // 0c4: aload 16
      // 0c6: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0cb: ifeq 27b
      // 0ce: aload 16
      // 0d0: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0d5: checkcast a/W5
      // 0d8: astore 17
      // 0da: aload 17
      // 0dc: aload 4
      // 0de: ldc2_w -2037743591935951715
      // 0e1: lload 5
      // 0e3: invokedynamic e (Ljava/lang/Object;JJ)La/iq; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: ldc2_w -2039766338506208537
      // 0eb: lload 5
      // 0ed: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/ah; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: astore 18
      // 0f4: aload 18
      // 0f6: astore 19
      // 0f8: aload 19
      // 0fa: iload 13
      // 0fc: ifne 173
      // 0ff: ldc2_w -2051447107973382385
      // 102: lload 5
      // 104: invokedynamic e (Ljava/lang/Object;JJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: ldc2_w -2050875515581020723
      // 10c: lload 5
      // 10e: invokedynamic º (Ljava/lang/Object;JJ)D bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: ldc2_w 0.9
      // 116: dcmpl
      // 117: iflt 171
      // 11a: goto 128
      // 11d: ldc2_w -2053562153971105649
      // 120: lload 5
      // 122: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: athrow
      // 128: aload 19
      // 12a: ldc2_w 0.6
      // 12d: ldc2_w -2050741640972167489
      // 130: lload 5
      // 132: invokedynamic e (Ljava/lang/Object;DJJ)La/ah; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: iload 13
      // 139: ifne 173
      // 13c: goto 14a
      // 13f: ldc2_w -2053562153971105649
      // 142: lload 5
      // 144: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: athrow
      // 14a: astore 20
      // 14c: aload 20
      // 14e: lconst_0
      // 14f: lload 5
      // 151: lcmp
      // 152: ifgt 16f
      // 155: ldc2_w -2051521528618275119
      // 158: lload 5
      // 15a: invokedynamic e (Ljava/lang/Object;JJ)D bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: dconst_0
      // 160: ldc2_w -2039677602352876834
      // 163: lload 5
      // 165: invokedynamic Þ (DDJJ)Z bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: ifne 171
      // 16d: aload 20
      // 16f: astore 19
      // 171: aload 19
      // 173: aload 4
      // 175: ldc2_w -2038386703530275067
      // 178: lload 5
      // 17a: invokedynamic e (Ljava/lang/Object;JJ)La/wX; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: aload 1
      // 180: aload 3
      // 181: aload 2
      // 182: lload 11
      // 184: bipush 6
      // 186: anewarray 4
      // 189: dup_x2
      // 18a: dup_x2
      // 18b: pop
      // 18c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 18f: bipush 5
      // 190: swap
      // 191: aastore
      // 192: dup_x1
      // 193: swap
      // 194: bipush 4
      // 195: swap
      // 196: aastore
      // 197: dup_x1
      // 198: swap
      // 199: bipush 3
      // 19a: swap
      // 19b: aastore
      // 19c: dup_x1
      // 19d: swap
      // 19e: bipush 2
      // 19f: swap
      // 1a0: aastore
      // 1a1: dup_x1
      // 1a2: swap
      // 1a3: bipush 1
      // 1a4: swap
      // 1a5: aastore
      // 1a6: dup_x1
      // 1a7: swap
      // 1a8: bipush 0
      // 1a9: swap
      // 1aa: aastore
      // 1ab: ldc2_w -2049915180832866706
      // 1ae: lload 5
      // 1b0: invokedynamic Þ (Ljava/lang/Object;JJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: astore 20
      // 1b7: aload 20
      // 1b9: ifnonnull 1d6
      // 1bc: iload 13
      // 1be: lconst_0
      // 1bf: lload 5
      // 1c1: lcmp
      // 1c2: ifge 0cb
      // 1c5: ifeq 0c4
      // 1c8: goto 1d6
      // 1cb: ldc2_w -2053562153971105649
      // 1ce: lload 5
      // 1d0: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d5: athrow
      // 1d6: new a/pp
      // 1d9: dup
      // 1da: aload 18
      // 1dc: aload 4
      // 1de: ldc2_w -2037743591935951715
      // 1e1: lload 5
      // 1e3: invokedynamic e (Ljava/lang/Object;JJ)La/iq; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: aload 20
      // 1ea: invokespecial a/pp.<init> (La/ah;La/iq;La/mz;)V
      // 1ed: astore 21
      // 1ef: aload 15
      // 1f1: iload 13
      // 1f3: ifne 274
      // 1f6: ifnull 264
      // 1f9: goto 207
      // 1fc: ldc2_w -2053562153971105649
      // 1ff: lload 5
      // 201: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: athrow
      // 207: aload 21
      // 209: iload 13
      // 20b: ifne 274
      // 20e: goto 21c
      // 211: ldc2_w -2053562153971105649
      // 214: lload 5
      // 216: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b: athrow
      // 21c: iload 8
      // 21e: i2s
      // 21f: lload 9
      // 221: aload 15
      // 223: bipush 4
      // 224: anewarray 4
      // 227: dup_x1
      // 228: swap
      // 229: bipush 3
      // 22a: swap
      // 22b: aastore
      // 22c: dup_x2
      // 22d: dup_x2
      // 22e: pop
      // 22f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 232: bipush 2
      // 233: swap
      // 234: aastore
      // 235: dup_x1
      // 236: swap
      // 237: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 23a: bipush 1
      // 23b: swap
      // 23c: aastore
      // 23d: dup_x1
      // 23e: swap
      // 23f: bipush 0
      // 240: swap
      // 241: aastore
      // 242: ldc2_w -2049845834636727078
      // 245: lload 5
      // 247: invokedynamic Þ (Ljava/lang/Object;JJ)I bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24c: lload 5
      // 24e: lconst_0
      // 24f: lcmp
      // 250: ifle 278
      // 253: ifle 276
      // 256: goto 264
      // 259: ldc2_w -2053562153971105649
      // 25c: lload 5
      // 25e: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 263: athrow
      // 264: aload 21
      // 266: goto 274
      // 269: ldc2_w -2053562153971105649
      // 26c: lload 5
      // 26e: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 273: athrow
      // 274: astore 15
      // 276: iload 13
      // 278: ifeq 0c4
      // 27b: lload 5
      // 27d: ldc2_w 4580691884673628456
      // 280: lcmp
      // 281: ifgt 0c4
      // 284: aload 15
      // 286: areturn
      // try (110 -> 122): 123 java/lang/MatchException
      // try (113 -> 134): 135 java/lang/MatchException
      // try (202 -> 210): 211 java/lang/MatchException
      // try (225 -> 229): 230 java/lang/MatchException
      // try (228 -> 237): 238 java/lang/MatchException
      // try (234 -> 279): 280 java/lang/MatchException
      // try (242 -> 285): 286 java/lang/MatchException
   }

   private static int f(Object[] var0) {
      pp var5 = (pp)var0[0];
      int var3 = (Integer)var0[1];
      long var1 = (Long)var0[2];
      pp var4 = (pp)var0[3];
      long var6 = ((long)var3 << 48 | var1 << 16 >>> 16) ^ a;
      long var8 = var6 ^ 114878367459952L;
      int var10000 = b<"Þ">(-839810942360875611L, var6);
      int var11 = Double.compare(b<"Þ">(new Object[]{var5, var8}, -835563904507288435L, var6), b<"Þ">(new Object[]{var4, var8}, -835563904507288435L, var6));
      int var10 = var10000;

      try {
         if (var10 == 0) {
            return var11;
         }

         if (var11 != 0) {
            return var11;
         }
      } catch (MatchException var12) {
         throw b<"Þ">(var12, -836457308306155669L, var6);
      }

      return Double.compare(
         b<"º">(b<"e">(var5, -839294208426285040L, var6), -833776096468839895L, var6),
         b<"º">(b<"e">(var4, -839294208426285040L, var6), -833776096468839895L, var6)
      );
   }

   private static double X(Object[] var0) {
      long var1 = (Long)var0[1];
      pp var3 = (pp)var0[0];
      var1 = a ^ var1;
      mz var4 = b<"e">(b<"e">(var3, 7605765047103387079L, var1), 0.5, 0.5, 0.5, 7619450900615339246L, var1);
      double var5 = b<"º">(var4, 7604377142856366319L, var1) * b<"e">(b<"e">(var3, 7617833383117323076L, var1), 7617251441245094689L, var1);
      double var7 = b<"º">(var4, 7618670346549055486L, var1) * b<"e">(b<"e">(var3, 7617833383117323076L, var1), 7617880951216946952L, var1);
      double var9 = b<"º">(var4, 7605509729021773446L, var1) * b<"e">(b<"e">(var3, 7617833383117323076L, var1), 7604319483697343330L, var1);
      return var5 * var5 + var7 * var7 + var9 * var9;
   }

   private static mz O(Object[] var0) {
      na var1 = (na)var0[4];
      wX var5 = (wX)var0[1];
      ah var4 = (ah)var0[0];
      long var6 = (Long)var0[5];
      mz var2 = (mz)var0[2];
      var6 = a ^ var6;
      long var8 = var6 ^ 13826611225263L;
      long var10 = var6 ^ 87881690879202L;
      long var12 = var6 ^ 26182993966066L;
      long var14 = var6 ^ 100543685212508L;
      long var16 = var6 ^ 16582590252425L;

      label69: {
         label83: {
            try {
               switch (b<"S">(-8929237262700900307L, var6)[((Wl)var0[3]).ordinal()]) {
                  case 1:
                     return b<"e">(var4, -8921828655598809137L, var6);
                  case 2:
                     return b<"Þ">(new Object[]{var8, b<"e">(var4, -8930223933240612871L, var6)}, -8930013039835307029L, var6);
                  case 3:
                     return b<"Þ">(new Object[]{b<"e">(var4, -8930223933240612871L, var6), var16, var5, var2}, -8926602368510004835L, var6);
                  case 4:
                     return b<"Þ">(new Object[]{var4, var10, var5, var2, var1}, -8925472178012881305L, var6);
                  case 5:
                     break label69;
                  case 6:
                     break label83;
                  case 7:
                     break;
                  case 8:
                     return b<"Þ">(new Object[]{var4, var5, var2, var14}, -8924509713145836030L, var6);
                  default:
                     throw new MatchException(null, null);
               }
            } catch (MatchException var18) {
               throw b<"Þ">(var18, -8924400718916835543L, var6);
            }

            Object[] var10006 = new Object[]{null, var4, var5, var2, 45.0F};
            var10006[0] = var12;
            return b<"Þ">(var10006, -8930462126535756099L, var6);
         }

         Object[] var20 = new Object[]{null, var4, var5, var2, 75.0F};
         var20[0] = var12;
         return b<"Þ">(var20, -8930462126535756099L, var6);
      }

      Object[] var21 = new Object[]{null, var4, var5, var2, 180.0F};
      var21[0] = var12;
      return b<"Þ">(var21, -8930462126535756099L, var6);
   }

   private static mz e(Object[] var0) {
      ah var1 = (ah)var0[1];
      long var2 = (Long)var0[0];
      var2 = a ^ var2;
      ThreadLocalRandom var4 = ThreadLocalRandom.current();

      mz var10000;
      mz var10001;
      double var10002;
      label27: {
         try {
            var10000 = new mz;
            var10001 = var10000;
            if (b<"º">(b<"e">(var1, -3373249322246187114L, var2), -3380745340572663694L, var2)
               == b<"º">(b<"e">(var1, -3374903925369254495L, var2), -3380745340572663694L, var2)) {
               var10002 = b<"º">(b<"e">(var1, -3373249322246187114L, var2), -3380745340572663694L, var2);
               break label27;
            }
         } catch (MatchException var5) {
            throw b<"Þ">(var5, -3373638801893559775L, var2);
         }

         var10002 = var4.nextDouble(
            b<"º">(b<"e">(var1, -3373249322246187114L, var2), -3380745340572663694L, var2),
            b<"º">(b<"e">(var1, -3374903925369254495L, var2), -3380745340572663694L, var2)
         );
      }

      var10001./* $VF: Unable to resugar constructor */<init>(
         var10002,
         b<"º">(b<"e">(var1, -3373249322246187114L, var2), -3375457893564647581L, var2)
               == b<"º">(b<"e">(var1, -3374903925369254495L, var2), -3375457893564647581L, var2)
            ? b<"º">(b<"e">(var1, -3373249322246187114L, var2), -3375457893564647581L, var2)
            : var4.nextDouble(
               b<"º">(b<"e">(var1, -3373249322246187114L, var2), -3375457893564647581L, var2),
               b<"º">(b<"e">(var1, -3374903925369254495L, var2), -3375457893564647581L, var2)
            ),
         b<"º">(b<"e">(var1, -3373249322246187114L, var2), -3381868574312268261L, var2)
               == b<"º">(b<"e">(var1, -3374903925369254495L, var2), -3381868574312268261L, var2)
            ? b<"º">(b<"e">(var1, -3373249322246187114L, var2), -3381868574312268261L, var2)
            : var4.nextDouble(
               b<"º">(b<"e">(var1, -3373249322246187114L, var2), -3381868574312268261L, var2),
               b<"º">(b<"e">(var1, -3374903925369254495L, var2), -3381868574312268261L, var2)
            )
      );
      return var10000;
   }

   private static mz l(Object[] param0) {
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
      // 0a: lstore 1
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast a/ah
      // 11: astore 4
      // 13: pop
      // 14: getstatic a/S8.a J
      // 17: lload 1
      // 18: lxor
      // 19: lstore 1
      // 1a: lload 1
      // 1b: dup2
      // 1c: ldc2_w 83595957352762
      // 1f: lxor
      // 20: lstore 6
      // 22: pop2
      // 23: ldc2_w 3906973980850382520
      // 26: lload 1
      // 27: invokedynamic Þ (JJ)I bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: istore 8
      // 2e: aload 4
      // 30: iload 8
      // 32: ifne 67
      // 35: ldc2_w 3895524574493145945
      // 38: lload 1
      // 39: invokedynamic e (Ljava/lang/Object;JJ)D bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: dconst_0
      // 3f: ldc2_w 3907359738764748630
      // 42: lload 1
      // 43: invokedynamic Þ (DDJJ)Z bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: ifeq 71
      // 4b: goto 58
      // 4e: ldc2_w 3893483811472545031
      // 51: lload 1
      // 52: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: aload 4
      // 5a: goto 67
      // 5d: ldc2_w 3893483811472545031
      // 60: lload 1
      // 61: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: ldc2_w 3893867767926272176
      // 6a: lload 1
      // 6b: invokedynamic e (Ljava/lang/Object;JJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: areturn
      // 71: lload 6
      // 73: bipush 1
      // 74: anewarray 4
      // 77: dup_x2
      // 78: dup_x2
      // 79: pop
      // 7a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7d: bipush 0
      // 7e: swap
      // 7f: aastore
      // 80: ldc2_w 3907146021675654513
      // 83: lload 1
      // 84: invokedynamic Þ (Ljava/lang/Object;JJ)La/TU; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: astore 9
      // 8b: new a/na
      // 8e: dup
      // 8f: aload 0
      // 90: bipush 3
      // 91: aaload
      // 92: checkcast a/mz
      // 95: aload 0
      // 96: bipush 2
      // 97: aaload
      // 98: checkcast a/wX
      // 9b: ldc2_w 3892902229737703521
      // 9e: lload 1
      // 9f: invokedynamic Þ (Ljava/lang/Object;JJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: ldc2_w 3893253822839446608
      // a7: lload 1
      // a8: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad: aload 9
      // af: ldc2_w 3891251703769545616
      // b2: lload 1
      // b3: invokedynamic e (Ljava/lang/Object;JJ)F bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b8: aload 9
      // ba: ldc2_w 3907999849735385444
      // bd: lload 1
      // be: invokedynamic e (Ljava/lang/Object;JJ)F bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c3: ldc2_w 3891341338253244293
      // c6: lload 1
      // c7: invokedynamic Þ (FFJJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cc: invokespecial a/na.<init> (La/mz;La/mz;)V
      // cf: astore 10
      // d1: aload 4
      // d3: aload 10
      // d5: ldc2_w 3894671722885187089
      // d8: lload 1
      // d9: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // de: areturn
      // try (27 -> 38): 39 java/lang/MatchException
      // try (30 -> 44): 45 java/lang/MatchException
   }

   private static mz G(Object[] var0) {
      na var5 = (na)var0[4];
      wX var3 = (wX)var0[2];
      long var1 = (Long)var0[1];
      mz var4 = (mz)var0[3];
      var1 = a ^ var1;
      long var7 = var1 ^ 80167468140564L;
      long var9 = var1 ^ 10840744994508L;
      int var10000 = b<"Þ">(7448677787875319458L, var1);
      ah var12 = b<"e">(b<"e">((ah)var0[0], 7445715091760579772L, var1), b<"Þ">(var3, 7452644890229790986L, var1), 7445904789049491532L, var1);
      int var11 = var10000;
      ah var13 = b<"Þ">(new Object[]{var7, var12, var4, var5}, 7449577986708954713L, var1);

      try {
         if (var11 == 0) {
            return b<"Þ">(new Object[]{var13, var9, var3, var4}, 7447635160065577688L, var1);
         }

         if (var13 != null) {
            return b<"Þ">(
               new Object[]{
                  b<"e">(var13, b<"e">(b<"Þ">(var3, 7452644890229790986L, var1), -1.0, 7449889599169574490L, var1), 7445904789049491532L, var1),
                  var9,
                  var3,
                  var4
               },
               7447635160065577688L,
               var1
            );
         }
      } catch (MatchException var14) {
         throw b<"Þ">(var14, 7449848908577981548L, var1);
      }

      var13 = var12;
      return b<"Þ">(
         new Object[]{
            b<"e">(var13, b<"e">(b<"Þ">(var3, 7452644890229790986L, var1), -1.0, 7449889599169574490L, var1), 7445904789049491532L, var1), var9, var3, var4
         },
         7447635160065577688L,
         var1
      );
   }

   private static ah m(Object[] param0) {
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
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast a/ah
      // 011: astore 5
      // 013: dup
      // 014: bipush 3
      // 015: aaload
      // 016: checkcast a/na
      // 019: astore 4
      // 01b: pop
      // 01c: getstatic a/S8.a J
      // 01f: lload 2
      // 020: lxor
      // 021: lstore 2
      // 022: ldc2_w 1792464639753242720
      // 025: lload 2
      // 026: invokedynamic Þ (JJ)I bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: istore 6
      // 02d: aload 4
      // 02f: ifnonnull 03e
      // 032: aconst_null
      // 033: areturn
      // 034: ldc2_w 1787981625120340959
      // 037: lload 2
      // 038: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: athrow
      // 03e: ldc2_w 1795710444202727330
      // 041: lload 2
      // 042: invokedynamic S (JJ)La/mx; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: ldc2_w 1795239645016747657
      // 04a: lload 2
      // 04b: invokedynamic e (Ljava/lang/Object;JJ)La/z1; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: ldc2_w 1792687635683297378
      // 053: lload 2
      // 054: invokedynamic e (Ljava/lang/Object;JJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: astore 7
      // 05b: aload 4
      // 05d: aload 7
      // 05f: ldc2_w 1791456182049330009
      // 062: lload 2
      // 063: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: astore 8
      // 06a: aload 7
      // 06c: aload 8
      // 06e: ldc2_w 1792393670661632648
      // 071: lload 2
      // 072: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: ldc2_w 1791584383804554393
      // 07a: lload 2
      // 07b: invokedynamic e (Ljava/lang/Object;JJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: astore 9
      // 082: new a/na
      // 085: dup
      // 086: aload 0
      // 087: bipush 2
      // 088: aaload
      // 089: checkcast a/mz
      // 08c: aload 4
      // 08e: ldc2_w 1793894540104032958
      // 091: lload 2
      // 092: invokedynamic e (Ljava/lang/Object;JJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: invokespecial a/na.<init> (La/mz;La/mz;)V
      // 09a: astore 10
      // 09c: aload 5
      // 09e: ldc2_w 1793967388327132585
      // 0a1: lload 2
      // 0a2: invokedynamic e (Ljava/lang/Object;JJ)La/PF; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: aload 10
      // 0a9: ldc2_w 1791836094020778107
      // 0ac: lload 2
      // 0ad: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: astore 11
      // 0b4: aload 11
      // 0b6: iload 6
      // 0b8: ifne 0f0
      // 0bb: ifnonnull 0d7
      // 0be: goto 0cb
      // 0c1: ldc2_w 1787981625120340959
      // 0c4: lload 2
      // 0c5: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: athrow
      // 0cb: aconst_null
      // 0cc: areturn
      // 0cd: ldc2_w 1787981625120340959
      // 0d0: lload 2
      // 0d1: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: athrow
      // 0d7: aload 7
      // 0d9: aload 9
      // 0db: ldc2_w 2.0
      // 0de: ldc2_w 1788020116551059945
      // 0e1: lload 2
      // 0e2: invokedynamic e (Ljava/lang/Object;DJJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: ldc2_w 1792059636216607399
      // 0ea: lload 2
      // 0eb: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: astore 12
      // 0f2: new a/W5
      // 0f5: dup
      // 0f6: aload 11
      // 0f8: ldc2_w 1795648398960740748
      // 0fb: lload 2
      // 0fc: invokedynamic º (Ljava/lang/Object;JJ)D bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: aload 7
      // 103: ldc2_w 1790660637598924445
      // 106: lload 2
      // 107: invokedynamic º (Ljava/lang/Object;JJ)D bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: ldc2_w 2.0
      // 10f: dsub
      // 110: aload 11
      // 112: ldc2_w 1796780952913885157
      // 115: lload 2
      // 116: invokedynamic º (Ljava/lang/Object;JJ)D bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: aload 12
      // 11d: ldc2_w 1795648398960740748
      // 120: lload 2
      // 121: invokedynamic º (Ljava/lang/Object;JJ)D bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: aload 7
      // 128: ldc2_w 1790660637598924445
      // 12b: lload 2
      // 12c: invokedynamic º (Ljava/lang/Object;JJ)D bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: dconst_1
      // 132: dadd
      // 133: aload 12
      // 135: ldc2_w 1796780952913885157
      // 138: lload 2
      // 139: invokedynamic º (Ljava/lang/Object;JJ)D bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: invokespecial a/W5.<init> (DDDDDD)V
      // 141: astore 13
      // 143: aload 5
      // 145: aload 13
      // 147: ldc2_w 1792551468304564776
      // 14a: lload 2
      // 14b: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)La/ah; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: astore 14
      // 152: aload 14
      // 154: ldc2_w 1790162999642740097
      // 157: lload 2
      // 158: invokedynamic e (Ljava/lang/Object;JJ)D bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: ldc2_w 1.0E-4
      // 160: dcmpg
      // 161: ifge 172
      // 164: aconst_null
      // 165: goto 174
      // 168: ldc2_w 1787981625120340959
      // 16b: lload 2
      // 16c: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: athrow
      // 172: aload 14
      // 174: areturn
      // try (26 -> 30): 30 java/lang/MatchException
      // try (80 -> 84): 85 java/lang/MatchException
      // try (83 -> 91): 91 java/lang/MatchException
      // try (143 -> 152): 152 java/lang/MatchException
   }

   private static mz F(Object[] var0) {
      wX var2 = (wX)var0[2];
      mz var3 = (mz)var0[3];
      float var1 = (Float)var0[4];
      long var5 = (Long)var0[0];
      var5 = a ^ var5;
      long var7 = var5 ^ 60008922142153L;
      long var9 = var5 ^ 110529200693092L;
      long var11 = var5 ^ 90029866828252L;
      int var10000 = b<"Þ">(18934579820548291L, var5);
      ah var14 = b<"e">((ah)var0[1], 19182427748295596L, var5);
      int var13 = var10000;

      try {
         if (!b<"Þ">(new Object[]{var9}, 34269791365504404L, var5)) {
            return b<"Þ">(new Object[]{var14, var11, var2, var3}, 21119993740621256L, var5);
         }
      } catch (MatchException var17) {
         throw b<"Þ">(var17, 32499507415819132L, var5);
      }

      Object[] var10006 = new Object[]{null, null, null, null, var7};
      var10006[3] = var1;
      var10006[2] = var3;
      var10006[1] = var2;
      var10006[0] = var14;
      mz var15 = b<"Þ">(var10006, 21486723551159936L, var5);

      try {
         if (var13 != 0) {
            return var15;
         }

         if (var15 != null) {
            return var15;
         }
      } catch (MatchException var16) {
         throw b<"Þ">(var16, 32499507415819132L, var5);
      }

      return b<"Þ">(new Object[]{var14, var11, var2, var3}, 21119993740621256L, var5);
   }

   private static mz t(Object[] param0) {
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
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast a/mz
      // 012: astore 1
      // 013: dup
      // 014: bipush 4
      // 015: aaload
      // 016: checkcast java/lang/Long
      // 019: invokevirtual java/lang/Long.longValue ()J
      // 01c: lstore 2
      // 01d: dup
      // 01e: bipush 0
      // 01f: aaload
      // 020: checkcast a/ah
      // 023: astore 6
      // 025: pop
      // 026: getstatic a/S8.a J
      // 029: lload 2
      // 02a: lxor
      // 02b: lstore 2
      // 02c: lload 2
      // 02d: dup2
      // 02e: ldc2_w 15270276482369
      // 031: lxor
      // 032: lstore 7
      // 034: dup2
      // 035: ldc2_w 134365178118407
      // 038: lxor
      // 039: lstore 9
      // 03b: dup2
      // 03c: ldc2_w 137731455354759
      // 03f: lxor
      // 040: lstore 11
      // 042: pop2
      // 043: ldc2_w -6764086199118177316
      // 046: lload 2
      // 047: invokedynamic Þ (JJ)I bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: istore 13
      // 04e: aload 6
      // 050: iload 13
      // 052: ifeq 087
      // 055: ldc2_w -6765873920052531380
      // 058: lload 2
      // 059: invokedynamic e (Ljava/lang/Object;JJ)D bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: dconst_0
      // 05f: ldc2_w -6760785361536027837
      // 062: lload 2
      // 063: invokedynamic Þ (DDJJ)Z bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: ifeq 091
      // 06b: goto 078
      // 06e: ldc2_w -6765240517911805678
      // 071: lload 2
      // 072: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: athrow
      // 078: aload 6
      // 07a: goto 087
      // 07d: ldc2_w -6765240517911805678
      // 080: lload 2
      // 081: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: athrow
      // 087: ldc2_w -6765344073129581403
      // 08a: lload 2
      // 08b: invokedynamic e (Ljava/lang/Object;JJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: areturn
      // 091: ldc2_w -6762573317785703057
      // 094: lload 2
      // 095: invokedynamic S (JJ)La/mx; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: ldc2_w -6763035870693206972
      // 09d: lload 2
      // 09e: invokedynamic e (Ljava/lang/Object;JJ)La/z1; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: ldc2_w -6760915372818423097
      // 0a6: lload 2
      // 0a7: invokedynamic e (Ljava/lang/Object;JJ)F bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: ldc2_w -6763142378359107964
      // 0af: lload 2
      // 0b0: invokedynamic Þ (FJJ)F bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: fstore 14
      // 0b7: fload 14
      // 0b9: fload 5
      // 0bb: fadd
      // 0bc: ldc2_w -6763142378359107964
      // 0bf: lload 2
      // 0c0: invokedynamic Þ (FJJ)F bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: fstore 15
      // 0c7: fload 14
      // 0c9: fload 5
      // 0cb: fsub
      // 0cc: ldc2_w -6763142378359107964
      // 0cf: lload 2
      // 0d0: invokedynamic Þ (FJJ)F bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: fstore 16
      // 0d7: aload 1
      // 0d8: aload 0
      // 0d9: bipush 1
      // 0da: aaload
      // 0db: checkcast a/wX
      // 0de: ldc2_w -6768001486991385484
      // 0e1: lload 2
      // 0e2: invokedynamic Þ (Ljava/lang/Object;JJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: ldc2_w -6768071539553122235
      // 0ea: lload 2
      // 0eb: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: astore 17
      // 0f2: aload 6
      // 0f4: ldc2_w -6762060752457103516
      // 0f7: lload 2
      // 0f8: invokedynamic e (Ljava/lang/Object;JJ)La/PF; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: astore 18
      // 0ff: aload 17
      // 101: new a/mz
      // 104: dup
      // 105: dconst_0
      // 106: dconst_0
      // 107: dconst_1
      // 108: invokespecial a/mz.<init> (DDD)V
      // 10b: fload 15
      // 10d: ldc_w 0.017453292
      // 110: fmul
      // 111: ldc2_w -6760243412177782354
      // 114: lload 2
      // 115: invokedynamic e (Ljava/lang/Object;FJJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: new a/mz
      // 11d: dup
      // 11e: dconst_0
      // 11f: dconst_1
      // 120: dconst_0
      // 121: invokespecial a/mz.<init> (DDD)V
      // 124: ldc2_w -6762394529822709121
      // 127: lload 2
      // 128: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)La/PF; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: astore 19
      // 12f: aload 17
      // 131: new a/mz
      // 134: dup
      // 135: dconst_0
      // 136: dconst_0
      // 137: dconst_1
      // 138: invokespecial a/mz.<init> (DDD)V
      // 13b: fload 16
      // 13d: ldc_w 0.017453292
      // 140: fmul
      // 141: ldc2_w -6760243412177782354
      // 144: lload 2
      // 145: invokedynamic e (Ljava/lang/Object;FJJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: new a/mz
      // 14d: dup
      // 14e: dconst_0
      // 14f: dconst_1
      // 150: dconst_0
      // 151: invokespecial a/mz.<init> (DDD)V
      // 154: ldc2_w -6762394529822709121
      // 157: lload 2
      // 158: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)La/PF; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: astore 20
      // 15f: lload 9
      // 161: aload 6
      // 163: aload 18
      // 165: aload 19
      // 167: ldc2_w -6763289514023511611
      // 16a: lload 2
      // 16b: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)La/na; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: bipush 3
      // 171: anewarray 4
      // 174: dup_x1
      // 175: swap
      // 176: bipush 2
      // 177: swap
      // 178: aastore
      // 179: dup_x1
      // 17a: swap
      // 17b: bipush 1
      // 17c: swap
      // 17d: aastore
      // 17e: dup_x2
      // 17f: dup_x2
      // 180: pop
      // 181: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 184: bipush 0
      // 185: swap
      // 186: aastore
      // 187: ldc2_w -6765556984876786350
      // 18a: lload 2
      // 18b: invokedynamic Þ (Ljava/lang/Object;JJ)La/CZ; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: astore 21
      // 192: lload 9
      // 194: aload 6
      // 196: aload 18
      // 198: aload 20
      // 19a: ldc2_w -6763289514023511611
      // 19d: lload 2
      // 19e: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)La/na; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: bipush 3
      // 1a4: anewarray 4
      // 1a7: dup_x1
      // 1a8: swap
      // 1a9: bipush 2
      // 1aa: swap
      // 1ab: aastore
      // 1ac: dup_x1
      // 1ad: swap
      // 1ae: bipush 1
      // 1af: swap
      // 1b0: aastore
      // 1b1: dup_x2
      // 1b2: dup_x2
      // 1b3: pop
      // 1b4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b7: bipush 0
      // 1b8: swap
      // 1b9: aastore
      // 1ba: ldc2_w -6765556984876786350
      // 1bd: lload 2
      // 1be: invokedynamic Þ (Ljava/lang/Object;JJ)La/CZ; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: astore 22
      // 1c5: aload 21
      // 1c7: iload 13
      // 1c9: ifeq 214
      // 1cc: ifnonnull 212
      // 1cf: goto 1dc
      // 1d2: ldc2_w -6765240517911805678
      // 1d5: lload 2
      // 1d6: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: athrow
      // 1dc: aload 22
      // 1de: lconst_1
      // 1df: lload 2
      // 1e0: lcmp
      // 1e1: ifgt 214
      // 1e4: iload 13
      // 1e6: ifeq 214
      // 1e9: goto 1f6
      // 1ec: ldc2_w -6765240517911805678
      // 1ef: lload 2
      // 1f0: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f5: athrow
      // 1f6: ifnonnull 212
      // 1f9: goto 206
      // 1fc: ldc2_w -6765240517911805678
      // 1ff: lload 2
      // 200: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 205: athrow
      // 206: aconst_null
      // 207: areturn
      // 208: ldc2_w -6765240517911805678
      // 20b: lload 2
      // 20c: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 211: athrow
      // 212: aload 21
      // 214: iload 13
      // 216: ifeq 239
      // 219: ifnonnull 237
      // 21c: goto 229
      // 21f: ldc2_w -6765240517911805678
      // 222: lload 2
      // 223: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 228: athrow
      // 229: aconst_null
      // 22a: goto 266
      // 22d: ldc2_w -6765240517911805678
      // 230: lload 2
      // 231: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 236: athrow
      // 237: aload 21
      // 239: fload 15
      // 23b: lload 11
      // 23d: aload 1
      // 23e: bipush 4
      // 23f: anewarray 4
      // 242: dup_x1
      // 243: swap
      // 244: bipush 3
      // 245: swap
      // 246: aastore
      // 247: dup_x2
      // 248: dup_x2
      // 249: pop
      // 24a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 24d: bipush 2
      // 24e: swap
      // 24f: aastore
      // 250: dup_x1
      // 251: swap
      // 252: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 255: bipush 1
      // 256: swap
      // 257: aastore
      // 258: dup_x1
      // 259: swap
      // 25a: bipush 0
      // 25b: swap
      // 25c: aastore
      // 25d: ldc2_w -6766722112247620014
      // 260: lload 2
      // 261: invokedynamic Þ (Ljava/lang/Object;JJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 266: astore 23
      // 268: aload 22
      // 26a: iload 13
      // 26c: ifeq 28f
      // 26f: ifnonnull 28d
      // 272: goto 27f
      // 275: ldc2_w -6765240517911805678
      // 278: lload 2
      // 279: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27e: athrow
      // 27f: aconst_null
      // 280: goto 2bc
      // 283: ldc2_w -6765240517911805678
      // 286: lload 2
      // 287: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28c: athrow
      // 28d: aload 22
      // 28f: fload 16
      // 291: lload 11
      // 293: aload 1
      // 294: bipush 4
      // 295: anewarray 4
      // 298: dup_x1
      // 299: swap
      // 29a: bipush 3
      // 29b: swap
      // 29c: aastore
      // 29d: dup_x2
      // 29e: dup_x2
      // 29f: pop
      // 2a0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2a3: bipush 2
      // 2a4: swap
      // 2a5: aastore
      // 2a6: dup_x1
      // 2a7: swap
      // 2a8: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2ab: bipush 1
      // 2ac: swap
      // 2ad: aastore
      // 2ae: dup_x1
      // 2af: swap
      // 2b0: bipush 0
      // 2b1: swap
      // 2b2: aastore
      // 2b3: ldc2_w -6766722112247620014
      // 2b6: lload 2
      // 2b7: invokedynamic Þ (Ljava/lang/Object;JJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bc: astore 24
      // 2be: aload 23
      // 2c0: iload 13
      // 2c2: ifeq 2e7
      // 2c5: ifnonnull 2e5
      // 2c8: goto 2d5
      // 2cb: ldc2_w -6765240517911805678
      // 2ce: lload 2
      // 2cf: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d4: athrow
      // 2d5: ldc_w 3.4028235E38
      // 2d8: goto 314
      // 2db: ldc2_w -6765240517911805678
      // 2de: lload 2
      // 2df: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e4: athrow
      // 2e5: aload 23
      // 2e7: fload 15
      // 2e9: aload 1
      // 2ea: lload 7
      // 2ec: bipush 4
      // 2ed: anewarray 4
      // 2f0: dup_x2
      // 2f1: dup_x2
      // 2f2: pop
      // 2f3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2f6: bipush 3
      // 2f7: swap
      // 2f8: aastore
      // 2f9: dup_x1
      // 2fa: swap
      // 2fb: bipush 2
      // 2fc: swap
      // 2fd: aastore
      // 2fe: dup_x1
      // 2ff: swap
      // 300: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 303: bipush 1
      // 304: swap
      // 305: aastore
      // 306: dup_x1
      // 307: swap
      // 308: bipush 0
      // 309: swap
      // 30a: aastore
      // 30b: ldc2_w -6761962212780349108
      // 30e: lload 2
      // 30f: invokedynamic Þ (Ljava/lang/Object;JJ)F bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 314: fstore 25
      // 316: aload 24
      // 318: iload 13
      // 31a: ifeq 33f
      // 31d: ifnonnull 33d
      // 320: goto 32d
      // 323: ldc2_w -6765240517911805678
      // 326: lload 2
      // 327: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32c: athrow
      // 32d: ldc_w 3.4028235E38
      // 330: goto 36c
      // 333: ldc2_w -6765240517911805678
      // 336: lload 2
      // 337: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33c: athrow
      // 33d: aload 24
      // 33f: fload 16
      // 341: aload 1
      // 342: lload 7
      // 344: bipush 4
      // 345: anewarray 4
      // 348: dup_x2
      // 349: dup_x2
      // 34a: pop
      // 34b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 34e: bipush 3
      // 34f: swap
      // 350: aastore
      // 351: dup_x1
      // 352: swap
      // 353: bipush 2
      // 354: swap
      // 355: aastore
      // 356: dup_x1
      // 357: swap
      // 358: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 35b: bipush 1
      // 35c: swap
      // 35d: aastore
      // 35e: dup_x1
      // 35f: swap
      // 360: bipush 0
      // 361: swap
      // 362: aastore
      // 363: ldc2_w -6761962212780349108
      // 366: lload 2
      // 367: invokedynamic Þ (Ljava/lang/Object;JJ)F bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36c: fstore 26
      // 36e: fload 25
      // 370: f2d
      // 371: ldc2_w 5.0
      // 374: iload 13
      // 376: ifeq 41d
      // 379: dcmpg
      // 37a: ifgt 417
      // 37d: goto 38a
      // 380: ldc2_w -6765240517911805678
      // 383: lload 2
      // 384: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 389: athrow
      // 38a: fload 26
      // 38c: f2d
      // 38d: ldc2_w 5.0
      // 390: dcmpg
      // 391: dup
      // 392: istore 27
      // 394: iload 13
      // 396: ifeq 3e3
      // 399: ifgt 3c6
      // 39c: goto 3a9
      // 39f: ldc2_w -6765240517911805678
      // 3a2: lload 2
      // 3a3: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a8: athrow
      // 3a9: iload 27
      // 3ab: sipush 11461
      // 3ae: ldc2_w 3632227124998958069
      // 3b1: lload 2
      // 3b2: lxor
      // 3b3: invokedynamic o (IJ)I bsm=a/S8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b8: ixor
      // 3b9: istore 28
      // 3bb: iload 13
      // 3bd: lload 2
      // 3be: lconst_1
      // 3bf: lcmp
      // 3c0: iflt 507
      // 3c3: ifne 4f4
      // 3c6: iload 27
      // 3c8: sipush 1353
      // 3cb: ldc2_w 3756184392689730175
      // 3ce: lload 2
      // 3cf: lxor
      // 3d0: invokedynamic o (IJ)I bsm=a/S8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d5: ixor
      // 3d6: goto 3e3
      // 3d9: ldc2_w -6765240517911805678
      // 3dc: lload 2
      // 3dd: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e2: athrow
      // 3e3: istore 28
      // 3e5: iload 13
      // 3e7: lconst_1
      // 3e8: lload 2
      // 3e9: lcmp
      // 3ea: ifge 507
      // 3ed: ifne 4f4
      // 3f0: fload 25
      // 3f2: fload 26
      // 3f4: fcmpg
      // 3f5: ifge 414
      // 3f8: goto 405
      // 3fb: ldc2_w -6765240517911805678
      // 3fe: lload 2
      // 3ff: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 404: athrow
      // 405: aload 23
      // 407: goto 416
      // 40a: ldc2_w -6765240517911805678
      // 40d: lload 2
      // 40e: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 413: athrow
      // 414: aload 24
      // 416: areturn
      // 417: fload 25
      // 419: f2d
      // 41a: ldc2_w 5.0
      // 41d: dcmpg
      // 41e: dup
      // 41f: istore 27
      // 421: iload 13
      // 423: ifeq 472
      // 426: ifgt 455
      // 429: goto 436
      // 42c: ldc2_w -6765240517911805678
      // 42f: lload 2
      // 430: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 435: athrow
      // 436: iload 27
      // 438: sipush 22110
      // 43b: ldc2_w 626759530400780649
      // 43e: lload 2
      // 43f: lxor
      // 440: invokedynamic o (IJ)I bsm=a/S8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 445: ixor
      // 446: istore 28
      // 448: iload 13
      // 44a: lload 2
      // 44b: ldc2_w -764936280972314613
      // 44e: lcmp
      // 44f: ifle 507
      // 452: ifne 4f4
      // 455: iload 27
      // 457: sipush 5652
      // 45a: ldc2_w 3302315377114665248
      // 45d: lload 2
      // 45e: lxor
      // 45f: invokedynamic o (IJ)I bsm=a/S8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 464: ixor
      // 465: goto 472
      // 468: ldc2_w -6765240517911805678
      // 46b: lload 2
      // 46c: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 471: athrow
      // 472: istore 28
      // 474: iload 13
      // 476: lload 2
      // 477: lconst_0
      // 478: lcmp
      // 479: ifle 507
      // 47c: ifne 4f4
      // 47f: aload 23
      // 481: areturn
      // 482: ldc2_w -6765240517911805678
      // 485: lload 2
      // 486: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48b: athrow
      // 48c: fload 26
      // 48e: f2d
      // 48f: ldc2_w 5.0
      // 492: dcmpg
      // 493: lconst_1
      // 494: lload 2
      // 495: lcmp
      // 496: ifge 4ea
      // 499: dup
      // 49a: iload 13
      // 49c: ifeq 4e5
      // 49f: istore 27
      // 4a1: lload 2
      // 4a2: ldc2_w 6135214480287483870
      // 4a5: lcmp
      // 4a6: ifge 4cb
      // 4a9: ifgt 4c9
      // 4ac: iload 27
      // 4ae: sipush 7169
      // 4b1: ldc2_w 303481916059343668
      // 4b4: lload 2
      // 4b5: lconst_1
      // 4b6: lcmp
      // 4b7: ifle 501
      // 4ba: lload 2
      // 4bb: lxor
      // 4bc: invokedynamic o (IJ)I bsm=a/S8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c1: ixor
      // 4c2: istore 28
      // 4c4: iload 13
      // 4c6: ifne 4f4
      // 4c9: iload 27
      // 4cb: sipush 12130
      // 4ce: ldc2_w 5737543707654973523
      // 4d1: lload 2
      // 4d2: lxor
      // 4d3: invokedynamic o (IJ)I bsm=a/S8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d8: goto 4e5
      // 4db: ldc2_w -6765240517911805678
      // 4de: lload 2
      // 4df: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e4: athrow
      // 4e5: ixor
      // 4e6: istore 28
      // 4e8: iload 13
      // 4ea: ifne 4f4
      // 4ed: aload 24
      // 4ef: goto 4f3
      // 4f2: aconst_null
      // 4f3: areturn
      // 4f4: iload 28
      // 4f6: iload 27
      // 4f8: ixor
      // 4f9: sipush 11461
      // 4fc: ldc2_w 3632227124998958069
      // 4ff: lload 2
      // 500: lxor
      // 501: invokedynamic o (IJ)I bsm=a/S8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 506: ixor
      // 507: tableswitch 37 0 5 -279 -123 -26 -136 -240 -21
      // 52c: aconst_null
      // 52d: athrow
      // try (46 -> 57): 58 java/lang/MatchException
      // try (49 -> 63): 64 java/lang/MatchException
      // try (222 -> 226): 227 java/lang/MatchException
      // try (225 -> 238): 239 java/lang/MatchException
      // try (231 -> 244): 245 java/lang/MatchException
      // try (243 -> 251): 251 java/lang/MatchException
      // try (256 -> 259): 260 java/lang/MatchException
      // try (258 -> 266): 266 java/lang/MatchException
      // try (303 -> 307): 308 java/lang/MatchException
      // try (306 -> 314): 314 java/lang/MatchException
      // try (351 -> 355): 356 java/lang/MatchException
      // try (354 -> 362): 362 java/lang/MatchException
      // try (399 -> 403): 404 java/lang/MatchException
      // try (402 -> 410): 410 java/lang/MatchException
      // try (447 -> 454): 455 java/lang/MatchException
      // try (465 -> 468): 469 java/lang/MatchException
      // try (481 -> 494): 495 java/lang/MatchException
      // try (500 -> 510): 511 java/lang/MatchException
      // try (506 -> 517): 517 java/lang/MatchException
      // try (529 -> 532): 533 java/lang/MatchException
      // try (545 -> 558): 559 java/lang/MatchException
      // try (564 -> 572): 572 java/lang/MatchException
      // try (605 -> 613): 614 java/lang/MatchException
   }

   private static CZ V(Object[] var0) {
      long var3 = (Long)var0[0];
      na var2 = (na)var0[2];
      var3 = a ^ var3;

      try {
         try {
            if (var2 == null) {
               return null;
            }
         } catch (RuntimeException var6) {
            throw b<"Þ">(var6, -7728957036080154702L, var3);
         }

         return b<"e">((ah)var0[1], var2, -7744914991145503028L, var3);
      } catch (RuntimeException var7) {
         return null;
      }
   }

   private static mz w(Object[] param0) {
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
      // 004: checkcast a/CZ
      // 007: astore 2
      // 008: dup
      // 009: bipush 3
      // 00a: aaload
      // 00b: checkcast a/mz
      // 00e: astore 1
      // 00f: dup
      // 010: bipush 1
      // 011: aaload
      // 012: checkcast java/lang/Float
      // 015: invokevirtual java/lang/Float.floatValue ()F
      // 018: fstore 5
      // 01a: dup
      // 01b: bipush 2
      // 01c: aaload
      // 01d: checkcast java/lang/Long
      // 020: invokevirtual java/lang/Long.longValue ()J
      // 023: lstore 3
      // 024: pop
      // 025: getstatic a/S8.a J
      // 028: lload 3
      // 029: lxor
      // 02a: lstore 3
      // 02b: ldc2_w 5912398591487935117
      // 02e: lload 3
      // 02f: invokedynamic Þ (JJ)I bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: aload 2
      // 035: ldc2_w 5923650323692296969
      // 038: lload 3
      // 039: invokedynamic e (Ljava/lang/Object;JJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: aload 1
      // 03f: ldc2_w 5923023690855463013
      // 042: lload 3
      // 043: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: ldc2_w 5924834836892168022
      // 04b: lload 3
      // 04c: invokedynamic Þ (Ljava/lang/Object;JJ)La/TU; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: ldc2_w 5911346400375772497
      // 054: lload 3
      // 055: invokedynamic e (Ljava/lang/Object;JJ)F bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: fstore 7
      // 05c: aload 2
      // 05d: ldc2_w 5925744497567554152
      // 060: lload 3
      // 061: invokedynamic e (Ljava/lang/Object;JJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: aload 1
      // 067: ldc2_w 5923023690855463013
      // 06a: lload 3
      // 06b: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: ldc2_w 5924834836892168022
      // 073: lload 3
      // 074: invokedynamic Þ (Ljava/lang/Object;JJ)La/TU; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: ldc2_w 5911346400375772497
      // 07c: lload 3
      // 07d: invokedynamic e (Ljava/lang/Object;JJ)F bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: fstore 8
      // 084: fload 8
      // 086: fload 7
      // 088: fsub
      // 089: ldc2_w 5909929663956467364
      // 08c: lload 3
      // 08d: invokedynamic Þ (FJJ)F bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: fstore 9
      // 094: istore 6
      // 096: fload 5
      // 098: fload 7
      // 09a: fsub
      // 09b: ldc2_w 5909929663956467364
      // 09e: lload 3
      // 09f: invokedynamic Þ (FJJ)F bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: fstore 10
      // 0a6: fload 9
      // 0a8: iload 6
      // 0aa: ifne 0d1
      // 0ad: fconst_0
      // 0ae: fcmpl
      // 0af: ifeq 0d4
      // 0b2: goto 0bf
      // 0b5: ldc2_w 5925960814864462130
      // 0b8: lload 3
      // 0b9: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: fload 10
      // 0c1: fload 9
      // 0c3: fdiv
      // 0c4: goto 0d1
      // 0c7: ldc2_w 5925960814864462130
      // 0ca: lload 3
      // 0cb: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: athrow
      // 0d1: goto 0d5
      // 0d4: fconst_0
      // 0d5: fstore 11
      // 0d7: aload 2
      // 0d8: ldc2_w 5923650323692296969
      // 0db: lload 3
      // 0dc: invokedynamic e (Ljava/lang/Object;JJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: aload 2
      // 0e2: ldc2_w 5923179508658607106
      // 0e5: lload 3
      // 0e6: invokedynamic e (Ljava/lang/Object;JJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: fload 11
      // 0ed: fconst_0
      // 0ee: fconst_1
      // 0ef: ldc2_w 5910290597578960701
      // 0f2: lload 3
      // 0f3: invokedynamic Þ (FFFJJ)F bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: f2d
      // 0f9: ldc2_w 5925964104872166148
      // 0fc: lload 3
      // 0fd: invokedynamic e (Ljava/lang/Object;DJJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: ldc2_w 5923287498286037066
      // 105: lload 3
      // 106: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: areturn
      // try (76 -> 82): 83 java/lang/MatchException
      // try (79 -> 90): 91 java/lang/MatchException
   }

   private static float Q(Object[] var0) {
      float var2 = (Float)var0[1];
      long var3 = (Long)var0[3];
      var3 = a ^ var3;
      return Math.abs(
         b<"Þ">(
            b<"e">(b<"Þ">(b<"e">((mz)var0[0], (mz)var0[2], 1221810362651179683L, var3), 1224782577664945552L, var3), 1211224879197706135L, var3) - var2,
            1207590394774453346L,
            var3
         )
      );
   }

   private static mz f(Object[] var0) {
      long var4 = (Long)var0[3];
      wX var2 = (wX)var0[1];
      mz var1 = (mz)var0[2];
      var4 = a ^ var4;
      long var6 = var4 ^ 44148087805386L;
      long var8 = var4 ^ 32161328696178L;
      int var10000 = b<"Þ">(-3824391403328955795L, var4);
      ah var11 = b<"e">((ah)var0[0], -3825127348341823230L, var4);
      int var10 = var10000;

      try {
         if (!b<"Þ">(new Object[]{var6}, -3830438407843621062L, var4)) {
            return b<"Þ">(new Object[]{var11, var8, var2, var1}, -3826577386196385946L, var4);
         }
      } catch (MatchException var24) {
         throw b<"Þ">(var24, -3828839783941215790L, var4);
      }

      mz var12 = b<"e">(
         b<"e">(b<"e">(b<"S">(-3826176826571733585L, var4), -3826672502350922620L, var4), -3824133635937232273L, var4),
         b<"Þ">(var2, -3831708315476986700L, var4),
         -3831778385352974203L,
         var4
      );
      mz var13 = null;
      double var14 = Double.NEGATIVE_INFINITY;
      mz[] var16 = b<"e">(var11, -3823993485823137644L, var4);
      int var17 = var16.length;
      int var18 = 0;

      while (true) {
         if (var18 < var17) {
            if (0L > var4) {
               return b<"Þ">(var16, -3826577386196385946L, var4);
            }

            mz var19 = var16[var18];
            if (var10 != 0) {
               break;
            }

            double var20 = b<"e">(var19, var12, -3827555795570676146L, var4);

            label61: {
               label60: {
                  label59: {
                     try {
                        var10000 = var10;
                        if (0L >= var4) {
                           break label61;
                        }

                        if (var10 != 0) {
                           break label60;
                        }

                        if (!(var20 > var14)) {
                           break label59;
                        }
                     } catch (MatchException var23) {
                        throw b<"Þ">(var23, -3828839783941215790L, var4);
                     }

                     var13 = var19;
                     var14 = var20;
                  }

                  var18++;
               }

               var10000 = var10;
            }

            if (var10000 == 0) {
               continue;
            }
         }

         try {
            if (1L <= var4) {
               if (var10 != 0) {
                  return var13;
               }

               if (var13 != null) {
                  return var13;
               }
            }
            break;
         } catch (MatchException var22) {
            throw b<"Þ">(var22, -3828839783941215790L, var4);
         }
      }

      return b<"Þ">(new Object[]{var11, var8, var2, var1}, -3826577386196385946L, var4);
   }

   private static boolean P(Object[] param0) {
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
      // 00b: pop
      // 00c: getstatic a/S8.a J
      // 00f: lload 1
      // 010: lxor
      // 011: lstore 1
      // 012: ldc2_w -1689851077392723599
      // 015: lload 1
      // 016: invokedynamic Þ (JJ)I bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b: istore 3
      // 01c: ldc2_w -1690026952588826686
      // 01f: lload 1
      // 020: invokedynamic S (JJ)La/mx; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 025: ldc2_w -1690665564871516439
      // 028: lload 1
      // 029: invokedynamic e (Ljava/lang/Object;JJ)La/z1; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: ldc2_w -1677238540911513956
      // 031: lload 1
      // 032: invokedynamic e (Ljava/lang/Object;JJ)La/CE_; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: ldc2_w -1675912860948536279
      // 03a: lload 1
      // 03b: invokedynamic e (Ljava/lang/Object;JJ)Z bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: iload 3
      // 041: ifeq 124
      // 044: ifne 123
      // 047: goto 054
      // 04a: ldc2_w -1679742043849765953
      // 04d: lload 1
      // 04e: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: athrow
      // 054: ldc2_w -1690026952588826686
      // 057: lload 1
      // 058: invokedynamic S (JJ)La/mx; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: ldc2_w -1690665564871516439
      // 060: lload 1
      // 061: invokedynamic e (Ljava/lang/Object;JJ)La/z1; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: ldc2_w -1677238540911513956
      // 069: lload 1
      // 06a: invokedynamic e (Ljava/lang/Object;JJ)La/CE_; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: ldc2_w -1675587982830286780
      // 072: lload 1
      // 073: invokedynamic e (Ljava/lang/Object;JJ)Z bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: iload 3
      // 079: ifeq 124
      // 07c: goto 089
      // 07f: ldc2_w -1679742043849765953
      // 082: lload 1
      // 083: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: athrow
      // 089: ifne 123
      // 08c: goto 099
      // 08f: ldc2_w -1679742043849765953
      // 092: lload 1
      // 093: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: athrow
      // 099: ldc2_w -1690026952588826686
      // 09c: lload 1
      // 09d: invokedynamic S (JJ)La/mx; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: ldc2_w -1690665564871516439
      // 0a5: lload 1
      // 0a6: invokedynamic e (Ljava/lang/Object;JJ)La/z1; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: ldc2_w -1677238540911513956
      // 0ae: lload 1
      // 0af: invokedynamic e (Ljava/lang/Object;JJ)La/CE_; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: ldc2_w -1689700662502125365
      // 0b7: lload 1
      // 0b8: invokedynamic e (Ljava/lang/Object;JJ)Z bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: iload 3
      // 0be: ifeq 124
      // 0c1: goto 0ce
      // 0c4: ldc2_w -1679742043849765953
      // 0c7: lload 1
      // 0c8: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: athrow
      // 0ce: ifne 123
      // 0d1: goto 0de
      // 0d4: ldc2_w -1679742043849765953
      // 0d7: lload 1
      // 0d8: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: athrow
      // 0de: ldc2_w -1690026952588826686
      // 0e1: lload 1
      // 0e2: invokedynamic S (JJ)La/mx; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: ldc2_w -1690665564871516439
      // 0ea: lload 1
      // 0eb: invokedynamic e (Ljava/lang/Object;JJ)La/z1; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: ldc2_w -1677238540911513956
      // 0f3: lload 1
      // 0f4: invokedynamic e (Ljava/lang/Object;JJ)La/CE_; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: ldc2_w -1692768594697732191
      // 0fc: lload 1
      // 0fd: invokedynamic e (Ljava/lang/Object;JJ)Z bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: iload 3
      // 103: ifeq 124
      // 106: goto 113
      // 109: ldc2_w -1679742043849765953
      // 10c: lload 1
      // 10d: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: athrow
      // 113: ifeq 127
      // 116: goto 123
      // 119: ldc2_w -1679742043849765953
      // 11c: lload 1
      // 11d: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: athrow
      // 123: bipush 1
      // 124: goto 128
      // 127: bipush 0
      // 128: ireturn
      // try (16 -> 31): 32 java/lang/MatchException
      // try (30 -> 50): 51 java/lang/MatchException
      // try (36 -> 56): 57 java/lang/MatchException
      // try (55 -> 75): 76 java/lang/MatchException
      // try (61 -> 81): 82 java/lang/MatchException
      // try (80 -> 100): 101 java/lang/MatchException
      // try (86 -> 106): 107 java/lang/MatchException
   }

   private static boolean H(Object[] var0) {
      long var1 = (Long)var0[2];
      Pg var4 = (Pg)var0[3];
      wX var5 = (wX)var0[1];
      var1 = a ^ var1;
      BI var6 = b<"e">(b<"Þ">(5657263983825441584L, var1), 5671967646510965149L, var1)
         .Q(
            b<"e">(b<"S">(5670817603201778171L, var1), 5670198232481642704L, var1),
            b<"S">(5657988617113588376L, var1),
            var4,
            new lz(b<"Þ">(var5, 5658618401981395168L, var1), b<"S">(5658442952253233788L, var1), var5, false)
         );
      return b<"e">(b<"Þ">(5657263983825441584L, var1), 5671967646510965149L, var1).T((i9)var0[0], var6);
   }

   private static boolean J(Object[] var0) {
      long var2 = (Long)var0[0];
      var2 = a ^ var2;
      return b<"e">(
         (i9)var0[1],
         b<"e">(b<"S">(-36717461204996044L, var2), -54037166335305666L, var2),
         (wX)var0[2],
         b<"S">(-51346248630768717L, var2),
         b<"S">(-53098674138516291L, var2),
         -49976455852779075L,
         var2
      );
   }

   private static TU U(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      int var10000 = b<"Þ">(-529919522778372059L, var1);
      ER var4 = b<"Þ">(-531849235385330316L, var1);
      int var3 = var10000;

      try {
         if (var3 != 0) {
            return var4.R();
         }

         if (var4 == null) {
            return b<"Þ">(b<"e">(b<"S">(-527236487874775065L, var1), -527839361650454836L, var1), -535660953260948803L, var1);
         }
      } catch (MatchException var5) {
         throw b<"Þ">(var5, -534402477264872550L, var1);
      }

      return var4.R();
   }

   private static double g(Object[] param0) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 1
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast a/wX
      // 011: astore 3
      // 012: dup
      // 013: bipush 1
      // 014: aaload
      // 015: checkcast a/mz
      // 018: astore 4
      // 01a: pop
      // 01b: getstatic a/S8.a J
      // 01e: lload 1
      // 01f: lxor
      // 020: lstore 1
      // 021: lload 1
      // 022: dup2
      // 023: ldc2_w 19590820803932
      // 026: lxor
      // 027: dup2
      // 028: bipush 56
      // 02a: lushr
      // 02b: l2i
      // 02c: istore 5
      // 02e: dup2
      // 02f: bipush 8
      // 031: lshl
      // 032: bipush 32
      // 034: lushr
      // 035: l2i
      // 036: istore 6
      // 038: dup2
      // 039: bipush 40
      // 03b: lshl
      // 03c: bipush 40
      // 03e: lushr
      // 03f: l2i
      // 040: istore 7
      // 042: pop2
      // 043: pop2
      // 044: ldc2_w 1631239731353546590
      // 047: lload 1
      // 048: invokedynamic Þ (JJ)I bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: ldc2_w 1631697184455760365
      // 050: lload 1
      // 051: invokedynamic S (JJ)La/mx; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: ldc2_w 1628468133415465447
      // 059: lload 1
      // 05a: invokedynamic e (Ljava/lang/Object;JJ)La/CE2; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: aload 3
      // 060: ldc2_w 1630801569325117526
      // 063: lload 1
      // 064: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)La/i9; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: ldc2_w 1631697184455760365
      // 06c: lload 1
      // 06d: invokedynamic S (JJ)La/mx; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: ldc2_w 1628468133415465447
      // 075: lload 1
      // 076: invokedynamic e (Ljava/lang/Object;JJ)La/CE2; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: aload 3
      // 07c: ldc2_w 1631867821348056026
      // 07f: lload 1
      // 080: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)La/Kr; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: astore 9
      // 087: istore 8
      // 089: aload 9
      // 08b: iload 8
      // 08d: ifeq 0fa
      // 090: ldc2_w 1628122022306555703
      // 093: lload 1
      // 094: invokedynamic e (Ljava/lang/Object;JJ)Z bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: ifeq 0c9
      // 09c: goto 0a9
      // 09f: ldc2_w 1630154646614783376
      // 0a2: lload 1
      // 0a3: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: athrow
      // 0a9: aload 3
      // 0aa: ldc2_w 1626773518735058479
      // 0ad: lload 1
      // 0ae: invokedynamic Þ (Ljava/lang/Object;JJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: aload 4
      // 0b5: ldc2_w 1631298997008495116
      // 0b8: lload 1
      // 0b9: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: dreturn
      // 0bf: ldc2_w 1630154646614783376
      // 0c2: lload 1
      // 0c3: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: athrow
      // 0c9: aload 9
      // 0cb: aload 3
      // 0cc: ldc2_w 1632728949871200386
      // 0cf: lload 1
      // 0d0: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Kr; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: aload 4
      // 0d7: ldc2_w 1631937550492190227
      // 0da: lload 1
      // 0db: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/Optional; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: aload 4
      // 0e2: iload 5
      // 0e4: i2b
      // 0e5: iload 6
      // 0e7: iload 7
      // 0e9: invokedynamic apply (La/mz;BII)Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/S8.lambda$distanceSquared$0 (La/mz;BIILa/mz;)Ljava/lang/Double;, (La/mz;)Ljava/lang/Double; ]
      // 0ee: invokevirtual java/util/Optional.map (Ljava/util/function/Function;)Ljava/util/Optional;
      // 0f1: ldc2_w Infinity
      // 0f4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0f7: invokevirtual java/util/Optional.orElse (Ljava/lang/Object;)Ljava/lang/Object;
      // 0fa: checkcast java/lang/Double
      // 0fd: invokevirtual java/lang/Double.doubleValue ()D
      // 100: dreturn
      // try (72 -> 79): 80 java/lang/MatchException
      // try (75 -> 93): 93 java/lang/MatchException
   }

   private static double f(Object[] param0) {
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
      // 004: checkcast a/wX
      // 007: astore 4
      // 009: dup
      // 00a: bipush 2
      // 00b: aaload
      // 00c: checkcast a/na
      // 00f: astore 3
      // 010: dup
      // 011: bipush 0
      // 012: aaload
      // 013: checkcast java/lang/Long
      // 016: invokevirtual java/lang/Long.longValue ()J
      // 019: lstore 1
      // 01a: pop
      // 01b: getstatic a/S8.a J
      // 01e: lload 1
      // 01f: lxor
      // 020: lstore 1
      // 021: ldc2_w 7622143811579908154
      // 024: lload 1
      // 025: invokedynamic Þ (JJ)I bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: ldc2_w 7620349489508837001
      // 02d: lload 1
      // 02e: invokedynamic S (JJ)La/mx; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: ldc2_w 7637370144661491331
      // 036: lload 1
      // 037: invokedynamic e (Ljava/lang/Object;JJ)La/CE2; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: aload 4
      // 03e: ldc2_w 7621741959609618226
      // 041: lload 1
      // 042: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)La/i9; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: ldc2_w 7620349489508837001
      // 04a: lload 1
      // 04b: invokedynamic S (JJ)La/mx; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: ldc2_w 7637370144661491331
      // 053: lload 1
      // 054: invokedynamic e (Ljava/lang/Object;JJ)La/CE2; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: aload 4
      // 05b: ldc2_w 7620538818154337470
      // 05e: lload 1
      // 05f: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)La/Kr; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: astore 6
      // 066: istore 5
      // 068: aload 6
      // 06a: ldc2_w 7637076749904238675
      // 06d: lload 1
      // 06e: invokedynamic e (Ljava/lang/Object;JJ)Z bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: ifeq 096
      // 076: aload 3
      // 077: aload 4
      // 079: ldc2_w 7635691987828103499
      // 07c: lload 1
      // 07d: invokedynamic Þ (Ljava/lang/Object;JJ)La/mz; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: ldc2_w 7636945197390400791
      // 085: lload 1
      // 086: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: dreturn
      // 08c: ldc2_w 7636804858176097012
      // 08f: lload 1
      // 090: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: ldc2_w Infinity
      // 099: dstore 7
      // 09b: aload 6
      // 09d: ldc2_w 7633947073168389583
      // 0a0: lload 1
      // 0a1: invokedynamic e (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0ab: astore 9
      // 0ad: aload 9
      // 0af: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0b4: ifeq 11b
      // 0b7: aload 9
      // 0b9: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0be: checkcast a/W5
      // 0c1: astore 10
      // 0c3: aload 3
      // 0c4: aload 10
      // 0c6: aload 4
      // 0c8: ldc2_w 7622842279203025355
      // 0cb: lload 1
      // 0cc: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)La/W5; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: ldc2_w 7621122105752880663
      // 0d4: lload 1
      // 0d5: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: iload 5
      // 0dc: ifeq 11d
      // 0df: dstore 11
      // 0e1: dload 11
      // 0e3: iload 5
      // 0e5: ifeq 114
      // 0e8: dload 7
      // 0ea: ldc2_w 1.0E-9
      // 0ed: dsub
      // 0ee: dcmpg
      // 0ef: lconst_0
      // 0f0: lload 1
      // 0f1: lcmp
      // 0f2: ifgt 118
      // 0f5: ifge 116
      // 0f8: goto 105
      // 0fb: ldc2_w 7636804858176097012
      // 0fe: lload 1
      // 0ff: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: athrow
      // 105: dload 11
      // 107: goto 114
      // 10a: ldc2_w 7636804858176097012
      // 10d: lload 1
      // 10e: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: athrow
      // 114: dstore 7
      // 116: iload 5
      // 118: ifne 0ad
      // 11b: dload 7
      // 11d: dreturn
      // try (47 -> 61): 61 java/lang/MatchException
      // try (92 -> 104): 105 java/lang/MatchException
      // try (95 -> 110): 111 java/lang/MatchException
   }

   public static void x(int var0) {
      G = var0;
   }

   public static int r() {
      return G;
   }

   public static int p() {
      int var0 = r();
      return var0 == 0 ? 100 : 0;
   }

   static {
      long var11 = a ^ 109093325118979L;
      a();
      b<"Þ">(0, 7604779077383756048L, var11);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[6];
      int var3 = 0;
      String var4 = "ê§Xït0Vú4¶È\u001eÏò{©°´\u0085Ç\u009bekÁ\u0089\u0007ãzµ\u00addæ";
      int var5 = "ê§Xït0Vú4¶È\u001eÏò{©°´\u0085Ç\u009bekÁ\u0089\u0007ãzµ\u00addæ".length();
      byte var2 = 0;

      label23:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var14 = var6;
         var10001 = var3++;
         long var17 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var8 = var17;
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
            long var21 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var2 >= var5) {
                     b = var6;
                     c = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "1b\u0003ú\"þá\u00058w¼Àüÿj¡";
                  var5 = "1b\u0003ú\"þá\u00058w¼Àüÿj¡".length();
                  var2 = 0;
            }

            byte var16 = var2;
            var2 += 8;
            var7 = var4.substring(var16, var2).getBytes("ISO-8859-1");
            var14 = var6;
            var10001 = var3++;
            var17 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 25860;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = c.get(var14);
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
      long var5 = b[var3];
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
      Object[] var9 = (Object[])d.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/S8", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = c.putIfAbsent(var14, var17);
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

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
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
         throw new RuntimeException("a/S8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 12;
         case 1 -> 62;
         case 2 -> 16;
         case 3 -> 41;
         case 4 -> 3;
         case 5 -> 8;
         case 6 -> 50;
         case 7 -> 48;
         case 8 -> 54;
         case 9 -> 53;
         case 10 -> 61;
         case 11 -> 56;
         case 12 -> 21;
         case 13 -> 19;
         case 14 -> 20;
         case 15 -> 28;
         case 16 -> 24;
         case 17 -> 14;
         case 18 -> 32;
         case 19 -> 17;
         case 20 -> 18;
         case 21 -> 36;
         case 22 -> 57;
         case 23 -> 0;
         case 24 -> 43;
         case 25 -> 39;
         case 26 -> 52;
         case 27 -> 4;
         case 28 -> 63;
         case 29 -> 45;
         case 30 -> 33;
         case 31 -> 49;
         case 32 -> 22;
         case 33 -> 51;
         case 34 -> 47;
         case 35 -> 59;
         case 36 -> 29;
         case 37 -> 5;
         case 38 -> 9;
         case 39 -> 10;
         case 40 -> 30;
         case 41 -> 2;
         case 42 -> 60;
         case 43 -> 38;
         case 44 -> 34;
         case 45 -> 40;
         case 46 -> 46;
         case 47 -> 35;
         case 48 -> 26;
         case 49 -> 55;
         case 50 -> 27;
         case 51 -> 23;
         case 52 -> 42;
         case 53 -> 58;
         case 54 -> 15;
         case 55 -> 7;
         case 56 -> 6;
         case 57 -> 11;
         case 58 -> 13;
         case 59 -> 37;
         case 60 -> 1;
         case 61 -> 31;
         case 62 -> 25;
         default -> 44;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      e[0] = "u\f\u001fX";
      e[1] = ":&\f6";
      e[2] = "\u001b\u001f,\u000f";
      e[3] = "{Z_\u001a";
      e[4] = "\u000f{\u0014\u0013\u001a\f\u0004t\u0005\\f\u0015\u000bn\u000b\u001fQ%\u001dy\u0007\u0002@\t\nt";
      e[5] = "d\u000e\u001c2";
      e[6] = boolean.class;
      f[6] = "java/lang/Boolean";
      e[7] = "}P|P";
      e[8] = "\"0I2";
      e[9] = "5`G\u0015";
      e[10] = "e\u0006Y3";
      e[11] = double.class;
      f[11] = "java/lang/Double";
      e[12] = int.class;
      f[12] = "java/lang/Integer";
      e[13] = "ht6\u000fB";
      e[14] = "\u0006\u000fh\u001e";
      e[15] = "*D\u0006}";
      e[16] = "we2c";
      e[17] = ")S\u0014U\t;7[\u000e\u001ak'0F";
      e[18] = "}EM\n";
      e[19] = "Y?\u001c\u0006";
      e[20] = "a\u0005\u001ad\u000fZ\u0014%\u0011k\u001e\u0015u+\u001a`\u001aO\u0001";
      e[21] = "Es{\u001cV\u00030Sp\u0013GLQ]{\u0018C\u0016%";
      e[22] = "3#,7*_F\u0003'8;\u0010'\r,3?JS";
      e[23] = "0\\_hduE|Tgu:$r_lq`P";
      e[24] = "\u0007=\u0004\f";
      e[25] = "\u0011\u0018:`";
      e[26] = ">\u0018\u0016I";
      e[27] = "'5PP";
      e[28] = "v\u000b78";
      e[29] = "\nX6i%H\u007fx=f4\u0007\u001ev6m0]j";
      e[30] = "$D1FN]Qd:I_\u00120j1B[HD";
      e[31] = "DI{o";
      e[32] = "D:\u0000S";
      e[33] = "a[/1 <\u0014{$>1suu/55)\u0001";
      e[34] = "&'A<W\u0011S\u0007J3F^2\tA8B\u0004F";
      e[35] = void.class;
      f[35] = "java/lang/Void";
      e[36] = "4Rg\\&0ArlS7\u007f |gX3%T";
      e[37] = "qlqq\u001b\r\u0004Lz~\nBeBqu\u000e\u0018\u0011";
      e[38] = "R+@u";
      e[39] = "\\zoK\u0014\u001b)ZdD\u0005THToO\u0001\u000e<";
      e[40] = "!s=q";
      e[41] = float.class;
      f[41] = "java/lang/Float";
      e[42] = "\u0012R\u001c<";
      e[43] = "\u0012'<Q";
      e[44] = "huc>g5\u001dUh1vz|[c:r \b";
      e[45] = "\u0000\\\u0012\u001b";
      e[46] = "\u0016OlM";
      e[47] = "D\u0014/F3u14$I\":P:/B&`$";
      e[48] = "_ekW";
      e[49] = "FR";
      e[50] = "U?\u0006{Ex \u001f\rtT7A\u0011\u0006\u007fPm5";
      e[51] = "$n_\r\u0012\u0000QNT\u0002\u0003O0@_\t\u0007\u0015D";
      e[52] = "BNH0H67nC?YyV`H4]#\"";
      e[53] = "*8=T";
      e[54] = "lyo{\u0011Q\u0019Ydt\u0000\u001exWo\u007f\u0004D\f";
      e[55] = "(*\u0016S\b%]\n\u001d\\\u0019j<\u0004\u0016W\u001d0H";
      e[56] = "fz(p~0\u0013Z#\u007fo\u007frT(tk%\u0006";
      e[57] = "n\u0005@8h*\u001b%K7yez+@<}?\u000e";
      e[58] = "0|#\u0003STE\\(\fB\u001b$R#\u0007FAP";
      e[59] = "\u001dL`*";
      e[60] = "4\u0003dJ6\tT";
      e[61] = "Y;?\u0003\u007f\u0010G3%L\u001e\u0015G3&\f0\t";
      e[62] = "@\u0002*m";
      e[63] = "eK3%";
      e[64] = "!B\u00079";
      e[65] = "\n\u0000\u001aR";
      e[66] = "k7H\u0006\u007f";
      e[67] = "g2>\u0010@.\u0007";
      e[68] = "RX'*=MYW6e\\CR\\2?";
      e[69] = "O5O\u000023\u0013aN\u000eS$ukF[#%M>\f\u00055\\";
      e[70] = "qaFD1\u0007!vA]HdO:BY4DujU^-=pyX\u0006&L&{\u001bIH";
      e[71] = "U\nJ)9N\u0015_Pjg3+c\u001d<l\u0002\u000b\u0007Y3gNl";
      e[72] = "n\u0017%\u001b:7>\u0000\"\u0002CQPM9\u0018}c!\u001b;[2";
      e[73] = "\u001e7`\u0016DYBca\u0018%J$`$\u0007\u0015T[3jCGV$g}\u001cYO\u001e7j\u001b@6";
      e[74] = ":FhJ`ef\u0012iD\u0001J\u0000\u0011,[1h\u007fBb\u001fcj\u0000\u0014~\u00100mdPq\u001b|\n";
      e[75] = "\u000bd'\u0015)zXdhA9\u0016n[.F4.\b'nB nM[";
      e[76] = "EIujmEMAxk\u0000Nq;$sa]S\u0001tdfD*";
      e[77] = "DD{b\u0015eLLvcxQI6v!\u001e?QV{u\u0004\u0001";
      e[78] = "C\u0017U\r^\u0015\u001fJ@C\td\u001c/\u0016\u0005\u001cTB^JX\t\u001a\u0015/\u0016\u0002W\\\u0007SSYZ\nz";
      e[79] = "22Hw*\u001d~.H7\u001bx\u0003aO6vD8h\u0004f \"j*Pbr\u0019a?[1\u001b";
      e[80] = "{di}\u001e7w%2a!]\u0019.7m\u001avbl7<N\fb206[w 2ab!";
      e[81] = "c\u0006Wu\u0012$?RV{s$YQ\u0013dC)&\u0002] \u0011+YWRaM%(\u0001P\"\u0002K";
      e[82] = "?~\u0003E ;>k\u001bWA\u0013\u0002gQU,b{j\u0004S%Y";
      e[83] = "\u0019mu7G%\u00149o\tMEBm\"1@9\u00076/g=\u007fB7hj\u0002'B?s\t";
      e[84] = "'.Y&\ni{zX(kb\u001dy\u001d7[db*Ss\tf\u001d~D,\u0017\u007f'.S+\u000e\u0006";
      e[85] = "6KEz`\u00043ZUu\r\u0016\u00167Iws\u00059MXqi\u0018T";
      e[86] = "|nG@$\u0010)3T\u0015II\u00175\u0019\u001aqVkpB\u0017'+{v\u0017GsW)}J\u001bI\u0014js\u0018E8Bh0W+";
      e[87] = "{D\u000f1tEw\u0005T-K\u0000\u0019\u000eQ!p\u0004bLQp$~b\u0012Vz1\u0005 \u0012\u0007.K\u0005~\u0015\r;0G~DYA0\u0019yNL:r\u0019(\u001a6";
      e[88] = "^q+f\u0014\u0006\u000ef,\u007fmX`+7eSR\u0011}5&\u001c";
      e[89] = "\u0001\u0013M\u0004A1]GL\n \u001f;D\t\u0015\u0010<D\u0017GQB>;\u001fI\u0003P3@\u001aX\u0013_^";
      e[90] = "?E>t;c.C$iVU_X=p,t%I;j1\u0019";
      e[91] = "$\u0002ll{2b[na\u0010\u0015\u0019\u0006l2i0{\u0007y*{";
      e[92] = "\u0006>\u0017vn-V)\u0010o\u0017f8d\u000bu)yI2\t6f\u0017";
      e[93] = "\u001cn^\u000128@3KOeI}V\u001aTk5\\lJCl,%hAPv0\u001f8VWoI\u001b3EMssK$BT\np\u001d,\u0014\t{,@9Z^\n";
      e[94] = "bux\f\u0011mi`s_x;\u000beq\bI-l6b\u0006\bV:u&\u000e\u001em3>vXxmjnr\u001d\tj0ftc";
      e[95] = "\u0002VT\u0011lc\u0005\f\\\u0017\u0012{9\tP\u001fnk\u0003YG\u0018w\u0012\u0000\tT\u0010|x\\HWDr\u0012";
      e[96] = "\\\u0000TEE)QTN{SI\u0007\u0007HK\u00078[Z]\u0005PI";
      e[97] = "e\u001dB\u00022b FOTO~f\"M_.b%\u0018\u001dH){\\";
      e[98] = "<s'Pgi,w-U_BE-s\u0005nl!i|\u000e\"\u000b";
      e[99] = "4\u0004\u0011Q\u0016\u0002hP\u0010_w4\u000eSU@G\u000fq\u0000\u001b\u0004\u0015\r\u000e\u0011\u000eZL\u0017uS\u000e\u000b\u0018m";
      e[100] = "\u0006qs\u000e;sAar\u0006Xazqm\rcq\u00013m\\7\u000b";
      e[101] = "\u000e\u0018F0GXRLG>&Z4O\u0002!\u0016UK\u001cLeDW4H[:ZN\u000e\u0018L=C7";
      e[102] = "\u00160@a_X\r|\u0017q6\br(\u0016kY\u0000\u000f*I4Dg\u00160@a_X\r|\u0017q6";
      e[103] = "f\u000b7-<\"w\r-0Q\u0006\u0006F8g!!>\u0013r97X";
      e[104] = "YGy]A6T\u0013ccTVYGy]A6T\u0013cc";
      e[105] = "}\u0012D\\\u0019jv\u0007O\u000fp7\u0014\u0002MXA*sQ^V\u0000Q%\u0012\u001a^\u0016j,YJ\bp5iYKZO.%\u000e[3K0u\u0007_BLj}\u0001!";
      e[106] = "[B+Sw\f\\\u0018#U\t;`\u001c(Bo\u001e^N$Yf}[B+Sw\f\\\u0018#U\t";
      e[107] = "x\u0015\u0005\u001c\u0019\rq^UJ\u007fqI_OA\u000fOq\n\u0005\u001f\u00196";
      e[108] = "o\u0003Be3Vj\u0012Rj^aG\u007f\u001foe@kD\u0016$5\u0016\r";
      e[109] = ":\"\rx8\u00167v\u0017F>vfx\n:;L6o\r#B\u0014g{U<\"\u00193ak";
      e[110] = "bq\u0006\u000e\u0015<2f\u0001\u0017lv\\+\u001a\rRh-}\u0018N\u001d\u0006ci\u0018L\u0002w5k[\u0003l9!kY\u001c\u001do#(\u0016rRc=h\u001eH\u0002t:qg";
      e[111] = "\u007f\r\u000b\u00116W#Y\n\u001fWvEZO\u0000gZ:\t\u0001D5XE]\u0016\u001b+A\u007f\r\u0001\u001c28";
      e[112] = "==:!pH0h<(KX\\v4,pK'44}$1";
      e[113] = "\u000f\u0010y{{%ZMj.\u0016ad\u001eb!z$\u0018Li|&\u001e\u0004\u000ffj{d\u0015\t|w\u0016|[\u0014&jvq\u000f\u000e\u0018";
      e[114] = "M\u007f)JHcA>rVw\u001b/qmEI6^'o\u0006\u0006X\u00103o\u0004\u0019)F1,KwdA\u007f!]\u0013 Ntm:";
      e[115] = "(D*\u001dGC9B0\u0000*G!])\nQ9qSl\u0003L@qP:XK9";
      e[116] = "\u001eaq\u0015\np\u00135k+<\u0010\u0010$&GJlB/{\u001bprC8)Q\u0010\u007f\u0017\"\u0017";
      e[117] = "jR+a\u0001\u00036\u0006*o`\u0016P\f\":\u0010\u0015hYhd\u0006l";
      e[118] = "YJE20pT\u001fC;\u000bg8DI>wp\u0002\u0014^9n\t";
      e[119] = "h-\u0016\u0010CO4y\u0017\u001e\"}RzR\u0001\u0012B-)\u001cE@@R?\u0015\u0002AC*x\u0005\u0003I ";
      e[120] = "L\u0006\u00149|FAR\u000e\u0007b&\u0017\u0007J~z^GZ\u0017ly&";
      e[121] = "GdkGjlN/;\u0011\f\u001cv!2Tj4Hs>OcWGdkGjlN/;\u0011\f";
      e[122] = "L;n]\nP\u001c,iDs7r%hAH\u0010\tgh\u0010\u001cjL;n]\nP\u001c,iDs";
      e[123] = "5\u001bN$+|>\u000eEwB?\\\u001dIp'( \\M$9G";
      e[124] = "?GoP\u0014s\u007f\u0012u\u0013J\u000ev.8EA?aJ|JJs\u0006";
      e[125] = "D_%&8EOJ.uQ\u001e-\u0019.x`\u0019I]!s,~";
      e[126] = "\u001d\u001cV\t\n\u0014\u0010\u001dC\u0003r\u000bm\u001dH[\f\u000fW\u001eK\u0002N";
      e[127] = "rOU@+r D\b\u001c\u0011r\u001e\u0004\u001e\u0017|h%\rUG*\u000erOU@+r D\b\u001c\u0011";
      e[128] = "\b\u0000V\"btTTW,\u0003\\2W\u001233yM\u0004\\wa{2PK(\u007fb\b\u0000\\/f\u001b";
      e[129] = "zNA/w\u0010&\u001a@!\u0016\u0011@\u0019\u0005>&\u001d?JKzt\u001f@\u0010Htf\u0006xE\u0002*p\u007f";
      e[130] = "-n9\u0011\u000f}q3,_X\feVz\u001e\u00064i*?E\u000bb\u0014h&@Ku.81GR\f";
      e[131] = "w\u0012\u0003\u0004\u000e\b7G\u0019GPu'{T\u0011[D)\u001f\u0010\u001eP\bN";
      e[132] = "Q`*Jy9\u0010-\u007f\u001e{\u0004\tPw@d>\u0011m6\r1j\u0013";
      e[133] = "\u0018#\u00009KDH4\u0007 2\u0019&y\u0003;T\u001d\u0018+\u000f ]~\u0018#\u00009KDH4\u0007 2";
      e[134] = "C9\u0006`k\u0004\u0013.\u0001y\u0012u}b\u0002}nGG2\u0015zw>";
      e[135] = "\u0004c]G\b~A8P\u0011uo=b\t\u001e\t{\u00072\u001e\u0019\u0010\u0002\u00039\r\u0003\f8S.\n\u001au";
      e[136] = "c*b{eT#\u007fx8;)5C5n0\u0018='qa;TZ";
      e[137] = "\u0013<{=W'\u00038q8o=jb/h^\"\u000e& c\u0012E\r<!%\u0012%P?!go";
      e[138] = "/%&B:^\u007f2![C\u000e\u0011~\"_?\u001d+.5X&d/%&B:^\u007f2![C";
      e[139] = "HtOOuMYrUR\u0018H(iLKbZRxJQ\u007f";
      e[140] = "Yb\u001b\u001a\u00175\u0001b\u0013\u0001tj3[@\u0004\u0015v\u001aa\u0010\u0013\u0012oc";
      e[141] = "D/\u0006529\u00148\u0001,Khzu\u00057-`D'\t,$\u0003D/\u0006529\u00148\u0001,K";
      e[142] = "dr~~6\u007f4eygO\u0019Z(b}q++~`>>Eej`<!43h#sOz'h!l>,%+n\u0002q ;kf8!7<r\u001f";
      e[143] = "!\u0006\u0007\u00056\u007fq\u0011\u0000\u001cO8\u001f]\u0003\u00183<%\r\u0014\u001f*E!\u0006\u0007\u00056\u007fq\u0011\u0000\u001cO";
      e[144] = "M\n;f\u001cs@^!X#X/\u000b89\u001aj\u0015[/>\u0003\u0013";
      e[145] = "\u001c$\u0018h~3\u0011q\u001eaE\u0012}-\u0018n>.\u0000mMt}p}";
      e[146] = "f850\u0002_n3r!\u001db?\t5m\\\u000e84=f\u001b\u001f'";
      e[147] = "\u00016\u0011a:mQ!\u0016xC\b?l\rb}9N:\u000f!2";
      e[148] = "&?o\f|\u0015-*d_\u0015lO/f\b$U(|u\u0006e.~?1\u000es\u0015wtaX\u0015N2;p\u000eo_4!mc,\u0013/?l^/\u0010q(5c)@~tm\u0007mOu8\n";
      e[149] = "W\u001f\u0012Py.\u000f\u001f\u001aK\u001aq<&IN{m\u0014\u001c\u0019Y|tm";
      e[150] = "-\u00044F\u0003rj\u00145N`kQ\u0004*E[p*F*\u0014\u000f\n";
      e[151] = "\u0013*j\u00188TC=m\u0001A\"-4l\u0004z\u0014VvlU.nV(k_;\u0015\u0014(:\u000bAPH.w\u001d{\u0000_)nd";
      e[152] = "+$S1\u0012\u0012:\"I,\u007f\u0013Ki\\{\u000f\u0011s<\u0016%\u0019h";
      e[153] = "(\u000e[\u0003S*i\\UR\"uV@_\nDb$@QT\u0019\u0013";
      e[154] = "6\u001ciof\u0001e\u001c&;vmI#`<4\u0001mO3<{U}#";
      e[155] = "3U>L\"rcB9U[\n\r\u000e:Q'17^-V>H2M \u000e59dOcA[";
      e[156] = "\u0013/&\u0011U}\u0014u.\u0017+g(%(\u0003I~X,~\u0007\u0014\f";
      e[157] = "6A4S\u0014f;\u0015.m\u000e\u0006k\u0003-S\u0000w=\u0001n\u001cndk\u0018l\u0017\u000ei?\u0002R";
      e[158] = "\u0005i\u000f\u0017\u001f\u0007Y=\u000e\u0019~\u0017?>K\u0006N\n@m\u0005B\u001c\b?9\u0012\u001d\u0002\u0011\u0005i\u0005\u001a\u001bh";
      e[159] = "6m\u001c\n]$j9\u001d\u0004<\u0013\f:X\u001b\f)si\u0016_^+\f?\nP\r,h{\u0005[AK";
      e[160] = "\u0001\u001c\b\u007fjv\u0002\u001fVh3KD!Q8l1^\u001cR;2&\u0007";
      e[161] = ".p-b\u001e\f#%+k%\u0018O;y0OI2~=`[u4'$4_\u000ev'u`%";
      e[162] = "t5q\u0003f4}~!U\u0000NE/7\u0010zb?>1\ng\u000ft5q\u0003f4}~!U\u0000";
      e[163] = "\"(F\u0007\u0018te8G\u000f{W^6X\u0004\u0014k#4\u0007[\t\f\"(F\u0007\u0018te8G\u000f{";
      e[164] = "U\b\u0016H+]\t\\\u0017FJ}o_RYzP\u0010\f\u001c\u001d(RoX\u000bB6KU\b\u001cE/2";
      e[165] = "czvB-b$jwJND\u001f?j@2c%o}G+\u001aczvB-b$jwJN";
      e[166] = "4_8n0~9\u000b\"P\u0017\u001eo_oh7b*\u0004b>J 3\u0001\")pp$\u0006;P";
      e[167] = "BfJf\u001cBJnGgqMF\u0014Eg\u000f\\@nTa\u0015A-";
      e[168] = "(U-067oE,8U\u001eTR/*6,,\u0015?+>O/I4h/4mIe<U";
      e[169] = "c\u001bJ7'\ndAB1Y\nXFEih\u001c<\u0002Jb${";
      e[170] = "e]_\t,(h\tE7=H8\u001fF\t89n\u001d\u0005FV";
      e[171] = "Z4N3^}W`T\raT85MlXd\u0002eZkA\u001d";
      e[172] = "\u0000Q_k\u0010y\\\u0005^eqo:\u0006\u001bzAtEUU>\u0013v:PUo\r{^X]b\f\u0016";
      e[173] = "l\u0014E{sKm\u0001]i\u0012KQ]E\u007fh\u0018n\u0011Y\u007f()";
      e[174] = "&\u001a\u000bn&TzN\n`Ge\u001cMO\u007fwYc\u001e\u0001;%[\u001cNJ`<X#\u0016Jh';";
      e[175] = "\u000b0?\u0012Uh\u001a6%\u000f8Qk}0XHkS(z\u0006^\u0012";
      e[176] = "*\u001a\u0019G3wr\u001a\u0011\\P(+#BY14i\u0019\u0012N6-\u0010";
      e[177] = "\u000f,a.Z?Sx` ;55{%?\u000b2J(k{Y05 &#\u0005*U-r9;";
      e[178] = "\t\u0013NXgE\u0019\u0017D]_GpM\u001a\rn@\u0014\t\u0015\u0006\"'";
      e[179] = "\u0011eiU\u0000\u0012\u001c1sk?Isdj\n\u0006\u000bI4}\r\u001fr";
      e[180] = "W]p)k>\u0007Jw0\u0012[i\u0007l*,j\u0018Qnic\u0004W]p)k>\u0007Jw0\u0012";
      e[181] = "'\u0002>\u000b{\t{V?\u0005\u001a\u000f\u001dW(Zf\u0003f\u000e{Zaf&\u0002|\u001c\u007f\u001d\u007fQ|\u001b\u001a";
      e[182] = "[di,Vu\u00070h\"7ja:`wGcYo*)Q\u001a\u0006hq;Jz[kqy7";
      e[183] = "`hd2I@%3id4YYi0kHEc9'lQ<f**4ZM0(i{4";
      e[184] = "h\u001a^,~B4N_\"\u001foRM\u001a=/O-\u001eTy}MRHHv.J6\fG}b-";
      e[185] = "J22)H#\u0016f3')\u001cpev8\u0019.\u000f68|K,pc7=\u0017\"\u000155~XL";
      e[186] = "\u0000\\\u0011C\b1\\\b\u0010Mi0:\u000bURY<EX\u001b\u0016\u000b>:\f\fI\u0015'\u0000\\\u001bN\f^";
      e[187] = "\u0017d?_l\u000fV`kA\u0003/k:j\u000b2\u0014\u000f~e\u0000~s";
      e[188] = "\u0019,h_^1ExiQ?0#{,N\u000f<\\(b\n]>#}mK\u00010R+o\bN^";
      e[189] = "Kgo\u00067N@rdU^\u0010\"!dXo\u0012FekS#u";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, S8.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  e[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(4787429784801197L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(4787429784801197L, 0L);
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
                  e[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(4787429784801197L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 186 && var8 != 'G' && var8 != 'S' && var8 != 'u') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'e') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 222) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 186) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'G') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'S') {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/S8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
