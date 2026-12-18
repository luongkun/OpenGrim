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

public class hs extends xC {
   private final bE n;
   private final R4 r;
   private final AQ E;
   private final AC X;
   private final aZ s;
   private boolean g;
   private zD l;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] f;
   private static String[] h;

   public hs() {
      long var1 = a ^ 63042729689358L;
      super(eu.B(a<"v">(5599, 4781248277363813408L ^ var1), false, zO.c));
      int[] var10004 = new int[a<"v">(6153, 602109715142337023L ^ var1)];
      var10004[0] = a<"v">(25448, 4212989945645734542L ^ var1);
      var10004[1] = a<"v">(18234, 1561610006597254903L ^ var1);
      var10004[2] = a<"v">(12327, 2851412739255323079L ^ var1);
      var10004[3] = a<"v">(23859, 1638545676338308292L ^ var1);
      var10004[4] = a<"v">(2543, 2161930563614208018L ^ var1);
      var10004[5] = a<"v">(5220, 1962567243795361175L ^ var1);
      var10004[a<"v">(3383, 3388943330092414166L ^ var1)] = a<"v">(12327, 2851412739255323079L ^ var1);
      var10004[a<"v">(13695, 2296928359497944218L ^ var1)] = a<"v">(23859, 1638545676338308292L ^ var1);
      var10004[a<"v">(16583, 8883063408758241599L ^ var1)] = a<"v">(22292, 6470982463697170145L ^ var1);
      var10004[a<"v">(12984, 8905458625220758358L ^ var1)] = a<"v">(19488, 8917644296343238105L ^ var1);
      var10004[a<"v">(20455, 5473179027089602067L ^ var1)] = a<"v">(17284, 6391905839084255843L ^ var1);
      var10004[a<"v">(6115, 2273084158637207057L ^ var1)] = a<"v">(8311, 994975988875483526L ^ var1);
      var10004[a<"v">(26038, 6281677333132123213L ^ var1)] = a<"v">(5432, 2678306688819588292L ^ var1);
      var10004[a<"v">(18580, 8424932612008718718L ^ var1)] = a<"v">(4167, 8445698405736704430L ^ var1);
      this.n = b<"q">(new bE(this, b<"Ò">(var10004, -5456117824555818525L, var1)), b<"Ð">(-5456384553285463594L, var1), -5458348164477912717L, var1);
      this.r = new R4(this);
      var10004 = new int[a<"v">(6153, 602109715142337023L ^ var1)];
      var10004[0] = a<"v">(4111, 4439449593208924611L ^ var1);
      var10004[1] = a<"v">(24673, 4622758024367184303L ^ var1);
      var10004[2] = a<"v">(5432, 2678306688819588292L ^ var1);
      var10004[3] = a<"v">(18234, 1561610006597254903L ^ var1);
      var10004[4] = a<"v">(16863, 8017511702368892976L ^ var1);
      var10004[5] = a<"v">(17284, 6391905839084255843L ^ var1);
      var10004[a<"v">(3383, 3388943330092414166L ^ var1)] = a<"v">(4111, 4439449593208924611L ^ var1);
      var10004[a<"v">(13695, 2296928359497944218L ^ var1)] = a<"v">(22292, 6470982463697170145L ^ var1);
      var10004[a<"v">(16583, 8883063408758241599L ^ var1)] = a<"v">(22292, 6470982463697170145L ^ var1);
      var10004[a<"v">(12984, 8905458625220758358L ^ var1)] = a<"v">(6604, 3646781900844195880L ^ var1);
      var10004[a<"v">(20455, 5473179027089602067L ^ var1)] = a<"v">(27827, 430847526027105603L ^ var1);
      var10004[a<"v">(6115, 2273084158637207057L ^ var1)] = a<"v">(22292, 6470982463697170145L ^ var1);
      var10004[a<"v">(26038, 6281677333132123213L ^ var1)] = a<"v">(16676, 2062761380884527339L ^ var1);
      var10004[a<"v">(18580, 8424932612008718718L ^ var1)] = a<"v">(19488, 8917644296343238105L ^ var1);
      this.E = new AQ(this, b<"Ò">(var10004, -5456117824555818525L, var1));
      this.X = new AC(this, false, true);
      this.s = b<"Ò">(-5456530303693438724L, var1);
   }

   @Override
   public native void W();

   @EventHandler
   public native void U(Yr var1);

   @EventHandler
   public native void y(Yh var1);

   @EventHandler
   public native void G(Y5 var1);

   private native boolean c(Object[] var1);

   private native boolean j(Object[] var1);

   private native void Y(Object[] var1);

   private native void F(Object[] var1);

   private native void z(Object[] var1);

   private native void I(Object[] var1);

   @Generated
   public native bE g();

   @Generated
   public native R4 r();

   @Generated
   public native AQ J();

   @Generated
   public native AC c();

   @Generated
   public native aZ W();

   @Generated
   public native boolean m();

   @Generated
   public native zD e();

   static {
      Loader.initClass(hs.class);
      _2eecf6f31f9031d32b9176e35b976297();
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

   private static native void _2eecf6f31f9031d32b9176e35b976297();
}
