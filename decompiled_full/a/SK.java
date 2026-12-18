package a;

import native.Loader;

public record SK(double rs) {
   public static SK V;
   public static SK T;

   public SK(double rs) {
      rs = Double.isFinite(rs) ? Math.max(0.0, rs) : 0.0;
      this.rs = rs;
   }

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native double rs();

   static {
      Loader.initClass(SK.class);
      _e8aaff15969e60a4535c2d46368215c2();
   }

   private static native void _e8aaff15969e60a4535c2d46368215c2();
}
