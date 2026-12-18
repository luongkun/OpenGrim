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

public class uz extends xC {
   private final bZ F;
   private final ri Z;
   private final ri L;
   private final bA b;
   private final bZ z;
   private final ri U;
   private final ri u;
   private final ri j;
   private int D;
   private static long a;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map f;
   private static Object[] g;
   private static String[] h;

   public uz() {
      long var1 = a ^ 131059683090346L;
      super(eu.B(112, false, zO.z));
      this.F = new bZ(
         this,
         b<"ä">(
            new int[]{
               77,
               111,
               100,
               101
            },
            -6319005007264185822L,
            var1
         )
      );
      bZ var10003 = this.F;
      this.Z = new ri(var10003, "Instant");
      this.L = new ri(
         this.F,
         b<"ä">(
            new int[]{
               76,
               101,
               103,
               105,
               116
            },
            -6319005007264185822L,
            var1
         )
      );
      this.b = b<"F">(
         b<"F">(new bA(this, "Allowed Items"), CFi.Z, -6318920937293904331L, var1),
         new CNc[]{b<"á">(-6316943231675960079L, var1)},
         -6319400868298493529L,
         var1
      );
      this.z = new bZ(this, "Block To Replace");
      var10003 = this.z;
      this.U = new ri(var10003, "Cobweb");
      var10003 = this.z;
      this.u = new ri(var10003, "Obsidian");
      var10003 = this.z;
      this.j = new ri(var10003, "Held Block");
      this.D = -1;
   }

   @Override
   public native void W();

   @EventHandler
   public native void E(Yy var1);

   @EventHandler
   public native void Z(Y5 var1);

   private native int d(Object[] var1);

   static {
      Loader.initClass(uz.class);
      _69ac12eb9dceecea934937a075e58e68();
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

   private static native void _69ac12eb9dceecea934937a075e58e68();
}
