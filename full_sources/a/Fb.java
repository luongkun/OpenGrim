package a;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import org.jspecify.annotations.Nullable;

public interface Fb {
   CompletableFuture<int @Nullable []> n(String var1);

   CompletableFuture<Void> x(Collection<String> var1);

   CompletableFuture<@Nullable NZ> q(String var1);

   void Z(Consumer<List<NZ>> var1);
}
