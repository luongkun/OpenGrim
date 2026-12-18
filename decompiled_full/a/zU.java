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

public class zU implements CP7, Rn {
   private final ls g;
   private final TD H;
   private final iC Z;
   private final Kl k;
   private final tQ C;
   private final boolean X;
   private final long o;
   private final CJy Y;
   private static int p;
   private static final long a = odd.Tp(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[13];
   private static final String[] d = new String[13];

   public zU(ls param1, TD param2, iC param3, Kl param4, tQ param5, boolean param6, long param7, CJy param9) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/zU.a J
      // 03: ldc2_w 50310036005281
      // 06: lxor
      // 07: lstore 10
      // 09: aload 0
      // 0a: invokespecial java/lang/Object.<init> ()V
      // 0d: ldc2_w 5491222393125077698
      // 10: lload 10
      // 12: invokedynamic L (JJ)I bsm=a/zU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17: aload 0
      // 18: aload 1
      // 19: aconst_null
      // 1a: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 1d: checkcast a/ls
      // 20: putfield a/zU.g La/ls;
      // 23: istore 12
      // 25: aload 0
      // 26: aload 2
      // 27: aconst_null
      // 28: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 2b: checkcast a/TD
      // 2e: putfield a/zU.H La/TD;
      // 31: aload 0
      // 32: new a/iC
      // 35: dup
      // 36: aload 3
      // 37: aconst_null
      // 38: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 3b: checkcast a/iC
      // 3e: invokespecial a/iC.<init> (La/iC;)V
      // 41: putfield a/zU.Z La/iC;
      // 44: aload 0
      // 45: aload 4
      // 47: aconst_null
      // 48: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 4b: checkcast a/Kl
      // 4e: putfield a/zU.k La/Kl;
      // 51: aload 0
      // 52: aload 5
      // 54: aconst_null
      // 55: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 58: checkcast a/tQ
      // 5b: putfield a/zU.C La/tQ;
      // 5e: aload 0
      // 5f: iload 6
      // 61: putfield a/zU.X Z
      // 64: aload 0
      // 65: lload 7
      // 67: putfield a/zU.o J
      // 6a: aload 0
      // 6b: aload 9
      // 6d: aconst_null
      // 6e: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 71: checkcast a/CJy
      // 74: putfield a/zU.Y La/CJy;
      // 77: iload 12
      // 79: ifeq b1
      // 7c: ldc2_w 5492013410065673151
      // 7f: lload 10
      // 81: invokedynamic L (JJ)Z bsm=a/zU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: ifeq a6
      // 89: goto 97
      // 8c: ldc2_w 5492127831682082094
      // 8f: lload 10
      // 91: invokedynamic L (Ljava/lang/Object;JJ)La/Pl; bsm=a/zU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: athrow
      // 97: bipush 0
      // 98: goto a7
      // 9b: ldc2_w 5492127831682082094
      // 9e: lload 10
      // a0: invokedynamic L (Ljava/lang/Object;JJ)La/Pl; bsm=a/zU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: athrow
      // a6: bipush 1
      // a7: ldc2_w 5491965835295306836
      // aa: lload 10
      // ac: invokedynamic L (ZJJ)V bsm=a/zU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1: return
      // try (16 -> 61): 62 a/Pl
      // try (57 -> 68): 68 a/Pl
   }

   ls I(Object[] var1) {
      return this.g;
   }

   public TD A() {
      return this.H;
   }

   public iC K() {
      return this.Z;
   }

   public tQ c() {
      return this.C;
   }

   public long R() {
      return this.o;
   }

   public CJy J() {
      return this.Y;
   }

   @Override
   public CEE C() {
      long var1 = a ^ 69611132467301L;
      long var3 = var1 ^ 107251365992849L;
      return new EA(var3, this.g, this.k, this.X);
   }

   @Override
   public boolean y() {
      return this.X;
   }

