package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;

public abstract class PC<M> {
   private final ma z;
   private final Class<M> n;
   private static AY[] m;
   private static final long d = odd.YT(MethodHandles.lookup().lookupClass());
   private static final Object[] j = new Object[13];
   private static final String[] t = new String[13];

   protected PC(ma var1, Class<M> var2) {
      this.z = Objects.requireNonNull(var1, null);
      this.n = Objects.requireNonNull(var2, null);
   }

   public ma E() {
      return this.z;
   }

   public Class<M> r() {
      return this.n;
   }

   public abstract List<_A<?>> s();

   public abstract HQ s(M var1, int var2);

   public abstract void U(M var1, int var2, DA var3);

   public Object H(M var1, int var2) {
      long var3 = d ^ 13293284007206L;
      throw c<"ò">(this, var2, 605037587878673126L, var3);
   }

   protected IndexOutOfBoundsException P(int var1) {
      long var2 = d ^ 72535791678588L;
      c<"ò">(this.z, 2395748690916868307L, var2);
      return new IndexOutOfBoundsException(null);
   }

   protected IndexOutOfBoundsException b(int var1) {
      long var2 = d ^ 13652755803564L;
      c<"ò">(this.z, 8714224691881269507L, var2);
      return new IndexOutOfBoundsException(null);
   }

   protected IndexOutOfBoundsException F(int var1) {
      long var2 = d ^ 43273871645885L;
      c<"ò">(this.z, -3891657504772134894L, var2);
      return new IndexOutOfBoundsException(null);
   }

   public static void T(AY[] var0) {
      m = var0;
   }

   public static AY[] L() {
      return m;
   }

   static {
      long var0 = d ^ 50851366936200L;
      a();
      if (c<"Ê">(849991387544103453L, var0) != null) {
         c<"Ê">(new AY[5], 849624267216813187L, var0);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (t[var4] != null) {
         return var4;
      }

      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 9;
         case 1 -> 13;
         case 2 -> 22;
         case 3 -> 54;
         case 4 -> 32;
         case 5 -> 0;
         case 6 -> 56;
         case 7 -> 40;
         case 8 -> 61;
         case 9 -> 46;
         case 10 -> 28;
         case 11 -> 1;
         case 12 -> 53;
         case 13 -> 39;
         case 14 -> 50;
         case 15 -> 19;
         case 16 -> 29;
         case 17 -> 59;
         case 18 -> 30;
         case 19 -> 42;
         case 20 -> 26;
         case 21 -> 55;
         case 22 -> 45;
         case 23 -> 24;
         case 24 -> 7;
         case 25 -> 17;
         case 26 -> 38;
         case 27 -> 62;
         case 28 -> 16;
         case 29 -> 21;
         case 30 -> 25;
         case 31 -> 23;
         case 32 -> 58;
         case 33 -> 35;
         case 34 -> 48;
         case 35 -> 49;
         case 36 -> 47;
         case 37 -> 11;
         case 38 -> 57;
         case 39 -> 15;
         case 40 -> 33;
         case 41 -> 44;
         case 42 -> 27;
         case 43 -> 4;
         case 44 -> 52;
         case 45 -> 2;
         case 46 -> 12;
         case 47 -> 63;
         case 48 -> 5;
         case 49 -> 6;
         case 50 -> 34;
         case 51 -> 60;
         case 52 -> 14;
         case 53 -> 18;
         case 54 -> 51;
         case 55 -> 36;
         case 56 -> 3;
         case 57 -> 37;
         case 58 -> 43;
         case 59 -> 10;
         case 60 -> 8;
         case 61 -> 41;
         case 62 -> 31;
         default -> 20;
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

      t[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      j[0] = "/w\\\r";
      j[1] = "?X\u00195-}4W\bzPe'P\u00013";
      j[2] = "\u001b}>>";
      j[3] = "\u000e\u0004ZTv\u001cn";
      j[4] = void.class;
      t[4] = "java/lang/Void";
      j[5] = "jZu|\u0014\u0013\n";
      j[6] = int.class;
      t[6] = "java/lang/Integer";
      j[7] = ")j\u0004\u000f\u000e~\"e\u0015@i|'n\n!Uf\fm0\u0001U|'x7\u0016Cw3\u007f\u001b\u0001N";
      j[8] = "\u00117\u0017pm\u001c\u001a8\u0006?\f\u0012\u00113\u0002e";
      j[9] = ".\u0005\u0001BZ)a\u0019\u0015#c(\u001fR\u0004\u001f\u0005:m\tS\u001a\u0004U";
      j[10] = "Wk-y`\u001b\u001fw89\u001fdn.n+!Z\u000e#d;} ";
      j[11] = "v\u0011*F(H>\r?\u0006W+OT9\u001bl\u0013u\u000f>\u001e+sr\u00035\t3\u0018\u007f\u0001i\u0014W";
      j[12] = "\u0016\"DXA!^>Q\u0018>F/g\u0007\n\u0000`Oj\r\u001a\\\u001a\u0015'^\u0015X!\u0012g\u0002\u001e>";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(t[var4], false, PC.class.getClassLoader());
            j[var4] = var5;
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = t[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            j[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  j[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(607751557050252L, 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = t[var4];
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
            j[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(607751557050252L, 0L);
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
                  j[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(607751557050252L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'h' && var8 != 223 && var8 != 197 && var8 != 196) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)j[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 242) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 202) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)j[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'h') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 223) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 197) {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/PC" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
