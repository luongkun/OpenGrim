package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.monster.Creeper;
import org.jspecify.annotations.Nullable;

public class tj extends tf implements zr {
   private static final int B;
   private static final int L;
   private static final lI<M3, InteractionHand> D;
   private static final lI<Zu, EquipmentSlot> P;
   private static final lI<pl, HumanoidArm> N;
   private final LivingEntity C;
   private static final long b = odd.Fo(MethodHandles.lookup().lookupClass());
   private static final Object[] f = new Object[8];
   private static final String[] g = new String[8];

   tj(LivingEntity var1) {
      super(var1);
      this.C = var1;
   }

   public LivingEntity y() {
      return this.C;
   }

   @Override
   public float N() {
      return this.C.getHealth();
   }

   @Override
   public float Z() {
      return this.C.getMaxHealth();
   }

   @Override
   public float Q() {
      return this.C.getAbsorptionAmount();
   }

   @Override
   public int J() {
      return this.C.hurtTime;
   }

   @Override
   public int k() {
      return this.C.deathTime;
   }

   @Override
   public boolean E() {
      return this.C.isDeadOrDying();
   }

   @Override
   public boolean W() {
      return this.C.isFallFlying();
   }

   @Override
   public boolean b() {
      return this.C.isSleeping();
   }

   @Override
   public Pg s() {
      return new zd(this.C.getMainHandItem());
   }

   @Override
   public Pg E() {
      return new zd(this.C.getOffhandItem());
   }

   @Override
   public Pg p(M3 var1) {
      return new zd(this.C.getItemInHand(I(var1)));
   }

   @Override
   public void Z(M3 var1, Pg var2) {
      this.C.setItemInHand(I(var1), zd.U(var2));
   }

   @Override
   public Pg j(Zu var1) {
      return new zd(this.C.getItemBySlot(i(var1)));
   }

   @Override
   public void u(Zu var1, Pg var2) {
      this.C.setItemSlot(i(var1), zd.U(var2));
   }

   @Override
   public Pg N() {
      return new zd(this.C.getUseItem());
   }

   @Override
   public boolean w() {
      return this.C.isUsingItem();
   }

   @Override
   public M3 Z() {
      return (M3)D.R(new Object[]{this.C.getUsedItemHand()});
   }

   @Override
   public int N() {
      return this.C.getUseItemRemainingTicks();
   }

   @Override
   public int r() {
      return this.C.getTicksUsingItem();
   }

   @Override
   public void U(M3 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/tj.b J
      // 03: ldc2_w 133111983200870
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 5355188405463914010
      // 0b: lload 2
      // 0c: invokedynamic ã (JJ)I bsm=a/tj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/tj.C Lnet/minecraft/world/entity/LivingEntity;
      // 15: aload 1
      // 16: invokestatic a/tj.I (La/M3;)Lnet/minecraft/world/InteractionHand;
      // 19: invokevirtual net/minecraft/world/entity/LivingEntity.startUsingItem (Lnet/minecraft/world/InteractionHand;)V
      // 1c: istore 4
      // 1e: aload 0
      // 1f: getfield a/tj.C Lnet/minecraft/world/entity/LivingEntity;
      // 22: checkcast net/minecraft/world/entity/LivingEntity
      // 25: astore 5
      // 27: aload 5
      // 29: bipush 1
      // 2a: bipush 1
      // 2b: iload 4
      // 2d: ifeq 58
      // 30: invokevirtual net/minecraft/world/entity/LivingEntity.setLivingEntityFlag (IZ)V
      // 33: aload 5
      // 35: bipush 2
      // 36: aload 1
      // 37: getstatic a/M3.x La/M3;
      // 3a: if_acmpne 5b
      // 3d: goto 4a
      // 40: ldc2_w 5355284135614492704
      // 43: lload 2
      // 44: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/tj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: bipush 1
      // 4b: goto 58
      // 4e: ldc2_w 5355284135614492704
      // 51: lload 2
      // 52: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/tj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: goto 5c
      // 5b: bipush 0
      // 5c: invokevirtual net/minecraft/world/entity/LivingEntity.setLivingEntityFlag (IZ)V
      // 5f: return
      // try (17 -> 28): 29 a/Pl
      // try (22 -> 34): 35 a/Pl
   }

