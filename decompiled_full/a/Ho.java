package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class Ho implements F5 {
   private final gF v;
   private final IF R;
   private @Nullable Pe x;
   private @Nullable BV E;
   private static final long a = odd.NM(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final Object[] c = new Object[7];
   private static final String[] d = new String[7];

   public Ho(gF var1) {
      long var2 = a ^ 61577973593144L;
      super();
      this.R = new IF();
      this.v = Objects.requireNonNull(var1, null);
      this.R.V(i2.U(b));
   }

   public IF x() {
      return this.R;
   }

   public Pe g() {
      long var1 = a ^ 1431897055471L;
      String[] var10000 = a<"ê">(-7725742056949853184L, var1);
      Pe var4 = this.x;
      String[] var3 = var10000;

      try {
         if (var3 == null) {
            return var4;
         }

         if (var4 != null) {
            return var4;
         }
      } catch (Pl var6) {
         throw a<"ê">(var6, -7725844953201700725L, var1);
      }

      var4 = this.v.h().e(ka.k);
      BV var5 = new BV(this.v.a(), var4);
      var5.o(Q.v, new cJ(this.R));
      this.x = var4;
      this.E = var5;
      return var4;
   }

   @Override
   public @Nullable oD f(cC param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Ho.a J
      // 03: ldc2_w 36388671702938
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 8339970369433351029
      // 0b: lload 2
      // 0c: invokedynamic ê (JJ)[Ljava/lang/String; bsm=a/Ho.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 1
      // 14: getstatic a/cC.W La/cC;
      // 17: if_acmpne 67
      // 1a: aload 0
      // 1b: aload 4
      // 1d: ifnull 4e
      // 20: goto 2d
      // 23: ldc2_w 8339937154663053310
      // 26: lload 2
      // 27: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ho.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: athrow
      // 2d: getfield a/Ho.E La/BV;
      // 30: ifnull 67
      // 33: goto 40
      // 36: ldc2_w 8339937154663053310
      // 39: lload 2
      // 3a: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ho.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: aload 0
      // 41: goto 4e
      // 44: ldc2_w 8339937154663053310
      // 47: lload 2
      // 48: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ho.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: getfield a/Ho.R La/IF;
      // 51: invokevirtual a/IF.x ()I
      // 54: ifle 67
      // 57: getstatic a/oD.H La/oD;
      // 5a: goto 68
      // 5d: ldc2_w 8339937154663053310
      // 60: lload 2
      // 61: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ho.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: aconst_null
      // 68: areturn
      // try (8 -> 14): 15 a/Pl
      // try (11 -> 21): 22 a/Pl
      // try (19 -> 27): 28 a/Pl
      // try (32 -> 37): 37 a/Pl
   }

   @Override
   public void x(cC var1, J var2, Dw var3) {
      long var4 = a ^ 17755321273794L;
      long var6 = var4 ^ 125158061478939L;
      BV var8 = this.E;

      try {
         if (var8 == null) {
            return;
         }
      } catch (Pl var17) {
         throw a<"ê">(var17, -5051532887480713818L, var4);
      }

      nQ var9 = ia.N().J();
      float var10 = b(new Object[]{var6});
      var8.J(var9.s() / var10, var9.T() / var10);
      _F var11 = var3.k();
      lf var12 = var11.S();
      var12.T();

      try {
         var12.p(var10, var10);
         this.v.S().T(var11, var8, LB.g);
      } finally {
         var12.e();
      }
   }

   private static float b(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;

      try {
         if (_P.L() == null) {
            return 1.0F;
         }
      } catch (Pl var3) {
         throw a<"ê">(var3, -7361107748716143205L, var1);
      }

      return Math.max(0.25F, _P.L().J() / 100.0F);
   }

   static {
      a();
      long var0 = a ^ 119891475598760L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("¾¦6S\u0086E,¯\u0090\u009bî×\u0000Ðëó\u0018äÅæ\u0007Z\u0006\u009f".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      b = var5;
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

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 50;
         case 1 -> 11;
         case 2 -> 12;
         case 3 -> 23;
         case 4 -> 16;
         case 5 -> 31;
         case 6 -> 62;
         case 7 -> 2;
         case 8 -> 19;
         case 9 -> 43;
         case 10 -> 33;
         case 11 -> 22;
         case 12 -> 25;
         case 13 -> 57;
         case 14 -> 46;
         case 15 -> 53;
         case 16 -> 21;
         case 17 -> 17;
         case 18 -> 1;
         case 19 -> 48;
         case 20 -> 38;
         case 21 -> 42;
         case 22 -> 5;
         case 23 -> 0;
         case 24 -> 59;
         case 25 -> 8;
         case 26 -> 3;
         case 27 -> 28;
         case 28 -> 26;
         case 29 -> 35;
         case 30 -> 36;
         case 31 -> 18;
         case 32 -> 10;
         case 33 -> 29;
         case 34 -> 47;
         case 35 -> 39;
         case 36 -> 60;
         case 37 -> 63;
         case 38 -> 9;
         case 39 -> 27;
         case 40 -> 15;
         case 41 -> 51;
         case 42 -> 56;
         case 43 -> 55;
         case 44 -> 61;
         case 45 -> 4;
         case 46 -> 34;
         case 47 -> 41;
         case 48 -> 37;
         case 49 -> 30;
         case 50 -> 6;
         case 51 -> 20;
         case 52 -> 49;
         case 53 -> 44;
         case 54 -> 58;
         case 55 -> 54;
         case 56 -> 13;
         case 57 -> 52;
         case 58 -> 32;
         case 59 -> 45;
         case 60 -> 7;
         case 61 -> 14;
         case 62 -> 40;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      c[0] = "\n\u000eA-";
      c[1] = ",7(G";
      c[2] = "daa\u001f";
      c[3] = "!%FJgfT\u0005MEv))\u001d^B\u007f`A";
      c[4] = "h\u0015fs%\u000fc\u001aw<D\u0001h\u0011sf";
      c[5] = "\u001c\r9_\u0011'\u0012\u0001g#\u0004\u0017\u001a@gO\u000b(]@k\u0012m.\u001e\u001cjERi\u001e\u00107#";
      c[6] = "IU\u0001K\u0011sJB\\Xp\rp\u001f\n\u0019\u001e)\rN\u001dF\u0010H";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, Ho.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(349346611716120L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(349346611716120L, 0L);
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
                  c[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(349346611716120L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 238 && var8 != 'k' && var8 != 'A' && var8 != 197) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 228) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 234) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 238) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'k') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'A') {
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
         throw new RuntimeException("a/Ho" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
