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
import org.jspecify.annotations.Nullable;

public class qi extends qx {
   public final fb<KU> MR;
   public final Mk Mr;
   private final lc MZ;
   private @Nullable OB MA;
   private float Mq;
   private long Mu;
   private static final long ab = odd.UV(MethodHandles.lookup().lookupClass());
   private static final long[] db;
   private static final ConcurrentMap gb;
   private static final Map tb = new HashMap(13);
   private static final Object[] ub = new Object[74];
   private static final String[] vb = new String[74];

   public qi() {
      long var1 = ab ^ 18296635276563L;
      super(i<"Ç">(-5158552599033146981L, var1));
      this.MR = new fb<>();
      this.Mr = new Mk(this, 0.0F, i<"Ç">(-5157675952186883590L, var1));
      this.MZ = new lc(this);
   }

   public @Nullable OB i() {
      return this.MA;
   }

   @Override
   protected void M(CFK param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/qi.ab J
      // 003: ldc2_w 125865851737375
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 97312091549558
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 56588106764294
      // 014: lxor
      // 015: lstore 6
      // 017: dup2
      // 018: ldc2_w 23554715478043
      // 01b: lxor
      // 01c: lstore 8
      // 01e: dup2
      // 01f: ldc2_w 51809916033023
      // 022: lxor
      // 023: lstore 10
      // 025: pop2
      // 026: ldc2_w 5793577701811938940
      // 029: lload 2
      // 02a: invokedynamic b (JJ)[La/AY; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: astore 12
      // 031: ldc2_w 5799262817261480521
      // 034: lload 2
      // 035: invokedynamic Ç (JJ)[I bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: aload 1
      // 03b: ldc2_w 5792038670264424401
      // 03e: lload 2
      // 03f: invokedynamic C (Ljava/lang/Object;JJ)La/n8; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: invokevirtual a/n8.ordinal ()I
      // 047: iaload
      // 048: tableswitch 504 1 4 32 303 383 383
      // 068: aload 0
      // 069: getfield a/qi.MA La/OB;
      // 06c: ifnonnull 240
      // 06f: goto 07c
      // 072: ldc2_w 5798484361699361904
      // 075: lload 2
      // 076: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: athrow
      // 07c: aload 1
      // 07d: aload 12
      // 07f: ifnonnull 0bf
      // 082: goto 08f
      // 085: ldc2_w 5798484361699361904
      // 088: lload 2
      // 089: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: ldc2_w 5792827568720234643
      // 092: lload 2
      // 093: invokedynamic C (Ljava/lang/Object;JJ)La/tI; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: ldc2_w 5792085684668318611
      // 09b: lload 2
      // 09c: invokedynamic Ç (JJ)La/tI; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: if_acmpeq 240
      // 0a4: goto 0b1
      // 0a7: ldc2_w 5798484361699361904
      // 0aa: lload 2
      // 0ab: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: athrow
      // 0b1: aload 1
      // 0b2: goto 0bf
      // 0b5: ldc2_w 5798484361699361904
      // 0b8: lload 2
      // 0b9: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: ldc2_w 5793192686195203763
      // 0c2: lload 2
      // 0c3: invokedynamic C (Ljava/lang/Object;JJ)La/fS; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: ldc2_w 5793653476669539883
      // 0cb: lload 2
      // 0cc: invokedynamic Ç (JJ)La/fS; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: if_acmpne 240
      // 0d4: aload 0
      // 0d5: aload 1
      // 0d6: ldc2_w 5792657172690209488
      // 0d9: lload 2
      // 0da: invokedynamic C (Ljava/lang/Object;JJ)La/OB; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: lload 6
      // 0e1: bipush 2
      // 0e2: anewarray 148
      // 0e5: dup_x2
      // 0e6: dup_x2
      // 0e7: pop
      // 0e8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0eb: bipush 1
      // 0ec: swap
      // 0ed: aastore
      // 0ee: dup_x1
      // 0ef: swap
      // 0f0: bipush 0
      // 0f1: swap
      // 0f2: aastore
      // 0f3: ldc2_w 5793849354748491743
      // 0f6: lload 2
      // 0f7: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)La/OB; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: astore 13
      // 0fe: aload 12
      // 100: ifnonnull 140
      // 103: aload 13
      // 105: ifnull 172
      // 108: goto 115
      // 10b: ldc2_w 5798484361699361904
      // 10e: lload 2
      // 10f: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: athrow
      // 115: aload 1
      // 116: ldc2_w 5792805942037139516
      // 119: lload 2
      // 11a: invokedynamic C (Ljava/lang/Object;JJ)V bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: aload 1
      // 120: ldc2_w 5793804749092465872
      // 123: lload 2
      // 124: invokedynamic C (Ljava/lang/Object;JJ)V bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: aload 1
      // 12a: ldc2_w 5792546246611613728
      // 12d: lload 2
      // 12e: invokedynamic C (Ljava/lang/Object;JJ)V bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: goto 140
      // 136: ldc2_w 5798484361699361904
      // 139: lload 2
      // 13a: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: athrow
      // 140: aload 0
      // 141: lload 8
      // 143: aload 13
      // 145: aload 1
      // 146: ldc2_w 5798864669218454899
      // 149: lload 2
      // 14a: invokedynamic C (Ljava/lang/Object;JJ)F bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: bipush 3
      // 150: anewarray 148
      // 153: dup_x1
      // 154: swap
      // 155: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 158: bipush 2
      // 159: swap
      // 15a: aastore
      // 15b: dup_x1
      // 15c: swap
      // 15d: bipush 1
      // 15e: swap
      // 15f: aastore
      // 160: dup_x2
      // 161: dup_x2
      // 162: pop
      // 163: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 166: bipush 0
      // 167: swap
      // 168: aastore
      // 169: ldc2_w 5793302542240681516
      // 16c: lload 2
      // 16d: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: aload 12
      // 174: ifnull 240
      // 177: aload 0
      // 178: aload 12
      // 17a: ifnonnull 1b9
      // 17d: goto 18a
      // 180: ldc2_w 5798484361699361904
      // 183: lload 2
      // 184: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: athrow
      // 18a: getfield a/qi.MA La/OB;
      // 18d: ifnull 240
      // 190: goto 19d
      // 193: ldc2_w 5798484361699361904
      // 196: lload 2
      // 197: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: athrow
      // 19d: aload 0
      // 19e: aload 1
      // 19f: ldc2_w 5798864669218454899
      // 1a2: lload 2
      // 1a3: invokedynamic C (Ljava/lang/Object;JJ)F bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: putfield a/qi.Mq F
      // 1ab: aload 0
      // 1ac: goto 1b9
      // 1af: ldc2_w 5798484361699361904
      // 1b2: lload 2
      // 1b3: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: athrow
      // 1b9: ldc2_w 5792527606509115685
      // 1bc: lload 2
      // 1bd: invokedynamic C (Ljava/lang/Object;JJ)V bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: aload 12
      // 1c4: ifnull 240
      // 1c7: aload 0
      // 1c8: getfield a/qi.MA La/OB;
      // 1cb: ifnull 240
      // 1ce: goto 1db
      // 1d1: ldc2_w 5798484361699361904
      // 1d4: lload 2
      // 1d5: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: athrow
      // 1db: aload 1
      // 1dc: ldc2_w 5792038670264424401
      // 1df: lload 2
      // 1e0: invokedynamic C (Ljava/lang/Object;JJ)La/n8; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: ldc2_w 5793519816591119543
      // 1e8: lload 2
      // 1e9: invokedynamic Ç (JJ)La/n8; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ee: if_acmpne 224
      // 1f1: goto 1fe
      // 1f4: ldc2_w 5798484361699361904
      // 1f7: lload 2
      // 1f8: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fd: athrow
      // 1fe: aload 0
      // 1ff: lload 4
      // 201: bipush 1
      // 202: anewarray 148
      // 205: dup_x2
      // 206: dup_x2
      // 207: pop
      // 208: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 20b: bipush 0
      // 20c: swap
      // 20d: aastore
      // 20e: ldc2_w 5791790735945286041
      // 211: lload 2
      // 212: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 217: goto 224
      // 21a: ldc2_w 5798484361699361904
      // 21d: lload 2
      // 21e: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: athrow
      // 224: aload 0
      // 225: lload 10
      // 227: bipush 1
      // 228: anewarray 148
      // 22b: dup_x2
      // 22c: dup_x2
      // 22d: pop
      // 22e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 231: bipush 0
      // 232: swap
      // 233: aastore
      // 234: ldc2_w 5799358604343863632
      // 237: lload 2
      // 238: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23d: goto 240
      // 240: return
      // try (26 -> 39): 40 a/Pl
      // try (36 -> 47): 48 a/Pl
      // try (44 -> 59): 60 a/Pl
      // try (52 -> 65): 66 a/Pl
      // try (101 -> 105): 106 a/Pl
      // try (103 -> 122): 123 a/Pl
      // try (157 -> 162): 163 a/Pl
      // try (159 -> 169): 170 a/Pl
      // try (167 -> 181): 182 a/Pl
      // try (186 -> 194): 195 a/Pl
      // try (191 -> 207): 208 a/Pl
      // try (199 -> 226): 227 a/Pl
   }

