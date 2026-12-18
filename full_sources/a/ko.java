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

public class ko extends Z2<qO> {
   public static final ko S;
   private static final long a = odd.WW(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[32];
   private static final String[] g = new String[32];

   private ko(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"o">(28280, 8165152522308358185L ^ var1),
            List.of(
               new rr(a<"o">(3219, 2602179740543185603L ^ var1), new lR(b<"î">(-1003308897464493650L, var1), null, false), false),
               new rr(a<"o">(3156, 9092491916241891847L ^ var1), new lR(b<"î">(-1002414762343978991L, var1), null, false), false),
               new rr(a<"o">(16562, 905548922803830501L ^ var1), new lR(b<"î">(-1003308897464493650L, var1), null, false), false)
            ),
            List.of(
               new Bn(a<"o">(207, 8081318489593020048L ^ var1), null),
               new Bn(a<"o">(4399, 8850918127561404283L ^ var1), null),
               new Bn(a<"o">(1280, 6258577735248345941L ^ var1), null),
               new Bn(a<"o">(2764, 1520536489127572638L ^ var1), null),
               new Bn(a<"o">(20399, 6202078916185174513L ^ var1), null),
               new Bn(a<"o">(17250, 4779191785347824948L ^ var1), null),
               new Bn(a<"o">(29428, 2130237676382882985L ^ var1), null),
               new Bn(a<"o">(20539, 2471418581625417319L ^ var1), null)
            )
         ),
         qO.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My e(qO var1, int var2) {
      long var3 = a ^ 37961070947894L;

      try {
         switch (var2) {
            case 0:
               return b<"ó">(var1, -2125768632995542143L, var3);
            case 1:
               return b<"ó">(var1, -2126552213960031726L, var3);
            case 2:
               return b<"ó">(var1, -2125783524538970525L, var3);
            default:
               throw b<"Ö">(this, var2, -2126712757528447974L, var3);
         }
      } catch (Pl var5) {
         throw b<"ù">(var5, -2126433011580612534L, var3);
      }
   }

   public f3 z(qO var1, int var2) {
      long var3 = a ^ 115620497066127L;

      try {
         switch (var2) {
            case 0:
               return b<"ó">(var1, -4268639771459214905L, var3);
            case 1:
               return b<"ó">(var1, -4267631452079004360L, var3);
            case 2:
               return b<"ó">(var1, -4268804338570568364L, var3);
            case 3:
               return b<"ó">(var1, -4267407748097469619L, var3);
            case 4:
               return b<"ó">(var1, -4268116978970544399L, var3);
            case 5:
               return b<"ó">(var1, -4267243355116725715L, var3);
            case 6:
               return b<"ó">(var1, -4268209140499445729L, var3);
            case 7:
               return b<"ó">(var1, -4268007565273702027L, var3);
            default:
               throw b<"Ö">(this, var2, -4267348476659738492L, var3);
         }
      } catch (Pl var5) {
         throw b<"ù">(var5, -4268233975289547021L, var3);
      }
   }

   public qO W() {
      return new qO();
   }

   static {
      long var9 = a ^ 22807344391835L;
      long var11 = var9 ^ 40257790792843L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[12];
      int var5 = 0;
      String var4 = "5[O^Áö\t\u001f\u0090\u000bp\u0018»°b,\u0093Xv3\u008a °\u009fÚl\\Çã\u0012yG ±wçQEæÉ\u009c±È»\u0018«\u008b²ìslç¤ÿÆ\u009d¡¢\u0092U¨ùú\u0092\u0000\u0018äÞ«ãa²\u00ad\u0085Öõn\u008bu_\u008aò[M×Ú¸>ä0 $4\u0094v\u008fMmP1\u0013H\u0080:\u001aÎ\u0094\u001b¸Kß\u0000¹Cr\u0099¶:\u0097\u0011HHl\u0010®Õv¿\u007f\u0001VänX+\b¼ý_\u009d Ö\"=£Gtp-Ìë\u0087-\u009fª$ÊPyv\nN¡\u0082\u0099ÆR9\u0095^\u00ad\u0093\u001b\u0010y«æG!ª\u0080O\u0091&ü}An\u008fk fKâmO\"PÔÙ\u009bãïaóÌ¶\u0000n=!+z\u0001Å\u0098\r\u0016÷/ez\u0098\u0010úp\u00111\u0006\u0010 o²/\u0010ì}Ø\u0005ã\u0018¦\u0090F%lù\u0099¦xù\u008eÐ©ÅÝê\u007fÛw$°e<f";
      int var6 = "5[O^Áö\t\u001f\u0090\u000bp\u0018»°b,\u0093Xv3\u008a °\u009fÚl\\Çã\u0012yG ±wçQEæÉ\u009c±È»\u0018«\u008b²ìslç¤ÿÆ\u009d¡¢\u0092U¨ùú\u0092\u0000\u0018äÞ«ãa²\u00ad\u0085Öõn\u008bu_\u008aò[M×Ú¸>ä0 $4\u0094v\u008fMmP1\u0013H\u0080:\u001aÎ\u0094\u001b¸Kß\u0000¹Cr\u0099¶:\u0097\u0011HHl\u0010®Õv¿\u007f\u0001VänX+\b¼ý_\u009d Ö\"=£Gtp-Ìë\u0087-\u009fª$ÊPyv\nN¡\u0082\u0099ÆR9\u0095^\u00ad\u0093\u001b\u0010y«æG!ª\u0080O\u0091&ü}An\u008fk fKâmO\"PÔÙ\u009bãïaóÌ¶\u0000n=!+z\u0001Å\u0098\r\u0016÷/ez\u0098\u0010úp\u00111\u0006\u0010 o²/\u0010ì}Ø\u0005ã\u0018¦\u0090F%lù\u0099¦xù\u008eÐ©ÅÝê\u007fÛw$°e<f"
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
                     S = new ko(var11);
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

                  var4 = "cIÈ\u0082%\u0017\u0087\u009a\u0094Xn^&Ä\u001cúAê\u0095Ó¯Þú\u0086\u0010ùbõ3®?xéê¤Q\b#xÎ\u0082";
                  var6 = "cIÈ\u0082%\u0017\u0087\u009a\u0094Xn^&Ä\u001cúAê\u0095Ó¯Þú\u0086\u0010ùbõ3®?xéê¤Q\b#xÎ\u0082".length();
                  var3 = 24;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 3143;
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
         throw new RuntimeException("a/ko", var11);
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
         throw new RuntimeException("a/ko" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 7;
         case 1 -> 0;
         case 2 -> 25;
         case 3 -> 62;
         case 4 -> 39;
         case 5 -> 34;
         case 6 -> 56;
         case 7 -> 8;
         case 8 -> 19;
         case 9 -> 32;
         case 10 -> 2;
         case 11 -> 38;
         case 12 -> 30;
         case 13 -> 33;
         case 14 -> 15;
         case 15 -> 59;
         case 16 -> 22;
         case 17 -> 57;
         case 18 -> 36;
         case 19 -> 46;
         case 20 -> 28;
         case 21 -> 40;
         case 22 -> 45;
         case 23 -> 41;
         case 24 -> 51;
         case 25 -> 21;
         case 26 -> 3;
         case 27 -> 24;
         case 28 -> 5;
         case 29 -> 48;
         case 30 -> 60;
         case 31 -> 10;
         case 32 -> 1;
         case 33 -> 50;
         case 34 -> 49;
         case 35 -> 63;
         case 36 -> 29;
         case 37 -> 17;
         case 38 -> 23;
         case 39 -> 61;
         case 40 -> 27;
         case 41 -> 44;
         case 42 -> 13;
         case 43 -> 53;
         case 44 -> 37;
         case 45 -> 11;
         case 46 -> 47;
         case 47 -> 42;
         case 48 -> 55;
         case 49 -> 9;
         case 50 -> 16;
         case 51 -> 14;
         case 52 -> 58;
         case 53 -> 18;
         case 54 -> 6;
         case 55 -> 43;
         case 56 -> 52;
         case 57 -> 12;
         case 58 -> 4;
         case 59 -> 54;
         case 60 -> 20;
         case 61 -> 31;
         case 62 -> 35;
         default -> 26;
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
      f[0] = "*4&\u001c";
      f[1] = "W4;{";
      f[2] = "O7o\u001f";
      f[3] = "8q\u000ft";
      f[4] = "2i\u001a]";
      f[5] = int.class;
      g[5] = "java/lang/Integer";
      f[6] = "-\u0005\u000bg7\u0016&\n\u001a(P\u0014#\u0001\u0005Il\u000e\b\u0002?il\u0014#\u00178~z\u001f7\u0010\u0014iw";
      f[7] = "9ly\u0012";
      f[8] = "(\u0006\u0013M";
      f[9] = "~\tJ{";
      f[10] = "X+L\u0004";
      f[11] = "8e%v";
      f[12] = "6TZ\u0015bB=[KZ\u0003L6PO\u0000";
      f[13] = "\u0001b_\u0012:EVt\u0013\u0018\u0007'80\r\u0005j\u000b\u0004wZ\u001dg";
      f[14] = "\u0012]_UxY\u001cQTi=;\u0012]_UxY\u001cQT";
      f[15] = "GU\u0010\f*o\u0010C\\\u0006\u0017*~\u0007B\u001bz!B@\u0015\u0003w";
      f[16] = "y\u0011^w\u0015\u0000;\n\u0000\"u-CU[7K\u001f<\t\u000b0\u001er";
      f[17] = "&\u000eA;\u0016Nd\u0015\u001fnvc\u001cKEb\u0010Sr\u001e\u0000;\u0013< \u001e\u0012rJ\u0001#J\u0011ov";
      f[18] = ":1?\u0014*Lx*aAJS\u0000u:TtS\u007f)jS!><r`J%Pi79IJ\u000e9.mMt\u0007lwm,";
      f[19] = "}\u0018fqcG!Ha$\u000eE*##53^x\u001dtst\u0003";
      f[20] = "+,.oL\n|:beqv\u0012~|x\u001cD.9+`\u0011";
      f[21] = "l%PV^~.>\u000e\u0003>eVgWV\u0003q5=U\u0002_\fmeVSCo7g\u0002\u000f>";
      f[22] = "5\u0017i[;Cb\u0001%Q\u0006?s|mFc\u0012~@*\u0011{\u001f";
      f[23] = "?\u000fg4t9h\u0019+>I}\u0006]5#$w:\u001ab;)";
      f[24] = "\u0000axe\u007f^Bz&0\u001fM:$|<yCTq9ez,\u0006q+,#\u0011\u0005%(1\u001f";
      f[25] = "%KH\t\u00106r]\u0004\u0003-e\u001c\u0019\u001a\u001e@x ^M\u0006M";
      f[26] = "\u0012[\u0016\u00016%\u001cW\u001d=IG\u0012[\u0016\u00016%\u001cW\u001d";
      f[27] = "m\u0007+s\u001en:\u0011gy#\u0003TUydN h\u0012.|C";
      f[28] = "@%3P\u0010o\u00173\u007fZ-2ywaG@!E06_M";
      f[29] = "-\u001a\t45~o\u0001WaU~\u0017^\ftkah\u0002\\s>\f+YVj:b~\u001c\u000fiU3/\nGpjs(\nH\f";
      f[30] = "~PUZt0)F\u0019PIKG\u0005\u0011B'f9\n\u0001J ";
      f[31] = "%(ee*\u0002yxb0G\u0000u\u0013#\"-\u0013rm,2%\u0014";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, ko.class.getClassLoader());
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
            var12 = f(862145065974229L, 0L);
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
            var23 = f(862145065974229L, 0L);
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
            var23 = f(862145065974229L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 243 && var8 != 204 && var8 != 238 && var8 != 'M') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 214) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 249) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 243) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 204) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 238) {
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
         throw new RuntimeException("a/ko" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
