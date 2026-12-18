package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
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

public class Uw extends UU<cd> {
   public static final int q;
   private static final vQ J;
   private static final float I = -1.0F;
   private final bZ H;
   private final ri M;
   private final ri N;
   private final List<CEh> f;
   private final List<CEh> D;
   private final ZE L;
   private final Le[] R;
   private final C09[] A;
   private boolean b;
   private static final long d = odd.vG(MethodHandles.lookup().lookupClass());
   private static final String e;
   private static final long[] s;
   private static final ConcurrentMap t;
   private static final Map u;
   private static final Object[] v = new Object[15];
   private static final String[] B = new String[15];

   public Uw() {
      long var1 = d ^ 53612407054727L;
      String[] var10000 = d<"Î">(-2178236831710819219L, var1);
      super(a<"a">(26451, 5787112834920254119L ^ var1), De.k, e, cd::new);
      String[] var3 = var10000;
      this.H = new bZ(
         this,
         N9.N(
            new int[]{
               a<"a">(1447, 6873352489485428815L ^ var1),
               a<"a">(27804, 8716340017753522534L ^ var1),
               a<"a">(2348, 3378549424190710992L ^ var1),
               a<"a">(18430, 3977269352347347459L ^ var1),
               a<"a">(12391, 2677423855827606943L ^ var1)
            }
         )
      );
      bZ var10003 = this.H;
      int[] var10004 = new int[a<"a">(22034, 8405907817970220009L ^ var1)];
      var10004[0] = a<"a">(17235, 3422492069235175075L ^ var1);
      var10004[1] = a<"a">(27256, 7182300725570045835L ^ var1);
      var10004[2] = a<"a">(18365, 7144364262323989078L ^ var1);
      var10004[3] = a<"a">(27804, 8716340017753522534L ^ var1);
      var10004[4] = a<"a">(12391, 2677423855827606943L ^ var1);
      var10004[5] = a<"a">(27055, 8946710668645794896L ^ var1);
      this.M = new ri(var10003, N9.N(var10004));
      var10003 = this.H;
      var10004 = new int[a<"a">(1827, 2678218727850076873L ^ var1)];
      var10004[0] = a<"a">(27053, 2508812771017819219L ^ var1);
      var10004[1] = a<"a">(20099, 636306845611828086L ^ var1);
      var10004[2] = a<"a">(27055, 8946710668645794896L ^ var1);
      var10004[3] = a<"a">(12391, 2677423855827606943L ^ var1);
      var10004[4] = a<"a">(19028, 4589674851244025766L ^ var1);
      var10004[5] = a<"a">(18430, 3977269352347347459L ^ var1);
      var10004[a<"a">(22034, 8405907817970220009L ^ var1)] = a<"a">(27256, 7182300725570045835L ^ var1);
      var10004[a<"a">(5161, 7689465590961371600L ^ var1)] = a<"a">(20099, 636306845611828086L ^ var1);
      var10004[a<"a">(17243, 9162429374025150125L ^ var1)] = a<"a">(12391, 2677423855827606943L ^ var1);
      this.N = new ri(var10003, N9.N(var10004));
      this.f = new ArrayList<>(a<"a">(1827, 2678218727850076873L ^ var1));
      this.D = new ArrayList<>(1);
      this.L = new ZE();
      this.R = new Le[a<"a">(21200, 7420837143109320481L ^ var1)];
      this.A = new C09[a<"a">(21200, 7420837143109320481L ^ var1)];
      int var4 = 0;

      while (var4 < this.R.length) {
         this.R[var4] = this.L.s(0.0F);
         this.A[var4] = new C09(var4);
         var4++;
         if (var3 != null) {
            label20: {
               try {
                  if (d<"Î">(-2178422755803586024L, var1)) {
                     var6 = false;
                     break label20;
                  }
               } catch (Pl var5) {
                  throw d<"Î">(var5, -2178109875441833308L, var1);
               }

               var6 = true;
            }

            d<"Î">(var6, -2178503428080680685L, var1);
            break;
         }
      }
   }

