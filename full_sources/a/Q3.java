package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class Q3 {
   private static final int f;
   private static final int g;
   private static final iq[] e;
   private static final long a = odd.pk(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] h = new Object[60];
   private static final String[] i = new String[60];

   @Nullable lz O(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast a/wX
      // 007: astore 2
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast a/il
      // 00e: astore 7
      // 010: dup
      // 011: bipush 1
      // 012: aaload
      // 013: checkcast a/SI
      // 016: astore 8
      // 018: dup
      // 019: bipush 3
      // 01a: aaload
      // 01b: checkcast java/lang/Long
      // 01e: invokevirtual java/lang/Long.longValue ()J
      // 021: lstore 3
      // 022: dup
      // 023: bipush 4
      // 024: aaload
      // 025: checkcast java/lang/Double
      // 028: invokevirtual java/lang/Double.doubleValue ()D
      // 02b: dstore 5
      // 02d: pop
      // 02e: getstatic a/Q3.a J
      // 031: lload 3
      // 032: lxor
      // 033: lstore 3
      // 034: lload 3
      // 035: dup2
      // 036: ldc2_w 69038178734785
      // 039: lxor
      // 03a: lstore 9
      // 03c: dup2
      // 03d: ldc2_w 6360012570050
      // 040: lxor
      // 041: lstore 11
      // 043: pop2
      // 044: ldc2_w -9064720534133513519
      // 047: lload 3
      // 048: invokedynamic á (JJ)Ljava/lang/String; bsm=a/Q3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: aload 7
      // 04f: aload 2
      // 050: ldc2_w -9063676185857792773
      // 053: lload 3
      // 054: invokedynamic è (Ljava/lang/Object;Ljava/lang/Object;JJ)La/n4; bsm=a/Q3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: astore 14
      // 05b: astore 13
      // 05d: aload 14
      // 05f: aload 13
      // 061: ifnonnull 08b
      // 064: ldc2_w -9064763168772760542
      // 067: lload 3
      // 068: invokedynamic è (Ljava/lang/Object;JJ)Z bsm=a/Q3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: ifne 089
      // 070: goto 07d
      // 073: ldc2_w -9063618345631195532
      // 076: lload 3
      // 077: invokedynamic á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Q3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: athrow
      // 07d: aconst_null
      // 07e: areturn
      // 07f: ldc2_w -9063618345631195532
      // 082: lload 3
      // 083: invokedynamic á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Q3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: athrow
      // 089: aload 14
      // 08b: aload 7
      // 08d: aload 2
      // 08e: ldc2_w -9063723988282148919
      // 091: lload 3
      // 092: invokedynamic è (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)La/Kr; bsm=a/Q3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: astore 15
      // 099: aload 15
      // 09b: ldc2_w -9062703741253216160
      // 09e: lload 3
      // 09f: invokedynamic è (Ljava/lang/Object;JJ)Z bsm=a/Q3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: ifeq 0b3
      // 0a7: aconst_null
      // 0a8: areturn
      // 0a9: ldc2_w -9063618345631195532
      // 0ac: lload 3
      // 0ad: invokedynamic á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Q3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: athrow
      // 0b3: aload 0
      // 0b4: aload 2
      // 0b5: aload 15
      // 0b7: ldc2_w -9065734939795587968
      // 0ba: lload 3
      // 0bb: invokedynamic è (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/Q3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: lload 9
      // 0c2: dup2_x1
      // 0c3: pop2
      // 0c4: bipush 3
      // 0c5: anewarray 4
      // 0c8: dup_x1
      // 0c9: swap
      // 0ca: bipush 2
      // 0cb: swap
      // 0cc: aastore
      // 0cd: dup_x2
      // 0ce: dup_x2
      // 0cf: pop
      // 0d0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d3: bipush 1
      // 0d4: swap
      // 0d5: aastore
      // 0d6: dup_x1
      // 0d7: swap
      // 0d8: bipush 0
      // 0d9: swap
      // 0da: aastore
      // 0db: ldc2_w -9065437991772953520
      // 0de: lload 3
      // 0df: invokedynamic è (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/Q3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: astore 16
      // 0e6: aload 16
      // 0e8: invokeinterface java/util/List.isEmpty ()Z 1
      // 0ed: ifeq 0fc
      // 0f0: aconst_null
      // 0f1: areturn
      // 0f2: ldc2_w -9063618345631195532
      // 0f5: lload 3
      // 0f6: invokedynamic á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Q3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: athrow
      // 0fc: dload 5
      // 0fe: dload 5
      // 100: dmul
      // 101: dstore 17
      // 103: aload 8
      // 105: ldc2_w -9064224256622192270
      // 108: lload 3
      // 109: invokedynamic è (Ljava/lang/Object;JJ)La/mz; bsm=a/Q3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: astore 19
      // 110: new java/util/ArrayList
      // 113: dup
      // 114: invokespecial java/util/ArrayList.<init> ()V
      // 117: astore 20
      // 119: aload 16
      // 11b: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 120: astore 21
      // 122: aload 21
      // 124: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 129: ifeq 19a
      // 12c: aload 21
      // 12e: lconst_0
      // 12f: lload 3
      // 130: lcmp
      // 131: ifge 13e
      // 134: aload 13
      // 136: ifnonnull 1ce
      // 139: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 13e: checkcast a/W5
      // 141: astore 22
      // 143: aload 13
      // 145: aload 20
      // 147: aload 19
      // 149: aload 22
      // 14b: sipush 26164
      // 14e: ldc2_w 7767804401100701636
      // 151: lload 3
      // 152: lxor
      // 153: invokedynamic w (IJ)I bsm=a/Q3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: ldc2_w -9064528825159426845
      // 15b: lload 3
      // 15c: invokedynamic á (Ljava/lang/Object;Ljava/lang/Object;IJJ)Ljava/util/List; bsm=a/Q3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: invokeinterface java/util/List.addAll (Ljava/util/Collection;)Z 2
      // 166: pop
      // 167: ifnull 122
      // 16a: lload 3
      // 16b: lconst_0
      // 16c: lcmp
      // 16d: iflt 1d0
      // 170: ldc2_w -9064426768557625179
      // 173: lload 3
      // 174: invokedynamic á (JJ)Z bsm=a/Q3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: lconst_1
      // 17a: lload 3
      // 17b: lcmp
      // 17c: ifge 183
      // 17f: ifeq 190
      // 182: bipush 0
      // 183: goto 191
      // 186: ldc2_w -9063618345631195532
      // 189: lload 3
      // 18a: invokedynamic á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Q3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: athrow
      // 190: bipush 1
      // 191: ldc2_w -9064303678804594287
      // 194: lload 3
      // 195: invokedynamic á (ZJJ)V bsm=a/Q3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: aload 0
      // 19b: aload 20
      // 19d: aload 2
      // 19e: lload 11
      // 1a0: aload 16
      // 1a2: bipush 4
      // 1a3: anewarray 4
      // 1a6: dup_x1
      // 1a7: swap
      // 1a8: bipush 3
      // 1a9: swap
      // 1aa: aastore
      // 1ab: dup_x2
      // 1ac: dup_x2
      // 1ad: pop
      // 1ae: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b1: bipush 2
      // 1b2: swap
      // 1b3: aastore
      // 1b4: dup_x1
      // 1b5: swap
      // 1b6: bipush 1
      // 1b7: swap
      // 1b8: aastore
      // 1b9: dup_x1
      // 1ba: swap
      // 1bb: bipush 0
      // 1bc: swap
      // 1bd: aastore
      // 1be: ldc2_w -9065257674940906250
      // 1c1: lload 3
      // 1c2: invokedynamic è (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Q3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: aload 20
      // 1c9: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 1ce: astore 21
      // 1d0: aload 21
      // 1d2: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1d7: ifeq 2d5
      // 1da: aload 21
      // 1dc: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1e1: checkcast a/mz
      // 1e4: astore 22
      // 1e6: aload 19
      // 1e8: aload 13
      // 1ea: ifnonnull 21f
      // 1ed: aload 22
      // 1ef: ldc2_w -9064118003915558062
      // 1f2: lload 3
      // 1f3: invokedynamic è (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/Q3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: dload 17
      // 1fa: dcmpl
      // 1fb: ifle 21d
      // 1fe: goto 20b
      // 201: ldc2_w -9063618345631195532
      // 204: lload 3
      // 205: invokedynamic á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Q3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20a: athrow
      // 20b: aload 13
      // 20d: ifnull 1d0
      // 210: goto 21d
      // 213: ldc2_w -9063618345631195532
      // 216: lload 3
      // 217: invokedynamic á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Q3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21c: athrow
      // 21d: aload 19
      // 21f: aload 19
      // 221: aload 22
      // 223: ldc2_w -9063888980675689171
      // 226: lload 3
      // 227: invokedynamic á (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mz; bsm=a/Q3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22c: ldc2_w -9064554769963316793
      // 22f: lload 3
      // 230: invokedynamic $ (JJ)La/E3; bsm=a/Q3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 235: ldc2_w -9065559668505055005
      // 238: lload 3
      // 239: invokedynamic $ (JJ)La/gA; bsm=a/Q3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23e: aload 8
      // 240: ldc2_w -9065355414911425612
      // 243: lload 3
      // 244: invokedynamic á (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)La/y_; bsm=a/Q3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 249: astore 23
      // 24b: aload 7
      // 24d: aload 23
      // 24f: ldc2_w -9064356699353040641
      // 252: lload 3
      // 253: invokedynamic è (Ljava/lang/Object;Ljava/lang/Object;JJ)La/lz; bsm=a/Q3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 258: astore 24
      // 25a: aload 24
      // 25c: lload 3
      // 25d: lconst_0
      // 25e: lcmp
      // 25f: iflt 298
      // 262: aload 13
      // 264: ifnonnull 298
      // 267: ldc2_w -9065206804901321388
      // 26a: lload 3
      // 26b: invokedynamic è (Ljava/lang/Object;JJ)La/IC; bsm=a/Q3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 270: ldc2_w -9064891433140297289
      // 273: lload 3
      // 274: invokedynamic $ (JJ)La/IC; bsm=a/Q3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 279: if_acmpne 2d0
      // 27c: goto 289
      // 27f: ldc2_w -9063618345631195532
      // 282: lload 3
      // 283: invokedynamic á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Q3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 288: athrow
      // 289: aload 24
      // 28b: goto 298
      // 28e: ldc2_w -9063618345631195532
      // 291: lload 3
      // 292: invokedynamic á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Q3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 297: athrow
      // 298: aload 13
      // 29a: ifnonnull 2cf
      // 29d: ldc2_w -9063784148770303400
      // 2a0: lload 3
      // 2a1: invokedynamic è (Ljava/lang/Object;JJ)La/wX; bsm=a/Q3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a6: aload 2
      // 2a7: ldc2_w -9062724705980319470
      // 2aa: lload 3
      // 2ab: invokedynamic è (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Q3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b0: ifeq 2d0
      // 2b3: goto 2c0
      // 2b6: ldc2_w -9063618345631195532
      // 2b9: lload 3
      // 2ba: invokedynamic á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Q3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bf: athrow
      // 2c0: aload 24
      // 2c2: goto 2cf
      // 2c5: ldc2_w -9063618345631195532
      // 2c8: lload 3
      // 2c9: invokedynamic á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Q3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ce: athrow
      // 2cf: areturn
      // 2d0: aload 13
      // 2d2: ifnull 1d0
      // 2d5: lconst_0
      // 2d6: lload 3
      // 2d7: lcmp
      // 2d8: ifgt 1d0
      // 2db: aconst_null
      // 2dc: areturn
      // try (53 -> 60): 61 a/Pl
      // try (56 -> 67): 67 a/Pl
      // try (78 -> 85): 85 a/Pl
      // try (121 -> 126): 126 a/Pl
      // try (174 -> 188): 188 a/Pl
      // try (238 -> 248): 249 a/Pl
      // try (241 -> 255): 256 a/Pl
      // try (283 -> 297): 298 a/Pl
      // try (290 -> 303): 304 a/Pl
      // try (308 -> 318): 319 a/Pl
      // try (310 -> 324): 325 a/Pl
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Irreducible bytecode was duplicated to produce valid code
   private List a(Object[] var1) {
      long var4 = (Long)var1[1];
      wX var2 = (wX)var1[0];
      List var3 = (List)var1[2];
      var4 = a ^ var4;
      ArrayList var7 = new ArrayList(var3.size());
      String var10000 = b<"á">(-5131114648018528216L, var4);
      Iterator var8 = var3.iterator();
      String var6 = var10000;

      label40:
      while (var8.hasNext()) {
         W5 var9 = (W5)var8.next();
         if (var4 <= -8884776007612630239L) {
            try {
               if (var6 == null) {
                  continue;
               }
            } catch (Pl var12) {
               throw b<"á">(var12, -5129962847006792563L, var4);
            }

            if (var4 > 0L) {
               break;
            }
         }

         do {
            try {
               if (var6 != null) {
                  return var7;
               }

               var7.add(
                  b<"è">(
                     var9,
                     b<"è">(var2, -5130542226696049075L, var4),
                     b<"è">(var2, -5129834271126923023L, var4),
                     b<"è">(var2, -5131070968689403535L, var4),
                     -5129911709906376555L,
                     var4
                  )
               );
            } catch (Pl var11) {
               throw b<"á">(var11, -5129962847006792563L, var4);
            }

            try {
               if (var6 == null) {
                  continue label40;
               }
            } catch (Pl var10) {
               throw b<"á">(var10, -5129962847006792563L, var4);
            }
         } while (var4 <= 0L);
         break;
      }

      return var7;
   }

   private void a(Object[] var1) {
      List var3 = (List)var1[3];
      long var4 = (Long)var1[2];
      var4 = a ^ var4;
      String var10000 = b<"á">(1714083012932138795L, var4);
      Random var8 = new Random(b<"è">((wX)var1[1], 1714873289357242030L, var4));
      String var7 = var10000;
      int var9 = 0;

      while (var9 < a<"w">(27992, 3795810955321057619L ^ var4)) {
         W5 var10 = (W5)var3.get(var8.nextInt(var3.size()));
         iq var11 = e[var8.nextInt(e.length)];
         ((List)var1[0]).add(b<"á">(var10, var11, var8.nextDouble(), var8.nextDouble(), 1714409773244880619L, var4));
         var9++;
         if (var7 != null) {
            break;
         }
      }
   }

   static {
      long var11 = a ^ 129605520389724L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[4];
      int var3 = 0;
      String var4 = "Ë\u001e\rb*¤Hdn`É\u0005!î3Þ";
      int var5 = "Ë\u001e\rb*¤Hdn`É\u0005!î3Þ".length();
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
                     g = a<"w">(5209, var11 ^ 5580622302749037043L);
                     f = a<"w">(9411, var11 ^ 4255824496048152936L);
                     e = b<"á">(6803089743705326360L, var11);
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "\u0081Sl;\u0090Qáû@\u000be²êÑ Ã";
                  var5 = "\u0081Sl;\u0090Qáû@\u000be²êÑ Ã".length();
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

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 23502;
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
         throw new RuntimeException("a/Q3", var15);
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
         throw new RuntimeException("a/Q3" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 33;
         case 1 -> 39;
         case 2 -> 53;
         case 3 -> 13;
         case 4 -> 23;
         case 5 -> 3;
         case 6 -> 16;
         case 7 -> 62;
         case 8 -> 25;
         case 9 -> 57;
         case 10 -> 55;
         case 11 -> 9;
         case 12 -> 61;
         case 13 -> 58;
         case 14 -> 40;
         case 15 -> 60;
         case 16 -> 19;
         case 17 -> 46;
         case 18 -> 42;
         case 19 -> 37;
         case 20 -> 4;
         case 21 -> 29;
         case 22 -> 14;
         case 23 -> 50;
         case 24 -> 15;
         case 25 -> 10;
         case 26 -> 12;
         case 27 -> 36;
         case 28 -> 28;
         case 29 -> 34;
         case 30 -> 26;
         case 31 -> 52;
         case 32 -> 38;
         case 33 -> 8;
         case 34 -> 0;
         case 35 -> 30;
         case 36 -> 6;
         case 37 -> 22;
         case 38 -> 44;
         case 39 -> 63;
         case 40 -> 1;
         case 41 -> 24;
         case 42 -> 27;
         case 43 -> 21;
         case 44 -> 5;
         case 45 -> 56;
         case 46 -> 47;
         case 47 -> 51;
         case 48 -> 45;
         case 49 -> 31;
         case 50 -> 43;
         case 51 -> 32;
         case 52 -> 2;
         case 53 -> 18;
         case 54 -> 41;
         case 55 -> 7;
         case 56 -> 59;
         case 57 -> 17;
         case 58 -> 11;
         case 59 -> 20;
         case 60 -> 35;
         case 61 -> 48;
         case 62 -> 49;
         default -> 54;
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
      h[0] = "y=Z\"";
      h[1] = boolean.class;
      i[1] = "java/lang/Boolean";
      h[2] = "=ku\u0014";
      h[3] = "7h\u0017n\u001ea<g\u0006!\u007fo7l\u0002{";
      h[4] = "4kZp";
      h[5] = "\u0014\u000b\u0001nj\na+\na{E\u0000%\u0001j\u007f\u001ft";
      h[6] = "=\u000b*1\u0016\u0014#\u00030~t\b$\u001e";
      h[7] = "dtrb";
      h[8] = "r/\\A";
      h[9] = "\u0010i\tocmeI\u0002`r\"\u0004G\tkvxp";
      h[10] = void.class;
      i[10] = "java/lang/Void";
      h[11] = "\u0010\u001b\u00129";
      h[12] = "\u0015\ta,";
      h[13] = "`RnJ";
      h[14] = double.class;
      i[14] = "java/lang/Double";
      h[15] = "S'+t";
      h[16] = "\u001c&Zb";
      h[17] = int.class;
      i[17] = "java/lang/Integer";
      h[18] = "T%\u001b\u000f";
      h[19] = "{4\u0019C";
      h[20] = "(\u0017W%";
      h[21] = "\u0012_!?";
      h[22] = "v6mn";
      h[23] = ";bL@";
      h[24] = "(*J6";
      h[25] = "\u0012TfU";
      h[26] = "\b\u001f\\\b\fm\u0003\u0010MGqu\u0010\u0017D\u000e";
      h[27] = "[[\u001c\n";
      h[28] = "O\u0000\u001e\u001e";
      h[29] = "%\beyB^E";
      h[30] = "k\u0011xFu^8\u0017c9x\"<\u0013k\u00076Ze\u0019e[\t";
      h[31] = "\u0006YaP)fG\ng\u0016CaFKo\n8\f\u0005]7\u0001(pG_;\u001fC5\u0005[8Q;l\u000fUdn";
      h[32] = "4\u001c\n{\u0012\u000e4W\u0017a.r\u0004\u0017\u0000~\u0015J{\u0016\u0015}D7";
      h[33] = "y1pKz:65n\u001cKxHh4Lu?01>B)\u0000w24Q6?q`2@K";
      h[34] = "a\u0000BUF7`\u0015A\u0004;\u0011QZL\n\u00005.[Y\tQH8\u0000\\\u0014C%!\u000b\u001e\u000e;";
      h[35] = " 6>[{\u0017ae8\u001d\u0011\"\u001927[,\u001c&f \ba}";
      h[36] = "\u0004\u0005cA\u001d!\u0017]bW,\u0004n\f7Z\u00170\u0011\r\"YFM\u0004^7E\u001d&\rE/F,&\u0000\u0002`_\u0013r\u0017Q->\u0010rP[&\u000fS#\u0003B]";
      h[37] = "\"C@[[;4AN\u000ee$NKV\u0010\\f-]T\u001e\t";
      h[38] = "K;\u0010mZsDqS(>n&/\fl@4\u0017q\n:X\u000b\u001a0\u0006lAj_9\b1>";
      h[39] = "b@=#g#-D#tVPS\u0019y$h&+@s*4\u0019";
      h[40] = "ry\u0015bz\u007f}3V'\u001e@\u001f:\u0006? mu{U9f\u0007rb\u0003&$xz~\u0002;\u001e";
      h[41] = "(GX\u001b\u000b5 [Y\u00061\u000eEI\t\u001bR&;\u001dI\u0004\fJ|IU[[ =\u001aS\u001d1$}XM\u0019Mw{C2";
      h[42] = "W@8g2_^[ d\u0003r=K8fyLPR3$c4TH(f{YMCj|\u0003]WX(dnD\\\u001a2\u001ciVWYcw`MOZR";
      h[43] = "wn\u000b\u00165x6+B\u001d\nrL4CGad37\u001c\u00173\u001b,l\u0011Fud/3A\u0014\n";
      h[44] = "H>qE) \tmw\u0003C*\u0018*v0$&\u001cQ}\u0015}w\u0010n)\u0002.:q";
      h[45] = "8m8`SDy>>&9i\u0001i1`\u0004O>=&3I.";
      h[46] = " ,QBW\fe%_\u001f(\u0007\u001cdT\u001e\u0016\u0007v%\u0007\u0018Pm";
      h[47] = "\u001cu.22t\u0007'\"7\u000bG~t.50p\u0001u;6a\rN. jvrO;#;\u000b=\u0014 \u007f,t<\u0001#.Q";
      h[48] = "9Chj\u001bKgE>r$#W\u00139p\u001f\u0007(\u0012,sNzgI7/Y\u0005f\\4~$\u00163Qj*G\u00001_?\u0014HB:M-kV\u001f0JS$\u001f\u001a6\u001fj$T\u0007,#=t\u001f\u0004h\u0012crI\u001cW";
      h[49] = "<m2\u0016w\n}({\u001dH\u0000\u0007i#]/\u0007ck2\u00165i;h|J3Xx9/SH";
      h[50] = "\u0010\u007fsiUTUv}4*G,3h3GXPb%(W5";
      h[51] = "Hf\bGZ@\t#ALeJsb\u0019\f\u0002M\u0017`\bG\u0018#L?B\f\u0018\u001cJmD\u001de";
      h[52] = "T\u001e0#\u0014WN\t?}tH_\u0014 u\u000f6UM2i\u000e\u000bG\u0000g%t";
      h[53] = "%H\u001f\u0000\u0017WvN\u0004\u007f\u0000+wO_\u0018\u0010\u001a4\u001e\f\u0001k";
      h[54] = "!P\u001a~v\u001d2\b\u001bhG\u000bK\u0003Fk<@ \n]s?q)\u0007I:'\u00103\u0010FdG\u0018!\u0013^y*\u0001*QD\u0001.\u001b1\u0013\\l7\u0010s\t$1-\u0015p\u0014[08\u0016!i";
      h[55] = "aQG\u0002JB\u007f\fM\u00054L\r\u0005\u0012\u0001ZCr\u001bO\u000b]";
      h[56] = "s\u000f=d\u001de{\u0013<y'{\u001eWmw\u0019%f\u000egyE\u001a";
      h[57] = ").<ZH\u0004xc'J%1\u0014b,VH\u0015h3aMX";
      h[58] = "Rv~\u0011Gu\u0013%xW-Dkrw\u0011\u0010~T&`B]\u001f";
      h[59] = "\u001e\u0000r\u001fE8\u001e\u00065P'7~\u001e*\u001dI7\u0019\u001b.[[R";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, Q3.class.getClassLoader());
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
            var12 = b(237714113703094L, 0L);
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
            var23 = b(237714113703094L, 0L);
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
            var23 = b(237714113703094L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 210 && var8 != 'F' && var8 != '$' && var8 != 't') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 232) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 225) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 210) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'F') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == '$') {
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
         throw new RuntimeException("a/Q3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
