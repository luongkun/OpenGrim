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
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class nM {
   private static final double k = 1.0E-9;
   private static int R;
   private static final long a = odd.ak(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[56];
   private static final String[] f = new String[56];

   public static ah w(W5 var0, iq var1) {
      long var2 = a ^ 19660391359077L;

      try {
         switch (b<"à">(6785980767683574461L, var2)[var1.ordinal()]) {
            case 1:
               return new ah(
                  new mz(b<"Ï">(var0, 6782771874359693038L, var2), b<"Ï">(var0, 6783191477835558528L, var2), b<"Ï">(var0, 6785890902254137243L, var2)),
                  new mz(b<"Ï">(var0, 6782608868925111070L, var2), b<"Ï">(var0, 6783191477835558528L, var2), b<"Ï">(var0, 6786012904736333941L, var2))
               );
            case 2:
               return new ah(
                  new mz(b<"Ï">(var0, 6782771874359693038L, var2), b<"Ï">(var0, 6786164377333569442L, var2), b<"Ï">(var0, 6785890902254137243L, var2)),
                  new mz(b<"Ï">(var0, 6782608868925111070L, var2), b<"Ï">(var0, 6786164377333569442L, var2), b<"Ï">(var0, 6786012904736333941L, var2))
               );
            case 3:
               return new ah(
                  new mz(b<"Ï">(var0, 6782771874359693038L, var2), b<"Ï">(var0, 6783191477835558528L, var2), b<"Ï">(var0, 6785890902254137243L, var2)),
                  new mz(b<"Ï">(var0, 6782608868925111070L, var2), b<"Ï">(var0, 6786164377333569442L, var2), b<"Ï">(var0, 6785890902254137243L, var2))
               );
            case 4:
               return new ah(
                  new mz(b<"Ï">(var0, 6782771874359693038L, var2), b<"Ï">(var0, 6783191477835558528L, var2), b<"Ï">(var0, 6786012904736333941L, var2)),
                  new mz(b<"Ï">(var0, 6782608868925111070L, var2), b<"Ï">(var0, 6786164377333569442L, var2), b<"Ï">(var0, 6786012904736333941L, var2))
               );
            case 5:
               return new ah(
                  new mz(b<"Ï">(var0, 6782771874359693038L, var2), b<"Ï">(var0, 6783191477835558528L, var2), b<"Ï">(var0, 6785890902254137243L, var2)),
                  new mz(b<"Ï">(var0, 6782771874359693038L, var2), b<"Ï">(var0, 6786164377333569442L, var2), b<"Ï">(var0, 6786012904736333941L, var2))
               );
            case 6:
               return new ah(
                  new mz(b<"Ï">(var0, 6782608868925111070L, var2), b<"Ï">(var0, 6783191477835558528L, var2), b<"Ï">(var0, 6785890902254137243L, var2)),
                  new mz(b<"Ï">(var0, 6782608868925111070L, var2), b<"Ï">(var0, 6786164377333569442L, var2), b<"Ï">(var0, 6786012904736333941L, var2))
               );
            default:
               throw new MatchException(null, null);
         }
      } catch (MatchException var4) {
         throw b<"D">(var4, 6785357247077516696L, var2);
      }
   }

   public static double j(na param0, W5 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/nM.a J
      // 003: ldc2_w 40951292636822
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 96963687881595
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 101925916886221
      // 014: lxor
      // 015: lstore 6
      // 017: dup2
      // 018: ldc2_w 85001848454096
      // 01b: lxor
      // 01c: lstore 8
      // 01e: dup2
      // 01f: ldc2_w 81499969976414
      // 022: lxor
      // 023: lstore 10
      // 025: pop2
      // 026: ldc2_w -3253716731800226586
      // 029: lload 2
      // 02a: invokedynamic D (JJ)I bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: new java/util/ArrayList
      // 032: dup
      // 033: sipush 32547
      // 036: ldc2_w 7587111326047800950
      // 039: lload 2
      // 03a: lxor
      // 03b: invokedynamic f (IJ)I bsm=a/nM.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: invokespecial java/util/ArrayList.<init> (I)V
      // 043: astore 17
      // 045: aload 17
      // 047: aload 0
      // 048: ldc2_w -3255278020504495083
      // 04b: lload 2
      // 04c: invokedynamic É (Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: ldc2_w -3253293724166922054
      // 054: lload 2
      // 055: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: aload 0
      // 05b: ldc2_w -3252587277885365779
      // 05e: lload 2
      // 05f: invokedynamic É (Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: ldc2_w -3253293724166922054
      // 067: lload 2
      // 068: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: aload 1
      // 06e: ldc2_w -3255526616304139747
      // 071: lload 2
      // 072: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: aload 1
      // 078: ldc2_w -3255084332769511443
      // 07b: lload 2
      // 07c: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: lload 4
      // 083: bipush 6
      // 085: anewarray 4
      // 088: dup_x2
      // 089: dup_x2
      // 08a: pop
      // 08b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08e: bipush 5
      // 08f: swap
      // 090: aastore
      // 091: dup_x2
      // 092: dup_x2
      // 093: pop
      // 094: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 097: bipush 4
      // 098: swap
      // 099: aastore
      // 09a: dup_x2
      // 09b: dup_x2
      // 09c: pop
      // 09d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0a0: bipush 3
      // 0a1: swap
      // 0a2: aastore
      // 0a3: dup_x2
      // 0a4: dup_x2
      // 0a5: pop
      // 0a6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0a9: bipush 2
      // 0aa: swap
      // 0ab: aastore
      // 0ac: dup_x2
      // 0ad: dup_x2
      // 0ae: pop
      // 0af: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0b2: bipush 1
      // 0b3: swap
      // 0b4: aastore
      // 0b5: dup_x1
      // 0b6: swap
      // 0b7: bipush 0
      // 0b8: swap
      // 0b9: aastore
      // 0ba: ldc2_w -3252712572132351653
      // 0bd: lload 2
      // 0be: invokedynamic D (Ljava/lang/Object;JJ)V bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: istore 16
      // 0c5: aload 17
      // 0c7: aload 0
      // 0c8: ldc2_w -3255278020504495083
      // 0cb: lload 2
      // 0cc: invokedynamic É (Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: ldc2_w -3252153309661593081
      // 0d4: lload 2
      // 0d5: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: aload 0
      // 0db: ldc2_w -3252587277885365779
      // 0de: lload 2
      // 0df: invokedynamic É (Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: ldc2_w -3252153309661593081
      // 0e7: lload 2
      // 0e8: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: aload 1
      // 0ee: ldc2_w -3255671062700170637
      // 0f1: lload 2
      // 0f2: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: aload 1
      // 0f8: ldc2_w -3252029575126574255
      // 0fb: lload 2
      // 0fc: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: lload 4
      // 103: bipush 6
      // 105: anewarray 4
      // 108: dup_x2
      // 109: dup_x2
      // 10a: pop
      // 10b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10e: bipush 5
      // 10f: swap
      // 110: aastore
      // 111: dup_x2
      // 112: dup_x2
      // 113: pop
      // 114: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 117: bipush 4
      // 118: swap
      // 119: aastore
      // 11a: dup_x2
      // 11b: dup_x2
      // 11c: pop
      // 11d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 120: bipush 3
      // 121: swap
      // 122: aastore
      // 123: dup_x2
      // 124: dup_x2
      // 125: pop
      // 126: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 129: bipush 2
      // 12a: swap
      // 12b: aastore
      // 12c: dup_x2
      // 12d: dup_x2
      // 12e: pop
      // 12f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 132: bipush 1
      // 133: swap
      // 134: aastore
      // 135: dup_x1
      // 136: swap
      // 137: bipush 0
      // 138: swap
      // 139: aastore
      // 13a: ldc2_w -3252712572132351653
      // 13d: lload 2
      // 13e: invokedynamic D (Ljava/lang/Object;JJ)V bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: aload 17
      // 145: aload 0
      // 146: ldc2_w -3255278020504495083
      // 149: lload 2
      // 14a: invokedynamic É (Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: ldc2_w -3255204958591681285
      // 152: lload 2
      // 153: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: aload 0
      // 159: ldc2_w -3252587277885365779
      // 15c: lload 2
      // 15d: invokedynamic É (Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: ldc2_w -3255204958591681285
      // 165: lload 2
      // 166: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: aload 1
      // 16c: ldc2_w -3251767097376824472
      // 16f: lload 2
      // 170: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: aload 1
      // 176: ldc2_w -3251609826053968762
      // 179: lload 2
      // 17a: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: lload 4
      // 181: bipush 6
      // 183: anewarray 4
      // 186: dup_x2
      // 187: dup_x2
      // 188: pop
      // 189: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 18c: bipush 5
      // 18d: swap
      // 18e: aastore
      // 18f: dup_x2
      // 190: dup_x2
      // 191: pop
      // 192: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 195: bipush 4
      // 196: swap
      // 197: aastore
      // 198: dup_x2
      // 199: dup_x2
      // 19a: pop
      // 19b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 19e: bipush 3
      // 19f: swap
      // 1a0: aastore
      // 1a1: dup_x2
      // 1a2: dup_x2
      // 1a3: pop
      // 1a4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1a7: bipush 2
      // 1a8: swap
      // 1a9: aastore
      // 1aa: dup_x2
      // 1ab: dup_x2
      // 1ac: pop
      // 1ad: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1b0: bipush 1
      // 1b1: swap
      // 1b2: aastore
      // 1b3: dup_x1
      // 1b4: swap
      // 1b5: bipush 0
      // 1b6: swap
      // 1b7: aastore
      // 1b8: ldc2_w -3252712572132351653
      // 1bb: lload 2
      // 1bc: invokedynamic D (Ljava/lang/Object;JJ)V bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: aload 17
      // 1c3: invokedynamic compare ()Ljava/util/Comparator; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)I, java/lang/Double.compare (DD)I, (Ljava/lang/Double;Ljava/lang/Double;)I ]
      // 1c8: invokeinterface java/util/List.sort (Ljava/util/Comparator;)V 2
      // 1cd: new java/util/ArrayList
      // 1d0: dup
      // 1d1: aload 17
      // 1d3: invokeinterface java/util/List.size ()I 1
      // 1d8: invokespecial java/util/ArrayList.<init> (I)V
      // 1db: astore 18
      // 1dd: aload 17
      // 1df: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 1e4: astore 19
      // 1e6: aload 19
      // 1e8: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1ed: ifeq 295
      // 1f0: aload 19
      // 1f2: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1f7: checkcast java/lang/Double
      // 1fa: invokevirtual java/lang/Double.doubleValue ()D
      // 1fd: iload 16
      // 1ff: ifne 298
      // 202: dstore 20
      // 204: aload 18
      // 206: iload 16
      // 208: ifne 261
      // 20b: invokeinterface java/util/List.isEmpty ()Z 1
      // 210: ifne 252
      // 213: goto 220
      // 216: ldc2_w -3253469576053585557
      // 219: lload 2
      // 21a: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21f: athrow
      // 220: aload 18
      // 222: iload 16
      // 224: ifne 261
      // 227: goto 234
      // 22a: ldc2_w -3253469576053585557
      // 22d: lload 2
      // 22e: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 233: athrow
      // 234: invokeinterface java/util/List.getLast ()Ljava/lang/Object; 1
      // 239: checkcast java/lang/Double
      // 23c: invokevirtual java/lang/Double.doubleValue ()D
      // 23f: dload 20
      // 241: dcmpl
      // 242: ifeq 26c
      // 245: goto 252
      // 248: ldc2_w -3253469576053585557
      // 24b: lload 2
      // 24c: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 251: athrow
      // 252: aload 18
      // 254: goto 261
      // 257: ldc2_w -3253469576053585557
      // 25a: lload 2
      // 25b: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 260: athrow
      // 261: dload 20
      // 263: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 266: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 26b: pop
      // 26c: iload 16
      // 26e: ifeq 1e6
      // 271: ldc2_w -3252179122219385868
      // 274: lload 2
      // 275: invokedynamic D (JJ)Z bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27a: ifeq 28b
      // 27d: bipush 0
      // 27e: goto 28c
      // 281: ldc2_w -3253469576053585557
      // 284: lload 2
      // 285: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28a: athrow
      // 28b: bipush 1
      // 28c: ldc2_w -3255386112169476564
      // 28f: lload 2
      // 290: invokedynamic D (ZJJ)V bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 295: ldc2_w Infinity
      // 298: dstore 19
      // 29a: aload 18
      // 29c: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 2a1: astore 21
      // 2a3: aload 21
      // 2a5: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 2aa: ifeq 32b
      // 2ad: aload 21
      // 2af: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 2b4: checkcast java/lang/Double
      // 2b7: invokevirtual java/lang/Double.doubleValue ()D
      // 2ba: dstore 22
      // 2bc: dload 19
      // 2be: iload 16
      // 2c0: ifne 32e
      // 2c3: lload 8
      // 2c5: aload 0
      // 2c6: aload 1
      // 2c7: dload 22
      // 2c9: bipush 4
      // 2ca: anewarray 4
      // 2cd: dup_x2
      // 2ce: dup_x2
      // 2cf: pop
      // 2d0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2d3: bipush 3
      // 2d4: swap
      // 2d5: aastore
      // 2d6: dup_x1
      // 2d7: swap
      // 2d8: bipush 2
      // 2d9: swap
      // 2da: aastore
      // 2db: dup_x1
      // 2dc: swap
      // 2dd: bipush 1
      // 2de: swap
      // 2df: aastore
      // 2e0: dup_x2
      // 2e1: dup_x2
      // 2e2: pop
      // 2e3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2e6: bipush 0
      // 2e7: swap
      // 2e8: aastore
      // 2e9: ldc2_w -3252322657775297069
      // 2ec: lload 2
      // 2ed: invokedynamic D (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f2: dstore 12
      // 2f4: dstore 14
      // 2f6: lload 6
      // 2f8: dload 14
      // 2fa: dload 12
      // 2fc: bipush 3
      // 2fd: anewarray 4
      // 300: dup_x2
      // 301: dup_x2
      // 302: pop
      // 303: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 306: bipush 2
      // 307: swap
      // 308: aastore
      // 309: dup_x2
      // 30a: dup_x2
      // 30b: pop
      // 30c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 30f: bipush 1
      // 310: swap
      // 311: aastore
      // 312: dup_x2
      // 313: dup_x2
      // 314: pop
      // 315: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 318: bipush 0
      // 319: swap
      // 31a: aastore
      // 31b: ldc2_w -3253545034500793994
      // 31e: lload 2
      // 31f: invokedynamic D (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 324: dstore 19
      // 326: iload 16
      // 328: ifeq 2a3
      // 32b: ldc2_w -Infinity
      // 32e: dstore 21
      // 330: aload 18
      // 332: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 337: astore 23
      // 339: aload 23
      // 33b: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 340: ifeq 3c8
      // 343: aload 23
      // 345: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 34a: checkcast java/lang/Double
      // 34d: invokevirtual java/lang/Double.doubleValue ()D
      // 350: dstore 24
      // 352: lload 6
      // 354: dload 19
      // 356: aload 0
      // 357: aload 1
      // 358: lload 10
      // 35a: dload 21
      // 35c: dload 24
      // 35e: bipush 5
      // 35f: anewarray 4
      // 362: dup_x2
      // 363: dup_x2
      // 364: pop
      // 365: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 368: bipush 4
      // 369: swap
      // 36a: aastore
      // 36b: dup_x2
      // 36c: dup_x2
      // 36d: pop
      // 36e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 371: bipush 3
      // 372: swap
      // 373: aastore
      // 374: dup_x2
      // 375: dup_x2
      // 376: pop
      // 377: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 37a: bipush 2
      // 37b: swap
      // 37c: aastore
      // 37d: dup_x1
      // 37e: swap
      // 37f: bipush 1
      // 380: swap
      // 381: aastore
      // 382: dup_x1
      // 383: swap
      // 384: bipush 0
      // 385: swap
      // 386: aastore
      // 387: ldc2_w -3253649963531084433
      // 38a: lload 2
      // 38b: invokedynamic D (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 390: bipush 3
      // 391: anewarray 4
      // 394: dup_x2
      // 395: dup_x2
      // 396: pop
      // 397: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 39a: bipush 2
      // 39b: swap
      // 39c: aastore
      // 39d: dup_x2
      // 39e: dup_x2
      // 39f: pop
      // 3a0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3a3: bipush 1
      // 3a4: swap
      // 3a5: aastore
      // 3a6: dup_x2
      // 3a7: dup_x2
      // 3a8: pop
      // 3a9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3ac: bipush 0
      // 3ad: swap
      // 3ae: aastore
      // 3af: ldc2_w -3253545034500793994
      // 3b2: lload 2
      // 3b3: invokedynamic D (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b8: iload 16
      // 3ba: ifne 438
      // 3bd: dstore 19
      // 3bf: iload 16
      // 3c1: dload 24
      // 3c3: dstore 21
      // 3c5: ifeq 339
      // 3c8: lload 6
      // 3ca: dload 19
      // 3cc: aload 0
      // 3cd: aload 1
      // 3ce: lload 10
      // 3d0: dload 21
      // 3d2: ldc2_w Infinity
      // 3d5: bipush 5
      // 3d6: anewarray 4
      // 3d9: dup_x2
      // 3da: dup_x2
      // 3db: pop
      // 3dc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3df: bipush 4
      // 3e0: swap
      // 3e1: aastore
      // 3e2: dup_x2
      // 3e3: dup_x2
      // 3e4: pop
      // 3e5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3e8: bipush 3
      // 3e9: swap
      // 3ea: aastore
      // 3eb: dup_x2
      // 3ec: dup_x2
      // 3ed: pop
      // 3ee: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3f1: bipush 2
      // 3f2: swap
      // 3f3: aastore
      // 3f4: dup_x1
      // 3f5: swap
      // 3f6: bipush 1
      // 3f7: swap
      // 3f8: aastore
      // 3f9: dup_x1
      // 3fa: swap
      // 3fb: bipush 0
      // 3fc: swap
      // 3fd: aastore
      // 3fe: ldc2_w -3253649963531084433
      // 401: lload 2
      // 402: invokedynamic D (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 407: bipush 3
      // 408: anewarray 4
      // 40b: dup_x2
      // 40c: dup_x2
      // 40d: pop
      // 40e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 411: bipush 2
      // 412: swap
      // 413: aastore
      // 414: dup_x2
      // 415: dup_x2
      // 416: pop
      // 417: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 41a: bipush 1
      // 41b: swap
      // 41c: aastore
      // 41d: dup_x2
      // 41e: dup_x2
      // 41f: pop
      // 420: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 423: bipush 0
      // 424: swap
      // 425: aastore
      // 426: ldc2_w -3253545034500793994
      // 429: lload 2
      // 42a: invokedynamic D (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42f: iload 16
      // 431: ifne 479
      // 434: dstore 19
      // 436: dload 19
      // 438: invokestatic java/lang/Double.isInfinite (D)Z
      // 43b: ifeq 47c
      // 43e: lload 8
      // 440: aload 0
      // 441: aload 1
      // 442: dconst_0
      // 443: bipush 4
      // 444: anewarray 4
      // 447: dup_x2
      // 448: dup_x2
      // 449: pop
      // 44a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 44d: bipush 3
      // 44e: swap
      // 44f: aastore
      // 450: dup_x1
      // 451: swap
      // 452: bipush 2
      // 453: swap
      // 454: aastore
      // 455: dup_x1
      // 456: swap
      // 457: bipush 1
      // 458: swap
      // 459: aastore
      // 45a: dup_x2
      // 45b: dup_x2
      // 45c: pop
      // 45d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 460: bipush 0
      // 461: swap
      // 462: aastore
      // 463: ldc2_w -3252322657775297069
      // 466: lload 2
      // 467: invokedynamic D (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46c: goto 479
      // 46f: ldc2_w -3253469576053585557
      // 472: lload 2
      // 473: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 478: athrow
      // 479: goto 47e
      // 47c: dload 19
      // 47e: dreturn
      // try (264 -> 269): 270 java/lang/MatchException
      // try (267 -> 277): 278 java/lang/MatchException
      // try (274 -> 288): 289 java/lang/MatchException
      // try (282 -> 294): 295 java/lang/MatchException
      // try (305 -> 311): 311 java/lang/MatchException
      // try (564 -> 599): 600 java/lang/MatchException
   }

   private static void f(Object[] param0) {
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
      // 004: checkcast java/util/List
      // 007: astore 11
      // 009: dup
      // 00a: bipush 4
      // 00b: aaload
      // 00c: checkcast java/lang/Double
      // 00f: invokevirtual java/lang/Double.doubleValue ()D
      // 012: dstore 7
      // 014: dup
      // 015: bipush 1
      // 016: aaload
      // 017: checkcast java/lang/Double
      // 01a: invokevirtual java/lang/Double.doubleValue ()D
      // 01d: dstore 1
      // 01e: dup
      // 01f: bipush 5
      // 020: aaload
      // 021: checkcast java/lang/Long
      // 024: invokevirtual java/lang/Long.longValue ()J
      // 027: lstore 9
      // 029: dup
      // 02a: bipush 3
      // 02b: aaload
      // 02c: checkcast java/lang/Double
      // 02f: invokevirtual java/lang/Double.doubleValue ()D
      // 032: dstore 5
      // 034: dup
      // 035: bipush 2
      // 036: aaload
      // 037: checkcast java/lang/Double
      // 03a: invokevirtual java/lang/Double.doubleValue ()D
      // 03d: dstore 3
      // 03e: pop
      // 03f: getstatic a/nM.a J
      // 042: lload 9
      // 044: lxor
      // 045: lstore 9
      // 047: ldc2_w 3884517260631923140
      // 04a: lload 9
      // 04c: invokedynamic D (JJ)I bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: istore 12
      // 053: dload 3
      // 054: iload 12
      // 056: ifeq 089
      // 059: dconst_0
      // 05a: ldc2_w 3882586472001965284
      // 05d: lload 9
      // 05f: invokedynamic D (DDJJ)Z bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: ifne 106
      // 067: goto 075
      // 06a: ldc2_w 3882159058326515282
      // 06d: lload 9
      // 06f: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: athrow
      // 075: dload 5
      // 077: dload 1
      // 078: dsub
      // 079: dload 3
      // 07a: ddiv
      // 07b: goto 089
      // 07e: ldc2_w 3882159058326515282
      // 081: lload 9
      // 083: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: athrow
      // 089: dstore 13
      // 08b: dload 7
      // 08d: dload 1
      // 08e: dsub
      // 08f: dload 3
      // 090: ddiv
      // 091: dstore 15
      // 093: dload 13
      // 095: lconst_1
      // 096: lload 9
      // 098: lcmp
      // 099: ifge 0d2
      // 09c: iload 12
      // 09e: ifeq 0d2
      // 0a1: invokestatic java/lang/Double.isFinite (D)Z
      // 0a4: ifeq 0d0
      // 0a7: goto 0b5
      // 0aa: ldc2_w 3882159058326515282
      // 0ad: lload 9
      // 0af: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: athrow
      // 0b5: aload 11
      // 0b7: dload 13
      // 0b9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0bc: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0c1: pop
      // 0c2: goto 0d0
      // 0c5: ldc2_w 3882159058326515282
      // 0c8: lload 9
      // 0ca: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: athrow
      // 0d0: dload 15
      // 0d2: invokestatic java/lang/Double.isFinite (D)Z
      // 0d5: iload 12
      // 0d7: ifeq 105
      // 0da: ifeq 106
      // 0dd: goto 0eb
      // 0e0: ldc2_w 3882159058326515282
      // 0e3: lload 9
      // 0e5: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: athrow
      // 0eb: aload 11
      // 0ed: dload 15
      // 0ef: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0f2: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0f7: goto 105
      // 0fa: ldc2_w 3882159058326515282
      // 0fd: lload 9
      // 0ff: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: athrow
      // 105: pop
      // 106: return
      // try (45 -> 53): 54 java/lang/MatchException
      // try (48 -> 63): 64 java/lang/MatchException
      // try (75 -> 84): 85 java/lang/MatchException
      // try (82 -> 94): 95 java/lang/MatchException
      // try (100 -> 104): 105 java/lang/MatchException
      // try (103 -> 113): 114 java/lang/MatchException
   }

   private static double v(Object[] param0) {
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
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast a/W5
      // 011: astore 8
      // 013: dup
      // 014: bipush 0
      // 015: aaload
      // 016: checkcast a/na
      // 019: astore 1
      // 01a: dup
      // 01b: bipush 4
      // 01c: aaload
      // 01d: checkcast java/lang/Double
      // 020: invokevirtual java/lang/Double.doubleValue ()D
      // 023: dstore 6
      // 025: dup
      // 026: bipush 3
      // 027: aaload
      // 028: checkcast java/lang/Double
      // 02b: invokevirtual java/lang/Double.doubleValue ()D
      // 02e: dstore 4
      // 030: pop
      // 031: getstatic a/nM.a J
      // 034: lload 2
      // 035: lxor
      // 036: lstore 2
      // 037: lload 2
      // 038: dup2
      // 039: ldc2_w 129283550244515
      // 03c: lxor
      // 03d: lstore 9
      // 03f: dup2
      // 040: ldc2_w 60269275512780
      // 043: lxor
      // 044: lstore 11
      // 046: pop2
      // 047: ldc2_w 6252124659038810362
      // 04a: lload 2
      // 04b: invokedynamic D (JJ)I bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: dload 4
      // 052: dload 6
      // 054: lload 9
      // 056: bipush 3
      // 057: anewarray 4
      // 05a: dup_x2
      // 05b: dup_x2
      // 05c: pop
      // 05d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 060: bipush 2
      // 061: swap
      // 062: aastore
      // 063: dup_x2
      // 064: dup_x2
      // 065: pop
      // 066: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 069: bipush 1
      // 06a: swap
      // 06b: aastore
      // 06c: dup_x2
      // 06d: dup_x2
      // 06e: pop
      // 06f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 072: bipush 0
      // 073: swap
      // 074: aastore
      // 075: ldc2_w 6255360890255735178
      // 078: lload 2
      // 079: invokedynamic D (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: dstore 14
      // 080: istore 13
      // 082: dload 14
      // 084: iload 13
      // 086: ifne 0ac
      // 089: invokestatic java/lang/Double.isNaN (D)Z
      // 08c: ifeq 0ad
      // 08f: goto 09c
      // 092: ldc2_w 6252440182074871159
      // 095: lload 2
      // 096: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: athrow
      // 09c: ldc2_w Infinity
      // 09f: goto 0ac
      // 0a2: ldc2_w 6252440182074871159
      // 0a5: lload 2
      // 0a6: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: athrow
      // 0ac: dreturn
      // 0ad: aload 1
      // 0ae: dload 14
      // 0b0: ldc2_w 6251729291905974899
      // 0b3: lload 2
      // 0b4: invokedynamic É (Ljava/lang/Object;DJJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: astore 16
      // 0bb: dconst_0
      // 0bc: dstore 17
      // 0be: dconst_0
      // 0bf: dstore 19
      // 0c1: aload 16
      // 0c3: ldc2_w 6252545527779386534
      // 0c6: lload 2
      // 0c7: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: aload 8
      // 0ce: ldc2_w 6255060447106844161
      // 0d1: lload 2
      // 0d2: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: dcmpg
      // 0d8: dup
      // 0d9: istore 23
      // 0db: iload 13
      // 0dd: ifne 12a
      // 0e0: ifge 10d
      // 0e3: goto 0f0
      // 0e6: ldc2_w 6252440182074871159
      // 0e9: lload 2
      // 0ea: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: athrow
      // 0f0: iload 23
      // 0f2: sipush 27515
      // 0f5: ldc2_w 6734421097667468853
      // 0f8: lload 2
      // 0f9: lxor
      // 0fa: invokedynamic f (IJ)I bsm=a/nM.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: ixor
      // 100: istore 24
      // 102: iload 13
      // 104: lconst_1
      // 105: lload 2
      // 106: lcmp
      // 107: ifge 6a3
      // 10a: ifeq 690
      // 10d: iload 23
      // 10f: sipush 1121
      // 112: ldc2_w 356385933085503789
      // 115: lload 2
      // 116: lxor
      // 117: invokedynamic f (IJ)I bsm=a/nM.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: ixor
      // 11d: goto 12a
      // 120: ldc2_w 6252440182074871159
      // 123: lload 2
      // 124: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: athrow
      // 12a: istore 24
      // 12c: iload 13
      // 12e: lconst_0
      // 12f: lload 2
      // 130: lcmp
      // 131: ifge 6a3
      // 134: ifeq 690
      // 137: dload 17
      // 139: aload 1
      // 13a: ldc2_w 6251003451301078513
      // 13d: lload 2
      // 13e: invokedynamic É (Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: ldc2_w 6252545527779386534
      // 146: lload 2
      // 147: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: aload 1
      // 14d: ldc2_w 6251003451301078513
      // 150: lload 2
      // 151: invokedynamic É (Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: ldc2_w 6252545527779386534
      // 159: lload 2
      // 15a: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: dmul
      // 160: dadd
      // 161: dstore 17
      // 163: iload 13
      // 165: dload 19
      // 167: aload 1
      // 168: ldc2_w 6251003451301078513
      // 16b: lload 2
      // 16c: invokedynamic É (Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: ldc2_w 6252545527779386534
      // 174: lload 2
      // 175: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: aload 1
      // 17b: ldc2_w 6255102394846926857
      // 17e: lload 2
      // 17f: invokedynamic É (Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: ldc2_w 6252545527779386534
      // 187: lload 2
      // 188: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: aload 8
      // 18f: ldc2_w 6255060447106844161
      // 192: lload 2
      // 193: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: dsub
      // 199: dmul
      // 19a: dadd
      // 19b: dstore 19
      // 19d: ifeq 249
      // 1a0: aload 16
      // 1a2: lload 2
      // 1a3: lconst_1
      // 1a4: lcmp
      // 1a5: ifle 24b
      // 1a8: ldc2_w 6252545527779386534
      // 1ab: lload 2
      // 1ac: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: aload 8
      // 1b3: iload 13
      // 1b5: ifne 268
      // 1b8: lconst_1
      // 1b9: lload 2
      // 1ba: lcmp
      // 1bb: ifgt 2f7
      // 1be: goto 1cb
      // 1c1: ldc2_w 6252440182074871159
      // 1c4: lload 2
      // 1c5: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ca: athrow
      // 1cb: ldc2_w 6255470831920477169
      // 1ce: lload 2
      // 1cf: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: dcmpl
      // 1d5: ifle 249
      // 1d8: goto 1e5
      // 1db: ldc2_w 6252440182074871159
      // 1de: lload 2
      // 1df: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: athrow
      // 1e5: dload 17
      // 1e7: aload 1
      // 1e8: ldc2_w 6251003451301078513
      // 1eb: lload 2
      // 1ec: invokedynamic É (Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: ldc2_w 6252545527779386534
      // 1f4: lload 2
      // 1f5: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fa: aload 1
      // 1fb: ldc2_w 6251003451301078513
      // 1fe: lload 2
      // 1ff: invokedynamic É (Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 204: ldc2_w 6252545527779386534
      // 207: lload 2
      // 208: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20d: dmul
      // 20e: dadd
      // 20f: dstore 17
      // 211: dload 19
      // 213: aload 1
      // 214: ldc2_w 6251003451301078513
      // 217: lload 2
      // 218: invokedynamic É (Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21d: ldc2_w 6252545527779386534
      // 220: lload 2
      // 221: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: aload 1
      // 227: ldc2_w 6255102394846926857
      // 22a: lload 2
      // 22b: invokedynamic É (Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 230: ldc2_w 6252545527779386534
      // 233: lload 2
      // 234: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: aload 8
      // 23b: ldc2_w 6255470831920477169
      // 23e: lload 2
      // 23f: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: dsub
      // 245: dmul
      // 246: dadd
      // 247: dstore 19
      // 249: aload 16
      // 24b: iload 13
      // 24d: ifne 2ec
      // 250: ldc2_w 6251695933612361243
      // 253: lload 2
      // 254: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 259: aload 8
      // 25b: goto 268
      // 25e: ldc2_w 6252440182074871159
      // 261: lload 2
      // 262: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 267: athrow
      // 268: ldc2_w 6254923692993046127
      // 26b: lload 2
      // 26c: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 271: lload 2
      // 272: lconst_1
      // 273: lcmp
      // 274: iflt 2a4
      // 277: dcmpg
      // 278: ifge 2ea
      // 27b: dload 17
      // 27d: aload 1
      // 27e: ldc2_w 6251003451301078513
      // 281: lload 2
      // 282: invokedynamic É (Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 287: ldc2_w 6251695933612361243
      // 28a: lload 2
      // 28b: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 290: aload 1
      // 291: ldc2_w 6251003451301078513
      // 294: lload 2
      // 295: invokedynamic É (Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29a: ldc2_w 6251695933612361243
      // 29d: lload 2
      // 29e: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a3: dmul
      // 2a4: dadd
      // 2a5: lload 2
      // 2a6: lconst_0
      // 2a7: lcmp
      // 2a8: iflt 3ce
      // 2ab: dstore 17
      // 2ad: iload 13
      // 2af: dload 19
      // 2b1: aload 1
      // 2b2: ldc2_w 6251003451301078513
      // 2b5: lload 2
      // 2b6: invokedynamic É (Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bb: ldc2_w 6251695933612361243
      // 2be: lload 2
      // 2bf: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c4: aload 1
      // 2c5: ldc2_w 6255102394846926857
      // 2c8: lload 2
      // 2c9: invokedynamic É (Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ce: ldc2_w 6251695933612361243
      // 2d1: lload 2
      // 2d2: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d7: aload 8
      // 2d9: ldc2_w 6254923692993046127
      // 2dc: lload 2
      // 2dd: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e2: dsub
      // 2e3: dmul
      // 2e4: dadd
      // 2e5: dstore 19
      // 2e7: ifeq 3c3
      // 2ea: aload 16
      // 2ec: ldc2_w 6251695933612361243
      // 2ef: lload 2
      // 2f0: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f5: aload 8
      // 2f7: ldc2_w 6251563404629024589
      // 2fa: lload 2
      // 2fb: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 300: dcmpl
      // 301: lload 2
      // 302: lconst_1
      // 303: lcmp
      // 304: iflt 356
      // 307: iload 13
      // 309: ifne 352
      // 30c: dup
      // 30d: lconst_1
      // 30e: lload 2
      // 30f: lcmp
      // 310: ifge 344
      // 313: istore 23
      // 315: ifle 335
      // 318: iload 23
      // 31a: sipush 18392
      // 31d: ldc2_w 5061883036714119827
      // 320: lload 2
      // 321: lxor
      // 322: invokedynamic f (IJ)I bsm=a/nM.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 327: lconst_1
      // 328: lload 2
      // 329: lcmp
      // 32a: ifge 6a2
      // 32d: ixor
      // 32e: istore 24
      // 330: iload 13
      // 332: ifeq 690
      // 335: iload 23
      // 337: sipush 27502
      // 33a: ldc2_w 6972241991532944934
      // 33d: lload 2
      // 33e: lxor
      // 33f: invokedynamic f (IJ)I bsm=a/nM.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 344: ixor
      // 345: goto 352
      // 348: ldc2_w 6252440182074871159
      // 34b: lload 2
      // 34c: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 351: athrow
      // 352: istore 24
      // 354: iload 13
      // 356: lload 2
      // 357: lconst_1
      // 358: lcmp
      // 359: ifle 6a3
      // 35c: ifeq 690
      // 35f: dload 17
      // 361: aload 1
      // 362: ldc2_w 6251003451301078513
      // 365: lload 2
      // 366: invokedynamic É (Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36b: ldc2_w 6251695933612361243
      // 36e: lload 2
      // 36f: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 374: aload 1
      // 375: ldc2_w 6251003451301078513
      // 378: lload 2
      // 379: invokedynamic É (Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37e: ldc2_w 6251695933612361243
      // 381: lload 2
      // 382: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 387: dmul
      // 388: dadd
      // 389: dstore 17
      // 38b: dload 19
      // 38d: aload 1
      // 38e: ldc2_w 6251003451301078513
      // 391: lload 2
      // 392: invokedynamic É (Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 397: ldc2_w 6251695933612361243
      // 39a: lload 2
      // 39b: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a0: aload 1
      // 3a1: ldc2_w 6255102394846926857
      // 3a4: lload 2
      // 3a5: invokedynamic É (Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3aa: ldc2_w 6251695933612361243
      // 3ad: lload 2
      // 3ae: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b3: aload 8
      // 3b5: ldc2_w 6251563404629024589
      // 3b8: lload 2
      // 3b9: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3be: dsub
      // 3bf: dmul
      // 3c0: dadd
      // 3c1: dstore 19
      // 3c3: aload 16
      // 3c5: ldc2_w 6255301737393420519
      // 3c8: lload 2
      // 3c9: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ce: aload 8
      // 3d0: iload 13
      // 3d2: ifne 490
      // 3d5: ldc2_w 6251872121995634548
      // 3d8: lload 2
      // 3d9: lconst_1
      // 3da: lcmp
      // 3db: ifle 493
      // 3de: lload 2
      // 3df: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e4: dcmpg
      // 3e5: ifge 464
      // 3e8: goto 3f5
      // 3eb: ldc2_w 6252440182074871159
      // 3ee: lload 2
      // 3ef: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f4: athrow
      // 3f5: dload 17
      // 3f7: lload 2
      // 3f8: lconst_1
      // 3f9: lcmp
      // 3fa: iflt 509
      // 3fd: aload 1
      // 3fe: ldc2_w 6251003451301078513
      // 401: lload 2
      // 402: invokedynamic É (Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 407: ldc2_w 6255301737393420519
      // 40a: lload 2
      // 40b: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 410: aload 1
      // 411: ldc2_w 6251003451301078513
      // 414: lload 2
      // 415: invokedynamic É (Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41a: ldc2_w 6255301737393420519
      // 41d: lload 2
      // 41e: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 423: dmul
      // 424: dadd
      // 425: dstore 17
      // 427: iload 13
      // 429: dload 19
      // 42b: aload 1
      // 42c: ldc2_w 6251003451301078513
      // 42f: lload 2
      // 430: invokedynamic É (Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 435: ldc2_w 6255301737393420519
      // 438: lload 2
      // 439: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43e: aload 1
      // 43f: ldc2_w 6255102394846926857
      // 442: lload 2
      // 443: invokedynamic É (Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 448: ldc2_w 6255301737393420519
      // 44b: lload 2
      // 44c: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 451: aload 8
      // 453: ldc2_w 6251872121995634548
      // 456: lload 2
      // 457: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45c: dsub
      // 45d: dmul
      // 45e: dadd
      // 45f: dstore 19
      // 461: ifeq 507
      // 464: aload 16
      // 466: ldc2_w 6255301737393420519
      // 469: lload 2
      // 46a: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46f: iload 13
      // 471: ifne 50c
      // 474: goto 481
      // 477: ldc2_w 6252440182074871159
      // 47a: lload 2
      // 47b: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 480: athrow
      // 481: aload 8
      // 483: goto 490
      // 486: ldc2_w 6252440182074871159
      // 489: lload 2
      // 48a: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48f: athrow
      // 490: ldc2_w 6251996326361868442
      // 493: lload 2
      // 494: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 499: lload 2
      // 49a: lconst_1
      // 49b: lcmp
      // 49c: ifle 504
      // 49f: dcmpl
      // 4a0: ifle 507
      // 4a3: dload 17
      // 4a5: aload 1
      // 4a6: ldc2_w 6251003451301078513
      // 4a9: lload 2
      // 4aa: invokedynamic É (Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4af: ldc2_w 6255301737393420519
      // 4b2: lload 2
      // 4b3: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b8: aload 1
      // 4b9: ldc2_w 6251003451301078513
      // 4bc: lload 2
      // 4bd: invokedynamic É (Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c2: ldc2_w 6255301737393420519
      // 4c5: lload 2
      // 4c6: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4cb: dmul
      // 4cc: dadd
      // 4cd: dstore 17
      // 4cf: dload 19
      // 4d1: aload 1
      // 4d2: ldc2_w 6251003451301078513
      // 4d5: lload 2
      // 4d6: invokedynamic É (Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4db: ldc2_w 6255301737393420519
      // 4de: lload 2
      // 4df: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e4: aload 1
      // 4e5: ldc2_w 6255102394846926857
      // 4e8: lload 2
      // 4e9: invokedynamic É (Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ee: ldc2_w 6255301737393420519
      // 4f1: lload 2
      // 4f2: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f7: aload 8
      // 4f9: ldc2_w 6251996326361868442
      // 4fc: lload 2
      // 4fd: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 502: dsub
      // 503: dmul
      // 504: dadd
      // 505: dstore 19
      // 507: dload 17
      // 509: invokestatic java/lang/Math.abs (D)D
      // 50c: ldc2_w 1.0E-9
      // 50f: dcmpg
      // 510: lconst_0
      // 511: lload 2
      // 512: lcmp
      // 513: ifge 565
      // 516: iload 13
      // 518: ifne 561
      // 51b: dup
      // 51c: lconst_0
      // 51d: lload 2
      // 51e: lcmp
      // 51f: ifge 553
      // 522: istore 23
      // 524: ifgt 544
      // 527: iload 23
      // 529: lconst_0
      // 52a: lload 2
      // 52b: lcmp
      // 52c: ifge 6a3
      // 52f: sipush 14907
      // 532: ldc2_w 9202248889742151542
      // 535: lload 2
      // 536: lxor
      // 537: invokedynamic f (IJ)I bsm=a/nM.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53c: ixor
      // 53d: istore 24
      // 53f: iload 13
      // 541: ifeq 690
      // 544: iload 23
      // 546: sipush 23243
      // 549: ldc2_w 7027405922102062980
      // 54c: lload 2
      // 54d: lxor
      // 54e: invokedynamic f (IJ)I bsm=a/nM.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 553: ixor
      // 554: goto 561
      // 557: ldc2_w 6252440182074871159
      // 55a: lload 2
      // 55b: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 560: athrow
      // 561: istore 24
      // 563: iload 13
      // 565: lconst_0
      // 566: lload 2
      // 567: lcmp
      // 568: ifge 6a3
      // 56b: ifeq 690
      // 56e: lload 11
      // 570: aload 1
      // 571: aload 8
      // 573: dload 14
      // 575: bipush 4
      // 576: anewarray 4
      // 579: dup_x2
      // 57a: dup_x2
      // 57b: pop
      // 57c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 57f: bipush 3
      // 580: swap
      // 581: aastore
      // 582: dup_x1
      // 583: swap
      // 584: bipush 2
      // 585: swap
      // 586: aastore
      // 587: dup_x1
      // 588: swap
      // 589: bipush 1
      // 58a: swap
      // 58b: aastore
      // 58c: dup_x2
      // 58d: dup_x2
      // 58e: pop
      // 58f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 592: bipush 0
      // 593: swap
      // 594: aastore
      // 595: ldc2_w 6251302332368411087
      // 598: lload 2
      // 599: invokedynamic D (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59e: dreturn
      // 59f: ldc2_w 6252440182074871159
      // 5a2: lload 2
      // 5a3: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a8: athrow
      // 5a9: dload 19
      // 5ab: dneg
      // 5ac: dload 17
      // 5ae: ddiv
      // 5af: dstore 21
      // 5b1: dload 4
      // 5b3: lconst_1
      // 5b4: lload 2
      // 5b5: lcmp
      // 5b6: ifgt 60b
      // 5b9: iload 13
      // 5bb: ifne 60b
      // 5be: invokestatic java/lang/Double.isFinite (D)Z
      // 5c1: ifeq 5fc
      // 5c4: goto 5d1
      // 5c7: ldc2_w 6252440182074871159
      // 5ca: lload 2
      // 5cb: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d0: athrow
      // 5d1: dload 21
      // 5d3: iload 13
      // 5d5: ifne 68f
      // 5d8: goto 5e5
      // 5db: ldc2_w 6252440182074871159
      // 5de: lload 2
      // 5df: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e4: athrow
      // 5e5: dload 4
      // 5e7: ldc2_w 1.0E-9
      // 5ea: dadd
      // 5eb: dcmpl
      // 5ec: ifle 68c
      // 5ef: goto 5fc
      // 5f2: ldc2_w 6252440182074871159
      // 5f5: lload 2
      // 5f6: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5fb: athrow
      // 5fc: dload 6
      // 5fe: goto 60b
      // 601: ldc2_w 6252440182074871159
      // 604: lload 2
      // 605: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60a: athrow
      // 60b: iload 13
      // 60d: ifne 68b
      // 610: invokestatic java/lang/Double.isFinite (D)Z
      // 613: ifeq 64e
      // 616: goto 623
      // 619: ldc2_w 6252440182074871159
      // 61c: lload 2
      // 61d: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 622: athrow
      // 623: dload 21
      // 625: iload 13
      // 627: ifne 68f
      // 62a: goto 637
      // 62d: ldc2_w 6252440182074871159
      // 630: lload 2
      // 631: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 636: athrow
      // 637: dload 6
      // 639: ldc2_w 1.0E-9
      // 63c: dsub
      // 63d: dcmpg
      // 63e: ifge 68c
      // 641: goto 64e
      // 644: ldc2_w 6252440182074871159
      // 647: lload 2
      // 648: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64d: athrow
      // 64e: lload 11
      // 650: aload 1
      // 651: aload 8
      // 653: dload 21
      // 655: bipush 4
      // 656: anewarray 4
      // 659: dup_x2
      // 65a: dup_x2
      // 65b: pop
      // 65c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 65f: bipush 3
      // 660: swap
      // 661: aastore
      // 662: dup_x1
      // 663: swap
      // 664: bipush 2
      // 665: swap
      // 666: aastore
      // 667: dup_x1
      // 668: swap
      // 669: bipush 1
      // 66a: swap
      // 66b: aastore
      // 66c: dup_x2
      // 66d: dup_x2
      // 66e: pop
      // 66f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 672: bipush 0
      // 673: swap
      // 674: aastore
      // 675: ldc2_w 6251302332368411087
      // 678: lload 2
      // 679: invokedynamic D (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67e: goto 68b
      // 681: ldc2_w 6252440182074871159
      // 684: lload 2
      // 685: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68a: athrow
      // 68b: dreturn
      // 68c: ldc2_w Infinity
      // 68f: dreturn
      // 690: iload 24
      // 692: iload 23
      // 694: ixor
      // 695: sipush 27515
      // 698: ldc2_w 6734421097667468853
      // 69b: lload 2
      // 69c: lxor
      // 69d: invokedynamic f (IJ)I bsm=a/nM.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a2: ixor
      // 6a3: tableswitch 37 0 5 -1388 -1283 -309 -736 -836 -250
      // 6c8: aconst_null
      // 6c9: athrow
      // try (78 -> 83): 84 java/lang/MatchException
      // try (81 -> 89): 90 java/lang/MatchException
      // try (116 -> 119): 120 java/lang/MatchException
      // try (132 -> 145): 146 java/lang/MatchException
      // try (199 -> 211): 216 java/lang/MatchException
      // try (200 -> 225): 226 java/lang/MatchException
      // try (271 -> 278): 279 java/lang/MatchException
      // try (373 -> 382): 383 java/lang/MatchException
      // try (435 -> 451): 452 java/lang/MatchException
      // try (502 -> 509): 510 java/lang/MatchException
      // try (503 -> 515): 516 java/lang/MatchException
      // try (599 -> 608): 609 java/lang/MatchException
      // try (614 -> 654): 654 java/lang/MatchException
      // try (663 -> 672): 673 java/lang/MatchException
      // try (670 -> 680): 681 java/lang/MatchException
      // try (677 -> 690): 691 java/lang/MatchException
      // try (685 -> 696): 697 java/lang/MatchException
      // try (701 -> 705): 706 java/lang/MatchException
      // try (703 -> 713): 714 java/lang/MatchException
      // try (710 -> 723): 724 java/lang/MatchException
      // try (718 -> 761): 762 java/lang/MatchException
   }

   private static double a(Object[] param0) {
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
      // 04: checkcast java/lang/Double
      // 07: invokevirtual java/lang/Double.doubleValue ()D
      // 0a: dstore 3
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 1
      // 15: dup
      // 16: bipush 2
      // 17: aaload
      // 18: checkcast java/lang/Double
      // 1b: invokevirtual java/lang/Double.doubleValue ()D
      // 1e: dstore 5
      // 20: pop
      // 21: getstatic a/nM.a J
      // 24: lload 1
      // 25: lxor
      // 26: lstore 1
      // 27: ldc2_w -1558641993323968910
      // 2a: lload 1
      // 2b: invokedynamic D (JJ)I bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: istore 7
      // 32: dload 5
      // 34: iload 7
      // 36: ifeq 5e
      // 39: dload 3
      // 3a: ldc2_w 1.0E-9
      // 3d: dsub
      // 3e: dcmpg
      // 3f: ifge 61
      // 42: goto 4f
      // 45: ldc2_w -1560999081086537244
      // 48: lload 1
      // 49: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: dload 5
      // 51: goto 5e
      // 54: ldc2_w -1560999081086537244
      // 57: lload 1
      // 58: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: goto 62
      // 61: dload 3
      // 62: dreturn
      // try (28 -> 36): 37 java/lang/MatchException
      // try (31 -> 42): 43 java/lang/MatchException
   }

   private static double p(Object[] param0) {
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
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 1
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Double
      // 011: invokevirtual java/lang/Double.doubleValue ()D
      // 014: dstore 3
      // 015: dup
      // 016: bipush 2
      // 017: aaload
      // 018: checkcast java/lang/Long
      // 01b: invokevirtual java/lang/Long.longValue ()J
      // 01e: lstore 5
      // 020: pop
      // 021: getstatic a/nM.a J
      // 024: lload 5
      // 026: lxor
      // 027: lstore 5
      // 029: ldc2_w -4310853157542025216
      // 02c: lload 5
      // 02e: invokedynamic D (JJ)I bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: istore 7
      // 035: dload 1
      // 036: iload 7
      // 038: ifeq 0c6
      // 03b: invokestatic java/lang/Double.isFinite (D)Z
      // 03e: ifeq 0c5
      // 041: goto 04f
      // 044: ldc2_w -4313211342600462442
      // 047: lload 5
      // 049: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: athrow
      // 04f: dload 3
      // 050: lload 5
      // 052: lconst_1
      // 053: lcmp
      // 054: ifle 0c6
      // 057: iload 7
      // 059: ifeq 0c6
      // 05c: goto 06a
      // 05f: ldc2_w -4313211342600462442
      // 062: lload 5
      // 064: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: athrow
      // 06a: invokestatic java/lang/Double.isFinite (D)Z
      // 06d: ifeq 0c5
      // 070: goto 07e
      // 073: ldc2_w -4313211342600462442
      // 076: lload 5
      // 078: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: athrow
      // 07e: dload 1
      // 07f: iload 7
      // 081: ifeq 0be
      // 084: goto 092
      // 087: ldc2_w -4313211342600462442
      // 08a: lload 5
      // 08c: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: athrow
      // 092: dload 3
      // 093: ldc2_w 1.0E-9
      // 096: dsub
      // 097: dcmpg
      // 098: ifge 0c1
      // 09b: goto 0a9
      // 09e: ldc2_w -4313211342600462442
      // 0a1: lload 5
      // 0a3: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: athrow
      // 0a9: dload 1
      // 0aa: dload 3
      // 0ab: dadd
      // 0ac: ldc2_w 0.5
      // 0af: dmul
      // 0b0: goto 0be
      // 0b3: ldc2_w -4313211342600462442
      // 0b6: lload 5
      // 0b8: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: athrow
      // 0be: goto 0c4
      // 0c1: ldc2_w NaN
      // 0c4: dreturn
      // 0c5: dload 1
      // 0c6: iload 7
      // 0c8: lconst_1
      // 0c9: lload 5
      // 0cb: lcmp
      // 0cc: ifge 0f8
      // 0cf: ifeq 0f6
      // 0d2: invokestatic java/lang/Double.isFinite (D)Z
      // 0d5: ifeq 0f5
      // 0d8: goto 0e6
      // 0db: ldc2_w -4313211342600462442
      // 0de: lload 5
      // 0e0: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: athrow
      // 0e6: dload 1
      // 0e7: dconst_1
      // 0e8: dadd
      // 0e9: dreturn
      // 0ea: ldc2_w -4313211342600462442
      // 0ed: lload 5
      // 0ef: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: athrow
      // 0f5: dload 3
      // 0f6: iload 7
      // 0f8: ifeq 11f
      // 0fb: invokestatic java/lang/Double.isFinite (D)Z
      // 0fe: ifeq 11e
      // 101: goto 10f
      // 104: ldc2_w -4313211342600462442
      // 107: lload 5
      // 109: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: athrow
      // 10f: dload 3
      // 110: dconst_1
      // 111: dsub
      // 112: dreturn
      // 113: ldc2_w -4313211342600462442
      // 116: lload 5
      // 118: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: athrow
      // 11e: dconst_0
      // 11f: dreturn
      // try (28 -> 33): 34 java/lang/MatchException
      // try (31 -> 45): 46 java/lang/MatchException
      // try (38 -> 52): 53 java/lang/MatchException
      // try (50 -> 60): 61 java/lang/MatchException
      // try (57 -> 70): 71 java/lang/MatchException
      // try (65 -> 80): 81 java/lang/MatchException
      // try (89 -> 97): 98 java/lang/MatchException
      // try (95 -> 106): 106 java/lang/MatchException
      // try (111 -> 115): 116 java/lang/MatchException
      // try (113 -> 124): 124 java/lang/MatchException
   }

   private static double q(Object[] var0) {
      na var1 = (na)var0[1];
      long var5 = (Long)var0[0];
      W5 var2 = (W5)var0[2];
      double var3 = (Double)var0[3];
      var5 = a ^ var5;
      double var7 = b<"Ï">(b<"É">(var1, 6143069510144547719L, var5), 6146153824915973928L, var5)
         + b<"Ï">(b<"É">(var1, 6146852558778639999L, var5), 6146153824915973928L, var5) * var3;
      double var9 = b<"Ï">(b<"É">(var1, 6143069510144547719L, var5), 6146422851223225749L, var5)
         + b<"Ï">(b<"É">(var1, 6146852558778639999L, var5), 6146422851223225749L, var5) * var3;
      double var11 = b<"Ï">(b<"É">(var1, 6143069510144547719L, var5), 6143275588805131113L, var5)
         + b<"Ï">(b<"É">(var1, 6146852558778639999L, var5), 6143275588805131113L, var5) * var3;
      double var13 = Math.max(Math.max(b<"Ï">(var2, 6143040756272547215L, var5) - var7, var7 - b<"Ï">(var2, 6143440700824809599L, var5)), 0.0);
      double var15 = Math.max(Math.max(b<"Ï">(var2, 6144023309563422177L, var5) - var9, var9 - b<"Ï">(var2, 6146292659238968515L, var5)), 0.0);
      double var17 = Math.max(Math.max(b<"Ï">(var2, 6146599588826359034L, var5) - var11, var11 - b<"Ï">(var2, 6146721728658778900L, var5)), 0.0);
      return var13 * var13 + var15 * var15 + var17 * var17;
   }

   public static Md f(CZ param0, na param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/nM.a J
      // 003: ldc2_w 68414208355816
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 60734527375321
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: ldc2_w -3337200960340214397
      // 014: lload 2
      // 015: invokedynamic D (JJ)I bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: aload 0
      // 01b: ldc2_w -3340955227268325013
      // 01e: lload 2
      // 01f: invokedynamic É (Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: astore 7
      // 026: istore 6
      // 028: aload 1
      // 029: ldc2_w -3340995699496574317
      // 02c: lload 2
      // 02d: invokedynamic É (Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: astore 8
      // 034: aload 0
      // 035: ldc2_w -3341526153148783961
      // 038: lload 2
      // 039: invokedynamic É (Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: aload 1
      // 03f: ldc2_w -3338021758544945301
      // 042: lload 2
      // 043: invokedynamic É (Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: ldc2_w -3337873617021588995
      // 04b: lload 2
      // 04c: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: astore 9
      // 053: aload 7
      // 055: aload 7
      // 057: ldc2_w -3339963075300329925
      // 05a: lload 2
      // 05b: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: dstore 10
      // 062: aload 7
      // 064: aload 8
      // 066: ldc2_w -3339963075300329925
      // 069: lload 2
      // 06a: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: dstore 12
      // 071: aload 8
      // 073: aload 8
      // 075: ldc2_w -3339963075300329925
      // 078: lload 2
      // 079: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: dstore 14
      // 080: aload 7
      // 082: aload 9
      // 084: ldc2_w -3339963075300329925
      // 087: lload 2
      // 088: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: dstore 16
      // 08f: aload 8
      // 091: aload 9
      // 093: ldc2_w -3339963075300329925
      // 096: lload 2
      // 097: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: dstore 18
      // 09e: dload 10
      // 0a0: dload 14
      // 0a2: dmul
      // 0a3: dload 12
      // 0a5: dload 12
      // 0a7: dmul
      // 0a8: dsub
      // 0a9: dstore 20
      // 0ab: aconst_null
      // 0ac: astore 22
      // 0ae: dload 20
      // 0b0: iload 6
      // 0b2: ifeq 0e7
      // 0b5: invokestatic java/lang/Math.abs (D)D
      // 0b8: ldc2_w 1.0E-9
      // 0bb: dcmpl
      // 0bc: ifle 179
      // 0bf: goto 0cc
      // 0c2: ldc2_w -3339628382485804523
      // 0c5: lload 2
      // 0c6: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: athrow
      // 0cc: dload 12
      // 0ce: dload 18
      // 0d0: dmul
      // 0d1: dload 14
      // 0d3: dload 16
      // 0d5: dmul
      // 0d6: dsub
      // 0d7: dload 20
      // 0d9: ddiv
      // 0da: goto 0e7
      // 0dd: ldc2_w -3339628382485804523
      // 0e0: lload 2
      // 0e1: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: athrow
      // 0e7: dstore 23
      // 0e9: dload 10
      // 0eb: dload 18
      // 0ed: dmul
      // 0ee: dload 12
      // 0f0: dload 16
      // 0f2: dmul
      // 0f3: dsub
      // 0f4: dload 20
      // 0f6: ddiv
      // 0f7: dstore 25
      // 0f9: dload 23
      // 0fb: iload 6
      // 0fd: ifeq 123
      // 100: ldc2_w -1.0E-9
      // 103: dcmpl
      // 104: iflt 179
      // 107: goto 114
      // 10a: ldc2_w -3339628382485804523
      // 10d: lload 2
      // 10e: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: athrow
      // 114: dload 23
      // 116: goto 123
      // 119: ldc2_w -3339628382485804523
      // 11c: lload 2
      // 11d: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: athrow
      // 123: ldc2_w 1.000000001
      // 126: dcmpg
      // 127: ifgt 179
      // 12a: aload 22
      // 12c: aload 0
      // 12d: lload 4
      // 12f: aload 1
      // 130: dload 23
      // 132: dconst_0
      // 133: dconst_1
      // 134: ldc2_w -3339534750315115477
      // 137: lload 2
      // 138: invokedynamic D (DDDJJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: dload 25
      // 13f: bipush 6
      // 141: anewarray 4
      // 144: dup_x2
      // 145: dup_x2
      // 146: pop
      // 147: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 14a: bipush 5
      // 14b: swap
      // 14c: aastore
      // 14d: dup_x2
      // 14e: dup_x2
      // 14f: pop
      // 150: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 153: bipush 4
      // 154: swap
      // 155: aastore
      // 156: dup_x1
      // 157: swap
      // 158: bipush 3
      // 159: swap
      // 15a: aastore
      // 15b: dup_x2
      // 15c: dup_x2
      // 15d: pop
      // 15e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 161: bipush 2
      // 162: swap
      // 163: aastore
      // 164: dup_x1
      // 165: swap
      // 166: bipush 1
      // 167: swap
      // 168: aastore
      // 169: dup_x1
      // 16a: swap
      // 16b: bipush 0
      // 16c: swap
      // 16d: aastore
      // 16e: ldc2_w -3340645221641908465
      // 171: lload 2
      // 172: invokedynamic D (Ljava/lang/Object;JJ)La/Md; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: astore 22
      // 179: aload 22
      // 17b: aload 0
      // 17c: lload 4
      // 17e: aload 1
      // 17f: dconst_0
      // 180: dload 18
      // 182: dload 14
      // 184: ddiv
      // 185: bipush 6
      // 187: anewarray 4
      // 18a: dup_x2
      // 18b: dup_x2
      // 18c: pop
      // 18d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 190: bipush 5
      // 191: swap
      // 192: aastore
      // 193: dup_x2
      // 194: dup_x2
      // 195: pop
      // 196: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 199: bipush 4
      // 19a: swap
      // 19b: aastore
      // 19c: dup_x1
      // 19d: swap
      // 19e: bipush 3
      // 19f: swap
      // 1a0: aastore
      // 1a1: dup_x2
      // 1a2: dup_x2
      // 1a3: pop
      // 1a4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1a7: bipush 2
      // 1a8: swap
      // 1a9: aastore
      // 1aa: dup_x1
      // 1ab: swap
      // 1ac: bipush 1
      // 1ad: swap
      // 1ae: aastore
      // 1af: dup_x1
      // 1b0: swap
      // 1b1: bipush 0
      // 1b2: swap
      // 1b3: aastore
      // 1b4: ldc2_w -3340645221641908465
      // 1b7: lload 2
      // 1b8: invokedynamic D (Ljava/lang/Object;JJ)La/Md; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: astore 22
      // 1bf: aload 22
      // 1c1: aload 0
      // 1c2: lload 4
      // 1c4: aload 1
      // 1c5: dconst_1
      // 1c6: dload 12
      // 1c8: dload 18
      // 1ca: dadd
      // 1cb: dload 14
      // 1cd: ddiv
      // 1ce: bipush 6
      // 1d0: anewarray 4
      // 1d3: dup_x2
      // 1d4: dup_x2
      // 1d5: pop
      // 1d6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1d9: bipush 5
      // 1da: swap
      // 1db: aastore
      // 1dc: dup_x2
      // 1dd: dup_x2
      // 1de: pop
      // 1df: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1e2: bipush 4
      // 1e3: swap
      // 1e4: aastore
      // 1e5: dup_x1
      // 1e6: swap
      // 1e7: bipush 3
      // 1e8: swap
      // 1e9: aastore
      // 1ea: dup_x2
      // 1eb: dup_x2
      // 1ec: pop
      // 1ed: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1f0: bipush 2
      // 1f1: swap
      // 1f2: aastore
      // 1f3: dup_x1
      // 1f4: swap
      // 1f5: bipush 1
      // 1f6: swap
      // 1f7: aastore
      // 1f8: dup_x1
      // 1f9: swap
      // 1fa: bipush 0
      // 1fb: swap
      // 1fc: aastore
      // 1fd: ldc2_w -3340645221641908465
      // 200: lload 2
      // 201: invokedynamic D (Ljava/lang/Object;JJ)La/Md; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: astore 22
      // 208: aload 22
      // 20a: aload 0
      // 20b: lload 4
      // 20d: aload 1
      // 20e: dload 16
      // 210: dneg
      // 211: dload 10
      // 213: ddiv
      // 214: dconst_0
      // 215: dconst_1
      // 216: ldc2_w -3339534750315115477
      // 219: lload 2
      // 21a: invokedynamic D (DDDJJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21f: dconst_0
      // 220: bipush 6
      // 222: anewarray 4
      // 225: dup_x2
      // 226: dup_x2
      // 227: pop
      // 228: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 22b: bipush 5
      // 22c: swap
      // 22d: aastore
      // 22e: dup_x2
      // 22f: dup_x2
      // 230: pop
      // 231: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 234: bipush 4
      // 235: swap
      // 236: aastore
      // 237: dup_x1
      // 238: swap
      // 239: bipush 3
      // 23a: swap
      // 23b: aastore
      // 23c: dup_x2
      // 23d: dup_x2
      // 23e: pop
      // 23f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 242: bipush 2
      // 243: swap
      // 244: aastore
      // 245: dup_x1
      // 246: swap
      // 247: bipush 1
      // 248: swap
      // 249: aastore
      // 24a: dup_x1
      // 24b: swap
      // 24c: bipush 0
      // 24d: swap
      // 24e: aastore
      // 24f: ldc2_w -3340645221641908465
      // 252: lload 2
      // 253: invokedynamic D (Ljava/lang/Object;JJ)La/Md; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 258: astore 22
      // 25a: aload 22
      // 25c: ldc2_w -3340776568920573810
      // 25f: lload 2
      // 260: invokedynamic D (JJ)Z bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 265: ifeq 283
      // 268: iinc 6 1
      // 26b: iload 6
      // 26d: ldc2_w -3340846004598293510
      // 270: lload 2
      // 271: invokedynamic D (IJJ)V bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 276: goto 283
      // 279: ldc2_w -3339628382485804523
      // 27c: lload 2
      // 27d: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 282: athrow
      // 283: areturn
      // try (76 -> 83): 84 java/lang/MatchException
      // try (79 -> 97): 98 java/lang/MatchException
      // try (113 -> 119): 120 java/lang/MatchException
      // try (116 -> 125): 126 java/lang/MatchException
      // try (344 -> 354): 355 java/lang/MatchException
   }

   private static Md y(Object[] param0) {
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
      // 004: checkcast a/Md
      // 007: astore 8
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast a/CZ
      // 00f: astore 5
      // 011: dup
      // 012: bipush 5
      // 013: aaload
      // 014: checkcast java/lang/Double
      // 017: invokevirtual java/lang/Double.doubleValue ()D
      // 01a: dstore 3
      // 01b: dup
      // 01c: bipush 4
      // 01d: aaload
      // 01e: checkcast java/lang/Double
      // 021: invokevirtual java/lang/Double.doubleValue ()D
      // 024: dstore 1
      // 025: dup
      // 026: bipush 3
      // 027: aaload
      // 028: checkcast a/na
      // 02b: astore 9
      // 02d: dup
      // 02e: bipush 2
      // 02f: aaload
      // 030: checkcast java/lang/Long
      // 033: invokevirtual java/lang/Long.longValue ()J
      // 036: lstore 6
      // 038: pop
      // 039: getstatic a/nM.a J
      // 03c: lload 6
      // 03e: lxor
      // 03f: lstore 6
      // 041: ldc2_w 3041310548479362584
      // 044: lload 6
      // 046: invokedynamic D (JJ)I bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: istore 10
      // 04d: dload 1
      // 04e: iload 10
      // 050: ifeq 076
      // 053: invokestatic java/lang/Double.isFinite (D)Z
      // 056: ifeq 07c
      // 059: goto 067
      // 05c: ldc2_w 3043385594304131470
      // 05f: lload 6
      // 061: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: athrow
      // 067: dload 3
      // 068: goto 076
      // 06b: ldc2_w 3043385594304131470
      // 06e: lload 6
      // 070: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: athrow
      // 076: invokestatic java/lang/Double.isFinite (D)Z
      // 079: ifne 08a
      // 07c: aload 8
      // 07e: areturn
      // 07f: ldc2_w 3043385594304131470
      // 082: lload 6
      // 084: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: athrow
      // 08a: aload 5
      // 08c: dload 1
      // 08d: ldc2_w 3042812401789172982
      // 090: lload 6
      // 092: invokedynamic É (Ljava/lang/Object;DJJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: astore 11
      // 099: aload 9
      // 09b: dload 3
      // 09c: ldc2_w 3043303667736231562
      // 09f: lload 6
      // 0a1: invokedynamic É (Ljava/lang/Object;DJJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: astore 12
      // 0a8: aload 5
      // 0aa: ldc2_w 3043172303072745788
      // 0ad: lload 6
      // 0af: invokedynamic É (Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: aload 9
      // 0b6: ldc2_w 3042164340610409712
      // 0b9: lload 6
      // 0bb: invokedynamic É (Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: ldc2_w 3041753965962285670
      // 0c3: lload 6
      // 0c5: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: astore 13
      // 0cc: aload 5
      // 0ce: ldc2_w 3042617302504250096
      // 0d1: lload 6
      // 0d3: invokedynamic É (Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: astore 14
      // 0da: aload 13
      // 0dc: ldc2_w 3043561583654803551
      // 0df: lload 6
      // 0e1: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: aload 14
      // 0e8: ldc2_w 3043561583654803551
      // 0eb: lload 6
      // 0ed: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: dload 1
      // 0f3: dmul
      // 0f4: dadd
      // 0f5: aload 9
      // 0f7: ldc2_w 3042569264590543112
      // 0fa: lload 6
      // 0fc: invokedynamic É (Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: ldc2_w 3043561583654803551
      // 104: lload 6
      // 106: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: dload 3
      // 10c: dmul
      // 10d: dsub
      // 10e: dstore 15
      // 110: aload 13
      // 112: ldc2_w 3043055046225984226
      // 115: lload 6
      // 117: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: aload 14
      // 11e: ldc2_w 3043055046225984226
      // 121: lload 6
      // 123: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: dload 1
      // 129: dmul
      // 12a: dadd
      // 12b: aload 9
      // 12d: ldc2_w 3042569264590543112
      // 130: lload 6
      // 132: invokedynamic É (Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: ldc2_w 3043055046225984226
      // 13a: lload 6
      // 13c: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: dload 3
      // 142: dmul
      // 143: dsub
      // 144: dstore 17
      // 146: aload 13
      // 148: ldc2_w 3041669094077989918
      // 14b: lload 6
      // 14d: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: aload 14
      // 154: ldc2_w 3041669094077989918
      // 157: lload 6
      // 159: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: dload 1
      // 15f: dmul
      // 160: dadd
      // 161: aload 9
      // 163: ldc2_w 3042569264590543112
      // 166: lload 6
      // 168: invokedynamic É (Ljava/lang/Object;JJ)La/mz; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: ldc2_w 3041669094077989918
      // 170: lload 6
      // 172: invokedynamic Ï (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: dload 3
      // 178: dmul
      // 179: dsub
      // 17a: dstore 19
      // 17c: dload 15
      // 17e: dload 15
      // 180: dmul
      // 181: dload 17
      // 183: dload 17
      // 185: dmul
      // 186: dadd
      // 187: dload 19
      // 189: dload 19
      // 18b: dmul
      // 18c: dadd
      // 18d: dstore 21
      // 18f: aload 8
      // 191: iload 10
      // 193: ifeq 1e6
      // 196: ifnull 1cb
      // 199: goto 1a7
      // 19c: ldc2_w 3043385594304131470
      // 19f: lload 6
      // 1a1: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: athrow
      // 1a7: dload 21
      // 1a9: aload 8
      // 1ab: ldc2_w 3041989664132614993
      // 1ae: lload 6
      // 1b0: invokedynamic É (Ljava/lang/Object;JJ)D bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: ldc2_w 1.0E-9
      // 1b8: dsub
      // 1b9: dcmpg
      // 1ba: ifge 1e7
      // 1bd: goto 1cb
      // 1c0: ldc2_w 3043385594304131470
      // 1c3: lload 6
      // 1c5: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ca: athrow
      // 1cb: new a/Md
      // 1ce: dup
      // 1cf: aload 11
      // 1d1: aload 12
      // 1d3: dload 21
      // 1d5: invokespecial a/Md.<init> (La/mz;La/mz;D)V
      // 1d8: goto 1e6
      // 1db: ldc2_w 3043385594304131470
      // 1de: lload 6
      // 1e0: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/nM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: athrow
      // 1e6: areturn
      // 1e7: aload 8
      // 1e9: areturn
      // try (43 -> 48): 49 java/lang/MatchException
      // try (46 -> 54): 55 java/lang/MatchException
      // try (59 -> 63): 63 java/lang/MatchException
      // try (174 -> 178): 179 java/lang/MatchException
      // try (177 -> 192): 193 java/lang/MatchException
      // try (183 -> 203): 204 java/lang/MatchException
   }

   public static void A(int var0) {
      R = var0;
   }

   public static int o() {
      return R;
   }

   public static int C() {
      int var0 = o();
      return var0 == 0 ? 40 : 0;
   }

   static {
      long var11 = a ^ 92152994624193L;
      a();
      b<"D">(0, -8175295930233854765L, var11);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[7];
      int var3 = 0;
      String var4 = "ª9õ&ù\u0015q+\"\u009f\n.\\°7=\u0096ÇØó[\u000e1»¢ãë@¬\"çÏ8|¥¿X\u009b\u0007\f";
      int var5 = "ª9õ&ù\u0015q+\"\u009f\n.\\°7=\u0096ÇØó[\u000e1»¢ãë@¬\"çÏ8|¥¿X\u009b\u0007\f".length();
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

                  var4 = "Û|µ.l´,þ.HB(fr_ ";
                  var5 = "Û|µ.l´,þ.HB(fr_ ".length();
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

   private static MatchException a(MatchException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 9093;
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
         throw new RuntimeException("a/nM", var15);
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
         throw new RuntimeException("a/nM" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 56;
         case 1 -> 43;
         case 2 -> 16;
         case 3 -> 60;
         case 4 -> 4;
         case 5 -> 23;
         case 6 -> 44;
         case 7 -> 42;
         case 8 -> 46;
         case 9 -> 39;
         case 10 -> 30;
         case 11 -> 13;
         case 12 -> 49;
         case 13 -> 40;
         case 14 -> 7;
         case 15 -> 53;
         case 16 -> 1;
         case 17 -> 3;
         case 18 -> 36;
         case 19 -> 18;
         case 20 -> 33;
         case 21 -> 22;
         case 22 -> 20;
         case 23 -> 19;
         case 24 -> 62;
         case 25 -> 24;
         case 26 -> 2;
         case 27 -> 38;
         case 28 -> 10;
         case 29 -> 5;
         case 30 -> 15;
         case 31 -> 47;
         case 32 -> 12;
         case 33 -> 11;
         case 34 -> 14;
         case 35 -> 48;
         case 36 -> 29;
         case 37 -> 41;
         case 38 -> 25;
         case 39 -> 58;
         case 40 -> 63;
         case 41 -> 9;
         case 42 -> 55;
         case 43 -> 45;
         case 44 -> 54;
         case 45 -> 37;
         case 46 -> 27;
         case 47 -> 0;
         case 48 -> 57;
         case 49 -> 35;
         case 50 -> 8;
         case 51 -> 21;
         case 52 -> 32;
         case 53 -> 28;
         case 54 -> 61;
         case 55 -> 26;
         case 56 -> 17;
         case 57 -> 6;
         case 58 -> 59;
         case 59 -> 50;
         case 60 -> 31;
         case 61 -> 34;
         case 62 -> 51;
         default -> 52;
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
      e[0] = "'O|H";
      e[1] = int.class;
      f[1] = "java/lang/Integer";
      e[2] = "Z\u001f\u000fW";
      e[3] = double.class;
      f[3] = "java/lang/Double";
      e[4] = "J!\u0017=";
      e[5] = "X\"&F";
      e[6] = void.class;
      f[6] = "java/lang/Void";
      e[7] = "q\u0019\u001eq";
      e[8] = boolean.class;
      f[8] = "java/lang/Boolean";
      e[9] = "vE\fwEj\u0003e\u0007xT%bk\fsP\u007f\u0016";
      e[10] = "4\f1F";
      e[11] = "\u001b#6V#a\u0010,'\u0019@l\u0005!(run\u001424^bc";
      e[12] = "PrO\u000f";
      e[13] = "M\u0011?v";
      e[14] = "\u0004ee\bc\bqEn\u0007rG\u0010Ke\fv\u001dd";
      e[15] = "$HO5p\u001eQhD:aQ0fO1e\u000bD";
      e[16] = "+\u001b\u0004V";
      e[17] = "16";
      e[18] = "'[gKP~R{lDA13ugOEkG";
      e[19] = "1']Z|1D\u0007VUm~%\t]^i$Q";
      e[20] = "Y[o'\bG,{d(\u0019\bMuo#\u001dR9";
      e[21] = "f\\MuA\u0019mS\\: \u0017fXX`";
      e[22] = "Y=\u0006=W\u001fVa\u001d;/\u001dh?\u001fcQY\u00069\u001c&N";
      e[23] = "ClSOAO\u001f>V1e\u007f^5[A\u0012\u001dJnJ1";
      e[24] = "}\u0015Q\r\u0007mrIJ\u000b\u007fEL\u0017HS\u0001+\"\u0011K\u0016\u001e";
      e[25] = "LU\rJD~\u000b\u0002\bL&<4h\rB\u001b:O\u0006\u000bA^%s";
      e[26] = "\u001f\u0007OV'W\u001cE_R\u0017N#EM^{\u000eS\nO^&6\u001f\u0005Y\\~V_\u0018\u000e\n\u0017";
      e[27] = "K\u001ac\tZ=\t\u001a$\u0002bf9 d\t\bv\u0010Q'\u0014\u0012dp";
      e[28] = "G\u001f\u0014W]q\u0004\u0002\u000eE=\\~W\u001b\u001aC<\u0010Q\u0018_\\";
      e[29] = "\bt5c\u000e4Ki/qn/1?-y\u001e%@|0c\fE\bt5c\u000e4Ki/qn";
      e[30] = "qt\rCLY~(\u0016E4~@v\u0014\u001dJ\u001f.p\u0017XU";
      e[31] = "Ovn`K(\u0013$k\u001e\\\u0018A&)\u007f\u0015t\\2dt$\"Ivh\"J$J3w\u001e";
      e[32] = "\"T\u0017)Z]~\u0006\u0012W[m,\u0004P6\u0004\u00011\u0010\u001d=5Q<\u0004\u0001>U\u0011!SWW";
      e[33] = "\u0001\f`[T\u0004C\f'Pl_\u00006g[\u0006OZG$F\u001c]:";
      e[34] = "+wS\u0010`Ng-T\u0012^^GJ\u0006\u00034Nw;E\u001e.\\\u0017";
      e[35] = "E/5V$\u0007\u0019}0(\u00027Xv=XwUL-,(wJK|$H7W\u001c*M";
      e[36] = "\u0018\u0006B\b\u001c\u001f\u001bDR\f,\u001e$D@\u0000@FT\u000bB\u0000\u001d~";
      e[37] = "KI\u0000\u0001h@\u0017\u001b\u0005\u007f~pE\u0019G\u001e6\u001cX\r\n\u0015\u0007JMI\u0006CiLN\f\u0019\u007f";
      e[38] = "^\u001c1 aV\u0002N4^\u007ffPLv??\nMX;4\u000eY\u0000\u001b$<4\u001eW\u001e\"^";
      e[39] = "#\u001aU*ts XE.D[\u001fXW\"(*o\u0017U\"u\u0012";
      e[40] = "[4g\u001du6\u0018)}\u000f\u0015\u0018b|hPk{\fzk\u0015t";
      e[41] = "NO/&\u001d-A\u00134 e\u0016\u007fM6x\u001bk\u0011K5=\u0004";
      e[42] = "fG\u0018l\u0000%*\u001d\u001fn>5\u000bzM\u007fT%:\u000b\u000ebN7Z";
      e[43] = "</wF7*~/0M\u000fO\u0007/,\tq-i)/Ln\u0011>g#Do`}z9V\u000f";
      e[44] = "D\u000e\u0001N3g\bT\u0006L\rEx\t\b\u0012s+\u0016\u000f\u000bWl\u0017AA\u0007_mf\u0002\\\u001dM\r";
      e[45] = "U\u0019{&)@ZE` QQd\u001bbx/\u0006\n\u001da=0";
      e[46] = "P]!*YiCN/06I:[/,Fb^An?Q";
      e[47] = "};\u00151\u001b3rg\u000e7c\u0005L9\fo\u001du\"?\u000f*\u0002";
      e[48] = "\u0004+A\u001cM\u001eG6[\u000e--=`Y\u0006]\u000fL#D\u001cOo\u0007<\u0016\u0012\u0011\u0001\u0001?S\r-";
      e[49] = "mFaFA41\u0014d8I\u0004p\u001fiH\u0012fdDx8";
      e[50] = "n\u0010\u0010E\u0007D2B\u0015;\u0016t`@WZY\u0018}T\u001aQhNh\u0010\u0016\u0007\u0006HkU\t;";
      e[51] = "k;L'^e03]}bJ[eU%\u001c55cV`\u0003\ta:\rf^gg9Hyb4\"3\\ \u0012{ 3\u0001\u0018";
      e[52] = "tR+=8R(\u0000.C>bz\u0002l\"f\u000eg\u0016!)WXrR-\u007f9^q\u00172C";
      e[53] = "[hACB\u0015\u0007:D=D%\u0007,K\rLNWn^\u0000-\u001aA'\t\\FJ\u00032\u0004=";
      e[54] = ",'S!\u0016\fw/B{*\u0007\u001cyJ#T\\r\u007fIfK`&&\u0012`\u0016\u000e %W\u007f*Zy~Q\"D\\z;N\u001e\u0010\u0005!=\u0013p\u0016\u0006d\"/";
      e[55] = "#C\u0001:ZE`^\u001b(:P\u001a\u000b\u000ewD\bt\r\r2[";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, nM.class.getClassLoader());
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
            var12 = b(1531295304236287L, 0L);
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
            var23 = b(1531295304236287L, 0L);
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
            var23 = b(1531295304236287L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 207 && var8 != 197 && var8 != 224 && var8 != 'O') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 201) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'D') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 207) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 197) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 224) {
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
         throw new RuntimeException("a/nM" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
