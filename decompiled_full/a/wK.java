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

public class wK {
   public static final float f = (float) Math.PI;
   public static final float o = 180.0F / (float)Math.PI;
   public static final float i = (float) (Math.PI / 180.0);
   public static final float X = 1.0E-5F;
   private static final double M = 10430.378350470453;
   private static final double a = 0.16666666666666666;
   private static final int t;
   private static final double E;
   private static final float[] d;
   private static final double[] q;
   private static final double[] x;
   private static final long b = odd.Bb(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap e;
   private static final Map g = new HashMap(13);
   private static final long[] h;
   private static final ConcurrentMap j;
   private static final Map k;
   private static final Object[] l = new Object[7];
   private static final String[] m = new String[7];

   public static float s(double var0) {
      long var2 = b ^ 81967298582530L;
      return d[(int)((long)(var0 * 10430.378350470453) & b<"d">(20477, 3778159369942900981L ^ var2))];
   }

   public static float m(double var0) {
      long var2 = b ^ 123500055610697L;
      return d[(int)((long)(var0 * 10430.378350470453 + 16384.0) & b<"d">(20477, 3778112387744562622L ^ var2))];
   }

   public static int C(double param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/wK.b J
      // 03: ldc2_w 115811008727450
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 2704818862995327782
      // 0b: lload 2
      // 0c: invokedynamic Û (JJ)[La/AY; bsm=a/wK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: dload 0
      // 14: dconst_0
      // 15: aload 4
      // 17: ifnonnull 39
      // 1a: dcmpl
      // 1b: ifne 37
      // 1e: goto 2b
      // 21: ldc2_w 2704845520159491099
      // 24: lload 2
      // 25: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/wK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: athrow
      // 2b: bipush 0
      // 2c: ireturn
      // 2d: ldc2_w 2704845520159491099
      // 30: lload 2
      // 31: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/wK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: dload 0
      // 38: dconst_0
      // 39: dcmpl
      // 3a: aload 4
      // 3c: ifnonnull 50
      // 3f: ifle 53
      // 42: goto 4f
      // 45: ldc2_w 2704845520159491099
      // 48: lload 2
      // 49: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/wK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: bipush 1
      // 50: goto 54
      // 53: bipush -1
      // 54: ireturn
      // try (8 -> 14): 15 a/Pl
      // try (12 -> 21): 21 a/Pl
      // try (27 -> 31): 32 a/Pl
   }

   public static double F(double var0) {
      long var2 = (long)var0;

      double var10000;
      try {
         var10000 = var0;
         if (var0 < var2) {
            return var0 - (var2 - 1L);
         }
      } catch (Pl var4) {
         throw a(var4);
      }

      return var10000 - var2;
   }

   public static boolean W(float var0, float var1) {
      long var2 = b ^ 104309214215835L;
      AY[] var4 = c<"Û">(-7887977889214399449L, var2);

      try {
         float var6;
         int var10000 = (var6 = Math.abs(var1 - var0) - 1.0E-5F) == 0.0F ? 0 : (var6 < 0.0F ? -1 : 1);
         if (var4 != null) {
            return (boolean)var10000;
         }

         if (var10000 < 0) {
            return true;
         }
      } catch (Pl var5) {
         throw c<"Û">(var5, -7887846796653202662L, var2);
      }

      return false;
   }

   public static boolean K(double var0, double var2) {
      long var4 = b ^ 68941175007229L;
      AY[] var6 = c<"Û">(5471351876545586497L, var4);

      try {
         double var8;
         int var10000 = (var8 = Math.abs(var2 - var0) - 1.0E-5F) == 0.0 ? 0 : (var8 < 0.0 ? -1 : 1);
         if (var6 != null) {
            return (boolean)var10000;
         }

         if (var10000 < 0) {
            return true;
         }
      } catch (Pl var7) {
         throw c<"Û">(var7, 5471553918831929980L, var4);
      }

      return false;
   }

   public static float N(float var0, float var1, float var2) {
      return var1 + var0 * (var2 - var1);
   }

   public static double v(double var0, double var2, double var4) {
      return var2 + var0 * (var4 - var2);
   }

   public static double w(double var0, double var2, double var4) {
      return (var0 - var2) / (var4 - var2);
   }

   public static double W(double var0, double var2, double var4, double var6, double var8) {
      return v(w(var0, var2, var4), var6, var8);
   }

   public static long H(int var0, int var1, int var2) {
      long var3 = b ^ 119919246615158L;
      long var5 = var0 * a<"n">(1415, 7889023599086462177L ^ var3) ^ var2 * b<"d">(6908, 1083864242195582853L ^ var3) ^ var1;
      var5 = var5 * var5 * b<"d">(5923, 458127018803020380L ^ var3) + var5 * b<"d">(26893, 7109795588327554160L ^ var3);
      return var5 >> a<"n">(31567, 6857310883346029099L ^ var3);
   }

   public static float Q(float var0, float var1, float var2) {
      return var1 + var0 * Y(var2 - var1);
   }

   public static float B(float var0) {
      return var0 * var0 * var0;
   }

   public static float o(float var0, float var1) {
      return Y(var1 - var0);
   }

   public static float l(float var0, float var1) {
      return Math.abs(o(var0, var1));
   }

   public static double M(double var0, double var2, double var4) {
      return var0 * var0 + var2 * var2 + var4 * var4;
   }

   public static int A(int var0, int var1, int var2) {
      return Math.min(Math.max(var0, var1), var2);
   }

   public static long W(long var0, long var2, long var4) {
      return Math.min(Math.max(var0, var2), var4);
   }

   public static float v(float param0, float param1, float param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/wK.b J
      // 03: ldc2_w 82356046050977
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -2687996006979914723
      // 0b: lload 3
      // 0c: invokedynamic Û (JJ)[La/AY; bsm=a/wK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: fload 0
      // 14: aload 5
      // 16: ifnonnull 3a
      // 19: fload 1
      // 1a: fcmpg
      // 1b: ifge 39
      // 1e: goto 2b
      // 21: ldc2_w -2687900106342122720
      // 24: lload 3
      // 25: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/wK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: athrow
      // 2b: fload 1
      // 2c: goto 3e
      // 2f: ldc2_w -2687900106342122720
      // 32: lload 3
      // 33: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/wK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: fload 0
      // 3a: fload 2
      // 3b: invokestatic java/lang/Math.min (FF)F
      // 3e: freturn
      // try (8 -> 14): 15 a/Pl
      // try (11 -> 21): 21 a/Pl
   }

   public static double o(double param0, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/wK.b J
      // 03: ldc2_w 128372708189968
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w -3818084941338630740
      // 0c: lload 6
      // 0e: invokedynamic Û (JJ)[La/AY; bsm=a/wK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 8
      // 15: dload 0
      // 16: aload 8
      // 18: ifnonnull 3e
      // 1b: dload 2
      // 1c: dcmpg
      // 1d: ifge 3d
      // 20: goto 2e
      // 23: ldc2_w -3818041765684106607
      // 26: lload 6
      // 28: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/wK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: athrow
      // 2e: dload 2
      // 2f: goto 43
      // 32: ldc2_w -3818041765684106607
      // 35: lload 6
      // 37: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/wK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: dload 0
      // 3e: dload 4
      // 40: invokestatic java/lang/Math.min (DD)D
      // 43: dreturn
      // try (8 -> 14): 15 a/Pl
      // try (11 -> 21): 21 a/Pl
   }

   public static int P(int param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/wK.b J
      // 03: ldc2_w 66451075857391
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 1728299613033658707
      // 0b: lload 1
      // 0c: invokedynamic Û (JJ)[La/AY; bsm=a/wK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: iload 0
      // 12: sipush 32613
      // 15: ldc2_w 3286853947250689945
      // 18: lload 1
      // 19: lxor
      // 1a: invokedynamic n (IJ)I bsm=a/wK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f: irem
      // 20: istore 4
      // 22: astore 3
      // 23: iload 4
      // 25: aload 3
      // 26: ifnonnull 5b
      // 29: sipush 26236
      // 2c: ldc2_w 9046125881612230279
      // 2f: lload 1
      // 30: lxor
      // 31: invokedynamic n (IJ)I bsm=a/wK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: if_icmplt 59
      // 39: goto 46
      // 3c: ldc2_w 1728502170659452526
      // 3f: lload 1
      // 40: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/wK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: wide iinc 4 -360
      // 4c: goto 59
      // 4f: ldc2_w 1728502170659452526
      // 52: lload 1
      // 53: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/wK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: iload 4
      // 5b: aload 3
      // 5c: ifnonnull 91
      // 5f: sipush 11243
      // 62: ldc2_w 4667407805963244307
      // 65: lload 1
      // 66: lxor
      // 67: invokedynamic n (IJ)I bsm=a/wK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: if_icmpge 8f
      // 6f: goto 7c
      // 72: ldc2_w 1728502170659452526
      // 75: lload 1
      // 76: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/wK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: athrow
      // 7c: wide iinc 4 360
      // 82: goto 8f
      // 85: ldc2_w 1728502170659452526
      // 88: lload 1
      // 89: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/wK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: athrow
      // 8f: iload 4
      // 91: ireturn
      // try (16 -> 25): 26 a/Pl
      // try (19 -> 31): 32 a/Pl
      // try (37 -> 45): 46 a/Pl
      // try (39 -> 51): 52 a/Pl
   }

   public static float i(long var0) {
      long var2 = b ^ 43739017632376L;
      AY[] var10000 = c<"Û">(-5302077069242509116L, var2);
      float var5 = (float)(var0 % b<"d">(12219, 2619865550700413646L ^ var2));
      AY[] var4 = var10000;

      label37: {
         label36: {
            try {
               var8 = var5;
               if (var4 != null) {
                  break label37;
               }

               if (!(var5 >= 180.0F)) {
                  break label36;
               }
            } catch (Pl var7) {
               throw c<"Û">(var7, -5301928387676514311L, var2);
            }

            var5 -= 360.0F;
         }

         var8 = var5;
      }

      try {
         if (var4 != null) {
            return var8;
         }

         if (!(var8 < -180.0F)) {
            return var5;
         }
      } catch (Pl var6) {
         throw c<"Û">(var6, -5301928387676514311L, var2);
      }

      var5 += 360.0F;
      return var5;
   }

   public static float Y(float var0) {
      long var1 = b ^ 31367704615349L;
      AY[] var10000 = c<"Û">(8477471868988791561L, var1);
      float var4 = var0 % 360.0F;
      AY[] var3 = var10000;

      float var10001;
      label34: {
         label33: {
            try {
               var7 = var4;
               var10001 = 180.0F;
               if (var3 != null) {
                  break label34;
               }

               if (!(var4 >= 180.0F)) {
                  break label33;
               }
            } catch (Pl var6) {
               throw c<"Û">(var6, 8477744241437873204L, var1);
            }

            var4 -= 360.0F;
         }

         try {
            var7 = var4;
            if (var3 != null) {
               return var4;
            }

            var10001 = -180.0F;
         } catch (Pl var5) {
            throw c<"Û">(var5, 8477744241437873204L, var1);
         }
      }

      if (var7 < var10001) {
         var4 += 360.0F;
      }

      return var4;
   }

   public static double s(double var0) {
      double var2 = var0 % 360.0;
      if (var2 >= 180.0) {
         var2 -= 360.0;
      }

      if (var2 < -180.0) {
         var2 += 360.0;
      }

      return var2;
   }

   public static double H(double param0, double param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/wK.b J
      // 003: ldc2_w 31332910401828
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 61332501477627
      // 00f: lxor
      // 010: lstore 6
      // 012: pop2
      // 013: ldc2_w -1930065910317773928
      // 016: lload 4
      // 018: invokedynamic Û (JJ)[La/AY; bsm=a/wK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: dload 2
      // 01e: dload 2
      // 01f: dmul
      // 020: dload 0
      // 021: dload 0
      // 022: dmul
      // 023: dadd
      // 024: dstore 9
      // 026: astore 8
      // 028: dload 9
      // 02a: aload 8
      // 02c: ifnonnull 053
      // 02f: invokestatic java/lang/Double.isNaN (D)Z
      // 032: ifeq 052
      // 035: goto 043
      // 038: ldc2_w -1929792988312107867
      // 03b: lload 4
      // 03d: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/wK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: athrow
      // 043: ldc2_w NaN
      // 046: dreturn
      // 047: ldc2_w -1929792988312107867
      // 04a: lload 4
      // 04c: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/wK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: athrow
      // 052: dload 0
      // 053: dconst_0
      // 054: dcmpg
      // 055: aload 8
      // 057: ifnonnull 06c
      // 05a: ifge 06f
      // 05d: goto 06b
      // 060: ldc2_w -1929792988312107867
      // 063: lload 4
      // 065: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/wK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: athrow
      // 06b: bipush 1
      // 06c: goto 070
      // 06f: bipush 0
      // 070: istore 11
      // 072: iload 11
      // 074: aload 8
      // 076: ifnonnull 090
      // 079: ifeq 08d
      // 07c: goto 08a
      // 07f: ldc2_w -1929792988312107867
      // 082: lload 4
      // 084: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/wK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: athrow
      // 08a: dload 0
      // 08b: dneg
      // 08c: dstore 0
      // 08d: dload 2
      // 08e: dconst_0
      // 08f: dcmpg
      // 090: aload 8
      // 092: ifnonnull 0a7
      // 095: ifge 0aa
      // 098: goto 0a6
      // 09b: ldc2_w -1929792988312107867
      // 09e: lload 4
      // 0a0: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/wK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: athrow
      // 0a6: bipush 1
      // 0a7: goto 0ab
      // 0aa: bipush 0
      // 0ab: istore 12
      // 0ad: iload 12
      // 0af: aload 8
      // 0b1: ifnonnull 0cb
      // 0b4: ifeq 0c8
      // 0b7: goto 0c5
      // 0ba: ldc2_w -1929792988312107867
      // 0bd: lload 4
      // 0bf: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/wK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: athrow
      // 0c5: dload 2
      // 0c6: dneg
      // 0c7: dstore 2
      // 0c8: dload 0
      // 0c9: dload 2
      // 0ca: dcmpl
      // 0cb: aload 8
      // 0cd: ifnonnull 0e2
      // 0d0: ifle 0e5
      // 0d3: goto 0e1
      // 0d6: ldc2_w -1929792988312107867
      // 0d9: lload 4
      // 0db: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/wK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: athrow
      // 0e1: bipush 1
      // 0e2: goto 0e6
      // 0e5: bipush 0
      // 0e6: istore 13
      // 0e8: iload 13
      // 0ea: ifeq 0f5
      // 0ed: dload 2
      // 0ee: dstore 14
      // 0f0: dload 0
      // 0f1: dstore 2
      // 0f2: dload 14
      // 0f4: dstore 0
      // 0f5: lload 6
      // 0f7: dload 9
      // 0f9: bipush 2
      // 0fa: anewarray 4
      // 0fd: dup_x2
      // 0fe: dup_x2
      // 0ff: pop
      // 100: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 103: bipush 1
      // 104: swap
      // 105: aastore
      // 106: dup_x2
      // 107: dup_x2
      // 108: pop
      // 109: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10c: bipush 0
      // 10d: swap
      // 10e: aastore
      // 10f: invokestatic a/wK.C ([Ljava/lang/Object;)D
      // 112: dstore 14
      // 114: dload 2
      // 115: dload 14
      // 117: dmul
      // 118: dstore 2
      // 119: dload 0
      // 11a: dload 14
      // 11c: dmul
      // 11d: dstore 0
      // 11e: getstatic a/wK.E D
      // 121: dload 0
      // 122: dadd
      // 123: dstore 16
      // 125: dload 16
      // 127: invokestatic java/lang/Double.doubleToRawLongBits (D)J
      // 12a: l2i
      // 12b: istore 18
      // 12d: getstatic a/wK.q [D
      // 130: iload 18
      // 132: daload
      // 133: dstore 19
      // 135: getstatic a/wK.x [D
      // 138: iload 18
      // 13a: daload
      // 13b: dstore 21
      // 13d: dload 16
      // 13f: getstatic a/wK.E D
      // 142: dsub
      // 143: dstore 23
      // 145: dload 0
      // 146: dload 21
      // 148: dmul
      // 149: dload 2
      // 14a: dload 23
      // 14c: dmul
      // 14d: dsub
      // 14e: dstore 25
      // 150: ldc2_w 6.0
      // 153: dload 25
      // 155: dload 25
      // 157: dmul
      // 158: dadd
      // 159: dload 25
      // 15b: dmul
      // 15c: ldc2_w 0.16666666666666666
      // 15f: dmul
      // 160: dstore 27
      // 162: dload 19
      // 164: dload 27
      // 166: dadd
      // 167: dstore 29
      // 169: iload 13
      // 16b: aload 8
      // 16d: ifnonnull 18b
      // 170: ifeq 189
      // 173: goto 181
      // 176: ldc2_w -1929792988312107867
      // 179: lload 4
      // 17b: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/wK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: athrow
      // 181: ldc2_w 1.5707963267948966
      // 184: dload 29
      // 186: dsub
      // 187: dstore 29
      // 189: iload 12
      // 18b: aload 8
      // 18d: ifnonnull 1ab
      // 190: ifeq 1a9
      // 193: goto 1a1
      // 196: ldc2_w -1929792988312107867
      // 199: lload 4
      // 19b: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/wK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0: athrow
      // 1a1: ldc2_w 3.141592653589793
      // 1a4: dload 29
      // 1a6: dsub
      // 1a7: dstore 29
      // 1a9: iload 11
      // 1ab: ifeq 1b3
      // 1ae: dload 29
      // 1b0: dneg
      // 1b1: dstore 29
      // 1b3: dload 29
      // 1b5: dreturn
      // try (22 -> 27): 28 a/Pl
      // try (25 -> 34): 34 a/Pl
      // try (39 -> 44): 45 a/Pl
      // try (53 -> 57): 58 a/Pl
      // try (68 -> 71): 72 a/Pl
      // try (80 -> 84): 85 a/Pl
      // try (95 -> 98): 99 a/Pl
      // try (185 -> 189): 190 a/Pl
      // try (199 -> 202): 203 a/Pl
   }

   private static double C(Object[] var0) {
      double var3 = (Double)var0[1];
      long var1 = (Long)var0[0];
      var1 = b ^ var1;
      double var5 = 0.5 * var3;
      long var7 = Double.doubleToRawLongBits(var3);
      var7 = b<"d">(6065, 2358662940336143732L ^ var1) - (var7 >> 1);
      var3 = Double.longBitsToDouble(var7);
      return var3 * (1.5 - var5 * var3 * var3);
   }

   static {
      long var22 = b ^ 21684275487695L;
      a();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var22 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var17 = new long[8];
      int var14 = 0;
      String var15 = "©B§'¹þJ\u0018\r\u0000Þt\u0005.ú\u0000\u0017ñð\u0016ç²ý¿Å07\u00180Òë\u0090é\u008bû\u001cvFrtvOU\u0084\u0093\\\u0093a";
      int var16 = "©B§'¹þJ\u0018\r\u0000Þt\u0005.ú\u0000\u0017ñð\u0016ç²ý¿Å07\u00180Òë\u0090é\u008bû\u001cvFrtvOU\u0084\u0093\\\u0093a".length();
      byte var13 = 0;

      label73:
      while (true) {
         int var10001 = var13;
         var13 += 8;
         byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
         long[] var31 = var17;
         var10001 = var14++;
         long var39 = (var18[0] & 255L) << 56
            | (var18[1] & 255L) << 48
            | (var18[2] & 255L) << 40
            | (var18[3] & 255L) << 32
            | (var18[4] & 255L) << 24
            | (var18[5] & 255L) << 16
            | (var18[6] & 255L) << 8
            | var18[7] & 255L;
         byte var44 = -1;

         while (true) {
            long var19 = var39;
            byte[] var21 = var11.doFinal(
               new byte[]{
                  (byte)(var19 >>> 56),
                  (byte)(var19 >>> 48),
                  (byte)(var19 >>> 40),
                  (byte)(var19 >>> 32),
                  (byte)(var19 >>> 24),
                  (byte)(var19 >>> 16),
                  (byte)(var19 >>> 8),
                  (byte)var19
               }
            );
            long var49 = (var21[0] & 255L) << 56
               | (var21[1] & 255L) << 48
               | (var21[2] & 255L) << 40
               | (var21[3] & 255L) << 32
               | (var21[4] & 255L) << 24
               | (var21[5] & 255L) << 16
               | (var21[6] & 255L) << 8
               | var21[7] & 255L;
            switch (var44) {
               case 0:
                  var31[var10001] = var49;
                  if (var13 >= var16) {
                     c = var17;
                     e = new ConcurrentHashMap();
                     t = a<"n">(4374, var22 ^ 8952176289034891720L);
                     k = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var22 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[7];
                     int var3 = 0;
                     String var4 = "\u0084\u0096ÔG?âuý ü\rV\u000ee\rAµætïOhû±Q9\u009c=Cà\u009c\u0000(\u000e&ÉÒ\u000b\"§";
                     int var5 = "\u0084\u0096ÔG?âuý ü\rV\u000ee\rAµætïOhû±Q9\u009c=Cà\u009c\u0000(\u000e&ÉÒ\u000b\"§".length();
                     byte var2 = 0;

                     label57:
                     while (true) {
                        int var36 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var36, var2).getBytes("ISO-8859-1");
                        long[] var33 = var6;
                        var36 = var3++;
                        long var42 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var47 = -1;

                        while (true) {
                           long var8 = var42;
                           byte[] var10 = var0.doFinal(
                              new byte[]{
                                 (byte)(var8 >>> 56),
                                 (byte)(var8 >>> 48),
                                 (byte)(var8 >>> 40),
                                 (byte)(var8 >>> 32),
                                 (byte)(var8 >>> 24),
                                 (byte)(var8 >>> 16),
                                 (byte)(var8 >>> 8),
                                 (byte)var8
                              }
                           );
                           var49 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var47) {
                              case 0:
                                 var33[var36] = var49;
                                 if (var2 >= var5) {
                                    h = var6;
                                    j = new ConcurrentHashMap();
                                    E = Double.longBitsToDouble(b<"d">(12038, 6130048362680482759L ^ var22));
                                    d = new float[a<"n">(8428, 2150429709375782966L ^ var22)];
                                    q = new double[a<"n">(24305, 1516201829337546280L ^ var22)];
                                    x = new double[a<"n">(24305, 1516201829337546280L ^ var22)];
                                    int var24 = 0;

                                    try {
                                       while (var24 < d.length) {
                                          d[var24] = (float)Math.sin(var24 / 10430.378350470453);
                                          var24++;
                                       }
                                    } catch (Pl var27) {
                                       throw c<"Û">(var27, -3468633421341184434L, var22);
                                    }

                                    for (int var30 = 0; var30 < a<"n">(24305, 1516201829337546280L ^ var22); var30++) {
                                       double var25 = Math.asin(var30 / 256.0);
                                       x[var30] = Math.cos(var25);
                                       q[var30] = var25;
                                    }

                                    return;
                                 }
                                 break;
                              default:
                                 var33[var36] = var49;
                                 if (var2 < var5) {
                                    continue label57;
                                 }

                                 var4 = "\b\u000f\u001fTìNj¼Tzµp5!ºÑ";
                                 var5 = "\b\u000f\u001fTìNj¼Tzµp5!ºÑ".length();
                                 var2 = 0;
                           }

                           byte var38 = var2;
                           var2 += 8;
                           var7 = var4.substring(var38, var2).getBytes("ISO-8859-1");
                           var33 = var6;
                           var36 = var3++;
                           var42 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var47 = 0;
                        }
                     }
                  }
                  break;
               default:
                  var31[var10001] = var49;
                  if (var13 < var16) {
                     continue label73;
                  }

                  var15 = "\u0019ë\u008b\u0014Ôêq\u0014u÷\u0018¨±ª\u008cÀ";
                  var16 = "\u0019ë\u008b\u0014Ôêq\u0014u÷\u0018¨±ª\u008cÀ".length();
                  var13 = 0;
            }

            byte var35 = var13;
            var13 += 8;
            var18 = var15.substring(var35, var13).getBytes("ISO-8859-1");
            var31 = var17;
            var10001 = var14++;
            var39 = (var18[0] & 255L) << 56
               | (var18[1] & 255L) << 48
               | (var18[2] & 255L) << 40
               | (var18[3] & 255L) << 32
               | (var18[4] & 255L) << 24
               | (var18[5] & 255L) << 16
               | (var18[6] & 255L) << 8
               | var18[7] & 255L;
            var44 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 12038;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = e.get(var14);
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
      long var5 = c[var3];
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
      Object[] var9 = (Object[])g.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            g.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/wK", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = e.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/wK" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 6937;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = j.get(var14);
      if (var10000 != null) {
         return (Long)var10000;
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
      long var5 = h[var3];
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
      Object[] var9 = (Object[])k.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            k.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/wK", var15);
      }

      long var16 = (var10[0] & 255L) << 56
         | (var10[1] & 255L) << 48
         | (var10[2] & 255L) << 40
         | (var10[3] & 255L) << 32
         | (var10[4] & 255L) << 24
         | (var10[5] & 255L) << 16
         | (var10[6] & 255L) << 8
         | var10[7] & 255L;
      Long var17 = var16;
      var10000 = j.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Long)var10000;
   }

