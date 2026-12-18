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

public class qj extends q6 {
   public final Mo CL;
   public final Mk Ci;
   private final ll CZ;
   private int C2;
   private float Ce;
   private static final long ab = odd.CX(MethodHandles.lookup().lookupClass());
   private static final Object[] gb = new Object[19];
   private static final String[] tb = new String[19];

   public qj() {
      long var1 = ab ^ 29307623914170L;
      super();
      this.CL = new Mo(this, 0, e<"É">(1323633403217487348L, var1));
      this.Ci = new Mk(this, 0.0F, e<"É">(1322351690827857954L, var1));
      this.CZ = new ll(this);
      this.Ce = Float.NaN;
   }

   @Override
   protected void I(float param1, float param2, float param3, float param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/qj.ab J
      // 03: ldc2_w 136083892644596
      // 06: lxor
      // 07: lstore 5
      // 09: ldc2_w -9072915089165635090
      // 0c: lload 5
      // 0e: invokedynamic ª (JJ)I bsm=a/qj.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: aload 0
      // 14: fload 1
      // 15: fload 2
      // 16: fload 3
      // 17: fload 4
      // 19: invokespecial a/q6.I (FFFF)V
      // 1c: istore 7
      // 1e: aload 0
      // 1f: ldc2_w -9074661742124118479
      // 22: lload 5
      // 24: invokedynamic z (Ljava/lang/Object;JJ)La/f; bsm=a/qj.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: astore 8
      // 2b: aload 0
      // 2c: iload 7
      // 2e: ifne 5e
      // 31: getfield a/qj.CL La/Mo;
      // 34: ldc2_w -9074477732860948694
      // 37: lload 5
      // 39: invokedynamic z (Ljava/lang/Object;JJ)I bsm=a/qj.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: ifle f0
      // 41: goto 4f
      // 44: ldc2_w -9072704200620126743
      // 47: lload 5
      // 49: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/qj.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: aload 0
      // 50: goto 5e
      // 53: ldc2_w -9072704200620126743
      // 56: lload 5
      // 58: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/qj.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: getfield a/qj.CL La/Mo;
      // 61: ldc2_w -9074477732860948694
      // 64: lload 5
      // 66: invokedynamic z (Ljava/lang/Object;JJ)I bsm=a/qj.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: aload 0
      // 6c: getfield a/qj.C2 I
      // 6f: if_icmpeq f0
      // 72: aload 8
      // 74: iload 7
      // 76: ifne 9a
      // 79: goto 87
      // 7c: ldc2_w -9072704200620126743
      // 7f: lload 5
      // 81: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/qj.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: athrow
      // 87: ifnull f0
      // 8a: goto 98
      // 8d: ldc2_w -9072704200620126743
      // 90: lload 5
      // 92: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/qj.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: athrow
      // 98: aload 8
      // 9a: iload 7
      // 9c: ifne e2
      // 9f: ldc2_w -9072762434352583864
      // a2: lload 5
      // a4: invokedynamic z (Ljava/lang/Object;JJ)Z bsm=a/qj.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a9: ifne f0
      // ac: goto ba
      // af: ldc2_w -9072704200620126743
      // b2: lload 5
      // b4: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/qj.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9: athrow
      // ba: aload 0
      // bb: aload 0
      // bc: getfield a/qj.CL La/Mo;
      // bf: ldc2_w -9074477732860948694
      // c2: lload 5
      // c4: invokedynamic z (Ljava/lang/Object;JJ)I bsm=a/qj.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c9: putfield a/qj.C2 I
      // cc: aload 0
      // cd: ldc NaN
      // cf: putfield a/qj.Ce F
      // d2: aload 8
      // d4: goto e2
      // d7: ldc2_w -9072704200620126743
      // da: lload 5
      // dc: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/qj.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e1: athrow
      // e2: aload 0
      // e3: getfield a/qj.CZ La/ll;
      // e6: ldc2_w -9072562350919556215
      // e9: lload 5
      // eb: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qj.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f0: return
      // try (19 -> 27): 28 a/Pl
      // try (22 -> 33): 34 a/Pl
      // try (38 -> 48): 49 a/Pl
      // try (45 -> 54): 55 a/Pl
      // try (60 -> 66): 67 a/Pl
      // try (62 -> 82): 83 a/Pl
   }

