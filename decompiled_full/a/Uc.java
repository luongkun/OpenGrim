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

public class Uc extends xC implements F5 {
   private final AB h;
   private final AQ k;
   private final bN p;
   private final bN R;
   private final AG g;
   private final bZ M;
   private final ri n;
   private final ri X;
   private final bF u;
   private final bZ V;
   private final ri z;
   private final ri j;
   private final aZ c;
   private yR o;
   private String N;
   private static final long a = odd.tC(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final long[] d;
   private static final ConcurrentMap f;
   private static final Map l;
   private static final long q;
   private static final Object[] r = new Object[7];
   private static final String[] s = new String[7];

   public Uc() {
      long var1 = a ^ 107153349712086L;
      super(eu.B(a<"y">(4640, 7039353798752319805L ^ var1), false, zO.Z));
      this.h = new AB(this).G(true);
      int[] var10004 = new int[a<"y">(2034, 638641946993405173L ^ var1)];
      var10004[0] = a<"y">(25592, 43837729899792631L ^ var1);
      var10004[1] = a<"y">(5004, 8859550249232971908L ^ var1);
      var10004[2] = a<"y">(19396, 646063421769310416L ^ var1);
      var10004[3] = a<"y">(32379, 6146023803786876285L ^ var1);
      var10004[4] = a<"y">(19552, 4190548750033971043L ^ var1);
      var10004[5] = a<"y">(9613, 8425098132151471751L ^ var1);
      var10004[a<"y">(4349, 3426680273660197878L ^ var1)] = a<"y">(23674, 3835310506707220323L ^ var1);
      var10004[a<"y">(5898, 8310972121310379012L ^ var1)] = a<"y">(30557, 153858297509043293L ^ var1);
      this.k = new AQ(this, N9.N(var10004)).A(true);
      var10004 = new int[a<"y">(11718, 6631963054026262234L ^ var1)];
      var10004[0] = a<"y">(18282, 5575016510535429223L ^ var1);
      var10004[1] = a<"y">(19396, 646063421769310416L ^ var1);
      var10004[2] = a<"y">(27172, 7975513481284862246L ^ var1);
      var10004[3] = a<"y">(3629, 5230615644905383227L ^ var1);
      var10004[4] = a<"y">(21288, 8820753066589452321L ^ var1);
      var10004[5] = a<"y">(23674, 3835310506707220323L ^ var1);
      var10004[a<"y">(4349, 3426680273660197878L ^ var1)] = a<"y">(32661, 5442495583394387079L ^ var1);
      var10004[a<"y">(5898, 8310972121310379012L ^ var1)] = a<"y">(15331, 6468212758495891678L ^ var1);
      var10004[a<"y">(2034, 638641946993405173L ^ var1)] = a<"y">(3629, 5230615644905383227L ^ var1);
      var10004[a<"y">(23519, 8773754476175945920L ^ var1)] = a<"y">(19552, 4190548750033971043L ^ var1);
      var10004[a<"y">(2630, 5436618217964577145L ^ var1)] = a<"y">(21288, 8820753066589452321L ^ var1);
      var10004[a<"y">(14576, 4295192883277534176L ^ var1)] = a<"y">(23674, 3835310506707220323L ^ var1);
      this.p = new bN(this, N9.N(var10004)).N(0.1).j(0.5).B(5.0).F(1.0);
      this.R = new bN(
            this,
            N9.N(
               new int[]{
                  a<"y">(15331, 6468212758495891678L ^ var1),
                  a<"y">(23952, 1526022522711570092L ^ var1),
                  a<"y">(23674, 3835310506707220323L ^ var1),
                  a<"y">(23674, 3835310506707220323L ^ var1),
                  a<"y">(30557, 153858297509043293L ^ var1)
               }
            )
         )
         .N(1.0)
         .j(10.0)
         .B(40.0)
         .F(20.0);
      this.g = new AG(
            this,
            N9.N(
               new int[]{
                  a<"y">(18282, 5575016510535429223L ^ var1),
                  a<"y">(15584, 2716669812759861240L ^ var1),
                  a<"y">(21288, 8820753066589452321L ^ var1),
                  a<"y">(15584, 2716669812759861240L ^ var1),
                  a<"y">(27172, 7975513481284862246L ^ var1)
               }
            )
         )
         .<AG>w(C0b.S(_P.y().e().z()))
         .F(false);
      var10004 = new int[a<"y">(2549, 958415131613078260L ^ var1)];
      var10004[0] = a<"y">(18282, 5575016510535429223L ^ var1);
      var10004[1] = a<"y">(19396, 646063421769310416L ^ var1);
      var10004[2] = a<"y">(27172, 7975513481284862246L ^ var1);
      var10004[3] = a<"y">(3629, 5230615644905383227L ^ var1);
      var10004[4] = a<"y">(21288, 8820753066589452321L ^ var1);
      var10004[5] = a<"y">(23674, 3835310506707220323L ^ var1);
      var10004[a<"y">(4349, 3426680273660197878L ^ var1)] = a<"y">(32661, 5442495583394387079L ^ var1);
      var10004[a<"y">(5898, 8310972121310379012L ^ var1)] = a<"y">(4640, 7039353798752319805L ^ var1);
      var10004[a<"y">(2034, 638641946993405173L ^ var1)] = a<"y">(23674, 3835310506707220323L ^ var1);
      var10004[a<"y">(23519, 8773754476175945920L ^ var1)] = a<"y">(10523, 6195879338315809303L ^ var1);
      var10004[a<"y">(2630, 5436618217964577145L ^ var1)] = a<"y">(9613, 8425098132151471751L ^ var1);
      var10004[a<"y">(14576, 4295192883277534176L ^ var1)] = a<"y">(15667, 4118430432549967396L ^ var1);
      var10004[a<"y">(11718, 6631963054026262234L ^ var1)] = a<"y">(27172, 7975513481284862246L ^ var1);
      var10004[a<"y">(14735, 3670154169152967345L ^ var1)] = a<"y">(23674, 3835310506707220323L ^ var1);
      this.M = new bZ(this, N9.N(var10004));
      bZ var10003 = this.M;
      var10004 = new int[a<"y">(5898, 8310972121310379012L ^ var1)];
      var10004[0] = a<"y">(22098, 4407225471201672513L ^ var1);
      var10004[1] = a<"y">(23674, 3835310506707220323L ^ var1);
      var10004[2] = a<"y">(13664, 1041886879682862709L ^ var1);
      var10004[3] = a<"y">(19552, 4190548750033971043L ^ var1);
      var10004[4] = a<"y">(15667, 4118430432549967396L ^ var1);
      var10004[5] = a<"y">(21288, 8820753066589452321L ^ var1);
      var10004[a<"y">(4349, 3426680273660197878L ^ var1)] = a<"y">(9613, 8425098132151471751L ^ var1);
      this.n = new ri(var10003, N9.N(var10004));
      var10003 = this.M;
      var10004 = new int[a<"y">(4349, 3426680273660197878L ^ var1)];
      var10004[0] = a<"y">(18282, 5575016510535429223L ^ var1);
      var10004[1] = a<"y">(15667, 4118430432549967396L ^ var1);
      var10004[2] = a<"y">(28709, 7693304897233443616L ^ var1);
      var10004[3] = a<"y">(9613, 8425098132151471751L ^ var1);
      var10004[4] = a<"y">(15584, 2716669812759861240L ^ var1);
      var10004[5] = a<"y">(32379, 6146023803786876285L ^ var1);
      this.X = new ri(var10003, N9.N(var10004));
      var10004 = new int[a<"y">(14576, 4295192883277534176L ^ var1)];
      var10004[0] = a<"y">(4640, 7039353798752319805L ^ var1);
      var10004[1] = a<"y">(23674, 3835310506707220323L ^ var1);
      var10004[2] = a<"y">(10523, 6195879338315809303L ^ var1);
      var10004[3] = a<"y">(9613, 8425098132151471751L ^ var1);
      var10004[4] = a<"y">(15667, 4118430432549967396L ^ var1);
      var10004[5] = a<"y">(27172, 7975513481284862246L ^ var1);
      var10004[a<"y">(4349, 3426680273660197878L ^ var1)] = a<"y">(23674, 3835310506707220323L ^ var1);
      var10004[a<"y">(5898, 8310972121310379012L ^ var1)] = a<"y">(32661, 5442495583394387079L ^ var1);
      var10004[a<"y">(2034, 638641946993405173L ^ var1)] = a<"y">(30275, 2639812024144584024L ^ var1);
      var10004[a<"y">(23519, 8773754476175945920L ^ var1)] = a<"y">(1164, 6904087570656604061L ^ var1);
      var10004[a<"y">(2630, 5436618217964577145L ^ var1)] = a<"y">(27073, 2672375314215748315L ^ var1);
      this.u = new bF(this, N9.N(var10004)).M(a<"y">(30152, 4969253249628724940L ^ var1)).A("");
      var10004 = new int[a<"y">(11718, 6631963054026262234L ^ var1)];
      var10004[0] = a<"y">(18282, 5575016510535429223L ^ var1);
      var10004[1] = a<"y">(19396, 646063421769310416L ^ var1);
      var10004[2] = a<"y">(27172, 7975513481284862246L ^ var1);
      var10004[3] = a<"y">(3629, 5230615644905383227L ^ var1);
      var10004[4] = a<"y">(21288, 8820753066589452321L ^ var1);
      var10004[5] = a<"y">(23674, 3835310506707220323L ^ var1);
      var10004[a<"y">(4349, 3426680273660197878L ^ var1)] = a<"y">(32661, 5442495583394387079L ^ var1);
      var10004[a<"y">(5898, 8310972121310379012L ^ var1)] = a<"y">(15331, 6468212758495891678L ^ var1);
      var10004[a<"y">(2034, 638641946993405173L ^ var1)] = a<"y">(9613, 8425098132151471751L ^ var1);
      var10004[a<"y">(23519, 8773754476175945920L ^ var1)] = a<"y">(29514, 3400939724929718356L ^ var1);
      var10004[a<"y">(2630, 5436618217964577145L ^ var1)] = a<"y">(21288, 8820753066589452321L ^ var1);
      var10004[a<"y">(14576, 4295192883277534176L ^ var1)] = a<"y">(23674, 3835310506707220323L ^ var1);
      this.V = new bZ(this, N9.N(var10004)).u(1);
      var10003 = this.V;
      var10004 = new int[a<"y">(2034, 638641946993405173L ^ var1)];
      var10004[0] = a<"y">(4640, 7039353798752319805L ^ var1);
      var10004[1] = a<"y">(23674, 3835310506707220323L ^ var1);
      var10004[2] = a<"y">(10523, 6195879338315809303L ^ var1);
      var10004[3] = a<"y">(9613, 8425098132151471751L ^ var1);
      var10004[4] = a<"y">(15667, 4118430432549967396L ^ var1);
      var10004[5] = a<"y">(27172, 7975513481284862246L ^ var1);
      var10004[a<"y">(4349, 3426680273660197878L ^ var1)] = a<"y">(23674, 3835310506707220323L ^ var1);
      var10004[a<"y">(5898, 8310972121310379012L ^ var1)] = a<"y">(30557, 153858297509043293L ^ var1);
      this.z = new ri(var10003, N9.N(var10004));
      this.j = new ri(
         this.V,
         N9.N(
            new int[]{
               a<"y">(15331, 6468212758495891678L ^ var1),
               a<"y">(15584, 2716669812759861240L ^ var1),
               a<"y">(21288, 8820753066589452321L ^ var1),
               a<"y">(19396, 646063421769310416L ^ var1),
               a<"y">(30557, 153858297509043293L ^ var1)
            }
         )
      );
      this.c = aZ.T();
      this.N = "";
   }

   @EventHandler
   public void k(Y5 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Uc.a J
      // 003: ldc2_w 74041227047625
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 5212570140641577588
      // 00b: lload 2
      // 00c: invokedynamic Ð (JJ)[La/AY; bsm=a/Uc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: aload 4
      // 016: ifnull 038
      // 019: invokevirtual a/Uc.k ()Z
      // 01c: ifne 037
      // 01f: goto 02c
      // 022: ldc2_w 5212364892655916896
      // 025: lload 2
      // 026: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: athrow
      // 02c: return
      // 02d: ldc2_w 5212364892655916896
      // 030: lload 2
      // 031: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: athrow
      // 037: aload 0
      // 038: aload 4
      // 03a: ifnull 06d
      // 03d: getfield a/Uc.j La/ri;
      // 040: invokevirtual a/ri.P ()Z
      // 043: ifeq 06c
      // 046: goto 053
      // 049: ldc2_w 5212364892655916896
      // 04c: lload 2
      // 04d: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: athrow
      // 053: aload 0
      // 054: getfield a/Uc.R La/bN;
      // 057: invokevirtual a/bN.O ()F
      // 05a: ldc_w 100.0
      // 05d: fdiv
      // 05e: invokestatic a/Gf.o (F)V
      // 061: return
      // 062: ldc2_w 5212364892655916896
      // 065: lload 2
      // 066: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: athrow
      // 06c: aload 0
      // 06d: aload 4
      // 06f: ifnull 0e6
      // 072: getfield a/Uc.M La/bZ;
      // 075: bipush 0
      // 076: invokevirtual a/bZ.L (I)Z
      // 079: ifeq 0d8
      // 07c: goto 089
      // 07f: ldc2_w 5212364892655916896
      // 082: lload 2
      // 083: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: athrow
      // 089: aload 0
      // 08a: aload 4
      // 08c: ifnull 0cd
      // 08f: goto 09c
      // 092: ldc2_w 5212364892655916896
      // 095: lload 2
      // 096: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: athrow
      // 09c: getfield a/Uc.c La/aZ;
      // 09f: getstatic a/Uc.q J
      // 0a2: invokevirtual a/aZ.C (J)Z
      // 0a5: ifeq 199
      // 0a8: goto 0b5
      // 0ab: ldc2_w 5212364892655916896
      // 0ae: lload 2
      // 0af: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: athrow
      // 0b5: aload 0
      // 0b6: getstatic a/Uc.b Ljava/lang/String;
      // 0b9: invokestatic a/Fh.h (Ljava/lang/String;)La/yR;
      // 0bc: putfield a/Uc.o La/yR;
      // 0bf: aload 0
      // 0c0: goto 0cd
      // 0c3: ldc2_w 5212364892655916896
      // 0c6: lload 2
      // 0c7: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: athrow
      // 0cd: getfield a/Uc.c La/aZ;
      // 0d0: invokevirtual a/aZ.W ()V
      // 0d3: aload 4
      // 0d5: ifnonnull 199
      // 0d8: aload 0
      // 0d9: goto 0e6
      // 0dc: ldc2_w 5212364892655916896
      // 0df: lload 2
      // 0e0: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: athrow
      // 0e6: aload 4
      // 0e8: ifnull 118
      // 0eb: getfield a/Uc.c La/aZ;
      // 0ee: getstatic a/Uc.q J
      // 0f1: invokevirtual a/aZ.C (J)Z
      // 0f4: ifeq 199
      // 0f7: goto 104
      // 0fa: ldc2_w 5212364892655916896
      // 0fd: lload 2
      // 0fe: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: athrow
      // 104: aload 0
      // 105: getfield a/Uc.u La/bF;
      // 108: invokevirtual a/bF.f ()Ljava/lang/Object;
      // 10b: goto 118
      // 10e: ldc2_w 5212364892655916896
      // 111: lload 2
      // 112: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: checkcast java/lang/String
      // 11b: astore 5
      // 11d: aload 5
      // 11f: aload 4
      // 121: ifnull 146
      // 124: invokestatic a/Qo.p (Ljava/lang/String;)Z
      // 127: ifeq 185
      // 12a: goto 137
      // 12d: ldc2_w 5212364892655916896
      // 130: lload 2
      // 131: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: athrow
      // 137: aload 5
      // 139: goto 146
      // 13c: ldc2_w 5212364892655916896
      // 13f: lload 2
      // 140: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: athrow
      // 146: aload 4
      // 148: ifnull 171
      // 14b: aload 0
      // 14c: getfield a/Uc.N Ljava/lang/String;
      // 14f: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 152: ifne 185
      // 155: goto 162
      // 158: ldc2_w 5212364892655916896
      // 15b: lload 2
      // 15c: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: athrow
      // 162: aload 5
      // 164: goto 171
      // 167: ldc2_w 5212364892655916896
      // 16a: lload 2
      // 16b: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: athrow
      // 171: invokestatic a/CPj.S (Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;
      // 174: aload 0
      // 175: aload 5
      // 177: invokedynamic accept (La/Uc;Ljava/lang/String;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, a/Uc.lambda$onTick$0 (Ljava/lang/String;La/yR;)V, (La/yR;)V ]
      // 17c: invokevirtual java/util/concurrent/CompletableFuture.thenAccept (Ljava/util/function/Consumer;)Ljava/util/concurrent/CompletableFuture;
      // 17f: pop
      // 180: aload 4
      // 182: ifnonnull 199
      // 185: aload 0
      // 186: getfield a/Uc.c La/aZ;
      // 189: invokevirtual a/aZ.W ()V
      // 18c: goto 199
      // 18f: ldc2_w 5212364892655916896
      // 192: lload 2
      // 193: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: athrow
      // 199: return
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 19): 19 a/Pl
      // try (24 -> 29): 30 a/Pl
      // try (26 -> 41): 41 a/Pl
      // try (46 -> 52): 53 a/Pl
      // try (48 -> 60): 61 a/Pl
      // try (57 -> 69): 70 a/Pl
      // try (65 -> 79): 80 a/Pl
      // try (84 -> 89): 90 a/Pl
      // try (94 -> 100): 101 a/Pl
      // try (96 -> 108): 109 a/Pl
      // try (115 -> 120): 121 a/Pl
      // try (118 -> 126): 127 a/Pl
      // try (131 -> 137): 138 a/Pl
      // try (133 -> 143): 144 a/Pl
      // try (148 -> 159): 160 a/Pl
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
      // 000: getstatic a/Uc.a J
      // 003: ldc2_w 13875073614714
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 121014749270549
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 92724622077104
      // 016: lxor
      // 017: lstore 8
      // 019: pop2
      // 01a: ldc2_w -5051478414043431993
      // 01d: lload 4
      // 01f: invokedynamic Ð (JJ)[La/AY; bsm=a/Uc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: astore 10
      // 026: aload 0
      // 027: aload 10
      // 029: ifnull 04d
      // 02c: invokevirtual a/Uc.k ()Z
      // 02f: ifne 04c
      // 032: goto 040
      // 035: ldc2_w -5051554950406609197
      // 038: lload 4
      // 03a: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: athrow
      // 040: return
      // 041: ldc2_w -5051554950406609197
      // 044: lload 4
      // 046: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: athrow
      // 04c: aload 0
      // 04d: getfield a/Uc.z La/ri;
      // 050: invokevirtual a/ri.P ()Z
      // 053: istore 11
      // 055: iload 11
      // 057: ifeq 09b
      // 05a: aload 0
      // 05b: aload 10
      // 05d: ifnull 091
      // 060: goto 06e
      // 063: ldc2_w -5051554950406609197
      // 066: lload 4
      // 068: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: athrow
      // 06e: getfield a/Uc.o La/yR;
      // 071: ifnonnull 09b
      // 074: goto 082
      // 077: ldc2_w -5051554950406609197
      // 07a: lload 4
      // 07c: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: athrow
      // 082: aload 0
      // 083: goto 091
      // 086: ldc2_w -5051554950406609197
      // 089: lload 4
      // 08b: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: athrow
      // 091: getstatic a/Uc.b Ljava/lang/String;
      // 094: invokestatic a/Fh.h (Ljava/lang/String;)La/yR;
      // 097: putfield a/Uc.o La/yR;
      // 09a: return
      // 09b: aload 2
      // 09c: invokevirtual a/J.q ()F
      // 09f: fstore 12
      // 0a1: aload 0
      // 0a2: getfield a/Uc.p La/bN;
      // 0a5: invokevirtual a/bN.O ()F
      // 0a8: fstore 13
      // 0aa: aload 0
      // 0ab: getfield a/Uc.R La/bN;
      // 0ae: invokevirtual a/bN.c ()I
      // 0b1: sipush 30557
      // 0b4: ldc2_w 153949926316361713
      // 0b7: lload 4
      // 0b9: lxor
      // 0ba: invokedynamic y (IJ)I bsm=a/Uc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: imul
      // 0c0: istore 14
      // 0c2: aload 0
      // 0c3: lload 8
      // 0c5: aload 2
      // 0c6: bipush 2
      // 0c7: anewarray 400
      // 0ca: dup_x1
      // 0cb: swap
      // 0cc: bipush 1
      // 0cd: swap
      // 0ce: aastore
      // 0cf: dup_x2
      // 0d0: dup_x2
      // 0d1: pop
      // 0d2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d5: bipush 0
      // 0d6: swap
      // 0d7: aastore
      // 0d8: invokevirtual a/Uc.O ([Ljava/lang/Object;)Ljava/util/List;
      // 0db: astore 15
      // 0dd: aload 15
      // 0df: aload 10
      // 0e1: ifnull 108
      // 0e4: invokeinterface java/util/List.isEmpty ()Z 1
      // 0e9: ifeq 106
      // 0ec: goto 0fa
      // 0ef: ldc2_w -5051554950406609197
      // 0f2: lload 4
      // 0f4: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: athrow
      // 0fa: return
      // 0fb: ldc2_w -5051554950406609197
      // 0fe: lload 4
      // 100: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: athrow
      // 106: aload 15
      // 108: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 10d: astore 16
      // 10f: aload 16
      // 111: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 116: ifeq 1be
      // 119: aload 16
      // 11b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 120: checkcast a/SI
      // 123: astore 17
      // 125: aload 10
      // 127: ifnull 183
      // 12a: iload 11
      // 12c: ifeq 188
      // 12f: goto 13d
      // 132: ldc2_w -5051554950406609197
      // 135: lload 4
      // 137: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: athrow
      // 13d: aload 0
      // 13e: aload 17
      // 140: lload 6
      // 142: fload 12
      // 144: fload 13
      // 146: iload 14
      // 148: bipush 5
      // 149: anewarray 400
      // 14c: dup_x1
      // 14d: swap
      // 14e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 151: bipush 4
      // 152: swap
      // 153: aastore
      // 154: dup_x1
      // 155: swap
      // 156: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 159: bipush 3
      // 15a: swap
      // 15b: aastore
      // 15c: dup_x1
      // 15d: swap
      // 15e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 161: bipush 2
      // 162: swap
      // 163: aastore
      // 164: dup_x2
      // 165: dup_x2
      // 166: pop
      // 167: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 16a: bipush 1
      // 16b: swap
      // 16c: aastore
      // 16d: dup_x1
      // 16e: swap
      // 16f: bipush 0
      // 170: swap
      // 171: aastore
      // 172: invokevirtual a/Uc.N ([Ljava/lang/Object;)V
      // 175: goto 183
      // 178: ldc2_w -5051554950406609197
      // 17b: lload 4
      // 17d: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: athrow
      // 183: aload 10
      // 185: ifnonnull 1b9
      // 188: aload 0
      // 189: aload 17
      // 18b: fload 12
      // 18d: fload 13
      // 18f: bipush 3
      // 190: anewarray 400
      // 193: dup_x1
      // 194: swap
      // 195: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 198: bipush 2
      // 199: swap
      // 19a: aastore
      // 19b: dup_x1
      // 19c: swap
      // 19d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1a0: bipush 1
      // 1a1: swap
      // 1a2: aastore
      // 1a3: dup_x1
      // 1a4: swap
      // 1a5: bipush 0
      // 1a6: swap
      // 1a7: aastore
      // 1a8: invokevirtual a/Uc.q ([Ljava/lang/Object;)V
      // 1ab: goto 1b9
      // 1ae: ldc2_w -5051554950406609197
      // 1b1: lload 4
      // 1b3: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: athrow
      // 1b9: aload 10
      // 1bb: ifnonnull 10f
      // 1be: return
      // try (18 -> 23): 24 a/Pl
      // try (21 -> 29): 29 a/Pl
      // try (37 -> 42): 43 a/Pl
      // try (39 -> 49): 50 a/Pl
      // try (47 -> 55): 56 a/Pl
      // try (100 -> 105): 106 a/Pl
      // try (103 -> 111): 111 a/Pl
      // try (125 -> 129): 130 a/Pl
      // try (127 -> 173): 174 a/Pl
      // try (178 -> 204): 205 a/Pl
   }

