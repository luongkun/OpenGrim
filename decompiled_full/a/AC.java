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
import java.util.function.BooleanSupplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import lombok.Generated;

public class AC extends AI {
   private final boolean x;
   private final boolean T;
   private final bZ R;
   private final ri i;
   private final ri v;
   private final bZ M;
   private final ri Q;
   private final ri o;
   private final bJ K;
   private final AQ P;
   private final bJ Z;
   private final aZ t;
   private int z;
   private boolean O;
   private BooleanSupplier k;
   private static AY[] I;
   private static final long d = odd.ZD(MethodHandles.lookup().lookupClass());
   private static final String e;
   private static final long[] n;
   private static final ConcurrentMap p;
   private static final Map q;
   private static final Object[] G = new Object[9];
   private static final String[] J = new String[9];

   public AC(xr var1, boolean var2, boolean var3) {
      long var4 = d ^ 36358329952397L;
      int[] var10002 = new int[b<"c">(9040, 8155569400830399901L ^ var4)];
      var10002[0] = b<"c">(7781, 8528665201584089241L ^ var4);
      var10002[1] = b<"c">(21567, 2867256173319185095L ^ var4);
      var10002[2] = b<"c">(22837, 1637564367376773064L ^ var4);
      var10002[3] = b<"c">(32750, 7245001271962618164L ^ var4);
      var10002[4] = b<"c">(5334, 6068672547107578387L ^ var4);
      var10002[5] = b<"c">(7781, 8528665201584089241L ^ var4);
      var10002[b<"c">(2595, 7782474950814743773L ^ var4)] = b<"c">(29826, 5717334114767815254L ^ var4);
      var10002[b<"c">(979, 7406309653267920143L ^ var4)] = b<"c">(7184, 4708914489986919122L ^ var4);
      var10002[b<"c">(29984, 2145677737572221944L ^ var4)] = b<"c">(32703, 4251766370617706822L ^ var4);
      this(var1, N9.N(var10002), var2, var3);
   }

