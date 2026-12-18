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

public class qh extends OB {
   private static final int Nr;
   private static final int Nl;
   private static final vQ NZ;
   private static final long NL;
   private static final long N4;
   private static final IO Nz;
   public final Mo Np;
   public final Mo Ng;
   public final Mk NE;
   public final M8 Nb;
   private @Nullable t N6;
   private final lv NF;
   private final StringBuilder Nj;
   private @Nullable a1 Nw;
   private @Nullable Is N7;
   private final char[] NX;
   private final char[] N1;
   private final float[] Nf;
   private final @Nullable Le[] NM;
   private final CEf[] Ns;
   private @Nullable f Nd;
   private int NY;
   private boolean NS;
   private boolean N8;
   private static final long ab = odd.lV(MethodHandles.lookup().lookupClass());
   private static final long[] bb;
   private static final ConcurrentMap db;
   private static final Map eb = new HashMap(13);
   private static final Object[] gb = new Object[110];
   private static final String[] ib = new String[110];

   public qh() {
      long var1 = ab ^ 54549754122053L;
      super();
      this.Np = new Mo(this, 0, d<"o">(4573380700287531784L, var1));
      this.Ng = new Mo(this, 1, d<"o">(4569332695969648424L, var1));
      this.NE = new Mk(this, 0.0F, d<"o">(4575128656663466112L, var1));
      this.Nb = new M8(this, false, d<"o">(4575128656663466112L, var1));
      this.NF = new lv(this);
      this.Nj = new StringBuilder(b<"u">(6858, 7552702827499901676L ^ var1));
      this.NX = new char[b<"u">(6858, 7552702827499901676L ^ var1)];
      this.N1 = new char[b<"u">(6858, 7552702827499901676L ^ var1)];
      this.Nf = new float[b<"u">(6858, 7552702827499901676L ^ var1)];
      this.NM = new Le[b<"u">(6858, 7552702827499901676L ^ var1)];
      this.Ns = new CEf[b<"u">(6858, 7552702827499901676L ^ var1)];
   }

   public int h() {
      return this.NY;
   }

   @Override
   public void A(KN param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/qh.ab J
      // 003: ldc2_w 114213624156629
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 72524769720992
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: ldc2_w -6775022853780765684
      // 014: lload 2
      // 015: invokedynamic Ø (JJ)I bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: istore 6
      // 01c: aload 0
      // 01d: iload 6
      // 01f: ifne 06d
      // 022: getfield a/qh.NS Z
      // 025: ifne 06c
      // 028: goto 035
      // 02b: ldc2_w -6778519161985254037
      // 02e: lload 2
      // 02f: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: athrow
      // 035: aload 0
      // 036: sipush 31853
      // 039: ldc2_w 3235344837970864862
      // 03c: lload 2
      // 03d: lxor
      // 03e: invokedynamic u (IJ)I bsm=a/qh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: putfield a/qh.NS Z
      // 046: aload 0
      // 047: lload 4
      // 049: bipush 1
      // 04a: anewarray 171
      // 04d: dup_x2
      // 04e: dup_x2
      // 04f: pop
      // 050: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 053: bipush 0
      // 054: swap
      // 055: aastore
      // 056: ldc2_w -6781936510864269018
      // 059: lload 2
      // 05a: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: goto 06c
      // 062: ldc2_w -6778519161985254037
      // 065: lload 2
      // 066: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: athrow
      // 06c: aload 0
      // 06d: getfield a/qh.N7 La/Is;
      // 070: astore 7
      // 072: aload 0
      // 073: getfield a/qh.Nw La/a1;
      // 076: ifnull 08b
      // 079: aload 7
      // 07b: ifnonnull 096
      // 07e: goto 08b
      // 081: ldc2_w -6778519161985254037
      // 084: lload 2
      // 085: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: athrow
      // 08b: return
      // 08c: ldc2_w -6778519161985254037
      // 08f: lload 2
      // 090: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: aload 0
      // 097: getfield a/qh.NE La/Mk;
      // 09a: ldc2_w -6778101143146071203
      // 09d: lload 2
      // 09e: invokedynamic W (Ljava/lang/Object;JJ)F bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: iload 6
      // 0a5: ifne 0d6
      // 0a8: fconst_0
      // 0a9: fcmpl
      // 0aa: ifle 0d4
      // 0ad: goto 0ba
      // 0b0: ldc2_w -6778519161985254037
      // 0b3: lload 2
      // 0b4: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: athrow
      // 0ba: aload 0
      // 0bb: getfield a/qh.NE La/Mk;
      // 0be: ldc2_w -6778101143146071203
      // 0c1: lload 2
      // 0c2: invokedynamic W (Ljava/lang/Object;JJ)F bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: goto 0e4
      // 0ca: ldc2_w -6778519161985254037
      // 0cd: lload 2
      // 0ce: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: athrow
      // 0d4: ldc 0.4
      // 0d6: aload 0
      // 0d7: getfield a/qh.Nw La/a1;
      // 0da: ldc2_w -6780665639036605733
      // 0dd: lload 2
      // 0de: invokedynamic W (Ljava/lang/Object;JJ)F bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: fmul
      // 0e4: fstore 8
      // 0e6: aload 0
      // 0e7: ldc2_w -6781032058129914865
      // 0ea: lload 2
      // 0eb: invokedynamic W (Ljava/lang/Object;JJ)La/CJE; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: ldc2_w -6774784488927891653
      // 0f3: lload 2
      // 0f4: invokedynamic W (Ljava/lang/Object;JJ)F bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: fstore 9
      // 0fb: aload 0
      // 0fc: ldc2_w -6781032058129914865
      // 0ff: lload 2
      // 100: invokedynamic W (Ljava/lang/Object;JJ)La/CJE; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: ldc2_w -6774784488927891653
      // 108: lload 2
      // 109: invokedynamic W (Ljava/lang/Object;JJ)F bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: fstore 10
      // 110: aload 0
      // 111: ldc2_w -6781032058129914865
      // 114: lload 2
      // 115: invokedynamic W (Ljava/lang/Object;JJ)La/CJE; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: ldc2_w -6780197592546475051
      // 11d: lload 2
      // 11e: invokedynamic W (Ljava/lang/Object;JJ)F bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: fstore 11
      // 125: bipush 0
      // 126: istore 12
      // 128: iload 12
      // 12a: aload 0
      // 12b: getfield a/qh.NY I
      // 12e: if_icmpge 31e
      // 131: aload 0
      // 132: getfield a/qh.Ns [La/CEf;
      // 135: iload 12
      // 137: aaload
      // 138: astore 13
      // 13a: aload 0
      // 13b: getfield a/qh.Nf [F
      // 13e: iload 12
      // 140: faload
      // 141: fstore 14
      // 143: fload 10
      // 145: fstore 15
      // 147: fload 10
      // 149: fload 14
      // 14b: iload 6
      // 14d: ifne 183
      // 150: fconst_1
      // 151: fcmpg
      // 152: ifge 186
      // 155: goto 162
      // 158: ldc2_w -6778519161985254037
      // 15b: lload 2
      // 15c: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: athrow
      // 162: aload 13
      // 164: ldc2_w -6774952583236534357
      // 167: lload 2
      // 168: invokedynamic l (Ljava/lang/Object;JJ)La/gP; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: ldc2_w -6780630470574161824
      // 170: lload 2
      // 171: invokedynamic W (Ljava/lang/Object;JJ)F bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: goto 183
      // 179: ldc2_w -6778519161985254037
      // 17c: lload 2
      // 17d: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: athrow
      // 183: goto 19a
      // 186: aload 13
      // 188: ldc2_w -6773771341305260548
      // 18b: lload 2
      // 18c: invokedynamic l (Ljava/lang/Object;JJ)La/gP; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: ldc2_w -6780630470574161824
      // 194: lload 2
      // 195: invokedynamic W (Ljava/lang/Object;JJ)F bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: fadd
      // 19b: fstore 10
      // 19d: fload 14
      // 19f: iload 6
      // 1a1: ifne 222
      // 1a4: fconst_1
      // 1a5: fcmpl
      // 1a6: ifne 213
      // 1a9: goto 1b6
      // 1ac: ldc2_w -6778519161985254037
      // 1af: lload 2
      // 1b0: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: athrow
      // 1b6: aload 0
      // 1b7: getfield a/qh.NX [C
      // 1ba: iload 12
      // 1bc: caload
      // 1bd: ifeq 1f5
      // 1c0: goto 1cd
      // 1c3: ldc2_w -6778519161985254037
      // 1c6: lload 2
      // 1c7: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: athrow
      // 1cd: aload 1
      // 1ce: aload 13
      // 1d0: ldc2_w -6773771341305260548
      // 1d3: lload 2
      // 1d4: invokedynamic l (Ljava/lang/Object;JJ)La/gP; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: fload 9
      // 1db: fload 11
      // 1dd: aload 7
      // 1df: ldc2_w -6773750567870532992
      // 1e2: lload 2
      // 1e3: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;FFLjava/lang/Object;JJ)V bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: goto 1f5
      // 1eb: ldc2_w -6778519161985254037
      // 1ee: lload 2
      // 1ef: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: athrow
      // 1f5: fload 9
      // 1f7: aload 13
      // 1f9: ldc2_w -6773771341305260548
      // 1fc: lload 2
      // 1fd: invokedynamic l (Ljava/lang/Object;JJ)La/gP; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: ldc2_w -6780630470574161824
      // 205: lload 2
      // 206: invokedynamic W (Ljava/lang/Object;JJ)F bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: fadd
      // 20c: fstore 9
      // 20e: iload 6
      // 210: ifeq 316
      // 213: fload 14
      // 215: goto 222
      // 218: ldc2_w -6778519161985254037
      // 21b: lload 2
      // 21c: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: athrow
      // 222: fconst_1
      // 223: fcmpg
      // 224: iload 6
      // 226: ifne 2af
      // 229: ifge 2a8
      // 22c: goto 239
      // 22f: ldc2_w -6778519161985254037
      // 232: lload 2
      // 233: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 238: athrow
      // 239: aload 0
      // 23a: iload 6
      // 23c: ifne 2a9
      // 23f: goto 24c
      // 242: ldc2_w -6778519161985254037
      // 245: lload 2
      // 246: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24b: athrow
      // 24c: getfield a/qh.N1 [C
      // 24f: iload 12
      // 251: caload
      // 252: ifeq 2a8
      // 255: goto 262
      // 258: ldc2_w -6778519161985254037
      // 25b: lload 2
      // 25c: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 261: athrow
      // 262: aload 1
      // 263: fconst_1
      // 264: fload 14
      // 266: fsub
      // 267: ldc2_w -6775364328359135911
      // 26a: lload 2
      // 26b: invokedynamic W (Ljava/lang/Object;FJJ)V bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 270: aload 1
      // 271: aload 13
      // 273: ldc2_w -6774952583236534357
      // 276: lload 2
      // 277: invokedynamic l (Ljava/lang/Object;JJ)La/gP; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27c: fload 15
      // 27e: fload 11
      // 280: fload 8
      // 282: fload 14
      // 284: fmul
      // 285: fadd
      // 286: aload 7
      // 288: ldc2_w -6773750567870532992
      // 28b: lload 2
      // 28c: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;FFLjava/lang/Object;JJ)V bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 291: aload 1
      // 292: ldc2_w -6774869583171928631
      // 295: lload 2
      // 296: invokedynamic W (Ljava/lang/Object;JJ)V bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29b: goto 2a8
      // 29e: ldc2_w -6778519161985254037
      // 2a1: lload 2
      // 2a2: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a7: athrow
      // 2a8: aload 0
      // 2a9: getfield a/qh.NX [C
      // 2ac: iload 12
      // 2ae: caload
      // 2af: ifeq 2fd
      // 2b2: aload 1
      // 2b3: fload 14
      // 2b5: fconst_0
      // 2b6: fconst_1
      // 2b7: invokestatic java/lang/Math.clamp (FFF)F
      // 2ba: ldc2_w -6775364328359135911
      // 2bd: lload 2
      // 2be: invokedynamic W (Ljava/lang/Object;FJJ)V bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c3: aload 1
      // 2c4: aload 13
      // 2c6: ldc2_w -6773771341305260548
      // 2c9: lload 2
      // 2ca: invokedynamic l (Ljava/lang/Object;JJ)La/gP; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cf: fload 9
      // 2d1: fload 11
      // 2d3: fload 8
      // 2d5: fconst_1
      // 2d6: fload 14
      // 2d8: fsub
      // 2d9: fmul
      // 2da: fsub
      // 2db: aload 7
      // 2dd: ldc2_w -6773750567870532992
      // 2e0: lload 2
      // 2e1: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;FFLjava/lang/Object;JJ)V bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e6: aload 1
      // 2e7: ldc2_w -6774869583171928631
      // 2ea: lload 2
      // 2eb: invokedynamic W (Ljava/lang/Object;JJ)V bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f0: goto 2fd
      // 2f3: ldc2_w -6778519161985254037
      // 2f6: lload 2
      // 2f7: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fc: athrow
      // 2fd: fload 9
      // 2ff: aload 13
      // 301: ldc2_w -6773771341305260548
      // 304: lload 2
      // 305: invokedynamic l (Ljava/lang/Object;JJ)La/gP; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30a: ldc2_w -6780630470574161824
      // 30d: lload 2
      // 30e: invokedynamic W (Ljava/lang/Object;JJ)F bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 313: fadd
      // 314: fstore 9
      // 316: iinc 12 1
      // 319: iload 6
      // 31b: ifeq 128
      // 31e: return
      // try (14 -> 19): 20 a/Pl
      // try (17 -> 45): 46 a/Pl
      // try (53 -> 58): 59 a/Pl
      // try (56 -> 64): 64 a/Pl
      // try (68 -> 78): 79 a/Pl
      // try (75 -> 89): 89 a/Pl
      // try (143 -> 150): 151 a/Pl
      // try (147 -> 162): 163 a/Pl
      // try (177 -> 183): 184 a/Pl
      // try (180 -> 193): 194 a/Pl
      // try (188 -> 209): 210 a/Pl
      // try (224 -> 227): 228 a/Pl
      // try (232 -> 237): 238 a/Pl
      // try (236 -> 245): 246 a/Pl
      // try (242 -> 254): 255 a/Pl
      // try (250 -> 285): 286 a/Pl
      // try (294 -> 324): 325 a/Pl
   }

