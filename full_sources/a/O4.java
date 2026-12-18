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

public class O4 {
   private static final double Z = 1.0E-9;
   private final by p = new by();
   private float Y;
   private float k;
   private float K;
   private float W;
   private static final long a = odd.Tq(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   public O4() {
      this(0.0F, 0.0F, 1.0F, 1.0F);
   }

   public O4(float var1, float var2, float var3, float var4) {
      this.Y = var1;
      this.k = var2;
      this.K = var3;
      this.W = var4;
   }

   public boolean T(CPb param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/O4.a J
      // 003: ldc2_w 119920359757060
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 4055050866559844766
      // 00b: lload 2
      // 00c: invokedynamic d (JJ)I bsm=a/O4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 4
      // 013: aload 1
      // 014: iload 4
      // 016: ifne 040
      // 019: invokevirtual a/CPb.Dk ()La/C0s;
      // 01c: invokevirtual a/C0s.KB ()La/pM;
      // 01f: getstatic a/pM.C La/pM;
      // 022: if_acmpne 0c0
      // 025: goto 032
      // 028: ldc2_w 4055082992462942783
      // 02b: lload 2
      // 02c: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/O4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: athrow
      // 032: aload 1
      // 033: goto 040
      // 036: ldc2_w 4055082992462942783
      // 039: lload 2
      // 03a: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/O4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: athrow
      // 040: invokevirtual a/CPb.Dk ()La/C0s;
      // 043: invokevirtual a/C0s.d1 ()D
      // 046: invokestatic java/lang/Math.abs (D)D
      // 049: ldc2_w 1.0E-9
      // 04c: dcmpl
      // 04d: iload 4
      // 04f: ifne 0c1
      // 052: ifgt 0c0
      // 055: goto 062
      // 058: ldc2_w 4055082992462942783
      // 05b: lload 2
      // 05c: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/O4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: athrow
      // 062: aload 1
      // 063: invokevirtual a/CPb.Dk ()La/C0s;
      // 066: invokevirtual a/C0s.dK ()D
      // 069: dconst_1
      // 06a: dsub
      // 06b: invokestatic java/lang/Math.abs (D)D
      // 06e: ldc2_w 1.0E-9
      // 071: dcmpl
      // 072: iload 4
      // 074: ifne 0c1
      // 077: goto 084
      // 07a: ldc2_w 4055082992462942783
      // 07d: lload 2
      // 07e: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/O4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: athrow
      // 084: ifgt 0c0
      // 087: goto 094
      // 08a: ldc2_w 4055082992462942783
      // 08d: lload 2
      // 08e: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/O4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: athrow
      // 094: aload 1
      // 095: invokevirtual a/CPb.ha ()La/T3;
      // 098: getstatic a/T3.q La/T3;
      // 09b: invokevirtual a/T3.equals (Ljava/lang/Object;)Z
      // 09e: iload 4
      // 0a0: ifne 0df
      // 0a3: goto 0b0
      // 0a6: ldc2_w 4055082992462942783
      // 0a9: lload 2
      // 0aa: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/O4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: athrow
      // 0b0: ifne 0c2
      // 0b3: goto 0c0
      // 0b6: ldc2_w 4055082992462942783
      // 0b9: lload 2
      // 0ba: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/O4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: athrow
      // 0c0: bipush 0
      // 0c1: ireturn
      // 0c2: aload 0
      // 0c3: getfield a/O4.p La/by;
      // 0c6: aload 1
      // 0c7: invokevirtual a/CPb.Dk ()La/C0s;
      // 0ca: invokevirtual a/C0s.T8 ()La/Gz;
      // 0cd: invokevirtual a/by.k (La/CNk;)La/by;
      // 0d0: pop
      // 0d1: aload 0
      // 0d2: getfield a/O4.p La/by;
      // 0d5: invokevirtual a/by.P ()D
      // 0d8: invokestatic java/lang/Math.abs (D)D
      // 0db: ldc2_w 1.0E-9
      // 0de: dcmpl
      // 0df: iload 4
      // 0e1: ifne 132
      // 0e4: ifgt 124
      // 0e7: goto 0f4
      // 0ea: ldc2_w 4055082992462942783
      // 0ed: lload 2
      // 0ee: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/O4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: athrow
      // 0f4: aload 0
      // 0f5: iload 4
      // 0f7: ifne 15e
      // 0fa: goto 107
      // 0fd: ldc2_w 4055082992462942783
      // 100: lload 2
      // 101: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/O4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: athrow
      // 107: getfield a/O4.p La/by;
      // 10a: invokevirtual a/by.q ()D
      // 10d: invokestatic java/lang/Math.abs (D)D
      // 110: ldc2_w 1.0E-9
      // 113: dcmpl
      // 114: ifle 133
      // 117: goto 124
      // 11a: ldc2_w 4055082992462942783
      // 11d: lload 2
      // 11e: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/O4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: athrow
      // 124: bipush 0
      // 125: goto 132
      // 128: ldc2_w 4055082992462942783
      // 12b: lload 2
      // 12c: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/O4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: athrow
      // 132: ireturn
      // 133: aload 0
      // 134: aload 0
      // 135: getfield a/O4.p La/by;
      // 138: dconst_0
      // 139: dconst_0
      // 13a: invokevirtual a/by.S (DD)D
      // 13d: d2f
      // 13e: putfield a/O4.Y F
      // 141: aload 0
      // 142: aload 0
      // 143: getfield a/O4.p La/by;
      // 146: dconst_0
      // 147: dconst_0
      // 148: invokevirtual a/by.Y (DD)D
      // 14b: d2f
      // 14c: putfield a/O4.k F
      // 14f: aload 0
      // 150: aload 0
      // 151: getfield a/O4.p La/by;
      // 154: dconst_1
      // 155: dconst_1
      // 156: invokevirtual a/by.S (DD)D
      // 159: d2f
      // 15a: putfield a/O4.K F
      // 15d: aload 0
      // 15e: aload 0
      // 15f: getfield a/O4.p La/by;
      // 162: dconst_1
      // 163: dconst_1
      // 164: invokevirtual a/by.Y (DD)D
      // 167: d2f
      // 168: putfield a/O4.W F
      // 16b: bipush 1
      // 16c: ireturn
      // try (8 -> 15): 16 a/Pl
      // try (11 -> 21): 22 a/Pl
      // try (26 -> 34): 35 a/Pl
      // try (33 -> 49): 50 a/Pl
      // try (39 -> 55): 56 a/Pl
      // try (54 -> 66): 67 a/Pl
      // try (60 -> 72): 73 a/Pl
      // try (92 -> 95): 96 a/Pl
      // try (94 -> 103): 104 a/Pl
      // try (100 -> 114): 115 a/Pl
      // try (108 -> 120): 121 a/Pl
   }

   public float h() {
      return this.Y;
   }

   public float f() {
      return this.k;
   }

   public float L() {
      return this.K;
   }

   public float r() {
      return this.W;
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
         case 0 -> 53;
         case 1 -> 12;
         case 2 -> 51;
         case 3 -> 28;
         case 4 -> 31;
         case 5 -> 1;
         case 6 -> 50;
         case 7 -> 26;
         case 8 -> 10;
         case 9 -> 19;
         case 10 -> 2;
         case 11 -> 36;
         case 12 -> 3;
         case 13 -> 32;
         case 14 -> 5;
         case 15 -> 22;
         case 16 -> 11;
         case 17 -> 49;
         case 18 -> 37;
         case 19 -> 48;
         case 20 -> 21;
         case 21 -> 57;
         case 22 -> 14;
         case 23 -> 45;
         case 24 -> 54;
         case 25 -> 40;
         case 26 -> 42;
         case 27 -> 35;
         case 28 -> 61;
         case 29 -> 13;
         case 30 -> 43;
         case 31 -> 39;
         case 32 -> 59;
         case 33 -> 27;
         case 34 -> 16;
         case 35 -> 55;
         case 36 -> 34;
         case 37 -> 30;
         case 38 -> 41;
         case 39 -> 58;
         case 40 -> 62;
         case 41 -> 47;
         case 42 -> 46;
         case 43 -> 44;
         case 44 -> 17;
         case 45 -> 15;
         case 46 -> 24;
         case 47 -> 20;
         case 48 -> 52;
         case 49 -> 7;
         case 50 -> 33;
         case 51 -> 9;
         case 52 -> 0;
         case 53 -> 25;
         case 54 -> 18;
         case 55 -> 60;
         case 56 -> 8;
         case 57 -> 56;
         case 58 -> 29;
         case 59 -> 23;
         case 60 -> 63;
         case 61 -> 6;
         case 62 -> 38;
         default -> 4;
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
      b[0] = "\u0001\u0012\u0005:";
      b[1] = int.class;
      c[1] = "java/lang/Integer";
      b[2] = "\u001b`d\u0005";
      b[3] = "My\u00036";
      b[4] = "NEgwcpEJv8\u0002~NArb";
      b[5] = "?\u001cHv6\u001c=NE\u0019\u0004 =\u001cZ~%\u001ec\u0017AaJ";
      b[6] = "\u001az:WR8\u001b|lQ-(#:3\u000bP&@bmSQA\u00190>KJ\"AnfJ-";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, O4.class.getClassLoader());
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
            var12 = b(344467429583137L, 0L);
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
            var23 = b(344467429583137L, 0L);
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
            var23 = b(344467429583137L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 241 && var8 != 246 && var8 != 192 && var8 != 210) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 235) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'd') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 241) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 246) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 192) {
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
         throw new RuntimeException("a/O4" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
