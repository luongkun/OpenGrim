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
import java.util.List;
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
import org.jspecify.annotations.Nullable;

public class Tg {
   private static final long a = odd.sp(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[8];
   private static final String[] f = new String[8];

   public static @Nullable ne n(List<mz> param0, int param1, int param2, mz param3, mz param4, iK param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Tg.a J
      // 003: ldc2_w 138821751733665
      // 006: lxor
      // 007: lstore 6
      // 009: ldc2_w 340817389342867341
      // 00c: lload 6
      // 00e: invokedynamic I (JJ)Z bsm=a/Tg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: istore 8
      // 015: aload 0
      // 016: ifnull 0b2
      // 019: iload 1
      // 01a: iload 8
      // 01c: ifeq 052
      // 01f: goto 02d
      // 022: ldc2_w 340789162834780007
      // 025: lload 6
      // 027: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Tg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: athrow
      // 02d: iflt 0b2
      // 030: goto 03e
      // 033: ldc2_w 340789162834780007
      // 036: lload 6
      // 038: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Tg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: athrow
      // 03e: aload 0
      // 03f: invokeinterface java/util/List.isEmpty ()Z 1
      // 044: goto 052
      // 047: ldc2_w 340789162834780007
      // 04a: lload 6
      // 04c: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Tg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: athrow
      // 052: ifne 0b2
      // 055: aload 3
      // 056: ifnull 0b2
      // 059: goto 067
      // 05c: ldc2_w 340789162834780007
      // 05f: lload 6
      // 061: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Tg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: athrow
      // 067: iload 2
      // 068: iflt 0b2
      // 06b: goto 079
      // 06e: ldc2_w 340789162834780007
      // 071: lload 6
      // 073: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Tg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: athrow
      // 079: aload 4
      // 07b: ifnull 0b2
      // 07e: goto 08c
      // 081: ldc2_w 340789162834780007
      // 084: lload 6
      // 086: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Tg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: athrow
      // 08c: aload 5
      // 08e: iload 8
      // 090: ifeq 0c1
      // 093: goto 0a1
      // 096: ldc2_w 340789162834780007
      // 099: lload 6
      // 09b: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Tg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: athrow
      // 0a1: ifnonnull 0bf
      // 0a4: goto 0b2
      // 0a7: ldc2_w 340789162834780007
      // 0aa: lload 6
      // 0ac: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Tg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: athrow
      // 0b2: aconst_null
      // 0b3: areturn
      // 0b4: ldc2_w 340789162834780007
      // 0b7: lload 6
      // 0b9: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Tg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: aload 5
      // 0c1: invokevirtual a/iK.C ()La/GH;
      // 0c4: astore 9
      // 0c6: aload 9
      // 0c8: aload 0
      // 0c9: invokevirtual a/GH.m (Ljava/util/List;)Ljava/lang/foreign/MemorySegment;
      // 0cc: astore 10
      // 0ce: aload 9
      // 0d0: iload 1
      // 0d1: i2d
      // 0d2: invokevirtual a/GH.r (D)La/GH;
      // 0d5: iload 2
      // 0d6: i2d
      // 0d7: invokevirtual a/GH.r (D)La/GH;
      // 0da: aload 3
      // 0db: invokevirtual a/GH.f (La/mz;)La/GH;
      // 0de: aload 4
      // 0e0: invokevirtual a/GH.f (La/mz;)La/GH;
      // 0e3: pop
      // 0e4: aload 5
      // 0e6: aload 9
      // 0e8: invokevirtual a/iK.s (La/GH;)V
      // 0eb: aload 9
      // 0ed: aload 9
      // 0ef: invokevirtual a/GH.u ()I
      // 0f2: aload 9
      // 0f4: invokevirtual a/GH.K ()Ljava/lang/foreign/MemorySegment;
      // 0f7: aload 10
      // 0f9: aload 0
      // 0fa: invokeinterface java/util/List.size ()I 1
      // 0ff: invokestatic a/vI.t (ILjava/lang/foreign/MemorySegment;Ljava/lang/foreign/MemorySegment;I)I
      // 102: invokevirtual a/GH.I (I)I
      // 105: istore 11
      // 107: iload 11
      // 109: ifne 11b
      // 10c: aconst_null
      // 10d: goto 169
      // 110: ldc2_w 340789162834780007
      // 113: lload 6
      // 115: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Tg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: athrow
      // 11b: new a/ne
      // 11e: dup
      // 11f: aload 9
      // 121: bipush 0
      // 122: invokevirtual a/GH.R (I)La/mz;
      // 125: aload 9
      // 127: bipush 3
      // 128: invokevirtual a/GH.R (I)La/mz;
      // 12b: aload 9
      // 12d: sipush 9156
      // 130: ldc2_w 1640513275426893270
      // 133: lload 6
      // 135: lxor
      // 136: invokedynamic h (IJ)I bsm=a/Tg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: invokevirtual a/GH.Q (I)D
      // 13e: aload 9
      // 140: sipush 9025
      // 143: ldc2_w 6726864562653621584
      // 146: lload 6
      // 148: lxor
      // 149: invokedynamic h (IJ)I bsm=a/Tg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: invokevirtual a/GH.Q (I)D
      // 151: d2i
      // 152: aload 9
      // 154: sipush 8989
      // 157: ldc2_w 4965588696017399053
      // 15a: lload 6
      // 15c: lxor
      // 15d: invokedynamic h (IJ)I bsm=a/Tg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: invokevirtual a/GH.Q (I)D
      // 165: d2i
      // 166: invokespecial a/ne.<init> (La/mz;La/mz;DII)V
      // 169: astore 12
      // 16b: aload 9
      // 16d: iload 8
      // 16f: ifeq 185
      // 172: ifnull 188
      // 175: goto 183
      // 178: ldc2_w 340789162834780007
      // 17b: lload 6
      // 17d: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Tg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: athrow
      // 183: aload 9
      // 185: invokevirtual a/GH.close ()V
      // 188: aload 12
      // 18a: areturn
      // 18b: astore 10
      // 18d: iload 8
      // 18f: ifeq 1aa
      // 192: aload 9
      // 194: ifnull 1b6
      // 197: goto 1a5
      // 19a: ldc2_w 340789162834780007
      // 19d: lload 6
      // 19f: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Tg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: athrow
      // 1a5: aload 9
      // 1a7: invokevirtual a/GH.close ()V
      // 1aa: goto 1b6
      // 1ad: astore 11
      // 1af: aload 10
      // 1b1: aload 11
      // 1b3: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 1b6: aload 10
      // 1b8: athrow
      // try (106 -> 110): 110 java/lang/Throwable
      // try (61 -> 69): 69 java/lang/Throwable
      // try (53 -> 62): 63 java/lang/Throwable
      // try (46 -> 56): 57 java/lang/Throwable
      // try (39 -> 48): 49 java/lang/Throwable
      // try (32 -> 41): 42 java/lang/Throwable
      // try (31 -> 34): 35 java/lang/Throwable
      // try (18 -> 26): 27 java/lang/Throwable
      // try (10 -> 19): 20 java/lang/Throwable
      // try (8 -> 13): 14 java/lang/Throwable
      // try (76 -> 147): 160 java/lang/Throwable
      // try (161 -> 165): 166 java/lang/Throwable
      // try (147 -> 151): 152 java/lang/Throwable
      // try (170 -> 172): 173 java/lang/Throwable
   }

   public static double x(mz var0, @Nullable mz var1, mz var2, mz var3, int var4) {
      long var5 = a ^ 10414667181329L;
      boolean var10000 = b<"I">(6055833677776416573L, var5);
      GH var8 = GH.E();
      boolean var7 = var10000;

      double var9;
      try {
         boolean var10001;
         label63: {
            try {
               var17 = var8.f(var0);
               if (var1 != null) {
                  var10001 = true;
                  break label63;
               }
            } catch (Throwable var14) {
               throw b<"I">(var14, 6055880011866083287L, var5);
            }

            var10001 = false;
         }

         label72: {
            label71: {
               try {
                  var18 = var17.N(var10001);
                  var20 = var1;
                  if (!var7) {
                     break label72;
                  }

                  if (var1 == null) {
                     break label71;
                  }
               } catch (Throwable var15) {
                  throw b<"I">(var15, 6055880011866083287L, var5);
               }

               var20 = var1;
               break label72;
            }

            var20 = mz.g;
         }

         var18.f(var20).f(var2).f(var3).r(var4);
         var8.I(vI.h(var8.K()));
         var9 = var8.Q(0);
      } catch (Throwable var16) {
         try {
            if (!var7 || var8 == null) {
               throw var16;
            }
         } catch (Throwable var12) {
            throw b<"I">(var12, 6055880011866083287L, var5);
         }

         try {
            var8.close();
         } catch (Throwable var11) {
            var16.addSuppressed(var11);
         }

         throw var16;
      }

      label55: {
         try {
            var19 = var8;
            if (!var7) {
               break label55;
            }

            if (var8 == null) {
               return var9;
            }
         } catch (Throwable var13) {
            throw b<"I">(var13, 6055880011866083287L, var5);
         }

         var19 = var8;
      }

      var19.close();
      return var9;
   }

   public static boolean G(List<mz> param0, int param1, int param2, mz param3, mz param4, mz param5, bf param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Tg.a J
      // 03: ldc2_w 99467066107799
      // 06: lxor
      // 07: lstore 7
      // 09: ldc2_w -7022101549833138634
      // 0c: lload 7
      // 0e: invokedynamic I (JJ)Z bsm=a/Tg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: istore 9
      // 15: aload 0
      // 16: invokeinterface java/util/List.isEmpty ()Z 1
      // 1b: iload 9
      // 1d: ifne 32
      // 20: ifeq 33
      // 23: goto 31
      // 26: ldc2_w -7022064240214719151
      // 29: lload 7
      // 2b: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Tg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: athrow
      // 31: bipush 0
      // 32: ireturn
      // 33: aload 6
      // 35: invokestatic a/GH.f (La/bf;)La/GH;
      // 38: astore 10
      // 3a: aload 10
      // 3c: aload 0
      // 3d: invokevirtual a/GH.m (Ljava/util/List;)Ljava/lang/foreign/MemorySegment;
      // 40: astore 11
      // 42: aload 10
      // 44: iload 1
      // 45: i2d
      // 46: invokevirtual a/GH.r (D)La/GH;
      // 49: iload 2
      // 4a: i2d
      // 4b: invokevirtual a/GH.r (D)La/GH;
      // 4e: aload 3
      // 4f: invokevirtual a/GH.f (La/mz;)La/GH;
      // 52: aload 4
      // 54: invokevirtual a/GH.f (La/mz;)La/GH;
      // 57: aload 5
      // 59: invokevirtual a/GH.f (La/mz;)La/GH;
      // 5c: pop
      // 5d: aload 10
      // 5f: aload 10
      // 61: invokevirtual a/GH.u ()I
      // 64: aload 10
      // 66: invokevirtual a/GH.K ()Ljava/lang/foreign/MemorySegment;
      // 69: aload 11
      // 6b: aload 0
      // 6c: invokeinterface java/util/List.size ()I 1
      // 71: invokestatic a/vI.y (ILjava/lang/foreign/MemorySegment;Ljava/lang/foreign/MemorySegment;I)I
      // 74: invokevirtual a/GH.I (I)I
      // 77: iload 9
      // 79: ifne 9d
      // 7c: bipush 1
      // 7d: if_icmpne a0
      // 80: goto 8e
      // 83: ldc2_w -7022064240214719151
      // 86: lload 7
      // 88: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Tg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: athrow
      // 8e: bipush 1
      // 8f: goto 9d
      // 92: ldc2_w -7022064240214719151
      // 95: lload 7
      // 97: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Tg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: athrow
      // 9d: goto a1
      // a0: bipush 0
      // a1: istore 12
      // a3: aload 10
      // a5: iload 9
      // a7: ifne bd
      // aa: ifnull c0
      // ad: goto bb
      // b0: ldc2_w -7022064240214719151
      // b3: lload 7
      // b5: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Tg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ba: athrow
      // bb: aload 10
      // bd: invokevirtual a/GH.close ()V
      // c0: iload 12
      // c2: ireturn
      // c3: astore 11
      // c5: iload 9
      // c7: ifne e2
      // ca: aload 10
      // cc: ifnull ee
      // cf: goto dd
      // d2: ldc2_w -7022064240214719151
      // d5: lload 7
      // d7: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Tg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dc: athrow
      // dd: aload 10
      // df: invokevirtual a/GH.close ()V
      // e2: goto ee
      // e5: astore 12
      // e7: aload 11
      // e9: aload 12
      // eb: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // ee: aload 11
      // f0: athrow
      // try (53 -> 61): 62 java/lang/Throwable
      // try (27 -> 55): 56 java/lang/Throwable
      // try (8 -> 13): 14 java/lang/Throwable
      // try (23 -> 69): 82 java/lang/Throwable
      // try (83 -> 87): 88 java/lang/Throwable
      // try (69 -> 73): 74 java/lang/Throwable
      // try (92 -> 94): 95 java/lang/Throwable
   }

   public static boolean Z(List<mz> param0, int param1, int param2, mz param3, ne param4, TU param5, int param6, iK param7) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Tg.a J
      // 003: ldc2_w 12217745008563
      // 006: lxor
      // 007: lstore 8
      // 009: ldc2_w 2209062561352273426
      // 00c: lload 8
      // 00e: invokedynamic I (JJ)Z bsm=a/Tg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: istore 10
      // 015: aload 0
      // 016: invokeinterface java/util/List.isEmpty ()Z 1
      // 01b: iload 10
      // 01d: ifne 032
      // 020: ifeq 033
      // 023: goto 031
      // 026: ldc2_w 2209240662731834741
      // 029: lload 8
      // 02b: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Tg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: athrow
      // 031: bipush 0
      // 032: ireturn
      // 033: aload 7
      // 035: invokevirtual a/iK.C ()La/GH;
      // 038: astore 11
      // 03a: aload 11
      // 03c: aload 0
      // 03d: invokevirtual a/GH.m (Ljava/util/List;)Ljava/lang/foreign/MemorySegment;
      // 040: astore 12
      // 042: aload 11
      // 044: iload 1
      // 045: i2d
      // 046: invokevirtual a/GH.r (D)La/GH;
      // 049: iload 2
      // 04a: i2d
      // 04b: invokevirtual a/GH.r (D)La/GH;
      // 04e: aload 3
      // 04f: invokevirtual a/GH.f (La/mz;)La/GH;
      // 052: aload 4
      // 054: invokevirtual a/ne.Xn ()La/mz;
      // 057: invokevirtual a/GH.f (La/mz;)La/GH;
      // 05a: aload 4
      // 05c: invokevirtual a/ne.XN ()La/mz;
      // 05f: invokevirtual a/GH.f (La/mz;)La/GH;
      // 062: aload 4
      // 064: invokevirtual a/ne.Uy ()D
      // 067: invokevirtual a/GH.r (D)La/GH;
      // 06a: aload 4
      // 06c: invokevirtual a/ne.Lw ()I
      // 06f: i2d
      // 070: invokevirtual a/GH.r (D)La/GH;
      // 073: aload 4
      // 075: invokevirtual a/ne.Lk ()I
      // 078: i2d
      // 079: invokevirtual a/GH.r (D)La/GH;
      // 07c: aload 5
      // 07e: invokevirtual a/GH.w (La/TU;)La/GH;
      // 081: iload 6
      // 083: i2d
      // 084: invokevirtual a/GH.r (D)La/GH;
      // 087: pop
      // 088: aload 7
      // 08a: aload 11
      // 08c: invokevirtual a/iK.s (La/GH;)V
      // 08f: aload 11
      // 091: aload 11
      // 093: invokevirtual a/GH.u ()I
      // 096: aload 11
      // 098: invokevirtual a/GH.K ()Ljava/lang/foreign/MemorySegment;
      // 09b: aload 12
      // 09d: aload 0
      // 09e: invokeinterface java/util/List.size ()I 1
      // 0a3: invokestatic a/vI.n (ILjava/lang/foreign/MemorySegment;Ljava/lang/foreign/MemorySegment;I)I
      // 0a6: invokevirtual a/GH.I (I)I
      // 0a9: iload 10
      // 0ab: ifne 0cf
      // 0ae: bipush 1
      // 0af: if_icmpne 0d2
      // 0b2: goto 0c0
      // 0b5: ldc2_w 2209240662731834741
      // 0b8: lload 8
      // 0ba: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Tg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: athrow
      // 0c0: bipush 1
      // 0c1: goto 0cf
      // 0c4: ldc2_w 2209240662731834741
      // 0c7: lload 8
      // 0c9: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Tg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: athrow
      // 0cf: goto 0d3
      // 0d2: bipush 0
      // 0d3: istore 13
      // 0d5: aload 11
      // 0d7: iload 10
      // 0d9: ifne 0ef
      // 0dc: ifnull 0f2
      // 0df: goto 0ed
      // 0e2: ldc2_w 2209240662731834741
      // 0e5: lload 8
      // 0e7: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Tg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: athrow
      // 0ed: aload 11
      // 0ef: invokevirtual a/GH.close ()V
      // 0f2: iload 13
      // 0f4: ireturn
      // 0f5: astore 12
      // 0f7: iload 10
      // 0f9: ifne 114
      // 0fc: aload 11
      // 0fe: ifnull 120
      // 101: goto 10f
      // 104: ldc2_w 2209240662731834741
      // 107: lload 8
      // 109: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Tg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: athrow
      // 10f: aload 11
      // 111: invokevirtual a/GH.close ()V
      // 114: goto 120
      // 117: astore 13
      // 119: aload 12
      // 11b: aload 13
      // 11d: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 120: aload 12
      // 122: athrow
      // try (74 -> 82): 83 java/lang/Throwable
      // try (27 -> 76): 77 java/lang/Throwable
      // try (8 -> 13): 14 java/lang/Throwable
      // try (23 -> 90): 103 java/lang/Throwable
      // try (104 -> 108): 109 java/lang/Throwable
      // try (90 -> 94): 95 java/lang/Throwable
      // try (113 -> 115): 116 java/lang/Throwable
   }

