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
import org.jspecify.annotations.Nullable;

public non-sealed class CFe extends CFw {
   private final oB P;
   private CEa T;
   private fS n;
   private int B;
   private boolean o;
   private @Nullable CJ2 c;
   private static final long a = odd.vW(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[21];
   private static final String[] d = new String[21];

   CFe(oB var1, long var2) {
      var2 = a ^ var2;
      super();
      this.T = c<"Þ">(4427603689029405447L, var2);
      this.n = c<"Þ">(4428287924391713563L, var2);
      this.P = var1;
   }

   public CEa n() {
      return this.T;
   }

   public fS z() {
      return this.n;
   }

   public int A() {
      return this.B;
   }

   public boolean g(U param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CFe.a J
      // 03: ldc2_w 133219144914650
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 3914133810420122674
      // 0b: lload 2
      // 0c: invokedynamic T (JJ)I bsm=a/CFe.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 0
      // 14: getfield a/CFe.B I
      // 17: iload 4
      // 19: ifne 45
      // 1c: aload 1
      // 1d: ldc2_w 3915498654144502136
      // 20: lload 2
      // 21: invokedynamic Ù (Ljava/lang/Object;JJ)I bsm=a/CFe.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: iand
      // 27: ifeq 48
      // 2a: goto 37
      // 2d: ldc2_w 3914106658926834512
      // 30: lload 2
      // 31: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFe.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: bipush 1
      // 38: goto 45
      // 3b: ldc2_w 3914106658926834512
      // 3e: lload 2
      // 3f: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFe.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: goto 49
      // 48: bipush 0
      // 49: ireturn
      // try (8 -> 18): 19 a/Pl
      // try (12 -> 24): 25 a/Pl
   }

   public boolean f() {
      return this.o;
   }

   public CJ2 q() {
      long var1 = a ^ 134584055261435L;
      c<"Ù">(this, 610027316599658008L, var1);
      return Objects.requireNonNull(this.c);
   }

   public B9 f() {
      long var1 = a ^ 136332276302443L;
      c<"Ù">(this, -2096635608110859128L, var1);
      return c<"Ù">(this.P, -2096652818834320772L, var1);
   }

   void n(Object[] var1) {
      long var8 = (Long)var1[3];
      long var6 = (Long)var1[6];
      var8 = a ^ var8;
      this.T = (CEa)var1[0];
      this.n = (fS)var1[1];
      this.B = (Integer)var1[2];
      this.o = (Boolean)var1[4];
      this.c = (CJ2)var1[5];
      c<"Ù">(this, new Object[]{var6}, 893344602956708860L, var8);
   }

   static {
      b();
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
         case 0 -> 20;
         case 1 -> 13;
         case 2 -> 8;
         case 3 -> 39;
         case 4 -> 7;
         case 5 -> 29;
         case 6 -> 5;
         case 7 -> 21;
         case 8 -> 16;
         case 9 -> 12;
         case 10 -> 10;
         case 11 -> 41;
         case 12 -> 32;
         case 13 -> 62;
         case 14 -> 63;
         case 15 -> 19;
         case 16 -> 17;
         case 17 -> 53;
         case 18 -> 31;
         case 19 -> 49;
         case 20 -> 23;
         case 21 -> 50;
         case 22 -> 42;
         case 23 -> 58;
         case 24 -> 30;
         case 25 -> 26;
         case 26 -> 24;
         case 27 -> 0;
         case 28 -> 33;
         case 29 -> 54;
         case 30 -> 40;
         case 31 -> 28;
         case 32 -> 3;
         case 33 -> 37;
         case 34 -> 43;
         case 35 -> 2;
         case 36 -> 15;
         case 37 -> 25;
         case 38 -> 11;
         case 39 -> 52;
         case 40 -> 34;
         case 41 -> 18;
         case 42 -> 22;
         case 43 -> 9;
         case 44 -> 45;
         case 45 -> 60;
         case 46 -> 47;
         case 47 -> 36;
         case 48 -> 51;
         case 49 -> 44;
         case 50 -> 38;
         case 51 -> 27;
         case 52 -> 59;
         case 53 -> 6;
         case 54 -> 46;
         case 55 -> 48;
         case 56 -> 14;
         case 57 -> 35;
         case 58 -> 1;
         case 59 -> 56;
         case 60 -> 57;
         case 61 -> 4;
         case 62 -> 61;
         default -> 55;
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

   private static void b() {
      b[0] = "Xsy\u001d^";
      b[1] = "T\u000e2\"z:!.9-ku@ 2&o/4";
      b[2] = void.class;
      d[2] = "java/lang/Void";
      b[3] = "\u001bz\u001f\r";
      b[4] = "\u001b5\u000b}";
      b[5] = "QP*4";
      b[6] = "9w\u0002$";
      b[7] = "9P\u007f;n";
      b[8] = "_P\u0007#";
      b[9] = ")g_P}";
      b[10] = int.class;
      d[10] = "java/lang/Integer";
      b[11] = "E\th";
      b[12] = "PY\u001biN\u000f[V\n&/\u0001P]\u000e|";
      b[13] = "\u0006\u0011lHX=Y\u0019|Q=\u001b}0O)\u0001:T\u0017gI^2D\u000e";
      b[14] = "Q\u0014G\u0006(+\u0016\u0004[9:[RVW\u0007,$\t\u0014\u001c\tSeS\u0019\u0019F,>\u0011R\u00179";
      b[15] = "d\u007fV\tDA%2]T9CZ=\u0001H\u0001\u0019k?\f\n[%";
      b[16] = "x=\u0015\fE\r<v\u0019\u001c*.C7\u0000\u0016J\u0010&g\f\u000f\u0012h";
      b[17] = "W \u0006jn4\u00100\u001aUnDP$\u001a<*}\u0003%].\u0015";
      b[18] = "}i\u0002$/G=j\u0016b]wB*D`e\u0015s(I\"?)";
      b[19] = "Id\u0019\u001d\u0012w\u000et\u0005\"&\u0007\tt\u0002EQ\u007f\u0006&\u0006\"Pg\u001at\t\u0012\u0006g\r)y";
      b[20] = "B'\u0012u;\u0011Dg[vT5~f\u0016w/\u0007\u0007`V>,";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, CFe.class.getClassLoader());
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
            var12 = f(900317514956803L, 0L);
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
            var23 = f(900317514956803L, 0L);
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
            var23 = f(900317514956803L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 244 && var8 != 'u' && var8 != 222 && var8 != 'k') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 217) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'T') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 244) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'u') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 222) {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/CFe" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