   @Override
   protected void I(float param1, float param2, float param3, float param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/qi.ab J
      // 003: ldc2_w 47495277184866
      // 006: lxor
      // 007: lstore 5
      // 009: ldc2_w -9071457521409051647
      // 00c: lload 5
      // 00e: invokedynamic b (JJ)[La/AY; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: aload 0
      // 014: fload 1
      // 015: fload 2
      // 016: fload 3
      // 017: fload 4
      // 019: invokespecial a/qx.I (FFFF)V
      // 01c: aload 0
      // 01d: getfield a/qi.MA La/OB;
      // 020: astore 8
      // 022: astore 7
      // 024: aload 8
      // 026: aload 7
      // 028: ifnonnull 069
      // 02b: ifnull 09d
      // 02e: goto 03c
      // 031: ldc2_w -9077845603844729331
      // 034: lload 5
      // 036: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: athrow
      // 03c: aload 8
      // 03e: aload 7
      // 040: ifnonnull 07d
      // 043: goto 051
      // 046: ldc2_w -9077845603844729331
      // 049: lload 5
      // 04b: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: athrow
      // 051: ldc2_w -9077594479758971763
      // 054: lload 5
      // 056: invokedynamic C (Ljava/lang/Object;JJ)La/OB; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: goto 069
      // 05e: ldc2_w -9077845603844729331
      // 061: lload 5
      // 063: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: athrow
      // 069: aload 0
      // 06a: if_acmpne 09d
      // 06d: aload 8
      // 06f: goto 07d
      // 072: ldc2_w -9077845603844729331
      // 075: lload 5
      // 077: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: athrow
      // 07d: aload 7
      // 07f: ifnonnull 0ab
      // 082: ldc2_w -9071993023433833737
      // 085: lload 5
      // 087: invokedynamic C (Ljava/lang/Object;JJ)Z bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: ifeq 0a9
      // 08f: goto 09d
      // 092: ldc2_w -9077845603844729331
      // 095: lload 5
      // 097: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: athrow
      // 09d: return
      // 09e: ldc2_w -9077845603844729331
      // 0a1: lload 5
      // 0a3: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: athrow
      // 0a9: aload 8
      // 0ab: ldc2_w -9072025232827351403
      // 0ae: lload 5
      // 0b0: invokedynamic C (Ljava/lang/Object;JJ)F bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: fstore 9
      // 0b7: aload 0
      // 0b8: ldc2_w -9071194174318388537
      // 0bb: lload 5
      // 0bd: invokedynamic C (Ljava/lang/Object;JJ)La/CJE; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: ldc2_w -9077969555624514039
      // 0c5: lload 5
      // 0c7: invokedynamic C (Ljava/lang/Object;JJ)F bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: fneg
      // 0cd: aload 0
      // 0ce: getfield a/qi.Mr La/Mk;
      // 0d1: ldc2_w -9077717051729389966
      // 0d4: lload 5
      // 0d6: invokedynamic C (Ljava/lang/Object;JJ)F bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: fsub
      // 0dc: fstore 10
      // 0de: fload 10
      // 0e0: aload 0
      // 0e1: ldc2_w -9077641783304324766
      // 0e4: lload 5
      // 0e6: invokedynamic C (Ljava/lang/Object;JJ)F bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: aload 0
      // 0ec: ldc2_w -9071194174318388537
      // 0ef: lload 5
      // 0f1: invokedynamic C (Ljava/lang/Object;JJ)La/CJE; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: ldc2_w -9070607388460960566
      // 0f9: lload 5
      // 0fb: invokedynamic C (Ljava/lang/Object;JJ)F bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: fadd
      // 101: aload 0
      // 102: getfield a/qi.Mr La/Mk;
      // 105: ldc2_w -9077717051729389966
      // 108: lload 5
      // 10a: invokedynamic C (Ljava/lang/Object;JJ)F bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: fadd
      // 110: fload 9
      // 112: fsub
      // 113: invokestatic java/lang/Math.max (FF)F
      // 116: fstore 11
      // 118: aload 0
      // 119: aload 8
      // 11b: aload 0
      // 11c: getfield a/qi.Mq F
      // 11f: aload 0
      // 120: ldc2_w -9071194174318388537
      // 123: lload 5
      // 125: invokedynamic C (Ljava/lang/Object;JJ)La/CJE; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: ldc2_w -9077969555624514039
      // 12d: lload 5
      // 12f: invokedynamic C (Ljava/lang/Object;JJ)F bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: fsub
      // 135: fload 9
      // 137: fconst_2
      // 138: fdiv
      // 139: fsub
      // 13a: fload 10
      // 13c: fload 11
      // 13e: invokestatic java/lang/Math.clamp (FFF)F
      // 141: ldc2_w -9070453967433532883
      // 144: lload 5
      // 146: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;FJJ)V bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: return
      // try (17 -> 21): 22 a/Pl
      // try (20 -> 29): 30 a/Pl
      // try (26 -> 37): 38 a/Pl
      // try (42 -> 45): 46 a/Pl
      // try (50 -> 56): 57 a/Pl
      // try (52 -> 62): 62 a/Pl
   }

