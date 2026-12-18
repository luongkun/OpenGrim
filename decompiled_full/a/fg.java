package a;

import java.util.List;
import java.util.Objects;
import native.Loader;

public record fg(nu FD, v YR, c nB, Mt _8, List<sf> lG) {
   public fg(nu FD, v YR, c nB, Mt _8, List<sf> lG) {
      Objects.requireNonNull(FD, null);
      Objects.requireNonNull(YR, null);
      Objects.requireNonNull(nB, null);
      Objects.requireNonNull(_8, null);
      lG = List.copyOf(lG);
      this.FD = FD;
      this.YR = YR;
      this.nB = nB;
      this._8 = _8;
      this.lG = lG;
   }

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native nu FD();

   public native v YR();

   public native c nB();

   public native Mt _8();

   public native List<sf> lG();

   static {
      Loader.initClass(fg.class);
   }
}
