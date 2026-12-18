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

public class Ox extends OB {
   private static final IO xa;
   private static final IO xV;
   private static final G4 xT;
   private static final G4 xM;
   private static final float xj = 44.0F;
   private static final float xi = 94.0F;
   public final Mk xy;
   public final Mk x5;
   public final Mk xO;
   public final MY xH;
   private final WP xd;
   private final Sj x1;
   private final sQ xJ;
   private final sQ[] xW;
   private @Nullable Po x9;
   private @Nullable a1 x_;
   private @Nullable a1 xt;
   private static final long ab = odd.un(MethodHandles.lookup().lookupClass());
   private static final long[] bb;
   private static final ConcurrentMap db;
   private static final Map eb = new HashMap(13);
   private static final Object[] gb = new Object[103];
   private static final String[] ib = new String[103];

   public Ox() {
      long var1 = ab ^ 35223841801709L;
      String[] var10000 = d<"ö">(-221211081092801815L, var1);
      super();
      String[] var3 = var10000;
      this.xy = new Mk(this, 0.0F, d<"P">(-223403925871995283L, var1));
      this.x5 = new Mk(this, 0.0F, d<"P">(-223403925871995283L, var1));
      this.xO = new Mk(this, 0.0F, d<"P">(-223403925871995283L, var1));
      this.xH = new MY(this, b<"i">(9832, 71310341595829798L ^ var1), d<"P">(-223403925871995283L, var1));
      this.xd = new WP();
      this.x1 = new Sj();
      this.xJ = new sQ();
      this.xW = new sQ[b<"i">(28851, 8868184716028363004L ^ var1)];
      int var4 = 0;

      while (var4 < this.xW.length) {
         this.xW[var4] = new sQ();
         var4++;
         if (var3 == null) {
            label20: {
               try {
                  if (d<"ö">(-221893708857071908L, var1)) {
                     var6 = false;
                     break label20;
                  }
               } catch (Pl var5) {
                  throw d<"ö">(var5, -222649810014858119L, var1);
               }

               var6 = true;
            }

            d<"ö">(var6, -219762432565192382L, var1);
            break;
         }
      }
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
      // 00: getstatic a/Ox.ab J
      // 03: ldc2_w 13489551822544
      // 06: lxor
      // 07: lstore 5
      // 09: ldc2_w 4022618250439332308
      // 0c: lload 5
      // 0e: invokedynamic ö (JJ)[Ljava/lang/String; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 7
      // 15: aload 0
      // 16: aload 7
      // 18: ifnull 7b
      // 1b: getfield a/Ox.x9 La/Po;
      // 1e: aload 4
      // 20: if_acmpeq af
      // 23: goto 31
      // 26: ldc2_w 4023352054983712580
      // 29: lload 5
      // 2b: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: athrow
      // 31: aload 0
      // 32: aload 4
      // 34: putfield a/Ox.x9 La/Po;
      // 37: aload 0
      // 38: aload 4
      // 3a: ldc2_w 4021824085472990621
      // 3d: lload 5
      // 3f: invokedynamic P (JJ)La/tG; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: ldc 11.0
      // 46: ldc2_w 4022331175697231650
      // 49: lload 5
      // 4b: invokedynamic P (JJ)La/fQ; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: bipush 0
      // 51: sipush 20638
      // 54: ldc2_w 4825151804170775535
      // 57: lload 5
      // 59: lxor
      // 5a: invokedynamic i (IJ)I bsm=a/Ox.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: ldc2_w 4021920160611681059
      // 62: lload 5
      // 64: invokedynamic ñ (Ljava/lang/Object;Ljava/lang/Object;FLjava/lang/Object;ZIJJ)La/a1; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: putfield a/Ox.x_ La/a1;
      // 6c: aload 0
      // 6d: goto 7b
      // 70: ldc2_w 4023352054983712580
      // 73: lload 5
      // 75: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: aload 4
      // 7d: ldc2_w 4021824085472990621
      // 80: lload 5
      // 82: invokedynamic P (JJ)La/tG; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: ldc 14.0
      // 89: ldc2_w 4022331175697231650
      // 8c: lload 5
      // 8e: invokedynamic P (JJ)La/fQ; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: bipush 0
      // 94: sipush 21248
      // 97: ldc2_w 3638728438375229565
      // 9a: lload 5
      // 9c: lxor
      // 9d: invokedynamic i (IJ)I bsm=a/Ox.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: ldc2_w 4021920160611681059
      // a5: lload 5
      // a7: invokedynamic ñ (Ljava/lang/Object;Ljava/lang/Object;FLjava/lang/Object;ZIJJ)La/a1; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac: putfield a/Ox.xt La/a1;
      // af: return
      // try (8 -> 14): 15 a/Pl
      // try (11 -> 42): 43 a/Pl
   }

   @Override
   protected void I(float param1, float param2, float param3, float param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Ox.ab J
      // 03: ldc2_w 77314148236038
      // 06: lxor
      // 07: lstore 5
      // 09: ldc2_w -9077708832207657982
      // 0c: lload 5
      // 0e: invokedynamic ö (JJ)[Ljava/lang/String; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 7
      // 15: aload 0
      // 16: fload 2
      // 17: aload 7
      // 19: ifnull 3f
      // 1c: ldc Infinity
      // 1e: fcmpg
      // 1f: ifge 42
      // 22: goto 30
      // 25: ldc2_w -9078241495860712814
      // 28: lload 5
      // 2a: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: fload 2
      // 31: goto 3f
      // 34: ldc2_w -9078241495860712814
      // 37: lload 5
      // 39: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: goto 43
      // 42: fload 1
      // 43: fload 4
      // 45: aload 7
      // 47: ifnull 6e
      // 4a: ldc Infinity
      // 4c: fcmpg
      // 4d: ifge 71
      // 50: goto 5e
      // 53: ldc2_w -9078241495860712814
      // 56: lload 5
      // 58: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: fload 4
      // 60: goto 6e
      // 63: ldc2_w -9078241495860712814
      // 66: lload 5
      // 68: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: goto 72
      // 71: fload 3
      // 72: ldc2_w -9078703956225570458
      // 75: lload 5
      // 77: invokedynamic ñ (Ljava/lang/Object;FFJJ)V bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: return
      // try (8 -> 15): 16 a/Pl
      // try (12 -> 21): 22 a/Pl
      // try (28 -> 34): 35 a/Pl
      // try (31 -> 40): 41 a/Pl
   }

