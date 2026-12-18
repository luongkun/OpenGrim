package net.minecraft.resources;

import a.s7;
import com.google.gson.JsonElement;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Decoder;
import com.mojang.serialization.Lifecycle;
import java.io.BufferedReader;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.stream.Stream;
import net.fabricmc.fabric.impl.resource.conditions.ResourceConditionsImpl;
import net.minecraft.core.Holder;
import net.minecraft.core.MappedRegistry;
import net.minecraft.core.RegistrationInfo;
import net.minecraft.core.Registry;
import net.minecraft.core.WritableRegistry;
import net.minecraft.core.registries.ConcurrentHolderGetter;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.RegistryDataLoader.RegistryData;
import net.minecraft.resources.RegistryOps.RegistryInfo;
import net.minecraft.resources.RegistryOps.RegistryInfoLookup;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceProvider;
import net.minecraft.tags.TagKey;
import net.minecraft.util.StrictJsonParser;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public abstract class RegistryLoadTask<T> {
   private final Object registryWriteLock = new Object();
   protected final RegistryData<T> data;
   public final WritableRegistry<T> registry;
   protected final ConcurrentHolderGetter<T> concurrentRegistrationGetter;
   protected final Map<ResourceKey<?>, Exception> loadingErrors;
   private volatile boolean elementsRegistered;

   protected RegistryLoadTask(RegistryData<T> var1, Lifecycle var2, Map<ResourceKey<?>, Exception> var3) {
      this.data = var1;
      this.registry = new MappedRegistry(var1.key(), var2);
      this.loadingErrors = var3;
      this.concurrentRegistrationGetter = new ConcurrentHolderGetter(this.registryWriteLock, this.registry.createRegistrationLookup());
   }

   public abstract CompletableFuture<?> load(RegistryInfoLookup var1, Executor var2);

   public boolean freezeRegistry(Map<ResourceKey<?>, Exception> var1) {
      try {
         Object var4 = null;
         WritableRegistry var3 = this.registry;
         if (this instanceof NetworkRegistryLoadTask) {
            s7.P(var3);
         }

         Object[] var5 = new Object[]{var3};
         Registry var10000 = ((WritableRegistry)var5[0]).freeze();
         return true;
      } catch (Exception var6) {
         var1.put(this.registry.key(), var6);
         return false;
      }
   }

   public RegistryInfo<?> createRegistryInfo() {
      return new RegistryInfo(this.registry, this.concurrentRegistrationGetter, this.registry.registryLifecycle());
   }

   protected ResourceKey<? extends Registry<T>> registryKey() {
      return this.registry.key();
   }

   protected void registerElements(Stream<RegistryLoadTask.PendingRegistration<T>> var1) {
      synchronized (this.registryWriteLock) {
         var1.forEach(
            var1x -> var1x.value
               .ifLeft(var2 -> this.registry.register(var1x.key, var2, var1x.registrationInfo))
               .ifRight(var2 -> this.loadingErrors.put(var1x.key, var2))
         );
         this.elementsRegistered = true;
      }
   }

   protected void registerTags(Map<TagKey<T>, List<Holder<T>>> var1) {
      synchronized (this.registryWriteLock) {
         this.registry.bindTags(var1);
      }
   }

   protected Registry<T> readOnlyRegistry() {
      if (!this.elementsRegistered) {
         throw new IllegalStateException("Elements not registered");
      } else {
         return this.registry;
      }
   }

   public Optional<Registry<T>> validateRegistry(Map<ResourceKey<?>, Exception> var1) {
      HashMap var2 = new HashMap();
      this.data.validator().validate(this.registry, var2);
      if (var2.isEmpty()) {
         return Optional.of(this.registry);
      }

      var1.putAll(var2);
      return Optional.empty();
   }

   public record PendingRegistration<T>(ResourceKey<T> key, Either<T, Exception> value, RegistrationInfo registrationInfo) {
      public static <T> Either<T, Exception> findAndLoadFromResource(
         Decoder<T> var0, RegistryOps<JsonElement> var1, ResourceKey<T> var2, FileToIdConverter var3, ResourceProvider var4
      ) {
         Identifier var5 = var3.idToFile(var2.identifier());
         return var4.getResource(var5)
            .map(var3x -> loadFromResource(var0, var1, var2, var3x))
            .orElseGet(
               () -> Either.right(new IllegalStateException(String.format(Locale.ROOT, "Failed to find resource %s for element %s", var5, var2.identifier())))
            );
      }

      public static <T> Either<T, Exception> loadFromNetwork(Decoder<T> var0, RegistryOps<Tag> var1, ResourceKey<T> var2, Tag var3) {
         Either var10000;
         try {
            DataResult var4 = var0.parse(var1, var3);
            var10000 = Either.left(var4.getOrThrow());
         } catch (Exception var6) {
            Either var5 = Either.right(
               new IllegalStateException(String.format(Locale.ROOT, "Failed to parse value %s for key %s from server", var3, var2.identifier()), var6)
            );
            return s7.S(var5, var0, var1, var2, var3);
         }

         Either var7 = var10000;
         return s7.S(var7, var0, var1, var2, var3);
      }

      public static <T> Either<T, Exception> loadFromResource(Decoder<T> var0, RegistryOps<JsonElement> var1, ResourceKey<T> var2, Resource var3) {
         try (BufferedReader var4 = var3.openAsReader()) {
            JsonElement var5 = StrictJsonParser.parse(var4);
            CallbackInfoReturnable var7 = new CallbackInfoReturnable("loadFromResource", true);
            handler$bbh000$fabric_resource_conditions_api_v1$loadFromResource/* $VF was: handler$bbh000$fabric-resource-conditions-api-v1$loadFromResource */(
               var0, var1, var2, var3, var7, var5
            );
            return var7.isCancelled() ? (Either)var7.getReturnValue() : Either.left(var0.parse(var1, var5).getOrThrow());
         } catch (Exception var10) {
            return Either.right(
               new IllegalStateException(String.format(Locale.ROOT, "Failed to parse %s from pack %s", var2.identifier(), var3.sourcePackId()), var10)
            );
         }
      }

      private static void handler$bbh000$fabric_resource_conditions_api_v1$loadFromResource/* $VF was: handler$bbh000$fabric-resource-conditions-api-v1$loadFromResource */(
         Decoder var0, RegistryOps var1, ResourceKey var2, Resource var3, CallbackInfoReturnable var4, JsonElement var5
      ) {
         if (var5.isJsonObject()
            && !ResourceConditionsImpl.applyResourceConditions(var5.getAsJsonObject(), var2.registry().toString(), var2.identifier(), var1.lookupProvider)) {
            var4.setReturnValue(Either.right(ResourceConditionsImpl.DISABLED_RESOURCE_EXCEPTION));
         }
      }
   }
}
