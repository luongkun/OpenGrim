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
import java.util.List;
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

public class A1 {
   private static final int L;
   private final tl z;
   private long E;
   private boolean M;
   private long i;
   private long H;
   private boolean k;
   private boolean P;
   private final List<sy> I;
   private final List<sy> X;
   private final Th v;
   private static String u;
   private static final long a = odd.BN(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[44];
   private static final String[] f = new String[44];

   public A1(tl var1) {
      long var2 = a ^ 22512412179600L;
      super();
      this.I = new ArrayList<>(a<"i">(30609, 7124210094765227513L ^ var2));
      this.X = new ArrayList<>(a<"i">(30609, 7124210094765227513L ^ var2));
      this.v = new Th();
      this.z = Objects.requireNonNull(var1, null);
   }

   public long E() {
      long var1 = a ^ 22788472465752L;
      return b<"Û">(this.z, -2426165885050542101L, var1);
   }

   public long b() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/A1.a J
      // 03: ldc2_w 72714114557888
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 5822660811923239106
      // 0b: lload 1
      // 0c: invokedynamic e (JJ)Z bsm=a/A1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifeq 3c
      // 17: getfield a/A1.M Z
      // 1a: ifeq 3b
      // 1d: goto 2a
      // 20: ldc2_w 5822695388483332752
      // 23: lload 1
      // 24: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/A1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: getfield a/A1.H J
      // 2e: goto 48
      // 31: ldc2_w 5822695388483332752
      // 34: lload 1
      // 35: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/A1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: aload 0
      // 3c: getfield a/A1.z La/tl;
      // 3f: ldc2_w 5822257531558144371
      // 42: lload 1
      // 43: invokedynamic Û (Ljava/lang/Object;JJ)J bsm=a/A1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: lreturn
      // try (8 -> 13): 14 java/lang/IllegalStateException
      // try (11 -> 21): 21 java/lang/IllegalStateException
   }

   public long i() {
      long var1 = a ^ 6262579821635L;
      return b<"Û">(this.z, -3800323040181562527L, var1);
   }

   public double c() {
      long var1 = a ^ 59545455269628L;
      return b<"Û">(this.z, 2446402719270431282L, var1);
   }

