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
import org.jspecify.annotations.Nullable;

public class M9 {
   private @Nullable G4[] N = new G4[0];
   private static final long a = odd.zS(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[15];
   private static final String[] c = new String[15];

   public G4 N(double param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/M9.a J
      // 003: ldc2_w 88108433457572
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w 3632501309000148090
      // 00b: lload 3
      // 00c: invokedynamic þ (JJ)Ljava/lang/String; bsm=a/M9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 5
      // 013: dload 1
      // 014: dconst_0
      // 015: aload 5
      // 017: ifnull 03c
      // 01a: dcmpl
      // 01b: iflt 052
      // 01e: goto 02b
      // 021: ldc2_w 3632567800273610298
      // 024: lload 3
      // 025: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/M9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: athrow
      // 02b: dload 1
      // 02c: ldc2_w Infinity
      // 02f: goto 03c
      // 032: ldc2_w 3632567800273610298
      // 035: lload 3
      // 036: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/M9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: athrow
      // 03c: aload 5
      // 03e: ifnull 06b
      // 041: dcmpg
      // 042: iflt 067
      // 045: goto 052
      // 048: ldc2_w 3632567800273610298
      // 04b: lload 3
      // 04c: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/M9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: athrow
      // 052: new java/lang/IllegalArgumentException
      // 055: dup
      // 056: dload 1
      // 057: pop2
      // 058: aconst_null
      // 059: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 05c: athrow
      // 05d: ldc2_w 3632567800273610298
      // 060: lload 3
      // 061: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/M9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: athrow
      // 067: dload 1
      // 068: ldc2_w 16.0
      // 06b: dmul
      // 06c: invokestatic java/lang/Math.round (D)J
      // 06f: l2i
      // 070: istore 6
      // 072: iload 6
      // 074: aload 0
      // 075: getfield a/M9.N [La/G4;
      // 078: arraylength
      // 079: if_icmplt 0a5
      // 07c: aload 0
      // 07d: aload 0
      // 07e: getfield a/M9.N [La/G4;
      // 081: iload 6
      // 083: bipush 1
      // 084: iadd
      // 085: bipush 2
      // 086: aload 0
      // 087: getfield a/M9.N [La/G4;
      // 08a: arraylength
      // 08b: imul
      // 08c: invokestatic java/lang/Math.max (II)I
      // 08f: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
      // 092: checkcast [La/G4;
      // 095: putfield a/M9.N [La/G4;
      // 098: goto 0a5
      // 09b: ldc2_w 3632567800273610298
      // 09e: lload 3
      // 09f: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/M9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: athrow
      // 0a5: aload 0
      // 0a6: getfield a/M9.N [La/G4;
      // 0a9: iload 6
      // 0ab: aaload
      // 0ac: astore 7
      // 0ae: aload 7
      // 0b0: aload 5
      // 0b2: ifnull 0e2
      // 0b5: ifnonnull 0e0
      // 0b8: goto 0c5
      // 0bb: ldc2_w 3632567800273610298
      // 0be: lload 3
      // 0bf: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/M9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: athrow
      // 0c5: iload 6
      // 0c7: i2d
      // 0c8: ldc2_w 16.0
      // 0cb: ddiv
      // 0cc: ldc2_w 3632612472875142589
      // 0cf: lload 3
      // 0d0: invokedynamic þ (DJJ)La/G4; bsm=a/M9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: astore 7
      // 0d7: aload 0
      // 0d8: getfield a/M9.N [La/G4;
      // 0db: iload 6
      // 0dd: aload 7
      // 0df: aastore
      // 0e0: aload 7
      // 0e2: aload 5
      // 0e4: ifnonnull 118
      // 0e7: ldc2_w 3632344072300589236
      // 0ea: lload 3
      // 0eb: invokedynamic þ (JJ)Z bsm=a/M9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: ifeq 10e
      // 0f3: goto 100
      // 0f6: ldc2_w 3632567800273610298
      // 0f9: lload 3
      // 0fa: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/M9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: athrow
      // 100: bipush 0
      // 101: goto 10f
      // 104: ldc2_w 3632567800273610298
      // 107: lload 3
      // 108: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/M9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: athrow
      // 10e: bipush 1
      // 10f: ldc2_w 3632421100494243819
      // 112: lload 3
      // 113: invokedynamic þ (ZJJ)V bsm=a/M9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: areturn
      // try (8 -> 14): 15 java/lang/IllegalArgumentException
      // try (12 -> 21): 22 java/lang/IllegalArgumentException
      // try (26 -> 30): 31 java/lang/IllegalArgumentException
      // try (28 -> 42): 42 java/lang/IllegalArgumentException
      // try (52 -> 72): 73 java/lang/IllegalArgumentException
      // try (82 -> 86): 87 java/lang/IllegalArgumentException
      // try (105 -> 111): 112 java/lang/IllegalArgumentException
      // try (107 -> 118): 118 java/lang/IllegalArgumentException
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
         case 0 -> 20;
         case 1 -> 10;
         case 2 -> 25;
         case 3 -> 12;
         case 4 -> 41;
         case 5 -> 24;
         case 6 -> 0;
         case 7 -> 61;
         case 8 -> 32;
         case 9 -> 37;
         case 10 -> 3;
         case 11 -> 53;
         case 12 -> 51;
         case 13 -> 27;
         case 14 -> 63;
         case 15 -> 5;
         case 16 -> 8;
         case 17 -> 38;
         case 18 -> 17;
         case 19 -> 30;
         case 20 -> 31;
         case 21 -> 18;
         case 22 -> 4;
         case 23 -> 1;
         case 24 -> 56;
         case 25 -> 11;
         case 26 -> 52;
         case 27 -> 50;
         case 28 -> 62;
         case 29 -> 16;
         case 30 -> 13;
         case 31 -> 60;
         case 32 -> 29;
         case 33 -> 19;
         case 34 -> 57;
         case 35 -> 7;
         case 36 -> 22;
         case 37 -> 14;
         case 38 -> 58;
         case 39 -> 36;
         case 40 -> 34;
         case 41 -> 21;
         case 42 -> 44;
         case 43 -> 6;
         case 44 -> 45;
         case 45 -> 47;
         case 46 -> 49;
         case 47 -> 46;
         case 48 -> 54;
         case 49 -> 42;
         case 50 -> 55;
         case 51 -> 23;
         case 52 -> 48;
         case 53 -> 26;
         case 54 -> 33;
         case 55 -> 43;
         case 56 -> 39;
         case 57 -> 59;
         case 58 -> 28;
         case 59 -> 35;
         case 60 -> 15;
         case 61 -> 40;
         case 62 -> 9;
         default -> 2;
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
      b[0] = "WBR ";
      b[1] = boolean.class;
      c[1] = "java/lang/Boolean";
      b[2] = void.class;
      c[2] = "java/lang/Void";
      b[3] = "-\u0002Wv";
      b[4] = "2sz$E$9|kk8<*{b\"";
      b[5] = "0:/H";
      b[6] = "MHjWr'FG{\u0018\u0015'KL{W0\nUNi[9%SldU9;S@sX";
      b[7] = "0\u007f4n";
      b[8] = double.class;
      c[8] = "java/lang/Double";
      b[9] = "<R#,$|7]2cEr<V69";
      b[10] = "\"c\u000f9\u000bE7|\u0007Y\"44e\b>\u0015U#;JY";
      b[11] = "C+\u0004%\u0001\u0006V4\fE\u0019wU-\u0003\"\u001f\u0016BsAE[NLt\u000fx\u0013L\u001es}";
      b[12] = "'m#\t\u0013-\u007fu3Qq:\u001d2rGAhrw#_\rU";
      b[13] = "Xf'_w,\u0000>-\\\u0010!c=+V*.\bk?])H_g!\u0000v#\ts*\u0003\u0010";
      b[14] = "T\u0003q}AcY\u0015+<q:iQ\u007f~\u001f\"\u000f\u0014!o\u001fYT\u0003q}AcY\u0015+<q";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, M9.class.getClassLoader());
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
            var12 = b(677670427844420L, 0L);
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
            var23 = b(677670427844420L, 0L);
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
            var23 = b(677670427844420L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'J' && var8 != 207 && var8 != 205 && var8 != 197) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 's') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 254) {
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
            } else if (var8 == 207) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 205) {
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
         throw new RuntimeException("a/M9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
