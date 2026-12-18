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

public abstract class m2 {
   protected mz Y;
   protected mz V;
   protected mz o;
   protected vi B;
   protected float L;
   private static AY[] M;
   private static final long a = odd.Nr(MethodHandles.lookup().lookupClass());
   private static final Object[] h = new Object[13];
   private static final String[] i = new String[13];

   public m2(mz var1, mz var2, vi var3, float var4) {
      this.Y = var1;
      this.V = var1;
      this.o = var2;
      this.B = var3;
      this.L = var4;
   }

   public abstract boolean t();

   public abstract void s(bT var1, s1 var2, float var3, od var4);

   public abstract void z(bT var1, s1 var2, float var3, od var4, float var5, float var6);

   protected final void K(bT param1, s1 param2, float param3, od param4, double param5, double param7, double param9, double param11) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/m2.a J
      // 03: ldc2_w 137377518419597
      // 06: lxor
      // 07: lstore 13
      // 09: ldc2_w -986337040505105684
      // 0c: lload 13
      // 0e: invokedynamic e (JJ)[La/AY; bsm=a/m2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: ldc2_w 0.07
      // 16: dstore 16
      // 18: aload 0
      // 19: getfield a/m2.L F
      // 1c: f2d
      // 1d: ldc2_w 2.0
      // 20: ddiv
      // 21: dstore 18
      // 23: astore 15
      // 25: aload 0
      // 26: fload 3
      // 27: invokevirtual a/m2.k (F)La/mz;
      // 2a: dload 16
      // 2c: dload 18
      // 2e: dmul
      // 2f: dload 16
      // 31: dload 18
      // 33: dmul
      // 34: dload 16
      // 36: dload 18
      // 38: dmul
      // 39: invokevirtual a/mz.x (DDD)La/mz;
      // 3c: astore 20
      // 3e: aload 1
      // 3f: aload 20
      // 41: aload 2
      // 42: dload 16
      // 44: dload 5
      // 46: dload 18
      // 48: dsub
      // 49: dmul
      // 4a: dload 16
      // 4c: dload 7
      // 4e: dload 18
      // 50: dsub
      // 51: dmul
      // 52: dload 16
      // 54: dneg
      // 55: dload 18
      // 57: dmul
      // 58: dload 16
      // 5a: dload 9
      // 5c: dmul
      // 5d: dload 16
      // 5f: dload 11
      // 61: dmul
      // 62: invokestatic a/a2.B (La/mz;La/s1;DDDDD)La/Cut;
      // 65: aload 4
      // 67: invokevirtual a/bT.r (La/Cut;La/od;)V
      // 6a: aload 15
      // 6c: ifnull a4
      // 6f: ldc2_w -986777446588042348
      // 72: lload 13
      // 74: invokedynamic e (JJ)Z bsm=a/m2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: ifeq 99
      // 7c: goto 8a
      // 7f: ldc2_w -986364304046234439
      // 82: lload 13
      // 84: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/m2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: athrow
      // 8a: bipush 0
      // 8b: goto 9a
      // 8e: ldc2_w -986364304046234439
      // 91: lload 13
      // 93: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/m2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: athrow
      // 99: bipush 1
      // 9a: ldc2_w -986500294168424117
      // 9d: lload 13
      // 9f: invokedynamic e (ZJJ)V bsm=a/m2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: return
      // try (30 -> 62): 63 a/Pl
      // try (58 -> 69): 69 a/Pl
   }

   public mz k(float var1) {
      long var2 = a ^ 92393957562083L;
      b<"e">(-7340309569093469566L, var2);
      double var5 = wK.v(var1, this.V.l, this.Y.l);
      double var7 = wK.v(var1, this.V.W, this.Y.W);
      double var9 = wK.v(var1, this.V.T, this.Y.T);

      try {
         mz var10000 = new mz(var5, var7, var9);
         if (b<"e">(-7340748806940861446L, var2)) {
            b<"e">(new AY[4], -7340466649985334189L, var2);
         }

         return var10000;
      } catch (Pl var11) {
         throw b<"e">(var11, -7340425261682750249L, var2);
      }
   }

   public static void S(AY[] var0) {
      M = var0;
   }

   public static AY[] X() {
      return M;
   }

   static {
      long var0 = a ^ 70052122306324L;
      a();
      if (b<"e">(3158871514922666869L, var0) != null) {
         b<"e">(new AY[5], 3158720741149341092L, var0);
      }
   }

   private static Pl b(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      }

      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 57;
         case 1 -> 15;
         case 2 -> 42;
         case 3 -> 38;
         case 4 -> 18;
         case 5 -> 1;
         case 6 -> 50;
         case 7 -> 23;
         case 8 -> 63;
         case 9 -> 27;
         case 10 -> 7;
         case 11 -> 62;
         case 12 -> 47;
         case 13 -> 36;
         case 14 -> 48;
         case 15 -> 46;
         case 16 -> 56;
         case 17 -> 26;
         case 18 -> 35;
         case 19 -> 55;
         case 20 -> 24;
         case 21 -> 21;
         case 22 -> 12;
         case 23 -> 16;
         case 24 -> 3;
         case 25 -> 61;
         case 26 -> 40;
         case 27 -> 32;
         case 28 -> 37;
         case 29 -> 52;
         case 30 -> 22;
         case 31 -> 34;
         case 32 -> 5;
         case 33 -> 31;
         case 34 -> 59;
         case 35 -> 49;
         case 36 -> 60;
         case 37 -> 2;
         case 38 -> 54;
         case 39 -> 9;
         case 40 -> 8;
         case 41 -> 51;
         case 42 -> 33;
         case 43 -> 19;
         case 44 -> 10;
         case 45 -> 6;
         case 46 -> 30;
         case 47 -> 29;
         case 48 -> 17;
         case 49 -> 28;
         case 50 -> 41;
         case 51 -> 4;
         case 52 -> 53;
         case 53 -> 44;
         case 54 -> 39;
         case 55 -> 0;
         case 56 -> 45;
         case 57 -> 58;
         case 58 -> 13;
         case 59 -> 20;
         case 60 -> 11;
         case 61 -> 14;
         case 62 -> 25;
         default -> 43;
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

      i[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      h[0] = "myY}";
      h[1] = boolean.class;
      i[1] = "java/lang/Boolean";
      h[2] = void.class;
      i[2] = "java/lang/Void";
      h[3] = "T>;s";
      h[4] = "V\u000fx50~6";
      h[5] = "ywda";
      h[6] = "CVi[w\u001d#";
      h[7] = "\u001fg\u0007\u001fA\t\u0014h\u0016P \u0007\u001fc\u0012\n";
      h[8] = "tc&_R\u001d {>\n=:N<#\u000fS]*n5\u000fPawae]_P>fgS=";
      h[9] = "H2~:I\\S0?X^fT, %[\u0016Ip\u007fX\u001f\u0007\u0016#&iV\u0000\u0014-D";
      h[10] = "95R?Cpm-Jj,\\\u0003jWoB0g8AoA\f";
      h[11] = "gp\u0015mf<3h\r8\t*]/R\u007fu:3/R~l@a*\u0014|s.a*\u0015e\t";
      h[12] = "\u0010\u000bpU\")\u000b\t17-\u0013\f\u0015.J0c\u0011Iq7";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, m2.class.getClassLoader());
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            h[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  h[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(541275948614137L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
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
            h[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(541275948614137L, 0L);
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
                  h[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(541275948614137L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 209 && var8 != 227 && var8 != 197 && var8 != 249) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 228) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'e') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 209) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 227) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 197) {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/m2" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
