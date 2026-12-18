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

class fi implements CEE {
   private final C0D x;
   private static final long a = odd.Jp(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   private fi(Ok var1, sH var2) {
      this.x = new C0D(Rc.A, var1, var2);
   }

   @Override
   public void w() {
      this.x.t();
   }

   @Override
   public void Z(CP7 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/fi.a J
      // 03: ldc2_w 25920242488659
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 4164049228823256572
      // 0b: lload 2
      // 0c: invokedynamic Ó (JJ)[La/AY; bsm=a/fi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 1
      // 14: aload 4
      // 16: ifnull 3a
      // 19: instanceof a/MF
      // 1c: ifeq 44
      // 1f: goto 2c
      // 22: ldc2_w 4163974523893548144
      // 25: lload 2
      // 26: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/fi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: aload 1
      // 2d: goto 3a
      // 30: ldc2_w 4163974523893548144
      // 33: lload 2
      // 34: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/fi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: checkcast a/MF
      // 3d: astore 5
      // 3f: aload 4
      // 41: ifnonnull 57
      // 44: new java/lang/IllegalArgumentException
      // 47: dup
      // 48: aconst_null
      // 49: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 4c: athrow
      // 4d: ldc2_w 4163974523893548144
      // 50: lload 2
      // 51: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/fi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: aload 0
      // 58: getfield a/fi.x La/C0D;
      // 5b: aload 5
      // 5d: getfield a/MF.T La/C0D;
      // 60: invokevirtual a/C0D.B (La/C0D;)V
      // 63: return
      // try (8 -> 13): 14 java/lang/IllegalArgumentException
      // try (11 -> 19): 20 java/lang/IllegalArgumentException
      // try (26 -> 33): 33 java/lang/IllegalArgumentException
   }

   @Override
   public void c() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/fi.a J
      // 03: ldc2_w 54634606007814
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 19651439807689
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w 4223402926303862441
      // 13: lload 1
      // 14: invokedynamic Ó (JJ)[La/AY; bsm=a/fi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: astore 5
      // 1b: aload 0
      // 1c: aload 5
      // 1e: ifnull 45
      // 21: getfield a/fi.x La/C0D;
      // 24: invokevirtual a/C0D.Y ()Z
      // 27: ifne 60
      // 2a: goto 37
      // 2d: ldc2_w 4223337304961550117
      // 30: lload 1
      // 31: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/fi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: aload 0
      // 38: goto 45
      // 3b: ldc2_w 4223337304961550117
      // 3e: lload 1
      // 3f: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/fi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: getfield a/fi.x La/C0D;
      // 48: lload 3
      // 49: dup2_x1
      // 4a: pop2
      // 4b: bipush 2
      // 4c: anewarray 4
      // 4f: dup_x1
      // 50: swap
      // 51: bipush 1
      // 52: swap
      // 53: aastore
      // 54: dup_x2
      // 55: dup_x2
      // 56: pop
      // 57: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5a: bipush 0
      // 5b: swap
      // 5c: aastore
      // 5d: invokestatic a/Rc.r ([Ljava/lang/Object;)V
      // 60: return
      // try (14 -> 20): 21 java/lang/IllegalArgumentException
      // try (17 -> 26): 27 java/lang/IllegalArgumentException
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
         case 0 -> 26;
         case 1 -> 3;
         case 2 -> 54;
         case 3 -> 11;
         case 4 -> 13;
         case 5 -> 63;
         case 6 -> 27;
         case 7 -> 56;
         case 8 -> 42;
         case 9 -> 43;
         case 10 -> 19;
         case 11 -> 31;
         case 12 -> 55;
         case 13 -> 24;
         case 14 -> 58;
         case 15 -> 6;
         case 16 -> 51;
         case 17 -> 16;
         case 18 -> 57;
         case 19 -> 18;
         case 20 -> 14;
         case 21 -> 33;
         case 22 -> 29;
         case 23 -> 36;
         case 24 -> 7;
         case 25 -> 12;
         case 26 -> 53;
         case 27 -> 47;
         case 28 -> 41;
         case 29 -> 0;
         case 30 -> 5;
         case 31 -> 44;
         case 32 -> 46;
         case 33 -> 22;
         case 34 -> 20;
         case 35 -> 4;
         case 36 -> 2;
         case 37 -> 62;
         case 38 -> 34;
         case 39 -> 40;
         case 40 -> 21;
         case 41 -> 60;
         case 42 -> 17;
         case 43 -> 15;
         case 44 -> 50;
         case 45 -> 8;
         case 46 -> 32;
         case 47 -> 25;
         case 48 -> 35;
         case 49 -> 61;
         case 50 -> 23;
         case 51 -> 9;
         case 52 -> 37;
         case 53 -> 10;
         case 54 -> 59;
         case 55 -> 48;
         case 56 -> 38;
         case 57 -> 1;
         case 58 -> 52;
         case 59 -> 49;
         case 60 -> 30;
         case 61 -> 45;
         case 62 -> 28;
         default -> 39;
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
      b[0] = "q0E@";
      b[1] = ">\u000etC4\u0000^";
      b[2] = "&\u000fTD";
      b[3] = "\"<V\u0012\u0007s)3G]`s$8G\u0012E^::U\u001eLq<\u0018X\u0010Lo<4O\u001d";
      b[4] = "\u000f\u0003 \u0004]=\u0004\f1K<3\u000f\u00075\u0011";
      b[5] = ",\u007f[|nn$o\rdRv\u0015<\tco$$8\u0001|.\u001f/i\u00008i.+a\u001fyR";
      b[6] = "J5-j>\u0000Irz\u0015\u0015:\u001f75-!\u0007Fd:+N";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, fi.class.getClassLoader());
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
            var12 = b(303014178750558L, 0L);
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
            var23 = b(303014178750558L, 0L);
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
            var23 = b(303014178750558L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'X' && var8 != 210 && var8 != 225 && var8 != 'w') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 253) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 211) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'X') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 210) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 225) {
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
         throw new RuntimeException("a/fi" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
