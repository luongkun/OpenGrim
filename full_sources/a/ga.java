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

public class ga extends g3<ga> {
   private final W6 Z;
   private static final long a = odd.GP(MethodHandles.lookup().lookupClass());
   private static final String c;
   private static final Object[] f = new Object[33];
   private static final String[] h = new String[33];

   private ga(W6 var1, oZ var2) {
      super(var2);
      this.Z = var1;
   }

   static ga A(Object[] var0) {
      long var5 = (Long)var0[2];
      var5 = a ^ var5;
      return new ga(new W6(0.0, 0.0, (Double)var0[0], (Double)var0[1], 1.5, false), c<"µ">(-1412600759704473366L, var5));
   }

   public ga C(double var1) {
      long var3 = a ^ 101834818980808L;
      return new ga(c<"J">(this.Z, var1, 401085899290626877L, var3), c<"J">(this, 401444071948751559L, var3));
   }

   public ga Y(double var1) {
      long var3 = a ^ 65776279133264L;
      return new ga(c<"J">(this.Z, var1, -7923257696023492474L, var3), c<"J">(this, -7923432576192641697L, var3));
   }

   public ga A(double var1) {
      long var3 = a ^ 104632745630566L;
      return new ga(c<"J">(this.Z, var1, -7696597874224253019L, var3), c<"J">(this, -7693215830810197399L, var3));
   }

   public ga R(double var1) {
      long var3 = a ^ 47344149811749L;
      return new ga(c<"J">(this.Z, var1, 6664451031983755523L, var3), c<"J">(this, 6665117238963227434L, var3));
   }

   public ga l(double var1) {
      long var3 = a ^ 21638373980726L;
      return new ga(c<"J">(this.Z, var1, 3777906199100256990L, var3), c<"J">(this, 3777526618447094585L, var3));
   }

   public ga N(boolean var1) {
      long var2 = a ^ 10505763034152L;
      return new ga(c<"J">(this.Z, var1, 1906045352183179587L, var2), c<"J">(this, 1905693696620301607L, var2));
   }

   protected ga D(oZ var1) {
      return new ga(this.Z, var1);
   }

   @Override
   protected TD p(p3 var1, CN7 var2) {
      long var3 = a ^ 68828058864859L;
      long var5 = var3 ^ 59515509475550L;
      xu var7 = c<"ô">(var1, var2, -4430651531397464386L, var3);
      Lr var10002 = c<"J">(
         this,
         var1,
         c,
         c<"J">(var2, -4430590654165718331L, var3),
         c<"J">(var2, -4430847687159223742L, var3),
         c<"J">(this, var7, -4430463551696308613L, var3),
         -4431435562992051952L,
         var3
      );
      float var10003 = c<"J">(var2, -4430963814185939250L, var3);
      float var10004 = c<"J">(var2, -4430784287400692952L, var3);
      Object[] var10008 = new Object[]{null, null, this.Z, var5};
      var10008[1] = var10004;
      var10008[0] = var10003;
      return new e_(var10002, c<"ô">(var10008, -4431232704900037694L, var3));
   }

