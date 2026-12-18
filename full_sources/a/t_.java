package a;

import java.util.List;

public record t_(List<CFp> IP, float Z7) {
   public t_(List<CFp> IP, float Z7) {
      IP = List.copyOf(IP);
      if (IP.isEmpty()) {
         throw new IllegalArgumentException((String)null);
      }

      if (Z7 > 0.0F && Z7 < Float.POSITIVE_INFINITY) {
         this.IP = IP;
         this.Z7 = Z7;
      } else {
         throw new IllegalArgumentException((String)null);
      }
   }
}
