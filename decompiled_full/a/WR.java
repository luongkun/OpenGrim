package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;
import org.jspecify.annotations.Nullable;

public class WR<K, V> extends Wn<K> {
   private @Nullable Object[] V;
   private static final long a = odd.Kc(MethodHandles.lookup().lookupClass());
   private static final Object[] i = new Object[8];
   private static final String[] j = new String[8];

   public WR() {
      long var1 = a ^ 71906595380476L;
      long var10001 = var1 ^ 105644741105234L;
      int var3 = (int)((var1 ^ 105644741105234L) >>> 56);
      int var4 = (int)((var1 ^ 105644741105234L) << 8 >>> 32);
      int var5 = (int)(var10001 << 40 >>> 40);
      super((byte)var3, var4, var5);
      this.V = new Object[this.c(new Object[0])];
   }

   public @Nullable V C(K var1) {
      long var2 = a ^ 129564522762139L;
      long var4 = var2 ^ 18610856849456L;
      int var6 = this.r(new Object[]{var1, var4});

      try {
         if (var6 < 0) {
            return null;
         }
      } catch (Pl var7) {
         throw c<"A">(var7, -2958433456323629024L, var2);
      }

      return (V)this.V(new Object[]{var6});
   }

   public @Nullable V X(K var1, V var2) {
      long var3 = a ^ 88478172104994L;
      long var5 = var3 ^ 130211925252504L;
      long var7 = var3 ^ 58565450331785L;
      int var10000 = c<"A">(-3438449793970710061L, var3);
      Objects.requireNonNull(var2, (String)null);
      int var9 = var10000;
      int var10 = this.r(new Object[]{var1, var7});

      label27: {
         try {
            if (var9 == 0) {
               return null;
            }

            if (var10 >= 0) {
               break label27;
            }
         } catch (Pl var12) {
            throw c<"A">(var12, -3438307151579384167L, var3);
         }

         var10 = ~var10;
         this.s(new Object[]{var10, var1});
         this.V[var10] = var2;
         this.D(new Object[]{var5});
         return null;
      }

      Object var11 = this.V(new Object[]{var10});
      this.V[var10] = var2;
      return (V)var11;
   }

   public @Nullable V Y(K var1) {
      long var2 = a ^ 60283619346754L;
      long var4 = var2 ^ 92257599338217L;
      long var6 = var2 ^ 54668731882945L;
      int var8 = this.r(new Object[]{var1, var4});

      try {
         if (var8 < 0) {
            return null;
         }
      } catch (Pl var10) {
         throw c<"A">(var10, -8058967819592681735L, var2);
      }

      Object var9 = this.V(new Object[]{var8});
      Object[] var10004 = new Object[]{null, var6};
      var10004[0] = var8;
      this.l(var10004);
      return (V)var9;
   }

   public void y() {
      long var1 = a ^ 84271332959923L;
      long var3 = var1 ^ 21005282889816L;
      Arrays.fill(this.V, null);
      this.m(new Object[]{var3});
   }

   private Object V(Object[] var1) {
      int var2 = (Integer)var1[0];
      return this.V[var2];
   }

   @Override
   void N(Object[] var1) {
      int var3 = (Integer)var1[1];
      int var2 = (Integer)var1[0];
      this.V[var3] = this.V[var2];
   }

   @Override
   void O(Object[] var1) {
      int var2 = (Integer)var1[0];
      this.V[var2] = null;
   }

