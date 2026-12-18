package a;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Supplier;

public interface jp extends Executor {
   CompletableFuture<Void> D(Runnable var1);

   <T> CompletableFuture<T> C(Supplier<T> var1);

   void O(Runnable var1);

   boolean r();

   float x(boolean var1);
}
