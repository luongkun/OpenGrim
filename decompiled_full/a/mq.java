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

class mq {
   private final BK V = new BK();
   private C0D q;
   private pD A;
   private float N;
   private float D;
   private int f;
   private static final long a = odd.fp(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   private mq() {
   }

   private boolean b(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Float
      // 007: invokevirtual java/lang/Float.floatValue ()F
      // 00a: fstore 3
      // 00b: dup
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast java/lang/Float
      // 011: invokevirtual java/lang/Float.floatValue ()F
      // 014: fstore 6
      // 016: dup
      // 017: bipush 3
      // 018: aaload
      // 019: checkcast java/lang/Long
      // 01c: invokevirtual java/lang/Long.longValue ()J
      // 01f: lstore 4
      // 021: dup
      // 022: bipush 4
      // 023: aaload
      // 024: checkcast java/lang/Integer
      // 027: invokevirtual java/lang/Integer.intValue ()I
      // 02a: istore 2
      // 02b: pop
      // 02c: getstatic a/mq.a J
      // 02f: lload 4
      // 031: lxor
      // 032: lstore 4
      // 034: ldc2_w 8171217673139035531
      // 037: lload 4
      // 039: invokedynamic Ô (JJ)I bsm=a/mq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: istore 8
      // 040: aload 0
      // 041: iload 8
      // 043: ifeq 071
      // 046: getfield a/mq.A La/pD;
      // 049: aload 1
      // 04a: bipush 0
      // 04b: aaload
      // 04c: invokeinterface a/pD.equals (Ljava/lang/Object;)Z 2
      // 051: ifeq 109
      // 054: goto 062
      // 057: ldc2_w 8170943739031301170
      // 05a: lload 4
      // 05c: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/mq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: athrow
      // 062: aload 0
      // 063: goto 071
      // 066: ldc2_w 8170943739031301170
      // 069: lload 4
      // 06b: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/mq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: athrow
      // 071: getfield a/mq.N F
      // 074: lload 4
      // 076: lconst_0
      // 077: lcmp
      // 078: iflt 0bf
      // 07b: iload 8
      // 07d: ifeq 0bf
      // 080: fload 3
      // 081: fcmpl
      // 082: ifne 109
      // 085: goto 093
      // 088: ldc2_w 8170943739031301170
      // 08b: lload 4
      // 08d: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/mq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: athrow
      // 093: aload 0
      // 094: lload 4
      // 096: lconst_1
      // 097: lcmp
      // 098: iflt 0d4
      // 09b: iload 8
      // 09d: ifeq 0d4
      // 0a0: goto 0ae
      // 0a3: ldc2_w 8170943739031301170
      // 0a6: lload 4
      // 0a8: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/mq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: athrow
      // 0ae: getfield a/mq.D F
      // 0b1: goto 0bf
      // 0b4: ldc2_w 8170943739031301170
      // 0b7: lload 4
      // 0b9: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/mq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: fload 6
      // 0c1: fcmpl
      // 0c2: ifne 109
      // 0c5: aload 0
      // 0c6: goto 0d4
      // 0c9: ldc2_w 8170943739031301170
      // 0cc: lload 4
      // 0ce: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/mq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: athrow
      // 0d4: getfield a/mq.f I
      // 0d7: iload 8
      // 0d9: ldc2_w -7115096980859946366
      // 0dc: lload 4
      // 0de: lcmp
      // 0df: ifgt 0e6
      // 0e2: ifeq 106
      // 0e5: iload 2
      // 0e6: if_icmpne 109
      // 0e9: goto 0f7
      // 0ec: ldc2_w 8170943739031301170
      // 0ef: lload 4
      // 0f1: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/mq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: athrow
      // 0f7: bipush 1
      // 0f8: goto 106
      // 0fb: ldc2_w 8170943739031301170
      // 0fe: lload 4
      // 100: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/mq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: athrow
      // 106: goto 10a
      // 109: bipush 0
      // 10a: ireturn
      // try (34 -> 43): 44 a/Pl
      // try (37 -> 49): 50 a/Pl
      // try (54 -> 64): 65 a/Pl
      // try (61 -> 76): 77 a/Pl
      // try (69 -> 82): 83 a/Pl
      // try (87 -> 91): 92 a/Pl
      // try (96 -> 105): 106 a/Pl
      // try (103 -> 111): 112 a/Pl
   }

   private void C(Object[] var1) {
      this.A = (pD)var1[0];
      this.N = (Float)var1[1];
      this.D = (Float)var1[2];
      this.f = (Integer)var1[3];
      this.q = Rc.I();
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
         case 0 -> 47;
         case 1 -> 48;
         case 2 -> 53;
         case 3 -> 44;
         case 4 -> 43;
         case 5 -> 2;
         case 6 -> 20;
         case 7 -> 23;
         case 8 -> 13;
         case 9 -> 31;
         case 10 -> 3;
         case 11 -> 21;
         case 12 -> 28;
         case 13 -> 12;
         case 14 -> 42;
         case 15 -> 61;
         case 16 -> 59;
         case 17 -> 24;
         case 18 -> 51;
         case 19 -> 63;
         case 20 -> 46;
         case 21 -> 35;
         case 22 -> 10;
         case 23 -> 11;
         case 24 -> 39;
         case 25 -> 7;
         case 26 -> 56;
         case 27 -> 29;
         case 28 -> 1;
         case 29 -> 16;
         case 30 -> 18;
         case 31 -> 37;
         case 32 -> 34;
         case 33 -> 27;
         case 34 -> 41;
         case 35 -> 52;
         case 36 -> 33;
         case 37 -> 8;
         case 38 -> 30;
         case 39 -> 6;
         case 40 -> 14;
         case 41 -> 49;
         case 42 -> 36;
         case 43 -> 55;
         case 44 -> 62;
         case 45 -> 40;
         case 46 -> 22;
         case 47 -> 32;
         case 48 -> 9;
         case 49 -> 19;
         case 50 -> 5;
         case 51 -> 38;
         case 52 -> 26;
         case 53 -> 15;
         case 54 -> 60;
         case 55 -> 25;
         case 56 -> 17;
         case 57 -> 45;
         case 58 -> 0;
         case 59 -> 57;
         case 60 -> 50;
         case 61 -> 54;
         case 62 -> 4;
         default -> 58;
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
      b[0] = "d'\u001aa";
      b[1] = "36jY";
      b[2] = "\"l`z";
      b[3] = int.class;
      c[3] = "java/lang/Integer";
      b[4] = "IH\\Kh/BGM\u0004\t!ILI^";
      b[5] = "\tz\t+%\u001bOx\u0003\u0010r'\n/\u0018waN\u00025\u0015`\u001b\u001eY7\rjr\u0016C:\u001a\u0010";
      b[6] = "\u0019\u007f\b-\ba\u0018+\nj3\u0000  \u000b3O#\u001c&\u00068JY";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, mq.class.getClassLoader());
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
            var12 = b(350771807371648L, 0L);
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
            var23 = b(350771807371648L, 0L);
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
            var23 = b(350771807371648L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'Q' && var8 != 'O' && var8 != 'd' && var8 != 186) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'a') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 212) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Q') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'O') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'd') {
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
         throw new RuntimeException("a/mq" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
