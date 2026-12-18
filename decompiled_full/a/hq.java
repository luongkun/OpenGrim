package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentMap;
import native.Loader;

public class hq extends xC {
   private final bJ k;
   private final AQ g;
   private final AQ R;
   private final AQ w;
   private final b0 l;
   private final AQ L;
   private float u;
   private static long a;
   private static String b;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map f;
   private static Object[] h;
   private static String[] j;

   public hq() {
      long var1 = a ^ 38884341794359L;
      super(eu.B(a<"o">(30538, 4897346504144352847L ^ var1), false, zO.c));
      this.k = b<"Ý">(
         b<"Ý">(
            b<"Ý">(
               b<"Ý">(
                  b<"Ý">(
                     new bJ(
                        this,
                        b<"n">(
                           new int[]{
                              a<"o">(26579, 2209247023449761523L ^ var1),
                              a<"o">(5156, 5687892006294033725L ^ var1),
                              a<"o">(330, 8955119479842144329L ^ var1),
                              a<"o">(29705, 5553893372315858218L ^ var1)
                           },
                           2935831994893991496L,
                           var1
                        )
                     ),
                     0.01,
                     2934666780120858802L,
                     var1
                  ),
                  0.0,
                  2935104377305663647L,
                  var1
               ),
               2.0,
               2934251838372208241L,
               var1
            ),
            0.0,
            0.0,
            2934216023855679792L,
            var1
         ),
         b,
         2936058150114692609L,
         var1
      );
      int[] var10004 = new int[a<"o">(4934, 845790197823803984L ^ var1)];
      var10004[0] = a<"o">(24189, 2700381044843798368L ^ var1);
      var10004[1] = a<"o">(13730, 2773457699305370796L ^ var1);
      var10004[2] = a<"o">(136, 7711589208887525788L ^ var1);
      var10004[3] = a<"o">(20901, 2639784606974464143L ^ var1);
      var10004[4] = a<"o">(9982, 806088260028639202L ^ var1);
      var10004[5] = a<"o">(29705, 5553893372315858218L ^ var1);
      var10004[a<"o">(30538, 4897346504144352847L ^ var1)] = a<"o">(22355, 1233156866551666259L ^ var1);
      var10004[a<"o">(16886, 3569329817770803423L ^ var1)] = a<"o">(32426, 1377664103178141611L ^ var1);
      var10004[a<"o">(11430, 2386191214834757024L ^ var1)] = a<"o">(9982, 806088260028639202L ^ var1);
      var10004[a<"o">(23409, 1285485775514458739L ^ var1)] = a<"o">(5156, 5687892006294033725L ^ var1);
      var10004[a<"o">(16005, 6367862772099661716L ^ var1)] = a<"o">(29705, 5553893372315858218L ^ var1);
      var10004[a<"o">(19674, 8190371537181593041L ^ var1)] = a<"o">(136, 7711589208887525788L ^ var1);
      var10004[a<"o">(1574, 7569801498457114378L ^ var1)] = a<"o">(8726, 1756615695722226433L ^ var1);
      var10004[a<"o">(32382, 8797502558924308307L ^ var1)] = a<"o">(3018, 5645747349056424666L ^ var1);
      this.g = (AQ)b<"Ý">(new AQ(this, b<"n">(var10004, 2935831994893991496L, var1)), false, 2934399967327668439L, var1);
      var10004 = new int[a<"o">(9017, 3354633742454694434L ^ var1)];
      var10004[0] = a<"o">(15788, 3358186455898209458L ^ var1);
      var10004[1] = a<"o">(5156, 5687892006294033725L ^ var1);
      var10004[2] = a<"o">(3018, 5645747349056424666L ^ var1);
      var10004[3] = a<"o">(30181, 644757682251789514L ^ var1);
      var10004[4] = a<"o">(28896, 3319754506914263546L ^ var1);
      var10004[5] = a<"o">(11483, 4200567390852361667L ^ var1);
      var10004[a<"o">(30538, 4897346504144352847L ^ var1)] = a<"o">(29705, 5553893372315858218L ^ var1);
      var10004[a<"o">(16886, 3569329817770803423L ^ var1)] = a<"o">(22355, 1233156866551666259L ^ var1);
      var10004[a<"o">(11430, 2386191214834757024L ^ var1)] = a<"o">(24189, 2700381044843798368L ^ var1);
      var10004[a<"o">(23409, 1285485775514458739L ^ var1)] = a<"o">(23271, 3714239875116456905L ^ var1);
      var10004[a<"o">(16005, 6367862772099661716L ^ var1)] = a<"o">(22355, 1233156866551666259L ^ var1);
      var10004[a<"o">(19674, 8190371537181593041L ^ var1)] = a<"o">(63, 2669777140170129717L ^ var1);
      var10004[a<"o">(1574, 7569801498457114378L ^ var1)] = a<"o">(20901, 2639784606974464143L ^ var1);
      var10004[a<"o">(32382, 8797502558924308307L ^ var1)] = a<"o">(11483, 4200567390852361667L ^ var1);
      var10004[a<"o">(4934, 845790197823803984L ^ var1)] = a<"o">(8726, 1756615695722226433L ^ var1);
      var10004[a<"o">(8643, 1968450706718466247L ^ var1)] = a<"o">(5156, 5687892006294033725L ^ var1);
      var10004[a<"o">(4027, 5544399495145885367L ^ var1)] = a<"o">(136, 7711589208887525788L ^ var1);
      var10004[a<"o">(30189, 2548532168870556896L ^ var1)] = a<"o">(13730, 2773457699305370796L ^ var1);
      var10004[a<"o">(26113, 47788716360951593L ^ var1)] = a<"o">(22355, 1233156866551666259L ^ var1);
      var10004[a<"o">(17232, 4002472859323581015L ^ var1)] = a<"o">(16705, 925370298958790739L ^ var1);
      var10004[a<"o">(12488, 7375275334689927643L ^ var1)] = a<"o">(20901, 2639784606974464143L ^ var1);
      var10004[a<"o">(18126, 1139854755761571782L ^ var1)] = a<"o">(28896, 3319754506914263546L ^ var1);
      var10004[a<"o">(13653, 4355520940104004700L ^ var1)] = a<"o">(27969, 1636967383993642080L ^ var1);
      var10004[a<"o">(26357, 5002681893234927582L ^ var1)] = a<"o">(29705, 5553893372315858218L ^ var1);
      var10004[a<"o">(16796, 4117292663608361091L ^ var1)] = a<"o">(28896, 3319754506914263546L ^ var1);
      this.R = (AQ)b<"Ý">(new AQ(this, b<"n">(var10004, 2935831994893991496L, var1)), false, 2934399967327668439L, var1);
      var10004 = new int[a<"o">(4934, 845790197823803984L ^ var1)];
      var10004[0] = a<"o">(30905, 6936910615041538459L ^ var1);
      var10004[1] = a<"o">(136, 7711589208887525788L ^ var1);
      var10004[2] = a<"o">(11483, 4200567390852361667L ^ var1);
      var10004[3] = a<"o">(17741, 8454887127794533442L ^ var1);
      var10004[4] = a<"o">(22355, 1233156866551666259L ^ var1);
      var10004[5] = a<"o">(32426, 1377664103178141611L ^ var1);
      var10004[a<"o">(30538, 4897346504144352847L ^ var1)] = a<"o">(20901, 2639784606974464143L ^ var1);
      var10004[a<"o">(16886, 3569329817770803423L ^ var1)] = a<"o">(9982, 806088260028639202L ^ var1);
      var10004[a<"o">(11430, 2386191214834757024L ^ var1)] = a<"o">(22355, 1233156866551666259L ^ var1);
      var10004[a<"o">(23409, 1285485775514458739L ^ var1)] = a<"o">(26579, 2209247023449761523L ^ var1);
      var10004[a<"o">(16005, 6367862772099661716L ^ var1)] = a<"o">(11483, 4200567390852361667L ^ var1);
      var10004[a<"o">(19674, 8190371537181593041L ^ var1)] = a<"o">(20901, 2639784606974464143L ^ var1);
      var10004[a<"o">(1574, 7569801498457114378L ^ var1)] = a<"o">(7060, 539764418342230657L ^ var1);
      var10004[a<"o">(32382, 8797502558924308307L ^ var1)] = a<"o">(3018, 5645747349056424666L ^ var1);
      this.w = (AQ)b<"Ý">(new AQ(this, b<"n">(var10004, 2935831994893991496L, var1)), false, 2934399967327668439L, var1);
      this.l = new b0(
         this,
         b<"n">(
            new int[]{
               a<"o">(26579, 2209247023449761523L ^ var1),
               a<"o">(11483, 4200567390852361667L ^ var1),
               a<"o">(20901, 2639784606974464143L ^ var1),
               a<"o">(7060, 539764418342230657L ^ var1),
               a<"o">(3018, 5645747349056424666L ^ var1)
            },
            2935831994893991496L,
            var1
         )
      );
      var10004 = new int[a<"o">(12488, 7375275334689927643L ^ var1)];
      var10004[0] = a<"o">(15788, 3358186455898209458L ^ var1);
      var10004[1] = a<"o">(5156, 5687892006294033725L ^ var1);
      var10004[2] = a<"o">(3018, 5645747349056424666L ^ var1);
      var10004[3] = a<"o">(30181, 644757682251789514L ^ var1);
      var10004[4] = a<"o">(28896, 3319754506914263546L ^ var1);
      var10004[5] = a<"o">(11483, 4200567390852361667L ^ var1);
      var10004[a<"o">(30538, 4897346504144352847L ^ var1)] = a<"o">(29705, 5553893372315858218L ^ var1);
      var10004[a<"o">(16886, 3569329817770803423L ^ var1)] = a<"o">(22355, 1233156866551666259L ^ var1);
      var10004[a<"o">(11430, 2386191214834757024L ^ var1)] = a<"o">(24189, 2700381044843798368L ^ var1);
      var10004[a<"o">(23409, 1285485775514458739L ^ var1)] = a<"o">(23271, 3714239875116456905L ^ var1);
      var10004[a<"o">(16005, 6367862772099661716L ^ var1)] = a<"o">(22355, 1233156866551666259L ^ var1);
      var10004[a<"o">(19674, 8190371537181593041L ^ var1)] = a<"o">(24189, 2700381044843798368L ^ var1);
      var10004[a<"o">(1574, 7569801498457114378L ^ var1)] = a<"o">(136, 7711589208887525788L ^ var1);
      var10004[a<"o">(32382, 8797502558924308307L ^ var1)] = a<"o">(22355, 1233156866551666259L ^ var1);
      var10004[a<"o">(4934, 845790197823803984L ^ var1)] = a<"o">(16705, 925370298958790739L ^ var1);
      var10004[a<"o">(8643, 1968450706718466247L ^ var1)] = a<"o">(20901, 2639784606974464143L ^ var1);
      var10004[a<"o">(4027, 5544399495145885367L ^ var1)] = a<"o">(28896, 3319754506914263546L ^ var1);
      var10004[a<"o">(30189, 2548532168870556896L ^ var1)] = a<"o">(27969, 1636967383993642080L ^ var1);
      var10004[a<"o">(26113, 47788716360951593L ^ var1)] = a<"o">(29705, 5553893372315858218L ^ var1);
      var10004[a<"o">(17232, 4002472859323581015L ^ var1)] = a<"o">(28896, 3319754506914263546L ^ var1);
      this.L = (AQ)b<"Ý">(new AQ(this, b<"n">(var10004, 2935831994893991496L, var1)), false, 2934399967327668439L, var1);
      this.u = 0.0F;
      b<"Ý">(this.l, this.w::f, 2936193581767243608L, var1);
   }

