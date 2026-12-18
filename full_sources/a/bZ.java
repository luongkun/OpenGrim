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

public class bZ extends bP<ri, Integer, bZ> {
   private static int Q;
   private static final long a = odd.rD(MethodHandles.lookup().lookupClass());
   private static final Object[] k = new Object[14];
   private static final String[] n = new String[14];

   public bZ(N9 var1) {
      super(var1, 0);
   }

   public bZ(xr var1, N9 var2) {
      super(var1, var2, 0);
   }

   public int X() {
      return this.f();
   }

   public void Z(int var1) {
      this.A(var1);
   }

   public <T extends bZ> T u(int var1) {
      this.A(var1);
      return (T)this;
   }

   public boolean U(ri param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bZ.a J
      // 03: ldc2_w 32663923488455
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -5864620235791527759
      // 0b: lload 2
      // 0c: invokedynamic ß (JJ)I bsm=a/bZ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 0
      // 14: invokevirtual a/bZ.f ()Ljava/lang/Object;
      // 17: checkcast java/lang/Integer
      // 1a: invokevirtual java/lang/Integer.intValue ()I
      // 1d: iload 4
      // 1f: ifne 45
      // 22: aload 0
      // 23: aload 1
      // 24: invokevirtual a/bZ.N (La/rK;)I
      // 27: if_icmpne 48
      // 2a: goto 37
      // 2d: ldc2_w -5864414595003196504
      // 30: lload 2
      // 31: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/bZ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: bipush 1
      // 38: goto 45
      // 3b: ldc2_w -5864414595003196504
      // 3e: lload 2
      // 3f: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/bZ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: goto 49
      // 48: bipush 0
      // 49: iload 4
      // 4b: ifeq 7f
      // 4e: ldc2_w -5864482317640484402
      // 51: lload 2
      // 52: invokedynamic ß (JJ)Z bsm=a/bZ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: ifeq 75
      // 5a: goto 67
      // 5d: ldc2_w -5864414595003196504
      // 60: lload 2
      // 61: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/bZ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: bipush 0
      // 68: goto 76
      // 6b: ldc2_w -5864414595003196504
      // 6e: lload 2
      // 6f: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/bZ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: athrow
      // 75: bipush 1
      // 76: ldc2_w -5864720684459005598
      // 79: lload 2
      // 7a: invokedynamic ß (ZJJ)V bsm=a/bZ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: ireturn
      // try (8 -> 18): 19 a/Pl
      // try (14 -> 24): 25 a/Pl
      // try (31 -> 37): 38 a/Pl
      // try (33 -> 44): 44 a/Pl
   }

   public boolean L(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bZ.a J
      // 03: ldc2_w 78196958003357
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 6397068997698643691
      // 0b: lload 2
      // 0c: invokedynamic ß (JJ)I bsm=a/bZ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 0
      // 14: invokevirtual a/bZ.f ()Ljava/lang/Object;
      // 17: checkcast java/lang/Integer
      // 1a: invokevirtual java/lang/Integer.intValue ()I
      // 1d: iload 4
      // 1f: ifne 41
      // 22: iload 1
      // 23: if_icmpne 44
      // 26: goto 33
      // 29: ldc2_w 6397138234750414322
      // 2c: lload 2
      // 2d: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/bZ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: bipush 1
      // 34: goto 41
      // 37: ldc2_w 6397138234750414322
      // 3a: lload 2
      // 3b: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/bZ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: goto 45
      // 44: bipush 0
      // 45: ldc2_w 6396763322001607197
      // 48: lload 2
      // 49: invokedynamic ß (JJ)Z bsm=a/bZ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: ifne 6c
      // 51: iinc 4 1
      // 54: iload 4
      // 56: ldc2_w 6396933200451747234
      // 59: lload 2
      // 5a: invokedynamic ß (IJJ)V bsm=a/bZ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: goto 6c
      // 62: ldc2_w 6397138234750414322
      // 65: lload 2
      // 66: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/bZ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: ireturn
      // try (8 -> 16): 17 a/Pl
      // try (14 -> 22): 23 a/Pl
      // try (29 -> 38): 39 a/Pl
   }

