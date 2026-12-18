package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import lombok.Generated;
import native.Loader;

public class hx extends hB {
   private final bu AO;
   private final rR AQ;
   private final rR Ah;
   private final rR AS;
   private final rR s;
   private final AQ AF;
   private final bN Ad;
   private static long db;
   private static String ib;
   private static long[] nb;
   private static ConcurrentMap ob;
   private static Map pb;
   private static Object[] yb;
   private static String[] zb;

   public hx() {
      long var1 = db ^ 17970423370312L;
      super(c<"a">(19489, 4484598267894573822L ^ var1));
      int[] var10004 = new int[c<"a">(7738, 2172225032258353401L ^ var1)];
      var10004[0] = c<"a">(5238, 3121169910335894184L ^ var1);
      var10004[1] = c<"a">(30101, 751724184482386756L ^ var1);
      var10004[2] = c<"a">(1284, 7154563339030815681L ^ var1);
      var10004[3] = c<"a">(20781, 421818994107889641L ^ var1);
      var10004[4] = c<"a">(13535, 3550235389980660257L ^ var1);
      var10004[5] = c<"a">(6025, 3106652686184214855L ^ var1);
      var10004[c<"a">(579, 853129211064837251L ^ var1)] = c<"a">(13535, 3550235389980660257L ^ var1);
      var10004[c<"a">(15186, 5812045837930487215L ^ var1)] = c<"a">(15445, 1886107844711340696L ^ var1);
      var10004[c<"a">(1900, 258818280733335991L ^ var1)] = c<"a">(28223, 1436596874394732743L ^ var1);
      var10004[c<"a">(21812, 1403953597822088190L ^ var1)] = c<"a">(28527, 1198727603663866300L ^ var1);
      var10004[c<"a">(19489, 4484598267894573822L ^ var1)] = c<"a">(10275, 6189168840036765429L ^ var1);
      var10004[c<"a">(21090, 1199411396455543963L ^ var1)] = c<"a">(6420, 4517098424564318148L ^ var1);
      var10004[c<"a">(14680, 5198797706394361764L ^ var1)] = c<"a">(28223, 1436596874394732743L ^ var1);
      var10004[c<"a">(12529, 259991184795817526L ^ var1)] = c<"a">(26382, 655396277354758644L ^ var1);
      var10004[c<"a">(8262, 3911509874826430084L ^ var1)] = c<"a">(3918, 4912934470097004933L ^ var1);
      var10004[c<"a">(27989, 2982888603242236825L ^ var1)] = c<"a">(15445, 1886107844711340696L ^ var1);
      var10004[c<"a">(28615, 1604499972432988446L ^ var1)] = c<"a">(20570, 185638930002327195L ^ var1);
      this.AO = h<"B">(new bu(this, h<"Ê">(var10004, 2076714695189034905L, var1)), 1, 2075497572361989416L, var1);
      this.AQ = h<"B">(
         new rR(
            this.AO,
            h<"Ê">(
               new int[]{
                  c<"a">(22693, 6893071179802820178L ^ var1),
                  c<"a">(13535, 3550235389980660257L ^ var1),
                  c<"a">(28203, 2847712002120780028L ^ var1),
                  c<"a">(20570, 185638930002327195L ^ var1)
               },
               2076714695189034905L,
               var1
            )
         ),
         2075704061895885286L,
         var1
      );
      this.Ah = h<"B">(
         new rR(
            this.AO,
            h<"Ê">(
               new int[]{
                  c<"a">(29074, 920950051852326740L ^ var1),
                  c<"a">(13535, 3550235389980660257L ^ var1),
                  c<"a">(1284, 7154563339030815681L ^ var1),
                  c<"a">(20648, 764083813357500028L ^ var1)
               },
               2076714695189034905L,
               var1
            )
         ),
         2075704061895885286L,
         var1
      );
      bu var10003 = this.AO;
      var10004 = new int[c<"a">(1900, 258818280733335991L ^ var1)];
      var10004[0] = c<"a">(4125, 7922008471308334827L ^ var1);
      var10004[1] = c<"a">(26496, 6658038363344699730L ^ var1);
      var10004[2] = c<"a">(2907, 3710875066063089060L ^ var1);
      var10004[3] = c<"a">(2907, 3710875066063089060L ^ var1);
      var10004[4] = c<"a">(3918, 4912934470097004933L ^ var1);
      var10004[5] = c<"a">(26496, 6658038363344699730L ^ var1);
      var10004[c<"a">(579, 853129211064837251L ^ var1)] = c<"a">(15445, 1886107844711340696L ^ var1);
      var10004[c<"a">(15186, 5812045837930487215L ^ var1)] = c<"a">(20648, 764083813357500028L ^ var1);
      this.AS = new rR(var10003, h<"Ê">(var10004, 2076714695189034905L, var1));
      var10003 = this.AO;
      var10004 = new int[c<"a">(8262, 3911509874826430084L ^ var1)];
      var10004[0] = c<"a">(9409, 1427876955121762845L ^ var1);
      var10004[1] = c<"a">(6420, 4517098424564318148L ^ var1);
      var10004[2] = c<"a">(6420, 4517098424564318148L ^ var1);
      var10004[3] = c<"a">(13535, 3550235389980660257L ^ var1);
      var10004[4] = c<"a">(2907, 3710875066063089060L ^ var1);
      var10004[5] = c<"a">(28527, 1198727603663866300L ^ var1);
      var10004[c<"a">(579, 853129211064837251L ^ var1)] = c<"a">(4125, 7922008471308334827L ^ var1);
      var10004[c<"a">(15186, 5812045837930487215L ^ var1)] = c<"a">(26496, 6658038363344699730L ^ var1);
      var10004[c<"a">(1900, 258818280733335991L ^ var1)] = c<"a">(2907, 3710875066063089060L ^ var1);
      var10004[c<"a">(21812, 1403953597822088190L ^ var1)] = c<"a">(2907, 3710875066063089060L ^ var1);
      var10004[c<"a">(19489, 4484598267894573822L ^ var1)] = c<"a">(3918, 4912934470097004933L ^ var1);
      var10004[c<"a">(21090, 1199411396455543963L ^ var1)] = c<"a">(26496, 6658038363344699730L ^ var1);
      var10004[c<"a">(14680, 5198797706394361764L ^ var1)] = c<"a">(15445, 1886107844711340696L ^ var1);
      var10004[c<"a">(12529, 259991184795817526L ^ var1)] = c<"a">(20648, 764083813357500028L ^ var1);
      this.s = new rR(var10003, h<"Ê">(var10004, 2076714695189034905L, var1));
      var10004 = new int[c<"a">(28615, 1604499972432988446L ^ var1)];
      var10004[0] = c<"a">(5238, 3121169910335894184L ^ var1);
      var10004[1] = c<"a">(2907, 3710875066063089060L ^ var1);
      var10004[2] = c<"a">(13535, 3550235389980660257L ^ var1);
      var10004[3] = c<"a">(20648, 764083813357500028L ^ var1);
      var10004[4] = c<"a">(26382, 655396277354758644L ^ var1);
      var10004[5] = c<"a">(20781, 421818994107889641L ^ var1);
      var10004[c<"a">(579, 853129211064837251L ^ var1)] = c<"a">(28223, 1436596874394732743L ^ var1);
      var10004[c<"a">(15186, 5812045837930487215L ^ var1)] = c<"a">(28527, 1198727603663866300L ^ var1);
      var10004[c<"a">(1900, 258818280733335991L ^ var1)] = c<"a">(5238, 3121169910335894184L ^ var1);
      var10004[c<"a">(21812, 1403953597822088190L ^ var1)] = c<"a">(3918, 4912934470097004933L ^ var1);
      var10004[c<"a">(19489, 4484598267894573822L ^ var1)] = c<"a">(20570, 185638930002327195L ^ var1);
      var10004[c<"a">(21090, 1199411396455543963L ^ var1)] = c<"a">(26382, 655396277354758644L ^ var1);
      var10004[c<"a">(14680, 5198797706394361764L ^ var1)] = c<"a">(28223, 1436596874394732743L ^ var1);
      var10004[c<"a">(12529, 259991184795817526L ^ var1)] = c<"a">(26382, 655396277354758644L ^ var1);
      var10004[c<"a">(8262, 3911509874826430084L ^ var1)] = c<"a">(3918, 4912934470097004933L ^ var1);
      var10004[c<"a">(27989, 2982888603242236825L ^ var1)] = c<"a">(15445, 1886107844711340696L ^ var1);
      this.AF = (AQ)h<"B">(new AQ(this, h<"Ê">(var10004, 2076714695189034905L, var1)), false, 2077999059391250932L, var1);
      var10004 = new int[c<"a">(28615, 1604499972432988446L ^ var1)];
      var10004[0] = c<"a">(5238, 3121169910335894184L ^ var1);
      var10004[1] = c<"a">(2907, 3710875066063089060L ^ var1);
      var10004[2] = c<"a">(13535, 3550235389980660257L ^ var1);
      var10004[3] = c<"a">(20648, 764083813357500028L ^ var1);
      var10004[4] = c<"a">(26382, 655396277354758644L ^ var1);
      var10004[5] = c<"a">(20781, 421818994107889641L ^ var1);
      var10004[c<"a">(579, 853129211064837251L ^ var1)] = c<"a">(28223, 1436596874394732743L ^ var1);
      var10004[c<"a">(15186, 5812045837930487215L ^ var1)] = c<"a">(26382, 655396277354758644L ^ var1);
      var10004[c<"a">(1900, 258818280733335991L ^ var1)] = c<"a">(3918, 4912934470097004933L ^ var1);
      var10004[c<"a">(21812, 1403953597822088190L ^ var1)] = c<"a">(15445, 1886107844711340696L ^ var1);
      var10004[c<"a">(19489, 4484598267894573822L ^ var1)] = c<"a">(28527, 1198727603663866300L ^ var1);
      var10004[c<"a">(21090, 1199411396455543963L ^ var1)] = c<"a">(3514, 1819364585262214003L ^ var1);
      var10004[c<"a">(14680, 5198797706394361764L ^ var1)] = c<"a">(26382, 655396277354758644L ^ var1);
      var10004[c<"a">(12529, 259991184795817526L ^ var1)] = c<"a">(20781, 421818994107889641L ^ var1);
      var10004[c<"a">(8262, 3911509874826430084L ^ var1)] = c<"a">(13516, 3791959969520964118L ^ var1);
      var10004[c<"a">(27989, 2982888603242236825L ^ var1)] = c<"a">(20570, 185638930002327195L ^ var1);
      this.Ad = h<"B">(
         h<"B">(
            h<"B">(
               h<"B">(h<"B">(new bN(this, h<"Ê">(var10004, 2076714695189034905L, var1)), 1.0, 2075124713171386077L, var1), 1.0, 2076149341004230516L, var1),
               6.0,
               2075590937666231170L,
               var1
            ),
            3.0,
            2077137531049725832L,
            var1
         ),
         ib,
         2076468200019300166L,
         var1
      );
   }

