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

public class X3 extends PC<PA> {
   public static final X3 Y;
   private static final long a = odd.RJ(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final ConcurrentMap g;
   private static final Map h;
   private static final Object[] i = new Object[32];
   private static final String[] k = new String[32];

   private X3(long var1) {
      var1 = a ^ var1;
      String var10003 = a<"c">(29287, 7441874060470163202L ^ var1);
      CNr[] var10004 = new CNr[b<"a">(22862, 1287548849883870474L ^ var1)];
      var10004[0] = new CNr(
         a<"c">(30571, 6858398406459396650L ^ var1), new lR(d<"Ç">(3331055144513012129L, var1), a<"c">(28320, 1988429408156191737L ^ var1), false), false
      );
      var10004[1] = new CNr(
         a<"c">(11441, 8239608958402447846L ^ var1), new lR(d<"Ç">(3331484142409571638L, var1), a<"c">(27277, 6585123622401347556L ^ var1), false), true
      );
      var10004[2] = new CNr(
         a<"c">(20097, 1968127250383186908L ^ var1), new lR(d<"Ç">(3331055144513012129L, var1), a<"c">(28320, 1988429408156191737L ^ var1), false), false
      );
      var10004[3] = new CNr(
         a<"c">(31266, 5230127619142950764L ^ var1), new lR(d<"Ç">(3331055144513012129L, var1), a<"c">(24164, 867533627613035314L ^ var1), false), false
      );
      var10004[4] = new CNr(a<"c">(230, 7848011207730783620L ^ var1), new lR(d<"Ç">(3330531551465494655L, var1), null, false), true);
      var10004[5] = new CNr(a<"c">(28197, 1436628237825084238L ^ var1), new lR(d<"Ç">(3330531551465494655L, var1), null, false), true);
      var10004[b<"a">(14225, 7730038371039058900L ^ var1)] = new CNr(
         a<"c">(1853, 835617633960452718L ^ var1), new lR(d<"Ç">(3330531551465494655L, var1), null, false), true
      );
      var10004[b<"a">(15873, 5981750388567839297L ^ var1)] = new CNr(
         a<"c">(5435, 4738424768702214240L ^ var1), new lR(d<"Ç">(3330531551465494655L, var1), null, false), true
      );
      var10004[b<"a">(5060, 9102515805958389634L ^ var1)] = new CNr(
         a<"c">(7240, 6734687114372348203L ^ var1), new lR(d<"Ç">(3331055144513012129L, var1), a<"c">(28320, 1988429408156191737L ^ var1), false), false
      );
      var10004[b<"a">(16057, 7320199539449303798L ^ var1)] = new CNr(
         a<"c">(27986, 3787261544764606470L ^ var1), new lR(d<"Ç">(3331484142409571638L, var1), a<"c">(27277, 6585123622401347556L ^ var1), false), true
      );
      var10004[b<"a">(19875, 5238638254530617826L ^ var1)] = new CNr(
         a<"c">(15822, 1265185388122855555L ^ var1), new lR(d<"Ç">(3330531551465494655L, var1), null, false), true
      );
      var10004[b<"a">(24425, 7083377527725978403L ^ var1)] = new CNr(
         a<"c">(11253, 6761764781781667519L ^ var1), new lR(d<"Ç">(3331186021104545495L, var1), null, false), true
      );
      var10004[b<"a">(2640, 7819533651531114013L ^ var1)] = new CNr(
         a<"c">(27758, 3864391574722513215L ^ var1), new lR(d<"Ç">(3331186021104545495L, var1), null, false), true
      );
      var10004[b<"a">(10336, 3543616499008275497L ^ var1)] = new CNr(
         a<"c">(523, 856849493961205598L ^ var1), new lR(d<"Ç">(3331055144513012129L, var1), a<"c">(27245, 7568606939469745933L ^ var1), false), false
      );
      List var4 = List.of(var10004);
      Fn[] var10005 = new Fn[b<"a">(3777, 1047921016969568905L ^ var1)];
      var10005[0] = new Fn(a<"c">(27041, 8374249720118480123L ^ var1), List.of());
      var10005[1] = new Fn(a<"c">(16454, 4516729042159084800L ^ var1), List.of());
      var10005[2] = new Fn(a<"c">(14920, 736780638378450695L ^ var1), List.of());
      var10005[3] = new Fn(a<"c">(9830, 2365493544278344462L ^ var1), List.of());
      var10005[4] = new Fn(a<"c">(2361, 567312315016277113L ^ var1), List.of());
      var10005[5] = new Fn(a<"c">(15315, 2716505659700862615L ^ var1), List.of());
      var10005[b<"a">(14225, 7730038371039058900L ^ var1)] = new Fn(a<"c">(32131, 1109375295598762215L ^ var1), List.of());
      var10005[b<"a">(15873, 5981750388567839297L ^ var1)] = new Fn(a<"c">(5679, 2175746996508521320L ^ var1), List.of());
      var10005[b<"a">(5060, 9102515805958389634L ^ var1)] = new Fn(a<"c">(7187, 788621541854804338L ^ var1), List.of());
      var10005[b<"a">(16057, 7320199539449303798L ^ var1)] = new Fn(a<"c">(5491, 8735152262088454164L ^ var1), List.of());
      var10005[b<"a">(19875, 5238638254530617826L ^ var1)] = new Fn(a<"c">(21095, 1424351166592137013L ^ var1), List.of());
      var10005[b<"a">(24425, 7083377527725978403L ^ var1)] = new Fn(
         a<"c">(26064, 7966999495504593038L ^ var1), List.of(new lR(d<"Ç">(3331484142409571638L, var1), a<"c">(27245, 7568606939469745933L ^ var1), false))
      );
      var10005[b<"a">(2640, 7819533651531114013L ^ var1)] = new Fn(a<"c">(23615, 1874925714659391847L ^ var1), List.of());
      var10005[b<"a">(10336, 3543616499008275497L ^ var1)] = new Fn(
         a<"c">(3945, 5908335512667515446L ^ var1), List.of(new lR(d<"Ç">(3331484142409571638L, var1), a<"c">(24164, 867533627613035314L ^ var1), false))
      );
      var10005[b<"a">(22862, 1287548849883870474L ^ var1)] = new Fn(a<"c">(24451, 5469029263897279174L ^ var1), List.of());
      var10005[b<"a">(11568, 148809519550792055L ^ var1)] = new Fn(
         a<"c">(2093, 7202823238189444477L ^ var1), List.of(new lR(d<"Ç">(3331484142409571638L, var1), a<"c">(27245, 7568606939469745933L ^ var1), false))
      );
      var10005[b<"a">(10766, 5894776749688849984L ^ var1)] = new Fn(a<"c">(25370, 7676921560868357744L ^ var1), List.of());
      var10005[b<"a">(6641, 4594312560119363002L ^ var1)] = new Fn(
         a<"c">(24335, 5019599754329176647L ^ var1), List.of(new lR(d<"Ç">(3331484142409571638L, var1), a<"c">(24164, 867533627613035314L ^ var1), false))
      );
      var10005[b<"a">(20752, 2852418549944122716L ^ var1)] = new Fn(
         a<"c">(12015, 2176584236671159219L ^ var1), List.of(new lR(d<"Ç">(3331484142409571638L, var1), a<"c">(24164, 867533627613035314L ^ var1), false))
      );
      super(
         new ma(
            var10003,
            var4,
            List.of(var10005),
            List.of(
               new eg(a<"c">(11220, 5114513943906930354L ^ var1), a<"c">(26079, 3912487265307820180L ^ var1)),
               new eg(a<"c">(10566, 2423664173120637956L ^ var1), a<"c">(11001, 7331038079610408885L ^ var1)),
               new eg(a<"c">(19303, 2326246552221199918L ^ var1), a<"c">(13035, 7396095228862519208L ^ var1))
            )
         ),
         PA.class
      );
   }

   @Override
   public List<_A<?>> s() {
      long var1 = a ^ 30218115327947L;
      return List.of(
         d<"Ç">(8393566517907114825L, var1), d<"Ç">(8394432525647022137L, var1), d<"Ç">(8393755105814845134L, var1), d<"Ç">(8393929300080755007L, var1)
      );
   }

   public HQ n(PA var1, int var2) {
      long var3 = a ^ 55066110393447L;
      long var5 = var3 ^ 103212312910596L;
      long var7 = var3 ^ 116910698506816L;
      long var9 = var3 ^ 97990252988200L;

      try {
         switch (var2) {
            case 0:
               return var1.x(new Object[]{var7});
            case 1:
               return var1.G;
            case 2:
               return var1.H(new Object[]{var5});
            case 3:
               return var1.D;
            case 4:
               return var1.z;
            case 5:
               return var1.P;
            case 6:
               return var1.M;
            case 7:
               return var1.N;
            case 8:
               return var1.u(new Object[]{var9});
            case 9:
               return var1.v;
            case 10:
               return var1.x;
            case 11:
               return var1.R;
            case 12:
               return var1.U;
            case 13:
               return var1.d;
            default:
               throw d<"Ì">(this, var2, 3445511688922128327L, var3);
         }
      } catch (Pl var11) {
         throw d<"J">(var11, 3446183491492364424L, var3);
      }
   }

   public void F(PA param1, int param2, DA param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/X3.a J
      // 003: ldc2_w 34457282670408
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 27535091020635
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 44926341451381
      // 016: lxor
      // 017: lstore 8
      // 019: dup2
      // 01a: ldc2_w 135028963291313
      // 01d: lxor
      // 01e: lstore 10
      // 020: dup2
      // 021: ldc2_w 18759510209803
      // 024: lxor
      // 025: lstore 12
      // 027: dup2
      // 028: ldc2_w 28253744547359
      // 02b: lxor
      // 02c: lstore 14
      // 02e: dup2
      // 02f: ldc2_w 47623043199917
      // 032: lxor
      // 033: lstore 16
      // 035: dup2
      // 036: ldc2_w 89229669240022
      // 039: lxor
      // 03a: lstore 18
      // 03c: dup2
      // 03d: ldc2_w 104434695492603
      // 040: lxor
      // 041: lstore 20
      // 043: dup2
      // 044: ldc2_w 46150902253313
      // 047: lxor
      // 048: lstore 22
      // 04a: dup2
      // 04b: ldc2_w 6696784582918
      // 04e: lxor
      // 04f: lstore 24
      // 051: dup2
      // 052: ldc2_w 111853507162773
      // 055: lxor
      // 056: lstore 26
      // 058: dup2
      // 059: ldc2_w 79260356760940
      // 05c: lxor
      // 05d: lstore 28
      // 05f: dup2
      // 060: ldc2_w 117360846410964
      // 063: lxor
      // 064: lstore 30
      // 066: dup2
      // 067: ldc2_w 34070787982351
      // 06a: lxor
      // 06b: dup2
      // 06c: bipush 56
      // 06e: lushr
      // 06f: l2i
      // 070: istore 32
      // 072: dup2
      // 073: bipush 8
      // 075: lshl
      // 076: bipush 32
      // 078: lushr
      // 079: l2i
      // 07a: istore 33
      // 07c: dup2
      // 07d: bipush 40
      // 07f: lshl
      // 080: bipush 40
      // 082: lushr
      // 083: l2i
      // 084: istore 34
      // 086: pop2
      // 087: dup2
      // 088: ldc2_w 33584232193523
      // 08b: lxor
      // 08c: lstore 35
      // 08e: dup2
      // 08f: ldc2_w 133836706573528
      // 092: lxor
      // 093: lstore 37
      // 095: dup2
      // 096: ldc2_w 4026100710997
      // 099: lxor
      // 09a: lstore 39
      // 09c: dup2
      // 09d: ldc2_w 74369572445363
      // 0a0: lxor
      // 0a1: lstore 41
      // 0a3: pop2
      // 0a4: ldc2_w 4395101711980441508
      // 0a7: lload 4
      // 0a9: invokedynamic J (JJ)I bsm=a/X3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: istore 43
      // 0b0: iload 2
      // 0b1: tableswitch 926 0 18 91 118 156 194 232 270 308 366 404 442 480 518 578 616 674 712 770 808 868
      // 10c: aload 1
      // 10d: bipush 0
      // 10e: anewarray 257
      // 111: invokevirtual a/PA.y ([Ljava/lang/Object;)V
      // 114: iload 43
      // 116: ifne 467
      // 119: goto 127
      // 11c: ldc2_w 4394493868185408423
      // 11f: lload 4
      // 121: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/X3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: athrow
      // 127: aload 1
      // 128: lload 26
      // 12a: bipush 1
      // 12b: anewarray 257
      // 12e: dup_x2
      // 12f: dup_x2
      // 130: pop
      // 131: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 134: bipush 0
      // 135: swap
      // 136: aastore
      // 137: invokevirtual a/PA.r ([Ljava/lang/Object;)V
      // 13a: iload 43
      // 13c: ifne 467
      // 13f: goto 14d
      // 142: ldc2_w 4394493868185408423
      // 145: lload 4
      // 147: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/X3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: athrow
      // 14d: aload 1
      // 14e: lload 6
      // 150: bipush 1
      // 151: anewarray 257
      // 154: dup_x2
      // 155: dup_x2
      // 156: pop
      // 157: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 15a: bipush 0
      // 15b: swap
      // 15c: aastore
      // 15d: invokevirtual a/PA.b ([Ljava/lang/Object;)V
      // 160: iload 43
      // 162: ifne 467
      // 165: goto 173
      // 168: ldc2_w 4394493868185408423
      // 16b: lload 4
      // 16d: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/X3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: athrow
      // 173: aload 1
      // 174: lload 30
      // 176: bipush 1
      // 177: anewarray 257
      // 17a: dup_x2
      // 17b: dup_x2
      // 17c: pop
      // 17d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 180: bipush 0
      // 181: swap
      // 182: aastore
      // 183: invokevirtual a/PA.s ([Ljava/lang/Object;)V
      // 186: iload 43
      // 188: ifne 467
      // 18b: goto 199
      // 18e: ldc2_w 4394493868185408423
      // 191: lload 4
      // 193: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/X3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: athrow
      // 199: aload 1
      // 19a: lload 37
      // 19c: bipush 1
      // 19d: anewarray 257
      // 1a0: dup_x2
      // 1a1: dup_x2
      // 1a2: pop
      // 1a3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1a6: bipush 0
      // 1a7: swap
      // 1a8: aastore
      // 1a9: invokevirtual a/PA.K ([Ljava/lang/Object;)V
      // 1ac: iload 43
      // 1ae: ifne 467
      // 1b1: goto 1bf
      // 1b4: ldc2_w 4394493868185408423
      // 1b7: lload 4
      // 1b9: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/X3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: athrow
      // 1bf: aload 1
      // 1c0: lload 39
      // 1c2: bipush 1
      // 1c3: anewarray 257
      // 1c6: dup_x2
      // 1c7: dup_x2
      // 1c8: pop
      // 1c9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1cc: bipush 0
      // 1cd: swap
      // 1ce: aastore
      // 1cf: invokevirtual a/PA.m ([Ljava/lang/Object;)V
      // 1d2: iload 43
      // 1d4: ifne 467
      // 1d7: goto 1e5
      // 1da: ldc2_w 4394493868185408423
      // 1dd: lload 4
      // 1df: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/X3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: athrow
      // 1e5: aload 1
      // 1e6: iload 32
      // 1e8: i2b
      // 1e9: iload 33
      // 1eb: iload 34
      // 1ed: bipush 3
      // 1ee: anewarray 257
      // 1f1: dup_x1
      // 1f2: swap
      // 1f3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1f6: bipush 2
      // 1f7: swap
      // 1f8: aastore
      // 1f9: dup_x1
      // 1fa: swap
      // 1fb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1fe: bipush 1
      // 1ff: swap
      // 200: aastore
      // 201: dup_x1
      // 202: swap
      // 203: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 206: bipush 0
      // 207: swap
      // 208: aastore
      // 209: invokevirtual a/PA.O ([Ljava/lang/Object;)V
      // 20c: iload 43
      // 20e: ifne 467
      // 211: goto 21f
      // 214: ldc2_w 4394493868185408423
      // 217: lload 4
      // 219: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/X3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21e: athrow
      // 21f: aload 1
      // 220: lload 14
      // 222: bipush 1
      // 223: anewarray 257
      // 226: dup_x2
      // 227: dup_x2
      // 228: pop
      // 229: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 22c: bipush 0
      // 22d: swap
      // 22e: aastore
      // 22f: invokevirtual a/PA.G ([Ljava/lang/Object;)V
      // 232: iload 43
      // 234: ifne 467
      // 237: goto 245
      // 23a: ldc2_w 4394493868185408423
      // 23d: lload 4
      // 23f: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/X3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: athrow
      // 245: aload 1
      // 246: lload 24
      // 248: bipush 1
      // 249: anewarray 257
      // 24c: dup_x2
      // 24d: dup_x2
      // 24e: pop
      // 24f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 252: bipush 0
      // 253: swap
      // 254: aastore
      // 255: invokevirtual a/PA.L ([Ljava/lang/Object;)V
      // 258: iload 43
      // 25a: ifne 467
      // 25d: goto 26b
      // 260: ldc2_w 4394493868185408423
      // 263: lload 4
      // 265: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/X3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26a: athrow
      // 26b: aload 1
      // 26c: lload 16
      // 26e: bipush 1
      // 26f: anewarray 257
      // 272: dup_x2
      // 273: dup_x2
      // 274: pop
      // 275: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 278: bipush 0
      // 279: swap
      // 27a: aastore
      // 27b: invokevirtual a/PA.S ([Ljava/lang/Object;)V
      // 27e: iload 43
      // 280: ifne 467
      // 283: goto 291
      // 286: ldc2_w 4394493868185408423
      // 289: lload 4
      // 28b: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/X3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 290: athrow
      // 291: aload 1
      // 292: lload 10
      // 294: bipush 1
      // 295: anewarray 257
      // 298: dup_x2
      // 299: dup_x2
      // 29a: pop
      // 29b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 29e: bipush 0
      // 29f: swap
      // 2a0: aastore
      // 2a1: invokevirtual a/PA.t ([Ljava/lang/Object;)V
      // 2a4: iload 43
      // 2a6: ifne 467
      // 2a9: goto 2b7
      // 2ac: ldc2_w 4394493868185408423
      // 2af: lload 4
      // 2b1: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/X3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b6: athrow
      // 2b7: aload 1
      // 2b8: aload 3
      // 2b9: bipush 0
      // 2ba: ldc2_w 4394890600653632075
      // 2bd: lload 4
      // 2bf: invokedynamic Ì (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=a/X3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c4: lload 20
      // 2c6: dup2_x1
      // 2c7: pop2
      // 2c8: checkcast a/HC
      // 2cb: bipush 2
      // 2cc: anewarray 257
      // 2cf: dup_x1
      // 2d0: swap
      // 2d1: bipush 1
      // 2d2: swap
      // 2d3: aastore
      // 2d4: dup_x2
      // 2d5: dup_x2
      // 2d6: pop
      // 2d7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2da: bipush 0
      // 2db: swap
      // 2dc: aastore
      // 2dd: invokevirtual a/PA.E ([Ljava/lang/Object;)V
      // 2e0: iload 43
      // 2e2: ifne 467
      // 2e5: goto 2f3
      // 2e8: ldc2_w 4394493868185408423
      // 2eb: lload 4
      // 2ed: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/X3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f2: athrow
      // 2f3: aload 1
      // 2f4: lload 12
      // 2f6: bipush 1
      // 2f7: anewarray 257
      // 2fa: dup_x2
      // 2fb: dup_x2
      // 2fc: pop
      // 2fd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 300: bipush 0
      // 301: swap
      // 302: aastore
      // 303: invokevirtual a/PA.Y ([Ljava/lang/Object;)V
      // 306: iload 43
      // 308: ifne 467
      // 30b: goto 319
      // 30e: ldc2_w 4394493868185408423
      // 311: lload 4
      // 313: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/X3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 318: athrow
      // 319: aload 1
      // 31a: aload 3
      // 31b: bipush 0
      // 31c: ldc2_w 4394890600653632075
      // 31f: lload 4
      // 321: invokedynamic Ì (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=a/X3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 326: checkcast a/Cw
      // 329: lload 41
      // 32b: bipush 2
      // 32c: anewarray 257
      // 32f: dup_x2
      // 330: dup_x2
      // 331: pop
      // 332: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 335: bipush 1
      // 336: swap
      // 337: aastore
      // 338: dup_x1
      // 339: swap
      // 33a: bipush 0
      // 33b: swap
      // 33c: aastore
      // 33d: invokevirtual a/PA.v ([Ljava/lang/Object;)V
      // 340: iload 43
      // 342: ifne 467
      // 345: goto 353
      // 348: ldc2_w 4394493868185408423
      // 34b: lload 4
      // 34d: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/X3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 352: athrow
      // 353: aload 1
      // 354: lload 28
      // 356: bipush 1
      // 357: anewarray 257
      // 35a: dup_x2
      // 35b: dup_x2
      // 35c: pop
      // 35d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 360: bipush 0
      // 361: swap
      // 362: aastore
      // 363: invokevirtual a/PA.I ([Ljava/lang/Object;)V
      // 366: iload 43
      // 368: ifne 467
      // 36b: goto 379
      // 36e: ldc2_w 4394493868185408423
      // 371: lload 4
      // 373: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/X3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 378: athrow
      // 379: aload 1
      // 37a: aload 3
      // 37b: bipush 0
      // 37c: ldc2_w 4394890600653632075
      // 37f: lload 4
      // 381: invokedynamic Ì (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=a/X3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 386: checkcast a/HC
      // 389: lload 18
      // 38b: bipush 2
      // 38c: anewarray 257
      // 38f: dup_x2
      // 390: dup_x2
      // 391: pop
      // 392: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 395: bipush 1
      // 396: swap
      // 397: aastore
      // 398: dup_x1
      // 399: swap
      // 39a: bipush 0
      // 39b: swap
      // 39c: aastore
      // 39d: invokevirtual a/PA.U ([Ljava/lang/Object;)V
      // 3a0: iload 43
      // 3a2: ifne 467
      // 3a5: goto 3b3
      // 3a8: ldc2_w 4394493868185408423
      // 3ab: lload 4
      // 3ad: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/X3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b2: athrow
      // 3b3: aload 1
      // 3b4: lload 22
      // 3b6: bipush 1
      // 3b7: anewarray 257
      // 3ba: dup_x2
      // 3bb: dup_x2
      // 3bc: pop
      // 3bd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3c0: bipush 0
      // 3c1: swap
      // 3c2: aastore
      // 3c3: invokevirtual a/PA.W ([Ljava/lang/Object;)V
      // 3c6: iload 43
      // 3c8: ifne 467
      // 3cb: goto 3d9
      // 3ce: ldc2_w 4394493868185408423
      // 3d1: lload 4
      // 3d3: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/X3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d8: athrow
      // 3d9: aload 1
      // 3da: aload 3
      // 3db: bipush 0
      // 3dc: ldc2_w 4394890600653632075
      // 3df: lload 4
      // 3e1: invokedynamic Ì (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=a/X3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e6: lload 8
      // 3e8: dup2_x1
      // 3e9: pop2
      // 3ea: checkcast a/Cw
      // 3ed: bipush 2
      // 3ee: anewarray 257
      // 3f1: dup_x1
      // 3f2: swap
      // 3f3: bipush 1
      // 3f4: swap
      // 3f5: aastore
      // 3f6: dup_x2
      // 3f7: dup_x2
      // 3f8: pop
      // 3f9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3fc: bipush 0
      // 3fd: swap
      // 3fe: aastore
      // 3ff: invokevirtual a/PA.z ([Ljava/lang/Object;)V
      // 402: iload 43
      // 404: ifne 467
      // 407: goto 415
      // 40a: ldc2_w 4394493868185408423
      // 40d: lload 4
      // 40f: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/X3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 414: athrow
      // 415: aload 1
      // 416: aload 3
      // 417: bipush 0
      // 418: ldc2_w 4394890600653632075
      // 41b: lload 4
      // 41d: invokedynamic Ì (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=a/X3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 422: checkcast a/Cw
      // 425: lload 35
      // 427: bipush 2
      // 428: anewarray 257
      // 42b: dup_x2
      // 42c: dup_x2
      // 42d: pop
      // 42e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 431: bipush 1
      // 432: swap
      // 433: aastore
      // 434: dup_x1
      // 435: swap
      // 436: bipush 0
      // 437: swap
      // 438: aastore
      // 439: invokevirtual a/PA.q ([Ljava/lang/Object;)V
      // 43c: iload 43
      // 43e: ifne 467
      // 441: goto 44f
      // 444: ldc2_w 4394493868185408423
      // 447: lload 4
      // 449: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/X3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44e: athrow
      // 44f: aload 0
      // 450: iload 2
      // 451: ldc2_w 4394760216599500058
      // 454: lload 4
      // 456: invokedynamic Ì (Ljava/lang/Object;IJJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/X3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45b: athrow
      // 45c: ldc2_w 4394493868185408423
      // 45f: lload 4
      // 461: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/X3.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 466: athrow
      // 467: return
      // try (101 -> 109): 110 a/Pl
      // try (103 -> 128): 129 a/Pl
      // try (114 -> 147): 148 a/Pl
      // try (133 -> 166): 167 a/Pl
      // try (152 -> 185): 186 a/Pl
      // try (171 -> 204): 205 a/Pl
      // try (190 -> 237): 238 a/Pl
      // try (209 -> 256): 257 a/Pl
      // try (242 -> 275): 276 a/Pl
      // try (261 -> 294): 295 a/Pl
      // try (280 -> 313): 314 a/Pl
      // try (299 -> 345): 346 a/Pl
      // try (318 -> 364): 365 a/Pl
      // try (350 -> 394): 395 a/Pl
      // try (369 -> 413): 414 a/Pl
      // try (399 -> 443): 444 a/Pl
      // try (418 -> 462): 463 a/Pl
      // try (448 -> 494): 495 a/Pl
      // try (467 -> 524): 525 a/Pl
      // try (499 -> 535): 535 a/Pl
   }

   public Object j(PA var1, int var2) {
      long var3 = a ^ 54677645991362L;

      try {
         switch (var2) {
            case 0:
               return var1.Z;
            case 1:
               return var1.A;
            case 2:
               return var1.q;
            default:
               throw d<"Ì">(this, var2, 5653955104038264150L, var3);
         }
      } catch (Pl var5) {
         throw d<"J">(var5, 5653792211954802989L, var3);
      }
   }

   static {
      long var20 = a ^ 135032899817341L;
      long var22 = var20 ^ 4758762611009L;
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[44];
      int var16 = 0;
      String var15 = "`\u008bóÐ@ÜßægÙÈéáË/¢_ÓOxîbëg\u009ayM\u000b\u0082~Û÷\u0019ºht\u008b\u0018½ÿ\u0018d*ìJë\u0089©ýa¼²\u0096VC^Ã&Î¡u/,£Ì ¨¬w\u0019ÍÎ9Óêp\u0095\u0085\u0016tkÐ\u000b\u0098o\u008e\u0095¥j\"\u001c\t\u0000;ZiË¨(ð\u0010EñÆEÅé+\u0096\u0015µ*ËÔ6W\u0015¥Ö#Û@ü\u0001\u0087\u009d=ë=§jÖ,\u0082Ù\u0000Oè\u009a ãò\u0010\u0082\u008b\u0099ëò\u0006\u0082¸-©¼\u0015nø~U÷j \u0014R\u0012ës©\u0097ÈRÒ ì~N'®F\u009c®ºÄ6¸yè\u0085Y\u009bo/71+æ?ãû¿C\u009d\u0093\u0004Ø \u008b8Äç.Ok÷¼´\u00936\u0090e\u000fË\u007fÔ§êÊ¼\u001f]\"ªh\u0090«\u008e/V\u0018\u0082GffCó\u0081ÿ\u001ej\u008f\u008d\u0016á33ò^Ùa/8r\u009a\u0018\u0011\fÈ\u0002[÷\u008bÚu\u009aÁ\u0010<\u0015\bC¤vT+ú99\r\u0010\u0090'²N#2åì\bk\rmÚÙ\u0013í SW- à\"+Ç9í\u001ew kY<j¼j^m9\u009b\u0093Å2\u0095Ät\u008e·0\u0018ÃhZi½ÃîÜè\u0013y\u0019ÇEE¿6Ø\u0087[\u0091\r\u0087V øËf\u009c¼K>\u0097\ró!©Q\u0086\u0085wÚ\u008f7^Ì\u0080\u0086O\u0005\u0018¼oE\u001a'¹\u0010ª¬\u0080\u0002kÓ1f\\rÂ8\u0002\u000f²O\u0010\b7H-\u009d~5µ\u0087ÖmR>\u0081ÑH( Ãf\u009cÀÝqÐ=ÓÚÔÆse9ð\u001fH9qæ\u008c+9Ý\u0003íù\u009c\tC\u0019\u0081\u0085]\u009eãpõ\u0010p}\u00031ÌÑ\u0091b2PÊÊoÉ7B\u0018\u0088Á\u0090ô\u001a%K\u008b¯c\n\u0001\u0012Ôu\u0003XH0Zc\u0080N\u0082 X<\u0099,¾\u0018xÝ\u008cJ\u0085äÐ}£\n2h\u009bLØ-ÿ[º\u0019\u001d ÚZ\u009f!\u0018º¾Û\u0099ì\u001dÐ{nE\u00854\u0018\u0085j÷Ü[q×=Ê\u008cw\u0010,3\u0095\u008f{µ»ü16\u0098©u¡â+ \u0094¹UËÝL\f×ë\u009f#\u0002±`\u0019Ì\u0092Ö´\u008bü'\u000e\"\u001cW¯\u009e\bH7\u009d\u0010\tåF}Ñ°E\u001b\n8.hk/Â÷ \u008f\u0094cLÎ^tìþ\u0088\u001dq-¿\u009chà\u001a\u008cNë6Ö«îù|\u001a\"ð«\u0083\u0010~Æu\u001bú\u0011úµ2\u000e\u001eh¾[ÿð\u0010 1¦yGÃ\u0094i;çpØ_[SÜ\u0010\u008c?|Iéë§Ñ\u0016)%I8\u00055\u0017 Ðý\u008bí|g\u0017\u0089\u009b³1ÉW¤;X!ÑÔ\u0012¹>|ä6Ï\u009fÌayÄ\u0018\u0018yç¬~*u¿¼¹\u0084ÞçËon\u0002þ¨Ãf`¿Yd B½\u0014Ù\u007fx\u001eM5¯&þ*¹(âJAjÄÐ'+Ù@uÑ\u0098¹\u0000\u0014Ô ©\u0010\u0086Li~1£\nýÓ.´Bu&\u0001H\u0095u¶{Å\u0082Y©ë>ÚÅÑÃ ù\u001fa÷o¾\u001f/\u009b\u0003¿I¨5j4\u0002\u0005\u0095@=å\u0089ò\u009e\u0019WmÖ×Õï\u0018\u000e\u0018/ÅspÓ\u001aqNVv^f]\u0010ad®ô$ª\u001bË\u0010îó_Cæ#:cÅ\u0015-Q.)Îl \u0085Wlð>ÍJMÉ\u001b®\r\u0082¿îØ¤\u0003µ\u0083\r\u00829\u0004\u0017\u0010÷\u0013 ï\u0011a(\u0003\u0003ø<~ø{xv¨~\u00167m\u001f;H¨NLJéBWT\u009e\u009f¢\büdTð\u0003-h\u007fÔ\u0011x \u0013ry\u0007bÝqc\u0015Éw÷$\u0087ú¬\u009e\u0099Ö]»«å9}\u001b\u009f\u0087\u0000wC\u001d\u0010ó\u0086ó \u009b\u0090_^à\u000fÑ  i\u001eT\u0010\u0082 @ó.YÉ[\u00186P\u001d\u0097ª)Þ\u0018ÞÞG\u0091\u0097DFÐæb\u009c5FTU+0Úß\u0096\u0090Æë] ã6JMC6¢(\u0014Èc\u008f}\nAl\u009cH[|Wà>\u0084µo\u009cBÌ\u0015ÃÉ\u0018e\u000b\u0000\"sð\u000b\u0097Þ/\u009eÅ«i\u0085{3-6ê\u001e\u0087\u0086â";
      int var17 = "`\u008bóÐ@ÜßægÙÈéáË/¢_ÓOxîbëg\u009ayM\u000b\u0082~Û÷\u0019ºht\u008b\u0018½ÿ\u0018d*ìJë\u0089©ýa¼²\u0096VC^Ã&Î¡u/,£Ì ¨¬w\u0019ÍÎ9Óêp\u0095\u0085\u0016tkÐ\u000b\u0098o\u008e\u0095¥j\"\u001c\t\u0000;ZiË¨(ð\u0010EñÆEÅé+\u0096\u0015µ*ËÔ6W\u0015¥Ö#Û@ü\u0001\u0087\u009d=ë=§jÖ,\u0082Ù\u0000Oè\u009a ãò\u0010\u0082\u008b\u0099ëò\u0006\u0082¸-©¼\u0015nø~U÷j \u0014R\u0012ës©\u0097ÈRÒ ì~N'®F\u009c®ºÄ6¸yè\u0085Y\u009bo/71+æ?ãû¿C\u009d\u0093\u0004Ø \u008b8Äç.Ok÷¼´\u00936\u0090e\u000fË\u007fÔ§êÊ¼\u001f]\"ªh\u0090«\u008e/V\u0018\u0082GffCó\u0081ÿ\u001ej\u008f\u008d\u0016á33ò^Ùa/8r\u009a\u0018\u0011\fÈ\u0002[÷\u008bÚu\u009aÁ\u0010<\u0015\bC¤vT+ú99\r\u0010\u0090'²N#2åì\bk\rmÚÙ\u0013í SW- à\"+Ç9í\u001ew kY<j¼j^m9\u009b\u0093Å2\u0095Ät\u008e·0\u0018ÃhZi½ÃîÜè\u0013y\u0019ÇEE¿6Ø\u0087[\u0091\r\u0087V øËf\u009c¼K>\u0097\ró!©Q\u0086\u0085wÚ\u008f7^Ì\u0080\u0086O\u0005\u0018¼oE\u001a'¹\u0010ª¬\u0080\u0002kÓ1f\\rÂ8\u0002\u000f²O\u0010\b7H-\u009d~5µ\u0087ÖmR>\u0081ÑH( Ãf\u009cÀÝqÐ=ÓÚÔÆse9ð\u001fH9qæ\u008c+9Ý\u0003íù\u009c\tC\u0019\u0081\u0085]\u009eãpõ\u0010p}\u00031ÌÑ\u0091b2PÊÊoÉ7B\u0018\u0088Á\u0090ô\u001a%K\u008b¯c\n\u0001\u0012Ôu\u0003XH0Zc\u0080N\u0082 X<\u0099,¾\u0018xÝ\u008cJ\u0085äÐ}£\n2h\u009bLØ-ÿ[º\u0019\u001d ÚZ\u009f!\u0018º¾Û\u0099ì\u001dÐ{nE\u00854\u0018\u0085j÷Ü[q×=Ê\u008cw\u0010,3\u0095\u008f{µ»ü16\u0098©u¡â+ \u0094¹UËÝL\f×ë\u009f#\u0002±`\u0019Ì\u0092Ö´\u008bü'\u000e\"\u001cW¯\u009e\bH7\u009d\u0010\tåF}Ñ°E\u001b\n8.hk/Â÷ \u008f\u0094cLÎ^tìþ\u0088\u001dq-¿\u009chà\u001a\u008cNë6Ö«îù|\u001a\"ð«\u0083\u0010~Æu\u001bú\u0011úµ2\u000e\u001eh¾[ÿð\u0010 1¦yGÃ\u0094i;çpØ_[SÜ\u0010\u008c?|Iéë§Ñ\u0016)%I8\u00055\u0017 Ðý\u008bí|g\u0017\u0089\u009b³1ÉW¤;X!ÑÔ\u0012¹>|ä6Ï\u009fÌayÄ\u0018\u0018yç¬~*u¿¼¹\u0084ÞçËon\u0002þ¨Ãf`¿Yd B½\u0014Ù\u007fx\u001eM5¯&þ*¹(âJAjÄÐ'+Ù@uÑ\u0098¹\u0000\u0014Ô ©\u0010\u0086Li~1£\nýÓ.´Bu&\u0001H\u0095u¶{Å\u0082Y©ë>ÚÅÑÃ ù\u001fa÷o¾\u001f/\u009b\u0003¿I¨5j4\u0002\u0005\u0095@=å\u0089ò\u009e\u0019WmÖ×Õï\u0018\u000e\u0018/ÅspÓ\u001aqNVv^f]\u0010ad®ô$ª\u001bË\u0010îó_Cæ#:cÅ\u0015-Q.)Îl \u0085Wlð>ÍJMÉ\u001b®\r\u0082¿îØ¤\u0003µ\u0083\r\u00829\u0004\u0017\u0010÷\u0013 ï\u0011a(\u0003\u0003ø<~ø{xv¨~\u00167m\u001f;H¨NLJéBWT\u009e\u009f¢\büdTð\u0003-h\u007fÔ\u0011x \u0013ry\u0007bÝqc\u0015Éw÷$\u0087ú¬\u009e\u0099Ö]»«å9}\u001b\u009f\u0087\u0000wC\u001d\u0010ó\u0086ó \u009b\u0090_^à\u000fÑ  i\u001eT\u0010\u0082 @ó.YÉ[\u00186P\u001d\u0097ª)Þ\u0018ÞÞG\u0091\u0097DFÐæb\u009c5FTU+0Úß\u0096\u0090Æë] ã6JMC6¢(\u0014Èc\u008f}\nAl\u009cH[|Wà>\u0084µo\u009cBÌ\u0015ÃÉ\u0018e\u000b\u0000\"sð\u000b\u0097Þ/\u009eÅ«i\u0085{3-6ê\u001e\u0087\u0086â"
         .length();
      char var14 = '(';
      int var26 = -1;

      label54:
      while (true) {
         String var27 = var15.substring(++var26, var26 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var27.getBytes("ISO-8859-1"));
            String var38 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var38;
                  if ((var26 += var14) >= var17) {
                     b = var18;
                     c = new ConcurrentHashMap();
                     h = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[14];
                     int var3 = 0;
                     String var4 = "\bÞ\u008doÍ\u009a\u009dL\u0016ÝøWFtÇ§\u0090³wqCø.\u000bm\u008f\n0\u009c\u0084lú²ä\u0018\u008e\u0014ã/jÚé³ð\u0089ä\u009b\u001eYûEÎ>fT\u0088aJsì²y\u0084\b»õ1k\u008ar*\b\u0004\u0002YÉ\\¡±\u0005.åF¤~\u0081\u0003\u0086Jlu\u0002\u0013\u0095ü\"";
                     int var5 = "\bÞ\u008doÍ\u009a\u009dL\u0016ÝøWFtÇ§\u0090³wqCø.\u000bm\u008f\n0\u009c\u0084lú²ä\u0018\u008e\u0014ã/jÚé³ð\u0089ä\u009b\u001eYûEÎ>fT\u0088aJsì²y\u0084\b»õ1k\u008ar*\b\u0004\u0002YÉ\\¡±\u0005.åF¤~\u0081\u0003\u0086Jlu\u0002\u0013\u0095ü\""
                        .length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var30 = var6;
                        var10001 = var3++;
                        long var42 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var45 = -1;

                        while (true) {
                           long var8 = var42;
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
                           long var47 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var45) {
                              case 0:
                                 var30[var10001] = var47;
                                 if (var2 >= var5) {
                                    f = var6;
                                    g = new ConcurrentHashMap();
                                    Y = new X3(var22);
                                    return;
                                 }
                                 break;
                              default:
                                 var30[var10001] = var47;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "8\u00870b¡(M[j\ffÏ}Dza";
                                 var5 = "8\u00870b¡(M[j\ffÏ}Dza".length();
                                 var2 = 0;
                           }

                           byte var36 = var2;
                           var2 += 8;
                           var7 = var4.substring(var36, var2).getBytes("ISO-8859-1");
                           var30 = var6;
                           var10001 = var3++;
                           var42 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var45 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var26);
                  break;
               default:
                  var18[var16++] = var38;
                  if ((var26 += var14) < var17) {
                     var14 = var15.charAt(var26);
                     continue label54;
                  }

                  var15 = "áÃë²\u0097÷\u0081ÂàPi90ÁpÁ ÇÄð\u0012,)\u0089³¾\u0007uq´\u0088=\u0006LUÐxZº\u00044\u0085\u0007ý\u0083î£\u0099[";
                  var17 = "áÃë²\u0097÷\u0081ÂàPi90ÁpÁ ÇÄð\u0012,)\u0089³¾\u0007uq´\u0088=\u0006LUÐxZº\u00044\u0085\u0007ý\u0083î£\u0099[".length();
                  var14 = 16;
                  var26 = -1;
            }

            var27 = var15.substring(++var26, var26 + var14);
            var10001 = 0;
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 19327;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])e.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/X3", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = b[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = c.putIfAbsent(var10, var13);
      if (var10000 == null) {
         var10000 = var13;
      }

