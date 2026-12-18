package a;

import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemCooldowns;
import net.minecraft.world.item.ItemCooldowns.CooldownInstance;

public record Qb(ItemCooldowns go) implements nJ {
   @Override
   public boolean i(Pg var1) {
      return this.go.isOnCooldown(zd.U(var1));
   }

   @Override
   public float Z(Pg var1, float var2) {
      return this.go.getCooldownPercent(zd.U(var1), var2);
   }

   @Override
   public void Y(Pg var1, int var2) {
      this.go.addCooldown(zd.U(var1), var2);
   }

   @Override
   public float H(CNH var1, float var2) {
      Object var3 = this.g().cooldowns.get(sU.X(var1.O()));
      return var3 == null ? 0.0F : Math.max(0.0F, ((CooldownInstance)var3).endTime - (this.g().tickCount + var2));
   }

   @Override
   public List<w5> b() {
      ArrayList var1 = new ArrayList();

      for (Entry var3 : this.g().cooldowns.entrySet()) {
         CooldownInstance var4 = (CooldownInstance)var3.getValue();
         var1.add(new w5(sU.F((Identifier)var3.getKey()), var4.startTime, var4.endTime));
      }

      return var1;
   }

   private ItemCooldowns g() {
      return this.go;
   }
}
