package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.Entity.RemovalReason;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.projectile.ItemSupplier;
import org.jspecify.annotations.Nullable;

public class tf implements SI {
   private static final int p;
   private static final lI<ot, Pose> t;
   private static final lI<Lj, RemovalReason> I;
   private final Entity s;
   private static final long a = odd.eo(MethodHandles.lookup().lookupClass());
   private static final Object[] d = new Object[7];
   private static final String[] e = new String[7];

   tf(Entity var1) {
      this.s = var1;
   }

   public Entity m() {
      return this.s;
   }

   @Override
   public int P() {
      return this.s.id;
   }

   @Override
   public UUID i() {
      return this.s.getUUID();
   }

   @Override
   public CND c() {
      return C0g.s(this.s.getType());
   }

   @Override
   public il s() {
      return GL.q(this.s.level());
   }

   @Override
   public boolean Q(Hn var1) {
      return C0g.b(this.s.getClass(), var1);
   }

   @Override
   public Bd n() {
      return new CPv(this.s.getName());
   }

   @Override
   public Bd b() {
      return new CPv(this.s.getDisplayName());
   }

   @Override
   public String H() {
      return this.s.getScoreboardName();
   }

   @Override
   public boolean T() {
      return this.s.hasCustomName();
   }

   @Override
   public double v() {
      return this.s.getX();
   }

   @Override
   public double a() {
      return this.s.getY();
   }

   @Override
   public double I() {
      return this.s.getZ();
   }

   @Override
   public mz f() {
      return pi.x(this.s.position());
   }

   @Override
   public mz h(float var1) {
      return pi.x(this.s.getPosition(var1));
   }

   @Override
   public mz j() {
      return new mz(this.s.xo, this.s.yo, this.s.zo);
   }

   @Override
   public void O(double var1, double var3, double var5) {
      this.s.xo = var1;
      this.s.yo = var3;
      this.s.zo = var5;
   }

   @Override
   public mz X() {
      return pi.x(this.s.getPositionCodec().getBase());
   }

   @Override
   public void F(double var1, double var3, double var5) {
      this.s.setPos(var1, var3, var5);
   }

   @Override
   public void G(mz var1) {
      this.s.setPos(pi.m(var1));
   }

   @Override
   public wX b() {
      return pi.B(this.s.blockPosition());
   }

   @Override
   public wX T() {
      return pi.B(this.s.getOnPos());
   }

   @Override
   public M M() {
      return pi.l(this.s.chunkPosition());
   }

   @Override
   public mz O() {
      return pi.x(this.s.getDeltaMovement());
   }

   @Override
   public void e(double var1, double var3, double var5) {
      this.s.setDeltaMovement(var1, var3, var5);
   }

   @Override
   public void J(mz var1) {
      this.s.setDeltaMovement(pi.m(var1));
   }

   @Override
   public void b(double var1, double var3, double var5) {
      this.s.push(var1, var3, var5);
   }

   @Override
   public void O(mz var1) {
      this.s.move(MoverType.SELF, pi.m(var1));
   }

   @Override
   public void a(float var1, mz var2) {
      this.s.moveRelative(var1, pi.m(var2));
   }

   @Override
   public W5 r() {
      return pi.F(this.s.getBoundingBox());
   }

   @Override
   public float m() {
      return this.s.getBbWidth();
   }

   @Override
   public float T() {
      return this.s.getBbHeight();
   }

   @Override
   public AP W(ot var1) {
      return C0g.t(this.s.getDimensions(U(new Object[]{var1})));
   }

   @Override
   public ot b() {
      return (ot)t.R(new Object[]{this.s.getPose()});
   }

   @Override
   public mz M() {
      return pi.x(this.s.getEyePosition());
   }

   @Override
   public mz w(float var1) {
      return pi.x(this.s.getEyePosition(var1));
   }

   @Override
   public double F() {
      return this.s.getEyeY();
   }

   @Override
   public float e() {
      return this.s.getEyeHeight();
   }

   @Override
   public float e(ot var1) {
      return this.s.getEyeHeight(U(new Object[]{var1}));
   }

   @Override
   public float a() {
      return this.s.getYRot();
   }

   @Override
   public void a(float var1) {
      this.s.setYRot(var1);
   }

   @Override
   public float J() {
      return this.s.getXRot();
   }

   @Override
   public void C(float var1) {
      this.s.setXRot(var1);
   }

   @Override
   public float F() {
      return this.s.yRotO;
   }

   @Override
   public void x(float var1) {
      this.s.yRotO = var1;
   }