   @Override
   protected native boolean F(i9 var1);

   @Override
   protected native boolean D();

   @Override
   protected mK Z(F_ param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/hx.db J
      // 03: ldc2_w 126935046922985
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 3203121119844001429
      // 0b: lload 2
      // 0c: invokedynamic Ê (JJ)I bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: ldc2_w 3201486897325826810
      // 15: lload 2
      // 16: invokedynamic B (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 5
      // 1d: istore 4
      // 1f: aload 5
      // 21: iload 4
      // 23: ifne 38
      // 26: ifnull 52
      // 29: goto 36
      // 2c: ldc2_w 3201424113338897834
      // 2f: lload 2
      // 30: invokedynamic Ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 5
      // 38: iload 4
      // 3a: ifne 80
      // 3d: invokeinterface java/util/List.isEmpty ()Z 1
      // 42: ifeq 5e
      // 45: goto 52
      // 48: ldc2_w 3201424113338897834
      // 4b: lload 2
      // 4c: invokedynamic Ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: aconst_null
      // 53: areturn
      // 54: ldc2_w 3201424113338897834
      // 57: lload 2
      // 58: invokedynamic Ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: aload 5
      // 60: invokeinterface java/util/List.stream ()Ljava/util/stream/Stream; 1
      // 65: aload 0
      // 66: aload 1
      // 67: invokedynamic apply (La/hx;La/F_;)Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/hx.lambda$findNewBlock$0 (La/F_;La/wX;)La/mK;, (La/wX;)La/mK; ]
      // 6c: invokeinterface java/util/stream/Stream.map (Ljava/util/function/Function;)Ljava/util/stream/Stream; 2
      // 71: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, java/util/Objects.nonNull (Ljava/lang/Object;)Z, (La/mK;)Z ]
      // 76: invokeinterface java/util/stream/Stream.filter (Ljava/util/function/Predicate;)Ljava/util/stream/Stream; 2
      // 7b: invokeinterface java/util/stream/Stream.toList ()Ljava/util/List; 1
      // 80: astore 6
      // 82: aload 0
      // 83: aload 6
      // 85: invokevirtual a/hx.z (Ljava/util/List;)La/mK;
      // 88: areturn
      // try (13 -> 17): 18 a/Pl
      // try (23 -> 27): 28 a/Pl
      // try (25 -> 34): 34 a/Pl
   }

