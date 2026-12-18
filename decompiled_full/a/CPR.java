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
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.network.chat.Component;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.PlayerScoreEntry;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Scoreboard;
import org.jspecify.annotations.Nullable;

class CPR implements vq {
   private static final Comparator<PlayerScoreEntry> J;
   private static final int T;
   private static final long a = odd.ro(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] c = new Object[8];
   private static final String[] d = new String[8];

   @Override
   public @Nullable Rr B() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CPR.a J
      // 003: ldc2_w 104658810562990
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 89642037217192
      // 00d: lxor
      // 00e: lstore 3
      // 00f: dup2
      // 010: ldc2_w 19801193712238
      // 013: lxor
      // 014: lstore 5
      // 016: pop2
      // 017: ldc2_w -200421238091981054
      // 01a: lload 1
      // 01b: invokedynamic Ï (JJ)I bsm=a/CPR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: istore 7
      // 022: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 025: iload 7
      // 027: ifne 04d
      // 02a: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 02d: ifnull 065
      // 030: goto 03d
      // 033: ldc2_w -200525890626705676
      // 036: lload 1
      // 037: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CPR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: athrow
      // 03d: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 040: goto 04d
      // 043: ldc2_w -200525890626705676
      // 046: lload 1
      // 047: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CPR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: athrow
      // 04d: iload 7
      // 04f: ifne 074
      // 052: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 055: ifnonnull 071
      // 058: goto 065
      // 05b: ldc2_w -200525890626705676
      // 05e: lload 1
      // 05f: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CPR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: athrow
      // 065: aconst_null
      // 066: areturn
      // 067: ldc2_w -200525890626705676
      // 06a: lload 1
      // 06b: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CPR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: athrow
      // 071: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 074: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 077: invokevirtual net/minecraft/client/multiplayer/ClientLevel.getScoreboard ()Lnet/minecraft/world/scores/Scoreboard;
      // 07a: astore 8
      // 07c: lload 5
      // 07e: aload 8
      // 080: bipush 2
      // 081: anewarray 4
      // 084: dup_x1
      // 085: swap
      // 086: bipush 1
      // 087: swap
      // 088: aastore
      // 089: dup_x2
      // 08a: dup_x2
      // 08b: pop
      // 08c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08f: bipush 0
      // 090: swap
      // 091: aastore
      // 092: invokestatic a/CPR.X ([Ljava/lang/Object;)Lnet/minecraft/world/scores/Objective;
      // 095: astore 9
      // 097: aload 9
      // 099: iload 7
      // 09b: ifne 0bc
      // 09e: ifnonnull 0ba
      // 0a1: goto 0ae
      // 0a4: ldc2_w -200525890626705676
      // 0a7: lload 1
      // 0a8: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CPR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: athrow
      // 0ae: aconst_null
      // 0af: areturn
      // 0b0: ldc2_w -200525890626705676
      // 0b3: lload 1
      // 0b4: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CPR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: athrow
      // 0ba: aload 9
      // 0bc: getstatic net/minecraft/network/chat/numbers/StyledFormat.SIDEBAR_DEFAULT Lnet/minecraft/network/chat/numbers/StyledFormat;
      // 0bf: invokevirtual net/minecraft/world/scores/Objective.numberFormatOrDefault (Lnet/minecraft/network/chat/numbers/NumberFormat;)Lnet/minecraft/network/chat/numbers/NumberFormat;
      // 0c2: astore 10
      // 0c4: aload 8
      // 0c6: aload 9
      // 0c8: invokevirtual net/minecraft/world/scores/Scoreboard.listPlayerScores (Lnet/minecraft/world/scores/Objective;)Ljava/util/Collection;
      // 0cb: invokeinterface java/util/Collection.stream ()Ljava/util/stream/Stream; 1
      // 0d0: lload 3
      // 0d1: invokedynamic test (J)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/CPR.lambda$sidebar$0 (JLnet/minecraft/world/scores/PlayerScoreEntry;)Z, (Lnet/minecraft/world/scores/PlayerScoreEntry;)Z ]
      // 0d6: invokeinterface java/util/stream/Stream.filter (Ljava/util/function/Predicate;)Ljava/util/stream/Stream; 2
      // 0db: getstatic a/CPR.J Ljava/util/Comparator;
      // 0de: invokeinterface java/util/stream/Stream.sorted (Ljava/util/Comparator;)Ljava/util/stream/Stream; 2
      // 0e3: getstatic a/CPR.b J
      // 0e6: invokeinterface java/util/stream/Stream.limit (J)Ljava/util/stream/Stream; 3
      // 0eb: aload 8
      // 0ed: aload 10
      // 0ef: invokedynamic apply (Lnet/minecraft/world/scores/Scoreboard;Lnet/minecraft/network/chat/numbers/NumberFormat;)Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/CPR.lambda$sidebar$1 (Lnet/minecraft/world/scores/Scoreboard;Lnet/minecraft/network/chat/numbers/NumberFormat;Lnet/minecraft/world/scores/PlayerScoreEntry;)La/mi;, (Lnet/minecraft/world/scores/PlayerScoreEntry;)La/mi; ]
      // 0f4: invokeinterface java/util/stream/Stream.map (Ljava/util/function/Function;)Ljava/util/stream/Stream; 2
      // 0f9: invokeinterface java/util/stream/Stream.toList ()Ljava/util/List; 1
      // 0fe: astore 11
      // 100: new a/Rr
      // 103: dup
      // 104: new a/CPv
      // 107: dup
      // 108: aload 9
      // 10a: invokevirtual net/minecraft/world/scores/Objective.getDisplayName ()Lnet/minecraft/network/chat/Component;
      // 10d: invokespecial a/CPv.<init> (Lnet/minecraft/network/chat/Component;)V
      // 110: aload 11
      // 112: invokespecial a/Rr.<init> (La/Bd;Ljava/util/List;)V
      // 115: areturn
      // try (18 -> 23): 24 java/lang/MatchException
      // try (21 -> 29): 30 java/lang/MatchException
      // try (34 -> 38): 39 java/lang/MatchException
      // try (36 -> 45): 45 java/lang/MatchException
      // try (71 -> 75): 76 java/lang/MatchException
      // try (74 -> 82): 82 java/lang/MatchException
   }

   @Override
   public List<String> M() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CPR.a J
      // 03: ldc2_w 134688542947794
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -1347875079639481883
      // 0b: lload 1
      // 0c: invokedynamic Ï (JJ)I bsm=a/CPR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 15: iload 3
      // 16: ifeq 3d
      // 19: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 1c: ifnonnull 3a
      // 1f: goto 2c
      // 22: ldc2_w -1347786217225898360
      // 25: lload 1
      // 26: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CPR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: invokestatic java/util/List.of ()Ljava/util/List;
      // 2f: areturn
      // 30: ldc2_w -1347786217225898360
      // 33: lload 1
      // 34: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CPR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 3d: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 40: invokevirtual net/minecraft/client/multiplayer/ClientLevel.getScoreboard ()Lnet/minecraft/world/scores/Scoreboard;
      // 43: astore 4
      // 45: aload 4
      // 47: getstatic net/minecraft/world/scores/DisplaySlot.SIDEBAR Lnet/minecraft/world/scores/DisplaySlot;
      // 4a: invokevirtual net/minecraft/world/scores/Scoreboard.getDisplayObjective (Lnet/minecraft/world/scores/DisplaySlot;)Lnet/minecraft/world/scores/Objective;
      // 4d: astore 5
      // 4f: aload 5
      // 51: ifnonnull 62
      // 54: invokestatic java/util/List.of ()Ljava/util/List;
      // 57: areturn
      // 58: ldc2_w -1347786217225898360
      // 5b: lload 1
      // 5c: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CPR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: athrow
      // 62: new java/util/ArrayList
      // 65: dup
      // 66: invokespecial java/util/ArrayList.<init> ()V
      // 69: astore 6
      // 6b: aload 4
      // 6d: aload 5
      // 6f: invokevirtual net/minecraft/world/scores/Scoreboard.listPlayerScores (Lnet/minecraft/world/scores/Objective;)Ljava/util/Collection;
      // 72: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 77: astore 7
      // 79: aload 7
      // 7b: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 80: ifeq c6
      // 83: aload 7
      // 85: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 8a: checkcast net/minecraft/world/scores/PlayerScoreEntry
      // 8d: astore 8
      // 8f: aload 6
      // 91: iload 3
      // 92: ifeq c8
      // 95: aload 4
      // 97: aload 8
      // 99: bipush 2
      // 9a: anewarray 4
      // 9d: dup_x1
      // 9e: swap
      // 9f: bipush 1
      // a0: swap
      // a1: aastore
      // a2: dup_x1
      // a3: swap
      // a4: bipush 0
      // a5: swap
      // a6: aastore
      // a7: invokestatic a/CPR.L ([Ljava/lang/Object;)Lnet/minecraft/network/chat/Component;
      // aa: invokeinterface net/minecraft/network/chat/Component.getString ()Ljava/lang/String; 1
      // af: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // b4: pop
      // b5: iload 3
      // b6: ifne 79
      // b9: goto c6
      // bc: ldc2_w -1347786217225898360
      // bf: lload 1
      // c0: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CPR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c5: athrow
      // c6: aload 6
      // c8: areturn
      // try (8 -> 13): 14 java/lang/MatchException
      // try (11 -> 20): 20 java/lang/MatchException
      // try (32 -> 36): 36 java/lang/MatchException
      // try (56 -> 79): 80 java/lang/MatchException
   }

   @Override
   public int x(String param1, CPc param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CPR.a J
      // 03: ldc2_w 122702812892457
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w 6462796473643726110
      // 0c: lload 4
      // 0e: invokedynamic Ï (JJ)I bsm=a/CPR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: istore 6
      // 15: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 18: iload 6
      // 1a: ifeq 41
      // 1d: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 20: ifnonnull 3e
      // 23: goto 31
      // 26: ldc2_w 6462848486420742771
      // 29: lload 4
      // 2b: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CPR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: athrow
      // 31: iload 3
      // 32: ireturn
      // 33: ldc2_w 6462848486420742771
      // 36: lload 4
      // 38: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CPR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 41: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 44: invokevirtual net/minecraft/client/multiplayer/ClientLevel.getScoreboard ()Lnet/minecraft/world/scores/Scoreboard;
      // 47: astore 7
      // 49: aload 7
      // 4b: getstatic a/Wt.D [I
      // 4e: aload 2
      // 4f: invokevirtual a/CPc.ordinal ()I
      // 52: iaload
      // 53: lookupswitch 25 2 1 46 2 52
      // 6c: new java/lang/MatchException
      // 6f: dup
      // 70: aconst_null
      // 71: aconst_null
      // 72: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 75: athrow
      // 76: ldc2_w 6462848486420742771
      // 79: lload 4
      // 7b: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CPR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: athrow
      // 81: getstatic net/minecraft/world/scores/DisplaySlot.LIST Lnet/minecraft/world/scores/DisplaySlot;
      // 84: goto 8a
      // 87: getstatic net/minecraft/world/scores/DisplaySlot.BELOW_NAME Lnet/minecraft/world/scores/DisplaySlot;
      // 8a: invokevirtual net/minecraft/world/scores/Scoreboard.getDisplayObjective (Lnet/minecraft/world/scores/DisplaySlot;)Lnet/minecraft/world/scores/Objective;
      // 8d: astore 8
      // 8f: aload 8
      // 91: ifnonnull a3
      // 94: aconst_null
      // 95: goto ae
      // 98: ldc2_w 6462848486420742771
      // 9b: lload 4
      // 9d: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CPR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: athrow
      // a3: aload 7
      // a5: aload 1
      // a6: invokestatic net/minecraft/world/scores/ScoreHolder.forNameOnly (Ljava/lang/String;)Lnet/minecraft/world/scores/ScoreHolder;
      // a9: aload 8
      // ab: invokevirtual net/minecraft/world/scores/Scoreboard.getPlayerScoreInfo (Lnet/minecraft/world/scores/ScoreHolder;Lnet/minecraft/world/scores/Objective;)Lnet/minecraft/world/scores/ReadOnlyScoreInfo;
      // ae: astore 9
      // b0: aload 9
      // b2: iload 6
      // b4: ifeq d9
      // b7: ifnonnull d7
      // ba: goto c8
      // bd: ldc2_w 6462848486420742771
      // c0: lload 4
      // c2: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CPR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c7: athrow
      // c8: iload 3
      // c9: goto de
      // cc: ldc2_w 6462848486420742771
      // cf: lload 4
      // d1: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CPR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d6: athrow
      // d7: aload 9
      // d9: invokeinterface net/minecraft/world/scores/ReadOnlyScoreInfo.value ()I 1
      // de: ireturn
      // try (8 -> 13): 14 java/lang/MatchException
      // try (11 -> 20): 20 java/lang/MatchException
      // try (28 -> 40): 40 java/lang/MatchException
      // try (49 -> 53): 53 java/lang/MatchException
      // try (63 -> 67): 68 java/lang/MatchException
      // try (66 -> 74): 74 java/lang/MatchException
   }

   @Override
   public Collection<ez> E() {
      long var1 = a ^ 134923957412251L;
      int var3 = a<"Ï">(-5403648814979442260L, var1);

      try {
         if (V3.p.level == null) {
            return List.of();
         }
      } catch (MatchException var8) {
         throw a<"Ï">(var8, -5403559401726841151L, var1);
      }

      ArrayList var4 = new ArrayList();
      Iterator var5 = V3.p.level.getScoreboard().getPlayerTeams().iterator();

      ArrayList var10000;
      while (true) {
         if (var5.hasNext()) {
            PlayerTeam var6 = (PlayerTeam)var5.next();

            try {
               var10000 = var4;
               if (var3 == 0) {
                  break;
               }

               var4.add(pu.p(var6));
               if (var3 != 0) {
                  continue;
               }
            } catch (MatchException var7) {
               throw a<"Ï">(var7, -5403559401726841151L, var1);
            }
         }

         var10000 = var4;
         break;
      }

      return var10000;
   }

   @Override
   public @Nullable ez m(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CPR.a J
      // 03: ldc2_w 61002916671268
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -4918601878574392952
      // 0b: lload 2
      // 0c: invokedynamic Ï (JJ)I bsm=a/CPR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 16: iload 4
      // 18: ifne 3f
      // 1b: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 1e: ifnonnull 3c
      // 21: goto 2e
      // 24: ldc2_w -4918495292200230786
      // 27: lload 2
      // 28: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CPR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: athrow
      // 2e: aconst_null
      // 2f: goto 49
      // 32: ldc2_w -4918495292200230786
      // 35: lload 2
      // 36: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CPR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 3f: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 42: invokevirtual net/minecraft/client/multiplayer/ClientLevel.getScoreboard ()Lnet/minecraft/world/scores/Scoreboard;
      // 45: aload 1
      // 46: invokevirtual net/minecraft/world/scores/Scoreboard.getPlayersTeam (Ljava/lang/String;)Lnet/minecraft/world/scores/PlayerTeam;
      // 49: astore 5
      // 4b: aload 5
      // 4d: iload 4
      // 4f: ifne 72
      // 52: ifnonnull 70
      // 55: goto 62
      // 58: ldc2_w -4918495292200230786
      // 5b: lload 2
      // 5c: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CPR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: athrow
      // 62: aconst_null
      // 63: goto 75
      // 66: ldc2_w -4918495292200230786
      // 69: lload 2
      // 6a: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CPR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: aload 5
      // 72: invokestatic a/pu.p (Lnet/minecraft/world/scores/PlayerTeam;)La/ez;
      // 75: areturn
      // try (8 -> 13): 14 java/lang/MatchException
      // try (11 -> 20): 20 java/lang/MatchException
      // try (30 -> 34): 35 java/lang/MatchException
      // try (33 -> 41): 41 java/lang/MatchException
   }

   private static @Nullable Objective X(Object[] param0) {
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
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast net/minecraft/world/scores/Scoreboard
      // 11: astore 3
      // 12: pop
      // 13: getstatic a/CPR.a J
      // 16: lload 1
      // 17: lxor
      // 18: lstore 1
      // 19: ldc2_w -2035295907809276049
      // 1c: lload 1
      // 1d: invokedynamic Ï (JJ)I bsm=a/CPR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: aload 3
      // 23: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 26: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 29: invokevirtual net/minecraft/client/player/LocalPlayer.getScoreboardName ()Ljava/lang/String;
      // 2c: invokevirtual net/minecraft/world/scores/Scoreboard.getPlayersTeam (Ljava/lang/String;)Lnet/minecraft/world/scores/PlayerTeam;
      // 2f: astore 5
      // 31: istore 4
      // 33: aload 5
      // 35: iload 4
      // 37: ifeq 68
      // 3a: ifnull ac
      // 3d: goto 4a
      // 40: ldc2_w -2035067973138302974
      // 43: lload 1
      // 44: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CPR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: aload 5
      // 4c: invokevirtual net/minecraft/world/scores/PlayerTeam.getColor ()Ljava/util/Optional;
      // 4f: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, net/minecraft/world/scores/TeamColor.displaySlot ()Lnet/minecraft/world/scores/DisplaySlot;, (Lnet/minecraft/world/scores/TeamColor;)Lnet/minecraft/world/scores/DisplaySlot; ]
      // 54: invokevirtual java/util/Optional.map (Ljava/util/function/Function;)Ljava/util/Optional;
      // 57: aconst_null
      // 58: invokevirtual java/util/Optional.orElse (Ljava/lang/Object;)Ljava/lang/Object;
      // 5b: goto 68
      // 5e: ldc2_w -2035067973138302974
      // 61: lload 1
      // 62: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CPR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: checkcast net/minecraft/world/scores/DisplaySlot
      // 6b: astore 6
      // 6d: aload 6
      // 6f: ifnonnull 80
      // 72: aconst_null
      // 73: goto 86
      // 76: ldc2_w -2035067973138302974
      // 79: lload 1
      // 7a: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CPR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: athrow
      // 80: aload 3
      // 81: aload 6
      // 83: invokevirtual net/minecraft/world/scores/Scoreboard.getDisplayObjective (Lnet/minecraft/world/scores/DisplaySlot;)Lnet/minecraft/world/scores/Objective;
      // 86: astore 7
      // 88: aload 7
      // 8a: iload 4
      // 8c: ifeq b3
      // 8f: ifnull ac
      // 92: goto 9f
      // 95: ldc2_w -2035067973138302974
      // 98: lload 1
      // 99: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CPR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e: athrow
      // 9f: aload 7
      // a1: areturn
      // a2: ldc2_w -2035067973138302974
      // a5: lload 1
      // a6: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CPR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab: athrow
      // ac: aload 3
      // ad: getstatic net/minecraft/world/scores/DisplaySlot.SIDEBAR Lnet/minecraft/world/scores/DisplaySlot;
      // b0: invokevirtual net/minecraft/world/scores/Scoreboard.getDisplayObjective (Lnet/minecraft/world/scores/DisplaySlot;)Lnet/minecraft/world/scores/Objective;
      // b3: areturn
      // try (27 -> 31): 32 java/lang/MatchException
      // try (30 -> 42): 43 java/lang/MatchException
      // try (49 -> 53): 53 java/lang/MatchException
      // try (61 -> 65): 66 java/lang/MatchException
      // try (64 -> 72): 72 java/lang/MatchException
   }

   private static Component L(Object[] var0) {
      PlayerScoreEntry var1 = (PlayerScoreEntry)var0[1];
      return PlayerTeam.formatNameForTeam(((Scoreboard)var0[0]).getPlayersTeam(var1.owner()), var1.ownerName());
   }

   static {
      a();
      long var7 = a ^ 68763876851298L;
      Cipher var9;
      Cipher var10000 = var9 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var7 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var10 = 1; var10 < 8; var10++) {
         var10003[var10] = (byte)(var7 << var10 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var11 = -266331690063028870L;
      byte[] var13 = var9.doFinal(
         new byte[]{
            (byte)(var11 >>> 56),
            (byte)(var11 >>> 48),
            (byte)(var11 >>> 40),
            (byte)(var11 >>> 32),
            (byte)(var11 >>> 24),
            (byte)(var11 >>> 16),
            (byte)(var11 >>> 8),
            (byte)var11
         }
      );
      long var16 = (var13[0] & 255L) << 56
         | (var13[1] & 255L) << 48
         | (var13[2] & 255L) << 40
         | (var13[3] & 255L) << 32
         | (var13[4] & 255L) << 24
         | (var13[5] & 255L) << 16
         | (var13[6] & 255L) << 8
         | var13[7] & 255L;
      byte var10001 = -1;
      long var5 = var16;
      T = (int)var5;
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var7 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var7 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -380122958720811885L;
      byte[] var4 = var0.doFinal(
         new byte[]{
            (byte)(var2 >>> 56),
            (byte)(var2 >>> 48),
            (byte)(var2 >>> 40),
            (byte)(var2 >>> 32),
            (byte)(var2 >>> 24),
            (byte)(var2 >>> 16),
            (byte)(var2 >>> 8),
            (byte)var2
         }
      );
      long var18 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      var10001 = -1;
      b = var18;
      J = Comparator.comparing(PlayerScoreEntry::value).reversed().thenComparing(PlayerScoreEntry::owner, String.CASE_INSENSITIVE_ORDER);
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 23;
         case 1 -> 25;
         case 2 -> 59;
         case 3 -> 12;
         case 4 -> 52;
         case 5 -> 30;
         case 6 -> 29;
         case 7 -> 19;
         case 8 -> 44;
         case 9 -> 43;
         case 10 -> 47;
         case 11 -> 45;
         case 12 -> 32;
         case 13 -> 57;
         case 14 -> 41;
         case 15 -> 15;
         case 16 -> 33;
         case 17 -> 36;
         case 18 -> 3;
         case 19 -> 6;
         case 20 -> 62;
         case 21 -> 9;
         case 22 -> 18;
         case 23 -> 61;
         case 24 -> 11;
         case 25 -> 24;
         case 26 -> 1;
         case 27 -> 27;
         case 28 -> 34;
         case 29 -> 21;
         case 30 -> 60;
         case 31 -> 10;
         case 32 -> 46;
         case 33 -> 58;
         case 34 -> 56;
         case 35 -> 0;
         case 36 -> 50;
         case 37 -> 31;
         case 38 -> 48;
         case 39 -> 13;
         case 40 -> 51;
         case 41 -> 42;
         case 42 -> 16;
         case 43 -> 49;
         case 44 -> 28;
         case 45 -> 39;
         case 46 -> 37;
         case 47 -> 2;
         case 48 -> 55;
         case 49 -> 35;
         case 50 -> 5;
         case 51 -> 20;
         case 52 -> 63;
         case 53 -> 53;
         case 54 -> 54;
         case 55 -> 22;
         case 56 -> 8;
         case 57 -> 14;
         case 58 -> 7;
         case 59 -> 4;
         case 60 -> 40;
         case 61 -> 26;
         case 62 -> 17;
         default -> 38;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      c[0] = "|o\u001f\\\u0017";
      c[1] = "`\u001e\u0013\u000e\u000f7k\u0011\u0002Al:~\u001c\r*Y8o\u000f\u0011\u0006N5";
      c[2] = "HE<\u0012";
      c[3] = int.class;
      d[3] = "java/lang/Integer";
      c[4] = "+3Z\"@v <Km!x+7O7";
      c[5] = "Gv\u001d\u0017#J\u0012i\u0014\tFu~(AE}V\u0015*G\u0003w,";
      c[6] = "7\u0002K^oAg\u0000\u000e7z.{\u001f[U,Iz\u0007[7oRk\u0001\bPnJkc";
      c[7] = "?55\u001dh\u001bj*<\u0003\r\r\u0006kiO6\u0007mio\t<}";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, CPR.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(342844636074963L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(342844636074963L, 0L);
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
                  c[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(342844636074963L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 181 && var8 != 239 && var8 != 'n' && var8 != 'P') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 244) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 207) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 181) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 239) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'n') {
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
         throw new RuntimeException("a/CPR" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
