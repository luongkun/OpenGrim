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

public class OQ extends OB {
   private static final IO n5;
   public final MY nm;
   public final Mk nx;
   private final kp na;
   private final gP nN;
   private @Nullable Po nK;
   private @Nullable a1 np;
   private @Nullable Is nY;
   private float nj;
   private float nk;
   private static final long ab = odd.XF(MethodHandles.lookup().lookupClass());
   private static final long[] bb;
   private static final ConcurrentMap db;
   private static final Map eb = new HashMap(13);
   private static final Object[] gb = new Object[13];
   private static final String[] ib = new String[13];

   public OQ() {
      long var1 = ab ^ 110777285922028L;
      d<"µ">(1067042332891706581L, var1);
      super();
      this.nm = new MY(this, b<"m">(4635, 4812647754344432434L ^ var1), Kw.e);

      try {
         this.nx = new Mk(this, 1.0F, Kw.H);
         this.na = new kp(b<"m">(4635, 4812647754344432434L ^ var1));
         this.nN = new gP();
         this.nj = Float.NaN;
         if (!d<"µ">(1066978653647141300L, var1)) {
            d<"µ">(new int[5], 1066916205156501109L, var1);
         }
      } catch (Pl var4) {
         throw d<"µ">(var4, 1067111361513499917L, var1);
      }
   }

   @Override
   protected void l(MQ var1, long var2, Po var4) {
      long var5 = ab ^ 110289761203682L;
      this.nK = var4;
      this.np = var4.Y(tG.Z, 14.0F, fQ.I, false, b<"m">(7102, 1428846856873849752L ^ var5));
      this.nY = null;
      this.h();
   }

   @Override
   protected void I(float param1, float param2, float param3, float param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/OQ.ab J
      // 03: ldc2_w 50968572936244
      // 06: lxor
      // 07: lstore 5
      // 09: ldc2_w -9072871149398263795
      // 0c: lload 5
      // 0e: invokedynamic µ (JJ)[I bsm=a/OQ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 7
      // 15: aload 7
      // 17: aload 0
      // 18: getfield a/OQ.np La/a1;
      // 1b: astore 8
      // 1d: ifnonnull ac
      // 20: aload 8
      // 22: ifnonnull 50
      // 25: goto 33
      // 28: ldc2_w -9072661177198042667
      // 2b: lload 5
      // 2d: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/OQ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: aload 0
      // 34: fconst_0
      // 35: fload 1
      // 36: fload 2
      // 37: invokestatic java/lang/Math.clamp (FFF)F
      // 3a: fconst_0
      // 3b: fload 3
      // 3c: fload 4
      // 3e: invokestatic java/lang/Math.clamp (FFF)F
      // 41: invokevirtual a/OQ.I (FF)V
      // 44: return
      // 45: ldc2_w -9072661177198042667
      // 48: lload 5
      // 4a: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/OQ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: aload 0
      // 51: getfield a/OQ.na La/kp;
      // 54: aload 0
      // 55: getfield a/OQ.nm La/MY;
      // 58: invokevirtual a/MY.E ()Ljava/lang/CharSequence;
      // 5b: invokevirtual a/kp.F (Ljava/lang/CharSequence;)V
      // 5e: aload 0
      // 5f: getfield a/OQ.nN La/gP;
      // 62: aload 0
      // 63: getfield a/OQ.na La/kp;
      // 66: aload 8
      // 68: ldc Infinity
      // 6a: invokevirtual a/gP.b (La/kp;La/a1;F)Z
      // 6d: pop
      // 6e: aload 0
      // 6f: aload 0
      // 70: getfield a/OQ.nN La/gP;
      // 73: invokevirtual a/gP.i ()F
      // 76: aload 0
      // 77: getfield a/OQ.nN La/gP;
      // 7a: invokevirtual a/gP.I ()I
      // 7d: i2f
      // 7e: fdiv
      // 7f: aload 0
      // 80: getfield a/OQ.nN La/gP;
      // 83: invokevirtual a/gP.B ()F
      // 86: fsub
      // 87: putfield a/OQ.nk F
      // 8a: aload 0
      // 8b: aload 0
      // 8c: getfield a/OQ.nN La/gP;
      // 8f: invokevirtual a/gP.o ()F
      // 92: fload 1
      // 93: fload 2
      // 94: invokestatic java/lang/Math.clamp (FFF)F
      // 97: aload 0
      // 98: getfield a/OQ.nN La/gP;
      // 9b: invokevirtual a/gP.B ()F
      // 9e: aload 0
      // 9f: getfield a/OQ.nk F
      // a2: fsub
      // a3: fload 3
      // a4: fload 4
      // a6: invokestatic java/lang/Math.clamp (FFF)F
      // a9: invokevirtual a/OQ.I (FF)V
      // ac: return
      // try (12 -> 15): 16 a/Pl
      // try (13 -> 31): 31 a/Pl
   }

