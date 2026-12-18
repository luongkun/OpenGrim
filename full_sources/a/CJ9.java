package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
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

public class CJ9 {
   static final int A;
   private static final int w;
   private final HX<Object> v;
   private final @Nullable yZ[] N;
   private final @Nullable FR[] C;
   private int i;
   private final gf T;
   private final b d;
   private final l3 B;
   private final CNw Y;
   private final by h;
   private final by W;
   private final CNw R;
   private final Pq<pa> G;
   private final Runnable O;
   private @Nullable pa L;
   private ByteBuffer k;
   private int D;
   private n_ f;
   private int X;
   private @Nullable Gi U;
   private long b;
   private @Nullable yZ o;
   private int l;
   private static final long a = odd.mq(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap e;
   private static final Map g = new HashMap(13);
   private static final long[] j;
   private static final ConcurrentMap m;
   private static final Map n;
   private static final Object[] p = new Object[7];
   private static final String[] q = new String[7];

   public CJ9() {
      long var1 = a ^ 103825719581342L;
      long var10001 = var1 ^ 34624039957227L;
      int var3 = (int)((var1 ^ 34624039957227L) >>> 48);
      int var4 = (int)((var1 ^ 34624039957227L) << 16 >>> 32);
      int var5 = (int)(var10001 << 48 >>> 48);
      this(w(new Object[0]), (char)var3, var4, var5);
   }

   CJ9(int var1, char var2, int var3, int var4) {
      long var5 = ((long)var2 << 48 | (long)var3 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ a;
      long var7 = var5 ^ 16609005683281L;
      long var9 = var5 ^ 35904082031378L;
      super();
      this.T = new gf();
      this.d = new b();
      this.B = new l3();
      this.Y = new CNw(od.L);
      this.h = new by();
      this.W = new by();
      this.R = new CNw(od.L);
      this.O = this::i;
      this.k = ByteBuffer.allocate(w).order(ByteOrder.nativeOrder());
      this.f = n_.T;
      this.X = b<"f">(5712, 7636440682620847520L ^ var5);
      this.v = new HX<>(var1);
      this.N = new yZ[var1];
      this.C = new FR[var1];
      this.G = new Pq<>(() -> {
         var7 = a ^ var7;
         int var3x = (int)((var7 ^ 2359964918120L) >>> 32);
         long var4x = (var7 ^ 2359964918120L) << 32 >>> 32;
         return new pa(var1, var3x, var4x);
      });
   }

   static int w(Object[] var0) {
      return ia.N().K().F().size();
   }

   void T(Object[] param1) {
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
      // 004: checkcast a/iC
      // 007: astore 4
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast a/l3
      // 00f: astore 6
      // 011: dup
      // 012: bipush 5
      // 013: aaload
      // 014: checkcast java/lang/Double
      // 017: invokevirtual java/lang/Double.doubleValue ()D
      // 01a: dstore 8
      // 01c: dup
      // 01d: bipush 6
      // 01f: aaload
      // 020: checkcast a/tQ
      // 023: astore 10
      // 025: dup
      // 026: bipush 4
      // 027: aaload
      // 028: checkcast java/lang/Boolean
      // 02b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 02e: istore 7
      // 030: dup
      // 031: bipush 3
      // 032: aaload
      // 033: checkcast java/lang/Long
      // 036: invokevirtual java/lang/Long.longValue ()J
      // 039: lstore 2
      // 03a: dup
      // 03b: bipush 2
      // 03c: aaload
      // 03d: checkcast a/CNw
      // 040: astore 5
      // 042: pop
      // 043: getstatic a/CJ9.a J
      // 046: lload 2
      // 047: lxor
      // 048: lstore 2
      // 049: lload 2
      // 04a: dup2
      // 04b: ldc2_w 29494731769439
      // 04e: lxor
      // 04f: lstore 11
      // 051: dup2
      // 052: ldc2_w 6709177872764
      // 055: lxor
      // 056: lstore 13
      // 058: dup2
      // 059: ldc2_w 14423953046503
      // 05c: lxor
      // 05d: lstore 15
      // 05f: dup2
      // 060: ldc2_w 92175438189828
      // 063: lxor
      // 064: lstore 17
      // 066: pop2
      // 067: ldc2_w -8381601317520122518
      // 06a: lload 2
      // 06b: invokedynamic u (JJ)[Ljava/lang/String; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: aload 5
      // 072: invokestatic a/w8.q (La/CNw;)La/w8;
      // 075: astore 20
      // 077: astore 19
      // 079: getstatic a/CJ9.E Z
      // 07c: ifne 0c5
      // 07f: aload 20
      // 081: aload 19
      // 083: ifnonnull 0c7
      // 086: goto 093
      // 089: ldc2_w -8381657389318332823
      // 08c: lload 2
      // 08d: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: athrow
      // 093: getstatic a/w8.K La/w8;
      // 096: if_acmpne 0c5
      // 099: goto 0a6
      // 09c: ldc2_w -8381657389318332823
      // 09f: lload 2
      // 0a0: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: athrow
      // 0a6: new java/lang/AssertionError
      // 0a9: dup
      // 0aa: sipush 580
      // 0ad: ldc2_w 5782665254010900478
      // 0b0: lload 2
      // 0b1: lxor
      // 0b2: invokedynamic h (IJ)Ljava/lang/String; bsm=a/CJ9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 0ba: athrow
      // 0bb: ldc2_w -8381657389318332823
      // 0be: lload 2
      // 0bf: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: athrow
      // 0c5: aload 20
      // 0c7: getstatic a/w8.r La/w8;
      // 0ca: if_acmpne 1c6
      // 0cd: aload 5
      // 0cf: bipush 0
      // 0d0: invokevirtual a/CNw.R (I)D
      // 0d3: dstore 21
      // 0d5: lconst_1
      // 0d6: lload 2
      // 0d7: lcmp
      // 0d8: ifge 0e0
      // 0db: aload 19
      // 0dd: ifnonnull 189
      // 0e0: dload 21
      // 0e2: dconst_0
      // 0e3: dcmpl
      // 0e4: ifle 1c1
      // 0e7: goto 0f4
      // 0ea: ldc2_w -8381657389318332823
      // 0ed: lload 2
      // 0ee: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: athrow
      // 0f4: aload 0
      // 0f5: getfield a/CJ9.d La/b;
      // 0f8: aload 6
      // 0fa: lload 17
      // 0fc: aload 4
      // 0fe: getstatic a/r5.N La/r5;
      // 101: bipush 4
      // 102: anewarray 4
      // 105: dup_x1
      // 106: swap
      // 107: bipush 3
      // 108: swap
      // 109: aastore
      // 10a: dup_x1
      // 10b: swap
      // 10c: bipush 2
      // 10d: swap
      // 10e: aastore
      // 10f: dup_x2
      // 110: dup_x2
      // 111: pop
      // 112: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 115: bipush 1
      // 116: swap
      // 117: aastore
      // 118: dup_x1
      // 119: swap
      // 11a: bipush 0
      // 11b: swap
      // 11c: aastore
      // 11d: invokevirtual a/b.c ([Ljava/lang/Object;)La/b;
      // 120: aload 5
      // 122: bipush 0
      // 123: invokevirtual a/CNw.T (I)D
      // 126: aload 5
      // 128: bipush 0
      // 129: invokevirtual a/CNw.K (I)D
      // 12c: aload 5
      // 12e: bipush 0
      // 12f: invokevirtual a/CNw.m (I)D
      // 132: dload 21
      // 134: bipush 4
      // 135: anewarray 4
      // 138: dup_x2
      // 139: dup_x2
      // 13a: pop
      // 13b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 13e: bipush 3
      // 13f: swap
      // 140: aastore
      // 141: dup_x2
      // 142: dup_x2
      // 143: pop
      // 144: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 147: bipush 2
      // 148: swap
      // 149: aastore
      // 14a: dup_x2
      // 14b: dup_x2
      // 14c: pop
      // 14d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 150: bipush 1
      // 151: swap
      // 152: aastore
      // 153: dup_x2
      // 154: dup_x2
      // 155: pop
      // 156: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 159: bipush 0
      // 15a: swap
      // 15b: aastore
      // 15c: invokevirtual a/b.G ([Ljava/lang/Object;)La/b;
      // 15f: iload 7
      // 161: dload 8
      // 163: bipush 2
      // 164: anewarray 4
      // 167: dup_x2
      // 168: dup_x2
      // 169: pop
      // 16a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 16d: bipush 1
      // 16e: swap
      // 16f: aastore
      // 170: dup_x1
      // 171: swap
      // 172: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 175: bipush 0
      // 176: swap
      // 177: aastore
      // 178: invokevirtual a/b.y ([Ljava/lang/Object;)La/b;
      // 17b: pop
      // 17c: goto 189
      // 17f: ldc2_w -8381657389318332823
      // 182: lload 2
      // 183: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: athrow
      // 189: aload 0
      // 18a: lload 15
      // 18c: aload 10
      // 18e: lload 11
      // 190: aload 5
      // 192: bipush 2
      // 193: anewarray 4
      // 196: dup_x1
      // 197: swap
      // 198: bipush 1
      // 199: swap
      // 19a: aastore
      // 19b: dup_x2
      // 19c: dup_x2
      // 19d: pop
      // 19e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1a1: bipush 0
      // 1a2: swap
      // 1a3: aastore
      // 1a4: invokestatic a/CJ9.a ([Ljava/lang/Object;)La/n_;
      // 1a7: bipush 3
      // 1a8: anewarray 4
      // 1ab: dup_x1
      // 1ac: swap
      // 1ad: bipush 2
      // 1ae: swap
      // 1af: aastore
      // 1b0: dup_x1
      // 1b1: swap
      // 1b2: bipush 1
      // 1b3: swap
      // 1b4: aastore
      // 1b5: dup_x2
      // 1b6: dup_x2
      // 1b7: pop
      // 1b8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1bb: bipush 0
      // 1bc: swap
      // 1bd: aastore
      // 1be: invokevirtual a/CJ9.a ([Ljava/lang/Object;)V
      // 1c1: aload 19
      // 1c3: ifnull 333
      // 1c6: aload 5
      // 1c8: lload 2
      // 1c9: lconst_1
      // 1ca: lcmp
      // 1cb: ifle 2a8
      // 1ce: aload 19
      // 1d0: ifnonnull 2a8
      // 1d3: goto 1e0
      // 1d6: ldc2_w -8381657389318332823
      // 1d9: lload 2
      // 1da: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: athrow
      // 1e0: invokevirtual a/CNw.I ()D
      // 1e3: dconst_0
      // 1e4: dcmpl
      // 1e5: ifle 333
      // 1e8: goto 1f5
      // 1eb: ldc2_w -8381657389318332823
      // 1ee: lload 2
      // 1ef: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: athrow
      // 1f5: aload 0
      // 1f6: getfield a/CJ9.d La/b;
      // 1f9: aload 6
      // 1fb: lload 17
      // 1fd: aload 4
      // 1ff: aload 20
      // 201: lload 13
      // 203: bipush 2
      // 204: anewarray 4
      // 207: dup_x2
      // 208: dup_x2
      // 209: pop
      // 20a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 20d: bipush 1
      // 20e: swap
      // 20f: aastore
      // 210: dup_x1
      // 211: swap
      // 212: bipush 0
      // 213: swap
      // 214: aastore
      // 215: invokestatic a/r5.o ([Ljava/lang/Object;)La/r5;
      // 218: bipush 4
      // 219: anewarray 4
      // 21c: dup_x1
      // 21d: swap
      // 21e: bipush 3
      // 21f: swap
      // 220: aastore
      // 221: dup_x1
      // 222: swap
      // 223: bipush 2
      // 224: swap
      // 225: aastore
      // 226: dup_x2
      // 227: dup_x2
      // 228: pop
      // 229: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 22c: bipush 1
      // 22d: swap
      // 22e: aastore
      // 22f: dup_x1
      // 230: swap
      // 231: bipush 0
      // 232: swap
      // 233: aastore
      // 234: invokevirtual a/b.c ([Ljava/lang/Object;)La/b;
      // 237: aload 19
      // 239: ifnonnull 2fa
      // 23c: goto 249
      // 23f: ldc2_w -8381657389318332823
      // 242: lload 2
      // 243: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 248: athrow
      // 249: dconst_1
      // 24a: dconst_1
      // 24b: dconst_1
      // 24c: aload 5
      // 24e: invokevirtual a/CNw.I ()D
      // 251: bipush 4
      // 252: anewarray 4
      // 255: dup_x2
      // 256: dup_x2
      // 257: pop
      // 258: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 25b: bipush 3
      // 25c: swap
      // 25d: aastore
      // 25e: dup_x2
      // 25f: dup_x2
      // 260: pop
      // 261: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 264: bipush 2
      // 265: swap
      // 266: aastore
      // 267: dup_x2
      // 268: dup_x2
      // 269: pop
      // 26a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 26d: bipush 1
      // 26e: swap
      // 26f: aastore
      // 270: dup_x2
      // 271: dup_x2
      // 272: pop
      // 273: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 276: bipush 0
      // 277: swap
      // 278: aastore
      // 279: invokevirtual a/b.G ([Ljava/lang/Object;)La/b;
      // 27c: iload 7
      // 27e: dload 8
      // 280: bipush 2
      // 281: anewarray 4
      // 284: dup_x2
      // 285: dup_x2
      // 286: pop
      // 287: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 28a: bipush 1
      // 28b: swap
      // 28c: aastore
      // 28d: dup_x1
      // 28e: swap
      // 28f: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 292: bipush 0
      // 293: swap
      // 294: aastore
      // 295: invokevirtual a/b.y ([Ljava/lang/Object;)La/b;
      // 298: pop
      // 299: aload 5
      // 29b: goto 2a8
      // 29e: ldc2_w -8381657389318332823
      // 2a1: lload 2
      // 2a2: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a7: athrow
      // 2a8: invokevirtual a/CNw.N ()I
      // 2ab: ifle 2db
      // 2ae: aload 0
      // 2af: ldc2_w -7340684968273456537
      // 2b2: lload 2
      // 2b3: lcmp
      // 2b4: ifge 2fc
      // 2b7: getfield a/CJ9.d La/b;
      // 2ba: aload 5
      // 2bc: bipush 1
      // 2bd: anewarray 4
      // 2c0: dup_x1
      // 2c1: swap
      // 2c2: bipush 0
      // 2c3: swap
      // 2c4: aastore
      // 2c5: invokevirtual a/b.V ([Ljava/lang/Object;)La/b;
      // 2c8: pop
      // 2c9: aload 19
      // 2cb: ifnull 2fb
      // 2ce: goto 2db
      // 2d1: ldc2_w -8381657389318332823
      // 2d4: lload 2
      // 2d5: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2da: athrow
      // 2db: aload 0
      // 2dc: getfield a/CJ9.d La/b;
      // 2df: aload 5
      // 2e1: bipush 1
      // 2e2: anewarray 4
      // 2e5: dup_x1
      // 2e6: swap
      // 2e7: bipush 0
      // 2e8: swap
      // 2e9: aastore
      // 2ea: invokevirtual a/b.q ([Ljava/lang/Object;)La/b;
      // 2ed: goto 2fa
      // 2f0: ldc2_w -8381657389318332823
      // 2f3: lload 2
      // 2f4: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f9: athrow
      // 2fa: pop
      // 2fb: aload 0
      // 2fc: lload 15
      // 2fe: aload 10
      // 300: lload 11
      // 302: aload 5
      // 304: bipush 2
      // 305: anewarray 4
      // 308: dup_x1
      // 309: swap
      // 30a: bipush 1
      // 30b: swap
      // 30c: aastore
      // 30d: dup_x2
      // 30e: dup_x2
      // 30f: pop
      // 310: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 313: bipush 0
      // 314: swap
      // 315: aastore
      // 316: invokestatic a/CJ9.a ([Ljava/lang/Object;)La/n_;
      // 319: bipush 3
      // 31a: anewarray 4
      // 31d: dup_x1
      // 31e: swap
      // 31f: bipush 2
      // 320: swap
      // 321: aastore
      // 322: dup_x1
      // 323: swap
      // 324: bipush 1
      // 325: swap
      // 326: aastore
      // 327: dup_x2
      // 328: dup_x2
      // 329: pop
      // 32a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 32d: bipush 0
      // 32e: swap
      // 32f: aastore
      // 330: invokevirtual a/CJ9.a ([Ljava/lang/Object;)V
      // 333: return
      // try (69 -> 74): 75 java/lang/IllegalStateException
      // try (71 -> 81): 82 java/lang/IllegalStateException
      // try (79 -> 95): 95 java/lang/IllegalStateException
      // try (110 -> 116): 117 java/lang/IllegalStateException
      // try (112 -> 212): 213 java/lang/IllegalStateException
      // try (257 -> 266): 267 java/lang/IllegalStateException
      // try (259 -> 275): 276 java/lang/IllegalStateException
      // try (271 -> 329): 330 java/lang/IllegalStateException
      // try (280 -> 390): 391 java/lang/IllegalStateException
      // try (395 -> 415): 416 java/lang/IllegalStateException
      // try (397 -> 431): 432 java/lang/IllegalStateException
   }

   void N(Object[] var1) {
      long var7 = (Long)var1[4];
      iC var3 = (iC)var1[1];
      CNw var9 = (CNw)var1[2];
      O4 var5 = (O4)var1[5];
      tQ var2 = (tQ)var1[6];
      l3 var6 = (l3)var1[0];
      yZ var4 = (yZ)var1[3];
      var7 = a ^ var7;
      long var10 = var7 ^ 102314800115385L;
      long var12 = var7 ^ 82201727898369L;
      long var14 = var7 ^ 22024694169058L;
      r5 var10004 = r5.N;
      b var10000 = this.d.c(new Object[]{var6, var14, var3, var10004});
      double var10001 = var9.T(0);
      double var10002 = var9.K(0);
      Object[] var10006 = new Object[]{null, null, null, var9.R(0)};
      var10006[2] = var9.m(0);
      var10006[1] = var10002;
      var10006[0] = var10001;
      var10000 = var10000.G(var10006);
      float var18 = var5.h();
      float var10003 = var5.f();
      Object[] var10007 = new Object[]{null, null, null, null, var5.r()};
      var10007[3] = var5.L();
      var10007[2] = var10003;
      var10007[1] = var18;
      var10007[0] = var4;
      var10000.l(var10007);
      this.a(new Object[]{var12, var2, a(new Object[]{var10, var9})});
   }

   public void h(Gi param1, BU param2, yZ param3, float param4, k_ param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CJ9.a J
      // 003: ldc2_w 71008937740146
      // 006: lxor
      // 007: lstore 6
      // 009: lload 6
      // 00b: dup2
      // 00c: ldc2_w 48892347089818
      // 00f: lxor
      // 010: lstore 8
      // 012: dup2
      // 013: ldc2_w 13573849913525
      // 016: lxor
      // 017: lstore 10
      // 019: dup2
      // 01a: ldc2_w 124495583660133
      // 01d: lxor
      // 01e: lstore 12
      // 020: dup2
      // 021: ldc2_w 6681943196499
      // 024: lxor
      // 025: lstore 14
      // 027: dup2
      // 028: ldc2_w 52714043254406
      // 02b: lxor
      // 02c: lstore 16
      // 02e: pop2
      // 02f: ldc2_w 4047872013448441576
      // 032: lload 6
      // 034: invokedynamic u (JJ)[Ljava/lang/String; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: aload 1
      // 03a: bipush 0
      // 03b: anewarray 4
      // 03e: invokevirtual a/Gi.H ([Ljava/lang/Object;)La/CNw;
      // 041: astore 19
      // 043: astore 18
      // 045: aload 0
      // 046: aload 18
      // 048: ifnonnull 0b0
      // 04b: getfield a/CJ9.B La/l3;
      // 04e: lload 8
      // 050: aload 2
      // 051: bipush 2
      // 052: anewarray 4
      // 055: dup_x1
      // 056: swap
      // 057: bipush 1
      // 058: swap
      // 059: aastore
      // 05a: dup_x2
      // 05b: dup_x2
      // 05c: pop
      // 05d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 060: bipush 0
      // 061: swap
      // 062: aastore
      // 063: invokevirtual a/l3.Z ([Ljava/lang/Object;)La/l3;
      // 066: pop
      // 067: aload 0
      // 068: lload 10
      // 06a: aload 1
      // 06b: aload 3
      // 06c: fload 4
      // 06e: bipush 4
      // 06f: anewarray 4
      // 072: dup_x1
      // 073: swap
      // 074: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 077: bipush 3
      // 078: swap
      // 079: aastore
      // 07a: dup_x1
      // 07b: swap
      // 07c: bipush 2
      // 07d: swap
      // 07e: aastore
      // 07f: dup_x1
      // 080: swap
      // 081: bipush 1
      // 082: swap
      // 083: aastore
      // 084: dup_x2
      // 085: dup_x2
      // 086: pop
      // 087: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08a: bipush 0
      // 08b: swap
      // 08c: aastore
      // 08d: invokevirtual a/CJ9.v ([Ljava/lang/Object;)Z
      // 090: ifeq 167
      // 093: goto 0a1
      // 096: ldc2_w 4047648815999987179
      // 099: lload 6
      // 09b: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: athrow
      // 0a1: aload 0
      // 0a2: goto 0b0
      // 0a5: ldc2_w 4047648815999987179
      // 0a8: lload 6
      // 0aa: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: athrow
      // 0b0: aload 18
      // 0b2: ifnonnull 154
      // 0b5: getfield a/CJ9.d La/b;
      // 0b8: aload 0
      // 0b9: getfield a/CJ9.B La/l3;
      // 0bc: aload 5
      // 0be: invokevirtual a/k_.YC ()F
      // 0c1: aload 5
      // 0c3: invokevirtual a/k_.Yl ()F
      // 0c6: aload 5
      // 0c8: invokevirtual a/k_.YN ()F
      // 0cb: aload 5
      // 0cd: invokevirtual a/k_.Yy ()F
      // 0d0: bipush 5
      // 0d1: anewarray 4
      // 0d4: dup_x1
      // 0d5: swap
      // 0d6: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0d9: bipush 4
      // 0da: swap
      // 0db: aastore
      // 0dc: dup_x1
      // 0dd: swap
      // 0de: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0e1: bipush 3
      // 0e2: swap
      // 0e3: aastore
      // 0e4: dup_x1
      // 0e5: swap
      // 0e6: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0e9: bipush 2
      // 0ea: swap
      // 0eb: aastore
      // 0ec: dup_x1
      // 0ed: swap
      // 0ee: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0f1: bipush 1
      // 0f2: swap
      // 0f3: aastore
      // 0f4: dup_x1
      // 0f5: swap
      // 0f6: bipush 0
      // 0f7: swap
      // 0f8: aastore
      // 0f9: invokevirtual a/b.v ([Ljava/lang/Object;)La/b;
      // 0fc: pop
      // 0fd: aload 19
      // 0ff: ifnull 153
      // 102: goto 110
      // 105: ldc2_w 4047648815999987179
      // 108: lload 6
      // 10a: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: athrow
      // 110: aload 0
      // 111: getfield a/CJ9.d La/b;
      // 114: aload 19
      // 116: aload 1
      // 117: bipush 0
      // 118: anewarray 4
      // 11b: invokevirtual a/Gi.u ([Ljava/lang/Object;)D
      // 11e: aload 1
      // 11f: bipush 0
      // 120: anewarray 4
      // 123: invokevirtual a/Gi.V ([Ljava/lang/Object;)D
      // 126: bipush 3
      // 127: anewarray 4
      // 12a: dup_x2
      // 12b: dup_x2
      // 12c: pop
      // 12d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 130: bipush 2
      // 131: swap
      // 132: aastore
      // 133: dup_x2
      // 134: dup_x2
      // 135: pop
      // 136: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 139: bipush 1
      // 13a: swap
      // 13b: aastore
      // 13c: dup_x1
      // 13d: swap
      // 13e: bipush 0
      // 13f: swap
      // 140: aastore
      // 141: invokevirtual a/b.n ([Ljava/lang/Object;)La/b;
      // 144: pop
      // 145: goto 153
      // 148: ldc2_w 4047648815999987179
      // 14b: lload 6
      // 14d: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: athrow
      // 153: aload 0
      // 154: lload 14
      // 156: bipush 1
      // 157: anewarray 4
      // 15a: dup_x2
      // 15b: dup_x2
      // 15c: pop
      // 15d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 160: bipush 0
      // 161: swap
      // 162: aastore
      // 163: invokevirtual a/CJ9.h ([Ljava/lang/Object;)V
      // 166: return
      // 167: aload 19
      // 169: ifnonnull 201
      // 16c: aload 0
      // 16d: getfield a/CJ9.d La/b;
      // 170: aload 0
      // 171: getfield a/CJ9.B La/l3;
      // 174: aload 1
      // 175: bipush 0
      // 176: anewarray 4
      // 179: invokevirtual a/Gi.d ([Ljava/lang/Object;)La/iC;
      // 17c: lload 16
      // 17e: dup2_x1
      // 17f: pop2
      // 180: getstatic a/r5.k La/r5;
      // 183: bipush 4
      // 184: anewarray 4
      // 187: dup_x1
      // 188: swap
      // 189: bipush 3
      // 18a: swap
      // 18b: aastore
      // 18c: dup_x1
      // 18d: swap
      // 18e: bipush 2
      // 18f: swap
      // 190: aastore
      // 191: dup_x2
      // 192: dup_x2
      // 193: pop
      // 194: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 197: bipush 1
      // 198: swap
      // 199: aastore
      // 19a: dup_x1
      // 19b: swap
      // 19c: bipush 0
      // 19d: swap
      // 19e: aastore
      // 19f: invokevirtual a/b.c ([Ljava/lang/Object;)La/b;
      // 1a2: aload 1
      // 1a3: bipush 0
      // 1a4: anewarray 4
      // 1a7: invokevirtual a/Gi.D ([Ljava/lang/Object;)D
      // 1aa: aload 1
      // 1ab: bipush 0
      // 1ac: anewarray 4
      // 1af: invokevirtual a/Gi.U ([Ljava/lang/Object;)D
      // 1b2: aload 1
      // 1b3: bipush 0
      // 1b4: anewarray 4
      // 1b7: invokevirtual a/Gi.C ([Ljava/lang/Object;)D
      // 1ba: aload 1
      // 1bb: bipush 0
      // 1bc: anewarray 4
      // 1bf: invokevirtual a/Gi.L ([Ljava/lang/Object;)D
      // 1c2: bipush 4
      // 1c3: anewarray 4
      // 1c6: dup_x2
      // 1c7: dup_x2
      // 1c8: pop
      // 1c9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1cc: bipush 3
      // 1cd: swap
      // 1ce: aastore
      // 1cf: dup_x2
      // 1d0: dup_x2
      // 1d1: pop
      // 1d2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1d5: bipush 2
      // 1d6: swap
      // 1d7: aastore
      // 1d8: dup_x2
      // 1d9: dup_x2
      // 1da: pop
      // 1db: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1de: bipush 1
      // 1df: swap
      // 1e0: aastore
      // 1e1: dup_x2
      // 1e2: dup_x2
      // 1e3: pop
      // 1e4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1e7: bipush 0
      // 1e8: swap
      // 1e9: aastore
      // 1ea: invokevirtual a/b.G ([Ljava/lang/Object;)La/b;
      // 1ed: pop
      // 1ee: aload 18
      // 1f0: ifnull 2a9
      // 1f3: goto 201
      // 1f6: ldc2_w 4047648815999987179
      // 1f9: lload 6
      // 1fb: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 200: athrow
      // 201: aload 0
      // 202: getfield a/CJ9.d La/b;
      // 205: aload 0
      // 206: getfield a/CJ9.B La/l3;
      // 209: aload 1
      // 20a: bipush 0
      // 20b: anewarray 4
      // 20e: invokevirtual a/Gi.d ([Ljava/lang/Object;)La/iC;
      // 211: lload 16
      // 213: dup2_x1
      // 214: pop2
      // 215: getstatic a/r5.Z La/r5;
      // 218: bipush 4
      // 219: anewarray 4
      // 21c: dup_x1
      // 21d: swap
      // 21e: bipush 3
      // 21f: swap
      // 220: aastore
      // 221: dup_x1
      // 222: swap
      // 223: bipush 2
      // 224: swap
      // 225: aastore
      // 226: dup_x2
      // 227: dup_x2
      // 228: pop
      // 229: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 22c: bipush 1
      // 22d: swap
      // 22e: aastore
      // 22f: dup_x1
      // 230: swap
      // 231: bipush 0
      // 232: swap
      // 233: aastore
      // 234: invokevirtual a/b.c ([Ljava/lang/Object;)La/b;
      // 237: dconst_1
      // 238: dconst_1
      // 239: dconst_1
      // 23a: aload 19
      // 23c: invokevirtual a/CNw.I ()D
      // 23f: bipush 4
      // 240: anewarray 4
      // 243: dup_x2
      // 244: dup_x2
      // 245: pop
      // 246: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 249: bipush 3
      // 24a: swap
      // 24b: aastore
      // 24c: dup_x2
      // 24d: dup_x2
      // 24e: pop
      // 24f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 252: bipush 2
      // 253: swap
      // 254: aastore
      // 255: dup_x2
      // 256: dup_x2
      // 257: pop
      // 258: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 25b: bipush 1
      // 25c: swap
      // 25d: aastore
      // 25e: dup_x2
      // 25f: dup_x2
      // 260: pop
      // 261: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 264: bipush 0
      // 265: swap
      // 266: aastore
      // 267: invokevirtual a/b.G ([Ljava/lang/Object;)La/b;
      // 26a: aload 19
      // 26c: aload 1
      // 26d: bipush 0
      // 26e: anewarray 4
      // 271: invokevirtual a/Gi.u ([Ljava/lang/Object;)D
      // 274: aload 1
      // 275: bipush 0
      // 276: anewarray 4
      // 279: invokevirtual a/Gi.V ([Ljava/lang/Object;)D
      // 27c: bipush 3
      // 27d: anewarray 4
      // 280: dup_x2
      // 281: dup_x2
      // 282: pop
      // 283: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 286: bipush 2
      // 287: swap
      // 288: aastore
      // 289: dup_x2
      // 28a: dup_x2
      // 28b: pop
      // 28c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 28f: bipush 1
      // 290: swap
      // 291: aastore
      // 292: dup_x1
      // 293: swap
      // 294: bipush 0
      // 295: swap
      // 296: aastore
      // 297: invokevirtual a/b.n ([Ljava/lang/Object;)La/b;
      // 29a: pop
      // 29b: goto 2a9
      // 29e: ldc2_w 4047648815999987179
      // 2a1: lload 6
      // 2a3: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a8: athrow
      // 2a9: aload 0
      // 2aa: getfield a/CJ9.d La/b;
      // 2ad: aload 1
      // 2ae: bipush 0
      // 2af: anewarray 4
      // 2b2: invokevirtual a/Gi.O ([Ljava/lang/Object;)F
      // 2b5: aload 1
      // 2b6: bipush 0
      // 2b7: anewarray 4
      // 2ba: invokevirtual a/Gi.i ([Ljava/lang/Object;)F
      // 2bd: bipush 2
      // 2be: anewarray 4
      // 2c1: dup_x1
      // 2c2: swap
      // 2c3: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2c6: bipush 1
      // 2c7: swap
      // 2c8: aastore
      // 2c9: dup_x1
      // 2ca: swap
      // 2cb: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2ce: bipush 0
      // 2cf: swap
      // 2d0: aastore
      // 2d1: invokevirtual a/b.T ([Ljava/lang/Object;)La/b;
      // 2d4: aload 3
      // 2d5: aload 5
      // 2d7: invokevirtual a/k_.YC ()F
      // 2da: aload 5
      // 2dc: invokevirtual a/k_.Yl ()F
      // 2df: aload 5
      // 2e1: invokevirtual a/k_.YN ()F
      // 2e4: aload 5
      // 2e6: invokevirtual a/k_.Yy ()F
      // 2e9: bipush 5
      // 2ea: anewarray 4
      // 2ed: dup_x1
      // 2ee: swap
      // 2ef: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2f2: bipush 4
      // 2f3: swap
      // 2f4: aastore
      // 2f5: dup_x1
      // 2f6: swap
      // 2f7: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2fa: bipush 3
      // 2fb: swap
      // 2fc: aastore
      // 2fd: dup_x1
      // 2fe: swap
      // 2ff: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 302: bipush 2
      // 303: swap
      // 304: aastore
      // 305: dup_x1
      // 306: swap
      // 307: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 30a: bipush 1
      // 30b: swap
      // 30c: aastore
      // 30d: dup_x1
      // 30e: swap
      // 30f: bipush 0
      // 310: swap
      // 311: aastore
      // 312: invokevirtual a/b.l ([Ljava/lang/Object;)La/b;
      // 315: fload 4
      // 317: bipush 1
      // 318: anewarray 4
      // 31b: dup_x1
      // 31c: swap
      // 31d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 320: bipush 0
      // 321: swap
      // 322: aastore
      // 323: invokevirtual a/b.p ([Ljava/lang/Object;)La/b;
      // 326: pop
      // 327: aload 0
      // 328: aload 1
      // 329: bipush 0
      // 32a: anewarray 4
      // 32d: invokevirtual a/Gi.N ([Ljava/lang/Object;)La/tQ;
      // 330: lload 12
      // 332: dup2_x1
      // 333: pop2
      // 334: getstatic a/n_.T La/n_;
      // 337: bipush 3
      // 338: anewarray 4
      // 33b: dup_x1
      // 33c: swap
      // 33d: bipush 2
      // 33e: swap
      // 33f: aastore
      // 340: dup_x1
      // 341: swap
      // 342: bipush 1
      // 343: swap
      // 344: aastore
      // 345: dup_x2
      // 346: dup_x2
      // 347: pop
      // 348: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 34b: bipush 0
      // 34c: swap
      // 34d: aastore
      // 34e: invokevirtual a/CJ9.a ([Ljava/lang/Object;)V
      // 351: aload 0
      // 352: aload 0
      // 353: getfield a/CJ9.k Ljava/nio/ByteBuffer;
      // 356: invokevirtual java/nio/ByteBuffer.position ()I
      // 359: getstatic a/CJ9.A I
      // 35c: isub
      // 35d: putfield a/CJ9.X I
      // 360: aload 0
      // 361: aload 1
      // 362: putfield a/CJ9.U La/Gi;
      // 365: aload 0
      // 366: aload 1
      // 367: bipush 0
      // 368: anewarray 4
      // 36b: invokevirtual a/Gi.g ([Ljava/lang/Object;)J
      // 36e: putfield a/CJ9.b J
      // 371: aload 0
      // 372: aload 3
      // 373: putfield a/CJ9.o La/yZ;
      // 376: aload 0
      // 377: fload 4
      // 379: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 37c: putfield a/CJ9.l I
      // 37f: return
      // try (35 -> 89): 90 java/lang/IllegalStateException
      // try (38 -> 95): 96 java/lang/IllegalStateException
      // try (100 -> 148): 149 java/lang/IllegalStateException
      // try (102 -> 187): 188 java/lang/IllegalStateException
      // try (205 -> 294): 295 java/lang/IllegalStateException
      // try (207 -> 404): 405 java/lang/IllegalStateException
   }

   private boolean v(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast a/Gi
      // 07: astore 3
      // 08: dup
      // 09: bipush 2
      // 0a: aaload
      // 0b: checkcast a/yZ
      // 0e: astore 6
      // 10: dup
      // 11: bipush 0
      // 12: aaload
      // 13: checkcast java/lang/Long
      // 16: invokevirtual java/lang/Long.longValue ()J
      // 19: lstore 4
      // 1b: pop
      // 1c: getstatic a/CJ9.a J
      // 1f: lload 4
      // 21: lxor
      // 22: lstore 4
      // 24: ldc2_w 2289746005630175490
      // 27: lload 4
      // 29: invokedynamic u (JJ)[Ljava/lang/String; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: astore 7
      // 30: aload 0
      // 31: getfield a/CJ9.X I
      // 34: iflt e2
      // 37: aload 3
      // 38: lconst_0
      // 39: lload 4
      // 3b: lcmp
      // 3c: ifge 76
      // 3f: aload 7
      // 41: ifnonnull 76
      // 44: goto 52
      // 47: ldc2_w 2289520608902875649
      // 4a: lload 4
      // 4c: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: aload 0
      // 53: getfield a/CJ9.U La/Gi;
      // 56: if_acmpne e2
      // 59: goto 67
      // 5c: ldc2_w 2289520608902875649
      // 5f: lload 4
      // 61: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: aload 3
      // 68: goto 76
      // 6b: ldc2_w 2289520608902875649
      // 6e: lload 4
      // 70: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: athrow
      // 76: bipush 0
      // 77: anewarray 4
      // 7a: invokevirtual a/Gi.g ([Ljava/lang/Object;)J
      // 7d: aload 0
      // 7e: getfield a/CJ9.b J
      // 81: lcmp
      // 82: ifne e2
      // 85: aload 6
      // 87: aload 0
      // 88: getfield a/CJ9.o La/yZ;
      // 8b: if_acmpne e2
      // 8e: goto 9c
      // 91: ldc2_w 2289520608902875649
      // 94: lload 4
      // 96: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: athrow
      // 9c: aload 1
      // 9d: bipush 3
      // 9e: aaload
      // 9f: checkcast java/lang/Float
      // a2: invokevirtual java/lang/Float.floatValue ()F
      // a5: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // a8: aload 7
      // aa: ifnonnull df
      // ad: goto bb
      // b0: ldc2_w 2289520608902875649
      // b3: lload 4
      // b5: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ba: athrow
      // bb: aload 0
      // bc: getfield a/CJ9.l I
      // bf: if_icmpne e2
      // c2: goto d0
      // c5: ldc2_w 2289520608902875649
      // c8: lload 4
      // ca: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cf: athrow
      // d0: bipush 1
      // d1: goto df
      // d4: ldc2_w 2289520608902875649
      // d7: lload 4
      // d9: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // de: athrow
      // df: goto e3
      // e2: bipush 0
      // e3: ireturn
      // try (26 -> 36): 37 java/lang/IllegalStateException
      // try (29 -> 44): 45 java/lang/IllegalStateException
      // try (41 -> 50): 51 java/lang/IllegalStateException
      // try (55 -> 66): 67 java/lang/IllegalStateException
      // try (62 -> 79): 80 java/lang/IllegalStateException
      // try (71 -> 87): 88 java/lang/IllegalStateException
      // try (84 -> 93): 94 java/lang/IllegalStateException
   }

   private void h(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 26809976678958L;
      long var6 = var2 ^ 133398292909721L;
      this.V(new Object[]{var6});
      int var8 = this.k.position();
      b var10000 = this.d;
      byte[] var10002 = this.k.array();
      int var10003 = this.X;
      Object[] var10006 = new Object[]{null, null, null, var8};
      var10006[2] = var10003;
      var10006[1] = var10002;
      var10006[0] = var4;
      var10000.G(var10006);
      this.k.position(var8 + A);
      this.X = var8;
      this.D++;
   }

   void Q(Object[] var1) {
      int var11 = (Integer)var1[8];
      float var5 = (Float)var1[6];
      float var2 = (Float)var1[5];
      tQ var10 = (tQ)var1[9];
      iC var4 = (iC)var1[1];
      float var7 = (Float)var1[4];
      l3 var6 = (l3)var1[0];
      long var8 = (Long)var1[3];
      float var12 = (Float)var1[7];
      yZ var3 = (yZ)var1[2];
      var8 = a ^ var8;
      long var13 = var8 ^ 79584737593167L;
      long var15 = var8 ^ 24923004955052L;
      r5 var10004 = r5.N;
      b var10000 = this.d.c(new Object[]{var6, var15, var4, var10004});
      double var10001 = (var11 >>> b<"f">(30673, 4760022534610516821L ^ var8) & b<"f">(4444, 4625230323996040667L ^ var8)) / 255.0;
      double var10002 = (var11 >>> b<"f">(25750, 2479768818938800147L ^ var8) & b<"f">(4444, 4625230323996040667L ^ var8)) / 255.0;
      double var10003 = (var11 & b<"f">(4444, 4625230323996040667L ^ var8)) / 255.0;
      Object[] var10006 = new Object[]{null, null, null, (var11 >>> b<"f">(20033, 6521281594618495682L ^ var8)) / 255.0};
      var10006[2] = var10003;
      var10006[1] = var10002;
      var10006[0] = var10001;
      var10000 = var10000.G(var10006);
      Object[] var10007 = new Object[]{null, null, null, null, var12};
      var10007[3] = var5;
      var10007[2] = var2;
      var10007[1] = var7;
      var10007[0] = var3;
      var10000.l(var10007);
      n_ var19 = n_.T;
      this.a(new Object[]{var13, var10, var19});
   }

   void i(Object[] var1) {
      long var5 = (Long)var1[1];
      l3 var7 = (l3)var1[0];
      float var10 = (Float)var1[4];
      float var9 = (Float)var1[6];
      float var2 = (Float)var1[7];
      tQ var3 = (tQ)var1[8];
      rq var11 = (rq)var1[3];
      float var8 = (Float)var1[5];
      iC var4 = (iC)var1[2];
      var5 = a ^ var5;
      long var12 = var5 ^ 51771876873397L;
      long var14 = var5 ^ 125194111580758L;
      r5 var10004 = r5.N;
      b var10000 = this.d.c(new Object[]{var7, var14, var4, var10004});
      Object[] var10006 = new Object[]{null, null, null, 1.0};
      var10006[2] = 1.0;
      var10006[1] = 1.0;
      var10006[0] = 1.0;
      var10000 = var10000.G(var10006);
      Object[] var10007 = new Object[]{null, null, null, null, var2};
      var10007[3] = var9;
      var10007[2] = var8;
      var10007[1] = var10;
      var10007[0] = var11;
      var10000.u(var10007);
      n_ var10003 = n_.T;
      this.a(new Object[]{var12, var3, var10003});
   }

   void d(Object[] var1) {
      float var10 = (Float)var1[5];
      l3 var4 = (l3)var1[0];
      long var5 = (Long)var1[4];
      CNw var7 = (CNw)var1[2];
      rq var3 = (rq)var1[3];
      tQ var8 = (tQ)var1[7];
      iC var9 = (iC)var1[1];
      float var2 = (Float)var1[6];
      var5 = a ^ var5;
      long var11 = var5 ^ 69650231455834L;
      long var13 = var5 ^ 107286799654585L;
      r5 var10004 = r5.o;
      b var10000 = this.d.c(new Object[]{var4, var13, var9, var10004});
      double var10001 = var7.T(0);
      double var10002 = var7.K(0);
      Object[] var10006 = new Object[]{null, null, null, var7.R(0)};
      var10006[2] = var7.m(0);
      var10006[1] = var10002;
      var10006[0] = var10001;
      var10000 = var10000.G(var10006).w(new Object[]{var3});
      Object[] var17 = new Object[]{null, var2};
      var17[0] = var10;
      var10000.S(var17);
      n_ var10003 = n_.T;
      this.a(new Object[]{var11, var8, var10003});
   }

   public void d(yG var1, iC var2, gD var3, rq var4, double var5, tQ var7) {
      long var8 = a ^ 87563787321048L;
      long var10 = var8 ^ 89376760324527L;
      long var12 = var8 ^ 126701857004069L;
      l3 var10001 = this.B.t(new Object[]{var10, var1});
      Object[] var10009 = new Object[]{null, null, null, null, null, var12, var7};
      var10009[4] = var5;
      var10009[3] = var4;
      var10009[2] = var3;
      var10009[1] = var2;
      var10009[0] = var10001;
      this.K(var10009);
   }

   void K(Object[] param1) {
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
      // 004: checkcast a/iC
      // 007: astore 4
      // 009: dup
      // 00a: bipush 6
      // 00c: aaload
      // 00d: checkcast a/tQ
      // 010: astore 2
      // 011: dup
      // 012: bipush 5
      // 013: aaload
      // 014: checkcast java/lang/Long
      // 017: invokevirtual java/lang/Long.longValue ()J
      // 01a: lstore 7
      // 01c: dup
      // 01d: bipush 4
      // 01e: aaload
      // 01f: checkcast java/lang/Double
      // 022: invokevirtual java/lang/Double.doubleValue ()D
      // 025: dstore 5
      // 027: dup
      // 028: bipush 0
      // 029: aaload
      // 02a: checkcast a/l3
      // 02d: astore 10
      // 02f: dup
      // 030: bipush 2
      // 031: aaload
      // 032: checkcast a/gD
      // 035: astore 9
      // 037: dup
      // 038: bipush 3
      // 039: aaload
      // 03a: checkcast a/rq
      // 03d: astore 3
      // 03e: pop
      // 03f: getstatic a/CJ9.a J
      // 042: lload 7
      // 044: lxor
      // 045: lstore 7
      // 047: lload 7
      // 049: dup2
      // 04a: ldc2_w 35813668132021
      // 04d: lxor
      // 04e: lstore 11
      // 050: dup2
      // 051: ldc2_w 138923236883030
      // 054: lxor
      // 055: lstore 13
      // 057: pop2
      // 058: ldc2_w -1946470319268351432
      // 05b: lload 7
      // 05d: invokedynamic u (JJ)[Ljava/lang/String; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: astore 15
      // 064: aload 10
      // 066: bipush 0
      // 067: anewarray 4
      // 06a: invokevirtual a/l3.k ([Ljava/lang/Object;)D
      // 06d: aload 15
      // 06f: ifnonnull 09c
      // 072: dconst_0
      // 073: dcmpg
      // 074: ifle 0e5
      // 077: goto 085
      // 07a: ldc2_w -1946554976217566917
      // 07d: lload 7
      // 07f: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: athrow
      // 085: aload 10
      // 087: bipush 0
      // 088: anewarray 4
      // 08b: invokevirtual a/l3.X ([Ljava/lang/Object;)D
      // 08e: goto 09c
      // 091: ldc2_w -1946554976217566917
      // 094: lload 7
      // 096: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: athrow
      // 09c: aload 15
      // 09e: ifnonnull 0c4
      // 0a1: dconst_0
      // 0a2: dcmpg
      // 0a3: ifle 0e5
      // 0a6: goto 0b4
      // 0a9: ldc2_w -1946554976217566917
      // 0ac: lload 7
      // 0ae: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: athrow
      // 0b4: dload 5
      // 0b6: goto 0c4
      // 0b9: ldc2_w -1946554976217566917
      // 0bc: lload 7
      // 0be: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: athrow
      // 0c4: dconst_0
      // 0c5: dcmpg
      // 0c6: lload 7
      // 0c8: ldc2_w -1989746816559467660
      // 0cb: lcmp
      // 0cc: iflt 115
      // 0cf: aload 15
      // 0d1: ifnonnull 115
      // 0d4: ifgt 0e6
      // 0d7: goto 0e5
      // 0da: ldc2_w -1946554976217566917
      // 0dd: lload 7
      // 0df: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: athrow
      // 0e5: return
      // 0e6: aload 0
      // 0e7: ldc2_w 6626169065411805295
      // 0ea: lload 7
      // 0ec: lcmp
      // 0ed: iflt 101
      // 0f0: aload 15
      // 0f2: ifnonnull 17e
      // 0f5: getfield a/CJ9.Y La/CNw;
      // 0f8: aload 9
      // 0fa: invokevirtual a/gD.af ()La/pD;
      // 0fd: invokevirtual a/CNw.D (La/pD;)V
      // 100: aload 0
      // 101: getfield a/CJ9.Y La/CNw;
      // 104: invokevirtual a/CNw.N ()I
      // 107: goto 115
      // 10a: ldc2_w -1946554976217566917
      // 10d: lload 7
      // 10f: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: athrow
      // 115: ifle 16f
      // 118: aload 0
      // 119: getfield a/CJ9.d La/b;
      // 11c: aload 10
      // 11e: lload 13
      // 120: aload 4
      // 122: getstatic a/r5.S La/r5;
      // 125: bipush 4
      // 126: anewarray 4
      // 129: dup_x1
      // 12a: swap
      // 12b: bipush 3
      // 12c: swap
      // 12d: aastore
      // 12e: dup_x1
      // 12f: swap
      // 130: bipush 2
      // 131: swap
      // 132: aastore
      // 133: dup_x2
      // 134: dup_x2
      // 135: pop
      // 136: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 139: bipush 1
      // 13a: swap
      // 13b: aastore
      // 13c: dup_x1
      // 13d: swap
      // 13e: bipush 0
      // 13f: swap
      // 140: aastore
      // 141: invokevirtual a/b.c ([Ljava/lang/Object;)La/b;
      // 144: aload 0
      // 145: getfield a/CJ9.Y La/CNw;
      // 148: bipush 1
      // 149: anewarray 4
      // 14c: dup_x1
      // 14d: swap
      // 14e: bipush 0
      // 14f: swap
      // 150: aastore
      // 151: invokevirtual a/b.V ([Ljava/lang/Object;)La/b;
      // 154: lload 7
      // 156: lconst_1
      // 157: lcmp
      // 158: ifle 248
      // 15b: pop
      // 15c: aload 15
      // 15e: ifnull 1ba
      // 161: goto 16f
      // 164: ldc2_w -1946554976217566917
      // 167: lload 7
      // 169: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: athrow
      // 16f: aload 0
      // 170: goto 17e
      // 173: ldc2_w -1946554976217566917
      // 176: lload 7
      // 178: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: athrow
      // 17e: getfield a/CJ9.d La/b;
      // 181: aload 10
      // 183: lload 13
      // 185: aload 4
      // 187: getstatic a/r5.A La/r5;
      // 18a: bipush 4
      // 18b: anewarray 4
      // 18e: dup_x1
      // 18f: swap
      // 190: bipush 3
      // 191: swap
      // 192: aastore
      // 193: dup_x1
      // 194: swap
      // 195: bipush 2
      // 196: swap
      // 197: aastore
      // 198: dup_x2
      // 199: dup_x2
      // 19a: pop
      // 19b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19e: bipush 1
      // 19f: swap
      // 1a0: aastore
      // 1a1: dup_x1
      // 1a2: swap
      // 1a3: bipush 0
      // 1a4: swap
      // 1a5: aastore
      // 1a6: invokevirtual a/b.c ([Ljava/lang/Object;)La/b;
      // 1a9: aload 0
      // 1aa: getfield a/CJ9.Y La/CNw;
      // 1ad: bipush 1
      // 1ae: anewarray 4
      // 1b1: dup_x1
      // 1b2: swap
      // 1b3: bipush 0
      // 1b4: swap
      // 1b5: aastore
      // 1b6: invokevirtual a/b.q ([Ljava/lang/Object;)La/b;
      // 1b9: pop
      // 1ba: aload 4
      // 1bc: aload 0
      // 1bd: getfield a/CJ9.h La/by;
      // 1c0: invokevirtual a/iC.U (La/by;)La/by;
      // 1c3: aload 10
      // 1c5: bipush 0
      // 1c6: anewarray 4
      // 1c9: invokevirtual a/l3.S ([Ljava/lang/Object;)D
      // 1cc: aload 10
      // 1ce: bipush 0
      // 1cf: anewarray 4
      // 1d2: invokevirtual a/l3.U ([Ljava/lang/Object;)D
      // 1d5: aload 0
      // 1d6: getfield a/CJ9.W La/by;
      // 1d9: invokestatic a/Qi.X (La/CNk;DDLa/by;)La/by;
      // 1dc: pop
      // 1dd: aload 0
      // 1de: getfield a/CJ9.d La/b;
      // 1e1: getstatic a/od.T La/od;
      // 1e4: bipush 1
      // 1e5: anewarray 4
      // 1e8: dup_x1
      // 1e9: swap
      // 1ea: bipush 0
      // 1eb: swap
      // 1ec: aastore
      // 1ed: invokevirtual a/b.t ([Ljava/lang/Object;)La/b;
      // 1f0: aload 3
      // 1f1: bipush 1
      // 1f2: anewarray 4
      // 1f5: dup_x1
      // 1f6: swap
      // 1f7: bipush 0
      // 1f8: swap
      // 1f9: aastore
      // 1fa: invokevirtual a/b.w ([Ljava/lang/Object;)La/b;
      // 1fd: aload 9
      // 1ff: aload 0
      // 200: getfield a/CJ9.W La/by;
      // 203: aload 9
      // 205: invokevirtual a/gD.Tp ()D
      // 208: aload 10
      // 20a: bipush 0
      // 20b: anewarray 4
      // 20e: invokevirtual a/l3.k ([Ljava/lang/Object;)D
      // 211: aload 10
      // 213: bipush 0
      // 214: anewarray 4
      // 217: invokevirtual a/l3.X ([Ljava/lang/Object;)D
      // 21a: dconst_1
      // 21b: invokestatic a/Qi.b (DDDD)D
      // 21e: d2f
      // 21f: dload 5
      // 221: dconst_0
      // 222: dconst_1
      // 223: invokestatic java/lang/Math.clamp (DDD)D
      // 226: d2f
      // 227: bipush 4
      // 228: anewarray 4
      // 22b: dup_x1
      // 22c: swap
      // 22d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 230: bipush 3
      // 231: swap
      // 232: aastore
      // 233: dup_x1
      // 234: swap
      // 235: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 238: bipush 2
      // 239: swap
      // 23a: aastore
      // 23b: dup_x1
      // 23c: swap
      // 23d: bipush 1
      // 23e: swap
      // 23f: aastore
      // 240: dup_x1
      // 241: swap
      // 242: bipush 0
      // 243: swap
      // 244: aastore
      // 245: invokevirtual a/b.a ([Ljava/lang/Object;)La/b;
      // 248: pop
      // 249: aload 0
      // 24a: lload 11
      // 24c: aload 2
      // 24d: getstatic a/n_.T La/n_;
      // 250: bipush 3
      // 251: anewarray 4
      // 254: dup_x1
      // 255: swap
      // 256: bipush 2
      // 257: swap
      // 258: aastore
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
      // 267: invokevirtual a/CJ9.a ([Ljava/lang/Object;)V
      // 26a: return
      // try (57 -> 66): 67 java/lang/IllegalStateException
      // try (63 -> 75): 76 java/lang/IllegalStateException
      // try (80 -> 85): 86 java/lang/IllegalStateException
      // try (82 -> 91): 92 java/lang/IllegalStateException
      // try (96 -> 105): 106 java/lang/IllegalStateException
      // try (111 -> 125): 126 java/lang/IllegalStateException
      // try (130 -> 179): 180 java/lang/IllegalStateException
      // try (131 -> 185): 186 java/lang/IllegalStateException
   }

   void B(Object[] param1) {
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
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 7
      // 00c: dup
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast a/Vz
      // 012: astore 6
      // 014: dup
      // 015: bipush 0
      // 016: aaload
      // 017: checkcast a/l3
      // 01a: astore 5
      // 01c: dup
      // 01d: bipush 4
      // 01e: aaload
      // 01f: checkcast a/tQ
      // 022: astore 4
      // 024: dup
      // 025: bipush 5
      // 026: aaload
      // 027: checkcast java/lang/Long
      // 02a: invokevirtual java/lang/Long.longValue ()J
      // 02d: lstore 2
      // 02e: dup
      // 02f: bipush 1
      // 030: aaload
      // 031: checkcast a/iC
      // 034: astore 9
      // 036: pop
      // 037: getstatic a/CJ9.a J
      // 03a: lload 2
      // 03b: lxor
      // 03c: lstore 2
      // 03d: lload 2
      // 03e: dup2
      // 03f: ldc2_w 128916635809141
      // 042: lxor
      // 043: lstore 10
      // 045: pop2
      // 046: ldc2_w 8624942380852027765
      // 049: lload 2
      // 04a: invokedynamic u (JJ)[Ljava/lang/String; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: astore 12
      // 051: aload 0
      // 052: aload 12
      // 054: ifnonnull 0c7
      // 057: getfield a/CJ9.R La/CNw;
      // 05a: aload 6
      // 05c: invokevirtual a/Vz.jH ()La/pD;
      // 05f: invokevirtual a/CNw.D (La/pD;)V
      // 062: getstatic a/CJ9.E Z
      // 065: ifne 0c6
      // 068: goto 075
      // 06b: ldc2_w 8624743374802838134
      // 06e: lload 2
      // 06f: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: athrow
      // 075: aload 0
      // 076: aload 12
      // 078: lconst_1
      // 079: lload 2
      // 07a: lcmp
      // 07b: ifgt 152
      // 07e: ifnonnull 0c7
      // 081: goto 08e
      // 084: ldc2_w 8624743374802838134
      // 087: lload 2
      // 088: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: getfield a/CJ9.R La/CNw;
      // 091: invokevirtual a/CNw.x ()La/ac;
      // 094: getstatic a/ac.x La/ac;
      // 097: if_acmpeq 0c6
      // 09a: goto 0a7
      // 09d: ldc2_w 8624743374802838134
      // 0a0: lload 2
      // 0a1: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: athrow
      // 0a7: new java/lang/AssertionError
      // 0aa: dup
      // 0ab: sipush 13250
      // 0ae: ldc2_w 3852902364267479654
      // 0b1: lload 2
      // 0b2: lxor
      // 0b3: invokedynamic h (IJ)Ljava/lang/String; bsm=a/CJ9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 0bb: athrow
      // 0bc: ldc2_w 8624743374802838134
      // 0bf: lload 2
      // 0c0: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: athrow
      // 0c6: aload 0
      // 0c7: aload 5
      // 0c9: aload 9
      // 0cb: aload 0
      // 0cc: getfield a/CJ9.R La/CNw;
      // 0cf: aload 6
      // 0d1: invokevirtual a/Vz.Cz ()D
      // 0d4: aload 6
      // 0d6: invokevirtual a/Vz.Cb ()D
      // 0d9: aload 6
      // 0db: invokevirtual a/Vz.KU ()La/pL;
      // 0de: invokevirtual a/pL.v5 ()D
      // 0e1: lload 10
      // 0e3: dup2_x2
      // 0e4: pop2
      // 0e5: aload 6
      // 0e7: invokevirtual a/Vz.KU ()La/pL;
      // 0ea: invokevirtual a/pL.vD ()D
      // 0ed: aload 6
      // 0ef: invokevirtual a/Vz.RJ ()Z
      // 0f2: dload 7
      // 0f4: aload 4
      // 0f6: bipush 11
      // 0f8: anewarray 4
      // 0fb: dup_x1
      // 0fc: swap
      // 0fd: bipush 10
      // 0ff: swap
      // 100: aastore
      // 101: dup_x2
      // 102: dup_x2
      // 103: pop
      // 104: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 107: bipush 9
      // 109: swap
      // 10a: aastore
      // 10b: dup_x1
      // 10c: swap
      // 10d: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 110: bipush 8
      // 112: swap
      // 113: aastore
      // 114: dup_x2
      // 115: dup_x2
      // 116: pop
      // 117: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 11a: bipush 7
      // 11c: swap
      // 11d: aastore
      // 11e: dup_x2
      // 11f: dup_x2
      // 120: pop
      // 121: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 124: bipush 6
      // 126: swap
      // 127: aastore
      // 128: dup_x2
      // 129: dup_x2
      // 12a: pop
      // 12b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 12e: bipush 5
      // 12f: swap
      // 130: aastore
      // 131: dup_x2
      // 132: dup_x2
      // 133: pop
      // 134: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 137: bipush 4
      // 138: swap
      // 139: aastore
      // 13a: dup_x2
      // 13b: dup_x2
      // 13c: pop
      // 13d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 140: bipush 3
      // 141: swap
      // 142: aastore
      // 143: dup_x1
      // 144: swap
      // 145: bipush 2
      // 146: swap
      // 147: aastore
      // 148: dup_x1
      // 149: swap
      // 14a: bipush 1
      // 14b: swap
      // 14c: aastore
      // 14d: dup_x1
      // 14e: swap
      // 14f: bipush 0
      // 150: swap
      // 151: aastore
      // 152: invokevirtual a/CJ9.l ([Ljava/lang/Object;)V
      // 155: return
      // try (48 -> 57): 58 java/lang/IllegalStateException
      // try (51 -> 69): 70 java/lang/IllegalStateException
      // try (62 -> 78): 79 java/lang/IllegalStateException
      // try (74 -> 92): 92 java/lang/IllegalStateException
   }

   void t(Object[] var1) {
      iC var5 = (iC)var1[1];
      double var8 = (Double)var1[5];
      CNw var3 = (CNw)var1[3];
      double var6 = (Double)var1[4];
      tQ var4 = (tQ)var1[6];
      l3 var2 = (l3)var1[0];
      long var10 = (Long)var1[2];
      var10 = a ^ var10;
      long var12 = var10 ^ 83016627150646L;
      Object[] var10013 = new Object[]{null, null, null, null, null, null, null, null, null, var8, var4};
      var10013[8] = true;
      var10013[7] = 0.0;
      var10013[6] = 0.0;
      var10013[5] = var12;
      var10013[4] = 0.0;
      var10013[3] = var6;
      var10013[2] = var3;
      var10013[1] = var5;
      var10013[0] = var2;
      this.l(var10013);
   }

   private void l(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 4
      // 003: aaload
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 11
      // 00c: dup
      // 00d: bipush 7
      // 00f: aaload
      // 010: checkcast java/lang/Double
      // 013: invokevirtual java/lang/Double.doubleValue ()D
      // 016: dstore 17
      // 018: dup
      // 019: bipush 3
      // 01a: aaload
      // 01b: checkcast java/lang/Double
      // 01e: invokevirtual java/lang/Double.doubleValue ()D
      // 021: dstore 9
      // 023: dup
      // 024: bipush 5
      // 025: aaload
      // 026: checkcast java/lang/Long
      // 029: invokevirtual java/lang/Long.longValue ()J
      // 02c: lstore 13
      // 02e: dup
      // 02f: bipush 8
      // 031: aaload
      // 032: checkcast java/lang/Boolean
      // 035: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 038: istore 2
      // 039: dup
      // 03a: bipush 10
      // 03c: aaload
      // 03d: checkcast a/tQ
      // 040: astore 3
      // 041: dup
      // 042: bipush 0
      // 043: aaload
      // 044: checkcast a/l3
      // 047: astore 5
      // 049: dup
      // 04a: bipush 2
      // 04b: aaload
      // 04c: checkcast a/CNw
      // 04f: astore 4
      // 051: dup
      // 052: bipush 6
      // 054: aaload
      // 055: checkcast java/lang/Double
      // 058: invokevirtual java/lang/Double.doubleValue ()D
      // 05b: dstore 15
      // 05d: dup
      // 05e: bipush 1
      // 05f: aaload
      // 060: checkcast a/iC
      // 063: astore 6
      // 065: dup
      // 066: bipush 9
      // 068: aaload
      // 069: checkcast java/lang/Double
      // 06c: invokevirtual java/lang/Double.doubleValue ()D
      // 06f: dstore 7
      // 071: pop
      // 072: getstatic a/CJ9.a J
      // 075: lload 13
      // 077: lxor
      // 078: lstore 13
      // 07a: lload 13
      // 07c: dup2
      // 07d: ldc2_w 36652830062503
      // 080: lxor
      // 081: lstore 19
      // 083: dup2
      // 084: ldc2_w 58170975440338
      // 087: lxor
      // 088: lstore 21
      // 08a: dup2
      // 08b: ldc2_w 116741213201201
      // 08e: lxor
      // 08f: lstore 23
      // 091: pop2
      // 092: ldc2_w -4784041081160373409
      // 095: lload 13
      // 097: invokedynamic u (JJ)[Ljava/lang/String; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: aload 4
      // 09e: bipush 0
      // 09f: invokevirtual a/CNw.R (I)D
      // 0a2: dload 7
      // 0a4: dconst_0
      // 0a5: dconst_1
      // 0a6: invokestatic java/lang/Math.clamp (DDD)D
      // 0a9: d2f
      // 0aa: f2d
      // 0ab: dmul
      // 0ac: dstore 26
      // 0ae: dload 9
      // 0b0: ldc2_w 0.001
      // 0b3: invokestatic java/lang/Math.max (DD)D
      // 0b6: dstore 28
      // 0b8: aload 5
      // 0ba: bipush 0
      // 0bb: anewarray 4
      // 0be: invokevirtual a/l3.k ([Ljava/lang/Object;)D
      // 0c1: aload 5
      // 0c3: bipush 0
      // 0c4: anewarray 4
      // 0c7: invokevirtual a/l3.X ([Ljava/lang/Object;)D
      // 0ca: invokestatic java/lang/Math.min (DD)D
      // 0cd: dneg
      // 0ce: ldc2_w 0.5
      // 0d1: dmul
      // 0d2: dstore 30
      // 0d4: dload 11
      // 0d6: dload 30
      // 0d8: invokestatic java/lang/Math.max (DD)D
      // 0db: dstore 32
      // 0dd: astore 25
      // 0df: dload 26
      // 0e1: dconst_0
      // 0e2: aload 25
      // 0e4: ifnonnull 118
      // 0e7: dcmpg
      // 0e8: ifle 152
      // 0eb: goto 0f9
      // 0ee: ldc2_w -4784116953035036580
      // 0f1: lload 13
      // 0f3: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: athrow
      // 0f9: aload 5
      // 0fb: bipush 0
      // 0fc: anewarray 4
      // 0ff: invokevirtual a/l3.k ([Ljava/lang/Object;)D
      // 102: dload 32
      // 104: ldc2_w 2.0
      // 107: dmul
      // 108: dadd
      // 109: dconst_0
      // 10a: goto 118
      // 10d: ldc2_w -4784116953035036580
      // 110: lload 13
      // 112: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: aload 25
      // 11a: ifnonnull 14e
      // 11d: dcmpg
      // 11e: ifle 152
      // 121: goto 12f
      // 124: ldc2_w -4784116953035036580
      // 127: lload 13
      // 129: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: athrow
      // 12f: aload 5
      // 131: bipush 0
      // 132: anewarray 4
      // 135: invokevirtual a/l3.X ([Ljava/lang/Object;)D
      // 138: dload 32
      // 13a: ldc2_w 2.0
      // 13d: dmul
      // 13e: dadd
      // 13f: dconst_0
      // 140: goto 14e
      // 143: ldc2_w -4784116953035036580
      // 146: lload 13
      // 148: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: athrow
      // 14e: dcmpg
      // 14f: ifgt 15e
      // 152: return
      // 153: ldc2_w -4784116953035036580
      // 156: lload 13
      // 158: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: athrow
      // 15e: aload 0
      // 15f: getfield a/CJ9.d La/b;
      // 162: aload 5
      // 164: lload 23
      // 166: aload 6
      // 168: getstatic a/r5.E La/r5;
      // 16b: bipush 4
      // 16c: anewarray 4
      // 16f: dup_x1
      // 170: swap
      // 171: bipush 3
      // 172: swap
      // 173: aastore
      // 174: dup_x1
      // 175: swap
      // 176: bipush 2
      // 177: swap
      // 178: aastore
      // 179: dup_x2
      // 17a: dup_x2
      // 17b: pop
      // 17c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 17f: bipush 1
      // 180: swap
      // 181: aastore
      // 182: dup_x1
      // 183: swap
      // 184: bipush 0
      // 185: swap
      // 186: aastore
      // 187: invokevirtual a/b.c ([Ljava/lang/Object;)La/b;
      // 18a: aload 4
      // 18c: bipush 0
      // 18d: invokevirtual a/CNw.T (I)D
      // 190: aload 4
      // 192: bipush 0
      // 193: invokevirtual a/CNw.K (I)D
      // 196: aload 4
      // 198: bipush 0
      // 199: invokevirtual a/CNw.m (I)D
      // 19c: dload 26
      // 19e: bipush 4
      // 19f: anewarray 4
      // 1a2: dup_x2
      // 1a3: dup_x2
      // 1a4: pop
      // 1a5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1a8: bipush 3
      // 1a9: swap
      // 1aa: aastore
      // 1ab: dup_x2
      // 1ac: dup_x2
      // 1ad: pop
      // 1ae: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1b1: bipush 2
      // 1b2: swap
      // 1b3: aastore
      // 1b4: dup_x2
      // 1b5: dup_x2
      // 1b6: pop
      // 1b7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1ba: bipush 1
      // 1bb: swap
      // 1bc: aastore
      // 1bd: dup_x2
      // 1be: dup_x2
      // 1bf: pop
      // 1c0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1c3: bipush 0
      // 1c4: swap
      // 1c5: aastore
      // 1c6: invokevirtual a/b.G ([Ljava/lang/Object;)La/b;
      // 1c9: dload 32
      // 1cb: dload 28
      // 1cd: dload 15
      // 1cf: dload 17
      // 1d1: lload 19
      // 1d3: iload 2
      // 1d4: bipush 6
      // 1d6: anewarray 4
      // 1d9: dup_x1
      // 1da: swap
      // 1db: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1de: bipush 5
      // 1df: swap
      // 1e0: aastore
      // 1e1: dup_x2
      // 1e2: dup_x2
      // 1e3: pop
      // 1e4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e7: bipush 4
      // 1e8: swap
      // 1e9: aastore
      // 1ea: dup_x2
      // 1eb: dup_x2
      // 1ec: pop
      // 1ed: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1f0: bipush 3
      // 1f1: swap
      // 1f2: aastore
      // 1f3: dup_x2
      // 1f4: dup_x2
      // 1f5: pop
      // 1f6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1f9: bipush 2
      // 1fa: swap
      // 1fb: aastore
      // 1fc: dup_x2
      // 1fd: dup_x2
      // 1fe: pop
      // 1ff: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 202: bipush 1
      // 203: swap
      // 204: aastore
      // 205: dup_x2
      // 206: dup_x2
      // 207: pop
      // 208: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 20b: bipush 0
      // 20c: swap
      // 20d: aastore
      // 20e: invokevirtual a/b.e ([Ljava/lang/Object;)La/b;
      // 211: pop
      // 212: aload 0
      // 213: lload 21
      // 215: aload 3
      // 216: getstatic a/n_.T La/n_;
      // 219: bipush 3
      // 21a: anewarray 4
      // 21d: dup_x1
      // 21e: swap
      // 21f: bipush 2
      // 220: swap
      // 221: aastore
      // 222: dup_x1
      // 223: swap
      // 224: bipush 1
      // 225: swap
      // 226: aastore
      // 227: dup_x2
      // 228: dup_x2
      // 229: pop
      // 22a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 22d: bipush 0
      // 22e: swap
      // 22f: aastore
      // 230: invokevirtual a/CJ9.a ([Ljava/lang/Object;)V
      // 233: return
      // try (118 -> 124): 125 java/lang/IllegalStateException
      // try (122 -> 138): 139 java/lang/IllegalStateException
      // try (143 -> 147): 148 java/lang/IllegalStateException
      // try (145 -> 161): 162 java/lang/IllegalStateException
      // try (166 -> 169): 169 java/lang/IllegalStateException
   }

   private static n_ a(Object[] param0) {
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
      // 04: checkcast a/CNw
      // 07: astore 1
      // 08: dup
      // 09: bipush 0
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 2
      // 12: pop
      // 13: getstatic a/CJ9.a J
      // 16: lload 2
      // 17: lxor
      // 18: lstore 2
      // 19: ldc2_w -5571333774305368982
      // 1c: lload 2
      // 1d: invokedynamic u (JJ)[Ljava/lang/String; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: aload 1
      // 23: invokevirtual a/CNw.Q ()La/KO;
      // 26: invokestatic a/fY.D (La/KO;)La/fY;
      // 29: astore 5
      // 2b: astore 4
      // 2d: getstatic a/CJ9.E Z
      // 30: ifne 89
      // 33: aload 5
      // 35: lconst_0
      // 36: lload 2
      // 37: lcmp
      // 38: ifgt 8b
      // 3b: aload 4
      // 3d: ifnonnull 8b
      // 40: goto 4d
      // 43: ldc2_w -5571400849679767703
      // 46: lload 2
      // 47: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: ifnonnull 89
      // 50: goto 5d
      // 53: ldc2_w -5571400849679767703
      // 56: lload 2
      // 57: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: new java/lang/AssertionError
      // 60: dup
      // 61: aload 1
      // 62: invokevirtual a/CNw.Q ()La/KO;
      // 65: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 68: sipush 25608
      // 6b: ldc2_w 245528413238431920
      // 6e: lload 2
      // 6f: lxor
      // 70: invokedynamic h (IJ)Ljava/lang/String; bsm=a/CJ9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: swap
      // 76: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 7b: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 7e: athrow
      // 7f: ldc2_w -5571400849679767703
      // 82: lload 2
      // 83: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: athrow
      // 89: aload 5
      // 8b: aload 4
      // 8d: lconst_1
      // 8e: lload 2
      // 8f: lcmp
      // 90: ifgt ac
      // 93: ifnonnull a8
      // 96: ifnull b2
      // 99: goto a6
      // 9c: ldc2_w -5571400849679767703
      // 9f: lload 2
      // a0: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: athrow
      // a6: aload 5
      // a8: bipush 0
      // a9: anewarray 4
      // ac: invokevirtual a/fY.V ([Ljava/lang/Object;)La/n_;
      // af: goto b5
      // b2: getstatic a/n_.T La/n_;
      // b5: areturn
      // try (25 -> 34): 35 java/lang/IllegalStateException
      // try (27 -> 40): 41 java/lang/IllegalStateException
      // try (39 -> 59): 59 java/lang/IllegalStateException
      // try (64 -> 71): 72 java/lang/IllegalStateException
   }

   private void a(Object[] param1) {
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
      // 004: checkcast a/tQ
      // 007: astore 2
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 4
      // 013: dup
      // 014: bipush 2
      // 015: aaload
      // 016: checkcast a/n_
      // 019: astore 3
      // 01a: pop
      // 01b: getstatic a/CJ9.a J
      // 01e: lload 4
      // 020: lxor
      // 021: lstore 4
      // 023: lload 4
      // 025: dup2
      // 026: ldc2_w 43028327019780
      // 029: lxor
      // 02a: lstore 6
      // 02c: dup2
      // 02d: ldc2_w 19798002950903
      // 030: lxor
      // 031: lstore 8
      // 033: dup2
      // 034: ldc2_w 15919632827823
      // 037: lxor
      // 038: lstore 10
      // 03a: pop2
      // 03b: ldc2_w -3524433128166909486
      // 03e: lload 4
      // 040: invokedynamic u (JJ)[Ljava/lang/String; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: astore 12
      // 047: aload 12
      // 049: aload 0
      // 04a: sipush 5712
      // 04d: ldc2_w 7636529266670543554
      // 050: lload 4
      // 052: lxor
      // 053: invokedynamic f (IJ)I bsm=a/CJ9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: putfield a/CJ9.X I
      // 05b: ifnonnull 0a9
      // 05e: aload 0
      // 05f: ldc2_w -5616352226962007093
      // 062: lload 4
      // 064: lcmp
      // 065: ifge 0a5
      // 068: getfield a/CJ9.D I
      // 06b: ifle 0a4
      // 06e: goto 07c
      // 071: ldc2_w -3524489199852102959
      // 074: lload 4
      // 076: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: athrow
      // 07c: aload 3
      // 07d: aload 0
      // 07e: getfield a/CJ9.f La/n_;
      // 081: if_acmpeq 0a4
      // 084: goto 092
      // 087: ldc2_w -3524489199852102959
      // 08a: lload 4
      // 08c: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: athrow
      // 092: aload 0
      // 093: invokevirtual a/CJ9.Y ()V
      // 096: goto 0a4
      // 099: ldc2_w -3524489199852102959
      // 09c: lload 4
      // 09e: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: athrow
      // 0a4: aload 0
      // 0a5: aload 3
      // 0a6: putfield a/CJ9.f La/n_;
      // 0a9: aload 0
      // 0aa: aload 12
      // 0ac: lload 4
      // 0ae: ldc2_w 1414471457025705596
      // 0b1: lcmp
      // 0b2: ifgt 0ce
      // 0b5: ifnonnull 176
      // 0b8: lload 8
      // 0ba: bipush 1
      // 0bb: anewarray 4
      // 0be: dup_x2
      // 0bf: dup_x2
      // 0c0: pop
      // 0c1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c4: bipush 0
      // 0c5: lconst_0
      // 0c6: lload 4
      // 0c8: lcmp
      // 0c9: ifge 170
      // 0cc: swap
      // 0cd: aastore
      // 0ce: invokevirtual a/CJ9.B ([Ljava/lang/Object;)Z
      // 0d1: ifne 162
      // 0d4: goto 0e2
      // 0d7: ldc2_w -3524489199852102959
      // 0da: lload 4
      // 0dc: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: athrow
      // 0e2: aload 0
      // 0e3: invokevirtual a/CJ9.Y ()V
      // 0e6: aload 12
      // 0e8: ifnonnull 175
      // 0eb: goto 0f9
      // 0ee: ldc2_w -3524489199852102959
      // 0f1: lload 4
      // 0f3: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: athrow
      // 0f9: aload 0
      // 0fa: lload 8
      // 0fc: lconst_0
      // 0fd: lload 4
      // 0ff: lcmp
      // 100: ifge 165
      // 103: bipush 1
      // 104: anewarray 4
      // 107: dup_x2
      // 108: dup_x2
      // 109: pop
      // 10a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10d: bipush 0
      // 10e: swap
      // 10f: aastore
      // 110: invokevirtual a/CJ9.B ([Ljava/lang/Object;)Z
      // 113: istore 13
      // 115: getstatic a/CJ9.E Z
      // 118: ifne 162
      // 11b: iload 13
      // 11d: aload 12
      // 11f: ifnonnull 17c
      // 122: goto 130
      // 125: ldc2_w -3524489199852102959
      // 128: lload 4
      // 12a: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: athrow
      // 130: ifne 162
      // 133: goto 141
      // 136: ldc2_w -3524489199852102959
      // 139: lload 4
      // 13b: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: athrow
      // 141: new java/lang/AssertionError
      // 144: dup
      // 145: sipush 18354
      // 148: ldc2_w 3009814037721075381
      // 14b: lload 4
      // 14d: lxor
      // 14e: invokedynamic h (IJ)Ljava/lang/String; bsm=a/CJ9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 156: athrow
      // 157: ldc2_w -3524489199852102959
      // 15a: lload 4
      // 15c: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: athrow
      // 162: aload 0
      // 163: lload 10
      // 165: bipush 1
      // 166: anewarray 4
      // 169: dup_x2
      // 16a: dup_x2
      // 16b: pop
      // 16c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 16f: bipush 0
      // 170: swap
      // 171: aastore
      // 172: invokevirtual a/CJ9.V ([Ljava/lang/Object;)V
      // 175: aload 0
      // 176: getfield a/CJ9.k Ljava/nio/ByteBuffer;
      // 179: invokevirtual java/nio/ByteBuffer.position ()I
      // 17c: istore 13
      // 17e: aload 0
      // 17f: getfield a/CJ9.d La/b;
      // 182: aload 0
      // 183: getfield a/CJ9.k Ljava/nio/ByteBuffer;
      // 186: invokevirtual java/nio/ByteBuffer.array ()[B
      // 189: iload 13
      // 18b: aload 2
      // 18c: lload 6
      // 18e: bipush 4
      // 18f: anewarray 4
      // 192: dup_x2
      // 193: dup_x2
      // 194: pop
      // 195: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 198: bipush 3
      // 199: swap
      // 19a: aastore
      // 19b: dup_x1
      // 19c: swap
      // 19d: bipush 2
      // 19e: swap
      // 19f: aastore
      // 1a0: dup_x1
      // 1a1: swap
      // 1a2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1a5: bipush 1
      // 1a6: swap
      // 1a7: aastore
      // 1a8: dup_x1
      // 1a9: swap
      // 1aa: bipush 0
      // 1ab: swap
      // 1ac: aastore
      // 1ad: invokevirtual a/b.E ([Ljava/lang/Object;)V
      // 1b0: aload 0
      // 1b1: getfield a/CJ9.k Ljava/nio/ByteBuffer;
      // 1b4: iload 13
      // 1b6: getstatic a/CJ9.A I
      // 1b9: iadd
      // 1ba: invokevirtual java/nio/ByteBuffer.position (I)Ljava/nio/ByteBuffer;
      // 1bd: pop
      // 1be: aload 0
      // 1bf: dup
      // 1c0: getfield a/CJ9.D I
      // 1c3: bipush 1
      // 1c4: iadd
      // 1c5: putfield a/CJ9.D I
      // 1c8: return
      // try (40 -> 56): 57 java/lang/IllegalStateException
      // try (49 -> 65): 66 java/lang/IllegalStateException
      // try (61 -> 72): 73 java/lang/IllegalStateException
      // try (80 -> 103): 104 java/lang/IllegalStateException
      // try (87 -> 112): 113 java/lang/IllegalStateException
      // try (134 -> 139): 140 java/lang/IllegalStateException
      // try (136 -> 145): 146 java/lang/IllegalStateException
      // try (144 -> 159): 159 java/lang/IllegalStateException
   }

   private boolean B(Object[] param1) {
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
      // 00c: getstatic a/CJ9.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 66696043404374
      // 017: lxor
      // 018: lstore 4
      // 01a: dup2
      // 01b: ldc2_w 51353313909606
      // 01e: lxor
      // 01f: lstore 6
      // 021: dup2
      // 022: ldc2_w 48696627086992
      // 025: lxor
      // 026: lstore 8
      // 028: dup2
      // 029: ldc2_w 83427832836046
      // 02c: lxor
      // 02d: lstore 10
      // 02f: pop2
      // 030: ldc2_w -7872699940115168134
      // 033: lload 2
      // 034: invokedynamic u (JJ)[Ljava/lang/String; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: aload 0
      // 03a: getfield a/CJ9.d La/b;
      // 03d: lload 8
      // 03f: bipush 1
      // 040: anewarray 4
      // 043: dup_x2
      // 044: dup_x2
      // 045: pop
      // 046: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 049: bipush 0
      // 04a: swap
      // 04b: aastore
      // 04c: invokevirtual a/b.W ([Ljava/lang/Object;)La/CNw;
      // 04f: astore 13
      // 051: astore 12
      // 053: aload 13
      // 055: ifnull 0a5
      // 058: aload 0
      // 059: getfield a/CJ9.T La/gf;
      // 05c: lload 4
      // 05e: aload 13
      // 060: bipush 2
      // 061: anewarray 4
      // 064: dup_x1
      // 065: swap
      // 066: bipush 1
      // 067: swap
      // 068: aastore
      // 069: dup_x2
      // 06a: dup_x2
      // 06b: pop
      // 06c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 06f: bipush 0
      // 070: swap
      // 071: aastore
      // 072: invokevirtual a/gf.V ([Ljava/lang/Object;)I
      // 075: istore 14
      // 077: iload 14
      // 079: aload 12
      // 07b: ifnonnull 08f
      // 07e: ifge 090
      // 081: goto 08e
      // 084: ldc2_w -7872784605654218887
      // 087: lload 2
      // 088: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: bipush 0
      // 08f: ireturn
      // 090: aload 0
      // 091: getfield a/CJ9.d La/b;
      // 094: iload 14
      // 096: bipush 1
      // 097: anewarray 4
      // 09a: dup_x1
      // 09b: swap
      // 09c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 09f: bipush 0
      // 0a0: swap
      // 0a1: aastore
      // 0a2: invokevirtual a/b.Z ([Ljava/lang/Object;)V
      // 0a5: aload 0
      // 0a6: getfield a/CJ9.d La/b;
      // 0a9: bipush 0
      // 0aa: anewarray 4
      // 0ad: invokevirtual a/b.L ([Ljava/lang/Object;)La/yZ;
      // 0b0: astore 14
      // 0b2: aload 0
      // 0b3: getfield a/CJ9.d La/b;
      // 0b6: bipush 0
      // 0b7: anewarray 4
      // 0ba: invokevirtual a/b.l ([Ljava/lang/Object;)La/rq;
      // 0bd: astore 15
      // 0bf: aload 14
      // 0c1: lconst_1
      // 0c2: lload 2
      // 0c3: lcmp
      // 0c4: ifgt 0fc
      // 0c7: aload 12
      // 0c9: ifnonnull 0fc
      // 0cc: ifnonnull 0fa
      // 0cf: goto 0dc
      // 0d2: ldc2_w -7872784605654218887
      // 0d5: lload 2
      // 0d6: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: athrow
      // 0dc: aload 15
      // 0de: ifnonnull 0fa
      // 0e1: goto 0ee
      // 0e4: ldc2_w -7872784605654218887
      // 0e7: lload 2
      // 0e8: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: athrow
      // 0ee: bipush 1
      // 0ef: ireturn
      // 0f0: ldc2_w -7872784605654218887
      // 0f3: lload 2
      // 0f4: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: athrow
      // 0fa: aload 14
      // 0fc: ifnull 126
      // 0ff: aload 0
      // 100: lload 6
      // 102: aload 14
      // 104: bipush 2
      // 105: anewarray 4
      // 108: dup_x1
      // 109: swap
      // 10a: bipush 1
      // 10b: swap
      // 10c: aastore
      // 10d: dup_x2
      // 10e: dup_x2
      // 10f: pop
      // 110: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 113: bipush 0
      // 114: swap
      // 115: aastore
      // 116: invokevirtual a/CJ9.J ([Ljava/lang/Object;)I
      // 119: goto 140
      // 11c: ldc2_w -7872784605654218887
      // 11f: lload 2
      // 120: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: athrow
      // 126: aload 0
      // 127: lload 10
      // 129: aload 15
      // 12b: bipush 2
      // 12c: anewarray 4
      // 12f: dup_x1
      // 130: swap
      // 131: bipush 1
      // 132: swap
      // 133: aastore
      // 134: dup_x2
      // 135: dup_x2
      // 136: pop
      // 137: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 13a: bipush 0
      // 13b: swap
      // 13c: aastore
      // 13d: invokevirtual a/CJ9.R ([Ljava/lang/Object;)I
      // 140: istore 16
      // 142: lload 2
      // 143: lconst_0
      // 144: lcmp
      // 145: ifle 14d
      // 148: aload 12
      // 14a: ifnonnull 183
      // 14d: iload 16
      // 14f: ifge 16e
      // 152: goto 15f
      // 155: ldc2_w -7872784605654218887
      // 158: lload 2
      // 159: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: athrow
      // 15f: invokestatic a/oR.Q ()V
      // 162: bipush 0
      // 163: ireturn
      // 164: ldc2_w -7872784605654218887
      // 167: lload 2
      // 168: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: athrow
      // 16e: aload 0
      // 16f: getfield a/CJ9.d La/b;
      // 172: iload 16
      // 174: bipush 1
      // 175: anewarray 4
      // 178: dup_x1
      // 179: swap
      // 17a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 17d: bipush 0
      // 17e: swap
      // 17f: aastore
      // 180: invokevirtual a/b.g ([Ljava/lang/Object;)V
      // 183: bipush 1
      // 184: ireturn
      // try (70 -> 74): 75 java/lang/IllegalStateException
      // try (105 -> 113): 114 java/lang/IllegalStateException
      // try (112 -> 120): 121 java/lang/IllegalStateException
      // try (118 -> 127): 127 java/lang/IllegalStateException
      // try (132 -> 152): 152 java/lang/IllegalStateException
      // try (179 -> 183): 184 java/lang/IllegalStateException
      // try (181 -> 191): 191 java/lang/IllegalStateException
   }

   private void V(Object[] param1) {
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
      // 0c: getstatic a/CJ9.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 3883951598725227298
      // 15: lload 2
      // 16: invokedynamic u (JJ)[Ljava/lang/String; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 0
      // 1e: aload 4
      // 20: ifnonnull 48
      // 23: getfield a/CJ9.k Ljava/nio/ByteBuffer;
      // 26: invokevirtual java/nio/ByteBuffer.remaining ()I
      // 29: getstatic a/CJ9.A I
      // 2c: if_icmplt 47
      // 2f: goto 3c
      // 32: ldc2_w 3883893330034073633
      // 35: lload 2
      // 36: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: return
      // 3d: ldc2_w 3883893330034073633
      // 40: lload 2
      // 41: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: aload 0
      // 48: getfield a/CJ9.k Ljava/nio/ByteBuffer;
      // 4b: invokevirtual java/nio/ByteBuffer.position ()I
      // 4e: getstatic a/CJ9.A I
      // 51: invokestatic java/lang/Math.addExact (II)I
      // 54: istore 5
      // 56: iload 5
      // 58: aload 0
      // 59: getfield a/CJ9.k Ljava/nio/ByteBuffer;
      // 5c: invokevirtual java/nio/ByteBuffer.capacity ()I
      // 5f: bipush 2
      // 60: invokestatic java/lang/Math.multiplyExact (II)I
      // 63: invokestatic java/lang/Math.max (II)I
      // 66: istore 6
      // 68: iload 6
      // 6a: invokestatic java/nio/ByteBuffer.allocate (I)Ljava/nio/ByteBuffer;
      // 6d: invokestatic java/nio/ByteOrder.nativeOrder ()Ljava/nio/ByteOrder;
      // 70: invokevirtual java/nio/ByteBuffer.order (Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;
      // 73: astore 7
      // 75: aload 0
      // 76: getfield a/CJ9.k Ljava/nio/ByteBuffer;
      // 79: invokevirtual java/nio/ByteBuffer.flip ()Ljava/nio/ByteBuffer;
      // 7c: pop
      // 7d: aload 7
      // 7f: aload 0
      // 80: getfield a/CJ9.k Ljava/nio/ByteBuffer;
      // 83: invokevirtual java/nio/ByteBuffer.put (Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;
      // 86: pop
      // 87: aload 0
      // 88: aload 7
      // 8a: putfield a/CJ9.k Ljava/nio/ByteBuffer;
      // 8d: return
      // try (16 -> 23): 24 java/lang/IllegalStateException
      // try (19 -> 29): 29 java/lang/IllegalStateException
   }

   public void Y() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CJ9.a J
      // 003: ldc2_w 49894953537258
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 68315399125607
      // 00d: lxor
      // 00e: lstore 3
      // 00f: pop2
      // 010: ldc2_w -1030053475491305616
      // 013: lload 1
      // 014: invokedynamic u (JJ)[Ljava/lang/String; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019: astore 5
      // 01b: aload 0
      // 01c: aload 5
      // 01e: ifnonnull 040
      // 021: getfield a/CJ9.D I
      // 024: ifne 03f
      // 027: goto 034
      // 02a: ldc2_w -1030111746594151309
      // 02d: lload 1
      // 02e: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: athrow
      // 034: return
      // 035: ldc2_w -1030111746594151309
      // 038: lload 1
      // 039: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: athrow
      // 03f: aload 0
      // 040: getfield a/CJ9.D I
      // 043: getstatic a/CJ9.A I
      // 046: invokestatic java/lang/Math.multiplyExact (II)I
      // 049: istore 6
      // 04b: aload 0
      // 04c: getfield a/CJ9.k Ljava/nio/ByteBuffer;
      // 04f: invokevirtual java/nio/ByteBuffer.position ()I
      // 052: iload 6
      // 054: if_icmpeq 07a
      // 057: new java/lang/IllegalStateException
      // 05a: dup
      // 05b: iload 6
      // 05d: aload 0
      // 05e: getfield a/CJ9.D I
      // 061: aload 0
      // 062: getfield a/CJ9.k Ljava/nio/ByteBuffer;
      // 065: invokevirtual java/nio/ByteBuffer.position ()I
      // 068: pop
      // 069: pop
      // 06a: pop
      // 06b: aconst_null
      // 06c: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 06f: athrow
      // 070: ldc2_w -1030111746594151309
      // 073: lload 1
      // 074: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: athrow
      // 07a: invokestatic a/ia.N ()La/ia;
      // 07d: invokeinterface a/ia.K ()La/pX; 1
      // 082: astore 7
      // 084: aload 0
      // 085: getfield a/CJ9.G La/Pq;
      // 088: aload 7
      // 08a: invokeinterface a/pX.M ()J 1
      // 08f: invokevirtual a/Pq.K (J)Ljava/lang/Object;
      // 092: checkcast a/pa
      // 095: astore 8
      // 097: aload 8
      // 099: aload 0
      // 09a: getfield a/CJ9.N [La/yZ;
      // 09d: aload 0
      // 09e: getfield a/CJ9.C [La/FR;
      // 0a1: aload 0
      // 0a2: getfield a/CJ9.i I
      // 0a5: aload 0
      // 0a6: getfield a/CJ9.T La/gf;
      // 0a9: invokestatic a/G6.y ()La/nW;
      // 0ac: aload 7
      // 0ae: invokeinterface a/pX.F ()Ljava/util/List; 1
      // 0b3: bipush 6
      // 0b5: anewarray 4
      // 0b8: dup_x1
      // 0b9: swap
      // 0ba: bipush 5
      // 0bb: swap
      // 0bc: aastore
      // 0bd: dup_x1
      // 0be: swap
      // 0bf: bipush 4
      // 0c0: swap
      // 0c1: aastore
      // 0c2: dup_x1
      // 0c3: swap
      // 0c4: bipush 3
      // 0c5: swap
      // 0c6: aastore
      // 0c7: dup_x1
      // 0c8: swap
      // 0c9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0cc: bipush 2
      // 0cd: swap
      // 0ce: aastore
      // 0cf: dup_x1
      // 0d0: swap
      // 0d1: bipush 1
      // 0d2: swap
      // 0d3: aastore
      // 0d4: dup_x1
      // 0d5: swap
      // 0d6: bipush 0
      // 0d7: swap
      // 0d8: aastore
      // 0d9: invokevirtual a/pa.s ([Ljava/lang/Object;)V
      // 0dc: aload 0
      // 0dd: getfield a/CJ9.k Ljava/nio/ByteBuffer;
      // 0e0: invokevirtual java/nio/ByteBuffer.flip ()Ljava/nio/ByteBuffer;
      // 0e3: pop
      // 0e4: aload 0
      // 0e5: aload 8
      // 0e7: putfield a/CJ9.L La/pa;
      // 0ea: invokestatic a/VX.b ()La/VX;
      // 0ed: aload 0
      // 0ee: getfield a/CJ9.O Ljava/lang/Runnable;
      // 0f1: invokestatic a/CJB.M (La/VX;Ljava/lang/Runnable;)V
      // 0f4: aload 0
      // 0f5: getfield a/CJ9.D I
      // 0f8: aload 0
      // 0f9: getfield a/CJ9.i I
      // 0fc: invokestatic a/oR.j (II)V
      // 0ff: aload 0
      // 100: aconst_null
      // 101: putfield a/CJ9.L La/pa;
      // 104: aload 0
      // 105: lload 3
      // 106: bipush 1
      // 107: anewarray 4
      // 10a: dup_x2
      // 10b: dup_x2
      // 10c: pop
      // 10d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 110: bipush 0
      // 111: swap
      // 112: aastore
      // 113: invokevirtual a/CJ9.z ([Ljava/lang/Object;)V
      // 116: goto 135
      // 119: astore 9
      // 11b: aload 0
      // 11c: aconst_null
      // 11d: putfield a/CJ9.L La/pa;
      // 120: aload 0
      // 121: lload 3
      // 122: bipush 1
      // 123: anewarray 4
      // 126: dup_x2
      // 127: dup_x2
      // 128: pop
      // 129: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 12c: bipush 0
      // 12d: swap
      // 12e: aastore
      // 12f: invokevirtual a/CJ9.z ([Ljava/lang/Object;)V
      // 132: aload 9
      // 134: athrow
      // 135: return
      // try (34 -> 53): 53 java/lang/IllegalStateException
      // try (17 -> 25): 25 java/lang/IllegalStateException
      // try (14 -> 19): 20 java/lang/IllegalStateException
      // try (120 -> 129): 145 null
      // try (145 -> 146): 145 null
   }

   int M(Object[] var1) {
      RE var2 = (RE)var1[2];
      long var3 = (Long)var1[0];
      var3 = a ^ var3;
      long var6 = var3 ^ 66541126876799L;
      long var8 = var3 ^ 103983854341204L;
      ((ByteBuffer)var1[1]).put(this.k.array(), 0, this.k.position());
      this.T.A(new Object[]{var2, var8});
      int var10 = this.T.P(new Object[0]);
      this.z(new Object[]{var6});
      return var10;
   }

   private void i(long var1) {
      var1 = a ^ var1;
      ia.N().K().n(this.f, this.k, A, this.D, a<"h">(26332, 5523442594975597810L ^ var1), this.L);
   }

   private void z(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 16886058370313L;
      this.k.clear();
      this.D = b<"f">(16658, 7815394989069241886L ^ var2);
      this.X = b<"f">(5712, 7636490918852221272L ^ var2);
      this.v.h();
      Arrays.fill(this.N, 0, this.i, null);
      Arrays.fill(this.C, 0, this.i, null);
      this.i = b<"f">(16658, 7815394989069241886L ^ var2);
      this.T.Z(new Object[]{var4});
   }

   private int J(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast a/yZ
      // 07: astore 2
      // 08: dup
      // 09: bipush 0
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 3
      // 12: pop
      // 13: getstatic a/CJ9.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: ldc2_w -5294106657107189693
      // 1c: lload 3
      // 1d: invokedynamic u (JJ)[Ljava/lang/String; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: aload 0
      // 23: getfield a/CJ9.v La/HX;
      // 26: aload 2
      // 27: invokevirtual a/HX.B (Ljava/lang/Object;)I
      // 2a: istore 6
      // 2c: astore 5
      // 2e: iload 6
      // 30: aload 5
      // 32: ifnonnull 69
      // 35: aload 0
      // 36: getfield a/CJ9.i I
      // 39: if_icmpne 67
      // 3c: goto 49
      // 3f: ldc2_w -5294189125766012096
      // 42: lload 3
      // 43: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: aload 0
      // 4a: getfield a/CJ9.N [La/yZ;
      // 4d: aload 0
      // 4e: dup
      // 4f: getfield a/CJ9.i I
      // 52: dup_x1
      // 53: bipush 1
      // 54: iadd
      // 55: putfield a/CJ9.i I
      // 58: aload 2
      // 59: aastore
      // 5a: goto 67
      // 5d: ldc2_w -5294189125766012096
      // 60: lload 3
      // 61: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: iload 6
      // 69: ireturn
      // try (26 -> 32): 33 java/lang/IllegalStateException
      // try (29 -> 48): 49 java/lang/IllegalStateException
   }

   private int R(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast a/rq
      // 07: astore 2
      // 08: dup
      // 09: bipush 0
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 3
      // 12: pop
      // 13: getstatic a/CJ9.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: ldc2_w 157603306750334187
      // 1c: lload 3
      // 1d: invokedynamic u (JJ)[Ljava/lang/String; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: aload 0
      // 23: getfield a/CJ9.v La/HX;
      // 26: aload 2
      // 27: invokevirtual a/HX.B (Ljava/lang/Object;)I
      // 2a: istore 6
      // 2c: astore 5
      // 2e: iload 6
      // 30: aload 5
      // 32: ifnonnull 6e
      // 35: aload 0
      // 36: getfield a/CJ9.i I
      // 39: if_icmpne 6c
      // 3c: goto 49
      // 3f: ldc2_w 157386697529923560
      // 42: lload 3
      // 43: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: aload 0
      // 4a: getfield a/CJ9.C [La/FR;
      // 4d: aload 0
      // 4e: dup
      // 4f: getfield a/CJ9.i I
      // 52: dup_x1
      // 53: bipush 1
      // 54: iadd
      // 55: putfield a/CJ9.i I
      // 58: aload 2
      // 59: invokeinterface a/rq.T ()La/FR; 1
      // 5e: aastore
      // 5f: goto 6c
      // 62: ldc2_w 157386697529923560
      // 65: lload 3
      // 66: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CJ9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: iload 6
      // 6e: ireturn
      // try (26 -> 32): 33 java/lang/IllegalStateException
      // try (29 -> 49): 50 java/lang/IllegalStateException
   }

   static {
      a();
      long var11 = a ^ 26133601420582L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[5];
      int var18 = 0;
      String var17 = "cÅéiÊ\u0090£ôÝ\u001e\"D¨¥\u0086à\u0088¾\u0012È\u008fÊ\u0098\u000e¾RB¹Qj\u0081\u001bwx_t§\u009bÁ9è/\u0014X\u0018\u008a\u009e\u00ad´:Ê\u001eÜm\u0005\u009b8\u0088ßÇ\u0086ü\u0087Ó\t\u0082/\u0006Å\u0016÷ªGÏ³Ãðv\u0085\u0095 NS6!ª°\"\u0086\u0089\u009cdØ\u009cçÆ\bX$©¿\"\u0011\u0004U'-=d\rÒÕÁ(ØVFÂa\t¥\u008d>ÑºWé\u0099\u0001fÝô£íÊ\u001a¹_Bí\u001a)F#\u0090\u008cÀ(íÐñ\u0002õæ";
      int var19 = "cÅéiÊ\u0090£ôÝ\u001e\"D¨¥\u0086à\u0088¾\u0012È\u008fÊ\u0098\u000e¾RB¹Qj\u0081\u001bwx_t§\u009bÁ9è/\u0014X\u0018\u008a\u009e\u00ad´:Ê\u001eÜm\u0005\u009b8\u0088ßÇ\u0086ü\u0087Ó\t\u0082/\u0006Å\u0016÷ªGÏ³Ãðv\u0085\u0095 NS6!ª°\"\u0086\u0089\u009cdØ\u009cçÆ\bX$©¿\"\u0011\u0004U'-=d\rÒÕÁ(ØVFÂa\t¥\u008d>ÑºWé\u0099\u0001fÝô£íÊ\u001a¹_Bí\u001a)F#\u0090\u008cÀ(íÐñ\u0002õæ"
         .length();
      char var16 = '8';
      int var25 = -1;

      label69:
      while (true) {
         String var26 = var17.substring(++var25, var25 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var26.getBytes("ISO-8859-1"));
            String var38 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var38;
                  if ((var25 += var16) >= var19) {
                     c = var20;
                     e = new ConcurrentHashMap();
                     n = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[6];
                     int var3 = 0;
                     String var4 = "\u009b\u009a\u00132?\u0006\u001d\u0094ìxÆ\u0089ü5.¬)áJ\u0097\u0089a\u0088\\2TPå\u008f~\u001bZ";
                     int var5 = "\u009b\u009a\u00132?\u0006\u001d\u0094ìxÆ\u0089ü5.¬)áJ\u0097\u0089a\u0088\\2TPå\u008f~\u001bZ".length();
                     byte var2 = 0;

                     label51:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var29 = var6;
                        var10001 = var3++;
                        long var42 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var45 = -1;

                        while (true) {
                           long var8 = var42;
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
                           long var47 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var45) {
                              case 0:
                                 var29[var10001] = var47;
                                 if (var2 >= var5) {
                                    j = var6;
                                    m = new ConcurrentHashMap();

                                    label40: {
                                       try {
                                          if (!CJ9.class.desiredAssertionStatus()) {
                                             var30 = true;
                                             break label40;
                                          }
                                       } catch (IllegalStateException var22) {
                                          throw a(var22);
                                       }

                                       var30 = false;
                                    }

                                    E = var30;
                                    A = dz.T.F();
                                    w = A * 4;
                                    return;
                                 }
                                 break;
                              default:
                                 var29[var10001] = var47;
                                 if (var2 < var5) {
                                    continue label51;
                                 }

                                 var4 = "UT,¸Ý\u0018ï ÷D\u009c^Ñó~´";
                                 var5 = "UT,¸Ý\u0018ï ÷D\u009c^Ñó~´".length();
                                 var2 = 0;
                           }

                           byte var36 = var2;
                           var2 += 8;
                           var7 = var4.substring(var36, var2).getBytes("ISO-8859-1");
                           var29 = var6;
                           var10001 = var3++;
                           var42 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var45 = 0;
                        }
                     }
                  }

                  var16 = var17.charAt(var25);
                  break;
               default:
                  var20[var18++] = var38;
                  if ((var25 += var16) < var19) {
                     var16 = var17.charAt(var25);
                     continue label69;
                  }

                  var17 = "¹Á\\È¦9÷/ä?Ä\r\u0002õ\u008e½´O\u0081\u0015í\u001a\\\tQ\u009c6D\u001d¯\u0089k\u0099Ë\u0085yðwI×ëô\u0003\u0006ð+:8¥Ñ¹\bw6`\u009f\bæ=\u0086Ïå®oöÊ¹êÂÀ\u0085\u008flw\u008b\u0082\u0019Aß\u0088\f\u0005{\bâùÚ\u0010\u001f%¢S¬\u0088O°p\bü~\u009eu+ð\u009dç¼%»\u001aö\u0088êíÔöjBÎ$ã<4\u008c¬P1P<·ì\u0085\u0087\u0081(ó±\u0083Ú\u0092P°!»\u000bß\u0097\u008d\u008a÷\u0001N\u0002]×òü\u0012UÈ\u009f\u0003[\t¥¿/ü(Y\u001c¦(R\u0019QD\u0085mæ\u0091ábY\u0000\u0095Ø\u000bÃ\u0087\u0014ð¿\u0006\u009bB2Ì¿û)³\u0080\u0002Ð¡¼È\b";
                  var19 = "¹Á\\È¦9÷/ä?Ä\r\u0002õ\u008e½´O\u0081\u0015í\u001a\\\tQ\u009c6D\u001d¯\u0089k\u0099Ë\u0085yðwI×ëô\u0003\u0006ð+:8¥Ñ¹\bw6`\u009f\bæ=\u0086Ïå®oöÊ¹êÂÀ\u0085\u008flw\u008b\u0082\u0019Aß\u0088\f\u0005{\bâùÚ\u0010\u001f%¢S¬\u0088O°p\bü~\u009eu+ð\u009dç¼%»\u001aö\u0088êíÔöjBÎ$ã<4\u008c¬P1P<·ì\u0085\u0087\u0081(ó±\u0083Ú\u0092P°!»\u000bß\u0097\u008d\u008a÷\u0001N\u0002]×òü\u0012UÈ\u009f\u0003[\t¥¿/ü(Y\u001c¦(R\u0019QD\u0085mæ\u0091ábY\u0000\u0095Ø\u000bÃ\u0087\u0014ð¿\u0006\u009bB2Ì¿û)³\u0080\u0002Ð¡¼È\b"
                     .length();
                  var16 = '`';
                  var25 = -1;
            }

