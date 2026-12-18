package a;

import org.jspecify.annotations.Nullable;

public record CPn(String c8, @Nullable String cm, String cH) implements HH {
   public CPn(String c8, @Nullable String cm, String cH) {
      if (c8 == null || c8.isBlank()) {
         throw new IllegalArgumentException((String)null);
      }

      if (cm != null && cm.isBlank()) {
         throw new IllegalArgumentException((String)null);
      }

      if (cH == null || cH.isBlank()) {
         throw new IllegalArgumentException((String)null);
      }

      if (c8.equals(cH)) {
         Object var10002 = null;
         throw new IllegalArgumentException((String)null);
      }

      this.c8 = c8;
      this.cm = cm;
      this.cH = cH;
   }
}
