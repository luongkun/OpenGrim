package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

class TG extends Tf {
   private String T;
   final qy this$0;
   private static final long a = odd.pM(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final Object[] e = new Object[25];
   private static final String[] f = new String[25];

   private TG(qy var1) {
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
      this.T = "";
   }

   @Override
   public void F(_F param1, float param2, float param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/TG.a J
      // 03: ldc2_w 88227059316319
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w 6017630666470900948
      // 0c: lload 4
      // 0e: invokedynamic n (JJ)[Ljava/lang/String; bsm=a/TG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 6
      // 15: aload 6
      // 17: aload 0
      // 18: getfield a/TG.this$0 La/qy;
      // 1b: ldc2_w 6017842322149774958
      // 1e: lload 4
      // 20: invokedynamic b (Ljava/lang/Object;JJ)La/MY; bsm=a/TG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: ldc2_w 6018414192554126638
      // 28: lload 4
      // 2a: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/CharSequence; bsm=a/TG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: astore 7
      // 31: ifnull be
      // 34: aload 0
      // 35: getfield a/TG.T Ljava/lang/String;
      // 38: aload 7
      // 3a: invokevirtual java/lang/String.contentEquals (Ljava/lang/CharSequence;)Z
      // 3d: ifne 67
      // 40: goto 4e
      // 43: ldc2_w 6017392740227122298
      // 46: lload 4
      // 48: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/TG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: aload 0
      // 4f: aload 7
      // 51: invokeinterface java/lang/CharSequence.toString ()Ljava/lang/String; 1
      // 56: putfield a/TG.T Ljava/lang/String;
      // 59: goto 67
      // 5c: ldc2_w 6017392740227122298
      // 5f: lload 4
      // 61: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/TG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: ldc2_w 6017469319532843654
      // 6a: lload 4
      // 6c: invokedynamic n (JJ)La/ia; bsm=a/TG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: ldc2_w 6017879818911770001
      // 74: lload 4
      // 76: invokedynamic ë (Ljava/lang/Object;JJ)La/Lb; bsm=a/TG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: aload 1
      // 7c: aload 0
      // 7d: getfield a/TG.T Ljava/lang/String;
      // 80: fconst_0
      // 81: fconst_0
      // 82: fload 2
      // 83: fload 3
      // 84: aload 0
      // 85: getfield a/TG.this$0 La/qy;
      // 88: ldc2_w 6016915417184334527
      // 8b: lload 4
      // 8d: invokedynamic b (Ljava/lang/Object;JJ)La/Mk; bsm=a/TG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: ldc2_w 6017791824896836537
      // 95: lload 4
      // 97: invokedynamic ë (Ljava/lang/Object;JJ)F bsm=a/TG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: aload 0
      // 9d: getfield a/TG.this$0 La/qy;
      // a0: ldc2_w 6017578189514318952
      // a3: lload 4
      // a5: invokedynamic b (Ljava/lang/Object;JJ)La/Mk; bsm=a/TG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: ldc2_w 6017791824896836537
      // ad: lload 4
      // af: invokedynamic ë (Ljava/lang/Object;JJ)F bsm=a/TG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4: ldc2_w 6017700926784517564
      // b7: lload 4
      // b9: invokedynamic ë (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;FFFFFFJJ)V bsm=a/TG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: return
      // try (18 -> 24): 25 a/Pl
      // try (19 -> 33): 34 a/Pl
   }

   @Override
   public String toString() {
      long var1 = a ^ 38305523100804L;
      return b;
   }

   static {
      b();
      long var0 = a ^ 117959877254738L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("\u009a\u0002M=\u0087Ì\u0003ä\u0096\u0004¥C\t;<Á".getBytes("ISO-8859-1"));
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

   private static int e(long var0, long var2) {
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
         case 0 -> 50;
         case 1 -> 60;
         case 2 -> 40;
         case 3 -> 38;
         case 4 -> 55;
         case 5 -> 35;
         case 6 -> 2;
         case 7 -> 57;
         case 8 -> 48;
         case 9 -> 12;
         case 10 -> 18;
         case 11 -> 7;
         case 12 -> 17;
         case 13 -> 61;
         case 14 -> 19;
         case 15 -> 9;
         case 16 -> 6;
         case 17 -> 39;
         case 18 -> 21;
         case 19 -> 13;
         case 20 -> 33;
         case 21 -> 4;
         case 22 -> 0;
         case 23 -> 3;
         case 24 -> 11;
         case 25 -> 36;
         case 26 -> 15;
         case 27 -> 16;
         case 28 -> 43;
         case 29 -> 56;
         case 30 -> 23;
         case 31 -> 29;
         case 32 -> 51;
         case 33 -> 58;
         case 34 -> 42;
         case 35 -> 28;
         case 36 -> 26;
         case 37 -> 8;
         case 38 -> 63;
         case 39 -> 37;
         case 40 -> 24;
         case 41 -> 22;
         case 42 -> 31;
         case 43 -> 44;
         case 44 -> 5;
         case 45 -> 53;
         case 46 -> 45;
         case 47 -> 41;
         case 48 -> 14;
         case 49 -> 54;
         case 50 -> 34;
         case 51 -> 59;
         case 52 -> 62;
         case 53 -> 1;
         case 54 -> 27;
         case 55 -> 10;
         case 56 -> 20;
         case 57 -> 52;
         case 58 -> 25;
         case 59 -> 49;
         case 60 -> 46;
         case 61 -> 32;
         case 62 -> 47;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      e[0] = "\u001d^\u000bt";
      e[1] = "-H#\u0004";
      e[2] = "P$o\u0015";
      e[3] = "\u0010\u0001#\t";
      e[4] = "pMGg";
      e[5] = "k\u0000\u0015'\u0003.`\u000f\u0004h~6s\b\r!";
      e[6] = float.class;
      f[6] = "java/lang/Float";
      e[7] = void.class;
      f[7] = "java/lang/Void";
      e[8] = "\u0001y\u0004B";
      e[9] = "\u000bl\u000bC\u0015\n\u0000c\u001a\fx\u000e\u0000\u007f.GJ\u0013\u0004c\u001eG";
      e[10] = "\u0018y\f?";
      e[11] = "\r2O\u0002";
      e[12] = "T\u0004y\u0007";
      e[13] = "j)W([&\u001f\t\\'Jib\u0011O C \n";
      e[14] = "e/P\u0000a\u001bn AO\u0000\u0015e+E\u0015";
      e[15] = "\u000f2$a\"\u0011\nq``D22s~~{\u001e\u000e&x|)\u007f";
      e[16] = "\u000eL\u001cNpr\u0014\n\u000e%\bL\u000eL\u001cNpr\u0014\n\u000e%";
      e[17] = "\t!\u000e\u0011[Z\u000fy\u0017F*\u000e6|\rHEW\u000f?\u001b\u001aVg\t9\u0015E\u001a^J/GV*";
      e[18] = "z1GT\u0003-z9N\u0014qtJrK\u0012\u0011js#\u0016JK\u0015";
      e[19] = "{\u0005}\u0006\u0003\u000e2\u0001j\u00003s\u001b8\"\u001d\u0002\u000b=Hg\bYN";
      e[20] = "H\bF+\u0007w\r\u001d\u001dnxYqN\u001cs\u00197O\f\u0011~\u0004\u0007";
      e[21] = "\bd\u0013\u0003gxV1\u0015M\u001co2oGJgsN.\u0011\u001d`\n\t7\u0016N\u007fl\n9M\u0015\u001c6Y5KC\"tT8Vs aS5\u001aMbl^(*OwkSd\u0014\rzfNT\u0016\u0018}k\u0002jT\u0015pv2hA\u0012}:\f*L\u001f`\n\u000e?K\u0012,4L2F\u000f\u001c7\b)E\u000bxtJeVs";
      e[22] = "c%WIdKycE\"\u0019u<-\u0004R!\u0007bx\u0002\u001cZ";
      e[23] = "vTh\u0016S|?P\u007f\u0010c\u0001,i3\b\\;)\u00076K\u0018:";
      e[24] = "O\u000fI\u0000\u0001\u0004\u0006\u000b^\u00061y\u00102\u0016\u001b\u0000\u0001\tBS\u000e[D";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, TG.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(1017766477937180L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(1017766477937180L, 0L);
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
            var23 = f(1017766477937180L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'b' && var8 != 216 && var8 != 198 && var8 != 'A') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 235) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'n') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'b') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 216) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 198) {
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
         throw new RuntimeException("a/TG" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
