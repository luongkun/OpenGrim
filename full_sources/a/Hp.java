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

public class Hp {
   private G4 y;
   private static String X;
   private static final long a = odd.ES(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[16];
   private static final String[] c = new String[16];

   public Hp() {
      long var1 = a ^ 6572900108427L;
      super();
      this.y = a<"I">(-5884539262311573594L, var1);
   }

   public G4 d(double param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Hp.a J
      // 03: ldc2_w 76727390407672
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 7865194288125684193
      // 0b: lload 3
      // 0c: invokedynamic ô (JJ)Ljava/lang/String; bsm=a/Hp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: aload 0
      // 14: aload 5
      // 16: ifnull 53
      // 19: getfield a/Hp.y La/G4;
      // 1c: ldc2_w 7865468165245205381
      // 1f: lload 3
      // 20: invokedynamic T (Ljava/lang/Object;JJ)D bsm=a/Hp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: dload 1
      // 26: dcmpl
      // 27: ifeq 52
      // 2a: goto 37
      // 2d: ldc2_w 7865336701545870993
      // 30: lload 3
      // 31: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: aload 0
      // 38: dload 1
      // 39: ldc2_w 7865434356227309710
      // 3c: lload 3
      // 3d: invokedynamic ô (DJJ)La/G4; bsm=a/Hp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: putfield a/Hp.y La/G4;
      // 45: goto 52
      // 48: ldc2_w 7865336701545870993
      // 4b: lload 3
      // 4c: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: aload 0
      // 53: getfield a/Hp.y La/G4;
      // 56: ldc2_w 7864992047943295584
      // 59: lload 3
      // 5a: invokedynamic ô (JJ)Z bsm=a/Hp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: ifne 7a
      // 62: ldc "lKNsBb"
      // 64: ldc2_w 7865314927206021303
      // 67: lload 3
      // 68: invokedynamic ô (Ljava/lang/Object;JJ)V bsm=a/Hp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: goto 7a
      // 70: ldc2_w 7865336701545870993
      // 73: lload 3
      // 74: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: athrow
      // 7a: areturn
      // try (8 -> 18): 19 a/Pl
      // try (11 -> 29): 30 a/Pl
      // try (35 -> 44): 45 a/Pl
   }

   public static void r(String var0) {
      X = var0;
   }

   public static String g() {
      return X;
   }

   static {
      long var0 = a ^ 33162321490609L;
      a();
      if (a<"ô">(-7750814350850109272L, var0) == null) {
         a<"ô">("DaPg7", -7751137373587717634L, var0);
      }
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
         case 0 -> 55;
         case 1 -> 0;
         case 2 -> 2;
         case 3 -> 14;
         case 4 -> 48;
         case 5 -> 50;
         case 6 -> 6;
         case 7 -> 44;
         case 8 -> 31;
         case 9 -> 56;
         case 10 -> 59;
         case 11 -> 22;
         case 12 -> 38;
         case 13 -> 24;
         case 14 -> 60;
         case 15 -> 40;
         case 16 -> 46;
         case 17 -> 13;
         case 18 -> 19;
         case 19 -> 29;
         case 20 -> 21;
         case 21 -> 43;
         case 22 -> 17;
         case 23 -> 30;
         case 24 -> 51;
         case 25 -> 18;
         case 26 -> 49;
         case 27 -> 1;
         case 28 -> 4;
         case 29 -> 12;
         case 30 -> 45;
         case 31 -> 15;
         case 32 -> 23;
         case 33 -> 20;
         case 34 -> 32;
         case 35 -> 27;
         case 36 -> 26;
         case 37 -> 42;
         case 38 -> 9;
         case 39 -> 11;
         case 40 -> 63;
         case 41 -> 53;
         case 42 -> 34;
         case 43 -> 7;
         case 44 -> 16;
         case 45 -> 37;
         case 46 -> 33;
         case 47 -> 62;
         case 48 -> 25;
         case 49 -> 54;
         case 50 -> 28;
         case 51 -> 36;
         case 52 -> 57;
         case 53 -> 35;
         case 54 -> 3;
         case 55 -> 5;
         case 56 -> 52;
         case 57 -> 58;
         case 58 -> 61;
         case 59 -> 39;
         case 60 -> 8;
         case 61 -> 10;
         case 62 -> 47;
         default -> 41;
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
      b[0] = "]\u0013u\u0003";
      b[1] = "1\u0014Z[%s:\u001bK\u0014Xk)\u001cB]";
      b[2] = void.class;
      c[2] = "java/lang/Void";
      b[3] = "|=#\u0002";
      b[4] = double.class;
      c[4] = "java/lang/Double";
      b[5] = "d\b)u";
      b[6] = boolean.class;
      c[6] = "java/lang/Boolean";
      b[7] = "%a_O";
      b[8] = "P=A`#G[2P/BIP9Tu";
      b[9] = "$\u0019T\u0017\u007f^v\u0019\u0016\u0000\u001ay\u001fFV\u000bg\b'\u0011VPw0";
      b[10] = "|\u0014O\u000bxGo\nGde6+D\u0013^kQs\u0012G\u000f\n";
      b[11] = "\u000em{Q (\brc\bG\u000548}^!\"Y>bFx";
      b[12] = "=n\u0016C[f.p\u001e,@\u0017oq\u001cBK.9?G\u0010)+#g\u0014N\u0010}m<F,";
      b[13] = "\u0005)=\u001bl\u0007\u001675tdvRyaN\u007f\u0011\n/5\u001f\u001eLRw-K'\u001c\u0017}<t";
      b[14] = "|1C%\u0017\tz.[|p\u000b/^\u0010?\f\u0007wf\u0017(\f^F";
      b[15] = "\u0007>,%J\u0011\u0001!4|-\u001f=k9?NM\u0005l.?\u0017|\u0007>,%J\u0011\u0001!4|-";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, Hp.class.getClassLoader());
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
            var12 = b(569365676181163L, 0L);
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
            var23 = b(569365676181163L, 0L);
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
            var23 = b(569365676181163L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'q' && var8 != 222 && var8 != 'I' && var8 != 237) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'T') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 244) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'q') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 222) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'I') {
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
         throw new RuntimeException("a/Hp" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
