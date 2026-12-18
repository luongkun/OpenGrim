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

public class Od extends OB {
   private static final float HG = 16.0F;
   private static final float HY = 2.0F;
   private static final float H7 = -90.0F;
   private static final float He = 360.0F;
   private static final IO Hv = new IO(c1.m, 1.0F);
   public final Mk Hx = new Mk(this, 0.0F, Kw.H);
   public final Mk HB = new Mk(this, 1.0F, Kw.H);
   public final MW<od> H2 = new MW<>(this, od.L, Kw.H);
   private @Nullable Po Hq;
   private @Nullable Is H9;
   private @Nullable Is Hs;
   private float Ho = Float.NaN;
   private @Nullable od HW;
   private static final long ab = odd.UF(MethodHandles.lookup().lookupClass());
   private static final Object[] bb = new Object[7];
   private static final String[] db = new String[7];

   @Override
   protected void l(MQ var1, long var2, Po var4) {
      this.Hq = var4;
      this.H9 = null;
   }

   @Override
   protected void I(float var1, float var2, float var3, float var4) {
      this.I(Math.clamp(16.0F, var1, var2), Math.clamp(16.0F, var3, var4));
   }

   @Override
   protected int W() {
      return 0;
   }

   @Override
   public void A(KN param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Od.ab J
      // 003: ldc2_w 131038620273793
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -6776768697759615183
      // 00b: lload 2
      // 00c: invokedynamic ü (JJ)[I bsm=a/Od.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 0
      // 012: getfield a/Od.Hq La/Po;
      // 015: astore 5
      // 017: astore 4
      // 019: aload 5
      // 01b: ifnonnull 029
      // 01e: return
      // 01f: ldc2_w -6776524120959688574
      // 022: lload 2
      // 023: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/Od.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: athrow
      // 029: aload 0
      // 02a: getfield a/Od.HB La/Mk;
      // 02d: invokevirtual a/Mk.V ()F
      // 030: fconst_0
      // 031: fconst_1
      // 032: invokestatic java/lang/Math.clamp (FFF)F
      // 035: fstore 6
      // 037: aload 4
      // 039: ifnonnull 0f8
      // 03c: aload 0
      // 03d: getfield a/Od.H9 La/Is;
      // 040: ifnull 0ac
      // 043: goto 050
      // 046: ldc2_w -6776524120959688574
      // 049: lload 2
      // 04a: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/Od.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: athrow
      // 050: aload 0
      // 051: aload 4
      // 053: ifnonnull 0f9
      // 056: goto 063
      // 059: ldc2_w -6776524120959688574
      // 05c: lload 2
      // 05d: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/Od.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: athrow
      // 063: getfield a/Od.Ho F
      // 066: fload 6
      // 068: fcmpl
      // 069: ifne 0ac
      // 06c: goto 079
      // 06f: ldc2_w -6776524120959688574
      // 072: lload 2
      // 073: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/Od.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: athrow
      // 079: aload 0
      // 07a: aload 4
      // 07c: ifnonnull 0f9
      // 07f: goto 08c
      // 082: ldc2_w -6776524120959688574
      // 085: lload 2
      // 086: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/Od.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: athrow
      // 08c: getfield a/Od.H2 La/MW;
      // 08f: invokevirtual a/MW.a ()Ljava/lang/Object;
      // 092: checkcast a/od
      // 095: aload 0
      // 096: getfield a/Od.HW La/od;
      // 099: invokevirtual a/od.equals (Ljava/lang/Object;)Z
      // 09c: ifne 106
      // 09f: goto 0ac
      // 0a2: ldc2_w -6776524120959688574
      // 0a5: lload 2
      // 0a6: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/Od.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: athrow
      // 0ac: aload 0
      // 0ad: aload 5
      // 0af: aload 5
      // 0b1: getstatic a/Od.Hv La/IO;
      // 0b4: invokevirtual a/Po.A (La/IO;)La/pD;
      // 0b7: ldc2_w 0.3
      // 0ba: fload 6
      // 0bc: f2d
      // 0bd: dmul
      // 0be: invokeinterface a/pD.c (D)La/pD; 3
      // 0c3: invokevirtual a/Po.q (La/pD;)La/Is;
      // 0c6: putfield a/Od.H9 La/Is;
      // 0c9: aload 0
      // 0ca: aload 5
      // 0cc: aload 0
      // 0cd: getfield a/Od.H2 La/MW;
      // 0d0: invokevirtual a/MW.a ()Ljava/lang/Object;
      // 0d3: checkcast a/od
      // 0d6: fload 6
      // 0d8: f2d
      // 0d9: invokevirtual a/od.k (D)La/od;
      // 0dc: invokestatic a/Km.s (La/od;)La/Wi;
      // 0df: invokevirtual a/Po.q (La/pD;)La/Is;
      // 0e2: putfield a/Od.Hs La/Is;
      // 0e5: aload 0
      // 0e6: fload 6
      // 0e8: putfield a/Od.Ho F
      // 0eb: goto 0f8
      // 0ee: ldc2_w -6776524120959688574
      // 0f1: lload 2
      // 0f2: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/Od.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: athrow
      // 0f8: aload 0
      // 0f9: aload 0
      // 0fa: getfield a/Od.H2 La/MW;
      // 0fd: invokevirtual a/MW.a ()Ljava/lang/Object;
      // 100: checkcast a/od
      // 103: putfield a/Od.HW La/od;
      // 106: ldc 8.0
      // 108: fstore 7
      // 10a: aload 1
      // 10b: fconst_1
      // 10c: invokeinterface a/KN.Z (F)V 2
      // 111: aload 1
      // 112: fload 7
      // 114: fload 7
      // 116: fload 7
      // 118: fconst_2
      // 119: fconst_0
      // 11a: ldc 360.0
      // 11c: aload 0
      // 11d: getfield a/Od.H9 La/Is;
      // 120: invokeinterface a/KN.L (FFFFFFLa/Is;)V 8
      // 125: ldc 360.0
      // 127: fconst_1
      // 128: aload 0
      // 129: getfield a/Od.Hx La/Mk;
      // 12c: invokevirtual a/Mk.V ()F
      // 12f: fconst_0
      // 130: fconst_1
      // 131: invokestatic java/lang/Math.clamp (FFF)F
      // 134: fsub
      // 135: fmul
      // 136: fstore 8
      // 138: fload 8
      // 13a: fconst_1
      // 13b: fcmpl
      // 13c: ifle 178
      // 13f: aload 0
      // 140: getfield a/Od.Hs La/Is;
      // 143: ifnull 178
      // 146: goto 153
      // 149: ldc2_w -6776524120959688574
      // 14c: lload 2
      // 14d: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/Od.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: athrow
      // 153: aload 1
      // 154: fload 7
      // 156: fload 7
      // 158: fload 7
      // 15a: fconst_2
      // 15b: ldc -90.0
      // 15d: fload 8
      // 15f: fsub
      // 160: ldc -90.0
      // 162: aload 0
      // 163: getfield a/Od.Hs La/Is;
      // 166: invokeinterface a/KN.L (FFFFFFLa/Is;)V 8
      // 16b: goto 178
      // 16e: ldc2_w -6776524120959688574
      // 171: lload 2
      // 172: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/Od.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: athrow
      // 178: return
      // try (11 -> 14): 14 a/Pl
      // try (25 -> 30): 31 a/Pl
      // try (27 -> 38): 39 a/Pl
      // try (35 -> 47): 48 a/Pl
      // try (43 -> 55): 56 a/Pl
      // try (52 -> 67): 68 a/Pl
      // try (60 -> 99): 100 a/Pl
      // try (136 -> 143): 144 a/Pl
      // try (140 -> 160): 161 a/Pl
   }

