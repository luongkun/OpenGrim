package net.minecraft.client.multiplayer;

import a.s7;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperationRuntime;
import com.mojang.logging.LogUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;
import net.fabricmc.fabric.impl.registry.sync.DynamicRegistriesImpl;
import net.fabricmc.fabric.mixin.registry.sync.client.RegistryDataCollectorContentsCollectorAccessor;
import net.minecraft.CrashReport;
import net.minecraft.CrashReportCategory;
import net.minecraft.ReportedException;
import net.minecraft.client.multiplayer.RegistryDataCollector.ContentsCollector;
import net.minecraft.client.multiplayer.RegistryDataCollector.TagCollector;
import net.minecraft.core.LayeredRegistryAccess;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.RegistrySynchronization;
import net.minecraft.core.Registry.PendingTags;
import net.minecraft.core.RegistryAccess.Frozen;
import net.minecraft.core.RegistrySynchronization.PackedRegistryEntry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.RegistryDataLoader;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.RegistryDataLoader.NetworkedRegistryData;
import net.minecraft.server.packs.resources.ResourceProvider;
import net.minecraft.tags.TagLoader;
import net.minecraft.tags.TagNetworkSerialization.NetworkPayload;
import net.minecraft.util.Util;
import org.slf4j.Logger;

public class RegistryDataCollector {
   private static final Logger LOGGER = LogUtils.getLogger();
   private ContentsCollector contentsCollector;
   private TagCollector tagCollector;

   public void appendTags(Map<ResourceKey<? extends Registry<?>>, NetworkPayload> var1) {
      if (this.tagCollector == null) {
         this.tagCollector = new TagCollector();
      }

      var1.forEach(this.tagCollector::append);
   }

   public Frozen collectGameRegistries(ResourceProvider var1, Frozen var2, boolean var3) {
      Object var4;
      if (this.contentsCollector != null) {
         var4 = this.loadNewElementsAndTags(var1, this.contentsCollector, var3);
      } else {
         if (this.tagCollector != null) {
            loadOnlyTags(this.tagCollector, var2, !var3);
         }

         var4 = var2;
      }

      Frozen var5 = var4.freeze();
      boolean var7 = !var3;
      Frozen var6 = var5;
      s7.o(var6, var7);
      return var5;
   }

   public void appendContents(ResourceKey<? extends Registry<?>> var1, List<PackedRegistryEntry> var2) {
      if (this.contentsCollector == null) {
         this.contentsCollector = new ContentsCollector();
      }

      this.contentsCollector.append(var1, var2);
   }

   private List wrapOperation$zni000$fabric_registry_sync_v0$skipEmptyRegistries/* $VF was: wrapOperation$zni000$fabric-registry-sync-v0$skipEmptyRegistries */(
      Operation var1, ResourceProvider var2, RegistryDataCollectorContentsCollectorAccessor var3, boolean var4
   ) {
      Map var5 = var3.getElements();
      ArrayList var6 = new ArrayList((Collection)var1.call(new Object[0]));
      var6.removeIf(var1x -> DynamicRegistriesImpl.SKIP_EMPTY_SYNC_REGISTRIES.contains(var1x.key()) && !var5.containsKey(var1x.key()));
      return var6;
   }

   private static void addCrashDetails(CrashReport var0, Map<ResourceKey<? extends Registry<?>>, NetworkedRegistryData> var1, List<PendingTags<?>> var2) {
      CrashReportCategory var3 = var0.addCategory("Received Elements and Tags");
      var3.setDetail(
         "Dynamic Registries",
         () -> var1.entrySet()
            .stream()
            .sorted(Comparator.comparing(var0xx -> ((ResourceKey)var0xx.getKey()).identifier()))
            .map(
               var0xx -> String.format(
                  Locale.ROOT,
                  "\n\t\t%s: elements=%d tags=%d",
                  ((ResourceKey)var0xx.getKey()).identifier(),
                  ((NetworkedRegistryData)var0xx.getValue()).elements().size(),
                  ((NetworkedRegistryData)var0xx.getValue()).tags().size()
               )
            )
            .collect(Collectors.joining())
      );
      var3.setDetail(
         "Static Registries",
         () -> var2.stream()
            .sorted(Comparator.comparing(var0xx -> var0xx.key().identifier()))
            .map(var0xx -> String.format(Locale.ROOT, "\n\t\t%s: tags=%d", var0xx.key().identifier(), var0xx.size()))
            .collect(Collectors.joining())
      );
   }