   @Override
   protected int W() {
      return 0;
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
      // 000: getstatic a/Ox.ab J
      // 003: ldc2_w 108475437111527
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 126406356766542
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: ldc2_w -6781195011206412317
      // 014: lload 2
      // 015: invokedynamic ö (JJ)[Ljava/lang/String; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: aload 0
      // 01b: getfield a/Ox.xy La/Mk;
      // 01e: ldc2_w -6778631281282226601
      // 021: lload 2
      // 022: invokedynamic ñ (Ljava/lang/Object;JJ)F bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: fconst_0
      // 028: fconst_1
      // 029: invokestatic java/lang/Math.clamp (FFF)F
      // 02c: fstore 7
      // 02e: astore 6
      // 030: aload 0
      // 031: getfield a/Ox.x9 La/Po;
      // 034: astore 8
      // 036: fload 7
      // 038: fconst_0
      // 039: fcmpg
      // 03a: dup
      // 03b: istore 14
      // 03d: aload 6
      // 03f: ifnull 086
      // 042: ifle 069
      // 045: goto 052
      // 048: ldc2_w -6781647479848777357
      // 04b: lload 2
      // 04c: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: athrow
      // 052: iload 14
      // 054: sipush 19124
      // 057: ldc2_w 3438972685518514172
      // 05a: lload 2
      // 05b: lxor
      // 05c: invokedynamic i (IJ)I bsm=a/Ox.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: ixor
      // 062: istore 15
      // 064: aload 6
      // 066: ifnonnull 341
      // 069: iload 14
      // 06b: sipush 16934
      // 06e: ldc2_w 2220602565729857383
      // 071: lload 2
      // 072: lxor
      // 073: invokedynamic i (IJ)I bsm=a/Ox.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: ixor
      // 079: goto 086
      // 07c: ldc2_w -6781647479848777357
      // 07f: lload 2
      // 080: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: athrow
      // 086: istore 15
      // 088: aload 6
      // 08a: ifnonnull 341
      // 08d: aload 8
      // 08f: ifnull 15d
      // 092: goto 09f
      // 095: ldc2_w -6781647479848777357
      // 098: lload 2
      // 099: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: athrow
      // 09f: aload 0
      // 0a0: ldc2_w -6780485782767506044
      // 0a3: lload 2
      // 0a4: invokedynamic ñ (Ljava/lang/Object;JJ)F bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: fconst_0
      // 0aa: fcmpg
      // 0ab: aload 6
      // 0ad: ifnull 0f7
      // 0b0: goto 0bd
      // 0b3: ldc2_w -6781647479848777357
      // 0b6: lload 2
      // 0b7: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: athrow
      // 0bd: dup
      // 0be: istore 14
      // 0c0: ifle 0da
      // 0c3: iload 14
      // 0c5: sipush 24772
      // 0c8: ldc2_w 1561004370761813383
      // 0cb: lload 2
      // 0cc: lxor
      // 0cd: invokedynamic i (IJ)I bsm=a/Ox.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: ixor
      // 0d3: istore 15
      // 0d5: aload 6
      // 0d7: ifnonnull 341
      // 0da: iload 14
      // 0dc: sipush 932
      // 0df: ldc2_w 2928638853858750191
      // 0e2: lload 2
      // 0e3: lxor
      // 0e4: invokedynamic i (IJ)I bsm=a/Ox.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: ixor
      // 0ea: goto 0f7
      // 0ed: ldc2_w -6781647479848777357
      // 0f0: lload 2
      // 0f1: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: athrow
      // 0f7: istore 15
      // 0f9: aload 6
      // 0fb: ifnonnull 341
      // 0fe: aload 0
      // 0ff: ldc2_w -6774689503531948134
      // 102: lload 2
      // 103: invokedynamic ñ (Ljava/lang/Object;JJ)F bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: fconst_0
      // 109: fcmpg
      // 10a: dup
      // 10b: aload 6
      // 10d: ifnull 155
      // 110: goto 11d
      // 113: ldc2_w -6781647479848777357
      // 116: lload 2
      // 117: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: athrow
      // 11d: istore 14
      // 11f: ifgt 139
      // 122: iload 14
      // 124: sipush 10394
      // 127: ldc2_w 8547326910658889171
      // 12a: lload 2
      // 12b: lxor
      // 12c: invokedynamic i (IJ)I bsm=a/Ox.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: ixor
      // 132: istore 15
      // 134: aload 6
      // 136: ifnonnull 341
      // 139: iload 14
      // 13b: sipush 11336
      // 13e: ldc2_w 976668295164051720
      // 141: lload 2
      // 142: lxor
      // 143: invokedynamic i (IJ)I bsm=a/Ox.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: goto 155
      // 14b: ldc2_w -6781647479848777357
      // 14e: lload 2
      // 14f: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: athrow
      // 155: ixor
      // 156: istore 15
      // 158: aload 6
      // 15a: ifnonnull 341
      // 15d: return
      // 15e: aload 0
      // 15f: getfield a/Ox.xd La/WP;
      // 162: fconst_1
      // 163: ldc 30.0
      // 165: fload 7
      // 167: fmul
      // 168: invokestatic java/lang/Math.max (FF)F
      // 16b: ldc2_w -6775353363482969452
      // 16e: lload 2
      // 16f: invokedynamic $ (Ljava/lang/Object;FJJ)V bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: aload 1
      // 175: fload 7
      // 177: ldc2_w -6775172310123397063
      // 17a: lload 2
      // 17b: invokedynamic ñ (Ljava/lang/Object;FJJ)V bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: aload 1
      // 181: aload 0
      // 182: getfield a/Ox.xd La/WP;
      // 185: fconst_0
      // 186: fconst_0
      // 187: aload 0
      // 188: ldc2_w -6780485782767506044
      // 18b: lload 2
      // 18c: invokedynamic ñ (Ljava/lang/Object;JJ)F bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: aload 0
      // 192: ldc2_w -6774689503531948134
      // 195: lload 2
      // 196: invokedynamic ñ (Ljava/lang/Object;JJ)F bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: ldc2_w -6780757863280423512
      // 19e: lload 2
      // 19f: invokedynamic P (JJ)La/G4; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: ldc2_w -6782101587773729479
      // 1a7: lload 2
      // 1a8: invokedynamic ñ (Ljava/lang/Object;Ljava/lang/Object;FFFFLjava/lang/Object;JJ)V bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: aload 1
      // 1ae: ldc2_w -6774763374126701739
      // 1b1: lload 2
      // 1b2: invokedynamic ñ (Ljava/lang/Object;JJ)V bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: aload 0
      // 1b8: getfield a/Ox.x5 La/Mk;
      // 1bb: ldc2_w -6778631281282226601
      // 1be: lload 2
      // 1bf: invokedynamic ñ (Ljava/lang/Object;JJ)F bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: fconst_0
      // 1c5: fconst_1
      // 1c6: invokestatic java/lang/Math.clamp (FFF)F
      // 1c9: fstore 9
      // 1cb: aload 0
      // 1cc: ldc2_w -6780485782767506044
      // 1cf: lload 2
      // 1d0: invokedynamic ñ (Ljava/lang/Object;JJ)F bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d5: fconst_2
      // 1d6: fdiv
      // 1d7: fstore 10
      // 1d9: aload 0
      // 1da: ldc2_w -6774689503531948134
      // 1dd: lload 2
      // 1de: invokedynamic ñ (Ljava/lang/Object;JJ)F bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: fconst_2
      // 1e4: fdiv
      // 1e5: ldc_w 50.0
      // 1e8: fsub
      // 1e9: fconst_1
      // 1ea: fload 9
      // 1ec: fsub
      // 1ed: ldc_w 22.0
      // 1f0: fmul
      // 1f1: fadd
      // 1f2: fstore 11
      // 1f4: aload 1
      // 1f5: fload 10
      // 1f7: ldc_w 56.0
      // 1fa: fsub
      // 1fb: fload 11
      // 1fd: ldc_w 6.0
      // 200: fsub
      // 201: ldc_w 112.0
      // 204: ldc_w 112.0
      // 207: ldc_w 56.0
      // 20a: ldc_w 40.0
      // 20d: aload 8
      // 20f: ldc2_w -6778719507993755638
      // 212: lload 2
      // 213: invokedynamic P (JJ)La/od; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218: ldc_w 0.3
      // 21b: fload 7
      // 21d: fmul
      // 21e: fload 9
      // 220: fmul
      // 221: f2d
      // 222: ldc2_w -6780832155131707577
      // 225: lload 2
      // 226: invokedynamic ñ (Ljava/lang/Object;DJJ)La/od; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22b: ldc2_w -6781461800699709693
      // 22e: lload 2
      // 22f: invokedynamic ö (Ljava/lang/Object;JJ)La/Wi; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 234: ldc2_w -6781730058289186083
      // 237: lload 2
      // 238: invokedynamic ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23d: ldc2_w -6781626965657996647
      // 240: lload 2
      // 241: invokedynamic ñ (Ljava/lang/Object;FFFFFFLjava/lang/Object;JJ)V bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 246: ldc_w 255.0
      // 249: fload 7
      // 24b: fmul
      // 24c: fload 9
      // 24e: fmul
      // 24f: invokestatic java/lang/Math.round (F)I
      // 252: sipush 7242
      // 255: ldc2_w 612512016093409544
      // 258: lload 2
      // 259: lxor
      // 25a: invokedynamic i (IJ)I bsm=a/Ox.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25f: ishl
      // 260: sipush 20503
      // 263: ldc2_w 8958746777674202456
      // 266: lload 2
      // 267: lxor
      // 268: invokedynamic i (IJ)I bsm=a/Ox.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26d: ior
      // 26e: istore 12
      // 270: aload 1
      // 271: aload 0
      // 272: getfield a/Ox.x1 La/Sj;
      // 275: invokestatic a/_P.r ()La/yR;
      // 278: iload 12
      // 27a: ldc2_w -6774917991431078468
      // 27d: lload 2
      // 27e: invokedynamic ñ (Ljava/lang/Object;Ljava/lang/Object;IJJ)La/Sj; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 283: fload 10
      // 285: ldc_w 50.0
      // 288: fsub
      // 289: fload 11
      // 28b: ldc_w 100.0
      // 28e: ldc_w 100.0
      // 291: ldc2_w -6780757863280423512
      // 294: lload 2
      // 295: invokedynamic P (JJ)La/G4; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29a: ldc2_w -6781394874035229336
      // 29d: lload 2
      // 29e: invokedynamic ñ (Ljava/lang/Object;Ljava/lang/Object;FFFFLjava/lang/Object;JJ)V bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a3: ldc2_w -6780663501612468635
      // 2a6: lload 2
      // 2a7: invokedynamic P (JJ)La/IL; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ac: fload 9
      // 2ae: ldc_w 0.18
      // 2b1: fsub
      // 2b2: ldc_w 0.82
      // 2b5: fdiv
      // 2b6: fconst_0
      // 2b7: fconst_1
      // 2b8: invokestatic java/lang/Math.clamp (FFF)F
      // 2bb: f2d
      // 2bc: ldc2_w -6778776715042212212
      // 2bf: lload 2
      // 2c0: invokedynamic ñ (Ljava/lang/Object;DJJ)D bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c5: d2f
      // 2c6: fstore 13
      // 2c8: aload 0
      // 2c9: lload 4
      // 2cb: aload 1
      // 2cc: aload 8
      // 2ce: fload 10
      // 2d0: fload 7
      // 2d2: fload 13
      // 2d4: fmul
      // 2d5: ldc_w 18.0
      // 2d8: fconst_1
      // 2d9: fload 13
      // 2db: fsub
      // 2dc: ldc_w 24.0
      // 2df: fmul
      // 2e0: fsub
      // 2e1: bipush 6
      // 2e3: anewarray 331
      // 2e6: dup_x1
      // 2e7: swap
      // 2e8: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2eb: bipush 5
      // 2ec: swap
      // 2ed: aastore
      // 2ee: dup_x1
      // 2ef: swap
      // 2f0: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2f3: bipush 4
      // 2f4: swap
      // 2f5: aastore
      // 2f6: dup_x1
      // 2f7: swap
      // 2f8: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2fb: bipush 3
      // 2fc: swap
      // 2fd: aastore
      // 2fe: dup_x1
      // 2ff: swap
      // 300: bipush 2
      // 301: swap
      // 302: aastore
      // 303: dup_x1
      // 304: swap
      // 305: bipush 1
      // 306: swap
      // 307: aastore
      // 308: dup_x2
      // 309: dup_x2
      // 30a: pop
      // 30b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 30e: bipush 0
      // 30f: swap
      // 310: aastore
      // 311: ldc2_w -6780273106192212320
      // 314: lload 2
      // 315: invokedynamic ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31a: ldc2_w -6781877357585138730
      // 31d: lload 2
      // 31e: invokedynamic ö (JJ)Z bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 323: ifne 340
      // 326: bipush 1
      // 327: anewarray 351
      // 32a: ldc2_w -6782239570633083079
      // 32d: lload 2
      // 32e: invokedynamic ö (Ljava/lang/Object;JJ)V bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 333: goto 340
      // 336: ldc2_w -6781647479848777357
      // 339: lload 2
      // 33a: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33f: athrow
      // 340: return
      // 341: iload 15
      // 343: iload 14
      // 345: ixor
      // 346: sipush 932
      // 349: ldc2_w 2928638853858750191
      // 34c: lload 2
      // 34d: lxor
      // 34e: invokedynamic i (IJ)I bsm=a/Ox.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 353: ixor
      // 354: tableswitch 40 0 5 -503 -502 -503 -598 -503 -711
      // 37c: aconst_null
      // 37d: athrow
      // try (31 -> 34): 35 a/Pl
      // try (47 -> 56): 57 a/Pl
      // try (62 -> 66): 67 a/Pl
      // try (64 -> 79): 80 a/Pl
      // try (95 -> 104): 105 a/Pl
      // try (110 -> 121): 122 a/Pl
      // try (136 -> 144): 145 a/Pl
      // try (312 -> 376): 377 a/Pl
   }

