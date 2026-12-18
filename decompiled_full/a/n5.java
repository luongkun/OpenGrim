package a;

import java.util.Objects;
import native.Loader;

public record n5(String Zt, mz w0, long se) {
   public n5(String Zt, mz w0, long se) {
      Objects.requireNonNull(Zt, null);
      Objects.requireNonNull(w0, null);
      this.Zt = Zt;
      this.w0 = w0;
      this.se = se;
   }

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native String Zt();

   public native mz w0();

   public native long se();

   static {
      Loader.initClass(n5.class);
   }
}
