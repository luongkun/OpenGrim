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

public class eF {
   private static final long a = odd.gz(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   public static boolean l(wX var0) {
      return an.L.j().R(var0).p(ct.T);
   }

   public static boolean y(wX var0) {
      return an.L.j().R(var0).O(iY.rQ);
   }

   public static boolean V(wX var0) {
      long var1 = a ^ 62324308266559L;
      long var3 = var1 ^ 34138461042219L;
      i9 var10001 = an.L.j().R(var0);
      CNM var10003 = iY.Lt;
      return O(new Object[]{var0, var10001, var3, var10003});
   }

   public static mK J(wX var0) {
      long var1 = a ^ 77816711444742L;
      long var3 = var1 ^ 32173187214057L;
      CNM var10002 = iY.Lt;
      return v(new Object[]{var3, var0, var10002});
   }

   public static mK q(wX var0) {
      long var1 = a ^ 133338003064620L;
      long var3 = var1 ^ 38215920293059L;
      CNM var10002 = iY.rQ;
      return v(new Object[]{var3, var0, var10002});
   }

   public static List<SI> g(wX var0) {
      long var1 = a ^ 8570486319735L;
      long var3 = var1 ^ 113035380502289L;
      W5 var5 = new W5(var0).p(0.15, 0.35, 0.15);
      return eC.y(SI.class).T(var5).O(var2 -> {
         var3 = a ^ var3;

         try {
            if (var2.c() == li.x) {
               return true;
            }
         } catch (Pl var3x) {
            throw a<"$">(var3x, 5001021405534596964L, var3);
         }

         return false;
      }).j();
   }

   private static mK v(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast a/wX
      // 07: astore 4
      // 09: dup
      // 0a: bipush 0
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 2
      // 13: dup
      // 14: bipush 2
      // 15: aaload
      // 16: checkcast a/CNM
      // 19: astore 1
      // 1a: pop
      // 1b: getstatic a/eF.a J
      // 1e: lload 2
      // 1f: lxor
      // 20: lstore 2
      // 21: lload 2
      // 22: dup2
      // 23: ldc2_w 1730012350731
      // 26: lxor
      // 27: lstore 5
      // 29: dup2
      // 2a: ldc2_w 69118591823358
      // 2d: lxor
      // 2e: lstore 7
      // 30: pop2
      // 31: ldc2_w 6048022889060126980
      // 34: lload 2
      // 35: invokedynamic $ (JJ)[Ljava/lang/String; bsm=a/eF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: astore 9
      // 3c: aload 4
      // 3e: aload 9
      // 40: ifnonnull 92
      // 43: getstatic a/an.L La/mx;
      // 46: invokeinterface a/mx.j ()La/CE2; 1
      // 4b: aload 4
      // 4d: invokeinterface a/CE2.R (La/wX;)La/i9; 2
      // 52: lload 7
      // 54: aload 1
      // 55: bipush 4
      // 56: anewarray 4
      // 59: dup_x1
      // 5a: swap
      // 5b: bipush 3
      // 5c: swap
      // 5d: aastore
      // 5e: dup_x2
      // 5f: dup_x2
      // 60: pop
      // 61: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 64: bipush 2
      // 65: swap
      // 66: aastore
      // 67: dup_x1
      // 68: swap
      // 69: bipush 1
      // 6a: swap
      // 6b: aastore
      // 6c: dup_x1
      // 6d: swap
      // 6e: bipush 0
      // 6f: swap
      // 70: aastore
      // 71: invokestatic a/eF.O ([Ljava/lang/Object;)Z
      // 74: ifne 90
      // 77: goto 84
      // 7a: ldc2_w 6047781216695794157
      // 7d: lload 2
      // 7e: invokedynamic $ (Ljava/lang/Object;JJ)La/Pl; bsm=a/eF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: athrow
      // 84: aconst_null
      // 85: areturn
      // 86: ldc2_w 6047781216695794157
      // 89: lload 2
      // 8a: invokedynamic $ (Ljava/lang/Object;JJ)La/Pl; bsm=a/eF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: athrow
      // 90: aload 4
      // 92: invokestatic a/jF.i (La/wX;)La/jF;
      // 95: getstatic a/F_.H La/F_;
      // 98: invokevirtual a/jF.p (La/F_;)La/jF;
      // 9b: aload 4
      // 9d: lload 5
      // 9f: aload 1
      // a0: invokedynamic test (La/wX;JLa/CNM;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/eF.lambda$findPlaceResult$0 (La/wX;JLa/CNM;La/i9;)Z, (La/i9;)Z ]
      // a5: invokevirtual a/jF.t (Ljava/util/function/Predicate;)La/jF;
      // a8: invokevirtual a/jF.k ()La/mK;
      // ab: areturn
      // try (36 -> 71): 72 a/Pl
      // try (39 -> 78): 78 a/Pl
   }

   private static boolean O(Object[] param0) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 1
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast a/i9
      // 11: astore 3
      // 12: pop
      // 13: getstatic a/eF.a J
      // 16: lload 1
      // 17: lxor
      // 18: lstore 1
      // 19: ldc2_w -5182067701578810625
      // 1c: lload 1
      // 1d: invokedynamic $ (JJ)[Ljava/lang/String; bsm=a/eF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: astore 6
      // 24: aload 3
      // 25: aload 6
      // 27: ifnonnull 5f
      // 2a: invokeinterface a/i9.h ()Z 1
      // 2f: ifeq 8b
      // 32: goto 3f
      // 35: ldc2_w -5182107295648296426
      // 38: lload 1
      // 39: invokedynamic $ (Ljava/lang/Object;JJ)La/Pl; bsm=a/eF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: invokestatic a/ia.N ()La/ia;
      // 42: invokeinterface a/ia.w ()La/CE3; 1
      // 47: aload 0
      // 48: bipush 3
      // 49: aaload
      // 4a: checkcast a/CNM
      // 4d: invokeinterface a/CE3.V (La/CNM;)La/i9; 2
      // 52: goto 5f
      // 55: ldc2_w -5182107295648296426
      // 58: lload 1
      // 59: invokedynamic $ (Ljava/lang/Object;JJ)La/Pl; bsm=a/eF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: getstatic a/an.L La/mx;
      // 62: invokeinterface a/mx.j ()La/CE2; 1
      // 67: aload 0
      // 68: bipush 0
      // 69: aaload
      // 6a: checkcast a/wX
      // 6d: invokeinterface a/i9.f (La/bf;La/wX;)Z 3
      // 72: aload 6
      // 74: ifnonnull 88
      // 77: ifeq 8b
      // 7a: goto 87
      // 7d: ldc2_w -5182107295648296426
      // 80: lload 1
      // 81: invokedynamic $ (Ljava/lang/Object;JJ)La/Pl; bsm=a/eF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: athrow
      // 87: bipush 1
      // 88: goto 8c
      // 8b: bipush 0
      // 8c: ireturn
      // try (21 -> 26): 27 a/Pl
      // try (24 -> 38): 39 a/Pl
      // try (43 -> 53): 54 a/Pl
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
         case 0 -> 52;
         case 1 -> 36;
         case 2 -> 18;
         case 3 -> 39;
         case 4 -> 40;
         case 5 -> 19;
         case 6 -> 32;
         case 7 -> 41;
         case 8 -> 24;
         case 9 -> 23;
         case 10 -> 59;
         case 11 -> 55;
         case 12 -> 29;
         case 13 -> 28;
         case 14 -> 53;
         case 15 -> 20;
         case 16 -> 21;
         case 17 -> 16;
         case 18 -> 0;
         case 19 -> 35;
         case 20 -> 1;
         case 21 -> 58;
         case 22 -> 50;
         case 23 -> 26;
         case 24 -> 7;
         case 25 -> 13;
         case 26 -> 44;
         case 27 -> 51;
         case 28 -> 10;
         case 29 -> 42;
         case 30 -> 56;
         case 31 -> 30;
         case 32 -> 4;
         case 33 -> 3;
         case 34 -> 8;
         case 35 -> 43;
         case 36 -> 48;
         case 37 -> 14;
         case 38 -> 9;
         case 39 -> 46;
         case 40 -> 37;
         case 41 -> 57;
         case 42 -> 54;
         case 43 -> 49;
         case 44 -> 61;
         case 45 -> 47;
         case 46 -> 15;
         case 47 -> 25;
         case 48 -> 62;
         case 49 -> 6;
         case 50 -> 38;
         case 51 -> 34;
         case 52 -> 45;
         case 53 -> 17;
         case 54 -> 33;
         case 55 -> 63;
         case 56 -> 27;
         case 57 -> 2;
         case 58 -> 11;
         case 59 -> 5;
         case 60 -> 12;
         case 61 -> 60;
         case 62 -> 31;
         default -> 22;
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
      b[0] = "@)\"\u0015";
      b[1] = "n\u000b\u0006_";
      b[2] = "eN:l";
      b[3] = "P \u0017\\!N%\u0000\u001cS0\u0001X\u0018\u000fT9H0";
      b[4] = "\u001b9\u0006^_\u001b\u00106\u0017\u0011>\u0015\u001b=\u0013K";
      b[5] = "\f-Z^&g\u0014/Gb2\t\u001e=K\r;q[+Yb#e\u0017>Z\u001afs\u0005Q";
      b[6] = "~{0v\u001e37%/1d\u0015G'fv^6?w0`\bZ";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, eF.class.getClassLoader());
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
            var12 = b(316998669419663L, 0L);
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
            var23 = b(316998669419663L, 0L);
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
            var23 = b(316998669419663L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 217 && var8 != 'a' && var8 != 250 && var8 != 218) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 231) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == '$') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 217) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'a') {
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
         throw new RuntimeException("a/eF" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
