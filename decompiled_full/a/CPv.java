package a;

import java.util.Objects;
import net.minecraft.network.chat.Component;

public record CPv(Component Ja) implements Bd {
   public CPv(Component Ja) {
      Objects.requireNonNull(Ja, null);
      this.Ja = Ja;
   }

   public static Component n(Bd var0) {
      if (var0 instanceof CPv var1) {
         return var1.Ja;
      } else {
         var0.getClass().getName();
         throw new IllegalArgumentException((String)null);
      }
   }

   @Override
   public String U() {
      return this.Ja.getString();
   }

   @Override
   public sa P() {
      return l6.h(this.Ja);
   }
}