   static {
      n();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int q(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (tb[var4] != null) {
         return var4;
      }

      Object var5 = gb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 15;
         case 1 -> 5;
         case 2 -> 26;
         case 3 -> 57;
         case 4 -> 16;
         case 5 -> 11;
         case 6 -> 50;
         case 7 -> 18;
         case 8 -> 62;
         case 9 -> 44;
         case 10 -> 51;
         case 11 -> 23;
         case 12 -> 3;
         case 13 -> 17;
         case 14 -> 29;
         case 15 -> 42;
         case 16 -> 9;
         case 17 -> 22;
         case 18 -> 45;
         case 19 -> 49;
         case 20 -> 54;
         case 21 -> 4;
         case 22 -> 52;
         case 23 -> 32;
         case 24 -> 47;
         case 25 -> 53;
         case 26 -> 31;
         case 27 -> 2;
         case 28 -> 63;
         case 29 -> 12;
         case 30 -> 55;
         case 31 -> 56;
         case 32 -> 20;
         case 33 -> 6;
         case 34 -> 24;
         case 35 -> 14;
         case 36 -> 25;
         case 37 -> 38;
         case 38 -> 43;
         case 39 -> 41;
         case 40 -> 34;
         case 41 -> 21;
         case 42 -> 48;
         case 43 -> 37;
         case 44 -> 30;
         case 45 -> 39;
         case 46 -> 58;
         case 47 -> 1;
         case 48 -> 8;
         case 49 -> 59;
         case 50 -> 0;
         case 51 -> 60;
         case 52 -> 36;
         case 53 -> 33;
         case 54 -> 40;
         case 55 -> 13;
         case 56 -> 35;
         case 57 -> 19;
         case 58 -> 46;
         case 59 -> 7;
         case 60 -> 10;
         case 61 -> 28;
         case 62 -> 27;
         default -> 61;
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

      tb[var4] = new String(var13);
      return var4;
   }

   private static void n() {
      gb[0] = "Z9+&";
      gb[1] = ">GJg";
      gb[2] = int.class;
      tb[2] = "java/lang/Integer";
      gb[3] = "l\u0001~,";
      gb[4] = "bXn+";
      gb[5] = "h\u001du>";
      gb[6] = "\\Y~";
      gb[7] = boolean.class;
      tb[7] = "java/lang/Boolean";
      gb[8] = "~-\u0019z";
      gb[9] = void.class;
      tb[9] = "java/lang/Void";
      gb[10] = "!V+~=,*Y:1\\\"!R>k";
      gb[11] = "8N\u0001\u00162%lJUBK!\u0002\u001aJ\u0011%=3MX@$^";
      gb[12] = "&-yH6_~78\u000f\u0007\f\u001c`uNd\u0006c:y\u000ehe `6Rd\u001azlv^\u0007";
      gb[13] = "Y-v\u001aH$\u0014.7F4\u0003equ\u0010\rr\u000e=t\t\bN";
      gb[14] = "/b4;n\u0016baug\u00122\u0013<r=,\u0017uf)>h|-aq7)\u000eo?x8\u0012";
      gb[15] = "`!J/Deh~TB4X`!J/Deh~T";
      gb[16] = "\u0019\u001cD/*\u0012A\u0006\u0005h\u001bQ#Q\u0014*zTI\u001c\u0017k&(";
      gb[17] = "$M,`z4,\u00122\r'\t$M,`z4,\u00122";
      gb[18] = "Qt\f\u001cEzQz\f\n}^h$\u001c\b\u0013rYs\u000eY\u0012\u0011";
   }

   private static Class r(long var0, long var2) {
      Class var5 = null;
      int var4 = q(var0, var2);
      Object var6 = gb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(tb[var4], false, qj.class.getClassLoader());
            gb[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field i(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field j(Class var0, String var1, Class var2) {
      Field var3 = i(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = j(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field s(long var0, long var2) {
      int var4 = q(var0, var2);
      Object var5 = gb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = tb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = r(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = r(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = i(var12, var10, var11);
         if (var13 != null) {
            gb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = j(var14[var15], var10, var11);
               if (var13 != null) {
                  gb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = r(729585296694502L, 0L);
         }
      }
   }

   private static Method i(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method j(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = i(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = j(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method t(long var0, long var2) {
      int var4 = q(var0, var2);
      Object var5 = gb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = tb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = r(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = r(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = i(var23, var10, var15, var13, var14);
         if (var26 != null) {
            gb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = r(729585296694502L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = j(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  gb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = r(729585296694502L, 0L);
         }
      }
   }

   private static MethodHandle e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 240 && var8 != 223 && var8 != 201 && var8 != 204) {
            var11 = t(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)gb[q(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'z') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 170) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = s(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)gb[q(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 240) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 223) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 201) {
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

   private static Object e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = e(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/qj" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
