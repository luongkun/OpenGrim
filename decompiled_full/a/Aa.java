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
import lombok.Generated;

public class Aa extends AI {
   private final bN z;
   private final bN k;
   private final bN o;
   private final bN p;
   private final bN A;
   private final bN U;
   private final F6 d;
   private static final long a = odd.ND(MethodHandles.lookup().lookupClass());
   private static final long[] i;
   private static final ConcurrentMap j;
   private static final Map n = new HashMap(13);
   private static final Object[] v = new Object[7];
   private static final String[] w = new String[7];

   public Aa(xr var1) {
      long var2 = a ^ 99169525434626L;
      int[] var10002 = new int[b<"m">(13326, 7389350561895731830L ^ var2)];
      var10002[0] = b<"m">(21521, 8837903722784469631L ^ var2);
      var10002[1] = b<"m">(17973, 7339913947346083932L ^ var2);
      var10002[2] = b<"m">(27835, 1998643505752902343L ^ var2);
      var10002[3] = b<"m">(13279, 4898375391671145901L ^ var2);
      var10002[4] = b<"m">(13279, 4898375391671145901L ^ var2);
      var10002[5] = b<"m">(18062, 4513908159800615155L ^ var2);
      var10002[b<"m">(12979, 927130997504627911L ^ var2)] = b<"m">(31670, 7985349830680288727L ^ var2);
      var10002[b<"m">(10932, 6501671934097214673L ^ var2)] = b<"m">(20749, 3803573308369581950L ^ var2);
      var10002[b<"m">(30850, 6765959227284332262L ^ var2)] = b<"m">(29823, 8434065875087462912L ^ var2);
      var10002[b<"m">(1956, 4258903931002642900L ^ var2)] = b<"m">(17973, 7339913947346083932L ^ var2);
      var10002[b<"m">(5960, 1109440848099897663L ^ var2)] = b<"m">(25473, 5190154137341363691L ^ var2);
      this(var1, N9.N(var10002));
   }

