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

class SB {
   private final int z;
   private final int a;
   private final int Y;
   private final int[] f;
   private long V;
   private long m;
   private long X;
   private int A;
   private static final long b = odd.hm(MethodHandles.lookup().lookupClass());
   private static final Object[] c = new Object[7];
   private static final String[] d = new String[7];

   private SB(int var1, int var2, int var3, int var4) {
      this.f = new int[var1];
      this.z = var2;
      this.a = var3;
      this.Y = var4;
   }

   private void k(Object[] var1) {
      wX var3 = (wX)var1[1];
      int var2 = (Integer)var1[0];
      this.f[var2]++;
      this.V = this.V + var3.W();
      this.m = this.m + var3.O();
      this.X = this.X + var3.S();
      this.A++;
   }

   private void A(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast a/SB
      // 11: astore 2
      // 12: pop
      // 13: getstatic a/SB.b J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: ldc2_w 5527508604608540965
      // 1c: lload 3
      // 1d: invokedynamic u (JJ)[I bsm=a/SB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: bipush 0
      // 23: istore 6
      // 25: astore 5
      // 27: iload 6
      // 29: aload 0
      // 2a: getfield a/SB.f [I
      // 2d: arraylength
      // 2e: if_icmpge 68
      // 31: aload 0
      // 32: getfield a/SB.f [I
      // 35: lconst_0
      // 36: lload 3
      // 37: lcmp
      // 38: ifge 52
      // 3b: iload 6
      // 3d: dup2
      // 3e: iaload
      // 3f: aload 2
      // 40: getfield a/SB.f [I
      // 43: iload 6
      // 45: iaload
      // 46: iadd
      // 47: iastore
      // 48: aload 5
      // 4a: ifnonnull 9c
      // 4d: iinc 6 1
      // 50: aload 5
      // 52: ifnull 27
      // 55: lconst_1
      // 56: lload 3
      // 57: lcmp
      // 58: ifgt 48
      // 5b: goto 68
      // 5e: ldc2_w 5527410159411944066
      // 61: lload 3
      // 62: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/SB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: aload 0
      // 69: dup
      // 6a: getfield a/SB.V J
      // 6d: aload 2
      // 6e: getfield a/SB.V J
      // 71: ladd
      // 72: putfield a/SB.V J
      // 75: aload 0
      // 76: dup
      // 77: getfield a/SB.m J
      // 7a: aload 2
      // 7b: getfield a/SB.m J
      // 7e: ladd
      // 7f: putfield a/SB.m J
      // 82: aload 0
      // 83: dup
      // 84: getfield a/SB.X J
      // 87: aload 2
      // 88: getfield a/SB.X J
      // 8b: ladd
      // 8c: putfield a/SB.X J
      // 8f: aload 0
      // 90: dup
      // 91: getfield a/SB.A I
      // 94: aload 2
      // 95: getfield a/SB.A I
      // 98: iadd
      // 99: putfield a/SB.A I
      // 9c: return
      // try (28 -> 48): 53 a/Pl
   }

   private wX Z(Object[] var1) {
      return new wX((int)Math.round((double)this.V / this.A), (int)Math.round((double)this.m / this.A), (int)Math.round((double)this.X / this.A));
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
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 33;
         case 1 -> 44;
         case 2 -> 34;
         case 3 -> 60;
         case 4 -> 10;
         case 5 -> 11;
         case 6 -> 45;
         case 7 -> 49;
         case 8 -> 18;
         case 9 -> 21;
         case 10 -> 41;
         case 11 -> 32;
         case 12 -> 54;
         case 13 -> 51;
         case 14 -> 55;
         case 15 -> 47;
         case 16 -> 56;
         case 17 -> 9;
         case 18 -> 4;
         case 19 -> 43;
         case 20 -> 13;
         case 21 -> 12;
         case 22 -> 2;
         case 23 -> 16;
         case 24 -> 57;
         case 25 -> 19;
         case 26 -> 26;
         case 27 -> 53;
         case 28 -> 28;
         case 29 -> 61;
         case 30 -> 31;
         case 31 -> 38;
         case 32 -> 59;
         case 33 -> 58;
         case 34 -> 40;
         case 35 -> 27;
         case 36 -> 20;
         case 37 -> 0;
         case 38 -> 3;
         case 39 -> 5;
         case 40 -> 15;
         case 41 -> 29;
         case 42 -> 42;
         case 43 -> 36;
         case 44 -> 39;
         case 45 -> 23;
         case 46 -> 1;
         case 47 -> 52;
         case 48 -> 14;
         case 49 -> 62;
         case 50 -> 24;
         case 51 -> 35;
         case 52 -> 6;
         case 53 -> 17;
         case 54 -> 50;
         case 55 -> 7;
         case 56 -> 48;
         case 57 -> 30;
         case 58 -> 37;
         case 59 -> 63;
         case 60 -> 25;
         case 61 -> 46;
         case 62 -> 8;
         default -> 22;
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
      c[0] = "gr$\u0005";
      c[1] = "zxzb";
      c[2] = "5B1\u0017";
      c[3] = "Uv";
      c[4] = ";w^\u001a1\u00070xOUP\t;sK\u000f";
      c[5] = ".\u0019\u0000\u0002Gf%_Wc\u0016\t1QQ\u001c\u0010pt[@c\u0007x$_S\u001aBr5 ";
      c[6] = "?\u0002Thvn5\u0001\u0012?I:\u0005\u0000Ir(-{]\u0014l;_";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, SB.class.getClassLoader());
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
            var12 = b(333750785728395L, 0L);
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
            var23 = b(333750785728395L, 0L);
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
            var23 = b(333750785728395L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 203 && var8 != 195 && var8 != 249 && var8 != 212) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 194) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'u') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 203) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 195) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 249) {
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
         throw new RuntimeException("a/SB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
