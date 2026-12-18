package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;
import org.jspecify.annotations.Nullable;

public record Fr(Ko Bz, Qj Kr, int RW, @Nullable String jD) {
   private static final int t;
   private static final long a = odd.ZY(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[18];
   private static final String[] c = new String[18];

   public Fr(Ko Bz, Qj Kr, int RW, @Nullable String jD) {
      long var5 = a ^ 129815793554986L;
      super();
      Objects.requireNonNull(Bz, null);
      Objects.requireNonNull(Kr, null);
      if (!a<"Ë">(Bz, -7945952054368578603L, var5).isInstance(Kr)) {
         String.valueOf(Bz);
         a<"Ë">(Bz, -7945952054368578603L, var5).getSimpleName();
         String.valueOf(Kr);
         throw new IllegalArgumentException((String)null);
      }

      a<"Q">(RW, -7945862491177145207L, var5);
      if (jD != null && (RW & t) == 0) {
         Object var10002 = null;
         throw new IllegalArgumentException((String)null);
      }

      this.Bz = Bz;
      this.Kr = Kr;
      this.RW = RW;
      this.jD = jD;
   }

   public Fr(Ko var1, Qj var2, int var3) {
      this(var1, var2, var3, null);
   }

   public boolean j(int var1) {
      long var2 = a ^ 103946824563512L;
      return a<"Ë">(this, var1, a<"æ">(-240404609003622789L, var2), -240520282929173123L, var2);
   }

   public boolean s(int var1, pW var2) {
      long var3 = a ^ 30077414120898L;
      if (this.jD == null) {
         return (this.RW & var1) == this.RW;
      }

      int var5 = this.RW & ~t;
      return (var5 & var1) == var5
         && ((this.RW & a<"Ë">(a<"æ">(-2715035964224837890L, var3), -2714196785435069503L, var3)) == 0 || a<"Ë">(var2, this.jD, -2714165028577631979L, var3))
         && ((this.RW & a<"Ë">(a<"æ">(-2714901559133256458L, var3), -2714196785435069503L, var3)) == 0 || a<"Ë">(var2, this.jD, -2714790461608815208L, var3));
   }

   static {
      long var0 = a ^ 82525914037166L;
      a();
      t = a<"Ë">(a<"æ">(4340926300503408786L, var0), 4339618682515576237L, var0) | a<"Ë">(a<"æ">(4341165746545140378L, var0), 4339618682515576237L, var0);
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
         case 1 -> 60;
         case 2 -> 61;
         case 3 -> 4;
         case 4 -> 33;
         case 5 -> 15;
         case 6 -> 44;
         case 7 -> 6;
         case 8 -> 55;
         case 9 -> 48;
         case 10 -> 63;
         case 11 -> 5;
         case 12 -> 18;
         case 13 -> 10;
         case 14 -> 19;
         case 15 -> 8;
         case 16 -> 39;
         case 17 -> 16;
         case 18 -> 30;
         case 19 -> 53;
         case 20 -> 36;
         case 21 -> 26;
         case 22 -> 17;
         case 23 -> 11;
         case 24 -> 43;
         case 25 -> 62;
         case 26 -> 59;
         case 27 -> 13;
         case 28 -> 51;
         case 29 -> 41;
         case 30 -> 23;
         case 31 -> 56;
         case 32 -> 27;
         case 33 -> 28;
         case 34 -> 47;
         case 35 -> 7;
         case 36 -> 14;
         case 37 -> 57;
         case 38 -> 38;
         case 39 -> 1;
         case 40 -> 2;
         case 41 -> 9;
         case 42 -> 3;
         case 43 -> 45;
         case 44 -> 46;
         case 45 -> 29;
         case 46 -> 21;
         case 47 -> 25;
         case 48 -> 12;
         case 49 -> 40;
         case 50 -> 37;
         case 51 -> 34;
         case 52 -> 42;
         case 53 -> 0;
         case 54 -> 32;
         case 55 -> 22;
         case 56 -> 24;
         case 57 -> 50;
         case 58 -> 31;
         case 59 -> 52;
         case 60 -> 49;
         case 61 -> 54;
         case 62 -> 58;
         default -> 35;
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
      b[0] = "\u001bA-5";
      b[1] = int.class;
      c[1] = "java/lang/Integer";
      b[2] = "Q[g\u001e";
      b[3] = "\u0015Lp<,\u000f\u001eCasA\u000f\u001e^u";
      b[4] = ",|t-";
      b[5] = "7.~7N#<!ox3;/&f1";
      b[6] = boolean.class;
      c[6] = "java/lang/Boolean";
      b[7] = "C\u0005n\u007f";
      b[8] = "c'q\u001c\n\u001fh(`Sk\u0011c#d\t";
      b[9] = "tP-\u007fdD\"\u0010&;\rDN\u001b& 1]r^r|r'r@?9v\\#[?;\r";
      b[10] = "\u001dE\u0015\u0018\u0004XZ\u0001UJ}[ \u0007S\u001d\u0018]O\u0005U\t}\u001aP\u0014\u0010\u001f\u001eL\u0010\u001fTvA@]\u0007Q\r\u0010[]\u0005*";
      b[11] = "o\u0000M6d[9@Fr\rbUJRc7Q6\u001c\u0012hs";
      b[12] = " )i\u0002_\u001cv7'f$- )i\u0002_\u001cv7'";
      b[13] = "F5Du^%\u0001'K.b6\u007ft\u0010v\u00058\u00063G-\u001eZ";
      b[14] = "LZe%U\"\u001aD+A\f\u0013YS?$\u0010|[U+A\u0011jNO).\u0013lZ*";
      b[15] = "\u0000c\u000f<+<V}AXc\r\u0000c\u000f<+<V}A";
      b[16] = "p\u0006AF\u0010T&FJ\u0002yeJMJ\u0019EMv\b\u001eE\u00067v\u0016S\u0000\u0002L'\rS\u0002y";
      b[17] = "%<sc\u0005Ks\"=\u0007lz05)b@\u001523=\u0007";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, Fr.class.getClassLoader());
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
            var12 = b(582012981715604L, 0L);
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
            var23 = b(582012981715604L, 0L);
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
            var23 = b(582012981715604L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 't' && var8 != 'e' && var8 != 230 && var8 != 255) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 203) {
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
            if (var8 == 't') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'e') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 230) {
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
         throw new RuntimeException("a/Fr" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
