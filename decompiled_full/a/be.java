package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import native.Loader;

public class be {
   private static int P;
   private int[] o;
   private double[] a;
   private int[] v;
   private int d;
   private static long b;
   private static String[] c;
   private static ConcurrentMap e;
   private static Map f;
   private static long[] g;
   private static ConcurrentMap h;
   private static Map i;
   private static Object[] j;
   private static String[] k;

   public be(int var1) {
      long var2 = b ^ 75029808342188L;
      boolean var4 = c<"Ë">(5679965493902275669L, var2);
      super();
      if (var4) {
         try {
            if (var1 < 1) {
               throw new IllegalArgumentException((String)null);
            }
         } catch (IllegalArgumentException var5) {
            throw c<"Ë">(var5, 5680122408489435298L, var2);
         }

         this.o = new int[var1];
         this.a = new double[var1];
         this.v = new int[var1];
         Arrays.fill(this.v, -1);
      }
   }

   public boolean u() {
      long var1 = b ^ 70806549427159L;
      boolean var3 = c<"Ë">(6460560858578402998L, var1);

      try {
         if (var3) {
            return (boolean)this.d;
         }

         if (this.d == 0) {
            return true;
         }
      } catch (IllegalArgumentException var4) {
         throw c<"Ë">(var4, 6460657090059098073L, var1);
      }

      return false;
   }

   public native int F();

   public native boolean n(int var1);

   public native void F(int var1, double var2);

   public int Z() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/be.b J
      // 003: ldc2_w 113260215801870
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 32474649494261
      // 00d: lxor
      // 00e: lstore 3
      // 00f: pop2
      // 010: ldc2_w -5588569412061263625
      // 013: lload 1
      // 014: invokedynamic Ë (JJ)Z bsm=a/be.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019: istore 5
      // 01b: aload 0
      // 01c: iload 5
      // 01e: ifeq 048
      // 021: getfield a/be.d I
      // 024: ifne 047
      // 027: goto 034
      // 02a: ldc2_w -5588410771105956864
      // 02d: lload 1
      // 02e: invokedynamic Ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/be.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: athrow
      // 034: new java/lang/IllegalStateException
      // 037: dup
      // 038: aconst_null
      // 039: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 03c: athrow
      // 03d: ldc2_w -5588410771105956864
      // 040: lload 1
      // 041: invokedynamic Ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/be.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: athrow
      // 047: aload 0
      // 048: getfield a/be.o [I
      // 04b: bipush 0
      // 04c: iaload
      // 04d: istore 6
      // 04f: iload 5
      // 051: ifeq 0c1
      // 054: getstatic a/be.Z Z
      // 057: ifne 0af
      // 05a: goto 067
      // 05d: ldc2_w -5588410771105956864
      // 060: lload 1
      // 061: invokedynamic Ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/be.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: athrow
      // 067: aload 0
      // 068: getfield a/be.v [I
      // 06b: iload 6
      // 06d: iload 5
      // 06f: ifeq 0b5
      // 072: goto 07f
      // 075: ldc2_w -5588410771105956864
      // 078: lload 1
      // 079: invokedynamic Ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/be.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: athrow
      // 07f: iaload
      // 080: ifeq 0af
      // 083: goto 090
      // 086: ldc2_w -5588410771105956864
      // 089: lload 1
      // 08a: invokedynamic Ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/be.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: athrow
      // 090: new java/lang/AssertionError
      // 093: dup
      // 094: sipush 9041
      // 097: ldc2_w 212572591942300450
      // 09a: lload 1
      // 09b: lxor
      // 09c: invokedynamic a (IJ)Ljava/lang/String; bsm=a/be.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 0a4: athrow
      // 0a5: ldc2_w -5588410771105956864
      // 0a8: lload 1
      // 0a9: invokedynamic Ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/be.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: athrow
      // 0af: aload 0
      // 0b0: getfield a/be.v [I
      // 0b3: iload 6
      // 0b5: bipush -1
      // 0b6: iastore
      // 0b7: aload 0
      // 0b8: dup
      // 0b9: getfield a/be.d I
      // 0bc: bipush 1
      // 0bd: isub
      // 0be: putfield a/be.d I
      // 0c1: aload 0
      // 0c2: getfield a/be.d I
      // 0c5: iload 5
      // 0c7: ifeq 12e
      // 0ca: ifle 12c
      // 0cd: goto 0da
      // 0d0: ldc2_w -5588410771105956864
      // 0d3: lload 1
      // 0d4: invokedynamic Ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/be.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: athrow
      // 0da: aload 0
      // 0db: getfield a/be.o [I
      // 0de: bipush 0
      // 0df: aload 0
      // 0e0: getfield a/be.o [I
      // 0e3: aload 0
      // 0e4: getfield a/be.d I
      // 0e7: iaload
      // 0e8: iastore
      // 0e9: aload 0
      // 0ea: getfield a/be.a [D
      // 0ed: bipush 0
      // 0ee: aload 0
      // 0ef: getfield a/be.a [D
      // 0f2: aload 0
      // 0f3: getfield a/be.d I
      // 0f6: daload
      // 0f7: dastore
      // 0f8: aload 0
      // 0f9: getfield a/be.v [I
      // 0fc: aload 0
      // 0fd: getfield a/be.o [I
      // 100: bipush 0
      // 101: iaload
      // 102: bipush 0
      // 103: iastore
      // 104: aload 0
      // 105: lload 3
      // 106: bipush 0
      // 107: bipush 2
      // 108: anewarray 4
      // 10b: dup_x1
      // 10c: swap
      // 10d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 110: bipush 1
      // 111: swap
      // 112: aastore
      // 113: dup_x2
      // 114: dup_x2
      // 115: pop
      // 116: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 119: bipush 0
      // 11a: swap
      // 11b: aastore
      // 11c: invokevirtual a/be.h ([Ljava/lang/Object;)V
      // 11f: goto 12c
      // 122: ldc2_w -5588410771105956864
      // 125: lload 1
      // 126: invokedynamic Ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/be.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: athrow
      // 12c: iload 6
      // 12e: ireturn
      // try (14 -> 19): 20 java/lang/IllegalArgumentException
      // try (17 -> 29): 29 java/lang/IllegalArgumentException
      // try (38 -> 42): 43 java/lang/IllegalArgumentException
      // try (40 -> 52): 53 java/lang/IllegalArgumentException
      // try (47 -> 59): 60 java/lang/IllegalArgumentException
      // try (57 -> 73): 73 java/lang/IllegalArgumentException
      // try (88 -> 93): 94 java/lang/IllegalArgumentException
      // try (92 -> 143): 144 java/lang/IllegalArgumentException
   }

   public native void I();

   private native void f(Object[] var1);

   private native void h(Object[] var1);

   private native void o(Object[] var1);

   private native void n(Object[] var1);

   private native void T(Object[] var1);

   private native void l(Object[] var1);

   static {
      Loader.initClass(be.class);
      _3b349ef422494073a1545a9c465d0dc2();
   }

   private static native IllegalArgumentException a(IllegalArgumentException var0);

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

   private static native void _3b349ef422494073a1545a9c465d0dc2();
}
