package net.minecraft.client.sounds;

import a.Db;
import a.Dr;
import a.YI;
import b.b;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimap;
import com.google.common.collect.Sets;
import com.mojang.blaze3d.audio.Channel;
import com.mojang.blaze3d.audio.DeviceList;
import com.mojang.blaze3d.audio.DeviceTracker;
import com.mojang.blaze3d.audio.Library;
import com.mojang.blaze3d.audio.Listener;
import com.mojang.blaze3d.audio.ListenerTransform;
import com.mojang.blaze3d.audio.Library.Pool;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.Object2FloatMap;
import it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import net.minecraft.SharedConstants;
import net.minecraft.client.Camera;
import net.minecraft.client.Options;
import net.minecraft.client.resources.sounds.Sound;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.resources.sounds.TickableSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance.Attenuation;
import net.minecraft.client.sounds.ChannelAccess.ChannelHandle;
import net.minecraft.client.sounds.SoundBufferLibrary.DebugOutput;
import net.minecraft.client.sounds.SoundEngine.PlayResult;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceProvider;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.Util;
import net.minecraft.world.phys.Vec3;
import org.slf4j.Logger;
import org.slf4j.Marker;
import org.slf4j.MarkerFactory;

public class SoundEngine {
   private static final Marker MARKER = MarkerFactory.getMarker("SOUNDS");
   private static final Logger LOGGER = LogUtils.getLogger();
   private static final float PITCH_MIN = 0.5F;
   private static final float PITCH_MAX = 2.0F;
   private static final float VOLUME_MIN = 0.0F;
   private static final float VOLUME_MAX = 1.0F;
   private static final int MIN_SOURCE_LIFETIME = 20;
   private static final Set<Identifier> ONLY_WARN_ONCE = Sets.newHashSet();
   public static final String MISSING_SOUND = "FOR THE DEBUG!";
   public static final String OPEN_AL_SOFT_PREFIX = "OpenAL Soft on ";
   public static final int OPEN_AL_SOFT_PREFIX_LENGTH = "OpenAL Soft on ".length();
   private final SoundManager soundManager;
   private final Options options;
   private boolean loaded;
   private final Library library = new Library();
   private final Listener listener = this.library.getListener();
   private final SoundBufferLibrary soundBuffers;
   private final SoundEngineExecutor executor = new SoundEngineExecutor();
   private final ChannelAccess channelAccess = new ChannelAccess(this.library, this.executor);
   private int tickCount;
   private DeviceList lastSeenDevices;
   private final DeviceTracker deviceTracker = Library.createDeviceTracker();
   private final Map<SoundInstance, ChannelHandle> instanceToChannel = Maps.newHashMap();
   private final Multimap<SoundSource, SoundInstance> instanceBySource = HashMultimap.create();
   private final Object2FloatMap<SoundSource> gainBySource = (Object2FloatMap<SoundSource>)Util.make(
      new Object2FloatOpenHashMap(), var0 -> var0.defaultReturnValue(1.0F)
   );
   private final List<TickableSoundInstance> tickingSounds = Lists.newArrayList();
   private final Map<SoundInstance, Integer> queuedSounds = Maps.newHashMap();
   private final Map<SoundInstance, Integer> soundDeleteTime = Maps.newHashMap();
   private final List<SoundEventListener> listeners = Lists.newArrayList();
   private final List<TickableSoundInstance> queuedTickableSounds = Lists.newArrayList();
   private final List<Sound> preloadQueue = Lists.newArrayList();

   public SoundEngine(SoundManager var1, Options var2, ResourceProvider var3) {
      this.soundManager = var1;
      this.options = var2;
      this.soundBuffers = new SoundBufferLibrary(var3);
      this.lastSeenDevices = this.deviceTracker.currentDevices();
   }

