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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class e {
   static final float d = 9.0F;
   static final float g = 0.96153843F;
   static final float R = 0.75F;
   static final float L = 0.5F;
   static final float D = 16.0F;
   static final float E = 0.96F;
   private static final vQ l;
   private static final vQ Y;
   private static final vQ i;
   private static final vQ p;
   private static final vQ A;
   private static final vQ s;
   private static final vQ a;
   private static final vQ e;
   private static final vQ K;
   private static final vQ q;
   private static final vQ c;
   private static final vQ x;
   private static final vQ T;
   private static final vQ S;
   private static final vQ t;
   private static final vQ Q;
   private static final vQ Z;
   private static final long b = odd.HT(MethodHandles.lookup().lookupClass());
   private static final Object[] f = new Object[34];
   private static final String[] h = new String[34];

   private e() {
   }

   static boolean O(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 1
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast a/jR
      // 11: astore 3
      // 12: pop
      // 13: getstatic a/e.b J
      // 16: lload 1
      // 17: lxor
      // 18: lstore 1
      // 19: ldc2_w -3857207164365001041
      // 1c: lload 1
      // 1d: invokedynamic ô (JJ)[Ljava/lang/String; bsm=a/e.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: astore 4
      // 24: aload 3
      // 25: aload 4
      // 27: ifnonnull 51
      // 2a: ldc2_w -3857820880287437966
      // 2d: lload 1
      // 2e: invokedynamic Ú (JJ)La/jR; bsm=a/e.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: if_acmpeq 89
      // 36: goto 43
      // 39: ldc2_w -3857062599587448501
      // 3c: lload 1
      // 3d: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/e.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: aload 3
      // 44: goto 51
      // 47: ldc2_w -3857062599587448501
      // 4a: lload 1
      // 4b: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/e.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: aload 4
      // 53: ifnonnull 7d
      // 56: ldc2_w -3857860873066013525
      // 59: lload 1
      // 5a: invokedynamic Ú (JJ)La/jR; bsm=a/e.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: if_acmpeq 89
      // 62: goto 6f
      // 65: ldc2_w -3857062599587448501
      // 68: lload 1
      // 69: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/e.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: aload 3
      // 70: goto 7d
      // 73: ldc2_w -3857062599587448501
      // 76: lload 1
      // 77: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/e.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: athrow
      // 7d: ldc2_w -3856838197478993902
      // 80: lload 1
      // 81: invokedynamic Ú (JJ)La/jR; bsm=a/e.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: if_acmpne 97
      // 89: bipush 1
      // 8a: goto 98
      // 8d: ldc2_w -3857062599587448501
      // 90: lload 1
      // 91: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/e.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: athrow
      // 97: bipush 0
      // 98: ireturn
      // try (21 -> 28): 29 a/Pl
      // try (24 -> 34): 35 a/Pl
      // try (39 -> 45): 46 a/Pl
      // try (41 -> 51): 52 a/Pl
      // try (56 -> 62): 62 a/Pl
   }

   static boolean w(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast a/jR
      // 07: astore 1
      // 08: dup
      // 09: bipush 1
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 2
      // 12: pop
      // 13: getstatic a/e.b J
      // 16: lload 2
      // 17: lxor
      // 18: lstore 2
      // 19: lload 2
      // 1a: dup2
      // 1b: ldc2_w 54634892934266
      // 1e: lxor
      // 1f: lstore 4
      // 21: pop2
      // 22: ldc2_w -2215721032902539881
      // 25: lload 2
      // 26: invokedynamic ô (JJ)[Ljava/lang/String; bsm=a/e.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: astore 6
      // 2d: aload 1
      // 2e: lload 4
      // 30: bipush 2
      // 31: anewarray 4
      // 34: dup_x2
      // 35: dup_x2
      // 36: pop
      // 37: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3a: bipush 1
      // 3b: swap
      // 3c: aastore
      // 3d: dup_x1
      // 3e: swap
      // 3f: bipush 0
      // 40: swap
      // 41: aastore
      // 42: ldc2_w -2215353715582464472
      // 45: lload 2
      // 46: invokedynamic ô (Ljava/lang/Object;JJ)Z bsm=a/e.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: aload 6
      // 4d: ifnonnull 88
      // 50: ifne 7a
      // 53: goto 60
      // 56: ldc2_w -2215584165629259149
      // 59: lload 2
      // 5a: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/e.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: athrow
      // 60: aload 1
      // 61: ldc2_w -2215666730974206025
      // 64: lload 2
      // 65: invokedynamic Ú (JJ)La/jR; bsm=a/e.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: if_acmpne 8b
      // 6d: goto 7a
      // 70: ldc2_w -2215584165629259149
      // 73: lload 2
      // 74: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/e.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: athrow
      // 7a: bipush 1
      // 7b: goto 88
      // 7e: ldc2_w -2215584165629259149
      // 81: lload 2
      // 82: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/e.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: athrow
      // 88: goto 8c
      // 8b: bipush 0
      // 8c: ireturn
      // try (27 -> 49): 50 a/Pl
      // try (48 -> 59): 60 a/Pl
      // try (54 -> 65): 66 a/Pl
   }

   static boolean G(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = b ^ var1;
      String[] var4 = a<"ô">(-1278697344261649770L, var1);

      try {
         int var10000 = a<"Ú">(-1277918243716876590L, var1)[((jR)var0[1]).ordinal()];
         if (var4 != null) {
            return (boolean)var10000;
         }

         switch (var10000) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
               return true;
         }
      } catch (Pl var5) {
         throw a<"ô">(var5, -1278561533675758222L, var1);
      }

      return false;
   }

   static boolean q(Object[] var0) {
      jR var3 = (jR)var0[0];
      long var1 = (Long)var0[1];
      var1 = b ^ var1;

      try {
         if (var3 == a<"Ú">(-119605336658027396L, var1)) {
            return true;
         }
      } catch (Pl var4) {
         throw a<"ô">(var4, -120191315528708761L, var1);
      }

      return false;
   }

   static @Nullable t a(Object[] var0) {
      long var2 = (Long)var0[0];
      boolean var1 = (Boolean)var0[2];
      var2 = b ^ var2;

      label155: {
         label156: {
            label157: {
               label158: {
                  try {
                     switch (a<"Ú">(7538958174031982606L, var2)[((jR)var0[1]).ordinal()]) {
                        case 1:
                        case 2:
                           break;
                        case 3:
                           break label158;
                        case 4:
                           break label157;
                        case 5:
                           break label155;
                        case 6:
                        case 7:
                        default:
                           return null;
                        case 8:
                           return Q;
                        case 9:
                           return l;
                        case 10:
                        case 11:
                           return q;
                        case 12:
                           return p;
                        case 13:
                        case 14:
                           return A;
                        case 15:
                           break label156;
                        case 16:
                           return T;
                     }
                  } catch (Pl var9) {
                     throw a<"ô">(var9, 7538337120309517230L, var2);
                  }

                  try {
                     if (var1) {
                        return Y;
                     }
                  } catch (Pl var8) {
                     throw a<"ô">(var8, 7538337120309517230L, var2);
                  }

                  return i;
               }

               try {
                  if (var1) {
                     return c;
                  }
               } catch (Pl var7) {
                  throw a<"ô">(var7, 7538337120309517230L, var2);
               }

               return x;
            }

            try {
               if (var1) {
                  return e;
               }
            } catch (Pl var6) {
               throw a<"ô">(var6, 7538337120309517230L, var2);
            }

            return K;
         }

         try {
            if (var1) {
               return s;
            }
         } catch (Pl var5) {
            throw a<"ô">(var5, 7538337120309517230L, var2);
         }

         return a;
      }

      try {
         if (var1) {
            return S;
         }
      } catch (Pl var4) {
         throw a<"ô">(var4, 7538337120309517230L, var2);
      }

      return Z;
   }

   static @Nullable t B(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Boolean
      // 07: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0a: istore 2
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast a/jR
      // 11: astore 1
      // 12: dup
      // 13: bipush 0
      // 14: aaload
      // 15: checkcast java/lang/Long
      // 18: invokevirtual java/lang/Long.longValue ()J
      // 1b: lstore 3
      // 1c: pop
      // 1d: getstatic a/e.b J
      // 20: lload 3
      // 21: lxor
      // 22: lstore 3
      // 23: lload 3
      // 24: dup2
      // 25: ldc2_w 29799505534336
      // 28: lxor
      // 29: lstore 5
      // 2b: pop2
      // 2c: ldc2_w -2134850857202776440
      // 2f: lload 3
      // 30: invokedynamic ô (JJ)[Ljava/lang/String; bsm=a/e.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: astore 7
      // 37: aload 1
      // 38: aload 7
      // 3a: ifnonnull 67
      // 3d: ldc2_w -2134970269773093720
      // 40: lload 3
      // 41: invokedynamic Ú (JJ)La/jR; bsm=a/e.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: if_acmpne 66
      // 49: goto 56
      // 4c: ldc2_w -2134713981523848852
      // 4f: lload 3
      // 50: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/e.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: getstatic a/e.t La/vQ;
      // 59: goto 8f
      // 5c: ldc2_w -2134713981523848852
      // 5f: lload 3
      // 60: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/e.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: aload 1
      // 67: iload 2
      // 68: lload 5
      // 6a: dup2_x2
      // 6b: pop2
      // 6c: bipush 3
      // 6d: anewarray 4
      // 70: dup_x1
      // 71: swap
      // 72: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 75: bipush 2
      // 76: swap
      // 77: aastore
      // 78: dup_x1
      // 79: swap
      // 7a: bipush 1
      // 7b: swap
      // 7c: aastore
      // 7d: dup_x2
      // 7e: dup_x2
      // 7f: pop
      // 80: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 83: bipush 0
      // 84: swap
      // 85: aastore
      // 86: ldc2_w -2135715222688127949
      // 89: lload 3
      // 8a: invokedynamic ô (Ljava/lang/Object;JJ)La/t; bsm=a/e.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: areturn
      // try (33 -> 40): 41 a/Pl
      // try (36 -> 47): 47 a/Pl
   }

   static {
      long var11 = b ^ 66944763726952L;
      a();
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var11 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var0 = new long[4];
      int var4 = 0;
      String var5 = "âç\u001eÁ¿ýATHod\u0018sÆ\u008a\u001c";
      int var6 = "âç\u001eÁ¿ýATHod\u0018sÆ\u008a\u001c".length();
      byte var3 = 0;

      label24:
      while (true) {
         int var10001 = var3;
         var3 += 8;
         byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
         long[] var14 = var0;
         var10001 = var4++;
         long var17 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var8 = var17;
            byte[] var10 = var1.doFinal(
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
            long var21 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var3 >= var6) {
                     l = a<"ô">(var0[3], a<"Ú">(1958570334764088490L, var11), 1958326690169153243L, var11);
                     Y = a<"ô">(var0[3], a<"Ú">(1958570334764088490L, var11), 1958326690169153243L, var11);
                     i = a<"ô">(var0[3], a<"Ú">(1959061460742392168L, var11), 1958326690169153243L, var11);
                     p = a<"ô">(var0[3], a<"Ú">(1958570334764088490L, var11), 1958326690169153243L, var11);
                     A = a<"ô">(var0[3], a<"Ú">(1958594490516808314L, var11), 1958326690169153243L, var11);
                     s = a<"ô">(var0[3], a<"Ú">(1958570334764088490L, var11), 1958326690169153243L, var11);
                     a = a<"ô">(var0[3], a<"Ú">(1958594490516808314L, var11), 1958326690169153243L, var11);
                     e = a<"ô">(var0[0], a<"Ú">(1958570334764088490L, var11), 1958326690169153243L, var11);
                     K = a<"ô">(var0[0], a<"Ú">(1959061460742392168L, var11), 1958326690169153243L, var11);
                     q = a<"ô">(var0[3], a<"Ú">(1958594490516808314L, var11), 1958326690169153243L, var11);
                     c = a<"ô">(var0[2], a<"Ú">(1958594490516808314L, var11), 1958326690169153243L, var11);
                     x = a<"ô">(var0[2], a<"Ú">(1958765875069669448L, var11), 1958326690169153243L, var11);
                     T = a<"ô">(var0[1], a<"Ú">(1958979234429977074L, var11), 1958326690169153243L, var11);
                     S = a<"ô">(var0[0], a<"Ú">(1958570334764088490L, var11), 1958326690169153243L, var11);
                     t = a<"ô">(var0[3], a<"Ú">(1958384348965744336L, var11), 1958326690169153243L, var11);
                     Q = a<"ô">(var0[3], a<"Ú">(1958081854219860627L, var11), 1958326690169153243L, var11);
                     Z = a<"ô">(var0[0], a<"Ú">(1959061460742392168L, var11), 1958326690169153243L, var11);
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var3 < var6) {
                     continue label24;
                  }

                  var5 = "óÔþ\u008dê®²Û½ª)Ýýª º";
                  var6 = "óÔþ\u008dê®²Û½ª)Ýýª º".length();
                  var3 = 0;
            }

            byte var16 = var3;
            var3 += 8;
            var7 = var5.substring(var16, var3).getBytes("ISO-8859-1");
            var14 = var0;
            var10001 = var4++;
            var17 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 33;
         case 1 -> 6;
         case 2 -> 59;
         case 3 -> 58;
         case 4 -> 38;
         case 5 -> 50;
         case 6 -> 43;
         case 7 -> 0;
         case 8 -> 49;
         case 9 -> 28;
         case 10 -> 24;
         case 11 -> 10;
         case 12 -> 39;
         case 13 -> 45;
         case 14 -> 20;
         case 15 -> 42;
         case 16 -> 18;
         case 17 -> 54;
         case 18 -> 21;
         case 19 -> 56;
         case 20 -> 36;
         case 21 -> 9;
         case 22 -> 48;
         case 23 -> 8;
         case 24 -> 30;
         case 25 -> 61;
         case 26 -> 14;
         case 27 -> 44;
         case 28 -> 51;
         case 29 -> 11;
         case 30 -> 40;
         case 31 -> 13;
         case 32 -> 23;
         case 33 -> 12;
         case 34 -> 52;
         case 35 -> 37;
         case 36 -> 15;
         case 37 -> 32;
         case 38 -> 4;
         case 39 -> 27;
         case 40 -> 55;
         case 41 -> 17;
         case 42 -> 7;
         case 43 -> 31;
         case 44 -> 26;
         case 45 -> 25;
         case 46 -> 19;
         case 47 -> 2;
         case 48 -> 22;
         case 49 -> 63;
         case 50 -> 62;
         case 51 -> 29;
         case 52 -> 47;
         case 53 -> 60;
         case 54 -> 53;
         case 55 -> 46;
         case 56 -> 57;
         case 57 -> 35;
         case 58 -> 5;
         case 59 -> 34;
         case 60 -> 1;
         case 61 -> 16;
         case 62 -> 41;
         default -> 3;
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

   private static void a() {
      f[0] = "\u00024tW";
      f[1] = "r\u000f";
      f[2] = "Y\u001f7\u0017";
      f[3] = "7\nr\u0001\u0003\u000fB*y\u000e\u0012@?2j\t\u001b\tW";
      f[4] = "5\u0005I";
      f[5] = "D:\u000bo";
      f[6] = "\u0019-Cr";
      f[7] = "x\u001e\u0007\u001e";
      f[8] = "X4K_";
      f[9] = long.class;
      h[9] = "java/lang/Long";
      f[10] = "}8]\"";
      f[11] = "&p\b/x\"SP\u0003 im2^\b+m7F";
      f[12] = boolean.class;
      h[12] = "java/lang/Boolean";
      f[13] = "3\u0006(\u0003>\u0018F&#\f/W'((\u0007+\rS";
      f[14] = "\u0019Sa";
      f[15] = "v\u001b/>U9}\u0014>q47v\u001f:+";
      f[16] = "([\t\u0017+N)_\u0010\u0012Y~\u0014\u0003K\u0014g]/\u0005\u001f\u0012a";
      f[17] = "fJ7fY5gN.c+\u0007Z\u0012ue\u0015&a\u0014!c\u0013";
      f[18] = "\u001b1Q}n\u0001\u001a5Hx\u001c\u0007'i\u0013~\"\u0012\u001coGx$";
      f[19] = "M~,\rE3O{`q\u001cQWbe\nL;T.c";
      f[20] = "%>\u001d@2\u0018\"j\u0019HYN\u001eb_^a\u001ac?\u0002\u00170'wh\bVb]u1\u0019\\Y";
      f[21] = "/R)\u0005CP~T!\u001b1T\u0010\u0001*\u0006]YkP,\u000eC";
      f[22] = "\u0001(>(\u007fB\u0000,'-\rQ=p|+3Q\u0006v(-5";
      f[23] = "\u000e]7D\u0006~\u000fY.AtS2\u0005uGJm\t\u0003!AL";
      f[24] = "$\r8y=! \u001d?kA\u001b\u001dHm{\"e'\bm:+Y";
      f[25] = "\u0003\u0018nQ\u001b6R\u001efOi\u0003<KmR\u0005?G\u001akZ\u001b";
      f[26] = "2MWE\u0001\u00065\u0019SMjP\t\u001bQ\u0011\u0013AnR\u0011M\u001792X\u0013R\u0012^{\u0018OVj";
      f[27] = "s2$)nkr6=,\u001cLOjf*\"xtl2,$";
      f[28] = "\\n~A#]\u000fs>XIfa-9F)\u0000\u001bb#\u001e%?\\*;\u001b3\u0004Z~=\u001dI\u0002\u001c/&O+Q\u0001o?%";
      f[29] = "\u0006i?\u001a*n\u0001=;\u0012A\u0016=5}\u0004yl@h M(Q\r`x\u000b%<_e}MA";
      f[30] = "Pnb[o>\u0001hjE\u001d\fo=aXq7\u0014lgPo";
      f[31] = "'\u0002[9VZ&\u0006B<$L\u001bZ\u0019:\u001aI \\M<\u001c";
      f[32] = "\u0001@\bxP\u0007PF\u0000f\"\">\u0013\u000b{N\u000eEB\rsP";
      f[33] = "0fN\u0016\u0000Qa`F\bru\u000f5M\u0015\u001eXtdK\u001d\u0000";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, e.class.getClassLoader());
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

      String var6 = h[var4];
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
            var12 = b(1100679789215834L, 0L);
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

      String var6 = h[var4];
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
            var23 = b(1100679789215834L, 0L);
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
            var23 = b(1100679789215834L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 240 && var8 != 'a' && var8 != 218 && var8 != 'x') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 232) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 244) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 240) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'a') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 218) {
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
         throw new RuntimeException("a/e" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
