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

public class gB extends gT<gB> {
   private static final N w;
   private yR V;
   private float F;
   private float l;
   private float n;
   private float i;
   private G4 f;
   private double T;
   private double U;
   private N I;
   private float e;
   private float q;
   private float D;
   private float x;
   private static final long a = odd.OP(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final Object[] c = new Object[58];
   private static final String[] d = new String[58];

   public gB() {
      long var1 = a ^ 42374664151596L;
      super();
      this.f = c<"Ú">(1609693150040831739L, var1);
      this.U = 1.5;
      this.I = w;
      this.D = 1.0F;
      this.x = 1.0F;
   }

   public static gB R() {
      return new gB();
   }

   public static gB L(yR var0, CN7 var1) {
      long var2 = a ^ 71032112466290L;
      Objects.requireNonNull(var1, null);
      return c<"î">(
         c<"ò">(4399095428094552651L, var2),
         var0,
         c<"î">(var1, 4397781259558559152L, var2),
         c<"î">(var1, 4398157823902773167L, var2),
         c<"î">(var1, 4398067757749240290L, var2),
         c<"î">(var1, 4398455684891946330L, var2),
         4399522201153549380L,
         var2
      );
   }

   public gB c(yR var1, float var2, float var3, float var4, float var5) {
      long var6 = a ^ 130617308571164L;
      c<"î">(this, -7898948848967783812L, var6);
      this.V = Objects.requireNonNull(var1, null);
      this.F = var2;
      this.l = var3;
      this.n = var4;
      this.i = var5;
      this.f = c<"Ú">(-7897458708742229301L, var6);
      this.T = 0.0;
      this.U = 1.5;
      this.I = w;
      this.e = 0.0F;
      this.q = 0.0F;
      this.D = 1.0F;
      this.x = 1.0F;
      return this;
   }

   public gB L(G4 var1) {
      this.f = Objects.requireNonNull(var1, null);
      return this;
   }

   public gB M(double var1) {
      long var3 = a ^ 80014469227152L;
      this.T = c<"ò">(null, var1, 1651354061227011283L, var3);
      return this;
   }

   public gB h(double var1) {
      long var3 = a ^ 5732782173990L;
      this.U = c<"ò">(null, var1, 1971596112660242789L, var3);
      return this;
   }

   public gB P(pD var1) {
      long var2 = a ^ 55419950685171L;
      this.I = c<"ò">(Objects.requireNonNull(var1, null), -5796787696080394786L, var2);
      return this;
   }

   public gB z(float var1, float var2, float var3, float var4) {
      this.e = var1;
      this.q = var2;
      this.D = var3;
      this.x = var4;
      return this;
   }

   @Override
   protected TD p(p3 var1, CN7 var2) {
      long var3 = a ^ 74466441311987L;
      long var5 = var3 ^ 117033977888377L;
      long var7 = var3 ^ 83669984907657L;
      c<"ò">(-4428907984512519454L, var3);
      yR var10003 = Objects.requireNonNull(this.V, null);
      float var10004 = this.e;
      float var10005 = this.q;
      float var10006 = this.D;
      Object[] var10010 = new Object[]{null, null, null, null, this.x};
      var10010[3] = var7;
      var10010[2] = var10006;
      var10010[1] = var10005;
      var10010[0] = var10004;
      CPb var10 = new CPb(var10003, c<"ò">(var10010, -4428046107556114718L, var3), c<"Ú">(-4427958676019824302L, var3), this.I);
      VM var11 = c<"î">(c<"î">(this, -4428398038021471048L, var3), new pD[]{var10}, -4430748382879028958L, var3);

      try {
         Lr var10002 = c<"î">(this, var1, b, this.F, this.l, c<"î">(this, var11, -4428144183287743185L, var3), -4430813207293851462L, var3);
         float var13 = this.n;
         var10005 = this.i;
         G4 var15 = this.f;
         double var10007 = this.T;
         Object[] var10011 = new Object[]{null, null, null, null, null, this.U, null};
         var10011[4] = var10007;
         var10011[3] = var15;
         var10011[2] = var10005;
         var10011[1] = var5;
         var10011[0] = var13;
         e_ var10000 = new e_(var10002, c<"ò">(var10011, -4427157751869588263L, var3));
         if (c<"ò">(-4427846769295371733L, var3)) {
            c<"ò">("KtmTx", -4427759098437066824L, var3);
         }

         return var10000;
      } catch (Pl var12) {
         throw c<"ò">(var12, -4427239473778656610L, var3);
      }
   }

   private static C0s A(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Float
      // 007: invokevirtual java/lang/Float.floatValue ()F
      // 00a: fstore 3
      // 00b: dup
      // 00c: bipush 3
      // 00d: aaload
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 4
      // 016: dup
      // 017: bipush 4
      // 018: aaload
      // 019: checkcast java/lang/Float
      // 01c: invokevirtual java/lang/Float.floatValue ()F
      // 01f: fstore 6
      // 021: dup
      // 022: bipush 1
      // 023: aaload
      // 024: checkcast java/lang/Float
      // 027: invokevirtual java/lang/Float.floatValue ()F
      // 02a: fstore 1
      // 02b: dup
      // 02c: bipush 2
      // 02d: aaload
      // 02e: checkcast java/lang/Float
      // 031: invokevirtual java/lang/Float.floatValue ()F
      // 034: fstore 2
      // 035: pop
      // 036: getstatic a/gB.a J
      // 039: lload 4
      // 03b: lxor
      // 03c: lstore 4
      // 03e: fload 2
      // 03f: fload 3
      // 040: fsub
      // 041: f2d
      // 042: dstore 8
      // 044: ldc2_w -6379848123456874723
      // 047: lload 4
      // 049: invokedynamic ò (JJ)Ljava/lang/String; bsm=a/gB.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: fload 6
      // 050: fload 1
      // 051: fsub
      // 052: f2d
      // 053: dstore 10
      // 055: astore 7
      // 057: dload 8
      // 059: invokestatic java/lang/Math.abs (D)D
      // 05c: aload 7
      // 05e: ifnonnull 09c
      // 061: ldc2_w 1.0E-9
      // 064: dcmpg
      // 065: ifle 0a3
      // 068: goto 076
      // 06b: ldc2_w -6381552911989498015
      // 06e: lload 4
      // 070: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/gB.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: athrow
      // 076: dload 10
      // 078: aload 7
      // 07a: ifnonnull 0bb
      // 07d: goto 08b
      // 080: ldc2_w -6381552911989498015
      // 083: lload 4
      // 085: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/gB.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: athrow
      // 08b: invokestatic java/lang/Math.abs (D)D
      // 08e: goto 09c
      // 091: ldc2_w -6381552911989498015
      // 094: lload 4
      // 096: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/gB.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: athrow
      // 09c: ldc2_w 1.0E-9
      // 09f: dcmpg
      // 0a0: ifgt 0b9
      // 0a3: ldc2_w -6379351250346645396
      // 0a6: lload 4
      // 0a8: invokedynamic ò (JJ)La/C0s; bsm=a/gB.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: areturn
      // 0ae: ldc2_w -6381552911989498015
      // 0b1: lload 4
      // 0b3: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/gB.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: athrow
      // 0b9: fload 3
      // 0ba: f2d
      // 0bb: fload 1
      // 0bc: f2d
      // 0bd: ldc2_w -6381209385986666431
      // 0c0: lload 4
      // 0c2: invokedynamic ò (DDJJ)La/Gz; bsm=a/gB.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: dload 8
      // 0c9: dload 10
      // 0cb: ldc2_w -6381055445861011623
      // 0ce: lload 4
      // 0d0: invokedynamic ò (DDJJ)La/Gz; bsm=a/gB.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: ldc2_w -6380609548117381573
      // 0d8: lload 4
      // 0da: invokedynamic î (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Gz; bsm=a/gB.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: astore 12
      // 0e1: new a/C0s
      // 0e4: dup
      // 0e5: ldc2_w -6379440826549882749
      // 0e8: lload 4
      // 0ea: invokedynamic Ú (JJ)La/pM; bsm=a/gB.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: aload 12
      // 0f1: ldc2_w -6381154342287968026
      // 0f4: lload 4
      // 0f6: invokedynamic î (Ljava/lang/Object;JJ)La/Gz; bsm=a/gB.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: dconst_0
      // 0fc: dconst_1
      // 0fd: invokespecial a/C0s.<init> (La/pM;La/Gz;DD)V
      // 100: areturn
      // try (50 -> 57): 58 a/Pl
      // try (54 -> 65): 66 a/Pl
      // try (62 -> 71): 72 a/Pl
      // try (76 -> 83): 83 a/Pl
   }

   static {
      long var3 = a ^ 120420480060048L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var3 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var3 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var2 = var0.doFinal("_ì«'Lî\u0006¿sy¹\u0016è\u0005SI".getBytes("ISO-8859-1"));
      String var5 = a(var2).intern();
      byte var10001 = -1;
      b = var5;
      w = new Wi(c<"Ú">(-77471590163329807L, var3));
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
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 15;
         case 1 -> 0;
         case 2 -> 34;
         case 3 -> 5;
         case 4 -> 25;
         case 5 -> 62;
         case 6 -> 40;
         case 7 -> 52;
         case 8 -> 63;
         case 9 -> 53;
         case 10 -> 30;
         case 11 -> 32;
         case 12 -> 33;
         case 13 -> 26;
         case 14 -> 58;
         case 15 -> 24;
         case 16 -> 23;
         case 17 -> 4;
         case 18 -> 16;
         case 19 -> 41;
         case 20 -> 51;
         case 21 -> 54;
         case 22 -> 14;
         case 23 -> 47;
         case 24 -> 20;
         case 25 -> 61;
         case 26 -> 56;
         case 27 -> 38;
         case 28 -> 45;
         case 29 -> 3;
         case 30 -> 55;
         case 31 -> 57;
         case 32 -> 8;
         case 33 -> 9;
         case 34 -> 2;
         case 35 -> 22;
         case 36 -> 50;
         case 37 -> 12;
         case 38 -> 44;
         case 39 -> 39;
         case 40 -> 1;
         case 41 -> 17;
         case 42 -> 29;
         case 43 -> 21;
         case 44 -> 10;
         case 45 -> 46;
         case 46 -> 27;
         case 47 -> 28;
         case 48 -> 6;
         case 49 -> 19;
         case 50 -> 60;
         case 51 -> 37;
         case 52 -> 31;
         case 53 -> 11;
         case 54 -> 35;
         case 55 -> 42;
         case 56 -> 48;
         case 57 -> 36;
         case 58 -> 59;
         case 59 -> 43;
         case 60 -> 49;
         case 61 -> 18;
         case 62 -> 7;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      c[0] = ";#}";
      c[1] = "+n`(";
      c[2] = "Pa#/";
      c[3] = "\u0000#FJr";
      c[4] = float.class;
      d[4] = "java/lang/Float";
      c[5] = "W\u0016t:";
      c[6] = "nxj\u0017";
      c[7] = "n\u0011n5o/e\u001e\u007fz\u00127v\u0019v3";
      c[8] = double.class;
      d[8] = "java/lang/Double";
      c[9] = "[|?(";
      c[10] = "\u0004\u0019\u0006|m\u0007q9\rs|H\u00107\u0006xx\u0012d";
      c[11] = "M}(a";
      c[12] = "),7\u0011";
      c[13] = "\u000bq}NE8k";
      c[14] = "Iu\u0018\f";
      c[15] = "\u001f\u000e\u0002g";
      c[16] = "\u000f-G+";
      c[17] = "J11@";
      c[18] = void.class;
      d[18] = "java/lang/Void";
      c[19] = "7S(/";
      c[20] = boolean.class;
      d[20] = "java/lang/Boolean";
      c[21] = "UY\u0000DID y\u000bKX\u000bAw\u0000@\\Q5";
      c[22] = "\u0012&{k|";
      c[23] = "yFP\u000f";
      c[24] = "_e\u001dU";
      c[25] = "\u001a:6\u0004";
      c[26] = "'}n)";
      c[27] = "VyAg";
      c[28] = "\u001d)6\u0012";
      c[29] = "DJ=7LGOE,x-IDN(\"";
      c[30] = "S\u001b\u001d9_{Y\u0018\u0013=3OcTN2\te[\u001a\u000f7A\u0003S\u001b\u001d9_{Y\u0018\u0013=3";
      c[31] = "n\u0013Dw~\u000b*\u0007\u001b|\u0005OWM\tji\r2\u0017\u0007kn0j\u0013\u001av>K0\u0000\u001eu\u0005\u000bj\u0018\u001c0n\tj\u0002C\f>\r3\u0019Eg<\r)Fyf=\t2MCp5\u00006|\u0013=;[+\u0012\u00031b\bW";
      c[32] = "\u001b\u0017\u000341b\u0012\u0014S:\u000e\\p\u0010W:t:\u000bJD>w\u0001\u001bJJ0~}\u001f\\\u0003d\u000e";
      c[33] = "\u001a%\rc\u001c7\u0007/\u0013vpmv2]z\u001bw\u0014$R\"\r\r";
      c[34] = "fiwT{6ast7BY4+#\u0006e\"ul7\n\u00022v-+Nm5l.H";
      c[35] = "j\u0005O{Pw.\u0011\u0010p+\u0016SS\u001d=P7h\u0017\tb[L";
      c[36] = "|&4,kT82k'\u0010&E$jfj\u000e.;c&,o+,ogwW8sh-\u0010";
      c[37] = "\u000f>(\b5BK*w\u0003N\u001a6ak\u0019'\u0015Nkh\u0017#y\\i,\u0016\u007fCJa%\u0012N";
      c[38] = ">\u000b\u0017@u\u000f:\\\tA\u0018w_\u0004\u001cXeZg\u0000KFd7>\u000b\u0017@u\u000f:\\\tA\u0018";
      c[39] = "6qF\u0015\u000b44yX\u0012d=YuB\u0001\u001f+)wJ\u001f\u0018";
      c[40] = "U|_dHU\u0011h\u0000o3\u0007ls]mNPWm\u0003n]n\f,\u0010b\rU\u0012r\u0013q3";
      c[41] = "[\u001a \u0000,>\u001f\u000e\u007f\u000bWnbN~\u0003ne_E%\u00121\u0005YHy\u001ekn[HcAW>_\u0011xG<<_\u000b'{l8\u0006\u0010!\u0010n8\u001cO\u001d@ja\u0007IvBj{Xu$\u0014j~\u0019N`\u00005ub";
      c[42] = "\u0017S\b\f57\u0005OI\u0010T[uMMG&fE_Q\u0006:";
      c[43] = "scat\u001e7.?t3g\u0019Mhp\u007f\u001d&&wy?[Grbk5^&<z}vg";
      c[44] = "~KS\u0001$N:_\f\n_\fGO\t\b6\u0005;K\u001fAbu";
      c[45] = "\u0000R3P-%\u0004\u0005-Q@Oa\u0002kM9w\b\u00000F{\u001d_\u00016T*t]Z=\u0016@|\u000fY+@xxXG*-";
      c[46] = "tV\u0015\fv@p\u0001\u000b\r\u001b\u001d\u0015Y\u001e\u0014f\u0015-]I\ngx";
      c[47] = "1leh\u0005C5;{ih9P<=u\u0011\u00119>f~S{n?`l\u0002\u0012ldk.h\u001a>g}xP\u001eiy|\u0015";
      c[48] = "Lwe1q&Et5?N\u001c'p1?4~\\*\";7E";
      c[49] = "_G3\u000b_\u0016_\u00142\u0000%Ve\u0016~\u001e@\u0014\u000e\u0014~\u0004\u001f(";
      c[50] = "ao?<+G2{{,WD]6+&-\u0013&l8\".(c6$<=Aam/~W\u0016`k=/>\u0014;`\u007fE";
      c[51] = ":9-\u0011mK*p\"@\u00144Z+:J*\re;sE{";
      c[52] = "n9\u0005nq?nj\u0004e\u000beThH{n=?jHa1\u0001";
      c[53] = "H%c.2\u001bHvb%HNrt.;-\u0019\u0019v.!r%";
      c[54] = "\u0014x[J\u001fN\u0016;\u0006D&;v!_\u0018KIH#\u001cEE";
      c[55] = "{wc\u0010\u0002Uh(dZe\u0000\u0015|`FU\n-o?A\u001fm";
      c[56] = "\u0007$sY\n\u0000\u0007wrRpX=u>L\u0015\u0002Vw>VJ>";
      c[57] = "~o\u001d*{\n:{B!\u0000uG0^;i]?:]5m1";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, gB.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(2066145828080737L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(2066145828080737L, 0L);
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
                  c[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(2066145828080737L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'n' && var8 != 243 && var8 != 218 && var8 != 'l') {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 238) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 242) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'n') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 243) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 218) {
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
         throw new RuntimeException("a/gB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