   private @Nullable OB p(Object[] param1) {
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
      // 004: checkcast a/OB
      // 007: astore 4
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: getstatic a/qi.ab J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: bipush 0
      // 01b: istore 6
      // 01d: ldc2_w 4978345398484267788
      // 020: lload 2
      // 021: invokedynamic b (JJ)[La/AY; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: aload 4
      // 028: astore 7
      // 02a: astore 5
      // 02c: aload 7
      // 02e: ifnull 16a
      // 031: aload 7
      // 033: aload 5
      // 035: ifnonnull 078
      // 038: aload 0
      // 039: if_acmpeq 16a
      // 03c: goto 049
      // 03f: ldc2_w 4974248002210926848
      // 042: lload 2
      // 043: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: athrow
      // 049: iload 6
      // 04b: aload 7
      // 04d: instanceof a/I2
      // 050: ior
      // 051: istore 6
      // 053: ldc2_w 7456671035711679787
      // 056: lload 2
      // 057: lcmp
      // 058: ifle 165
      // 05b: aload 7
      // 05d: aload 5
      // 05f: ifnonnull 163
      // 062: ldc2_w 4974490063916215168
      // 065: lload 2
      // 066: invokedynamic C (Ljava/lang/Object;JJ)La/OB; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: goto 078
      // 06e: ldc2_w 4974248002210926848
      // 071: lload 2
      // 072: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: athrow
      // 078: aload 0
      // 079: if_acmpne 158
      // 07c: iload 6
      // 07e: dup
      // 07f: istore 8
      // 081: aload 5
      // 083: ifnonnull 0d0
      // 086: ifeq 0b3
      // 089: goto 096
      // 08c: ldc2_w 4974248002210926848
      // 08f: lload 2
      // 090: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: iload 8
      // 098: sipush 7053
      // 09b: ldc2_w 6715653602724947119
      // 09e: lload 2
      // 09f: lload 2
      // 0a0: lconst_1
      // 0a1: lcmp
      // 0a2: ifle 0bc
      // 0a5: lxor
      // 0a6: invokedynamic a (IJ)I bsm=a/qi.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: ixor
      // 0ac: istore 9
      // 0ae: aload 5
      // 0b0: ifnull 172
      // 0b3: iload 8
      // 0b5: sipush 5042
      // 0b8: ldc2_w 9129790279014952087
      // 0bb: lload 2
      // 0bc: lxor
      // 0bd: invokedynamic a (IJ)I bsm=a/qi.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: ixor
      // 0c3: goto 0d0
      // 0c6: ldc2_w 4974248002210926848
      // 0c9: lload 2
      // 0ca: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: athrow
      // 0d0: istore 9
      // 0d2: aload 5
      // 0d4: ifnull 172
      // 0d7: aload 7
      // 0d9: ldc2_w 4977843010925708794
      // 0dc: lload 2
      // 0dd: invokedynamic C (Ljava/lang/Object;JJ)Z bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: aload 5
      // 0e4: ifnonnull 140
      // 0e7: lconst_0
      // 0e8: lload 2
      // 0e9: lcmp
      // 0ea: ifge 185
      // 0ed: goto 0fa
      // 0f0: ldc2_w 4974248002210926848
      // 0f3: lload 2
      // 0f4: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: athrow
      // 0fa: dup
      // 0fb: lload 2
      // 0fc: lconst_0
      // 0fd: lcmp
      // 0fe: ifle 132
      // 101: istore 8
      // 103: ifne 123
      // 106: iload 8
      // 108: sipush 8401
      // 10b: ldc2_w 3556138853128347632
      // 10e: lload 2
      // 10f: lxor
      // 110: invokedynamic a (IJ)I bsm=a/qi.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: lload 2
      // 116: lconst_0
      // 117: lcmp
      // 118: iflt 184
      // 11b: ixor
      // 11c: istore 9
      // 11e: aload 5
      // 120: ifnull 172
      // 123: iload 8
      // 125: sipush 5617
      // 128: ldc2_w 4396877371673586389
      // 12b: lload 2
      // 12c: lxor
      // 12d: invokedynamic a (IJ)I bsm=a/qi.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: ixor
      // 133: goto 140
      // 136: ldc2_w 4974248002210926848
      // 139: lload 2
      // 13a: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: athrow
      // 140: istore 9
      // 142: aload 5
      // 144: ifnull 172
      // 147: aload 7
      // 149: goto 157
      // 14c: ldc2_w 4974248002210926848
      // 14f: lload 2
      // 150: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: athrow
      // 156: aconst_null
      // 157: areturn
      // 158: aload 7
      // 15a: ldc2_w 4974490063916215168
      // 15d: lload 2
      // 15e: invokedynamic C (Ljava/lang/Object;JJ)La/OB; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: astore 7
      // 165: aload 5
      // 167: ifnull 02c
      // 16a: lload 2
      // 16b: lconst_1
      // 16c: lcmp
      // 16d: iflt 158
      // 170: aconst_null
      // 171: areturn
      // 172: iload 9
      // 174: iload 8
      // 176: ixor
      // 177: sipush 5042
      // 17a: ldc2_w 9129790279014952087
      // 17d: lload 2
      // 17e: lxor
      // 17f: invokedynamic a (IJ)I bsm=a/qi.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: ixor
      // 185: tableswitch 31 0 3 -47 -174 -62 -47
      // 1a4: aconst_null
      // 1a5: athrow
      // try (27 -> 32): 33 a/Pl
      // try (46 -> 52): 53 a/Pl
      // try (62 -> 65): 66 a/Pl
      // try (82 -> 91): 92 a/Pl
      // try (97 -> 105): 110 a/Pl
      // try (133 -> 142): 143 a/Pl
      // try (148 -> 152): 152 a/Pl
   }

