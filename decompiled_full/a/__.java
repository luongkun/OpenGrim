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

public class __ extends _A<wr> {
   public static final __ z;
   public static final long G;
   private static final long a = odd.zJ(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[22];
   private static final String[] f = new String[22];

   private __(long var1) {
      var1 = a ^ var1;
      super(
         new QR(
            a<"k">(1178, 4368899905168665124L ^ var1),
            List.of(new FC(a<"k">(29281, 278816033489919198L ^ var1), new lR(b<"û">(3195511174568565634L, var1), null, false))),
            List.of()
         ),
         wr.class
      );
   }

   @Override
   public List<_A<?>> y() {
      return List.of();
   }

   public boolean T(wr var1, int var2) {
      long var3 = a ^ 66672445220954L;
      throw b<"U">(this, var2, b<"û">(-136618394174420205L, var3), -135751311954193621L, var3);
   }

   public int k(wr var1, int var2) {
      long var3 = a ^ 3336605799174L;
      throw b<"U">(this, var2, b<"û">(378643556365543492L, var3), 378734807874578551L, var3);
   }

   public float J(wr var1, int var2) {
      long var3 = a ^ 37473151806693L;
      throw b<"U">(this, var2, b<"û">(-386648356255862652L, var3), -386561551355455596L, var3);
   }

   public CharSequence S(wr var1, int var2) {
      long var3 = a ^ 125636506117165L;

      try {
         switch (var2) {
            case 0:
               return var1.uv();
         }
      } catch (Pl var5) {
         throw b<"e">(var5, 8245306329255331230L, var3);
      }

      throw b<"U">(this, var2, b<"û">(8245162881355285942L, var3), 8244674754474532700L, var3);
   }

   public Object j(wr var1, int var2) {
      long var3 = a ^ 18608289553403L;
      throw b<"U">(this, var2, b<"û">(989894142606313199L, var3), 989836070335651978L, var3);
   }

   static {
      long var16 = a ^ 84055413435932L;
      long var18 = var16 ^ 62070212657734L;
      b();
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var16 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[2];
      int var12 = 0;
      String var11 = "ùZ\u0002°\f\u0018xþ¨g;uÒHaÊ(Fï\u0018\u0097-«\u0007kØøß¹A\u0099\u000b\u0012\u0013ß<`\u009fj^Ã8¿\u007fµ\u001b£\u001dI\u0089%\r|\u009e¿¨á";
      int var13 = "ùZ\u0002°\f\u0018xþ¨g;uÒHaÊ(Fï\u0018\u0097-«\u0007kØøß¹A\u0099\u000b\u0012\u0013ß<`\u009fj^Ã8¿\u007fµ\u001b£\u001dI\u0089%\r|\u009e¿¨á"
         .length();
      char var10 = 16;
      int var9 = -1;

      while (true) {
         byte[] var15 = var7.doFinal(var11.substring(++var9, var9 + var10).getBytes("ISO-8859-1"));
         String var24 = a(var15).intern();
         byte var10001 = -1;
         var14[var12++] = var24;
         if ((var9 += var10) >= var13) {
            b = var14;
            c = new ConcurrentHashMap();
            Cipher var2;
            var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var3 = 1; var3 < 8; var3++) {
               var10003[var3] = (byte)(var16 << var3 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long var4 = 8360376737749679791L;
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
            long var27 = (var6[0] & 255L) << 56
               | (var6[1] & 255L) << 48
               | (var6[2] & 255L) << 40
               | (var6[3] & 255L) << 32
               | (var6[4] & 255L) << 24
               | (var6[5] & 255L) << 16
               | (var6[6] & 255L) << 8
               | var6[7] & 255L;
            var10001 = -1;
            long var0 = var27;
            G = var0;
            z = new __(var18);
            return;
         }

         var10 = var11.charAt(var9);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 17125;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])d.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/__", var11);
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
         throw new RuntimeException("a/__" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 36;
         case 1 -> 32;
         case 2 -> 34;
         case 3 -> 56;
         case 4 -> 18;
         case 5 -> 31;
         case 6 -> 40;
         case 7 -> 17;
         case 8 -> 43;
         case 9 -> 15;
         case 10 -> 4;
         case 11 -> 21;
         case 12 -> 1;
         case 13 -> 20;
         case 14 -> 59;
         case 15 -> 60;
         case 16 -> 38;
         case 17 -> 25;
         case 18 -> 45;
         case 19 -> 33;
         case 20 -> 5;
         case 21 -> 49;
         case 22 -> 50;
         case 23 -> 52;
         case 24 -> 8;
         case 25 -> 24;
         case 26 -> 19;
         case 27 -> 16;
         case 28 -> 39;
         case 29 -> 2;
         case 30 -> 29;
         case 31 -> 44;
         case 32 -> 37;
         case 33 -> 22;
         case 34 -> 10;
         case 35 -> 63;
         case 36 -> 14;
         case 37 -> 48;
         case 38 -> 62;
         case 39 -> 12;
         case 40 -> 13;
         case 41 -> 9;
         case 42 -> 47;
         case 43 -> 6;
         case 44 -> 3;
         case 45 -> 55;
         case 46 -> 51;
         case 47 -> 57;
         case 48 -> 35;
         case 49 -> 58;
         case 50 -> 27;
         case 51 -> 0;
         case 52 -> 7;
         case 53 -> 46;
         case 54 -> 41;
         case 55 -> 53;
         case 56 -> 61;
         case 57 -> 30;
         case 58 -> 54;
         case 59 -> 26;
         case 60 -> 42;
         case 61 -> 28;
         case 62 -> 11;
         default -> 23;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      e[0] = "\u001b\u007fbr";
      e[1] = "J\\xF";
      e[2] = int.class;
      f[2] = "java/lang/Integer";
      e[3] = "(L;y0/#C*6L6,Y$u{\u0006:N(hj*-C";
      e[4] = "\f)nX";
      e[5] = "\u0012mU\u00124K\u0019bD]UE\u0012i@\u0007";
      e[6] = "kq\u000f$";
      e[7] = float.class;
      f[7] = "java/lang/Float";
      e[8] = "]\u001b/X{\bV\u0014>\u0017\u0016\fV\b\n\\$\u0011R\u0014:\\";
      e[9] = boolean.class;
      f[9] = "java/lang/Boolean";
      e[10] = "}]Z\u0011/r~\u0002\u0007\u000fM~D\\Z\u0004?f%\\\u0019\u0019-\u001c}\u0007\r\u0014#a.\f\u0000\u001aM ~\u001c\u0013\u0007!q4^\fh";
      e[11] = "\u001cptK>G\u0019$pv\u00015\u001cptK>G\u0019$p";
      e[12] = "zU,ZW`y\nqD5UCT,OGt\"ToRU\u000ez\u000f{_[s)\u0004vQ50s\u0004%\u0019Ph.\u0014z#";
      e[13] = "*\n/\u0006$))Ur\u0018F.\u0013\f(O)|h\u000en\u0000:G/\u000e&\u0010}<-Hi\u0003F";
      e[14] = "\\\u0015x^P YA|cKR\\\u0015x^P YA|";
      e[15] = "+T\r9} (\u000bP'\u001f\u0012\u0012U\r,m4sUN1\u007fN+\u000eZ<q3x\u0005W2\u001fprSU!av/\u0001\u0004@";
      e[16] = "=h st?8<$NUM=h st?8<$";
      e[17] = "A\u0004/r\u0007\u0001DP+O\nsA\u0004/r\u0007\u0001DP+";
      e[18] = "}f\u0017L_k~9JR=fDeN[Ak96EVO\u0005$7G\b_w!cC5\u0007o6-\u001f_Eh9$.";
      e[19] = "uxsK\u0002Sp,wv*!uxsK\u0002Sp,w";
      e[20] = "&WG{]\u0005%\b\u001ae?\b\u001fVGnM\u0011~V\u0004s_k&\r\u0010~Q\u0016u\u0006\u001dp?R\u007f\u0003\u0002lB\u0001t\u000e\f\u0002";
      e[21] = "\f$B\u001eS\u0001\u000f{\u001f\u00001-5%B\u000bC\u0015T%\u0001\u0016Qo\f~\u0015\u001b_\u0012_u\u0018\u00151R[/\u0017\bZUTe\u0018g";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, __.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  e[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(414149066890180L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(414149066890180L, 0L);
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
                  e[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(414149066890180L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 217 && var8 != 250 && var8 != 251 && var8 != 255) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'U') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'e') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 217) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 250) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 251) {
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
         throw new RuntimeException("a/__" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
