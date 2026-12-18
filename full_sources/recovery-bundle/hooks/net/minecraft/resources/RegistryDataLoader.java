package net.minecraft.resources;

import a.s7;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperationRuntime;
import com.mojang.logging.LogUtils;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Comparator;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import net.fabricmc.fabric.api.event.registry.DynamicRegistrySetupCallback;
import net.fabricmc.fabric.impl.registry.sync.DynamicRegistryViewImpl;
import net.minecraft.CrashReport;
import net.minecraft.CrashReportCategory;
import net.minecraft.ReportedException;
import net.minecraft.core.Registry;
import net.minecraft.core.HolderLookup.RegistryLookup;
import net.minecraft.core.RegistryAccess.Frozen;
import net.minecraft.core.RegistryAccess.ImmutableRegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTestInstance;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
import net.minecraft.network.chat.ChatType;
import net.minecraft.resources.RegistryDataLoader.1;
import net.minecraft.resources.RegistryDataLoader.2;
import net.minecraft.resources.RegistryDataLoader.3;
import net.minecraft.resources.RegistryDataLoader.LoaderFactory;
import net.minecraft.resources.RegistryDataLoader.NetworkedRegistryData;
import net.minecraft.resources.RegistryDataLoader.RegistryData;
import net.minecraft.resources.RegistryOps.RegistryInfo;
import net.minecraft.resources.RegistryOps.RegistryInfoLookup;
import net.minecraft.server.dialog.Dialog;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.ResourceProvider;
import net.minecraft.world.clock.WorldClock;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.SulfurCubeArchetype;
import net.minecraft.world.entity.animal.chicken.ChickenSoundVariant;
import net.minecraft.world.entity.animal.chicken.ChickenVariant;
import net.minecraft.world.entity.animal.cow.CowSoundVariant;
import net.minecraft.world.entity.animal.cow.CowVariant;
import net.minecraft.world.entity.animal.feline.CatSoundVariant;
import net.minecraft.world.entity.animal.feline.CatVariant;
import net.minecraft.world.entity.animal.frog.FrogVariant;
import net.minecraft.world.entity.animal.nautilus.ZombieNautilusVariant;
import net.minecraft.world.entity.animal.pig.PigSoundVariant;
import net.minecraft.world.entity.animal.pig.PigVariant;
import net.minecraft.world.entity.animal.wolf.WolfSoundVariant;
import net.minecraft.world.entity.animal.wolf.WolfVariant;
import net.minecraft.world.entity.decoration.painting.PaintingVariant;
import net.minecraft.world.item.Instrument;
import net.minecraft.world.item.JukeboxSong;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.providers.EnchantmentProvider;
import net.minecraft.world.item.equipment.trim.TrimMaterial;
import net.minecraft.world.item.equipment.trim.TrimPattern;
import net.minecraft.world.item.trading.TradeSet;
import net.minecraft.world.item.trading.VillagerTrade;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.MultiNoiseBiomeSourceParameterList;
import net.minecraft.world.level.block.entity.BannerPattern;
import net.minecraft.world.level.block.entity.trialspawner.TrialSpawnerConfig;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.levelgen.DensityFunctions;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.carver.ConfiguredWorldCarver;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.flat.FlatLevelGeneratorPreset;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.presets.WorldPreset;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureSet;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;
import net.minecraft.world.level.levelgen.synth.NormalNoise.NoiseParameters;
import net.minecraft.world.timeline.Timeline;
import org.slf4j.Logger;

