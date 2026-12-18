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

public class CN {
   private static final long a = odd.Mw(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[24];
   private static final String[] c = new String[24];

   public static boolean V() {
      long var0 = a ^ 83168285180171L;
      long var2 = var0 ^ 78063421196167L;

      try {
         if (a<"l">(new Object[]{var2}, 3917883497311011471L, var0) == iZ.A) {
            return true;
         }
      } catch (Pl var4) {
         throw a<"l">(var4, 3915933957031982997L, var0);
      }

      return false;
   }

   public static boolean Q() {
      long var0 = a ^ 91729053087203L;
      long var2 = var0 ^ 103590248723311L;

      try {
         if (a<"l">(new Object[]{var2}, -9027739776835307929L, var0) == iZ.a) {
            return true;
         }
      } catch (Pl var4) {
         throw a<"l">(var4, -9029671181615086723L, var0);
      }

      return false;
   }

   public static boolean q() {
      long var0 = a ^ 5191145955262L;
      long var2 = var0 ^ 10870663731506L;

      try {
         if (a<"l">(new Object[]{var2}, 7559944349889846330L, var0) == iZ.V) {
            return true;
         }
      } catch (Pl var4) {
         throw a<"l">(var4, 7560838107750639904L, var0);
      }

      return false;
   }

   public static float H() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CN.a J
      // 03: ldc2_w 15277949790924
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w 6744642112039255456
      // 0b: lload 0
      // 0c: invokedynamic l (JJ)[Ljava/lang/String; bsm=a/CN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 2
      // 12: ldc2_w 6744158938657381136
      // 15: lload 0
      // 16: invokedynamic l (JJ)Z bsm=a/CN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 2
      // 1c: ifnull 4c
      // 1f: ifeq 43
      // 22: goto 2f
      // 25: ldc2_w 6746242084176043090
      // 28: lload 0
      // 29: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/CN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: ldc2_w 6744498982320529998
      // 32: lload 0
      // 33: invokedynamic l (JJ)F bsm=a/CN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: freturn
      // 39: ldc2_w 6746242084176043090
      // 3c: lload 0
      // 3d: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/CN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: ldc2_w 6744356718510478187
      // 46: lload 0
      // 47: invokedynamic l (JJ)Z bsm=a/CN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: ifeq 63
      // 4f: ldc2_w 6744605688749512775
      // 52: lload 0
      // 53: invokedynamic l (JJ)F bsm=a/CN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: freturn
      // 59: ldc2_w 6746242084176043090
      // 5c: lload 0
      // 5d: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/CN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: ldc2_w 6746329898552744184
      // 66: lload 0
      // 67: invokedynamic l (JJ)F bsm=a/CN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: freturn
      // try (8 -> 14): 15 a/Pl
      // try (13 -> 23): 23 a/Pl
      // try (30 -> 35): 35 a/Pl
   }

   public static float M() {
      return 0.8F;
   }

   public static float S() {
      return 0.85F;
   }

   public static pD j(pD param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CN.a J
      // 03: ldc2_w 58019907015241
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -1937408320192461531
      // 0b: lload 1
      // 0c: invokedynamic l (JJ)[Ljava/lang/String; bsm=a/CN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: ldc2_w -1937956943513329539
      // 14: lload 1
      // 15: invokedynamic l (JJ)F bsm=a/CN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: f2d
      // 1b: dstore 4
      // 1d: astore 3
      // 1e: aload 0
      // 1f: aload 3
      // 20: ifnull 54
      // 23: instanceof a/N
      // 26: ifeq 53
      // 29: goto 36
      // 2c: ldc2_w -1938150586957617961
      // 2f: lload 1
      // 30: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/CN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: ldc2_w 255.0
      // 3a: dload 4
      // 3c: dmul
      // 3d: ldc2_w -1938200787960910441
      // 40: lload 1
      // 41: invokedynamic ñ (Ljava/lang/Object;DJJ)La/pD; bsm=a/CN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: goto 5f
      // 49: ldc2_w -1938150586957617961
      // 4c: lload 1
      // 4d: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/CN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: aload 0
      // 54: dload 4
      // 56: ldc2_w -1937189435971969660
      // 59: lload 1
      // 5a: invokedynamic ñ (Ljava/lang/Object;DJJ)La/pD; bsm=a/CN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: areturn
      // try (13 -> 18): 19 a/Pl
      // try (16 -> 31): 31 a/Pl
   }

   public static float E() {
      return 0.2F;
   }

