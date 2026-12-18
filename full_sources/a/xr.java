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
import lombok.Generated;

public class xr {
   protected List<AY> y = new ArrayList<>();
   private static String[] m;
   private static final long eb = odd.WC(MethodHandles.lookup().lookupClass());
   private static final Object[] sb = new Object[9];
   private static final String[] tb = new String[9];

   public boolean G() {
      return false;
   }

   public <T extends AY> T S(T var1) {
      this.y.add(var1);
      return (T)var1;
   }

   public void F(AY param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/xr.eb J
      // 03: ldc2_w 110055648221347
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -7527024987942706808
      // 0b: lload 3
      // 0c: invokedynamic J (JJ)[Ljava/lang/String; bsm=a/xr.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: aload 0
      // 14: aload 5
      // 16: ifnonnull 40
      // 19: getfield a/xr.y Ljava/util/List;
      // 1c: aload 1
      // 1d: invokeinterface java/util/List.remove (Ljava/lang/Object;)Z 2
      // 22: ifeq 58
      // 25: goto 32
      // 28: ldc2_w -7527420144334808214
      // 2b: lload 3
      // 2c: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/xr.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: athrow
      // 32: aload 0
      // 33: goto 40
      // 36: ldc2_w -7527420144334808214
      // 39: lload 3
      // 3a: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/xr.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: getfield a/xr.y Ljava/util/List;
      // 43: iload 2
      // 44: i2l
      // 45: bipush 0
      // 46: aload 0
      // 47: getfield a/xr.y Ljava/util/List;
      // 4a: invokeinterface java/util/List.size ()I 1
      // 4f: invokestatic java/lang/Math.clamp (JII)I
      // 52: aload 1
      // 53: invokeinterface java/util/List.add (ILjava/lang/Object;)V 3
      // 58: return
      // try (8 -> 15): 16 a/Pl
      // try (11 -> 21): 22 a/Pl
   }

   public void G(AY param1, AY param2, boolean param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/xr.eb J
      // 03: ldc2_w 33898783381282
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w -2878969579528262135
      // 0c: lload 4
      // 0e: invokedynamic J (JJ)[Ljava/lang/String; bsm=a/xr.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 6
      // 15: aload 1
      // 16: aload 2
      // 17: if_acmpeq 76
      // 1a: aload 0
      // 1b: getfield a/xr.y Ljava/util/List;
      // 1e: aload 1
      // 1f: aload 6
      // 21: ifnonnull 6e
      // 24: goto 32
      // 27: ldc2_w -2879979882439404309
      // 2a: lload 4
      // 2c: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/xr.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: athrow
      // 32: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 37: ifeq 76
      // 3a: goto 48
      // 3d: ldc2_w -2879979882439404309
      // 40: lload 4
      // 42: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/xr.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: aload 0
      // 49: aload 6
      // 4b: ifnonnull 8e
      // 4e: goto 5c
      // 51: ldc2_w -2879979882439404309
      // 54: lload 4
      // 56: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/xr.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: getfield a/xr.y Ljava/util/List;
      // 5f: aload 2
      // 60: goto 6e
      // 63: ldc2_w -2879979882439404309
      // 66: lload 4
      // 68: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/xr.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 73: ifne 82
      // 76: return
      // 77: ldc2_w -2879979882439404309
      // 7a: lload 4
      // 7c: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/xr.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: athrow
      // 82: aload 0
      // 83: getfield a/xr.y Ljava/util/List;
      // 86: aload 1
      // 87: invokeinterface java/util/List.remove (Ljava/lang/Object;)Z 2
      // 8c: pop
      // 8d: aload 0
      // 8e: getfield a/xr.y Ljava/util/List;
      // 91: aload 0
      // 92: getfield a/xr.y Ljava/util/List;
      // 95: aload 2
      // 96: invokeinterface java/util/List.indexOf (Ljava/lang/Object;)I 2
      // 9b: iload 3
      // 9c: aload 6
      // 9e: ifnonnull b3
      // a1: ifeq b6
      // a4: goto b2
      // a7: ldc2_w -2879979882439404309
      // aa: lload 4
      // ac: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/xr.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1: athrow
      // b2: bipush 1
      // b3: goto b7
      // b6: bipush 0
      // b7: iadd
      // b8: aload 1
      // b9: invokeinterface java/util/List.add (ILjava/lang/Object;)V 3
      // be: return
      // try (8 -> 16): 17 a/Pl
      // try (11 -> 23): 24 a/Pl
      // try (21 -> 31): 32 a/Pl
      // try (28 -> 38): 39 a/Pl
      // try (43 -> 46): 46 a/Pl
      // try (56 -> 65): 66 a/Pl
   }