public class RegistryDataLoader {
   private static final Logger LOGGER = LogUtils.getLogger();
   private static final Comparator<ResourceKey<?>> ERROR_KEY_COMPARATOR = Comparator.comparing(ResourceKey::registry).thenComparing(ResourceKey::identifier);
   public static final List<RegistryData<?>> WORLDGEN_REGISTRIES = List.of(
      new RegistryData(Registries.DIMENSION_TYPE, DimensionType.DIRECT_CODEC),
      new RegistryData(Registries.BIOME, Biome.DIRECT_CODEC),
      new RegistryData(Registries.CHAT_TYPE, ChatType.DIRECT_CODEC),
      new RegistryData(Registries.CONFIGURED_CARVER, ConfiguredWorldCarver.DIRECT_CODEC),
      new RegistryData(Registries.CONFIGURED_FEATURE, ConfiguredFeature.DIRECT_CODEC),
      new RegistryData(Registries.PLACED_FEATURE, PlacedFeature.DIRECT_CODEC),
      new RegistryData(Registries.STRUCTURE, Structure.DIRECT_CODEC),
      new RegistryData(Registries.STRUCTURE_SET, StructureSet.DIRECT_CODEC),
      new RegistryData(Registries.PROCESSOR_LIST, StructureProcessorType.DIRECT_CODEC),
      new RegistryData(Registries.TEMPLATE_POOL, StructureTemplatePool.DIRECT_CODEC),
      new RegistryData(Registries.NOISE_SETTINGS, NoiseGeneratorSettings.DIRECT_CODEC),
      new RegistryData(Registries.NOISE, NoiseParameters.DIRECT_CODEC),
      new RegistryData(Registries.DENSITY_FUNCTION, DensityFunctions.DIRECT_CODEC),
      new RegistryData(Registries.WORLD_PRESET, WorldPreset.DIRECT_CODEC),
      new RegistryData(Registries.FLAT_LEVEL_GENERATOR_PRESET, FlatLevelGeneratorPreset.DIRECT_CODEC),
      new RegistryData(Registries.TRIM_PATTERN, TrimPattern.DIRECT_CODEC),
      new RegistryData(Registries.TRIM_MATERIAL, TrimMaterial.DIRECT_CODEC),
      new RegistryData(Registries.TRIAL_SPAWNER_CONFIG, TrialSpawnerConfig.DIRECT_CODEC),
      new RegistryData(Registries.WOLF_VARIANT, WolfVariant.DIRECT_CODEC, RegistryValidator.nonEmpty()),
      new RegistryData(Registries.WOLF_SOUND_VARIANT, WolfSoundVariant.DIRECT_CODEC, RegistryValidator.nonEmpty()),
      new RegistryData(Registries.PIG_VARIANT, PigVariant.DIRECT_CODEC, RegistryValidator.nonEmpty()),
      new RegistryData(Registries.PIG_SOUND_VARIANT, PigSoundVariant.DIRECT_CODEC, RegistryValidator.nonEmpty()),
      new RegistryData(Registries.FROG_VARIANT, FrogVariant.DIRECT_CODEC, RegistryValidator.nonEmpty()),
      new RegistryData(Registries.CAT_VARIANT, CatVariant.DIRECT_CODEC, RegistryValidator.nonEmpty()),
      new RegistryData(Registries.CAT_SOUND_VARIANT, CatSoundVariant.DIRECT_CODEC, RegistryValidator.nonEmpty()),
      new RegistryData(Registries.COW_VARIANT, CowVariant.DIRECT_CODEC, RegistryValidator.nonEmpty()),
      new RegistryData(Registries.COW_SOUND_VARIANT, CowSoundVariant.DIRECT_CODEC, RegistryValidator.nonEmpty()),
      new RegistryData(Registries.SULFUR_CUBE_ARCHETYPE, SulfurCubeArchetype.DIRECT_CODEC),
      new RegistryData(Registries.CHICKEN_VARIANT, ChickenVariant.DIRECT_CODEC, RegistryValidator.nonEmpty()),
      new RegistryData(Registries.CHICKEN_SOUND_VARIANT, ChickenSoundVariant.DIRECT_CODEC, RegistryValidator.nonEmpty()),
      new RegistryData(Registries.ZOMBIE_NAUTILUS_VARIANT, ZombieNautilusVariant.DIRECT_CODEC, RegistryValidator.nonEmpty()),
      new RegistryData(Registries.PAINTING_VARIANT, PaintingVariant.DIRECT_CODEC, RegistryValidator.nonEmpty()),
      new RegistryData(Registries.DAMAGE_TYPE, DamageType.DIRECT_CODEC),
      new RegistryData(Registries.MULTI_NOISE_BIOME_SOURCE_PARAMETER_LIST, MultiNoiseBiomeSourceParameterList.DIRECT_CODEC),
      new RegistryData(Registries.BANNER_PATTERN, BannerPattern.DIRECT_CODEC),
      new RegistryData(Registries.ENCHANTMENT, Enchantment.DIRECT_CODEC),
      new RegistryData(Registries.ENCHANTMENT_PROVIDER, EnchantmentProvider.DIRECT_CODEC),
      new RegistryData(Registries.JUKEBOX_SONG, JukeboxSong.DIRECT_CODEC),
      new RegistryData(Registries.INSTRUMENT, Instrument.DIRECT_CODEC),
      new RegistryData(Registries.TEST_ENVIRONMENT, TestEnvironmentDefinition.DIRECT_CODEC),
      new RegistryData(Registries.TEST_INSTANCE, GameTestInstance.DIRECT_CODEC),
      new RegistryData(Registries.DIALOG, Dialog.DIRECT_CODEC),
      new RegistryData(Registries.WORLD_CLOCK, WorldClock.DIRECT_CODEC),
      new RegistryData(Registries.TIMELINE, Timeline.DIRECT_CODEC, Timeline::validateRegistry),
      new RegistryData(Registries.VILLAGER_TRADE, VillagerTrade.CODEC),
      new RegistryData(Registries.TRADE_SET, TradeSet.CODEC)
   );
   public static final List<RegistryData<?>> DIMENSION_REGISTRIES = List.of(new RegistryData(Registries.LEVEL_STEM, LevelStem.CODEC));
   public static List<RegistryData<?>> SYNCHRONIZED_REGISTRIES = List.of(
      new RegistryData(Registries.BIOME, Biome.NETWORK_CODEC),
      new RegistryData(Registries.CHAT_TYPE, ChatType.DIRECT_CODEC),
      new RegistryData(Registries.TRIM_PATTERN, TrimPattern.DIRECT_CODEC),
      new RegistryData(Registries.TRIM_MATERIAL, TrimMaterial.DIRECT_CODEC),
      new RegistryData(Registries.WOLF_VARIANT, WolfVariant.NETWORK_CODEC, RegistryValidator.nonEmpty()),
      new RegistryData(Registries.WOLF_SOUND_VARIANT, WolfSoundVariant.NETWORK_CODEC, RegistryValidator.nonEmpty()),
      new RegistryData(Registries.PIG_VARIANT, PigVariant.NETWORK_CODEC, RegistryValidator.nonEmpty()),
      new RegistryData(Registries.PIG_SOUND_VARIANT, PigSoundVariant.NETWORK_CODEC, RegistryValidator.nonEmpty()),
      new RegistryData(Registries.FROG_VARIANT, FrogVariant.NETWORK_CODEC, RegistryValidator.nonEmpty()),
      new RegistryData(Registries.CAT_VARIANT, CatVariant.NETWORK_CODEC, RegistryValidator.nonEmpty()),
      new RegistryData(Registries.CAT_SOUND_VARIANT, CatSoundVariant.NETWORK_CODEC, RegistryValidator.nonEmpty()),
      new RegistryData(Registries.COW_SOUND_VARIANT, CowSoundVariant.DIRECT_CODEC, RegistryValidator.nonEmpty()),
      new RegistryData(Registries.COW_VARIANT, CowVariant.NETWORK_CODEC, RegistryValidator.nonEmpty()),
      new RegistryData(Registries.CHICKEN_SOUND_VARIANT, ChickenSoundVariant.DIRECT_CODEC, RegistryValidator.nonEmpty()),
      new RegistryData(Registries.CHICKEN_VARIANT, ChickenVariant.NETWORK_CODEC, RegistryValidator.nonEmpty()),
      new RegistryData(Registries.ZOMBIE_NAUTILUS_VARIANT, ZombieNautilusVariant.NETWORK_CODEC, RegistryValidator.nonEmpty()),
      new RegistryData(Registries.PAINTING_VARIANT, PaintingVariant.DIRECT_CODEC, RegistryValidator.nonEmpty()),
      new RegistryData(Registries.SULFUR_CUBE_ARCHETYPE, SulfurCubeArchetype.DIRECT_CODEC),
      new RegistryData(Registries.DIMENSION_TYPE, DimensionType.NETWORK_CODEC),
      new RegistryData(Registries.DAMAGE_TYPE, DamageType.DIRECT_CODEC),
      new RegistryData(Registries.BANNER_PATTERN, BannerPattern.DIRECT_CODEC),
      new RegistryData(Registries.ENCHANTMENT, Enchantment.DIRECT_CODEC),
      new RegistryData(Registries.JUKEBOX_SONG, JukeboxSong.DIRECT_CODEC),
      new RegistryData(Registries.INSTRUMENT, Instrument.DIRECT_CODEC),
      new RegistryData(Registries.TEST_ENVIRONMENT, TestEnvironmentDefinition.DIRECT_CODEC),
      new RegistryData(Registries.TEST_INSTANCE, GameTestInstance.DIRECT_CODEC),
      new RegistryData(Registries.DIALOG, Dialog.DIRECT_CODEC),
      new RegistryData(Registries.WORLD_CLOCK, WorldClock.DIRECT_CODEC),
      new RegistryData(Registries.TIMELINE, Timeline.NETWORK_CODEC)
   );
   private static final ScopedValue IS_SERVER = ScopedValue.newInstance();

