package a;

import java.awt.geom.Area;
import java.awt.geom.Path2D.Double;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public enum JD {
   private static final double f = 0.25;
   private static final double g = 1.0E-18;
   private static final long a = odd.KQ(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] c = new Object[30];
   private static final String[] d = new String[30];

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static Area f(Object[] var0) {
      long var1 = (Long)var0[1];
      var1 = a ^ var1;
      long var5 = var1 ^ 1078436850393L;
      int[] var10000 = a<"Æ">(-578797505297774612L, var1);
      Double var8 = new Double((Integer)var0[2]);
      Iterator var9 = ((List)var0[0]).iterator();
      int[] var7 = var10000;

      label31:
      while (true) {
         Object var13;
         if (var9.hasNext()) {
            var13 = var9.next();
         } else {
            var13 = new Area(var8);
            if (var1 >= 0L) {
               return (Area)var13;
            }
         }

         do {
            List var10 = (List)var13;
            if (var1 > 1L) {
               try {
                  if (var10.size() >= 3) {
                     Object[] var10005 = new Object[]{null, null, var10, true};
                     var10005[1] = var5;
                     var10005[0] = var8;
                     a<"Æ">(var10005, -579116691546928401L, var1);
                  }
               } catch (Pl var11) {
                  throw a<"Æ">(var11, -579819512282834139L, var1);
               }
            }

            if (var7 == null) {
               continue label31;
            }

            var13 = new Area(var8);
         } while (var1 < 0L);

         return (Area)var13;
      }
   }

   static void u(Object[] param0) {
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
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/awt/geom/Path2D$Double
      // 11: astore 2
      // 12: dup
      // 13: bipush 2
      // 14: aaload
      // 15: checkcast java/util/List
      // 18: astore 1
      // 19: dup
      // 1a: bipush 3
      // 1b: aaload
      // 1c: checkcast java/lang/Boolean
      // 1f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 22: istore 5
      // 24: pop
      // 25: getstatic a/JD.a J
      // 28: lload 3
      // 29: lxor
      // 2a: lstore 3
      // 2b: ldc2_w 8982975010202225842
      // 2e: lload 3
      // 2f: invokedynamic Æ (JJ)[I bsm=a/JD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: astore 6
      // 36: aload 1
      // 37: aload 6
      // 39: ifnonnull 62
      // 3c: invokeinterface java/util/List.isEmpty ()Z 1
      // 41: ifeq 5c
      // 44: goto 51
      // 47: ldc2_w 8983084387864285307
      // 4a: lload 3
      // 4b: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/JD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: return
      // 52: ldc2_w 8983084387864285307
      // 55: lload 3
      // 56: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/JD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: aload 1
      // 5d: invokeinterface java/util/List.getFirst ()Ljava/lang/Object; 1
      // 62: checkcast a/pL
      // 65: astore 7
      // 67: aload 2
      // 68: aload 7
      // 6a: ldc2_w 8982589113770763324
      // 6d: lload 3
      // 6e: invokedynamic f (Ljava/lang/Object;JJ)D bsm=a/JD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: aload 7
      // 75: ldc2_w 8983002952106650803
      // 78: lload 3
      // 79: invokedynamic f (Ljava/lang/Object;JJ)D bsm=a/JD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: invokevirtual java/awt/geom/Path2D$Double.moveTo (DD)V
      // 81: bipush 1
      // 82: istore 8
      // 84: iload 8
      // 86: aload 1
      // 87: invokeinterface java/util/List.size ()I 1
      // 8c: if_icmpge c9
      // 8f: aload 6
      // 91: lload 3
      // 92: lconst_1
      // 93: lcmp
      // 94: ifle a2
      // 97: ifnonnull e5
      // 9a: aload 1
      // 9b: iload 8
      // 9d: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // a2: checkcast a/pL
      // a5: astore 9
      // a7: aload 6
      // a9: aload 2
      // aa: aload 9
      // ac: ldc2_w 8982589113770763324
      // af: lload 3
      // b0: invokedynamic f (Ljava/lang/Object;JJ)D bsm=a/JD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5: aload 9
      // b7: ldc2_w 8983002952106650803
      // ba: lload 3
      // bb: invokedynamic f (Ljava/lang/Object;JJ)D bsm=a/JD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c0: invokevirtual java/awt/geom/Path2D$Double.lineTo (DD)V
      // c3: iinc 8 1
      // c6: ifnull 84
      // c9: lload 3
      // ca: lconst_1
      // cb: lcmp
      // cc: iflt e5
      // cf: iload 5
      // d1: ifeq e5
      // d4: aload 2
      // d5: invokevirtual java/awt/geom/Path2D$Double.closePath ()V
      // d8: goto e5
      // db: ldc2_w 8983084387864285307
      // de: lload 3
      // df: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/JD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e4: athrow
      // e5: return
      // try (32 -> 37): 38 a/Pl
      // try (35 -> 43): 43 a/Pl
      // try (95 -> 99): 100 a/Pl
   }

   static List D(Object[] param0) {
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
      // 004: checkcast java/util/List
      // 007: astore 4
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: getstatic a/JD.a J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: lload 2
      // 01b: dup2
      // 01c: ldc2_w 104115419123855
      // 01f: lxor
      // 020: lstore 5
      // 022: dup2
      // 023: ldc2_w 9311721032878
      // 026: lxor
      // 027: lstore 7
      // 029: pop2
      // 02a: ldc2_w -8719058592535513372
      // 02d: lload 2
      // 02e: invokedynamic Æ (JJ)[I bsm=a/JD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: new java/util/ArrayList
      // 036: dup
      // 037: aload 4
      // 039: invokeinterface java/util/List.size ()I 1
      // 03e: invokespecial java/util/ArrayList.<init> (I)V
      // 041: astore 10
      // 043: astore 9
      // 045: aload 4
      // 047: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 04c: astore 11
      // 04e: aload 11
      // 050: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 055: ifeq 0a9
      // 058: aload 11
      // 05a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 05f: checkcast a/Es
      // 062: astore 12
      // 064: aload 12
      // 066: ldc2_w -8719160719374340346
      // 069: lload 2
      // 06a: invokedynamic f (Ljava/lang/Object;JJ)Z bsm=a/JD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: aload 9
      // 071: ifnonnull 0a3
      // 074: ifeq 0a4
      // 077: goto 084
      // 07a: ldc2_w -8720079512785065427
      // 07d: lload 2
      // 07e: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/JD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: athrow
      // 084: aload 10
      // 086: aload 12
      // 088: ldc2_w -8719798223661602783
      // 08b: lload 2
      // 08c: invokedynamic f (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/JD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 096: goto 0a3
      // 099: ldc2_w -8720079512785065427
      // 09c: lload 2
      // 09d: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/JD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: athrow
      // 0a3: pop
      // 0a4: aload 9
      // 0a6: ifnull 04e
      // 0a9: aload 10
      // 0ab: lload 2
      // 0ac: lconst_1
      // 0ad: lcmp
      // 0ae: iflt 05f
      // 0b1: lload 5
      // 0b3: bipush 1
      // 0b4: bipush 3
      // 0b5: anewarray 97
      // 0b8: dup_x1
      // 0b9: swap
      // 0ba: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0bd: bipush 2
      // 0be: swap
      // 0bf: aastore
      // 0c0: dup_x2
      // 0c1: dup_x2
      // 0c2: pop
      // 0c3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c6: bipush 1
      // 0c7: swap
      // 0c8: aastore
      // 0c9: dup_x1
      // 0ca: swap
      // 0cb: bipush 0
      // 0cc: swap
      // 0cd: aastore
      // 0ce: ldc2_w -8719227547383147549
      // 0d1: lload 2
      // 0d2: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/awt/geom/Area; bsm=a/JD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: astore 11
      // 0d9: aload 0
      // 0da: bipush 2
      // 0db: aaload
      // 0dc: checkcast java/util/List
      // 0df: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0e4: astore 12
      // 0e6: aload 12
      // 0e8: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0ed: ifeq 136
      // 0f0: aload 12
      // 0f2: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0f7: checkcast java/util/List
      // 0fa: aload 9
      // 0fc: ifnonnull 15d
      // 0ff: astore 13
      // 101: aload 9
      // 103: aload 11
      // 105: aload 13
      // 107: invokestatic java/util/List.of (Ljava/lang/Object;)Ljava/util/List;
      // 10a: lload 5
      // 10c: bipush 1
      // 10d: bipush 3
      // 10e: anewarray 97
      // 111: dup_x1
      // 112: swap
      // 113: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 116: bipush 2
      // 117: swap
      // 118: aastore
      // 119: dup_x2
      // 11a: dup_x2
      // 11b: pop
      // 11c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11f: bipush 1
      // 120: swap
      // 121: aastore
      // 122: dup_x1
      // 123: swap
      // 124: bipush 0
      // 125: swap
      // 126: aastore
      // 127: ldc2_w -8719227547383147549
      // 12a: lload 2
      // 12b: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/awt/geom/Area; bsm=a/JD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: invokevirtual java/awt/geom/Area.add (Ljava/awt/geom/Area;)V
      // 133: ifnull 0e6
      // 136: aload 11
      // 138: ldc2_w 3558416990218727540
      // 13b: lload 2
      // 13c: lcmp
      // 13d: ifle 0f7
      // 140: lload 7
      // 142: bipush 2
      // 143: anewarray 97
      // 146: dup_x2
      // 147: dup_x2
      // 148: pop
      // 149: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 14c: bipush 1
      // 14d: swap
      // 14e: aastore
      // 14f: dup_x1
      // 150: swap
      // 151: bipush 0
      // 152: swap
      // 153: aastore
      // 154: ldc2_w -8719026424747105179
      // 157: lload 2
      // 158: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/JD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: areturn
      // try (47 -> 54): 55 a/Pl
      // try (53 -> 65): 66 a/Pl
   }

   static List Y(Object[] param0) {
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
      // 00a: lstore 2
      // 00b: pop
      // 00c: getstatic a/JD.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 177300666933
      // 017: lxor
      // 018: lstore 4
      // 01a: pop2
      // 01b: ldc2_w 7770649398313851853
      // 01e: lload 2
      // 01f: invokedynamic Æ (JJ)[I bsm=a/JD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: new java/util/ArrayList
      // 027: dup
      // 028: invokespecial java/util/ArrayList.<init> ()V
      // 02b: astore 7
      // 02d: aconst_null
      // 02e: astore 8
      // 030: bipush 0
      // 031: istore 9
      // 033: getstatic a/JD.b J
      // 036: l2i
      // 037: newarray 7
      // 039: astore 10
      // 03b: astore 6
      // 03d: aload 0
      // 03e: bipush 0
      // 03f: aaload
      // 040: checkcast java/awt/geom/Area
      // 043: aconst_null
      // 044: ldc2_w 0.25
      // 047: invokevirtual java/awt/geom/Area.getPathIterator (Ljava/awt/geom/AffineTransform;D)Ljava/awt/geom/PathIterator;
      // 04a: astore 11
      // 04c: aload 11
      // 04e: invokeinterface java/awt/geom/PathIterator.isDone ()Z 1
      // 053: ifne 1a1
      // 056: aload 11
      // 058: aload 10
      // 05a: invokeinterface java/awt/geom/PathIterator.currentSegment ([D)I 2
      // 05f: istore 12
      // 061: lload 2
      // 062: lconst_1
      // 063: lcmp
      // 064: iflt 06c
      // 067: aload 6
      // 069: ifnonnull 1d7
      // 06c: iload 12
      // 06e: lload 2
      // 06f: lconst_0
      // 070: lcmp
      // 071: iflt 0f6
      // 074: aload 6
      // 076: ifnonnull 0f6
      // 079: goto 086
      // 07c: ldc2_w 7770195830627829508
      // 07f: lload 2
      // 080: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/JD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: athrow
      // 086: ifne 0f4
      // 089: goto 096
      // 08c: ldc2_w 7770195830627829508
      // 08f: lload 2
      // 090: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/JD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: aload 7
      // 098: aload 8
      // 09a: iload 9
      // 09c: lload 4
      // 09e: bipush 4
      // 09f: anewarray 97
      // 0a2: dup_x2
      // 0a3: dup_x2
      // 0a4: pop
      // 0a5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a8: bipush 3
      // 0a9: swap
      // 0aa: aastore
      // 0ab: dup_x1
      // 0ac: swap
      // 0ad: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0b0: bipush 2
      // 0b1: swap
      // 0b2: aastore
      // 0b3: dup_x1
      // 0b4: swap
      // 0b5: bipush 1
      // 0b6: swap
      // 0b7: aastore
      // 0b8: dup_x1
      // 0b9: swap
      // 0ba: bipush 0
      // 0bb: swap
      // 0bc: aastore
      // 0bd: ldc2_w 7769885569616634909
      // 0c0: lload 2
      // 0c1: invokedynamic Æ (Ljava/lang/Object;JJ)V bsm=a/JD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: aload 6
      // 0c8: new java/util/ArrayList
      // 0cb: dup
      // 0cc: invokespecial java/util/ArrayList.<init> ()V
      // 0cf: astore 8
      // 0d1: aload 8
      // 0d3: new a/pL
      // 0d6: dup
      // 0d7: aload 10
      // 0d9: bipush 0
      // 0da: daload
      // 0db: aload 10
      // 0dd: bipush 1
      // 0de: daload
      // 0df: invokespecial a/pL.<init> (DD)V
      // 0e2: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0e7: pop
      // 0e8: lconst_0
      // 0e9: lload 2
      // 0ea: lcmp
      // 0eb: ifge 19e
      // 0ee: bipush 0
      // 0ef: istore 9
      // 0f1: ifnull 195
      // 0f4: iload 12
      // 0f6: aload 6
      // 0f8: lload 2
      // 0f9: ldc2_w -7615994624031225643
      // 0fc: lcmp
      // 0fd: iflt 171
      // 100: ifnonnull 16f
      // 103: bipush 1
      // 104: if_icmpne 160
      // 107: goto 114
      // 10a: ldc2_w 7770195830627829508
      // 10d: lload 2
      // 10e: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/JD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: athrow
      // 114: aload 8
      // 116: lload 2
      // 117: lconst_0
      // 118: lcmp
      // 119: iflt 140
      // 11c: aload 6
      // 11e: ifnonnull 140
      // 121: goto 12e
      // 124: ldc2_w 7770195830627829508
      // 127: lload 2
      // 128: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/JD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: athrow
      // 12e: ifnull 160
      // 131: goto 13e
      // 134: ldc2_w 7770195830627829508
      // 137: lload 2
      // 138: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/JD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: athrow
      // 13e: aload 8
      // 140: new a/pL
      // 143: dup
      // 144: aload 10
      // 146: bipush 0
      // 147: daload
      // 148: aload 10
      // 14a: bipush 1
      // 14b: daload
      // 14c: invokespecial a/pL.<init> (DD)V
      // 14f: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 154: pop
      // 155: lconst_0
      // 156: lload 2
      // 157: lcmp
      // 158: ifgt 19c
      // 15b: aload 6
      // 15d: ifnull 195
      // 160: iload 12
      // 162: goto 16f
      // 165: ldc2_w 7770195830627829508
      // 168: lload 2
      // 169: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/JD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: athrow
      // 16f: aload 6
      // 171: ifnonnull 193
      // 174: bipush 4
      // 175: if_icmpne 195
      // 178: goto 185
      // 17b: ldc2_w 7770195830627829508
      // 17e: lload 2
      // 17f: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/JD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: athrow
      // 185: bipush 1
      // 186: goto 193
      // 189: ldc2_w 7770195830627829508
      // 18c: lload 2
      // 18d: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/JD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: athrow
      // 193: istore 9
      // 195: aload 11
      // 197: invokeinterface java/awt/geom/PathIterator.next ()V 1
      // 19c: aload 6
      // 19e: ifnull 04c
      // 1a1: aload 7
      // 1a3: lload 2
      // 1a4: lconst_0
      // 1a5: lcmp
      // 1a6: iflt 1d9
      // 1a9: aload 8
      // 1ab: iload 9
      // 1ad: lload 4
      // 1af: bipush 4
      // 1b0: anewarray 97
      // 1b3: dup_x2
      // 1b4: dup_x2
      // 1b5: pop
      // 1b6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b9: bipush 3
      // 1ba: swap
      // 1bb: aastore
      // 1bc: dup_x1
      // 1bd: swap
      // 1be: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1c1: bipush 2
      // 1c2: swap
      // 1c3: aastore
      // 1c4: dup_x1
      // 1c5: swap
      // 1c6: bipush 1
      // 1c7: swap
      // 1c8: aastore
      // 1c9: dup_x1
      // 1ca: swap
      // 1cb: bipush 0
      // 1cc: swap
      // 1cd: aastore
      // 1ce: ldc2_w 7769885569616634909
      // 1d1: lload 2
      // 1d2: invokedynamic Æ (Ljava/lang/Object;JJ)V bsm=a/JD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d7: aload 7
      // 1d9: areturn
      // try (53 -> 62): 63 a/Pl
      // try (55 -> 68): 69 a/Pl
      // try (130 -> 138): 139 a/Pl
      // try (136 -> 150): 151 a/Pl
      // try (143 -> 156): 157 a/Pl
      // try (162 -> 180): 181 a/Pl
      // try (185 -> 189): 190 a/Pl
      // try (187 -> 195): 196 a/Pl
   }

   private static void N(Object[] param0) {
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
      // 007: astore 5
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast java/util/List
      // 00f: astore 1
      // 010: dup
      // 011: bipush 3
      // 012: aaload
      // 013: checkcast java/lang/Long
      // 016: invokevirtual java/lang/Long.longValue ()J
      // 019: lstore 3
      // 01a: dup
      // 01b: bipush 2
      // 01c: aaload
      // 01d: checkcast java/lang/Boolean
      // 020: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 023: istore 2
      // 024: pop
      // 025: getstatic a/JD.a J
      // 028: lload 3
      // 029: lxor
      // 02a: lstore 3
      // 02b: ldc2_w -1124591253624192897
      // 02e: lload 3
      // 02f: invokedynamic Æ (JJ)[I bsm=a/JD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: astore 6
      // 036: aload 1
      // 037: ifnonnull 045
      // 03a: return
      // 03b: ldc2_w -1123923315221947210
      // 03e: lload 3
      // 03f: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/JD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: athrow
      // 045: iload 2
      // 046: aload 6
      // 048: ifnonnull 0fd
      // 04b: ifeq 0e5
      // 04e: goto 05b
      // 051: ldc2_w -1123923315221947210
      // 054: lload 3
      // 055: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/JD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: athrow
      // 05b: aload 1
      // 05c: invokeinterface java/util/List.size ()I 1
      // 061: lconst_1
      // 062: lload 3
      // 063: lcmp
      // 064: ifgt 0fd
      // 067: aload 6
      // 069: ifnonnull 0fd
      // 06c: goto 079
      // 06f: ldc2_w -1123923315221947210
      // 072: lload 3
      // 073: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/JD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: athrow
      // 079: bipush 2
      // 07a: if_icmple 0e5
      // 07d: goto 08a
      // 080: ldc2_w -1123923315221947210
      // 083: lload 3
      // 084: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/JD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: athrow
      // 08a: aload 1
      // 08b: lconst_1
      // 08c: lload 3
      // 08d: lcmp
      // 08e: ifgt 0e6
      // 091: aload 6
      // 093: ifnonnull 0e6
      // 096: goto 0a3
      // 099: ldc2_w -1123923315221947210
      // 09c: lload 3
      // 09d: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/JD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: athrow
      // 0a3: invokeinterface java/util/List.getFirst ()Ljava/lang/Object; 1
      // 0a8: checkcast a/pL
      // 0ab: aload 1
      // 0ac: invokeinterface java/util/List.getLast ()Ljava/lang/Object; 1
      // 0b1: checkcast a/pL
      // 0b4: ldc2_w -1123690714490913932
      // 0b7: lload 3
      // 0b8: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/JD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: ldc2_w 1.0E-18
      // 0c0: dcmpg
      // 0c1: ifgt 0e5
      // 0c4: goto 0d1
      // 0c7: ldc2_w -1123923315221947210
      // 0ca: lload 3
      // 0cb: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/JD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: athrow
      // 0d1: aload 1
      // 0d2: invokeinterface java/util/List.removeLast ()Ljava/lang/Object; 1
      // 0d7: pop
      // 0d8: goto 0e5
      // 0db: ldc2_w -1123923315221947210
      // 0de: lload 3
      // 0df: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/JD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: athrow
      // 0e5: aload 1
      // 0e6: aload 6
      // 0e8: ifnonnull 110
      // 0eb: invokeinterface java/util/List.size ()I 1
      // 0f0: goto 0fd
      // 0f3: ldc2_w -1123923315221947210
      // 0f6: lload 3
      // 0f7: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/JD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: athrow
      // 0fd: bipush 2
      // 0fe: if_icmplt 11f
      // 101: aload 5
      // 103: goto 110
      // 106: ldc2_w -1123923315221947210
      // 109: lload 3
      // 10a: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/JD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: athrow
      // 110: new a/Es
      // 113: dup
      // 114: aload 1
      // 115: iload 2
      // 116: invokespecial a/Es.<init> (Ljava/util/List;Z)V
      // 119: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 11e: pop
      // 11f: return
      // try (32 -> 35): 35 a/Pl
      // try (39 -> 43): 44 a/Pl
      // try (42 -> 56): 57 a/Pl
      // try (48 -> 63): 64 a/Pl
      // try (61 -> 75): 76 a/Pl
      // try (68 -> 91): 92 a/Pl
      // try (80 -> 99): 100 a/Pl
      // try (105 -> 108): 109 a/Pl
      // try (113 -> 116): 117 a/Pl
   }

   static {
      long var5 = a ^ 31937646411492L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 6201118926438274617L;
      byte[] var4 = var0.doFinal(
         new byte[]{
            (byte)(var2 >>> 56),
            (byte)(var2 >>> 48),
            (byte)(var2 >>> 40),
            (byte)(var2 >>> 32),
            (byte)(var2 >>> 24),
            (byte)(var2 >>> 16),
            (byte)(var2 >>> 8),
            (byte)var2
         }
      );
      long var7 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      byte var10001 = -1;
      b = var7;
   }

   private static Pl a(Pl var0) {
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
         case 0 -> 25;
         case 1 -> 20;
         case 2 -> 35;
         case 3 -> 43;
         case 4 -> 27;
         case 5 -> 7;
         case 6 -> 44;
         case 7 -> 37;
         case 8 -> 46;
         case 9 -> 32;
         case 10 -> 17;
         case 11 -> 57;
         case 12 -> 63;
         case 13 -> 36;
         case 14 -> 19;
         case 15 -> 55;
         case 16 -> 12;
         case 17 -> 4;
         case 18 -> 1;
         case 19 -> 38;
         case 20 -> 49;
         case 21 -> 56;
         case 22 -> 13;
         case 23 -> 58;
         case 24 -> 2;
         case 25 -> 41;
         case 26 -> 45;
         case 27 -> 10;
         case 28 -> 16;
         case 29 -> 15;
         case 30 -> 6;
         case 31 -> 31;
         case 32 -> 24;
         case 33 -> 54;
         case 34 -> 9;
         case 35 -> 53;
         case 36 -> 0;
         case 37 -> 42;
         case 38 -> 40;
         case 39 -> 18;
         case 40 -> 22;
         case 41 -> 52;
         case 42 -> 3;
         case 43 -> 34;
         case 44 -> 59;
         case 45 -> 30;
         case 46 -> 23;
         case 47 -> 47;
         case 48 -> 60;
         case 49 -> 33;
         case 50 -> 62;
         case 51 -> 48;
         case 52 -> 5;
         case 53 -> 11;
         case 54 -> 50;
         case 55 -> 28;
         case 56 -> 39;
         case 57 -> 29;
         case 58 -> 8;
         case 59 -> 51;
         case 60 -> 21;
         case 61 -> 61;
         case 62 -> 14;
         default -> 26;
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
      c[0] = "-M\"8";
      c[1] = double.class;
      d[1] = "java/lang/Double";
      c[2] = "B9E\u007f";
      c[3] = "\u0015C";
      c[4] = "\n-\u001f\u0006";
      c[5] = "Zxhi";
      c[6] = "\u0007{\u001f\u001e`:r[\u0014\u0011qu\u0013U\u001f\u001au/g";
      c[7] = "`'kTg\r}23R,\u0003gh\\G,\r";
      c[8] = "u!OS";
      c[9] = boolean.class;
      d[9] = "java/lang/Boolean";
      c[10] = "c)a'tw\u0016\tj(e8w\u0007a#ab\u0003";
      c[11] = "-uJ\u0007\u0006\u000f3}PHd\u00134`";
      c[12] = "Ewg$tJ0Wl+e\u0005QYg a_%";
      c[13] = void.class;
      d[13] = "java/lang/Void";
      c[14] = "!.\u0018n,<T\u000e\u0013a=s5\u0000\u0018j9)A";
      c[15] = "maU]~j\u0018A^Ro%yOUYk\u007f\r";
      c[16] = "~\u000b!\u001c\f\u0001\u001e";
      c[17] = "gHt=u lGer\u0014.gLa(";
      c[18] = "\u007f\u0002\u0003ie\fuV\u0010*T\nDR\u001eli\u00139]\u0000)3wuP\u0013~d\n|\nUxT";
      c[19] = "nQy\u0006\u0013<3P+i\u0002f^Wk\u0000D`8Il\u0019|";
      c[20] = "\u0001>S\\H\u0013\u000bj@\u001fy\u0006:nNYD\fGaP\u001c\u001eh\u0007hGIAQUxLOy";
      c[21] = "*V\u0014jNv)NYk.;o)VhJ%kG\u000f\u007fQ~\u0017";
      c[22] = "79+-\u0003\u001521=&>\f\u000er?dA\u00181-!$Z|";
      c[23] = "GZY\u0004\tyM\u000eJG8S|\nD\u0001\u0005f\u0001\u0005ZD_\u0002C\u0013\u000b\u0002Cb\u0018\u000eY\u00198";
      c[24] = "/?g'\f@%ktd=R\u0014=v)B\u0003hj;`\u0002;/zz&\u0005Gx73f=";
      c[25] = "EH,lqz\u0018I~\u0003`QuN>j&&\u0013P9s\u001e";
      c[26] = "9fA\u001en\u001332R]_0\u00026\\\u001bb\f\u007f9B^8hh3C^&Vza\u0011\u001c_";
      c[27] = "q\u0005\u001bDib,\u0004I+h\u0005q\u0005\u001bDib,\u0004I+|{(ALMb|1y";
      c[28] = "\u00134X\u0018Q\u000e\u0010,\u0015\u00191NrK\u001b\u0017\u000eGU+@\n\\\\.";
      c[29] = "\u007fU4^\\gu\u0001'\u001dmZD\u0005)[Px9\n7\u001e\n\u001cu\u0007$I]a|]bOm";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, JD.class.getClassLoader());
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
            var12 = b(1242265165120633L, 0L);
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
            var23 = b(1242265165120633L, 0L);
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
            var23 = b(1242265165120633L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 224 && var8 != 200 && var8 != 253 && var8 != 'C') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'f') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 198) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 224) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 200) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 253) {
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
         throw new RuntimeException("a/JD" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
