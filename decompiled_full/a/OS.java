package a;

import native.Loader;

public record OS(Hl yg, SK BI, double co) {
   public OS(Hl yg, SK BI, double co) {
      yg = yg == null ? Hl.i(0L) : yg;
      BI = BI == null ? SK.T : BI;
      co = Double.isFinite(co) ? Math.clamp(co, 0.0, 100.0) : 0.0;
      this.yg = yg;
      this.BI = BI;
      this.co = co;
   }

   public static native OS R(Hl var0);

   public static native OS N(Hl var0);

   public native OS B(double var1);

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native Hl yg();

   public native SK BI();

   public native double co();

   static {
      Loader.initClass(OS.class);
   }
}
