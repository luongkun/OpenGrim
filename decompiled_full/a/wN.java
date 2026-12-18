package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentMap;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class wN {
   private static double n;
   private static double X;
   private static OS Z;
   private final Map<Object, c8> k;
   private final int[] a;
   private final double[] x;
   private boolean w;
   private boolean e;
   private static long b;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map f;
   private static Object[] g;
   private static String[] h;

   public wN() {
      long var1 = b ^ 133577039628917L;
      super();
      this.k = new IdentityHashMap<>();
      this.a = new int[a<"t">(29065, 4693274392612072216L ^ var1)];
      this.x = new double[a<"t">(2653, 199131505617146063L ^ var1)];
      b<"q">(this, 6542594169764106844L, var1);
   }

   @EventHandler(priority = Priority.HIGH)
   public void m(Y_ var1) {
      long var2 = b ^ 93542559479868L;
      long var4 = var2 ^ 28949700108979L;
      long var6 = var2 ^ 76217193143252L;
      long var8 = b<"q">(this.x, this.a, 7538163568880887359L, var2);
      int var10001 = b<"q">(var8, 7537189688569994157L, var2);
      Object[] var10004 = new Object[]{null, var4};
      var10004[0] = var10001;
      this.p(var10004);
      var10001 = b<"q">(var8, 7538581024012902140L, var2);
      var10004 = new Object[]{null, var6};
      var10004[0] = var10001;
      this.e(var10004);
   }

   @EventHandler(priority = Priority.LOWEST)
   public native void i(Y5 var1);

   @EventHandler
   public native void K(Yr var1);

   public native void w(Object var1, int var2, Priority var3);

   public native void H(Object var1, CP var2, Priority var3);

   public native boolean F(Object var1, int var2);

   public native boolean R(Object var1, CP var2);

   public native void A(Object var1, int var2, long var3);

   public native void N(Object var1, CP var2, long var3);

   public native boolean M(CP var1);

   public native boolean Q(int var1);

   public native boolean F(int var1);

   public native void J(Object var1);

   public native boolean h(Object var1, int var2, OS var3, Priority var4);

   private native @Nullable wb l(Object[] var1);

   public native boolean a(Object var1, wb var2, OS var3, Priority var4);

   public native wb v(int var1);

   public native wb N(int var1, CFl var2);

   public native wb L();

   public boolean d() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/wN.b J
      // 03: ldc2_w 62047821887908
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -1648691596183859812
      // 0b: lload 1
      // 0c: invokedynamic q (JJ)[Ljava/lang/String; bsm=a/wN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnull 38
      // 17: getfield a/wN.e Z
      // 1a: ifne 7d
      // 1d: goto 2a
      // 20: ldc2_w -1655131542216385174
      // 23: lload 1
      // 24: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/wN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: goto 38
      // 2e: ldc2_w -1655131542216385174
      // 31: lload 1
      // 32: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/wN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: getfield a/wN.w Z
      // 3b: aload 3
      // 3c: ifnull 7a
      // 3f: ifne 79
      // 42: goto 4f
      // 45: ldc2_w -1655131542216385174
      // 48: lload 1
      // 49: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/wN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: aload 0
      // 50: getfield a/wN.k Ljava/util/Map;
      // 53: invokeinterface java/util/Map.isEmpty ()Z 1
      // 58: aload 3
      // 59: ifnull 7a
      // 5c: goto 69
      // 5f: ldc2_w -1655131542216385174
      // 62: lload 1
      // 63: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/wN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: ifne 7d
      // 6c: goto 79
      // 6f: ldc2_w -1655131542216385174
      // 72: lload 1
      // 73: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/wN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: bipush 1
      // 7a: goto 7e
      // 7d: bipush 0
      // 7e: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 19): 20 a/Pl
      // try (24 -> 28): 29 a/Pl
      // try (27 -> 38): 39 a/Pl
      // try (33 -> 44): 45 a/Pl
   }

   public native void j(Object var1);

   private native void p(Object[] var1);

   native void B(Object[] var1);

   private native void e(Object[] var1);

   private static native Priority O(Object[] var0);

   static {
      Loader.initClass(wN.class);
      _25a9971a77c7b66b2cc47521a07a96db();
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

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      int var11 = -1;
      int var12 = var9;

      do {
         var11++;
         var12++;
      } while ((var12 = var6.indexOf(8, var12)) > -1);

      int var13;
      Class[] var14 = new Class[var13 = var11 - 1];
      Class var15 = null;
      var12 = var9 + 1;

      for (int var16 = 0; var16 < var11; var16++) {
         int var17 = var6.indexOf(8, var12);
         var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = a(var23, var10, var15, var13, var14);
         if (var26 != null) {
            g[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(505057747794689L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = b(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  g[var4] = new SimpleImmutableEntry<>(var19, var8);
                  return var19;
               }
            }
         }

         if (var23.getName().equals("java.lang.Object")) {
            StringBuffer var28 = new StringBuffer();
            var28.append("NoSuchMethodException in ").append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
            int var29 = 0;

            while (var29 < var13) {
               var28.append(var14[var29].getName());
               if (++var29 < var13) {
                  var28.append(", ");
               }
            }

            var28.append(')');
            throw new RuntimeException(var28.toString());
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(505057747794689L, 0L);
         }
      }
   }

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _25a9971a77c7b66b2cc47521a07a96db();
}
