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

public class kI extends Z2<qp> {
   public static final kI S;
   private static final long a = odd.dX(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[28];
   private static final String[] g = new String[28];

   private kI(long var1, int var3) {
      long var4 = (var1 << 32 | (long)var3 << 32 >>> 32) ^ a;
      super(
         new C7(
            a<"d">(25729, 7440491717970221253L ^ var4),
            List.of(new rr(a<"d">(16272, 7602851820914672593L ^ var4), new lR(b<"Ù">(-7409833607967972162L, var4), null, false), false)),
            List.of(
               new Bn(a<"d">(12156, 5640462281612989244L ^ var4), null),
               new Bn(a<"d">(11316, 3112007958847295610L ^ var4), null),
               new Bn(a<"d">(25051, 2257542907799068056L ^ var4), null),
               new Bn(a<"d">(7359, 8414367299735593209L ^ var4), null),
               new Bn(a<"d">(24493, 1601736277047174127L ^ var4), null),
               new Bn(a<"d">(12296, 2351134158801177671L ^ var4), null),
               new Bn(a<"d">(9756, 3015385212526565977L ^ var4), null),
               new Bn(a<"d">(2383, 39217705324000520L ^ var4), null)
            )
         ),
         qp.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My T(qp var1, int var2) {
      long var3 = a ^ 99547536545160L;

      try {
         switch (var2) {
            case 0:
               return b<"z">(var1, 1011871913170073110L, var3);
         }
      } catch (Pl var5) {
         throw b<"õ">(var5, 1011662875033510919L, var3);
      }

      throw b<"n">(this, var2, 1011320992807797918L, var3);
   }

   public f3 t(qp var1, int var2) {
      long var3 = a ^ 83029744513769L;

      try {
         switch (var2) {
            case 0:
               return b<"z">(var1, -6239424531977726429L, var3);
            case 1:
               return b<"z">(var1, -6238805883169017744L, var3);
            case 2:
               return b<"z">(var1, -6237968413560283743L, var3);
            case 3:
               return b<"z">(var1, -6239595404299835173L, var3);
            case 4:
               return b<"z">(var1, -6239663979682696832L, var3);
            case 5:
               return b<"z">(var1, -6239491285955856118L, var3);
            case 6:
               return b<"z">(var1, -6239309917261936360L, var3);
            case 7:
               return b<"z">(var1, -6239668834775735503L, var3);
            default:
               throw b<"n">(this, var2, -6238732379043315452L, var3);
         }
      } catch (Pl var5) {
         throw b<"õ">(var5, -6238832333253639322L, var3);
      }
   }

   public qp Z() {
      return new qp();
   }

   static {
      long var9 = a ^ 7494195749854L;
      long var11 = (var9 ^ 120533490186999L) >>> 32;
      int var13 = (int)((var9 ^ 120533490186999L) << 32 >>> 32);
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
      String var4 = "r\u00815:7\u0086X3ó§R²\u00161bS\u0018?çvsàù\r\nðÃpZØ\u0083\u0084äT\u0092\u0096\u0016åÔàO\u0018v\u009dõ\u0081Ï¸!Çc÷~\u0018î±¥'a\u0098\\å\u0084Õ\u008b\u0081\u0010â¬[È¸÷A>¸Té4/\u0017.\u0003 uõ>\u0099\u0012 T\u000eê|Ë£õ\u0092\r ¸e\u00ad°nèM-àÞ\u0001\u0010¥ELI \u0082wZµrâL\u000bàýUßç}d)ªç\u0091!kËiÈMZA?}ÛhW =J®\u0000\u0019¬\u0014u}ÿ9êä*\u0091\nÙã§°ÁTý±®ëoÓ±\u008b.j\u0010h¯ON\b@ååIZðÔ®\u009cfm";
      int var6 = "r\u00815:7\u0086X3ó§R²\u00161bS\u0018?çvsàù\r\nðÃpZØ\u0083\u0084äT\u0092\u0096\u0016åÔàO\u0018v\u009dõ\u0081Ï¸!Çc÷~\u0018î±¥'a\u0098\\å\u0084Õ\u008b\u0081\u0010â¬[È¸÷A>¸Té4/\u0017.\u0003 uõ>\u0099\u0012 T\u000eê|Ë£õ\u0092\r ¸e\u00ad°nèM-àÞ\u0001\u0010¥ELI \u0082wZµrâL\u000bàýUßç}d)ªç\u0091!kËiÈMZA?}ÛhW =J®\u0000\u0019¬\u0014u}ÿ9êä*\u0091\nÙã§°ÁTý±®ëoÓ±\u008b.j\u0010h¯ON\b@ååIZðÔ®\u009cfm"
         .length();
      char var3 = 16;
      int var15 = -1;

      label27:
      while (true) {
         String var16 = var4.substring(++var15, var15 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var16.getBytes("ISO-8859-1"));
            String var22 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var22;
                  if ((var15 += var3) >= var6) {
                     c = var7;
                     d = new ConcurrentHashMap();
                     S = new kI(var11, var13);
                     return;
                  }

                  var3 = var4.charAt(var15);
                  break;
               default:
                  var7[var5++] = var22;
                  if ((var15 += var3) < var6) {
                     var3 = var4.charAt(var15);
                     continue label27;
                  }

                  var4 = "EU ÀZ7UT\u0083Nmé\u0001µÊ³goÂgø\u009a \u0096ðÝb\u008c/&\u0081¢\u0018×~î}À\u0013ð-¿Õ\u0084üRoi\u009fòM.Ì/\u001dÑw";
                  var6 = "EU ÀZ7UT\u0083Nmé\u0001µÊ³goÂgø\u009a \u0096ðÝb\u008c/&\u0081¢\u0018×~î}À\u0013ð-¿Õ\u0084üRoi\u009fòM.Ì/\u001dÑw".length();
                  var3 = ' ';
                  var15 = -1;
            }

            var16 = var4.substring(++var15, var15 + var3);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 9582;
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
         throw new RuntimeException("a/kI", var11);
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
         throw new RuntimeException("a/kI" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 44;
         case 1 -> 43;
         case 2 -> 12;
         case 3 -> 37;
         case 4 -> 34;
         case 5 -> 31;
         case 6 -> 55;
         case 7 -> 32;
         case 8 -> 11;
         case 9 -> 25;
         case 10 -> 0;
         case 11 -> 17;
         case 12 -> 29;
         case 13 -> 7;
         case 14 -> 16;
         case 15 -> 15;
         case 16 -> 2;
         case 17 -> 50;
         case 18 -> 61;
         case 19 -> 1;
         case 20 -> 48;
         case 21 -> 60;
         case 22 -> 38;
         case 23 -> 14;
         case 24 -> 54;
         case 25 -> 6;
         case 26 -> 18;
         case 27 -> 42;
         case 28 -> 28;
         case 29 -> 30;
         case 30 -> 5;
         case 31 -> 41;
         case 32 -> 47;
         case 33 -> 53;
         case 34 -> 40;
         case 35 -> 23;
         case 36 -> 56;
         case 37 -> 9;
         case 38 -> 62;
         case 39 -> 46;
         case 40 -> 59;
         case 41 -> 19;
         case 42 -> 35;
         case 43 -> 22;
         case 44 -> 21;
         case 45 -> 39;
         case 46 -> 49;
         case 47 -> 58;
         case 48 -> 4;
         case 49 -> 13;
         case 50 -> 26;
         case 51 -> 3;
         case 52 -> 27;
         case 53 -> 57;
         case 54 -> 51;
         case 55 -> 33;
         case 56 -> 52;
         case 57 -> 8;
         case 58 -> 10;
         case 59 -> 45;
         case 60 -> 20;
         case 61 -> 36;
         case 62 -> 24;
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
      f[0] = "\u001527-";
      f[1] = "K^cM";
      f[2] = "oaa2";
      f[3] = int.class;
      g[3] = "java/lang/Integer";
      f[4] = "F\u0015X=";
      f[5] = "S?i)";
      f[6] = "\f\u000eVj&h\u0007\u0001G%Aj\u0002\nXD}p)\tbd}j\u0002\u001ceska\u0016\u001bIdf";
      f[7] = "V\u0013X~";
      f[8] = " \u000bK\b";
      f[9] = "c\u0013wu";
      f[10] = "\u0011\u0001\u0016[";
      f[11] = "LW|u\u001czGXm:}tLSi`";
      f[12] = "Ka=v*vH59\u0006\bL\u000f>fx$u]</:Z";
      f[13] = "T6o6\u00050\u0000erxk\u0010j0wu\f0\u00054}i\u000b";
      f[14] = "\u000f!\r\u0010\"mQ7Ws2W\u000f!\r\u0010\"mQ7W";
      f[15] = "vJ\u001fK+Lu\u001e\u001b;'v2\u0015DE%O`\u0017\r\u0007[Lg\u0019\u001d\u00056Nd\u0006\f;`\u001ca\u0017\u0016KeJ`\n|";
      f[16] = "W\u000e_|\u0007G\u0003]B2i@i\bG?\u000eG\u0006\fM#\t";
      f[17] = "1W|w^\u001f2\u0003x\u0007r%u\b'yP\u001c'\nn;.\u001f \u0004~9C\u001d#\u001bo\u0007\u0015AsSp7_\u00142\b\u001f";
      f[18] = "umES{$!>X\u001d\u0015\u001aKk]\u0010r$$oW\fu";
      f[19] = "mR\u0010^\u0002En\u0006\u0014.-\u007f*\u0003\u001dOL\u0012(\u0000\u0002^rC/\r\fP\u0019\u0011}\u0002\u0003.";
      f[20] = " |^z\u0014Lt/C4zraE\u0019+\bU`*\u001d!\u0014R";
      f[21] = "M.\u0007\u0018a5\u0019}\u001aV\u000f3s(\u001f[h5\u001c,\u0015Go";
      f[22] = "\rzF4\u000bVY)[zeG3|^w\u0002V\\xTk\u0005";
      f[23] = "E\u001f_\u0015j%\u0011LB[\u0004\n{\u0019GVc%\u0014\u001dMJd";
      f[24] = "/0q[ef,du+|\\o4oIs0<g,@\u0015akppMy283y+";
      f[25] = "k\u0011J.\u001a\u0011?BW`t\u000eU\u0017Rm\u0013\u0011:\u0013Xq\u0014";
      f[26] = "aI\n5n\u001db\u001d\u000eE\u007f'&\u0018\u0007$ J$\u001b\u00185\u001e\u001b#\u0016\u0016;uIq\u0019\u0019E";
      f[27] = "\u0014P\u000f\u001f[\u0011@\u0003\u0012Q5(*W\u001cC\fV[\u0017M\\^";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, kI.class.getClassLoader());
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
            var12 = f(775514893982490L, 0L);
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
            var23 = f(775514893982490L, 0L);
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
            var23 = f(775514893982490L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'z' && var8 != 216 && var8 != 217 && var8 != 206) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'n') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 245) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'z') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 216) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 217) {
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
         throw new RuntimeException("a/kI" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
