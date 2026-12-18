package net.minecraft.core;

import a.P2;
import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import io.netty.buffer.ByteBuf;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.function.IntFunction;
import java.util.stream.Stream;
import net.minecraft.core.Direction.Axis;
import net.minecraft.core.Direction.AxisDirection;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ByIdMap;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.util.StringRepresentable;
import net.minecraft.util.Util;
import net.minecraft.util.ByIdMap.OutOfBoundsStrategy;
import net.minecraft.util.StringRepresentable.EnumCodec;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Contract;
import org.joml.Matrix4fc;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public enum Direction implements StringRepresentable {
   DOWN(0, 1, -1, "down", AxisDirection.NEGATIVE, Axis.Y, new Vec3i(0, -1, 0)),
   UP(1, 0, -1, "up", AxisDirection.POSITIVE, Axis.Y, new Vec3i(0, 1, 0)),
   NORTH(2, 3, 2, "north", AxisDirection.NEGATIVE, Axis.Z, new Vec3i(0, 0, -1)),
   SOUTH(3, 2, 0, "south", AxisDirection.POSITIVE, Axis.Z, new Vec3i(0, 0, 1)),
   WEST(4, 5, 1, "west", AxisDirection.NEGATIVE, Axis.X, new Vec3i(-1, 0, 0)),
   EAST(5, 4, 3, "east", AxisDirection.POSITIVE, Axis.X, new Vec3i(1, 0, 0));

   public static final EnumCodec<Direction> CODEC = StringRepresentable.fromEnum(Direction::values);
   public static final Codec<Direction> VERTICAL_CODEC = CODEC.validate(Direction::verifyVertical);
   public static final IntFunction<Direction> BY_ID = ByIdMap.continuous(Direction::get3DDataValue, values(), OutOfBoundsStrategy.WRAP);
   public static final StreamCodec<ByteBuf, Direction> STREAM_CODEC = ByteBufCodecs.idMapper(BY_ID, Direction::get3DDataValue);
   @Deprecated
   public static final Codec<Direction> LEGACY_ID_CODEC = Codec.BYTE.xmap(Direction::from3DDataValue, var0 -> (byte)var0.get3DDataValue());
   @Deprecated
   public static final Codec<Direction> LEGACY_ID_CODEC_2D = Codec.BYTE.xmap(Direction::from2DDataValue, var0 -> (byte)var0.get2DDataValue());
   private static final ImmutableList<Axis> YXZ_AXIS_ORDER = ImmutableList.of(Axis.Y, Axis.X, Axis.Z);
   private static final ImmutableList<Axis> YZX_AXIS_ORDER = ImmutableList.of(Axis.Y, Axis.Z, Axis.X);
   private final int data3d;
   private final int oppositeIndex;
   private final int data2d;
   private final String name;
   private final Axis axis;
   private final AxisDirection axisDirection;
   private final Vec3i normal;
   private final Vec3 normalVec3;
   private final Vector3fc normalVec3f;
   private static final Direction[] VALUES = values();
   private static final Direction[] BY_3D_DATA = Arrays.stream(VALUES).sorted(Comparator.comparingInt(var0 -> var0.data3d)).toArray(Direction[]::new);
   private static final Direction[] BY_2D_DATA = Arrays.stream(VALUES)
      .filter(var0 -> var0.getAxis().isHorizontal())
      .sorted(Comparator.comparingInt(var0 -> var0.data2d))
      .toArray(Direction[]::new);

   public String getName() {
      return this.name;
   }

   Direction(int var3, int var4, int var5, String var6, AxisDirection var7, Axis var8, Vec3i var9) {
      this.data3d = var3;
      this.data2d = var5;
      this.oppositeIndex = var4;
      this.name = var6;
      this.axis = var8;
      this.axisDirection = var7;
      this.normal = var9;
      this.normalVec3 = Vec3.atLowerCornerOf(var9);
      this.normalVec3f = new Vector3f(var9.getX(), var9.getY(), var9.getZ());
   }

   public static Direction get(AxisDirection var0, Axis var1) {
      for (Direction var5 : VALUES) {
         if (var5.getAxisDirection() == var0 && var5.getAxis() == var1) {
            return var5;
         }
      }

      throw new IllegalArgumentException("No such direction: " + var0 + " " + var1);
   }

   @Override
   public String toString() {
      return this.name;
   }

   public static Stream<Direction> stream() {
      return Stream.of(VALUES);
   }

   public Vector3f step() {
      return new Vector3f(this.normalVec3f);
   }

   public static Direction rotate(Matrix4fc var0, Direction var1) {
      Vector3f var2 = var0.transformDirection(var1.normalVec3f, new Vector3f());
      return getApproximateNearest(var2.x(), var2.y(), var2.z());
   }

   public static Direction getRandom(RandomSource var0) {
      return (Direction)Util.getRandom(VALUES, var0);
   }

   public String getSerializedName() {
      return this.name;
   }

   public Quaternionf getRotation() {
      return switch (this) {
         case DOWN -> new Quaternionf().rotationX((float) Math.PI);
         case UP -> new Quaternionf();
         case NORTH -> new Quaternionf().rotationXYZ((float) (Math.PI / 2), 0.0F, (float) Math.PI);
         case SOUTH -> new Quaternionf().rotationX((float) (Math.PI / 2));
         case WEST -> new Quaternionf().rotationXYZ((float) (Math.PI / 2), 0.0F, (float) (Math.PI / 2));
         case EAST -> new Quaternionf().rotationXYZ((float) (Math.PI / 2), 0.0F, (float) (-Math.PI / 2));
      };
   }

   public static Direction byName(String var0) {
      return (Direction)CODEC.byName(var0);
   }

   // $VF: Unable to simplify switch-on-enum, as the enum class was not able to be found.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public Direction getCounterClockWise(Axis var1) {
      return switch (var1.ordinal()) {
         case 0 -> this != WEST && this != EAST ? this.getCounterClockWiseX() : this;
         case 1 -> this != UP && this != DOWN ? this.getCounterClockWise() : this;
         case 2 -> this != NORTH && this != SOUTH ? this.getCounterClockWiseZ() : this;
         default -> throw new MatchException(null, null);
      };
   }

   public Direction getCounterClockWise() {
      return switch (this) {
         case NORTH -> WEST;
         case SOUTH -> EAST;
         case WEST -> SOUTH;
         case EAST -> NORTH;
         default -> throw new IllegalStateException("Unable to get CCW facing of " + this);
      };
   }

   public Direction getOpposite() {
      return from3DDataValue(this.oppositeIndex);
   }

   public Vec3i getUnitVec3i() {
      return this.normal;
   }

   public boolean isFacingAngle(float var1) {
      float var2 = var1 * (float) (Math.PI / 180.0);
      float var3 = -Mth.sin(var2);
      float var4 = Mth.cos(var2);
      return this.normal.getX() * var3 + this.normal.getZ() * var4 > 0.0F;
   }

   private Direction getCounterClockWiseX() {
      return switch (this) {
         case DOWN -> NORTH;
         case UP -> SOUTH;
         case NORTH -> UP;
         case SOUTH -> DOWN;
         default -> throw new IllegalStateException("Unable to get X-rotated facing of " + this);
      };
   }

   public int get3DDataValue() {
      return this.data3d;
   }

   public AxisDirection getAxisDirection() {
      return this.axisDirection;
   }

   // $VF: Unable to simplify switch-on-enum, as the enum class was not able to be found.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static Direction getFacingAxis(Entity var0, Axis var1) {
      return switch (var1.ordinal()) {
         case 0 -> {
            float var7 = 1.0F;
            Entity var6 = var0;
            yield EAST.isFacingAngle(P2.d(var6, var7)) ? EAST : WEST;
         }
         case 1 -> {
            float var5 = 1.0F;
            Entity var4 = var0;
            yield P2.Y(var4, var5) < 0.0F ? UP : DOWN;
         }
         case 2 -> {
            float var3 = 1.0F;
            Entity var2 = var0;
            yield SOUTH.isFacingAngle(P2.d(var2, var3)) ? SOUTH : NORTH;
         }
         default -> throw new MatchException(null, null);
      };
   }

   public static Direction getApproximateNearest(double var0, double var2, double var4) {
      return getApproximateNearest((float)var0, (float)var2, (float)var4);
   }

   public static Direction getApproximateNearest(Vec3 var0) {
      return getApproximateNearest(var0.x, var0.y, var0.z);
   }

   public static Direction getApproximateNearest(float var0, float var1, float var2) {
      if (var0 == 0.0F && var1 == 0.0F && var2 == 0.0F) {
         return NORTH;
      }

      float var3 = Math.abs(var1);
      float var4 = Math.abs(var2);
      float var5 = Math.abs(var0);
      if (var3 >= var4) {
         if (var3 >= var5) {
            if (var1 <= 0.0F) {
               return DOWN;
            }

            return UP;
         }
      } else if (var4 >= var5) {
         if (var2 <= 0.0F) {
            return NORTH;
         }

         return SOUTH;
      }

      return var0 <= 0.0F ? WEST : EAST;
   }

   public int get2DDataValue() {
      return this.data2d;
   }

   public Vec3 getUnitVec3() {
      return this.normalVec3;
   }

   public static ImmutableList<Axis> axisStepOrder(Vec3 var0) {
      return Math.abs(var0.x) < Math.abs(var0.z) ? YZX_AXIS_ORDER : YXZ_AXIS_ORDER;
   }

   public static Collection<Direction> allShuffled(RandomSource var0) {
      return Util.shuffledCopy(values(), var0);
   }

   private static Direction[] makeDirectionArray(Direction var0, Direction var1, Direction var2) {
      return new Direction[]{var0, var1, var2, var2.getOpposite(), var1.getOpposite(), var0.getOpposite()};
   }

   private Direction getClockWiseZ() {
      return switch (this) {
         case DOWN -> WEST;
         case UP -> EAST;
         default -> throw new IllegalStateException("Unable to get Z-rotated facing of " + this);
         case WEST -> UP;
         case EAST -> DOWN;
      };
   }

   private Direction getCounterClockWiseZ() {
      return switch (this) {
         case DOWN -> EAST;
         case UP -> WEST;
         default -> throw new IllegalStateException("Unable to get Z-rotated facing of " + this);
         case WEST -> DOWN;
         case EAST -> UP;
      };
   }

   public Vector3fc getUnitVec3f() {
      return this.normalVec3f;
   }

   private Direction getClockWiseX() {
      return switch (this) {
         case DOWN -> SOUTH;
         case UP -> NORTH;
         case NORTH -> DOWN;
         case SOUTH -> UP;
         default -> throw new IllegalStateException("Unable to get X-rotated facing of " + this);
      };
   }

   public static Direction from3DDataValue(int var0) {
      return BY_3D_DATA[Mth.abs(var0 % BY_3D_DATA.length)];
   }

   // $VF: Unable to simplify switch-on-enum, as the enum class was not able to be found.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public Direction getClockWise(Axis var1) {
      return switch (var1.ordinal()) {
         case 0 -> this != WEST && this != EAST ? this.getClockWiseX() : this;
         case 1 -> this != UP && this != DOWN ? this.getClockWise() : this;
         case 2 -> this != NORTH && this != SOUTH ? this.getClockWiseZ() : this;
         default -> throw new MatchException(null, null);
      };
   }

   public Direction getClockWise() {
      return switch (this) {
         case NORTH -> EAST;
         case SOUTH -> WEST;
         case WEST -> NORTH;
         case EAST -> SOUTH;
         default -> throw new IllegalStateException("Unable to get Y-rotated facing of " + this);
      };
   }

   private static DataResult<Direction> verifyVertical(Direction var0) {
      return var0.getAxis().isVertical() ? DataResult.success(var0) : DataResult.error(() -> "Expected a vertical direction");
   }

   public static Direction[] orderedByNearest(Entity var0) {
      float var21 = 1.0F;
      Entity var20 = var0;
      float var1 = P2.Y(var20, var21) * (float) (Math.PI / 180.0);
      float var19 = 1.0F;
      Entity var18 = var0;
      float var2 = -P2.d(var18, var19) * (float) (Math.PI / 180.0);
      float var3 = Mth.sin(var1);
      float var4 = Mth.cos(var1);
      float var5 = Mth.sin(var2);
      float var6 = Mth.cos(var2);
      boolean var7 = var5 > 0.0F;
      boolean var8 = var3 < 0.0F;
      boolean var9 = var6 > 0.0F;
      float var10 = var7 ? var5 : -var5;
      float var11 = var8 ? -var3 : var3;
      float var12 = var9 ? var6 : -var6;
      float var13 = var10 * var4;
      float var14 = var12 * var4;
      Direction var15 = var7 ? EAST : WEST;
      Direction var16 = var8 ? UP : DOWN;
      Direction var17 = var9 ? SOUTH : NORTH;
      if (var10 > var12) {
         if (var11 > var13) {
            return makeDirectionArray(var16, var15, var17);
         } else {
            return var14 > var11 ? makeDirectionArray(var15, var17, var16) : makeDirectionArray(var15, var16, var17);
         }
      } else if (var11 > var14) {
         return makeDirectionArray(var16, var17, var15);
      } else {
         return var13 > var11 ? makeDirectionArray(var17, var15, var16) : makeDirectionArray(var17, var16, var15);
      }
   }

   public static Direction from2DDataValue(int var0) {
      return BY_2D_DATA[Mth.abs(var0 % BY_2D_DATA.length)];
   }

   // $VF: Unable to simplify switch-on-enum, as the enum class was not able to be found.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static Direction fromAxisAndDirection(Axis var0, AxisDirection var1) {
      return switch (var0.ordinal()) {
         case 0 -> var1 == AxisDirection.POSITIVE ? EAST : WEST;
         case 1 -> var1 == AxisDirection.POSITIVE ? UP : DOWN;
         case 2 -> var1 == AxisDirection.POSITIVE ? SOUTH : NORTH;
         default -> throw new MatchException(null, null);
      };
   }

   public int getStepX() {
      return this.normal.getX();
   }

   public int getStepZ() {
      return this.normal.getZ();
   }

   public Axis getAxis() {
      return this.axis;
   }

   public int getStepY() {
      return this.normal.getY();
   }

   public static Direction fromYRot(double var0) {
      return from2DDataValue(Mth.floor(var0 / 90.0 + 0.5) & 3);
   }

   @Contract("_,_,_,!null->!null;_,_,_,_->_")
   public static Direction getNearest(int var0, int var1, int var2, Direction var3) {
      int var4 = Math.abs(var0);
      int var5 = Math.abs(var1);
      int var6 = Math.abs(var2);
      if (var4 > var6 && var4 > var5) {
         return var0 < 0 ? WEST : EAST;
      } else if (var6 > var4 && var6 > var5) {
         return var2 < 0 ? NORTH : SOUTH;
      } else if (var5 > var4 && var5 > var6) {
         return var1 < 0 ? DOWN : UP;
      } else {
         return var3;
      }
   }

   @Contract("_,!null->!null;_,_->_")
   public static Direction getNearest(Vec3i var0, Direction var1) {
      return getNearest(var0.getX(), var0.getY(), var0.getZ(), var1);
   }

   public static float getYRot(Direction var0) {
      return switch (var0) {
         case NORTH -> 180.0F;
         case SOUTH -> 0.0F;
         case WEST -> 90.0F;
         case EAST -> -90.0F;
         default -> throw new IllegalStateException("No y-Rot for vertical axis: " + var0);
      };
   }

   public float toYRot() {
      return (this.data2d & 3) * 90;
   }
}
