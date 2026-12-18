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

public class u0 extends xC {
   private final bZ j;
   private final ri Z;
   private final ri S;
   private final ri v;
   private nI b;
   private boolean s;
   private static long a;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map f;
   private static Object[] g;
   private static String[] h;

   public u0() {
      long var1 = a ^ 54759763570117L;
      super(eu.B(a<"q">(14860, 8691562814232460168L ^ var1), false, zO.P));
      int[] var10004 = new int[a<"q">(13162, 210248812498842361L ^ var1)];
      var10004[0] = a<"q">(8741, 6945860189584221101L ^ var1);
      var10004[1] = a<"q">(27934, 361686802822540422L ^ var1);
      var10004[2] = a<"q">(18213, 8309793700111025850L ^ var1);
      var10004[3] = a<"q">(5006, 1613636969561936397L ^ var1);
      var10004[4] = a<"q">(22534, 2766481488093845899L ^ var1);
      var10004[5] = a<"q">(6684, 5713884691230186375L ^ var1);
      var10004[a<"q">(313, 705453151068504252L ^ var1)] = a<"q">(101, 4741620920694850030L ^ var1);
      var10004[a<"q">(16784, 3461224406122135556L ^ var1)] = a<"q">(16381, 2985838506786160244L ^ var1);
      this.j = new bZ(this, b<"ú">(var10004, 4517209606639479457L, var1));
      bZ var10003 = this.j;
      var10004 = new int[a<"q">(313, 705453151068504252L ^ var1)];
      var10004[0] = a<"q">(4992, 7834656683579527708L ^ var1);
      var10004[1] = a<"q">(101, 4741620920694850030L ^ var1);
      var10004[2] = a<"q">(16381, 2985838506786160244L ^ var1);
      var10004[3] = a<"q">(24296, 4210694869326765935L ^ var1);
      var10004[4] = a<"q">(5006, 1613636969561936397L ^ var1);
      var10004[5] = a<"q">(23573, 3228577253090041241L ^ var1);
      this.Z = new ri(var10003, b<"ú">(var10004, 4517209606639479457L, var1));
      this.S = new ri(
         this.j,
         b<"ú">(
            new int[]{
               a<"q">(17211, 4977761160606712486L ^ var1),
               a<"q">(5006, 1613636969561936397L ^ var1),
               a<"q">(9392, 8500036229329675559L ^ var1),
               a<"q">(27934, 361686802822540422L ^ var1)
            },
            4517209606639479457L,
            var1
         )
      );
      var10003 = this.j;
      var10004 = new int[a<"q">(21689, 2973505888220976419L ^ var1)];
      var10004[0] = a<"q">(17211, 4977761160606712486L ^ var1);
      var10004[1] = a<"q">(4766, 7006288526013256459L ^ var1);
      var10004[2] = a<"q">(101, 4741620920694850030L ^ var1);
      var10004[3] = a<"q">(26890, 2746911988837623944L ^ var1);
      var10004[4] = a<"q">(26488, 3872005903396742881L ^ var1);
      var10004[5] = a<"q">(24656, 7054871539037348314L ^ var1);
      var10004[a<"q">(313, 705453151068504252L ^ var1)] = a<"q">(26607, 4615960273048807009L ^ var1);
      var10004[a<"q">(16784, 3461224406122135556L ^ var1)] = a<"q">(26488, 3872005903396742881L ^ var1);
      var10004[a<"q">(13162, 210248812498842361L ^ var1)] = a<"q">(15474, 2804855478395633122L ^ var1);
      var10004[a<"q">(14437, 6027239189411723771L ^ var1)] = a<"q">(489, 8128269028873191528L ^ var1);
      var10004[a<"q">(21972, 8548774427302630482L ^ var1)] = a<"q">(4766, 7006288526013256459L ^ var1);
      var10004[a<"q">(24884, 4684360518927950011L ^ var1)] = a<"q">(6684, 5713884691230186375L ^ var1);
      var10004[a<"q">(21366, 8848625591688041191L ^ var1)] = a<"q">(101, 4741620920694850030L ^ var1);
      var10004[a<"q">(7510, 2950298427618188480L ^ var1)] = a<"q">(26607, 4615960273048807009L ^ var1);
      this.v = new ri(var10003, b<"ú">(var10004, 4517209606639479457L, var1));
   }

   @Override
   public native void R();

   @Override
   public native void W();

   @EventHandler
   public native void y(Y5 var1);

   @EventHandler(priority = Priority.LOWEST)
   public native void Z(YV var1);

   @EventHandler(priority = Priority.LOWEST)
   public native void Z(JO var1);

   @EventHandler(priority = Priority.CRITICAL)
   public native void p(YW var1);

   @EventHandler
   public native void r(Yz var1);

   private native void P(Object[] var1);

   private native boolean k(Object[] var1);

   private native boolean j(Object[] var1);

   private native void U(Object[] var1);

   private native boolean k(long var1, YW var3);

   private native void q(Object[] var1);

   private native ok Q(Object[] var1);

   private static native boolean U(Object[] var0);

   static {
      Loader.initClass(u0.class);
      _ec24fdcef94d776fac64d40839a36e4a();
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

   private static native void _ec24fdcef94d776fac64d40839a36e4a();
}
