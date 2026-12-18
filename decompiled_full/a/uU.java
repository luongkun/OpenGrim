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

public class uU extends xC {
   private final bN z;
   private int u;
   private static long a;
   private static String b;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map f;
   private static Object[] g;
   private static String[] h;

   public uU() {
      long var1 = a ^ 3896911549791L;
      super(eu.B(a<"y">(1683, 5853426866671840413L ^ var1), false, zO.z));
      this.z = b<"n">(
         b<"n">(
            b<"n">(
               b<"n">(
                  b<"n">(
                     new bN(
                        this,
                        b<"ð">(
                           new int[]{
                              a<"y">(11272, 4687355386484803077L ^ var1), a<"y">(2452, 8230666932457300888L ^ var1), a<"y">(23222, 7299525404786634937L ^ var1)
                           },
                           2546523287257156589L,
                           var1
                        )
                     ),
                     1.0,
                     2545059560984808167L,
                     var1
                  ),
                  30.0,
                  2546613184646708472L,
                  var1
               ),
               150.0,
               2546744111359415130L,
               var1
            ),
            90.0,
            2544997623725155522L,
            var1
         ),
         b,
         2546307794021429286L,
         var1
      );
      this.u = a<"y">(11272, 4687355386484803077L ^ var1);
   }

   @Override
   public native void R();

   @Override
   public native void W();

   @Generated
   public native bN r();

   @Generated
   public native int M();

   static {
      Loader.initClass(uU.class);
      _964d35e8eeb3ec2404b9b8e91bbf09da();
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

   private static native void _964d35e8eeb3ec2404b9b8e91bbf09da();
}
