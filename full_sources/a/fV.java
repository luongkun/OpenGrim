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

public record fV(double J2, double Jh, double Jg, double Jt, double JG, double J6) {
   private static final long a = odd.gP(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[21];
   private static final String[] c = new String[21];

   public fV(double J2, double Jh, double Jg, double Jt, double JG, double J6) {
      if (!(J2 > Jt) && !(Jh > JG) && !(Jg > J6)) {
         this.J2 = J2;
         this.Jh = Jh;
         this.Jg = Jg;
         this.Jt = Jt;
         this.JG = JG;
         this.J6 = J6;
      } else {
         throw new IllegalArgumentException((String)null);
      }
   }

   public static fV t(List<cI> var0) {
      long var1 = a ^ 31356311680159L;
      if (var0.isEmpty()) {
         throw new IllegalArgumentException((String)null);
      }

      cI var3 = (cI)var0.getFirst();
      cI var4 = var3;

      for (int var5 = 1; var5 < var0.size(); var5++) {
         var3 = a<"ö">(var3, (cI)var0.get(var5), -2137160539197272176L, var1);
         var4 = a<"ö">(var4, (cI)var0.get(var5), -2138763740113169280L, var1);
      }

      return new fV(
         a<"ö">(var3, -2137994156258321334L, var1),
         a<"ö">(var3, -2137245860906581220L, var1),
         a<"ö">(var3, -2137230202625540466L, var1),
         a<"ö">(var4, -2137994156258321334L, var1),
         a<"ö">(var4, -2137245860906581220L, var1),
         a<"ö">(var4, -2137230202625540466L, var1)
      );
   }

   public static fV U(float[] var0) {
      if (var0.length < 3) {
         int var10002 = var0.length;
         throw new IllegalArgumentException((String)null);
      }

      double var1 = var0[0];
      double var3 = var0[1];
      double var5 = var0[2];
      double var7 = var1;
      double var9 = var3;
      double var11 = var5;

      for (byte var13 = 3; var13 < var0.length; var13 += 3) {
         var1 = Math.min(var1, var0[var13]);
         var3 = Math.min(var3, var0[var13 + 1]);
         var5 = Math.min(var5, var0[var13 + 2]);
         var7 = Math.max(var7, var0[var13]);
         var9 = Math.max(var9, var0[var13 + 1]);
         var11 = Math.max(var11, var0[var13 + 2]);
      }

      return new fV(var1, var3, var5, var7, var9, var11);
   }

   public cI e() {
      return new cI(this.J2, this.Jh, this.Jg);
   }

   public cI x() {
      return new cI(this.Jt, this.JG, this.J6);
   }

   public cI D() {
      return new cI((this.J2 + this.Jt) * 0.5, (this.Jh + this.JG) * 0.5, (this.Jg + this.J6) * 0.5);
   }

   public cI P() {
      return new cI(this.Jt - this.J2, this.JG - this.Jh, this.J6 - this.Jg);
   }

   public fV O(fV var1) {
      return new fV(
         Math.min(this.J2, var1.J2),
         Math.min(this.Jh, var1.Jh),
         Math.min(this.Jg, var1.Jg),
         Math.max(this.Jt, var1.Jt),
         Math.max(this.JG, var1.JG),
         Math.max(this.J6, var1.J6)
      );
   }

   public fV k(double var1) {
      return new fV(this.J2 - var1, this.Jh - var1, this.Jg - var1, this.Jt + var1, this.JG + var1, this.J6 + var1);
   }

   public boolean O(cI var1) {
      long var2 = a ^ 462272612763L;
      return a<"ö">(var1, 2256388399643844942L, var2) >= this.J2
         && a<"ö">(var1, 2256388399643844942L, var2) <= this.Jt
         && a<"ö">(var1, 2257120185543867928L, var2) >= this.Jh
         && a<"ö">(var1, 2257120185543867928L, var2) <= this.JG
         && a<"ö">(var1, 2257170495756387210L, var2) >= this.Jg
         && a<"ö">(var1, 2257170495756387210L, var2) <= this.J6;
   }

   public fV T(CJ5 var1) {
      long var2 = a ^ 130770611182122L;
      double var4 = this.J2 * 0.5 + this.Jt * 0.5;
      double var6 = this.Jh * 0.5 + this.JG * 0.5;
      double var8 = this.Jg * 0.5 + this.J6 * 0.5;
      double var10 = this.Jt * 0.5 - this.J2 * 0.5;
      double var12 = this.JG * 0.5 - this.Jh * 0.5;
      double var14 = this.J6 * 0.5 - this.Jg * 0.5;
      double var16 = a<"ö">(var1, -3683025579376819724L, var2) * var4
         + a<"ö">(var1, -3683043968875366107L, var2) * var6
         + a<"ö">(var1, -3683463667933532941L, var2) * var8
         + a<"ö">(var1, -3682728289586252776L, var2);
      double var18 = a<"ö">(var1, -3683104102936967283L, var2) * var4
         + a<"ö">(var1, -3682848243524578637L, var2) * var6
         + a<"ö">(var1, -3683387339460140721L, var2) * var8
         + a<"ö">(var1, -3682676811116958469L, var2);
      double var20 = a<"ö">(var1, -3683537665654950121L, var2) * var4
         + a<"ö">(var1, -3682774841075979814L, var2) * var6
         + a<"ö">(var1, -3683197519521965101L, var2) * var8
         + a<"ö">(var1, -3682494850397037313L, var2);
      double var22 = Math.abs(a<"ö">(var1, -3683025579376819724L, var2)) * var10
         + Math.abs(a<"ö">(var1, -3683043968875366107L, var2)) * var12
         + Math.abs(a<"ö">(var1, -3683463667933532941L, var2)) * var14;
      double var24 = Math.abs(a<"ö">(var1, -3683104102936967283L, var2)) * var10
         + Math.abs(a<"ö">(var1, -3682848243524578637L, var2)) * var12
         + Math.abs(a<"ö">(var1, -3683387339460140721L, var2)) * var14;
      double var26 = Math.abs(a<"ö">(var1, -3683537665654950121L, var2)) * var10
         + Math.abs(a<"ö">(var1, -3682774841075979814L, var2)) * var12
         + Math.abs(a<"ö">(var1, -3683197519521965101L, var2)) * var14;
      return new fV(var16 - var22, var18 - var24, var20 - var26, var16 + var22, var18 + var24, var20 + var26);
   }

   static {
      a();
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      }

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 23;
         case 1 -> 3;
         case 2 -> 34;
         case 3 -> 7;
         case 4 -> 41;
         case 5 -> 26;
         case 6 -> 51;
         case 7 -> 25;
         case 8 -> 59;
         case 9 -> 50;
         case 10 -> 4;
         case 11 -> 61;
         case 12 -> 39;
         case 13 -> 63;
         case 14 -> 18;
         case 15 -> 12;
         case 16 -> 56;
         case 17 -> 37;
         case 18 -> 47;
         case 19 -> 22;
         case 20 -> 44;
         case 21 -> 58;
         case 22 -> 16;
         case 23 -> 40;
         case 24 -> 52;
         case 25 -> 14;
         case 26 -> 21;
         case 27 -> 45;
         case 28 -> 38;
         case 29 -> 42;
         case 30 -> 27;
         case 31 -> 30;
         case 32 -> 19;
         case 33 -> 35;
         case 34 -> 36;
         case 35 -> 6;
         case 36 -> 5;
         case 37 -> 9;
         case 38 -> 2;
         case 39 -> 0;
         case 40 -> 20;
         case 41 -> 49;
         case 42 -> 8;
         case 43 -> 10;
         case 44 -> 55;
         case 45 -> 33;
         case 46 -> 53;
         case 47 -> 48;
         case 48 -> 24;
         case 49 -> 54;
         case 50 -> 43;
         case 51 -> 11;
         case 52 -> 29;
         case 53 -> 1;
         case 54 -> 46;
         case 55 -> 13;
         case 56 -> 62;
         case 57 -> 15;
         case 58 -> 28;
         case 59 -> 17;
         case 60 -> 32;
         case 61 -> 31;
         case 62 -> 57;
         default -> 60;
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

      c[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      b[0] = "A?\f^";
      b[1] = double.class;
      c[1] = "java/lang/Double";
      b[2] = "`(\u0004F\u0003";
      b[3] = "\u001863<\u0007j\u00139\"sfd\u00182&)";
      b[4] = "]vJ\b\u000e\u0014YtJh|\u0004d=AY]\u0004\u001dmF\bGj";
      b[5] = "3s\u001f2]\nl7\u0003aa%[\u000fBeP\u000bdv\u0012b\u0001\u0011\n";
      b[6] = "TF\u0001c\u0018\u001c\u000b\u0002\u001d0$3\u001d:\\4\u0015\u001d\u0003C\f3D\u0007m";
      b[7] = "Gx8z~}\u0018<$)BR\u001f\u0004e-s|\u0010}5*\"f~";
      b[8] = "d\u0007n]xE`\u0005n=\u0004;d\u0007n]xE`\u0005n=xI?\u00155C|K?u";
      b[9] = "XZA;>G\\XA[Lga\u0011JjmW\u0018AM;w9";
      b[10] = "5S2\"C\u001fj\u0017.q\u007f05/ouN\u001ebV?r\u001f\u0004\f";
      b[11] = "\u000f2\n\u001fN2Pv\u0016Lr\u001d\u000eNWHC3X7\u0007O\u0012)6";
      b[12] = "OT)8\rp\u0010\u00105k1_L(to\u0000q\u0018Q$hQkv";
      b[13] = "\\a\r^T9\u0003%\u0011\rh\u0016,\u001dP\tY8\u000bd\u0000\u000e\b\"e";
      b[14] = "\t9/\u001f.P\r;/\u007f\\`0r$N}@I\"#\u001fg.";
      b[15] = "`h[\u001e(P?,GM\u0014\u007f\u0005\u0014\u0006I%Q7mVNtKY";
      b[16] = "3+5\u0014\u0017plo)G+_WWhC\u001aqd.8DKk\n";
      b[17] = "^|?\u001dx0\u00018#ND\u001f?\u0000bJu1\ty2M$+g";
      b[18] = "t\u000b|`\u0003q+O`3?^#w!7\u000ep#\u000eq0_jM";
      b[19] = ">LIe`O:NI\u0005\u00121>LIe`O:NI\u0005`Ce^\u0012{dAe>";
      b[20] = "Fu]\nM\u001b\u00191AYq4\u0002\t\u0000]@\u001a\u0011pPZ\u0011\u0000\u007f";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, fV.class.getClassLoader());
            b[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = b(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            b[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  b[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(278662580957890L, 0L);
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = b(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = a(var23, var10, var15, var13, var14);
         if (var26 != null) {
            b[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(278662580957890L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = b(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  b[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(278662580957890L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'R' && var8 != 'h' && var8 != 225 && var8 != 'P') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 246) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'Y') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'R') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'h') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 225) {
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

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/fV" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
