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

public class Wp {
   private static int p;
   private static double W;
   private static double Y;
   private final int[] L;
   private final int[] u;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] f;

   public Wp(int[] param1, int[] param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Wp.a J
      // 03: ldc2_w 55730710266722
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 1667944064558150542
      // 0b: lload 3
      // 0c: invokedynamic Ð (JJ)Z bsm=a/Wp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: invokespecial java/lang/Object.<init> ()V
      // 15: istore 5
      // 17: invokestatic a/jw.values ()[La/jw;
      // 1a: arraylength
      // 1b: istore 6
      // 1d: aload 1
      // 1e: aconst_null
      // 1f: iload 5
      // 21: ifne 4c
      // 24: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 27: checkcast [I
      // 2a: arraylength
      // 2b: iload 6
      // 2d: if_icmpne 58
      // 30: goto 3d
      // 33: ldc2_w 1667820644675342969
      // 36: lload 3
      // 37: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Wp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 2
      // 3e: aconst_null
      // 3f: goto 4c
      // 42: ldc2_w 1667820644675342969
      // 45: lload 3
      // 46: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Wp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 4f: checkcast [I
      // 52: arraylength
      // 53: iload 6
      // 55: if_icmpeq 74
      // 58: new java/lang/IllegalArgumentException
      // 5b: dup
      // 5c: iload 6
      // 5e: aload 1
      // 5f: arraylength
      // 60: aload 2
      // 61: arraylength
      // 62: pop
      // 63: pop
      // 64: pop
      // 65: aconst_null
      // 66: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 69: athrow
      // 6a: ldc2_w 1667820644675342969
      // 6d: lload 3
      // 6e: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Wp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: athrow
      // 74: aload 0
      // 75: aload 1
      // 76: invokevirtual [I.clone ()Ljava/lang/Object;
      // 79: checkcast [I
      // 7c: putfield a/Wp.L [I
      // 7f: aload 0
      // 80: aload 2
      // 81: invokevirtual [I.clone ()Ljava/lang/Object;
      // 84: checkcast [I
      // 87: putfield a/Wp.u [I
      // 8a: return
      // try (13 -> 22): 23 java/lang/IllegalArgumentException
      // try (17 -> 29): 30 java/lang/IllegalArgumentException
      // try (34 -> 52): 52 java/lang/IllegalArgumentException
   }

   public native int z(jw var1);

   public native int i(jw var1);

   public double g(jw param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Wp.a J
      // 03: ldc2_w 107028123470851
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -7473732076113800343
      // 0b: lload 2
      // 0c: invokedynamic Ð (JJ)Z bsm=a/Wp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: aload 1
      // 13: invokevirtual a/Wp.z (La/jw;)I
      // 16: istore 5
      // 18: istore 4
      // 1a: aload 1
      // 1b: ldc2_w -7474732315723467962
      // 1e: lload 2
      // 1f: invokedynamic Í (Ljava/lang/Object;JJ)Z bsm=a/Wp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: iload 4
      // 26: ifeq 5a
      // 29: ifne 52
      // 2c: goto 39
      // 2f: ldc2_w -7474820951963050728
      // 32: lload 2
      // 33: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Wp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: iload 5
      // 3b: i2d
      // 3c: aload 1
      // 3d: ldc2_w -7474691562662045456
      // 40: lload 2
      // 41: invokedynamic Í (Ljava/lang/Object;JJ)D bsm=a/Wp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: dmul
      // 47: dreturn
      // 48: ldc2_w -7474820951963050728
      // 4b: lload 2
      // 4c: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Wp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: iload 5
      // 54: aload 0
      // 55: aload 1
      // 56: invokevirtual a/Wp.i (La/jw;)I
      // 59: iadd
      // 5a: istore 6
      // 5c: iload 6
      // 5e: iload 4
      // 60: ifeq aa
      // 63: sipush 17628
      // 66: ldc2_w 8421644747166130624
      // 69: lload 2
      // 6a: lxor
      // 6b: invokedynamic q (IJ)I bsm=a/Wp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: if_icmplt be
      // 73: goto 80
      // 76: ldc2_w -7474820951963050728
      // 79: lload 2
      // 7a: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Wp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: athrow
      // 80: iload 5
      // 82: iload 4
      // 84: ifeq af
      // 87: goto 94
      // 8a: ldc2_w -7474820951963050728
      // 8d: lload 2
      // 8e: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Wp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: athrow
      // 94: i2d
      // 95: iload 6
      // 97: i2d
      // 98: ldc2_w 0.6
      // 9b: dmul
      // 9c: dcmpl
      // 9d: goto aa
      // a0: ldc2_w -7474820951963050728
      // a3: lload 2
      // a4: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Wp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a9: athrow
      // aa: ifle be
      // ad: iload 5
      // af: i2d
      // b0: aload 1
      // b1: ldc2_w -7474691562662045456
      // b4: lload 2
      // b5: invokedynamic Í (Ljava/lang/Object;JJ)D bsm=a/Wp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ba: dmul
      // bb: goto bf
      // be: dconst_0
      // bf: dreturn
      // try (12 -> 19): 20 java/lang/IllegalArgumentException
      // try (18 -> 32): 32 java/lang/IllegalArgumentException
      // try (42 -> 51): 52 java/lang/IllegalArgumentException
      // try (45 -> 59): 60 java/lang/IllegalArgumentException
      // try (56 -> 70): 71 java/lang/IllegalArgumentException
   }

   public boolean P(jw param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Wp.a J
      // 03: ldc2_w 71681993860717
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -5608448472697923967
      // 0b: lload 2
      // 0c: invokedynamic Ð (JJ)Z bsm=a/Wp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: aload 1
      // 13: invokevirtual a/Wp.i (La/jw;)I
      // 16: istore 5
      // 18: istore 4
      // 1a: aload 1
      // 1b: ldc2_w -5608588019659744984
      // 1e: lload 2
      // 1f: invokedynamic Í (Ljava/lang/Object;JJ)Z bsm=a/Wp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: iload 4
      // 26: ifne 6b
      // 29: ifne 63
      // 2c: goto 39
      // 2f: ldc2_w -5608607077580114058
      // 32: lload 2
      // 33: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Wp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: iload 5
      // 3b: iload 4
      // 3d: ifne 5e
      // 40: goto 4d
      // 43: ldc2_w -5608607077580114058
      // 46: lload 2
      // 47: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Wp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: ifle 61
      // 50: goto 5d
      // 53: ldc2_w -5608607077580114058
      // 56: lload 2
      // 57: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Wp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: bipush 1
      // 5e: goto 62
      // 61: bipush 0
      // 62: ireturn
      // 63: aload 0
      // 64: aload 1
      // 65: invokevirtual a/Wp.z (La/jw;)I
      // 68: iload 5
      // 6a: iadd
      // 6b: istore 6
      // 6d: iload 6
      // 6f: iload 4
      // 71: ifne be
      // 74: sipush 17628
      // 77: ldc2_w 8421609402177358766
      // 7a: lload 2
      // 7b: lxor
      // 7c: invokedynamic q (IJ)I bsm=a/Wp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: if_icmplt c5
      // 84: goto 91
      // 87: ldc2_w -5608607077580114058
      // 8a: lload 2
      // 8b: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Wp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: athrow
      // 91: aload 0
      // 92: aload 1
      // 93: invokevirtual a/Wp.z (La/jw;)I
      // 96: iload 4
      // 98: ifne c2
      // 9b: goto a8
      // 9e: ldc2_w -5608607077580114058
      // a1: lload 2
      // a2: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Wp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: athrow
      // a8: i2d
      // a9: iload 6
      // ab: i2d
      // ac: ldc2_w 0.35
      // af: dmul
      // b0: dcmpg
      // b1: goto be
      // b4: ldc2_w -5608607077580114058
      // b7: lload 2
      // b8: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Wp.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd: athrow
      // be: ifgt c5
      // c1: bipush 1
      // c2: goto c6
      // c5: bipush 0
      // c6: ireturn
      // try (12 -> 19): 20 java/lang/IllegalArgumentException
      // try (18 -> 27): 28 java/lang/IllegalArgumentException
      // try (24 -> 33): 34 java/lang/IllegalArgumentException
      // try (48 -> 57): 58 java/lang/IllegalArgumentException
      // try (51 -> 67): 68 java/lang/IllegalArgumentException
      // try (62 -> 78): 79 java/lang/IllegalArgumentException
   }

   static {
      Loader.initClass(Wp.class);
      _5f800d88ccb1c09fd24caa99364cb182();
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

   private static native void _5f800d88ccb1c09fd24caa99364cb182();
}