   private synchronized void loadLibrary() {
      if (!this.loaded) {
         try {
            String var1 = (String)this.options.soundDevice().get();
            DeviceList var2 = this.deviceTracker.currentDevices();
            this.library.init(Options.isSoundDeviceDefault(var1) ? null : var1, var2, (Boolean)this.options.directionalAudio().get());
            this.listener.reset();
            this.soundBuffers.preload(this.preloadQueue).thenRun(this.preloadQueue::clear);
            this.loaded = true;
            LOGGER.info(MARKER, "Sound engine started");
         } catch (RuntimeException var3) {
            LOGGER.error(MARKER, "Error starting SoundSystem. Turning off sounds & music", var3);
         }
      }
   }

   public void stop(SoundInstance var1) {
      if (this.loaded) {
         ChannelHandle var2 = this.instanceToChannel.get(var1);
         if (var2 != null) {
            var2.execute(Channel::stop);
         }
      }
   }

   public void stop(Identifier var1, SoundSource var2) {
      if (var2 != null) {
         for (SoundInstance var4 : this.instanceBySource.get(var2)) {
            if (var1 == null || var4.getIdentifier().equals(var1)) {
               this.stop(var4);
            }
         }
      } else if (var1 == null) {
         this.stopAll();
      } else {
         for (SoundInstance var6 : this.instanceToChannel.keySet()) {
            if (var6.getIdentifier().equals(var1)) {
               this.stop(var6);
            }
         }
      }
   }

   public void destroy() {
      if (this.loaded) {
         this.stopAll();
         this.soundBuffers.clear();
         this.library.cleanup();
         this.loaded = false;
      }
   }

   public boolean isActive(SoundInstance var1) {
      if (!this.loaded) {
         return false;
      } else {
         return this.soundDeleteTime.containsKey(var1) && this.soundDeleteTime.get(var1) <= this.tickCount ? true : this.instanceToChannel.containsKey(var1);
      }
   }

   public void tick(boolean var1) {
      if (this.shouldChangeDevice()) {
         this.reload();
      }

      if (!var1) {
         this.tickInGameSound();
      } else {
         this.tickMusicWhenPaused();
      }

      this.channelAccess.scheduleTick();
   }

   public void reload() {
      ONLY_WARN_ONCE.clear();

      for (SoundEvent var2 : BuiltInRegistries.SOUND_EVENT) {
         if (var2 != SoundEvents.EMPTY) {
            Identifier var3 = var2.location();
            if (this.soundManager.getSoundEvent(var3) == null) {
               LOGGER.warn("Missing sound for event: {}", BuiltInRegistries.SOUND_EVENT.getKey(var2));
               ONLY_WARN_ONCE.add(var3);
            }
         }
      }

      this.destroy();
      this.loadLibrary();
   }

   public void removeEventListener(SoundEventListener var1) {
      this.listeners.remove(var1);
   }

   public void addEventListener(SoundEventListener var1) {
      this.listeners.add(var1);
   }

   public void updateSource(Camera var1) {
      if (this.loaded && var1.isInitialized()) {
         ListenerTransform var2 = new ListenerTransform(var1.position(), new Vec3(var1.forwardVector()), new Vec3(var1.upVector()));
         this.executor.execute(() -> this.listener.setTransform(var2));
      }
   }

   public void refreshCategoryVolume(SoundSource var1) {
      if (this.loaded) {
         this.instanceToChannel.forEach((var2, var3) -> {
            if (var1 == var2.getSource() || var1 == SoundSource.MASTER) {
               float var4 = this.calculateVolume(var2);
               var3.execute(var1xx -> var1xx.setVolume(var4));
            }
         });
      }
   }

   public List<String> getAvailableSoundDevices() {
      return this.deviceTracker.currentDevices().allDevices();
   }

   public void getSoundCacheDebugStats(DebugOutput var1) {
      this.soundBuffers.enumerate(var1);
   }

   public void emergencyShutdown() {
      if (this.loaded) {
         this.library.cleanup();
      }
   }

   public void pauseAllExcept(SoundSource... var1) {
      if (this.loaded) {
         for (Entry var3 : this.instanceToChannel.entrySet()) {
            if (!List.of(var1).contains(((SoundInstance)var3.getKey()).getSource())) {
               ((ChannelHandle)var3.getValue()).execute(Channel::pause);
            }
         }
      }
   }