            var26 = var17.substring(++var25, var25 + var16);
            var10001 = 0;
         }
      }
   }

   private static IllegalStateException a(IllegalStateException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 17940;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = e.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])g.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            g.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/CJ9", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = c[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = e.putIfAbsent(var10, var13);
      if (var10000 == null) {
         var10000 = var13;
      }

      return (String)var10000;
   }

   private static String a(int var0, long var1, String var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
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
         throw new RuntimeException("a/CJ9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31617;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = m.get(var14);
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
      long var5 = j[var3];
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
      Object[] var9 = (Object[])n.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            n.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/CJ9", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = m.putIfAbsent(var14, var17);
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

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/CJ9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (q[var4] != null) {
         return var4;
      }

      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 14;
         case 1 -> 0;
         case 2 -> 47;
         case 3 -> 53;
         case 4 -> 36;
         case 5 -> 16;
         case 6 -> 37;
         case 7 -> 33;
         case 8 -> 1;
         case 9 -> 40;
         case 10 -> 25;
         case 11 -> 23;
         case 12 -> 21;
         case 13 -> 10;
         case 14 -> 45;
         case 15 -> 46;
         case 16 -> 19;
         case 17 -> 49;
         case 18 -> 48;
         case 19 -> 20;
         case 20 -> 43;
         case 21 -> 6;
         case 22 -> 54;
         case 23 -> 27;
         case 24 -> 22;
         case 25 -> 30;
         case 26 -> 28;
         case 27 -> 63;
         case 28 -> 35;
         case 29 -> 58;
         case 30 -> 5;
         case 31 -> 9;
         case 32 -> 34;
         case 33 -> 7;
         case 34 -> 8;
         case 35 -> 52;
         case 36 -> 11;
         case 37 -> 3;
         case 38 -> 32;
         case 39 -> 59;
         case 40 -> 62;
         case 41 -> 50;
         case 42 -> 26;
         case 43 -> 15;
         case 44 -> 18;
         case 45 -> 55;
         case 46 -> 24;
         case 47 -> 4;
         case 48 -> 57;
         case 49 -> 60;
         case 50 -> 42;
         case 51 -> 29;
         case 52 -> 17;
         case 53 -> 12;
         case 54 -> 61;
         case 55 -> 13;
         case 56 -> 56;
         case 57 -> 41;
         case 58 -> 2;
         case 59 -> 31;
         case 60 -> 39;
         case 61 -> 44;
         case 62 -> 51;
         default -> 38;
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

      q[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      p[0] = "\u001e\t\u000es(";
      p[1] = "&\u0005V?#3-\nGpD3 \u0001G?a\f8\u0005T;H'/\u0001P*d0\"";
      p[2] = "0\t6:";
      p[3] = "x'x|G'\r\u0007ssVhp\u001f`t_!\u0018";
      p[4] = "<b]\u0003h@7mLL\tN<fH\u0016";
      p[5] = "L\u0010MvoT\\\u0016\u0000Jv:Z\u0019\u0016,`\nX\u0002\nJcY@\u001c\u000fzaB\\z";
      p[6] = "q\u001cq@8K,\u0016%C\u0003IHB\u007fOqP3D<\u000e`+";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = p[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(q[var4], false, CJ9.class.getClassLoader());
            p[var4] = var5;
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
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = q[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            p[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  p[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(329277033607109L, 0L);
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
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = q[var4];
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
            p[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(329277033607109L, 0L);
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
                  p[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(329277033607109L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'P' && var8 != 239 && var8 != 222 && var8 != 230) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)p[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 195) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'u') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)p[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'P') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 239) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 222) {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/CJ9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
