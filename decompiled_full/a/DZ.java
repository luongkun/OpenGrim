package a;

import net.minecraft.client.multiplayer.PlayerInfo;
import org.jspecify.annotations.Nullable;

record DZ(PlayerInfo pw) implements dH {
   @Override
   public RR L() {
      return new RR(this.pw.getProfile().id(), this.pw.getProfile().name());
   }

   @Override
   public jg P() {
      return (jg)vv.F.R(new Object[]{this.pw.getGameMode()});
   }

   @Override
   public int F() {
      return this.pw.getLatency();
   }

   @Override
   public @Nullable ez r() {
      return this.pw.getTeam() == null ? null : pu.p(this.pw.getTeam());
   }
}
