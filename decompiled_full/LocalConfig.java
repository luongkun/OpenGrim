import a.HB;
import java.util.concurrent.CompletableFuture;

public final class LocalConfig extends HB {
   @Override
   public CompletableFuture<int[]> f() {
      return CompletableFuture.completedFuture("tru3club.t.me".codePoints().toArray());
   }
}
