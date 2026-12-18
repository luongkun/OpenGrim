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

public class C01 extends C0c {
   private final CEs s;
   private final int A;
   private static String E;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map e;
   private static Object[] h;
   private static String[] i;

   public C01(int var1) {
      this(null, var1);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public C01(CEs var1, int var2) {
      long var3 = a ^ 104646021829460L;
      int var10000 = c<"G">(5541311328162408040L, var3);
      super();
      int var5 = var10000;

      label31: {
         label30: {
            label29: {
               try {
                  var10000 = var2;
                  if (var5 != 0) {
                     break label29;
                  }

                  if (var2 < 0) {
                     break label30;
                  }
               } catch (IllegalArgumentException var8) {
                  throw c<"G">(var8, 5539840196088423677L, var3);
               }

               var10000 = var2;
            }

            try {
               if (var10000 <= a<"g">(11361, 2240016751920943983L ^ var3)) {
                  break label31;
               }
            } catch (IllegalArgumentException var7) {
               throw c<"G">(var7, 5539840196088423677L, var3);
            }
         }

         try {
            throw new IllegalArgumentException((String)null);
         } catch (IllegalArgumentException var6) {
            throw c<"G">(var6, 5539840196088423677L, var3);
         }
      }

      this.s = var1;
      this.A = var2;
   }

   public int S() {
      return this.A;
   }

   @Override
   public Pg m() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/C01.a J
      // 03: ldc2_w 10445763774085
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 1817080903382838260
      // 0b: lload 1
      // 0c: invokedynamic G (JJ)I bsm=a/C01.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifeq 38
      // 17: getfield a/C01.s La/CEs;
      // 1a: ifnull 3e
      // 1d: goto 2a
      // 20: ldc2_w 1814987905663807788
      // 23: lload 1
      // 24: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C01.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: goto 38
      // 2e: ldc2_w 1814987905663807788
      // 31: lload 1
      // 32: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C01.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: getfield a/C01.s La/CEs;
      // 3b: goto 50
      // 3e: ldc2_w 1817048296869101954
      // 41: lload 1
      // 42: invokedynamic j (JJ)La/mx; bsm=a/C01.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: ldc2_w 1815083354422716765
      // 4a: lload 1
      // 4b: invokedynamic B (Ljava/lang/Object;JJ)La/z1; bsm=a/C01.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: astore 4
      // 52: aload 4
      // 54: iload 3
      // 55: ifeq 7e
      // 58: ifnonnull 7c
      // 5b: goto 68
      // 5e: ldc2_w 1814987905663807788
      // 61: lload 1
      // 62: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C01.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: ldc2_w 1815270703690573012
      // 6b: lload 1
      // 6c: invokedynamic j (JJ)La/Pg; bsm=a/C01.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: areturn
      // 72: ldc2_w 1814987905663807788
      // 75: lload 1
      // 76: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C01.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: athrow
      // 7c: aload 4
      // 7e: ldc2_w 1815204656602978111
      // 81: lload 1
      // 82: invokedynamic B (Ljava/lang/Object;JJ)La/CJT; bsm=a/C01.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: aload 0
      // 88: getfield a/C01.A I
      // 8b: ldc2_w 1815335837422409092
      // 8e: lload 1
      // 8f: invokedynamic B (Ljava/lang/Object;IJJ)La/Pg; bsm=a/C01.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: areturn
      // try (8 -> 13): 14 java/lang/IllegalArgumentException
      // try (11 -> 19): 20 java/lang/IllegalArgumentException
      // try (33 -> 37): 38 java/lang/IllegalArgumentException
      // try (36 -> 46): 46 java/lang/IllegalArgumentException
   }

   @Override
   public int Q() {
      long var1 = a ^ 121324238916866L;
      return a<"g">(576, 4580652863417787161L ^ var1) + this.A;
   }

   public static void p(String var0) {
      E = var0;
   }

   public static String B() {
      return E;
   }

   static {
      Loader.initClass(C01.class);
      _238ae5b4d468b1ca141cbb4331cef9cb();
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

   private static native void _238ae5b4d468b1ca141cbb4331cef9cb();
}
