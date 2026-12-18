package a;

import lombok.Generated;
import native.Loader;

public class sI {
   private final int[] B;
   private final long D;

   @Generated
   public native int[] k();

   @Generated
   public native long D();

   @Generated
   public sI(int[] var1, long var2) {
      this.B = var1;
      this.D = var2;
   }

   static {
      Loader.initClass(sI.class);
   }
}
