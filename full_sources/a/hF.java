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
import lombok.Generated;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class hF extends xC implements F5 {
   private final bZ S;
   private final ri u;
   private final ri A;
   private final bJ q;
   private final bJ I;
   private final AQ r;
   private final bN G;
   private final AQ c;
   private final AQ j;
   private final PW v;
   private final aZ o;
   private nI d;
   private mz M;
   private int f;
   private W5 Z;
   private boolean X;
   private static long a;
   private static String[] b;
   private static ConcurrentMap g;
   private static Map h;
   private static long[] k;
   private static ConcurrentMap l;
   private static Map n;
   private static Object[] p;
   private static String[] s;

   public hF() {
      long var1 = a ^ 120615391913708L;
      super(eu.B(18, false, zO.c).A(false));
      this.S = new bZ(
         this,
         c<"A">(
            new int[]{
               77,
               111,
               100,
               101
            },
            -4231810321880535149L,
            var1
         )
      );
      bZ var10003 = this.S;
      this.u = new ri(var10003, "Normal");
      var10003 = this.S;
      this.A = new ri(var10003, "Lag Range");
      this.q = c<"ï">(
         c<"ï">(
            c<"ï">(
               c<"ï">(c<"ï">(new bJ(this, "Packet Interval"), 5.0, -4224403330655178227L, var1), 0.0, -4228083354145067387L, var1),
               2000.0,
               -4226291101223831779L,
               var1
            ),
            100.0,
            150.0,
            -4224686371410632948L,
            var1
         ),
         " ms",
         -4227981588086437117L,
         var1
      );
      this.I = c<"ï">(
         c<"ï">(
            c<"ï">(
               c<"ï">(c<"ï">(new bJ(this, "Lag Range Distance"), 0.1, -4224403330655178227L, var1), 1.0, -4228083354145067387L, var1),
               6.0,
               -4226291101223831779L,
               var1
            ),
            1.0,
            3.6,
            -4224686371410632948L,
            var1
         ),
         " blocks",
         -4227981588086437117L,
         var1
      );
      this.r = (AQ)c<"ï">(new AQ(this, "Reset On Knockback"), false, -4224960887994597724L, var1);
      this.G = c<"ï">(
         c<"ï">(
            c<"ï">(
               c<"ï">(c<"ï">(new bN(this, "Reset Time"), 5.0, -4226162165319316267L, var1), 0.0, -4224560641121404135L, var1),
               1000.0,
               -4225912165523966762L,
               var1
            ),
            100.0,
            -4227845899415268707L,
            var1
         ),
         " ms",
         -4225022867462618880L,
         var1
      );
      this.c = (AQ)c<"ï">(new AQ(this, "Reset On Explosion"), true, -4224960887994597724L, var1);
      this.j = (AQ)c<"ï">(new AQ(this, "Reset On Health Update"), false, -4224960887994597724L, var1);
      this.v = new PW(this, c<"ê">(-4226490383563150018L, var1), false);
      this.o = c<"A">(-4224732230871331748L, var1);
      this.M = c<"ê">(-4228132916208660062L, var1);
      c<"ï">(this.I, this.A::P, -4228446068781750064L, var1);
   }

   @Override
   public native void R();

   @Override
   public native void W();

   @EventHandler
   public native void n(Yr var1);

   @EventHandler
   public native void Z(Jb var1);

   @EventHandler
   public native void U(Yo var1);

   private native void l(Object[] var1);

   private native boolean y(long var1, YW var3);

   @EventHandler
   public native void K(Y5 var1);

   @Override
   public native @Nullable oD f(cC var1);

   @Override
   public void x(cC param1, J param2, Dw param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/hF.a J
      // 03: ldc2_w 62673982822979
      // 06: lxor
      // 07: lstore 4
      // 09: lload 4
      // 0b: dup2
      // 0c: ldc2_w 108612007434590
      // 0f: lxor
      // 10: lstore 6
      // 12: pop2
      // 13: ldc2_w -5047041356945556935
      // 16: lload 4
      // 18: invokedynamic A (JJ)I bsm=a/hF.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: istore 8
      // 1f: aload 0
      // 20: iload 8
      // 22: ifne 4d
      // 25: ldc2_w -5047088077275237904
      // 28: lload 4
      // 2a: invokedynamic ï (Ljava/lang/Object;JJ)Z bsm=a/hF.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: ifne 4c
      // 32: goto 40
      // 35: ldc2_w -5044413840515961487
      // 38: lload 4
      // 3a: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/hF.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: return
      // 41: ldc2_w -5044413840515961487
      // 44: lload 4
      // 46: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/hF.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: aload 0
      // 4d: iload 8
      // 4f: ifne 7d
      // 52: getfield a/hF.v La/PW;
      // 55: ldc2_w -5044278037595694881
      // 58: lload 4
      // 5a: invokedynamic ï (Ljava/lang/Object;JJ)Z bsm=a/hF.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: ifne 7c
      // 62: goto 70
      // 65: ldc2_w -5044413840515961487
      // 68: lload 4
      // 6a: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/hF.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: return
      // 71: ldc2_w -5044413840515961487
      // 74: lload 4
      // 76: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/hF.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: athrow
      // 7c: aload 0
      // 7d: iload 8
      // 7f: ifne a6
      // 82: getfield a/hF.f I
      // 85: ifgt a5
      // 88: goto 96
      // 8b: ldc2_w -5044413840515961487
      // 8e: lload 4
      // 90: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/hF.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: athrow
      // 96: fconst_1
      // 97: goto c2
      // 9a: ldc2_w -5044413840515961487
      // 9d: lload 4
      // 9f: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/hF.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: athrow
      // a5: aload 0
      // a6: getfield a/hF.o La/aZ;
      // a9: ldc2_w -5049812190152567184
      // ac: lload 4
      // ae: invokedynamic ï (Ljava/lang/Object;JJ)J bsm=a/hF.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: aload 0
      // b4: getfield a/hF.f I
      // b7: i2l
      // b8: invokestatic java/lang/Math.min (JJ)J
      // bb: l2f
      // bc: aload 0
      // bd: getfield a/hF.f I
      // c0: i2f
      // c1: fdiv
      // c2: fstore 9
      // c4: ldc2_w -5046440707118808408
      // c7: lload 4
      // c9: invokedynamic A (JJ)La/br; bsm=a/hF.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ce: fload 9
      // d0: fconst_1
      // d1: ldc_w 0.5
      // d4: fconst_0
      // d5: ldc2_w -5049758112249286562
      // d8: lload 4
      // da: invokedynamic ï (Ljava/lang/Object;FFFFJJ)La/br; bsm=a/hF.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // df: astore 10
      // e1: aload 3
      // e2: aload 0
      // e3: aload 10
      // e5: aload 2
      // e6: lload 6
      // e8: invokedynamic run (La/hF;La/br;La/J;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/hF.lambda$submit$0 (La/br;La/J;J)V, ()V ]
      // ed: ldc2_w -5047636813133501441
      // f0: lload 4
      // f2: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/hF.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f7: return
      // try (14 -> 21): 22 a/Pl
      // try (17 -> 27): 27 a/Pl
      // try (32 -> 39): 40 a/Pl
      // try (34 -> 45): 45 a/Pl
      // try (50 -> 54): 55 a/Pl
      // try (52 -> 61): 61 a/Pl
   }

   private native void k(Object[] var1);

   private native boolean f(Object[] var1);

   private zr x(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      return (zr)c<"ï">(eC.y(zr.class), this.I, 2853901470308674241L, var2).L(c<"ê">(2853512740765703634L, var2)).N();
   }

   private native void U(Object[] var1);

   @Generated
   public native bZ O();

   @Generated
   public native ri D();

   @Generated
   public native ri O();

   @Generated
   public native bJ o();

   @Generated
   public native bJ P();

   @Generated
   public native AQ v();

   @Generated
   public native bN b();

   @Generated
   public native AQ E();

   @Generated
   public native AQ e();

   @Generated
   public native PW G();

   @Generated
   public native aZ v();

   @Generated
   public native nI N();

   @Generated
   public native mz M();

   @Generated
   public native int f();

   @Generated
   public native W5 N();

   @Generated
   public native boolean d();

   static {
      Loader.initClass(hF.class);
      _9a155e812dfc9415827c16e0d0370a43();
   }

   private static native Pl a(Pl var0);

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

   private static native void _9a155e812dfc9415827c16e0d0370a43();
}