   protected void P(cd param1, @Nullable z1 param2, boolean param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Uw.d J
      // 003: ldc2_w 39337494604100
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 1467885514978
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 95831140646359
      // 016: lxor
      // 017: lstore 8
      // 019: pop2
      // 01a: ldc2_w -1655554311374355282
      // 01d: lload 4
      // 01f: invokedynamic Î (JJ)[Ljava/lang/String; bsm=a/Uw.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: aload 0
      // 025: invokevirtual a/Uw.u ()V
      // 028: astore 15
      // 02a: aload 0
      // 02b: aload 0
      // 02c: invokevirtual a/Uw.O ()Z
      // 02f: ifeq 079
      // 032: aload 2
      // 033: ifnull 079
      // 036: goto 044
      // 039: ldc2_w -1655389936240893337
      // 03c: lload 4
      // 03e: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uw.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: athrow
      // 044: invokestatic a/ia.N ()La/ia;
      // 047: invokeinterface a/ia.g ()La/eq; 1
      // 04c: invokeinterface a/eq.b ()Z 1
      // 051: aload 15
      // 053: ifnonnull 076
      // 056: goto 064
      // 059: ldc2_w -1655389936240893337
      // 05c: lload 4
      // 05e: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uw.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: athrow
      // 064: ifne 079
      // 067: goto 075
      // 06a: ldc2_w -1655389936240893337
      // 06d: lload 4
      // 06f: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uw.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: athrow
      // 075: bipush 1
      // 076: goto 07a
      // 079: bipush 0
      // 07a: putfield a/Uw.b Z
      // 07d: aload 1
      // 07e: aload 0
      // 07f: invokevirtual a/Uw.q ()Z
      // 082: ifeq 095
      // 085: ldc 0.5
      // 087: goto 097
      // 08a: ldc2_w -1655389936240893337
      // 08d: lload 4
      // 08f: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uw.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: athrow
      // 095: ldc -1.0
      // 097: aload 0
      // 098: invokevirtual a/Uw.q ()Z
      // 09b: ifeq 0ad
      // 09e: fconst_1
      // 09f: goto 0af
      // 0a2: ldc2_w -1655389936240893337
      // 0a5: lload 4
      // 0a7: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uw.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: athrow
      // 0ad: ldc -1.0
      // 0af: invokevirtual a/cd.c (FF)V
      // 0b2: aload 1
      // 0b3: aload 0
      // 0b4: getfield a/Uw.b Z
      // 0b7: invokevirtual a/cd.J (Z)V
      // 0ba: aload 1
      // 0bb: getfield a/cd.p La/HO;
      // 0be: aload 0
      // 0bf: getfield a/Uw.N La/ri;
      // 0c2: invokevirtual a/ri.P ()Z
      // 0c5: invokevirtual a/HO.B (Z)V
      // 0c8: aload 2
      // 0c9: ifnonnull 0d8
      // 0cc: return
      // 0cd: ldc2_w -1655389936240893337
      // 0d0: lload 4
      // 0d2: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uw.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: athrow
      // 0d8: invokestatic a/ia.N ()La/ia;
      // 0db: invokeinterface a/ia.M ()La/jp; 1
      // 0e0: bipush 0
      // 0e1: invokeinterface a/jp.x (Z)F 2
      // 0e6: fstore 16
      // 0e8: ldc_w 0.8
      // 0eb: ldc_w 0.2
      // 0ee: aload 2
      // 0ef: invokeinterface a/z1.I ()I 1
      // 0f4: i2f
      // 0f5: fload 16
      // 0f7: fadd
      // 0f8: ldc_w 0.3
      // 0fb: fmul
      // 0fc: f2d
      // 0fd: invokestatic java/lang/Math.sin (D)D
      // 100: d2f
      // 101: fmul
      // 102: fadd
      // 103: fstore 17
      // 105: invokestatic a/_P.P ()La/jE;
      // 108: invokevirtual a/jE.d ()I
      // 10b: istore 18
      // 10d: aload 2
      // 10e: aload 15
      // 110: ifnonnull 138
      // 113: invokeinterface a/z1.w ()Z 1
      // 118: ifeq 152
      // 11b: goto 129
      // 11e: ldc2_w -1655389936240893337
      // 121: lload 4
      // 123: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uw.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: athrow
      // 129: aload 2
      // 12a: goto 138
      // 12d: ldc2_w -1655389936240893337
      // 130: lload 4
      // 132: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uw.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: athrow
      // 138: invokeinterface a/z1.Z ()La/M3; 1
      // 13d: getstatic a/M3.i La/M3;
      // 140: if_acmpne 152
      // 143: bipush 1
      // 144: goto 153
      // 147: ldc2_w -1655389936240893337
      // 14a: lload 4
      // 14c: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uw.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: athrow
      // 152: bipush 0
      // 153: istore 19
      // 155: invokestatic a/_P.w ()La/gt;
      // 158: ldc_w a/uB
      // 15b: invokevirtual a/gt.m (Ljava/lang/Class;)La/xC;
      // 15e: checkcast a/uB
      // 161: astore 20
      // 163: aload 20
      // 165: invokevirtual a/uB.L ()Z
      // 168: istore 21
      // 16a: aload 0
      // 16b: getfield a/Uw.f Ljava/util/List;
      // 16e: invokeinterface java/util/List.clear ()V 1
      // 173: bipush 0
      // 174: istore 22
      // 176: iload 22
      // 178: sipush 1827
      // 17b: ldc2_w 2678202217543197194
      // 17e: lload 4
      // 180: lxor
      // 181: invokedynamic a (IJ)I bsm=a/Uw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: if_icmpge 320
      // 189: aload 15
      // 18b: ifnonnull 365
      // 18e: iload 19
      // 190: aload 15
      // 192: ifnonnull 1cd
      // 195: goto 1a3
      // 198: ldc2_w -1655389936240893337
      // 19b: lload 4
      // 19d: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uw.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: athrow
      // 1a3: ifeq 1f7
      // 1a6: goto 1b4
      // 1a9: ldc2_w -1655389936240893337
      // 1ac: lload 4
      // 1ae: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uw.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: athrow
      // 1b4: aload 2
      // 1b5: invokeinterface a/z1.j ()La/CJT; 1
      // 1ba: invokeinterface a/CJT.d ()I 1
      // 1bf: goto 1cd
      // 1c2: ldc2_w -1655389936240893337
      // 1c5: lload 4
      // 1c7: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uw.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: athrow
      // 1cd: aload 15
      // 1cf: ifnonnull 1f4
      // 1d2: iload 22
      // 1d4: if_icmpne 1f7
      // 1d7: goto 1e5
      // 1da: ldc2_w -1655389936240893337
      // 1dd: lload 4
      // 1df: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uw.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: athrow
      // 1e5: bipush 1
      // 1e6: goto 1f4
      // 1e9: ldc2_w -1655389936240893337
      // 1ec: lload 4
      // 1ee: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uw.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: athrow
      // 1f4: goto 1f8
      // 1f7: bipush 0
      // 1f8: istore 23
      // 1fa: aload 0
      // 1fb: getfield a/Uw.f Ljava/util/List;
      // 1fe: aload 0
      // 1ff: iload 22
      // 201: aload 2
      // 202: aload 2
      // 203: invokeinterface a/z1.j ()La/CJT; 1
      // 208: iload 22
      // 20a: invokeinterface a/CJT.s (I)La/Pg; 2
      // 20f: iload 22
      // 211: aload 15
      // 213: ifnonnull 238
      // 216: iload 18
      // 218: if_icmpne 23b
      // 21b: goto 229
      // 21e: ldc2_w -1655389936240893337
      // 221: lload 4
      // 223: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uw.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 228: athrow
      // 229: bipush 1
      // 22a: goto 238
      // 22d: ldc2_w -1655389936240893337
      // 230: lload 4
      // 232: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uw.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 237: athrow
      // 238: goto 23c
      // 23b: bipush 0
      // 23c: iload 21
      // 23e: aload 15
      // 240: ifnonnull 269
      // 243: ifeq 283
      // 246: goto 254
      // 249: ldc2_w -1655389936240893337
      // 24c: lload 4
      // 24e: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uw.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 253: athrow
      // 254: aload 20
      // 256: iload 22
      // 258: invokevirtual a/uB.E (I)Z
      // 25b: goto 269
      // 25e: ldc2_w -1655389936240893337
      // 261: lload 4
      // 263: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uw.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 268: athrow
      // 269: aload 15
      // 26b: ifnonnull 280
      // 26e: ifeq 283
      // 271: goto 27f
      // 274: ldc2_w -1655389936240893337
      // 277: lload 4
      // 279: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uw.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27e: athrow
      // 27f: bipush 1
      // 280: goto 284
      // 283: bipush 0
      // 284: aload 0
      // 285: iload 22
      // 287: lload 8
      // 289: iload 23
      // 28b: fload 17
      // 28d: bipush 4
      // 28e: anewarray 338
      // 291: dup_x1
      // 292: swap
      // 293: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 296: bipush 3
      // 297: swap
      // 298: aastore
      // 299: dup_x1
      // 29a: swap
      // 29b: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 29e: bipush 2
      // 29f: swap
      // 2a0: aastore
      // 2a1: dup_x2
      // 2a2: dup_x2
      // 2a3: pop
      // 2a4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2a7: bipush 1
      // 2a8: swap
      // 2a9: aastore
      // 2aa: dup_x1
      // 2ab: swap
      // 2ac: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2af: bipush 0
      // 2b0: swap
      // 2b1: aastore
      // 2b2: invokevirtual a/Uw.o ([Ljava/lang/Object;)F
      // 2b5: fload 16
      // 2b7: fstore 10
      // 2b9: fstore 11
      // 2bb: istore 12
      // 2bd: istore 13
      // 2bf: astore 14
      // 2c1: lload 6
      // 2c3: aload 14
      // 2c5: iload 13
      // 2c7: iload 12
      // 2c9: fload 11
      // 2cb: fload 10
      // 2cd: bipush 8
      // 2cf: anewarray 338
      // 2d2: dup_x1
      // 2d3: swap
      // 2d4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2d7: bipush 7
      // 2d9: swap
      // 2da: aastore
      // 2db: dup_x1
      // 2dc: swap
      // 2dd: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2e0: bipush 6
      // 2e2: swap
      // 2e3: aastore
      // 2e4: dup_x1
      // 2e5: swap
      // 2e6: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 2e9: bipush 5
      // 2ea: swap
      // 2eb: aastore
      // 2ec: dup_x1
      // 2ed: swap
      // 2ee: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 2f1: bipush 4
      // 2f2: swap
      // 2f3: aastore
      // 2f4: dup_x1
      // 2f5: swap
      // 2f6: bipush 3
      // 2f7: swap
      // 2f8: aastore
      // 2f9: dup_x2
      // 2fa: dup_x2
      // 2fb: pop
      // 2fc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2ff: bipush 2
      // 300: swap
      // 301: aastore
      // 302: dup_x1
      // 303: swap
      // 304: bipush 1
      // 305: swap
      // 306: aastore
      // 307: dup_x1
      // 308: swap
      // 309: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 30c: bipush 0
      // 30d: swap
      // 30e: aastore
      // 30f: invokevirtual a/Uw.Y ([Ljava/lang/Object;)La/CEh;
      // 312: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 317: pop
      // 318: aload 15
      // 31a: iinc 22 1
      // 31d: ifnull 176
      // 320: aload 2
      // 321: aload 15
      // 323: ifnonnull 34b
      // 326: invokeinterface a/z1.w ()Z 1
      // 32b: ifeq 365
      // 32e: goto 33c
      // 331: ldc2_w -1655389936240893337
      // 334: lload 4
      // 336: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uw.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33b: athrow
      // 33c: aload 2
      // 33d: goto 34b
      // 340: ldc2_w -1655389936240893337
      // 343: lload 4
      // 345: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uw.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34a: athrow
      // 34b: invokeinterface a/z1.Z ()La/M3; 1
      // 350: getstatic a/M3.x La/M3;
      // 353: if_acmpne 365
      // 356: bipush 1
      // 357: goto 366
      // 35a: ldc2_w -1655389936240893337
      // 35d: lload 4
      // 35f: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uw.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 364: athrow
      // 365: bipush 0
      // 366: istore 22
      // 368: aload 15
      // 36a: aload 0
      // 36b: sipush 1827
      // 36e: ldc2_w 2678202217543197194
      // 371: lload 4
      // 373: lxor
      // 374: invokedynamic a (IJ)I bsm=a/Uw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 379: aload 2
      // 37a: aload 2
      // 37b: invokeinterface a/z1.E ()La/Pg; 1
      // 380: lload 6
      // 382: dup2_x1
      // 383: pop2
      // 384: bipush 0
      // 385: bipush 0
      // 386: aload 0
      // 387: sipush 1827
      // 38a: ldc2_w 2678202217543197194
      // 38d: lload 4
      // 38f: lxor
      // 390: invokedynamic a (IJ)I bsm=a/Uw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 395: lload 8
      // 397: iload 22
      // 399: fload 17
      // 39b: bipush 4
      // 39c: anewarray 338
      // 39f: dup_x1
      // 3a0: swap
      // 3a1: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3a4: bipush 3
      // 3a5: swap
      // 3a6: aastore
      // 3a7: dup_x1
      // 3a8: swap
      // 3a9: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 3ac: bipush 2
      // 3ad: swap
      // 3ae: aastore
      // 3af: dup_x2
      // 3b0: dup_x2
      // 3b1: pop
      // 3b2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3b5: bipush 1
      // 3b6: swap
      // 3b7: aastore
      // 3b8: dup_x1
      // 3b9: swap
      // 3ba: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3bd: bipush 0
      // 3be: swap
      // 3bf: aastore
      // 3c0: invokevirtual a/Uw.o ([Ljava/lang/Object;)F
      // 3c3: fload 16
      // 3c5: bipush 8
      // 3c7: anewarray 338
      // 3ca: dup_x1
      // 3cb: swap
      // 3cc: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3cf: bipush 7
      // 3d1: swap
      // 3d2: aastore
      // 3d3: dup_x1
      // 3d4: swap
      // 3d5: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3d8: bipush 6
      // 3da: swap
      // 3db: aastore
      // 3dc: dup_x1
      // 3dd: swap
      // 3de: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 3e1: bipush 5
      // 3e2: swap
      // 3e3: aastore
      // 3e4: dup_x1
      // 3e5: swap
      // 3e6: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 3e9: bipush 4
      // 3ea: swap
      // 3eb: aastore
      // 3ec: dup_x1
      // 3ed: swap
      // 3ee: bipush 3
      // 3ef: swap
      // 3f0: aastore
      // 3f1: dup_x2
      // 3f2: dup_x2
      // 3f3: pop
      // 3f4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3f7: bipush 2
      // 3f8: swap
      // 3f9: aastore
      // 3fa: dup_x1
      // 3fb: swap
      // 3fc: bipush 1
      // 3fd: swap
      // 3fe: aastore
      // 3ff: dup_x1
      // 400: swap
      // 401: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 404: bipush 0
      // 405: swap
      // 406: aastore
      // 407: invokevirtual a/Uw.Y ([Ljava/lang/Object;)La/CEh;
      // 40a: astore 23
      // 40c: ifnonnull 468
      // 40f: aload 0
      // 410: getfield a/Uw.D Ljava/util/List;
      // 413: invokeinterface java/util/List.clear ()V 1
      // 418: aload 23
      // 41a: invokevirtual a/CEh.uy ()Z
      // 41d: ifeq 448
      // 420: goto 42e
      // 423: ldc2_w -1655389936240893337
      // 426: lload 4
      // 428: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uw.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42d: athrow
      // 42e: aload 0
      // 42f: getfield a/Uw.D Ljava/util/List;
      // 432: aload 23
      // 434: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 439: pop
      // 43a: goto 448
      // 43d: ldc2_w -1655389936240893337
      // 440: lload 4
      // 442: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uw.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 447: athrow
      // 448: aload 1
      // 449: getfield a/cd.M La/LM;
      // 44c: aload 0
      // 44d: getfield a/Uw.f Ljava/util/List;
      // 450: invokedynamic applyAsInt ()Ljava/util/function/ToIntFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)I, a/CEh.dZ ()I, (La/CEh;)I ]
      // 455: invokevirtual a/LM.N (Ljava/util/List;Ljava/util/function/ToIntFunction;)V
      // 458: aload 1
      // 459: getfield a/cd.G La/LM;
      // 45c: aload 0
      // 45d: getfield a/Uw.D Ljava/util/List;
      // 460: invokedynamic applyAsInt ()Ljava/util/function/ToIntFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)I, a/CEh.dZ ()I, (La/CEh;)I ]
      // 465: invokevirtual a/LM.N (Ljava/util/List;Ljava/util/function/ToIntFunction;)V
      // 468: aload 1
      // 469: getfield a/cd.D La/HO;
      // 46c: aload 2
      // 46d: invokeinterface a/z1.U ()La/pl; 1
      // 472: invokevirtual a/pl.d ()La/pl;
      // 475: getstatic a/pl.R La/pl;
      // 478: if_acmpne 48a
      // 47b: bipush 1
      // 47c: goto 48b
      // 47f: ldc2_w -1655389936240893337
      // 482: lload 4
      // 484: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uw.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 489: athrow
      // 48a: bipush 0
      // 48b: invokevirtual a/HO.B (Z)V
      // 48e: ldc2_w -1655480501773822955
      // 491: lload 4
      // 493: invokedynamic Î (JJ)Z bsm=a/Uw.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 498: ifne 4b7
      // 49b: bipush 3
      // 49c: anewarray 419
      // 49f: ldc2_w -1655304045937474649
      // 4a2: lload 4
      // 4a4: invokedynamic Î (Ljava/lang/Object;JJ)V bsm=a/Uw.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a9: goto 4b7
      // 4ac: ldc2_w -1655389936240893337
      // 4af: lload 4
      // 4b1: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uw.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b6: athrow
      // 4b7: return
      // try (20 -> 26): 27 a/Pl
      // try (24 -> 36): 37 a/Pl
      // try (31 -> 42): 43 a/Pl
      // try (50 -> 57): 57 a/Pl
      // try (62 -> 67): 67 a/Pl
      // try (72 -> 86): 86 a/Pl
      // try (113 -> 118): 119 a/Pl
      // try (116 -> 124): 125 a/Pl
      // try (129 -> 134): 134 a/Pl
      // try (160 -> 165): 166 a/Pl
      // try (162 -> 171): 172 a/Pl
      // try (170 -> 179): 180 a/Pl
      // try (184 -> 188): 189 a/Pl
      // try (186 -> 194): 195 a/Pl
      // try (202 -> 216): 217 a/Pl
      // try (214 -> 222): 223 a/Pl
      // try (229 -> 233): 234 a/Pl
      // try (232 -> 241): 242 a/Pl
      // try (246 -> 249): 250 a/Pl
      // try (357 -> 362): 363 a/Pl
      // try (360 -> 368): 369 a/Pl
      // try (373 -> 378): 378 a/Pl
      // try (488 -> 495): 496 a/Pl
      // try (489 -> 505): 506 a/Pl
      // try (522 -> 531): 531 a/Pl
      // try (536 -> 546): 547 a/Pl
   }