   @Override
   protected List<wX> V() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/hx.db J
      // 003: ldc2_w 130561371304087
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 21006258899844
      // 00d: lxor
      // 00e: lstore 3
      // 00f: dup2
      // 010: ldc2_w 45999617312731
      // 013: lxor
      // 014: lstore 5
      // 016: pop2
      // 017: ldc2_w -140244370701699861
      // 01a: lload 1
      // 01b: invokedynamic Ê (JJ)I bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: istore 7
      // 022: aload 0
      // 023: iload 7
      // 025: ifne 067
      // 028: getfield a/hx.p La/CEs;
      // 02b: ifnull 334
      // 02e: goto 03b
      // 031: ldc2_w -138560970650384428
      // 034: lload 1
      // 035: invokedynamic Ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: athrow
      // 03b: aload 0
      // 03c: iload 7
      // 03e: ifne 0cc
      // 041: goto 04e
      // 044: ldc2_w -138560970650384428
      // 047: lload 1
      // 048: invokedynamic Ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: athrow
      // 04e: getfield a/hx.AF La/AQ;
      // 051: ldc2_w -141467318654420782
      // 054: lload 1
      // 055: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: goto 067
      // 05d: ldc2_w -138560970650384428
      // 060: lload 1
      // 061: invokedynamic Ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: athrow
      // 067: checkcast java/lang/Boolean
      // 06a: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 06d: ifeq 0be
      // 070: ldc2_w -139666463931965605
      // 073: lload 1
      // 074: invokedynamic Ê (JJ)La/ia; bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: ldc2_w -139546754600923609
      // 07c: lload 1
      // 07d: invokedynamic B (Ljava/lang/Object;JJ)La/Np; bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: aload 0
      // 083: getfield a/hx.Ad La/bN;
      // 086: ldc2_w -141639824900938426
      // 089: lload 1
      // 08a: invokedynamic B (Ljava/lang/Object;JJ)I bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: aload 0
      // 090: getfield a/hx.p La/CEs;
      // 093: aconst_null
      // 094: aload 0
      // 095: lload 3
      // 096: invokedynamic test (La/hx;J)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/hx.lambda$getPossiblePositions$0 (JLa/z1;)Z, (La/z1;)Z ]
      // 09b: bipush 0
      // 09c: ldc2_w -140356696108427037
      // 09f: lload 1
      // 0a0: invokedynamic B (Ljava/lang/Object;ILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZJJ)La/z1; bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: ldc2_w -138988325722125412
      // 0a8: lload 1
      // 0a9: invokedynamic B (Ljava/lang/Object;JJ)La/mz; bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: ldc2_w -139786363204264681
      // 0b1: lload 1
      // 0b2: invokedynamic Ê (Ljava/lang/Object;JJ)La/wX; bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: astore 8
      // 0b9: iload 7
      // 0bb: ifeq 0e3
      // 0be: aload 0
      // 0bf: goto 0cc
      // 0c2: ldc2_w -138560970650384428
      // 0c5: lload 1
      // 0c6: invokedynamic Ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: athrow
      // 0cc: getfield a/hx.p La/CEs;
      // 0cf: ldc2_w -140551192156681277
      // 0d2: lload 1
      // 0d3: invokedynamic B (Ljava/lang/Object;JJ)La/mz; bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: ldc2_w -139786363204264681
      // 0db: lload 1
      // 0dc: invokedynamic Ê (Ljava/lang/Object;JJ)La/wX; bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: astore 8
      // 0e3: new java/util/ArrayList
      // 0e6: dup
      // 0e7: invokespecial java/util/ArrayList.<init> ()V
      // 0ea: astore 9
      // 0ec: aload 0
      // 0ed: getfield a/hx.AQ La/rR;
      // 0f0: ldc2_w -139164724978514850
      // 0f3: lload 1
      // 0f4: invokedynamic B (Ljava/lang/Object;JJ)Z bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: dup
      // 0fa: istore 10
      // 0fc: iload 7
      // 0fe: ifne 145
      // 101: ifeq 128
      // 104: goto 111
      // 107: ldc2_w -138560970650384428
      // 10a: lload 1
      // 10b: invokedynamic Ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: athrow
      // 111: iload 10
      // 113: sipush 20742
      // 116: ldc2_w 1381095727965852940
      // 119: lload 1
      // 11a: lxor
      // 11b: invokedynamic a (IJ)I bsm=a/hx.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: ixor
      // 121: istore 11
      // 123: iload 7
      // 125: ifeq 336
      // 128: iload 10
      // 12a: sipush 18965
      // 12d: ldc2_w 6185329407015800325
      // 130: lload 1
      // 131: lxor
      // 132: invokedynamic a (IJ)I bsm=a/hx.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: ixor
      // 138: goto 145
      // 13b: ldc2_w -138560970650384428
      // 13e: lload 1
      // 13f: invokedynamic Ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: athrow
      // 145: istore 11
      // 147: iload 7
      // 149: ifeq 336
      // 14c: aload 9
      // 14e: aload 8
      // 150: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 155: pop
      // 156: goto 163
      // 159: ldc2_w -138560970650384428
      // 15c: lload 1
      // 15d: invokedynamic Ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: athrow
      // 163: aload 0
      // 164: getfield a/hx.Ah La/rR;
      // 167: iload 7
      // 169: ifne 1a9
      // 16c: ldc2_w -139164724978514850
      // 16f: lload 1
      // 170: invokedynamic B (Ljava/lang/Object;JJ)Z bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: ifeq 1a5
      // 178: goto 185
      // 17b: ldc2_w -138560970650384428
      // 17e: lload 1
      // 17f: invokedynamic Ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: athrow
      // 185: aload 9
      // 187: aload 8
      // 189: ldc2_w -139365858121216432
      // 18c: lload 1
      // 18d: invokedynamic B (Ljava/lang/Object;JJ)La/wX; bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 197: pop
      // 198: goto 1a5
      // 19b: ldc2_w -138560970650384428
      // 19e: lload 1
      // 19f: invokedynamic Ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: athrow
      // 1a5: aload 0
      // 1a6: getfield a/hx.AS La/rR;
      // 1a9: ldc2_w -139164724978514850
      // 1ac: lload 1
      // 1ad: invokedynamic B (Ljava/lang/Object;JJ)Z bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: dup
      // 1b3: iload 7
      // 1b5: ifne 1f0
      // 1b8: istore 10
      // 1ba: ifeq 1d4
      // 1bd: iload 10
      // 1bf: sipush 20748
      // 1c2: ldc2_w 3131096882624353547
      // 1c5: lload 1
      // 1c6: lxor
      // 1c7: invokedynamic a (IJ)I bsm=a/hx.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: ixor
      // 1cd: istore 11
      // 1cf: iload 7
      // 1d1: ifeq 336
      // 1d4: iload 10
      // 1d6: sipush 4616
      // 1d9: ldc2_w 2614832829229274655
      // 1dc: lload 1
      // 1dd: lxor
      // 1de: invokedynamic a (IJ)I bsm=a/hx.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: goto 1f0
      // 1e6: ldc2_w -138560970650384428
      // 1e9: lload 1
      // 1ea: invokedynamic Ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: athrow
      // 1f0: ixor
      // 1f1: istore 11
      // 1f3: iload 7
      // 1f5: ifeq 336
      // 1f8: aload 9
      // 1fa: aload 8
      // 1fc: ldc2_w -139478777778835455
      // 1ff: lload 1
      // 200: invokedynamic B (Ljava/lang/Object;JJ)La/wX; bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 205: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 20a: pop
      // 20b: aload 9
      // 20d: aload 8
      // 20f: ldc2_w -138911296011386134
      // 212: lload 1
      // 213: invokedynamic B (Ljava/lang/Object;JJ)La/wX; bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 21d: pop
      // 21e: aload 9
      // 220: aload 8
      // 222: ldc2_w -141412082875495163
      // 225: lload 1
      // 226: invokedynamic B (Ljava/lang/Object;JJ)La/wX; bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22b: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 230: pop
      // 231: aload 9
      // 233: aload 8
      // 235: ldc2_w -141544159967026151
      // 238: lload 1
      // 239: invokedynamic B (Ljava/lang/Object;JJ)La/wX; bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23e: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 243: pop
      // 244: goto 251
      // 247: ldc2_w -138560970650384428
      // 24a: lload 1
      // 24b: invokedynamic Ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 250: athrow
      // 251: aload 0
      // 252: getfield a/hx.s La/rR;
      // 255: ldc2_w -139164724978514850
      // 258: lload 1
      // 259: invokedynamic B (Ljava/lang/Object;JJ)Z bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25e: dup
      // 25f: iload 7
      // 261: ifne 29c
      // 264: istore 10
      // 266: ifeq 280
      // 269: iload 10
      // 26b: sipush 28140
      // 26e: ldc2_w 6879141820199135688
      // 271: lload 1
      // 272: lxor
      // 273: invokedynamic a (IJ)I bsm=a/hx.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 278: ixor
      // 279: istore 11
      // 27b: iload 7
      // 27d: ifeq 336
      // 280: iload 10
      // 282: sipush 7679
      // 285: ldc2_w 5983979028263148029
      // 288: lload 1
      // 289: lxor
      // 28a: invokedynamic a (IJ)I bsm=a/hx.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28f: goto 29c
      // 292: ldc2_w -138560970650384428
      // 295: lload 1
      // 296: invokedynamic Ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29b: athrow
      // 29c: ixor
      // 29d: istore 11
      // 29f: iload 7
      // 2a1: ifeq 336
      // 2a4: aload 9
      // 2a6: aload 8
      // 2a8: ldc2_w -139478777778835455
      // 2ab: lload 1
      // 2ac: invokedynamic B (Ljava/lang/Object;JJ)La/wX; bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b1: ldc2_w -139365858121216432
      // 2b4: lload 1
      // 2b5: invokedynamic B (Ljava/lang/Object;JJ)La/wX; bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ba: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 2bf: pop
      // 2c0: aload 9
      // 2c2: aload 8
      // 2c4: ldc2_w -138911296011386134
      // 2c7: lload 1
      // 2c8: invokedynamic B (Ljava/lang/Object;JJ)La/wX; bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cd: ldc2_w -139365858121216432
      // 2d0: lload 1
      // 2d1: invokedynamic B (Ljava/lang/Object;JJ)La/wX; bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d6: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 2db: pop
      // 2dc: aload 9
      // 2de: aload 8
      // 2e0: ldc2_w -141412082875495163
      // 2e3: lload 1
      // 2e4: invokedynamic B (Ljava/lang/Object;JJ)La/wX; bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e9: ldc2_w -139365858121216432
      // 2ec: lload 1
      // 2ed: invokedynamic B (Ljava/lang/Object;JJ)La/wX; bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f2: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 2f7: pop
      // 2f8: aload 9
      // 2fa: aload 8
      // 2fc: ldc2_w -141544159967026151
      // 2ff: lload 1
      // 300: invokedynamic B (Ljava/lang/Object;JJ)La/wX; bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 305: ldc2_w -139365858121216432
      // 308: lload 1
      // 309: invokedynamic B (Ljava/lang/Object;JJ)La/wX; bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30e: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 313: pop
      // 314: goto 321
      // 317: ldc2_w -138560970650384428
      // 31a: lload 1
      // 31b: invokedynamic Ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/hx.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 320: athrow
      // 321: aload 9
      // 323: aload 0
      // 324: lload 5
      // 326: invokedynamic test (La/hx;J)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/hx.lambda$getPossiblePositions$1 (JLa/wX;)Z, (La/wX;)Z ]
      // 32b: invokeinterface java/util/List.removeIf (Ljava/util/function/Predicate;)Z 2
      // 330: pop
      // 331: aload 9
      // 333: areturn
      // 334: aconst_null
      // 335: areturn
      // 336: iload 11
      // 338: iload 10
      // 33a: ixor
      // 33b: sipush 28140
      // 33e: ldc2_w 6879141820199135688
      // 341: lload 1
      // 342: lxor
      // 343: invokedynamic a (IJ)I bsm=a/hx.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 348: ixor
      // 349: tableswitch 39 0 5 -165 -486 -337 -509 -40 -248
      // 370: aconst_null
      // 371: athrow
      // try (18 -> 23): 24 a/Pl
      // try (21 -> 31): 32 a/Pl
      // try (28 -> 40): 41 a/Pl
      // try (76 -> 79): 80 a/Pl
      // try (103 -> 106): 107 a/Pl
      // try (119 -> 128): 129 a/Pl
      // try (134 -> 140): 141 a/Pl
      // try (145 -> 153): 154 a/Pl
      // try (149 -> 165): 166 a/Pl
      // try (188 -> 196): 197 a/Pl
      // try (203 -> 233): 234 a/Pl
      // try (256 -> 264): 265 a/Pl
      // try (271 -> 313): 314 a/Pl
   }

   @Generated
   public bu Z() {
      return this.AO;
   }

   @Generated
   public native rR k();

   @Generated
   public native rR o();

   @Generated
   public native rR H();

   @Generated
   public native rR y();

   @Generated
   public native AQ T();

   @Generated
   public native bN a();

   static {
      Loader.initClass(hx.class);
      _205ea738e1a54f3e3ae7c01eff3cb315();
   }

   private static native Pl e(Pl var0);

   private static native String b(byte[] var0);

   private static native int c(int var0, long var1);

   private static native int b(int var0, long var1, int var3, int var4, long var5);

   private static native int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native int q(long var0, long var2);

   private static native void N();

   private static native Class r(long var0, long var2);

   private static native Field i(Class var0, String var1, Class var2);

   private static native Field j(Class var0, String var1, Class var2);

   private static native Field s(long var0, long var2);

   private static native Method i(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method j(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method t(long var0, long var2);

   private static native MethodHandle e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite h(Lookup var0, String var1, MethodType var2);

   private static native void _205ea738e1a54f3e3ae7c01eff3cb315();
}