   private List O(Object[] param1) {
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
      // 0c: getstatic a/Uc.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -5779248598324728343
      // 15: lload 2
      // 16: invokedynamic Ð (JJ)[La/AY; bsm=a/Uc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: new java/util/ArrayList
      // 1e: dup
      // 1f: invokespecial java/util/ArrayList.<init> ()V
      // 22: astore 6
      // 24: aload 1
      // 25: bipush 1
      // 26: aaload
      // 27: checkcast a/J
      // 2a: invokevirtual a/J.X ()Ljava/util/List;
      // 2d: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 32: astore 7
      // 34: astore 5
      // 36: aload 7
      // 38: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 3d: ifeq 9a
      // 40: aload 7
      // 42: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 47: checkcast a/O3
      // 4a: astore 8
      // 4c: aload 5
      // 4e: lconst_0
      // 4f: lload 2
      // 50: lcmp
      // 51: ifgt 97
      // 54: ifnull 95
      // 57: aload 0
      // 58: getfield a/Uc.h La/AB;
      // 5b: aload 8
      // 5d: invokevirtual a/AB.f (La/O3;)Z
      // 60: lconst_0
      // 61: lload 2
      // 62: lcmp
      // 63: ifgt 94
      // 66: ifne 88
      // 69: goto 76
      // 6c: ldc2_w -5779469995336994563
      // 6f: lload 2
      // 70: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: athrow
      // 76: aload 5
      // 78: ifnonnull 36
      // 7b: goto 88
      // 7e: ldc2_w -5779469995336994563
      // 81: lload 2
      // 82: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: athrow
      // 88: aload 6
      // 8a: aload 8
      // 8c: invokevirtual a/O3.S ()La/SI;
      // 8f: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 94: pop
      // 95: aload 5
      // 97: ifnonnull 36
      // 9a: lconst_0
      // 9b: lload 2
      // 9c: lcmp
      // 9d: ifge 36
      // a0: aload 6
      // a2: areturn
      // try (34 -> 49): 50 a/Pl
      // try (40 -> 56): 57 a/Pl
   }

