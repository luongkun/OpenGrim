package a;

import com.sun.jna.Platform;
import oshi.PlatformEnum;

public class Te {
   public static PlatformEnum t() {
      return PlatformEnum.getValue(Platform.getOSType());
   }

   public static boolean x() {
      PlatformEnum var0 = PlatformEnum.getValue(Platform.getOSType());

      try {
         if (var0 == PlatformEnum.MACOS) {
            return true;
         }
      } catch (Pl var1) {
         throw a(var1);
      }

      return false;
   }

   private static Pl a(Pl var0) {
      return var0;
   }
}
