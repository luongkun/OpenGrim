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

public class pI {
   private int v;
   private Ph x;
   private Ph b;
   private CJ7 j;
   private static int K;
   private static final long a = odd.jd(MethodHandles.lookup().lookupClass());
   private static final Object[] c = new Object[12];
   private static final String[] d = new String[12];

   pI(int var1, long var2, Ph var4, Ph var5, CJ7 var6) {
      var2 = a ^ var2;
      int var10000 = a<"Ô">(-5557168222784295346L, var2);
      super();
      int var7 = var10000;

      try {
         this.v = var1;
         this.x = var4;
         this.b = var5;
         this.j = var6;
         if (!a<"Ô">(-5556421233263001611L, var2)) {
            a<"Ô">(++var7, -5557277325132238541L, var2);
         }
      } catch (Pl var8) {
         throw a<"Ô">(var8, -5557423430642559382L, var2);
      }
   }

   public int w() {
      return this.v;
   }

   public boolean X() {
      long var1 = a ^ 64147505616392L;
      int var3 = a<"Ô">(-844029667876318488L, var1);

      try {
         boolean var10000 = this.b.a(new Object[0]);
         if (var3 != 0) {
            return var10000;
         }

         if (!var10000) {
            return true;
         }
      } catch (Pl var4) {
         throw a<"Ô">(var4, -844089886814351165L, var1);
      }

      return false;
   }

   public void h(LU param1, long param2, boolean param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/pI.a J
      // 03: ldc2_w 25998893598474
      // 06: lxor
      // 07: lstore 5
      // 09: lload 5
      // 0b: dup2
      // 0c: ldc2_w 5405377996772
      // 0f: lxor
      // 10: lstore 7
      // 12: pop2
      // 13: ldc2_w -6536048451899161622
      // 16: lload 5
      // 18: invokedynamic Ô (JJ)I bsm=a/pI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: istore 9
      // 1f: iload 4
      // 21: iload 9
      // 23: ifne 5c
      // 26: ifeq 71
      // 29: goto 37
      // 2c: ldc2_w -6536098228143259199
      // 2f: lload 5
      // 31: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/pI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: aload 0
      // 38: iload 9
      // 3a: ifne 72
      // 3d: goto 4b
      // 40: ldc2_w -6536098228143259199
      // 43: lload 5
      // 45: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/pI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: invokevirtual a/pI.X ()Z
      // 4e: goto 5c
      // 51: ldc2_w -6536098228143259199
      // 54: lload 5
      // 56: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/pI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: ifeq 71
      // 5f: aload 0
      // 60: getfield a/pI.b La/Ph;
      // 63: goto 75
      // 66: ldc2_w -6536098228143259199
      // 69: lload 5
      // 6b: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/pI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: athrow
      // 71: aload 0
      // 72: getfield a/pI.x La/Ph;
      // 75: aload 1
      // 76: lload 2
      // 77: lload 7
      // 79: bipush 3
      // 7a: anewarray 4
      // 7d: dup_x2
      // 7e: dup_x2
      // 7f: pop
      // 80: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 83: bipush 2
      // 84: swap
      // 85: aastore
      // 86: dup_x2
      // 87: dup_x2
      // 88: pop
      // 89: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8c: bipush 1
      // 8d: swap
      // 8e: aastore
      // 8f: dup_x1
      // 90: swap
      // 91: bipush 0
      // 92: swap
      // 93: aastore
      // 94: invokevirtual a/Ph.x ([Ljava/lang/Object;)V
      // 97: return
      // try (14 -> 18): 19 a/Pl
      // try (17 -> 26): 27 a/Pl
      // try (23 -> 32): 33 a/Pl
      // try (37 -> 41): 41 a/Pl
   }

   public void Y(LU var1) {
      long var2 = a ^ 64755078162047L;
      long var4 = var2 ^ 110540444990620L;
      this.j.E(new Object[]{var1, var4});
   }

   public static void A(int var0) {
      K = var0;
   }

   public static int s() {
      return K;
   }

   public static int Q() {
      int var0 = s();
      return var0 == 0 ? 60 : 0;
   }

   static {
      long var0 = a ^ 109600058147812L;
      a();
      if (a<"Ô">(7036098733445400324L, var0) != 0) {
         a<"Ô">(3, 7036289629566870134L, var0);
      }
   }

   private static Pl a(Pl var0) {
      return var0;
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
         case 0 -> 57;
         case 1 -> 40;
         case 2 -> 31;
         case 3 -> 54;
         case 4 -> 13;
         case 5 -> 63;
         case 6 -> 41;
         case 7 -> 59;
         case 8 -> 19;
         case 9 -> 28;
         case 10 -> 29;
         case 11 -> 48;
         case 12 -> 6;
         case 13 -> 55;
         case 14 -> 53;
         case 15 -> 42;
         case 16 -> 44;
         case 17 -> 0;
         case 18 -> 58;
         case 19 -> 47;
         case 20 -> 62;
         case 21 -> 15;
         case 22 -> 61;
         case 23 -> 46;
         case 24 -> 32;
         case 25 -> 39;
         case 26 -> 9;
         case 27 -> 56;
         case 28 -> 26;
         case 29 -> 25;
         case 30 -> 30;
         case 31 -> 27;
         case 32 -> 38;
         case 33 -> 4;
         case 34 -> 22;
         case 35 -> 1;
         case 36 -> 43;
         case 37 -> 52;
         case 38 -> 23;
         case 39 -> 14;
         case 40 -> 8;
         case 41 -> 50;
         case 42 -> 20;
         case 43 -> 3;
         case 44 -> 11;
         case 45 -> 45;
         case 46 -> 51;
         case 47 -> 7;
         case 48 -> 2;
         case 49 -> 33;
         case 50 -> 16;
         case 51 -> 17;
         case 52 -> 60;
         case 53 -> 12;
         case 54 -> 35;
         case 55 -> 24;
         case 56 -> 5;
         case 57 -> 34;
         case 58 -> 37;
         case 59 -> 21;
         case 60 -> 18;
         case 61 -> 36;
         case 62 -> 49;
         default -> 10;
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
      c[0] = "3qUn";
      c[1] = int.class;
      d[1] = "java/lang/Integer";
      c[2] = void.class;
      d[2] = "java/lang/Void";
      c[3] = "?+\u00160";
      c[4] = boolean.class;
      d[4] = "java/lang/Boolean";
      c[5] = "Ii\u00169";
      c[6] = "L\u0011jXctG\u001e{\u0017\u0002zL\u0015\u007fM";
      c[7] = "^U}]L\u0010\u001eZ/^}3d\t=A\u0012\u001f\u0014O.\u000f\u001bz";
      c[8] = "\"h>\u000e}\u0001 n70der~{\t/_w-zK\u001f";
      c[9] = "%2,{f''4%EmCw439yx4sh+\u0004x7((8?;ps:E";
      c[10] = "\u001bC\u001c&DM\u0019E\u0015\u0018\u007f)KUY!\u0016\u0013N\u0006Xc&";
      c[11] = "tfX\u000f\u0005Uv`Q1.1$p\u001d\bW\u000b!#\u001cJg\u000b$+R^\u001cVmyF1";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, pI.class.getClassLoader());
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
            var12 = b(482246867402053L, 0L);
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
            var23 = b(482246867402053L, 0L);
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
            var23 = b(482246867402053L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 240 && var8 != 199 && var8 != 214 && var8 != 245) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'k') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 212) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 240) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 199) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 214) {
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
         throw new RuntimeException("a/pI" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
