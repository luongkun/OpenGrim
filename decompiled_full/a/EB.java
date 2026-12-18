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
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class EB {
   private static final double u = 64.0;
   private static final long a = odd.gm(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] c = new Object[13];
   private static final String[] d = new String[13];

   public static List<zw> N(vC param0, List<List<wX>> param1, wX param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/EB.a J
      // 003: ldc2_w 76244638766189
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 17323501233768
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 35072982586094
      // 014: lxor
      // 015: lstore 7
      // 017: dup2
      // 018: ldc2_w 84690220346487
      // 01b: lxor
      // 01c: lstore 9
      // 01e: dup2
      // 01f: ldc2_w 83899954969035
      // 022: lxor
      // 023: lstore 11
      // 025: pop2
      // 026: ldc2_w -1249450381429533386
      // 029: lload 3
      // 02a: invokedynamic ð (JJ)[I bsm=a/EB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: aload 0
      // 030: aconst_null
      // 031: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 034: pop
      // 035: astore 13
      // 037: aload 1
      // 038: aconst_null
      // 039: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 03c: pop
      // 03d: aload 2
      // 03e: aconst_null
      // 03f: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 042: pop
      // 043: aload 0
      // 044: invokevirtual a/vC.j ()Ljava/util/List;
      // 047: astore 14
      // 049: aload 1
      // 04a: aload 13
      // 04c: ifnonnull 08f
      // 04f: invokeinterface java/util/List.size ()I 1
      // 054: aload 14
      // 056: invokeinterface java/util/List.size ()I 1
      // 05b: if_icmpeq 08d
      // 05e: goto 06b
      // 061: ldc2_w -1249621792145798330
      // 064: lload 3
      // 065: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/EB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: athrow
      // 06b: new java/lang/IllegalArgumentException
      // 06e: dup
      // 06f: aload 1
      // 070: invokeinterface java/util/List.size ()I 1
      // 075: aload 14
      // 077: invokeinterface java/util/List.size ()I 1
      // 07c: pop
      // 07d: pop
      // 07e: aconst_null
      // 07f: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 082: athrow
      // 083: ldc2_w -1249621792145798330
      // 086: lload 3
      // 087: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/EB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: athrow
      // 08d: aload 14
      // 08f: invokeinterface java/util/List.size ()I 1
      // 094: lload 9
      // 096: aload 1
      // 097: aload 0
      // 098: invokevirtual a/vC.E ()I
      // 09b: bipush 4
      // 09c: anewarray 4
      // 09f: dup_x1
      // 0a0: swap
      // 0a1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a4: bipush 3
      // 0a5: swap
      // 0a6: aastore
      // 0a7: dup_x1
      // 0a8: swap
      // 0a9: bipush 2
      // 0aa: swap
      // 0ab: aastore
      // 0ac: dup_x2
      // 0ad: dup_x2
      // 0ae: pop
      // 0af: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b2: bipush 1
      // 0b3: swap
      // 0b4: aastore
      // 0b5: dup_x1
      // 0b6: swap
      // 0b7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ba: bipush 0
      // 0bb: swap
      // 0bc: aastore
      // 0bd: invokestatic a/EB.j ([Ljava/lang/Object;)La/j4;
      // 0c0: astore 15
      // 0c2: lload 5
      // 0c4: aload 0
      // 0c5: aload 15
      // 0c7: aload 2
      // 0c8: bipush 4
      // 0c9: anewarray 4
      // 0cc: dup_x1
      // 0cd: swap
      // 0ce: bipush 3
      // 0cf: swap
      // 0d0: aastore
      // 0d1: dup_x1
      // 0d2: swap
      // 0d3: bipush 2
      // 0d4: swap
      // 0d5: aastore
      // 0d6: dup_x1
      // 0d7: swap
      // 0d8: bipush 1
      // 0d9: swap
      // 0da: aastore
      // 0db: dup_x2
      // 0dc: dup_x2
      // 0dd: pop
      // 0de: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e1: bipush 0
      // 0e2: swap
      // 0e3: aastore
      // 0e4: invokestatic a/EB.j ([Ljava/lang/Object;)Ljava/util/List;
      // 0e7: astore 16
      // 0e9: aload 16
      // 0eb: aload 0
      // 0ec: invokevirtual a/vC.v ()La/Kj;
      // 0ef: lload 7
      // 0f1: bipush 2
      // 0f2: anewarray 4
      // 0f5: dup_x2
      // 0f6: dup_x2
      // 0f7: pop
      // 0f8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fb: bipush 1
      // 0fc: swap
      // 0fd: aastore
      // 0fe: dup_x1
      // 0ff: swap
      // 100: bipush 0
      // 101: swap
      // 102: aastore
      // 103: invokestatic a/EB.q ([Ljava/lang/Object;)Ljava/util/Comparator;
      // 106: invokeinterface java/util/List.sort (Ljava/util/Comparator;)V 2
      // 10b: aload 16
      // 10d: aload 0
      // 10e: invokevirtual a/vC.E ()I
      // 111: aload 0
      // 112: invokevirtual a/vC.f ()I
      // 115: lload 11
      // 117: dup2_x1
      // 118: pop2
      // 119: bipush 4
      // 11a: anewarray 4
      // 11d: dup_x1
      // 11e: swap
      // 11f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 122: bipush 3
      // 123: swap
      // 124: aastore
      // 125: dup_x2
      // 126: dup_x2
      // 127: pop
      // 128: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 12b: bipush 2
      // 12c: swap
      // 12d: aastore
      // 12e: dup_x1
      // 12f: swap
      // 130: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 133: bipush 1
      // 134: swap
      // 135: aastore
      // 136: dup_x1
      // 137: swap
      // 138: bipush 0
      // 139: swap
      // 13a: aastore
      // 13b: invokestatic a/EB.r ([Ljava/lang/Object;)Ljava/util/List;
      // 13e: ldc2_w -1249575530549110921
      // 141: lload 3
      // 142: invokedynamic ð (JJ)Z bsm=a/EB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: ifne 163
      // 14a: bipush 5
      // 14b: newarray 10
      // 14d: ldc2_w -1249475126597966324
      // 150: lload 3
      // 151: invokedynamic ð (Ljava/lang/Object;JJ)V bsm=a/EB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: goto 163
      // 159: ldc2_w -1249621792145798330
      // 15c: lload 3
      // 15d: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/EB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: athrow
      // 163: areturn
      // try (41 -> 48): 49 java/lang/IllegalArgumentException
      // try (44 -> 64): 64 java/lang/IllegalArgumentException
      // try (132 -> 196): 197 java/lang/IllegalArgumentException
   }

   private static j4 j(Object[] param0) {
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
      // 00a: lstore 4
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast java/lang/Integer
      // 012: invokevirtual java/lang/Integer.intValue ()I
      // 015: istore 2
      // 016: dup
      // 017: bipush 3
      // 018: aaload
      // 019: checkcast java/lang/Integer
      // 01c: invokevirtual java/lang/Integer.intValue ()I
      // 01f: istore 3
      // 020: pop
      // 021: getstatic a/EB.a J
      // 024: lload 4
      // 026: lxor
      // 027: lstore 4
      // 029: ldc2_w -569394751334415482
      // 02c: lload 4
      // 02e: invokedynamic ð (JJ)[I bsm=a/EB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: new a/j4
      // 036: dup
      // 037: invokespecial a/j4.<init> ()V
      // 03a: astore 7
      // 03c: astore 6
      // 03e: bipush 0
      // 03f: istore 8
      // 041: iload 8
      // 043: iload 2
      // 044: if_icmpge 126
      // 047: aload 0
      // 048: bipush 2
      // 049: aaload
      // 04a: checkcast java/util/List
      // 04d: iload 8
      // 04f: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 054: checkcast java/util/List
      // 057: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 05c: astore 9
      // 05e: aload 9
      // 060: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 065: ifeq 117
      // 068: aload 9
      // 06a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 06f: checkcast a/wX
      // 072: astore 10
      // 074: aload 6
      // 076: lload 4
      // 078: lconst_1
      // 079: lcmp
      // 07a: iflt 123
      // 07d: aload 10
      // 07f: invokevirtual a/wX.W ()I
      // 082: iload 3
      // 083: invokestatic java/lang/Math.floorDiv (II)I
      // 086: istore 11
      // 088: ifnonnull 121
      // 08b: aload 10
      // 08d: invokevirtual a/wX.O ()I
      // 090: iload 3
      // 091: invokestatic java/lang/Math.floorDiv (II)I
      // 094: istore 12
      // 096: aload 6
      // 098: aload 10
      // 09a: invokevirtual a/wX.S ()I
      // 09d: iload 3
      // 09e: invokestatic java/lang/Math.floorDiv (II)I
      // 0a1: istore 13
      // 0a3: iload 11
      // 0a5: iload 12
      // 0a7: iload 13
      // 0a9: invokestatic a/wX.m (III)J
      // 0ac: lstore 14
      // 0ae: aload 7
      // 0b0: lload 14
      // 0b2: invokevirtual a/j4.o (J)Ljava/lang/Object;
      // 0b5: checkcast a/SB
      // 0b8: astore 16
      // 0ba: lload 4
      // 0bc: lconst_1
      // 0bd: lcmp
      // 0be: ifle 114
      // 0c1: ifnonnull 112
      // 0c4: aload 16
      // 0c6: lconst_0
      // 0c7: lload 4
      // 0c9: lcmp
      // 0ca: ifge 0fa
      // 0cd: ifnonnull 0f8
      // 0d0: goto 0de
      // 0d3: ldc2_w -569592536012218890
      // 0d6: lload 4
      // 0d8: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/EB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: athrow
      // 0de: new a/SB
      // 0e1: dup
      // 0e2: iload 2
      // 0e3: iload 11
      // 0e5: iload 12
      // 0e7: iload 13
      // 0e9: invokespecial a/SB.<init> (IIII)V
      // 0ec: astore 16
      // 0ee: aload 7
      // 0f0: lload 14
      // 0f2: aload 16
      // 0f4: invokevirtual a/j4.F (JLjava/lang/Object;)Ljava/lang/Object;
      // 0f7: pop
      // 0f8: aload 16
      // 0fa: iload 8
      // 0fc: aload 10
      // 0fe: bipush 2
      // 0ff: anewarray 4
      // 102: dup_x1
      // 103: swap
      // 104: bipush 1
      // 105: swap
      // 106: aastore
      // 107: dup_x1
      // 108: swap
      // 109: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 10c: bipush 0
      // 10d: swap
      // 10e: aastore
      // 10f: invokevirtual a/SB.k ([Ljava/lang/Object;)V
      // 112: aload 6
      // 114: ifnull 05e
      // 117: lconst_0
      // 118: lload 4
      // 11a: lcmp
      // 11b: ifge 121
      // 11e: iinc 8 1
      // 121: aload 6
      // 123: ifnull 041
      // 126: aload 7
      // 128: lconst_0
      // 129: lload 4
      // 12b: lcmp
      // 12c: ifge 054
      // 12f: areturn
      // try (89 -> 96): 97 java/lang/IllegalArgumentException
   }

   private static List j(Object[] var0) {
      j4 var3 = (j4)var0[2];
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      long var6 = var1 ^ 108812668264765L;
      long var8 = var1 ^ 52680614995096L;
      long var10 = var1 ^ 57847147502698L;
      long var12 = var1 ^ 48630254894223L;
      int[] var10000 = a<"ð">(3604666109906733465L, var1);
      List var15 = ((vC)var0[1]).j();
      ArrayList var16 = new ArrayList();
      int[] var14 = var10000;
      Iterator var17 = var3.a().iterator();

      do {
         while (var17.hasNext()) {
            SB var18 = (SB)var17.next();
            Object[] var10005 = new Object[]{null, null, var18, var15.size()};
            var10005[1] = var6;
            var10005[0] = var3;
            SB var19 = n(var10005);

            try {
               int[] var10002 = var19.f;
               if (!P(new Object[]{var12, var15, var10002}) && var14 == null) {
                  continue;
               }
            } catch (IllegalArgumentException var21) {
               throw a<"ð">(var21, 3604890005146425321L, var1);
            }

            wX var20 = var19.Z(new Object[0]);
            int[] var10007 = var19.f;
            double var23 = w(new Object[]{var15, var8, var10007});
            double var10006 = Math.sqrt(var20.G((wX)var0[3]));
            int[] var10009 = var19.f;
            var16.add(new zw(var20, var23, var10006, J(new Object[]{var10, var15, var10009})));
            if (var14 != null) {
               break;
            }
         }
      } while (1L >= var1);

      return var16;
   }

   private static SB n(Object[] param0) {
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
      // 004: checkcast a/SB
      // 007: astore 3
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 4
      // 013: pop
      // 014: getstatic a/EB.a J
      // 017: lload 4
      // 019: lxor
      // 01a: lstore 4
      // 01c: lload 4
      // 01e: dup2
      // 01f: ldc2_w 109781540468325
      // 022: lxor
      // 023: lstore 6
      // 025: pop2
      // 026: new a/SB
      // 029: dup
      // 02a: aload 0
      // 02b: bipush 3
      // 02c: aaload
      // 02d: checkcast java/lang/Integer
      // 030: invokevirtual java/lang/Integer.intValue ()I
      // 033: aload 3
      // 034: getfield a/SB.z I
      // 037: aload 3
      // 038: getfield a/SB.a I
      // 03b: aload 3
      // 03c: getfield a/SB.Y I
      // 03f: invokespecial a/SB.<init> (IIII)V
      // 042: astore 9
      // 044: ldc2_w -6197970921912151453
      // 047: lload 4
      // 049: invokedynamic ð (JJ)[I bsm=a/EB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: bipush -1
      // 04f: istore 10
      // 051: astore 8
      // 053: iload 10
      // 055: bipush 1
      // 056: if_icmpgt 127
      // 059: bipush -1
      // 05a: istore 11
      // 05c: iload 11
      // 05e: bipush 1
      // 05f: if_icmpgt 118
      // 062: aload 8
      // 064: lconst_0
      // 065: lload 4
      // 067: lcmp
      // 068: ifgt 124
      // 06b: ifnonnull 122
      // 06e: bipush -1
      // 06f: istore 12
      // 071: iload 12
      // 073: bipush 1
      // 074: if_icmpgt 109
      // 077: aload 0
      // 078: bipush 0
      // 079: aaload
      // 07a: checkcast a/j4
      // 07d: aload 3
      // 07e: getfield a/SB.z I
      // 081: iload 10
      // 083: iadd
      // 084: aload 3
      // 085: getfield a/SB.a I
      // 088: iload 11
      // 08a: iadd
      // 08b: aload 3
      // 08c: getfield a/SB.Y I
      // 08f: iload 12
      // 091: iadd
      // 092: invokestatic a/wX.m (III)J
      // 095: invokevirtual a/j4.o (J)Ljava/lang/Object;
      // 098: checkcast a/SB
      // 09b: astore 13
      // 09d: aload 8
      // 09f: lload 4
      // 0a1: lconst_1
      // 0a2: lcmp
      // 0a3: iflt 115
      // 0a6: ifnonnull 113
      // 0a9: aload 8
      // 0ab: ldc2_w -2228324840972923149
      // 0ae: lload 4
      // 0b0: lcmp
      // 0b1: ifge 106
      // 0b4: ifnonnull 104
      // 0b7: goto 0c5
      // 0ba: ldc2_w -6197763778130260973
      // 0bd: lload 4
      // 0bf: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/EB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: athrow
      // 0c5: aload 13
      // 0c7: ifnull 101
      // 0ca: goto 0d8
      // 0cd: ldc2_w -6197763778130260973
      // 0d0: lload 4
      // 0d2: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/EB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: athrow
      // 0d8: aload 9
      // 0da: lload 6
      // 0dc: aload 13
      // 0de: bipush 2
      // 0df: anewarray 4
      // 0e2: dup_x1
      // 0e3: swap
      // 0e4: bipush 1
      // 0e5: swap
      // 0e6: aastore
      // 0e7: dup_x2
      // 0e8: dup_x2
      // 0e9: pop
      // 0ea: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ed: bipush 0
      // 0ee: swap
      // 0ef: aastore
      // 0f0: invokevirtual a/SB.A ([Ljava/lang/Object;)V
      // 0f3: goto 101
      // 0f6: ldc2_w -6197763778130260973
      // 0f9: lload 4
      // 0fb: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/EB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: athrow
      // 101: iinc 12 1
      // 104: aload 8
      // 106: ifnull 071
      // 109: lconst_0
      // 10a: lload 4
      // 10c: lcmp
      // 10d: ifgt 113
      // 110: iinc 11 1
      // 113: aload 8
      // 115: ifnull 05c
      // 118: lconst_1
      // 119: lload 4
      // 11b: lcmp
      // 11c: ifge 122
      // 11f: iinc 10 1
      // 122: aload 8
      // 124: ifnull 053
      // 127: aload 9
      // 129: areturn
      // try (83 -> 95): 96 java/lang/IllegalArgumentException
      // try (89 -> 102): 103 java/lang/IllegalArgumentException
      // try (100 -> 125): 126 java/lang/IllegalArgumentException
   }

   private static boolean P(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast [I
      // 07: astore 3
      // 08: dup
      // 09: bipush 1
      // 0a: aaload
      // 0b: checkcast java/util/List
      // 0e: astore 4
      // 10: dup
      // 11: bipush 0
      // 12: aaload
      // 13: checkcast java/lang/Long
      // 16: invokevirtual java/lang/Long.longValue ()J
      // 19: lstore 1
      // 1a: pop
      // 1b: getstatic a/EB.a J
      // 1e: lload 1
      // 1f: lxor
      // 20: lstore 1
      // 21: ldc2_w -5454373150729383983
      // 24: lload 1
      // 25: invokedynamic ð (JJ)[I bsm=a/EB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: bipush 0
      // 2b: istore 6
      // 2d: astore 5
      // 2f: iload 6
      // 31: aload 4
      // 33: invokeinterface java/util/List.size ()I 1
      // 38: if_icmpge bd
      // 3b: aload 4
      // 3d: iload 6
      // 3f: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 44: checkcast a/fJ
      // 47: astore 7
      // 49: aload 5
      // 4b: lconst_1
      // 4c: lload 1
      // 4d: lcmp
      // 4e: ifgt ba
      // 51: ifnonnull b8
      // 54: aload 7
      // 56: invokevirtual a/fJ.PV ()Z
      // 59: aload 5
      // 5b: ifnonnull be
      // 5e: goto 6b
      // 61: ldc2_w -5454052241287523935
      // 64: lload 1
      // 65: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/EB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: athrow
      // 6b: ifeq b5
      // 6e: goto 7b
      // 71: ldc2_w -5454052241287523935
      // 74: lload 1
      // 75: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/EB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: aload 3
      // 7c: iload 6
      // 7e: iaload
      // 7f: aload 5
      // 81: ifnonnull b4
      // 84: goto 91
      // 87: ldc2_w -5454052241287523935
      // 8a: lload 1
      // 8b: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/EB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: athrow
      // 91: aload 7
      // 93: invokevirtual a/fJ._c ()I
      // 96: if_icmpge b5
      // 99: goto a6
      // 9c: ldc2_w -5454052241287523935
      // 9f: lload 1
      // a0: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/EB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: athrow
      // a6: bipush 0
      // a7: goto b4
      // aa: ldc2_w -5454052241287523935
      // ad: lload 1
      // ae: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/EB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: athrow
      // b4: ireturn
      // b5: iinc 6 1
      // b8: aload 5
      // ba: ifnull 2f
      // bd: bipush 1
      // be: ireturn
      // try (37 -> 47): 48 java/lang/IllegalArgumentException
      // try (43 -> 53): 54 java/lang/IllegalArgumentException
      // try (52 -> 63): 64 java/lang/IllegalArgumentException
      // try (58 -> 71): 72 java/lang/IllegalArgumentException
      // try (68 -> 77): 78 java/lang/IllegalArgumentException
   }

   private static double w(Object[] var0) {
      int[] var3 = (int[])var0[2];
      long var1 = (Long)var0[1];
      List var4 = (List)var0[0];
      var1 = a ^ var1;
      int[] var10000 = a<"ð">(3195637464024635334L, var1);
      double var6 = 0.0;
      int var8 = 0;
      int[] var5 = var10000;

      while (var8 < var4.size()) {
         fJ var9 = (fJ)var4.get(var8);

         label34: {
            label33: {
               label32: {
                  try {
                     var10000 = var5;
                     if (1L > var1) {
                        break label34;
                     }

                     if (var5 != null) {
                        break label33;
                     }

                     if (var3[var8] < var9._c()) {
                        break label32;
                     }
                  } catch (IllegalArgumentException var10) {
                     throw a<"ð">(var10, 3195395955694553526L, var1);
                  }

                  var6 += var9.ek() * var3[var8];
               }

               var8++;
            }

            var10000 = var5;
         }

         if (var10000 != null) {
            break;
         }
      }

      return var6;
   }

   private static Map J(Object[] var0) {
      List var4 = (List)var0[1];
      int[] var3 = (int[])var0[2];
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      int[] var10000 = a<"ð">(6101027443485978420L, var1);
      HashMap var6 = new HashMap();
      int[] var5 = var10000;
      int var7 = 0;

      label33:
      while (var7 < var4.size()) {
         do {
            try {
               if (1L <= var1) {
                  if (var5 != null) {
                     return var6;
                  }

                  var6.merge(((fJ)var4.get(var7)).gZ(), var3[var7], Math::max);
               }

               var7++;
               if (var5 == null) {
                  continue label33;
               }
            } catch (IllegalArgumentException var8) {
               throw a<"ð">(var8, 6100768652550648132L, var1);
            }
         } while (var1 <= 0L);

         return var6;
      }

      return var6;
   }

   private static Comparator q(Object[] var0) {
      long var1 = (Long)var0[1];
      var1 = a ^ var1;

      try {
         switch (CJ4.N[((Kj)var0[0]).ordinal()]) {
            case 1:
               return Comparator.comparingDouble(zw::yC);
            case 2:
               return Comparator.comparingDouble(zw::ym).reversed();
            case 3:
               return Comparator.<zw>comparingDouble(EB::b).reversed();
            default:
               throw new MatchException(null, null);
         }
      } catch (IllegalArgumentException var3) {
         throw a<"ð">(var3, 468713540494287727L, var1);
      }
   }

   private static double b(zw var0) {
      return var0.ym() / (1.0 + var0.yC() / 64.0);
   }

   private static List r(Object[] param0) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 4
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast java/lang/Integer
      // 012: invokevirtual java/lang/Integer.intValue ()I
      // 015: istore 5
      // 017: dup
      // 018: bipush 2
      // 019: aaload
      // 01a: checkcast java/lang/Long
      // 01d: invokevirtual java/lang/Long.longValue ()J
      // 020: lstore 1
      // 021: pop
      // 022: getstatic a/EB.a J
      // 025: lload 1
      // 026: lxor
      // 027: lstore 1
      // 028: ldc2_w 3289065019672712762
      // 02b: lload 1
      // 02c: invokedynamic ð (JJ)[I bsm=a/EB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: new java/util/ArrayList
      // 034: dup
      // 035: invokespecial java/util/ArrayList.<init> ()V
      // 038: astore 7
      // 03a: iload 5
      // 03c: i2l
      // 03d: getstatic a/EB.b J
      // 040: lmul
      // 041: lstore 8
      // 043: lload 8
      // 045: lload 8
      // 047: lmul
      // 048: lstore 10
      // 04a: aload 0
      // 04b: bipush 0
      // 04c: aaload
      // 04d: checkcast java/util/List
      // 050: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 055: astore 12
      // 057: astore 6
      // 059: aload 12
      // 05b: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 060: ifeq 170
      // 063: aload 12
      // 065: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 06a: checkcast a/zw
      // 06d: astore 13
      // 06f: aload 7
      // 071: aload 6
      // 073: ifnonnull 172
      // 076: invokeinterface java/util/List.size ()I 1
      // 07b: aload 6
      // 07d: ifnonnull 0bf
      // 080: goto 08d
      // 083: ldc2_w 3288867784783284298
      // 086: lload 1
      // 087: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/EB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: athrow
      // 08d: iload 4
      // 08f: if_icmplt 0b1
      // 092: goto 09f
      // 095: ldc2_w 3288867784783284298
      // 098: lload 1
      // 099: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/EB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: athrow
      // 09f: aload 6
      // 0a1: ifnull 170
      // 0a4: goto 0b1
      // 0a7: ldc2_w 3288867784783284298
      // 0aa: lload 1
      // 0ab: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/EB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: athrow
      // 0b1: bipush 0
      // 0b2: goto 0bf
      // 0b5: ldc2_w 3288867784783284298
      // 0b8: lload 1
      // 0b9: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/EB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: istore 14
      // 0c1: aload 7
      // 0c3: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0c8: astore 15
      // 0ca: aload 15
      // 0cc: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0d1: ifeq 13d
      // 0d4: aload 15
      // 0d6: aload 6
      // 0d8: ifnonnull 05b
      // 0db: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0e0: checkcast a/zw
      // 0e3: lconst_0
      // 0e4: lload 1
      // 0e5: lcmp
      // 0e6: ifgt 06d
      // 0e9: astore 16
      // 0eb: lconst_0
      // 0ec: lload 1
      // 0ed: lcmp
      // 0ee: ifgt 11a
      // 0f1: aload 6
      // 0f3: ifnonnull 11a
      // 0f6: aload 16
      // 0f8: invokevirtual a/zw.k3 ()La/wX;
      // 0fb: aload 13
      // 0fd: invokevirtual a/zw.k3 ()La/wX;
      // 100: invokevirtual a/wX.G (La/wq;)D
      // 103: lload 10
      // 105: l2d
      // 106: dcmpg
      // 107: ifge 125
      // 10a: goto 117
      // 10d: ldc2_w 3288867784783284298
      // 110: lload 1
      // 111: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/EB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: athrow
      // 117: bipush 1
      // 118: istore 14
      // 11a: aload 6
      // 11c: lconst_0
      // 11d: lload 1
      // 11e: lcmp
      // 11f: ifgt 127
      // 122: ifnull 13d
      // 125: aload 6
      // 127: ifnull 0ca
      // 12a: lload 1
      // 12b: lconst_1
      // 12c: lcmp
      // 12d: ifle 170
      // 130: goto 13d
      // 133: ldc2_w 3288867784783284298
      // 136: lload 1
      // 137: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/EB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: athrow
      // 13d: iload 14
      // 13f: aload 6
      // 141: ifnonnull 16a
      // 144: ifne 16b
      // 147: goto 154
      // 14a: ldc2_w 3288867784783284298
      // 14d: lload 1
      // 14e: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/EB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: athrow
      // 154: aload 7
      // 156: aload 13
      // 158: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 15d: goto 16a
      // 160: ldc2_w 3288867784783284298
      // 163: lload 1
      // 164: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/EB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: athrow
      // 16a: pop
      // 16b: aload 6
      // 16d: ifnull 059
      // 170: aload 7
      // 172: areturn
      // try (54 -> 60): 61 java/lang/IllegalArgumentException
      // try (57 -> 67): 68 java/lang/IllegalArgumentException
      // try (65 -> 74): 75 java/lang/IllegalArgumentException
      // try (72 -> 80): 81 java/lang/IllegalArgumentException
      // try (106 -> 117): 118 java/lang/IllegalArgumentException
      // try (124 -> 132): 137 java/lang/IllegalArgumentException
      // try (141 -> 145): 146 java/lang/IllegalArgumentException
      // try (144 -> 153): 154 java/lang/IllegalArgumentException
   }

   static {
      a();
      long var0 = a ^ 134315792919499L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -3369433433766351091L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)(var4 >>> 56),
            (byte)(var4 >>> 48),
            (byte)(var4 >>> 40),
            (byte)(var4 >>> 32),
            (byte)(var4 >>> 24),
            (byte)(var4 >>> 16),
            (byte)(var4 >>> 8),
            (byte)var4
         }
      );
      long var7 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var10001 = -1;
      b = var7;
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 39;
         case 1 -> 16;
         case 2 -> 44;
         case 3 -> 23;
         case 4 -> 27;
         case 5 -> 15;
         case 6 -> 55;
         case 7 -> 21;
         case 8 -> 50;
         case 9 -> 41;
         case 10 -> 10;
         case 11 -> 43;
         case 12 -> 28;
         case 13 -> 3;
         case 14 -> 58;
         case 15 -> 6;
         case 16 -> 40;
         case 17 -> 17;
         case 18 -> 14;
         case 19 -> 12;
         case 20 -> 25;
         case 21 -> 20;
         case 22 -> 52;
         case 23 -> 35;
         case 24 -> 29;
         case 25 -> 42;
         case 26 -> 8;
         case 27 -> 61;
         case 28 -> 33;
         case 29 -> 45;
         case 30 -> 1;
         case 31 -> 54;
         case 32 -> 32;
         case 33 -> 46;
         case 34 -> 22;
         case 35 -> 7;
         case 36 -> 18;
         case 37 -> 57;
         case 38 -> 11;
         case 39 -> 2;
         case 40 -> 31;
         case 41 -> 9;
         case 42 -> 36;
         case 43 -> 56;
         case 44 -> 24;
         case 45 -> 51;
         case 46 -> 62;
         case 47 -> 48;
         case 48 -> 5;
         case 49 -> 49;
         case 50 -> 63;
         case 51 -> 26;
         case 52 -> 47;
         case 53 -> 59;
         case 54 -> 0;
         case 55 -> 53;
         case 56 -> 37;
         case 57 -> 4;
         case 58 -> 38;
         case 59 -> 30;
         case 60 -> 19;
         case 61 -> 60;
         case 62 -> 34;
         default -> 13;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      c[0] = "QYSV";
      c[1] = "vI\u0007\u0015?L}F\u0016ZXLpM\u0016\u0015}anO\u0004\u0019tNhm\t\u0017tPhA\u001e\u001a";
      c[2] = "5\u0002+A";
      c[3] = "<y";
      c[4] = ">D\u000b]";
      c[5] = boolean.class;
      d[5] = "java/lang/Boolean";
      c[6] = "\u001c.";
      c[7] = void.class;
      d[7] = "java/lang/Void";
      c[8] = "]gT-\tjVhEbhd]cA8";
      c[9] = "r!\f0{K(u\u000f^o'n,Z`k\u0019+u\u0003^{\u001b).\r`>Bp\u0010";
      c[10] = "M\u0003-a%M\t\u001d}r[|vTbddZN\n!}&5";
      c[11] = "\u0001O\u0011v=\u0010\\LFy\u0005Q8\u0011\fy{FTO\u001atd*\u0005C\frwVCNM{\u0005";
      c[12] = "\u0018I\u0000;l3EJW4Tl!\u0017\u001d4*eMI\u000b95\t";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, EB.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(628422627930304L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(628422627930304L, 0L);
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
                  c[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(628422627930304L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'A' && var8 != 'H' && var8 != 245 && var8 != 'B') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 210) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 240) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'A') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'H') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 245) {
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
         throw new RuntimeException("a/EB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
