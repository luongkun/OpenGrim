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

public class b2 extends bZ {
   private static final Wg[] T;
   private static final long c = odd.aE(MethodHandles.lookup().lookupClass());
   private static final long[] e;
   private static final ConcurrentMap i;
   private static final Map j = new HashMap(13);
   private static final Object[] o = new Object[7];
   private static final String[] p = new String[7];

   public b2(xr var1) {
      long var2 = c ^ 75930900155137L;
      AY[] var10000 = g<"g">(6188297953827258164L, var2);
      int[] var10003 = new int[b<"b">(23463, 2147106207112891704L ^ var2)];
      var10003[0] = b<"b">(13852, 7945226544187072640L ^ var2);
      var10003[1] = b<"b">(9063, 2622862873037305315L ^ var2);
      var10003[2] = b<"b">(23357, 3713571318331870624L ^ var2);
      var10003[3] = b<"b">(26193, 8490590504628793558L ^ var2);
      var10003[4] = b<"b">(3022, 1905955090916793693L ^ var2);
      var10003[5] = b<"b">(15483, 2809154545332972286L ^ var2);
      var10003[b<"b">(11074, 6341971205296913877L ^ var2)] = b<"b">(11994, 1403119152173480002L ^ var2);
      var10003[b<"b">(2329, 8573263264826777487L ^ var2)] = b<"b">(17704, 646457765497803702L ^ var2);
      var10003[b<"b">(15364, 9128883692796635797L ^ var2)] = b<"b">(23357, 3713571318331870624L ^ var2);
      var10003[b<"b">(3197, 3578629746545548008L ^ var2)] = b<"b">(726, 5069927997273527383L ^ var2);
      var10003[b<"b">(14588, 89496189693455975L ^ var2)] = b<"b">(8999, 5319367908160763325L ^ var2);
      var10003[b<"b">(2921, 8623702380617915899L ^ var2)] = b<"b">(23357, 3713571318331870624L ^ var2);
      var10003[b<"b">(29279, 5223985729507173583L ^ var2)] = b<"b">(726, 5069927997273527383L ^ var2);
      var10003[b<"b">(1113, 5775454229639385792L ^ var2)] = b<"b">(15483, 2809154545332972286L ^ var2);
      var10003[b<"b">(24200, 4134822670501414926L ^ var2)] = b<"b">(12610, 563469318963849174L ^ var2);
      super(var1, N9.N(var10003));
      Wg[] var5 = T;
      AY[] var4 = var10000;

      for (Wg var8 : var5) {
         new ri(this, var8.C());
         if (var4 != null) {
            break;
         }
      }
   }

   public Wg o() {
      long var1 = c ^ 94120347886246L;
      AY[] var10000 = g<"g">(8954933585745565331L, var1);
      int var4 = this.X();
      AY[] var3 = var10000;

      label27: {
         try {
            var7 = var4;
            if (var3 != null) {
               break label27;
            }

            if (var4 < 0) {
               return Wg.G;
            }
         } catch (Pl var6) {
            throw g<"g">(var6, 8954994134506691300L, var1);
         }

         var7 = var4;
      }

      try {
         if (var7 < T.length) {
            return T[var4];
         }
      } catch (Pl var5) {
         throw g<"g">(var5, 8954994134506691300L, var1);
      }

      return Wg.G;
   }

