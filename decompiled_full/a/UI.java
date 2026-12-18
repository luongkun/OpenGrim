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

public abstract class UI<P extends cm> extends xr implements Zt {
   protected final bN V;
   private final int U;
   private int @Nullable [] g;
   private final De o;
   private final String K;
   private final ym<P> x;
   private boolean n;
   private boolean l;
   private @Nullable P h;
   private static String[] a;
   private static final long ab = odd.FE(MethodHandles.lookup().lookupClass());
   private static final long[] bb;
   private static final ConcurrentMap cb;
   private static final Map db = new HashMap(13);
   private static final Object[] fb = new Object[9];
   private static final String[] gb = new String[9];

   protected UI(int var1, De var2, String var3, ym<P> var4) {
      long var5 = ab ^ 63273904526450L;
      super();
      this.V = new bN(
            this,
            N9.N(
               new int[]{
                  b<"m">(13205, 8543611663005542023L ^ var5),
                  b<"m">(9436, 2627204273412862415L ^ var5),
                  b<"m">(24977, 289560689135006849L ^ var5),
                  b<"m">(31335, 8004705305092697974L ^ var5)
               }
            )
         )
         .N(1.0)
         .j(50.0)
         .B(200.0)
         .F(100.0)
         .P("%");
      this.U = var1;
      this.o = var2;
      this.K = var3;
      this.x = var4;
   }

   @Override
   public int J() {
      return this.U;
   }

