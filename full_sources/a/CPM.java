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

class CPM {
   final CP6 X;
   final int m;
   final HQ G;
   final lR y;
   final IT x;
   long h;
   boolean z;
   @Nullable VR B;
   final ld this$0;
   private static final long a = odd.rT(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long e;
   private static final Object[] f = new Object[26];
   private static final String[] g = new String[26];

   CPM(ld var1, CP6 var2, int var3, long var4, HQ var6, lR var7) {
      var4 = a ^ var4;
      long var8 = var4 ^ 80250238482344L;
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
      this.x = new IT(b<"$">(b<"$">(this.this$0, -251849101735951681L, var4), -252169134832347184L, var4), a<"k">(27969, 7457803997174341977L ^ var4), var8);
      this.h = e;
      this.X = var2;
      this.m = var3;
      this.G = var6;
      this.y = var7;
   }

   void j(Object[] param1) {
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
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/CPM.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 30180929565959
      // 17: lxor
      // 18: lstore 4
      // 1a: pop2
      // 1b: ldc2_w 4472136807911468423
      // 1e: lload 2
      // 1f: invokedynamic M (JJ)[Ljava/lang/String; bsm=a/CPM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: astore 6
      // 26: aload 0
      // 27: aload 6
      // 29: ifnonnull 83
      // 2c: getfield a/CPM.B La/VR;
      // 2f: ifnull 6e
      // 32: goto 3f
      // 35: ldc2_w 4472178450510779480
      // 38: lload 2
      // 39: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: aload 0
      // 40: aload 6
      // 42: ifnonnull 83
      // 45: goto 52
      // 48: ldc2_w 4472178450510779480
      // 4b: lload 2
      // 4c: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: getfield a/CPM.B La/VR;
      // 55: ldc2_w 4473099869950757944
      // 58: lload 2
      // 59: invokedynamic ö (Ljava/lang/Object;JJ)Z bsm=a/CPM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: ifeq af
      // 61: goto 6e
      // 64: ldc2_w 4472178450510779480
      // 67: lload 2
      // 68: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: aload 0
      // 6f: getstatic a/CPM.e J
      // 72: putfield a/CPM.h J
      // 75: aload 0
      // 76: goto 83
      // 79: ldc2_w 4472178450510779480
      // 7c: lload 2
      // 7d: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: athrow
      // 83: aload 0
      // 84: getfield a/CPM.X La/CP6;
      // 87: ldc2_w 4473053739819407458
      // 8a: lload 2
      // 8b: invokedynamic $ (Ljava/lang/Object;JJ)La/Uj; bsm=a/CPM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: aload 0
      // 91: lload 4
      // 93: invokedynamic run (La/CPM;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/CPM.b (J)V, ()V ]
      // 98: bipush 1
      // 99: anewarray 156
      // 9c: dup
      // 9d: bipush 0
      // 9e: aload 0
      // 9f: getfield a/CPM.G La/HQ;
      // a2: aastore
      // a3: ldc2_w 4472918678251878923
      // a6: lload 2
      // a7: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)La/VR; bsm=a/CPM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac: putfield a/CPM.B La/VR;
      // af: return
      // try (22 -> 27): 28 a/Pl
      // try (25 -> 35): 36 a/Pl
      // try (32 -> 45): 46 a/Pl
      // try (40 -> 54): 55 a/Pl
   }

   void b(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CPM.a J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: lload 1
      // 07: dup2
      // 08: ldc2_w 4724952914627
      // 0b: lxor
      // 0c: lstore 3
      // 0d: pop2
      // 0e: ldc2_w 78646405697376896
      // 11: lload 1
      // 12: invokedynamic M (JJ)[Ljava/lang/String; bsm=a/CPM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17: astore 5
      // 19: aload 0
      // 1a: aload 5
      // 1c: ifnonnull 65
      // 1f: getfield a/CPM.z Z
      // 22: ifne 64
      // 25: goto 32
      // 28: ldc2_w 78547311469079391
      // 2b: lload 1
      // 2c: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: athrow
      // 32: aload 0
      // 33: sipush 31649
      // 36: ldc2_w 8711974063658584621
      // 39: lload 1
      // 3a: lxor
      // 3b: invokedynamic k (IJ)I bsm=a/CPM.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: putfield a/CPM.z Z
      // 43: aload 0
      // 44: getfield a/CPM.X La/CP6;
      // 47: ldc2_w 77837541443153443
      // 4a: lload 1
      // 4b: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/CPM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: aload 0
      // 51: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 56: pop
      // 57: goto 64
      // 5a: ldc2_w 78547311469079391
      // 5d: lload 1
      // 5e: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: aload 0
      // 65: getfield a/CPM.X La/CP6;
      // 68: lload 3
      // 69: bipush 1
      // 6a: anewarray 4
      // 6d: dup_x2
      // 6e: dup_x2
      // 6f: pop
      // 70: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 73: bipush 0
      // 74: swap
      // 75: aastore
      // 76: ldc2_w 78239153182075598
      // 79: lload 1
      // 7a: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CPM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: return
      // try (14 -> 19): 20 a/Pl
      // try (17 -> 39): 40 a/Pl
   }

   static {
      a();
      long var5 = a ^ 136904140036136L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var13 = new long[2];
      int var10 = 0;
      String var11 = "ÑhN+Û\u0080ÒÞÔG=É\u00943CY";
      int var12 = "ÑhN+Û\u0080ÒÞÔG=É\u00943CY".length();
      byte var9 = 0;

      do {
         int var10001 = var9;
         var9 += 8;
         byte[] var14 = var11.substring(var10001, var9).getBytes("ISO-8859-1");
         var10001 = var10++;
         long var15 = (var14[0] & 255L) << 56
            | (var14[1] & 255L) << 48
            | (var14[2] & 255L) << 40
            | (var14[3] & 255L) << 32
            | (var14[4] & 255L) << 24
            | (var14[5] & 255L) << 16
            | (var14[6] & 255L) << 8
            | var14[7] & 255L;
         byte[] var17 = var7.doFinal(
            new byte[]{
               (byte)(var15 >>> 56),
               (byte)(var15 >>> 48),
               (byte)(var15 >>> 40),
               (byte)(var15 >>> 32),
               (byte)(var15 >>> 24),
               (byte)(var15 >>> 16),
               (byte)(var15 >>> 8),
               (byte)var15
            }
         );
         long var10004 = (var17[0] & 255L) << 56
            | (var17[1] & 255L) << 48
            | (var17[2] & 255L) << 40
            | (var17[3] & 255L) << 32
            | (var17[4] & 255L) << 24
            | (var17[5] & 255L) << 16
            | (var17[6] & 255L) << 8
            | var17[7] & 255L;
         byte var23 = -1;
         var13[var10001] = var10004;
      } while (var9 < var12);

      b = var13;
      c = new ConcurrentHashMap();
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 7152276855533191794L;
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
      long var22 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      byte var20 = -1;
      e = var22;
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 12445;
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
         throw new RuntimeException("a/CPM", var15);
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
         throw new RuntimeException("a/CPM" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 56;
         case 1 -> 1;
         case 2 -> 34;
         case 3 -> 6;
         case 4 -> 42;
         case 5 -> 27;
         case 6 -> 40;
         case 7 -> 5;
         case 8 -> 31;
         case 9 -> 32;
         case 10 -> 24;
         case 11 -> 63;
         case 12 -> 2;
         case 13 -> 28;
         case 14 -> 37;
         case 15 -> 52;
         case 16 -> 62;
         case 17 -> 39;
         case 18 -> 49;
         case 19 -> 0;
         case 20 -> 36;
         case 21 -> 14;
         case 22 -> 23;
         case 23 -> 58;
         case 24 -> 41;
         case 25 -> 10;
         case 26 -> 29;
         case 27 -> 35;
         case 28 -> 46;
         case 29 -> 60;
         case 30 -> 47;
         case 31 -> 55;
         case 32 -> 53;
         case 33 -> 4;
         case 34 -> 38;
         case 35 -> 3;
         case 36 -> 19;
         case 37 -> 51;
         case 38 -> 13;
         case 39 -> 50;
         case 40 -> 26;
         case 41 -> 22;
         case 42 -> 15;
         case 43 -> 7;
         case 44 -> 30;
         case 45 -> 12;
         case 46 -> 33;
         case 47 -> 17;
         case 48 -> 54;
         case 49 -> 9;
         case 50 -> 25;
         case 51 -> 21;
         case 52 -> 20;
         case 53 -> 61;
         case 54 -> 11;
         case 55 -> 48;
         case 56 -> 8;
         case 57 -> 18;
         case 58 -> 57;
         case 59 -> 16;
         case 60 -> 43;
         case 61 -> 45;
         case 62 -> 44;
         default -> 59;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      f[0] = "AT\u0011U";
      f[1] = "pfOH\u000b[{i^\u0007CXhbPNK\u0019[u\\GD";
      f[2] = "\u000bYWy";
      f[3] = "L\u0001fC\u0007";
      f[4] = "\u00031\\m5Kv\u0011Wb$\u0004\u0017\u001f\\i ^c";
      f[5] = void.class;
      g[5] = "java/lang/Void";
      f[6] = "&=/3";
      f[7] = "Tzp\f(u!Z{\u00039:\\Bh\u00040s4";
      f[8] = "\u000eA :b";
      f[9] = "v\u007fb\u0006";
      f[10] = "d\u007f\u0003u<Mzw\u0019:^Q}j";
      f[11] = "LF\u0007c";
      f[12] = "]c` >?VlqoB&Ylw#|6";
      f[13] = "5\u001bC\u000e7)U";
      f[14] = "I|5E";
      f[15] = boolean.class;
      g[15] = "java/lang/Boolean";
      f[16] = "h\u0018/z}oc\u0017>5\u001cah\u001c:o";
      f[17] = "?q\u0014F]\u0013ds\u0011\"m+?iJ]\u0017VydOG";
      f[18] = "M%,P&:L/iQL?w|%\u0004,.M6,\u0011|DL47\u0010(9\u0013{-\\L";
      f[19] = "-?F[\rs`>XDge\u0012h[K_rt?\u0013I\t\f#b\u0019I\u0017hh*\u001bOge/8\u0013U\u0019~y;\u0019%";
      f[20] = "3|[\u0015QCxz\u0015Yit\n8X\u001c\rX2cZ\u0019";
      f[21] = ".:xt.\u0002/0=uD\u001a\u0014ff :\u0016k+g>%";
      f[22] = "+3\u000fa)m0e\fkYoBg\u001f3&\";pUjb\u0013";
      f[23] = "\tqi6,T\b{,7Fd3-q>;Q\t`+`!";
      f[24] = "l^L\u0004Ts=_L\u001f)AP\u0018X\u000b\u0010d-K\u000f\u001c\u0014\u0003";
      f[25] = "Ha;\u0002\u0001\tL :\u0019?Pu/.\u001a@Z\fi0\u0013N9K~8\u001c\\@\r`1\u0012?";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, CPM.class.getClassLoader());
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  f[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(1145013324054189L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1145013324054189L, 0L);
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
                  f[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(1145013324054189L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != '$' && var8 != 'X' && var8 != 253 && var8 != 'P') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 246) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'M') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == '$') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'X') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 253) {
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
         throw new RuntimeException("a/CPM" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