   private static boolean shouldLoopManually(SoundInstance var0) {
      return var0.isLooping() && requiresManualLooping(var0);
   }

   private void tickInGameSound() {
      this.tickCount++;
      this.queuedTickableSounds.stream().filter(SoundInstance::canPlaySound).forEach(this::play);
      this.queuedTickableSounds.clear();

      for (TickableSoundInstance var2 : this.tickingSounds) {
         if (!var2.canPlaySound()) {
            this.stop(var2);
         }

         var2.tick();
         if (var2.isStopped()) {
            this.stop(var2);
         } else {
            float var3 = this.calculateVolume(var2);
            float var4 = this.calculatePitch(var2);
            Vec3 var5 = new Vec3(var2.getX(), var2.getY(), var2.getZ());
            ChannelHandle var6 = this.instanceToChannel.get(var2);
            if (var6 != null) {
               var6.execute(var3x -> {
                  var3x.setVolume(var3);
                  var3x.setPitch(var4);
                  var3x.setSelfPosition(var5);
               });
            }
         }
      }

      Iterator var8 = this.instanceToChannel.entrySet().iterator();

      while (var8.hasNext()) {
         Entry var9 = (Entry)var8.next();
         ChannelHandle var11 = (ChannelHandle)var9.getValue();
         SoundInstance var13 = (SoundInstance)var9.getKey();
         if (var11.isStopped()) {
            int var15 = this.soundDeleteTime.get(var13);
            if (var15 <= this.tickCount) {
               if (shouldLoopManually(var13)) {
                  this.queuedSounds.put(var13, this.tickCount + var13.getDelay());
               }

               var8.remove();
               LOGGER.debug(MARKER, "Removed channel {} because it's not playing anymore", var11);
               this.soundDeleteTime.remove(var13);

               try {
                  this.instanceBySource.remove(var13.getSource(), var13);
               } catch (RuntimeException var7) {
               }

               if (var13 instanceof TickableSoundInstance) {
                  this.tickingSounds.remove(var13);
               }
            }
         }
      }

      Iterator var10 = this.queuedSounds.entrySet().iterator();

      while (var10.hasNext()) {
         Entry var12 = (Entry)var10.next();
         if (this.tickCount >= (Integer)var12.getValue()) {
            SoundInstance var14 = (SoundInstance)var12.getKey();
            if (var14 instanceof TickableSoundInstance var16) {
               var16.tick();
            }

            this.play(var14);
            var10.remove();
         }
      }
   }

   private static boolean requiresManualLooping(SoundInstance var0) {
      return var0.getDelay() > 0;
   }

   private static boolean shouldLoopAutomatically(SoundInstance var0) {
      return var0.isLooping() && !requiresManualLooping(var0);
   }

   private boolean shouldChangeDevice() {
      if (this.library.isCurrentDeviceDisconnected()) {
         LOGGER.info("Audio device was lost!");
         this.deviceTracker.forceRefresh();
         return true;
      }

      this.deviceTracker.tick();
      boolean var1 = false;
      DeviceList var2 = this.deviceTracker.currentDevices();
      if (!var2.equals(this.lastSeenDevices)) {
         String var3 = this.library.currentDeviceName();
         if (!var2.allDevices().contains(var3)) {
            LOGGER.info("Current audio device has disapeared!");
            var1 = true;
         }

         String var4 = (String)this.options.soundDevice().get();
         if (Options.isSoundDeviceDefault(var4)) {
            String var5 = var2.defaultDevice();
            if (!Objects.equals(var3, var5)) {
               LOGGER.info("System default audio device has changed!");
               var1 = true;
            }
         } else if (!Objects.equals(var3, var4) && var2.allDevices().contains(var4)) {
            LOGGER.info("Preferred audio device has become available!");
            var1 = true;
         }

         this.lastSeenDevices = var2;
      }

      return var1;
   }

