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

public class qU extends OB {
   static final float _y = 16.0F;
   private static final float _2 = 5.0F;
   private static final float _n = 1.0F;
   public final Mk _e;
   public final MW<od> _H;
   public final fL _k;
   public final fz _c;
   private final G4 _Z;
   private final G4 _v;
   private @Nullable Po _X;
   private @Nullable Is _B;
   private @Nullable Is _O;
   private @Nullable Is _R;
   private @Nullable Is _C;
   private @Nullable Is _o;
   private @Nullable Is _r;
   private @Nullable od _P;
   private static final long ab = odd.MU(MethodHandles.lookup().lookupClass());
   private static final long[] bb;
   private static final ConcurrentMap db;
   private static final Map eb = new HashMap(13);
   private static final Object[] gb = new Object[65];
   private static final String[] ib = new String[65];

   public qU() {
      long var1 = ab ^ 122309466941523L;
      super();
      this._e = new Mk(this, 0.0F, d<"m">(-6415234569440926018L, var1));
      this._H = new MW<>(this, d<"m">(-6414456592943965754L, var1), d<"m">(-6413214516770033357L, var1));
      this._k = new fL();
      this._c = new fz();
      this._Z = d<"u">(5.0, -6413190552892145135L, var1);
      this._v = d<"u">(6.0, -6413190552892145135L, var1);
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
      // 000: getstatic a/qU.ab J
      // 003: ldc2_w 49317286670166
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -6777141114747046922
      // 00b: lload 2
      // 00c: invokedynamic u (JJ)[I bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 0
      // 012: getfield a/qU._X La/Po;
      // 015: astore 5
      // 017: astore 4
      // 019: aload 5
      // 01b: aload 4
      // 01d: ifnonnull 03e
      // 020: ifnonnull 031
      // 023: goto 030
      // 026: ldc2_w -6774093089253126111
      // 029: lload 2
      // 02a: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: athrow
      // 030: return
      // 031: aload 0
      // 032: getfield a/qU._H La/MW;
      // 035: ldc2_w -6774667643560004783
      // 038: lload 2
      // 039: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: checkcast a/od
      // 041: astore 6
      // 043: aload 4
      // 045: aload 0
      // 046: getfield a/qU._B La/Is;
      // 049: astore 7
      // 04b: ifnonnull 09d
      // 04e: aload 7
      // 050: ifnull 07f
      // 053: goto 060
      // 056: ldc2_w -6774093089253126111
      // 059: lload 2
      // 05a: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: athrow
      // 060: aload 6
      // 062: aload 0
      // 063: getfield a/qU._P La/od;
      // 066: ldc2_w -6775625813291481669
      // 069: lload 2
      // 06a: invokedynamic Ó (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: ifne 0a3
      // 072: goto 07f
      // 075: ldc2_w -6774093089253126111
      // 078: lload 2
      // 079: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: athrow
      // 07f: aload 5
      // 081: aload 6
      // 083: ldc2_w -6773753771112958796
      // 086: lload 2
      // 087: invokedynamic u (Ljava/lang/Object;JJ)La/Wi; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: ldc2_w -6774697673780610306
      // 08f: lload 2
      // 090: invokedynamic Ó (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: astore 7
      // 097: aload 0
      // 098: aload 7
      // 09a: putfield a/qU._B La/Is;
      // 09d: aload 0
      // 09e: aload 6
      // 0a0: putfield a/qU._P La/od;
      // 0a3: aload 0
      // 0a4: aload 4
      // 0a6: ifnonnull 199
      // 0a9: getfield a/qU._O La/Is;
      // 0ac: ifnonnull 198
      // 0af: goto 0bc
      // 0b2: ldc2_w -6774093089253126111
      // 0b5: lload 2
      // 0b6: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: athrow
      // 0bc: aload 0
      // 0bd: aload 5
      // 0bf: ldc2_w -6780902184124380262
      // 0c2: lload 2
      // 0c3: invokedynamic m (JJ)La/od; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: ldc2_w -6780902184124380262
      // 0cb: lload 2
      // 0cc: invokedynamic m (JJ)La/od; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: ldc2_w -6774435002522265001
      // 0d4: lload 2
      // 0d5: invokedynamic u (Ljava/lang/Object;Ljava/lang/Object;JJ)La/MU; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: ldc2_w -6773556433825618090
      // 0dd: lload 2
      // 0de: invokedynamic u (Ljava/lang/Object;JJ)La/ny; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: ldc2_w -6774697673780610306
      // 0e6: lload 2
      // 0e7: invokedynamic Ó (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: putfield a/qU._O La/Is;
      // 0ef: aload 0
      // 0f0: aload 5
      // 0f2: ldc2_w -6775045022009255728
      // 0f5: lload 2
      // 0f6: invokedynamic m (JJ)La/od; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: ldc2_w -6773753771112958796
      // 0fe: lload 2
      // 0ff: invokedynamic u (Ljava/lang/Object;JJ)La/Wi; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: ldc2_w -6774697673780610306
      // 107: lload 2
      // 108: invokedynamic Ó (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: putfield a/qU._R La/Is;
      // 110: aload 0
      // 111: aload 5
      // 113: ldc2_w -6773969843727655229
      // 116: lload 2
      // 117: invokedynamic m (JJ)La/od; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: ldc2_w -6773753771112958796
      // 11f: lload 2
      // 120: invokedynamic u (Ljava/lang/Object;JJ)La/Wi; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: ldc2_w -6774697673780610306
      // 128: lload 2
      // 129: invokedynamic Ó (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: putfield a/qU._C La/Is;
      // 131: aload 0
      // 132: aload 5
      // 134: ldc2_w -6775045022009255728
      // 137: lload 2
      // 138: invokedynamic m (JJ)La/od; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: ldc2_w 127.5
      // 140: ldc2_w -6774757228671815705
      // 143: lload 2
      // 144: invokedynamic Ó (Ljava/lang/Object;DJJ)La/od; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: ldc2_w -6773753771112958796
      // 14c: lload 2
      // 14d: invokedynamic u (Ljava/lang/Object;JJ)La/Wi; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: ldc2_w -6774697673780610306
      // 155: lload 2
      // 156: invokedynamic Ó (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: putfield a/qU._o La/Is;
      // 15e: aload 0
      // 15f: aload 5
      // 161: ldc2_w -6773969843727655229
      // 164: lload 2
      // 165: invokedynamic m (JJ)La/od; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: ldc2_w 127.5
      // 16d: ldc2_w -6774757228671815705
      // 170: lload 2
      // 171: invokedynamic Ó (Ljava/lang/Object;DJJ)La/od; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: ldc2_w -6773753771112958796
      // 179: lload 2
      // 17a: invokedynamic u (Ljava/lang/Object;JJ)La/Wi; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: ldc2_w -6774697673780610306
      // 182: lload 2
      // 183: invokedynamic Ó (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: putfield a/qU._r La/Is;
      // 18b: goto 198
      // 18e: ldc2_w -6774093089253126111
      // 191: lload 2
      // 192: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: athrow
      // 198: aload 0
      // 199: ldc2_w -6773628797158553881
      // 19c: lload 2
      // 19d: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: fstore 8
      // 1a4: aload 0
      // 1a5: ldc2_w -6774610102292066142
      // 1a8: lload 2
      // 1a9: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: fstore 9
      // 1b0: aload 0
      // 1b1: ldc2_w -6774368671222483467
      // 1b4: lload 2
      // 1b5: invokedynamic Ó (Ljava/lang/Object;JJ)I bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: aload 4
      // 1bc: ifnonnull 1f0
      // 1bf: ldc2_w -6773774091838460628
      // 1c2: lload 2
      // 1c3: invokedynamic m (JJ)La/CD; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: ldc2_w -6774240273973192316
      // 1cb: lload 2
      // 1cc: invokedynamic Ó (Ljava/lang/Object;JJ)I bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: iand
      // 1d2: ifeq 1f3
      // 1d5: goto 1e2
      // 1d8: ldc2_w -6774093089253126111
      // 1db: lload 2
      // 1dc: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: athrow
      // 1e2: bipush 1
      // 1e3: goto 1f0
      // 1e6: ldc2_w -6774093089253126111
      // 1e9: lload 2
      // 1ea: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: athrow
      // 1f0: goto 1f4
      // 1f3: bipush 0
      // 1f4: istore 10
      // 1f6: aload 6
      // 1f8: ldc2_w -6774268552532028758
      // 1fb: lload 2
      // 1fc: invokedynamic Ó (Ljava/lang/Object;JJ)D bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: ldc2_w 0.2126
      // 204: dmul
      // 205: aload 6
      // 207: ldc2_w -6774531883565393759
      // 20a: lload 2
      // 20b: invokedynamic Ó (Ljava/lang/Object;JJ)D bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 210: ldc2_w 0.7152
      // 213: dmul
      // 214: dadd
      // 215: aload 6
      // 217: ldc2_w -6773865543277867559
      // 21a: lload 2
      // 21b: invokedynamic Ó (Ljava/lang/Object;JJ)D bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 220: ldc2_w 0.0722
      // 223: dmul
      // 224: dadd
      // 225: dstore 11
      // 227: dload 11
      // 229: ldc2_w 0.5
      // 22c: dcmpl
      // 22d: dup
      // 22e: istore 14
      // 230: aload 4
      // 232: ifnonnull 279
      // 235: ifle 25c
      // 238: goto 245
      // 23b: ldc2_w -6774093089253126111
      // 23e: lload 2
      // 23f: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: athrow
      // 245: iload 14
      // 247: sipush 14623
      // 24a: ldc2_w 2753652347233643437
      // 24d: lload 2
      // 24e: lxor
      // 24f: invokedynamic o (IJ)I bsm=a/qU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: ixor
      // 255: istore 15
      // 257: aload 4
      // 259: ifnull 3bd
      // 25c: iload 14
      // 25e: sipush 27338
      // 261: ldc2_w 1386460801002698875
      // 264: lload 2
      // 265: lxor
      // 266: invokedynamic o (IJ)I bsm=a/qU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26b: ixor
      // 26c: goto 279
      // 26f: ldc2_w -6774093089253126111
      // 272: lload 2
      // 273: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 278: athrow
      // 279: istore 15
      // 27b: aload 4
      // 27d: ifnull 3bd
      // 280: iload 10
      // 282: dup
      // 283: aload 4
      // 285: ifnonnull 2cd
      // 288: goto 295
      // 28b: ldc2_w -6774093089253126111
      // 28e: lload 2
      // 28f: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 294: athrow
      // 295: istore 14
      // 297: ifeq 2b1
      // 29a: iload 14
      // 29c: sipush 30178
      // 29f: ldc2_w 2337842894076274514
      // 2a2: lload 2
      // 2a3: lxor
      // 2a4: invokedynamic o (IJ)I bsm=a/qU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a9: ixor
      // 2aa: istore 15
      // 2ac: aload 4
      // 2ae: ifnull 3bd
      // 2b1: iload 14
      // 2b3: sipush 2896
      // 2b6: ldc2_w 2079335425589680615
      // 2b9: lload 2
      // 2ba: lxor
      // 2bb: invokedynamic o (IJ)I bsm=a/qU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c0: goto 2cd
      // 2c3: ldc2_w -6774093089253126111
      // 2c6: lload 2
      // 2c7: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cc: athrow
      // 2cd: ixor
      // 2ce: istore 15
      // 2d0: aload 4
      // 2d2: ifnull 3bd
      // 2d5: aload 0
      // 2d6: getfield a/qU._R La/Is;
      // 2d9: goto 340
      // 2dc: ldc2_w -6774093089253126111
      // 2df: lload 2
      // 2e0: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e5: athrow
      // 2e6: aload 0
      // 2e7: getfield a/qU._o La/Is;
      // 2ea: goto 340
      // 2ed: iload 10
      // 2ef: dup
      // 2f0: aload 4
      // 2f2: ifnonnull 32d
      // 2f5: istore 14
      // 2f7: ifeq 311
      // 2fa: iload 14
      // 2fc: sipush 13556
      // 2ff: ldc2_w 5092769719864075847
      // 302: lload 2
      // 303: lxor
      // 304: invokedynamic o (IJ)I bsm=a/qU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 309: ixor
      // 30a: istore 15
      // 30c: aload 4
      // 30e: ifnull 3bd
      // 311: iload 14
      // 313: sipush 15862
      // 316: ldc2_w 5915949846584799040
      // 319: lload 2
      // 31a: lxor
      // 31b: invokedynamic o (IJ)I bsm=a/qU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 320: goto 32d
      // 323: ldc2_w -6774093089253126111
      // 326: lload 2
      // 327: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32c: athrow
      // 32d: ixor
      // 32e: istore 15
      // 330: aload 4
      // 332: ifnull 3bd
      // 335: aload 0
      // 336: getfield a/qU._C La/Is;
      // 339: goto 340
      // 33c: aload 0
      // 33d: getfield a/qU._r La/Is;
      // 340: astore 13
      // 342: aload 4
      // 344: ifnonnull 3bc
      // 347: aload 6
      // 349: ldc2_w -6775433857330900657
      // 34c: lload 2
      // 34d: invokedynamic Ó (Ljava/lang/Object;JJ)D bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 352: dconst_1
      // 353: dcmpg
      // 354: ifge 389
      // 357: goto 364
      // 35a: ldc2_w -6774093089253126111
      // 35d: lload 2
      // 35e: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 363: athrow
      // 364: aload 1
      // 365: fconst_0
      // 366: fconst_0
      // 367: fload 8
      // 369: fload 9
      // 36b: aload 0
      // 36c: getfield a/qU._Z La/G4;
      // 36f: aload 0
      // 370: getfield a/qU._O La/Is;
      // 373: ldc2_w -6775595090447732261
      // 376: lload 2
      // 377: invokedynamic Ó (Ljava/lang/Object;FFFFLjava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37c: goto 389
      // 37f: ldc2_w -6774093089253126111
      // 382: lload 2
      // 383: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 388: athrow
      // 389: aload 1
      // 38a: fconst_0
      // 38b: fconst_0
      // 38c: fload 8
      // 38e: fload 9
      // 390: aload 0
      // 391: getfield a/qU._Z La/G4;
      // 394: aload 7
      // 396: ldc2_w -6775595090447732261
      // 399: lload 2
      // 39a: invokedynamic Ó (Ljava/lang/Object;FFFFLjava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39f: aload 1
      // 3a0: ldc -1.0
      // 3a2: ldc -1.0
      // 3a4: fload 8
      // 3a6: fconst_2
      // 3a7: fadd
      // 3a8: fload 9
      // 3aa: fconst_2
      // 3ab: fadd
      // 3ac: aload 0
      // 3ad: getfield a/qU._v La/G4;
      // 3b0: fconst_1
      // 3b1: aload 13
      // 3b3: ldc2_w -6775306514714002616
      // 3b6: lload 2
      // 3b7: invokedynamic Ó (Ljava/lang/Object;FFFFLjava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bc: return
      // 3bd: iload 15
      // 3bf: iload 14
      // 3c1: ixor
      // 3c2: sipush 15862
      // 3c5: ldc2_w 5915949846584799040
      // 3c8: lload 2
      // 3c9: lxor
      // 3ca: invokedynamic o (IJ)I bsm=a/qU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cf: ixor
      // 3d0: tableswitch 40 0 5 -148 -234 -336 -251 -155 -227
      // 3f8: aconst_null
      // 3f9: athrow
      // try (11 -> 15): 16 a/Pl
      // try (32 -> 35): 36 a/Pl
      // try (33 -> 47): 48 a/Pl
      // try (67 -> 72): 73 a/Pl
      // try (70 -> 151): 152 a/Pl
      // try (166 -> 180): 181 a/Pl
      // try (172 -> 186): 187 a/Pl
      // try (220 -> 223): 224 a/Pl
      // try (236 -> 245): 246 a/Pl
      // try (251 -> 257): 258 a/Pl
      // try (272 -> 280): 281 a/Pl
      // try (287 -> 292): 292 a/Pl
      // try (313 -> 321): 322 a/Pl
      // try (336 -> 345): 346 a/Pl
      // try (338 -> 362): 363 a/Pl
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
      // 00: getstatic a/qU.ab J
      // 03: ldc2_w 72800556480865
      // 06: lxor
      // 07: lstore 5
      // 09: ldc2_w 4018808444031739329
      // 0c: lload 5
      // 0e: invokedynamic u (JJ)[I bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 7
      // 15: aload 0
      // 16: aload 7
      // 18: ifnonnull 4b
      // 1b: getfield a/qU._X La/Po;
      // 1e: aload 4
      // 20: if_acmpeq 4f
      // 23: goto 31
      // 26: ldc2_w 4020299213168903702
      // 29: lload 5
      // 2b: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: athrow
      // 31: aload 0
      // 32: aload 4
      // 34: putfield a/qU._X La/Po;
      // 37: aload 0
      // 38: aconst_null
      // 39: putfield a/qU._B La/Is;
      // 3c: aload 0
      // 3d: goto 4b
      // 40: ldc2_w 4020299213168903702
      // 43: lload 5
      // 45: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: aconst_null
      // 4c: putfield a/qU._O La/Is;
      // 4f: return
      // try (8 -> 14): 15 a/Pl
      // try (11 -> 26): 27 a/Pl
   }