   private void I(Object[] param1) {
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
      // 004: checkcast a/KN
      // 007: astore 8
      // 009: dup
      // 00a: bipush 2
      // 00b: aaload
      // 00c: checkcast a/Po
      // 00f: astore 4
      // 011: dup
      // 012: bipush 0
      // 013: aaload
      // 014: checkcast java/lang/Long
      // 017: invokevirtual java/lang/Long.longValue ()J
      // 01a: lstore 6
      // 01c: dup
      // 01d: bipush 5
      // 01e: aaload
      // 01f: checkcast java/lang/Float
      // 022: invokevirtual java/lang/Float.floatValue ()F
      // 025: fstore 2
      // 026: dup
      // 027: bipush 4
      // 028: aaload
      // 029: checkcast java/lang/Float
      // 02c: invokevirtual java/lang/Float.floatValue ()F
      // 02f: fstore 3
      // 030: dup
      // 031: bipush 3
      // 032: aaload
      // 033: checkcast java/lang/Float
      // 036: invokevirtual java/lang/Float.floatValue ()F
      // 039: fstore 5
      // 03b: pop
      // 03c: getstatic a/Ox.ab J
      // 03f: lload 6
      // 041: lxor
      // 042: lstore 6
      // 044: lload 6
      // 046: dup2
      // 047: ldc2_w 103469972490166
      // 04a: lxor
      // 04b: lstore 9
      // 04d: dup2
      // 04e: ldc2_w 26618190381476
      // 051: lxor
      // 052: lstore 11
      // 054: pop2
      // 055: ldc2_w 6320864790250582463
      // 058: lload 6
      // 05a: invokedynamic ö (JJ)[Ljava/lang/String; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: aload 0
      // 060: getfield a/Ox.xt La/a1;
      // 063: astore 14
      // 065: aload 0
      // 066: getfield a/Ox.x_ La/a1;
      // 069: astore 15
      // 06b: astore 13
      // 06d: fload 3
      // 06e: fconst_0
      // 06f: fcmpg
      // 070: ifle 09e
      // 073: aload 14
      // 075: aload 13
      // 077: ifnull 09b
      // 07a: goto 088
      // 07d: ldc2_w 6322734560639205167
      // 080: lload 6
      // 082: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: athrow
      // 088: ifnull 09e
      // 08b: goto 099
      // 08e: ldc2_w 6322734560639205167
      // 091: lload 6
      // 093: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: athrow
      // 099: aload 15
      // 09b: ifnonnull 09f
      // 09e: return
      // 09f: aload 0
      // 0a0: getfield a/Ox.xJ La/sQ;
      // 0a3: aload 0
      // 0a4: getfield a/Ox.xH La/MY;
      // 0a7: ldc2_w 6315908142079583932
      // 0aa: lload 6
      // 0ac: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/CharSequence; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: invokeinterface java/lang/CharSequence.toString ()Ljava/lang/String; 1
      // 0b6: aload 14
      // 0b8: ldc2_w 6322231174362131336
      // 0bb: lload 6
      // 0bd: invokedynamic ñ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)La/gP; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: astore 16
      // 0c4: aload 16
      // 0c6: ldc2_w 6320904629147589524
      // 0c9: lload 6
      // 0cb: invokedynamic ñ (Ljava/lang/Object;JJ)F bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: ldc_w 48.0
      // 0d3: fadd
      // 0d4: ldc_w 360.0
      // 0d7: aload 0
      // 0d8: ldc2_w 6321507979413855192
      // 0db: lload 6
      // 0dd: invokedynamic ñ (Ljava/lang/Object;JJ)F bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: ldc_w 32.0
      // 0e5: fsub
      // 0e6: invokestatic java/lang/Math.clamp (FFF)F
      // 0e9: fstore 17
      // 0eb: fload 5
      // 0ed: fload 17
      // 0ef: fconst_2
      // 0f0: fdiv
      // 0f1: fsub
      // 0f2: fstore 18
      // 0f4: aload 8
      // 0f6: fload 18
      // 0f8: ldc_w 6.0
      // 0fb: fsub
      // 0fc: fload 2
      // 0fd: ldc_w 6.0
      // 100: fsub
      // 101: fload 17
      // 103: ldc_w 12.0
      // 106: fadd
      // 107: ldc_w 106.0
      // 10a: ldc_w 26.0
      // 10d: ldc_w 28.0
      // 110: aload 4
      // 112: ldc2_w 6318907191437391446
      // 115: lload 6
      // 117: invokedynamic P (JJ)La/od; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: ldc_w 0.55
      // 11f: fload 3
      // 120: fmul
      // 121: f2d
      // 122: ldc2_w 6321302413116377371
      // 125: lload 6
      // 127: invokedynamic ñ (Ljava/lang/Object;DJJ)La/od; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: ldc2_w 6322783901008085343
      // 12f: lload 6
      // 131: invokedynamic ö (Ljava/lang/Object;JJ)La/Wi; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: ldc2_w 6322515563568008321
      // 139: lload 6
      // 13b: invokedynamic ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: ldc2_w 6322684637633201349
      // 143: lload 6
      // 145: invokedynamic ñ (Ljava/lang/Object;FFFFFFLjava/lang/Object;JJ)V bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: aload 8
      // 14c: fload 3
      // 14d: ldc2_w 6315632961320695397
      // 150: lload 6
      // 152: invokedynamic ñ (Ljava/lang/Object;FJJ)V bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: aload 8
      // 159: ldc_w 7.0
      // 15c: ldc2_w 6321075764347725622
      // 15f: lload 6
      // 161: invokedynamic ñ (Ljava/lang/Object;FJJ)V bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: aload 8
      // 168: ldc2_w 6322011462149833658
      // 16b: lload 6
      // 16d: invokedynamic P (JJ)La/CJr; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: fload 18
      // 174: fload 2
      // 175: fload 17
      // 177: ldc 94.0
      // 179: getstatic a/Ox.xM La/G4;
      // 17c: ldc2_w 6319045157859047385
      // 17f: lload 6
      // 181: invokedynamic ñ (Ljava/lang/Object;Ljava/lang/Object;FFFFLjava/lang/Object;JJ)V bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: aload 8
      // 188: ldc2_w 6316112125795570953
      // 18b: lload 6
      // 18d: invokedynamic ñ (Ljava/lang/Object;JJ)V bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: aload 0
      // 193: aload 8
      // 195: aload 4
      // 197: lload 11
      // 199: fload 5
      // 19b: fload 18
      // 19d: ldc_w 28.0
      // 1a0: fadd
      // 1a1: fload 18
      // 1a3: fload 17
      // 1a5: fadd
      // 1a6: ldc_w 28.0
      // 1a9: fsub
      // 1aa: fload 2
      // 1ab: fload 3
      // 1ac: bipush 8
      // 1ae: anewarray 331
      // 1b1: dup_x1
      // 1b2: swap
      // 1b3: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1b6: bipush 7
      // 1b8: swap
      // 1b9: aastore
      // 1ba: dup_x1
      // 1bb: swap
      // 1bc: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1bf: bipush 6
      // 1c1: swap
      // 1c2: aastore
      // 1c3: dup_x1
      // 1c4: swap
      // 1c5: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1c8: bipush 5
      // 1c9: swap
      // 1ca: aastore
      // 1cb: dup_x1
      // 1cc: swap
      // 1cd: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1d0: bipush 4
      // 1d1: swap
      // 1d2: aastore
      // 1d3: dup_x1
      // 1d4: swap
      // 1d5: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1d8: bipush 3
      // 1d9: swap
      // 1da: aastore
      // 1db: dup_x2
      // 1dc: dup_x2
      // 1dd: pop
      // 1de: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e1: bipush 2
      // 1e2: swap
      // 1e3: aastore
      // 1e4: dup_x1
      // 1e5: swap
      // 1e6: bipush 1
      // 1e7: swap
      // 1e8: aastore
      // 1e9: dup_x1
      // 1ea: swap
      // 1eb: bipush 0
      // 1ec: swap
      // 1ed: aastore
      // 1ee: ldc2_w 6322857780077030146
      // 1f1: lload 6
      // 1f3: invokedynamic ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: aload 8
      // 1fa: ldc2_w 6322587714240121072
      // 1fd: lload 6
      // 1ff: invokedynamic ñ (Ljava/lang/Object;JJ)V bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 204: aload 8
      // 206: fload 5
      // 208: fload 2
      // 209: ldc_w 62.0
      // 20c: fadd
      // 20d: ldc2_w 6321369794412887203
      // 210: lload 6
      // 212: invokedynamic ñ (Ljava/lang/Object;FFJJ)V bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 217: aload 8
      // 219: ldc_w -1.5707964
      // 21c: ldc2_w 6315241322299778598
      // 21f: lload 6
      // 221: invokedynamic ñ (Ljava/lang/Object;FJJ)V bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: aload 8
      // 228: fconst_1
      // 229: ldc2_w 6315431307162360096
      // 22c: lload 6
      // 22e: invokedynamic ñ (Ljava/lang/Object;FJJ)V bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 233: aload 8
      // 235: fconst_0
      // 236: fconst_0
      // 237: ldc_w 6.0
      // 23a: bipush 3
      // 23b: ldc_w 0.8
      // 23e: aload 4
      // 240: lload 9
      // 242: fload 3
      // 243: bipush 3
      // 244: anewarray 331
      // 247: dup_x1
      // 248: swap
      // 249: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 24c: bipush 2
      // 24d: swap
      // 24e: aastore
      // 24f: dup_x2
      // 250: dup_x2
      // 251: pop
      // 252: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 255: bipush 1
      // 256: swap
      // 257: aastore
      // 258: dup_x1
      // 259: swap
      // 25a: bipush 0
      // 25b: swap
      // 25c: aastore
      // 25d: ldc2_w 6315293800658450931
      // 260: lload 6
      // 262: invokedynamic ö (Ljava/lang/Object;JJ)La/Is; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 267: ldc2_w 6322934967086460182
      // 26a: lload 6
      // 26c: invokedynamic ñ (Ljava/lang/Object;FFFIFLjava/lang/Object;JJ)V bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 271: aload 8
      // 273: ldc2_w 6316112125795570953
      // 276: lload 6
      // 278: invokedynamic ñ (Ljava/lang/Object;JJ)V bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27d: aload 8
      // 27f: aload 16
      // 281: fload 5
      // 283: aload 16
      // 285: ldc2_w 6320904629147589524
      // 288: lload 6
      // 28a: invokedynamic ñ (Ljava/lang/Object;JJ)F bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28f: fconst_2
      // 290: fdiv
      // 291: fsub
      // 292: fload 2
      // 293: ldc_w 72.0
      // 296: fadd
      // 297: aload 4
      // 299: aload 4
      // 29b: getstatic a/Ox.xV La/IO;
      // 29e: ldc2_w 6315718397456351979
      // 2a1: lload 6
      // 2a3: invokedynamic ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pD; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a8: fload 3
      // 2a9: f2d
      // 2aa: ldc2_w 6315331171249500473
      // 2ad: lload 6
      // 2af: invokedynamic ñ (Ljava/lang/Object;DJJ)La/pD; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b4: ldc2_w 6322515563568008321
      // 2b7: lload 6
      // 2b9: invokedynamic ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2be: ldc2_w 6320969264272955624
      // 2c1: lload 6
      // 2c3: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;FFLjava/lang/Object;JJ)V bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c8: return
      // try (60 -> 67): 68 a/Pl
      // try (64 -> 73): 74 a/Pl
   }

