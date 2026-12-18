package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public enum W {
   private static final long a = odd.vs(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final Object[] c = new Object[7];
   private static final String[] d = new String[7];

   public static void T(List<? extends m2> param0, yR param1, pD param2, pD param3, float param4, float param5, float param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/W.a J
      // 003: ldc2_w 79839650866701
      // 006: lxor
      // 007: lstore 7
      // 009: ldc2_w 4903045445422908365
      // 00c: lload 7
      // 00e: invokedynamic ¢ (JJ)I bsm=a/W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: istore 9
      // 015: aload 0
      // 016: invokeinterface java/util/List.isEmpty ()Z 1
      // 01b: ifeq 02a
      // 01e: return
      // 01f: ldc2_w 4903288098168901160
      // 022: lload 7
      // 024: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: athrow
      // 02a: invokestatic a/ia.N ()La/ia;
      // 02d: invokeinterface a/ia.R ()La/nf; 1
      // 032: astore 10
      // 034: aload 10
      // 036: invokeinterface a/nf.S ()La/s1; 1
      // 03b: astore 11
      // 03d: aload 10
      // 03f: invokeinterface a/nf.O ()La/wl; 1
      // 044: astore 12
      // 046: invokestatic a/Rc.I ()La/C0D;
      // 049: astore 13
      // 04b: aload 13
      // 04d: getstatic a/a2.C La/CPq;
      // 050: aload 1
      // 051: aload 2
      // 052: invokestatic a/a2.T (La/yR;La/pD;)La/Ey;
      // 055: getstatic a/i3.o La/i3;
      // 058: invokevirtual a/C0D.x (La/CPq;La/Ey;La/i3;)La/bT;
      // 05b: astore 14
      // 05d: aload 3
      // 05e: ifnonnull 070
      // 061: aconst_null
      // 062: goto 085
      // 065: ldc2_w 4903288098168901160
      // 068: lload 7
      // 06a: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: athrow
      // 070: aload 13
      // 072: getstatic a/a2.C La/CPq;
      // 075: getstatic a/W.b Ljava/lang/String;
      // 078: invokestatic a/Fh.h (Ljava/lang/String;)La/yR;
      // 07b: aload 3
      // 07c: invokestatic a/a2.T (La/yR;La/pD;)La/Ey;
      // 07f: getstatic a/i3.o La/i3;
      // 082: invokevirtual a/C0D.x (La/CPq;La/Ey;La/i3;)La/bT;
      // 085: astore 15
      // 087: aload 0
      // 088: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 08d: astore 16
      // 08f: aload 16
      // 091: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 096: ifeq 164
      // 099: aload 16
      // 09b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0a0: checkcast a/m2
      // 0a3: astore 17
      // 0a5: iload 9
      // 0a7: ifeq 169
      // 0aa: aload 17
      // 0ac: fload 6
      // 0ae: invokevirtual a/m2.k (F)La/mz;
      // 0b1: astore 18
      // 0b3: iload 9
      // 0b5: ifeq 13a
      // 0b8: aload 12
      // 0ba: aload 18
      // 0bc: getfield a/mz.l D
      // 0bf: ldc2_w 0.5
      // 0c2: dsub
      // 0c3: aload 18
      // 0c5: getfield a/mz.W D
      // 0c8: ldc2_w 0.5
      // 0cb: dsub
      // 0cc: aload 18
      // 0ce: getfield a/mz.T D
      // 0d1: ldc2_w 0.5
      // 0d4: dsub
      // 0d5: aload 18
      // 0d7: getfield a/mz.l D
      // 0da: ldc2_w 0.5
      // 0dd: dadd
      // 0de: aload 18
      // 0e0: getfield a/mz.W D
      // 0e3: ldc2_w 0.5
      // 0e6: dadd
      // 0e7: aload 18
      // 0e9: getfield a/mz.T D
      // 0ec: ldc2_w 0.5
      // 0ef: dadd
      // 0f0: invokeinterface a/wl.y (DDDDDD)Z 13
      // 0f5: ifne 119
      // 0f8: goto 106
      // 0fb: ldc2_w 4903288098168901160
      // 0fe: lload 7
      // 100: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: athrow
      // 106: iload 9
      // 108: ifne 08f
      // 10b: goto 119
      // 10e: ldc2_w 4903288098168901160
      // 111: lload 7
      // 113: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: athrow
      // 119: aload 17
      // 11b: aload 14
      // 11d: aload 11
      // 11f: fload 6
      // 121: iload 9
      // 123: ifeq 155
      // 126: getstatic a/od.T La/od;
      // 129: invokevirtual a/m2.s (La/bT;La/s1;FLa/od;)V
      // 12c: goto 13a
      // 12f: ldc2_w 4903288098168901160
      // 132: lload 7
      // 134: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: athrow
      // 13a: aload 15
      // 13c: ifnull 15f
      // 13f: aload 17
      // 141: aload 15
      // 143: aload 11
      // 145: fload 6
      // 147: goto 155
      // 14a: ldc2_w 4903288098168901160
      // 14d: lload 7
      // 14f: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: athrow
      // 155: getstatic a/od.T La/od;
      // 158: fload 4
      // 15a: fload 5
      // 15c: invokevirtual a/m2.z (La/bT;La/s1;FLa/od;FF)V
      // 15f: iload 9
      // 161: ifne 08f
      // 164: aload 13
      // 166: invokestatic a/Rc.e (La/C0D;)V
      // 169: return
      // try (8 -> 12): 12 a/Pl
      // try (35 -> 39): 39 a/Pl
      // try (68 -> 97): 98 a/Pl
      // try (70 -> 104): 105 a/Pl
      // try (109 -> 117): 118 a/Pl
      // try (122 -> 128): 129 a/Pl
   }

   static {
      a();
      long var0 = a ^ 25441368761785L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("³6Â\"Ä]²\u0010".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      b = var5;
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

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 61;
         case 1 -> 7;
         case 2 -> 32;
         case 3 -> 50;
         case 4 -> 1;
         case 5 -> 3;
         case 6 -> 27;
         case 7 -> 25;
         case 8 -> 31;
         case 9 -> 51;
         case 10 -> 26;
         case 11 -> 16;
         case 12 -> 35;
         case 13 -> 15;
         case 14 -> 59;
         case 15 -> 36;
         case 16 -> 48;
         case 17 -> 11;
         case 18 -> 22;
         case 19 -> 42;
         case 20 -> 38;
         case 21 -> 0;
         case 22 -> 19;
         case 23 -> 39;
         case 24 -> 29;
         case 25 -> 57;
         case 26 -> 5;
         case 27 -> 47;
         case 28 -> 58;
         case 29 -> 8;
         case 30 -> 45;
         case 31 -> 18;
         case 32 -> 62;
         case 33 -> 12;
         case 34 -> 21;
         case 35 -> 17;
         case 36 -> 30;
         case 37 -> 13;
         case 38 -> 9;
         case 39 -> 49;
         case 40 -> 53;
         case 41 -> 20;
         case 42 -> 55;
         case 43 -> 56;
         case 44 -> 28;
         case 45 -> 54;
         case 46 -> 10;
         case 47 -> 33;
         case 48 -> 60;
         case 49 -> 2;
         case 50 -> 52;
         case 51 -> 40;
         case 52 -> 41;
         case 53 -> 43;
         case 54 -> 24;
         case 55 -> 34;
         case 56 -> 23;
         case 57 -> 37;
         case 58 -> 46;
         case 59 -> 6;
         case 60 -> 4;
         case 61 -> 44;
         case 62 -> 14;
         default -> 63;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      c[0] = "\u007fz5";
      c[1] = "IhqP";
      c[2] = "mYS)";
      c[3] = int.class;
      d[3] = "java/lang/Integer";
      c[4] = "ZSt\t$\u0012Q\\eFE\u001cZWa\u001c";
      c[5] = " `Oq4>}`\u001b}]o\u00199Ga8b&oQx%\u0005";
      c[6] = "v$>:e,n!i@f\u001dex$%syb**@v%m%)$qwc@";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, W.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(285250117264315L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(285250117264315L, 0L);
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
                  c[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(285250117264315L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'W' && var8 != 'h' && var8 != 'A' && var8 != 'n') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 208) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 162) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'W') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'h') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'A') {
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
         throw new RuntimeException("a/W" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