   static {
      d();
      long var0 = c ^ 114317162362480L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[21];
      int var5 = 0;
      String var6 = "ãÐL\u0094!\u0099/Ûú§9ëLnZÛÊë(\u00adR\u0089{ø\u00016,°Û6¹I\u0010Áµ\u00ad\u000bu\u0002\u0018\u0012\u0016âßÚ9°}}Öu2\u0013CD¯\tCÐÒªvVKß\u008c@¡7¦í\u008a®Æ,ÔV¾é:-@áDBÔXÌ×¢¬\u009dèn¦Õú²=\u008eî\u0012ö{Ü\u001f\\`ì°\u000f)^ê±\u0013\u0012ûýËèC\tHõ2(>î\u008d_\u0083s³Ù\f\u0018\u001bk¹\u0007³îuGDÜÄ\u008bVÒg";
      int var7 = "ãÐL\u0094!\u0099/Ûú§9ëLnZÛÊë(\u00adR\u0089{ø\u00016,°Û6¹I\u0010Áµ\u00ad\u000bu\u0002\u0018\u0012\u0016âßÚ9°}}Öu2\u0013CD¯\tCÐÒªvVKß\u008c@¡7¦í\u008a®Æ,ÔV¾é:-@áDBÔXÌ×¢¬\u009dèn¦Õú²=\u008eî\u0012ö{Ü\u001f\\`ì°\u000f)^ê±\u0013\u0012ûýËèC\tHõ2(>î\u008d_\u0083s³Ù\f\u0018\u001bk¹\u0007³îuGDÜÄ\u008bVÒg"
         .length();
      byte var4 = 0;

      label23:
      while (true) {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         long[] var14 = var8;
         var10001 = var5++;
         long var17 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var10 = var17;
            byte[] var12 = var2.doFinal(
               new byte[]{
                  (byte)(var10 >>> 56),
                  (byte)(var10 >>> 48),
                  (byte)(var10 >>> 40),
                  (byte)(var10 >>> 32),
                  (byte)(var10 >>> 24),
                  (byte)(var10 >>> 16),
                  (byte)(var10 >>> 8),
                  (byte)var10
               }
            );
            long var21 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var4 >= var7) {
                     e = var8;
                     i = new ConcurrentHashMap();
                     T = Wg.values();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "qº\u009fH\u0010½<#\u0006\u001bË¬\u0004ê\u0017?";
                  var7 = "qº\u009fH\u0010½<#\u0006\u001bË¬\u0004ê\u0017?".length();
                  var4 = 0;
            }

            byte var16 = var4;
            var4 += 8;
            var9 = var6.substring(var16, var4).getBytes("ISO-8859-1");
            var14 = var8;
            var10001 = var5++;
            var17 = (var9[0] & 255L) << 56
               | (var9[1] & 255L) << 48
               | (var9[2] & 255L) << 40
               | (var9[3] & 255L) << 32
               | (var9[4] & 255L) << 24
               | (var9[5] & 255L) << 16
               | (var9[6] & 255L) << 8
               | var9[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 885;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = i.get(var14);
      if (var10000 != null) {
         return (Integer)var10000;
      }

      byte[] var4 = new byte[]{
         (byte)(var1 >>> 56),
         (byte)(var1 >>> 48),
         (byte)(var1 >>> 40),
         (byte)(var1 >>> 32),
         (byte)(var1 >>> 24),
         (byte)(var1 >>> 16),
         (byte)(var1 >>> 8),
         (byte)var1
      };
      long var5 = e[var3];
      byte[] var7 = new byte[]{
         (byte)(var5 >>> 56),
         (byte)(var5 >>> 48),
         (byte)(var5 >>> 40),
         (byte)(var5 >>> 32),
         (byte)(var5 >>> 24),
         (byte)(var5 >>> 16),
         (byte)(var5 >>> 8),
         (byte)var5
      };
      Long var8 = Thread.currentThread().threadId();
      Object[] var9 = (Object[])j.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            j.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/b2", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = i.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int a(int var0, long var1, int var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/b2" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int q(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (p[var4] != null) {
         return var4;
      }

      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 39;
         case 1 -> 19;
         case 2 -> 18;
         case 3 -> 11;
         case 4 -> 8;
         case 5 -> 17;
         case 6 -> 51;
         case 7 -> 56;
         case 8 -> 27;
         case 9 -> 40;
         case 10 -> 43;
         case 11 -> 13;
         case 12 -> 30;
         case 13 -> 49;
         case 14 -> 42;
         case 15 -> 63;
         case 16 -> 35;
         case 17 -> 47;
         case 18 -> 29;
         case 19 -> 48;
         case 20 -> 14;
         case 21 -> 12;
         case 22 -> 53;
         case 23 -> 59;
         case 24 -> 0;
         case 25 -> 7;
         case 26 -> 4;
         case 27 -> 34;
         case 28 -> 28;
         case 29 -> 52;
         case 30 -> 3;
         case 31 -> 1;
         case 32 -> 36;
         case 33 -> 21;
         case 34 -> 24;
         case 35 -> 46;
         case 36 -> 44;
         case 37 -> 6;
         case 38 -> 5;
         case 39 -> 2;
         case 40 -> 38;
         case 41 -> 45;
         case 42 -> 62;
         case 43 -> 31;
         case 44 -> 26;
         case 45 -> 50;
         case 46 -> 37;
         case 47 -> 23;
         case 48 -> 41;
         case 49 -> 58;
         case 50 -> 33;
         case 51 -> 15;
         case 52 -> 55;
         case 53 -> 54;
         case 54 -> 32;
         case 55 -> 22;
         case 56 -> 10;
         case 57 -> 9;
         case 58 -> 16;
         case 59 -> 25;
         case 60 -> 61;
         case 61 -> 60;
         case 62 -> 20;
         default -> 57;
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

      p[var4] = new String(var13);
      return var4;
   }

   private static void d() {
      o[0] = "/5\u007f2";
      o[1] = "q\u001eSV/\u0018\u0011";
      o[2] = "64A-";
      o[3] = "\tB6|";
      o[4] = "h\u0018|bg\u000fc\u0017m-\u0006\u0001h\u001ciw";
      o[5] = "\\8a\u001a)(F):aY\u0011B ?\u000fo \\+|a";
      o[6] = "A##}Sb\u0017h11=jxc4~Fx\u000098e\u0007\u0003B0/wF{\u0018<46=";
   }

   private static Class r(long var0, long var2) {
      Class var5 = null;
      int var4 = q(var0, var2);
      Object var6 = o[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(p[var4], false, b2.class.getClassLoader());
            o[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field i(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field j(Class var0, String var1, Class var2) {
      Field var3 = i(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = j(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field s(long var0, long var2) {
      int var4 = q(var0, var2);
      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = p[var4];
      int var7 = var6.indexOf(8);
      Class var8 = r(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = r(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = i(var12, var10, var11);
         if (var13 != null) {
            o[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = j(var14[var15], var10, var11);
               if (var13 != null) {
                  o[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = r(295116910865006L, 0L);
         }
      }
   }

   private static Method i(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method j(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = i(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = j(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method t(long var0, long var2) {
      int var4 = q(var0, var2);
      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = p[var4];
      int var7 = var6.indexOf(8);
      Class var8 = r(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = r(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = i(var23, var10, var15, var13, var14);
         if (var26 != null) {
            o[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = r(295116910865006L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = j(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  o[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = r(295116910865006L, 0L);
         }
      }
   }

   private static MethodHandle e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != '$' && var8 != 233 && var8 != 229 && var8 != 230) {
            var11 = t(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)o[q(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 232) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'g') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = s(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)o[q(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == '$') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 233) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 229) {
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

   private static Object e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = e(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite g(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/b2" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
