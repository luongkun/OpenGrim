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

class V6 extends Vb {
   final qd this$0;
   private static final long a = odd.lI(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[24];
   private static final String[] c = new String[24];

   private V6(qd var1) {
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
   }

   @Override
   protected boolean Z() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/V6.a J
      // 003: ldc2_w 118975364549868
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 15272588259647
      // 00d: lxor
      // 00e: lstore 3
      // 00f: dup2
      // 010: ldc2_w 62482385783935
      // 013: lxor
      // 014: lstore 5
      // 016: pop2
      // 017: ldc2_w 4968964822784378806
      // 01a: lload 1
      // 01b: invokedynamic ä (JJ)I bsm=a/V6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: aload 0
      // 021: getfield a/V6.this$0 La/qd;
      // 024: ldc2_w 4968708066875053651
      // 027: lload 1
      // 028: invokedynamic k (Ljava/lang/Object;JJ)La/Le; bsm=a/V6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: astore 8
      // 02f: istore 7
      // 031: aload 0
      // 032: getfield a/V6.this$0 La/qd;
      // 035: ldc2_w 4968301816944725007
      // 038: lload 1
      // 039: invokedynamic k (Ljava/lang/Object;JJ)La/Le; bsm=a/V6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: astore 9
      // 040: iload 7
      // 042: ifeq 0c6
      // 045: aload 0
      // 046: getfield a/V6.this$0 La/qd;
      // 049: ldc2_w 4968083603036360748
      // 04c: lload 1
      // 04d: invokedynamic n (Ljava/lang/Object;JJ)La/f; bsm=a/V6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: ifnull 09d
      // 055: goto 062
      // 058: ldc2_w 4968828433614821091
      // 05b: lload 1
      // 05c: invokedynamic ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/V6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: athrow
      // 062: aload 8
      // 064: iload 7
      // 066: ifeq 088
      // 069: goto 076
      // 06c: ldc2_w 4968828433614821091
      // 06f: lload 1
      // 070: invokedynamic ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/V6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: athrow
      // 076: ifnull 09d
      // 079: goto 086
      // 07c: ldc2_w 4968828433614821091
      // 07f: lload 1
      // 080: invokedynamic ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/V6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: athrow
      // 086: aload 9
      // 088: iload 7
      // 08a: ifeq 115
      // 08d: ifnonnull 0c8
      // 090: goto 09d
      // 093: ldc2_w 4968828433614821091
      // 096: lload 1
      // 097: invokedynamic ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/V6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: athrow
      // 09d: aload 0
      // 09e: getfield a/V6.this$0 La/qd;
      // 0a1: lload 5
      // 0a3: bipush 1
      // 0a4: anewarray 70
      // 0a7: dup_x2
      // 0a8: dup_x2
      // 0a9: pop
      // 0aa: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ad: bipush 0
      // 0ae: swap
      // 0af: aastore
      // 0b0: ldc2_w 4969018522106435471
      // 0b3: lload 1
      // 0b4: invokedynamic n (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/V6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: goto 0c6
      // 0bc: ldc2_w 4968828433614821091
      // 0bf: lload 1
      // 0c0: invokedynamic ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/V6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: athrow
      // 0c6: bipush 0
      // 0c7: ireturn
      // 0c8: aload 0
      // 0c9: getfield a/V6.this$0 La/qd;
      // 0cc: aload 8
      // 0ce: ldc2_w 4968764291408273243
      // 0d1: lload 1
      // 0d2: invokedynamic n (Ljava/lang/Object;JJ)F bsm=a/V6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: ldc2_w 4968609935320898292
      // 0da: lload 1
      // 0db: invokedynamic è (Ljava/lang/Object;FJJ)V bsm=a/V6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: aload 0
      // 0e1: getfield a/V6.this$0 La/qd;
      // 0e4: aload 9
      // 0e6: ldc2_w 4968764291408273243
      // 0e9: lload 1
      // 0ea: invokedynamic n (Ljava/lang/Object;JJ)F bsm=a/V6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: ldc2_w 4968195824174595044
      // 0f2: lload 1
      // 0f3: invokedynamic è (Ljava/lang/Object;FJJ)V bsm=a/V6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: aload 0
      // 0f9: getfield a/V6.this$0 La/qd;
      // 0fc: lload 3
      // 0fd: bipush 1
      // 0fe: anewarray 70
      // 101: dup_x2
      // 102: dup_x2
      // 103: pop
      // 104: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 107: bipush 0
      // 108: swap
      // 109: aastore
      // 10a: ldc2_w 4968902367020744739
      // 10d: lload 1
      // 10e: invokedynamic n (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/V6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: aload 8
      // 115: ldc2_w 4969152438023927604
      // 118: lload 1
      // 119: invokedynamic n (Ljava/lang/Object;JJ)Z bsm=a/V6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: iload 7
      // 120: ifeq 161
      // 123: ifne 160
      // 126: goto 133
      // 129: ldc2_w 4968828433614821091
      // 12c: lload 1
      // 12d: invokedynamic ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/V6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: athrow
      // 133: aload 9
      // 135: ldc2_w 4969152438023927604
      // 138: lload 1
      // 139: invokedynamic n (Ljava/lang/Object;JJ)Z bsm=a/V6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: iload 7
      // 140: ifeq 161
      // 143: goto 150
      // 146: ldc2_w 4968828433614821091
      // 149: lload 1
      // 14a: invokedynamic ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/V6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: athrow
      // 150: ifeq 164
      // 153: goto 160
      // 156: ldc2_w 4968828433614821091
      // 159: lload 1
      // 15a: invokedynamic ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/V6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: athrow
      // 160: bipush 1
      // 161: goto 165
      // 164: bipush 0
      // 165: ireturn
      // try (30 -> 38): 39 a/Pl
      // try (32 -> 46): 47 a/Pl
      // try (43 -> 52): 53 a/Pl
      // try (58 -> 61): 62 a/Pl
      // try (60 -> 81): 82 a/Pl
      // try (122 -> 128): 129 a/Pl
      // try (127 -> 139): 140 a/Pl
      // try (133 -> 145): 146 a/Pl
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
      if (c[var4] != null) {
         return var4;
      }

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 23;
         case 1 -> 36;
         case 2 -> 62;
         case 3 -> 41;
         case 4 -> 29;
         case 5 -> 30;
         case 6 -> 44;
         case 7 -> 54;
         case 8 -> 31;
         case 9 -> 22;
         case 10 -> 40;
         case 11 -> 47;
         case 12 -> 21;
         case 13 -> 10;
         case 14 -> 14;
         case 15 -> 12;
         case 16 -> 38;
         case 17 -> 9;
         case 18 -> 55;
         case 19 -> 56;
         case 20 -> 15;
         case 21 -> 60;
         case 22 -> 58;
         case 23 -> 32;
         case 24 -> 2;
         case 25 -> 16;
         case 26 -> 48;
         case 27 -> 59;
         case 28 -> 45;
         case 29 -> 4;
         case 30 -> 46;
         case 31 -> 53;
         case 32 -> 63;
         case 33 -> 26;
         case 34 -> 43;
         case 35 -> 61;
         case 36 -> 39;
         case 37 -> 28;
         case 38 -> 25;
         case 39 -> 19;
         case 40 -> 50;
         case 41 -> 52;
         case 42 -> 6;
         case 43 -> 42;
         case 44 -> 20;
         case 45 -> 49;
         case 46 -> 35;
         case 47 -> 3;
         case 48 -> 11;
         case 49 -> 57;
         case 50 -> 1;
         case 51 -> 8;
         case 52 -> 5;
         case 53 -> 17;
         case 54 -> 7;
         case 55 -> 33;
         case 56 -> 37;
         case 57 -> 0;
         case 58 -> 27;
         case 59 -> 34;
         case 60 -> 51;
         case 61 -> 13;
         case 62 -> 18;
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

      c[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      b[0] = "P\u001eS4";
      b[1] = int.class;
      c[1] = "java/lang/Integer";
      b[2] = "h[\")";
      b[3] = boolean.class;
      c[3] = "java/lang/Boolean";
      b[4] = "e\fA3";
      b[5] = "y~p\u007f\u0005(\f^{p\u0014gmPp{\u0010=\u0019";
      b[6] = void.class;
      c[6] = "java/lang/Void";
      b[7] = "7ys";
      b[8] = float.class;
      c[8] = "java/lang/Float";
      b[9] = "\u0015<5qx\t`\u001c>~iF\u0001\u00125um\u001cu";
      b[10] = "W\u000f>+";
      b[11] = "*\u0010sd";
      b[12] = "`\b-[RLk\u0007<\u00143B`\f8N";
      b[13] = "{%s0\u001d\u0015-st*eP@)) \u001dI#$n-_)";
      b[14] = "I\u0000n\u0016$u\u001fVi\f\\&\u000015\u0019\"r\t[o\u0004c3";
      b[15] = "\u001c\feo\u0013NJZbuk\u001dp=:mR\tH\u0006gs\f\u0000";
      b[16] = "\u007f\u0001t'\u0014\u0005;\u000bwE$5:\u0006\u007fy\u0017W\u007fToE";
      b[17] = "pK?f>#&\u001d8|F~KD2u9% \u000b h9\u001fwDbv}dt\u00186aF";
      b[18] = "x\u0018>\u007f[d\"\u0005\u007f> MAS&#On1X,/G\u000e";
      b[19] = "\u0013j!CdXE<&Y\u001c&(e,Pc^C*>Mcd\u0014e|S'\u001f\u00179(D\u001c";
      b[20] = "b>\u007f[\u001fX4hxAg\u000b2\u000f$T\u0019_\"e~IX\u001e";
      b[21] = "\b\u0001b^H5^WeD0f|0=\\\tr\\\u000b`BW{";
      b[22] = "g9N=f>)a[:\u0016mX0\u0006/ydf<\\|u\u0004h1\\+v:dk\u000f'\u0016";
      b[23] = "7<?Cagm!~\u0002\u001aA\u000ep=Aab5-#\u001fh\r";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, V6.class.getClassLoader());
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            b[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(898300699199669L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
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
            b[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(898300699199669L, 0L);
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
            var23 = f(898300699199669L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'k' && var8 != 232 && var8 != 'M' && var8 != 223) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'n') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 228) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'k') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 232) {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/V6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
