package a;

import com.google.common.collect.Collections2;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.common.ServerboundResourcePackPacket;
import net.minecraft.network.protocol.game.ServerboundAttackPacket;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.network.protocol.game.ServerboundMoveVehiclePacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Pos;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.PosRot;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.StatusOnly;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import org.jspecify.annotations.Nullable;

class Eg implements aa {
   private static final lI<QG, Action> S;
   private static final lI<CPs, net.minecraft.network.protocol.common.ServerboundResourcePackPacket.Action> Q;
   private static final long a = odd.Jo(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   @Override
   public boolean P() {
      try {
         if (V3.p.getConnection() != null) {
            return true;
         }
      } catch (IllegalStateException var1) {
         throw a(var1);
      }

      return false;
   }

   @Override
   public void q(dY var1) {
      long var2 = a ^ 115508302721593L;
      long var4 = var2 ^ 106779307886128L;
      i(new Object[]{var4}).send(FI.S(var1));
   }

   @Override
   public void u(Di var1) {
      FI.M(var1);
   }

   @Override
   public void b(String var1) {
      long var2 = a ^ 7453794493349L;
      long var4 = var2 ^ 16320224073644L;
      i(new Object[]{var4}).sendChat(var1);
   }

   @Override
   public void i(String var1) {
      long var2 = a ^ 132622161012787L;
      long var4 = var2 ^ 123755743845434L;
      i(new Object[]{var4}).sendCommand(var1);
   }

   @Override
   public void W(sa var1) {
      long var2 = a ^ 32086647710950L;
      long var4 = var2 ^ 23357656420591L;
      i(new Object[]{var4}).getConnection().disconnect(l6.O(var1));
   }

   @Override
   public @Nullable dH w(UUID var1) {
      long var2 = a ^ 103913160579340L;
      long var4 = var2 ^ 95187395898629L;
      PlayerInfo var6 = i(new Object[]{var4}).getPlayerInfo(var1);

      try {
         if (var6 == null) {
            return null;
         }
      } catch (IllegalStateException var7) {
         throw a<"j">(var7, 5348679979985443587L, var2);
      }

      return new DZ(var6);
   }

   @Override
   public Collection<dH> P() {
      long var1 = a ^ 129359644717981L;
      long var3 = var1 ^ 138221749438356L;
      return Collections2.transform(i(new Object[]{var3}).getOnlinePlayers(), DZ::new);
   }

   @Override
   public @Nullable String g() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Eg.a J
      // 03: ldc2_w 28372006543415
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 8287119952815730959
      // 0b: lload 1
      // 0c: invokedynamic j (JJ)I bsm=a/Eg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 14: invokevirtual net/minecraft/client/Minecraft.getConnection ()Lnet/minecraft/client/multiplayer/ClientPacketListener;
      // 17: astore 4
      // 19: istore 3
      // 1a: aload 4
      // 1c: iload 3
      // 1d: ifne 40
      // 20: ifnonnull 3e
      // 23: goto 30
      // 26: ldc2_w 8286926047348236856
      // 29: lload 1
      // 2a: invokedynamic j (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/Eg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: aconst_null
      // 31: goto 43
      // 34: ldc2_w 8286926047348236856
      // 37: lload 1
      // 38: invokedynamic j (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/Eg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: aload 4
      // 40: invokevirtual net/minecraft/client/multiplayer/ClientPacketListener.getServerData ()Lnet/minecraft/client/multiplayer/ServerData;
      // 43: astore 5
      // 45: aload 5
      // 47: iload 3
      // 48: ifne 65
      // 4b: ifnonnull 63
      // 4e: goto 5b
      // 51: ldc2_w 8286926047348236856
      // 54: lload 1
      // 55: invokedynamic j (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/Eg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 5e: invokevirtual net/minecraft/client/Minecraft.getCurrentServer ()Lnet/minecraft/client/multiplayer/ServerData;
      // 61: astore 5
      // 63: aload 5
      // 65: iload 3
      // 66: ifne 89
      // 69: ifnonnull 87
      // 6c: goto 79
      // 6f: ldc2_w 8286926047348236856
      // 72: lload 1
      // 73: invokedynamic j (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/Eg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: aconst_null
      // 7a: goto 8c
      // 7d: ldc2_w 8286926047348236856
      // 80: lload 1
      // 81: invokedynamic j (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/Eg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: athrow
      // 87: aload 5
      // 89: getfield net/minecraft/client/multiplayer/ServerData.ip Ljava/lang/String;
      // 8c: areturn
      // try (11 -> 15): 16 java/lang/IllegalStateException
      // try (14 -> 22): 22 java/lang/IllegalStateException
      // try (29 -> 33): 34 java/lang/IllegalStateException
      // try (42 -> 45): 46 java/lang/IllegalStateException
      // try (44 -> 52): 52 java/lang/IllegalStateException
   }