   private void q(Object[] var1) {
      ia.N().n().K((SI)var1[0], C0b.k(this.g.C()).m(), (Float)var1[2], (Float)var1[1]);
   }

   private void N(Object[] var1) {
      SI var5 = (SI)var1[0];
      int var6 = (Integer)var1[4];
      long var2 = (Long)var1[1];
      var2 = a ^ var2;
      AY[] var10000 = b<"Ð">(1256159461016572748L, var2);
      mz var9 = var5.h((Float)var1[2]);
      double var10 = System.currentTimeMillis() % var6;
      AY[] var8 = var10000;
      double var12 = Math.sin(var10 / var6 * Math.PI) * var5.T();

      label20: {
         try {
            if (var8 == null) {
               return;
            }

            if (!this.k.f()) {
               break label20;
            }
         } catch (Pl var14) {
            throw b<"Ð">(var14, 1255951189391265368L, var2);
         }

         var9 = var9.x(0.0, var12, 0.0);
      }

      ia.N().n().C(var9, (Float)var1[3], C0b.k(this.g.C()).m(), this.o);
   }

   static {
      a();
      long var16 = a ^ 104395859548537L;
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)(var16 << var19 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var20 = var18.doFinal("X\u007f\u009déUÎ\u0096'".getBytes("ISO-8859-1"));
      String var29 = a(var20).intern();
      int var10001 = -1;
      b = var29;
      l = new HashMap(13);
      Cipher var5;
      var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)(var16 << var6 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var11 = new long[36];
      int var8 = 0;
      String var9 = "ä\u000eE\b \u0015P·Ôá\u000eqb\u00156~6sÙX]moúºÖ&Ã¦ëCâ\u0019G\u0018_\u0017\u000f'\u001c\u009aµ\u0004\u0087\u001bS\u001d\u000b\u0099nÖ<'\u000b-\u001dï>' \u00ad\u0005>,\u0086\u0086ð\u009a>ïç«\u001bÉ©\u0090ÏÑHGÛ\u001c\u009b&\u0098CÔ\u0007RV³ÓæÊ\u000e.¥\u000f8\u009a#\u0090N,ßþÍá@1;Æ?<ü¨\u0086í\u000f°ê~\u008cuÈãIß\u0091\u008dÅt³\\g\u0083ñÕUß³Pª\u0088ûsCÖòÖ!u\u0089¾iéû_}\u000fÛÿ\"×ý©\u009d¬$Ç\u0081¤««z¤Ø\u0017þ¥«\t°Bh~g\u0007:\u00adJÃ©\u0088Á\u0017F\u0010/\u0006È_7'[\u0018\u0083\u009b\u001cÏ~´æN\u001cµ\u0002ÿ\tìÏ\u0090rÆ§ºß1\u0016øsS+²ý$UqOwóå\rf7}DM\u001d\rAÙH3J]ë\bë'\u00ad\u0090¥D¾»Tk\bBË'";
      int var10 = "ä\u000eE\b \u0015P·Ôá\u000eqb\u00156~6sÙX]moúºÖ&Ã¦ëCâ\u0019G\u0018_\u0017\u000f'\u001c\u009aµ\u0004\u0087\u001bS\u001d\u000b\u0099nÖ<'\u000b-\u001dï>' \u00ad\u0005>,\u0086\u0086ð\u009a>ïç«\u001bÉ©\u0090ÏÑHGÛ\u001c\u009b&\u0098CÔ\u0007RV³ÓæÊ\u000e.¥\u000f8\u009a#\u0090N,ßþÍá@1;Æ?<ü¨\u0086í\u000f°ê~\u008cuÈãIß\u0091\u008dÅt³\\g\u0083ñÕUß³Pª\u0088ûsCÖòÖ!u\u0089¾iéû_}\u000fÛÿ\"×ý©\u009d¬$Ç\u0081¤««z¤Ø\u0017þ¥«\t°Bh~g\u0007:\u00adJÃ©\u0088Á\u0017F\u0010/\u0006È_7'[\u0018\u0083\u009b\u001cÏ~´æN\u001cµ\u0002ÿ\tìÏ\u0090rÆ§ºß1\u0016øsS+²ý$UqOwóå\rf7}DM\u001d\rAÙH3J]ë\bë'\u00ad\u0090¥D¾»Tk\bBË'"
         .length();
      byte var7 = 0;

      label39:
      while (true) {
         var10001 = var7;
         var7 += 8;
         byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
         long[] var23 = var11;
         var10001 = var8++;
         long var31 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var36 = -1;

         while (true) {
            long var13 = var31;
            byte[] var15 = var5.doFinal(
               new byte[]{
                  (byte)(var13 >>> 56),
                  (byte)(var13 >>> 48),
                  (byte)(var13 >>> 40),
                  (byte)(var13 >>> 32),
                  (byte)(var13 >>> 24),
                  (byte)(var13 >>> 16),
                  (byte)(var13 >>> 8),
                  (byte)var13
               }
            );
            long var39 = (var15[0] & 255L) << 56
               | (var15[1] & 255L) << 48
               | (var15[2] & 255L) << 40
               | (var15[3] & 255L) << 32
               | (var15[4] & 255L) << 24
               | (var15[5] & 255L) << 16
               | (var15[6] & 255L) << 8
               | var15[7] & 255L;
            switch (var36) {
               case 0:
                  var23[var10001] = var39;
                  if (var7 >= var10) {
                     d = var11;
                     f = new ConcurrentHashMap();
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 2893462160652685979L;
                     byte[] var4 = var0.doFinal(
                        new byte[]{
                           (byte)(var2 >>> 56),
                           (byte)(var2 >>> 48),
                           (byte)(var2 >>> 40),
                           (byte)(var2 >>> 32),
                           (byte)(var2 >>> 24),
                           (byte)(var2 >>> 16),
                           (byte)(var2 >>> 8),
                           (byte)var2
                        }
                     );
                     long var34 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     byte var28 = -1;
                     q = var34;
                     return;
                  }
                  break;
               default:
                  var23[var10001] = var39;
                  if (var7 < var10) {
                     continue label39;
                  }

                  var9 = "ÙÂ\t:\u008e\u007fß\u009b°½óì![`\u0088";
                  var10 = "ÙÂ\t:\u008e\u007fß\u009b°½óì![`\u0088".length();
                  var7 = 0;
            }

            byte var27 = var7;
            var7 += 8;
            var12 = var9.substring(var27, var7).getBytes("ISO-8859-1");
            var23 = var11;
            var10001 = var8++;
            var31 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            var36 = 0;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 2389;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = f.get(var14);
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
      long var5 = d[var3];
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
      Object[] var9 = (Object[])l.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            l.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/Uc", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = f.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/Uc" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (s[var4] != null) {
         return var4;
      }

      Object var5 = r[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 58;
         case 1 -> 36;
         case 2 -> 19;
         case 3 -> 37;
         case 4 -> 23;
         case 5 -> 57;
         case 6 -> 42;
         case 7 -> 45;
         case 8 -> 44;
         case 9 -> 8;
         case 10 -> 14;
         case 11 -> 6;
         case 12 -> 41;
         case 13 -> 59;
         case 14 -> 21;
         case 15 -> 17;
         case 16 -> 11;
         case 17 -> 62;
         case 18 -> 15;
         case 19 -> 53;
         case 20 -> 63;
         case 21 -> 5;
         case 22 -> 54;
         case 23 -> 51;
         case 24 -> 34;
         case 25 -> 60;
         case 26 -> 49;
         case 27 -> 4;
         case 28 -> 29;
         case 29 -> 38;
         case 30 -> 33;
         case 31 -> 31;
         case 32 -> 47;
         case 33 -> 2;
         case 34 -> 50;
         case 35 -> 13;
         case 36 -> 0;
         case 37 -> 1;
         case 38 -> 12;
         case 39 -> 61;
         case 40 -> 39;
         case 41 -> 27;
         case 42 -> 30;
         case 43 -> 46;
         case 44 -> 40;
         case 45 -> 52;
         case 46 -> 20;
         case 47 -> 48;
         case 48 -> 24;
         case 49 -> 35;
         case 50 -> 22;
         case 51 -> 16;
         case 52 -> 32;
         case 53 -> 56;
         case 54 -> 43;
         case 55 -> 55;
         case 56 -> 25;
         case 57 -> 26;
         case 58 -> 18;
         case 59 -> 28;
         case 60 -> 10;
         case 61 -> 7;
         case 62 -> 3;
         default -> 9;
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

      s[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      r[0] = ".9+@";
      r[1] = "i9\u001fU";
      r[2] = "rx4?";
      r[3] = "\\?&J\u0015j<";
      r[4] = "x\u007f\u0012\u0001\u0001!sp\u0003N`/x{\u0007\u0014";
      r[5] = ")\u0000fZ:am\u0017t(l\u000e*L/Fzk,\u0016tG\u00057.AqW`1t\u001ap(";
      r[6] = "O5{_\u0000}\u000f8#UaKv}rE\u0002fG6=]\u0007\u0000";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = r[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(s[var4], false, Uc.class.getClassLoader());
            r[var4] = var5;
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
      Object var5 = r[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = s[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            r[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  r[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(291555784843616L, 0L);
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
      Object var5 = r[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = s[var4];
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
            r[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(291555784843616L, 0L);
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
                  r[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(291555784843616L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'X' && var8 != 'C' && var8 != 'U' && var8 != 229) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)r[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'c') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 208) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)r[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'X') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'C') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'U') {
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
         throw new RuntimeException("a/Uc" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
