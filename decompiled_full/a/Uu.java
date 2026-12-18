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

public class Uu extends xC implements F5 {
   private final AB q;
   private final bN F;
   private final AG D;
   private final AG L;
   private final bZ A;
   private final ri V;
   private final ri R;
   private final ri a;
   private final ri v;
   private static final long b = odd.bC(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map f = new HashMap(13);
   private static final Object[] g = new Object[7];
   private static final String[] h = new String[7];

   public Uu() {
      long var1 = b ^ 68421229379880L;
      super(eu.B(a<"w">(980, 1014134423836753885L ^ var1), false, zO.Z));
      this.q = new AB(this).U(true);
      int[] var10004 = new int[a<"w">(31669, 7328562483042584494L ^ var1)];
      var10004[0] = a<"w">(1013, 2369933475609051124L ^ var1);
      var10004[1] = a<"w">(17814, 5194909096233351564L ^ var1);
      var10004[2] = a<"w">(13495, 3467239048249133226L ^ var1);
      var10004[3] = a<"w">(6506, 1206071612948276580L ^ var1);
      var10004[4] = a<"w">(5911, 3381992550692711196L ^ var1);
      var10004[5] = a<"w">(28025, 6045356078187483489L ^ var1);
      var10004[a<"w">(5833, 3800152426798770904L ^ var1)] = a<"w">(17814, 5194909096233351564L ^ var1);
      var10004[a<"w">(14914, 4657483098511590986L ^ var1)] = a<"w">(6461, 5031430665859196195L ^ var1);
      var10004[a<"w">(31022, 8742466540297782561L ^ var1)] = a<"w">(9641, 734291516927695274L ^ var1);
      var10004[a<"w">(9263, 2774198232506456112L ^ var1)] = a<"w">(3484, 6601879194571108760L ^ var1);
      this.F = new bN(this, N9.N(var10004)).N(0.1).j(1.0).B(3.0).F(1.0);
      this.D = new AG(
            this,
            N9.N(
               new int[]{
                  a<"w">(941, 5555119848840429472L ^ var1),
                  a<"w">(10697, 1021517814508639695L ^ var1),
                  a<"w">(14427, 4627823359606572121L ^ var1),
                  a<"w">(10697, 1021517814508639695L ^ var1),
                  a<"w">(6420, 2968922180549338385L ^ var1)
               }
            )
         )
         .Y(_P.y().e().z());
      var10004 = new int[a<"w">(15558, 2781211580988342495L ^ var1)];
      var10004[0] = a<"w">(16982, 8690396150521839196L ^ var1);
      var10004[1] = a<"w">(6420, 2968922180549338385L ^ var1);
      var10004[2] = a<"w">(17814, 5194909096233351564L ^ var1);
      var10004[3] = a<"w">(6506, 1206071612948276580L ^ var1);
      var10004[4] = a<"w">(13495, 3467239048249133226L ^ var1);
      var10004[5] = a<"w">(6461, 5031430665859196195L ^ var1);
      var10004[a<"w">(5833, 3800152426798770904L ^ var1)] = a<"w">(5911, 3381992550692711196L ^ var1);
      var10004[a<"w">(14914, 4657483098511590986L ^ var1)] = a<"w">(941, 5555119848840429472L ^ var1);
      var10004[a<"w">(31022, 8742466540297782561L ^ var1)] = a<"w">(10697, 1021517814508639695L ^ var1);
      var10004[a<"w">(9263, 2774198232506456112L ^ var1)] = a<"w">(14427, 4627823359606572121L ^ var1);
      var10004[a<"w">(31669, 7328562483042584494L ^ var1)] = a<"w">(10697, 1021517814508639695L ^ var1);
      var10004[a<"w">(10549, 3192334543673546025L ^ var1)] = a<"w">(6420, 2968922180549338385L ^ var1);
      this.L = new AG(this, N9.N(var10004)).w(Kf.I);
      this.A = new bZ(
         this,
         N9.N(
            new int[]{
               a<"w">(13376, 932939629092620371L ^ var1),
               a<"w">(10697, 1021517814508639695L ^ var1),
               a<"w">(6461, 5031430665859196195L ^ var1),
               a<"w">(6506, 1206071612948276580L ^ var1)
            }
         )
      );
      this.V = new ri(
         this.A,
         N9.N(
            new int[]{
               a<"w">(30598, 1479424631890840449L ^ var1),
               a<"w">(6506, 1206071612948276580L ^ var1),
               a<"w">(12404, 4493050294981545080L ^ var1),
               a<"w">(6461, 5031430665859196195L ^ var1)
            }
         )
      );
      this.R = new ri(
         this.A,
         N9.N(
            new int[]{
               a<"w">(941, 5555119848840429472L ^ var1),
               a<"w">(3484, 6601879194571108760L ^ var1),
               a<"w">(6506, 1206071612948276580L ^ var1),
               a<"w">(4486, 3009558072940096902L ^ var1),
               a<"w">(9641, 734291516927695274L ^ var1)
            }
         )
      );
      this.a = new ri(
         this.A,
         N9.N(
            new int[]{
               a<"w">(1013, 2369933475609051124L ^ var1),
               a<"w">(6506, 1206071612948276580L ^ var1),
               a<"w">(6628, 8247645849326872052L ^ var1),
               a<"w">(4486, 3009558072940096902L ^ var1)
            }
         )
      );
      this.v = new ri(
         this.A,
         N9.N(
            new int[]{
               a<"w">(16982, 8690396150521839196L ^ var1),
               a<"w">(6506, 1206071612948276580L ^ var1),
               a<"w">(6506, 1206071612948276580L ^ var1),
               a<"w">(9641, 734291516927695274L ^ var1)
            }
         )
      );
   }

   @Override
   public @Nullable oD f(cC var1) {
      try {
         if (var1 == cC.A) {
            return oD.R;
         }
      } catch (Pl var2) {
         throw a(var2);
      }

      return null;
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
      // 000: getstatic a/Uu.b J
      // 003: ldc2_w 35019076685148
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w -5051487066885454803
      // 00c: lload 4
      // 00e: invokedynamic C (JJ)[Ljava/lang/String; bsm=a/Uu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 6
      // 015: aload 0
      // 016: invokevirtual a/Uu.k ()Z
      // 019: aload 6
      // 01b: ifnonnull 040
      // 01e: ifne 030
      // 021: goto 02f
      // 024: ldc2_w -5051531992034137050
      // 027: lload 4
      // 029: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: athrow
      // 02f: return
      // 030: invokestatic a/ia.N ()La/ia;
      // 033: invokeinterface a/ia.L ()La/QK; 1
      // 038: invokeinterface a/QK.e ()La/BG; 1
      // 03d: invokevirtual a/BG.e ()Z
      // 040: istore 7
      // 042: aload 0
      // 043: getfield a/Uu.F La/bN;
      // 046: invokevirtual a/bN.O ()F
      // 049: fstore 8
      // 04b: aload 3
      // 04c: invokevirtual a/Dw.U ()La/C0D;
      // 04f: astore 9
      // 051: aload 9
      // 053: getstatic a/a2.L La/CPq;
      // 056: aload 0
      // 057: getfield a/Uu.D La/AG;
      // 05a: invokevirtual a/AG.C ()La/pD;
      // 05d: invokestatic a/a2.r (La/pD;)La/Ey;
      // 060: getstatic a/i3.Z La/i3;
      // 063: invokevirtual a/C0D.x (La/CPq;La/Ey;La/i3;)La/bT;
      // 066: astore 10
      // 068: aload 9
      // 06a: getstatic a/a2.L La/CPq;
      // 06d: aload 0
      // 06e: getfield a/Uu.L La/AG;
      // 071: invokevirtual a/AG.C ()La/pD;
      // 074: invokestatic a/a2.r (La/pD;)La/Ey;
      // 077: getstatic a/i3.Z La/i3;
      // 07a: invokevirtual a/C0D.x (La/CPq;La/Ey;La/i3;)La/bT;
      // 07d: astore 11
      // 07f: new a/CFo
      // 082: dup
      // 083: fload 8
      // 085: f2d
      // 086: dconst_0
      // 087: dconst_1
      // 088: dconst_0
      // 089: invokespecial a/CFo.<init> (DDDD)V
      // 08c: astore 12
      // 08e: getstatic a/an.L La/mx;
      // 091: invokeinterface a/mx.B ()La/z1; 1
      // 096: aload 2
      // 097: invokevirtual a/J.q ()F
      // 09a: invokeinterface a/z1.h (F)La/mz; 2
      // 09f: astore 13
      // 0a1: getstatic a/an.L La/mx;
      // 0a4: invokeinterface a/mx.B ()La/z1; 1
      // 0a9: getstatic a/an.L La/mx;
      // 0ac: invokeinterface a/mx.B ()La/z1; 1
      // 0b1: invokeinterface a/z1.b ()La/ot; 1
      // 0b6: invokeinterface a/z1.e (La/ot;)F 2
      // 0bb: fstore 14
      // 0bd: getstatic a/an.L La/mx;
      // 0c0: invokeinterface a/mx.B ()La/z1; 1
      // 0c5: invokeinterface a/z1.J ()F 1
      // 0ca: f2d
      // 0cb: invokestatic java/lang/Math.toRadians (D)D
      // 0ce: dneg
      // 0cf: d2f
      // 0d0: fstore 15
      // 0d2: getstatic a/an.L La/mx;
      // 0d5: invokeinterface a/mx.B ()La/z1; 1
      // 0da: invokeinterface a/z1.a ()F 1
      // 0df: f2d
      // 0e0: invokestatic java/lang/Math.toRadians (D)D
      // 0e3: dneg
      // 0e4: d2f
      // 0e5: fstore 16
      // 0e7: new a/mz
      // 0ea: dup
      // 0eb: dconst_0
      // 0ec: dconst_0
      // 0ed: ldc2_w 75.0
      // 0f0: invokespecial a/mz.<init> (DDD)V
      // 0f3: fload 15
      // 0f5: invokevirtual a/mz.T (F)La/mz;
      // 0f8: fload 16
      // 0fa: invokevirtual a/mz.U (F)La/mz;
      // 0fd: aload 13
      // 0ff: dconst_0
      // 100: fload 14
      // 102: f2d
      // 103: dconst_0
      // 104: invokevirtual a/mz.x (DDD)La/mz;
      // 107: invokevirtual a/mz.u (La/mz;)La/mz;
      // 10a: astore 17
      // 10c: aload 2
      // 10d: invokevirtual a/J.X ()Ljava/util/List;
      // 110: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 115: astore 18
      // 117: aload 18
      // 119: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 11e: ifeq 2c1
      // 121: aload 18
      // 123: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 128: checkcast a/O3
      // 12b: astore 19
      // 12d: aload 0
      // 12e: getfield a/Uu.q La/AB;
      // 131: aload 19
      // 133: invokevirtual a/AB.f (La/O3;)Z
      // 136: ifne 14c
      // 139: aload 6
      // 13b: ifnull 117
      // 13e: goto 14c
      // 141: ldc2_w -5051531992034137050
      // 144: lload 4
      // 146: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: athrow
      // 14c: aload 19
      // 14e: invokevirtual a/O3.S ()La/SI;
      // 151: astore 20
      // 153: dconst_0
      // 154: dstore 21
      // 156: aload 19
      // 158: invokevirtual a/O3.S ()La/SI;
      // 15b: instanceof a/CEs
      // 15e: istore 23
      // 160: iload 23
      // 162: aload 6
      // 164: ifnonnull 1c5
      // 167: ifeq 1c3
      // 16a: goto 178
      // 16d: ldc2_w -5051531992034137050
      // 170: lload 4
      // 172: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: athrow
      // 178: aload 0
      // 179: getfield a/Uu.A La/bZ;
      // 17c: invokevirtual a/bZ.X ()I
      // 17f: tableswitch 65 0 2 36 53 59
      // 198: ldc2_w -5051531992034137050
      // 19b: lload 4
      // 19d: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: athrow
      // 1a3: ldc2_w 1.6
      // 1a6: goto 1c1
      // 1a9: ldc2_w -5051531992034137050
      // 1ac: lload 4
      // 1ae: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: athrow
      // 1b4: ldc2_w 1.2
      // 1b7: goto 1c1
      // 1ba: ldc2_w 0.5
      // 1bd: goto 1c1
      // 1c0: dconst_0
      // 1c1: dstore 21
      // 1c3: iload 23
      // 1c5: aload 6
      // 1c7: ifnonnull 1f3
      // 1ca: ifeq 20d
      // 1cd: goto 1db
      // 1d0: ldc2_w -5051531992034137050
      // 1d3: lload 4
      // 1d5: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: athrow
      // 1db: aload 20
      // 1dd: checkcast a/CEs
      // 1e0: invokeinterface a/CEs.W ()Z 1
      // 1e5: goto 1f3
      // 1e8: ldc2_w -5051531992034137050
      // 1eb: lload 4
      // 1ed: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f2: athrow
      // 1f3: aload 6
      // 1f5: ifnonnull 20a
      // 1f8: ifeq 20d
      // 1fb: goto 209
      // 1fe: ldc2_w -5051531992034137050
      // 201: lload 4
      // 203: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 208: athrow
      // 209: bipush 1
      // 20a: goto 20e
      // 20d: bipush 0
      // 20e: istore 24
      // 210: aload 20
      // 212: aload 2
      // 213: invokevirtual a/J.q ()F
      // 216: invokeinterface a/SI.h (F)La/mz; 2
      // 21b: astore 25
      // 21d: aload 20
      // 21f: invokeinterface a/SI.V ()Z 1
      // 224: aload 6
      // 226: ifnonnull 26d
      // 229: ifne 26b
      // 22c: goto 23a
      // 22f: ldc2_w -5051531992034137050
      // 232: lload 4
      // 234: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: athrow
      // 23a: iload 24
      // 23c: aload 6
      // 23e: ifnonnull 26d
      // 241: goto 24f
      // 244: ldc2_w -5051531992034137050
      // 247: lload 4
      // 249: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24e: athrow
      // 24f: ifne 26b
      // 252: goto 260
      // 255: ldc2_w -5051531992034137050
      // 258: lload 4
      // 25a: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25f: athrow
      // 260: aload 25
      // 262: dconst_0
      // 263: dload 21
      // 265: dconst_0
      // 266: invokevirtual a/mz.x (DDD)La/mz;
      // 269: astore 25
      // 26b: iload 7
      // 26d: ifne 27c
      // 270: aload 13
      // 272: dconst_0
      // 273: fload 14
      // 275: f2d
      // 276: dconst_0
      // 277: invokevirtual a/mz.x (DDD)La/mz;
      // 27a: astore 17
      // 27c: aload 17
      // 27e: aload 25
      // 280: invokestatic a/a2.A (La/mz;La/mz;)La/Cut;
      // 283: astore 26
      // 285: aload 26
      // 287: ifnull 2bc
      // 28a: aload 19
      // 28c: invokevirtual a/O3.d ()Z
      // 28f: ifeq 2b0
      // 292: goto 2a0
      // 295: ldc2_w -5051531992034137050
      // 298: lload 4
      // 29a: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29f: athrow
      // 2a0: aload 11
      // 2a2: goto 2b2
      // 2a5: ldc2_w -5051531992034137050
      // 2a8: lload 4
      // 2aa: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2af: athrow
      // 2b0: aload 10
      // 2b2: aload 26
      // 2b4: getstatic a/od.T La/od;
      // 2b7: aload 12
      // 2b9: invokevirtual a/bT.f (La/Cut;La/od;La/CFo;)V
      // 2bc: aload 6
      // 2be: ifnull 117
      // 2c1: return
      // try (8 -> 13): 14 a/Pl
      // try (116 -> 123): 124 a/Pl
      // try (137 -> 141): 142 a/Pl
      // try (140 -> 150): 150 a/Pl
      // try (146 -> 156): 156 a/Pl
      // try (167 -> 170): 171 a/Pl
      // try (169 -> 178): 179 a/Pl
      // try (183 -> 186): 187 a/Pl
      // try (200 -> 205): 206 a/Pl
      // try (204 -> 213): 214 a/Pl
      // try (210 -> 219): 220 a/Pl
      // try (243 -> 248): 249 a/Pl
      // try (245 -> 255): 255 a/Pl
   }

   static {
      a();
      long var0 = b ^ 66131546638847L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[27];
      int var5 = 0;
      String var6 = "cn<yþò)\n\u0091t®\u0001Ô¬\u009a:§ë_±ì\u001e[Ho]îÅ6êfup\u0083Å\bBY\u001fbôyÈ\u0088Y\u0097\u008d\u0004\u00adõËVðÂØ\"%\u007f\u00ad\f\u0013\u001aHO`4ªì#¥\u0016â»·ìÃ&ÒXòä£®Ëgúq5+_|_c\f¤®\u008b¢(ÐýìQ\u0013Óàsµ»j\u008fÅÌA©õ*gO1\u0016a\u008dCÄ+Pß¦G\u0089vÄ¶\u0083óN\u0085ÖaR:<P75 ÊÍÅÌWÌëv46\u0018\u0003\u0001¢eÇÎFC¬õ-#\u001bÐ\u0014S|f\\\u0012`>\n`CÓgªÒ5»\u0087\u0095¦\u001dªC¬Õ5\u0098³";
      int var7 = "cn<yþò)\n\u0091t®\u0001Ô¬\u009a:§ë_±ì\u001e[Ho]îÅ6êfup\u0083Å\bBY\u001fbôyÈ\u0088Y\u0097\u008d\u0004\u00adõËVðÂØ\"%\u007f\u00ad\f\u0013\u001aHO`4ªì#¥\u0016â»·ìÃ&ÒXòä£®Ëgúq5+_|_c\f¤®\u008b¢(ÐýìQ\u0013Óàsµ»j\u008fÅÌA©õ*gO1\u0016a\u008dCÄ+Pß¦G\u0089vÄ¶\u0083óN\u0085ÖaR:<P75 ÊÍÅÌWÌëv46\u0018\u0003\u0001¢eÇÎFC¬õ-#\u001bÐ\u0014S|f\\\u0012`>\n`CÓgªÒ5»\u0087\u0095¦\u001dªC¬Õ5\u0098³"
         .length();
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
                     c = var8;
                     d = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "\u001d¶\u000f#ÛWÐ}\u0096g\u0012+\u007fnºL";
                  var7 = "\u001d¶\u000f#ÛWÐ}\u0096g\u0012+\u007fnºL".length();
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 2457;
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
      Object[] var9 = (Object[])f.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            f.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/Uu", var15);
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
         throw new RuntimeException("a/Uu" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      }

      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 3;
         case 1 -> 44;
         case 2 -> 34;
         case 3 -> 8;
         case 4 -> 45;
         case 5 -> 20;
         case 6 -> 26;
         case 7 -> 42;
         case 8 -> 37;
         case 9 -> 33;
         case 10 -> 39;
         case 11 -> 17;
         case 12 -> 7;
         case 13 -> 60;
         case 14 -> 29;
         case 15 -> 27;
         case 16 -> 24;
         case 17 -> 2;
         case 18 -> 4;
         case 19 -> 61;
         case 20 -> 16;
         case 21 -> 14;
         case 22 -> 47;
         case 23 -> 22;
         case 24 -> 11;
         case 25 -> 56;
         case 26 -> 28;
         case 27 -> 38;
         case 28 -> 35;
         case 29 -> 62;
         case 30 -> 19;
         case 31 -> 52;
         case 32 -> 1;
         case 33 -> 9;
         case 34 -> 48;
         case 35 -> 54;
         case 36 -> 63;
         case 37 -> 51;
         case 38 -> 6;
         case 39 -> 55;
         case 40 -> 23;
         case 41 -> 58;
         case 42 -> 41;
         case 43 -> 50;
         case 44 -> 46;
         case 45 -> 32;
         case 46 -> 30;
         case 47 -> 59;
         case 48 -> 13;
         case 49 -> 57;
         case 50 -> 15;
         case 51 -> 12;
         case 52 -> 21;
         case 53 -> 5;
         case 54 -> 43;
         case 55 -> 18;
         case 56 -> 40;
         case 57 -> 49;
         case 58 -> 36;
         case 59 -> 25;
         case 60 -> 53;
         case 61 -> 10;
         case 62 -> 0;
         default -> 31;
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

      h[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      g[0] = "h%\u001c+";
      g[1] = "w,[a";
      g[2] = "^]e\u001c";
      g[3] = "]zJM>R(ZAB/\u001dUBRE&T=";
      g[4] = "vzk}t6}uz2\u00158v~~h";
      g[5] = "\u001f3\b^\u0000f\u00156\f.\f\f\u0003!\fW[5\u0017<\n.\u001cw\u001f#W\u0017\bj\u0019Z";
      g[6] = "Rn9;=$\u0010-o:A|k-g\",$\n)5`+\u001f";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, Uu.class.getClassLoader());
            g[var4] = var5;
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
            var12 = b(345021287922679L, 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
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
            g[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(345021287922679L, 0L);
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
                  g[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(345021287922679L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'r' && var8 != 214 && var8 != 202 && var8 != 221) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'n') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'C') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'r') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 214) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 202) {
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
         throw new RuntimeException("a/Uu" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
