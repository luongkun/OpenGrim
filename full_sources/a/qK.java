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

public class qK extends OB {
   private static final IO ex;
   public final MW<@Nullable CJl> eU;
   public final Mk eu;
   private final lZ eX;
   private @Nullable Po es;
   private @Nullable Is ec;
   private static final long ab = odd.cV(MethodHandles.lookup().lookupClass());
   private static final Object[] bb = new Object[37];
   private static final String[] db = new String[37];

   public qK() {
      long var1 = ab ^ 17210419039620L;
      super();
      this.eU = new MW<>(this, null, b<"C">(3317623356747086690L, var1));
      this.eu = new Mk(this, 1.0F, b<"C">(3317623356747086690L, var1));
      this.eX = new lZ(this);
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
      // 000: getstatic a/qK.ab J
      // 003: ldc2_w 27711669682803
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -6777227618295133268
      // 00b: lload 2
      // 00c: invokedynamic Â (JJ)[I bsm=a/qK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 0
      // 012: getfield a/qK.eX La/lZ;
      // 015: aload 0
      // 016: getfield a/qK.eU La/MW;
      // 019: ldc2_w -6777111304923650230
      // 01c: lload 2
      // 01d: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/qK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: checkcast a/CJl
      // 025: aload 0
      // 026: getfield a/qK.es La/Po;
      // 029: ldc2_w -6774012465095233823
      // 02c: lload 2
      // 02d: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/qK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: astore 5
      // 034: astore 4
      // 036: aload 5
      // 038: aload 4
      // 03a: ifnull 04f
      // 03d: ifnull 052
      // 040: goto 04d
      // 043: ldc2_w -6777737739340495066
      // 046: lload 2
      // 047: invokedynamic Â (Ljava/lang/Object;JJ)La/Pl; bsm=a/qK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: athrow
      // 04d: aload 5
      // 04f: goto 056
      // 052: aload 0
      // 053: getfield a/qK.ec La/Is;
      // 056: astore 6
      // 058: aload 0
      // 059: ldc2_w -6776872120616830238
      // 05c: lload 2
      // 05d: invokedynamic R (Ljava/lang/Object;JJ)F bsm=a/qK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: aload 0
      // 063: ldc2_w -6774155087270887388
      // 066: lload 2
      // 067: invokedynamic R (Ljava/lang/Object;JJ)F bsm=a/qK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: invokestatic java/lang/Math.min (FF)F
      // 06f: fconst_2
      // 070: fdiv
      // 071: fstore 7
      // 073: fconst_0
      // 074: aload 0
      // 075: getfield a/qK.eu La/Mk;
      // 078: ldc2_w -6777162111483467217
      // 07b: lload 2
      // 07c: invokedynamic R (Ljava/lang/Object;JJ)F bsm=a/qK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: invokestatic java/lang/Math.max (FF)F
      // 084: fload 7
      // 086: invokestatic java/lang/Math.min (FF)F
      // 089: fstore 8
      // 08b: aload 6
      // 08d: ifnull 0ca
      // 090: fload 7
      // 092: fconst_0
      // 093: aload 4
      // 095: ifnull 0c6
      // 098: goto 0a5
      // 09b: ldc2_w -6777737739340495066
      // 09e: lload 2
      // 09f: invokedynamic Â (Ljava/lang/Object;JJ)La/Pl; bsm=a/qK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: athrow
      // 0a5: fcmpg
      // 0a6: ifle 0ca
      // 0a9: goto 0b6
      // 0ac: ldc2_w -6777737739340495066
      // 0af: lload 2
      // 0b0: invokedynamic Â (Ljava/lang/Object;JJ)La/Pl; bsm=a/qK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: athrow
      // 0b6: fload 8
      // 0b8: fconst_0
      // 0b9: goto 0c6
      // 0bc: ldc2_w -6777737739340495066
      // 0bf: lload 2
      // 0c0: invokedynamic Â (Ljava/lang/Object;JJ)La/Pl; bsm=a/qK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: athrow
      // 0c6: fcmpg
      // 0c7: ifgt 0d5
      // 0ca: return
      // 0cb: ldc2_w -6777737739340495066
      // 0ce: lload 2
      // 0cf: invokedynamic Â (Ljava/lang/Object;JJ)La/Pl; bsm=a/qK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: athrow
      // 0d5: aload 1
      // 0d6: aload 0
      // 0d7: ldc2_w -6776872120616830238
      // 0da: lload 2
      // 0db: invokedynamic R (Ljava/lang/Object;JJ)F bsm=a/qK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: fconst_2
      // 0e1: fdiv
      // 0e2: aload 0
      // 0e3: ldc2_w -6774155087270887388
      // 0e6: lload 2
      // 0e7: invokedynamic R (Ljava/lang/Object;JJ)F bsm=a/qK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: fconst_2
      // 0ed: fdiv
      // 0ee: fload 7
      // 0f0: fload 8
      // 0f2: fconst_0
      // 0f3: ldc 360.0
      // 0f5: aload 6
      // 0f7: ldc2_w -6774409065558622244
      // 0fa: lload 2
      // 0fb: invokedynamic R (Ljava/lang/Object;FFFFFFLjava/lang/Object;JJ)V bsm=a/qK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: return
      // try (22 -> 26): 27 a/Pl
      // try (58 -> 64): 65 a/Pl
      // try (60 -> 71): 72 a/Pl
      // try (69 -> 78): 79 a/Pl
      // try (83 -> 86): 86 a/Pl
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
      // 00: getstatic a/qK.ab J
      // 03: ldc2_w 131771747193924
      // 06: lxor
      // 07: lstore 5
      // 09: ldc2_w 4018650746032086427
      // 0c: lload 5
      // 0e: invokedynamic Â (JJ)[I bsm=a/qK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 7
      // 15: aload 0
      // 16: aload 7
      // 18: ifnull 58
      // 1b: aload 4
      // 1d: putfield a/qK.es La/Po;
      // 20: lload 2
      // 21: ldc2_w 4018709343088370974
      // 24: lload 5
      // 26: invokedynamic C (JJ)La/Ko; bsm=a/qK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: ldc2_w 4020128433938162538
      // 2e: lload 5
      // 30: invokedynamic R (Ljava/lang/Object;JJ)J bsm=a/qK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: land
      // 36: lconst_0
      // 37: lcmp
      // 38: ifeq 90
      // 3b: goto 49
      // 3e: ldc2_w 4019407155006099729
      // 41: lload 5
      // 43: invokedynamic Â (Ljava/lang/Object;JJ)La/Pl; bsm=a/qK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: aload 0
      // 4a: goto 58
      // 4d: ldc2_w 4019407155006099729
      // 50: lload 5
      // 52: invokedynamic Â (Ljava/lang/Object;JJ)La/Pl; bsm=a/qK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: aload 0
      // 59: ldc2_w 4018709343088370974
      // 5c: lload 5
      // 5e: invokedynamic C (JJ)La/Ko; bsm=a/qK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: aload 1
      // 64: ldc2_w 4018709343088370974
      // 67: lload 5
      // 69: invokedynamic C (JJ)La/Ko; bsm=a/qK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: ldc2_w 4018547406835391273
      // 71: lload 5
      // 73: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)La/IO; bsm=a/qK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: getstatic a/qK.ex La/IO;
      // 7b: invokestatic java/util/Objects.requireNonNullElse (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 7e: checkcast a/IO
      // 81: aload 4
      // 83: ldc2_w 4019323563287778548
      // 86: lload 5
      // 88: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/qK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: putfield a/qK.ec La/Is;
      // 90: return
      // try (8 -> 24): 25 a/Pl
      // try (11 -> 30): 31 a/Pl
   }

