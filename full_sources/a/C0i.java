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

public class C0i {
   private final C00 l = new C00();
   private long w;
   private int t;
   private int C;
   private int k;
   private int v;
   private int q;
   private int A;
   private int D;
   private int G;
   private boolean V;
   private tt Y;
   private il z;
   private int T;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static long e;
   private static Object[] f;
   private static String[] g;

   public void S(tt param1, il param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/C0i.a J
      // 003: ldc2_w 63761639363520
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 45288044679160
      // 00f: lxor
      // 010: dup2
      // 011: bipush 32
      // 013: lushr
      // 014: l2i
      // 015: istore 6
      // 017: dup2
      // 018: bipush 32
      // 01a: lshl
      // 01b: bipush 48
      // 01d: lushr
      // 01e: l2i
      // 01f: istore 7
      // 021: dup2
      // 022: bipush 48
      // 024: lshl
      // 025: bipush 48
      // 027: lushr
      // 028: l2i
      // 029: istore 8
      // 02b: pop2
      // 02c: pop2
      // 02d: ldc2_w 2637952905260079096
      // 030: lload 4
      // 032: invokedynamic ö (JJ)I bsm=a/C0i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: istore 9
      // 039: aload 0
      // 03a: iload 9
      // 03c: ifne 0c6
      // 03f: getfield a/C0i.Y La/tt;
      // 042: aload 1
      // 043: if_acmpne 0a9
      // 046: goto 054
      // 049: ldc2_w 2636865109850145243
      // 04c: lload 4
      // 04e: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: athrow
      // 054: aload 0
      // 055: iload 9
      // 057: ifne 0c6
      // 05a: goto 068
      // 05d: ldc2_w 2636865109850145243
      // 060: lload 4
      // 062: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: athrow
      // 068: getfield a/C0i.z La/il;
      // 06b: aload 2
      // 06c: if_acmpne 0a9
      // 06f: goto 07d
      // 072: ldc2_w 2636865109850145243
      // 075: lload 4
      // 077: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: athrow
      // 07d: aload 0
      // 07e: getfield a/C0i.T I
      // 081: iload 9
      // 083: ifne 0ce
      // 086: goto 094
      // 089: ldc2_w 2636865109850145243
      // 08c: lload 4
      // 08e: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: athrow
      // 094: aload 1
      // 095: invokevirtual a/tt.E ()I
      // 098: if_icmpeq 0cd
      // 09b: goto 0a9
      // 09e: ldc2_w 2636865109850145243
      // 0a1: lload 4
      // 0a3: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: athrow
      // 0a9: aload 0
      // 0aa: invokevirtual a/C0i.D ()V
      // 0ad: aload 0
      // 0ae: aload 1
      // 0af: putfield a/C0i.Y La/tt;
      // 0b2: aload 0
      // 0b3: aload 2
      // 0b4: putfield a/C0i.z La/il;
      // 0b7: aload 0
      // 0b8: goto 0c6
      // 0bb: ldc2_w 2636865109850145243
      // 0be: lload 4
      // 0c0: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: athrow
      // 0c6: aload 1
      // 0c7: invokevirtual a/tt.E ()I
      // 0ca: putfield a/C0i.T I
      // 0cd: iload 3
      // 0ce: ifgt 0d2
      // 0d1: return
      // 0d2: aload 1
      // 0d3: invokevirtual a/tt.q ()J
      // 0d6: lstore 10
      // 0d8: lload 10
      // 0da: iload 9
      // 0dc: ifne 106
      // 0df: lconst_0
      // 0e0: lcmp
      // 0e1: ifgt 102
      // 0e4: goto 0f2
      // 0e7: ldc2_w 2636865109850145243
      // 0ea: lload 4
      // 0ec: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: athrow
      // 0f2: aload 0
      // 0f3: invokevirtual a/C0i.D ()V
      // 0f6: return
      // 0f7: ldc2_w 2636865109850145243
      // 0fa: lload 4
      // 0fc: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: athrow
      // 102: aload 0
      // 103: getfield a/C0i.w J
      // 106: lload 10
      // 108: iload 9
      // 10a: ifne 172
      // 10d: lcmp
      // 10e: iflt 134
      // 111: goto 11f
      // 114: ldc2_w 2636865109850145243
      // 117: lload 4
      // 119: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: athrow
      // 11f: aload 0
      // 120: getstatic a/C0i.e J
      // 123: putfield a/C0i.w J
      // 126: goto 134
      // 129: ldc2_w 2636865109850145243
      // 12c: lload 4
      // 12e: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: athrow
      // 134: aload 1
      // 135: aload 0
      // 136: getfield a/C0i.w J
      // 139: iload 3
      // 13a: i2l
      // 13b: aload 0
      // 13c: aload 2
      // 13d: iload 6
      // 13f: aload 1
      // 140: iload 7
      // 142: i2s
      // 143: iload 8
      // 145: i2s
      // 146: invokedynamic N (La/C0i;La/il;ILa/tt;SS)La/EI; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (La/wX;La/i9;)V, a/C0i.lambda$advance$0 (La/il;ILa/tt;SSLa/wX;La/i9;)V, (La/wX;La/i9;)V ]
      // 14b: invokevirtual a/tt.x (JJLa/EI;)V
      // 14e: aload 0
      // 14f: iload 9
      // 151: ifne 1f9
      // 154: dup
      // 155: getfield a/C0i.w J
      // 158: iload 3
      // 159: i2l
      // 15a: ladd
      // 15b: putfield a/C0i.w J
      // 15e: aload 0
      // 15f: getfield a/C0i.w J
      // 162: lload 10
      // 164: goto 172
      // 167: ldc2_w 2636865109850145243
      // 16a: lload 4
      // 16c: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: athrow
      // 172: lcmp
      // 173: ifge 182
      // 176: return
      // 177: ldc2_w 2636865109850145243
      // 17a: lload 4
      // 17c: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: athrow
      // 182: aload 0
      // 183: aload 0
      // 184: getfield a/C0i.t I
      // 187: putfield a/C0i.q I
      // 18a: aload 0
      // 18b: aload 0
      // 18c: getfield a/C0i.C I
      // 18f: putfield a/C0i.A I
      // 192: aload 0
      // 193: aload 0
      // 194: getfield a/C0i.k I
      // 197: putfield a/C0i.D I
      // 19a: aload 0
      // 19b: aload 0
      // 19c: getfield a/C0i.v I
      // 19f: putfield a/C0i.G I
      // 1a2: aload 0
      // 1a3: sipush 14476
      // 1a6: ldc2_w 6806624145961466823
      // 1a9: lload 4
      // 1ab: lxor
      // 1ac: invokedynamic h (IJ)I bsm=a/C0i.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: putfield a/C0i.V Z
      // 1b4: aload 0
      // 1b5: getfield a/C0i.l La/C00;
      // 1b8: invokevirtual a/C00.c ()V
      // 1bb: aload 0
      // 1bc: getstatic a/C0i.e J
      // 1bf: putfield a/C0i.w J
      // 1c2: aload 0
      // 1c3: sipush 22972
      // 1c6: ldc2_w 1178496268938762998
      // 1c9: lload 4
      // 1cb: lxor
      // 1cc: invokedynamic h (IJ)I bsm=a/C0i.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: putfield a/C0i.t I
      // 1d4: aload 0
      // 1d5: sipush 22972
      // 1d8: ldc2_w 1178496268938762998
      // 1db: lload 4
      // 1dd: lxor
      // 1de: invokedynamic h (IJ)I bsm=a/C0i.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: putfield a/C0i.C I
      // 1e6: aload 0
      // 1e7: sipush 22972
      // 1ea: ldc2_w 1178496268938762998
      // 1ed: lload 4
      // 1ef: lxor
      // 1f0: invokedynamic h (IJ)I bsm=a/C0i.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f5: putfield a/C0i.k I
      // 1f8: aload 0
      // 1f9: sipush 22972
      // 1fc: ldc2_w 1178496268938762998
      // 1ff: lload 4
      // 201: lxor
      // 202: invokedynamic h (IJ)I bsm=a/C0i.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 207: putfield a/C0i.v I
      // 20a: return
      // try (33 -> 39): 40 a/Pl
      // try (36 -> 47): 48 a/Pl
      // try (44 -> 55): 56 a/Pl
      // try (52 -> 64): 65 a/Pl
      // try (60 -> 72): 73 a/Pl
      // try (69 -> 86): 87 a/Pl
      // try (100 -> 106): 107 a/Pl
      // try (103 -> 114): 114 a/Pl
      // try (120 -> 125): 126 a/Pl
      // try (123 -> 133): 134 a/Pl
      // try (138 -> 165): 166 a/Pl
      // try (170 -> 173): 173 a/Pl
   }

