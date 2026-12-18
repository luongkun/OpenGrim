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

public class h_ extends xC {
   private final AQ n;
   private final bZ f;
   private final ri X;
   private final ri J;
   private final bc V;
   private final AC S;
   private boolean o;
   private CEs z;
   private zD N;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] g;
   private static String[] h;

   public h_() {
      long var1 = a ^ 99052887203404L;
      super(eu.B(a<"e">(22503, 474460863363239228L ^ var1), false, zO.c));
      int[] var10004 = new int[a<"e">(14887, 8405328001007198444L ^ var1)];
      var10004[0] = a<"e">(14369, 3764057102229152509L ^ var1);
      var10004[1] = a<"e">(18368, 7250304560931200264L ^ var1);
      var10004[2] = a<"e">(21632, 2844032373668433504L ^ var1);
      var10004[3] = a<"e">(2538, 3831462811638829885L ^ var1);
      var10004[4] = a<"e">(15001, 862661913208037453L ^ var1);
      var10004[5] = a<"e">(32395, 6119096304980255838L ^ var1);
      var10004[a<"e">(19371, 2280635263020224846L ^ var1)] = a<"e">(25717, 7898806541786840761L ^ var1);
      var10004[a<"e">(7428, 7687175002063701955L ^ var1)] = a<"e">(11303, 4789526213128697591L ^ var1);
      var10004[a<"e">(26762, 6101987918092071500L ^ var1)] = a<"e">(24763, 5008661862959839844L ^ var1);
      var10004[a<"e">(9507, 4886489552735813627L ^ var1)] = a<"e">(2577, 834253168760066288L ^ var1);
      var10004[a<"e">(14883, 2488971979527954657L ^ var1)] = a<"e">(11857, 2891845490671989896L ^ var1);
      var10004[a<"e">(5640, 921644734501031116L ^ var1)] = a<"e">(24763, 5008661862959839844L ^ var1);
      this.n = new AQ(this, b<"ú">(var10004, 1389319704984075787L, var1));
      var10004 = new int[a<"e">(23817, 7637966312220510151L ^ var1)];
      var10004[0] = a<"e">(11303, 4789526213128697591L ^ var1);
      var10004[1] = a<"e">(24763, 5008661862959839844L ^ var1);
      var10004[2] = a<"e">(2577, 834253168760066288L ^ var1);
      var10004[3] = a<"e">(11857, 2891845490671989896L ^ var1);
      var10004[4] = a<"e">(24763, 5008661862959839844L ^ var1);
      var10004[5] = a<"e">(25717, 7898806541786840761L ^ var1);
      var10004[a<"e">(19371, 2280635263020224846L ^ var1)] = a<"e">(14369, 3764057102229152509L ^ var1);
      var10004[a<"e">(7428, 7687175002063701955L ^ var1)] = a<"e">(18368, 7250304560931200264L ^ var1);
      var10004[a<"e">(26762, 6101987918092071500L ^ var1)] = a<"e">(21632, 2844032373668433504L ^ var1);
      var10004[a<"e">(9507, 4886489552735813627L ^ var1)] = a<"e">(2538, 3831462811638829885L ^ var1);
      var10004[a<"e">(14883, 2488971979527954657L ^ var1)] = a<"e">(15001, 862661913208037453L ^ var1);
      var10004[a<"e">(5640, 921644734501031116L ^ var1)] = a<"e">(32395, 6119096304980255838L ^ var1);
      var10004[a<"e">(14887, 8405328001007198444L ^ var1)] = a<"e">(25717, 7898806541786840761L ^ var1);
      var10004[a<"e">(20964, 3183877570893990695L ^ var1)] = a<"e">(10489, 3086986654379455033L ^ var1);
      var10004[a<"e">(7908, 484652844467225650L ^ var1)] = a<"e">(27468, 6544281317182370189L ^ var1);
      var10004[a<"e">(11773, 5406900566804150072L ^ var1)] = a<"e">(2577, 834253168760066288L ^ var1);
      var10004[a<"e">(10949, 7401088057704394772L ^ var1)] = a<"e">(27468, 6544281317182370189L ^ var1);
      var10004[a<"e">(30125, 2985199693204615012L ^ var1)] = a<"e">(2538, 3831462811638829885L ^ var1);
      var10004[a<"e">(4229, 3246542313454864982L ^ var1)] = a<"e">(15001, 862661913208037453L ^ var1);
      this.f = new bZ(this, b<"ú">(var10004, 1389319704984075787L, var1));
      bZ var10003 = this.f;
      var10004 = new int[a<"e">(11773, 5406900566804150072L ^ var1)];
      var10004[0] = a<"e">(11303, 4789526213128697591L ^ var1);
      var10004[1] = a<"e">(20394, 3504097497566467429L ^ var1);
      var10004[2] = a<"e">(4599, 1647039895939713834L ^ var1);
      var10004[3] = a<"e">(32395, 6119096304980255838L ^ var1);
      var10004[4] = a<"e">(24763, 5008661862959839844L ^ var1);
      var10004[5] = a<"e">(25717, 7898806541786840761L ^ var1);
      var10004[a<"e">(19371, 2280635263020224846L ^ var1)] = a<"e">(7625, 7789731856153052970L ^ var1);
      var10004[a<"e">(7428, 7687175002063701955L ^ var1)] = a<"e">(19986, 7556974316347479244L ^ var1);
      var10004[a<"e">(26762, 6101987918092071500L ^ var1)] = a<"e">(32395, 6119096304980255838L ^ var1);
      var10004[a<"e">(9507, 4886489552735813627L ^ var1)] = a<"e">(21632, 2844032373668433504L ^ var1);
      var10004[a<"e">(14883, 2488971979527954657L ^ var1)] = a<"e">(24763, 5008661862959839844L ^ var1);
      var10004[a<"e">(5640, 921644734501031116L ^ var1)] = a<"e">(25717, 7898806541786840761L ^ var1);
      var10004[a<"e">(14887, 8405328001007198444L ^ var1)] = a<"e">(21436, 5522146103130212721L ^ var1);
      var10004[a<"e">(20964, 3183877570893990695L ^ var1)] = a<"e">(27468, 6544281317182370189L ^ var1);
      var10004[a<"e">(7908, 484652844467225650L ^ var1)] = a<"e">(4599, 1647039895939713834L ^ var1);
      this.X = new ri(var10003, b<"ú">(var10004, 1389319704984075787L, var1));
      var10003 = this.f;
      var10004 = new int[a<"e">(11773, 5406900566804150072L ^ var1)];
      var10004[0] = a<"e">(7482, 6008077954753431536L ^ var1);
      var10004[1] = a<"e">(32395, 6119096304980255838L ^ var1);
      var10004[2] = a<"e">(20394, 3504097497566467429L ^ var1);
      var10004[3] = a<"e">(11857, 2891845490671989896L ^ var1);
      var10004[4] = a<"e">(24763, 5008661862959839844L ^ var1);
      var10004[5] = a<"e">(32395, 6119096304980255838L ^ var1);
      var10004[a<"e">(19371, 2280635263020224846L ^ var1)] = a<"e">(25717, 7898806541786840761L ^ var1);
      var10004[a<"e">(7428, 7687175002063701955L ^ var1)] = a<"e">(4896, 2860675780386818498L ^ var1);
      var10004[a<"e">(26762, 6101987918092071500L ^ var1)] = a<"e">(21632, 2844032373668433504L ^ var1);
      var10004[a<"e">(9507, 4886489552735813627L ^ var1)] = a<"e">(16371, 3038103616959161633L ^ var1);
      var10004[a<"e">(14883, 2488971979527954657L ^ var1)] = a<"e">(32395, 6119096304980255838L ^ var1);
      var10004[a<"e">(5640, 921644734501031116L ^ var1)] = a<"e">(25717, 7898806541786840761L ^ var1);
      var10004[a<"e">(14887, 8405328001007198444L ^ var1)] = a<"e">(21436, 5522146103130212721L ^ var1);
      var10004[a<"e">(20964, 3183877570893990695L ^ var1)] = a<"e">(27468, 6544281317182370189L ^ var1);
      var10004[a<"e">(7908, 484652844467225650L ^ var1)] = a<"e">(4599, 1647039895939713834L ^ var1);
      this.J = new ri(var10003, b<"ú">(var10004, 1389319704984075787L, var1));
      int var10000 = b<"ú">(1388956367479954630L, var1);
      this.V = new bc(this);
      int var3 = var10000;

      try {
         this.S = new AC(this, false, true);
         b<"â">(this.f, this.n::f, 1387388949808094853L, var1);
         if (b<"ú">(1388911221696241005L, var1)) {
            b<"ú">(++var3, 1387190584389702944L, var1);
         }
      } catch (Pl var4) {
         throw b<"ú">(var4, 1388523765496268014L, var1);
      }
   }

   @Override
   public native void W();

   @EventHandler
   public native void c(Yr var1);

   @EventHandler
   public native void F(Yo var1);

   @EventHandler
   public native void Y(Y5 var1);

   private native void d(Object[] var1);

   private native boolean B(Object[] var1);

   private native void l(Object[] var1);

   private native void S(Object[] var1);

   private native void I(Object[] var1);

   @Generated
   public native AQ S();

   @Generated
   public native bZ n();

   @Generated
   public native ri O();

   @Generated
   public native ri S();

   @Generated
   public native bc j();

   @Generated
   public native AC n();

   @Generated
   public native boolean m();

   @Generated
   public native CEs S();

   @Generated
   public native zD z();

   static {
      Loader.initClass(h_.class);
      _6eda3fe45809edf5634796bf820aed57();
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

   private static native void _6eda3fe45809edf5634796bf820aed57();
}
