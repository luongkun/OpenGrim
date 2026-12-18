package a;

import lombok.Generated;
import native.Loader;

public class VJ extends RuntimeException {
   private final int F;
   private final String B;
   private final String y;
   private static long a;
   private static String b;

   public VJ(int var1, String var2, String var3) {
      long var4 = a ^ 57997107413894L;
      super(b + var1);
      this.F = var1;
      this.B = var2;
      this.y = var3;
   }

   @Generated
   public native int c();

   @Generated
   public native String x();

   @Generated
   public native String A();

   static {
      Loader.initClass(VJ.class);
      _f0a8b51012765e136af560a40064e4d5();
   }

   private static native String a(byte[] var0);

   private static native void _f0a8b51012765e136af560a40064e4d5();
}