   private void tickMusicWhenPaused() {
      Iterator var1 = this.instanceToChannel.entrySet().iterator();

      while (var1.hasNext()) {
         Entry var2 = (Entry)var1.next();
         ChannelHandle var3 = (ChannelHandle)var2.getValue();
         SoundInstance var4 = (SoundInstance)var2.getKey();
         if (var4.getSource() == SoundSource.MUSIC && var3.isStopped()) {
            var1.remove();
            LOGGER.debug(MARKER, "Removed channel {} because it's not playing anymore", var3);
            this.soundDeleteTime.remove(var4);
            this.instanceBySource.remove(var4.getSource(), var4);
         }
      }
   }

   private float calculatePitch(SoundInstance var1) {
      return Mth.clamp(var1.getPitch(), 0.5F, 2.0F);
   }

   private float calculateVolume(float var1, SoundSource var2) {
      return Mth.clamp(var1, 0.0F, 1.0F) * Mth.clamp(this.options.getFinalSoundSourceVolume(var2), 0.0F, 1.0F) * this.gainBySource.getFloat(var2);
   }

   private float calculateVolume(SoundInstance var1) {
      return this.calculateVolume(var1.getVolume(), var1.getSource());
   }

   public ListenerTransform getListenerTransform() {
      return this.listener.getTransform();
   }

   public void requestPreload(Sound var1) {
      this.preloadQueue.add(var1);
   }

   public PlayResult play(SoundInstance var1) {
      b var22 = new b(true);
      var1 = (SoundInstance)var1;
      if (Dr.p()) {
         var22.d(PlayResult.NOT_STARTED);
      } else {
         YI var23 = new YI(Db.C(var1));
         var23.R();
         if (var23.w()) {
            var22.d(PlayResult.NOT_STARTED);
         }
      }

      if (var22.a()) {
         return (PlayResult)var22.b();
      }

      if (!this.loaded) {
         return PlayResult.NOT_STARTED;
      }

      if (!var1.canPlaySound()) {
         return PlayResult.NOT_STARTED;
      }

      WeighedSoundEvents var2 = var1.resolve(this.soundManager);
      Identifier var3 = var1.getIdentifier();
      if (var2 == null) {
         if (ONLY_WARN_ONCE.add(var3)) {
            LOGGER.warn(MARKER, "Unable to play unknown soundEvent: {}", var3);
         }

         if (!SharedConstants.DEBUG_SUBTITLES) {
            return PlayResult.NOT_STARTED;
         }

         var2 = new WeighedSoundEvents(var3, "FOR THE DEBUG!");
      }

      Sound var4 = var1.getSound();
      if (var4 == SoundManager.INTENTIONALLY_EMPTY_SOUND) {
         return PlayResult.NOT_STARTED;
      }

      if (var4 == SoundManager.EMPTY_SOUND) {
         if (ONLY_WARN_ONCE.add(var3)) {
            LOGGER.warn(MARKER, "Unable to play empty soundEvent: {}", var3);
         }

         return PlayResult.NOT_STARTED;
      } else {
         float var5 = var1.getVolume();
         float var6 = Math.max(var5, 1.0F) * var4.getAttenuationDistance();
         SoundSource var7 = var1.getSource();
         float var8 = this.calculateVolume(var5, var7);
         float var9 = this.calculatePitch(var1);
         Attenuation var10 = var1.getAttenuation();
         boolean var11 = var1.isRelative();
         if (!this.listeners.isEmpty()) {
            float var12 = !var11 && var10 != Attenuation.NONE ? var6 : Float.POSITIVE_INFINITY;

            for (SoundEventListener var14 : this.listeners) {
               var14.onPlaySound(var1, var2, var12);
            }
         }

         boolean var25 = false;
         if (var8 == 0.0F) {
            if (!var1.canStartSilent() && var7 != SoundSource.MUSIC) {
               LOGGER.debug(MARKER, "Skipped playing sound {}, volume was zero.", var4.getLocation());
               return PlayResult.NOT_STARTED;
            }

            var25 = true;
         }

         Vec3 var26 = new Vec3(var1.getX(), var1.getY(), var1.getZ());
         boolean var27 = shouldLoopAutomatically(var1);
         boolean var15 = var4.shouldStream();
         CompletableFuture var16 = this.channelAccess.createHandle(var4.shouldStream() ? Pool.STREAMING : Pool.STATIC);
         ChannelHandle var17 = (ChannelHandle)var16.join();
         if (var17 == null) {
            if (SharedConstants.IS_RUNNING_IN_IDE) {
               LOGGER.warn("Failed to create new sound handle");
            }

            return PlayResult.NOT_STARTED;
         } else {
            LOGGER.debug(MARKER, "Playing sound {} for event {}", var4.getLocation(), var3);
            this.soundDeleteTime.put(var1, this.tickCount + 20);
            this.instanceToChannel.put(var1, var17);
            this.instanceBySource.put(var7, var1);
            var17.execute(var8x -> {
               var8x.setPitch(var9);
               var8x.setVolume(var8);
               if (var10 == Attenuation.LINEAR) {
                  var8x.linearAttenuation(var6);
               } else {
                  var8x.disableAttenuation();
               }

               var8x.setLooping(var27 && !var15);
               var8x.setSelfPosition(var26);
               var8x.setRelative(var11);
            });
            if (!var15) {
               this.soundBuffers.getCompleteBuffer(var4.getPath()).thenAccept(var1x -> var17.execute(var1xx -> {
                  var1xx.attachStaticBuffer(var1x);
                  var1xx.play();
               }));
            } else {
               SoundBufferLibrary var10000 = this.soundBuffers;
               Identifier var10001 = var4.getPath();
               boolean var21 = var27;
               Identifier var20 = var10001;
               SoundBufferLibrary var19 = var10000;
               this.redirect$bdf000$fabric_sound_api_v1$getStream/* $VF was: redirect$bdf000$fabric-sound-api-v1$getStream */(var19, var20, var21, var1)
                  .thenAccept(var1x -> var17.execute(var1xx -> {
                     var1xx.attachBufferStream(var1x);
                     var1xx.play();
                  }));
            }

            if (var1 instanceof TickableSoundInstance var18) {
               this.tickingSounds.add(var18);
            }

            return var25 ? PlayResult.STARTED_SILENTLY : PlayResult.STARTED;
         }
      }
   }