   @Override
   public void Z() {
      this.C.stopUsingItem();
      LivingEntity var1 = this.C;
      var1.setLivingEntityFlag(1, false);
      var1.setLivingEntityFlag(2, false);
   }

   @Override
   public boolean u() {
      return this.C.isBlocking();
   }

   @Override
   public Pg r() {
      return new zd(this.C.getActiveItem());
   }

   @Override
   public boolean F(CNH var1) {
      return this.C.isHolding(CuZ.g(var1));
   }

   @Override
   public int s() {
      return this.C.attackStrengthTicker;
   }

   @Override
   public double y(CNv var1) {
      return this.C.getAttributeValue(Qd.T(var1));
   }

   @Override
   public double O(CNv var1) {
      return this.C.getAttributeBaseValue(Qd.T(var1));
   }

   @Override
   public @Nullable rE Q(CN2 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/tj.b J
      // 03: ldc2_w 64620286555035
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -6652665822641530414
      // 0b: lload 2
      // 0c: invokedynamic ã (JJ)I bsm=a/tj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/tj.C Lnet/minecraft/world/entity/LivingEntity;
      // 15: aload 1
      // 16: invokestatic a/q.n (La/CN2;)Lnet/minecraft/core/Holder;
      // 19: invokevirtual net/minecraft/world/entity/LivingEntity.getEffect (Lnet/minecraft/core/Holder;)Lnet/minecraft/world/effect/MobEffectInstance;
      // 1c: astore 5
      // 1e: istore 4
      // 20: aload 5
      // 22: iload 4
      // 24: ifne 47
      // 27: ifnonnull 45
      // 2a: goto 37
      // 2d: ldc2_w -6652791533519578659
      // 30: lload 2
      // 31: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/tj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: aconst_null
      // 38: goto 4a
      // 3b: ldc2_w -6652791533519578659
      // 3e: lload 2
      // 3f: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/tj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: aload 5
      // 47: invokestatic a/q.f (Lnet/minecraft/world/effect/MobEffectInstance;)La/rE;
      // 4a: areturn
      // try (14 -> 18): 19 a/Pl
      // try (17 -> 25): 25 a/Pl
   }

   @Override
   public boolean A(CN2 var1) {
      return this.C.hasEffect(q.n(var1));
   }

   @Override
   public Collection<rE> W() {
      long var1 = b ^ 29353243866296L;
      int var10000 = b<"ã">(7246028852024228036L, var1);
      Collection var4 = this.C.getActiveEffects();
      ArrayList var5 = new ArrayList(var4.size());
      int var3 = var10000;
      Iterator var6 = var4.iterator();

      while (true) {
         if (var6.hasNext()) {
            MobEffectInstance var7 = (MobEffectInstance)var6.next();

            try {
               var9 = var5;
               if (var3 == 0) {
                  break;
               }

               var5.add(q.f(var7));
               if (var3 != 0) {
                  continue;
               }
            } catch (Pl var8) {
               throw b<"ã">(var8, 7246196344375942910L, var1);
            }
         }

         var9 = var5;
         break;
      }

      return var9;
   }

   @Override
   public boolean Q(rE var1) {
      return this.C.addEffect(q.O(var1));
   }

   @Override
   public void V(CN2 var1) {
      this.C.removeEffect(q.n(var1));
   }

   @Override
   public int Y() {
      return this.C.getArmorValue();
   }

   @Override
   public boolean N() {
      return this.C.isBaby();
   }

   @Override
   public boolean D() {
      long var1 = b ^ 63284760926076L;
      int var10000 = b<"ã">(-4086115176233886976L, var1);
      LivingEntity var6 = this.C;
      int var3 = var10000;

      label71: {
         label50: {
            label59: {
               try {
                  var10 = var6;
                  if (var3 == 0) {
                     break label59;
                  }

                  if (var6 instanceof Creeper) {
                     break label71;
                  }
               } catch (Pl var9) {
                  throw b<"ã">(var9, -4086020426669572806L, var1);
               }

               var11 = this.C;
               if (var3 == 0) {
                  break label50;
               }

               var6 = this.C;
               var10 = var6;
            }

            try {
               if (!(var10 instanceof WitherBoss)) {
                  return false;
               }

               var11 = var6;
            } catch (Pl var8) {
               throw b<"ã">(var8, -4086020426669572806L, var1);
            }
         }

         WitherBoss var4 = (WitherBoss)var11;

         try {
            boolean var12 = var4.isPowered();
            if (var3 == 0) {
               return var12;
            }

            if (var12) {
               return true;
            }
         } catch (Pl var7) {
            throw b<"ã">(var7, -4086020426669572806L, var1);
         }

         return false;
      }

      Creeper var5 = (Creeper)var6;
      return var5.isPowered();
   }

