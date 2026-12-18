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

public class qY extends qW {
   public final MW<od> _N;
   private @Nullable Is _S;
   private @Nullable od _K;
   private static final long ab = odd.FU(MethodHandles.lookup().lookupClass());
   private static final Object[] ib = new Object[24];
   private static final String[] kb = new String[24];

   public qY() {
      long var1 = ab ^ 97716489794272L;
      super();
      this._N = new MW<>(this, d<"µ">(-2906832807004127897L, var1), d<"µ">(-2905298788899573007L, var1));
   }

   @Override
   Is M(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast a/Po
      // 11: astore 4
      // 13: pop
      // 14: ldc2_w -730895590192929033
      // 17: lload 2
      // 18: invokedynamic Ó (JJ)[I bsm=a/qY.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: aload 0
      // 1e: getfield a/qY._N La/MW;
      // 21: ldc2_w -730834830156934046
      // 24: lload 2
      // 25: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/qY.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: checkcast a/od
      // 2d: astore 6
      // 2f: astore 5
      // 31: aload 0
      // 32: getfield a/qY._S La/Is;
      // 35: astore 7
      // 37: aload 7
      // 39: ifnull 6d
      // 3c: aload 6
      // 3e: aload 5
      // 40: ifnonnull 88
      // 43: goto 50
      // 46: ldc2_w -731038145990981439
      // 49: lload 2
      // 4a: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/qY.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: aload 0
      // 51: getfield a/qY._K La/od;
      // 54: ldc2_w -731143887248767920
      // 57: lload 2
      // 58: invokedynamic ë (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/qY.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: ifne c1
      // 60: goto 6d
      // 63: ldc2_w -731038145990981439
      // 66: lload 2
      // 67: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/qY.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: aload 6
      // 6f: ldc2_w 255.0
      // 72: ldc2_w -730969702648827137
      // 75: lload 2
      // 76: invokedynamic ë (Ljava/lang/Object;DJJ)La/od; bsm=a/qY.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: goto 88
      // 7e: ldc2_w -731038145990981439
      // 81: lload 2
      // 82: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/qY.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: athrow
      // 88: astore 8
      // 8a: aload 4
      // 8c: new a/ny
      // 8f: dup
      // 90: aload 8
      // 92: dconst_0
      // 93: ldc2_w -730969702648827137
      // 96: lload 2
      // 97: invokedynamic ë (Ljava/lang/Object;DJJ)La/od; bsm=a/qY.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: aload 8
      // 9e: ldc2_w -730720649221873561
      // a1: lload 2
      // a2: invokedynamic Ó (Ljava/lang/Object;Ljava/lang/Object;JJ)La/MU; bsm=a/qY.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: invokespecial a/ny.<init> (La/N;)V
      // aa: ldc2_w -731087414744035669
      // ad: lload 2
      // ae: invokedynamic ë (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/qY.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: astore 7
      // b5: aload 0
      // b6: aload 7
      // b8: putfield a/qY._S La/Is;
      // bb: aload 0
      // bc: aload 6
      // be: putfield a/qY._K La/od;
      // c1: aload 7
      // c3: areturn
      // try (27 -> 32): 33 a/Pl
      // try (29 -> 43): 44 a/Pl
      // try (37 -> 53): 54 a/Pl
   }

