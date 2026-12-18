package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import lombok.Generated;
import native.Loader;

public class ur extends xC implements Nx {
   private final bE k;
   private final bE R;
   private final Aj L;
   private final En X;
   private final KK F;
   private final Ch w;
   private final ey p;
   private final zs z;
   private final zi j;
   private final zm a;
   private final zf f;
   private final z6 h;
   private final List<zB> s;
   private final aZ G;
   private p r;
   private boolean M;
   private static long b;
   private static String c;
   private static long[] d;
   private static ConcurrentMap g;
   private static Map l;
   private static long[] n;
   private static ConcurrentMap o;
   private static Map q;
   private static Object[] u;
   private static String[] v;

   public ur() {
      long var1 = b ^ 35130354089843L;
      super(eu.B(a<"j">(21379, 8284918225969471021L ^ var1), false, zO.z));
      int[] var10004 = new int[a<"j">(9442, 3734587905086368089L ^ var1)];
      var10004[0] = a<"j">(24506, 3428258735816397321L ^ var1);
      var10004[1] = a<"j">(32204, 446757504300904566L ^ var1);
      var10004[2] = a<"j">(30938, 3832153957861913920L ^ var1);
      var10004[3] = a<"j">(32204, 446757504300904566L ^ var1);
      var10004[4] = a<"j">(126, 4562791712676875700L ^ var1);
      var10004[5] = a<"j">(4494, 7938346998801996859L ^ var1);
      var10004[a<"j">(25727, 126495073938106852L ^ var1)] = a<"j">(6994, 3536669769364805325L ^ var1);
      var10004[a<"j">(12380, 3750670850295610865L ^ var1)] = a<"j">(126, 4562791712676875700L ^ var1);
      var10004[a<"j">(13548, 4199018592212859217L ^ var1)] = a<"j">(2134, 5013532636057994637L ^ var1);
      this.k = c<"J">(new bE(this, c<"¢">(var10004, 6328496889672973156L, var1)), c<"Á">(6328032408193831702L, var1), 6328621964000461016L, var1);
      var10004 = new int[a<"j">(11657, 6819327162573627510L ^ var1)];
      var10004[0] = a<"j">(25630, 7469791247949818306L ^ var1);
      var10004[1] = a<"j">(22124, 6688804111863962539L ^ var1);
      var10004[2] = a<"j">(22124, 6688804111863962539L ^ var1);
      var10004[3] = a<"j">(4494, 7938346998801996859L ^ var1);
      var10004[4] = a<"j">(22670, 2968327259169608966L ^ var1);
      var10004[5] = a<"j">(3124, 1272095097891488251L ^ var1);
      var10004[a<"j">(25727, 126495073938106852L ^ var1)] = a<"j">(11458, 4338756911454298467L ^ var1);
      var10004[a<"j">(12380, 3750670850295610865L ^ var1)] = a<"j">(126, 4562791712676875700L ^ var1);
      var10004[a<"j">(13548, 4199018592212859217L ^ var1)] = a<"j">(4494, 7938346998801996859L ^ var1);
      var10004[a<"j">(9442, 3734587905086368089L ^ var1)] = a<"j">(6994, 3536669769364805325L ^ var1);
      var10004[a<"j">(9200, 5275309366886444605L ^ var1)] = a<"j">(126, 4562791712676875700L ^ var1);
      var10004[a<"j">(6931, 2614862906429118097L ^ var1)] = a<"j">(2134, 5013532636057994637L ^ var1);
      this.R = c<"J">(new bE(this, c<"¢">(var10004, 6328496889672973156L, var1)), c<"Á">(6327651048982205786L, var1), 6328621964000461016L, var1);
      var10004 = new int[a<"j">(6931, 2614862906429118097L ^ var1)];
      var10004[0] = a<"j">(24931, 5917893699490770118L ^ var1);
      var10004[1] = a<"j">(22124, 6688804111863962539L ^ var1);
      var10004[2] = a<"j">(7956, 959315437283709627L ^ var1);
      var10004[3] = a<"j">(32204, 446757504300904566L ^ var1);
      var10004[4] = a<"j">(4494, 7938346998801996859L ^ var1);
      var10004[5] = a<"j">(29894, 6086630705962449217L ^ var1);
      var10004[a<"j">(25727, 126495073938106852L ^ var1)] = a<"j">(30938, 3832153957861913920L ^ var1);
      var10004[a<"j">(12380, 3750670850295610865L ^ var1)] = a<"j">(9183, 4022930012359962178L ^ var1);
      var10004[a<"j">(13548, 4199018592212859217L ^ var1)] = a<"j">(8212, 136125783859342725L ^ var1);
      var10004[a<"j">(9442, 3734587905086368089L ^ var1)] = a<"j">(126, 4562791712676875700L ^ var1);
      var10004[a<"j">(9200, 5275309366886444605L ^ var1)] = a<"j">(32204, 446757504300904566L ^ var1);
      this.L = c<"J">(new Aj(this, c<"¢">(var10004, 6328496889672973156L, var1)), yF::O, 6327420882912369929L, var1);
      this.X = new En();
      this.F = new KK();
      this.w = new Ch();
      this.p = new ey();
      this.z = new zs();
      this.j = new zi();
      this.a = new zm();
      this.f = new zf();
      this.h = new z6();
      this.s = List.of(this.f, this.j, this.a, this.h, this.z);
      this.G = c<"¢">(6327846067843081099L, var1);
   }

   @Override
   public native void R();

   @EventHandler
   public native void U(Y5 var1);

   @EventHandler
   public native void u(Ym var1);

   @EventHandler
   public native void o(Yl var1);

   @EventHandler
   public native void H(Yr var1);

   @EventHandler
   public native void n(Yh var1);

   @EventHandler
   public native void w(Yo var1);

   @EventHandler
   public native void L(Yc var1);

   private native void J(Object[] var1);

   @Override
   public native void Q();

   @Override
   public native void x(String var1);

   @Override
   public native void N(DE var1);

   @Override
   public native void g(DE var1);

   @Override
   public native long J();

   private native void q(Object[] var1);

   private native Tc z(Object[] var1);

   private native void X(Object[] var1);

   private native void w(Object[] var1);

   private native void j(Object[] var1);

   private native void G(Object[] var1);

   private native DE Y(Object[] var1);

   private native boolean d(Object[] var1);

   @Generated
   public native bE E();

   @Generated
   public native bE K();

   @Generated
   public native Aj B();

   @Generated
   public native En Z();

   @Generated
   public native KK H();

   @Generated
   public native Ch q();

   @Generated
   public native ey U();

   @Generated
   public native zs T();

   @Generated
   public native zi d();

   @Generated
   public native zm B();

   @Generated
   public native zf j();

   @Generated
   public native z6 J();

   @Generated
   public native List<zB> d();

   @Generated
   public native aZ t();

   @Generated
   public native p E();

   @Generated
   public native boolean I();

   static {
      Loader.initClass(ur.class);
      _9c40e67cf3ec865c1f80c2fd0f1cfae7();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native long b(int var0, long var1);

   private static native long a(int var0, long var1, long var3, int var5, long var6);

   private static native long b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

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

   private static native void _9c40e67cf3ec865c1f80c2fd0f1cfae7();
}
