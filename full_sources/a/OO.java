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

public abstract class OO extends OB {
   public final MW<@Nullable Kb> FL = new MW<>(this, null, Kw.H);
   private @Nullable ZE FQ;
   private @Nullable f Ft;
   private static final long ab = odd.SG(MethodHandles.lookup().lookupClass());
   private static final Object[] sb = new Object[7];
   private static final String[] tb = new String[7];

   protected final @Nullable ZE v() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/OO.ab J
      // 03: ldc2_w 96825847261809
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 7808845579883032226
      // 0b: lload 1
      // 0c: invokedynamic ú (JJ)[I bsm=a/OO.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: invokevirtual a/OO.q ()La/f;
      // 15: astore 4
      // 17: astore 3
      // 18: aload 4
      // 1a: aload 3
      // 1b: ifnonnull 30
      // 1e: ifnull 36
      // 21: goto 2e
      // 24: ldc2_w 7808779438739248519
      // 27: lload 1
      // 28: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/OO.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: athrow
      // 2e: aload 4
      // 30: invokevirtual a/f.E ()Z
      // 33: ifeq 42
      // 36: aconst_null
      // 37: areturn
      // 38: ldc2_w 7808779438739248519
      // 3b: lload 1
      // 3c: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/OO.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: aload 0
      // 43: aload 3
      // 44: ifnonnull a5
      // 47: getfield a/OO.FQ La/ZE;
      // 4a: ifnull 81
      // 4d: goto 5a
      // 50: ldc2_w 7808779438739248519
      // 53: lload 1
      // 54: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/OO.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: aload 0
      // 5b: aload 3
      // 5c: ifnonnull ad
      // 5f: goto 6c
      // 62: ldc2_w 7808779438739248519
      // 65: lload 1
      // 66: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/OO.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: getfield a/OO.Ft La/f;
      // 6f: aload 4
      // 71: if_acmpeq ac
      // 74: goto 81
      // 77: ldc2_w 7808779438739248519
      // 7a: lload 1
      // 7b: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/OO.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: athrow
      // 81: aload 0
      // 82: new a/ZE
      // 85: dup
      // 86: aload 4
      // 88: invokevirtual a/f.p ()La/A1;
      // 8b: invokespecial a/ZE.<init> (La/A1;)V
      // 8e: putfield a/OO.FQ La/ZE;
      // 91: aload 0
      // 92: aload 4
      // 94: putfield a/OO.Ft La/f;
      // 97: aload 0
      // 98: goto a5
      // 9b: ldc2_w 7808779438739248519
      // 9e: lload 1
      // 9f: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/OO.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: athrow
      // a5: aload 0
      // a6: getfield a/OO.FQ La/ZE;
      // a9: invokevirtual a/OO.j (La/ZE;)V
      // ac: aload 0
      // ad: getfield a/OO.FQ La/ZE;
      // b0: areturn
      // try (11 -> 15): 16 a/Pl
      // try (21 -> 25): 25 a/Pl
      // try (29 -> 34): 35 a/Pl
      // try (32 -> 42): 43 a/Pl
      // try (39 -> 50): 51 a/Pl
      // try (47 -> 66): 67 a/Pl
   }

   protected void j(ZE var1) {
   }

   static {
      c();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (tb[var4] != null) {
         return var4;
      }

      Object var5 = sb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 51;
         case 1 -> 50;
         case 2 -> 60;
         case 3 -> 0;
         case 4 -> 41;
         case 5 -> 52;
         case 6 -> 35;
         case 7 -> 37;
         case 8 -> 3;
         case 9 -> 42;
         case 10 -> 15;
         case 11 -> 17;
         case 12 -> 40;
         case 13 -> 6;
         case 14 -> 38;
         case 15 -> 24;
         case 16 -> 10;
         case 17 -> 48;
         case 18 -> 5;
         case 19 -> 55;
         case 20 -> 33;
         case 21 -> 56;
         case 22 -> 49;
         case 23 -> 7;
         case 24 -> 53;
         case 25 -> 46;
         case 26 -> 13;
         case 27 -> 21;
         case 28 -> 57;
         case 29 -> 18;
         case 30 -> 62;
         case 31 -> 2;
         case 32 -> 26;
         case 33 -> 19;
         case 34 -> 4;
         case 35 -> 23;
         case 36 -> 34;
         case 37 -> 44;
         case 38 -> 31;
         case 39 -> 16;
         case 40 -> 8;
         case 41 -> 43;
         case 42 -> 1;
         case 43 -> 27;
         case 44 -> 29;
         case 45 -> 11;
         case 46 -> 58;
         case 47 -> 63;
         case 48 -> 32;
         case 49 -> 30;
         case 50 -> 59;
         case 51 -> 22;
         case 52 -> 54;
         case 53 -> 25;
         case 54 -> 61;
         case 55 -> 12;
         case 56 -> 47;
         case 57 -> 14;
         case 58 -> 39;
         case 59 -> 28;
         case 60 -> 20;
         case 61 -> 9;
         case 62 -> 45;
         default -> 36;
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

      tb[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      sb[0] = "eGwW";
      sb[1] = "9D\u000ba";
      sb[2] = "2u'L";
      sb[3] = "yo";
      sb[4] = "\u0018\u0001,]aR\u0013\u000e=\u0012\u0000\\\u0018\u00059H";
      sb[5] = "knmL(+oz?+?K4*+T<2b(kGVr0m.A/$2-=+";
      sb[6] = "&Q\"W\n\u0003c[n\u001du\u0001\u001f\u001b<N\r\u0011mE#U\u0007}";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = sb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(tb[var4], false, OO.class.getClassLoader());
            sb[var4] = var5;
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
      Object var5 = sb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = tb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            sb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  sb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(335147041373158L, 0L);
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
      Object var5 = sb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = tb[var4];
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
            sb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(335147041373158L, 0L);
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
                  sb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(335147041373158L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 251 && var8 != 164 && var8 != 212 && var8 != 214) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)sb[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 163) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 250) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)sb[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 251) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 164) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 212) {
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

   private static CallSite f(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/OO" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
