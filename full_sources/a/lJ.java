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

class lJ extends lN {
   private final Nn D;
   private long H;
   final z4 this$0;
   private static final long a = odd.BT(MethodHandles.lookup().lookupClass());
   private static final Object[] c = new Object[26];
   private static final String[] h = new String[26];

   lJ(z4 var1, Nn var2, short var3, @Nullable char var4, Uj var5, jR var6, int var7, Ws var8) {
      long var9 = ((long)var3 << 48 | (long)var4 << 48 >>> 16 | (long)var7 << 32 >>> 32) ^ a;
      long var11 = var9 ^ 76582695490284L;
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super(var5, d<"Ò">(var2, 7089465658968806104L, var9), d<"Ò">(var1, 7089766100507724988L, var9), var6, var11, var8);
      this.D = var2;
   }

   @Override
   void D(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: pop
      // 00c: lload 2
      // 00d: dup2
      // 00e: ldc2_w 46937031977428
      // 011: lxor
      // 012: lstore 4
      // 014: pop2
      // 015: ldc2_w 2473011120285075618
      // 018: lload 2
      // 019: invokedynamic ø (JJ)[Ljava/lang/String; bsm=a/lJ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01e: astore 6
      // 020: aload 0
      // 021: aload 6
      // 023: ifnonnull 110
      // 026: getfield a/lJ.this$0 La/z4;
      // 029: ldc2_w 2473139389382618389
      // 02c: lconst_0
      // 02d: lload 2
      // 02e: lcmp
      // 02f: ifge 0ea
      // 032: lload 2
      // 033: invokedynamic Ò (Ljava/lang/Object;JJ)I bsm=a/lJ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: aload 0
      // 039: getfield a/lJ.this$0 La/z4;
      // 03c: ldc2_w 2472765474038316650
      // 03f: lload 2
      // 040: invokedynamic Ò (Ljava/lang/Object;JJ)[J bsm=a/lJ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: arraylength
      // 046: if_icmpne 0bb
      // 049: goto 056
      // 04c: ldc2_w 2472838834190886451
      // 04f: lload 2
      // 050: invokedynamic ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/lJ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: athrow
      // 056: aload 0
      // 057: getfield a/lJ.this$0 La/z4;
      // 05a: aload 0
      // 05b: getfield a/lJ.this$0 La/z4;
      // 05e: ldc2_w 2472765474038316650
      // 061: lload 2
      // 062: invokedynamic Ò (Ljava/lang/Object;JJ)[J bsm=a/lJ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: bipush 2
      // 068: aload 0
      // 069: getfield a/lJ.this$0 La/z4;
      // 06c: ldc2_w 2473139389382618389
      // 06f: lload 2
      // 070: invokedynamic Ò (Ljava/lang/Object;JJ)I bsm=a/lJ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: imul
      // 076: invokestatic java/util/Arrays.copyOf ([JI)[J
      // 079: ldc2_w 2472765474038316650
      // 07c: lload 2
      // 07d: invokedynamic $ (Ljava/lang/Object;[JJJ)V bsm=a/lJ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: aload 0
      // 083: getfield a/lJ.this$0 La/z4;
      // 086: aload 0
      // 087: getfield a/lJ.this$0 La/z4;
      // 08a: ldc2_w 2473082885529191475
      // 08d: lload 2
      // 08e: invokedynamic Ò (Ljava/lang/Object;JJ)[J bsm=a/lJ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: bipush 2
      // 094: aload 0
      // 095: getfield a/lJ.this$0 La/z4;
      // 098: ldc2_w 2473139389382618389
      // 09b: lload 2
      // 09c: invokedynamic Ò (Ljava/lang/Object;JJ)I bsm=a/lJ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: imul
      // 0a2: invokestatic java/util/Arrays.copyOf ([JI)[J
      // 0a5: ldc2_w 2473082885529191475
      // 0a8: lload 2
      // 0a9: invokedynamic $ (Ljava/lang/Object;[JJJ)V bsm=a/lJ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: goto 0bb
      // 0b1: ldc2_w 2472838834190886451
      // 0b4: lload 2
      // 0b5: invokedynamic ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/lJ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: athrow
      // 0bb: aload 0
      // 0bc: getfield a/lJ.this$0 La/z4;
      // 0bf: ldc2_w 2472765474038316650
      // 0c2: lload 2
      // 0c3: invokedynamic Ò (Ljava/lang/Object;JJ)[J bsm=a/lJ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: aload 0
      // 0c9: getfield a/lJ.this$0 La/z4;
      // 0cc: ldc2_w 2473139389382618389
      // 0cf: lload 2
      // 0d0: invokedynamic Ò (Ljava/lang/Object;JJ)I bsm=a/lJ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: aload 0
      // 0d6: getfield a/lJ.D La/Nn;
      // 0d9: ldc2_w 2472483379721237708
      // 0dc: lload 2
      // 0dd: invokedynamic Ò (Ljava/lang/Object;JJ)J bsm=a/lJ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: lastore
      // 0e3: aload 0
      // 0e4: getfield a/lJ.this$0 La/z4;
      // 0e7: ldc2_w 2473082885529191475
      // 0ea: lload 2
      // 0eb: invokedynamic Ò (Ljava/lang/Object;JJ)[J bsm=a/lJ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: aload 0
      // 0f1: getfield a/lJ.this$0 La/z4;
      // 0f4: dup
      // 0f5: ldc2_w 2473139389382618389
      // 0f8: lload 2
      // 0f9: invokedynamic Ò (Ljava/lang/Object;JJ)I bsm=a/lJ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: dup_x1
      // 0ff: bipush 1
      // 100: iadd
      // 101: ldc2_w 2473139389382618389
      // 104: lload 2
      // 105: invokedynamic $ (Ljava/lang/Object;IJJ)V bsm=a/lJ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: aload 0
      // 10b: getfield a/lJ.H J
      // 10e: lastore
      // 10f: aload 0
      // 110: getfield a/lJ.this$0 La/z4;
      // 113: ldc2_w 2472729909206074505
      // 116: lload 2
      // 117: invokedynamic Ò (Ljava/lang/Object;JJ)La/LH; bsm=a/lJ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: lload 4
      // 11e: bipush 1
      // 11f: anewarray 114
      // 122: dup_x2
      // 123: dup_x2
      // 124: pop
      // 125: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 128: bipush 0
      // 129: swap
      // 12a: aastore
      // 12b: ldc2_w 2472579867205307892
      // 12e: lload 2
      // 12f: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/lJ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: return
      // try (18 -> 36): 37 a/Pl
      // try (21 -> 77): 78 a/Pl
   }

