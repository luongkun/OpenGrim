package a;

import java.util.UUID;
import native.Loader;

public record wk(String Sg, String Su, UUID Ef, UUID Eo) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native String Sg();

   public native String Su();

   public native UUID Ef();

   public native UUID Eo();

   static {
      Loader.initClass(wk.class);
   }
}
