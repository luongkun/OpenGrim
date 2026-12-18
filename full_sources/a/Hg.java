package a;

import lombok.Generated;
import native.Loader;

public class Hg {
   private final Pg d;
   private final int m;
   private final long E;
   private final CF0 D;

   @Generated
   public native Pg W();

   @Generated
   public native int s();

   @Generated
   public native long f();

   @Generated
   public native CF0 N();

   @Generated
   public Hg(Pg var1, int var2, long var3, CF0 var5) {
      this.d = var1;
      this.m = var2;
      this.E = var3;
      this.D = var5;
   }

   static {
      Loader.initClass(Hg.class);
   }
}
