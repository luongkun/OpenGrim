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

public class x3 extends xR {
   private static final long k = odd.pe(MethodHandles.lookup().lookupClass());
   private static final String[] p;
   private static final ConcurrentMap s;
   private static final Map t = new HashMap(13);
   private static final Object[] db = new Object[12];
   private static final String[] fb = new String[12];

   public x3() {
      long var1 = k ^ 125349948317121L;
      super(a<"c">(11474, 5170437758878455213L ^ var1), a<"c">(10537, 8309209838896648276L ^ var1), mJ.S);
   }

   @Override
   protected Pg R(zr var1) {
      long var2 = k ^ 28087621290025L;
      return j<"h">(var1, -7451110300518092144L, var2);
   }

   @Override
   protected String n() {
      long var1 = k ^ 104381639789927L;
      return a<"c">(2010, 1633896596611689984L ^ var1);
   }

   @Override
   protected Pg a() {
      long var1 = k ^ 137212645714581L;
      return j<"h">(j<"h">(j<"l">(-5032909996705481424L, var1), -5033726440985980092L, var1), j<"L">(-5033801881274875979L, var1), -5033665536574733762L, var1);
   }

   static {
      j();
      long var0 = k ^ 33414415237018L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[3];
      int var7 = 0;
      String var6 = "a=Dÿj\u008a\u00ad¯\u008d\u009c\u009e\u0086l}ØJê®\u007fÊí\"ä\u001e¦ï\u001agô¯t#\u0018N\u0087þ]\u001f\u0099Î2Vºñ\u0092ä<#üãXgDq£\"Z Á+/\u001e\u0096\u0005\u0090\u0084n\\\u0088U\u0017\u0098ô\u001c¯\u008d·ÛoÏ¦\u0086%s}\\\u0092_¹ø";
      int var8 = "a=Dÿj\u008a\u00ad¯\u008d\u009c\u009e\u0086l}ØJê®\u007fÊí\"ä\u001e¦ï\u001agô¯t#\u0018N\u0087þ]\u001f\u0099Î2Vºñ\u0092ä<#üãXgDq£\"Z Á+/\u001e\u0096\u0005\u0090\u0084n\\\u0088U\u0017\u0098ô\u001c¯\u008d·ÛoÏ¦\u0086%s}\\\u0092_¹ø"
         .length();
      char var5 = ' ';
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = b(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            p = var9;
            s = new ConcurrentHashMap();
            return;
         }

         var5 = var6.charAt(var4);
      }
   }

   private static String b(byte[] var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 29711;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = s.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])t.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            t.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/x3", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = p[var5].getBytes("ISO-8859-1");
      String var13 = b(((Cipher)var4[0]).doFinal(var9));
      var10000 = s.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/x3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int u(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (fb[var4] != null) {
         return var4;
      }

      Object var5 = db[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 15;
         case 1 -> 19;
         case 2 -> 4;
         case 3 -> 58;
         case 4 -> 44;
         case 5 -> 63;
         case 6 -> 24;
         case 7 -> 10;
         case 8 -> 1;
         case 9 -> 16;
         case 10 -> 41;
         case 11 -> 12;
         case 12 -> 32;
         case 13 -> 23;
         case 14 -> 27;
         case 15 -> 40;
         case 16 -> 37;
         case 17 -> 57;
         case 18 -> 43;
         case 19 -> 36;
         case 20 -> 54;
         case 21 -> 14;
         case 22 -> 5;
         case 23 -> 47;
         case 24 -> 3;
         case 25 -> 34;
         case 26 -> 62;
         case 27 -> 2;
         case 28 -> 29;
         case 29 -> 59;
         case 30 -> 52;
         case 31 -> 26;
         case 32 -> 25;
         case 33 -> 45;
         case 34 -> 60;
         case 35 -> 13;
         case 36 -> 35;
         case 37 -> 30;
         case 38 -> 49;
         case 39 -> 51;
         case 40 -> 9;
         case 41 -> 21;
         case 42 -> 20;
         case 43 -> 53;
         case 44 -> 11;
         case 45 -> 0;
         case 46 -> 17;
         case 47 -> 56;
         case 48 -> 39;
         case 49 -> 48;
         case 50 -> 46;
         case 51 -> 42;
         case 52 -> 38;
         case 53 -> 6;
         case 54 -> 7;
         case 55 -> 8;
         case 56 -> 55;
         case 57 -> 31;
         case 58 -> 61;
         case 59 -> 18;
         case 60 -> 50;
         case 61 -> 28;
         case 62 -> 22;
         default -> 33;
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

      fb[var4] = new String(var13);
      return var4;
   }

   private static void j() {
      db[0] = "\fQ\u0015D";
      db[1] = "z0E}";
      db[2] = "\u001az\"Qv";
      db[3] = "\t\b$(";
      db[4] = "\tgcp";
      db[5] = "~\u001d8\u0011";
      db[6] = "cJ\u007fx ,hEn7A\"cNjm";
      db[7] = "GIDwagG\u001cSL\u0019WGIDwagG\u001cSL";
      db[8] = "\u0017\u001cuNM\u0019\u0006\u001c\".\u0007tV\u001b!B\u001c\u0014\u000f\u000f%\\";
      db[9] = "q{\nH/due\u0003G\u0016'J0\f\u001d&7#6\u0018\u001cz\\";
      db[10] = "A/I=\u00074\u0019hX-mK{o])\u0001e\u001b6I-\u001f\u0005@?G|\u0006lF+F m";
      db[11] = "\u0000{X.\u0007y\u0000.O\u0015{I[g]dSx\u0003 Lt9";
   }

   private static Class v(long var0, long var2) {
      Class var5 = null;
      int var4 = u(var0, var2);
      Object var6 = db[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(fb[var4], false, x3.class.getClassLoader());
            db[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field k(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field l(Class var0, String var1, Class var2) {
      Field var3 = k(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = l(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field w(long var0, long var2) {
      int var4 = u(var0, var2);
      Object var5 = db[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = fb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = v(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = v(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = k(var12, var10, var11);
         if (var13 != null) {
            db[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = l(var14[var15], var10, var11);
               if (var13 != null) {
                  db[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = v(484694630764497L, 0L);
         }
      }
   }

   private static Method k(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method l(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = k(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = l(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method x(long var0, long var2) {
      int var4 = u(var0, var2);
      Object var5 = db[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = fb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = v(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = v(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = k(var23, var10, var15, var13, var14);
         if (var26 != null) {
            db[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = v(484694630764497L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = l(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  db[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = v(484694630764497L, 0L);
         }
      }
   }

   private static MethodHandle f(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'O' && var8 != 'x' && var8 != 'L' && var8 != 163) {
            var11 = x(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)db[u(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'h') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'l') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = w(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)db[u(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'O') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'x') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'L') {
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

   private static Object f(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = f(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite j(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("f".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/x3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
