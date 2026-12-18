package a;

import native.Loader;

public class NO extends NG {
   NO(Runnable var1) {
      super(var1);
   }

   native void P(Object[] var1);

   static {
      Loader.initClass(NO.class);
   }
}
