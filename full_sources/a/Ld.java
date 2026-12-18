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

public class Ld {
   public static final int I;
   public static final int y;
   public static final int J;
   private static final float p = 0.3F;
   public final Lu e;
   public final L2<@Nullable mt> b;
   public final LA c;
   public final L2<@Nullable CJl> O;
   public final LA W;
   public final HO E;
   public final LA L;
   public final LA j;
   public final L2<@Nullable CJl> u;
   public final L2<@Nullable CJl> G;
   private @Nullable pD r;
   private @Nullable pD F;
   private static final long a = odd.IL(MethodHandles.lookup().lookupClass());
   private static final long[] d;
   private static final ConcurrentMap f;
   private static final Map g = new HashMap(13);
   private static final Object[] h = new Object[15];
   private static final String[] i = new String[15];

   public Ld(Uj param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Ld.a J
      // 03: ldc2_w 57469016145710
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: invokespecial java/lang/Object.<init> ()V
      // 0c: ldc2_w 8587321256795802794
      // 0f: lload 2
      // 10: invokedynamic Ù (JJ)[La/AY; bsm=a/Ld.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15: aload 0
      // 16: aload 1
      // 17: bipush 2
      // 18: invokevirtual a/Uj.d (I)La/Lu;
      // 1b: putfield a/Ld.e La/Lu;
      // 1e: aload 0
      // 1f: aload 1
      // 20: aconst_null
      // 21: invokevirtual a/Uj.w (Ljava/lang/Object;)La/L2;
      // 24: putfield a/Ld.b La/L2;
      // 27: aload 0
      // 28: aload 1
      // 29: sipush 8143
      // 2c: ldc2_w 5323972673922557435
      // 2f: lload 2
      // 30: lxor
      // 31: invokedynamic p (IJ)I bsm=a/Ld.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: invokevirtual a/Uj.O (I)La/LA;
      // 39: putfield a/Ld.c La/LA;
      // 3c: aload 0
      // 3d: aload 1
      // 3e: aconst_null
      // 3f: invokevirtual a/Uj.w (Ljava/lang/Object;)La/L2;
      // 42: putfield a/Ld.O La/L2;
      // 45: aload 0
      // 46: aload 1
      // 47: sipush 3103
      // 4a: ldc2_w 4066769101893170730
      // 4d: lload 2
      // 4e: lxor
      // 4f: invokedynamic p (IJ)I bsm=a/Ld.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: invokevirtual a/Uj.O (I)La/LA;
      // 57: putfield a/Ld.W La/LA;
      // 5a: astore 4
      // 5c: aload 0
      // 5d: aload 1
      // 5e: bipush 0
      // 5f: invokevirtual a/Uj.u (Z)La/HO;
      // 62: putfield a/Ld.E La/HO;
      // 65: aload 0
      // 66: aload 1
      // 67: sipush 18152
      // 6a: ldc2_w 1870466725082774750
      // 6d: lload 2
      // 6e: lxor
      // 6f: invokedynamic p (IJ)I bsm=a/Ld.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: invokevirtual a/Uj.O (I)La/LA;
      // 77: putfield a/Ld.L La/LA;
      // 7a: aload 0
      // 7b: aload 1
      // 7c: bipush 4
      // 7d: invokevirtual a/Uj.O (I)La/LA;
      // 80: putfield a/Ld.j La/LA;
      // 83: aload 0
      // 84: aload 1
      // 85: aconst_null
      // 86: invokevirtual a/Uj.w (Ljava/lang/Object;)La/L2;
      // 89: putfield a/Ld.u La/L2;
      // 8c: aload 0
      // 8d: aload 1
      // 8e: aconst_null
      // 8f: invokevirtual a/Uj.w (Ljava/lang/Object;)La/L2;
      // 92: putfield a/Ld.G La/L2;
      // 95: aload 4
      // 97: ifnonnull cb
      // 9a: ldc2_w 8587517747487996836
      // 9d: lload 2
      // 9e: invokedynamic Ù (JJ)Z bsm=a/Ld.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: ifeq c1
      // a6: goto b3
      // a9: ldc2_w 8587560907067379550
      // ac: lload 2
      // ad: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ld.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2: athrow
      // b3: bipush 0
      // b4: goto c2
      // b7: ldc2_w 8587560907067379550
      // ba: lload 2
      // bb: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ld.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c0: athrow
      // c1: bipush 1
      // c2: ldc2_w 8587255215867497749
      // c5: lload 2
      // c6: invokedynamic Ù (ZJJ)V bsm=a/Ld.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cb: return
      // try (43 -> 78): 79 a/Pl
      // try (74 -> 85): 85 a/Pl
   }

