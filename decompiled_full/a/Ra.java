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
import lombok.Generated;

public class Ra implements CN7 {
   protected float u;
   protected float s;
   protected float X;
   protected float M;
   private static AY[] E;
   private static final long a = odd.Er(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[14];
   private static final String[] c = new String[14];

   public void w(float var1, float var2, float var3, float var4) {
      long var5 = a ^ 103628818353343L;
      this.u = var1;
      this.s = var2;
      this.X = var3;
      a<"l">(-4859437502513910030L, var5);
      this.M = var4;

      try {
         if (a<"l">(-4859902143210837100L, var5)) {
            a<"l">(new AY[1], -4859870565997671173L, var5);
         }
      } catch (Pl var8) {
         throw a<"l">(var8, -4859514120140400488L, var5);
      }
   }

   public void A(Ra param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Ra.a J
      // 03: ldc2_w 8238909823006
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: aload 1
      // 0a: getfield a/Ra.u F
      // 0d: putfield a/Ra.u F
      // 10: ldc2_w -6327955397427496365
      // 13: lload 2
      // 14: invokedynamic l (JJ)[La/AY; bsm=a/Ra.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: aload 0
      // 1a: aload 1
      // 1b: getfield a/Ra.s F
      // 1e: putfield a/Ra.s F
      // 21: astore 4
      // 23: aload 0
      // 24: aload 1
      // 25: getfield a/Ra.X F
      // 28: putfield a/Ra.X F
      // 2b: aload 0
      // 2c: aload 1
      // 2d: getfield a/Ra.M F
      // 30: putfield a/Ra.M F
      // 33: aload 4
      // 35: ifnonnull 69
      // 38: ldc2_w -6328083641447697580
      // 3b: lload 2
      // 3c: invokedynamic l (JJ)Z bsm=a/Ra.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: ifeq 5f
      // 44: goto 51
      // 47: ldc2_w -6327890739549549511
      // 4a: lload 2
      // 4b: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ra.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: bipush 0
      // 52: goto 60
      // 55: ldc2_w -6327890739549549511
      // 58: lload 2
      // 59: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ra.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: bipush 1
      // 60: ldc2_w -6327985081492141310
      // 63: lload 2
      // 64: invokedynamic l (ZJJ)V bsm=a/Ra.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: return
      // try (16 -> 30): 31 a/Pl
      // try (26 -> 37): 37 a/Pl
   }

   public void G(float var1, float var2) {
      this.u = var1;
      this.s = var2;
   }

   public void F(float var1, float var2) {
      this.X = var1;
      this.M = var2;
   }

   public Ra p(float var1) {
      return new Ra(var1, this.s, this.X, this.M);
   }

   public Ra U(float var1) {
      return new Ra(this.u, var1, this.X, this.M);
   }

   public Ra c(float var1) {
      return new Ra(this.u, this.s, var1, this.M);
   }

   public Ra x(float var1) {
      return new Ra(this.u, this.s, this.X, var1);
   }

   public float x() {
      return this.u + this.X;
   }

   public float t() {
      return this.s + this.M;
   }

   public boolean b(double var1, double var3) {
      return v_.X(var1, var3, this.u, this.s, this.X, this.M);
   }

   public boolean f(_F var1) {
      return v_.F(var1, this.u, this.s, this.X, this.M);
   }

   @Generated
   @Override
   public float v() {
      return this.u;
   }

   @Generated
   @Override
   public float l() {
      return this.s;
   }

   @Generated
   @Override
   public float c() {
      return this.X;
   }

   @Generated
   @Override
   public float n() {
      return this.M;
   }

   @Generated
   public Ra(float var1, float var2, float var3, float var4) {
      this.u = var1;
      this.s = var2;
      this.X = var3;
      this.M = var4;
   }

   public static void u(AY[] var0) {
      E = var0;
   }

   public static AY[] B() {
      return E;
   }

   static {
      long var0 = a ^ 135517464002780L;
      a();
      if (a<"l">(3525450070522061457L, var0) == null) {
         a<"l">(new AY[3], 3525579668158709912L, var0);
      }
   }

   private static Pl a(Pl var0) {
      return var0;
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
         case 0 -> 27;
         case 1 -> 23;
         case 2 -> 33;
         case 3 -> 9;
         case 4 -> 47;
         case 5 -> 11;
         case 6 -> 37;
         case 7 -> 45;
         case 8 -> 46;
         case 9 -> 51;
         case 10 -> 15;
         case 11 -> 19;
         case 12 -> 55;
         case 13 -> 29;
         case 14 -> 38;
         case 15 -> 13;
         case 16 -> 50;
         case 17 -> 36;
         case 18 -> 62;
         case 19 -> 26;
         case 20 -> 41;
         case 21 -> 34;
         case 22 -> 39;
         case 23 -> 25;
         case 24 -> 14;
         case 25 -> 12;
         case 26 -> 3;
         case 27 -> 61;
         case 28 -> 42;
         case 29 -> 7;
         case 30 -> 53;
         case 31 -> 40;
         case 32 -> 56;
         case 33 -> 20;
         case 34 -> 59;
         case 35 -> 44;
         case 36 -> 1;
         case 37 -> 52;
         case 38 -> 8;
         case 39 -> 54;
         case 40 -> 5;
         case 41 -> 10;
         case 42 -> 21;
         case 43 -> 4;
         case 44 -> 32;
         case 45 -> 63;
         case 46 -> 28;
         case 47 -> 49;
         case 48 -> 35;
         case 49 -> 2;
         case 50 -> 43;
         case 51 -> 31;
         case 52 -> 58;
         case 53 -> 30;
         case 54 -> 22;
         case 55 -> 18;
         case 56 -> 17;
         case 57 -> 48;
         case 58 -> 0;
         case 59 -> 6;
         case 60 -> 24;
         case 61 -> 16;
         case 62 -> 57;
         default -> 60;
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
      b[0] = "OKV\u0010";
      b[1] = boolean.class;
      c[1] = "java/lang/Boolean";
      b[2] = void.class;
      c[2] = "java/lang/Void";
      b[3] = "\u0016(vR";
      b[4] = "\rU\u007f\t\n\u0006m";
      b[5] = "\u0005\u0014\t\\";
      b[6] = "&\u000fR\u0019[0F";
      b[7] = "0TILG`;[X\u0003&n0P\\Y";
      b[8] = "lke/]\u001c<:mMje:;x/J\u000f=<8}#";
      b[9] = "&'_lZevvW\u000e\\\u001cpwBlMvwp\u0002>$%,tV1\u0014|7t\\\u000e";
      b[10] = "GDDQe\u0018\u001c\u0014_K\u00178}\u0014CQjBE\u0012]Vgr";
      b[11] = "Fo`hb\u0007\u001d?{r\u0010\u0004|8d,i\u001f@ow.ymGz\"jbQ\u0010i z\u0010";
      b[12] = "\u0002WeX+\u0005Y\u0007~BY\u00128\u0007bX$_\u0000\u0001|_)o\u0001^ Ff_XE LY";
      b[13] = "\u0004{+(|\u0004T*#Jb}R+6(k\u0017U,vz\u0002";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, Ra.class.getClassLoader());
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
            var12 = b(553416634891420L, 0L);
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
            var23 = b(553416634891420L, 0L);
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
            var23 = b(553416634891420L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 245 && var8 != 'g' && var8 != 'o' && var8 != 227) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 201) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'l') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 245) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'g') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'o') {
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
         throw new RuntimeException("a/Ra" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
