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

public class W9<K> extends Wn<K> {
   private int[] n;
   private static final long a = odd.Ic(MethodHandles.lookup().lookupClass());
   private static final Object[] i = new Object[7];
   private static final String[] j = new String[7];

   public W9() {
      long var1 = a ^ 79740417489342L;
      long var10001 = var1 ^ 28042324617655L;
      int var3 = (int)((var1 ^ 28042324617655L) >>> 56);
      int var4 = (int)((var1 ^ 28042324617655L) << 8 >>> 32);
      int var5 = (int)(var10001 << 40 >>> 40);
      super((byte)var3, var4, var5);
      this.n = new int[this.c(new Object[0])];
   }

   public int S(K var1) {
      long var2 = a ^ 7785669806715L;
      long var4 = var2 ^ 20183143182199L;
      int var10000 = c<"ä">(5311492121433668362L, var2);
      int var7 = this.r(new Object[]{var1, var4});
      int var6 = var10000;

      try {
         if (var6 != 0) {
            return var7;
         }

         if (var7 < 0) {
            return 0;
         }
      } catch (Pl var8) {
         throw c<"ä">(var8, 5311706096283128664L, var2);
      }

      return this.n[var7];
   }

   public int S(K var1, int var2) {
      long var3 = a ^ 18885024457173L;
      long var5 = var3 ^ 78393814920136L;
      long var7 = var3 ^ 4823184147673L;
      int var9 = c<"ä">(-6766619094592581468L, var3);
      int var10000 = var9;
      int var10 = this.r(new Object[]{var1, var7});

      label27: {
         try {
            if (var10000 != 0) {
               return 0;
            }

            if (var10 >= 0) {
               break label27;
            }
         } catch (Pl var12) {
            throw c<"ä">(var12, -6766395979219175178L, var3);
         }

         var10 = ~var10;
         this.s(new Object[]{var10, var1});
         this.n[var10] = var2;
         this.D(new Object[]{var5});
         return 0;
      }

      int var11 = this.n[var10];
      this.n[var10] = var2;
      return var11;
   }

   public void r(K param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/W9.a J
      // 03: ldc2_w 114605354492916
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 68559944329705
      // 0d: lxor
      // 0e: lstore 5
      // 10: dup2
      // 11: ldc2_w 137938720556792
      // 14: lxor
      // 15: lstore 7
      // 17: pop2
      // 18: ldc2_w -6901385042422787451
      // 1b: lload 3
      // 1c: invokedynamic ä (JJ)I bsm=a/W9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: istore 9
      // 23: iload 9
      // 25: aload 0
      // 26: aload 1
      // 27: lload 7
      // 29: bipush 2
      // 2a: anewarray 35
      // 2d: dup_x2
      // 2e: dup_x2
      // 2f: pop
      // 30: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 33: bipush 1
      // 34: swap
      // 35: aastore
      // 36: dup_x1
      // 37: swap
      // 38: bipush 0
      // 39: swap
      // 3a: aastore
      // 3b: invokevirtual a/W9.r ([Ljava/lang/Object;)I
      // 3e: istore 10
      // 40: ifne a4
      // 43: iload 10
      // 45: iflt 6b
      // 48: goto 55
      // 4b: ldc2_w -6901318230562866473
      // 4e: lload 3
      // 4f: invokedynamic ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/W9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: aload 0
      // 56: getfield a/W9.n [I
      // 59: iload 10
      // 5b: dup2
      // 5c: iaload
      // 5d: iload 2
      // 5e: iadd
      // 5f: iastore
      // 60: return
      // 61: ldc2_w -6901318230562866473
      // 64: lload 3
      // 65: invokedynamic ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/W9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: athrow
      // 6b: iload 10
      // 6d: bipush -1
      // 6e: ixor
      // 6f: istore 10
      // 71: aload 0
      // 72: iload 10
      // 74: aload 1
      // 75: bipush 2
      // 76: anewarray 35
      // 79: dup_x1
      // 7a: swap
      // 7b: bipush 1
      // 7c: swap
      // 7d: aastore
      // 7e: dup_x1
      // 7f: swap
      // 80: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 83: bipush 0
      // 84: swap
      // 85: aastore
      // 86: invokevirtual a/W9.s ([Ljava/lang/Object;)V
      // 89: aload 0
      // 8a: getfield a/W9.n [I
      // 8d: iload 10
      // 8f: iload 2
      // 90: iastore
      // 91: aload 0
      // 92: lload 5
      // 94: bipush 1
      // 95: anewarray 35
      // 98: dup_x2
      // 99: dup_x2
      // 9a: pop
      // 9b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9e: bipush 0
      // 9f: swap
      // a0: aastore
      // a1: invokevirtual a/W9.D ([Ljava/lang/Object;)V
      // a4: return
      // try (38 -> 41): 42 a/Pl
      // try (39 -> 55): 55 a/Pl
   }

   public void N(pZ<? super K> var1) {
      long var2 = a ^ 105528377944855L;
      long var4 = var2 ^ 38957812897903L;
      this.X(new Object[]{(IntPredicate)var2x -> var1.x(this.Q(new Object[]{var2x}), this.n[var2x]), var4});
   }

   public void R(ch<? super K> var1) {
      long var2 = a ^ 130890058037724L;
      long var4 = var2 ^ 78942178723185L;
      int var10000 = c<"ä">(-427483597156759379L, var2);
      Object[] var10005 = new Object[]{null, -1};
      var10005[0] = var4;
      int var7 = this.U(var10005);
      int var6 = var10000;

      while (var7 >= 0) {
         var1.u(this.Q(new Object[]{var7}), this.n[var7]);
         var10005 = new Object[]{null, var7};
         var10005[0] = var4;
         var7 = this.U(var10005);
         if (var6 != 0) {
            break;
         }
      }
   }

