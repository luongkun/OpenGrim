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

public class eX {
   public static final eX a = new eX(0.0F, 0.0F);
   public static final eX H = new eX(1.0F, 1.0F);
   public static final eX i = new eX(1.0F, 0.0F);
   public static final eX P = new eX(-1.0F, 0.0F);
   public static final eX U = new eX(0.0F, 1.0F);
   public static final eX X = new eX(0.0F, -1.0F);
   public static final eX J = new eX(Float.MAX_VALUE, Float.MAX_VALUE);
   public static final eX j = new eX(Float.MIN_VALUE, Float.MIN_VALUE);
   public final float R;
   public final float b;
   private static final long c = odd.Db(MethodHandles.lookup().lookupClass());
   private static final Object[] d = new Object[7];
   private static final String[] e = new String[7];

   public eX(float var1, float var2) {
      this.R = var1;
      this.b = var2;
   }

   public eX j(float var1) {
      return new eX(this.R * var1, this.b * var1);
   }

   public float M(eX var1) {
      return this.R * var1.R + this.b * var1.b;
   }

   public eX z(eX var1) {
      return new eX(this.R + var1.R, this.b + var1.b);
   }

   public eX B(float var1) {
      return new eX(this.R + var1, this.b + var1);
   }

   public eX u() {
      float var1 = (float)Math.sqrt(this.R * this.R + this.b * this.b);

      try {
         if (var1 < 1.0E-4F) {
            return a;
         }
      } catch (Pl var2) {
         throw a(var2);
      }

      return new eX(this.R / var1, this.b / var1);
   }

   public float l() {
      return (float)Math.sqrt(this.R * this.R + this.b * this.b);
   }

   public float t() {
      return this.R * this.R + this.b * this.b;
   }

   public float C(eX var1) {
      float var2 = var1.R - this.R;
      float var3 = var1.b - this.b;
      return var2 * var2 + var3 * var3;
   }

   public eX E() {
      return new eX(-this.R, -this.b);
   }

   public eX P(double var1) {
      float var3 = wK.m(var1);
      float var4 = wK.s(var1);
      return new eX(this.R * var3 - this.b * var4, this.b * var3 + this.R * var4);
   }

   @Override
   public boolean equals(Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/eX.c J
      // 03: ldc2_w 86142107075411
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -2136598911374988352
      // 0b: lload 2
      // 0c: invokedynamic W (JJ)[La/AY; bsm=a/eX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 4
      // 16: ifnonnull 37
      // 19: aload 1
      // 1a: if_acmpne 36
      // 1d: goto 2a
      // 20: ldc2_w -2136505586450499163
      // 23: lload 2
      // 24: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/eX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: bipush 1
      // 2b: ireturn
      // 2c: ldc2_w -2136505586450499163
      // 2f: lload 2
      // 30: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/eX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: aload 4
      // 39: ifnonnull 5d
      // 3c: instanceof a/eX
      // 3f: ifeq b1
      // 42: goto 4f
      // 45: ldc2_w -2136505586450499163
      // 48: lload 2
      // 49: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/eX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: aload 1
      // 50: goto 5d
      // 53: ldc2_w -2136505586450499163
      // 56: lload 2
      // 57: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/eX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: checkcast a/eX
      // 60: astore 5
      // 62: aload 0
      // 63: getfield a/eX.R F
      // 66: aload 5
      // 68: getfield a/eX.R F
      // 6b: aload 4
      // 6d: ifnonnull 97
      // 70: fcmpl
      // 71: ifne b1
      // 74: goto 81
      // 77: ldc2_w -2136505586450499163
      // 7a: lload 2
      // 7b: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/eX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: athrow
      // 81: aload 0
      // 82: getfield a/eX.b F
      // 85: aload 5
      // 87: getfield a/eX.b F
      // 8a: goto 97
      // 8d: ldc2_w -2136505586450499163
      // 90: lload 2
      // 91: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/eX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: athrow
      // 97: fcmpl
      // 98: aload 4
      // 9a: ifnonnull ae
      // 9d: ifne b1
      // a0: goto ad
      // a3: ldc2_w -2136505586450499163
      // a6: lload 2
      // a7: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/eX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac: athrow
      // ad: bipush 1
      // ae: goto b2
      // b1: bipush 0
      // b2: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 20): 20 a/Pl
      // try (25 -> 29): 30 a/Pl
      // try (27 -> 35): 36 a/Pl
      // try (42 -> 50): 51 a/Pl
      // try (48 -> 59): 60 a/Pl
      // try (64 -> 68): 69 a/Pl
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.R, this.b);
   }

   static {
      a();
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
         case 0 -> 36;
         case 1 -> 11;
         case 2 -> 14;
         case 3 -> 42;
         case 4 -> 58;
         case 5 -> 27;
         case 6 -> 16;
         case 7 -> 22;
         case 8 -> 52;
         case 9 -> 47;
         case 10 -> 49;
         case 11 -> 56;
         case 12 -> 60;
         case 13 -> 3;
         case 14 -> 51;
         case 15 -> 30;
         case 16 -> 50;
         case 17 -> 43;
         case 18 -> 53;
         case 19 -> 63;
         case 20 -> 17;
         case 21 -> 12;
         case 22 -> 13;
         case 23 -> 45;
         case 24 -> 23;
         case 25 -> 61;
         case 26 -> 29;
         case 27 -> 34;
         case 28 -> 48;
         case 29 -> 44;
         case 30 -> 35;
         case 31 -> 28;
         case 32 -> 9;
         case 33 -> 32;
         case 34 -> 1;
         case 35 -> 10;
         case 36 -> 40;
         case 37 -> 26;
         case 38 -> 15;
         case 39 -> 2;
         case 40 -> 25;
         case 41 -> 37;
         case 42 -> 6;
         case 43 -> 41;
         case 44 -> 5;
         case 45 -> 19;
         case 46 -> 38;
         case 47 -> 33;
         case 48 -> 8;
         case 49 -> 18;
         case 50 -> 46;
         case 51 -> 31;
         case 52 -> 21;
         case 53 -> 39;
         case 54 -> 62;
         case 55 -> 20;
         case 56 -> 55;
         case 57 -> 59;
         case 58 -> 54;
         case 59 -> 7;
         case 60 -> 4;
         case 61 -> 57;
         case 62 -> 24;
         default -> 0;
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
      d[0] = "\r\u001d>*";
      d[1] = "PnH\u001a";
      d[2] = ":\f>]";
      d[3] = "G\u0005&D4('";
      d[4] = "ywk-,\brxzbM\u0006ys~8";
      d[5] = "\u0005?f$78Rh,d\u000fz<j,%}:P,hvc\u0004";
      d[6] = "\u001a\f!2\u0007JM\u0019<KWtJCoq\u0006O\f\u001f< >ML@is\u0005\u000b\u0010\u00138K";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4], false, eX.class.getClassLoader());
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
            var12 = b(323343821494419L, 0L);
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
            var23 = b(323343821494419L, 0L);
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
            var23 = b(323343821494419L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'T' && var8 != 198 && var8 != 248 && var8 != 'H') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'g') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'W') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'T') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 198) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 248) {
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
         throw new RuntimeException("a/eX" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
