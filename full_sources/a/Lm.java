package a;

import native.Loader;

class Lm implements eG {
   @Override
   public native void U(String var1);

   @Override
   public native void L(int var1, String var2);

   static {
      Loader.initClass(Lm.class);
   }
}
