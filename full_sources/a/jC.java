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
import java.util.function.IntPredicate;

public class jC extends jb {
   private final long c;
   private long[] O;
   private static final long a = odd.Ac(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] e = new String[7];

   public jC(long var1) {
      long var3 = a ^ 129305999122732L;
      long var5 = var3 ^ 121070081038728L;
      super(var5);
      this.c = var1;
      this.O = new long[this.J(new Object[0]) + 1];
   }

   public long o(long var1) {
      long var3 = a ^ 38927347131296L;
      long var5 = var3 ^ 119557713240748L;
      Object[] var10004 = new Object[]{null, var5};
      var10004[0] = var1;
      int var7 = this.W(var10004);

      try {
         if (var7 < 0) {
            return this.c;
         }
      } catch (Pl var8) {
         throw b<"N">(var8, 9026087334718973197L, var3);
      }

      return this.O[var7];
   }

   public long l(long var1, long var3) {
      long var5 = a ^ 3557654319901L;
      long var7 = var5 ^ 43575375065066L;
      long var9 = var5 ^ 84557656052241L;
      long var11 = var5 ^ 89105093400344L;
      int var13 = b<"N">(1008502584437936143L, var5);
      int var10000 = var13;
      Object[] var10005 = new Object[]{null, var9};
      var10005[0] = var1;
      int var14 = this.W(var10005);

      label27: {
         try {
            if (var10000 != 0) {
               return this.c;
            }

            if (var14 >= 0) {
               break label27;
            }
         } catch (Pl var17) {
            throw b<"N">(var17, 1008307967173973424L, var5);
         }

         var14 = ~var14;
         var10005 = new Object[]{null, null, var1};
         var10005[1] = var14;
         var10005[0] = var7;
         this.P(var10005);
         this.O[var14] = var3;
         this.S(new Object[]{var11});
         return this.c;
      }

      long var15 = this.O[var14];
      this.O[var14] = var3;
      return var15;
   }

   public void E(to var1) {
      long var2 = a ^ 28767504682986L;
      long var4 = var2 ^ 87632643701771L;
      long var10001 = var2 ^ 104563142048602L;
      int var6 = (int)((var2 ^ 104563142048602L) >>> 48);
      int var7 = (int)((var2 ^ 104563142048602L) << 16 >>> 32);
      int var8 = (int)(var10001 << 48 >>> 48);
      this.c(new Object[]{(IntPredicate)var5 -> {
         long var6x = ((long)var1x << 48 | (long)var7 << 32 >>> 16 | (long)var4x << 48 >>> 48) ^ a;
         long var8x = var6x ^ 104063410919041L;
         Object[] var10005 = new Object[]{null, var5};
         var10005[0] = var8x;
         return var1.E(this.b(var10005), this.O[var5]);
      }, var4});
   }

   public void G() {
      long var1 = a ^ 61332843348649L;
      long var3 = var1 ^ 35725776821064L;
      this.a(new Object[]{var3});
   }

   @Override
   void x(Object[] var1) {
      int var3 = (Integer)var1[0];
      int var2 = (Integer)var1[1];
      this.O[var2] = this.O[var3];
   }

   @Override
   void s(Object[] var1) {
   }

