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

public class xo extends xk {
   private final bA b;
   private final bN N;
   private final Ab U;
   private static long a;
   private static long[] g;
   private static ConcurrentMap h;
   private static Map i;
   private static Object[] l;
   private static String[] n;

   public xo() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/xo.a J
      // 003: ldc2_w 135591366211840
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: sipush 15594
      // 00c: ldc2_w 2047941168891505186
      // 00f: lload 1
      // 010: lxor
      // 011: invokedynamic e (IJ)I bsm=a/xo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 016: newarray 10
      // 018: dup
      // 019: bipush 0
      // 01a: sipush 27451
      // 01d: ldc2_w 2632457110351740405
      // 020: lload 1
      // 021: lxor
      // 022: invokedynamic e (IJ)I bsm=a/xo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: iastore
      // 028: dup
      // 029: bipush 1
      // 02a: sipush 10580
      // 02d: ldc2_w 3883264077825654687
      // 030: lload 1
      // 031: lxor
      // 032: invokedynamic e (IJ)I bsm=a/xo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: iastore
      // 038: dup
      // 039: bipush 2
      // 03a: sipush 12761
      // 03d: ldc2_w 1445508424724195098
      // 040: lload 1
      // 041: lxor
      // 042: invokedynamic e (IJ)I bsm=a/xo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: iastore
      // 048: dup
      // 049: bipush 3
      // 04a: sipush 2779
      // 04d: ldc2_w 3973662068263656451
      // 050: lload 1
      // 051: lxor
      // 052: invokedynamic e (IJ)I bsm=a/xo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: iastore
      // 058: dup
      // 059: bipush 4
      // 05a: sipush 29707
      // 05d: ldc2_w 8786405076055417537
      // 060: lload 1
      // 061: lxor
      // 062: invokedynamic e (IJ)I bsm=a/xo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: iastore
      // 068: dup
      // 069: bipush 5
      // 06a: sipush 17418
      // 06d: ldc2_w 8657781084460307153
      // 070: lload 1
      // 071: lxor
      // 072: invokedynamic e (IJ)I bsm=a/xo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: iastore
      // 078: dup
      // 079: sipush 15064
      // 07c: ldc2_w 8905956084637412382
      // 07f: lload 1
      // 080: lxor
      // 081: invokedynamic e (IJ)I bsm=a/xo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: sipush 10580
      // 089: ldc2_w 3883264077825654687
      // 08c: lload 1
      // 08d: lxor
      // 08e: invokedynamic e (IJ)I bsm=a/xo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: iastore
      // 094: dup
      // 095: sipush 333
      // 098: ldc2_w 8948365801049626497
      // 09b: lload 1
      // 09c: lxor
      // 09d: invokedynamic e (IJ)I bsm=a/xo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: sipush 29707
      // 0a5: ldc2_w 8786405076055417537
      // 0a8: lload 1
      // 0a9: lxor
      // 0aa: invokedynamic e (IJ)I bsm=a/xo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: iastore
      // 0b0: dup
      // 0b1: sipush 32240
      // 0b4: ldc2_w 2021856844542995257
      // 0b7: lload 1
      // 0b8: lxor
      // 0b9: invokedynamic e (IJ)I bsm=a/xo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: sipush 32346
      // 0c1: ldc2_w 6394950656713549978
      // 0c4: lload 1
      // 0c5: lxor
      // 0c6: invokedynamic e (IJ)I bsm=a/xo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: iastore
      // 0cc: dup
      // 0cd: sipush 25069
      // 0d0: ldc2_w 5458913253315376947
      // 0d3: lload 1
      // 0d4: lxor
      // 0d5: invokedynamic e (IJ)I bsm=a/xo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: sipush 10580
      // 0dd: ldc2_w 3883264077825654687
      // 0e0: lload 1
      // 0e1: lxor
      // 0e2: invokedynamic e (IJ)I bsm=a/xo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: iastore
      // 0e8: dup
      // 0e9: sipush 29724
      // 0ec: ldc2_w 2330587337252135635
      // 0ef: lload 1
      // 0f0: lxor
      // 0f1: invokedynamic e (IJ)I bsm=a/xo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: sipush 17418
      // 0f9: ldc2_w 8657781084460307153
      // 0fc: lload 1
      // 0fd: lxor
      // 0fe: invokedynamic e (IJ)I bsm=a/xo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: iastore
      // 104: dup
      // 105: sipush 17477
      // 108: ldc2_w 2087053800853983873
      // 10b: lload 1
      // 10c: lxor
      // 10d: invokedynamic e (IJ)I bsm=a/xo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: sipush 5807
      // 115: ldc2_w 2076710444806766698
      // 118: lload 1
      // 119: lxor
      // 11a: invokedynamic e (IJ)I bsm=a/xo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: iastore
      // 120: dup
      // 121: sipush 19248
      // 124: ldc2_w 4455537739740306929
      // 127: lload 1
      // 128: lxor
      // 129: invokedynamic e (IJ)I bsm=a/xo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: sipush 21002
      // 131: ldc2_w 6847358555380597974
      // 134: lload 1
      // 135: lxor
      // 136: invokedynamic e (IJ)I bsm=a/xo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: iastore
      // 13c: dup
      // 13d: sipush 15555
      // 140: ldc2_w 3258934213872101914
      // 143: lload 1
      // 144: lxor
      // 145: invokedynamic e (IJ)I bsm=a/xo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: sipush 17394
      // 14d: ldc2_w 5324435231284188461
      // 150: lload 1
      // 151: lxor
      // 152: invokedynamic e (IJ)I bsm=a/xo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: iastore
      // 158: invokestatic a/N9.N ([I)La/N9;
      // 15b: invokespecial a/xk.<init> (La/N9;)V
      // 15e: aload 0
      // 15f: aload 0
      // 160: invokevirtual a/xo.I ()La/bA;
      // 163: putfield a/xo.b La/bA;
      // 166: aload 0
      // 167: new a/bN
      // 16a: dup
      // 16b: aload 0
      // 16c: sipush 17477
      // 16f: ldc2_w 2087053800853983873
      // 172: lload 1
      // 173: lxor
      // 174: invokedynamic e (IJ)I bsm=a/xo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: newarray 10
      // 17b: dup
      // 17c: bipush 0
      // 17d: sipush 702
      // 180: ldc2_w 6821236421650551929
      // 183: lload 1
      // 184: lxor
      // 185: invokedynamic e (IJ)I bsm=a/xo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: iastore
      // 18b: dup
      // 18c: bipush 1
      // 18d: sipush 21002
      // 190: ldc2_w 6847358555380597974
      // 193: lload 1
      // 194: lxor
      // 195: invokedynamic e (IJ)I bsm=a/xo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: iastore
      // 19b: dup
      // 19c: bipush 2
      // 19d: sipush 17394
      // 1a0: ldc2_w 5324435231284188461
      // 1a3: lload 1
      // 1a4: lxor
      // 1a5: invokedynamic e (IJ)I bsm=a/xo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: iastore
      // 1ab: dup
      // 1ac: bipush 3
      // 1ad: sipush 13148
      // 1b0: ldc2_w 2229683582663140753
      // 1b3: lload 1
      // 1b4: lxor
      // 1b5: invokedynamic e (IJ)I bsm=a/xo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: iastore
      // 1bb: dup
      // 1bc: bipush 4
      // 1bd: sipush 2779
      // 1c0: ldc2_w 3973662068263656451
      // 1c3: lload 1
      // 1c4: lxor
      // 1c5: invokedynamic e (IJ)I bsm=a/xo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ca: iastore
      // 1cb: dup
      // 1cc: bipush 5
      // 1cd: sipush 17418
      // 1d0: ldc2_w 8657781084460307153
      // 1d3: lload 1
      // 1d4: lxor
      // 1d5: invokedynamic e (IJ)I bsm=a/xo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: iastore
      // 1db: dup
      // 1dc: sipush 15064
      // 1df: ldc2_w 8905956084637412382
      // 1e2: lload 1
      // 1e3: lxor
      // 1e4: invokedynamic e (IJ)I bsm=a/xo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: sipush 29707
      // 1ec: ldc2_w 8786405076055417537
      // 1ef: lload 1
      // 1f0: lxor
      // 1f1: invokedynamic e (IJ)I bsm=a/xo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f6: iastore
      // 1f7: dup
      // 1f8: sipush 333
      // 1fb: ldc2_w 8948365801049626497
      // 1fe: lload 1
      // 1ff: lxor
      // 200: invokedynamic e (IJ)I bsm=a/xo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 205: sipush 11727
      // 208: ldc2_w 6706135451223112469
      // 20b: lload 1
      // 20c: lxor
      // 20d: invokedynamic e (IJ)I bsm=a/xo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 212: iastore
      // 213: dup
      // 214: sipush 32240
      // 217: ldc2_w 2021856844542995257
      // 21a: lload 1
      // 21b: lxor
      // 21c: invokedynamic e (IJ)I bsm=a/xo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: sipush 4841
      // 224: ldc2_w 3859536996470621227
      // 227: lload 1
      // 228: lxor
      // 229: invokedynamic e (IJ)I bsm=a/xo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22e: iastore
      // 22f: dup
      // 230: sipush 25069
      // 233: ldc2_w 5458913253315376947
      // 236: lload 1
      // 237: lxor
      // 238: invokedynamic e (IJ)I bsm=a/xo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23d: sipush 10580
      // 240: ldc2_w 3883264077825654687
      // 243: lload 1
      // 244: lxor
      // 245: invokedynamic e (IJ)I bsm=a/xo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24a: iastore
      // 24b: dup
      // 24c: sipush 29724
      // 24f: ldc2_w 2330587337252135635
      // 252: lload 1
      // 253: lxor
      // 254: invokedynamic e (IJ)I bsm=a/xo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 259: sipush 17418
      // 25c: ldc2_w 8657781084460307153
      // 25f: lload 1
      // 260: lxor
      // 261: invokedynamic e (IJ)I bsm=a/xo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 266: iastore
      // 267: ldc2_w -878783119821034045
      // 26a: lload 1
      // 26b: invokedynamic d (Ljava/lang/Object;JJ)La/N9; bsm=a/xo.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 270: invokespecial a/bN.<init> (La/xr;La/N9;)V
      // 273: dconst_1
      // 274: ldc2_w -878646833331607992
      // 277: lload 1
      // 278: invokedynamic á (Ljava/lang/Object;DJJ)La/bN; bsm=a/xo.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27d: ldc2_w 9.0
      // 280: ldc2_w -878469688960829985
      // 283: lload 1
      // 284: invokedynamic á (Ljava/lang/Object;DJJ)La/bN; bsm=a/xo.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 289: dconst_1
      // 28a: ldc2_w -879067046750627902
      // 28d: lload 1
      // 28e: invokedynamic á (Ljava/lang/Object;DJJ)La/bN; bsm=a/xo.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 293: dconst_1
      // 294: ldc2_w -879166402674231062
      // 297: lload 1
      // 298: invokedynamic á (Ljava/lang/Object;DJJ)La/bN; bsm=a/xo.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29d: putfield a/xo.N La/bN;
      // 2a0: ldc2_w -878598469709303884
      // 2a3: lload 1
      // 2a4: invokedynamic d (JJ)[I bsm=a/xo.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a9: aload 0
      // 2aa: new a/Ab
      // 2ad: dup
      // 2ae: aload 0
      // 2af: invokespecial a/Ab.<init> (La/xr;)V
      // 2b2: putfield a/xo.U La/Ab;
      // 2b5: astore 3
      // 2b6: aload 3
      // 2b7: ifnonnull 2eb
      // 2ba: ldc2_w -878514021926608366
      // 2bd: lload 1
      // 2be: invokedynamic d (JJ)Z bsm=a/xo.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c3: ifeq 2e1
      // 2c6: goto 2d3
      // 2c9: ldc2_w -879037363915928727
      // 2cc: lload 1
      // 2cd: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/xo.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d2: athrow
      // 2d3: bipush 0
      // 2d4: goto 2e2
      // 2d7: ldc2_w -879037363915928727
      // 2da: lload 1
      // 2db: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/xo.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e0: athrow
      // 2e1: bipush 1
      // 2e2: ldc2_w -878916995430422378
      // 2e5: lload 1
      // 2e6: invokedynamic d (ZJJ)V bsm=a/xo.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2eb: return
      // try (310 -> 316): 317 a/Pl
      // try (312 -> 323): 323 a/Pl
   }

   @Override
   public native C_ t(xC var1);

   @Generated
   public native bA b();

   @Generated
   public native bN K();

   @Generated
   public native Ab C();

   static {
      Loader.initClass(xo.class);
      _e58c0b99a9fcef05ff199d8652c56a60();
   }

   private static native Pl a(Pl var0);

   private static native int b(int var0, long var1);

   private static native int b(int var0, long var1, int var3, int var4, long var5);

   private static native int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native int i(long var0, long var2);

   private static native void d();

   private static native Class j(long var0, long var2);

   private static native Field e(Class var0, String var1, Class var2);

   private static native Field f(Class var0, String var1, Class var2);

   private static native Field k(long var0, long var2);

   private static native Method e(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method f(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method l(long var0, long var2);

   private static native MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite d(Lookup var0, String var1, MethodType var2);

   private static native void _e58c0b99a9fcef05ff199d8652c56a60();
}
