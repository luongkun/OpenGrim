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

public class _f extends _A<CFf> {
   public static final _f O;
   private static final long a = odd.PJ(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final Object[] c = new Object[20];
   private static final String[] d = new String[20];

   private _f(int var1, short var2, short var3) {
      long var4 = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      super(new QR(b, List.of(), List.of()), CFf.class);
   }

   @Override
   public List<_A<?>> y() {
      return List.of();
   }

   public boolean Z(CFf var1, int var2) {
      long var3 = a ^ 69131673104612L;
      throw a<"¤">(this, var2, a<"N">(-7350849947459677543L, var3), -7350725434056657558L, var3);
   }

   public int T(CFf var1, int var2) {
      long var3 = a ^ 109992526916801L;
      throw a<"¤">(this, var2, a<"N">(5032792943332064624L, var3), 5033231077858109775L, var3);
   }

   public float c(CFf var1, int var2) {
      long var3 = a ^ 37357013663078L;
      throw a<"¤">(this, var2, a<"N">(-7746428836250077038L, var3), -7746502452168771352L, var3);
   }

   public CharSequence Q(CFf var1, int var2) {
      long var3 = a ^ 68811840036437L;
      throw a<"¤">(this, var2, a<"N">(-626711846185406710L, var3), -626569467274011685L, var3);
   }

   public Object b(CFf var1, int var2) {
      long var3 = a ^ 138042418105525L;
      throw a<"¤">(this, var2, a<"N">(7326016053891663555L, var3), 7326716105190623547L, var3);
   }

   static {
      long var3 = a ^ 4104793483237L;
      long var10001 = var3 ^ 35313595428274L;
      int var5 = (int)((var3 ^ 35313595428274L) >>> 32);
      int var6 = (int)((var3 ^ 35313595428274L) << 32 >>> 48);
      int var7 = (int)(var10001 << 48 >>> 48);
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var3 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var3 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var2 = var0.doFinal("V¹¸Þ\u0016$B87(q\u0099\u000b\u008f\u0007é".getBytes("ISO-8859-1"));
      String var9 = a(var2).intern();
      byte var8 = -1;
      b = var9;
      O = new _f(var5, (short)var6, (short)var7);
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
         case 0 -> 49;
         case 1 -> 40;
         case 2 -> 43;
         case 3 -> 28;
         case 4 -> 59;
         case 5 -> 45;
         case 6 -> 22;
         case 7 -> 58;
         case 8 -> 31;
         case 9 -> 0;
         case 10 -> 8;
         case 11 -> 21;
         case 12 -> 11;
         case 13 -> 32;
         case 14 -> 55;
         case 15 -> 20;
         case 16 -> 48;
         case 17 -> 23;
         case 18 -> 46;
         case 19 -> 61;
         case 20 -> 7;
         case 21 -> 41;
         case 22 -> 4;
         case 23 -> 38;
         case 24 -> 6;
         case 25 -> 42;
         case 26 -> 63;
         case 27 -> 19;
         case 28 -> 56;
         case 29 -> 30;
         case 30 -> 3;
         case 31 -> 36;
         case 32 -> 27;
         case 33 -> 44;
         case 34 -> 54;
         case 35 -> 24;
         case 36 -> 33;
         case 37 -> 2;
         case 38 -> 10;
         case 39 -> 37;
         case 40 -> 17;
         case 41 -> 16;
         case 42 -> 15;
         case 43 -> 50;
         case 44 -> 14;
         case 45 -> 18;
         case 46 -> 60;
         case 47 -> 12;
         case 48 -> 9;
         case 49 -> 53;
         case 50 -> 29;
         case 51 -> 51;
         case 52 -> 39;
         case 53 -> 1;
         case 54 -> 25;
         case 55 -> 57;
         case 56 -> 26;
         case 57 -> 62;
         case 58 -> 34;
         case 59 -> 52;
         case 60 -> 35;
         case 61 -> 5;
         case 62 -> 47;
         default -> 13;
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
      c[0] = "\u001a>^#";
      c[1] = int.class;
      d[1] = "java/lang/Integer";
      c[2] = "W5\rY";
      c[3] = "x\u0012D.Y\u001es\u001dUa%\u0007|\u0007[\"\u00127j\u0010W?\u0003\u001b}\u001d";
      c[4] = "\u0003>G\fu";
      c[5] = boolean.class;
      d[5] = "java/lang/Boolean";
      c[6] = "\nCkNKp\u0001Lz\u0001&t\u0001PNJ\u0014i\u0005L~J";
      c[7] = float.class;
      d[7] = "java/lang/Float";
      c[8] = ">%\u0015\u0007\u000085*\u0004Ha6>!\u0000\u0012";
      c[9] = "iVv4'\u0015!\u00032(\u001arSVvpd\u0012i\u001e#4x";
      c[10] = "w)7\"_\t?|s>bJM)7f\u001c\u000ewab\"\u0000";
      c[11] = "F\u0001\u001aol`T\\\u0017\u0013?\u0007\u0015\u000bM\u007f;uQYI|\\=\u0016X\u000f.fuC\u001c\u0013\u0013f6V\u0002\u0014x>{E\u0012q";
      c[12] = "c+>[\u0017\u0005+~zG*PY+>\u001fT\u0002cck[H";
      c[13] = "}\t?\u0017o&5\\{\u000bR_G\t?S,!}Aj\u00170";
      c[14] = "2\u00146CL4 I;?\u0016Sb\u00061T\u0019>2\u0006dM|j1K1X\u000e.cO2?A\"<\u0007-O\u00117c\u0010]";
      c[15] = "QS,e^JC\u000e!\u0019\u0005-\u0001A+r\u000b@QA~kn\u0014R\f+~\u001cP\u0000\b(\u0019SA\u0006\u0000}d\u0012@\u0004RG";
      c[16] = "\u0015n$+9{\u00073)W[\u001cE|#<lq\u0015|v%\t%\u00161#0{aD5 W2\u007f\r6\"/7f\u001e1O";
      c[17] = "U,\\\u001d;\u0006\u001dy\u0018\u0001\u0006vo,\\Yx\u0001Ud\t\u001dd";
      c[18] = "&d2\">\u001349?^Wtvv55k\u0019&v`,\u000eM%;59|\tw?6^2\u001b*;8?u\u001e3gY";
      c[19] = "`1\u000bNK0rl\u00062'W0#\fY\u001e:`#Y@{ncn\fU\t*1j\u000f2B>6>\u0007@\u0006l2=`";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, _f.class.getClassLoader());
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
            var12 = f(605437052950356L, 0L);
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
            var23 = f(605437052950356L, 0L);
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
            var23 = f(605437052950356L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'a' && var8 != 'K' && var8 != 'N' && var8 != 'f') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 164) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'J') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'a') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'K') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'N') {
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
         throw new RuntimeException("a/_f" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
