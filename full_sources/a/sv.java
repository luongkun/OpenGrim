package a;

import java.util.List;
import native.Loader;

public record sv(le vN, List<Object> Lm) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native le vN();

   public native List<Object> Lm();

   static {
      Loader.initClass(sv.class);
   }
}