   @Override
   public boolean Z() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/tj.b J
      // 03: ldc2_w 94976083455707
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 9145786143704982183
      // 0b: lload 1
      // 0c: invokedynamic ã (JJ)I bsm=a/tj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/tj.C Lnet/minecraft/world/entity/LivingEntity;
      // 15: astore 5
      // 17: istore 3
      // 18: aload 5
      // 1a: iload 3
      // 1b: ifeq 40
      // 1e: instanceof net/minecraft/world/entity/TamableAnimal
      // 21: ifeq 62
      // 24: goto 31
      // 27: ldc2_w 9145937821919872157
      // 2a: lload 1
      // 2b: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/tj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: athrow
      // 31: aload 5
      // 33: goto 40
      // 36: ldc2_w 9145937821919872157
      // 39: lload 1
      // 3a: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/tj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: checkcast net/minecraft/world/entity/TamableAnimal
      // 43: astore 4
      // 45: aload 4
      // 47: invokevirtual net/minecraft/world/entity/TamableAnimal.isTame ()Z
      // 4a: iload 3
      // 4b: ifeq 5f
      // 4e: ifeq 62
      // 51: goto 5e
      // 54: ldc2_w 9145937821919872157
      // 57: lload 1
      // 58: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/tj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: bipush 1
      // 5f: goto 63
      // 62: bipush 0
      // 63: ireturn
      // try (11 -> 16): 17 a/Pl
      // try (14 -> 22): 23 a/Pl
      // try (29 -> 34): 35 a/Pl
   }

   @Override
   public float n() {
      return this.C.getJumpPower();
   }

   @Override
   public void H() {
      this.C.jumpFromGround();
   }

   @Override
   public int l() {
      return this.C.noJumpDelay;
   }

   @Override
   public void Z(int var1) {
      this.C.noJumpDelay = var1;
   }

   @Override
   public float q() {
      return this.C.yBodyRot;
   }

   @Override
   public void O(float var1) {
      this.C.yBodyRot = var1;
   }

   @Override
   public float o() {
      return this.C.yBodyRotO;
   }

   @Override
   public void k(float var1) {
      this.C.yBodyRotO = var1;
   }

   @Override
   public void f(float var1) {
      this.C.setYHeadRot(var1);
   }

   @Override
   public void e(float var1) {
      this.C.yHeadRotO = var1;
   }

   @Override
   public @Nullable CEK H() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/tj.b J
      // 03: ldc2_w 100884254451170
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 8490782468073892254
      // 0b: lload 1
      // 0c: invokedynamic ã (JJ)I bsm=a/tj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/tj.C Lnet/minecraft/world/entity/LivingEntity;
      // 15: invokevirtual net/minecraft/world/entity/LivingEntity.getLastDamageSource ()Lnet/minecraft/world/damagesource/DamageSource;
      // 18: astore 4
      // 1a: istore 3
      // 1b: aload 4
      // 1d: iload 3
      // 1e: ifeq 41
      // 21: ifnonnull 3f
      // 24: goto 31
      // 27: ldc2_w 8490948155398492068
      // 2a: lload 1
      // 2b: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/tj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: athrow
      // 31: aconst_null
      // 32: goto 44
      // 35: ldc2_w 8490948155398492068
      // 38: lload 1
      // 39: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/tj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: aload 4
      // 41: invokestatic a/Av.n (Lnet/minecraft/world/damagesource/DamageSource;)La/CEK;
      // 44: areturn
      // try (12 -> 16): 17 a/Pl
      // try (15 -> 23): 23 a/Pl
   }

   @Override
   public @Nullable zr n() {
      return su.P(this.C.getLastHurtMob());
   }

   @Override
   public pl U() {
      return (pl)N.R(new Object[]{this.C.getMainArm()});
   }

   @Override
   public void C(M3 var1) {
      this.C.swing(I(var1));
   }

   @Override
   public void j(M3 var1) {
      this.C.swing(I(var1), false);
   }

   @Override
   public void z(CEs var1) {
      this.C.handleDamageEvent(this.C.damageSources().playerAttack(su.H(var1)));
   }

   @Override
   public boolean j() {
      return this.C.onClimbable();
   }

   @Override
   public boolean e() {
      return this.C.isSensitiveToWater();
   }

   @Override
   public float C() {
      return this.C.zza;
   }

   @Override
   public float R() {
      return this.C.xxa;
   }

   public static InteractionHand I(M3 var0) {
      return (InteractionHand)D.P(new Object[]{var0});
   }

   public static M3 J(InteractionHand var0) {
      return (M3)D.R(new Object[]{var0});
   }

   public static HumanoidArm k(pl var0) {
      return (HumanoidArm)N.P(new Object[]{var0});
   }

   public static pl g(HumanoidArm var0) {
      return (pl)N.R(new Object[]{var0});
   }

   public static EquipmentSlot i(Zu var0) {
      return (EquipmentSlot)P.P(new Object[]{var0});
   }

   static {
      long var11 = b ^ 61651228903830L;
      long var13 = var11 ^ 94422962089022L;
      bb();
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var11 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var0 = new long[2];
      int var4 = 0;
      String var5 = "\u0088\u008dÞz=Úó(òÆy\u0017\u001f¸ë\u0018";
      int var6 = "\u0088\u008dÞz=Úó(òÆy\u0017\u001f¸ë\u0018".length();
      byte var3 = 0;

      do {
         int var10001 = var3;
         var3 += 8;
         byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
         var10001 = var4++;
         long var8 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte[] var10 = var1.doFinal(
            new byte[]{
               (byte)(var8 >>> 56),
               (byte)(var8 >>> 48),
               (byte)(var8 >>> 40),
               (byte)(var8 >>> 32),
               (byte)(var8 >>> 24),
               (byte)(var8 >>> 16),
               (byte)(var8 >>> 8),
               (byte)var8
            }
         );
         long var10004 = (var10[0] & 255L) << 56
            | (var10[1] & 255L) << 48
            | (var10[2] & 255L) << 40
            | (var10[3] & 255L) << 32
            | (var10[4] & 255L) << 24
            | (var10[5] & 255L) << 16
            | (var10[6] & 255L) << 8
            | var10[7] & 255L;
         byte var16 = -1;
         var0[var10001] = var10004;
      } while (var3 < var6);

      B = (int)var0[0];
      L = (int)var0[1];
      D = new lI<>(var13, M3.class, InteractionHand.class);
      P = new lI<>(var13, Zu.class, EquipmentSlot.class);
      N = new lI<>(var13, pl.class, HumanoidArm.class);
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 22;
         case 1 -> 36;
         case 2 -> 58;
         case 3 -> 1;
         case 4 -> 34;
         case 5 -> 40;
         case 6 -> 21;
         case 7 -> 47;
         case 8 -> 26;
         case 9 -> 53;
         case 10 -> 24;
         case 11 -> 63;
         case 12 -> 10;
         case 13 -> 13;
         case 14 -> 16;
         case 15 -> 3;
         case 16 -> 45;
         case 17 -> 5;
         case 18 -> 17;
         case 19 -> 29;
         case 20 -> 38;
         case 21 -> 4;
         case 22 -> 27;
         case 23 -> 59;
         case 24 -> 6;
         case 25 -> 42;
         case 26 -> 11;
         case 27 -> 49;
         case 28 -> 35;
         case 29 -> 18;
         case 30 -> 25;
         case 31 -> 32;
         case 32 -> 23;
         case 33 -> 8;
         case 34 -> 37;
         case 35 -> 51;
         case 36 -> 12;
         case 37 -> 14;
         case 38 -> 46;
         case 39 -> 0;
         case 40 -> 28;
         case 41 -> 15;
         case 42 -> 31;
         case 43 -> 2;
         case 44 -> 60;
         case 45 -> 41;
         case 46 -> 54;
         case 47 -> 44;
         case 48 -> 50;
         case 49 -> 9;
         case 50 -> 56;
         case 51 -> 62;
         case 52 -> 7;
         case 53 -> 57;
         case 54 -> 52;
         case 55 -> 20;
         case 56 -> 48;
         case 57 -> 19;
         case 58 -> 55;
         case 59 -> 30;
         case 60 -> 61;
         case 61 -> 39;
         case 62 -> 43;
         default -> 33;
      };
      int[] var7 = new int[6];

      for (int var8 = 0; var8 < 6; var8++) {
         int var9 = 7 * (5 - var8);
         int var10 = (int)(var0 >>> var9 & 127L);
         var10 -= var6;
         if (var10 < 0) {
            var10 += 128;
         }

         var7[var8] = var10;
      }

      char[] var13 = ((String)var5).toCharArray();

      for (int var14 = 0; var14 < var13.length; var14++) {
         int var16 = var7[var14 % var7.length];
         if (var16 == 0) {
            break;
         }

         var13[var14] = (char)(var13[var14] ^ var16);
      }

      g[var4] = new String(var13);
      return var4;
   }

   private static void bb() {
      f[0] = "\u0005OgK";
      f[1] = int.class;
      g[1] = "java/lang/Integer";
      f[2] = "4\u000eba";
      f[3] = "\u001fb\u0013\t";
      f[4] = "/UM\r\u0011\u0002$Z\\Bp\f/QX\u0018";
      f[5] = "\u0002\u0006`\u007f?QYLg\u0005_(\u001fM9hoL\u0002Ne\u0005";
      f[6] = "\u001ab=YC\fA(:#\nu\u0007)dN\u0013\u0011\u001a*8#";
      f[7] = "(`./Td`d\u007fdh=\u0011&}k\b),`wo\u0006T+rmu\u0015imxi{h";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, tj.class.getClassLoader());
            f[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = d(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  f[var4] = new SimpleImmutableEntry<>(var13, var8);
                  return var13;
               }
            }
         }

         if (var12.getName().equals("java.lang.Object")) {
            StringBuffer var19 = new StringBuffer();
            var19.append("NoSuchFieldException in ").append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
            throw new RuntimeException(var19.toString());
         }

         var12 = var12.getSuperclass();
         if (var12 == null) {
            var12 = f(319944640277640L, 0L);
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
      label33:
      for (Method var8 : var0.getDeclaredMethods()) {
         if (var8.getName().equals(var1) && var8.getReturnType() == var2) {
            Class[] var9 = var8.getParameterTypes();
            if (var9.length == var3) {
               for (int var10 = 0; var10 < var3; var10++) {
                  if (var9[var10] != var4[var10]) {
                     continue label33;
                  }
               }

               return var8;
            }
         }
      }

      return null;
   }

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = d(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      int var11 = -1;
      int var12 = var9;

      do {
         var11++;
         var12++;
      } while ((var12 = var6.indexOf(8, var12)) > -1);

      int var13;
      Class[] var14 = new Class[var13 = var11 - 1];
      Class var15 = null;
      var12 = var9 + 1;

      for (int var16 = 0; var16 < var11; var16++) {
         int var17 = var6.indexOf(8, var12);
         var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = c(var23, var10, var15, var13, var14);
         if (var26 != null) {
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(319944640277640L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = d(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  f[var4] = new SimpleImmutableEntry<>(var19, var8);
                  return var19;
               }
            }
         }

         if (var23.getName().equals("java.lang.Object")) {
            StringBuffer var28 = new StringBuffer();
            var28.append("NoSuchMethodException in ").append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
            int var29 = 0;

            while (var29 < var13) {
               var28.append(var14[var29].getName());
               if (++var29 < var13) {
                  var28.append(", ");
               }
            }

            var28.append(')');
            throw new RuntimeException(var28.toString());
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(319944640277640L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 222 && var8 != 230 && var8 != 220 && var8 != 'U') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 164) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 227) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 222) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 230) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 220) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments(var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append(" : ")
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : " null "))
            .append(" : ")
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/tj" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