   public void i() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/A1.a J
      // 003: ldc2_w 101346410598817
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 59639211898809
      // 00d: lxor
      // 00e: lstore 3
      // 00f: dup2
      // 010: ldc2_w 15901044527963
      // 013: lxor
      // 014: lstore 5
      // 016: dup2
      // 017: ldc2_w 75985191425613
      // 01a: lxor
      // 01b: lstore 7
      // 01d: pop2
      // 01e: aload 0
      // 01f: getfield a/A1.k Z
      // 022: ifeq 030
      // 025: return
      // 026: ldc2_w 2787517705339591921
      // 029: lload 1
      // 02a: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/A1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: athrow
      // 030: aload 0
      // 031: getfield a/A1.P Z
      // 034: ifeq 04a
      // 037: new java/lang/IllegalStateException
      // 03a: dup
      // 03b: aconst_null
      // 03c: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 03f: athrow
      // 040: ldc2_w 2787517705339591921
      // 043: lload 1
      // 044: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/A1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: athrow
      // 04a: aload 0
      // 04b: getfield a/A1.z La/tl;
      // 04e: bipush 0
      // 04f: anewarray 4
      // 052: ldc2_w 2787320365146506295
      // 055: lload 1
      // 056: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/A1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: lstore 9
      // 05d: lload 9
      // 05f: aload 0
      // 060: getfield a/A1.E J
      // 063: lcmp
      // 064: ifne 097
      // 067: new java/lang/IllegalStateException
      // 06a: dup
      // 06b: lload 9
      // 06d: lconst_0
      // 06e: lcmp
      // 06f: ifne 08d
      // 072: goto 07f
      // 075: ldc2_w 2787517705339591921
      // 078: lload 1
      // 079: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/A1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: athrow
      // 07f: aconst_null
      // 080: goto 091
      // 083: ldc2_w 2787517705339591921
      // 086: lload 1
      // 087: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/A1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: athrow
      // 08d: lload 9
      // 08f: pop2
      // 090: aconst_null
      // 091: pop
      // 092: aconst_null
      // 093: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 096: athrow
      // 097: aload 0
      // 098: lload 9
      // 09a: putfield a/A1.E J
      // 09d: aload 0
      // 09e: sipush 26315
      // 0a1: ldc2_w 1306493879344693654
      // 0a4: lload 1
      // 0a5: lxor
      // 0a6: invokedynamic i (IJ)I bsm=a/A1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: putfield a/A1.P Z
      // 0ae: aload 0
      // 0af: getfield a/A1.z La/tl;
      // 0b2: ldc2_w 2787110716411731730
      // 0b5: lload 1
      // 0b6: invokedynamic Û (Ljava/lang/Object;JJ)J bsm=a/A1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: lstore 11
      // 0bd: aload 0
      // 0be: aload 0
      // 0bf: getfield a/A1.M Z
      // 0c2: ifeq 0d6
      // 0c5: aload 0
      // 0c6: getfield a/A1.i J
      // 0c9: goto 0d8
      // 0cc: ldc2_w 2787517705339591921
      // 0cf: lload 1
      // 0d0: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/A1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: athrow
      // 0d6: lload 11
      // 0d8: putfield a/A1.H J
      // 0db: aload 0
      // 0dc: lload 11
      // 0de: putfield a/A1.i J
      // 0e1: aload 0
      // 0e2: sipush 26315
      // 0e5: ldc2_w 1306493879344693654
      // 0e8: lload 1
      // 0e9: lxor
      // 0ea: invokedynamic i (IJ)I bsm=a/A1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: putfield a/A1.M Z
      // 0f2: bipush 0
      // 0f3: istore 13
      // 0f5: iload 13
      // 0f7: aload 0
      // 0f8: getfield a/A1.I Ljava/util/List;
      // 0fb: invokeinterface java/util/List.size ()I 1
      // 100: if_icmpge 170
      // 103: aload 0
      // 104: getfield a/A1.I Ljava/util/List;
      // 107: iload 13
      // 109: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 10e: checkcast a/sy
      // 111: astore 14
      // 113: aload 14
      // 115: ldc2_w 2783615162349634930
      // 118: lload 1
      // 119: invokedynamic Û (Ljava/lang/Object;JJ)Z bsm=a/A1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: ifeq 16a
      // 121: aload 14
      // 123: lload 11
      // 125: ldc2_w 2787305743833099969
      // 128: lload 1
      // 129: invokedynamic Û (Ljava/lang/Object;JJJ)Z bsm=a/A1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: ifeq 16a
      // 131: goto 13e
      // 134: ldc2_w 2787517705339591921
      // 137: lload 1
      // 138: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/A1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: athrow
      // 13e: aload 14
      // 140: ldc2_w 2787007357134836139
      // 143: lload 1
      // 144: invokedynamic Û (Ljava/lang/Object;JJ)La/ka; bsm=a/A1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: aload 14
      // 14b: ldc2_w 2787048205935327637
      // 14e: lload 1
      // 14f: invokedynamic Û (Ljava/lang/Object;JJ)La/i_; bsm=a/A1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: ldc2_w 2783709244784768759
      // 157: lload 1
      // 158: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/A1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: goto 16a
      // 160: ldc2_w 2787517705339591921
      // 163: lload 1
      // 164: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/A1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: athrow
      // 16a: iinc 13 1
      // 16d: goto 0f5
      // 170: aload 0
      // 171: lload 7
      // 173: bipush 1
      // 174: anewarray 4
      // 177: dup_x2
      // 178: dup_x2
      // 179: pop
      // 17a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 17d: bipush 0
      // 17e: swap
      // 17f: aastore
      // 180: ldc2_w 2783978380990187821
      // 183: lload 1
      // 184: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/A1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: aload 0
      // 18a: getfield a/A1.v La/Th;
      // 18d: aload 0
      // 18e: getfield a/A1.v La/Th;
      // 191: bipush 0
      // 192: anewarray 4
      // 195: ldc2_w 2783523595594355204
      // 198: lload 1
      // 199: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/A1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: lload 3
      // 19f: dup2_x1
      // 1a0: pop2
      // 1a1: bipush 2
      // 1a2: anewarray 4
      // 1a5: dup_x1
      // 1a6: swap
      // 1a7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1aa: bipush 1
      // 1ab: swap
      // 1ac: aastore
      // 1ad: dup_x2
      // 1ae: dup_x2
      // 1af: pop
      // 1b0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b3: bipush 0
      // 1b4: swap
      // 1b5: aastore
      // 1b6: ldc2_w 2783237750918436930
      // 1b9: lload 1
      // 1ba: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/A1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf: aload 0
      // 1c0: lload 5
      // 1c2: bipush 1
      // 1c3: anewarray 4
      // 1c6: dup_x2
      // 1c7: dup_x2
      // 1c8: pop
      // 1c9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1cc: bipush 0
      // 1cd: swap
      // 1ce: aastore
      // 1cf: ldc2_w 2783376408294288751
      // 1d2: lload 1
      // 1d3: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/A1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d8: aload 0
      // 1d9: sipush 9983
      // 1dc: ldc2_w 3166427240504705443
      // 1df: lload 1
      // 1e0: lxor
      // 1e1: invokedynamic i (IJ)I bsm=a/A1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: putfield a/A1.P Z
      // 1e9: goto 202
      // 1ec: astore 15
      // 1ee: aload 0
      // 1ef: sipush 9983
      // 1f2: ldc2_w 3166427240504705443
      // 1f5: lload 1
      // 1f6: lxor
      // 1f7: invokedynamic i (IJ)I bsm=a/A1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fc: putfield a/A1.P Z
      // 1ff: aload 15
      // 201: athrow
      // 202: return
      // try (132 -> 154): 155 java/lang/IllegalStateException
      // try (127 -> 138): 139 java/lang/IllegalStateException
      // try (91 -> 98): 98 java/lang/IllegalStateException
      // try (51 -> 64): 64 java/lang/IllegalStateException
      // try (46 -> 57): 58 java/lang/IllegalStateException
      // try (26 -> 34): 34 java/lang/IllegalStateException
      // try (18 -> 22): 22 java/lang/IllegalStateException
      // try (85 -> 219): 227 null
      // try (227 -> 228): 227 null
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public void C() {
      long var1 = a ^ 128912710461974L;
      long var3 = var1 ^ 34289116236814L;
      long var5 = var1 ^ 104165455554175L;
      boolean var7 = b<"e">(-2515592050787759677L, var1);
      int var8;
      int var10000 = var8 = this.k;

      label87: {
         int var9;
         label93: {
            label85: {
               label94: {
                  try {
                     if (var7) {
                        break label85;
                     }

                     if (var10000 == 0) {
                        break label94;
                     }
                  } catch (IllegalStateException var16) {
                     throw b<"e">(var16, -2515144359595399354L, var1);
                  }

                  var9 = var8 ^ a<"i">(7615, 3569889336295260502L ^ var1);

                  try {
                     if (!var7) {
                        break label93;
                     }
                  } catch (IllegalStateException var15) {
                     throw b<"e">(var15, -2515144359595399354L, var1);
                  }
               }

               try {
                  var10000 = var8 ^ a<"i">(20382, 8375922038125253489L ^ var1);
               } catch (IllegalStateException var12) {
                  throw b<"e">(var12, -2515144359595399354L, var1);
               }
            }

            var9 = var10000;

            try {
               if (var7) {
                  break label87;
               }
            } catch (IllegalStateException var13) {
               throw b<"e">(var13, -2515144359595399354L, var1);
            }
         }

         label73:
         while (true) {
            switch (var9 ^ var8 ^ a<"i">(20382, 8375922038125253489L ^ var1)) {
               case 0:
                  var10000 = this.P;
                  int var10001 = this.P;
                  if (!var7) {
                     var8 = this.P;
                     if (this.P) {
                        var9 = var8 ^ a<"i">(14158, 1719996482571381670L ^ var1);

                        try {
                           if (!var7) {
                              break;
                           }
                        } catch (IllegalStateException var14) {
                           throw b<"e">(var14, -2515144359595399354L, var1);
                        }
                     }

                     try {
                        var10000 = var8;
                        var10001 = a<"i">(22558, 2672658641855300850L ^ var1);
                     } catch (IllegalStateException var11) {
                        throw b<"e">(var11, -2515144359595399354L, var1);
                     }
                  }

                  var9 = var10000 ^ var10001;
                  if (var7) {
                     throw new IllegalStateException((String)null);
                  }
                  break;
               case 1:
                  this.k = (boolean)a<"i">(26315, 1306519226756758049L ^ var1);
                  b<"e">(new Object[]{this.I, var5}, -2515851737804913134L, var1);
                  b<"e">(new Object[]{this.X, var5}, -2515851737804913134L, var1);

                  while (b<"Û">(this.v, new Object[0], -2515780580142208589L, var1) > 0) {
                     Th var17 = this.v;
                     Object[] var10004 = new Object[]{null, b<"Û">(this.v, new Object[0], -2515780580142208589L, var1)};
                     var10004[0] = var3;
                     b<"Û">(var17, var10004, -2515503458506857483L, var1);
                     if (var7) {
                        break;
                     }
                  }

                  return;
               case 2:
                  break label73;
               case 3:
                  throw new IllegalStateException((String)null);
               default:
                  throw null;
            }
         }
      }

      try {
         ;
      } catch (IllegalStateException var10) {
         throw b<"e">(var10, -2515144359595399354L, var1);
      }
   }

