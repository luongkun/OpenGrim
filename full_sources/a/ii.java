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
import java.util.List;
import java.util.AbstractMap.SimpleImmutableEntry;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.SupportType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;

public class ii implements i9 {
   private static final lI<NN, Mirror> I;
   private static final lI<_J, Rotation> W;
   private static final lI<V1, SupportType> w;
   private final BlockState G;
   private final int Y;
   private final CNM r;
   private volatile List<R7<?>> i;
   private static final long a = odd.Rn(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[8];
   private static final String[] c = new String[8];

   ii(BlockState var1, int var2) {
      this.G = var1;
      this.Y = var2;
      this.r = JN.s(var1.getBlock());
   }

   public BlockState d() {
      return this.G;
   }

   @Override
   public int x() {
      return this.Y;
   }

   @Override
   public CNM O() {
      return this.r;
   }

   @Override
   public boolean O(CNM var1) {
      try {
         if (this.r == var1) {
            return true;
         }
      } catch (Pl var2) {
         throw a(var2);
      }

      return false;
   }

   @Override
   public boolean p(CNu var1) {
      return this.G.is(TagKey.create(Registries.BLOCK, sU.X(var1.O())));
   }

   @Override
   public boolean B(CPl var1) {
      return JN.G(this.G.getBlock(), var1);
   }

   @Override
   public <T extends Comparable<T>> T I(R7<T> var1) {
      return (T)C0V.e(this.G.getValue(C0V.P(var1)));
   }

   @Override
   public boolean M(R7<?> var1) {
      return this.G.hasProperty(C0V.P(var1));
   }

   @Override
   public List<R7<?>> e() {
      long var1 = a ^ 41715070255959L;
      int var10000 = a<"Ñ">(-7287736936057244767L, var1);
      List var4 = this.i;
      int var3 = var10000;

      try {
         if (var3 == 0) {
            return var4;
         }

         if (var4 != null) {
            return var4;
         }
      } catch (Pl var9) {
         throw a<"Ñ">(var9, -7287922974006865178L, var1);
      }

      ArrayList var5 = new ArrayList();

      label35: {
         for (Property var7 : this.G.getProperties()) {
            try {
               var5.add(C0V.s(var7));
               if (var3 == 0) {
                  break label35;
               }

               if (var3 == 0) {
                  break;
               }
            } catch (Pl var8) {
               throw a<"Ñ">(var8, -7287922974006865178L, var1);
            }
         }

         var4 = List.copyOf(var5);
      }

      this.i = var4;
      return var4;
   }

   @Override
   public <T extends Comparable<T>> i9 y(R7<T> var1, T var2) {
      Property var3 = C0V.P(var1);
      return FJ.I((BlockState)this.G.setValue(var3, C0V.r(var2)));
   }

   @Override
   public i9 n(R7<?> var1) {
      return FJ.I((BlockState)this.G.cycle(C0V.P(var1)));
   }

   @Override
   public boolean m() {
      return this.G.isAir();
   }

   @Override
   public boolean h() {
      return this.G.canBeReplaced();
   }

   @Override
   public boolean E() {
      return this.G.isSolid();
   }

   @Override
   public boolean Y() {
      return this.G.isSolidRender();
   }

   @Override
   public boolean K() {
      return this.G.blocksMotion();
   }

   @Override
   public boolean v() {
      return this.G.hasBlockEntity();
   }

   @Override
   public boolean z(CNZ var1) {
      return C03.Y(var1).isValid(this.G);
   }

   @Override
   public boolean e() {
      return this.G.requiresCorrectToolForDrops();
   }

   @Override
   public int Z() {
      return this.G.getLightEmission();
   }

   @Override
   public boolean d() {
      return FallingBlock.isFree(this.G);
   }

   @Override
   public boolean V() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/ii.a J
      // 03: ldc2_w 69050086053322
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -8340144370313829060
      // 0b: lload 1
      // 0c: invokedynamic Ñ (JJ)I bsm=a/ii.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/ii.G Lnet/minecraft/world/level/block/state/BlockState;
      // 15: invokevirtual net/minecraft/world/level/block/state/BlockState.getBlock ()Lnet/minecraft/world/level/block/Block;
      // 18: astore 5
      // 1a: istore 3
      // 1b: aload 5
      // 1d: iload 3
      // 1e: ifeq 43
      // 21: instanceof net/minecraft/world/level/block/CropBlock
      // 24: ifeq 69
      // 27: goto 34
      // 2a: ldc2_w -8340381085728668549
      // 2d: lload 1
      // 2e: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/ii.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: athrow
      // 34: aload 5
      // 36: goto 43
      // 39: ldc2_w -8340381085728668549
      // 3c: lload 1
      // 3d: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/ii.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: checkcast net/minecraft/world/level/block/CropBlock
      // 46: astore 4
      // 48: aload 4
      // 4a: aload 0
      // 4b: getfield a/ii.G Lnet/minecraft/world/level/block/state/BlockState;
      // 4e: invokevirtual net/minecraft/world/level/block/CropBlock.isMaxAge (Lnet/minecraft/world/level/block/state/BlockState;)Z
      // 51: iload 3
      // 52: ifeq 66
      // 55: ifeq 69
      // 58: goto 65
      // 5b: ldc2_w -8340381085728668549
      // 5e: lload 1
      // 5f: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/ii.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: bipush 1
      // 66: goto 6a
      // 69: bipush 0
      // 6a: ireturn
      // try (12 -> 17): 18 a/Pl
      // try (15 -> 23): 24 a/Pl
      // try (30 -> 37): 38 a/Pl
   }

