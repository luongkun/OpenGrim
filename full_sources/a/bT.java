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
import java.util.Iterator;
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

public class bT {
   private static final int A;
   private final C0D y;
   private int[] g;
   private i3 n;
   private CPq G;
   private Ey a;
   private int F;
   private boolean w;
   private double m;
   private double W;
   private double K;
   private double r;
   private double j;
   private double b;
   private static AY[] B;
   private static final long c = odd.YO(MethodHandles.lookup().lookupClass());
   private static final long[] d;
   private static final ConcurrentMap e;
   private static final Map f = new HashMap(13);
   private static final Object[] h = new Object[29];
   private static final String[] i = new String[29];

   bT(C0D var1, long var2) {
      var2 = c ^ var2;
      super();
      this.g = new int[a<"o">(31868, 7036815106452862738L ^ var2)];
      this.y = var1;
   }

   public void r(Cut var1, od var2) {
      long var3 = c ^ 41207131396604L;
      long var5 = var3 ^ 117991287048057L;
      b<"G">(this.y, new Object[]{this, var1, var5, var2, b<"ø">(-4936538150436633242L, var3)}, -4936135324827286828L, var3);
   }

   public void f(Cut var1, od var2, CFo var3) {
      long var4 = c ^ 48032640929928L;
      long var6 = var4 ^ 111715524906509L;
      b<"G">(this.y, new Object[]{this, var1, var6, var2, var3}, 8217765050463832992L, var4);
   }

   public void P(CJ5 var1, double var2, double var4, double var6, od var8) {
      long var9 = c ^ 83674953581455L;
      long var11 = var9 ^ 130569514333017L;
      C0D var10000 = this.y;
      Object[] var10010 = new Object[]{null, null, null, null, null, var8, var11, b<"ø">(-2229688817982316779L, var9)};
      var10010[4] = var6;
      var10010[3] = var4;
      var10010[2] = var2;
      var10010[1] = var1;
      var10010[0] = this;
      b<"G">(var10000, var10010, -2230052754563754666L, var9);
   }

   public void X(List<Cut> var1, od var2) {
      long var3 = c ^ 62808167513288L;
      long var5 = var3 ^ 131022778720845L;
      AY[] var10000 = b<"À">(2182412413972250327L, var3);
      Iterator var8 = var1.iterator();
      AY[] var7 = var10000;

      while (var8.hasNext()) {
         Cut var9 = (Cut)var8.next();
         b<"G">(this.y, new Object[]{this, var9, var5, var2, b<"ø">(2182549070464229458L, var3)}, 2182925816013727712L, var3);
         if (var7 != null) {
            break;
         }
      }
   }

   void U(Object[] var1) {
      long var4 = (Long)var1[1];
      CPq var2 = (CPq)var1[2];
      var4 = c ^ var4;
      this.n = (i3)var1[0];
      this.G = var2;
      b<"À">(7062308262370771612L, var4);
      this.a = (Ey)var1[3];
      this.F = a<"o">(16117, 8562785977057526753L ^ var4);
      this.w = (boolean)a<"o">(16117, 8562785977057526753L ^ var4);
      fV var8 = b<"G">(var2, 7062252256467827479L, var4);

      try {
         this.m = b<"G">(var8, 7062360125171231249L, var4) * 0.5 + b<"G">(var8, 7061862196828213058L, var4) * 0.5;
         this.W = b<"G">(var8, 7063775594497362532L, var4) * 0.5 + b<"G">(var8, 7061695381782428069L, var4) * 0.5;
         this.K = b<"G">(var8, 7062022478848374870L, var4) * 0.5 + b<"G">(var8, 7062607245364921702L, var4) * 0.5;
         this.r = b<"G">(var8, 7061862196828213058L, var4) * 0.5 - b<"G">(var8, 7062360125171231249L, var4) * 0.5;
         this.j = b<"G">(var8, 7061695381782428069L, var4) * 0.5 - b<"G">(var8, 7063775594497362532L, var4) * 0.5;
         this.b = b<"G">(var8, 7062607245364921702L, var4) * 0.5 - b<"G">(var8, 7062022478848374870L, var4) * 0.5;
         if (!b<"À">(7062125889733718137L, var4)) {
            b<"À">(new AY[2], 7061787133132104325L, var4);
         }
      } catch (Pl var9) {
         throw b<"À">(var9, 7062152200429852726L, var4);
      }
   }

