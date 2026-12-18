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

public class hW extends xC {
   private final bA I;
   private final bN g;
   private final bu b;
   private final rR R;
   private final rR p;
   private final rR O;
   private final rR J;
   private final rR r;
   private final AQ n;
   private final AQ M;
   private final bN v;
   private boolean G;
   private static long a;
   private static String[] c;
   private static ConcurrentMap d;
   private static Map f;
   private static long[] h;
   private static ConcurrentMap j;
   private static Map k;
   private static Object[] l;
   private static String[] o;

   public hW() {
      long var1 = a ^ 139412391408634L;
      super(eu.B(30, false, zO.c));
      this.I = c<"r">(
         c<"r">(
            c<"r">(new bA(this, "Totem Item"), CFi.Z, -7083013945174787064L, var1),
            new jW[]{c<"Æ">(c<"Û">(-7084094436177078813L, var1), -7085748785219261916L, var1)},
            -7083410791222039970L,
            var1
         ),
         -7081939930396923557L,
         var1
      );
      this.g = c<"r">(
         c<"r">(
            c<"r">(
               c<"r">(c<"r">(new bN(this, "Threat Distance"), 0.1, -7083936804847834578L, var1), 2.0, -7083992003126730926L, var1),
               10.0,
               -7083668661457898851L,
               var1
            ),
            5.0,
            -7080563033179934368L,
            var1
         ),
         " blocks",
         -7080333660664695043L,
         var1
      );
      this.b = new bu(this, "React On");
      bu var10003 = this.b;
      this.R = new rR(var10003, "After Pop");
      var10003 = this.b;
      this.p = new rR(var10003, "Crystals");
      var10003 = this.b;
      this.O = new rR(var10003, "Anchors");
      var10003 = this.b;
      this.J = new rR(var10003, "Sword Pop");
      var10003 = this.b;
      this.r = new rR(var10003, "Pearls");
      this.n = (AQ)c<"r">(new AQ(this, "Check Players Look"), true, -7080284795665511028L, var1);
      this.M = (AQ)c<"r">(new AQ(this, "Totem On Inventory"), false, -7080284795665511028L, var1);
      this.v = c<"r">(
         c<"r">(
            c<"r">(
               c<"r">(c<"r">(new bN(this, "Totem Slot"), 1.0, -7083936804847834578L, var1), 1.0, -7083992003126730926L, var1),
               9.0,
               -7083668661457898851L,
               var1
            ),
            1.0,
            -7080563033179934368L,
            var1
         ),
         " slot",
         -7080333660664695043L,
         var1
      );
   }

   @EventHandler
   public native void Z(Y5 var1);

   private native CNH t(Object[] var1);

   @EventHandler
   public native void Q(Yo var1);

   private native void u(Object[] var1);

   private native void r(Object[] var1);

   private native void y(Object[] var1);

   private native void Q(Object[] var1);

   private native boolean I(Object[] var1);

   static {
      Loader.initClass(hW.class);
      _bee64a762bbfb51dc85cf4fa48456dbe();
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

   private static native void _bee64a762bbfb51dc85cf4fa48456dbe();
}
