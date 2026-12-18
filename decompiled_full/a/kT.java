package a;

import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

record kT(Map<UUID, v> i8, Map<String, ow> iz, Set<UUID> wd) {
   static kT s() {
      return new kT(Map.of(), Map.of(), ConcurrentHashMap.newKeySet());
   }
}
