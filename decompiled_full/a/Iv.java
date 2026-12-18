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

public class Iv extends IF {
   public final MW<@Nullable CJl> Sf;
   private final lZ Sj;
   private @Nullable Po SJ;
   private static final long ab = odd.LW(MethodHandles.lookup().lookupClass());
   private static final Object[] db = new Object[28];
   private static final String[] eb = new String[28];

   public Iv() {
      long var1 = ab ^ 18856095514750L;
      super();
      this.Sf = new MW<>(this, null, b<"ä">(-3699476967069494611L, var1));
      this.Sj = new lZ(this);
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
      // 00: getstatic a/Iv.ab J
      // 03: ldc2_w 114884628802853
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -6777835015504965453
      // 0b: lload 2
      // 0c: invokedynamic W (JJ)[Ljava/lang/String; bsm=a/Iv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/Iv.Sj La/lZ;
      // 15: aload 0
      // 16: getfield a/Iv.Sf La/MW;
      // 19: ldc2_w -6777662526980478974
      // 1c: lload 2
      // 1d: invokedynamic µ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/Iv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: checkcast a/CJl
      // 25: aload 0
      // 26: getfield a/Iv.SJ La/Po;
      // 29: ldc2_w -6776805970312178324
      // 2c: lload 2
      // 2d: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/Iv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: astore 5
      // 34: astore 4
      // 36: aload 5
      // 38: ifnull c7
      // 3b: aload 0
      // 3c: aload 4
      // 3e: ifnull 77
      // 41: goto 4e
      // 44: ldc2_w -6777730042266089555
      // 47: lload 2
      // 48: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: ldc2_w -6776935822235565352
      // 51: lload 2
      // 52: invokedynamic µ (Ljava/lang/Object;JJ)F bsm=a/Iv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: fconst_0
      // 58: fcmpl
      // 59: ifle c7
      // 5c: goto 69
      // 5f: ldc2_w -6777730042266089555
      // 62: lload 2
      // 63: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: aload 0
      // 6a: goto 77
      // 6d: ldc2_w -6777730042266089555
      // 70: lload 2
      // 71: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: athrow
      // 77: ldc2_w -6777364052892809754
      // 7a: lload 2
      // 7b: invokedynamic µ (Ljava/lang/Object;JJ)F bsm=a/Iv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: fconst_0
      // 81: fcmpl
      // 82: ifle c7
      // 85: aload 1
      // 86: fconst_0
      // 87: fconst_0
      // 88: aload 0
      // 89: ldc2_w -6776935822235565352
      // 8c: lload 2
      // 8d: invokedynamic µ (Ljava/lang/Object;JJ)F bsm=a/Iv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: aload 0
      // 93: ldc2_w -6777364052892809754
      // 96: lload 2
      // 97: invokedynamic µ (Ljava/lang/Object;JJ)F bsm=a/Iv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: aload 0
      // 9d: ldc2_w -6777461305512058218
      // a0: lload 2
      // a1: invokedynamic µ (Ljava/lang/Object;JJ)La/EJ; bsm=a/Iv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: ldc2_w -6777911527788556637
      // a9: lload 2
      // aa: invokedynamic µ (Ljava/lang/Object;JJ)La/G4; bsm=a/Iv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af: aload 5
      // b1: ldc2_w -6777043669317046533
      // b4: lload 2
      // b5: invokedynamic µ (Ljava/lang/Object;FFFFLjava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Iv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ba: goto c7
      // bd: ldc2_w -6777730042266089555
      // c0: lload 2
      // c1: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c6: athrow
      // c7: return
      // try (22 -> 27): 28 a/Pl
      // try (24 -> 38): 39 a/Pl
      // try (32 -> 44): 45 a/Pl
      // try (49 -> 77): 78 a/Pl
   }

   @Override
   protected void l(MQ var1, long var2, Po var4) {
      super.l(var1, var2, var4);
      this.SJ = var4;
   }

   @Override
   protected int W() {
      return 1;
   }

   @Override
   public void i(cJ var1) {
      long var2 = ab ^ 100162896099513L;
      b<"µ">(this.Sj, var1, -5445652811741885746L, var2);
   }

