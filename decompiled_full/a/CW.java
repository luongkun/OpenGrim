package a;

import java.util.Collection;
import java.util.OptionalInt;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.TeamColor;

record CW(PlayerTeam aU) implements ez {
   @Override
   public Collection<String> n() {
      return this.aU.getPlayers();
   }

   @Override
   public Bd M() {
      return new CPv(this.aU.getPlayerPrefix());
   }

   @Override
   public OptionalInt B() {
      return this.aU.getColor().<Integer>map(TeamColor::rgb).map(OptionalInt::of).orElse(OptionalInt.empty());
   }
}
