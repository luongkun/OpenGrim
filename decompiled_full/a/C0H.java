package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class C0H extends C0c {
   private final zr a;
   private final int X;
   private static long b;
   private static long c;
   private static Object[] e;
   private static String[] h;

   public C0H(int var1) {
      this(null, var1);
   }

   public C0H(zr param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/C0H.b J
      // 03: ldc2_w 40949281223198
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -2382855889863428939
      // 0b: lload 3
      // 0c: invokedynamic h (JJ)I bsm=a/C0H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: invokespecial a/C0c.<init> ()V
      // 15: istore 5
      // 17: iload 2
      // 18: iload 5
      // 1a: ifne 2e
      // 1d: iflt 32
      // 20: goto 2d
      // 23: ldc2_w -2382450156927826079
      // 26: lload 3
      // 27: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: athrow
      // 2d: iload 2
      // 2e: bipush 3
      // 2f: if_icmple 45
      // 32: new java/lang/IllegalArgumentException
      // 35: dup
      // 36: aconst_null
      // 37: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 3a: athrow
      // 3b: ldc2_w -2382450156927826079
      // 3e: lload 3
      // 3f: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: aload 0
      // 46: aload 1
      // 47: putfield a/C0H.a La/zr;
      // 4a: aload 0
      // 4b: iload 2
      // 4c: putfield a/C0H.X I
      // 4f: iload 5
      // 51: ifeq 85
      // 54: ldc2_w -2383507698680736182
      // 57: lload 3
      // 58: invokedynamic h (JJ)Z bsm=a/C0H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: ifeq 7b
      // 60: goto 6d
      // 63: ldc2_w -2382450156927826079
      // 66: lload 3
      // 67: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: bipush 0
      // 6e: goto 7c
      // 71: ldc2_w -2382450156927826079
      // 74: lload 3
      // 75: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: bipush 1
      // 7c: ldc2_w -2382680348607658909
      // 7f: lload 3
      // 80: invokedynamic h (ZJJ)V bsm=a/C0H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: return
      // try (10 -> 14): 15 java/lang/IllegalArgumentException
      // try (20 -> 27): 27 java/lang/IllegalArgumentException
      // try (31 -> 43): 44 java/lang/IllegalArgumentException
      // try (39 -> 50): 50 java/lang/IllegalArgumentException
   }

   public native int H();

   @Override
   public Pg m() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/C0H.b J
      // 03: ldc2_w 9350700512704
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 5330918803574
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w 1815104802638203257
      // 13: lload 1
      // 14: invokedynamic h (JJ)I bsm=a/C0H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: istore 5
      // 1b: aload 0
      // 1c: iload 5
      // 1e: ifeq 42
      // 21: getfield a/C0H.a La/zr;
      // 24: ifnull 48
      // 27: goto 34
      // 2a: ldc2_w 1815508700892004543
      // 2d: lload 1
      // 2e: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: athrow
      // 34: aload 0
      // 35: goto 42
      // 38: ldc2_w 1815508700892004543
      // 3b: lload 1
      // 3c: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: getfield a/C0H.a La/zr;
      // 45: goto 5a
      // 48: ldc2_w 1817157105846625253
      // 4b: lload 1
      // 4c: invokedynamic g (JJ)La/mx; bsm=a/C0H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: ldc2_w 1815225494881223179
      // 54: lload 1
      // 55: invokedynamic C (Ljava/lang/Object;JJ)La/z1; bsm=a/C0H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: astore 6
      // 5c: aload 6
      // 5e: iload 5
      // 60: ifeq 89
      // 63: ifnonnull 87
      // 66: goto 73
      // 69: ldc2_w 1815508700892004543
      // 6c: lload 1
      // 6d: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: athrow
      // 73: ldc2_w 1815775436700088887
      // 76: lload 1
      // 77: invokedynamic g (JJ)La/Pg; bsm=a/C0H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: areturn
      // 7d: ldc2_w 1815508700892004543
      // 80: lload 1
      // 81: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: athrow
      // 87: aload 6
      // 89: aload 0
      // 8a: lload 3
      // 8b: bipush 1
      // 8c: anewarray 93
      // 8f: dup_x2
      // 90: dup_x2
      // 91: pop
      // 92: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 95: bipush 0
      // 96: swap
      // 97: aastore
      // 98: ldc2_w 1815001654363184473
      // 9b: lload 1
      // 9c: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Zu; bsm=a/C0H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: ldc2_w 1815336888448860242
      // a4: lload 1
      // a5: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Pg; bsm=a/C0H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: areturn
      // try (14 -> 19): 20 java/lang/IllegalArgumentException
      // try (17 -> 25): 26 java/lang/IllegalArgumentException
      // try (39 -> 43): 44 java/lang/IllegalArgumentException
      // try (42 -> 52): 52 java/lang/IllegalArgumentException
   }

   @Override
   public native int Q();

   private Zu n(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;

      try {
         switch (this.X) {
            case 1:
               return a<"g">(4445203329896475201L, var2);
            case 2:
               return a<"g">(4445182712765840478L, var2);
            case 3:
               return a<"g">(4446041939007285701L, var2);
         }
      } catch (IllegalArgumentException var4) {
         throw a<"h">(var4, 4446143270201369661L, var2);
      }

      return a<"g">(4445371607461653460L, var2);
   }

   static {
      Loader.initClass(C0H.class);
      _0e6e26a84edd2ba203966a3d1ea8afc7();
   }

   private static native IllegalArgumentException a(IllegalArgumentException var0);

   private static native int e(long var0, long var2);

   private static native void d();

   private static native Class f(long var0, long var2);

   private static native Field c(Class var0, String var1, Class var2);

   private static native Field d(Class var0, String var1, Class var2);

   private static native Field g(long var0, long var2);

   private static native Method c(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method h(long var0, long var2);

   private static native MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native void _0e6e26a84edd2ba203966a3d1ea8afc7();
}
