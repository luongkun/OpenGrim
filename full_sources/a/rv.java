package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class rv {
   final HO Y;
   public final HO n;
   public final SW f;
   public final y5 X;
   private final Runnable j;
   private @Nullable AG W;
   private static String[] i;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public rv(Uj var1, Oz var2, Runnable var3) {
      long var4 = a ^ 83269405943837L;
      long var10001 = var4 ^ 91692967092100L;
      int var6 = (int)((var4 ^ 91692967092100L) >>> 48);
      int var7 = (int)((var4 ^ 91692967092100L) << 16 >>> 48);
      int var8 = (int)(var10001 << 32 >>> 32);
      super();
      this.j = var3;
      this.Y = a<"õ">(var1, false, 3666498687994701887L, var4);
      this.n = a<"õ">(var1, true, 3666498687994701887L, var4);
      this.f = new SW(var1, var2, this::B);
      this.X = new y5(var1, var2, var3);
   }

   public native void V(AG var1, boolean var2);

   public native void l();

   public native void T();

   public native void s();

   private void B(short param1, short param2, int param3, od param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: iload 1
      // 01: i2l
      // 02: bipush 48
      // 04: lshl
      // 05: iload 2
      // 06: i2l
      // 07: bipush 48
      // 09: lshl
      // 0a: bipush 16
      // 0c: lushr
      // 0d: lor
      // 0e: iload 3
      // 0f: i2l
      // 10: bipush 32
      // 12: lshl
      // 13: bipush 32
      // 15: lushr
      // 16: lor
      // 17: getstatic a/rv.a J
      // 1a: lxor
      // 1b: lstore 5
      // 1d: ldc2_w -604965857220435405
      // 20: lload 5
      // 22: invokedynamic û (JJ)[Ljava/lang/String; bsm=a/rv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: astore 7
      // 29: aload 0
      // 2a: aload 7
      // 2c: ifnull 63
      // 2f: getfield a/rv.W La/AG;
      // 32: ifnull 62
      // 35: goto 43
      // 38: ldc2_w -605112017587485813
      // 3b: lload 5
      // 3d: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/rv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: aload 0
      // 44: getfield a/rv.W La/AG;
      // 47: aload 4
      // 49: ldc2_w -604176349728311950
      // 4c: lload 5
      // 4e: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/AG; bsm=a/rv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: pop
      // 54: goto 62
      // 57: ldc2_w -605112017587485813
      // 5a: lload 5
      // 5c: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/rv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: athrow
      // 62: aload 0
      // 63: getfield a/rv.j Ljava/lang/Runnable;
      // 66: invokeinterface java/lang/Runnable.run ()V 1
      // 6b: return
      // try (25 -> 30): 31 a/Pl
      // try (28 -> 42): 43 a/Pl
   }

   public static void j(String[] var0) {
      i = var0;
   }

   public static String[] N() {
      return i;
   }

   static {
      Loader.initClass(rv.class);
      _0183ed0f1566be5b56b6ed6ef52d575d();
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

   private static native void _0183ed0f1566be5b56b6ed6ef52d575d();
}
