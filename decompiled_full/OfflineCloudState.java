import java.util.concurrent.CompletableFuture;

public final class OfflineCloudState {
   public static CompletableFuture<Object> unavailable() {
      return CompletableFuture.completedFuture(null);
   }
}
