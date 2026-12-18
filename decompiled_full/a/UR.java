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
import java.util.List;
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

public class UR extends UI<cp> {
   public static final int e;
   private static final long J;
   private final bu B;
   private final List<r3> q;
   private final aZ t;
   private volatile boolean H;
   private @Nullable qk w;
   private @Nullable r3 Y;
   private static String G;
   private static final long b = odd.mF(MethodHandles.lookup().lookupClass());
   private static final String d;
   private static final long[] c;
   private static final ConcurrentMap f;
   private static final Map i;
   private static final long[] j;
   private static final ConcurrentMap k;
   private static final Map p;
   private static final Object[] r = new Object[15];
   private static final String[] s = new String[15];

   public UR() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/UR.b J
      // 003: ldc2_w 38154248930489
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 131688231975605
      // 00d: lxor
      // 00e: lstore 3
      // 00f: pop2
      // 010: ldc2_w -4276977637260831691
      // 013: lload 1
      // 014: invokedynamic X (JJ)[I bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019: aload 0
      // 01a: sipush 29805
      // 01d: ldc2_w 3130065365690463663
      // 020: lload 1
      // 021: lxor
      // 022: invokedynamic g (IJ)I bsm=a/UR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: getstatic a/De.N5 La/De;
      // 02a: getstatic a/UR.d Ljava/lang/String;
      // 02d: invokedynamic t ()La/ym; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (La/Uj;I)Ljava/lang/Object;, a/UR.lambda$new$0 (La/Uj;I)La/cp;, (La/Uj;I)La/cp; ]
      // 032: invokespecial a/UI.<init> (ILa/De;Ljava/lang/String;La/ym;)V
      // 035: astore 5
      // 037: aload 0
      // 038: new a/bu
      // 03b: dup
      // 03c: aload 0
      // 03d: sipush 6988
      // 040: ldc2_w 5691575722682047106
      // 043: lload 1
      // 044: lxor
      // 045: invokedynamic g (IJ)I bsm=a/UR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: newarray 10
      // 04c: dup
      // 04d: bipush 0
      // 04e: sipush 9519
      // 051: ldc2_w 8646793262144251110
      // 054: lload 1
      // 055: lxor
      // 056: invokedynamic g (IJ)I bsm=a/UR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: iastore
      // 05c: dup
      // 05d: bipush 1
      // 05e: sipush 32597
      // 061: ldc2_w 3098313257760734854
      // 064: lload 1
      // 065: lxor
      // 066: invokedynamic g (IJ)I bsm=a/UR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: iastore
      // 06c: dup
      // 06d: bipush 2
      // 06e: sipush 5223
      // 071: ldc2_w 3932878756096955818
      // 074: lload 1
      // 075: lxor
      // 076: invokedynamic g (IJ)I bsm=a/UR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: iastore
      // 07c: dup
      // 07d: bipush 3
      // 07e: sipush 21716
      // 081: ldc2_w 875047925438289152
      // 084: lload 1
      // 085: lxor
      // 086: invokedynamic g (IJ)I bsm=a/UR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: iastore
      // 08c: dup
      // 08d: bipush 4
      // 08e: sipush 545
      // 091: ldc2_w 1911295175120700403
      // 094: lload 1
      // 095: lxor
      // 096: invokedynamic g (IJ)I bsm=a/UR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: iastore
      // 09c: dup
      // 09d: bipush 5
      // 09e: sipush 21716
      // 0a1: ldc2_w 875047925438289152
      // 0a4: lload 1
      // 0a5: lxor
      // 0a6: invokedynamic g (IJ)I bsm=a/UR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: iastore
      // 0ac: dup
      // 0ad: sipush 32128
      // 0b0: ldc2_w 846021748091370570
      // 0b3: lload 1
      // 0b4: lxor
      // 0b5: invokedynamic g (IJ)I bsm=a/UR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: sipush 5223
      // 0bd: ldc2_w 3932878756096955818
      // 0c0: lload 1
      // 0c1: lxor
      // 0c2: invokedynamic g (IJ)I bsm=a/UR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: iastore
      // 0c8: dup
      // 0c9: sipush 16296
      // 0cc: ldc2_w 1633481138398494308
      // 0cf: lload 1
      // 0d0: lxor
      // 0d1: invokedynamic g (IJ)I bsm=a/UR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: sipush 21716
      // 0d9: ldc2_w 875047925438289152
      // 0dc: lload 1
      // 0dd: lxor
      // 0de: invokedynamic g (IJ)I bsm=a/UR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: iastore
      // 0e4: dup
      // 0e5: sipush 27469
      // 0e8: ldc2_w 5367478039807699593
      // 0eb: lload 1
      // 0ec: lxor
      // 0ed: invokedynamic g (IJ)I bsm=a/UR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: sipush 29366
      // 0f5: ldc2_w 8889896329264935801
      // 0f8: lload 1
      // 0f9: lxor
      // 0fa: invokedynamic g (IJ)I bsm=a/UR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: iastore
      // 100: dup
      // 101: sipush 3121
      // 104: ldc2_w 4768457446127914489
      // 107: lload 1
      // 108: lxor
      // 109: invokedynamic g (IJ)I bsm=a/UR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: sipush 30053
      // 111: ldc2_w 2515201075529790638
      // 114: lload 1
      // 115: lxor
      // 116: invokedynamic g (IJ)I bsm=a/UR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: iastore
      // 11c: invokestatic a/N9.N ([I)La/N9;
      // 11f: invokespecial a/bu.<init> (La/xr;La/N9;)V
      // 122: bipush 1
      // 123: invokevirtual a/bu.K (Z)La/bu;
      // 126: putfield a/UR.B La/bu;
      // 129: aload 0
      // 12a: sipush 27292
      // 12d: ldc2_w 6467248248975469407
      // 130: lload 1
      // 131: lxor
      // 132: invokedynamic g (IJ)I bsm=a/UR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: anewarray 150
      // 13a: dup
      // 13b: bipush 0
      // 13c: new a/rT
      // 13f: dup
      // 140: aload 0
      // 141: getfield a/UR.B La/bu;
      // 144: invokespecial a/rT.<init> (La/bu;)V
      // 147: aastore
      // 148: dup
      // 149: bipush 1
      // 14a: new a/rb
      // 14d: dup
      // 14e: aload 0
      // 14f: getfield a/UR.B La/bu;
      // 152: invokespecial a/rb.<init> (La/bu;)V
      // 155: aastore
      // 156: dup
      // 157: bipush 2
      // 158: new a/rh
      // 15b: dup
      // 15c: aload 0
      // 15d: getfield a/UR.B La/bu;
      // 160: invokespecial a/rh.<init> (La/bu;)V
      // 163: aastore
      // 164: dup
      // 165: bipush 3
      // 166: new a/rS
      // 169: dup
      // 16a: aload 0
      // 16b: getfield a/UR.B La/bu;
      // 16e: invokespecial a/rS.<init> (La/bu;)V
      // 171: aastore
      // 172: dup
      // 173: bipush 4
      // 174: new a/rx
      // 177: dup
      // 178: aload 0
      // 179: getfield a/UR.B La/bu;
      // 17c: invokespecial a/rx.<init> (La/bu;)V
      // 17f: aastore
      // 180: dup
      // 181: bipush 5
      // 182: new a/rB
      // 185: dup
      // 186: aload 0
      // 187: getfield a/UR.B La/bu;
      // 18a: invokespecial a/rB.<init> (La/bu;)V
      // 18d: aastore
      // 18e: dup
      // 18f: sipush 32128
      // 192: ldc2_w 846021748091370570
      // 195: lload 1
      // 196: lxor
      // 197: invokedynamic g (IJ)I bsm=a/UR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: new a/r4
      // 19f: dup
      // 1a0: aload 0
      // 1a1: getfield a/UR.B La/bu;
      // 1a4: invokespecial a/r4.<init> (La/bu;)V
      // 1a7: aastore
      // 1a8: dup
      // 1a9: sipush 16296
      // 1ac: ldc2_w 1633481138398494308
      // 1af: lload 1
      // 1b0: lxor
      // 1b1: invokedynamic g (IJ)I bsm=a/UR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: new a/rV
      // 1b9: dup
      // 1ba: aload 0
      // 1bb: getfield a/UR.B La/bu;
      // 1be: invokespecial a/rV.<init> (La/bu;)V
      // 1c1: aastore
      // 1c2: dup
      // 1c3: sipush 27469
      // 1c6: ldc2_w 5367478039807699593
      // 1c9: lload 1
      // 1ca: lxor
      // 1cb: invokedynamic g (IJ)I bsm=a/UR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: new a/rC
      // 1d3: dup
      // 1d4: aload 0
      // 1d5: getfield a/UR.B La/bu;
      // 1d8: invokespecial a/rC.<init> (La/bu;)V
      // 1db: aastore
      // 1dc: dup
      // 1dd: sipush 3121
      // 1e0: ldc2_w 4768457446127914489
      // 1e3: lload 1
      // 1e4: lxor
      // 1e5: invokedynamic g (IJ)I bsm=a/UR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ea: new a/rz
      // 1ed: dup
      // 1ee: aload 0
      // 1ef: getfield a/UR.B La/bu;
      // 1f2: invokespecial a/rz.<init> (La/bu;)V
      // 1f5: aastore
      // 1f6: dup
      // 1f7: sipush 6988
      // 1fa: ldc2_w 5691575722682047106
      // 1fd: lload 1
      // 1fe: lxor
      // 1ff: invokedynamic g (IJ)I bsm=a/UR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 204: new a/rL
      // 207: dup
      // 208: aload 0
      // 209: getfield a/UR.B La/bu;
      // 20c: invokespecial a/rL.<init> (La/bu;)V
      // 20f: aastore
      // 210: dup
      // 211: sipush 22469
      // 214: ldc2_w 1864905479230068224
      // 217: lload 1
      // 218: lxor
      // 219: invokedynamic g (IJ)I bsm=a/UR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21e: new a/ra
      // 221: dup
      // 222: aload 0
      // 223: getfield a/UR.B La/bu;
      // 226: lload 3
      // 227: dup2_x1
      // 228: pop2
      // 229: invokespecial a/ra.<init> (JLa/bu;)V
      // 22c: aastore
      // 22d: invokestatic java/util/List.of ([Ljava/lang/Object;)Ljava/util/List;
      // 230: putfield a/UR.q Ljava/util/List;
      // 233: aload 0
      // 234: invokestatic a/aZ.T ()La/aZ;
      // 237: putfield a/UR.t La/aZ;
      // 23a: aload 0
      // 23b: invokestatic a/QO.f (Ljava/lang/Object;)V
      // 23e: aload 5
      // 240: ifnull 274
      // 243: ldc2_w -4277116504794265031
      // 246: lload 1
      // 247: invokedynamic X (JJ)Z bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24c: ifeq 26a
      // 24f: goto 25c
      // 252: ldc2_w -4276837089944987917
      // 255: lload 1
      // 256: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25b: athrow
      // 25c: bipush 0
      // 25d: goto 26b
      // 260: ldc2_w -4276837089944987917
      // 263: lload 1
      // 264: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 269: athrow
      // 26a: bipush 1
      // 26b: ldc2_w -4277041966952646197
      // 26e: lload 1
      // 26f: invokedynamic X (ZJJ)V bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 274: return
      // try (24 -> 278): 279 a/Pl
      // try (274 -> 285): 285 a/Pl
   }

   @Override
   protected void J(oN var1) {
      long var2 = b ^ 92064559590773L;
      long var10001 = var2 ^ 118453015107907L;
      int var4 = (int)((var2 ^ 118453015107907L) >>> 32);
      int var5 = (int)((var2 ^ 118453015107907L) << 32 >>> 48);
      int var6 = (int)(var10001 << 48 >>> 48);
      this.w = var1.J();
      _P.M().Z(this::e);
   }

   public boolean M() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/UR.b J
      // 03: ldc2_w 85258940309433
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 6892038251992502069
      // 0b: lload 1
      // 0c: invokedynamic X (JJ)[I bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 38
      // 17: invokevirtual a/UR.p ()Z
      // 1a: ifeq 92
      // 1d: goto 2a
      // 20: ldc2_w 6892179143173115379
      // 23: lload 1
      // 24: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: goto 38
      // 2e: ldc2_w 6892179143173115379
      // 31: lload 1
      // 32: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: aload 3
      // 39: ifnonnull 5d
      // 3c: invokevirtual a/UR.b ()La/cm;
      // 3f: ifnull 92
      // 42: goto 4f
      // 45: ldc2_w 6892179143173115379
      // 48: lload 1
      // 49: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: aload 0
      // 50: goto 5d
      // 53: ldc2_w 6892179143173115379
      // 56: lload 1
      // 57: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: getfield a/UR.Y La/r3;
      // 60: instanceof a/rB
      // 63: aload 3
      // 64: ifnonnull 7a
      // 67: ifeq 92
      // 6a: goto 77
      // 6d: ldc2_w 6892179143173115379
      // 70: lload 1
      // 71: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: athrow
      // 77: invokestatic a/UR.v ()Z
      // 7a: aload 3
      // 7b: ifnonnull 8f
      // 7e: ifeq 92
      // 81: goto 8e
      // 84: ldc2_w 6892179143173115379
      // 87: lload 1
      // 88: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: athrow
      // 8e: bipush 1
      // 8f: goto 93
      // 92: bipush 0
      // 93: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 19): 20 a/Pl
      // try (24 -> 28): 29 a/Pl
      // try (26 -> 34): 35 a/Pl
      // try (39 -> 44): 45 a/Pl
      // try (50 -> 53): 54 a/Pl
   }

   public float P() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: invokevirtual a/UR.b ()La/cm;
      // 04: checkcast a/cp
      // 07: astore 1
      // 08: aload 0
      // 09: invokevirtual a/UR.p ()Z
      // 0c: ifeq 27
      // 0f: aload 1
      // 10: ifnull 27
      // 13: goto 1a
      // 16: invokestatic a/UR.a (La/Pl;)La/Pl;
      // 19: athrow
      // 1a: invokestatic a/UR.v ()Z
      // 1d: ifne 2f
      // 20: goto 27
      // 23: invokestatic a/UR.a (La/Pl;)La/Pl;
      // 26: athrow
      // 27: fconst_0
      // 28: goto 49
      // 2b: invokestatic a/UR.a (La/Pl;)La/Pl;
      // 2e: athrow
      // 2f: ldc_w 14.0
      // 32: aload 1
      // 33: getfield a/cp.F La/L2;
      // 36: invokevirtual a/L2.V ()Ljava/lang/Object;
      // 39: checkcast a/Ib
      // 3c: bipush 0
      // 3d: anewarray 299
      // 40: invokevirtual a/Ib.m ([Ljava/lang/Object;)F
      // 43: aload 0
      // 44: invokevirtual a/UR.z ()F
      // 47: fmul
      // 48: fadd
      // 49: freturn
      // try (4 -> 9): 10 a/Pl
      // try (7 -> 14): 15 a/Pl
      // try (12 -> 19): 19 a/Pl
   }

   public void P(String param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/UR.b J
      // 03: ldc2_w 10690080215576
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -7925151770054229356
      // 0b: lload 3
      // 0c: invokedynamic X (JJ)[I bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/UR.q Ljava/util/List;
      // 15: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 1a: astore 6
      // 1c: astore 5
      // 1e: aload 6
      // 20: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 25: ifeq 6e
      // 28: aload 6
      // 2a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 2f: checkcast a/r3
      // 32: astore 7
      // 34: aload 7
      // 36: aload 5
      // 38: ifnonnull 5d
      // 3b: instanceof a/rb
      // 3e: ifeq 69
      // 41: goto 4e
      // 44: ldc2_w -7925011154021760942
      // 47: lload 3
      // 48: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: aload 7
      // 50: goto 5d
      // 53: ldc2_w -7925011154021760942
      // 56: lload 3
      // 57: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: checkcast a/rb
      // 60: astore 8
      // 62: aload 8
      // 64: aload 1
      // 65: iload 2
      // 66: invokevirtual a/rb.V (Ljava/lang/String;Z)V
      // 69: aload 5
      // 6b: ifnull 1e
      // 6e: return
      // try (19 -> 24): 25 a/Pl
      // try (22 -> 30): 31 a/Pl
   }

   protected void s(cp var1, @Nullable z1 var2, boolean var3) {
      var1.J(true);
   }

   private void e(int param1, char param2, char param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: iload 1
      // 001: i2l
      // 002: bipush 32
      // 004: lshl
      // 005: iload 2
      // 006: i2l
      // 007: bipush 48
      // 009: lshl
      // 00a: bipush 32
      // 00c: lushr
      // 00d: lor
      // 00e: iload 3
      // 00f: i2l
      // 010: bipush 48
      // 012: lshl
      // 013: bipush 48
      // 015: lushr
      // 016: lor
      // 017: getstatic a/UR.b J
      // 01a: lxor
      // 01b: lstore 4
      // 01d: lload 4
      // 01f: dup2
      // 020: ldc2_w 133686032907755
      // 023: lxor
      // 024: lstore 6
      // 026: dup2
      // 027: ldc2_w 120348956254837
      // 02a: lxor
      // 02b: lstore 8
      // 02d: pop2
      // 02e: ldc2_w -5461435409962097499
      // 031: lload 4
      // 033: invokedynamic X (JJ)[I bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: aload 0
      // 039: invokevirtual a/UR.b ()La/cm;
      // 03c: checkcast a/cp
      // 03f: astore 11
      // 041: astore 10
      // 043: aload 11
      // 045: ifnull 074
      // 048: aload 0
      // 049: iload 3
      // 04a: iflt 081
      // 04d: aload 10
      // 04f: ifnonnull 081
      // 052: goto 060
      // 055: ldc2_w -5461294860803611037
      // 058: lload 4
      // 05a: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: athrow
      // 060: invokevirtual a/UR.p ()Z
      // 063: ifne 080
      // 066: goto 074
      // 069: ldc2_w -5461294860803611037
      // 06c: lload 4
      // 06e: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: athrow
      // 074: return
      // 075: ldc2_w -5461294860803611037
      // 078: lload 4
      // 07a: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: athrow
      // 080: aload 0
      // 081: lload 6
      // 083: bipush 1
      // 084: anewarray 299
      // 087: dup_x2
      // 088: dup_x2
      // 089: pop
      // 08a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08d: bipush 0
      // 08e: swap
      // 08f: aastore
      // 090: invokevirtual a/UR.o ([Ljava/lang/Object;)V
      // 093: aload 11
      // 095: getfield a/cp.o La/L2;
      // 098: aload 0
      // 099: getfield a/UR.H Z
      // 09c: ifeq 0b0
      // 09f: getstatic a/od.Y La/od;
      // 0a2: goto 0b3
      // 0a5: ldc2_w -5461294860803611037
      // 0a8: lload 4
      // 0aa: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: athrow
      // 0b0: getstatic a/od.T La/od;
      // 0b3: invokevirtual a/L2.y (Ljava/lang/Object;)V
      // 0b6: aload 0
      // 0b7: getfield a/UR.q Ljava/util/List;
      // 0ba: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0bf: astore 12
      // 0c1: aload 12
      // 0c3: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0c8: ifeq 0e3
      // 0cb: aload 12
      // 0cd: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0d2: checkcast a/r3
      // 0d5: astore 13
      // 0d7: aload 10
      // 0d9: aload 13
      // 0db: aload 11
      // 0dd: invokevirtual a/r3.F (La/cp;)V
      // 0e0: ifnull 0c1
      // 0e3: aconst_null
      // 0e4: astore 12
      // 0e6: aconst_null
      // 0e7: astore 13
      // 0e9: aload 0
      // 0ea: getfield a/UR.B La/bu;
      // 0ed: invokevirtual a/bu.s ()Ljava/util/List;
      // 0f0: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0f5: astore 14
      // 0f7: aload 14
      // 0f9: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0fe: ifeq 221
      // 101: aload 14
      // 103: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 108: checkcast a/rR
      // 10b: aload 10
      // 10d: ifnonnull 241
      // 110: astore 15
      // 112: aload 15
      // 114: aload 10
      // 116: ifnonnull 13d
      // 119: instanceof a/r3
      // 11c: ifeq 21c
      // 11f: goto 12d
      // 122: ldc2_w -5461294860803611037
      // 125: lload 4
      // 127: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: athrow
      // 12d: aload 15
      // 12f: goto 13d
      // 132: ldc2_w -5461294860803611037
      // 135: lload 4
      // 137: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: athrow
      // 13d: checkcast a/r3
      // 140: astore 16
      // 142: aload 16
      // 144: iload 3
      // 145: iflt 171
      // 148: aload 10
      // 14a: ifnonnull 171
      // 14d: invokevirtual a/r3.P ()Z
      // 150: ifeq 21c
      // 153: goto 161
      // 156: ldc2_w -5461294860803611037
      // 159: lload 4
      // 15b: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: athrow
      // 161: aload 16
      // 163: goto 171
      // 166: ldc2_w -5461294860803611037
      // 169: lload 4
      // 16b: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: athrow
      // 171: aload 10
      // 173: iload 1
      // 174: iflt 1a0
      // 177: ifnonnull 19e
      // 17a: invokevirtual a/r3.z ()Z
      // 17d: ifeq 21c
      // 180: goto 18e
      // 183: ldc2_w -5461294860803611037
      // 186: lload 4
      // 188: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: athrow
      // 18e: aload 12
      // 190: goto 19e
      // 193: ldc2_w -5461294860803611037
      // 196: lload 4
      // 198: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: athrow
      // 19e: aload 10
      // 1a0: iload 1
      // 1a1: iflt 1d7
      // 1a4: ifnonnull 1d5
      // 1a7: ifnonnull 1c5
      // 1aa: goto 1b8
      // 1ad: ldc2_w -5461294860803611037
      // 1b0: lload 4
      // 1b2: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: athrow
      // 1b8: aload 16
      // 1ba: astore 12
      // 1bc: aload 10
      // 1be: iload 1
      // 1bf: iflt 21e
      // 1c2: ifnull 21c
      // 1c5: aload 13
      // 1c7: goto 1d5
      // 1ca: ldc2_w -5461294860803611037
      // 1cd: lload 4
      // 1cf: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: athrow
      // 1d5: aload 10
      // 1d7: iload 3
      // 1d8: ifle 1f3
      // 1db: ifnonnull 1f1
      // 1de: ifnonnull 21c
      // 1e1: goto 1ef
      // 1e4: ldc2_w -5461294860803611037
      // 1e7: lload 4
      // 1e9: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ee: athrow
      // 1ef: aload 16
      // 1f1: aload 10
      // 1f3: ifnonnull 21a
      // 1f6: invokevirtual a/r3.A ()Z
      // 1f9: ifeq 21c
      // 1fc: goto 20a
      // 1ff: ldc2_w -5461294860803611037
      // 202: lload 4
      // 204: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: athrow
      // 20a: aload 16
      // 20c: goto 21a
      // 20f: ldc2_w -5461294860803611037
      // 212: lload 4
      // 214: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 219: athrow
      // 21a: astore 13
      // 21c: aload 10
      // 21e: ifnull 0f7
      // 221: aload 0
      // 222: getfield a/UR.q Ljava/util/List;
      // 225: iload 2
      // 226: ifle 108
      // 229: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 22e: astore 14
      // 230: aload 14
      // 232: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 237: ifeq 29c
      // 23a: aload 14
      // 23c: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 241: checkcast a/r3
      // 244: iload 1
      // 245: ifle 2a8
      // 248: aload 10
      // 24a: ifnonnull 2a8
      // 24d: astore 15
      // 24f: aload 15
      // 251: aload 11
      // 253: invokevirtual a/r3.n (La/cp;)La/CN5;
      // 256: getfield a/CN5.L La/HO;
      // 259: aload 15
      // 25b: aload 12
      // 25d: if_acmpne 26f
      // 260: bipush 1
      // 261: goto 270
      // 264: ldc2_w -5461294860803611037
      // 267: lload 4
      // 269: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26e: athrow
      // 26f: bipush 0
      // 270: invokevirtual a/HO.B (Z)V
      // 273: aload 15
      // 275: aload 11
      // 277: invokevirtual a/r3.n (La/cp;)La/CN5;
      // 27a: getfield a/CN5.G La/HO;
      // 27d: aload 15
      // 27f: aload 13
      // 281: if_acmpne 293
      // 284: bipush 1
      // 285: goto 294
      // 288: ldc2_w -5461294860803611037
      // 28b: lload 4
      // 28d: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 292: athrow
      // 293: bipush 0
      // 294: invokevirtual a/HO.B (Z)V
      // 297: aload 10
      // 299: ifnull 230
      // 29c: aload 0
      // 29d: iload 2
      // 29e: ifle 241
      // 2a1: aload 12
      // 2a3: putfield a/UR.Y La/r3;
      // 2a6: aload 12
      // 2a8: aload 10
      // 2aa: ifnonnull 2c0
      // 2ad: ifnull 2dd
      // 2b0: goto 2be
      // 2b3: ldc2_w -5461294860803611037
      // 2b6: lload 4
      // 2b8: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bd: athrow
      // 2be: aload 12
      // 2c0: invokevirtual a/r3.e ()Z
      // 2c3: aload 10
      // 2c5: ifnonnull 2da
      // 2c8: ifeq 2dd
      // 2cb: goto 2d9
      // 2ce: ldc2_w -5461294860803611037
      // 2d1: lload 4
      // 2d3: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d8: athrow
      // 2d9: bipush 1
      // 2da: goto 2de
      // 2dd: bipush 0
      // 2de: istore 14
      // 2e0: aload 11
      // 2e2: getfield a/cp.L La/HO;
      // 2e5: iload 14
      // 2e7: invokevirtual a/HO.B (Z)V
      // 2ea: aload 0
      // 2eb: getfield a/UR.w La/qk;
      // 2ee: astore 15
      // 2f0: iload 14
      // 2f2: dup
      // 2f3: istore 17
      // 2f5: aload 10
      // 2f7: ifnonnull 346
      // 2fa: ifeq 327
      // 2fd: goto 30b
      // 300: ldc2_w -5461294860803611037
      // 303: lload 4
      // 305: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30a: athrow
      // 30b: iload 17
      // 30d: sipush 29170
      // 310: iload 2
      // 311: iflt 337
      // 314: ldc2_w 3288094325980151971
      // 317: lload 4
      // 319: lxor
      // 31a: invokedynamic g (IJ)I bsm=a/UR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31f: ixor
      // 320: istore 18
      // 322: aload 10
      // 324: ifnull 518
      // 327: iload 17
      // 329: sipush 26002
      // 32c: ldc2_w 5726780726285358293
      // 32f: lload 4
      // 331: lxor
      // 332: invokedynamic g (IJ)I bsm=a/UR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 337: ixor
      // 338: goto 346
      // 33b: ldc2_w -5461294860803611037
      // 33e: lload 4
      // 340: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 345: athrow
      // 346: istore 18
      // 348: aload 10
      // 34a: ifnull 518
      // 34d: lload 8
      // 34f: bipush 1
      // 350: anewarray 299
      // 353: dup_x2
      // 354: dup_x2
      // 355: pop
      // 356: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 359: bipush 0
      // 35a: swap
      // 35b: aastore
      // 35c: invokestatic a/UR.j ([Ljava/lang/Object;)Z
      // 35f: aload 10
      // 361: ifnonnull 3bb
      // 364: iload 1
      // 365: iflt 52c
      // 368: goto 376
      // 36b: ldc2_w -5461294860803611037
      // 36e: lload 4
      // 370: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 375: athrow
      // 376: dup
      // 377: iload 3
      // 378: ifle 3ac
      // 37b: istore 17
      // 37d: ifeq 39c
      // 380: iload 17
      // 382: sipush 29389
      // 385: ldc2_w 2500744798489133978
      // 388: lload 4
      // 38a: iload 1
      // 38b: iflt 525
      // 38e: lxor
      // 38f: invokedynamic g (IJ)I bsm=a/UR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 394: ixor
      // 395: istore 18
      // 397: aload 10
      // 399: ifnull 518
      // 39c: iload 17
      // 39e: sipush 5534
      // 3a1: ldc2_w 7361818230511936731
      // 3a4: lload 4
      // 3a6: lxor
      // 3a7: invokedynamic g (IJ)I bsm=a/UR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ac: ixor
      // 3ad: goto 3bb
      // 3b0: ldc2_w -5461294860803611037
      // 3b3: lload 4
      // 3b5: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ba: athrow
      // 3bb: istore 18
      // 3bd: iload 1
      // 3be: iflt 3c6
      // 3c1: aload 10
      // 3c3: ifnull 518
      // 3c6: aload 15
      // 3c8: aload 10
      // 3ca: ifnonnull 3ee
      // 3cd: goto 3db
      // 3d0: ldc2_w -5461294860803611037
      // 3d3: lload 4
      // 3d5: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3da: athrow
      // 3db: ifnull 450
      // 3de: goto 3ec
      // 3e1: ldc2_w -5461294860803611037
      // 3e4: lload 4
      // 3e6: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3eb: athrow
      // 3ec: aload 15
      // 3ee: invokevirtual a/qk.N ()I
      // 3f1: aload 10
      // 3f3: ifnonnull 440
      // 3f6: aload 0
      // 3f7: invokevirtual a/UR.J ()I
      // 3fa: swap
      // 3fb: iload 1
      // 3fc: ifle 431
      // 3ff: dup_x1
      // 400: istore 17
      // 402: if_icmpne 421
      // 405: iload 17
      // 407: sipush 9000
      // 40a: ldc2_w 8831999461019030136
      // 40d: lload 4
      // 40f: lxor
      // 410: invokedynamic g (IJ)I bsm=a/UR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 415: iload 3
      // 416: iflt 52b
      // 419: ixor
      // 41a: istore 18
      // 41c: aload 10
      // 41e: ifnull 518
      // 421: iload 17
      // 423: sipush 3051
      // 426: ldc2_w 5170121601761327805
      // 429: lload 4
      // 42b: lxor
      // 42c: invokedynamic g (IJ)I bsm=a/UR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 431: ixor
      // 432: goto 440
      // 435: ldc2_w -5461294860803611037
      // 438: lload 4
      // 43a: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43f: athrow
      // 440: istore 18
      // 442: aload 10
      // 444: ifnull 518
      // 447: aload 11
      // 449: getfield a/cp.t La/HO;
      // 44c: bipush 0
      // 44d: invokevirtual a/HO.B (Z)V
      // 450: getstatic a/an.L La/mx;
      // 453: invokeinterface a/mx.B ()La/z1; 1
      // 458: astore 16
      // 45a: aload 11
      // 45c: getfield a/cp.Y La/HO;
      // 45f: aload 16
      // 461: ifnull 473
      // 464: bipush 1
      // 465: goto 474
      // 468: ldc2_w -5461294860803611037
      // 46b: lload 4
      // 46d: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 472: athrow
      // 473: bipush 0
      // 474: invokevirtual a/HO.B (Z)V
      // 477: iload 3
      // 478: ifle 4ac
      // 47b: aload 10
      // 47d: ifnonnull 4ac
      // 480: aload 16
      // 482: ifnull 517
      // 485: goto 493
      // 488: ldc2_w -5461294860803611037
      // 48b: lload 4
      // 48d: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 492: athrow
      // 493: aload 11
      // 495: getfield a/cp.A La/LA;
      // 498: invokestatic a/v_.s ()Ljava/lang/String;
      // 49b: invokevirtual a/LA.M (Ljava/lang/CharSequence;)V
      // 49e: goto 4ac
      // 4a1: ldc2_w -5461294860803611037
      // 4a4: lload 4
      // 4a6: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ab: athrow
      // 4ac: aload 11
      // 4ae: getfield a/cp.D La/HO;
      // 4b1: getstatic a/an.L La/mx;
      // 4b4: invokeinterface a/mx.t ()Z 1
      // 4b9: aload 10
      // 4bb: ifnonnull 503
      // 4be: ifne 4f4
      // 4c1: goto 4cf
      // 4c4: ldc2_w -5461294860803611037
      // 4c7: lload 4
      // 4c9: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ce: athrow
      // 4cf: invokestatic a/ia.N ()La/ia;
      // 4d2: invokeinterface a/ia.q ()La/aa; 1
      // 4d7: aload 16
      // 4d9: invokeinterface a/z1.i ()Ljava/util/UUID; 1
      // 4de: invokeinterface a/aa.w (Ljava/util/UUID;)La/dH; 2
      // 4e3: ifnonnull 506
      // 4e6: goto 4f4
      // 4e9: ldc2_w -5461294860803611037
      // 4ec: lload 4
      // 4ee: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f3: athrow
      // 4f4: bipush 1
      // 4f5: goto 503
      // 4f8: ldc2_w -5461294860803611037
      // 4fb: lload 4
      // 4fd: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 502: athrow
      // 503: goto 507
      // 506: bipush 0
      // 507: invokevirtual a/HO.B (Z)V
      // 50a: aload 11
      // 50c: getfield a/cp.f La/Lu;
      // 50f: aload 16
      // 511: invokestatic a/E.p (La/CEs;)I
      // 514: invokevirtual a/Lu.r (I)V
      // 517: return
      // 518: iload 18
      // 51a: iload 17
      // 51c: ixor
      // 51d: sipush 9000
      // 520: ldc2_w 8831999461019030136
      // 523: lload 4
      // 525: lxor
      // 526: invokedynamic g (IJ)I bsm=a/UR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52b: ixor
      // 52c: tableswitch 40 0 5 -229 -479 -358 -229 -229 -220
      // 554: aconst_null
      // 555: athrow
      // try (39 -> 46): 47 a/Pl
      // try (41 -> 53): 54 a/Pl
      // try (51 -> 59): 59 a/Pl
      // try (64 -> 82): 82 a/Pl
      // try (122 -> 127): 128 a/Pl
      // try (125 -> 133): 134 a/Pl
      // try (140 -> 147): 148 a/Pl
      // try (145 -> 153): 154 a/Pl
      // try (158 -> 164): 165 a/Pl
      // try (162 -> 170): 171 a/Pl
      // try (175 -> 180): 181 a/Pl
      // try (187 -> 192): 193 a/Pl
      // try (197 -> 202): 203 a/Pl
      // try (208 -> 212): 213 a/Pl
      // try (210 -> 218): 219 a/Pl
      // try (243 -> 252): 252 a/Pl
      // try (257 -> 267): 267 a/Pl
      // try (281 -> 284): 285 a/Pl
      // try (290 -> 294): 295 a/Pl
      // try (313 -> 316): 317 a/Pl
      // try (331 -> 340): 341 a/Pl
      // try (346 -> 361): 364 a/Pl
      // try (383 -> 392): 393 a/Pl
      // try (400 -> 405): 406 a/Pl
      // try (402 -> 411): 412 a/Pl
      // try (438 -> 447): 448 a/Pl
      // try (462 -> 468): 468 a/Pl
      // try (473 -> 480): 481 a/Pl
      // try (478 -> 489): 490 a/Pl
      // try (494 -> 501): 502 a/Pl
      // try (500 -> 512): 513 a/Pl
      // try (506 -> 518): 519 a/Pl
   }

   @EventHandler(priority = Priority.NORMAL)
   public void i(JR param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/UR.b J
      // 03: ldc2_w 138873409573808
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -7805789831391608004
      // 0b: lload 2
      // 0c: invokedynamic X (JJ)[I bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: invokevirtual a/UR.b ()La/cm;
      // 15: checkcast a/cp
      // 18: astore 5
      // 1a: astore 4
      // 1c: aload 1
      // 1d: invokevirtual a/JR.w ()Z
      // 20: ifne 7b
      // 23: aload 5
      // 25: aload 4
      // 27: ifnonnull 49
      // 2a: goto 37
      // 2d: ldc2_w -7805648906111008262
      // 30: lload 2
      // 31: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: ifnull 7b
      // 3a: goto 47
      // 3d: ldc2_w -7805648906111008262
      // 40: lload 2
      // 41: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: aload 5
      // 49: getfield a/cp.t La/HO;
      // 4c: invokevirtual a/HO.H ()Z
      // 4f: ifeq 7b
      // 52: aload 1
      // 53: aload 4
      // 55: ifnonnull 90
      // 58: goto 65
      // 5b: ldc2_w -7805648906111008262
      // 5e: lload 2
      // 5f: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: invokevirtual a/JR.H ()La/aW;
      // 68: getstatic a/aW.k La/aW;
      // 6b: if_acmpeq 86
      // 6e: goto 7b
      // 71: ldc2_w -7805648906111008262
      // 74: lload 2
      // 75: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: return
      // 7c: ldc2_w -7805648906111008262
      // 7f: lload 2
      // 80: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: athrow
      // 86: aload 5
      // 88: getfield a/cp.t La/HO;
      // 8b: bipush 0
      // 8c: invokevirtual a/HO.B (Z)V
      // 8f: aload 1
      // 90: bipush 1
      // 91: invokevirtual a/JR.e (Z)V
      // 94: return
      // try (12 -> 18): 19 a/Pl
      // try (15 -> 24): 25 a/Pl
      // try (30 -> 36): 37 a/Pl
      // try (33 -> 44): 45 a/Pl
      // try (41 -> 50): 50 a/Pl
   }

   private static boolean j(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 1
      // 0b: pop
      // 0c: getstatic a/UR.b J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: ldc2_w 6223808350787192527
      // 15: lload 1
      // 16: invokedynamic X (JJ)[I bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: invokestatic a/ia.N ()La/ia;
      // 1e: invokeinterface a/ia.g ()La/eq; 1
      // 23: astore 4
      // 25: astore 3
      // 26: aload 4
      // 28: aload 3
      // 29: ifnonnull 58
      // 2c: invokeinterface a/eq.P ()La/CT; 1
      // 31: getstatic a/CT.n La/CT;
      // 34: if_acmpeq 87
      // 37: goto 44
      // 3a: ldc2_w 6223948932731208713
      // 3d: lload 1
      // 3e: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: athrow
      // 44: aload 4
      // 46: invokeinterface a/eq.V ()Ljava/lang/Object; 1
      // 4b: goto 58
      // 4e: ldc2_w 6223948932731208713
      // 51: lload 1
      // 52: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: instanceof a/lK
      // 5b: aload 3
      // 5c: ifnonnull 95
      // 5f: ifne 87
      // 62: goto 6f
      // 65: ldc2_w 6223948932731208713
      // 68: lload 1
      // 69: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: getstatic a/an.L La/mx;
      // 72: invokeinterface a/mx.B ()La/z1; 1
      // 77: ifnonnull 98
      // 7a: goto 87
      // 7d: ldc2_w 6223948932731208713
      // 80: lload 1
      // 81: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: athrow
      // 87: bipush 1
      // 88: goto 95
      // 8b: ldc2_w 6223948932731208713
      // 8e: lload 1
      // 8f: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/UR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: athrow
      // 95: goto 99
      // 98: bipush 0
      // 99: ireturn
      // try (19 -> 25): 26 a/Pl
      // try (22 -> 32): 33 a/Pl
      // try (37 -> 41): 42 a/Pl
      // try (40 -> 49): 50 a/Pl
      // try (46 -> 55): 56 a/Pl
   }

   private void o(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var10001 = var2 ^ 40116494570823L;
      int var4 = (int)((var2 ^ 40116494570823L) >>> 32);
      int var5 = (int)((var2 ^ 40116494570823L) << 32 >>> 48);
      int var6 = (int)(var10001 << 48 >>> 48);

      try {
         if (!this.t.C(c<"h">(12039, 1335442036656993745L ^ var2))) {
            return;
         }
      } catch (Pl var8) {
         throw d<"X">(var8, -8520251432852235369L, var2);
      }

      nQ var7 = ia.N().J();
      var7.Y(var7.s() / 2, var7.T() - a<"g">(27292, 6467216486614853179L ^ var2), var4x -> {
         long var5x = ((long)var4 << 32 | (long)var5 << 48 >>> 32 | (long)var6 << 48 >>> 48) ^ b;
         int[] var7x = d<"X">(-7162613999164453879L, var5x);

         UR var10000;
         int var10001x;
         label22: {
            label21: {
               try {
                  var10000 = this;
                  float var9x;
                  var10001x = (var9x = (var4x.W() + var4x.Z() + var4x.e()) / 3.0F - 70.0F) == 0.0F ? 0 : (var9x < 0.0F ? -1 : 1);
                  if (var7x != null) {
                     break label22;
                  }

                  if (var10001x > 0) {
                     break label21;
                  }
               } catch (Pl var8x) {
                  throw d<"X">(var8x, -7162473108244640049L, var5x);
               }

               var10001x = 0;
               break label22;
            }

            var10001x = 1;
         }

         var10000.H = (boolean)var10001x;
      });
      this.t.W();
   }

   public static void y(String var0) {
      G = var0;
   }

   public static String E() {
      return G;
   }

   static {
      long var25 = b ^ 13333706275353L;
      d();
      if (d<"X">(-430801826664897943L, var25) != null) {
         d<"X">("W1J2Jc", -431091663802076751L, var25);
      }

      Cipher var22;
      Cipher var10000 = var22 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var23 = 1; var23 < 8; var23++) {
         var10003[var23] = (byte)(var25 << var23 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var24 = var22.doFinal("0KN\u0096~\u0093[T".getBytes("ISO-8859-1"));
      String var36 = a(var24).intern();
      int var10001 = -1;
      d = var36;
      i = new HashMap(13);
      Cipher var11;
      var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var25 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var17 = new long[22];
      int var14 = 0;
      String var15 = " Ð9\u0091(\u0005ªÌ]rjÿW\u001dû0s\u0014°Ä\u009fí\u0001oÓ\u008f¿\u0012\u001f®XpÆ»¬Í#ôÍl\u0003]xN\u0083Þ\u009dòËfÚL\u009aoGV¹á\u0001P8Q\u0080\bí\u0097ÇcH\u0085)Å×o½éNò|g\u0097ÕOï:«Á:]6>n\u0014è\u008dÁ}p°ßð\u0092ÔÎC+ó\u009føksÞ\u008bN>8¦\n\u0002{CôÕ±QýQÔÝd&w<°þ,\u000f¶\u008c<öëçcXDoæ¥)\b\u0080Ycm\u0094>{\u008d¶";
      int var16 = " Ð9\u0091(\u0005ªÌ]rjÿW\u001dû0s\u0014°Ä\u009fí\u0001oÓ\u008f¿\u0012\u001f®XpÆ»¬Í#ôÍl\u0003]xN\u0083Þ\u009dòËfÚL\u009aoGV¹á\u0001P8Q\u0080\bí\u0097ÇcH\u0085)Å×o½éNò|g\u0097ÕOï:«Á:]6>n\u0014è\u008dÁ}p°ßð\u0092ÔÎC+ó\u009føksÞ\u008bN>8¦\n\u0002{CôÕ±QýQÔÝd&w<°þ,\u000f¶\u008c<öëçcXDoæ¥)\b\u0080Ycm\u0094>{\u008d¶"
         .length();
      byte var13 = 0;

      label51:
      while (true) {
         var10001 = var13;
         var13 += 8;
         byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
         long[] var29 = var17;
         var10001 = var14++;
         long var38 = (var18[0] & 255L) << 56
            | (var18[1] & 255L) << 48
            | (var18[2] & 255L) << 40
            | (var18[3] & 255L) << 32
            | (var18[4] & 255L) << 24
            | (var18[5] & 255L) << 16
            | (var18[6] & 255L) << 8
            | var18[7] & 255L;
         byte var42 = -1;

         while (true) {
            long var19 = var38;
            byte[] var21 = var11.doFinal(
               new byte[]{
                  (byte)(var19 >>> 56),
                  (byte)(var19 >>> 48),
                  (byte)(var19 >>> 40),
                  (byte)(var19 >>> 32),
                  (byte)(var19 >>> 24),
                  (byte)(var19 >>> 16),
                  (byte)(var19 >>> 8),
                  (byte)var19
               }
            );
            long var46 = (var21[0] & 255L) << 56
               | (var21[1] & 255L) << 48
               | (var21[2] & 255L) << 40
               | (var21[3] & 255L) << 32
               | (var21[4] & 255L) << 24
               | (var21[5] & 255L) << 16
               | (var21[6] & 255L) << 8
               | var21[7] & 255L;
            switch (var42) {
               case 0:
                  var29[var10001] = var46;
                  if (var13 >= var16) {
                     c = var17;
                     f = new ConcurrentHashMap();
                     e = a<"g">(23184, var25 ^ 2474128672341960166L);
                     p = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var25 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "R\u0085[È}3×\u008f\u0017\u0002y\u0011ëà\u0087G";
                     int var5 = "R\u0085[È}3×\u008f\u0017\u0002y\u0011ëà\u0087G".length();
                     byte var2 = 0;

                     do {
                        int var34 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                        var34 = var3++;
                        long var8 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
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
                        var46 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var45 = -1;
                        var6[var34] = var46;
                     } while (var2 < var5);

                     j = var6;
                     k = new ConcurrentHashMap();
                     J = c<"h">(3203, var25 ^ 6944360259640501648L);
                     return;
                  }
                  break;
               default:
                  var29[var10001] = var46;
                  if (var13 < var16) {
                     continue label51;
                  }

                  var15 = "Â\u00122nþ¬SÀ\rqÁf;\u008c©È";
                  var16 = "Â\u00122nþ¬SÀ\rqÁf;\u008c©È".length();
                  var13 = 0;
            }

            byte var33 = var13;
            var13 += 8;
            var18 = var15.substring(var33, var13).getBytes("ISO-8859-1");
            var29 = var17;
            var10001 = var14++;
            var38 = (var18[0] & 255L) << 56
               | (var18[1] & 255L) << 48
               | (var18[2] & 255L) << 40
               | (var18[3] & 255L) << 32
               | (var18[4] & 255L) << 24
               | (var18[5] & 255L) << 16
               | (var18[6] & 255L) << 8
               | var18[7] & 255L;
            var42 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 1377;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = f.get(var14);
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
      long var5 = c[var3];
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
      Object[] var9 = (Object[])i.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            i.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/UR", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = f.putIfAbsent(var14, var17);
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

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("b", 0, var4, var5, var7));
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
         throw new RuntimeException("a/UR" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 21268;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = k.get(var14);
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
      Object[] var9 = (Object[])p.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            p.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/UR", var15);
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
      var10000 = k.putIfAbsent(var14, var17);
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

   private static long c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = c(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/UR" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (s[var4] != null) {
         return var4;
      }

      Object var5 = r[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 60;
         case 1 -> 7;
         case 2 -> 48;
         case 3 -> 0;
         case 4 -> 63;
         case 5 -> 4;
         case 6 -> 21;
         case 7 -> 46;
         case 8 -> 9;
         case 9 -> 33;
         case 10 -> 41;
         case 11 -> 30;
         case 12 -> 29;
         case 13 -> 35;
         case 14 -> 47;
         case 15 -> 2;
         case 16 -> 14;
         case 17 -> 42;
         case 18 -> 43;
         case 19 -> 50;
         case 20 -> 61;
         case 21 -> 54;
         case 22 -> 18;
         case 23 -> 55;
         case 24 -> 11;
         case 25 -> 52;
         case 26 -> 15;
         case 27 -> 10;
         case 28 -> 45;
         case 29 -> 51;
         case 30 -> 12;
         case 31 -> 34;
         case 32 -> 56;
         case 33 -> 40;
         case 34 -> 25;
         case 35 -> 57;
         case 36 -> 38;
         case 37 -> 26;
         case 38 -> 53;
         case 39 -> 39;
         case 40 -> 13;
         case 41 -> 24;
         case 42 -> 59;
         case 43 -> 19;
         case 44 -> 31;
         case 45 -> 5;
         case 46 -> 20;
         case 47 -> 8;
         case 48 -> 28;
         case 49 -> 49;
         case 50 -> 22;
         case 51 -> 44;
         case 52 -> 16;
         case 53 -> 37;
         case 54 -> 23;
         case 55 -> 36;
         case 56 -> 62;
         case 57 -> 27;
         case 58 -> 6;
         case 59 -> 1;
         case 60 -> 32;
         case 61 -> 17;
         case 62 -> 3;
         default -> 58;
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

      s[var4] = new String(var13);
      return var4;
   }

   private static void d() {
      r[0] = "P\u0014-o[";
      r[1] = "!t";
      r[2] = "\u0014tk[";
      r[3] = "\u0015N|%";
      r[4] = "F\u000fo@ALM\u0000~\u000f<T^\u0007wF";
      r[5] = void.class;
      s[5] = "java/lang/Void";
      r[6] = "d#!J";
      r[7] = boolean.class;
      s[7] = "java/lang/Boolean";
      r[8] = "\u0004\u001c>$\u0002^\u000f\u0013/kcP\u0004\u0018+1";
      r[9] = "?\u0000\u0003;x\u0010f\u0002\u0019&\u0000Q\u0006ID2j\u0018<\u0013E'a =\u0011By:\u0011;\u0013\u00031\u0000";
      r[10] = "\nvY\u0007\u001d\u0012\u000e4\u0010\u000b\u007f862\u0000@\u001a\t_~\u0001\u0005Aq";
      r[11] = "\fjD??#\b(\r3]80.\u001dx88Yb\u001c=c@\u000bp@qgq\rr\u00019]";
      r[12] = "itD\u0010n\u0003vu\u0019pu}>qN\u001dwLh|PA\u000b";
      r[13] = "4\u0017N`U\\m\u0015T}-!\r^\tiGT7\u0004\b|Ll";
      r[14] = "$i\u0015\u0016az}k\u000f\u000b\u0019#\u001d!\t^!1\"+\u0015^$J'{S\\bu-gSY\u0019";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = r[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(s[var4], false, UR.class.getClassLoader());
            r[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = f(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = r[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = s[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            r[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  r[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(582104448579057L, 0L);
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = f(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = r[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = s[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = e(var23, var10, var15, var13, var14);
         if (var26 != null) {
            r[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(582104448579057L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = f(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  r[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(582104448579057L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'a' && var8 != 250 && var8 != 212 && var8 != 'd') {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)r[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'G') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'X') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)r[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'a') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 250) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 212) {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/UR" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