   public Aa(xr var1, N9 var2) {
      long var3 = a ^ 117171373745009L;
      super(var1, var2);
      int[] var10003 = new int[b<"m">(5960, 1109493210692410188L ^ var3)];
      var10003[0] = b<"m">(1677, 3635713295737965199L ^ var3);
      var10003[1] = b<"m">(25473, 5190135859601190808L ^ var3);
      var10003[2] = b<"m">(17531, 6956265343250335858L ^ var3);
      var10003[3] = b<"m">(26406, 5661625635173509950L ^ var3);
      var10003[4] = b<"m">(27835, 1998660408096923828L ^ var3);
      var10003[5] = b<"m">(7020, 3656557901378574201L ^ var3);
      var10003[b<"m">(12979, 927147899782856372L ^ var3)] = b<"m">(20749, 3803625670971268365L ^ var3);
      var10003[b<"m">(10932, 6501689940239705762L ^ var3)] = b<"m">(21622, 4560725318222354541L ^ var3);
      var10003[b<"m">(30850, 6766012689396610197L ^ var3)] = b<"m">(14577, 7576922125494023394L ^ var3);
      var10003[b<"m">(1956, 4258885924850977703L ^ var3)] = b<"m">(31032, 586589572606145845L ^ var3);
      this.z = new bN(N9.N(var10003)).N(1.0).j(0.0).B(100.0).F(60.0);
      this.k = new bN(
            N9.N(
               new int[]{
                  b<"m">(29459, 92385038341390101L ^ var3),
                  b<"m">(25473, 5190135859601190808L ^ var3),
                  b<"m">(18660, 5545065840018785525L ^ var3),
                  b<"m">(20749, 3803625670971268365L ^ var3),
                  b<"m">(9710, 1905650141480511972L ^ var3)
               }
            )
         )
         .N(1.0)
         .j(0.0)
         .B(100.0)
         .F(35.0);
      this.o = new bN(
            N9.N(
               new int[]{
                  b<"m">(27187, 3427443173487322683L ^ var3),
                  b<"m">(26406, 5661625635173509950L ^ var3),
                  b<"m">(14577, 7576922125494023394L ^ var3),
                  b<"m">(13279, 4898428583268646878L ^ var3),
                  b<"m">(20749, 3803625670971268365L ^ var3)
               }
            )
         )
         .N(1.0)
         .j(0.0)
         .B(100.0)
         .F(0.0);
      var10003 = new int[b<"m">(5960, 1109493210692410188L ^ var3)];
      var10003[0] = b<"m">(29459, 92385038341390101L ^ var3);
      var10003[1] = b<"m">(21622, 4560725318222354541L ^ var3);
      var10003[2] = b<"m">(13279, 4898428583268646878L ^ var3);
      var10003[3] = b<"m">(18660, 5545065840018785525L ^ var3);
      var10003[4] = b<"m">(25473, 5190135859601190808L ^ var3);
      var10003[5] = b<"m">(26406, 5661625635173509950L ^ var3);
      var10003[b<"m">(12979, 927147899782856372L ^ var3)] = b<"m">(13279, 4898428583268646878L ^ var3);
      var10003[b<"m">(10932, 6501689940239705762L ^ var3)] = b<"m">(21622, 4560725318222354541L ^ var3);
      var10003[b<"m">(30850, 6766012689396610197L ^ var3)] = b<"m">(14577, 7576922125494023394L ^ var3);
      var10003[b<"m">(1956, 4258885924850977703L ^ var3)] = b<"m">(31032, 586589572606145845L ^ var3);
      this.p = new bN(N9.N(var10003)).N(1.0).j(0.0).B(100.0).F(40.0);
      this.A = new bN(
            N9.N(
               new int[]{
                  b<"m">(31670, 7985332923033630628L ^ var3),
                  b<"m">(18660, 5545065840018785525L ^ var3),
                  b<"m">(17973, 7339931124559612463L ^ var3),
                  b<"m">(27835, 1998660408096923828L ^ var3),
                  b<"m">(29823, 8434083882304747635L ^ var3)
               }
            )
         )
         .N(1.0)
         .j(0.0)
         .B(100.0)
         .F(40.0);
      this.U = new bN(
            N9.N(
               new int[]{
                  b<"m">(10341, 5369101576072914037L ^ var3),
                  b<"m">(8042, 1314690552877437807L ^ var3),
                  b<"m">(26406, 5661625635173509950L ^ var3),
                  b<"m">(5239, 2929743795630004323L ^ var3),
                  b<"m">(25473, 5190135859601190808L ^ var3)
               }
            )
         )
         .N(1.0)
         .j(0.0)
         .B(100.0)
         .F(50.0);
      this.d = new F6();
      AY[] var10001 = new AY[b<"m">(12979, 927147899782856372L ^ var3)];
      var10001[0] = this.z;
      var10001[1] = this.k;
      var10001[2] = this.o;
      var10001[3] = this.p;
      var10001[4] = this.A;
      var10001[5] = this.U;
      this.u(var10001);
   }

