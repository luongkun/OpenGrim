package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;
import org.jspecify.annotations.Nullable;

public class qe extends OB {
   private static final float gk = 4.0F;
   private static final IO g4;
   private final Hp gS;
   public final MW<@Nullable CJl> ge;
   private final lZ g7;
   private @Nullable Po gX;
   private @Nullable Is gM;
   private static final long ab = odd.YU(MethodHandles.lookup().lookupClass());
   private static final Object[] bb = new Object[40];
   private static final String[] db = new String[40];

   public qe() {
      long var1 = ab ^ 3456536712805L;
      super();
      this.gS = new Hp();
      this.ge = new MW<>(this, null, b<"K">(5442603072831220093L, var1));
      this.g7 = new lZ(this);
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
      // 00: getstatic a/qe.ab J
      // 03: ldc2_w 51267013278737
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -6777134474145902531
      // 0b: lload 2
      // 0c: invokedynamic ¤ (JJ)[I bsm=a/qe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/qe.g7 La/lZ;
      // 15: aload 0
      // 16: getfield a/qe.ge La/MW;
      // 19: ldc2_w -6774245348925921035
      // 1c: lload 2
      // 1d: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/qe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: checkcast a/CJl
      // 25: aload 0
      // 26: getfield a/qe.gX La/Po;
      // 29: ldc2_w -6774405389286863735
      // 2c: lload 2
      // 2d: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/qe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: astore 5
      // 34: astore 4
      // 36: aload 5
      // 38: aload 4
      // 3a: ifnull 4f
      // 3d: ifnull 52
      // 40: goto 4d
      // 43: ldc2_w -6776860253529843787
      // 46: lload 2
      // 47: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/qe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: aload 5
      // 4f: goto 56
      // 52: aload 0
      // 53: getfield a/qe.gM La/Is;
      // 56: astore 6
      // 58: aload 0
      // 59: ldc2_w -6776893866956484322
      // 5c: lload 2
      // 5d: invokedynamic í (Ljava/lang/Object;JJ)F bsm=a/qe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: fstore 7
      // 64: aload 0
      // 65: ldc2_w -6777070664834923915
      // 68: lload 2
      // 69: invokedynamic í (Ljava/lang/Object;JJ)F bsm=a/qe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: fstore 8
      // 70: aload 6
      // 72: ifnull af
      // 75: fload 7
      // 77: fconst_0
      // 78: aload 4
      // 7a: ifnull ab
      // 7d: goto 8a
      // 80: ldc2_w -6776860253529843787
      // 83: lload 2
      // 84: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/qe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: athrow
      // 8a: fcmpg
      // 8b: ifle af
      // 8e: goto 9b
      // 91: ldc2_w -6776860253529843787
      // 94: lload 2
      // 95: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/qe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: athrow
      // 9b: fload 8
      // 9d: fconst_0
      // 9e: goto ab
      // a1: ldc2_w -6776860253529843787
      // a4: lload 2
      // a5: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/qe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: athrow
      // ab: fcmpg
      // ac: ifgt ba
      // af: return
      // b0: ldc2_w -6776860253529843787
      // b3: lload 2
      // b4: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/qe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9: athrow
      // ba: aload 1
      // bb: fconst_1
      // bc: ldc2_w -6774351102315161192
      // bf: lload 2
      // c0: invokedynamic í (Ljava/lang/Object;FJJ)V bsm=a/qe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c5: aload 1
      // c6: fconst_0
      // c7: fconst_0
      // c8: fload 7
      // ca: fload 8
      // cc: aload 0
      // cd: getfield a/qe.gS La/Hp;
      // d0: fload 7
      // d2: fload 8
      // d4: invokestatic java/lang/Math.min (FF)F
      // d7: fconst_2
      // d8: fdiv
      // d9: f2d
      // da: ldc2_w -6774182765719947186
      // dd: lload 2
      // de: invokedynamic í (Ljava/lang/Object;DJJ)La/G4; bsm=a/qe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e3: aload 6
      // e5: ldc2_w -6777267624714106007
      // e8: lload 2
      // e9: invokedynamic í (Ljava/lang/Object;FFFFLjava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ee: return
      // try (22 -> 26): 27 a/Pl
      // try (46 -> 52): 53 a/Pl
      // try (48 -> 59): 60 a/Pl
      // try (57 -> 66): 67 a/Pl
      // try (71 -> 74): 74 a/Pl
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
      // 00: getstatic a/qe.ab J
      // 03: ldc2_w 70695833430566
      // 06: lxor
      // 07: lstore 5
      // 09: ldc2_w 4018801821772301834
      // 0c: lload 5
      // 0e: invokedynamic ¤ (JJ)[I bsm=a/qe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 7
      // 15: aload 0
      // 16: aload 7
      // 18: ifnull 58
      // 1b: aload 4
      // 1d: putfield a/qe.gX La/Po;
      // 20: lload 2
      // 21: ldc2_w 4018884008196966825
      // 24: lload 5
      // 26: invokedynamic K (JJ)La/Ko; bsm=a/qe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: ldc2_w 4020298082545197377
      // 2e: lload 5
      // 30: invokedynamic í (Ljava/lang/Object;JJ)J bsm=a/qe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: land
      // 36: lconst_0
      // 37: lcmp
      // 38: ifeq 90
      // 3b: goto 49
      // 3e: ldc2_w 4018529652757184898
      // 41: lload 5
      // 43: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/qe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: aload 0
      // 4a: goto 58
      // 4d: ldc2_w 4018529652757184898
      // 50: lload 5
      // 52: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/qe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: aload 0
      // 59: ldc2_w 4018884008196966825
      // 5c: lload 5
      // 5e: invokedynamic K (JJ)La/Ko; bsm=a/qe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: aload 1
      // 64: ldc2_w 4018884008196966825
      // 67: lload 5
      // 69: invokedynamic K (JJ)La/Ko; bsm=a/qe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: ldc2_w 4018752119786959576
      // 71: lload 5
      // 73: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;JJ)La/IO; bsm=a/qe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: getstatic a/qe.g4 La/IO;
      // 7b: invokestatic java/util/Objects.requireNonNullElse (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 7e: checkcast a/IO
      // 81: aload 4
      // 83: ldc2_w 4020187626903703484
      // 86: lload 5
      // 88: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/qe.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: putfield a/qe.gM La/Is;
      // 90: return
      // try (8 -> 24): 25 a/Pl
      // try (11 -> 30): 31 a/Pl
   }

