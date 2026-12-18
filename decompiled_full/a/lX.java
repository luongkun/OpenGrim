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

class lX extends Vb {
   final qC this$0;
   private static final long a = odd.HV(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[23];
   private static final String[] c = new String[23];

   private lX(qC var1) {
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
   }

   @Override
   protected boolean Z() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/lX.a J
      // 003: ldc2_w 2831653554687
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 24554848306582
      // 00d: lxor
      // 00e: lstore 3
      // 00f: pop2
      // 010: ldc2_w 4968155763807701374
      // 013: lload 1
      // 014: invokedynamic ¥ (JJ)I bsm=a/lX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019: istore 5
      // 01b: aload 0
      // 01c: iload 5
      // 01e: ifne 065
      // 021: getfield a/lX.this$0 La/qC;
      // 024: ldc2_w 4968982174985700142
      // 027: lload 1
      // 028: invokedynamic i (Ljava/lang/Object;JJ)La/cJ; bsm=a/lX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: ifnonnull 064
      // 030: goto 03d
      // 033: ldc2_w 4968302202789971067
      // 036: lload 1
      // 037: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/lX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: athrow
      // 03d: aload 0
      // 03e: getfield a/lX.this$0 La/qC;
      // 041: lload 3
      // 042: bipush 1
      // 043: anewarray 60
      // 046: dup_x2
      // 047: dup_x2
      // 048: pop
      // 049: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 04c: bipush 0
      // 04d: swap
      // 04e: aastore
      // 04f: ldc2_w 4968640853247786697
      // 052: lload 1
      // 053: invokedynamic i (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/lX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: bipush 0
      // 059: ireturn
      // 05a: ldc2_w 4968302202789971067
      // 05d: lload 1
      // 05e: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/lX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: athrow
      // 064: aload 0
      // 065: getfield a/lX.this$0 La/qC;
      // 068: ldc2_w 4968921936532815649
      // 06b: lload 1
      // 06c: invokedynamic Û (Ljava/lang/Object;JJ)La/Le; bsm=a/lX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: astore 6
      // 073: aload 0
      // 074: getfield a/lX.this$0 La/qC;
      // 077: ldc2_w 4968054359463322145
      // 07a: lload 1
      // 07b: invokedynamic Û (Ljava/lang/Object;JJ)La/Le; bsm=a/lX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: astore 7
      // 082: aload 6
      // 084: iload 5
      // 086: ifne 09b
      // 089: ifnull 0b0
      // 08c: goto 099
      // 08f: ldc2_w 4968302202789971067
      // 092: lload 1
      // 093: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/lX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: athrow
      // 099: aload 7
      // 09b: iload 5
      // 09d: ifne 0be
      // 0a0: ifnonnull 0bc
      // 0a3: goto 0b0
      // 0a6: ldc2_w 4968302202789971067
      // 0a9: lload 1
      // 0aa: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/lX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: athrow
      // 0b0: bipush 0
      // 0b1: ireturn
      // 0b2: ldc2_w 4968302202789971067
      // 0b5: lload 1
      // 0b6: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/lX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: athrow
      // 0bc: aload 6
      // 0be: ldc2_w 4968820055010617232
      // 0c1: lload 1
      // 0c2: invokedynamic i (Ljava/lang/Object;JJ)F bsm=a/lX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: aload 0
      // 0c8: getfield a/lX.this$0 La/qC;
      // 0cb: iload 5
      // 0cd: ifne 118
      // 0d0: ldc2_w 4968671529755320873
      // 0d3: lload 1
      // 0d4: invokedynamic Û (Ljava/lang/Object;JJ)F bsm=a/lX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: fcmpl
      // 0da: ifne 125
      // 0dd: goto 0ea
      // 0e0: ldc2_w 4968302202789971067
      // 0e3: lload 1
      // 0e4: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/lX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: athrow
      // 0ea: aload 7
      // 0ec: iload 5
      // 0ee: ifne 141
      // 0f1: goto 0fe
      // 0f4: ldc2_w 4968302202789971067
      // 0f7: lload 1
      // 0f8: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/lX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: athrow
      // 0fe: ldc2_w 4968820055010617232
      // 101: lload 1
      // 102: invokedynamic i (Ljava/lang/Object;JJ)F bsm=a/lX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: aload 0
      // 108: getfield a/lX.this$0 La/qC;
      // 10b: goto 118
      // 10e: ldc2_w 4968302202789971067
      // 111: lload 1
      // 112: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/lX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: ldc2_w 4968232358187092602
      // 11b: lload 1
      // 11c: invokedynamic Û (Ljava/lang/Object;JJ)F bsm=a/lX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: fcmpl
      // 122: ifeq 13f
      // 125: aload 0
      // 126: getfield a/lX.this$0 La/qC;
      // 129: ldc2_w 4969023458780452114
      // 12c: lload 1
      // 12d: invokedynamic ¥ (Ljava/lang/Object;JJ)V bsm=a/lX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: goto 13f
      // 135: ldc2_w 4968302202789971067
      // 138: lload 1
      // 139: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/lX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: athrow
      // 13f: aload 6
      // 141: ldc2_w 4969158708475945675
      // 144: lload 1
      // 145: invokedynamic i (Ljava/lang/Object;JJ)Z bsm=a/lX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: iload 5
      // 14c: ifne 18d
      // 14f: ifne 18c
      // 152: goto 15f
      // 155: ldc2_w 4968302202789971067
      // 158: lload 1
      // 159: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/lX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: athrow
      // 15f: aload 7
      // 161: ldc2_w 4969158708475945675
      // 164: lload 1
      // 165: invokedynamic i (Ljava/lang/Object;JJ)Z bsm=a/lX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: iload 5
      // 16c: ifne 18d
      // 16f: goto 17c
      // 172: ldc2_w 4968302202789971067
      // 175: lload 1
      // 176: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/lX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: athrow
      // 17c: ifeq 190
      // 17f: goto 18c
      // 182: ldc2_w 4968302202789971067
      // 185: lload 1
      // 186: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/lX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: athrow
      // 18c: bipush 1
      // 18d: goto 191
      // 190: bipush 0
      // 191: ireturn
      // try (14 -> 22): 23 a/Pl
      // try (17 -> 44): 44 a/Pl
      // try (60 -> 64): 65 a/Pl
      // try (70 -> 73): 74 a/Pl
      // try (72 -> 80): 80 a/Pl
      // try (85 -> 97): 98 a/Pl
      // try (92 -> 105): 106 a/Pl
      // try (102 -> 115): 116 a/Pl
      // try (120 -> 130): 131 a/Pl
      // try (136 -> 142): 143 a/Pl
      // try (141 -> 153): 154 a/Pl
      // try (147 -> 159): 160 a/Pl
   }