   private void h(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast a/KN
      // 007: astore 9
      // 009: dup
      // 00a: bipush 2
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: dup
      // 014: bipush 3
      // 015: aaload
      // 016: checkcast java/lang/Float
      // 019: invokevirtual java/lang/Float.floatValue ()F
      // 01c: fstore 10
      // 01e: dup
      // 01f: bipush 4
      // 020: aaload
      // 021: checkcast java/lang/Float
      // 024: invokevirtual java/lang/Float.floatValue ()F
      // 027: fstore 7
      // 029: dup
      // 02a: bipush 5
      // 02b: aaload
      // 02c: checkcast java/lang/Float
      // 02f: invokevirtual java/lang/Float.floatValue ()F
      // 032: fstore 5
      // 034: dup
      // 035: bipush 1
      // 036: aaload
      // 037: checkcast a/Po
      // 03a: astore 8
      // 03c: dup
      // 03d: bipush 6
      // 03f: aaload
      // 040: checkcast java/lang/Float
      // 043: invokevirtual java/lang/Float.floatValue ()F
      // 046: fstore 4
      // 048: dup
      // 049: bipush 7
      // 04b: aaload
      // 04c: checkcast java/lang/Float
      // 04f: invokevirtual java/lang/Float.floatValue ()F
      // 052: fstore 6
      // 054: pop
      // 055: getstatic a/Ox.ab J
      // 058: lload 2
      // 059: lxor
      // 05a: lstore 2
      // 05b: lload 2
      // 05c: dup2
      // 05d: ldc2_w 23707608469375
      // 060: lxor
      // 061: lstore 11
      // 063: dup2
      // 064: ldc2_w 78193586297304
      // 067: lxor
      // 068: lstore 13
      // 06a: dup2
      // 06b: ldc2_w 95388615720704
      // 06e: lxor
      // 06f: lstore 15
      // 071: dup2
      // 072: ldc2_w 68121288958351
      // 075: lxor
      // 076: lstore 17
      // 078: pop2
      // 079: aload 0
      // 07a: getfield a/Ox.xO La/Mk;
      // 07d: ldc2_w -1222977981343586115
      // 080: lload 2
      // 081: invokedynamic ñ (Ljava/lang/Object;JJ)F bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: fconst_0
      // 087: fconst_1
      // 088: invokestatic java/lang/Math.clamp (FFF)F
      // 08b: ldc_w 100.0
      // 08e: fmul
      // 08f: fstore 20
      // 091: fload 20
      // 093: f2d
      // 094: invokestatic java/lang/Math.floor (D)D
      // 097: d2i
      // 098: istore 21
      // 09a: ldc2_w -1220665293857594825
      // 09d: lload 2
      // 09e: invokedynamic P (JJ)La/IL; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: fload 20
      // 0a5: iload 21
      // 0a7: i2f
      // 0a8: fsub
      // 0a9: f2d
      // 0aa: ldc2_w -1223122313381250970
      // 0ad: lload 2
      // 0ae: invokedynamic ñ (Ljava/lang/Object;DJJ)D bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: d2f
      // 0b4: fstore 22
      // 0b6: fload 4
      // 0b8: ldc_w 31.0
      // 0bb: fadd
      // 0bc: fstore 23
      // 0be: ldc2_w -1220983670717658871
      // 0c1: lload 2
      // 0c2: invokedynamic ö (JJ)[Ljava/lang/String; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: bipush 0
      // 0c8: istore 24
      // 0ca: astore 19
      // 0cc: iload 24
      // 0ce: sipush 286
      // 0d1: ldc2_w 694695506822013619
      // 0d4: lload 2
      // 0d5: lxor
      // 0d6: invokedynamic i (IJ)I bsm=a/Ox.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: if_icmpgt 369
      // 0de: fload 10
      // 0e0: iload 24
      // 0e2: i2f
      // 0e3: fload 20
      // 0e5: fsub
      // 0e6: ldc_w 8.0
      // 0e9: fmul
      // 0ea: fadd
      // 0eb: fstore 25
      // 0ed: lconst_1
      // 0ee: lload 2
      // 0ef: lcmp
      // 0f0: ifgt 0f8
      // 0f3: aload 19
      // 0f5: ifnull 364
      // 0f8: fload 25
      // 0fa: fload 7
      // 0fc: fcmpg
      // 0fd: iflt 361
      // 100: goto 10d
      // 103: ldc2_w -1222492763660580967
      // 106: lload 2
      // 107: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: athrow
      // 10d: fload 25
      // 10f: aload 19
      // 111: ifnull 166
      // 114: goto 121
      // 117: ldc2_w -1222492763660580967
      // 11a: lload 2
      // 11b: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: athrow
      // 121: fload 5
      // 123: lload 2
      // 124: lconst_1
      // 125: lcmp
      // 126: ifle 156
      // 129: fcmpl
      // 12a: ifle 14c
      // 12d: goto 13a
      // 130: ldc2_w -1222492763660580967
      // 133: lload 2
      // 134: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: athrow
      // 13a: aload 19
      // 13c: ifnonnull 361
      // 13f: goto 14c
      // 142: ldc2_w -1222492763660580967
      // 145: lload 2
      // 146: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: athrow
      // 14c: fload 25
      // 14e: fload 7
      // 150: fsub
      // 151: fload 5
      // 153: fload 25
      // 155: fsub
      // 156: invokestatic java/lang/Math.min (FF)F
      // 159: goto 166
      // 15c: ldc2_w -1222492763660580967
      // 15f: lload 2
      // 160: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: athrow
      // 166: fstore 26
      // 168: iload 24
      // 16a: lconst_0
      // 16b: lload 2
      // 16c: lcmp
      // 16d: ifgt 179
      // 170: i2f
      // 171: aload 19
      // 173: ifnull 197
      // 176: fload 20
      // 178: fcmpg
      // 179: ifgt 19a
      // 17c: goto 189
      // 17f: ldc2_w -1222492763660580967
      // 182: lload 2
      // 183: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: athrow
      // 189: fconst_1
      // 18a: goto 197
      // 18d: ldc2_w -1222492763660580967
      // 190: lload 2
      // 191: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: athrow
      // 197: goto 19d
      // 19a: ldc_w 0.35
      // 19d: fstore 27
      // 19f: ldc_w 5.0
      // 1a2: iload 24
      // 1a4: lload 2
      // 1a5: lconst_0
      // 1a6: lcmp
      // 1a7: ifle 1d4
      // 1aa: aload 19
      // 1ac: ifnull 1d4
      // 1af: iload 21
      // 1b1: if_icmpne 1d2
      // 1b4: goto 1c1
      // 1b7: ldc2_w -1222492763660580967
      // 1ba: lload 2
      // 1bb: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: athrow
      // 1c1: fconst_1
      // 1c2: fload 22
      // 1c4: fsub
      // 1c5: goto 1eb
      // 1c8: ldc2_w -1222492763660580967
      // 1cb: lload 2
      // 1cc: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: athrow
      // 1d2: iload 24
      // 1d4: iload 21
      // 1d6: bipush 1
      // 1d7: iadd
      // 1d8: if_icmpne 1ea
      // 1db: fload 22
      // 1dd: goto 1eb
      // 1e0: ldc2_w -1222492763660580967
      // 1e3: lload 2
      // 1e4: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: athrow
      // 1ea: fconst_0
      // 1eb: fmul
      // 1ec: fstore 28
      // 1ee: aload 19
      // 1f0: fload 26
      // 1f2: bipush 1
      // 1f3: anewarray 331
      // 1f6: dup_x1
      // 1f7: swap
      // 1f8: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1fb: bipush 0
      // 1fc: swap
      // 1fd: aastore
      // 1fe: ldc2_w -1221275091422039619
      // 201: lload 2
      // 202: invokedynamic ö (Ljava/lang/Object;JJ)F bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 207: fstore 29
      // 209: lload 13
      // 20b: aload 9
      // 20d: fload 29
      // 20f: bipush 3
      // 210: anewarray 331
      // 213: dup_x1
      // 214: swap
      // 215: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 218: bipush 2
      // 219: swap
      // 21a: aastore
      // 21b: dup_x1
      // 21c: swap
      // 21d: bipush 1
      // 21e: swap
      // 21f: aastore
      // 220: dup_x2
      // 221: dup_x2
      // 222: pop
      // 223: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 226: bipush 0
      // 227: swap
      // 228: aastore
      // 229: ldc2_w -1222152184348443881
      // 22c: lload 2
      // 22d: invokedynamic ö (Ljava/lang/Object;JJ)V bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: lload 2
      // 233: lconst_0
      // 234: lcmp
      // 235: iflt 366
      // 238: aload 9
      // 23a: fload 25
      // 23c: ldc_w 1.5
      // 23f: fsub
      // 240: fload 23
      // 242: fload 28
      // 244: fconst_2
      // 245: fdiv
      // 246: fsub
      // 247: ldc_w 3.0
      // 24a: ldc_w 22.0
      // 24d: fload 28
      // 24f: fadd
      // 250: getstatic a/Ox.xT La/G4;
      // 253: aload 8
      // 255: fload 6
      // 257: fload 27
      // 259: fmul
      // 25a: fload 26
      // 25c: bipush 1
      // 25d: anewarray 331
      // 260: dup_x1
      // 261: swap
      // 262: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 265: bipush 0
      // 266: swap
      // 267: aastore
      // 268: ldc2_w -1222845054377266997
      // 26b: lload 2
      // 26c: invokedynamic ö (Ljava/lang/Object;JJ)F bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 271: fmul
      // 272: lload 15
      // 274: dup2_x1
      // 275: pop2
      // 276: bipush 3
      // 277: anewarray 331
      // 27a: dup_x1
      // 27b: swap
      // 27c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 27f: bipush 2
      // 280: swap
      // 281: aastore
      // 282: dup_x2
      // 283: dup_x2
      // 284: pop
      // 285: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 288: bipush 1
      // 289: swap
      // 28a: aastore
      // 28b: dup_x1
      // 28c: swap
      // 28d: bipush 0
      // 28e: swap
      // 28f: aastore
      // 290: ldc2_w -1219799729299029691
      // 293: lload 2
      // 294: invokedynamic ö (Ljava/lang/Object;JJ)La/Is; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 299: ldc2_w -1220014608543105994
      // 29c: lload 2
      // 29d: invokedynamic ñ (Ljava/lang/Object;FFFFLjava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a2: ifnull 364
      // 2a5: aload 9
      // 2a7: fload 29
      // 2a9: lload 11
      // 2ab: bipush 3
      // 2ac: anewarray 331
      // 2af: dup_x2
      // 2b0: dup_x2
      // 2b1: pop
      // 2b2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2b5: bipush 2
      // 2b6: swap
      // 2b7: aastore
      // 2b8: dup_x1
      // 2b9: swap
      // 2ba: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2bd: bipush 1
      // 2be: swap
      // 2bf: aastore
      // 2c0: dup_x1
      // 2c1: swap
      // 2c2: bipush 0
      // 2c3: swap
      // 2c4: aastore
      // 2c5: ldc2_w -1220429206189715090
      // 2c8: lload 2
      // 2c9: invokedynamic ö (Ljava/lang/Object;JJ)V bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ce: iload 24
      // 2d0: bipush 5
      // 2d1: irem
      // 2d2: ifne 361
      // 2d5: goto 2e2
      // 2d8: ldc2_w -1222492763660580967
      // 2db: lload 2
      // 2dc: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e1: athrow
      // 2e2: aload 0
      // 2e3: lload 17
      // 2e5: aload 9
      // 2e7: aload 8
      // 2e9: iload 24
      // 2eb: fload 25
      // 2ed: fload 4
      // 2ef: ldc_w 15.0
      // 2f2: fadd
      // 2f3: fload 7
      // 2f5: fload 5
      // 2f7: fload 6
      // 2f9: fload 27
      // 2fb: fmul
      // 2fc: ldc_w 0.9
      // 2ff: fmul
      // 300: bipush 9
      // 302: anewarray 331
      // 305: dup_x1
      // 306: swap
      // 307: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 30a: bipush 8
      // 30c: swap
      // 30d: aastore
      // 30e: dup_x1
      // 30f: swap
      // 310: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 313: bipush 7
      // 315: swap
      // 316: aastore
      // 317: dup_x1
      // 318: swap
      // 319: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 31c: bipush 6
      // 31e: swap
      // 31f: aastore
      // 320: dup_x1
      // 321: swap
      // 322: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 325: bipush 5
      // 326: swap
      // 327: aastore
      // 328: dup_x1
      // 329: swap
      // 32a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 32d: bipush 4
      // 32e: swap
      // 32f: aastore
      // 330: dup_x1
      // 331: swap
      // 332: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 335: bipush 3
      // 336: swap
      // 337: aastore
      // 338: dup_x1
      // 339: swap
      // 33a: bipush 2
      // 33b: swap
      // 33c: aastore
      // 33d: dup_x1
      // 33e: swap
      // 33f: bipush 1
      // 340: swap
      // 341: aastore
      // 342: dup_x2
      // 343: dup_x2
      // 344: pop
      // 345: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 348: bipush 0
      // 349: swap
      // 34a: aastore
      // 34b: ldc2_w -1221608096081664935
      // 34e: lload 2
      // 34f: invokedynamic ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 354: goto 361
      // 357: ldc2_w -1222492763660580967
      // 35a: lload 2
      // 35b: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 360: athrow
      // 361: iinc 24 1
      // 364: aload 19
      // 366: ifnonnull 0cc
      // 369: return
      // try (129 -> 135): 136 a/Pl
      // try (131 -> 143): 144 a/Pl
      // try (140 -> 155): 156 a/Pl
      // try (148 -> 162): 163 a/Pl
      // try (160 -> 174): 175 a/Pl
      // try (180 -> 191): 192 a/Pl
      // try (188 -> 197): 198 a/Pl
      // try (205 -> 215): 216 a/Pl
      // try (213 -> 224): 224 a/Pl
      // try (229 -> 235): 235 a/Pl
      // try (256 -> 377): 378 a/Pl
      // try (347 -> 456): 457 a/Pl
   }

