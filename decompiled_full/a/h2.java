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
import java.util.function.Predicate;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class h2 extends xC implements F5 {
   private final AQ S;
   private final AQ N;
   private final A5 D;
   private final AQ G;
   private final AG k;
   private final AG w;
   private final AQ u;
   private final X z;
   private CEs E;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] f;
   private static String[] g;

   public h2() {
      long var1 = a ^ 36425517035032L;
      super(eu.B(a<"p">(27223, 3440305828275224986L ^ var1), false, zO.c));
      int[] var10004 = new int[a<"p">(16432, 7012954192334859251L ^ var1)];
      var10004[0] = a<"p">(28430, 6447982164124566735L ^ var1);
      var10004[1] = a<"p">(23945, 8149827372379747932L ^ var1);
      var10004[2] = a<"p">(5437, 2288863906286534385L ^ var1);
      var10004[3] = a<"p">(27223, 3440305828275224986L ^ var1);
      var10004[4] = a<"p">(2396, 4746653462923272855L ^ var1);
      var10004[5] = a<"p">(18842, 8084722862703583809L ^ var1);
      var10004[a<"p">(2354, 642375578560488161L ^ var1)] = a<"p">(20552, 8542971983402974102L ^ var1);
      var10004[a<"p">(17340, 2872264431553128550L ^ var1)] = a<"p">(6071, 4845061529512377440L ^ var1);
      var10004[a<"p">(21076, 4410609078844701100L ^ var1)] = a<"p">(31056, 3301236080174895775L ^ var1);
      var10004[a<"p">(18690, 1883220658037695197L ^ var1)] = a<"p">(5397, 1213570187920998083L ^ var1);
      var10004[a<"p">(22541, 1575899517238588356L ^ var1)] = a<"p">(5397, 1213570187920998083L ^ var1);
      var10004[a<"p">(12168, 5382921611558732876L ^ var1)] = a<"p">(12871, 8895147165345995163L ^ var1);
      this.S = (AQ)b<"C">(new AQ(this, b<"í">(var10004, -6798935176950191944L, var1)), false, -6797002244904854339L, var1);
      var10004 = new int[a<"p">(16876, 7020155714358192678L ^ var1)];
      var10004[0] = a<"p">(28430, 6447982164124566735L ^ var1);
      var10004[1] = a<"p">(23945, 8149827372379747932L ^ var1);
      var10004[2] = a<"p">(5437, 2288863906286534385L ^ var1);
      var10004[3] = a<"p">(27223, 3440305828275224986L ^ var1);
      var10004[4] = a<"p">(2396, 4746653462923272855L ^ var1);
      var10004[5] = a<"p">(18842, 8084722862703583809L ^ var1);
      var10004[a<"p">(2354, 642375578560488161L ^ var1)] = a<"p">(20552, 8542971983402974102L ^ var1);
      var10004[a<"p">(17340, 2872264431553128550L ^ var1)] = a<"p">(20302, 4959899407707939980L ^ var1);
      var10004[a<"p">(21076, 4410609078844701100L ^ var1)] = a<"p">(2396, 4746653462923272855L ^ var1);
      var10004[a<"p">(18690, 1883220658037695197L ^ var1)] = a<"p">(26929, 5101875849038496459L ^ var1);
      var10004[a<"p">(22541, 1575899517238588356L ^ var1)] = a<"p">(18842, 8084722862703583809L ^ var1);
      var10004[a<"p">(12168, 5382921611558732876L ^ var1)] = a<"p">(5437, 2288863906286534385L ^ var1);
      var10004[a<"p">(16432, 7012954192334859251L ^ var1)] = a<"p">(5353, 555385682042879801L ^ var1);
      var10004[a<"p">(16305, 5061754072680846440L ^ var1)] = a<"p">(12871, 8895147165345995163L ^ var1);
      this.N = (AQ)b<"C">(new AQ(this, b<"í">(var10004, -6798935176950191944L, var1)), true, -6797002244904854339L, var1);
      var10004 = new int[a<"p">(18690, 1883220658037695197L ^ var1)];
      var10004[0] = a<"p">(1652, 5738597696975302065L ^ var1);
      var10004[1] = a<"p">(26929, 5101875849038496459L ^ var1);
      var10004[2] = a<"p">(7174, 818676282961557441L ^ var1);
      var10004[3] = a<"p">(26929, 5101875849038496459L ^ var1);
      var10004[4] = a<"p">(794, 5578502628666140882L ^ var1);
      var10004[5] = a<"p">(20552, 8542971983402974102L ^ var1);
      var10004[a<"p">(2354, 642375578560488161L ^ var1)] = a<"p">(20302, 4959899407707939980L ^ var1);
      var10004[a<"p">(17340, 2872264431553128550L ^ var1)] = a<"p">(532, 4847674249473878490L ^ var1);
      var10004[a<"p">(21076, 4410609078844701100L ^ var1)] = a<"p">(6503, 3688565422809772730L ^ var1);
      this.D = new A5(this, b<"í">(var10004, -6798935176950191944L, var1));
      var10004 = new int[a<"p">(25647, 8445208572407353302L ^ var1)];
      var10004[0] = a<"p">(31955, 2864219616518674216L ^ var1);
      var10004[1] = a<"p">(18842, 8084722862703583809L ^ var1);
      var10004[2] = a<"p">(5437, 2288863906286534385L ^ var1);
      var10004[3] = a<"p">(5353, 555385682042879801L ^ var1);
      var10004[4] = a<"p">(18842, 8084722862703583809L ^ var1);
      var10004[5] = a<"p">(2396, 4746653462923272855L ^ var1);
      var10004[a<"p">(2354, 642375578560488161L ^ var1)] = a<"p">(20552, 8542971983402974102L ^ var1);
      var10004[a<"p">(17340, 2872264431553128550L ^ var1)] = a<"p">(24812, 8305474694191614764L ^ var1);
      var10004[a<"p">(21076, 4410609078844701100L ^ var1)] = a<"p">(2396, 4746653462923272855L ^ var1);
      var10004[a<"p">(18690, 1883220658037695197L ^ var1)] = a<"p">(18842, 8084722862703583809L ^ var1);
      var10004[a<"p">(22541, 1575899517238588356L ^ var1)] = a<"p">(5353, 555385682042879801L ^ var1);
      var10004[a<"p">(12168, 5382921611558732876L ^ var1)] = a<"p">(26929, 5101875849038496459L ^ var1);
      var10004[a<"p">(16432, 7012954192334859251L ^ var1)] = a<"p">(20849, 85791366531627680L ^ var1);
      var10004[a<"p">(16305, 5061754072680846440L ^ var1)] = a<"p">(794, 5578502628666140882L ^ var1);
      var10004[a<"p">(16876, 7020155714358192678L ^ var1)] = a<"p">(26929, 5101875849038496459L ^ var1);
      var10004[a<"p">(1023, 6861919698619754535L ^ var1)] = a<"p">(27223, 3440305828275224986L ^ var1);
      var10004[a<"p">(28109, 4224589691875395123L ^ var1)] = a<"p">(5437, 2288863906286534385L ^ var1);
      this.G = (AQ)b<"C">(new AQ(this, b<"í">(var10004, -6798935176950191944L, var1)), false, -6797002244904854339L, var1);
      var10004 = new int[a<"p">(16305, 5061754072680846440L ^ var1)];
      var10004[0] = a<"p">(532, 4847674249473878490L ^ var1);
      var10004[1] = a<"p">(29358, 1540658576994769276L ^ var1);
      var10004[2] = a<"p">(794, 5578502628666140882L ^ var1);
      var10004[3] = a<"p">(5397, 1213570187920998083L ^ var1);
      var10004[4] = a<"p">(26929, 5101875849038496459L ^ var1);
      var10004[5] = a<"p">(5437, 2288863906286534385L ^ var1);
      var10004[a<"p">(2354, 642375578560488161L ^ var1)] = a<"p">(18842, 8084722862703583809L ^ var1);
      var10004[a<"p">(17340, 2872264431553128550L ^ var1)] = a<"p">(20552, 8542971983402974102L ^ var1);
      var10004[a<"p">(21076, 4410609078844701100L ^ var1)] = a<"p">(1107, 3040012164432392071L ^ var1);
      var10004[a<"p">(18690, 1883220658037695197L ^ var1)] = a<"p">(27223, 3440305828275224986L ^ var1);
      var10004[a<"p">(22541, 1575899517238588356L ^ var1)] = a<"p">(5397, 1213570187920998083L ^ var1);
      var10004[a<"p">(12168, 5382921611558732876L ^ var1)] = a<"p">(27223, 3440305828275224986L ^ var1);
      var10004[a<"p">(16432, 7012954192334859251L ^ var1)] = a<"p">(2396, 4746653462923272855L ^ var1);
      this.k = b<"C">(
         b<"C">(
            new AG(this, b<"í">(var10004, -6798935176950191944L, var1)),
            b<"C">(b<"C">(b<"í">(-6798051315047615919L, var1), -6799012763884712581L, var1), -6799864985902642925L, var1),
            -6799891949342879529L,
            var1
         ),
         false,
         -6796029362385532656L,
         var1
      );
      var10004 = new int[a<"p">(22541, 1575899517238588356L ^ var1)];
      var10004[0] = a<"p">(20302, 4959899407707939980L ^ var1);
      var10004[1] = a<"p">(26929, 5101875849038496459L ^ var1);
      var10004[2] = a<"p">(5397, 1213570187920998083L ^ var1);
      var10004[3] = a<"p">(5397, 1213570187920998083L ^ var1);
      var10004[4] = a<"p">(20552, 8542971983402974102L ^ var1);
      var10004[5] = a<"p">(1107, 3040012164432392071L ^ var1);
      var10004[a<"p">(2354, 642375578560488161L ^ var1)] = a<"p">(27223, 3440305828275224986L ^ var1);
      var10004[a<"p">(17340, 2872264431553128550L ^ var1)] = a<"p">(5397, 1213570187920998083L ^ var1);
      var10004[a<"p">(21076, 4410609078844701100L ^ var1)] = a<"p">(27223, 3440305828275224986L ^ var1);
      var10004[a<"p">(18690, 1883220658037695197L ^ var1)] = a<"p">(2396, 4746653462923272855L ^ var1);
      this.w = b<"C">(
         b<"C">(
            new AG(this, b<"í">(var10004, -6798935176950191944L, var1)),
            b<"C">(
               b<"C">(b<"C">(b<"í">(-6798051315047615919L, var1), -6799012763884712581L, var1), -6799864985902642925L, var1), 0.5, -6799140396997520740L, var1
            ),
            -6799891949342879529L,
            var1
         ),
         false,
         -6796029362385532656L,
         var1
      );
      var10004 = new int[a<"p">(2354, 642375578560488161L ^ var1)];
      var10004[0] = a<"p">(20302, 4959899407707939980L ^ var1);
      var10004[1] = a<"p">(26929, 5101875849038496459L ^ var1);
      var10004[2] = a<"p">(5397, 1213570187920998083L ^ var1);
      var10004[3] = a<"p">(5397, 1213570187920998083L ^ var1);
      var10004[4] = a<"p">(18842, 8084722862703583809L ^ var1);
      var10004[5] = a<"p">(5353, 555385682042879801L ^ var1);
      this.u = (AQ)b<"C">(new AQ(this, b<"í">(var10004, -6798935176950191944L, var1)), false, -6797002244904854339L, var1);
      this.z = new X(0);
      b<"C">(this.D, true, -6796893912171028994L, var1);
      b<"C">(b<"C">(this.D, -6799675866804642463L, var1), 23.0, -6796415155887094256L, var1);
      b<"C">(this.k, this.G::f, -6800098286779057426L, var1);
      b<"C">(this.w, this.G::f, -6800098286779057426L, var1);
      b<"C">(this.u, this.G::f, -6800354328860736258L, var1);
   }

   @EventHandler
   public native void O(Y5 var1);

   @Override
   public native @Nullable oD f(cC var1);

   @Override
   public void x(cC param1, J param2, Dw param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/h2.a J
      // 003: ldc2_w 136250436679240
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 24797921236513
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 34622022508895
      // 016: lxor
      // 017: lstore 8
      // 019: pop2
      // 01a: ldc2_w -5046298295584152600
      // 01d: lload 4
      // 01f: invokedynamic í (JJ)I bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: istore 10
      // 026: aload 1
      // 027: ldc2_w -5050073725242671222
      // 02a: lload 4
      // 02c: invokedynamic w (JJ)La/cC; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: if_acmpne 059
      // 034: aload 0
      // 035: getfield a/h2.D La/A5;
      // 038: aload 3
      // 039: ldc2_w -5045938257518664865
      // 03c: lload 4
      // 03e: invokedynamic C (Ljava/lang/Object;JJ)La/_F; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: ldc2_w -5047615041889888045
      // 046: lload 4
      // 048: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: return
      // 04e: ldc2_w -5046663869107027258
      // 051: lload 4
      // 053: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: athrow
      // 059: aload 0
      // 05a: ldc2_w -5044243156826493748
      // 05d: lload 4
      // 05f: invokedynamic C (Ljava/lang/Object;JJ)Z bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: ifne 073
      // 067: return
      // 068: ldc2_w -5046663869107027258
      // 06b: lload 4
      // 06d: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: athrow
      // 073: ldc2_w -5048036165675479015
      // 076: lload 4
      // 078: invokedynamic w (JJ)La/mx; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: ldc2_w -5046524109600058260
      // 080: lload 4
      // 082: invokedynamic C (Ljava/lang/Object;JJ)La/z1; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: ldc2_w -5048036165675479015
      // 08a: lload 4
      // 08c: invokedynamic w (JJ)La/mx; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: ldc2_w -5046524109600058260
      // 094: lload 4
      // 096: invokedynamic C (Ljava/lang/Object;JJ)La/z1; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: ldc2_w -5050187681521327354
      // 09e: lload 4
      // 0a0: invokedynamic C (Ljava/lang/Object;JJ)La/M3; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: ldc2_w -5047468748751486541
      // 0a8: lload 4
      // 0aa: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Pg; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: astore 11
      // 0b1: aload 0
      // 0b2: iload 10
      // 0b4: ifne 0ee
      // 0b7: aload 11
      // 0b9: lload 6
      // 0bb: bipush 2
      // 0bc: anewarray 341
      // 0bf: dup_x2
      // 0c0: dup_x2
      // 0c1: pop
      // 0c2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c5: bipush 1
      // 0c6: swap
      // 0c7: aastore
      // 0c8: dup_x1
      // 0c9: swap
      // 0ca: bipush 0
      // 0cb: swap
      // 0cc: aastore
      // 0cd: invokevirtual a/h2.o ([Ljava/lang/Object;)Z
      // 0d0: ifne 0ed
      // 0d3: goto 0e1
      // 0d6: ldc2_w -5046663869107027258
      // 0d9: lload 4
      // 0db: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: athrow
      // 0e1: return
      // 0e2: ldc2_w -5046663869107027258
      // 0e5: lload 4
      // 0e7: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: athrow
      // 0ed: aload 0
      // 0ee: getfield a/h2.E La/CEs;
      // 0f1: ifnonnull 100
      // 0f4: return
      // 0f5: ldc2_w -5046663869107027258
      // 0f8: lload 4
      // 0fa: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: athrow
      // 100: ldc2_w -5048036165675479015
      // 103: lload 4
      // 105: invokedynamic w (JJ)La/mx; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: ldc2_w -5046524109600058260
      // 10d: lload 4
      // 10f: invokedynamic C (Ljava/lang/Object;JJ)La/z1; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: aload 11
      // 116: ldc2_w -5046969828180942483
      // 119: lload 4
      // 11b: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;JJ)La/eT; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: astore 12
      // 122: ldc2_w -5048036165675479015
      // 125: lload 4
      // 127: invokedynamic w (JJ)La/mx; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: ldc2_w -5046524109600058260
      // 12f: lload 4
      // 131: invokedynamic C (Ljava/lang/Object;JJ)La/z1; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: ldc2_w -5050241468438777226
      // 139: lload 4
      // 13b: invokedynamic C (Ljava/lang/Object;JJ)La/mz; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: dconst_0
      // 141: aload 12
      // 143: ldc2_w -5047935328594659788
      // 146: lload 4
      // 148: invokedynamic C (Ljava/lang/Object;JJ)D bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: dneg
      // 14e: dconst_0
      // 14f: ldc2_w -5044822414977070123
      // 152: lload 4
      // 154: invokedynamic C (Ljava/lang/Object;DDDJJ)La/mz; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: astore 13
      // 15b: ldc2_w -5048036165675479015
      // 15e: lload 4
      // 160: invokedynamic w (JJ)La/mx; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: ldc2_w -5046524109600058260
      // 168: lload 4
      // 16a: invokedynamic C (Ljava/lang/Object;JJ)La/z1; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: aload 12
      // 171: ldc2_w -5046365283682543384
      // 174: lload 4
      // 176: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mz; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: astore 14
      // 17d: aload 12
      // 17f: aload 13
      // 181: aload 14
      // 183: aload 0
      // 184: getfield a/h2.E La/CEs;
      // 187: ldc2_w -5050140381328973406
      // 18a: lload 4
      // 18c: invokedynamic C (Ljava/lang/Object;JJ)La/W5; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: ldc2_w -5048343573103731607
      // 194: lload 4
      // 196: invokedynamic C (Ljava/lang/Object;JJ)La/mz; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: ldc2_w -5047688589493687646
      // 19e: lload 4
      // 1a0: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)La/GW; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: astore 15
      // 1a7: aload 15
      // 1a9: ifnonnull 1b8
      // 1ac: return
      // 1ad: ldc2_w -5046663869107027258
      // 1b0: lload 4
      // 1b2: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: athrow
      // 1b8: aload 0
      // 1b9: aload 0
      // 1ba: getfield a/h2.E La/CEs;
      // 1bd: aload 15
      // 1bf: ldc2_w -5049846790212312483
      // 1c2: lload 4
      // 1c4: invokedynamic C (Ljava/lang/Object;JJ)I bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: lload 8
      // 1cb: dup2_x1
      // 1cc: pop2
      // 1cd: bipush 3
      // 1ce: anewarray 341
      // 1d1: dup_x1
      // 1d2: swap
      // 1d3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1d6: bipush 2
      // 1d7: swap
      // 1d8: aastore
      // 1d9: dup_x2
      // 1da: dup_x2
      // 1db: pop
      // 1dc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1df: bipush 1
      // 1e0: swap
      // 1e1: aastore
      // 1e2: dup_x1
      // 1e3: swap
      // 1e4: bipush 0
      // 1e5: swap
      // 1e6: aastore
      // 1e7: ldc2_w -5046193858263336824
      // 1ea: lload 4
      // 1ec: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)La/W5; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: astore 16
      // 1f3: aload 12
      // 1f5: aload 13
      // 1f7: aload 14
      // 1f9: aload 16
      // 1fb: ldc2_w -5048343573103731607
      // 1fe: lload 4
      // 200: invokedynamic C (Ljava/lang/Object;JJ)La/mz; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 205: ldc2_w -5047688589493687646
      // 208: lload 4
      // 20a: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)La/GW; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20f: iload 10
      // 211: ifne 229
      // 214: astore 15
      // 216: aload 15
      // 218: ifnonnull 227
      // 21b: return
      // 21c: ldc2_w -5046663869107027258
      // 21f: lload 4
      // 221: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: athrow
      // 227: aload 15
      // 229: ldc2_w -5049943803998808109
      // 22c: lload 4
      // 22e: invokedynamic C (Ljava/lang/Object;JJ)La/TU; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 233: astore 17
      // 235: aload 0
      // 236: getfield a/h2.D La/A5;
      // 239: aload 17
      // 23b: ldc2_w -5048223771391266503
      // 23e: lload 4
      // 240: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 245: ifne 254
      // 248: return
      // 249: ldc2_w -5046663869107027258
      // 24c: lload 4
      // 24e: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 253: athrow
      // 254: ldc_w 0.04
      // 257: fstore 18
      // 259: iload 10
      // 25b: fload 18
      // 25d: ldc2_w -5048036165675479015
      // 260: lload 4
      // 262: invokedynamic w (JJ)La/mx; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 267: ldc2_w -5046524109600058260
      // 26a: lload 4
      // 26c: invokedynamic C (Ljava/lang/Object;JJ)La/z1; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 271: ldc2_w -5044709496756710844
      // 274: lload 4
      // 276: invokedynamic C (Ljava/lang/Object;JJ)F bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27b: aload 17
      // 27d: ldc2_w -5044946800353656417
      // 280: lload 4
      // 282: invokedynamic C (Ljava/lang/Object;JJ)F bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 287: ldc2_w -5049701402786860516
      // 28a: lload 4
      // 28c: invokedynamic í (FFFJJ)F bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 291: fstore 19
      // 293: fload 18
      // 295: ldc2_w -5048036165675479015
      // 298: lload 4
      // 29a: invokedynamic w (JJ)La/mx; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29f: ldc2_w -5046524109600058260
      // 2a2: lload 4
      // 2a4: invokedynamic C (Ljava/lang/Object;JJ)La/z1; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a9: ldc2_w -5047358392366556553
      // 2ac: lload 4
      // 2ae: invokedynamic C (Ljava/lang/Object;JJ)F bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b3: aload 17
      // 2b5: ldc2_w -5046780995806805251
      // 2b8: lload 4
      // 2ba: invokedynamic C (Ljava/lang/Object;JJ)F bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bf: ldc2_w -5049701402786860516
      // 2c2: lload 4
      // 2c4: invokedynamic í (FFFJJ)F bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c9: fstore 20
      // 2cb: aload 0
      // 2cc: getfield a/h2.z La/X;
      // 2cf: ldc2_w -5048036165675479015
      // 2d2: lload 4
      // 2d4: invokedynamic w (JJ)La/mx; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d9: ldc2_w -5046524109600058260
      // 2dc: lload 4
      // 2de: invokedynamic C (Ljava/lang/Object;JJ)La/z1; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e3: ldc2_w -5048260569171189372
      // 2e6: lload 4
      // 2e8: invokedynamic í (Ljava/lang/Object;JJ)La/TU; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ed: fload 19
      // 2ef: fload 20
      // 2f1: ldc2_w -5049893469470376750
      // 2f4: lload 4
      // 2f6: invokedynamic í (FFJJ)La/TU; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fb: invokevirtual a/X.h (La/TU;La/TU;)La/TU;
      // 2fe: astore 21
      // 300: ifne 33b
      // 303: aload 21
      // 305: ifnonnull 322
      // 308: goto 316
      // 30b: ldc2_w -5046663869107027258
      // 30e: lload 4
      // 310: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 315: athrow
      // 316: return
      // 317: ldc2_w -5046663869107027258
      // 31a: lload 4
      // 31c: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 321: athrow
      // 322: aload 21
      // 324: ldc2_w -5048036165675479015
      // 327: lload 4
      // 329: invokedynamic w (JJ)La/mx; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32e: ldc2_w -5046524109600058260
      // 331: lload 4
      // 333: invokedynamic C (Ljava/lang/Object;JJ)La/z1; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 338: invokevirtual a/TU.O (La/SI;)V
      // 33b: aload 0
      // 33c: getfield a/h2.G La/AQ;
      // 33f: ldc2_w -5047508111413201987
      // 342: lload 4
      // 344: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 349: checkcast java/lang/Boolean
      // 34c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 34f: ifeq 39c
      // 352: aload 16
      // 354: aload 0
      // 355: getfield a/h2.k La/AG;
      // 358: ldc2_w -5046021782492858969
      // 35b: lload 4
      // 35d: invokedynamic C (Ljava/lang/Object;JJ)La/pD; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 362: aload 0
      // 363: getfield a/h2.w La/AG;
      // 366: ldc2_w -5046021782492858969
      // 369: lload 4
      // 36b: invokedynamic C (Ljava/lang/Object;JJ)La/pD; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 370: aload 0
      // 371: getfield a/h2.u La/AQ;
      // 374: ldc2_w -5047508111413201987
      // 377: lload 4
      // 379: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37e: checkcast java/lang/Boolean
      // 381: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 384: ldc2_w -5046088701894162006
      // 387: lload 4
      // 389: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38e: goto 39c
      // 391: ldc2_w -5046663869107027258
      // 394: lload 4
      // 396: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/h2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39b: athrow
      // 39c: return
      // try (18 -> 33): 33 a/Pl
      // try (37 -> 43): 43 a/Pl
      // try (66 -> 87): 88 a/Pl
      // try (69 -> 93): 93 a/Pl
      // try (98 -> 101): 101 a/Pl
      // try (162 -> 165): 165 a/Pl
      // try (216 -> 219): 219 a/Pl
      // try (228 -> 236): 236 a/Pl
      // try (297 -> 300): 301 a/Pl
      // try (298 -> 306): 306 a/Pl
      // try (318 -> 347): 348 a/Pl
   }

   private native boolean o(Object[] var1);

   private W5 m(Object[] var1) {
      int var3 = (Integer)var1[2];
      CEs var2 = (CEs)var1[0];
      long var4 = (Long)var1[1];
      var4 = a ^ var4;
      int var6 = Math.min(var3 + 3, a<"p">(22016, 4411033627093994341L ^ var4));
      return b<"C">(
         b<"C">(
            b<"C">(b<"í">(-7564603897358529693L, var4), -7562388600527993247L, var4),
            var6,
            var2,
            null,
            (Predicate<z1>)var0 -> false,
            false,
            -7564903907349183057L,
            var4
         ),
         -7565485776098329147L,
         var4
      );
   }

   static {
      Loader.initClass(h2.class);
      _95b9730f5bd840c33c8ff500f6f730dd();
   }

   private static native Pl a(Pl var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _95b9730f5bd840c33c8ff500f6f730dd();
}
