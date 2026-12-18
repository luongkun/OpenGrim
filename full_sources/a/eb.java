package a;

import java.util.Optional;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.HolderSet.Named;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;

record eb<T>(HolderGetter<T> xw) implements HolderGetter<T> {
   public Optional<Reference<T>> get(ResourceKey<T> var1) {
      return this.xw.get(var1);
   }

   public Optional<Named<T>> get(TagKey<T> var1) {
      Optional var2 = this.xw.get(var1);
      return var2.isPresent() ? var2 : Optional.of(CF8.U(new Object[]{var1}));
   }
}
