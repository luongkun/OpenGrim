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

public enum Ea {
   private static final long a = odd.dr(MethodHandles.lookup().lookupClass());
   private static final Object[] c = new Object[7];
   private static final String[] d = new String[7];

   public static pD f(pD var0) {
      return Km.D(var0);
   }

   public static pD L(od var0, od var1) {
      return Km.N(var0, var1);
   }

   public static pD i(od var0, od var1) {
      return Km.j(var0, var1);
   }

   public static pD w(od var0, od var1) {
      return Km.P(var0, var1);
   }

   public static pD L(od var0, od var1, od var2, od var3) {
      return Km.C(var0, var1, var2, var3);
   }

   public static pD a(od var0, od var1) {
      return Km.G(var0, var1);
   }

   public static pD I(od[] var0, float[] var1) {
      return Km.P(var0, var1);
   }

   public static pD j(double var0, od[] var2, float[] var3) {
      return Km.g(var0, var2, var3);
   }

   public static pD M(double var0, od... var2) {
      return Km.H(var0, var2);
   }

   public static pD H(od[] var0, float[] var1) {
      return Km.Q(var0, var1);
   }

   public static pD Z(od[] var0, float[] var1) {
      return Km.d(var0, var1);
   }

   public static pD k(od[] var0, float[] var1) {
      return Km.p(var0, var1);
   }

   public static MU B(dK param0, double param1, od[] param3, float[] param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Ea.a J
      // 03: ldc2_w 87151045494187
      // 06: lxor
      // 07: lstore 5
      // 09: ldc2_w -4115701464793835143
      // 0c: lload 5
      // 0e: invokedynamic Y (JJ)[La/AY; bsm=a/Ea.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 7
      // 15: getstatic a/tX.T [I
      // 18: aload 0
      // 19: invokevirtual a/dK.ordinal ()I
      // 1c: iaload
      // 1d: tableswitch 31 1 4 52 62 71 80
      // 3c: new java/lang/MatchException
      // 3f: dup
      // 40: aconst_null
      // 41: aconst_null
      // 42: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 45: athrow
      // 46: ldc2_w -4115480194304458140
      // 49: lload 5
      // 4b: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Ea.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: dload 1
      // 52: aload 3
      // 53: aload 4
      // 55: invokestatic a/Ea.j (D[La/od;[F)La/pD;
      // 58: goto 73
      // 5b: aload 3
      // 5c: aload 4
      // 5e: invokestatic a/Ea.H ([La/od;[F)La/pD;
      // 61: goto 73
      // 64: aload 3
      // 65: aload 4
      // 67: invokestatic a/Ea.Z ([La/od;[F)La/pD;
      // 6a: goto 73
      // 6d: aload 3
      // 6e: aload 4
      // 70: invokestatic a/Ea.k ([La/od;[F)La/pD;
      // 73: checkcast a/MU
      // 76: astore 8
      // 78: aload 0
      // 79: getstatic a/dK.o La/dK;
      // 7c: if_acmpeq a6
      // 7f: dload 1
      // 80: aload 7
      // 82: ifnull b6
      // 85: goto 93
      // 88: ldc2_w -4115480194304458140
      // 8b: lload 5
      // 8d: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Ea.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: athrow
      // 93: dconst_0
      // 94: dcmpl
      // 95: ifne b4
      // 98: goto a6
      // 9b: ldc2_w -4115480194304458140
      // 9e: lload 5
      // a0: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Ea.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: athrow
      // a6: aload 8
      // a8: areturn
      // a9: ldc2_w -4115480194304458140
      // ac: lload 5
      // ae: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Ea.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: athrow
      // b4: dload 1
      // b5: dneg
      // b6: invokestatic a/Gz.m (D)La/Gz;
      // b9: aload 8
      // bb: invokevirtual a/MU.pg ()La/Gz;
      // be: invokevirtual a/Gz.m ()La/Gz;
      // c1: invokevirtual a/Gz.H (La/Gz;)La/Gz;
      // c4: astore 9
      // c6: new a/MU
      // c9: dup
      // ca: aload 8
      // cc: invokevirtual a/MU.properties ()La/m;
      // cf: aload 8
      // d1: invokevirtual a/MU.bV ()La/dK;
      // d4: aload 8
      // d6: invokevirtual a/MU.m_ ()Ljava/util/List;
      // d9: aload 9
      // db: invokevirtual a/Gz.m ()La/Gz;
      // de: invokespecial a/MU.<init> (La/m;La/dK;Ljava/util/List;La/Gz;)V
      // e1: areturn
      // try (8 -> 19): 19 java/lang/MatchException
      // try (41 -> 47): 48 java/lang/MatchException
      // try (44 -> 55): 56 java/lang/MatchException
      // try (52 -> 62): 62 java/lang/MatchException
   }

