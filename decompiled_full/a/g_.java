package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;

class g_ implements CharSequence {
   final f4 this$0;
   private static final long a = odd.OS(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[12];
   private static final String[] c = new String[12];

   private g_(f4 var1) {
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
   }

   @Override
   public int length() {
      long var1 = a ^ 67139171216274L;
      return a<"è">(this.this$0, 6249774476202366461L, var1);
   }

   @Override
   public char charAt(int var1) {
      long var2 = a ^ 57663594907139L;
      return (char)a<"è">(this.this$0, 8874953062740174496L, var2)[Objects.checkIndex(var1, a<"è">(this.this$0, 8875083742108743788L, var2))];
   }

   @Override
   public CharSequence subSequence(int var1, int var2) {
      long var3 = a ^ 33633436520487L;
      Objects.checkFromToIndex(var1, var2, a<"è">(this.this$0, 7858371520075296328L, var3));
      return new String(a<"è">(this.this$0, 7858218600631021700L, var3), var1, var2 - var1);
   }

   @Override
   public String toString() {
      long var1 = a ^ 33300911642503L;
      return new String(a<"è">(this.this$0, 7687082650631255844L, var1), 0, a<"è">(this.this$0, 7687235118433921512L, var1));
   }

   boolean z(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/CharSequence
      // 07: astore 2
      // 08: dup
      // 09: bipush 0
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 3
      // 12: pop
      // 13: getstatic a/g_.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: ldc2_w -6309186453205419002
      // 1c: lload 3
      // 1d: invokedynamic ð (JJ)Ljava/lang/String; bsm=a/g_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: astore 5
      // 24: aload 2
      // 25: invokeinterface java/lang/CharSequence.length ()I 1
      // 2a: aload 5
      // 2c: ifnull 59
      // 2f: aload 0
      // 30: getfield a/g_.this$0 La/f4;
      // 33: ldc2_w -6309093936430798025
      // 36: lload 3
      // 37: invokedynamic è (Ljava/lang/Object;JJ)I bsm=a/g_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: if_icmpeq 58
      // 3f: goto 4c
      // 42: ldc2_w -6309010388075376182
      // 45: lload 3
      // 46: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/g_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: bipush 0
      // 4d: ireturn
      // 4e: ldc2_w -6309010388075376182
      // 51: lload 3
      // 52: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/g_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: bipush 0
      // 59: istore 6
      // 5b: iload 6
      // 5d: aload 0
      // 5e: getfield a/g_.this$0 La/f4;
      // 61: ldc2_w -6309093936430798025
      // 64: lload 3
      // 65: invokedynamic è (Ljava/lang/Object;JJ)I bsm=a/g_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: if_icmpge c9
      // 6d: aload 0
      // 6e: getfield a/g_.this$0 La/f4;
      // 71: ldc2_w -6309240642478246405
      // 74: lload 3
      // 75: invokedynamic è (Ljava/lang/Object;JJ)[I bsm=a/g_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: iload 6
      // 7c: iaload
      // 7d: aload 5
      // 7f: lconst_0
      // 80: lload 3
      // 81: lcmp
      // 82: ifge 8a
      // 85: ifnull d0
      // 88: aload 5
      // 8a: ifnull c0
      // 8d: goto 9a
      // 90: ldc2_w -6309010388075376182
      // 93: lload 3
      // 94: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/g_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: athrow
      // 9a: aload 2
      // 9b: iload 6
      // 9d: invokeinterface java/lang/CharSequence.charAt (I)C 2
      // a2: if_icmpeq c1
      // a5: goto b2
      // a8: ldc2_w -6309010388075376182
      // ab: lload 3
      // ac: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/g_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1: athrow
      // b2: bipush 0
      // b3: goto c0
      // b6: ldc2_w -6309010388075376182
      // b9: lload 3
      // ba: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/g_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf: athrow
      // c0: ireturn
      // c1: iinc 6 1
      // c4: aload 5
      // c6: ifnonnull 5b
      // c9: lload 3
      // ca: lconst_1
      // cb: lcmp
      // cc: ifle 6d
      // cf: bipush 1
      // d0: ireturn
      // try (21 -> 31): 32 a/Pl
      // try (25 -> 38): 38 a/Pl
      // try (51 -> 66): 67 a/Pl
      // try (64 -> 75): 76 a/Pl
      // try (71 -> 81): 82 a/Pl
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
         case 0 -> 18;
         case 1 -> 52;
         case 2 -> 62;
         case 3 -> 46;
         case 4 -> 47;
         case 5 -> 50;
         case 6 -> 9;
         case 7 -> 1;
         case 8 -> 31;
         case 9 -> 17;
         case 10 -> 33;
         case 11 -> 29;
         case 12 -> 55;
         case 13 -> 12;
         case 14 -> 7;
         case 15 -> 5;
         case 16 -> 61;
         case 17 -> 42;
         case 18 -> 2;
         case 19 -> 28;
         case 20 -> 39;
         case 21 -> 23;
         case 22 -> 41;
         case 23 -> 15;
         case 24 -> 27;
         case 25 -> 45;
         case 26 -> 0;
         case 27 -> 30;
         case 28 -> 40;
         case 29 -> 14;
         case 30 -> 51;
         case 31 -> 49;
         case 32 -> 22;
         case 33 -> 8;
         case 34 -> 34;
         case 35 -> 26;
         case 36 -> 56;
         case 37 -> 60;
         case 38 -> 11;
         case 39 -> 43;
         case 40 -> 57;
         case 41 -> 48;
         case 42 -> 25;
         case 43 -> 19;
         case 44 -> 58;
         case 45 -> 16;
         case 46 -> 3;
         case 47 -> 35;
         case 48 -> 63;
         case 49 -> 59;
         case 50 -> 38;
         case 51 -> 13;
         case 52 -> 44;
         case 53 -> 10;
         case 54 -> 24;
         case 55 -> 54;
         case 56 -> 36;
         case 57 -> 37;
         case 58 -> 21;
         case 59 -> 6;
         case 60 -> 20;
         case 61 -> 32;
         case 62 -> 4;
         default -> 53;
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
      b[0] = "720\u0016";
      b[1] = "@v";
      b[2] = int.class;
      c[2] = "java/lang/Integer";
      b[3] = "|{KM";
      b[4] = "q\u0005l$d:z\n}k\u0019\"i\rt\"";
      b[5] = "bbv\u001a";
      b[6] = "\u00174\u0011?";
      b[7] = "lsl\b;Ng|}GZ@lwy\u001d";
      b[8] = "bg|wT?<0lJi\u000fb;yrHo9fds";
      b[9] = "\t~_OI\u001d\u0002}\u0002\\.?3$CH\u0016\u0002\u000bf_\u001fI{";
      b[10] = "Lw\u0019Q$0\u0012 \tl\u001b\u0000Ls\u0012\u001e=zJ,\u0018\u0017";
      b[11] = "\u0017|QZ;\u0017\u0011;\u0005TVE,9P]*\u0013^`TUn,\u0010aZOi^IeR\u000bV";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, g_.class.getClassLoader());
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
            var12 = b(502904297610696L, 0L);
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
            var23 = b(502904297610696L, 0L);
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
            var23 = b(502904297610696L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 232 && var8 != 'k' && var8 != 192 && var8 != 219) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 238) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 240) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 232) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'k') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 192) {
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
         throw new RuntimeException("a/g_" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
