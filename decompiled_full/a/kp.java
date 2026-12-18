package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class kp {
   private int[] r;
   private int o;
   private long p;
   private static AY[] J;
   private static final long a = odd.qS(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[19];
   private static final String[] f = new String[19];

   public kp(int var1) {
      if (var1 < 0) {
         throw new IllegalArgumentException((String)null);
      }

      this.r = new int[var1];
   }

   public int L() {
      return this.o;
   }

   public char U(int var1) {
      return (char)this.r[Objects.checkIndex(var1, this.o)];
   }

   public long P() {
      return this.p;
   }

   public void I(int var1) {
      if (var1 > this.r.length) {
         int[] var2 = Arrays.copyOf(this.r, Math.max(var1, this.r.length << 1));
         Arrays.fill(this.r, 0);
         this.r = var2;
      }
   }

   public void F(CharSequence param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/kp.a J
      // 003: ldc2_w 65918016927606
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 60021825005414
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 50266169079266
      // 014: lxor
      // 015: lstore 6
      // 017: pop2
      // 018: ldc2_w 640429216288657397
      // 01b: lload 2
      // 01c: invokedynamic q (JJ)[La/AY; bsm=a/kp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: aload 1
      // 022: invokeinterface java/lang/CharSequence.length ()I 1
      // 027: istore 9
      // 029: astore 8
      // 02b: iload 9
      // 02d: aload 0
      // 02e: getfield a/kp.o I
      // 031: swap
      // 032: dup_x1
      // 033: istore 11
      // 035: aload 8
      // 037: ifnull 07d
      // 03a: if_icmpne 061
      // 03d: goto 04a
      // 040: ldc2_w 640568923545020120
      // 043: lload 2
      // 044: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: athrow
      // 04a: iload 11
      // 04c: sipush 5351
      // 04f: ldc2_w 8453457894525485090
      // 052: lload 2
      // 053: lxor
      // 054: invokedynamic m (IJ)I bsm=a/kp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: ixor
      // 05a: istore 12
      // 05c: aload 8
      // 05e: ifnonnull 178
      // 061: iload 11
      // 063: sipush 3769
      // 066: ldc2_w 8397602214532143741
      // 069: lload 2
      // 06a: lxor
      // 06b: invokedynamic m (IJ)I bsm=a/kp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: goto 07d
      // 073: ldc2_w 640568923545020120
      // 076: lload 2
      // 077: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: athrow
      // 07d: ixor
      // 07e: istore 12
      // 080: aload 8
      // 082: ifnonnull 178
      // 085: aload 0
      // 086: lload 6
      // 088: aload 1
      // 089: bipush 0
      // 08a: iload 9
      // 08c: bipush 4
      // 08d: anewarray 4
      // 090: dup_x1
      // 091: swap
      // 092: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 095: bipush 3
      // 096: swap
      // 097: aastore
      // 098: dup_x1
      // 099: swap
      // 09a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 09d: bipush 2
      // 09e: swap
      // 09f: aastore
      // 0a0: dup_x1
      // 0a1: swap
      // 0a2: bipush 1
      // 0a3: swap
      // 0a4: aastore
      // 0a5: dup_x2
      // 0a6: dup_x2
      // 0a7: pop
      // 0a8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ab: bipush 0
      // 0ac: swap
      // 0ad: aastore
      // 0ae: ldc2_w 640390989977109243
      // 0b1: lload 2
      // 0b2: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/kp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: dup
      // 0b8: aload 8
      // 0ba: ifnull 102
      // 0bd: goto 0ca
      // 0c0: ldc2_w 640568923545020120
      // 0c3: lload 2
      // 0c4: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: athrow
      // 0ca: istore 11
      // 0cc: ifeq 0e6
      // 0cf: iload 11
      // 0d1: sipush 30139
      // 0d4: ldc2_w 8186738081683939707
      // 0d7: lload 2
      // 0d8: lxor
      // 0d9: invokedynamic m (IJ)I bsm=a/kp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: ixor
      // 0df: istore 12
      // 0e1: aload 8
      // 0e3: ifnonnull 178
      // 0e6: iload 11
      // 0e8: sipush 21377
      // 0eb: ldc2_w 159721529082021698
      // 0ee: lload 2
      // 0ef: lxor
      // 0f0: invokedynamic m (IJ)I bsm=a/kp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: goto 102
      // 0f8: ldc2_w 640568923545020120
      // 0fb: lload 2
      // 0fc: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: athrow
      // 102: ixor
      // 103: istore 12
      // 105: aload 8
      // 107: ifnonnull 178
      // 10a: return
      // 10b: ldc2_w 640568923545020120
      // 10e: lload 2
      // 10f: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: athrow
      // 115: aload 0
      // 116: iload 9
      // 118: ldc2_w 640746372504127589
      // 11b: lload 2
      // 11c: invokedynamic t (Ljava/lang/Object;IJJ)V bsm=a/kp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: bipush 0
      // 122: istore 10
      // 124: iload 10
      // 126: iload 9
      // 128: if_icmpge 154
      // 12b: aload 0
      // 12c: aload 8
      // 12e: ifnull 155
      // 131: getfield a/kp.r [I
      // 134: iload 10
      // 136: aload 1
      // 137: iload 10
      // 139: invokeinterface java/lang/CharSequence.charAt (I)C 2
      // 13e: iastore
      // 13f: aload 8
      // 141: iinc 10 1
      // 144: ifnonnull 124
      // 147: goto 154
      // 14a: ldc2_w 640568923545020120
      // 14d: lload 2
      // 14e: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: athrow
      // 154: aload 0
      // 155: lload 4
      // 157: iload 9
      // 159: bipush 2
      // 15a: anewarray 4
      // 15d: dup_x1
      // 15e: swap
      // 15f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 162: bipush 1
      // 163: swap
      // 164: aastore
      // 165: dup_x2
      // 166: dup_x2
      // 167: pop
      // 168: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 16b: bipush 0
      // 16c: swap
      // 16d: aastore
      // 16e: ldc2_w 640704655497126876
      // 171: lload 2
      // 172: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/kp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: return
      // 178: iload 12
      // 17a: iload 11
      // 17c: ixor
      // 17d: sipush 30139
      // 180: ldc2_w 8186738081683939707
      // 183: lload 2
      // 184: lxor
      // 185: invokedynamic m (IJ)I bsm=a/kp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: ixor
      // 18b: tableswitch 29 0 3 -129 -118 -262 -118
      // 1a8: aconst_null
      // 1a9: athrow
      // try (27 -> 30): 31 java/lang/IllegalArgumentException
      // try (43 -> 51): 52 java/lang/IllegalArgumentException
      // try (58 -> 97): 98 java/lang/IllegalArgumentException
      // try (112 -> 120): 121 java/lang/IllegalArgumentException
      // try (127 -> 130): 130 java/lang/IllegalArgumentException
      // try (144 -> 156): 157 java/lang/IllegalArgumentException
   }

   void g(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast java/util/List
      // 011: astore 2
      // 012: pop
      // 013: getstatic a/kp.a J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: lload 3
      // 01a: dup2
      // 01b: ldc2_w 25153425580766
      // 01e: lxor
      // 01f: lstore 5
      // 021: dup2
      // 022: ldc2_w 15122954661978
      // 025: lxor
      // 026: lstore 7
      // 028: pop2
      // 029: bipush 0
      // 02a: istore 10
      // 02c: ldc2_w -3649214718748718515
      // 02f: lload 3
      // 030: invokedynamic q (JJ)[La/AY; bsm=a/kp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: bipush 1
      // 036: istore 11
      // 038: astore 9
      // 03a: bipush 0
      // 03b: istore 12
      // 03d: iload 12
      // 03f: aload 2
      // 040: invokeinterface java/util/List.size ()I 1
      // 045: if_icmpge 139
      // 048: aload 2
      // 049: iload 12
      // 04b: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 050: checkcast a/Cj
      // 053: ldc2_w -3649116544737538590
      // 056: lload 3
      // 057: invokedynamic t (Ljava/lang/Object;JJ)Ljava/lang/CharSequence; bsm=a/kp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: astore 13
      // 05e: iload 11
      // 060: aload 9
      // 062: lconst_0
      // 063: lload 3
      // 064: lcmp
      // 065: ifge 06d
      // 068: ifnull 13b
      // 06b: aload 9
      // 06d: ifnull 0bc
      // 070: goto 07d
      // 073: ldc2_w -3649074049482497184
      // 076: lload 3
      // 077: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: athrow
      // 07d: ifeq 122
      // 080: goto 08d
      // 083: ldc2_w -3649074049482497184
      // 086: lload 3
      // 087: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: athrow
      // 08d: iload 10
      // 08f: lconst_0
      // 090: lload 3
      // 091: lcmp
      // 092: ifge 109
      // 095: aload 9
      // 097: ifnull 109
      // 09a: goto 0a7
      // 09d: ldc2_w -3649074049482497184
      // 0a0: lload 3
      // 0a1: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: athrow
      // 0a7: aload 13
      // 0a9: invokeinterface java/lang/CharSequence.length ()I 1
      // 0ae: iadd
      // 0af: goto 0bc
      // 0b2: ldc2_w -3649074049482497184
      // 0b5: lload 3
      // 0b6: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: athrow
      // 0bc: aload 0
      // 0bd: getfield a/kp.o I
      // 0c0: if_icmpgt 122
      // 0c3: aload 0
      // 0c4: lload 7
      // 0c6: aload 13
      // 0c8: iload 10
      // 0ca: aload 13
      // 0cc: invokeinterface java/lang/CharSequence.length ()I 1
      // 0d1: bipush 4
      // 0d2: anewarray 4
      // 0d5: dup_x1
      // 0d6: swap
      // 0d7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0da: bipush 3
      // 0db: swap
      // 0dc: aastore
      // 0dd: dup_x1
      // 0de: swap
      // 0df: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e2: bipush 2
      // 0e3: swap
      // 0e4: aastore
      // 0e5: dup_x1
      // 0e6: swap
      // 0e7: bipush 1
      // 0e8: swap
      // 0e9: aastore
      // 0ea: dup_x2
      // 0eb: dup_x2
      // 0ec: pop
      // 0ed: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f0: bipush 0
      // 0f1: swap
      // 0f2: aastore
      // 0f3: ldc2_w -3649322794056710333
      // 0f6: lload 3
      // 0f7: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/kp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: goto 109
      // 0ff: ldc2_w -3649074049482497184
      // 102: lload 3
      // 103: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: athrow
      // 109: aload 9
      // 10b: ifnull 11f
      // 10e: ifeq 122
      // 111: goto 11e
      // 114: ldc2_w -3649074049482497184
      // 117: lload 3
      // 118: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: athrow
      // 11e: bipush 1
      // 11f: goto 123
      // 122: bipush 0
      // 123: istore 11
      // 125: aload 9
      // 127: iload 10
      // 129: aload 13
      // 12b: invokeinterface java/lang/CharSequence.length ()I 1
      // 130: iadd
      // 131: istore 10
      // 133: iinc 12 1
      // 136: ifnonnull 03d
      // 139: iload 11
      // 13b: dup
      // 13c: istore 16
      // 13e: aload 9
      // 140: ifnull 18d
      // 143: ifeq 170
      // 146: goto 153
      // 149: ldc2_w -3649074049482497184
      // 14c: lload 3
      // 14d: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: athrow
      // 153: iload 16
      // 155: sipush 28410
      // 158: ldc2_w 4554563204292935557
      // 15b: lload 3
      // 15c: lxor
      // 15d: lconst_1
      // 15e: lload 3
      // 15f: lcmp
      // 160: ifge 17a
      // 163: invokedynamic m (IJ)I bsm=a/kp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: ixor
      // 169: istore 17
      // 16b: aload 9
      // 16d: ifnonnull 2cb
      // 170: iload 16
      // 172: sipush 25751
      // 175: ldc2_w 4322542619523085801
      // 178: lload 3
      // 179: lxor
      // 17a: invokedynamic m (IJ)I bsm=a/kp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: ixor
      // 180: goto 18d
      // 183: ldc2_w -3649074049482497184
      // 186: lload 3
      // 187: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: athrow
      // 18d: istore 17
      // 18f: aload 9
      // 191: ifnonnull 2cb
      // 194: iload 10
      // 196: aload 9
      // 198: ifnull 1f9
      // 19b: lload 3
      // 19c: lconst_1
      // 19d: lcmp
      // 19e: iflt 2de
      // 1a1: goto 1ae
      // 1a4: ldc2_w -3649074049482497184
      // 1a7: lload 3
      // 1a8: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: athrow
      // 1ae: aload 0
      // 1af: getfield a/kp.o I
      // 1b2: swap
      // 1b3: lconst_1
      // 1b4: lload 3
      // 1b5: lcmp
      // 1b6: ifgt 1eb
      // 1b9: dup_x1
      // 1ba: istore 16
      // 1bc: if_icmpne 1dc
      // 1bf: iload 16
      // 1c1: lconst_0
      // 1c2: lload 3
      // 1c3: lcmp
      // 1c4: ifgt 2de
      // 1c7: sipush 23961
      // 1ca: ldc2_w 1532752156031765731
      // 1cd: lload 3
      // 1ce: lxor
      // 1cf: invokedynamic m (IJ)I bsm=a/kp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: ixor
      // 1d5: istore 17
      // 1d7: aload 9
      // 1d9: ifnonnull 2cb
      // 1dc: iload 16
      // 1de: sipush 3656
      // 1e1: ldc2_w 7680574781169934129
      // 1e4: lload 3
      // 1e5: lxor
      // 1e6: invokedynamic m (IJ)I bsm=a/kp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: ixor
      // 1ec: goto 1f9
      // 1ef: ldc2_w -3649074049482497184
      // 1f2: lload 3
      // 1f3: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: athrow
      // 1f9: istore 17
      // 1fb: lload 3
      // 1fc: lconst_1
      // 1fd: lcmp
      // 1fe: ifle 206
      // 201: aload 9
      // 203: ifnonnull 2cb
      // 206: return
      // 207: ldc2_w -3649074049482497184
      // 20a: lload 3
      // 20b: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 210: athrow
      // 211: aload 0
      // 212: iload 10
      // 214: ldc2_w -3648967824442176035
      // 217: lload 3
      // 218: invokedynamic t (Ljava/lang/Object;IJJ)V bsm=a/kp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21d: bipush 0
      // 21e: istore 12
      // 220: bipush 0
      // 221: istore 13
      // 223: iload 13
      // 225: aload 2
      // 226: invokeinterface java/util/List.size ()I 1
      // 22b: if_icmpge 2a1
      // 22e: aload 9
      // 230: lconst_0
      // 231: lload 3
      // 232: lcmp
      // 233: ifgt 241
      // 236: ifnull 2ca
      // 239: aload 2
      // 23a: iload 13
      // 23c: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 241: goto 24e
      // 244: ldc2_w -3649074049482497184
      // 247: lload 3
      // 248: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24d: athrow
      // 24e: checkcast a/Cj
      // 251: ldc2_w -3649116544737538590
      // 254: lload 3
      // 255: invokedynamic t (Ljava/lang/Object;JJ)Ljava/lang/CharSequence; bsm=a/kp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25a: astore 14
      // 25c: bipush 0
      // 25d: istore 15
      // 25f: iload 15
      // 261: aload 14
      // 263: invokeinterface java/lang/CharSequence.length ()I 1
      // 268: if_icmpge 293
      // 26b: aload 0
      // 26c: getfield a/kp.r [I
      // 26f: aload 9
      // 271: ifnull 24e
      // 274: iload 12
      // 276: iinc 12 1
      // 279: aload 14
      // 27b: iload 15
      // 27d: invokeinterface java/lang/CharSequence.charAt (I)C 2
      // 282: iastore
      // 283: aload 9
      // 285: lload 3
      // 286: ldc2_w -1607447117603587058
      // 289: lcmp
      // 28a: iflt 29e
      // 28d: iinc 15 1
      // 290: ifnonnull 25f
      // 293: iinc 13 1
      // 296: lload 3
      // 297: lconst_1
      // 298: lcmp
      // 299: ifle 25c
      // 29c: aload 9
      // 29e: ifnonnull 223
      // 2a1: lload 3
      // 2a2: lconst_1
      // 2a3: lcmp
      // 2a4: ifle 22e
      // 2a7: aload 0
      // 2a8: lload 5
      // 2aa: iload 10
      // 2ac: bipush 2
      // 2ad: anewarray 4
      // 2b0: dup_x1
      // 2b1: swap
      // 2b2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2b5: bipush 1
      // 2b6: swap
      // 2b7: aastore
      // 2b8: dup_x2
      // 2b9: dup_x2
      // 2ba: pop
      // 2bb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2be: bipush 0
      // 2bf: swap
      // 2c0: aastore
      // 2c1: ldc2_w -3649009661712423324
      // 2c4: lload 3
      // 2c5: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/kp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ca: return
      // 2cb: iload 17
      // 2cd: iload 16
      // 2cf: ixor
      // 2d0: sipush 23961
      // 2d3: ldc2_w 1532752156031765731
      // 2d6: lload 3
      // 2d7: lxor
      // 2d8: invokedynamic m (IJ)I bsm=a/kp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2dd: ixor
      // 2de: tableswitch 30 0 3 -216 -205 -330 -205
      // 2fc: aconst_null
      // 2fd: athrow
      // try (49 -> 58): 59 java/lang/IllegalArgumentException
      // try (56 -> 64): 65 java/lang/IllegalArgumentException
      // try (63 -> 76): 77 java/lang/IllegalArgumentException
      // try (69 -> 84): 85 java/lang/IllegalArgumentException
      // try (89 -> 127): 128 java/lang/IllegalArgumentException
      // try (132 -> 135): 136 java/lang/IllegalArgumentException
      // try (155 -> 158): 159 java/lang/IllegalArgumentException
      // try (175 -> 184): 185 java/lang/IllegalArgumentException
      // try (190 -> 195): 200 java/lang/IllegalArgumentException
      // try (226 -> 235): 236 java/lang/IllegalArgumentException
      // try (245 -> 248): 248 java/lang/IllegalArgumentException
      // try (265 -> 274): 275 java/lang/IllegalArgumentException
   }

   int[] p(Object[] var1) {
      return this.r;
   }

   private void d(Object[] var1) {
      int var4 = (Integer)var1[1];
      long var2 = (Long)var1[0];
      var2 = a ^ var2;

      try {
         if (var4 < this.o) {
            Arrays.fill(this.r, var4, this.o, 0);
         }
      } catch (IllegalArgumentException var5) {
         throw b<"q">(var5, 5770211991231364648L, var2);
      }

      this.o = var4;
      this.p++;
   }

   private boolean Y(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 3
      // 03: aaload
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 2
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 5
      // 16: dup
      // 17: bipush 2
      // 18: aaload
      // 19: checkcast java/lang/Integer
      // 1c: invokevirtual java/lang/Integer.intValue ()I
      // 1f: istore 3
      // 20: pop
      // 21: getstatic a/kp.a J
      // 24: lload 5
      // 26: lxor
      // 27: lstore 5
      // 29: ldc2_w 4798430281495709057
      // 2c: lload 5
      // 2e: invokedynamic q (JJ)[La/AY; bsm=a/kp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: bipush 0
      // 34: istore 8
      // 36: astore 7
      // 38: iload 8
      // 3a: iload 2
      // 3b: if_icmpge 9e
      // 3e: aload 0
      // 3f: getfield a/kp.r [I
      // 42: iload 3
      // 43: iload 8
      // 45: iadd
      // 46: iaload
      // 47: aload 7
      // 49: lload 5
      // 4b: ldc2_w 4813171531222376910
      // 4e: lcmp
      // 4f: ifge 57
      // 52: ifnull a8
      // 55: aload 7
      // 57: ifnull 95
      // 5a: goto 68
      // 5d: ldc2_w 4798570124064025772
      // 60: lload 5
      // 62: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: aload 1
      // 69: bipush 1
      // 6a: aaload
      // 6b: checkcast java/lang/CharSequence
      // 6e: iload 8
      // 70: invokeinterface java/lang/CharSequence.charAt (I)C 2
      // 75: if_icmpeq 96
      // 78: goto 86
      // 7b: ldc2_w 4798570124064025772
      // 7e: lload 5
      // 80: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: athrow
      // 86: bipush 0
      // 87: goto 95
      // 8a: ldc2_w 4798570124064025772
      // 8d: lload 5
      // 8f: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: athrow
      // 95: ireturn
      // 96: iinc 8 1
      // 99: aload 7
      // 9b: ifnonnull 38
      // 9e: lload 5
      // a0: ldc2_w 2116586385488549862
      // a3: lcmp
      // a4: ifgt 3e
      // a7: bipush 1
      // a8: ireturn
      // try (33 -> 47): 48 java/lang/IllegalArgumentException
      // try (45 -> 59): 60 java/lang/IllegalArgumentException
      // try (52 -> 65): 66 java/lang/IllegalArgumentException
   }

   public static void r(AY[] var0) {
      J = var0;
   }

   public static AY[] D() {
      return J;
   }

   static {
      long var11 = a ^ 75303795880614L;
      a();
      AY[] var10000 = new AY[5];
      b<"q">(var10000, 5563327701680536198L, var11);
      Cipher var0;
      Cipher var14 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var14.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[8];
      int var3 = 0;
      String var4 = "\u0006\u0099Ê\u0089¼ÊÜíôû\u008c°ç´@\u0086\u009e©¼\u0015·wå\u0084\u0001d±£ÚÅã!v\u000bìÜ¥-j¼\u0002ØÕþûî§6";
      int var5 = "\u0006\u0099Ê\u0089¼ÊÜíôû\u008c°ç´@\u0086\u009e©¼\u0015·wå\u0084\u0001d±£ÚÅã!v\u000bìÜ¥-j¼\u0002ØÕþûî§6".length();
      byte var2 = 0;

      label23:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var15 = var6;
         var10001 = var3++;
         long var18 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var20 = -1;

         while (true) {
            long var8 = var18;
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
            long var22 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var20) {
               case 0:
                  var15[var10001] = var22;
                  if (var2 >= var5) {
                     b = var6;
                     c = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var15[var10001] = var22;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "à\u007fº¾è\u0082<\nTÁ\nvð-¸\u0003";
                  var5 = "à\u007fº¾è\u0082<\nTÁ\nvð-¸\u0003".length();
                  var2 = 0;
            }

            byte var17 = var2;
            var2 += 8;
            var7 = var4.substring(var17, var2).getBytes("ISO-8859-1");
            var15 = var6;
            var10001 = var3++;
            var18 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var20 = 0;
         }
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 23586;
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
         throw new RuntimeException("a/kp", var15);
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
         throw new RuntimeException("a/kp" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 58;
         case 1 -> 3;
         case 2 -> 55;
         case 3 -> 63;
         case 4 -> 54;
         case 5 -> 8;
         case 6 -> 30;
         case 7 -> 62;
         case 8 -> 48;
         case 9 -> 24;
         case 10 -> 32;
         case 11 -> 28;
         case 12 -> 17;
         case 13 -> 19;
         case 14 -> 31;
         case 15 -> 56;
         case 16 -> 21;
         case 17 -> 41;
         case 18 -> 36;
         case 19 -> 22;
         case 20 -> 57;
         case 21 -> 6;
         case 22 -> 42;
         case 23 -> 59;
         case 24 -> 61;
         case 25 -> 52;
         case 26 -> 2;
         case 27 -> 9;
         case 28 -> 51;
         case 29 -> 0;
         case 30 -> 26;
         case 31 -> 49;
         case 32 -> 39;
         case 33 -> 45;
         case 34 -> 43;
         case 35 -> 13;
         case 36 -> 23;
         case 37 -> 29;
         case 38 -> 5;
         case 39 -> 4;
         case 40 -> 53;
         case 41 -> 50;
         case 42 -> 18;
         case 43 -> 14;
         case 44 -> 20;
         case 45 -> 47;
         case 46 -> 38;
         case 47 -> 11;
         case 48 -> 46;
         case 49 -> 10;
         case 50 -> 7;
         case 51 -> 44;
         case 52 -> 27;
         case 53 -> 1;
         case 54 -> 25;
         case 55 -> 12;
         case 56 -> 34;
         case 57 -> 37;
         case 58 -> 60;
         case 59 -> 15;
         case 60 -> 40;
         case 61 -> 35;
         case 62 -> 16;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      e[0] = "2\u0007`\b";
      e[1] = "JG|\u001b\u001c>AHmT{>LCm\u001b^\u0013RA\u007f\u0017W<Tcr\u0019W\"TOe\u0014";
      e[2] = "2'u\u0002[:R";
      e[3] = "\u001e<2PKWk\u001c9_Z\u0018\n\u00122T^B~";
      e[4] = boolean.class;
      f[4] = "java/lang/Boolean";
      e[5] = "\u0011\u000fV^b%d/]Qsj\u0005!VZw0q";
      e[6] = void.class;
      f[6] = "java/lang/Void";
      e[7] = int.class;
      f[7] = "java/lang/Integer";
      e[8] = "1}d\u0018\bXQ";
      e[9] = "*g\rQ";
      e[10] = "[A\u0010iX\u001aPN\u0001&5\u001ePR5m\u0007\u0003TN\u0005m";
      e[11] = "4\u0011Z`p0?\u001eK/\u0011>4\u0015Ou";
      e[12] = "%tK2#*{y\u0019\u000eH\u0010}(L7&kp.Q7\u0019*=v\u0014eai:yG\u000e";
      e[13] = "\rQ\b\u0003hSS\\Z?\u001eiTITYb\u0015\u000fLS\u0004R";
      e[14] = "\u0005)\u001c\u0018\u0003G\u00055\u001d\u0011~M\u007fKC\u0012\u0000I\u00061\u0004T\u0019E;";
      e[15] = "\n,4g\u0005!T!f[V\u001bWs24Gj\u0005<kd?\"P)9#Np\u001fpi[";
      e[16] = "+\u001c\u001d7\n,u\u0011O\u000b\\\u0016s@\u001a2\u000fm~F\u000720*$\rDj^q5C\r\u000b";
      e[17] = "\u0012\u0013\u00035jnL\u001eQ\t\u0011TK\u0019Zy>3\u001f\r\rgPh\u001d\u0002Zh>3\fL\u0013\t";
      e[18] = "iJt%i\u00107G&\u0019)*0R(\u007fcVkW/\"S\u0016f[-x=Mw\u0015d\u0019";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, kp.class.getClassLoader());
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
            var12 = b(813747491406209L, 0L);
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
            var23 = b(813747491406209L, 0L);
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
            var23 = b(813747491406209L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 239 && var8 != 255 && var8 != 227 && var8 != 181) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 't') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'q') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 239) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 255) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 227) {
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
         throw new RuntimeException("a/kp" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
