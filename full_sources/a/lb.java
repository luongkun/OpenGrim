package a;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import native.Loader;

public class lb implements Cm {
   @Override
   public native boolean b();

   @Override
   public native boolean F(wX var1);

   @Override
   public native void g();

   @Override
   public native boolean a(bf var1, tt var2);

   @Override
   public native boolean a(bf var1, tt var2, List<wX> var3);

   @Override
   public native boolean Y(bf var1, tt var2, wX var3, Set<wX> var4);

   @Override
   public native boolean Q(bf var1);

   @Override
   public native void N();

   @Override
   public native boolean O(wX var1);

   @Override
   public native void U(wX var1);

   @Override
   public native void p(bf var1, tt var2, Collection<wX> var3);

   @Override
   public native void K();

   static {
      Loader.initClass(lb.class);
   }
}
