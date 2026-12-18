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

public class hd extends xC {
   private final AV k;
   private final bN G;
   private boolean n;
   private boolean v;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] f;
   private static String[] g;

   public hd() {
      long var1 = a ^ 107472264740305L;
      super(eu.B(a<"u">(26188, 913907885744171341L ^ var1), false, zO.P));
      this.k = new AV(this);
      int[] var10004 = new int[a<"u">(25327, 7669736005579681273L ^ var1)];
      var10004[0] = a<"u">(10060, 3933962687165261902L ^ var1);
      var10004[1] = a<"u">(21154, 5669395517354515886L ^ var1);
      var10004[2] = a<"u">(15423, 2099654665980015403L ^ var1);
      var10004[3] = a<"u">(24547, 2023371030571356393L ^ var1);
      var10004[4] = a<"u">(4149, 9029035171261407010L ^ var1);
      var10004[5] = a<"u">(8008, 1451378589641625676L ^ var1);
      var10004[a<"u">(29023, 2389124083321781850L ^ var1)] = a<"u">(24953, 546194142484541036L ^ var1);
      var10004[a<"u">(27569, 5068792308332438690L ^ var1)] = a<"u">(21615, 2358336247381465959L ^ var1);
      var10004[a<"u">(13546, 102248597914385380L ^ var1)] = a<"u">(12668, 7538001199466970739L ^ var1);
      var10004[a<"u">(13934, 2563996012006111593L ^ var1)] = a<"u">(8008, 1451378589641625676L ^ var1);
      var10004[a<"u">(30616, 2204563229936171153L ^ var1)] = a<"u">(32056, 5305651651997348403L ^ var1);
      var10004[a<"u">(6938, 5676440112534311964L ^ var1)] = a<"u">(16126, 6451129925048431101L ^ var1);
      this.G = b<"Î">(
         b<"Î">(
            b<"Î">(b<"Î">(new bN(this, b<"æ">(var10004, 1651608596146124348L, var1)), 1.0, 1654677933563844999L, var1), 0.0, 1652852839972179943L, var1),
            90.0,
            1655064114117680937L,
            var1
         ),
         75.0,
         1654441509599179213L,
         var1
      );
   }

   @Override
   public native void R();

   @Override
   public native void W();

   @EventHandler(priority = Priority.LOWEST)
   public native void L(YV var1);

   @EventHandler
   public native void b(Y4 var1);

   @EventHandler
   public native void U(Y5 var1);

   @EventHandler
   public native void y(Yr var1);

   @EventHandler
   public native void E(Yo var1);

   static native boolean j(Object[] var0);

   private native M3 y(Object[] var1);

   private native void I(Object[] var1);

   static {
      Loader.initClass(hd.class);
      _fbcd4f210af31cea0a07322c978992bc();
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

   private static native void _fbcd4f210af31cea0a07322c978992bc();
}
