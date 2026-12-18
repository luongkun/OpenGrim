package a;

import com.google.common.collect.Collections2;
import com.google.common.collect.Lists;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import net.minecraft.world.level.chunk.LevelChunk;

record nN(LevelChunk s4) implements oH {
   @Override
   public M h() {
      return pi.l(this.s4.getPos());
   }

   @Override
   public int z() {
      return this.s4.getMinY();
   }

   @Override
   public List<rN> W() {
      return Lists.transform(Arrays.asList(this.s4.getSections()), QL::new);
   }

   @Override
   public Collection<g7> H() {
      return Collections2.transform(this.s4.getBlockEntities().values(), C03::s);
   }
}
