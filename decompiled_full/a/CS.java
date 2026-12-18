package a;

import java.util.UUID;
import native.Loader;

public record CS(UUID kp, UUID k2, String gQ) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native UUID kp();

   public native UUID k2();

   public native String gQ();

   static {
      Loader.initClass(CS.class);
   }
}
