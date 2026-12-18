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
import java.util.Objects;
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

public class Pw<M> {
   private static final String W;
   private final String N;
   private final PC<M> k;
   private final CFD<M> e;
   private final jR P;
   private final float c;
   private final boolean j;
   private boolean Z;
   private @Nullable I6 E;
   private N3<@Nullable M> R;
   private static AY[] O;
   private static final long a = odd.KL(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap d;
   private static final Map f = new HashMap(13);
   private static final long g;
   private static final Object[] h = new Object[9];
   private static final String[] i = new String[9];

   private Pw(String var1, PC<M> var2, CFD<M> var3, jR var4, float var5, boolean var6) {
      this.N = Objects.requireNonNull(var1, null);
      this.k = Objects.requireNonNull(var2, null);
      this.e = Objects.requireNonNull(var3, null);
      this.P = Objects.requireNonNull(var4, null);
      this.c = var5;
      this.j = var6;
   }

   public static Pw<Ld> L() {
      long var0 = a ^ 55594906955795L;
      return new Pw<>(a<"w">(11631, 6973401718515164452L ^ var0), Xs.G, Ld::new, jR.E, 1.0F, true);
   }

   public static <M> Pw<M> y(String param0, PC<M> param1, CFD<M> param2, float param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Pw.a J
      // 03: ldc2_w 35265815701171
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w 6492442602083947628
      // 0c: lload 4
      // 0e: invokedynamic ê (JJ)[La/AY; bsm=a/Pw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 6
      // 15: fload 3
      // 16: aload 6
      // 18: ifnull 3d
      // 1b: fconst_0
      // 1c: fcmpl
      // 1d: iflt 42
      // 20: goto 2e
      // 23: ldc2_w 6492532772883475232
      // 26: lload 4
      // 28: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: athrow
      // 2e: fload 3
      // 2f: goto 3d
      // 32: ldc2_w 6492532772883475232
      // 35: lload 4
      // 37: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: fconst_1
      // 3e: fcmpg
      // 3f: ifle 58
      // 42: new java/lang/IllegalArgumentException
      // 45: dup
      // 46: fload 3
      // 47: pop
      // 48: aconst_null
      // 49: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 4c: athrow
      // 4d: ldc2_w 6492532772883475232
      // 50: lload 4
      // 52: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: new a/Pw
      // 5b: dup
      // 5c: aload 0
      // 5d: aload 1
      // 5e: aload 2
      // 5f: getstatic a/jR.E La/jR;
      // 62: fload 3
      // 63: bipush 0
      // 64: invokespecial a/Pw.<init> (Ljava/lang/String;La/PC;La/CFD;La/jR;FZ)V
      // 67: areturn
      // try (8 -> 14): 15 java/lang/IllegalArgumentException
      // try (11 -> 20): 21 java/lang/IllegalArgumentException
      // try (25 -> 35): 35 java/lang/IllegalArgumentException
   }

   public static <M> Pw<M> Y(String var0, PC<M> var1, CFD<M> var2) {
      return new Pw<>(var0, var1, var2, jR.e, 0.5F, true);
   }

   public static <M> Pw<M> x(String var0, PC<M> var1, CFD<M> var2) {
      long var3 = a ^ 95467441157545L;
      Pw var5 = new Pw(var0, var1, var2, jR.e, 0.5F, true);
      var5.Z = (boolean)((int)g);
      return var5;
   }

   public static <M> Pw<M> O(String var0, PC<M> var1, CFD<M> var2) {
      return new Pw<>(var0, var1, var2, jR.h, 1.0F, false);
   }

   public static Pw<Ld> U(String var0) {
      return c(var0, Xs.G, Ld::new);
   }

   public static <M> Pw<M> c(String var0, PC<M> var1, CFD<M> var2) {
      return new Pw<>(var0, var1, var2, jR.e, 0.0F, false);
   }

   public Pw<M> c(I6 var1) {
      long var2 = a ^ 40199457769186L;
      AY[] var10000 = b<"ê">(4199833945176536125L, var2);
      this.E = Objects.requireNonNull(var1, null);
      AY[] var4 = var10000;
      N3 var5 = this.R;

      label20: {
         try {
            var7 = var5;
            if (var4 == null) {
               break label20;
            }

            if (var5 == null) {
               return this;
            }
         } catch (IllegalArgumentException var6) {
            throw b<"ê">(var6, 4200478243796634481L, var2);
         }

         var7 = var5;
      }

      var7.M(var1);
      return this;
   }

   public void f() {
      long var1 = a ^ 23742339901951L;
      long var3 = var1 ^ 27865487654292L;
      this.u(new Object[]{var3}).Z(_P.x().u());
   }

   public M W(long var1, mz var3) {
      long var4 = a ^ 35723373120023L;
      long var6 = var4 ^ 49192394645116L;
      return (M)this.u(new Object[]{var6}).V(var1, var3.l, var3.W, var3.T);
   }

   public void L() {
      long var1 = a ^ 79924014808796L;
      long var3 = var1 ^ 75251102821047L;
      this.u(new Object[]{var3}).o();
   }

   public void p(float var1) {
      long var2 = a ^ 9353547952498L;
      long var4 = var2 ^ 4680627610905L;
      this.u(new Object[]{var4}).S(var1);
   }

   public void l() {
      long var1 = a ^ 45107420468162L;
      long var3 = var1 ^ 41533978199977L;
      this.u(new Object[]{var3}).b(true);
   }

   public @Nullable M U(float param1, float param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Pw.a J
      // 03: ldc2_w 12508358528483
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -1060068472148639940
      // 0b: lload 3
      // 0c: invokedynamic ê (JJ)[La/AY; bsm=a/Pw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/Pw.R La/N3;
      // 15: astore 6
      // 17: astore 5
      // 19: aload 6
      // 1b: aload 5
      // 1d: ifnull 40
      // 20: ifnonnull 3e
      // 23: goto 30
      // 26: ldc2_w -1059973899008901008
      // 29: lload 3
      // 2a: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: aconst_null
      // 31: goto 4b
      // 34: ldc2_w -1059973899008901008
      // 37: lload 3
      // 38: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: aload 6
      // 40: invokestatic a/_P.x ()La/CuN;
      // 43: fload 1
      // 44: fload 2
      // 45: invokevirtual a/CuN.c (FF)La/OB;
      // 48: invokevirtual a/N3.H (La/OB;)Ljava/lang/Object;
      // 4b: areturn
      // try (11 -> 15): 16 java/lang/IllegalArgumentException
      // try (14 -> 22): 22 java/lang/IllegalArgumentException
   }

   public void A() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Pw.a J
      // 03: ldc2_w 82266967647292
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -7451591626438519069
      // 0b: lload 1
      // 0c: invokedynamic ê (JJ)[La/AY; bsm=a/Pw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 3
      // 13: aload 0
      // 14: getfield a/Pw.R La/N3;
      // 17: astore 4
      // 19: ifnull 46
      // 1c: aload 4
      // 1e: ifnull 4b
      // 21: goto 2e
      // 24: ldc2_w -7451919266266879569
      // 27: lload 1
      // 28: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: athrow
      // 2e: aload 4
      // 30: invokestatic a/_P.x ()La/CuN;
      // 33: invokevirtual a/CuN.u ()J
      // 36: invokevirtual a/N3.Z (J)V
      // 39: goto 46
      // 3c: ldc2_w -7451919266266879569
      // 3f: lload 1
      // 40: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Pw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: aload 4
      // 48: invokevirtual a/N3.o ()V
      // 4b: return
      // try (12 -> 15): 16 java/lang/IllegalArgumentException
      // try (13 -> 24): 25 java/lang/IllegalArgumentException
   }

