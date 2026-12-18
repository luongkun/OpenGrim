package a;

import native.Loader;

public record CEz(SI nt, TU kH, mz _q, CNO mx, float R7, float RR, boolean uz, float Rg, float RG, boolean u5) {
   public CEz(SI nt, TU kH, mz _q, CNO mx, float R7, float RR, boolean uz, float Rg, float RG, boolean u5) {
      mx = mx == null ? CNO.J : mx;
      RR = Math.max(0.0F, RR);
      Rg = Math.clamp(Rg, 0.0F, 100.0F);
      RG = Math.clamp(RG, 0.0F, 100.0F);
      this.nt = nt;
      this.kH = kH;
      this._q = _q;
      this.mx = mx;
      this.R7 = R7;
      this.RR = RR;
      this.uz = uz;
      this.Rg = Rg;
      this.RG = RG;
      this.u5 = u5;
   }

   public static native J2 S(SI var0);

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native SI nt();

   public native TU kH();

   public native mz _q();

   public native CNO mx();

   public native float R7();

   public native float RR();

   public native boolean uz();

   public native float Rg();

   public native float RG();

   public native boolean u5();

   static {
      Loader.initClass(CEz.class);
   }
}
