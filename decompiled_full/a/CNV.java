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

public non-sealed class CNV implements IL {
   private final int E;
   private final BR S;
   private final int K;
   private static final long a = odd.UN(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[17];
   private static final String[] c = new String[17];

   private CNV(int var1, long var2, BR var4) {
      var2 = a ^ var2;
      super();
      this.E = var1;
      this.S = var4;
      this.K = a<"u">(var4, new Object[]{var1}, -6844365732752467273L, var2);
   }

   public static CNV t(int var0, BR var1) {
      long var2 = a ^ 36461131233293L;
      long var4 = var2 ^ 88485049456908L;
      Objects.requireNonNull(var1, null);
      int var6 = a<"u">(var1, new Object[0], -4191416475802893099L, var2);

      try {
         if (var0 < var6) {
            String.valueOf(var1);
            throw new IllegalArgumentException((String)null);
         }
      } catch (IllegalArgumentException var7) {
         throw a<"É">(var7, -4191336749122075774L, var2);
      }

      return new CNV(var0, var4, var1);
   }

   @Override
   public double G(double param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CNV.a J
      // 03: ldc2_w 69328483588637
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -6357470260436889639
      // 0b: lload 3
      // 0c: invokedynamic É (JJ)I bsm=a/CNV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: dload 1
      // 12: aload 0
      // 13: getfield a/CNV.E I
      // 16: i2d
      // 17: dmul
      // 18: invokestatic java/lang/Math.floor (D)D
      // 1b: dstore 6
      // 1d: istore 5
      // 1f: aload 0
      // 20: getfield a/CNV.S La/BR;
      // 23: ldc2_w -6357754534890074797
      // 26: lload 3
      // 27: invokedynamic N (Ljava/lang/Object;JJ)Z bsm=a/CNV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: iload 5
      // 2e: ifeq 5c
      // 31: ifeq 47
      // 34: goto 41
      // 37: ldc2_w -6357535341516381806
      // 3a: lload 3
      // 3b: invokedynamic É (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CNV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: dload 6
      // 43: dconst_1
      // 44: dadd
      // 45: dstore 6
      // 47: dload 1
      // 48: iload 5
      // 4a: ifeq 98
      // 4d: dconst_1
      // 4e: dcmpg
      // 4f: goto 5c
      // 52: ldc2_w -6357535341516381806
      // 55: lload 3
      // 56: invokedynamic É (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CNV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: ifgt 90
      // 5f: dload 6
      // 61: aload 0
      // 62: getfield a/CNV.K I
      // 65: iload 5
      // 67: ifeq 96
      // 6a: goto 77
      // 6d: ldc2_w -6357535341516381806
      // 70: lload 3
      // 71: invokedynamic É (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CNV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: athrow
      // 77: i2d
      // 78: dcmpl
      // 79: ifle 90
      // 7c: goto 89
      // 7f: ldc2_w -6357535341516381806
      // 82: lload 3
      // 83: invokedynamic É (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CNV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: athrow
      // 89: aload 0
      // 8a: getfield a/CNV.K I
      // 8d: i2d
      // 8e: dstore 6
      // 90: dload 6
      // 92: aload 0
      // 93: getfield a/CNV.K I
      // 96: i2d
      // 97: ddiv
      // 98: dreturn
      // try (15 -> 23): 24 java/lang/IllegalArgumentException
      // try (32 -> 37): 38 java/lang/IllegalArgumentException
      // try (42 -> 48): 49 java/lang/IllegalArgumentException
      // try (43 -> 56): 57 java/lang/IllegalArgumentException
   }

   @Override
   public double t(double param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CNV.a J
      // 03: ldc2_w 102163770357296
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 859938249588389758
      // 0b: lload 3
      // 0c: invokedynamic É (JJ)I bsm=a/CNV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 5
      // 13: dload 1
      // 14: iload 5
      // 16: ifne 46
      // 19: invokestatic java/lang/Double.isNaN (D)Z
      // 1c: ifeq 38
      // 1f: goto 2c
      // 22: ldc2_w 857967260272299455
      // 25: lload 3
      // 26: invokedynamic É (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CNV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: dload 1
      // 2d: dreturn
      // 2e: ldc2_w 857967260272299455
      // 31: lload 3
      // 32: invokedynamic É (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CNV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: aload 0
      // 39: dload 1
      // 3a: invokestatic java/lang/Math.nextDown (D)D
      // 3d: ldc2_w 858092347332793275
      // 40: lload 3
      // 41: invokedynamic u (Ljava/lang/Object;DJJ)D bsm=a/CNV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: iload 5
      // 48: ifne 75
      // 4b: aload 0
      // 4c: dload 1
      // 4d: ldc2_w 858092347332793275
      // 50: lload 3
      // 51: invokedynamic u (Ljava/lang/Object;DJJ)D bsm=a/CNV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: dcmpl
      // 57: ifne 78
      // 5a: goto 67
      // 5d: ldc2_w 857967260272299455
      // 60: lload 3
      // 61: invokedynamic É (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CNV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: dconst_0
      // 68: goto 75
      // 6b: ldc2_w 857967260272299455
      // 6e: lload 3
      // 6f: invokedynamic É (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CNV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: athrow
      // 75: goto 7b
      // 78: ldc2_w NaN
      // 7b: dreturn
      // try (8 -> 13): 14 java/lang/IllegalArgumentException
      // try (11 -> 20): 20 java/lang/IllegalArgumentException
      // try (30 -> 39): 40 java/lang/IllegalArgumentException
      // try (32 -> 45): 46 java/lang/IllegalArgumentException
   }

   static {
      a();
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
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
         case 0 -> 19;
         case 1 -> 15;
         case 2 -> 13;
         case 3 -> 26;
         case 4 -> 45;
         case 5 -> 18;
         case 6 -> 42;
         case 7 -> 31;
         case 8 -> 29;
         case 9 -> 49;
         case 10 -> 21;
         case 11 -> 41;
         case 12 -> 25;
         case 13 -> 62;
         case 14 -> 24;
         case 15 -> 58;
         case 16 -> 3;
         case 17 -> 47;
         case 18 -> 2;
         case 19 -> 33;
         case 20 -> 46;
         case 21 -> 11;
         case 22 -> 12;
         case 23 -> 9;
         case 24 -> 4;
         case 25 -> 61;
         case 26 -> 36;
         case 27 -> 34;
         case 28 -> 27;
         case 29 -> 52;
         case 30 -> 1;
         case 31 -> 7;
         case 32 -> 28;
         case 33 -> 10;
         case 34 -> 53;
         case 35 -> 16;
         case 36 -> 39;
         case 37 -> 60;
         case 38 -> 48;
         case 39 -> 44;
         case 40 -> 63;
         case 41 -> 23;
         case 42 -> 6;
         case 43 -> 17;
         case 44 -> 37;
         case 45 -> 22;
         case 46 -> 50;
         case 47 -> 57;
         case 48 -> 56;
         case 49 -> 35;
         case 50 -> 5;
         case 51 -> 59;
         case 52 -> 32;
         case 53 -> 54;
         case 54 -> 55;
         case 55 -> 30;
         case 56 -> 0;
         case 57 -> 51;
         case 58 -> 40;
         case 59 -> 8;
         case 60 -> 38;
         case 61 -> 20;
         case 62 -> 43;
         default -> 14;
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
      b[0] = "\u0012<:C";
      b[1] = boolean.class;
      c[1] = "java/lang/Boolean";
      b[2] = "6\u000f\fu!";
      b[3] = "MY5\\\u00010FV$\u0013f0K]$\\C\u001dU_6PJ2S};^J,SQ,S";
      b[4] = "0B=o";
      b[5] = int.class;
      c[5] = "java/lang/Integer";
      b[6] = "% IJ|ZP\u0000BEm\u00151\u000eINiOE";
      b[7] = "\u001ecZh3tkCQg\";\nMZl&a~";
      b[8] = double.class;
      c[8] = "java/lang/Double";
      b[9] = "#?%+!/(04d@!#;0>";
      b[10] = "AL}Exg\u0010@\u007f=:\u0002G\u001at\u0001/iD\u001f/EC9\u0004K)B)9@\u001ap=";
      b[11] = "\u001e\r\\e\u0001\u001fO\u0001^\u001d[z_TU~\u0000FWM\n";
      b[12] = "\u001b\u001bk+\u0001C]F32z[\"A32\u001a\f]\u0000$=\u001b2\u0018\u001e62DMY\t93z";
      b[13] = "sZ+]}\"\"V)%\u0018Gu\f\"\u0019*,v\ty]F|6]\u007fZ,|r\f&%";
      b[14] = "B~Hcw]\u0004#\u0010z\fc{ Jua^\u0005%Oq0,E!\u001aw~R@$\u001e&\f";
      b[15] = "n/\u0002[:x(#\u0017\u0018ChU)\u0018\\|m?)\\\r%\u0012";
      b[16] = "m\u000bB\u0000.\u0019+\u0007WCW\u000eV\rX\u0007h\f<\r\u001cV1s";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, CNV.class.getClassLoader());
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
            var12 = b(694793118130679L, 0L);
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
            var23 = b(694793118130679L, 0L);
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
            var23 = b(694793118130679L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'N' && var8 != 162 && var8 != 250 && var8 != 'Z') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'u') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 201) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'N') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 162) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 250) {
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
         throw new RuntimeException("a/CNV" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