   @Generated
   public List<AY> c() {
      return this.y;
   }

   @Generated
   public xr s(List<AY> var1) {
      this.y = var1;
      return this;
   }

   public static void t(String[] var0) {
      m = var0;
   }

   public static String[] L() {
      return m;
   }

   static {
      long var0 = eb ^ 29070714749830L;
      ab();
      if (g<"J">(-8309180003235480915L, var0) != null) {
         g<"J">(new String[5], -8309219893494299602L, var0);
      }
   }

   private static Pl d(Pl var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (tb[var4] != null) {
         return var4;
      }

      Object var5 = sb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 31;
         case 1 -> 39;
         case 2 -> 36;
         case 3 -> 58;
         case 4 -> 17;
         case 5 -> 46;
         case 6 -> 13;
         case 7 -> 6;
         case 8 -> 19;
         case 9 -> 62;
         case 10 -> 7;
         case 11 -> 27;
         case 12 -> 37;
         case 13 -> 43;
         case 14 -> 52;
         case 15 -> 32;
         case 16 -> 10;
         case 17 -> 16;
         case 18 -> 48;
         case 19 -> 14;
         case 20 -> 21;
         case 21 -> 0;
         case 22 -> 25;
         case 23 -> 2;
         case 24 -> 28;
         case 25 -> 1;
         case 26 -> 49;
         case 27 -> 26;
         case 28 -> 61;
         case 29 -> 12;
         case 30 -> 44;
         case 31 -> 18;
         case 32 -> 47;
         case 33 -> 29;
         case 34 -> 45;
         case 35 -> 54;
         case 36 -> 56;
         case 37 -> 41;
         case 38 -> 23;
         case 39 -> 63;
         case 40 -> 5;
         case 41 -> 24;
         case 42 -> 33;
         case 43 -> 30;
         case 44 -> 59;
         case 45 -> 11;
         case 46 -> 40;
         case 47 -> 4;
         case 48 -> 51;
         case 49 -> 50;
         case 50 -> 15;
         case 51 -> 3;
         case 52 -> 22;
         case 53 -> 38;
         case 54 -> 53;
         case 55 -> 57;
         case 56 -> 60;
         case 57 -> 35;
         case 58 -> 34;
         case 59 -> 20;
         case 60 -> 8;
         case 61 -> 42;
         case 62 -> 9;
         default -> 55;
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

      tb[var4] = new String(var13);
      return var4;
   }

   private static void ab() {
      sb[0] = ">k,$";
      sb[1] = "i%(\u001aPk\u001c\u0005#\u0015A$a\u001d0\u0012Hm\t";
      sb[2] = "} \u001cEo\u0017\b\u0000\u0017J~Xu\u0018\u0004Mw\u0011\u001d";
      sb[3] = void.class;
      tb[3] = "java/lang/Void";
      sb[4] = "R2\u0005j";
      sb[5] = "Y(fl>8R'w#_6Y,sy";
      sb[6] = "(h\u000bTP`*;\u00181q\\z7\u0001KP,-0\f\t5";
      sb[7] = "3]:\u007f\u0003i1\u000e)\u001a\u001aUa\u00020`\u0003%6\u0005=\"fo8\\=s_2i\u001d3\u001a";
      sb[8] = "Zs09a`X #\\h\\\nv'547Vu$l\u0004g\t44lo;\n7m\\";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = sb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(tb[var4], false, xr.class.getClassLoader());
            sb[var4] = var5;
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
      Object var5 = sb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = tb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            sb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  sb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(393232745990357L, 0L);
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
      Object var5 = sb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = tb[var4];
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
            sb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(393232745990357L, 0L);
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
                  sb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(393232745990357L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 241 && var8 != 254 && var8 != 'u' && var8 != 235) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)sb[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 255) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'J') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)sb[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 241) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 254) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'u') {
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

   private static CallSite g(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/xr" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