   @Override
   public boolean T() {
      return this.X;
   }

   public static void S(int var0) {
      p = var0;
   }

   public static int U() {
      return p;
   }

   public static int l() {
      int var0 = U();
      return var0 == 0 ? 5 : 0;
   }

   static {
      long var0 = a ^ 58598346615381L;
      d();
      if (b<"L">(559330974335136685L, var0) == 0) {
         b<"L">(56, 559100620289909287L, var0);
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 5;
         case 1 -> 8;
         case 2 -> 43;
         case 3 -> 60;
         case 4 -> 16;
         case 5 -> 12;
         case 6 -> 32;
         case 7 -> 14;
         case 8 -> 13;
         case 9 -> 25;
         case 10 -> 48;
         case 11 -> 63;
         case 12 -> 37;
         case 13 -> 58;
         case 14 -> 33;
         case 15 -> 39;
         case 16 -> 42;
         case 17 -> 11;
         case 18 -> 1;
         case 19 -> 28;
         case 20 -> 6;
         case 21 -> 19;
         case 22 -> 45;
         case 23 -> 26;
         case 24 -> 41;
         case 25 -> 49;
         case 26 -> 17;
         case 27 -> 31;
         case 28 -> 24;
         case 29 -> 44;
         case 30 -> 2;
         case 31 -> 53;
         case 32 -> 21;
         case 33 -> 7;
         case 34 -> 20;
         case 35 -> 29;
         case 36 -> 15;
         case 37 -> 30;
         case 38 -> 34;
         case 39 -> 3;
         case 40 -> 59;
         case 41 -> 56;
         case 42 -> 57;
         case 43 -> 47;
         case 44 -> 22;
         case 45 -> 36;
         case 46 -> 23;
         case 47 -> 61;
         case 48 -> 0;
         case 49 -> 18;
         case 50 -> 10;
         case 51 -> 52;
         case 52 -> 4;
         case 53 -> 55;
         case 54 -> 46;
         case 55 -> 38;
         case 56 -> 27;
         case 57 -> 35;
         case 58 -> 62;
         case 59 -> 51;
         case 60 -> 9;
         case 61 -> 54;
         case 62 -> 40;
         default -> 50;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void d() {
      b[0] = "\rv-p";
      b[1] = boolean.class;
      d[1] = "java/lang/Boolean";
      b[2] = void.class;
      d[2] = "java/lang/Void";
      b[3] = "6o)\u001e";
      b[4] = int.class;
      d[4] = "java/lang/Integer";
      b[5] = "n>?\u0001";
      b[6] = "\u0019'<\f*g\u0012(-CKi\u0019#)\u0019";
      b[7] = "&1zZ])e\u007f4Uc)\u001c5~E\u0004+z`~B\u000eM";
      b[8] = "\u000bC\u0007dZ$Y\u0006U\u0016\u0013\\H\bDkZ;KH\\\u0016R:YHIn\u0001 \nE8";
      b[9] = "\f1S=\u0005[O\u007f\u001d2;b65W\"\\YP`W%V?";
      b[10] = "\u0000\u0001\u0014\u0011\u0018\u001bCOZ\u001e&\u0016:\u0005V\u0002\u0016\u000e\u0005TN\u0000^\u007f\u0001@JPW@PXH\u0018&";
      b[11] = "+FYf\"&y\u0003\u000b\u0014s^h\r\u001ai\"9kM\u0002\u0014";
      b[12] = "jo\r^\u0016W)!CQ(hPk\tAOU6>\tFE3i6\\^YK:,\u000fS(";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, zU.class.getClassLoader());
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            b[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(457072998876046L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            b[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(457072998876046L, 0L);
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
            var23 = f(457072998876046L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 243 && var8 != 'R' && var8 != 211 && var8 != 'f') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 229) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'L') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 243) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'R') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 211) {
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
         throw new RuntimeException("a/zU" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