   @Override
   public int[] I() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/UI.ab J
      // 03: ldc2_w 58744790485842
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -1978188199266585310
      // 0b: lload 1
      // 0c: invokedynamic e (JJ)[Ljava/lang/String; bsm=a/UI.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnull 43
      // 17: getfield a/UI.g [I
      // 1a: ifnonnull 42
      // 1d: goto 2a
      // 20: ldc2_w -1977111644194228865
      // 23: lload 1
      // 24: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/UI.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: aload 0
      // 2c: getfield a/UI.U I
      // 2f: invokestatic a/mf.E (I)[I
      // 32: putfield a/UI.g [I
      // 35: goto 42
      // 38: ldc2_w -1977111644194228865
      // 3b: lload 1
      // 3c: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/UI.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: aload 0
      // 43: getfield a/UI.g [I
      // 46: areturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 23): 24 a/Pl
   }

   @Override
   public De u() {
      return this.o;
   }

   @Override
   public boolean p() {
      return this.n;
   }

   @Override
   public void N(boolean var1) {
      this.n = var1;
   }

   public float z() {
      return this.V.O() / 100.0F;
   }

   protected static boolean v() {
      long var0 = ab ^ 82255101340523L;
      String[] var2 = e<"e">(-4272385584714066661L, var0);

      try {
         boolean var10000 = ia.N().J().G();
         if (var2 == null) {
            return var10000;
         }

         if (!var10000) {
            return true;
         }
      } catch (Pl var3) {
         throw e<"e">(var3, -4272054790709209786L, var0);
      }

      return false;
   }

   protected final @Nullable P b() {
      return this.h;
   }

   @Override
   public void X() {
   }

   public String O() {
      return this.K;
   }

   public P c(Uj var1) {
      return this.x.t(var1, this.U);
   }

   protected void J(oN var1) {
   }

   protected abstract void g(P var1, @Nullable z1 var2, boolean var3);

   protected boolean A() {
      return false;
   }

   final void t(Object[] var1) {
      oN var2 = (oN)var1[0];
      cm var3 = this.c(var2.q().e().M());
      _P.U().t(var2.q(), this.K, var2.J(), var3);
      this.h = (P)var3;
      this.J(var2);
   }

   final void p(Object @Nullable [] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/UI.ab J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -8676702056704436680
      // 15: lload 2
      // 16: invokedynamic e (JJ)[Ljava/lang/String; bsm=a/UI.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 6
      // 1d: aload 6
      // 1f: aload 0
      // 20: getfield a/UI.h La/cm;
      // 23: astore 7
      // 25: ifnull 54
      // 28: aload 7
      // 2a: ifnull e3
      // 2d: goto 3a
      // 30: ldc2_w -8676789085540395419
      // 33: lload 2
      // 34: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/UI.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aload 7
      // 3c: aload 0
      // 3d: getfield a/UI.n Z
      // 40: aload 0
      // 41: invokevirtual a/UI.z ()F
      // 44: invokevirtual a/cm.d (ZF)V
      // 47: goto 54
      // 4a: ldc2_w -8676789085540395419
      // 4d: lload 2
      // 4e: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/UI.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: aload 0
      // 55: aload 6
      // 57: ifnull c7
      // 5a: getfield a/UI.n Z
      // 5d: ifne b9
      // 60: goto 6d
      // 63: ldc2_w -8676789085540395419
      // 66: lload 2
      // 67: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/UI.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: aload 0
      // 6e: aload 6
      // 70: ifnull c7
      // 73: goto 80
      // 76: ldc2_w -8676789085540395419
      // 79: lload 2
      // 7a: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/UI.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: athrow
      // 80: getfield a/UI.l Z
      // 83: ifne b9
      // 86: goto 93
      // 89: ldc2_w -8676789085540395419
      // 8c: lload 2
      // 8d: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/UI.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: athrow
      // 93: aload 0
      // 94: aload 6
      // 96: ifnull dc
      // 99: goto a6
      // 9c: ldc2_w -8676789085540395419
      // 9f: lload 2
      // a0: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/UI.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: athrow
      // a6: invokevirtual a/UI.A ()Z
      // a9: ifeq db
      // ac: goto b9
      // af: ldc2_w -8676789085540395419
      // b2: lload 2
      // b3: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/UI.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b8: athrow
      // b9: aload 0
      // ba: goto c7
      // bd: ldc2_w -8676789085540395419
      // c0: lload 2
      // c1: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/UI.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c6: athrow
      // c7: aload 7
      // c9: aload 1
      // ca: bipush 0
      // cb: aaload
      // cc: checkcast a/z1
      // cf: aload 1
      // d0: bipush 1
      // d1: aaload
      // d2: checkcast java/lang/Boolean
      // d5: invokevirtual java/lang/Boolean.booleanValue ()Z
      // d8: invokevirtual a/UI.g (La/cm;La/z1;Z)V
      // db: aload 0
      // dc: aload 0
      // dd: getfield a/UI.n Z
      // e0: putfield a/UI.l Z
      // e3: return
      // try (20 -> 23): 24 a/Pl
      // try (21 -> 34): 35 a/Pl
      // try (39 -> 44): 45 a/Pl
      // try (42 -> 52): 53 a/Pl
      // try (49 -> 59): 60 a/Pl
      // try (57 -> 67): 68 a/Pl
      // try (64 -> 74): 75 a/Pl
      // try (72 -> 80): 81 a/Pl
   }

   public static void q(String[] var0) {
      a = var0;
   }

   public static String[] a() {
      return a;
   }

   static {
      long var11 = ab ^ 36063232706327L;
      e();
      String[] var10000 = new String[5];
      e<"e">(var10000, -6284049433267586552L, var11);
      Cipher var0;
      Cipher var14 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var14.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[4];
      int var3 = 0;
      String var4 = "°xüÛO©{\u0097Ô\u001c·o<\u0006Çw";
      int var5 = "°xüÛO©{\u0097Ô\u001c·o<\u0006Çw".length();
      byte var2 = 0;

      label23:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var15 = var6;
         var10001 = var3++;
         long var18 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var20 = -1;

         while (true) {
            long var8 = var18;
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
            long var22 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var20) {
               case 0:
                  var15[var10001] = var22;
                  if (var2 >= var5) {
                     bb = var6;
                     cb = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var15[var10001] = var22;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "Ù\u0087ñóªU\u0002³\bI²4áÙuÆ";
                  var5 = "Ù\u0087ñóªU\u0002³\bI²4áÙuÆ".length();
                  var2 = 0;
            }

            byte var17 = var2;
            var2 += 8;
            var7 = var4.substring(var17, var2).getBytes("ISO-8859-1");
            var15 = var6;
            var10001 = var3++;
            var18 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var20 = 0;
         }
      }
   }

   private static Pl b(Pl var0) {
      return var0;
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 28351;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = cb.get(var14);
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
      long var5 = bb[var3];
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
      Object[] var9 = (Object[])db.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            db.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/UI", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = cb.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/UI" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (gb[var4] != null) {
         return var4;
      }

      Object var5 = fb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 11;
         case 1 -> 26;
         case 2 -> 22;
         case 3 -> 21;
         case 4 -> 19;
         case 5 -> 17;
         case 6 -> 15;
         case 7 -> 4;
         case 8 -> 16;
         case 9 -> 57;
         case 10 -> 61;
         case 11 -> 0;
         case 12 -> 46;
         case 13 -> 36;
         case 14 -> 32;
         case 15 -> 59;
         case 16 -> 38;
         case 17 -> 7;
         case 18 -> 37;
         case 19 -> 40;
         case 20 -> 44;
         case 21 -> 35;
         case 22 -> 60;
         case 23 -> 63;
         case 24 -> 10;
         case 25 -> 2;
         case 26 -> 51;
         case 27 -> 52;
         case 28 -> 43;
         case 29 -> 33;
         case 30 -> 14;
         case 31 -> 50;
         case 32 -> 62;
         case 33 -> 28;
         case 34 -> 24;
         case 35 -> 13;
         case 36 -> 5;
         case 37 -> 56;
         case 38 -> 47;
         case 39 -> 30;
         case 40 -> 49;
         case 41 -> 31;
         case 42 -> 9;
         case 43 -> 1;
         case 44 -> 41;
         case 45 -> 29;
         case 46 -> 12;
         case 47 -> 3;
         case 48 -> 55;
         case 49 -> 48;
         case 50 -> 45;
         case 51 -> 39;
         case 52 -> 18;
         case 53 -> 34;
         case 54 -> 23;
         case 55 -> 58;
         case 56 -> 27;
         case 57 -> 20;
         case 58 -> 6;
         case 59 -> 42;
         case 60 -> 53;
         case 61 -> 8;
         case 62 -> 25;
         default -> 54;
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

      gb[var4] = new String(var13);
      return var4;
   }

   private static void e() {
      fb[0] = "v[\r/";
      fb[1] = "\u001bwRN";
      fb[2] = "b]\\S&d\u0017}W\\7+jeD[>b\u0002";
      fb[3] = "\u000b/=\u000bB<~\u000f6\u0004Ss\u0003\u0017%\u0003Z:k";
      fb[4] = void.class;
      gb[4] = "java/lang/Void";
      fb[5] = "|H\u0015\u0000\u001f/wG\u0004O~!|L\u0000\u0015";
      fb[6] = "6\u0005ZDB:8\u0006\u0007)UJ<\u000e\u0004\u0016U{kS\rC,q7\u000e\u0001QM+v\u0017_)";
      fb[7] = "WM3i\u0010<YNn\u0004\u0014L\u0019B0:@&[\u001d|\u0004\u0000*Z\u001a3nBu\u0016$";
      fb[8] = "chNSetmk\u0013>b\u0004ic\u0010\u0001r5>>\u0019T\u000b";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = fb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(gb[var4], false, UI.class.getClassLoader());
            fb[var4] = var5;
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
      Object var5 = fb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = gb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            fb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  fb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(420312791708149L, 0L);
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
      Object var5 = fb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = gb[var4];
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
            fb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(420312791708149L, 0L);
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
                  fb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(420312791708149L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 235 && var8 != 239 && var8 != 'f' && var8 != 165) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)fb[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 212) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'e') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)fb[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 235) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 239) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'f') {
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

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/UI" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
