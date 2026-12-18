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
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Predicate;
import native.Loader;

public class h9 extends h5 {
   private final bD<RC> sV;
   private final bZ s7;
   private final ri sh;
   private final ri sF;
   private static long db;
   private static long[] pb;
   private static ConcurrentMap qb;
   private static Map rb;
   private static Object[] Ab;
   private static String[] Bb;

   public h9() {
      long var1 = db ^ 54609751902792L;
      long var3 = var1 ^ 53360793495656L;
      super(eu.B(d<"t">(2927, 1665454543029016809L ^ var1), false, zO.c), true);
      this.sV = new bD<>(
         this,
         i<"g">(
            new int[]{
               d<"t">(14915, 1912053718893341122L ^ var1),
               d<"t">(4962, 2789789907454099700L ^ var1),
               d<"t">(22942, 3920095698342398489L ^ var1),
               d<"t">(15738, 4867129428785901283L ^ var1),
               d<"t">(8836, 1899607729759007038L ^ var1)
            },
            -4732189743584840485L,
            var1
         ),
         var3::new
      );
      int[] var10004 = new int[d<"t">(20878, 4132880900054401537L ^ var1)];
      var10004[0] = d<"t">(28128, 2744216313313951328L ^ var1);
      var10004[1] = d<"t">(22942, 3920095698342398489L ^ var1);
      var10004[2] = d<"t">(6001, 463752946076419322L ^ var1);
      var10004[3] = d<"t">(6001, 7318542696361592012L ^ var1);
      var10004[4] = d<"t">(20058, 7437000547815775687L ^ var1);
      var10004[5] = d<"t">(20058, 7437000547815775687L ^ var1);
      var10004[d<"t">(24762, 698596992627405572L ^ var1)] = d<"t">(157, 726253107610260229L ^ var1);
      var10004[d<"t">(31057, 3779952039391390414L ^ var1)] = d<"t">(20108, 4697245366503365893L ^ var1);
      var10004[d<"t">(27206, 2743016339965082060L ^ var1)] = d<"t">(7331, 6067838218017836861L ^ var1);
      var10004[d<"t">(10638, 8966655830752279070L ^ var1)] = d<"t">(10599, 6395660325306841839L ^ var1);
      var10004[d<"t">(10458, 6668701610610867032L ^ var1)] = d<"t">(22942, 3920095698342398489L ^ var1);
      var10004[d<"t">(7283, 7330286233524342782L ^ var1)] = d<"t">(7331, 6067838218017836861L ^ var1);
      this.s7 = new bZ(this, i<"g">(var10004, -4732189743584840485L, var1));
      bZ var10003 = this.s7;
      var10004 = new int[d<"t">(22341, 8128450392499340500L ^ var1)];
      var10004[0] = d<"t">(19853, 7986755345563016713L ^ var1);
      var10004[1] = d<"t">(20058, 7437000547815775687L ^ var1);
      var10004[2] = d<"t">(26129, 229928268974486923L ^ var1);
      var10004[3] = d<"t">(8836, 1899607729759007038L ^ var1);
      var10004[4] = d<"t">(22942, 3920095698342398489L ^ var1);
      var10004[5] = d<"t">(8836, 1899607729759007038L ^ var1);
      var10004[d<"t">(24762, 698596992627405572L ^ var1)] = d<"t">(4962, 2789789907454099700L ^ var1);
      var10004[d<"t">(31057, 3779952039391390414L ^ var1)] = d<"t">(157, 726253107610260229L ^ var1);
      var10004[d<"t">(27206, 2743016339965082060L ^ var1)] = d<"t">(13300, 2880523223681966179L ^ var1);
      var10004[d<"t">(10638, 8966655830752279070L ^ var1)] = d<"t">(26129, 229928268974486923L ^ var1);
      var10004[d<"t">(10458, 6668701610610867032L ^ var1)] = d<"t">(157, 726253107610260229L ^ var1);
      var10004[d<"t">(7283, 7330286233524342782L ^ var1)] = d<"t">(19764, 2018417176573173409L ^ var1);
      var10004[d<"t">(20878, 4132880900054401537L ^ var1)] = d<"t">(26129, 229928268974486923L ^ var1);
      var10004[d<"t">(10047, 3604138731092358332L ^ var1)] = d<"t">(29880, 8590200695259457287L ^ var1);
      var10004[d<"t">(14347, 3105942174159580055L ^ var1)] = d<"t">(8836, 1899607729759007038L ^ var1);
      var10004[d<"t">(285, 2818884950191510177L ^ var1)] = d<"t">(22942, 3920095698342398489L ^ var1);
      this.sh = new ri(var10003, i<"g">(var10004, -4732189743584840485L, var1));
      var10003 = this.s7;
      var10004 = new int[d<"t">(24762, 698596992627405572L ^ var1)];
      var10004[0] = d<"t">(28128, 2744216313313951328L ^ var1);
      var10004[1] = d<"t">(29004, 3408238616605680320L ^ var1);
      var10004[2] = d<"t">(28942, 7900627685640954549L ^ var1);
      var10004[3] = d<"t">(10599, 6395660325306841839L ^ var1);
      var10004[4] = d<"t">(26129, 229928268974486923L ^ var1);
      var10004[5] = d<"t">(15738, 4867129428785901283L ^ var1);
      this.sF = new ri(var10003, i<"g">(var10004, -4732189743584840485L, var1));
      i<"K">(this.sV, i<"g">(i<"C">(-4731761382860897468L, var1), -4731353083650182897L, var1), -4731606491743665549L, var1);
      i<"K">(
         this.sV, i<"g">(i<"C">(-4733705572795000779L, var1), i<"C">(-4732603814121543856L, var1), -4732916787685443011L, var1), -4731606491743665549L, var1
      );
      i<"K">(this.sV, 0, -4733793534030292815L, var1);
   }

