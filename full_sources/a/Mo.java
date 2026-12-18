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

public non-sealed class Mo extends My {
   private final int B;
   private int W;
   private static boolean q;
   private static final long a = odd.jU(MethodHandles.lookup().lookupClass());
   private static final Object[] d = new Object[17];
   private static final String[] g = new String[17];

   public Mo(OB var1, int var2, Kw var3) {
      super(var1, var3);
      this.B = var2;
      this.W = var2;
   }

   @Override
   public void Z() {
      long var1 = a ^ 79244117302137L;
      b<"h">(this, this.B, 4204052849353142761L, var1);
   }

   public int G() {
      return this.W;
   }

   public void S(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Mo.a J
      // 03: ldc2_w 100086278112780
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 47312140625586
      // 0d: lxor
      // 0e: dup2
      // 0f: bipush 32
      // 11: lushr
      // 12: l2i
      // 13: istore 4
      // 15: dup2
      // 16: bipush 32
      // 18: lshl
      // 19: bipush 40
      // 1b: lushr
      // 1c: l2i
      // 1d: istore 5
      // 1f: dup2
      // 20: bipush 56
      // 22: lshl
      // 23: bipush 56
      // 25: lushr
      // 26: l2i
      // 27: istore 6
      // 29: pop2
      // 2a: pop2
      // 2b: ldc2_w -6403240718929425577
      // 2e: lload 2
      // 2f: invokedynamic S (JJ)Ljava/lang/String; bsm=a/Mo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: astore 7
      // 36: aload 0
      // 37: aload 7
      // 39: ifnonnull 63
      // 3c: getfield a/Mo.W I
      // 3f: iload 1
      // 40: if_icmpeq 8f
      // 43: goto 50
      // 46: ldc2_w -6402954579573785618
      // 49: lload 2
      // 4a: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/Mo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: aload 0
      // 51: iload 1
      // 52: putfield a/Mo.W I
      // 55: aload 0
      // 56: goto 63
      // 59: ldc2_w -6402954579573785618
      // 5c: lload 2
      // 5d: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/Mo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: iload 4
      // 65: iload 5
      // 67: iload 6
      // 69: i2b
      // 6a: bipush 3
      // 6b: anewarray 62
      // 6e: dup_x1
      // 6f: swap
      // 70: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 73: bipush 2
      // 74: swap
      // 75: aastore
      // 76: dup_x1
      // 77: swap
      // 78: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 7b: bipush 1
      // 7c: swap
      // 7d: aastore
      // 7e: dup_x1
      // 7f: swap
      // 80: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 83: bipush 0
      // 84: swap
      // 85: aastore
      // 86: ldc2_w -6403068842169539755
      // 89: lload 2
      // 8a: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Mo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: return
      // try (33 -> 39): 40 a/Pl
      // try (36 -> 48): 49 a/Pl
   }

   public void M(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Mo.a J
      // 03: ldc2_w 129224443432023
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 112758225935429
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w 7888108613726945548
      // 14: lload 2
      // 15: invokedynamic S (JJ)Ljava/lang/String; bsm=a/Mo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: astore 6
      // 1c: aload 0
      // 1d: aload 6
      // 1f: ifnonnull 49
      // 22: getfield a/Mo.W I
      // 25: iload 1
      // 26: if_icmpeq 61
      // 29: goto 36
      // 2c: ldc2_w 7890038522899001781
      // 2f: lload 2
      // 30: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/Mo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: iload 1
      // 38: putfield a/Mo.W I
      // 3b: aload 0
      // 3c: goto 49
      // 3f: ldc2_w 7890038522899001781
      // 42: lload 2
      // 43: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/Mo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: lload 4
      // 4b: bipush 1
      // 4c: anewarray 62
      // 4f: dup_x2
      // 50: dup_x2
      // 51: pop
      // 52: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 55: bipush 0
      // 56: swap
      // 57: aastore
      // 58: ldc2_w 7888168819335858412
      // 5b: lload 2
      // 5c: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Mo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: return
      // try (14 -> 20): 21 a/Pl
      // try (17 -> 29): 30 a/Pl
   }

   public static void u(boolean var0) {
      q = var0;
   }

   public static boolean V() {
      return q;
   }

   public static boolean e() {
      boolean var0 = V();
      return !var0;
   }

   static {
      long var0 = a ^ 71838033764517L;
      a();
      if (b<"S">(-9111999694247850136L, var0)) {
         b<"S">(true, -9112244334925678931L, var0);
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 33;
         case 1 -> 62;
         case 2 -> 20;
         case 3 -> 6;
         case 4 -> 35;
         case 5 -> 18;
         case 6 -> 43;
         case 7 -> 16;
         case 8 -> 34;
         case 9 -> 56;
         case 10 -> 39;
         case 11 -> 44;
         case 12 -> 41;
         case 13 -> 28;
         case 14 -> 24;
         case 15 -> 19;
         case 16 -> 8;
         case 17 -> 42;
         case 18 -> 22;
         case 19 -> 5;
         case 20 -> 55;
         case 21 -> 37;
         case 22 -> 46;
         case 23 -> 23;
         case 24 -> 12;
         case 25 -> 11;
         case 26 -> 63;
         case 27 -> 53;
         case 28 -> 29;
         case 29 -> 17;
         case 30 -> 32;
         case 31 -> 9;
         case 32 -> 52;
         case 33 -> 38;
         case 34 -> 4;
         case 35 -> 48;
         case 36 -> 27;
         case 37 -> 3;
         case 38 -> 47;
         case 39 -> 1;
         case 40 -> 50;
         case 41 -> 15;
         case 42 -> 2;
         case 43 -> 0;
         case 44 -> 26;
         case 45 -> 60;
         case 46 -> 13;
         case 47 -> 51;
         case 48 -> 21;
         case 49 -> 14;
         case 50 -> 54;
         case 51 -> 61;
         case 52 -> 58;
         case 53 -> 31;
         case 54 -> 45;
         case 55 -> 7;
         case 56 -> 36;
         case 57 -> 25;
         case 58 -> 49;
         case 59 -> 40;
         case 60 -> 10;
         case 61 -> 30;
         case 62 -> 57;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      d[0] = "hK>0";
      d[1] = int.class;
      g[1] = "java/lang/Integer";
      d[2] = void.class;
      g[2] = "java/lang/Void";
      d[3] = boolean.class;
      g[3] = "java/lang/Boolean";
      d[4] = "\u0014\u001b9(Era;2'T=\u000059,Pgt";
      d[5] = "\u001apZ\u0010";
      d[6] = "\u000b8\"A";
      d[7] = "Ftgk \u0017M{v$]\u000f^|\u007fm";
      d[8] = "p\u001fe\u0013a\t\u0005?n\u001cpFd1e\u0017t\u001c\u0010";
      d[9] = "z\u0019)m9uq\u00168\"X{z\u001d<x";
      d[10] = ")6YO\u0000W+uEt;9x!\u0019\u000eUR<9_\te";
      d[11] = "u*'=\u001e~wi;\u0006 \u0010a>!?\u001fk$2 \u0006Bh# 4?Gnc\"Y";
      d[12] = "\u0002y%YFFBy/X(P>.oTH\nN.lQQ7";
      d[13] = "\n\u0018^%C\u001c\b[B\u001eIr\\\r\\nJ\r\u001d\u0015Y &K\u0019WXs\u001fN\u001f\u0017Z\u001e";
      d[14] = "$#Yf9'&`E]2Ir6[-063.^c\\p7l_0eu1,]]";
      d[15] = "a(\u0007\b+\u001ack\u001b33t0?GI~\u001ft'\u0001NNMrg\u0001^wHt'\u00033";
      d[16] = "(r\u0012\u0018cE*1\u000e#o+xq\u0003IcF9\u007f\u000eQ\u0006\u00102o\u0006FkQ<b\u001e#";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, Mo.class.getClassLoader());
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

      String var6 = g[var4];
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
            var12 = f(680028410145624L, 0L);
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

      String var6 = g[var4];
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
            var23 = f(680028410145624L, 0L);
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
            var23 = f(680028410145624L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 252 && var8 != 229 && var8 != 228 && var8 != 233) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)d[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'h') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'S') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)d[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 252) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 229) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 228) {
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
         throw new RuntimeException("a/Mo" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