   @Override
   protected void l(MQ param1, long param2, Po param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/qh.ab J
      // 003: ldc2_w 9950607411170
      // 006: lxor
      // 007: lstore 5
      // 009: ldc2_w 4020912307191812667
      // 00c: lload 5
      // 00e: invokedynamic Ø (JJ)I bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: aload 0
      // 014: aload 1
      // 015: ldc2_w 4024986187609848624
      // 018: lload 5
      // 01a: invokedynamic W (Ljava/lang/Object;JJ)La/t; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01f: putfield a/qh.N6 La/t;
      // 022: istore 7
      // 024: lload 2
      // 025: getstatic a/qh.NL J
      // 028: land
      // 029: lconst_0
      // 02a: iload 7
      // 02c: ifne 10e
      // 02f: lcmp
      // 030: ifeq 0f7
      // 033: goto 041
      // 036: ldc2_w 4024725277411388252
      // 039: lload 5
      // 03b: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: athrow
      // 041: aload 1
      // 042: ldc2_w 4021503050495497759
      // 045: lload 5
      // 047: invokedynamic o (JJ)La/Ko; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: ldc2_w 4021205209569627269
      // 04f: lload 5
      // 051: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;JJ)La/tG; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: ldc2_w 4022225273118244500
      // 059: lload 5
      // 05b: invokedynamic o (JJ)La/tG; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: invokestatic java/util/Objects.requireNonNullElse (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 063: checkcast a/tG
      // 066: astore 8
      // 068: iload 7
      // 06a: aload 4
      // 06c: aload 8
      // 06e: aload 1
      // 06f: ldc2_w 4021507041809182818
      // 072: lload 5
      // 074: invokedynamic o (JJ)La/Ko; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: aload 4
      // 07b: aload 8
      // 07d: ldc2_w 4023410405163123157
      // 080: lload 5
      // 082: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: ldc2_w 4024131100193202560
      // 08a: lload 5
      // 08c: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;FJJ)F bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: ldc2_w 4022564562061981080
      // 094: lload 5
      // 096: invokedynamic o (JJ)La/fQ; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: bipush 0
      // 09c: aload 1
      // 09d: ldc2_w 4022197936905320171
      // 0a0: lload 5
      // 0a2: invokedynamic o (JJ)La/Ko; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: bipush 0
      // 0a8: ldc2_w 4020855236773992307
      // 0ab: lload 5
      // 0ad: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;IJJ)I bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: ldc2_w 4023752846245952396
      // 0b5: lload 5
      // 0b7: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;FLjava/lang/Object;ZIJJ)La/a1; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: astore 9
      // 0be: ifne 0ec
      // 0c1: aload 9
      // 0c3: aload 0
      // 0c4: getfield a/qh.Nw La/a1;
      // 0c7: if_acmpeq 0f7
      // 0ca: goto 0d8
      // 0cd: ldc2_w 4024725277411388252
      // 0d0: lload 5
      // 0d2: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: athrow
      // 0d8: aload 0
      // 0d9: aload 9
      // 0db: putfield a/qh.Nw La/a1;
      // 0de: goto 0ec
      // 0e1: ldc2_w 4024725277411388252
      // 0e4: lload 5
      // 0e6: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: athrow
      // 0ec: aload 0
      // 0ed: ldc2_w 4024667603657493966
      // 0f0: lload 5
      // 0f2: invokedynamic W (Ljava/lang/Object;JJ)V bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: lload 2
      // 0f8: ldc2_w 4024840628606047508
      // 0fb: lload 5
      // 0fd: invokedynamic o (JJ)La/Ko; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: ldc2_w 4021645717010521072
      // 105: lload 5
      // 107: invokedynamic W (Ljava/lang/Object;JJ)J bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: land
      // 10d: lconst_0
      // 10e: lcmp
      // 10f: ifeq 159
      // 112: aload 0
      // 113: aload 0
      // 114: ldc2_w 4024840628606047508
      // 117: lload 5
      // 119: invokedynamic o (JJ)La/Ko; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: aload 1
      // 11f: ldc2_w 4024840628606047508
      // 122: lload 5
      // 124: invokedynamic o (JJ)La/Ko; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: ldc2_w 4024559519137937067
      // 12c: lload 5
      // 12e: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;JJ)La/IO; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: getstatic a/qh.Nz La/IO;
      // 136: invokestatic java/util/Objects.requireNonNullElse (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 139: checkcast a/IO
      // 13c: aload 4
      // 13e: ldc2_w 4020786371489789751
      // 141: lload 5
      // 143: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: putfield a/qh.N7 La/Is;
      // 14b: goto 159
      // 14e: ldc2_w 4024725277411388252
      // 151: lload 5
      // 153: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: athrow
      // 159: return
      // try (14 -> 22): 23 a/Pl
      // try (71 -> 76): 77 a/Pl
      // try (72 -> 84): 85 a/Pl
      // try (102 -> 124): 125 a/Pl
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
      // 000: getstatic a/qh.ab J
      // 003: ldc2_w 73774985458228
      // 006: lxor
      // 007: lstore 5
      // 009: lload 5
      // 00b: dup2
      // 00c: ldc2_w 35556330864299
      // 00f: lxor
      // 010: lstore 7
      // 012: dup2
      // 013: ldc2_w 19427219015986
      // 016: lxor
      // 017: lstore 9
      // 019: pop2
      // 01a: ldc2_w -9071968468632809307
      // 01d: lload 5
      // 01f: invokedynamic Ø (JJ)I bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: istore 11
      // 026: iload 11
      // 028: aload 0
      // 029: getfield a/qh.Nw La/a1;
      // 02c: astore 12
      // 02e: ifeq 079
      // 031: aload 0
      // 032: lload 7
      // 034: bipush 1
      // 035: anewarray 171
      // 038: dup_x2
      // 039: dup_x2
      // 03a: pop
      // 03b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 03e: bipush 0
      // 03f: swap
      // 040: aastore
      // 041: ldc2_w -9077789384385274054
      // 044: lload 5
      // 046: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: aload 12
      // 04d: ifnonnull 07a
      // 050: goto 05e
      // 053: ldc2_w -9075606173771456886
      // 056: lload 5
      // 058: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: athrow
      // 05e: aload 0
      // 05f: fconst_0
      // 060: fconst_0
      // 061: ldc2_w -9075280541062451826
      // 064: lload 5
      // 066: invokedynamic W (Ljava/lang/Object;FFJJ)V bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: goto 079
      // 06e: ldc2_w -9075606173771456886
      // 071: lload 5
      // 073: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: athrow
      // 079: return
      // 07a: fconst_0
      // 07b: fstore 13
      // 07d: fconst_0
      // 07e: fstore 14
      // 080: fconst_0
      // 081: fstore 15
      // 083: bipush 0
      // 084: istore 16
      // 086: iload 16
      // 088: aload 0
      // 089: getfield a/qh.NY I
      // 08c: if_icmpge 137
      // 08f: aload 0
      // 090: getfield a/qh.Ns [La/CEf;
      // 093: iload 16
      // 095: aaload
      // 096: astore 17
      // 098: iload 11
      // 09a: aload 17
      // 09c: aload 0
      // 09d: getfield a/qh.NX [C
      // 0a0: iload 16
      // 0a2: caload
      // 0a3: aload 0
      // 0a4: getfield a/qh.N1 [C
      // 0a7: iload 16
      // 0a9: caload
      // 0aa: lload 9
      // 0ac: dup2_x1
      // 0ad: pop2
      // 0ae: aload 12
      // 0b0: bipush 4
      // 0b1: anewarray 171
      // 0b4: dup_x1
      // 0b5: swap
      // 0b6: bipush 3
      // 0b7: swap
      // 0b8: aastore
      // 0b9: dup_x1
      // 0ba: swap
      // 0bb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0be: bipush 2
      // 0bf: swap
      // 0c0: aastore
      // 0c1: dup_x2
      // 0c2: dup_x2
      // 0c3: pop
      // 0c4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c7: bipush 1
      // 0c8: swap
      // 0c9: aastore
      // 0ca: dup_x1
      // 0cb: swap
      // 0cc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0cf: bipush 0
      // 0d0: swap
      // 0d1: aastore
      // 0d2: ldc2_w -9071656269458856950
      // 0d5: lload 5
      // 0d7: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: ifeq 161
      // 0df: fload 13
      // 0e1: aload 17
      // 0e3: ldc2_w -9070357247607605731
      // 0e6: lload 5
      // 0e8: invokedynamic l (Ljava/lang/Object;JJ)La/gP; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: ldc2_w -9077154057125174399
      // 0f0: lload 5
      // 0f2: invokedynamic W (Ljava/lang/Object;JJ)F bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: fadd
      // 0f8: fstore 13
      // 0fa: iload 11
      // 0fc: fload 14
      // 0fe: aload 17
      // 100: ldc2_w -9070357247607605731
      // 103: lload 5
      // 105: invokedynamic l (Ljava/lang/Object;JJ)La/gP; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: ldc2_w -9077456283159303020
      // 10d: lload 5
      // 10f: invokedynamic W (Ljava/lang/Object;JJ)F bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: invokestatic java/lang/Math.max (FF)F
      // 117: fstore 14
      // 119: aload 17
      // 11b: ldc2_w -9070357247607605731
      // 11e: lload 5
      // 120: invokedynamic l (Ljava/lang/Object;JJ)La/gP; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: ldc2_w -9077526260556419812
      // 128: lload 5
      // 12a: invokedynamic W (Ljava/lang/Object;JJ)F bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: fstore 15
      // 131: iinc 16 1
      // 134: ifne 086
      // 137: aload 0
      // 138: fload 13
      // 13a: fload 14
      // 13c: ldc2_w -9075280541062451826
      // 13f: lload 5
      // 141: invokedynamic W (Ljava/lang/Object;FFJJ)V bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: aload 0
      // 147: fload 15
      // 149: ldc2_w -9078336679818806977
      // 14c: lload 5
      // 14e: invokedynamic W (Ljava/lang/Object;FJJ)V bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: aload 0
      // 154: fload 13
      // 156: fload 2
      // 157: ldc2_w -9071849076726660652
      // 15a: lload 5
      // 15c: invokedynamic W (Ljava/lang/Object;FFJJ)V bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: return
      // try (22 -> 39): 40 a/Pl
      // try (23 -> 50): 51 a/Pl
   }

