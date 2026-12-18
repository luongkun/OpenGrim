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

public class Hu {
   private static final jI t = ia.N().K().A(ef.U, false);
   private final Hx h;
   private static final long a = odd.Zp(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   public Hu(Hx var1) {
      this.h = var1;
   }

   public void u(rq param1, @Nullable rq param2, pD param3, boolean param4, Runnable param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Hu.a J
      // 03: ldc2_w 91500895226928
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w -8531988968447649021
      // 0c: lload 6
      // 0e: invokedynamic µ (JJ)[La/AY; bsm=a/Hu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 8
      // 15: aload 3
      // 16: invokeinterface a/pD.properties ()La/m; 1
      // 1b: invokevirtual a/m.Ci ()La/KO;
      // 1e: invokevirtual a/KO.W ()Z
      // 21: aload 8
      // 23: ifnonnull 39
      // 26: ifeq 61
      // 29: goto 37
      // 2c: ldc2_w -8531910848635710651
      // 2f: lload 6
      // 31: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: iload 4
      // 39: ifeq ae
      // 3c: aload 2
      // 3d: aload 8
      // 3f: ifnonnull 62
      // 42: goto 50
      // 45: ldc2_w -8531910848635710651
      // 48: lload 6
      // 4a: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: ifnonnull ae
      // 53: goto 61
      // 56: ldc2_w -8531910848635710651
      // 59: lload 6
      // 5b: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: aload 1
      // 62: invokestatic a/ia.N ()La/ia;
      // 65: invokeinterface a/ia.K ()La/pX; 1
      // 6a: getstatic a/n_.gM La/n_;
      // 6d: invokeinterface a/pX.t (La/n_;)La/rq; 2
      // 72: if_acmpne 8f
      // 75: aload 5
      // 77: invokeinterface java/lang/Runnable.run ()V 1
      // 7c: aload 8
      // 7e: ifnull ad
      // 81: goto 8f
      // 84: ldc2_w -8531910848635710651
      // 87: lload 6
      // 89: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: athrow
      // 8f: invokestatic a/ia.N ()La/ia;
      // 92: invokeinterface a/ia.K ()La/pX; 1
      // 97: aload 1
      // 98: aload 5
      // 9a: invokeinterface a/pX.S (La/rq;Ljava/lang/Runnable;)V 3
      // 9f: goto ad
      // a2: ldc2_w -8531910848635710651
      // a5: lload 6
      // a7: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac: athrow
      // ad: return
      // ae: getstatic a/Hu.t La/jI;
      // b1: aload 1
      // b2: invokeinterface a/jI.f (La/rq;)V 2
      // b7: getstatic a/Hu.t La/jI;
      // ba: invokeinterface a/jI.r ()V 1
      // bf: invokestatic a/ia.N ()La/ia;
      // c2: invokeinterface a/ia.K ()La/pX; 1
      // c7: getstatic a/Hu.t La/jI;
      // ca: aload 5
      // cc: invokeinterface a/pX.S (La/rq;Ljava/lang/Runnable;)V 3
      // d1: aload 0
      // d2: getfield a/Hu.h La/Hx;
      // d5: getstatic a/Hu.t La/jI;
      // d8: aload 1
      // d9: aload 2
      // da: aload 3
      // db: invokeinterface a/pD.properties ()La/m; 1
      // e0: invokevirtual a/m.Ci ()La/KO;
      // e3: dconst_1
      // e4: invokevirtual a/Hx.E (La/rq;La/rq;La/rq;La/KO;D)V
      // e7: return
      // try (8 -> 15): 16 a/Pl
      // try (21 -> 25): 26 a/Pl
      // try (22 -> 31): 32 a/Pl
      // try (37 -> 46): 47 a/Pl
      // try (42 -> 56): 57 a/Pl
   }

   public static void M() {
      t.Q();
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
         case 0 -> 30;
         case 1 -> 54;
         case 2 -> 46;
         case 3 -> 2;
         case 4 -> 55;
         case 5 -> 50;
         case 6 -> 31;
         case 7 -> 32;
         case 8 -> 49;
         case 9 -> 40;
         case 10 -> 7;
         case 11 -> 35;
         case 12 -> 4;
         case 13 -> 58;
         case 14 -> 29;
         case 15 -> 5;
         case 16 -> 41;
         case 17 -> 34;
         case 18 -> 14;
         case 19 -> 43;
         case 20 -> 52;
         case 21 -> 51;
         case 22 -> 12;
         case 23 -> 57;
         case 24 -> 25;
         case 25 -> 61;
         case 26 -> 16;
         case 27 -> 26;
         case 28 -> 15;
         case 29 -> 28;
         case 30 -> 39;
         case 31 -> 42;
         case 32 -> 63;
         case 33 -> 11;
         case 34 -> 37;
         case 35 -> 53;
         case 36 -> 1;
         case 37 -> 18;
         case 38 -> 56;
         case 39 -> 62;
         case 40 -> 6;
         case 41 -> 45;
         case 42 -> 44;
         case 43 -> 20;
         case 44 -> 60;
         case 45 -> 27;
         case 46 -> 13;
         case 47 -> 38;
         case 48 -> 17;
         case 49 -> 36;
         case 50 -> 0;
         case 51 -> 23;
         case 52 -> 22;
         case 53 -> 47;
         case 54 -> 10;
         case 55 -> 33;
         case 56 -> 21;
         case 57 -> 59;
         case 58 -> 3;
         case 59 -> 9;
         case 60 -> 48;
         case 61 -> 8;
         case 62 -> 24;
         default -> 19;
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
      b[0] = "X\u00037f";
      b[1] = "\u007f\u0018&dt\u001d\u001f";
      b[2] = "p\u0004\u0005\u0010";
      b[3] = "\u0004G/~";
      b[4] = "\u0001\u001b\u0017\u00004$\n\u0014\u0006OU*\u0001\u001f\u0002\u0015";
      b[5] = "O\u0015\\\u0001~cBR\u0010\u007fV\u0002G\u0013\u001f\u0014|zBCM\u0000\u001d";
      b[6] = "]Q\"*\u001eO\\\u001e'8qAd\u0015\"bOD\u001cS{8\f(^Osm\u001dP\u0018\u0016).q";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, Hu.class.getClassLoader());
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
            var12 = b(308213564054759L, 0L);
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
            var23 = b(308213564054759L, 0L);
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
            var23 = b(308213564054759L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 197 && var8 != 201 && var8 != 'o' && var8 != 246) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 251) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 181) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 197) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 201) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'o') {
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
         throw new RuntimeException("a/Hu" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
