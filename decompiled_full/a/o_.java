package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import native.Loader;

public class o_ {
   private static iq[] l;
   private final dw U;
   private final wH L;
   private final jn E;
   private final NX s;
   private final mL P;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public o_(dw var1, wH var2, jn var3, NX var4) {
      long var5 = a ^ 40966216794430L;
      super();
      this.U = Objects.requireNonNull(var1, null);
      this.L = Objects.requireNonNull(var2, null);
      this.E = Objects.requireNonNull(var3, null);
      this.s = Objects.requireNonNull(var4, null);
      this.P = new mL(var1, var2, a<"a">(var3, 3149090448947095546L, var5), true);
   }

   public jn R() {
      return this.E;
   }

   public void v(int var1, int var2, int var3) {
      long var4 = a ^ 110936295195445L;
      a<"a">(this.P, var1, var2, var3, 3003551627425311984L, var4);
   }

   public native void A();

   public native boolean K(int var1, int var2, int var3);

   public native boolean c(int var1, int var2, int var3, int var4, int var5, int var6);

   public int W() {
      long var1 = a ^ 47222511368127L;
      return a<"a">(this.U, 2102505655507975464L, var1);
   }

   public native int c();

   public i9 B(int var1, int var2, int var3) {
      long var4 = a ^ 110693869788170L;
      return a<"a">(this.U, var1, var2, var3, 8539997445349592653L, var4);
   }

   public boolean o(int var1, int var2) {
      long var3 = a ^ 16006633126322L;
      return a<"a">(this.U, var1, var2, -7837163274671439680L, var3);
   }

   public boolean M(int var1, int var2, int var3) {
      long var4 = a ^ 24395495813386L;
      return a<"a">(this.P, var1, var2, var3, 6594687551069589360L, var4);
   }

   public boolean W(int var1, int var2, int var3) {
      long var4 = a ^ 56779619390030L;
      return a<"a">(this.P, var1, var2, var3, -5126170730542662189L, var4);
   }

   public boolean k(int var1, int var2, int var3) {
      long var4 = a ^ 2661556047419L;
      return a<"a">(this.P, var1, var2, var3, -6577774322439564677L, var4);
   }

   public boolean i(int var1, int var2, int var3) {
      return this.P.I(var1, var2, var3);
   }

   public boolean O(int var1, int var2, int var3) {
      long var4 = a ^ 63477955191776L;
      return a<"a">(this.P, var1, var2, var3, -8541726516165371637L, var4);
   }

   public double B(int var1, int var2, int var3) {
      long var4 = a ^ 877846274026L;
      return a<"a">(this.P, var1, var2, var3, -757948206845464271L, var4);
   }

   public boolean r(int var1, int var2, int var3) {
      long var4 = a ^ 115127450848219L;
      return a<"a">(this.P, var1, var2, var3, 2399282085516473959L, var4);
   }

   public boolean m(int param1, int param2, int param3, int param4, int param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/o_.a J
      // 03: ldc2_w 93941993407738
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w 7957322930220994389
      // 0c: lload 6
      // 0e: invokedynamic Î (JJ)[I bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 8
      // 15: aload 0
      // 16: iload 1
      // 17: iload 2
      // 18: iload 3
      // 19: aload 8
      // 1b: ifnull 96
      // 1e: ldc2_w 7955950268649321111
      // 21: lload 6
      // 23: invokedynamic a (Ljava/lang/Object;IIIJJ)Z bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: ifeq 6f
      // 2b: goto 39
      // 2e: ldc2_w 7957205945621142084
      // 31: lload 6
      // 33: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: aload 0
      // 3a: iload 4
      // 3c: iload 2
      // 3d: bipush 2
      // 3e: iadd
      // 3f: iload 5
      // 41: ldc2_w 7953600602088185455
      // 44: lload 6
      // 46: invokedynamic a (Ljava/lang/Object;IIIJJ)Z bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: aload 8
      // 4d: ifnull d8
      // 50: goto 5e
      // 53: ldc2_w 7957205945621142084
      // 56: lload 6
      // 58: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: ifeq d7
      // 61: goto 6f
      // 64: ldc2_w 7957205945621142084
      // 67: lload 6
      // 69: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: aload 0
      // 70: iload 4
      // 72: aload 8
      // 74: ifnull b3
      // 77: goto 85
      // 7a: ldc2_w 7957205945621142084
      // 7d: lload 6
      // 7f: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: athrow
      // 85: iload 2
      // 86: iload 5
      // 88: goto 96
      // 8b: ldc2_w 7957205945621142084
      // 8e: lload 6
      // 90: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: athrow
      // 96: ldc2_w 7955950268649321111
      // 99: lload 6
      // 9b: invokedynamic a (Ljava/lang/Object;IIIJJ)Z bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0: ifeq db
      // a3: aload 0
      // a4: iload 1
      // a5: goto b3
      // a8: ldc2_w 7957205945621142084
      // ab: lload 6
      // ad: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2: athrow
      // b3: iload 2
      // b4: bipush 2
      // b5: iadd
      // b6: iload 3
      // b7: ldc2_w 7953600602088185455
      // ba: lload 6
      // bc: invokedynamic a (Ljava/lang/Object;IIIJJ)Z bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c1: aload 8
      // c3: ifnull d8
      // c6: ifne db
      // c9: goto d7
      // cc: ldc2_w 7957205945621142084
      // cf: lload 6
      // d1: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d6: athrow
      // d7: bipush 1
      // d8: goto dc
      // db: bipush 0
      // dc: ireturn
      // try (8 -> 18): 19 a/Pl
      // try (14 -> 34): 35 a/Pl
      // try (23 -> 40): 41 a/Pl
      // try (39 -> 49): 50 a/Pl
      // try (45 -> 56): 57 a/Pl
      // try (61 -> 67): 68 a/Pl
      // try (72 -> 82): 83 a/Pl
   }

   public native boolean y(int var1, int var2, int var3);

   public boolean B(int var1, int var2, int var3) {
      long var4 = a ^ 117884075604384L;
      return a<"a">(this.P, var1, var2, var3, -7840756030802617912L, var4);
   }

   public native int y(int var1, int var2, int var3);

   public boolean e(int var1, int var2, int var3) {
      long var4 = a ^ 22799630774235L;
      long var6 = var4 ^ 72603741117511L;
      Object[] var10007 = new Object[]{null, null, null, var3, a<"Ç">(4995959279879914825L, var4)};
      var10007[2] = var2;
      var10007[1] = var6;
      var10007[0] = var1;
      return this.a(var10007);
   }

   public double e(int var1, int var2, int var3) {
      long var4 = a ^ 4084607693913L;
      return a<"a">(
         this.L,
         a<"a">(this.U, var1, var2 - 1, var3, -2389355908471658978L, var4),
         a<"a">(this.U, var1, var2, var3, -2389355908471658978L, var4),
         -2393528860482527643L,
         var4
      );
   }

