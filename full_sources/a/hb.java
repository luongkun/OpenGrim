package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import lombok.Generated;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class hb extends xC {
   private final bZ g;
   private final ri w;
   private final ri r;
   private final bN I;
   private final bN h;
   private final bZ G;
   private final ri S;
   private final ri d;
   private final ri a;
   private final bN j;
   private final bE N;
   private final aZ M;
   private final HV k;
   private boolean L;
   private boolean X;
   private static long b;
   private static String[] c;
   private static ConcurrentMap f;
   private static Map l;
   private static long[] n;
   private static ConcurrentMap o;
   private static Map p;
   private static Object[] q;
   private static String[] s;

   public hb() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/hb.b J
      // 003: ldc2_w 113920602444760
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: sipush 24165
      // 00c: ldc2_w 6416543849203539240
      // 00f: lload 1
      // 010: lxor
      // 011: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 016: bipush 0
      // 017: getstatic a/zO.c La/zO;
      // 01a: invokestatic a/eu.B (IZLa/zO;)La/eu;
      // 01d: invokespecial a/xC.<init> (La/eu;)V
      // 020: ldc2_w 392620383249978231
      // 023: lload 1
      // 024: invokedynamic R (JJ)Z bsm=a/hb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: aload 0
      // 02a: new a/bZ
      // 02d: dup
      // 02e: aload 0
      // 02f: sipush 26913
      // 032: ldc2_w 9047525029595589189
      // 035: lload 1
      // 036: lxor
      // 037: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: newarray 10
      // 03e: dup
      // 03f: bipush 0
      // 040: sipush 15754
      // 043: ldc2_w 3104810629583896256
      // 046: lload 1
      // 047: lxor
      // 048: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: iastore
      // 04e: dup
      // 04f: bipush 1
      // 050: sipush 14507
      // 053: ldc2_w 2943147958547119058
      // 056: lload 1
      // 057: lxor
      // 058: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: iastore
      // 05e: dup
      // 05f: bipush 2
      // 060: sipush 32357
      // 063: ldc2_w 6736268654095088940
      // 066: lload 1
      // 067: lxor
      // 068: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: iastore
      // 06e: dup
      // 06f: bipush 3
      // 070: sipush 20000
      // 073: ldc2_w 4145991409834167616
      // 076: lload 1
      // 077: lxor
      // 078: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: iastore
      // 07e: dup
      // 07f: bipush 4
      // 080: sipush 27178
      // 083: ldc2_w 6729219277853141314
      // 086: lload 1
      // 087: lxor
      // 088: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: iastore
      // 08e: dup
      // 08f: bipush 5
      // 090: sipush 23549
      // 093: ldc2_w 2717127585579636873
      // 096: lload 1
      // 097: lxor
      // 098: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: iastore
      // 09e: dup
      // 09f: sipush 27373
      // 0a2: ldc2_w 6402232701118884269
      // 0a5: lload 1
      // 0a6: lxor
      // 0a7: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: sipush 1307
      // 0af: ldc2_w 1805957732355065450
      // 0b2: lload 1
      // 0b3: lxor
      // 0b4: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: iastore
      // 0ba: dup
      // 0bb: sipush 14993
      // 0be: ldc2_w 2620996135410137570
      // 0c1: lload 1
      // 0c2: lxor
      // 0c3: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: sipush 22907
      // 0cb: ldc2_w 1217707428079016499
      // 0ce: lload 1
      // 0cf: lxor
      // 0d0: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: iastore
      // 0d6: ldc2_w 393151268867510330
      // 0d9: lload 1
      // 0da: invokedynamic R (Ljava/lang/Object;JJ)La/N9; bsm=a/hb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: invokespecial a/bZ.<init> (La/xr;La/N9;)V
      // 0e2: putfield a/hb.g La/bZ;
      // 0e5: aload 0
      // 0e6: new a/ri
      // 0e9: dup
      // 0ea: aload 0
      // 0eb: getfield a/hb.g La/bZ;
      // 0ee: sipush 17072
      // 0f1: ldc2_w 1641144823573840349
      // 0f4: lload 1
      // 0f5: lxor
      // 0f6: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: newarray 10
      // 0fd: dup
      // 0fe: bipush 0
      // 0ff: sipush 17511
      // 102: ldc2_w 329970172418033417
      // 105: lload 1
      // 106: lxor
      // 107: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: iastore
      // 10d: dup
      // 10e: bipush 1
      // 10f: sipush 14361
      // 112: ldc2_w 8761096173962623859
      // 115: lload 1
      // 116: lxor
      // 117: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: iastore
      // 11d: dup
      // 11e: bipush 2
      // 11f: sipush 22299
      // 122: ldc2_w 86695627917038711
      // 125: lload 1
      // 126: lxor
      // 127: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: iastore
      // 12d: dup
      // 12e: bipush 3
      // 12f: sipush 23549
      // 132: ldc2_w 2717127585579636873
      // 135: lload 1
      // 136: lxor
      // 137: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: iastore
      // 13d: dup
      // 13e: bipush 4
      // 13f: sipush 14361
      // 142: ldc2_w 8761096173962623859
      // 145: lload 1
      // 146: lxor
      // 147: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: iastore
      // 14d: dup
      // 14e: bipush 5
      // 14f: sipush 20000
      // 152: ldc2_w 4145991409834167616
      // 155: lload 1
      // 156: lxor
      // 157: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: iastore
      // 15d: dup
      // 15e: sipush 27373
      // 161: ldc2_w 6402232701118884269
      // 164: lload 1
      // 165: lxor
      // 166: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: sipush 12467
      // 16e: ldc2_w 3936192105970136009
      // 171: lload 1
      // 172: lxor
      // 173: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: iastore
      // 179: dup
      // 17a: sipush 14993
      // 17d: ldc2_w 2620996135410137570
      // 180: lload 1
      // 181: lxor
      // 182: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: sipush 13156
      // 18a: ldc2_w 4991780523633209375
      // 18d: lload 1
      // 18e: lxor
      // 18f: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: iastore
      // 195: dup
      // 196: sipush 26913
      // 199: ldc2_w 9047525029595589189
      // 19c: lload 1
      // 19d: lxor
      // 19e: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: sipush 17213
      // 1a6: ldc2_w 8765977106355847258
      // 1a9: lload 1
      // 1aa: lxor
      // 1ab: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: iastore
      // 1b1: dup
      // 1b2: sipush 6027
      // 1b5: ldc2_w 9172771705134535906
      // 1b8: lload 1
      // 1b9: lxor
      // 1ba: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf: sipush 13657
      // 1c2: ldc2_w 8896632100020909615
      // 1c5: lload 1
      // 1c6: lxor
      // 1c7: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: iastore
      // 1cd: ldc2_w 393151268867510330
      // 1d0: lload 1
      // 1d1: invokedynamic R (Ljava/lang/Object;JJ)La/N9; bsm=a/hb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 1d9: putfield a/hb.w La/ri;
      // 1dc: aload 0
      // 1dd: new a/ri
      // 1e0: dup
      // 1e1: aload 0
      // 1e2: getfield a/hb.g La/bZ;
      // 1e5: sipush 5644
      // 1e8: ldc2_w 1302807353640179043
      // 1eb: lload 1
      // 1ec: lxor
      // 1ed: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f2: newarray 10
      // 1f4: dup
      // 1f5: bipush 0
      // 1f6: sipush 19191
      // 1f9: ldc2_w 6862684895447058821
      // 1fc: lload 1
      // 1fd: lxor
      // 1fe: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 203: iastore
      // 204: dup
      // 205: bipush 1
      // 206: sipush 23549
      // 209: ldc2_w 2717127585579636873
      // 20c: lload 1
      // 20d: lxor
      // 20e: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 213: iastore
      // 214: dup
      // 215: bipush 2
      // 216: sipush 14361
      // 219: ldc2_w 8761096173962623859
      // 21c: lload 1
      // 21d: lxor
      // 21e: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: iastore
      // 224: dup
      // 225: bipush 3
      // 226: bipush 6
      // 228: ldc2_w 2393198776556241765
      // 22b: lload 1
      // 22c: lxor
      // 22d: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: iastore
      // 233: dup
      // 234: bipush 4
      // 235: sipush 22907
      // 238: ldc2_w 1217707428079016499
      // 23b: lload 1
      // 23c: lxor
      // 23d: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 242: iastore
      // 243: dup
      // 244: bipush 5
      // 245: sipush 20000
      // 248: ldc2_w 4145991409834167616
      // 24b: lload 1
      // 24c: lxor
      // 24d: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 252: iastore
      // 253: dup
      // 254: sipush 27373
      // 257: ldc2_w 6402232701118884269
      // 25a: lload 1
      // 25b: lxor
      // 25c: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 261: sipush 12467
      // 264: ldc2_w 3936192105970136009
      // 267: lload 1
      // 268: lxor
      // 269: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26e: iastore
      // 26f: dup
      // 270: sipush 14993
      // 273: ldc2_w 2620996135410137570
      // 276: lload 1
      // 277: lxor
      // 278: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27d: sipush 22299
      // 280: ldc2_w 86695627917038711
      // 283: lload 1
      // 284: lxor
      // 285: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28a: iastore
      // 28b: dup
      // 28c: sipush 26913
      // 28f: ldc2_w 9047525029595589189
      // 292: lload 1
      // 293: lxor
      // 294: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 299: sipush 17213
      // 29c: ldc2_w 8765977106355847258
      // 29f: lload 1
      // 2a0: lxor
      // 2a1: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a6: iastore
      // 2a7: dup
      // 2a8: sipush 6027
      // 2ab: ldc2_w 9172771705134535906
      // 2ae: lload 1
      // 2af: lxor
      // 2b0: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b5: sipush 19450
      // 2b8: ldc2_w 572350220615452815
      // 2bb: lload 1
      // 2bc: lxor
      // 2bd: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c2: iastore
      // 2c3: dup
      // 2c4: sipush 17072
      // 2c7: ldc2_w 1641144823573840349
      // 2ca: lload 1
      // 2cb: lxor
      // 2cc: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d1: sipush 26367
      // 2d4: ldc2_w 435223593155503491
      // 2d7: lload 1
      // 2d8: lxor
      // 2d9: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2de: iastore
      // 2df: ldc2_w 393151268867510330
      // 2e2: lload 1
      // 2e3: invokedynamic R (Ljava/lang/Object;JJ)La/N9; bsm=a/hb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e8: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 2eb: putfield a/hb.r La/ri;
      // 2ee: istore 3
      // 2ef: aload 0
      // 2f0: new a/bN
      // 2f3: dup
      // 2f4: aload 0
      // 2f5: sipush 17072
      // 2f8: ldc2_w 1641144823573840349
      // 2fb: lload 1
      // 2fc: lxor
      // 2fd: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 302: newarray 10
      // 304: dup
      // 305: bipush 0
      // 306: sipush 19191
      // 309: ldc2_w 6862684895447058821
      // 30c: lload 1
      // 30d: lxor
      // 30e: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 313: iastore
      // 314: dup
      // 315: bipush 1
      // 316: sipush 29433
      // 319: ldc2_w 8680511912520921527
      // 31c: lload 1
      // 31d: lxor
      // 31e: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 323: iastore
      // 324: dup
      // 325: bipush 2
      // 326: sipush 10163
      // 329: ldc2_w 6379592994684921077
      // 32c: lload 1
      // 32d: lxor
      // 32e: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 333: iastore
      // 334: dup
      // 335: bipush 3
      // 336: sipush 20000
      // 339: ldc2_w 4145991409834167616
      // 33c: lload 1
      // 33d: lxor
      // 33e: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 343: iastore
      // 344: dup
      // 345: bipush 4
      // 346: sipush 2232
      // 349: ldc2_w 2851054407155600380
      // 34c: lload 1
      // 34d: lxor
      // 34e: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 353: iastore
      // 354: dup
      // 355: bipush 5
      // 356: sipush 13657
      // 359: ldc2_w 8896632100020909615
      // 35c: lload 1
      // 35d: lxor
      // 35e: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 363: iastore
      // 364: dup
      // 365: sipush 27373
      // 368: ldc2_w 6402232701118884269
      // 36b: lload 1
      // 36c: lxor
      // 36d: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 372: sipush 20000
      // 375: ldc2_w 4145991409834167616
      // 378: lload 1
      // 379: lxor
      // 37a: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37f: iastore
      // 380: dup
      // 381: sipush 14993
      // 384: ldc2_w 2620996135410137570
      // 387: lload 1
      // 388: lxor
      // 389: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38e: sipush 19191
      // 391: ldc2_w 6862684895447058821
      // 394: lload 1
      // 395: lxor
      // 396: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39b: iastore
      // 39c: dup
      // 39d: sipush 26913
      // 3a0: ldc2_w 9047525029595589189
      // 3a3: lload 1
      // 3a4: lxor
      // 3a5: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3aa: sipush 23549
      // 3ad: ldc2_w 2717127585579636873
      // 3b0: lload 1
      // 3b1: lxor
      // 3b2: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b7: iastore
      // 3b8: dup
      // 3b9: sipush 6027
      // 3bc: ldc2_w 9172771705134535906
      // 3bf: lload 1
      // 3c0: lxor
      // 3c1: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c6: sipush 14361
      // 3c9: ldc2_w 8761096173962623859
      // 3cc: lload 1
      // 3cd: lxor
      // 3ce: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d3: iastore
      // 3d4: ldc2_w 393151268867510330
      // 3d7: lload 1
      // 3d8: invokedynamic R (Ljava/lang/Object;JJ)La/N9; bsm=a/hb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3dd: invokespecial a/bN.<init> (La/xr;La/N9;)V
      // 3e0: ldc2_w 0.1
      // 3e3: ldc2_w 390276809586222772
      // 3e6: lload 1
      // 3e7: invokedynamic Î (Ljava/lang/Object;DJJ)La/bN; bsm=a/hb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ec: ldc2_w 7.0
      // 3ef: ldc2_w 391153895780836144
      // 3f2: lload 1
      // 3f3: invokedynamic Î (Ljava/lang/Object;DJJ)La/bN; bsm=a/hb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f8: ldc2_w 25.0
      // 3fb: ldc2_w 390563097906907008
      // 3fe: lload 1
      // 3ff: invokedynamic Î (Ljava/lang/Object;DJJ)La/bN; bsm=a/hb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 404: ldc2_w 12.0
      // 407: ldc2_w 389942867743842370
      // 40a: lload 1
      // 40b: invokedynamic Î (Ljava/lang/Object;DJJ)La/bN; bsm=a/hb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 410: putfield a/hb.I La/bN;
      // 413: aload 0
      // 414: new a/bN
      // 417: dup
      // 418: aload 0
      // 419: sipush 18227
      // 41c: ldc2_w 7511636731419657304
      // 41f: lload 1
      // 420: lxor
      // 421: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 426: newarray 10
      // 428: dup
      // 429: bipush 0
      // 42a: sipush 19191
      // 42d: ldc2_w 6862684895447058821
      // 430: lload 1
      // 431: lxor
      // 432: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 437: iastore
      // 438: dup
      // 439: bipush 1
      // 43a: sipush 23549
      // 43d: ldc2_w 2717127585579636873
      // 440: lload 1
      // 441: lxor
      // 442: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 447: iastore
      // 448: dup
      // 449: bipush 2
      // 44a: sipush 29433
      // 44d: ldc2_w 8680511912520921527
      // 450: lload 1
      // 451: lxor
      // 452: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 457: iastore
      // 458: dup
      // 459: bipush 3
      // 45a: sipush 29433
      // 45d: ldc2_w 8680511912520921527
      // 460: lload 1
      // 461: lxor
      // 462: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 467: iastore
      // 468: dup
      // 469: bipush 4
      // 46a: sipush 23549
      // 46d: ldc2_w 2717127585579636873
      // 470: lload 1
      // 471: lxor
      // 472: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 477: iastore
      // 478: dup
      // 479: bipush 5
      // 47a: sipush 13156
      // 47d: ldc2_w 4991780523633209375
      // 480: lload 1
      // 481: lxor
      // 482: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 487: iastore
      // 488: dup
      // 489: sipush 27373
      // 48c: ldc2_w 6402232701118884269
      // 48f: lload 1
      // 490: lxor
      // 491: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 496: sipush 20000
      // 499: ldc2_w 4145991409834167616
      // 49c: lload 1
      // 49d: lxor
      // 49e: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a3: iastore
      // 4a4: dup
      // 4a5: sipush 14993
      // 4a8: ldc2_w 2620996135410137570
      // 4ab: lload 1
      // 4ac: lxor
      // 4ad: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b2: sipush 19518
      // 4b5: ldc2_w 3162928958833332046
      // 4b8: lload 1
      // 4b9: lxor
      // 4ba: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4bf: iastore
      // 4c0: dup
      // 4c1: sipush 26913
      // 4c4: ldc2_w 9047525029595589189
      // 4c7: lload 1
      // 4c8: lxor
      // 4c9: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ce: sipush 14507
      // 4d1: ldc2_w 2943147958547119058
      // 4d4: lload 1
      // 4d5: lxor
      // 4d6: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4db: iastore
      // 4dc: dup
      // 4dd: sipush 6027
      // 4e0: ldc2_w 9172771705134535906
      // 4e3: lload 1
      // 4e4: lxor
      // 4e5: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ea: sipush 19450
      // 4ed: ldc2_w 572350220615452815
      // 4f0: lload 1
      // 4f1: lxor
      // 4f2: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f7: iastore
      // 4f8: dup
      // 4f9: sipush 17072
      // 4fc: ldc2_w 1641144823573840349
      // 4ff: lload 1
      // 500: lxor
      // 501: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 506: sipush 32357
      // 509: ldc2_w 6736268654095088940
      // 50c: lload 1
      // 50d: lxor
      // 50e: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 513: iastore
      // 514: dup
      // 515: sipush 5644
      // 518: ldc2_w 1302807353640179043
      // 51b: lload 1
      // 51c: lxor
      // 51d: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 522: sipush 17213
      // 525: ldc2_w 8765977106355847258
      // 528: lload 1
      // 529: lxor
      // 52a: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52f: iastore
      // 530: dup
      // 531: sipush 24439
      // 534: ldc2_w 8380534677012782098
      // 537: lload 1
      // 538: lxor
      // 539: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53e: sipush 22914
      // 541: ldc2_w 3033288583158569667
      // 544: lload 1
      // 545: lxor
      // 546: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54b: iastore
      // 54c: dup
      // 54d: sipush 10695
      // 550: ldc2_w 7943375571985132171
      // 553: lload 1
      // 554: lxor
      // 555: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55a: bipush 6
      // 55c: ldc2_w 2393198776556241765
      // 55f: lload 1
      // 560: lxor
      // 561: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 566: iastore
      // 567: dup
      // 568: sipush 26836
      // 56b: ldc2_w 5121182785572678555
      // 56e: lload 1
      // 56f: lxor
      // 570: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 575: sipush 22907
      // 578: ldc2_w 1217707428079016499
      // 57b: lload 1
      // 57c: lxor
      // 57d: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 582: iastore
      // 583: ldc2_w 393151268867510330
      // 586: lload 1
      // 587: invokedynamic R (Ljava/lang/Object;JJ)La/N9; bsm=a/hb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58c: invokespecial a/bN.<init> (La/xr;La/N9;)V
      // 58f: dconst_1
      // 590: ldc2_w 390276809586222772
      // 593: lload 1
      // 594: invokedynamic Î (Ljava/lang/Object;DJJ)La/bN; bsm=a/hb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 599: dconst_0
      // 59a: ldc2_w 391153895780836144
      // 59d: lload 1
      // 59e: invokedynamic Î (Ljava/lang/Object;DJJ)La/bN; bsm=a/hb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a3: ldc2_w 100.0
      // 5a6: ldc2_w 390563097906907008
      // 5a9: lload 1
      // 5aa: invokedynamic Î (Ljava/lang/Object;DJJ)La/bN; bsm=a/hb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5af: ldc2_w 15.0
      // 5b2: ldc2_w 389942867743842370
      // 5b5: lload 1
      // 5b6: invokedynamic Î (Ljava/lang/Object;DJJ)La/bN; bsm=a/hb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5bb: sipush 23529
      // 5be: ldc2_w 6628597874865875618
      // 5c1: lload 1
      // 5c2: lxor
      // 5c3: invokedynamic j (IJ)Ljava/lang/String; bsm=a/hb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c8: ldc2_w 392968613621851879
      // 5cb: lload 1
      // 5cc: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)La/bN; bsm=a/hb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d1: putfield a/hb.h La/bN;
      // 5d4: aload 0
      // 5d5: new a/bZ
      // 5d8: dup
      // 5d9: aload 0
      // 5da: sipush 18655
      // 5dd: ldc2_w 5522579312450636696
      // 5e0: lload 1
      // 5e1: lxor
      // 5e2: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e7: newarray 10
      // 5e9: dup
      // 5ea: bipush 0
      // 5eb: sipush 19191
      // 5ee: ldc2_w 6862684895447058821
      // 5f1: lload 1
      // 5f2: lxor
      // 5f3: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f8: iastore
      // 5f9: dup
      // 5fa: bipush 1
      // 5fb: sipush 14507
      // 5fe: ldc2_w 2943147958547119058
      // 601: lload 1
      // 602: lxor
      // 603: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 608: iastore
      // 609: dup
      // 60a: bipush 2
      // 60b: sipush 14361
      // 60e: ldc2_w 8761096173962623859
      // 611: lload 1
      // 612: lxor
      // 613: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 618: iastore
      // 619: dup
      // 61a: bipush 3
      // 61b: sipush 22907
      // 61e: ldc2_w 1217707428079016499
      // 621: lload 1
      // 622: lxor
      // 623: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 628: iastore
      // 629: dup
      // 62a: bipush 4
      // 62b: sipush 13156
      // 62e: ldc2_w 4991780523633209375
      // 631: lload 1
      // 632: lxor
      // 633: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 638: iastore
      // 639: dup
      // 63a: bipush 5
      // 63b: sipush 23549
      // 63e: ldc2_w 2717127585579636873
      // 641: lload 1
      // 642: lxor
      // 643: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 648: iastore
      // 649: dup
      // 64a: sipush 27373
      // 64d: ldc2_w 6402232701118884269
      // 650: lload 1
      // 651: lxor
      // 652: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 657: sipush 14361
      // 65a: ldc2_w 8761096173962623859
      // 65d: lload 1
      // 65e: lxor
      // 65f: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 664: iastore
      // 665: dup
      // 666: sipush 14993
      // 669: ldc2_w 2620996135410137570
      // 66c: lload 1
      // 66d: lxor
      // 66e: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 673: sipush 32137
      // 676: ldc2_w 1150799420302212847
      // 679: lload 1
      // 67a: lxor
      // 67b: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 680: iastore
      // 681: dup
      // 682: sipush 26913
      // 685: ldc2_w 9047525029595589189
      // 688: lload 1
      // 689: lxor
      // 68a: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68f: sipush 20000
      // 692: ldc2_w 4145991409834167616
      // 695: lload 1
      // 696: lxor
      // 697: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69c: iastore
      // 69d: dup
      // 69e: sipush 6027
      // 6a1: ldc2_w 9172771705134535906
      // 6a4: lload 1
      // 6a5: lxor
      // 6a6: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ab: sipush 2232
      // 6ae: ldc2_w 2851054407155600380
      // 6b1: lload 1
      // 6b2: lxor
      // 6b3: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b8: iastore
      // 6b9: dup
      // 6ba: sipush 17072
      // 6bd: ldc2_w 1641144823573840349
      // 6c0: lload 1
      // 6c1: lxor
      // 6c2: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c7: sipush 19450
      // 6ca: ldc2_w 572350220615452815
      // 6cd: lload 1
      // 6ce: lxor
      // 6cf: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d4: iastore
      // 6d5: dup
      // 6d6: sipush 5644
      // 6d9: ldc2_w 1302807353640179043
      // 6dc: lload 1
      // 6dd: lxor
      // 6de: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e3: sipush 22907
      // 6e6: ldc2_w 1217707428079016499
      // 6e9: lload 1
      // 6ea: lxor
      // 6eb: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f0: iastore
      // 6f1: dup
      // 6f2: sipush 24439
      // 6f5: ldc2_w 8380534677012782098
      // 6f8: lload 1
      // 6f9: lxor
      // 6fa: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ff: sipush 20000
      // 702: ldc2_w 4145991409834167616
      // 705: lload 1
      // 706: lxor
      // 707: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70c: iastore
      // 70d: dup
      // 70e: sipush 10695
      // 711: ldc2_w 7943375571985132171
      // 714: lload 1
      // 715: lxor
      // 716: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71b: sipush 27178
      // 71e: ldc2_w 6729219277853141314
      // 721: lload 1
      // 722: lxor
      // 723: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 728: iastore
      // 729: dup
      // 72a: sipush 26836
      // 72d: ldc2_w 5121182785572678555
      // 730: lload 1
      // 731: lxor
      // 732: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 737: sipush 23549
      // 73a: ldc2_w 2717127585579636873
      // 73d: lload 1
      // 73e: lxor
      // 73f: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 744: iastore
      // 745: dup
      // 746: sipush 18227
      // 749: ldc2_w 7511636731419657304
      // 74c: lload 1
      // 74d: lxor
      // 74e: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 753: sipush 1307
      // 756: ldc2_w 1805957732355065450
      // 759: lload 1
      // 75a: lxor
      // 75b: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 760: iastore
      // 761: dup
      // 762: sipush 11416
      // 765: ldc2_w 6541320558919512039
      // 768: lload 1
      // 769: lxor
      // 76a: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76f: sipush 22907
      // 772: ldc2_w 1217707428079016499
      // 775: lload 1
      // 776: lxor
      // 777: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77c: iastore
      // 77d: ldc2_w 393151268867510330
      // 780: lload 1
      // 781: invokedynamic R (Ljava/lang/Object;JJ)La/N9; bsm=a/hb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 786: invokespecial a/bZ.<init> (La/xr;La/N9;)V
      // 789: putfield a/hb.G La/bZ;
      // 78c: aload 0
      // 78d: new a/ri
      // 790: dup
      // 791: aload 0
      // 792: getfield a/hb.G La/bZ;
      // 795: bipush 4
      // 796: newarray 10
      // 798: dup
      // 799: bipush 0
      // 79a: sipush 20883
      // 79d: ldc2_w 5358138135763751666
      // 7a0: lload 1
      // 7a1: lxor
      // 7a2: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a7: iastore
      // 7a8: dup
      // 7a9: bipush 1
      // 7aa: sipush 23549
      // 7ad: ldc2_w 2717127585579636873
      // 7b0: lload 1
      // 7b1: lxor
      // 7b2: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b7: iastore
      // 7b8: dup
      // 7b9: bipush 2
      // 7ba: sipush 22914
      // 7bd: ldc2_w 3033288583158569667
      // 7c0: lload 1
      // 7c1: lxor
      // 7c2: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c7: iastore
      // 7c8: dup
      // 7c9: bipush 3
      // 7ca: sipush 22907
      // 7cd: ldc2_w 1217707428079016499
      // 7d0: lload 1
      // 7d1: lxor
      // 7d2: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d7: iastore
      // 7d8: ldc2_w 393151268867510330
      // 7db: lload 1
      // 7dc: invokedynamic R (Ljava/lang/Object;JJ)La/N9; bsm=a/hb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e1: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 7e4: putfield a/hb.S La/ri;
      // 7e7: aload 0
      // 7e8: new a/ri
      // 7eb: dup
      // 7ec: aload 0
      // 7ed: getfield a/hb.G La/bZ;
      // 7f0: sipush 14993
      // 7f3: ldc2_w 2620996135410137570
      // 7f6: lload 1
      // 7f7: lxor
      // 7f8: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7fd: newarray 10
      // 7ff: dup
      // 800: bipush 0
      // 801: sipush 15632
      // 804: ldc2_w 20136963220897371
      // 807: lload 1
      // 808: lxor
      // 809: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80e: iastore
      // 80f: dup
      // 810: bipush 1
      // 811: sipush 22914
      // 814: ldc2_w 3033288583158569667
      // 817: lload 1
      // 818: lxor
      // 819: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81e: iastore
      // 81f: dup
      // 820: bipush 2
      // 821: sipush 20000
      // 824: ldc2_w 4145991409834167616
      // 827: lload 1
      // 828: lxor
      // 829: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82e: iastore
      // 82f: dup
      // 830: bipush 3
      // 831: sipush 13294
      // 834: ldc2_w 6472012991708360848
      // 837: lload 1
      // 838: lxor
      // 839: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83e: iastore
      // 83f: dup
      // 840: bipush 4
      // 841: sipush 14507
      // 844: ldc2_w 2943147958547119058
      // 847: lload 1
      // 848: lxor
      // 849: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84e: iastore
      // 84f: dup
      // 850: bipush 5
      // 851: sipush 22914
      // 854: ldc2_w 3033288583158569667
      // 857: lload 1
      // 858: lxor
      // 859: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85e: iastore
      // 85f: dup
      // 860: sipush 27373
      // 863: ldc2_w 6402232701118884269
      // 866: lload 1
      // 867: lxor
      // 868: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86d: sipush 1307
      // 870: ldc2_w 1805957732355065450
      // 873: lload 1
      // 874: lxor
      // 875: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87a: iastore
      // 87b: ldc2_w 393151268867510330
      // 87e: lload 1
      // 87f: invokedynamic R (Ljava/lang/Object;JJ)La/N9; bsm=a/hb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 884: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 887: putfield a/hb.d La/ri;
      // 88a: aload 0
      // 88b: new a/ri
      // 88e: dup
      // 88f: aload 0
      // 890: getfield a/hb.G La/bZ;
      // 893: bipush 4
      // 894: newarray 10
      // 896: dup
      // 897: bipush 0
      // 898: sipush 17511
      // 89b: ldc2_w 329970172418033417
      // 89e: lload 1
      // 89f: lxor
      // 8a0: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a5: iastore
      // 8a6: dup
      // 8a7: bipush 1
      // 8a8: sipush 24682
      // 8ab: ldc2_w 7792594840702690077
      // 8ae: lload 1
      // 8af: lxor
      // 8b0: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b5: iastore
      // 8b6: dup
      // 8b7: bipush 2
      // 8b8: sipush 32357
      // 8bb: ldc2_w 6736268654095088940
      // 8be: lload 1
      // 8bf: lxor
      // 8c0: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c5: iastore
      // 8c6: dup
      // 8c7: bipush 3
      // 8c8: sipush 23549
      // 8cb: ldc2_w 2717127585579636873
      // 8ce: lload 1
      // 8cf: lxor
      // 8d0: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d5: iastore
      // 8d6: ldc2_w 393151268867510330
      // 8d9: lload 1
      // 8da: invokedynamic R (Ljava/lang/Object;JJ)La/N9; bsm=a/hb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8df: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 8e2: putfield a/hb.a La/ri;
      // 8e5: aload 0
      // 8e6: new a/bN
      // 8e9: dup
      // 8ea: aload 0
      // 8eb: sipush 18655
      // 8ee: ldc2_w 5522579312450636696
      // 8f1: lload 1
      // 8f2: lxor
      // 8f3: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f8: newarray 10
      // 8fa: dup
      // 8fb: bipush 0
      // 8fc: sipush 19191
      // 8ff: ldc2_w 6862684895447058821
      // 902: lload 1
      // 903: lxor
      // 904: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 909: iastore
      // 90a: dup
      // 90b: bipush 1
      // 90c: sipush 14507
      // 90f: ldc2_w 2943147958547119058
      // 912: lload 1
      // 913: lxor
      // 914: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 919: iastore
      // 91a: dup
      // 91b: bipush 2
      // 91c: sipush 14361
      // 91f: ldc2_w 8761096173962623859
      // 922: lload 1
      // 923: lxor
      // 924: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 929: iastore
      // 92a: dup
      // 92b: bipush 3
      // 92c: sipush 22907
      // 92f: ldc2_w 1217707428079016499
      // 932: lload 1
      // 933: lxor
      // 934: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 939: iastore
      // 93a: dup
      // 93b: bipush 4
      // 93c: sipush 13156
      // 93f: ldc2_w 4991780523633209375
      // 942: lload 1
      // 943: lxor
      // 944: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 949: iastore
      // 94a: dup
      // 94b: bipush 5
      // 94c: sipush 23549
      // 94f: ldc2_w 2717127585579636873
      // 952: lload 1
      // 953: lxor
      // 954: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 959: iastore
      // 95a: dup
      // 95b: sipush 27373
      // 95e: ldc2_w 6402232701118884269
      // 961: lload 1
      // 962: lxor
      // 963: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 968: sipush 14361
      // 96b: ldc2_w 8761096173962623859
      // 96e: lload 1
      // 96f: lxor
      // 970: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 975: iastore
      // 976: dup
      // 977: sipush 14993
      // 97a: ldc2_w 2620996135410137570
      // 97d: lload 1
      // 97e: lxor
      // 97f: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 984: sipush 32137
      // 987: ldc2_w 1150799420302212847
      // 98a: lload 1
      // 98b: lxor
      // 98c: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 991: iastore
      // 992: dup
      // 993: sipush 26913
      // 996: ldc2_w 9047525029595589189
      // 999: lload 1
      // 99a: lxor
      // 99b: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a0: sipush 20000
      // 9a3: ldc2_w 4145991409834167616
      // 9a6: lload 1
      // 9a7: lxor
      // 9a8: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9ad: iastore
      // 9ae: dup
      // 9af: sipush 6027
      // 9b2: ldc2_w 9172771705134535906
      // 9b5: lload 1
      // 9b6: lxor
      // 9b7: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9bc: sipush 20738
      // 9bf: ldc2_w 1642451048512918087
      // 9c2: lload 1
      // 9c3: lxor
      // 9c4: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c9: iastore
      // 9ca: dup
      // 9cb: sipush 17072
      // 9ce: ldc2_w 1641144823573840349
      // 9d1: lload 1
      // 9d2: lxor
      // 9d3: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d8: sipush 23549
      // 9db: ldc2_w 2717127585579636873
      // 9de: lload 1
      // 9df: lxor
      // 9e0: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e5: iastore
      // 9e6: dup
      // 9e7: sipush 5644
      // 9ea: ldc2_w 1302807353640179043
      // 9ed: lload 1
      // 9ee: lxor
      // 9ef: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f4: sipush 23549
      // 9f7: ldc2_w 2717127585579636873
      // 9fa: lload 1
      // 9fb: lxor
      // 9fc: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a01: iastore
      // a02: dup
      // a03: sipush 24439
      // a06: ldc2_w 8380534677012782098
      // a09: lload 1
      // a0a: lxor
      // a0b: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a10: sipush 29433
      // a13: ldc2_w 8680511912520921527
      // a16: lload 1
      // a17: lxor
      // a18: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1d: iastore
      // a1e: dup
      // a1f: sipush 10695
      // a22: ldc2_w 7943375571985132171
      // a25: lload 1
      // a26: lxor
      // a27: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2c: sipush 1307
      // a2f: ldc2_w 1805957732355065450
      // a32: lload 1
      // a33: lxor
      // a34: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a39: iastore
      // a3a: dup
      // a3b: sipush 26836
      // a3e: ldc2_w 5121182785572678555
      // a41: lload 1
      // a42: lxor
      // a43: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a48: sipush 23549
      // a4b: ldc2_w 2717127585579636873
      // a4e: lload 1
      // a4f: lxor
      // a50: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a55: iastore
      // a56: dup
      // a57: sipush 18227
      // a5a: ldc2_w 7511636731419657304
      // a5d: lload 1
      // a5e: lxor
      // a5f: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a64: sipush 13156
      // a67: ldc2_w 4991780523633209375
      // a6a: lload 1
      // a6b: lxor
      // a6c: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a71: iastore
      // a72: dup
      // a73: sipush 11416
      // a76: ldc2_w 6541320558919512039
      // a79: lload 1
      // a7a: lxor
      // a7b: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a80: sipush 22914
      // a83: ldc2_w 3033288583158569667
      // a86: lload 1
      // a87: lxor
      // a88: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8d: iastore
      // a8e: ldc2_w 393151268867510330
      // a91: lload 1
      // a92: invokedynamic R (Ljava/lang/Object;JJ)La/N9; bsm=a/hb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a97: invokespecial a/bN.<init> (La/xr;La/N9;)V
      // a9a: dconst_1
      // a9b: ldc2_w 390276809586222772
      // a9e: lload 1
      // a9f: invokedynamic Î (Ljava/lang/Object;DJJ)La/bN; bsm=a/hb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa4: dconst_0
      // aa5: ldc2_w 391153895780836144
      // aa8: lload 1
      // aa9: invokedynamic Î (Ljava/lang/Object;DJJ)La/bN; bsm=a/hb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aae: ldc2_w 60.0
      // ab1: ldc2_w 390563097906907008
      // ab4: lload 1
      // ab5: invokedynamic Î (Ljava/lang/Object;DJJ)La/bN; bsm=a/hb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aba: ldc2_w 10.0
      // abd: ldc2_w 389942867743842370
      // ac0: lload 1
      // ac1: invokedynamic Î (Ljava/lang/Object;DJJ)La/bN; bsm=a/hb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac6: sipush 20704
      // ac9: ldc2_w 3939536902257418666
      // acc: lload 1
      // acd: lxor
      // ace: invokedynamic j (IJ)Ljava/lang/String; bsm=a/hb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad3: ldc2_w 392968613621851879
      // ad6: lload 1
      // ad7: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)La/bN; bsm=a/hb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // adc: putfield a/hb.j La/bN;
      // adf: aload 0
      // ae0: new a/bE
      // ae3: dup
      // ae4: aload 0
      // ae5: sipush 24439
      // ae8: ldc2_w 8380534677012782098
      // aeb: lload 1
      // aec: lxor
      // aed: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af2: newarray 10
      // af4: dup
      // af5: bipush 0
      // af6: sipush 19191
      // af9: ldc2_w 6862684895447058821
      // afc: lload 1
      // afd: lxor
      // afe: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b03: iastore
      // b04: dup
      // b05: bipush 1
      // b06: sipush 14507
      // b09: ldc2_w 2943147958547119058
      // b0c: lload 1
      // b0d: lxor
      // b0e: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b13: iastore
      // b14: dup
      // b15: bipush 2
      // b16: sipush 14361
      // b19: ldc2_w 8761096173962623859
      // b1c: lload 1
      // b1d: lxor
      // b1e: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b23: iastore
      // b24: dup
      // b25: bipush 3
      // b26: sipush 22907
      // b29: ldc2_w 1217707428079016499
      // b2c: lload 1
      // b2d: lxor
      // b2e: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b33: iastore
      // b34: dup
      // b35: bipush 4
      // b36: sipush 13156
      // b39: ldc2_w 4991780523633209375
      // b3c: lload 1
      // b3d: lxor
      // b3e: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b43: iastore
      // b44: dup
      // b45: bipush 5
      // b46: sipush 23549
      // b49: ldc2_w 2717127585579636873
      // b4c: lload 1
      // b4d: lxor
      // b4e: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b53: iastore
      // b54: dup
      // b55: sipush 27373
      // b58: ldc2_w 6402232701118884269
      // b5b: lload 1
      // b5c: lxor
      // b5d: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b62: sipush 14361
      // b65: ldc2_w 8761096173962623859
      // b68: lload 1
      // b69: lxor
      // b6a: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b6f: iastore
      // b70: dup
      // b71: sipush 14993
      // b74: ldc2_w 2620996135410137570
      // b77: lload 1
      // b78: lxor
      // b79: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7e: sipush 32137
      // b81: ldc2_w 1150799420302212847
      // b84: lload 1
      // b85: lxor
      // b86: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b8b: iastore
      // b8c: dup
      // b8d: sipush 26913
      // b90: ldc2_w 9047525029595589189
      // b93: lload 1
      // b94: lxor
      // b95: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9a: sipush 20000
      // b9d: ldc2_w 4145991409834167616
      // ba0: lload 1
      // ba1: lxor
      // ba2: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ba7: iastore
      // ba8: dup
      // ba9: sipush 6027
      // bac: ldc2_w 9172771705134535906
      // baf: lload 1
      // bb0: lxor
      // bb1: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb6: sipush 32737
      // bb9: ldc2_w 1003494780859333785
      // bbc: lload 1
      // bbd: lxor
      // bbe: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc3: iastore
      // bc4: dup
      // bc5: sipush 17072
      // bc8: ldc2_w 1641144823573840349
      // bcb: lload 1
      // bcc: lxor
      // bcd: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd2: sipush 22907
      // bd5: ldc2_w 1217707428079016499
      // bd8: lload 1
      // bd9: lxor
      // bda: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bdf: iastore
      // be0: dup
      // be1: sipush 5644
      // be4: ldc2_w 1302807353640179043
      // be7: lload 1
      // be8: lxor
      // be9: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bee: sipush 10163
      // bf1: ldc2_w 6379592994684921077
      // bf4: lload 1
      // bf5: lxor
      // bf6: invokedynamic q (IJ)I bsm=a/hb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bfb: iastore
      // bfc: ldc2_w 393151268867510330
      // bff: lload 1
      // c00: invokedynamic R (Ljava/lang/Object;JJ)La/N9; bsm=a/hb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c05: invokespecial a/bE.<init> (La/xr;La/N9;)V
      // c08: ldc2_w 393344572469396449
      // c0b: lload 1
      // c0c: invokedynamic N (JJ)La/fS; bsm=a/hb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c11: ldc2_w 393835112668436469
      // c14: lload 1
      // c15: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)La/bE; bsm=a/hb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c1a: putfield a/hb.N La/bE;
      // c1d: aload 0
      // c1e: ldc2_w 392543245267874083
      // c21: lload 1
      // c22: invokedynamic R (JJ)La/aZ; bsm=a/hb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c27: putfield a/hb.M La/aZ;
      // c2a: aload 0
      // c2b: new a/HV
      // c2e: dup
      // c2f: invokespecial a/HV.<init> ()V
      // c32: putfield a/hb.k La/HV;
      // c35: aload 0
      // c36: getfield a/hb.N La/bE;
      // c39: aload 0
      // c3a: getfield a/hb.d La/ri;
      // c3d: dup
      // c3e: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // c41: pop
      // c42: invokedynamic get (La/ri;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/ri.P ()Z, ()Ljava/lang/Boolean; ]
      // c47: ldc2_w 391208328305684358
      // c4a: lload 1
      // c4b: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AY; bsm=a/hb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c50: pop
      // c51: aload 0
      // c52: getfield a/hb.j La/bN;
      // c55: aload 0
      // c56: getfield a/hb.a La/ri;
      // c59: dup
      // c5a: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // c5d: pop
      // c5e: invokedynamic get (La/ri;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/ri.P ()Z, ()Ljava/lang/Boolean; ]
      // c63: ldc2_w 392403710881725930
      // c66: lload 1
      // c67: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AY; bsm=a/hb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c6c: pop
      // c6d: ldc2_w 393259850469593602
      // c70: lload 1
      // c71: invokedynamic R (JJ)Z bsm=a/hb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c76: ifeq ca2
      // c79: iload 3
      // c7a: ifeq c98
      // c7d: goto c8a
      // c80: ldc2_w 389666300511587569
      // c83: lload 1
      // c84: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/hb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c89: athrow
      // c8a: bipush 0
      // c8b: goto c99
      // c8e: ldc2_w 389666300511587569
      // c91: lload 1
      // c92: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/hb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c97: athrow
      // c98: bipush 1
      // c99: ldc2_w 393905036623980822
      // c9c: lload 1
      // c9d: invokedynamic R (ZJJ)V bsm=a/hb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ca2: return
      // try (341 -> 1422): 1423 a/Pl
      // try (1420 -> 1429): 1429 a/Pl
   }

   @Override
   public native void W();

   @EventHandler
   public native void m(Yr var1);

   @EventHandler
   public native void m(Y5 var1);

   @EventHandler
   public native void u(JL var1);

   @EventHandler
   public native void F(Jb var1);

   @EventHandler
   public native void k(Yh var1);

   native void w(Object @Nullable [] var1);

   native float c(Object[] var1);

   private native void O(Object[] var1);

   private native boolean V(Object[] var1);

   private native boolean Z(Object[] var1);

   @Generated
   public native bZ X();

   @Generated
   public native ri O();

   @Generated
   public native ri j();

   @Generated
   public native bN U();

   @Generated
   public native bN J();

   @Generated
   public native bZ V();

   @Generated
   public native ri J();

   @Generated
   public native ri S();

   @Generated
   public native ri n();

   @Generated
   public native bN p();

   @Generated
   public native bE O();

   @Generated
   public native aZ y();

   @Generated
   public native boolean p();

   @Generated
   public native boolean J();

   @Generated
   native HV o(Object[] var1);

   static {
      Loader.initClass(hb.class);
      _8e2bbd29be14d8f9b42fa68d6b85819d();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int b(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native int a(long var0, long var2);

   private static native void a();

   private static native Class b(long var0, long var2);

   private static native Field a(Class var0, String var1, Class var2);

   private static native Field b(Class var0, String var1, Class var2);

   private static native Field c(long var0, long var2);

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(long var0, long var2);

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native void _8e2bbd29be14d8f9b42fa68d6b85819d();
}