   @Override
   public float L() {
      return this.s.xRotO;
   }

   @Override
   public void T(float var1) {
      this.s.xRotO = var1;
   }

   @Override
   public float T(float var1) {
      return this.s.getViewYRot(var1);
   }

   @Override
   public float G(float var1) {
      return this.s.getViewXRot(var1);
   }

   @Override
   public float D() {
      return this.s.getYHeadRot();
   }

   @Override
   public mz n() {
      return pi.x(this.s.getLookAngle());
   }

   @Override
   public iq g() {
      return pi.S(this.s.getDirection());
   }

   @Override
   public boolean S() {
      return this.s.onGround();
   }

   @Override
   public boolean k() {
      return this.s.horizontalCollision;
   }

   @Override
   public double m() {
      return this.s.fallDistance;
   }

   @Override
   public void D(double var1) {
      this.s.fallDistance = var1;
   }

   @Override
   public int I() {
      return this.s.tickCount;
   }

   @Override
   public boolean y() {
      return this.s.isAlive();
   }

   @Override
   public boolean z() {
      return this.s.isRemoved();
   }

   @Override
   public void b(Lj var1) {
      this.s.remove((RemovalReason)I.P(new Object[]{var1}));
   }

   @Override
   public boolean n() {
      return this.s.isSpectator();
   }

   @Override
   public boolean p() {
      return this.s.isInvisible();
   }

   @Override
   public boolean c() {
      return this.s.getSharedFlag(5);
   }

   @Override
   public boolean d() {
      return this.s.isNoGravity();
   }

   @Override
   public boolean Y() {
      return this.s.noPhysics;
   }

   @Override
   public void o(boolean var1) {
      this.s.noPhysics = var1;
   }

   @Override
   public boolean t() {
      return this.s.isInWall();
   }

   @Override
   public boolean s() {
      return this.s.isOnFire();
   }

   @Override
   public boolean P() {
      return this.s.isInWater();
   }

   @Override
   public boolean i() {
      return this.s.isInLava();
   }

   @Override
   public boolean R() {
      return this.s.isUnderWater();
   }

   @Override
   public boolean M() {
      return this.s.isInWaterOrRain();
   }

   @Override
   public boolean Q() {
      return this.s.isCrouching();
   }

   @Override
   public boolean J() {
      return this.s.isShiftKeyDown();
   }

   @Override
   public void W(boolean var1) {
      this.s.setShiftKeyDown(var1);
   }

   @Override
   public boolean F() {
      return this.s.isSprinting();
   }

   @Override
   public void N(boolean var1) {
      this.s.setSprinting(var1);
   }

   @Override
   public boolean V() {
      return this.s.isVisuallySwimming();
   }

   @Override
   public boolean B() {
      return this.s.isVisuallyCrawling();
   }

   @Override
   public boolean x() {
      return this.s.isPassenger();
   }

   @Override
   public @Nullable SI h() {
      return su.f(this.s.getVehicle());
   }

   @Override
   public boolean T(SI var1) {
      return this.s.isPassengerOfSameVehicle(su.b(var1));
   }

   @Override
   public boolean G() {
      return this.s.isPickable();
   }

   @Override
   public float B() {
      return this.s.getPickRadius();
   }

   @Override
   public boolean m() {
      return this.s.canBeHitByProjectile();
   }

   @Override
   public float V(SI var1) {
      return this.s.distanceTo(su.b(var1));
   }

   @Override
   public double i(SI var1) {
      return this.s.distanceToSqr(su.b(var1));
   }

   @Override
   public double r(mz var1) {
      return this.s.distanceToSqr(var1.l, var1.W, var1.T);
   }

   @Override
   public float j() {
      return this.s.maxUpStep();
   }

   @Override
   public int g() {
      return this.s.getAirSupply();
   }

   @Override
   public boolean g() {
      return this.s.isInvulnerable();
   }

   @Override
   public Pg B() {
      return new zd(this.s.getWeaponItem());
   }

   @Override
   public Pg M() {
      long var1 = a ^ 67449634680923L;
      int var10000 = a<"ä">(-7509008636159818271L, var1);
      Entity var5 = this.s;
      int var3 = var10000;

      label50: {
         label51: {
            label47: {
               try {
                  var9 = var5;
                  if (var3 != 0) {
                     break label47;
                  }

                  if (var5 instanceof ItemEntity) {
                     break label50;
                  }
               } catch (Pl var7) {
                  throw a<"ä">(var7, -7509094176835940164L, var1);
               }

               var10 = this.s;
               if (var3 != 0) {
                  break label51;
               }

               var5 = this.s;
               var9 = var5;
            }

            try {
               if (var9 instanceof ItemSupplier) {
                  var10 = var5;
                  break label51;
               }
            } catch (Pl var6) {
               throw a<"ä">(var6, -7509094176835940164L, var1);
            }

            return Pg.q;
         }

         ItemSupplier var8 = (ItemSupplier)var10;
         return new zd(var8.getItem());
      }

      ItemEntity var4 = (ItemEntity)var5;
      return new zd(var4.getItem());
   }

