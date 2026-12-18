package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Set;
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

public class uH extends xC {
   private final AB G;
   private final bN f;
   private Set<SI> E;
   private Set<SI> q;
   private static final long a = odd.MA(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] g = new Object[8];
   private static final String[] h = new String[8];

   public uH() {
      long var1 = a ^ 103544008108915L;
      super(eu.B(a<"x">(2134, 2379472634021183701L ^ var1), false, zO.z));
      this.G = new AB(this).U(true).G(true);
      int[] var10004 = new int[a<"x">(9309, 2202156342684298450L ^ var1)];
      var10004[0] = a<"x">(19798, 5197638387265062366L ^ var1);
      var10004[1] = a<"x">(6754, 2277907560277611246L ^ var1);
      var10004[2] = a<"x">(624, 1589828125452569342L ^ var1);
      var10004[3] = a<"x">(32511, 1571849327367812733L ^ var1);
      var10004[4] = a<"x">(30425, 7184434101356068432L ^ var1);
      var10004[5] = a<"x">(12595, 5145486989143292344L ^ var1);
      var10004[a<"x">(4646, 4037690930287745708L ^ var1)] = a<"x">(18672, 2430428087913332861L ^ var1);
      this.f = new bN(this, N9.N(var10004)).N(1.0).j(0.0).B(100.0).F(50.0).P("%");
      this.E = Collections.newSetFromMap(new IdentityHashMap<>());
      this.q = Collections.newSetFromMap(new IdentityHashMap<>());
      this.G.T().A(true);
   }

   @Override
   public void W() {
      super.W();
      this.E.clear();
      this.q.clear();
   }

   @EventHandler
   public void v(Y5 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/uH.a J
      // 03: ldc2_w 46084661902989
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 4912585784524343089
      // 0b: lload 2
      // 0c: invokedynamic Ø (JJ)Z bsm=a/uH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 0
      // 14: iload 4
      // 16: ifne aa
      // 19: getfield a/uH.q Ljava/util/Set;
      // 1c: invokeinterface java/util/Set.clear ()V 1
      // 21: aload 0
      // 22: invokevirtual a/uH.k ()Z
      // 25: ifeq a9
      // 28: goto 35
      // 2b: ldc2_w 4912857750885089433
      // 2e: lload 2
      // 2f: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/uH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: invokestatic a/cB.u ()La/J;
      // 38: invokevirtual a/J.X ()Ljava/util/List;
      // 3b: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 40: astore 5
      // 42: aload 5
      // 44: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 49: ifeq a9
      // 4c: aload 5
      // 4e: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 53: checkcast a/O3
      // 56: astore 6
      // 58: aload 0
      // 59: iload 4
      // 5b: ifne aa
      // 5e: iload 4
      // 60: ifne 96
      // 63: goto 70
      // 66: ldc2_w 4912857750885089433
      // 69: lload 2
      // 6a: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/uH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: getfield a/uH.G La/AB;
      // 73: aload 6
      // 75: invokevirtual a/AB.f (La/O3;)Z
      // 78: ifeq a4
      // 7b: goto 88
      // 7e: ldc2_w 4912857750885089433
      // 81: lload 2
      // 82: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/uH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: athrow
      // 88: aload 0
      // 89: goto 96
      // 8c: ldc2_w 4912857750885089433
      // 8f: lload 2
      // 90: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/uH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: athrow
      // 96: getfield a/uH.q Ljava/util/Set;
      // 99: aload 6
      // 9b: invokevirtual a/O3.S ()La/SI;
      // 9e: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // a3: pop
      // a4: iload 4
      // a6: ifeq 42
      // a9: aload 0
      // aa: getfield a/uH.E Ljava/util/Set;
      // ad: astore 5
      // af: aload 0
      // b0: aload 0
      // b1: getfield a/uH.q Ljava/util/Set;
      // b4: putfield a/uH.E Ljava/util/Set;
      // b7: aload 0
      // b8: aload 5
      // ba: putfield a/uH.q Ljava/util/Set;
      // bd: return
      // try (8 -> 16): 17 a/Pl
      // try (32 -> 37): 38 a/Pl
      // try (35 -> 46): 47 a/Pl
      // try (42 -> 52): 53 a/Pl
   }

