package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class kL {
   private static String r;
   private static long a;
   private static String[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static long e;
   private static Object[] f;
   private static String[] g;

   public static @Nullable CEi a(wX var0, CNZ var1, @Nullable sG var2, @Nullable i9 var3) {
      long var4 = a ^ 63472567792593L;
      AY[] var10000 = b<"î">(-2184473988959705645L, var4);
      Kd var7 = b<"î">(var1, -2185941590574169440L, var4);
      AY[] var6 = var10000;

      try {
         if (var7 == null) {
            return null;
         }
      } catch (Pl var11) {
         throw b<"î">(var11, -2184753943541726042L, var4);
      }

      label90: {
         label89: {
            label88: {
               label87: {
                  try {
                     var17 = var3;
                     if (var6 == null) {
                        break label87;
                     }

                     if (var3 == null) {
                        break label88;
                     }
                  } catch (Pl var16) {
                     throw b<"î">(var16, -2184753943541726042L, var4);
                  }

                  var17 = var3;
               }

               try {
                  var18 = b<"ñ">(var17, var1, -2184710738414651990L, var4);
                  if (var6 == null) {
                     break label90;
                  }

                  if (!var18) {
                     break label89;
                  }
               } catch (Pl var15) {
                  throw b<"î">(var15, -2184753943541726042L, var4);
               }
            }

            var18 = false;
            break label90;
         }

         var18 = true;
      }

      boolean var8 = var18;

      label72: {
         try {
            if (var1 == b<"n">(-2184549889490449154L, var4)) {
               var19 = b<"î">(var2, -2184667669716417381L, var4);
               break label72;
            }
         } catch (Pl var14) {
            throw b<"î">(var14, -2184753943541726042L, var4);
         }

         var19 = null;
      }

      String var9 = var19;

      label64: {
         label63: {
            label62: {
               label61: {
                  try {
                     var20 = var9;
                     if (var6 == null) {
                        break label61;
                     }

                     if (var9 == null) {
                        break label62;
                     }
                  } catch (Pl var13) {
                     throw b<"î">(var13, -2184753943541726042L, var4);
                  }

                  var20 = var9;
               }

               try {
                  var21 = b<"î">(var20, -2184421878139687008L, var4);
                  if (var6 == null) {
                     break label64;
                  }

                  if (!var21) {
                     break label63;
                  }
               } catch (Pl var12) {
                  throw b<"î">(var12, -2184753943541726042L, var4);
               }
            }

            var21 = false;
            break label64;
         }

         var21 = true;
      }

      boolean var10 = var21;
      return new CEi(var0, var7, p(var1, var2), var8, var10);
   }

   private static native String p(CNZ var0, @Nullable sG var1);

   private static native String h(String var0);

   static {
      Loader.initClass(kL.class);
      _2450436427ce3c321740d32d96e53c83();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 17774;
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
         throw new RuntimeException("a/kL", var11);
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
         throw new RuntimeException("a/kL" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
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
         case 0 -> 34;
         case 1 -> 37;
         case 2 -> 43;
         case 3 -> 50;
         case 4 -> 46;
         case 5 -> 62;
         case 6 -> 53;
         case 7 -> 14;
         case 8 -> 30;
         case 9 -> 45;
         case 10 -> 17;
         case 11 -> 32;
         case 12 -> 5;
         case 13 -> 31;
         case 14 -> 59;
         case 15 -> 54;
         case 16 -> 2;
         case 17 -> 60;
         case 18 -> 61;
         case 19 -> 47;
         case 20 -> 41;
         case 21 -> 28;
         case 22 -> 18;
         case 23 -> 51;
         case 24 -> 57;
         case 25 -> 36;
         case 26 -> 55;
         case 27 -> 24;
         case 28 -> 29;
         case 29 -> 44;
         case 30 -> 23;
         case 31 -> 10;
         case 32 -> 15;
         case 33 -> 35;
         case 34 -> 9;
         case 35 -> 12;
         case 36 -> 40;
         case 37 -> 38;
         case 38 -> 25;
         case 39 -> 20;
         case 40 -> 1;
         case 41 -> 19;
         case 42 -> 22;
         case 43 -> 56;
         case 44 -> 26;
         case 45 -> 3;
         case 46 -> 16;
         case 47 -> 48;
         case 48 -> 0;
         case 49 -> 8;
         case 50 -> 33;
         case 51 -> 49;
         case 52 -> 4;
         case 53 -> 7;
         case 54 -> 6;
         case 55 -> 21;
         case 56 -> 52;
         case 57 -> 13;
         case 58 -> 42;
         case 59 -> 11;
         case 60 -> 39;
         case 61 -> 27;
         case 62 -> 58;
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
      f[0] = "ZLR\u001e";
      f[1] = "\u001db\u0005`";
      f[2] = "\u0012\u000b\u0015\u0006";
      f[3] = "c;HFCh\u0003";
      f[4] = "F:hz";
      f[5] = "t\u0011,\"<O\u007f\u001e=mAWl\u00194$";
      f[6] = "K\b 8[";
      f[7] = "!Oy\u0007";
      f[8] = "}\u0019\u0013\"";
      f[9] = "lx<+";
      f[10] = "& r\u000f";
      f[11] = boolean.class;
      g[11] = "java/lang/Boolean";
      f[12] = "R\u000f}\u0017";
      f[13] = "\u001d_{ \u0013!\u0016Pjor/\u001d[n5";
      f[14] = "kLLws{2H\u00038MXT\u0015Lk)`7P\u001d:=\u0001kLLws{2H\u00038M";
      f[15] = "w,cCz*0\"8K\u001d\u0007Mgg^~ q$jS!J";
      f[16] = "\u0014&o\u0000e8O|s\u0000\u000e$$~/\u0004j7G;~U~V\u001b0d\u0004io\u0015/{\u0012\u000e";
      f[17] = "v\u000f[|!mi\u0012RMr]`\u0015\u0005}\u007f/c\u000b\u0007Mj=/E_?i#-u";
      f[18] = "^\u0004zj,_\t\u0004t>H^c\t/>,S\u0000L~o8";
      f[19] = "na\u00014}F:s\\ LGS-\r',]*)\b}}#hu\u001a%&\u001f+x\u0017zL";
      f[20] = "GE+WN\b\u0013WvC\u007f\u0004z\f*Y\u001c\u0007FO'TCmEE6H\u0018TKZ)^\u007f";
      f[21] = "\u001ckQ\n)qWnT\u0006Y\t%/\u0003\u0019e5\u001bmW\u000fhJ";
      f[22] = "?2\u0001fBRzcPr#v\u00039\u001c`BVc~\u0012;J1";
   }

   private static native Class b(long var0, long var2);

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static native Field b(Class var0, String var1, Class var2);

   private static native Field c(long var0, long var2);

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

   private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(long var0, long var2);

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'w' && var8 != 252 && var8 != 'n' && var8 != 234) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 241) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 238) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'w') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 252) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'n') {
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

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _2450436427ce3c321740d32d96e53c83();
}
