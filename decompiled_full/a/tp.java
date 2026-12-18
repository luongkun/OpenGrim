package a;

import com.mojang.authlib.GameProfile;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;
import net.minecraft.world.entity.player.Player;
import org.jspecify.annotations.Nullable;

public class tp extends tj implements CEs {
   private final Player Y;
   private static final long c = odd.No(MethodHandles.lookup().lookupClass());
   private static final Object[] h = new Object[7];
   private static final String[] i = new String[7];

   tp(Player var1) {
      super(var1);
      this.Y = var1;
   }

   public Player Q() {
      return this.Y;
   }

   @Override
   public RR K() {
      return G(this.Y.getGameProfile());
   }

   @Override
   public CJT j() {
      return new WG(this.Y.getInventory());
   }

   @Override
   public Ec j() {
      return new D1(this.Y.getAbilities());
   }

   @Override
   public nJ F() {
      return new Qb(this.Y.getCooldowns());
   }

   @Override
   public KR H() {
      return new lj(this.Y.containerMenu);
   }

   @Override
   public KR h() {
      return new lj(this.Y.inventoryMenu);
   }

   @Override
   public double O() {
      return this.Y.blockInteractionRange();
   }

   @Override
   public double k() {
      return this.Y.entityInteractionRange();
   }

   @Override
   public float g(float var1) {
      return this.Y.getAttackStrengthScale(var1);
   }

   @Override
   public float x() {
      return this.Y.getCurrentItemAttackStrengthDelay();
   }

   @Override
   public boolean P(Pg var1, int var2) {
      return this.Y.cannotAttackWithItem(zd.U(var1), var2);
   }

   @Override
   public boolean r() {
      return this.Y.hasInfiniteMaterials();
   }

   @Override
   public boolean h() {
      return this.Y.isCreative();
   }

   @Override
   public @Nullable ff a() {
      return (ff)su.f(this.Y.fishing);
   }

   @Override
   public int c() {
      return this.Y.getFoodData().getFoodLevel();
   }

   @Override
   public boolean L() {
      return this.Y.getFoodData().needsFood();
   }

   @Override
   public boolean I() {
      return this.Y.getFoodData().hasEnoughFood();
   }

   @Override
   public boolean A() {
      return this.Y.isMobilityRestricted();
   }

   @Override
   public Pg k(Pg var1) {
      return new zd(this.Y.getProjectile(zd.U(var1)));
   }

   @Override
   public boolean O(CEs var1) {
      return this.Y.canHarmPlayer(su.H(var1));
   }

   @Override
   public boolean C() {
      return this.Y.tryToStartFallFlying();
   }

   @Override
   public void s() {
      this.Y.stopFallFlying();
   }

   @Override
   public void X(int var1, float var2, Pg var3) {
      this.Y.startAutoSpinAttack(var1, var2, zd.U(var3));
   }

   @Override
   public mz U(float param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/tp.c J
      // 03: ldc2_w 82572064479298
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 5878486087110551613
      // 0b: lload 2
      // 0c: invokedynamic è (JJ)I bsm=a/tp.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/tp.Y Lnet/minecraft/world/entity/player/Player;
      // 15: astore 6
      // 17: istore 4
      // 19: aload 6
      // 1b: iload 4
      // 1d: ifne 42
      // 20: instanceof net/minecraft/client/player/AbstractClientPlayer
      // 23: ifeq 4c
      // 26: goto 33
      // 29: ldc2_w 5878444040874972704
      // 2c: lload 2
      // 2d: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/tp.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: aload 6
      // 35: goto 42
      // 38: ldc2_w 5878444040874972704
      // 3b: lload 2
      // 3c: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/tp.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: checkcast net/minecraft/client/player/AbstractClientPlayer
      // 45: astore 5
      // 47: iload 4
      // 49: ifeq 5c
      // 4c: aload 0
      // 4d: fload 1
      // 4e: invokevirtual a/tp.h (F)La/mz;
      // 51: areturn
      // 52: ldc2_w 5878444040874972704
      // 55: lload 2
      // 56: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/tp.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: aload 5
      // 5e: invokevirtual net/minecraft/client/player/AbstractClientPlayer.avatarState ()Lnet/minecraft/client/entity/ClientAvatarState;
      // 61: astore 6
      // 63: new a/mz
      // 66: dup
      // 67: aload 6
      // 69: fload 1
      // 6a: invokevirtual net/minecraft/client/entity/ClientAvatarState.getInterpolatedCloakX (F)D
      // 6d: aload 6
      // 6f: fload 1
      // 70: invokevirtual net/minecraft/client/entity/ClientAvatarState.getInterpolatedCloakY (F)D
      // 73: aload 6
      // 75: fload 1
      // 76: invokevirtual net/minecraft/client/entity/ClientAvatarState.getInterpolatedCloakZ (F)D
      // 79: invokespecial a/mz.<init> (DDD)V
      // 7c: areturn
      // try (11 -> 16): 17 a/Pl
      // try (14 -> 22): 23 a/Pl
      // try (29 -> 35): 35 a/Pl
   }

