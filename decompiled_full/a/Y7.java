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
import lombok.Generated;

public class Y7 extends Jn {
   private M3 S;
   private pl Y;
   private float X;
   private Pg B;
   private float d;
   private CNB h;
   private static final long a = odd.Wx(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[12];
   private static final String[] c = new String[12];

   @Generated
   public M3 y() {
      return this.S;
   }

   @Generated
   public pl h() {
      return this.Y;
   }

   @Generated
   public float s() {
      return this.X;
   }

   @Generated
   public Pg d() {
      return this.B;
   }

   @Generated
   public float a() {
      return this.d;
   }

   @Generated
   public CNB R() {
      return this.h;
   }

   @Generated
   public Y7(M3 param1, pl param2, float param3, Pg param4, float param5, CNB param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Y7.a J
      // 03: ldc2_w 96566353566678
      // 06: lxor
      // 07: lstore 7
      // 09: aload 0
      // 0a: invokespecial a/Jn.<init> ()V
      // 0d: ldc2_w 5250720735093505063
      // 10: lload 7
      // 12: invokedynamic B (JJ)[La/AY; bsm=a/Y7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17: aload 0
      // 18: aload 1
      // 19: putfield a/Y7.S La/M3;
      // 1c: astore 9
      // 1e: aload 0
      // 1f: aload 2
      // 20: putfield a/Y7.Y La/pl;
      // 23: aload 0
      // 24: fload 3
      // 25: putfield a/Y7.X F
      // 28: aload 0
      // 29: aload 4
      // 2b: putfield a/Y7.B La/Pg;
      // 2e: aload 0
      // 2f: fload 5
      // 31: putfield a/Y7.d F
      // 34: aload 0
      // 35: aload 6
      // 37: putfield a/Y7.h La/CNB;
      // 3a: aload 9
      // 3c: ifnull 74
      // 3f: ldc2_w 5250810898011672087
      // 42: lload 7
      // 44: invokedynamic B (JJ)Z bsm=a/Y7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: ifeq 69
      // 4c: goto 5a
      // 4f: ldc2_w 5250886050945355692
      // 52: lload 7
      // 54: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/Y7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: bipush 0
      // 5b: goto 6a
      // 5e: ldc2_w 5250886050945355692
      // 61: lload 7
      // 63: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/Y7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: bipush 1
      // 6a: ldc2_w 5250646648934094761
      // 6d: lload 7
      // 6f: invokedynamic B (ZJJ)V bsm=a/Y7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: return
      // try (13 -> 34): 35 a/Pl
      // try (30 -> 41): 41 a/Pl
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
         case 0 -> 22;
         case 1 -> 11;
         case 2 -> 8;
         case 3 -> 44;
         case 4 -> 6;
         case 5 -> 46;
         case 6 -> 1;
         case 7 -> 33;
         case 8 -> 32;
         case 9 -> 58;
         case 10 -> 35;
         case 11 -> 54;
         case 12 -> 27;
         case 13 -> 55;
         case 14 -> 7;
         case 15 -> 59;
         case 16 -> 51;
         case 17 -> 34;
         case 18 -> 41;
         case 19 -> 37;
         case 20 -> 48;
         case 21 -> 40;
         case 22 -> 16;
         case 23 -> 39;
         case 24 -> 21;
         case 25 -> 60;
         case 26 -> 47;
         case 27 -> 26;
         case 28 -> 0;
         case 29 -> 12;
         case 30 -> 19;
         case 31 -> 61;
         case 32 -> 29;
         case 33 -> 5;
         case 34 -> 31;
         case 35 -> 50;
         case 36 -> 49;
         case 37 -> 52;
         case 38 -> 20;
         case 39 -> 57;
         case 40 -> 42;
         case 41 -> 10;
         case 42 -> 62;
         case 43 -> 15;
         case 44 -> 17;
         case 45 -> 25;
         case 46 -> 13;
         case 47 -> 24;
         case 48 -> 53;
         case 49 -> 38;
         case 50 -> 3;
         case 51 -> 23;
         case 52 -> 30;
         case 53 -> 56;
         case 54 -> 18;
         case 55 -> 4;
         case 56 -> 45;
         case 57 -> 43;
         case 58 -> 63;
         case 59 -> 28;
         case 60 -> 36;
         case 61 -> 14;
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

   private static void b() {
      b[0] = "=\u0005\u0006k";
      b[1] = "e:\u0019g8\u007f\u0005";
      b[2] = "`9[\u001d";
      b[3] = boolean.class;
      c[3] = "java/lang/Boolean";
      b[4] = void.class;
      c[4] = "java/lang/Void";
      b[5] = "_pJ,";
      b[6] = "uT1\f";
      b[7] = "aHN?7\u0006jG_pV\baL[*";
      b[8] = "N,03Yv\u001c;:UxMS4f*\u0006+S4jU";
      b[9] = "\u001e09nj)Y:f6\u00076'r2f\u007f3\u0019#!kcN\u001cvaq{<\u001e62l\u0007";
      b[10] = "\"E\u001bc?\u0000sK\u0007j\u0001\n\u0019\u001c\u0018yb\rkLA8`c%G\u0003fo\u0011u\u001eBd\u0001";
      b[11] = "].n*=y\u001a$1rP~dle\"(cZ=v/4\u001e";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, Y7.class.getClassLoader());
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
            var12 = f(519981915444732L, 0L);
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
            var23 = f(519981915444732L, 0L);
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
            var23 = f(519981915444732L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'Q' && var8 != 201 && var8 != 241 && var8 != 211) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 252) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'B') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Q') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 201) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 241) {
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
         throw new RuntimeException("a/Y7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