   @Override
   public boolean P() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/ii.a J
      // 03: ldc2_w 90693633611774
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -3569715305234869889
      // 0b: lload 1
      // 0c: invokedynamic Ñ (JJ)I bsm=a/ii.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/ii.G Lnet/minecraft/world/level/block/state/BlockState;
      // 15: invokevirtual net/minecraft/world/level/block/state/BlockState.getBlock ()Lnet/minecraft/world/level/block/Block;
      // 18: astore 5
      // 1a: istore 3
      // 1b: aload 5
      // 1d: iload 3
      // 1e: ifne 43
      // 21: instanceof net/minecraft/world/level/block/DoorBlock
      // 24: ifeq 68
      // 27: goto 34
      // 2a: ldc2_w -3569824913008572849
      // 2d: lload 1
      // 2e: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/ii.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: athrow
      // 34: aload 5
      // 36: goto 43
      // 39: ldc2_w -3569824913008572849
      // 3c: lload 1
      // 3d: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/ii.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: checkcast net/minecraft/world/level/block/DoorBlock
      // 46: astore 4
      // 48: aload 4
      // 4a: invokevirtual net/minecraft/world/level/block/DoorBlock.type ()Lnet/minecraft/world/level/block/state/properties/BlockSetType;
      // 4d: invokevirtual net/minecraft/world/level/block/state/properties/BlockSetType.canOpenByHand ()Z
      // 50: iload 3
      // 51: ifne 65
      // 54: ifeq 68
      // 57: goto 64
      // 5a: ldc2_w -3569824913008572849
      // 5d: lload 1
      // 5e: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/ii.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: bipush 1
      // 65: goto 69
      // 68: bipush 0
      // 69: ireturn
      // try (12 -> 17): 18 a/Pl
      // try (15 -> 23): 24 a/Pl
      // try (30 -> 36): 37 a/Pl
   }

   @Override
   public n4 p() {
      return Ro.G(this.G.getFluidState());
   }

   @Override
   public Kr c(bf var1, wX var2) {
      return new RI(this.G.getCollisionShape(z8.F(var1), pi.u(var2)));
   }

   @Override
   public Kr B(bf var1, wX var2, nC var3) {
      return new RI(this.G.getCollisionShape(z8.F(var1), pi.u(var2), Rz.c(var3)));
   }

   @Override
   public Kr e(bf var1, wX var2) {
      return new RI(this.G.getShape(z8.F(var1), pi.u(var2)));
   }

   @Override
   public Kr n(bf var1, wX var2, nC var3) {
      return new RI(this.G.getShape(z8.F(var1), pi.u(var2), Rz.c(var3)));
   }

   @Override
   public boolean R(bf var1, wX var2) {
      return this.G.isCollisionShapeFullBlock(z8.F(var1), pi.u(var2));
   }

   @Override
   public boolean J(bf var1, wX var2, iq var3, V1 var4) {
      return this.G.isFaceSturdy(z8.F(var1), pi.u(var2), pi.D(var3), (SupportType)w.P(new Object[]{var4}));
   }

   @Override
   public boolean h(bf var1, wX var2, SI var3, iq var4) {
      return this.G.entityCanStandOnFace(z8.F(var1), pi.u(var2), su.b(var3), pi.D(var4));
   }

   @Override
   public boolean j(bf var1, wX var2) {
      return this.G.isRedstoneConductor(z8.F(var1), pi.u(var2));
   }

   @Override
   public float O(bf var1, wX var2) {
      return this.G.getDestroySpeed(z8.F(var1), pi.u(var2));
   }

   @Override
   public boolean f(bf var1, wX var2) {
      return this.G.canSurvive(z8.g(var1), pi.u(var2));
   }

   @Override
   public boolean H(iq var1, i9 var2) {
      return Block.shouldRenderFace(this.G, FJ.K(var2), pi.D(var1));
   }

   @Override
   public i9 e(NN var1) {
      return FJ.I(this.G.mirror((Mirror)I.P(new Object[]{var1})));
   }

   @Override
   public i9 X(_J var1) {
      return FJ.I(this.G.rotate((Rotation)W.P(new Object[]{var1})));
   }

   @Override
   public String toString() {
      return this.G.toString();
   }

   static {
      long var0 = a ^ 68682964818097L;
      long var2 = var0 ^ 116251297871013L;
      a();
      I = new lI<>(var2, NN.class, Mirror.class);
      W = new lI<>(var2, _J.class, Rotation.class);
      w = new lI<>(var2, V1.class, SupportType.class);
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      }

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 9;
         case 1 -> 13;
         case 2 -> 11;
         case 3 -> 49;
         case 4 -> 58;
         case 5 -> 22;
         case 6 -> 23;
         case 7 -> 4;
         case 8 -> 17;
         case 9 -> 52;
         case 10 -> 51;
         case 11 -> 63;
         case 12 -> 60;
         case 13 -> 25;
         case 14 -> 31;
         case 15 -> 46;
         case 16 -> 2;
         case 17 -> 56;
         case 18 -> 6;
         case 19 -> 54;
         case 20 -> 57;
         case 21 -> 0;
         case 22 -> 26;
         case 23 -> 36;
         case 24 -> 33;
         case 25 -> 5;
         case 26 -> 29;
         case 27 -> 28;
         case 28 -> 48;
         case 29 -> 47;
         case 30 -> 53;
         case 31 -> 37;
         case 32 -> 8;
         case 33 -> 62;
         case 34 -> 50;
         case 35 -> 42;
         case 36 -> 43;
         case 37 -> 35;
         case 38 -> 14;
         case 39 -> 41;
         case 40 -> 10;
         case 41 -> 1;
         case 42 -> 21;
         case 43 -> 44;
         case 44 -> 3;
         case 45 -> 45;
         case 46 -> 7;
         case 47 -> 34;
         case 48 -> 32;
         case 49 -> 20;
         case 50 -> 16;
         case 51 -> 61;
         case 52 -> 30;
         case 53 -> 38;
         case 54 -> 15;
         case 55 -> 18;
         case 56 -> 40;
         case 57 -> 24;
         case 58 -> 12;
         case 59 -> 59;
         case 60 -> 27;
         case 61 -> 39;
         case 62 -> 55;
         default -> 19;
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

      c[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      b[0] = "$?\u001d[";
      b[1] = "YG\u001fP";
      b[2] = "\u001e\u0016\u001f7";
      b[3] = int.class;
      c[3] = "java/lang/Integer";
      b[4] = "YIs\u0002\u0001\u001aRFbM`\u0014YMf\u0017";
      b[5] = "'{8WFq|f77\u0012\u0016`iaZ\u0010|\u007fhg7\u0006gzum]\u0019f|\u0018";
      b[6] = "(\u0012EU'\u0017i@\u000eJG(\u0011JB\u000b-J\u007f\u001a@R.q";
      b[7] = "Wl\\ap\u000b\u0016>\u0017~\u0010\u001dn4[?zV\u0000dYfym";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, ii.class.getClassLoader());
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            b[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  b[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(333798290536245L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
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
            b[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(333798290536245L, 0L);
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
                  b[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(333798290536245L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 202 && var8 != 229 && var8 != 222 && var8 != 'R') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 249) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 209) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 202) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 229) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 222) {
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
         throw new RuntimeException("a/ii" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
