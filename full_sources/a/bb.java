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
import org.jspecify.annotations.Nullable;

class bb {
   private final W9<String> D = new W9<>();
   private final List<String> m = new ArrayList<>();
   private final List<@Nullable ls> J = new ArrayList<>();
   private static final long a = odd.jq(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   private bb() {
   }

   void k(Object[] param1) {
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
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 2
      // 0d: aaload
      // 0e: checkcast a/ls
      // 11: astore 5
      // 13: dup
      // 14: bipush 1
      // 15: aaload
      // 16: checkcast java/lang/String
      // 19: astore 4
      // 1b: pop
      // 1c: getstatic a/bb.a J
      // 1f: lload 2
      // 20: lxor
      // 21: lstore 2
      // 22: ldc2_w -4806825376587114552
      // 25: lload 2
      // 26: invokedynamic Q (JJ)[I bsm=a/bb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: astore 6
      // 2d: aload 6
      // 2f: aload 0
      // 30: getfield a/bb.D La/W9;
      // 33: aload 4
      // 35: invokevirtual a/W9.S (Ljava/lang/Object;)I
      // 38: bipush 1
      // 39: isub
      // 3a: istore 7
      // 3c: ifnonnull 8b
      // 3f: iload 7
      // 41: ifge 90
      // 44: goto 51
      // 47: ldc2_w -4806903304605755088
      // 4a: lload 2
      // 4b: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/bb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: aload 0
      // 52: getfield a/bb.D La/W9;
      // 55: aload 4
      // 57: aload 0
      // 58: getfield a/bb.m Ljava/util/List;
      // 5b: invokeinterface java/util/List.size ()I 1
      // 60: bipush 1
      // 61: iadd
      // 62: invokevirtual a/W9.S (Ljava/lang/Object;I)I
      // 65: pop
      // 66: aload 0
      // 67: getfield a/bb.m Ljava/util/List;
      // 6a: aload 4
      // 6c: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 71: pop
      // 72: aload 0
      // 73: getfield a/bb.J Ljava/util/List;
      // 76: aload 5
      // 78: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 7d: pop
      // 7e: goto 8b
      // 81: ldc2_w -4806903304605755088
      // 84: lload 2
      // 85: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/bb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: athrow
      // 8b: aload 6
      // 8d: ifnull d8
      // 90: aload 0
      // 91: aload 6
      // 93: ifnonnull d7
      // 96: goto a3
      // 99: ldc2_w -4806903304605755088
      // 9c: lload 2
      // 9d: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/bb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: athrow
      // a3: getfield a/bb.J Ljava/util/List;
      // a6: iload 7
      // a8: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // ad: ifnonnull d8
      // b0: goto bd
      // b3: ldc2_w -4806903304605755088
      // b6: lload 2
      // b7: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/bb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc: athrow
      // bd: aload 0
      // be: getfield a/bb.J Ljava/util/List;
      // c1: iload 7
      // c3: aload 5
      // c5: invokeinterface java/util/List.set (ILjava/lang/Object;)Ljava/lang/Object; 3
      // ca: goto d7
      // cd: ldc2_w -4806903304605755088
      // d0: lload 2
      // d1: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/bb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d6: athrow
      // d7: pop
      // d8: return
      // try (34 -> 37): 38 a/Pl
      // try (35 -> 62): 63 a/Pl
      // try (67 -> 72): 73 a/Pl
      // try (69 -> 81): 82 a/Pl
      // try (77 -> 91): 92 a/Pl
   }

   int r(Object[] var1) {
      return this.m.size();
   }

   String s(Object[] var1) {
      return this.m.get((Integer)var1[0]);
   }

   @Nullable ls O(Object[] var1) {
      return this.J.get((Integer)var1[0]);
   }

   void f(Object[] var1) {
      this.D.M();
      this.m.clear();
      this.J.clear();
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
         case 0 -> 38;
         case 1 -> 35;
         case 2 -> 15;
         case 3 -> 37;
         case 4 -> 25;
         case 5 -> 43;
         case 6 -> 32;
         case 7 -> 17;
         case 8 -> 7;
         case 9 -> 31;
         case 10 -> 21;
         case 11 -> 14;
         case 12 -> 60;
         case 13 -> 27;
         case 14 -> 22;
         case 15 -> 13;
         case 16 -> 34;
         case 17 -> 41;
         case 18 -> 28;
         case 19 -> 39;
         case 20 -> 20;
         case 21 -> 36;
         case 22 -> 58;
         case 23 -> 1;
         case 24 -> 10;
         case 25 -> 3;
         case 26 -> 4;
         case 27 -> 52;
         case 28 -> 0;
         case 29 -> 8;
         case 30 -> 56;
         case 31 -> 6;
         case 32 -> 23;
         case 33 -> 5;
         case 34 -> 18;
         case 35 -> 33;
         case 36 -> 48;
         case 37 -> 30;
         case 38 -> 9;
         case 39 -> 57;
         case 40 -> 53;
         case 41 -> 26;
         case 42 -> 16;
         case 43 -> 49;
         case 44 -> 19;
         case 45 -> 45;
         case 46 -> 47;
         case 47 -> 63;
         case 48 -> 54;
         case 49 -> 61;
         case 50 -> 51;
         case 51 -> 11;
         case 52 -> 24;
         case 53 -> 42;
         case 54 -> 40;
         case 55 -> 29;
         case 56 -> 12;
         case 57 -> 2;
         case 58 -> 44;
         case 59 -> 59;
         case 60 -> 46;
         case 61 -> 62;
         case 62 -> 55;
         default -> 50;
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
      b[0] = "pVC\u0015";
      b[1] = "rp\u001eN";
      b[2] = ">\u0017c^";
      b[3] = ".\u0000";
      b[4] = "Ts!\\It_|0\u0013(zTw4I";
      b[5] = "E\u001c\u0012\f/\u000fO\u0014\u0005p)s\u0013\u001eSJ~HCN\u000b\u0001@J\u0011\u0014XN{\u001aAL\u0013p";
      b[6] = "&\u000fI7_au\u001aN4.\u0013\u001fML \u00122&K\u00137\u0015\\";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, bb.class.getClassLoader());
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
            var12 = b(345944813272750L, 0L);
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
            var23 = b(345944813272750L, 0L);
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
            var23 = b(345944813272750L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'N' && var8 != 'a' && var8 != 237 && var8 != 209) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'X') {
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
            if (var8 == 'N') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'a') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 237) {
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
         throw new RuntimeException("a/bb" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