   private static iZ m(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      return a<"ñ">(a<"l">(-4140675875986334813L, var1), -4138867830924568730L, var1);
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
         case 0 -> 35;
         case 1 -> 20;
         case 2 -> 31;
         case 3 -> 0;
         case 4 -> 14;
         case 5 -> 29;
         case 6 -> 58;
         case 7 -> 52;
         case 8 -> 54;
         case 9 -> 37;
         case 10 -> 8;
         case 11 -> 17;
         case 12 -> 11;
         case 13 -> 60;
         case 14 -> 32;
         case 15 -> 62;
         case 16 -> 63;
         case 17 -> 2;
         case 18 -> 5;
         case 19 -> 7;
         case 20 -> 6;
         case 21 -> 4;
         case 22 -> 12;
         case 23 -> 24;
         case 24 -> 61;
         case 25 -> 22;
         case 26 -> 23;
         case 27 -> 51;
         case 28 -> 39;
         case 29 -> 50;
         case 30 -> 43;
         case 31 -> 45;
         case 32 -> 27;
         case 33 -> 48;
         case 34 -> 18;
         case 35 -> 44;
         case 36 -> 49;
         case 37 -> 13;
         case 38 -> 21;
         case 39 -> 56;
         case 40 -> 9;
         case 41 -> 3;
         case 42 -> 25;
         case 43 -> 28;
         case 44 -> 47;
         case 45 -> 33;
         case 46 -> 26;
         case 47 -> 41;
         case 48 -> 57;
         case 49 -> 1;
         case 50 -> 19;
         case 51 -> 53;
         case 52 -> 40;
         case 53 -> 30;
         case 54 -> 15;
         case 55 -> 38;
         case 56 -> 42;
         case 57 -> 59;
         case 58 -> 10;
         case 59 -> 16;
         case 60 -> 55;
         case 61 -> 36;
         case 62 -> 46;
         default -> 34;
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
      b[0] = "2?E\u0004";
      b[1] = "QxXO";
      b[2] = "q\u00161w|:\u00046:xmue81si/\u0011";
      b[3] = "g<'\u0000";
      b[4] = "]\u0002&f";
      b[5] = double.class;
      c[5] = "java/lang/Double";
      b[6] = float.class;
      c[6] = "java/lang/Float";
      b[7] = "\u0004!\u0017\\";
      b[8] = "L\u001arS\u001d\u00019:y\\\fND\"j[\u0005\u0007,";
      b[9] = boolean.class;
      c[9] = "java/lang/Boolean";
      b[10] = "'6Ej";
      b[11] = "\\+)Z\"AW$8\u0015CO\\/<O";
      b[12] = "6(EJEt1|\u001d-\u0014H*pLM\u00102 5\u0016-\u0007t:,KW\r1`L";
      b[13] = "=\u0018\fV\b\u0018f\\\u0014^l#\u0006\u0019\u000bN\u0017VlRP^\fi=\u0018\fV\b\u0018f\\\u0014^l";
      b[14] = "7\u000bZl1o0_\u0002\u000bRSm\u000bS59k+\u0010@f\t";
      b[15] = "+w!1\u0014Z,j!k*.\u0016!y7\u0016QpqynVa";
      b[16] = "\"\u001c+W\u001b\"%Hs0F\u001e}\b/P\u0019c!\u001f0\u000e#$\"\u001dt\u0000Et\"D40";
      b[17] = "12\u001e\u000fkn6fFh\rRi*\u001f\u0001,n%kB\u0006S";
      b[18] = "z\u0010\u0006\u0017$Z}D^pEf\"\b\u0007\u0019cZnIZ\u001e\u001c";
      b[19] = "VCW;Z\u001b\r\u0007O3>\u0001mBP#EU\u0007\t\u000b3^jVCW;Z\u001b\r\u0007O3>";
      b[20] = "}yT3y(z-\fT\f\u0014'y]jq,abN9A";
      b[21] = "13\u0000\u001aQN2~\u001bX<P\u000e?\u0013\u001f_\u001f58\u000e\u001f\u0005!";
      b[22] = "R;\u000f{\u0012\u0013U&\u000f!,Poi\b'\u0014J\u0017;\rc\u0015(";
      b[23] = "X%!\bb\u0016_qyo\u001f*\u0002%(Qj\u0012D>;\u0002Z";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, CN.class.getClassLoader());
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
            var12 = b(817522653635560L, 0L);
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
            var23 = b(817522653635560L, 0L);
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
            var23 = b(817522653635560L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 220 && var8 != 'K' && var8 != 251 && var8 != 233) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 241) {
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
            if (var8 == 220) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'K') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 251) {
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
         throw new RuntimeException("a/CN" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
