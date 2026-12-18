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

public abstract sealed class My permits M8, Mo, Mk, MY, MW {
   private final OB S;
   private final Kw b;
   private @Nullable Runnable A;
   private static String j;
   private static final long c = odd.uU(MethodHandles.lookup().lookupClass());
   private static final Object[] e = new Object[11];
   private static final String[] f = new String[11];

   My(OB var1, Kw var2) {
      this.S = Objects.requireNonNull(var1, null);
      this.b = Objects.requireNonNull(var2, null);
   }

   public Kw P() {
      return this.b;
   }

   public void X(@Nullable Runnable var1) {
      this.A = var1;
   }

   public abstract void Z();

   void f(Object[] var1) {
      int var2 = (Integer)var1[2];
      int var4 = (Integer)var1[0];
      int var3 = (Integer)var1[1];
      long var5 = ((long)var4 << 32 | (long)var3 << 40 >>> 32 | (long)var2 << 56 >>> 56) ^ c;
      long var7 = var5 ^ 62429326476462L;
      OB var10002 = this.S;
      a<"u">(this.b, new Object[]{var7, var10002}, -5855848185383891884L, var5);
   }

   void g(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = c ^ var2;
      long var4 = var2 ^ 100936538174466L;
      String var10000 = a<"v">(2167593089712596777L, var2);
      OB var10003 = this.S;
      a<"u">(this.b, new Object[]{var4, var10003}, 2168406339335191800L, var2);
      String var6 = var10000;
      Runnable var7 = this.A;

      label20: {
         try {
            var10 = var7;
            if (var6 != null) {
               break label20;
            }

            if (var7 == null) {
               return;
            }
         } catch (Pl var8) {
            throw a<"v">(var8, 2167421973369981657L, var2);
         }

         var10 = var7;
      }

      var10.run();
   }

   public static void z(String var0) {
      j = var0;
   }

   public static String o() {
      return j;
   }

   static {
      long var0 = c ^ 110186529423556L;
      b();
      if (a<"v">(-1157773247515404589L, var0) != null) {
         a<"v">("Lji59b", -1157860200939267145L, var0);
      }
   }

   private static Pl b(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 39;
         case 1 -> 42;
         case 2 -> 34;
         case 3 -> 1;
         case 4 -> 23;
         case 5 -> 19;
         case 6 -> 62;
         case 7 -> 29;
         case 8 -> 46;
         case 9 -> 57;
         case 10 -> 8;
         case 11 -> 31;
         case 12 -> 26;
         case 13 -> 2;
         case 14 -> 48;
         case 15 -> 25;
         case 16 -> 30;
         case 17 -> 21;
         case 18 -> 10;
         case 19 -> 13;
         case 20 -> 61;
         case 21 -> 63;
         case 22 -> 52;
         case 23 -> 49;
         case 24 -> 5;
         case 25 -> 59;
         case 26 -> 27;
         case 27 -> 43;
         case 28 -> 3;
         case 29 -> 37;
         case 30 -> 38;
         case 31 -> 12;
         case 32 -> 17;
         case 33 -> 0;
         case 34 -> 47;
         case 35 -> 60;
         case 36 -> 44;
         case 37 -> 15;
         case 38 -> 4;
         case 39 -> 16;
         case 40 -> 41;
         case 41 -> 58;
         case 42 -> 33;
         case 43 -> 35;
         case 44 -> 28;
         case 45 -> 18;
         case 46 -> 20;
         case 47 -> 45;
         case 48 -> 50;
         case 49 -> 11;
         case 50 -> 9;
         case 51 -> 7;
         case 52 -> 51;
         case 53 -> 24;
         case 54 -> 6;
         case 55 -> 36;
         case 56 -> 14;
         case 57 -> 55;
         case 58 -> 56;
         case 59 -> 54;
         case 60 -> 53;
         case 61 -> 32;
         case 62 -> 40;
         default -> 22;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      e[0] = "4M\u0003G";
      e[1] = "6\u001eKeQPC>@j@\u001f\"0KaDEV";
      e[2] = void.class;
      f[2] = "java/lang/Void";
      e[3] = "wZ9\u0010";
      e[4] = "d\u00020\u0005";
      e[5] = "\u0001sX\u00069I\n|IIDQ\u0019{@\u0000";
      e[6] = "c'-\u00121fh(<]Phc#8\u0007";
      e[7] = "/h[yM\t*sTFuoq/W/\fW+}[z6V0*T?PS0k\u0005F";
      e[8] = "%'\u001e+9,\u007ff\u001b-]2\u001f\"\u0014|a{'(Mxg@&aN{$&#a\u000f*]";
      e[9] = "}\nI-p&'KL+\u0014 G\u000f\u001bbxq$OHakJ|\rS\u007f/)<^Pl\u0014";
      e[10] = "-`du%rw!asAy\u0017en\"}%/o7&{\u001e";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, My.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  e[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(484805940730270L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(484805940730270L, 0L);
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
                  e[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(484805940730270L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 206 && var8 != 'b' && var8 != 'i' && var8 != 'p') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'u') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'v') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 206) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'b') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'i') {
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
         throw new RuntimeException("a/My" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