   @Override
   protected int W() {
      return 0;
   }

   @Override
   public long G() {
      return N4;
   }

   @Override
   public void i(cJ param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/qh.ab J
      // 03: ldc2_w 92926899455049
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -5447530392102596208
      // 0b: lload 2
      // 0c: invokedynamic Ø (JJ)I bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 1
      // 12: ldc2_w -5440749852853163082
      // 15: lload 2
      // 16: invokedynamic W (Ljava/lang/Object;JJ)La/f; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 5
      // 1d: istore 4
      // 1f: aload 5
      // 21: iload 4
      // 23: ifne 47
      // 26: ifnull 6b
      // 29: goto 36
      // 2c: ldc2_w -5444306762815854345
      // 2f: lload 2
      // 30: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: getfield a/qh.Nd La/f;
      // 3a: goto 47
      // 3d: ldc2_w -5444306762815854345
      // 40: lload 2
      // 41: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: iload 4
      // 49: ifne 5e
      // 4c: ifnull 6b
      // 4f: goto 5c
      // 52: ldc2_w -5444306762815854345
      // 55: lload 2
      // 56: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: aload 5
      // 5e: aload 0
      // 5f: getfield a/qh.NF La/lv;
      // 62: ldc2_w -5442456514280499305
      // 65: lload 2
      // 66: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: return
      // try (13 -> 17): 18 a/Pl
      // try (16 -> 24): 25 a/Pl
      // try (29 -> 32): 33 a/Pl
   }

