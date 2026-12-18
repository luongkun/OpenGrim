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

public class eA {
   private static final double H = 1.0E-12;
   private static final long a = odd.WN(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   static double l(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 3
      // 03: aaload
      // 04: checkcast java/lang/Double
      // 07: invokevirtual java/lang/Double.doubleValue ()D
      // 0a: dstore 7
      // 0c: dup
      // 0d: bipush 2
      // 0e: aaload
      // 0f: checkcast java/lang/Long
      // 12: invokevirtual java/lang/Long.longValue ()J
      // 15: lstore 5
      // 17: dup
      // 18: bipush 1
      // 19: aaload
      // 1a: checkcast java/lang/Double
      // 1d: invokevirtual java/lang/Double.doubleValue ()D
      // 20: dstore 3
      // 21: dup
      // 22: bipush 0
      // 23: aaload
      // 24: checkcast java/lang/Double
      // 27: invokevirtual java/lang/Double.doubleValue ()D
      // 2a: dstore 1
      // 2b: pop
      // 2c: getstatic a/eA.a J
      // 2f: lload 5
      // 31: lxor
      // 32: lstore 5
      // 34: ldc2_w 4743721619029638567
      // 37: lload 5
      // 39: invokedynamic Ê (JJ)I bsm=a/eA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: istore 9
      // 40: dload 3
      // 41: iload 9
      // 43: ifeq 69
      // 46: dconst_0
      // 47: dcmpl
      // 48: ifne 68
      // 4b: goto 59
      // 4e: ldc2_w 4743932236133195768
      // 51: lload 5
      // 53: invokedynamic Ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/eA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: dload 1
      // 5a: goto 6e
      // 5d: ldc2_w 4743932236133195768
      // 60: lload 5
      // 62: invokedynamic Ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/eA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: dload 1
      // 69: dload 3
      // 6a: dload 7
      // 6c: dmul
      // 6d: dadd
      // 6e: dreturn
      // try (34 -> 40): 41 a/Pl
      // try (37 -> 47): 47 a/Pl
   }

   static double K(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Double
      // 07: invokevirtual java/lang/Double.doubleValue ()D
      // 0a: dstore 5
      // 0c: dup
      // 0d: bipush 1
      // 0e: aaload
      // 0f: checkcast java/lang/Double
      // 12: invokevirtual java/lang/Double.doubleValue ()D
      // 15: dstore 3
      // 16: dup
      // 17: bipush 0
      // 18: aaload
      // 19: checkcast java/lang/Long
      // 1c: invokevirtual java/lang/Long.longValue ()J
      // 1f: lstore 1
      // 20: pop
      // 21: getstatic a/eA.a J
      // 24: lload 1
      // 25: lxor
      // 26: lstore 1
      // 27: ldc2_w -3779925048247142407
      // 2a: lload 1
      // 2b: invokedynamic Ê (JJ)I bsm=a/eA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: istore 7
      // 32: dload 3
      // 33: dload 5
      // 35: dcmpl
      // 36: iload 7
      // 38: ifeq d9
      // 3b: ifeq d8
      // 3e: goto 4b
      // 41: ldc2_w -3779713451828128346
      // 44: lload 1
      // 45: invokedynamic Ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/eA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: dload 3
      // 4c: lload 1
      // 4d: lconst_1
      // 4e: lcmp
      // 4f: ifle 86
      // 52: iload 7
      // 54: ifeq 86
      // 57: goto 64
      // 5a: ldc2_w -3779713451828128346
      // 5d: lload 1
      // 5e: invokedynamic Ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/eA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: invokestatic java/lang/Double.isFinite (D)Z
      // 67: ifeq dc
      // 6a: goto 77
      // 6d: ldc2_w -3779713451828128346
      // 70: lload 1
      // 71: invokedynamic Ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/eA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: athrow
      // 77: dload 5
      // 79: goto 86
      // 7c: ldc2_w -3779713451828128346
      // 7f: lload 1
      // 80: invokedynamic Ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/eA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: athrow
      // 86: iload 7
      // 88: ifeq b2
      // 8b: invokestatic java/lang/Double.isFinite (D)Z
      // 8e: ifeq dc
      // 91: goto 9e
      // 94: ldc2_w -3779713451828128346
      // 97: lload 1
      // 98: invokedynamic Ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/eA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d: athrow
      // 9e: dload 3
      // 9f: dload 5
      // a1: dsub
      // a2: invokestatic java/lang/Math.abs (D)D
      // a5: goto b2
      // a8: ldc2_w -3779713451828128346
      // ab: lload 1
      // ac: invokedynamic Ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/eA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1: athrow
      // b2: ldc2_w 1.0E-12
      // b5: dload 3
      // b6: invokestatic java/lang/Math.abs (D)D
      // b9: dload 5
      // bb: invokestatic java/lang/Math.abs (D)D
      // be: invokestatic java/lang/Math.max (DD)D
      // c1: dmul
      // c2: dcmpg
      // c3: iload 7
      // c5: ifeq d9
      // c8: ifgt dc
      // cb: goto d8
      // ce: ldc2_w -3779713451828128346
      // d1: lload 1
      // d2: invokedynamic Ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/eA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d7: athrow
      // d8: bipush 1
      // d9: goto dd
      // dc: bipush 0
      // dd: istore 8
      // df: iload 8
      // e1: ifeq f3
      // e4: dload 5
      // e6: goto f6
      // e9: ldc2_w -3779713451828128346
      // ec: lload 1
      // ed: invokedynamic Ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/eA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f2: athrow
      // f3: ldc2_w NaN
      // f6: dreturn
      // try (28 -> 34): 35 a/Pl
      // try (33 -> 46): 47 a/Pl
      // try (39 -> 53): 54 a/Pl
      // try (51 -> 59): 60 a/Pl
      // try (64 -> 68): 69 a/Pl
      // try (66 -> 77): 78 a/Pl
      // try (82 -> 93): 94 a/Pl
      // try (102 -> 106): 106 a/Pl
   }

   static {
      a();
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
         case 0 -> 23;
         case 1 -> 53;
         case 2 -> 41;
         case 3 -> 39;
         case 4 -> 36;
         case 5 -> 24;
         case 6 -> 60;
         case 7 -> 10;
         case 8 -> 46;
         case 9 -> 16;
         case 10 -> 57;
         case 11 -> 21;
         case 12 -> 20;
         case 13 -> 38;
         case 14 -> 6;
         case 15 -> 14;
         case 16 -> 0;
         case 17 -> 32;
         case 18 -> 55;
         case 19 -> 44;
         case 20 -> 18;
         case 21 -> 7;
         case 22 -> 25;
         case 23 -> 34;
         case 24 -> 3;
         case 25 -> 47;
         case 26 -> 54;
         case 27 -> 63;
         case 28 -> 27;
         case 29 -> 42;
         case 30 -> 50;
         case 31 -> 58;
         case 32 -> 1;
         case 33 -> 33;
         case 34 -> 4;
         case 35 -> 51;
         case 36 -> 15;
         case 37 -> 40;
         case 38 -> 62;
         case 39 -> 19;
         case 40 -> 8;
         case 41 -> 35;
         case 42 -> 12;
         case 43 -> 43;
         case 44 -> 29;
         case 45 -> 11;
         case 46 -> 45;
         case 47 -> 31;
         case 48 -> 48;
         case 49 -> 17;
         case 50 -> 59;
         case 51 -> 49;
         case 52 -> 22;
         case 53 -> 5;
         case 54 -> 30;
         case 55 -> 28;
         case 56 -> 56;
         case 57 -> 61;
         case 58 -> 13;
         case 59 -> 52;
         case 60 -> 37;
         case 61 -> 9;
         case 62 -> 2;
         default -> 26;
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
      b[0] = "bL\u001cT";
      b[1] = int.class;
      c[1] = "java/lang/Integer";
      b[2] = "z}\u007f\u0001";
      b[3] = "me\u0016g";
      b[4] = "\u0012[jGN\b\u0019T{\b/\u0006\u0012_\u007fR";
      b[5] = "jRZH9\u000en\u0013@v34m@E\u00101S>IUNI";
      b[6] = "LF\u0004L\u000bZ\t_\u0000S0Iu\u0005O\u0019_N\u000e\u0007\u0002V\b O\u000fNG^[MB\u0001\u00100";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, eA.class.getClassLoader());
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
            var12 = b(282012224027643L, 0L);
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
            var23 = b(282012224027643L, 0L);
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
            var23 = b(282012224027643L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'J' && var8 != 211 && var8 != 245 && var8 != 'a') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'j') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 202) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'J') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 211) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 245) {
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
         throw new RuntimeException("a/eA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
