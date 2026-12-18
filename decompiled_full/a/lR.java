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

public record lR(f9 JJ, @Nullable String VV, boolean Gs) {
   public static final lR d;
   public static final lR S;
   public static final lR y;
   public static final lR Q;
   private static final long a = odd.qY(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[14];
   private static final String[] c = new String[14];

   public lR(f9 JJ, @Nullable String VV, boolean Gs) {
      long var4 = a ^ 133099108657886L;
      super();
      Objects.requireNonNull(JJ, null);
      if (a<"ÿ">(JJ, -6761634212536463341L, var4)) {
         if (VV == null) {
            a<"ÿ">(JJ, -6762113432554074065L, var4);
            throw new IllegalArgumentException((String)null);
         }

         a<"V">(VV, -6761508110255140424L, var4);
      } else if (VV != null) {
         a<"ÿ">(JJ, -6762113432554074065L, var4);
         Object var10003 = null;
         throw new IllegalArgumentException((String)null);
      }

      if (Gs && JJ != a<"ü">(-6762078499789018713L, var4)) {
         a<"ÿ">(JJ, -6762113432554074065L, var4);
         throw new IllegalArgumentException((String)null);
      }

      this.JJ = JJ;
      this.VV = VV;
      this.Gs = Gs;
   }

   public static lR x(String var0) {
      long var1 = a ^ 81821240480012L;
      return new lR(a<"ü">(-7351433658484731275L, var1), var0, false);
   }

   public static lR J(String var0) {
      long var1 = a ^ 61145484345811L;
      return new lR(a<"ü">(658946112254395050L, var1), var0, true);
   }

   public static lR n(String var0) {
      long var1 = a ^ 80028006150661L;
      return new lR(a<"ü">(4247434415232990699L, var1), var0, false);
   }

   public boolean q(lR var1) {
      return this.JJ == var1.JJ && Objects.equals(this.VV, var1.VV) && (!this.Gs || var1.Gs);
   }

   @Override
   public String toString() {
      long var1 = a ^ 113264569089106L;
      String var3 = this.VV == null ? a<"ÿ">(this.JJ, 3793222378671507107L, var1) : a<"ÿ">(this.JJ, 3793222378671507107L, var1) + " " + this.VV;
      return this.Gs ? var3 + "?" : var3;
   }

   static {
      long var0 = a ^ 30305737921013L;
      a();
      d = new lR(a<"ü">(-7421229472460435209L, var0), null, false);
      S = new lR(a<"ü">(-7421140584110792772L, var0), null, false);
      y = new lR(a<"ü">(-7421316579270408036L, var0), null, false);
      Q = new lR(a<"ü">(-7421392416215113152L, var0), null, false);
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
         case 0 -> 48;
         case 1 -> 63;
         case 2 -> 56;
         case 3 -> 24;
         case 4 -> 8;
         case 5 -> 29;
         case 6 -> 6;
         case 7 -> 14;
         case 8 -> 15;
         case 9 -> 62;
         case 10 -> 41;
         case 11 -> 11;
         case 12 -> 45;
         case 13 -> 10;
         case 14 -> 51;
         case 15 -> 36;
         case 16 -> 21;
         case 17 -> 7;
         case 18 -> 3;
         case 19 -> 39;
         case 20 -> 13;
         case 21 -> 34;
         case 22 -> 5;
         case 23 -> 26;
         case 24 -> 31;
         case 25 -> 32;
         case 26 -> 43;
         case 27 -> 35;
         case 28 -> 18;
         case 29 -> 53;
         case 30 -> 37;
         case 31 -> 58;
         case 32 -> 27;
         case 33 -> 28;
         case 34 -> 55;
         case 35 -> 16;
         case 36 -> 38;
         case 37 -> 30;
         case 38 -> 40;
         case 39 -> 61;
         case 40 -> 1;
         case 41 -> 23;
         case 42 -> 20;
         case 43 -> 60;
         case 44 -> 0;
         case 45 -> 47;
         case 46 -> 22;
         case 47 -> 2;
         case 48 -> 50;
         case 49 -> 54;
         case 50 -> 12;
         case 51 -> 42;
         case 52 -> 33;
         case 53 -> 4;
         case 54 -> 46;
         case 55 -> 52;
         case 56 -> 25;
         case 57 -> 57;
         case 58 -> 17;
         case 59 -> 49;
         case 60 -> 44;
         case 61 -> 59;
         case 62 -> 19;
         default -> 9;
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
      b[0] = "\u001c\"CU";
      b[1] = boolean.class;
      c[1] = "java/lang/Boolean";
      b[2] = "woP\u001c";
      b[3] = "#q:z[!(~+5&9;y\"|";
      b[4] = "\fJ\u0003D)]\u0007E\u0012\u000bHS\fN\u0016Q";
      b[5] = "WlL\"q\u0007\u000ey\u001f8J?n9\u000e3q\u0004\u000bf\u0006#5fT{\rs(\u0003\u000bs\u001d7J";
      b[6] = "9X2\n\u000e\u00062\u000ehm!69X2\n\u000e\u00062\u000eh";
      b[7] = "\u001d%/0'R\u0016suW>b\u001d%/0'R\u0016su";
      b[8] = ",^HZ\u0010v'\b\u0012=\u001bF,^HZ\u0010v'\b\u0012";
      b[9] = "Eh\u00007\u0004ON>ZP\u0019\u007fEh\u00007\u0004ON>Z";
      b[10] = "@^\u001f\\\u001f,K\bE;.\u001c@^\u001f\\\u001f,K\bE";
      b[11] = "4>v\u0017I??h,p~\u000f=26\u0016Y3<o \u001f;";
      b[12] = "\b5!\u001b&D\u0003c{|2t\u0002qgG6\u0011]yw\u0003T";
      b[13] = "6XPp\u007fB=\u000e\n\u0017Gr6XPp\u007fB=\u000e\n";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, lR.class.getClassLoader());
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
            var12 = b(325993450674266L, 0L);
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
            var23 = b(325993450674266L, 0L);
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
            var23 = b(325993450674266L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'J' && var8 != 'T' && var8 != 252 && var8 != 243) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 255) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'V') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'J') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'T') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 252) {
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
         throw new RuntimeException("a/lR" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