   public static RR G(GameProfile var0) {
      return new RR(var0.id(), var0.name());
   }

   static {
      cb();
   }

   private static Pl c(Pl var0) {
      return var0;
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      }

      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 16;
         case 1 -> 41;
         case 2 -> 44;
         case 3 -> 17;
         case 4 -> 55;
         case 5 -> 1;
         case 6 -> 26;
         case 7 -> 49;
         case 8 -> 33;
         case 9 -> 51;
         case 10 -> 47;
         case 11 -> 9;
         case 12 -> 25;
         case 13 -> 57;
         case 14 -> 45;
         case 15 -> 60;
         case 16 -> 12;
         case 17 -> 50;
         case 18 -> 13;
         case 19 -> 37;
         case 20 -> 53;
         case 21 -> 61;
         case 22 -> 58;
         case 23 -> 34;
         case 24 -> 29;
         case 25 -> 4;
         case 26 -> 62;
         case 27 -> 14;
         case 28 -> 11;
         case 29 -> 5;
         case 30 -> 15;
         case 31 -> 7;
         case 32 -> 39;
         case 33 -> 23;
         case 34 -> 52;
         case 35 -> 27;
         case 36 -> 54;
         case 37 -> 10;
         case 38 -> 28;
         case 39 -> 8;
         case 40 -> 43;
         case 41 -> 38;
         case 42 -> 3;
         case 43 -> 6;
         case 44 -> 36;
         case 45 -> 32;
         case 46 -> 30;
         case 47 -> 48;
         case 48 -> 21;
         case 49 -> 2;
         case 50 -> 22;
         case 51 -> 59;
         case 52 -> 24;
         case 53 -> 56;
         case 54 -> 35;
         case 55 -> 19;
         case 56 -> 0;
         case 57 -> 42;
         case 58 -> 46;
         case 59 -> 63;
         case 60 -> 31;
         case 61 -> 18;
         case 62 -> 40;
         default -> 20;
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

      i[var4] = new String(var13);
      return var4;
   }

   private static void cb() {
      h[0] = "S\u001c\u0013>";
      h[1] = "\u000f\u0007N_";
      h[2] = "&k\u0011\u0003";
      h[3] = int.class;
      i[3] = "java/lang/Integer";
      h[4] = "\u000f;byx%\u00044s6\u0019+\u000f?wl";
      h[5] = "\\b'>ZzQzdC\t\u0018\u0001j0;XzYf#:b!Sh!y\u0000y_{ C";
      h[6] = "HfL#:0\u0011,C%G|q.Z#;7\u001by\u0013~-\f";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, tp.class.getClassLoader());
            h[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = f(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            h[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  h[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(326145194181368L, 0L);
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = f(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = e(var23, var10, var15, var13, var14);
         if (var26 != null) {
            h[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(326145194181368L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = f(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  h[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(326145194181368L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 234 && var8 != 'u' && var8 != 'Z' && var8 != 'h') {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'Q') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 232) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 234) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'u') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Z') {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/tp" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
