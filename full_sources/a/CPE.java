package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public enum CPE {
   m,
   C,
   N,
   B,
   h;

   private final String U;
   private static final long a = odd.Hv(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[15];
   private static final String[] c = new String[15];

   CPE(String var3) {
      this.U = var3;
   }

   public String e() {
      return this.U;
   }

   public Comparator<HS> S() {
      long var1 = a ^ 106602562602929L;
      long var3 = var1 ^ 534741429925L;

      try {
         switch (this) {
            case m:
               return (var2, var3x) -> {
                  var3 = a ^ var3;
                  return a<"È">(a<"O">(var2, -1650959740706792548L, var3), a<"O">(var3x, -1650959740706792548L, var3), -1650635755083875290L, var3);
               };
            case C:
               return Comparator.<HS>comparingInt(HS::i).thenComparingInt(HS::p);
            case N:
               return Comparator.comparingInt(HS::I);
            case B:
               return Comparator.comparing(HS::z);
            case h:
               return Comparator.comparing(HS::L);
            default:
               throw new MatchException(null, null);
         }
      } catch (MatchException var5) {
         throw a<"È">(var5, -4235577275412764330L, var1);
      }
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 118591449184248L;
      a();
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var9 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[10];
      int var6 = 0;
      String var5 = "\u0089\u0016ê\u0090\u0013\u009bcs\b§[.°\u001fÐÚÛ\u0010Åºyþ6UÁ?ä\u009c&ë6X¤ä\b[§\nLfÌ\u008a#\bïðÛ\nb\u0084\u007fÏ\b\u009aØý\bI\u0093b@\u0010È\u0087BáÌÆÞf,®ÓÚø5\u007f\u0094\u0018\u0016Ï\u0012\u0094ÌÝ R\u00ad8\u0096årêî\u007f\u0011? :×GW\u0089";
      int var7 = "\u0089\u0016ê\u0090\u0013\u009bcs\b§[.°\u001fÐÚÛ\u0010Åºyþ6UÁ?ä\u009c&ë6X¤ä\b[§\nLfÌ\u008a#\bïðÛ\nb\u0084\u007fÏ\b\u009aØý\bI\u0093b@\u0010È\u0087BáÌÆÞf,®ÓÚø5\u007f\u0094\u0018\u0016Ï\u0012\u0094ÌÝ R\u00ad8\u0096årêî\u007f\u0011? :×GW\u0089"
         .length();
      char var4 = '\b';
      int var12 = -1;

      label28:
      while (true) {
         String var13 = var5.substring(++var12, var12 + var4);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var1.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var0[var6++] = var19;
                  if ((var12 += var4) >= var7) {
                     m = new CPE(var0[4]);
                     C = new CPE(var0[8]);
                     N = new CPE(var0[9]);
                     B = new CPE(var0[2]);
                     h = new CPE(var0[7]);
                     return;
                  }

                  var4 = var5.charAt(var12);
                  break;
               default:
                  var0[var6++] = var19;
                  if ((var12 += var4) < var7) {
                     var4 = var5.charAt(var12);
                     continue label28;
                  }

                  var5 = "P\u001dIÄ&Î=0\u0010}\\\rc&\u0011Ú\u0090@®\u0091:ªi¼¼";
                  var7 = "P\u001dIÄ&Î=0\u0010}\\\rc&\u0011Ú\u0090@®\u0091:ªi¼¼".length();
                  var4 = '\b';
                  var12 = -1;
            }

            var13 = var5.substring(++var12, var12 + var4);
            var10001 = 0;
         }
      }
   }

   private static MatchException a(MatchException var0) {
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

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      }

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 26;
         case 1 -> 15;
         case 2 -> 47;
         case 3 -> 7;
         case 4 -> 51;
         case 5 -> 45;
         case 6 -> 20;
         case 7 -> 54;
         case 8 -> 39;
         case 9 -> 38;
         case 10 -> 50;
         case 11 -> 1;
         case 12 -> 53;
         case 13 -> 48;
         case 14 -> 5;
         case 15 -> 6;
         case 16 -> 23;
         case 17 -> 44;
         case 18 -> 22;
         case 19 -> 49;
         case 20 -> 9;
         case 21 -> 43;
         case 22 -> 27;
         case 23 -> 2;
         case 24 -> 3;
         case 25 -> 36;
         case 26 -> 25;
         case 27 -> 29;
         case 28 -> 11;
         case 29 -> 37;
         case 30 -> 0;
         case 31 -> 59;
         case 32 -> 55;
         case 33 -> 34;
         case 34 -> 42;
         case 35 -> 32;
         case 36 -> 14;
         case 37 -> 35;
         case 38 -> 30;
         case 39 -> 46;
         case 40 -> 62;
         case 41 -> 8;
         case 42 -> 28;
         case 43 -> 16;
         case 44 -> 57;
         case 45 -> 61;
         case 46 -> 60;
         case 47 -> 52;
         case 48 -> 4;
         case 49 -> 63;
         case 50 -> 19;
         case 51 -> 56;
         case 52 -> 17;
         case 53 -> 10;
         case 54 -> 41;
         case 55 -> 40;
         case 56 -> 13;
         case 57 -> 24;
         case 58 -> 58;
         case 59 -> 33;
         case 60 -> 31;
         case 61 -> 18;
         case 62 -> 21;
         default -> 12;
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

      c[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      b[0] = "uum*\u0007";
      b[1] = "\u001c9!\u0018Bdi\u0019*\u0017S+\b\u0017!\u001cWq|";
      b[2] = "\u0014&\u001d1!V\nQ";
      b[3] = "\u00006+W";
      b[4] = "\u0011]";
      b[5] = ")\u0019\u001a+";
      b[6] = ">U";
      b[7] = "\u00003";
      b[8] = int.class;
      c[8] = "java/lang/Integer";
      b[9] = "/q?I^w$~.\u0006=z1s!m\bx `=A\u001fu";
      b[10] = "A8 i4\u0018J71&U\u0016A<5|";
      b[11] = "L^%B+D\u0017Fv\u000fQ\u0019v\u0003<H;\u0015G]sH.t";
      b[12] = "t[\u0005 ^\u001f:^S\u0010~c:\u0004\u0003/^\u0012\u007f\u0007\u0006\u0010\u0015\u0002$U\b+\u0017R'P8";
      b[13] = "\u0019__hG&WZ\tX\\Z\u0017Q\f=\n6[[\u001c\"5dCU\u0007gY(IE\u0018X";
      b[14] = "\u0010[>G]E\u0016GbPd\u0015+\u001c.\u0011\u000e\u001d\u001aBa\u0011\u001b|\u0017RfA\u0005MI\u001dfTdB\u0017R6T\u0006\u0005\u0016\u001b'+";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, CPE.class.getClassLoader());
            b[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = b(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            b[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  b[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(732616169462802L, 0L);
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = b(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = a(var23, var10, var15, var13, var14);
         if (var26 != null) {
            b[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(732616169462802L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = b(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  b[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(732616169462802L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 243 && var8 != 'o' && var8 != 'h' && var8 != 242) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'O') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 200) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 243) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'o') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'h') {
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

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/CPE" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