   public ri f() {
      return this.s().get(this.f());
   }

   public int[] S() {
      return this.f().S();
   }

   protected Integer l(Integer param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bZ.a J
      // 03: ldc2_w 50207167324595
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 8784533771378614031
      // 0b: lload 2
      // 0c: invokedynamic ß (JJ)I bsm=a/bZ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 1
      // 14: iload 4
      // 16: ifeq a6
      // 19: invokevirtual java/lang/Integer.intValue ()I
      // 1c: iflt a5
      // 1f: goto 2c
      // 22: ldc2_w 8784651383361375452
      // 25: lload 2
      // 26: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/bZ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: aload 1
      // 2d: iload 4
      // 2f: ifeq a6
      // 32: goto 3f
      // 35: ldc2_w 8784651383361375452
      // 38: lload 2
      // 39: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/bZ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: invokevirtual java/lang/Integer.intValue ()I
      // 42: aload 0
      // 43: invokevirtual a/bZ.s ()Ljava/util/List;
      // 46: invokeinterface java/util/List.size ()I 1
      // 4b: if_icmpge a5
      // 4e: goto 5b
      // 51: ldc2_w 8784651383361375452
      // 54: lload 2
      // 55: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/bZ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: aload 0
      // 5c: invokevirtual a/bZ.s ()Ljava/util/List;
      // 5f: aload 1
      // 60: invokevirtual java/lang/Integer.intValue ()I
      // 63: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 68: iload 4
      // 6a: ifeq a1
      // 6d: goto 7a
      // 70: ldc2_w 8784651383361375452
      // 73: lload 2
      // 74: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/bZ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: athrow
      // 7a: checkcast a/ri
      // 7d: invokevirtual a/ri.F ()Z
      // 80: ifne a5
      // 83: goto 90
      // 86: ldc2_w 8784651383361375452
      // 89: lload 2
      // 8a: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/bZ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: athrow
      // 90: aload 0
      // 91: invokevirtual a/bZ.f ()Ljava/lang/Object;
      // 94: goto a1
      // 97: ldc2_w 8784651383361375452
      // 9a: lload 2
      // 9b: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/bZ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0: athrow
      // a1: checkcast java/lang/Integer
      // a4: areturn
      // a5: aload 1
      // a6: areturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 21): 22 a/Pl
      // try (18 -> 31): 32 a/Pl
      // try (26 -> 43): 44 a/Pl
      // try (36 -> 51): 52 a/Pl
      // try (48 -> 58): 59 a/Pl
   }

