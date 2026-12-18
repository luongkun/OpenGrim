package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import native.Loader;

public class Gn {
   private double[][] j = new double[0][];
   private int e;
   private int x;
   private int D;
   private int h;
   private boolean U;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] f;
   private static String[] g;

   public native void m(int var1, int var2, int var3, int var4);

   public native boolean g(int var1, int var2);

   public void s(int param1, int param2, int param3, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Gn.a J
      // 03: ldc2_w 38768341947853
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w -1505922298688975754
      // 0c: lload 6
      // 0e: invokedynamic õ (JJ)[I bsm=a/Gn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 8
      // 15: aload 0
      // 16: aload 8
      // 18: ifnonnull 44
      // 1b: getfield a/Gn.U Z
      // 1e: ifeq 43
      // 21: goto 2f
      // 24: ldc2_w -1506373187574907440
      // 27: lload 6
      // 29: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Gn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: new java/lang/IllegalStateException
      // 32: dup
      // 33: aconst_null
      // 34: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 37: athrow
      // 38: ldc2_w -1506373187574907440
      // 3b: lload 6
      // 3d: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Gn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: aload 0
      // 44: aload 8
      // 46: ifnonnull 6c
      // 49: iload 2
      // 4a: iload 3
      // 4b: invokevirtual a/Gn.g (II)Z
      // 4e: ifne 6b
      // 51: goto 5f
      // 54: ldc2_w -1506373187574907440
      // 57: lload 6
      // 59: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Gn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: return
      // 60: ldc2_w -1506373187574907440
      // 63: lload 6
      // 65: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Gn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: athrow
      // 6b: aload 0
      // 6c: getfield a/Gn.j [[D
      // 6f: iload 1
      // 70: aaload
      // 71: aload 0
      // 72: iload 2
      // 73: aload 0
      // 74: getfield a/Gn.e I
      // 77: isub
      // 78: aload 0
      // 79: getfield a/Gn.D I
      // 7c: iadd
      // 7d: bipush 1
      // 7e: iadd
      // 7f: iload 3
      // 80: aload 0
      // 81: getfield a/Gn.x I
      // 84: isub
      // 85: aload 0
      // 86: getfield a/Gn.D I
      // 89: iadd
      // 8a: bipush 1
      // 8b: iadd
      // 8c: ldc2_w -1506418554796280057
      // 8f: lload 6
      // 91: invokedynamic ä (Ljava/lang/Object;IIJJ)I bsm=a/Gn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: dup2
      // 97: daload
      // 98: dload 4
      // 9a: dadd
      // 9b: dastore
      // 9c: return
      // try (8 -> 13): 14 java/lang/IllegalArgumentException
      // try (11 -> 23): 23 java/lang/IllegalArgumentException
      // try (28 -> 34): 35 java/lang/IllegalArgumentException
      // try (30 -> 40): 40 java/lang/IllegalArgumentException
   }

   public void s() {
      long var1 = a ^ 93656726663251L;
      double[][] var4 = this.j;
      int[] var10000 = b<"õ">(-8176401904895415832L, var1);
      int var5 = var4.length;
      int var6 = 0;
      int[] var3 = var10000;

      while (true) {
         if (var6 < var5) {
            double[] var7 = var4[var6];
            if (var3 != null) {
               break;
            }

            int var8 = 1;

            label47: {
               while (var8 <= this.h) {
                  if (var3 != null) {
                     break label47;
                  }

                  int var9 = 1;

                  while (true) {
                     if (var9 <= this.h) {
                        try {
                           var7[b<"ä">(this, var9, var8, -8176753369065254247L, var1)] += var7[b<"ä">(this, var9 - 1, var8, -8176753369065254247L, var1)]
                              + var7[b<"ä">(this, var9, var8 - 1, -8176753369065254247L, var1)]
                              - var7[b<"ä">(this, var9 - 1, var8 - 1, -8176753369065254247L, var1)];
                           if (var3 != null) {
                              break;
                           }

                           var9++;
                           if (var3 == null) {
                              continue;
                           }
                        } catch (IllegalArgumentException var10) {
                           throw b<"õ">(var10, -8176777715609708466L, var1);
                        }
                     }

                     var8++;
                     break;
                  }

                  if (var3 != null) {
                     break;
                  }
               }

               var6++;
            }

            if (var3 == null) {
               continue;
            }
         }

         this.U = (boolean)a<"g">(4807, 2971407531434175397L ^ var1);
         break;
      }
   }

   public double G(int param1, int param2, int param3, int param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Gn.a J
      // 003: ldc2_w 95286352716110
      // 006: lxor
      // 007: lstore 5
      // 009: ldc2_w 6888983841889417461
      // 00c: lload 5
      // 00e: invokedynamic õ (JJ)[I bsm=a/Gn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 7
      // 015: aload 0
      // 016: getfield a/Gn.U Z
      // 019: aload 7
      // 01b: ifnonnull 057
      // 01e: ifne 043
      // 021: goto 02f
      // 024: ldc2_w 6889166553017223507
      // 027: lload 5
      // 029: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Gn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: athrow
      // 02f: new java/lang/IllegalStateException
      // 032: dup
      // 033: aconst_null
      // 034: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 037: athrow
      // 038: ldc2_w 6889166553017223507
      // 03b: lload 5
      // 03d: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Gn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: athrow
      // 043: bipush 1
      // 044: iload 2
      // 045: iload 4
      // 047: isub
      // 048: aload 0
      // 049: getfield a/Gn.e I
      // 04c: isub
      // 04d: aload 0
      // 04e: getfield a/Gn.D I
      // 051: iadd
      // 052: bipush 1
      // 053: iadd
      // 054: invokestatic java/lang/Math.max (II)I
      // 057: istore 8
      // 059: aload 0
      // 05a: getfield a/Gn.h I
      // 05d: iload 2
      // 05e: iload 4
      // 060: iadd
      // 061: aload 0
      // 062: getfield a/Gn.e I
      // 065: isub
      // 066: aload 0
      // 067: getfield a/Gn.D I
      // 06a: iadd
      // 06b: bipush 1
      // 06c: iadd
      // 06d: invokestatic java/lang/Math.min (II)I
      // 070: istore 9
      // 072: bipush 1
      // 073: iload 3
      // 074: iload 4
      // 076: isub
      // 077: aload 0
      // 078: getfield a/Gn.x I
      // 07b: isub
      // 07c: aload 0
      // 07d: getfield a/Gn.D I
      // 080: iadd
      // 081: bipush 1
      // 082: iadd
      // 083: invokestatic java/lang/Math.max (II)I
      // 086: istore 10
      // 088: aload 0
      // 089: getfield a/Gn.h I
      // 08c: iload 3
      // 08d: iload 4
      // 08f: iadd
      // 090: aload 0
      // 091: getfield a/Gn.x I
      // 094: isub
      // 095: aload 0
      // 096: getfield a/Gn.D I
      // 099: iadd
      // 09a: bipush 1
      // 09b: iadd
      // 09c: invokestatic java/lang/Math.min (II)I
      // 09f: istore 11
      // 0a1: iload 8
      // 0a3: aload 7
      // 0a5: ifnonnull 0cb
      // 0a8: iload 9
      // 0aa: if_icmpgt 0d0
      // 0ad: goto 0bb
      // 0b0: ldc2_w 6889166553017223507
      // 0b3: lload 5
      // 0b5: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Gn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: athrow
      // 0bb: iload 10
      // 0bd: goto 0cb
      // 0c0: ldc2_w 6889166553017223507
      // 0c3: lload 5
      // 0c5: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Gn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: athrow
      // 0cb: iload 11
      // 0cd: if_icmple 0dd
      // 0d0: dconst_0
      // 0d1: dreturn
      // 0d2: ldc2_w 6889166553017223507
      // 0d5: lload 5
      // 0d7: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Gn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: athrow
      // 0dd: aload 0
      // 0de: getfield a/Gn.j [[D
      // 0e1: iload 1
      // 0e2: aaload
      // 0e3: astore 12
      // 0e5: aload 12
      // 0e7: aload 0
      // 0e8: iload 9
      // 0ea: iload 11
      // 0ec: ldc2_w 6889194224940204932
      // 0ef: lload 5
      // 0f1: invokedynamic ä (Ljava/lang/Object;IIJJ)I bsm=a/Gn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: daload
      // 0f7: aload 12
      // 0f9: aload 0
      // 0fa: iload 8
      // 0fc: bipush 1
      // 0fd: isub
      // 0fe: iload 11
      // 100: ldc2_w 6889194224940204932
      // 103: lload 5
      // 105: invokedynamic ä (Ljava/lang/Object;IIJJ)I bsm=a/Gn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: daload
      // 10b: dsub
      // 10c: aload 12
      // 10e: aload 0
      // 10f: iload 9
      // 111: iload 10
      // 113: bipush 1
      // 114: isub
      // 115: ldc2_w 6889194224940204932
      // 118: lload 5
      // 11a: invokedynamic ä (Ljava/lang/Object;IIJJ)I bsm=a/Gn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: daload
      // 120: dsub
      // 121: aload 12
      // 123: aload 0
      // 124: iload 8
      // 126: bipush 1
      // 127: isub
      // 128: iload 10
      // 12a: bipush 1
      // 12b: isub
      // 12c: ldc2_w 6889194224940204932
      // 12f: lload 5
      // 131: invokedynamic ä (Ljava/lang/Object;IIJJ)I bsm=a/Gn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: daload
      // 137: dadd
      // 138: aload 7
      // 13a: ifnull 172
      // 13d: ldc2_w 6889315548903995630
      // 140: lload 5
      // 142: invokedynamic õ (JJ)Z bsm=a/Gn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: ifeq 167
      // 14a: goto 158
      // 14d: ldc2_w 6889166553017223507
      // 150: lload 5
      // 152: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Gn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: athrow
      // 158: bipush 0
      // 159: goto 168
      // 15c: ldc2_w 6889166553017223507
      // 15f: lload 5
      // 161: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Gn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: athrow
      // 167: bipush 1
      // 168: ldc2_w 6889247154168002918
      // 16b: lload 5
      // 16d: invokedynamic õ (ZJJ)V bsm=a/Gn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: dreturn
      // try (8 -> 13): 14 java/lang/IllegalArgumentException
      // try (12 -> 23): 23 java/lang/IllegalArgumentException
      // try (85 -> 90): 91 java/lang/IllegalArgumentException
      // try (88 -> 96): 97 java/lang/IllegalArgumentException
      // try (101 -> 105): 105 java/lang/IllegalArgumentException
      // try (114 -> 163): 164 java/lang/IllegalArgumentException
      // try (159 -> 170): 170 java/lang/IllegalArgumentException
   }

   public native int Q(int var1, int var2, int var3);

   private int Y(int var1, int var2) {
      return var2 * (this.h + 1) + var1;
   }

   static {
      Loader.initClass(Gn.class);
      _2e694b3f703fe4f7749dc3f64d3c3341();
   }

   private static native IllegalArgumentException a(IllegalArgumentException var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int a(long var0, long var2);

   private static native void a();

   private static native Class b(long var0, long var2);

   private static native Field a(Class var0, String var1, Class var2);

   private static native Field b(Class var0, String var1, Class var2);

   private static native Field c(long var0, long var2);

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(long var0, long var2);

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _2e694b3f703fe4f7749dc3f64d3c3341();
}
