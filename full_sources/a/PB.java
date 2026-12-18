package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class PB extends PC<CJi> {
   public static final PB w;
   private static final long a = odd.An(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[22];
   private static final String[] g = new String[22];

   private PB(long var1, byte var3) {
      long var4 = (var1 << 8 | (long)var3 << 56 >>> 56) ^ a;
      super(
         new ma(
            a<"t">(30229, 9017572418515699088L ^ var4),
            List.of(
               new CNr(
                  a<"t">(19290, 6654678024705095902L ^ var4),
                  new lR(b<"V">(8299754845205285924L, var4), a<"t">(1869, 8729201578361386187L ^ var4), false),
                  false
               )
            ),
            List.of(),
            List.of()
         ),
         CJi.class
      );
   }

   @Override
   public List<_A<?>> s() {
      long var1 = a ^ 19528192320515L;
      return List.of(b<"V">(8393320950883913340L, var1));
   }

   public HQ T(CJi var1, int var2) {
      long var3 = a ^ 31505790724630L;

      try {
         switch (var2) {
            case 0:
               return b<"q">(var1, -402514466056610465L, var3);
         }
      } catch (Pl var5) {
         throw b<"Ú">(var5, -402642785659414156L, var3);
      }

      throw b<"à">(this, var2, -402755789095474541L, var3);
   }

   public void o(CJi var1, int var2, DA var3) {
      long var4 = a ^ 27781780120459L;
      switch (var2) {
         default:
            throw b<"à">(this, var2, -5479845700532590702L, var4);
      }
   }

   public Object w(CJi var1, int var2) {
      long var3 = a ^ 2853190008372L;
      throw b<"à">(this, var2, 7947200861610908040L, var3);
   }

   static {
      long var9 = a ^ 49048260401450L;
      long var11 = (var9 ^ 71404010547719L) >>> 8;
      int var13 = (int)((var9 ^ 71404010547719L) << 56 >>> 56);
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[3];
      int var5 = 0;
      String var4 = "\u001eôþ3\u0012}\b\u0010Í\u008a\u0010ÀÕðês ÝæØ\u00ad\u0010\u0000\u0011cC\u008b¡\u009f\u0095#E\u0080\u0093\u0019z9\u0095(p\u00ad8RÁI\r°êÀ \u001b)Öi3\u009elº¿Xx:ÇÙkh1¯|b\u0080âéë[\u0081\u0000\u0080ßöÓ\u009f";
      int var6 = "\u001eôþ3\u0012}\b\u0010Í\u008a\u0010ÀÕðês ÝæØ\u00ad\u0010\u0000\u0011cC\u008b¡\u009f\u0095#E\u0080\u0093\u0019z9\u0095(p\u00ad8RÁI\r°êÀ \u001b)Öi3\u009elº¿Xx:ÇÙkh1¯|b\u0080âéë[\u0081\u0000\u0080ßöÓ\u009f"
         .length();
      char var3 = 16;
      int var2 = -1;

      while (true) {
         byte[] var8 = var0.doFinal(var4.substring(++var2, var2 + var3).getBytes("ISO-8859-1"));
         String var16 = a(var8).intern();
         byte var10001 = -1;
         var7[var5++] = var16;
         if ((var2 += var3) >= var6) {
            b = var7;
            c = new ConcurrentHashMap();
            w = new PB(var11, (byte)var13);
            return;
         }

         var3 = var4.charAt(var2);
      }
   }

   private static Pl a(Pl var0) {
      return var0;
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 169;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])e.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/PB", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = b[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = c.putIfAbsent(var10, var13);
      if (var10000 == null) {
         var10000 = var13;
      }

      return (String)var10000;
   }

   private static String a(int var0, long var1, String var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/PB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 55;
         case 1 -> 33;
         case 2 -> 11;
         case 3 -> 6;
         case 4 -> 39;
         case 5 -> 47;
         case 6 -> 20;
         case 7 -> 57;
         case 8 -> 56;
         case 9 -> 34;
         case 10 -> 31;
         case 11 -> 2;
         case 12 -> 42;
         case 13 -> 50;
         case 14 -> 54;
         case 15 -> 41;
         case 16 -> 63;
         case 17 -> 17;
         case 18 -> 22;
         case 19 -> 27;
         case 20 -> 46;
         case 21 -> 3;
         case 22 -> 61;
         case 23 -> 8;
         case 24 -> 15;
         case 25 -> 30;
         case 26 -> 26;
         case 27 -> 10;
         case 28 -> 59;
         case 29 -> 25;
         case 30 -> 21;
         case 31 -> 38;
         case 32 -> 28;
         case 33 -> 5;
         case 34 -> 32;
         case 35 -> 51;
         case 36 -> 52;
         case 37 -> 24;
         case 38 -> 36;
         case 39 -> 14;
         case 40 -> 35;
         case 41 -> 18;
         case 42 -> 48;
         case 43 -> 58;
         case 44 -> 19;
         case 45 -> 9;
         case 46 -> 0;
         case 47 -> 60;
         case 48 -> 12;
         case 49 -> 29;
         case 50 -> 62;
         case 51 -> 13;
         case 52 -> 4;
         case 53 -> 45;
         case 54 -> 37;
         case 55 -> 1;
         case 56 -> 23;
         case 57 -> 43;
         case 58 -> 44;
         case 59 -> 53;
         case 60 -> 40;
         case 61 -> 7;
         case 62 -> 49;
         default -> 16;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      f[0] = "HF E";
      f[1] = ":@M\u0018S";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "\u0019~xz\\\u001f\u0012qi5=\u0011\u0019zmo";
      f[4] = "2ne\u000fF\b9at@!\n<jk!\u001d\u0010\u0017iQ\u0001\u001d\n<|V\u0016\u000b\u0001({z\u0001\u0006";
      f[5] = "<(\br";
      f[6] = "mO~\u001d";
      f[7] = "nN\u0019\u001a";
      f[8] = "\u001b<-x";
      f[9] = void.class;
      g[9] = "java/lang/Void";
      f[10] = "(=\u001d\u0001";
      f[11] = "UwzV";
      f[12] = "&q.3*ly1-=M?\u001a<9*2:+cy)<";
      f[13] = "L\"\fM\u0019g\u001c>Tu\u000b\u001f\u0018nD\u0017HgZ?\t\u001bt&G)\b\u001eM|C+LuN\u007f\u0011=U\u000b\bcY:5";
      f[14] = "!P3Y`OqLkaC7uGp\\f\u000e/Cr\u0018\r\f [x\u000er\r#Kga";
      f[15] = "\u0019k\u0006kw:\u00184D?H(&2^ns|_3\u0001,'";
      f[16] = "==\u0004g\u0017?m!\\_\u0010Gi*Gb\u0011~3.E&z|<6O0\u0005}?&P_";
      f[17] = "U\u000b-x&i\u0005\u0017u@,\u0011\u0001Ge\"wiC\u0016(.K(^\u0000)+rrZ\u0002m@vuV\u0005w{vj\b\u0014\u0014~*\u007fC\u0002,*4tSz";
      f[18] = "\bknzv\u0016Xw6BrnY 9+jV\u0018~,+\u001bR_t>3#\u0013\u0001a>B";
      f[19] = "^Tu\u001c\u0012z\u001c\u00058\u0010.~gUnEQ;^\u00155EU";
      f[20] = "\u0006[-+XeVGu\u0013m\u001dRLn.^$\bHlj5&\u0007Pf|J'\u0004@y\u0013";
      f[21] = "Y}VfWn\ta\u000e^f\u0016\r1\u001e<\u0006nO`S0:/RvR5\u0003uVt\u0016^\u0004gS1\u00177G+Ipo";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, PB.class.getClassLoader());
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(251739428195998L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(251739428195998L, 0L);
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
            var23 = f(251739428195998L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'q' && var8 != 232 && var8 != 'V' && var8 != 'Z') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 224) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 218) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'q') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 232) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'V') {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/PB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