   private static long a(int var0, long var1, long var3, int var5, long var6) {
      if (var0 == var5 && var1 == var6) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static long b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/wK" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (m[var4] != null) {
         return var4;
      }

      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 53;
         case 1 -> 45;
         case 2 -> 22;
         case 3 -> 18;
         case 4 -> 52;
         case 5 -> 62;
         case 6 -> 56;
         case 7 -> 35;
         case 8 -> 34;
         case 9 -> 50;
         case 10 -> 32;
         case 11 -> 42;
         case 12 -> 31;
         case 13 -> 60;
         case 14 -> 46;
         case 15 -> 30;
         case 16 -> 0;
         case 17 -> 16;
         case 18 -> 4;
         case 19 -> 7;
         case 20 -> 3;
         case 21 -> 38;
         case 22 -> 51;
         case 23 -> 13;
         case 24 -> 29;
         case 25 -> 28;
         case 26 -> 26;
         case 27 -> 54;
         case 28 -> 11;
         case 29 -> 43;
         case 30 -> 33;
         case 31 -> 27;
         case 32 -> 6;
         case 33 -> 37;
         case 34 -> 57;
         case 35 -> 47;
         case 36 -> 41;
         case 37 -> 24;
         case 38 -> 44;
         case 39 -> 49;
         case 40 -> 61;
         case 41 -> 55;
         case 42 -> 15;
         case 43 -> 14;
         case 44 -> 12;
         case 45 -> 2;
         case 46 -> 17;
         case 47 -> 8;
         case 48 -> 36;
         case 49 -> 48;
         case 50 -> 20;
         case 51 -> 19;
         case 52 -> 58;
         case 53 -> 10;
         case 54 -> 63;
         case 55 -> 23;
         case 56 -> 25;
         case 57 -> 9;
         case 58 -> 5;
         case 59 -> 39;
         case 60 -> 40;
         case 61 -> 1;
         case 62 -> 21;
         default -> 59;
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

      m[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      l[0] = "\u000e\u007f-\u001e";
      l[1] = "sQ\t2";
      l[2] = "0\u0017EL";
      l[3] = "6\u0004\u001cD2NV";
      l[4] = "th8y'\u0014\u007fg)6F\u001atl-l";
      l[5] = "\u001aO@Q4DR\u0014Y\bR]#\u0012\u0000\u0019-][O]\t0#";
      l[6] = "I \u0000ACtT(\u0010 U\f\u0016z@OCa^&\u0017Y<5\u0017r\u001f_Q}K%\t ";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = l[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(m[var4], false, wK.class.getClassLoader());
            l[var4] = var5;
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
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = m[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            l[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  l[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(310835655483568L, 0L);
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
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = m[var4];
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
            l[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(310835655483568L, 0L);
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
                  l[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(310835655483568L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'N' && var8 != 193 && var8 != 199 && var8 != 'V') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)l[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 206) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 219) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)l[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'N') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 193) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 199) {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/wK" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