   @Override
   public tD v(M3 var1) {
      return (tD)T(new Object[]{new ServerboundSwingPacket(tj.I(var1))});
   }

   @Override
   public DM m(mz var1, boolean var2, boolean var3) {
      return (DM)T(new Object[]{new Pos(var1.l, var1.W, var1.T, var2, var3)});
   }

   @Override
   public DM c(mz var1, float var2, float var3, boolean var4, boolean var5) {
      return (DM)T(new Object[]{new PosRot(var1.l, var1.W, var1.T, var2, var3, var4, var5)});
   }

   @Override
   public DM v(boolean var1, boolean var2) {
      return (DM)T(new Object[]{new StatusOnly(var1, var2)});
   }

   @Override
   public rX C(M3 var1, int var2, float var3, float var4) {
      return (rX)T(new Object[]{new ServerboundUseItemPacket(tj.I(var1), var2, var3, var4)});
   }

   @Override
   public Rk m(int var1) {
      return (Rk)T(new Object[]{new ServerboundAttackPacket(var1)});
   }

   @Override
   public j1 t(M3 var1, lz var2, int var3) {
      return (j1)T(new Object[]{new ServerboundUseItemOnPacket(tj.I(var1), PI.L(var2), var3)});
   }

   @Override
   public io s(QG var1, wX var2, iq var3, int var4) {
      return (io)T(new Object[]{new ServerboundPlayerActionPacket((Action)S.P(new Object[]{var1}), pi.u(var2), pi.D(var3), var4)});
   }

   @Override
   public JP Z(int var1) {
      return (JP)T(new Object[]{new ServerboundContainerClosePacket(var1)});
   }

   @Override
   public Fk v(int var1) {
      return (Fk)T(new Object[]{new ServerboundSetCarriedItemPacket(var1)});
   }

   @Override
   public I5 a(SI var1, oC var2) {
      return (I5)T(
         new Object[]{
            new ServerboundPlayerCommandPacket(
               su.b(var1), (net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action)FI.Q.P(new Object[]{var2})
            )
         }
      );
   }

   @Override
   public fE J(SI var1) {
      return (fE)T(new Object[]{ServerboundMoveVehiclePacket.fromEntity(su.b(var1))});
   }

   @Override
   public CE1 k(UUID var1, CPs var2) {
      return (CE1)T(
         new Object[]{
            new ServerboundResourcePackPacket(var1, (net.minecraft.network.protocol.common.ServerboundResourcePackPacket.Action)Q.P(new Object[]{var2}))
         }
      );
   }

   private static dY T(Object[] var0) {
      return FI.b((Packet<?>)var0[0]);
   }

