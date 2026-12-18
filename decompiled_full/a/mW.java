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

class mW implements Runnable {
   private @Nullable cV K;
   private @Nullable pD L;
   private float P;
   private boolean k;
   private Gz O;
   final nR this$0;
   private static final long a = odd.iN(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   private mW(nR var1) {
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
      this.O = Gz.G;
   }

   void C(Object[] var1) {
      this.K = (cV)var1[0];
      this.L = (pD)var1[1];
      this.P = (Float)var1[2];
      this.k = (Boolean)var1[3];
      this.O = (Gz)var1[4];
   }

   @Override
   public void run() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/mW.a J
      // 003: ldc2_w 65156259726934
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 56010258634985
      // 00d: lxor
      // 00e: lstore 3
      // 00f: dup2
      // 010: ldc2_w 4679221661617
      // 013: lxor
      // 014: lstore 5
      // 016: pop2
      // 017: ldc2_w 5990293431287725248
      // 01a: lload 1
      // 01b: invokedynamic ü (JJ)[La/AY; bsm=a/mW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: aload 0
      // 021: getfield a/mW.K La/cV;
      // 024: aconst_null
      // 025: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 028: checkcast a/cV
      // 02b: astore 8
      // 02d: astore 7
      // 02f: aload 0
      // 030: getfield a/mW.L La/pD;
      // 033: aconst_null
      // 034: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 037: checkcast a/pD
      // 03a: astore 9
      // 03c: aload 7
      // 03e: ifnonnull 0e0
      // 041: aload 0
      // 042: getfield a/mW.k Z
      // 045: ifne 07d
      // 048: goto 055
      // 04b: ldc2_w 5990109552305369516
      // 04e: lload 1
      // 04f: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/mW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: athrow
      // 055: aload 0
      // 056: aload 7
      // 058: ifnonnull 0f3
      // 05b: goto 068
      // 05e: ldc2_w 5990109552305369516
      // 061: lload 1
      // 062: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/mW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: athrow
      // 068: getfield a/mW.P F
      // 06b: fconst_0
      // 06c: fcmpl
      // 06d: ifle 0e5
      // 070: goto 07d
      // 073: ldc2_w 5990109552305369516
      // 076: lload 1
      // 077: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/mW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: athrow
      // 07d: aload 0
      // 07e: getfield a/mW.this$0 La/nR;
      // 081: getfield a/nR.LC La/aV;
      // 084: aload 8
      // 086: lload 3
      // 087: bipush 1
      // 088: anewarray 4
      // 08b: dup_x2
      // 08c: dup_x2
      // 08d: pop
      // 08e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 091: bipush 0
      // 092: swap
      // 093: aastore
      // 094: invokevirtual a/cV.D ([Ljava/lang/Object;)La/e_;
      // 097: aload 8
      // 099: aload 9
      // 09b: aload 0
      // 09c: getfield a/mW.P F
      // 09f: aload 0
      // 0a0: getfield a/mW.k Z
      // 0a3: lload 5
      // 0a5: dup2_x1
      // 0a6: pop2
      // 0a7: bipush 4
      // 0a8: anewarray 4
      // 0ab: dup_x1
      // 0ac: swap
      // 0ad: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0b0: bipush 3
      // 0b1: swap
      // 0b2: aastore
      // 0b3: dup_x2
      // 0b4: dup_x2
      // 0b5: pop
      // 0b6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b9: bipush 2
      // 0ba: swap
      // 0bb: aastore
      // 0bc: dup_x1
      // 0bd: swap
      // 0be: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0c1: bipush 1
      // 0c2: swap
      // 0c3: aastore
      // 0c4: dup_x1
      // 0c5: swap
      // 0c6: bipush 0
      // 0c7: swap
      // 0c8: aastore
      // 0c9: invokevirtual a/cV.q ([Ljava/lang/Object;)La/Ag;
      // 0cc: aload 0
      // 0cd: getfield a/mW.O La/Gz;
      // 0d0: invokevirtual a/aV.H (La/e_;La/Ag;La/Gz;)V
      // 0d3: goto 0e0
      // 0d6: ldc2_w 5990109552305369516
      // 0d9: lload 1
      // 0da: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/mW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: athrow
      // 0e0: aload 7
      // 0e2: ifnull 115
      // 0e5: aload 0
      // 0e6: goto 0f3
      // 0e9: ldc2_w 5990109552305369516
      // 0ec: lload 1
      // 0ed: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/mW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: athrow
      // 0f3: getfield a/mW.this$0 La/nR;
      // 0f6: getfield a/nR.LC La/aV;
      // 0f9: aload 8
      // 0fb: lload 3
      // 0fc: bipush 1
      // 0fd: anewarray 4
      // 100: dup_x2
      // 101: dup_x2
      // 102: pop
      // 103: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 106: bipush 0
      // 107: swap
      // 108: aastore
      // 109: invokevirtual a/cV.D ([Ljava/lang/Object;)La/e_;
      // 10c: aload 9
      // 10e: aload 0
      // 10f: getfield a/mW.O La/Gz;
      // 112: invokevirtual a/aV.v (La/e_;La/pD;La/Gz;)V
      // 115: return
      // try (30 -> 35): 36 a/Pl
      // try (32 -> 43): 44 a/Pl
      // try (40 -> 52): 53 a/Pl
      // try (48 -> 111): 112 a/Pl
      // try (116 -> 119): 120 a/Pl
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
         case 0 -> 60;
         case 1 -> 57;
         case 2 -> 12;
         case 3 -> 0;
         case 4 -> 26;
         case 5 -> 2;
         case 6 -> 8;
         case 7 -> 24;
         case 8 -> 51;
         case 9 -> 16;
         case 10 -> 25;
         case 11 -> 9;
         case 12 -> 20;
         case 13 -> 52;
         case 14 -> 44;
         case 15 -> 4;
         case 16 -> 13;
         case 17 -> 18;
         case 18 -> 11;
         case 19 -> 45;
         case 20 -> 5;
         case 21 -> 59;
         case 22 -> 27;
         case 23 -> 33;
         case 24 -> 29;
         case 25 -> 47;
         case 26 -> 14;
         case 27 -> 39;
         case 28 -> 31;
         case 29 -> 48;
         case 30 -> 21;
         case 31 -> 35;
         case 32 -> 58;
         case 33 -> 36;
         case 34 -> 28;
         case 35 -> 42;
         case 36 -> 63;
         case 37 -> 19;
         case 38 -> 1;
         case 39 -> 55;
         case 40 -> 56;
         case 41 -> 23;
         case 42 -> 40;
         case 43 -> 61;
         case 44 -> 34;
         case 45 -> 37;
         case 46 -> 49;
         case 47 -> 7;
         case 48 -> 50;
         case 49 -> 22;
         case 50 -> 6;
         case 51 -> 32;
         case 52 -> 10;
         case 53 -> 46;
         case 54 -> 53;
         case 55 -> 30;
         case 56 -> 17;
         case 57 -> 43;
         case 58 -> 62;
         case 59 -> 15;
         case 60 -> 3;
         case 61 -> 38;
         case 62 -> 54;
         default -> 41;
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
      b[0] = "^\u0012I!";
      b[1] = "io\u001b\u0012<q\t";
      b[2] = ">{\u0002j";
      b[3] = "\u000bG\r:";
      b[4] = "\u0014$RU\u0011:\u001f+C\u001ap4\u0014 G@";
      b[5] = "k{xwW\u000e<q~s.\fR9&xW\u00055=?j^ehg-nN\u0002l~?g.";
      b[6] = "\u0006Fl\u0000f'X\u00190j\u000bW\u0019D,\u0003//\u0003O*j";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, mW.class.getClassLoader());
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
            var12 = b(290636512110050L, 0L);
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
            var23 = b(290636512110050L, 0L);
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
            var23 = b(290636512110050L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 228 && var8 != 238 && var8 != 'P' && var8 != 'i') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 194) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 252) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 228) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 238) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'P') {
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
         throw new RuntimeException("a/mW" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
