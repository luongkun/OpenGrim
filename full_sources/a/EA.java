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

public class EA implements CEE {
   private final ls q;
   private final Kl Z;
   private final boolean i;
   private final List<zU> d;
   private static final long a = odd.Up(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[12];
   private static final String[] c = new String[12];

   EA(long var1, ls var3, Kl var4, boolean var5) {
      var1 = a ^ var1;
      int var10000 = a<"O">(-4770395391461934452L, var1);
      super();
      this.d = new ArrayList<>();
      this.q = var3;
      int var6 = var10000;

      try {
         this.Z = var4;
         this.i = var5;
         if (a<"O">(-4770180228902752652L, var1)) {
            a<"O">(++var6, -4770263846059733331L, var1);
         }
      } catch (IllegalArgumentException var7) {
         throw a<"O">(var7, -4770324490931686700L, var1);
      }
   }

   @Override
   public void w() {
      this.d.clear();
   }

   @Override
   public void Z(CP7 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/EA.a J
      // 03: ldc2_w 40447983224934
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 4164196854580297354
      // 0b: lload 2
      // 0c: invokedynamic O (JJ)I bsm=a/EA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 1
      // 14: iload 4
      // 16: ifeq 3a
      // 19: instanceof a/zU
      // 1c: ifeq 44
      // 1f: goto 2c
      // 22: ldc2_w 4164267752466757330
      // 25: lload 2
      // 26: invokedynamic O (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/EA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: aload 1
      // 2d: goto 3a
      // 30: ldc2_w 4164267752466757330
      // 33: lload 2
      // 34: invokedynamic O (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/EA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: checkcast a/zU
      // 3d: astore 5
      // 3f: iload 4
      // 41: ifne 57
      // 44: new java/lang/IllegalArgumentException
      // 47: dup
      // 48: aconst_null
      // 49: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 4c: athrow
      // 4d: ldc2_w 4164267752466757330
      // 50: lload 2
      // 51: invokedynamic O (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/EA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: aload 0
      // 58: getfield a/EA.d Ljava/util/List;
      // 5b: aload 5
      // 5d: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 62: pop
      // 63: return
      // try (8 -> 13): 14 java/lang/IllegalArgumentException
      // try (11 -> 19): 20 java/lang/IllegalArgumentException
      // try (26 -> 33): 33 java/lang/IllegalArgumentException
   }

   @Override
   public void c() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/EA.a J
      // 03: ldc2_w 3204536077107
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 4224117903888137695
      // 0b: lload 1
      // 0c: invokedynamic O (JJ)I bsm=a/EA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifeq 3b
      // 17: getfield a/EA.d Ljava/util/List;
      // 1a: invokeinterface java/util/List.isEmpty ()Z 1
      // 1f: ifeq 3a
      // 22: goto 2f
      // 25: ldc2_w 4224188806539326855
      // 28: lload 1
      // 29: invokedynamic O (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/EA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: return
      // 30: ldc2_w 4224188806539326855
      // 33: lload 1
      // 34: invokedynamic O (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/EA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aload 0
      // 3b: getfield a/EA.q La/ls;
      // 3e: aload 0
      // 3f: getfield a/EA.d Ljava/util/List;
      // 42: aload 0
      // 43: getfield a/EA.Z La/Kl;
      // 46: aload 0
      // 47: getfield a/EA.i Z
      // 4a: invokestatic a/gW.e (La/ls;Ljava/util/List;La/Kl;Z)V
      // 4d: return
      // try (8 -> 14): 15 java/lang/IllegalArgumentException
      // try (11 -> 20): 20 java/lang/IllegalArgumentException
   }

   static {
      a();
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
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
         case 0 -> 20;
         case 1 -> 14;
         case 2 -> 34;
         case 3 -> 61;
         case 4 -> 39;
         case 5 -> 23;
         case 6 -> 42;
         case 7 -> 3;
         case 8 -> 54;
         case 9 -> 32;
         case 10 -> 37;
         case 11 -> 53;
         case 12 -> 40;
         case 13 -> 47;
         case 14 -> 24;
         case 15 -> 11;
         case 16 -> 52;
         case 17 -> 19;
         case 18 -> 21;
         case 19 -> 29;
         case 20 -> 15;
         case 21 -> 31;
         case 22 -> 48;
         case 23 -> 60;
         case 24 -> 26;
         case 25 -> 58;
         case 26 -> 7;
         case 27 -> 6;
         case 28 -> 55;
         case 29 -> 22;
         case 30 -> 33;
         case 31 -> 5;
         case 32 -> 59;
         case 33 -> 9;
         case 34 -> 46;
         case 35 -> 41;
         case 36 -> 45;
         case 37 -> 50;
         case 38 -> 17;
         case 39 -> 27;
         case 40 -> 51;
         case 41 -> 44;
         case 42 -> 43;
         case 43 -> 35;
         case 44 -> 30;
         case 45 -> 25;
         case 46 -> 38;
         case 47 -> 62;
         case 48 -> 63;
         case 49 -> 49;
         case 50 -> 12;
         case 51 -> 8;
         case 52 -> 10;
         case 53 -> 4;
         case 54 -> 13;
         case 55 -> 0;
         case 56 -> 57;
         case 57 -> 18;
         case 58 -> 2;
         case 59 -> 36;
         case 60 -> 56;
         case 61 -> 1;
         case 62 -> 28;
         default -> 16;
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
      b[0] = "F\u0017Wb";
      b[1] = int.class;
      c[1] = "java/lang/Integer";
      b[2] = "R\u0003]P";
      b[3] = "\u0016IiryX\u001dFx=\u001eX\u0010Mxr;u\u000eOj~2Z\bmgp2D\bAp}";
      b[4] = void.class;
      c[4] = "java/lang/Void";
      b[5] = "pC\u0019G";
      b[6] = boolean.class;
      c[6] = "java/lang/Boolean";
      b[7] = ";|\u0016~a\u001c0s\u00071\u0000\u0012;x\u0003k";
      b[8] = "\u000e\fshahW^)\u0015\u0004\r\r\u000ftt?q]CfuY";
      b[9] = "\u001arE.3\u0015RsO;\t\u001c#*I6rI\u0019*P>8u\u0019{K$5O\u0019bCn\t";
      b[10] = "~+\"j}''yx\u0017\u001eB}(%v#>-d7wEyzh:g=?zpz\u0017";
      b[11] = "\u001b,Y\\\u0001\u0015M*N\b`\u0013 tJ\u0002\u001e\u000b\u001b.VJ\ts";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, EA.class.getClassLoader());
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
            var12 = b(539422060210418L, 0L);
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
            var23 = b(539422060210418L, 0L);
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
            var23 = b(539422060210418L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 248 && var8 != 165 && var8 != 226 && var8 != 235) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'N') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'O') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 248) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 165) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 226) {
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
         throw new RuntimeException("a/EA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