   @Override
   protected int W() {
      return 0;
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
      // 00: getstatic a/OQ.ab J
      // 03: ldc2_w 11692882617301
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -6775794028793570324
      // 0b: lload 2
      // 0c: invokedynamic µ (JJ)[I bsm=a/OQ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/OQ.nK La/Po;
      // 15: astore 5
      // 17: astore 4
      // 19: aload 5
      // 1b: ifnull 47
      // 1e: aload 0
      // 1f: aload 4
      // 21: ifnonnull 53
      // 24: goto 31
      // 27: ldc2_w -6776146937573801420
      // 2a: lload 2
      // 2b: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/OQ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: athrow
      // 31: getfield a/OQ.nN La/gP;
      // 34: invokevirtual a/gP.z ()I
      // 37: ifne 52
      // 3a: goto 47
      // 3d: ldc2_w -6776146937573801420
      // 40: lload 2
      // 41: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/OQ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: return
      // 48: ldc2_w -6776146937573801420
      // 4b: lload 2
      // 4c: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/OQ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: aload 0
      // 53: getfield a/OQ.nx La/Mk;
      // 56: invokevirtual a/Mk.V ()F
      // 59: fstore 6
      // 5b: aload 4
      // 5d: fload 6
      // 5f: fconst_0
      // 60: fconst_1
      // 61: invokestatic java/lang/Math.clamp (FFF)F
      // 64: fstore 7
      // 66: ifnonnull cc
      // 69: aload 0
      // 6a: getfield a/OQ.nY La/Is;
      // 6d: ifnull a6
      // 70: goto 7d
      // 73: ldc2_w -6776146937573801420
      // 76: lload 2
      // 77: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/OQ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: athrow
      // 7d: aload 0
      // 7e: aload 4
      // 80: ifnonnull cd
      // 83: goto 90
      // 86: ldc2_w -6776146937573801420
      // 89: lload 2
      // 8a: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/OQ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: athrow
      // 90: getfield a/OQ.nj F
      // 93: fload 7
      // 95: fcmpl
      // 96: ifeq d2
      // 99: goto a6
      // 9c: ldc2_w -6776146937573801420
      // 9f: lload 2
      // a0: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/OQ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: athrow
      // a6: aload 0
      // a7: aload 5
      // a9: aload 5
      // ab: getstatic a/OQ.n5 La/IO;
      // ae: invokevirtual a/Po.A (La/IO;)La/pD;
      // b1: fload 7
      // b3: f2d
      // b4: invokeinterface a/pD.c (D)La/pD; 3
      // b9: invokevirtual a/Po.q (La/pD;)La/Is;
      // bc: putfield a/OQ.nY La/Is;
      // bf: goto cc
      // c2: ldc2_w -6776146937573801420
      // c5: lload 2
      // c6: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/OQ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cb: athrow
      // cc: aload 0
      // cd: fload 7
      // cf: putfield a/OQ.nj F
      // d2: aload 1
      // d3: aload 0
      // d4: getfield a/OQ.nN La/gP;
      // d7: ldc 20.0
      // d9: fconst_1
      // da: fload 6
      // dc: fsub
      // dd: fmul
      // de: aload 0
      // df: getfield a/OQ.nk F
      // e2: fneg
      // e3: aload 0
      // e4: getfield a/OQ.nY La/Is;
      // e7: invokeinterface a/KN.T (La/gP;FFLa/Is;)V 5
      // ec: return
      // try (11 -> 16): 17 a/Pl
      // try (13 -> 24): 25 a/Pl
      // try (21 -> 30): 30 a/Pl
      // try (44 -> 48): 49 a/Pl
      // try (45 -> 56): 57 a/Pl
      // try (53 -> 65): 66 a/Pl
      // try (61 -> 80): 81 a/Pl
   }