   private void P(Object[] param1) {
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
      // 00c: getstatic a/qh.ab J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 23096815770827
      // 017: lxor
      // 018: lstore 4
      // 01a: dup2
      // 01b: ldc2_w 64878116737811
      // 01e: lxor
      // 01f: lstore 6
      // 021: pop2
      // 022: aload 0
      // 023: getfield a/qh.Np La/Mo;
      // 026: ldc2_w 5517912262459909394
      // 029: lload 2
      // 02a: invokedynamic W (Ljava/lang/Object;JJ)I bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: istore 9
      // 031: aload 0
      // 032: getfield a/qh.Ng La/Mo;
      // 035: ldc2_w 5517912262459909394
      // 038: lload 2
      // 039: invokedynamic W (Ljava/lang/Object;JJ)I bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: i2l
      // 03f: bipush 1
      // 040: sipush 22571
      // 043: ldc2_w 129573123916948464
      // 046: lload 2
      // 047: lxor
      // 048: invokedynamic u (IJ)I bsm=a/qh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: invokestatic java/lang/Math.clamp (JII)I
      // 050: istore 10
      // 052: ldc2_w 5517008043652180326
      // 055: lload 2
      // 056: invokedynamic Ø (JJ)I bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: aload 0
      // 05c: getfield a/qh.Nj Ljava/lang/StringBuilder;
      // 05f: bipush 0
      // 060: invokevirtual java/lang/StringBuilder.setLength (I)V
      // 063: istore 8
      // 065: aload 0
      // 066: getfield a/qh.Nj Ljava/lang/StringBuilder;
      // 069: iload 9
      // 06b: i2l
      // 06c: invokestatic java/lang/Math.abs (J)J
      // 06f: invokevirtual java/lang/StringBuilder.append (J)Ljava/lang/StringBuilder;
      // 072: pop
      // 073: aload 0
      // 074: getfield a/qh.Nj Ljava/lang/StringBuilder;
      // 077: invokevirtual java/lang/StringBuilder.length ()I
      // 07a: iload 10
      // 07c: if_icmpge 0b2
      // 07f: aload 0
      // 080: getfield a/qh.Nj Ljava/lang/StringBuilder;
      // 083: bipush 0
      // 084: sipush 15421
      // 087: ldc2_w 8585698202179209186
      // 08a: lload 2
      // 08b: lxor
      // 08c: invokedynamic u (IJ)I bsm=a/qh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: invokevirtual java/lang/StringBuilder.insert (IC)Ljava/lang/StringBuilder;
      // 094: iload 8
      // 096: ifne 0f0
      // 099: pop
      // 09a: iload 8
      // 09c: ifeq 073
      // 09f: lload 2
      // 0a0: lconst_0
      // 0a1: lcmp
      // 0a2: iflt 07f
      // 0a5: goto 0b2
      // 0a8: ldc2_w 5514602448315109377
      // 0ab: lload 2
      // 0ac: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: athrow
      // 0b2: iload 9
      // 0b4: iload 8
      // 0b6: ifne 0f3
      // 0b9: ifge 0ec
      // 0bc: goto 0c9
      // 0bf: ldc2_w 5514602448315109377
      // 0c2: lload 2
      // 0c3: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: athrow
      // 0c9: aload 0
      // 0ca: getfield a/qh.Nj Ljava/lang/StringBuilder;
      // 0cd: bipush 0
      // 0ce: sipush 31769
      // 0d1: ldc2_w 6330273545238202307
      // 0d4: lload 2
      // 0d5: lxor
      // 0d6: invokedynamic u (IJ)I bsm=a/qh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: invokevirtual java/lang/StringBuilder.insert (IC)Ljava/lang/StringBuilder;
      // 0de: pop
      // 0df: goto 0ec
      // 0e2: ldc2_w 5514602448315109377
      // 0e5: lload 2
      // 0e6: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: athrow
      // 0ec: aload 0
      // 0ed: getfield a/qh.Nj Ljava/lang/StringBuilder;
      // 0f0: invokevirtual java/lang/StringBuilder.length ()I
      // 0f3: istore 11
      // 0f5: aload 0
      // 0f6: ldc2_w 5514872020095654039
      // 0f9: lload 2
      // 0fa: invokedynamic W (Ljava/lang/Object;JJ)La/f; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: astore 12
      // 101: aload 12
      // 103: ldc2_w -543075223729401345
      // 106: lload 2
      // 107: lcmp
      // 108: ifge 122
      // 10b: iload 8
      // 10d: ifne 122
      // 110: ifnull 143
      // 113: goto 120
      // 116: ldc2_w 5514602448315109377
      // 119: lload 2
      // 11a: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: athrow
      // 120: aload 12
      // 122: ldc2_w 5514258995729920902
      // 125: lload 2
      // 126: invokedynamic W (Ljava/lang/Object;JJ)Z bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: iload 8
      // 12d: ifne 144
      // 130: ifeq 143
      // 133: goto 140
      // 136: ldc2_w 5514602448315109377
      // 139: lload 2
      // 13a: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: athrow
      // 140: aconst_null
      // 141: astore 12
      // 143: bipush 0
      // 144: istore 13
      // 146: iload 13
      // 148: aload 0
      // 149: getfield a/qh.NY I
      // 14c: if_icmpge 1bf
      // 14f: aload 0
      // 150: lconst_0
      // 151: lload 2
      // 152: lcmp
      // 153: ifge 1d2
      // 156: iload 8
      // 158: ifne 1d2
      // 15b: iload 8
      // 15d: ifne 191
      // 160: goto 16d
      // 163: ldc2_w 5514602448315109377
      // 166: lload 2
      // 167: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: athrow
      // 16d: getfield a/qh.NX [C
      // 170: iload 13
      // 172: caload
      // 173: ifne 1bf
      // 176: goto 183
      // 179: ldc2_w 5514602448315109377
      // 17c: lload 2
      // 17d: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: athrow
      // 183: aload 0
      // 184: goto 191
      // 187: ldc2_w 5514602448315109377
      // 18a: lload 2
      // 18b: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: athrow
      // 191: getfield a/qh.Nf [F
      // 194: iload 13
      // 196: faload
      // 197: fconst_1
      // 198: fcmpl
      // 199: ldc2_w -6020611692584419845
      // 19c: lload 2
      // 19d: lcmp
      // 19e: ifge 1a9
      // 1a1: ifne 1bf
      // 1a4: iinc 13 1
      // 1a7: iload 8
      // 1a9: ifeq 146
      // 1ac: lload 2
      // 1ad: lconst_1
      // 1ae: lcmp
      // 1af: ifle 201
      // 1b2: goto 1bf
      // 1b5: ldc2_w 5514602448315109377
      // 1b8: lload 2
      // 1b9: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: athrow
      // 1bf: aload 12
      // 1c1: ifnull 1f2
      // 1c4: aload 0
      // 1c5: goto 1d2
      // 1c8: ldc2_w 5514602448315109377
      // 1cb: lload 2
      // 1cc: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: athrow
      // 1d2: getfield a/qh.N8 Z
      // 1d5: iload 8
      // 1d7: ldc2_w -7808821553683199081
      // 1da: lload 2
      // 1db: lcmp
      // 1dc: ifge 20a
      // 1df: ifne 203
      // 1e2: ifne 201
      // 1e5: goto 1f2
      // 1e8: ldc2_w 5514602448315109377
      // 1eb: lload 2
      // 1ec: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: athrow
      // 1f2: iload 11
      // 1f4: goto 20d
      // 1f7: ldc2_w 5514602448315109377
      // 1fa: lload 2
      // 1fb: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 200: athrow
      // 201: iload 11
      // 203: aload 0
      // 204: getfield a/qh.NY I
      // 207: iload 13
      // 209: isub
      // 20a: invokestatic java/lang/Math.max (II)I
      // 20d: istore 14
      // 20f: iload 14
      // 211: iload 8
      // 213: lconst_1
      // 214: lload 2
      // 215: lcmp
      // 216: ifgt 220
      // 219: ifne 26d
      // 21c: aload 0
      // 21d: getfield a/qh.NY I
      // 220: lload 2
      // 221: lconst_0
      // 222: lcmp
      // 223: iflt 26c
      // 226: if_icmpeq 266
      // 229: goto 236
      // 22c: ldc2_w 5514602448315109377
      // 22f: lload 2
      // 230: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 235: athrow
      // 236: aload 0
      // 237: iload 14
      // 239: lload 4
      // 23b: bipush 2
      // 23c: anewarray 171
      // 23f: dup_x2
      // 240: dup_x2
      // 241: pop
      // 242: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 245: bipush 1
      // 246: swap
      // 247: aastore
      // 248: dup_x1
      // 249: swap
      // 24a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 24d: bipush 0
      // 24e: swap
      // 24f: aastore
      // 250: ldc2_w 5514985220900921603
      // 253: lload 2
      // 254: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 259: goto 266
      // 25c: ldc2_w 5514602448315109377
      // 25f: lload 2
      // 260: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 265: athrow
      // 266: aload 0
      // 267: getfield a/qh.NY I
      // 26a: iload 11
      // 26c: isub
      // 26d: istore 15
      // 26f: bipush 0
      // 270: istore 16
      // 272: iload 16
      // 274: aload 0
      // 275: getfield a/qh.NY I
      // 278: if_icmpge 35f
      // 27b: iload 8
      // 27d: lconst_1
      // 27e: lload 2
      // 27f: lcmp
      // 280: ifge 288
      // 283: ifne 376
      // 286: iload 16
      // 288: iload 8
      // 28a: ifne 2ba
      // 28d: goto 29a
      // 290: ldc2_w 5514602448315109377
      // 293: lload 2
      // 294: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 299: athrow
      // 29a: iload 15
      // 29c: if_icmpge 2bd
      // 29f: goto 2ac
      // 2a2: ldc2_w 5514602448315109377
      // 2a5: lload 2
      // 2a6: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ab: athrow
      // 2ac: bipush 0
      // 2ad: goto 2ba
      // 2b0: ldc2_w 5514602448315109377
      // 2b3: lload 2
      // 2b4: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b9: athrow
      // 2ba: goto 2c9
      // 2bd: aload 0
      // 2be: getfield a/qh.Nj Ljava/lang/StringBuilder;
      // 2c1: iload 16
      // 2c3: iload 15
      // 2c5: isub
      // 2c6: invokevirtual java/lang/StringBuilder.charAt (I)C
      // 2c9: istore 17
      // 2cb: ldc2_w 2314306362607857050
      // 2ce: lload 2
      // 2cf: lcmp
      // 2d0: ifle 2d8
      // 2d3: iload 8
      // 2d5: ifne 32d
      // 2d8: iload 17
      // 2da: aload 0
      // 2db: getfield a/qh.NX [C
      // 2de: iload 16
      // 2e0: caload
      // 2e1: if_icmpne 309
      // 2e4: goto 2f1
      // 2e7: ldc2_w 5514602448315109377
      // 2ea: lload 2
      // 2eb: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f0: athrow
      // 2f1: iload 8
      // 2f3: lconst_0
      // 2f4: lload 2
      // 2f5: lcmp
      // 2f6: ifge 35c
      // 2f9: ifeq 357
      // 2fc: goto 309
      // 2ff: ldc2_w 5514602448315109377
      // 302: lload 2
      // 303: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 308: athrow
      // 309: aload 0
      // 30a: getfield a/qh.N1 [C
      // 30d: iload 16
      // 30f: aload 0
      // 310: getfield a/qh.NX [C
      // 313: iload 16
      // 315: caload
      // 316: castore
      // 317: aload 0
      // 318: getfield a/qh.NX [C
      // 31b: iload 16
      // 31d: iload 17
      // 31f: castore
      // 320: goto 32d
      // 323: ldc2_w 5514602448315109377
      // 326: lload 2
      // 327: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32c: athrow
      // 32d: aload 0
      // 32e: iload 16
      // 330: aload 12
      // 332: lload 6
      // 334: bipush 3
      // 335: anewarray 171
      // 338: dup_x2
      // 339: dup_x2
      // 33a: pop
      // 33b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 33e: bipush 2
      // 33f: swap
      // 340: aastore
      // 341: dup_x1
      // 342: swap
      // 343: bipush 1
      // 344: swap
      // 345: aastore
      // 346: dup_x1
      // 347: swap
      // 348: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 34b: bipush 0
      // 34c: swap
      // 34d: aastore
      // 34e: ldc2_w 5515767456641518332
      // 351: lload 2
      // 352: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 357: iinc 16 1
      // 35a: iload 8
      // 35c: ifeq 272
      // 35f: lconst_0
      // 360: lload 2
      // 361: lcmp
      // 362: ifgt 27b
      // 365: aload 0
      // 366: sipush 31853
      // 369: ldc2_w 3235363494597969844
      // 36c: lload 2
      // 36d: lxor
      // 36e: invokedynamic u (IJ)I bsm=a/qh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 373: putfield a/qh.N8 Z
      // 376: return
      // try (62 -> 76): 81 a/Pl
      // try (85 -> 89): 90 a/Pl
      // try (88 -> 104): 105 a/Pl
      // try (118 -> 126): 127 a/Pl
      // try (132 -> 138): 139 a/Pl
      // try (151 -> 160): 161 a/Pl
      // try (158 -> 169): 170 a/Pl
      // try (165 -> 175): 176 a/Pl
      // try (180 -> 193): 198 a/Pl
      // try (202 -> 205): 206 a/Pl
      // try (210 -> 218): 219 a/Pl
      // try (217 -> 225): 225 a/Pl
      // try (236 -> 250): 251 a/Pl
      // try (243 -> 276): 277 a/Pl
      // try (292 -> 301): 302 a/Pl
      // try (298 -> 308): 309 a/Pl
      // try (306 -> 314): 315 a/Pl
      // try (331 -> 339): 340 a/Pl
      // try (333 -> 350): 351 a/Pl
      // try (344 -> 368): 369 a/Pl
   }

   private void d(Object[] param1) {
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
      // 04: checkcast a/f
      // 07: astore 2
      // 08: dup
      // 09: bipush 2
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 3
      // 12: dup
      // 13: bipush 0
      // 14: aaload
      // 15: checkcast java/lang/Integer
      // 18: invokevirtual java/lang/Integer.intValue ()I
      // 1b: istore 5
      // 1d: pop
      // 1e: getstatic a/qh.ab J
      // 21: lload 3
      // 22: lxor
      // 23: lstore 3
      // 24: lload 3
      // 25: dup2
      // 26: ldc2_w 130654261258937
      // 29: lxor
      // 2a: lstore 6
      // 2c: pop2
      // 2d: ldc2_w -1178967619367155115
      // 30: lload 3
      // 31: invokedynamic Ø (JJ)I bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: istore 8
      // 38: aload 2
      // 39: ifnonnull 4f
      // 3c: aload 0
      // 3d: getfield a/qh.Nf [F
      // 40: iload 5
      // 42: fconst_1
      // 43: fastore
      // 44: return
      // 45: ldc2_w -1174063936314477774
      // 48: lload 3
      // 49: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: aload 0
      // 50: iload 8
      // 52: ifne cb
      // 55: getfield a/qh.N8 Z
      // 58: ifne ca
      // 5b: goto 68
      // 5e: ldc2_w -1174063936314477774
      // 61: lload 3
      // 62: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: aload 0
      // 69: getfield a/qh.Nf [F
      // 6c: iload 5
      // 6e: aload 0
      // 6f: ldc2_w 1996502913527598112
      // 72: lload 3
      // 73: lcmp
      // 74: ifle b3
      // 77: iload 8
      // 79: ifne b3
      // 7c: goto 89
      // 7f: ldc2_w -1174063936314477774
      // 82: lload 3
      // 83: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: athrow
      // 89: getfield a/qh.Nb La/M8;
      // 8c: ldc2_w -1172432205686640872
      // 8f: lload 3
      // 90: invokedynamic W (Ljava/lang/Object;JJ)Z bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: ifeq c7
      // 98: goto a5
      // 9b: ldc2_w -1174063936314477774
      // 9e: lload 3
      // 9f: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: athrow
      // a5: aload 0
      // a6: goto b3
      // a9: ldc2_w -1174063936314477774
      // ac: lload 3
      // ad: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2: athrow
      // b3: getfield a/qh.NS Z
      // b6: ifne c7
      // b9: fconst_0
      // ba: goto c8
      // bd: ldc2_w -1174063936314477774
      // c0: lload 3
      // c1: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c6: athrow
      // c7: fconst_1
      // c8: fastore
      // c9: return
      // ca: aload 0
      // cb: lload 6
      // cd: iload 5
      // cf: aload 2
      // d0: bipush 3
      // d1: anewarray 171
      // d4: dup_x1
      // d5: swap
      // d6: bipush 2
      // d7: swap
      // d8: aastore
      // d9: dup_x1
      // da: swap
      // db: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // de: bipush 1
      // df: swap
      // e0: aastore
      // e1: dup_x2
      // e2: dup_x2
      // e3: pop
      // e4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // e7: bipush 0
      // e8: swap
      // e9: aastore
      // ea: ldc2_w -1172011220100275147
      // ed: lload 3
      // ee: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f3: return
      // try (33 -> 41): 41 a/Pl
      // try (45 -> 50): 51 a/Pl
      // try (48 -> 65): 66 a/Pl
      // try (55 -> 75): 76 a/Pl
      // try (70 -> 81): 82 a/Pl
      // try (86 -> 90): 90 a/Pl
   }

