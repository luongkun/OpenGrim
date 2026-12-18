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

public class ev {
   private static float t;
   private static double i;
   private static double r;
   private static double u;
   private static double C;
   private static double y;
   private static float S;
   private static vQ b;
   private final ZE o;
   private final Le T;
   private mz E;
   private mz n;
   private float U;
   private float c;
   private double K;
   private boolean D;
   private double P;
   private double A;
   private static long a;
   private static long[] d;
   private static ConcurrentMap e;
   private static Map f;
   private static Object[] g;
   private static String[] h;

   public ev() {
      long var1 = a ^ 110720091838192L;
      super();
      this.o = new ZE();
      this.T = b<"Ê">(this.o, 0.0F, 8465647427305976405L, var1);
      this.E = b<"i">(8466429287201242279L, var1);
      this.n = b<"i">(8466429287201242279L, var1);
      this.K = 0.55;
   }

   public void U(boolean param1, float param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/ev.a J
      // 003: ldc2_w 82726773317060
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -122607417791138756
      // 00b: lload 3
      // 00c: invokedynamic Ð (JJ)I bsm=a/ev.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 5
      // 013: aload 0
      // 014: getfield a/ev.T La/Le;
      // 017: iload 1
      // 018: ifeq 029
      // 01b: fconst_1
      // 01c: goto 02a
      // 01f: ldc2_w -122508116205892023
      // 022: lload 3
      // 023: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/ev.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: athrow
      // 029: fconst_0
      // 02a: getstatic a/ev.b La/vQ;
      // 02d: ldc2_w -123524675842931907
      // 030: lload 3
      // 031: invokedynamic Ê (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/ev.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: aload 0
      // 037: getfield a/ev.T La/Le;
      // 03a: ldc2_w -121825104836828968
      // 03d: lload 3
      // 03e: invokedynamic Ê (Ljava/lang/Object;JJ)F bsm=a/ev.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: fstore 6
      // 045: ldc2_w -124771416529597006
      // 048: lload 3
      // 049: invokedynamic i (JJ)La/mx; bsm=a/ev.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: iload 5
      // 050: ifeq 080
      // 053: ldc2_w -122845260868113575
      // 056: lload 3
      // 057: invokedynamic Ê (Ljava/lang/Object;JJ)La/z1; bsm=a/ev.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: ifnonnull 077
      // 05f: goto 06c
      // 062: ldc2_w -122508116205892023
      // 065: lload 3
      // 066: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/ev.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: athrow
      // 06c: return
      // 06d: ldc2_w -122508116205892023
      // 070: lload 3
      // 071: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/ev.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: athrow
      // 077: ldc2_w -124771416529597006
      // 07a: lload 3
      // 07b: invokedynamic i (JJ)La/mx; bsm=a/ev.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: ldc2_w -122845260868113575
      // 083: lload 3
      // 084: invokedynamic Ê (Ljava/lang/Object;JJ)La/z1; bsm=a/ev.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: fload 2
      // 08a: ldc2_w -123213284769529329
      // 08d: lload 3
      // 08e: invokedynamic Ê (Ljava/lang/Object;FJJ)La/mz; bsm=a/ev.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: astore 7
      // 095: ldc2_w -124771416529597006
      // 098: lload 3
      // 099: invokedynamic i (JJ)La/mx; bsm=a/ev.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: ldc2_w -122845260868113575
      // 0a1: lload 3
      // 0a2: invokedynamic Ê (Ljava/lang/Object;JJ)La/z1; bsm=a/ev.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: fload 2
      // 0a8: ldc2_w -121807508767526022
      // 0ab: lload 3
      // 0ac: invokedynamic Ê (Ljava/lang/Object;FJJ)F bsm=a/ev.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: fstore 8
      // 0b3: ldc2_w -124771416529597006
      // 0b6: lload 3
      // 0b7: invokedynamic i (JJ)La/mx; bsm=a/ev.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: ldc2_w -122845260868113575
      // 0bf: lload 3
      // 0c0: invokedynamic Ê (Ljava/lang/Object;JJ)La/z1; bsm=a/ev.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: fload 2
      // 0c6: ldc2_w -122770182144167472
      // 0c9: lload 3
      // 0ca: invokedynamic Ê (Ljava/lang/Object;FJJ)F bsm=a/ev.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: fstore 9
      // 0d1: aload 0
      // 0d2: getfield a/ev.D Z
      // 0d5: iload 5
      // 0d7: ifeq 185
      // 0da: ifne 184
      // 0dd: goto 0ea
      // 0e0: ldc2_w -122508116205892023
      // 0e3: lload 3
      // 0e4: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/ev.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: athrow
      // 0ea: fload 9
      // 0ec: fload 8
      // 0ee: ldc2_w -122937738739812160
      // 0f1: lload 3
      // 0f2: invokedynamic Ð (FFJJ)La/mz; bsm=a/ev.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: ldc2_w -6.0
      // 0fa: ldc2_w -123731844516852990
      // 0fd: lload 3
      // 0fe: invokedynamic Ê (Ljava/lang/Object;DJJ)La/mz; bsm=a/ev.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: astore 10
      // 105: aload 0
      // 106: aload 7
      // 108: aload 10
      // 10a: ldc2_w -123924796686191291
      // 10d: lload 3
      // 10e: invokedynamic Ê (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mz; bsm=a/ev.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: putfield a/ev.n La/mz;
      // 116: aload 0
      // 117: aload 0
      // 118: getfield a/ev.n La/mz;
      // 11b: putfield a/ev.E La/mz;
      // 11e: aload 0
      // 11f: fload 8
      // 121: putfield a/ev.U F
      // 124: aload 0
      // 125: fload 9
      // 127: putfield a/ev.c F
      // 12a: iload 1
      // 12b: iload 5
      // 12d: ifeq 185
      // 130: ifeq 184
      // 133: goto 140
      // 136: ldc2_w -122508116205892023
      // 139: lload 3
      // 13a: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/ev.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: athrow
      // 140: fload 6
      // 142: fconst_1
      // 143: fcmpl
      // 144: iload 5
      // 146: ifeq 185
      // 149: goto 156
      // 14c: ldc2_w -122508116205892023
      // 14f: lload 3
      // 150: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/ev.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: athrow
      // 156: iflt 184
      // 159: goto 166
      // 15c: ldc2_w -122508116205892023
      // 15f: lload 3
      // 160: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/ev.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: athrow
      // 166: aload 0
      // 167: sipush 22938
      // 16a: ldc2_w 6744300268244643592
      // 16d: lload 3
      // 16e: lxor
      // 16f: invokedynamic k (IJ)I bsm=a/ev.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: putfield a/ev.D Z
      // 177: goto 184
      // 17a: ldc2_w -122508116205892023
      // 17d: lload 3
      // 17e: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/ev.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: athrow
      // 184: iload 1
      // 185: iload 5
      // 187: ifeq 1ac
      // 18a: ifne 1cd
      // 18d: goto 19a
      // 190: ldc2_w -122508116205892023
      // 193: lload 3
      // 194: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/ev.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: athrow
      // 19a: fload 6
      // 19c: ldc 0.002
      // 19e: fcmpg
      // 19f: goto 1ac
      // 1a2: ldc2_w -122508116205892023
      // 1a5: lload 3
      // 1a6: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/ev.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: athrow
      // 1ac: ifgt 1cd
      // 1af: aload 0
      // 1b0: sipush 12295
      // 1b3: ldc2_w 4262939770826311316
      // 1b6: lload 3
      // 1b7: lxor
      // 1b8: invokedynamic k (IJ)I bsm=a/ev.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: putfield a/ev.D Z
      // 1c0: goto 1cd
      // 1c3: ldc2_w -122508116205892023
      // 1c6: lload 3
      // 1c7: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/ev.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: athrow
      // 1cd: return
      // try (8 -> 14): 14 a/Pl
      // try (29 -> 38): 39 a/Pl
      // try (34 -> 44): 44 a/Pl
      // try (81 -> 86): 87 a/Pl
      // try (101 -> 122): 123 a/Pl
      // try (121 -> 132): 133 a/Pl
      // try (127 -> 138): 139 a/Pl
      // try (137 -> 150): 151 a/Pl
      // try (156 -> 159): 160 a/Pl
      // try (158 -> 167): 168 a/Pl
      // try (172 -> 180): 181 a/Pl
   }