   @Override
   void i(Object[] param1) {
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
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 4
      // 0c: dup
      // 0d: bipush 1
      // 0e: aaload
      // 0f: checkcast [I
      // 12: astore 5
      // 14: dup
      // 15: bipush 2
      // 16: aaload
      // 17: checkcast java/lang/Long
      // 1a: invokevirtual java/lang/Long.longValue ()J
      // 1d: lstore 2
      // 1e: pop
      // 1f: ldc2_w 4184596705319700298
      // 22: lload 2
      // 23: invokedynamic A (JJ)I bsm=a/WR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: aload 0
      // 29: getfield a/WR.V [Ljava/lang/Object;
      // 2c: astore 7
      // 2e: aload 0
      // 2f: iload 4
      // 31: anewarray 26
      // 34: putfield a/WR.V [Ljava/lang/Object;
      // 37: istore 6
      // 39: bipush 0
      // 3a: istore 8
      // 3c: iload 8
      // 3e: aload 7
      // 40: arraylength
      // 41: if_icmpge 76
      // 44: aload 5
      // 46: iload 8
      // 48: iaload
      // 49: lconst_1
      // 4a: lload 2
      // 4b: lcmp
      // 4c: ifgt 73
      // 4f: iflt 6e
      // 52: aload 0
      // 53: getfield a/WR.V [Ljava/lang/Object;
      // 56: aload 5
      // 58: iload 8
      // 5a: iaload
      // 5b: aload 7
      // 5d: iload 8
      // 5f: aaload
      // 60: aastore
      // 61: goto 6e
      // 64: ldc2_w 4184680365915708611
      // 67: lload 2
      // 68: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/WR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: iinc 8 1
      // 71: iload 6
      // 73: ifeq 3c
      // 76: lload 2
      // 77: lconst_1
      // 78: lcmp
      // 79: iflt 44
      // 7c: return
      // try (36 -> 53): 54 a/Pl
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
      if (j[var4] != null) {
         return var4;
      }

      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 23;
         case 1 -> 5;
         case 2 -> 38;
         case 3 -> 41;
         case 4 -> 15;
         case 5 -> 62;
         case 6 -> 2;
         case 7 -> 49;
         case 8 -> 61;
         case 9 -> 55;
         case 10 -> 22;
         case 11 -> 13;
         case 12 -> 12;
         case 13 -> 39;
         case 14 -> 18;
         case 15 -> 52;
         case 16 -> 16;
         case 17 -> 1;
         case 18 -> 58;
         case 19 -> 40;
         case 20 -> 47;
         case 21 -> 29;
         case 22 -> 44;
         case 23 -> 57;
         case 24 -> 35;
         case 25 -> 11;
         case 26 -> 63;
         case 27 -> 26;
         case 28 -> 59;
         case 29 -> 45;
         case 30 -> 6;
         case 31 -> 54;
         case 32 -> 46;
         case 33 -> 43;
         case 34 -> 20;
         case 35 -> 37;
         case 36 -> 21;
         case 37 -> 19;
         case 38 -> 3;
         case 39 -> 17;
         case 40 -> 53;
         case 41 -> 9;
         case 42 -> 10;
         case 43 -> 31;
         case 44 -> 48;
         case 45 -> 34;
         case 46 -> 28;
         case 47 -> 25;
         case 48 -> 33;
         case 49 -> 60;
         case 50 -> 36;
         case 51 -> 8;
         case 52 -> 14;
         case 53 -> 50;
         case 54 -> 56;
         case 55 -> 27;
         case 56 -> 51;
         case 57 -> 42;
         case 58 -> 0;
         case 59 -> 4;
         case 60 -> 30;
         case 61 -> 7;
         case 62 -> 32;
         default -> 24;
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

      j[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      i[0] = "Uj}\u0017";
      i[1] = int.class;
      j[1] = "java/lang/Integer";
      i[2] = "OiY&";
      i[3] = "\u0017CA$";
      i[4] = "yXU7+\"rWDxJ,y\\@\"";
      i[5] = "s`\u0004nm4;f\u0002\u001f9S{2^y3(3<\u001aq\\";
      i[6] = "\")ZwX/j/\\\u0006\u0014H*{\u0000`\u00063buDhi";
      i[7] = "\u0004~{-};Sz nE1>~(g79At' yX\u0004*=n$'\u000e%z E";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4], false, WR.class.getClassLoader());
            i[var4] = var5;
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            i[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  i[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(319440004899083L, 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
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
            i[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(319440004899083L, 0L);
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
                  i[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(319440004899083L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 201 && var8 != 214 && var8 != 204 && var8 != 231) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 223) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'A') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 201) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 214) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 204) {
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
         throw new RuntimeException("a/WR" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
