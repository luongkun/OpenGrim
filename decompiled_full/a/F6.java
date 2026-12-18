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

public class F6 {
   private static final float H = 32.0F;
   private static final float M = 0.43F;
   private float S;
   private float m = 1.0F;
   private float F = 1.0F;
   private float O;
   private float x;
   private float k;
   private float g;
   private static String b;
   private static final long a = odd.rs(MethodHandles.lookup().lookupClass());
   private static final Object[] c = new Object[8];
   private static final String[] d = new String[8];

   public static float i(float param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/F6.a J
      // 03: ldc2_w 10226440835639
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 4648355267138286062
      // 0b: lload 1
      // 0c: invokedynamic I (JJ)Ljava/lang/String; bsm=a/F6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: fload 0
      // 12: fconst_0
      // 13: ldc 100.0
      // 15: invokestatic java/lang/Math.clamp (FFF)F
      // 18: ldc 100.0
      // 1a: fdiv
      // 1b: fstore 4
      // 1d: astore 3
      // 1e: fload 4
      // 20: aload 3
      // 21: ifnull 46
      // 24: fconst_0
      // 25: fcmpg
      // 26: ifgt 44
      // 29: goto 36
      // 2c: ldc2_w 4648542355150720770
      // 2f: lload 1
      // 30: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/F6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: fconst_0
      // 37: goto 51
      // 3a: ldc2_w 4648542355150720770
      // 3d: lload 1
      // 3e: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/F6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: athrow
      // 44: ldc 32.0
      // 46: fload 4
      // 48: f2d
      // 49: ldc2_w 0.4300000071525574
      // 4c: invokestatic java/lang/Math.pow (DD)D
      // 4f: d2f
      // 50: fmul
      // 51: freturn
      // try (15 -> 21): 22 a/Pl
      // try (18 -> 28): 28 a/Pl
   }

   public F6 C() {
      return new F6().m(this.S).K(this.m).t(this.F).V(this.O).I(this.x).k(this.k).x(this.g);
   }

   @Generated
   public float h() {
      return this.S;
   }

   @Generated
   public float y() {
      return this.m;
   }

   @Generated
   public float S() {
      return this.F;
   }

   @Generated
   public float e() {
      return this.O;
   }

   @Generated
   public float I() {
      return this.x;
   }

   @Generated
   public float b() {
      return this.k;
   }

   @Generated
   public float R() {
      return this.g;
   }

   @Generated
   public F6 m(float var1) {
      this.S = var1;
      return this;
   }

   @Generated
   public F6 K(float var1) {
      this.m = var1;
      return this;
   }

   @Generated
   public F6 t(float var1) {
      this.F = var1;
      return this;
   }

   @Generated
   public F6 V(float var1) {
      this.O = var1;
      return this;
   }

   @Generated
   public F6 I(float var1) {
      this.x = var1;
      return this;
   }

   @Generated
   public F6 k(float var1) {
      this.k = var1;
      return this;
   }

   @Generated
   public F6 x(float var1) {
      this.g = var1;
      return this;
   }

   public static void g(String var0) {
      b = var0;
   }

   public static String B() {
      return b;
   }

   static {
      long var0 = a ^ 87729336417879L;
      a();
      if (a<"I">(3234148563984752014L, var0) == null) {
         a<"I">("CABzKc", 3234423083402023239L, var0);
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
         case 0 -> 55;
         case 1 -> 24;
         case 2 -> 28;
         case 3 -> 18;
         case 4 -> 44;
         case 5 -> 48;
         case 6 -> 31;
         case 7 -> 45;
         case 8 -> 14;
         case 9 -> 12;
         case 10 -> 26;
         case 11 -> 62;
         case 12 -> 35;
         case 13 -> 6;
         case 14 -> 0;
         case 15 -> 13;
         case 16 -> 38;
         case 17 -> 58;
         case 18 -> 8;
         case 19 -> 63;
         case 20 -> 30;
         case 21 -> 23;
         case 22 -> 60;
         case 23 -> 32;
         case 24 -> 36;
         case 25 -> 59;
         case 26 -> 5;
         case 27 -> 10;
         case 28 -> 54;
         case 29 -> 1;
         case 30 -> 7;
         case 31 -> 19;
         case 32 -> 29;
         case 33 -> 2;
         case 34 -> 27;
         case 35 -> 46;
         case 36 -> 42;
         case 37 -> 41;
         case 38 -> 15;
         case 39 -> 25;
         case 40 -> 47;
         case 41 -> 53;
         case 42 -> 50;
         case 43 -> 21;
         case 44 -> 17;
         case 45 -> 57;
         case 46 -> 61;
         case 47 -> 33;
         case 48 -> 37;
         case 49 -> 56;
         case 50 -> 20;
         case 51 -> 22;
         case 52 -> 11;
         case 53 -> 40;
         case 54 -> 34;
         case 55 -> 39;
         case 56 -> 43;
         case 57 -> 52;
         case 58 -> 16;
         case 59 -> 49;
         case 60 -> 3;
         case 61 -> 51;
         case 62 -> 9;
         default -> 4;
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
      c[0] = "[W],";
      c[1] = "O\u001b\u001a\\*\u0004D\u0014\u000b\u0013W\u001cW\u0013\u0002Z";
      c[2] = "Q(4E";
      c[3] = void.class;
      d[3] = "java/lang/Void";
      c[4] = "A9n3E.J6\u007f|$ A={&";
      c[5] = "{2vY;:~s>+\t^~1t\u0011{,(k0KC";
      c[6] = "#83v\u0016c&y{\u0004\u0001\u0007&;1>Vupaudn=$kg=\u0016lpzu\u0004";
      c[7] = "&E6\u001d\u0004:#\u0004~o\u0015^#\u001et\u0016\u0005b+\u000bd\u000f|g\u007f\u0001w\u0016@oj\u0011no";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, F6.class.getClassLoader());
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
            var12 = b(288205292863962L, 0L);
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
            var23 = b(288205292863962L, 0L);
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
            var23 = b(288205292863962L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 245 && var8 != 254 && var8 != 'f' && var8 != 220) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'c') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'I') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 245) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 254) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'f') {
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
         throw new RuntimeException("a/F6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
