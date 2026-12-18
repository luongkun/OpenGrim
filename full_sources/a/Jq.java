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
import org.jspecify.annotations.Nullable;

public class Jq {
   private static final int g;
   public final L2<@Nullable mt> U;
   public final LA N;
   public final HO z;
   public final L0 l;
   public final HO o;
   public final LA B;
   public final LA x;
   public final LM<gj> p;
   private static final long a = odd.NC(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[11];
   private static final String[] f = new String[11];

   public Jq(Uj param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Jq.a J
      // 03: ldc2_w 18157862680064
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: invokespecial java/lang/Object.<init> ()V
      // 0c: aload 0
      // 0d: aload 1
      // 0e: aconst_null
      // 0f: invokevirtual a/Uj.w (Ljava/lang/Object;)La/L2;
      // 12: putfield a/Jq.U La/L2;
      // 15: aload 0
      // 16: aload 1
      // 17: sipush 4422
      // 1a: ldc2_w 2941020789233220947
      // 1d: lload 2
      // 1e: lxor
      // 1f: invokedynamic k (IJ)I bsm=a/Jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: invokevirtual a/Uj.O (I)La/LA;
      // 27: putfield a/Jq.N La/LA;
      // 2a: ldc2_w 5841604913406283933
      // 2d: lload 2
      // 2e: invokedynamic u (JJ)Z bsm=a/Jq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: aload 0
      // 34: aload 1
      // 35: bipush 0
      // 36: invokevirtual a/Uj.u (Z)La/HO;
      // 39: putfield a/Jq.z La/HO;
      // 3c: aload 0
      // 3d: aload 1
      // 3e: fconst_0
      // 3f: invokevirtual a/Uj.Y (F)La/L0;
      // 42: putfield a/Jq.l La/L0;
      // 45: aload 0
      // 46: aload 1
      // 47: bipush 0
      // 48: invokevirtual a/Uj.u (Z)La/HO;
      // 4b: putfield a/Jq.o La/HO;
      // 4e: aload 0
      // 4f: aload 1
      // 50: sipush 17867
      // 53: ldc2_w 6378183672782694876
      // 56: lload 2
      // 57: lxor
      // 58: invokedynamic k (IJ)I bsm=a/Jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: invokevirtual a/Uj.O (I)La/LA;
      // 60: putfield a/Jq.B La/LA;
      // 63: aload 0
      // 64: aload 1
      // 65: sipush 17867
      // 68: ldc2_w 6378183672782694876
      // 6b: lload 2
      // 6c: lxor
      // 6d: invokedynamic k (IJ)I bsm=a/Jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: invokevirtual a/Uj.O (I)La/LA;
      // 75: putfield a/Jq.x La/LA;
      // 78: istore 4
      // 7a: aload 0
      // 7b: aload 1
      // 7c: sipush 8405
      // 7f: ldc2_w 6392631974276910273
      // 82: lload 2
      // 83: lxor
      // 84: invokedynamic k (IJ)I bsm=a/Jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: invokevirtual a/Uj.c (I)La/LM;
      // 8c: putfield a/Jq.p La/LM;
      // 8f: ldc2_w 5841949943912492262
      // 92: lload 2
      // 93: invokedynamic u (JJ)Z bsm=a/Jq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: ifeq c5
      // 9b: iload 4
      // 9d: ifeq bb
      // a0: goto ad
      // a3: ldc2_w 5841753715314626190
      // a6: lload 2
      // a7: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac: athrow
      // ad: bipush 0
      // ae: goto bc
      // b1: ldc2_w 5841753715314626190
      // b4: lload 2
      // b5: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ba: athrow
      // bb: bipush 1
      // bc: ldc2_w 5841856884741313045
      // bf: lload 2
      // c0: invokedynamic u (ZJJ)V bsm=a/Jq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c5: return
      // try (57 -> 72): 73 a/Pl
      // try (70 -> 79): 79 a/Pl
   }

   public void u(List<gj> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Jq.a J
      // 03: ldc2_w 114562013037913
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -6752879335488494652
      // 0b: lload 2
      // 0c: invokedynamic u (JJ)Z bsm=a/Jq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 0
      // 14: getfield a/Jq.p La/LM;
      // 17: invokevirtual a/LM.K ()I
      // 1a: iload 4
      // 1c: ifeq 43
      // 1f: aload 1
      // 20: invokeinterface java/util/List.size ()I 1
      // 25: if_icmpne 46
      // 28: goto 35
      // 2b: ldc2_w -6752183645994844713
      // 2e: lload 2
      // 2f: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: bipush 1
      // 36: goto 43
      // 39: ldc2_w -6752183645994844713
      // 3c: lload 2
      // 3d: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: goto 47
      // 46: bipush 0
      // 47: istore 5
      // 49: bipush 0
      // 4a: istore 6
      // 4c: iload 5
      // 4e: ifeq a1
      // 51: iload 6
      // 53: iload 4
      // 55: ifeq a3
      // 58: iload 4
      // 5a: ifeq a3
      // 5d: goto 6a
      // 60: ldc2_w -6752183645994844713
      // 63: lload 2
      // 64: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: athrow
      // 6a: aload 1
      // 6b: invokeinterface java/util/List.size ()I 1
      // 70: if_icmpge a1
      // 73: goto 80
      // 76: ldc2_w -6752183645994844713
      // 79: lload 2
      // 7a: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: athrow
      // 80: aload 0
      // 81: getfield a/Jq.p La/LM;
      // 84: iload 6
      // 86: invokevirtual a/LM.e (I)Ljava/lang/Object;
      // 89: checkcast a/gj
      // 8c: aload 1
      // 8d: iload 6
      // 8f: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 94: invokevirtual a/gj.equals (Ljava/lang/Object;)Z
      // 97: istore 5
      // 99: iload 4
      // 9b: iinc 6 1
      // 9e: ifne 4c
      // a1: iload 5
      // a3: ifeq a7
      // a6: return
      // a7: aload 0
      // a8: getfield a/Jq.p La/LM;
      // ab: invokevirtual a/LM.v ()V
      // ae: aload 1
      // af: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // b4: astore 6
      // b6: aload 6
      // b8: invokeinterface java/util/Iterator.hasNext ()Z 1
      // bd: ifeq da
      // c0: aload 6
      // c2: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // c7: checkcast a/gj
      // ca: astore 7
      // cc: iload 4
      // ce: aload 0
      // cf: getfield a/Jq.p La/LM;
      // d2: aload 7
      // d4: invokevirtual a/LM.a (Ljava/lang/Object;)V
      // d7: ifne b6
      // da: return
      // try (8 -> 16): 17 a/Pl
      // try (13 -> 22): 23 a/Pl
      // try (34 -> 39): 40 a/Pl
      // try (37 -> 47): 48 a/Pl
   }

   static {
      a();
      long var0 = a ^ 6902499587182L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[4];
      int var5 = 0;
      String var6 = "\u0099Ê\u001d\r\u0091«©'u/è\u0017T\u0006¼9";
      int var7 = "\u0099Ê\u001d\r\u0091«©'u/è\u0017T\u0006¼9".length();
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
                     g = a<"k">(21588, var0 ^ 2671500295135263276L);
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "ñÎçGV¨+³ vpQÆ¯Æ\f";
                  var7 = "ñÎçGV¨+³ vpQÆ¯Æ\f".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 15620;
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
         throw new RuntimeException("a/Jq", var15);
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
         throw new RuntimeException("a/Jq" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 7;
         case 1 -> 27;
         case 2 -> 58;
         case 3 -> 38;
         case 4 -> 63;
         case 5 -> 37;
         case 6 -> 41;
         case 7 -> 45;
         case 8 -> 53;
         case 9 -> 0;
         case 10 -> 39;
         case 11 -> 29;
         case 12 -> 22;
         case 13 -> 35;
         case 14 -> 57;
         case 15 -> 13;
         case 16 -> 10;
         case 17 -> 28;
         case 18 -> 23;
         case 19 -> 61;
         case 20 -> 11;
         case 21 -> 9;
         case 22 -> 62;
         case 23 -> 30;
         case 24 -> 24;
         case 25 -> 51;
         case 26 -> 48;
         case 27 -> 56;
         case 28 -> 26;
         case 29 -> 43;
         case 30 -> 5;
         case 31 -> 12;
         case 32 -> 59;
         case 33 -> 34;
         case 34 -> 17;
         case 35 -> 1;
         case 36 -> 49;
         case 37 -> 31;
         case 38 -> 3;
         case 39 -> 14;
         case 40 -> 60;
         case 41 -> 6;
         case 42 -> 40;
         case 43 -> 55;
         case 44 -> 19;
         case 45 -> 2;
         case 46 -> 52;
         case 47 -> 33;
         case 48 -> 15;
         case 49 -> 20;
         case 50 -> 32;
         case 51 -> 47;
         case 52 -> 36;
         case 53 -> 44;
         case 54 -> 54;
         case 55 -> 18;
         case 56 -> 50;
         case 57 -> 42;
         case 58 -> 46;
         case 59 -> 21;
         case 60 -> 25;
         case 61 -> 8;
         case 62 -> 4;
         default -> 16;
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
      e[0] = "YxuB";
      e[1] = ".K\u0007#";
      e[2] = "\r\u000fB\u0006";
      e[3] = boolean.class;
      f[3] = "java/lang/Boolean";
      e[4] = void.class;
      f[4] = "java/lang/Void";
      e[5] = "6@H|";
      e[6] = "B%*\u001dbjI*;R\u0003dB!?\b";
      e[7] = "*&Q\u0002Kcl1C\fsF\u0013`LT\u00013t9A\u0000\u000e\r";
      e[8] = "~&Pp|-81B~D.G`M&6} 9@r9C|eN\u007f.2+!E\u007fD";
      e[9] = "I1+\f0\u0004\u0013&#cfnM|c\u0013e\u0010\u001d(\"\u001c\u000fWD<c\tq\u0007\u0010}lc";
      e[10] = "w6\u0006p*lt5\u0010eR=Ll\u001db c+5\u00106/]";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, Jq.class.getClassLoader());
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
            var12 = b(480849168410376L, 0L);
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
            var23 = b(480849168410376L, 0L);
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
            var23 = b(480849168410376L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 211 && var8 != 'M' && var8 != 218 && var8 != 'm') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == '$') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'u') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 211) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'M') {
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
         throw new RuntimeException("a/Jq" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