   public void M() {
      long var1 = a ^ 75399377653924L;
      long var3 = var1 ^ 118031379823848L;
      this.m(new Object[]{var3});
   }

   @Override
   void N(Object[] var1) {
      int var3 = (Integer)var1[0];
      int var2 = (Integer)var1[1];
      this.n[var2] = this.n[var3];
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
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast [I
      // 07: astore 2
      // 08: dup
      // 09: bipush 0
      // 0a: aaload
      // 0b: checkcast java/lang/Integer
      // 0e: invokevirtual java/lang/Integer.intValue ()I
      // 11: istore 5
      // 13: dup
      // 14: bipush 2
      // 15: aaload
      // 16: checkcast java/lang/Long
      // 19: invokevirtual java/lang/Long.longValue ()J
      // 1c: lstore 3
      // 1d: pop
      // 1e: aload 0
      // 1f: getfield a/W9.n [I
      // 22: astore 7
      // 24: ldc2_w 4184485800140310702
      // 27: lload 3
      // 28: invokedynamic ä (JJ)I bsm=a/W9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: aload 0
      // 2e: iload 5
      // 30: newarray 10
      // 32: putfield a/W9.n [I
      // 35: bipush 0
      // 36: istore 8
      // 38: istore 6
      // 3a: iload 8
      // 3c: aload 7
      // 3e: arraylength
      // 3f: if_icmpge 8a
      // 42: aload 2
      // 43: iload 6
      // 45: lconst_1
      // 46: lload 3
      // 47: lcmp
      // 48: ifge 7c
      // 4b: ifne 78
      // 4e: iload 8
      // 50: iaload
      // 51: lload 3
      // 52: lconst_1
      // 53: lcmp
      // 54: ifle 87
      // 57: iflt 82
      // 5a: goto 67
      // 5d: ldc2_w 4184559655985012988
      // 60: lload 3
      // 61: invokedynamic ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/W9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: aload 0
      // 68: getfield a/W9.n [I
      // 6b: goto 78
      // 6e: ldc2_w 4184559655985012988
      // 71: lload 3
      // 72: invokedynamic ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/W9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: aload 2
      // 79: iload 8
      // 7b: iaload
      // 7c: aload 7
      // 7e: iload 8
      // 80: iaload
      // 81: iastore
      // 82: iinc 8 1
      // 85: iload 6
      // 87: ifeq 3a
      // 8a: lload 3
      // 8b: lconst_1
      // 8c: lcmp
      // 8d: iflt 42
      // 90: return
      // try (36 -> 50): 51 a/Pl
      // try (43 -> 57): 58 a/Pl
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
         case 0 -> 49;
         case 1 -> 47;
         case 2 -> 31;
         case 3 -> 25;
         case 4 -> 3;
         case 5 -> 16;
         case 6 -> 37;
         case 7 -> 21;
         case 8 -> 36;
         case 9 -> 17;
         case 10 -> 15;
         case 11 -> 1;
         case 12 -> 39;
         case 13 -> 24;
         case 14 -> 33;
         case 15 -> 10;
         case 16 -> 38;
         case 17 -> 42;
         case 18 -> 9;
         case 19 -> 53;
         case 20 -> 2;
         case 21 -> 14;
         case 22 -> 54;
         case 23 -> 22;
         case 24 -> 45;
         case 25 -> 55;
         case 26 -> 50;
         case 27 -> 19;
         case 28 -> 59;
         case 29 -> 56;
         case 30 -> 43;
         case 31 -> 34;
         case 32 -> 28;
         case 33 -> 27;
         case 34 -> 26;
         case 35 -> 8;
         case 36 -> 62;
         case 37 -> 51;
         case 38 -> 44;
         case 39 -> 30;
         case 40 -> 0;
         case 41 -> 6;
         case 42 -> 58;
         case 43 -> 35;
         case 44 -> 13;
         case 45 -> 63;
         case 46 -> 57;
         case 47 -> 60;
         case 48 -> 12;
         case 49 -> 48;
         case 50 -> 18;
         case 51 -> 32;
         case 52 -> 40;
         case 53 -> 52;
         case 54 -> 20;
         case 55 -> 11;
         case 56 -> 61;
         case 57 -> 5;
         case 58 -> 46;
         case 59 -> 41;
         case 60 -> 23;
         case 61 -> 4;
         case 62 -> 29;
         default -> 7;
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
      i[0] = "^\u0013P&";
      i[1] = "MRL\u0011";
      i[2] = "G:n;";
      i[3] = int.class;
      j[3] = "java/lang/Integer";
      i[4] = "\u000e\u001cS\u000e\u0003s\u0005\u0013BAb}\u000e\u0018F\u001b";
      i[5] = "sw\u000b!a\u0017q}Qg_ZJ\"Yg3Z %_>''";
      i[6] = "=\u0000k\u000e`6?G&7hK#IoU\u007f;7\t)7y:bZ(Gmz$8";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4], false, W9.class.getClassLoader());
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
            var12 = f(329410144083502L, 0L);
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
            var23 = f(329410144083502L, 0L);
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
            var23 = f(329410144083502L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'R' && var8 != 216 && var8 != 'M' && var8 != 197) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'p') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 228) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'R') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 216) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'M') {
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
         throw new RuntimeException("a/W9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