   @EventHandler
   public native void p(JL var1);

   @EventHandler
   public void Y(JB var1) {
      long var2 = a ^ 21280893657651L;

      try {
         if (!b<"Ý">(this, 918543129176489939L, var2)) {
            return;
         }
      } catch (Pl var5) {
         throw b<"n">(var5, 918422374547891005L, var2);
      }

      SI var4 = b<"Ý">(var1, 917878594458492467L, var2);
      b<"Ý">(var1, b<"Ý">(this, var4, 918340202684058506L, var2), 917990730037727673L, var2);
   }

   public float d(SI param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/hq.a J
      // 003: ldc2_w 25184529680526
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 7350165219303758667
      // 00b: lload 2
      // 00c: invokedynamic n (JJ)I bsm=a/hq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 4
      // 013: aload 1
      // 014: iload 4
      // 016: ifne 066
      // 019: ldc2_w 7353468632083915917
      // 01c: lload 2
      // 01d: invokedynamic U (JJ)La/mx; bsm=a/hq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: ldc2_w 7350441763093086675
      // 025: lload 2
      // 026: invokedynamic Ý (Ljava/lang/Object;JJ)La/z1; bsm=a/hq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: if_acmpne 047
      // 02e: goto 03b
      // 031: ldc2_w 7350967463449446784
      // 034: lload 2
      // 035: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/hq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: athrow
      // 03b: fconst_0
      // 03c: freturn
      // 03d: ldc2_w 7350967463449446784
      // 040: lload 2
      // 041: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/hq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: athrow
      // 047: aload 0
      // 048: iload 4
      // 04a: ifne 0ce
      // 04d: getfield a/hq.R La/AQ;
      // 050: ldc2_w 7350670747488187948
      // 053: lload 2
      // 054: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/hq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: goto 066
      // 05c: ldc2_w 7350967463449446784
      // 05f: lload 2
      // 060: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/hq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: athrow
      // 066: checkcast java/lang/Boolean
      // 069: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 06c: ifeq 0c1
      // 06f: ldc2_w 7353468632083915917
      // 072: lload 2
      // 073: invokedynamic U (JJ)La/mx; bsm=a/hq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: iload 4
      // 07a: ifne 0ce
      // 07d: goto 08a
      // 080: ldc2_w 7350967463449446784
      // 083: lload 2
      // 084: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/hq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: athrow
      // 08a: ldc2_w 7350441763093086675
      // 08d: lload 2
      // 08e: invokedynamic Ý (Ljava/lang/Object;JJ)La/z1; bsm=a/hq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: ldc2_w 7353460802890437729
      // 096: lload 2
      // 097: invokedynamic U (JJ)La/CNH; bsm=a/hq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: ldc2_w 7350059540490473538
      // 09f: lload 2
      // 0a0: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/hq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: ifeq 0c1
      // 0a8: goto 0b5
      // 0ab: ldc2_w 7350967463449446784
      // 0ae: lload 2
      // 0af: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/hq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: athrow
      // 0b5: fconst_0
      // 0b6: freturn
      // 0b7: ldc2_w 7350967463449446784
      // 0ba: lload 2
      // 0bb: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/hq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: athrow
      // 0c1: aload 0
      // 0c2: getfield a/hq.w La/AQ;
      // 0c5: ldc2_w 7350670747488187948
      // 0c8: lload 2
      // 0c9: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/hq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: checkcast java/lang/Boolean
      // 0d1: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0d4: iload 4
      // 0d6: ifne 13a
      // 0d9: ifeq 124
      // 0dc: goto 0e9
      // 0df: ldc2_w 7350967463449446784
      // 0e2: lload 2
      // 0e3: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/hq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: athrow
      // 0e9: aload 0
      // 0ea: getfield a/hq.l La/b0;
      // 0ed: ldc2_w 7351989355712214916
      // 0f0: lload 2
      // 0f1: invokedynamic Ý (Ljava/lang/Object;JJ)Z bsm=a/hq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: iload 4
      // 0f8: ifne 13a
      // 0fb: goto 108
      // 0fe: ldc2_w 7350967463449446784
      // 101: lload 2
      // 102: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/hq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: athrow
      // 108: ifne 124
      // 10b: goto 118
      // 10e: ldc2_w 7350967463449446784
      // 111: lload 2
      // 112: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/hq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: fconst_0
      // 119: freturn
      // 11a: ldc2_w 7350967463449446784
      // 11d: lload 2
      // 11e: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/hq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: athrow
      // 124: aload 1
      // 125: iload 4
      // 127: ifne 1a5
      // 12a: instanceof a/zr
      // 12d: goto 13a
      // 130: ldc2_w 7350967463449446784
      // 133: lload 2
      // 134: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/hq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: athrow
      // 13a: ifeq 1a4
      // 13d: aload 1
      // 13e: checkcast a/zr
      // 141: iload 4
      // 143: ifne 1a5
      // 146: goto 153
      // 149: ldc2_w 7350967463449446784
      // 14c: lload 2
      // 14d: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/hq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: athrow
      // 153: astore 5
      // 155: aload 0
      // 156: getfield a/hq.L La/AQ;
      // 159: ldc2_w 7350670747488187948
      // 15c: lload 2
      // 15d: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/hq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: checkcast java/lang/Boolean
      // 165: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 168: ifeq 1a4
      // 16b: aload 5
      // 16d: iload 4
      // 16f: ifne 1a5
      // 172: goto 17f
      // 175: ldc2_w 7350967463449446784
      // 178: lload 2
      // 179: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/hq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: athrow
      // 17f: ldc2_w 7350091708062592935
      // 182: lload 2
      // 183: invokedynamic n (Ljava/lang/Object;JJ)Z bsm=a/hq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: ifeq 1a4
      // 18b: goto 198
      // 18e: ldc2_w 7350967463449446784
      // 191: lload 2
      // 192: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/hq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: athrow
      // 198: fconst_0
      // 199: freturn
      // 19a: ldc2_w 7350967463449446784
      // 19d: lload 2
      // 19e: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/hq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: athrow
      // 1a4: aload 1
      // 1a5: iload 4
      // 1a7: ifne 1cb
      // 1aa: instanceof a/CEs
      // 1ad: ifeq 228
      // 1b0: goto 1bd
      // 1b3: ldc2_w 7350967463449446784
      // 1b6: lload 2
      // 1b7: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/hq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: athrow
      // 1bd: aload 1
      // 1be: goto 1cb
      // 1c1: ldc2_w 7350967463449446784
      // 1c4: lload 2
      // 1c5: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/hq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ca: athrow
      // 1cb: checkcast a/CEs
      // 1ce: astore 5
      // 1d0: aload 0
      // 1d1: iload 4
      // 1d3: ifne 229
      // 1d6: getfield a/hq.g La/AQ;
      // 1d9: ldc2_w 7350670747488187948
      // 1dc: lload 2
      // 1dd: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/hq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e2: checkcast java/lang/Boolean
      // 1e5: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1e8: ifeq 228
      // 1eb: goto 1f8
      // 1ee: ldc2_w 7350967463449446784
      // 1f1: lload 2
      // 1f2: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/hq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: athrow
      // 1f8: ldc2_w 7351565352978997710
      // 1fb: lload 2
      // 1fc: invokedynamic n (JJ)La/Gr; bsm=a/hq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: aload 5
      // 203: ldc2_w 7351970591878096803
      // 206: lload 2
      // 207: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/hq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: ifeq 228
      // 20f: goto 21c
      // 212: ldc2_w 7350967463449446784
      // 215: lload 2
      // 216: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/hq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b: athrow
      // 21c: fconst_0
      // 21d: freturn
      // 21e: ldc2_w 7350967463449446784
      // 221: lload 2
      // 222: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/hq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 227: athrow
      // 228: aload 0
      // 229: getfield a/hq.u F
      // 22c: freturn
      // try (8 -> 18): 19 a/Pl
      // try (11 -> 25): 25 a/Pl
      // try (29 -> 36): 37 a/Pl
      // try (41 -> 49): 50 a/Pl
      // try (44 -> 64): 65 a/Pl
      // try (54 -> 71): 71 a/Pl
      // try (80 -> 85): 86 a/Pl
      // try (84 -> 97): 98 a/Pl
      // try (90 -> 103): 104 a/Pl
      // try (102 -> 110): 110 a/Pl
      // try (114 -> 118): 119 a/Pl
      // try (123 -> 128): 129 a/Pl
      // try (134 -> 145): 146 a/Pl
      // try (142 -> 154): 155 a/Pl
      // try (150 -> 161): 161 a/Pl
      // try (166 -> 170): 171 a/Pl
      // try (168 -> 176): 177 a/Pl
      // try (183 -> 193): 194 a/Pl
      // try (186 -> 206): 207 a/Pl
      // try (198 -> 213): 213 a/Pl
   }

   static {
      Loader.initClass(hq.class);
      _bcc4ccfdb82741feb14a9d5609d7f57a();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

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
            var23 = b(763200740384981L, 0L);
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
            var23 = b(763200740384981L, 0L);
         }
      }
   }

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _bcc4ccfdb82741feb14a9d5609d7f57a();
}
