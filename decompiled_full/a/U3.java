package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class U3 extends UI<c7> {
   private final List<CJY> B;
   private final List<CJY> A;
   private static final long b = odd.tG(MethodHandles.lookup().lookupClass());
   private static final String c;
   private static final long d;
   private static final Object[] e = new Object[7];
   private static final String[] f = new String[7];

   public U3() {
      long var1 = b ^ 15355418329462L;
      super((int)d, De.Nk, c, c7::new);
      this.B = new ArrayList<>(4);
      this.A = new ArrayList<>(4);
   }

   protected void c(c7 param1, @Nullable z1 param2, boolean param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/U3.b J
      // 003: ldc2_w 2775920255371
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w -732309419489628867
      // 00c: lload 4
      // 00e: invokedynamic º (JJ)[Ljava/lang/String; bsm=a/U3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 6
      // 015: aload 0
      // 016: aload 6
      // 018: ifnonnull 17e
      // 01b: getfield a/U3.B Ljava/util/List;
      // 01e: invokeinterface java/util/List.clear ()V 1
      // 023: aload 2
      // 024: ifnull 16f
      // 027: goto 035
      // 02a: ldc2_w -732222551836233596
      // 02d: lload 4
      // 02f: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/U3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: athrow
      // 035: aload 2
      // 036: invokestatic a/zP.C (La/zr;)La/Nt;
      // 039: invokevirtual a/Nt.A ()Ljava/util/List;
      // 03c: astore 7
      // 03e: aload 7
      // 040: invokeinterface java/util/List.size ()I 1
      // 045: bipush 1
      // 046: isub
      // 047: istore 8
      // 049: iload 8
      // 04b: iflt 16a
      // 04e: aload 6
      // 050: ifnonnull 196
      // 053: aload 7
      // 055: invokeinterface java/util/List.size ()I 1
      // 05a: bipush 1
      // 05b: isub
      // 05c: iload 8
      // 05e: isub
      // 05f: istore 9
      // 061: iload 9
      // 063: aload 0
      // 064: getfield a/U3.A Ljava/util/List;
      // 067: invokeinterface java/util/List.size ()I 1
      // 06c: if_icmpge 08b
      // 06f: aload 0
      // 070: getfield a/U3.A Ljava/util/List;
      // 073: iload 9
      // 075: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 07a: checkcast a/CJY
      // 07d: goto 08c
      // 080: ldc2_w -732222551836233596
      // 083: lload 4
      // 085: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/U3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: athrow
      // 08b: aconst_null
      // 08c: astore 10
      // 08e: aload 10
      // 090: aload 6
      // 092: ifnonnull 0c8
      // 095: ifnonnull 0c6
      // 098: goto 0a6
      // 09b: ldc2_w -732222551836233596
      // 09e: lload 4
      // 0a0: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/U3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: athrow
      // 0a6: iload 9
      // 0a8: aload 7
      // 0aa: iload 8
      // 0ac: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0b1: checkcast a/Pg
      // 0b4: fconst_0
      // 0b5: invokestatic a/CJY.W (ILa/Pg;F)La/CJY;
      // 0b8: goto 0d8
      // 0bb: ldc2_w -732222551836233596
      // 0be: lload 4
      // 0c0: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/U3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: athrow
      // 0c6: aload 10
      // 0c8: aload 7
      // 0ca: iload 8
      // 0cc: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0d1: checkcast a/Pg
      // 0d4: fconst_0
      // 0d5: invokevirtual a/CJY.H (La/Pg;F)La/CJY;
      // 0d8: astore 11
      // 0da: aload 10
      // 0dc: aload 6
      // 0de: ifnonnull 12c
      // 0e1: ifnonnull 111
      // 0e4: goto 0f2
      // 0e7: ldc2_w -732222551836233596
      // 0ea: lload 4
      // 0ec: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/U3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: athrow
      // 0f2: aload 0
      // 0f3: getfield a/U3.A Ljava/util/List;
      // 0f6: aload 11
      // 0f8: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0fd: pop
      // 0fe: aload 6
      // 100: ifnull 12d
      // 103: goto 111
      // 106: ldc2_w -732222551836233596
      // 109: lload 4
      // 10b: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/U3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: athrow
      // 111: aload 0
      // 112: getfield a/U3.A Ljava/util/List;
      // 115: iload 9
      // 117: aload 11
      // 119: invokeinterface java/util/List.set (ILjava/lang/Object;)Ljava/lang/Object; 3
      // 11e: goto 12c
      // 121: ldc2_w -732222551836233596
      // 124: lload 4
      // 126: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/U3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: athrow
      // 12c: pop
      // 12d: aload 11
      // 12f: invokevirtual a/CJY.it ()Z
      // 132: aload 6
      // 134: ifnonnull 161
      // 137: ifeq 162
      // 13a: goto 148
      // 13d: ldc2_w -732222551836233596
      // 140: lload 4
      // 142: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/U3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: athrow
      // 148: aload 0
      // 149: getfield a/U3.B Ljava/util/List;
      // 14c: aload 11
      // 14e: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 153: goto 161
      // 156: ldc2_w -732222551836233596
      // 159: lload 4
      // 15b: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/U3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: athrow
      // 161: pop
      // 162: iinc 8 -1
      // 165: aload 6
      // 167: ifnull 049
      // 16a: aload 6
      // 16c: ifnull 186
      // 16f: aload 0
      // 170: goto 17e
      // 173: ldc2_w -732222551836233596
      // 176: lload 4
      // 178: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/U3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: athrow
      // 17e: getfield a/U3.A Ljava/util/List;
      // 181: invokeinterface java/util/List.clear ()V 1
      // 186: aload 1
      // 187: getfield a/c7.c La/LM;
      // 18a: aload 0
      // 18b: getfield a/U3.B Ljava/util/List;
      // 18e: invokedynamic applyAsInt ()Ljava/util/function/ToIntFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)I, a/CJY.AR ()I, (La/CJY;)I ]
      // 193: invokevirtual a/LM.N (Ljava/util/List;Ljava/util/function/ToIntFunction;)V
      // 196: aload 1
      // 197: aload 0
      // 198: getfield a/U3.B Ljava/util/List;
      // 19b: invokeinterface java/util/List.isEmpty ()Z 1
      // 1a0: aload 6
      // 1a2: ifnonnull 1dc
      // 1a5: ifeq 1db
      // 1a8: goto 1b6
      // 1ab: ldc2_w -732222551836233596
      // 1ae: lload 4
      // 1b0: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/U3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: athrow
      // 1b6: iload 3
      // 1b7: aload 6
      // 1b9: ifnonnull 1dc
      // 1bc: goto 1ca
      // 1bf: ldc2_w -732222551836233596
      // 1c2: lload 4
      // 1c4: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/U3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: athrow
      // 1ca: ifeq 1df
      // 1cd: goto 1db
      // 1d0: ldc2_w -732222551836233596
      // 1d3: lload 4
      // 1d5: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/U3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: athrow
      // 1db: bipush 1
      // 1dc: goto 1e0
      // 1df: bipush 0
      // 1e0: invokevirtual a/c7.J (Z)V
      // 1e3: return
      // try (8 -> 15): 16 a/Pl
      // try (40 -> 51): 51 a/Pl
      // try (57 -> 61): 62 a/Pl
      // try (60 -> 74): 74 a/Pl
      // try (86 -> 90): 91 a/Pl
      // try (89 -> 102): 103 a/Pl
      // try (95 -> 112): 113 a/Pl
      // try (118 -> 123): 124 a/Pl
      // try (122 -> 132): 133 a/Pl
      // try (141 -> 144): 145 a/Pl
      // try (157 -> 164): 165 a/Pl
      // try (163 -> 172): 173 a/Pl
      // try (169 -> 178): 179 a/Pl
   }

   static {
      d();
      long var5 = b ^ 124450102965164L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var9 = var7.doFinal("\u0092Ðm\u0090\u0096óÚY\u0093\u0001@wÔ66û".getBytes("ISO-8859-1"));
      String var12 = a(var9).intern();
      byte var10001 = -1;
      c = var12;
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -2533847989377587548L;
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
      long var14 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      var10001 = -1;
      d = var14;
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

   private static int i(long var0, long var2) {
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
         case 0 -> 13;
         case 1 -> 20;
         case 2 -> 53;
         case 3 -> 54;
         case 4 -> 58;
         case 5 -> 21;
         case 6 -> 11;
         case 7 -> 48;
         case 8 -> 17;
         case 9 -> 63;
         case 10 -> 59;
         case 11 -> 14;
         case 12 -> 12;
         case 13 -> 40;
         case 14 -> 18;
         case 15 -> 26;
         case 16 -> 62;
         case 17 -> 50;
         case 18 -> 46;
         case 19 -> 27;
         case 20 -> 56;
         case 21 -> 34;
         case 22 -> 10;
         case 23 -> 4;
         case 24 -> 30;
         case 25 -> 0;
         case 26 -> 16;
         case 27 -> 44;
         case 28 -> 22;
         case 29 -> 35;
         case 30 -> 37;
         case 31 -> 45;
         case 32 -> 1;
         case 33 -> 29;
         case 34 -> 32;
         case 35 -> 3;
         case 36 -> 33;
         case 37 -> 6;
         case 38 -> 57;
         case 39 -> 36;
         case 40 -> 9;
         case 41 -> 28;
         case 42 -> 55;
         case 43 -> 19;
         case 44 -> 8;
         case 45 -> 61;
         case 46 -> 47;
         case 47 -> 52;
         case 48 -> 23;
         case 49 -> 5;
         case 50 -> 24;
         case 51 -> 60;
         case 52 -> 15;
         case 53 -> 2;
         case 54 -> 39;
         case 55 -> 51;
         case 56 -> 31;
         case 57 -> 38;
         case 58 -> 7;
         case 59 -> 25;
         case 60 -> 41;
         case 61 -> 43;
         case 62 -> 49;
         default -> 42;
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

   private static void d() {
      e[0] = "]\u0017m]";
      e[1] = "\u000fX#0";
      e[2] = "\u0019UaJ";
      e[3] = "\t\u0017rbOc|7ym^,\u0001/jjWei";
      e[4] = "~JW4w%uEF{\u0016+~NB!";
      e[5] = "Sx\u0015\u000eC^\u0014~L\f{Ej\"\u0015C\u0012X\u000fbB\u0011\u000b$";
      e[6] = "\u000bdc]v5O2h?fXN3\u007f\u000eldIdj?t5Poy\u0003sbE^";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, U3.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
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
            var12 = j(331037120459735L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(331037120459735L, 0L);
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
            var23 = j(331037120459735L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 198 && var8 != 'B' && var8 != 'X' && var8 != 'u') {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 211) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 186) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 198) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'B') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'X') {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/U3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
