package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class gh extends g3<gh> {
   private final Z0 f;
   private final boolean y;
   private static final long a = odd.JP(MethodHandles.lookup().lookupClass());
   private static final String c;
   private static final Object[] h = new Object[27];
   private static final String[] i = new String[27];

   private gh(Z0 var1, boolean var2, oZ var3) {
      super(var3);
      this.f = Objects.requireNonNull(var1, null);
      this.y = var2;
   }

   static gh B(Object[] var0) {
      long var2 = (Long)var0[1];
      var2 = a ^ var2;
      return new gh((Z0)var0[0], false, c<"I">(5560615462406534904L, var2));
   }

   public gh g(boolean var1) {
      long var2 = a ^ 17375210677348L;
      return new gh(this.f, var1, c<"A">(this, 3417043463365630628L, var2));
   }

   protected gh s(oZ var1) {
      return new gh(this.f, this.y, var1);
   }

   @Override
   protected TD p(p3 var1, CN7 var2) {
      long var3 = a ^ 114703674329487L;
      long var5 = var3 ^ 39750124061131L;
      xu var8 = c<"Ô">(var1, var2, -4431029245807527792L, var3);
      String var10000 = c<"Ô">(-4430436802679886881L, var3);
      List var9 = c<"A">(this.f, var8, -4430617459435258899L, var3);
      ArrayList var10 = new ArrayList(var9.size());
      int var11 = 0;
      String var7 = var10000;

      while (var11 < var9.size()) {
         gT var12 = Objects.requireNonNull((gT)var9.get(var11), null);
         var10.add(c<"A">(var12, new Object[]{var1, null, var5}, -4431536770998961988L, var3));
         var11++;
         if (var7 != null) {
            break;
         }
      }

      return new cu(
         c<"A">(
            this,
            var1,
            c,
            c<"A">(var2, -4431249650164493547L, var3),
            c<"A">(var2, -4431310292148716287L, var3),
            c<"A">(this, var8, -4430666193731927797L, var3),
            -4431177990458068081L,
            var3
         ),
         List.copyOf(var10),
         this.y
      );
   }

   static {
      c();
      long var0 = a ^ 116022084643420L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("9PGºWRªæ8\u00803\u0088á\u0010\u0012\u0007D¡09ËÚòÚ".getBytes("ISO-8859-1"));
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
      if (i[var4] != null) {
         return var4;
      }

      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 14;
         case 1 -> 30;
         case 2 -> 25;
         case 3 -> 62;
         case 4 -> 55;
         case 5 -> 9;
         case 6 -> 20;
         case 7 -> 58;
         case 8 -> 33;
         case 9 -> 47;
         case 10 -> 8;
         case 11 -> 11;
         case 12 -> 17;
         case 13 -> 49;
         case 14 -> 4;
         case 15 -> 48;
         case 16 -> 29;
         case 17 -> 40;
         case 18 -> 2;
         case 19 -> 6;
         case 20 -> 46;
         case 21 -> 13;
         case 22 -> 38;
         case 23 -> 27;
         case 24 -> 18;
         case 25 -> 31;
         case 26 -> 3;
         case 27 -> 1;
         case 28 -> 10;
         case 29 -> 45;
         case 30 -> 21;
         case 31 -> 35;
         case 32 -> 16;
         case 33 -> 41;
         case 34 -> 43;
         case 35 -> 34;
         case 36 -> 12;
         case 37 -> 63;
         case 38 -> 57;
         case 39 -> 37;
         case 40 -> 54;
         case 41 -> 0;
         case 42 -> 39;
         case 43 -> 59;
         case 44 -> 15;
         case 45 -> 32;
         case 46 -> 5;
         case 47 -> 26;
         case 48 -> 7;
         case 49 -> 53;
         case 50 -> 28;
         case 51 -> 56;
         case 52 -> 44;
         case 53 -> 42;
         case 54 -> 50;
         case 55 -> 51;
         case 56 -> 36;
         case 57 -> 19;
         case 58 -> 22;
         case 59 -> 60;
         case 60 -> 23;
         case 61 -> 52;
         case 62 -> 24;
         default -> 61;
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

      i[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      h[0] = ")uRB";
      h[1] = "9HPM";
      h[2] = ":lFG";
      h[3] = "1r\u001ee~X:}\u000f*\u0003@)z\u0006c";
      h[4] = float.class;
      i[4] = "java/lang/Float";
      h[5] = "g@V=";
      h[6] = "t\u001d\u0016{";
      h[7] = "|\r(j";
      h[8] = "()@\u0005%";
      h[9] = ")\u0007[\u0011";
      h[10] = ")xaf";
      h[11] = "_\taFo)*)jI~fK'aBz<?";
      h[12] = "*@Yn";
      h[13] = "\u000b[x8";
      h[14] = "F+HT&\u0002X#R\u001bD\u001e_>";
      h[15] = "f~\u0007%]1mq\u0016j<?fz\u00120";
      h[16] = "\u001eM!c[j@M $;,'N?~E3G\u000een\u0003S\u001d\u00110u\u0001=Z\u0006 a;hKLg#UkWJ3\u001e\u0000?\u001cIdp\u0003#\u001a\u001dY\"\u0001-I\u0017?%\nbFwe/X<J\n<oP3'";
      h[17] = "T\u0017j/4I\u0006\u001ap\u007f\f\u0007iKl{2D\u0007Hp}fy";
      h[18] = "a`_Q+Mfl\u001a\u001aR:_6\u0007\u0000,\u0013?v]\u0010jsbh\u000b\u000fjC0e\u0011_RM01P\u0019lJ<t\u001b`";
      h[19] = "@5,\u0012Yc\u001e5-U9!ym/\u0011W+\u001a`o\u001d9cCw)\u000f\u0000=Cvno";
      h[20] = "XTR\u0011\u0010#U\u0014^\u007f\u001c@XTR\u0011\u0010#U\u0014^";
      h[21] = "\u0017L\u0003\u0011F\u0005\u0017\u0005\u0005IyU)\u0002\u0007\u0016\u0003_TESL\u001b>\u0018\u0005]\u0015INK]\u0003\u0013y";
      h[22] = "~=n#UR,0tsm\u0006CahwS_-btq\u0007b";
      h[23] = "jQBK[#4QC\f;}S\tAHUk0\u0004\u0001D;";
      h[24] = "KxDg.\u0000\u001e$\u0007sK]z|\u0012 zHD{\u001ee11K3\u0017#2\u0001\u001b>GcK";
      h[25] = "\u001479\u0003\u00155J78Du]-3.@Du\u00134\"\u0005\u000f\f\u00117?\u0010\u0015j\u0016<p\u001fu";
      h[26] = ">cV-ts~gS4J\u001b\u00030L !xmw[05B";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, gh.class.getClassLoader());
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            h[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  h[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(1092382833118081L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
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
            h[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(1092382833118081L, 0L);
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
                  h[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(1092382833118081L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 245 && var8 != 'M' && var8 != 'I' && var8 != 243) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'A') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 212) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 245) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'M') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'I') {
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
         throw new RuntimeException("a/gh" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
