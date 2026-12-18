package a;

import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;

record zk(ServerboundPlayerCommandPacket Sx) implements I5, NF {
   @Override
   public oC p() {
      return (oC)FI.Q.R(new Object[]{this.Sx.getAction()});
   }
}