   @EventHandler
   public native void N(Y5 var1);

   private native void W(long var1, IR var3);

   private id C(Object[] param1) {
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
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 2
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 3
      // 15: pop
      // 16: iload 2
      // 17: i2l
      // 18: bipush 48
      // 1a: lshl
      // 1b: lload 3
      // 1c: bipush 16
      // 1e: lshl
      // 1f: bipush 16
      // 21: lushr
      // 22: lor
      // 23: getstatic a/h9.db J
      // 26: lxor
      // 27: lstore 5
      // 29: lload 5
      // 2b: dup2
      // 2c: ldc2_w 77365706659006
      // 2f: lxor
      // 30: lstore 7
      // 32: pop2
      // 33: aload 0
      // 34: getfield a/h9.sV La/bD;
      // 37: ldc2_w 5327654720230793622
      // 3a: lload 5
      // 3c: invokedynamic K (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/h9.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: astore 10
      // 43: ldc2_w 5326486112301194382
      // 46: lload 5
      // 48: invokedynamic g (JJ)Z bsm=a/h9.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: bipush 0
      // 4e: istore 11
      // 50: istore 9
      // 52: iload 11
      // 54: sipush 10638
      // 57: ldc2_w 8966569795858550176
      // 5a: lload 5
      // 5c: lxor
      // 5d: invokedynamic t (IJ)I bsm=a/h9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: if_icmpge c6
      // 65: aload 0
      // 66: lload 7
      // 68: aload 10
      // 6a: iload 11
      // 6c: bipush 3
      // 6d: anewarray 251
      // 70: dup_x1
      // 71: swap
      // 72: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 75: bipush 2
      // 76: swap
      // 77: aastore
      // 78: dup_x1
      // 79: swap
      // 7a: bipush 1
      // 7b: swap
      // 7c: aastore
      // 7d: dup_x2
      // 7e: dup_x2
      // 7f: pop
      // 80: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 83: bipush 0
      // 84: swap
      // 85: aastore
      // 86: ldc2_w 5326292903126549433
      // 89: lload 5
      // 8b: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)La/id; bsm=a/h9.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: astore 12
      // 92: iload 9
      // 94: lconst_0
      // 95: lload 3
      // 96: lcmp
      // 97: ifge c3
      // 9a: ifeq c1
      // 9d: aload 12
      // 9f: ifnull be
      // a2: goto b0
      // a5: ldc2_w 5327138188629574118
      // a8: lload 5
      // aa: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/h9.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af: athrow
      // b0: aload 12
      // b2: areturn
      // b3: ldc2_w 5327138188629574118
      // b6: lload 5
      // b8: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/h9.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd: athrow
      // be: iinc 11 1
      // c1: iload 9
      // c3: ifne 52
      // c6: aconst_null
      // c7: areturn
      // try (80 -> 88): 89 a/Pl
      // try (86 -> 95): 95 a/Pl
   }

