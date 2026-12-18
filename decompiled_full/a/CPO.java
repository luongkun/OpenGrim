package a;

import native.Loader;

record CPO(int Zk, int ZC) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native int Zk();

   public native int ZC();

   static {
      Loader.initClass(CPO.class);
   }
}