   private void Q(Object[] param1) {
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
      // 00c: getstatic a/qh.ab J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 32065270492768
      // 017: lxor
      // 018: lstore 4
      // 01a: pop2
      // 01b: ldc2_w -1479269661066348092
      // 01e: lload 2
      // 01f: invokedynamic Ø (JJ)I bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: aload 0
      // 025: ldc2_w -1485475702711877763
      // 028: lload 2
      // 029: invokedynamic W (Ljava/lang/Object;JJ)La/f; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: astore 7
      // 030: istore 6
      // 032: bipush 0
      // 033: istore 8
      // 035: bipush 0
      // 036: istore 9
      // 038: iload 9
      // 03a: aload 0
      // 03b: getfield a/qh.NY I
      // 03e: if_icmpge 0a5
      // 041: aload 0
      // 042: iload 6
      // 044: ifeq 08b
      // 047: getfield a/qh.Nf [F
      // 04a: lconst_1
      // 04b: lload 2
      // 04c: lcmp
      // 04d: ifge 12a
      // 050: iload 6
      // 052: ifeq 12a
      // 055: goto 062
      // 058: ldc2_w -1482378139777959957
      // 05b: lload 2
      // 05c: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: athrow
      // 062: iload 9
      // 064: faload
      // 065: fconst_0
      // 066: fcmpl
      // 067: lconst_0
      // 068: lload 2
      // 069: lcmp
      // 06a: ifge 0a2
      // 06d: ifne 09d
      // 070: goto 07d
      // 073: ldc2_w -1482378139777959957
      // 076: lload 2
      // 077: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: athrow
      // 07d: aload 0
      // 07e: goto 08b
      // 081: ldc2_w -1482378139777959957
      // 084: lload 2
      // 085: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: athrow
      // 08b: getfield a/qh.NM [La/Le;
      // 08e: iload 9
      // 090: aaload
      // 091: ifnonnull 09d
      // 094: iload 8
      // 096: bipush 1
      // 097: iload 9
      // 099: ishl
      // 09a: ior
      // 09b: istore 8
      // 09d: iinc 9 1
      // 0a0: iload 6
      // 0a2: ifne 038
      // 0a5: lconst_1
      // 0a6: lload 2
      // 0a7: lcmp
      // 0a8: ifge 041
      // 0ab: bipush 0
      // 0ac: istore 9
      // 0ae: iload 9
      // 0b0: aload 0
      // 0b1: getfield a/qh.NY I
      // 0b4: if_icmpge 17a
      // 0b7: iload 8
      // 0b9: lconst_0
      // 0ba: lload 2
      // 0bb: lcmp
      // 0bc: ifge 0c9
      // 0bf: bipush 1
      // 0c0: iload 9
      // 0c2: ishl
      // 0c3: iand
      // 0c4: ifne 0df
      // 0c7: iload 6
      // 0c9: lload 2
      // 0ca: lconst_0
      // 0cb: lcmp
      // 0cc: ifle 177
      // 0cf: ifne 172
      // 0d2: goto 0df
      // 0d5: ldc2_w -1482378139777959957
      // 0d8: lload 2
      // 0d9: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: athrow
      // 0df: aload 7
      // 0e1: lload 2
      // 0e2: ldc2_w 3244055601326316636
      // 0e5: lcmp
      // 0e6: ifgt 10d
      // 0e9: iload 6
      // 0eb: ifeq 10d
      // 0ee: goto 0fb
      // 0f1: ldc2_w -1482378139777959957
      // 0f4: lload 2
      // 0f5: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: athrow
      // 0fb: ifnull 119
      // 0fe: goto 10b
      // 101: ldc2_w -1482378139777959957
      // 104: lload 2
      // 105: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: athrow
      // 10b: aload 7
      // 10d: ldc2_w -1482581422436559764
      // 110: lload 2
      // 111: invokedynamic W (Ljava/lang/Object;JJ)Z bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: ifeq 13b
      // 119: aload 0
      // 11a: getfield a/qh.Nf [F
      // 11d: goto 12a
      // 120: ldc2_w -1482378139777959957
      // 123: lload 2
      // 124: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: athrow
      // 12a: iload 9
      // 12c: fconst_1
      // 12d: fastore
      // 12e: lload 2
      // 12f: ldc2_w 726938776598258
      // 132: lcmp
      // 133: ifge 175
      // 136: iload 6
      // 138: ifne 172
      // 13b: aload 0
      // 13c: lload 4
      // 13e: iload 9
      // 140: aload 7
      // 142: bipush 3
      // 143: anewarray 171
      // 146: dup_x1
      // 147: swap
      // 148: bipush 2
      // 149: swap
      // 14a: aastore
      // 14b: dup_x1
      // 14c: swap
      // 14d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 150: bipush 1
      // 151: swap
      // 152: aastore
      // 153: dup_x2
      // 154: dup_x2
      // 155: pop
      // 156: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 159: bipush 0
      // 15a: swap
      // 15b: aastore
      // 15c: ldc2_w -1484703549907754772
      // 15f: lload 2
      // 160: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: goto 172
      // 168: ldc2_w -1482378139777959957
      // 16b: lload 2
      // 16c: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: athrow
      // 172: iinc 9 1
      // 175: iload 6
      // 177: ifne 0ae
      // 17a: lconst_1
      // 17b: lload 2
      // 17c: lcmp
      // 17d: ifgt 0b7
      // 180: return
      // try (35 -> 45): 46 a/Pl
      // try (38 -> 59): 60 a/Pl
      // try (50 -> 65): 66 a/Pl
      // try (93 -> 109): 110 a/Pl
      // try (103 -> 121): 122 a/Pl
      // try (114 -> 127): 128 a/Pl
      // try (133 -> 139): 140 a/Pl
      // try (144 -> 180): 181 a/Pl
   }

   private void s(Object[] param1) {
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
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 2
      // 015: dup
      // 016: bipush 2
      // 017: aaload
      // 018: checkcast a/f
      // 01b: astore 5
      // 01d: pop
      // 01e: getstatic a/qh.ab J
      // 021: lload 3
      // 022: lxor
      // 023: lstore 3
      // 024: lload 3
      // 025: dup2
      // 026: ldc2_w 122455520425023
      // 029: lxor
      // 02a: lstore 6
      // 02c: dup2
      // 02d: ldc2_w 86674832620014
      // 030: lxor
      // 031: lstore 8
      // 033: pop2
      // 034: ldc2_w -776285720303972148
      // 037: lload 3
      // 038: invokedynamic Ø (JJ)I bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: istore 10
      // 03f: aload 0
      // 040: iload 10
      // 042: ifne 087
      // 045: getfield a/qh.Nd La/f;
      // 048: aload 5
      // 04a: if_acmpeq 086
      // 04d: goto 05a
      // 050: ldc2_w -779826009508877909
      // 053: lload 3
      // 054: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: athrow
      // 05a: aload 0
      // 05b: lload 6
      // 05d: bipush 1
      // 05e: anewarray 171
      // 061: dup_x2
      // 062: dup_x2
      // 063: pop
      // 064: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 067: bipush 0
      // 068: swap
      // 069: aastore
      // 06a: ldc2_w -783408446554901891
      // 06d: lload 3
      // 06e: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: aload 0
      // 074: aload 5
      // 076: putfield a/qh.Nd La/f;
      // 079: goto 086
      // 07c: ldc2_w -779826009508877909
      // 07f: lload 3
      // 080: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: athrow
      // 086: aload 0
      // 087: getfield a/qh.NM [La/Le;
      // 08a: iload 2
      // 08b: aaload
      // 08c: astore 11
      // 08e: iload 10
      // 090: ifne 12f
      // 093: aload 11
      // 095: lload 3
      // 096: lconst_1
      // 097: lcmp
      // 098: ifle 0ec
      // 09b: ifnonnull 0de
      // 09e: goto 0ab
      // 0a1: ldc2_w -779826009508877909
      // 0a4: lload 3
      // 0a5: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: athrow
      // 0ab: aload 5
      // 0ad: ldc2_w -782152179493665602
      // 0b0: lload 3
      // 0b1: invokedynamic W (Ljava/lang/Object;JJ)La/A1; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: fconst_0
      // 0b7: ldc2_w -783266511765038971
      // 0ba: lload 3
      // 0bb: invokedynamic o (JJ)La/MH; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: aload 5
      // 0c2: ldc2_w -783508186678383941
      // 0c5: lload 3
      // 0c6: invokedynamic W (Ljava/lang/Object;JJ)La/vZ; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: ldc2_w -782935281867575333
      // 0ce: lload 3
      // 0cf: invokedynamic Ø (Ljava/lang/Object;FLjava/lang/Object;Ljava/lang/Object;JJ)La/Le; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: astore 11
      // 0d6: aload 0
      // 0d7: getfield a/qh.NM [La/Le;
      // 0da: iload 2
      // 0db: aload 11
      // 0dd: aastore
      // 0de: aload 11
      // 0e0: fconst_0
      // 0e1: ldc2_w -780130327936480042
      // 0e4: lload 3
      // 0e5: invokedynamic W (Ljava/lang/Object;FJJ)V bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: aload 11
      // 0ec: fconst_1
      // 0ed: aload 0
      // 0ee: lload 8
      // 0f0: bipush 1
      // 0f1: anewarray 171
      // 0f4: dup_x2
      // 0f5: dup_x2
      // 0f6: pop
      // 0f7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fa: bipush 0
      // 0fb: swap
      // 0fc: aastore
      // 0fd: ldc2_w -783478300962239169
      // 100: lload 3
      // 101: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;JJ)La/t; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: ldc2_w -782723026488572628
      // 109: lload 3
      // 10a: invokedynamic W (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: aload 0
      // 110: getfield a/qh.Nf [F
      // 113: iload 2
      // 114: aload 11
      // 116: ldc2_w -779589358791138662
      // 119: lload 3
      // 11a: invokedynamic W (Ljava/lang/Object;JJ)F bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: fastore
      // 120: aload 5
      // 122: aload 0
      // 123: getfield a/qh.NF La/lv;
      // 126: ldc2_w -782239735735478581
      // 129: lload 3
      // 12a: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: return
      // try (37 -> 43): 44 a/Pl
      // try (40 -> 65): 66 a/Pl
      // try (75 -> 83): 84 a/Pl
   }

