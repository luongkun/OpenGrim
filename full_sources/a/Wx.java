package a;

import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import native.Loader;

class Wx implements v8 {
   final v8 val$delegate;
   final Supplier val$source;
   private static long a;

   Wx(CFz var1, v8 var2, Supplier var3) {
      this.val$delegate = var2;
      this.val$source = var3;
      Objects.requireNonNull(var1);
      super();
   }

   @Override
   public native Oo Y(String var1);

   @Override
   public native List<String> a(String var1);

   private static native boolean lambda$suggestions$0(String var0, long var1, String var3);

   static {
      Loader.initClass(Wx.class);
      _769e1144da12d5409901c352adc51e1f();
   }

   private static native void _769e1144da12d5409901c352adc51e1f();
}
