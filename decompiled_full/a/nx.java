package a;

import lombok.Generated;
import native.Loader;

public enum nx {
   j,
   W;

   private final String p;

   public native String W();

   @Generated
   public native String i();

   @Generated
   nx(String var3) {
      this.p = var3;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(nx.class);
      _78232169110e6365c20c6088cec14e8b();
   }

   private static native String a(byte[] var0);

   private static native void _78232169110e6365c20c6088cec14e8b();
}
