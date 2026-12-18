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
import org.jspecify.annotations.Nullable;

public class CFd {
   private final A1 c;
   private final vZ a;
   private final CNw S;
   private final CNw B;
   private final CNw U;
   private ai e;
   private L9<CNw> p;
   private pD N;
   private @Nullable t w;
   private boolean o;
   private boolean v;
   private @Nullable pD l;
   private long i;
   private static boolean O;
   private static final long b = odd.mc(MethodHandles.lookup().lookupClass());
   private static final long[] d;
   private static final ConcurrentMap f;
   private static final Map g = new HashMap(13);
   private static final Object[] h = new Object[104];
   private static final String[] j = new String[104];

   private CFd(char var1, short var2, A1 var3, int var4, pD var5, vZ var6) {
      long var7 = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var4 << 32 >>> 32) ^ b;
      long var9 = var7 ^ 80747138036120L;
      super();
      this.o = (boolean)a<"u">(16001, 7808750258524089573L ^ var7);
      this.c = Objects.requireNonNull(var3, null);
      this.a = Objects.requireNonNull(var6, null);
      this.S = new CNw(Objects.requireNonNull(var5, null));
      this.B = new CNw(var5);
      this.U = new CNw(var5);
      this.N = var5;
      b<"w">(this, new Object[]{var9}, 4189673811500539226L, var7);
   }

   public static CFd j(A1 var0, pD var1, vZ var2) {
      long var3 = b ^ 18515928401285L;
      long var10001 = var3 ^ 40921478201271L;
      int var5 = (int)((var3 ^ 40921478201271L) >>> 48);
      int var6 = (int)((var3 ^ 40921478201271L) << 16 >>> 48);
      int var7 = (int)(var10001 << 32 >>> 32);
      return new CFd((char)var5, (short)var6, var0, var7, var1, var2);
   }

   public void E(pD param1, t param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CFd.b J
      // 003: ldc2_w 133646632790344
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 108706002707335
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 107175326108833
      // 014: lxor
      // 015: lstore 7
      // 017: dup2
      // 018: ldc2_w 87233715244659
      // 01b: lxor
      // 01c: lstore 9
      // 01e: dup2
      // 01f: ldc2_w 40909275414602
      // 022: lxor
      // 023: lstore 11
      // 025: dup2
      // 026: ldc2_w 54253183010306
      // 029: lxor
      // 02a: lstore 13
      // 02c: dup2
      // 02d: ldc2_w 110674842479490
      // 030: lxor
      // 031: lstore 15
      // 033: pop2
      // 034: aload 1
      // 035: aconst_null
      // 036: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 039: pop
      // 03a: aload 2
      // 03b: aconst_null
      // 03c: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 03f: pop
      // 040: aload 0
      // 041: lload 5
      // 043: bipush 1
      // 044: anewarray 4
      // 047: dup_x2
      // 048: dup_x2
      // 049: pop
      // 04a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 04d: bipush 0
      // 04e: swap
      // 04f: aastore
      // 050: ldc2_w 6935530320794642710
      // 053: lload 3
      // 054: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: aload 2
      // 05a: instanceof a/zy
      // 05d: ifne 074
      // 060: aload 2
      // 061: instanceof a/N0
      // 064: ifeq 08c
      // 067: goto 074
      // 06a: ldc2_w 6935240800116782118
      // 06d: lload 3
      // 06e: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: athrow
      // 074: new java/lang/IllegalArgumentException
      // 077: dup
      // 078: aload 2
      // 079: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 07c: pop
      // 07d: aconst_null
      // 07e: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 081: athrow
      // 082: ldc2_w 6935240800116782118
      // 085: lload 3
      // 086: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: athrow
      // 08c: aload 2
      // 08d: aload 0
      // 08e: getfield a/CFd.w La/t;
      // 091: invokeinterface a/t.equals (Ljava/lang/Object;)Z 2
      // 096: ifeq 0d3
      // 099: aload 1
      // 09a: aload 0
      // 09b: getfield a/CFd.N La/pD;
      // 09e: if_acmpeq 0c8
      // 0a1: goto 0ae
      // 0a4: ldc2_w 6935240800116782118
      // 0a7: lload 3
      // 0a8: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: athrow
      // 0ae: aload 1
      // 0af: aload 0
      // 0b0: getfield a/CFd.N La/pD;
      // 0b3: invokeinterface a/pD.equals (Ljava/lang/Object;)Z 2
      // 0b8: ifeq 0d3
      // 0bb: goto 0c8
      // 0be: ldc2_w 6935240800116782118
      // 0c1: lload 3
      // 0c2: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: athrow
      // 0c8: return
      // 0c9: ldc2_w 6935240800116782118
      // 0cc: lload 3
      // 0cd: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: athrow
      // 0d3: aload 0
      // 0d4: lload 7
      // 0d6: bipush 1
      // 0d7: anewarray 4
      // 0da: dup_x2
      // 0db: dup_x2
      // 0dc: pop
      // 0dd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e0: bipush 0
      // 0e1: swap
      // 0e2: aastore
      // 0e3: ldc2_w 6934808956977839349
      // 0e6: lload 3
      // 0e7: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: aload 0
      // 0ed: getfield a/CFd.B La/CNw;
      // 0f0: aload 1
      // 0f1: ldc2_w 6934381236017414068
      // 0f4: lload 3
      // 0f5: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: aload 0
      // 0fb: getfield a/CFd.S La/CNw;
      // 0fe: aload 0
      // 0ff: getfield a/CFd.B La/CNw;
      // 102: ldc2_w 6931164902566639089
      // 105: lload 3
      // 106: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: ifeq 12d
      // 10e: aload 0
      // 10f: getfield a/CFd.p La/L9;
      // 112: aload 0
      // 113: getfield a/CFd.B La/CNw;
      // 116: aload 2
      // 117: ldc2_w 6934510575447933959
      // 11a: lload 3
      // 11b: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: goto 359
      // 123: ldc2_w 6935240800116782118
      // 126: lload 3
      // 127: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: athrow
      // 12d: aload 0
      // 12e: getfield a/CFd.S La/CNw;
      // 131: lload 11
      // 133: dup2_x1
      // 134: pop2
      // 135: aload 0
      // 136: getfield a/CFd.B La/CNw;
      // 139: bipush 3
      // 13a: anewarray 4
      // 13d: dup_x1
      // 13e: swap
      // 13f: bipush 2
      // 140: swap
      // 141: aastore
      // 142: dup_x1
      // 143: swap
      // 144: bipush 1
      // 145: swap
      // 146: aastore
      // 147: dup_x2
      // 148: dup_x2
      // 149: pop
      // 14a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 14d: bipush 0
      // 14e: swap
      // 14f: aastore
      // 150: ldc2_w 6928353132637366182
      // 153: lload 3
      // 154: invokedynamic B (Ljava/lang/Object;JJ)Z bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: ifeq 244
      // 15c: aload 0
      // 15d: getfield a/CFd.S La/CNw;
      // 160: bipush 0
      // 161: ldc2_w 6927668097307909933
      // 164: lload 3
      // 165: invokedynamic w (Ljava/lang/Object;IJJ)D bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: dstore 17
      // 16c: aload 0
      // 16d: getfield a/CFd.S La/CNw;
      // 170: bipush 0
      // 171: ldc2_w 6934625440158026372
      // 174: lload 3
      // 175: invokedynamic w (Ljava/lang/Object;IJJ)D bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: dstore 19
      // 17c: aload 0
      // 17d: getfield a/CFd.S La/CNw;
      // 180: bipush 0
      // 181: ldc2_w 6931427955958562267
      // 184: lload 3
      // 185: invokedynamic w (Ljava/lang/Object;IJJ)D bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: dstore 21
      // 18c: aload 0
      // 18d: getfield a/CFd.S La/CNw;
      // 190: bipush 0
      // 191: ldc2_w 6928093003700589789
      // 194: lload 3
      // 195: invokedynamic w (Ljava/lang/Object;IJJ)D bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: dstore 23
      // 19c: aload 0
      // 19d: getfield a/CFd.S La/CNw;
      // 1a0: ldc2_w 6931479905566088903
      // 1a3: lload 3
      // 1a4: invokedynamic w (Ljava/lang/Object;JJ)D bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: dstore 25
      // 1ab: aload 0
      // 1ac: getfield a/CFd.S La/CNw;
      // 1af: aload 0
      // 1b0: getfield a/CFd.B La/CNw;
      // 1b3: ldc2_w 6934071840297943213
      // 1b6: lload 3
      // 1b7: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: aload 0
      // 1bd: getfield a/CFd.S La/CNw;
      // 1c0: dload 17
      // 1c2: dload 19
      // 1c4: lload 13
      // 1c6: dload 21
      // 1c8: dload 23
      // 1ca: dload 25
      // 1cc: bipush 7
      // 1ce: anewarray 4
      // 1d1: dup_x2
      // 1d2: dup_x2
      // 1d3: pop
      // 1d4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1d7: bipush 6
      // 1d9: swap
      // 1da: aastore
      // 1db: dup_x2
      // 1dc: dup_x2
      // 1dd: pop
      // 1de: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1e1: bipush 5
      // 1e2: swap
      // 1e3: aastore
      // 1e4: dup_x2
      // 1e5: dup_x2
      // 1e6: pop
      // 1e7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1ea: bipush 4
      // 1eb: swap
      // 1ec: aastore
      // 1ed: dup_x2
      // 1ee: dup_x2
      // 1ef: pop
      // 1f0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1f3: bipush 3
      // 1f4: swap
      // 1f5: aastore
      // 1f6: dup_x2
      // 1f7: dup_x2
      // 1f8: pop
      // 1f9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1fc: bipush 2
      // 1fd: swap
      // 1fe: aastore
      // 1ff: dup_x2
      // 200: dup_x2
      // 201: pop
      // 202: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 205: bipush 1
      // 206: swap
      // 207: aastore
      // 208: dup_x1
      // 209: swap
      // 20a: bipush 0
      // 20b: swap
      // 20c: aastore
      // 20d: ldc2_w 6931388525128676347
      // 210: lload 3
      // 211: invokedynamic B (Ljava/lang/Object;JJ)V bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 216: aload 0
      // 217: lload 15
      // 219: bipush 1
      // 21a: anewarray 4
      // 21d: dup_x2
      // 21e: dup_x2
      // 21f: pop
      // 220: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 223: bipush 0
      // 224: swap
      // 225: aastore
      // 226: ldc2_w 6935151975011862336
      // 229: lload 3
      // 22a: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22f: aload 0
      // 230: getfield a/CFd.p La/L9;
      // 233: aload 0
      // 234: getfield a/CFd.B La/CNw;
      // 237: aload 2
      // 238: ldc2_w 6934510575447933959
      // 23b: lload 3
      // 23c: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 241: goto 359
      // 244: aload 0
      // 245: getfield a/CFd.B La/CNw;
      // 248: lload 11
      // 24a: dup2_x1
      // 24b: pop2
      // 24c: aload 0
      // 24d: getfield a/CFd.S La/CNw;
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
      // 267: ldc2_w 6928353132637366182
      // 26a: lload 3
      // 26b: invokedynamic B (Ljava/lang/Object;JJ)Z bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 270: ifeq 33a
      // 273: aload 0
      // 274: getfield a/CFd.U La/CNw;
      // 277: aload 0
      // 278: getfield a/CFd.S La/CNw;
      // 27b: ldc2_w 6934071840297943213
      // 27e: lload 3
      // 27f: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 284: aload 0
      // 285: getfield a/CFd.U La/CNw;
      // 288: aload 0
      // 289: getfield a/CFd.B La/CNw;
      // 28c: bipush 0
      // 28d: ldc2_w 6927668097307909933
      // 290: lload 3
      // 291: invokedynamic w (Ljava/lang/Object;IJJ)D bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 296: aload 0
      // 297: getfield a/CFd.B La/CNw;
      // 29a: bipush 0
      // 29b: ldc2_w 6934625440158026372
      // 29e: lload 3
      // 29f: invokedynamic w (Ljava/lang/Object;IJJ)D bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a4: aload 0
      // 2a5: getfield a/CFd.B La/CNw;
      // 2a8: bipush 0
      // 2a9: ldc2_w 6931427955958562267
      // 2ac: lload 3
      // 2ad: invokedynamic w (Ljava/lang/Object;IJJ)D bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b2: lload 13
      // 2b4: dup2_x2
      // 2b5: pop2
      // 2b6: aload 0
      // 2b7: getfield a/CFd.B La/CNw;
      // 2ba: bipush 0
      // 2bb: ldc2_w 6928093003700589789
      // 2be: lload 3
      // 2bf: invokedynamic w (Ljava/lang/Object;IJJ)D bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c4: aload 0
      // 2c5: getfield a/CFd.B La/CNw;
      // 2c8: ldc2_w 6931479905566088903
      // 2cb: lload 3
      // 2cc: invokedynamic w (Ljava/lang/Object;JJ)D bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d1: bipush 7
      // 2d3: anewarray 4
      // 2d6: dup_x2
      // 2d7: dup_x2
      // 2d8: pop
      // 2d9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2dc: bipush 6
      // 2de: swap
      // 2df: aastore
      // 2e0: dup_x2
      // 2e1: dup_x2
      // 2e2: pop
      // 2e3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2e6: bipush 5
      // 2e7: swap
      // 2e8: aastore
      // 2e9: dup_x2
      // 2ea: dup_x2
      // 2eb: pop
      // 2ec: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2ef: bipush 4
      // 2f0: swap
      // 2f1: aastore
      // 2f2: dup_x2
      // 2f3: dup_x2
      // 2f4: pop
      // 2f5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2f8: bipush 3
      // 2f9: swap
      // 2fa: aastore
      // 2fb: dup_x2
      // 2fc: dup_x2
      // 2fd: pop
      // 2fe: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 301: bipush 2
      // 302: swap
      // 303: aastore
      // 304: dup_x2
      // 305: dup_x2
      // 306: pop
      // 307: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 30a: bipush 1
      // 30b: swap
      // 30c: aastore
      // 30d: dup_x1
      // 30e: swap
      // 30f: bipush 0
      // 310: swap
      // 311: aastore
      // 312: ldc2_w 6931388525128676347
      // 315: lload 3
      // 316: invokedynamic B (Ljava/lang/Object;JJ)V bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31b: aload 0
      // 31c: getfield a/CFd.p La/L9;
      // 31f: aload 0
      // 320: getfield a/CFd.U La/CNw;
      // 323: aload 2
      // 324: ldc2_w 6934510575447933959
      // 327: lload 3
      // 328: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32d: goto 359
      // 330: ldc2_w 6935240800116782118
      // 333: lload 3
      // 334: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 339: athrow
      // 33a: aload 0
      // 33b: aload 2
      // 33c: lload 9
      // 33e: bipush 2
      // 33f: anewarray 4
      // 342: dup_x2
      // 343: dup_x2
      // 344: pop
      // 345: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 348: bipush 1
      // 349: swap
      // 34a: aastore
      // 34b: dup_x1
      // 34c: swap
      // 34d: bipush 0
      // 34e: swap
      // 34f: aastore
      // 350: ldc2_w 6934232148804212256
      // 353: lload 3
      // 354: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 359: aload 0
      // 35a: aload 1
      // 35b: putfield a/CFd.N La/pD;
      // 35e: aload 0
      // 35f: aload 2
      // 360: putfield a/CFd.w La/t;
      // 363: aload 0
      // 364: sipush 25558
      // 367: ldc2_w 7178385332778068905
      // 36a: lload 3
      // 36b: lxor
      // 36c: invokedynamic u (IJ)I bsm=a/CFd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 371: putfield a/CFd.o Z
      // 374: return
      // try (30 -> 58): 59 java/lang/IllegalArgumentException
      // try (55 -> 71): 71 java/lang/IllegalArgumentException
      // try (75 -> 84): 85 java/lang/IllegalArgumentException
      // try (80 -> 94): 95 java/lang/IllegalArgumentException
      // try (89 -> 100): 100 java/lang/IllegalArgumentException
      // try (104 -> 141): 141 java/lang/IllegalArgumentException
      // try (299 -> 431): 431 java/lang/IllegalArgumentException
   }

   public void n(pD param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CFd.b J
      // 003: ldc2_w 134324158534074
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 107175967890293
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 38720146967439
      // 014: lxor
      // 015: lstore 6
      // 017: pop2
      // 018: aload 1
      // 019: aconst_null
      // 01a: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 01d: pop
      // 01e: ldc2_w -2821828792741418245
      // 021: lload 2
      // 022: invokedynamic B (JJ)Z bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: aload 0
      // 028: lload 4
      // 02a: bipush 1
      // 02b: anewarray 4
      // 02e: dup_x2
      // 02f: dup_x2
      // 030: pop
      // 031: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 034: bipush 0
      // 035: swap
      // 036: aastore
      // 037: ldc2_w -2824329041438715420
      // 03a: lload 2
      // 03b: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: istore 8
      // 042: aload 0
      // 043: getfield a/CFd.B La/CNw;
      // 046: aload 1
      // 047: ldc2_w -2825483915632834746
      // 04a: lload 2
      // 04b: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: aload 0
      // 051: getfield a/CFd.p La/L9;
      // 054: aload 0
      // 055: iload 8
      // 057: ifne 08c
      // 05a: getfield a/CFd.S La/CNw;
      // 05d: aload 0
      // 05e: getfield a/CFd.B La/CNw;
      // 061: ldc2_w -2827571832432882429
      // 064: lload 2
      // 065: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: ifeq 08b
      // 06d: goto 07a
      // 070: ldc2_w -2824619650588734252
      // 073: lload 2
      // 074: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: athrow
      // 07a: aload 0
      // 07b: getfield a/CFd.B La/CNw;
      // 07e: goto 08f
      // 081: ldc2_w -2824619650588734252
      // 084: lload 2
      // 085: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: athrow
      // 08b: aload 0
      // 08c: getfield a/CFd.S La/CNw;
      // 08f: ldc2_w -2825345594870083927
      // 092: lload 2
      // 093: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: aload 0
      // 099: lload 6
      // 09b: bipush 1
      // 09c: anewarray 4
      // 09f: dup_x2
      // 0a0: dup_x2
      // 0a1: pop
      // 0a2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a5: bipush 0
      // 0a6: swap
      // 0a7: aastore
      // 0a8: ldc2_w -2824805236200022116
      // 0ab: lload 2
      // 0ac: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: aload 0
      // 0b2: aload 1
      // 0b3: putfield a/CFd.N La/pD;
      // 0b6: aload 0
      // 0b7: aconst_null
      // 0b8: putfield a/CFd.w La/t;
      // 0bb: aload 0
      // 0bc: sipush 16001
      // 0bf: ldc2_w 7808800312995843597
      // 0c2: lload 2
      // 0c3: lxor
      // 0c4: invokedynamic u (IJ)I bsm=a/CFd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: putfield a/CFd.o Z
      // 0cc: iload 8
      // 0ce: ifeq 102
      // 0d1: ldc2_w -2825584891429099733
      // 0d4: lload 2
      // 0d5: invokedynamic B (JJ)Z bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: ifeq 0f8
      // 0dd: goto 0ea
      // 0e0: ldc2_w -2824619650588734252
      // 0e3: lload 2
      // 0e4: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: athrow
      // 0ea: bipush 0
      // 0eb: goto 0f9
      // 0ee: ldc2_w -2824619650588734252
      // 0f1: lload 2
      // 0f2: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: athrow
      // 0f8: bipush 1
      // 0f9: ldc2_w -2821895803223340298
      // 0fc: lload 2
      // 0fd: invokedynamic B (ZJJ)V bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: return
      // try (36 -> 54): 55 java/lang/IllegalArgumentException
      // try (47 -> 62): 62 java/lang/IllegalArgumentException
      // try (68 -> 104): 105 java/lang/IllegalArgumentException
      // try (100 -> 111): 111 java/lang/IllegalArgumentException
   }

   public CNw G() {
      long var1 = b ^ 131447768104746L;
      long var3 = var1 ^ 122568344951491L;
      b<"w">(this, new Object[]{var3}, -693719264925259113L, var1);
      return this.S;
   }

   public pD W() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CFd.b J
      // 03: ldc2_w 97391362399938
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 70811304082219
      // 0d: lxor
      // 0e: lstore 3
      // 0f: dup2
      // 10: ldc2_w 74237629611058
      // 13: lxor
      // 14: lstore 5
      // 16: pop2
      // 17: aload 0
      // 18: lload 3
      // 19: bipush 1
      // 1a: anewarray 4
      // 1d: dup_x2
      // 1e: dup_x2
      // 1f: pop
      // 20: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 23: bipush 0
      // 24: swap
      // 25: aastore
      // 26: ldc2_w -7514461450975212673
      // 29: lload 1
      // 2a: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: aload 0
      // 30: ldc2_w -7515363850190481871
      // 33: lload 1
      // 34: invokedynamic w (Ljava/lang/Object;JJ)Z bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: ifne 5f
      // 3c: aload 0
      // 3d: getfield a/CFd.v Z
      // 40: ifne 5f
      // 43: goto 50
      // 46: ldc2_w -7515155525422791764
      // 49: lload 1
      // 4a: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: aload 0
      // 51: getfield a/CFd.N La/pD;
      // 54: areturn
      // 55: ldc2_w -7515155525422791764
      // 58: lload 1
      // 59: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: aload 0
      // 60: getfield a/CFd.c La/A1;
      // 63: ldc2_w -7518215050140428277
      // 66: lload 1
      // 67: invokedynamic w (Ljava/lang/Object;JJ)J bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: lstore 7
      // 6e: aload 0
      // 6f: getfield a/CFd.l La/pD;
      // 72: ifnull 8c
      // 75: aload 0
      // 76: getfield a/CFd.i J
      // 79: lload 7
      // 7b: lcmp
      // 7c: ifeq c6
      // 7f: goto 8c
      // 82: ldc2_w -7515155525422791764
      // 85: lload 1
      // 86: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: athrow
      // 8c: aload 0
      // 8d: aload 0
      // 8e: getfield a/CFd.S La/CNw;
      // 91: lload 5
      // 93: dup2_x1
      // 94: pop2
      // 95: bipush 2
      // 96: anewarray 4
      // 99: dup_x1
      // 9a: swap
      // 9b: bipush 1
      // 9c: swap
      // 9d: aastore
      // 9e: dup_x2
      // 9f: dup_x2
      // a0: pop
      // a1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a4: bipush 0
      // a5: swap
      // a6: aastore
      // a7: ldc2_w -7516468875956111194
      // aa: lload 1
      // ab: invokedynamic B (Ljava/lang/Object;JJ)La/pD; bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0: putfield a/CFd.l La/pD;
      // b3: aload 0
      // b4: lload 7
      // b6: putfield a/CFd.i J
      // b9: goto c6
      // bc: ldc2_w -7515155525422791764
      // bf: lload 1
      // c0: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c5: athrow
      // c6: aload 0
      // c7: getfield a/CFd.l La/pD;
      // ca: areturn
      // try (14 -> 36): 37 java/lang/IllegalArgumentException
      // try (33 -> 44): 44 java/lang/IllegalArgumentException
      // try (54 -> 62): 63 java/lang/IllegalArgumentException
      // try (57 -> 94): 95 java/lang/IllegalArgumentException
   }

   public boolean e() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CFd.b J
      // 03: ldc2_w 90510459691394
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 45564552499388
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: aload 0
      // 11: getfield a/CFd.p La/L9;
      // 14: ldc2_w -6273939894026661803
      // 17: lload 1
      // 18: invokedynamic w (Ljava/lang/Object;JJ)Z bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: ifne 48
      // 20: aload 0
      // 21: lload 3
      // 22: bipush 1
      // 23: anewarray 4
      // 26: dup_x2
      // 27: dup_x2
      // 28: pop
      // 29: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2c: bipush 0
      // 2d: swap
      // 2e: aastore
      // 2f: ldc2_w -6274418933784089828
      // 32: lload 1
      // 33: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: ifeq 56
      // 3b: goto 48
      // 3e: ldc2_w -6272169441016972052
      // 41: lload 1
      // 42: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: bipush 1
      // 49: goto 57
      // 4c: ldc2_w -6272169441016972052
      // 4f: lload 1
      // 50: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: bipush 0
      // 57: ireturn
      // try (10 -> 31): 32 java/lang/IllegalArgumentException
      // try (16 -> 38): 38 java/lang/IllegalArgumentException
   }

   public void y() {
      long var1 = b ^ 50843673587538L;
      this.v = (boolean)a<"u">(16001, 7808743212222836965L ^ var1);
      b<"w">(this.p, -6468207658746586985L, var1);
      this.o = (boolean)a<"u">(16001, 7808743212222836965L ^ var1);
   }

   private void U(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var4 = var2 ^ 2612307533239L;
      long var6 = var2 ^ 35581854267068L;

      try {
         if (b<"w">(this.p, 7342371493671427422L, var2)) {
            b<"w">(this.p, this.S, 7347685420717783933L, var2);
            return;
         }
      } catch (IllegalArgumentException var9) {
         throw b<"B">(var9, 7349852666501116391L, var2);
      }

      try {
         CFd var10000 = this;
         Object[] var10003 = new Object[1];
         Object[] var10001 = var10003;
         var10003[0] = var4;
         if (1318585597951408391L >= var2) {
            if (!b<"w">(this, var10003, 7343086387409626647L, var2)) {
               return;
            }

            var10000 = this;
            var10003 = new Object[1];
            var10001 = var10003;
            var10003[0] = var6;
         }

         b<"w">(var10000, var10001, 7349670018817319599L, var2);
         this.o = (boolean)a<"u">(16001, 7808799650281960254L ^ var2);
      } catch (IllegalArgumentException var8) {
         throw b<"B">(var8, 7349852666501116391L, var2);
      }
   }

   private void g(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var4 = var2 ^ 41288701219231L;
      boolean var6 = b<"w">(this.S, this.B, 1886217577732427756L, var2);

      try {
         b<"w">(this.S, this.B, 1884620914466421424L, var2);
         if (!var6) {
            b<"w">(this, new Object[]{var4}, 1883589720837668189L, var2);
         }
      } catch (IllegalArgumentException var7) {
         throw b<"B">(var7, 1883540274038492731L, var2);
      }
   }

   private boolean h(Object[] param1) {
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
      // 0c: getstatic a/CFd.b J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: aload 0
      // 13: getfield a/CFd.o Z
      // 16: ifne 61
      // 19: aload 0
      // 1a: getfield a/CFd.a La/vZ;
      // 1d: ldc2_w 3544207057195662974
      // 20: lload 2
      // 21: invokedynamic w (Ljava/lang/Object;JJ)Z bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: ifne 61
      // 29: goto 36
      // 2c: ldc2_w 3542239277290480944
      // 2f: lload 2
      // 30: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: getfield a/CFd.c La/A1;
      // 3a: ldc2_w 3543157667770928261
      // 3d: lload 2
      // 3e: invokedynamic w (Ljava/lang/Object;JJ)Z bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: ifne 61
      // 46: goto 53
      // 49: ldc2_w 3542239277290480944
      // 4c: lload 2
      // 4d: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: bipush 1
      // 54: goto 62
      // 57: ldc2_w 3542239277290480944
      // 5a: lload 2
      // 5b: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: bipush 0
      // 62: ireturn
      // try (12 -> 21): 22 java/lang/IllegalArgumentException
      // try (15 -> 32): 33 java/lang/IllegalArgumentException
      // try (26 -> 39): 39 java/lang/IllegalArgumentException
   }

   private void t(Object[] var1) {
      long var3 = (Long)var1[1];
      var3 = b ^ var3;
      double var5 = b<"w">(this.e, new Object[0], -6401441433247678363L, var3);
      b<"w">(this.e, new Object[]{1.0 - var5}, -6397687868489771180L, var3);

      try {
         b<"w">(this.p, this.S, (t)var1[0], -6399762113767521516L, var3);
      } catch (RuntimeException var8) {
         b<"w">(this.e, new Object[]{var5}, -6397687868489771180L, var3);
         throw var8;
      }
   }

   private void q(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var4 = var2 ^ 118760001782111L;
      ai var6 = new ai(var4, this.S);
      L9 var7 = b<"B">(this.c, var6, this.S, this.a, 4818575550785094187L, var2);

      try {
         if (this.p != null) {
            b<"w">(this.p, 4811003058797165679L, var2);
         }
      } catch (IllegalArgumentException var8) {
         throw b<"B">(var8, 4817982844692829892L, var2);
      }

      this.e = var6;
      this.p = var7;
   }

   private static boolean N(Object[] param0) {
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
      // 0b: dup
      // 0c: bipush 2
      // 0d: aaload
      // 0e: checkcast a/CNw
      // 11: astore 3
      // 12: dup
      // 13: bipush 1
      // 14: aaload
      // 15: checkcast a/CNw
      // 18: astore 4
      // 1a: pop
      // 1b: getstatic a/CFd.b J
      // 1e: lload 1
      // 1f: lxor
      // 20: lstore 1
      // 21: aload 4
      // 23: ldc2_w -1650947977013085655
      // 26: lload 1
      // 27: invokedynamic w (Ljava/lang/Object;JJ)La/Pu; bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: ldc2_w -1651368321301237405
      // 2f: lload 1
      // 30: invokedynamic E (JJ)La/Pu; bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: if_acmpne fa
      // 38: aload 3
      // 39: ldc2_w -1650947977013085655
      // 3c: lload 1
      // 3d: invokedynamic w (Ljava/lang/Object;JJ)La/Pu; bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: ldc2_w -1651368321301237405
      // 45: lload 1
      // 46: invokedynamic E (JJ)La/Pu; bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: if_acmpne fa
      // 4e: goto 5b
      // 51: ldc2_w -1651510160714613492
      // 54: lload 1
      // 55: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: aload 4
      // 5d: ldc2_w -1653067935402570025
      // 60: lload 1
      // 61: invokedynamic w (Ljava/lang/Object;JJ)La/ac; bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: ldc2_w -1649888133706932610
      // 69: lload 1
      // 6a: invokedynamic E (JJ)La/ac; bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: if_acmpne fa
      // 72: goto 7f
      // 75: ldc2_w -1651510160714613492
      // 78: lload 1
      // 79: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: athrow
      // 7f: aload 3
      // 80: ldc2_w -1653067935402570025
      // 83: lload 1
      // 84: invokedynamic w (Ljava/lang/Object;JJ)La/ac; bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: ldc2_w -1649888133706932610
      // 8c: lload 1
      // 8d: invokedynamic E (JJ)La/ac; bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: if_acmpeq fa
      // 95: goto a2
      // 98: ldc2_w -1651510160714613492
      // 9b: lload 1
      // 9c: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: athrow
      // a2: aload 4
      // a4: ldc2_w -1652426869376413110
      // a7: lload 1
      // a8: invokedynamic w (Ljava/lang/Object;JJ)Z bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad: aload 3
      // ae: ldc2_w -1652426869376413110
      // b1: lload 1
      // b2: invokedynamic w (Ljava/lang/Object;JJ)Z bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7: if_icmpne fa
      // ba: goto c7
      // bd: ldc2_w -1651510160714613492
      // c0: lload 1
      // c1: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c6: athrow
      // c7: aload 4
      // c9: ldc2_w -1653633555856813944
      // cc: lload 1
      // cd: invokedynamic w (Ljava/lang/Object;JJ)La/KO; bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d2: aload 3
      // d3: ldc2_w -1653633555856813944
      // d6: lload 1
      // d7: invokedynamic w (Ljava/lang/Object;JJ)La/KO; bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dc: if_acmpne fa
      // df: goto ec
      // e2: ldc2_w -1651510160714613492
      // e5: lload 1
      // e6: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // eb: athrow
      // ec: bipush 1
      // ed: goto fb
      // f0: ldc2_w -1651510160714613492
      // f3: lload 1
      // f4: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f9: athrow
      // fa: bipush 0
      // fb: ireturn
      // try (22 -> 38): 39 java/lang/IllegalArgumentException
      // try (30 -> 51): 52 java/lang/IllegalArgumentException
      // try (43 -> 64): 65 java/lang/IllegalArgumentException
      // try (56 -> 78): 79 java/lang/IllegalArgumentException
      // try (69 -> 92): 93 java/lang/IllegalArgumentException
      // try (83 -> 99): 99 java/lang/IllegalArgumentException
   }

   private static void m(Object[] var0) {
      CNw var13 = (CNw)var0[0];
      long var5 = (Long)var0[3];
      var5 = b ^ var5;
      int var14 = 0;

      try {
         while (var14 < b<"w">(var13, 3406114716646787286L, var5)) {
            b<"w">(var13, var14, (Double)var0[1], (Double)var0[2], (Double)var0[4], (Double)var0[5], 3406352802632930152L, var5);
            if (var5 <= 0L) {
               return;
            }

            var14++;
         }
      } catch (IllegalArgumentException var15) {
         throw b<"B">(var15, 3412809469251287876L, var5);
      }

      b<"w">(var13, (Double)var0[6], 3406254837033450988L, var5);
   }

   private static pD N(Object[] var0) {
      long var2 = (Long)var0[0];
      CNw var1 = (CNw)var0[1];
      var2 = b ^ var2;
      long var4 = var2 ^ 80900672820161L;
      m var6 = new m(b<"w">(var1, -2097796533037491784L, var2), b<"w">(var1, -2095982453114217441L, var2), b<"w">(var1, -2089852040334402694L, var2));

      try {
         switch (b<"E">(-2090467049391148634L, var2)[b<"w">(var1, -2097305092972662309L, var2).ordinal()]) {
            case 1:
               return b<"B">(new Object[]{var4, var1, var6, (N)b<"w">(var1, -2098216293873743911L, var2)}, -2097995000219229833L, var2);
            case 2:
               break;
            case 3:
               return b<"w">(var1, -2098216293873743911L, var2);
            default:
               throw new MatchException(null, null);
         }
      } catch (IllegalArgumentException var9) {
         throw b<"B">(var9, -2096724775921830146L, var2);
      }

      pD var8 = b<"w">(var1, -2098216293873743911L, var2);
      pD var10000 = var8;
      if (-5446893460177973434L < var2) {
         var10000 = var8 instanceof CPb var7
            ? new CPb(
               b<"w">(var7, -2096646618039040494L, var2),
               b<"w">(var7, -2097019221883033802L, var2),
               b<"w">(var7, -2098462818453921359L, var2),
               b<"B">(new Object[]{var4, var1, var6, b<"w">(var7, -2089701306167248720L, var2)}, -2097995000219229833L, var2)
            )
            : b<"w">(var1, -2098216293873743911L, var2);
      }

      return var10000;
   }

   private static N s(Object[] var0) {
      m var4 = (m)var0[2];
      long var1 = (Long)var0[0];
      CNw var5 = (CNw)var0[1];
      var1 = b ^ var1;
      long var6 = var1 ^ 105686236630989L;
      long var8 = var1 ^ 40205078074896L;

      label39: {
         try {
            switch (b<"E">(-5170055730022991683L, var1)[b<"w">(var5, -5162126862819876988L, var1).ordinal()]) {
               case 1:
                  break label39;
               case 2:
                  break;
               case 3:
                  return new MU(
                     var4,
                     b<"w">(var5, -5168297032494574911L, var1),
                     b<"B">(new Object[]{var5, var8}, -5167603874617443386L, var1),
                     b<"w">((MU)var0[3], -5169682588572932972L, var1)
                  );
               default:
                  throw new MatchException(null, null);
            }
         } catch (IllegalArgumentException var10) {
            throw b<"B">(var10, -5167942363178636193L, var1);
         }

         Object[] var10007 = new Object[]{null, var5, 0};
         var10007[0] = var6;
         od var10003 = b<"B">(var10007, -5167380018033644068L, var1);
         Object[] var10008 = new Object[]{null, var5, 1};
         var10008[0] = var6;
         od var10004 = b<"B">(var10008, -5167380018033644068L, var1);
         Object[] var10009 = new Object[]{null, var5, 2};
         var10009[0] = var6;
         od var10005 = b<"B">(var10009, -5167380018033644068L, var1);
         Object[] var10010 = new Object[]{null, var5, 3};
         var10010[0] = var6;
         return new Bc(var4, var10003, var10004, var10005, b<"B">(var10010, -5167380018033644068L, var1));
      }

      Object[] var12 = new Object[]{null, var5, 0};
      var12[0] = var6;
      return new Wi(var4, b<"B">(var12, -5167380018033644068L, var1));
   }

   private static List j(Object[] var0) {
      long var2 = (Long)var0[1];
      CNw var1 = (CNw)var0[0];
      var2 = b ^ var2;
      long var4 = var2 ^ 40938761081021L;
      ArrayList var6 = new ArrayList(b<"w">(var1, -1785123746869903743L, var2));
      int var7 = 0;

      try {
         while (var7 < b<"w">(var1, -1785123746869903743L, var2)) {
            if (var2 <= 0L) {
               return var6;
            }

            double var10003 = b<"w">(var1, var7, -1786381385165279066L, var2);
            Object[] var10008 = new Object[]{null, var1, var7};
            var10008[0] = var4;
            var6.add(new b5(var10003, b<"B">(var10008, -1785252405504413012L, var2)));
            var7++;
         }
      } catch (IllegalArgumentException var8) {
         throw b<"B">(var8, -1785814794187361489L, var2);
      }

      return var6;
   }

   private static od T(Object[] var0) {
      long var3 = (Long)var0[0];
      int var2 = (Integer)var0[2];
      CNw var1 = (CNw)var0[1];
      var3 = b ^ var3;
      return new od(
         b<"w">(var1, var2, -76508642639576583L, var3),
         b<"w">(var1, var2, -78646151785409456L, var3),
         b<"w">(var1, var2, -79574246132571377L, var3),
         b<"w">(var1, var2, -76089210170127863L, var3)
      );
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private void p(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;

      try {
         if (this.v) {
            throw new IllegalStateException((String)null);
         }
      } catch (IllegalArgumentException var6) {
         throw b<"B">(var6, -8441452518477570367L, var2);
      }

      CFd var10000;
      label37: {
         try {
            var10000 = this;
            if (var2 < 1L) {
               break label37;
            }

            if (b<"w">(this.a, -8440047002085964401L, var2)) {
               throw new IllegalStateException((String)null);
            }
         } catch (IllegalArgumentException var7) {
            throw b<"B">(var7, -8441452518477570367L, var2);
         }

         try {
            var10000 = this;
         } catch (IllegalArgumentException var5) {
            throw b<"B">(var5, -8441452518477570367L, var2);
         }
      }

      try {
         if (b<"w">(var10000.c, -8441237386562324620L, var2)) {
            throw new IllegalStateException((String)null);
         }
      } catch (IllegalArgumentException var4) {
         throw b<"B">(var4, -8441452518477570367L, var2);
      }
   }

   public static void S(boolean var0) {
      O = var0;
   }

   public static boolean x() {
      return O;
   }

   public static boolean V() {
      boolean var0 = x();
      return !var0;
   }

   static {
      long var11 = b ^ 73787975500155L;
      a();
      b<"B">(false, 5191258707190129624L, var11);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = "\"¹I[\u008f\u0090\u0016\u008cÂo\u0099!)«µè";
      int var5 = "\"¹I[\u008f\u0090\u0016\u008cÂo\u0099!)«µè".length();
      byte var2 = 0;

      do {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         var10001 = var3++;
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
         long var10004 = (var10[0] & 255L) << 56
            | (var10[1] & 255L) << 48
            | (var10[2] & 255L) << 40
            | (var10[3] & 255L) << 32
            | (var10[4] & 255L) << 24
            | (var10[5] & 255L) << 16
            | (var10[6] & 255L) << 8
            | var10[7] & 255L;
         byte var14 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      d = var6;
      f = new ConcurrentHashMap();
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 26710;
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
      Object[] var9 = (Object[])g.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            g.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/CFd", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = f.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/CFd" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      }

      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 19;
         case 1 -> 42;
         case 2 -> 6;
         case 3 -> 9;
         case 4 -> 25;
         case 5 -> 4;
         case 6 -> 8;
         case 7 -> 52;
         case 8 -> 60;
         case 9 -> 15;
         case 10 -> 53;
         case 11 -> 45;
         case 12 -> 55;
         case 13 -> 26;
         case 14 -> 61;
         case 15 -> 36;
         case 16 -> 5;
         case 17 -> 18;
         case 18 -> 54;
         case 19 -> 37;
         case 20 -> 24;
         case 21 -> 30;
         case 22 -> 62;
         case 23 -> 11;
         case 24 -> 17;
         case 25 -> 38;
         case 26 -> 31;
         case 27 -> 7;
         case 28 -> 13;
         case 29 -> 43;
         case 30 -> 56;
         case 31 -> 21;
         case 32 -> 22;
         case 33 -> 0;
         case 34 -> 58;
         case 35 -> 27;
         case 36 -> 3;
         case 37 -> 12;
         case 38 -> 40;
         case 39 -> 51;
         case 40 -> 29;
         case 41 -> 41;
         case 42 -> 63;
         case 43 -> 48;
         case 44 -> 44;
         case 45 -> 50;
         case 46 -> 57;
         case 47 -> 14;
         case 48 -> 34;
         case 49 -> 47;
         case 50 -> 39;
         case 51 -> 59;
         case 52 -> 1;
         case 53 -> 46;
         case 54 -> 35;
         case 55 -> 49;
         case 56 -> 16;
         case 57 -> 10;
         case 58 -> 32;
         case 59 -> 2;
         case 60 -> 28;
         case 61 -> 20;
         case 62 -> 33;
         default -> 23;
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

      j[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      h[0] = "UH?o\u0002";
      h[1] = boolean.class;
      j[1] = "java/lang/Boolean";
      h[2] = void.class;
      j[2] = "java/lang/Void";
      h[3] = "e]Pa<";
      h[4] = "Z>g\u0014\u0013F/\u001el\u001b\u0002\tN\u0010g\u0010\u0006S:";
      h[5] = "['WFbbP(F\t\u0005b]#FF OC!TJ)`E\u0003YD)~E/NI";
      h[6] = int.class;
      j[6] = "java/lang/Integer";
      h[7] = "Vd\u0004I(N#D\u000fF9\u0001BJ\u0004M=[6";
      h[8] = "]YIe";
      h[9] = double.class;
      j[9] = "java/lang/Double";
      h[10] = ".\u000f\u0006\u000f";
      h[11] = "J%^q";
      h[12] = "k`\r`";
      h[13] = "M\u0014zO\u001b[84q@\n\u0014Y:zK\u000eN-";
      h[14] = "Y+PG";
      h[15] = "p:\u001e\u001a";
      h[16] = "0Q\u001f6D4Eq\u00149U{$\u007f\u001f2Q!P";
      h[17] = "oh5";
      h[18] = "/%wB";
      h[19] = "I%";
      h[20] = "U\u0007(\u001ee";
      h[21] = "uB\u001e:";
      h[22] = "=}\u001dT=";
      h[23] = "@(pG";
      h[24] = "+{&.";
      h[25] = "H&HM";
      h[26] = "A$x{\u001be4\u0004st\n*U\nx\u007f\u000ep!";
      h[27] = "k+E\nA<`$TE 2k/P\u001f";
      h[28] = "\u000f71e\u0017\tz\u0017:j\u0006F\u001b\u00191a\u0002\u001co";
      h[29] = "\nd;w>\u0014\u007fD0x/[\u001eJ;s+\u0001j";
      h[30] = "}<\u0005\u0001";
      h[31] = "b?,m";
      h[32] = "f)1\u000e";
      h[33] = "y`d\n";
      h[34] = "yD\u0002x/G\fd\tw>\bmj\u0002|:R\u0019";
      h[35] = "\u0004JbQ\u0017\f\u001aBx\u001eu\u0010\u001d_";
      h[36] = "!\u001c";
      h[37] = ")B\u0004+";
      h[38] = long.class;
      j[38] = "java/lang/Long";
      h[39] = " pZ0'=UPQ?6r4^Z42(@";
      h[40] = "h?;_-1\u001d\u001f0P<~|\u0011;[8$\b";
      h[41] = "9$Y\u001d\f\u0007L\u0004R\u0012\u001dH-\nY\u0019\u0019\u0012Y";
      h[42] = "\u001ej\u0001";
      h[43] = "a\u000edOzC\u0014.o@k\fu dKoV\u0001";
      h[44] = "Ox\rK";
      h[45] = "Wh%k\u0012\u0011\"H.d\u0003^CF%o\u0007\u00047";
      h[46] = "W\u000fW\ry\u001f\"/\\\u0002hPC!W\tl\n7";
      h[47] = "t(\u0016w\u0005\u001czh\u001e$y>\u001d,Lv\u0014\u001do;\tq\u001ds";
      h[48] = "EL\u000eY|2BOK!\u001eYBW\fQ{i\u0004HK\u001cBg\u001cRMO~b\f\fF!";
      h[49] = "TNYQ5y\bW\u0019\u0015DY4SS\u0014;tD\u0018FND";
      h[50] = "\u000ey)KG\u001d\u000efgC,\\m~f\u0010SJ\u001d5sJ,\u001d\u0012z\u007fASV\u00119k/";
      h[51] = "\u0016zT\u00103\u0016\u0012\u007f\n\u001bJ\u0007,>D\u00145\u0019\\uQNJ";
      h[52] = "0:u;\tz7`$mgk\\{x=Zpa9\",\u001c";
      h[53] = "@g_\u0017|3Gd\u001ao2XK'\u0017\u0001(!\u001dz\u000fWB";
      h[54] = "{\u0013\u001a5\u0000!|\u0010_MpJ|\b\u0018=\u0007z:\u0017_p>t\"\rY#\u0002q2SRM";
      h[55] = "4S6\u000f?\u001fx]&\nV\u0002II!V:\u0018r\u000e9\u001f,epI6\u00048\u001a;Ju\u0010V";
      h[56] = "b\u0007M0\u0013y>\u001e\rtb@\u0002YH4\u000bt}\u0012Kw\u001f\u001a";
      h[57] = "0DXKyn4A\u0006@\u0000I\n\u0005QKlr1BI\u0002z\u000fp\n\u0007\u000fn\u007f;\u001f]p";
      h[58] = "\n\rxT \u0000\r\u000e=,ok\r\u0016z\\'[K\t=\u0011\u001e";
      h[59] = "\b\u0005tU\u00174\f\u0000*^n52D}U\u0002(\t\u0003e\u001c\u0014UHK+\u0011\u0000%\u0003^qn";
      h[60] = "<$ge^\n;'\"\u001d\u0001a9;=g\u000e]<+cl`Xx'7s\u001f\u0013{d#\u001d";
      h[61] = "\u0002[\u0011\u001aXf\u0005XTb?\r\tI\u0018\u0004\u00066\\LW\u0000f";
      h[62] = "x\u000b\u00024To\u007f\bGL\u001b\u0004\u007f\u0010\u0000<S49\u000fGqj:!\u0015A\"V?1KJLTf \fUpQv~\u0007;r\bg9\u0018\u0007w\u001892v\u0005.\t~-J\u0000>WuCOD2\u0003j<\u0004Gq\u0017\u0004";
      h[63] = "\u0010P8cwp\u001bS9<\u001bJ$!*)r,\u0011\u0019~,{n|";
      h[64] = "]$O\u0015[\u007fY!\u0011\u001e\"Eg`_\u0011]p\u0017+JK\"'\u0018dF@]l\u001b'R.";
      h[65] = "z{\\M^\u0005&b\u001c\t/*\u001a}VJR\u001f\"nG\b^f#cX^A\u0019h`\u001bJ/";
      h[66] = "hE\u001cg\nwsGMyrvb(F>\u0016vcL_8Ne\r";
      h[67] = "\u0000\u0019\u001a\n\u0007q\u000b\u001a\u001bUkv\u0005h\f\u0005\buS\f\u0006XSol";
      h[68] = ",5\u0016Gx3p,V\u0003\t+L3\u001c@t)t \r\u0002xPu-\u0012Tg/>.Q@\t";
      h[69] = "AIY\u00040$F\u0013\bR^ -\bT\u0002c.\u0010J\u000e\u0013%";
      h[70] = "f\u0007uN'\u0013a\u000406^x2\u0007wR!G7\btT\u0019";
      h[71] = " +\u0010\u0011aFwy[Z\u0002]IoQ\u001e}J9$DD\u0002";
      h[72] = "r@k-'\u0015vE5&^2H\u0001b-2\tsFzd$t'\u00030rfK\"\f3t^";
      h[73] = "~w(C-5zrvHT/D6!C8)\u007fq9\n.T.2!C9lz7(\u0001T";
      h[74] = "!I6:}^mG&?\u0014@\\S!cxYg\u00149*n$bN+\"z\u0018g^u)\u0014";
      h[75] = "0\u0013@b&77\u0010\u0005\u001ai\\0\u0013@b&77\u0010\u0005\u001a!#u\u0007\u0017ej 6\u0013y";
      h[76] = "9n\f&\u000fh>mI^\\\u0003xc\n!_s3vP^";
      h[77] = "tp4e6\npujnO\u0017N1=e#\u0016uv%,5kw1*7!\u0014<2i#O";
      h[78] = "pm\u0001F4xprON_!\u0013jN\u001d /c![G_";
      h[79] = "\u001a@24&\u000e\u001dCwLTeN@0( ZKO3.\u0018\\^Cb\"g\u0017]\u0000vL";
      h[80] = "\u0018M$h\u001fb\u001fNa\u0010y\t\u001fV&`\u00189YIa-!7ASg~\u001d2Q\rl\u0010";
      h[81] = "\u0006\rd|ZaZ\u0014$8+sf\u000bn{V{^\u0018\u007f9Z\u0002\u001a\r\u007f7PlZ\u0000rt+;\u0019\u0014whTp\u001aWc\u0006";
      h[82] = "H+-b\u001a`O(h\u001ag\u000bO0/j\u001d;\t/h'$5\u00115nt\u00180\u0001ke\u001a";
      h[83] = "v7\u001d:3iq4XBT\u0002r%\u0019z\u007f8);Yz\r";
      h[84] = "Y_\u00109\u00002\u0005FP}q\u001f9Q\u0014!\u001b-V_T)HQ@\b\u00139\u000eoY]\u0014'q0IE\u0017:I#X\u0007\u001bC\u0018o\b\b\t!O=CCj#\u0016+CI\t\u007f\u000fk\u00078";
      h[85] = "@>\u0016\u0004U!D;H\u000f,\u001dz\u007f\u001f\u0004@=A8\u0007MV@C\u007f\bVB?\b|KB,";
      h[86] = " $7\u000fH\u001b.d?\\4,I %ZK\u001a9k0\u00004";
      h[87] = "+\u001aLl\u0010@ \u0019M3|k$kZ \u0001L}\tR>\u0007\u001aG";
      h[88] = "AMPT?7EH\u000e_F;{\t@P98\u000bBU\nF";
      h[89] = "'ys\\rR#|-W\u000b\\\u001d8z\\gN&\u007fb\u0015q3$8m\u000eeLo;.\u001a\u000b";
      h[90] = "P.4]I;T+jV0#jo=]\\'Q(%\u0014JZSo*\u000f^%\u0018li\u001b0";
      h[91] = "9\u0010\u001f\u0014e\u0013=\u0015A\u001f\u001c\u001b\u0003\u0015\u000fF}\u001fz^\u0013Wdr8^\u0016Nq\u000bsB\u0007W\u001c";
      h[92] = "1]\u0015HxZ:^\u0014\u0017\u0014l`,\u0002\u0017}\u0007b\u001d\u0006\buB]";
      h[93] = "#ojB\u007f\u0004xq*B\rY\u001c?8G5L&d&\u00075";
      h[94] = "<_ob\u0015=;\\*\u001aDVc@8v\u001a+:_=%+";
      h[95] = "1r(!aU5wv*\u0018L\u000b3!!tI0t9hb4236svKy0ug\u0018";
      h[96] = "f<K\u00176\u00130aSA\\\u001aV1\u0007\b2\u0000/gZ\u0010d";
      h[97] = "\u0013\u0000\u0004d:Y\u0014\u0003A\u001ci2\u0013\u0000\u0004d:Y\u0014\u0003A\u001c~B\u0017\u0002Sl5WM}";
      h[98] = "*a\u0013`+i-bV\u0018S\u0002-z\u0011h,2keV%\u0015";
      h[99] = "HmbEf\u0010Lh<N\u001f-r,kEs\fIks\feqO5b\u0012eH\u0002?|\u0012\u001f";
      h[100] = "&\u001e\"\u0012i-\"\u001b|\u0019\u0010)\u001c_+\u0012|1'\u00183[jL%_<@~3n\\\u007fT\u0010";
      h[101] = "\\'\fy5X[$I\u0001n3[<\u000eq2\u0003\u001d#I<\u000b\r\u00059Oo7\b\u0015gD\u0001";
      h[102] = "uMz\u001auVrN?b\n=pR \u0018%\u0001uB~\u0013K";
      h[103] = "Y]9v\u0011\u0019]Xg}h\u001ac\u001c0v\u0004\u0005X[(?\u0012x\u0004Ri|\t\u0001\t\u00003#h";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4], false, CFd.class.getClassLoader());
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

      String var6 = j[var4];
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
            var12 = b(1923593649147646L, 0L);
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

      String var6 = j[var4];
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
            var23 = b(1923593649147646L, 0L);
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
            var23 = b(1923593649147646L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 195 && var8 != 253 && var8 != 'E' && var8 != 214) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'w') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'B') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 195) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 253) {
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
         throw new RuntimeException("a/CFd" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
