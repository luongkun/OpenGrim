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

class VT extends Vb {
   final O6 this$0;
   private static final long a = odd.jF(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   private VT(O6 var1) {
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
      // 00: getstatic a/VT.a J
      // 03: ldc2_w 64234022669038
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 4967743219697989401
      // 0b: lload 1
      // 0c: invokedynamic h (JJ)[I bsm=a/VT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 63
      // 17: getfield a/VT.this$0 La/O6;
      // 1a: invokevirtual a/O6.q ()La/f;
      // 1d: ifnull 55
      // 20: goto 2d
      // 23: ldc2_w 4967499297489416144
      // 26: lload 1
      // 27: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/VT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: athrow
      // 2d: aload 0
      // 2e: aload 3
      // 2f: ifnonnull 85
      // 32: goto 3f
      // 35: ldc2_w 4967499297489416144
      // 38: lload 1
      // 39: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/VT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: getfield a/VT.this$0 La/O6;
      // 42: getfield a/O6.sK La/Le;
      // 45: ifnonnull 6c
      // 48: goto 55
      // 4b: ldc2_w 4967499297489416144
      // 4e: lload 1
      // 4f: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/VT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: aload 0
      // 56: goto 63
      // 59: ldc2_w 4967499297489416144
      // 5c: lload 1
      // 5d: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/VT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: getfield a/VT.this$0 La/O6;
      // 66: aconst_null
      // 67: putfield a/O6.sF La/f;
      // 6a: bipush 0
      // 6b: ireturn
      // 6c: aload 0
      // 6d: getfield a/VT.this$0 La/O6;
      // 70: aload 3
      // 71: ifnonnull 9f
      // 74: invokestatic a/O6.k (La/O6;)V
      // 77: aload 0
      // 78: goto 85
      // 7b: ldc2_w 4967499297489416144
      // 7e: lload 1
      // 7f: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/VT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: athrow
      // 85: getfield a/VT.this$0 La/O6;
      // 88: getfield a/O6.sA La/OB;
      // 8b: ifnonnull ea
      // 8e: aload 0
      // 8f: getfield a/VT.this$0 La/O6;
      // 92: goto 9f
      // 95: ldc2_w 4967499297489416144
      // 98: lload 1
      // 99: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/VT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e: athrow
      // 9f: getfield a/O6.sK La/Le;
      // a2: invokevirtual a/Le.K ()Z
      // a5: aload 3
      // a6: ifnonnull eb
      // a9: ifne ea
      // ac: goto b9
      // af: ldc2_w 4967499297489416144
      // b2: lload 1
      // b3: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/VT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b8: athrow
      // b9: aload 0
      // ba: getfield a/VT.this$0 La/O6;
      // bd: getfield a/O6.s7 La/Le;
      // c0: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // c3: checkcast a/Le
      // c6: invokevirtual a/Le.K ()Z
      // c9: aload 3
      // ca: ifnonnull eb
      // cd: goto da
      // d0: ldc2_w 4967499297489416144
      // d3: lload 1
      // d4: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/VT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d9: athrow
      // da: ifeq ee
      // dd: goto ea
      // e0: ldc2_w 4967499297489416144
      // e3: lload 1
      // e4: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/VT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e9: athrow
      // ea: bipush 1
      // eb: goto ef
      // ee: bipush 0
      // ef: ireturn
      // try (8 -> 14): 15 a/Pl
      // try (11 -> 22): 23 a/Pl
      // try (19 -> 30): 31 a/Pl
      // try (27 -> 36): 37 a/Pl
      // try (46 -> 52): 53 a/Pl
      // try (57 -> 62): 63 a/Pl
      // try (67 -> 72): 73 a/Pl
      // try (71 -> 85): 86 a/Pl
      // try (77 -> 91): 92 a/Pl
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
         case 0 -> 39;
         case 1 -> 41;
         case 2 -> 40;
         case 3 -> 56;
         case 4 -> 25;
         case 5 -> 53;
         case 6 -> 8;
         case 7 -> 10;
         case 8 -> 15;
         case 9 -> 19;
         case 10 -> 23;
         case 11 -> 3;
         case 12 -> 57;
         case 13 -> 62;
         case 14 -> 0;
         case 15 -> 29;
         case 16 -> 50;
         case 17 -> 13;
         case 18 -> 35;
         case 19 -> 32;
         case 20 -> 51;
         case 21 -> 45;
         case 22 -> 16;
         case 23 -> 17;
         case 24 -> 44;
         case 25 -> 11;
         case 26 -> 38;
         case 27 -> 63;
         case 28 -> 61;
         case 29 -> 4;
         case 30 -> 33;
         case 31 -> 30;
         case 32 -> 26;
         case 33 -> 18;
         case 34 -> 49;
         case 35 -> 28;
         case 36 -> 36;
         case 37 -> 42;
         case 38 -> 47;
         case 39 -> 48;
         case 40 -> 14;
         case 41 -> 27;
         case 42 -> 34;
         case 43 -> 60;
         case 44 -> 24;
         case 45 -> 52;
         case 46 -> 37;
         case 47 -> 21;
         case 48 -> 46;
         case 49 -> 59;
         case 50 -> 9;
         case 51 -> 58;
         case 52 -> 2;
         case 53 -> 43;
         case 54 -> 1;
         case 55 -> 55;
         case 56 -> 20;
         case 57 -> 54;
         case 58 -> 31;
         case 59 -> 22;
         case 60 -> 6;
         case 61 -> 5;
         case 62 -> 7;
         default -> 12;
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
      b[0] = "[@>j";
      b[1] = "\u001983\t";
      b[2] = "\u000fsUnb";
      b[3] = "22";
      b[4] = "\u001eT\u000fP\t}\u0015[\u001e\u001fhs\u001eP\u001aE";
      b[5] = "#)h\u000bYL|7k:K}~;`\\\u001f\u0013x(5\u0003\"D,4b\u0007LB?a=:";
      b[6] = "-ga2:>.ni#E8\u00141v0\u007f-zv#&<F";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, VT.class.getClassLoader());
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
            var12 = f(316607548020891L, 0L);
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
            var23 = f(316607548020891L, 0L);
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
            var23 = f(316607548020891L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 202 && var8 != 204 && var8 != 248 && var8 != 'X') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 195) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'h') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 202) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 204) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 248) {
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
         throw new RuntimeException("a/VT" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
