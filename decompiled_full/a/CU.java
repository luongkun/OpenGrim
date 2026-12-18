package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Locale;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.function.Predicate;

public enum CU implements Predicate<iq> {
   h,
   G,
   V;

   public static final CU[] U = values();
   private static final CU[] W = T(new Object[0]);
   private static final long a = odd.yb(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   public boolean U() {
      try {
         if (this == G) {
            return true;
         }
      } catch (MatchException var1) {
         throw a(var1);
      }

      return false;
   }

   public boolean y() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CU.a J
      // 03: ldc2_w 100524619677403
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -1461066382510545154
      // 0b: lload 1
      // 0c: invokedynamic ã (JJ)[La/AY; bsm=a/CU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 38
      // 17: getstatic a/CU.h La/CU;
      // 1a: if_acmpeq 3e
      // 1d: goto 2a
      // 20: ldc2_w -1460899431811343525
      // 23: lload 1
      // 24: invokedynamic ã (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: goto 38
      // 2e: ldc2_w -1460899431811343525
      // 31: lload 1
      // 32: invokedynamic ã (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: getstatic a/CU.V La/CU;
      // 3b: if_acmpne 4c
      // 3e: bipush 1
      // 3f: goto 4d
      // 42: ldc2_w -1460899431811343525
      // 45: lload 1
      // 46: invokedynamic ã (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: bipush 0
      // 4d: ireturn
      // try (8 -> 13): 14 java/lang/MatchException
      // try (11 -> 19): 20 java/lang/MatchException
      // try (24 -> 28): 28 java/lang/MatchException
   }

   public int M(int var1, int var2, int var3) {
      try {
         switch (this) {
            case h:
               return var1;
            case G:
               return var2;
            case V:
               return var3;
            default:
               throw new MatchException(null, null);
         }
      } catch (MatchException var4) {
         throw a(var4);
      }
   }

   public double T(double var1, double var3, double var5) {
      try {
         switch (this) {
            case h:
               return var1;
            case G:
               return var3;
            case V:
               return var5;
            default:
               throw new MatchException(null, null);
         }
      } catch (MatchException var7) {
         throw a(var7);
      }
   }

   public Ca S() {
      try {
         if (this == G) {
            return Ca.U;
         }
      } catch (MatchException var1) {
         throw a(var1);
      }

      return Ca.w;
   }

   public boolean V(iq var1) {
      long var2 = a ^ 44488962050059L;
      AY[] var4 = a<"ã">(6730995535392084014L, var2);

      iq var10000;
      label27: {
         try {
            var10000 = var1;
            if (var4 != null) {
               break label27;
            }

            if (var1 == null) {
               return false;
            }
         } catch (MatchException var6) {
            throw a<"ã">(var6, 6731092192437742987L, var2);
         }

         var10000 = var1;
      }

      try {
         if (var10000.Q() == this) {
            return true;
         }
      } catch (MatchException var5) {
         throw a<"ã">(var5, 6731092192437742987L, var2);
      }

      return false;
   }

   @Override
   public String toString() {
      return this.name().toLowerCase(Locale.ROOT);
   }

   private static CU[] T(Object[] var0) {
      return new CU[]{h, G, V};
   }

   static {
      a();
   }

   private static MatchException a(MatchException var0) {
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
         case 0 -> 56;
         case 1 -> 37;
         case 2 -> 10;
         case 3 -> 5;
         case 4 -> 41;
         case 5 -> 50;
         case 6 -> 7;
         case 7 -> 47;
         case 8 -> 45;
         case 9 -> 25;
         case 10 -> 32;
         case 11 -> 53;
         case 12 -> 58;
         case 13 -> 3;
         case 14 -> 36;
         case 15 -> 61;
         case 16 -> 13;
         case 17 -> 49;
         case 18 -> 30;
         case 19 -> 43;
         case 20 -> 29;
         case 21 -> 34;
         case 22 -> 26;
         case 23 -> 1;
         case 24 -> 11;
         case 25 -> 52;
         case 26 -> 44;
         case 27 -> 48;
         case 28 -> 27;
         case 29 -> 40;
         case 30 -> 23;
         case 31 -> 12;
         case 32 -> 31;
         case 33 -> 42;
         case 34 -> 38;
         case 35 -> 18;
         case 36 -> 2;
         case 37 -> 15;
         case 38 -> 0;
         case 39 -> 60;
         case 40 -> 28;
         case 41 -> 59;
         case 42 -> 17;
         case 43 -> 14;
         case 44 -> 8;
         case 45 -> 51;
         case 46 -> 63;
         case 47 -> 20;
         case 48 -> 39;
         case 49 -> 19;
         case 50 -> 33;
         case 51 -> 55;
         case 52 -> 24;
         case 53 -> 22;
         case 54 -> 46;
         case 55 -> 6;
         case 56 -> 54;
         case 57 -> 35;
         case 58 -> 57;
         case 59 -> 16;
         case 60 -> 62;
         case 61 -> 21;
         case 62 -> 9;
         default -> 4;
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
      b[0] = "qaJh";
      b[1] = "5A4eI{U";
      b[2] = "^0Sz";
      b[3] = "C\"L:8gH-]u[j] R\u001enhL3N2ye";
      b[4] = "\u0005\u0010l\u001e[\u001d\u000e\u001f}Q:\u0013\u0005\u0014y\u000b";
      b[5] = "X\u000fZ\u0010Zz\f\u0000A}\u001c\u001e\u001d@Z\u0019\u000ey\u0013^\u0010}";
      b[6] = "_`X\u0014E\u0001\fjO\u001e?Xe`\u0000\u0001\u0000N\u0003k\\@\u00001_kO@@WT7\u000e@?";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, CU.class.getClassLoader());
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
            var12 = b(317629624160542L, 0L);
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
            var23 = b(317629624160542L, 0L);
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
            var23 = b(317629624160542L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'P' && var8 != 206 && var8 != 248 && var8 != 'o') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 234) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 227) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'P') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 206) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 248) {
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
         throw new RuntimeException("a/CU" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
