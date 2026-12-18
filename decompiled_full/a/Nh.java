package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class Nh {
   private final String e;
   private final wq r;
   private final i9[] g;
   private final int c;
   private static long a;
   private static Object[] b;
   private static String[] d;

   public Nh(String param1, wq param2, i9[] param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Nh.a J
      // 03: ldc2_w 29050291395322
      // 06: lxor
      // 07: lstore 4
      // 09: aload 0
      // 0a: invokespecial java/lang/Object.<init> ()V
      // 0d: ldc2_w -2241971718101402129
      // 10: lload 4
      // 12: invokedynamic q (JJ)I bsm=a/Nh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17: aload 0
      // 18: aload 1
      // 19: aconst_null
      // 1a: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 1d: checkcast java/lang/String
      // 20: putfield a/Nh.e Ljava/lang/String;
      // 23: aload 0
      // 24: aload 2
      // 25: aconst_null
      // 26: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 29: checkcast a/wq
      // 2c: putfield a/Nh.r La/wq;
      // 2f: aload 0
      // 30: aload 3
      // 31: aconst_null
      // 32: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 35: checkcast [La/i9;
      // 38: putfield a/Nh.g [La/i9;
      // 3b: bipush 0
      // 3c: istore 7
      // 3e: aload 3
      // 3f: astore 8
      // 41: aload 8
      // 43: arraylength
      // 44: istore 9
      // 46: bipush 0
      // 47: istore 10
      // 49: istore 6
      // 4b: iload 10
      // 4d: iload 9
      // 4f: if_icmpge a7
      // 52: aload 8
      // 54: iload 10
      // 56: aaload
      // 57: astore 11
      // 59: iload 6
      // 5b: ifeq ad
      // 5e: iload 6
      // 60: ifeq a2
      // 63: goto 71
      // 66: ldc2_w -2242210117702294834
      // 69: lload 4
      // 6b: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: athrow
      // 71: aload 11
      // 73: ldc2_w -2241689329032799837
      // 76: lload 4
      // 78: invokedynamic q (Ljava/lang/Object;JJ)Z bsm=a/Nh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: ifne 9f
      // 80: goto 8e
      // 83: ldc2_w -2242210117702294834
      // 86: lload 4
      // 88: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: athrow
      // 8e: iinc 7 1
      // 91: goto 9f
      // 94: ldc2_w -2242210117702294834
      // 97: lload 4
      // 99: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e: athrow
      // 9f: iinc 10 1
      // a2: iload 6
      // a4: ifne 4b
      // a7: aload 0
      // a8: iload 7
      // aa: putfield a/Nh.c I
      // ad: return
      // try (44 -> 48): 49 a/Pl
      // try (46 -> 58): 59 a/Pl
      // try (53 -> 64): 65 a/Pl
   }

   public static boolean T(i9 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Nh.a J
      // 03: ldc2_w 59238425148125
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4556018764313600568
      // 0b: lload 1
      // 0c: invokedynamic q (JJ)I bsm=a/Nh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: ldc2_w -4556875542710028463
      // 16: lload 1
      // 17: invokedynamic Ù (Ljava/lang/Object;JJ)Z bsm=a/Nh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c: iload 3
      // 1d: ifeq 65
      // 20: ifne 64
      // 23: goto 30
      // 26: ldc2_w -4556166950273400087
      // 29: lload 1
      // 2a: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: aload 0
      // 31: ldc2_w -4556065261536440603
      // 34: lload 1
      // 35: invokedynamic R (JJ)La/CNM; bsm=a/Nh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: ldc2_w -4556989338327978878
      // 3d: lload 1
      // 3e: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Nh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: iload 3
      // 44: ifeq 65
      // 47: goto 54
      // 4a: ldc2_w -4556166950273400087
      // 4d: lload 1
      // 4e: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: ifeq 68
      // 57: goto 64
      // 5a: ldc2_w -4556166950273400087
      // 5d: lload 1
      // 5e: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: bipush 1
      // 65: goto 69
      // 68: bipush 0
      // 69: ireturn
      // try (8 -> 15): 16 a/Pl
      // try (14 -> 29): 30 a/Pl
      // try (20 -> 35): 36 a/Pl
   }

   public native String u();

   public native wq o();

   public native int S();

   public boolean T(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Nh.a J
      // 03: ldc2_w 37892291325906
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w 1570298886127028423
      // 0c: lload 4
      // 0e: invokedynamic q (JJ)I bsm=a/Nh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: istore 6
      // 15: iload 1
      // 16: iload 6
      // 18: ifeq 2d
      // 1b: iflt f7
      // 1e: goto 2c
      // 21: ldc2_w 1570113439161751526
      // 24: lload 4
      // 26: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: iload 2
      // 2d: iload 6
      // 2f: ifeq 44
      // 32: iflt f7
      // 35: goto 43
      // 38: ldc2_w 1570113439161751526
      // 3b: lload 4
      // 3d: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: iload 3
      // 44: iload 6
      // 46: ifeq 5b
      // 49: iflt f7
      // 4c: goto 5a
      // 4f: ldc2_w 1570113439161751526
      // 52: lload 4
      // 54: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: iload 1
      // 5b: iload 6
      // 5d: ifeq 8e
      // 60: aload 0
      // 61: getfield a/Nh.r La/wq;
      // 64: ldc2_w 1570208105294066802
      // 67: lload 4
      // 69: invokedynamic Ù (Ljava/lang/Object;JJ)I bsm=a/Nh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: if_icmpge f7
      // 71: goto 7f
      // 74: ldc2_w 1570113439161751526
      // 77: lload 4
      // 79: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: athrow
      // 7f: iload 2
      // 80: goto 8e
      // 83: ldc2_w 1570113439161751526
      // 86: lload 4
      // 88: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: athrow
      // 8e: aload 0
      // 8f: getfield a/Nh.r La/wq;
      // 92: iload 6
      // 94: ifeq d8
      // 97: ldc2_w 1570515843102818671
      // 9a: lload 4
      // 9c: invokedynamic Ù (Ljava/lang/Object;JJ)I bsm=a/Nh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: if_icmpge f7
      // a4: goto b2
      // a7: ldc2_w 1570113439161751526
      // aa: lload 4
      // ac: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1: athrow
      // b2: iload 3
      // b3: iload 6
      // b5: ifeq f4
      // b8: goto c6
      // bb: ldc2_w 1570113439161751526
      // be: lload 4
      // c0: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c5: athrow
      // c6: aload 0
      // c7: getfield a/Nh.r La/wq;
      // ca: goto d8
      // cd: ldc2_w 1570113439161751526
      // d0: lload 4
      // d2: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d7: athrow
      // d8: ldc2_w 1570977479773686016
      // db: lload 4
      // dd: invokedynamic Ù (Ljava/lang/Object;JJ)I bsm=a/Nh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e2: if_icmpge f7
      // e5: bipush 1
      // e6: goto f4
      // e9: ldc2_w 1570113439161751526
      // ec: lload 4
      // ee: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f3: athrow
      // f4: goto f8
      // f7: bipush 0
      // f8: ireturn
      // try (8 -> 12): 13 a/Pl
      // try (18 -> 21): 22 a/Pl
      // try (27 -> 30): 31 a/Pl
      // try (36 -> 44): 45 a/Pl
      // try (38 -> 50): 51 a/Pl
      // try (55 -> 63): 64 a/Pl
      // try (59 -> 71): 72 a/Pl
      // try (68 -> 78): 79 a/Pl
      // try (83 -> 88): 89 a/Pl
   }

   public i9 F(int var1, int var2, int var3) {
      long var4 = a ^ 29052081489852L;
      long var6 = var4 ^ 99303949889638L;
      i9[] var10000 = this.g;
      Object[] var10007 = new Object[]{null, null, null, var3};
      var10007[2] = var2;
      var10007[1] = var6;
      var10007[0] = var1;
      return var10000[this.O(var10007)];
   }

   private native int O(Object[] var1);

   static {
      Loader.initClass(Nh.class);
      _84516977b090ea27fe3b7d9ea7d5fe3d();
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

   private static native void _84516977b090ea27fe3b7d9ea7d5fe3d();
}