   @Override
   void X(Object[] var1) {
      this._S = null;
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
      if (kb[var4] != null) {
         return var4;
      }

      Object var5 = ib[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 31;
         case 1 -> 37;
         case 2 -> 11;
         case 3 -> 41;
         case 4 -> 33;
         case 5 -> 8;
         case 6 -> 61;
         case 7 -> 62;
         case 8 -> 35;
         case 9 -> 15;
         case 10 -> 47;
         case 11 -> 25;
         case 12 -> 28;
         case 13 -> 38;
         case 14 -> 20;
         case 15 -> 26;
         case 16 -> 5;
         case 17 -> 29;
         case 18 -> 42;
         case 19 -> 32;
         case 20 -> 52;
         case 21 -> 39;
         case 22 -> 22;
         case 23 -> 21;
         case 24 -> 16;
         case 25 -> 44;
         case 26 -> 55;
         case 27 -> 60;
         case 28 -> 18;
         case 29 -> 0;
         case 30 -> 53;
         case 31 -> 58;
         case 32 -> 51;
         case 33 -> 49;
         case 34 -> 59;
         case 35 -> 19;
         case 36 -> 10;
         case 37 -> 13;
         case 38 -> 43;
         case 39 -> 34;
         case 40 -> 46;
         case 41 -> 14;
         case 42 -> 4;
         case 43 -> 7;
         case 44 -> 56;
         case 45 -> 63;
         case 46 -> 2;
         case 47 -> 6;
         case 48 -> 24;
         case 49 -> 1;
         case 50 -> 27;
         case 51 -> 17;
         case 52 -> 30;
         case 53 -> 36;
         case 54 -> 9;
         case 55 -> 54;
         case 56 -> 50;
         case 57 -> 40;
         case 58 -> 3;
         case 59 -> 45;
         case 60 -> 48;
         case 61 -> 12;
         case 62 -> 57;
         default -> 23;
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

      kb[var4] = new String(var13);
      return var4;
   }

   private static void f() {
      ib[0] = "VD\u0016B";
      ib[1] = "\u00185";
      ib[2] = "\u0010\u001bxB";
      ib[3] = "\u001fid2Y|\u0014fu}8r\u001fmq'";
      ib[4] = boolean.class;
      kb[4] = "java/lang/Boolean";
      ib[5] = "FvQ\u0004";
      ib[6] = "\u0005-3\u0005";
      ib[7] = "/\u0015\t\u0007";
      ib[8] = double.class;
      kb[8] = "java/lang/Double";
      ib[9] = "v%\\`";
      ib[10] = "3\u001c3t";
      ib[11] = "[<\tI";
      ib[12] = "\u0010:#\u0001";
      ib[13] = "\b\u000fH`";
      ib[14] = "J\u0015Q\f";
      ib[15] = "v\u0003\u0001eR\u0001r\t\u0013>5`OT\u0011q_[rP\u001bc\u0004";
      ib[16] = "\u000f\u001aKV3i_\u0010[2J\r\fBL\rg|\r\u0002W\u0003\u000b";
      ib[17] = "z\fr]\rA~\u0006`\u0006j\u0019C_uEQ\u001a\u007f\u0010|Z\b|z\fr]\rA~\u0006`\u0006j";
      ib[18] = "gcC\u0013I`!g\u0010\u0011pBY>C\u001d\u001ajd:I\u000fA\r`iS\t\u00170dcARp22a\u0011\u0004\rhb6\u0016c";
      ib[19] = "X$Y(=~\u0007,V'\u0002eh&Ze~4\u000ba\rhz\f";
      ib[20] = "*)\u0001\u001f+E.#\u0013DL\u0015j:\u0016\u00117x)z\u0003\tt\u001bn-\u000e\rLC+5\u0004\u001fp\u0012,)\u001du";
      ib[21] = "'Kv\u0012FRlXpK+{\u0016\n~R\u0013V\u007fAmTJ";
      ib[22] = ")\u0014Z)?Bd\u0002T<D\u0011\u0019]\n2+\u0019\"\bCm{x(WT8%C}\u001e\u000bhD";
      ib[23] = "\u00078\u00017,fQc^ P';<P-i;\u000b{\u0001n-^\u0006:\u0000!`7\u0001cBaP";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = ib[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(kb[var4], false, qY.class.getClassLoader());
            ib[var4] = var5;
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
      Object var5 = ib[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = kb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            ib[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  ib[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(219561185328145L, 0L);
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
      Object var5 = ib[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = kb[var4];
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
            ib[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(219561185328145L, 0L);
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
                  ib[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(219561185328145L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 234 && var8 != 'X' && var8 != 181 && var8 != 253) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)ib[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 235) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 211) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)ib[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 234) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'X') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 181) {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/qY" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
