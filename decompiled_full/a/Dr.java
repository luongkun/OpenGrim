package a;

import com.mojang.blaze3d.vertex.PoseStack;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Supplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.jspecify.annotations.Nullable;

public class Dr {
   private static final int u;
   private static final Deque<String> K;
   private static final Go P;
   private static final Map<Object, Entity> H;
   private static final Map<Object, a_> y;
   private static final Map<Object, JS> r;
   private static final Map<Object, Integer> v;
   private static final Map<Object, Boolean> b;
   private static volatile boolean k;
   private static volatile boolean h;
   private static volatile boolean N;
   private static @Nullable PlayerModel A;
   private static final long a = odd.sc(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[7];
   private static final String[] g = new String[7];

   public static void y(boolean var0) {
      k = var0;
   }

   public static boolean p() {
      return k;
   }

   public static void M(boolean var0) {
      h = var0;
   }

   public static boolean h() {
      return h;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void J(Component var0) {
      long var1 = a ^ 28686155421617L;
      String[] var10000 = b<"Ñ">(-1293433263362418155L, var1);
      String var4 = var0.getString().trim();
      String[] var3 = var10000;

      try {
         if (var4.isEmpty()) {
            return;
         }
      } catch (Pl var9) {
         throw b<"Ñ">(var9, -1293642972670081565L, var1);
      }

      Deque var5 = K;
      synchronized (K) {
         K.addLast(var4);

         while (true) {
            if (K.size() > a<"a">(4233, 2213944485581681805L ^ var1)) {
               try {
                  var10 = K;
                  if (var3 == null) {
                     break;
                  }

                  K.removeFirst();
                  if (var3 != null) {
                     continue;
                  }
               } catch (Pl var7) {
                  throw b<"Ñ">(var7, -1293642972670081565L, var1);
               }
            }

            var10 = var5;
            break;
         }

         // $VF: monitorexit
      }
   }

   public static void s() {
      H.clear();
   }

   public static void M(Object param0, Entity param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Dr.a J
      // 03: ldc2_w 82140814326813
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 5017183635360346553
      // 0b: lload 2
      // 0c: invokedynamic Ñ (JJ)[Ljava/lang/String; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 1
      // 14: aload 4
      // 16: ifnull 5c
      // 19: ifnonnull 45
      // 1c: goto 29
      // 1f: ldc2_w 5017113553224887887
      // 22: lload 2
      // 23: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: athrow
      // 29: getstatic a/Dr.H Ljava/util/Map;
      // 2c: aload 0
      // 2d: invokeinterface java/util/Map.remove (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 32: pop
      // 33: aload 4
      // 35: ifnonnull 5d
      // 38: goto 45
      // 3b: ldc2_w 5017113553224887887
      // 3e: lload 2
      // 3f: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: getstatic a/Dr.H Ljava/util/Map;
      // 48: aload 0
      // 49: aload 1
      // 4a: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 4f: goto 5c
      // 52: ldc2_w 5017113553224887887
      // 55: lload 2
      // 56: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: pop
      // 5d: return
      // try (8 -> 12): 13 a/Pl
      // try (11 -> 23): 24 a/Pl
      // try (17 -> 32): 33 a/Pl
   }

   public static Entity H(Object var0) {
      return H.get(var0);
   }

   public static void J(Object param0, a_ param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:365)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:552)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1065)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.verifyFinallyEx(FinallyProcessor.java:566)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:90)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:185)
      //
      // Bytecode:
      // 00: getstatic a/Dr.a J
      // 03: ldc2_w 13465481750705
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -3383087993530030827
      // 0b: lload 2
      // 0c: invokedynamic Ñ (JJ)[Ljava/lang/String; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: getstatic a/Dr.y Ljava/util/Map;
      // 16: dup
      // 17: astore 5
      // 19: aload 4
      // 1b: ifnull 49
      // 1e: monitorenter
      // 1f: aload 1
      // 20: ifnonnull 32
      // 23: getstatic a/Dr.y Ljava/util/Map;
      // 26: aload 0
      // 27: invokeinterface java/util/Map.remove (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 2c: pop
      // 2d: aload 4
      // 2f: ifnonnull 4a
      // 32: getstatic a/Dr.y Ljava/util/Map;
      // 35: aload 0
      // 36: aload 1
      // 37: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 3c: goto 49
      // 3f: ldc2_w -3383302032205350173
      // 42: lload 2
      // 43: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: pop
      // 4a: aload 5
      // 4c: monitorexit
      // 4d: goto 58
      // 50: astore 6
      // 52: aload 5
      // 54: monitorexit
      // 55: aload 6
      // 57: athrow
      // 58: return
      // try (16 -> 26): 27 a/Pl
      // try (14 -> 34): 35 null
      // try (35 -> 38): 35 null
   }

   public static a_ Z(Object var0) {
      return (a_)u(new Object[]{y, var0});
   }

   public static void l(PlayerModel var0) {
      A = var0;
   }

   public static @Nullable PlayerModel F() {
      return A;
   }

   public static boolean H(AvatarRenderState param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Dr.a J
      // 003: ldc2_w 53851375833151
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 8873048503151
      // 00d: lxor
      // 00e: lstore 3
      // 00f: pop2
      // 010: ldc2_w -1620478235066114661
      // 013: lload 1
      // 014: invokedynamic Ñ (JJ)[Ljava/lang/String; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019: ldc a/uo
      // 01b: invokestatic a/_P.H (Ljava/lang/Class;)La/xC;
      // 01e: checkcast a/uo
      // 021: astore 6
      // 023: astore 5
      // 025: lload 3
      // 026: aload 0
      // 027: bipush 2
      // 028: anewarray 4
      // 02b: dup_x1
      // 02c: swap
      // 02d: bipush 1
      // 02e: swap
      // 02f: aastore
      // 030: dup_x2
      // 031: dup_x2
      // 032: pop
      // 033: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 036: bipush 0
      // 037: swap
      // 038: aastore
      // 039: invokestatic a/Dr.C ([Ljava/lang/Object;)Lnet/minecraft/client/player/AbstractClientPlayer;
      // 03c: astore 7
      // 03e: aload 7
      // 040: ifnonnull 04f
      // 043: bipush 0
      // 044: ireturn
      // 045: ldc2_w -1620692786813877651
      // 048: lload 1
      // 049: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: athrow
      // 04f: aload 6
      // 051: aload 5
      // 053: ifnull 068
      // 056: ifnull 084
      // 059: goto 066
      // 05c: ldc2_w -1620692786813877651
      // 05f: lload 1
      // 060: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: athrow
      // 066: aload 6
      // 068: invokevirtual a/uo.L ()Z
      // 06b: aload 5
      // 06d: ifnull 081
      // 070: ifeq 084
      // 073: goto 080
      // 076: ldc2_w -1620692786813877651
      // 079: lload 1
      // 07a: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: athrow
      // 080: bipush 1
      // 081: goto 085
      // 084: bipush 0
      // 085: istore 8
      // 087: aload 7
      // 089: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 08c: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 08f: if_acmpne 0e1
      // 092: iload 8
      // 094: aload 5
      // 096: ifnull 0dc
      // 099: goto 0a6
      // 09c: ldc2_w -1620692786813877651
      // 09f: lload 1
      // 0a0: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: athrow
      // 0a6: ifne 0ce
      // 0a9: goto 0b6
      // 0ac: ldc2_w -1620692786813877651
      // 0af: lload 1
      // 0b0: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: athrow
      // 0b6: aload 7
      // 0b8: invokestatic a/su.K (Lnet/minecraft/world/entity/player/Player;)La/CEs;
      // 0bb: invokestatic a/Cr.W (La/CEs;)La/Fx;
      // 0be: ifnull 0df
      // 0c1: goto 0ce
      // 0c4: ldc2_w -1620692786813877651
      // 0c7: lload 1
      // 0c8: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: athrow
      // 0ce: bipush 1
      // 0cf: goto 0dc
      // 0d2: ldc2_w -1620692786813877651
      // 0d5: lload 1
      // 0d6: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: athrow
      // 0dc: goto 0e0
      // 0df: bipush 0
      // 0e0: ireturn
      // 0e1: iload 8
      // 0e3: ifeq 10c
      // 0e6: aload 7
      // 0e8: invokestatic a/su.K (Lnet/minecraft/world/entity/player/Player;)La/CEs;
      // 0eb: invokestatic a/Cr.W (La/CEs;)La/Fx;
      // 0ee: ifnull 10c
      // 0f1: goto 0fe
      // 0f4: ldc2_w -1620692786813877651
      // 0f7: lload 1
      // 0f8: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: athrow
      // 0fe: bipush 1
      // 0ff: goto 10d
      // 102: ldc2_w -1620692786813877651
      // 105: lload 1
      // 106: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: athrow
      // 10c: bipush 0
      // 10d: ireturn
      // try (36 -> 40): 40 a/Pl
      // try (44 -> 48): 49 a/Pl
      // try (54 -> 58): 59 a/Pl
      // try (67 -> 74): 75 a/Pl
      // try (71 -> 80): 81 a/Pl
      // try (79 -> 89): 90 a/Pl
      // try (85 -> 95): 96 a/Pl
      // try (103 -> 109): 110 a/Pl
      // try (105 -> 116): 116 a/Pl
   }

   public static boolean p(PoseStack param0, SubmitNodeCollector param1, int param2, AvatarRenderState param3, PlayerModel param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Dr.a J
      // 03: ldc2_w 13449766352288
      // 06: lxor
      // 07: lstore 5
      // 09: lload 5
      // 0b: dup2
      // 0c: ldc2_w 58068734596848
      // 0f: lxor
      // 10: lstore 7
      // 12: pop2
      // 13: ldc2_w -3738590909142730748
      // 16: lload 5
      // 18: invokedynamic Ñ (JJ)[Ljava/lang/String; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: astore 9
      // 1f: invokestatic a/GC.r ()Z
      // 22: aload 9
      // 24: ifnull 39
      // 27: ifne 3a
      // 2a: goto 38
      // 2d: ldc2_w -3738804909122721806
      // 30: lload 5
      // 32: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: bipush 0
      // 39: ireturn
      // 3a: lload 7
      // 3c: aload 3
      // 3d: bipush 2
      // 3e: anewarray 4
      // 41: dup_x1
      // 42: swap
      // 43: bipush 1
      // 44: swap
      // 45: aastore
      // 46: dup_x2
      // 47: dup_x2
      // 48: pop
      // 49: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4c: bipush 0
      // 4d: swap
      // 4e: aastore
      // 4f: invokestatic a/Dr.C ([Ljava/lang/Object;)Lnet/minecraft/client/player/AbstractClientPlayer;
      // 52: astore 10
      // 54: aload 10
      // 56: ifnull 71
      // 59: aload 3
      // 5a: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.skin Lnet/minecraft/world/entity/player/PlayerSkin;
      // 5d: invokevirtual net/minecraft/world/entity/player/PlayerSkin.cape ()Lnet/minecraft/core/ClientAsset$Texture;
      // 60: ifnonnull 7e
      // 63: goto 71
      // 66: ldc2_w -3738804909122721806
      // 69: lload 5
      // 6b: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: athrow
      // 71: bipush 0
      // 72: ireturn
      // 73: ldc2_w -3738804909122721806
      // 76: lload 5
      // 78: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: athrow
      // 7e: getstatic a/Dr.P La/Go;
      // 81: aload 0
      // 82: aload 1
      // 83: iload 2
      // 84: aload 3
      // 85: aload 10
      // 87: aload 4
      // 89: aload 3
      // 8a: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.skin Lnet/minecraft/world/entity/player/PlayerSkin;
      // 8d: invokevirtual net/minecraft/world/entity/player/PlayerSkin.cape ()Lnet/minecraft/core/ClientAsset$Texture;
      // 90: invokeinterface net/minecraft/core/ClientAsset$Texture.texturePath ()Lnet/minecraft/resources/Identifier; 1
      // 95: invokevirtual a/Go.o (Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/AvatarRenderState;Lnet/minecraft/client/player/AbstractClientPlayer;Lnet/minecraft/client/model/player/PlayerModel;Lnet/minecraft/resources/Identifier;)Z
      // 98: ireturn
      // try (14 -> 18): 19 a/Pl
      // try (43 -> 49): 50 a/Pl
      // try (45 -> 56): 56 a/Pl
   }

   public static @Nullable Identifier k(HumanoidRenderState param0, @Nullable Identifier param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Dr.a J
      // 03: ldc2_w 1078359148184
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 61644490221000
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -4673091952580261060
      // 14: lload 2
      // 15: invokedynamic Ñ (JJ)[Ljava/lang/String; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: astore 6
      // 1c: aload 0
      // 1d: aload 6
      // 1f: ifnull 43
      // 22: instanceof net/minecraft/client/renderer/entity/state/AvatarRenderState
      // 25: ifeq 62
      // 28: goto 35
      // 2b: ldc2_w -4673306506576423734
      // 2e: lload 2
      // 2f: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: aload 0
      // 36: goto 43
      // 39: ldc2_w -4673306506576423734
      // 3c: lload 2
      // 3d: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: checkcast net/minecraft/client/renderer/entity/state/AvatarRenderState
      // 46: astore 7
      // 48: aload 7
      // 4a: aload 6
      // 4c: ifnull 70
      // 4f: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.showCape Z
      // 52: ifne 6e
      // 55: goto 62
      // 58: ldc2_w -4673306506576423734
      // 5b: lload 2
      // 5c: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: athrow
      // 62: aload 1
      // 63: areturn
      // 64: ldc2_w -4673306506576423734
      // 67: lload 2
      // 68: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: aload 7
      // 70: lload 4
      // 72: dup2_x1
      // 73: pop2
      // 74: bipush 2
      // 75: anewarray 4
      // 78: dup_x1
      // 79: swap
      // 7a: bipush 1
      // 7b: swap
      // 7c: aastore
      // 7d: dup_x2
      // 7e: dup_x2
      // 7f: pop
      // 80: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 83: bipush 0
      // 84: swap
      // 85: aastore
      // 86: invokestatic a/Dr.C ([Ljava/lang/Object;)Lnet/minecraft/client/player/AbstractClientPlayer;
      // 89: astore 8
      // 8b: aload 8
      // 8d: aload 6
      // 8f: ifnull b2
      // 92: ifnonnull b0
      // 95: goto a2
      // 98: ldc2_w -4673306506576423734
      // 9b: lload 2
      // 9c: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: athrow
      // a2: aconst_null
      // a3: goto b5
      // a6: ldc2_w -4673306506576423734
      // a9: lload 2
      // aa: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af: athrow
      // b0: aload 8
      // b2: invokestatic a/GC.G (Lnet/minecraft/client/player/AbstractClientPlayer;)Lnet/minecraft/resources/Identifier;
      // b5: astore 9
      // b7: aload 9
      // b9: aload 6
      // bb: ifnull d0
      // be: ifnull d3
      // c1: goto ce
      // c4: ldc2_w -4673306506576423734
      // c7: lload 2
      // c8: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cd: athrow
      // ce: aload 9
      // d0: goto d4
      // d3: aload 1
      // d4: areturn
      // try (14 -> 19): 20 a/Pl
      // try (17 -> 25): 26 a/Pl
      // try (32 -> 37): 38 a/Pl
      // try (35 -> 44): 44 a/Pl
      // try (68 -> 72): 73 a/Pl
      // try (71 -> 79): 79 a/Pl
      // try (86 -> 90): 91 a/Pl
   }

   private static @Nullable AbstractClientPlayer C(Object[] param0) {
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
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast net/minecraft/client/renderer/entity/state/AvatarRenderState
      // 11: astore 1
      // 12: pop
      // 13: getstatic a/Dr.a J
      // 16: lload 2
      // 17: lxor
      // 18: lstore 2
      // 19: ldc2_w -2066718127240456376
      // 1c: lload 2
      // 1d: invokedynamic Ñ (JJ)[Ljava/lang/String; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: astore 4
      // 24: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 27: aload 4
      // 29: ifnull 4e
      // 2c: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 2f: ifnonnull 4b
      // 32: goto 3f
      // 35: ldc2_w -2066790425587169090
      // 38: lload 2
      // 39: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: aconst_null
      // 40: areturn
      // 41: ldc2_w -2066790425587169090
      // 44: lload 2
      // 45: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 4e: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 51: aload 1
      // 52: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.id I
      // 55: invokevirtual net/minecraft/client/multiplayer/ClientLevel.getEntity (I)Lnet/minecraft/world/entity/Entity;
      // 58: astore 6
      // 5a: aload 6
      // 5c: aload 4
      // 5e: ifnull 83
      // 61: instanceof net/minecraft/client/player/AbstractClientPlayer
      // 64: ifeq 8d
      // 67: goto 74
      // 6a: ldc2_w -2066790425587169090
      // 6d: lload 2
      // 6e: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: athrow
      // 74: aload 6
      // 76: goto 83
      // 79: ldc2_w -2066790425587169090
      // 7c: lload 2
      // 7d: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: athrow
      // 83: checkcast net/minecraft/client/player/AbstractClientPlayer
      // 86: astore 5
      // 88: aload 4
      // 8a: ifnonnull 99
      // 8d: aconst_null
      // 8e: areturn
      // 8f: ldc2_w -2066790425587169090
      // 92: lload 2
      // 93: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: athrow
      // 99: aload 5
      // 9b: areturn
      // try (21 -> 26): 27 a/Pl
      // try (24 -> 33): 33 a/Pl
      // try (43 -> 48): 49 a/Pl
      // try (46 -> 54): 55 a/Pl
      // try (61 -> 65): 65 a/Pl
   }

   public static void u(Object param0, JS param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:365)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:552)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1065)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.verifyFinallyEx(FinallyProcessor.java:566)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:90)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:185)
      //
      // Bytecode:
      // 00: getstatic a/Dr.a J
      // 03: ldc2_w 121482319521122
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 2080585130258278598
      // 0b: lload 2
      // 0c: invokedynamic Ñ (JJ)[Ljava/lang/String; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: getstatic a/Dr.r Ljava/util/Map;
      // 16: dup
      // 17: astore 5
      // 19: aload 4
      // 1b: ifnull 49
      // 1e: monitorenter
      // 1f: aload 1
      // 20: ifnonnull 32
      // 23: getstatic a/Dr.r Ljava/util/Map;
      // 26: aload 0
      // 27: invokeinterface java/util/Map.remove (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 2c: pop
      // 2d: aload 4
      // 2f: ifnonnull 4a
      // 32: getstatic a/Dr.r Ljava/util/Map;
      // 35: aload 0
      // 36: aload 1
      // 37: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 3c: goto 49
      // 3f: ldc2_w 2080516766111053616
      // 42: lload 2
      // 43: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: pop
      // 4a: aload 5
      // 4c: monitorexit
      // 4d: goto 58
      // 50: astore 6
      // 52: aload 5
      // 54: monitorexit
      // 55: aload 6
      // 57: athrow
      // 58: return
      // try (16 -> 26): 27 a/Pl
      // try (14 -> 34): 35 null
      // try (35 -> 38): 35 null
   }

   public static JS Z(Object var0) {
      return (JS)u(new Object[]{r, var0});
   }

   public static void e(Object var0) {
      synchronized (r) {
         r.remove(var0);
      }
   }

   public static void h(Object var0, boolean var1) {
      long var2 = a ^ 12347971233371L;
      String[] var4 = b<"Ñ">(2298766970011593727L, var2);

      try {
         if (var0 != V3.p.player) {
            return;
         }
      } catch (Pl var9) {
         throw b<"Ñ">(var9, 2298559569241781257L, var2);
      }

      synchronized (v) {
         int var10;
         label49: {
            var10 = var1;
            if (var4 != null) {
               try {
                  if (var10 != 0) {
                     var10 = 0;
                     break label49;
                  }
               } catch (Pl var7) {
                  throw b<"Ñ">(var7, 2298559569241781257L, var2);
               }

               var10 = v.getOrDefault(var0, 0);
            }

            var10 += 1;
         }

         v.put(var0, var10);
      }
   }

   public static int m(Object var0) {
      try {
         if (var0 != V3.p.player) {
            return 0;
         }
      } catch (Pl var4) {
         throw a(var4);
      }

      synchronized (v) {
         return v.getOrDefault(var0, 0);
      }
   }

   public static void u(Object var0, boolean var1) {
      long var2 = a ^ 104186286639209L;
      long var4 = var2 ^ 45897807687291L;
      Map var10000 = b;
      Object[] var10005 = new Object[]{null, null, var0, var1};
      var10005[1] = var4;
      var10005[0] = var10000;
      B(var10005);
   }

   public static boolean Y(Object var0) {
      return i(new Object[]{b, var0});
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean Y() {
      long var0 = a ^ 92049216703373L;
      String[] var2 = b<"Ñ">(8228222668895962665L, var0);

      label68: {
         try {
            if (var2 == null) {
               return N;
            }

            if (!N) {
               break label68;
            }
         } catch (Pl var9) {
            throw b<"Ñ">(var9, 8228154803156834783L, var0);
         }

         return false;
      }

      Class<Dr> var3 = Dr.class;
      synchronized (Dr.class){} // $VF: monitorenter 
      if (var2 != null) {
         boolean var7 = false /* VF: Semaphore variable */;

         try {
            var7 = true;
            if (N) {
               // $VF: monitorexit
               return false;
            }

            N = (boolean)a<"a">(5310, 3897583577735588997L ^ var0);
            // $VF: monitorexit
            var7 = false;
         } finally {
            if (var7) {
               // $VF: monitorexit
            }
         }
      }

      return true;
   }

   public static @Nullable TU P(LivingEntity param0, float param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Dr.a J
      // 03: ldc2_w 106291658375678
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 4054286331856751706
      // 0b: lload 2
      // 0c: invokedynamic Ñ (JJ)[Ljava/lang/String; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 17: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 1a: if_acmpeq 29
      // 1d: aconst_null
      // 1e: areturn
      // 1f: ldc2_w 4054211834562024364
      // 22: lload 2
      // 23: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: athrow
      // 29: invokestatic a/_P.n ()La/ER;
      // 2c: astore 5
      // 2e: aload 5
      // 30: aload 4
      // 32: ifnull 53
      // 35: ifnonnull 51
      // 38: goto 45
      // 3b: ldc2_w 4054211834562024364
      // 3e: lload 2
      // 3f: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: aconst_null
      // 46: areturn
      // 47: ldc2_w 4054211834562024364
      // 4a: lload 2
      // 4b: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: aload 5
      // 53: invokevirtual a/ER.m ()La/xF;
      // 56: astore 6
      // 58: aload 5
      // 5a: invokevirtual a/ER.Y ()La/TU;
      // 5d: astore 7
      // 5f: aload 5
      // 61: invokevirtual a/ER.p ()La/TU;
      // 64: astore 8
      // 66: aload 6
      // 68: ifnull bc
      // 6b: aload 7
      // 6d: aload 4
      // 6f: ifnull 91
      // 72: goto 7f
      // 75: ldc2_w 4054211834562024364
      // 78: lload 2
      // 79: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: athrow
      // 7f: ifnull bc
      // 82: goto 8f
      // 85: ldc2_w 4054211834562024364
      // 88: lload 2
      // 89: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: athrow
      // 8f: aload 8
      // 91: ifnull bc
      // 94: aload 6
      // 96: invokevirtual a/xF.P ()Z
      // 99: ifeq bc
      // 9c: goto a9
      // 9f: ldc2_w 4054211834562024364
      // a2: lload 2
      // a3: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: athrow
      // a9: aload 8
      // ab: aload 7
      // ad: fload 1
      // ae: invokestatic a/TU.p (La/TU;La/TU;F)La/TU;
      // b1: areturn
      // b2: ldc2_w 4054211834562024364
      // b5: lload 2
      // b6: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb: athrow
      // bc: aconst_null
      // bd: areturn
      // try (8 -> 14): 14 a/Pl
      // try (20 -> 24): 25 a/Pl
      // try (23 -> 31): 31 a/Pl
      // try (44 -> 49): 50 a/Pl
      // try (46 -> 55): 56 a/Pl
      // try (61 -> 65): 66 a/Pl
      // try (62 -> 75): 75 a/Pl
   }

   public static float i(LivingEntity var0, float var1) {
      long var2 = a ^ 92323560484733L;
      String[] var10000 = b<"Ñ">(-7583915898197007655L, var2);
      TU var5 = P(var0, 1.0F);
      String[] var4 = var10000;

      try {
         if (var4 == null) {
            return var5.b();
         }

         if (var5 == null) {
            return var1;
         }
      } catch (Pl var6) {
         throw b<"Ñ">(var6, -7583983214204699345L, var2);
      }

      return var5.b();
   }

   public static boolean a(boolean var0, BJ var1) {
      JO var2 = new JO(var1, var0);
      var2.R();
      return var2.O();
   }

   private static Map n(Object[] var0) {
      return Collections.synchronizedMap(new WeakHashMap());
   }

   private static void B(Object[] param0) {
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
      // 04: checkcast java/util/Map
      // 07: astore 4
      // 09: dup
      // 0a: bipush 2
      // 0b: aaload
      // 0c: astore 3
      // 0d: dup
      // 0e: bipush 1
      // 0f: aaload
      // 10: checkcast java/lang/Long
      // 13: invokevirtual java/lang/Long.longValue ()J
      // 16: lstore 1
      // 17: dup
      // 18: bipush 3
      // 19: aaload
      // 1a: checkcast java/lang/Boolean
      // 1d: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 20: istore 5
      // 22: pop
      // 23: getstatic a/Dr.a J
      // 26: lload 1
      // 27: lxor
      // 28: lstore 1
      // 29: ldc2_w -1867932523839761910
      // 2c: lload 1
      // 2d: invokedynamic Ñ (JJ)[Ljava/lang/String; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: astore 6
      // 34: aload 4
      // 36: dup
      // 37: astore 7
      // 39: aload 6
      // 3b: ifnull 76
      // 3e: monitorenter
      // 3f: lconst_0
      // 40: lload 1
      // 41: lcmp
      // 42: ifge 5c
      // 45: iload 5
      // 47: ifeq 61
      // 4a: aload 4
      // 4c: lload 1
      // 4d: lconst_1
      // 4e: lcmp
      // 4f: ifle 79
      // 52: aload 3
      // 53: getstatic java/lang/Boolean.TRUE Ljava/lang/Boolean;
      // 56: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 5b: pop
      // 5c: aload 6
      // 5e: ifnonnull 77
      // 61: aload 4
      // 63: aload 3
      // 64: invokeinterface java/util/Map.remove (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 69: goto 76
      // 6c: ldc2_w -1868142157984182788
      // 6f: lload 1
      // 70: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: athrow
      // 76: pop
      // 77: aload 7
      // 79: monitorexit
      // 7a: goto 85
      // 7d: astore 8
      // 7f: aload 7
      // 81: monitorexit
      // 82: aload 8
      // 84: athrow
      // 85: return
      // try (43 -> 57): 58 a/Pl
      // try (41 -> 65): 66 null
      // try (66 -> 69): 66 null
   }

   private static boolean i(Object[] var0) {
      Map var1 = (Map)var0[0];
      synchronized (var1) {
         return Boolean.TRUE.equals(var1.get(var0[1]));
      }
   }

   private static Object A(Object[] var0) {
      Object var2 = var0[1];
      Supplier var1 = (Supplier)var0[2];
      Map var3 = (Map)var0[0];
      synchronized (var3) {
         return var3.computeIfAbsent(var2, var1x -> var1.get());
      }
   }

   private static Object u(Object[] var0) {
      Map var1 = (Map)var0[0];
      synchronized (var1) {
         return var1.get(var0[1]);
      }
   }

   static {
      a();
      long var0 = a ^ 27436206093692L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[3];
      int var5 = 0;
      String var6 = "3©^8NÒ$V\u0090Í\u0089$\u0097tH\u0088\u0083²2\u0000´ 9]";
      int var7 = "3©^8NÒ$V\u0090Í\u0089$\u0097tH\u0088\u0083²2\u0000´ 9]".length();
      byte var4 = 0;

      do {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         var10001 = var5++;
         long var10 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte[] var12 = var2.doFinal(
            new byte[]{
               (byte)(var10 >>> 56),
               (byte)(var10 >>> 48),
               (byte)(var10 >>> 40),
               (byte)(var10 >>> 32),
               (byte)(var10 >>> 24),
               (byte)(var10 >>> 16),
               (byte)(var10 >>> 8),
               (byte)var10
            }
         );
         long var10004 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var14 = -1;
         var8[var10001] = var10004;
      } while (var4 < var7);

      c = var8;
      d = new ConcurrentHashMap();
      u = a<"a">(997, var0 ^ 379978223669740845L);
      K = new ArrayDeque<>();
      P = new Go();
      H = new IdentityHashMap<>();
      y = n(new Object[0]);
      r = n(new Object[0]);
      v = n(new Object[0]);
      b = n(new Object[0]);
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 2568;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = d.get(var14);
      if (var10000 != null) {
         return (Integer)var10000;
      }

      byte[] var4 = new byte[]{
         (byte)(var1 >>> 56),
         (byte)(var1 >>> 48),
         (byte)(var1 >>> 40),
         (byte)(var1 >>> 32),
         (byte)(var1 >>> 24),
         (byte)(var1 >>> 16),
         (byte)(var1 >>> 8),
         (byte)var1
      };
      long var5 = c[var3];
      byte[] var7 = new byte[]{
         (byte)(var5 >>> 56),
         (byte)(var5 >>> 48),
         (byte)(var5 >>> 40),
         (byte)(var5 >>> 32),
         (byte)(var5 >>> 24),
         (byte)(var5 >>> 16),
         (byte)(var5 >>> 8),
         (byte)var5
      };
      Long var8 = Thread.currentThread().threadId();
      Object[] var9 = (Object[])e.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/Dr", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = d.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int a(int var0, long var1, int var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Dr" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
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
         case 0 -> 54;
         case 1 -> 40;
         case 2 -> 20;
         case 3 -> 9;
         case 4 -> 35;
         case 5 -> 28;
         case 6 -> 18;
         case 7 -> 46;
         case 8 -> 2;
         case 9 -> 38;
         case 10 -> 57;
         case 11 -> 44;
         case 12 -> 58;
         case 13 -> 30;
         case 14 -> 63;
         case 15 -> 0;
         case 16 -> 43;
         case 17 -> 27;
         case 18 -> 60;
         case 19 -> 56;
         case 20 -> 37;
         case 21 -> 16;
         case 22 -> 14;
         case 23 -> 23;
         case 24 -> 24;
         case 25 -> 17;
         case 26 -> 48;
         case 27 -> 36;
         case 28 -> 50;
         case 29 -> 32;
         case 30 -> 42;
         case 31 -> 59;
         case 32 -> 12;
         case 33 -> 53;
         case 34 -> 13;
         case 35 -> 15;
         case 36 -> 55;
         case 37 -> 52;
         case 38 -> 34;
         case 39 -> 6;
         case 40 -> 31;
         case 41 -> 22;
         case 42 -> 1;
         case 43 -> 3;
         case 44 -> 10;
         case 45 -> 45;
         case 46 -> 5;
         case 47 -> 49;
         case 48 -> 4;
         case 49 -> 47;
         case 50 -> 39;
         case 51 -> 26;
         case 52 -> 61;
         case 53 -> 33;
         case 54 -> 29;
         case 55 -> 51;
         case 56 -> 41;
         case 57 -> 25;
         case 58 -> 8;
         case 59 -> 21;
         case 60 -> 62;
         case 61 -> 11;
         case 62 -> 7;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      f[0] = "<1\u0015\u0019";
      f[1] = "uEdo";
      f[2] = "O\bW3\u0014";
      f[3] = "0K(tgtEk#{v;8s0|\u007frP";
      f[4] = "C\u0016XB\u000bDH\u0019I\rjJC\u0012MW";
      f[5] = ";O\u0002\u001aD]rNY*D4;\u0017\r\u0016\u0016\faD]\u0011-\r?F]\u0011\u0015Wl\u0016Z*";
      f[6] = "\u000f\u001cq\u0003,b^J \u0002VV5\u001cv\u0000&f^AsK'\u0006";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, Dr.class.getClassLoader());
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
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
            var12 = b(323779776636366L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(323779776636366L, 0L);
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
            var23 = b(323779776636366L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 163 && var8 != 221 && var8 != 218 && var8 != 'e') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 235) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 209) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 163) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 221) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 218) {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Dr" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
