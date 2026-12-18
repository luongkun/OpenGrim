package a;

import native.Loader;

public record CFl(double vm, double vI) {
   public static CFl O;
   public static CFl f;

   public CFl(double vm, double vI) {
      vm = Math.max(0.0, vm);
      vI = Math.max(0.0, vI);
      this.vm = vm;
      this.vI = vI;
   }

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native double vm();

   public native double vI();

   static {
      Loader.initClass(CFl.class);
      _a196c4f9378150dba4c595d5e422c82b();
   }

   private static native void _a196c4f9378150dba4c595d5e422c82b();
}
