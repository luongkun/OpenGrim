package net.minecraft.client.particle;

import a.Dr;
import b.b;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Queues;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Queue;
import java.util.Map.Entry;
import java.util.function.Function;
import net.fabricmc.fabric.impl.client.particle.ParticleGroupRegistryImpl;
import net.fabricmc.fabric.mixin.client.particle.ParticleEngineAccessor;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.state.level.ParticlesRenderState;
import net.minecraft.core.particles.ParticleLimit;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.RandomSource;
import net.minecraft.util.profiling.Profiler;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public class ParticleEngine implements ParticleEngineAccessor {
   private static List<ParticleRenderType> RENDER_ORDER = List.of(
      ParticleRenderType.SINGLE_QUADS, ParticleRenderType.ITEM_PICKUP, ParticleRenderType.ELDER_GUARDIANS
   );
   protected ClientLevel level;
   private final Map<ParticleRenderType, ParticleGroup<?>> particles = Maps.newIdentityHashMap();
   private final Queue<TrackingEmitter> trackingEmitters = Queues.newArrayDeque();
   private final Queue<Particle> particlesToAdd = Queues.newArrayDeque();
   private final Object2IntOpenHashMap<ParticleLimit> trackedParticleCounts = new Object2IntOpenHashMap();
   public final ParticleResources resourceManager;
   private final RandomSource random = RandomSource.create();

   public ParticleEngine(ClientLevel var1, ParticleResources var2) {
      this.level = var1;
      this.resourceManager = var2;
   }

   static {
      handler$zmd000$fabric_particles_v1$classInit/* $VF was: handler$zmd000$fabric-particles-v1$classInit */(null);
   }

   public void extract(ParticlesRenderState var1, Frustum var2, Camera var3, float var4) {
      for (ParticleRenderType var6 : RENDER_ORDER) {
         ParticleGroup var7 = this.particles.get(var6);
         if (var7 != null && !var7.isEmpty()) {
            var1.add(var7.extractRenderState(var2, var3, var4));
         }
      }
   }

   public void add(Particle var1) {
      b var3 = new b(true);
      var1 = var1;
      if (Dr.h()) {
         var3.c(true);
      }

      if (!var3.a()) {
         Optional var2 = var1.getParticleLimit();
         if (var2.isPresent()) {
            if (this.hasSpaceInParticleLimit((ParticleLimit)var2.get())) {
               this.particlesToAdd.add(var1);
               this.updateCount((ParticleLimit)var2.get(), 1);
            }
         } else {
            this.particlesToAdd.add(var1);
         }
      }
   }

   public void tick() {
      this.particles.forEach((var0, var1x) -> {
         Profiler.get().push(var0.name());
         var1x.tickParticles();
         Profiler.get().pop();
      });
      if (!this.trackingEmitters.isEmpty()) {
         ArrayList var1 = Lists.newArrayList();

         for (TrackingEmitter var3 : this.trackingEmitters) {
            var3.tick();
            if (!var3.isAlive()) {
               var1.add(var3);
            }
         }

         this.trackingEmitters.removeAll(var1);
      }

      Particle var4;
      if (!this.particlesToAdd.isEmpty()) {
         while ((var4 = this.particlesToAdd.poll()) != null) {
            if (!this.particles.computeIfAbsent(var4.getGroup(), this::createParticleGroup).add(var4)) {
               var4.getParticleLimit().ifPresent(var1x -> this.updateCount(var1x, -1));
            }
         }
      }
   }

   public void setLevel(ClientLevel var1) {
      this.level = var1;
      this.clearParticles();
      this.trackingEmitters.clear();
   }

   public RandomSource getRandom() {
      return this.random;
   }

   private <T extends ParticleOptions> Particle makeParticle(T var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      ParticleProvider var14 = (ParticleProvider)this.resourceManager.getProviders().get(BuiltInRegistries.PARTICLE_TYPE.getId(var1.getType()));
      return var14 == null ? null : var14.createParticle(var1, this.level, var2, var4, var6, var8, var10, var12, this.random);
   }

   public void clearParticles() {
      this.particles.clear();
      this.particlesToAdd.clear();
      this.trackingEmitters.clear();
      this.trackedParticleCounts.clear();
   }

   protected void updateCount(ParticleLimit var1, int var2) {
      this.trackedParticleCounts.addTo(var1, var2);
   }

   private ParticleGroup<?> createParticleGroup(ParticleRenderType var1) {
      if (var1 == ParticleRenderType.ITEM_PICKUP) {
         return new ItemPickupParticleGroup(this);
      }

      if (var1 == ParticleRenderType.ELDER_GUARDIANS) {
         return new ElderGuardianParticleGroup(this);
      }

      if (var1 == ParticleRenderType.NO_RENDER) {
         return new NoRenderParticleGroup(this);
      }

      CallbackInfoReturnable var2 = new CallbackInfoReturnable("createParticleGroup", true);
      this.handler$zmd000$fabric_particles_v1$createParticleGroup/* $VF was: handler$zmd000$fabric-particles-v1$createParticleGroup */(var1, var2);
      return (ParticleGroup<?>)(var2.isCancelled() ? (ParticleGroup)var2.getReturnValue() : new QuadParticleGroup(this, var1));
   }

   private boolean hasSpaceInParticleLimit(ParticleLimit var1) {
      return this.trackedParticleCounts.getInt(var1) < var1.limit();
   }

   public Particle createParticle(ParticleOptions var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      Particle var14 = this.makeParticle(var1, var2, var4, var6, var8, var10, var12);
      if (var14 != null) {
         this.add(var14);
         return var14;
      } else {
         return null;
      }
   }

   public void createTrackingEmitter(Entity var1, ParticleOptions var2, int var3) {
      this.trackingEmitters.add(new TrackingEmitter(this.level, var1, var2, var3));
   }

   public void createTrackingEmitter(Entity var1, ParticleOptions var2) {
      this.trackingEmitters.add(new TrackingEmitter(this.level, var1, var2));
   }

   private void handler$zmd000$fabric_particles_v1$createParticleGroup/* $VF was: handler$zmd000$fabric-particles-v1$createParticleGroup */(
      ParticleRenderType var1, CallbackInfoReturnable var2
   ) {
      Function var3 = ParticleGroupRegistryImpl.INSTANCE.getFactory(var1);
      if (var3 != null) {
         var2.setReturnValue((ParticleGroup)var3.apply(this));
      }
   }

   private static void handler$zmd000$fabric_particles_v1$classInit/* $VF was: handler$zmd000$fabric-particles-v1$classInit */(CallbackInfo var0) {
      RENDER_ORDER = new ArrayList<>(RENDER_ORDER);
   }

   public String countParticles() {
      StringBuilder var1 = new StringBuilder();
      int var2 = 0;

      for (Entry var4 : this.particles.entrySet()) {
         var1.append(((ParticleRenderType)var4.getKey()).shorthand()).append(" ");
         int var5 = ((ParticleGroup)var4.getValue()).size();
         var1.append(var5).append(" ");
         var2 += var5;
      }

      var1.append("T ");
      var1.append(var2);
      return var1.toString();
   }
}