   public C00 G() {
      return this.l;
   }

   public native void D();

   public boolean p() {
      return this.V;
   }

   public native int o();

   public native int w();

   public native int Q(Nh var1);

   public float G(Nh param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/C0i.a J
      // 03: ldc2_w 119714949891826
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 8190886297393985094
      // 0b: lload 2
      // 0c: invokedynamic ö (JJ)I bsm=a/C0i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 1
      // 12: invokevirtual a/Nh.S ()I
      // 15: istore 5
      // 17: istore 4
      // 19: iload 5
      // 1b: iload 4
      // 1d: ifeq 42
      // 20: ifgt 3e
      // 23: goto 30
      // 26: ldc2_w 8190450974275409129
      // 29: lload 2
      // 2a: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: fconst_0
      // 31: goto 4b
      // 34: ldc2_w 8190450974275409129
      // 37: lload 2
      // 38: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: aload 0
      // 3f: getfield a/C0i.q I
      // 42: i2f
      // 43: iload 5
      // 45: i2f
      // 46: fdiv
      // 47: fconst_1
      // 48: invokestatic java/lang/Math.min (FF)F
      // 4b: freturn
      // try (11 -> 15): 16 a/Pl
      // try (14 -> 22): 22 a/Pl
   }

   static {
      Loader.initClass(C0i.class);
      _7f924735d1dff353a4fa73dc4e4e76c8();
   }

   private static native Pl a(Pl var0);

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

   private static native void _7f924735d1dff353a4fa73dc4e4e76c8();
}
