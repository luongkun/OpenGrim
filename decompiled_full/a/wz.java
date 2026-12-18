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

public class wz {
   private static final long T;
   private static final long I;
   private static final long V;
   private static final long K;
   private static final CFO b;
   private static final float u = 12.0F;
   private final ZE o;
   private final Le s;
   private @Nullable sh p;
   private @Nullable sh q;
   private @Nullable sh h;
   private long A;
   private long a;
   private static final long c = odd.mn(MethodHandles.lookup().lookupClass());
   private static final long[] d;
   private static final ConcurrentMap e;
   private static final Map f = new HashMap(13);
   private static final Object[] g = new Object[38];
   private static final String[] i = new String[38];

   public wz() {
      this(new ZE());
   }

   public wz(ZE var1) {
      long var2 = c ^ 37057115381410L;
      super();
      this.A = a<"l">(2414, 7619680326681622324L ^ var2);
      this.a = a<"l">(2414, 7619680326681622324L ^ var2);
      this.o = var1;
      this.s = b<"o">(var1, 1.0F, -6272718447189236209L, var2);
   }

   public void D(@Nullable sh param1, RN param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/wz.c J
      // 003: ldc2_w 62226140632725
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 102402795458884
      // 00d: lxor
      // 00e: lstore 5
      // 010: pop2
      // 011: ldc2_w 6974875835336234024
      // 014: lload 3
      // 015: invokedynamic X (JJ)I bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: aload 0
      // 01b: getfield a/wz.o La/ZE;
      // 01e: ldc2_w 6974612409577702868
      // 021: lload 3
      // 022: invokedynamic o (Ljava/lang/Object;JJ)J bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: lstore 8
      // 029: istore 7
      // 02b: aload 0
      // 02c: getfield a/wz.a J
      // 02f: lconst_0
      // 030: lcmp
      // 031: iload 7
      // 033: ifeq 07e
      // 036: iflt 07d
      // 039: goto 046
      // 03c: ldc2_w 6972702666402378556
      // 03f: lload 3
      // 040: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: athrow
      // 046: lload 8
      // 048: aload 0
      // 049: getfield a/wz.a J
      // 04c: lsub
      // 04d: sipush 21210
      // 050: ldc2_w 8399697428846699698
      // 053: lload 3
      // 054: lxor
      // 055: invokedynamic l (IJ)J bsm=a/wz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: lcmp
      // 05b: iload 7
      // 05d: ifeq 07e
      // 060: goto 06d
      // 063: ldc2_w 6972702666402378556
      // 066: lload 3
      // 067: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: athrow
      // 06d: ifle 081
      // 070: goto 07d
      // 073: ldc2_w 6972702666402378556
      // 076: lload 3
      // 077: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: athrow
      // 07d: bipush 1
      // 07e: goto 082
      // 081: bipush 0
      // 082: istore 10
      // 084: aload 0
      // 085: iload 7
      // 087: ifeq 106
      // 08a: lload 8
      // 08c: putfield a/wz.a J
      // 08f: aload 1
      // 090: ifnull 0d8
      // 093: goto 0a0
      // 096: ldc2_w 6972702666402378556
      // 099: lload 3
      // 09a: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: athrow
      // 0a0: aload 0
      // 0a1: iload 7
      // 0a3: ifeq 106
      // 0a6: goto 0b3
      // 0a9: ldc2_w 6972702666402378556
      // 0ac: lload 3
      // 0ad: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: athrow
      // 0b3: getfield a/wz.p La/sh;
      // 0b6: ifnull 0d8
      // 0b9: goto 0c6
      // 0bc: ldc2_w 6972702666402378556
      // 0bf: lload 3
      // 0c0: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: athrow
      // 0c6: iload 10
      // 0c8: ifeq 114
      // 0cb: goto 0d8
      // 0ce: ldc2_w 6972702666402378556
      // 0d1: lload 3
      // 0d2: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: athrow
      // 0d8: aload 0
      // 0d9: aload 1
      // 0da: putfield a/wz.p La/sh;
      // 0dd: aload 0
      // 0de: aconst_null
      // 0df: putfield a/wz.q La/sh;
      // 0e2: aload 0
      // 0e3: aconst_null
      // 0e4: putfield a/wz.h La/sh;
      // 0e7: aload 0
      // 0e8: sipush 2414
      // 0eb: ldc2_w 7619690135932845827
      // 0ee: lload 3
      // 0ef: lxor
      // 0f0: invokedynamic l (IJ)J bsm=a/wz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: putfield a/wz.A J
      // 0f8: aload 0
      // 0f9: goto 106
      // 0fc: ldc2_w 6972702666402378556
      // 0ff: lload 3
      // 100: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: athrow
      // 106: getfield a/wz.s La/Le;
      // 109: fconst_1
      // 10a: ldc2_w 6974541933491831176
      // 10d: lload 3
      // 10e: invokedynamic o (Ljava/lang/Object;FJJ)V bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: return
      // 114: aload 0
      // 115: getfield a/wz.q La/sh;
      // 118: iload 7
      // 11a: ifeq 16f
      // 11d: ifnull 16e
      // 120: goto 12d
      // 123: ldc2_w 6972702666402378556
      // 126: lload 3
      // 127: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: athrow
      // 12d: aload 0
      // 12e: getfield a/wz.s La/Le;
      // 131: ldc2_w 6973884177856400616
      // 134: lload 3
      // 135: invokedynamic o (Ljava/lang/Object;JJ)Z bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: iload 7
      // 13c: ifeq 18e
      // 13f: goto 14c
      // 142: ldc2_w 6972702666402378556
      // 145: lload 3
      // 146: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: athrow
      // 14c: ifne 16e
      // 14f: goto 15c
      // 152: ldc2_w 6972702666402378556
      // 155: lload 3
      // 156: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: athrow
      // 15c: aload 0
      // 15d: aconst_null
      // 15e: putfield a/wz.q La/sh;
      // 161: goto 16e
      // 164: ldc2_w 6972702666402378556
      // 167: lload 3
      // 168: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: athrow
      // 16e: aload 1
      // 16f: aload 0
      // 170: iload 7
      // 172: ifeq 1b4
      // 175: getfield a/wz.p La/sh;
      // 178: ldc2_w 6973114174965235358
      // 17b: lload 3
      // 17c: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: goto 18e
      // 184: ldc2_w 6972702666402378556
      // 187: lload 3
      // 188: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: athrow
      // 18e: ifeq 1b2
      // 191: aload 0
      // 192: aconst_null
      // 193: putfield a/wz.h La/sh;
      // 196: aload 0
      // 197: sipush 2414
      // 19a: ldc2_w 7619690135932845827
      // 19d: lload 3
      // 19e: lxor
      // 19f: invokedynamic l (IJ)J bsm=a/wz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: putfield a/wz.A J
      // 1a7: return
      // 1a8: ldc2_w 6972702666402378556
      // 1ab: lload 3
      // 1ac: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: athrow
      // 1b2: aload 1
      // 1b3: aload 0
      // 1b4: getfield a/wz.h La/sh;
      // 1b7: ldc2_w 6973114174965235358
      // 1ba: lload 3
      // 1bb: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: iload 7
      // 1c2: ifeq 229
      // 1c5: ifne 1ed
      // 1c8: goto 1d5
      // 1cb: ldc2_w 6972702666402378556
      // 1ce: lload 3
      // 1cf: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: athrow
      // 1d5: aload 0
      // 1d6: aload 1
      // 1d7: putfield a/wz.h La/sh;
      // 1da: aload 0
      // 1db: lload 8
      // 1dd: putfield a/wz.A J
      // 1e0: goto 1ed
      // 1e3: ldc2_w 6972702666402378556
      // 1e6: lload 3
      // 1e7: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec: athrow
      // 1ed: aload 0
      // 1ee: iload 7
      // 1f0: ifeq 26b
      // 1f3: aload 2
      // 1f4: lload 8
      // 1f6: lload 5
      // 1f8: bipush 3
      // 1f9: anewarray 4
      // 1fc: dup_x2
      // 1fd: dup_x2
      // 1fe: pop
      // 1ff: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 202: bipush 2
      // 203: swap
      // 204: aastore
      // 205: dup_x2
      // 206: dup_x2
      // 207: pop
      // 208: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 20b: bipush 1
      // 20c: swap
      // 20d: aastore
      // 20e: dup_x1
      // 20f: swap
      // 210: bipush 0
      // 211: swap
      // 212: aastore
      // 213: ldc2_w 6973959659797520240
      // 216: lload 3
      // 217: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21c: goto 229
      // 21f: ldc2_w 6972702666402378556
      // 222: lload 3
      // 223: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 228: athrow
      // 229: ifeq 27b
      // 22c: aload 0
      // 22d: aload 0
      // 22e: getfield a/wz.p La/sh;
      // 231: putfield a/wz.q La/sh;
      // 234: aload 0
      // 235: aload 1
      // 236: putfield a/wz.p La/sh;
      // 239: aload 0
      // 23a: aconst_null
      // 23b: putfield a/wz.h La/sh;
      // 23e: aload 0
      // 23f: sipush 2414
      // 242: ldc2_w 7619690135932845827
      // 245: lload 3
      // 246: lxor
      // 247: invokedynamic l (IJ)J bsm=a/wz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24c: putfield a/wz.A J
      // 24f: aload 0
      // 250: getfield a/wz.s La/Le;
      // 253: fconst_0
      // 254: ldc2_w 6974541933491831176
      // 257: lload 3
      // 258: invokedynamic o (Ljava/lang/Object;FJJ)V bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25d: aload 0
      // 25e: goto 26b
      // 261: ldc2_w 6972702666402378556
      // 264: lload 3
      // 265: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26a: athrow
      // 26b: getfield a/wz.s La/Le;
      // 26e: fconst_1
      // 26f: getstatic a/wz.b La/CFO;
      // 272: ldc2_w 6973033249929449328
      // 275: lload 3
      // 276: invokedynamic o (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27b: return
      // try (20 -> 27): 28 java/lang/IndexOutOfBoundsException
      // try (26 -> 44): 45 java/lang/IndexOutOfBoundsException
      // try (32 -> 50): 51 java/lang/IndexOutOfBoundsException
      // try (59 -> 66): 67 java/lang/IndexOutOfBoundsException
      // try (62 -> 74): 75 java/lang/IndexOutOfBoundsException
      // try (71 -> 81): 82 java/lang/IndexOutOfBoundsException
      // try (79 -> 88): 89 java/lang/IndexOutOfBoundsException
      // try (86 -> 110): 111 java/lang/IndexOutOfBoundsException
      // try (121 -> 126): 127 java/lang/IndexOutOfBoundsException
      // try (125 -> 138): 139 java/lang/IndexOutOfBoundsException
      // try (131 -> 144): 145 java/lang/IndexOutOfBoundsException
      // try (143 -> 152): 153 java/lang/IndexOutOfBoundsException
      // try (158 -> 165): 166 java/lang/IndexOutOfBoundsException
      // try (170 -> 182): 182 java/lang/IndexOutOfBoundsException
      // try (188 -> 195): 196 java/lang/IndexOutOfBoundsException
      // try (194 -> 206): 207 java/lang/IndexOutOfBoundsException
      // try (211 -> 241): 242 java/lang/IndexOutOfBoundsException
      // try (246 -> 271): 272 java/lang/IndexOutOfBoundsException
   }