   @Override
   public String toString() {
      return this.s.toString();
   }

   static Pose U(Object[] var0) {
      ot var1 = (ot)var0[0];
      return (Pose)t.P(new Object[]{var1});
   }

   public static Lj n(RemovalReason var0) {
      return (Lj)I.R(new Object[]{var0});
   }

   public static RemovalReason y(Lj var0) {
      return (RemovalReason)I.P(new Object[]{var0});
   }

   static {
      long var7 = a ^ 4011031547156L;
      long var9 = var7 ^ 29949187743514L;
      ab();
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var7 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var7 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 7986872987045066706L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)(var4 >>> 56),
            (byte)(var4 >>> 48),
            (byte)(var4 >>> 40),
            (byte)(var4 >>> 32),
            (byte)(var4 >>> 24),
            (byte)(var4 >>> 16),
            (byte)(var4 >>> 8),
            (byte)var4
         }
      );
      long var11 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var10001 = -1;
      long var0 = var11;
      p = (int)var0;
      t = new lI<>(var9, ot.class, Pose.class);
      I = new lI<>(var9, Lj.class, RemovalReason.class);
   }

   private static Pl b(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (e[var4] != null) {
         return var4;
      }

      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 38;
         case 1 -> 43;
         case 2 -> 32;
         case 3 -> 30;
         case 4 -> 12;
         case 5 -> 13;
         case 6 -> 4;
         case 7 -> 57;
         case 8 -> 26;
         case 9 -> 6;
         case 10 -> 54;
         case 11 -> 5;
         case 12 -> 51;
         case 13 -> 41;
         case 14 -> 33;
         case 15 -> 47;
         case 16 -> 36;
         case 17 -> 22;
         case 18 -> 62;
         case 19 -> 9;
         case 20 -> 21;
         case 21 -> 29;
         case 22 -> 48;
         case 23 -> 53;
         case 24 -> 8;
         case 25 -> 20;
         case 26 -> 31;
         case 27 -> 56;
         case 28 -> 46;
         case 29 -> 23;
         case 30 -> 50;
         case 31 -> 55;
         case 32 -> 18;
         case 33 -> 28;
         case 34 -> 17;
         case 35 -> 2;
         case 36 -> 63;
         case 37 -> 45;
         case 38 -> 0;
         case 39 -> 37;
         case 40 -> 35;
         case 41 -> 3;
         case 42 -> 25;
         case 43 -> 49;
         case 44 -> 27;
         case 45 -> 15;
         case 46 -> 58;
         case 47 -> 61;
         case 48 -> 14;
         case 49 -> 1;
         case 50 -> 19;
         case 51 -> 16;
         case 52 -> 24;
         case 53 -> 11;
         case 54 -> 7;
         case 55 -> 52;
         case 56 -> 10;
         case 57 -> 44;
         case 58 -> 59;
         case 59 -> 39;
         case 60 -> 34;
         case 61 -> 60;
         case 62 -> 40;
         default -> 42;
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

      e[var4] = new String(var13);
      return var4;
   }

   private static void ab() {
      d[0] = "\u0011_d\u007f";
      d[1] = "\u001aT,b";
      d[2] = "($<)";
      d[3] = int.class;
      e[3] = "java/lang/Integer";
      d[4] = "$>L\\\u001aI/1]\u0013{G$:YI";
      d[5] = "=CGA\u0019&;HL9\u0002A-]GX\u0005 8\u0016O9\u0013;;FGX\u0006p3'";
      d[6] = "q\"6@etre4E\u001a`K!3^j 4d?\u0016a\u0010";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4], false, tf.class.getClassLoader());
            d[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = b(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = e[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            d[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  d[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(334290956858328L, 0L);
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = b(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = e[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = a(var23, var10, var15, var13, var14);
         if (var26 != null) {
            d[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(334290956858328L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = b(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  d[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(334290956858328L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 214 && var8 != 'C' && var8 != 230 && var8 != 255) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 226) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 228) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 214) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'C') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 230) {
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

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/tf" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
