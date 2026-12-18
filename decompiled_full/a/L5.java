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

public abstract class L5 implements i_ {
   public final sy E;
   private static String[] p;
   private static final long b = odd.cO(MethodHandles.lookup().lookupClass());
   private static final Object[] c = new Object[16];
   private static final String[] d = new String[16];

   public L5(sy var1) {
      long var2 = b ^ 26533414438040L;
      super();
      this.E = var1;
      a<"ù">(var1, this, -6005714938095260339L, var2);
   }

   @Override
   public long f() {
      long var1 = b ^ 127874086615778L;
      return a<"ù">(this.E, -7864400276763769871L, var1);
   }

   @Override
   public boolean K() {
      long var1 = b ^ 71910214094693L;
      return a<"ù">(this.E, -1775576301569257143L, var1);
   }

   public void h() {
      long var1 = b ^ 106028883480868L;
      a<"ù">(this.E, 4115020939788166305L, var1);
   }

   public void R() {
      long var1 = b ^ 123268639087059L;
      a<"ù">(this.E, 8209363594201350028L, var1);
   }

   public static void y(String[] var0) {
      p = var0;
   }

   public static String[] t() {
      return p;
   }

   static {
      long var0 = b ^ 92548087938585L;
      a();
      if (a<"Ú">(6207832461050547937L, var0) != null) {
         a<"Ú">(new String[4], 6207921368383510383L, var0);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 63;
         case 1 -> 2;
         case 2 -> 10;
         case 3 -> 13;
         case 4 -> 59;
         case 5 -> 28;
         case 6 -> 8;
         case 7 -> 45;
         case 8 -> 14;
         case 9 -> 11;
         case 10 -> 52;
         case 11 -> 38;
         case 12 -> 43;
         case 13 -> 16;
         case 14 -> 6;
         case 15 -> 0;
         case 16 -> 32;
         case 17 -> 41;
         case 18 -> 9;
         case 19 -> 33;
         case 20 -> 4;
         case 21 -> 26;
         case 22 -> 39;
         case 23 -> 55;
         case 24 -> 29;
         case 25 -> 24;
         case 26 -> 22;
         case 27 -> 5;
         case 28 -> 34;
         case 29 -> 31;
         case 30 -> 40;
         case 31 -> 51;
         case 32 -> 53;
         case 33 -> 19;
         case 34 -> 44;
         case 35 -> 46;
         case 36 -> 7;
         case 37 -> 49;
         case 38 -> 17;
         case 39 -> 42;
         case 40 -> 25;
         case 41 -> 27;
         case 42 -> 30;
         case 43 -> 47;
         case 44 -> 12;
         case 45 -> 23;
         case 46 -> 20;
         case 47 -> 18;
         case 48 -> 36;
         case 49 -> 48;
         case 50 -> 61;
         case 51 -> 15;
         case 52 -> 58;
         case 53 -> 56;
         case 54 -> 35;
         case 55 -> 62;
         case 56 -> 54;
         case 57 -> 3;
         case 58 -> 37;
         case 59 -> 60;
         case 60 -> 57;
         case 61 -> 21;
         case 62 -> 1;
         default -> 50;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      c[0] = "JN/U";
      c[1] = "\\m|>";
      c[2] = void.class;
      d[2] = "java/lang/Void";
      c[3] = "|:c3";
      c[4] = "\u0010|eH3\u0004e\\nG\"K\u0018D}@+\u0002p";
      c[5] = "E\u0014\u001a\u000bjs04\u0011\u0004{<M,\u0002\u0003ru%";
      c[6] = long.class;
      d[6] = "java/lang/Long";
      c[7] = boolean.class;
      d[7] = "java/lang/Boolean";
      c[8] = "\u0018x\u001b_gb\u0013w\n\u0010\u0006l\u0018|\u000eJ";
      c[9] = "^kHD\u001dkPeZ{\u001d\u0000\u00075K\u0006\u0011<Df\u0016\u0015s";
      c[10] = "l\r,^?\u001eb\u0003>a\u0012u5\u001d=\u00066\u00172^u[Q";
      c[11] = "VT\u000f$\u0004JXZ\u001d\u001b\u0003!\n]\u000e*\u0010CY@\rcj";
      c[12] = "9M\u0006eSP7C\u0014Zz;eD\u0007kGY6Y\u0004\"=";
      c[13] = "a<\u0016'\u000f,o2\u0004\u0018\u000eG=9Ms\u0003$8h\u0019\"a~c0Db\u0003-~3\r\u0018";
      c[14] = "6\u000e\u0012Q\u0003\u0002j\u0005VLgN\f[\u0013\u0016V\u000fkZ@R\u0003?5\u0000L\u001c\u001d]f\u001dOUg";
      c[15] = "Hm%w\u00159\u0014fajqxr8$0@4\u00159wt\u0015\u0004";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, L5.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(632844601762958L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(632844601762958L, 0L);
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
                  c[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(632844601762958L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 239 && var8 != 226 && var8 != 196 && var8 != 197) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 249) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 218) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 239) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 226) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 196) {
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
         throw new RuntimeException("a/L5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