   public static MU I(MU var0) {
      long var1 = a ^ 826930421617L;
      int var4 = var0.m_().size();
      od[] var5 = new od[var4];
      AY[] var10000 = a<"Y">(-2578213131015191645L, var1);
      float[] var6 = new float[var4];
      int var7 = 0;
      AY[] var3 = var10000;

      while (true) {
         if (var7 < var4) {
            try {
               var10 = var5;
               if (var3 == null) {
                  break;
               }

               var5[var7] = var0.m_().get(var7).Zy();
               var6[var7] = (float)var0.m_().get(var7).VP();
               var7++;
               if (var3 != null) {
                  continue;
               }
            } catch (MatchException var8) {
               throw a<"Y">(var8, -2578118292448421698L, var1);
            }
         }

         var10 = var5;
         break;
      }

      MU var9 = Km.P(var10, var6);
      return new MU(var0.properties(), var9.bV(), var9.m_(), var9.pg());
   }

   public static pD j(dK var0, od[] var1, float[] var2, Gz var3) {
      return Km.b(var0, var1, var2, var3);
   }

   static pD n(Object[] var0) {
      return Km.X((od)var0[0], (Double)var0[1], (Double)var0[2], (Double)var0[3]);
   }

   static pD w(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 4
      // 03: aaload
      // 04: checkcast java/lang/Float
      // 07: invokevirtual java/lang/Float.floatValue ()F
      // 0a: fstore 1
      // 0b: dup
      // 0c: bipush 2
      // 0d: aaload
      // 0e: checkcast java/lang/Float
      // 11: invokevirtual java/lang/Float.floatValue ()F
      // 14: fstore 3
      // 15: dup
      // 16: bipush 6
      // 18: aaload
      // 19: checkcast java/lang/Float
      // 1c: invokevirtual java/lang/Float.floatValue ()F
      // 1f: fstore 2
      // 20: dup
      // 21: bipush 3
      // 22: aaload
      // 23: checkcast java/lang/Long
      // 26: invokevirtual java/lang/Long.longValue ()J
      // 29: lstore 5
      // 2b: dup
      // 2c: bipush 5
      // 2d: aaload
      // 2e: checkcast java/lang/Float
      // 31: invokevirtual java/lang/Float.floatValue ()F
      // 34: fstore 7
      // 36: pop
      // 37: getstatic a/Ea.a J
      // 3a: lload 5
      // 3c: lxor
      // 3d: lstore 5
      // 3f: ldc2_w -4601526200419573825
      // 42: lload 5
      // 44: invokedynamic Y (JJ)[La/AY; bsm=a/Ea.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: fload 7
      // 4b: fload 3
      // 4c: fsub
      // 4d: f2d
      // 4e: dstore 10
      // 50: astore 9
      // 52: fload 2
      // 53: fload 1
      // 54: fsub
      // 55: f2d
      // 56: dstore 12
      // 58: dload 10
      // 5a: invokestatic java/lang/Math.abs (D)D
      // 5d: aload 9
      // 5f: ifnull 8a
      // 62: ldc2_w 1.0E-9
      // 65: dcmpg
      // 66: ifle a4
      // 69: goto 77
      // 6c: ldc2_w -4601289520725506910
      // 6f: lload 5
      // 71: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Ea.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: athrow
      // 77: dload 12
      // 79: invokestatic java/lang/Math.abs (D)D
      // 7c: goto 8a
      // 7f: ldc2_w -4601289520725506910
      // 82: lload 5
      // 84: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Ea.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: athrow
      // 8a: aload 9
      // 8c: ifnull be
      // 8f: ldc2_w 1.0E-9
      // 92: dcmpg
      // 93: ifgt ae
      // 96: goto a4
      // 99: ldc2_w -4601289520725506910
      // 9c: lload 5
      // 9e: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Ea.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: athrow
      // a4: invokestatic a/C0s.e ()La/C0s;
      // a7: astore 14
      // a9: aload 9
      // ab: ifnonnull e2
      // ae: fload 3
      // af: f2d
      // b0: goto be
      // b3: ldc2_w -4601289520725506910
      // b6: lload 5
      // b8: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Ea.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd: athrow
      // be: fload 1
      // bf: f2d
      // c0: invokestatic a/Gz.Z (DD)La/Gz;
      // c3: dload 10
      // c5: dload 12
      // c7: invokestatic a/Gz.J (DD)La/Gz;
      // ca: invokevirtual a/Gz.H (La/Gz;)La/Gz;
      // cd: astore 15
      // cf: new a/C0s
      // d2: dup
      // d3: getstatic a/pM.C La/pM;
      // d6: aload 15
      // d8: invokevirtual a/Gz.m ()La/Gz;
      // db: dconst_0
      // dc: dconst_1
      // dd: invokespecial a/C0s.<init> (La/pM;La/Gz;DD)V
      // e0: astore 14
      // e2: new a/CPb
      // e5: dup
      // e6: aload 0
      // e7: bipush 0
      // e8: aaload
      // e9: checkcast a/yR
      // ec: aload 14
      // ee: getstatic a/T3.q La/T3;
      // f1: aload 0
      // f2: bipush 1
      // f3: aaload
      // f4: checkcast a/pD
      // f7: invokestatic a/N.H (La/pD;)La/N;
      // fa: invokespecial a/CPb.<init> (La/yR;La/C0s;La/T3;La/N;)V
      // fd: areturn
      // try (50 -> 57): 58 java/lang/MatchException
      // try (54 -> 64): 65 java/lang/MatchException
      // try (69 -> 74): 75 java/lang/MatchException
      // try (81 -> 85): 86 java/lang/MatchException
   }

