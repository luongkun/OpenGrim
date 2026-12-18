package a;

import java.util.Collection;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.function.Function;
import native.Loader;

public class p0<T> {
   private final j0<T> R = new j0<>();
   private final Function<String, CompletableFuture<T>> Y;

   public p0(Function<String, CompletableFuture<T>> var1) {
      this.Y = var1;
   }

   public native CompletableFuture<T> n(String var1);

   public native CompletableFuture<Void> x(Collection<String> var1);

   public native T k(String var1);

   public native void p(String var1, T var2);

   public native void B(Consumer<T> var1);

   static {
      Loader.initClass(p0.class);
   }
}