   private void V(Object[] param1) {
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
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 2
      // 015: pop
      // 016: getstatic a/qh.ab J
      // 019: lload 3
      // 01a: lxor
      // 01b: lstore 3
      // 01c: ldc2_w 2340562504470168973
      // 01f: lload 3
      // 020: invokedynamic Ø (JJ)I bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 025: iload 2
      // 026: aload 0
      // 027: getfield a/qh.NY I
      // 02a: isub
      // 02b: istore 6
      // 02d: istore 5
      // 02f: iload 6
      // 031: iload 5
      // 033: ifne 114
      // 036: ifle 106
      // 039: goto 046
      // 03c: ldc2_w 2336467784898526442
      // 03f: lload 3
      // 040: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: athrow
      // 046: aload 0
      // 047: getfield a/qh.NY I
      // 04a: bipush 1
      // 04b: isub
      // 04c: istore 7
      // 04e: iload 7
      // 050: iflt 09e
      // 053: aload 0
      // 054: iload 7
      // 056: iload 7
      // 058: iload 6
      // 05a: iadd
      // 05b: bipush 2
      // 05c: anewarray 171
      // 05f: dup_x1
      // 060: swap
      // 061: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 064: bipush 1
      // 065: swap
      // 066: aastore
      // 067: dup_x1
      // 068: swap
      // 069: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 06c: bipush 0
      // 06d: swap
      // 06e: aastore
      // 06f: ldc2_w 2334228577079889495
      // 072: lload 3
      // 073: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: lload 3
      // 079: lconst_0
      // 07a: lcmp
      // 07b: iflt 0a1
      // 07e: iload 5
      // 080: ifne 0a1
      // 083: iinc 7 -1
      // 086: iload 5
      // 088: ifeq 04e
      // 08b: lload 3
      // 08c: lconst_1
      // 08d: lcmp
      // 08e: ifle 078
      // 091: goto 09e
      // 094: ldc2_w 2336467784898526442
      // 097: lload 3
      // 098: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: athrow
      // 09e: bipush 0
      // 09f: istore 7
      // 0a1: iload 7
      // 0a3: lconst_0
      // 0a4: lload 3
      // 0a5: lcmp
      // 0a6: ifgt 0fd
      // 0a9: iload 6
      // 0ab: if_icmpge 0fb
      // 0ae: aload 0
      // 0af: getfield a/qh.NX [C
      // 0b2: iload 7
      // 0b4: bipush 0
      // 0b5: castore
      // 0b6: lload 3
      // 0b7: ldc2_w 4442693315325176917
      // 0ba: lcmp
      // 0bb: ifge 26d
      // 0be: aload 0
      // 0bf: iload 5
      // 0c1: ifne 269
      // 0c4: goto 0d1
      // 0c7: ldc2_w 2336467784898526442
      // 0ca: lload 3
      // 0cb: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: athrow
      // 0d1: getfield a/qh.N1 [C
      // 0d4: iload 7
      // 0d6: bipush 0
      // 0d7: castore
      // 0d8: iload 5
      // 0da: aload 0
      // 0db: getfield a/qh.Nf [F
      // 0de: iload 7
      // 0e0: fconst_1
      // 0e1: fastore
      // 0e2: iinc 7 1
      // 0e5: ifeq 0a1
      // 0e8: lconst_1
      // 0e9: lload 3
      // 0ea: lcmp
      // 0eb: ifgt 0a1
      // 0ee: goto 0fb
      // 0f1: ldc2_w 2336467784898526442
      // 0f4: lload 3
      // 0f5: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: athrow
      // 0fb: iload 5
      // 0fd: lload 3
      // 0fe: lconst_0
      // 0ff: lcmp
      // 100: iflt 1f0
      // 103: ifeq 1ef
      // 106: bipush 0
      // 107: goto 114
      // 10a: ldc2_w 2336467784898526442
      // 10d: lload 3
      // 10e: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: athrow
      // 114: istore 7
      // 116: iload 7
      // 118: iload 6
      // 11a: ineg
      // 11b: if_icmpge 179
      // 11e: iload 5
      // 120: lload 3
      // 121: lconst_0
      // 122: lcmp
      // 123: ifle 188
      // 126: ifne 186
      // 129: aload 0
      // 12a: getfield a/qh.NM [La/Le;
      // 12d: iload 7
      // 12f: aaload
      // 130: astore 8
      // 132: iload 5
      // 134: ldc2_w -7719856596058625310
      // 137: lload 3
      // 138: lcmp
      // 139: ifgt 176
      // 13c: ifne 174
      // 13f: aload 8
      // 141: ifnull 171
      // 144: goto 151
      // 147: ldc2_w 2336467784898526442
      // 14a: lload 3
      // 14b: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: athrow
      // 151: aload 8
      // 153: ldc2_w 2333693283619974585
      // 156: lload 3
      // 157: invokedynamic W (Ljava/lang/Object;JJ)V bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: aload 0
      // 15d: getfield a/qh.NM [La/Le;
      // 160: iload 7
      // 162: aconst_null
      // 163: aastore
      // 164: goto 171
      // 167: ldc2_w 2336467784898526442
      // 16a: lload 3
      // 16b: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: athrow
      // 171: iinc 7 1
      // 174: iload 5
      // 176: ifeq 116
      // 179: ldc2_w -2194214836911376280
      // 17c: lload 3
      // 17d: lcmp
      // 17e: ifgt 186
      // 181: iload 6
      // 183: ineg
      // 184: istore 7
      // 186: iload 7
      // 188: lload 3
      // 189: lconst_1
      // 18a: lcmp
      // 18b: iflt 1f0
      // 18e: aload 0
      // 18f: getfield a/qh.NY I
      // 192: if_icmpge 1ef
      // 195: aload 0
      // 196: iload 7
      // 198: iload 7
      // 19a: iload 6
      // 19c: iadd
      // 19d: bipush 2
      // 19e: anewarray 171
      // 1a1: dup_x1
      // 1a2: swap
      // 1a3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1a6: bipush 1
      // 1a7: swap
      // 1a8: aastore
      // 1a9: dup_x1
      // 1aa: swap
      // 1ab: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1ae: bipush 0
      // 1af: swap
      // 1b0: aastore
      // 1b1: ldc2_w 2334228577079889495
      // 1b4: lload 3
      // 1b5: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: lload 3
      // 1bb: ldc2_w -3012976852146173165
      // 1be: lcmp
      // 1bf: ifle 1f2
      // 1c2: iload 5
      // 1c4: ifne 1f2
      // 1c7: goto 1d4
      // 1ca: ldc2_w 2336467784898526442
      // 1cd: lload 3
      // 1ce: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d3: athrow
      // 1d4: iinc 7 1
      // 1d7: iload 5
      // 1d9: ifeq 186
      // 1dc: lload 3
      // 1dd: lconst_1
      // 1de: lcmp
      // 1df: ifle 186
      // 1e2: goto 1ef
      // 1e5: ldc2_w 2336467784898526442
      // 1e8: lload 3
      // 1e9: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ee: athrow
      // 1ef: bipush 0
      // 1f0: istore 7
      // 1f2: iload 7
      // 1f4: lload 3
      // 1f5: lconst_1
      // 1f6: lcmp
      // 1f7: ifle 200
      // 1fa: iload 2
      // 1fb: if_icmpge 262
      // 1fe: iload 5
      // 200: ifne 26d
      // 203: goto 210
      // 206: ldc2_w 2336467784898526442
      // 209: lload 3
      // 20a: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20f: athrow
      // 210: aload 0
      // 211: getfield a/qh.Ns [La/CEf;
      // 214: iload 5
      // 216: lconst_1
      // 217: lload 3
      // 218: lcmp
      // 219: ifge 252
      // 21c: ifne 250
      // 21f: goto 22c
      // 222: ldc2_w 2336467784898526442
      // 225: lload 3
      // 226: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22b: athrow
      // 22c: iload 7
      // 22e: aaload
      // 22f: ifnonnull 25a
      // 232: goto 23f
      // 235: ldc2_w 2336467784898526442
      // 238: lload 3
      // 239: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23e: athrow
      // 23f: aload 0
      // 240: getfield a/qh.Ns [La/CEf;
      // 243: goto 250
      // 246: ldc2_w 2336467784898526442
      // 249: lload 3
      // 24a: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24f: athrow
      // 250: iload 7
      // 252: new a/CEf
      // 255: dup
      // 256: invokespecial a/CEf.<init> ()V
      // 259: aastore
      // 25a: iinc 7 1
      // 25d: iload 5
      // 25f: ifeq 1f2
      // 262: lconst_1
      // 263: lload 3
      // 264: lcmp
      // 265: ifge 1f2
      // 268: aload 0
      // 269: iload 2
      // 26a: putfield a/qh.NY I
      // 26d: return
      // try (27 -> 31): 32 a/Pl
      // try (43 -> 74): 79 a/Pl
      // try (85 -> 104): 105 a/Pl
      // try (92 -> 121): 126 a/Pl
      // try (130 -> 137): 138 a/Pl
      // try (158 -> 166): 167 a/Pl
      // try (164 -> 180): 181 a/Pl
      // try (195 -> 231): 232 a/Pl
      // try (203 -> 239): 244 a/Pl
      // try (250 -> 259): 260 a/Pl
      // try (257 -> 272): 273 a/Pl
      // try (264 -> 280): 281 a/Pl
      // try (277 -> 287): 288 a/Pl
   }

   private void m(Object[] var1) {
      int var3 = (Integer)var1[1];
      int var2 = (Integer)var1[0];
      this.NX[var3] = this.NX[var2];
      this.N1[var3] = this.N1[var2];
      this.Nf[var3] = this.Nf[var2];
      this.NM[var3] = this.NM[var2];
      this.NM[var2] = null;
      CEf var4 = this.Ns[var3];
      this.Ns[var3] = this.Ns[var2];
      this.Ns[var2] = var4;
   }

   private t M(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = ab ^ var2;
      int var10000 = d<"Ø">(-4830453742929842614L, var2);
      t var5 = this.N6;
      int var4 = var10000;

      try {
         if (var4 == 0) {
            return var5;
         }

         if (var5 != null) {
            return var5;
         }
      } catch (Pl var6) {
         throw d<"Ø">(var6, -4835780700849332123L, var2);
      }

      return NZ;
   }