   private static CompletableFuture<Frozen> load(LoaderFactory var0, List<RegistryLookup<?>> var1, List<RegistryData<?>> var2, Executor var3) {
      Supplier var10000 = () -> {
         ConcurrentHashMap var4x = s7.v();
         List var5x = var2.stream().map(var2xx -> var0.create(var2xx, var4x)).collect(Collectors.toUnmodifiableList());
         List var11 = var5x;
         List var10 = var1;
         RegistryInfoLookup var6 = wrapOperation$zne000$fabric_registry_sync_v0$beforeLoad/* $VF was: wrapOperation$zne000$fabric-registry-sync-v0$beforeLoad */(
            var10, var11, var0xx -> {
               WrapOperationRuntime.checkArgumentCount(var0xx, 2, "[java.util.List, java.util.List]");
               return createContext((List<RegistryLookup<?>>)var0xx[0], (List<RegistryLoadTask<?>>)var0xx[1]);
            }
         );
         int var7 = var5x.size();
         CompletableFuture[] var8 = new CompletableFuture[var7];

         for (int var9 = 0; var9 < var7; var9++) {
            var8[var9] = ((RegistryLoadTask)var5x.get(var9)).load(var6, var3);
         }

         CompletableFuture var10000x = CompletableFuture.allOf(var8);
         Function var10001 = var2xx -> {
            List var3xx = var5x.stream().filter(var1xxx -> var1xxx.freezeRegistry(var4x)).toList();
            Map var5xx = var4x;
            if (!s7.v(var5xx)) {
               throw logErrors(var4x);
            } else {
               List var4xx = var3xx.stream().flatMap(var1xxx -> var1xxx.validateRegistry(var4x).stream()).toList();
               var5xx = var4x;
               if (!s7.v(var5xx)) {
                  throw logErrors(var4x);
               } else {
                  return new ImmutableRegistryAccess(var4xx).freeze();
               }
            }
         };
         Executor var14 = var3;
         Function var13 = var10001;
         return var10000x.thenApplyAsync(
            modify$zne000$fabric_registry_sync_v0$thenApplyAsync/* $VF was: modify$zne000$fabric-registry-sync-v0$thenApplyAsync */(var13), var14
         );
      };
      Executor var5 = var3;
      Supplier var4 = var10000;
      return CompletableFuture.<CompletableFuture>supplyAsync(
            modify$zne000$fabric_registry_sync_v0$supplyAsync/* $VF was: modify$zne000$fabric-registry-sync-v0$supplyAsync */(var4), var5
         )
         .thenCompose(var0x -> (CompletionStage<Frozen>)var0x);
   }

