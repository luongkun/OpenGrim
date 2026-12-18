package a;

import java.util.UUID;
import native.Loader;
import org.jspecify.annotations.Nullable;

public record zz(UUID xZ, UUID xM, String fe, @Nullable Integer cg, mz DA) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native UUID xZ();

   public native UUID xM();

   public native String fe();

   public native @Nullable Integer cg();

   public native mz DA();

   static {
      Loader.initClass(zz.class);
   }
}