   public AC(xr param1, N9 param2, boolean param3, boolean param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/AC.d J
      // 003: ldc2_w 10945785175414
      // 006: lxor
      // 007: lstore 5
      // 009: lload 5
      // 00b: dup2
      // 00c: ldc2_w 23806647305989
      // 00f: lxor
      // 010: lstore 7
      // 012: dup2
      // 013: ldc2_w 2616010536597
      // 016: lxor
      // 017: lstore 9
      // 019: dup2
      // 01a: ldc2_w 94966140296781
      // 01d: lxor
      // 01e: lstore 11
      // 020: pop2
      // 021: aload 0
      // 022: aload 1
      // 023: aload 2
      // 024: invokespecial a/AI.<init> (La/xr;La/N9;)V
      // 027: ldc2_w -4307544021608612752
      // 02a: lload 5
      // 02c: invokedynamic È (JJ)[La/AY; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: aload 0
      // 032: invokestatic a/aZ.T ()La/aZ;
      // 035: putfield a/AC.t La/aZ;
      // 038: astore 13
      // 03a: aload 0
      // 03b: aload 13
      // 03d: ifnonnull 54f
      // 040: sipush 3738
      // 043: ldc2_w 1622291851453124013
      // 046: lload 5
      // 048: lxor
      // 049: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: putfield a/AC.z I
      // 051: aload 0
      // 052: invokedynamic getAsBoolean ()Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, a/AC.lambda$new$0 ()Z, ()Z ]
      // 057: putfield a/AC.k Ljava/util/function/BooleanSupplier;
      // 05a: aload 0
      // 05b: iload 3
      // 05c: putfield a/AC.x Z
      // 05f: aload 0
      // 060: iload 4
      // 062: putfield a/AC.T Z
      // 065: aload 0
      // 066: new a/bZ
      // 069: dup
      // 06a: bipush 4
      // 06b: newarray 10
      // 06d: dup
      // 06e: bipush 0
      // 06f: sipush 28874
      // 072: ldc2_w 7640961744465048547
      // 075: lload 5
      // 077: lxor
      // 078: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: iastore
      // 07e: dup
      // 07f: bipush 1
      // 080: sipush 22837
      // 083: ldc2_w 1637591695352666675
      // 086: lload 5
      // 088: lxor
      // 089: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: iastore
      // 08f: dup
      // 090: bipush 2
      // 091: sipush 19012
      // 094: ldc2_w 7684273485041535359
      // 097: lload 5
      // 099: lxor
      // 09a: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: iastore
      // 0a0: dup
      // 0a1: bipush 3
      // 0a2: sipush 6418
      // 0a5: ldc2_w 3737870295696366136
      // 0a8: lload 5
      // 0aa: lxor
      // 0ab: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: iastore
      // 0b1: invokestatic a/N9.N ([I)La/N9;
      // 0b4: invokespecial a/bZ.<init> (La/N9;)V
      // 0b7: putfield a/AC.R La/bZ;
      // 0ba: aload 0
      // 0bb: new a/ri
      // 0be: dup
      // 0bf: aload 0
      // 0c0: getfield a/AC.R La/bZ;
      // 0c3: bipush 4
      // 0c4: newarray 10
      // 0c6: dup
      // 0c7: bipush 0
      // 0c8: sipush 28924
      // 0cb: ldc2_w 1019957684585903096
      // 0ce: lload 5
      // 0d0: lxor
      // 0d1: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: iastore
      // 0d7: dup
      // 0d8: bipush 1
      // 0d9: sipush 31377
      // 0dc: ldc2_w 8325929526450567615
      // 0df: lload 5
      // 0e1: lxor
      // 0e2: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: iastore
      // 0e8: dup
      // 0e9: bipush 2
      // 0ea: sipush 32750
      // 0ed: ldc2_w 7244957683644742863
      // 0f0: lload 5
      // 0f2: lxor
      // 0f3: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: iastore
      // 0f9: dup
      // 0fa: bipush 3
      // 0fb: sipush 22837
      // 0fe: ldc2_w 1637591695352666675
      // 101: lload 5
      // 103: lxor
      // 104: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: iastore
      // 10a: invokestatic a/N9.N ([I)La/N9;
      // 10d: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 110: putfield a/AC.i La/ri;
      // 113: aload 0
      // 114: new a/ri
      // 117: dup
      // 118: aload 0
      // 119: getfield a/AC.R La/bZ;
      // 11c: sipush 2595
      // 11f: ldc2_w 7782448140782946598
      // 122: lload 5
      // 124: lxor
      // 125: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: newarray 10
      // 12c: dup
      // 12d: bipush 0
      // 12e: sipush 28874
      // 131: ldc2_w 7640961744465048547
      // 134: lload 5
      // 136: lxor
      // 137: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: iastore
      // 13d: dup
      // 13e: bipush 1
      // 13f: sipush 7184
      // 142: ldc2_w 4708869799481466665
      // 145: lload 5
      // 147: lxor
      // 148: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: iastore
      // 14e: dup
      // 14f: bipush 2
      // 150: sipush 26889
      // 153: ldc2_w 5227106450644314665
      // 156: lload 5
      // 158: lxor
      // 159: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: iastore
      // 15f: dup
      // 160: bipush 3
      // 161: sipush 31377
      // 164: ldc2_w 8325929526450567615
      // 167: lload 5
      // 169: lxor
      // 16a: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: iastore
      // 170: dup
      // 171: bipush 4
      // 172: sipush 7184
      // 175: ldc2_w 4708869799481466665
      // 178: lload 5
      // 17a: lxor
      // 17b: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: iastore
      // 181: dup
      // 182: bipush 5
      // 183: sipush 21567
      // 186: ldc2_w 2867282961861449532
      // 189: lload 5
      // 18b: lxor
      // 18c: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: iastore
      // 192: invokestatic a/N9.N ([I)La/N9;
      // 195: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 198: putfield a/AC.v La/ri;
      // 19b: aload 0
      // 19c: new a/bZ
      // 19f: dup
      // 1a0: sipush 9040
      // 1a3: ldc2_w 8155543717696954470
      // 1a6: lload 5
      // 1a8: lxor
      // 1a9: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: newarray 10
      // 1b0: dup
      // 1b1: bipush 0
      // 1b2: sipush 7781
      // 1b5: ldc2_w 8528638148888223074
      // 1b8: lload 5
      // 1ba: lxor
      // 1bb: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: iastore
      // 1c1: dup
      // 1c2: bipush 1
      // 1c3: sipush 29826
      // 1c6: ldc2_w 5717361440642381741
      // 1c9: lload 5
      // 1cb: lxor
      // 1cc: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: iastore
      // 1d2: dup
      // 1d3: bipush 2
      // 1d4: sipush 7184
      // 1d7: ldc2_w 4708869799481466665
      // 1da: lload 5
      // 1dc: lxor
      // 1dd: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e2: iastore
      // 1e3: dup
      // 1e4: bipush 3
      // 1e5: sipush 32703
      // 1e8: ldc2_w 4251791782560054461
      // 1eb: lload 5
      // 1ed: lxor
      // 1ee: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: iastore
      // 1f4: dup
      // 1f5: bipush 4
      // 1f6: sipush 5334
      // 1f9: ldc2_w 6068716369966749672
      // 1fc: lload 5
      // 1fe: lxor
      // 1ff: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 204: iastore
      // 205: dup
      // 206: bipush 5
      // 207: sipush 13142
      // 20a: ldc2_w 7130623398828863602
      // 20d: lload 5
      // 20f: lxor
      // 210: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 215: iastore
      // 216: dup
      // 217: sipush 2595
      // 21a: ldc2_w 7782448140782946598
      // 21d: lload 5
      // 21f: lxor
      // 220: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: sipush 31700
      // 228: ldc2_w 6231979084716882168
      // 22b: lload 5
      // 22d: lxor
      // 22e: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 233: iastore
      // 234: dup
      // 235: sipush 979
      // 238: ldc2_w 7406265822351507700
      // 23b: lload 5
      // 23d: lxor
      // 23e: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 243: sipush 32703
      // 246: ldc2_w 4251791782560054461
      // 249: lload 5
      // 24b: lxor
      // 24c: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 251: iastore
      // 252: dup
      // 253: sipush 29984
      // 256: ldc2_w 2145633639700936195
      // 259: lload 5
      // 25b: lxor
      // 25c: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 261: sipush 6418
      // 264: ldc2_w 3737870295696366136
      // 267: lload 5
      // 269: lxor
      // 26a: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26f: iastore
      // 270: invokestatic a/N9.N ([I)La/N9;
      // 273: invokespecial a/bZ.<init> (La/N9;)V
      // 276: putfield a/AC.M La/bZ;
      // 279: aload 0
      // 27a: new a/ri
      // 27d: dup
      // 27e: aload 0
      // 27f: getfield a/AC.M La/bZ;
      // 282: sipush 979
      // 285: ldc2_w 7406265822351507700
      // 288: lload 5
      // 28a: lxor
      // 28b: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 290: newarray 10
      // 292: dup
      // 293: bipush 0
      // 294: sipush 8640
      // 297: ldc2_w 7721405345767351016
      // 29a: lload 5
      // 29c: lxor
      // 29d: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a2: iastore
      // 2a3: dup
      // 2a4: bipush 1
      // 2a5: sipush 3965
      // 2a8: ldc2_w 5502274687002692696
      // 2ab: lload 5
      // 2ad: lxor
      // 2ae: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b3: iastore
      // 2b4: dup
      // 2b5: bipush 2
      // 2b6: sipush 11591
      // 2b9: ldc2_w 1620709693330091617
      // 2bc: lload 5
      // 2be: lxor
      // 2bf: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c4: iastore
      // 2c5: dup
      // 2c6: bipush 3
      // 2c7: sipush 3965
      // 2ca: ldc2_w 5502274687002692696
      // 2cd: lload 5
      // 2cf: lxor
      // 2d0: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d5: iastore
      // 2d6: dup
      // 2d7: bipush 4
      // 2d8: sipush 31510
      // 2db: ldc2_w 6698841129635952677
      // 2de: lload 5
      // 2e0: lxor
      // 2e1: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e6: iastore
      // 2e7: dup
      // 2e8: bipush 5
      // 2e9: sipush 21567
      // 2ec: ldc2_w 2867282961861449532
      // 2ef: lload 5
      // 2f1: lxor
      // 2f2: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f7: iastore
      // 2f8: dup
      // 2f9: sipush 2595
      // 2fc: ldc2_w 7782448140782946598
      // 2ff: lload 5
      // 301: lxor
      // 302: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 307: sipush 6418
      // 30a: ldc2_w 3737870295696366136
      // 30d: lload 5
      // 30f: lxor
      // 310: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 315: iastore
      // 316: invokestatic a/N9.N ([I)La/N9;
      // 319: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 31c: putfield a/AC.Q La/ri;
      // 31f: aload 0
      // 320: new a/ri
      // 323: dup
      // 324: aload 0
      // 325: getfield a/AC.M La/bZ;
      // 328: sipush 2595
      // 32b: ldc2_w 7782448140782946598
      // 32e: lload 5
      // 330: lxor
      // 331: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 336: newarray 10
      // 338: dup
      // 339: bipush 0
      // 33a: sipush 7781
      // 33d: ldc2_w 8528638148888223074
      // 340: lload 5
      // 342: lxor
      // 343: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 348: iastore
      // 349: dup
      // 34a: bipush 1
      // 34b: sipush 3965
      // 34e: ldc2_w 5502274687002692696
      // 351: lload 5
      // 353: lxor
      // 354: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 359: iastore
      // 35a: dup
      // 35b: bipush 2
      // 35c: sipush 21567
      // 35f: ldc2_w 2867282961861449532
      // 362: lload 5
      // 364: lxor
      // 365: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36a: iastore
      // 36b: dup
      // 36c: bipush 3
      // 36d: sipush 6418
      // 370: ldc2_w 3737870295696366136
      // 373: lload 5
      // 375: lxor
      // 376: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37b: iastore
      // 37c: dup
      // 37d: bipush 4
      // 37e: sipush 26889
      // 381: ldc2_w 5227106450644314665
      // 384: lload 5
      // 386: lxor
      // 387: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38c: iastore
      // 38d: dup
      // 38e: bipush 5
      // 38f: sipush 32750
      // 392: ldc2_w 7244957683644742863
      // 395: lload 5
      // 397: lxor
      // 398: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39d: iastore
      // 39e: invokestatic a/N9.N ([I)La/N9;
      // 3a1: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 3a4: putfield a/AC.o La/ri;
      // 3a7: aload 0
      // 3a8: getfield a/AC.M La/bZ;
      // 3ab: aload 0
      // 3ac: lload 11
      // 3ae: invokedynamic get (La/AC;J)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/AC.v (J)Z, ()Ljava/lang/Boolean; ]
      // 3b3: invokevirtual a/bZ.P (Ljava/util/function/Supplier;)La/AY;
      // 3b6: pop
      // 3b7: iload 4
      // 3b9: ifeq 540
      // 3bc: goto 3ca
      // 3bf: ldc2_w -4307426902956777139
      // 3c2: lload 5
      // 3c4: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c9: athrow
      // 3ca: aload 0
      // 3cb: new a/bJ
      // 3ce: dup
      // 3cf: sipush 15607
      // 3d2: ldc2_w 5987558737133338565
      // 3d5: lload 5
      // 3d7: lxor
      // 3d8: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3dd: newarray 10
      // 3df: dup
      // 3e0: bipush 0
      // 3e1: sipush 7781
      // 3e4: ldc2_w 8528638148888223074
      // 3e7: lload 5
      // 3e9: lxor
      // 3ea: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ef: iastore
      // 3f0: dup
      // 3f1: bipush 1
      // 3f2: sipush 29826
      // 3f5: ldc2_w 5717361440642381741
      // 3f8: lload 5
      // 3fa: lxor
      // 3fb: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 400: iastore
      // 401: dup
      // 402: bipush 2
      // 403: sipush 3965
      // 406: ldc2_w 5502274687002692696
      // 409: lload 5
      // 40b: lxor
      // 40c: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 411: iastore
      // 412: dup
      // 413: bipush 3
      // 414: sipush 32750
      // 417: ldc2_w 7244957683644742863
      // 41a: lload 5
      // 41c: lxor
      // 41d: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 422: iastore
      // 423: dup
      // 424: bipush 4
      // 425: sipush 32159
      // 428: ldc2_w 2807692218098532005
      // 42b: lload 5
      // 42d: lxor
      // 42e: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 433: iastore
      // 434: dup
      // 435: bipush 5
      // 436: sipush 13084
      // 439: ldc2_w 6077676172151648318
      // 43c: lload 5
      // 43e: lxor
      // 43f: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 444: iastore
      // 445: dup
      // 446: sipush 2595
      // 449: ldc2_w 7782448140782946598
      // 44c: lload 5
      // 44e: lxor
      // 44f: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 454: sipush 5334
      // 457: ldc2_w 6068716369966749672
      // 45a: lload 5
      // 45c: lxor
      // 45d: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 462: iastore
      // 463: dup
      // 464: sipush 979
      // 467: ldc2_w 7406265822351507700
      // 46a: lload 5
      // 46c: lxor
      // 46d: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 472: sipush 32511
      // 475: ldc2_w 5800344089270009298
      // 478: lload 5
      // 47a: lxor
      // 47b: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 480: iastore
      // 481: dup
      // 482: sipush 29984
      // 485: ldc2_w 2145633639700936195
      // 488: lload 5
      // 48a: lxor
      // 48b: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 490: sipush 6418
      // 493: ldc2_w 3737870295696366136
      // 496: lload 5
      // 498: lxor
      // 499: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49e: iastore
      // 49f: dup
      // 4a0: sipush 9040
      // 4a3: ldc2_w 8155543717696954470
      // 4a6: lload 5
      // 4a8: lxor
      // 4a9: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ae: sipush 21567
      // 4b1: ldc2_w 2867282961861449532
      // 4b4: lload 5
      // 4b6: lxor
      // 4b7: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4bc: iastore
      // 4bd: dup
      // 4be: sipush 21164
      // 4c1: ldc2_w 8675211428617916824
      // 4c4: lload 5
      // 4c6: lxor
      // 4c7: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4cc: sipush 7184
      // 4cf: ldc2_w 4708869799481466665
      // 4d2: lload 5
      // 4d4: lxor
      // 4d5: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4da: iastore
      // 4db: dup
      // 4dc: sipush 27001
      // 4df: ldc2_w 6565749776582650433
      // 4e2: lload 5
      // 4e4: lxor
      // 4e5: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ea: sipush 31700
      // 4ed: ldc2_w 6231979084716882168
      // 4f0: lload 5
      // 4f2: lxor
      // 4f3: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f8: iastore
      // 4f9: invokestatic a/N9.N ([I)La/N9;
      // 4fc: invokespecial a/bJ.<init> (La/N9;)V
      // 4ff: ldc2_w 50.0
      // 502: invokevirtual a/bJ.O (D)La/bJ;
      // 505: dconst_0
      // 506: invokevirtual a/bJ.E (D)La/bJ;
      // 509: ldc2_w 1000.0
      // 50c: invokevirtual a/bJ.S (D)La/bJ;
      // 50f: dconst_0
      // 510: dconst_0
      // 511: invokevirtual a/bJ.h (DD)La/bJ;
      // 514: getstatic a/AC.e Ljava/lang/String;
      // 517: invokevirtual a/bJ.E (Ljava/lang/String;)La/bJ;
      // 51a: putfield a/AC.K La/bJ;
      // 51d: aload 13
      // 51f: aload 0
      // 520: getfield a/AC.K La/bJ;
      // 523: aload 0
      // 524: lload 7
      // 526: invokedynamic get (La/AC;J)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/AC.lambda$new$1 (J)Ljava/lang/Boolean;, ()Ljava/lang/Boolean; ]
      // 52b: invokevirtual a/bJ.P (Ljava/util/function/Supplier;)La/AY;
      // 52e: pop
      // 52f: ifnull 553
      // 532: goto 540
      // 535: ldc2_w -4307426902956777139
      // 538: lload 5
      // 53a: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53f: athrow
      // 540: aload 0
      // 541: goto 54f
      // 544: ldc2_w -4307426902956777139
      // 547: lload 5
      // 549: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54e: athrow
      // 54f: aconst_null
      // 550: putfield a/AC.K La/bJ;
      // 553: aload 0
      // 554: new a/AQ
      // 557: dup
      // 558: sipush 27001
      // 55b: ldc2_w 6565749776582650433
      // 55e: lload 5
      // 560: lxor
      // 561: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 566: newarray 10
      // 568: dup
      // 569: bipush 0
      // 56a: sipush 7781
      // 56d: ldc2_w 8528638148888223074
      // 570: lload 5
      // 572: lxor
      // 573: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 578: iastore
      // 579: dup
      // 57a: bipush 1
      // 57b: sipush 29826
      // 57e: ldc2_w 5717361440642381741
      // 581: lload 5
      // 583: lxor
      // 584: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 589: iastore
      // 58a: dup
      // 58b: bipush 2
      // 58c: sipush 3965
      // 58f: ldc2_w 5502274687002692696
      // 592: lload 5
      // 594: lxor
      // 595: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59a: iastore
      // 59b: dup
      // 59c: bipush 3
      // 59d: sipush 32750
      // 5a0: ldc2_w 7244957683644742863
      // 5a3: lload 5
      // 5a5: lxor
      // 5a6: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ab: iastore
      // 5ac: dup
      // 5ad: bipush 4
      // 5ae: sipush 32159
      // 5b1: ldc2_w 2807692218098532005
      // 5b4: lload 5
      // 5b6: lxor
      // 5b7: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5bc: iastore
      // 5bd: dup
      // 5be: bipush 5
      // 5bf: sipush 13084
      // 5c2: ldc2_w 6077676172151648318
      // 5c5: lload 5
      // 5c7: lxor
      // 5c8: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5cd: iastore
      // 5ce: dup
      // 5cf: sipush 2595
      // 5d2: ldc2_w 7782448140782946598
      // 5d5: lload 5
      // 5d7: lxor
      // 5d8: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5dd: sipush 5334
      // 5e0: ldc2_w 6068716369966749672
      // 5e3: lload 5
      // 5e5: lxor
      // 5e6: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5eb: iastore
      // 5ec: dup
      // 5ed: sipush 979
      // 5f0: ldc2_w 7406265822351507700
      // 5f3: lload 5
      // 5f5: lxor
      // 5f6: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5fb: sipush 16896
      // 5fe: ldc2_w 4090601294337409328
      // 601: lload 5
      // 603: lxor
      // 604: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 609: iastore
      // 60a: dup
      // 60b: sipush 29984
      // 60e: ldc2_w 2145633639700936195
      // 611: lload 5
      // 613: lxor
      // 614: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 619: sipush 7184
      // 61c: ldc2_w 4708869799481466665
      // 61f: lload 5
      // 621: lxor
      // 622: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 627: iastore
      // 628: dup
      // 629: sipush 9040
      // 62c: ldc2_w 8155543717696954470
      // 62f: lload 5
      // 631: lxor
      // 632: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 637: sipush 32159
      // 63a: ldc2_w 2807692218098532005
      // 63d: lload 5
      // 63f: lxor
      // 640: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 645: iastore
      // 646: dup
      // 647: sipush 21164
      // 64a: ldc2_w 8675211428617916824
      // 64d: lload 5
      // 64f: lxor
      // 650: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 655: sipush 21984
      // 658: ldc2_w 7767503407234914012
      // 65b: lload 5
      // 65d: lxor
      // 65e: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 663: iastore
      // 664: invokestatic a/N9.N ([I)La/N9;
      // 667: invokespecial a/AQ.<init> (La/N9;)V
      // 66a: bipush 1
      // 66b: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 66e: invokevirtual a/AQ.A (Ljava/lang/Object;)La/A7;
      // 671: checkcast a/AQ
      // 674: putfield a/AC.P La/AQ;
      // 677: aload 0
      // 678: aload 13
      // 67a: ifnonnull 8d7
      // 67d: getfield a/AC.P La/AQ;
      // 680: aload 0
      // 681: lload 11
      // 683: invokedynamic get (La/AC;J)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/AC.v (J)Z, ()Ljava/lang/Boolean; ]
      // 688: invokevirtual a/AQ.P (Ljava/util/function/Supplier;)La/AY;
      // 68b: pop
      // 68c: aload 0
      // 68d: new a/bJ
      // 690: dup
      // 691: sipush 9703
      // 694: ldc2_w 7463749605718124236
      // 697: lload 5
      // 699: lxor
      // 69a: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69f: newarray 10
      // 6a1: dup
      // 6a2: bipush 0
      // 6a3: sipush 7781
      // 6a6: ldc2_w 8528638148888223074
      // 6a9: lload 5
      // 6ab: lxor
      // 6ac: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b1: iastore
      // 6b2: dup
      // 6b3: bipush 1
      // 6b4: sipush 29826
      // 6b7: ldc2_w 5717361440642381741
      // 6ba: lload 5
      // 6bc: lxor
      // 6bd: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c2: iastore
      // 6c3: dup
      // 6c4: bipush 2
      // 6c5: sipush 3965
      // 6c8: ldc2_w 5502274687002692696
      // 6cb: lload 5
      // 6cd: lxor
      // 6ce: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d3: iastore
      // 6d4: dup
      // 6d5: bipush 3
      // 6d6: sipush 32750
      // 6d9: ldc2_w 7244957683644742863
      // 6dc: lload 5
      // 6de: lxor
      // 6df: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e4: iastore
      // 6e5: dup
      // 6e6: bipush 4
      // 6e7: sipush 32159
      // 6ea: ldc2_w 2807692218098532005
      // 6ed: lload 5
      // 6ef: lxor
      // 6f0: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f5: iastore
      // 6f6: dup
      // 6f7: bipush 5
      // 6f8: sipush 13084
      // 6fb: ldc2_w 6077676172151648318
      // 6fe: lload 5
      // 700: lxor
      // 701: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 706: iastore
      // 707: dup
      // 708: sipush 2595
      // 70b: ldc2_w 7782448140782946598
      // 70e: lload 5
      // 710: lxor
      // 711: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 716: sipush 5334
      // 719: ldc2_w 6068716369966749672
      // 71c: lload 5
      // 71e: lxor
      // 71f: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 724: iastore
      // 725: dup
      // 726: sipush 979
      // 729: ldc2_w 7406265822351507700
      // 72c: lload 5
      // 72e: lxor
      // 72f: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 734: sipush 16896
      // 737: ldc2_w 4090601294337409328
      // 73a: lload 5
      // 73c: lxor
      // 73d: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 742: iastore
      // 743: dup
      // 744: sipush 29984
      // 747: ldc2_w 2145633639700936195
      // 74a: lload 5
      // 74c: lxor
      // 74d: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 752: sipush 7184
      // 755: ldc2_w 4708869799481466665
      // 758: lload 5
      // 75a: lxor
      // 75b: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 760: iastore
      // 761: dup
      // 762: sipush 9040
      // 765: ldc2_w 8155543717696954470
      // 768: lload 5
      // 76a: lxor
      // 76b: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 770: sipush 32159
      // 773: ldc2_w 2807692218098532005
      // 776: lload 5
      // 778: lxor
      // 779: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77e: iastore
      // 77f: dup
      // 780: sipush 21164
      // 783: ldc2_w 8675211428617916824
      // 786: lload 5
      // 788: lxor
      // 789: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78e: sipush 21984
      // 791: ldc2_w 7767503407234914012
      // 794: lload 5
      // 796: lxor
      // 797: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79c: iastore
      // 79d: dup
      // 79e: sipush 27001
      // 7a1: ldc2_w 6565749776582650433
      // 7a4: lload 5
      // 7a6: lxor
      // 7a7: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7ac: sipush 5334
      // 7af: ldc2_w 6068716369966749672
      // 7b2: lload 5
      // 7b4: lxor
      // 7b5: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7ba: iastore
      // 7bb: dup
      // 7bc: sipush 15607
      // 7bf: ldc2_w 5987558737133338565
      // 7c2: lload 5
      // 7c4: lxor
      // 7c5: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7ca: sipush 32511
      // 7cd: ldc2_w 5800344089270009298
      // 7d0: lload 5
      // 7d2: lxor
      // 7d3: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d8: iastore
      // 7d9: dup
      // 7da: sipush 4848
      // 7dd: ldc2_w 5348664161902219717
      // 7e0: lload 5
      // 7e2: lxor
      // 7e3: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e8: sipush 6418
      // 7eb: ldc2_w 3737870295696366136
      // 7ee: lload 5
      // 7f0: lxor
      // 7f1: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f6: iastore
      // 7f7: dup
      // 7f8: sipush 22893
      // 7fb: ldc2_w 6755373474687621714
      // 7fe: lload 5
      // 800: lxor
      // 801: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 806: sipush 21567
      // 809: ldc2_w 2867282961861449532
      // 80c: lload 5
      // 80e: lxor
      // 80f: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 814: iastore
      // 815: dup
      // 816: sipush 27376
      // 819: ldc2_w 5338312805655194049
      // 81c: lload 5
      // 81e: lxor
      // 81f: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 824: sipush 7184
      // 827: ldc2_w 4708869799481466665
      // 82a: lload 5
      // 82c: lxor
      // 82d: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 832: iastore
      // 833: dup
      // 834: sipush 11196
      // 837: ldc2_w 6130949874582349953
      // 83a: lload 5
      // 83c: lxor
      // 83d: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 842: sipush 31700
      // 845: ldc2_w 6231979084716882168
      // 848: lload 5
      // 84a: lxor
      // 84b: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 850: iastore
      // 851: invokestatic a/N9.N ([I)La/N9;
      // 854: invokespecial a/bJ.<init> (La/N9;)V
      // 857: ldc2_w 10.0
      // 85a: invokevirtual a/bJ.O (D)La/bJ;
      // 85d: dconst_0
      // 85e: invokevirtual a/bJ.E (D)La/bJ;
      // 861: ldc2_w 1000.0
      // 864: invokevirtual a/bJ.S (D)La/bJ;
      // 867: dconst_0
      // 868: dconst_0
      // 869: invokevirtual a/bJ.h (DD)La/bJ;
      // 86c: getstatic a/AC.e Ljava/lang/String;
      // 86f: invokevirtual a/bJ.E (Ljava/lang/String;)La/bJ;
      // 872: putfield a/AC.Z La/bJ;
      // 875: aload 0
      // 876: getfield a/AC.Z La/bJ;
      // 879: aload 0
      // 87a: lload 9
      // 87c: invokedynamic get (La/AC;J)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/AC.lambda$new$2 (J)Ljava/lang/Boolean;, ()Ljava/lang/Boolean; ]
      // 881: invokevirtual a/bJ.P (Ljava/util/function/Supplier;)La/AY;
      // 884: pop
      // 885: iload 3
      // 886: ifeq 8b5
      // 889: goto 897
      // 88c: ldc2_w -4307426902956777139
      // 88f: lload 5
      // 891: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 896: athrow
      // 897: aload 0
      // 898: bipush 1
      // 899: anewarray 326
      // 89c: dup
      // 89d: bipush 0
      // 89e: aload 0
      // 89f: getfield a/AC.R La/bZ;
      // 8a2: aastore
      // 8a3: invokevirtual a/AC.u ([La/AY;)La/AI;
      // 8a6: pop
      // 8a7: goto 8b5
      // 8aa: ldc2_w -4307426902956777139
      // 8ad: lload 5
      // 8af: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b4: athrow
      // 8b5: aload 0
      // 8b6: bipush 1
      // 8b7: anewarray 326
      // 8ba: dup
      // 8bb: bipush 0
      // 8bc: aload 0
      // 8bd: aload 13
      // 8bf: ifnonnull 90a
      // 8c2: getfield a/AC.M La/bZ;
      // 8c5: aastore
      // 8c6: invokevirtual a/AC.u ([La/AY;)La/AI;
      // 8c9: goto 8d7
      // 8cc: ldc2_w -4307426902956777139
      // 8cf: lload 5
      // 8d1: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d6: athrow
      // 8d7: pop
      // 8d8: iload 4
      // 8da: ifeq 8fb
      // 8dd: aload 0
      // 8de: bipush 1
      // 8df: anewarray 326
      // 8e2: dup
      // 8e3: bipush 0
      // 8e4: aload 0
      // 8e5: getfield a/AC.K La/bJ;
      // 8e8: aastore
      // 8e9: invokevirtual a/AC.u ([La/AY;)La/AI;
      // 8ec: pop
      // 8ed: goto 8fb
      // 8f0: ldc2_w -4307426902956777139
      // 8f3: lload 5
      // 8f5: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8fa: athrow
      // 8fb: aload 0
      // 8fc: bipush 2
      // 8fd: anewarray 326
      // 900: dup
      // 901: bipush 0
      // 902: aload 0
      // 903: getfield a/AC.P La/AQ;
      // 906: aastore
      // 907: dup
      // 908: bipush 1
      // 909: aload 0
      // 90a: getfield a/AC.Z La/bJ;
      // 90d: aastore
      // 90e: invokevirtual a/AC.u ([La/AY;)La/AI;
      // 911: pop
      // 912: return
      // try (29 -> 432): 433 a/Pl
      // try (32 -> 589): 590 a/Pl
      // try (437 -> 595): 596 a/Pl
      // try (602 -> 947): 948 a/Pl
      // try (729 -> 962): 963 a/Pl
      // try (967 -> 978): 979 a/Pl
      // try (983 -> 996): 997 a/Pl
   }

