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

public class SH extends _A<BQ> {
   public static final SH P;
   private static final long a = odd.PY(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final Object[] c = new Object[20];
   private static final String[] d = new String[20];

   private SH(long var1) {
      var1 = a ^ var1;
      super(new QR(b, List.of(), List.of()), BQ.class);
   }

   @Override
   public List<_A<?>> y() {
      return List.of();
   }

   public boolean M(BQ var1, int var2) {
      long var3 = a ^ 95103746260684L;
      throw a<"l">(this, var2, a<"a">(-7152096197120887010L, var3), -7151740380736504118L, var3);
   }

   public int J(BQ var1, int var2) {
      long var3 = a ^ 47636260499211L;
      throw a<"l">(this, var2, a<"a">(970967938898020426L, var3), 970691951424941837L, var3);
   }

   public float J(BQ var1, int var2) {
      long var3 = a ^ 115399032453886L;
      throw a<"l">(this, var2, a<"a">(-7454236597705673646L, var3), -7454068125110682888L, var3);
   }

   public CharSequence e(BQ var1, int var2) {
      long var3 = a ^ 20812216350261L;
      throw a<"l">(this, var2, a<"a">(-7762210083951940551L, var3), -7762324968831830477L, var3);
   }

   public Object P(BQ var1, int var2) {
      long var3 = a ^ 7905743937534L;
      throw a<"l">(this, var2, a<"a">(-4789010035777756435L, var3), -4787964892484329480L, var3);
   }

   static {
      long var3 = a ^ 48954331081535L;
      long var5 = var3 ^ 19602834806859L;
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var3 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var3 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var2 = var0.doFinal("\u0096|Ò\fÝ¥;\u0006".getBytes("ISO-8859-1"));
      String var7 = a(var2).intern();
      byte var10001 = -1;
      b = var7;
      P = new SH(var5);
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
         case 1 -> 10;
         case 2 -> 34;
         case 3 -> 26;
         case 4 -> 18;
         case 5 -> 31;
         case 6 -> 1;
         case 7 -> 11;
         case 8 -> 22;
         case 9 -> 44;
         case 10 -> 60;
         case 11 -> 3;
         case 12 -> 37;
         case 13 -> 12;
         case 14 -> 48;
         case 15 -> 47;
         case 16 -> 8;
         case 17 -> 9;
         case 18 -> 16;
         case 19 -> 15;
         case 20 -> 58;
         case 21 -> 63;
         case 22 -> 62;
         case 23 -> 57;
         case 24 -> 23;
         case 25 -> 50;
         case 26 -> 28;
         case 27 -> 13;
         case 28 -> 20;
         case 29 -> 14;
         case 30 -> 61;
         case 31 -> 38;
         case 32 -> 55;
         case 33 -> 40;
         case 34 -> 52;
         case 35 -> 0;
         case 36 -> 24;
         case 37 -> 32;
         case 38 -> 4;
         case 39 -> 33;
         case 40 -> 36;
         case 41 -> 2;
         case 42 -> 54;
         case 43 -> 42;
         case 44 -> 17;
         case 45 -> 39;
         case 46 -> 27;
         case 47 -> 56;
         case 48 -> 46;
         case 49 -> 6;
         case 50 -> 43;
         case 51 -> 45;
         case 52 -> 5;
         case 53 -> 35;
         case 54 -> 59;
         case 55 -> 25;
         case 56 -> 53;
         case 57 -> 19;
         case 58 -> 51;
         case 59 -> 21;
         case 60 -> 41;
         case 61 -> 29;
         case 62 -> 7;
         default -> 30;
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
      c[0] = "&:\u0014f";
      c[1] = "4\u0013Zu";
      c[2] = int.class;
      d[2] = "java/lang/Integer";
      c[3] = float.class;
      d[3] = "java/lang/Float";
      c[4] = "up\u0004j";
      c[5] = "_rJ5\u000e[T}[zrB[gU9ErMpY$T^Z}";
      c[6] = "\u0011$\u0012Png\u001a+\u0003\u001f\u000fi\u0011 \u0007E";
      c[7] = "<UjxD\u00107Z{7)\u00147FO|\u001b\t3Z\u007f|";
      c[8] = boolean.class;
      d[8] = "java/lang/Boolean";
      c[9] = "H{\u0003\u0010:\u000bO,[\u001eT=sx\u0004F=\u000e\u0018\u007fS\u001e3";
      c[10] = ";-\u0010XI\u0019<zHV'\u000b\u0000.\u0017\u000eN\u001ck)@V@";
      c[11] = "A.\u0005Y;gFy]WUOz-\u0002\u000f<b\u0011*UW2";
      c[12] = "+q'bKS,&\u007fl%W\u0010r 4LV{uwlB";
      c[13] = "\t\u000bV\u0019fb\u001b\u0017Ua@\u001a\u001cU[\u000ed'\n\u001eCa!w\b\fMYcv\u0007\u001e)]aq\u001d\u0003Y\u0007)+\u0018o";
      c[14] = "5\b6\u0014B/'\u00145lyW V;\u0003@j6\u001d#l\u0005:4\u000f-TG;;\u001dIR\u0001l7\ry\fDo=l";
      c[15] = "u\u0005\u001d[o;g\u0019\u001e#rC \f\u000f@u{b\r\u0000R\u0011x!^\u000bMz\u007fv\u0006\u0005#-{s\u0001_Fj,#Zb";
      c[16] = "8toI;b*hl1\u0007\u001a-*b^9';az1|w9st\t>v6a\u0010\u000b sdsnU4pn\u0010";
      c[17] = "\u0007\u0000Z#V6\u0000W\u0002-8\u0017<\u0003]uQ3W\u0004\n-_";
      c[18] = "{||\u000fPui`\u007fwC\rn\"q\u0018R0xiiw\u0017`z{gOUaui\u0003K^tk$o\u0011P3i\u0018";
      c[19] = "SU]c\t`AI^\u001b5\u0018F\u000bPt\u000b%P@H\u001bNuRRF#\ft]@\"\"\u001au\\U\u001a`\u001bzN1";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, SH.class.getClassLoader());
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
            var12 = f(480584316367794L, 0L);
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
            var23 = f(480584316367794L, 0L);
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
            var23 = f(480584316367794L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'R' && var8 != 'Z' && var8 != 'a' && var8 != 'E') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'l') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'p') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'R') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'Z') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'a') {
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
         throw new RuntimeException("a/SH" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