   @Override
   protected void I(float var1, float var2, float var3, float var4) {
      long var5 = ab ^ 8950425078967L;
      d<"Ó">(this, Math.clamp(16.0F, var1, var2), Math.clamp(16.0F, var3, var4), -9071255503607029042L, var5);
   }

   @Override
   protected void M(CFK param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/qU.ab J
      // 03: ldc2_w 89510753443530
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 5795780474408092266
      // 0b: lload 2
      // 0c: invokedynamic u (JJ)[I bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 1
      // 14: aload 4
      // 16: ifnonnull 49
      // 19: ldc2_w 5795826786283887299
      // 1c: lload 2
      // 1d: invokedynamic Ó (Ljava/lang/Object;JJ)La/n8; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: ldc2_w 5792703616124934534
      // 25: lload 2
      // 26: invokedynamic m (JJ)La/n8; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: if_acmpne e2
      // 2e: goto 3b
      // 31: ldc2_w 5792169580429337021
      // 34: lload 2
      // 35: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: aload 1
      // 3c: goto 49
      // 3f: ldc2_w 5792169580429337021
      // 42: lload 2
      // 43: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: aload 4
      // 4b: ifnonnull 7e
      // 4e: ldc2_w 5793299466580678311
      // 51: lload 2
      // 52: invokedynamic Ó (Ljava/lang/Object;JJ)La/tI; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: ldc2_w 5793348702555849244
      // 5a: lload 2
      // 5b: invokedynamic m (JJ)La/tI; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: if_acmpne e2
      // 63: goto 70
      // 66: ldc2_w 5792169580429337021
      // 69: lload 2
      // 6a: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: aload 1
      // 71: goto 7e
      // 74: ldc2_w 5792169580429337021
      // 77: lload 2
      // 78: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: athrow
      // 7e: ldc2_w 5793227396661768421
      // 81: lload 2
      // 82: invokedynamic Ó (Ljava/lang/Object;JJ)La/fS; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: ldc2_w 5793016285572551914
      // 8a: lload 2
      // 8b: invokedynamic m (JJ)La/fS; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: if_acmpne e2
      // 93: aload 0
      // 94: ldc2_w 5793147744856058270
      // 97: lload 2
      // 98: invokedynamic Ó (Ljava/lang/Object;JJ)La/OB; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d: astore 6
      // 9f: aload 6
      // a1: aload 4
      // a3: ifnonnull c8
      // a6: instanceof a/qw
      // a9: ifeq e2
      // ac: goto b9
      // af: ldc2_w 5792169580429337021
      // b2: lload 2
      // b3: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b8: athrow
      // b9: aload 6
      // bb: goto c8
      // be: ldc2_w 5792169580429337021
      // c1: lload 2
      // c2: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c7: athrow
      // c8: checkcast a/qw
      // cb: astore 5
      // cd: aload 5
      // cf: aload 0
      // d0: bipush 1
      // d1: anewarray 266
      // d4: dup_x1
      // d5: swap
      // d6: bipush 0
      // d7: swap
      // d8: aastore
      // d9: ldc2_w 5792655737533969378
      // dc: lload 2
      // dd: invokedynamic Ó (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qU.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e2: return
      // try (8 -> 18): 19 a/Pl
      // try (11 -> 24): 25 a/Pl
      // try (29 -> 38): 39 a/Pl
      // try (31 -> 44): 45 a/Pl
      // try (61 -> 66): 67 a/Pl
      // try (64 -> 72): 73 a/Pl
   }

