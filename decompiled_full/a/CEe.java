package a;

import java.util.UUID;
import native.Loader;
import org.jspecify.annotations.Nullable;

public record CEe(boolean v_, boolean vT, @Nullable UUID fg) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native boolean v_();

   public native boolean vT();

   public native @Nullable UUID fg();

   static {
      Loader.initClass(CEe.class);
   }
}