   @Override
   protected CJQ j() {
      return new C0N(this.f());
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   protected void r(CJQ var1) {
      long var2 = a ^ 23681302869547L;
      int var10000 = c<"ß">(-1265328103857631139L, var2);
      int var5 = var1.Q();
      int var4 = var10000;

      label31: {
         label30: {
            label29: {
               try {
                  var10000 = var5;
                  if (var4 != 0) {
                     break label29;
                  }

                  if (var5 < 0) {
                     break label30;
                  }
               } catch (Pl var8) {
                  throw c<"ß">(var8, -1265122527431320764L, var2);
               }

               var10000 = var5;
            }

            try {
               if (var10000 < this.s().size()) {
                  break label31;
               }
            } catch (Pl var7) {
               throw c<"ß">(var7, -1265122527431320764L, var2);
            }
         }

         try {
            return;
         } catch (Pl var6) {
            throw c<"ß">(var6, -1265122527431320764L, var2);
         }
      }

      this.Z(var5);
   }

   public static void t(int var0) {
      Q = var0;
   }

   public static int O() {
      return Q;
   }

   public static int G() {
      int var0 = O();
      return var0 == 0 ? 49 : 0;
   }

   static {
      long var0 = a ^ 197276685936L;
      b();
      if (c<"ß">(-8202265005123358714L, var0) != 0) {
         c<"ß">(105, -8202392025498588337L, var0);
      }
   }

   private static Pl b(Pl var0) {
      return var0;
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (n[var4] != null) {
         return var4;
      }

      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 41;
         case 1 -> 59;
         case 2 -> 46;
         case 3 -> 51;
         case 4 -> 17;
         case 5 -> 32;
         case 6 -> 37;
         case 7 -> 62;
         case 8 -> 38;
         case 9 -> 10;
         case 10 -> 13;
         case 11 -> 14;
         case 12 -> 35;
         case 13 -> 57;
         case 14 -> 6;
         case 15 -> 31;
         case 16 -> 21;
         case 17 -> 39;
         case 18 -> 7;
         case 19 -> 63;
         case 20 -> 12;
         case 21 -> 53;
         case 22 -> 24;
         case 23 -> 16;
         case 24 -> 33;
         case 25 -> 54;
         case 26 -> 0;
         case 27 -> 34;
         case 28 -> 47;
         case 29 -> 27;
         case 30 -> 42;
         case 31 -> 19;
         case 32 -> 5;
         case 33 -> 30;
         case 34 -> 55;
         case 35 -> 22;
         case 36 -> 20;
         case 37 -> 61;
         case 38 -> 48;
         case 39 -> 49;
         case 40 -> 45;
         case 41 -> 25;
         case 42 -> 2;
         case 43 -> 18;
         case 44 -> 36;
         case 45 -> 23;
         case 46 -> 4;
         case 47 -> 52;
         case 48 -> 3;
         case 49 -> 29;
         case 50 -> 58;
         case 51 -> 8;
         case 52 -> 9;
         case 53 -> 11;
         case 54 -> 43;
         case 55 -> 56;
         case 56 -> 26;
         case 57 -> 44;
         case 58 -> 50;
         case 59 -> 28;
         case 60 -> 15;
         case 61 -> 40;
         case 62 -> 1;
         default -> 60;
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

      n[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      k[0] = "\u0005\u001e\f\"";
      k[1] = int.class;
      n[1] = "java/lang/Integer";
      k[2] = "u\u001e=\u0011";
      k[3] = void.class;
      n[3] = "java/lang/Void";
      k[4] = "Az_i";
      k[5] = boolean.class;
      n[5] = "java/lang/Boolean";
      k[6] = "Lo%4Y\u000bG`4{8\u0005Lk0!";
      k[7] = "e\u00154#ZLe\u00120\"e`_P+p\u0004W$\u001a(3\u0015)";
      k[8] = "\u0006<C2V#\u0006;G3i><y\\a\b8G3_\"\u0019F\u0006%\\b\u0017*Q{Nbi";
      k[9] = "W\u0018!iTQ]\u001eb\u0003T4CM 3O\t\u0002\rx\u0003\u0012S_HboE\rMH\u001c";
      k[10] = "SzmF[*Y|.,`OG/l\u001c@r\u0006o4,";
      k[11] = "EzN\b jO|\rb\u0013\u000fQ/OR;2\u0010o\u0017b";
      k[12] = "iEZ\u00183~cC\u0019r%\u001b9\u0016_\u001e$zs\u001f\n\u0013O!;\u0016\u000b\u0019.k2C\u0006r";
      k[13] = "0E@n$X0BDo\u001b]\n\u0000_=zCqJ\\~k=";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(n[var4], false, bZ.class.getClassLoader());
            k[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = h(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = n[var4];
      int var7 = var6.indexOf(8);
      Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = g(var12, var10, var11);
         if (var13 != null) {
            k[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = h(var14[var15], var10, var11);
               if (var13 != null) {
                  k[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = n(485233240997355L, 0L);
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = h(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = n[var4];
      int var7 = var6.indexOf(8);
      Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = g(var23, var10, var15, var13, var14);
         if (var26 != null) {
            k[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = n(485233240997355L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = h(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  k[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = n(485233240997355L, 0L);
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 163 && var8 != 'c' && var8 != 'r' && var8 != 233) {
            var11 = p(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)k[m(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 246) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 223) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)k[m(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 163) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'c') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'r') {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/bZ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