   private void o(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 6
      // 004: aaload
      // 005: checkcast java/lang/Float
      // 008: invokevirtual java/lang/Float.floatValue ()F
      // 00b: fstore 6
      // 00d: dup
      // 00e: bipush 3
      // 00f: aaload
      // 010: checkcast java/lang/Integer
      // 013: invokevirtual java/lang/Integer.intValue ()I
      // 016: istore 5
      // 018: dup
      // 019: bipush 5
      // 01a: aaload
      // 01b: checkcast java/lang/Float
      // 01e: invokevirtual java/lang/Float.floatValue ()F
      // 021: fstore 8
      // 023: dup
      // 024: bipush 2
      // 025: aaload
      // 026: checkcast a/Po
      // 029: astore 3
      // 02a: dup
      // 02b: bipush 8
      // 02d: aaload
      // 02e: checkcast java/lang/Float
      // 031: invokevirtual java/lang/Float.floatValue ()F
      // 034: fstore 9
      // 036: dup
      // 037: bipush 1
      // 038: aaload
      // 039: checkcast a/KN
      // 03c: astore 2
      // 03d: dup
      // 03e: bipush 4
      // 03f: aaload
      // 040: checkcast java/lang/Float
      // 043: invokevirtual java/lang/Float.floatValue ()F
      // 046: fstore 4
      // 048: dup
      // 049: bipush 7
      // 04b: aaload
      // 04c: checkcast java/lang/Float
      // 04f: invokevirtual java/lang/Float.floatValue ()F
      // 052: fstore 7
      // 054: dup
      // 055: bipush 0
      // 056: aaload
      // 057: checkcast java/lang/Long
      // 05a: invokevirtual java/lang/Long.longValue ()J
      // 05d: lstore 10
      // 05f: pop
      // 060: getstatic a/Ox.ab J
      // 063: lload 10
      // 065: lxor
      // 066: lstore 10
      // 068: lload 10
      // 06a: dup2
      // 06b: ldc2_w 62214666770402
      // 06e: lxor
      // 06f: lstore 12
      // 071: dup2
      // 072: ldc2_w 116580384457029
      // 075: lxor
      // 076: lstore 14
      // 078: dup2
      // 079: ldc2_w 136183816791965
      // 07c: lxor
      // 07d: lstore 16
      // 07f: pop2
      // 080: ldc2_w -607109876512304748
      // 083: lload 10
      // 085: invokedynamic ö (JJ)[Ljava/lang/String; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: aload 0
      // 08b: getfield a/Ox.x_ La/a1;
      // 08e: astore 19
      // 090: astore 18
      // 092: aload 19
      // 094: ifnonnull 0a3
      // 097: return
      // 098: ldc2_w -606305533656391932
      // 09b: lload 10
      // 09d: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: athrow
      // 0a3: aload 0
      // 0a4: getfield a/Ox.xW [La/sQ;
      // 0a7: iload 5
      // 0a9: bipush 5
      // 0aa: idiv
      // 0ab: aaload
      // 0ac: iload 5
      // 0ae: invokestatic java/lang/Integer.toString (I)Ljava/lang/String;
      // 0b1: aload 19
      // 0b3: ldc2_w -606237723636544605
      // 0b6: lload 10
      // 0b8: invokedynamic ñ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)La/gP; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: astore 20
      // 0bf: fload 4
      // 0c1: aload 20
      // 0c3: ldc2_w -607009014395143233
      // 0c6: lload 10
      // 0c8: invokedynamic ñ (Ljava/lang/Object;JJ)F bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: fconst_2
      // 0ce: fdiv
      // 0cf: fsub
      // 0d0: fstore 21
      // 0d2: fload 21
      // 0d4: fload 6
      // 0d6: fsub
      // 0d7: fload 7
      // 0d9: fload 21
      // 0db: fsub
      // 0dc: aload 20
      // 0de: ldc2_w -607009014395143233
      // 0e1: lload 10
      // 0e3: invokedynamic ñ (Ljava/lang/Object;JJ)F bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: fsub
      // 0e9: invokestatic java/lang/Math.min (FF)F
      // 0ec: fstore 22
      // 0ee: fload 22
      // 0f0: aload 18
      // 0f2: ifnull 12c
      // 0f5: fconst_0
      // 0f6: fcmpg
      // 0f7: ifge 114
      // 0fa: goto 108
      // 0fd: ldc2_w -606305533656391932
      // 100: lload 10
      // 102: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: athrow
      // 108: return
      // 109: ldc2_w -606305533656391932
      // 10c: lload 10
      // 10e: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: athrow
      // 114: fload 22
      // 116: bipush 1
      // 117: anewarray 331
      // 11a: dup_x1
      // 11b: swap
      // 11c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 11f: bipush 0
      // 120: swap
      // 121: aastore
      // 122: ldc2_w -607979503984465632
      // 125: lload 10
      // 127: invokedynamic ö (Ljava/lang/Object;JJ)F bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: fstore 23
      // 12e: lload 14
      // 130: aload 2
      // 131: fload 23
      // 133: bipush 3
      // 134: anewarray 331
      // 137: dup_x1
      // 138: swap
      // 139: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 13c: bipush 2
      // 13d: swap
      // 13e: aastore
      // 13f: dup_x1
      // 140: swap
      // 141: bipush 1
      // 142: swap
      // 143: aastore
      // 144: dup_x2
      // 145: dup_x2
      // 146: pop
      // 147: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 14a: bipush 0
      // 14b: swap
      // 14c: aastore
      // 14d: ldc2_w -605973796591410294
      // 150: lload 10
      // 152: invokedynamic ö (Ljava/lang/Object;JJ)V bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: aload 2
      // 158: aload 20
      // 15a: fload 21
      // 15c: fload 8
      // 15e: aload 3
      // 15f: fload 9
      // 161: fload 22
      // 163: bipush 1
      // 164: anewarray 331
      // 167: dup_x1
      // 168: swap
      // 169: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 16c: bipush 0
      // 16d: swap
      // 16e: aastore
      // 16f: ldc2_w -604966706754361258
      // 172: lload 10
      // 174: invokedynamic ö (Ljava/lang/Object;JJ)F bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: fmul
      // 17a: lload 16
      // 17c: dup2_x1
      // 17d: pop2
      // 17e: bipush 3
      // 17f: anewarray 331
      // 182: dup_x1
      // 183: swap
      // 184: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 187: bipush 2
      // 188: swap
      // 189: aastore
      // 18a: dup_x2
      // 18b: dup_x2
      // 18c: pop
      // 18d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 190: bipush 1
      // 191: swap
      // 192: aastore
      // 193: dup_x1
      // 194: swap
      // 195: bipush 0
      // 196: swap
      // 197: aastore
      // 198: ldc2_w -608184406065309224
      // 19b: lload 10
      // 19d: invokedynamic ö (Ljava/lang/Object;JJ)La/Is; bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: ldc2_w -606932826132809533
      // 1a5: lload 10
      // 1a7: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;FFLjava/lang/Object;JJ)V bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: aload 2
      // 1ad: fload 23
      // 1af: lload 12
      // 1b1: bipush 3
      // 1b2: anewarray 331
      // 1b5: dup_x2
      // 1b6: dup_x2
      // 1b7: pop
      // 1b8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1bb: bipush 2
      // 1bc: swap
      // 1bd: aastore
      // 1be: dup_x1
      // 1bf: swap
      // 1c0: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1c3: bipush 1
      // 1c4: swap
      // 1c5: aastore
      // 1c6: dup_x1
      // 1c7: swap
      // 1c8: bipush 0
      // 1c9: swap
      // 1ca: aastore
      // 1cb: ldc2_w -608822674771883533
      // 1ce: lload 10
      // 1d0: invokedynamic ö (Ljava/lang/Object;JJ)V bsm=a/Ox.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d5: return
      // try (79 -> 82): 82 a/Pl
      // try (121 -> 127): 128 a/Pl
      // try (124 -> 133): 133 a/Pl
   }

