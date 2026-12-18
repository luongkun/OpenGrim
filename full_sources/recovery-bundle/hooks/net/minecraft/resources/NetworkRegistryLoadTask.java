package net.minecraft.resources;

import a.s7;
import b.b;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.Lifecycle;
import java.util.ArrayList;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import net.minecraft.core.RegistrationInfo;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistrySynchronization.PackedRegistryEntry;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.RegistryDataLoader.NetworkedRegistryData;
import net.minecraft.resources.RegistryDataLoader.RegistryData;
import net.minecraft.resources.RegistryOps.RegistryInfoLookup;
import net.minecraft.server.packs.resources.ResourceProvider;
import net.minecraft.tags.TagLoader;
import net.minecraft.util.Util;

public class NetworkRegistryLoadTask<T> extends RegistryLoadTask<T> {
   private static final RegistrationInfo NETWORK_REGISTRATION_INFO = new RegistrationInfo(Optional.empty(), Lifecycle.experimental());
   private final Map<ResourceKey<? extends Registry<?>>, NetworkedRegistryData> entries;
   private final ResourceProvider knownDataSource;

   public NetworkRegistryLoadTask(
      RegistryData<T> var1,
      Lifecycle var2,
      Map<ResourceKey<?>, Exception> var3,
      Map<ResourceKey<? extends Registry<?>>, NetworkedRegistryData> var4,
      ResourceProvider var5
   ) {
      super(var1, var2, var3);
      this.entries = var4;
      this.knownDataSource = var5;
      b var6 = new b(false);
      var1 = var1;
      var2 = var2;
      var3 = var3;
      var4 = var4;
      var5 = var5;
      s7.Z(var3);
      if (!var6.a()) {
         ;
      }
   }

   @Override
   public CompletableFuture<?> load(RegistryInfoLookup var1, Executor var2) {
      NetworkedRegistryData var3 = this.entries.get(this.registryKey());
      if (var3 == null) {
         return CompletableFuture.completedFuture(null);
      }

      RegistryOps var4 = RegistryOps.create(NbtOps.INSTANCE, var1);
      RegistryOps var5 = RegistryOps.create(JsonOps.INSTANCE, var1);
      FileToIdConverter var6 = FileToIdConverter.registry(this.registryKey());
      ArrayList var7 = new ArrayList(var3.elements().size());

      for (PackedRegistryEntry var9 : var3.elements()) {
         ResourceKey var10 = ResourceKey.create(this.registryKey(), var9.id());
         Optional var11 = var9.data();
         if (var11.isPresent()) {
            var7.add(
               CompletableFuture.supplyAsync(
                  () -> new RegistryLoadTask.PendingRegistration(
                     var10,
                     RegistryLoadTask.PendingRegistration.loadFromNetwork(this.data.elementCodec(), var4, var10, (Tag)var11.get()),
                     NETWORK_REGISTRATION_INFO
                  ),
                  var2
               )
            );
         } else {
            var7.add(
               CompletableFuture.supplyAsync(
                  () -> new RegistryLoadTask.PendingRegistration(
                     var10,
                     RegistryLoadTask.PendingRegistration.findAndLoadFromResource(this.data.elementCodec(), var5, var10, var6, this.knownDataSource),
                     NETWORK_REGISTRATION_INFO
                  ),
                  var2
               )
            );
         }
      }

      return Util.sequence(var7).thenAcceptAsync(var2x -> {
         this.registerElements(var2x.stream());
         Map var3x = TagLoader.loadTagsFromNetwork(var3.tags(), this.readOnlyRegistry());
         this.registerTags(var3x);
      }, var2);
   }
}
