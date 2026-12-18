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

public class _D extends _A<gJ> {
   public static final _D v;
   private static final long a = odd.kf(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final Object[] c = new Object[20];
   private static final String[] d = new String[20];

   private _D(long var1) {
      var1 = a ^ var1;
      super(new QR(b, List.of(), List.of()), gJ.class);
   }

   @Override
   public List<_A<?>> y() {
      return List.of();
   }

   public boolean b(gJ var1, int var2) {
      long var3 = a ^ 47642194751619L;
      throw a<"b">(this, var2, a<"ý">(4111154295958099887L, var3), 4110659037548562892L, var3);
   }

   public int F(gJ var1, int var2) {
      long var3 = a ^ 36068990213249L;
      throw a<"b">(this, var2, a<"ý">(6128988483745053675L, var3), 6127698169478620622L, var3);
   }

   public float S(gJ var1, int var2) {
      long var3 = a ^ 115468948756005L;
      throw a<"b">(this, var2, a<"ý">(6893357207924722349L, var3), 6894374196053323626L, var3);
   }

   public CharSequence v(gJ var1, int var2) {
      long var3 = a ^ 105756330883945L;
      throw a<"b">(this, var2, a<"ý">(-943739345515289149L, var3), -945274446027685338L, var3);
   }

   public Object x(gJ var1, int var2) {
      long var3 = a ^ 110391367403719L;
      throw a<"b">(this, var2, a<"ý">(-9129012484395029100L, var3), -9128882552802545272L, var3);
   }

   static {
      long var3 = a ^ 6593195298471L;
      long var5 = var3 ^ 65227096279970L;
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var3 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var3 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var2 = var0.doFinal("¢o\"°b\u009aê1ßêêB¶=\u0005\u0019".getBytes("ISO-8859-1"));
      String var7 = a(var2).intern();
      byte var10001 = -1;
      b = var7;
      v = new _D(var5);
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
         case 0 -> 4;
         case 1 -> 3;
         case 2 -> 47;
         case 3 -> 48;
         case 4 -> 22;
         case 5 -> 62;
         case 6 -> 38;
         case 7 -> 52;
         case 8 -> 15;
         case 9 -> 9;
         case 10 -> 59;
         case 11 -> 37;
         case 12 -> 35;
         case 13 -> 28;
         case 14 -> 10;
         case 15 -> 56;
         case 16 -> 43;
         case 17 -> 29;
         case 18 -> 30;
         case 19 -> 45;
         case 20 -> 42;
         case 21 -> 5;
         case 22 -> 44;
         case 23 -> 41;
         case 24 -> 27;
         case 25 -> 63;
         case 26 -> 54;
         case 27 -> 8;
         case 28 -> 60;
         case 29 -> 7;
         case 30 -> 33;
         case 31 -> 23;
         case 32 -> 46;
         case 33 -> 50;
         case 34 -> 40;
         case 35 -> 18;
         case 36 -> 61;
         case 37 -> 0;
         case 38 -> 57;
         case 39 -> 39;
         case 40 -> 49;
         case 41 -> 25;
         case 42 -> 19;
         case 43 -> 58;
         case 44 -> 11;
         case 45 -> 53;
         case 46 -> 32;
         case 47 -> 24;
         case 48 -> 12;
         case 49 -> 20;
         case 50 -> 2;
         case 51 -> 34;
         case 52 -> 21;
         case 53 -> 51;
         case 54 -> 13;
         case 55 -> 31;
         case 56 -> 14;
         case 57 -> 36;
         case 58 -> 17;
         case 59 -> 55;
         case 60 -> 26;
         case 61 -> 16;
         case 62 -> 6;
         default -> 1;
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
      c[0] = "c\u007fnt";
      c[1] = "zv@X";
      c[2] = int.class;
      d[2] = "java/lang/Integer";
      c[3] = "\u0002A2Tb+\tN#\u001b\u0003%\u0002E'A";
      c[4] = "\u000f9\u0007@";
      c[5] = "M\u0016\u0003(;CF\u0019\u0012gGZI\u0003\u001c$pj_\u0014\u00109aFH\u0019";
      c[6] = float.class;
      d[6] = "java/lang/Float";
      c[7] = boolean.class;
      d[7] = "java/lang/Boolean";
      c[8] = "?\u0003\u0004in+4\f\u0015&\u0003/4\u0010!m120\f\u0011m";
      c[9] = "ILBLJ[CV\n\u0014!ts\u0007\t\u001fHB\u0001\r\u0013W\u0010";
      c[10] = "DmNz\u0000m\u0016r\u0019\u0011\u007f\u0014C>Gm\bv\bq\\l1.B0K!\u0000m\bqH\u0011\u000b,Ef\u0012 Hf\u0004e\"";
      c[11] = "NJ8<.jDPpdEat\u0001so,s\u0006\u000bi't";
      c[12] = "Ik{\u007fRn\u001bt,\u00148\u0017N8rhZu\u0005wiic-O6~$Rn\u0005w}\u0014_o\u0017x/h\u0002v\u001cd\u0017";
      c[13] = "T\u0006\u0005w\u00174^\u001cM/|)nMN$\u0015-\u001cGTlM";
      c[14] = "ht$\nKKbnlR zR?oYIR 5u\u0011\u0011";
      c[15] = "&:56\u001d`t%b]\\\u0019!i<!\u0015{j&' ,# g0m\u001d`j&3]\u0016{g40eJ%{hY";
      c[16] = "\u0006 MT;\tT?\u001a?`p\u0001sDC3\u0012J<_B\nJ\u0000}H\u000f;\tJ<K?7H\u00033\u0018U:LX:!";
      c[17] = "\"\u0012\u0003.MN(\bKv&v\u0018YH}OWjSR5\u0017";
      c[18] = "y]\u0002{fB+BU\u0010);~\u000e\u000blnY5A\u0010mW\u0001\u007f\u0000\u0007 fB5A\u0004\u0010j^yC\tl']*Nn";
      c[19] = "J9\tBf0\u0018&^)4INcZ@gx\r)\u001bCWs\u0005a\fB%y\u001f)T)l7\u0006%\u000bF>8\u000eae";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, _D.class.getClassLoader());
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
            var12 = f(259257558740696L, 0L);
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
            var23 = f(259257558740696L, 0L);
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
            var23 = f(259257558740696L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 192 && var8 != 'x' && var8 != 253 && var8 != 238) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'b') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 249) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 192) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'x') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 253) {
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
         throw new RuntimeException("a/_D" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