   private static float M(Object[] var0) {
      float var1 = (Float)var0[0];
      return 10.0F * (1.0F - Math.clamp(var1 / 44.0F, 0.0F, 1.0F));
   }

   private static float z(Object[] var0) {
      float var1 = (Float)var0[0];
      return 1.0F - 0.9F * (1.0F - Math.clamp(var1 / 44.0F, 0.0F, 1.0F));
   }

   private static void B(Object[] var0) {
      float var2 = (Float)var0[2];
      long var3 = (Long)var0[0];
      var3 = ab ^ var3;

      try {
         if (var2 > 0.1F) {
            d<"ñ">((KN)var0[1], 1.0F, var2, 5753919156438415568L, var3);
         }
      } catch (Pl var5) {
         throw d<"ö">(var5, 5747299823759599443L, var3);
      }
   }

   private static void Q(Object[] var0) {
      long var1 = (Long)var0[2];
      float var3 = (Float)var0[1];
      var1 = ab ^ var1;

      try {
         if (var3 > 0.1F) {
            d<"ñ">((KN)var0[0], -2775242965704401966L, var1);
         }
      } catch (Pl var4) {
         throw d<"ö">(var4, -2781588293548985868L, var1);
      }
   }

   private static Is q(Object[] var0) {
      long var1 = (Long)var0[1];
      float var4 = (Float)var0[2];
      Po var3 = (Po)var0[0];
      var1 = ab ^ var1;
      pD var5 = d<"ñ">(var3, xa, 2954852422764166223L, var1);
      return d<"ñ">(var3, d<"ñ">(var5, var4, 2954606313075724189L, var1), 2961777135445864997L, var1);
   }

