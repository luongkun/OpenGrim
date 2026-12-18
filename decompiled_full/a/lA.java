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

class lA extends Vb {
   final qL this$0;
   private static final long a = odd.wV(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[27];
   private static final String[] c = new String[27];

   private lA(qL var1) {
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
      // 000: getstatic a/lA.a J
      // 003: ldc2_w 124672452425832
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 120987337114351
      // 00d: lxor
      // 00e: lstore 3
      // 00f: pop2
      // 010: ldc2_w 4968267353137747786
      // 013: lload 1
      // 014: invokedynamic H (JJ)I bsm=a/lA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019: istore 5
      // 01b: aload 0
      // 01c: iload 5
      // 01e: ifne 04b
      // 021: getfield a/lA.this$0 La/qL;
      // 024: ldc2_w 4968678429429623336
      // 027: lload 1
      // 028: invokedynamic û (Ljava/lang/Object;JJ)La/cJ; bsm=a/lA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: ifnonnull 067
      // 030: goto 03d
      // 033: ldc2_w 4969513631634450212
      // 036: lload 1
      // 037: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/lA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: athrow
      // 03d: aload 0
      // 03e: goto 04b
      // 041: ldc2_w 4969513631634450212
      // 044: lload 1
      // 045: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/lA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: athrow
      // 04b: getfield a/lA.this$0 La/qL;
      // 04e: lload 3
      // 04f: bipush 1
      // 050: anewarray 60
      // 053: dup_x2
      // 054: dup_x2
      // 055: pop
      // 056: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 059: bipush 0
      // 05a: swap
      // 05b: aastore
      // 05c: ldc2_w 4968897449531949875
      // 05f: lload 1
      // 060: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/lA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: bipush 0
      // 066: ireturn
      // 067: bipush 0
      // 068: istore 6
      // 06a: aload 0
      // 06b: getfield a/lA.this$0 La/qL;
      // 06e: ldc2_w 4968621115992594329
      // 071: lload 1
      // 072: invokedynamic O (Ljava/lang/Object;JJ)[La/wu; bsm=a/lA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: astore 7
      // 079: aload 7
      // 07b: arraylength
      // 07c: istore 8
      // 07e: bipush 0
      // 07f: istore 9
      // 081: iload 9
      // 083: iload 8
      // 085: if_icmpge 1b1
      // 088: aload 7
      // 08a: iload 9
      // 08c: aaload
      // 08d: astore 10
      // 08f: aload 10
      // 091: ldc2_w 4968877084392565650
      // 094: lload 1
      // 095: invokedynamic O (Ljava/lang/Object;JJ)La/Le; bsm=a/lA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: astore 11
      // 09c: aload 11
      // 09e: iload 5
      // 0a0: ifne 125
      // 0a3: ifnull 11a
      // 0a6: goto 0b3
      // 0a9: ldc2_w 4969513631634450212
      // 0ac: lload 1
      // 0ad: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/lA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: athrow
      // 0b3: aload 11
      // 0b5: ldc2_w 4969700810387457036
      // 0b8: lload 1
      // 0b9: invokedynamic û (Ljava/lang/Object;JJ)F bsm=a/lA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: fstore 12
      // 0c0: fload 12
      // 0c2: aload 10
      // 0c4: ldc2_w 4968973486029457709
      // 0c7: lload 1
      // 0c8: invokedynamic O (Ljava/lang/Object;JJ)F bsm=a/lA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: fcmpl
      // 0ce: iload 5
      // 0d0: ifne 118
      // 0d3: ifeq 10a
      // 0d6: goto 0e3
      // 0d9: ldc2_w 4969513631634450212
      // 0dc: lload 1
      // 0dd: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/lA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: athrow
      // 0e3: aload 10
      // 0e5: fload 12
      // 0e7: ldc2_w 4968973486029457709
      // 0ea: lload 1
      // 0eb: invokedynamic B (Ljava/lang/Object;FJJ)V bsm=a/lA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: aload 0
      // 0f1: getfield a/lA.this$0 La/qL;
      // 0f4: ldc2_w 4969125010183048688
      // 0f7: lload 1
      // 0f8: invokedynamic H (Ljava/lang/Object;JJ)V bsm=a/lA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: goto 10a
      // 100: ldc2_w 4969513631634450212
      // 103: lload 1
      // 104: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/lA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: athrow
      // 10a: iload 6
      // 10c: aload 11
      // 10e: ldc2_w 4969070134437578543
      // 111: lload 1
      // 112: invokedynamic û (Ljava/lang/Object;JJ)Z bsm=a/lA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: ior
      // 118: istore 6
      // 11a: aload 10
      // 11c: ldc2_w 4968741942544979981
      // 11f: lload 1
      // 120: invokedynamic O (Ljava/lang/Object;JJ)La/Le; bsm=a/lA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: astore 12
      // 127: iload 5
      // 129: ifne 1ac
      // 12c: aload 12
      // 12e: ifnull 1a9
      // 131: goto 13e
      // 134: ldc2_w 4969513631634450212
      // 137: lload 1
      // 138: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/lA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: athrow
      // 13e: fconst_0
      // 13f: aload 12
      // 141: ldc2_w 4969700810387457036
      // 144: lload 1
      // 145: invokedynamic û (Ljava/lang/Object;JJ)F bsm=a/lA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: invokestatic java/lang/Math.max (FF)F
      // 14d: fstore 13
      // 14f: fload 13
      // 151: aload 10
      // 153: ldc2_w 4968221379401388775
      // 156: lload 1
      // 157: invokedynamic O (Ljava/lang/Object;JJ)F bsm=a/lA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: fcmpl
      // 15d: iload 5
      // 15f: ifne 1a7
      // 162: ifeq 199
      // 165: goto 172
      // 168: ldc2_w 4969513631634450212
      // 16b: lload 1
      // 16c: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/lA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: athrow
      // 172: aload 10
      // 174: fload 13
      // 176: ldc2_w 4968221379401388775
      // 179: lload 1
      // 17a: invokedynamic B (Ljava/lang/Object;FJJ)V bsm=a/lA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: aload 0
      // 180: getfield a/lA.this$0 La/qL;
      // 183: ldc2_w 4969499960119222123
      // 186: lload 1
      // 187: invokedynamic H (Ljava/lang/Object;JJ)V bsm=a/lA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: goto 199
      // 18f: ldc2_w 4969513631634450212
      // 192: lload 1
      // 193: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/lA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: athrow
      // 199: iload 6
      // 19b: aload 12
      // 19d: ldc2_w 4969070134437578543
      // 1a0: lload 1
      // 1a1: invokedynamic û (Ljava/lang/Object;JJ)Z bsm=a/lA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: ior
      // 1a7: istore 6
      // 1a9: iinc 9 1
      // 1ac: iload 5
      // 1ae: ifeq 081
      // 1b1: iload 6
      // 1b3: ireturn
      // try (14 -> 22): 23 a/Pl
      // try (17 -> 28): 29 a/Pl
      // try (74 -> 78): 79 a/Pl
      // try (88 -> 97): 98 a/Pl
      // try (96 -> 112): 113 a/Pl
      // try (129 -> 133): 134 a/Pl
      // try (145 -> 154): 155 a/Pl
      // try (153 -> 169): 170 a/Pl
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
         case 0 -> 11;
         case 1 -> 7;
         case 2 -> 14;
         case 3 -> 18;
         case 4 -> 57;
         case 5 -> 36;
         case 6 -> 0;
         case 7 -> 21;
         case 8 -> 54;
         case 9 -> 8;
         case 10 -> 27;
         case 11 -> 23;
         case 12 -> 10;
         case 13 -> 22;
         case 14 -> 29;
         case 15 -> 44;
         case 16 -> 31;
         case 17 -> 41;
         case 18 -> 56;
         case 19 -> 34;
         case 20 -> 35;
         case 21 -> 49;
         case 22 -> 58;
         case 23 -> 62;
         case 24 -> 20;
         case 25 -> 63;
         case 26 -> 51;
         case 27 -> 39;
         case 28 -> 12;
         case 29 -> 32;
         case 30 -> 24;
         case 31 -> 19;
         case 32 -> 17;
         case 33 -> 30;
         case 34 -> 28;
         case 35 -> 4;
         case 36 -> 3;
         case 37 -> 45;
         case 38 -> 16;
         case 39 -> 46;
         case 40 -> 53;
         case 41 -> 55;
         case 42 -> 48;
         case 43 -> 42;
         case 44 -> 61;
         case 45 -> 52;
         case 46 -> 47;
         case 47 -> 5;
         case 48 -> 60;
         case 49 -> 6;
         case 50 -> 2;
         case 51 -> 38;
         case 52 -> 26;
         case 53 -> 9;
         case 54 -> 50;
         case 55 -> 40;
         case 56 -> 59;
         case 57 -> 13;
         case 58 -> 25;
         case 59 -> 33;
         case 60 -> 15;
         case 61 -> 1;
         case 62 -> 37;
         default -> 43;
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
      b[0] = "?~S\t";
      b[1] = int.class;
      c[1] = "java/lang/Integer";
      b[2] = "[)D$";
      b[3] = float.class;
      c[3] = "java/lang/Float";
      b[4] = "\u0014\bg\b";
      b[5] = "I\u0003d}lU<#or}\u001a]-dyy@)";
      b[6] = void.class;
      c[6] = "java/lang/Void";
      b[7] = "=7\u001ch";
      b[8] = boolean.class;
      c[8] = "java/lang/Boolean";
      b[9] = "GoFA";
      b[10] = "\u001do\u0003<^`}";
      b[11] = "\u000b$\f\u001d";
      b[12] = ")p(\u0003";
      b[13] = "\u0011W'\u0017\u001bu\u001aX6Xz{\u0011S2\u0002";
      b[14] = "J.\u0017v\n(\u001by\u0007G?\u0019O{\t<\u001a(\u0019\u007fX u";
      b[15] = "\t&sU$\u0013H2yI\u001a\n0e-] \fK>6R{";
      b[16] = "\r0M_2*L$GC\f(4s\u0013W65O(\bXm";
      b[17] = "i^\u001d/hc0\u001e\npTaS\u0018\u000347b!N\u0000sh\u0007oF\u00186,x5O\u0010pT";
      b[18] = "+E8*6\u001dr\u0005/u\n3\u0011\u000285hEu[x\"7y-]=3r\u0006wT5u\n";
      b[19] = "W\u0013=\\\u0006f\tR*\u0014v\u001ek^+WO&\u0006\ff\u0010\u001b]";
      b[20] = "h.?\u001cg#1n(C[\u0000Rm=\u001d%vkc>\u0001>G";
      b[21] = "\u000bL=KK-R\f*\u0014w\u0012[1\u007fFI5CS{\u0017\u00120";
      b[22] = "qg0\u000fv*0s:\u0013H-H\"z\u0000:=s|;\u0017r";
      b[23] = "#\u0006tA8>b\u0012~]\u0006\u0016\u001aC>Nt)!\u001d\u007fY<";
      b[24] = "laXKKY-\"X\u0007\"YS+\u0015\u001d\u0018\u0000j#PD\u001d0cg\u000fA\u0012\tk\"VD\"";
      b[25] = "^\u001exX!\u0014\u0007^o\u0007\u001d\u001edYxG\u007fL\u0000\u00008P pX\u0006}Ae\u000f\u0002\u000fu\u0007\u001d";
      b[26] = "BZZ`,c\u001c\u001bM(\\\u0014~\u0010U~f \u0005KNq=X";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, lA.class.getClassLoader());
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
            var12 = f(960382882182220L, 0L);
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
            var23 = f(960382882182220L, 0L);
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
            var23 = f(960382882182220L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'O' && var8 != 'B' && var8 != 240 && var8 != 211) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 251) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'H') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'O') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'B') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 240) {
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
         throw new RuntimeException("a/lA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
