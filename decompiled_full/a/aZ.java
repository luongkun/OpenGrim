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

public class aZ {
   private long r;
   private long V;
   private static AY[] w;
   private static final long a = odd.bn(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[14];
   private static final String[] f = new String[14];

   private aZ(long var1, boolean var3) {
      var1 = a ^ var1;
      super();
      this.V = a<"i">(26165, 2727674061216667915L ^ var1);
      if (var3) {
         this.W();
      }
   }

   public static aZ I() {
      long var0 = a ^ 111109602471656L;
      long var2 = var0 ^ 36312278812475L;
      return new aZ(var2, true);
   }

   public static aZ T() {
      long var0 = a ^ 72455573427595L;
      long var2 = var0 ^ 6523060190296L;
      return new aZ(var2, false);
   }

   public static long P() {
      long var0 = a ^ 123461864935269L;
      return System.nanoTime() / a<"i">(22212, 5390919184906468435L ^ var0);
   }

   public void W() {
      this.r = System.currentTimeMillis();
   }

   public boolean C(long var1) {
      long var3 = a ^ 49600397951489L;
      AY[] var5 = b<"v">(8151285369924817807L, var3);

      int var10000;
      label30: {
         label29: {
            try {
               long var8;
               var10000 = (var8 = System.currentTimeMillis() - this.r - var1) == 0L ? 0 : (var8 < 0L ? -1 : 1);
               if (var5 != null) {
                  break label30;
               }

               if (var10000 > 0) {
                  break label29;
               }
            } catch (Pl var7) {
               throw b<"v">(var7, 8151062057386243322L, var3);
            }

            var10000 = 0;
            break label30;
         }

         var10000 = 1;
      }

      try {
         if (!b<"v">(8151004943246059705L, var3)) {
            b<"v">(new AY[1], 8151204632623410284L, var3);
         }

         return (boolean)var10000;
      } catch (Pl var6) {
         throw b<"v">(var6, 8151062057386243322L, var3);
      }
   }

   public void K(long var1) {
      this.V = Math.max(0L, var1);
      this.W();
   }

   public boolean n() {
      long var1 = a ^ 32812739399661L;
      AY[] var3 = b<"v">(-4831484917000839581L, var1);

      try {
         long var5;
         int var10000 = (var5 = this.V - 0L) == 0L ? 0 : (var5 < 0L ? -1 : 1);
         if (var3 != null) {
            return (boolean)var10000;
         }

         if (var10000 >= 0) {
            return true;
         }
      } catch (Pl var4) {
         throw b<"v">(var4, -4831708143620769514L, var1);
      }

      return false;
   }

   public boolean Z() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/aZ.a J
      // 03: ldc2_w 40858911687011
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 8249792896120000749
      // 0b: lload 1
      // 0c: invokedynamic v (JJ)[La/AY; bsm=a/aZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 38
      // 17: invokevirtual a/aZ.n ()Z
      // 1a: ifeq 58
      // 1d: goto 2a
      // 20: ldc2_w 8249587313191483288
      // 23: lload 1
      // 24: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/aZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: goto 38
      // 2e: ldc2_w 8249587313191483288
      // 31: lload 1
      // 32: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/aZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: invokevirtual a/aZ.J ()J
      // 3b: aload 0
      // 3c: getfield a/aZ.V J
      // 3f: lcmp
      // 40: aload 3
      // 41: ifnonnull 55
      // 44: iflt 58
      // 47: goto 54
      // 4a: ldc2_w 8249587313191483288
      // 4d: lload 1
      // 4e: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/aZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: bipush 1
      // 55: goto 59
      // 58: bipush 0
      // 59: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 19): 20 a/Pl
      // try (24 -> 31): 32 a/Pl
   }

   public void L() {
      long var1 = a ^ 98049719731026L;
      this.V = a<"i">(26165, 2727679658631643287L ^ var1);
      this.r = a<"i">(13420, 8530515949911216845L ^ var1);
   }