   void d(Object[] param1) {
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
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 2
      // 0d: aaload
      // 0e: checkcast java/lang/Boolean
      // 11: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 14: istore 2
      // 15: dup
      // 16: bipush 1
      // 17: aaload
      // 18: checkcast java/lang/Integer
      // 1b: invokevirtual java/lang/Integer.intValue ()I
      // 1e: istore 5
      // 20: pop
      // 21: getstatic a/bT.c J
      // 24: lload 3
      // 25: lxor
      // 26: lstore 3
      // 27: ldc2_w -3555196741848584649
      // 2a: lload 3
      // 2b: invokedynamic À (JJ)[La/AY; bsm=a/bT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: astore 6
      // 32: aload 0
      // 33: aload 6
      // 35: ifnonnull 81
      // 38: getfield a/bT.F I
      // 3b: aload 0
      // 3c: getfield a/bT.g [I
      // 3f: arraylength
      // 40: if_icmpne 6e
      // 43: goto 50
      // 46: ldc2_w -3554762228592085859
      // 49: lload 3
      // 4a: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/bT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: aload 0
      // 51: aload 0
      // 52: getfield a/bT.g [I
      // 55: aload 0
      // 56: getfield a/bT.F I
      // 59: bipush 2
      // 5a: imul
      // 5b: invokestatic java/util/Arrays.copyOf ([II)[I
      // 5e: putfield a/bT.g [I
      // 61: goto 6e
      // 64: ldc2_w -3554762228592085859
      // 67: lload 3
      // 68: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/bT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: aload 0
      // 6f: getfield a/bT.g [I
      // 72: aload 0
      // 73: dup
      // 74: getfield a/bT.F I
      // 77: dup_x1
      // 78: bipush 1
      // 79: iadd
      // 7a: putfield a/bT.F I
      // 7d: iload 5
      // 7f: iastore
      // 80: aload 0
      // 81: dup
      // 82: getfield a/bT.w Z
      // 85: iload 2
      // 86: ior
      // 87: putfield a/bT.w Z
      // 8a: return
      // try (28 -> 36): 37 a/Pl
      // try (31 -> 50): 51 a/Pl
   }

   void E(Object[] param1) {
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
      // 04: checkcast a/bT
      // 07: astore 2
      // 08: dup
      // 09: bipush 1
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 3
      // 12: pop
      // 13: getstatic a/bT.c J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: ldc2_w 6314904006678067005
      // 1c: lload 3
      // 1d: invokedynamic À (JJ)[La/AY; bsm=a/bT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: astore 5
      // 24: aload 5
      // 26: aload 0
      // 27: getfield a/bT.F I
      // 2a: aload 2
      // 2b: getfield a/bT.F I
      // 2e: iadd
      // 2f: istore 6
      // 31: ifnonnull 96
      // 34: iload 6
      // 36: aload 0
      // 37: getfield a/bT.g [I
      // 3a: arraylength
      // 3b: if_icmple 6f
      // 3e: goto 4b
      // 41: ldc2_w 6314220728909262231
      // 44: lload 3
      // 45: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/bT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: aload 0
      // 4c: aload 0
      // 4d: getfield a/bT.g [I
      // 50: iload 6
      // 52: aload 0
      // 53: getfield a/bT.g [I
      // 56: arraylength
      // 57: bipush 2
      // 58: imul
      // 59: invokestatic java/lang/Math.max (II)I
      // 5c: invokestatic java/util/Arrays.copyOf ([II)[I
      // 5f: putfield a/bT.g [I
      // 62: goto 6f
      // 65: ldc2_w 6314220728909262231
      // 68: lload 3
      // 69: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/bT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: aload 2
      // 70: getfield a/bT.g [I
      // 73: bipush 0
      // 74: aload 0
      // 75: getfield a/bT.g [I
      // 78: aload 0
      // 79: getfield a/bT.F I
      // 7c: aload 2
      // 7d: getfield a/bT.F I
      // 80: invokestatic java/lang/System.arraycopy (Ljava/lang/Object;ILjava/lang/Object;II)V
      // 83: aload 0
      // 84: iload 6
      // 86: putfield a/bT.F I
      // 89: aload 0
      // 8a: dup
      // 8b: getfield a/bT.w Z
      // 8e: aload 2
      // 8f: getfield a/bT.w Z
      // 92: ior
      // 93: putfield a/bT.w Z
      // 96: return
      // try (28 -> 34): 35 a/Pl
      // try (29 -> 51): 52 a/Pl
   }

