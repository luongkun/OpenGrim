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
import org.jspecify.annotations.Nullable;

public class gZ {
   private final int q;
   private final String A;
   private final CharSequence f;
   private final AY R;
   private final @Nullable rK<?> r;
   private final int H;
   private final LM<gZ> x;
   private final LM<mB> k;
   private boolean s;
   private int h;
   private double V;
   private double g;
   private String z;
   private String b;
   private static long a;
   private static String[] c;
   private static ConcurrentMap d;
   private static Map e;
   private static Object[] i;
   private static String[] j;

   gZ(int var1, String var2, AY var3, @Nullable rK var4, int var5, LM var6, LM var7, long var8) {
      var8 = a ^ var8;
      super();
      this.V = Double.NaN;
      AY[] var10000 = b<"Z">(5738058502285582540L, var8);
      this.g = Double.NaN;
      AY[] var10 = var10000;

      label24: {
         label23: {
            label22: {
               try {
                  this.z = "";
                  this.b = "";
                  this.q = var1;
                  this.A = var2;
                  this.R = var3;
                  this.r = var4;
                  this.H = var5;
                  this.x = var6;
                  this.k = var7;
                  var14 = var4;
                  if (var10 == null) {
                     break label23;
                  }

                  if (var4 == null) {
                     break label22;
                  }
               } catch (Pl var12) {
                  throw b<"Z">(var12, 5745200644452970037L, var8);
               }

               var14 = var4;
               break label23;
            }

            var15 = b<"P">(var3, 5739194873326250114L, var8);
            break label24;
         }

         var15 = b<"P">(var14, 5738407159481361511L, var8);
      }

      int[] var11 = var15;
      this.f = b<"Z">(var11, 5739726033354655641L, var8);
   }

   public native int U();

   public native String i();

   public native CharSequence a();

   public native LM<gZ> s();

   native LM G(Object[] var1);

   public native boolean d();

   public native int g();

   public native boolean a();

   public native CharSequence G();

   public native boolean V();

   public native float Z();

   public native float u();

   public native float j();

   public native float k();

   public native float X();

   public float H() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/gZ.a J
      // 03: ldc2_w 13734275809200
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 1469756106000579336
      // 0b: lload 1
      // 0c: invokedynamic Z (JJ)[La/AY; bsm=a/gZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/gZ.R La/AY;
      // 15: dup
      // 16: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 19: pop
      // 1a: astore 4
      // 1c: bipush 0
      // 1d: istore 5
      // 1f: astore 3
      // 20: aload 4
      // 22: aload 3
      // 23: ifnull 61
      // 26: iload 5
      // 28: invokedynamic typeSwitch (La/AY;I)I bsm=java/lang/runtime/SwitchBootstraps.typeSwitch (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ a/bN, a/bJ ]
      // 2d: lookupswitch 94 2 0 37 1 72
      // 48: ldc2_w 1476968616761144817
      // 4b: lload 1
      // 4c: invokedynamic Z (Ljava/lang/Object;JJ)La/Pl; bsm=a/gZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: aload 4
      // 54: goto 61
      // 57: ldc2_w 1476968616761144817
      // 5a: lload 1
      // 5b: invokedynamic Z (Ljava/lang/Object;JJ)La/Pl; bsm=a/gZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: checkcast a/bN
      // 64: astore 6
      // 66: aload 6
      // 68: ldc2_w 1469295524650069918
      // 6b: lload 1
      // 6c: invokedynamic P (Ljava/lang/Object;JJ)D bsm=a/gZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: d2f
      // 72: goto 8c
      // 75: aload 4
      // 77: checkcast a/bJ
      // 7a: astore 7
      // 7c: aload 7
      // 7e: ldc2_w 1468176899922628488
      // 81: lload 1
      // 82: invokedynamic P (Ljava/lang/Object;JJ)D bsm=a/gZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: d2f
      // 88: goto 8c
      // 8b: fconst_0
      // 8c: freturn
      // try (16 -> 22): 22 a/Pl
      // try (19 -> 27): 28 a/Pl
   }

   public native String g();

   public native String J();

   public native String a();

   public native boolean E();

   public native int h();

   public native int j();

   public native boolean R();

   public native od B();

   public native String x();

   public native boolean y();

   public native int m();

   public native String R();

   public native String q();

   public native int D();

   public native AY Y();

   public native @Nullable rK<?> G();

   public native boolean n();

   native void B(Object[] var1);

   native void O(Object[] var1);

   native void b(Object[] var1);

   static {
      Loader.initClass(gZ.class);
      _d6fe11197f529bf6fc8e51eb2b633329();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int a(long var0, long var2);

   private static native void b();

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

   private static native void _d6fe11197f529bf6fc8e51eb2b633329();
}
