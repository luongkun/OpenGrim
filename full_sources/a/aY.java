package a;

import java.util.List;
import lombok.Generated;
import native.Loader;

class aY {
   private final List<x5> E;
   private float y;
   private boolean w;

   private aY(List<x5> var1, float var2, boolean var3) {
      this.E = var1;
      this.y = var2;
      this.w = var3;
   }

   private native void k(Object[] var1);

   private native void D(Object[] var1);

   @Generated
   public native List<x5> y();

   @Generated
   public native float X();

   @Generated
   public native boolean a();

   static {
      Loader.initClass(aY.class);
   }
}