   public mz m(float param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/ev.a J
      // 03: ldc2_w 72323268082713
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -2335210005215603707
      // 0b: lload 2
      // 0c: invokedynamic Ð (JJ)I bsm=a/ev.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/ev.E La/mz;
      // 15: aload 0
      // 16: getfield a/ev.n La/mz;
      // 19: fload 1
      // 1a: f2d
      // 1b: ldc2_w -2335396614499645495
      // 1e: lload 2
      // 1f: invokedynamic Ê (Ljava/lang/Object;Ljava/lang/Object;DJJ)La/mz; bsm=a/ev.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: astore 5
      // 26: istore 4
      // 28: ldc2_w -2334637068996727697
      // 2b: lload 2
      // 2c: invokedynamic i (JJ)La/mx; bsm=a/ev.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: iload 4
      // 33: ifne 65
      // 36: ldc2_w -2335509926345864572
      // 39: lload 2
      // 3a: invokedynamic Ê (Ljava/lang/Object;JJ)La/z1; bsm=a/ev.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: ifnonnull 5c
      // 42: goto 4f
      // 45: ldc2_w -2336865187783626860
      // 48: lload 2
      // 49: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/ev.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: aload 5
      // 51: areturn
      // 52: ldc2_w -2336865187783626860
      // 55: lload 2
      // 56: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/ev.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: ldc2_w -2334637068996727697
      // 5f: lload 2
      // 60: invokedynamic i (JJ)La/mx; bsm=a/ev.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: ldc2_w -2335509926345864572
      // 68: lload 2
      // 69: invokedynamic Ê (Ljava/lang/Object;JJ)La/z1; bsm=a/ev.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: fload 1
      // 6f: ldc2_w -2335317815643855918
      // 72: lload 2
      // 73: invokedynamic Ê (Ljava/lang/Object;FJJ)La/mz; bsm=a/ev.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: aload 5
      // 7a: aload 0
      // 7b: getfield a/ev.T La/Le;
      // 7e: ldc2_w -2336741157819268859
      // 81: lload 2
      // 82: invokedynamic Ê (Ljava/lang/Object;JJ)F bsm=a/ev.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: f2d
      // 88: ldc2_w -2335396614499645495
      // 8b: lload 2
      // 8c: invokedynamic Ê (Ljava/lang/Object;Ljava/lang/Object;DJJ)La/mz; bsm=a/ev.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91: areturn
      // try (18 -> 27): 28 a/Pl
      // try (23 -> 34): 34 a/Pl
   }