   public boolean F(int var1, int var2, int var3) {
      return this.P.K(var1, var2, var3);
   }

   public boolean m(int var1, int var2, int var3) {
      long var4 = a ^ 50253393897232L;
      return a<"a">(this.P, var1, var2, var3, -3635681182083560408L, var4);
   }

   public native boolean L(int var1, int var2, int var3);

   public boolean z(int var1, int var2, int var3) {
      long var4 = a ^ 26682744023236L;
      return a<"a">(this.P, var1, var2, var3, 4778835446016774629L, var4);
   }

   public native boolean g(int var1, int var2, int var3);

   public native boolean t(int var1, int var2, int var3);

   public double i(int var1, int var2, int var3) {
      long var4 = a ^ 57738271273496L;
      return a<"a">(this.P, var1, var2, var3, -2841298460580650707L, var4);
   }

   public boolean Y(int var1, int var2, int var3, iq var4) {
      long var5 = a ^ 98421722476995L;
      return a<"a">(this.P, var1, var2, var3, var4, -7254271353336714302L, var5);
   }

   public boolean w(int var1, int var2, int var3) {
      long var4 = a ^ 27878053962228L;
      return a<"a">(this.P, var1, var2, var3, 827118398402804013L, var4);
   }

   public boolean I(int var1, int var2, int var3) {
      long var4 = a ^ 136660201257547L;
      long var6 = var4 ^ 47273582414295L;
      Object[] var10007 = new Object[]{null, null, null, var3, a<"Ç">(-3400016648097062836L, var4)};
      var10007[2] = var2;
      var10007[1] = var6;
      var10007[0] = var1;
      return this.a(var10007);
   }

   public boolean Y(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/o_.a J
      // 03: ldc2_w 69938667468175
      // 06: lxor
      // 07: lstore 4
      // 09: lload 4
      // 0b: dup2
      // 0c: ldc2_w 115654052562451
      // 0f: lxor
      // 10: lstore 6
      // 12: pop2
      // 13: ldc2_w -2370162374286033376
      // 16: lload 4
      // 18: invokedynamic Î (JJ)[I bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: astore 8
      // 1f: aload 0
      // 20: iload 1
      // 21: lload 6
      // 23: iload 2
      // 24: iload 3
      // 25: ldc2_w -2369970970212333564
      // 28: lload 4
      // 2a: invokedynamic Ç (JJ)La/dT; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: bipush 5
      // 30: anewarray 4
      // 33: dup_x1
      // 34: swap
      // 35: bipush 4
      // 36: swap
      // 37: aastore
      // 38: dup_x1
      // 39: swap
      // 3a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3d: bipush 3
      // 3e: swap
      // 3f: aastore
      // 40: dup_x1
      // 41: swap
      // 42: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 45: bipush 2
      // 46: swap
      // 47: aastore
      // 48: dup_x2
      // 49: dup_x2
      // 4a: pop
      // 4b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4e: bipush 1
      // 4f: swap
      // 50: aastore
      // 51: dup_x1
      // 52: swap
      // 53: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 56: bipush 0
      // 57: swap
      // 58: aastore
      // 59: invokevirtual a/o_.a ([Ljava/lang/Object;)Z
      // 5c: aload 8
      // 5e: ifnull a8
      // 61: ifne a7
      // 64: goto 72
      // 67: ldc2_w -2370927168469046479
      // 6a: lload 4
      // 6c: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: athrow
      // 72: aload 0
      // 73: getfield a/o_.E La/jn;
      // 76: iload 1
      // 77: iload 2
      // 78: iload 3
      // 79: ldc2_w -2377262738105696327
      // 7c: lload 4
      // 7e: invokedynamic a (Ljava/lang/Object;IIIJJ)Z bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: aload 8
      // 85: ifnull a8
      // 88: goto 96
      // 8b: ldc2_w -2370927168469046479
      // 8e: lload 4
      // 90: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: athrow
      // 96: ifeq ab
      // 99: goto a7
      // 9c: ldc2_w -2370927168469046479
      // 9f: lload 4
      // a1: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: athrow
      // a7: bipush 1
      // a8: goto ac
      // ab: bipush 0
      // ac: ireturn
      // try (14 -> 58): 59 a/Pl
      // try (57 -> 73): 74 a/Pl
      // try (63 -> 79): 80 a/Pl
   }

   public boolean p(int var1, int var2, int var3) {
      long var4 = a ^ 71552740609873L;
      long var6 = var4 ^ 5966568850783L;
      long var8 = var4 ^ 84924310149476L;
      int[] var13 = a<"Î">(2721585297751983358L, var4);
      o_ var10000 = this;
      int var10001 = var1;
      int var10002 = var2;
      int var10003 = var3;
      if (var13 != null) {
         int var10 = var3;
         int var11 = var2;
         int var12 = var1;

         try {
            Object[] var10006 = new Object[]{null, null, null, var10};
            var10006[2] = var11;
            var10006[1] = var12;
            var10006[0] = var6;
            if (!var10000.v(var10006)) {
               return false;
            }

            var10000 = this;
            var10001 = var1;
            var10002 = var2;
            var10003 = var3;
         } catch (Pl var15) {
            throw a<"Î">(var15, 2722066182010409455L, var4);
         }
      }

      int var16 = var10003;
      int var17 = var10002;
      int var18 = var10001;

      try {
         Object[] var20 = new Object[]{null, null, null, var16};
         var20[2] = var17;
         var20[1] = var18;
         var20[0] = var8;
         boolean var19 = var10000.V(var20);
         if (var13 == null) {
            return var19;
         }

         if (var19) {
            return true;
         }
      } catch (Pl var14) {
         throw a<"Î">(var14, 2722066182010409455L, var4);
      }

      return false;
   }

