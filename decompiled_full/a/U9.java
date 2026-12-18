package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collection;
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

public class U9 extends UI<cj> {
   private static final float i = 14.0F;
   private static final Comparator<M6> v;
   private final bZ H;
   private final ri Z;
   private final ri k;
   private final bZ c;
   private final ri C;
   private final ri d;
   private final ri J;
   private final AQ L;
   private final AQ u;
   private final AG N;
   private final bN A;
   private final ZE z;
   private final CEA D;
   private final Map<pV, M6> w;
   private final List<M6> G;
   private final List<C0d> f;
   private int P;
   private @Nullable wi Q;
   private @Nullable CJl S;
   private @Nullable CJl b;
   private @Nullable pD M;
   private long r;
   private @Nullable oN q;
   private static final long e = odd.PE(MethodHandles.lookup().lookupClass());
   private static final String j;
   private static final long[] p;
   private static final ConcurrentMap s;
   private static final Map t;
   private static final Object[] B = new Object[12];
   private static final String[] E = new String[12];

   public U9() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/U9.e J
      // 003: ldc2_w 64607893416231
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: sipush 7285
      // 00c: ldc2_w 2908211936747807348
      // 00f: lload 1
      // 010: lxor
      // 011: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 016: getstatic a/De.b La/De;
      // 019: getstatic a/U9.j Ljava/lang/String;
      // 01c: invokedynamic t ()La/ym; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (La/Uj;I)Ljava/lang/Object;, a/cj.<init> (La/Uj;I)V, (La/Uj;I)La/cj; ]
      // 021: invokespecial a/UI.<init> (ILa/De;Ljava/lang/String;La/ym;)V
      // 024: aload 0
      // 025: new a/bZ
      // 028: dup
      // 029: aload 0
      // 02a: bipush 5
      // 02b: newarray 10
      // 02d: dup
      // 02e: bipush 0
      // 02f: sipush 27960
      // 032: ldc2_w 1105876741502178054
      // 035: lload 1
      // 036: lxor
      // 037: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: iastore
      // 03d: dup
      // 03e: bipush 1
      // 03f: sipush 29247
      // 042: ldc2_w 8000622144835849239
      // 045: lload 1
      // 046: lxor
      // 047: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: iastore
      // 04d: dup
      // 04e: bipush 2
      // 04f: sipush 27026
      // 052: ldc2_w 2232266325151422359
      // 055: lload 1
      // 056: lxor
      // 057: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: iastore
      // 05d: dup
      // 05e: bipush 3
      // 05f: sipush 25691
      // 062: ldc2_w 4836088957376240252
      // 065: lload 1
      // 066: lxor
      // 067: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: iastore
      // 06d: dup
      // 06e: bipush 4
      // 06f: sipush 19415
      // 072: ldc2_w 861721168035231189
      // 075: lload 1
      // 076: lxor
      // 077: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: iastore
      // 07d: invokestatic a/N9.N ([I)La/N9;
      // 080: invokespecial a/bZ.<init> (La/xr;La/N9;)V
      // 083: putfield a/U9.H La/bZ;
      // 086: aload 0
      // 087: new a/ri
      // 08a: dup
      // 08b: aload 0
      // 08c: getfield a/U9.H La/bZ;
      // 08f: sipush 985
      // 092: ldc2_w 7584177397992848880
      // 095: lload 1
      // 096: lxor
      // 097: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: newarray 10
      // 09e: dup
      // 09f: bipush 0
      // 0a0: sipush 26146
      // 0a3: ldc2_w 1730410884753037319
      // 0a6: lload 1
      // 0a7: lxor
      // 0a8: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: iastore
      // 0ae: dup
      // 0af: bipush 1
      // 0b0: sipush 12889
      // 0b3: ldc2_w 1706847387721059451
      // 0b6: lload 1
      // 0b7: lxor
      // 0b8: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: iastore
      // 0be: dup
      // 0bf: bipush 2
      // 0c0: sipush 20302
      // 0c3: ldc2_w 2533254665068032381
      // 0c6: lload 1
      // 0c7: lxor
      // 0c8: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: iastore
      // 0ce: dup
      // 0cf: bipush 3
      // 0d0: sipush 19415
      // 0d3: ldc2_w 861721168035231189
      // 0d6: lload 1
      // 0d7: lxor
      // 0d8: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: iastore
      // 0de: dup
      // 0df: bipush 4
      // 0e0: sipush 13208
      // 0e3: ldc2_w 7607689003588144564
      // 0e6: lload 1
      // 0e7: lxor
      // 0e8: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: iastore
      // 0ee: dup
      // 0ef: bipush 5
      // 0f0: sipush 1619
      // 0f3: ldc2_w 8818805709955725415
      // 0f6: lload 1
      // 0f7: lxor
      // 0f8: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: iastore
      // 0fe: invokestatic a/N9.N ([I)La/N9;
      // 101: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 104: invokevirtual a/ri.a ()La/ri;
      // 107: putfield a/U9.Z La/ri;
      // 10a: aload 0
      // 10b: new a/ri
      // 10e: dup
      // 10f: aload 0
      // 110: getfield a/U9.H La/bZ;
      // 113: sipush 2635
      // 116: ldc2_w 8664571049891165298
      // 119: lload 1
      // 11a: lxor
      // 11b: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: newarray 10
      // 122: dup
      // 123: bipush 0
      // 124: sipush 23850
      // 127: ldc2_w 8724636300534817563
      // 12a: lload 1
      // 12b: lxor
      // 12c: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: iastore
      // 132: dup
      // 133: bipush 1
      // 134: sipush 25691
      // 137: ldc2_w 4836088957376240252
      // 13a: lload 1
      // 13b: lxor
      // 13c: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: iastore
      // 142: dup
      // 143: bipush 2
      // 144: sipush 21156
      // 147: ldc2_w 4607341126903737499
      // 14a: lload 1
      // 14b: lxor
      // 14c: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: iastore
      // 152: dup
      // 153: bipush 3
      // 154: sipush 14549
      // 157: ldc2_w 7123369887297717971
      // 15a: lload 1
      // 15b: lxor
      // 15c: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: iastore
      // 162: dup
      // 163: bipush 4
      // 164: sipush 14549
      // 167: ldc2_w 7123369887297717971
      // 16a: lload 1
      // 16b: lxor
      // 16c: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: iastore
      // 172: dup
      // 173: bipush 5
      // 174: sipush 24609
      // 177: ldc2_w 8171101957005975041
      // 17a: lload 1
      // 17b: lxor
      // 17c: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: iastore
      // 182: dup
      // 183: sipush 985
      // 186: ldc2_w 7584177397992848880
      // 189: lload 1
      // 18a: lxor
      // 18b: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: sipush 20617
      // 193: ldc2_w 9048460867933023917
      // 196: lload 1
      // 197: lxor
      // 198: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: iastore
      // 19e: invokestatic a/N9.N ([I)La/N9;
      // 1a1: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 1a4: putfield a/U9.k La/ri;
      // 1a7: ldc2_w -1450794063141588923
      // 1aa: lload 1
      // 1ab: invokedynamic E (JJ)Ljava/lang/String; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: aload 0
      // 1b1: new a/bZ
      // 1b4: dup
      // 1b5: aload 0
      // 1b6: bipush 4
      // 1b7: newarray 10
      // 1b9: dup
      // 1ba: bipush 0
      // 1bb: sipush 29010
      // 1be: ldc2_w 4026208726717730675
      // 1c1: lload 1
      // 1c2: lxor
      // 1c3: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: iastore
      // 1c9: dup
      // 1ca: bipush 1
      // 1cb: sipush 12889
      // 1ce: ldc2_w 1706847387721059451
      // 1d1: lload 1
      // 1d2: lxor
      // 1d3: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d8: iastore
      // 1d9: dup
      // 1da: bipush 2
      // 1db: sipush 1619
      // 1de: ldc2_w 8818805709955725415
      // 1e1: lload 1
      // 1e2: lxor
      // 1e3: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: iastore
      // 1e9: dup
      // 1ea: bipush 3
      // 1eb: sipush 29247
      // 1ee: ldc2_w 8000622144835849239
      // 1f1: lload 1
      // 1f2: lxor
      // 1f3: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: iastore
      // 1f9: invokestatic a/N9.N ([I)La/N9;
      // 1fc: invokespecial a/bZ.<init> (La/xr;La/N9;)V
      // 1ff: putfield a/U9.c La/bZ;
      // 202: aload 0
      // 203: new a/ri
      // 206: dup
      // 207: aload 0
      // 208: getfield a/U9.c La/bZ;
      // 20b: sipush 2635
      // 20e: ldc2_w 8664571049891165298
      // 211: lload 1
      // 212: lxor
      // 213: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218: newarray 10
      // 21a: dup
      // 21b: bipush 0
      // 21c: bipush 18
      // 21e: ldc2_w 2965349841554144814
      // 221: lload 1
      // 222: lxor
      // 223: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 228: iastore
      // 229: dup
      // 22a: bipush 1
      // 22b: sipush 19415
      // 22e: ldc2_w 861721168035231189
      // 231: lload 1
      // 232: lxor
      // 233: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 238: iastore
      // 239: dup
      // 23a: bipush 2
      // 23b: sipush 9653
      // 23e: ldc2_w 4398306933152865159
      // 241: lload 1
      // 242: lxor
      // 243: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 248: iastore
      // 249: dup
      // 24a: bipush 3
      // 24b: sipush 25918
      // 24e: ldc2_w 8319689093002599197
      // 251: lload 1
      // 252: lxor
      // 253: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 258: iastore
      // 259: dup
      // 25a: bipush 4
      // 25b: sipush 25691
      // 25e: ldc2_w 4836088957376240252
      // 261: lload 1
      // 262: lxor
      // 263: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 268: iastore
      // 269: dup
      // 26a: bipush 5
      // 26b: sipush 21156
      // 26e: ldc2_w 4607341126903737499
      // 271: lload 1
      // 272: lxor
      // 273: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 278: iastore
      // 279: dup
      // 27a: sipush 985
      // 27d: ldc2_w 7584177397992848880
      // 280: lload 1
      // 281: lxor
      // 282: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 287: sipush 13208
      // 28a: ldc2_w 7607689003588144564
      // 28d: lload 1
      // 28e: lxor
      // 28f: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 294: iastore
      // 295: invokestatic a/N9.N ([I)La/N9;
      // 298: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 29b: putfield a/U9.C La/ri;
      // 29e: aload 0
      // 29f: new a/ri
      // 2a2: dup
      // 2a3: aload 0
      // 2a4: getfield a/U9.c La/bZ;
      // 2a7: sipush 985
      // 2aa: ldc2_w 7584177397992848880
      // 2ad: lload 1
      // 2ae: lxor
      // 2af: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b4: newarray 10
      // 2b6: dup
      // 2b7: bipush 0
      // 2b8: sipush 26146
      // 2bb: ldc2_w 1730410884753037319
      // 2be: lload 1
      // 2bf: lxor
      // 2c0: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c5: iastore
      // 2c6: dup
      // 2c7: bipush 1
      // 2c8: sipush 19415
      // 2cb: ldc2_w 861721168035231189
      // 2ce: lload 1
      // 2cf: lxor
      // 2d0: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d5: iastore
      // 2d6: dup
      // 2d7: bipush 2
      // 2d8: sipush 20302
      // 2db: ldc2_w 2533254665068032381
      // 2de: lload 1
      // 2df: lxor
      // 2e0: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e5: iastore
      // 2e6: dup
      // 2e7: bipush 3
      // 2e8: sipush 24609
      // 2eb: ldc2_w 8171101957005975041
      // 2ee: lload 1
      // 2ef: lxor
      // 2f0: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f5: iastore
      // 2f6: dup
      // 2f7: bipush 4
      // 2f8: sipush 25918
      // 2fb: ldc2_w 8319689093002599197
      // 2fe: lload 1
      // 2ff: lxor
      // 300: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 305: iastore
      // 306: dup
      // 307: bipush 5
      // 308: sipush 8153
      // 30b: ldc2_w 4659126859953070574
      // 30e: lload 1
      // 30f: lxor
      // 310: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 315: iastore
      // 316: invokestatic a/N9.N ([I)La/N9;
      // 319: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 31c: putfield a/U9.d La/ri;
      // 31f: astore 3
      // 320: aload 0
      // 321: new a/ri
      // 324: dup
      // 325: aload 0
      // 326: getfield a/U9.c La/bZ;
      // 329: bipush 4
      // 32a: newarray 10
      // 32c: dup
      // 32d: bipush 0
      // 32e: sipush 3400
      // 331: ldc2_w 4646684293190939512
      // 334: lload 1
      // 335: lxor
      // 336: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33b: iastore
      // 33c: dup
      // 33d: bipush 1
      // 33e: sipush 12889
      // 341: ldc2_w 1706847387721059451
      // 344: lload 1
      // 345: lxor
      // 346: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34b: iastore
      // 34c: dup
      // 34d: bipush 2
      // 34e: sipush 25691
      // 351: ldc2_w 4836088957376240252
      // 354: lload 1
      // 355: lxor
      // 356: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35b: iastore
      // 35c: dup
      // 35d: bipush 3
      // 35e: sipush 20302
      // 361: ldc2_w 2533254665068032381
      // 364: lload 1
      // 365: lxor
      // 366: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36b: iastore
      // 36c: invokestatic a/N9.N ([I)La/N9;
      // 36f: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 372: putfield a/U9.J La/ri;
      // 375: aload 0
      // 376: new a/AQ
      // 379: dup
      // 37a: aload 0
      // 37b: sipush 1429
      // 37e: ldc2_w 2054843469798669246
      // 381: lload 1
      // 382: lxor
      // 383: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 388: newarray 10
      // 38a: dup
      // 38b: bipush 0
      // 38c: sipush 27960
      // 38f: ldc2_w 1105876741502178054
      // 392: lload 1
      // 393: lxor
      // 394: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 399: iastore
      // 39a: dup
      // 39b: bipush 1
      // 39c: sipush 323
      // 39f: ldc2_w 3207639169328545653
      // 3a2: lload 1
      // 3a3: lxor
      // 3a4: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a9: iastore
      // 3aa: dup
      // 3ab: bipush 2
      // 3ac: sipush 12889
      // 3af: ldc2_w 1706847387721059451
      // 3b2: lload 1
      // 3b3: lxor
      // 3b4: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b9: iastore
      // 3ba: dup
      // 3bb: bipush 3
      // 3bc: sipush 15314
      // 3bf: ldc2_w 8970518815280383466
      // 3c2: lload 1
      // 3c3: lxor
      // 3c4: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c9: iastore
      // 3ca: dup
      // 3cb: bipush 4
      // 3cc: sipush 29394
      // 3cf: ldc2_w 1875137311253073105
      // 3d2: lload 1
      // 3d3: lxor
      // 3d4: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d9: iastore
      // 3da: dup
      // 3db: bipush 5
      // 3dc: sipush 7641
      // 3df: ldc2_w 5855544281251374067
      // 3e2: lload 1
      // 3e3: lxor
      // 3e4: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e9: iastore
      // 3ea: dup
      // 3eb: sipush 985
      // 3ee: ldc2_w 7584177397992848880
      // 3f1: lload 1
      // 3f2: lxor
      // 3f3: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f8: sipush 19415
      // 3fb: ldc2_w 861721168035231189
      // 3fe: lload 1
      // 3ff: lxor
      // 400: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 405: iastore
      // 406: dup
      // 407: sipush 2635
      // 40a: ldc2_w 8664571049891165298
      // 40d: lload 1
      // 40e: lxor
      // 40f: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 414: sipush 27026
      // 417: ldc2_w 2232266325151422359
      // 41a: lload 1
      // 41b: lxor
      // 41c: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 421: iastore
      // 422: dup
      // 423: sipush 21144
      // 426: ldc2_w 1632602010750725285
      // 429: lload 1
      // 42a: lxor
      // 42b: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 430: sipush 16050
      // 433: ldc2_w 9091155725799932061
      // 436: lload 1
      // 437: lxor
      // 438: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43d: iastore
      // 43e: dup
      // 43f: sipush 6673
      // 442: ldc2_w 3879895011481281553
      // 445: lload 1
      // 446: lxor
      // 447: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44c: sipush 24609
      // 44f: ldc2_w 8171101957005975041
      // 452: lload 1
      // 453: lxor
      // 454: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 459: iastore
      // 45a: dup
      // 45b: sipush 15003
      // 45e: ldc2_w 2071854387853051054
      // 461: lload 1
      // 462: lxor
      // 463: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 468: sipush 1619
      // 46b: ldc2_w 8818805709955725415
      // 46e: lload 1
      // 46f: lxor
      // 470: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 475: iastore
      // 476: dup
      // 477: sipush 19807
      // 47a: ldc2_w 7700568204550583154
      // 47d: lload 1
      // 47e: lxor
      // 47f: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 484: sipush 20302
      // 487: ldc2_w 2533254665068032381
      // 48a: lload 1
      // 48b: lxor
      // 48c: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 491: iastore
      // 492: invokestatic a/N9.N ([I)La/N9;
      // 495: invokespecial a/AQ.<init> (La/xr;La/N9;)V
      // 498: bipush 0
      // 499: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 49c: invokevirtual a/AQ.A (Ljava/lang/Object;)La/A7;
      // 49f: checkcast a/AQ
      // 4a2: putfield a/U9.L La/AQ;
      // 4a5: aload 0
      // 4a6: new a/AQ
      // 4a9: dup
      // 4aa: aload 0
      // 4ab: sipush 15003
      // 4ae: ldc2_w 2071854387853051054
      // 4b1: lload 1
      // 4b2: lxor
      // 4b3: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b8: newarray 10
      // 4ba: dup
      // 4bb: bipush 0
      // 4bc: sipush 19559
      // 4bf: ldc2_w 1153865904667898464
      // 4c2: lload 1
      // 4c3: lxor
      // 4c4: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c9: iastore
      // 4ca: dup
      // 4cb: bipush 1
      // 4cc: sipush 24609
      // 4cf: ldc2_w 8171101957005975041
      // 4d2: lload 1
      // 4d3: lxor
      // 4d4: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d9: iastore
      // 4da: dup
      // 4db: bipush 2
      // 4dc: sipush 20302
      // 4df: ldc2_w 2533254665068032381
      // 4e2: lload 1
      // 4e3: lxor
      // 4e4: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e9: iastore
      // 4ea: dup
      // 4eb: bipush 3
      // 4ec: sipush 19415
      // 4ef: ldc2_w 861721168035231189
      // 4f2: lload 1
      // 4f3: lxor
      // 4f4: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f9: iastore
      // 4fa: dup
      // 4fb: bipush 4
      // 4fc: sipush 29394
      // 4ff: ldc2_w 1875137311253073105
      // 502: lload 1
      // 503: lxor
      // 504: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 509: iastore
      // 50a: dup
      // 50b: bipush 5
      // 50c: sipush 302
      // 50f: ldc2_w 8584118319929687850
      // 512: lload 1
      // 513: lxor
      // 514: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 519: iastore
      // 51a: dup
      // 51b: sipush 985
      // 51e: ldc2_w 7584177397992848880
      // 521: lload 1
      // 522: lxor
      // 523: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 528: sipush 20617
      // 52b: ldc2_w 9048460867933023917
      // 52e: lload 1
      // 52f: lxor
      // 530: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 535: iastore
      // 536: dup
      // 537: sipush 2635
      // 53a: ldc2_w 8664571049891165298
      // 53d: lload 1
      // 53e: lxor
      // 53f: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 544: sipush 12889
      // 547: ldc2_w 1706847387721059451
      // 54a: lload 1
      // 54b: lxor
      // 54c: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 551: iastore
      // 552: dup
      // 553: sipush 21144
      // 556: ldc2_w 1632602010750725285
      // 559: lload 1
      // 55a: lxor
      // 55b: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 560: sipush 1619
      // 563: ldc2_w 8818805709955725415
      // 566: lload 1
      // 567: lxor
      // 568: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56d: iastore
      // 56e: dup
      // 56f: sipush 6673
      // 572: ldc2_w 3879895011481281553
      // 575: lload 1
      // 576: lxor
      // 577: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57c: sipush 14549
      // 57f: ldc2_w 7123369887297717971
      // 582: lload 1
      // 583: lxor
      // 584: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 589: iastore
      // 58a: invokestatic a/N9.N ([I)La/N9;
      // 58d: invokespecial a/AQ.<init> (La/xr;La/N9;)V
      // 590: bipush 1
      // 591: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 594: invokevirtual a/AQ.A (Ljava/lang/Object;)La/A7;
      // 597: checkcast a/AQ
      // 59a: putfield a/U9.u La/AQ;
      // 59d: aload 0
      // 59e: new a/AG
      // 5a1: dup
      // 5a2: aload 0
      // 5a3: bipush 5
      // 5a4: newarray 10
      // 5a6: dup
      // 5a7: bipush 0
      // 5a8: sipush 23850
      // 5ab: ldc2_w 8724636300534817563
      // 5ae: lload 1
      // 5af: lxor
      // 5b0: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b5: iastore
      // 5b6: dup
      // 5b7: bipush 1
      // 5b8: sipush 12889
      // 5bb: ldc2_w 1706847387721059451
      // 5be: lload 1
      // 5bf: lxor
      // 5c0: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c5: iastore
      // 5c6: dup
      // 5c7: bipush 2
      // 5c8: sipush 25691
      // 5cb: ldc2_w 4836088957376240252
      // 5ce: lload 1
      // 5cf: lxor
      // 5d0: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d5: iastore
      // 5d6: dup
      // 5d7: bipush 3
      // 5d8: sipush 12889
      // 5db: ldc2_w 1706847387721059451
      // 5de: lload 1
      // 5df: lxor
      // 5e0: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e5: iastore
      // 5e6: dup
      // 5e7: bipush 4
      // 5e8: sipush 13208
      // 5eb: ldc2_w 7607689003588144564
      // 5ee: lload 1
      // 5ef: lxor
      // 5f0: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f5: iastore
      // 5f6: invokestatic a/N9.N ([I)La/N9;
      // 5f9: invokespecial a/AG.<init> (La/xr;La/N9;)V
      // 5fc: invokestatic a/_P.y ()La/Wf;
      // 5ff: invokevirtual a/Wf.e ()La/pd;
      // 602: invokevirtual a/pd.z ()La/pD;
      // 605: invokevirtual a/AG.Y (La/pD;)La/AG;
      // 608: putfield a/U9.N La/AG;
      // 60b: aload 0
      // 60c: new a/bN
      // 60f: dup
      // 610: aload 0
      // 611: sipush 21492
      // 614: ldc2_w 3808334588595842510
      // 617: lload 1
      // 618: lxor
      // 619: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61e: newarray 10
      // 620: dup
      // 621: bipush 0
      // 622: sipush 4786
      // 625: ldc2_w 2339875095431081108
      // 628: lload 1
      // 629: lxor
      // 62a: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62f: iastore
      // 630: dup
      // 631: bipush 1
      // 632: sipush 13208
      // 635: ldc2_w 7607689003588144564
      // 638: lload 1
      // 639: lxor
      // 63a: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63f: iastore
      // 640: dup
      // 641: bipush 2
      // 642: sipush 21156
      // 645: ldc2_w 4607341126903737499
      // 648: lload 1
      // 649: lxor
      // 64a: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64f: iastore
      // 650: dup
      // 651: bipush 3
      // 652: sipush 20302
      // 655: ldc2_w 2533254665068032381
      // 658: lload 1
      // 659: lxor
      // 65a: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65f: iastore
      // 660: dup
      // 661: bipush 4
      // 662: sipush 24609
      // 665: ldc2_w 8171101957005975041
      // 668: lload 1
      // 669: lxor
      // 66a: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66f: iastore
      // 670: dup
      // 671: bipush 5
      // 672: sipush 19415
      // 675: ldc2_w 861721168035231189
      // 678: lload 1
      // 679: lxor
      // 67a: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67f: iastore
      // 680: dup
      // 681: sipush 985
      // 684: ldc2_w 7584177397992848880
      // 687: lload 1
      // 688: lxor
      // 689: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68e: sipush 1619
      // 691: ldc2_w 8818805709955725415
      // 694: lload 1
      // 695: lxor
      // 696: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69b: iastore
      // 69c: dup
      // 69d: sipush 2635
      // 6a0: ldc2_w 8664571049891165298
      // 6a3: lload 1
      // 6a4: lxor
      // 6a5: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6aa: sipush 29247
      // 6ad: ldc2_w 8000622144835849239
      // 6b0: lload 1
      // 6b1: lxor
      // 6b2: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b7: iastore
      // 6b8: dup
      // 6b9: sipush 21144
      // 6bc: ldc2_w 1632602010750725285
      // 6bf: lload 1
      // 6c0: lxor
      // 6c1: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c6: sipush 29394
      // 6c9: ldc2_w 1875137311253073105
      // 6cc: lload 1
      // 6cd: lxor
      // 6ce: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d3: iastore
      // 6d4: dup
      // 6d5: sipush 6673
      // 6d8: ldc2_w 3879895011481281553
      // 6db: lload 1
      // 6dc: lxor
      // 6dd: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e2: sipush 27960
      // 6e5: ldc2_w 1105876741502178054
      // 6e8: lload 1
      // 6e9: lxor
      // 6ea: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ef: iastore
      // 6f0: dup
      // 6f1: sipush 15003
      // 6f4: ldc2_w 2071854387853051054
      // 6f7: lload 1
      // 6f8: lxor
      // 6f9: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6fe: sipush 17561
      // 701: ldc2_w 7184352263632992930
      // 704: lload 1
      // 705: lxor
      // 706: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70b: iastore
      // 70c: dup
      // 70d: sipush 19807
      // 710: ldc2_w 7700568204550583154
      // 713: lload 1
      // 714: lxor
      // 715: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71a: sipush 19415
      // 71d: ldc2_w 861721168035231189
      // 720: lload 1
      // 721: lxor
      // 722: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 727: iastore
      // 728: dup
      // 729: sipush 1429
      // 72c: ldc2_w 2054843469798669246
      // 72f: lload 1
      // 730: lxor
      // 731: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 736: sipush 19415
      // 739: ldc2_w 861721168035231189
      // 73c: lload 1
      // 73d: lxor
      // 73e: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 743: iastore
      // 744: dup
      // 745: sipush 19060
      // 748: ldc2_w 6161111887958815834
      // 74b: lload 1
      // 74c: lxor
      // 74d: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 752: sipush 20302
      // 755: ldc2_w 2533254665068032381
      // 758: lload 1
      // 759: lxor
      // 75a: invokedynamic a (IJ)I bsm=a/U9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75f: iastore
      // 760: invokestatic a/N9.N ([I)La/N9;
      // 763: invokespecial a/bN.<init> (La/xr;La/N9;)V
      // 766: ldc2_w 0.01
      // 769: invokevirtual a/bN.N (D)La/bN;
      // 76c: ldc2_w 0.4
      // 76f: invokevirtual a/bN.j (D)La/bN;
      // 772: ldc2_w 5.0
      // 775: invokevirtual a/bN.B (D)La/bN;
      // 778: ldc2_w 3.0
      // 77b: invokevirtual a/bN.F (D)La/bN;
      // 77e: putfield a/U9.A La/bN;
      // 781: aload 0
      // 782: new a/ZE
      // 785: dup
      // 786: invokespecial a/ZE.<init> ()V
      // 789: putfield a/U9.z La/ZE;
      // 78c: aload 0
      // 78d: new a/CEA
      // 790: dup
      // 791: aload 0
      // 792: getfield a/U9.z La/ZE;
      // 795: invokespecial a/CEA.<init> (La/ZE;)V
      // 798: putfield a/U9.D La/CEA;
      // 79b: aload 0
      // 79c: new java/util/IdentityHashMap
      // 79f: dup
      // 7a0: invokespecial java/util/IdentityHashMap.<init> ()V
      // 7a3: putfield a/U9.w Ljava/util/Map;
      // 7a6: aload 0
      // 7a7: new java/util/ArrayList
      // 7aa: dup
      // 7ab: invokespecial java/util/ArrayList.<init> ()V
      // 7ae: putfield a/U9.G Ljava/util/List;
      // 7b1: aload 0
      // 7b2: new java/util/ArrayList
      // 7b5: dup
      // 7b6: invokespecial java/util/ArrayList.<init> ()V
      // 7b9: putfield a/U9.f Ljava/util/List;
      // 7bc: aload 0
      // 7bd: getfield a/U9.c La/bZ;
      // 7c0: aload 0
      // 7c1: getfield a/U9.Z La/ri;
      // 7c4: dup
      // 7c5: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 7c8: pop
      // 7c9: invokedynamic get (La/ri;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/ri.P ()Z, ()Ljava/lang/Boolean; ]
      // 7ce: invokevirtual a/bZ.P (Ljava/util/function/Supplier;)La/AY;
      // 7d1: pop
      // 7d2: aload 0
      // 7d3: getfield a/U9.L La/AQ;
      // 7d6: aload 0
      // 7d7: getfield a/U9.Z La/ri;
      // 7da: dup
      // 7db: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 7de: pop
      // 7df: invokedynamic get (La/ri;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/ri.P ()Z, ()Ljava/lang/Boolean; ]
      // 7e4: invokevirtual a/AQ.P (Ljava/util/function/Supplier;)La/AY;
      // 7e7: pop
      // 7e8: aload 0
      // 7e9: getfield a/U9.u La/AQ;
      // 7ec: aload 0
      // 7ed: getfield a/U9.Z La/ri;
      // 7f0: dup
      // 7f1: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 7f4: pop
      // 7f5: invokedynamic get (La/ri;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/ri.P ()Z, ()Ljava/lang/Boolean; ]
      // 7fa: invokevirtual a/AQ.P (Ljava/util/function/Supplier;)La/AY;
      // 7fd: pop
      // 7fe: aload 0
      // 7ff: getfield a/U9.A La/bN;
      // 802: aload 0
      // 803: getfield a/U9.N La/AG;
      // 806: dup
      // 807: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 80a: pop
      // 80b: invokedynamic get (La/AG;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/AG.P ()Z, ()Ljava/lang/Boolean; ]
      // 810: invokevirtual a/bN.P (Ljava/util/function/Supplier;)La/AY;
      // 813: pop
      // 814: aload 3
      // 815: ifnull 849
      // 818: ldc2_w -1450995576758016639
      // 81b: lload 1
      // 81c: invokedynamic E (JJ)Z bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 821: ifeq 83f
      // 824: goto 831
      // 827: ldc2_w -1450886541944321323
      // 82a: lload 1
      // 82b: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 830: athrow
      // 831: bipush 0
      // 832: goto 840
      // 835: ldc2_w -1450886541944321323
      // 838: lload 1
      // 839: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83e: athrow
      // 83f: bipush 1
      // 840: ldc2_w -1450782826245128296
      // 843: lload 1
      // 844: invokedynamic E (ZJJ)V bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 849: return
      // try (381 -> 964): 965 a/Pl
      // try (960 -> 971): 971 a/Pl
   }

   @Override
   protected void J(oN var1) {
      this.q = var1;
   }

   protected void i(cj param1, @Nullable z1 param2, boolean param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/U9.e J
      // 03: ldc2_w 118775107817905
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w -7832911246844868397
      // 0c: lload 4
      // 0e: invokedynamic E (JJ)Ljava/lang/String; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: aload 0
      // 14: getfield a/U9.q La/oN;
      // 17: astore 7
      // 19: astore 6
      // 1b: aload 7
      // 1d: ifnull 48
      // 20: aload 0
      // 21: aload 6
      // 23: ifnonnull 55
      // 26: goto 34
      // 29: ldc2_w -7833100450255146429
      // 2c: lload 4
      // 2e: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: athrow
      // 34: invokevirtual a/U9.p ()Z
      // 37: ifne 54
      // 3a: goto 48
      // 3d: ldc2_w -7833100450255146429
      // 40: lload 4
      // 42: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: return
      // 49: ldc2_w -7833100450255146429
      // 4c: lload 4
      // 4e: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: aload 0
      // 55: aload 1
      // 56: invokestatic a/_P.w ()La/gt;
      // 59: invokevirtual a/gt.L ()Ljava/util/Map;
      // 5c: invokeinterface java/util/Map.values ()Ljava/util/Collection; 1
      // 61: aload 0
      // 62: aload 7
      // 64: invokevirtual a/oN.J ()La/qk;
      // 67: invokevirtual a/U9.c (La/qk;)Z
      // 6a: iload 3
      // 6b: invokevirtual a/U9.O (La/cj;Ljava/util/Collection;ZZ)V
      // 6e: return
      // try (11 -> 16): 17 a/Pl
      // try (13 -> 23): 24 a/Pl
      // try (21 -> 29): 29 a/Pl
   }

   public void O(cj param1, Collection<? extends pV> param2, boolean param3, boolean param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/U9.e J
      // 003: ldc2_w 11930466044336
      // 006: lxor
      // 007: lstore 5
      // 009: lload 5
      // 00b: dup2
      // 00c: ldc2_w 117459364596299
      // 00f: lxor
      // 010: lstore 7
      // 012: dup2
      // 013: ldc2_w 122927328413483
      // 016: lxor
      // 017: lstore 9
      // 019: pop2
      // 01a: ldc2_w 5425305274381144274
      // 01d: lload 5
      // 01f: invokedynamic E (JJ)Ljava/lang/String; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: aload 0
      // 025: getfield a/U9.N La/AG;
      // 028: invokevirtual a/AG.C ()La/pD;
      // 02b: astore 12
      // 02d: astore 11
      // 02f: aload 1
      // 030: aload 11
      // 032: ifnonnull 14b
      // 035: getfield a/cj.S La/L2;
      // 038: aload 0
      // 039: getfield a/U9.D La/CEA;
      // 03c: invokevirtual a/L2.y (Ljava/lang/Object;)V
      // 03f: aload 0
      // 040: getfield a/U9.k La/ri;
      // 043: invokevirtual a/ri.P ()Z
      // 046: ifeq 14a
      // 049: goto 057
      // 04c: ldc2_w 5425248189336398402
      // 04f: lload 5
      // 051: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: athrow
      // 057: aload 0
      // 058: getfield a/U9.D La/CEA;
      // 05b: aload 2
      // 05c: getstatic a/Gp.m La/FZ;
      // 05f: ldc_w 18.0
      // 062: invokevirtual a/FZ.M (F)La/wi;
      // 065: bipush 2
      // 066: anewarray 449
      // 069: dup_x1
      // 06a: swap
      // 06b: bipush 1
      // 06c: swap
      // 06d: aastore
      // 06e: dup_x1
      // 06f: swap
      // 070: bipush 0
      // 071: swap
      // 072: aastore
      // 073: invokevirtual a/CEA.p ([Ljava/lang/Object;)V
      // 076: aload 0
      // 077: getfield a/U9.D La/CEA;
      // 07a: aload 12
      // 07c: aload 0
      // 07d: getfield a/U9.A La/bN;
      // 080: invokevirtual a/bN.f ()Ljava/lang/Object;
      // 083: checkcast java/lang/Double
      // 086: invokevirtual java/lang/Double.doubleValue ()D
      // 089: iload 3
      // 08a: bipush 3
      // 08b: anewarray 449
      // 08e: dup_x1
      // 08f: swap
      // 090: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 093: bipush 2
      // 094: swap
      // 095: aastore
      // 096: dup_x2
      // 097: dup_x2
      // 098: pop
      // 099: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 09c: bipush 1
      // 09d: swap
      // 09e: aastore
      // 09f: dup_x1
      // 0a0: swap
      // 0a1: bipush 0
      // 0a2: swap
      // 0a3: aastore
      // 0a4: invokevirtual a/CEA.o ([Ljava/lang/Object;)V
      // 0a7: aload 1
      // 0a8: getfield a/cj.l La/HO;
      // 0ab: bipush 1
      // 0ac: invokevirtual a/HO.B (Z)V
      // 0af: aload 1
      // 0b0: aload 2
      // 0b1: lload 9
      // 0b3: bipush 2
      // 0b4: anewarray 449
      // 0b7: dup_x2
      // 0b8: dup_x2
      // 0b9: pop
      // 0ba: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0bd: bipush 1
      // 0be: swap
      // 0bf: aastore
      // 0c0: dup_x1
      // 0c1: swap
      // 0c2: bipush 0
      // 0c3: swap
      // 0c4: aastore
      // 0c5: invokestatic a/U9.l ([Ljava/lang/Object;)Z
      // 0c8: aload 11
      // 0ca: ifnonnull 142
      // 0cd: goto 0db
      // 0d0: ldc2_w 5425248189336398402
      // 0d3: lload 5
      // 0d5: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: athrow
      // 0db: ifne 141
      // 0de: goto 0ec
      // 0e1: ldc2_w 5425248189336398402
      // 0e4: lload 5
      // 0e6: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: athrow
      // 0ec: aload 0
      // 0ed: getfield a/U9.D La/CEA;
      // 0f0: bipush 0
      // 0f1: anewarray 449
      // 0f4: invokevirtual a/CEA.U ([Ljava/lang/Object;)Z
      // 0f7: aload 11
      // 0f9: ifnonnull 142
      // 0fc: goto 10a
      // 0ff: ldc2_w 5425248189336398402
      // 102: lload 5
      // 104: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: athrow
      // 10a: ifeq 141
      // 10d: goto 11b
      // 110: ldc2_w 5425248189336398402
      // 113: lload 5
      // 115: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: athrow
      // 11b: iload 4
      // 11d: aload 11
      // 11f: ifnonnull 142
      // 122: goto 130
      // 125: ldc2_w 5425248189336398402
      // 128: lload 5
      // 12a: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: athrow
      // 130: ifeq 145
      // 133: goto 141
      // 136: ldc2_w 5425248189336398402
      // 139: lload 5
      // 13b: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: athrow
      // 141: bipush 1
      // 142: goto 146
      // 145: bipush 0
      // 146: invokevirtual a/cj.J (Z)V
      // 149: return
      // 14a: aload 1
      // 14b: aload 11
      // 14d: ifnonnull 1f7
      // 150: getfield a/cj.l La/HO;
      // 153: invokevirtual a/HO.H ()Z
      // 156: ifeq 1db
      // 159: goto 167
      // 15c: ldc2_w 5425248189336398402
      // 15f: lload 5
      // 161: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: athrow
      // 167: aload 1
      // 168: getfield a/cj.l La/HO;
      // 16b: bipush 0
      // 16c: invokevirtual a/HO.B (Z)V
      // 16f: aload 1
      // 170: aload 2
      // 171: lload 9
      // 173: bipush 2
      // 174: anewarray 449
      // 177: dup_x2
      // 178: dup_x2
      // 179: pop
      // 17a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 17d: bipush 1
      // 17e: swap
      // 17f: aastore
      // 180: dup_x1
      // 181: swap
      // 182: bipush 0
      // 183: swap
      // 184: aastore
      // 185: invokestatic a/U9.l ([Ljava/lang/Object;)Z
      // 188: aload 11
      // 18a: ifnonnull 1d3
      // 18d: goto 19b
      // 190: ldc2_w 5425248189336398402
      // 193: lload 5
      // 195: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: athrow
      // 19b: ifne 1d2
      // 19e: goto 1ac
      // 1a1: ldc2_w 5425248189336398402
      // 1a4: lload 5
      // 1a6: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: athrow
      // 1ac: iload 4
      // 1ae: aload 11
      // 1b0: ifnonnull 1d3
      // 1b3: goto 1c1
      // 1b6: ldc2_w 5425248189336398402
      // 1b9: lload 5
      // 1bb: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: athrow
      // 1c1: ifeq 1d6
      // 1c4: goto 1d2
      // 1c7: ldc2_w 5425248189336398402
      // 1ca: lload 5
      // 1cc: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: athrow
      // 1d2: bipush 1
      // 1d3: goto 1d7
      // 1d6: bipush 0
      // 1d7: invokevirtual a/cj.J (Z)V
      // 1da: return
      // 1db: aload 1
      // 1dc: getfield a/cj.N La/HO;
      // 1df: iload 3
      // 1e0: aload 11
      // 1e2: ifnonnull 219
      // 1e5: invokevirtual a/HO.B (Z)V
      // 1e8: aload 1
      // 1e9: goto 1f7
      // 1ec: ldc2_w 5425248189336398402
      // 1ef: lload 5
      // 1f1: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f6: athrow
      // 1f7: getfield a/cj.V La/HO;
      // 1fa: aload 0
      // 1fb: getfield a/U9.u La/AQ;
      // 1fe: invokevirtual a/AQ.f ()Ljava/lang/Object;
      // 201: checkcast java/lang/Boolean
      // 204: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 207: ifne 21c
      // 20a: bipush 1
      // 20b: goto 219
      // 20e: ldc2_w 5425248189336398402
      // 211: lload 5
      // 213: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218: athrow
      // 219: goto 21d
      // 21c: bipush 0
      // 21d: invokevirtual a/HO.B (Z)V
      // 220: aload 1
      // 221: getfield a/cj.X La/Lu;
      // 224: aload 0
      // 225: getfield a/U9.c La/bZ;
      // 228: invokevirtual a/bZ.X ()I
      // 22b: invokevirtual a/Lu.r (I)V
      // 22e: aload 1
      // 22f: getfield a/cj.K La/LM;
      // 232: aload 0
      // 233: aload 2
      // 234: lload 7
      // 236: aload 12
      // 238: bipush 3
      // 239: anewarray 449
      // 23c: dup_x1
      // 23d: swap
      // 23e: bipush 2
      // 23f: swap
      // 240: aastore
      // 241: dup_x2
      // 242: dup_x2
      // 243: pop
      // 244: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 247: bipush 1
      // 248: swap
      // 249: aastore
      // 24a: dup_x1
      // 24b: swap
      // 24c: bipush 0
      // 24d: swap
      // 24e: aastore
      // 24f: invokevirtual a/U9.Q ([Ljava/lang/Object;)Ljava/util/List;
      // 252: invokedynamic applyAsInt ()Ljava/util/function/ToIntFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)I, a/C0d.FH ()I, (La/C0d;)I ]
      // 257: invokevirtual a/LM.N (Ljava/util/List;Ljava/util/function/ToIntFunction;)V
      // 25a: aload 1
      // 25b: aload 0
      // 25c: getfield a/U9.f Ljava/util/List;
      // 25f: invokeinterface java/util/List.isEmpty ()Z 1
      // 264: aload 11
      // 266: ifnonnull 2a1
      // 269: ifeq 2a0
      // 26c: goto 27a
      // 26f: ldc2_w 5425248189336398402
      // 272: lload 5
      // 274: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 279: athrow
      // 27a: iload 4
      // 27c: aload 11
      // 27e: ifnonnull 2a1
      // 281: goto 28f
      // 284: ldc2_w 5425248189336398402
      // 287: lload 5
      // 289: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28e: athrow
      // 28f: ifeq 2a4
      // 292: goto 2a0
      // 295: ldc2_w 5425248189336398402
      // 298: lload 5
      // 29a: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29f: athrow
      // 2a0: bipush 1
      // 2a1: goto 2a5
      // 2a4: bipush 0
      // 2a5: invokevirtual a/cj.J (Z)V
      // 2a8: return
      // try (22 -> 33): 34 a/Pl
      // try (25 -> 111): 112 a/Pl
      // try (38 -> 117): 118 a/Pl
      // try (116 -> 129): 130 a/Pl
      // try (122 -> 135): 136 a/Pl
      // try (134 -> 143): 144 a/Pl
      // try (140 -> 149): 150 a/Pl
      // try (160 -> 165): 166 a/Pl
      // try (162 -> 194): 195 a/Pl
      // try (170 -> 200): 201 a/Pl
      // try (199 -> 208): 209 a/Pl
      // try (205 -> 214): 215 a/Pl
      // try (224 -> 231): 232 a/Pl
      // try (236 -> 244): 245 a/Pl
      // try (251 -> 293): 294 a/Pl
      // try (292 -> 301): 302 a/Pl
      // try (298 -> 307): 308 a/Pl
   }

   private List Q(Object[] param1) {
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
      // 004: checkcast a/pD
      // 007: astore 2
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 3
      // 012: pop
      // 013: getstatic a/U9.e J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: lload 3
      // 01a: dup2
      // 01b: ldc2_w 117585635914062
      // 01e: lxor
      // 01f: dup2
      // 020: bipush 32
      // 022: lushr
      // 023: l2i
      // 024: istore 6
      // 026: dup2
      // 027: bipush 32
      // 029: lshl
      // 02a: bipush 48
      // 02c: lushr
      // 02d: l2i
      // 02e: istore 7
      // 030: dup2
      // 031: bipush 48
      // 033: lshl
      // 034: bipush 48
      // 036: lushr
      // 037: l2i
      // 038: istore 8
      // 03a: pop2
      // 03b: dup2
      // 03c: ldc2_w 33275637914200
      // 03f: lxor
      // 040: lstore 9
      // 042: pop2
      // 043: ldc2_w 286410255312214113
      // 046: lload 3
      // 047: invokedynamic E (JJ)Ljava/lang/String; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: aload 0
      // 04d: iload 6
      // 04f: iload 7
      // 051: iload 8
      // 053: bipush 3
      // 054: anewarray 449
      // 057: dup_x1
      // 058: swap
      // 059: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 05c: bipush 2
      // 05d: swap
      // 05e: aastore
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
      // 06f: invokevirtual a/U9.z ([Ljava/lang/Object;)La/wi;
      // 072: astore 12
      // 074: astore 11
      // 076: aload 0
      // 077: getfield a/U9.L La/AQ;
      // 07a: invokevirtual a/AQ.f ()Ljava/lang/Object;
      // 07d: checkcast java/lang/Boolean
      // 080: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 083: istore 13
      // 085: aload 0
      // 086: getfield a/U9.u La/AQ;
      // 089: invokevirtual a/AQ.f ()Ljava/lang/Object;
      // 08c: checkcast java/lang/Boolean
      // 08f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 092: ifeq 0a4
      // 095: ldc 14.0
      // 097: goto 0a7
      // 09a: ldc2_w 286361760399188721
      // 09d: lload 3
      // 09e: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: athrow
      // 0a4: ldc_w 36.0
      // 0a7: fstore 14
      // 0a9: aload 0
      // 0aa: getfield a/U9.G Ljava/util/List;
      // 0ad: invokeinterface java/util/List.clear ()V 1
      // 0b2: aload 1
      // 0b3: bipush 0
      // 0b4: aaload
      // 0b5: checkcast java/util/Collection
      // 0b8: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 0bd: astore 15
      // 0bf: aload 15
      // 0c1: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0c6: ifeq 31a
      // 0c9: aload 15
      // 0cb: lload 3
      // 0cc: lconst_0
      // 0cd: lcmp
      // 0ce: ifle 0db
      // 0d1: aload 11
      // 0d3: ifnonnull 335
      // 0d6: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0db: checkcast a/pV
      // 0de: astore 16
      // 0e0: aload 16
      // 0e2: lload 3
      // 0e3: ldc2_w 4746929407640582255
      // 0e6: lcmp
      // 0e7: ifgt 113
      // 0ea: aload 11
      // 0ec: ifnonnull 113
      // 0ef: invokeinterface a/pV.r ()Z 1
      // 0f4: ifne 12d
      // 0f7: goto 104
      // 0fa: ldc2_w 286361760399188721
      // 0fd: lload 3
      // 0fe: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: athrow
      // 104: aload 16
      // 106: goto 113
      // 109: ldc2_w 286361760399188721
      // 10c: lload 3
      // 10d: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: athrow
      // 113: aload 11
      // 115: ifnonnull 13d
      // 118: invokeinterface a/pV.L ()Z 1
      // 11d: ifne 13b
      // 120: goto 12d
      // 123: ldc2_w 286361760399188721
      // 126: lload 3
      // 127: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: athrow
      // 12d: aconst_null
      // 12e: goto 142
      // 131: ldc2_w 286361760399188721
      // 134: lload 3
      // 135: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: athrow
      // 13b: aload 16
      // 13d: invokeinterface a/pV.U ()[I 1
      // 142: astore 17
      // 144: aload 17
      // 146: aload 11
      // 148: ifnonnull 184
      // 14b: ifnonnull 179
      // 14e: goto 15b
      // 151: ldc2_w 286361760399188721
      // 154: lload 3
      // 155: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: athrow
      // 15b: aload 0
      // 15c: getfield a/U9.w Ljava/util/Map;
      // 15f: aload 16
      // 161: invokeinterface java/util/Map.remove (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 166: pop
      // 167: aload 11
      // 169: ifnull 0bf
      // 16c: goto 179
      // 16f: ldc2_w 286361760399188721
      // 172: lload 3
      // 173: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: athrow
      // 179: aload 0
      // 17a: getfield a/U9.w Ljava/util/Map;
      // 17d: aload 16
      // 17f: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 184: checkcast a/M6
      // 187: astore 18
      // 189: aload 11
      // 18b: lload 3
      // 18c: lconst_1
      // 18d: lcmp
      // 18e: ifle 1c7
      // 191: ifnonnull 1ba
      // 194: aload 18
      // 196: ifnonnull 1c8
      // 199: goto 1a6
      // 19c: ldc2_w 286361760399188721
      // 19f: lload 3
      // 1a0: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: athrow
      // 1a6: new a/M6
      // 1a9: dup
      // 1aa: aload 0
      // 1ab: dup
      // 1ac: getfield a/U9.P I
      // 1af: bipush 1
      // 1b0: iadd
      // 1b1: dup_x1
      // 1b2: putfield a/U9.P I
      // 1b5: invokespecial a/M6.<init> (I)V
      // 1b8: astore 18
      // 1ba: aload 0
      // 1bb: getfield a/U9.w Ljava/util/Map;
      // 1be: aload 16
      // 1c0: aload 18
      // 1c2: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 1c7: pop
      // 1c8: iload 13
      // 1ca: ifeq 1e1
      // 1cd: aload 16
      // 1cf: invokeinterface a/pV.w ()La/vS; 1
      // 1d4: goto 1e2
      // 1d7: ldc2_w 286361760399188721
      // 1da: lload 3
      // 1db: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e0: athrow
      // 1e1: aconst_null
      // 1e2: astore 19
      // 1e4: aload 18
      // 1e6: aload 19
      // 1e8: aload 11
      // 1ea: ifnonnull 20f
      // 1ed: ifnonnull 20d
      // 1f0: goto 1fd
      // 1f3: ldc2_w 286361760399188721
      // 1f6: lload 3
      // 1f7: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fc: athrow
      // 1fd: ldc_w ""
      // 200: goto 215
      // 203: ldc2_w 286361760399188721
      // 206: lload 3
      // 207: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: athrow
      // 20d: aload 19
      // 20f: invokevirtual a/vS.G ()La/fS;
      // 212: invokevirtual a/fS.Y ()Ljava/lang/String;
      // 215: putfield a/M6.p Ljava/lang/String;
      // 218: aload 18
      // 21a: aload 19
      // 21c: lload 3
      // 21d: lconst_0
      // 21e: lcmp
      // 21f: ifle 239
      // 222: aload 11
      // 224: ifnonnull 239
      // 227: ifnull 250
      // 22a: goto 237
      // 22d: ldc2_w 286361760399188721
      // 230: lload 3
      // 231: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 236: athrow
      // 237: aload 19
      // 239: invokevirtual a/vS.E ()La/vL;
      // 23c: getstatic a/vL.n La/vL;
      // 23f: if_acmpne 250
      // 242: bipush 1
      // 243: goto 251
      // 246: ldc2_w 286361760399188721
      // 249: lload 3
      // 24a: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24f: athrow
      // 250: bipush 0
      // 251: putfield a/M6.O Z
      // 254: aload 18
      // 256: lload 3
      // 257: lconst_0
      // 258: lcmp
      // 259: iflt 299
      // 25c: aload 11
      // 25e: ifnonnull 299
      // 261: getfield a/M6.T [I
      // 264: aload 17
      // 266: invokestatic java/util/Arrays.equals ([I[I)Z
      // 269: ifne 297
      // 26c: goto 279
      // 26f: ldc2_w 286361760399188721
      // 272: lload 3
      // 273: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 278: athrow
      // 279: aload 18
      // 27b: aload 17
      // 27d: putfield a/M6.T [I
      // 280: aload 18
      // 282: aload 17
      // 284: invokestatic a/N9.N ([I)La/N9;
      // 287: putfield a/M6.Z Ljava/lang/CharSequence;
      // 28a: goto 297
      // 28d: ldc2_w 286361760399188721
      // 290: lload 3
      // 291: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 296: athrow
      // 297: aload 18
      // 299: fload 14
      // 29b: ldc2_w 7215732042582404057
      // 29e: lload 3
      // 29f: lcmp
      // 2a0: ifle 2d1
      // 2a3: aload 18
      // 2a5: getfield a/M6.k La/CJC;
      // 2a8: aload 17
      // 2aa: aload 12
      // 2ac: lload 9
      // 2ae: bipush 3
      // 2af: anewarray 449
      // 2b2: dup_x2
      // 2b3: dup_x2
      // 2b4: pop
      // 2b5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2b8: bipush 2
      // 2b9: swap
      // 2ba: aastore
      // 2bb: dup_x1
      // 2bc: swap
      // 2bd: bipush 1
      // 2be: swap
      // 2bf: aastore
      // 2c0: dup_x1
      // 2c1: swap
      // 2c2: bipush 0
      // 2c3: swap
      // 2c4: aastore
      // 2c5: invokevirtual a/CJC.i ([Ljava/lang/Object;)F
      // 2c8: aload 11
      // 2ca: ifnonnull 2fa
      // 2cd: fadd
      // 2ce: ldc 14.0
      // 2d0: fadd
      // 2d1: aload 18
      // 2d3: getfield a/M6.p Ljava/lang/String;
      // 2d6: invokevirtual java/lang/String.isEmpty ()Z
      // 2d9: ifeq 2f7
      // 2dc: goto 2e9
      // 2df: ldc2_w 286361760399188721
      // 2e2: lload 3
      // 2e3: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e8: athrow
      // 2e9: fconst_0
      // 2ea: goto 305
      // 2ed: ldc2_w 286361760399188721
      // 2f0: lload 3
      // 2f1: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f6: athrow
      // 2f7: ldc_w 44.0
      // 2fa: aload 12
      // 2fc: aload 18
      // 2fe: getfield a/M6.p Ljava/lang/String;
      // 301: invokevirtual a/wi.G (Ljava/lang/String;)F
      // 304: fadd
      // 305: fadd
      // 306: putfield a/M6.P F
      // 309: aload 11
      // 30b: aload 0
      // 30c: getfield a/U9.G Ljava/util/List;
      // 30f: aload 18
      // 311: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 316: pop
      // 317: ifnull 0bf
      // 31a: aload 0
      // 31b: getfield a/U9.G Ljava/util/List;
      // 31e: getstatic a/U9.v Ljava/util/Comparator;
      // 321: invokeinterface java/util/List.sort (Ljava/util/Comparator;)V 2
      // 326: ldc2_w -2642054402473815025
      // 329: lload 3
      // 32a: lcmp
      // 32b: ifge 0bf
      // 32e: aload 0
      // 32f: getfield a/U9.A La/bN;
      // 332: invokevirtual a/bN.f ()Ljava/lang/Object;
      // 335: checkcast java/lang/Double
      // 338: invokevirtual java/lang/Double.doubleValue ()D
      // 33b: bipush 1
      // 33c: anewarray 449
      // 33f: dup_x2
      // 340: dup_x2
      // 341: pop
      // 342: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 345: bipush 0
      // 346: swap
      // 347: aastore
      // 348: invokestatic a/Vc.T ([Ljava/lang/Object;)J
      // 34b: lstore 15
      // 34d: aload 0
      // 34e: getfield a/U9.S La/CJl;
      // 351: astore 17
      // 353: aload 0
      // 354: getfield a/U9.b La/CJl;
      // 357: astore 18
      // 359: aload 17
      // 35b: lconst_0
      // 35c: lload 3
      // 35d: lcmp
      // 35e: ifge 378
      // 361: aload 11
      // 363: ifnonnull 378
      // 366: ifnull 3a7
      // 369: goto 376
      // 36c: ldc2_w 286361760399188721
      // 36f: lload 3
      // 370: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 375: athrow
      // 376: aload 18
      // 378: ifnull 3a7
      // 37b: aload 2
      // 37c: aload 0
      // 37d: getfield a/U9.M La/pD;
      // 380: if_acmpne 3a7
      // 383: goto 390
      // 386: ldc2_w 286361760399188721
      // 389: lload 3
      // 38a: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38f: athrow
      // 390: lload 15
      // 392: aload 0
      // 393: getfield a/U9.r J
      // 396: lcmp
      // 397: ifeq 3e3
      // 39a: goto 3a7
      // 39d: ldc2_w 286361760399188721
      // 3a0: lload 3
      // 3a1: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a6: athrow
      // 3a7: new a/At
      // 3aa: dup
      // 3ab: aload 2
      // 3ac: lload 15
      // 3ae: invokespecial a/At.<init> (La/pD;J)V
      // 3b1: astore 19
      // 3b3: new a/CJl
      // 3b6: dup
      // 3b7: aload 19
      // 3b9: invokespecial a/CJl.<init> (La/dS;)V
      // 3bc: astore 17
      // 3be: new a/CJl
      // 3c1: dup
      // 3c2: aload 19
      // 3c4: invokevirtual a/At.R ()La/At;
      // 3c7: invokespecial a/CJl.<init> (La/dS;)V
      // 3ca: astore 18
      // 3cc: aload 0
      // 3cd: aload 17
      // 3cf: putfield a/U9.S La/CJl;
      // 3d2: aload 0
      // 3d3: aload 18
      // 3d5: putfield a/U9.b La/CJl;
      // 3d8: aload 0
      // 3d9: aload 2
      // 3da: putfield a/U9.M La/pD;
      // 3dd: aload 0
      // 3de: lload 15
      // 3e0: putfield a/U9.r J
      // 3e3: aload 0
      // 3e4: getfield a/U9.f Ljava/util/List;
      // 3e7: invokeinterface java/util/List.clear ()V 1
      // 3ec: aload 0
      // 3ed: getfield a/U9.G Ljava/util/List;
      // 3f0: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 3f5: astore 19
      // 3f7: aload 19
      // 3f9: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 3fe: ifeq 52c
      // 401: aload 19
      // 403: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 408: checkcast a/M6
      // 40b: astore 20
      // 40d: aload 11
      // 40f: aload 20
      // 411: getfield a/M6.z La/C0d;
      // 414: astore 21
      // 416: ifnonnull 514
      // 419: aload 21
      // 41b: lload 3
      // 41c: lconst_1
      // 41d: lcmp
      // 41e: iflt 505
      // 421: ifnull 4e6
      // 424: goto 431
      // 427: ldc2_w 286361760399188721
      // 42a: lload 3
      // 42b: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 430: athrow
      // 431: aload 21
      // 433: aload 11
      // 435: ifnonnull 512
      // 438: goto 445
      // 43b: ldc2_w 286361760399188721
      // 43e: lload 3
      // 43f: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 444: athrow
      // 445: invokevirtual a/C0d.Ai ()Ljava/lang/CharSequence;
      // 448: aload 20
      // 44a: getfield a/M6.Z Ljava/lang/CharSequence;
      // 44d: invokeinterface java/lang/CharSequence.equals (Ljava/lang/Object;)Z 2
      // 452: ifeq 4e6
      // 455: goto 462
      // 458: ldc2_w 286361760399188721
      // 45b: lload 3
      // 45c: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 461: athrow
      // 462: aload 21
      // 464: aload 11
      // 466: ifnonnull 512
      // 469: goto 476
      // 46c: ldc2_w 286361760399188721
      // 46f: lload 3
      // 470: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 475: athrow
      // 476: invokevirtual a/C0d.Pm ()Ljava/lang/String;
      // 479: aload 20
      // 47b: getfield a/M6.p Ljava/lang/String;
      // 47e: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 481: ifeq 4e6
      // 484: goto 491
      // 487: ldc2_w 286361760399188721
      // 48a: lload 3
      // 48b: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 490: athrow
      // 491: aload 21
      // 493: aload 11
      // 495: ifnonnull 512
      // 498: goto 4a5
      // 49b: ldc2_w 286361760399188721
      // 49e: lload 3
      // 49f: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a4: athrow
      // 4a5: invokevirtual a/C0d.Bq ()Z
      // 4a8: aload 20
      // 4aa: getfield a/M6.O Z
      // 4ad: if_icmpne 4e6
      // 4b0: goto 4bd
      // 4b3: ldc2_w 286361760399188721
      // 4b6: lload 3
      // 4b7: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4bc: athrow
      // 4bd: aload 21
      // 4bf: aload 11
      // 4c1: ifnonnull 512
      // 4c4: goto 4d1
      // 4c7: ldc2_w 286361760399188721
      // 4ca: lload 3
      // 4cb: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d0: athrow
      // 4d1: invokevirtual a/C0d.C3 ()La/CJl;
      // 4d4: aload 17
      // 4d6: if_acmpeq 51b
      // 4d9: goto 4e6
      // 4dc: ldc2_w 286361760399188721
      // 4df: lload 3
      // 4e0: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e5: athrow
      // 4e6: new a/C0d
      // 4e9: dup
      // 4ea: aload 20
      // 4ec: getfield a/M6.g I
      // 4ef: aload 20
      // 4f1: getfield a/M6.Z Ljava/lang/CharSequence;
      // 4f4: aload 20
      // 4f6: getfield a/M6.p Ljava/lang/String;
      // 4f9: aload 20
      // 4fb: getfield a/M6.O Z
      // 4fe: aload 17
      // 500: aload 18
      // 502: invokespecial a/C0d.<init> (ILjava/lang/CharSequence;Ljava/lang/String;ZLa/CJl;La/CJl;)V
      // 505: goto 512
      // 508: ldc2_w 286361760399188721
      // 50b: lload 3
      // 50c: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 511: athrow
      // 512: astore 21
      // 514: aload 20
      // 516: aload 21
      // 518: putfield a/M6.z La/C0d;
      // 51b: aload 0
      // 51c: getfield a/U9.f Ljava/util/List;
      // 51f: aload 21
      // 521: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 526: pop
      // 527: aload 11
      // 529: ifnull 3f7
      // 52c: aload 0
      // 52d: lload 3
      // 52e: lconst_1
      // 52f: lcmp
      // 530: iflt 408
      // 533: getfield a/U9.f Ljava/util/List;
      // 536: areturn
      // try (82 -> 90): 90 a/Pl
      // try (118 -> 127): 128 a/Pl
      // try (125 -> 133): 134 a/Pl
      // try (138 -> 142): 143 a/Pl
      // try (140 -> 149): 149 a/Pl
      // try (156 -> 160): 161 a/Pl
      // try (159 -> 172): 173 a/Pl
      // try (183 -> 191): 192 a/Pl
      // try (213 -> 218): 218 a/Pl
      // try (224 -> 229): 230 a/Pl
      // try (228 -> 236): 236 a/Pl
      // try (243 -> 253): 254 a/Pl
      // try (259 -> 264): 264 a/Pl
      // try (269 -> 281): 282 a/Pl
      // try (277 -> 293): 294 a/Pl
      // try (299 -> 338): 339 a/Pl
      // try (331 -> 345): 345 a/Pl
      // try (394 -> 402): 403 a/Pl
      // try (408 -> 413): 414 a/Pl
      // try (409 -> 423): 424 a/Pl
      // try (475 -> 482): 483 a/Pl
      // try (476 -> 490): 491 a/Pl
      // try (487 -> 500): 501 a/Pl
      // try (495 -> 508): 509 a/Pl
      // try (505 -> 518): 519 a/Pl
      // try (513 -> 526): 527 a/Pl
      // try (523 -> 535): 536 a/Pl
      // try (531 -> 543): 544 a/Pl
      // try (540 -> 551): 552 a/Pl
      // try (548 -> 569): 570 a/Pl
   }

   private wi z(Object[] param1) {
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
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 4
      // 0c: dup
      // 0d: bipush 2
      // 0e: aaload
      // 0f: checkcast java/lang/Integer
      // 12: invokevirtual java/lang/Integer.intValue ()I
      // 15: istore 3
      // 16: dup
      // 17: bipush 0
      // 18: aaload
      // 19: checkcast java/lang/Integer
      // 1c: invokevirtual java/lang/Integer.intValue ()I
      // 1f: istore 2
      // 20: pop
      // 21: iload 2
      // 22: i2l
      // 23: bipush 32
      // 25: lshl
      // 26: iload 4
      // 28: i2l
      // 29: bipush 48
      // 2b: lshl
      // 2c: bipush 32
      // 2e: lushr
      // 2f: lor
      // 30: iload 3
      // 31: i2l
      // 32: bipush 48
      // 34: lshl
      // 35: bipush 48
      // 37: lushr
      // 38: lor
      // 39: getstatic a/U9.e J
      // 3c: lxor
      // 3d: lstore 5
      // 3f: ldc2_w -5742214583000077353
      // 42: lload 5
      // 44: invokedynamic E (JJ)Ljava/lang/String; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: astore 7
      // 4b: aload 0
      // 4c: getfield a/U9.c La/bZ;
      // 4f: invokevirtual a/bZ.X ()I
      // 52: lookupswitch 49 2 1 26 2 43
      // 6c: getstatic a/Gp.E La/FZ;
      // 6f: goto 86
      // 72: ldc2_w -5742271638791597753
      // 75: lload 5
      // 77: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: athrow
      // 7d: getstatic a/Gp.R La/FZ;
      // 80: goto 86
      // 83: getstatic a/Gp.A La/FZ;
      // 86: astore 8
      // 88: aload 7
      // 8a: aload 0
      // 8b: getfield a/U9.Q La/wi;
      // 8e: astore 9
      // 90: ifnonnull df
      // 93: aload 9
      // 95: iload 4
      // 97: ifle dd
      // 9a: ifnull d6
      // 9d: goto ab
      // a0: ldc2_w -5742271638791597753
      // a3: lload 5
      // a5: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: athrow
      // ab: aload 9
      // ad: aload 7
      // af: ifnonnull e7
      // b2: goto c0
      // b5: ldc2_w -5742271638791597753
      // b8: lload 5
      // ba: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf: athrow
      // c0: invokevirtual a/wi.B ()La/FZ;
      // c3: aload 8
      // c5: if_acmpeq e5
      // c8: goto d6
      // cb: ldc2_w -5742271638791597753
      // ce: lload 5
      // d0: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d5: athrow
      // d6: aload 8
      // d8: ldc 14.0
      // da: invokevirtual a/FZ.M (F)La/wi;
      // dd: astore 9
      // df: aload 0
      // e0: aload 9
      // e2: putfield a/U9.Q La/wi;
      // e5: aload 9
      // e7: areturn
      // try (45 -> 51): 51 a/Pl
      // try (63 -> 68): 69 a/Pl
      // try (64 -> 76): 77 a/Pl
      // try (73 -> 84): 85 a/Pl
   }

   public boolean c(qk param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/U9.e J
      // 03: ldc2_w 63583130702730
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -3354973455881532696
      // 0b: lload 2
      // 0c: invokedynamic E (JJ)Ljava/lang/String; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: bipush 0
      // 12: istore 5
      // 14: astore 4
      // 16: iload 5
      // 18: aload 1
      // 19: invokevirtual a/qk.j ()I
      // 1c: if_icmpge 8a
      // 1f: aload 1
      // 20: iload 5
      // 22: aload 4
      // 24: ifnonnull 60
      // 27: invokevirtual a/qk.g (I)I
      // 2a: aload 4
      // 2c: ifnonnull 8b
      // 2f: goto 3c
      // 32: ldc2_w -3355065765901258632
      // 35: lload 2
      // 36: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: aload 0
      // 3d: invokevirtual a/U9.J ()I
      // 40: if_icmpne 82
      // 43: goto 50
      // 46: ldc2_w -3355065765901258632
      // 49: lload 2
      // 4a: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: aload 1
      // 51: iload 5
      // 53: goto 60
      // 56: ldc2_w -3355065765901258632
      // 59: lload 2
      // 5a: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: athrow
      // 60: invokevirtual a/qk.k (I)F
      // 63: ldc_w 0.5
      // 66: fcmpl
      // 67: aload 4
      // 69: ifnonnull 7d
      // 6c: ifle 80
      // 6f: goto 7c
      // 72: ldc2_w -3355065765901258632
      // 75: lload 2
      // 76: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: athrow
      // 7c: bipush 1
      // 7d: goto 81
      // 80: bipush 0
      // 81: ireturn
      // 82: iinc 5 1
      // 85: aload 4
      // 87: ifnull 16
      // 8a: bipush 0
      // 8b: ireturn
      // try (14 -> 21): 22 a/Pl
      // try (18 -> 29): 30 a/Pl
      // try (26 -> 36): 37 a/Pl
      // try (41 -> 47): 48 a/Pl
   }

   private static boolean l(Object[] param0) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/U9.e J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -8171344446317374207
      // 15: lload 2
      // 16: invokedynamic E (JJ)Ljava/lang/String; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 0
      // 1c: bipush 0
      // 1d: aaload
      // 1e: checkcast java/util/Collection
      // 21: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 26: astore 5
      // 28: astore 4
      // 2a: aload 5
      // 2c: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 31: ifeq b8
      // 34: aload 5
      // 36: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 3b: checkcast a/pV
      // 3e: astore 6
      // 40: aload 6
      // 42: lconst_1
      // 43: lload 2
      // 44: lcmp
      // 45: ifgt 76
      // 48: aload 4
      // 4a: ifnonnull 76
      // 4d: invokeinterface a/pV.L ()Z 1
      // 52: aload 4
      // 54: ifnonnull b9
      // 57: goto 64
      // 5a: ldc2_w -8171401531433357423
      // 5d: lload 2
      // 5e: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: ifeq b3
      // 67: goto 74
      // 6a: ldc2_w -8171401531433357423
      // 6d: lload 2
      // 6e: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: athrow
      // 74: aload 6
      // 76: aload 4
      // 78: ifnonnull 9f
      // 7b: invokeinterface a/pV.r ()Z 1
      // 80: ifne b3
      // 83: goto 90
      // 86: ldc2_w -8171401531433357423
      // 89: lload 2
      // 8a: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: athrow
      // 90: aload 6
      // 92: goto 9f
      // 95: ldc2_w -8171401531433357423
      // 98: lload 2
      // 99: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e: athrow
      // 9f: invokeinterface a/pV.U ()[I 1
      // a4: ifnull b3
      // a7: bipush 1
      // a8: ireturn
      // a9: ldc2_w -8171401531433357423
      // ac: lload 2
      // ad: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/U9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2: athrow
      // b3: aload 4
      // b5: ifnull 2a
      // b8: bipush 0
      // b9: ireturn
      // try (29 -> 39): 40 a/Pl
      // try (36 -> 45): 46 a/Pl
      // try (51 -> 55): 56 a/Pl
      // try (53 -> 61): 62 a/Pl
      // try (66 -> 70): 70 a/Pl
   }

   static {
      d();
      long var11 = e ^ 55708719705548L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal("WgB\u0001È5©.C\u0092\u0019þX×C3".getBytes("ISO-8859-1"));
      String var22 = a(var15).intern();
      int var10001 = -1;
      j = var22;
      t = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[40];
      int var3 = 0;
      String var4 = "%tj¼ûfì\u000b/·@¸²\u0081U\u0016?õû;î\u008eO\u00804[³7_Â\u0015Ä,w\u009a.^\\LÿÚ\u008ffF\u0014q\u0010Zs,\u009e¨\u0004\rá\u0093\u008b\u000eôHtäG\u0098\u0086÷k\u0094\u009cG\u0016\u007f\u001c\u0004\nSzýFæã<r4üÚ¸í(®µ\u009a\u0087ÂË5+\u0014\u0011\u001cå¿\u008a/Z¸ßÖ\u009c»W\u008f\u0016ú±Ó ²ûÝ9æ6\u007fAMD2Ü§\u001a¾\tÏÙÉìR,áZÙ:\u0011õ!¡~\u0085<û+ã¶=\u0082¯\u008b\u0007´l\u009c3¦2Ud\u008d?sM-\u0018åX²ó;\u0081\u0002vø_\u000bI\u0080¯\u0094hTÞ©t\rg·WÍ\u008eÉBM\u0081M¦F«k$/\fµ¨Î¶\u0003\u008e \u0007EÑ]+1·>þý2çÌnf\u0082\u0092³òlP\u0097\u000bÛ=\u0090>ª`¦lLNzKéõ¢NY\rlÔ7ïøÀr#\u0085ñ+¤( øú\u009dEF\u0081Ø·YÁbz)ÊÕÍß\"×Ù^vpZ\u0089ÌÖÙó\u0083ë";
      int var5 = "%tj¼ûfì\u000b/·@¸²\u0081U\u0016?õû;î\u008eO\u00804[³7_Â\u0015Ä,w\u009a.^\\LÿÚ\u008ffF\u0014q\u0010Zs,\u009e¨\u0004\rá\u0093\u008b\u000eôHtäG\u0098\u0086÷k\u0094\u009cG\u0016\u007f\u001c\u0004\nSzýFæã<r4üÚ¸í(®µ\u009a\u0087ÂË5+\u0014\u0011\u001cå¿\u008a/Z¸ßÖ\u009c»W\u008f\u0016ú±Ó ²ûÝ9æ6\u007fAMD2Ü§\u001a¾\tÏÙÉìR,áZÙ:\u0011õ!¡~\u0085<û+ã¶=\u0082¯\u008b\u0007´l\u009c3¦2Ud\u008d?sM-\u0018åX²ó;\u0081\u0002vø_\u000bI\u0080¯\u0094hTÞ©t\rg·WÍ\u008eÉBM\u0081M¦F«k$/\fµ¨Î¶\u0003\u008e \u0007EÑ]+1·>þý2çÌnf\u0082\u0092³òlP\u0097\u000bÛ=\u0090>ª`¦lLNzKéõ¢NY\rlÔ7ïøÀr#\u0085ñ+¤( øú\u009dEF\u0081Ø·YÁbz)ÊÕÍß\"×Ù^vpZ\u0089ÌÖÙó\u0083ë"
         .length();
      byte var2 = 0;

      label29:
      while (true) {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var18 = var6;
         var10001 = var3++;
         long var24 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var27 = -1;

         while (true) {
            long var8 = var24;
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
            long var29 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var27) {
               case 0:
                  var18[var10001] = var29;
                  if (var2 >= var5) {
                     p = var6;
                     s = new ConcurrentHashMap();
                     v = Comparator.comparingDouble(var0x -> -var0x.P);
                     return;
                  }
                  break;
               default:
                  var18[var10001] = var29;
                  if (var2 < var5) {
                     continue label29;
                  }

                  var4 = "+ÄsÚ\u0090©.\u008a×\u0098#\u009f\u0087à\u001e\u008c";
                  var5 = "+ÄsÚ\u0090©.\u008a×\u0098#\u009f\u0087à\u001e\u008c".length();
                  var2 = 0;
            }

            byte var21 = var2;
            var2 += 8;
            var7 = var4.substring(var21, var2).getBytes("ISO-8859-1");
            var18 = var6;
            var10001 = var3++;
            var24 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var27 = 0;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 5624;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = s.get(var14);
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
      long var5 = p[var3];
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
      Object[] var9 = (Object[])t.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            t.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/U9", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = s.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/U9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (E[var4] != null) {
         return var4;
      }

      Object var5 = B[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 41;
         case 1 -> 5;
         case 2 -> 16;
         case 3 -> 56;
         case 4 -> 47;
         case 5 -> 13;
         case 6 -> 36;
         case 7 -> 60;
         case 8 -> 26;
         case 9 -> 12;
         case 10 -> 63;
         case 11 -> 58;
         case 12 -> 49;
         case 13 -> 17;
         case 14 -> 33;
         case 15 -> 59;
         case 16 -> 37;
         case 17 -> 2;
         case 18 -> 46;
         case 19 -> 62;
         case 20 -> 10;
         case 21 -> 57;
         case 22 -> 31;
         case 23 -> 25;
         case 24 -> 34;
         case 25 -> 35;
         case 26 -> 27;
         case 27 -> 55;
         case 28 -> 30;
         case 29 -> 45;
         case 30 -> 24;
         case 31 -> 4;
         case 32 -> 53;
         case 33 -> 6;
         case 34 -> 29;
         case 35 -> 23;
         case 36 -> 1;
         case 37 -> 61;
         case 38 -> 0;
         case 39 -> 52;
         case 40 -> 51;
         case 41 -> 14;
         case 42 -> 22;
         case 43 -> 28;
         case 44 -> 50;
         case 45 -> 19;
         case 46 -> 48;
         case 47 -> 3;
         case 48 -> 21;
         case 49 -> 15;
         case 50 -> 44;
         case 51 -> 8;
         case 52 -> 18;
         case 53 -> 11;
         case 54 -> 43;
         case 55 -> 9;
         case 56 -> 42;
         case 57 -> 54;
         case 58 -> 39;
         case 59 -> 40;
         case 60 -> 32;
         case 61 -> 38;
         case 62 -> 20;
         default -> 7;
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

      E[var4] = new String(var13);
      return var4;
   }

   private static void d() {
      B[0] = "~U?i";
      B[1] = "$;{*";
      B[2] = "\u0015\u001fr|";
      B[3] = "s5I~tBx:X1\tZk=Qx";
      B[4] = "T<\u0017f";
      B[5] = boolean.class;
      E[5] = "java/lang/Boolean";
      B[6] = void.class;
      E[6] = "java/lang/Void";
      B[7] = "BWk:j\\IXzu\u000bRBS~/";
      B[8] = "2 >]h-of{&fGg\"7X`v>q9C\u000f~b.yI>'1 b&";
      B[9] = "\u0003\u000fM+hgSE\u0005{\u001a\u00159O]2bc_\u0013S9z\\";
      B[10] = "%\u0013uu\u000e uY=%|c\u001fSel\u0004$y\u000fkg\u001c\u001b#\u0006t|\u0016\"d\u0005nm|";
      B[11] = "Z\u0011\u0004`c@\u0012\u000f\u00026\u0018\u0016cJ\u0019<cDR\u0002L~i{";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = B[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(E[var4], false, U9.class.getClassLoader());
            B[var4] = var5;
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
      Object var5 = B[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = E[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            B[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  B[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(507441338443320L, 0L);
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
      Object var5 = B[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = E[var4];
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
            B[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(507441338443320L, 0L);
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
                  B[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(507441338443320L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 209 && var8 != 165 && var8 != 'g' && var8 != 163) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)B[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 225) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'E') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)B[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 209) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 165) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'g') {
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
         throw new RuntimeException("a/U9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