   private CEh Y(Object[] var1) {
      boolean var3 = (Boolean)var1[4];
      float var8 = (Float)var1[6];
      Pg var7 = (Pg)var1[3];
      long var9 = (Long)var1[2];
      boolean var4 = (Boolean)var1[5];
      int var2 = (Integer)var1[0];
      float var6 = (Float)var1[7];
      var9 = d ^ var9;
      long var11 = var9 ^ 56049245312582L;

      float var10000;
      label17: {
         try {
            if (var7.W()) {
               var10000 = 0.0F;
               break label17;
            }
         } catch (Pl var14) {
            throw d<"Î">(var14, 1847856991945036485L, var9);
         }

         var10000 = ((z1)var1[1]).F().Z(var7, ia.N().M().x(true));
      }

      float var13 = var10000;
      C09 var16 = this.A[var2];
      float var10006 = Math.max(0.0F, var7.A() - var6);
      Object[] var10009 = new Object[]{null, null, null, null, null, null, var11};
      var10009[5] = var10006;
      var10009[4] = var8;
      var10009[3] = var4;
      var10009[2] = var3;
      var10009[1] = var13;
      var10009[0] = var7;
      return var16.X(var10009);
   }

   private float o(Object[] var1) {
      float var3 = (Float)var1[3];
      int var2 = (Integer)var1[0];
      boolean var4 = (Boolean)var1[2];
      long var5 = (Long)var1[1];
      var5 = d ^ var5;
      Le var7 = this.R[var2];

      Le var10000;
      float var10001;
      label17: {
         try {
            var10000 = var7;
            if (var4) {
               var10001 = 1.0F;
               break label17;
            }
         } catch (Pl var8) {
            throw d<"Î">(var8, -3129510974549598224L, var5);
         }

         var10001 = 0.0F;
      }

      var10000.s(var10001, J);
      return 1.0F - (1.0F - var3) * Math.clamp(var7.D(), 0.0F, 1.0F);
   }

