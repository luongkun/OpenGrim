package a;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

public record r0(AW GY, Map<String, String> wC) implements HH {
   public r0(AW GY, Map<String, String> wC) {
      Objects.requireNonNull(GY, null);
      wC = Collections.unmodifiableMap(new LinkedHashMap(Objects.requireNonNull(wC, null)));
      this.GY = GY;
      this.wC = wC;
   }
}
