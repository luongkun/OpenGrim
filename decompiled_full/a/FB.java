package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.Set;
import java.util.AbstractMap.SimpleImmutableEntry;

public class FB {
   private final CFt b;
   private final Set<Ie> c;
   private final int B;
   private static final long a = odd.gR(MethodHandles.lookup().lookupClass());
   private static final Object[] d = new Object[13];
   private static final String[] e = new String[13];

   private FB(CFt var1, Set<Ie> var2, int var3) {
      this.b = var1;
      this.c = var2;
      this.B = var3;
   }

   static FB q(Object[] var0) {
      CPD var3 = (CPD)var0[1];
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      int var4 = (int)((var1 ^ 104517685315886L) >>> 32);
      int var5 = (int)((var1 ^ 104517685315886L) << 32 >>> 32);
      long var6 = var1 ^ 23549912702421L;
      aK var8 = new aK(var4, var5);
      a<"b">(var8, new Object[]{var3, var6}, 8850294416366314227L, var1);
      return new FB(
         new CFt(a<"Å">(var8, 8850518825931674132L, var1), a<"Å">(var8, 8850396936069224423L, var1)),
         Collections.unmodifiableSet(a<"Å">(var8, 8850269452371299715L, var1)),
         a<"Å">(var8, 8850149074805371405L, var1)
      );
   }

   CFt X(Object[] var1) {
      return this.b;
   }

   Set p(Object[] var1) {
      return this.c;
   }

   int C(Object[] var1) {
      return this.B;
   }

   static {
      a();
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (e[var4] != null) {
         return var4;
      }

      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 6;
         case 1 -> 55;
         case 2 -> 2;
         case 3 -> 43;
         case 4 -> 32;
         case 5 -> 62;
         case 6 -> 42;
         case 7 -> 21;
         case 8 -> 23;
         case 9 -> 20;
         case 10 -> 29;
         case 11 -> 10;
         case 12 -> 4;
         case 13 -> 11;
         case 14 -> 16;
         case 15 -> 63;
         case 16 -> 27;
         case 17 -> 46;
         case 18 -> 7;
         case 19 -> 17;
         case 20 -> 36;
         case 21 -> 9;
         case 22 -> 60;
         case 23 -> 33;
         case 24 -> 52;
         case 25 -> 8;
         case 26 -> 18;
         case 27 -> 31;
         case 28 -> 1;
         case 29 -> 34;
         case 30 -> 53;
         case 31 -> 15;
         case 32 -> 14;
         case 33 -> 51;
         case 34 -> 54;
         case 35 -> 5;
         case 36 -> 50;
         case 37 -> 61;
         case 38 -> 57;
         case 39 -> 59;
         case 40 -> 28;
         case 41 -> 25;
         case 42 -> 0;
         case 43 -> 22;
         case 44 -> 26;
         case 45 -> 39;
         case 46 -> 49;
         case 47 -> 38;
         case 48 -> 12;
         case 49 -> 56;
         case 50 -> 35;
         case 51 -> 47;
         case 52 -> 44;
         case 53 -> 48;
         case 54 -> 37;
         case 55 -> 30;
         case 56 -> 45;
         case 57 -> 58;
         case 58 -> 13;
         case 59 -> 19;
         case 60 -> 41;
         case 61 -> 24;
         case 62 -> 3;
         default -> 40;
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

      e[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      d[0] = "8-9v";
      d[1] = "ml;\u001bt|sd!T\u001fgr`\u001e\u001f.";
      d[2] = int.class;
      e[2] = "java/lang/Integer";
      d[3] = "\u000fbNoKn\u0011jT 6~\u0011";
      d[4] = "5H\u0011<&N@h\u001a37\u0001!f\u001183[U";
      d[5] = void.class;
      e[5] = "java/lang/Void";
      d[6] = "S#\tq9NM+\u0013>ZZI";
      d[7] = "g1\u001a6-\u0013l>\u000byL\u001dg5\u000f#";
      d[8] = "\u0011b\u0011\u0003^g\u00135\u0003oi\u001dF2^\u0016R&\u0014i\\R";
      d[9] = "8\r+\u0007g':Z9kJ]o\u0001)\b00hVh\u0001";
      d[10] = "ClE\u0011\"[A;W}\u0007!\u0017~[\u00196HJ7XF";
      d[11] = "Y/\u00114m\u0004[x\u0003XF~\f.\u001d4o\u0013U\u007f\fc\u000bEG{_gbA\u000f4YX";
      d[12] = "\u0002VHL(K\u0000\u0001Z \"1PG\u0001^)O\u0002B\u0006A";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4], false, FB.class.getClassLoader());
            d[var4] = var5;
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = e[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            d[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  d[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(520718919865380L, 0L);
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = e[var4];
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
            d[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(520718919865380L, 0L);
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
                  d[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(520718919865380L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 197 && var8 != 220 && var8 != 245 && var8 != 239) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'b') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 235) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 197) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 220) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 245) {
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
         throw new RuntimeException("a/FB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
