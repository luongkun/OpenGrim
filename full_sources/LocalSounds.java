import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.UnsupportedAudioFileException;
import net.fabricmc.fabric.api.client.sound.v1.FabricSoundInstance;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.AbstractSoundInstance;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.Sound;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.resources.sounds.Sound.Type;
import net.minecraft.client.resources.sounds.SoundInstance.Attenuation;
import net.minecraft.client.sounds.AudioStream;
import net.minecraft.client.sounds.SoundBufferLibrary;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.client.sounds.WeighedSoundEvents;
import net.minecraft.client.sounds.SoundEngine.PlayResult;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Util;
import net.minecraft.util.valueproviders.ConstantFloat;

public final class LocalSounds {
   private static final Set<String> ORIGINAL = Set.of("enable", "disable", "enable_bubble", "disable_bubble", "hit0", "hit1", "hit2", "hit3", "hit4", "hit5");
   private static final ConcurrentHashMap<String, LocalSounds.Pcm> AUDIO = new ConcurrentHashMap<>();
   private static final boolean VERIFY = Boolean.getBoolean("recovery.verifySounds");

   public static void play(String var0, float var1) {
      if (var0 != null && Float.isFinite(var1) && !(var1 <= 0.0F)) {
         float var2 = Math.clamp(var1 / 100.0F, 0.0F, 1.0F);
         String var3 = var0.toLowerCase(Locale.ROOT);
         Minecraft var4 = Minecraft.getInstance();
         var4.execute(() -> {
            SoundManager var3x = var4.getSoundManager();
            if (ORIGINAL.contains(var3)) {
               PlayResult var5 = var3x.play(new LocalSounds.RecoveredCue(var3, var2));
               if (VERIFY) {
                  System.out.println("[Grim audio] " + var3 + " " + var5);
               }
            } else {
               float var4x = !var3.contains("off") && !var3.contains("disable") ? 1.2F : 0.8F;
               var3x.play(SimpleSoundInstance.forUI((SoundEvent)SoundEvents.UI_BUTTON_CLICK.value(), var4x, var2));
            }
         });
      }
   }

   private static LocalSounds.Pcm load(String var0) {
      String var1 = "/recovery/local/sounds/" + var0 + ".wav";

      try (InputStream var2 = LocalSounds.class.getResourceAsStream(var1)) {
         if (var2 == null) {
            throw new IOException("Missing original cue " + var1);
         }

         try (AudioInputStream var3 = AudioSystem.getAudioInputStream(new BufferedInputStream(var2))) {
            byte[] var4 = var3.readAllBytes();
            ByteBuffer var5 = ByteBuffer.allocateDirect(var4.length).put(var4).flip();
            return new LocalSounds.Pcm(var3.getFormat(), var5.asReadOnlyBuffer());
         } catch (UnsupportedAudioFileException var10) {
            throw new IOException("Invalid original cue " + var1, var10);
         }
      } catch (IOException var12) {
         throw new UncheckedIOException(var12);
      }
   }

   private record Pcm(AudioFormat format, ByteBuffer data) {
   }

   private static final class PcmStream implements AudioStream {
      private final AudioFormat format;
      private final ByteBuffer remaining;

      PcmStream(LocalSounds.Pcm var1) {
         this.format = var1.format;
         this.remaining = var1.data.duplicate();
      }

      public AudioFormat getFormat() {
         return this.format;
      }

      public ByteBuffer read(int var1) {
         int var2 = Math.min(var1, this.remaining.remaining());
         var2 -= var2 % this.format.getFrameSize();
         if (var2 == 0) {
            return null;
         }

         ByteBuffer var3 = this.remaining.slice(this.remaining.position(), var2);
         this.remaining.position(this.remaining.position() + var2);
         return var3;
      }

      public void close() {
      }
   }

   private static final class RecoveredCue extends AbstractSoundInstance implements FabricSoundInstance {
      private final String name;
      private final WeighedSoundEvents event;

      RecoveredCue(String var1, float var2) {
         super(Identifier.fromNamespaceAndPath("memory_recovered", var1), SoundSource.MASTER, SoundInstance.createUnseededRandom());
         this.name = var1;
         this.volume = var2;
         this.relative = true;
         this.attenuation = Attenuation.NONE;
         ConstantFloat var3 = ConstantFloat.of(1.0F);
         this.sound = new Sound(this.identifier, var3, var3, 1, Type.FILE, true, false, 16);
         this.event = new WeighedSoundEvents(this.identifier, null);
         this.event.addSound(this.sound);
      }

      public WeighedSoundEvents resolve(SoundManager var1) {
         return this.event;
      }

      public CompletableFuture<AudioStream> getAudioStream(SoundBufferLibrary var1, Identifier var2, boolean var3) {
         return CompletableFuture.supplyAsync(() -> {
            LocalSounds.Pcm var1x = LocalSounds.AUDIO.computeIfAbsent(this.name, LocalSounds::load);
            if (LocalSounds.VERIFY) {
               System.out.println("[Grim audio] " + this.name + " PCM bytes=" + var1x.data.remaining());
            }

            return new LocalSounds.PcmStream(var1x);
         }, Util.nonCriticalIoPool());
      }
   }
}