   private id s(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 4
      // 016: pop
      // 017: getstatic a/h9.db J
      // 01a: lload 2
      // 01b: lxor
      // 01c: lstore 2
      // 01d: lload 2
      // 01e: dup2
      // 01f: ldc2_w 48132387416506
      // 022: lxor
      // 023: lstore 6
      // 025: pop2
      // 026: ldc2_w 7586084758341224084
      // 029: lload 2
      // 02a: invokedynamic g (JJ)Z bsm=a/h9.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: ldc2_w 7584510296600940517
      // 032: lload 2
      // 033: invokedynamic C (JJ)La/mx; bsm=a/h9.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: ldc2_w 7585768803423427845
      // 03b: lload 2
      // 03c: invokedynamic K (Ljava/lang/Object;JJ)La/z1; bsm=a/h9.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: ldc2_w 7584817195777502470
      // 044: lload 2
      // 045: invokedynamic K (Ljava/lang/Object;JJ)La/CJT; bsm=a/h9.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: iload 4
      // 04c: ldc2_w 7590952360173820572
      // 04f: lload 2
      // 050: invokedynamic K (Ljava/lang/Object;IJJ)La/Pg; bsm=a/h9.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: astore 9
      // 057: aload 1
      // 058: bipush 1
      // 059: aaload
      // 05a: checkcast java/util/List
      // 05d: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 062: astore 10
      // 064: istore 8
      // 066: aload 10
      // 068: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 06d: ifeq 1b4
      // 070: aload 10
      // 072: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 077: checkcast a/RC
      // 07a: astore 11
      // 07c: aload 11
      // 07e: lconst_0
      // 07f: lload 2
      // 080: lcmp
      // 081: ifge 0cb
      // 084: iload 8
      // 086: ifne 0cb
      // 089: invokevirtual a/RC.s ()La/b0;
      // 08c: ldc2_w 7585959143299442933
      // 08f: lload 2
      // 090: invokedynamic K (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=a/h9.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: iload 4
      // 097: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 09a: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 09f: ifne 0c9
      // 0a2: goto 0af
      // 0a5: ldc2_w 7585390330199286095
      // 0a8: lload 2
      // 0a9: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/h9.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: athrow
      // 0af: iload 8
      // 0b1: ldc2_w 5427850331263757989
      // 0b4: lload 2
      // 0b5: lcmp
      // 0b6: ifle 06d
      // 0b9: ifeq 066
      // 0bc: goto 0c9
      // 0bf: ldc2_w 7585390330199286095
      // 0c2: lload 2
      // 0c3: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/h9.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: athrow
      // 0c9: aload 11
      // 0cb: aload 9
      // 0cd: ldc2_w 7585207467433333695
      // 0d0: lload 2
      // 0d1: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/h9.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: lconst_0
      // 0d7: lload 2
      // 0d8: lcmp
      // 0d9: ifgt 108
      // 0dc: iload 8
      // 0de: ifne 108
      // 0e1: ifeq 0fd
      // 0e4: goto 0f1
      // 0e7: ldc2_w 7585390330199286095
      // 0ea: lload 2
      // 0eb: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/h9.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: athrow
      // 0f1: aconst_null
      // 0f2: areturn
      // 0f3: ldc2_w 7585390330199286095
      // 0f6: lload 2
      // 0f7: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/h9.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: athrow
      // 0fd: aload 9
      // 0ff: ldc2_w 7586203789560626608
      // 102: lload 2
      // 103: invokedynamic K (Ljava/lang/Object;JJ)Z bsm=a/h9.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: iload 8
      // 10a: ifne 196
      // 10d: ifne 171
      // 110: goto 11d
      // 113: ldc2_w 7585390330199286095
      // 116: lload 2
      // 117: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/h9.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: athrow
      // 11d: aload 11
      // 11f: invokevirtual a/RC.Q ()La/AQ;
      // 122: ldc2_w 7584919382157506410
      // 125: lload 2
      // 126: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/h9.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: checkcast java/lang/Boolean
      // 12e: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 131: lload 2
      // 132: lconst_1
      // 133: lcmp
      // 134: ifle 196
      // 137: iload 8
      // 139: ifne 196
      // 13c: goto 149
      // 13f: ldc2_w 7585390330199286095
      // 142: lload 2
      // 143: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/h9.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: athrow
      // 149: ifne 171
      // 14c: goto 159
      // 14f: ldc2_w 7585390330199286095
      // 152: lload 2
      // 153: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/h9.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: athrow
      // 159: iload 8
      // 15b: lconst_0
      // 15c: lload 2
      // 15d: lcmp
      // 15e: ifge 06d
      // 161: ifeq 066
      // 164: goto 171
      // 167: ldc2_w 7585390330199286095
      // 16a: lload 2
      // 16b: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/h9.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: athrow
      // 171: aload 0
      // 172: lload 6
      // 174: aload 11
      // 176: bipush 2
      // 177: anewarray 251
      // 17a: dup_x1
      // 17b: swap
      // 17c: bipush 1
      // 17d: swap
      // 17e: aastore
      // 17f: dup_x2
      // 180: dup_x2
      // 181: pop
      // 182: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 185: bipush 0
      // 186: swap
      // 187: aastore
      // 188: ldc2_w 7585012962467007413
      // 18b: lload 2
      // 18c: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/h9.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: invokeinterface java/util/List.isEmpty ()Z 1
      // 196: ifne 1af
      // 199: new a/id
      // 19c: dup
      // 19d: aload 11
      // 19f: iload 4
      // 1a1: invokespecial a/id.<init> (La/RC;I)V
      // 1a4: areturn
      // 1a5: ldc2_w 7585390330199286095
      // 1a8: lload 2
      // 1a9: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/h9.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: athrow
      // 1af: iload 8
      // 1b1: ifeq 066
      // 1b4: lload 2
      // 1b5: lconst_0
      // 1b6: lcmp
      // 1b7: ifle 066
      // 1ba: aconst_null
      // 1bb: areturn
      // try (55 -> 70): 71 a/Pl
      // try (62 -> 81): 82 a/Pl
      // try (87 -> 98): 99 a/Pl
      // try (97 -> 105): 105 a/Pl
      // try (113 -> 116): 117 a/Pl
      // try (115 -> 134): 135 a/Pl
      // try (121 -> 140): 141 a/Pl
      // try (139 -> 151): 152 a/Pl
      // try (177 -> 184): 184 a/Pl
   }

