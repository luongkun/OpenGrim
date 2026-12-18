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
import org.jspecify.annotations.Nullable;

public class Cr {
   private static final long a = odd.Zc(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[8];
   private static final String[] c = new String[8];

   public static @Nullable v y(CEs var0) {
      long var1 = a ^ 45745186478552L;
      boolean var3 = a<"æ">(-4517922982209384816L, var1);

      try {
         if (var0 == null) {
            return null;
         }
      } catch (Pl var8) {
         throw a<"æ">(var8, -4517682786572925722L, var1);
      }

      Gc var4 = _P.H();

      try {
         if (var4 == null) {
            return null;
         }
      } catch (Pl var6) {
         throw a<"æ">(var6, -4517682786572925722L, var1);
      }

      CEs var10000;
      label37: {
         try {
            var10000 = an.L.B();
            if (var3) {
               break label37;
            }

            if (var10000 == null) {
               return var4.F().O(var0.i(), var0.K().u());
            }
         } catch (Pl var7) {
            throw a<"æ">(var7, -4517682786572925722L, var1);
         }

         var10000 = var0;
      }

      try {
         if (var10000.i().equals(an.L.B().i())) {
            return var4.E();
         }
      } catch (Pl var5) {
         throw a<"æ">(var5, -4517682786572925722L, var1);
      }

      return var4.F().O(var0.i(), var0.K().u());
   }

   public static Fx W(CEs param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Cr.a J
      // 03: ldc2_w 109125836939391
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -510336863016956960
      // 0b: lload 1
      // 0c: invokedynamic æ (JJ)Z bsm=a/Cr.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: invokestatic a/Cr.y (La/CEs;)La/v;
      // 15: astore 4
      // 17: istore 3
      // 18: aload 4
      // 1a: iload 3
      // 1b: ifeq 3e
      // 1e: ifnonnull 3c
      // 21: goto 2e
      // 24: ldc2_w -510386881783612095
      // 27: lload 1
      // 28: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Cr.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: athrow
      // 2e: aconst_null
      // 2f: goto 44
      // 32: ldc2_w -510386881783612095
      // 35: lload 1
      // 36: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Cr.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: aload 4
      // 3e: getstatic a/Fd.b La/Fd;
      // 41: invokevirtual a/v.U (La/Fd;)La/Fx;
      // 44: areturn
      // try (11 -> 15): 16 a/Pl
      // try (14 -> 22): 22 a/Pl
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
      if (c[var4] != null) {
         return var4;
      }

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 24;
         case 1 -> 43;
         case 2 -> 36;
         case 3 -> 11;
         case 4 -> 47;
         case 5 -> 34;
         case 6 -> 2;
         case 7 -> 57;
         case 8 -> 4;
         case 9 -> 31;
         case 10 -> 9;
         case 11 -> 8;
         case 12 -> 20;
         case 13 -> 30;
         case 14 -> 25;
         case 15 -> 50;
         case 16 -> 52;
         case 17 -> 51;
         case 18 -> 26;
         case 19 -> 12;
         case 20 -> 27;
         case 21 -> 0;
         case 22 -> 54;
         case 23 -> 42;
         case 24 -> 38;
         case 25 -> 63;
         case 26 -> 10;
         case 27 -> 37;
         case 28 -> 18;
         case 29 -> 16;
         case 30 -> 60;
         case 31 -> 17;
         case 32 -> 39;
         case 33 -> 14;
         case 34 -> 3;
         case 35 -> 21;
         case 36 -> 32;
         case 37 -> 61;
         case 38 -> 46;
         case 39 -> 35;
         case 40 -> 58;
         case 41 -> 1;
         case 42 -> 13;
         case 43 -> 44;
         case 44 -> 28;
         case 45 -> 55;
         case 46 -> 19;
         case 47 -> 22;
         case 48 -> 40;
         case 49 -> 5;
         case 50 -> 49;
         case 51 -> 48;
         case 52 -> 41;
         case 53 -> 53;
         case 54 -> 45;
         case 55 -> 62;
         case 56 -> 33;
         case 57 -> 23;
         case 58 -> 56;
         case 59 -> 6;
         case 60 -> 15;
         case 61 -> 7;
         case 62 -> 59;
         default -> 29;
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
      b[0] = "c*L\u0015";
      b[1] = boolean.class;
      c[1] = "java/lang/Boolean";
      b[2] = "9\f\u000f|";
      b[3] = "bG\u0013\u007f";
      b[4] = "]\bkr\u007f\u0002V\u0007z=\u001e\f]\f~g";
      b[5] = "\u001c/bF`\"\u0000\u007fz{rX\u000f(|\u001cv3\u000f={{";
      b[6] = "Bp-ug\u001f\u001fq7'\u0002H{(2\"l\u0010\u001ascsz!Arlr3@\u001a#=d\u0002";
      b[7] = "p\u000brz$\u000el[jG-tc\fl 2\u001fc\u0019kG";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, Cr.class.getClassLoader());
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
            var12 = b(336862173065858L, 0L);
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
            var23 = b(336862173065858L, 0L);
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
            var23 = b(336862173065858L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 224 && var8 != 162 && var8 != 'u' && var8 != 'e') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'x') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 230) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 224) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 162) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'u') {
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
         throw new RuntimeException("a/Cr" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