   static {
      long var11 = ab ^ 113210133503526L;
      c();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[13];
      int var3 = 0;
      String var4 = "fîÊJð·¡T\bp¡Ù*ZðÀ\u001aÏ\nH\u0086s¯Ü\nµ\u009dÞðÃ/d\u001e2¤*1rU$WýøG\u0006\u0018¦¸L}\u0000Û¼t\fð4\u001fPNýÁã»¯äX\u001bA\"Å¨#\u000fÀÂ<¿º4\u00936O\u009eF0\u009d\u0000";
      int var5 = "fîÊJð·¡T\bp¡Ù*ZðÀ\u001aÏ\nH\u0086s¯Ü\nµ\u009dÞðÃ/d\u001e2¤*1rU$WýøG\u0006\u0018¦¸L}\u0000Û¼t\fð4\u001fPNýÁã»¯äX\u001bA\"Å¨#\u000fÀÂ<¿º4\u00936O\u009eF0\u009d\u0000"
         .length();
      byte var2 = 0;

      label23:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var14 = var6;
         var10001 = var3++;
         long var17 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var8 = var17;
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
            long var21 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var2 >= var5) {
                     bb = var6;
                     db = new ConcurrentHashMap();
                     xa = new IO(d<"P">(2821376793238143037L, var11), 1.0F);
                     xV = new IO(d<"P">(2826738105779930182L, var11), 1.0F);
                     xT = d<"ö">(1.5, 2823032152294362016L, var11);
                     xM = d<"ö">(20.0, 2823032152294362016L, var11);
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "kceú\u0087ûb-ËøÞs\u009d»jß";
                  var5 = "kceú\u0087ûb-ËøÞs\u009d»jß".length();
                  var2 = 0;
            }

