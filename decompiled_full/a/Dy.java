package a;

import java.util.List;
import native.Loader;
import org.jspecify.annotations.Nullable;

public record Dy<T>(ie pv, List<T> gB, int @Nullable [] p9) {
   public Dy(ie pv, List<T> gB, int[] p9) {
      gB = List.copyOf(gB);
      this.pv = pv;
      this.gB = gB;
      this.p9 = p9;
   }

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native ie pv();

   public native List<T> gB();

   public native int @Nullable [] p9();

   static {
      Loader.initClass(Dy.class);
   }
}