   public static CompletableFuture<Frozen> load(
      Map<ResourceKey<? extends Registry<?>>, NetworkedRegistryData> var0,
      ResourceProvider var1,
      List<RegistryLookup<?>> var2,
      List<RegistryData<?>> var3,
      Executor var4
   ) {
      2 var5 = new 2(var0, var1);
      return load(var5, var2, var3, var4);
   }

   public static CompletableFuture<Frozen> load(ResourceManager var0, List<RegistryLookup<?>> var1, List<RegistryData<?>> var2, Executor var3) {
      1 var4 = new 1(var0);
      Executor var8 = var3;
      List var7 = var2;
      List var6 = var1;
      1 var5 = var4;
      return wrapOperation$zne000$fabric_registry_sync_v0$wrapIsServerCall/* $VF was: wrapOperation$zne000$fabric-registry-sync-v0$wrapIsServerCall */(
         var5,
         var6,
         var7,
         var8,
         var0x -> {
            WrapOperationRuntime.checkArgumentCount(
               var0x, 4, "[net.minecraft.resources.RegistryDataLoader$LoaderFactory, java.util.List, java.util.List, java.util.concurrent.Executor]"
            );
            return load((LoaderFactory)var0x[0], (List<RegistryLookup<?>>)var0x[1], (List<RegistryData<?>>)var0x[2], (Executor)var0x[3]);
         }
      );
   }

   private static Supplier modify$zne000$fabric_registry_sync_v0$supplyAsync/* $VF was: modify$zne000$fabric-registry-sync-v0$supplyAsync */(Supplier var0) {
      boolean var1 = IS_SERVER.orElse(false);
      return () -> ScopedValue.where(IS_SERVER, var1).call(var0::get);
   }