   @Override
   protected int W() {
      return 0;
   }

   static {
      c();
      long var0 = ab ^ 27818066638460L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[6];
      int var5 = 0;
      String var6 = "\u0013Í×a\u000bù\u001fLnøñ¬:÷\"c87.\u0083à\u009f£å4¿9\u0018Í¾2\u001f";
      int var7 = "\u0013Í×a\u000bù\u001fLnøñ¬:÷\"c87.\u0083à\u009f£å4¿9\u0018Í¾2\u001f".length();
      byte var4 = 0;

      label23:
      while (true) {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         long[] var14 = var8;
         var10001 = var5++;
         long var17 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var10 = var17;
            byte[] var12 = var2.doFinal(
               new byte[]{
                  (byte)(var10 >>> 56),
                  (byte)(var10 >>> 48),
                  (byte)(var10 >>> 40),
                  (byte)(var10 >>> 32),
                  (byte)(var10 >>> 24),
                  (byte)(var10 >>> 16),
                  (byte)(var10 >>> 8),
                  (byte)var10
               }
            );
            long var21 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var4 >= var7) {
                     bb = var8;
                     db = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "\u001e2\u0095\u00ad\u0086É\u0001»Í\u0014Ò{Í\u001eù\u008b";
                  var7 = "\u001e2\u0095\u00ad\u0086É\u0001»Í\u0014Ò{Í\u001eù\u008b".length();
                  var4 = 0;
            }

            byte var16 = var4;
            var4 += 8;
            var9 = var6.substring(var16, var4).getBytes("ISO-8859-1");
            var14 = var8;
            var10001 = var5++;
            var17 = (var9[0] & 255L) << 56
               | (var9[1] & 255L) << 48
               | (var9[2] & 255L) << 40
               | (var9[3] & 255L) << 32
               | (var9[4] & 255L) << 24
               | (var9[5] & 255L) << 16
               | (var9[6] & 255L) << 8
               | var9[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 13126;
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
         throw new RuntimeException("a/qU", var15);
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
         throw new RuntimeException("a/qU" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 28;
         case 1 -> 20;
         case 2 -> 17;
         case 3 -> 3;
         case 4 -> 46;
         case 5 -> 37;
         case 6 -> 57;
         case 7 -> 31;
         case 8 -> 41;
         case 9 -> 19;
         case 10 -> 40;
         case 11 -> 6;
         case 12 -> 39;
         case 13 -> 7;
         case 14 -> 43;
         case 15 -> 62;
         case 16 -> 45;
         case 17 -> 21;
         case 18 -> 16;
         case 19 -> 59;
         case 20 -> 2;
         case 21 -> 58;
         case 22 -> 36;
         case 23 -> 18;
         case 24 -> 34;
         case 25 -> 15;
         case 26 -> 26;
         case 27 -> 22;
         case 28 -> 49;
         case 29 -> 12;
         case 30 -> 30;
         case 31 -> 42;
         case 32 -> 8;
         case 33 -> 53;
         case 34 -> 48;
         case 35 -> 47;
         case 36 -> 61;
         case 37 -> 14;
         case 38 -> 9;
         case 39 -> 63;
         case 40 -> 13;
         case 41 -> 33;
         case 42 -> 4;
         case 43 -> 24;
         case 44 -> 51;
         case 45 -> 5;
         case 46 -> 56;
         case 47 -> 60;
         case 48 -> 38;
         case 49 -> 52;
         case 50 -> 32;
         case 51 -> 44;
         case 52 -> 10;
         case 53 -> 54;
         case 54 -> 55;
         case 55 -> 1;
         case 56 -> 50;
         case 57 -> 11;
         case 58 -> 35;
         case 59 -> 29;
         case 60 -> 23;
         case 61 -> 25;
         case 62 -> 27;
         default -> 0;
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
      gb[0] = "%v\b$";
      gb[1] = "\u0000\u0005";
      gb[2] = "x|Qr";
      gb[3] = "S7&W";
      gb[4] = "\u0005qPzG";
      gb[5] = "\u0010a4Y";
      gb[6] = "T6V\u0015";
      gb[7] = "\u000e!V%";
      gb[8] = ";\u0018\u0002E";
      gb[9] = "\u00019\u0010\u0006";
      gb[10] = "&\u001c\u0003|%hS<\bs4'22\u0003x0}F";
      gb[11] = void.class;
      ib[11] = "java/lang/Void";
      gb[12] = "I\u001am\u0016";
      gb[13] = "Od\u0004H";
      gb[14] = "z(\\J";
      gb[15] = "\u0005CV\f";
      gb[16] = "!V2\u001a";
      gb[17] = float.class;
      ib[17] = "java/lang/Float";
      gb[18] = "\u001cSFV";
      gb[19] = "Ef\u0016$";
      gb[20] = "Wmn1I{\\b\u007f~(uWi{$";
      gb[21] = boolean.class;
      ib[21] = "java/lang/Boolean";
      gb[22] = double.class;
      ib[22] = "java/lang/Double";
      gb[23] = int.class;
      ib[23] = "java/lang/Integer";
      gb[24] = "]r:R";
      gb[25] = "uUc4";
      gb[26] = "3w\u007ft";
      gb[27] = "Fg8E";
      gb[28] = "? 6!";
      gb[29] = "Zf\u0004!";
      gb[30] = ">\u0001eX\u00032!\u0003b98Xf\u0007hG\u0010#0\u0006=Dy";
      gb[31] = "\b'YH3,Q$\u0011\n\u0002J3u\u0011Kik^r\u0019\u000f=\u0017";
      gb[32] = "v\u001aYT Zv\u0004\u001dW\u001efO\t\u001dW{_p\rF\u0004 '$XK^f\u0018 \u0003\u0018\u0005\u001e\u0017&]IVc\u0016%R@;";
      gb[33] = "C8\u0017.< Ng]0F\u0016)mSp-9BiQ+9G";
      gb[34] = "V$wt%n\fpqpE~5.uy#sHt!\u007f'";
      gb[35] = "5\u001fR\"n<5\u0001\u0016!P(\f]\u00172(9o\\\u00113.A6\\S5(\"7ZR3P";
      gb[36] = "#\u0014\u0000kH)\"\u0007\tiy[\u0012JUu\u0013jy\nGb\u0015\u0014\"\u0016\\z\u0007\u007fb\u0004K|yu)\u001dT\u007f\u0004h`AZ\u0010";
      gb[37] = "\u0018NG[\u0010+X\\P]n!t\"L]S=\u0018PZS\u0014q(";
      gb[38] = "_\u001c+\u001dGI\u001f\u000e<\u001b9C5p \u001b\u0004__\u00026\u0015C\u0013o";
      gb[39] = "&f\u0016\u001a3(&xR\u0019\r\f\u001fqVNf+tuT\u0015rU";
      gb[40] = "G|8<3\u0015Fo1>\u0002dvrp~:B\u0019*j-m(\u0014o:wm\u0014\u000e~m)\u0002";
      gb[41] = "=(\t|%\"=6M\u007f\u001b\u0007\u0004;M\u007f~';?\u0016,%_";
      gb[42] = "r\f\n>tfr\u0011\u001d.KcLMK-,a4\b\u001d\"u\u000f|\u001bH/&r}\u0018G&K";
      gb[43] = "kC\u001a\bf\u000blK^\\\u001a\rP\u0000[Zq\u001a=\u0007S\u001e%";
      gb[44] = "p~\u007f3Ed0lh5;n!\u0012t5\u0006rp`b;A>@";
      gb[45] = "N\f\u0000V\u0004I\u000e\u001e\u0017Pz~~P\tY\u0010\\\u0015\u0010\u001bN\u0016";
      gb[46] = "ca-pK<br$rzzR?xn\u0010\u007f9\u007fjy\u0016\u0001;>j:\u001ap=5{bz";
      gb[47] = "A\u0016yv\u000bVLI3hq|+F9i\u0014KLKf#\n";
      gb[48] = "v8tl\u001a\u0002g<ck&e\u001cn)bCF#jr1\u0018>w?\u007fk^\u0001sd,0&U&ivv\u0019Q}:-\u000eM\u0004p`k1I_#;\u0013eWS ?.t\u001bWx\u0005x4J[d:|o\u0019\u0000\u001cij\u007f\u001aGq}/?V>,l,`KC-o#i&";
      gb[49] = "pv\u0001\u0010o(phE\u0013Q\fI2\u001c\u0006,j'e\u0013\u001e6U";
      gb[50] = "sL`\u000b\rL*O(I<,H\u0018:N_\u001b0XaRYw";
      gb[51] = "Z&\u001blb/\u0003%S.SRaq\u0014f1\u007f\u000f6Ynj\u0014";
      gb[52] = "Dd)fM3U`>aqU.2th\u0014w\u00116/;O\u000fEc\"a\t0A8q:qd\u00145+|N`Ofp\u0004\u001a5B<6;\u001en\u0011gNo\u0000b\u0012cs~LfJY\"}\u00003W468@\u007f.i';\u001fbSh$4\u0016\u000f";
      gb[53] = "-V\u001f[xwmD\b]\u0006qdG\u0013U}\u001cp\u0002\u0010NffaK\nT\u0006r&U\u0005Rh#|]\u00101";
      gb[54] = "<OW'\"N|]@!\\DS#\\!aX<QJ/&\u0014\f";
      gb[55] = ".\u0010(#3!nK4%_\u001cT'\f\r\b\u001d^4\u000b@b3l\u0019;8\"hp\u001f";
      gb[56] = "@erSh\u0001]siQ\u0012\u001e/cz\u0003*\r@;`P}gCzz\u0006k\nW?:J\u0012";
      gb[57] = "F\u000eC*za\u0006\u001cT,\u0004ov\fJ}y:\u0004\u001aD:5\nF\u000eC*za\u0006\u001cT,\u0004";
      gb[58] = "$N1\u0019\u0019Q$Pu\u001a'W\u001d]u\u001aBT\"Y.I\u0019,";
      gb[59] = "Kx\"WhzLe4\u001d\u0002h*iuL}aPx<Vg\u0001";
      gb[60] = "mf6c\u001c6*+>8w6Sg91\u00153= t9N";
      gb[61] = "\tSj{+sIA}}UI9\u000fct?fROqc9";
      gb[62] = "r:4e\u0018q(n2axL\u001106h\u001elljbn\u001a";
      gb[63] = "\u001bsI]\u0002}\n?M\u00058#plH\\Ep\u0002zF\u001b\t@\u001bsI]\u0002}\n?M\u00058";
      gb[64] = "\u0007PluY)GB{s'\u00067\fezM<\\LwmK";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = gb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(ib[var4], false, qU.class.getClassLoader());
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
            var12 = f(1422772130870554L, 0L);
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
            var23 = f(1422772130870554L, 0L);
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
            var23 = f(1422772130870554L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 't' && var8 != 239 && var8 != 'm' && var8 != 241) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)gb[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 211) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'u') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)gb[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 't') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 239) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'm') {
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
         throw new RuntimeException("a/qU" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