   static {
      a();
      long var0 = a ^ 95203147130895L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[3];
      int var5 = 0;
      String var6 = "¯±£\u001fpÕû\u0010±\u0086k\u000eR\u0007Ab\u0086[¬r\tÁ\u0015¡";
      int var7 = "¯±£\u001fpÕû\u0010±\u0086k\u000eR\u0007Ab\u0086[¬r\tÁ\u0015¡".length();
      byte var4 = 0;

      do {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         var10001 = var5++;
         long var10 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte[] var12 = var2.doFinal(
            new byte[]{
               (byte)(var10 >>> 56),
               (byte)(var10 >>> 48),
               (byte)(var10 >>> 40),
               (byte)(var10 >>> 32),
               (byte)(var10 >>> 24),
               (byte)(var10 >>> 16),
               (byte)(var10 >>> 8),
               (byte)var10
            }
         );
         long var10004 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var14 = -1;
         var8[var10001] = var10004;
      } while (var4 < var7);

      b = var8;
      c = new ConcurrentHashMap();
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 19115;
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
         throw new RuntimeException("a/Tg", var15);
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
         throw new RuntimeException("a/Tg" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 55;
         case 1 -> 34;
         case 2 -> 61;
         case 3 -> 21;
         case 4 -> 54;
         case 5 -> 43;
         case 6 -> 33;
         case 7 -> 8;
         case 8 -> 9;
         case 9 -> 56;
         case 10 -> 35;
         case 11 -> 52;
         case 12 -> 45;
         case 13 -> 4;
         case 14 -> 63;
         case 15 -> 24;
         case 16 -> 57;
         case 17 -> 16;
         case 18 -> 44;
         case 19 -> 23;
         case 20 -> 41;
         case 21 -> 10;
         case 22 -> 2;
         case 23 -> 47;
         case 24 -> 18;
         case 25 -> 36;
         case 26 -> 38;
         case 27 -> 7;
         case 28 -> 29;
         case 29 -> 40;
         case 30 -> 31;
         case 31 -> 12;
         case 32 -> 1;
         case 33 -> 51;
         case 34 -> 48;
         case 35 -> 15;
         case 36 -> 42;
         case 37 -> 30;
         case 38 -> 37;
         case 39 -> 13;
         case 40 -> 58;
         case 41 -> 39;
         case 42 -> 32;
         case 43 -> 28;
         case 44 -> 0;
         case 45 -> 22;
         case 46 -> 19;
         case 47 -> 27;
         case 48 -> 50;
         case 49 -> 3;
         case 50 -> 46;
         case 51 -> 11;
         case 52 -> 17;
         case 53 -> 5;
         case 54 -> 60;
         case 55 -> 20;
         case 56 -> 62;
         case 57 -> 6;
         case 58 -> 49;
         case 59 -> 53;
         case 60 -> 59;
         case 61 -> 14;
         case 62 -> 26;
         default -> 25;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      e[0] = "^d\u0007\"}";
      e[1] = boolean.class;
      f[1] = "java/lang/Boolean";
      e[2] = "<?7\u0005";
      e[3] = "JK~\u007feUADo0\u001fQRE\u007f\u007f)UE";
      e[4] = "B+2SSjI$#\u001c2dB/'F";
      e[5] = "tx{91lmz}^e\u0014ed;/vpk!y^";
      e[6] = "CBX1Z5@VGm\".z\n\u000b3H(\u001cSBr]G@\u0000\u0002`M!\u0019ICu\"";
      e[7] = "M\u001c}\u000b[XT\u001e{l\u001f \\\u0000=\u001d\u001cDRE\u007fl";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, Tg.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  e[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(310400452448039L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(310400452448039L, 0L);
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
                  e[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(310400452448039L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'l' && var8 != 'g' && var8 != 200 && var8 != 'm') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'b') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'I') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'l') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'g') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 200) {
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
         throw new RuntimeException("a/Tg" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
