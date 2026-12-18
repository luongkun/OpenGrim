package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class Gc {
   private static v f;
   private final Bp I;
   private final Consumer<v> C;
   private final Runnable x;
   private final CopyOnWriteArrayList<Runnable> R;
   private final wI U;
   private volatile @Nullable fg L;
   private volatile v K;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public Gc(Bp param1, Consumer<v> param2, Runnable param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Gc.a J
      // 03: ldc2_w 21797419002947
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w 5182725383138715941
      // 0c: lload 4
      // 0e: invokedynamic Ú (JJ)Z bsm=a/Gc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: aload 0
      // 14: invokespecial java/lang/Object.<init> ()V
      // 17: aload 0
      // 18: new java/util/concurrent/CopyOnWriteArrayList
      // 1b: dup
      // 1c: invokespecial java/util/concurrent/CopyOnWriteArrayList.<init> ()V
      // 1f: putfield a/Gc.R Ljava/util/concurrent/CopyOnWriteArrayList;
      // 22: istore 6
      // 24: aload 0
      // 25: new a/wI
      // 28: dup
      // 29: invokespecial a/wI.<init> ()V
      // 2c: putfield a/Gc.U La/wI;
      // 2f: aload 0
      // 30: getstatic a/Gc.f La/v;
      // 33: putfield a/Gc.K La/v;
      // 36: aload 0
      // 37: aload 1
      // 38: aconst_null
      // 39: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 3c: checkcast a/Bp
      // 3f: putfield a/Gc.I La/Bp;
      // 42: aload 0
      // 43: aload 2
      // 44: aconst_null
      // 45: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 48: checkcast java/util/function/Consumer
      // 4b: putfield a/Gc.C Ljava/util/function/Consumer;
      // 4e: aload 0
      // 4f: aload 3
      // 50: aconst_null
      // 51: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 54: checkcast java/lang/Runnable
      // 57: putfield a/Gc.x Ljava/lang/Runnable;
      // 5a: iload 6
      // 5c: ifne 94
      // 5f: ldc2_w 5182283643715958675
      // 62: lload 4
      // 64: invokedynamic Ú (JJ)Z bsm=a/Gc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: ifeq 89
      // 6c: goto 7a
      // 6f: ldc2_w 5182993152461497360
      // 72: lload 4
      // 74: invokedynamic Ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/Gc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: athrow
      // 7a: bipush 0
      // 7b: goto 8a
      // 7e: ldc2_w 5182993152461497360
      // 81: lload 4
      // 83: invokedynamic Ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/Gc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: athrow
      // 89: bipush 1
      // 8a: ldc2_w 5183066447858606472
      // 8d: lload 4
      // 8f: invokedynamic Ú (ZJJ)V bsm=a/Gc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: return
      // try (15 -> 47): 48 a/Pl
      // try (43 -> 54): 54 a/Pl
   }

   public native void k();

   public native CompletableFuture<Void> W();

   public native CompletableFuture<c> s(_v var1, int[] var2, int[] var3);

   public native CompletableFuture<c> I(_v var1);

   public native CompletableFuture<Mt> I(List<nk> var1);

   public native CompletableFuture<Void> n(String var1, UUID var2, String var3);

   public native void o();

   public native wI F();

   public native @Nullable fg Y();

   public native c b();

   public native Mt S();

   public native v E();

   public native void r();

   public native void v(Runnable var1);

   public native void p(Runnable var1);

   private native void y(long var1, fg var3);

   private native void Y(short var1, int var2, char var3, W8 var4);

   static {
      Loader.initClass(Gc.class);
      _96a1384b2239ffa1763a7bdf3e1eeff3();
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

   private static native void _96a1384b2239ffa1763a7bdf3e1eeff3();
}