   private static RegistryInfoLookup wrapOperation$zne000$fabric_registry_sync_v0$beforeLoad/* $VF was: wrapOperation$zne000$fabric-registry-sync-v0$beforeLoad */(
      List var0, List var1, Operation var2
   ) {
      if ((Boolean)IS_SERVER.get()) {
         IdentityHashMap var3 = new IdentityHashMap(var1.size());

         for (RegistryLoadTask var5 : var1) {
            var3.put(var5.registry.key(), var5.registry);
         }

         ((DynamicRegistrySetupCallback)DynamicRegistrySetupCallback.EVENT.invoker()).onRegistrySetup(new DynamicRegistryViewImpl(var3));
      }

      return (RegistryInfoLookup)var2.call(new Object[]{var0, var1});
   }

   private static Function modify$zne000$fabric_registry_sync_v0$thenApplyAsync/* $VF was: modify$zne000$fabric-registry-sync-v0$thenApplyAsync */(
      Function var0
   ) {
      boolean var1 = (Boolean)IS_SERVER.get();
      return var2 -> ScopedValue.where(IS_SERVER, var1).call(() -> (Frozen)var0.apply(var2));
   }

   private static RegistryInfoLookup createContext(List<RegistryLookup<?>> var0, List<RegistryLoadTask<?>> var1) {
      HashMap var2 = new HashMap();
      var0.forEach(var1x -> var2.put(var1x.key(), createInfoForContextRegistry(var1x)));
      var1.forEach(var1x -> var2.put(var1x.registryKey(), var1x.createRegistryInfo()));
      return new 3(var2);
   }

   private static void printFullDetailsToLog(Map<ResourceKey<?>, Exception> var0) {
      StringWriter var1 = new StringWriter();
      PrintWriter var2 = new PrintWriter(var1);
      Map var3 = var0.entrySet()
         .stream()
         .collect(
            Collectors.groupingBy(
               var0x -> ((ResourceKey)var0x.getKey()).registry(), Collectors.toMap(var0x -> ((ResourceKey)var0x.getKey()).identifier(), Entry::getValue)
            )
         );
      var3.entrySet().stream().sorted(Entry.comparingByKey()).forEach(var1x -> {
         var2.printf(Locale.ROOT, "> Errors in registry %s:%n", var1x.getKey());
         ((Map)var1x.getValue()).entrySet().stream().sorted(Entry.comparingByKey()).forEach(var1xx -> {
            var2.printf(Locale.ROOT, ">> Errors in element %s:%n", var1xx.getKey());
            ((Exception)var1xx.getValue()).printStackTrace(var2);
         });
      });
      var2.flush();
      LOGGER.error("Registry loading errors:\n{}", var1);
   }

   private static ReportedException createReportWithBriefInfo(Map<ResourceKey<?>, Exception> var0) {
      CrashReport var1 = CrashReport.forThrowable(new IllegalStateException("Failed to load registries due to errors"), "Registry Loading");
      CrashReportCategory var2 = var1.addCategory("Loading info");
      var2.setDetail(
         "Errors",
         () -> {
            StringBuilder var1x = new StringBuilder();
            var0.entrySet()
               .stream()
               .sorted(Entry.comparingByKey(ERROR_KEY_COMPARATOR))
               .forEach(
                  var1xx -> var1x.append("\n\t\t")
                     .append(((ResourceKey)var1xx.getKey()).registry())
                     .append("/")
                     .append(((ResourceKey)var1xx.getKey()).identifier())
                     .append(": ")
                     .append(((Exception)var1xx.getValue()).getMessage())
               );
            return var1x.toString();
         }
      );
      return new ReportedException(var1);
   }

   private static CompletableFuture wrapOperation$zne000$fabric_registry_sync_v0$wrapIsServerCall/* $VF was: wrapOperation$zne000$fabric-registry-sync-v0$wrapIsServerCall */(
      Object var0, List var1, List var2, Executor var3, Operation var4
   ) {
      return ScopedValue.where(IS_SERVER, true).call(() -> (CompletableFuture)var4.call(new Object[]{var0, var1, var2, var3}));
   }

   private static <T> RegistryInfo<T> createInfoForContextRegistry(RegistryLookup<T> var0) {
      return new RegistryInfo(var0, var0, var0.registryLifecycle());
   }

   private static ReportedException logErrors(Map<ResourceKey<?>, Exception> var0) {
      printFullDetailsToLog(var0);
      return createReportWithBriefInfo(var0);
   }
}
