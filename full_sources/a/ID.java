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

public class ID extends IA {
   public final M8 bt;
   private static final long db = odd.iX(MethodHandles.lookup().lookupClass());
   private static final Object[] Eb = new Object[19];
   private static final String[] Fb = new String[19];

   public ID() {
      long var1 = db ^ 57132793481664L;
      super();
      this.bt = new M8(this, true, j<"c">(-6818614614423291670L, var1));
   }

   @Override
   public CJU n() {
      long var1 = db ^ 127095858034413L;
      return j<"c">(-7028577429318648486L, var1);
   }

   @Override
   public boolean g() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/ID.db J
      // 03: ldc2_w 32256101268333
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -3173557241226822159
      // 0b: lload 1
      // 0c: invokedynamic â (JJ)Ljava/lang/String; bsm=a/ID.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: ldc2_w -3173403110593317471
      // 15: lload 1
      // 16: invokedynamic õ (Ljava/lang/Object;JJ)La/OB; bsm=a/ID.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: astore 3
      // 1e: aload 4
      // 20: ifnull 71
      // 23: aload 4
      // 25: aload 3
      // 26: ifnonnull 6b
      // 29: instanceof a/IA
      // 2c: aload 3
      // 2d: ifnonnull 72
      // 30: goto 3d
      // 33: ldc2_w -3173658351211713585
      // 36: lload 1
      // 37: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/ID.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: ifeq 60
      // 40: goto 4d
      // 43: ldc2_w -3173658351211713585
      // 46: lload 1
      // 47: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/ID.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: aload 4
      // 4f: checkcast a/IA
      // 52: astore 5
      // 54: aload 5
      // 56: ldc2_w -3173446838084793792
      // 59: lload 1
      // 5a: invokedynamic õ (Ljava/lang/Object;JJ)Z bsm=a/ID.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: ireturn
      // 60: aload 4
      // 62: ldc2_w -3174434027289857471
      // 65: lload 1
      // 66: invokedynamic õ (Ljava/lang/Object;JJ)La/OB; bsm=a/ID.j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: astore 4
      // 6d: aload 3
      // 6e: ifnull 1e
      // 71: bipush 0
      // 72: ireturn
      // try (15 -> 21): 22 a/Pl
      // try (18 -> 27): 28 a/Pl
   }

   @Override
   public boolean l() {
      long var1 = db ^ 27959478238413L;
      return j<"õ">(this.bt, 6076065505227803359L, var1);
   }

   static {
      p();
   }

   private static Pl b(Pl var0) {
      return var0;
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (Fb[var4] != null) {
         return var4;
      }

      Object var5 = Eb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 1;
         case 1 -> 38;
         case 2 -> 26;
         case 3 -> 0;
         case 4 -> 61;
         case 5 -> 30;
         case 6 -> 34;
         case 7 -> 5;
         case 8 -> 28;
         case 9 -> 59;
         case 10 -> 52;
         case 11 -> 36;
         case 12 -> 17;
         case 13 -> 37;
         case 14 -> 11;
         case 15 -> 56;
         case 16 -> 13;
         case 17 -> 45;
         case 18 -> 6;
         case 19 -> 16;
         case 20 -> 63;
         case 21 -> 44;
         case 22 -> 33;
         case 23 -> 25;
         case 24 -> 46;
         case 25 -> 31;
         case 26 -> 19;
         case 27 -> 9;
         case 28 -> 2;
         case 29 -> 57;
         case 30 -> 14;
         case 31 -> 21;
         case 32 -> 41;
         case 33 -> 50;
         case 34 -> 24;
         case 35 -> 35;
         case 36 -> 49;
         case 37 -> 18;
         case 38 -> 3;
         case 39 -> 40;
         case 40 -> 29;
         case 41 -> 23;
         case 42 -> 22;
         case 43 -> 53;
         case 44 -> 32;
         case 45 -> 4;
         case 46 -> 54;
         case 47 -> 48;
         case 48 -> 42;
         case 49 -> 43;
         case 50 -> 7;
         case 51 -> 8;
         case 52 -> 60;
         case 53 -> 62;
         case 54 -> 39;
         case 55 -> 55;
         case 56 -> 51;
         case 57 -> 47;
         case 58 -> 10;
         case 59 -> 27;
         case 60 -> 15;
         case 61 -> 20;
         case 62 -> 58;
         default -> 12;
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

      Fb[var4] = new String(var13);
      return var4;
   }

   private static void p() {
      Eb[0] = "5'\u0014(\u0006";
      Eb[1] = "\"\u0006xd";
      Eb[2] = boolean.class;
      Fb[2] = "java/lang/Boolean";
      Eb[3] = "\u007f>n\u001c";
      Eb[4] = "J\u007fmQ";
      Eb[5] = "\u0010><sp";
      Eb[6] = "B`A5F0IoPz;(ZhY3";
      Eb[7] = "$\u0018\u0004\u0004";
      Eb[8] = "ZG\u00004";
      Eb[9] = "eFMb";
      Eb[10] = ".TuZ#5%[d\u0015B;.P`O";
      Eb[11] = "(\u0013\u001cQ\u0019])G\u001e\u0002iH\u0012BV\f\u0012Lv\b]\f\b\")I\u0007\u0016\u0007FcB\u0007\fi";
      Eb[12] = "\u0000DJlpZTS\u0016\t6#\u0000DJlpZTS\u0016";
      Eb[13] = "Oe\u000em\blLyZ\"8#t8\u000e1\u0007!H<A*\u0000S";
      Eb[14] = "0\u0012\u001aJwo0F\u0013\u0017\u001bq\rFQUk{j\u0012W_!\u001e";
      Eb[15] = "4BU\b]G5\u0016W[-a\u000e\u0015J]M\u0005?Q\u0013\u000fB8";
      Eb[16] = "|h@ \u0007\u001f81\u0012/:wA0L)Z\u0013pt\u0015{U.";
      Eb[17] = "\u001f&Ia\u001d\u0004]?\fn|:!`M#B\u001b_\"TfM";
      Eb[18] = "3lJpL\u0004*iQ\r~\u007fs(R}F\u0018'.X7#";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = Eb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(Fb[var4], false, ID.class.getClassLoader());
            Eb[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = h(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = Eb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = Fb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = g(var12, var10, var11);
         if (var13 != null) {
            Eb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = h(var14[var15], var10, var11);
               if (var13 != null) {
                  Eb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = n(720444337920124L, 0L);
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = h(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = Eb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = Fb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = g(var23, var10, var15, var13, var14);
         if (var26 != null) {
            Eb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = n(720444337920124L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = h(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  Eb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = n(720444337920124L, 0L);
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'x' && var8 != 246 && var8 != 'c' && var8 != 'W') {
            var11 = p(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)Eb[m(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 245) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 226) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)Eb[m(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'x') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 246) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'c') {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite j(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/ID" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