   static {
      b();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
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
         case 0 -> 40;
         case 1 -> 31;
         case 2 -> 46;
         case 3 -> 8;
         case 4 -> 22;
         case 5 -> 5;
         case 6 -> 30;
         case 7 -> 48;
         case 8 -> 53;
         case 9 -> 63;
         case 10 -> 29;
         case 11 -> 61;
         case 12 -> 10;
         case 13 -> 7;
         case 14 -> 23;
         case 15 -> 33;
         case 16 -> 54;
         case 17 -> 18;
         case 18 -> 51;
         case 19 -> 4;
         case 20 -> 21;
         case 21 -> 26;
         case 22 -> 32;
         case 23 -> 0;
         case 24 -> 24;
         case 25 -> 28;
         case 26 -> 39;
         case 27 -> 37;
         case 28 -> 12;
         case 29 -> 35;
         case 30 -> 14;
         case 31 -> 11;
         case 32 -> 6;
         case 33 -> 45;
         case 34 -> 57;
         case 35 -> 13;
         case 36 -> 25;
         case 37 -> 60;
         case 38 -> 59;
         case 39 -> 58;
         case 40 -> 49;
         case 41 -> 50;
         case 42 -> 41;
         case 43 -> 43;
         case 44 -> 34;
         case 45 -> 1;
         case 46 -> 47;
         case 47 -> 3;
         case 48 -> 55;
         case 49 -> 56;
         case 50 -> 15;
         case 51 -> 38;
         case 52 -> 44;
         case 53 -> 52;
         case 54 -> 62;
         case 55 -> 19;
         case 56 -> 9;
         case 57 -> 17;
         case 58 -> 27;
         case 59 -> 20;
         case 60 -> 16;
         case 61 -> 2;
         case 62 -> 42;
         default -> 36;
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

   private static void b() {
      b[0] = "\tXX5";
      b[1] = int.class;
      c[1] = "java/lang/Integer";
      b[2] = "!\u0004\u001cJ";
      b[3] = "x*b{";
      b[4] = boolean.class;
      c[4] = "java/lang/Boolean";
      b[5] = void.class;
      c[5] = "java/lang/Void";
      b[6] = float.class;
      c[6] = "java/lang/Float";
      b[7] = "&\u000bPI0>S+[F!q2%PM%+F";
      b[8] = "'\u0015xr";
      b[9] = "Gnr,";
      b[10] = "m^\u0017#";
      b[11] = "\u000e,.xkU\u0005#?7\n[\u000e(;m";
      b[12] = "c\u0013\u0006\tof,\u001em-\u001e;`\u0013\u0000\u001cag:N\u000eg";
      b[13] = "\u001bM|\u0012_ZXHg\u000e.Z|,&\u001d\u001f\u0019PE}\u0015\u0011\u001f";
      b[14] = "#~6h\u0010\u001a\u007fv4>|\u001c\u001dpt\"\u001eH-?p7\u0007u#3x1AEl7m(|";
      b[15] = "]gv#\u000e\u0016\u001ebm?\u007f\u0016\u0019\u0006*%\u0016\u0017\u0001xw=@\u001f";
      b[16] = "\u001cc\r\u000e)S_f\u0016\u0012Xo%=\u0003\\iUHb]\u0003>(";
      b[17] = "\u0013'\u0006\u0013\u001bHP\"\u001d\u000fjH\u0015F\\\u001c[\u000bX/\u0007\u0014U\r";
      b[18] = "'W\u0003/el|_\r)\u0017F\u001d\u0000\fxnbq\nHrl\u0005";
      b[19] = "O\u000e\u001b:\u0006L\f\u000b\u0000&w|vV\u001a9\u0014F\r\u0015\u001f\"\b7M\u0015\u001d`\bX\u0018TJ4w";
      b[20] = "/D2\u001dUDlA)\u0001$DD%n\u001bMEs[3\u0003\u001bM";
      b[21] = "<+?\u0002&P\u007f.$\u001eW`\u0005w5\u0010'\u0010c+<\u00119+>09X(Dkqn\fW";
      b[22] = "\u0012\u000b8\u0019^^I\u00036\u001f,{([lHVRV\u0006t\u001e^7";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, lX.class.getClassLoader());
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            b[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(801615696478711L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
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
            b[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(801615696478711L, 0L);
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
            var23 = f(801615696478711L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 219 && var8 != 245 && var8 != 220 && var8 != 218) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'i') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 165) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 219) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 245) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 220) {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/lX" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