   @Override
   protected void I(float var1, float var2, float var3, float var4) {
      long var5 = ab ^ 11381490278384L;
      b<"í">(this, Math.clamp(4.0F, var1, var2), Math.clamp(4.0F, var3, var4), -9070830328094042249L, var5);
   }

   @Override
   protected int W() {
      return 0;
   }

   @Override
   public long G() {
      long var1 = ab ^ 86864991663695L;
      return b<"í">(b<"K">(7758856610346522048L, var1), 7756316223741836584L, var1);
   }

   @Override
   public void i(cJ var1) {
      long var2 = ab ^ 32731353803149L;
      b<"í">(this.g7, var1, -5445805218462752203L, var2);
   }

   static {
      long var0 = ab ^ 18970906251462L;
      c();
      g4 = new IO(b<"K">(946976377669115222L, var0), 1.0F);
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (db[var4] != null) {
         return var4;
      }

      Object var5 = bb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 1;
         case 1 -> 40;
         case 2 -> 20;
         case 3 -> 34;
         case 4 -> 44;
         case 5 -> 18;
         case 6 -> 3;
         case 7 -> 39;
         case 8 -> 29;
         case 9 -> 24;
         case 10 -> 25;
         case 11 -> 53;
         case 12 -> 56;
         case 13 -> 21;
         case 14 -> 46;
         case 15 -> 10;
         case 16 -> 48;
         case 17 -> 60;
         case 18 -> 45;
         case 19 -> 22;
         case 20 -> 6;
         case 21 -> 9;
         case 22 -> 50;
         case 23 -> 37;
         case 24 -> 58;
         case 25 -> 41;
         case 26 -> 30;
         case 27 -> 17;
         case 28 -> 8;
         case 29 -> 35;
         case 30 -> 61;
         case 31 -> 59;
         case 32 -> 36;
         case 33 -> 31;
         case 34 -> 63;
         case 35 -> 51;
         case 36 -> 47;
         case 37 -> 0;
         case 38 -> 54;
         case 39 -> 19;
         case 40 -> 62;
         case 41 -> 11;
         case 42 -> 2;
         case 43 -> 12;
         case 44 -> 14;
         case 45 -> 55;
         case 46 -> 57;
         case 47 -> 26;
         case 48 -> 42;
         case 49 -> 5;
         case 50 -> 28;
         case 51 -> 23;
         case 52 -> 43;
         case 53 -> 7;
         case 54 -> 15;
         case 55 -> 27;
         case 56 -> 38;
         case 57 -> 52;
         case 58 -> 32;
         case 59 -> 49;
         case 60 -> 33;
         case 61 -> 4;
         case 62 -> 16;
         default -> 13;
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

      db[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      bb[0] = "1\u0018AP";
      bb[1] = "e@--";
      bb[2] = "ql?\\";
      bb[3] = "\n wB";
      bb[4] = "RM6<";
      bb[5] = "L\u0000\u00194";
      bb[6] = "\u0014^";
      bb[7] = "F\u0019}\b";
      bb[8] = "K?G@";
      bb[9] = long.class;
      db[9] = "java/lang/Long";
      bb[10] = "do@A";
      bb[11] = float.class;
      db[11] = "java/lang/Float";
      bb[12] = "$ \u001b\u001e";
      bb[13] = "\u0019\u001cg`";
      bb[14] = void.class;
      db[14] = "java/lang/Void";
      bb[15] = "Iw\\ ";
      bb[16] = double.class;
      db[16] = "java/lang/Double";
      bb[17] = "KMO\u0004";
      bb[18] = "ljg`C\u001cgev/\"\u0012lnru";
      bb[19] = "\"\u0001>\b";
      bb[20] = "NIMz\u0012";
      bb[21] = "HfH\u0017";
      bb[22] = "u\u0017au";
      bb[23] = "\rA\u0010Fb1\u0000T\u0014^\u0019$aEPN\"3P\u0012\u000eU&IPU\u0007Ytp\u0006R\u0012_\u0019";
      bb[24] = "nk\u0006TjFmn\u0018E\u0015\u0019\u0000b\u0004_{\u0006?a\u0001Aj";
      bb[25] = "0,/\u0002GI~.#cLp3?4[K\u001e}x|\f7";
      bb[26] = "^\u0005\\*&\u0003\u0010\u0007PK?:[\u0002\f/n\\\u0010\u0015Y.V\u0003\u000eUSs0H\u0019\u0000RK";
      bb[27] = "^>`&Nq\u0010<lGfH]-{\u007fB&\u0013j3(>";
      bb[28] = "&\t\u0007\u00193bs\t_GC@\u0016UA\b{fx\u001b\u0006@,\u001a)\u0012I@?tgU\u0001\u0017C%n\u001a\u0001\u0004-k)RVx|bfRE\u00162%.\u00059I d}\u0011_\u001d\"f|j\u0004\u0006,q)R\\\u00058d\u0016[G\u0017=w/\r@\u0002;\u001a";
      bb[29] = "5'[yY\u0012<>\u0012(i\u0010\fo\u0002r\u0014\u0012nn\u001dr\u0000y6+\u0018%R\u0010jo\u0006|i";
      bb[30] = "&;9\bK}y;6E\"a\u001a>x\u0017N:tf4\u0006H\u0007";
      bb[31] = "@r)^(PAm)JCU\u001f\u0012#CsO\u0011p\"\\s[";
      bb[32] = ")UsxdK)]|l\u0016B@N<r(D9^mki.qG|imH%E~h\u0016";
      bb[33] = "aaH\u001f83s4S]]\"\n;F\u0013auf\"\u0002B?K";
      bb[34] = "\u007f\r\u001c\u0000Ez1\u000f\u0010aICy\u0006G\u001c^!x\u0019G\b5y=\u001c\u0010Z\\%y\u0002Ia\b-.\t\u001a\u000bS)\"^w\\K,(YO\u0004H8=f";
      bb[35] = "~F@pn\t\u007fY@d\u0005\u000fD\u0018\u0010a4\b?]\u000e4kk";
      bb[36] = "\u001e4Fa5\u0018\u0013!ByN\u0004r3_q(\t\b!]{+`O0So#\n\u00144_8N]\f1U?v\u0005\u000f%@\u0000";
      bb[37] = "?a:QN\"btv_(\u001f\u00002j]\u00189}o\u007f\u0011\u0016";
      bb[38] = "FY%C\t\u001b\b[)\"8\"EJ>\u001a\u0005L\u000b\rvMy\u001d\u0002Bv^\u0017SE\n!\"H\\\u0015L#\u001b\u001e[\u0000JN";
      bb[39] = "\u0013\u000bnL\u0019.F\u000b6\u0012i\u0004#W(]Q*M\u0019o\u0015\u0006V\u0012\u0016?S\u0004oD\u0011*Ui";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = bb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(db[var4], false, qe.class.getClassLoader());
            bb[var4] = var5;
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
      Object var5 = bb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = db[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            bb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  bb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(1306809893862523L, 0L);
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
      Object var5 = bb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = db[var4];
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
            bb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(1306809893862523L, 0L);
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
                  bb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(1306809893862523L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 230 && var8 != 'N' && var8 != 'K' && var8 != 206) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)bb[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 237) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 164) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)bb[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 230) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'N') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'K') {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/qe" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