   @Override
   void C(Object[] param1) {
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
      // 0c: bipush 2
      // 0d: aaload
      // 0e: checkcast [I
      // 11: astore 2
      // 12: dup
      // 13: bipush 1
      // 14: aaload
      // 15: checkcast java/lang/Integer
      // 18: invokevirtual java/lang/Integer.intValue ()I
      // 1b: istore 5
      // 1d: pop
      // 1e: ldc2_w -8931211277626172932
      // 21: lload 3
      // 22: invokedynamic N (JJ)I bsm=a/jC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: aload 0
      // 28: getfield a/jC.O [J
      // 2b: astore 7
      // 2d: istore 6
      // 2f: aload 0
      // 30: iload 5
      // 32: bipush 1
      // 33: iadd
      // 34: newarray 11
      // 36: putfield a/jC.O [J
      // 39: bipush 0
      // 3a: istore 8
      // 3c: iload 8
      // 3e: aload 7
      // 40: arraylength
      // 41: if_icmpge 74
      // 44: aload 2
      // 45: iload 8
      // 47: iaload
      // 48: lload 3
      // 49: lconst_1
      // 4a: lcmp
      // 4b: ifle 71
      // 4e: iflt 6c
      // 51: aload 0
      // 52: getfield a/jC.O [J
      // 55: aload 2
      // 56: iload 8
      // 58: iaload
      // 59: aload 7
      // 5b: iload 8
      // 5d: laload
      // 5e: lastore
      // 5f: goto 6c
      // 62: ldc2_w -8931438880330851261
      // 65: lload 3
      // 66: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/jC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: iinc 8 1
      // 6f: iload 6
      // 71: ifeq 3c
      // 74: lload 3
      // 75: lconst_0
      // 76: lcmp
      // 77: ifle 44
      // 7a: return
      // try (38 -> 55): 56 a/Pl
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

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 19;
         case 1 -> 58;
         case 2 -> 15;
         case 3 -> 22;
         case 4 -> 35;
         case 5 -> 30;
         case 6 -> 41;
         case 7 -> 53;
         case 8 -> 48;
         case 9 -> 34;
         case 10 -> 42;
         case 11 -> 62;
         case 12 -> 24;
         case 13 -> 11;
         case 14 -> 14;
         case 15 -> 5;
         case 16 -> 21;
         case 17 -> 63;
         case 18 -> 47;
         case 19 -> 51;
         case 20 -> 27;
         case 21 -> 59;
         case 22 -> 20;
         case 23 -> 54;
         case 24 -> 33;
         case 25 -> 50;
         case 26 -> 61;
         case 27 -> 45;
         case 28 -> 13;
         case 29 -> 23;
         case 30 -> 7;
         case 31 -> 25;
         case 32 -> 29;
         case 33 -> 32;
         case 34 -> 56;
         case 35 -> 6;
         case 36 -> 16;
         case 37 -> 28;
         case 38 -> 3;
         case 39 -> 10;
         case 40 -> 55;
         case 41 -> 36;
         case 42 -> 52;
         case 43 -> 39;
         case 44 -> 0;
         case 45 -> 43;
         case 46 -> 18;
         case 47 -> 17;
         case 48 -> 60;
         case 49 -> 57;
         case 50 -> 26;
         case 51 -> 49;
         case 52 -> 44;
         case 53 -> 1;
         case 54 -> 37;
         case 55 -> 2;
         case 56 -> 12;
         case 57 -> 8;
         case 58 -> 9;
         case 59 -> 46;
         case 60 -> 4;
         case 61 -> 40;
         case 62 -> 31;
         default -> 38;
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
      b[0] = "K\u0010!\u0014";
      b[1] = ">EVS";
      b[2] = "WL\u0019\u001e";
      b[3] = int.class;
      e[3] = "java/lang/Integer";
      b[4] = "7s+\u000e\u001e\u001c<|:A\u007f\u00127w>\u001b";
      b[5] = "@!Y#o\u0016^jQZb*\u001f`Ler\u001bCk\u0000f\u000b\u0013\u0016\"\u0001#:O\u001dn\u0002Z";
      b[6] = "[|\bmK'_6\u0013`\"*b4\u001a#P:\u0012r\f)\u001cW";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4], false, jC.class.getClassLoader());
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
            var12 = f(325712081218842L, 0L);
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
            b[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(325712081218842L, 0L);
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
            var23 = f(325712081218842L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 165 && var8 != 'v' && var8 != 164 && var8 != 249) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'E') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'N') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 165) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'v') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 164) {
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
         throw new RuntimeException("a/jC" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
