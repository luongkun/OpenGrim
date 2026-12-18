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

class wy {
   final CJC U = new CJC();
   final CJC i = new CJC();
   final Le B;
   final Le F;
   boolean P;
   boolean O;
   float d;
   float f;
   float K;
   float y;
   float o;
   float x;
   float r;
   float H;
   float n;
   float W;
   od e;
   od u;
   od A;
   private od j;
   private float G;
   private N8 w = N8.K;
   private static final long a = odd.UE(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   wy(ZE var1) {
      this.B = var1.s(0.0F);
      this.F = var1.e(0.0F);
   }

   void W(Object[] var1) {
      this.B.R();
      this.F.R();
   }

   N8 n(Object[] var1) {
      return this.w;
   }

   N8 R(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 4
      // 00c: dup
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast java/lang/Float
      // 012: invokevirtual java/lang/Float.floatValue ()F
      // 015: fstore 3
      // 016: dup
      // 017: bipush 0
      // 018: aaload
      // 019: checkcast java/lang/Float
      // 01c: invokevirtual java/lang/Float.floatValue ()F
      // 01f: fstore 6
      // 021: dup
      // 022: bipush 3
      // 023: aaload
      // 024: checkcast java/lang/Float
      // 027: invokevirtual java/lang/Float.floatValue ()F
      // 02a: fstore 2
      // 02b: dup
      // 02c: bipush 4
      // 02d: aaload
      // 02e: checkcast java/lang/Float
      // 031: invokevirtual java/lang/Float.floatValue ()F
      // 034: fstore 7
      // 036: pop
      // 037: getstatic a/wy.a J
      // 03a: lload 4
      // 03c: lxor
      // 03d: lstore 4
      // 03f: ldc2_w 2352452980067608472
      // 042: lload 4
      // 044: invokedynamic p (JJ)Ljava/lang/String; bsm=a/wy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: astore 8
      // 04b: aload 0
      // 04c: aload 8
      // 04e: ifnonnull 102
      // 051: getfield a/wy.w La/N8;
      // 054: invokevirtual a/N8.BH ()F
      // 057: fload 6
      // 059: fcmpl
      // 05a: ifne 0f3
      // 05d: goto 06b
      // 060: ldc2_w 2352358582035687463
      // 063: lload 4
      // 065: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/wy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: athrow
      // 06b: aload 0
      // 06c: aload 8
      // 06e: ifnonnull 102
      // 071: goto 07f
      // 074: ldc2_w 2352358582035687463
      // 077: lload 4
      // 079: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/wy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: athrow
      // 07f: getfield a/wy.w La/N8;
      // 082: invokevirtual a/N8.Bp ()F
      // 085: fload 3
      // 086: fcmpl
      // 087: ifne 0f3
      // 08a: goto 098
      // 08d: ldc2_w 2352358582035687463
      // 090: lload 4
      // 092: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/wy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: athrow
      // 098: aload 0
      // 099: aload 8
      // 09b: ifnonnull 102
      // 09e: goto 0ac
      // 0a1: ldc2_w 2352358582035687463
      // 0a4: lload 4
      // 0a6: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/wy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: athrow
      // 0ac: getfield a/wy.w La/N8;
      // 0af: invokevirtual a/N8.BR ()F
      // 0b2: fload 2
      // 0b3: fcmpl
      // 0b4: ifne 0f3
      // 0b7: goto 0c5
      // 0ba: ldc2_w 2352358582035687463
      // 0bd: lload 4
      // 0bf: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/wy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: athrow
      // 0c5: aload 0
      // 0c6: aload 8
      // 0c8: ifnonnull 113
      // 0cb: goto 0d9
      // 0ce: ldc2_w 2352358582035687463
      // 0d1: lload 4
      // 0d3: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/wy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: athrow
      // 0d9: getfield a/wy.w La/N8;
      // 0dc: invokevirtual a/N8.BP ()F
      // 0df: fload 7
      // 0e1: fcmpl
      // 0e2: ifeq 112
      // 0e5: goto 0f3
      // 0e8: ldc2_w 2352358582035687463
      // 0eb: lload 4
      // 0ed: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/wy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: athrow
      // 0f3: aload 0
      // 0f4: goto 102
      // 0f7: ldc2_w 2352358582035687463
      // 0fa: lload 4
      // 0fc: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/wy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: athrow
      // 102: new a/N8
      // 105: dup
      // 106: fload 6
      // 108: fload 3
      // 109: fload 2
      // 10a: fload 7
      // 10c: invokespecial a/N8.<init> (FFFF)V
      // 10f: putfield a/wy.w La/N8;
      // 112: aload 0
      // 113: getfield a/wy.w La/N8;
      // 116: areturn
      // try (40 -> 48): 49 a/Pl
      // try (43 -> 56): 57 a/Pl
      // try (53 -> 66): 67 a/Pl
      // try (61 -> 74): 75 a/Pl
      // try (71 -> 84): 85 a/Pl
      // try (79 -> 92): 93 a/Pl
      // try (89 -> 102): 103 a/Pl
      // try (97 -> 108): 109 a/Pl
   }

   void c(Object[] param1) {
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
      // 0a: lstore 4
      // 0c: dup
      // 0d: bipush 0
      // 0e: aaload
      // 0f: checkcast a/od
      // 12: astore 2
      // 13: dup
      // 14: bipush 2
      // 15: aaload
      // 16: checkcast java/lang/Float
      // 19: invokevirtual java/lang/Float.floatValue ()F
      // 1c: fstore 3
      // 1d: pop
      // 1e: getstatic a/wy.a J
      // 21: lload 4
      // 23: lxor
      // 24: lstore 4
      // 26: lload 4
      // 28: dup2
      // 29: ldc2_w 133220451736982
      // 2c: lxor
      // 2d: lstore 6
      // 2f: pop2
      // 30: aload 2
      // 31: aload 0
      // 32: getfield a/wy.j La/od;
      // 35: if_acmpne 5b
      // 38: fload 3
      // 39: aload 0
      // 3a: getfield a/wy.G F
      // 3d: fcmpl
      // 3e: ifne 5b
      // 41: goto 4f
      // 44: ldc2_w 6842179173732865654
      // 47: lload 4
      // 49: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/wy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: return
      // 50: ldc2_w 6842179173732865654
      // 53: lload 4
      // 55: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/wy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: aload 0
      // 5c: aload 2
      // 5d: putfield a/wy.j La/od;
      // 60: aload 0
      // 61: fload 3
      // 62: putfield a/wy.G F
      // 65: aload 0
      // 66: lload 6
      // 68: aload 2
      // 69: fload 3
      // 6a: bipush 3
      // 6b: anewarray 4
      // 6e: dup_x1
      // 6f: swap
      // 70: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 73: bipush 2
      // 74: swap
      // 75: aastore
      // 76: dup_x1
      // 77: swap
      // 78: bipush 1
      // 79: swap
      // 7a: aastore
      // 7b: dup_x2
      // 7c: dup_x2
      // 7d: pop
      // 7e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 81: bipush 0
      // 82: swap
      // 83: aastore
      // 84: invokestatic a/CEA.s ([Ljava/lang/Object;)La/od;
      // 87: putfield a/wy.e La/od;
      // 8a: aload 0
      // 8b: aload 0
      // 8c: getfield a/wy.e La/od;
      // 8f: ldc 0.25
      // 91: invokevirtual a/od.l (F)La/od;
      // 94: putfield a/wy.u La/od;
      // 97: aload 0
      // 98: aload 0
      // 99: getfield a/wy.e La/od;
      // 9c: ldc2_w 0.20000000298023224
      // 9f: invokevirtual a/od.k (D)La/od;
      // a2: putfield a/wy.A La/od;
      // a5: return
      // try (29 -> 38): 39 a/Pl
      // try (33 -> 44): 44 a/Pl
   }

   static {
      a();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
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
         case 0 -> 54;
         case 1 -> 34;
         case 2 -> 18;
         case 3 -> 32;
         case 4 -> 61;
         case 5 -> 47;
         case 6 -> 15;
         case 7 -> 23;
         case 8 -> 55;
         case 9 -> 41;
         case 10 -> 38;
         case 11 -> 8;
         case 12 -> 4;
         case 13 -> 29;
         case 14 -> 0;
         case 15 -> 12;
         case 16 -> 2;
         case 17 -> 51;
         case 18 -> 25;
         case 19 -> 28;
         case 20 -> 52;
         case 21 -> 11;
         case 22 -> 1;
         case 23 -> 36;
         case 24 -> 56;
         case 25 -> 62;
         case 26 -> 3;
         case 27 -> 44;
         case 28 -> 9;
         case 29 -> 13;
         case 30 -> 27;
         case 31 -> 58;
         case 32 -> 17;
         case 33 -> 10;
         case 34 -> 60;
         case 35 -> 20;
         case 36 -> 21;
         case 37 -> 14;
         case 38 -> 19;
         case 39 -> 39;
         case 40 -> 31;
         case 41 -> 24;
         case 42 -> 49;
         case 43 -> 59;
         case 44 -> 48;
         case 45 -> 35;
         case 46 -> 43;
         case 47 -> 40;
         case 48 -> 7;
         case 49 -> 30;
         case 50 -> 46;
         case 51 -> 57;
         case 52 -> 50;
         case 53 -> 33;
         case 54 -> 5;
         case 55 -> 26;
         case 56 -> 16;
         case 57 -> 42;
         case 58 -> 63;
         case 59 -> 53;
         case 60 -> 22;
         case 61 -> 37;
         case 62 -> 45;
         default -> 6;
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

   private static void a() {
      b[0] = "$<**";
      b[1] = "\u001d\u001cp\u0012";
      b[2] = "\u001bU\u001a\u001a";
      b[3] = " hf\u001f\"s+gwP_k8`~\u0019";
      b[4] = "b^Ms\u0003\u0010iQ\\<b\u001ebZXf";
      b[5] = "Yc\u000f7\b4\u0004+PL\u0004_\f)Zq\u0017-^x[2mf\r V6\u001f4\\!\u0015L";
      b[6] = "374]\tpd3)\u001ckt\t42HQ$3`3H\u000b\u0019";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, wy.class.getClassLoader());
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            b[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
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
            var12 = b(301471523665209L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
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
            b[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(301471523665209L, 0L);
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
            var23 = b(301471523665209L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 229 && var8 != 'J' && var8 != 201 && var8 != 219) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'y') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'p') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 229) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'J') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 201) {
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
         throw new RuntimeException("a/wy" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
