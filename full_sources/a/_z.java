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

public class _z extends _A<rg> {
   public static final _z v;
   public static final long j;
   private static final long a = odd.BI(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[25];
   private static final String[] f = new String[25];

   private _z(long var1) {
      var1 = a ^ var1;
      super(
         new QR(
            a<"b">(5888, 8635378476114501579L ^ var1),
            List.of(
               new FC(a<"b">(22396, 791549146020290486L ^ var1), new lR(b<"ú">(-778891254656224332L, var1), a<"b">(12554, 1676414774451894722L ^ var1), false))
            ),
            List.of()
         ),
         rg.class
      );
   }

   @Override
   public List<_A<?>> y() {
      long var1 = a ^ 50349758186927L;
      return List.of(b<"ú">(-3013774085299311683L, var1));
   }

   public boolean Z(rg var1, int var2) {
      long var3 = a ^ 83451748956953L;
      throw b<"Í">(this, var2, b<"ú">(7537631931529892276L, var3), 7537827182755782303L, var3);
   }

   public int e(rg var1, int var2) {
      long var3 = a ^ 94382553019418L;
      throw b<"Í">(this, var2, b<"ú">(-1756833051587453412L, var3), -1758475525453475428L, var3);
   }

   public float a(rg var1, int var2) {
      long var3 = a ^ 7420844540365L;
      throw b<"Í">(this, var2, b<"ú">(-3294158465866277341L, var3), -3292148114933767093L, var3);
   }

   public CharSequence L(rg var1, int var2) {
      long var3 = a ^ 43912173191868L;
      throw b<"Í">(this, var2, b<"ú">(5854172727328188942L, var3), 5854347414497339194L, var3);
   }

   public Object e(rg var1, int var2) {
      long var3 = a ^ 38438110820690L;

      try {
         switch (var2) {
            case 0:
               return var1.DQ();
         }
      } catch (Pl var5) {
         throw b<"h">(var5, -6136376656329782624L, var3);
      }

      throw b<"Í">(this, var2, b<"ú">(-6136938453916417498L, var3), -6138172159608234796L, var3);
   }

   static {
      long var16 = a ^ 55896809927453L;
      long var18 = var16 ^ 139074722334249L;
      b();
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var16 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[3];
      int var12 = 0;
      String var11 = "Ï\u001eè\u0010¿\u0099êð1=\u0093÷¿\u0086öê rKé¸tTò4¼'\u0098¬+í_\u00997\u0007®\u009b\"Ø\u0090ïH\u0011(\u00845#mÏ 3¬Ø¯rcX¹³\u0013ðú\tXÚ\u00859eRì\u0002\fü£Ú7\u000b\u0006\u0096§\u0083·";
      int var13 = "Ï\u001eè\u0010¿\u0099êð1=\u0093÷¿\u0086öê rKé¸tTò4¼'\u0098¬+í_\u00997\u0007®\u009b\"Ø\u0090ïH\u0011(\u00845#mÏ 3¬Ø¯rcX¹³\u0013ðú\tXÚ\u00859eRì\u0002\fü£Ú7\u000b\u0006\u0096§\u0083·"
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
            long var4 = 2937627296114564537L;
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
            j = var0;
            v = new _z(var18);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 15870;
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
         throw new RuntimeException("a/_z", var11);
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
         throw new RuntimeException("a/_z" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 22;
         case 1 -> 7;
         case 2 -> 24;
         case 3 -> 26;
         case 4 -> 14;
         case 5 -> 3;
         case 6 -> 38;
         case 7 -> 11;
         case 8 -> 47;
         case 9 -> 63;
         case 10 -> 16;
         case 11 -> 10;
         case 12 -> 58;
         case 13 -> 60;
         case 14 -> 4;
         case 15 -> 41;
         case 16 -> 36;
         case 17 -> 39;
         case 18 -> 35;
         case 19 -> 17;
         case 20 -> 8;
         case 21 -> 32;
         case 22 -> 57;
         case 23 -> 37;
         case 24 -> 62;
         case 25 -> 49;
         case 26 -> 44;
         case 27 -> 18;
         case 28 -> 20;
         case 29 -> 9;
         case 30 -> 5;
         case 31 -> 55;
         case 32 -> 13;
         case 33 -> 25;
         case 34 -> 51;
         case 35 -> 30;
         case 36 -> 2;
         case 37 -> 33;
         case 38 -> 27;
         case 39 -> 46;
         case 40 -> 15;
         case 41 -> 34;
         case 42 -> 52;
         case 43 -> 31;
         case 44 -> 6;
         case 45 -> 0;
         case 46 -> 56;
         case 47 -> 48;
         case 48 -> 59;
         case 49 -> 23;
         case 50 -> 40;
         case 51 -> 29;
         case 52 -> 28;
         case 53 -> 12;
         case 54 -> 45;
         case 55 -> 19;
         case 56 -> 54;
         case 57 -> 42;
         case 58 -> 21;
         case 59 -> 43;
         case 60 -> 50;
         case 61 -> 53;
         case 62 -> 61;
         default -> 1;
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
      e[0] = "Ro\u001ai";
      e[1] = int.class;
      f[1] = "java/lang/Integer";
      e[2] = "D<D^";
      e[3] = "0cF\u000b@\u001d;lWD<\u00044vY\u0007\u000b4\"aU\u001a\u001a\u00185l";
      e[4] = "\\\u0006_\u0017";
      e[5] = "B\u0014WO";
      e[6] = "yt\u0000\u0019";
      e[7] = "*kf\u0004Md!dwK `!xC\u0000\u0012}%ds\u0000";
      e[8] = boolean.class;
      f[8] = "java/lang/Boolean";
      e[9] = "\u000e>?s9\u0011\u00051.<X\u001f\u000e:*f";
      e[10] = float.class;
      f[10] = "java/lang/Float";
      e[11] = "6-3\f]ror9[go\ru(H[5p,wB\f";
      e[12] = "\u0012ZCaQmIAE0hH+\u001bGs\u0006,S@\\uW";
      e[13] = "y\t&3[T\"\u0012 bbU@H\"!\f\u00158\u00139']";
      e[14] = "3\n#HE\u000b8G37\u001dq5VeJ\b\u0018e@bOtH1PbUK\nsFe7KNoR#N\u0006\u00161PX";
      e[15] = "\u001d*\u0017H\u000f#\u0016g\u00077]Y\u001e#\u0007\r\\f\\a\u0011\n>`_g\u0002\u000eF;DaS7\u00047\u001d}W\tNgKtl";
      e[16] = "\u001d\u000f>\\\u0013/\u0016B.#KU\u001dE>CG7BN!Y\"o\\E%F@0WZ?#";
      e[17] = "\u001fK@K5\\\u0014\u0006P4i&\u0019\u0017\u0006IxOI\u0001\u0001L\u0004\u001f\u001d\u0011\u0001V;]_\u0007\u00064=\u001eN@Y\u000b\u007f\\XG;";
      e[18] = "&Y*!n\"}B,pW1\u001f\u0018.39cgC55h";
      e[19] = "T[)s4,\u000f@/\"\r;m\u001a-acm\u0015A6g2";
      e[20] = "\u0016YxN^sMB~\u001fgH/\u0018|\\\t2WCgZX";
      e[21] = "\u0007u1\u0004/$\f8!{Z^\u0001)w\u0006b7Q?p\u0003\u001eg\u0005/p\u0019!%G9w{#fS~6Ka4C<J";
      e[22] = "4!!\u0000\u0017x?l1\u007fK\u00022}g\u0002Zkbk`\u0007&;6{`\u001d\u0019ytmg\u007f\u0018ojk>\u001cAp\u007fuZ";
      e[23] = ":Sa\u000bv_1\u001eqt\u0015%<\u000f'\t;Ll\u0019 \fG\u001c8\t \u0016x^z\u001f'tzUn\tsHw\u001c~]\u001a";
      e[24] = "?\u001b\u0015d\n/d\u0000\u001353\u001d\u0006Z\u0011v]n~\u0001\np\f";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, _z.class.getClassLoader());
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
            var12 = f(650563180614670L, 0L);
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
            var23 = f(650563180614670L, 0L);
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
            var23 = f(650563180614670L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'F' && var8 != 'z' && var8 != 250 && var8 != 242) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 205) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'h') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'F') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'z') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 250) {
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
         throw new RuntimeException("a/_z" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