   private N3 u(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      AY[] var10000 = b<"ê">(6082919454825486879L, var2);
      N3 var5 = this.R;
      AY[] var4 = var10000;

      try {
         if (var4 == null) {
            return var5;
         }

         if (var5 != null) {
            return var5;
         }
      } catch (IllegalArgumentException var7) {
         throw b<"ê">(var7, 6082402729348638035L, var2);
      }

      CuN var6 = _P.x();
      var6.T().K(this.k, this.e);
      var5 = _P.U().z(var6.o(), this.N, this.k.r(), this.P);
      var5.y(this.c);
      var5.U(this.j);
      var5.s(this.Z);
      var5.M(this.E);
      this.R = var5;
      return var5;
   }

   public static void k(AY[] var0) {
      O = var0;
   }

   public static AY[] M() {
      return O;
   }

   static {
      long var14 = a ^ 105453725901346L;
      a();
      AY[] var10000 = new AY[4];
      b<"ê">(var10000, -2411445332026618397L, var14);
      Cipher var5;
      Cipher var17 = var5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)(var14 << var6 * 8 >>> 56);
      }

      var17.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var12 = new String[2];
      int var10 = 0;
      String var9 = "·ø¾\u0081v\u0093Ù³<Màsqÿo¶\u008c7hÓ\"½¯e Ù\u0089ÿ\u00ada\u0084î]ù;æm\u009drõ\u0000Ê\u001e\u0004æÑ\"ªWçï\u009d¦}ø7\u0002";
      int var11 = "·ø¾\u0081v\u0093Ù³<Màsqÿo¶\u008c7hÓ\"½¯e Ù\u0089ÿ\u00ada\u0084î]ù;æm\u009drõ\u0000Ê\u001e\u0004æÑ\"ªWçï\u009d¦}ø7\u0002".length();
      char var8 = 24;
      int var7 = -1;

      while (true) {
         byte[] var13 = var5.doFinal(var9.substring(++var7, var7 + var8).getBytes("ISO-8859-1"));
         String var21 = a(var13).intern();
         byte var10001 = -1;
         var12[var10++] = var21;
         if ((var7 += var8) >= var11) {
            b = var12;
            d = new ConcurrentHashMap();
            W = a<"w">(20992, 2340716701536700539L ^ var14);
            Cipher var0;
            Cipher var18 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
            }

            var18.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long var2 = -577614278317501694L;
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
            long var24 = (var4[0] & 255L) << 56
               | (var4[1] & 255L) << 48
               | (var4[2] & 255L) << 40
               | (var4[3] & 255L) << 32
               | (var4[4] & 255L) << 24
               | (var4[5] & 255L) << 16
               | (var4[6] & 255L) << 8
               | var4[7] & 255L;
            var10001 = -1;
            g = var24;
            return;
         }

         var8 = var9.charAt(var7);
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 17650;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = d.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])f.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            f.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/Pw", var11);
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
      var10000 = d.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/Pw" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 20;
         case 1 -> 31;
         case 2 -> 10;
         case 3 -> 13;
         case 4 -> 51;
         case 5 -> 16;
         case 6 -> 8;
         case 7 -> 59;
         case 8 -> 39;
         case 9 -> 55;
         case 10 -> 41;
         case 11 -> 30;
         case 12 -> 12;
         case 13 -> 58;
         case 14 -> 17;
         case 15 -> 42;
         case 16 -> 35;
         case 17 -> 48;
         case 18 -> 4;
         case 19 -> 3;
         case 20 -> 22;
         case 21 -> 52;
         case 22 -> 47;
         case 23 -> 61;
         case 24 -> 6;
         case 25 -> 18;
         case 26 -> 34;
         case 27 -> 33;
         case 28 -> 53;
         case 29 -> 19;
         case 30 -> 45;
         case 31 -> 54;
         case 32 -> 44;
         case 33 -> 25;
         case 34 -> 27;
         case 35 -> 63;
         case 36 -> 62;
         case 37 -> 1;
         case 38 -> 5;
         case 39 -> 36;
         case 40 -> 38;
         case 41 -> 37;
         case 42 -> 0;
         case 43 -> 60;
         case 44 -> 40;
         case 45 -> 32;
         case 46 -> 11;
         case 47 -> 28;
         case 48 -> 14;
         case 49 -> 7;
         case 50 -> 15;
         case 51 -> 57;
         case 52 -> 26;
         case 53 -> 21;
         case 54 -> 24;
         case 55 -> 46;
         case 56 -> 2;
         case 57 -> 56;
         case 58 -> 49;
         case 59 -> 9;
         case 60 -> 50;
         case 61 -> 23;
         case 62 -> 43;
         default -> 29;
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
      h[0] = "H*\u0006\u0000";
      h[1] = "H!Z\"H\u0006(";
      h[2] = "Xk\u0003{\u0016\u0016Sd\u00124q\u0016^o\u0012{T;@m\u0000w]\u0014FO\ry]\nFc\u001at";
      h[3] = "?=e+\u001aS_";
      h[4] = void.class;
      i[4] = "java/lang/Void";
      h[5] = "{6Qs\u001b\u0000p9@<z\u000e{2Df";
      h[6] = "=iO|m'nt\u0019\u0019mB6xAws0ij\u0005h\u000ey`~\u001e)m qs\f\u0019";
      h[7] = "g\\\u001cpi74AJ\u0015ORlM\u0012{w 3_Vd\n";
      h[8] = "#>mC(tp#;&\"\u0011+/-\u001c1nj4$FK(r>f\\4ii7<&";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, Pw.class.getClassLoader());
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
            var12 = b(415547926769945L, 0L);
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
            var23 = b(415547926769945L, 0L);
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
            var23 = b(415547926769945L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 181 && var8 != 'B' && var8 != 164 && var8 != 209) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'x') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 234) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 181) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'B') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 164) {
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
         throw new RuntimeException("a/Pw" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