   public boolean P() {
      return this.k;
   }

   int O(Object[] var1) {
      return this.I.size() + this.X.size();
   }

   public void L(sy var1) {
      long var2 = a ^ 139318878158370L;

      try {
         if (b<"Û">(var1, -8561926507122222796L, var2)) {
            return;
         }
      } catch (IllegalStateException var4) {
         throw b<"e">(var4, -8562360984653302926L, var2);
      }

      try {
         b<"Û">(var1, true, -8564898198472573733L, var2);
         if (this.P) {
            this.X.add(var1);
            return;
         }
      } catch (IllegalStateException var5) {
         throw b<"e">(var5, -8562360984653302926L, var2);
      }

      this.I.add(var1);
   }

   public void z(sy var1, long var2, IG var4) {
      long var5 = a ^ 47348499510569L;
      long var7 = var5 ^ 102019094608097L;
      Th var10000 = this.v;
      Object[] var10006 = new Object[]{null, null, var7, var4};
      var10006[1] = var2;
      var10006[0] = var1;
      b<"Û">(var10000, var10006, -4457037636328176259L, var5);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Irreducible bytecode was duplicated to produce valid code
   private void y(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      int var4 = 0;
      int var5 = 0;

      while (true) {
         if (var5 < this.I.size()) {
            sy var10000 = this.I.get(var5);
            if (1L <= var2) {
               sy var6 = var10000;

               label39: {
                  label38: {
                     try {
                        var10000 = var6;
                        if (1L >= var2) {
                           break label38;
                        }

                        if (b<"Û">(var6, 5182058025928336441L, var2)) {
                           this.I.set(var4++, var6);
                           break label39;
                        }
                     } catch (IllegalStateException var9) {
                        throw b<"e">(var9, 5180403983142272442L, var2);
                     }

                     var10000 = var6;
                  }

                  b<"Û">(var10000, false, 5182307826739802643L, var2);
               }

               var5++;
               if (-7477212262265837256L <= var2) {
                  continue;
               }
            } else {
               try {
                  ;
               } catch (IllegalStateException var10) {
                  throw b<"e">(var10, 5180403983142272442L, var2);
               }
            }
         }

         while (true) {
            try {
               if (this.I.size() <= var4) {
                  return;
               }

               this.I.removeLast();
            } catch (IllegalStateException var8) {
               throw b<"e">(var8, 5180403983142272442L, var2);
            }

            try {
               ;
            } catch (IllegalStateException var7) {
               throw b<"e">(var7, 5180403983142272442L, var2);
            }
         }
      }
   }

   private void r(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      int var4 = 0;

      A1 var10000;
      while (true) {
         if (var4 < this.X.size()) {
            var10000 = this;
            if (1L >= var2) {
               break;
            }

            sy var5 = this.X.get(var4);

            label32: {
               label31: {
                  try {
                     var8 = var5;
                     if (0L > var2) {
                        break label31;
                     }

                     if (b<"Û">(var5, -4396615787459108561L, var2)) {
                        this.I.add(var5);
                        break label32;
                     }
                  } catch (IllegalStateException var6) {
                     throw b<"e">(var6, -4399393876058752852L, var2);
                  }

                  var8 = var5;
               }

               b<"Û">(var8, false, -4396345639499794683L, var2);
            }

            var4++;
            if (var2 > 0L) {
               continue;
            }
         }

         var10000 = this;
         break;
      }

      var10000.X.clear();
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static void d(Object[] var0) {
      List var1 = (List)var0[0];
      long var2 = (Long)var0[1];
      var2 = a ^ var2;
      boolean var10000 = b<"e">(-8331326161538093971L, var2);
      int var5 = 0;
      boolean var4 = var10000;

      label36:
      while (var5 < var1.size()) {
         try {
            b<"Û">((sy)var1.get(var5), -8331215958131143633L, var2);
         } catch (IllegalStateException var6) {
            throw b<"e">(var6, -8331290644231915969L, var2);
         }

         do {
            try {
               var10000 = var4;
               if (1L <= var2) {
                  b<"Û">((sy)var1.get(var5), false, -8327591976744601194L, var2);
                  if (!var4) {
                     return;
                  }

                  var5++;
                  var10000 = var4;
               }

               if (var10000) {
                  continue label36;
               }
            } catch (IllegalStateException var7) {
               throw b<"e">(var7, -8331290644231915969L, var2);
            }
         } while (1L > var2);
         break;
      }

      var1.clear();
   }

   public static void o(String var0) {
      u = var0;
   }

   public static String B() {
      return u;
   }

   static {
      long var11 = a ^ 83509488918304L;
      a();
      b<"e">("oNyhw", -6327859075454330466L, var11);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[8];
      int var3 = 0;
      String var4 = "ø\u009bæk\u001cD%U\fA[ù\u0086\u0013Ãéìã¶\u001bN«\u0083 9ä\u008c\u000b_¾Ý\u0088MØQ1Û\u000bY\u0015ÓÞ\\ITîúw";
      int var5 = "ø\u009bæk\u001cD%U\fA[ù\u0086\u0013Ãéìã¶\u001bN«\u0083 9ä\u008c\u000b_¾Ý\u0088MØQ1Û\u000bY\u0015ÓÞ\\ITîúw".length();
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
                     L = a<"i">(9350, var11 ^ 353418830792641885L);
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "\u0093Þð\u0085ÆkÖÍvï]úÈÊÀ ";
                  var5 = "\u0093Þð\u0085ÆkÖÍvï]úÈÊÀ ".length();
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

   private static IllegalStateException a(IllegalStateException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 16894;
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
         throw new RuntimeException("a/A1", var15);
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
         throw new RuntimeException("a/A1" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 55;
         case 1 -> 35;
         case 2 -> 27;
         case 3 -> 43;
         case 4 -> 8;
         case 5 -> 32;
         case 6 -> 41;
         case 7 -> 20;
         case 8 -> 38;
         case 9 -> 31;
         case 10 -> 28;
         case 11 -> 6;
         case 12 -> 57;
         case 13 -> 11;
         case 14 -> 19;
         case 15 -> 48;
         case 16 -> 7;
         case 17 -> 34;
         case 18 -> 52;
         case 19 -> 47;
         case 20 -> 29;
         case 21 -> 63;
         case 22 -> 30;
         case 23 -> 3;
         case 24 -> 24;
         case 25 -> 0;
         case 26 -> 5;
         case 27 -> 46;
         case 28 -> 1;
         case 29 -> 56;
         case 30 -> 14;
         case 31 -> 25;
         case 32 -> 26;
         case 33 -> 37;
         case 34 -> 39;
         case 35 -> 42;
         case 36 -> 15;
         case 37 -> 2;
         case 38 -> 12;
         case 39 -> 59;
         case 40 -> 17;
         case 41 -> 36;
         case 42 -> 50;
         case 43 -> 16;
         case 44 -> 44;
         case 45 -> 61;
         case 46 -> 45;
         case 47 -> 58;
         case 48 -> 40;
         case 49 -> 23;
         case 50 -> 33;
         case 51 -> 53;
         case 52 -> 62;
         case 53 -> 49;
         case 54 -> 60;
         case 55 -> 13;
         case 56 -> 4;
         case 57 -> 18;
         case 58 -> 22;
         case 59 -> 9;
         case 60 -> 51;
         case 61 -> 10;
         case 62 -> 21;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      e[0] = "\u0000\u0014&\u0005";
      e[1] = boolean.class;
      f[1] = "java/lang/Boolean";
      e[2] = void.class;
      f[2] = "java/lang/Void";
      e[3] = ",m\u0007s";
      e[4] = "4U9,";
      e[5] = "\u0006\u0016 l{J\r\u00191#\u001cJ\u0000\u00121l9u\u0018\u0016\"h\u0010^\u000f\u0012&y<I\u0002";
      e[6] = "\u0002O{Z";
      e[7] = double.class;
      f[7] = "java/lang/Double";
      e[8] = long.class;
      f[8] = "java/lang/Long";
      e[9] = "t\u0006Wr";
      e[10] = "\b]H$\u0014+}}C+\u0005d\u001csH \u0001>h";
      e[11] = "f!\\9\u0004J\u0013\u0001W6\u0015\u0005r\u000f\\=\u0011_\u0006";
      e[12] = "cR=\u000bNM\u0016r6\u0004_\u0002w|=\u000f[X\u0003";
      e[13] = int.class;
      f[13] = "java/lang/Integer";
      e[14] = "Km\u0000\u001f";
      e[15] = "@\u0019Lm";
      e[16] = "\t\u001brNN7|;yA_x\u001d5rJ[\"i";
      e[17] = "'^\u000b.W'R~\u0000!Fh3p\u000b*B2G";
      e[18] = "\u0005\u001dVo\u00014p=]`\u0010{\u00113Vk\u0014!e";
      e[19] = "v\u0001X7L\r}\u000eIx1\u0015n\t@1";
      e[20] = "\u000e4\u000b\u001e!%{\u0014\u0000\u00110j\u001a\u001a\u000b\u001a40n";
      e[21] = "\u0018\u0011V\fAV\u0013\u001eGC X\u0018\u0015C\u0019";
      e[22] = " Y*\u001e\f\u001a \u001em\u001c0\u001a\u001aI0\rT\u000b~H1\u001fOk \u001e4\u0000N\u0004$Co\u000e0";
      e[23] = "d0Gw\u0014\u0015dw\u0000u(\b^ ]dL\u0004:!\\vWddwYiV\u000b`*\u0002g(";
      e[24] = "oX=4,v7Z'(EeQQ=9!o5P<+:\u000f`_0-52hD;kE";
      e[25] = "+1\u0002\u0015T\u0003r4yn-\u0002~u\bKWU! \u0015-";
      e[26] = "6?}g\u0006c8icamw_kua\u0011bc\u007f=j\n\u001de8hc\u0013rae3mm";
      e[27] = "g\u007fJ\u001d~2gzIR\u0014\u0017]-H\u0018e('z\u0017MxN";
      e[28] = "X\u001fn\u0018\u0016.\u0000\u001dt\u0004\u007f&f\u0016n\u0015\u001b7\u0002\u0017o\u0007\u0000W\\Aj\u0018\u00018X\u001c1\u0016\u007f";
      e[29] = "\u0019II\u000e<Q@L2lEPL\rCP?\u0007\u0013X^6\u007fS\u0015QLY{\u000eN_2";
      e[30] = "\nY\r$3A\n\u001eJ&\u000fJ0I\u00177kPTH\u0016%p0\n\u001e\u0013:q_\u000eCH4\u000f";
      e[31] = "\\|.\u007f\u0013pX`q*.B`;4+Lh\u000by*`G\u0012";
      e[32] = ">Pp\u001a\u007f\u0015>UsU\u00151\u0004\u0002r\u001fd\u000f~U-Jyi";
      e[33] = "+\u001b&B@/+\\a@|7\u0011]<\u0007\u0004;n\u000f0\u0006\u0004^*\u0007aC\u0019!x\u000b`C|";
      e[34] = "\u000b!'=\")R$\\l[+X;;{4/\u0005`5\u0005";
      e[35] = "\u000b\u0017w\u0018bR\u000bP0\u001a^D1\u0006<]5H\b\u001be\u00101#\u000bPi\u0006 L\u000f\r2\b^";
      e[36] = "N\b{\u0002:*J\u0014$W\u0007%rO}V}:\u0003\u000b-\u001egH";
      e[37] = "5E[Q\u0003xl@ \u0014z}!\u000bB\u0013\u0011??@IiC|gKF\u0013\u0014#2V ";
      e[38] = "B\u0018\r\u001f&4F\u0004RJ\u001b\u0016~\u000f\u000b\u0010\u007f6\u001a\u000e\n\u0002dVC\u001f[\u0018a=\u0001\u0001\u0010\u0013\u001b";
      e[39] = "\t:_N{JP?$;\u0002K\\~U\u0010x\u001c\u0003+Hv";
      e[40] = "K*E\u0016\u001aN\u0013(_\nsWu#E\u001b\u0017W\u0011\"D\t\f7OtA\u0016\rXK)\u001a\u0018s";
      e[41] = "&Kyq^}\u007fN\u0002;',rDa\"Y\"$ZgI";
      e[42] = "l\u0017\u0000\\c65\u0012{/\u001ag}\r\u0007\u001b&s5\u0006\u001cd";
      e[43] = "\u00042dthu\u0000.;!UX8u~ 7mS7`k<\u0017";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, A1.class.getClassLoader());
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
            var12 = b(1512580988025149L, 0L);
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
            var23 = b(1512580988025149L, 0L);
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
            var23 = b(1512580988025149L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 200 && var8 != 'O' && var8 != 'E' && var8 != 208) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 219) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'e') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 200) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'O') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'E') {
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
         throw new RuntimeException("a/A1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
