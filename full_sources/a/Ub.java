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

public class Ub extends UI<cO> {
   private final bZ O;
   private final ri c;
   private final ri R;
   private static final long b = odd.XG(MethodHandles.lookup().lookupClass());
   private static final String d;
   private static final long[] e;
   private static final ConcurrentMap f;
   private static final Map i;
   private static final Object[] j = new Object[12];
   private static final String[] k = new String[12];

   public Ub() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Ub.b J
      // 003: ldc2_w 118302570657275
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: sipush 19104
      // 00c: ldc2_w 1102382226763716580
      // 00f: lload 1
      // 010: lxor
      // 011: invokedynamic c (IJ)I bsm=a/Ub.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 016: getstatic a/De.NK La/De;
      // 019: getstatic a/Ub.d Ljava/lang/String;
      // 01c: invokedynamic t ()La/ym; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (La/Uj;I)Ljava/lang/Object;, a/Ub.lambda$new$0 (La/Uj;I)La/cO;, (La/Uj;I)La/cO; ]
      // 021: invokespecial a/UI.<init> (ILa/De;Ljava/lang/String;La/ym;)V
      // 024: aload 0
      // 025: new a/bZ
      // 028: dup
      // 029: aload 0
      // 02a: sipush 3510
      // 02d: ldc2_w 5133769533366980835
      // 030: lload 1
      // 031: lxor
      // 032: invokedynamic c (IJ)I bsm=a/Ub.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: newarray 10
      // 039: dup
      // 03a: bipush 0
      // 03b: sipush 31834
      // 03e: ldc2_w 2802544609253204228
      // 041: lload 1
      // 042: lxor
      // 043: invokedynamic c (IJ)I bsm=a/Ub.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: iastore
      // 049: dup
      // 04a: bipush 1
      // 04b: sipush 2384
      // 04e: ldc2_w 8459359422888399894
      // 051: lload 1
      // 052: lxor
      // 053: invokedynamic c (IJ)I bsm=a/Ub.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: iastore
      // 059: dup
      // 05a: bipush 2
      // 05b: sipush 9642
      // 05e: ldc2_w 8593585140328986863
      // 061: lload 1
      // 062: lxor
      // 063: invokedynamic c (IJ)I bsm=a/Ub.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: iastore
      // 069: dup
      // 06a: bipush 3
      // 06b: sipush 16867
      // 06e: ldc2_w 3128827986695003299
      // 071: lload 1
      // 072: lxor
      // 073: invokedynamic c (IJ)I bsm=a/Ub.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: iastore
      // 079: dup
      // 07a: bipush 4
      // 07b: sipush 7921
      // 07e: ldc2_w 4438654108168176550
      // 081: lload 1
      // 082: lxor
      // 083: invokedynamic c (IJ)I bsm=a/Ub.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: iastore
      // 089: dup
      // 08a: bipush 5
      // 08b: sipush 29160
      // 08e: ldc2_w 5369740452435831969
      // 091: lload 1
      // 092: lxor
      // 093: invokedynamic c (IJ)I bsm=a/Ub.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: iastore
      // 099: dup
      // 09a: sipush 24601
      // 09d: ldc2_w 8138760173046775126
      // 0a0: lload 1
      // 0a1: lxor
      // 0a2: invokedynamic c (IJ)I bsm=a/Ub.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: sipush 22452
      // 0aa: ldc2_w 6786841179528923872
      // 0ad: lload 1
      // 0ae: lxor
      // 0af: invokedynamic c (IJ)I bsm=a/Ub.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: iastore
      // 0b5: dup
      // 0b6: sipush 27938
      // 0b9: ldc2_w 8631501141581869168
      // 0bc: lload 1
      // 0bd: lxor
      // 0be: invokedynamic c (IJ)I bsm=a/Ub.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: sipush 25666
      // 0c6: ldc2_w 5233372756300577044
      // 0c9: lload 1
      // 0ca: lxor
      // 0cb: invokedynamic c (IJ)I bsm=a/Ub.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: iastore
      // 0d1: dup
      // 0d2: sipush 15219
      // 0d5: ldc2_w 8928341429075633708
      // 0d8: lload 1
      // 0d9: lxor
      // 0da: invokedynamic c (IJ)I bsm=a/Ub.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: sipush 22452
      // 0e2: ldc2_w 6786841179528923872
      // 0e5: lload 1
      // 0e6: lxor
      // 0e7: invokedynamic c (IJ)I bsm=a/Ub.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: iastore
      // 0ed: dup
      // 0ee: sipush 18713
      // 0f1: ldc2_w 8701415919733085275
      // 0f4: lload 1
      // 0f5: lxor
      // 0f6: invokedynamic c (IJ)I bsm=a/Ub.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: sipush 9642
      // 0fe: ldc2_w 8593585140328986863
      // 101: lload 1
      // 102: lxor
      // 103: invokedynamic c (IJ)I bsm=a/Ub.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: iastore
      // 109: dup
      // 10a: sipush 6587
      // 10d: ldc2_w 5613927440165913847
      // 110: lload 1
      // 111: lxor
      // 112: invokedynamic c (IJ)I bsm=a/Ub.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: sipush 7921
      // 11a: ldc2_w 4438654108168176550
      // 11d: lload 1
      // 11e: lxor
      // 11f: invokedynamic c (IJ)I bsm=a/Ub.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: iastore
      // 125: dup
      // 126: sipush 23086
      // 129: ldc2_w 5899559953671161726
      // 12c: lload 1
      // 12d: lxor
      // 12e: invokedynamic c (IJ)I bsm=a/Ub.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: sipush 21044
      // 136: ldc2_w 3189124080328347495
      // 139: lload 1
      // 13a: lxor
      // 13b: invokedynamic c (IJ)I bsm=a/Ub.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: iastore
      // 141: dup
      // 142: sipush 20185
      // 145: ldc2_w 5045756674363265940
      // 148: lload 1
      // 149: lxor
      // 14a: invokedynamic c (IJ)I bsm=a/Ub.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: sipush 22452
      // 152: ldc2_w 6786841179528923872
      // 155: lload 1
      // 156: lxor
      // 157: invokedynamic c (IJ)I bsm=a/Ub.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: iastore
      // 15d: dup
      // 15e: sipush 30476
      // 161: ldc2_w 3820382552202619469
      // 164: lload 1
      // 165: lxor
      // 166: invokedynamic c (IJ)I bsm=a/Ub.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: sipush 12806
      // 16e: ldc2_w 1296359563398737755
      // 171: lload 1
      // 172: lxor
      // 173: invokedynamic c (IJ)I bsm=a/Ub.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: iastore
      // 179: dup
      // 17a: sipush 21287
      // 17d: ldc2_w 4694159097716248164
      // 180: lload 1
      // 181: lxor
      // 182: invokedynamic c (IJ)I bsm=a/Ub.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: sipush 18582
      // 18a: ldc2_w 1230373963886138846
      // 18d: lload 1
      // 18e: lxor
      // 18f: invokedynamic c (IJ)I bsm=a/Ub.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: iastore
      // 195: invokestatic a/N9.N ([I)La/N9;
      // 198: invokespecial a/bZ.<init> (La/xr;La/N9;)V
      // 19b: putfield a/Ub.O La/bZ;
      // 19e: aload 0
      // 19f: new a/ri
      // 1a2: dup
      // 1a3: aload 0
      // 1a4: getfield a/Ub.O La/bZ;
      // 1a7: sipush 24601
      // 1aa: ldc2_w 8138760173046775126
      // 1ad: lload 1
      // 1ae: lxor
      // 1af: invokedynamic c (IJ)I bsm=a/Ub.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: newarray 10
      // 1b6: dup
      // 1b7: bipush 0
      // 1b8: sipush 11599
      // 1bb: ldc2_w 3882281949703925768
      // 1be: lload 1
      // 1bf: lxor
      // 1c0: invokedynamic c (IJ)I bsm=a/Ub.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: iastore
      // 1c6: dup
      // 1c7: bipush 1
      // 1c8: bipush 75
      // 1ca: ldc2_w 613171729284619521
      // 1cd: lload 1
      // 1ce: lxor
      // 1cf: invokedynamic c (IJ)I bsm=a/Ub.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: iastore
      // 1d5: dup
      // 1d6: bipush 2
      // 1d7: sipush 4293
      // 1da: ldc2_w 3537117899361176985
      // 1dd: lload 1
      // 1de: lxor
      // 1df: invokedynamic c (IJ)I bsm=a/Ub.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: iastore
      // 1e5: dup
      // 1e6: bipush 3
      // 1e7: sipush 23637
      // 1ea: ldc2_w 2406433118365384990
      // 1ed: lload 1
      // 1ee: lxor
      // 1ef: invokedynamic c (IJ)I bsm=a/Ub.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: iastore
      // 1f5: dup
      // 1f6: bipush 4
      // 1f7: sipush 18582
      // 1fa: ldc2_w 1230373963886138846
      // 1fd: lload 1
      // 1fe: lxor
      // 1ff: invokedynamic c (IJ)I bsm=a/Ub.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 204: iastore
      // 205: dup
      // 206: bipush 5
      // 207: sipush 12806
      // 20a: ldc2_w 1296359563398737755
      // 20d: lload 1
      // 20e: lxor
      // 20f: invokedynamic c (IJ)I bsm=a/Ub.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: iastore
      // 215: invokestatic a/N9.N ([I)La/N9;
      // 218: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 21b: putfield a/Ub.c La/ri;
      // 21e: ldc2_w 519337100576801863
      // 221: lload 1
      // 222: invokedynamic v (JJ)[I bsm=a/Ub.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 227: aload 0
      // 228: new a/ri
      // 22b: dup
      // 22c: aload 0
      // 22d: getfield a/Ub.O La/bZ;
      // 230: sipush 24601
      // 233: ldc2_w 8138760173046775126
      // 236: lload 1
      // 237: lxor
      // 238: invokedynamic c (IJ)I bsm=a/Ub.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23d: newarray 10
      // 23f: dup
      // 240: bipush 0
      // 241: sipush 11599
      // 244: ldc2_w 3882281949703925768
      // 247: lload 1
      // 248: lxor
      // 249: invokedynamic c (IJ)I bsm=a/Ub.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24e: iastore
      // 24f: dup
      // 250: bipush 1
      // 251: sipush 22406
      // 254: ldc2_w 8738045203422087880
      // 257: lload 1
      // 258: lxor
      // 259: invokedynamic c (IJ)I bsm=a/Ub.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25e: iastore
      // 25f: dup
      // 260: bipush 2
      // 261: sipush 2384
      // 264: ldc2_w 8459359422888399894
      // 267: lload 1
      // 268: lxor
      // 269: invokedynamic c (IJ)I bsm=a/Ub.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26e: iastore
      // 26f: dup
      // 270: bipush 3
      // 271: sipush 22406
      // 274: ldc2_w 8738045203422087880
      // 277: lload 1
      // 278: lxor
      // 279: invokedynamic c (IJ)I bsm=a/Ub.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27e: iastore
      // 27f: dup
      // 280: bipush 4
      // 281: sipush 13404
      // 284: ldc2_w 2157353172240099597
      // 287: lload 1
      // 288: lxor
      // 289: invokedynamic c (IJ)I bsm=a/Ub.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28e: iastore
      // 28f: dup
      // 290: bipush 5
      // 291: sipush 23637
      // 294: ldc2_w 2406433118365384990
      // 297: lload 1
      // 298: lxor
      // 299: invokedynamic c (IJ)I bsm=a/Ub.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29e: iastore
      // 29f: invokestatic a/N9.N ([I)La/N9;
      // 2a2: invokespecial a/ri.<init> (La/bZ;La/N9;)V
      // 2a5: invokevirtual a/ri.a ()La/ri;
      // 2a8: putfield a/Ub.R La/ri;
      // 2ab: astore 3
      // 2ac: aload 3
      // 2ad: ifnull 2e1
      // 2b0: ldc2_w 519446525431539879
      // 2b3: lload 1
      // 2b4: invokedynamic v (JJ)Z bsm=a/Ub.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b9: ifeq 2d7
      // 2bc: goto 2c9
      // 2bf: ldc2_w 519464203264781029
      // 2c2: lload 1
      // 2c3: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ub.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c8: athrow
      // 2c9: bipush 0
      // 2ca: goto 2d8
      // 2cd: ldc2_w 519464203264781029
      // 2d0: lload 1
      // 2d1: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ub.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d6: athrow
      // 2d7: bipush 1
      // 2d8: ldc2_w 519586190174555403
      // 2db: lload 1
      // 2dc: invokedynamic v (ZJJ)V bsm=a/Ub.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e1: return
      // try (312 -> 318): 319 a/Pl
      // try (314 -> 325): 325 a/Pl
   }

   protected void O(cO param1, @Nullable z1 param2, boolean param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Ub.b J
      // 03: ldc2_w 63861414015670
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w -9189489641339141366
      // 0c: lload 4
      // 0e: invokedynamic v (JJ)[I bsm=a/Ub.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: aload 1
      // 14: getfield a/cO.V La/L2;
      // 17: invokevirtual a/L2.V ()Ljava/lang/Object;
      // 1a: checkcast a/Kb
      // 1d: astore 7
      // 1f: astore 6
      // 21: aload 1
      // 22: getfield a/cO.a La/HO;
      // 25: aload 0
      // 26: getfield a/Ub.c La/ri;
      // 29: invokevirtual a/ri.P ()Z
      // 2c: aload 6
      // 2e: ifnonnull 5d
      // 31: invokevirtual a/HO.B (Z)V
      // 34: aload 1
      // 35: getfield a/cO.c La/HO;
      // 38: aload 7
      // 3a: invokevirtual a/Kb.B ()La/sh;
      // 3d: ifnull 60
      // 40: goto 4e
      // 43: ldc2_w -9189365807053378136
      // 46: lload 4
      // 48: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ub.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: bipush 1
      // 4f: goto 5d
      // 52: ldc2_w -9189365807053378136
      // 55: lload 4
      // 57: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ub.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: goto 61
      // 60: bipush 0
      // 61: invokevirtual a/HO.B (Z)V
      // 64: aload 1
      // 65: getfield a/cO.W La/HO;
      // 68: aload 7
      // 6a: invokevirtual a/Kb.h ()Z
      // 6d: invokevirtual a/HO.B (Z)V
      // 70: aload 1
      // 71: getfield a/cO.X La/Lu;
      // 74: aload 7
      // 76: invokevirtual a/Kb.C ()I
      // 79: invokevirtual a/Lu.r (I)V
      // 7c: aload 1
      // 7d: aload 7
      // 7f: invokevirtual a/Kb.c ()Z
      // 82: aload 6
      // 84: ifnonnull be
      // 87: ifne bd
      // 8a: goto 98
      // 8d: ldc2_w -9189365807053378136
      // 90: lload 4
      // 92: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ub.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: athrow
      // 98: iload 3
      // 99: aload 6
      // 9b: ifnonnull be
      // 9e: goto ac
      // a1: ldc2_w -9189365807053378136
      // a4: lload 4
      // a6: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ub.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab: athrow
      // ac: ifeq c1
      // af: goto bd
      // b2: ldc2_w -9189365807053378136
      // b5: lload 4
      // b7: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ub.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc: athrow
      // bd: bipush 1
      // be: goto c2
      // c1: bipush 0
      // c2: invokevirtual a/cO.J (Z)V
      // c5: return
      // try (13 -> 26): 27 a/Pl
      // try (20 -> 32): 33 a/Pl
      // try (39 -> 56): 57 a/Pl
      // try (55 -> 64): 65 a/Pl
      // try (61 -> 70): 71 a/Pl
   }

   static {
      d();
      long var11 = b ^ 92542654936005L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal("-\u0082ß\u0011ök>ÜªÂ$f Hiy".getBytes("ISO-8859-1"));
      String var22 = a(var15).intern();
      int var10001 = -1;
      d = var22;
      i = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[28];
      int var3 = 0;
      String var4 = "\u009cî0\u0087\u0093ZÎµµO `à+\u0016g±.)Ø\u008f`sQ\u009f\u0086§=ò«\u009f\u0086h)aFë$¯©\u001e\u0016\u00134\u0014Uô»\u009e]\u0015¦K:EÌ\u0095\u0018\u000bËÓ=1\u0082üu.âÁC¹u\u009a\rIö\u0002èãÉÑãÜTDór;ûy8Å\u000en\u00150\u0006!ôÓ\u0099·´©V\u001d\u0093\be`\u0092©ñ\u008cã{Åí(\u0080¨=\u0019Ë)´Jà\u0017¼¦04\\Ä®\u0089\u001c\u000bA\\^?5º\u008db=úÝÝó\fñ\u0087\u0091Ð>ÑÎX\u000e\u0015°ãÂ\rýË*\u0099ô0¨Ê\u001f[{§\b3D\u009a \u0002\u001b\u0087°Ä\n\u008bL\u0095D#»ú_ã$ò§Ý\u0002ñ¶¯¡";
      int var5 = "\u009cî0\u0087\u0093ZÎµµO `à+\u0016g±.)Ø\u008f`sQ\u009f\u0086§=ò«\u009f\u0086h)aFë$¯©\u001e\u0016\u00134\u0014Uô»\u009e]\u0015¦K:EÌ\u0095\u0018\u000bËÓ=1\u0082üu.âÁC¹u\u009a\rIö\u0002èãÉÑãÜTDór;ûy8Å\u000en\u00150\u0006!ôÓ\u0099·´©V\u001d\u0093\be`\u0092©ñ\u008cã{Åí(\u0080¨=\u0019Ë)´Jà\u0017¼¦04\\Ä®\u0089\u001c\u000bA\\^?5º\u008db=úÝÝó\fñ\u0087\u0091Ð>ÑÎX\u000e\u0015°ãÂ\rýË*\u0099ô0¨Ê\u001f[{§\b3D\u009a \u0002\u001b\u0087°Ä\n\u008bL\u0095D#»ú_ã$ò§Ý\u0002ñ¶¯¡"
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
                     e = var6;
                     f = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var18[var10001] = var29;
                  if (var2 < var5) {
                     continue label29;
                  }

                  var4 = "èa\u008bäÑ³\u009bÖ|8¶E\u0017\u0090ÍÌ";
                  var5 = "èa\u008bäÑ³\u009bÖ|8¶E\u0017\u0090ÍÌ".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 23153;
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
      long var5 = e[var3];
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
         throw new RuntimeException("a/Ub", var15);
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
         throw new RuntimeException("a/Ub" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      }

      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 45;
         case 1 -> 59;
         case 2 -> 38;
         case 3 -> 10;
         case 4 -> 62;
         case 5 -> 32;
         case 6 -> 17;
         case 7 -> 31;
         case 8 -> 26;
         case 9 -> 15;
         case 10 -> 49;
         case 11 -> 50;
         case 12 -> 57;
         case 13 -> 24;
         case 14 -> 47;
         case 15 -> 4;
         case 16 -> 6;
         case 17 -> 61;
         case 18 -> 35;
         case 19 -> 19;
         case 20 -> 5;
         case 21 -> 1;
         case 22 -> 37;
         case 23 -> 54;
         case 24 -> 7;
         case 25 -> 52;
         case 26 -> 13;
         case 27 -> 9;
         case 28 -> 48;
         case 29 -> 63;
         case 30 -> 14;
         case 31 -> 20;
         case 32 -> 21;
         case 33 -> 55;
         case 34 -> 43;
         case 35 -> 41;
         case 36 -> 28;
         case 37 -> 29;
         case 38 -> 12;
         case 39 -> 39;
         case 40 -> 58;
         case 41 -> 56;
         case 42 -> 60;
         case 43 -> 30;
         case 44 -> 3;
         case 45 -> 27;
         case 46 -> 23;
         case 47 -> 11;
         case 48 -> 44;
         case 49 -> 40;
         case 50 -> 34;
         case 51 -> 2;
         case 52 -> 18;
         case 53 -> 22;
         case 54 -> 33;
         case 55 -> 0;
         case 56 -> 36;
         case 57 -> 8;
         case 58 -> 51;
         case 59 -> 16;
         case 60 -> 42;
         case 61 -> 25;
         case 62 -> 53;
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

      k[var4] = new String(var13);
      return var4;
   }

   private static void d() {
      j[0] = "^|(W";
      j[1] = boolean.class;
      k[1] = "java/lang/Boolean";
      j[2] = void.class;
      k[2] = "java/lang/Void";
      j[3] = "\b\u0015\"G";
      j[4] = "\u0016j)]";
      j[5] = "+Q,h";
      j[6] = "\u0018\u001c";
      j[7] = "NT+z`\u0012E[:5\u0001\u001cNP>o";
      j[8] = "\u0012`q\b;9\u0010&xj\u0011\tM4pT7k\u0005gp\u001bX";
      j[9] = "fJ{)\u00171&]i<i?]\u000ehzV*=Uo)RC";
      j[10] = "\u001aUkD7<\u0018\u0013b&,\fE\u0001j\u0018;n\rRjWT5\u0003\u0002sE71\u0010\u0005y&";
      j[11] = "Ji8\r*S\u0012;|LM]p=~Z<VJ{z[04JxnD/\u000e\f|oHM";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4], false, Ub.class.getClassLoader());
            j[var4] = var5;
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            j[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  j[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(557240370332083L, 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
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
            j[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(557240370332083L, 0L);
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
                  j[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(557240370332083L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'z' && var8 != 208 && var8 != 237 && var8 != 'C') {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)j[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 212) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'v') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)j[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'z') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 208) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 237) {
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
         throw new RuntimeException("a/Ub" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
