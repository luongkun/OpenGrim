package a;

import java.util.List;
import native.Loader;

public record Kh(int xy, int xW, List<String> Yp) {
   public static Kh p;

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native int xy();

   public native int xW();

   public native List<String> Yp();

   static {
      Loader.initClass(Kh.class);
      _49dcf2c71d3b13d4a6c1e81e6fbcc627();
   }

   private static native void _49dcf2c71d3b13d4a6c1e81e6fbcc627();
}
