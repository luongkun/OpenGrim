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

public class kr extends Z2<q6> {
   public static final kr Q;
   private static final long a = odd.OW(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[28];
   private static final String[] g = new String[28];

   private kr(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"j">(2535, 3484166614910661913L ^ var1),
            List.of(new rr(a<"j">(17474, 6648509416222374078L ^ var1), new lR(b<"¢">(-6910398634689132200L, var1), null, false), false)),
            List.of(
               new Bn(a<"j">(28852, 6810171048286063692L ^ var1), null),
               new Bn(a<"j">(26327, 6555662368897276450L ^ var1), null),
               new Bn(a<"j">(16399, 2829543790280260850L ^ var1), null),
               new Bn(a<"j">(13291, 5758232658070949648L ^ var1), null),
               new Bn(a<"j">(20962, 4709679004401380637L ^ var1), null),
               new Bn(a<"j">(13110, 828938545765044162L ^ var1), null),
               new Bn(a<"j">(6028, 5212081822588496758L ^ var1), null),
               new Bn(a<"j">(6047, 3312966281418599270L ^ var1), null)
            )
         ),
         q6.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My h(q6 var1, int var2) {
      long var3 = a ^ 128608351475647L;

      try {
         switch (var2) {
            case 0:
               return b<"I">(var1, -7780037721424674327L, var3);
         }
      } catch (Pl var5) {
         throw b<"ö">(var5, -7780973847010092247L, var3);
      }

      throw b<"H">(this, var2, -7781420710346800482L, var3);
   }

   public f3 T(q6 var1, int var2) {
      long var3 = a ^ 105011323349658L;

      try {
         switch (var2) {
            case 0:
               return b<"I">(var1, 7577224663011562164L, var3);
            case 1:
               return b<"I">(var1, 7575712083204077443L, var3);
            case 2:
               return b<"I">(var1, 7577039180741701895L, var3);
            case 3:
               return b<"I">(var1, 7575341958061688987L, var3);
            case 4:
               return b<"I">(var1, 7575233215801799142L, var3);
            case 5:
               return b<"I">(var1, 7575584656271137550L, var3);
            case 6:
               return b<"I">(var1, 7575100722368555711L, var3);
            case 7:
               return b<"I">(var1, 7575145937332513234L, var3);
            default:
               throw b<"H">(this, var2, 7575812317803262919L, var3);
         }
      } catch (Pl var5) {
         throw b<"ö">(var5, 7575414065755923980L, var3);
      }
   }

   public q6 w() {
      return new q6();
   }

   static {
      long var9 = a ^ 66407179737311L;
      long var11 = var9 ^ 49061819349189L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[10];
      int var5 = 0;
      String var4 = "^r\u0089\u0018çkù\u001f\u0096?wÿ\u0082¼Ö4\u0098\u0012[.hº0%Ç\u009d\\Òx§¥j `ÏÁC·%\u0000\u0082ÂQ{{ÉÆ¿Ý(\u0018K\u0016º6¨\u009aa7I\u0099ÖuÂr\u0010Ñ7í#ù\u009f'ìþp\u0017ZC\u009c¸n\u00184Ñ\u001fÔê90\u0000\u00989\u0018ù¤Sé\u0081®\u001c¶\u00032\u0089= \u0010¼Eï+ÊmÂ\u001bÄ\u000bÓf~Ñ¢e\u0010¹\u0016ñêJ4 Ö|¶¦¬´º:s\u0018ø£~¯HWSäJÛ\t\u00829µKóu3³\u0084Ò»ZG\u0018í\u0016_\u0096H«\u0012µ±Y7Ð'\u0085\u0090'>\t«^Z8*\u008d";
      int var6 = "^r\u0089\u0018çkù\u001f\u0096?wÿ\u0082¼Ö4\u0098\u0012[.hº0%Ç\u009d\\Òx§¥j `ÏÁC·%\u0000\u0082ÂQ{{ÉÆ¿Ý(\u0018K\u0016º6¨\u009aa7I\u0099ÖuÂr\u0010Ñ7í#ù\u009f'ìþp\u0017ZC\u009c¸n\u00184Ñ\u001fÔê90\u0000\u00989\u0018ù¤Sé\u0081®\u001c¶\u00032\u0089= \u0010¼Eï+ÊmÂ\u001bÄ\u000bÓf~Ñ¢e\u0010¹\u0016ñêJ4 Ö|¶¦¬´º:s\u0018ø£~¯HWSäJÛ\t\u00829µKóu3³\u0084Ò»ZG\u0018í\u0016_\u0096H«\u0012µ±Y7Ð'\u0085\u0090'>\t«^Z8*\u008d"
         .length();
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
                     c = var7;
                     d = new ConcurrentHashMap();
                     Q = new kr(var11);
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

                  var4 = "\u0002\u0093f\u009fb\u0084\u0086\"Í\u00ad\u007f¤ö!$\u001e\u008d@à®ù@qvÏ\u009ee\u0089[\tñê\u0018³ó¢X÷6|n\u001aÑ&¼ù(|t/È8°\u0010)¥¡";
                  var6 = "\u0002\u0093f\u009fb\u0084\u0086\"Í\u00ad\u007f¤ö!$\u001e\u008d@à®ù@qvÏ\u009ee\u0089[\tñê\u0018³ó¢X÷6|n\u001aÑ&¼ù(|t/È8°\u0010)¥¡"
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 23782;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = d.get(var10);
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
         throw new RuntimeException("a/kr", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = c[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = d.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/kr" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 43;
         case 1 -> 28;
         case 2 -> 62;
         case 3 -> 16;
         case 4 -> 53;
         case 5 -> 36;
         case 6 -> 61;
         case 7 -> 11;
         case 8 -> 30;
         case 9 -> 24;
         case 10 -> 58;
         case 11 -> 51;
         case 12 -> 19;
         case 13 -> 41;
         case 14 -> 52;
         case 15 -> 14;
         case 16 -> 15;
         case 17 -> 50;
         case 18 -> 60;
         case 19 -> 55;
         case 20 -> 17;
         case 21 -> 23;
         case 22 -> 9;
         case 23 -> 4;
         case 24 -> 7;
         case 25 -> 12;
         case 26 -> 5;
         case 27 -> 39;
         case 28 -> 42;
         case 29 -> 6;
         case 30 -> 31;
         case 31 -> 47;
         case 32 -> 18;
         case 33 -> 10;
         case 34 -> 32;
         case 35 -> 54;
         case 36 -> 46;
         case 37 -> 1;
         case 38 -> 25;
         case 39 -> 29;
         case 40 -> 57;
         case 41 -> 38;
         case 42 -> 33;
         case 43 -> 34;
         case 44 -> 40;
         case 45 -> 26;
         case 46 -> 48;
         case 47 -> 45;
         case 48 -> 49;
         case 49 -> 13;
         case 50 -> 20;
         case 51 -> 59;
         case 52 -> 37;
         case 53 -> 8;
         case 54 -> 35;
         case 55 -> 2;
         case 56 -> 3;
         case 57 -> 56;
         case 58 -> 44;
         case 59 -> 21;
         case 60 -> 0;
         case 61 -> 27;
         case 62 -> 22;
         default -> 63;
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

   private static void a() {
      f[0] = "G%h6";
      f[1] = int.class;
      g[1] = "java/lang/Integer";
      f[2] = "r2\"LH\u001ey=3\u0003/\u001c|6,b\u0013\u0006W5\u0016B\u0013\u001c| \u0011U\u0005\u0017h'=B\b";
      f[3] = "i|\u00046";
      f[4] = "cMso";
      f[5] = "d@$G";
      f[6] = "\u001arUR";
      f[7] = "\u0010\"wj";
      f[8] = "@nr0";
      f[9] = "c'D\u001d";
      f[10] = ".;\u0003\u0000";
      f[11] = "aZ-1mojU<~\faa^8$";
      f[12] = "?\u0002eyZ-x\u0004~#*C\u0004\u0005\u007fj\u0010!dJdlW";
      f[13] = "86\fJU%?(\tC(a\u0004v\u0012\u0018\u0018e9q\f\u001d\u0011";
      f[14] = "\u0015gf\u0000\u0015>Ra}Zew.`|\u0013_2N/g\u0015\u0018";
      f[15] = "|,\nBE\u0002y)\rx%l\u007f\u007f\u0005\u0002\u0016\\:#\t\u0011zU$!W\u001a\u0013\u001d#=Zx";
      f[16] = "NjV\u00172f\tlMMB\u0016umL\u0004xj\u0015\"W\u0002?";
      f[17] = "l=5K\u0002W+;.\u0011r'(\u0004tE\n]kd;^\f\u001a";
      f[18] = "/b\u00078{,hd\u001cb\u000bd\u0014e\u001d+1 t*\u0006-v";
      f[19] = "\u0019\u0003\u0005?{K\u001c\u0006\u0002\u0005;%\u001eV\u0006>>CRRA~D";
      f[20] = "6qG[b.qw\\\u0001\u0012q\rv]H(\"m9FNo";
      f[21] = "g1xi/Db4\u007fSy*gl\"1hA/-65\u0010\u0010l8%+{X-,!S";
      f[22] = "W,=ce\bR):Y:fPy>b \u0000\u001c}y\"Z_Rpx5j\u001a\u000e|kYd\\\u0012*s(8\u0017\u0000;\u0002";
      f[23] = "\u0012;obG=U=t87\\)<uq\r1IsnwJ";
      f[24] = "puO0\u001b]upH\nx3w L1^U;$\u000bq$\nu)\nf\u0014O)%\u0019\n\u001aB/u\u0013x_Y8sp";
      f[25] = "\n4)?I#M22e9r133,\u0003/Q|(*D";
      f[26] = "<F2=\u001479C5\u0007JY?\u0015=}GizI1n+`dKoeB(cWb\u0007";
      f[27] = "`z\rMp}'|\u0016\u0017\u0000\n[\u007fN_d5b|O\u001da";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, kr.class.getClassLoader());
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
            var12 = f(776146786482740L, 0L);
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
            var23 = f(776146786482740L, 0L);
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
            var23 = f(776146786482740L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'I' && var8 != 239 && var8 != 162 && var8 != 207) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'H') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 246) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'I') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 239) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 162) {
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
         throw new RuntimeException("a/kr" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