   private void N(Object[] param1) {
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
      // 004: checkcast a/OB
      // 007: astore 5
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: getstatic a/qi.ab J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: ldc2_w 4398755525473897233
      // 01d: lload 2
      // 01e: invokedynamic b (JJ)[La/AY; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: aload 0
      // 024: aload 5
      // 026: putfield a/qi.MA La/OB;
      // 029: aload 0
      // 02a: aload 1
      // 02b: bipush 2
      // 02c: aaload
      // 02d: checkcast java/lang/Float
      // 030: invokevirtual java/lang/Float.floatValue ()F
      // 033: putfield a/qi.Mq F
      // 036: aload 5
      // 038: ldc2_w 4398360171378831569
      // 03b: lload 2
      // 03c: invokedynamic C (Ljava/lang/Object;JJ)La/C0; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: ldc2_w 4399351133591716536
      // 044: lload 2
      // 045: invokedynamic Ç (JJ)La/CD; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: bipush 1
      // 04b: ldc2_w 4399773894019236227
      // 04e: lload 2
      // 04f: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: astore 6
      // 056: aload 0
      // 057: ldc2_w 4399876682601679712
      // 05a: lload 2
      // 05b: invokedynamic C (Ljava/lang/Object;JJ)La/C0; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: ldc2_w 4399351133591716536
      // 063: lload 2
      // 064: invokedynamic Ç (JJ)La/CD; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: bipush 1
      // 06a: ldc2_w 4399773894019236227
      // 06d: lload 2
      // 06e: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: aload 6
      // 075: aload 0
      // 076: ldc2_w 4399203593527625927
      // 079: lload 2
      // 07a: invokedynamic C (Ljava/lang/Object;JJ)La/f; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: astore 7
      // 081: ifnonnull 101
      // 084: aload 7
      // 086: ifnull 0f7
      // 089: goto 096
      // 08c: ldc2_w 4401479389276596509
      // 08f: lload 2
      // 090: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: aload 7
      // 098: aload 6
      // 09a: ifnonnull 0ea
      // 09d: goto 0aa
      // 0a0: ldc2_w 4401479389276596509
      // 0a3: lload 2
      // 0a4: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: athrow
      // 0aa: ldc2_w 4401234224302156199
      // 0ad: lload 2
      // 0ae: invokedynamic C (Ljava/lang/Object;JJ)Z bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: ifne 0f7
      // 0b6: goto 0c3
      // 0b9: ldc2_w 4401479389276596509
      // 0bc: lload 2
      // 0bd: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: athrow
      // 0c3: aload 0
      // 0c4: aload 7
      // 0c6: ldc2_w 4397838273620373244
      // 0c9: lload 2
      // 0ca: invokedynamic C (Ljava/lang/Object;JJ)La/A1; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: ldc2_w 4398996122441255824
      // 0d2: lload 2
      // 0d3: invokedynamic C (Ljava/lang/Object;JJ)J bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: putfield a/qi.Mu J
      // 0db: aload 7
      // 0dd: goto 0ea
      // 0e0: ldc2_w 4401479389276596509
      // 0e3: lload 2
      // 0e4: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: athrow
      // 0ea: aload 0
      // 0eb: getfield a/qi.MZ La/lc;
      // 0ee: ldc2_w 4401150599895379447
      // 0f1: lload 2
      // 0f2: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: aload 0
      // 0f8: ldc2_w 4399552610561553480
      // 0fb: lload 2
      // 0fc: invokedynamic C (Ljava/lang/Object;JJ)V bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: return
      // try (59 -> 62): 63 a/Pl
      // try (60 -> 70): 71 a/Pl
      // try (67 -> 79): 80 a/Pl
      // try (75 -> 94): 95 a/Pl
   }

