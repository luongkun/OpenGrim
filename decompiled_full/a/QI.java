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

public class QI {
   private float n;
   private float x;
   private float c;
   private float s;
   private int A;
   private static AY[] X;
   private static final long a = odd.ju(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] d = new Object[9];
   private static final String[] e = new String[9];

   public QI() {
      this.W();
   }

   public void W() {
      long var1 = a ^ 50553725904846L;
      this.n = Float.POSITIVE_INFINITY;
      this.x = Float.POSITIVE_INFINITY;
      this.c = Float.NEGATIVE_INFINITY;
      this.s = Float.NEGATIVE_INFINITY;
      this.A = (int)b;
   }

   public void Z(float var1, float var2) {
      this.A++;
      this.n = Math.min(this.n, var1);
      this.x = Math.min(this.x, var2);
      this.c = Math.max(this.c, var1);
      this.s = Math.max(this.s, var2);
   }

   public @Nullable Ra z() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/QI.a J
      // 03: ldc2_w 87164750541615
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 8408532957805230725
      // 0b: lload 1
      // 0c: invokedynamic ¢ (JJ)[La/AY; bsm=a/QI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnull 37
      // 17: getfield a/QI.A I
      // 1a: ifne 36
      // 1d: goto 2a
      // 20: ldc2_w 8408980792230602226
      // 23: lload 1
      // 24: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/QI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aconst_null
      // 2b: areturn
      // 2c: ldc2_w 8408980792230602226
      // 2f: lload 1
      // 30: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/QI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: getfield a/QI.c F
      // 3a: aload 0
      // 3b: getfield a/QI.n F
      // 3e: fsub
      // 3f: fstore 4
      // 41: aload 0
      // 42: getfield a/QI.s F
      // 45: aload 0
      // 46: getfield a/QI.x F
      // 49: fsub
      // 4a: fstore 5
      // 4c: fload 4
      // 4e: aload 3
      // 4f: ifnull 73
      // 52: fconst_2
      // 53: fcmpg
      // 54: ifle 78
      // 57: goto 64
      // 5a: ldc2_w 8408980792230602226
      // 5d: lload 1
      // 5e: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/QI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: fload 5
      // 66: goto 73
      // 69: ldc2_w 8408980792230602226
      // 6c: lload 1
      // 6d: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/QI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: athrow
      // 73: fconst_2
      // 74: fcmpg
      // 75: ifgt 84
      // 78: aconst_null
      // 79: areturn
      // 7a: ldc2_w 8408980792230602226
      // 7d: lload 1
      // 7e: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/QI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: athrow
      // 84: new a/Ra
      // 87: dup
      // 88: aload 0
      // 89: getfield a/QI.n F
      // 8c: aload 0
      // 8d: getfield a/QI.x F
      // 90: fload 4
      // 92: fload 5
      // 94: invokespecial a/Ra.<init> (FFFF)V
      // 97: areturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 20): 20 a/Pl
      // try (36 -> 42): 43 a/Pl
      // try (39 -> 48): 49 a/Pl
      // try (53 -> 58): 58 a/Pl
   }

   public static void p(AY[] var0) {
      X = var0;
   }

   public static AY[] o() {
      return X;
   }

   static {
      long var5 = a ^ 88720398571499L;
      a();
      if (a<"¢">(1185858314069368385L, var5) == null) {
         a<"¢">(new AY[1], 1186356325567649664L, var5);
      }

      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -5529822433881884696L;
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
      long var7 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      byte var10001 = -1;
      b = var7;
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
         case 0 -> 33;
         case 1 -> 5;
         case 2 -> 41;
         case 3 -> 63;
         case 4 -> 52;
         case 5 -> 10;
         case 6 -> 25;
         case 7 -> 8;
         case 8 -> 50;
         case 9 -> 57;
         case 10 -> 1;
         case 11 -> 39;
         case 12 -> 60;
         case 13 -> 42;
         case 14 -> 7;
         case 15 -> 17;
         case 16 -> 23;
         case 17 -> 3;
         case 18 -> 47;
         case 19 -> 37;
         case 20 -> 51;
         case 21 -> 32;
         case 22 -> 29;
         case 23 -> 54;
         case 24 -> 35;
         case 25 -> 38;
         case 26 -> 12;
         case 27 -> 56;
         case 28 -> 30;
         case 29 -> 13;
         case 30 -> 55;
         case 31 -> 18;
         case 32 -> 27;
         case 33 -> 20;
         case 34 -> 4;
         case 35 -> 19;
         case 36 -> 15;
         case 37 -> 22;
         case 38 -> 53;
         case 39 -> 26;
         case 40 -> 59;
         case 41 -> 40;
         case 42 -> 62;
         case 43 -> 44;
         case 44 -> 11;
         case 45 -> 58;
         case 46 -> 2;
         case 47 -> 43;
         case 48 -> 28;
         case 49 -> 14;
         case 50 -> 0;
         case 51 -> 16;
         case 52 -> 45;
         case 53 -> 31;
         case 54 -> 9;
         case 55 -> 21;
         case 56 -> 49;
         case 57 -> 48;
         case 58 -> 36;
         case 59 -> 34;
         case 60 -> 6;
         case 61 -> 46;
         case 62 -> 61;
         default -> 24;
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
      d[0] = "92E\u0017";
      d[1] = "_\u0001\u0003q";
      d[2] = "o\u0018`8'I\u000f";
      d[3] = "la\u0012\u000f\u0018P\f";
      d[4] = void.class;
      e[4] = "java/lang/Void";
      d[5] = "&:e\u0015w\u0000-5tZ\u0016\u000e&>p\u0000";
      d[6] = "|\u001a^\u0002\blk\u0006\u0001b\u001b\u0011f\u0000^\u000f\f`\u007f@\u0004b\u000fl\"\u0010\u0019\u0013\u0016,x}";
      d[7] = "x9ou\u0001.o%0\u0015\u0003S%?jt@2c5&q{ht.3o\u0007n'b*\u0015";
      d[8] = "G$Q$\u0001xP8\u000eD\u001c\u0005\u001a\"T%@d\\(\u0018 {";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4], false, QI.class.getClassLoader());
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
            var12 = b(377577930046604L, 0L);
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
            var23 = b(377577930046604L, 0L);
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
            var23 = b(377577930046604L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 164 && var8 != 209 && var8 != 212 && var8 != 'f') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 248) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 162) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 164) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 209) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 212) {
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
         throw new RuntimeException("a/QI" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
