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

public class Un extends UI<c6> {
   private final OD v;
   private static final long b = odd.JE(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final long f;
   private static final Object[] i = new Object[7];
   private static final String[] j = new String[7];

   public Un() {
      long var1 = b ^ 12529714441428L;
      long var10001 = var1 ^ 78306621165560L;
      int var3 = (int)((var1 ^ 78306621165560L) >>> 32);
      int var4 = (int)((var1 ^ 78306621165560L) << 32 >>> 48);
      int var5 = (int)(var10001 << 48 >>> 48);
      super((int)f, De.g, a<"a">(7176, 6942737417151680713L ^ var1), (var3x, var4x) -> {
         long var5x = ((long)var3 << 32 | (long)var4 << 48 >>> 32 | (long)var5 << 48 >>> 48) ^ b;
         return new c6(var3x, var4x, a<"a">(11280, 987147489135381843L ^ var5x), a<"a">(4766, 1467811823782163423L ^ var5x), false);
      });
      this.v = new OD(this, true);
   }

   protected void e(c6 param1, @Nullable z1 param2, boolean param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Un.b J
      // 03: ldc2_w 75181708397964
      // 06: lxor
      // 07: lstore 4
      // 09: lload 4
      // 0b: dup2
      // 0c: ldc2_w 29776576340388
      // 0f: lxor
      // 10: lstore 6
      // 12: pop2
      // 13: ldc2_w 3456190798769417482
      // 16: lload 4
      // 18: invokedynamic Ô (JJ)[Ljava/lang/String; bsm=a/Un.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: aload 0
      // 1e: getfield a/Un.v La/OD;
      // 21: aload 1
      // 22: invokevirtual a/OD.Q (La/ci;)V
      // 25: astore 8
      // 27: aload 1
      // 28: aload 2
      // 29: aload 8
      // 2b: ifnull 51
      // 2e: ifnonnull 50
      // 31: goto 3f
      // 34: ldc2_w 3455958891668254310
      // 37: lload 4
      // 39: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Un.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: invokestatic java/util/List.of ()Ljava/util/List;
      // 42: goto 6a
      // 45: ldc2_w 3455958891668254310
      // 48: lload 4
      // 4a: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Un.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: aload 2
      // 51: lload 6
      // 53: dup2_x1
      // 54: pop2
      // 55: bipush 2
      // 56: anewarray 114
      // 59: dup_x1
      // 5a: swap
      // 5b: bipush 1
      // 5c: swap
      // 5d: aastore
      // 5e: dup_x2
      // 5f: dup_x2
      // 60: pop
      // 61: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 64: bipush 0
      // 65: swap
      // 66: aastore
      // 67: invokestatic a/Un.w ([Ljava/lang/Object;)Ljava/util/List;
      // 6a: iload 3
      // 6b: invokevirtual a/c6.V (Ljava/util/List;Z)V
      // 6e: return
      // try (18 -> 23): 24 a/Pl
      // try (22 -> 30): 30 a/Pl
   }

   private static List w(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 1
      // 0b: pop
      // 0c: getstatic a/Un.b J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: ldc2_w -6041023218844864811
      // 15: lload 1
      // 16: invokedynamic Ô (JJ)[Ljava/lang/String; bsm=a/Un.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 0
      // 1c: bipush 1
      // 1d: aaload
      // 1e: checkcast a/z1
      // 21: invokeinterface a/z1.F ()La/nJ; 1
      // 26: invokeinterface a/nJ.b ()Ljava/util/List; 1
      // 2b: astore 5
      // 2d: new java/util/ArrayList
      // 30: dup
      // 31: aload 5
      // 33: invokeinterface java/util/List.size ()I 1
      // 38: invokespecial java/util/ArrayList.<init> (I)V
      // 3b: astore 6
      // 3d: astore 4
      // 3f: aload 5
      // 41: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 46: astore 7
      // 48: aload 7
      // 4a: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 4f: ifeq e8
      // 52: aload 7
      // 54: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 59: checkcast a/w5
      // 5c: astore 8
      // 5e: aload 8
      // 60: invokevirtual a/w5.jN ()La/D7;
      // 63: invokestatic a/CNH.k (La/D7;)La/CNH;
      // 66: astore 9
      // 68: invokestatic a/ia.N ()La/ia;
      // 6b: invokeinterface a/ia.J ()La/vW; 1
      // 70: aload 9
      // 72: invokeinterface a/vW.N (La/CNH;)Z 2
      // 77: ifne 8c
      // 7a: aload 4
      // 7c: ifnonnull 48
      // 7f: goto 8c
      // 82: ldc2_w -6041251147598025287
      // 85: lload 1
      // 86: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Un.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: athrow
      // 8c: aload 9
      // 8e: invokestatic a/CFi.Y (La/CNH;)Ljava/lang/String;
      // 91: astore 10
      // 93: aload 10
      // 95: invokevirtual java/lang/String.isBlank ()Z
      // 98: aload 4
      // 9a: ifnull ca
      // 9d: ifeq bf
      // a0: goto ad
      // a3: ldc2_w -6041251147598025287
      // a6: lload 1
      // a7: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Un.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac: athrow
      // ad: aload 4
      // af: ifnonnull 48
      // b2: goto bf
      // b5: ldc2_w -6041251147598025287
      // b8: lload 1
      // b9: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Un.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: athrow
      // bf: aload 9
      // c1: invokestatic a/CFi.v (La/CNH;)I
      // c4: i2f
      // c5: invokestatic a/aD.T ()F
      // c8: fdiv
      // c9: f2i
      // ca: istore 11
      // cc: aload 4
      // ce: aload 6
      // d0: aload 8
      // d2: invokevirtual a/w5.jN ()La/D7;
      // d5: invokevirtual a/D7.toString ()Ljava/lang/String;
      // d8: aload 10
      // da: iload 11
      // dc: invokestatic a/FG.S (Ljava/lang/String;Ljava/lang/String;I)La/FG;
      // df: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // e4: pop
      // e5: ifnonnull 48
      // e8: lload 1
      // e9: lconst_1
      // ea: lcmp
      // eb: iflt 48
      // ee: aload 6
      // f0: areturn
      // try (43 -> 50): 51 a/Pl
      // try (58 -> 63): 64 a/Pl
      // try (62 -> 70): 71 a/Pl
   }

   static {
      d();
      long var5 = b ^ 69440588349157L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[3];
      int var12 = 0;
      String var11 = "ÄË\bãÀ0ÒçoÒ\u009byÓ\f:Ä¸B\u0014\u0010\u0004\u001d\u0086ô \u009b\u0005d«\u00adM>n%Vs¯V(\u009c\u0087r·\u008dézÿ\u0019ÿJ@zØ\u0001\u001bMõ\u0018Ò²Ó\u0096b0$òE8þ\bª#<>§D½Ú¢¯ÂC";
      int var13 = "ÄË\bãÀ0ÒçoÒ\u009byÓ\f:Ä¸B\u0014\u0010\u0004\u001d\u0086ô \u009b\u0005d«\u00adM>n%Vs¯V(\u009c\u0087r·\u008dézÿ\u0019ÿJ@zØ\u0001\u001bMõ\u0018Ò²Ó\u0096b0$òE8þ\bª#<>§D½Ú¢¯ÂC"
         .length();
      char var10 = 24;
      int var9 = -1;

      while (true) {
         byte[] var15 = var7.doFinal(var11.substring(++var9, var9 + var10).getBytes("ISO-8859-1"));
         String var20 = a(var15).intern();
         byte var10001 = -1;
         var14[var12++] = var20;
         if ((var9 += var10) >= var13) {
            c = var14;
            d = new ConcurrentHashMap();
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long var2 = -2721055816934537480L;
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
            long var23 = (var4[0] & 255L) << 56
               | (var4[1] & 255L) << 48
               | (var4[2] & 255L) << 40
               | (var4[3] & 255L) << 32
               | (var4[4] & 255L) << 24
               | (var4[5] & 255L) << 16
               | (var4[6] & 255L) << 8
               | var4[7] & 255L;
            var10001 = -1;
            f = var23;
            return;
         }

         var10 = var11.charAt(var9);
      }
   }

   private static Pl a(Pl var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 17007;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = d.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])e.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/Un", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = c[var5].getBytes("ISO-8859-1");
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
         throw new RuntimeException("a/Un" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      }

      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 52;
         case 1 -> 23;
         case 2 -> 24;
         case 3 -> 56;
         case 4 -> 55;
         case 5 -> 33;
         case 6 -> 28;
         case 7 -> 51;
         case 8 -> 40;
         case 9 -> 29;
         case 10 -> 50;
         case 11 -> 11;
         case 12 -> 27;
         case 13 -> 60;
         case 14 -> 6;
         case 15 -> 25;
         case 16 -> 44;
         case 17 -> 18;
         case 18 -> 38;
         case 19 -> 31;
         case 20 -> 58;
         case 21 -> 57;
         case 22 -> 34;
         case 23 -> 1;
         case 24 -> 16;
         case 25 -> 14;
         case 26 -> 2;
         case 27 -> 61;
         case 28 -> 43;
         case 29 -> 19;
         case 30 -> 13;
         case 31 -> 53;
         case 32 -> 35;
         case 33 -> 21;
         case 34 -> 15;
         case 35 -> 32;
         case 36 -> 48;
         case 37 -> 9;
         case 38 -> 41;
         case 39 -> 0;
         case 40 -> 26;
         case 41 -> 47;
         case 42 -> 5;
         case 43 -> 62;
         case 44 -> 37;
         case 45 -> 49;
         case 46 -> 39;
         case 47 -> 63;
         case 48 -> 3;
         case 49 -> 20;
         case 50 -> 54;
         case 51 -> 10;
         case 52 -> 4;
         case 53 -> 7;
         case 54 -> 36;
         case 55 -> 22;
         case 56 -> 17;
         case 57 -> 59;
         case 58 -> 42;
         case 59 -> 12;
         case 60 -> 46;
         case 61 -> 45;
         case 62 -> 8;
         default -> 30;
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

      j[var4] = new String(var13);
      return var4;
   }

   private static void d() {
      i[0] = "\tRl6";
      i[1] = "2\u000b\u00059";
      i[2] = "\u0014\u001a^5";
      i[3] = ",jRcQ<YJYl@s$RJkI:L";
      i[4] = "f\u000ehU?=m\u0001y\u001a^3f\n}@";
      i[5] = "*#T<\b\u001fkvTQ\u0011v('@*\u001f\u001al\"B<xO)aE6\u0014\u000b,cSQ";
      i[6] = "\"&\u000f\u000eoz %N\b^\t\u001b|\tZ<>p'\rA9F";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4], false, Un.class.getClassLoader());
            i[var4] = var5;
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            i[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  i[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(283683568886405L, 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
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
            i[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(283683568886405L, 0L);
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
                  i[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(283683568886405L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 240 && var8 != 'g' && var8 != 'l' && var8 != 'V') {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 237) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 212) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 240) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'g') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'l') {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Un" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
