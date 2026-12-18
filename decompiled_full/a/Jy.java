package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class Jy {
   private @Nullable OB g;
   private fS q;
   private int u;
   private long Q;
   private static final long a = odd.zW(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final long c;
   private static final Object[] d = new Object[14];
   private static final String[] e = new String[14];

   public Jy() {
      long var1 = a ^ 49543801493297L;
      super();
      this.q = a<"ï">(6904100976285499157L, var1);
      this.u = (int)b;
      this.Q = c;
   }

   @Nullable OB P(Object[] var1) {
      return this.g;
   }

   fS s(Object[] var1) {
      return this.q;
   }

   void i(Object[] var1) {
      long var3 = (Long)var1[1];
      var3 = a ^ var3;
      this.g = (OB)var1[0];
      this.q = (fS)var1[2];
      this.Q = c;
   }

   int O(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast a/tO
      // 07: astore 2
      // 08: dup
      // 09: bipush 1
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 3
      // 12: pop
      // 13: getstatic a/Jy.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: ldc2_w -2312866168611983112
      // 1c: lload 3
      // 1d: invokedynamic p (JJ)I bsm=a/Jy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: istore 5
      // 24: aload 0
      // 25: iload 5
      // 27: ifeq 7c
      // 2a: getfield a/Jy.Q J
      // 2d: aload 2
      // 2e: ldc2_w -2312782433087177782
      // 31: lload 3
      // 32: invokedynamic À (Ljava/lang/Object;JJ)J bsm=a/Jy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: lcmp
      // 38: ifeq 7b
      // 3b: goto 48
      // 3e: ldc2_w -2312994916802684121
      // 41: lload 3
      // 42: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: aload 0
      // 49: aload 2
      // 4a: ldc2_w -2312782433087177782
      // 4d: lload 3
      // 4e: invokedynamic À (Ljava/lang/Object;JJ)J bsm=a/Jy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: putfield a/Jy.Q J
      // 56: aload 0
      // 57: aload 2
      // 58: aload 0
      // 59: getfield a/Jy.g La/OB;
      // 5c: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 5f: checkcast a/OB
      // 62: ldc2_w -2312883642472631816
      // 65: lload 3
      // 66: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/Jy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: putfield a/Jy.u I
      // 6e: goto 7b
      // 71: ldc2_w -2312994916802684121
      // 74: lload 3
      // 75: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: aload 0
      // 7c: getfield a/Jy.u I
      // 7f: ireturn
      // try (21 -> 31): 32 a/Pl
      // try (24 -> 52): 53 a/Pl
   }

   void R(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      this.g = null;
      this.q = a<"ï">(3152855118035602180L, var2);
      this.u = (int)b;
      this.Q = c;
   }

   static {
      a();
      long var5 = a ^ 86711912336177L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var9 = -3185846868147065389L;
      byte[] var11 = var7.doFinal(
         new byte[]{
            (byte)(var9 >>> 56),
            (byte)(var9 >>> 48),
            (byte)(var9 >>> 40),
            (byte)(var9 >>> 32),
            (byte)(var9 >>> 24),
            (byte)(var9 >>> 16),
            (byte)(var9 >>> 8),
            (byte)var9
         }
      );
      long var14 = (var11[0] & 255L) << 56
         | (var11[1] & 255L) << 48
         | (var11[2] & 255L) << 40
         | (var11[3] & 255L) << 32
         | (var11[4] & 255L) << 24
         | (var11[5] & 255L) << 16
         | (var11[6] & 255L) << 8
         | var11[7] & 255L;
      byte var10001 = -1;
      b = var14;
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 966392792864347061L;
      byte[] var4 = var0.doFinal(
         new byte[]{
            (byte)(var2 >>> 56),
            (byte)(var2 >>> 48),
            (byte)(var2 >>> 40),
            (byte)(var2 >>> 32),
            (byte)(var2 >>> 24),
            (byte)(var2 >>> 16),
            (byte)(var2 >>> 8),
            (byte)var2
         }
      );
      long var16 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      var10001 = -1;
      c = var16;
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (e[var4] != null) {
         return var4;
      }

      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 6;
         case 1 -> 57;
         case 2 -> 7;
         case 3 -> 17;
         case 4 -> 53;
         case 5 -> 56;
         case 6 -> 34;
         case 7 -> 9;
         case 8 -> 61;
         case 9 -> 5;
         case 10 -> 62;
         case 11 -> 23;
         case 12 -> 29;
         case 13 -> 52;
         case 14 -> 60;
         case 15 -> 59;
         case 16 -> 32;
         case 17 -> 24;
         case 18 -> 40;
         case 19 -> 47;
         case 20 -> 49;
         case 21 -> 18;
         case 22 -> 39;
         case 23 -> 51;
         case 24 -> 50;
         case 25 -> 41;
         case 26 -> 38;
         case 27 -> 30;
         case 28 -> 25;
         case 29 -> 16;
         case 30 -> 46;
         case 31 -> 20;
         case 32 -> 0;
         case 33 -> 43;
         case 34 -> 13;
         case 35 -> 1;
         case 36 -> 4;
         case 37 -> 26;
         case 38 -> 33;
         case 39 -> 8;
         case 40 -> 48;
         case 41 -> 28;
         case 42 -> 35;
         case 43 -> 15;
         case 44 -> 63;
         case 45 -> 44;
         case 46 -> 14;
         case 47 -> 12;
         case 48 -> 55;
         case 49 -> 22;
         case 50 -> 3;
         case 51 -> 19;
         case 52 -> 10;
         case 53 -> 58;
         case 54 -> 2;
         case 55 -> 37;
         case 56 -> 42;
         case 57 -> 36;
         case 58 -> 11;
         case 59 -> 45;
         case 60 -> 31;
         case 61 -> 54;
         case 62 -> 27;
         default -> 21;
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

      e[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      d[0] = "Zk5$";
      d[1] = "-\u001b{k";
      d[2] = "\u001eA,\u0015";
      d[3] = "teU\u0004";
      d[4] = "\ny_\"";
      d[5] = int.class;
      e[5] = "java/lang/Integer";
      d[6] = long.class;
      e[6] = "java/lang/Long";
      d[7] = "\u00123lb\u0017";
      d[8] = "<T=\u0006\u0012\u00137[,Is\u001d<P(\u0013";
      d[9] = "=LcuULfBo\tazJ>\f8\u0018Rp\u0001}c\u0016^";
      d[10] = "\u0006=!v\u0019\u0003E;82uV?m3;\u0013\u0003G2rs\u0019?\u0006-:-IGYlr'u";
      d[11] = "1\u0000-II\bl\u001b{_*\u0001\u000b\\)\u001fZ\u0013p\u0007{V\u0012j0\u0018nI\u0012\u00140XhY*";
      d[12] = ".\bM\u001c*shYLMQ}\u0013X\u000f\t<'mXO\u000f,\u001f";
      d[13] = "\u00105ZKD\u007fM.\f]'B*n\b]\u0019\"X5\tC\u0019\u001d";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4], false, Jy.class.getClassLoader());
            d[var4] = var5;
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = e[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            d[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  d[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(620496607967283L, 0L);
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = e[var4];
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
            d[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(620496607967283L, 0L);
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
                  d[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(620496607967283L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 210 && var8 != 250 && var8 != 239 && var8 != 204) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 192) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'p') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 210) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 250) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 239) {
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
         throw new RuntimeException("a/Jy" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
