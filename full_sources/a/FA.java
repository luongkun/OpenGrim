package a;

import java.util.function.Function;
import native.Loader;

public record FA(zr gg, mz uW, W5 B0, mz u_, float Rd, CEK uG, Function<y_, lz> wt) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native zr gg();

   public native mz uW();

   public native W5 B0();

   public native mz u_();

   public native float Rd();

   public native CEK uG();

   public native Function<y_, lz> wt();

   static {
      Loader.initClass(FA.class);
   }
}