   private void w(Object[] param1) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/qi.ab J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -4400088669663365899
      // 15: lload 2
      // 16: invokedynamic b (JJ)[La/AY; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 0
      // 1c: getfield a/qi.MA La/OB;
      // 1f: astore 5
      // 21: astore 4
      // 23: aload 0
      // 24: aload 4
      // 26: ifnonnull 8e
      // 29: aconst_null
      // 2a: putfield a/qi.MA La/OB;
      // 2d: lconst_0
      // 2e: lload 2
      // 2f: lcmp
      // 30: ifge 8d
      // 33: aload 5
      // 35: ifnull 70
      // 38: goto 45
      // 3b: ldc2_w -4399726162992032007
      // 3e: lload 2
      // 3f: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: aload 5
      // 47: ldc2_w -4400536668372463819
      // 4a: lload 2
      // 4b: invokedynamic C (Ljava/lang/Object;JJ)La/C0; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: ldc2_w -4401818940965864100
      // 53: lload 2
      // 54: invokedynamic Ç (JJ)La/CD; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: bipush 0
      // 5a: ldc2_w -4401396203328422297
      // 5d: lload 2
      // 5e: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: goto 70
      // 66: ldc2_w -4399726162992032007
      // 69: lload 2
      // 6a: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: aload 0
      // 71: ldc2_w -4401218625031523196
      // 74: lload 2
      // 75: invokedynamic C (Ljava/lang/Object;JJ)La/C0; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: ldc2_w -4401818940965864100
      // 7d: lload 2
      // 7e: invokedynamic Ç (JJ)La/CD; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: bipush 0
      // 84: ldc2_w -4401396203328422297
      // 87: lload 2
      // 88: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: aload 0
      // 8e: ldc2_w -4401596040805938260
      // 91: lload 2
      // 92: invokedynamic C (Ljava/lang/Object;JJ)V bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: return
      // try (19 -> 30): 31 a/Pl
      // try (22 -> 46): 47 a/Pl
   }

   private void t(Object[] param1) {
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
      // 00b: pop
      // 00c: getstatic a/qi.ab J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: ldc2_w -403413886134629252
      // 015: lload 2
      // 016: invokedynamic b (JJ)[La/AY; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b: aload 0
      // 01c: getfield a/qi.MA La/OB;
      // 01f: astore 5
      // 021: astore 4
      // 023: aload 5
      // 025: aload 4
      // 027: ifnonnull 052
      // 02a: ifnull 056
      // 02d: goto 03a
      // 030: ldc2_w -398428094700179856
      // 033: lload 2
      // 034: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: athrow
      // 03a: aload 5
      // 03c: ldc2_w -398397399140592400
      // 03f: lload 2
      // 040: invokedynamic C (Ljava/lang/Object;JJ)La/OB; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: goto 052
      // 048: ldc2_w -398428094700179856
      // 04b: lload 2
      // 04c: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: athrow
      // 052: aload 0
      // 053: if_acmpeq 061
      // 056: return
      // 057: ldc2_w -398428094700179856
      // 05a: lload 2
      // 05b: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: athrow
      // 061: bipush -1
      // 062: istore 6
      // 064: bipush 0
      // 065: istore 7
      // 067: bipush 0
      // 068: istore 8
      // 06a: iload 8
      // 06c: aload 0
      // 06d: ldc2_w -401114643794962289
      // 070: lload 2
      // 071: invokedynamic C (Ljava/lang/Object;JJ)I bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: if_icmpge 0fd
      // 079: aload 0
      // 07a: iload 8
      // 07c: ldc2_w -403552067434068493
      // 07f: lload 2
      // 080: invokedynamic C (Ljava/lang/Object;IJJ)La/OB; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: astore 9
      // 087: aload 9
      // 089: lconst_0
      // 08a: lload 2
      // 08b: lcmp
      // 08c: ifgt 0c6
      // 08f: aload 4
      // 091: ifnonnull 0c6
      // 094: aload 5
      // 096: if_acmpne 0b7
      // 099: goto 0a6
      // 09c: ldc2_w -398428094700179856
      // 09f: lload 2
      // 0a0: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: athrow
      // 0a6: iload 8
      // 0a8: istore 6
      // 0aa: ldc2_w -6069858758310531202
      // 0ad: lload 2
      // 0ae: lcmp
      // 0af: ifgt 0f8
      // 0b2: aload 4
      // 0b4: ifnull 0f5
      // 0b7: aload 9
      // 0b9: goto 0c6
      // 0bc: ldc2_w -398428094700179856
      // 0bf: lload 2
      // 0c0: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: athrow
      // 0c6: ldc2_w -404592908653507448
      // 0c9: lload 2
      // 0ca: invokedynamic C (Ljava/lang/Object;JJ)F bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: aload 9
      // 0d1: ldc2_w -403972277544974616
      // 0d4: lload 2
      // 0d5: invokedynamic C (Ljava/lang/Object;JJ)F bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: fconst_2
      // 0db: fdiv
      // 0dc: fadd
      // 0dd: aload 0
      // 0de: getfield a/qi.Mq F
      // 0e1: fcmpg
      // 0e2: ifge 0f5
      // 0e5: iinc 7 1
      // 0e8: goto 0f5
      // 0eb: ldc2_w -398428094700179856
      // 0ee: lload 2
      // 0ef: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: athrow
      // 0f5: iinc 8 1
      // 0f8: aload 4
      // 0fa: ifnull 06a
      // 0fd: iload 6
      // 0ff: dup
      // 100: istore 10
      // 102: aload 4
      // 104: ifnonnull 151
      // 107: iflt 134
      // 10a: goto 117
      // 10d: ldc2_w -398428094700179856
      // 110: lload 2
      // 111: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: athrow
      // 117: iload 10
      // 119: lconst_1
      // 11a: lload 2
      // 11b: lcmp
      // 11c: ifge 144
      // 11f: sipush 20722
      // 122: ldc2_w 3949524561388294308
      // 125: lload 2
      // 126: lxor
      // 127: invokedynamic a (IJ)I bsm=a/qi.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: ixor
      // 12d: istore 11
      // 12f: aload 4
      // 131: ifnull 1f2
      // 134: iload 10
      // 136: sipush 17818
      // 139: ldc2_w 2828205666557773258
      // 13c: lload 2
      // 13d: lxor
      // 13e: invokedynamic a (IJ)I bsm=a/qi.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: ixor
      // 144: goto 151
      // 147: ldc2_w -398428094700179856
      // 14a: lload 2
      // 14b: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: athrow
      // 151: istore 11
      // 153: aload 4
      // 155: ifnull 1f2
      // 158: iload 7
      // 15a: aload 4
      // 15c: ifnonnull 1bd
      // 15f: lconst_0
      // 160: lload 2
      // 161: lcmp
      // 162: ifgt 205
      // 165: goto 172
      // 168: ldc2_w -398428094700179856
      // 16b: lload 2
      // 16c: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: athrow
      // 172: iload 6
      // 174: lload 2
      // 175: lconst_1
      // 176: lcmp
      // 177: iflt 1af
      // 17a: swap
      // 17b: dup_x1
      // 17c: istore 10
      // 17e: if_icmpeq 1a0
      // 181: iload 10
      // 183: sipush 8506
      // 186: ldc2_w 7603076238898143593
      // 189: lload 2
      // 18a: ldc2_w 6622570384688127897
      // 18d: lcmp
      // 18e: ifge 1ff
      // 191: lload 2
      // 192: lxor
      // 193: invokedynamic a (IJ)I bsm=a/qi.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: ixor
      // 199: istore 11
      // 19b: aload 4
      // 19d: ifnull 1f2
      // 1a0: iload 10
      // 1a2: sipush 26766
      // 1a5: ldc2_w 1409371117720201433
      // 1a8: lload 2
      // 1a9: lxor
      // 1aa: invokedynamic a (IJ)I bsm=a/qi.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: ixor
      // 1b0: goto 1bd
      // 1b3: ldc2_w -398428094700179856
      // 1b6: lload 2
      // 1b7: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: athrow
      // 1bd: istore 11
      // 1bf: lload 2
      // 1c0: ldc2_w -8778430877593728487
      // 1c3: lcmp
      // 1c4: iflt 1e4
      // 1c7: aload 4
      // 1c9: ifnull 1f2
      // 1cc: aload 0
      // 1cd: getfield a/qi.MR La/fb;
      // 1d0: new a/KU
      // 1d3: dup
      // 1d4: iload 6
      // 1d6: iload 7
      // 1d8: invokespecial a/KU.<init> (II)V
      // 1db: ldc2_w -403568170641053580
      // 1de: lload 2
      // 1df: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: goto 1f1
      // 1e7: ldc2_w -398428094700179856
      // 1ea: lload 2
      // 1eb: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/qi.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0: athrow
      // 1f1: return
      // 1f2: iload 11
      // 1f4: iload 10
      // 1f6: ixor
      // 1f7: sipush 20722
      // 1fa: ldc2_w 3949524561388294308
      // 1fd: lload 2
      // 1fe: lxor
      // 1ff: invokedynamic a (IJ)I bsm=a/qi.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 204: ixor
      // 205: tableswitch 31 0 3 -173 -20 -57 -20
      // 224: aconst_null
      // 225: athrow
      // try (19 -> 23): 24 a/Pl
      // try (22 -> 32): 33 a/Pl
      // try (37 -> 40): 40 a/Pl
      // try (62 -> 71): 72 a/Pl
      // try (82 -> 85): 86 a/Pl
      // try (90 -> 105): 106 a/Pl
      // try (116 -> 119): 120 a/Pl
      // try (136 -> 145): 146 a/Pl
      // try (151 -> 156): 161 a/Pl
      // try (186 -> 195): 196 a/Pl
      // try (205 -> 217): 218 a/Pl
   }

   static {
      n();
      long var0 = ab ^ 96245916215056L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[8];
      int var5 = 0;
      String var6 = "\u0017EÙÀ¥\u0085\u008b>©Å\u001dï\r,»Å0Æ \ný>.\fçp\u0004\u00053\u0012$c>½L\u0007Õ¸À|Â\u0002Ø3\"º\u008e\u0097";
      int var7 = "\u0017EÙÀ¥\u0085\u008b>©Å\u001dï\r,»Å0Æ \ný>.\fçp\u0004\u00053\u0012$c>½L\u0007Õ¸À|Â\u0002Ø3\"º\u008e\u0097".length();
      byte var4 = 0;

      label23:
      while (true) {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         long[] var14 = var8;
         var10001 = var5++;
         long var17 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var10 = var17;
            byte[] var12 = var2.doFinal(
               new byte[]{
                  (byte)(var10 >>> 56),
                  (byte)(var10 >>> 48),
                  (byte)(var10 >>> 40),
                  (byte)(var10 >>> 32),
                  (byte)(var10 >>> 24),
                  (byte)(var10 >>> 16),
                  (byte)(var10 >>> 8),
                  (byte)var10
               }
            );
            long var21 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var4 >= var7) {
                     db = var8;
                     gb = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "HôÇjêògß|ö>Ë\u0080Â·û";
                  var7 = "HôÇjêògß|ö>Ë\u0080Â·û".length();
                  var4 = 0;
            }

            byte var16 = var4;
            var4 += 8;
            var9 = var6.substring(var16, var4).getBytes("ISO-8859-1");
            var14 = var8;
            var10001 = var5++;
            var17 = (var9[0] & 255L) << 56
               | (var9[1] & 255L) << 48
               | (var9[2] & 255L) << 40
               | (var9[3] & 255L) << 32
               | (var9[4] & 255L) << 24
               | (var9[5] & 255L) << 16
               | (var9[6] & 255L) << 8
               | var9[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int e(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31295;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = gb.get(var14);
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
      long var5 = db[var3];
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
      Object[] var9 = (Object[])tb.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            tb.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/qi", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = gb.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int c(int var0, long var1, int var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static int e(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = e(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("c", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/qi" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (vb[var4] != null) {
         return var4;
      }

      Object var5 = ub[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 8;
         case 1 -> 50;
         case 2 -> 10;
         case 3 -> 52;
         case 4 -> 4;
         case 5 -> 5;
         case 6 -> 18;
         case 7 -> 3;
         case 8 -> 24;
         case 9 -> 38;
         case 10 -> 6;
         case 11 -> 37;
         case 12 -> 23;
         case 13 -> 59;
         case 14 -> 51;
         case 15 -> 11;
         case 16 -> 1;
         case 17 -> 13;
         case 18 -> 63;
         case 19 -> 47;
         case 20 -> 56;
         case 21 -> 41;
         case 22 -> 62;
         case 23 -> 48;
         case 24 -> 7;
         case 25 -> 49;
         case 26 -> 20;
         case 27 -> 40;
         case 28 -> 15;
         case 29 -> 30;
         case 30 -> 61;
         case 31 -> 60;
         case 32 -> 34;
         case 33 -> 16;
         case 34 -> 28;
         case 35 -> 31;
         case 36 -> 17;
         case 37 -> 42;
         case 38 -> 25;
         case 39 -> 29;
         case 40 -> 53;
         case 41 -> 26;
         case 42 -> 54;
         case 43 -> 32;
         case 44 -> 14;
         case 45 -> 39;
         case 46 -> 35;
         case 47 -> 46;
         case 48 -> 55;
         case 49 -> 0;
         case 50 -> 44;
         case 51 -> 2;
         case 52 -> 12;
         case 53 -> 57;
         case 54 -> 33;
         case 55 -> 43;
         case 56 -> 19;
         case 57 -> 21;
         case 58 -> 58;
         case 59 -> 27;
         case 60 -> 9;
         case 61 -> 45;
         case 62 -> 36;
         default -> 22;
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

      vb[var4] = new String(var13);
      return var4;
   }

   private static void n() {
      ub[0] = "N6\u001c/";
      ub[1] = boolean.class;
      vb[1] = "java/lang/Boolean";
      ub[2] = float.class;
      vb[2] = "java/lang/Float";
      ub[3] = "c\\c1";
      ub[4] = "&k^B\u000e";
      ub[5] = "sy\u0000{";
      ub[6] = "\u0011Z|h\u0018`q";
      ub[7] = "D\u0018e0";
      ub[8] = void.class;
      vb[8] = "java/lang/Void";
      ub[9] = ")\u007fLp";
      ub[10] = ";[\u0011z";
      ub[11] = "\u0013\u00029K";
      ub[12] = "\b?\t~";
      ub[13] = "\u0014w|\u000f";
      ub[14] = long.class;
      vb[14] = "java/lang/Long";
      ub[15] = "YEM";
      ub[16] = "{}Ro";
      ub[17] = "E$j\b";
      ub[18] = "y\u000e\u0003`b";
      ub[19] = "^4\u000b}";
      ub[20] = ":\u0013\u0007j";
      ub[21] = "\"maX\u00180WMjW\t\u007f6Ca\\\r%B";
      ub[22] = "nAm\\";
      ub[23] = "p,<tr-\u0005\f7{cbd\u0002<pg8\u0010";
      ub[24] = "\u0010{U\u0013\u0006\u0003e[^\u001c\u0017L\u0004UU\u0017\u0013\u0016p";
      ub[25] = "KmIr";
      ub[26] = ".P";
      ub[27] = "l\u0011$@;\u001e\u00191/O*Qx?$D.\u000b\f";
      ub[28] = int.class;
      vb[28] = "java/lang/Integer";
      ub[29] = "\u0014AJv";
      ub[30] = "rg\boH}yh\u0019 )src\u001dz";
      ub[31] = "\u001bw;\u0003\"KC>bV\u0012C!ma\u0003)\n]c3\rw3";
      ub[32] = "]y-9\b\u0004]?h,2$l)jsHUW'`v@i";
      ub[33] = "WO+\u00024\u001eQ\f \u0007Z.<X+\u00148\u0016]\u000e.\u0001js";
      ub[34] = "nt\"\u000ba_=g?\u0014\u001e,\u0000t \u0019`\u001e>'3\u0004\u007f";
      ub[35] = "rP4N\u0010:*\u0019m\u001b >H\u0012?A_|2\u0013dYCB";
      ub[36] = "h_rY\"\u0000fDu\bF\u001fW\u001bi\u0003|\u0016%\u0015r\u0004-";
      ub[37] = "\u001e%85\u0016vFla`&w$6`dAo]-!2H\u000e";
      ub[38] = "6\u001e\u0000\u007f>#nWY*\u000e'\f\u0006\u0010s69|\u0006X)i[1\u001b\fxa*g\u000e^j\u000e";
      ub[39] = "QtqqHEJ~%7wX;q 3\u000b\u000bJj*gM";
      ub[40] = "b\u0019\u007f\u0002?1:P&W\u000f)X]b\u0005b&)\u000bwWpI";
      ub[41] = "m\u000eZ\u000fG\u007fkMQ\n)l\u0006HD\u0019D}w\u001eQKV\u0012";
      ub[42] = "\u000bUWR\u0019f\r\u0016\\Wwo`\u0015IB\to^IW\u0019w";
      ub[43] = "[I[\fd1Z\u0012C\u0010Z5\u0007#\u0004K=v\u0011\u001dF\u0012:z`";
      ub[44] = "<Ev%TEd\f/pdz\u0006\u0007k$\u001aY8[u\u007fd\u0007>[*>ZEg\\&OYAkQx>\u000fT9C\u0017";
      ub[45] = "N#k\u0019\\\u0015\u0005l;\fd\u0002~9dX\u0018M\u000f\"n\f^rGj0]UJ\u001e74\u0014dO\u0002>f\t\u0015\u0019\u0017ltf";
      ub[46] = "\u00065[83eZ+\u0000F>[\u0007qW{&eE(PwW";
      ub[47] = "lL\u000b~o?4\u0005R+_5V\u0005\u001at \u007f1NU$5G";
      ub[48] = "iw[ph#r6\ry\t\"\u0003\u007fYj{`n\u007f\u001f/nZ";
      ub[49] = "\u0014wu%\u0017>\u0014p?:,8+q>-V|Rq9gI";
      ub[50] = "~\tau\u001d]xJjpsk\u0015\u001eq>L\ns\u001dn5L0";
      ub[51] = "\u0018X\n;\u001e_@\u0011Sn.a\"@\u001a7\u0016ER@RmI'\u001f]\u0006<AVIHT..";
      ub[52] = "\u007fX0\u001f\u000eXy\u001b;\u001a`I\u0014\u001e.\t\rZeH;[\u001f5";
      ub[53] = "q5\u0003pd.wv\bu\n\u0005\u001a \u000fgt<$s\u001czkC";
      ub[54] = "2=\u0018\u0019\u0004|n#Cg\tB0xH\\Qzi%L\u0015`";
      ub[55] = "lcHJ\bZ0}\u00134\u0017dm'D\t\u001dZ/~C\u0005l";
      ub[56] = "+\rFR\u0013Y(\u0012MR)z\u0000\"- ~{\n1*mEMw@L\u000bFR|@";
      ub[57] = ">8\u0016|2.b&M\u0002$\u001054\u001d}nw~{MhV";
      ub[58] = "aUC\u001f4wg\u0016H\u001aZq\n\u0013]\t7u{EH[%\u001a";
      ub[59] = "N8^u\fk\u0016q\u0007 <kt Ny\u0004q\u0004 \u0006#[\u0013O=TaX-\u0013#\u000f\u001f";
      ub[60] = "UAa\u0002g \nZgT\u0017~6Dc\u0006o,\tVrUe\u0010\u000b[rSxa]N A\u0017";
      ub[61] = "\u0015\rA[@cMD\u0018\u000epX/\u0017\u001b[K\"S\u0019IU\u0015\u001b\u0014\bKO\u0014%H\u0016\u00101";
      ub[62] = "\r07>\u000bR[5\"lnia>81\fV\u0000h=$^";
      ub[63] = "U(64 ;\u001e3'#QVnw 6?2\f$8/2\n";
      ub[64] = "+}p%\u0007\u00190<&,f-A}ry]Qy$/}\u0014`";
      ub[65] = "\u001d\u0007</s\u001d\u0006Fj&\u0012*wU:q\u007f\u0000\u0005\u0001vy}dJBj%}\u0015\u001cW87\u0012";
      ub[66] = "&A\u000emQ\u0012 \u0002\u0005h?5M\u0000Tq\u0002\u000esB\rv\u000e\u007f";
      ub[67] = "=\u0006+#no<]3?PkBltd7(wR6=0$\u0006";
      ub[68] = "\u0000[\u001e<1tRY\u0016|\u000b\u0017=XIc68\u0003\u001a\u0010d:I";
      ub[69] = "L\t\u0006$G\u0000\u0014@_qw\u0011vN\n+\u001e\u0013\u001d\u001cX-FxH\u001d\u0002'\u001c\u0013\u001aO\u0004\u007fw";
      ub[70] = "/=\u0019[#=s#B%\u001e\u0003/=\u0019[#=s#B%";
      ub[71] = "#po1\u0004L{96d4O\u001936<\tE'qo;\u00054";
      ub[72] = "KC-hAv\u001bAwcx[+I*zDq\u0011X!g\u0014";
      ub[73] = "4=\u0001%\r\fltXp=\u000b\u000e%\u0011)\u0005\u0016~%YsZt38\r\"R\u0005e-_0=";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = ub[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(vb[var4], false, qi.class.getClassLoader());
            ub[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = h(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = ub[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = vb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = g(var12, var10, var11);
         if (var13 != null) {
            ub[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = h(var14[var15], var10, var11);
               if (var13 != null) {
                  ub[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = n(2113065995469875L, 0L);
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = h(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = ub[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = vb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = g(var23, var10, var15, var13, var14);
         if (var26 != null) {
            ub[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = n(2113065995469875L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = h(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  ub[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = n(2113065995469875L, 0L);
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 228 && var8 != 235 && var8 != 199 && var8 != 248) {
            var11 = p(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)ub[m(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'C') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'b') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)ub[m(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 228) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 235) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 199) {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite i(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/qi" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