   public boolean r(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/aZ.a J
      // 03: ldc2_w 126175735431162
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 928991696493964916
      // 0b: lload 3
      // 0c: invokedynamic v (JJ)[La/AY; bsm=a/aZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: aload 0
      // 14: invokevirtual a/aZ.J ()J
      // 17: aload 5
      // 19: ifnonnull 43
      // 1c: lconst_0
      // 1d: lcmp
      // 1e: ifge 3f
      // 21: goto 2e
      // 24: ldc2_w 929214991852210433
      // 27: lload 3
      // 28: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/aZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: athrow
      // 2e: aload 0
      // 2f: invokevirtual a/aZ.W ()V
      // 32: goto 3f
      // 35: ldc2_w 929214991852210433
      // 38: lload 3
      // 39: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/aZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: aload 0
      // 40: invokevirtual a/aZ.J ()J
      // 43: lload 1
      // 44: lcmp
      // 45: aload 5
      // 47: ifnonnull 5b
      // 4a: iflt 5e
      // 4d: goto 5a
      // 50: ldc2_w 929214991852210433
      // 53: lload 3
      // 54: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/aZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: bipush 1
      // 5b: goto 5f
      // 5e: bipush 0
      // 5f: istore 6
      // 61: iload 6
      // 63: aload 5
      // 65: ifnonnull 8b
      // 68: ifeq 89
      // 6b: goto 78
      // 6e: ldc2_w 929214991852210433
      // 71: lload 3
      // 72: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/aZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: aload 0
      // 79: invokevirtual a/aZ.W ()V
      // 7c: goto 89
      // 7f: ldc2_w 929214991852210433
      // 82: lload 3
      // 83: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/aZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: athrow
      // 89: iload 6
      // 8b: aload 5
      // 8d: ifnull c1
      // 90: ldc2_w 928903045022465142
      // 93: lload 3
      // 94: invokedynamic v (JJ)Z bsm=a/aZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: ifeq b7
      // 9c: goto a9
      // 9f: ldc2_w 929214991852210433
      // a2: lload 3
      // a3: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/aZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: athrow
      // a9: bipush 0
      // aa: goto b8
      // ad: ldc2_w 929214991852210433
      // b0: lload 3
      // b1: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/aZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b6: athrow
      // b7: bipush 1
      // b8: ldc2_w 929390919229739007
      // bb: lload 3
      // bc: invokedynamic v (ZJJ)V bsm=a/aZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c1: ireturn
      // try (8 -> 15): 16 a/Pl
      // try (12 -> 22): 23 a/Pl
      // try (29 -> 34): 35 a/Pl
      // try (43 -> 47): 48 a/Pl
      // try (46 -> 54): 55 a/Pl
      // try (60 -> 66): 67 a/Pl
      // try (62 -> 73): 73 a/Pl
   }

   public long J() {
      return System.currentTimeMillis() - this.r;
   }

   public void G(long var1) {
      this.r = var1;
   }

   public boolean l() {
      long var1 = a ^ 86177469596385L;
      AY[] var3 = b<"v">(3602683610707678063L, var1);

      try {
         long var5;
         int var10000 = (var5 = this.J() - 0L) == 0L ? 0 : (var5 < 0L ? -1 : 1);
         if (var3 != null) {
            return (boolean)var10000;
         }

         if (var10000 <= 0) {
            return true;
         }
      } catch (Pl var4) {
         throw b<"v">(var4, 3602317567848657946L, var1);
      }

      return false;
   }

   public static void h(AY[] var0) {
      w = var0;
   }

   public static AY[] E() {
      return w;
   }