   static {
      c();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 43;
         case 1 -> 44;
         case 2 -> 16;
         case 3 -> 38;
         case 4 -> 33;
         case 5 -> 27;
         case 6 -> 39;
         case 7 -> 24;
         case 8 -> 20;
         case 9 -> 0;
         case 10 -> 47;
         case 11 -> 28;
         case 12 -> 49;
         case 13 -> 19;
         case 14 -> 13;
         case 15 -> 55;
         case 16 -> 17;
         case 17 -> 37;
         case 18 -> 18;
         case 19 -> 2;
         case 20 -> 5;
         case 21 -> 58;
         case 22 -> 35;
         case 23 -> 4;
         case 24 -> 12;
         case 25 -> 34;
         case 26 -> 41;
         case 27 -> 25;
         case 28 -> 21;
         case 29 -> 6;
         case 30 -> 53;
         case 31 -> 56;
         case 32 -> 9;
         case 33 -> 40;
         case 34 -> 45;
         case 35 -> 50;
         case 36 -> 63;
         case 37 -> 29;
         case 38 -> 1;
         case 39 -> 8;
         case 40 -> 3;
         case 41 -> 46;
         case 42 -> 51;
         case 43 -> 42;
         case 44 -> 31;
         case 45 -> 62;
         case 46 -> 7;
         case 47 -> 30;
         case 48 -> 14;
         case 49 -> 59;
         case 50 -> 11;
         case 51 -> 57;
         case 52 -> 36;
         case 53 -> 15;
         case 54 -> 26;
         case 55 -> 10;
         case 56 -> 22;
         case 57 -> 60;
         case 58 -> 61;
         case 59 -> 32;
         case 60 -> 48;
         case 61 -> 52;
         case 62 -> 54;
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

      h[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      c[0] = "=6W{";
      c[1] = "6j\u0004\u0015(OCJ\u000f\u001a9\u0000\"D\u0004\u0011=ZV";
      c[2] = void.class;
      h[2] = "java/lang/Void";
      c[3] = "\u0017h\u001d%";
      c[4] = "tAdX";
      c[5] = "\u0004O\u001cQ";
      c[6] = "3p";
      c[7] = "!iX ";
      c[8] = "ACS$'\u00034cX+6LI{K,?\u0005!";
      c[9] = int.class;
      h[9] = "java/lang/Integer";
      c[10] = "Um";
      c[11] = "j\"vv";
      c[12] = long.class;
      h[12] = "java/lang/Long";
      c[13] = "\bj\u0012P\u0003";
      c[14] = "-`HB";
      c[15] = "66k\u0010fJ=9z_\u0007D62~\u0005";
      c[16] = "B\u000e\u000f\nE\u0007\u001d\u001cYq\\a\u000f\u0006\u0005\u001dG\u0001\u000b\u0004Qq\u0019\u0019\u0015RC\t\u0011\f\u0016\b>";
      c[17] = "?a\u0011@cE~ \f\u0006\u0003\u0004\u0000,\u000bYz@;eLFm";
      c[18] = "I}tNBL\u0017i3[-Xs)!\u0010VX\u0015v3F";
      c[19] = "7_\u000fK5)iKH^Z\u0017\r\u000b\\E;(}W\bV1";
      c[20] = " \u000f>|8QjJ1uQY\u001aO&5jIx\u0018g<20!\u000f-~(RvN$&Q";
      c[21] = "D|$\u0014qe\u001ahc\u0001\u001ez~&rJax\u0011aaB{";
      c[22] = "6\u000eWxD+j\u001bK|%\u0004\u000b^Og\u001c\"n]L?@F";
      c[23] = "\u0003|u@E8B=h\u0006%~<0kU\u001af\u00018$PI";
      c[24] = "#\u001bsWvM}\u000f4B\u0019z\u0019@$T&\u0007x\u001c{E\u007f";
      c[25] = "ou<A@;1a{T/\u0006U/j\u001fP&:hy\u0017J";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, lJ.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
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
            var12 = j(1067892701342129L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(1067892701342129L, 0L);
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
            var23 = j(1067892701342129L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 210 && var8 != '$' && var8 != 'x' && var8 != 255) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'd') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 248) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 210) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == '$') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'x') {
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
         throw new RuntimeException("a/lJ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