   public F6 H() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Aa.a J
      // 03: ldc2_w 91059674139041
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 9052817057201752181
      // 0b: lload 1
      // 0c: invokedynamic G (JJ)[La/AY; bsm=a/Aa.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: getfield a/Aa.d La/F6;
      // 16: aload 0
      // 17: getfield a/Aa.z La/bN;
      // 1a: invokevirtual a/bN.O ()F
      // 1d: ldc 0.01
      // 1f: fmul
      // 20: invokevirtual a/F6.m (F)La/F6;
      // 23: aload 0
      // 24: getfield a/Aa.k La/bN;
      // 27: invokevirtual a/bN.O ()F
      // 2a: ldc 100.0
      // 2c: fdiv
      // 2d: invokevirtual a/F6.K (F)La/F6;
      // 30: fconst_1
      // 31: aload 0
      // 32: getfield a/Aa.U La/bN;
      // 35: invokevirtual a/bN.O ()F
      // 38: ldc 0.03
      // 3a: fmul
      // 3b: fadd
      // 3c: aload 3
      // 3d: ifnonnull 91
      // 40: invokevirtual a/F6.t (F)La/F6;
      // 43: aload 0
      // 44: getfield a/Aa.p La/bN;
      // 47: invokevirtual a/bN.O ()F
      // 4a: ldc 0.01
      // 4c: fmul
      // 4d: invokevirtual a/F6.V (F)La/F6;
      // 50: aload 0
      // 51: getfield a/Aa.A La/bN;
      // 54: invokevirtual a/bN.O ()F
      // 57: ldc 0.01
      // 59: fmul
      // 5a: invokevirtual a/F6.I (F)La/F6;
      // 5d: aload 0
      // 5e: getfield a/Aa.o La/bN;
      // 61: invokevirtual a/bN.O ()F
      // 64: invokestatic a/F6.i (F)F
      // 67: invokevirtual a/F6.k (F)La/F6;
      // 6a: aload 0
      // 6b: getfield a/Aa.o La/bN;
      // 6e: invokevirtual a/bN.O ()F
      // 71: fconst_0
      // 72: fcmpl
      // 73: ifle 94
      // 76: goto 83
      // 79: ldc2_w 9053029642790631533
      // 7c: lload 1
      // 7d: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Aa.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: athrow
      // 83: fconst_1
      // 84: goto 91
      // 87: ldc2_w 9053029642790631533
      // 8a: lload 1
      // 8b: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Aa.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: athrow
      // 91: goto 95
      // 94: fconst_0
      // 95: invokevirtual a/F6.x (F)La/F6;
      // 98: areturn
      // try (8 -> 55): 56 a/Pl
      // try (31 -> 61): 62 a/Pl
   }

   @Generated
   public bN d() {
      return this.z;
   }

   @Generated
   public bN l() {
      return this.k;
   }

   @Generated
   public bN h() {
      return this.o;
   }

   @Generated
   public bN v() {
      return this.p;
   }

   @Generated
   public bN m() {
      return this.A;
   }

   @Generated
   public bN E() {
      return this.U;
   }

   static {
      b();
      long var0 = a ^ 13505970625832L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[29];
      int var5 = 0;
      String var6 = "<\u008d\u0092º\u0092;V/\\PÜÔmè!n¡\u008b0¤Æpofqt¥c\u0011i\u0006l]ñÊ\u00172Pä\u0083\bZ\u0095¦ço\u001d\u0001\u000e¦êB¸ÔÏ\u0089YM7>\u0099¸3\\\u0093Vºµºüt:\u0003£Þ¨QOO1\r\u0003\u0003-ÒhRÈ\u009d>`é\u001f\u0098\"X.¨\u008b\u007fBU\u00ad¡Ùë:ñðçÒ\u009aD\u009e\u0005\u0010µ\u0011\u009aw5¾\\Ã\u001c.|¤\u0019\u0015\ra<øf\u009c\u00169£\u001bÝS§îÇ ;ì\u0096\u001c\u0087\u0087ÅH\u000fÞlî¶Ð\u001b÷³-m°G\\r±ù3{T\u001dìï\u007frçã×2f\u0080|¶\u0016öÇAîö \"\u001fï\u0004õ\u0011!G&\u00885¥ØPÅü¥-öqÙ\u0015";
      int var7 = "<\u008d\u0092º\u0092;V/\\PÜÔmè!n¡\u008b0¤Æpofqt¥c\u0011i\u0006l]ñÊ\u00172Pä\u0083\bZ\u0095¦ço\u001d\u0001\u000e¦êB¸ÔÏ\u0089YM7>\u0099¸3\\\u0093Vºµºüt:\u0003£Þ¨QOO1\r\u0003\u0003-ÒhRÈ\u009d>`é\u001f\u0098\"X.¨\u008b\u007fBU\u00ad¡Ùë:ñðçÒ\u009aD\u009e\u0005\u0010µ\u0011\u009aw5¾\\Ã\u001c.|¤\u0019\u0015\ra<øf\u009c\u00169£\u001bÝS§îÇ ;ì\u0096\u001c\u0087\u0087ÅH\u000fÞlî¶Ð\u001b÷³-m°G\\r±ù3{T\u001dìï\u007frçã×2f\u0080|¶\u0016öÇAîö \"\u001fï\u0004õ\u0011!G&\u00885¥ØPÅü¥-öqÙ\u0015"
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
                     i = var8;
                     j = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "J\u0016Áÿ<½4Fèâs=ù\u00ade\u0083";
                  var7 = "J\u0016Áÿ<½4Fèâs=ù\u00ade\u0083".length();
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

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 23410;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = j.get(var14);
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
      long var5 = i[var3];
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
      Object[] var9 = (Object[])n.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            n.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/Aa", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = j.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/Aa" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (w[var4] != null) {
         return var4;
      }

      Object var5 = v[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 39;
         case 1 -> 29;
         case 2 -> 0;
         case 3 -> 16;
         case 4 -> 49;
         case 5 -> 48;
         case 6 -> 42;
         case 7 -> 28;
         case 8 -> 8;
         case 9 -> 30;
         case 10 -> 52;
         case 11 -> 26;
         case 12 -> 25;
         case 13 -> 44;
         case 14 -> 20;
         case 15 -> 63;
         case 16 -> 13;
         case 17 -> 10;
         case 18 -> 40;
         case 19 -> 3;
         case 20 -> 53;
         case 21 -> 38;
         case 22 -> 35;
         case 23 -> 59;
         case 24 -> 5;
         case 25 -> 11;
         case 26 -> 34;
         case 27 -> 57;
         case 28 -> 50;
         case 29 -> 60;
         case 30 -> 24;
         case 31 -> 32;
         case 32 -> 43;
         case 33 -> 54;
         case 34 -> 9;
         case 35 -> 18;
         case 36 -> 61;
         case 37 -> 46;
         case 38 -> 36;
         case 39 -> 41;
         case 40 -> 2;
         case 41 -> 12;
         case 42 -> 56;
         case 43 -> 31;
         case 44 -> 14;
         case 45 -> 4;
         case 46 -> 62;
         case 47 -> 58;
         case 48 -> 45;
         case 49 -> 37;
         case 50 -> 15;
         case 51 -> 19;
         case 52 -> 17;
         case 53 -> 55;
         case 54 -> 22;
         case 55 -> 27;
         case 56 -> 6;
         case 57 -> 21;
         case 58 -> 47;
         case 59 -> 33;
         case 60 -> 51;
         case 61 -> 1;
         case 62 -> 7;
         default -> 23;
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

      w[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      v[0] = "S&d4";
      v[1] = "q\t V";
      v[2] = "G&\u007fs";
      v[3] = "e\u001d\u0012_S\"\u0005";
      v[4] = "}\u0015C\u000fa\fv\u001aR@\u0000\u0002}\u0011V\u001a";
      v[5] = "&\u0005{!*X|\u0010)x[}\u001f[j*7I`\u0019m e6";
      v[6] = "38\u0013G\"rc'F|,\u00187c\u0014G.%6%\u0019\u0016E!52E\u0017x s?\u0014|";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = v[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(w[var4], false, Aa.class.getClassLoader());
            v[var4] = var5;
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
      Object var5 = v[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = w[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            v[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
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
            var12 = j(322883467556606L, 0L);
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
      Object var5 = v[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = w[var4];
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
            v[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(322883467556606L, 0L);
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
            var23 = j(322883467556606L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 225 && var8 != 'S' && var8 != 'K' && var8 != 'M') {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)v[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'o') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'G') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)v[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 225) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'S') {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Aa" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
