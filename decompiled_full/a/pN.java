package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.Map.Entry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class pN {
   private static final Ov A;
   private static final Ov y;
   public static final eT g;
   public static final eT L;
   public static final eT K;
   public static final eT D;
   public static final eT u;
   public static final eT k;
   public static final eT e;
   public static final eT z;
   public static final eT d;
   public static final eT V;
   public static final eT q;
   private static final Map<CNH, eT> s;
   private static final long a = odd.rp(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   public static eT c(CNH param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/pN.a J
      // 03: ldc2_w 42190982614514
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 5889058111756055848
      // 0b: lload 1
      // 0c: invokedynamic ê (JJ)Z bsm=a/pN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifeq 41
      // 17: ifnonnull 35
      // 1a: goto 27
      // 1d: ldc2_w 5889300365258185425
      // 20: lload 1
      // 21: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/pN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: athrow
      // 27: getstatic a/pN.g La/eT;
      // 2a: areturn
      // 2b: ldc2_w 5889300365258185425
      // 2e: lload 1
      // 2f: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/pN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: getstatic a/pN.s Ljava/util/Map;
      // 38: aload 0
      // 39: getstatic a/pN.g La/eT;
      // 3c: invokeinterface java/util/Map.getOrDefault (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 41: checkcast a/eT
      // 44: areturn
      // try (8 -> 12): 13 a/Pl
      // try (11 -> 19): 19 a/Pl
   }

   public static boolean C(CNH param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/pN.a J
      // 03: ldc2_w 66235439972748
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 6756588306618464598
      // 0b: lload 1
      // 0c: invokedynamic ê (JJ)Z bsm=a/pN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: ifnull 44
      // 16: getstatic a/pN.s Ljava/util/Map;
      // 19: aload 0
      // 1a: invokeinterface java/util/Map.containsKey (Ljava/lang/Object;)Z 2
      // 1f: iload 3
      // 20: ifeq 41
      // 23: goto 30
      // 26: ldc2_w 6756777233540306607
      // 29: lload 1
      // 2a: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/pN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: ifeq 44
      // 33: goto 40
      // 36: ldc2_w 6756777233540306607
      // 39: lload 1
      // 3a: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/pN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: bipush 1
      // 41: goto 45
      // 44: bipush 0
      // 45: ireturn
      // try (8 -> 15): 16 a/Pl
      // try (10 -> 21): 22 a/Pl
   }

   static {
      long var11 = a ^ 12128335222948L;
      a();
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var11 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var0 = new long[5];
      int var4 = 0;
      String var5 = "f\"l\u0000Xÿ/\n£\"P\u008eÇ\n\u0016\u008e\u0080 îÆ\u009dþÊ\u0096";
      int var6 = "f\"l\u0000Xÿ/\n£\"P\u008eÇ\n\u0016\u008e\u0080 îÆ\u009dþÊ\u0096".length();
      byte var3 = 0;

      label24:
      while (true) {
         int var10001 = var3;
         var3 += 8;
         byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
         long[] var14 = var0;
         var10001 = var4++;
         long var18 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var20 = -1;

         while (true) {
            long var8 = var18;
            byte[] var10 = var1.doFinal(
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
            long var22 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var20) {
               case 0:
                  var14[var10001] = var22;
                  if (var3 >= var6) {
                     A = new Ov(0.25F, 0.25F, 0.0F);
                     y = new Ov(0.5F, 0.5F, 0.0F);
                     g = new eT(1.5, 0.03, 0.99F, 0.8F, false, Ls.x, 0.1F, 0.0, A);
                     L = g;
                     K = g;
                     D = new eT(0.5, 0.05, 0.99F, 0.8F, false, Ls.x, 0.1F, 20.0, A);
                     u = D;
                     k = new eT(0.7F, 0.07, 0.99F, 0.8F, false, Ls.x, 0.1F, 20.0, A);
                     e = new eT(2.5, 0.05, 0.99F, 0.99F, false, Ls.H, 0.1F, 0.0, y);
                     z = new eT(3.0, 0.05, 0.99F, 0.6F, false, Ls.H, 0.1F, 0.0, y);
                     d = new eT(3.15F, 0.05, 0.99F, 0.6F, false, Ls.H, 0.1F, 0.0, y);
                     V = new eT(1.5, 0.0, 1.0, 1.0, false, Ls.b, 0.0, 0.0, new Ov(0.3125F, 0.3125F, -0.15F));
                     q = new eT(0.0, 0.04, 0.98F, 0.99F, false, Ls.c, 0.0, 0.0, A);
                     Entry[] var15 = new Entry[(int)var0[0]];
                     var15[0] = Map.entry(LC.l, g);
                     var15[1] = Map.entry(LC.Mu, L);
                     var15[2] = Map.entry(LC.x, K);
                     var15[3] = Map.entry(LC.d, D);
                     var15[4] = Map.entry(LC.R, u);
                     var15[5] = Map.entry(LC.E, k);
                     var15[(int)var0[1]] = Map.entry(LC.M, e);
                     var15[(int)var0[2]] = Map.entry(LC.MG, z);
                     var15[(int)var0[4]] = Map.entry(LC.a, d);
                     var15[(int)var0[3]] = Map.entry(LC.X, V);
                     s = Map.ofEntries(var15);
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var22;
                  if (var3 < var6) {
                     continue label24;
                  }

                  var5 = "\u0083\\ÛiI\u0084¡ÌmüÅ\u008aµ!c\u008e";
                  var6 = "\u0083\\ÛiI\u0084¡ÌmüÅ\u008aµ!c\u008e".length();
                  var3 = 0;
            }

            byte var17 = var3;
            var3 += 8;
            var7 = var5.substring(var17, var3).getBytes("ISO-8859-1");
            var14 = var0;
            var10001 = var4++;
            var18 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var20 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      }

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 18;
         case 1 -> 39;
         case 2 -> 58;
         case 3 -> 27;
         case 4 -> 45;
         case 5 -> 3;
         case 6 -> 48;
         case 7 -> 26;
         case 8 -> 53;
         case 9 -> 32;
         case 10 -> 41;
         case 11 -> 10;
         case 12 -> 1;
         case 13 -> 19;
         case 14 -> 2;
         case 15 -> 43;
         case 16 -> 4;
         case 17 -> 0;
         case 18 -> 33;
         case 19 -> 22;
         case 20 -> 20;
         case 21 -> 31;
         case 22 -> 15;
         case 23 -> 50;
         case 24 -> 55;
         case 25 -> 56;
         case 26 -> 17;
         case 27 -> 49;
         case 28 -> 47;
         case 29 -> 40;
         case 30 -> 59;
         case 31 -> 8;
         case 32 -> 5;
         case 33 -> 13;
         case 34 -> 42;
         case 35 -> 30;
         case 36 -> 38;
         case 37 -> 51;
         case 38 -> 60;
         case 39 -> 29;
         case 40 -> 63;
         case 41 -> 57;
         case 42 -> 9;
         case 43 -> 24;
         case 44 -> 54;
         case 45 -> 46;
         case 46 -> 34;
         case 47 -> 44;
         case 48 -> 28;
         case 49 -> 21;
         case 50 -> 35;
         case 51 -> 61;
         case 52 -> 11;
         case 53 -> 16;
         case 54 -> 37;
         case 55 -> 25;
         case 56 -> 36;
         case 57 -> 12;
         case 58 -> 7;
         case 59 -> 62;
         case 60 -> 14;
         case 61 -> 23;
         case 62 -> 52;
         default -> 6;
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

      c[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      b[0] = "\nuq@";
      b[1] = boolean.class;
      c[1] = "java/lang/Boolean";
      b[2] = "@ T\f";
      b[3] = "\u0000\u001czV";
      b[4] = "f]pY/6mRa\u0016N8fYeL";
      b[5] = "e\u0001GTO5{\u0015D0n\n|\u001c_SP7<]_0";
      b[6] = "Xv\"3[D\u0003&q:`]a!+3\u0010K[e+0\f4[y.$\u001f\u000e\u001fy-8`";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, pN.class.getClassLoader());
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            b[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  b[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(318923190524687L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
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
            b[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(318923190524687L, 0L);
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
                  b[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(318923190524687L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 213 && var8 != 235 && var8 != 'Q' && var8 != 'L') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'J') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 234) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 213) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 235) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Q') {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/pN" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