   private static ClientPacketListener i(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 1
      // 0b: pop
      // 0c: getstatic a/Eg.a J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: ldc2_w 8361113884304422406
      // 15: lload 1
      // 16: invokedynamic j (JJ)I bsm=a/Eg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 1e: invokevirtual net/minecraft/client/Minecraft.getConnection ()Lnet/minecraft/client/multiplayer/ClientPacketListener;
      // 21: astore 4
      // 23: istore 3
      // 24: aload 4
      // 26: iload 3
      // 27: ifne 4f
      // 2a: ifnonnull 4d
      // 2d: goto 3a
      // 30: ldc2_w 8361060399641044273
      // 33: lload 1
      // 34: invokedynamic j (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/Eg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: new java/lang/IllegalStateException
      // 3d: dup
      // 3e: aconst_null
      // 3f: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 42: athrow
      // 43: ldc2_w 8361060399641044273
      // 46: lload 1
      // 47: invokedynamic j (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/Eg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: aload 4
      // 4f: areturn
      // try (19 -> 23): 24 java/lang/IllegalStateException
      // try (22 -> 33): 33 java/lang/IllegalStateException
   }

   static {
      long var0 = a ^ 9495489055198L;
      long var2 = var0 ^ 137493250486135L;
      a();
      S = new lI<>(var2, QG.class, Action.class);
      Q = new lI<>(var2, CPs.class, net.minecraft.network.protocol.common.ServerboundResourcePackPacket.Action.class);
   }

   private static IllegalStateException a(IllegalStateException var0) {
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
         case 0 -> 29;
         case 1 -> 59;
         case 2 -> 45;
         case 3 -> 38;
         case 4 -> 36;
         case 5 -> 39;
         case 6 -> 14;
         case 7 -> 56;
         case 8 -> 15;
         case 9 -> 63;
         case 10 -> 58;
         case 11 -> 53;
         case 12 -> 8;
         case 13 -> 27;
         case 14 -> 21;
         case 15 -> 10;
         case 16 -> 25;
         case 17 -> 17;
         case 18 -> 30;
         case 19 -> 37;
         case 20 -> 3;
         case 21 -> 19;
         case 22 -> 43;
         case 23 -> 20;
         case 24 -> 5;
         case 25 -> 32;
         case 26 -> 26;
         case 27 -> 24;
         case 28 -> 13;
         case 29 -> 9;
         case 30 -> 57;
         case 31 -> 1;
         case 32 -> 50;
         case 33 -> 49;
         case 34 -> 23;
         case 35 -> 28;
         case 36 -> 42;
         case 37 -> 52;
         case 38 -> 16;
         case 39 -> 40;
         case 40 -> 61;
         case 41 -> 34;
         case 42 -> 46;
         case 43 -> 33;
         case 44 -> 51;
         case 45 -> 2;
         case 46 -> 11;
         case 47 -> 55;
         case 48 -> 60;
         case 49 -> 62;
         case 50 -> 47;
         case 51 -> 0;
         case 52 -> 41;
         case 53 -> 4;
         case 54 -> 48;
         case 55 -> 7;
         case 56 -> 6;
         case 57 -> 31;
         case 58 -> 54;
         case 59 -> 22;
         case 60 -> 18;
         case 61 -> 12;
         case 62 -> 35;
         default -> 44;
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
      b[0] = "(zK,";
      b[1] = "JO\u00153\u000f\u0012A@\u0004|h\u0012LK\u00043M-TO\u00177d\u0006CK\u0013&H\u0011N";
      b[2] = "fD\u0018\u0011";
      b[3] = int.class;
      c[3] = "java/lang/Integer";
      b[4] = "5b.e\u0002}>m?*cs5f;p";
      b[5] = "o\\?C\u0011FgT/~@?4\u0014j\u0012W\u00030D>\u0014)\u0006=\u001b9\u0000\u0015\u0002mO?~";
      b[6] = "Kl\u001bSU\u0007\u0011k\u0012Yk\u0016qlL\u000fQ\n\u0010mX\nUf";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, Eg.class.getClassLoader());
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
            var12 = b(351057142323995L, 0L);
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
            var23 = b(351057142323995L, 0L);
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
            var23 = b(351057142323995L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 244 && var8 != 207 && var8 != 'w' && var8 != 218) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'g') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'j') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 244) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 207) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'w') {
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
         throw new RuntimeException("a/Eg" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
