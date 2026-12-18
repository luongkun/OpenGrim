package a;

import java.util.List;
import native.Loader;
import org.jspecify.annotations.Nullable;

public record CFf(List<@Nullable WN> aS) {
   public static CFf N;

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native List<@Nullable WN> aS();

   static {
      Loader.initClass(CFf.class);
      _ef919bac3751b897ef6ee8e346b6f29c();
   }

   private static native void _ef919bac3751b897ef6ee8e346b6f29c();
}