            byte var16 = var2;
            var2 += 8;
            var7 = var4.substring(var16, var2).getBytes("ISO-8859-1");
            var14 = var6;
            var10001 = var3++;
            var17 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 19638;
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
         throw new RuntimeException("a/Ox", var15);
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
         throw new RuntimeException("a/Ox" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 13;
         case 1 -> 21;
         case 2 -> 22;
         case 3 -> 16;
         case 4 -> 47;
         case 5 -> 55;
         case 6 -> 15;
         case 7 -> 52;
         case 8 -> 56;
         case 9 -> 11;
         case 10 -> 36;
         case 11 -> 58;
         case 12 -> 20;
         case 13 -> 4;
         case 14 -> 51;
         case 15 -> 3;
         case 16 -> 7;
         case 17 -> 30;
         case 18 -> 33;
         case 19 -> 50;
         case 20 -> 9;
         case 21 -> 39;
         case 22 -> 62;
         case 23 -> 12;
         case 24 -> 38;
         case 25 -> 44;
         case 26 -> 37;
         case 27 -> 34;
         case 28 -> 48;
         case 29 -> 17;
         case 30 -> 25;
         case 31 -> 35;
         case 32 -> 32;
         case 33 -> 59;
         case 34 -> 0;
         case 35 -> 27;
         case 36 -> 8;
         case 37 -> 10;
         case 38 -> 6;
         case 39 -> 49;
         case 40 -> 2;
         case 41 -> 45;
         case 42 -> 29;
         case 43 -> 53;
         case 44 -> 1;
         case 45 -> 5;
         case 46 -> 54;
         case 47 -> 28;
         case 48 -> 41;
         case 49 -> 18;
         case 50 -> 14;
         case 51 -> 31;
         case 52 -> 23;
         case 53 -> 46;
         case 54 -> 26;
         case 55 -> 57;
         case 56 -> 60;
         case 57 -> 63;
         case 58 -> 40;
         case 59 -> 43;
         case 60 -> 61;
         case 61 -> 19;
         case 62 -> 24;
         default -> 42;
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
      gb[0] = "H<T\b";
      gb[1] = float.class;
      ib[1] = "java/lang/Float";
      gb[2] = "?+3\u0003";
      gb[3] = "?)i/";
      gb[4] = "J\u0016>G";
      gb[5] = "cv\u0001}";
      gb[6] = void.class;
      ib[6] = "java/lang/Void";
      gb[7] = "}\f7-";
      gb[8] = "1}'/\thD], \u0018'%S'+\u001c}Q";
      gb[9] = "\u0011\u0004\u001bn";
      gb[10] = "$y.@";
      gb[11] = "9O\u001a(";
      gb[12] = "IWra";
      gb[13] = "\t}|-";
      gb[14] = "iF\u000f2";
      gb[15] = "v\u0001\"{";
      gb[16] = "FJ0)";
      gb[17] = "\u001bi>K";
      gb[18] = boolean.class;
      ib[18] = "java/lang/Boolean";
      gb[19] = "84~\u0015";
      gb[20] = "h)^W";
      gb[21] = int.class;
      ib[21] = "java/lang/Integer";
      gb[22] = "}v\u001b7";
      gb[23] = double.class;
      ib[23] = "java/lang/Double";
      gb[24] = "\u0018\u001d\u0011G";
      gb[25] = "w\u0015\t\u0007";
      gb[26] = "9t\u0005\\lLLT\u000eS}\u00031L\u001dTtJY";
      gb[27] = "\u0007Y\u0013=2Nry\u00182#\u0001\u000fa\u000b5*Hg";
      gb[28] = "]A\u000e\u001eGM(a\u0005\u0011V\u0002Io\u000e\u001aRX=";
      gb[29] = "j\f:|M]\u001f,1s\\\u0012~\":xXH\n";
      gb[30] = "XU:8\t!-u17\u0018nL{:<\u001c48";
      gb[31] = "#n\u00060\u0007=VN\r?\u0016r7@\u00064\u0012(C";
      gb[32] = "bE.=x7\u0017e%2ixvk.9m\"\u0002";
      gb[33] = "jh&[@\u001d\u001fH-TQR~F&_U\b\n";
      gb[34] = "u4(\u0011";
      gb[35] = "`3\u0014N";
      gb[36] = "pX\u000b\b";
      gb[37] = "95\u0019g`B2:\b(\u001dZ!=\u0001a";
      gb[38] = "F2B\"";
      gb[39] = "BBH+*";
      gb[40] = "\u0017G\u0018L3:bg\u0013C\"u\u0003i\u0018H&/w";
      gb[41] = "29Q\u0014";
      gb[42] = "Fennr\tMj\u007f!\u001f\rMvKj-\u0010Ij{j";
      gb[43] = "Y[bD";
      gb[44] = "R|26";
      gb[45] = "[Z\u0011\u0010";
      gb[46] = "(\"\u001a]";
      gb[47] = "\u001d\u0014yR7g\u0016\u001bh\u001dVi\u001d\u0010lG";
      gb[48] = "\tO\u001f\u0000\n\u001c\u001aML\\3]cTQ\u001b\u0002\u001f\rUL\u0014\u0003%_ZN\u0007REY\u000e\u0010]3";
      gb[49] = "\u0013\u001e]l\u007fEW\u001eTh\u001cz.XQ}wVKB@.";
      gb[50] = "oi\u0018Lz/%qO\rJ#TsB\u001a!\"1iSIJ\u007f1lB\u0017*ye2\u0018v";
      gb[51] = "sj(u\u001co#c-jfGB\u007fsf\rc:i*w\u001d\u000e+:{?\u000b69y&uf";
      gb[52] = "\u0012\u001f[:\u00111X\u0007\f{!\f)\u0005\u0001lJ<L\u001f\u0010?!aL\u001a\u0001aAg\u0018D[\u0000";
      gb[53] = "G8\u0006\u000e_AV;\u0007nH?S`\t\u0012\r\u0007BcH\u00101VH#\b\u0010\b]Pe\u0007n";
      gb[54] = "\r0ccH@\u001fs>)%\u0013dbb?\u0015\n\u0001`65\u001ex\r0ccH@\u001fs>)%";
      gb[55] = "z4_\u001b=\u00150,\bZ\r+A.\u0005Mf\u0018$4\u0014\u001e\rE$1\u0005@mCpo_!";
      gb[56] = "{G\u001a\r\u0011,jD\u001bm\u0004RkFH\u0006\u001e7qW\u001bm";
      gb[57] = "\u000eG_)_fD_\bhor5\u001e\u0003s\fkU\u0018W-V\n";
      gb[58] = "\f\ndcH\u0017F\u00123\"x!7\u0010>5\u0013\u001aR\n/fx\u0004T\u000368\u001d\u001eEP]&\u001b\u0017\\\u000e8<\nD7\u0010>5\u0013\u001aR\n/fxKE_&c\u0011K\rQ>Y\u0011\u001bN_#`\u001a\u0003\bP]e\u001d\u001bT\u000e=cIE\u000eo";
      gb[59] = "\u001biH\u0018\u007fQ\u0017e^\u0007\u0002Xe~F\u0000}C\nrJ\u0016b";
      gb[60] = "X3]H\u000e+I0\\(9ULkRT\\m]h\u0013V`iR1\u0000I\u0000o\u0006oZ(";
      gb[61] = "#vW,u\u0000in\u0000mE\b\u0018l\rz.\r}v\u001c)E\u0013{\u007f\u0005w \tj,n* \f{r\u000e,tR!\u0013";
      gb[62] = "\nd[*sIH!I/O?qf[2(\u0018O&C0pr";
      gb[63] = "mOKksks@\u00147\u0002t\u0001A\u0014nxxo\u001c\u001awp\u0013lJ\u001cnb)n@\u0017|\u0002\u007fb\u001d\u0016vzamBJ\u0007";
      gb[64] = "9\u001c\u0004\u001f\u001a\u0011\u007f\u0014U\u001d\u007foG[\u0006C\u0018Kx\u001d\u000e\u0012\u001a";
      gb[65] = "mF-+J}/\u0001x\"q\u007fS\u0004 7\u001cu\"\u000b3=\u001e";
      gb[66] = "n\u0004\u001dX`6nL\u0013@Z\u001f^F_\u0013!e7F\u0017\u001d9";
      gb[67] = "\u000e\u00146\u001b}`\b\u0014k\u0014\u0007o4\u001af\r7~Q\u00182\u0007<\f\u000e\u00146\u001b}`\b\u0014k\u0014\u0007";
      gb[68] = "n*\u0015KN\u00154-_R \"\u000e-]DB\u000brt\u0006NCz";
      gb[69] = "\u001e\u001a\fc\u001e|A\f\u0003~ndy\u0003\u0012`\u0005b\u001c\u0019\u00033n";
      gb[70] = "dy~B|(oy~\u0002\u0016&\u0002$tG,ynnl\u0010mIeyl\u0011f6:oc\f\u00166asz\u001fs,p \u0011\u0001u%i~t\u001bdv\u0002vq\u0007&7;}iA)I>zq\u001dw)8./G\u0016";
      gb[71] = "][{|\u0001\u0013\u0017C,=1\u001cfA!*Z\u001e\u0003[0y1C\u0003^!'QEW\u0000{F";
      gb[72] = "\u0013sW\u0005Ox\u0002pVed\u0006\u0007+X\u0019\u001d>\u0016(\u0019\u001b!y\u001f}\u0002\u0004Dc\u000e.i";
      gb[73] = "5Sz HTp\ti%)fH\u001284CU(Wb'F";
      gb[74] = "s\fl6N]#\u0005i)4mB\u001c28^]\"Yh+[<=\u0002b-UY'\u00131FJ\u0005y\u0006ky\f\r(\u0004\u000e-KCs[`,VLrac RU\"[a*YGB\u0018szJV:\fj/Z<";
      gb[75] = "\u00052\u0017D\u0001H\u00141\u0016$.6\u0011j\u0018XS\u000e\u0000iYZo\n\u000f0JE\u000f\f[n\u0010$";
      gb[76] = "y6VP'73.\u0001\u0011\u00179B,\f\u0006|:'6\u001dU\u0017$!?\u0004\u000br>0loVr;!2\u000fP&e{S";
      gb[77] = "cHE\\N$!\u000f\u0010Uu\u0012]\nH@\u0018,,\u0005[J\u001a";
      gb[78] = "$+\u00007v\u001f5(\u0001W@a4*R<y\u0004.;\u0001W";
      gb[79] = "\fV\t\u001bQ8\u0000Z\u001f\u0004,/rA\u0007\u0003S*\u001dM\u000b\u0015L";
      gb[80] = "\b5Fo\t}\u00035F/cQn+Nk\u001buR1J1R\u001c\u0017.\u0015-\td\u00037@=c{\b.F#\u001c$\u001e![S";
      gb[81] = "#\u0002K|X'i\u001a\u001c=h9\u0018\rB)\u0006r{\u001aH,UKg\u0004\u001e-\t.}\u0015MF\u0017(t\f\u0013#\r9'g\r%\u0004 y\u0002\u00174WKg\u0004\u001e-\t.}\u0015MFX9(\u001cH/Xq&\u0004rz\r+{\u0006\u0012|Yu!g";
      gb[82] = "44*\u001e2C'6yB\u000b3^/d\u0005:@0.y\n;z";
      gb[83] = "\u0016n\u0003\u0015<|\u0007m\u0002u5\u0002\u00026\f\tn:\u00135M\u000bR>\u001cl^\u001428H2\u0004u";
      gb[84] = "$J\u0017{\u001f/5I\u0016\u001b;Q0\u0012\u0018gMi!\u0011Yeqm.HJz\u0011kz\u0016\u0010\u001b";
      gb[85] = "JY|V\u001c/@\u001bgCb\u00000\u001c:T\u0019#B\u0016xO\f";
      gb[86] = "m9\n7r\u0006|:\u000bW]x}8X<}\u001dg)\u000bWc\u001bn0U2y\n=[\b2|\u001bc;\u000ef\"A\u0002";
      gb[87] = "SI\u000e\r\u0019y\tND\u0014wI3NF\u0002\u0015gO\u0017\u001d\b\u0014\u0016\u000fI\u001e\u0007\u0016v\t\u001d@]w";
      gb[88] = "\u0007m@^d\u0005\u000em\r\u0006\u0016\u0014>*S\u0001f\u0015R,S\\io\u0004b\u000e_i\u0000Sj_\u000f\u0016";
      gb[89] = "Tf\f \u000biEe\r@\u0005\u0017@>\u0003<Y/Q=B>e+^dQ!\u0005-\n:\u000b@";
      gb[90] = "c]\u0019)m{)ENh]JXGC\u007f6v=]R,]h;TKr8r*\u0007 l>{3YEv/(XUFu4wbWL~&\u0017'[Lx<r=J\u001f\u00134w!\b^*?og\u0007 /8w;Y@)l)a8";
      gb[91] = "\u0000MJ8S\u000bJU\u001dyc#;\u0018Ls\u0007\nIP\u0011}\u0006gDK\u001fi\u0002\u0002^ZL\u0002\u001c\u0004WC\u0012g\u0006\u0015\u0004(\fa\u000f\fZM\u0016p\\gDK\u001fi\u0002\u0002^ZL\u0002S\u0015\u000bSIkS]\u0005Ks>\u0006\u0007XI\u00138RY\u0002(";
      gb[92] = "\b>\u000f\u000eSzX7\n\u0011)b9:PO\u0013v\u0001(\u0013\u0012Y\u001bP3\u0014NW\"[+RA)";
      gb[93] = "Y\u000fB\u001e%\\\u0013\u0017\u0015_\u0015jbV\u001eDvQ\u0002PJ\u001a,0";
      gb[94] = "?AD\u0010\u001c\u000euY\u0013Q,!\u0004[\u001eFG\u0003aA\u000f\u0015,\u001dgH\u0016KI\u0007v\u001b}UO\u000eoE\u0018O^]\u0004[\u001eFG\u0003aA\u000f\u0015,\u001dgH\u0016KI\u0007v\u001b}UO\u000eoE\u0018O^]\u0004M\u001dS\u001c\u001c=F\u0005\u0015\u0013b8A\u001dIM\u0002>\u0015C\u0013,";
      gb[95] = "}o&\u0016T\u0011ll'vSo|k\u007f\u0016J\u0001`k$I:\u0001tjx\u0006T\u001dt1'v";
      gb[96] = "\u001c%\u00067\u0017:\u0012!Fdr[s?\u001cf\u0019d\u0016%\r5r";
      gb[97] = "C}3Yn<E}nV\u0014\u0001y&2Id*\u0015 2\u0014k";
      gb[98] = "\u0016`\u00035BO\u0007c\u0002U^1\u00028\f)\u0010\t\u0013;M+,N\u001anV4IT\u000b==";
      gb[99] = "\u0001\u00006(\u0011=K\u0018ai!5:\u001f0kZ/H\u0015rpOQE\u0006cy@4_\u00170\u0012^2V\u000enwD#\u0005epqM:[\u0000j`\u001eQE\u0006cy@4_\u00170\u0012\u0011#\n\u001e5{\u0011k\u0004\u0006\u000f.D1Y\u0004o(\u0010o\u0003e";
      gb[100] = "sw4.xds?:6BnCj43r\u007f&h`9y\rsw4.xds?:6B";
      gb[101] = "$&{-CX  '::'[: eJ\u001ed>&9]";
      gb[102] = "P\b!{| _\u001b+y\u0006\u001eo\u0004kp6#\n\u0006?z=Q\u0000[=&t4\u0002\u000f7-\u0006";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = gb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(ib[var4], false, Ox.class.getClassLoader());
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
            var12 = f(3364851398317598L, 0L);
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
            var23 = f(3364851398317598L, 0L);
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
            var23 = f(3364851398317598L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 195 && var8 != '$' && var8 != 'P' && var8 != 219) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)gb[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 241) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 246) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)gb[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 195) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == '$') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'P') {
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
         throw new RuntimeException("a/Ox" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
