package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class CNQ {
   private static double g;
   private static double w;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public static boolean R(mz var0, double var1, mz var3) {
      long var4 = a ^ 104943612526672L;
      String[] var6 = a<"W">(-835908525213945503L, var4);

      try {
         double var8;
         int var10000 = (var8 = a<"æ">(var0, var3, -834398774294459962L, var4) - var1 * var1) == 0.0 ? 0 : (var8 < 0.0 ? -1 : 1);
         if (var6 != null) {
            return (boolean)var10000;
         }

         if (var10000 <= 0) {
            return true;
         }
      } catch (Pl var7) {
         throw a<"W">(var7, -835761431882352229L, var4);
      }

      return false;
   }

   public static native boolean b(CEs var0, lz var1);

   public static boolean S(il var0, CEs var1, mz var2, lz var3) {
      try {
         if (B(var0, var1, var2, var3) != null) {
            return true;
         }
      } catch (Pl var4) {
         throw a(var4);
      }

      return false;
   }

   public static native @Nullable lz B(il var0, CEs var1, mz var2, lz var3);

   public static native @Nullable zj y(CEs var0, wX var1);

   public static boolean F(CEs var0, mz var1, wX var2) {
      long var3 = a ^ 13915450495731L;
      long var5 = var3 ^ 99937179579922L;
      return T(var0, var1, a<"æ">(a<"æ">(u(new Object[]{var2, var5}), var1, 2794835797752821670L, var3), 2795545432046172696L, var3), var2);
   }

   public static native boolean T(CEs var0, mz var1, mz var2, wX var3);

   private static native mz u(Object[] var0);

   public static boolean F(CEs param0, mz param1, lz param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CNQ.a J
      // 003: ldc2_w 58525756306690
      // 006: lxor
      // 007: lstore 3
      // 008: aload 0
      // 009: ldc2_w -4523701502821584589
      // 00c: lload 3
      // 00d: invokedynamic æ (Ljava/lang/Object;JJ)La/mz; bsm=a/CNQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 012: astore 6
      // 014: ldc2_w -4524943447857839053
      // 017: lload 3
      // 018: invokedynamic W (JJ)[Ljava/lang/String; bsm=a/CNQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: aload 0
      // 01e: ldc2_w -4525477823476464266
      // 021: lload 3
      // 022: invokedynamic æ (Ljava/lang/Object;JJ)D bsm=a/CNQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: dstore 7
      // 029: astore 5
      // 02b: aload 0
      // 02c: ldc2_w -4524144650505021386
      // 02f: lload 3
      // 030: invokedynamic æ (Ljava/lang/Object;JJ)La/il; bsm=a/CNQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: aload 6
      // 037: aload 6
      // 039: aload 1
      // 03a: dload 7
      // 03c: ldc2_w -4524673891338896652
      // 03f: lload 3
      // 040: invokedynamic æ (Ljava/lang/Object;DJJ)La/mz; bsm=a/CNQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: ldc2_w -4523924993155151174
      // 048: lload 3
      // 049: invokedynamic æ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mz; bsm=a/CNQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: ldc2_w -4523969489897366566
      // 051: lload 3
      // 052: invokedynamic ¥ (JJ)La/E3; bsm=a/CNQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: ldc2_w -4525021949224026709
      // 05a: lload 3
      // 05b: invokedynamic ¥ (JJ)La/gA; bsm=a/CNQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: aload 0
      // 061: ldc2_w -4524489357997366202
      // 064: lload 3
      // 065: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)La/y_; bsm=a/CNQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: ldc2_w -4524352627316200739
      // 06d: lload 3
      // 06e: invokedynamic æ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/lz; bsm=a/CNQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: astore 9
      // 075: aload 9
      // 077: aload 5
      // 079: ifnonnull 0ad
      // 07c: ldc2_w -4524750525028143279
      // 07f: lload 3
      // 080: invokedynamic æ (Ljava/lang/Object;JJ)La/IC; bsm=a/CNQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: ldc2_w -4525386149435567931
      // 088: lload 3
      // 089: invokedynamic ¥ (JJ)La/IC; bsm=a/CNQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: if_acmpne 111
      // 091: goto 09e
      // 094: ldc2_w -4524801306615149367
      // 097: lload 3
      // 098: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/CNQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: athrow
      // 09e: aload 9
      // 0a0: goto 0ad
      // 0a3: ldc2_w -4524801306615149367
      // 0a6: lload 3
      // 0a7: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/CNQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: athrow
      // 0ad: aload 5
      // 0af: ifnonnull 0ed
      // 0b2: ldc2_w -4524915386474525440
      // 0b5: lload 3
      // 0b6: invokedynamic æ (Ljava/lang/Object;JJ)La/wX; bsm=a/CNQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: aload 2
      // 0bc: ldc2_w -4524915386474525440
      // 0bf: lload 3
      // 0c0: invokedynamic æ (Ljava/lang/Object;JJ)La/wX; bsm=a/CNQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: ldc2_w -4523540484323644866
      // 0c8: lload 3
      // 0c9: invokedynamic æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/CNQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: ifeq 111
      // 0d1: goto 0de
      // 0d4: ldc2_w -4524801306615149367
      // 0d7: lload 3
      // 0d8: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/CNQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: athrow
      // 0de: aload 9
      // 0e0: goto 0ed
      // 0e3: ldc2_w -4524801306615149367
      // 0e6: lload 3
      // 0e7: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/CNQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: athrow
      // 0ed: ldc2_w -4524161009811950486
      // 0f0: lload 3
      // 0f1: invokedynamic æ (Ljava/lang/Object;JJ)La/iq; bsm=a/CNQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: aload 2
      // 0f7: ldc2_w -4524161009811950486
      // 0fa: lload 3
      // 0fb: invokedynamic æ (Ljava/lang/Object;JJ)La/iq; bsm=a/CNQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: if_acmpne 111
      // 103: bipush 1
      // 104: goto 112
      // 107: ldc2_w -4524801306615149367
      // 10a: lload 3
      // 10b: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/CNQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: athrow
      // 111: bipush 0
      // 112: ireturn
      // try (46 -> 56): 57 a/Pl
      // try (49 -> 62): 63 a/Pl
      // try (67 -> 80): 81 a/Pl
      // try (69 -> 86): 87 a/Pl
      // try (91 -> 101): 101 a/Pl
   }

   public static boolean V(bf param0, wX param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CNQ.a J
      // 03: ldc2_w 55709252334907
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -4535920352338131958
      // 0b: lload 2
      // 0c: invokedynamic W (JJ)[Ljava/lang/String; bsm=a/CNQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: aload 1
      // 13: ldc2_w -4539317003031139114
      // 16: lload 2
      // 17: invokedynamic æ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/i9; bsm=a/CNQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c: astore 5
      // 1e: astore 4
      // 20: aload 5
      // 22: aload 4
      // 24: ifnonnull 4f
      // 27: ldc2_w -4536487880606696650
      // 2a: lload 2
      // 2b: invokedynamic æ (Ljava/lang/Object;JJ)Z bsm=a/CNQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: ifne 7c
      // 33: goto 40
      // 36: ldc2_w -4535781511921464080
      // 39: lload 2
      // 3a: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/CNQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: aload 5
      // 42: goto 4f
      // 45: ldc2_w -4535781511921464080
      // 48: lload 2
      // 49: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/CNQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: aload 0
      // 50: aload 1
      // 51: ldc2_w -4539542881191665735
      // 54: lload 2
      // 55: invokedynamic æ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)La/Kr; bsm=a/CNQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: ldc2_w -4538599413740383815
      // 5d: lload 2
      // 5e: invokedynamic æ (Ljava/lang/Object;JJ)Z bsm=a/CNQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: aload 4
      // 65: ifnonnull 79
      // 68: ifne 7c
      // 6b: goto 78
      // 6e: ldc2_w -4535781511921464080
      // 71: lload 2
      // 72: invokedynamic W (Ljava/lang/Object;JJ)La/Pl; bsm=a/CNQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: bipush 1
      // 79: goto 7d
      // 7c: bipush 0
      // 7d: ireturn
      // try (14 -> 21): 22 a/Pl
      // try (17 -> 27): 28 a/Pl
      // try (32 -> 43): 44 a/Pl
   }

   static {
      Loader.initClass(CNQ.class);
      _96daa5a65ed7fb1746eda4249168a11a();
   }

   private static native Pl a(Pl var0);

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

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native void _96daa5a65ed7fb1746eda4249168a11a();
}
