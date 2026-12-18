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
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class _q extends _A<Kb> {
   public static final _q K;
   private static final long a = odd.in(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final Object[] c = new Object[20];
   private static final String[] d = new String[20];

   private _q(long var1) {
      var1 = a ^ var1;
      super(new QR(b, List.of(), List.of()), Kb.class);
   }

   @Override
   public List<_A<?>> y() {
      return List.of();
   }

   public boolean t(Kb var1, int var2) {
      long var3 = a ^ 129419572624470L;
      throw a<"g">(this, var2, a<"þ">(-8022925181788093341L, var3), -8023075732425426608L, var3);
   }

   public int j(Kb var1, int var2) {
      long var3 = a ^ 63595623137372L;
      throw a<"g">(this, var2, a<"þ">(7828368769613991256L, var3), 7827822688480019802L, var3);
   }

   public float l(Kb var1, int var2) {
      long var3 = a ^ 13088963623294L;
      throw a<"g">(this, var2, a<"þ">(6161230919255612104L, var3), 6160978657920187512L, var3);
   }

   public CharSequence k(Kb var1, int var2) {
      long var3 = a ^ 107314577330444L;
      throw a<"g">(this, var2, a<"þ">(9075523561154301852L, var3), 9075416323019527178L, var3);
   }

   public Object d(Kb var1, int var2) {
      long var3 = a ^ 18973289183525L;
      throw a<"g">(this, var2, a<"þ">(-3036041671836657345L, var3), -3036785332500038621L, var3);
   }

   static {
      long var3 = a ^ 67945397986011L;
      long var5 = var3 ^ 87942710673123L;
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var3 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var3 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var2 = var0.doFinal("\u008aÀæQÅ\u0093\u0010\u000f\u008dÙ¼¸ZÙ\u001d°".getBytes("ISO-8859-1"));
      String var7 = a(var2).intern();
      byte var10001 = -1;
      b = var7;
      K = new _q(var5);
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static int e(long var0, long var2) {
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
         case 0 -> 19;
         case 1 -> 31;
         case 2 -> 17;
         case 3 -> 29;
         case 4 -> 14;
         case 5 -> 10;
         case 6 -> 2;
         case 7 -> 22;
         case 8 -> 12;
         case 9 -> 21;
         case 10 -> 18;
         case 11 -> 54;
         case 12 -> 9;
         case 13 -> 8;
         case 14 -> 0;
         case 15 -> 41;
         case 16 -> 33;
         case 17 -> 40;
         case 18 -> 28;
         case 19 -> 15;
         case 20 -> 60;
         case 21 -> 57;
         case 22 -> 4;
         case 23 -> 43;
         case 24 -> 3;
         case 25 -> 59;
         case 26 -> 44;
         case 27 -> 42;
         case 28 -> 25;
         case 29 -> 61;
         case 30 -> 34;
         case 31 -> 24;
         case 32 -> 1;
         case 33 -> 38;
         case 34 -> 23;
         case 35 -> 55;
         case 36 -> 45;
         case 37 -> 46;
         case 38 -> 50;
         case 39 -> 56;
         case 40 -> 7;
         case 41 -> 62;
         case 42 -> 52;
         case 43 -> 37;
         case 44 -> 48;
         case 45 -> 27;
         case 46 -> 5;
         case 47 -> 36;
         case 48 -> 39;
         case 49 -> 49;
         case 50 -> 53;
         case 51 -> 16;
         case 52 -> 13;
         case 53 -> 47;
         case 54 -> 20;
         case 55 -> 58;
         case 56 -> 51;
         case 57 -> 63;
         case 58 -> 11;
         case 59 -> 6;
         case 60 -> 26;
         case 61 -> 30;
         case 62 -> 32;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      c[0] = "C<Ud";
      c[1] = "\u000b\u00132\u0006";
      c[2] = int.class;
      d[2] = "java/lang/Integer";
      c[3] = "dd\rXm\u0006ok\u001c\u0017\u0000\u0002ow(\\2\u001fkk\u0018\\";
      c[4] = float.class;
      d[4] = "java/lang/Float";
      c[5] = "\u001f\u001a\\Z";
      c[6] = "w}\u0003\u0005KX|r\u0012J7Ash\u001c\t\u0000qe\u007f\u0010\u0014\u0011]rr";
      c[7] = boolean.class;
      d[7] = "java/lang/Boolean";
      c[8] = "2\nI@p89\u0005X\u000f\u001162\u000e\\U";
      c[9] = "[F\u0003\u001dX,\u0006VE|\\VXIFB@6\b\u0011\u0013\u0016?m\u001d\u0012\u0017\u0002[&\u0005\u0010@|\u00035\u001d\u0010F\u0003U?\u0000Dx";
      c[10] = "ac8DI+*{:\u00137\u0012Z${\u0014X1>oc\u0016\u000f";
      c[11] = "\u0015'\u001b+\u0019c^?\u0019|g~.`X{\byJ+@y_";
      c[12] = "ddh\u001aYp9t.{B\n.1xE@02e.{\u0007n`1l\u001bW65e\u0013FUc8io\nQta\u000f";
      c[13] = "~6:)\u0002L5.8~|GEqyy\u0013V!:a{D";
      c[14] = "8'\u0010qH\u001fs?\u0012&68\u0003`S!Y\u0005g+K#\u000e";
      c[15] = "=i/p7\u001a`yi\u00113`w<?/.Zkhi\u0011i\u00049<+q9\\lhT+1\u0019:~m\u007f6Yw\u0002";
      c[16] = "VM@o*+\u000b]\u0006\u000e)Q\u001c\u0018P03k\u0000L\u0006\u000et5R\u0018Dn$m\u0007L;4<*\u0003\u0017Tc'*\u000b&";
      c[17] = "5{Q\nLzhk\u0017kG\u0000\u007f.AUU:cz\u0017k\u0012d1.U\u000bB<dz*VQ9b}L\u0007\u0014b1\u0010";
      c[18] = "y55J\u001fZ2-7\u001datBrv\u001a\u000e@&9n\u0018Y";
      c[19] = "-)\u001dJyxp9[+|\u0002g|\r\u0015`8{([+'f)|\u0019Kw>|(f\u0012z<)=\u0006B\"i}B";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, _q.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(584079475734114L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(584079475734114L, 0L);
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
            var23 = f(584079475734114L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 's' && var8 != 'K' && var8 != 254 && var8 != 231) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'g') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 243) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 's') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'K') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 254) {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/_q" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
