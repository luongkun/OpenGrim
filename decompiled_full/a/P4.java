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

public class P4 extends PC<RY> {
   public static final P4 p;
   private static final long a = odd.on(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[24];
   private static final String[] g = new String[24];

   private P4(long var1) {
      var1 = a ^ var1;
      super(
         new ma(
            a<"o">(15162, 2085465855011448519L ^ var1),
            List.of(
               new CNr(a<"o">(18237, 5753675413999033027L ^ var1), new lR(b<"L">(-9041371144429676170L, var1), null, false), true),
               new CNr(a<"o">(4838, 8839339954998824730L ^ var1), new lR(b<"L">(-9042853520434135101L, var1), null, false), true),
               new CNr(a<"o">(1525, 4771985914246158346L ^ var1), new lR(b<"L">(-9042853520434135101L, var1), null, false), true)
            ),
            List.of(),
            List.of()
         ),
         RY.class
      );
   }

   @Override
   public List<_A<?>> s() {
      return List.of();
   }

   public HQ Q(RY var1, int var2) {
      long var3 = a ^ 80380938858448L;

      try {
         switch (var2) {
            case 0:
               return b<"µ">(var1, 4550541946445924368L, var3);
            case 1:
               return b<"µ">(var1, 4548672322961743739L, var3);
            case 2:
               return b<"µ">(var1, 4550344319477411352L, var3);
            default:
               throw b<"T">(this, var2, 4548748789187250002L, var3);
         }
      } catch (Pl var5) {
         throw b<"Ú">(var5, 4549109062423076807L, var3);
      }
   }

   public void Y(RY var1, int var2, DA var3) {
      long var4 = a ^ 63281627028904L;
      switch (var2) {
         default:
            throw b<"T">(this, var2, -3649813335624477666L, var4);
      }
   }

   public Object W(RY var1, int var2) {
      long var3 = a ^ 95886985191524L;
      throw b<"T">(this, var2, 8112261787663765359L, var3);
   }

   static {
      long var9 = a ^ 43568240331884L;
      long var11 = var9 ^ 36379939999465L;
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[4];
      int var5 = 0;
      String var4 = "²È¸\"ÚìD'Á\u0004Ã*²\u0099H\u0014/N:\u0018¦Pm×ö¹{:37´\\\u0010C\u0006\u009c\u009bØFÒ\u008f3\u0014Ó8Qæâö";
      int var6 = "²È¸\"ÚìD'Á\u0004Ã*²\u0099H\u0014/N:\u0018¦Pm×ö¹{:37´\\\u0010C\u0006\u009c\u009bØFÒ\u008f3\u0014Ó8Qæâö".length();
      char var3 = ' ';
      int var14 = -1;

      label27:
      while (true) {
         String var15 = var4.substring(++var14, var14 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var15.getBytes("ISO-8859-1"));
            String var21 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var21;
                  if ((var14 += var3) >= var6) {
                     b = var7;
                     c = new ConcurrentHashMap();
                     p = new P4(var11);
                     return;
                  }

                  var3 = var4.charAt(var14);
                  break;
               default:
                  var7[var5++] = var21;
                  if ((var14 += var3) < var6) {
                     var3 = var4.charAt(var14);
                     continue label27;
                  }

                  var4 = "~~úã\u0016*\u0081\b×²õáÓ/\u0016\u0095\u008fM:\u008aá2\u008bÇT\u008c´JpÛ#p(^\u00134\u001bþºôøuÒµTz³ÛewYxëDëÎó³ñûM\r\u0099©úìªù\fJ¿in";
                  var6 = "~~úã\u0016*\u0081\b×²õáÓ/\u0016\u0095\u008fM:\u008aá2\u008bÇT\u008c´JpÛ#p(^\u00134\u001bþºôøuÒµTz³ÛewYxëDëÎó³ñûM\r\u0099©úìªù\fJ¿in"
                     .length();
                  var3 = ' ';
                  var14 = -1;
            }

            var15 = var4.substring(++var14, var14 + var3);
            var10001 = 0;
         }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 24443;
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
         throw new RuntimeException("a/P4", var11);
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
         throw new RuntimeException("a/P4" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 53;
         case 1 -> 61;
         case 2 -> 38;
         case 3 -> 45;
         case 4 -> 62;
         case 5 -> 43;
         case 6 -> 2;
         case 7 -> 17;
         case 8 -> 23;
         case 9 -> 0;
         case 10 -> 31;
         case 11 -> 32;
         case 12 -> 41;
         case 13 -> 59;
         case 14 -> 44;
         case 15 -> 60;
         case 16 -> 34;
         case 17 -> 55;
         case 18 -> 4;
         case 19 -> 24;
         case 20 -> 25;
         case 21 -> 5;
         case 22 -> 22;
         case 23 -> 39;
         case 24 -> 36;
         case 25 -> 13;
         case 26 -> 51;
         case 27 -> 33;
         case 28 -> 28;
         case 29 -> 42;
         case 30 -> 10;
         case 31 -> 1;
         case 32 -> 54;
         case 33 -> 58;
         case 34 -> 3;
         case 35 -> 8;
         case 36 -> 15;
         case 37 -> 52;
         case 38 -> 48;
         case 39 -> 14;
         case 40 -> 20;
         case 41 -> 26;
         case 42 -> 40;
         case 43 -> 12;
         case 44 -> 50;
         case 45 -> 7;
         case 46 -> 27;
         case 47 -> 47;
         case 48 -> 19;
         case 49 -> 30;
         case 50 -> 9;
         case 51 -> 18;
         case 52 -> 57;
         case 53 -> 21;
         case 54 -> 11;
         case 55 -> 46;
         case 56 -> 37;
         case 57 -> 16;
         case 58 -> 6;
         case 59 -> 63;
         case 60 -> 49;
         case 61 -> 35;
         case 62 -> 56;
         default -> 29;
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
      f[0] = "q\u001cc_";
      f[1] = int.class;
      g[1] = "java/lang/Integer";
      f[2] = "p\u0016= Vy{\u0019,o1{~\u00123\u000e\raU\u0011\t.\r{~\u0004\u000e9\u001bpj\u0003\".\u0016";
      f[3] = "\u001fx\u0006\u007f";
      f[4] = "m\ny=";
      f[5] = "mU3i";
      f[6] = "Ar$\u001c";
      f[7] = "\u0012h\u001fv";
      f[8] = "Wk!\u0016";
      f[9] = " \u0001\u0005V";
      f[10] = void.class;
      g[10] = "java/lang/Void";
      f[11] = "-S\u000b\u0007g?&\\\u001aH\u00061-W\u001e\u0012";
      f[12] = "E\u001a4t\u001edA\u0012`jeo~L- \u001b1\u0004G%#[";
      f[13] = "%'\u001dIhT?3\u001bx\u0003n|'\u000f\u0016)\nx/[\bRWx#\u0019\u0006(\u001f*v\u001exl\u0013})\u000fB+\u0017$pfG2T;qZA#\u001e)J";
      f[14] = "\r<Vu\u0010PN;F4!07oA;\u0011\\\n,F+P";
      f[15] = "\r-*/*L\t%~1QL6|:,/AQ9<'0";
      f[16] = "Nw0')\u001eTc6\u0016]$\u0015%\"im^]wwn\u0013\u001dUjwf|K\u001d&z\u0016";
      f[17] = "\u001bFjhX\u0018XAz)i\\!\u0015}&Y\u0014\u001cVz6\u0018";
      f[18] = "c<8I \u0001y(>xs;<a$\u0019|R?;%\u0019\u001a\u000616\"\u001es\u0005k7\"x";
      f[19] = "*\u001b\u001b/\u0019R0\u000f\u001d\u001e|hs\u001b\tpX\fw\u0013]n#Qw\u001f\u001f`Y\u0019%J\u0018\u001e\u001c\u0013u\u001cY~M\u0002/\u0012`";
      f[20] = "./}ydY*')g\u001f`\u0015yd-a\forl.!";
      f[21] = "gqyUt\u007f}e\u007fd$E<#k\u001b0?tq>\u001cN||l>\u0014!*4 3d";
      f[22] = "xolTwvb{je\u0015L#=~\u001a36ko+\u001dMucr+\u0015\"#+>&e";
      f[23] = "`#h\u0001GHz7n0$r9#z^\u0006\u0016=+.@}K='lN\u0007\u0003ork0@\nl>kY\u0019Ba7\u0013";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, P4.class.getClassLoader());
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
            var12 = f(790326629248485L, 0L);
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
            var23 = f(790326629248485L, 0L);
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
            var23 = f(790326629248485L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 181 && var8 != 'D' && var8 != 'L' && var8 != 220) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'T') {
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
            if (var8 == 181) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'D') {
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
         throw new RuntimeException("a/P4" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
