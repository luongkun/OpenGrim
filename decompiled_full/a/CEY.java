package a;

import java.util.List;
import java.util.Objects;
import native.Loader;

public record CEY(int Va, List<Vv> P4) {
   public CEY(int Va, List<Vv> P4) {
      P4 = List.copyOf(Objects.requireNonNull(P4, null));
      this.Va = Va;
      this.P4 = P4;
   }

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native int Va();

   public native List<Vv> P4();

   static {
      Loader.initClass(CEY.class);
   }
}