   public void stopAll() {
      if (this.loaded) {
         this.executor.shutDown();
         this.instanceToChannel.clear();
         this.channelAccess.clear();
         this.queuedSounds.clear();
         this.tickingSounds.clear();
         this.instanceBySource.clear();
         this.soundDeleteTime.clear();
         this.queuedTickableSounds.clear();
         this.gainBySource.clear();
         this.executor.startUp();
      }
   }

   public void playDelayed(SoundInstance var1, int var2) {
      b var3 = new b(true);
      var1 = var1;
      if (Dr.p()) {
         var3.c(true);
      }

      if (!var3.a()) {
         this.queuedSounds.put(var1, this.tickCount + var2);
      }
   }

   public void queueTickingSound(TickableSoundInstance var1) {
      b var2 = new b(true);
      var1 = var1;
      if (Dr.p()) {
         var2.c(true);
      }

      if (!var2.a()) {
         this.queuedTickableSounds.add(var1);
      }
   }

   private CompletableFuture redirect$bdf000$fabric_sound_api_v1$getStream/* $VF was: redirect$bdf000$fabric-sound-api-v1$getStream */(
      SoundBufferLibrary var1, Identifier var2, boolean var3, SoundInstance var4
   ) {
      return var4.getAudioStream(var1, var2, var3);
   }

   public String getChannelDebugString() {
      return this.library.getChannelDebugString();
   }

   public void resume() {
      if (this.loaded) {
         this.channelAccess.executeOnChannels(var0 -> var0.forEach(Channel::unpause));
      }
   }

   public void updateCategoryVolume(SoundSource var1, float var2) {
      this.gainBySource.put(var1, Mth.clamp(var2, 0.0F, 1.0F));
      this.refreshCategoryVolume(var1);
   }
}
