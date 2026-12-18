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

public class xa extends xR {
   private static final long k = odd.re(MethodHandles.lookup().lookupClass());
   private static final String[] p;
   private static final ConcurrentMap s;
   private static final Map t = new HashMap(13);
   private static final Object[] db = new Object[12];
   private static final String[] fb = new String[12];

   public xa() {
      long var1 = k ^ 16076743401749L;
      super(a<"c">(30274, 3227816711026700025L ^ var1), a<"c">(25559, 3826633474743303022L ^ var1), mJ.y);
   }

   @Override
   protected Pg R(zr var1) {
      long var2 = k ^ 103761382201007L;
      return j<"A">(var1, -7451075607665690976L, var2);
   }

   @Override
   protected String n() {
      long var1 = k ^ 27738013225953L;
      return a<"c">(12748, 3197901763864828800L ^ var1);
   }

   @Override
   protected Pg a() {
      long var1 = k ^ 65000905569299L;
      return j<"A">(j<"A">(j<"V">(-5032849736262580671L, var1), -5033721172614482989L, var1), j<"f">(-5033823900103531724L, var1), -5033657114357087324L, var1);
   }

   static {
      j();
      long var0 = k ^ 52755900611824L;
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
      String var6 = "?ÍÿAQ#/\u0085¯-÷÷.\u008bx\u007f÷Ä\u0082Ð\u008f\u009dÐ°ÙþX\t2|u/(LyY¢eê fF\u0080§ò\u0010³&t\u0087ãy©\u00891ÙÆw\\Í\"9\\½Ûo¾ÃèîPq¯\u0018kfÃ\u0086Õ\u0019Ë\u008e\fR\u0014]U\u007f!\u009en\u001dxðÜ#¨\u008d";
      int var8 = "?ÍÿAQ#/\u0085¯-÷÷.\u008bx\u007f÷Ä\u0082Ð\u008f\u009dÐ°ÙþX\t2|u/(LyY¢eê fF\u0080§ò\u0010³&t\u0087ãy©\u00891ÙÆw\\Í\"9\\½Ûo¾ÃèîPq¯\u0018kfÃ\u0086Õ\u0019Ë\u008e\fR\u0014]U\u007f!\u009en\u001dxðÜ#¨\u008d"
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 14233;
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
         throw new RuntimeException("a/xa", var11);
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
         throw new RuntimeException("a/xa" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 24;
         case 1 -> 25;
         case 2 -> 35;
         case 3 -> 14;
         case 4 -> 36;
         case 5 -> 2;
         case 6 -> 53;
         case 7 -> 38;
         case 8 -> 31;
         case 9 -> 51;
         case 10 -> 61;
         case 11 -> 54;
         case 12 -> 33;
         case 13 -> 7;
         case 14 -> 22;
         case 15 -> 57;
         case 16 -> 19;
         case 17 -> 56;
         case 18 -> 50;
         case 19 -> 11;
         case 20 -> 4;
         case 21 -> 45;
         case 22 -> 1;
         case 23 -> 13;
         case 24 -> 32;
         case 25 -> 8;
         case 26 -> 16;
         case 27 -> 6;
         case 28 -> 20;
         case 29 -> 3;
         case 30 -> 12;
         case 31 -> 47;
         case 32 -> 39;
         case 33 -> 44;
         case 34 -> 30;
         case 35 -> 46;
         case 36 -> 49;
         case 37 -> 5;
         case 38 -> 0;
         case 39 -> 21;
         case 40 -> 15;
         case 41 -> 34;
         case 42 -> 17;
         case 43 -> 60;
         case 44 -> 26;
         case 45 -> 28;
         case 46 -> 27;
         case 47 -> 9;
         case 48 -> 48;
         case 49 -> 18;
         case 50 -> 43;
         case 51 -> 10;
         case 52 -> 63;
         case 53 -> 59;
         case 54 -> 42;
         case 55 -> 40;
         case 56 -> 62;
         case 57 -> 55;
         case 58 -> 41;
         case 59 -> 52;
         case 60 -> 29;
         case 61 -> 23;
         case 62 -> 58;
         default -> 37;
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
      db[0] = "\u0006ij\u0015";
      db[1] = "3'? ";
      db[2] = "\u0015\u0013N(\t";
      db[3] = "P)+\u0006";
      db[4] = "l{dS";
      db[5] = "NG;\u000e";
      db[6] = ".\u0014zX%O%\u001bk\u0017DA.\u0010oM";
      db[7] = "{ }\r?\u0004{j<j\u00005{ }\r?\u0004{j<j";
      db[8] = "S29[aB\t5gY\u001b>1X9Rv\u001aUbe[p\u0006";
      db[9] = "dRuuyE!Mw\u007f@c_\u000e}'8_5Mn7y.";
      db[10] = "k\u000f\u001e\u0011;V/\u0007D\u0002P!R\u000f_\u001f1RhSV\u0019-ohZO\n!\u0005+I_KP";
      db[11] = "\u0013/=D\u0012|\u0013e|#)MLl{@\u0000t\bd!Sk";
   }

   private static Class v(long var0, long var2) {
      Class var5 = null;
      int var4 = u(var0, var2);
      Object var6 = db[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(fb[var4], false, xa.class.getClassLoader());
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
            var12 = v(487053669503806L, 0L);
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
            var23 = v(487053669503806L, 0L);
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
            var23 = v(487053669503806L, 0L);
         }
      }
   }

   private static MethodHandle f(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'D' && var8 != 214 && var8 != 'f' && var8 != 'J') {
            var11 = x(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)db[u(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'A') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'V') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = w(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)db[u(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'D') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 214) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'f') {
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
         throw new RuntimeException("a/xa" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