   static {
      c();
      long var0 = a ^ 59047408709618L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal(",\u0081 ìè\u008f\"b/\u009dõ¢ó\u0096B´C2ñ0q~\u009b\u001b".getBytes("ISO-8859-1"));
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
         case 1 -> 35;
         case 2 -> 36;
         case 3 -> 38;
         case 4 -> 3;
         case 5 -> 44;
         case 6 -> 61;
         case 7 -> 29;
         case 8 -> 48;
         case 9 -> 32;
         case 10 -> 24;
         case 11 -> 43;
         case 12 -> 0;
         case 13 -> 39;
         case 14 -> 9;
         case 15 -> 56;
         case 16 -> 5;
         case 17 -> 15;
         case 18 -> 55;
         case 19 -> 25;
         case 20 -> 26;
         case 21 -> 13;
         case 22 -> 62;
         case 23 -> 34;
         case 24 -> 21;
         case 25 -> 22;
         case 26 -> 17;
         case 27 -> 12;
         case 28 -> 40;
         case 29 -> 30;
         case 30 -> 47;
         case 31 -> 10;
         case 32 -> 16;
         case 33 -> 7;
         case 34 -> 6;
         case 35 -> 8;
         case 36 -> 63;
         case 37 -> 23;
         case 38 -> 54;
         case 39 -> 31;
         case 40 -> 1;
         case 41 -> 20;
         case 42 -> 4;
         case 43 -> 46;
         case 44 -> 45;
         case 45 -> 28;
         case 46 -> 18;
         case 47 -> 33;
         case 48 -> 53;
         case 49 -> 51;
         case 50 -> 41;
         case 51 -> 58;
         case 52 -> 42;
         case 53 -> 57;
         case 54 -> 59;
         case 55 -> 49;
         case 56 -> 52;
         case 57 -> 14;
         case 58 -> 50;
         case 59 -> 11;
         case 60 -> 27;
         case 61 -> 60;
         case 62 -> 2;
         default -> 19;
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
      f[0] = "g3%S";
      f[1] = "m\u0011v5";
      f[2] = "s [B";
      f[3] = double.class;
      h[3] = "java/lang/Double";
      f[4] = "GJ\u0016e";
      f[5] = "z\t?x\u0000=\u000f)4w\u0011rn'?|\u0015(\u001a";
      f[6] = "\u0013y8\u001f";
      f[7] = "/6\u0006H";
      f[8] = "Bb\u00150UiIm\u0004\u007f(qZj\r6";
      f[9] = float.class;
      h[9] = "java/lang/Float";
      f[10] = "5\u0006%\u001c";
      f[11] = "\r`\u0019[";
      f[12] = "R>x>L";
      f[13] = " dc\u007f";
      f[14] = boolean.class;
      h[14] = "java/lang/Boolean";
      f[15] = "Wv\u0000>!Z\\y\u0011q@TWr\u0015+";
      f[16] = "9\u000f.YR)kL.gJ@\u007fOi_S.gH.g";
      f[17] = "K#iDTO\u0000mtBl\u007fqhcF\u000eD\u00171}]\r!M=d\u001c\u0000\u0010L!;]l";
      f[18] = "A\\\u0018\f[m\u001cG\u001c\u0012&gx\u0003\u0019\u0000X4FFL\u0003A\tA\\\u0018\f[m\u001cG\u001c\u0012&";
      f[19] = "~\u0001XQ)|,BXo\u001a\u00158A\u001fW({ FXok*<\u0000X\u00069i<>";
      f[20] = "4zV\u0006f\u000ef9V8fg57EIwWr\"DF\u0019Zr)EZ&Ym{\u00188'\u0018r RSv\u0017{,)\u0006f\u001cl>BWi\u0015`E\u0016Qh\\t&KJ\u007f\u0001\tzT]{\u00033>JTpg";
      f[21] = "+l@q\r*3k\u0007I\u000eD+l@q\r*3k\u0007";
      f[22] = "^2eZ;\u001b\u0003)aDF8gmdV8BY(1U!\u007f^2eZ;\u001b\u0003)aDF";
      f[23] = "(WA6\u0011_uLE(lA\u0011\u0003\u0004-\u0006C{\rB7\u0001;(WA6\u0011_uLE(l";
      f[24] = "WA0~\u001eo\u001cR-`\"lg\u0014\"kGi\fE-bK\u0012";
      f[25] = "Huui_N\u0013)niamy.dc\u0010JIiqb\u001f$Iy{a]Y\u0002jf\u007fa\u0015\u001eqp1\u000bNBjp\u000f";
      f[26] = "!wbr \rs4bL\u000ed-/~*a\u000evse*_[u9&1<\u0006n.{L";
      f[27] = "\u000b*IJ\u007ftV1MT\u0002o2uHF|-\f0\u001dEe\u0010\u000b*IJ\u007ftV1MT\u0002";
      f[28] = "(\u001e\u0019? \u007fc\r\u0004!\u001cf\u0018K\u000b*yys\u001a\u0004#u\u0002";
      f[29] = "TgwK7C\u001ftjU\u000bUd2e^nE\u000fcjWb>";
      f[30] = ",h(;\u0011.qs,%l\u000f\u00157)7\u0012w+r|4\u000bJ,h(;\u0011.qs,%l";
      f[31] = "_8-+\u0006\t\u0014+05:\u0012om?>_\u000f\u0004<07St";
      f[32] = "B>\u0013\u0010x\t\u001f%\u0017\u000e\u0005<{a\u0012\u001c{PE$G\u001fbmB>\u0013\u0010x\t\u001f%\u0017\u000e\u0005";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, ga.class.getClassLoader());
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
            var12 = j(1086064725239153L, 0L);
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
            var23 = j(1086064725239153L, 0L);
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
            var23 = j(1086064725239153L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'G' && var8 != 'z' && var8 != 181 && var8 != 'r') {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'J') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 244) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'G') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'z') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 181) {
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
         throw new RuntimeException("a/ga" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