   public boolean l(SI param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/uH.a J
      // 03: ldc2_w 124252361489269
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -4479428785884353254
      // 0b: lload 2
      // 0c: invokedynamic Ø (JJ)Z bsm=a/uH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 0
      // 14: invokevirtual a/uH.L ()Z
      // 17: ifeq 88
      // 1a: aload 1
      // 1b: iload 4
      // 1d: ifeq 3e
      // 20: goto 2d
      // 23: ldc2_w -4479495100598106783
      // 26: lload 2
      // 27: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/uH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: athrow
      // 2d: ifnull 88
      // 30: goto 3d
      // 33: ldc2_w -4479495100598106783
      // 36: lload 2
      // 37: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/uH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 1
      // 3e: invokeinterface a/SI.c ()Z 1
      // 43: iload 4
      // 45: ifeq 6f
      // 48: ifeq 88
      // 4b: goto 58
      // 4e: ldc2_w -4479495100598106783
      // 51: lload 2
      // 52: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/uH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: aload 0
      // 59: getfield a/uH.E Ljava/util/Set;
      // 5c: aload 1
      // 5d: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 62: goto 6f
      // 65: ldc2_w -4479495100598106783
      // 68: lload 2
      // 69: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/uH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: iload 4
      // 71: ifeq 85
      // 74: ifeq 88
      // 77: goto 84
      // 7a: ldc2_w -4479495100598106783
      // 7d: lload 2
      // 7e: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/uH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: athrow
      // 84: bipush 1
      // 85: goto 89
      // 88: bipush 0
      // 89: ireturn
      // try (8 -> 14): 15 a/Pl
      // try (11 -> 20): 21 a/Pl
      // try (26 -> 30): 31 a/Pl
      // try (29 -> 39): 40 a/Pl
      // try (44 -> 47): 48 a/Pl
   }

   public float x() {
      return this.f.O() / 100.0F;
   }

   @Generated
   public AB U() {
      return this.G;
   }

   @Generated
   public bN X() {
      return this.f;
   }

   static {
      a();
      long var0 = a ^ 13341863471165L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[10];
      int var5 = 0;
      String var6 = "=Bô_i\u0092(s\u0095;\u009a9\u001eOtË\u008aP-Ñés\rl\u0080×¸Ç\u000b\u0089#=DÚ\u001eíý\u001cîüÔE#jkåB\u000b!®3%\u0080RX£\u000f%\u001añ§\u0083\u0095(";
      int var7 = "=Bô_i\u0092(s\u0095;\u009a9\u001eOtË\u008aP-Ñés\rl\u0080×¸Ç\u000b\u0089#=DÚ\u001eíý\u001cîüÔE#jkåB\u000b!®3%\u0080RX£\u000f%\u001añ§\u0083\u0095("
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
                     b = var8;
                     c = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "\u008b\"4Ú\u0010}\fU\u009dÛ\u008c?\u0007?øý";
                  var7 = "\u008b\"4Ú\u0010}\fU\u009dÛ\u008c?\u0007?øý".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 22872;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = c.get(var14);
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
         throw new RuntimeException("a/uH", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = c.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/uH" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      }

      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 63;
         case 1 -> 52;
         case 2 -> 60;
         case 3 -> 27;
         case 4 -> 49;
         case 5 -> 13;
         case 6 -> 12;
         case 7 -> 0;
         case 8 -> 51;
         case 9 -> 18;
         case 10 -> 24;
         case 11 -> 47;
         case 12 -> 25;
         case 13 -> 43;
         case 14 -> 9;
         case 15 -> 34;
         case 16 -> 1;
         case 17 -> 29;
         case 18 -> 15;
         case 19 -> 61;
         case 20 -> 10;
         case 21 -> 4;
         case 22 -> 39;
         case 23 -> 22;
         case 24 -> 53;
         case 25 -> 2;
         case 26 -> 45;
         case 27 -> 21;
         case 28 -> 23;
         case 29 -> 56;
         case 30 -> 28;
         case 31 -> 40;
         case 32 -> 20;
         case 33 -> 36;
         case 34 -> 48;
         case 35 -> 19;
         case 36 -> 57;
         case 37 -> 30;
         case 38 -> 32;
         case 39 -> 58;
         case 40 -> 50;
         case 41 -> 46;
         case 42 -> 8;
         case 43 -> 42;
         case 44 -> 54;
         case 45 -> 33;
         case 46 -> 38;
         case 47 -> 37;
         case 48 -> 26;
         case 49 -> 6;
         case 50 -> 17;
         case 51 -> 14;
         case 52 -> 7;
         case 53 -> 35;
         case 54 -> 44;
         case 55 -> 16;
         case 56 -> 55;
         case 57 -> 41;
         case 58 -> 3;
         case 59 -> 31;
         case 60 -> 5;
         case 61 -> 11;
         case 62 -> 59;
         default -> 62;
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

      h[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      g[0] = ";O~\u001c";
      g[1] = "i\"x\u0001";
      g[2] = "D\u0019\u00199";
      g[3] = boolean.class;
      h[3] = "java/lang/Boolean";
      g[4] = "kD=DU\u001c`K,\u000b4\u0012k@(Q";
      g[5] = "GS)\u0001\tb\u000eE$Dg~~\u0012gA\u0018m\u000eAf\u0014[\u000e";
      g[6] = "\nL_%:d\u0007BJ\u001a8\rX\u0012\u001e{1g\u0001\u0010\u0015gQ4Z\u0012Dz;mX\u0019X\u001a";
      g[7] = "\u0015'b\u0017('\\1oRF\u0015,f,W9(\\5-\u0002zK";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, uH.class.getClassLoader());
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            g[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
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
            var12 = b(318469943203619L, 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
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
            g[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(318469943203619L, 0L);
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
            var23 = b(318469943203619L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 214 && var8 != 253 && var8 != 'I' && var8 != 250) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 203) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 216) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 214) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 253) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'I') {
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
         throw new RuntimeException("a/uH" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