   public Ld m(mt var1) {
      this.e.r(0);
      this.b.y(var1);
      return this;
   }

   public Ld M(String var1) {
      this.e.r(1);
      this.c.M(var1);
      return this;
   }

   public Ld f(pD param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Ld.a J
      // 03: ldc2_w 122456776585658
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -5064279964252618178
      // 0b: lload 2
      // 0c: invokedynamic Ù (JJ)[La/AY; bsm=a/Ld.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 4
      // 16: ifnull 53
      // 19: getfield a/Ld.e La/Lu;
      // 1c: bipush 2
      // 1d: invokevirtual a/Lu.r (I)V
      // 20: aload 1
      // 21: aload 0
      // 22: getfield a/Ld.r La/pD;
      // 25: if_acmpeq 52
      // 28: goto 35
      // 2b: ldc2_w -5063877499836333622
      // 2e: lload 2
      // 2f: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ld.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: aload 0
      // 36: aload 1
      // 37: putfield a/Ld.r La/pD;
      // 3a: aload 0
      // 3b: getfield a/Ld.O La/L2;
      // 3e: aload 1
      // 3f: invokestatic a/CJl.B (La/pD;)La/CJl;
      // 42: invokevirtual a/L2.y (Ljava/lang/Object;)V
      // 45: goto 52
      // 48: ldc2_w -5063877499836333622
      // 4b: lload 2
      // 4c: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ld.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: aload 0
      // 53: areturn
      // try (8 -> 18): 19 a/Pl
      // try (11 -> 31): 32 a/Pl
   }

   public Ld w(String var1) {
      this.W.M(var1);
      return this;
   }

   public Ld l(String param1, String param2, pD param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Ld.a J
      // 03: ldc2_w 91184501136557
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w 1490460053033971497
      // 0c: lload 4
      // 0e: invokedynamic Ù (JJ)[La/AY; bsm=a/Ld.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: aload 0
      // 14: getfield a/Ld.E La/HO;
      // 17: bipush 1
      // 18: invokevirtual a/HO.B (Z)V
      // 1b: astore 6
      // 1d: aload 0
      // 1e: aload 6
      // 20: ifnull 7a
      // 23: getfield a/Ld.L La/LA;
      // 26: aload 1
      // 27: invokevirtual a/LA.M (Ljava/lang/CharSequence;)V
      // 2a: aload 0
      // 2b: getfield a/Ld.j La/LA;
      // 2e: aload 2
      // 2f: invokevirtual a/LA.M (Ljava/lang/CharSequence;)V
      // 32: aload 3
      // 33: aload 0
      // 34: getfield a/Ld.F La/pD;
      // 37: if_acmpeq 79
      // 3a: goto 48
      // 3d: ldc2_w 1490202810032991453
      // 40: lload 4
      // 42: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ld.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: aload 0
      // 49: aload 3
      // 4a: putfield a/Ld.F La/pD;
      // 4d: aload 0
      // 4e: getfield a/Ld.u La/L2;
      // 51: aload 3
      // 52: invokestatic a/CJl.B (La/pD;)La/CJl;
      // 55: invokevirtual a/L2.y (Ljava/lang/Object;)V
      // 58: aload 0
      // 59: getfield a/Ld.G La/L2;
      // 5c: aload 3
      // 5d: ldc2_w 0.30000001192092896
      // 60: invokeinterface a/pD.c (D)La/pD; 3
      // 65: invokestatic a/CJl.B (La/pD;)La/CJl;
      // 68: invokevirtual a/L2.y (Ljava/lang/Object;)V
      // 6b: goto 79
      // 6e: ldc2_w 1490202810032991453
      // 71: lload 4
      // 73: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ld.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: aload 0
      // 7a: ldc2_w 1490390965140243973
      // 7d: lload 4
      // 7f: invokedynamic Ù (JJ)Z bsm=a/Ld.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: ifne a3
      // 87: bipush 3
      // 88: anewarray 185
      // 8b: ldc2_w 1490269569732612766
      // 8e: lload 4
      // 90: invokedynamic Ù (Ljava/lang/Object;JJ)V bsm=a/Ld.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: goto a3
      // 98: ldc2_w 1490202810032991453
      // 9b: lload 4
      // 9d: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ld.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: athrow
      // a3: areturn
      // try (12 -> 26): 27 a/Pl
      // try (15 -> 46): 47 a/Pl
      // try (52 -> 61): 62 a/Pl
   }

