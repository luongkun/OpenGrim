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

public class SA extends _A<Bt> {
   public static final SA b;
   private static final long a = odd.YL(MethodHandles.lookup().lookupClass());
   private static final String c;
   private static final Object[] d = new Object[20];
   private static final String[] e = new String[20];

   private SA(short var1, long var2) {
      long var4 = ((long)var1 << 48 | var2 << 16 >>> 16) ^ a;
      super(new QR(c, List.of(), List.of()), Bt.class);
   }

   @Override
   public List<_A<?>> y() {
      return List.of();
   }

   public boolean p(Bt var1, int var2) {
      long var3 = a ^ 42849113808478L;
      throw a<"r">(this, var2, a<"ñ">(-27074790085003919L, var3), -28785983590373143L, var3);
   }

   public int Y(Bt var1, int var2) {
      long var3 = a ^ 135591944581530L;
      throw a<"r">(this, var2, a<"ñ">(1178282568423413329L, var3), 1179352550979143469L, var3);
   }

   public float C(Bt var1, int var2) {
      long var3 = a ^ 18326935161678L;
      throw a<"r">(this, var2, a<"ñ">(3066428354041813135L, var3), 3065136187528527353L, var3);
   }

   public CharSequence N(Bt var1, int var2) {
      long var3 = a ^ 20830932684712L;
      throw a<"r">(this, var2, a<"ñ">(3344205116446423415L, var3), 3346050580781414687L, var3);
   }

   public Object J(Bt var1, int var2) {
      long var3 = a ^ 36352541850995L;
      throw a<"r">(this, var2, a<"ñ">(2068323625746181477L, var3), 2068485642428812228L, var3);
   }

   static {
      long var3 = a ^ 27639506777795L;
      int var5 = (int)((var3 ^ 45269486704706L) >>> 48);
      long var6 = (var3 ^ 45269486704706L) << 16 >>> 16;
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var3 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var3 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var2 = var0.doFinal("&+\u008d?\u0090Û¢Û".getBytes("ISO-8859-1"));
      String var8 = a(var2).intern();
      byte var10001 = -1;
      c = var8;
      b = new SA((short)var5, var6);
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
      if (e[var4] != null) {
         return var4;
      }

      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 57;
         case 1 -> 9;
         case 2 -> 32;
         case 3 -> 6;
         case 4 -> 16;
         case 5 -> 7;
         case 6 -> 21;
         case 7 -> 25;
         case 8 -> 40;
         case 9 -> 39;
         case 10 -> 50;
         case 11 -> 43;
         case 12 -> 15;
         case 13 -> 22;
         case 14 -> 8;
         case 15 -> 35;
         case 16 -> 34;
         case 17 -> 53;
         case 18 -> 19;
         case 19 -> 49;
         case 20 -> 31;
         case 21 -> 61;
         case 22 -> 44;
         case 23 -> 5;
         case 24 -> 42;
         case 25 -> 0;
         case 26 -> 3;
         case 27 -> 58;
         case 28 -> 13;
         case 29 -> 54;
         case 30 -> 59;
         case 31 -> 28;
         case 32 -> 27;
         case 33 -> 17;
         case 34 -> 48;
         case 35 -> 4;
         case 36 -> 41;
         case 37 -> 29;
         case 38 -> 1;
         case 39 -> 23;
         case 40 -> 33;
         case 41 -> 60;
         case 42 -> 62;
         case 43 -> 12;
         case 44 -> 37;
         case 45 -> 45;
         case 46 -> 51;
         case 47 -> 24;
         case 48 -> 26;
         case 49 -> 36;
         case 50 -> 2;
         case 51 -> 47;
         case 52 -> 11;
         case 53 -> 30;
         case 54 -> 63;
         case 55 -> 52;
         case 56 -> 46;
         case 57 -> 20;
         case 58 -> 55;
         case 59 -> 56;
         case 60 -> 10;
         case 61 -> 14;
         case 62 -> 18;
         default -> 38;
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

   private static void b() {
      d[0] = "`9lG";
      d[1] = "0uX\u0013";
      d[2] = int.class;
      e[2] = "java/lang/Integer";
      d[3] = ",5\u001d\u0001m#':\fN\u0011:( \u0002\r&\n>7\u000e\u00107&):";
      d[4] = "\u001d#3\u0001";
      d[5] = "zkWD8\nqdF\u000bY\u0004zoBQ";
      d[6] = float.class;
      e[6] = "java/lang/Float";
      d[7] = boolean.class;
      e[7] = "java/lang/Boolean";
      d[8] = "E\u0005\u0019P'4N\n\b\u001fJ0N\u0016<Tx-J\n\fT";
      d[9] = "+*\u007f\u0004tA)ssdWx+*\u007f\u0004tA)ss";
      d[10] = "\u000e:\ry\u0002z\fc\u0001\u0019\u0005C\u000e:\ry\u0002z\fc\u0001";
      d[11] = "i\u0001Z<\b3h\u0007\\\u0001r]-\u0015\u0017aK/j\u0019\u001d:4dv\u001c\u001cnJgzGX\u0001\t-,\u000eX{I!s\u0019&";
      d[12] = "/\u0002O,,g-[CL\u0011^/\u0002O,,g-[C";
      d[13] = "p@nl>Wr\u0019b\f/np@nl>Wr\u0019b";
      d[14] = "N:bP_%O<dm2K\n./\r\u001c9M\"%VcrQ'$\u0002\u001dq]|`mZ+S\u007fq\u0013Y'\b;\u001e";
      d[15] = "d~2\u0000Dzex4=3\u0014 j\u007f]\u0007fgfu\u0006x-{ctR\u0006.w80=Dwfp-\u0001\u001d~tqN";
      d[16] = "\u0018YT<\u0019\u0018\u0019_R\u0001]v\\M\u0019aZ\u0004\u001bA\u0013:%O\u0007D\u0012n[L\u000b\u001fV\u0001\u0018\u0018__\u0011:GG\u0006\u001f(";
      d[17] = "l/FZ7\u0002nvJ:\u0003;l/FZ7\u0002nvJ";
      d[18] = "3_[-W*2Y]\u0010)DwK\u0016p\u001460G\u001c+k},B\u001d\u007f\u0015~ \u0019Y\u0010P56_\u001c{\u0011\"/_'";
      d[19] = "\bZRG$0\t\\Tz{^NEL@w MI\u0017\u0004\u0018>\u0010[N\u0004!<IW.@\u007fb\u0010@J\u0006q%\u001b%";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4], false, SA.class.getClassLoader());
            d[var4] = var5;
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = e[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            d[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(402783299168288L, 0L);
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = e[var4];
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
            d[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(402783299168288L, 0L);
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
            var23 = f(402783299168288L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'b' && var8 != 'y' && var8 != 241 && var8 != 235) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)d[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'r') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 170) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)d[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'b') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'y') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 241) {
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
         throw new RuntimeException("a/SA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