   private RegistryAccess loadNewElementsAndTags(ResourceProvider var1, ContentsCollector var2, boolean var3) {
      LayeredRegistryAccess var5 = ClientRegistryLayer.createRegistryAccess();
      Frozen var6 = var5.getAccessForLoading(ClientRegistryLayer.REMOTE);
      HashMap var7 = new HashMap();
      var2.elements.forEach((var1x, var2x) -> var7.put(var1x, new NetworkedRegistryData(var2x, NetworkPayload.EMPTY)));
      ArrayList var8 = new ArrayList();
      if (this.tagCollector != null) {
         this.tagCollector.forEach((var4x, var5x) -> {
            if (!var5x.isEmpty()) {
               if (RegistrySynchronization.isNetworkable(var4x)) {
                  var7.compute(var4x, (var1xx, var2xx) -> {
                     List var3xx = var2xx != null ? var2xx.elements() : List.of();
                     return new NetworkedRegistryData(var3xx, var5x);
                  });
               } else if (!var3) {
                  var8.add(resolveRegistryTags(var6, var4x, var5x));
               }
            }
         });
      }

      List var9 = TagLoader.buildUpdatedLookups(var6, var8);

      Frozen var10;
      try {
         long var11 = Util.getMillis();
         var10 = RegistryDataLoader.load(
               var7,
               var1,
               var9,
               this.wrapOperation$zni000$fabric_registry_sync_v0$skipEmptyRegistries/* $VF was: wrapOperation$zni000$fabric-registry-sync-v0$skipEmptyRegistries */(
                  var0 -> {
                     WrapOperationRuntime.checkArgumentCount(var0, 0, "[]");
                     return RegistryDataLoader.SYNCHRONIZED_REGISTRIES;
                  }, var1, var2, var3
               ),
               Util.backgroundExecutor()
            )
            .join();
         long var13 = Util.getMillis();
         LOGGER.debug("Loading network data took {} ms", var13 - var11);
      } catch (Exception var15) {
         CrashReport var12 = CrashReport.forThrowable(var15, "Network Registry Load");
         addCrashDetails(var12, var7, var8);
         throw new ReportedException(var12);
      }

      Frozen var4 = var5.replaceFrom(ClientRegistryLayer.REMOTE, new Frozen[]{var10}).compositeAccess();
      var8.forEach(PendingTags::apply);
      return var4;
   }

   private static <T> PendingTags<T> resolveRegistryTags(Frozen var0, ResourceKey<? extends Registry<? extends T>> var1, NetworkPayload var2) {
      Registry var3 = var0.lookupOrThrow(var1);
      return var3.prepareTagReload(var2.resolve(var3));
   }

   private static void loadOnlyTags(TagCollector var0, Frozen var1, boolean var2) {
      var0.forEach((var2x, var3) -> {
         if (var2 || RegistrySynchronization.isNetworkable(var2x)) {
            resolveRegistryTags(var1, var2x, var3).apply();
         }
      });
   }

   private static void updateComponents(Frozen var0, boolean var1) {
      BuiltInRegistries.DATA_COMPONENT_INITIALIZERS.build(var0).forEach(var1x -> {
         if (var1 || RegistrySynchronization.isNetworkable(var1x.key())) {
            var1x.apply();
         }
      });
   }
}
