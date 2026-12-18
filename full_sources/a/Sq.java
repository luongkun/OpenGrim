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

public class Sq extends _A<S4> {
   public static final Sq D;
   private static final long a = odd.AM(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final Object[] c = new Object[20];
   private static final String[] d = new String[20];

   private Sq(long var1) {
      var1 = a ^ var1;
      super(new QR(b, List.of(), List.of()), S4.class);
   }

   @Override
   public List<_A<?>> y() {
      return List.of();
   }

   public boolean r(S4 var1, int var2) {
      long var3 = a ^ 48532497344587L;
      throw a<"S">(this, var2, a<"þ">(5625640741171127488L, var3), 5625781898135601319L, var3);
   }

   public int Y(S4 var1, int var2) {
      long var3 = a ^ 62405486123269L;
      throw a<"S">(this, var2, a<"þ">(-46318441125836639L, var3), -45917571250867735L, var3);
   }

   public float U(S4 var1, int var2) {
      long var3 = a ^ 126761498760641L;
      throw a<"S">(this, var2, a<"þ">(3719806939736016837L, var3), 3717886136919227693L, var3);
   }

   public CharSequence C(S4 var1, int var2) {
      long var3 = a ^ 101498110974998L;
      throw a<"S">(this, var2, a<"þ">(8813170620047596671L, var3), 8813468296879289594L, var3);
   }

   public Object Q(S4 var1, int var2) {
      long var3 = a ^ 12898400194300L;
      throw a<"S">(this, var2, a<"þ">(2928080839646391210L, var3), 2929008045914482192L, var3);
   }

   static {
      long var3 = a ^ 134472164293156L;
      long var5 = var3 ^ 119126767151915L;
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var3 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var3 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var2 = var0.doFinal("jÃ'\bÁ¶\rnüAÊò?\u0017¹a".getBytes("ISO-8859-1"));
      String var7 = a(var2).intern();
      byte var10001 = -1;
      b = var7;
      D = new Sq(var5);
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
         case 0 -> 45;
         case 1 -> 57;
         case 2 -> 33;
         case 3 -> 35;
         case 4 -> 39;
         case 5 -> 58;
         case 6 -> 47;
         case 7 -> 52;
         case 8 -> 20;
         case 9 -> 14;
         case 10 -> 21;
         case 11 -> 22;
         case 12 -> 31;
         case 13 -> 3;
         case 14 -> 2;
         case 15 -> 37;
         case 16 -> 61;
         case 17 -> 60;
         case 18 -> 24;
         case 19 -> 23;
         case 20 -> 1;
         case 21 -> 49;
         case 22 -> 11;
         case 23 -> 38;
         case 24 -> 6;
         case 25 -> 40;
         case 26 -> 16;
         case 27 -> 13;
         case 28 -> 59;
         case 29 -> 34;
         case 30 -> 7;
         case 31 -> 54;
         case 32 -> 28;
         case 33 -> 51;
         case 34 -> 0;
         case 35 -> 55;
         case 36 -> 19;
         case 37 -> 17;
         case 38 -> 56;
         case 39 -> 44;
         case 40 -> 41;
         case 41 -> 48;
         case 42 -> 25;
         case 43 -> 4;
         case 44 -> 5;
         case 45 -> 43;
         case 46 -> 46;
         case 47 -> 9;
         case 48 -> 26;
         case 49 -> 62;
         case 50 -> 36;
         case 51 -> 15;
         case 52 -> 50;
         case 53 -> 29;
         case 54 -> 42;
         case 55 -> 18;
         case 56 -> 12;
         case 57 -> 32;
         case 58 -> 27;
         case 59 -> 30;
         case 60 -> 53;
         case 61 -> 8;
         case 62 -> 63;
         default -> 10;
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
      c[0] = "\u0014r\u0006Q";
      c[1] = "T6j#";
      c[2] = int.class;
      d[2] = "java/lang/Integer";
      c[3] = "\u0012;\u001dqJr\u00194\f>+|\u0012?\bd";
      c[4] = "R3\u0011`";
      c[5] = "Y6 3\u000e\nR91|r\u0013]#??E#K43\"T\u000f\\9";
      c[6] = "UE$Z\u0000\u0019^J5\u0015m\u001d^V\u0001^_\u0000ZJ1^";
      c[7] = boolean.class;
      d[7] = "java/lang/Boolean";
      c[8] = float.class;
      d[8] = "java/lang/Float";
      c[9] = "|<x\u001fx<s<8 \u001c\\/=a\u0018|$(({FAei<cJz>v#d \u007fe\u007f1:M:={n\u0007";
      c[10] = "S\u0010\u0012\u0000\u0005q\u0001\u001bV_;Oh\u001a_\u0012U,\u000bHTV\n";
      c[11] = "rKO\u007f2t}K\u000f@R\u0014!JVx6l&_L&\u000b-gKT*0vxTS@1m(T]+e{fM0";
      c[12] = "p_0te$\"Tt+[>KU}f5y(\u0007v\"j";
      c[13] = ")\u0002{\"|p&\u0002;\u001d?\u0010z\u0003b%xh}\u0016x{E)<\u0002`w~r#\u001dg\u001dx\u007f?W;$'k\u007fW\u0004";
      c[14] = "A2\t8^`N2I\u0007\u0004\u0000\u0012 \u001bc\r;I?\u0004dg;\u001a#\u00189\u0004i\u0011gG\u0007[;\u001a4Oz\\qO'v";
      c[15] = "#3\u0002\u000f\u0001\u0000,3B0s`p2\u001b\b\u0005\u0018w'\u0001V8Y63\u0019Z\u0003\u0002),\u001e0\u0004\n2n\u0000WB\u0010*5}";
      c[16] = "Ygjg\u0003/\u000bl.8=\u000fbm'uSr\u0001?,1\f";
      c[17] = "\u0007\\\u0010T\u001aIUWT\u000b$E<V]FJ\u0014_\u0004V\u0002\u0015";
      c[18] = "\u000bquk\u000e\u0006\u0004q5TffXpll\n\u001e_ev27_\u001eqn>\f\u0004\u0001niT\u000e\u0019\fx`oU\u0006\u0013\u007f\n";
      c[19] = "\u0003d\u0011ZHoQoU\u0005vF8n\\H\u00182[<W\fG";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, Sq.class.getClassLoader());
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
            var12 = f(277172739028776L, 0L);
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
            var23 = f(277172739028776L, 0L);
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
            var23 = f(277172739028776L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'q' && var8 != 213 && var8 != 254 && var8 != 236) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'S') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'm') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'q') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 213) {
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
         throw new RuntimeException("a/Sq" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
