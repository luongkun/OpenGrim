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
import java.util.Set;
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

public class Ci {
   private static Set<String> o;
   private static long a;
   private static String[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] f;

   public static @Nullable String l(@Nullable sG param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Ci.a J
      // 03: ldc2_w 138240662385466
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 8947440159144822230
      // 0b: lload 1
      // 0c: invokedynamic Ñ (JJ)[La/AY; bsm=a/Ci.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnull 5e
      // 17: ifnonnull 33
      // 1a: goto 27
      // 1d: ldc2_w 8947377882154956785
      // 20: lload 1
      // 21: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ci.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: athrow
      // 27: aconst_null
      // 28: areturn
      // 29: ldc2_w 8947377882154956785
      // 2c: lload 1
      // 2d: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ci.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: aload 0
      // 34: sipush 5942
      // 37: ldc2_w 6316947488218135489
      // 3a: lload 1
      // 3b: lxor
      // 3c: invokedynamic n (IJ)Ljava/lang/String; bsm=a/Ci.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: ldc2_w 8947280440331210822
      // 44: lload 1
      // 45: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/Optional; bsm=a/Ci.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/Ci.lambda$mob$0 (La/sG;)Ljava/util/Optional;, (La/sG;)Ljava/util/Optional; ]
      // 4f: invokevirtual java/util/Optional.flatMap (Ljava/util/function/Function;)Ljava/util/Optional;
      // 52: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/Ci.lambda$mob$1 (La/sG;)Ljava/util/Optional;, (La/sG;)Ljava/util/Optional; ]
      // 57: invokevirtual java/util/Optional.flatMap (Ljava/util/function/Function;)Ljava/util/Optional;
      // 5a: aconst_null
      // 5b: invokevirtual java/util/Optional.orElse (Ljava/lang/Object;)Ljava/lang/Object;
      // 5e: checkcast java/lang/String
      // 61: areturn
      // try (8 -> 12): 13 a/Pl
      // try (11 -> 19): 19 a/Pl
   }

   public static boolean a(@Nullable String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Ci.a J
      // 03: ldc2_w 11602375402808
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -6185194512562678828
      // 0b: lload 1
      // 0c: invokedynamic Ñ (JJ)[La/AY; bsm=a/Ci.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: ifnull 44
      // 16: getstatic a/Ci.o Ljava/util/Set;
      // 19: aload 0
      // 1a: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 1f: aload 3
      // 20: ifnull 41
      // 23: goto 30
      // 26: ldc2_w -6185395087134055949
      // 29: lload 1
      // 2a: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ci.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: ifeq 44
      // 33: goto 40
      // 36: ldc2_w -6185395087134055949
      // 39: lload 1
      // 3a: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ci.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: bipush 1
      // 41: goto 45
      // 44: bipush 0
      // 45: ireturn
      // try (8 -> 15): 16 a/Pl
      // try (10 -> 21): 22 a/Pl
   }

   static {
      Loader.initClass(Ci.class);
      _44c0207ea22d413f5626ba8730567127();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 20694;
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
         throw new RuntimeException("a/Ci", var11);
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
         throw new RuntimeException("a/Ci" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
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
         case 0 -> 13;
         case 1 -> 35;
         case 2 -> 27;
         case 3 -> 29;
         case 4 -> 21;
         case 5 -> 61;
         case 6 -> 0;
         case 7 -> 58;
         case 8 -> 19;
         case 9 -> 10;
         case 10 -> 30;
         case 11 -> 34;
         case 12 -> 31;
         case 13 -> 60;
         case 14 -> 32;
         case 15 -> 25;
         case 16 -> 43;
         case 17 -> 45;
         case 18 -> 48;
         case 19 -> 42;
         case 20 -> 39;
         case 21 -> 23;
         case 22 -> 55;
         case 23 -> 59;
         case 24 -> 38;
         case 25 -> 11;
         case 26 -> 56;
         case 27 -> 57;
         case 28 -> 40;
         case 29 -> 2;
         case 30 -> 53;
         case 31 -> 22;
         case 32 -> 6;
         case 33 -> 47;
         case 34 -> 49;
         case 35 -> 54;
         case 36 -> 17;
         case 37 -> 20;
         case 38 -> 62;
         case 39 -> 3;
         case 40 -> 33;
         case 41 -> 12;
         case 42 -> 36;
         case 43 -> 18;
         case 44 -> 51;
         case 45 -> 8;
         case 46 -> 28;
         case 47 -> 4;
         case 48 -> 46;
         case 49 -> 1;
         case 50 -> 5;
         case 51 -> 50;
         case 52 -> 44;
         case 53 -> 26;
         case 54 -> 15;
         case 55 -> 14;
         case 56 -> 37;
         case 57 -> 63;
         case 58 -> 52;
         case 59 -> 24;
         case 60 -> 41;
         case 61 -> 9;
         case 62 -> 7;
         default -> 16;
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

   private static void a() {
      e[0] = "Kb\u0012c";
      e[1] = "-Sd*3\u0019&\\ueN\u00015[|,";
      e[2] = "\u000fk\\&/x\u0011cFiN}\u0011cE)`a";
      e[3] = "\u0012\u0019#w";
      e[4] = "C~p^";
      e[5] = "'xF\u001d";
      e[6] = "9\u0005_D:\u0016Y";
      e[7] = "y+KqADr$Z> Jy/^d";
      e[8] = "\u0005c\u000b\u0015\u0006LU`\u0010P}W??_T\u0012\u0004Bn\u0017\u0013\u001c>\u00045\u0014AGCU}SO}";
      e[9] = ",BCe4\u00035TsC^\\u\u0017B<3\u0007+V\u0013\u0007g\u0019\"KB=/\u001f,\u001ds";
      e[10] = "ee1/BY|s\u0001<(\u0006<00vE]bqaM\u0011Ckl0wYEe:\u0001";
      e[11] = "\u001eBV\u000eF.UD\bO<\u000b%\u0004W\u0001W4XV\u000fH\rH";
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
         if (var8 != 216 && var8 != 241 && var8 != 235 && var8 != 194) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'G') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 209) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 216) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 241) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 235) {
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

   private static native void _44c0207ea22d413f5626ba8730567127();
}
