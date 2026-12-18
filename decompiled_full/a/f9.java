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

public enum f9 {
   q,
   K,
   g,
   U,
   B,
   c;

   private final String G;
   private final boolean m;
   private static final long a = odd.pY(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] d = new Object[12];
   private static final String[] e = new String[12];

   f9(String var3, boolean var4) {
      this.G = var3;
      this.m = var4;
   }

   public String n() {
      return this.G;
   }

   public boolean M() {
      return this.m;
   }

   public static f9 R(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/f9.a J
      // 03: ldc2_w 95248572050305
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -1435077865656158018
      // 0b: lload 1
      // 0c: invokedynamic À (JJ)Z bsm=a/f9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: ldc2_w -1435020994129563501
      // 14: lload 1
      // 15: invokedynamic À (JJ)[La/f9; bsm=a/f9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: astore 4
      // 1c: istore 3
      // 1d: aload 4
      // 1f: arraylength
      // 20: istore 5
      // 22: bipush 0
      // 23: istore 6
      // 25: iload 6
      // 27: iload 5
      // 29: if_icmpge 64
      // 2c: aload 4
      // 2e: iload 6
      // 30: aaload
      // 31: astore 7
      // 33: iload 3
      // 34: ifne 60
      // 37: aload 7
      // 39: getfield a/f9.G Ljava/lang/String;
      // 3c: aload 0
      // 3d: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 40: ifeq 5d
      // 43: goto 50
      // 46: ldc2_w -1435235846300165450
      // 49: lload 1
      // 4a: invokedynamic À (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: aload 7
      // 52: areturn
      // 53: ldc2_w -1435235846300165450
      // 56: lload 1
      // 57: invokedynamic À (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/f9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: iinc 6 1
      // 60: iload 3
      // 61: ifeq 25
      // 64: new java/lang/IllegalArgumentException
      // 67: dup
      // 68: aconst_null
      // 69: pop
      // 6a: aconst_null
      // 6b: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 6e: athrow
      // try (24 -> 31): 32 java/lang/IllegalArgumentException
      // try (26 -> 38): 38 java/lang/IllegalArgumentException
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var14 = a ^ 80808522395807L;
      long var16 = var14 ^ 46264435338733L;
      a();
      Cipher var6;
      Cipher var10000 = var6 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var7 = 1; var7 < 8; var7++) {
         var10003[var7] = (byte)(var14 << var7 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var5 = new String[12];
      int var11 = 0;
      String var10 = "X\u0011´o¬|\u000bÀ\bÖ\u0012¨\u0089ß\u001a\u0001#\b\u0015ì²ÛÚ©FÕ\b\u0099~æs=\u009c\u001eV\b\u0019ê¼\u0082NºÞÅ\bê'`Õ\u0017Î\u0086\u0087\bL4\u001fqÌ è\u008c\b\u0006ÀµÒx\u0003[/\bÖ½ðwH\u0094g©\b\u0000däèåÀm\u001f";
      int var12 = "X\u0011´o¬|\u000bÀ\bÖ\u0012¨\u0089ß\u001a\u0001#\b\u0015ì²ÛÚ©FÕ\b\u0099~æs=\u009c\u001eV\b\u0019ê¼\u0082NºÞÅ\bê'`Õ\u0017Î\u0086\u0087\bL4\u001fqÌ è\u008c\b\u0006ÀµÒx\u0003[/\bÖ½ðwH\u0094g©\b\u0000däèåÀm\u001f"
         .length();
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
                     long var2 = 9016718315048321719L;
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
                     b = var32;
                     q = new f9(var5[4], false);
                     K = new f9(var5[8], false);
                     g = new f9(var5[10], false);
                     U = new f9(var5[1], false);
                     B = new f9(var5[11], true);
                     c = new f9(var5[3], true);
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

                  var10 = "ºV\u008bgÇ\u000e\u001fä\bgXQ«áÙ\u000bö";
                  var12 = "ºV\u008bgÇ\u000e\u001fä\bgXQ«áÙ\u000bö".length();
                  var9 = '\b';
                  var19 = -1;
            }

            var20 = var10.substring(++var19, var19 + var9);
            var10001 = 0;
         }
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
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
         case 0 -> 13;
         case 1 -> 15;
         case 2 -> 58;
         case 3 -> 40;
         case 4 -> 12;
         case 5 -> 28;
         case 6 -> 41;
         case 7 -> 11;
         case 8 -> 46;
         case 9 -> 7;
         case 10 -> 35;
         case 11 -> 14;
         case 12 -> 49;
         case 13 -> 61;
         case 14 -> 25;
         case 15 -> 2;
         case 16 -> 8;
         case 17 -> 55;
         case 18 -> 5;
         case 19 -> 10;
         case 20 -> 60;
         case 21 -> 19;
         case 22 -> 62;
         case 23 -> 50;
         case 24 -> 48;
         case 25 -> 9;
         case 26 -> 6;
         case 27 -> 32;
         case 28 -> 45;
         case 29 -> 34;
         case 30 -> 43;
         case 31 -> 24;
         case 32 -> 1;
         case 33 -> 27;
         case 34 -> 21;
         case 35 -> 0;
         case 36 -> 51;
         case 37 -> 26;
         case 38 -> 31;
         case 39 -> 29;
         case 40 -> 53;
         case 41 -> 23;
         case 42 -> 44;
         case 43 -> 20;
         case 44 -> 33;
         case 45 -> 4;
         case 46 -> 54;
         case 47 -> 36;
         case 48 -> 56;
         case 49 -> 47;
         case 50 -> 52;
         case 51 -> 22;
         case 52 -> 39;
         case 53 -> 38;
         case 54 -> 42;
         case 55 -> 3;
         case 56 -> 30;
         case 57 -> 16;
         case 58 -> 63;
         case 59 -> 37;
         case 60 -> 17;
         case 61 -> 57;
         case 62 -> 18;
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

      e[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      d[0] = "H\u0012u\u000e";
      d[1] = "_\u0014x5q.*4s:`aK:x1d;?";
      d[2] = "\u001c\u000b<P/v|";
      d[3] = "\u000f\n#t|J\u0004\u00052;\u001bJ\t\u000e2t>g\u0017\f x7H\u0011.-v7V\u0011\u0002:{";
      d[4] = "\u0019H]:RDy";
      d[5] = "s8<\u0007";
      d[6] = boolean.class;
      e[6] = "java/lang/Boolean";
      d[7] = "\fh\u0010\u000fP.\u0007g\u0001@1 \fl\u0005\u001a";
      d[8] = "Xx\br\u0002;L'\b\u0017\u001fZ@!\u000e*]bV|N\u0017_0Lk\bl\u00070_$w";
      d[9] = "SC3S\nqG\u001c36\u0005\u0010\u0003\u001arO\u001d-\u0000Y4_l*\u0002\u001f5GQ)AY%6";
      d[10] = "\u001fa\u0011\rc1\u000b>\u0011h{9\u0011~\u0003\u0013\u0005k\u001f}\u001f\u0017~3\u001fnPh";
      d[11] = "SVS\t\u0005\u0003\r\u000f\u0000\fx\u001boQ\u0005[@\u0007T\u0011\u0002\n\u001fx";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4], false, f9.class.getClassLoader());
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
            var12 = b(536225037387602L, 0L);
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
            var23 = b(536225037387602L, 0L);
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
            var23 = b(536225037387602L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'k' && var8 != 170 && var8 != 'w' && var8 != 203) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 246) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 192) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'k') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 170) {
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
         throw new RuntimeException("a/f9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