   @Override
   protected void I(float var1, float var2, float var3, float var4) {
      long var5 = ab ^ 67952246808978L;
      b<"R">(this, var1, var3, -9074189332539864840L, var5);
   }

   @Override
   protected int W() {
      return 0;
   }

   @Override
   public long G() {
      long var1 = ab ^ 132579145517101L;
      return b<"R">(b<"C">(7758679165446011255L, var1), 7756134028593708803L, var1);
   }

   @Override
   public void i(cJ var1) {
      long var2 = ab ^ 46525041367023L;
      b<"R">(this.eX, var1, -5445912558942654231L, var2);
   }

   static {
      long var0 = ab ^ 105793046076817L;
      c();
      ex = new IO(b<"C">(-4750965810271591405L, var0), 1.0F);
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
         case 0 -> 22;
         case 1 -> 1;
         case 2 -> 59;
         case 3 -> 37;
         case 4 -> 45;
         case 5 -> 26;
         case 6 -> 13;
         case 7 -> 28;
         case 8 -> 54;
         case 9 -> 5;
         case 10 -> 20;
         case 11 -> 25;
         case 12 -> 24;
         case 13 -> 60;
         case 14 -> 63;
         case 15 -> 58;
         case 16 -> 61;
         case 17 -> 12;
         case 18 -> 31;
         case 19 -> 7;
         case 20 -> 21;
         case 21 -> 38;
         case 22 -> 16;
         case 23 -> 17;
         case 24 -> 42;
         case 25 -> 62;
         case 26 -> 56;
         case 27 -> 8;
         case 28 -> 43;
         case 29 -> 19;
         case 30 -> 10;
         case 31 -> 49;
         case 32 -> 3;
         case 33 -> 36;
         case 34 -> 29;
         case 35 -> 2;
         case 36 -> 0;
         case 37 -> 14;
         case 38 -> 27;
         case 39 -> 23;
         case 40 -> 39;
         case 41 -> 15;
         case 42 -> 33;
         case 43 -> 18;
         case 44 -> 35;
         case 45 -> 41;
         case 46 -> 55;
         case 47 -> 52;
         case 48 -> 46;
         case 49 -> 47;
         case 50 -> 34;
         case 51 -> 51;
         case 52 -> 50;
         case 53 -> 6;
         case 54 -> 57;
         case 55 -> 11;
         case 56 -> 32;
         case 57 -> 4;
         case 58 -> 30;
         case 59 -> 44;
         case 60 -> 9;
         case 61 -> 40;
         case 62 -> 53;
         default -> 48;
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
      bb[0] = "\u0010(zb";
      bb[1] = "\\wLi";
      bb[2] = float.class;
      db[2] = "java/lang/Float";
      bb[3] = "`\u001f.~";
      bb[4] = "\u0010#";
      bb[5] = "\u000e\u0018`U";
      bb[6] = "u\u0004.2\u007fR~\u000b?}\u001e\\u\u0000;'";
      bb[7] = "J!<5";
      bb[8] = "S7ci";
      bb[9] = "\u001e\u000f \u0018\u000f";
      bb[10] = "r%J}";
      bb[11] = "&\u0012(T";
      bb[12] = "N-}^";
      bb[13] = void.class;
      db[13] = "java/lang/Void";
      bb[14] = "fkd[";
      bb[15] = long.class;
      db[15] = "java/lang/Long";
      bb[16] = "+X+K";
      bb[17] = "|1\"d";
      bb[18] = ",_Ke";
      bb[19] = "\u0016f5(";
      bb[20] = "\u000b,oF";
      bb[21] = "\u000bG|E\u0018\u001aHAy\u0018w\u00136Rv\u0010FFM\u0003.BM~\u0007Yt\u001a\u000f\u0003V\bq\u0010w";
      bb[22] = "\u0015>`\u0018KgZj'}[\u0017Bd{BD.\u001bcb\u0006'}I'$\u0004\u0019vFfv}\u0018~N3f\u001d[n\u0013a\u001cB\\u[jd\u0016GsGZ";
      bb[23] = "E\u0007>j\u007fY\nSy\u000fz)\u0007]3q,EG\u0012<\u000fo\u0017\n\u001d}c/X\u0005c";
      bb[24] = ".\u007fP\rNN}}U\t'\u0017C|Z\u0016X\u001ez/X\u0013\\";
      bb[25] = "\u0013W\u001b[\u000b>\\\u0003\\>&N\u0014C\u0007_\u0003<AX\u000ePgw]S\u0006Z\u0015\"FZ\t>V.KT\u001fC\u0007\u007fN^g";
      bb[26] = "\"\u0004ejGs8\u0018\u007f?:%H\u0013$<\u0005/qJ#%AL\"\u0018gcCr)\u0017&1:";
      bb[27] = "Y9FHc\u0010\u0016m\u0001-W`^-ZLk\u0012\u000b6SC\u000f";
      bb[28] = "<\u0003\u0018fK.;\u0003\r06-\u0006\t\f$\n58S_=GK";
      bb[29] = "& 6\rud\u007f'/I\u0016:*\u001e8\fqb,'a\u000bh&";
      bb[30] = "hc7{\u0016DosepsLS-m&\u0018T*r d\u0012%";
      bb[31] = ">?6\u0002t'sgb\u001c\u0004\u0019\u00037y\u0001e#qbb\bjG";
      bb[32] = "o\u001d\u0017kN@ IP\u000eY0h\t\u000boFB=\u0012\u0002`\"";
      bb[33] = "\tu\u001c\u0015\u0007ZPr\u0005Qd\u0007`!BT\u000e\u001b\u00125\u001e\u001a\u001fc";
      bb[34] = "\u0012]\rdknQ[\b9\u0004n/\u001d\u00018\u007feQI\u0000mu\n\u0010J\u00065~jSZ[g\u00045TA\u0013l|aOG\u000f\\";
      bb[35] = "=\r8EkI`\u0016n\u0000\npQ\u0000>\\tQ(]%\n1";
      bb[36] = "*\u0001=w^Ka\u001a;k3d\u001aY*qRDh\f1x] #\u0010:pWRv\u000b3\u007f3\u0019j\u0000;uALq\t4\u0011\nPz\u0001>c_Ks\u000eZ(C@{\u0004(}XIt`caSA~\u00126zZN\u001a_!sC\u0010b\u000b:u_ +\u0000<vK]zQ9|3";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = bb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(db[var4], false, qK.class.getClassLoader());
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
            var12 = f(428915291978466L, 0L);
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
            var23 = f(428915291978466L, 0L);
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
            var23 = f(428915291978466L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 253 && var8 != 199 && var8 != 'C' && var8 != 'v') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)bb[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'R') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 194) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)bb[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 253) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 199) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'C') {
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
         throw new RuntimeException("a/qK" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