   private native yW S(Object[] var1);

   private List C(Object[] var1) {
      RC var2 = (RC)var1[1];
      long var3 = (Long)var1[0];
      var3 = db ^ var3;
      long var5 = var3 ^ 121828808605691L;
      return i<"K">(this, (Predicate<C0c>)var3x -> {
         var5 = db ^ var5;
         return i<"K">(var2, i<"K">(var3x, -64757244831665505L, var5), -70554513609095682L, var5);
      }, 8424050876061316676L, var3);
   }

   private native C0c j(Object[] var1);

   private native boolean f(Object[] var1);

   private native void Y(Object[] var1);

   static {
      Loader.initClass(h9.class);
      _b66f31144051608c634fe570d6ddd0e7();
   }

   private static native Pl c(Pl var0);

   private static native int d(int var0, long var1);

   private static native int c(int var0, long var1, int var3, int var4, long var5);

   private static native int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite d(Lookup var0, String var1, MethodType var2);

   private static native int q(long var0, long var2);

   private static native void e();

   private static native Class r(long var0, long var2);

   private static native Field i(Class var0, String var1, Class var2);

   private static native Field j(Class var0, String var1, Class var2);

   private static Field s(long var0, long var2) {
      int var4 = q(var0, var2);
      Object var5 = Ab[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = Bb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = r(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = r(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = i(var12, var10, var11);
         if (var13 != null) {
            Ab[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = j(var14[var15], var10, var11);
               if (var13 != null) {
                  Ab[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = r(1606473118073218L, 0L);
         }
      }
   }

   private static native Method i(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method j(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method t(long var0, long var2);

   private static native MethodHandle e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite i(Lookup var0, String var1, MethodType var2);

   private static native void _b66f31144051608c634fe570d6ddd0e7();
}
