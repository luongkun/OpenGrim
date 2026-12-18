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

public class pz {
   private static final vQ F;
   private static final vQ t;
   private final ZE E;
   private final Le I;
   private final Le H;
   private final Le r;
   private static final long a = odd.ke(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[26];
   private static final String[] c = new String[26];

   public pz(xA var1) {
      long var2 = a ^ 12126268216169L;
      super();
      this.E = new ZE();
      this.I = a<"c">(this.E, 0.0F, -2586274035703890425L, var2);
      this.H = a<"c">(this.E, 0.0F, -2587199271545785652L, var2);
      this.r = a<"c">(this.E, 0.0F, -2587199271545785652L, var2);
      a<"Þ">(this.I, a<"c">(var1, -2585636892010054932L, var2), -2586241579737831098L, var2);
      a<"Þ">(this.H, a<"c">(var1, -2586653795145744808L, var2), -2586241579737831098L, var2);
      a<"Þ">(this.r, a<"c">(var1, -2586707525184181386L, var2), -2586241579737831098L, var2);
   }

   public xA B(xA var1) {
      long var2 = a ^ 83728735011216L;
      a<"Þ">(this.I, a<"c">(var1, 1073193528172128277L, var2), F, 1072842474705188414L, var2);
      a<"Þ">(this.H, a<"c">(var1, 1072731038729448609L, var2), t, 1072842474705188414L, var2);
      a<"Þ">(this.r, a<"c">(var1, 1072819970338716047L, var2), t, 1072842474705188414L, var2);
      float var4 = a<"Þ">(a<"c">(this.I, 1072278539313598887L, var2), 0.0F, 1.0F, 1072439519161366645L, var2);
      float var5 = Math.max(0.0F, a<"c">(this.H, 1072278539313598887L, var2));
      float var6 = Math.max(0.0F, a<"c">(this.r, 1072278539313598887L, var2));
      return new xA(var5, a<"c">(var1, 1073238085895863356L, var2), var6, var4);
   }

   static {
      long var7 = a ^ 114698672038154L;
      a();
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var7 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var7 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 4729949370216058258L;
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
      long var9 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var10001 = -1;
      long var0 = var9;
      F = a<"Þ">(var0, a<"J">(7961911766653751725L, var7), 7960627467067039318L, var7);
      t = a<"Þ">(var0, a<"J">(7960249346683205459L, var7), 7960627467067039318L, var7);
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
         case 0 -> 38;
         case 1 -> 4;
         case 2 -> 52;
         case 3 -> 41;
         case 4 -> 13;
         case 5 -> 44;
         case 6 -> 30;
         case 7 -> 43;
         case 8 -> 22;
         case 9 -> 19;
         case 10 -> 62;
         case 11 -> 21;
         case 12 -> 35;
         case 13 -> 53;
         case 14 -> 63;
         case 15 -> 14;
         case 16 -> 49;
         case 17 -> 24;
         case 18 -> 59;
         case 19 -> 9;
         case 20 -> 6;
         case 21 -> 10;
         case 22 -> 20;
         case 23 -> 33;
         case 24 -> 45;
         case 25 -> 15;
         case 26 -> 17;
         case 27 -> 12;
         case 28 -> 40;
         case 29 -> 26;
         case 30 -> 28;
         case 31 -> 46;
         case 32 -> 31;
         case 33 -> 29;
         case 34 -> 56;
         case 35 -> 7;
         case 36 -> 8;
         case 37 -> 32;
         case 38 -> 23;
         case 39 -> 11;
         case 40 -> 58;
         case 41 -> 42;
         case 42 -> 34;
         case 43 -> 48;
         case 44 -> 18;
         case 45 -> 60;
         case 46 -> 57;
         case 47 -> 50;
         case 48 -> 2;
         case 49 -> 39;
         case 50 -> 3;
         case 51 -> 55;
         case 52 -> 0;
         case 53 -> 61;
         case 54 -> 54;
         case 55 -> 47;
         case 56 -> 27;
         case 57 -> 1;
         case 58 -> 16;
         case 59 -> 36;
         case 60 -> 51;
         case 61 -> 37;
         case 62 -> 5;
         default -> 25;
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
      b[0] = "E#r\u0019";
      b[1] = float.class;
      c[1] = "java/lang/Float";
      b[2] = "yYq\u0007";
      b[3] = "\u007f\u000f\u001bH";
      b[4] = "C\fp";
      b[5] = void.class;
      c[5] = "java/lang/Void";
      b[6] = "\u000b-\u00124";
      b[7] = "NK.m";
      b[8] = "\u001b<\u0018V";
      b[9] = "i]\u0004O";
      b[10] = long.class;
      c[10] = "java/lang/Long";
      b[11] = "\u001d\"TO";
      b[12] = "\u0019LoG^\u001b\u0012C~\b?\u0015\u0019HzR";
      b[13] = "kM% 4N+\u0015,w_{VO-lnMi\u000fg`>";
      b[14] = ">\u001dC\u0000pR,\nGc\u0005ch\\U\u0002q\u0007kZ]RN";
      b[15] = "<KPa\u0019\u001c.\\T\u0002E-j\nFc\u0018Ii\fN3'";
      b[16] = "YYY\u001501KN]vQ\u0000\u000f\u0018O\u00171d\f\u001eGG\u000e";
      b[17] = "\u0010\u0014=]{~\u0002\u00039>\u000fOFU+_z+ES#\u000fE";
      b[18] = "H\u0010a\u001a-5\u001fRv\u0011W\u0002qQuF+pK\u001atBlOHQa@h+KWi\u0010Wu\u0000\u000f%\u0011&3\u001dSq!l3\u0014\u0006yQ(uO\u0017\u0018";
      b[19] = "4R}A2\u001b:\u0016s\u0012Vx\n\u0012\"K9Op\u0010qS*!7Wc\u001c;\u001ew\u001doLV\u001fuOsIl\u00111A -";
      b[20] = "q$ld<\n2djk_\nM,i#>K)/o+ntt/*;`\u0010w)\"k_Mwl2e;NqdbZfN4tl>eH<$S";
      b[21] = "CA\u0015WB{\u0003\u0019\u001c\u0000)j~C\u001d\u001b\u0018xA\u0003W\u0017H";
      b[22] = "F\u001b+X2\\\u0011Y<SHl\u007fZ?\u00044\u0019E\u0011>\u0000s&FZ+\u0002wBE\\#RH\u001d\u0003\u0005?\u00028YE^.c";
      b[23] = "yY!Os#|ZcMJdF\u001d'R+ \"\u001e!Z{\u001f|IzWu%7H~\u0010J";
      b[24] = "aRnP\u0003\u0013dQ,R:\u007f^\u0016hM[\u0010:\u0015nE\u000b/dB5H\u0005\u0015/C1\u000f:";
      b[25] = "WFt\n\u0002\u0005\u001cGpM=sm\u0012)\u000f\\\u0000\t\u0011/\u0007\f?";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, pz.class.getClassLoader());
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
            var12 = b(858604367498400L, 0L);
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
            var23 = b(858604367498400L, 0L);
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
            var23 = b(858604367498400L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 206 && var8 != 202 && var8 != 'J' && var8 != 'C') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'c') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 222) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 206) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 202) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'J') {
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
         throw new RuntimeException("a/pz" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
