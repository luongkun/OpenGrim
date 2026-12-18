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

public class H4 {
   private static final Q3 v = new Q3();
   private final wX Y;
   private double o = -1.0;
   private static final long a = odd.qk(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[20];
   private static final String[] c = new String[20];

   private H4(wX var1) {
      this.Y = var1;
   }

   public static H4 s(wX var0) {
      return new H4(var0);
   }

   public H4 Z(double var1) {
      this.o = var1;
      return this;
   }

   public lz s() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/H4.a J
      // 003: ldc2_w 126830000564697
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 60504706600655
      // 00d: lxor
      // 00e: lstore 3
      // 00f: pop2
      // 010: ldc2_w 7263967657658173780
      // 013: lload 1
      // 014: invokedynamic o (JJ)Ljava/lang/String; bsm=a/H4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019: astore 5
      // 01b: ldc2_w 7262394989934389956
      // 01e: lload 1
      // 01f: invokedynamic Q (JJ)La/mx; bsm=a/H4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: aload 5
      // 026: ifnonnull 058
      // 029: ldc2_w 7262566015237412776
      // 02c: lload 1
      // 02d: invokedynamic p (Ljava/lang/Object;JJ)La/z1; bsm=a/H4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: ifnull 064
      // 035: goto 042
      // 038: ldc2_w 7263951860711620201
      // 03b: lload 1
      // 03c: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/H4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: athrow
      // 042: ldc2_w 7262394989934389956
      // 045: lload 1
      // 046: invokedynamic Q (JJ)La/mx; bsm=a/H4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: goto 058
      // 04e: ldc2_w 7263951860711620201
      // 051: lload 1
      // 052: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/H4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: athrow
      // 058: ldc2_w 7262500748211350514
      // 05b: lload 1
      // 05c: invokedynamic p (Ljava/lang/Object;JJ)La/CE2; bsm=a/H4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: ifnonnull 070
      // 064: aconst_null
      // 065: areturn
      // 066: ldc2_w 7263951860711620201
      // 069: lload 1
      // 06a: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/H4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: athrow
      // 070: aload 0
      // 071: aload 5
      // 073: ifnonnull 099
      // 076: getfield a/H4.o D
      // 079: dconst_0
      // 07a: dcmpl
      // 07b: ifle 09f
      // 07e: goto 08b
      // 081: ldc2_w 7263951860711620201
      // 084: lload 1
      // 085: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/H4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: athrow
      // 08b: aload 0
      // 08c: goto 099
      // 08f: ldc2_w 7263951860711620201
      // 092: lload 1
      // 093: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/H4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: athrow
      // 099: getfield a/H4.o D
      // 09c: goto 0ba
      // 09f: ldc2_w 7262394989934389956
      // 0a2: lload 1
      // 0a3: invokedynamic Q (JJ)La/mx; bsm=a/H4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: ldc2_w 7262566015237412776
      // 0ab: lload 1
      // 0ac: invokedynamic p (Ljava/lang/Object;JJ)La/z1; bsm=a/H4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: ldc2_w 7263795094142379919
      // 0b4: lload 1
      // 0b5: invokedynamic p (Ljava/lang/Object;JJ)D bsm=a/H4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: dstore 6
      // 0bc: getstatic a/H4.v La/Q3;
      // 0bf: ldc2_w 7262394989934389956
      // 0c2: lload 1
      // 0c3: invokedynamic Q (JJ)La/mx; bsm=a/H4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: ldc2_w 7262500748211350514
      // 0cb: lload 1
      // 0cc: invokedynamic p (Ljava/lang/Object;JJ)La/CE2; bsm=a/H4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: ldc2_w 7262394989934389956
      // 0d4: lload 1
      // 0d5: invokedynamic Q (JJ)La/mx; bsm=a/H4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: ldc2_w 7262566015237412776
      // 0dd: lload 1
      // 0de: invokedynamic p (Ljava/lang/Object;JJ)La/z1; bsm=a/H4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: aload 0
      // 0e4: getfield a/H4.Y La/wX;
      // 0e7: lload 3
      // 0e8: dload 6
      // 0ea: bipush 5
      // 0eb: anewarray 4
      // 0ee: dup_x2
      // 0ef: dup_x2
      // 0f0: pop
      // 0f1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0f4: bipush 4
      // 0f5: swap
      // 0f6: aastore
      // 0f7: dup_x2
      // 0f8: dup_x2
      // 0f9: pop
      // 0fa: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fd: bipush 3
      // 0fe: swap
      // 0ff: aastore
      // 100: dup_x1
      // 101: swap
      // 102: bipush 2
      // 103: swap
      // 104: aastore
      // 105: dup_x1
      // 106: swap
      // 107: bipush 1
      // 108: swap
      // 109: aastore
      // 10a: dup_x1
      // 10b: swap
      // 10c: bipush 0
      // 10d: swap
      // 10e: aastore
      // 10f: ldc2_w 7263853674017734164
      // 112: lload 1
      // 113: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;JJ)La/lz; bsm=a/H4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: areturn
      // try (14 -> 23): 24 a/Pl
      // try (19 -> 31): 32 a/Pl
      // try (36 -> 42): 42 a/Pl
      // try (46 -> 53): 54 a/Pl
      // try (49 -> 59): 60 a/Pl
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
         case 0 -> 8;
         case 1 -> 40;
         case 2 -> 5;
         case 3 -> 2;
         case 4 -> 3;
         case 5 -> 7;
         case 6 -> 30;
         case 7 -> 35;
         case 8 -> 33;
         case 9 -> 14;
         case 10 -> 23;
         case 11 -> 36;
         case 12 -> 26;
         case 13 -> 19;
         case 14 -> 15;
         case 15 -> 0;
         case 16 -> 11;
         case 17 -> 21;
         case 18 -> 56;
         case 19 -> 50;
         case 20 -> 24;
         case 21 -> 1;
         case 22 -> 42;
         case 23 -> 25;
         case 24 -> 60;
         case 25 -> 48;
         case 26 -> 37;
         case 27 -> 53;
         case 28 -> 32;
         case 29 -> 46;
         case 30 -> 39;
         case 31 -> 4;
         case 32 -> 6;
         case 33 -> 41;
         case 34 -> 62;
         case 35 -> 43;
         case 36 -> 16;
         case 37 -> 57;
         case 38 -> 10;
         case 39 -> 58;
         case 40 -> 28;
         case 41 -> 22;
         case 42 -> 52;
         case 43 -> 63;
         case 44 -> 18;
         case 45 -> 38;
         case 46 -> 9;
         case 47 -> 27;
         case 48 -> 61;
         case 49 -> 13;
         case 50 -> 31;
         case 51 -> 59;
         case 52 -> 44;
         case 53 -> 12;
         case 54 -> 45;
         case 55 -> 55;
         case 56 -> 51;
         case 57 -> 17;
         case 58 -> 34;
         case 59 -> 47;
         case 60 -> 20;
         case 61 -> 49;
         case 62 -> 54;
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
      b[0] = "wx\u001a ";
      b[1] = "&Hki";
      b[2] = "\u0012>{L";
      b[3] = "mnvb9";
      b[4] = "\u0012 \r~";
      b[5] = "A\u0001nf";
      b[6] = "&T\u0012a";
      b[7] = ">\u001f\u0004_f\fK?\u000fPwC*1\u0004[s\u0019^";
      b[8] = "F%$\u001c";
      b[9] = double.class;
      c[9] = "java/lang/Double";
      b[10] = "d\fO\u0006";
      b[11] = "\u0016n\u000b\u0013\u001a!\u001da\u001a\\g9\u000ef\u0013\u0015";
      b[12] = "o%lelUd*}*\r[o!yp";
      b[13] = " %`fW\u0018a\"q\t\"h'{tb^Veys{";
      b[14] = "t\u0018Z9fd6\u001a] ^\u0010M\u001dOkb>'\u001dY6%Z";
      b[15] = "\u0007Y\u0017#\"\u001aE[\u0010:\u001aF>_\u001a0{]\u0005\u0019C)k$";
      b[16] = "W~sq\u0014g\bhjz/\u001fk,}i_6\u000fro\u007fHXU*.eN8\r~j~/";
      b[17] = "R\bja=rR\u001e7&Y_kM1l`y\bC<fb\u0018";
      b[18] = "c\u0013ti_\u0010>\\gz8\u001e\\\u001e6i[\u00179\\xs^{";
      b[19] = "\u001df\u0000V!kV#\u0015M\u0010g&`I\nw7I7KH/\u000e\u001adNR)aMf\f\n\u0010";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, H4.class.getClassLoader());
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
            var12 = b(862311113941692L, 0L);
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
            var23 = b(862311113941692L, 0L);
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
            var23 = b(862311113941692L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 204 && var8 != 228 && var8 != 'Q' && var8 != 'Z') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'p') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'o') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 204) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 228) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Q') {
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
         throw new RuntimeException("a/H4" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