   public boolean n(int param1, int param2, int param3, int param4, int param5, int param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/o_.a J
      // 003: ldc2_w 81462397905048
      // 006: lxor
      // 007: lstore 7
      // 009: lload 7
      // 00b: dup2
      // 00c: ldc2_w 120812266176652
      // 00f: lxor
      // 010: lstore 9
      // 012: dup2
      // 013: ldc2_w 15841614783126
      // 016: lxor
      // 017: lstore 11
      // 019: dup2
      // 01a: ldc2_w 77213339958957
      // 01d: lxor
      // 01e: lstore 13
      // 020: dup2
      // 021: ldc2_w 113186229831151
      // 024: lxor
      // 025: lstore 15
      // 027: pop2
      // 028: ldc2_w -4464183862216678601
      // 02b: lload 7
      // 02d: invokedynamic Î (JJ)[I bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: astore 23
      // 034: aload 0
      // 035: lload 11
      // 037: iload 1
      // 038: iload 2
      // 039: iload 3
      // 03a: bipush 4
      // 03b: anewarray 4
      // 03e: dup_x1
      // 03f: swap
      // 040: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 043: bipush 3
      // 044: swap
      // 045: aastore
      // 046: dup_x1
      // 047: swap
      // 048: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 04b: bipush 2
      // 04c: swap
      // 04d: aastore
      // 04e: dup_x1
      // 04f: swap
      // 050: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 053: bipush 1
      // 054: swap
      // 055: aastore
      // 056: dup_x2
      // 057: dup_x2
      // 058: pop
      // 059: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 05c: bipush 0
      // 05d: swap
      // 05e: aastore
      // 05f: invokevirtual a/o_.v ([Ljava/lang/Object;)Z
      // 062: aload 23
      // 064: ifnull 0ef
      // 067: ifne 085
      // 06a: goto 078
      // 06d: ldc2_w -4463151066821659098
      // 070: lload 7
      // 072: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: athrow
      // 078: bipush 0
      // 079: ireturn
      // 07a: ldc2_w -4463151066821659098
      // 07d: lload 7
      // 07f: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: athrow
      // 085: iload 1
      // 086: aload 23
      // 088: ifnull 183
      // 08b: iload 2
      // 08c: iload 3
      // 08d: iload 4
      // 08f: iload 5
      // 091: iload 6
      // 093: istore 17
      // 095: istore 18
      // 097: istore 19
      // 099: istore 20
      // 09b: istore 21
      // 09d: istore 22
      // 09f: lload 9
      // 0a1: iload 22
      // 0a3: iload 21
      // 0a5: iload 20
      // 0a7: iload 19
      // 0a9: iload 18
      // 0ab: iload 17
      // 0ad: bipush 7
      // 0af: anewarray 4
      // 0b2: dup_x1
      // 0b3: swap
      // 0b4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0b7: bipush 6
      // 0b9: swap
      // 0ba: aastore
      // 0bb: dup_x1
      // 0bc: swap
      // 0bd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c0: bipush 5
      // 0c1: swap
      // 0c2: aastore
      // 0c3: dup_x1
      // 0c4: swap
      // 0c5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c8: bipush 4
      // 0c9: swap
      // 0ca: aastore
      // 0cb: dup_x1
      // 0cc: swap
      // 0cd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d0: bipush 3
      // 0d1: swap
      // 0d2: aastore
      // 0d3: dup_x1
      // 0d4: swap
      // 0d5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d8: bipush 2
      // 0d9: swap
      // 0da: aastore
      // 0db: dup_x1
      // 0dc: swap
      // 0dd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e0: bipush 1
      // 0e1: swap
      // 0e2: aastore
      // 0e3: dup_x2
      // 0e4: dup_x2
      // 0e5: pop
      // 0e6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e9: bipush 0
      // 0ea: swap
      // 0eb: aastore
      // 0ec: invokestatic a/o_.e ([Ljava/lang/Object;)Z
      // 0ef: ifeq 147
      // 0f2: aload 0
      // 0f3: iload 4
      // 0f5: iload 5
      // 0f7: iload 6
      // 0f9: lload 15
      // 0fb: bipush 4
      // 0fc: anewarray 4
      // 0ff: dup_x2
      // 100: dup_x2
      // 101: pop
      // 102: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 105: bipush 3
      // 106: swap
      // 107: aastore
      // 108: dup_x1
      // 109: swap
      // 10a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 10d: bipush 2
      // 10e: swap
      // 10f: aastore
      // 110: dup_x1
      // 111: swap
      // 112: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 115: bipush 1
      // 116: swap
      // 117: aastore
      // 118: dup_x1
      // 119: swap
      // 11a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 11d: bipush 0
      // 11e: swap
      // 11f: aastore
      // 120: invokevirtual a/o_.N ([Ljava/lang/Object;)Z
      // 123: aload 23
      // 125: ifnull 19a
      // 128: goto 136
      // 12b: ldc2_w -4463151066821659098
      // 12e: lload 7
      // 130: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: athrow
      // 136: ifne 199
      // 139: goto 147
      // 13c: ldc2_w -4463151066821659098
      // 13f: lload 7
      // 141: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: athrow
      // 147: aload 0
      // 148: lload 13
      // 14a: iload 1
      // 14b: iload 2
      // 14c: iload 3
      // 14d: bipush 4
      // 14e: anewarray 4
      // 151: dup_x1
      // 152: swap
      // 153: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 156: bipush 3
      // 157: swap
      // 158: aastore
      // 159: dup_x1
      // 15a: swap
      // 15b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 15e: bipush 2
      // 15f: swap
      // 160: aastore
      // 161: dup_x1
      // 162: swap
      // 163: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 166: bipush 1
      // 167: swap
      // 168: aastore
      // 169: dup_x2
      // 16a: dup_x2
      // 16b: pop
      // 16c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 16f: bipush 0
      // 170: swap
      // 171: aastore
      // 172: invokevirtual a/o_.V ([Ljava/lang/Object;)Z
      // 175: goto 183
      // 178: ldc2_w -4463151066821659098
      // 17b: lload 7
      // 17d: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: athrow
      // 183: aload 23
      // 185: ifnull 19a
      // 188: ifeq 19d
      // 18b: goto 199
      // 18e: ldc2_w -4463151066821659098
      // 191: lload 7
      // 193: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: athrow
      // 199: bipush 1
      // 19a: goto 19e
      // 19d: bipush 0
      // 19e: ireturn
      // try (26 -> 62): 63 a/Pl
      // try (61 -> 69): 69 a/Pl
      // try (140 -> 176): 177 a/Pl
      // try (141 -> 182): 183 a/Pl
      // try (181 -> 220): 221 a/Pl
      // try (225 -> 228): 229 a/Pl
   }

   private native boolean N(Object[] var1);

