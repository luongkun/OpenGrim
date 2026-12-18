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
import java.util.function.IntPredicate;

public class WK<K> extends Wn<K> {
   private long[] s;
   private static final long a = odd.Jc(MethodHandles.lookup().lookupClass());
   private static final Object[] i = new Object[8];
   private static final String[] j = new String[8];

   public WK() {
      long var1 = a ^ 114575889004938L;
      long var10001 = var1 ^ 53473159728499L;
      int var3 = (int)((var1 ^ 53473159728499L) >>> 56);
      int var4 = (int)((var1 ^ 53473159728499L) << 8 >>> 32);
      int var5 = (int)(var10001 << 40 >>> 40);
      super((byte)var3, var4, var5);
      this.s = new long[this.c(new Object[0])];
   }

   public boolean s(K var1) {
      long var2 = a ^ 132261248034116L;
      long var4 = var2 ^ 110588690883768L;
      int var6 = c<"Û">(-4433366880735917478L, var2);

      try {
         int var10000 = this.r(new Object[]{var1, var4});
         if (var6 == 0) {
            return (boolean)var10000;
         }

         if (var10000 >= 0) {
            return true;
         }
      } catch (Pl var7) {
         throw c<"Û">(var7, -4433434069265956155L, var2);
      }

      return false;
   }

   public long t(K var1) {
      long var2 = a ^ 80802226544357L;
      long var4 = var2 ^ 94159290801945L;
      int var6 = this.r(new Object[]{var1, var4});

      try {
         if (var6 < 0) {
            return 0L;
         }
      } catch (Pl var7) {
         throw c<"Û">(var7, -5055160825208129180L, var2);
      }

      return this.s[var6];
   }

   public void C(K param1, long param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/WK.a J
      // 03: ldc2_w 229774219828
      // 06: lxor
      // 07: lstore 4
      // 09: lload 4
      // 0b: dup2
      // 0c: ldc2_w 105303737267417
      // 0f: lxor
      // 10: lstore 6
      // 12: dup2
      // 13: ldc2_w 31797396790216
      // 16: lxor
      // 17: lstore 8
      // 19: pop2
      // 1a: ldc2_w 9010009815269356842
      // 1d: lload 4
      // 1f: invokedynamic Û (JJ)I bsm=a/WK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: istore 10
      // 26: iload 10
      // 28: aload 0
      // 29: aload 1
      // 2a: lload 8
      // 2c: bipush 2
      // 2d: anewarray 33
      // 30: dup_x2
      // 31: dup_x2
      // 32: pop
      // 33: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 36: bipush 1
      // 37: swap
      // 38: aastore
      // 39: dup_x1
      // 3a: swap
      // 3b: bipush 0
      // 3c: swap
      // 3d: aastore
      // 3e: invokevirtual a/WK.r ([Ljava/lang/Object;)I
      // 41: istore 11
      // 43: ifeq a6
      // 46: iload 11
      // 48: iflt 6d
      // 4b: goto 59
      // 4e: ldc2_w 9009802121043869109
      // 51: lload 4
      // 53: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/WK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: aload 0
      // 5a: getfield a/WK.s [J
      // 5d: iload 11
      // 5f: lload 2
      // 60: lastore
      // 61: return
      // 62: ldc2_w 9009802121043869109
      // 65: lload 4
      // 67: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/WK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: iload 11
      // 6f: bipush -1
      // 70: ixor
      // 71: istore 11
      // 73: aload 0
      // 74: iload 11
      // 76: aload 1
      // 77: bipush 2
      // 78: anewarray 33
      // 7b: dup_x1
      // 7c: swap
      // 7d: bipush 1
      // 7e: swap
      // 7f: aastore
      // 80: dup_x1
      // 81: swap
      // 82: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 85: bipush 0
      // 86: swap
      // 87: aastore
      // 88: invokevirtual a/WK.s ([Ljava/lang/Object;)V
      // 8b: aload 0
      // 8c: getfield a/WK.s [J
      // 8f: iload 11
      // 91: lload 2
      // 92: lastore
      // 93: aload 0
      // 94: lload 6
      // 96: bipush 1
      // 97: anewarray 33
      // 9a: dup_x2
      // 9b: dup_x2
      // 9c: pop
      // 9d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a0: bipush 0
      // a1: swap
      // a2: aastore
      // a3: invokevirtual a/WK.D ([Ljava/lang/Object;)V
      // a6: return
      // try (38 -> 41): 42 a/Pl
      // try (39 -> 52): 52 a/Pl
   }

   public void E(eh<? super K> var1) {
      long var2 = a ^ 20732532384039L;
      long var4 = var2 ^ 114205005919919L;
      this.X(new Object[]{(IntPredicate)var2x -> var1.L(this.Q(new Object[]{var2x}), this.s[var2x]), var4});
   }

   public void k() {
      long var1 = a ^ 59062659590037L;
      long var3 = var1 ^ 21906139344681L;
      this.m(new Object[]{var3});
   }