   static {
      c();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (db[var4] != null) {
         return var4;
      }

      Object var5 = bb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 39;
         case 1 -> 33;
         case 2 -> 22;
         case 3 -> 19;
         case 4 -> 56;
         case 5 -> 9;
         case 6 -> 5;
         case 7 -> 29;
         case 8 -> 10;
         case 9 -> 46;
         case 10 -> 20;
         case 11 -> 63;
         case 12 -> 25;
         case 13 -> 23;
         case 14 -> 34;
         case 15 -> 37;
         case 16 -> 53;
         case 17 -> 58;
         case 18 -> 18;
         case 19 -> 15;
         case 20 -> 62;
         case 21 -> 17;
         case 22 -> 12;
         case 23 -> 57;
         case 24 -> 28;
         case 25 -> 8;
         case 26 -> 45;
         case 27 -> 14;
         case 28 -> 47;
         case 29 -> 38;
         case 30 -> 55;
         case 31 -> 26;
         case 32 -> 1;
         case 33 -> 21;
         case 34 -> 13;
         case 35 -> 3;
         case 36 -> 0;
         case 37 -> 31;
         case 38 -> 2;
         case 39 -> 36;
         case 40 -> 24;
         case 41 -> 52;
         case 42 -> 43;
         case 43 -> 16;
         case 44 -> 60;
         case 45 -> 50;
         case 46 -> 41;
         case 47 -> 6;
         case 48 -> 4;
         case 49 -> 30;
         case 50 -> 54;
         case 51 -> 44;
         case 52 -> 49;
         case 53 -> 35;
         case 54 -> 51;
         case 55 -> 42;
         case 56 -> 27;
         case 57 -> 40;
         case 58 -> 48;
         case 59 -> 61;
         case 60 -> 32;
         case 61 -> 7;
         case 62 -> 59;
         default -> 11;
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

      db[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      bb[0] = "\u001cfe)";
      bb[1] = "M_w\u0017";
      bb[2] = "*\u0019-_\b";
      bb[3] = "._";
      bb[4] = "lutA\u0012&gze\u000es(lqaT";
      bb[5] = "y\u0010c\u000bAJ+\u00059\r-\u007f@N4\u000b\u0016\f,\u001a \u0013R4";
      bb[6] = "\u001ew\bjk\u0006Bx\u0017\u0004`~\u001cv\u00054p\u0005\u001dvJm\tGOnG}rFO!\u001e\u0004";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = bb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(db[var4], false, Od.class.getClassLoader());
            bb[var4] = var5;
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
      Object var5 = bb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = db[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            bb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  bb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(326359579437150L, 0L);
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
      Object var5 = bb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = db[var4];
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
            bb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(326359579437150L, 0L);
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
                  bb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(326359579437150L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 197 && var8 != 164 && var8 != 'a' && var8 != 'u') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)bb[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 254) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 252) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)bb[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 197) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 164) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'a') {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Od" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
