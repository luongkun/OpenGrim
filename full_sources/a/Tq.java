package a;

import native.Loader;
import org.jspecify.annotations.Nullable;

record Tq(@Nullable kj h5, boolean qB, int ik, boolean qy, boolean q_) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native @Nullable kj h5();

   public native boolean qB();

   public native int ik();

   public native boolean qy();

   public native boolean q_();

   static {
      Loader.initClass(Tq.class);
   }
}