   static {
      long var11 = a ^ 26956228033792L;
      a();
      b<"v">(null, -3593924225163472019L, var11);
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
      String var4 = "\u0080¹xâ÷ º»¹QGéÝ\u008e£¼\u0093å¥D\u0005?âr";
      int var5 = "\u0080¹xâ÷ º»¹QGéÝ\u008e£¼\u0093å¥D\u0005?âr".length();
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

      b = var6;
      c = new ConcurrentHashMap();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static long a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 5871;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = c.get(var14);
      if (var10000 != null) {
         return (Long)var10000;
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
      long var5 = b[var3];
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
      Object[] var9 = (Object[])d.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/aZ", var15);
      }

      long var16 = (var10[0] & 255L) << 56
         | (var10[1] & 255L) << 48
         | (var10[2] & 255L) << 40
         | (var10[3] & 255L) << 32
         | (var10[4] & 255L) << 24
         | (var10[5] & 255L) << 16
         | (var10[6] & 255L) << 8
         | var10[7] & 255L;
      Long var17 = var16;
      var10000 = c.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Long)var10000;
   }

   private static long a(int var0, long var1, long var3, int var5, long var6) {
      if (var0 == var5 && var1 == var6) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static long a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = a(var4, var5);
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
         throw new RuntimeException("a/aZ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 23;
         case 1 -> 53;
         case 2 -> 33;
         case 3 -> 12;
         case 4 -> 35;
         case 5 -> 16;
         case 6 -> 38;
         case 7 -> 0;
         case 8 -> 19;
         case 9 -> 17;
         case 10 -> 47;
         case 11 -> 54;
         case 12 -> 48;
         case 13 -> 63;
         case 14 -> 58;
         case 15 -> 21;
         case 16 -> 24;
         case 17 -> 6;
         case 18 -> 3;
         case 19 -> 4;
         case 20 -> 11;
         case 21 -> 36;
         case 22 -> 62;
         case 23 -> 20;
         case 24 -> 15;
         case 25 -> 9;
         case 26 -> 41;
         case 27 -> 8;
         case 28 -> 60;
         case 29 -> 59;
         case 30 -> 57;
         case 31 -> 14;
         case 32 -> 10;
         case 33 -> 61;
         case 34 -> 43;
         case 35 -> 29;
         case 36 -> 49;
         case 37 -> 55;
         case 38 -> 13;
         case 39 -> 50;
         case 40 -> 7;
         case 41 -> 30;
         case 42 -> 2;
         case 43 -> 28;
         case 44 -> 1;
         case 45 -> 45;
         case 46 -> 27;
         case 47 -> 31;
         case 48 -> 51;
         case 49 -> 5;
         case 50 -> 42;
         case 51 -> 26;
         case 52 -> 44;
         case 53 -> 40;
         case 54 -> 22;
         case 55 -> 46;
         case 56 -> 52;
         case 57 -> 34;
         case 58 -> 32;
         case 59 -> 56;
         case 60 -> 25;
         case 61 -> 39;
         case 62 -> 37;
         default -> 18;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      e[0] = "o7\u0016[";
      e[1] = "q}}\u0018WD\u0011";
      e[2] = "<O1:";
      e[3] = "C \n8\\:#";
      e[4] = void.class;
      f[4] = "java/lang/Void";
      e[5] = "$\u0005;]";
      e[6] = boolean.class;
      f[6] = "java/lang/Boolean";
      e[7] = ")\u0013`9|O\"\u001cqv\u001dA)\u0017u,";
      e[8] = "KFM\u0012qz\u000f_\t\u0000\u0018Cp\u0004OGc;\u001bH\b\u0001y\n";
      e[9] = "5n\u001dfO$0{K\u0016\u0016Z7jJxCjni^&\u007fcrxJ*O:ql\u0014\u0016";
      e[10] = "Hq\fP\u0006\u0001\fhHBo\ts3\u000e\u0005\u0014@\u0018\u007fIC\u000eqHc\u001a\\\u0002\u0018\tp\u000e\\o";
      e[11] = "\n.vZ\u001c,\u000f; *LR\u000bj5\u0017\u00172_0!Q,i]8(GE(N,(*";
      e[12] = "%\u001f\u0018^\u001a\u0006 \nN.gx$[[\u0013\u0011\u0018p\u0001OU*";
      e[13] = "N{\u0018q(\u0001\nb\\cA\u0011u9\u001a$:@\u001eu]b q";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, aZ.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  e[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(508974128215613L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(508974128215613L, 0L);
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
                  e[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(508974128215613L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 201 && var8 != 'L' && var8 != 219 && var8 != 'F') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'i') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'v') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 201) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'L') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 219) {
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
         throw new RuntimeException("a/aZ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
