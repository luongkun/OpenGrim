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
import lombok.Generated;

public class Dw {
   private C0D P;
   private _F Q;
   private static int p;
   private static final long a = odd.FL(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[9];
   private static final String[] c = new String[9];

   public C0D U() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Dw.a J
      // 03: ldc2_w 37341733717036
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -6639817851995800324
      // 0b: lload 1
      // 0c: invokedynamic Q (JJ)I bsm=a/Dw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifeq 3f
      // 17: getfield a/Dw.P La/C0D;
      // 1a: ifnonnull 3e
      // 1d: goto 2a
      // 20: ldc2_w -6639758966710119410
      // 23: lload 1
      // 24: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: invokestatic a/Rc.I ()La/C0D;
      // 2e: putfield a/Dw.P La/C0D;
      // 31: goto 3e
      // 34: ldc2_w -6639758966710119410
      // 37: lload 1
      // 38: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: aload 0
      // 3f: getfield a/Dw.P La/C0D;
      // 42: areturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 21): 22 a/Pl
   }

   void d(Object[] var1) {
      this.Q = (_F)var1[0];
   }

   public void J(Runnable var1) {
      ia.N().R().e(var1);
   }

   public a9 p(List<SI> var1, boolean var2, float var3) {
      return ia.N().z().A(var1, var2, var3);
   }

   public C0D m(pD var1, float var2, float var3, int var4) {
      return ia.N().z().G(var1, var2, var3, var4);
   }

   void U(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Dw.a J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: ldc2_w 5317662953001996260
      // 09: lload 1
      // 0a: invokedynamic Q (JJ)I bsm=a/Dw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f: istore 3
      // 10: iload 3
      // 11: invokestatic a/ia.N ()La/ia;
      // 14: invokeinterface a/ia.z ()La/CEv; 1
      // 19: invokeinterface a/CEv.m ()V 1
      // 1e: ifne 49
      // 21: aload 0
      // 22: getfield a/Dw.P La/C0D;
      // 25: ifnull 4e
      // 28: goto 35
      // 2b: ldc2_w 5317862196884323864
      // 2e: lload 1
      // 2f: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: aload 0
      // 36: getfield a/Dw.P La/C0D;
      // 39: invokestatic a/Rc.e (La/C0D;)V
      // 3c: goto 49
      // 3f: ldc2_w 5317862196884323864
      // 42: lload 1
      // 43: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: aload 0
      // 4a: aconst_null
      // 4b: putfield a/Dw.P La/C0D;
      // 4e: return
      // try (8 -> 16): 17 a/Pl
      // try (13 -> 24): 25 a/Pl
   }

   void n(Object[] var1) {
      this.Q = null;
   }

   @Generated
   public _F k() {
      return this.Q;
   }

   public static void i(int var0) {
      p = var0;
   }

   public static int I() {
      return p;
   }

   public static int D() {
      int var0 = I();
      return var0 == 0 ? 22 : 0;
   }

   static {
      long var0 = a ^ 103218917444076L;
      a();
      if (a<"Q">(3322210396832575804L, var0) == 0) {
         a<"Q">(14, 3321719697094553153L, var0);
      }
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
         case 0 -> 5;
         case 1 -> 38;
         case 2 -> 31;
         case 3 -> 52;
         case 4 -> 4;
         case 5 -> 22;
         case 6 -> 45;
         case 7 -> 42;
         case 8 -> 2;
         case 9 -> 9;
         case 10 -> 33;
         case 11 -> 21;
         case 12 -> 57;
         case 13 -> 56;
         case 14 -> 62;
         case 15 -> 12;
         case 16 -> 37;
         case 17 -> 8;
         case 18 -> 20;
         case 19 -> 49;
         case 20 -> 58;
         case 21 -> 41;
         case 22 -> 19;
         case 23 -> 11;
         case 24 -> 55;
         case 25 -> 48;
         case 26 -> 6;
         case 27 -> 59;
         case 28 -> 60;
         case 29 -> 50;
         case 30 -> 35;
         case 31 -> 43;
         case 32 -> 61;
         case 33 -> 34;
         case 34 -> 51;
         case 35 -> 3;
         case 36 -> 0;
         case 37 -> 13;
         case 38 -> 54;
         case 39 -> 10;
         case 40 -> 32;
         case 41 -> 18;
         case 42 -> 44;
         case 43 -> 46;
         case 44 -> 36;
         case 45 -> 30;
         case 46 -> 7;
         case 47 -> 15;
         case 48 -> 24;
         case 49 -> 16;
         case 50 -> 53;
         case 51 -> 29;
         case 52 -> 47;
         case 53 -> 40;
         case 54 -> 39;
         case 55 -> 14;
         case 56 -> 1;
         case 57 -> 23;
         case 58 -> 17;
         case 59 -> 26;
         case 60 -> 28;
         case 61 -> 27;
         case 62 -> 25;
         default -> 63;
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
      b[0] = "&\t:|";
      b[1] = "ouQg";
      b[2] = int.class;
      c[2] = "java/lang/Integer";
      b[3] = void.class;
      c[3] = "java/lang/Void";
      b[4] = "N_B^\u0003\u0018EPS\u0011b\u0016N[WK";
      b[5] = "uL\u001bz%\u001bf\u001a\u0007\u0016\u0016g-\u0005\n)6\u001bw\u001aYgZ";
      b[6] = "7\u0003J\u001d*7$UVq<K/I\u000f\u000f<vmIQq,0lL\\Ln022";
      b[7] = "\u001e\u001bB[x\f\rM^7FpFRS\bk\f\u001cM\u0000F\u0007";
      b[8] = "\u0005\u0015(0\u000b\"\u0016C4\\\u0015^]\\9c\u0018\"\u0007Cj-td\u0004D:?\u000e1\u0007\u0018j\\";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, Dw.class.getClassLoader());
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
            var12 = b(288442677815706L, 0L);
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
            var23 = b(288442677815706L, 0L);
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
            var23 = b(288442677815706L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 221 && var8 != 216 && var8 != 255 && var8 != 204) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'P') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'Q') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 221) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 216) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 255) {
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
         throw new RuntimeException("a/Dw" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
