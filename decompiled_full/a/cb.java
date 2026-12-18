package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class cb {
   private static final double[] A;
   private static final float[] M;
   private static final long a = odd.Nm(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long e;
   private static final Object[] f = new Object[14];
   private static final String[] g = new String[14];

   public static double G(double param0, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/cb.a J
      // 03: ldc2_w 69540952591160
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -922834019070018011
      // 0b: lload 3
      // 0c: invokedynamic D (JJ)I bsm=a/cb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 5
      // 13: iload 2
      // 14: iload 5
      // 16: ifne 36
      // 19: ifge 35
      // 1c: goto 29
      // 1f: ldc2_w -923140089616379582
      // 22: lload 3
      // 23: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/cb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: athrow
      // 29: dload 0
      // 2a: dreturn
      // 2b: ldc2_w -923140089616379582
      // 2e: lload 3
      // 2f: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/cb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: iload 2
      // 36: getstatic a/cb.A [D
      // 39: arraylength
      // 3a: if_icmpge 4f
      // 3d: getstatic a/cb.A [D
      // 40: iload 2
      // 41: daload
      // 42: goto 57
      // 45: ldc2_w -923140089616379582
      // 48: lload 3
      // 49: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/cb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: ldc2_w 10.0
      // 52: iload 2
      // 53: i2d
      // 54: invokestatic java/lang/Math.pow (DD)D
      // 57: dstore 6
      // 59: dload 0
      // 5a: dload 6
      // 5c: dmul
      // 5d: dstore 8
      // 5f: dload 8
      // 61: iload 5
      // 63: ifne 94
      // 66: dconst_0
      // 67: dcmpl
      // 68: iflt 8e
      // 6b: goto 78
      // 6e: ldc2_w -923140089616379582
      // 71: lload 3
      // 72: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/cb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: dload 8
      // 7a: ldc2_w 0.5
      // 7d: dadd
      // 7e: invokestatic java/lang/Math.floor (D)D
      // 81: goto 97
      // 84: ldc2_w -923140089616379582
      // 87: lload 3
      // 88: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/cb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: athrow
      // 8e: dload 8
      // 90: ldc2_w 0.5
      // 93: dsub
      // 94: invokestatic java/lang/Math.ceil (D)D
      // 97: dstore 10
      // 99: dload 10
      // 9b: dload 6
      // 9d: ddiv
      // 9e: dreturn
      // try (8 -> 12): 13 a/Pl
      // try (11 -> 19): 19 a/Pl
      // try (24 -> 31): 31 a/Pl
      // try (44 -> 50): 51 a/Pl
      // try (47 -> 60): 60 a/Pl
   }

   public static float F(float param0, int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/cb.a J
      // 03: ldc2_w 39876152872863
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 8617345850209087478
      // 0b: lload 2
      // 0c: invokedynamic D (JJ)I bsm=a/cb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: iload 1
      // 14: iload 4
      // 16: ifeq 36
      // 19: ifge 35
      // 1c: goto 29
      // 1f: ldc2_w 8617430637090297317
      // 22: lload 2
      // 23: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/cb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: athrow
      // 29: fload 0
      // 2a: freturn
      // 2b: ldc2_w 8617430637090297317
      // 2e: lload 2
      // 2f: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/cb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: iload 1
      // 36: getstatic a/cb.M [F
      // 39: arraylength
      // 3a: if_icmpge 4f
      // 3d: getstatic a/cb.M [F
      // 40: iload 1
      // 41: faload
      // 42: goto 58
      // 45: ldc2_w 8617430637090297317
      // 48: lload 2
      // 49: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/cb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: ldc2_w 10.0
      // 52: iload 1
      // 53: i2d
      // 54: invokestatic java/lang/Math.pow (DD)D
      // 57: d2f
      // 58: fstore 5
      // 5a: fload 0
      // 5b: fload 5
      // 5d: fmul
      // 5e: fstore 6
      // 60: fload 6
      // 62: iload 4
      // 64: ifeq 95
      // 67: fconst_0
      // 68: fcmpl
      // 69: iflt 90
      // 6c: goto 79
      // 6f: ldc2_w 8617430637090297317
      // 72: lload 2
      // 73: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/cb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: fload 6
      // 7b: ldc 0.5
      // 7d: fadd
      // 7e: f2d
      // 7f: invokestatic java/lang/Math.floor (D)D
      // 82: d2f
      // 83: goto 9a
      // 86: ldc2_w 8617430637090297317
      // 89: lload 2
      // 8a: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/cb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: athrow
      // 90: fload 6
      // 92: ldc 0.5
      // 94: fsub
      // 95: f2d
      // 96: invokestatic java/lang/Math.ceil (D)D
      // 99: d2f
      // 9a: fstore 7
      // 9c: fload 7
      // 9e: fload 5
      // a0: fdiv
      // a1: freturn
      // try (8 -> 12): 13 a/Pl
      // try (11 -> 19): 19 a/Pl
      // try (24 -> 31): 31 a/Pl
      // try (45 -> 51): 52 a/Pl
      // try (48 -> 63): 63 a/Pl
   }

   public static String s(byte[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/cb.a J
      // 03: ldc2_w 32902082688076
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 5496027395816690725
      // 0b: lload 1
      // 0c: invokedynamic D (JJ)I bsm=a/cb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: new java/lang/StringBuilder
      // 14: dup
      // 15: bipush 2
      // 16: aload 0
      // 17: arraylength
      // 18: imul
      // 19: invokespecial java/lang/StringBuilder.<init> (I)V
      // 1c: astore 4
      // 1e: istore 3
      // 1f: aload 0
      // 20: astore 5
      // 22: aload 5
      // 24: arraylength
      // 25: istore 6
      // 27: bipush 0
      // 28: istore 7
      // 2a: iload 7
      // 2c: iload 6
      // 2e: if_icmpge 9a
      // 31: aload 5
      // 33: iload 7
      // 35: baload
      // 36: istore 8
      // 38: sipush 7711
      // 3b: ldc2_w 5825373838636138492
      // 3e: lload 1
      // 3f: lxor
      // 40: invokedynamic h (IJ)I bsm=a/cb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: iload 8
      // 47: iand
      // 48: invokestatic java/lang/Integer.toHexString (I)Ljava/lang/String;
      // 4b: iload 3
      // 4c: ifeq 9f
      // 4f: astore 9
      // 51: iload 3
      // 52: ifeq 96
      // 55: aload 9
      // 57: invokevirtual java/lang/String.length ()I
      // 5a: bipush 1
      // 5b: if_icmpne 8b
      // 5e: goto 6b
      // 61: ldc2_w 5495651762336165430
      // 64: lload 1
      // 65: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/cb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: athrow
      // 6b: aload 4
      // 6d: sipush 1371
      // 70: ldc2_w 1504256112899433658
      // 73: lload 1
      // 74: lxor
      // 75: invokedynamic h (IJ)I bsm=a/cb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: invokevirtual java/lang/StringBuilder.append (C)Ljava/lang/StringBuilder;
      // 7d: pop
      // 7e: goto 8b
      // 81: ldc2_w 5495651762336165430
      // 84: lload 1
      // 85: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/cb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: athrow
      // 8b: aload 4
      // 8d: aload 9
      // 8f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 92: pop
      // 93: iinc 7 1
      // 96: iload 3
      // 97: ifne 2a
      // 9a: aload 4
      // 9c: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 9f: areturn
      // try (41 -> 47): 48 a/Pl
      // try (43 -> 60): 61 a/Pl
   }

   public static String p(int[] var0) {
      long var1 = a ^ 44142926292559L;
      StringBuilder var4 = new StringBuilder();
      int[] var5 = var0;
      int var10000 = b<"D">(-2430122716371004590L, var1);
      int var6 = var5.length;
      int var3 = var10000;
      int var7 = 0;

      while (true) {
         if (var7 < var6) {
            int var8 = var5[var7];

            try {
               var10 = var4;
               if (var3 != 0) {
                  break;
               }

               var4.append((char)var8);
               var7++;
               if (var3 == 0) {
                  continue;
               }
            } catch (Pl var9) {
               throw b<"D">(var9, -2429885649096508363L, var1);
            }
         }

         var10 = var4;
         break;
      }

      return var10.toString();
   }

   public static int[] S(int[]... var0) {
      long var1 = a ^ 119499526979984L;
      int var10000 = b<"D">(8762244074121994745L, var1);
      int var4 = 0;
      int var3 = var10000;
      int[][] var5 = var0;
      int var6 = var5.length;
      int var7 = 0;

      while (true) {
         if (var7 < var6) {
            int[] var8 = var5[var7];
            var10000 = var4;
            if (var3 == 0) {
               break;
            }

            var4 += var8.length;
            var7++;
            if (var3 != 0) {
               continue;
            }
         }

         var10000 = var4;
         break;
      }

      int[] var18 = new int[var10000];
      var6 = 0;
      int[][] var20 = var0;
      int var21 = var20.length;
      int var9 = 0;

      while (true) {
         if (var9 < var21) {
            var23 = var20[var9];
            if (var3 == 0) {
               break;
            }

            int[] var10 = var23;
            int[] var11 = var10;
            int var12 = var11.length;
            int var13 = 0;

            label47: {
               while (var13 < var12) {
                  int var14 = var11[var13];

                  try {
                     var18[var6] = var14;
                     var6++;
                     if (var3 == 0) {
                        break label47;
                     }

                     var13++;
                     if (var3 == 0) {
                        break;
                     }
                  } catch (Pl var16) {
                     throw b<"D">(var16, 8761765627718523882L, var1);
                  }
               }

               var9++;
            }

            if (var3 != 0) {
               continue;
            }
         }

         var23 = var18;
         break;
      }

      try {
         if (b<"D">(8761893152340409833L, var1)) {
            b<"D">(++var3, 8762167139370183740L, var1);
         }

         return var23;
      } catch (Pl var15) {
         throw b<"D">(var15, 8761765627718523882L, var1);
      }
   }

   public static byte[] O(byte[]... var0) {
      long var1 = a ^ 89990960629596L;
      int var10000 = b<"D">(-47987119293552843L, var1);
      int var4 = 0;
      int var3 = var10000;
      byte[][] var5 = var0;
      int var6 = var5.length;
      int var7 = 0;

      while (true) {
         if (var7 < var6) {
            byte[] var8 = var5[var7];
            var10000 = var4;
            if (var3 == 0) {
               break;
            }

            var4 += var8.length;
            var7++;
            if (var3 != 0) {
               continue;
            }

            label62: {
               try {
                  if (b<"D">(-48341051843544283L, var1)) {
                     var22 = false;
                     break label62;
                  }
               } catch (Pl var16) {
                  throw b<"D">(var16, -48354197199561434L, var1);
               }

               var22 = true;
            }

            b<"D">(var22, -47879664145860320L, var1);
         }

         var10000 = var4;
         break;
      }

      byte[] var17 = new byte[var10000];
      var6 = 0;
      byte[][] var19 = var0;
      int var20 = var19.length;
      int var9 = 0;

      while (true) {
         if (var9 < var20) {
            byte[] var10 = var19[var9];
            var23 = var10;
            if (var3 == 0) {
               break;
            }

            byte[] var11 = var10;
            int var12 = var11.length;
            int var13 = 0;

            label45: {
               while (var13 < var12) {
                  byte var14 = var11[var13];

                  try {
                     var17[var6] = var14;
                     var6++;
                     if (var3 == 0) {
                        break label45;
                     }

                     var13++;
                     if (var3 == 0) {
                        break;
                     }
                  } catch (Pl var15) {
                     throw b<"D">(var15, -48354197199561434L, var1);
                  }
               }

               var9++;
            }

            if (var3 != 0) {
               continue;
            }
         }

         var23 = var17;
         break;
      }

      return var23;
   }

   public static int[] q(String var0) {
      int[] var1 = new int[var0.length()];
      int var2 = 0;

      try {
         while (var2 < var0.length()) {
            var1[var2] = var0.charAt(var2);
            var2++;
         }

         return var1;
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public static int[] m(int var0) {
      return q(String.valueOf(var0));
   }

   public static int[] V(long var0) {
      return q(String.valueOf(var0));
   }

   public static float i(double var0, double var2, double var4) {
      return (float)(var0 + (var2 - var0) * var4);
   }

   public static int j(float var0, float var1, double var2) {
      return (int)Math.floor(var1 + (var0 - var1) * Math.clamp(var2, 0.0, 1.0));
   }

   public static float u(float var0, float var1, float var2) {
      return (float)Math.floor(var1 + (var0 - var1) * Math.clamp(var2, 0.0F, 1.0F));
   }

   public static double O(double var0, double var2, double var4, double var6, double var8, double var10) {
      double var12 = var6 - var0;
      double var14 = var8 - var2;
      double var16 = var10 - var4;
      return Math.sqrt(var12 * var12 + var14 * var14 + var16 * var16);
   }

   public static float p(float var0, float var1, float var2, float var3) {
      return Math.min(Math.min(var0, var1), Math.min(var2, var3));
   }

   public static float U(float var0, float var1, float var2, float var3) {
      return Math.max(Math.max(var0, var1), Math.max(var2, var3));
   }

   public static long f(long var0, aZ var2) {
      return H(var0, var2.J());
   }

   public static double l(double var0) {
      long var2 = a ^ 18384928923271L;
      int var4 = b<"D">(7390057996998622958L, var2);
      double var10000 = var0;
      if (var4 != 0) {
         var0 %= 360.0;
         if (var0 < 0.0) {
            var0 += 360.0;
         }

         var10000 = var0;
      }

      return var10000;
   }

   public static long H(long var0, long var2) {
      long var4 = a ^ 42337848776022L;
      return (var0 - var2) / e;
   }

   public static int a(int[] param0, int[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/cb.a J
      // 003: ldc2_w 185086969356
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 4469209152597550693
      // 00b: lload 2
      // 00c: invokedynamic D (JJ)I bsm=a/cb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 0
      // 012: arraylength
      // 013: aload 1
      // 014: arraylength
      // 015: invokestatic java/lang/Math.min (II)I
      // 018: istore 5
      // 01a: istore 4
      // 01c: bipush 0
      // 01d: istore 6
      // 01f: iload 6
      // 021: iload 5
      // 023: if_icmpge 137
      // 026: aload 0
      // 027: iload 6
      // 029: iaload
      // 02a: istore 7
      // 02c: aload 1
      // 02d: iload 4
      // 02f: ifeq 138
      // 032: iload 6
      // 034: iaload
      // 035: istore 8
      // 037: iload 7
      // 039: iload 4
      // 03b: ifeq 09e
      // 03e: sipush 26019
      // 041: ldc2_w 6530659306755241475
      // 044: lload 2
      // 045: lxor
      // 046: invokedynamic h (IJ)I bsm=a/cb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: if_icmplt 09c
      // 04e: goto 05b
      // 051: ldc2_w 4468811004770491510
      // 054: lload 2
      // 055: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/cb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: athrow
      // 05b: iload 7
      // 05d: iload 4
      // 05f: ifeq 09e
      // 062: goto 06f
      // 065: ldc2_w 4468811004770491510
      // 068: lload 2
      // 069: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/cb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: athrow
      // 06f: sipush 24595
      // 072: ldc2_w 6780088731946759089
      // 075: lload 2
      // 076: lxor
      // 077: invokedynamic h (IJ)I bsm=a/cb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: if_icmpgt 09c
      // 07f: goto 08c
      // 082: ldc2_w 4468811004770491510
      // 085: lload 2
      // 086: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/cb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: athrow
      // 08c: iinc 7 32
      // 08f: goto 09c
      // 092: ldc2_w 4468811004770491510
      // 095: lload 2
      // 096: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/cb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: athrow
      // 09c: iload 8
      // 09e: iload 4
      // 0a0: ifeq 103
      // 0a3: sipush 26019
      // 0a6: ldc2_w 6530659306755241475
      // 0a9: lload 2
      // 0aa: lxor
      // 0ab: invokedynamic h (IJ)I bsm=a/cb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: if_icmplt 101
      // 0b3: goto 0c0
      // 0b6: ldc2_w 4468811004770491510
      // 0b9: lload 2
      // 0ba: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/cb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: athrow
      // 0c0: iload 8
      // 0c2: iload 4
      // 0c4: ifeq 103
      // 0c7: goto 0d4
      // 0ca: ldc2_w 4468811004770491510
      // 0cd: lload 2
      // 0ce: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/cb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: athrow
      // 0d4: sipush 24595
      // 0d7: ldc2_w 6780088731946759089
      // 0da: lload 2
      // 0db: lxor
      // 0dc: invokedynamic h (IJ)I bsm=a/cb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: if_icmpgt 101
      // 0e4: goto 0f1
      // 0e7: ldc2_w 4468811004770491510
      // 0ea: lload 2
      // 0eb: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/cb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: athrow
      // 0f1: iinc 8 32
      // 0f4: goto 101
      // 0f7: ldc2_w 4468811004770491510
      // 0fa: lload 2
      // 0fb: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/cb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: athrow
      // 101: iload 7
      // 103: iload 4
      // 105: ifeq 12e
      // 108: iload 8
      // 10a: if_icmpeq 12f
      // 10d: goto 11a
      // 110: ldc2_w 4468811004770491510
      // 113: lload 2
      // 114: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/cb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: athrow
      // 11a: iload 7
      // 11c: iload 8
      // 11e: invokestatic java/lang/Integer.compare (II)I
      // 121: goto 12e
      // 124: ldc2_w 4468811004770491510
      // 127: lload 2
      // 128: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/cb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: athrow
      // 12e: ireturn
      // 12f: iinc 6 1
      // 132: iload 4
      // 134: ifne 01f
      // 137: aload 0
      // 138: arraylength
      // 139: aload 1
      // 13a: arraylength
      // 13b: invokestatic java/lang/Integer.compare (II)I
      // 13e: ireturn
      // try (29 -> 38): 39 a/Pl
      // try (32 -> 46): 47 a/Pl
      // try (43 -> 57): 58 a/Pl
      // try (51 -> 63): 64 a/Pl
      // try (69 -> 77): 78 a/Pl
      // try (71 -> 85): 86 a/Pl
      // try (82 -> 96): 97 a/Pl
      // try (90 -> 102): 103 a/Pl
      // try (108 -> 112): 113 a/Pl
      // try (110 -> 120): 121 a/Pl
   }

   static {
      long var16 = a ^ 76633074998564L;
      a();
      Cipher var5;
      Cipher var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)(var16 << var6 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var11 = new long[6];
      int var8 = 0;
      String var9 = "DÈÞ~çð§ÌZØ~\u009aÄ8ÖJ{\u001c(Á\u0095Õ\u008fP+\fS\nÖ$Ùb";
      int var10 = "DÈÞ~çð§ÌZØ~\u009aÄ8ÖJ{\u001c(Á\u0095Õ\u008fP+\fS\nÖ$Ùb".length();
      byte var7 = 0;

      label61:
      while (true) {
         int var10001 = var7;
         var7 += 8;
         byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
         long[] var23 = var11;
         var10001 = var8++;
         long var28 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var32 = -1;

         while (true) {
            long var13 = var28;
            byte[] var15 = var5.doFinal(
               new byte[]{
                  (byte)(var13 >>> 56),
                  (byte)(var13 >>> 48),
                  (byte)(var13 >>> 40),
                  (byte)(var13 >>> 32),
                  (byte)(var13 >>> 24),
                  (byte)(var13 >>> 16),
                  (byte)(var13 >>> 8),
                  (byte)var13
               }
            );
            long var35 = (var15[0] & 255L) << 56
               | (var15[1] & 255L) << 48
               | (var15[2] & 255L) << 40
               | (var15[3] & 255L) << 32
               | (var15[4] & 255L) << 24
               | (var15[5] & 255L) << 16
               | (var15[6] & 255L) << 8
               | var15[7] & 255L;
            switch (var32) {
               case 0:
                  var23[var10001] = var35;
                  if (var7 >= var10) {
                     b = var11;
                     c = new ConcurrentHashMap();
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 7682494166145629325L;
                     byte[] var4 = var0.doFinal(
                        new byte[]{
                           (byte)(var2 >>> 56),
                           (byte)(var2 >>> 48),
                           (byte)(var2 >>> 40),
                           (byte)(var2 >>> 32),
                           (byte)(var2 >>> 24),
                           (byte)(var2 >>> 16),
                           (byte)(var2 >>> 8),
                           (byte)var2
                        }
                     );
                     long var31 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     byte var27 = -1;
                     e = var31;
                     A = new double[a<"h">(27642, 2928356123415815028L ^ var16)];
                     M = new float[a<"h">(30472, 8608029427589365639L ^ var16)];
                     int var18 = 0;

                     try {
                        while (var18 < A.length) {
                           A[var18] = Math.pow(10.0, var18);
                           var18++;
                        }
                     } catch (Pl var20) {
                        throw b<"D">(var20, -6544818263903303842L, var16);
                     }

                     var18 = 0;

                     try {
                        while (var18 < M.length) {
                           M[var18] = (float)Math.pow(10.0, var18);
                           var18++;
                        }

                        return;
                     } catch (Pl var19) {
                        throw b<"D">(var19, -6544818263903303842L, var16);
                     }
                  }
                  break;
               default:
                  var23[var10001] = var35;
                  if (var7 < var10) {
                     continue label61;
                  }

                  var9 = "w\u0014Åu\r\u0002Í\u001cX\n\u00adÒ\u008dÿ\"7";
                  var10 = "w\u0014Åu\r\u0002Í\u001cX\n\u00adÒ\u008dÿ\"7".length();
                  var7 = 0;
            }

            byte var26 = var7;
            var7 += 8;
            var12 = var9.substring(var26, var7).getBytes("ISO-8859-1");
            var23 = var11;
            var10001 = var8++;
            var28 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            var32 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 28068;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = c.get(var14);
      if (var10000 != null) {
         return (Integer)var10000;
      }

      byte[] var4 = new byte[]{
         (byte)(var1 >>> 56),
         (byte)(var1 >>> 48),
         (byte)(var1 >>> 40),
         (byte)(var1 >>> 32),
         (byte)(var1 >>> 24),
         (byte)(var1 >>> 16),
         (byte)(var1 >>> 8),
         (byte)var1
      };
      long var5 = b[var3];
      byte[] var7 = new byte[]{
         (byte)(var5 >>> 56),
         (byte)(var5 >>> 48),
         (byte)(var5 >>> 40),
         (byte)(var5 >>> 32),
         (byte)(var5 >>> 24),
         (byte)(var5 >>> 16),
         (byte)(var5 >>> 8),
         (byte)var5
      };
      Long var8 = Thread.currentThread().threadId();
      Object[] var9 = (Object[])d.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/cb", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = c.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int a(int var0, long var1, int var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/cb" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 10;
         case 1 -> 55;
         case 2 -> 48;
         case 3 -> 20;
         case 4 -> 46;
         case 5 -> 31;
         case 6 -> 49;
         case 7 -> 61;
         case 8 -> 52;
         case 9 -> 5;
         case 10 -> 51;
         case 11 -> 12;
         case 12 -> 22;
         case 13 -> 32;
         case 14 -> 41;
         case 15 -> 28;
         case 16 -> 37;
         case 17 -> 39;
         case 18 -> 58;
         case 19 -> 4;
         case 20 -> 18;
         case 21 -> 19;
         case 22 -> 23;
         case 23 -> 43;
         case 24 -> 15;
         case 25 -> 14;
         case 26 -> 45;
         case 27 -> 33;
         case 28 -> 34;
         case 29 -> 0;
         case 30 -> 60;
         case 31 -> 50;
         case 32 -> 56;
         case 33 -> 57;
         case 34 -> 63;
         case 35 -> 40;
         case 36 -> 25;
         case 37 -> 1;
         case 38 -> 59;
         case 39 -> 62;
         case 40 -> 27;
         case 41 -> 54;
         case 42 -> 38;
         case 43 -> 7;
         case 44 -> 44;
         case 45 -> 11;
         case 46 -> 13;
         case 47 -> 17;
         case 48 -> 35;
         case 49 -> 16;
         case 50 -> 42;
         case 51 -> 24;
         case 52 -> 26;
         case 53 -> 9;
         case 54 -> 30;
         case 55 -> 36;
         case 56 -> 8;
         case 57 -> 29;
         case 58 -> 6;
         case 59 -> 2;
         case 60 -> 3;
         case 61 -> 21;
         case 62 -> 47;
         default -> 53;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      f[0] = "q'4\u0019";
      f[1] = int.class;
      g[1] = "java/lang/Integer";
      f[2] = "<+\u0012l";
      f[3] = "B\u0016\"\u0004";
      f[4] = "SxU\u0006";
      f[5] = boolean.class;
      g[5] = "java/lang/Boolean";
      f[6] = void.class;
      g[6] = "java/lang/Void";
      f[7] = "\u001d\n/ p_\u0016\u0005>o\u0011Q\u001d\u000e:5";
      f[8] = "h\u001c2p\u001e\u0007<\u00184J6j4D0+\f\u0001jB($n";
      f[9] = "I #\u001be|\u001d$%!K\u0011\u0015x!@wzK~9O\u0015-E/dBhj\\|:!";
      f[10] = ";L\u0004Pm\"oH\u0002joOg\u0014\u0006\u000b\u007f$9\u0012\u001e\u0004\u001d";
      f[11] = "\u001a(\"\u007f\u001e\u0001\u001dl{\u007ft\u0017 n;4\u001a\f^.?+\no\u001c<)|\u0017\u0012[%z\"t";
      f[12] = "\u001f\u0006)%WcD\u0010uu-3&C%#Ke\u001aFh|VZ\u001cD }\u0012f\u0019\t\u007f`-";
      f[13] = "\u000f:SJ\u001b\u0005\b~\nJq\u000b5|J\u0001\u001f\bK<N\u001e\u000fk";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, cb.class.getClassLoader());
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  f[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(493478582223062L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(493478582223062L, 0L);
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
                  f[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(493478582223062L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 246 && var8 != 216 && var8 != 243 && var8 != 235) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 218) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'D') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 246) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 216) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 243) {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/cb" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
