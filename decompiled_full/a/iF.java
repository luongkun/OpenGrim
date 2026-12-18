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

public class iF {
   private @Nullable y3 M;
   private float t;
   private float R;
   private float K;
   private float Q;
   private float h;
   private float l;
   private float j;
   private float B;
   private long y;
   private static AY[] Y;
   private static final long a = odd.OV(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[18];
   private static final String[] c = new String[18];

   public y3 n() {
      return Objects.requireNonNull(this.M, null);
   }

   public <T> @Nullable T i(_E<T> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/iF.a J
      // 03: ldc2_w 97346933873353
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -3499091654130450543
      // 0b: lload 2
      // 0c: invokedynamic Ï (JJ)[La/AY; bsm=a/iF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: ldc2_w -3497197884515811471
      // 15: lload 2
      // 16: invokedynamic Y (Ljava/lang/Object;JJ)La/y3; bsm=a/iF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 5
      // 1d: astore 4
      // 1f: aload 5
      // 21: aload 4
      // 23: ifnonnull 6e
      // 26: ldc2_w -3499260110919467361
      // 29: lload 2
      // 2a: invokedynamic Y (Ljava/lang/Object;JJ)La/_E; bsm=a/iF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: aload 1
      // 30: ldc2_w -3498765491297045001
      // 33: lload 2
      // 34: invokedynamic Y (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/iF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: ifeq 71
      // 3c: goto 49
      // 3f: ldc2_w -3497298589212458145
      // 42: lload 2
      // 43: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/iF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: aload 1
      // 4a: ldc2_w -3499187800400749633
      // 4d: lload 2
      // 4e: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/Class; bsm=a/iF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: aload 5
      // 55: ldc2_w -3499073775857030114
      // 58: lload 2
      // 59: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/iF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: invokevirtual java/lang/Class.cast (Ljava/lang/Object;)Ljava/lang/Object;
      // 61: goto 6e
      // 64: ldc2_w -3497298589212458145
      // 67: lload 2
      // 68: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/iF.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: goto 72
      // 71: aconst_null
      // 72: areturn
      // try (13 -> 24): 25 a/Pl
      // try (16 -> 38): 39 a/Pl
   }

   public float U() {
      return this.t;
   }

   public float M() {
      return this.R;
   }

   public float w() {
      return this.K;
   }

   public float l() {
      return this.Q;
   }

   public float x() {
      return this.h;
   }

   public float H() {
      return this.l;
   }

   public float q() {
      return this.j;
   }

   public float I() {
      return this.B;
   }

   public long N() {
      return this.y;
   }

   void c(Object[] var1) {
      this.M = (y3)var1[0];
      this.t = (Float)var1[1];
      this.R = (Float)var1[2];
      this.K = (Float)var1[3];
      this.Q = (Float)var1[4];
      this.y = (Long)var1[5];
   }

   void v(Object[] var1) {
      float var4 = (Float)var1[0];
      float var5 = (Float)var1[1];
      this.h = this.K - var4;
      this.l = this.Q - var5;
      this.j = (Float)var1[2];
      this.B = (Float)var1[3];
   }

   public static void R(AY[] var0) {
      Y = var0;
   }

   public static AY[] T() {
      return Y;
   }

   static {
      long var0 = a ^ 81870378698556L;
      a();
      if (a<"Ï">(1334657931517092452L, var0) != null) {
         a<"Ï">(new AY[1], 1334395362849790590L, var0);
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
         case 0 -> 25;
         case 1 -> 6;
         case 2 -> 0;
         case 3 -> 29;
         case 4 -> 54;
         case 5 -> 13;
         case 6 -> 22;
         case 7 -> 16;
         case 8 -> 35;
         case 9 -> 21;
         case 10 -> 37;
         case 11 -> 45;
         case 12 -> 40;
         case 13 -> 48;
         case 14 -> 14;
         case 15 -> 27;
         case 16 -> 11;
         case 17 -> 15;
         case 18 -> 23;
         case 19 -> 8;
         case 20 -> 12;
         case 21 -> 3;
         case 22 -> 5;
         case 23 -> 41;
         case 24 -> 53;
         case 25 -> 36;
         case 26 -> 38;
         case 27 -> 31;
         case 28 -> 63;
         case 29 -> 34;
         case 30 -> 2;
         case 31 -> 19;
         case 32 -> 43;
         case 33 -> 32;
         case 34 -> 26;
         case 35 -> 20;
         case 36 -> 56;
         case 37 -> 24;
         case 38 -> 42;
         case 39 -> 1;
         case 40 -> 39;
         case 41 -> 7;
         case 42 -> 17;
         case 43 -> 30;
         case 44 -> 49;
         case 45 -> 33;
         case 46 -> 50;
         case 47 -> 60;
         case 48 -> 47;
         case 49 -> 59;
         case 50 -> 9;
         case 51 -> 51;
         case 52 -> 44;
         case 53 -> 46;
         case 54 -> 52;
         case 55 -> 18;
         case 56 -> 10;
         case 57 -> 61;
         case 58 -> 4;
         case 59 -> 28;
         case 60 -> 57;
         case 61 -> 62;
         case 62 -> 55;
         default -> 58;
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
      b[0] = "6qcy";
      b[1] = "wre!\r\n\u0017";
      b[2] = void.class;
      c[2] = "java/lang/Void";
      b[3] = ">p\u001d\nX#^";
      b[4] = "A/?\u0001";
      b[5] = "KUx~\u0017G@Zi1vIKQmk";
      b[6] = boolean.class;
      c[6] = "java/lang/Boolean";
      b[7] = "\u001137\u0000";
      b[8] = "pG6<";
      b[9] = "\t4\u0014\u0017o*\u0002;\u0005X\u0002*\u0002&\u0011";
      b[10] = "VO\u001e\u001f\u0004?\u0001\u0018\u0007{2O\u0005\u0017\u0007\u001e\u000bs\u000eZ\u0016\u0015hvNC^\u001f\r1\u0001UQ{";
      b[11] = "\u0005zfN\u000b{Q*sF6(G9`@ME\u0005%w\u0015\u000b8\u000e?iA6y]\"b\u0014\b+E8l$";
      b[12] = ".a4xl4`z20]\u000ev\u00130v2</-d&'4\u0012";
      b[13] = "m_^\t\u0012|9\u000fK\u0001/3\u001fa\u000f\t@|&XN\u0004C{V";
      b[14] = "J W\u001c^C\u001dwNxn3\u0019xN\u001dQ\u000f\u00125_\u00162";
      b[15] = "\u0019\u000e|O#+W\u0015z\u0007\u00120t|x\u001elx\u0018\u0001s\u0004r,%";
      b[16] = "qY\t\u0015\u001bk&\u000e\u0010q\u001e\u001b%Y\u0002\u001b\f!yB\u0002Ow&\u007fE\u0013\nMzdEGq";
      b[17] = "f>(q%\u001b1i1\u0015/k3+g%x\t}0amI";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, iF.class.getClassLoader());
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
            var12 = b(357909081596986L, 0L);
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
            var23 = b(357909081596986L, 0L);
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
            var23 = b(357909081596986L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'H' && var8 != 214 && var8 != 'p' && var8 != 'X') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'Y') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 207) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'H') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 214) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'p') {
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
         throw new RuntimeException("a/iF" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
