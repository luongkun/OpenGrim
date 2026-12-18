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

public class Sg extends _A<CJl> {
   public static final Sg U;
   private static final long a = odd.BS(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final Object[] c = new Object[20];
   private static final String[] d = new String[20];

   private Sg(long var1) {
      var1 = a ^ var1;
      super(new QR(b, List.of(), List.of()), CJl.class);
   }

   @Override
   public List<_A<?>> y() {
      return List.of();
   }

   public boolean u(CJl var1, int var2) {
      long var3 = a ^ 55999965807411L;
      throw a<"Q">(this, var2, a<"À">(-7623088909038020916L, var3), -7623922475938041061L, var3);
   }

   public int Q(CJl var1, int var2) {
      long var3 = a ^ 130629667750745L;
      throw a<"Q">(this, var2, a<"À">(-2999484685473306076L, var3), -3001606516198804623L, var3);
   }

   public float J(CJl var1, int var2) {
      long var3 = a ^ 26450873420312L;
      throw a<"Q">(this, var2, a<"À">(6853948393622074890L, var3), 6852587502157658672L, var3);
   }

   public CharSequence U(CJl var1, int var2) {
      long var3 = a ^ 28754594104469L;
      throw a<"Q">(this, var2, a<"À">(5877956005292589975L, var3), 5878404978071532733L, var3);
   }

   public Object G(CJl var1, int var2) {
      long var3 = a ^ 45589005285390L;
      throw a<"Q">(this, var2, a<"À">(7858762220105914766L, var3), 7858633460162644006L, var3);
   }

   static {
      long var3 = a ^ 125774698491345L;
      long var5 = var3 ^ 86774962650296L;
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var3 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var3 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var2 = var0.doFinal("N\u009d\u0093å\t[pà".getBytes("ISO-8859-1"));
      String var7 = a(var2).intern();
      byte var10001 = -1;
      b = var7;
      U = new Sg(var5);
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
         case 0 -> 12;
         case 1 -> 56;
         case 2 -> 30;
         case 3 -> 57;
         case 4 -> 46;
         case 5 -> 48;
         case 6 -> 19;
         case 7 -> 1;
         case 8 -> 52;
         case 9 -> 16;
         case 10 -> 32;
         case 11 -> 8;
         case 12 -> 55;
         case 13 -> 0;
         case 14 -> 37;
         case 15 -> 26;
         case 16 -> 63;
         case 17 -> 17;
         case 18 -> 11;
         case 19 -> 60;
         case 20 -> 7;
         case 21 -> 51;
         case 22 -> 61;
         case 23 -> 22;
         case 24 -> 38;
         case 25 -> 23;
         case 26 -> 33;
         case 27 -> 49;
         case 28 -> 62;
         case 29 -> 41;
         case 30 -> 34;
         case 31 -> 13;
         case 32 -> 47;
         case 33 -> 9;
         case 34 -> 42;
         case 35 -> 3;
         case 36 -> 10;
         case 37 -> 4;
         case 38 -> 35;
         case 39 -> 58;
         case 40 -> 5;
         case 41 -> 28;
         case 42 -> 54;
         case 43 -> 20;
         case 44 -> 24;
         case 45 -> 6;
         case 46 -> 36;
         case 47 -> 53;
         case 48 -> 29;
         case 49 -> 40;
         case 50 -> 25;
         case 51 -> 18;
         case 52 -> 59;
         case 53 -> 44;
         case 54 -> 50;
         case 55 -> 27;
         case 56 -> 21;
         case 57 -> 39;
         case 58 -> 45;
         case 59 -> 15;
         case 60 -> 43;
         case 61 -> 31;
         case 62 -> 14;
         default -> 2;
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
      c[0] = "\u001d;l@";
      c[1] = "\"-fC\u0018";
      c[2] = int.class;
      d[2] = "java/lang/Integer";
      c[3] = boolean.class;
      d[3] = "java/lang/Boolean";
      c[4] = float.class;
      d[4] = "java/lang/Float";
      c[5] = "_q[n";
      c[6] = "d\u00151\bR\u001co\u001a G.\u0005`\u0000.\u0004\u00195v\u0017\"\u0019\b\u0019a\u001a";
      c[7] = "\u0015I\u0007,l)\u001eF\u0016c\r'\u0015M\u00129";
      c[8] = "\u001b*4 \u0019\u0013\u0010%%ot\u0017\u00109\u0011$F\n\u0014%!$";
      c[9] = "a\u0002l\u0002\u0002q1\u0016w}0\u001a3St\u0011X#:\\p\u0012i#j\u0001k\u0002\u0002|3\u0015+}Pzg\u0012j\u0016\u000f#sR\u0015";
      c[10] = "@4d\u001a#,\u0010 \u007fe\u0007G\u0012e|\ty~\u001bjx\nH~K7c\u001a#!\u0012##euzV3p\n-&Db\u001d";
      c[11] = ";\b4)H3b[=7*P\u0007\t1`[o9PbiE";
      c[12] = "M\f\u001c/\rV\u0014_\u00151o\u0011q\r\u0019f\u001e\nOTJo\u0000";
      c[13] = "d\u0004av!&=WhhCwX\u0005d?2zf\\76,";
      c[14] = "/;jV\u0004XvhcHf%\u0013:o\u001f\u0017\u0004-c<\u0016\t";
      c[15] = "\u001b\u001dsY\u0003\u001bK\th&\u0015pILkJYI@CoIhI\u0010\u001etY\u0003\u0016I\n4&R\u001f\u0017\ruK\u0002IM\u0011\n";
      c[16] = "T{wkq\u0016\u0004ol\u0014y}\u0006ucje\u0016Y,w*\u001aA\u0002-\u007fv$\u0018Q$a\u0014&\u001b\u000f)?t+MP)\u000e";
      c[17] = "\u000fM82o0_Y#MY[]\u001c !5bT\u0013$\"\u0004b\u0004N?2o=]Z\u007fM:a\u001dX%7n)\u000b\u001dA";
      c[18] = "=:*k5Mdi#uW9\u0001;/\"&\u0011?b|+8";
      c[19] = "uR\u0019vJ<%F\u0002\tcW'\u0003\u0001e\u0010n.\f\u0005f!n~Q\u001evJ1'E^\t\u001ai~\f[uQ2#[`";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, Sg.class.getClassLoader());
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
            var12 = f(524278900076256L, 0L);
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
            var23 = f(524278900076256L, 0L);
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
            var23 = f(524278900076256L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 212 && var8 != 234 && var8 != 192 && var8 != 235) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'Q') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'V') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 212) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 234) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 192) {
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
         throw new RuntimeException("a/Sg" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
