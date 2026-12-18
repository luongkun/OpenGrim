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
import org.jspecify.annotations.Nullable;

public class oU {
   private static final jI q = ia.N().K().A(ef.I, true);
   private static final jI u = ia.N().K().A(ef.I, true);
   private static final long a = odd.qs(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   public static @Nullable gU r(float var0) {
      return w(ia.N().J().S(), var0);
   }

   public static @Nullable gU w(rq param0, float param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/oU.a J
      // 03: ldc2_w 90293081903116
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 9005806930435988587
      // 0b: lload 2
      // 0c: invokedynamic Ñ (JJ)Ljava/lang/String; bsm=a/oU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: invokestatic a/ia.N ()La/ia;
      // 14: invokeinterface a/ia.K ()La/pX; 1
      // 19: astore 5
      // 1b: astore 4
      // 1d: aload 0
      // 1e: aload 4
      // 20: ifnull 34
      // 23: ifnull 4e
      // 26: goto 33
      // 29: ldc2_w 9006045954378561185
      // 2c: lload 2
      // 2d: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/oU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: aload 0
      // 34: invokeinterface a/rq.T ()La/FR; 1
      // 39: aload 4
      // 3b: ifnull 7d
      // 3e: ifnonnull 5a
      // 41: goto 4e
      // 44: ldc2_w 9006045954378561185
      // 47: lload 2
      // 48: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/oU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: aconst_null
      // 4f: areturn
      // 50: ldc2_w 9006045954378561185
      // 53: lload 2
      // 54: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/oU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: getstatic a/oU.q La/jI;
      // 5d: aload 0
      // 5e: invokeinterface a/jI.f (La/rq;)V 2
      // 63: aload 4
      // 65: ifnull 9c
      // 68: getstatic a/oU.q La/jI;
      // 6b: invokeinterface a/jI.T ()La/FR; 1
      // 70: goto 7d
      // 73: ldc2_w 9006045954378561185
      // 76: lload 2
      // 77: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/oU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: athrow
      // 7d: ifnonnull 8c
      // 80: aconst_null
      // 81: areturn
      // 82: ldc2_w 9006045954378561185
      // 85: lload 2
      // 86: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/oU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: athrow
      // 8c: aload 5
      // 8e: aload 0
      // 8f: getstatic a/oU.q La/jI;
      // 92: invokeinterface a/pX.f (La/rq;La/rq;)V 3
      // 97: aload 4
      // 99: ifnull c8
      // 9c: fload 1
      // 9d: fconst_0
      // 9e: fcmpg
      // 9f: ifgt ba
      // a2: new a/gU
      // a5: dup
      // a6: getstatic a/oU.q La/jI;
      // a9: getstatic a/oU.q La/jI;
      // ac: invokespecial a/gU.<init> (La/jI;La/jI;)V
      // af: areturn
      // b0: ldc2_w 9006045954378561185
      // b3: lload 2
      // b4: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/oU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9: athrow
      // ba: getstatic a/oU.u La/jI;
      // bd: aload 0
      // be: invokeinterface a/jI.f (La/rq;)V 2
      // c3: aload 4
      // c5: ifnull ea
      // c8: getstatic a/oU.u La/jI;
      // cb: invokeinterface a/jI.T ()La/FR; 1
      // d0: ifnonnull df
      // d3: aconst_null
      // d4: areturn
      // d5: ldc2_w 9006045954378561185
      // d8: lload 2
      // d9: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/oU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // de: athrow
      // df: aload 5
      // e1: fload 1
      // e2: invokedynamic run (La/pX;F)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/oU.lambda$capture$0 (La/pX;F)V, ()V ]
      // e7: invokestatic a/CJB.R (Ljava/lang/Runnable;)V
      // ea: new a/gU
      // ed: dup
      // ee: getstatic a/oU.q La/jI;
      // f1: getstatic a/oU.u La/jI;
      // f4: invokespecial a/gU.<init> (La/jI;La/jI;)V
      // f7: areturn
      // try (11 -> 15): 16 a/Pl
      // try (21 -> 25): 26 a/Pl
      // try (24 -> 32): 32 a/Pl
      // try (36 -> 43): 44 a/Pl
      // try (48 -> 51): 51 a/Pl
      // try (61 -> 71): 71 a/Pl
      // try (80 -> 85): 85 a/Pl
   }

   public static gU m() {
      return new gU(q, u);
   }

   public static void e() {
      q.Q();
      u.Q();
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
         case 1 -> 2;
         case 2 -> 41;
         case 3 -> 0;
         case 4 -> 15;
         case 5 -> 22;
         case 6 -> 30;
         case 7 -> 5;
         case 8 -> 59;
         case 9 -> 23;
         case 10 -> 37;
         case 11 -> 3;
         case 12 -> 13;
         case 13 -> 51;
         case 14 -> 16;
         case 15 -> 36;
         case 16 -> 57;
         case 17 -> 50;
         case 18 -> 19;
         case 19 -> 24;
         case 20 -> 55;
         case 21 -> 32;
         case 22 -> 4;
         case 23 -> 14;
         case 24 -> 61;
         case 25 -> 20;
         case 26 -> 10;
         case 27 -> 38;
         case 28 -> 27;
         case 29 -> 39;
         case 30 -> 48;
         case 31 -> 6;
         case 32 -> 7;
         case 33 -> 1;
         case 34 -> 21;
         case 35 -> 12;
         case 36 -> 34;
         case 37 -> 11;
         case 38 -> 60;
         case 39 -> 42;
         case 40 -> 54;
         case 41 -> 56;
         case 42 -> 28;
         case 43 -> 35;
         case 44 -> 33;
         case 45 -> 47;
         case 46 -> 52;
         case 47 -> 25;
         case 48 -> 29;
         case 49 -> 43;
         case 50 -> 17;
         case 51 -> 26;
         case 52 -> 58;
         case 53 -> 46;
         case 54 -> 62;
         case 55 -> 63;
         case 56 -> 31;
         case 57 -> 40;
         case 58 -> 44;
         case 59 -> 9;
         case 60 -> 49;
         case 61 -> 53;
         case 62 -> 8;
         default -> 45;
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
      b[0] = "%\n\u0014)";
      b[1] = "d`n\u001b\r\u0011oo\u007fTp\t|hv\u001d";
      b[2] = "ilp\t";
      b[3] = "M\u0012\u001c\u000b";
      b[4] = "gG8\u0005X\u0011lH)J9\u001fgC-\u0010";
      b[5] = "@\u0015wE8.\u0018\bm?JPTL<\u0000laT\t\u007f?";
      b[6] = "C\n\u000f!\u001a\u0006\bW\u0002gp^zP\u0003aO\u000b\u001d\u001aSp\u00137@\n\u001c!LP\nZ\r}p";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, oU.class.getClassLoader());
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
            var12 = b(312891496103298L, 0L);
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
            var23 = b(312891496103298L, 0L);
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
            var23 = b(312891496103298L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'K' && var8 != 'i' && var8 != 239 && var8 != 240) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 231) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 209) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'K') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'i') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 239) {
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
         throw new RuntimeException("a/oU" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
