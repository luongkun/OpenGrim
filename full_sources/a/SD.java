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

public class SD extends _A<mt> {
   public static final SD p;
   private static final long a = odd.gM(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final Object[] c = new Object[20];
   private static final String[] d = new String[20];

   private SD(long var1) {
      var1 = a ^ var1;
      super(new QR(b, List.of(), List.of()), mt.class);
   }

   @Override
   public List<_A<?>> y() {
      return List.of();
   }

   public boolean G(mt var1, int var2) {
      long var3 = a ^ 78862162212827L;
      throw a<"Õ">(this, var2, a<"b">(-4153599997918091567L, var3), -4153816686617548615L, var3);
   }

   public int b(mt var1, int var2) {
      long var3 = a ^ 15912882451449L;
      throw a<"Õ">(this, var2, a<"b">(4791302831826364999L, var3), 4789829423770414235L, var3);
   }

   public float G(mt var1, int var2) {
      long var3 = a ^ 114818854252128L;
      throw a<"Õ">(this, var2, a<"b">(-6926375912109946626L, var3), -6926111334870454014L, var3);
   }

   public CharSequence e(mt var1, int var2) {
      long var3 = a ^ 45093574751692L;
      throw a<"Õ">(this, var2, a<"b">(-4301584924752664794L, var3), -4301567657561740626L, var3);
   }

   public Object l(mt var1, int var2) {
      long var3 = a ^ 84295178121158L;
      throw a<"Õ">(this, var2, a<"b">(2180226172583085587L, var3), 2181895785960829092L, var3);
   }

   static {
      long var3 = a ^ 118793409367901L;
      long var5 = var3 ^ 117191084252513L;
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var3 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var3 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var2 = var0.doFinal("J=´%ÅW¡±â\tk¹{^Ê<".getBytes("ISO-8859-1"));
      String var7 = a(var2).intern();
      byte var10001 = -1;
      b = var7;
      p = new SD(var5);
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
         case 0 -> 58;
         case 1 -> 51;
         case 2 -> 28;
         case 3 -> 32;
         case 4 -> 30;
         case 5 -> 44;
         case 6 -> 3;
         case 7 -> 31;
         case 8 -> 54;
         case 9 -> 14;
         case 10 -> 46;
         case 11 -> 24;
         case 12 -> 50;
         case 13 -> 41;
         case 14 -> 48;
         case 15 -> 11;
         case 16 -> 1;
         case 17 -> 56;
         case 18 -> 16;
         case 19 -> 42;
         case 20 -> 7;
         case 21 -> 26;
         case 22 -> 52;
         case 23 -> 36;
         case 24 -> 17;
         case 25 -> 0;
         case 26 -> 47;
         case 27 -> 6;
         case 28 -> 2;
         case 29 -> 12;
         case 30 -> 43;
         case 31 -> 19;
         case 32 -> 21;
         case 33 -> 4;
         case 34 -> 35;
         case 35 -> 59;
         case 36 -> 49;
         case 37 -> 9;
         case 38 -> 37;
         case 39 -> 55;
         case 40 -> 13;
         case 41 -> 18;
         case 42 -> 29;
         case 43 -> 34;
         case 44 -> 39;
         case 45 -> 60;
         case 46 -> 5;
         case 47 -> 53;
         case 48 -> 63;
         case 49 -> 10;
         case 50 -> 23;
         case 51 -> 62;
         case 52 -> 61;
         case 53 -> 27;
         case 54 -> 20;
         case 55 -> 45;
         case 56 -> 22;
         case 57 -> 38;
         case 58 -> 15;
         case 59 -> 40;
         case 60 -> 25;
         case 61 -> 8;
         case 62 -> 33;
         default -> 57;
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
      c[0] = "C?q`";
      c[1] = "\u0012Mo\u0019";
      c[2] = int.class;
      d[2] = "java/lang/Integer";
      c[3] = boolean.class;
      d[3] = "java/lang/Boolean";
      c[4] = float.class;
      d[4] = "java/lang/Float";
      c[5] = "c5\u000bm";
      c[6] = "4\u007fM2\u0001a?p\\}}x0jR>JH&}^#[d1p";
      c[7] = "([O\u001b2v#T^T_r#Hj\u001fmo'TZ\u001f";
      c[8] = "\\uFt|\u0015WzW;\u001d\u001b\\qSa";
      c[9] = "Nr}\u00185+Hw{ #\u0010_1oL#i]jr ~r_irJ,aOw\u001f\u001d9q\u001esg\u0010>}\u001c\n";
      c[10] = ";$\u0004tK6\u007f.By,\u0012\u0000p\u0011?\u001d(y4\u001by\u0010";
      c[11] = "\u0014r/\u0012J\u0007\u0012w)*[<Gh6IUV\u0015{&W8\u0007\u0011p|MAC\u001b6q*\u0004\f\u0005s-OFWBuM";
      c[12] = " U\u0012Yh>d_TT\u000f>\u001b\u0001\u0007\u0012> bE\rT3";
      c[13] = "\u0005\u0017l?t<\u0003\u0012j\u0007I\u0007\u0014T~kb~\u0016\u000fc\u0007?e\u0014\fcmmv\u0004\u0012\u000e<:>T\nq9:8\bo";
      c[14] = "cZY*\u000fxe__\u00122Cr\u0019K~\u0019:pBV\u0012D!rAVx\u00162b_;(\u0005(ySTy\u0010{8\"";
      c[15] = "*\u0013](\u001f.n\u0019\u001b%x8\u0011GHcI0h\u0003B%D";
      c[16] = "\tJc\u001c\"KM@%\u0011Eq2\u001evWtUKZ|\u0011y";
      c[17] = "(\u0005\u001dTv-.\u0000\u001bln\u00169F\u000f\u0000`o;\u001d\u0012l=t9\u001e\u0012\u0006og)\u0000\u007fUfm!\u0010\u0015\u0007u}?}";
      c[18] = "\u0001 5b\u0018&\u0007%3Z\u0007\u001d\u0010c'6\u000ed\u00128:ZS\u007f\u0010;:0\u0001l\u0000%Wg\u0007s\u0004=h9\u000be\u0005X";
      c[19] = "\u0000y\u000f\f\u001efDsI\u0001yU;-\u001aGHxBi\u0010\u0001E";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, SD.class.getClassLoader());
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
            var12 = f(596670713510040L, 0L);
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
            var23 = f(596670713510040L, 0L);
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
            var23 = f(596670713510040L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 194 && var8 != 225 && var8 != 'b' && var8 != 234) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 213) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 218) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 194) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 225) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'b') {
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
         throw new RuntimeException("a/SD" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
