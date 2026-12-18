package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;
import native.Loader;

public class y8 implements dw {
   private static i9 N;
   private final M o;
   private final yV E;
   private final List<CJw> P;
   private final int d;
   private final boolean c;
   private final long f;
   private static long a;
   private static Object[] b;
   private static String[] e;

   private y8(yV var1, List<CJw> var2, int var3, boolean var4) {
      long var5 = a ^ 85674649541162L;
      super();
      this.f = System.nanoTime();
      this.o = a<"Ø">(var1, -8082813853345213270L, var5);
      this.E = var1;
      this.P = var2;
      this.d = var3;
      this.c = var4;
   }

   public static native y8 M(il var0, oH var1, Rq var2);

   public static y8 k(il var0, oH var1) {
      long var2 = a ^ 96161981843839L;
      Objects.requireNonNull(var0, null);
      boolean var10000 = a<"Y">(2054405170786635405L, var2);
      Objects.requireNonNull(var1, null);
      boolean var4 = var10000;
      ArrayList var5 = new ArrayList();

      for (g7 var7 : a<"Ø">(var1, 2054532248446037341L, var2)) {
         CNZ var8 = a<"Ø">(var7, 2054240926552703940L, var2);

         label24: {
            try {
               if (var8 == a<"Á">(2055693009605411696L, var2)) {
                  var11 = a<"Ø">(var7, 2053849406886462123L, var2);
                  break label24;
               }
            } catch (Pl var10) {
               throw a<"Y">(var10, 2054203881151861620L, var2);
            }

            var11 = null;
         }

         sG var9 = var11;
         var5.add(new CJw(a<"Ø">(var7, 2057276534973515402L, var2), var8, var9));
         if (!var4) {
            break;
         }
      }

      return new y8(a<"Y">(var1, 2053721902997120200L, var2), List.copyOf(var5), a<"Ø">(var0, 2053868505372834246L, var2), false);
   }

   public native M y();

   public native long O();

   public native yV d();

   public native List<CJw> D();

   public boolean Q() {
      return this.c;
   }

   public native boolean l(wX var1);

   @Override
   public i9 G(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/y8.a J
      // 03: ldc2_w 18597665557367
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w 2202099578502394509
      // 0c: lload 4
      // 0e: invokedynamic Y (JJ)Z bsm=a/y8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: istore 6
      // 15: aload 0
      // 16: iload 6
      // 18: ifne 47
      // 1b: iload 1
      // 1c: iload 3
      // 1d: ldc2_w 2198949717219344015
      // 20: lload 4
      // 22: invokedynamic Ø (Ljava/lang/Object;IIJJ)Z bsm=a/y8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: ifeq 5a
      // 2a: goto 38
      // 2d: ldc2_w 2200492292067955068
      // 30: lload 4
      // 32: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/y8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: aload 0
      // 39: goto 47
      // 3c: ldc2_w 2200492292067955068
      // 3f: lload 4
      // 41: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/y8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: getfield a/y8.E La/yV;
      // 4a: iload 1
      // 4b: iload 2
      // 4c: iload 3
      // 4d: ldc2_w 2200859635675452830
      // 50: lload 4
      // 52: invokedynamic Ø (Ljava/lang/Object;IIIJJ)La/i9; bsm=a/y8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: goto 5d
      // 5a: getstatic a/y8.N La/i9;
      // 5d: areturn
      // try (8 -> 17): 18 a/Pl
      // try (11 -> 23): 24 a/Pl
   }

   @Override
   public boolean c(int param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/y8.a J
      // 03: ldc2_w 99612004765052
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 1766580474231862406
      // 0b: lload 3
      // 0c: invokedynamic Y (JJ)Z bsm=a/y8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 5
      // 13: iload 1
      // 14: iload 5
      // 16: ifne 5a
      // 19: bipush 4
      // 1a: ishr
      // 1b: aload 0
      // 1c: getfield a/y8.o La/M;
      // 1f: ldc2_w 1765631459768458316
      // 22: lload 3
      // 23: invokedynamic Ø (Ljava/lang/Object;JJ)I bsm=a/y8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: if_icmpne 7b
      // 2b: goto 38
      // 2e: ldc2_w 1766240524163159927
      // 31: lload 3
      // 32: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/y8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: iload 2
      // 39: iload 5
      // 3b: ifne 78
      // 3e: goto 4b
      // 41: ldc2_w 1766240524163159927
      // 44: lload 3
      // 45: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/y8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: bipush 4
      // 4c: ishr
      // 4d: goto 5a
      // 50: ldc2_w 1766240524163159927
      // 53: lload 3
      // 54: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/y8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: aload 0
      // 5b: getfield a/y8.o La/M;
      // 5e: ldc2_w 1765964226668606457
      // 61: lload 3
      // 62: invokedynamic Ø (Ljava/lang/Object;JJ)I bsm=a/y8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: if_icmpne 7b
      // 6a: bipush 1
      // 6b: goto 78
      // 6e: ldc2_w 1766240524163159927
      // 71: lload 3
      // 72: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/y8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: goto 7c
      // 7b: bipush 0
      // 7c: ireturn
      // try (8 -> 19): 20 a/Pl
      // try (11 -> 27): 28 a/Pl
      // try (24 -> 34): 35 a/Pl
      // try (39 -> 46): 47 a/Pl
   }

   @Override
   public native int x();

   @Override
   public native int Z();

   static {
      Loader.initClass(y8.class);
      _c9a7db27289a4ec936ccb9806fd7459e();
   }

   private static native Pl a(Pl var0);

   private static native int a(long var0, long var2);

   private static native void a();

   private static native Class b(long var0, long var2);

   private static native Field a(Class var0, String var1, Class var2);

   private static native Field b(Class var0, String var1, Class var2);

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = e[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            b[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  b[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(1701764318696993L, 0L);
         }
      }
   }

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(long var0, long var2);

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native void _c9a7db27289a4ec936ccb9806fd7459e();
}