   public boolean R(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/o_.a J
      // 003: ldc2_w 133572479820557
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 129006134310200
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 114405762653821
      // 016: lxor
      // 017: lstore 8
      // 019: pop2
      // 01a: ldc2_w -3920037126007740254
      // 01d: lload 4
      // 01f: invokedynamic Î (JJ)[I bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: astore 13
      // 026: aload 0
      // 027: aload 13
      // 029: ifnull 059
      // 02c: getfield a/o_.E La/jn;
      // 02f: ldc2_w -3926905509618538376
      // 032: lload 4
      // 034: invokedynamic a (Ljava/lang/Object;JJ)Z bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: ifeq 100
      // 03c: goto 04a
      // 03f: ldc2_w -3919679043707044429
      // 042: lload 4
      // 044: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: athrow
      // 04a: aload 0
      // 04b: goto 059
      // 04e: ldc2_w -3919679043707044429
      // 051: lload 4
      // 053: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: athrow
      // 059: iload 1
      // 05a: iload 2
      // 05b: iload 3
      // 05c: aload 13
      // 05e: ifnull 0b0
      // 061: lload 8
      // 063: dup2_x2
      // 064: pop2
      // 065: bipush 4
      // 066: anewarray 4
      // 069: dup_x1
      // 06a: swap
      // 06b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 06e: bipush 3
      // 06f: swap
      // 070: aastore
      // 071: dup_x1
      // 072: swap
      // 073: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 076: bipush 2
      // 077: swap
      // 078: aastore
      // 079: dup_x2
      // 07a: dup_x2
      // 07b: pop
      // 07c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 07f: bipush 1
      // 080: swap
      // 081: aastore
      // 082: dup_x1
      // 083: swap
      // 084: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 087: bipush 0
      // 088: swap
      // 089: aastore
      // 08a: invokevirtual a/o_.E ([Ljava/lang/Object;)Z
      // 08d: ifeq 100
      // 090: goto 09e
      // 093: ldc2_w -3919679043707044429
      // 096: lload 4
      // 098: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: athrow
      // 09e: aload 0
      // 09f: iload 1
      // 0a0: iload 2
      // 0a1: iload 3
      // 0a2: goto 0b0
      // 0a5: ldc2_w -3919679043707044429
      // 0a8: lload 4
      // 0aa: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: athrow
      // 0b0: istore 10
      // 0b2: istore 11
      // 0b4: istore 12
      // 0b6: lload 6
      // 0b8: iload 12
      // 0ba: iload 11
      // 0bc: iload 10
      // 0be: bipush 4
      // 0bf: anewarray 4
      // 0c2: dup_x1
      // 0c3: swap
      // 0c4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c7: bipush 3
      // 0c8: swap
      // 0c9: aastore
      // 0ca: dup_x1
      // 0cb: swap
      // 0cc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0cf: bipush 2
      // 0d0: swap
      // 0d1: aastore
      // 0d2: dup_x1
      // 0d3: swap
      // 0d4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d7: bipush 1
      // 0d8: swap
      // 0d9: aastore
      // 0da: dup_x2
      // 0db: dup_x2
      // 0dc: pop
      // 0dd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e0: bipush 0
      // 0e1: swap
      // 0e2: aastore
      // 0e3: invokevirtual a/o_.V ([Ljava/lang/Object;)Z
      // 0e6: aload 13
      // 0e8: ifnull 0fd
      // 0eb: ifeq 100
      // 0ee: goto 0fc
      // 0f1: ldc2_w -3919679043707044429
      // 0f4: lload 4
      // 0f6: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: athrow
      // 0fc: bipush 1
      // 0fd: goto 101
      // 100: bipush 0
      // 101: ireturn
      // try (18 -> 26): 27 a/Pl
      // try (21 -> 32): 33 a/Pl
      // try (37 -> 74): 75 a/Pl
      // try (42 -> 83): 84 a/Pl
      // try (91 -> 126): 127 a/Pl
   }

   private boolean v(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 6
      // 0c: dup
      // 0d: bipush 2
      // 0e: aaload
      // 0f: checkcast java/lang/Integer
      // 12: invokevirtual java/lang/Integer.intValue ()I
      // 15: istore 2
      // 16: dup
      // 17: bipush 0
      // 18: aaload
      // 19: checkcast java/lang/Long
      // 1c: invokevirtual java/lang/Long.longValue ()J
      // 1f: lstore 4
      // 21: dup
      // 22: bipush 3
      // 23: aaload
      // 24: checkcast java/lang/Integer
      // 27: invokevirtual java/lang/Integer.intValue ()I
      // 2a: istore 3
      // 2b: pop
      // 2c: getstatic a/o_.a J
      // 2f: lload 4
      // 31: lxor
      // 32: lstore 4
      // 34: lload 4
      // 36: dup2
      // 37: ldc2_w 126175291203043
      // 3a: lxor
      // 3b: lstore 7
      // 3d: pop2
      // 3e: ldc2_w 5334269446356314940
      // 41: lload 4
      // 43: invokedynamic Î (JJ)[I bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: astore 9
      // 4a: aload 0
      // 4b: aload 9
      // 4d: ifnull 7d
      // 50: getfield a/o_.E La/jn;
      // 53: ldc2_w 5334394348009628346
      // 56: lload 4
      // 58: invokedynamic a (Ljava/lang/Object;JJ)Z bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: ifeq c5
      // 60: goto 6e
      // 63: ldc2_w 5333557600215825965
      // 66: lload 4
      // 68: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: aload 0
      // 6f: goto 7d
      // 72: ldc2_w 5333557600215825965
      // 75: lload 4
      // 77: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: athrow
      // 7d: iload 6
      // 7f: lload 7
      // 81: iload 2
      // 82: iload 3
      // 83: bipush 4
      // 84: anewarray 4
      // 87: dup_x1
      // 88: swap
      // 89: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 8c: bipush 3
      // 8d: swap
      // 8e: aastore
      // 8f: dup_x1
      // 90: swap
      // 91: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 94: bipush 2
      // 95: swap
      // 96: aastore
      // 97: dup_x2
      // 98: dup_x2
      // 99: pop
      // 9a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9d: bipush 1
      // 9e: swap
      // 9f: aastore
      // a0: dup_x1
      // a1: swap
      // a2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // a5: bipush 0
      // a6: swap
      // a7: aastore
      // a8: invokevirtual a/o_.E ([Ljava/lang/Object;)Z
      // ab: aload 9
      // ad: ifnull c2
      // b0: ifeq c5
      // b3: goto c1
      // b6: ldc2_w 5333557600215825965
      // b9: lload 4
      // bb: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c0: athrow
      // c1: bipush 1
      // c2: goto c6
      // c5: bipush 0
      // c6: ireturn
      // try (40 -> 48): 49 a/Pl
      // try (43 -> 54): 55 a/Pl
      // try (59 -> 94): 95 a/Pl
   }