   @Override
   void N(Object[] var1) {
      int var2 = (Integer)var1[0];
      int var3 = (Integer)var1[1];
      this.s[var3] = this.s[var2];
   }

   @Override
   void O(Object[] var1) {
   }

   @Override
   void i(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 4
      // 0c: dup
      // 0d: bipush 0
      // 0e: aaload
      // 0f: checkcast java/lang/Integer
      // 12: invokevirtual java/lang/Integer.intValue ()I
      // 15: istore 3
      // 16: dup
      // 17: bipush 1
      // 18: aaload
      // 19: checkcast [I
      // 1c: astore 2
      // 1d: pop
      // 1e: aload 0
      // 1f: getfield a/WK.s [J
      // 22: astore 7
      // 24: ldc2_w 4184652611010135763
      // 27: lload 4
      // 29: invokedynamic Û (JJ)I bsm=a/WK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: aload 0
      // 2f: iload 3
      // 30: newarray 11
      // 32: putfield a/WK.s [J
      // 35: istore 6
      // 37: bipush 0
      // 38: istore 8
      // 3a: iload 8
      // 3c: aload 7
      // 3e: arraylength
      // 3f: if_icmpge 74
      // 42: aload 2
      // 43: iload 8
      // 45: iaload
      // 46: lconst_1
      // 47: lload 4
      // 49: lcmp
      // 4a: ifgt 71
      // 4d: iflt 6c
      // 50: aload 0
      // 51: getfield a/WK.s [J
      // 54: aload 2
      // 55: iload 8
      // 57: iaload
      // 58: aload 7
      // 5a: iload 8
      // 5c: laload
      // 5d: lastore
      // 5e: goto 6c
      // 61: ldc2_w 4184481360144906926
      // 64: lload 4
      // 66: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/WK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: iinc 8 1
      // 6f: iload 6
      // 71: ifeq 3a
      // 74: lload 4
      // 76: lconst_0
      // 77: lcmp
      // 78: ifle 42
      // 7b: return
      // try (36 -> 53): 54 a/Pl
   }

   static {
      b();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      }

      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 25;
         case 1 -> 39;
         case 2 -> 8;
         case 3 -> 42;
         case 4 -> 0;
         case 5 -> 6;
         case 6 -> 16;
         case 7 -> 49;
         case 8 -> 29;
         case 9 -> 11;
         case 10 -> 4;
         case 11 -> 43;
         case 12 -> 1;
         case 13 -> 48;
         case 14 -> 10;
         case 15 -> 15;
         case 16 -> 35;
         case 17 -> 52;
         case 18 -> 3;
         case 19 -> 50;
         case 20 -> 19;
         case 21 -> 54;
         case 22 -> 62;
         case 23 -> 38;
         case 24 -> 60;
         case 25 -> 32;
         case 26 -> 14;
         case 27 -> 13;
         case 28 -> 40;
         case 29 -> 21;
         case 30 -> 22;
         case 31 -> 58;
         case 32 -> 31;
         case 33 -> 27;
         case 34 -> 2;
         case 35 -> 36;
         case 36 -> 5;
         case 37 -> 23;
         case 38 -> 57;
         case 39 -> 46;
         case 40 -> 63;
         case 41 -> 51;
         case 42 -> 9;
         case 43 -> 56;
         case 44 -> 41;
         case 45 -> 55;
         case 46 -> 12;
         case 47 -> 30;
         case 48 -> 59;
         case 49 -> 45;
         case 50 -> 61;
         case 51 -> 17;
         case 52 -> 26;
         case 53 -> 18;
         case 54 -> 33;
         case 55 -> 34;
         case 56 -> 20;
         case 57 -> 7;
         case 58 -> 53;
         case 59 -> 44;
         case 60 -> 28;
         case 61 -> 37;
         case 62 -> 47;
         default -> 24;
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

      j[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      i[0] = "e3\u001d4";
      i[1] = "&\u0015\u0015b";
      i[2] = "@\u001a\u001d2";
      i[3] = int.class;
      j[3] = "java/lang/Integer";
      i[4] = "\b\u0016Soh_\u0003\u0019B \tQ\b\u0012Fz";
      i[5] = "UP6W\n\u001fTE=m\u000f\"\u000fE.\u0017]\u001d\\EaPf\u001b\\P+VYH\\\u001flm";
      i[6] = "\b\u0016%';s\u000f\b4e\u0003p1Lw!<(J\u0014%e?\u0015";
      i[7] = "\tJ\u0005,XA\u000eT\u0014n`Z0\u0010W*_\u001aKH\u0005n\\'";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4], false, WK.class.getClassLoader());
            i[var4] = var5;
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            i[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  i[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(311782256651075L, 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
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
            i[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(311782256651075L, 0L);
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
                  i[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(311782256651075L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 254 && var8 != 242 && var8 != 'E' && var8 != 's') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 162) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 219) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 254) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 242) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'E') {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/WK" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