   static {
      a();
      long var0 = a ^ 5470539096960L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[6];
      int var5 = 0;
      String var6 = "\u0004XB°ÊÌ\u0010/\fZæ\n+ ¿©÷«× wz\u00adð0 ,0ª°È*";
      int var7 = "\u0004XB°ÊÌ\u0010/\fZæ\n+ ¿©÷«× wz\u00adð0 ,0ª°È*".length();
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
                     d = var8;
                     f = new ConcurrentHashMap();
                     y = a<"p">(134, var0 ^ 3302314529253139999L);
                     I = a<"p">(14167, var0 ^ 5473873860781314505L);
                     J = a<"p">(17510, var0 ^ 9177247222632932089L);
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "RÔ®$ªkA¼«1À\u0006Én\t[";
                  var7 = "RÔ®$ªkA¼«1À\u0006Én\t[".length();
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 3354;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = f.get(var14);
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
      Object[] var9 = (Object[])g.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            g.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/Ld", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = f.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/Ld" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 45;
         case 1 -> 43;
         case 2 -> 6;
         case 3 -> 41;
         case 4 -> 4;
         case 5 -> 58;
         case 6 -> 20;
         case 7 -> 51;
         case 8 -> 42;
         case 9 -> 44;
         case 10 -> 27;
         case 11 -> 39;
         case 12 -> 5;
         case 13 -> 24;
         case 14 -> 10;
         case 15 -> 34;
         case 16 -> 48;
         case 17 -> 54;
         case 18 -> 35;
         case 19 -> 21;
         case 20 -> 1;
         case 21 -> 53;
         case 22 -> 60;
         case 23 -> 32;
         case 24 -> 15;
         case 25 -> 63;
         case 26 -> 16;
         case 27 -> 29;
         case 28 -> 55;
         case 29 -> 56;
         case 30 -> 46;
         case 31 -> 18;
         case 32 -> 47;
         case 33 -> 37;
         case 34 -> 0;
         case 35 -> 59;
         case 36 -> 22;
         case 37 -> 36;
         case 38 -> 49;
         case 39 -> 19;
         case 40 -> 61;
         case 41 -> 23;
         case 42 -> 50;
         case 43 -> 38;
         case 44 -> 30;
         case 45 -> 26;
         case 46 -> 28;
         case 47 -> 14;
         case 48 -> 40;
         case 49 -> 3;
         case 50 -> 52;
         case 51 -> 2;
         case 52 -> 62;
         case 53 -> 33;
         case 54 -> 57;
         case 55 -> 25;
         case 56 -> 12;
         case 57 -> 9;
         case 58 -> 31;
         case 59 -> 17;
         case 60 -> 11;
         case 61 -> 8;
         case 62 -> 13;
         default -> 7;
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
      h[0] = "8a\u0006=";
      h[1] = "\tIY\"";
      h[2] = "93W)";
      h[3] = "ur|&jr\u0015";
      h[4] = void.class;
      i[4] = "java/lang/Void";
      h[5] = "Oo6Vf\u001c/";
      h[6] = "up\u0015\u0013";
      h[7] = boolean.class;
      i[7] = "java/lang/Boolean";
      h[8] = "T!&fw _.7)\u0016.T%3s";
      h[9] = "~\u007f}&^\u00049:At9\u0003/|,l\u0003\u00005y9\u001d\u0000P|(0'\u0003Jy=A";
      h[10] = "o\u0016(4\u0019o(C*d}pVB%uDif\u0014b5\u0011\u0013l\u000b9o\u0018c$\u00126?}";
      h[11] = "@{C\u000b\u0006\u001b\u0013*\u001c_y4|y]\u0007\u0016\f\u0015x\\\u0001\u0002}";
      h[12] = "v@u>\u001d\u000b1\u0015wny2O\u0014x\u007f@\r\u007fB??\u0015w";
      h[13] = "\u0002%Xl(KQt\u00078WU>'F`8\\W&Gf,-\u0004i[<2]LpTlW";
      h[14] = "22\u001fV|\u0013ac@\u0002\u0003\u0015\u000e0\u0001Zl\u0004g1\u0000\\xu";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, Ld.class.getClassLoader());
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
            var12 = b(597649806755455L, 0L);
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
            var23 = b(597649806755455L, 0L);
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
            var23 = b(597649806755455L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 244 && var8 != 239 && var8 != 194 && var8 != 197) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'V') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 217) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 244) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 239) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 194) {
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
         throw new RuntimeException("a/Ld" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
