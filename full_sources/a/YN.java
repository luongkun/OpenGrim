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

public class YN extends Jn {
   private mz L;
   private float o;
   private float h;
   private mz b;
   private boolean c;
   private static final long a = odd.Fx(MethodHandles.lookup().lookupClass());
   private static final Object[] d = new Object[12];
   private static final String[] e = new String[12];

   @Generated
   public mz f() {
      return this.L;
   }

   @Generated
   public float W() {
      return this.o;
   }

   @Generated
   public float l() {
      return this.h;
   }

   @Generated
   public mz v() {
      return this.b;
   }

   @Generated
   public boolean L() {
      return this.c;
   }

   @Generated
   public YN(mz param1, float param2, float param3, mz param4, boolean param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/YN.a J
      // 03: ldc2_w 71696230262437
      // 06: lxor
      // 07: lstore 6
      // 09: aload 0
      // 0a: invokespecial a/Jn.<init> ()V
      // 0d: aload 0
      // 0e: aload 1
      // 0f: putfield a/YN.L La/mz;
      // 12: aload 0
      // 13: fload 2
      // 14: putfield a/YN.o F
      // 17: ldc2_w -7356523368278091785
      // 1a: lload 6
      // 1c: invokedynamic ø (JJ)[La/AY; bsm=a/YN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: aload 0
      // 22: fload 3
      // 23: putfield a/YN.h F
      // 26: aload 0
      // 27: aload 4
      // 29: putfield a/YN.b La/mz;
      // 2c: astore 8
      // 2e: aload 0
      // 2f: iload 5
      // 31: putfield a/YN.c Z
      // 34: aload 8
      // 36: ifnull 6e
      // 39: ldc2_w -7356372867597513397
      // 3c: lload 6
      // 3e: invokedynamic ø (JJ)Z bsm=a/YN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: ifeq 63
      // 46: goto 54
      // 49: ldc2_w -7356455175199701340
      // 4c: lload 6
      // 4e: invokedynamic ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/YN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: bipush 0
      // 55: goto 64
      // 58: ldc2_w -7356455175199701340
      // 5b: lload 6
      // 5d: invokedynamic ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/YN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: bipush 1
      // 64: ldc2_w -7356593815441216094
      // 67: lload 6
      // 69: invokedynamic ø (ZJJ)V bsm=a/YN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: return
      // try (22 -> 31): 32 a/Pl
      // try (27 -> 38): 38 a/Pl
   }

   @Generated
   public void G(mz var1) {
      this.b = var1;
   }

   @Generated
   public void x(boolean var1) {
      this.c = var1;
   }

   static {
      a();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (e[var4] != null) {
         return var4;
      }

      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 24;
         case 1 -> 18;
         case 2 -> 32;
         case 3 -> 60;
         case 4 -> 0;
         case 5 -> 51;
         case 6 -> 46;
         case 7 -> 43;
         case 8 -> 12;
         case 9 -> 29;
         case 10 -> 28;
         case 11 -> 16;
         case 12 -> 39;
         case 13 -> 30;
         case 14 -> 22;
         case 15 -> 52;
         case 16 -> 5;
         case 17 -> 47;
         case 18 -> 31;
         case 19 -> 23;
         case 20 -> 7;
         case 21 -> 49;
         case 22 -> 17;
         case 23 -> 56;
         case 24 -> 63;
         case 25 -> 53;
         case 26 -> 41;
         case 27 -> 9;
         case 28 -> 11;
         case 29 -> 8;
         case 30 -> 10;
         case 31 -> 13;
         case 32 -> 26;
         case 33 -> 27;
         case 34 -> 19;
         case 35 -> 38;
         case 36 -> 54;
         case 37 -> 2;
         case 38 -> 58;
         case 39 -> 40;
         case 40 -> 37;
         case 41 -> 45;
         case 42 -> 20;
         case 43 -> 44;
         case 44 -> 50;
         case 45 -> 25;
         case 46 -> 59;
         case 47 -> 42;
         case 48 -> 36;
         case 49 -> 57;
         case 50 -> 14;
         case 51 -> 62;
         case 52 -> 55;
         case 53 -> 33;
         case 54 -> 35;
         case 55 -> 21;
         case 56 -> 4;
         case 57 -> 6;
         case 58 -> 34;
         case 59 -> 15;
         case 60 -> 3;
         case 61 -> 48;
         case 62 -> 61;
         default -> 1;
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

      e[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      d[0] = "qDU\"";
      d[1] = boolean.class;
      e[1] = "java/lang/Boolean";
      d[2] = void.class;
      e[2] = "java/lang/Void";
      d[3] = "4\u000f]\u0003";
      d[4] = "qu^0";
      d[5] = "e\u0004\r\t";
      d[6] = "\u0000c),gt`";
      d[7] = "\u0000\u0011S\u001a@Q\u000b\u001eBU!_\u0000\u0015F\u000f";
      d[8] = ":?mfh@p#'\u000b(03eg00[u4$fP\tdjk5<Ju?(\u000b";
      d[9] = ";d\u0015O$mla\u001cN\u001bN\u0000!\u0013\u0013wncyE\u001cu\u001c";
      d[10] = ")Yq0rap\u0002ho\u0000y\u0013\u0002=e<nkY31j\u0010(\u0007o5~hs\t;c\u0000";
      d[11] = "\u0017H%D\u0013c]To)K\u0013\u001e\u0012/\u0012KxXClD+";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4], false, YN.class.getClassLoader());
            d[var4] = var5;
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = e[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            d[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  d[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(531576379144513L, 0L);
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = e[var4];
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
            d[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(531576379144513L, 0L);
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
                  d[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(531576379144513L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 162 && var8 != 200 && var8 != 250 && var8 != 220) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)d[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'o') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 248) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)d[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 162) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 200) {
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
         throw new RuntimeException("a/YN" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
