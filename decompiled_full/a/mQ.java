package a;

import native.Loader;

public record mQ(h s2, String dG, boolean kW, boolean ki) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native h s2();

   public native String dG();

   public native boolean kW();

   public native boolean ki();

   static {
      Loader.initClass(mQ.class);
   }
}
