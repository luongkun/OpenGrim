package a;

import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.VarHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

class wx {
   private static final VarHandle y;
   private final CharSequence j;
   private int[] t;
   private int D;
   private static final long a = odd.jT(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] c = new Object[13];
   private static final String[] d = new String[13];

   wx(long var1) {
      var1 = a ^ var1;
      super();
      this.j = new xD(this);
      this.t = new int[(int)b];
   }

   CharSequence I(Object[] var1) {
      long var2 = (Long)var1[3];
      int var7 = (Integer)var1[2];
      var2 = a ^ var2;
      long var8 = var2 ^ 99112400723948L;
      long var10 = var2 ^ 7178506198640L;
      Object[] var10004 = new Object[]{null, var7};
      var10004[0] = var8;
      a<"ç">(this, var10004, -7876137248260054483L, var2);
      MemorySegment.copy((MemorySegment)var1[0], ValueLayout.JAVA_INT_UNALIGNED, (Long)var1[1], this.t, 0, var7);
      var10004 = new Object[]{null, var7};
      var10004[0] = var10;
      return a<"ç">(this, var10004, -7875672081526028226L, var2);
   }

   CharSequence V(Object[] var1) {
      int var4 = (Integer)var1[2];
      int var5 = (Integer)var1[1];
      byte[] var6 = (byte[])var1[0];
      long var2 = (Long)var1[3];
      var2 = a ^ var2;
      long var7 = var2 ^ 916527938452L;
      long var9 = var2 ^ 101663527254536L;
      String[] var10000 = a<"Ö">(-663211353312546295L, var2);
      Object[] var10005 = new Object[]{null, var4};
      var10005[0] = var7;
      a<"ç">(this, var10005, -663704697980402091L, var2);
      Objects.checkFromIndexSize(var5, 4 * var4, var6.length);
      String[] var11 = var10000;
      int var12 = 0;

      label31:
      while (true) {
         if (var12 < var4) {
            do {
               try {
                  var15 = this;
                  if (var2 <= 1L) {
                     return a<"ç">(this, var11, -663252862757999546L, var2);
                  }

                  if (var11 != null) {
                     break label31;
                  }

                  this.t[var12] = (int)y.get((byte[])var6, (int)(var5 + 4 * var12));
                  var12++;
                  if (var11 == null) {
                     continue label31;
                  }
               } catch (Pl var13) {
                  throw a<"Ö">(var13, -663318224795049007L, var2);
               }
            } while (var2 < 1L);
         }

         var15 = this;
         break;
      }

      Object[] var10004 = new Object[]{null, var4};
      var10004[0] = var9;
      return a<"ç">(var15, var10004, -663252862757999546L, var2);
   }

   private void o(Object[] var1) {
      long var2 = (Long)var1[0];
      int var4 = (Integer)var1[1];
      var2 = a ^ var2;

      try {
         if (var4 > this.t.length) {
            Arrays.fill(this.t, 0);
            this.t = new int[Math.max(var4, 2 * this.t.length)];
         }
      } catch (Pl var5) {
         throw a<"Ö">(var5, -1188570060593136997L, var2);
      }
   }

   private CharSequence b(Object[] var1) {
      long var2 = (Long)var1[0];
      int var4 = (Integer)var1[1];
      var2 = a ^ var2;

      try {
         if (var4 < this.D) {
            Arrays.fill(this.t, var4, this.D, 0);
         }
      } catch (Pl var5) {
         throw a<"Ö">(var5, 3322818081961655047L, var2);
      }

      this.D = var4;
      return this.j;
   }

   static {
      a();
      long var0 = a ^ 92645059187782L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -728617775179030194L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)(var4 >>> 56),
            (byte)(var4 >>> 48),
            (byte)(var4 >>> 40),
            (byte)(var4 >>> 32),
            (byte)(var4 >>> 24),
            (byte)(var4 >>> 16),
            (byte)(var4 >>> 8),
            (byte)var4
         }
      );
      long var7 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var10001 = -1;
      b = var7;
      y = MethodHandles.byteArrayViewVarHandle(int[].class, ByteOrder.LITTLE_ENDIAN);
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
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
         case 0 -> 2;
         case 1 -> 51;
         case 2 -> 10;
         case 3 -> 6;
         case 4 -> 37;
         case 5 -> 60;
         case 6 -> 17;
         case 7 -> 57;
         case 8 -> 46;
         case 9 -> 7;
         case 10 -> 14;
         case 11 -> 4;
         case 12 -> 35;
         case 13 -> 36;
         case 14 -> 25;
         case 15 -> 20;
         case 16 -> 43;
         case 17 -> 38;
         case 18 -> 13;
         case 19 -> 30;
         case 20 -> 58;
         case 21 -> 62;
         case 22 -> 53;
         case 23 -> 44;
         case 24 -> 63;
         case 25 -> 8;
         case 26 -> 49;
         case 27 -> 52;
         case 28 -> 61;
         case 29 -> 15;
         case 30 -> 55;
         case 31 -> 21;
         case 32 -> 33;
         case 33 -> 22;
         case 34 -> 56;
         case 35 -> 16;
         case 36 -> 28;
         case 37 -> 41;
         case 38 -> 23;
         case 39 -> 18;
         case 40 -> 0;
         case 41 -> 19;
         case 42 -> 42;
         case 43 -> 12;
         case 44 -> 26;
         case 45 -> 48;
         case 46 -> 1;
         case 47 -> 27;
         case 48 -> 50;
         case 49 -> 47;
         case 50 -> 59;
         case 51 -> 24;
         case 52 -> 3;
         case 53 -> 40;
         case 54 -> 34;
         case 55 -> 31;
         case 56 -> 29;
         case 57 -> 45;
         case 58 -> 32;
         case 59 -> 5;
         case 60 -> 9;
         case 61 -> 54;
         case 62 -> 11;
         default -> 39;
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

   private static void a() {
      c[0] = "4/\u000f_";
      c[1] = "kL.\u0007";
      c[2] = "qK1M\u0001.\u0004k:B\u0010aee1I\u0014;\u0011";
      c[3] = "\r\"&F?a\u0006-7\tRe\u00061\u0003B`x\u0002-3B";
      c[4] = "\u00117i~";
      c[5] = "N\u0013?q@/;34~Q`F+'yX).";
      c[6] = "\u000b\u001e1\u0011)\u0001~>:\u001e8N\u001f01\u0015<\u0014k";
      c[7] = void.class;
      d[7] = "java/lang/Void";
      c[8] = ":sH5]81|Yz<6:w] ";
      c[9] = "S=RD)~\rzE\u007fz\u0001Z?QEn1\u0002xK\u0004\u00138Yo\u0001\u0002#`\u001eu@\u007f";
      c[10] = "Poh6\u0006y\u000e(\u007f\rV\u0006\\/f0^\u007f\u001a&l|<<\u0005({c\u0007:Yo?\r";
      c[11] = "=\\L;iDx\u0019Un\u000ew\u0006[Hxp\u0005e\u001bH0e5";
      c[12] = "]Zt\u0014\u000e\u0000\u0003\u001dc/S\u007fQ\u001az\u0012V\u0006\u0017\u0013p^4C\u0013\\tBJE\u000f\tl/";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, wx.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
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
            var12 = b(628142104069741L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(628142104069741L, 0L);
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
            var23 = b(628142104069741L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'c' && var8 != 'z' && var8 != 'y' && var8 != 225) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 231) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 214) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'c') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'z') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'y') {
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
         throw new RuntimeException("a/wx" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
