package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.AbstractMap.SimpleImmutableEntry;

public class AI extends AY {
   private final List<AY> V = new ArrayList<>();
   private final List<AY> B = Collections.unmodifiableList(this.V);
   private static boolean S;
   private static final long ab = odd.aD(MethodHandles.lookup().lookupClass());
   private static final Object[] kb = new Object[11];
   private static final String[] lb = new String[11];

   public AI(N9 var1) {
      super(var1);
   }

   public AI(xr var1, N9 var2) {
      super(var1, var2);
   }

   @Override
   public List<AY> H() {
      return this.B;
   }

   public <T extends AI> T u(AY... var1) {
      List var2 = List.of(var1);
      this.V.addAll(var2);
      this.y(var2);
      return (T)this;
   }

   public void V(AY param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/AI.ab J
      // 03: ldc2_w 45938546719712
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -8313669080977025836
      // 0b: lload 2
      // 0c: invokedynamic í (JJ)[Ljava/lang/String; bsm=a/AI.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 4
      // 16: ifnonnull 40
      // 19: getfield a/AI.V Ljava/util/List;
      // 1c: aload 1
      // 1d: invokeinterface java/util/List.remove (Ljava/lang/Object;)Z 2
      // 22: ifeq 47
      // 25: goto 32
      // 28: ldc2_w -8314751495919028237
      // 2b: lload 2
      // 2c: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/AI.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: athrow
      // 32: aload 1
      // 33: goto 40
      // 36: ldc2_w -8314751495919028237
      // 39: lload 2
      // 3a: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/AI.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: aconst_null
      // 41: checkcast a/xr
      // 44: invokevirtual a/AY.o (La/xr;)V
      // 47: return
      // try (8 -> 15): 16 a/Pl
      // try (11 -> 21): 22 a/Pl
   }

   @Override
   protected CJQ j() {
      return Xj.p(this.V);
   }

   @Override
   protected void r(CJQ var1) {
      Xj.z(this.V, var1);
   }

   public static void I(boolean var0) {
      S = var0;
   }

   public static boolean O() {
      return S;
   }

   public static boolean s() {
      boolean var0 = O();
      return !var0;
   }

   static {
      long var0 = ab ^ 74229142506173L;
      p();
      if (f<"í">(9061580354970682779L, var0)) {
         f<"í">(true, 9061793723384262933L, var0);
      }
   }

   private static Pl c(Pl var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (lb[var4] != null) {
         return var4;
      }

      Object var5 = kb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 23;
         case 1 -> 18;
         case 2 -> 7;
         case 3 -> 57;
         case 4 -> 47;
         case 5 -> 45;
         case 6 -> 60;
         case 7 -> 54;
         case 8 -> 40;
         case 9 -> 26;
         case 10 -> 28;
         case 11 -> 20;
         case 12 -> 12;
         case 13 -> 42;
         case 14 -> 10;
         case 15 -> 44;
         case 16 -> 5;
         case 17 -> 1;
         case 18 -> 36;
         case 19 -> 41;
         case 20 -> 8;
         case 21 -> 61;
         case 22 -> 13;
         case 23 -> 52;
         case 24 -> 49;
         case 25 -> 34;
         case 26 -> 29;
         case 27 -> 33;
         case 28 -> 6;
         case 29 -> 16;
         case 30 -> 15;
         case 31 -> 14;
         case 32 -> 22;
         case 33 -> 56;
         case 34 -> 9;
         case 35 -> 27;
         case 36 -> 30;
         case 37 -> 58;
         case 38 -> 32;
         case 39 -> 21;
         case 40 -> 25;
         case 41 -> 46;
         case 42 -> 19;
         case 43 -> 0;
         case 44 -> 53;
         case 45 -> 4;
         case 46 -> 17;
         case 47 -> 63;
         case 48 -> 55;
         case 49 -> 31;
         case 50 -> 24;
         case 51 -> 43;
         case 52 -> 37;
         case 53 -> 50;
         case 54 -> 2;
         case 55 -> 38;
         case 56 -> 48;
         case 57 -> 39;
         case 58 -> 62;
         case 59 -> 3;
         case 60 -> 35;
         case 61 -> 11;
         case 62 -> 51;
         default -> 59;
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

      lb[var4] = new String(var13);
      return var4;
   }

   private static void p() {
      kb[0] = "\"\u0010ph";
      kb[1] = boolean.class;
      lb[1] = "java/lang/Boolean";
      kb[2] = void.class;
      lb[2] = "java/lang/Void";
      kb[3] = "=\u0019Tc";
      kb[4] = "@O\u0014Js 5o\u001fEboHw\fBk& ";
      kb[5] = "Pv\u00153";
      kb[6] = "2s\u001b/wW9|\n`\u0016Y2w\u000e:";
      kb[7] = "\u0017y6\u0015{NC87\u001f\u0019X-|$\u0016#GW9>\u000er#";
      kb[8] = "l=\u0002\n~w~`\u0001v)I9}F\f3$cz\u0003\u001cBr|yF\u0007/({<Vv";
      kb[9] = "p}\u00003T~b \u0003O/@g<N\u007f\u0015<q1LO";
      kb[10] = "M\u0007siP\u0017_Zp\u0015-)ZF=%\u0011ULK?\u0015UF\u001bCwuQQITM";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = kb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(lb[var4], false, AI.class.getClassLoader());
            kb[var4] = var5;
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
      Object var5 = kb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = lb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            kb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  kb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(444841655929333L, 0L);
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
      Object var5 = kb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = lb[var4];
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
            kb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(444841655929333L, 0L);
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
                  kb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(444841655929333L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 165 && var8 != 'k' && var8 != 186 && var8 != 216) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)kb[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'd') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 237) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)kb[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 165) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'k') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 186) {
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

   private static CallSite f(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/AI" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
