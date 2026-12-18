package a;

import java.util.List;
import java.util.UUID;
import native.Loader;

public record W8(List<ad> j0, List<UUID> jm) {
   public W8(List<ad> j0, List<UUID> jm) {
      j0 = List.copyOf(j0);
      jm = List.copyOf(jm);
      this.j0 = j0;
      this.jm = jm;
   }

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native List<ad> j0();

   public native List<UUID> jm();

   static {
      Loader.initClass(W8.class);
   }
}