      return (String)var10000;
   }

   private static String a(int var0, long var1, String var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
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
         throw new RuntimeException("a/X3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 625;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = g.get(var14);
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
      long var5 = f[var3];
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
      Object[] var9 = (Object[])h.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            h.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/X3", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = g.putIfAbsent(var14, var17);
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

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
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
         throw new RuntimeException("a/X3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      }

      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 10;
         case 1 -> 25;
         case 2 -> 60;
         case 3 -> 37;
         case 4 -> 7;
         case 5 -> 50;
         case 6 -> 36;
         case 7 -> 58;
         case 8 -> 19;
         case 9 -> 17;
         case 10 -> 54;
         case 11 -> 4;
         case 12 -> 8;
         case 13 -> 45;
         case 14 -> 57;
         case 15 -> 62;
         case 16 -> 11;
         case 17 -> 9;
         case 18 -> 44;
         case 19 -> 5;
         case 20 -> 31;
         case 21 -> 29;
         case 22 -> 49;
         case 23 -> 12;
         case 24 -> 21;
         case 25 -> 53;
         case 26 -> 42;
         case 27 -> 28;
         case 28 -> 47;
         case 29 -> 38;
         case 30 -> 23;
         case 31 -> 13;
         case 32 -> 48;
         case 33 -> 22;
         case 34 -> 26;
         case 35 -> 34;
         case 36 -> 56;
         case 37 -> 14;
         case 38 -> 61;
         case 39 -> 32;
         case 40 -> 0;
         case 41 -> 63;
         case 42 -> 15;
         case 43 -> 40;
         case 44 -> 18;
         case 45 -> 3;
         case 46 -> 39;
         case 47 -> 20;
         case 48 -> 35;
         case 49 -> 24;
         case 50 -> 41;
         case 51 -> 33;
         case 52 -> 1;
         case 53 -> 59;
         case 54 -> 55;
         case 55 -> 30;
         case 56 -> 2;
         case 57 -> 43;
         case 58 -> 16;
         case 59 -> 51;
         case 60 -> 52;
         case 61 -> 46;
         case 62 -> 6;
         default -> 27;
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

      k[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      i[0] = "fV\u0018-";
      i[1] = "~iTQ";
      i[2] = ")\n%\"";
      i[3] = "1\u001a3j";
      i[4] = "\u001ag@W";
      i[5] = "\u0007'Nb";
      i[6] = "y\u000f;y";
      i[7] = int.class;
      k[7] = "java/lang/Integer";
      i[8] = "G\u0018a\u0019R}L\u0017pV3sG\u001ct\f";
      i[9] = "#\ni\fs\u0012(\u0005xC\u0014\u0010-\u000eg\"(\n\u0006\r]\u0002(\u0010-\u0018Z\u0015>\u001b9\u001fv\u00023";
      i[10] = "b\n\u0003s";
      i[11] = "MU>9";
      i[12] = "W696";
      i[13] = void.class;
      k[13] = "java/lang/Void";
      i[14] = "b\u0006cv";
      i[15] = "\\`O4&pIv\u0014\n\u001c\u000b\\`O4&pIv\u0014";
      i[16] = ".kPy\u0006F2c\u0011\u0014\u00144.kPy\u0006F2c\u0011";
      i[17] = "4O;BCu}U>C-/\u000f\u0015eAM0~E`WRI2B\u007fTWv5I9D-yfLzJH9cPy%";
      i[18] = "4&H#@ef)\\y-`\ro@a\u0017sv=OuM";
      i[19] = ">~/l.Owd*m@\u0019\u0005%|w1\t:\"w1!s;\u007f-4-\u0019\u007f\u007fl0@";
      i[20] = "ou\u001bx\u001c`5-M!$YU.\u0016}M94tN+\u0014";
      i[21] = "JT\u0004Ug~\u0003N\u0001T\t q\u000eZVi;\u0000^_@vBLY@Cs}KR\u0006S\t\u007f\u0012\rC\r0!\u0012HR2";
      i[22] = "m\u0007\n\u000fg?;\u0014\n\u001c\u0004\t\\J^\u000eu7cMUHeM";
      i[23] = "RR:)4\u0011\u001bH?(Zci\bd*:T\u0018Xa<%-T_~? \u0012ST8/Z\u001d\u0012\u0004cq\"T\u0015IzNkFWNaub_\u0010\f\u0002";
      i[24] = "+EiDQ\n7M()Qx+EiDQ\n7M(";
      i[25] = "-\u001eO\u0018Rvd\u0004J\u0019<\u0004\u0016E\u001c\u0003M0)B\u0017E]J(\u001fM@Q l\u001f\fD<";
      i[26] = "S-*R\u000e-O%k?&_S-*R\u000e-O%k";
      i[27] = "~H\u001f\bCw7OR\u0011|RN\u000eD\u0015\ruq\tOS\u001d\u000fsP\u0010\u0016C6-PU\u0007|";
      i[28] = ";\u001f\u0011q<^bF\u000f.Wn\u0000\u001b\\:nK~B\u0005$1";
      i[29] = "\u0003y^=/sJc[<A&8 [40%Yg\u0003+$O\u0007\"\b++.@z\u0017?A";
      i[30] = "I\u0012p.7\u0002U\u001a1C\u0016pI\u0012p.7\u0002U\u001a1";
      i[31] = "\u0012~\b\u0003c2[d\r\u0002\rV)%[\u0018|t\u0016\"P^l\u000e\u0017\u007f\n[`dS\u007fK_\r";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4], false, X3.class.getClassLoader());
            i[var4] = var5;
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            i[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  i[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(564840613577499L, 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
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
            i[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(564840613577499L, 0L);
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
                  i[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(564840613577499L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 196 && var8 != 200 && var8 != 199 && var8 != 'T') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 204) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'J') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 196) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 200) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 199) {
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
         throw new RuntimeException("a/X3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