   private void T(Object[] param1) {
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
      // 0c: getstatic a/qh.ab J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -1069633077629312101
      // 15: lload 2
      // 16: invokedynamic Ø (JJ)I bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: bipush 0
      // 1c: istore 5
      // 1e: istore 4
      // 20: iload 5
      // 22: aload 0
      // 23: getfield a/qh.NM [La/Le;
      // 26: arraylength
      // 27: if_icmpge 7f
      // 2a: aload 0
      // 2b: iload 4
      // 2d: ifeq 8e
      // 30: getfield a/qh.NM [La/Le;
      // 33: iload 5
      // 35: aaload
      // 36: astore 6
      // 38: iload 4
      // 3a: ldc2_w -8698710712961793595
      // 3d: lload 2
      // 3e: lcmp
      // 3f: ifgt 7c
      // 42: ifeq 7a
      // 45: aload 6
      // 47: ifnull 77
      // 4a: goto 57
      // 4d: ldc2_w -1066514625865978444
      // 50: lload 2
      // 51: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: aload 6
      // 59: ldc2_w -1063757543884915481
      // 5c: lload 2
      // 5d: invokedynamic W (Ljava/lang/Object;JJ)V bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: aload 0
      // 63: getfield a/qh.NM [La/Le;
      // 66: iload 5
      // 68: aconst_null
      // 69: aastore
      // 6a: goto 77
      // 6d: ldc2_w -1066514625865978444
      // 70: lload 2
      // 71: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/qh.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: athrow
      // 77: iinc 5 1
      // 7a: iload 4
      // 7c: ifne 20
      // 7f: lload 2
      // 80: lconst_0
      // 81: lcmp
      // 82: iflt 92
      // 85: aload 0
      // 86: getfield a/qh.Nf [F
      // 89: fconst_1
      // 8a: invokestatic java/util/Arrays.fill ([FF)V
      // 8d: aload 0
      // 8e: aconst_null
      // 8f: putfield a/qh.Nd La/f;
      // 92: return
      // try (30 -> 38): 39 a/Pl
      // try (36 -> 52): 53 a/Pl
   }

