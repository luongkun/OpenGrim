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
import java.util.Objects;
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

public class CuN implements F5 {
   private final gF k;
   private final CE4 K;
   private final II X;
   private final TK G;
   private final float[] i;
   private final double[] V;
   private final sl U;
   private @Nullable BV S;
   private @Nullable R5 Y;
   private long W;
   private float r;
   private float J;
   private float q;
   private boolean H;
   private long n;
   private static final long a = odd.RM(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map e;
   private static final Object[] f = new Object[7];
   private static final String[] g = new String[7];

   public CuN(gF var1) {
      long var2 = a ^ 127076452214721L;
      long var10001 = var2 ^ 67041320722631L;
      int var4 = (int)((var2 ^ 67041320722631L) >>> 32);
      int var5 = (int)((var2 ^ 67041320722631L) << 32 >>> 48);
      int var6 = (int)(var10001 << 48 >>> 48);
      super();
      this.K = new CE4();
      this.X = new II();
      this.G = new TK();
      this.i = new float[a<"c">(4012, 4855375570740352749L ^ var2)];
      this.V = new double[3];
      this.U = CuN::S;
      this.r = 1.0F;
      this.J = Float.NaN;
      this.q = Float.NaN;
      this.k = Objects.requireNonNull(var1, null);
      sN.s(this.K);
   }

   public @Nullable OB c(float param1, float param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CuN.a J
      // 03: ldc2_w 34370242485039
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 5978687449024072198
      // 0b: lload 3
      // 0c: invokedynamic æ (JJ)[Ljava/lang/String; bsm=a/CuN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/CuN.S La/BV;
      // 15: astore 6
      // 17: astore 5
      // 19: aload 6
      // 1b: aload 5
      // 1d: ifnull 3e
      // 20: ifnonnull 3c
      // 23: goto 30
      // 26: ldc2_w 5978639114124278790
      // 29: lload 3
      // 2a: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CuN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: aconst_null
      // 31: areturn
      // 32: ldc2_w 5978639114124278790
      // 35: lload 3
      // 36: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CuN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: aload 6
      // 3e: invokevirtual a/BV.Q ()La/B8;
      // 41: fload 1
      // 42: aload 0
      // 43: getfield a/CuN.r F
      // 46: fdiv
      // 47: fload 2
      // 48: aload 0
      // 49: getfield a/CuN.r F
      // 4c: fdiv
      // 4d: invokevirtual a/B8.Z (FF)I
      // 50: istore 7
      // 52: iload 7
      // 54: ifge 65
      // 57: aconst_null
      // 58: goto 6f
      // 5b: ldc2_w 5978639114124278790
      // 5e: lload 3
      // 5f: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CuN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: aload 6
      // 67: invokevirtual a/BV.Q ()La/B8;
      // 6a: iload 7
      // 6c: invokevirtual a/B8.E (I)La/OB;
      // 6f: areturn
      // try (11 -> 15): 16 a/Pl
      // try (14 -> 22): 22 a/Pl
      // try (38 -> 42): 42 a/Pl
   }

   public CE4 T() {
      return this.K;
   }

   public long u() {
      return this.W;
   }

   public R5 o() {
      long var1 = a ^ 139745617265338L;
      String[] var10000 = b<"æ">(823579106843218835L, var1);
      R5 var4 = this.Y;
      String[] var3 = var10000;

      try {
         if (var3 == null) {
            return var4;
         }

         if (var4 != null) {
            return var4;
         }
      } catch (Pl var7) {
         throw b<"æ">(var7, 823319539765372307L, var1);
      }

      Pe var5 = this.k.h().e(ka.k);
      BV var6 = new BV(this.k.a(), var5);
      var6.o(Q.R, new cJ(this.X));
      var4 = R5.L(var5, this.K, this.X);
      this.S = var6;
      this.Y = var4;
      this.k.S(new NS(b, var6, () -> this.r));
      return var4;
   }

   public long Q() {
      return this.n;
   }

   public II E() {
      return this.X;
   }

   @EventHandler(priority = Priority.HIGH)
   public void e(Y5 var1) {
      this.X.Y();
   }

   @EventHandler(priority = Priority.HIGH)
   public void F(Yw var1) {
      R5 var2 = this.Y;

      try {
         if (var2 == null || !an.L.Y()) {
            return;
         }
      } catch (Pl var4) {
         throw a(var4);
      }

      mz var3 = ia.N().R().E();
      var2.M(this.U, var3.l, var3.W, var3.T);
   }

   @EventHandler(priority = Priority.HIGH)
   public void t(JR param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CuN.a J
      // 003: ldc2_w 69116733888604
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 5875984825314019701
      // 00b: lload 2
      // 00c: invokedynamic æ (JJ)[Ljava/lang/String; bsm=a/CuN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 0
      // 012: getfield a/CuN.S La/BV;
      // 015: astore 5
      // 017: astore 4
      // 019: aload 1
      // 01a: invokevirtual a/JR.w ()Z
      // 01d: ifne 06c
      // 020: aload 5
      // 022: ifnull 06c
      // 025: goto 032
      // 028: ldc2_w 5875866035502268277
      // 02b: lload 2
      // 02c: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CuN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: athrow
      // 032: aload 0
      // 033: getfield a/CuN.H Z
      // 036: ifne 06c
      // 039: goto 046
      // 03c: ldc2_w 5875866035502268277
      // 03f: lload 2
      // 040: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CuN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: athrow
      // 046: aload 1
      // 047: aload 4
      // 049: ifnull 078
      // 04c: goto 059
      // 04f: ldc2_w 5875866035502268277
      // 052: lload 2
      // 053: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CuN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: athrow
      // 059: invokevirtual a/JR.H ()La/aW;
      // 05c: ifnonnull 077
      // 05f: goto 06c
      // 062: ldc2_w 5875866035502268277
      // 065: lload 2
      // 066: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CuN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: athrow
      // 06c: return
      // 06d: ldc2_w 5875866035502268277
      // 070: lload 2
      // 071: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CuN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: athrow
      // 077: aload 1
      // 078: invokevirtual a/JR.G ()D
      // 07b: aload 0
      // 07c: getfield a/CuN.r F
      // 07f: f2d
      // 080: ddiv
      // 081: d2f
      // 082: fstore 6
      // 084: aload 1
      // 085: invokevirtual a/JR.X ()D
      // 088: aload 0
      // 089: getfield a/CuN.r F
      // 08c: f2d
      // 08d: ddiv
      // 08e: d2f
      // 08f: fstore 7
      // 091: aload 5
      // 093: invokevirtual a/BV.Q ()La/B8;
      // 096: fload 6
      // 098: fload 7
      // 09a: invokevirtual a/B8.Z (FF)I
      // 09d: aload 4
      // 09f: ifnull 0be
      // 0a2: ifge 0b3
      // 0a5: goto 0b2
      // 0a8: ldc2_w 5875866035502268277
      // 0ab: lload 2
      // 0ac: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CuN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: athrow
      // 0b2: return
      // 0b3: getstatic a/TL.g [I
      // 0b6: aload 1
      // 0b7: invokevirtual a/JR.H ()La/aW;
      // 0ba: invokevirtual a/aW.ordinal ()I
      // 0bd: iaload
      // 0be: tableswitch 54 1 3 26 42 48
      // 0d8: getstatic a/fS.MOUSE_LEFT La/fS;
      // 0db: goto 0f7
      // 0de: ldc2_w 5875866035502268277
      // 0e1: lload 2
      // 0e2: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CuN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: athrow
      // 0e8: getstatic a/fS.MOUSE_RIGHT La/fS;
      // 0eb: goto 0f7
      // 0ee: getstatic a/fS.MOUSE_MIDDLE La/fS;
      // 0f1: goto 0f7
      // 0f4: getstatic a/fS.NONE La/fS;
      // 0f7: astore 8
      // 0f9: aload 4
      // 0fb: ifnull 135
      // 0fe: aload 8
      // 100: getstatic a/fS.NONE La/fS;
      // 103: if_acmpeq 13d
      // 106: goto 113
      // 109: ldc2_w 5875866035502268277
      // 10c: lload 2
      // 10d: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CuN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: athrow
      // 113: aload 0
      // 114: aload 5
      // 116: invokevirtual a/BV.B ()La/oB;
      // 119: aload 8
      // 11b: fload 6
      // 11d: fload 7
      // 11f: invokestatic java/lang/System.nanoTime ()J
      // 122: invokevirtual a/oB.P (La/fS;FFJ)Z
      // 125: putfield a/CuN.H Z
      // 128: goto 135
      // 12b: ldc2_w 5875866035502268277
      // 12e: lload 2
      // 12f: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CuN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: athrow
      // 135: aload 1
      // 136: aload 0
      // 137: getfield a/CuN.H Z
      // 13a: invokevirtual a/JR.e (Z)V
      // 13d: return
      // try (11 -> 16): 17 a/Pl
      // try (14 -> 24): 25 a/Pl
      // try (21 -> 32): 33 a/Pl
      // try (29 -> 39): 40 a/Pl
      // try (37 -> 45): 45 a/Pl
      // try (65 -> 73): 74 a/Pl
      // try (84 -> 87): 87 a/Pl
      // try (97 -> 102): 103 a/Pl
      // try (99 -> 116): 117 a/Pl
   }

   @EventHandler(priority = Priority.HIGH)
   public void n(Ja param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CuN.a J
      // 03: ldc2_w 128436069851264
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -6244246366438854231
      // 0b: lload 2
      // 0c: invokedynamic æ (JJ)[Ljava/lang/String; bsm=a/CuN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/CuN.S La/BV;
      // 15: astore 5
      // 17: astore 4
      // 19: aload 5
      // 1b: ifnull 44
      // 1e: aload 0
      // 1f: aload 4
      // 21: ifnull 50
      // 24: goto 31
      // 27: ldc2_w -6244505776700012631
      // 2a: lload 2
      // 2b: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CuN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: athrow
      // 31: getfield a/CuN.H Z
      // 34: ifne 4f
      // 37: goto 44
      // 3a: ldc2_w -6244505776700012631
      // 3d: lload 2
      // 3e: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CuN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: athrow
      // 44: return
      // 45: ldc2_w -6244505776700012631
      // 48: lload 2
      // 49: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CuN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: aload 0
      // 50: sipush 19052
      // 53: ldc2_w 7419752510019900525
      // 56: lload 2
      // 57: lxor
      // 58: invokedynamic c (IJ)I bsm=a/CuN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: putfield a/CuN.H Z
      // 60: aload 1
      // 61: invokevirtual a/Ja.c ()La/aW;
      // 64: ifnonnull 77
      // 67: getstatic a/fS.MOUSE_LEFT La/fS;
      // 6a: goto b5
      // 6d: ldc2_w -6244505776700012631
      // 70: lload 2
      // 71: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CuN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: athrow
      // 77: getstatic a/TL.g [I
      // 7a: aload 1
      // 7b: invokevirtual a/Ja.c ()La/aW;
      // 7e: invokevirtual a/aW.ordinal ()I
      // 81: iaload
      // 82: lookupswitch 48 2 2 26 3 42
      // 9c: getstatic a/fS.MOUSE_RIGHT La/fS;
      // 9f: goto b5
      // a2: ldc2_w -6244505776700012631
      // a5: lload 2
      // a6: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CuN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab: athrow
      // ac: getstatic a/fS.MOUSE_MIDDLE La/fS;
      // af: goto b5
      // b2: getstatic a/fS.MOUSE_LEFT La/fS;
      // b5: astore 6
      // b7: aload 5
      // b9: invokevirtual a/BV.B ()La/oB;
      // bc: aload 6
      // be: aload 1
      // bf: invokevirtual a/Ja.S ()D
      // c2: aload 0
      // c3: getfield a/CuN.r F
      // c6: f2d
      // c7: ddiv
      // c8: d2f
      // c9: aload 1
      // ca: invokevirtual a/Ja.M ()D
      // cd: aload 0
      // ce: getfield a/CuN.r F
      // d1: f2d
      // d2: ddiv
      // d3: d2f
      // d4: invokestatic java/lang/System.nanoTime ()J
      // d7: invokevirtual a/oB.F (La/fS;FFJ)Z
      // da: pop
      // db: aload 1
      // dc: bipush 1
      // dd: invokevirtual a/Ja.e (Z)V
      // e0: return
      // try (11 -> 16): 17 a/Pl
      // try (13 -> 23): 24 a/Pl
      // try (21 -> 29): 29 a/Pl
      // try (34 -> 45): 45 a/Pl
      // try (49 -> 57): 57 a/Pl
   }

   @EventHandler(priority = Priority.HIGH)
   public void I(J9 var1) {
      long var2 = a ^ 103475598991230L;
      long var4 = var2 ^ 108268332406888L;
      this.i(new Object[]{var4});
   }

   @EventHandler(priority = Priority.HIGH)
   public void d(Ya var1) {
      long var2 = a ^ 27350312983947L;
      long var4 = var2 ^ 53198222786510L;
      this.y(new Object[]{var4});
   }

   @EventHandler(priority = Priority.HIGH)
   public void l(Yr var1) {
      long var2 = a ^ 67276778162995L;
      long var4 = var2 ^ 23698705590646L;
      this.y(new Object[]{var4});
   }

   @Override
   public @Nullable oD f(cC param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CuN.a J
      // 03: ldc2_w 66530880731754
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 8340019236469582659
      // 0b: lload 2
      // 0c: invokedynamic æ (JJ)[Ljava/lang/String; bsm=a/CuN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 1
      // 14: getstatic a/cC.W La/cC;
      // 17: if_acmpne 67
      // 1a: aload 0
      // 1b: aload 4
      // 1d: ifnull 4e
      // 20: goto 2d
      // 23: ldc2_w 8339900532574985539
      // 26: lload 2
      // 27: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CuN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: athrow
      // 2d: getfield a/CuN.S La/BV;
      // 30: ifnull 67
      // 33: goto 40
      // 36: ldc2_w 8339900532574985539
      // 39: lload 2
      // 3a: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CuN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: aload 0
      // 41: goto 4e
      // 44: ldc2_w 8339900532574985539
      // 47: lload 2
      // 48: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CuN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: getfield a/CuN.X La/II;
      // 51: invokevirtual a/II.x ()I
      // 54: ifle 67
      // 57: getstatic a/oD.r La/oD;
      // 5a: goto 68
      // 5d: ldc2_w 8339900532574985539
      // 60: lload 2
      // 61: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CuN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: aconst_null
      // 68: areturn
      // try (8 -> 14): 15 a/Pl
      // try (11 -> 21): 22 a/Pl
      // try (19 -> 27): 28 a/Pl
      // try (32 -> 37): 37 a/Pl
   }

   @Override
   public void x(cC param1, J param2, Dw param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CuN.a J
      // 003: ldc2_w 15118079684658
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 29365561628945
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 54819199432484
      // 016: lxor
      // 017: lstore 8
      // 019: pop2
      // 01a: ldc2_w -5051487974580657893
      // 01d: lload 4
      // 01f: invokedynamic æ (JJ)[Ljava/lang/String; bsm=a/CuN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: aload 0
      // 025: getfield a/CuN.S La/BV;
      // 028: astore 11
      // 02a: astore 10
      // 02c: aload 11
      // 02e: ifnonnull 03d
      // 031: return
      // 032: ldc2_w -5051501232531777765
      // 035: lload 4
      // 037: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CuN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: athrow
      // 03d: invokestatic java/lang/System.nanoTime ()J
      // 040: lstore 12
      // 042: invokestatic a/ia.N ()La/ia;
      // 045: invokeinterface a/ia.J ()La/nQ; 1
      // 04a: astore 14
      // 04c: aload 0
      // 04d: lload 6
      // 04f: bipush 1
      // 050: anewarray 4
      // 053: dup_x2
      // 054: dup_x2
      // 055: pop
      // 056: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 059: bipush 0
      // 05a: swap
      // 05b: aastore
      // 05c: invokestatic a/CuN.j ([Ljava/lang/Object;)F
      // 05f: putfield a/CuN.r F
      // 062: aload 14
      // 064: invokeinterface a/nQ.s ()I 1
      // 069: i2f
      // 06a: aload 0
      // 06b: getfield a/CuN.r F
      // 06e: fdiv
      // 06f: fstore 15
      // 071: aload 14
      // 073: invokeinterface a/nQ.T ()I 1
      // 078: i2f
      // 079: aload 0
      // 07a: getfield a/CuN.r F
      // 07d: fdiv
      // 07e: fstore 16
      // 080: getstatic a/an.L La/mx;
      // 083: invokeinterface a/mx.Y ()Z 1
      // 088: ifeq 0fc
      // 08b: aload 2
      // 08c: invokevirtual a/J.q ()F
      // 08f: fconst_0
      // 090: fconst_1
      // 091: invokestatic java/lang/Math.clamp (FFF)F
      // 094: fstore 17
      // 096: invokestatic a/ia.N ()La/ia;
      // 099: invokeinterface a/ia.R ()La/nf; 1
      // 09e: aload 0
      // 09f: getfield a/CuN.i [F
      // 0a2: aload 0
      // 0a3: getfield a/CuN.V [D
      // 0a6: invokeinterface a/nf.s ([F[D)Z 3
      // 0ab: istore 18
      // 0ad: aload 0
      // 0ae: getfield a/CuN.G La/TK;
      // 0b1: aload 0
      // 0b2: getfield a/CuN.V [D
      // 0b5: bipush 0
      // 0b6: daload
      // 0b7: aload 0
      // 0b8: getfield a/CuN.V [D
      // 0bb: bipush 1
      // 0bc: daload
      // 0bd: aload 0
      // 0be: getfield a/CuN.V [D
      // 0c1: bipush 2
      // 0c2: daload
      // 0c3: aload 0
      // 0c4: getfield a/CuN.i [F
      // 0c7: iload 18
      // 0c9: fload 15
      // 0cb: fload 16
      // 0cd: fload 17
      // 0cf: invokevirtual a/TK.f (DDD[FZFFF)V
      // 0d2: aload 0
      // 0d3: getfield a/CuN.Y La/R5;
      // 0d6: astore 19
      // 0d8: aload 19
      // 0da: aload 10
      // 0dc: ifnull 0f2
      // 0df: ifnull 0f7
      // 0e2: goto 0f0
      // 0e5: ldc2_w -5051501232531777765
      // 0e8: lload 4
      // 0ea: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CuN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: athrow
      // 0f0: aload 19
      // 0f2: fload 17
      // 0f4: invokevirtual a/R5.K (F)V
      // 0f7: aload 10
      // 0f9: ifnonnull 111
      // 0fc: aload 0
      // 0fd: getfield a/CuN.G La/TK;
      // 100: invokevirtual a/TK.k ()V
      // 103: goto 111
      // 106: ldc2_w -5051501232531777765
      // 109: lload 4
      // 10b: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CuN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: athrow
      // 111: aload 0
      // 112: aload 10
      // 114: ifnull 1dc
      // 117: getfield a/CuN.X La/II;
      // 11a: aload 0
      // 11b: getfield a/CuN.G La/TK;
      // 11e: invokevirtual a/II.f (La/TK;)V
      // 121: invokestatic a/ia.N ()La/ia;
      // 124: invokeinterface a/ia.g ()La/eq; 1
      // 129: invokeinterface a/eq.P ()La/CT; 1
      // 12e: getstatic a/CT.n La/CT;
      // 131: if_acmpne 1cd
      // 134: goto 142
      // 137: ldc2_w -5051501232531777765
      // 13a: lload 4
      // 13c: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CuN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: athrow
      // 142: aload 0
      // 143: getfield a/CuN.r F
      // 146: f2d
      // 147: invokestatic a/G6.Q (D)F
      // 14a: fstore 17
      // 14c: aload 10
      // 14e: aload 0
      // 14f: getfield a/CuN.r F
      // 152: f2d
      // 153: invokestatic a/G6.s (D)F
      // 156: fstore 18
      // 158: ifnull 1b8
      // 15b: fload 17
      // 15d: aload 0
      // 15e: getfield a/CuN.J F
      // 161: fcmpl
      // 162: ifne 19e
      // 165: goto 173
      // 168: ldc2_w -5051501232531777765
      // 16b: lload 4
      // 16d: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CuN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: athrow
      // 173: fload 18
      // 175: aload 0
      // 176: getfield a/CuN.q F
      // 179: fcmpl
      // 17a: aload 10
      // 17c: ifnull 1c7
      // 17f: goto 18d
      // 182: ldc2_w -5051501232531777765
      // 185: lload 4
      // 187: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CuN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: athrow
      // 18d: ifeq 1c8
      // 190: goto 19e
      // 193: ldc2_w -5051501232531777765
      // 196: lload 4
      // 198: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CuN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: athrow
      // 19e: aload 0
      // 19f: fload 17
      // 1a1: putfield a/CuN.J F
      // 1a4: aload 0
      // 1a5: fload 18
      // 1a7: putfield a/CuN.q F
      // 1aa: goto 1b8
      // 1ad: ldc2_w -5051501232531777765
      // 1b0: lload 4
      // 1b2: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CuN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: athrow
      // 1b8: aload 11
      // 1ba: invokevirtual a/BV.B ()La/oB;
      // 1bd: fload 17
      // 1bf: fload 18
      // 1c1: invokestatic java/lang/System.nanoTime ()J
      // 1c4: invokevirtual a/oB.a (FFJ)Z
      // 1c7: pop
      // 1c8: aload 10
      // 1ca: ifnonnull 219
      // 1cd: aload 0
      // 1ce: goto 1dc
      // 1d1: ldc2_w -5051501232531777765
      // 1d4: lload 4
      // 1d6: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CuN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: athrow
      // 1dc: aload 10
      // 1de: ifnull 207
      // 1e1: getfield a/CuN.J F
      // 1e4: invokestatic java/lang/Float.isNaN (F)Z
      // 1e7: ifne 219
      // 1ea: goto 1f8
      // 1ed: ldc2_w -5051501232531777765
      // 1f0: lload 4
      // 1f2: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CuN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: athrow
      // 1f8: aload 0
      // 1f9: goto 207
      // 1fc: ldc2_w -5051501232531777765
      // 1ff: lload 4
      // 201: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CuN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: athrow
      // 207: lload 8
      // 209: bipush 1
      // 20a: anewarray 4
      // 20d: dup_x2
      // 20e: dup_x2
      // 20f: pop
      // 210: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 213: bipush 0
      // 214: swap
      // 215: aastore
      // 216: invokevirtual a/CuN.i ([Ljava/lang/Object;)V
      // 219: aload 11
      // 21b: fload 15
      // 21d: fload 16
      // 21f: invokevirtual a/BV.J (FF)V
      // 222: aload 3
      // 223: invokevirtual a/Dw.k ()La/_F;
      // 226: astore 17
      // 228: aload 17
      // 22a: invokevirtual a/_F.S ()La/lf;
      // 22d: astore 18
      // 22f: aload 18
      // 231: invokeinterface a/lf.T ()V 1
      // 236: aload 18
      // 238: aload 0
      // 239: getfield a/CuN.r F
      // 23c: aload 0
      // 23d: getfield a/CuN.r F
      // 240: invokeinterface a/lf.p (FF)V 3
      // 245: aload 0
      // 246: getfield a/CuN.k La/gF;
      // 249: invokevirtual a/gF.S ()La/cg;
      // 24c: aload 17
      // 24e: aload 11
      // 250: getstatic a/LB.m La/LB;
      // 253: invokevirtual a/cg.T (La/_F;La/BV;La/LB;)V
      // 256: aload 18
      // 258: invokeinterface a/lf.e ()V 1
      // 25d: aload 0
      // 25e: invokestatic java/lang/System.nanoTime ()J
      // 261: lload 12
      // 263: lsub
      // 264: putfield a/CuN.n J
      // 267: goto 280
      // 26a: astore 20
      // 26c: aload 18
      // 26e: invokeinterface a/lf.e ()V 1
      // 273: aload 0
      // 274: invokestatic java/lang/System.nanoTime ()J
      // 277: lload 12
      // 279: lsub
      // 27a: putfield a/CuN.n J
      // 27d: aload 20
      // 27f: athrow
      // 280: return
      // try (207 -> 216): 217 a/Pl
      // try (205 -> 210): 211 a/Pl
      // try (197 -> 200): 201 a/Pl
      // try (173 -> 185): 186 a/Pl
      // try (162 -> 174): 175 a/Pl
      // try (152 -> 168): 169 a/Pl
      // try (151 -> 157): 158 a/Pl
      // try (123 -> 135): 136 a/Pl
      // try (113 -> 118): 119 a/Pl
      // try (101 -> 105): 106 a/Pl
      // try (21 -> 24): 24 a/Pl
      // try (244 -> 257): 265 null
      // try (265 -> 266): 265 null
   }

   private void i(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/CuN.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 5122723616071065577
      // 15: lload 2
      // 16: invokedynamic æ (JJ)[Ljava/lang/String; bsm=a/CuN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 4
      // 1f: aload 0
      // 20: getfield a/CuN.S La/BV;
      // 23: astore 5
      // 25: ifnull 6f
      // 28: aload 5
      // 2a: ifnull 52
      // 2d: goto 3a
      // 30: ldc2_w 5122675161717484009
      // 33: lload 2
      // 34: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CuN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aload 5
      // 3c: invokevirtual a/BV.B ()La/oB;
      // 3f: invokestatic java/lang/System.nanoTime ()J
      // 42: invokevirtual a/oB.f (J)V
      // 45: goto 52
      // 48: ldc2_w 5122675161717484009
      // 4b: lload 2
      // 4c: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CuN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: aload 0
      // 53: sipush 19052
      // 56: ldc2_w 7419728108498221613
      // 59: lload 2
      // 5a: lxor
      // 5b: invokedynamic c (IJ)I bsm=a/CuN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: putfield a/CuN.H Z
      // 63: aload 0
      // 64: ldc NaN
      // 66: putfield a/CuN.J F
      // 69: aload 0
      // 6a: ldc NaN
      // 6c: putfield a/CuN.q F
      // 6f: return
      // try (20 -> 23): 24 a/Pl
      // try (21 -> 32): 33 a/Pl
   }

   private static boolean S(int var0, char var1, short var2, double var3, double var5, double var7, double var9, double var11, double var13) {
      long var15 = ((long)var0 << 32 | (long)var1 << 48 >>> 32 | (long)var2 << 48 >>> 48) ^ a;
      String[] var10000 = b<"æ">(5118309033284444153L, var15);
      CE2 var18 = an.L.j();
      String[] var17 = var10000;

      label27: {
         try {
            var21 = var18;
            if (var17 == null) {
               break label27;
            }

            if (var18 == null) {
               return false;
            }
         } catch (Pl var20) {
            throw b<"æ">(var20, 5118084675543181817L, var15);
         }

         var21 = var18;
      }

      try {
         if (var21.m(y_.Q(new mz(var3, var5, var7), new mz(var9, var11, var13), E3.h, gA.a, null)).z() == IC.A) {
            return true;
         }
      } catch (Pl var19) {
         throw b<"æ">(var19, 5118084675543181817L, var15);
      }

      return false;
   }

   private void y(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      String[] var10000 = b<"æ">(7080930910238718650L, var2);
      this.W++;
      R5 var5 = this.Y;
      String[] var4 = var10000;

      label20: {
         try {
            var8 = var5;
            if (var4 == null) {
               break label20;
            }

            if (var5 == null) {
               return;
            }
         } catch (Pl var6) {
            throw b<"æ">(var6, 7080908976184102074L, var2);
         }

         var8 = var5;
      }

      var8.a();
   }

   private static float j(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;

      try {
         if (_P.L() == null) {
            return 1.0F;
         }
      } catch (Pl var3) {
         throw b<"æ">(var3, 7575703858556766172L, var1);
      }

      return Math.max(0.25F, _P.L().J() / 100.0F);
   }

   static {
      a();
      long var11 = a ^ 127150934680645L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal("\u008cùÄj\u001c^Ã15%pm;l¬é".getBytes("ISO-8859-1"));
      String var19 = a(var15).intern();
      int var10001 = -1;
      b = var19;
      e = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = "F¢|\u0003û\u0002»òqf¯plH¢0";
      int var5 = "F¢|\u0003û\u0002»òqf¯plH¢0".length();
      byte var2 = 0;

      do {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         var10001 = var3++;
         long var8 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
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
         long var10004 = (var10[0] & 255L) << 56
            | (var10[1] & 255L) << 48
            | (var10[2] & 255L) << 40
            | (var10[3] & 255L) << 32
            | (var10[4] & 255L) << 24
            | (var10[5] & 255L) << 16
            | (var10[6] & 255L) << 8
            | var10[7] & 255L;
         byte var22 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      c = var6;
      d = new ConcurrentHashMap();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 30550;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = d.get(var14);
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
      long var5 = c[var3];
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
      Object[] var9 = (Object[])e.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/CuN", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = d.putIfAbsent(var14, var17);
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

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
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
         throw new RuntimeException("a/CuN" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 21;
         case 1 -> 26;
         case 2 -> 58;
         case 3 -> 61;
         case 4 -> 35;
         case 5 -> 59;
         case 6 -> 38;
         case 7 -> 22;
         case 8 -> 5;
         case 9 -> 57;
         case 10 -> 63;
         case 11 -> 56;
         case 12 -> 53;
         case 13 -> 23;
         case 14 -> 24;
         case 15 -> 25;
         case 16 -> 37;
         case 17 -> 20;
         case 18 -> 50;
         case 19 -> 31;
         case 20 -> 42;
         case 21 -> 51;
         case 22 -> 54;
         case 23 -> 39;
         case 24 -> 0;
         case 25 -> 48;
         case 26 -> 2;
         case 27 -> 36;
         case 28 -> 30;
         case 29 -> 62;
         case 30 -> 34;
         case 31 -> 27;
         case 32 -> 18;
         case 33 -> 8;
         case 34 -> 17;
         case 35 -> 29;
         case 36 -> 44;
         case 37 -> 10;
         case 38 -> 32;
         case 39 -> 49;
         case 40 -> 33;
         case 41 -> 46;
         case 42 -> 6;
         case 43 -> 55;
         case 44 -> 14;
         case 45 -> 45;
         case 46 -> 19;
         case 47 -> 3;
         case 48 -> 60;
         case 49 -> 41;
         case 50 -> 16;
         case 51 -> 7;
         case 52 -> 15;
         case 53 -> 4;
         case 54 -> 47;
         case 55 -> 43;
         case 56 -> 12;
         case 57 -> 13;
         case 58 -> 1;
         case 59 -> 11;
         case 60 -> 52;
         case 61 -> 40;
         case 62 -> 9;
         default -> 28;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      f[0] = "^\u0015\u0003^q";
      f[1] = "^ 3v";
      f[2] = "B^\u001c9";
      f[3] = "'\\\u001cLG{R|\u0017CV4/d\u0004D_}G";
      f[4] = "'@ku]<,Oz:<2'D~`";
      f[5] = "\u0010\n\u00012U,\u0016J\u001c\u000fFAJ\t\u0011pK~\u0014\u0007D}/xL_\u0007k\u0010&B\n\n\u000f";
      f[6] = "M<q\\O>\u001bdp\u001er\u0005tat\u0002\u0015 E6+\nO@";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, CuN.class.getClassLoader());
            f[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = b(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  f[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(346533374133736L, 0L);
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = b(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(346533374133736L, 0L);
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
                  f[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(346533374133736L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 249 && var8 != 's' && var8 != 203 && var8 != 'C') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 253) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 230) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 249) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 's') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 203) {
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

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/CuN" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
