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

public class C0t {
   private static final ThreadLocal<Ki> X = new ThreadLocal<>();
   private static final long a = odd.Ht(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[13];
   private static final String[] c = new String[13];

   public static Ki c() {
      return X.get();
   }

   public static void P(Ki param0, Runnable param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/C0t.a J
      // 03: ldc2_w 67136534079573
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -897185193843800291
      // 0b: lload 2
      // 0c: invokedynamic ï (JJ)[Ljava/lang/String; bsm=a/C0t.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: getstatic a/C0t.X Ljava/lang/ThreadLocal;
      // 14: invokevirtual java/lang/ThreadLocal.get ()Ljava/lang/Object;
      // 17: checkcast a/Ki
      // 1a: astore 5
      // 1c: astore 4
      // 1e: getstatic a/C0t.X Ljava/lang/ThreadLocal;
      // 21: aload 0
      // 22: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 25: aload 4
      // 27: ifnonnull 55
      // 2a: aload 1
      // 2b: invokeinterface java/lang/Runnable.run ()V 1
      // 30: aload 5
      // 32: ifnonnull 40
      // 35: getstatic a/C0t.X Ljava/lang/ThreadLocal;
      // 38: invokevirtual java/lang/ThreadLocal.remove ()V
      // 3b: aload 4
      // 3d: ifnull a1
      // 40: getstatic a/C0t.X Ljava/lang/ThreadLocal;
      // 43: aload 5
      // 45: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 48: goto 55
      // 4b: ldc2_w -897206114788195395
      // 4e: lload 2
      // 4f: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0t.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: goto a1
      // 58: astore 6
      // 5a: aload 4
      // 5c: ifnonnull 84
      // 5f: aload 5
      // 61: ifnonnull 89
      // 64: goto 71
      // 67: ldc2_w -897206114788195395
      // 6a: lload 2
      // 6b: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0t.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: athrow
      // 71: getstatic a/C0t.X Ljava/lang/ThreadLocal;
      // 74: invokevirtual java/lang/ThreadLocal.remove ()V
      // 77: goto 84
      // 7a: ldc2_w -897206114788195395
      // 7d: lload 2
      // 7e: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0t.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: athrow
      // 84: aload 4
      // 86: ifnull 9e
      // 89: getstatic a/C0t.X Ljava/lang/ThreadLocal;
      // 8c: aload 5
      // 8e: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 91: goto 9e
      // 94: ldc2_w -897206114788195395
      // 97: lload 2
      // 98: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0t.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d: athrow
      // 9e: aload 6
      // a0: athrow
      // a1: ldc2_w -897056267660549331
      // a4: lload 2
      // a5: invokedynamic ï (JJ)Z bsm=a/C0t.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: ifeq c7
      // ad: bipush 4
      // ae: anewarray 70
      // b1: ldc2_w -897128082848270998
      // b4: lload 2
      // b5: invokedynamic ï (Ljava/lang/Object;JJ)V bsm=a/C0t.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ba: goto c7
      // bd: ldc2_w -897206114788195395
      // c0: lload 2
      // c1: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0t.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c6: athrow
      // c7: return
      // try (17 -> 19): 34 null
      // try (21 -> 28): 29 a/Pl
      // try (35 -> 39): 40 a/Pl
      // try (37 -> 46): 47 a/Pl
      // try (51 -> 56): 57 a/Pl
      // try (63 -> 72): 73 a/Pl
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
         case 0 -> 15;
         case 1 -> 61;
         case 2 -> 46;
         case 3 -> 40;
         case 4 -> 12;
         case 5 -> 11;
         case 6 -> 21;
         case 7 -> 20;
         case 8 -> 10;
         case 9 -> 1;
         case 10 -> 47;
         case 11 -> 34;
         case 12 -> 55;
         case 13 -> 8;
         case 14 -> 33;
         case 15 -> 18;
         case 16 -> 14;
         case 17 -> 44;
         case 18 -> 30;
         case 19 -> 45;
         case 20 -> 32;
         case 21 -> 26;
         case 22 -> 35;
         case 23 -> 4;
         case 24 -> 2;
         case 25 -> 22;
         case 26 -> 39;
         case 27 -> 6;
         case 28 -> 60;
         case 29 -> 52;
         case 30 -> 25;
         case 31 -> 41;
         case 32 -> 58;
         case 33 -> 57;
         case 34 -> 43;
         case 35 -> 7;
         case 36 -> 42;
         case 37 -> 38;
         case 38 -> 16;
         case 39 -> 36;
         case 40 -> 48;
         case 41 -> 63;
         case 42 -> 49;
         case 43 -> 9;
         case 44 -> 62;
         case 45 -> 28;
         case 46 -> 19;
         case 47 -> 37;
         case 48 -> 17;
         case 49 -> 24;
         case 50 -> 56;
         case 51 -> 23;
         case 52 -> 50;
         case 53 -> 3;
         case 54 -> 0;
         case 55 -> 51;
         case 56 -> 13;
         case 57 -> 29;
         case 58 -> 59;
         case 59 -> 31;
         case 60 -> 27;
         case 61 -> 5;
         case 62 -> 53;
         default -> 54;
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
      b[0] = "\u0014\u0018E\u001f";
      b[1] = "\u001b%F\tS9n\u0005M\u0006Bv\u0013\u001d^\u0001K?{";
      b[2] = void.class;
      c[2] = "java/lang/Void";
      b[3] = "\u0006\u0015Z\u0001";
      b[4] = boolean.class;
      c[4] = "java/lang/Boolean";
      b[5] = "`G\u0004i\u0014";
      b[6] = "}oI\u0002";
      b[7] = "\u0003^.-q\u000fv~%\"`@\u000bf6%i\tc";
      b[8] = "@fO\u0018R\u0018Ki^W3\u0016@bZ\r";
      b[9] = "\u001fl\u001c\u00187\u007f[1\u0013ZO{#i\u001c\\pwM8H\u001es\u0012\u001f0F\\*|Nd\u0004_O";
      b[10] = "Rv1O\u0003i\u000er1?\u0018\u0004Uu9G\u0018o\u000b(2Gj";
      b[11] = "fo.N\u001d6:k.>2[al&F\u00060?1-Ftb%; OEdd);>";
      b[12] = "0\u001f5;\u0006\u000eu@cxl\u000e\n\u001aovW\roB.t\u0017n";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, C0t.class.getClassLoader());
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
            var12 = b(595873992230920L, 0L);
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
            var23 = b(595873992230920L, 0L);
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
            var23 = b(595873992230920L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'u' && var8 != 165 && var8 != 255 && var8 != 220) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 225) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 239) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'u') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 165) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 255) {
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
         throw new RuntimeException("a/C0t" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