   public AC p(BooleanSupplier var1) {
      this.k = var1;
      return this;
   }

   public AC X() {
      this.P.A(true).P(() -> false);
      this.Z.P(() -> false);
      return this;
   }

   public boolean X(C01 var1) {
      long var2 = d ^ 60101447849101L;
      long var4 = var2 ^ 97101130624445L;
      Object[] var10005 = new Object[]{null, null, var4};
      var10005[1] = false;
      var10005[0] = var1;
      return this.J(var10005);
   }

   public boolean c(C01 var1) {
      long var2 = d ^ 56517383635328L;
      long var4 = var2 ^ 102939922643120L;
      Object[] var10005 = new Object[]{null, null, var4};
      var10005[1] = true;
      var10005[0] = var1;
      return this.J(var10005);
   }

   public boolean J() {
      return _P.P().N(this.r);
   }

   public boolean m() {
      return _P.P().Q(this.r);
   }

   public boolean D() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/AC.d J
      // 03: ldc2_w 59194145386733
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -1611237901439856149
      // 0b: lload 1
      // 0c: invokedynamic È (JJ)[La/AY; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: getfield a/AC.P La/AQ;
      // 16: invokevirtual a/AQ.f ()Ljava/lang/Object;
      // 19: checkcast java/lang/Boolean
      // 1c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1f: aload 3
      // 20: ifnonnull 5f
      // 23: ifeq 5e
      // 26: goto 33
      // 29: ldc2_w -1611217540327027498
      // 2c: lload 1
      // 2d: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: invokestatic a/_P.P ()La/jE;
      // 36: aload 0
      // 37: getfield a/AC.r La/xr;
      // 3a: invokevirtual a/jE.c (Ljava/lang/Object;)Z
      // 3d: aload 3
      // 3e: ifnonnull 5f
      // 41: goto 4e
      // 44: ldc2_w -1611217540327027498
      // 47: lload 1
      // 48: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: ifeq 62
      // 51: goto 5e
      // 54: ldc2_w -1611217540327027498
      // 57: lload 1
      // 58: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: bipush 1
      // 5f: goto 63
      // 62: bipush 0
      // 63: ireturn
      // try (8 -> 16): 17 a/Pl
      // try (15 -> 27): 28 a/Pl
      // try (21 -> 33): 34 a/Pl
   }

   public int I() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/AC.d J
      // 03: ldc2_w 25268924317020
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 80611803676263
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w 2599307640589507674
      // 13: lload 1
      // 14: invokedynamic È (JJ)[La/AY; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: astore 5
      // 1b: aload 0
      // 1c: aload 5
      // 1e: ifnonnull 4b
      // 21: getfield a/AC.P La/AQ;
      // 24: invokevirtual a/AQ.f ()Ljava/lang/Object;
      // 27: checkcast java/lang/Boolean
      // 2a: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 2d: ifeq 83
      // 30: goto 3d
      // 33: ldc2_w 2599400529195827559
      // 36: lload 1
      // 37: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 0
      // 3e: goto 4b
      // 41: ldc2_w 2599400529195827559
      // 44: lload 1
      // 45: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: aload 5
      // 4d: ifnonnull 72
      // 50: lload 3
      // 51: invokevirtual a/AC.v (J)Z
      // 54: ifeq 83
      // 57: goto 64
      // 5a: ldc2_w 2599400529195827559
      // 5d: lload 1
      // 5e: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: aload 0
      // 65: goto 72
      // 68: ldc2_w 2599400529195827559
      // 6b: lload 1
      // 6c: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: athrow
      // 72: getfield a/AC.Z La/bJ;
      // 75: invokevirtual a/bJ.O ()D
      // 78: d2l
      // 79: invokestatic a/aD.T ()F
      // 7c: f2d
      // 7d: invokestatic a/Qh.U (JD)I
      // 80: goto 84
      // 83: bipush 0
      // 84: ireturn
      // try (14 -> 22): 23 a/Pl
      // try (17 -> 28): 29 a/Pl
      // try (33 -> 38): 39 a/Pl
      // try (35 -> 44): 45 a/Pl
   }

   public int W() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/AC.d J
      // 03: ldc2_w 3896192559862
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -5496487252049114128
      // 0b: lload 1
      // 0c: invokedynamic È (JJ)[La/AY; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 38
      // 17: getfield a/AC.T Z
      // 1a: ifeq 49
      // 1d: goto 2a
      // 20: ldc2_w -5496370176330590515
      // 23: lload 1
      // 24: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: goto 38
      // 2e: ldc2_w -5496370176330590515
      // 31: lload 1
      // 32: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: getfield a/AC.K La/bJ;
      // 3b: invokevirtual a/bJ.O ()D
      // 3e: d2l
      // 3f: invokestatic a/aD.T ()F
      // 42: f2d
      // 43: invokestatic a/Qh.P (JD)I
      // 46: goto 4a
      // 49: bipush 0
      // 4a: istore 4
      // 4c: sipush 21164
      // 4f: ldc2_w 8675200255872034328
      // 52: lload 1
      // 53: lxor
      // 54: invokedynamic c (IJ)I bsm=a/AC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: iload 4
      // 5b: bipush 2
      // 5c: iadd
      // 5d: invokestatic java/lang/Math.max (II)I
      // 60: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 19): 20 a/Pl
   }

   public boolean k() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/AC.d J
      // 03: ldc2_w 9581031939423
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 600471508668
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w -8930208381272359847
      // 13: lload 1
      // 14: invokedynamic È (JJ)[La/AY; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: aload 0
      // 1a: lload 3
      // 1b: bipush 1
      // 1c: anewarray 355
      // 1f: dup_x2
      // 20: dup_x2
      // 21: pop
      // 22: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 25: bipush 0
      // 26: swap
      // 27: aastore
      // 28: invokevirtual a/AC.d ([Ljava/lang/Object;)V
      // 2b: astore 5
      // 2d: aload 0
      // 2e: getfield a/AC.P La/AQ;
      // 31: invokevirtual a/AQ.f ()Ljava/lang/Object;
      // 34: checkcast java/lang/Boolean
      // 37: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 3a: aload 5
      // 3c: ifnonnull 6d
      // 3f: ifeq 70
      // 42: goto 4f
      // 45: ldc2_w -8930089061428846236
      // 48: lload 1
      // 49: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: invokestatic a/_P.P ()La/jE;
      // 52: aload 0
      // 53: getfield a/AC.r La/xr;
      // 56: aload 0
      // 57: getfield a/AC.Z La/bJ;
      // 5a: invokevirtual a/bJ.b ()J
      // 5d: invokevirtual a/jE.f (Ljava/lang/Object;J)Z
      // 60: goto 6d
      // 63: ldc2_w -8930089061428846236
      // 66: lload 1
      // 67: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: goto 7a
      // 70: invokestatic a/_P.P ()La/jE;
      // 73: aload 0
      // 74: getfield a/AC.r La/xr;
      // 77: invokevirtual a/jE.C (Ljava/lang/Object;)Z
      // 7a: ireturn
      // try (26 -> 34): 35 a/Pl
      // try (33 -> 46): 47 a/Pl
   }

   public boolean r() {
      long var1 = d ^ 85312031102656L;
      long var3 = var1 ^ 76597749767459L;
      this.d(new Object[]{var3});
      return _P.P().C(this.r);
   }

   private boolean v(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/AC.d J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: ldc2_w -4378979109922718862
      // 09: lload 1
      // 0a: invokedynamic È (JJ)[La/AY; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f: astore 3
      // 10: aload 0
      // 11: getfield a/AC.x Z
      // 14: aload 3
      // 15: ifnonnull 51
      // 18: ifeq 50
      // 1b: goto 28
      // 1e: ldc2_w -4378967552960305585
      // 21: lload 1
      // 22: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: athrow
      // 28: aload 0
      // 29: getfield a/AC.i La/ri;
      // 2c: invokevirtual a/ri.P ()Z
      // 2f: aload 3
      // 30: ifnonnull 51
      // 33: goto 40
      // 36: ldc2_w -4378967552960305585
      // 39: lload 1
      // 3a: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: ifeq 54
      // 43: goto 50
      // 46: ldc2_w -4378967552960305585
      // 49: lload 1
      // 4a: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: bipush 1
      // 51: goto 55
      // 54: bipush 0
      // 55: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (12 -> 23): 24 a/Pl
      // try (18 -> 29): 30 a/Pl
   }

   private boolean J(Object[] param1) {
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
      // 004: checkcast java/lang/Boolean
      // 007: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 00a: istore 4
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast a/C01
      // 012: astore 5
      // 014: dup
      // 015: bipush 2
      // 016: aaload
      // 017: checkcast java/lang/Long
      // 01a: invokevirtual java/lang/Long.longValue ()J
      // 01d: lstore 2
      // 01e: pop
      // 01f: getstatic a/AC.d J
      // 022: lload 2
      // 023: lxor
      // 024: lstore 2
      // 025: lload 2
      // 026: dup2
      // 027: ldc2_w 11685723597724
      // 02a: lxor
      // 02b: lstore 6
      // 02d: dup2
      // 02e: ldc2_w 102487636828996
      // 031: lxor
      // 032: lstore 8
      // 034: pop2
      // 035: ldc2_w -490455983633989255
      // 038: lload 2
      // 039: invokedynamic È (JJ)[La/AY; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: astore 10
      // 040: aload 5
      // 042: ifnull 073
      // 045: aload 0
      // 046: lload 2
      // 047: lconst_0
      // 048: lcmp
      // 049: iflt 093
      // 04c: aload 10
      // 04e: ifnonnull 093
      // 051: goto 05e
      // 054: ldc2_w -490336672397009852
      // 057: lload 2
      // 058: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: athrow
      // 05e: lload 8
      // 060: invokevirtual a/AC.v (J)Z
      // 063: ifne 092
      // 066: goto 073
      // 069: ldc2_w -490336672397009852
      // 06c: lload 2
      // 06d: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: athrow
      // 073: aload 0
      // 074: lload 6
      // 076: bipush 1
      // 077: anewarray 355
      // 07a: dup_x2
      // 07b: dup_x2
      // 07c: pop
      // 07d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 080: bipush 0
      // 081: swap
      // 082: aastore
      // 083: invokevirtual a/AC.d ([Ljava/lang/Object;)V
      // 086: bipush 0
      // 087: ireturn
      // 088: ldc2_w -490336672397009852
      // 08b: lload 2
      // 08c: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: athrow
      // 092: aload 0
      // 093: aload 10
      // 095: ifnonnull 1ad
      // 098: getfield a/AC.T Z
      // 09b: ifeq 1a6
      // 09e: goto 0ab
      // 0a1: ldc2_w -490336672397009852
      // 0a4: lload 2
      // 0a5: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: athrow
      // 0ab: aload 0
      // 0ac: aload 10
      // 0ae: ifnonnull 1ad
      // 0b1: goto 0be
      // 0b4: ldc2_w -490336672397009852
      // 0b7: lload 2
      // 0b8: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: athrow
      // 0be: getfield a/AC.k Ljava/util/function/BooleanSupplier;
      // 0c1: invokeinterface java/util/function/BooleanSupplier.getAsBoolean ()Z 1
      // 0c6: ifeq 1a6
      // 0c9: goto 0d6
      // 0cc: ldc2_w -490336672397009852
      // 0cf: lload 2
      // 0d0: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: athrow
      // 0d6: invokestatic a/g2.w ()Ljava/lang/Object;
      // 0d9: aload 10
      // 0db: ifnonnull 1ad
      // 0de: goto 0eb
      // 0e1: ldc2_w -490336672397009852
      // 0e4: lload 2
      // 0e5: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: athrow
      // 0eb: ifnonnull 1a6
      // 0ee: goto 0fb
      // 0f1: ldc2_w -490336672397009852
      // 0f4: lload 2
      // 0f5: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: athrow
      // 0fb: aload 0
      // 0fc: aload 10
      // 0fe: ifnonnull 171
      // 101: goto 10e
      // 104: ldc2_w -490336672397009852
      // 107: lload 2
      // 108: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: athrow
      // 10e: getfield a/AC.z I
      // 111: aload 5
      // 113: invokevirtual a/C01.S ()I
      // 116: if_icmpne 154
      // 119: goto 126
      // 11c: ldc2_w -490336672397009852
      // 11f: lload 2
      // 120: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: athrow
      // 126: aload 0
      // 127: lload 2
      // 128: lconst_0
      // 129: lcmp
      // 12a: iflt 17f
      // 12d: aload 10
      // 12f: ifnonnull 17f
      // 132: goto 13f
      // 135: ldc2_w -490336672397009852
      // 138: lload 2
      // 139: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: athrow
      // 13f: getfield a/AC.O Z
      // 142: iload 4
      // 144: if_icmpeq 17e
      // 147: goto 154
      // 14a: ldc2_w -490336672397009852
      // 14d: lload 2
      // 14e: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: athrow
      // 154: aload 0
      // 155: aload 5
      // 157: invokevirtual a/C01.S ()I
      // 15a: putfield a/AC.z I
      // 15d: aload 0
      // 15e: iload 4
      // 160: putfield a/AC.O Z
      // 163: aload 0
      // 164: goto 171
      // 167: ldc2_w -490336672397009852
      // 16a: lload 2
      // 16b: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: athrow
      // 171: getfield a/AC.t La/aZ;
      // 174: aload 0
      // 175: getfield a/AC.K La/bJ;
      // 178: invokevirtual a/bJ.b ()J
      // 17b: invokevirtual a/aZ.K (J)V
      // 17e: aload 0
      // 17f: getfield a/AC.t La/aZ;
      // 182: aload 10
      // 184: ifnonnull 1ad
      // 187: invokevirtual a/aZ.Z ()Z
      // 18a: ifne 1a6
      // 18d: goto 19a
      // 190: ldc2_w -490336672397009852
      // 193: lload 2
      // 194: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: athrow
      // 19a: bipush 0
      // 19b: ireturn
      // 19c: ldc2_w -490336672397009852
      // 19f: lload 2
      // 1a0: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: athrow
      // 1a6: aload 0
      // 1a7: getfield a/AC.P La/AQ;
      // 1aa: invokevirtual a/AQ.f ()Ljava/lang/Object;
      // 1ad: checkcast java/lang/Boolean
      // 1b0: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1b3: istore 11
      // 1b5: aload 0
      // 1b6: getfield a/AC.r La/xr;
      // 1b9: aload 5
      // 1bb: invokevirtual a/C01.S ()I
      // 1be: invokestatic a/CFG.Q (Ljava/lang/Object;I)La/NR;
      // 1c1: aload 0
      // 1c2: getfield a/AC.o La/ri;
      // 1c5: invokevirtual a/ri.P ()Z
      // 1c8: lload 2
      // 1c9: lconst_0
      // 1ca: lcmp
      // 1cb: iflt 1e5
      // 1ce: aload 10
      // 1d0: ifnonnull 1e5
      // 1d3: ifeq 1fe
      // 1d6: goto 1e3
      // 1d9: ldc2_w -490336672397009852
      // 1dc: lload 2
      // 1dd: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e2: athrow
      // 1e3: iload 11
      // 1e5: aload 10
      // 1e7: ifnonnull 1fb
      // 1ea: ifeq 1fe
      // 1ed: goto 1fa
      // 1f0: ldc2_w -490336672397009852
      // 1f3: lload 2
      // 1f4: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f9: athrow
      // 1fa: bipush 1
      // 1fb: goto 1ff
      // 1fe: bipush 0
      // 1ff: invokevirtual a/NR.j (Z)La/NR;
      // 202: iload 11
      // 204: invokevirtual a/NR.w (Z)La/NR;
      // 207: astore 12
      // 209: iload 11
      // 20b: lconst_0
      // 20c: lload 2
      // 20d: lcmp
      // 20e: ifge 26c
      // 211: aload 10
      // 213: ifnonnull 26c
      // 216: ifeq 261
      // 219: goto 226
      // 21c: ldc2_w -490336672397009852
      // 21f: lload 2
      // 220: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: athrow
      // 226: iload 4
      // 228: ifeq 250
      // 22b: goto 238
      // 22e: ldc2_w -490336672397009852
      // 231: lload 2
      // 232: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 237: athrow
      // 238: aload 12
      // 23a: invokevirtual a/NR.M ()La/NR;
      // 23d: pop
      // 23e: aload 10
      // 240: ifnull 261
      // 243: goto 250
      // 246: ldc2_w -490336672397009852
      // 249: lload 2
      // 24a: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24f: athrow
      // 250: aload 0
      // 251: getfield a/AC.Z La/bJ;
      // 254: invokevirtual a/bJ.b ()J
      // 257: lstore 13
      // 259: aload 12
      // 25b: lload 13
      // 25d: invokevirtual a/NR.R (J)La/NR;
      // 260: pop
      // 261: invokestatic a/_P.P ()La/jE;
      // 264: aload 12
      // 266: invokevirtual a/NR.d ()La/CFG;
      // 269: invokevirtual a/jE.W (La/CFG;)Z
      // 26c: aload 10
      // 26e: ifnonnull 2a1
      // 271: ifne 28d
      // 274: goto 281
      // 277: ldc2_w -490336672397009852
      // 27a: lload 2
      // 27b: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 280: athrow
      // 281: bipush 0
      // 282: ireturn
      // 283: ldc2_w -490336672397009852
      // 286: lload 2
      // 287: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28c: athrow
      // 28d: aload 0
      // 28e: lload 6
      // 290: bipush 1
      // 291: anewarray 355
      // 294: dup_x2
      // 295: dup_x2
      // 296: pop
      // 297: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 29a: bipush 0
      // 29b: swap
      // 29c: aastore
      // 29d: invokevirtual a/AC.d ([Ljava/lang/Object;)V
      // 2a0: bipush 1
      // 2a1: ireturn
      // try (37 -> 46): 47 a/Pl
      // try (39 -> 54): 55 a/Pl
      // try (51 -> 73): 73 a/Pl
      // try (78 -> 82): 83 a/Pl
      // try (80 -> 90): 91 a/Pl
      // try (87 -> 98): 99 a/Pl
      // try (95 -> 106): 107 a/Pl
      // try (103 -> 112): 113 a/Pl
      // try (111 -> 120): 121 a/Pl
      // try (117 -> 129): 130 a/Pl
      // try (125 -> 141): 142 a/Pl
      // try (134 -> 149): 150 a/Pl
      // try (146 -> 162): 163 a/Pl
      // try (173 -> 178): 179 a/Pl
      // try (176 -> 185): 185 a/Pl
      // try (195 -> 210): 211 a/Pl
      // try (216 -> 219): 220 a/Pl
      // try (231 -> 239): 240 a/Pl
      // try (238 -> 246): 247 a/Pl
      // try (244 -> 256): 257 a/Pl
      // try (273 -> 276): 277 a/Pl
      // try (275 -> 283): 283 a/Pl
   }

   private void d(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = d ^ var2;
      this.z = b<"c">(3738, 1622391506978292343L ^ var2);
      this.t.L();
   }

   @Generated
   public boolean Z() {
      return this.x;
   }

   @Generated
   public boolean T() {
      return this.T;
   }

   @Generated
   public bZ S() {
      return this.R;
   }

   @Generated
   public ri B() {
      return this.i;
   }

   @Generated
   public ri b() {
      return this.v;
   }

   @Generated
   public bZ n() {
      return this.M;
   }

   @Generated
   public ri K() {
      return this.Q;
   }

   @Generated
   public ri m() {
      return this.o;
   }

   @Generated
   public bJ f() {
      return this.K;
   }

   @Generated
   public AQ K() {
      return this.P;
   }

   @Generated
   public bJ m() {
      return this.Z;
   }

   @Generated
   public aZ c() {
      return this.t;
   }

   @Generated
   public int k() {
      return this.z;
   }

   @Generated
   public boolean y() {
      return this.O;
   }

   @Generated
   public BooleanSupplier g() {
      return this.k;
   }

   public static void E(AY[] var0) {
      I = var0;
   }

   public static AY[] C() {
      return I;
   }

   static {
      long var14 = d ^ 130771546019110L;
      e();
      if (d<"È">(-3717448177897032672L, var14) != null) {
         d<"È">(new AY[5], -3716864547014858557L, var14);
      }

      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var14 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var13 = var11.doFinal("\u0094¹\u0087×\u0000÷ææ".getBytes("ISO-8859-1"));
      String var22 = b(var13).intern();
      int var10001 = -1;
      e = var22;
      q = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[38];
      int var3 = 0;
      String var4 = "\u008b$\u008f#×øy\u000bÖ¢¾Ô!¥àRû\n\u0015}\u0000\u0082ü\u0012;òÅIQ\u0087çË\u001a¨\u00adï¡\u001c¼Å\u0099{äãÓòØ\u008cÚ.kfó\u0000\rT\u001a´ª»\n\b¿\u0093]!õã\u009c(Ø^\u0094B\u0085\u001f\u008dÏÚ\u008c\u0081óOÔÎ/©ÛÅ`KÄ´!(9?\u0087M(\u001aÒ·x\u0081+ßÐ}(æ8-ôµ\u008f×ÉKå\u0089r\u0081\u0088\u0003T\u0015¡ß1Ma¾êø¯ÕÏø\u0081\u0015'´ÁO[·V\u001a\u009b\u000e\\Oò\u009b3YU£{µÜ\u0088Ïo\u0097\u0019ó\u000fÆÁ-Þ\u000f\u0002¯ß\u0099ÿ\u008d\u008a¦zðö\u0002)«®lÕ¦+h\u008eÀ=ó.\u001dñõý\u0018\u0010a\u0085,»«*CK,\u000eÀÛðâ\u0010L¥Ø´\u0084´m Ó\u001bõ}¢\rÍëÒw,©s\fZ\u0084Å\u0088Ï\u007fQÔè\u009eM\u008f\u008d\u008bÕOJ\u0005ä>¯/.½)B7xÊüwÒNØ²ËwúÌU\u0087OûvÈí";
      int var5 = "\u008b$\u008f#×øy\u000bÖ¢¾Ô!¥àRû\n\u0015}\u0000\u0082ü\u0012;òÅIQ\u0087çË\u001a¨\u00adï¡\u001c¼Å\u0099{äãÓòØ\u008cÚ.kfó\u0000\rT\u001a´ª»\n\b¿\u0093]!õã\u009c(Ø^\u0094B\u0085\u001f\u008dÏÚ\u008c\u0081óOÔÎ/©ÛÅ`KÄ´!(9?\u0087M(\u001aÒ·x\u0081+ßÐ}(æ8-ôµ\u008f×ÉKå\u0089r\u0081\u0088\u0003T\u0015¡ß1Ma¾êø¯ÕÏø\u0081\u0015'´ÁO[·V\u001a\u009b\u000e\\Oò\u009b3YU£{µÜ\u0088Ïo\u0097\u0019ó\u000fÆÁ-Þ\u000f\u0002¯ß\u0099ÿ\u008d\u008a¦zðö\u0002)«®lÕ¦+h\u008eÀ=ó.\u001dñõý\u0018\u0010a\u0085,»«*CK,\u000eÀÛðâ\u0010L¥Ø´\u0084´m Ó\u001bõ}¢\rÍëÒw,©s\fZ\u0084Å\u0088Ï\u007fQÔè\u009eM\u008f\u008d\u008bÕOJ\u0005ä>¯/.½)B7xÊüwÒNØ²ËwúÌU\u0087OûvÈí"
         .length();
      byte var2 = 0;

      label33:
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
                     n = var6;
                     p = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var18[var10001] = var29;
                  if (var2 < var5) {
                     continue label33;
                  }

                  var4 = "ÙÌ\u0095\u0001[îá?\u0018²BîÕÃ\\#";
                  var5 = "ÙÌ\u0095\u0001[îá?\u0018²BîÕÃ\\#".length();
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

   private static Pl b(Pl var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 1822;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = p.get(var14);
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
      long var5 = n[var3];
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
      Object[] var9 = (Object[])q.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            q.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/AC", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = p.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/AC" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (J[var4] != null) {
         return var4;
      }

      Object var5 = G[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 4;
         case 1 -> 32;
         case 2 -> 26;
         case 3 -> 8;
         case 4 -> 13;
         case 5 -> 18;
         case 6 -> 33;
         case 7 -> 48;
         case 8 -> 39;
         case 9 -> 46;
         case 10 -> 40;
         case 11 -> 62;
         case 12 -> 25;
         case 13 -> 50;
         case 14 -> 56;
         case 15 -> 21;
         case 16 -> 17;
         case 17 -> 51;
         case 18 -> 10;
         case 19 -> 57;
         case 20 -> 55;
         case 21 -> 31;
         case 22 -> 5;
         case 23 -> 24;
         case 24 -> 12;
         case 25 -> 6;
         case 26 -> 41;
         case 27 -> 52;
         case 28 -> 34;
         case 29 -> 29;
         case 30 -> 45;
         case 31 -> 43;
         case 32 -> 7;
         case 33 -> 58;
         case 34 -> 59;
         case 35 -> 27;
         case 36 -> 63;
         case 37 -> 1;
         case 38 -> 44;
         case 39 -> 60;
         case 40 -> 14;
         case 41 -> 20;
         case 42 -> 37;
         case 43 -> 19;
         case 44 -> 22;
         case 45 -> 36;
         case 46 -> 30;
         case 47 -> 53;
         case 48 -> 49;
         case 49 -> 3;
         case 50 -> 9;
         case 51 -> 47;
         case 52 -> 0;
         case 53 -> 2;
         case 54 -> 11;
         case 55 -> 23;
         case 56 -> 16;
         case 57 -> 35;
         case 58 -> 28;
         case 59 -> 54;
         case 60 -> 42;
         case 61 -> 61;
         case 62 -> 15;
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

      J[var4] = new String(var13);
      return var4;
   }

   private static void e() {
      G[0] = "\u0000I1h";
      G[1] = "7K\u0002r";
      G[2] = "G]W/h\u0003'";
      G[3] = "t\u0006/|>1\u0014";
      G[4] = void.class;
      J[4] = "java/lang/Void";
      G[5] = "\"j\u0012t[x)e\u0003;:v\"n\u0007a";
      G[6] = "C`\u001c\u0000y\t\b:\u0000c+{C;\u0011\t*\u0002\u0013)\u0005ZAB\u0011;\u0010\b8\u0012\u0003/Cc";
      G[7] = "\u0002D\n\u0000PCI\u001e\u0016c#1\u0001E\nR\u000fR@\u000e\u0011[h";
      G[8] = "\u0001L\\;\fgJ\u0016@Xy\u0015\u0002M\\iSvC\u0006G`4.\u0001\u0013[h\u000e|T\u001d\u000bX";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = G[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(J[var4], false, AC.class.getClassLoader());
            G[var4] = var5;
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
      Object var5 = G[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = J[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            G[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  G[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(360484707636295L, 0L);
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
      Object var5 = G[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = J[var4];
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
            G[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(360484707636295L, 0L);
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
                  G[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(360484707636295L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 208 && var8 != 'v' && var8 != 211 && var8 != 170) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)G[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'L') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 200) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)G[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 208) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'v') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 211) {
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
         throw new RuntimeException("a/AC" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