   static {
      c();
      long var0 = ab ^ 15981414892494L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[2];
      int var5 = 0;
      String var6 = "\u0000¶\u0014yúõ\u0085\u0004\u0083\u008dhõÑ¬v\u0087";
      int var7 = "\u0000¶\u0014yúõ\u0085\u0004\u0083\u008dhõÑ¬v\u0087".length();
      byte var4 = 0;

      do {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         var10001 = var5++;
         long var10 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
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
         long var10004 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var14 = -1;
         var8[var10001] = var10004;
      } while (var4 < var7);

      bb = var8;
      db = new ConcurrentHashMap();
      n5 = new IO(c1.n, 1.0F);
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 8164;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = db.get(var14);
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
      Object[] var9 = (Object[])eb.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            eb.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/OQ", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = db.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int b(int var0, long var1, int var3, int var4, long var5) {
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
      var1.setTarget(MethodHandles.insertArguments("b", 0, var4, var5, var7));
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
         throw new RuntimeException("a/OQ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (ib[var4] != null) {
         return var4;
      }

      Object var5 = gb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 4;
         case 1 -> 40;
         case 2 -> 61;
         case 3 -> 54;
         case 4 -> 33;
         case 5 -> 49;
         case 6 -> 12;
         case 7 -> 51;
         case 8 -> 43;
         case 9 -> 21;
         case 10 -> 39;
         case 11 -> 56;
         case 12 -> 48;
         case 13 -> 59;
         case 14 -> 36;
         case 15 -> 60;
         case 16 -> 29;
         case 17 -> 58;
         case 18 -> 14;
         case 19 -> 10;
         case 20 -> 30;
         case 21 -> 13;
         case 22 -> 6;
         case 23 -> 19;
         case 24 -> 57;
         case 25 -> 8;
         case 26 -> 20;
         case 27 -> 24;
         case 28 -> 2;
         case 29 -> 16;
         case 30 -> 53;
         case 31 -> 1;
         case 32 -> 35;
         case 33 -> 47;
         case 34 -> 7;
         case 35 -> 55;
         case 36 -> 17;
         case 37 -> 9;
         case 38 -> 50;
         case 39 -> 3;
         case 40 -> 52;
         case 41 -> 41;
         case 42 -> 26;
         case 43 -> 23;
         case 44 -> 42;
         case 45 -> 44;
         case 46 -> 0;
         case 47 -> 15;
         case 48 -> 11;
         case 49 -> 46;
         case 50 -> 37;
         case 51 -> 18;
         case 52 -> 63;
         case 53 -> 34;
         case 54 -> 38;
         case 55 -> 5;
         case 56 -> 28;
         case 57 -> 31;
         case 58 -> 62;
         case 59 -> 25;
         case 60 -> 27;
         case 61 -> 45;
         case 62 -> 22;
         default -> 32;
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

      ib[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      gb[0] = "+wm\u0016\u0001";
      gb[1] = "\u0015b";
      gb[2] = void.class;
      ib[2] = "java/lang/Void";
      gb[3] = "kj2\u001b";
      gb[4] = boolean.class;
      ib[4] = "java/lang/Boolean";
      gb[5] = "^\u0005";
      gb[6] = "h;,7";
      gb[7] = "|,G\u0019";
      gb[8] = "=+,\n\u0001m6$=E`c=/9\u001f";
      gb[9] = "\\&v%\u0000JI(}X.)\u000b&z4\u0014\u0010H!g5q\u0010U<cd\f\u0018Qh{X";
      gb[10] = "\u000fd.\u0014r*Tu-PJ\r51k\u000b0$Vr8\t5D";
      gb[11] = "}61.'hh8:S\u001d\u000b*6=?32i1 >V";
      gb[12] = "hZx\u000e\u0010y%JkK+|T\u0006:\t\u0012h.Y=\u0013@\u0015i\u0007}KVo6\u0000g\u0019+";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = gb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(ib[var4], false, OQ.class.getClassLoader());
            gb[var4] = var5;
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
      Object var5 = gb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = ib[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            gb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  gb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(566097826535813L, 0L);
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
      Object var5 = gb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = ib[var4];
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
            gb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(566097826535813L, 0L);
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
                  gb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(566097826535813L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 251 && var8 != 203 && var8 != 204 && var8 != 220) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)gb[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 214) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 181) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)gb[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 251) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 203) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 204) {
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
         throw new RuntimeException("a/OQ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