   public float m(float var1) {
      long var2 = a ^ 110486956131317L;

      try {
         if (b<"Ê">(b<"i">(-2272745170161396861L, var2), -2271292354252524184L, var2) == null) {
            return this.U;
         }
      } catch (Pl var4) {
         throw b<"Ð">(var4, -2270398303598800776L, var2);
      }

      return b<"Ð">(
         b<"Ê">(this.T, -2270342014261002519L, var2),
         b<"Ê">(b<"Ê">(b<"i">(-2272745170161396861L, var2), -2271292354252524184L, var2), var1, -2270254056695550645L, var2),
         this.U,
         -2272170585517679861L,
         var2
      );
   }

   public float H(float var1) {
      long var2 = a ^ 108097748250076L;

      try {
         if (b<"Ê">(b<"i">(-8188511263770477142L, var2), -8190999269338981567L, var2) == null) {
            return this.c;
         }
      } catch (Pl var4) {
         throw b<"Ð">(var4, -8190663534363836847L, var2);
      }

      return b<"Ð">(
         b<"Ê">(this.T, -8190048967729049408L, var2),
         b<"Ê">(b<"Ê">(b<"i">(-8188511263770477142L, var2), -8190999269338981567L, var2), var1, -8190925918130929208L, var2),
         this.c,
         -8191540440250062978L,
         var2
      );
   }

   public boolean u() {
      long var1 = a ^ 48341560715611L;
      int var3 = b<"Ð">(-3831707889524211549L, var1);

      try {
         float var5;
         int var10000 = (var5 = b<"Ê">(this.T, -3832474787857574841L, var1) - 0.002F) == 0.0F ? 0 : (var5 < 0.0F ? -1 : 1);
         if (var3 == 0) {
            return (boolean)var10000;
         }

         if (var10000 > 0) {
            return true;
         }
      } catch (Pl var4) {
         throw b<"Ð">(var4, -3831539301400692010L, var1);
      }

      return false;
   }

   public native void K();

   public native void D(double var1, double var3);

   public native void q(double var1, double var3);

   public native boolean f(double var1);

   static {
      Loader.initClass(ev.class);
      _b604a26d0856ed253f8556870d671662();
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

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            g[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  g[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(1571349825055587L, 0L);
         }
      }
   }

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(long var0, long var2);

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _b604a26d0856ed253f8556870d671662();
}
