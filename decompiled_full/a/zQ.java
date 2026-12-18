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
import java.util.function.BooleanSupplier;

public class zQ implements AutoCloseable {
   private static final HK[] T = HK.values();
   private final bJ f;
   private final bZ j;
   private final Sz p;
   private static final long a = odd.Xj(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[18];
   private static final String[] c = new String[18];

   public zQ(Object var1, bJ var2, bZ var3) {
      long var4 = a ^ 93046499782889L;
      super();
      this.f = var2;
      this.j = var3;
      a<"y">(2779902044112489906L, var4);
      this.p = new Sz(var1, HK.G, 5.0, 8.0, false);

      try {
         if (!a<"y">(2779533091613125083L, var4)) {
            a<"y">("LdBjZb", 2779957045669723423L, var4);
         }
      } catch (Pl var7) {
         throw a<"y">(var7, 2779837216176302313L, var4);
      }
   }

   public void d() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/zQ.a J
      // 03: ldc2_w 100604567245023
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: getfield a/zQ.p La/Sz;
      // 0c: getstatic a/zQ.T [La/HK;
      // 0f: aload 0
      // 10: getfield a/zQ.j La/bZ;
      // 13: ldc2_w 5090522698726050481
      // 16: lload 1
      // 17: invokedynamic A (Ljava/lang/Object;JJ)I bsm=a/zQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c: aaload
      // 1d: aload 0
      // 1e: getfield a/zQ.f La/bJ;
      // 21: bipush 0
      // 22: ldc2_w 5090557515834148643
      // 25: lload 1
      // 26: invokedynamic A (Ljava/lang/Object;IJJ)I bsm=a/zQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: i2d
      // 2c: aload 0
      // 2d: getfield a/zQ.f La/bJ;
      // 30: bipush 1
      // 31: ldc2_w 5090557515834148643
      // 34: lload 1
      // 35: invokedynamic A (Ljava/lang/Object;IJJ)I bsm=a/zQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: i2d
      // 3b: invokevirtual a/Sz.v (La/HK;DD)V
      // 3e: ldc2_w 5089698638361947524
      // 41: lload 1
      // 42: invokedynamic y (JJ)Ljava/lang/String; bsm=a/zQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: aload 0
      // 48: getfield a/zQ.p La/Sz;
      // 4b: invokevirtual a/Sz.K ()V
      // 4e: astore 3
      // 4f: aload 3
      // 50: ifnull 84
      // 53: ldc2_w 5090454342396561901
      // 56: lload 1
      // 57: invokedynamic y (JJ)Z bsm=a/zQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: ifeq 7a
      // 5f: goto 6c
      // 62: ldc2_w 5090748627173116127
      // 65: lload 1
      // 66: invokedynamic y (Ljava/lang/Object;JJ)La/Pl; bsm=a/zQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: bipush 0
      // 6d: goto 7b
      // 70: ldc2_w 5090748627173116127
      // 73: lload 1
      // 74: invokedynamic y (Ljava/lang/Object;JJ)La/Pl; bsm=a/zQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: athrow
      // 7a: bipush 1
      // 7b: ldc2_w 5090648253309775100
      // 7e: lload 1
      // 7f: invokedynamic y (ZJJ)V bsm=a/zQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: return
      // try (35 -> 41): 42 a/Pl
      // try (37 -> 48): 48 a/Pl
   }

   public boolean S() {
      return this.p.e();
   }

   public int d(BooleanSupplier var1) {
      return this.p.t(var1);
   }

   @Override
   public void close() {
      this.p.close();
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
         case 0 -> 21;
         case 1 -> 8;
         case 2 -> 23;
         case 3 -> 35;
         case 4 -> 52;
         case 5 -> 13;
         case 6 -> 51;
         case 7 -> 41;
         case 8 -> 29;
         case 9 -> 5;
         case 10 -> 15;
         case 11 -> 22;
         case 12 -> 4;
         case 13 -> 30;
         case 14 -> 1;
         case 15 -> 10;
         case 16 -> 9;
         case 17 -> 11;
         case 18 -> 27;
         case 19 -> 31;
         case 20 -> 26;
         case 21 -> 63;
         case 22 -> 43;
         case 23 -> 47;
         case 24 -> 61;
         case 25 -> 58;
         case 26 -> 18;
         case 27 -> 60;
         case 28 -> 24;
         case 29 -> 3;
         case 30 -> 25;
         case 31 -> 6;
         case 32 -> 42;
         case 33 -> 56;
         case 34 -> 19;
         case 35 -> 45;
         case 36 -> 14;
         case 37 -> 16;
         case 38 -> 38;
         case 39 -> 53;
         case 40 -> 17;
         case 41 -> 12;
         case 42 -> 44;
         case 43 -> 40;
         case 44 -> 32;
         case 45 -> 36;
         case 46 -> 54;
         case 47 -> 0;
         case 48 -> 50;
         case 49 -> 57;
         case 50 -> 20;
         case 51 -> 33;
         case 52 -> 7;
         case 53 -> 2;
         case 54 -> 34;
         case 55 -> 55;
         case 56 -> 37;
         case 57 -> 46;
         case 58 -> 62;
         case 59 -> 49;
         case 60 -> 39;
         case 61 -> 28;
         case 62 -> 48;
         default -> 59;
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
      b[0] = "0\u0002HP";
      b[1] = boolean.class;
      c[1] = "java/lang/Boolean";
      b[2] = "\u0002*Gr";
      b[3] = "\bqh\u0007";
      b[4] = "_\t\u0013";
      b[5] = "\u0001\u0019\u0005\fQ5\n\u0016\u0014C,-\u0019\u0011\u001d\n";
      b[6] = void.class;
      c[6] = "java/lang/Void";
      b[7] = "4I0u";
      b[8] = int.class;
      c[8] = "java/lang/Integer";
      b[9] = "p\f:F";
      b[10] = "\ntL0A\u001c\u0001{]\u007f \u0012\npY%";
      b[11] = "\u0019Z-\n\u0011%\u0013\u00030u\"\u0018D\u0006|\u0010Q~\u001dQ3\u000bk";
      b[12] = "AM\"^nf\u001eB|T\u001fN|\u0011c\u001e}.\u000eVlD/\u001e";
      b[13] = "y\tbI-1'\u0004`PP\u0016GW#\u00032b5\u0010,Y`Rz\u0015f[` =\u001a<\tP";
      b[14] = "\u0012jcFU\u0018\u00183~9W%O62\\\u0015C\u0016a}G/\u0019\u001b~b\u0004\u001fE\u001b5g9";
      b[15] = "w2>A+I6&5CVZNn5\u0006kR1=nA73t4h\u00067L'o/ZV";
      b[16] = "#_\u0016\u0018#hr\u0002AGHD\u0018SFF%?d\u0002\u0012\u001ar\u0004";
      b[17] = "\u007fy-|}\u0012.$z#\u00169Du}\"{E8$)~,~x$6&+N$$}#\u0016";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, zQ.class.getClassLoader());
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
            var12 = b(730297920244374L, 0L);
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
            var23 = b(730297920244374L, 0L);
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
            var23 = b(730297920244374L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'R' && var8 != 255 && var8 != 227 && var8 != 220) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'A') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'y') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'R') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 255) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 227) {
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
         throw new RuntimeException("a/zQ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
