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

public non-sealed class Lu extends LF {
   private int s;
   private static final long a = odd.LY(MethodHandles.lookup().lookupClass());
   private static final Object[] c = new Object[16];
   private static final String[] d = new String[16];

   Lu(yT var1, int var2) {
      super(var1);
      this.s = var2;
   }

   @Override
   public int w() {
      long var1 = a ^ 25628623021525L;
      long var3 = var1 ^ 49205697230718L;
      a<"Ö">(this, new Object[]{var3}, -7780484085248398179L, var1);
      return this.s;
   }

   public void r(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Lu.a J
      // 03: ldc2_w 633206152851
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 79702456127711
      // 0d: lxor
      // 0e: lstore 4
      // 10: dup2
      // 11: ldc2_w 53196471500408
      // 14: lxor
      // 15: lstore 6
      // 17: pop2
      // 18: ldc2_w 3405235648002304557
      // 1b: lload 2
      // 1c: invokedynamic r (JJ)Z bsm=a/Lu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: istore 8
      // 23: aload 0
      // 24: iload 8
      // 26: ifne 70
      // 29: ldc2_w 3404825720173656196
      // 2c: lload 2
      // 2d: invokedynamic i (Ljava/lang/Object;JJ)La/yT; bsm=a/Lu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: lload 4
      // 34: bipush 1
      // 35: anewarray 29
      // 38: dup_x2
      // 39: dup_x2
      // 3a: pop
      // 3b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3e: bipush 0
      // 3f: swap
      // 40: aastore
      // 41: ldc2_w 3404892543796950213
      // 44: lload 2
      // 45: invokedynamic Ö (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Lu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: iload 1
      // 4b: aload 0
      // 4c: getfield a/Lu.s I
      // 4f: if_icmpne 6a
      // 52: goto 5f
      // 55: ldc2_w 3405145831195247796
      // 58: lload 2
      // 59: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/Lu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: return
      // 60: ldc2_w 3405145831195247796
      // 63: lload 2
      // 64: invokedynamic r (Ljava/lang/Object;JJ)La/Pl; bsm=a/Lu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: athrow
      // 6a: aload 0
      // 6b: iload 1
      // 6c: putfield a/Lu.s I
      // 6f: aload 0
      // 70: lload 6
      // 72: bipush 1
      // 73: anewarray 29
      // 76: dup_x2
      // 77: dup_x2
      // 78: pop
      // 79: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7c: bipush 0
      // 7d: swap
      // 7e: aastore
      // 7f: ldc2_w 3404965695959939140
      // 82: lload 2
      // 83: invokedynamic Ö (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Lu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: return
      // try (18 -> 41): 42 a/Pl
      // try (21 -> 47): 47 a/Pl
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
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 31;
         case 1 -> 52;
         case 2 -> 47;
         case 3 -> 57;
         case 4 -> 54;
         case 5 -> 9;
         case 6 -> 32;
         case 7 -> 45;
         case 8 -> 2;
         case 9 -> 34;
         case 10 -> 26;
         case 11 -> 36;
         case 12 -> 49;
         case 13 -> 63;
         case 14 -> 1;
         case 15 -> 62;
         case 16 -> 38;
         case 17 -> 28;
         case 18 -> 37;
         case 19 -> 0;
         case 20 -> 56;
         case 21 -> 7;
         case 22 -> 35;
         case 23 -> 61;
         case 24 -> 10;
         case 25 -> 24;
         case 26 -> 6;
         case 27 -> 33;
         case 28 -> 20;
         case 29 -> 48;
         case 30 -> 19;
         case 31 -> 25;
         case 32 -> 50;
         case 33 -> 53;
         case 34 -> 11;
         case 35 -> 27;
         case 36 -> 40;
         case 37 -> 59;
         case 38 -> 42;
         case 39 -> 23;
         case 40 -> 18;
         case 41 -> 16;
         case 42 -> 13;
         case 43 -> 3;
         case 44 -> 30;
         case 45 -> 43;
         case 46 -> 15;
         case 47 -> 44;
         case 48 -> 4;
         case 49 -> 29;
         case 50 -> 58;
         case 51 -> 21;
         case 52 -> 46;
         case 53 -> 17;
         case 54 -> 12;
         case 55 -> 60;
         case 56 -> 5;
         case 57 -> 55;
         case 58 -> 41;
         case 59 -> 39;
         case 60 -> 8;
         case 61 -> 51;
         case 62 -> 22;
         default -> 14;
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

   private static void b() {
      c[0] = "\u0011\u0014\u001c\r";
      c[1] = "@JMluk5jFcd$TdMh`~ ";
      c[2] = void.class;
      d[2] = "java/lang/Void";
      c[3] = "\\\u0017F)";
      c[4] = boolean.class;
      d[4] = "java/lang/Boolean";
      c[5] = " \"D\u007f";
      c[6] = ")\u0006-q";
      c[7] = "H\u000f)'2\u0002=/\"(#M\\!)#'\u0017(";
      c[8] = "{\b\u0001)I\u0014\u000e(\n&X[o&\u0001-\\\u0001\u001b";
      c[9] = "0c8q86;l)>Y80g-d";
      c[10] = "n0\u000f!\u000f#k`\u001f~h*Tk\u0014`\fr:5X-WL";
      c[11] = "1.>\u001dtPc4c,|51??E/Mu41E\u0015\u000ezqh\u0016mJq\u007fh,";
      c[12] = "$W3\u0011OSvMn n6#Zm\u001bN\u0007g\u000f7\u001f";
      c[13] = "\u0018\u0002D&(\u0005J\u0018\u0019\u0017\u0003`\u001d^\u0000(y\tSZ\u001ezIYX]\u0005';\u0000[\b\u0007\u0017";
      c[14] = "H\u007f=P\u001a!\u001ae`a0DM#y^K-\u0003'g\f{}\b |Q\t$\u000bu~a";
      c[15] = "oF9\u0007aa+\u0013c\u0003\u00017S\u0014eG>`:ZaYlPjQfB1\"3R3@\u0001";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, Lu.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(680600021601888L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(680600021601888L, 0L);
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
            var23 = f(680600021601888L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'i' && var8 != 233 && var8 != 'q' && var8 != 238) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 214) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'r') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'i') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 233) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'q') {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Lu" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
