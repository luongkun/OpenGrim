package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.AbstractMap.SimpleImmutableEntry;

class EX implements CEE {
   private final kB d;
   private final List<r9> A = new ArrayList<>();
   private static final long a = odd.Xq(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   private EX(kB var1) {
      this.d = var1;
   }

   @Override
   public void w() {
      this.A.clear();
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
      // 00: getstatic a/EX.a J
      // 03: ldc2_w 85054988673123
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 4163953814833087584
      // 0b: lload 2
      // 0c: invokedynamic Ý (JJ)[La/AY; bsm=a/EX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 1
      // 14: aload 4
      // 16: ifnull 3a
      // 19: instanceof a/kB
      // 1c: ifeq 44
      // 1f: goto 2c
      // 22: ldc2_w 4164035211205721849
      // 25: lload 2
      // 26: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/EX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: aload 1
      // 2d: goto 3a
      // 30: ldc2_w 4164035211205721849
      // 33: lload 2
      // 34: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/EX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: checkcast a/kB
      // 3d: astore 5
      // 3f: aload 4
      // 41: ifnonnull 5c
      // 44: new java/lang/IllegalArgumentException
      // 47: dup
      // 48: aload 1
      // 49: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 4c: pop
      // 4d: aconst_null
      // 4e: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 51: athrow
      // 52: ldc2_w 4164035211205721849
      // 55: lload 2
      // 56: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/EX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: aload 0
      // 5d: getfield a/EX.A Ljava/util/List;
      // 60: aload 5
      // 62: getfield a/kB.b La/r9;
      // 65: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 6a: pop
      // 6b: return
      // try (8 -> 13): 14 java/lang/IllegalArgumentException
      // try (11 -> 19): 20 java/lang/IllegalArgumentException
      // try (26 -> 36): 36 java/lang/IllegalArgumentException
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
      // 00: getstatic a/EX.a J
      // 03: ldc2_w 118167216251702
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 69106985595711
      // 0d: lxor
      // 0e: dup2
      // 0f: bipush 32
      // 11: lushr
      // 12: l2i
      // 13: istore 3
      // 14: dup2
      // 15: bipush 32
      // 17: lshl
      // 18: bipush 48
      // 1a: lushr
      // 1b: l2i
      // 1c: istore 4
      // 1e: dup2
      // 1f: bipush 48
      // 21: lshl
      // 22: bipush 48
      // 24: lushr
      // 25: l2i
      // 26: istore 5
      // 28: pop2
      // 29: dup2
      // 2a: ldc2_w 8486043536115
      // 2d: lxor
      // 2e: lstore 6
      // 30: pop2
      // 31: ldc2_w 4223377875959695157
      // 34: lload 1
      // 35: invokedynamic Ý (JJ)[La/AY; bsm=a/EX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: astore 8
      // 3c: aload 0
      // 3d: getfield a/EX.d La/kB;
      // 40: getfield a/kB.t La/n_;
      // 43: invokevirtual a/n_.r ()La/KV;
      // 46: getstatic a/KV.n La/KV;
      // 49: if_acmpne 5a
      // 4c: bipush 1
      // 4d: goto 5b
      // 50: ldc2_w 4223454879184764332
      // 53: lload 1
      // 54: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/EX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: bipush 0
      // 5b: istore 9
      // 5d: aload 8
      // 5f: aload 0
      // 60: getfield a/EX.A Ljava/util/List;
      // 63: iload 9
      // 65: lload 6
      // 67: bipush 3
      // 68: anewarray 4
      // 6b: dup_x2
      // 6c: dup_x2
      // 6d: pop
      // 6e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 71: bipush 2
      // 72: swap
      // 73: aastore
      // 74: dup_x1
      // 75: swap
      // 76: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 79: bipush 1
      // 7a: swap
      // 7b: aastore
      // 7c: dup_x1
      // 7d: swap
      // 7e: bipush 0
      // 7f: swap
      // 80: aastore
      // 81: invokestatic a/kB.E ([Ljava/lang/Object;)I
      // 84: istore 10
      // 86: ifnull d7
      // 89: iload 10
      // 8b: ifne a6
      // 8e: goto 9b
      // 91: ldc2_w 4223454879184764332
      // 94: lload 1
      // 95: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/EX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: athrow
      // 9b: return
      // 9c: ldc2_w 4223454879184764332
      // 9f: lload 1
      // a0: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/EX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: athrow
      // a6: invokestatic a/ia.N ()La/ia;
      // a9: invokeinterface a/ia.K ()La/pX; 1
      // ae: aload 0
      // af: getfield a/EX.d La/kB;
      // b2: getfield a/kB.S La/DV;
      // b5: aload 0
      // b6: getfield a/EX.d La/kB;
      // b9: getfield a/kB.t La/n_;
      // bc: iload 10
      // be: aload 0
      // bf: iload 3
      // c0: iload 4
      // c2: iload 5
      // c4: iload 9
      // c6: invokedynamic accept (La/EX;IIIZ)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, a/EX.lambda$end$0 (IIIZLa/B7;)V, (La/B7;)V ]
      // cb: aload 0
      // cc: getfield a/EX.d La/kB;
      // cf: getfield a/kB.Q Ljava/util/function/Consumer;
      // d2: invokeinterface a/pX.U (La/DV;La/n_;ILjava/util/function/Consumer;Ljava/util/function/Consumer;)V 6
      // d7: return
      // try (37 -> 45): 45 java/lang/IllegalArgumentException
      // try (78 -> 81): 82 java/lang/IllegalArgumentException
      // try (79 -> 87): 87 java/lang/IllegalArgumentException
   }

   private void lambda$end$0(int var1, int var2, int var3, boolean var4, B7 var5) {
      long var6 = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long var8 = var6 ^ 9202768235108L;
      Object[] var10005 = new Object[]{null, this.A, var4, EX::lambda$end$1};
      var10005[0] = var8;
      kB.M(var10005);
   }

   private static void lambda$end$1(B7 var0, r9 var1, int var2) {
      var1.A(var0, var2);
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
         case 1 -> 16;
         case 2 -> 60;
         case 3 -> 62;
         case 4 -> 45;
         case 5 -> 28;
         case 6 -> 46;
         case 7 -> 43;
         case 8 -> 0;
         case 9 -> 47;
         case 10 -> 9;
         case 11 -> 15;
         case 12 -> 31;
         case 13 -> 11;
         case 14 -> 63;
         case 15 -> 48;
         case 16 -> 38;
         case 17 -> 32;
         case 18 -> 61;
         case 19 -> 40;
         case 20 -> 36;
         case 21 -> 50;
         case 22 -> 13;
         case 23 -> 56;
         case 24 -> 19;
         case 25 -> 27;
         case 26 -> 33;
         case 27 -> 52;
         case 28 -> 53;
         case 29 -> 2;
         case 30 -> 12;
         case 31 -> 21;
         case 32 -> 3;
         case 33 -> 51;
         case 34 -> 26;
         case 35 -> 44;
         case 36 -> 10;
         case 37 -> 58;
         case 38 -> 34;
         case 39 -> 41;
         case 40 -> 57;
         case 41 -> 7;
         case 42 -> 30;
         case 43 -> 55;
         case 44 -> 6;
         case 45 -> 4;
         case 46 -> 35;
         case 47 -> 18;
         case 48 -> 24;
         case 49 -> 29;
         case 50 -> 25;
         case 51 -> 17;
         case 52 -> 37;
         case 53 -> 59;
         case 54 -> 8;
         case 55 -> 49;
         case 56 -> 42;
         case 57 -> 14;
         case 58 -> 22;
         case 59 -> 23;
         case 60 -> 1;
         case 61 -> 39;
         case 62 -> 5;
         default -> 54;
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
      b[0] = "R\u0011o\t";
      b[1] = "(\u0007JGQ+H";
      b[2] = "P,|F";
      b[3] = "n@\r8|veO\u001cw\u001bvhD\u001c8>[vF\u000e47tpd\u0003:7jpH\u00147";
      b[4] = "A\"5Ha%J-$\u0007\u0000+A& ]";
      b[5] = "\f\fw09}\u0010\u0002\u0005\nR6J\r}\u007f;\u007f\u001c\u001al@";
      b[6] = ".=\u0002Il\rj#\r_]\u0019\u0017z\u0007Rd\u0001+-Q\u00034p-+\u0007\u0000,Lz}VP]";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, EX.class.getClassLoader());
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
            var12 = b(350603523293177L, 0L);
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
            var23 = b(350603523293177L, 0L);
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
            var23 = b(350603523293177L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 212 && var8 != 242 && var8 != 250 && var8 != 232) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'U') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 221) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 212) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 242) {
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
         throw new RuntimeException("a/EX" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
