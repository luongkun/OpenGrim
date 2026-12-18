package a;

import net.minecraft.client.server.IntegratedServer;

record gq(IntegratedServer nU) implements eW {
   @Override
   public boolean f() {
      return this.nU.isPublished();
   }

   @Override
   public int n() {
      return this.nU.getPort();
   }

   @Override
   public String w() {
      return this.nU.getWorldData().getLevelName();
   }
}
