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

public abstract class ci extends cm {
   public final HO c;
   public final HO F;
   private static String[] G;
   private static final long a = odd.HE(MethodHandles.lookup().lookupClass());
   private static final Object[] p = new Object[18];
   private static final String[] q = new String[18];

   protected ci(Uj var1, int var2) {
      long var3 = a ^ 94347510299068L;
      super(var1, var2);
      this.c = c<"W">(var1, false, 262977705934903304L, var3);
      this.F = c<"W">(var1, true, 262977705934903304L, var3);
   }

   public final void b(boolean var1) {
      long var2 = a ^ 7849130325722L;
      c<"W">(this.F, var1, -3692828491296098252L, var2);
   }

   public final void f(boolean param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/ci.a J
      // 03: ldc2_w 69584448866256
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 9064969641241098684
      // 0b: lload 3
      // 0c: invokedynamic ÿ (JJ)[Ljava/lang/String; bsm=a/ci.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/ci.c La/HO;
      // 15: iload 1
      // 16: ldc2_w 9064136809790703934
      // 19: lload 3
      // 1a: invokedynamic W (Ljava/lang/Object;ZJJ)V bsm=a/ci.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f: astore 5
      // 21: aload 0
      // 22: iload 1
      // 23: aload 5
      // 25: ifnull 5c
      // 28: ifne 5b
      // 2b: goto 38
      // 2e: ldc2_w 9065001026499252041
      // 31: lload 3
      // 32: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/ci.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: iload 2
      // 39: aload 5
      // 3b: ifnull 5c
      // 3e: goto 4b
      // 41: ldc2_w 9065001026499252041
      // 44: lload 3
      // 45: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/ci.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: ifeq 5f
      // 4e: goto 5b
      // 51: ldc2_w 9065001026499252041
      // 54: lload 3
      // 55: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/ci.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: bipush 1
      // 5c: goto 60
      // 5f: bipush 0
      // 60: ldc2_w 9064264799731266406
      // 63: lload 3
      // 64: invokedynamic W (Ljava/lang/Object;ZJJ)V bsm=a/ci.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: return
      // try (14 -> 19): 20 a/Pl
      // try (18 -> 27): 28 a/Pl
      // try (24 -> 33): 34 a/Pl
   }

   public static void p(String[] var0) {
      G = var0;
   }

   public static String[] D() {
      return G;
   }

   static {
      long var0 = a ^ 27263087421905L;
      b();
      if (c<"ÿ">(1426506054672951237L, var0) != null) {
         c<"ÿ">(new String[1], 1426119588777368870L, var0);
      }
   }

   private static Pl b(Pl var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (q[var4] != null) {
         return var4;
      }

      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 49;
         case 1 -> 59;
         case 2 -> 63;
         case 3 -> 39;
         case 4 -> 50;
         case 5 -> 13;
         case 6 -> 10;
         case 7 -> 33;
         case 8 -> 27;
         case 9 -> 18;
         case 10 -> 30;
         case 11 -> 8;
         case 12 -> 26;
         case 13 -> 44;
         case 14 -> 22;
         case 15 -> 34;
         case 16 -> 29;
         case 17 -> 48;
         case 18 -> 1;
         case 19 -> 47;
         case 20 -> 43;
         case 21 -> 60;
         case 22 -> 20;
         case 23 -> 45;
         case 24 -> 14;
         case 25 -> 9;
         case 26 -> 36;
         case 27 -> 5;
         case 28 -> 12;
         case 29 -> 41;
         case 30 -> 62;
         case 31 -> 46;
         case 32 -> 40;
         case 33 -> 32;
         case 34 -> 52;
         case 35 -> 58;
         case 36 -> 4;
         case 37 -> 19;
         case 38 -> 53;
         case 39 -> 57;
         case 40 -> 35;
         case 41 -> 31;
         case 42 -> 17;
         case 43 -> 0;
         case 44 -> 55;
         case 45 -> 25;
         case 46 -> 51;
         case 47 -> 6;
         case 48 -> 28;
         case 49 -> 21;
         case 50 -> 61;
         case 51 -> 38;
         case 52 -> 15;
         case 53 -> 23;
         case 54 -> 7;
         case 55 -> 56;
         case 56 -> 42;
         case 57 -> 24;
         case 58 -> 3;
         case 59 -> 11;
         case 60 -> 2;
         case 61 -> 16;
         case 62 -> 54;
         default -> 37;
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

      q[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      p[0] = ";F\u0013P";
      p[1] = "\u001a\u0016\u001c;\u0019(o6\u00174\bg\u0012.\u00043\u0001.z";
      p[2] = void.class;
      q[2] = "java/lang/Void";
      p[3] = "Wm*lWI\"M!cF\u0006_U2dOO7";
      p[4] = ":a\u0000!";
      p[5] = boolean.class;
      q[5] = "java/lang/Boolean";
      p[6] = "eF\u000eV";
      p[7] = "XFz\u0000";
      p[8] = "\u0001e\u0014\u0014";
      p[9] = "#XU\u000b`}Vx^\u0004q2+`M\u0003x{C";
      p[10] = "RQrU \u0002Y^c\u001aA\fRUg@";
      p[11] = "\u0016Jb$s\u0011\u0012\fu\u0015bkH\u000f\"-`\u0000\u0006Jbm\u001aR\u0013\u001e}|`\u0000\bMg\u0015";
      p[12] = "]u\u001bni\u0006\u0013hNvW/a6_;)\u001f\u001ak\u0019z*eXhMf>\u001f\ns\u001e|W";
      p[13] = "\u001a\\eSLYG\u000b>Y#T!\b}\u001f]SZU;^^)\u001dK9J\u001dJSVlR#";
      p[14] = "9}Vk!\u0017=;AZ\u0004mg8\u0016b2\u0006)}V\"H";
      p[15] = "35yksV7snZX,hs;$`W55z'\u001a\u00156af3`G-2|Z";
      p[16] = "\u001c\u007fu3G3\u00189b\u0002DI@8m8^5M<{{.u\u0002 1rRx\u00066r\u0002";
      p[17] = "\t\u001bT7`\u0007Q\u0019\u0018d\u000b\u00117\u001bTj3\u0002\\U\u0011*sx";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = p[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(q[var4], false, ci.class.getClassLoader());
            p[var4] = var5;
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
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = q[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            p[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  p[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(750193661267967L, 0L);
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
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = q[var4];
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
            p[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(750193661267967L, 0L);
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
                  p[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(750193661267967L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'Y' && var8 != 210 && var8 != 223 && var8 != 224) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)p[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'W') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 255) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)p[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Y') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 210) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 223) {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/ci" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
