package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public enum w8 {
   r,
   m,
   C,
   b,
   u,
   K;

   private final int G;
   private final int Q;
   private static final long a = odd.Ap(MethodHandles.lookup().lookupClass());
   private static final long c;
   private static final Object[] d = new Object[7];
   private static final String[] e = new String[7];

   w8(int var3, int var4) {
      this.G = var3;
      this.Q = var4;
   }

   public static w8 q(CNw param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/w8.a J
      // 03: ldc2_w 108197732425366
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4115204119797004846
      // 0b: lload 1
      // 0c: invokedynamic û (JJ)Ljava/lang/String; bsm=a/w8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: getstatic a/CFq.M [I
      // 15: aload 3
      // 16: ifnonnull 80
      // 19: aload 0
      // 1a: invokevirtual a/CNw.Q ()La/Pu;
      // 1d: invokevirtual a/Pu.ordinal ()I
      // 20: iaload
      // 21: tableswitch 37 1 3 57 63 92
      // 3c: ldc2_w -4115388536194795604
      // 3f: lload 1
      // 40: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/w8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: new java/lang/MatchException
      // 49: dup
      // 4a: aconst_null
      // 4b: aconst_null
      // 4c: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 4f: athrow
      // 50: ldc2_w -4115388536194795604
      // 53: lload 1
      // 54: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/w8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: getstatic a/w8.K La/w8;
      // 5d: goto c7
      // 60: aload 0
      // 61: invokevirtual a/CNw.N ()I
      // 64: ifle 77
      // 67: getstatic a/w8.u La/w8;
      // 6a: goto c7
      // 6d: ldc2_w -4115388536194795604
      // 70: lload 1
      // 71: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/w8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: athrow
      // 77: getstatic a/w8.b La/w8;
      // 7a: goto c7
      // 7d: getstatic a/CFq.x [I
      // 80: aload 0
      // 81: invokevirtual a/CNw.x ()La/ac;
      // 84: invokevirtual a/ac.ordinal ()I
      // 87: iaload
      // 88: tableswitch 28 1 3 48 54 60
      // a4: new java/lang/MatchException
      // a7: dup
      // a8: aconst_null
      // a9: aconst_null
      // aa: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // ad: athrow
      // ae: ldc2_w -4115388536194795604
      // b1: lload 1
      // b2: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/w8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7: athrow
      // b8: getstatic a/w8.r La/w8;
      // bb: goto c7
      // be: getstatic a/w8.m La/w8;
      // c1: goto c7
      // c4: getstatic a/w8.C La/w8;
      // c7: areturn
      // try (8 -> 16): 16 java/lang/MatchException
      // try (11 -> 26): 26 java/lang/MatchException
      // try (32 -> 37): 37 java/lang/MatchException
      // try (44 -> 55): 55 java/lang/MatchException
   }

   public int S() {
      return this.G;
   }

   public int K() {
      return this.Q;
   }

   public boolean R() {
      long var1 = a ^ 109966621852605L;
      String var3 = a<"û">(2002093903200671993L, var1);

      try {
         if (var3 != null) {
            return (boolean)this.Q;
         }

         if (this.Q != 0) {
            return true;
         }
      } catch (MatchException var4) {
         throw a<"û">(var4, 2001908901680917127L, var1);
      }

      return false;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var14 = a ^ 10476094136943L;
      long var16 = var14 ^ 112602862308384L;
      a();
      Cipher var6;
      Cipher var10000 = var6 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var7 = 1; var7 < 8; var7++) {
         var10003[var7] = (byte)(var14 << var7 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var5 = new String[6];
      int var11 = 0;
      String var10 = "\u000bà_§\u0094\u001eC\u009c\b¾-Ç\u008fÒÙ!ò\b2q\u0099ø\u0015\b\u0087D\b\u0098\u0093\u0005í~Ò4\u0084";
      int var12 = "\u000bà_§\u0094\u001eC\u009c\b¾-Ç\u008fÒÙ!ò\b2q\u0099ø\u0015\b\u0087D\b\u0098\u0093\u0005í~Ò4\u0084".length();
      char var9 = '\b';
      int var19 = -1;

      label37:
      while (true) {
         String var20 = var10.substring(++var19, var19 + var9);
         byte var10001 = -1;

         while (true) {
            byte[] var13 = var6.doFinal(var20.getBytes("ISO-8859-1"));
            String var28 = a(var13).intern();
            switch (var10001) {
               case 0:
                  var5[var11++] = var28;
                  if ((var19 += var9) >= var12) {
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -8082635505677745167L;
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
                     long var32 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     var10001 = -1;
                     c = var32;
                     r = new w8(0, 0);
                     m = new w8(1, 1);
                     C = new w8(1, 1);
                     b = new w8(3, 2);
                     u = new w8(3, 2);
                     K = new w8(2, 0);
                     return;
                  }

                  var9 = var10.charAt(var19);
                  break;
               default:
                  var5[var11++] = var28;
                  if ((var19 += var9) < var12) {
                     var9 = var10.charAt(var19);
                     continue label37;
                  }

                  var10 = "ÚµëOÃ°+\u0095ç\u0007{À¾Ëùu\u0010\u0090÷µk½ÿlf5@PGÒ\fK\u009e";
                  var12 = "ÚµëOÃ°+\u0095ç\u0007{À¾Ëùu\u0010\u0090÷µk½ÿlf5@PGÒ\fK\u009e".length();
                  var9 = 16;
                  var19 = -1;
            }

            var20 = var10.substring(++var19, var19 + var9);
            var10001 = 0;
         }
      }
   }

   private static MatchException a(MatchException var0) {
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

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (e[var4] != null) {
         return var4;
      }

      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 23;
         case 1 -> 45;
         case 2 -> 37;
         case 3 -> 7;
         case 4 -> 2;
         case 5 -> 17;
         case 6 -> 36;
         case 7 -> 44;
         case 8 -> 43;
         case 9 -> 22;
         case 10 -> 54;
         case 11 -> 19;
         case 12 -> 5;
         case 13 -> 61;
         case 14 -> 56;
         case 15 -> 52;
         case 16 -> 60;
         case 17 -> 30;
         case 18 -> 28;
         case 19 -> 20;
         case 20 -> 33;
         case 21 -> 4;
         case 22 -> 0;
         case 23 -> 38;
         case 24 -> 11;
         case 25 -> 59;
         case 26 -> 51;
         case 27 -> 10;
         case 28 -> 31;
         case 29 -> 16;
         case 30 -> 42;
         case 31 -> 63;
         case 32 -> 27;
         case 33 -> 41;
         case 34 -> 8;
         case 35 -> 1;
         case 36 -> 35;
         case 37 -> 15;
         case 38 -> 34;
         case 39 -> 32;
         case 40 -> 57;
         case 41 -> 13;
         case 42 -> 21;
         case 43 -> 9;
         case 44 -> 58;
         case 45 -> 62;
         case 46 -> 18;
         case 47 -> 49;
         case 48 -> 55;
         case 49 -> 3;
         case 50 -> 26;
         case 51 -> 50;
         case 52 -> 40;
         case 53 -> 29;
         case 54 -> 6;
         case 55 -> 47;
         case 56 -> 46;
         case 57 -> 25;
         case 58 -> 53;
         case 59 -> 48;
         case 60 -> 14;
         case 61 -> 39;
         case 62 -> 12;
         default -> 24;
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

      e[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      d[0] = "z\u0019^]";
      d[1] = "g\u0006.*gBl\t?e\u0004Oy\u00040\u000e1Mh\u0017,\"&@";
      d[2] = "IXHU";
      d[3] = "@q\u0012Iz,K~\u0003\u0006\u00074Xy\nO";
      d[4] = "\u0010\u0018A}\u0012/\u001b\u0017P2s!\u0010\u001cTh";
      d[5] = "|5\u001d\u007f\n{,a\u001a\u001c\u0003Fh#\u001e\u007f\n6+ X\u001c\u0012;+=ElQ8m^";
      d[6] = "g\u0001G\u0004x\u001acBR\u0012D7^IH\u000f}\u00177\fM\u0002(~";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4], false, w8.class.getClassLoader());
            d[var4] = var5;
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = e[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            d[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  d[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(287223464490224L, 0L);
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = e[var4];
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
            d[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(287223464490224L, 0L);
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
                  d[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(287223464490224L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 192 && var8 != 218 && var8 != 'w' && var8 != 211) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 196) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 251) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 192) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 218) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'w') {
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
         throw new RuntimeException("a/w8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