   public @Nullable sh p() {
      return this.p;
   }

   public int I() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/wz.c J
      // 03: ldc2_w 117696347072238
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 1203556576366218895
      // 0b: lload 1
      // 0c: invokedynamic X (JJ)I bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifne 37
      // 17: getfield a/wz.p La/sh;
      // 1a: ifnonnull 36
      // 1d: goto 2a
      // 20: ldc2_w 1206779649936474951
      // 23: lload 1
      // 24: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: bipush 0
      // 2b: ireturn
      // 2c: ldc2_w 1206779649936474951
      // 2f: lload 1
      // 30: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: getfield a/wz.q La/sh;
      // 3a: ifnonnull 4b
      // 3d: bipush 1
      // 3e: goto 4c
      // 41: ldc2_w 1206779649936474951
      // 44: lload 1
      // 45: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: bipush 2
      // 4c: ireturn
      // try (8 -> 13): 14 java/lang/IndexOutOfBoundsException
      // try (11 -> 20): 20 java/lang/IndexOutOfBoundsException
      // try (25 -> 29): 29 java/lang/IndexOutOfBoundsException
   }

   public sh Z(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/wz.c J
      // 03: ldc2_w 63267056535581
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 140482738080023
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w 4485786257154105468
      // 14: lload 2
      // 15: invokedynamic X (JJ)I bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: aload 0
      // 1b: ldc2_w 4486525720768062648
      // 1e: lload 2
      // 1f: invokedynamic o (Ljava/lang/Object;JJ)I bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: istore 7
      // 26: istore 6
      // 28: iload 1
      // 29: iload 6
      // 2b: ifne 3f
      // 2e: iflt 56
      // 31: goto 3e
      // 34: ldc2_w 4488968647166487988
      // 37: lload 2
      // 38: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: iload 1
      // 3f: iload 6
      // 41: ifne a4
      // 44: iload 7
      // 46: if_icmplt 70
      // 49: goto 56
      // 4c: ldc2_w 4488968647166487988
      // 4f: lload 2
      // 50: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: new java/lang/IndexOutOfBoundsException
      // 59: dup
      // 5a: iload 1
      // 5b: iload 7
      // 5d: bipush 1
      // 5e: isub
      // 5f: pop
      // 60: pop
      // 61: aconst_null
      // 62: invokespecial java/lang/IndexOutOfBoundsException.<init> (Ljava/lang/String;)V
      // 65: athrow
      // 66: ldc2_w 4488968647166487988
      // 69: lload 2
      // 6a: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: aload 0
      // 71: iload 6
      // 73: ifne b9
      // 76: lload 4
      // 78: iload 1
      // 79: bipush 2
      // 7a: anewarray 4
      // 7d: dup_x1
      // 7e: swap
      // 7f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 82: bipush 1
      // 83: swap
      // 84: aastore
      // 85: dup_x2
      // 86: dup_x2
      // 87: pop
      // 88: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8b: bipush 0
      // 8c: swap
      // 8d: aastore
      // 8e: ldc2_w 4485812496188718016
      // 91: lload 2
      // 92: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: goto a4
      // 9a: ldc2_w 4488968647166487988
      // 9d: lload 2
      // 9e: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: athrow
      // a4: ifeq b8
      // a7: aload 0
      // a8: getfield a/wz.q La/sh;
      // ab: goto bc
      // ae: ldc2_w 4488968647166487988
      // b1: lload 2
      // b2: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7: athrow
      // b8: aload 0
      // b9: getfield a/wz.p La/sh;
      // bc: areturn
      // try (19 -> 23): 24 java/lang/IndexOutOfBoundsException
      // try (29 -> 33): 34 java/lang/IndexOutOfBoundsException
      // try (31 -> 49): 49 java/lang/IndexOutOfBoundsException
      // try (53 -> 76): 77 java/lang/IndexOutOfBoundsException
      // try (81 -> 85): 85 java/lang/IndexOutOfBoundsException
   }

   public float U(int var1) {
      long var2 = c ^ 115619398416543L;
      long var4 = var2 ^ 52130450176405L;
      float var6 = Math.clamp(b<"o">(this.s, -8156520994046151678L, var2), 0.0F, 1.0F);

      try {
         Object[] var10004 = new Object[]{null, var1};
         var10004[0] = var4;
         if (b<"o">(this, var10004, -8159785714782598334L, var2)) {
            return 1.0F - var6;
         }
      } catch (IndexOutOfBoundsException var7) {
         throw b<"X">(var7, -8156487736795275978L, var2);
      }

      return var6;
   }

   public float T(int var1) {
      long var2 = c ^ 60562517160125L;
      return 12.0F * (1.0F - b<"o">(this, var1, 496504114059578356L, var2));
   }

   private boolean t(Object[] param1) {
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
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 2
      // 15: pop
      // 16: getstatic a/wz.c J
      // 19: lload 3
      // 1a: lxor
      // 1b: lstore 3
      // 1c: ldc2_w 75655907595875823
      // 1f: lload 3
      // 20: invokedynamic X (JJ)I bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: istore 5
      // 27: aload 0
      // 28: getfield a/wz.q La/sh;
      // 2b: ifnull 55
      // 2e: iload 2
      // 2f: iload 5
      // 31: ifeq 52
      // 34: goto 41
      // 37: ldc2_w 73025277542814459
      // 3a: lload 3
      // 3b: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: ifne 55
      // 44: goto 51
      // 47: ldc2_w 73025277542814459
      // 4a: lload 3
      // 4b: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: bipush 1
      // 52: goto 56
      // 55: bipush 0
      // 56: ireturn
      // try (22 -> 28): 29 java/lang/IndexOutOfBoundsException
      // try (25 -> 34): 35 java/lang/IndexOutOfBoundsException
   }

   private boolean O(Object[] param1) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 5
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast a/RN
      // 012: astore 2
      // 013: dup
      // 014: bipush 1
      // 015: aaload
      // 016: checkcast java/lang/Long
      // 019: invokevirtual java/lang/Long.longValue ()J
      // 01c: lstore 3
      // 01d: pop
      // 01e: getstatic a/wz.c J
      // 021: lload 5
      // 023: lxor
      // 024: lstore 5
      // 026: ldc2_w 5176865030373192500
      // 029: lload 5
      // 02b: invokedynamic X (JJ)I bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: lload 3
      // 031: aload 0
      // 032: getfield a/wz.A J
      // 035: lsub
      // 036: lstore 8
      // 038: istore 7
      // 03a: lload 8
      // 03c: iload 7
      // 03e: ifeq 079
      // 041: sipush 7665
      // 044: ldc2_w 7445368101612096644
      // 047: lload 5
      // 049: lxor
      // 04a: invokedynamic l (IJ)J bsm=a/wz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: lcmp
      // 050: iflt 06e
      // 053: goto 061
      // 056: ldc2_w 5176980056944153632
      // 059: lload 5
      // 05b: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: athrow
      // 061: bipush 1
      // 062: ireturn
      // 063: ldc2_w 5176980056944153632
      // 066: lload 5
      // 068: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: athrow
      // 06e: aload 2
      // 06f: ldc2_w 5176452542138768549
      // 072: lload 5
      // 074: invokedynamic o (Ljava/lang/Object;JJ)J bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: lstore 10
      // 07b: lload 10
      // 07d: aload 0
      // 07e: getfield a/wz.A J
      // 081: ldc2_w 5176215935391202470
      // 084: lload 5
      // 086: invokedynamic X (JJJJ)Z bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: lload 5
      // 08d: lconst_0
      // 08e: lcmp
      // 08f: iflt 0f8
      // 092: iload 7
      // 094: ifeq 0f8
      // 097: ifeq 0ed
      // 09a: goto 0a8
      // 09d: ldc2_w 5176980056944153632
      // 0a0: lload 5
      // 0a2: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: athrow
      // 0a8: lload 10
      // 0aa: lload 3
      // 0ab: sipush 15196
      // 0ae: ldc2_w 8998932325755333166
      // 0b1: lload 5
      // 0b3: lxor
      // 0b4: invokedynamic l (IJ)J bsm=a/wz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: ldc2_w 5177402720642554771
      // 0bc: lload 5
      // 0be: invokedynamic X (JJJJJ)Z bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: iload 7
      // 0c5: ifeq 0e8
      // 0c8: goto 0d6
      // 0cb: ldc2_w 5176980056944153632
      // 0ce: lload 5
      // 0d0: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: athrow
      // 0d6: ifne 0eb
      // 0d9: goto 0e7
      // 0dc: ldc2_w 5176980056944153632
      // 0df: lload 5
      // 0e1: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: athrow
      // 0e7: bipush 1
      // 0e8: goto 0ec
      // 0eb: bipush 0
      // 0ec: ireturn
      // 0ed: aload 2
      // 0ee: ldc2_w 5176375350737434610
      // 0f1: lload 5
      // 0f3: invokedynamic o (Ljava/lang/Object;JJ)Z bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: iload 7
      // 0fa: lload 5
      // 0fc: lconst_1
      // 0fd: lcmp
      // 0fe: ifle 136
      // 101: ifeq 134
      // 104: ifne 14e
      // 107: goto 115
      // 10a: ldc2_w 5176980056944153632
      // 10d: lload 5
      // 10f: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: athrow
      // 115: lload 8
      // 117: sipush 20140
      // 11a: ldc2_w 2174621642638680027
      // 11d: lload 5
      // 11f: lxor
      // 120: invokedynamic l (IJ)J bsm=a/wz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: lcmp
      // 126: goto 134
      // 129: ldc2_w 5176980056944153632
      // 12c: lload 5
      // 12e: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: athrow
      // 134: iload 7
      // 136: ifeq 14b
      // 139: iflt 14e
      // 13c: goto 14a
      // 13f: ldc2_w 5176980056944153632
      // 142: lload 5
      // 144: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/wz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: athrow
      // 14a: bipush 1
      // 14b: goto 14f
      // 14e: bipush 0
      // 14f: ireturn
      // try (32 -> 42): 43 java/lang/IndexOutOfBoundsException
      // try (35 -> 49): 49 java/lang/IndexOutOfBoundsException
      // try (58 -> 71): 72 java/lang/IndexOutOfBoundsException
      // try (70 -> 88): 89 java/lang/IndexOutOfBoundsException
      // try (76 -> 94): 95 java/lang/IndexOutOfBoundsException
      // try (107 -> 114): 115 java/lang/IndexOutOfBoundsException
      // try (113 -> 126): 127 java/lang/IndexOutOfBoundsException
      // try (131 -> 134): 135 java/lang/IndexOutOfBoundsException
   }

   static {
      long var11 = c ^ 89284328172866L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[9];
      int var3 = 0;
      String var4 = "©\u0082\u0002^Ú-\u0089PÍOÚÒNc\u008a¹Î\u0097\u0082¦ë\u000b\u0087÷@\u009c¾#\f\u0013R\u001e\u0011±Ë9»¡Síø*»\u0006H¦\u0098!ýè3A\u008b-\u0011\u0014";
      int var5 = "©\u0082\u0002^Ú-\u0089PÍOÚÒNc\u008a¹Î\u0097\u0082¦ë\u000b\u0087÷@\u009c¾#\f\u0013R\u001e\u0011±Ë9»¡Síø*»\u0006H¦\u0098!ýè3A\u008b-\u0011\u0014"
         .length();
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
                     d = var6;
                     e = new ConcurrentHashMap();
                     K = a<"l">(31816, var11 ^ 5083536480937013749L);
                     V = a<"l">(137, var11 ^ 5759539950604979506L);
                     T = a<"l">(16322, var11 ^ 461947364111463034L);
                     I = a<"l">(6979, var11 ^ 4658002333946615538L);
                     b = b<"X">(0.28, 1.0, 6565251896098224657L, var11);
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "÷0\u0081Ó¾ÅZJ¹\u008eï\"\u0015\u0095\u001f²";
                  var5 = "÷0\u0081Ó¾ÅZJ¹\u008eï\"\u0015\u0095\u001f²".length();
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

   private static IndexOutOfBoundsException a(IndexOutOfBoundsException var0) {
      return var0;
   }

   private static long a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 22179;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = e.get(var14);
      if (var10000 != null) {
         return (Long)var10000;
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
      long var5 = d[var3];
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
      Object[] var9 = (Object[])f.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            f.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/wz", var15);
      }

      long var16 = (var10[0] & 255L) << 56
         | (var10[1] & 255L) << 48
         | (var10[2] & 255L) << 40
         | (var10[3] & 255L) << 32
         | (var10[4] & 255L) << 24
         | (var10[5] & 255L) << 16
         | (var10[6] & 255L) << 8
         | var10[7] & 255L;
      Long var17 = var16;
      var10000 = e.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Long)var10000;
   }

   private static long a(int var0, long var1, long var3, int var5, long var6) {
      if (var0 == var5 && var1 == var6) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static long a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = a(var4, var5);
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
         throw new RuntimeException("a/wz" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      }

      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 18;
         case 1 -> 59;
         case 2 -> 29;
         case 3 -> 43;
         case 4 -> 0;
         case 5 -> 40;
         case 6 -> 27;
         case 7 -> 42;
         case 8 -> 33;
         case 9 -> 7;
         case 10 -> 46;
         case 11 -> 32;
         case 12 -> 38;
         case 13 -> 35;
         case 14 -> 47;
         case 15 -> 1;
         case 16 -> 53;
         case 17 -> 25;
         case 18 -> 14;
         case 19 -> 19;
         case 20 -> 6;
         case 21 -> 13;
         case 22 -> 41;
         case 23 -> 55;
         case 24 -> 49;
         case 25 -> 60;
         case 26 -> 56;
         case 27 -> 30;
         case 28 -> 8;
         case 29 -> 63;
         case 30 -> 20;
         case 31 -> 12;
         case 32 -> 50;
         case 33 -> 17;
         case 34 -> 2;
         case 35 -> 26;
         case 36 -> 44;
         case 37 -> 58;
         case 38 -> 9;
         case 39 -> 4;
         case 40 -> 51;
         case 41 -> 34;
         case 42 -> 5;
         case 43 -> 24;
         case 44 -> 39;
         case 45 -> 61;
         case 46 -> 37;
         case 47 -> 23;
         case 48 -> 48;
         case 49 -> 10;
         case 50 -> 57;
         case 51 -> 36;
         case 52 -> 62;
         case 53 -> 31;
         case 54 -> 3;
         case 55 -> 45;
         case 56 -> 21;
         case 57 -> 22;
         case 58 -> 11;
         case 59 -> 16;
         case 60 -> 52;
         case 61 -> 54;
         case 62 -> 28;
         default -> 15;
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
      g[0] = "\fl5\n";
      g[1] = int.class;
      i[1] = "java/lang/Integer";
      g[2] = float.class;
      i[2] = "java/lang/Float";
      g[3] = "\fY{5";
      g[4] = "d\u0017\u001eUo\u0000\u00117\u0015Z~Op9\u001eQz\u0015\u0004";
      g[5] = boolean.class;
      i[5] = "java/lang/Boolean";
      g[6] = "Y.x3%ZR!i|BXW*v\u001d~B|)L=~XW<K*hSC;g=e";
      g[7] = "|&\t1";
      g[8] = "\f1c>g";
      g[9] = double.class;
      i[9] = "java/lang/Double";
      g[10] = "c`65";
      g[11] = long.class;
      i[11] = "java/lang/Long";
      g[12] = ":f\u0018,";
      g[13] = "cQ.Y\u0010E\u0016q%V\u0001\nw\u007f.]\u0005P\u0003";
      g[14] = void.class;
      i[14] = "java/lang/Void";
      g[15] = "SD1}";
      g[16] = "\u0003}}";
      g[17] = "}v.\u0017";
      g[18] = "\nUFm :\u0001ZW\"A4\nQSx";
      g[19] = ";A\u001am?moTZ=R>\u0005\u0000Iv0\"h\tEnlS5YZn#><UB2Rhj@Ifh,uKZ\f";
      g[20] = "hz_?h\b0|\u00192\u0015!Uz\f2|\bo>\u00139ob";
      g[21] = "/<\r)\u0001\u001dbb\u000bU>'.;Ml\u001aHg~_7y\u001cpvZ?CXo}IU";
      g[22] = "\u0017\"\u001e)^G\u0015/]+#d-f\u001brRYN.]*#";
      g[23] = "\u0013\u007f\u0004\r\fD^!\u0002q\b~\u0012xDH\u0017\u0011[=V\u0013tEL5S\u001bN\u0001S>@q";
      g[24] = "\u0017EZ_\u0013\u001b\u0014\u0004\tP*#)G\u000eYZ\nB\u000b\u000eP\u0015c\u0017\u0015\u0001JC\b[\u0015\b\u0005*]\u0015A\u0007\u0003R^T\u0012\b:";
      g[25] = "s{aB\ts>%g>0I:9;O\b*r\u007fc>";
      g[26] = "q+~\u0000:$s&=\u0002G\rKo{[6:('=\u0003G";
      g[27] = ">'\u001a8,asy\u001cD\t[we@5-8?#\u0018DnbrrM#55nr$";
      g[28] = "\n_\bf\u0007\u0012T]\ts>\u0013:\u0001\u001eb\\\rW\b\u0012z\u0000|";
      g[29] = "C5v&cs\u001d7w3ZRs`f(3wI$y# \u001d";
      g[30] = "\t?C\u001e^LQ9\u0005\u0013#g4>F\u001fLOSe\u0011\u0003L&\u0005t\u000f\u0000QM^;\u0015\u0018#";
      g[31] = "\u00014DW\nr\u0010$\u0012B3bh{\u0011DQs\u0005r\u001d\\\r\u0002";
      g[32] = "pgz[8I(a<VEXMf\u007fZ*J*=(F*#'89V<B=.*\u001eE\u0012=,%T.Ir6=&";
      g[33] = "\u0017A\u000bK\u00175EFBV& \u0005\u0007\u0013S]M\u0010C\u001f\tC7\u0013@\u0004Q&v\u0013\n\u0013]\u001c2\f\u0001\u00007";
      g[34] = " TX\\t-tA\u0018\f\u0019I\u001e\u0015\u000bG{bs\u001c\u0007_'\u0013.L\u0018_h~'@\u0000\u0003\u0019#w_\u0000Lt*{G\\=\"|nL\b\u0007fce_b";
      g[35] = "\u0017\u00148\\0!\u0006\u0004nI\t*~Q=If8\u0019\njUfQCP8Ht;\u001bV~E\t";
      g[36] = "\u001f\u0016Yft|RH_\u001aeF\u0013B\u001d$e)EM\bd\fzAVYsc,NC\u0019\u001a";
      g[37] = "0\f6]\u001dZh\npP`|\r\r3\\\u000fYjVd@\u000f0";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, wz.class.getClassLoader());
            g[var4] = var5;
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
      Object var5 = g[var4];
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
            g[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  g[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(1324838995256723L, 0L);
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
      Object var5 = g[var4];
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
            g[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1324838995256723L, 0L);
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
                  g[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(1324838995256723L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'E' && var8 != 'x' && var8 != 'q' && var8 != 'O') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'o') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'X') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'E') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'x') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'q') {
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
         throw new RuntimeException("a/wz" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
