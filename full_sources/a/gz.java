package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class gz extends g3<gz> {
   private static final long a = odd.IP(MethodHandles.lookup().lookupClass());
   private static final String c;
   private static final Object[] f = new Object[19];
   private static final String[] h = new String[19];

   private gz(oZ var1) {
      super(var1);
   }

   static gz s(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      return new gz(c<"T">(4878917429601714634L, var1));
   }

   protected gz z(oZ var1) {
      return new gz(var1);
   }

   @Override
   protected TD p(p3 var1, CN7 var2) {
      long var3 = a ^ 91332800675253L;
      xu var5 = c<"O">(var1, var2, -4429717622471780775L, var3);
      return new e_(
         c<"j">(
            this,
            var1,
            c,
            c<"j">(var2, -4429415820359353817L, var3),
            c<"j">(var2, -4429645230928950677L, var3),
            c<"j">(this, var5, -4429300106685712569L, var3),
            -4429797232735526257L,
            var3
         ),
         new CEG(Math.max(c<"j">(var2, -4431124695385593725L, var3), 0.0F), Math.max(c<"j">(var2, -4430998299139912430L, var3), 0.0F))
      );
   }

   static {
      c();
      long var0 = a ^ 105918318052876L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("fx\u00847\u0083\u000e\u009eô´Ð¥8a\u0004iÐ\u0017{¯¡Á´Ö\u008cÓ\u009eÝ¦Ît¡H".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      c = var5;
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

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 37;
         case 1 -> 62;
         case 2 -> 29;
         case 3 -> 2;
         case 4 -> 18;
         case 5 -> 17;
         case 6 -> 6;
         case 7 -> 31;
         case 8 -> 60;
         case 9 -> 38;
         case 10 -> 43;
         case 11 -> 20;
         case 12 -> 42;
         case 13 -> 35;
         case 14 -> 12;
         case 15 -> 45;
         case 16 -> 19;
         case 17 -> 55;
         case 18 -> 22;
         case 19 -> 27;
         case 20 -> 13;
         case 21 -> 16;
         case 22 -> 14;
         case 23 -> 57;
         case 24 -> 49;
         case 25 -> 30;
         case 26 -> 56;
         case 27 -> 26;
         case 28 -> 15;
         case 29 -> 54;
         case 30 -> 4;
         case 31 -> 61;
         case 32 -> 24;
         case 33 -> 9;
         case 34 -> 8;
         case 35 -> 36;
         case 36 -> 25;
         case 37 -> 52;
         case 38 -> 28;
         case 39 -> 41;
         case 40 -> 7;
         case 41 -> 44;
         case 42 -> 32;
         case 43 -> 3;
         case 44 -> 5;
         case 45 -> 10;
         case 46 -> 1;
         case 47 -> 0;
         case 48 -> 21;
         case 49 -> 47;
         case 50 -> 48;
         case 51 -> 63;
         case 52 -> 39;
         case 53 -> 50;
         case 54 -> 40;
         case 55 -> 53;
         case 56 -> 11;
         case 57 -> 59;
         case 58 -> 23;
         case 59 -> 58;
         case 60 -> 33;
         case 61 -> 34;
         case 62 -> 46;
         default -> 51;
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

      h[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      f[0] = "Vn\u0007*";
      f[1] = "c\u0004$\u0002";
      f[2] = "\r\u0013rxyv\u0006\u001cc7\u0004n\u0015\u001bj~";
      f[3] = float.class;
      h[3] = "java/lang/Float";
      f[4] = "<}1\"";
      f[5] = "\u0011>bE";
      f[6] = "\u0018-/\u0005";
      f[7] = "S<\u007f\fv";
      f[8] = "K \u0013\u0017";
      f[9] = "zI\u007f]+-qFn\u0012J#zMjH";
      f[10] = "ui;\u0014.W#;8x\u0016.u5j\u0005%\u001591/\u0011G\u0015$*$C5Cr3ox";
      f[11] = "O~\u0018R\u0003e\u0010\"\n\u0018narz\u0003\u001a\u0003&Kz\n\u000f\n\u001f";
      f[12] = "w\u001f\u001e_rx;\u001b[K\u0010\nKG\u001d\\+&6\u0007RH/Cv@Y\u0018}9)\u001cKR\u0010\u007f*B_@+3.\u0007K\"";
      f[13] = "\u001cWS\u001df J\u0005PqpY\u0019U@Jj$Y\u001aTN\u000f`N\u0004X\rn&]\u0001Oq59R\u0007\u0007H50G\u000e>Ko+MS\u0007Kf>Dj\u0005\u001cq+\u001b\u0018SJh` QA\nq9N\u001bG@vY";
      f[14] = "\u0005\u0000t}\bjSRw\u0011\u0013\u0013\u0007\u0006p \u0019s]\u0000'/a/\u0004Pux\u0018yVS\u0019";
      f[15] = "G? ~\u000f5\u0018c24b+z;;6\u000fvC;2#\u0006O";
      f[16] = "\u000b\u001fS\n&\u0007TCA@K\u00166\u001bHB&D\u000f\u001bAW/}";
      f[17] = "MGf\u0005<+\u0017A1\nD6sB4]u3\u0013\u00182\nz";
      f[18] = "`j!^b\r?63\u0014\u000f\u0011]n:\u0016bNdn3\u0003kw";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, gz.class.getClassLoader());
            f[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = f(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  f[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(643437170036183L, 0L);
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = f(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = e(var23, var10, var15, var13, var14);
         if (var26 != null) {
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(643437170036183L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = f(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  f[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(643437170036183L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 207 && var8 != 'C' && var8 != 'T' && var8 != 200) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'j') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'O') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 207) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'C') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'T') {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/gz" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
