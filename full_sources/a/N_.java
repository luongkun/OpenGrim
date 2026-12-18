package a;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.renderer.Projection;
import net.minecraft.client.renderer.ProjectionMatrixBuffer;
import net.minecraft.client.renderer.item.TrackingItemStackRenderState;
import net.minecraft.util.Mth;
import org.jspecify.annotations.Nullable;

public class N_ implements AutoCloseable {
   private static final float F = -1000.0F;
   private static final float u = 1000.0F;
   private final ProjectionMatrixBuffer s;
   private final Projection L;
   private final int U;
   private final int z;
   private final Object2ObjectOpenHashMap<Object, iS> B;
   private final ObjectOpenHashSet<Object> m;
   private final ObjectOpenHashSet<Object> W;
   private long r;
   private @Nullable gd I;
   private @Nullable GpuTexture y;
   private @Nullable GpuTextureView Z;
   private int C;
   private int M;
   private int g;
   private static String K;
   private static final long a = odd.Tt(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final ConcurrentMap f;
   private static final Map h;
   private static final long i;
   private static final Object[] j = new Object[12];
   private static final String[] k = new String[12];

   public N_(ProjectionMatrixBuffer var1, int var2, int var3) {
      long var4 = a ^ 3922281914098L;
      super();
      this.L = new Projection();
      this.B = new Object2ObjectOpenHashMap();
      this.m = new ObjectOpenHashSet();
      this.W = new ObjectOpenHashSet();
      this.r = i;
      this.s = var1;
      this.U = var2;
      this.z = var3;
   }

   public i P(TrackingItemStackRenderState param1, float param2, @Nullable Runnable param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/N_.a J
      // 003: ldc2_w 93192966830946
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 78372739502209
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 60675928767714
      // 016: lxor
      // 017: lstore 8
      // 019: dup2
      // 01a: ldc2_w 88605293301948
      // 01d: lxor
      // 01e: lstore 10
      // 020: pop2
      // 021: ldc2_w -3109285062503363431
      // 024: lload 4
      // 026: invokedynamic Ç (JJ)Ljava/lang/String; bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: bipush 1
      // 02c: fload 2
      // 02d: aload 0
      // 02e: lload 8
      // 030: aload 3
      // 031: bipush 2
      // 032: anewarray 4
      // 035: dup_x1
      // 036: swap
      // 037: bipush 1
      // 038: swap
      // 039: aastore
      // 03a: dup_x2
      // 03b: dup_x2
      // 03c: pop
      // 03d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 040: bipush 0
      // 041: swap
      // 042: aastore
      // 043: invokevirtual a/N_.L ([Ljava/lang/Object;)I
      // 046: i2f
      // 047: fmul
      // 048: invokestatic net/minecraft/util/Mth.ceil (F)I
      // 04b: invokestatic java/lang/Math.max (II)I
      // 04e: istore 13
      // 050: astore 12
      // 052: aload 1
      // 053: invokevirtual net/minecraft/client/renderer/item/TrackingItemStackRenderState.getModelIdentity ()Ljava/lang/Object;
      // 056: astore 14
      // 058: aload 12
      // 05a: aload 0
      // 05b: getfield a/N_.B Lit/unimi/dsi/fastutil/objects/Object2ObjectOpenHashMap;
      // 05e: aload 14
      // 060: invokevirtual it/unimi/dsi/fastutil/objects/Object2ObjectOpenHashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 063: checkcast a/iS
      // 066: astore 15
      // 068: ifnull 0d7
      // 06b: aload 15
      // 06d: ifnonnull 0e4
      // 070: goto 07e
      // 073: ldc2_w -3108930669487229682
      // 076: lload 4
      // 078: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: athrow
      // 07e: aload 0
      // 07f: aload 0
      // 080: getfield a/N_.B Lit/unimi/dsi/fastutil/objects/Object2ObjectOpenHashMap;
      // 083: invokevirtual it/unimi/dsi/fastutil/objects/Object2ObjectOpenHashMap.size ()I
      // 086: bipush 1
      // 087: iadd
      // 088: iload 13
      // 08a: lload 6
      // 08c: aload 3
      // 08d: bipush 4
      // 08e: anewarray 4
      // 091: dup_x1
      // 092: swap
      // 093: bipush 3
      // 094: swap
      // 095: aastore
      // 096: dup_x2
      // 097: dup_x2
      // 098: pop
      // 099: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 09c: bipush 2
      // 09d: swap
      // 09e: aastore
      // 09f: dup_x1
      // 0a0: swap
      // 0a1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a4: bipush 1
      // 0a5: swap
      // 0a6: aastore
      // 0a7: dup_x1
      // 0a8: swap
      // 0a9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ac: bipush 0
      // 0ad: swap
      // 0ae: aastore
      // 0af: invokevirtual a/N_.j ([Ljava/lang/Object;)V
      // 0b2: aload 0
      // 0b3: aload 0
      // 0b4: getfield a/N_.B Lit/unimi/dsi/fastutil/objects/Object2ObjectOpenHashMap;
      // 0b7: invokevirtual it/unimi/dsi/fastutil/objects/Object2ObjectOpenHashMap.size ()I
      // 0ba: bipush 1
      // 0bb: anewarray 4
      // 0be: dup_x1
      // 0bf: swap
      // 0c0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c3: bipush 0
      // 0c4: swap
      // 0c5: aastore
      // 0c6: invokevirtual a/N_.n ([Ljava/lang/Object;)La/iS;
      // 0c9: astore 15
      // 0cb: aload 0
      // 0cc: getfield a/N_.B Lit/unimi/dsi/fastutil/objects/Object2ObjectOpenHashMap;
      // 0cf: aload 14
      // 0d1: aload 15
      // 0d3: invokevirtual it/unimi/dsi/fastutil/objects/Object2ObjectOpenHashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 0d6: pop
      // 0d7: new a/i
      // 0da: dup
      // 0db: aload 14
      // 0dd: aload 15
      // 0df: bipush 1
      // 0e0: invokespecial a/i.<init> (Ljava/lang/Object;La/iS;Z)V
      // 0e3: areturn
      // 0e4: aload 1
      // 0e5: invokevirtual net/minecraft/client/renderer/item/TrackingItemStackRenderState.isAnimated ()Z
      // 0e8: aload 12
      // 0ea: ifnull 156
      // 0ed: ifeq 14d
      // 0f0: goto 0fe
      // 0f3: ldc2_w -3108930669487229682
      // 0f6: lload 4
      // 0f8: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: athrow
      // 0fe: aload 0
      // 0ff: lload 10
      // 101: bipush 1
      // 102: anewarray 4
      // 105: dup_x2
      // 106: dup_x2
      // 107: pop
      // 108: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10b: bipush 0
      // 10c: swap
      // 10d: aastore
      // 10e: invokevirtual a/N_.j ([Ljava/lang/Object;)Lit/unimi/dsi/fastutil/objects/ObjectOpenHashSet;
      // 111: aload 14
      // 113: invokevirtual it/unimi/dsi/fastutil/objects/ObjectOpenHashSet.contains (Ljava/lang/Object;)Z
      // 116: aload 12
      // 118: ifnull 14a
      // 11b: goto 129
      // 11e: ldc2_w -3108930669487229682
      // 121: lload 4
      // 123: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: athrow
      // 129: ifne 149
      // 12c: goto 13a
      // 12f: ldc2_w -3108930669487229682
      // 132: lload 4
      // 134: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: athrow
      // 13a: bipush 1
      // 13b: goto 171
      // 13e: ldc2_w -3108930669487229682
      // 141: lload 4
      // 143: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: athrow
      // 149: bipush 0
      // 14a: goto 171
      // 14d: aload 0
      // 14e: getfield a/N_.m Lit/unimi/dsi/fastutil/objects/ObjectOpenHashSet;
      // 151: aload 14
      // 153: invokevirtual it/unimi/dsi/fastutil/objects/ObjectOpenHashSet.contains (Ljava/lang/Object;)Z
      // 156: aload 12
      // 158: ifnull 16d
      // 15b: ifne 170
      // 15e: goto 16c
      // 161: ldc2_w -3108930669487229682
      // 164: lload 4
      // 166: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: athrow
      // 16c: bipush 1
      // 16d: goto 171
      // 170: bipush 0
      // 171: istore 16
      // 173: new a/i
      // 176: dup
      // 177: aload 14
      // 179: aload 15
      // 17b: iload 16
      // 17d: invokespecial a/i.<init> (Ljava/lang/Object;La/iS;Z)V
      // 180: aload 12
      // 182: ifnonnull 1ba
      // 185: ldc2_w -3109202320715279600
      // 188: lload 4
      // 18a: invokedynamic Ç (JJ)Z bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: ifeq 1af
      // 192: goto 1a0
      // 195: ldc2_w -3108930669487229682
      // 198: lload 4
      // 19a: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: athrow
      // 1a0: bipush 0
      // 1a1: goto 1b0
      // 1a4: ldc2_w -3108930669487229682
      // 1a7: lload 4
      // 1a9: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: athrow
      // 1af: bipush 1
      // 1b0: ldc2_w -3109429149954830722
      // 1b3: lload 4
      // 1b5: invokedynamic Ç (ZJJ)V bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: areturn
      // try (57 -> 60): 61 a/Pl
      // try (128 -> 133): 134 a/Pl
      // try (132 -> 154): 155 a/Pl
      // try (138 -> 160): 161 a/Pl
      // try (159 -> 167): 167 a/Pl
      // try (177 -> 180): 181 a/Pl
      // try (189 -> 201): 202 a/Pl
      // try (197 -> 208): 208 a/Pl
   }

   public boolean p(TrackingItemStackRenderState param1, float param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/N_.a J
      // 003: ldc2_w 122128985847929
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w 6323795381112049538
      // 00b: lload 3
      // 00c: invokedynamic Ç (JJ)Ljava/lang/String; bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 014: invokevirtual net/minecraft/client/Minecraft.getWindow ()Lcom/mojang/blaze3d/platform/Window;
      // 017: invokevirtual com/mojang/blaze3d/platform/Window.getGuiScale ()I
      // 01a: istore 6
      // 01c: astore 5
      // 01e: iload 6
      // 020: aload 5
      // 022: ifnull 050
      // 025: aload 0
      // 026: getfield a/N_.C I
      // 029: if_icmpeq 045
      // 02c: goto 039
      // 02f: ldc2_w 6323590259566900757
      // 032: lload 3
      // 033: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: athrow
      // 039: bipush 0
      // 03a: ireturn
      // 03b: ldc2_w 6323590259566900757
      // 03e: lload 3
      // 03f: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: athrow
      // 045: aload 0
      // 046: getfield a/N_.B Lit/unimi/dsi/fastutil/objects/Object2ObjectOpenHashMap;
      // 049: aload 1
      // 04a: invokevirtual net/minecraft/client/renderer/item/TrackingItemStackRenderState.getModelIdentity ()Ljava/lang/Object;
      // 04d: invokevirtual it/unimi/dsi/fastutil/objects/Object2ObjectOpenHashMap.containsKey (Ljava/lang/Object;)Z
      // 050: aload 5
      // 052: ifnull 07d
      // 055: ifeq 071
      // 058: goto 065
      // 05b: ldc2_w 6323590259566900757
      // 05e: lload 3
      // 05f: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: athrow
      // 065: bipush 1
      // 066: ireturn
      // 067: ldc2_w 6323590259566900757
      // 06a: lload 3
      // 06b: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: athrow
      // 071: bipush 1
      // 072: fload 2
      // 073: iload 6
      // 075: i2f
      // 076: fmul
      // 077: invokestatic net/minecraft/util/Mth.ceil (F)I
      // 07a: invokestatic java/lang/Math.max (II)I
      // 07d: istore 7
      // 07f: aload 0
      // 080: aload 5
      // 082: ifnull 0a6
      // 085: getfield a/N_.I La/gd;
      // 088: ifnull 0c0
      // 08b: goto 098
      // 08e: ldc2_w 6323590259566900757
      // 091: lload 3
      // 092: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: athrow
      // 098: aload 0
      // 099: goto 0a6
      // 09c: ldc2_w 6323590259566900757
      // 09f: lload 3
      // 0a0: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: athrow
      // 0a6: getfield a/N_.g I
      // 0a9: aload 5
      // 0ab: ifnull 0d9
      // 0ae: iload 7
      // 0b0: if_icmpeq 0cc
      // 0b3: goto 0c0
      // 0b6: ldc2_w 6323590259566900757
      // 0b9: lload 3
      // 0ba: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: athrow
      // 0c0: bipush 0
      // 0c1: ireturn
      // 0c2: ldc2_w 6323590259566900757
      // 0c5: lload 3
      // 0c6: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: athrow
      // 0cc: bipush 1
      // 0cd: aload 0
      // 0ce: getfield a/N_.M I
      // 0d1: aload 0
      // 0d2: getfield a/N_.g I
      // 0d5: idiv
      // 0d6: invokestatic java/lang/Math.max (II)I
      // 0d9: istore 8
      // 0db: aload 0
      // 0dc: getfield a/N_.B Lit/unimi/dsi/fastutil/objects/Object2ObjectOpenHashMap;
      // 0df: invokevirtual it/unimi/dsi/fastutil/objects/Object2ObjectOpenHashMap.size ()I
      // 0e2: aload 5
      // 0e4: ifnull 10c
      // 0e7: bipush 1
      // 0e8: iadd
      // 0e9: iload 8
      // 0eb: iload 8
      // 0ed: imul
      // 0ee: if_icmpgt 10f
      // 0f1: goto 0fe
      // 0f4: ldc2_w 6323590259566900757
      // 0f7: lload 3
      // 0f8: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: athrow
      // 0fe: bipush 1
      // 0ff: goto 10c
      // 102: ldc2_w 6323590259566900757
      // 105: lload 3
      // 106: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: athrow
      // 10c: goto 110
      // 10f: bipush 0
      // 110: ireturn
      // try (12 -> 18): 19 a/Pl
      // try (15 -> 25): 25 a/Pl
      // try (34 -> 37): 38 a/Pl
      // try (36 -> 44): 44 a/Pl
      // try (56 -> 61): 62 a/Pl
      // try (59 -> 67): 68 a/Pl
      // try (72 -> 77): 78 a/Pl
      // try (75 -> 84): 84 a/Pl
      // try (96 -> 107): 108 a/Pl
      // try (101 -> 113): 114 a/Pl
   }

   public void m(Object var1) {
      long var2 = a ^ 58766071717521L;
      long var4 = var2 ^ 54041970406735L;
      this.m.add(var1);
      this.j(new Object[]{var4}).add(var1);
   }

   public @Nullable gd P() {
      return this.I;
   }

   public @Nullable GpuTexture T() {
      return this.y;
   }

   public @Nullable GpuTextureView P() {
      return this.Z;
   }

   public ProjectionMatrixBuffer e() {
      return this.s;
   }

   public Projection G() {
      this.L.setupOrtho(-1000.0F, 1000.0F, this.M, this.M, true);
      return this.L;
   }

   public int x() {
      return this.M;
   }

   public int X() {
      return this.g;
   }

   private ObjectOpenHashSet j(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/N_.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -6062792310892825700
      // 15: lload 2
      // 16: invokedynamic Ç (JJ)Ljava/lang/String; bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 4
      // 1f: invokestatic a/C.W ()J
      // 22: lstore 5
      // 24: ifnull 52
      // 27: lload 5
      // 29: aload 0
      // 2a: getfield a/N_.r J
      // 2d: lcmp
      // 2e: ifeq 58
      // 31: goto 3e
      // 34: ldc2_w -6061872374307288565
      // 37: lload 2
      // 38: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: aload 0
      // 3f: getfield a/N_.W Lit/unimi/dsi/fastutil/objects/ObjectOpenHashSet;
      // 42: invokevirtual it/unimi/dsi/fastutil/objects/ObjectOpenHashSet.clear ()V
      // 45: goto 52
      // 48: ldc2_w -6061872374307288565
      // 4b: lload 2
      // 4c: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: aload 0
      // 53: lload 5
      // 55: putfield a/N_.r J
      // 58: aload 0
      // 59: getfield a/N_.W Lit/unimi/dsi/fastutil/objects/ObjectOpenHashSet;
      // 5c: areturn
      // try (19 -> 25): 26 a/Pl
      // try (20 -> 33): 34 a/Pl
   }

   private int L(Object @Nullable [] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Runnable
      // 07: astore 4
      // 09: dup
      // 0a: bipush 0
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 2
      // 13: pop
      // 14: getstatic a/N_.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: lload 2
      // 1b: dup2
      // 1c: ldc2_w 99722294953809
      // 1f: lxor
      // 20: lstore 5
      // 22: dup2
      // 23: ldc2_w 11681148411545
      // 26: lxor
      // 27: lstore 7
      // 29: pop2
      // 2a: ldc2_w -4070474256626671678
      // 2d: lload 2
      // 2e: invokedynamic Ç (JJ)Ljava/lang/String; bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 36: invokevirtual net/minecraft/client/Minecraft.getWindow ()Lcom/mojang/blaze3d/platform/Window;
      // 39: invokevirtual com/mojang/blaze3d/platform/Window.getGuiScale ()I
      // 3c: istore 10
      // 3e: astore 9
      // 40: iload 10
      // 42: aload 9
      // 44: ifnull 9d
      // 47: aload 0
      // 48: getfield a/N_.C I
      // 4b: if_icmpeq 9b
      // 4e: goto 5b
      // 51: ldc2_w -4070831264824859051
      // 54: lload 2
      // 55: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: aload 0
      // 5c: aload 4
      // 5e: lload 5
      // 60: bipush 2
      // 61: anewarray 4
      // 64: dup_x2
      // 65: dup_x2
      // 66: pop
      // 67: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6a: bipush 1
      // 6b: swap
      // 6c: aastore
      // 6d: dup_x1
      // 6e: swap
      // 6f: bipush 0
      // 70: swap
      // 71: aastore
      // 72: invokevirtual a/N_.X ([Ljava/lang/Object;)V
      // 75: aload 0
      // 76: lload 7
      // 78: bipush 1
      // 79: anewarray 4
      // 7c: dup_x2
      // 7d: dup_x2
      // 7e: pop
      // 7f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 82: bipush 0
      // 83: swap
      // 84: aastore
      // 85: invokevirtual a/N_.P ([Ljava/lang/Object;)V
      // 88: aload 0
      // 89: iload 10
      // 8b: putfield a/N_.C I
      // 8e: goto 9b
      // 91: ldc2_w -4070831264824859051
      // 94: lload 2
      // 95: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: athrow
      // 9b: iload 10
      // 9d: ireturn
      // try (35 -> 41): 42 a/Pl
      // try (38 -> 79): 80 a/Pl
   }

   private void j(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Runnable
      // 007: astore 6
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast java/lang/Integer
      // 00f: invokevirtual java/lang/Integer.intValue ()I
      // 012: istore 3
      // 013: dup
      // 014: bipush 0
      // 015: aaload
      // 016: checkcast java/lang/Integer
      // 019: invokevirtual java/lang/Integer.intValue ()I
      // 01c: istore 2
      // 01d: dup
      // 01e: bipush 2
      // 01f: aaload
      // 020: checkcast java/lang/Long
      // 023: invokevirtual java/lang/Long.longValue ()J
      // 026: lstore 4
      // 028: pop
      // 029: getstatic a/N_.a J
      // 02c: lload 4
      // 02e: lxor
      // 02f: lstore 4
      // 031: lload 4
      // 033: dup2
      // 034: ldc2_w 82438472119891
      // 037: lxor
      // 038: lstore 7
      // 03a: dup2
      // 03b: ldc2_w 47119072619314
      // 03e: lxor
      // 03f: lstore 9
      // 041: pop2
      // 042: ldc2_w -6061364257557613663
      // 045: lload 4
      // 047: invokedynamic Ç (JJ)Ljava/lang/String; bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: astore 11
      // 04e: aload 0
      // 04f: aload 11
      // 051: ifnull 0c1
      // 054: getfield a/N_.I La/gd;
      // 057: ifnull 098
      // 05a: goto 068
      // 05d: ldc2_w -6061017300336833994
      // 060: lload 4
      // 062: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: athrow
      // 068: aload 0
      // 069: getfield a/N_.g I
      // 06c: aload 11
      // 06e: ifnull 0f3
      // 071: goto 07f
      // 074: ldc2_w -6061017300336833994
      // 077: lload 4
      // 079: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: athrow
      // 07f: iload 3
      // 080: lload 4
      // 082: lconst_0
      // 083: lcmp
      // 084: ifle 0f0
      // 087: if_icmpeq 0e6
      // 08a: goto 098
      // 08d: ldc2_w -6061017300336833994
      // 090: lload 4
      // 092: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: athrow
      // 098: aload 0
      // 099: aload 6
      // 09b: lload 9
      // 09d: bipush 2
      // 09e: anewarray 4
      // 0a1: dup_x2
      // 0a2: dup_x2
      // 0a3: pop
      // 0a4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a7: bipush 1
      // 0a8: swap
      // 0a9: aastore
      // 0aa: dup_x1
      // 0ab: swap
      // 0ac: bipush 0
      // 0ad: swap
      // 0ae: aastore
      // 0af: invokevirtual a/N_.X ([Ljava/lang/Object;)V
      // 0b2: aload 0
      // 0b3: goto 0c1
      // 0b6: ldc2_w -6061017300336833994
      // 0b9: lload 4
      // 0bb: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: athrow
      // 0c1: iload 2
      // 0c2: lload 7
      // 0c4: iload 3
      // 0c5: bipush 3
      // 0c6: anewarray 4
      // 0c9: dup_x1
      // 0ca: swap
      // 0cb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ce: bipush 2
      // 0cf: swap
      // 0d0: aastore
      // 0d1: dup_x2
      // 0d2: dup_x2
      // 0d3: pop
      // 0d4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d7: bipush 1
      // 0d8: swap
      // 0d9: aastore
      // 0da: dup_x1
      // 0db: swap
      // 0dc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0df: bipush 0
      // 0e0: swap
      // 0e1: aastore
      // 0e2: invokevirtual a/N_.y ([Ljava/lang/Object;)V
      // 0e5: return
      // 0e6: bipush 1
      // 0e7: aload 0
      // 0e8: getfield a/N_.M I
      // 0eb: aload 0
      // 0ec: getfield a/N_.g I
      // 0ef: idiv
      // 0f0: invokestatic java/lang/Math.max (II)I
      // 0f3: istore 12
      // 0f5: ldc2_w -7705834341870870873
      // 0f8: lload 4
      // 0fa: lcmp
      // 0fb: ifge 103
      // 0fe: aload 11
      // 100: ifnull 165
      // 103: iload 2
      // 104: iload 12
      // 106: iload 12
      // 108: imul
      // 109: if_icmpgt 126
      // 10c: goto 11a
      // 10f: ldc2_w -6061017300336833994
      // 112: lload 4
      // 114: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: athrow
      // 11a: return
      // 11b: ldc2_w -6061017300336833994
      // 11e: lload 4
      // 120: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: athrow
      // 126: aload 0
      // 127: aload 6
      // 129: lload 9
      // 12b: bipush 2
      // 12c: anewarray 4
      // 12f: dup_x2
      // 130: dup_x2
      // 131: pop
      // 132: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 135: bipush 1
      // 136: swap
      // 137: aastore
      // 138: dup_x1
      // 139: swap
      // 13a: bipush 0
      // 13b: swap
      // 13c: aastore
      // 13d: invokevirtual a/N_.X ([Ljava/lang/Object;)V
      // 140: aload 0
      // 141: iload 2
      // 142: lload 7
      // 144: iload 3
      // 145: bipush 3
      // 146: anewarray 4
      // 149: dup_x1
      // 14a: swap
      // 14b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 14e: bipush 2
      // 14f: swap
      // 150: aastore
      // 151: dup_x2
      // 152: dup_x2
      // 153: pop
      // 154: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 157: bipush 1
      // 158: swap
      // 159: aastore
      // 15a: dup_x1
      // 15b: swap
      // 15c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 15f: bipush 0
      // 160: swap
      // 161: aastore
      // 162: invokevirtual a/N_.y ([Ljava/lang/Object;)V
      // 165: return
      // try (43 -> 48): 49 a/Pl
      // try (46 -> 57): 58 a/Pl
      // try (53 -> 68): 69 a/Pl
      // try (62 -> 92): 93 a/Pl
      // try (135 -> 142): 143 a/Pl
      // try (137 -> 148): 148 a/Pl
   }

   private void X(Object @Nullable [] var1) {
      Runnable var4 = (Runnable)var1[0];
      long var2 = (Long)var1[1];
      var2 = a ^ var2;
      String var5 = c<"Ç">(8028497741746714410L, var2);

      Runnable var10000;
      label20: {
         try {
            var10000 = var4;
            if (var5 == null) {
               break label20;
            }

            if (var4 == null) {
               return;
            }
         } catch (Pl var6) {
            throw c<"Ç">(var6, 8028143087714619069L, var2);
         }

         var10000 = var4;
      }

      var10000.run();
   }

   private void y(Object[] var1) {
      long var2 = (Long)var1[1];
      int var5 = (Integer)var1[2];
      int var4 = (Integer)var1[0];
      var2 = a ^ var2;
      long var6 = var2 ^ 100221448451621L;
      long var8 = var2 ^ 100800068938512L;
      this.P(new Object[]{var8});
      this.g = var5;
      Object[] var10005 = new Object[]{null, var5};
      var10005[0] = var4;
      this.M = this.t(var10005);
      Object[] var10004 = new Object[]{null, this.M};
      var10004[0] = var6;
      this.L(var10004);
   }

   private iS n(Object[] var1) {
      int var2 = (Integer)var1[0];
      int var3 = this.M / this.g;
      int var4 = var2 % var3 * this.g;
      int var5 = var2 / var3 * this.g;
      float var6 = (float)var4 / this.M;
      float var7 = (float)(var4 + this.g) / this.M;
      float var8 = (float)(this.M - var5) / this.M;
      float var9 = var8 - (float)this.g / this.M;
      return new iS(var4, var5, var6, var8, var7, var9);
   }

   private void L(Object[] var1) {
      long var3 = (Long)var1[0];
      int var2 = (Integer)var1[1];
      var3 = a ^ var3;
      this.I = new gd(a<"n">(31520, 3511636459170684402L ^ var3), var2, var2, Dq.N());
      this.y = RenderSystem.getDevice()
         .createTexture(a<"n">(2638, 8947677134832446621L ^ var3), b<"o">(11131, 2269394154883136309L ^ var3), GpuFormat.D32_FLOAT, var2, var2, 1, 1);
      this.Z = RenderSystem.getDevice().createTextureView(this.y);
      RenderSystem.getDevice().createCommandEncoder().clearColorAndDepthTextures(this.I.a(), GuiRenderer.CLEAR_COLOR, this.y, 0.0);
   }

   private void P(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/N_.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: aload 0
      // 13: getfield a/N_.B Lit/unimi/dsi/fastutil/objects/Object2ObjectOpenHashMap;
      // 16: invokevirtual it/unimi/dsi/fastutil/objects/Object2ObjectOpenHashMap.clear ()V
      // 19: aload 0
      // 1a: getfield a/N_.m Lit/unimi/dsi/fastutil/objects/ObjectOpenHashSet;
      // 1d: invokevirtual it/unimi/dsi/fastutil/objects/ObjectOpenHashSet.clear ()V
      // 20: ldc2_w 8548575384446349026
      // 23: lload 2
      // 24: invokedynamic Ç (JJ)Ljava/lang/String; bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: aload 0
      // 2a: getfield a/N_.W Lit/unimi/dsi/fastutil/objects/ObjectOpenHashSet;
      // 2d: invokevirtual it/unimi/dsi/fastutil/objects/ObjectOpenHashSet.clear ()V
      // 30: astore 4
      // 32: aload 0
      // 33: sipush 5157
      // 36: ldc2_w 609465008135838047
      // 39: lload 2
      // 3a: lxor
      // 3b: invokedynamic o (IJ)I bsm=a/N_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: putfield a/N_.M I
      // 43: aload 0
      // 44: aload 4
      // 46: ifnull 87
      // 49: sipush 5157
      // 4c: ldc2_w 609465008135838047
      // 4f: lload 2
      // 50: lxor
      // 51: invokedynamic o (IJ)I bsm=a/N_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: putfield a/N_.g I
      // 59: aload 0
      // 5a: getfield a/N_.I La/gd;
      // 5d: ifnull 86
      // 60: goto 6d
      // 63: ldc2_w 8548361746647668597
      // 66: lload 2
      // 67: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: aload 0
      // 6e: getfield a/N_.I La/gd;
      // 71: invokevirtual a/gd.close ()V
      // 74: aload 0
      // 75: aconst_null
      // 76: putfield a/N_.I La/gd;
      // 79: goto 86
      // 7c: ldc2_w 8548361746647668597
      // 7f: lload 2
      // 80: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: athrow
      // 86: aload 0
      // 87: aload 4
      // 89: lconst_0
      // 8a: lload 2
      // 8b: lcmp
      // 8c: ifge c1
      // 8f: ifnull bf
      // 92: getfield a/N_.Z Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 95: ifnull be
      // 98: goto a5
      // 9b: ldc2_w 8548361746647668597
      // 9e: lload 2
      // 9f: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: athrow
      // a5: aload 0
      // a6: getfield a/N_.Z Lcom/mojang/blaze3d/textures/GpuTextureView;
      // a9: invokevirtual com/mojang/blaze3d/textures/GpuTextureView.close ()V
      // ac: aload 0
      // ad: aconst_null
      // ae: putfield a/N_.Z Lcom/mojang/blaze3d/textures/GpuTextureView;
      // b1: goto be
      // b4: ldc2_w 8548361746647668597
      // b7: lload 2
      // b8: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd: athrow
      // be: aload 0
      // bf: aload 4
      // c1: ifnull ec
      // c4: getfield a/N_.y Lcom/mojang/blaze3d/textures/GpuTexture;
      // c7: ifnull f0
      // ca: goto d7
      // cd: ldc2_w 8548361746647668597
      // d0: lload 2
      // d1: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d6: athrow
      // d7: aload 0
      // d8: getfield a/N_.y Lcom/mojang/blaze3d/textures/GpuTexture;
      // db: invokevirtual com/mojang/blaze3d/textures/GpuTexture.close ()V
      // de: aload 0
      // df: goto ec
      // e2: ldc2_w 8548361746647668597
      // e5: lload 2
      // e6: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/N_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // eb: athrow
      // ec: aconst_null
      // ed: putfield a/N_.y Lcom/mojang/blaze3d/textures/GpuTexture;
      // f0: return
      // try (25 -> 44): 45 a/Pl
      // try (35 -> 55): 56 a/Pl
      // try (61 -> 69): 70 a/Pl
      // try (67 -> 80): 81 a/Pl
      // try (86 -> 90): 91 a/Pl
      // try (88 -> 99): 100 a/Pl
   }

   @Override
   public void close() {
      long var1 = a ^ 129081024515766L;
      long var3 = var1 ^ 131618499622934L;
      this.P(new Object[]{var3});
   }

   private int t(Object[] var1) {
      int var3 = (Integer)var1[1];
      int var4 = Math.max(1, (Integer)var1[0]);
      int var5 = Mth.smallestSquareSide(var4 + var4 / 2);
      int var6 = Mth.smallestEncompassingPowerOfTwo(var5 * var3);
      return Math.clamp(var6, this.U, this.z);
   }

   public static void i(String var0) {
      K = var0;
   }

   public static String K() {
      return K;
   }

   static {
      long var25 = a ^ 47443737129363L;
      a();
      c<"Ç">("RONFzc", 2172991960359221208L, var25);
      Cipher var16;
      Cipher var10000 = var16 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var17 = 1; var17 < 8; var17++) {
         var10003[var17] = (byte)(var25 << var17 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var23 = new String[2];
      int var21 = 0;
      String var20 = "\u008dÎD|¾\u0007ñ\u009b[P7¢çé£\u0093ÿ\u0003ìlÓ³:9y\u001açAY\u0014®møJÛ¡bf6\u0090(\u000eæÐ´Nç¦çü\u008fÕ\u0095\u008c\u008c='9o\"Ve\u000e¼Ð1\u0094^%\u0006+Ä\u001dpb^T<Í\u009d ";
      int var22 = "\u008dÎD|¾\u0007ñ\u009b[P7¢çé£\u0093ÿ\u0003ìlÓ³:9y\u001açAY\u0014®møJÛ¡bf6\u0090(\u000eæÐ´Nç¦çü\u008fÕ\u0095\u008c\u008c='9o\"Ve\u000e¼Ð1\u0094^%\u0006+Ä\u001dpb^T<Í\u009d "
         .length();
      char var19 = '(';
      int var18 = -1;

      while (true) {
         byte[] var24 = var16.doFinal(var20.substring(++var18, var18 + var19).getBytes("ISO-8859-1"));
         String var34 = a(var24).intern();
         int var10001 = -1;
         var23[var21++] = var34;
         if ((var18 += var19) >= var22) {
            b = var23;
            c = new ConcurrentHashMap();
            h = new HashMap(13);
            Cipher var5;
            var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var6 = 1; var6 < 8; var6++) {
               var10003[var6] = (byte)(var25 << var6 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var11 = new long[2];
            int var8 = 0;
            String var9 = "\u001d\u0010lK\u001f_ÕÎÿ\u00010B[=,£";
            int var10 = "\u001d\u0010lK\u001f_ÕÎÿ\u00010B[=,£".length();
            byte var7 = 0;

            do {
               var10001 = var7;
               var7 += 8;
               byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
               var10001 = var8++;
               long var13 = (var12[0] & 255L) << 56
                  | (var12[1] & 255L) << 48
                  | (var12[2] & 255L) << 40
                  | (var12[3] & 255L) << 32
                  | (var12[4] & 255L) << 24
                  | (var12[5] & 255L) << 16
                  | (var12[6] & 255L) << 8
                  | var12[7] & 255L;
               byte[] var15 = var5.doFinal(
                  new byte[]{
                     (byte)(var13 >>> 56),
                     (byte)(var13 >>> 48),
                     (byte)(var13 >>> 40),
                     (byte)(var13 >>> 32),
                     (byte)(var13 >>> 24),
                     (byte)(var13 >>> 16),
                     (byte)(var13 >>> 8),
                     (byte)var13
                  }
               );
               long var10004 = (var15[0] & 255L) << 56
                  | (var15[1] & 255L) << 48
                  | (var15[2] & 255L) << 40
                  | (var15[3] & 255L) << 32
                  | (var15[4] & 255L) << 24
                  | (var15[5] & 255L) << 16
                  | (var15[6] & 255L) << 8
                  | var15[7] & 255L;
               byte var40 = -1;
               var11[var10001] = var10004;
            } while (var7 < var10);

            e = var11;
            f = new ConcurrentHashMap();
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var25 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long var2 = -6111352365553538729L;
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
            long var38 = (var4[0] & 255L) << 56
               | (var4[1] & 255L) << 48
               | (var4[2] & 255L) << 40
               | (var4[3] & 255L) << 32
               | (var4[4] & 255L) << 24
               | (var4[5] & 255L) << 16
               | (var4[6] & 255L) << 8
               | var4[7] & 255L;
            byte var33 = -1;
            i = var38;
            return;
         }

         var19 = var20.charAt(var18);
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 19783;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])d.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/N_", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = b[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = c.putIfAbsent(var10, var13);
      if (var10000 == null) {
         var10000 = var13;
      }

      return (String)var10000;
   }

   private static String a(int var0, long var1, String var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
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
         throw new RuntimeException("a/N_" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31706;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = f.get(var14);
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
      long var5 = e[var3];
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
      Object[] var9 = (Object[])h.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            h.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/N_", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = f.putIfAbsent(var14, var17);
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

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/N_" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      }

      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 17;
         case 1 -> 14;
         case 2 -> 53;
         case 3 -> 59;
         case 4 -> 29;
         case 5 -> 31;
         case 6 -> 48;
         case 7 -> 7;
         case 8 -> 55;
         case 9 -> 34;
         case 10 -> 26;
         case 11 -> 27;
         case 12 -> 45;
         case 13 -> 54;
         case 14 -> 1;
         case 15 -> 3;
         case 16 -> 30;
         case 17 -> 10;
         case 18 -> 33;
         case 19 -> 38;
         case 20 -> 24;
         case 21 -> 47;
         case 22 -> 42;
         case 23 -> 4;
         case 24 -> 44;
         case 25 -> 15;
         case 26 -> 52;
         case 27 -> 50;
         case 28 -> 9;
         case 29 -> 62;
         case 30 -> 16;
         case 31 -> 5;
         case 32 -> 63;
         case 33 -> 25;
         case 34 -> 11;
         case 35 -> 49;
         case 36 -> 8;
         case 37 -> 12;
         case 38 -> 0;
         case 39 -> 2;
         case 40 -> 60;
         case 41 -> 56;
         case 42 -> 41;
         case 43 -> 22;
         case 44 -> 23;
         case 45 -> 61;
         case 46 -> 37;
         case 47 -> 39;
         case 48 -> 18;
         case 49 -> 57;
         case 50 -> 43;
         case 51 -> 40;
         case 52 -> 32;
         case 53 -> 35;
         case 54 -> 58;
         case 55 -> 36;
         case 56 -> 6;
         case 57 -> 19;
         case 58 -> 13;
         case 59 -> 28;
         case 60 -> 46;
         case 61 -> 51;
         case 62 -> 21;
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

      k[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      j[0] = ")S\u0019\u0011";
      j[1] = "\u0016htYBY\u001dge\u0016?A\u000e`l_";
      j[2] = void.class;
      k[2] = "java/lang/Void";
      j[3] = "\u0016sjx";
      j[4] = "vo-H";
      j[5] = boolean.class;
      k[5] = "java/lang/Boolean";
      j[6] = "t+\u0018J1X\u007f$\t\u0005PVt/\r_";
      j[7] = "\t0\u0013_X;\u000b#\u00000\\GTc\u001b\u0000R=\n2\u000eT5}T(ZWO#\u0005=\u000e0";
      j[8] = ",@z-ajf[($\u0013{\u0017\u0016,q\":(X+!\"\u0003.I\u007f?qq~Jvt\u0013";
      j[9] = "\u0014EZ\u001f,\u001c\u0016VIp `JESI\"Y\u0015\u0011_\u0000AY\u0010CS\u00123\t\u0013J\u0018p";
      j[10] = "M%>8\u001d~O6-W3\u0002\u0013%7n\u0013;Lq;'p";
      j[11] = "\u000bk4C/pApfJ]y0=b\u001fl \u000fseOl\u0019";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4], false, N_.class.getClassLoader());
            j[var4] = var5;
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            j[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  j[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(438154108020837L, 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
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
            j[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(438154108020837L, 0L);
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
                  j[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(438154108020837L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 202 && var8 != 'B' && var8 != 228 && var8 != 244) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)j[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 196) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 199) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)j[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 202) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'B') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 228) {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/N_" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
