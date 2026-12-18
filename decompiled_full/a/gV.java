package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class gV extends gT<gV> {
   private float b;
   private float p;
   private float T;
   private float G;
   private double c;
   private double a;
   private double Y;
   private double U;
   private double H = 1.5;
   private boolean u;
   private static final long d = odd.zP(MethodHandles.lookup().lookupClass());
   private static final String e;
   private static final long f;
   private static final Object[] g = new Object[40];
   private static final String[] i = new String[40];

   public static gV a() {
      return new gV();
   }

   public static gV z(CN7 var0, double var1, double var3) {
      long var5 = d ^ 111874012045027L;
      Objects.requireNonNull(var0, null);
      return c<"q">(
         c<"O">(3535313793535755336L, var5),
         c<"q">(var0, 3531415029570344304L, var5),
         c<"q">(var0, 3531540457430554790L, var5),
         c<"q">(var0, 3531763926148481868L, var5),
         c<"q">(var0, 3531723841772124898L, var5),
         var1,
         var3,
         3534245488826067667L,
         var5
      );
   }

   public static ga N(double var0, double var2) {
      long var4 = d ^ 43922289455942L;
      long var6 = var4 ^ 134845332618897L;
      Object[] var10004 = new Object[]{null, null, var6};
      var10004[1] = var2;
      var10004[0] = var0;
      return c<"O">(var10004, -7157412505401516281L, var4);
   }

   public gV P(float var1, float var2, float var3, float var4, double var5, double var7) {
      long var9 = d ^ 38057303634015L;
      c<"q">(this, 2287465766384485470L, var9);
      this.b = var1;
      this.p = var2;
      this.T = var3;
      this.G = var4;
      this.Y = var5;
      this.U = var7;
      this.c = 0.0;
      this.a = 0.0;
      this.H = 1.5;
      this.u = (boolean)((int)f);
      return this;
   }

   public gV L(double var1) {
      this.c = var1;
      return this;
   }

   public gV l(double var1) {
      this.a = var1;
      return this;
   }

   public gV q(double var1) {
      this.H = var1;
      return this;
   }

   public gV g(boolean var1) {
      this.u = var1;
      return this;
   }

   @Override
   protected TD p(p3 var1, CN7 var2) {
      long var3 = d ^ 92828775329132L;
      long var5 = var3 ^ 59515509475550L;
      Lr var10002 = c<"q">(this, var1, e, this.b, this.p, c<"q">(this, -4431381609001236644L, var3), -4430848119115820604L, var3);
      float var10003 = this.T;
      float var10004 = this.G;
      Object[] var10008 = new Object[]{null, null, new W6(this.c, this.a, this.Y, this.U, this.H, this.u), var5};
      var10008[1] = var10004;
      var10008[0] = var10003;
      return new e_(var10002, c<"O">(var10008, -4430581343268933605L, var3));
   }

   static NU V(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Float
      // 007: invokevirtual java/lang/Float.floatValue ()F
      // 00a: fstore 1
      // 00b: dup
      // 00c: bipush 3
      // 00d: aaload
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 3
      // 015: dup
      // 016: bipush 0
      // 017: aaload
      // 018: checkcast java/lang/Float
      // 01b: invokevirtual java/lang/Float.floatValue ()F
      // 01e: fstore 2
      // 01f: dup
      // 020: bipush 2
      // 021: aaload
      // 022: checkcast a/W6
      // 025: astore 5
      // 027: pop
      // 028: getstatic a/gV.d J
      // 02b: lload 3
      // 02c: lxor
      // 02d: lstore 3
      // 02e: ldc2_w -6506335345884994822
      // 031: lload 3
      // 032: invokedynamic O (JJ)Ljava/lang/String; bsm=a/gV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: fload 2
      // 038: fload 1
      // 039: invokestatic java/lang/Math.min (FF)F
      // 03c: f2d
      // 03d: ldc2_w 0.5
      // 040: dmul
      // 041: ldc2_w 1.0E-9
      // 044: invokestatic java/lang/Math.max (DD)D
      // 047: dstore 7
      // 049: astore 6
      // 04b: aload 5
      // 04d: ldc2_w -6504448758827259410
      // 050: lload 3
      // 051: invokedynamic q (Ljava/lang/Object;JJ)D bsm=a/gV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: dstore 9
      // 058: dload 9
      // 05a: aload 6
      // 05c: ifnonnull 080
      // 05f: dconst_0
      // 060: dcmpl
      // 061: ifle 083
      // 064: goto 071
      // 067: ldc2_w -6505601767214024500
      // 06a: lload 3
      // 06b: invokedynamic O (Ljava/lang/Object;JJ)La/Pl; bsm=a/gV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: athrow
      // 071: dload 9
      // 073: goto 080
      // 076: ldc2_w -6505601767214024500
      // 079: lload 3
      // 07a: invokedynamic O (Ljava/lang/Object;JJ)La/Pl; bsm=a/gV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: athrow
      // 080: goto 085
      // 083: dload 7
      // 085: dload 7
      // 087: invokestatic java/lang/Math.min (DD)D
      // 08a: dstore 11
      // 08c: aload 5
      // 08e: ldc2_w -6506042608302587196
      // 091: lload 3
      // 092: invokedynamic q (Ljava/lang/Object;JJ)D bsm=a/gV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: dload 11
      // 099: ldc2_w 1.0E-9
      // 09c: invokestatic java/lang/Math.max (DD)D
      // 09f: ddiv
      // 0a0: dconst_0
      // 0a1: dconst_1
      // 0a2: invokestatic java/lang/Math.clamp (DDD)D
      // 0a5: dstore 13
      // 0a7: new a/NU
      // 0aa: dup
      // 0ab: new a/pL
      // 0ae: dup
      // 0af: fload 2
      // 0b0: f2d
      // 0b1: ldc2_w 0.5
      // 0b4: dmul
      // 0b5: fload 1
      // 0b6: f2d
      // 0b7: ldc2_w 0.5
      // 0ba: dmul
      // 0bb: invokespecial a/pL.<init> (DD)V
      // 0be: dload 11
      // 0c0: dload 11
      // 0c2: aload 5
      // 0c4: ldc2_w -6506254676044620169
      // 0c7: lload 3
      // 0c8: invokedynamic q (Ljava/lang/Object;JJ)D bsm=a/gV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: aload 5
      // 0cf: ldc2_w -6504780481604872352
      // 0d2: lload 3
      // 0d3: invokedynamic q (Ljava/lang/Object;JJ)D bsm=a/gV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: aload 5
      // 0da: ldc2_w -6506254676044620169
      // 0dd: lload 3
      // 0de: invokedynamic q (Ljava/lang/Object;JJ)D bsm=a/gV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: dsub
      // 0e4: dload 13
      // 0e6: aload 5
      // 0e8: ldc2_w -6506097054900636502
      // 0eb: lload 3
      // 0ec: invokedynamic q (Ljava/lang/Object;JJ)D bsm=a/gV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: aload 5
      // 0f3: ldc2_w -6504375113023240024
      // 0f6: lload 3
      // 0f7: invokedynamic q (Ljava/lang/Object;JJ)Z bsm=a/gV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: invokespecial a/NU.<init> (La/pL;DDDDDDZ)V
      // 0ff: aload 6
      // 101: ifnull 135
      // 104: ldc2_w -6506417114097708333
      // 107: lload 3
      // 108: invokedynamic O (JJ)Z bsm=a/gV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: ifeq 12b
      // 110: goto 11d
      // 113: ldc2_w -6505601767214024500
      // 116: lload 3
      // 117: invokedynamic O (Ljava/lang/Object;JJ)La/Pl; bsm=a/gV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: athrow
      // 11d: bipush 0
      // 11e: goto 12c
      // 121: ldc2_w -6505601767214024500
      // 124: lload 3
      // 125: invokedynamic O (Ljava/lang/Object;JJ)La/Pl; bsm=a/gV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: athrow
      // 12b: bipush 1
      // 12c: ldc2_w -6505713491608945093
      // 12f: lload 3
      // 130: invokedynamic O (ZJJ)V bsm=a/gV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: areturn
      // try (47 -> 53): 54 a/Pl
      // try (50 -> 59): 60 a/Pl
      // try (81 -> 125): 126 a/Pl
      // try (121 -> 132): 132 a/Pl
   }

   static {
      d();
      long var5 = d ^ 126704190607154L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var9 = var7.doFinal("\u0085¯ÛqBX÷££Z'd)Ù\u0085À".getBytes("ISO-8859-1"));
      String var12 = a(var9).intern();
      byte var10001 = -1;
      e = var12;
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -2947738490683999938L;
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
      long var14 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      var10001 = -1;
      f = var14;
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

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      }

      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 42;
         case 1 -> 22;
         case 2 -> 60;
         case 3 -> 41;
         case 4 -> 48;
         case 5 -> 50;
         case 6 -> 24;
         case 7 -> 12;
         case 8 -> 14;
         case 9 -> 58;
         case 10 -> 7;
         case 11 -> 5;
         case 12 -> 8;
         case 13 -> 35;
         case 14 -> 47;
         case 15 -> 61;
         case 16 -> 49;
         case 17 -> 11;
         case 18 -> 15;
         case 19 -> 36;
         case 20 -> 18;
         case 21 -> 29;
         case 22 -> 4;
         case 23 -> 26;
         case 24 -> 55;
         case 25 -> 17;
         case 26 -> 37;
         case 27 -> 1;
         case 28 -> 53;
         case 29 -> 23;
         case 30 -> 6;
         case 31 -> 21;
         case 32 -> 30;
         case 33 -> 28;
         case 34 -> 59;
         case 35 -> 34;
         case 36 -> 2;
         case 37 -> 25;
         case 38 -> 44;
         case 39 -> 3;
         case 40 -> 63;
         case 41 -> 33;
         case 42 -> 20;
         case 43 -> 57;
         case 44 -> 39;
         case 45 -> 54;
         case 46 -> 40;
         case 47 -> 51;
         case 48 -> 16;
         case 49 -> 52;
         case 50 -> 56;
         case 51 -> 62;
         case 52 -> 19;
         case 53 -> 32;
         case 54 -> 27;
         case 55 -> 43;
         case 56 -> 13;
         case 57 -> 0;
         case 58 -> 10;
         case 59 -> 31;
         case 60 -> 46;
         case 61 -> 38;
         case 62 -> 45;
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

      i[var4] = new String(var13);
      return var4;
   }

   private static void d() {
      g[0] = "y;C1";
      g[1] = float.class;
      i[1] = "java/lang/Float";
      g[2] = double.class;
      i[2] = "java/lang/Double";
      g[3] = "\u0002b\u0007~\r";
      g[4] = "65;\u000f";
      g[5] = "S_Z\u000f\u0018?&\u007fQ\u0000\tpGqZ\u000b\r*3";
      g[6] = "E'\u00138";
      g[7] = "e\t\u0006V4A\u0010)\rY%\u000eq'\u0006R!T\u0005";
      g[8] = "$qG0";
      g[9] = "4~iN";
      g[10] = "\fLt-YM\u0007Ceb$U\u0014Dl+";
      g[11] = ";\u0013R@";
      g[12] = "\u001boX@";
      g[13] = "Ue\\\r";
      g[14] = boolean.class;
      i[14] = "java/lang/Boolean";
      g[15] = void.class;
      i[15] = "java/lang/Void";
      g[16] = "qj;k";
      g[17] = "F\u000f\u001bp";
      g[18] = "wWm\u0000\u0014\u0018|X|Ou\u0016wSx\u0015";
      g[19] = "Mfs\r-\u0004\u00165dST<v6j\u000e=\u0015\u0015fo\u00037uMfs\r-\u0004\u00165dST";
      g[20] = "\"KHp>);K\u0014\u000biDrI\no?}>\u0014\u001a4\u0000t!U\u0011498|EJ\u000b";
      g[21] = "*($bw't+!q\n$\u001bwh7:g#|#y;\\r {4a {9xa\n";
      g[22] = "fz\u001d|`K\u007fzA\u00077&fz\u001d|`K\u007fzA\u0007";
      g[23] = "\u0010.\u0017B45\t.K9rXL7CRs&\u001ev\u0013K\n";
      g[24] = "\u001c]=\u0013ym\u0005]ah\u0019\u0000@Bc\u0001'c\u0010Gn\u000bG=\u0001\u0005g\u0018,<@[eh";
      g[25] = "wK\u001fN\u0016'nKC5pJ.\u001aP\bH%}T\u001fZ(s'X\u001fUG i\u0017M5\u0011ze\u0017BZB4*E\"\f\u00188*JM_Vwx*\u001bL\u00101k\u0014RS\u00182\u0017\u0013[\rS6)ZD\u0005PJwK\u001fN\u0016'nKC5";
      g[26] = "<\u0004LJ\u0005V4\u0002KHnqV\u0000\u000f\u0019\bA-NSZ\u0012(";
      g[27] = "%%\u0019q5@{&\u001cbH[\u0014zU$x\u0000,q\u001ejy;";
      g[28] = ".=\u001f\u00038L7=Cxy!p6\u0012IbSqmDC\u0006\u001eqdD\u0011}P-'^x?\u0011<aB\u0017l_s3\"A6Ss<M\u0012x\u001c!\\\u001e\u0000oJ7\"LA?SNl\u001c\u001ecO#\"X\u001ch!";
      g[29] = "cmKhv&2dUhN{2\u001d\u0014)vgu#]6~d\t";
      g[30] = "!gi\u0018\u0002hpnw\u0018:5\u0001\u00176Y\u0002)7)\u007fF\n*K";
      g[31] = "~\u001bo\u0015?7/\u0012q\u0015\u0007jqk0T?vhUyK7u\u0014";
      g[32] = "R\n#8\u000b\u001a\u0003\u0003=83GBz|y\u000b[DD5f\u0003X8";
      g[33] = "Vt\u0018\fV\u0000\u0012tXE5\u0019l)RO\b\u0007\u0003z\u001c\u0000Zg";
      g[34] = "KvE\rHJRv\u0019v\u000f'Bq\u001aI\u001d[Kh\u0019\u001cv";
      g[35] = "(+(:+vl+hsHu\u0012vbyuq}%,6'\u0011";
      g[36] = "MB)-%_\tBidFSw\u001fcn{X\u0018L-!)8";
      g[37] = "m!&/\u0019,)!ffz-W|llG+8/\"#\u0015K";
      g[38] = "[,\u0010v\u0003A\n%\u000ev;5t\\G?\u0007K\ndLtIJ1";
      g[39] = "\u0006ThjI\u000fW]vjqR4$7+IN\u0010\u001a~4AMl";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, gV.class.getClassLoader());
            g[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = f(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            g[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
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
            var12 = j(1308373597334933L, 0L);
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = f(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = e(var23, var10, var15, var13, var14);
         if (var26 != null) {
            g[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(1308373597334933L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = f(var27[var18], var10, var15, var13, var14);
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
            var23 = j(1308373597334933L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 202 && var8 != 236 && var8 != 220 && var8 != 'm') {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)g[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'q') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'O') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)g[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 202) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 236) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 220) {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/gV" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