   static {
      long var18 = ab ^ 9002307046717L;
      c();
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var18 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var18 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var13 = new long[7];
      int var10 = 0;
      String var11 = "JÔV§]\u0090Û_\u0099Ù.\u0096×\u0094ü-\u001a\u0098Àó2´'Ê\u0010°`´÷)÷_½þÝ\u0014ì\u001as\u0006";
      int var12 = "JÔV§]\u0090Û_\u0099Ù.\u0096×\u0094ü-\u001a\u0098Àó2´'Ê\u0010°`´÷)÷_½þÝ\u0014ì\u001as\u0006".length();
      byte var9 = 0;

      label33:
      while (true) {
         int var10001 = var9;
         var9 += 8;
         byte[] var14 = var11.substring(var10001, var9).getBytes("ISO-8859-1");
         long[] var21 = var13;
         var10001 = var10++;
         long var26 = (var14[0] & 255L) << 56
            | (var14[1] & 255L) << 48
            | (var14[2] & 255L) << 40
            | (var14[3] & 255L) << 32
            | (var14[4] & 255L) << 24
            | (var14[5] & 255L) << 16
            | (var14[6] & 255L) << 8
            | var14[7] & 255L;
         byte var30 = -1;

         while (true) {
            long var15 = var26;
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
            long var33 = (var17[0] & 255L) << 56
               | (var17[1] & 255L) << 48
               | (var17[2] & 255L) << 40
               | (var17[3] & 255L) << 32
               | (var17[4] & 255L) << 24
               | (var17[5] & 255L) << 16
               | (var17[6] & 255L) << 8
               | var17[7] & 255L;
            switch (var30) {
               case 0:
                  var21[var10001] = var33;
                  if (var9 >= var12) {
                     bb = var13;
                     db = new ConcurrentHashMap();
                     Nr = b<"u">(22305, var18 ^ 7722886276111555966L);
                     Nl = b<"u">(21173, var18 ^ 5205170337233852649L);
                     Cipher var2;
                     var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var18 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var3 = 1; var3 < 8; var3++) {
                        var10003[var3] = (byte)(var18 << var3 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var4 = -7736814440033866787L;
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
                     long var29 = (var6[0] & 255L) << 56
                        | (var6[1] & 255L) << 48
                        | (var6[2] & 255L) << 40
                        | (var6[3] & 255L) << 32
                        | (var6[4] & 255L) << 24
                        | (var6[5] & 255L) << 16
                        | (var6[6] & 255L) << 8
                        | var6[7] & 255L;
                     byte var25 = -1;
                     long var0 = var29;
                     NZ = d<"Ø">(var0, d<"o">(-213978774426650902L, var18), -214504698717761336L, var18);
                     NL = d<"W">(d<"o">(-211600413637157696L, var18), -211457783728844497L, var18)
                        | d<"W">(d<"o">(-211596177471210819L, var18), -211457783728844497L, var18)
                        | d<"W">(d<"o">(-212031427532342220L, var18), -211457783728844497L, var18);
                     N4 = d<"W">(d<"o">(-211600413637157696L, var18), -211457783728844497L, var18)
                        | d<"W">(d<"o">(-211596177471210819L, var18), -211457783728844497L, var18)
                        | d<"W">(d<"o">(-215018265298837557L, var18), -211457783728844497L, var18);
                     Nz = new IO(d<"o">(-212296476552731123L, var18), 1.0F);
                     return;
                  }
                  break;
               default:
                  var21[var10001] = var33;
                  if (var9 < var12) {
                     continue label33;
                  }

                  var11 = "z\u0088d`a\u0006£®:Õú\u0099X\u001dp\"";
                  var12 = "z\u0088d`a\u0006£®:Õú\u0099X\u001dp\"".length();
                  var9 = 0;
            }

            byte var24 = var9;
            var9 += 8;
            var14 = var11.substring(var24, var9).getBytes("ISO-8859-1");
            var21 = var13;
            var10001 = var10++;
            var26 = (var14[0] & 255L) << 56
               | (var14[1] & 255L) << 48
               | (var14[2] & 255L) << 40
               | (var14[3] & 255L) << 32
               | (var14[4] & 255L) << 24
               | (var14[5] & 255L) << 16
               | (var14[6] & 255L) << 8
               | var14[7] & 255L;
            var30 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 30528;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = db.get(var14);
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
      long var5 = bb[var3];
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
      Object[] var9 = (Object[])eb.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            eb.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/qh", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = db.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int b(int var0, long var1, int var3, int var4, long var5) {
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
      var1.setTarget(MethodHandles.insertArguments("b", 0, var4, var5, var7));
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
         throw new RuntimeException("a/qh" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (ib[var4] != null) {
         return var4;
      }

      Object var5 = gb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 59;
         case 1 -> 54;
         case 2 -> 4;
         case 3 -> 55;
         case 4 -> 62;
         case 5 -> 44;
         case 6 -> 43;
         case 7 -> 58;
         case 8 -> 21;
         case 9 -> 63;
         case 10 -> 39;
         case 11 -> 9;
         case 12 -> 23;
         case 13 -> 60;
         case 14 -> 57;
         case 15 -> 35;
         case 16 -> 34;
         case 17 -> 3;
         case 18 -> 32;
         case 19 -> 14;
         case 20 -> 53;
         case 21 -> 48;
         case 22 -> 10;
         case 23 -> 25;
         case 24 -> 13;
         case 25 -> 15;
         case 26 -> 2;
         case 27 -> 46;
         case 28 -> 30;
         case 29 -> 19;
         case 30 -> 36;
         case 31 -> 22;
         case 32 -> 41;
         case 33 -> 28;
         case 34 -> 1;
         case 35 -> 6;
         case 36 -> 49;
         case 37 -> 12;
         case 38 -> 26;
         case 39 -> 7;
         case 40 -> 0;
         case 41 -> 52;
         case 42 -> 56;
         case 43 -> 8;
         case 44 -> 51;
         case 45 -> 31;
         case 46 -> 61;
         case 47 -> 17;
         case 48 -> 24;
         case 49 -> 5;
         case 50 -> 20;
         case 51 -> 47;
         case 52 -> 33;
         case 53 -> 29;
         case 54 -> 45;
         case 55 -> 16;
         case 56 -> 50;
         case 57 -> 38;
         case 58 -> 37;
         case 59 -> 11;
         case 60 -> 42;
         case 61 -> 18;
         case 62 -> 27;
         default -> 40;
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

      ib[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      gb[0] = "N/P7";
      gb[1] = "3fL0";
      gb[2] = "\tu\\\u0004";
      gb[3] = int.class;
      ib[3] = "java/lang/Integer";
      gb[4] = "\u00116n";
      gb[5] = "I\u0007;\u0017";
      gb[6] = "\u0012MGB";
      gb[7] = "\u0012\u001c|P";
      gb[8] = float.class;
      ib[8] = "java/lang/Float";
      gb[9] = "\u001aN\bY";
      gb[10] = void.class;
      ib[10] = "java/lang/Void";
      gb[11] = "2?*4\u001b%G\u001f!;\nj&\u0011*0\u000e0R";
      gb[12] = "-$*";
      gb[13] = "\nIeMzV\u007finBk\u0019\u001egeIoCj";
      gb[14] = "tq\u0014Q";
      gb[15] = "\tR\u001f(";
      gb[16] = "\u0019)\u0019J";
      gb[17] = "[\u0015#l";
      gb[18] = "(QeR9";
      gb[19] = "HI\u0013dD)=i\u0018kUf\\g\u0013`Q<(";
      gb[20] = "@+S+%";
      gb[21] = "\u0004*EB";
      gb[22] = "U/=W";
      gb[23] = "-\\J6";
      gb[24] = "2\u0013m~73G3fq&|&=mz\"&R";
      gb[25] = "\"z\u001dF";
      gb[26] = boolean.class;
      ib[26] = "java/lang/Boolean";
      gb[27] = "r\u0000In";
      gb[28] = "u@nh";
      gb[29] = "!\u0002e\f";
      gb[30] = "\"V\u0015@";
      gb[31] = "\u001dm%%";
      gb[32] = "vR|%";
      gb[33] = long.class;
      ib[33] = "java/lang/Long";
      gb[34] = "\u001eb\u001clsrkB\u0017cb=\nL\u001chfg~";
      gb[35] = "\\OTn";
      gb[36] = "C\u001c\u0000\b";
      gb[37] = "\u0013\rq\u0005";
      gb[38] = "\u001fhPj";
      gb[39] = "KR*9";
      gb[40] = " gDw\f6UGOx\u001dy4IDs\u0019#@";
      gb[41] = "\u0005\u0019<\"Szp97-B5\u00117<&Foe";
      gb[42] = "-UB\u0000\u001a\u007fXuI\u000f\u000b09{B\u0004\u000fjM";
      gb[43] = "\n\u00079b";
      gb[44] = "8P\tGn`Mp\u0002H\u007f/,~\tC{uX";
      gb[45] = "L7,<l0G8=s\r>L39)";
      gb[46] = "\f1tGe\u0000[67J\u001d0fc!E\u007f\t\u000b2)Yml[vqC#\u001e\u001ev%\u0011\u001dQ\u00194/\u001eo\u0014\u0019`} v\u0003\u000bq-O V\u0002kL\u001f&\u0006\tksY%]Z\t";
      gb[47] = "\u001cK2_9\u0014\u0012\u000f3\u0016\\4w[=B>\u0018\u001a\n5^,";
      gb[48] = "j@#(\u0006N\u007f\u001e74e|\u000e\u001c>o\u000f\bbGx=\u00006l\u00129)\u001f\u000e7\u000f\u007f)e";
      gb[49] = "\u001e\u0003S\u000fl{I\u0004\u0010\u0002\u0014wt\u0006\u0014Uw)\u0006C\u0014\u0001%\u0017K\u0000\u0001\u0007v(\r\u0003ZT\u0014";
      gb[50] = "\u001cDzv\u0013'O@8ch(sAhi\u000f>\u0011\u0012l+\u001a";
      gb[51] = "y\u001d]dpx{L\u0002t@E\u0004J\u00026)ky\u001eLf'\n";
      gb[52] = "'0hy\u0018,|v:v&'6I1j\u001e*x%j,L%";
      gb[53] = "\fUkg@cW\u00139h~vmM*5\u00141\u0001\u0016lg\u001b";
      gb[54] = "<\u00146{\u0006I5\u0018r5z9\u0005Rws\u0013\u0017x\u00069#\u001dv";
      gb[55] = "Ca\u0005\u0016~F\u0018'W\u0019@N\"~\u0004F{UC|\\\u001f;*";
      gb[56] = "+\u0014\ni)=rN\u0015V\u0019\u0002r\bN5gp7\b\u001agY?0J\u0010h+z0\u001eBVf9%\u0018\u0011i :~Ks";
      gb[57] = "J6P\u0012\u0004)B=\u0003S`oL]\u000f]]r\u0019/J]\t '";
      gb[58] = "\rS\b6\u0001ZT\t\u0017\t\re\bIIcO\tS\u000f\u001blq\u0000\u0004LNc\u0016\u0005\u0016TI\t\u0012U\u001b@\u001cw\u0016^\u000e\rqb\u001e\b\u0011Q\u001e4K\u0001\u000b0";
      gb[59] = "U \u001c[]V@~\bG>N1|\u0001\u001cT\u0010]'GN[.\u000b\"AM_S_l\u0011C>\u0014\u000e$\u0011EC@@t\u001f$";
      gb[60] = "\u0013\u0018$Rfw\u001a\u0014`\u001c\u001a\u0002*^eZs)W\n+\n}H";
      gb[61] = "q.\u0016`q\u000f\u007fj\u0017)\u0014,\u001a)\u0016u/Y'5M$rf%o\u001ewvYclE$\u0014";
      gb[62] = "v?%\u0005tl!8f\b\fx\u001c8&\bcb#~%S0\u0000";
      gb[63] = "^e-\u000bL\"P!,B)\u00075u\"\u0016K.X$*\nY";
      gb[64] = "4Xdp\u0013z7[r+-=\u000e\u001b25\u0016<0\u001775RE";
      gb[65] = "\u001clQOr;E6Npy\u0004\u0005mEK=9\u00196\u0014\u0016\u0002;CeG\u0012=}@>\u0014p";
      gb[66] = "\\M\u001eFgQ\u0005\u0017\u0001yrnEL\nB(SY\u0017[\u001f\u0017Q\u0003D\b\u001b(\u0017\u0000\u001f[y";
      gb[67] = "\u001fkVGq[\u0004.]X\u0001\rxrXOy\u001bHi\u001dDf";
      gb[68] = "ir\u0003\u000f=Jv2\u0003\u001eQf\rm\u0012\u00040K`rR\u0004!";
      gb[69] = "\u001af\u0012IU\u0016C<\rv})\u0003g\u0006M\u001a\u0014\u001f<W\u0010%\u0016Eo\u0004\u0014\u001aPF4Wv";
      gb[70] = "uG!c|D,\u001d>\\p{|O:lhCtDi-\f";
      gb[71] = "j\u0006\u001b\u001e\u0019Qi\u0005\rE' PH\f\u0015\u001a\u0002)\u0014\u0010\u0018ZnoB\u001bJEQ)A@\u0019'";
      gb[72] = "/#Z\u001c+\f~+F\u000eN\u0000Es@C-_76@\u0017\u007fa";
      gb[73] = ")tR\u001e-\u000fx|N\fH(C$HA+\\1aH\u0015yb";
      gb[74] = "g\u0016fnT$o\u001d5/0bN}9!\r\u007f4\u000f|!Y-\n";
      gb[75] = "o\\\u000f+*T<XM>QF\u0000Y\u001d46Mb\n\u0019v#";
      gb[76] = "-)GNWi|![\\2cGy]\u0011Q:5<]E\u0003\u0004";
      gb[77] = ",\nqCnCyDf\u0000\u0000J\u0003t=A=K|\u0006xAi\u0019B";
      gb[78] = "B|Ve|\u0015\u0019:\u0004jB:#d\u00177(GO?Qe'";
      gb[79] = "2\rCu\u0011\u0017i\u0010\u0005uk}P\u0000Ru\u0015Uh[O3\u0015";
      gb[80] = "[e7@$\u001a_n\"\rI\u000687*N7\u001e\u0000l7\b7d\u0005*xSw\u0016@*,\u0001I";
      gb[81] = "\r\u000f\u000e04_\u0000\u0001\u001f}Qj1\f\\, CH\u0001R=m";
      gb[82] = "|2\u000b/#\u0005%h\u0014\u0010?:e3\u001f+l\u0007yhNvS\u0005#;\u001drlC `N\u0010";
      gb[83] = "%\u007f2f\u0015\b|%-Y<7<~&bZ\n %w?e\bzv$;ZNy-wY";
      gb[84] = "\u007f_f2fO{Ts\u007f\u000b`\u001c\r{<uK$Vfzu1!\u0010)!5Cd\u0010}s\u000bUg\u0005u.fJ'\u0005dBjZm\u000be\"v\u000e\u007f\f\u0014x4\bu\u000ei,zX{oz<zLr\u0004/rm\u000f\u001c";
      gb[85] = "\b\u001doi\n<\u000b\u001ey24G2\\\u007f3PqT\u001cb.H\u0003";
      gb[86] = "#9%=@ezc:\u0002uZ:819\u000fg&c`d0j)4dr\f5=cb\u0002";
      gb[87] = "\u001d\u001a\u0017\u0004\u0011\u0014D@\b;=+\u0004\u001b\u0003\u0000^\u0016\u0018@R]a\u0014B\u0013\u0001Y^RAHR;";
      gb[88] = "\u0002h\u0002\t\u0000\u000fA9\u0014U=\u001d?e\f\n^XM \f^\ff\u000f6\u001d\u000fMZP\"J\t=Y\u00042\u001cU\u0002\u001f\u0007iO7";
      gb[89] = "_\u0018\u0016RCK\u0006B\tmmtF\u0019\u0002V\fIZBS\u000b3K\u0000\u0011\u0000\u000f\f\r\u0003JSm";
      gb[90] = "\"\u001dVy_}aL@%bN\u001f\u0012\u001c-\rv T\u001fv^\u0014";
      gb[91] = "DJXI,xT\bDBGW$US_#{DI\u0007M$\n";
      gb[92] = "aaPo@Z8;OP^e8}\u00143\u000e\u0017}}@a0Z>hF2\u000f\u001c=3\u0015P";
      gb[93] = "\f@Q\t\u001e\u0005O\u0011GU#01L\u001cI\u0018\u0015\u000f@\u0019I\\l\f\u000f\u001dT\u001d\u001eI\u000fI\u0006#P\u000e\u001dQRZ]\u0000\f\u001c7\u001d\u0016P\u0014RQ]\u000bM\f \n\u0013\u001d\u000fMIIB\u000bSp";
      gb[94] = "Y2`IP?\u0000h\u007fvY\u0000\u0007.sM\u001e?\u0004-e\u0016 ";
      gb[95] = "/i`|jXo(go\u0016SUox}-\bjl{kv6";
      gb[96] = "B\u0016U9'CWHA%DR&JH~.\u0005J\u0011\u000e,!;CFMy.\\FTU~D";
      gb[97] = "M1L4\u001fH\u0014kS\u000b\u000fw\u0016i_d\rHPj\u00047o";
      gb[98] = ";s\u000e#I!b)\u0011\u001cP\u001ef)I&H`gkNb9'f.MmG&$)\t\u001c";
      gb[99] = "\u0017d\u000f&H_\u00105Fz9zok\u000e}\u0002\\\u000eiV$B#\u00162\u00078\\_TrL 9[\u00065V6E\\W|\nG";
      gb[100] = "U(8^9D\u000enjQ\u0007OQQaM?B\n=:\u000bmM";
      gb[101] = "(\u0002;\u0005E\u0001kS-Yx)\u0015\u000f5\u0006\u001bVgJ5RIh*\t T\u001aWl\n{\u0007x";
      gb[102] = "Q\r[Z\u001b9DSOFx\u00065\u0000QK@1\t_E\u001cFA";
      gb[103] = "\u0003\u000eB\u001bZ0\u0000\rT@dB9\u0010CQ\u0000~Y\f\u0017C\u0007\u000f";
      gb[104] = "K\u0015Tf7pJFNr\u0006W&JT?e7T\u000fTk7\t";
      gb[105] = "+j4\u001840r0+'\u0005\u000frvpDz}7v$\u0016D204.\u00196w0`|'{4%f/\u0018=7~5M";
      gb[106] = "K89\u0004@1^f-\u0018#$/d$CIwC?b\u0011FI\u0012z`\u0018\u001d;Wz4J#tP8>EQ1Pll{";
      gb[107] = "N!1cCc\u0006?)xr-74w)\r7Kv7b\u0015";
      gb[108] = "Q[\u001cQUF\u0002_^D.d>^\u000eNI_\\\r\n\f\\";
      gb[109] = "ILJ,>j\n\u001d\\p\u0003OtAD/`=\u0006\u0004D{2\u0003";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = gb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(ib[var4], false, qh.class.getClassLoader());
            gb[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = d(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = gb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = ib[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            gb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  gb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(3221737900535930L, 0L);
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = d(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = gb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = ib[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = c(var23, var10, var15, var13, var14);
         if (var26 != null) {
            gb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(3221737900535930L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = d(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  gb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(3221737900535930L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'l' && var8 != 193 && var8 != 'o' && var8 != 198) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)gb[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'W') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 216) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)gb[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'l') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 193) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'o') {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/qh" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
