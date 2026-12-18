package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Comparator;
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

public class Uz extends UI<cs> {
   private final OD C;
   private final AQ b;
   private final AQ G;
   private final AQ A;
   private final AG O;
   private final AG M;
   private final Kv W;
   private final Kv q;
   private final List<nY> c;
   private final Map<v4, ft> r;
   private List<nH> B;
   private long k;
   private static String I;
   private static final long d = odd.EG(MethodHandles.lookup().lookupClass());
   private static final String e;
   private static final long[] f;
   private static final ConcurrentMap i;
   private static final Map j;
   private static final long p;
   private static final Object[] s = new Object[13];
   private static final String[] t = new String[13];

   public Uz() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Uz.d J
      // 003: ldc2_w 128336187996453
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 29538821062147
      // 00d: lxor
      // 00e: lstore 3
      // 00f: dup2
      // 010: ldc2_w 45698722039826
      // 013: lxor
      // 014: lstore 5
      // 016: dup2
      // 017: ldc2_w 107337975656179
      // 01a: lxor
      // 01b: lstore 7
      // 01d: pop2
      // 01e: aload 0
      // 01f: sipush 29203
      // 022: ldc2_w 906382790202164708
      // 025: lload 1
      // 026: lxor
      // 027: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: getstatic a/De.Nz La/De;
      // 02f: getstatic a/Uz.e Ljava/lang/String;
      // 032: invokedynamic t ()La/ym; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (La/Uj;I)Ljava/lang/Object;, a/cs.<init> (La/Uj;I)V, (La/Uj;I)La/cs; ]
      // 037: invokespecial a/UI.<init> (ILa/De;Ljava/lang/String;La/ym;)V
      // 03a: aload 0
      // 03b: new a/OD
      // 03e: dup
      // 03f: aload 0
      // 040: bipush 0
      // 041: invokespecial a/OD.<init> (La/xr;Z)V
      // 044: putfield a/Uz.C La/OD;
      // 047: aload 0
      // 048: new a/AQ
      // 04b: dup
      // 04c: aload 0
      // 04d: sipush 22645
      // 050: ldc2_w 2318745942510940074
      // 053: lload 1
      // 054: lxor
      // 055: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: newarray 10
      // 05c: dup
      // 05d: bipush 0
      // 05e: sipush 8184
      // 061: ldc2_w 7189529494957811742
      // 064: lload 1
      // 065: lxor
      // 066: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: iastore
      // 06c: dup
      // 06d: bipush 1
      // 06e: sipush 30363
      // 071: ldc2_w 6251070097105748325
      // 074: lload 1
      // 075: lxor
      // 076: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: iastore
      // 07c: dup
      // 07d: bipush 2
      // 07e: sipush 31775
      // 081: ldc2_w 3544471418977061875
      // 084: lload 1
      // 085: lxor
      // 086: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: iastore
      // 08c: dup
      // 08d: bipush 3
      // 08e: sipush 20545
      // 091: ldc2_w 6681570545763821486
      // 094: lload 1
      // 095: lxor
      // 096: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: iastore
      // 09c: dup
      // 09d: bipush 4
      // 09e: sipush 13341
      // 0a1: ldc2_w 2715044643344073702
      // 0a4: lload 1
      // 0a5: lxor
      // 0a6: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: iastore
      // 0ac: dup
      // 0ad: bipush 5
      // 0ae: sipush 11944
      // 0b1: ldc2_w 5810882078424324429
      // 0b4: lload 1
      // 0b5: lxor
      // 0b6: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: iastore
      // 0bc: dup
      // 0bd: sipush 23187
      // 0c0: ldc2_w 2762858404605504881
      // 0c3: lload 1
      // 0c4: lxor
      // 0c5: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: sipush 12831
      // 0cd: ldc2_w 3806549374261380549
      // 0d0: lload 1
      // 0d1: lxor
      // 0d2: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: iastore
      // 0d8: dup
      // 0d9: sipush 25878
      // 0dc: ldc2_w 2168152164335653600
      // 0df: lload 1
      // 0e0: lxor
      // 0e1: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: sipush 13051
      // 0e9: ldc2_w 8996865134479721767
      // 0ec: lload 1
      // 0ed: lxor
      // 0ee: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: iastore
      // 0f4: dup
      // 0f5: sipush 6704
      // 0f8: ldc2_w 1394757217281732048
      // 0fb: lload 1
      // 0fc: lxor
      // 0fd: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: sipush 15958
      // 105: ldc2_w 2527955255433251241
      // 108: lload 1
      // 109: lxor
      // 10a: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: iastore
      // 110: dup
      // 111: sipush 12234
      // 114: ldc2_w 4209101310958950456
      // 117: lload 1
      // 118: lxor
      // 119: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: sipush 29095
      // 121: ldc2_w 4296363739354203716
      // 124: lload 1
      // 125: lxor
      // 126: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: iastore
      // 12c: dup
      // 12d: sipush 27571
      // 130: ldc2_w 862179644755418206
      // 133: lload 1
      // 134: lxor
      // 135: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: sipush 23853
      // 13d: ldc2_w 6889331812941507288
      // 140: lload 1
      // 141: lxor
      // 142: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: iastore
      // 148: invokestatic a/N9.N ([I)La/N9;
      // 14b: invokespecial a/AQ.<init> (La/xr;La/N9;)V
      // 14e: bipush 1
      // 14f: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 152: invokevirtual a/AQ.A (Ljava/lang/Object;)La/A7;
      // 155: checkcast a/AQ
      // 158: putfield a/Uz.b La/AQ;
      // 15b: aload 0
      // 15c: new a/AQ
      // 15f: dup
      // 160: aload 0
      // 161: sipush 13193
      // 164: ldc2_w 7078569365697414265
      // 167: lload 1
      // 168: lxor
      // 169: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: newarray 10
      // 170: dup
      // 171: bipush 0
      // 172: sipush 5750
      // 175: ldc2_w 174481862922985858
      // 178: lload 1
      // 179: lxor
      // 17a: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: iastore
      // 180: dup
      // 181: bipush 1
      // 182: sipush 20545
      // 185: ldc2_w 6681570545763821486
      // 188: lload 1
      // 189: lxor
      // 18a: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: iastore
      // 190: dup
      // 191: bipush 2
      // 192: sipush 30363
      // 195: ldc2_w 6251070097105748325
      // 198: lload 1
      // 199: lxor
      // 19a: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: iastore
      // 1a0: dup
      // 1a1: bipush 3
      // 1a2: sipush 10534
      // 1a5: ldc2_w 6124541684040097487
      // 1a8: lload 1
      // 1a9: lxor
      // 1aa: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: iastore
      // 1b0: dup
      // 1b1: bipush 4
      // 1b2: sipush 20990
      // 1b5: ldc2_w 40617586266711554
      // 1b8: lload 1
      // 1b9: lxor
      // 1ba: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf: iastore
      // 1c0: dup
      // 1c1: bipush 5
      // 1c2: sipush 15958
      // 1c5: ldc2_w 2527955255433251241
      // 1c8: lload 1
      // 1c9: lxor
      // 1ca: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: iastore
      // 1d0: dup
      // 1d1: sipush 23187
      // 1d4: ldc2_w 2762858404605504881
      // 1d7: lload 1
      // 1d8: lxor
      // 1d9: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1de: sipush 12831
      // 1e1: ldc2_w 3806549374261380549
      // 1e4: lload 1
      // 1e5: lxor
      // 1e6: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: iastore
      // 1ec: dup
      // 1ed: sipush 25878
      // 1f0: ldc2_w 2168152164335653600
      // 1f3: lload 1
      // 1f4: lxor
      // 1f5: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fa: sipush 13341
      // 1fd: ldc2_w 2715044643344073702
      // 200: lload 1
      // 201: lxor
      // 202: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 207: iastore
      // 208: dup
      // 209: sipush 6704
      // 20c: ldc2_w 1394757217281732048
      // 20f: lload 1
      // 210: lxor
      // 211: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 216: sipush 23302
      // 219: ldc2_w 8416444473768619240
      // 21c: lload 1
      // 21d: lxor
      // 21e: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: iastore
      // 224: dup
      // 225: sipush 12234
      // 228: ldc2_w 4209101310958950456
      // 22b: lload 1
      // 22c: lxor
      // 22d: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: sipush 18783
      // 235: ldc2_w 770495511300292228
      // 238: lload 1
      // 239: lxor
      // 23a: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23f: iastore
      // 240: dup
      // 241: sipush 27571
      // 244: ldc2_w 862179644755418206
      // 247: lload 1
      // 248: lxor
      // 249: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24e: sipush 31775
      // 251: ldc2_w 3544471418977061875
      // 254: lload 1
      // 255: lxor
      // 256: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25b: iastore
      // 25c: dup
      // 25d: sipush 22645
      // 260: ldc2_w 2318745942510940074
      // 263: lload 1
      // 264: lxor
      // 265: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26a: sipush 18783
      // 26d: ldc2_w 770495511300292228
      // 270: lload 1
      // 271: lxor
      // 272: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 277: iastore
      // 278: dup
      // 279: sipush 21943
      // 27c: ldc2_w 8684579153846149715
      // 27f: lload 1
      // 280: lxor
      // 281: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 286: sipush 17648
      // 289: ldc2_w 6748003289546404653
      // 28c: lload 1
      // 28d: lxor
      // 28e: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 293: iastore
      // 294: invokestatic a/N9.N ([I)La/N9;
      // 297: invokespecial a/AQ.<init> (La/xr;La/N9;)V
      // 29a: bipush 1
      // 29b: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 29e: invokevirtual a/AQ.A (Ljava/lang/Object;)La/A7;
      // 2a1: checkcast a/AQ
      // 2a4: putfield a/Uz.G La/AQ;
      // 2a7: aload 0
      // 2a8: new a/AQ
      // 2ab: dup
      // 2ac: aload 0
      // 2ad: sipush 27134
      // 2b0: ldc2_w 1960137493900369414
      // 2b3: lload 1
      // 2b4: lxor
      // 2b5: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ba: newarray 10
      // 2bc: dup
      // 2bd: bipush 0
      // 2be: sipush 15167
      // 2c1: ldc2_w 155357453605522645
      // 2c4: lload 1
      // 2c5: lxor
      // 2c6: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cb: iastore
      // 2cc: dup
      // 2cd: bipush 1
      // 2ce: sipush 15958
      // 2d1: ldc2_w 2527955255433251241
      // 2d4: lload 1
      // 2d5: lxor
      // 2d6: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2db: iastore
      // 2dc: dup
      // 2dd: bipush 2
      // 2de: sipush 28746
      // 2e1: ldc2_w 1521669643356833719
      // 2e4: lload 1
      // 2e5: lxor
      // 2e6: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2eb: iastore
      // 2ec: dup
      // 2ed: bipush 3
      // 2ee: sipush 23853
      // 2f1: ldc2_w 6889331812941507288
      // 2f4: lload 1
      // 2f5: lxor
      // 2f6: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fb: iastore
      // 2fc: dup
      // 2fd: bipush 4
      // 2fe: sipush 13341
      // 301: ldc2_w 2715044643344073702
      // 304: lload 1
      // 305: lxor
      // 306: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30b: iastore
      // 30c: dup
      // 30d: bipush 5
      // 30e: sipush 24610
      // 311: ldc2_w 3579570435586168785
      // 314: lload 1
      // 315: lxor
      // 316: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31b: iastore
      // 31c: dup
      // 31d: sipush 23187
      // 320: ldc2_w 2762858404605504881
      // 323: lload 1
      // 324: lxor
      // 325: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32a: sipush 18783
      // 32d: ldc2_w 770495511300292228
      // 330: lload 1
      // 331: lxor
      // 332: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 337: iastore
      // 338: dup
      // 339: sipush 25878
      // 33c: ldc2_w 2168152164335653600
      // 33f: lload 1
      // 340: lxor
      // 341: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 346: sipush 28746
      // 349: ldc2_w 1521669643356833719
      // 34c: lload 1
      // 34d: lxor
      // 34e: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 353: iastore
      // 354: dup
      // 355: sipush 6704
      // 358: ldc2_w 1394757217281732048
      // 35b: lload 1
      // 35c: lxor
      // 35d: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 362: sipush 23853
      // 365: ldc2_w 6889331812941507288
      // 368: lload 1
      // 369: lxor
      // 36a: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36f: iastore
      // 370: dup
      // 371: sipush 12234
      // 374: ldc2_w 4209101310958950456
      // 377: lload 1
      // 378: lxor
      // 379: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37e: sipush 13341
      // 381: ldc2_w 2715044643344073702
      // 384: lload 1
      // 385: lxor
      // 386: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38b: iastore
      // 38c: dup
      // 38d: sipush 27571
      // 390: ldc2_w 862179644755418206
      // 393: lload 1
      // 394: lxor
      // 395: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39a: sipush 23855
      // 39d: ldc2_w 8113439954363558596
      // 3a0: lload 1
      // 3a1: lxor
      // 3a2: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a7: iastore
      // 3a8: dup
      // 3a9: sipush 22645
      // 3ac: ldc2_w 2318745942510940074
      // 3af: lload 1
      // 3b0: lxor
      // 3b1: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b6: sipush 12831
      // 3b9: ldc2_w 3806549374261380549
      // 3bc: lload 1
      // 3bd: lxor
      // 3be: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c3: iastore
      // 3c4: dup
      // 3c5: sipush 21943
      // 3c8: ldc2_w 8684579153846149715
      // 3cb: lload 1
      // 3cc: lxor
      // 3cd: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d2: sipush 18783
      // 3d5: ldc2_w 770495511300292228
      // 3d8: lload 1
      // 3d9: lxor
      // 3da: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3df: iastore
      // 3e0: dup
      // 3e1: sipush 13193
      // 3e4: ldc2_w 7078569365697414265
      // 3e7: lload 1
      // 3e8: lxor
      // 3e9: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ee: sipush 30363
      // 3f1: ldc2_w 6251070097105748325
      // 3f4: lload 1
      // 3f5: lxor
      // 3f6: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fb: iastore
      // 3fc: invokestatic a/N9.N ([I)La/N9;
      // 3ff: invokespecial a/AQ.<init> (La/xr;La/N9;)V
      // 402: bipush 0
      // 403: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 406: invokevirtual a/AQ.A (Ljava/lang/Object;)La/A7;
      // 409: checkcast a/AQ
      // 40c: putfield a/Uz.A La/AQ;
      // 40f: aload 0
      // 410: new a/AG
      // 413: dup
      // 414: aload 0
      // 415: sipush 13193
      // 418: ldc2_w 7078569365697414265
      // 41b: lload 1
      // 41c: lxor
      // 41d: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 422: newarray 10
      // 424: dup
      // 425: bipush 0
      // 426: sipush 31360
      // 429: ldc2_w 7156912454310858088
      // 42c: lload 1
      // 42d: lxor
      // 42e: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 433: iastore
      // 434: dup
      // 435: bipush 1
      // 436: sipush 30363
      // 439: ldc2_w 6251070097105748325
      // 43c: lload 1
      // 43d: lxor
      // 43e: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 443: iastore
      // 444: dup
      // 445: bipush 2
      // 446: sipush 10534
      // 449: ldc2_w 6124541684040097487
      // 44c: lload 1
      // 44d: lxor
      // 44e: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 453: iastore
      // 454: dup
      // 455: bipush 3
      // 456: sipush 13188
      // 459: ldc2_w 4129561764399137882
      // 45c: lload 1
      // 45d: lxor
      // 45e: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 463: iastore
      // 464: dup
      // 465: bipush 4
      // 466: sipush 31775
      // 469: ldc2_w 3544471418977061875
      // 46c: lload 1
      // 46d: lxor
      // 46e: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 473: iastore
      // 474: dup
      // 475: bipush 5
      // 476: sipush 23853
      // 479: ldc2_w 6889331812941507288
      // 47c: lload 1
      // 47d: lxor
      // 47e: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 483: iastore
      // 484: dup
      // 485: sipush 23187
      // 488: ldc2_w 2762858404605504881
      // 48b: lload 1
      // 48c: lxor
      // 48d: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 492: sipush 28746
      // 495: ldc2_w 1521669643356833719
      // 498: lload 1
      // 499: lxor
      // 49a: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49f: iastore
      // 4a0: dup
      // 4a1: sipush 25878
      // 4a4: ldc2_w 2168152164335653600
      // 4a7: lload 1
      // 4a8: lxor
      // 4a9: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ae: sipush 13341
      // 4b1: ldc2_w 2715044643344073702
      // 4b4: lload 1
      // 4b5: lxor
      // 4b6: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4bb: iastore
      // 4bc: dup
      // 4bd: sipush 6704
      // 4c0: ldc2_w 1394757217281732048
      // 4c3: lload 1
      // 4c4: lxor
      // 4c5: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ca: sipush 23302
      // 4cd: ldc2_w 8416444473768619240
      // 4d0: lload 1
      // 4d1: lxor
      // 4d2: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d7: iastore
      // 4d8: dup
      // 4d9: sipush 12234
      // 4dc: ldc2_w 4209101310958950456
      // 4df: lload 1
      // 4e0: lxor
      // 4e1: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e6: sipush 18783
      // 4e9: ldc2_w 770495511300292228
      // 4ec: lload 1
      // 4ed: lxor
      // 4ee: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f3: iastore
      // 4f4: dup
      // 4f5: sipush 27571
      // 4f8: ldc2_w 862179644755418206
      // 4fb: lload 1
      // 4fc: lxor
      // 4fd: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 502: sipush 31775
      // 505: ldc2_w 3544471418977061875
      // 508: lload 1
      // 509: lxor
      // 50a: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50f: iastore
      // 510: dup
      // 511: sipush 22645
      // 514: ldc2_w 2318745942510940074
      // 517: lload 1
      // 518: lxor
      // 519: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51e: sipush 18783
      // 521: ldc2_w 770495511300292228
      // 524: lload 1
      // 525: lxor
      // 526: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52b: iastore
      // 52c: dup
      // 52d: sipush 21943
      // 530: ldc2_w 8684579153846149715
      // 533: lload 1
      // 534: lxor
      // 535: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53a: sipush 17648
      // 53d: ldc2_w 6748003289546404653
      // 540: lload 1
      // 541: lxor
      // 542: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 547: iastore
      // 548: invokestatic a/N9.N ([I)La/N9;
      // 54b: invokespecial a/AG.<init> (La/xr;La/N9;)V
      // 54e: getstatic a/Kf.I La/od;
      // 551: invokevirtual a/AG.w (La/od;)La/AG;
      // 554: putfield a/Uz.O La/AG;
      // 557: aload 0
      // 558: new a/AG
      // 55b: dup
      // 55c: aload 0
      // 55d: sipush 27134
      // 560: ldc2_w 1960137493900369414
      // 563: lload 1
      // 564: lxor
      // 565: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56a: newarray 10
      // 56c: dup
      // 56d: bipush 0
      // 56e: sipush 5750
      // 571: ldc2_w 174481862922985858
      // 574: lload 1
      // 575: lxor
      // 576: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57b: iastore
      // 57c: dup
      // 57d: bipush 1
      // 57e: sipush 15958
      // 581: ldc2_w 2527955255433251241
      // 584: lload 1
      // 585: lxor
      // 586: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58b: iastore
      // 58c: dup
      // 58d: bipush 2
      // 58e: sipush 19151
      // 591: ldc2_w 8248659462440664366
      // 594: lload 1
      // 595: lxor
      // 596: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59b: iastore
      // 59c: dup
      // 59d: bipush 3
      // 59e: sipush 10534
      // 5a1: ldc2_w 6124541684040097487
      // 5a4: lload 1
      // 5a5: lxor
      // 5a6: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ab: iastore
      // 5ac: dup
      // 5ad: bipush 4
      // 5ae: sipush 13188
      // 5b1: ldc2_w 4129561764399137882
      // 5b4: lload 1
      // 5b5: lxor
      // 5b6: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5bb: iastore
      // 5bc: dup
      // 5bd: bipush 5
      // 5be: sipush 31775
      // 5c1: ldc2_w 3544471418977061875
      // 5c4: lload 1
      // 5c5: lxor
      // 5c6: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5cb: iastore
      // 5cc: dup
      // 5cd: sipush 23187
      // 5d0: ldc2_w 2762858404605504881
      // 5d3: lload 1
      // 5d4: lxor
      // 5d5: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5da: sipush 23853
      // 5dd: ldc2_w 6889331812941507288
      // 5e0: lload 1
      // 5e1: lxor
      // 5e2: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e7: iastore
      // 5e8: dup
      // 5e9: sipush 25878
      // 5ec: ldc2_w 2168152164335653600
      // 5ef: lload 1
      // 5f0: lxor
      // 5f1: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f6: sipush 28746
      // 5f9: ldc2_w 1521669643356833719
      // 5fc: lload 1
      // 5fd: lxor
      // 5fe: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 603: iastore
      // 604: dup
      // 605: sipush 6704
      // 608: ldc2_w 1394757217281732048
      // 60b: lload 1
      // 60c: lxor
      // 60d: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 612: sipush 13341
      // 615: ldc2_w 2715044643344073702
      // 618: lload 1
      // 619: lxor
      // 61a: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61f: iastore
      // 620: dup
      // 621: sipush 12234
      // 624: ldc2_w 4209101310958950456
      // 627: lload 1
      // 628: lxor
      // 629: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62e: sipush 23302
      // 631: ldc2_w 8416444473768619240
      // 634: lload 1
      // 635: lxor
      // 636: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63b: iastore
      // 63c: dup
      // 63d: sipush 27571
      // 640: ldc2_w 862179644755418206
      // 643: lload 1
      // 644: lxor
      // 645: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64a: sipush 18783
      // 64d: ldc2_w 770495511300292228
      // 650: lload 1
      // 651: lxor
      // 652: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 657: iastore
      // 658: dup
      // 659: sipush 22645
      // 65c: ldc2_w 2318745942510940074
      // 65f: lload 1
      // 660: lxor
      // 661: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 666: sipush 31775
      // 669: ldc2_w 3544471418977061875
      // 66c: lload 1
      // 66d: lxor
      // 66e: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 673: iastore
      // 674: dup
      // 675: sipush 21943
      // 678: ldc2_w 8684579153846149715
      // 67b: lload 1
      // 67c: lxor
      // 67d: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 682: sipush 18783
      // 685: ldc2_w 770495511300292228
      // 688: lload 1
      // 689: lxor
      // 68a: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68f: iastore
      // 690: dup
      // 691: sipush 13193
      // 694: ldc2_w 7078569365697414265
      // 697: lload 1
      // 698: lxor
      // 699: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69e: sipush 17648
      // 6a1: ldc2_w 6748003289546404653
      // 6a4: lload 1
      // 6a5: lxor
      // 6a6: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ab: iastore
      // 6ac: invokestatic a/N9.N ([I)La/N9;
      // 6af: invokespecial a/AG.<init> (La/xr;La/N9;)V
      // 6b2: getstatic a/Kf.G La/od;
      // 6b5: invokevirtual a/AG.w (La/od;)La/AG;
      // 6b8: putfield a/Uz.M La/AG;
      // 6bb: aload 0
      // 6bc: new a/Kv
      // 6bf: dup
      // 6c0: invokespecial a/Kv.<init> ()V
      // 6c3: putfield a/Uz.W La/Kv;
      // 6c6: ldc2_w -7585453316877694869
      // 6c9: lload 1
      // 6ca: invokedynamic ç (JJ)Ljava/lang/String; bsm=a/Uz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6cf: aload 0
      // 6d0: new a/Kv
      // 6d3: dup
      // 6d4: invokespecial a/Kv.<init> ()V
      // 6d7: putfield a/Uz.q La/Kv;
      // 6da: aload 0
      // 6db: new java/util/ArrayList
      // 6de: dup
      // 6df: invokespecial java/util/ArrayList.<init> ()V
      // 6e2: putfield a/Uz.c Ljava/util/List;
      // 6e5: aload 0
      // 6e6: new java/util/IdentityHashMap
      // 6e9: dup
      // 6ea: invokespecial java/util/IdentityHashMap.<init> ()V
      // 6ed: putfield a/Uz.r Ljava/util/Map;
      // 6f0: astore 9
      // 6f2: aload 0
      // 6f3: invokestatic java/util/List.of ()Ljava/util/List;
      // 6f6: putfield a/Uz.B Ljava/util/List;
      // 6f9: aload 0
      // 6fa: getstatic a/Uz.p J
      // 6fd: putfield a/Uz.k J
      // 700: aload 0
      // 701: getfield a/Uz.G La/AQ;
      // 704: aload 0
      // 705: lload 3
      // 706: invokedynamic get (La/Uz;J)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/Uz.lambda$new$0 (J)Ljava/lang/Boolean;, ()Ljava/lang/Boolean; ]
      // 70b: invokevirtual a/AQ.P (Ljava/util/function/Supplier;)La/AY;
      // 70e: pop
      // 70f: aload 0
      // 710: getfield a/Uz.O La/AG;
      // 713: aload 0
      // 714: lload 5
      // 716: invokedynamic get (La/Uz;J)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/Uz.lambda$new$1 (J)Ljava/lang/Boolean;, ()Ljava/lang/Boolean; ]
      // 71b: invokevirtual a/AG.P (Ljava/util/function/Supplier;)La/AY;
      // 71e: pop
      // 71f: aload 0
      // 720: getfield a/Uz.M La/AG;
      // 723: aload 0
      // 724: lload 7
      // 726: invokedynamic get (La/Uz;J)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/Uz.lambda$new$2 (J)Ljava/lang/Boolean;, ()Ljava/lang/Boolean; ]
      // 72b: invokevirtual a/AG.P (Ljava/util/function/Supplier;)La/AY;
      // 72e: pop
      // 72f: aload 9
      // 731: ifnull 765
      // 734: ldc2_w -7585335466245035136
      // 737: lload 1
      // 738: invokedynamic ç (JJ)Z bsm=a/Uz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73d: ifeq 75b
      // 740: goto 74d
      // 743: ldc2_w -7585241547804945219
      // 746: lload 1
      // 747: invokedynamic ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74c: athrow
      // 74d: bipush 0
      // 74e: goto 75c
      // 751: ldc2_w -7585241547804945219
      // 754: lload 1
      // 755: invokedynamic ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75a: athrow
      // 75b: bipush 1
      // 75c: ldc2_w -7585278613024538961
      // 75f: lload 1
      // 760: invokedynamic ç (ZJJ)V bsm=a/Uz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 765: return
      // try (800 -> 833): 834 a/Pl
      // try (829 -> 840): 840 a/Pl
   }

   protected void X(cs param1, @Nullable z1 param2, boolean param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Uz.d J
      // 003: ldc2_w 78106615511228
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 116267908970702
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 39938193898513
      // 016: lxor
      // 017: lstore 8
      // 019: dup2
      // 01a: ldc2_w 40705876245332
      // 01d: lxor
      // 01e: lstore 10
      // 020: pop2
      // 021: ldc2_w 6278648814853523954
      // 024: lload 4
      // 026: invokedynamic ç (JJ)Ljava/lang/String; bsm=a/Uz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: aload 0
      // 02c: getfield a/Uz.C La/OD;
      // 02f: aload 1
      // 030: invokevirtual a/OD.Q (La/ci;)V
      // 033: astore 12
      // 035: aload 1
      // 036: getfield a/cs.M La/HO;
      // 039: aload 0
      // 03a: getfield a/Uz.A La/AQ;
      // 03d: invokevirtual a/AQ.f ()Ljava/lang/Object;
      // 040: checkcast java/lang/Boolean
      // 043: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 046: aload 12
      // 048: ifnonnull 05d
      // 04b: ifne 060
      // 04e: goto 05c
      // 051: ldc2_w 6278858668225762596
      // 054: lload 4
      // 056: invokedynamic ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: athrow
      // 05c: bipush 1
      // 05d: goto 061
      // 060: bipush 0
      // 061: invokevirtual a/HO.B (Z)V
      // 064: aload 0
      // 065: lload 6
      // 067: bipush 1
      // 068: anewarray 341
      // 06b: dup_x2
      // 06c: dup_x2
      // 06d: pop
      // 06e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 071: bipush 0
      // 072: swap
      // 073: aastore
      // 074: invokevirtual a/Uz.b ([Ljava/lang/Object;)V
      // 077: aload 0
      // 078: getfield a/Uz.b La/AQ;
      // 07b: invokevirtual a/AQ.f ()Ljava/lang/Object;
      // 07e: checkcast java/lang/Boolean
      // 081: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 084: istore 13
      // 086: aload 0
      // 087: getfield a/Uz.G La/AQ;
      // 08a: invokevirtual a/AQ.f ()Ljava/lang/Object;
      // 08d: checkcast java/lang/Boolean
      // 090: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 093: dup
      // 094: istore 19
      // 096: aload 12
      // 098: ifnonnull 0e3
      // 09b: ifeq 0c4
      // 09e: goto 0ac
      // 0a1: ldc2_w 6278858668225762596
      // 0a4: lload 4
      // 0a6: invokedynamic ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: athrow
      // 0ac: iload 19
      // 0ae: sipush 32480
      // 0b1: ldc2_w 4728114713572821150
      // 0b4: lload 4
      // 0b6: lxor
      // 0b7: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: ixor
      // 0bd: istore 20
      // 0bf: aload 12
      // 0c1: ifnull 366
      // 0c4: iload 19
      // 0c6: sipush 17212
      // 0c9: ldc2_w 8379694320095032671
      // 0cc: lload 4
      // 0ce: lxor
      // 0cf: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: ixor
      // 0d5: goto 0e3
      // 0d8: ldc2_w 6278858668225762596
      // 0db: lload 4
      // 0dd: invokedynamic ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: athrow
      // 0e3: istore 20
      // 0e5: aload 12
      // 0e7: ifnull 366
      // 0ea: iload 13
      // 0ec: dup
      // 0ed: aload 12
      // 0ef: ifnonnull 13b
      // 0f2: goto 100
      // 0f5: ldc2_w 6278858668225762596
      // 0f8: lload 4
      // 0fa: invokedynamic ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: athrow
      // 100: istore 19
      // 102: ifne 11d
      // 105: iload 19
      // 107: sipush 7655
      // 10a: ldc2_w 116694446959766407
      // 10d: lload 4
      // 10f: lxor
      // 110: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: ixor
      // 116: istore 20
      // 118: aload 12
      // 11a: ifnull 366
      // 11d: iload 19
      // 11f: sipush 18698
      // 122: ldc2_w 338545027829596002
      // 125: lload 4
      // 127: lxor
      // 128: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: goto 13b
      // 130: ldc2_w 6278858668225762596
      // 133: lload 4
      // 135: invokedynamic ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: athrow
      // 13b: ixor
      // 13c: istore 20
      // 13e: aload 12
      // 140: ifnull 366
      // 143: bipush 1
      // 144: goto 153
      // 147: ldc2_w 6278858668225762596
      // 14a: lload 4
      // 14c: invokedynamic ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: athrow
      // 152: bipush 0
      // 153: istore 14
      // 155: aload 0
      // 156: getfield a/Uz.c Ljava/util/List;
      // 159: invokeinterface java/util/List.clear ()V 1
      // 15e: bipush 0
      // 15f: istore 15
      // 161: iload 15
      // 163: aload 0
      // 164: getfield a/Uz.B Ljava/util/List;
      // 167: invokeinterface java/util/List.size ()I 1
      // 16c: if_icmpge 304
      // 16f: aload 0
      // 170: getfield a/Uz.B Ljava/util/List;
      // 173: iload 15
      // 175: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 17a: checkcast a/nH
      // 17d: astore 16
      // 17f: aload 12
      // 181: ifnonnull 314
      // 184: aload 16
      // 186: iload 13
      // 188: invokevirtual a/nH.U (Z)Z
      // 18b: aload 12
      // 18d: ifnonnull 1d2
      // 190: goto 19e
      // 193: ldc2_w 6278858668225762596
      // 196: lload 4
      // 198: invokedynamic ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: athrow
      // 19e: ifne 1c2
      // 1a1: goto 1af
      // 1a4: ldc2_w 6278858668225762596
      // 1a7: lload 4
      // 1a9: invokedynamic ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: athrow
      // 1af: aload 12
      // 1b1: ifnull 2fc
      // 1b4: goto 1c2
      // 1b7: ldc2_w 6278858668225762596
      // 1ba: lload 4
      // 1bc: invokedynamic ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: athrow
      // 1c2: iload 14
      // 1c4: goto 1d2
      // 1c7: ldc2_w 6278858668225762596
      // 1ca: lload 4
      // 1cc: invokedynamic ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: athrow
      // 1d2: aload 12
      // 1d4: ifnonnull 1fc
      // 1d7: ifne 1f7
      // 1da: goto 1e8
      // 1dd: ldc2_w 6278858668225762596
      // 1e0: lload 4
      // 1e2: invokedynamic ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e7: athrow
      // 1e8: aconst_null
      // 1e9: goto 251
      // 1ec: ldc2_w 6278858668225762596
      // 1ef: lload 4
      // 1f1: invokedynamic ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f6: athrow
      // 1f7: aload 16
      // 1f9: invokevirtual a/nH.z ()Z
      // 1fc: ifeq 22f
      // 1ff: aload 0
      // 200: getfield a/Uz.W La/Kv;
      // 203: aload 0
      // 204: getfield a/Uz.O La/AG;
      // 207: invokevirtual a/AG.C ()La/pD;
      // 20a: lload 8
      // 20c: bipush 2
      // 20d: anewarray 341
      // 210: dup_x2
      // 211: dup_x2
      // 212: pop
      // 213: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 216: bipush 1
      // 217: swap
      // 218: aastore
      // 219: dup_x1
      // 21a: swap
      // 21b: bipush 0
      // 21c: swap
      // 21d: aastore
      // 21e: invokevirtual a/Kv.B ([Ljava/lang/Object;)La/Kv;
      // 221: goto 251
      // 224: ldc2_w 6278858668225762596
      // 227: lload 4
      // 229: invokedynamic ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22e: athrow
      // 22f: aload 0
      // 230: getfield a/Uz.q La/Kv;
      // 233: aload 0
      // 234: getfield a/Uz.M La/AG;
      // 237: invokevirtual a/AG.C ()La/pD;
      // 23a: lload 8
      // 23c: bipush 2
      // 23d: anewarray 341
      // 240: dup_x2
      // 241: dup_x2
      // 242: pop
      // 243: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 246: bipush 1
      // 247: swap
      // 248: aastore
      // 249: dup_x1
      // 24a: swap
      // 24b: bipush 0
      // 24c: swap
      // 24d: aastore
      // 24e: invokevirtual a/Kv.B ([Ljava/lang/Object;)La/Kv;
      // 251: astore 17
      // 253: aload 16
      // 255: invokevirtual a/nH.uk ()La/v4;
      // 258: astore 18
      // 25a: aload 0
      // 25b: getfield a/Uz.c Ljava/util/List;
      // 25e: aload 0
      // 25f: getfield a/Uz.r Ljava/util/Map;
      // 262: aload 18
      // 264: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/Uz.lambda$update$0 (La/v4;)La/ft;, (La/v4;)La/ft; ]
      // 269: invokeinterface java/util/Map.computeIfAbsent (Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object; 3
      // 26e: checkcast a/ft
      // 271: aload 18
      // 273: aload 16
      // 275: invokevirtual a/nH.BA ()[I
      // 278: aload 17
      // 27a: aload 12
      // 27c: ifnonnull 2a1
      // 27f: ifnonnull 29f
      // 282: goto 290
      // 285: ldc2_w 6278858668225762596
      // 288: lload 4
      // 28a: invokedynamic ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28f: athrow
      // 290: aconst_null
      // 291: goto 2a4
      // 294: ldc2_w 6278858668225762596
      // 297: lload 4
      // 299: invokedynamic ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29e: athrow
      // 29f: aload 17
      // 2a1: getfield a/Kv.k La/CJl;
      // 2a4: aload 17
      // 2a6: aload 12
      // 2a8: ifnonnull 2cd
      // 2ab: ifnonnull 2cb
      // 2ae: goto 2bc
      // 2b1: ldc2_w 6278858668225762596
      // 2b4: lload 4
      // 2b6: invokedynamic ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bb: athrow
      // 2bc: aconst_null
      // 2bd: goto 2d0
      // 2c0: ldc2_w 6278858668225762596
      // 2c3: lload 4
      // 2c5: invokedynamic ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ca: athrow
      // 2cb: aload 17
      // 2cd: getfield a/Kv.O La/CJl;
      // 2d0: lload 10
      // 2d2: bipush 5
      // 2d3: anewarray 341
      // 2d6: dup_x2
      // 2d7: dup_x2
      // 2d8: pop
      // 2d9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2dc: bipush 4
      // 2dd: swap
      // 2de: aastore
      // 2df: dup_x1
      // 2e0: swap
      // 2e1: bipush 3
      // 2e2: swap
      // 2e3: aastore
      // 2e4: dup_x1
      // 2e5: swap
      // 2e6: bipush 2
      // 2e7: swap
      // 2e8: aastore
      // 2e9: dup_x1
      // 2ea: swap
      // 2eb: bipush 1
      // 2ec: swap
      // 2ed: aastore
      // 2ee: dup_x1
      // 2ef: swap
      // 2f0: bipush 0
      // 2f1: swap
      // 2f2: aastore
      // 2f3: invokevirtual a/ft.I ([Ljava/lang/Object;)La/nY;
      // 2f6: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 2fb: pop
      // 2fc: iinc 15 1
      // 2ff: aload 12
      // 301: ifnull 161
      // 304: aload 1
      // 305: getfield a/cs.f La/LM;
      // 308: aload 0
      // 309: getfield a/Uz.c Ljava/util/List;
      // 30c: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/nY.D5 ()La/v4;, (La/nY;)Ljava/lang/Object; ]
      // 311: invokevirtual a/LM.c (Ljava/util/List;Ljava/util/function/Function;)V
      // 314: aload 1
      // 315: aload 0
      // 316: getfield a/Uz.c Ljava/util/List;
      // 319: invokeinterface java/util/List.isEmpty ()Z 1
      // 31e: aload 12
      // 320: ifnonnull 335
      // 323: ifne 338
      // 326: goto 334
      // 329: ldc2_w 6278858668225762596
      // 32c: lload 4
      // 32e: invokedynamic ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 333: athrow
      // 334: bipush 1
      // 335: goto 339
      // 338: bipush 0
      // 339: iload 3
      // 33a: invokevirtual a/cs.f (ZZ)V
      // 33d: ldc2_w 6278923939846253362
      // 340: lload 4
      // 342: invokedynamic ç (JJ)Z bsm=a/Uz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 347: ifeq 365
      // 34a: ldc_w "buVK5"
      // 34d: ldc2_w 6278545304850347384
      // 350: lload 4
      // 352: invokedynamic ç (Ljava/lang/Object;JJ)V bsm=a/Uz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 357: goto 365
      // 35a: ldc2_w 6278858668225762596
      // 35d: lload 4
      // 35f: invokedynamic ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 364: athrow
      // 365: return
      // 366: iload 20
      // 368: iload 19
      // 36a: ixor
      // 36b: sipush 32480
      // 36e: ldc2_w 4728114713572821150
      // 371: lload 4
      // 373: lxor
      // 374: invokedynamic k (IJ)I bsm=a/Uz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 379: ixor
      // 37a: tableswitch 30 0 3 -656 -567 -552 -552
      // 398: aconst_null
      // 399: athrow
      // try (26 -> 36): 37 a/Pl
      // try (70 -> 73): 74 a/Pl
      // try (86 -> 95): 96 a/Pl
      // try (101 -> 107): 108 a/Pl
      // try (122 -> 130): 131 a/Pl
      // try (137 -> 141): 141 a/Pl
      // try (163 -> 170): 171 a/Pl
      // try (165 -> 176): 177 a/Pl
      // try (175 -> 183): 184 a/Pl
      // try (181 -> 189): 190 a/Pl
      // try (194 -> 197): 198 a/Pl
      // try (196 -> 204): 204 a/Pl
      // try (210 -> 233): 233 a/Pl
      // try (262 -> 277): 278 a/Pl
      // try (276 -> 284): 284 a/Pl
      // try (290 -> 294): 295 a/Pl
      // try (293 -> 301): 301 a/Pl
      // try (349 -> 356): 357 a/Pl
      // try (364 -> 374): 375 a/Pl
   }

   private void b(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = d ^ var2;
      long var4 = v4.w();

      try {
         if (this.k == var4) {
            return;
         }
      } catch (Pl var7) {
         throw c<"ç">(var7, -4579927251951811978L, var2);
      }

      wi var6 = Gp.A.M(14.0F);
      this.B = nH.P(_P.w().L().values()).stream().sorted(Comparator.comparingDouble(var1x -> var6.G(var1x.uk().G().Y()) + var6.w(var1x.BA()) + 62.0F)).toList();
      this.r.clear();
      this.k = var4;
   }

   public static void f(String var0) {
      I = var0;
   }

   public static String E() {
      return I;
   }

   static {
      long var19 = d ^ 18782601193973L;
      d();
      if (c<"ç">(-8760790141744555845L, var19) != null) {
         c<"ç">("mBsjAc", -8761601702171581391L, var19);
      }

      Cipher var16;
      Cipher var10000 = var16 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var19 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var17 = 1; var17 < 8; var17++) {
         var10003[var17] = (byte)(var19 << var17 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var18 = var16.doFinal("á¹Þ%òÒ,Gª:ÈÑ\u0084ãÒí".getBytes("ISO-8859-1"));
      String var29 = a(var18).intern();
      int var10001 = -1;
      e = var29;
      j = new HashMap(13);
      Cipher var5;
      var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var19 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)(var19 << var6 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var11 = new long[38];
      int var8 = 0;
      String var9 = "¯.\u0006|ã¥\u00917Ñ\u0007sîA2%Ê\u0097\u00ad@ö;\u001e,TBzì]ª\u0080\u001afÝ\u000f\u0094×è¢\u0087ÌN~Ë\u009f\"9ýèr\u001e(j^Å\u0081Ê}\u0097\u00adÞÓû\u001cnÄÞª\n\u001d×\u009c¸u\bgCa»q\u001f;³2vXÿVç\u0017Ê$ç®úO\u0082\u0091V¤[N@\u0097úe1_\u008c½¸\u009d\u001fÑÈ/ÛSc\u0016ìrh*>\u0085N\u00adNNÂ.ÇVk<Ù\u009c\u009d#ÃÁ\u0087y\u008dø¯9¿Ç\u008a\u0089vÐÀ7\u0089ó\u0083lp©6\u001e\u009có\u0018á\u0011w\u0099O~\u0019v\u000f@\u001b¨¾§ÙÆ\u001f5«ú\u009eJ\u009a&{Æ*ä%¨ò¬rE&QÂS\u0015\u0013Çm\u009bº\u008c\u0088C9\u00adØ^æÈ?êÄ+A/\"s\fìõ\u0001§¼Ù2\u0018\u009c\u009aÆþ\u0097¬t±.dÈOÇÕ\u0091\u0082§Ü\u0095V\u0095\u0096\u0004\u0096·£#*\u0097\u0003O\u009dÐ2\u008d9à¨D\u0013)6`G¼\u0099\u0094¾<Þ\u008bY";
      int var10 = "¯.\u0006|ã¥\u00917Ñ\u0007sîA2%Ê\u0097\u00ad@ö;\u001e,TBzì]ª\u0080\u001afÝ\u000f\u0094×è¢\u0087ÌN~Ë\u009f\"9ýèr\u001e(j^Å\u0081Ê}\u0097\u00adÞÓû\u001cnÄÞª\n\u001d×\u009c¸u\bgCa»q\u001f;³2vXÿVç\u0017Ê$ç®úO\u0082\u0091V¤[N@\u0097úe1_\u008c½¸\u009d\u001fÑÈ/ÛSc\u0016ìrh*>\u0085N\u00adNNÂ.ÇVk<Ù\u009c\u009d#ÃÁ\u0087y\u008dø¯9¿Ç\u008a\u0089vÐÀ7\u0089ó\u0083lp©6\u001e\u009có\u0018á\u0011w\u0099O~\u0019v\u000f@\u001b¨¾§ÙÆ\u001f5«ú\u009eJ\u009a&{Æ*ä%¨ò¬rE&QÂS\u0015\u0013Çm\u009bº\u008c\u0088C9\u00adØ^æÈ?êÄ+A/\"s\fìõ\u0001§¼Ù2\u0018\u009c\u009aÆþ\u0097¬t±.dÈOÇÕ\u0091\u0082§Ü\u0095V\u0095\u0096\u0004\u0096·£#*\u0097\u0003O\u009dÐ2\u008d9à¨D\u0013)6`G¼\u0099\u0094¾<Þ\u008bY"
         .length();
      byte var7 = 0;

      label43:
      while (true) {
         var10001 = var7;
         var7 += 8;
         byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
         long[] var23 = var11;
         var10001 = var8++;
         long var31 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var36 = -1;

         while (true) {
            long var13 = var31;
            byte[] var15 = var5.doFinal(
               new byte[]{
                  (byte)(var13 >>> 56),
                  (byte)(var13 >>> 48),
                  (byte)(var13 >>> 40),
                  (byte)(var13 >>> 32),
                  (byte)(var13 >>> 24),
                  (byte)(var13 >>> 16),
                  (byte)(var13 >>> 8),
                  (byte)var13
               }
            );
            long var39 = (var15[0] & 255L) << 56
               | (var15[1] & 255L) << 48
               | (var15[2] & 255L) << 40
               | (var15[3] & 255L) << 32
               | (var15[4] & 255L) << 24
               | (var15[5] & 255L) << 16
               | (var15[6] & 255L) << 8
               | var15[7] & 255L;
            switch (var36) {
               case 0:
                  var23[var10001] = var39;
                  if (var7 >= var10) {
                     f = var11;
                     i = new ConcurrentHashMap();
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var19 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var19 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 3171075058028907771L;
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
                     long var34 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     byte var28 = -1;
                     p = var34;
                     return;
                  }
                  break;
               default:
                  var23[var10001] = var39;
                  if (var7 < var10) {
                     continue label43;
                  }

                  var9 = "Ûl\u0097¢\u0006«{\u0097ü\u0017\u0098^µÕ8,";
                  var10 = "Ûl\u0097¢\u0006«{\u0097ü\u0017\u0098^µÕ8,".length();
                  var7 = 0;
            }

            byte var27 = var7;
            var7 += 8;
            var12 = var9.substring(var27, var7).getBytes("ISO-8859-1");
            var23 = var11;
            var10001 = var8++;
            var31 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            var36 = 0;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 24902;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = i.get(var14);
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
      long var5 = f[var3];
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
      Object[] var9 = (Object[])j.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            j.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/Uz", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = i.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/Uz" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (t[var4] != null) {
         return var4;
      }

      Object var5 = s[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 16;
         case 1 -> 7;
         case 2 -> 17;
         case 3 -> 25;
         case 4 -> 56;
         case 5 -> 58;
         case 6 -> 12;
         case 7 -> 4;
         case 8 -> 43;
         case 9 -> 45;
         case 10 -> 52;
         case 11 -> 24;
         case 12 -> 30;
         case 13 -> 22;
         case 14 -> 57;
         case 15 -> 13;
         case 16 -> 32;
         case 17 -> 53;
         case 18 -> 31;
         case 19 -> 44;
         case 20 -> 61;
         case 21 -> 47;
         case 22 -> 59;
         case 23 -> 10;
         case 24 -> 41;
         case 25 -> 48;
         case 26 -> 29;
         case 27 -> 50;
         case 28 -> 55;
         case 29 -> 46;
         case 30 -> 11;
         case 31 -> 1;
         case 32 -> 2;
         case 33 -> 0;
         case 34 -> 54;
         case 35 -> 51;
         case 36 -> 18;
         case 37 -> 62;
         case 38 -> 35;
         case 39 -> 60;
         case 40 -> 38;
         case 41 -> 15;
         case 42 -> 19;
         case 43 -> 33;
         case 44 -> 63;
         case 45 -> 34;
         case 46 -> 20;
         case 47 -> 6;
         case 48 -> 39;
         case 49 -> 23;
         case 50 -> 49;
         case 51 -> 14;
         case 52 -> 40;
         case 53 -> 26;
         case 54 -> 36;
         case 55 -> 27;
         case 56 -> 8;
         case 57 -> 37;
         case 58 -> 3;
         case 59 -> 5;
         case 60 -> 42;
         case 61 -> 21;
         case 62 -> 28;
         default -> 9;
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

      t[var4] = new String(var13);
      return var4;
   }

   private static void d() {
      s[0] = "&H\u001b)";
      s[1] = "\t\u0017K.)Q\u0002\u0018ZaTI\u0011\u001fS(";
      s[2] = "\u0010G<\u0007";
      s[3] = "\u0014*`2";
      s[4] = boolean.class;
      t[4] = "java/lang/Boolean";
      s[5] = void.class;
      t[5] = "java/lang/Void";
      s[6] = "h\"A\u001dAnc-PR `h&T\b";
      s[7] = "v\u0000q\u001bN_'\u0005(eF<c\u0010)\u000fN\u0000.Vpe\u0014\u0000!\u0001/\u0015Y\u0003~\u000f\u0010";
      s[8] = "_pb\fjr\u000eu;rA\u0011J`:\u0018j-\u0007&cr";
      s[9] = "ogA\u00149:n}\u0006\u0011FLU&\u0000Avbi,YF'\u0005";
      s[10] = "]bn\u001bZD\\x)\u001e%\u0003g#/N\u0015\u001c[)vID{[$*O\u001a\u000b\u0016'uA%";
      s[11] = "^\u0012,E\u0006\u0003\u000f\u0017u;\t`\rD4P\u0004\u0006U\u0000(X`Z\r\u0007&_\u0006\u0002I\u001b.;";
      s[12] = "\r*\u0004\n\u001c2\f0C\u000fcm7kE_Sj\u000ba\u001cX\u0002\r";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = s[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(t[var4], false, Uz.class.getClassLoader());
            s[var4] = var5;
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
      Object var5 = s[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = t[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            s[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  s[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(440514816213140L, 0L);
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
      Object var5 = s[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = t[var4];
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
            s[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(440514816213140L, 0L);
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
                  s[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(440514816213140L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'A' && var8 != 252 && var8 != 'k' && var8 != 207) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)s[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 235) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 231) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)s[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'A') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 252) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'k') {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Uz" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