   static {
      f();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (eb[var4] != null) {
         return var4;
      }

      Object var5 = db[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 59;
         case 1 -> 19;
         case 2 -> 2;
         case 3 -> 42;
         case 4 -> 51;
         case 5 -> 21;
         case 6 -> 0;
         case 7 -> 13;
         case 8 -> 41;
         case 9 -> 23;
         case 10 -> 38;
         case 11 -> 63;
         case 12 -> 58;
         case 13 -> 43;
         case 14 -> 61;
         case 15 -> 54;
         case 16 -> 24;
         case 17 -> 44;
         case 18 -> 3;
         case 19 -> 52;
         case 20 -> 17;
         case 21 -> 62;
         case 22 -> 56;
         case 23 -> 28;
         case 24 -> 39;
         case 25 -> 48;
         case 26 -> 25;
         case 27 -> 16;
         case 28 -> 34;
         case 29 -> 50;
         case 30 -> 6;
         case 31 -> 15;
         case 32 -> 10;
         case 33 -> 49;
         case 34 -> 31;
         case 35 -> 46;
         case 36 -> 30;
         case 37 -> 45;
         case 38 -> 1;
         case 39 -> 57;
         case 40 -> 18;
         case 41 -> 22;
         case 42 -> 35;
         case 43 -> 53;
         case 44 -> 14;
         case 45 -> 20;
         case 46 -> 9;
         case 47 -> 5;
         case 48 -> 8;
         case 49 -> 27;
         case 50 -> 33;
         case 51 -> 4;
         case 52 -> 40;
         case 53 -> 7;
         case 54 -> 32;
         case 55 -> 26;
         case 56 -> 37;
         case 57 -> 36;
         case 58 -> 11;
         case 59 -> 55;
         case 60 -> 60;
         case 61 -> 12;
         case 62 -> 47;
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

      eb[var4] = new String(var13);
      return var4;
   }

   private static void f() {
      db[0] = "\u001e\u0016*S";
      db[1] = "Ir, ";
      db[2] = void.class;
      eb[2] = "java/lang/Void";
      db[3] = "\u0010E~\u0010";
      db[4] = float.class;
      eb[4] = "java/lang/Float";
      db[5] = "3GNe";
      db[6] = "=|\u000f\u0003";
      db[7] = "\\*\u0016+";
      db[8] = "kcJ~";
      db[9] = "rVD\b";
      db[10] = "\u0019VwM";
      db[11] = "=\u0012>\b]6H25\u0007Ly5*&\u0000E0]";
      db[12] = "u1\u0002\u0015";
      db[13] = "E\u0003_\u0004\u0015\u0006N\fNKt\bE\u0007J\u0011";
      db[14] = "'w7)o";
      db[15] = "w\u0005jh";
      db[16] = "-\u0019DR";
      db[17] = "Wm8L+@Q{_QEF\u0011jn\u0007y\u000fFp5<|\u000f\u0013!\"Q/GAx_";
      db[18] = "B6a\u0001}U\u0000q8\u0000\u001f\u0011x0r\u0007&\u0005\u0001mc\u0000&j";
      db[19] = "nvL\u000b%\u001b,1\u0015\nG\u007fTv\u0017X.U= _\u0001+$";
      db[20] = "n}Q\u001eGj2v\u001c\n-zQy_\u000fCx,4KPH\u0001";
      db[21] = "\u0006\u0001H@UEPI\u0011E$T:\u0004\u0017\u0011BQ\u0002U\u0015E\u001d,";
      db[22] = "=\u0006>e\f2k\r,<n+\r\\6?\u001c;k\u000b>~\u0017B";
      db[23] = "WH\u0001nF\u000f\u0015\u000fXo$YmH\u0012zHBUD\u00068V0Q\u0005\u001dhV\b]\u0011_v$";
      db[24] = "\u0014QRtv4V\u0016\u000bu\u0014S.WAr-dW\nPu-\u000b";
      db[25] = "0%E?jGqyR`\r'\rzH14\u0012t'Y64}71Udb\u0004j Rd\rG|,\u00002t\u001am+\u0000]7\fayV$j\u001dfy9akEk=\u00010i\u00114@\u0007!i\u0004h D63\u0002\ryIa=\u0000`*\u00013d}";
      db[26] = "z)\r\u001f98|?j\u000bWn;2U\u00052zge\u0012o==<m\u0016\u000bfh{8jQ+c{0\n\u0012<9}U";
      db[27] = "H\u000f\u00020z\u0014^X\u0007i\u0014+\"\u0002\u0019*r\u0005]\u0014N/+";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = db[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(eb[var4], false, Iv.class.getClassLoader());
            db[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = f(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = db[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = eb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            db[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  db[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(965367572555258L, 0L);
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = f(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = db[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = eb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = e(var23, var10, var15, var13, var14);
         if (var26 != null) {
            db[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(965367572555258L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = f(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  db[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(965367572555258L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 227 && var8 != 'H' && var8 != 228 && var8 != 233) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)db[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 181) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'W') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)db[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 227) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'H') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 228) {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Iv" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
