package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Predicate;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class CFi {
   private static Set<CNH> k;
   public static Set<jW> Z;
   public static Set<jW> X;
   private static CNH g;
   private static Map<String, CNH> v;
   private static Map<String, od> f;
   private static long a;
   private static String[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static long[] e;
   private static ConcurrentMap h;
   private static Map i;
   private static Object[] j;
   private static String[] l;

   public static native List<CNH> H(Predicate<CNH> var0);

   public static native List<CNH> B(Predicate<CNH> var0);

   public static native @Nullable jW H(wX var0, i9 var1);

   public static boolean C(Pg var0, Zu var1) {
      long var2 = a ^ 102126877136660L;
      Zu var4 = c<"K">(var0, -2113267695348746301L, var2);

      try {
         if (var4 == var1) {
            return true;
         }
      } catch (NumberFormatException var5) {
         throw c<"K">(var5, -2115920440456642962L, var2);
      }

      return false;
   }

   public static boolean Z(Pg param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CFi.a J
      // 03: ldc2_w 139269444877151
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 1074293482591778444
      // 0b: lload 1
      // 0c: invokedynamic K (JJ)[La/AY; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 41
      // 17: ldc2_w 1075638848436873345
      // 1a: lload 1
      // 1b: invokedynamic ï (JJ)La/Zu; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: invokestatic a/CFi.C (La/Pg;La/Zu;)Z
      // 23: ifeq 6b
      // 26: goto 33
      // 29: ldc2_w 1074565743018119717
      // 2c: lload 1
      // 2d: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: aload 0
      // 34: goto 41
      // 37: ldc2_w 1074565743018119717
      // 3a: lload 1
      // 3b: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: ldc2_w 1073936112118576662
      // 44: lload 1
      // 45: invokedynamic ï (JJ)La/CNH; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: ldc2_w 1070030434363003426
      // 4d: lload 1
      // 4e: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: aload 3
      // 54: ifnonnull 68
      // 57: ifne 6b
      // 5a: goto 67
      // 5d: ldc2_w 1074565743018119717
      // 60: lload 1
      // 61: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: bipush 1
      // 68: goto 6c
      // 6b: bipush 0
      // 6c: ireturn
      // try (8 -> 16): 17 java/lang/NumberFormatException
      // try (11 -> 22): 23 java/lang/NumberFormatException
      // try (27 -> 36): 37 java/lang/NumberFormatException
   }

   public static @Nullable Zu C(Pg param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CFi.a J
      // 03: ldc2_w 76216015363406
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -6270818551764234083
      // 0b: lload 1
      // 0c: invokedynamic K (JJ)[La/AY; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: ldc2_w -6286813825474204547
      // 15: lload 1
      // 16: invokedynamic x (Ljava/lang/Object;JJ)La/TE; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: astore 3
      // 1e: aload 4
      // 20: aload 3
      // 21: ifnonnull 42
      // 24: ifnonnull 40
      // 27: goto 34
      // 2a: ldc2_w -6271082011869727692
      // 2d: lload 1
      // 2e: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: athrow
      // 34: aconst_null
      // 35: areturn
      // 36: ldc2_w -6271082011869727692
      // 39: lload 1
      // 3a: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: aload 4
      // 42: ldc2_w -6271365036142249901
      // 45: lload 1
      // 46: invokedynamic x (Ljava/lang/Object;JJ)La/Zu; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: astore 5
      // 4d: getstatic a/zX.r [I
      // 50: aload 5
      // 52: invokevirtual a/Zu.ordinal ()I
      // 55: iaload
      // 56: tableswitch 49 1 5 34 34 34 34 34
      // 78: aload 5
      // 7a: goto 88
      // 7d: ldc2_w -6271082011869727692
      // 80: lload 1
      // 81: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: athrow
      // 87: aconst_null
      // 88: areturn
      // try (13 -> 17): 18 java/lang/NumberFormatException
      // try (16 -> 24): 24 java/lang/NumberFormatException
      // try (33 -> 40): 40 java/lang/NumberFormatException
   }

   public static native boolean x(Pg var0);

   public static native int A(Pg var0);

   public static native String b(Pg var0);

   public static double C(CNH param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CFi.a J
      // 03: ldc2_w 5889300202526
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -5644747793361155635
      // 0b: lload 1
      // 0c: invokedynamic K (JJ)[La/AY; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: ldc2_w -5646934134211043612
      // 14: lload 1
      // 15: invokedynamic ï (JJ)La/mx; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: ldc2_w -5643040706286353562
      // 1d: lload 1
      // 1e: invokedynamic x (Ljava/lang/Object;JJ)La/z1; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: ldc2_w -5644030000343648429
      // 26: lload 1
      // 27: invokedynamic x (Ljava/lang/Object;JJ)La/nJ; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: aload 0
      // 2d: ldc2_w -5649698007379725826
      // 30: lload 1
      // 31: invokedynamic K (JJ)La/ia; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: ldc2_w -5649158829110940487
      // 39: lload 1
      // 3a: invokedynamic x (Ljava/lang/Object;JJ)La/jp; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: bipush 1
      // 40: ldc2_w -5648978517294838749
      // 43: lload 1
      // 44: invokedynamic x (Ljava/lang/Object;ZJJ)F bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: ldc2_w -5646607575447937829
      // 4c: lload 1
      // 4d: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;FJJ)F bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: fstore 4
      // 54: astore 3
      // 55: fload 4
      // 57: ldc 50.0
      // 59: fmul
      // 5a: f2d
      // 5b: ldc2_w 1000.0
      // 5e: ddiv
      // 5f: bipush 1
      // 60: ldc2_w -5646984374531094974
      // 63: lload 1
      // 64: invokedynamic K (DIJJ)D bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: aload 3
      // 6a: ifnull 9e
      // 6d: ldc2_w -5647488791616567802
      // 70: lload 1
      // 71: invokedynamic K (JJ)Z bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: ifeq 94
      // 79: goto 86
      // 7c: ldc2_w -5645011269841212060
      // 7f: lload 1
      // 80: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: athrow
      // 86: bipush 0
      // 87: goto 95
      // 8a: ldc2_w -5645011269841212060
      // 8d: lload 1
      // 8e: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: athrow
      // 94: bipush 1
      // 95: ldc2_w -5648784917511922715
      // 98: lload 1
      // 99: invokedynamic K (ZJJ)V bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e: dreturn
      // try (32 -> 48): 49 java/lang/NumberFormatException
      // try (44 -> 55): 55 java/lang/NumberFormatException
   }

   public static native int v(CNH var0);

   public static native boolean H(Pg var0);

   public static boolean V(Pg var0) {
      long var1 = a ^ 15840777362240L;
      return c<"x">(var0, c<"ï">(7996882313186850040L, var1), 7982165211031659080L, var1);
   }

   public static boolean w(Pg var0) {
      long var1 = a ^ 97530198188225L;
      return c<"x">(var0, c<"ï">(6158656105484765249L, var1), 6144895798262684105L, var1);
   }

   public static boolean l() {
      long var0 = a ^ 40685204731131L;
      return c<"K">(c<"x">(c<"x">(c<"ï">(-4519591984622735871L, var0), -4518583515105528957L, var0), -4520587247558601470L, var0), -4506389595027479167L, var0);
   }

   public static boolean N(Pg var0) {
      long var1 = a ^ 129523252264657L;
      AY[] var3 = c<"K">(-3790162413121391870L, var1);

      try {
         float var5;
         int var10000 = (var5 = c<"x">(var0, -3792402529288878803L, var1) - 0.0F) == 0.0F ? 0 : (var5 < 0.0F ? -1 : 1);
         if (var3 != null) {
            return (boolean)var10000;
         }

         if (var10000 > 0) {
            return true;
         }
      } catch (NumberFormatException var4) {
         throw c<"K">(var4, -3789897011959113813L, var1);
      }

      return false;
   }

   public static native boolean z(Pg var0);

   public static boolean M(Pg param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CFi.a J
      // 03: ldc2_w 121756250776208
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -7554867343763968189
      // 0b: lload 1
      // 0c: invokedynamic K (JJ)[La/AY; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 38
      // 17: invokestatic a/CFi.z (La/Pg;)Z
      // 1a: ifeq 62
      // 1d: goto 2a
      // 20: ldc2_w -7555193204576908310
      // 23: lload 1
      // 24: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: goto 38
      // 2e: ldc2_w -7555193204576908310
      // 31: lload 1
      // 32: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: ldc2_w -7554661782404255783
      // 3b: lload 1
      // 3c: invokedynamic ï (JJ)La/CNH; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: ldc2_w -7559693208695223315
      // 44: lload 1
      // 45: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: aload 3
      // 4b: ifnonnull 5f
      // 4e: ifeq 62
      // 51: goto 5e
      // 54: ldc2_w -7555193204576908310
      // 57: lload 1
      // 58: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: bipush 1
      // 5f: goto 63
      // 62: bipush 0
      // 63: ireturn
      // try (8 -> 13): 14 java/lang/NumberFormatException
      // try (11 -> 19): 20 java/lang/NumberFormatException
      // try (24 -> 33): 34 java/lang/NumberFormatException
   }

   public static boolean q(Pg var0) {
      long var1 = a ^ 13411774793731L;
      AY[] var3 = c<"K">(-4776952908505758256L, var1);

      try {
         int var10000 = c<"x">(var0, c<"ï">(-4774960722336258102L, var1), -4788339638389688443L, var1);
         if (var3 != null) {
            return (boolean)var10000;
         }

         if (var10000 > 0) {
            return true;
         }
      } catch (NumberFormatException var4) {
         throw c<"K">(var4, -4776650966231506567L, var1);
      }

      return false;
   }

   public static boolean l(Pg param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CFi.a J
      // 03: ldc2_w 135026407987006
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 7100395813674228461
      // 0b: lload 1
      // 0c: invokedynamic K (JJ)[La/AY; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 3d
      // 17: ldc2_w 7097913707618400653
      // 1a: lload 1
      // 1b: invokedynamic K (Ljava/lang/Object;JJ)Z bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: ifne 3c
      // 23: goto 30
      // 26: ldc2_w 7100096052370964036
      // 29: lload 1
      // 2a: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: bipush 0
      // 31: ireturn
      // 32: ldc2_w 7100096052370964036
      // 35: lload 1
      // 36: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: aload 0
      // 3d: ldc2_w 7113186575448954455
      // 40: lload 1
      // 41: invokedynamic ï (JJ)La/CNg; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: ldc2_w 7111483476064069816
      // 49: lload 1
      // 4a: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: aload 3
      // 50: ifnonnull 64
      // 53: ifle 67
      // 56: goto 63
      // 59: ldc2_w 7100096052370964036
      // 5c: lload 1
      // 5d: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: bipush 1
      // 64: goto 68
      // 67: bipush 0
      // 68: ireturn
      // try (8 -> 15): 16 java/lang/NumberFormatException
      // try (11 -> 22): 22 java/lang/NumberFormatException
      // try (27 -> 36): 37 java/lang/NumberFormatException
   }

   public static boolean Q(Pg var0) {
      long var1 = a ^ 3396498753691L;
      AY[] var3 = c<"K">(4408132915258869064L, var1);

      try {
         int var10000 = c<"x">(var0, c<"ï">(4405013927957932828L, var1), 4401258543581542173L, var1);
         if (var3 != null) {
            return (boolean)var10000;
         }

         if (var10000 > 0) {
            return true;
         }
      } catch (NumberFormatException var4) {
         throw c<"K">(var4, 4408428535408370145L, var1);
      }

      return false;
   }

   public static boolean p(Pg var0) {
      long var1 = a ^ 23841070728683L;
      AY[] var3 = c<"K">(8096560909098485816L, var1);

      try {
         int var10000 = c<"x">(var0, c<"ï">(8095304303763086713L, var1), 8098738680287722093L, var1);
         if (var3 != null) {
            return (boolean)var10000;
         }

         if (var10000 > 0) {
            return true;
         }
      } catch (NumberFormatException var4) {
         throw c<"K">(var4, 8096896936300342417L, var1);
      }

      return false;
   }

   public static native boolean t(Pg var0);

   public static native boolean b(zr var0);

   public static native boolean D(Object var0);

   public static native CNH E(String var0);

   public static native CNH i(String var0);

   public static od q(CNH param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CFi.a J
      // 003: ldc2_w 117906676022211
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 66143463103817
      // 00d: lxor
      // 00e: lstore 3
      // 00f: pop2
      // 010: ldc2_w 5653351985100240400
      // 013: lload 1
      // 014: invokedynamic K (JJ)[La/AY; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019: astore 5
      // 01b: aload 0
      // 01c: aload 5
      // 01e: ifnonnull 046
      // 021: ifnonnull 045
      // 024: goto 031
      // 027: ldc2_w 5653576982901183161
      // 02a: lload 1
      // 02b: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: athrow
      // 031: ldc2_w 5652657428840896234
      // 034: lload 1
      // 035: invokedynamic ï (JJ)La/od; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: areturn
      // 03b: ldc2_w 5653576982901183161
      // 03e: lload 1
      // 03f: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: athrow
      // 045: aload 0
      // 046: ldc2_w 5654200273600499207
      // 049: lload 1
      // 04a: invokedynamic x (Ljava/lang/Object;JJ)La/D7; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: astore 6
      // 051: aload 6
      // 053: ldc2_w 5640439539932168583
      // 056: lload 1
      // 057: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: astore 7
      // 05e: getstatic a/CFi.f Ljava/util/Map;
      // 061: aload 5
      // 063: ifnonnull 094
      // 066: aload 7
      // 068: invokeinterface java/util/Map.containsKey (Ljava/lang/Object;)Z 2
      // 06d: ifeq 098
      // 070: goto 07d
      // 073: ldc2_w 5653576982901183161
      // 076: lload 1
      // 077: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: athrow
      // 07d: getstatic a/CFi.f Ljava/util/Map;
      // 080: aload 7
      // 082: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 087: goto 094
      // 08a: ldc2_w 5653576982901183161
      // 08d: lload 1
      // 08e: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: athrow
      // 094: checkcast a/od
      // 097: areturn
      // 098: ldc2_w 5640006463063182883
      // 09b: lload 1
      // 09c: invokedynamic K (JJ)La/ia; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: ldc2_w 5642473046827326056
      // 0a4: lload 1
      // 0a5: invokedynamic x (Ljava/lang/Object;JJ)La/Lb; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: aload 0
      // 0ab: ldc2_w 5655607330631094686
      // 0ae: lload 1
      // 0af: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;JJ)La/CM; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: astore 8
      // 0b6: aload 8
      // 0b8: aload 5
      // 0ba: ifnonnull 0e5
      // 0bd: ifnonnull 0e3
      // 0c0: goto 0cd
      // 0c3: ldc2_w 5653576982901183161
      // 0c6: lload 1
      // 0c7: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: athrow
      // 0cd: ldc2_w 5652657428840896234
      // 0d0: lload 1
      // 0d1: invokedynamic ï (JJ)La/od; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: goto 106
      // 0d9: ldc2_w 5653576982901183161
      // 0dc: lload 1
      // 0dd: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/CFi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: athrow
      // 0e3: aload 8
      // 0e5: bipush 2
      // 0e6: lload 3
      // 0e7: dup2_x2
      // 0e8: pop2
      // 0e9: bipush 3
      // 0ea: anewarray 4
      // 0ed: dup_x1
      // 0ee: swap
      // 0ef: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f2: bipush 2
      // 0f3: swap
      // 0f4: aastore
      // 0f5: dup_x1
      // 0f6: swap
      // 0f7: bipush 1
      // 0f8: swap
      // 0f9: aastore
      // 0fa: dup_x2
      // 0fb: dup_x2
      // 0fc: pop
      // 0fd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 100: bipush 0
      // 101: swap
      // 102: aastore
      // 103: invokestatic a/CFi.a ([Ljava/lang/Object;)La/od;
      // 106: astore 9
      // 108: getstatic a/CFi.f Ljava/util/Map;
      // 10b: aload 7
      // 10d: aload 9
      // 10f: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 114: pop
      // 115: aload 9
      // 117: areturn
      // try (14 -> 18): 19 java/lang/NumberFormatException
      // try (17 -> 27): 27 java/lang/NumberFormatException
      // try (41 -> 47): 48 java/lang/NumberFormatException
      // try (44 -> 55): 56 java/lang/NumberFormatException
      // try (73 -> 77): 78 java/lang/NumberFormatException
      // try (76 -> 86): 86 java/lang/NumberFormatException
   }

   private static native od a(Object[] var0);

   public static String p(Pg var0) {
      long var1 = a ^ 104042789532781L;
      return s(c<"x">(c<"x">(var0, -4475162637677937945L, var1), -4477914857782153322L, var1));
   }

   public static native String Y(CNH var0);

   public static native String s(sa var0);

   private static native void t(Object[] var0);

   private static native Set R(Object[] var0);

   private static native Set h(Object[] var0);

   static {
      Loader.initClass(CFi.class);
      _86e4f6bc995f6d61531191a309dd60bf();
   }

   private static native NumberFormatException a(NumberFormatException var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int b(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native void _86e4f6bc995f6d61531191a309dd60bf();
}
