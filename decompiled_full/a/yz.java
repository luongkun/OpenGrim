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
import java.util.Arrays;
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
import org.jspecify.annotations.Nullable;

public class yz {
   private static final int g;
   private static final int J;
   private final E6 d;
   private final @Nullable lp[] U;
   private final List<CFp> r;
   private final List<aO> O;
   private final rD v;
   private int o;
   private long G;
   private @Nullable CEP q;
   private @Nullable lp x;
   private static final long a = odd.nS(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final long f;
   private static final Object[] h = new Object[56];
   private static final String[] i = new String[56];

   public yz(E6 var1) {
      long var2 = a ^ 135956615872577L;
      long var4 = var2 ^ 4955116215876L;
      super();
      this.U = new lp[a<"g">(14751, 2992121539473782154L ^ var2)];
      this.r = new ArrayList<>();
      this.O = new ArrayList<>();
      this.v = new rD(var4);
      this.d = Objects.requireNonNull(var1, null);
   }

   public rD a(CEP param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/yz.a J
      // 003: ldc2_w 105947558753376
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 104344223050836
      // 00d: lxor
      // 00e: dup2
      // 00f: bipush 48
      // 011: lushr
      // 012: l2i
      // 013: istore 4
      // 015: dup2
      // 016: bipush 16
      // 018: lshl
      // 019: bipush 48
      // 01b: lushr
      // 01c: l2i
      // 01d: istore 5
      // 01f: dup2
      // 020: bipush 32
      // 022: lshl
      // 023: bipush 32
      // 025: lushr
      // 026: l2i
      // 027: istore 6
      // 029: pop2
      // 02a: dup2
      // 02b: ldc2_w 83523184489749
      // 02e: lxor
      // 02f: lstore 7
      // 031: dup2
      // 032: ldc2_w 72089907949741
      // 035: lxor
      // 036: lstore 9
      // 038: dup2
      // 039: ldc2_w 11846025852849
      // 03c: lxor
      // 03d: lstore 11
      // 03f: dup2
      // 040: ldc2_w 38311784129992
      // 043: lxor
      // 044: lstore 13
      // 046: dup2
      // 047: ldc2_w 2914368798055
      // 04a: lxor
      // 04b: lstore 15
      // 04d: dup2
      // 04e: ldc2_w 34620533959269
      // 051: lxor
      // 052: lstore 17
      // 054: dup2
      // 055: ldc2_w 65773319060735
      // 058: lxor
      // 059: lstore 19
      // 05b: dup2
      // 05c: ldc2_w 87202305721901
      // 05f: lxor
      // 060: lstore 21
      // 062: pop2
      // 063: ldc2_w -9061744344791313057
      // 066: lload 2
      // 067: invokedynamic µ (JJ)[La/AY; bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: astore 23
      // 06e: aload 1
      // 06f: aload 23
      // 071: ifnull 0f6
      // 074: aload 0
      // 075: getfield a/yz.q La/CEP;
      // 078: if_acmpne 0f5
      // 07b: goto 088
      // 07e: ldc2_w -9062766341798224763
      // 081: lload 2
      // 082: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: athrow
      // 088: aload 0
      // 089: aload 23
      // 08b: ifnull 0bc
      // 08e: goto 09b
      // 091: ldc2_w -9062766341798224763
      // 094: lload 2
      // 095: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: athrow
      // 09b: getfield a/yz.x La/lp;
      // 09e: ifnull 0f5
      // 0a1: goto 0ae
      // 0a4: ldc2_w -9062766341798224763
      // 0a7: lload 2
      // 0a8: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: athrow
      // 0ae: aload 0
      // 0af: goto 0bc
      // 0b2: ldc2_w -9062766341798224763
      // 0b5: lload 2
      // 0b6: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: athrow
      // 0bc: getfield a/yz.x La/lp;
      // 0bf: ldc2_w -9062701906872867611
      // 0c2: lload 2
      // 0c3: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: aload 23
      // 0ca: ifnull 113
      // 0cd: ifeq 0f5
      // 0d0: goto 0dd
      // 0d3: ldc2_w -9062766341798224763
      // 0d6: lload 2
      // 0d7: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: athrow
      // 0dd: aload 0
      // 0de: getfield a/yz.x La/lp;
      // 0e1: ldc2_w -9063376431353613630
      // 0e4: lload 2
      // 0e5: invokedynamic L (Ljava/lang/Object;JJ)La/rD; bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: areturn
      // 0eb: ldc2_w -9062766341798224763
      // 0ee: lload 2
      // 0ef: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: athrow
      // 0f5: aload 1
      // 0f6: lload 21
      // 0f8: bipush 2
      // 0f9: anewarray 4
      // 0fc: dup_x2
      // 0fd: dup_x2
      // 0fe: pop
      // 0ff: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 102: bipush 1
      // 103: swap
      // 104: aastore
      // 105: dup_x1
      // 106: swap
      // 107: bipush 0
      // 108: swap
      // 109: aastore
      // 10a: ldc2_w -9062860579801202346
      // 10d: lload 2
      // 10e: invokedynamic µ (Ljava/lang/Object;JJ)I bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: istore 24
      // 115: aload 0
      // 116: lload 7
      // 118: aload 1
      // 119: iload 24
      // 11b: bipush 3
      // 11c: anewarray 4
      // 11f: dup_x1
      // 120: swap
      // 121: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 124: bipush 2
      // 125: swap
      // 126: aastore
      // 127: dup_x1
      // 128: swap
      // 129: bipush 1
      // 12a: swap
      // 12b: aastore
      // 12c: dup_x2
      // 12d: dup_x2
      // 12e: pop
      // 12f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 132: bipush 0
      // 133: swap
      // 134: aastore
      // 135: ldc2_w -9061537864126771954
      // 138: lload 2
      // 139: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)La/lp; bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: astore 25
      // 140: aload 25
      // 142: aload 23
      // 144: ifnull 1a7
      // 147: ifnull 1a5
      // 14a: goto 157
      // 14d: ldc2_w -9062766341798224763
      // 150: lload 2
      // 151: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: athrow
      // 157: aload 25
      // 159: aload 23
      // 15b: ifnull 1a7
      // 15e: goto 16b
      // 161: ldc2_w -9062766341798224763
      // 164: lload 2
      // 165: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: athrow
      // 16b: ldc2_w -9062701906872867611
      // 16e: lload 2
      // 16f: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: ifeq 1a5
      // 177: goto 184
      // 17a: ldc2_w -9062766341798224763
      // 17d: lload 2
      // 17e: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: athrow
      // 184: aload 0
      // 185: aload 1
      // 186: putfield a/yz.q La/CEP;
      // 189: aload 0
      // 18a: aload 25
      // 18c: putfield a/yz.x La/lp;
      // 18f: aload 25
      // 191: ldc2_w -9063376431353613630
      // 194: lload 2
      // 195: invokedynamic L (Ljava/lang/Object;JJ)La/rD; bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: areturn
      // 19b: ldc2_w -9062766341798224763
      // 19e: lload 2
      // 19f: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: athrow
      // 1a5: aload 25
      // 1a7: ifnonnull 1ea
      // 1aa: aload 0
      // 1ab: aload 23
      // 1ad: ifnull 202
      // 1b0: goto 1bd
      // 1b3: ldc2_w -9062766341798224763
      // 1b6: lload 2
      // 1b7: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: athrow
      // 1bd: lload 15
      // 1bf: bipush 1
      // 1c0: anewarray 4
      // 1c3: dup_x2
      // 1c4: dup_x2
      // 1c5: pop
      // 1c6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1c9: bipush 0
      // 1ca: swap
      // 1cb: aastore
      // 1cc: ldc2_w -9063206033429634578
      // 1cf: lload 2
      // 1d0: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d5: aload 0
      // 1d6: getfield a/yz.G J
      // 1d9: lcmp
      // 1da: ifeq 201
      // 1dd: goto 1ea
      // 1e0: ldc2_w -9062766341798224763
      // 1e3: lload 2
      // 1e4: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: athrow
      // 1ea: aload 0
      // 1eb: ldc2_w -9062555266988893397
      // 1ee: lload 2
      // 1ef: invokedynamic L (Ljava/lang/Object;JJ)V bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: goto 201
      // 1f7: ldc2_w -9062766341798224763
      // 1fa: lload 2
      // 1fb: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 200: athrow
      // 201: aload 0
      // 202: iload 4
      // 204: i2s
      // 205: aload 1
      // 206: iload 5
      // 208: i2c
      // 209: iload 6
      // 20b: bipush 4
      // 20c: anewarray 4
      // 20f: dup_x1
      // 210: swap
      // 211: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 214: bipush 3
      // 215: swap
      // 216: aastore
      // 217: dup_x1
      // 218: swap
      // 219: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 21c: bipush 2
      // 21d: swap
      // 21e: aastore
      // 21f: dup_x1
      // 220: swap
      // 221: bipush 1
      // 222: swap
      // 223: aastore
      // 224: dup_x1
      // 225: swap
      // 226: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 229: bipush 0
      // 22a: swap
      // 22b: aastore
      // 22c: ldc2_w -9061366303026047975
      // 22f: lload 2
      // 230: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)La/a1; bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 235: astore 26
      // 237: aload 23
      // 239: ifnull 27d
      // 23c: aload 26
      // 23e: ifnonnull 282
      // 241: goto 24e
      // 244: ldc2_w -9062766341798224763
      // 247: lload 2
      // 248: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24d: athrow
      // 24e: aload 0
      // 24f: getfield a/yz.v La/rD;
      // 252: lload 9
      // 254: aload 1
      // 255: bipush 2
      // 256: anewarray 4
      // 259: dup_x1
      // 25a: swap
      // 25b: bipush 1
      // 25c: swap
      // 25d: aastore
      // 25e: dup_x2
      // 25f: dup_x2
      // 260: pop
      // 261: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 264: bipush 0
      // 265: swap
      // 266: aastore
      // 267: ldc2_w -9063430363304898654
      // 26a: lload 2
      // 26b: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 270: goto 27d
      // 273: ldc2_w -9062766341798224763
      // 276: lload 2
      // 277: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27c: athrow
      // 27d: aload 0
      // 27e: getfield a/yz.v La/rD;
      // 281: areturn
      // 282: new a/rD
      // 285: dup
      // 286: lload 17
      // 288: invokespecial a/rD.<init> (J)V
      // 28b: astore 27
      // 28d: aload 23
      // 28f: ifnull 2ef
      // 292: aload 27
      // 294: lload 13
      // 296: aload 1
      // 297: aload 26
      // 299: bipush 3
      // 29a: anewarray 4
      // 29d: dup_x1
      // 29e: swap
      // 29f: bipush 2
      // 2a0: swap
      // 2a1: aastore
      // 2a2: dup_x1
      // 2a3: swap
      // 2a4: bipush 1
      // 2a5: swap
      // 2a6: aastore
      // 2a7: dup_x2
      // 2a8: dup_x2
      // 2a9: pop
      // 2aa: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2ad: bipush 0
      // 2ae: swap
      // 2af: aastore
      // 2b0: ldc2_w -9063293697659845140
      // 2b3: lload 2
      // 2b4: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b9: aload 0
      // 2ba: getfield a/yz.o I
      // 2bd: sipush 17419
      // 2c0: ldc2_w 5053061449054207038
      // 2c3: lload 2
      // 2c4: lxor
      // 2c5: invokedynamic g (IJ)I bsm=a/yz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ca: if_icmpne 300
      // 2cd: goto 2da
      // 2d0: ldc2_w -9062766341798224763
      // 2d3: lload 2
      // 2d4: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d9: athrow
      // 2da: aload 0
      // 2db: getfield a/yz.U [La/lp;
      // 2de: aconst_null
      // 2df: invokestatic java/util/Arrays.fill ([Ljava/lang/Object;Ljava/lang/Object;)V
      // 2e2: goto 2ef
      // 2e5: ldc2_w -9062766341798224763
      // 2e8: lload 2
      // 2e9: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ee: athrow
      // 2ef: aload 0
      // 2f0: sipush 3276
      // 2f3: ldc2_w 3195420538039923964
      // 2f6: lload 2
      // 2f7: lxor
      // 2f8: invokedynamic g (IJ)I bsm=a/yz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fd: putfield a/yz.o I
      // 300: new a/lp
      // 303: dup
      // 304: new a/CEV
      // 307: dup
      // 308: aload 1
      // 309: lload 11
      // 30b: iload 24
      // 30d: invokespecial a/CEV.<init> (La/CEP;JI)V
      // 310: aload 27
      // 312: aload 26
      // 314: aload 26
      // 316: ldc2_w -9063029339055360319
      // 319: lload 2
      // 31a: invokedynamic µ (Ljava/lang/Object;JJ)J bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31f: invokespecial a/lp.<init> (La/CEV;La/rD;La/a1;J)V
      // 322: astore 28
      // 324: aload 0
      // 325: getfield a/yz.U [La/lp;
      // 328: aload 0
      // 329: lload 19
      // 32b: iload 24
      // 32d: bipush 2
      // 32e: anewarray 4
      // 331: dup_x1
      // 332: swap
      // 333: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 336: bipush 1
      // 337: swap
      // 338: aastore
      // 339: dup_x2
      // 33a: dup_x2
      // 33b: pop
      // 33c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 33f: bipush 0
      // 340: swap
      // 341: aastore
      // 342: ldc2_w -9062864789511371629
      // 345: lload 2
      // 346: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34b: aload 28
      // 34d: aastore
      // 34e: aload 0
      // 34f: dup
      // 350: getfield a/yz.o I
      // 353: bipush 1
      // 354: iadd
      // 355: putfield a/yz.o I
      // 358: aload 0
      // 359: aload 1
      // 35a: putfield a/yz.q La/CEP;
      // 35d: aload 0
      // 35e: aload 28
      // 360: putfield a/yz.x La/lp;
      // 363: aload 27
      // 365: areturn
      // try (65 -> 71): 72 a/Pl
      // try (68 -> 79): 80 a/Pl
      // try (76 -> 86): 87 a/Pl
      // try (84 -> 92): 93 a/Pl
      // try (97 -> 104): 105 a/Pl
      // try (103 -> 115): 115 a/Pl
      // try (167 -> 171): 172 a/Pl
      // try (170 -> 179): 180 a/Pl
      // try (176 -> 188): 189 a/Pl
      // try (184 -> 204): 204 a/Pl
      // try (209 -> 213): 214 a/Pl
      // try (210 -> 235): 236 a/Pl
      // try (218 -> 244): 245 a/Pl
      // try (285 -> 289): 290 a/Pl
      // try (287 -> 315): 316 a/Pl
      // try (328 -> 364): 365 a/Pl
      // try (330 -> 373): 374 a/Pl
   }

   public void p() {
      long var1 = a ^ 120013774256983L;
      Arrays.fill(this.U, null);
      this.o = a<"g">(3276, 3195417673485794251L ^ var1);
      this.q = null;
      this.x = null;
      this.r.clear();
      this.O.clear();
      this.G = f;
   }

   private @Nullable lp J(Object[] param1) {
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
      // 0c: bipush 2
      // 0d: aaload
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 2
      // 15: dup
      // 16: bipush 1
      // 17: aaload
      // 18: checkcast a/CEP
      // 1b: astore 5
      // 1d: pop
      // 1e: getstatic a/yz.a J
      // 21: lload 3
      // 22: lxor
      // 23: lstore 3
      // 24: lload 3
      // 25: dup2
      // 26: ldc2_w 51117353980171
      // 29: lxor
      // 2a: lstore 6
      // 2c: pop2
      // 2d: ldc2_w 4717827690332804632
      // 30: lload 3
      // 31: invokedynamic µ (JJ)[La/AY; bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: iload 2
      // 37: sipush 10316
      // 3a: ldc2_w 1289471408414036797
      // 3d: lload 3
      // 3e: lxor
      // 3f: invokedynamic g (IJ)I bsm=a/yz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: iand
      // 45: istore 10
      // 47: astore 8
      // 49: aload 0
      // 4a: getfield a/yz.U [La/lp;
      // 4d: iload 10
      // 4f: aaload
      // 50: dup
      // 51: astore 9
      // 53: ifnull c4
      // 56: aload 9
      // 58: ldc2_w 4719434518853461232
      // 5b: lload 3
      // 5c: invokedynamic L (Ljava/lang/Object;JJ)La/CEV; bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: lload 6
      // 63: aload 5
      // 65: iload 2
      // 66: bipush 3
      // 67: anewarray 4
      // 6a: dup_x1
      // 6b: swap
      // 6c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 6f: bipush 2
      // 70: swap
      // 71: aastore
      // 72: dup_x1
      // 73: swap
      // 74: bipush 1
      // 75: swap
      // 76: aastore
      // 77: dup_x2
      // 78: dup_x2
      // 79: pop
      // 7a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7d: bipush 0
      // 7e: swap
      // 7f: aastore
      // 80: ldc2_w 4718792410229968592
      // 83: lload 3
      // 84: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: aload 8
      // 8b: ifnull bd
      // 8e: ifeq ab
      // 91: goto 9e
      // 94: ldc2_w 4719128958963474370
      // 97: lload 3
      // 98: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d: athrow
      // 9e: aload 9
      // a0: areturn
      // a1: ldc2_w 4719128958963474370
      // a4: lload 3
      // a5: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: athrow
      // ab: iload 10
      // ad: bipush 1
      // ae: iadd
      // af: sipush 10316
      // b2: ldc2_w 1289471408414036797
      // b5: lload 3
      // b6: lxor
      // b7: invokedynamic g (IJ)I bsm=a/yz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc: iand
      // bd: istore 10
      // bf: aload 8
      // c1: ifnonnull 49
      // c4: lload 3
      // c5: ldc2_w 3524869939706773074
      // c8: lcmp
      // c9: ifgt 56
      // cc: aconst_null
      // cd: areturn
      // try (48 -> 81): 82 a/Pl
      // try (80 -> 88): 88 a/Pl
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private int C(Object[] var1) {
      int var4 = (Integer)var1[1];
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      AY[] var10000 = b<"µ">(-3993734726645620750L, var2);
      int var6 = var4 & a<"g">(10316, 1289559245693786839L ^ var2);
      AY[] var5 = var10000;

      label28:
      while (true) {
         if (this.U[var6] != null) {
            var8 = var6;
            if (0L <= var2) {
               if (var5 == null) {
                  break;
               }

               var8 = var6 + 1 & a<"g">(10316, 1289559245693786839L ^ var2);
            }

            var6 = var8;
            if (var5 != null) {
               continue;
            }
         }

         while (0L > var2) {
            if (var5 != null) {
               continue label28;
            }
         }

         var8 = var6;
         break;
      }

      return var8;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private long Y(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      AY[] var10000 = b<"µ">(651718034794126954L, var2);
      long var5 = 0L;
      int var7 = 0;
      AY[] var4 = var10000;

      label28:
      while (true) {
         if (var7 < this.O.size()) {
            var9 = var5;
            if (var2 > -7074958987882557353L) {
               if (var4 == null) {
                  break;
               }

               var9 = var5 + b<"L">(this.O.get(var7), 651451310203806840L, var2);
            }

            var5 = var9;
            var7++;
            if (var4 != null) {
               continue;
            }
         }

         while (var2 <= 1L) {
            var7++;
            if (var4 != null) {
               continue label28;
            }
         }

         var9 = var5;
         break;
      }

      return var9;
   }

   private @Nullable a1 B(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast a/CEP
      // 011: astore 5
      // 013: dup
      // 014: bipush 0
      // 015: aaload
      // 016: checkcast java/lang/Integer
      // 019: invokevirtual java/lang/Integer.intValue ()I
      // 01c: istore 4
      // 01e: dup
      // 01f: bipush 2
      // 020: aaload
      // 021: checkcast java/lang/Integer
      // 024: invokevirtual java/lang/Integer.intValue ()I
      // 027: istore 3
      // 028: pop
      // 029: iload 4
      // 02b: i2l
      // 02c: bipush 48
      // 02e: lshl
      // 02f: iload 3
      // 030: i2l
      // 031: bipush 48
      // 033: lshl
      // 034: bipush 16
      // 036: lushr
      // 037: lor
      // 038: iload 2
      // 039: i2l
      // 03a: bipush 32
      // 03c: lshl
      // 03d: bipush 32
      // 03f: lushr
      // 040: lor
      // 041: getstatic a/yz.a J
      // 044: lxor
      // 045: lstore 6
      // 047: lload 6
      // 049: dup2
      // 04a: ldc2_w 85464442833765
      // 04d: lxor
      // 04e: lstore 8
      // 050: pop2
      // 051: ldc2_w -2866538579395522727
      // 054: lload 6
      // 056: invokedynamic µ (JJ)[La/AY; bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: aload 5
      // 05d: ldc2_w -2864885028526982998
      // 060: lload 6
      // 062: invokedynamic L (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: astore 11
      // 069: new java/util/ArrayList
      // 06c: dup
      // 06d: aload 11
      // 06f: invokeinterface java/util/List.size ()I 1
      // 074: invokespecial java/util/ArrayList.<init> (I)V
      // 077: astore 12
      // 079: astore 10
      // 07b: bipush 0
      // 07c: istore 13
      // 07e: bipush 0
      // 07f: istore 14
      // 081: iload 14
      // 083: aload 11
      // 085: invokeinterface java/util/List.size ()I 1
      // 08a: if_icmpge 12b
      // 08d: aload 0
      // 08e: aload 11
      // 090: iload 14
      // 092: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 097: checkcast a/Cj
      // 09a: ldc2_w -2866119985432593055
      // 09d: lload 6
      // 09f: invokedynamic L (Ljava/lang/Object;JJ)La/CFp; bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: lload 8
      // 0a6: dup2_x1
      // 0a7: pop2
      // 0a8: bipush 2
      // 0a9: anewarray 4
      // 0ac: dup_x1
      // 0ad: swap
      // 0ae: bipush 1
      // 0af: swap
      // 0b0: aastore
      // 0b1: dup_x2
      // 0b2: dup_x2
      // 0b3: pop
      // 0b4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b7: bipush 0
      // 0b8: swap
      // 0b9: aastore
      // 0ba: ldc2_w -2865120325642593524
      // 0bd: lload 6
      // 0bf: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)La/aO; bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: astore 15
      // 0c6: aload 10
      // 0c8: iload 4
      // 0ca: iflt 128
      // 0cd: ifnull 126
      // 0d0: aload 15
      // 0d2: ifnonnull 0f0
      // 0d5: goto 0e3
      // 0d8: ldc2_w -2865235109275875709
      // 0db: lload 6
      // 0dd: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: athrow
      // 0e3: aconst_null
      // 0e4: areturn
      // 0e5: ldc2_w -2865235109275875709
      // 0e8: lload 6
      // 0ea: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: athrow
      // 0f0: aload 12
      // 0f2: new a/eS
      // 0f5: dup
      // 0f6: iload 13
      // 0f8: aload 15
      // 0fa: invokespecial a/eS.<init> (ILa/aO;)V
      // 0fd: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 102: pop
      // 103: iload 13
      // 105: aload 11
      // 107: iload 14
      // 109: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 10e: checkcast a/Cj
      // 111: ldc2_w -2866411873793477247
      // 114: lload 6
      // 116: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/CharSequence; bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: invokeinterface java/lang/CharSequence.length ()I 1
      // 120: iadd
      // 121: istore 13
      // 123: iinc 14 1
      // 126: aload 10
      // 128: ifnonnull 081
      // 12b: new a/a1
      // 12e: dup
      // 12f: aload 12
      // 131: aload 5
      // 133: ldc2_w -2866035705455627639
      // 136: lload 6
      // 138: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: d2f
      // 13e: ldc2_w -2864640599918267983
      // 141: lload 6
      // 143: invokedynamic ö (JJ)La/fQ; bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: invokespecial a/a1.<init> (Ljava/util/List;FLa/fQ;)V
      // 14b: areturn
      // try (104 -> 110): 111 a/Pl
      // try (108 -> 117): 117 a/Pl
   }

   private @Nullable aO V(Object[] param1) {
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
      // 0e: checkcast a/CFp
      // 11: astore 2
      // 12: pop
      // 13: getstatic a/yz.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: ldc2_w 7282079648296989294
      // 1c: lload 3
      // 1d: invokedynamic µ (JJ)[La/AY; bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: aload 0
      // 23: getfield a/yz.r Ljava/util/List;
      // 26: aload 2
      // 27: invokeinterface java/util/List.indexOf (Ljava/lang/Object;)I 2
      // 2c: istore 6
      // 2e: astore 5
      // 30: iload 6
      // 32: iflt 4e
      // 35: aload 0
      // 36: getfield a/yz.O Ljava/util/List;
      // 39: iload 6
      // 3b: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 40: checkcast a/aO
      // 43: areturn
      // 44: ldc2_w 7281059850331159476
      // 47: lload 3
      // 48: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: aload 0
      // 4f: getfield a/yz.d La/E6;
      // 52: aload 2
      // 53: ldc2_w 7282188210954422366
      // 56: lload 3
      // 57: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)La/L4; bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: astore 7
      // 5e: aload 7
      // 60: aload 5
      // 62: ifnull 83
      // 65: ifnonnull 81
      // 68: goto 75
      // 6b: ldc2_w 7281059850331159476
      // 6e: lload 3
      // 6f: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: athrow
      // 75: aconst_null
      // 76: areturn
      // 77: ldc2_w 7281059850331159476
      // 7a: lload 3
      // 7b: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: athrow
      // 81: aload 7
      // 83: ldc2_w 7280156064793727336
      // 86: lload 3
      // 87: invokedynamic µ (Ljava/lang/Object;JJ)La/aO; bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: astore 8
      // 8e: aload 0
      // 8f: getfield a/yz.r Ljava/util/List;
      // 92: aload 2
      // 93: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 98: pop
      // 99: aload 0
      // 9a: getfield a/yz.O Ljava/util/List;
      // 9d: aload 8
      // 9f: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // a4: pop
      // a5: aload 0
      // a6: dup
      // a7: getfield a/yz.G J
      // aa: aload 8
      // ac: ldc2_w 7281776622642940028
      // af: lload 3
      // b0: invokedynamic L (Ljava/lang/Object;JJ)J bsm=a/yz.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5: ladd
      // b6: putfield a/yz.G J
      // b9: aload 8
      // bb: areturn
      // try (26 -> 34): 34 a/Pl
      // try (45 -> 49): 50 a/Pl
      // try (48 -> 56): 56 a/Pl
   }

   static {
      a();
      long var5 = a ^ 81682936582936L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var13 = new long[6];
      int var10 = 0;
      String var11 = "!o¶ÔW\u0098Wç¿\u0016\u007f¹ÛX%<oUy\u008aþ\u001dZj\u0097\u001eõ¿\u0083f*®";
      int var12 = "!o¶ÔW\u0098Wç¿\u0016\u007f¹ÛX%<oUy\u008aþ\u001dZj\u0097\u001eõ¿\u0083f*®".length();
      byte var9 = 0;

      label33:
      while (true) {
         int var10001 = var9;
         var9 += 8;
         byte[] var14 = var11.substring(var10001, var9).getBytes("ISO-8859-1");
         long[] var19 = var13;
         var10001 = var10++;
         long var24 = (var14[0] & 255L) << 56
            | (var14[1] & 255L) << 48
            | (var14[2] & 255L) << 40
            | (var14[3] & 255L) << 32
            | (var14[4] & 255L) << 24
            | (var14[5] & 255L) << 16
            | (var14[6] & 255L) << 8
            | var14[7] & 255L;
         byte var28 = -1;

         while (true) {
            long var15 = var24;
            byte[] var17 = var7.doFinal(
               new byte[]{
                  (byte)(var15 >>> 56),
                  (byte)(var15 >>> 48),
                  (byte)(var15 >>> 40),
                  (byte)(var15 >>> 32),
                  (byte)(var15 >>> 24),
                  (byte)(var15 >>> 16),
                  (byte)(var15 >>> 8),
                  (byte)var15
               }
            );
            long var31 = (var17[0] & 255L) << 56
               | (var17[1] & 255L) << 48
               | (var17[2] & 255L) << 40
               | (var17[3] & 255L) << 32
               | (var17[4] & 255L) << 24
               | (var17[5] & 255L) << 16
               | (var17[6] & 255L) << 8
               | var17[7] & 255L;
            switch (var28) {
               case 0:
                  var19[var10001] = var31;
                  if (var9 >= var12) {
                     b = var13;
                     c = new ConcurrentHashMap();
                     J = a<"g">(15611, var5 ^ 9116280157256459186L);
                     g = a<"g">(22124, var5 ^ 5010529756214380835L);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 7697140701341177735L;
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
                     long var27 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     byte var23 = -1;
                     f = var27;
                     return;
                  }
                  break;
               default:
                  var19[var10001] = var31;
                  if (var9 < var12) {
                     continue label33;
                  }

                  var11 = "Àé6}ì+Æ®\u0003¬ý©XN\u0012\u0084";
                  var12 = "Àé6}ì+Æ®\u0003¬ý©XN\u0012\u0084".length();
                  var9 = 0;
            }

            byte var22 = var9;
            var9 += 8;
            var14 = var11.substring(var22, var9).getBytes("ISO-8859-1");
            var19 = var13;
            var10001 = var10++;
            var24 = (var14[0] & 255L) << 56
               | (var14[1] & 255L) << 48
               | (var14[2] & 255L) << 40
               | (var14[3] & 255L) << 32
               | (var14[4] & 255L) << 24
               | (var14[5] & 255L) << 16
               | (var14[6] & 255L) << 8
               | var14[7] & 255L;
            var28 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31239;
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
      Object[] var9 = (Object[])e.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/yz", var15);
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
         throw new RuntimeException("a/yz" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 49;
         case 1 -> 14;
         case 2 -> 0;
         case 3 -> 31;
         case 4 -> 6;
         case 5 -> 7;
         case 6 -> 51;
         case 7 -> 44;
         case 8 -> 21;
         case 9 -> 33;
         case 10 -> 5;
         case 11 -> 34;
         case 12 -> 37;
         case 13 -> 26;
         case 14 -> 18;
         case 15 -> 23;
         case 16 -> 53;
         case 17 -> 4;
         case 18 -> 39;
         case 19 -> 45;
         case 20 -> 48;
         case 21 -> 63;
         case 22 -> 13;
         case 23 -> 8;
         case 24 -> 29;
         case 25 -> 12;
         case 26 -> 1;
         case 27 -> 61;
         case 28 -> 54;
         case 29 -> 58;
         case 30 -> 27;
         case 31 -> 28;
         case 32 -> 52;
         case 33 -> 62;
         case 34 -> 20;
         case 35 -> 38;
         case 36 -> 30;
         case 37 -> 10;
         case 38 -> 19;
         case 39 -> 40;
         case 40 -> 24;
         case 41 -> 2;
         case 42 -> 56;
         case 43 -> 9;
         case 44 -> 11;
         case 45 -> 15;
         case 46 -> 43;
         case 47 -> 57;
         case 48 -> 35;
         case 49 -> 32;
         case 50 -> 3;
         case 51 -> 41;
         case 52 -> 36;
         case 53 -> 47;
         case 54 -> 16;
         case 55 -> 60;
         case 56 -> 22;
         case 57 -> 25;
         case 58 -> 42;
         case 59 -> 59;
         case 60 -> 17;
         case 61 -> 55;
         case 62 -> 50;
         default -> 46;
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
      h[0] = "Aqvs";
      h[1] = "CJ\bC9g#";
      h[2] = "]aW3";
      h[3] = "\t5Ld\u001e&|\u0015Gk\u000fi\u001d\u001bL`\u000b3i";
      h[4] = int.class;
      i[4] = "java/lang/Integer";
      h[5] = "l/\rXL";
      h[6] = "GIu\u0010M_2i~\u001f\\\u0010Sgu\u0014XJ'";
      h[7] = "J[N\u0012";
      h[8] = "\u0002{\u0004\u0001";
      h[9] = boolean.class;
      i[9] = "java/lang/Boolean";
      h[10] = void.class;
      i[10] = "java/lang/Void";
      h[11] = "\u001f\u000bF\u0017";
      h[12] = "K\u001b &\u007f{>;+)n4_5 \"jn+";
      h[13] = "!\u0004}ej3T$vj{|5*}a\u007f&A";
      h[14] = "&\"B\u0018^1S\u0002I\u0017O~2\fB\u001cK$F";
      h[15] = long.class;
      i[15] = "java/lang/Long";
      h[16] = "\u0013w5J";
      h[17] = ";U7s?\bNu<|.G/{7w*\u001d[";
      h[18] = "Wsqe\u001b`\"Szj\n/C]qa\u000eu7";
      h[19] = "^`t:";
      h[20] = "-5%|";
      h[21] = "\u0015EpE";
      h[22] = "\u001aWp`]";
      h[23] = "Z\"!\u001b7Y/\u0002*\u0014&\u0016N\f!\u001f\"L:";
      h[24] = "%e{S\t+PEp\\\u0018d1K{W\u001c>E";
      h[25] = "S\u0019A\u0015N";
      h[26] = "V|5[\nmHt/\u0014hqOi";
      h[27] = "/\u000f\u0018u";
      h[28] = "\u0001\u0001,K";
      h[29] = "7R/-Hv<]>b%r<A\n)\u0017o8]:)";
      h[30] = double.class;
      i[30] = "java/lang/Double";
      h[31] = "ld}\u0013%-gkl\\D#l`h\u0006";
      h[32] = "x?[\u0011\u001efy1D\u000f{DA=H\u001f\u0018r,fC\u0016\u0017\u000fz4BJ\t`=8Q\u000e{";
      h[33] = "\fp\u0010j7WWr\u0007zWr7j\u0007r4HZ1\f{;5\fc\r'%ZKo\u001ecW";
      h[34] = "5sa1xn4}~/\u001dn\f,\"*%d4vc8g\u00071(gn~?kiu,\u001d";
      h[35] = "]wx*I)\\.)!5\u0004`. |K4Z`-<LO";
      h[36] = "\u001ad\u0015N\fr\u001bj\nPiE#f\u0006@\nfN=\rI\u0005\u001bOi^\u0014\u0005 Nz\u0002Yi";
      h[37] = "\u0015FiqGp\u0014Hvo\"a,\u001bxoY\u007fGDvsF\u0019";
      h[38] = "i\u0018b)~v2\u001au9\u001eMR\u0002u1}i?Y~8r\u0014l\u000b'&e.\"\u0006g!\u001e";
      h[39] = "<\u0010HdgU?\u0012\u0001|\r\u000f3tQ|h\u0006$\fHa0\u0004\\";
      h[40] = "=\u0003\n)C^m\u001aWu~$\u0002\u001b\u0002!\u001d\u001eo@\t(\u0012c=\u0010\u00123\u0018\bb\u001e\u000e,~";
      h[41] = "^DM\u00100=_\u001d\u001c\u001bL\u000b]#C\u0005-:^\u001e\u0013\u001cpfc";
      h[42] = "PV0}c\u0010\u0000Om!^`oN8u=P\u0002\u00153|2-PE(g8F\u000fK4x^";
      h[43] = "q)\u007fH\u0012o,4qX-\u001e\u0010:\u007fQF` gb_V";
      h[44] = "8eg5E\\9kx+ d\u0001gt;CHl<\u007f2L5h~}-EJzzo5 ";
      h[45] = "I6\u0002)M\u001fH%^d!e%4Z$@TWhLs]$I6\u0002)M\u001fH%^d!";
      h[46] = "\u0018\f&\u007f\u0014\u0004\u0019Uwth2%\u0001(`\u0012\u001eXUuw\u0013bL\u0012wm\r\u001d^\u0016euh";
      h[47] = "\u007f.<9F\u0002~wm2:\u0003\u000bI6.D\u0015\"+m,S\u0005B";
      h[48] = "b\u0007\u0013ReauL\u0004+S^|DP\u0012a v\u0004S+";
      h[49] = "T}Wi\u00077Y3Y/<lr\u0003P\u007f]g]fJj\u0002o6";
      h[50] = ")2w-B\r<8gb:~D,m8B\u00029}o0\u0007=)+:3JOu=m.:";
      h[51] = "e\u0001\u0002\\\u0001kd\u000f\u001dBd@\\\u0003\u0011R\u0007\u007f1X\u001a[\b\u0002a\u0004IV\u0018d`]\u0018]d";
      h[52] = "K\u000f\u000bQ>LJ\u001cW\u001cR\u001c'\tC\f-\u0012X\u001bG\u001e5w";
      h[53] = "k\u0006R\u0019&\u0019fH\\_\u001dbMxX\u0006wP6\u0005\t\u0004\u007f\u0015\t";
      h[54] = "x(\u0002g\u0003\fy&\u001dyf/A*\u0011i\u0005\u0018,q\u001a`\ne+u\nz\u001a\u0018\u007f(\u001d{f";
      h[55] = "\u0002?|Z|1\u0001=5B\u0016\\\u001a[`Oni\u001dduGonb";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, yz.class.getClassLoader());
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
            var12 = b(2200477469349861L, 0L);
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
            var23 = b(2200477469349861L, 0L);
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
            var23 = b(2200477469349861L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 243 && var8 != 'W' && var8 != 246 && var8 != 202) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'L') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 181) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 243) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'W') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 246) {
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
         throw new RuntimeException("a/yz" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