   public boolean N() {
      return this.b;
   }

   static {
      long var21 = d ^ 67224944856464L;
      d();
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var21 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)(var21 << var19 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var20 = var18.doFinal("LØ\u000bß>_ð\u0014f\u008díÍ\u0093¥ý¡".getBytes("ISO-8859-1"));
      String var31 = a(var20).intern();
      int var10001 = -1;
      e = var31;
      u = new HashMap(13);
      Cipher var7;
      var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var21 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var21 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var13 = new long[19];
      int var10 = 0;
      String var11 = "\u008b\u0004\u0083Ñ¤a\u0019Þè±*qÛáÆÑ`ýÇÎUÒ&ç\u001cö\u0096\u000b}Ô\u0089:¨ÜÔ\u0005uß\u0015e\u0098ý*\u0094>C¢)èÀ¬DÌ\"\u00adÿIDzF8¥\u0099Ö|±1úâ\u0094Æ\u001cUúì>\u0003¥2\u0006¦\n¼\u0010tÀ\u0094Z\u008c\u009fWi\u0007îÉi\u0017xsMÛg\u0018\u0085Þ\u0016\u0093áïîâÁÓ\u0012Hé\u0094áIìKq\u009bøn[oIGìx\\\u008eÐ A";
      int var12 = "\u008b\u0004\u0083Ñ¤a\u0019Þè±*qÛáÆÑ`ýÇÎUÒ&ç\u001cö\u0096\u000b}Ô\u0089:¨ÜÔ\u0005uß\u0015e\u0098ý*\u0094>C¢)èÀ¬DÌ\"\u00adÿIDzF8¥\u0099Ö|±1úâ\u0094Æ\u001cUúì>\u0003¥2\u0006¦\n¼\u0010tÀ\u0094Z\u008c\u009fWi\u0007îÉi\u0017xsMÛg\u0018\u0085Þ\u0016\u0093áïîâÁÓ\u0012Hé\u0094áIìKq\u009bøn[oIGìx\\\u008eÐ A"
         .length();
      byte var9 = 0;

      label39:
      while (true) {
         var10001 = var9;
         var9 += 8;
         byte[] var14 = var11.substring(var10001, var9).getBytes("ISO-8859-1");
         long[] var25 = var13;
         var10001 = var10++;
         long var33 = (var14[0] & 255L) << 56
            | (var14[1] & 255L) << 48
            | (var14[2] & 255L) << 40
            | (var14[3] & 255L) << 32
            | (var14[4] & 255L) << 24
            | (var14[5] & 255L) << 16
            | (var14[6] & 255L) << 8
            | var14[7] & 255L;
         byte var38 = -1;

         while (true) {
            long var15 = var33;
            byte[] var17 = var7.doFinal(
               new byte[]{
                  (byte)(var15 >>> 56),
                  (byte)(var15 >>> 48),
                  (byte)(var15 >>> 40),
                  (byte)(var15 >>> 32),
                  (byte)(var15 >>> 24),
                  (byte)(var15 >>> 16),
                  (byte)(var15 >>> 8),
                  (byte)var15
               }
            );
            long var41 = (var17[0] & 255L) << 56
               | (var17[1] & 255L) << 48
               | (var17[2] & 255L) << 40
               | (var17[3] & 255L) << 32
               | (var17[4] & 255L) << 24
               | (var17[5] & 255L) << 16
               | (var17[6] & 255L) << 8
               | var17[7] & 255L;
            switch (var38) {
               case 0:
                  var25[var10001] = var41;
                  if (var9 >= var12) {
                     s = var13;
                     t = new ConcurrentHashMap();
                     q = a<"a">(23330, var21 ^ 3997239224641067714L);
                     Cipher var2;
                     var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var21 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var3 = 1; var3 < 8; var3++) {
                        var10003[var3] = (byte)(var21 << var3 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var4 = -1501368632045136102L;
                     byte[] var6 = var2.doFinal(
                        new byte[]{
                           (byte)(var4 >>> 56),
                           (byte)(var4 >>> 48),
                           (byte)(var4 >>> 40),
                           (byte)(var4 >>> 32),
                           (byte)(var4 >>> 24),
                           (byte)(var4 >>> 16),
                           (byte)(var4 >>> 8),
                           (byte)var4
                        }
                     );
                     long var36 = (var6[0] & 255L) << 56
                        | (var6[1] & 255L) << 48
                        | (var6[2] & 255L) << 40
                        | (var6[3] & 255L) << 32
                        | (var6[4] & 255L) << 24
                        | (var6[5] & 255L) << 16
                        | (var6[6] & 255L) << 8
                        | var6[7] & 255L;
                     byte var30 = -1;
                     long var0 = var36;
                     J = vQ.Q(var0, Lx.Q);
                     return;
                  }
                  break;
               default:
                  var25[var10001] = var41;
                  if (var9 < var12) {
                     continue label39;
                  }

                  var11 = "¾V\u001aø\u0096ë!q`.E[%·NG";
                  var12 = "¾V\u001aø\u0096ë!q`.E[%·NG".length();
                  var9 = 0;
            }

            byte var29 = var9;
            var9 += 8;
            var14 = var11.substring(var29, var9).getBytes("ISO-8859-1");
            var25 = var13;
            var10001 = var10++;
            var33 = (var14[0] & 255L) << 56
               | (var14[1] & 255L) << 48
               | (var14[2] & 255L) << 40
               | (var14[3] & 255L) << 32
               | (var14[4] & 255L) << 24
               | (var14[5] & 255L) << 16
               | (var14[6] & 255L) << 8
               | var14[7] & 255L;
            var38 = 0;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 3133;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = t.get(var14);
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
      long var5 = s[var3];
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
      Object[] var9 = (Object[])u.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            u.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/Uw", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = t.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int c(int var0, long var1, int var3, int var4, long var5) {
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
      var1.setTarget(MethodHandles.insertArguments("c", 0, var4, var5, var7));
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
         throw new RuntimeException("a/Uw" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (B[var4] != null) {
         return var4;
      }

      Object var5 = v[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 5;
         case 1 -> 46;
         case 2 -> 45;
         case 3 -> 16;
         case 4 -> 55;
         case 5 -> 56;
         case 6 -> 19;
         case 7 -> 59;
         case 8 -> 31;
         case 9 -> 14;
         case 10 -> 6;
         case 11 -> 24;
         case 12 -> 17;
         case 13 -> 38;
         case 14 -> 23;
         case 15 -> 52;
         case 16 -> 54;
         case 17 -> 35;
         case 18 -> 26;
         case 19 -> 42;
         case 20 -> 25;
         case 21 -> 18;
         case 22 -> 40;
         case 23 -> 62;
         case 24 -> 41;
         case 25 -> 58;
         case 26 -> 57;
         case 27 -> 9;
         case 28 -> 3;
         case 29 -> 7;
         case 30 -> 60;
         case 31 -> 11;
         case 32 -> 47;
         case 33 -> 53;
         case 34 -> 39;
         case 35 -> 30;
         case 36 -> 1;
         case 37 -> 29;
         case 38 -> 49;
         case 39 -> 8;
         case 40 -> 32;
         case 41 -> 21;
         case 42 -> 33;
         case 43 -> 50;
         case 44 -> 37;
         case 45 -> 48;
         case 46 -> 22;
         case 47 -> 63;
         case 48 -> 2;
         case 49 -> 15;
         case 50 -> 10;
         case 51 -> 0;
         case 52 -> 4;
         case 53 -> 36;
         case 54 -> 51;
         case 55 -> 44;
         case 56 -> 43;
         case 57 -> 27;
         case 58 -> 28;
         case 59 -> 61;
         case 60 -> 13;
         case 61 -> 20;
         case 62 -> 34;
         default -> 12;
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

      B[var4] = new String(var13);
      return var4;
   }

   private static void d() {
      v[0] = "\u0002{/C";
      v[1] = "wGaI";
      v[2] = "\u000eQ\u0007v";
      v[3] = "auPrq\u0003\u0014U[}`LiMHzi\u0005\u0001";
      v[4] = "GgI5";
      v[5] = boolean.class;
      B[5] = "java/lang/Boolean";
      v[6] = "\u0014YQ\u001eQbayZ\u0011@-\u001caI\u0016Idt";
      v[7] = void.class;
      B[7] = "java/lang/Void";
      v[8] = "Y[ccxBRTr,\u0019LY_vv";
      v[9] = "\u0012>L5r\u0007U+Lg\u0015\u0005+s@di^MpP#)d";
      v[10] = "oU=5#S.Q87A!TU!.z\u0019)\r.5?h";
      v[11] = ".\u0015m*y+;GiNmQ4L57{l'\u001ajNta&\u0005(sg7y|";
      v[12] = "J<\u0013FQg\r)\u0013\u00146hsq\u001f\u0017J>\u0015r\u000fP\n\u0004N'\u0011DN~\u0010=\u0011B6";
      v[13] = "Tl8Rr\u0018\u0015h=P\u0010[ol$I+R\u00124+Rn#R=&PhY\f'&V\u0010";
      v[14] = "'x&>=\u001cf|#<_G\u001cx:%dVa 5>!'";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = v[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(B[var4], false, Uw.class.getClassLoader());
            v[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = h(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = v[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = B[var4];
      int var7 = var6.indexOf(8);
      Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = g(var12, var10, var11);
         if (var13 != null) {
            v[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = h(var14[var15], var10, var11);
               if (var13 != null) {
                  v[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = n(604785156043324L, 0L);
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = h(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = v[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = B[var4];
      int var7 = var6.indexOf(8);
      Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = g(var23, var10, var15, var13, var14);
         if (var26 != null) {
            v[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = n(604785156043324L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = h(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  v[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = n(604785156043324L, 0L);
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 245 && var8 != 237 && var8 != 'W' && var8 != 210) {
            var11 = p(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)v[m(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 227) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 206) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)v[m(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 245) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 237) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'W') {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Uw" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
