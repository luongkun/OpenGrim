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

public class Wf {
   private volatile pd w;
   private volatile iZ M;
   private final t3 L;
   private Cl H;
   private static String[] R;
   private static final long a = odd.Pw(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[17];
   private static final String[] c = new String[17];

   public Wf() {
      long var1 = a ^ 84494872031655L;
      super();
      this.w = a<"Ô">(7668257698760092852L, var1);
      this.M = iZ.a;
      this.L = new t3(this.w);
      this.H = a<"¤">(this.L, this.w, 7669030209558453591L, var1);
   }

   public pd e() {
      return this.w;
   }

   public void O(pd var1) {
      this.w = var1;
   }

   public iZ G() {
      return this.M;
   }

   public void b(iZ var1) {
      this.M = var1;
   }

   public void C() {
      long var1 = a ^ 90558243299378L;
      this.H = a<"¤">(this.L, this.w, 4321415857638067394L, var1);
   }

   public pD P() {
      return this.H.Wm();
   }

   public pD c() {
      return this.H.Wn();
   }

   public pD u() {
      return this.H.WQ();
   }

   public pD n() {
      return this.H.Wh();
   }

   public pD e() {
      return this.H.Wr();
   }

   public od M() {
      long var1 = a ^ 30835693186774L;
      return a<"¤">(a<"Ô">(-5395889674632221362L, var1), 0.18F, -5396109762410559876L, var1);
   }

   public od t() {
      long var1 = a ^ 86820381482279L;
      return a<"¤">(a<"Ô">(499210478255185455L, var1), 0.1F, 498905874030851469L, var1);
   }

   public float X() {
      return this.H.Y8();
   }

   public float W() {
      return this.H.Yr();
   }

   public float M() {
      return this.H.YP();
   }

   public float A() {
      return this.H.Yg();
   }

   public float I() {
      return this.H.Yt();
   }

   public float t() {
      return this.H.Yc();
   }

   public float d() {
      return this.H.Ye();
   }

   public pD U() {
      return this.H.WY();
   }

   public float D() {
      return this.H.Yq();
   }

   public od d() {
      return this.H.eh();
   }

   public static void F(String[] var0) {
      R = var0;
   }

   public static String[] p() {
      return R;
   }

   static {
      long var0 = a ^ 116245472852543L;
      a();
      if (a<"æ">(-2164825209619878681L, var0) == null) {
         a<"æ">(new String[2], -2165094397979792108L, var0);
      }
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
         case 1 -> 13;
         case 2 -> 12;
         case 3 -> 58;
         case 4 -> 44;
         case 5 -> 40;
         case 6 -> 18;
         case 7 -> 47;
         case 8 -> 2;
         case 9 -> 22;
         case 10 -> 4;
         case 11 -> 57;
         case 12 -> 52;
         case 13 -> 53;
         case 14 -> 38;
         case 15 -> 31;
         case 16 -> 15;
         case 17 -> 42;
         case 18 -> 5;
         case 19 -> 25;
         case 20 -> 16;
         case 21 -> 48;
         case 22 -> 1;
         case 23 -> 24;
         case 24 -> 11;
         case 25 -> 55;
         case 26 -> 45;
         case 27 -> 29;
         case 28 -> 63;
         case 29 -> 49;
         case 30 -> 3;
         case 31 -> 34;
         case 32 -> 30;
         case 33 -> 43;
         case 34 -> 56;
         case 35 -> 26;
         case 36 -> 28;
         case 37 -> 35;
         case 38 -> 54;
         case 39 -> 6;
         case 40 -> 50;
         case 41 -> 51;
         case 42 -> 41;
         case 43 -> 0;
         case 44 -> 27;
         case 45 -> 32;
         case 46 -> 19;
         case 47 -> 21;
         case 48 -> 8;
         case 49 -> 59;
         case 50 -> 10;
         case 51 -> 17;
         case 52 -> 61;
         case 53 -> 62;
         case 54 -> 39;
         case 55 -> 20;
         case 56 -> 36;
         case 57 -> 7;
         case 58 -> 60;
         case 59 -> 37;
         case 60 -> 14;
         case 61 -> 46;
         case 62 -> 33;
         default -> 9;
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
      b[0] = "9#\r\u0011";
      b[1] = "E\r\th\u0004\u00130-\u0002g\u0015\\M5\u0011`\u001c\u0015%";
      b[2] = void.class;
      c[2] = "java/lang/Void";
      b[3] = "'0%\u0013\u001e\tR\u0010.\u001c\u000fF/\b=\u001b\u0006\u000fG";
      b[4] = "\fTRS";
      b[5] = "\tv[\u001e";
      b[6] = "\u0003f^@";
      b[7] = "g:1\u0012";
      b[8] = double.class;
      c[8] = "java/lang/Double";
      b[9] = "!!y+\u001fr*.hd~|!%l>";
      b[10] = "\\S\u001c%hp]]C4\u000eAa\u000fCqd{\f\u000eM.u";
      b[11] = "G\r<dI\u0002AXo(8\u0014|\rx=\\\u000b\u0002\u000e\u007f?Rr@Zk&@\u0002CNo'8";
      b[12] = "5O\b%b;kM\u0017\u001aEE3Z\u0002's#gM\tk\u000b|oVS`m5s\u000f\u0000\u001a";
      b[13] = "N>I\u0002IFO0\u0016\u0013/Hsb\u0014T\u0011EI%\u000b\u0019J+N>I\u0002IFO0\u0016\u0013/";
      b[14] = "#UI3iB\"[\u0016\"\u000f~\u001e\t\u0016geIs\b\u00188t";
      b[15] = "y?z\u0014<%'=e+-[\u007f*p\u0016-=+={ZU";
      b[16] = "T$I\u0006\u0014EW#K\bm{obP\u0006\tB\u0011aW\u0004\u0007";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, Wf.class.getClassLoader());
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
            var12 = b(686473108158557L, 0L);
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
            var23 = b(686473108158557L, 0L);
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
            var23 = b(686473108158557L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'f' && var8 != 249 && var8 != 212 && var8 != 203) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 164) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 230) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'f') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 249) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 212) {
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
         throw new RuntimeException("a/Wf" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