   private boolean E(Object[] param1) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 4
      // 00c: dup
      // 00d: bipush 3
      // 00e: aaload
      // 00f: checkcast java/lang/Integer
      // 012: invokevirtual java/lang/Integer.intValue ()I
      // 015: istore 6
      // 017: dup
      // 018: bipush 2
      // 019: aaload
      // 01a: checkcast java/lang/Integer
      // 01d: invokevirtual java/lang/Integer.intValue ()I
      // 020: istore 3
      // 021: dup
      // 022: bipush 0
      // 023: aaload
      // 024: checkcast java/lang/Integer
      // 027: invokevirtual java/lang/Integer.intValue ()I
      // 02a: istore 2
      // 02b: pop
      // 02c: getstatic a/o_.a J
      // 02f: lload 4
      // 031: lxor
      // 032: lstore 4
      // 034: lload 4
      // 036: dup2
      // 037: ldc2_w 105604423574641
      // 03a: lxor
      // 03b: lstore 7
      // 03d: pop2
      // 03e: ldc2_w -181985920873915326
      // 041: lload 4
      // 043: invokedynamic Î (JJ)[I bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: astore 9
      // 04a: iload 3
      // 04b: aload 9
      // 04d: ifnull 07e
      // 050: aload 0
      // 051: getfield a/o_.U La/dw;
      // 054: ldc2_w -180278622819476102
      // 057: lload 4
      // 059: invokedynamic a (Ljava/lang/Object;JJ)I bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: if_icmplt 178
      // 061: goto 06f
      // 064: ldc2_w -181604783138059949
      // 067: lload 4
      // 069: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: athrow
      // 06f: iload 3
      // 070: goto 07e
      // 073: ldc2_w -181604783138059949
      // 076: lload 4
      // 078: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: athrow
      // 07e: aload 9
      // 080: ifnull 108
      // 083: aload 0
      // 084: getfield a/o_.U La/dw;
      // 087: ldc2_w -182548640346636267
      // 08a: lload 4
      // 08c: invokedynamic a (Ljava/lang/Object;JJ)I bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: if_icmpgt 178
      // 094: goto 0a2
      // 097: ldc2_w -181604783138059949
      // 09a: lload 4
      // 09c: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: athrow
      // 0a2: aload 0
      // 0a3: lload 4
      // 0a5: lconst_0
      // 0a6: lcmp
      // 0a7: ifle 10c
      // 0aa: aload 9
      // 0ac: ifnull 10c
      // 0af: goto 0bd
      // 0b2: ldc2_w -181604783138059949
      // 0b5: lload 4
      // 0b7: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: athrow
      // 0bd: iload 2
      // 0be: lload 7
      // 0c0: iload 3
      // 0c1: iload 6
      // 0c3: ldc2_w -188446472187857245
      // 0c6: lload 4
      // 0c8: invokedynamic Ç (JJ)La/dT; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: bipush 5
      // 0ce: anewarray 4
      // 0d1: dup_x1
      // 0d2: swap
      // 0d3: bipush 4
      // 0d4: swap
      // 0d5: aastore
      // 0d6: dup_x1
      // 0d7: swap
      // 0d8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0db: bipush 3
      // 0dc: swap
      // 0dd: aastore
      // 0de: dup_x1
      // 0df: swap
      // 0e0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e3: bipush 2
      // 0e4: swap
      // 0e5: aastore
      // 0e6: dup_x2
      // 0e7: dup_x2
      // 0e8: pop
      // 0e9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ec: bipush 1
      // 0ed: swap
      // 0ee: aastore
      // 0ef: dup_x1
      // 0f0: swap
      // 0f1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f4: bipush 0
      // 0f5: swap
      // 0f6: aastore
      // 0f7: invokevirtual a/o_.a ([Ljava/lang/Object;)Z
      // 0fa: goto 108
      // 0fd: ldc2_w -181604783138059949
      // 100: lload 4
      // 102: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: athrow
      // 108: ifeq 178
      // 10b: aload 0
      // 10c: getfield a/o_.E La/jn;
      // 10f: lload 4
      // 111: lconst_1
      // 112: lcmp
      // 113: iflt 145
      // 116: aload 9
      // 118: ifnull 145
      // 11b: iload 2
      // 11c: iload 3
      // 11d: iload 6
      // 11f: invokevirtual a/jn.C (III)Z
      // 122: ifeq 178
      // 125: goto 133
      // 128: ldc2_w -181604783138059949
      // 12b: lload 4
      // 12d: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: athrow
      // 133: aload 0
      // 134: getfield a/o_.E La/jn;
      // 137: goto 145
      // 13a: ldc2_w -181604783138059949
      // 13d: lload 4
      // 13f: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: athrow
      // 145: iload 2
      // 146: iload 3
      // 147: iload 6
      // 149: aload 0
      // 14a: getfield a/o_.U La/dw;
      // 14d: iload 2
      // 14e: iload 3
      // 14f: iload 6
      // 151: ldc2_w -188174280918907478
      // 154: lload 4
      // 156: invokedynamic a (Ljava/lang/Object;IIIJJ)La/i9; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: invokevirtual a/jn.q (IIILa/i9;)Z
      // 15e: aload 9
      // 160: ifnull 175
      // 163: ifeq 178
      // 166: goto 174
      // 169: ldc2_w -181604783138059949
      // 16c: lload 4
      // 16e: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: athrow
      // 174: bipush 1
      // 175: goto 179
      // 178: bipush 0
      // 179: ireturn
      // try (40 -> 49): 50 a/Pl
      // try (43 -> 55): 56 a/Pl
      // try (60 -> 68): 69 a/Pl
      // try (62 -> 80): 81 a/Pl
      // try (73 -> 125): 126 a/Pl
      // try (132 -> 144): 145 a/Pl
      // try (139 -> 151): 152 a/Pl
      // try (156 -> 171): 172 a/Pl
   }

   public boolean F(int param1, int param2, int param3, int param4, int param5, int param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/o_.a J
      // 003: ldc2_w 34149540874495
      // 006: lxor
      // 007: lstore 7
      // 009: ldc2_w 2480178772704346960
      // 00c: lload 7
      // 00e: invokedynamic Î (JJ)[I bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: getstatic a/o_.l [La/iq;
      // 016: astore 10
      // 018: astore 9
      // 01a: aload 10
      // 01c: arraylength
      // 01d: istore 11
      // 01f: bipush 0
      // 020: istore 12
      // 022: iload 12
      // 024: iload 11
      // 026: if_icmpge 102
      // 029: aload 10
      // 02b: iload 12
      // 02d: aaload
      // 02e: astore 13
      // 030: iload 1
      // 031: aload 13
      // 033: ldc2_w 2481133740793479391
      // 036: lload 7
      // 038: invokedynamic a (Ljava/lang/Object;JJ)I bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: iadd
      // 03e: aload 9
      // 040: ifnull 103
      // 043: istore 14
      // 045: iload 2
      // 046: aload 13
      // 048: ldc2_w 2479821844804588637
      // 04b: lload 7
      // 04d: invokedynamic a (Ljava/lang/Object;JJ)I bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: iadd
      // 053: istore 15
      // 055: iload 3
      // 056: aload 13
      // 058: ldc2_w 2480597607632596895
      // 05b: lload 7
      // 05d: invokedynamic a (Ljava/lang/Object;JJ)I bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: iadd
      // 063: istore 16
      // 065: iload 14
      // 067: aload 9
      // 069: ifnull 08f
      // 06c: iload 4
      // 06e: if_icmpne 0bc
      // 071: goto 07f
      // 074: ldc2_w 2479485417187612225
      // 077: lload 7
      // 079: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: athrow
      // 07f: iload 15
      // 081: goto 08f
      // 084: ldc2_w 2479485417187612225
      // 087: lload 7
      // 089: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: aload 9
      // 091: ifnull 0b7
      // 094: iload 5
      // 096: if_icmpne 0bc
      // 099: goto 0a7
      // 09c: ldc2_w 2479485417187612225
      // 09f: lload 7
      // 0a1: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: athrow
      // 0a7: iload 16
      // 0a9: goto 0b7
      // 0ac: ldc2_w 2479485417187612225
      // 0af: lload 7
      // 0b1: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: athrow
      // 0b7: iload 6
      // 0b9: if_icmpeq 0fa
      // 0bc: aload 0
      // 0bd: getfield a/o_.P La/mL;
      // 0c0: iload 14
      // 0c2: iload 15
      // 0c4: iload 16
      // 0c6: aload 13
      // 0c8: ldc2_w 2479728337857929929
      // 0cb: lload 7
      // 0cd: invokedynamic a (Ljava/lang/Object;JJ)La/iq; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: ldc2_w 2483209651733893164
      // 0d5: lload 7
      // 0d7: invokedynamic a (Ljava/lang/Object;IIILjava/lang/Object;JJ)La/W5; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: ifnull 0fa
      // 0df: goto 0ed
      // 0e2: ldc2_w 2479485417187612225
      // 0e5: lload 7
      // 0e7: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: athrow
      // 0ed: bipush 1
      // 0ee: ireturn
      // 0ef: ldc2_w 2479485417187612225
      // 0f2: lload 7
      // 0f4: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: athrow
      // 0fa: iinc 12 1
      // 0fd: aload 9
      // 0ff: ifnonnull 022
      // 102: bipush 0
      // 103: ireturn
      // try (45 -> 50): 51 a/Pl
      // try (48 -> 56): 57 a/Pl
      // try (61 -> 65): 66 a/Pl
      // try (63 -> 71): 72 a/Pl
      // try (76 -> 91): 92 a/Pl
      // try (78 -> 98): 98 a/Pl
   }

   private native boolean V(Object[] var1);

   private static boolean e(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 5
      // 0c: dup
      // 0d: bipush 4
      // 0e: aaload
      // 0f: checkcast java/lang/Integer
      // 12: invokevirtual java/lang/Integer.intValue ()I
      // 15: istore 3
      // 16: dup
      // 17: bipush 0
      // 18: aaload
      // 19: checkcast java/lang/Long
      // 1c: invokevirtual java/lang/Long.longValue ()J
      // 1f: lstore 6
      // 21: dup
      // 22: bipush 3
      // 23: aaload
      // 24: checkcast java/lang/Integer
      // 27: invokevirtual java/lang/Integer.intValue ()I
      // 2a: istore 8
      // 2c: dup
      // 2d: bipush 1
      // 2e: aaload
      // 2f: checkcast java/lang/Integer
      // 32: invokevirtual java/lang/Integer.intValue ()I
      // 35: istore 2
      // 36: dup
      // 37: bipush 6
      // 39: aaload
      // 3a: checkcast java/lang/Integer
      // 3d: invokevirtual java/lang/Integer.intValue ()I
      // 40: istore 1
      // 41: dup
      // 42: bipush 5
      // 43: aaload
      // 44: checkcast java/lang/Integer
      // 47: invokevirtual java/lang/Integer.intValue ()I
      // 4a: istore 4
      // 4c: pop
      // 4d: getstatic a/o_.a J
      // 50: lload 6
      // 52: lxor
      // 53: lstore 6
      // 55: ldc2_w -1721146621759190746
      // 58: lload 6
      // 5a: invokedynamic Î (JJ)[I bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: astore 9
      // 61: iload 2
      // 62: aload 9
      // 64: ifnull 9e
      // 67: iload 3
      // 68: isub
      // 69: invokestatic java/lang/Math.abs (I)I
      // 6c: iload 5
      // 6e: iload 4
      // 70: isub
      // 71: invokestatic java/lang/Math.abs (I)I
      // 74: iadd
      // 75: iload 8
      // 77: iload 1
      // 78: isub
      // 79: invokestatic java/lang/Math.abs (I)I
      // 7c: iadd
      // 7d: bipush 1
      // 7e: if_icmpne a1
      // 81: goto 8f
      // 84: ldc2_w -1720663225800500169
      // 87: lload 6
      // 89: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: athrow
      // 8f: bipush 1
      // 90: goto 9e
      // 93: ldc2_w -1720663225800500169
      // 96: lload 6
      // 98: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d: athrow
      // 9e: goto a2
      // a1: bipush 0
      // a2: ireturn
      // try (52 -> 70): 71 a/Pl
      // try (55 -> 76): 77 a/Pl
   }

   public double D(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/o_.a J
      // 03: ldc2_w 34853190131741
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w -8464130902807188558
      // 0c: lload 4
      // 0e: invokedynamic Î (JJ)[I bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 6
      // 15: aload 0
      // 16: aload 6
      // 18: ifnull 4c
      // 1b: getfield a/o_.P La/mL;
      // 1e: iload 1
      // 1f: iload 2
      // 20: iload 3
      // 21: ldc2_w -8465022393812935809
      // 24: lload 4
      // 26: invokedynamic a (Ljava/lang/Object;IIIJJ)Z bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: ifeq 4b
      // 2e: goto 3c
      // 31: ldc2_w -8463699230530322781
      // 34: lload 4
      // 36: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: ldc2_w 1000000.0
      // 3f: dreturn
      // 40: ldc2_w -8463699230530322781
      // 43: lload 4
      // 45: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: aload 0
      // 4c: getfield a/o_.U La/dw;
      // 4f: iload 1
      // 50: iload 2
      // 51: iload 3
      // 52: ldc2_w -8461329733286383014
      // 55: lload 4
      // 57: invokedynamic a (Ljava/lang/Object;IIIJJ)La/i9; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: astore 7
      // 5e: aload 0
      // 5f: getfield a/o_.E La/jn;
      // 62: iload 1
      // 63: iload 2
      // 64: iload 3
      // 65: aload 7
      // 67: ldc2_w -8464736481316753883
      // 6a: lload 4
      // 6c: invokedynamic a (Ljava/lang/Object;IIILjava/lang/Object;JJ)Z bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: ifne 83
      // 74: ldc2_w 1000000.0
      // 77: dreturn
      // 78: ldc2_w -8463699230530322781
      // 7b: lload 4
      // 7d: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: athrow
      // 83: aload 7
      // 85: ldc2_w -8464576871620217702
      // 88: lload 4
      // 8a: invokedynamic Î (JJ)La/ia; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: ldc2_w -8462633330304285355
      // 92: lload 4
      // 94: invokedynamic a (Ljava/lang/Object;JJ)La/CE3; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: ldc2_w -8461780561818633521
      // 9c: lload 4
      // 9e: invokedynamic a (Ljava/lang/Object;JJ)La/bf; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: ldc2_w -8462242341249874421
      // a6: lload 4
      // a8: invokedynamic Ç (JJ)La/wX; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad: ldc2_w -8463615745087614383
      // b0: lload 4
      // b2: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7: fstore 8
      // b9: fload 8
      // bb: fconst_0
      // bc: fcmpg
      // bd: ifge cf
      // c0: ldc2_w 1000000.0
      // c3: dreturn
      // c4: ldc2_w -8463699230530322781
      // c7: lload 4
      // c9: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ce: athrow
      // cf: aload 0
      // d0: getfield a/o_.E La/jn;
      // d3: ldc2_w -8463050628851429104
      // d6: lload 4
      // d8: invokedynamic a (Ljava/lang/Object;JJ)La/Ow; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dd: aload 7
      // df: fload 8
      // e1: f2d
      // e2: ldc2_w -8463808677653486716
      // e5: lload 4
      // e7: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;DJJ)D bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ec: dreturn
      // try (8 -> 19): 20 a/Pl
      // try (11 -> 26): 26 a/Pl
      // try (39 -> 51): 51 a/Pl
      // try (72 -> 78): 78 a/Pl
   }

   public double F(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/o_.a J
      // 003: ldc2_w 126682806673633
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 48629691406454
      // 00f: lxor
      // 010: lstore 6
      // 012: pop2
      // 013: ldc2_w 753562718001294158
      // 016: lload 4
      // 018: invokedynamic Î (JJ)[I bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: aload 0
      // 01e: getfield a/o_.P La/mL;
      // 021: iload 1
      // 022: iload 2
      // 023: iload 3
      // 024: ldc2_w 749892255081555714
      // 027: lload 4
      // 029: invokedynamic a (Ljava/lang/Object;IIIJJ)I bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: istore 9
      // 030: astore 8
      // 032: aload 0
      // 033: getfield a/o_.P La/mL;
      // 036: iload 1
      // 037: iload 2
      // 038: bipush 1
      // 039: iadd
      // 03a: iload 3
      // 03b: ldc2_w 749892255081555714
      // 03e: lload 4
      // 040: invokedynamic a (Ljava/lang/Object;IIIJJ)I bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: istore 10
      // 047: iload 9
      // 049: aload 8
      // 04b: ifnull 0a9
      // 04e: iload 10
      // 050: ior
      // 051: ldc2_w 752777723673271658
      // 054: lload 4
      // 056: invokedynamic Ç (JJ)La/dT; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: ldc2_w 753789897325918560
      // 05e: lload 4
      // 060: invokedynamic a (Ljava/lang/Object;JJ)I bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: iand
      // 066: ifne 0d0
      // 069: goto 077
      // 06c: ldc2_w 753942687438782047
      // 06f: lload 4
      // 071: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: athrow
      // 077: aload 0
      // 078: getfield a/o_.E La/jn;
      // 07b: aload 8
      // 07d: ifnull 0be
      // 080: goto 08e
      // 083: ldc2_w 753942687438782047
      // 086: lload 4
      // 088: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: iload 1
      // 08f: iload 2
      // 090: iload 3
      // 091: ldc2_w 750984647930882775
      // 094: lload 4
      // 096: invokedynamic a (Ljava/lang/Object;IIIJJ)Z bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: goto 0a9
      // 09e: ldc2_w 753942687438782047
      // 0a1: lload 4
      // 0a3: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: athrow
      // 0a9: ifne 0d0
      // 0ac: aload 0
      // 0ad: getfield a/o_.E La/jn;
      // 0b0: goto 0be
      // 0b3: ldc2_w 753942687438782047
      // 0b6: lload 4
      // 0b8: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: athrow
      // 0be: iload 1
      // 0bf: iload 2
      // 0c0: bipush 1
      // 0c1: iadd
      // 0c2: iload 3
      // 0c3: ldc2_w 750984647930882775
      // 0c6: lload 4
      // 0c8: invokedynamic a (Ljava/lang/Object;IIIJJ)Z bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: ifeq 0df
      // 0d0: ldc2_w 1000000.0
      // 0d3: dreturn
      // 0d4: ldc2_w 753942687438782047
      // 0d7: lload 4
      // 0d9: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: athrow
      // 0df: dconst_0
      // 0e0: dstore 11
      // 0e2: iload 9
      // 0e4: iload 10
      // 0e6: ior
      // 0e7: aload 0
      // 0e8: getfield a/o_.P La/mL;
      // 0eb: iload 1
      // 0ec: iload 2
      // 0ed: bipush 1
      // 0ee: isub
      // 0ef: iload 3
      // 0f0: ldc2_w 749892255081555714
      // 0f3: lload 4
      // 0f5: invokedynamic a (Ljava/lang/Object;IIIJJ)I bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: ior
      // 0fb: aload 8
      // 0fd: ifnull 153
      // 100: ldc2_w 753628033004538366
      // 103: lload 4
      // 105: invokedynamic Ç (JJ)La/dT; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: ldc2_w 753789897325918560
      // 10d: lload 4
      // 10f: invokedynamic a (Ljava/lang/Object;JJ)I bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: iand
      // 115: ifeq 139
      // 118: goto 126
      // 11b: ldc2_w 753942687438782047
      // 11e: lload 4
      // 120: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: athrow
      // 126: dload 11
      // 128: aload 0
      // 129: getfield a/o_.E La/jn;
      // 12c: ldc2_w 752313004883308839
      // 12f: lload 4
      // 131: invokedynamic a (Ljava/lang/Object;JJ)D bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: dadd
      // 137: dstore 11
      // 139: aload 0
      // 13a: aload 8
      // 13c: ifnull 16a
      // 13f: iload 1
      // 140: iload 2
      // 141: iload 3
      // 142: invokevirtual a/o_.F (III)Z
      // 145: goto 153
      // 148: ldc2_w 753942687438782047
      // 14b: lload 4
      // 14d: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: athrow
      // 153: ifeq 169
      // 156: dload 11
      // 158: aload 0
      // 159: getfield a/o_.E La/jn;
      // 15c: ldc2_w 753107524218898351
      // 15f: lload 4
      // 161: invokedynamic a (Ljava/lang/Object;JJ)D bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: dadd
      // 167: dstore 11
      // 169: aload 0
      // 16a: getfield a/o_.E La/jn;
      // 16d: ldc2_w 753882147151179108
      // 170: lload 4
      // 172: invokedynamic a (Ljava/lang/Object;JJ)D bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: dstore 13
      // 179: dload 13
      // 17b: aload 8
      // 17d: ifnull 1db
      // 180: dconst_0
      // 181: dcmpl
      // 182: ifle 1d9
      // 185: goto 193
      // 188: ldc2_w 753942687438782047
      // 18b: lload 4
      // 18d: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: athrow
      // 193: aload 0
      // 194: iload 1
      // 195: iload 2
      // 196: lload 6
      // 198: iload 3
      // 199: bipush 4
      // 19a: anewarray 4
      // 19d: dup_x1
      // 19e: swap
      // 19f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1a2: bipush 3
      // 1a3: swap
      // 1a4: aastore
      // 1a5: dup_x2
      // 1a6: dup_x2
      // 1a7: pop
      // 1a8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ab: bipush 2
      // 1ac: swap
      // 1ad: aastore
      // 1ae: dup_x1
      // 1af: swap
      // 1b0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1b3: bipush 1
      // 1b4: swap
      // 1b5: aastore
      // 1b6: dup_x1
      // 1b7: swap
      // 1b8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1bb: bipush 0
      // 1bc: swap
      // 1bd: aastore
      // 1be: invokevirtual a/o_.n ([Ljava/lang/Object;)Z
      // 1c1: ifeq 1d9
      // 1c4: goto 1d2
      // 1c7: ldc2_w 753942687438782047
      // 1ca: lload 4
      // 1cc: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: athrow
      // 1d2: dload 11
      // 1d4: dload 13
      // 1d6: dadd
      // 1d7: dstore 11
      // 1d9: dload 11
      // 1db: dreturn
      // try (34 -> 47): 48 a/Pl
      // try (37 -> 56): 57 a/Pl
      // try (52 -> 67): 68 a/Pl
      // try (72 -> 75): 76 a/Pl
      // try (80 -> 91): 91 a/Pl
      // try (97 -> 121): 122 a/Pl
      // try (134 -> 141): 142 a/Pl
      // try (161 -> 167): 168 a/Pl
      // try (164 -> 206): 207 a/Pl
   }

   private boolean n(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 6
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast java/lang/Integer
      // 012: invokevirtual java/lang/Integer.intValue ()I
      // 015: istore 2
      // 016: dup
      // 017: bipush 2
      // 018: aaload
      // 019: checkcast java/lang/Long
      // 01c: invokevirtual java/lang/Long.longValue ()J
      // 01f: lstore 3
      // 020: dup
      // 021: bipush 1
      // 022: aaload
      // 023: checkcast java/lang/Integer
      // 026: invokevirtual java/lang/Integer.intValue ()I
      // 029: istore 5
      // 02b: pop
      // 02c: getstatic a/o_.a J
      // 02f: lload 3
      // 030: lxor
      // 031: lstore 3
      // 032: ldc2_w -5143609128671094363
      // 035: lload 3
      // 036: invokedynamic Î (JJ)[I bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: astore 7
      // 03d: aload 0
      // 03e: iload 2
      // 03f: bipush 1
      // 040: isub
      // 041: iload 5
      // 043: iload 6
      // 045: ldc2_w -5144024971461530761
      // 048: lload 3
      // 049: invokedynamic a (Ljava/lang/Object;IIIJJ)Z bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: aload 7
      // 050: ifnull 130
      // 053: ifne 12f
      // 056: goto 063
      // 059: ldc2_w -5143813283909661516
      // 05c: lload 3
      // 05d: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: athrow
      // 063: aload 0
      // 064: iload 2
      // 065: bipush 1
      // 066: iadd
      // 067: iload 5
      // 069: iload 6
      // 06b: ldc2_w -5144024971461530761
      // 06e: lload 3
      // 06f: invokedynamic a (Ljava/lang/Object;IIIJJ)Z bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: aload 7
      // 076: ifnull 130
      // 079: goto 086
      // 07c: ldc2_w -5143813283909661516
      // 07f: lload 3
      // 080: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: athrow
      // 086: ifne 12f
      // 089: goto 096
      // 08c: ldc2_w -5143813283909661516
      // 08f: lload 3
      // 090: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: aload 0
      // 097: iload 2
      // 098: iload 5
      // 09a: iload 6
      // 09c: bipush 1
      // 09d: isub
      // 09e: ldc2_w -5144024971461530761
      // 0a1: lload 3
      // 0a2: invokedynamic a (Ljava/lang/Object;IIIJJ)Z bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: aload 7
      // 0a9: ifnull 130
      // 0ac: goto 0b9
      // 0af: ldc2_w -5143813283909661516
      // 0b2: lload 3
      // 0b3: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: athrow
      // 0b9: ifne 12f
      // 0bc: goto 0c9
      // 0bf: ldc2_w -5143813283909661516
      // 0c2: lload 3
      // 0c3: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: athrow
      // 0c9: aload 0
      // 0ca: iload 2
      // 0cb: iload 5
      // 0cd: iload 6
      // 0cf: bipush 1
      // 0d0: iadd
      // 0d1: ldc2_w -5144024971461530761
      // 0d4: lload 3
      // 0d5: invokedynamic a (Ljava/lang/Object;IIIJJ)Z bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: aload 7
      // 0dc: ifnull 130
      // 0df: goto 0ec
      // 0e2: ldc2_w -5143813283909661516
      // 0e5: lload 3
      // 0e6: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: athrow
      // 0ec: ifne 12f
      // 0ef: goto 0fc
      // 0f2: ldc2_w -5143813283909661516
      // 0f5: lload 3
      // 0f6: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: athrow
      // 0fc: aload 0
      // 0fd: iload 2
      // 0fe: iload 5
      // 100: bipush 2
      // 101: isub
      // 102: iload 6
      // 104: ldc2_w -5144024971461530761
      // 107: lload 3
      // 108: invokedynamic a (Ljava/lang/Object;IIIJJ)Z bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: aload 7
      // 10f: ifnull 130
      // 112: goto 11f
      // 115: ldc2_w -5143813283909661516
      // 118: lload 3
      // 119: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: athrow
      // 11f: ifeq 133
      // 122: goto 12f
      // 125: ldc2_w -5143813283909661516
      // 128: lload 3
      // 129: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/o_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: athrow
      // 12f: bipush 1
      // 130: goto 134
      // 133: bipush 0
      // 134: ireturn
      // try (34 -> 46): 47 a/Pl
      // try (45 -> 62): 63 a/Pl
      // try (51 -> 68): 69 a/Pl
      // try (67 -> 84): 85 a/Pl
      // try (73 -> 90): 91 a/Pl
      // try (89 -> 106): 107 a/Pl
      // try (95 -> 112): 113 a/Pl
      // try (111 -> 128): 129 a/Pl
      // try (117 -> 134): 135 a/Pl
   }

   private native boolean a(Object[] var1);

   static {
      Loader.initClass(o_.class);
      _364f29a16fa48b4bd2f759eb1869f607();
   }

   private static native Pl a(Pl var0);

   private static native int a(long var0, long var2);

   private static native void a();

   private static native Class b(long var0, long var2);

   private static native Field a(Class var0, String var1, Class var2);

   private static native Field b(Class var0, String var1, Class var2);

   private static native Field c(long var0, long var2);

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(long var0, long var2);

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native void _364f29a16fa48b4bd2f759eb1869f607();
}
