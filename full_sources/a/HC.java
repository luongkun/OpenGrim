package a;

import native.Loader;

public record HC(String Al, DE KF, Bt wS) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native String Al();

   public native DE KF();

   public native Bt wS();

   static {
      Loader.initClass(HC.class);
   }
}
