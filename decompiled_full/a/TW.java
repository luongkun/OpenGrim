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
import lombok.Generated;

public class TW implements K8 {
   private float S;
   private float y;
   private static final long a = odd.Tw(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long e;
   private static final Object[] f = new Object[14];
   private static final String[] g = new String[14];

   public static TW s(float var0, float var1) {
      long var2 = a ^ 119445016702077L;
      return b<"ò">(b<"ò">(new TW(), var0, 325168169384263810L, var2), var1, 325289875285296472L, var2);
   }

   @Override
   public void f(C0E var1) {
      long var2 = a ^ 81703350643790L;
      this.S = kd.L(var1, a<"v">(11940, 5912411023948644605L ^ var2));
      this.y = kd.L(var1, a<"v">(22836, 9019557764042192750L ^ var2));
   }

   @Override
   public C0E Z() {
      long var1 = a ^ 85595559694486L;
      C0E var3 = new C0E();
      var3.n(a<"v">(11940, 5912413866390666277L ^ var1), this.S);
      var3.n(a<"v">(22836, 9019549424124611510L ^ var1), this.y);
      return var3;
   }

   @Generated
   public float J() {
      return this.S;
   }

   @Generated
   public float n() {
      return this.y;
   }

   @Generated
   public TW K(float var1) {
      this.S = var1;
      return this;
   }

   @Generated
   public TW A(float var1) {
      this.y = var1;
      return this;
   }

   @Generated
   @Override
   public boolean equals(Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/TW.a J
      // 003: ldc2_w 15615779492521
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 4203646521537848566
      // 00b: lload 2
      // 00c: invokedynamic r (JJ)I bsm=a/TW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 4
      // 013: aload 1
      // 014: iload 4
      // 016: ifeq 037
      // 019: aload 0
      // 01a: if_acmpne 036
      // 01d: goto 02a
      // 020: ldc2_w 4203868600822299589
      // 023: lload 2
      // 024: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/TW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: athrow
      // 02a: bipush 1
      // 02b: ireturn
      // 02c: ldc2_w 4203868600822299589
      // 02f: lload 2
      // 030: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/TW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: athrow
      // 036: aload 1
      // 037: iload 4
      // 039: ifeq 05c
      // 03c: instanceof a/TW
      // 03f: ifne 05b
      // 042: goto 04f
      // 045: ldc2_w 4203868600822299589
      // 048: lload 2
      // 049: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/TW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: athrow
      // 04f: bipush 0
      // 050: ireturn
      // 051: ldc2_w 4203868600822299589
      // 054: lload 2
      // 055: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/TW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: athrow
      // 05b: aload 1
      // 05c: checkcast a/TW
      // 05f: astore 5
      // 061: aload 5
      // 063: iload 4
      // 065: ifeq 08f
      // 068: aload 0
      // 069: ldc2_w 4203617270739693211
      // 06c: lload 2
      // 06d: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/TW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: ifne 08e
      // 075: goto 082
      // 078: ldc2_w 4203868600822299589
      // 07b: lload 2
      // 07c: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/TW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: athrow
      // 082: bipush 0
      // 083: ireturn
      // 084: ldc2_w 4203868600822299589
      // 087: lload 2
      // 088: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/TW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: aload 0
      // 08f: iload 4
      // 091: ifeq 0c8
      // 094: ldc2_w 4204027221491631277
      // 097: lload 2
      // 098: invokedynamic ò (Ljava/lang/Object;JJ)F bsm=a/TW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: aload 5
      // 09f: ldc2_w 4204027221491631277
      // 0a2: lload 2
      // 0a3: invokedynamic ò (Ljava/lang/Object;JJ)F bsm=a/TW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: invokestatic java/lang/Float.compare (FF)I
      // 0ab: ifeq 0c7
      // 0ae: goto 0bb
      // 0b1: ldc2_w 4203868600822299589
      // 0b4: lload 2
      // 0b5: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/TW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: athrow
      // 0bb: bipush 0
      // 0bc: ireturn
      // 0bd: ldc2_w 4203868600822299589
      // 0c0: lload 2
      // 0c1: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/TW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: athrow
      // 0c7: aload 0
      // 0c8: ldc2_w 4203146931061627359
      // 0cb: lload 2
      // 0cc: invokedynamic ò (Ljava/lang/Object;JJ)F bsm=a/TW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: aload 5
      // 0d3: ldc2_w 4203146931061627359
      // 0d6: lload 2
      // 0d7: invokedynamic ò (Ljava/lang/Object;JJ)F bsm=a/TW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: invokestatic java/lang/Float.compare (FF)I
      // 0df: iload 4
      // 0e1: ifeq 101
      // 0e4: ifeq 100
      // 0e7: goto 0f4
      // 0ea: ldc2_w 4203868600822299589
      // 0ed: lload 2
      // 0ee: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/TW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: athrow
      // 0f4: bipush 0
      // 0f5: ireturn
      // 0f6: ldc2_w 4203868600822299589
      // 0f9: lload 2
      // 0fa: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/TW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: athrow
      // 100: bipush 1
      // 101: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 20): 20 a/Pl
      // try (25 -> 29): 30 a/Pl
      // try (27 -> 36): 36 a/Pl
      // try (43 -> 51): 52 a/Pl
      // try (46 -> 58): 58 a/Pl
      // try (63 -> 74): 75 a/Pl
      // try (65 -> 81): 81 a/Pl
      // try (86 -> 97): 98 a/Pl
      // try (96 -> 104): 104 a/Pl
   }

   @Generated
   protected boolean o(Object var1) {
      return var1 instanceof TW;
   }

   @Generated
   @Override
   public int hashCode() {
      long var1 = a ^ 67890311193474L;
      int var3 = (int)e;
      int var4 = 1;
      var4 = var4 * (int)e + Float.floatToIntBits(b<"ò">(this, -8395686111237081722L, var1));
      return var4 * (int)e + Float.floatToIntBits(b<"ò">(this, -8394814913030182668L, var1));
   }

   @Generated
   @Override
   public String toString() {
      long var1 = a ^ 40727491877985L;
      return a<"v">(12639, 3514624747771539243L ^ var1)
         + b<"ò">(this, -819761498585429403L, var1)
         + a<"v">(23633, 1428645136987308582L ^ var1)
         + b<"ò">(this, -820577742228465897L, var1)
         + ")";
   }

   static {
      a();
      long var5 = a ^ 109611778050258L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[4];
      int var12 = 0;
      String var11 = "Cû\u0085ìý?(©\u0018ä\u0002{\u001b\u001b\u000f\u0018\u0019[ï\nta\u0096\u008a\u0010Ì)\u0001±v§Ùò»Ð¡u\u0096LJú";
      int var13 = "Cû\u0085ìý?(©\u0018ä\u0002{\u001b\u001b\u000f\u0018\u0019[ï\nta\u0096\u008a\u0010Ì)\u0001±v§Ùò»Ð¡u\u0096LJú".length();
      char var10 = 24;
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var11.substring(++var17, var17 + var10);
         byte var10001 = -1;

         while (true) {
            byte[] var15 = var7.doFinal(var18.getBytes("ISO-8859-1"));
            String var26 = a(var15).intern();
            switch (var10001) {
               case 0:
                  var14[var12++] = var26;
                  if ((var17 += var10) >= var13) {
                     b = var14;
                     c = new ConcurrentHashMap();
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 2162642105374171901L;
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
                     long var30 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     var10001 = -1;
                     e = var30;
                     return;
                  }

                  var10 = var11.charAt(var17);
                  break;
               default:
                  var14[var12++] = var26;
                  if ((var17 += var10) < var13) {
                     var10 = var11.charAt(var17);
                     continue label37;
                  }

                  var11 = "úH\u0088ëHK³À¯E\u009c\u0085\u0093B¯\b¶&I<åsûÑ\u0091\u001c\r!Ü1,Ý(\fò¼»v¶ûâ\u0087zn\u0005HYÉb\u008a¬\":&\u000eì¡!¢\u0082ù\u0083\f>\u0014PÉ´¨\u008fÒs¿";
                  var13 = "úH\u0088ëHK³À¯E\u009c\u0085\u0093B¯\b¶&I<åsûÑ\u0091\u001c\r!Ü1,Ý(\fò¼»v¶ûâ\u0087zn\u0005HYÉb\u008a¬\":&\u000eì¡!¢\u0082ù\u0083\f>\u0014PÉ´¨\u008fÒs¿"
                     .length();
                  var10 = ' ';
                  var17 = -1;
            }

            var18 = var11.substring(++var17, var17 + var10);
            var10001 = 0;
         }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 27370;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])d.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/TW", var11);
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
      var10000 = c.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/TW" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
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
         case 0 -> 9;
         case 1 -> 12;
         case 2 -> 20;
         case 3 -> 0;
         case 4 -> 41;
         case 5 -> 16;
         case 6 -> 11;
         case 7 -> 2;
         case 8 -> 15;
         case 9 -> 49;
         case 10 -> 23;
         case 11 -> 6;
         case 12 -> 52;
         case 13 -> 21;
         case 14 -> 32;
         case 15 -> 31;
         case 16 -> 58;
         case 17 -> 1;
         case 18 -> 33;
         case 19 -> 34;
         case 20 -> 51;
         case 21 -> 57;
         case 22 -> 59;
         case 23 -> 47;
         case 24 -> 42;
         case 25 -> 8;
         case 26 -> 53;
         case 27 -> 22;
         case 28 -> 35;
         case 29 -> 48;
         case 30 -> 27;
         case 31 -> 25;
         case 32 -> 50;
         case 33 -> 36;
         case 34 -> 62;
         case 35 -> 26;
         case 36 -> 10;
         case 37 -> 3;
         case 38 -> 56;
         case 39 -> 7;
         case 40 -> 60;
         case 41 -> 28;
         case 42 -> 38;
         case 43 -> 39;
         case 44 -> 40;
         case 45 -> 5;
         case 46 -> 30;
         case 47 -> 63;
         case 48 -> 55;
         case 49 -> 13;
         case 50 -> 14;
         case 51 -> 29;
         case 52 -> 46;
         case 53 -> 43;
         case 54 -> 18;
         case 55 -> 4;
         case 56 -> 24;
         case 57 -> 37;
         case 58 -> 17;
         case 59 -> 45;
         case 60 -> 61;
         case 61 -> 44;
         case 62 -> 54;
         default -> 19;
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
      f[0] = "P,=|";
      f[1] = float.class;
      g[1] = "java/lang/Float";
      f[2] = "p_#T";
      f[3] = "\u001c<x\u0015\u0003";
      f[4] = int.class;
      g[4] = "java/lang/Integer";
      f[5] = "+&\"m\u000f\u0000 )3\"n\u000e+\"7x";
      f[6] = boolean.class;
      g[6] = "java/lang/Boolean";
      f[7] = "GPqTF\u000e\u0018_j)Lm\u0003D,CN\n@\u0019~)";
      f[8] = "Rd\u0001\u0018f\u0016\rk\u001aeIu\u0016p\\\u000fn\u0012U-\u000ee1\u0004\nh\u000e\u0006n\u000b\u0011\u0015";
      f[9] = "\u0001\u001f}\u000b46^\u0010fv1U\u0003\u0003f\u0018%m\u0006\u000ea\u000fXlW\u0016p\u000b`iZ\u0011gv";
      f[10] = "m\u000brG q2\u0004i:\u0005\u0012)\u001f/P(ujB}:wc5\u0007}Y(l.z";
      f[11] = "\u0005\u0017`Q\"*Z\u0018{,\fIA\u0003=F*.\u0002^o,";
      f[12] = "-+D(\u0006pt\"C(?t\u0017zF%G{j<\n.\u0007\u0015";
      f[13] = "Fl\u0001\u0017lF\u0019c\u001ajg%FaZZ1\u001f\u0010yXQ\u0000\u0019\u001aq_\u0018:NDz\u0013j";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, TW.class.getClassLoader());
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(386510019815451L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(386510019815451L, 0L);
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
            var23 = f(386510019815451L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'J' && var8 != 214 && var8 != '$' && var8 != 'P') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 242) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'r') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'J') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 214) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == '$') {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/TW" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
