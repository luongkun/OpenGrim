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

public class hH extends xC {
   private final bZ r;
   private final ri s;
   private final ri n;
   private final ri f;
   private final AQ z;
   private final bJ F;
   private final bJ X;
   private final bN d;
   private boolean S;
   private boolean b;
   private long N;
   private static long a;
   private static String c;
   private static long[] g;
   private static ConcurrentMap h;
   private static Map j;
   private static long k;
   private static Object[] l;
   private static String[] o;

   public hH() {
      long var1 = a ^ 63737718715537L;
      super(eu.B(a<"p">(16226, 8967389339644842458L ^ var1), false, zO.c));
      this.r = new bZ(
         this,
         b<"ê">(
            new int[]{
               a<"p">(13527, 7082794752664722036L ^ var1),
               a<"p">(20969, 2466540026122518336L ^ var1),
               a<"p">(5661, 1589131929046775999L ^ var1),
               a<"p">(22712, 832164921234994709L ^ var1)
            },
            -5947083265858808468L,
            var1
         )
      );
      this.s = new ri(
         this.r,
         b<"ê">(
            new int[]{
               a<"p">(886, 2946440165389725130L ^ var1),
               a<"p">(26814, 4790429090430977554L ^ var1),
               a<"p">(7399, 5067193002978144841L ^ var1),
               a<"p">(20215, 4944789418620395590L ^ var1)
            },
            -5947083265858808468L,
            var1
         )
      );
      this.n = new ri(
         this.r,
         b<"ê">(
            new int[]{
               a<"p">(3190, 2416650565067629270L ^ var1),
               a<"p">(26814, 4790429090430977554L ^ var1),
               a<"p">(7399, 5067193002978144841L ^ var1),
               a<"p">(20215, 4944789418620395590L ^ var1)
            },
            -5947083265858808468L,
            var1
         )
      );
      bZ var10003 = this.r;
      int[] var10004 = new int[a<"p">(7919, 2108538542207463492L ^ var1)];
      var10004[0] = a<"p">(3190, 2416650565067629270L ^ var1);
      var10004[1] = a<"p">(24133, 263871149314355427L ^ var1);
      var10004[2] = a<"p">(22712, 832164921234994709L ^ var1);
      var10004[3] = a<"p">(7399, 5067193002978144841L ^ var1);
      var10004[4] = a<"p">(13739, 2505245079737260814L ^ var1);
      var10004[5] = a<"p">(26814, 4790429090430977554L ^ var1);
      var10004[a<"p">(710, 6941247101599345761L ^ var1)] = a<"p">(7399, 5067193002978144841L ^ var1);
      var10004[a<"p">(18640, 3485248394692667007L ^ var1)] = a<"p">(20215, 4944789418620395590L ^ var1);
      this.f = new ri(var10003, b<"ê">(var10004, -5947083265858808468L, var1));
      var10004 = new int[a<"p">(26600, 470836775627426135L ^ var1)];
      var10004[0] = a<"p">(25726, 246108920821942996L ^ var1);
      var10004[1] = a<"p">(24133, 263871149314355427L ^ var1);
      var10004[2] = a<"p">(31, 8588119810289856138L ^ var1);
      var10004[3] = a<"p">(14378, 2941499760180287123L ^ var1);
      var10004[4] = a<"p">(17237, 6481669943587220966L ^ var1);
      var10004[5] = a<"p">(25726, 246108920821942996L ^ var1);
      var10004[a<"p">(710, 6941247101599345761L ^ var1)] = a<"p">(24133, 263871149314355427L ^ var1);
      var10004[a<"p">(18640, 3485248394692667007L ^ var1)] = a<"p">(17237, 6481669943587220966L ^ var1);
      var10004[a<"p">(7919, 2108538542207463492L ^ var1)] = a<"p">(17583, 6131856841474320953L ^ var1);
      var10004[a<"p">(25074, 4660456494623952709L ^ var1)] = a<"p">(607, 8088976695378504937L ^ var1);
      var10004[a<"p">(13883, 3886846333835794575L ^ var1)] = a<"p">(20969, 2466540026122518336L ^ var1);
      var10004[a<"p">(12088, 4482788930441200016L ^ var1)] = a<"p">(4361, 1307086555751874489L ^ var1);
      var10004[a<"p">(27580, 3245448458412852523L ^ var1)] = a<"p">(24133, 263871149314355427L ^ var1);
      var10004[a<"p">(16226, 8967389339644842458L ^ var1)] = a<"p">(5661, 1589131929046775999L ^ var1);
      this.z = (AQ)b<"r">(new AQ(this, b<"ê">(var10004, -5947083265858808468L, var1)), false, -5947287112555654890L, var1);
      var10004 = new int[a<"p">(25074, 4660456494623952709L ^ var1)];
      var10004[0] = a<"p">(26814, 4790429090430977554L ^ var1);
      var10004[1] = a<"p">(7399, 5067193002978144841L ^ var1);
      var10004[2] = a<"p">(20215, 4944789418620395590L ^ var1);
      var10004[3] = a<"p">(17237, 6481669943587220966L ^ var1);
      var10004[4] = a<"p">(3190, 2416650565067629270L ^ var1);
      var10004[5] = a<"p">(23022, 4960158729548576586L ^ var1);
      var10004[a<"p">(710, 6941247101599345761L ^ var1)] = a<"p">(7399, 5067193002978144841L ^ var1);
      var10004[a<"p">(18640, 3485248394692667007L ^ var1)] = a<"p">(607, 8088976695378504937L ^ var1);
      var10004[a<"p">(7919, 2108538542207463492L ^ var1)] = a<"p">(23022, 4960158729548576586L ^ var1);
      this.F = b<"r">(
         b<"r">(
            b<"r">(
               b<"r">(b<"r">(new bJ(this, b<"ê">(var10004, -5947083265858808468L, var1)), 5.0, -5948122130207158048L, var1), 0.0, -5948542242865689468L, var1),
               1000.0,
               -5950344385259529061L,
               var1
            ),
            120.0,
            120.0,
            -5947506063538502175L,
            var1
         ),
         c,
         -5949131136671890010L,
         var1
      );
      var10004 = new int[a<"p">(7919, 2108538542207463492L ^ var1)];
      var10004[0] = a<"p">(26814, 4790429090430977554L ^ var1);
      var10004[1] = a<"p">(7399, 5067193002978144841L ^ var1);
      var10004[2] = a<"p">(20215, 4944789418620395590L ^ var1);
      var10004[3] = a<"p">(17237, 6481669943587220966L ^ var1);
      var10004[4] = a<"p">(3190, 2416650565067629270L ^ var1);
      var10004[5] = a<"p">(23022, 4960158729548576586L ^ var1);
      var10004[a<"p">(710, 6941247101599345761L ^ var1)] = a<"p">(20969, 2466540026122518336L ^ var1);
      var10004[a<"p">(18640, 3485248394692667007L ^ var1)] = a<"p">(20215, 4944789418620395590L ^ var1);
      this.X = b<"r">(
         b<"r">(
            b<"r">(
               b<"r">(b<"r">(new bJ(this, b<"ê">(var10004, -5947083265858808468L, var1)), 5.0, -5948122130207158048L, var1), 1.0, -5948542242865689468L, var1),
               1000.0,
               -5950344385259529061L,
               var1
            ),
            450.0,
            450.0,
            -5947506063538502175L,
            var1
         ),
         c,
         -5949131136671890010L,
         var1
      );
      var10004 = new int[a<"p">(25074, 4660456494623952709L ^ var1)];
      var10004[0] = a<"p">(26814, 4790429090430977554L ^ var1);
      var10004[1] = a<"p">(7399, 5067193002978144841L ^ var1);
      var10004[2] = a<"p">(20215, 4944789418620395590L ^ var1);
      var10004[3] = a<"p">(17237, 6481669943587220966L ^ var1);
      var10004[4] = a<"p">(11108, 7422167351388718554L ^ var1);
      var10004[5] = a<"p">(22712, 832164921234994709L ^ var1);
      var10004[a<"p">(710, 6941247101599345761L ^ var1)] = a<"p">(31, 8588119810289856138L ^ var1);
      var10004[a<"p">(18640, 3485248394692667007L ^ var1)] = a<"p">(7399, 5067193002978144841L ^ var1);
      var10004[a<"p">(7919, 2108538542207463492L ^ var1)] = a<"p">(14378, 2941499760180287123L ^ var1);
      this.d = b<"r">(
         b<"r">(
            b<"r">(
               b<"r">(b<"r">(new bN(this, b<"ê">(var10004, -5947083265858808468L, var1)), 10.0, -5950261318618771956L, var1), 0.0, -5949929941431978861L, var1),
               2500.0,
               -5948258592207861837L,
               var1
            ),
            0.0,
            -5948880034044588342L,
            var1
         ),
         c,
         -5947248605717262245L,
         var1
      );
   }

   @Override
   public native void R();

   @Override
   public native void W();

   @EventHandler
   public native void x(JL var1);

   private native void l(Object[] var1);

   @EventHandler
   public native void y(Yh var1);

   static {
      Loader.initClass(hH.class);
      _20377d094c74c60d371668c3fb3704b9();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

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

   private static native void _20377d094c74c60d371668c3fb3704b9();
}