   i3 Y(Object[] var1) {
      return this.n;
   }

   CPq C(Object[] var1) {
      return this.G;
   }

   Ey v(Object[] var1) {
      return this.a;
   }

   int[] F(Object[] var1) {
      return this.g;
   }

   int O(Object[] var1) {
      return this.F;
   }

   boolean p(Object[] var1) {
      return this.w;
   }

   double i(Object[] var1) {
      return this.m;
   }

   double e(Object[] var1) {
      return this.W;
   }

   double F(Object[] var1) {
      return this.K;
   }

   double w(Object[] var1) {
      return this.r;
   }

   double y(Object[] var1) {
      return this.j;
   }

   double b(Object[] var1) {
      return this.b;
   }

   public static void M(AY[] var0) {
      B = var0;
   }

   public static AY[] m() {
      return B;
   }

   static {
      long var11 = c ^ 9048429501811L;
      a();
      b<"À">(null, 9219035200605945717L, var11);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[3];
      int var3 = 0;
      String var4 = "K\u00987åóø#ò\u0010Ù\u00adæ\u008e\"\u00038k¬çóYkÄ\u0081";
      int var5 = "K\u00987åóø#ò\u0010Ù\u00adæ\u008e\"\u00038k¬çóYkÄ\u0081".length();
      byte var2 = 0;

      do {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         var10001 = var3++;
         long var8 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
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
         long var10004 = (var10[0] & 255L) << 56
            | (var10[1] & 255L) << 48
            | (var10[2] & 255L) << 40
            | (var10[3] & 255L) << 32
            | (var10[4] & 255L) << 24
            | (var10[5] & 255L) << 16
            | (var10[6] & 255L) << 8
            | var10[7] & 255L;
         byte var14 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      d = var6;
      e = new ConcurrentHashMap();
      A = a<"o">(2500, var11 ^ 3844912505422407970L);
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 7954;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = e.get(var14);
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
      Object[] var9 = (Object[])f.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            f.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/bT", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = e.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/bT" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      }

      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 5;
         case 1 -> 45;
         case 2 -> 10;
         case 3 -> 18;
         case 4 -> 11;
         case 5 -> 6;
         case 6 -> 36;
         case 7 -> 47;
         case 8 -> 60;
         case 9 -> 3;
         case 10 -> 27;
         case 11 -> 48;
         case 12 -> 56;
         case 13 -> 53;
         case 14 -> 54;
         case 15 -> 37;
         case 16 -> 15;
         case 17 -> 24;
         case 18 -> 20;
         case 19 -> 28;
         case 20 -> 17;
         case 21 -> 50;
         case 22 -> 41;
         case 23 -> 49;
         case 24 -> 14;
         case 25 -> 8;
         case 26 -> 1;
         case 27 -> 21;
         case 28 -> 42;
         case 29 -> 30;
         case 30 -> 39;
         case 31 -> 46;
         case 32 -> 57;
         case 33 -> 63;
         case 34 -> 12;
         case 35 -> 29;
         case 36 -> 32;
         case 37 -> 51;
         case 38 -> 16;
         case 39 -> 33;
         case 40 -> 61;
         case 41 -> 44;
         case 42 -> 9;
         case 43 -> 38;
         case 44 -> 13;
         case 45 -> 22;
         case 46 -> 4;
         case 47 -> 19;
         case 48 -> 25;
         case 49 -> 59;
         case 50 -> 55;
         case 51 -> 62;
         case 52 -> 0;
         case 53 -> 43;
         case 54 -> 31;
         case 55 -> 40;
         case 56 -> 7;
         case 57 -> 58;
         case 58 -> 52;
         case 59 -> 2;
         case 60 -> 23;
         case 61 -> 34;
         case 62 -> 26;
         default -> 35;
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

   private static void a() {
      h[0] = "JVp\b";
      h[1] = "&QM(";
      h[2] = "\u0017R'd8?w";
      h[3] = "\u0012_=cI";
      h[4] = "p\"P\u0012t(\u0005\u0002[\u001degd\fP\u0016a=\u0010";
      h[5] = void.class;
      i[5] = "java/lang/Void";
      h[6] = "`\u0006d]\b";
      h[7] = "\u0003'\u001dd2+c";
      h[8] = "]Dt~L?(d\u007fq]pIjtzY*=";
      h[9] = "O\u0004|\u0003";
      h[10] = double.class;
      i[10] = "java/lang/Double";
      h[11] = "\u0016X5\u0016";
      h[12] = boolean.class;
      i[12] = "java/lang/Boolean";
      h[13] = "\u000fZTS!";
      h[14] = "nZflp`eUw#\u0011nn^sy";
      h[15] = "^\u00058Q\"\fZ\u001b;UX*\u0000dxJ?P\u001a\u001f}O)\u000b`";
      h[16] = ">`Y\u0001?l<,\tHPa\u0004m\u0000\u00165ca!\u000b\u00136\u001c?3\u0018\u0001,!tl\u001f\u0011P";
      h[17] = "W*n0P`S4m4*F&K.+M<\u00130+.[gi";
      h[18] = "\u0006jT\u0007ik\u0002tW\u0003\u0013MD\u000b\u0014\u001ct7Bp\u0011\u0019bl8";
      h[19] = "\u001a;\u0010`X\u000fFg\u0003_%`JoX#\u001a\u0001Hd\u0017n`[\u0014%\u0018#]\u0010K\"\b_";
      h[20] = "5~0|bB1`3x\u0018dd\u001fpg\u007f\u001eqdubiE\u000b";
      h[21] = "\u0010?0$05\u0012s`m_\u001d*2i3::O~b69E\u0011lq$#xZ3v4_";
      h[22] = "/=H\\grsa[c6\u001d{2\fYdd.5\\Y_$)e\nX&q.5\nc";
      h[23] = "t\u001c\u0002\r0j!\u0017JN\n\u001aKUVYu=v\u0014S\u0006pS";
      h[24] = "P&\\\u0004-\u0013\fzO;p|\u0000r\u0014Go\u001d\u0002y[\n\u0015";
      h[25] = "?7\u0018XS\"v/I\u00109D\u000eiFWF`jmXTB\u001a";
      h[26] = "\u0006\u0011M\u0007n\u001dX\u001cQ\u0001S\u0006:D\\\u001b7IS\u001aQ\u00071";
      h[27] = ";2l\u0018+2?,o\u001cQ\u0014?S,\u00036n\u007f()\u0006 5\u0005";
      h[28] = "wc\u000boA+s}\bk;\rw\u0002Kt\\w3yNqJ,I";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, bT.class.getClassLoader());
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            h[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  h[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(1035010191442482L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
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
            h[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1035010191442482L, 0L);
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
                  h[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(1035010191442482L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 249 && var8 != 251 && var8 != 248 && var8 != 203) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'G') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 192) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 249) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 251) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 248) {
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
         throw new RuntimeException("a/bT" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
