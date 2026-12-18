package a;

import java.util.UUID;
import native.Loader;

public record E_(UUID Tf, int[] AO, C0E oC) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native UUID Tf();

   public native int[] AO();

   public native C0E oC();

   static {
      Loader.initClass(E_.class);
   }
}
