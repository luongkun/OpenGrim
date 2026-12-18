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

public class C0y extends C0c {
   private final CEs q;
   private final int C;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map e;
   private static Object[] h;
   private static String[] i;

   public C0y(int var1) {
      this(null, var1);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public C0y(CEs var1, int var2) {
      long var3 = a ^ 126447825047657L;
      int var10000 = c<"Ë">(6031749239522637202L, var3);
      super();
      int var5 = var10000;

      label42: {
         label37: {
            try {
               var10000 = var2;
               if (var5 == 0) {
                  break label37;
               }

               if (var2 < 0) {
                  break label42;
               }
            } catch (IllegalArgumentException var9) {
               throw c<"Ë">(var9, 6031552100526190450L, var3);
            }

            var10000 = var2;
         }

         try {
            if (var10000 > a<"p">(9013, 4548731867811310451L ^ var3)) {
               break label42;
            }
         } catch (IllegalArgumentException var8) {
            throw c<"Ë">(var8, 6031552100526190450L, var3);
         }

         try {
            this.q = var1;
            this.C = var2;
            if (!c<"Ë">(6031821660886826140L, var3)) {
               c<"Ë">(++var5, 6031027610238186494L, var3);
            }

            return;
         } catch (IllegalArgumentException var7) {
            throw c<"Ë">(var7, 6031552100526190450L, var3);
         }
      }

      try {
         throw new IllegalArgumentException((String)null);
      } catch (IllegalArgumentException var6) {
         throw c<"Ë">(var6, 6031552100526190450L, var3);
      }
   }

   public native int S();

   @Override
   public Pg m() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/C0y.a J
      // 03: ldc2_w 25837826185964
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 1815082071269900055
      // 0b: lload 1
      // 0c: invokedynamic Ë (JJ)I bsm=a/C0y.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifeq 38
      // 17: getfield a/C0y.q La/CEs;
      // 1a: ifnull 3e
      // 1d: goto 2a
      // 20: ldc2_w 1815237428955162103
      // 23: lload 1
      // 24: invokedynamic Ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0y.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: goto 38
      // 2e: ldc2_w 1815237428955162103
      // 31: lload 1
      // 32: invokedynamic Ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0y.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: getfield a/C0y.q La/CEs;
      // 3b: goto 50
      // 3e: ldc2_w 1817129693030644528
      // 41: lload 1
      // 42: invokedynamic B (JJ)La/mx; bsm=a/C0y.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: ldc2_w 1815151391465633712
      // 4a: lload 1
      // 4b: invokedynamic ó (Ljava/lang/Object;JJ)La/z1; bsm=a/C0y.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: astore 4
      // 52: aload 4
      // 54: iload 3
      // 55: ifeq 7e
      // 58: ifnonnull 7c
      // 5b: goto 68
      // 5e: ldc2_w 1815237428955162103
      // 61: lload 1
      // 62: invokedynamic Ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0y.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: ldc2_w 1815345770582272708
      // 6b: lload 1
      // 6c: invokedynamic B (JJ)La/Pg; bsm=a/C0y.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: areturn
      // 72: ldc2_w 1815237428955162103
      // 75: lload 1
      // 76: invokedynamic Ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0y.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: athrow
      // 7c: aload 4
      // 7e: ldc2_w 1815226725160446099
      // 81: lload 1
      // 82: invokedynamic ó (Ljava/lang/Object;JJ)La/CJT; bsm=a/C0y.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: aload 0
      // 88: getfield a/C0y.C I
      // 8b: sipush 11654
      // 8e: ldc2_w 3345588235362381636
      // 91: lload 1
      // 92: lxor
      // 93: invokedynamic p (IJ)I bsm=a/C0y.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: iadd
      // 99: ldc2_w 1815434436186970665
      // 9c: lload 1
      // 9d: invokedynamic ó (Ljava/lang/Object;IJJ)La/Pg; bsm=a/C0y.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: areturn
      // try (8 -> 13): 14 java/lang/IllegalArgumentException
      // try (11 -> 19): 20 java/lang/IllegalArgumentException
      // try (33 -> 37): 38 java/lang/IllegalArgumentException
      // try (36 -> 46): 46 java/lang/IllegalArgumentException
   }

   @Override
   public native int Q();

   static {
      Loader.initClass(C0y.class);
      _b2bf59b7569ab986f746cdaa74a8f095();
   }

   private static native IllegalArgumentException a(IllegalArgumentException var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native void _b2bf59b7569ab986f746cdaa74a8f095();
}