   static {
      a();
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 51;
         case 1 -> 58;
         case 2 -> 61;
         case 3 -> 43;
         case 4 -> 1;
         case 5 -> 37;
         case 6 -> 44;
         case 7 -> 19;
         case 8 -> 45;
         case 9 -> 35;
         case 10 -> 4;
         case 11 -> 41;
         case 12 -> 17;
         case 13 -> 63;
         case 14 -> 10;
         case 15 -> 9;
         case 16 -> 38;
         case 17 -> 16;
         case 18 -> 12;
         case 19 -> 54;
         case 20 -> 13;
         case 21 -> 18;
         case 22 -> 27;
         case 23 -> 39;
         case 24 -> 47;
         case 25 -> 55;
         case 26 -> 14;
         case 27 -> 33;
         case 28 -> 30;
         case 29 -> 24;
         case 30 -> 62;
         case 31 -> 59;
         case 32 -> 40;
         case 33 -> 26;
         case 34 -> 34;
         case 35 -> 60;
         case 36 -> 8;
         case 37 -> 42;
         case 38 -> 6;
         case 39 -> 53;
         case 40 -> 20;
         case 41 -> 52;
         case 42 -> 36;
         case 43 -> 2;
         case 44 -> 31;
         case 45 -> 23;
         case 46 -> 15;
         case 47 -> 49;
         case 48 -> 29;
         case 49 -> 11;
         case 50 -> 57;
         case 51 -> 50;
         case 52 -> 0;
         case 53 -> 48;
         case 54 -> 7;
         case 55 -> 32;
         case 56 -> 3;
         case 57 -> 46;
         case 58 -> 22;
         case 59 -> 56;
         case 60 -> 28;
         case 61 -> 21;
         case 62 -> 25;
         default -> 5;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      c[0] = "<+\bV";
      c[1] = "Z BL)e:";
      c[2] = "\u001e\"]|";
      c[3] = "\u001b2\u0018lMA\u0010=\t#.L\u00050\u0006H\u001bN\u0014#\u001ad\fC";
      c[4] = "(\u001fNJ\b\u007f#\u0010_\u0005iq(\u001b[_";
      c[5] = "Iiwf~\u0017\u0017o/^JkO)ha=\u0014\u0012-j'\u0000";
      c[6] = "t\u001d\u0017/b\u0016#\u0011Vm\t\u001eMU\u0006)3M5P\u0015(rww\u0000\u0010j3\u000fr\u0013\u0011+\t";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, Ea.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(350024670975900L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(350024670975900L, 0L);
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
                  c[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(350024670975900L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 201 && var8 != 224 && var8 != 225 && var8 != 'Q') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'D') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'Y') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 201) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 224) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 225) {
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
         throw new RuntimeException("a/Ea" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
