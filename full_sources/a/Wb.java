package a;

import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.PoseStack;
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
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.object.equipment.ElytraModel;
import net.minecraft.client.model.player.PlayerCapeModel;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.PlayerModelType;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

public class Wb {
   private static final vQ U;
   private final ZE o = new ZE();
   private final LR j = this.o.u(0.0, 0.0, 0.0);
   private final O9 O;
   private Vec3 l;
   private Vec3 u;
   private RemotePlayer V;
   private PlayerModel R;
   private PlayerModel P;
   private PlayerCapeModel A;
   private PlayerCapeModel h;
   private ElytraModel s;
   private ElytraModel b;
   private PlayerModelType v;
   private v3 I;
   private br Y = br.P();
   private Ki H;
   private static final BK C;
   private static final Identifier L;
   private static final long a = odd.As(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final ConcurrentMap g;
   private static final Map i;
   private static final Object[] k = new Object[8];
   private static final String[] m = new String[8];

   public Wb(O9 var1) {
      this.O = var1;
   }

   public Wb I(br var1) {
      long var2 = a ^ 70191717217835L;
      int var4 = c<"z">(8500607723024764211L, var2);

      Wb var10000;
      br var10001;
      label22: {
         label21: {
            try {
               var10000 = this;
               var10001 = var1;
               if (var4 != 0) {
                  break label22;
               }

               if (var1 == null) {
                  break label21;
               }
            } catch (Pl var5) {
               throw c<"z">(var5, 8500758645474226582L, var2);
            }

            var10001 = var1;
            break label22;
         }

         var10001 = br.P();
      }

      var10000.Y = var10001;
      return this;
   }

   public void P(Vec3 var1) {
      try {
         if (var1 == null) {
            return;
         }
      } catch (Pl var2) {
         throw a(var2);
      }

      this.l = var1;
      this.u = var1;
      this.j.B(var1.x, var1.y, var1.z);
   }

   public void W(Vec3 var1, AbstractClientPlayer var2) {
      long var3 = a ^ 58478456558301L;
      long var5 = var3 ^ 22527186354889L;
      this.P(var1);
      this.u(new Object[]{var5, var2});
   }

   public void a(Vec3 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Wb.a J
      // 03: ldc2_w 750416616760
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 6839567983503435296
      // 0b: lload 2
      // 0c: invokedynamic z (JJ)I bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 1
      // 14: iload 4
      // 16: ifne 40
      // 19: ifnonnull 2a
      // 1c: goto 29
      // 1f: ldc2_w 6839839230535686789
      // 22: lload 2
      // 23: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: athrow
      // 29: return
      // 2a: aload 0
      // 2b: iload 4
      // 2d: ifne 54
      // 30: getfield a/Wb.u Lnet/minecraft/world/phys/Vec3;
      // 33: goto 40
      // 36: ldc2_w 6839839230535686789
      // 39: lload 2
      // 3a: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: ifnonnull 53
      // 43: aload 0
      // 44: aload 1
      // 45: invokevirtual a/Wb.P (Lnet/minecraft/world/phys/Vec3;)V
      // 48: return
      // 49: ldc2_w 6839839230535686789
      // 4c: lload 2
      // 4d: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: aload 0
      // 54: iload 4
      // 56: ifne 88
      // 59: getfield a/Wb.u Lnet/minecraft/world/phys/Vec3;
      // 5c: aload 1
      // 5d: invokevirtual net/minecraft/world/phys/Vec3.distanceToSqr (Lnet/minecraft/world/phys/Vec3;)D
      // 60: ldc2_w 9.999999747378752E-6
      // 63: dcmpg
      // 64: ifgt 7f
      // 67: goto 74
      // 6a: ldc2_w 6839839230535686789
      // 6d: lload 2
      // 6e: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: athrow
      // 74: return
      // 75: ldc2_w 6839839230535686789
      // 78: lload 2
      // 79: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: athrow
      // 7f: aload 0
      // 80: aload 0
      // 81: getfield a/Wb.u Lnet/minecraft/world/phys/Vec3;
      // 84: putfield a/Wb.l Lnet/minecraft/world/phys/Vec3;
      // 87: aload 0
      // 88: aload 1
      // 89: putfield a/Wb.u Lnet/minecraft/world/phys/Vec3;
      // 8c: return
      // try (8 -> 12): 13 a/Pl
      // try (18 -> 22): 23 a/Pl
      // try (27 -> 32): 32 a/Pl
      // try (37 -> 45): 46 a/Pl
      // try (39 -> 51): 51 a/Pl
   }

   public void G(Vec3 var1, AbstractClientPlayer var2) {
      long var3 = a ^ 45656016804448L;
      long var5 = var3 ^ 9708940839540L;
      this.a(var1);
      this.u(new Object[]{var5, var2});
   }

   public @Nullable Vec3 j() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Wb.a J
      // 03: ldc2_w 96531162865478
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -7163729806374755234
      // 0b: lload 1
      // 0c: invokedynamic z (JJ)I bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifne 37
      // 17: getfield a/Wb.u Lnet/minecraft/world/phys/Vec3;
      // 1a: ifnonnull 36
      // 1d: goto 2a
      // 20: ldc2_w -7163631687293691653
      // 23: lload 1
      // 24: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aconst_null
      // 2b: areturn
      // 2c: ldc2_w -7163631687293691653
      // 2f: lload 1
      // 30: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: iload 3
      // 38: ifne 61
      // 3b: getfield a/Wb.Y La/br;
      // 3e: invokevirtual a/br.U ()Z
      // 41: ifeq 60
      // 44: goto 51
      // 47: ldc2_w -7163631687293691653
      // 4a: lload 1
      // 4b: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: aload 0
      // 52: getfield a/Wb.u Lnet/minecraft/world/phys/Vec3;
      // 55: areturn
      // 56: ldc2_w -7163631687293691653
      // 59: lload 1
      // 5a: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: athrow
      // 60: aload 0
      // 61: iload 3
      // 62: ifne 8e
      // 65: getfield a/Wb.l Lnet/minecraft/world/phys/Vec3;
      // 68: ifnonnull 8d
      // 6b: goto 78
      // 6e: ldc2_w -7163631687293691653
      // 71: lload 1
      // 72: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: aload 0
      // 79: aload 0
      // 7a: getfield a/Wb.u Lnet/minecraft/world/phys/Vec3;
      // 7d: invokevirtual a/Wb.P (Lnet/minecraft/world/phys/Vec3;)V
      // 80: goto 8d
      // 83: ldc2_w -7163631687293691653
      // 86: lload 1
      // 87: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: athrow
      // 8d: aload 0
      // 8e: getfield a/Wb.j La/LR;
      // 91: aload 0
      // 92: getfield a/Wb.u Lnet/minecraft/world/phys/Vec3;
      // 95: getfield net/minecraft/world/phys/Vec3.x D
      // 98: aload 0
      // 99: getfield a/Wb.u Lnet/minecraft/world/phys/Vec3;
      // 9c: getfield net/minecraft/world/phys/Vec3.y D
      // 9f: aload 0
      // a0: getfield a/Wb.u Lnet/minecraft/world/phys/Vec3;
      // a3: getfield net/minecraft/world/phys/Vec3.z D
      // a6: getstatic a/Wb.U La/vQ;
      // a9: invokevirtual a/LR.j (DDDLa/t;)V
      // ac: new net/minecraft/world/phys/Vec3
      // af: dup
      // b0: aload 0
      // b1: getfield a/Wb.j La/LR;
      // b4: invokevirtual a/LR.H ()D
      // b7: aload 0
      // b8: getfield a/Wb.j La/LR;
      // bb: invokevirtual a/LR.w ()D
      // be: aload 0
      // bf: getfield a/Wb.j La/LR;
      // c2: invokevirtual a/LR.A ()D
      // c5: invokespecial net/minecraft/world/phys/Vec3.<init> (DDD)V
      // c8: areturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 20): 20 a/Pl
      // try (25 -> 30): 31 a/Pl
      // try (27 -> 38): 38 a/Pl
      // try (43 -> 47): 48 a/Pl
      // try (45 -> 56): 57 a/Pl
   }

   public void G(float param1, AbstractClientPlayer param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Wb.a J
      // 003: ldc2_w 10789955358505
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 132162275663024
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 120540385452057
      // 014: lxor
      // 015: lstore 7
      // 017: dup2
      // 018: ldc2_w 118347440446706
      // 01b: lxor
      // 01c: lstore 9
      // 01e: dup2
      // 01f: ldc2_w 6212728972279
      // 022: lxor
      // 023: lstore 11
      // 025: dup2
      // 026: ldc2_w 75151083544360
      // 029: lxor
      // 02a: lstore 13
      // 02c: pop2
      // 02d: ldc2_w 5546893862683964703
      // 030: lload 3
      // 031: invokedynamic z (JJ)I bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: aload 0
      // 037: invokevirtual a/Wb.j ()Lnet/minecraft/world/phys/Vec3;
      // 03a: astore 16
      // 03c: istore 15
      // 03e: aload 2
      // 03f: ifnull 054
      // 042: aload 16
      // 044: ifnonnull 05f
      // 047: goto 054
      // 04a: ldc2_w 5547015220070205588
      // 04d: lload 3
      // 04e: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: athrow
      // 054: return
      // 055: ldc2_w 5547015220070205588
      // 058: lload 3
      // 059: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: athrow
      // 05f: aload 0
      // 060: iload 15
      // 062: ifeq 0a9
      // 065: aload 2
      // 066: lload 5
      // 068: aload 16
      // 06a: fload 1
      // 06b: bipush 4
      // 06c: anewarray 4
      // 06f: dup_x1
      // 070: swap
      // 071: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 074: bipush 3
      // 075: swap
      // 076: aastore
      // 077: dup_x1
      // 078: swap
      // 079: bipush 2
      // 07a: swap
      // 07b: aastore
      // 07c: dup_x2
      // 07d: dup_x2
      // 07e: pop
      // 07f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 082: bipush 1
      // 083: swap
      // 084: aastore
      // 085: dup_x1
      // 086: swap
      // 087: bipush 0
      // 088: swap
      // 089: aastore
      // 08a: invokevirtual a/Wb.x ([Ljava/lang/Object;)Z
      // 08d: ifeq 0a8
      // 090: goto 09d
      // 093: ldc2_w 5547015220070205588
      // 096: lload 3
      // 097: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: athrow
      // 09d: return
      // 09e: ldc2_w 5547015220070205588
      // 0a1: lload 3
      // 0a2: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: athrow
      // 0a8: aload 0
      // 0a9: iload 15
      // 0ab: ifeq 0d2
      // 0ae: getfield a/Wb.O La/O9;
      // 0b1: getstatic a/O9.d La/O9;
      // 0b4: if_acmpne 0fe
      // 0b7: goto 0c4
      // 0ba: ldc2_w 5547015220070205588
      // 0bd: lload 3
      // 0be: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: athrow
      // 0c4: aload 0
      // 0c5: goto 0d2
      // 0c8: ldc2_w 5547015220070205588
      // 0cb: lload 3
      // 0cc: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: athrow
      // 0d2: iload 15
      // 0d4: ifeq 0f8
      // 0d7: getfield a/Wb.I La/v3;
      // 0da: ifnull 0fe
      // 0dd: goto 0ea
      // 0e0: ldc2_w 5547015220070205588
      // 0e3: lload 3
      // 0e4: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: athrow
      // 0ea: aload 0
      // 0eb: goto 0f8
      // 0ee: ldc2_w 5547015220070205588
      // 0f1: lload 3
      // 0f2: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: athrow
      // 0f8: getfield a/Wb.I La/v3;
      // 0fb: goto 102
      // 0fe: aload 2
      // 0ff: invokestatic a/v3.o (Lnet/minecraft/client/player/AbstractClientPlayer;)La/v3;
      // 102: astore 17
      // 104: iload 15
      // 106: aload 0
      // 107: aload 17
      // 109: invokevirtual a/v3.z6 ()La/Qy;
      // 10c: invokevirtual a/Qy.C9 ()Lnet/minecraft/world/entity/player/PlayerModelType;
      // 10f: lload 13
      // 111: bipush 2
      // 112: anewarray 4
      // 115: dup_x2
      // 116: dup_x2
      // 117: pop
      // 118: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11b: bipush 1
      // 11c: swap
      // 11d: aastore
      // 11e: dup_x1
      // 11f: swap
      // 120: bipush 0
      // 121: swap
      // 122: aastore
      // 123: invokevirtual a/Wb.L ([Ljava/lang/Object;)V
      // 126: aload 0
      // 127: lload 7
      // 129: aload 17
      // 12b: aload 16
      // 12d: bipush 3
      // 12e: anewarray 4
      // 131: dup_x1
      // 132: swap
      // 133: bipush 2
      // 134: swap
      // 135: aastore
      // 136: dup_x1
      // 137: swap
      // 138: bipush 1
      // 139: swap
      // 13a: aastore
      // 13b: dup_x2
      // 13c: dup_x2
      // 13d: pop
      // 13e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 141: bipush 0
      // 142: swap
      // 143: aastore
      // 144: invokevirtual a/Wb.a ([Ljava/lang/Object;)V
      // 147: invokestatic a/C02.h ()Lcom/mojang/blaze3d/vertex/PoseStack;
      // 14a: astore 18
      // 14c: ifeq 1f1
      // 14f: getstatic a/NH.V [I
      // 152: aload 0
      // 153: getfield a/Wb.Y La/br;
      // 156: invokevirtual a/br.X ()La/CNW;
      // 159: invokevirtual a/CNW.ordinal ()I
      // 15c: iaload
      // 15d: tableswitch 414 1 3 37 153 240
      // 178: ldc2_w 5547015220070205588
      // 17b: lload 3
      // 17c: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: athrow
      // 182: aload 0
      // 183: lload 9
      // 185: aload 18
      // 187: fload 1
      // 188: aload 17
      // 18a: aload 17
      // 18c: invokevirtual a/v3.z6 ()La/Qy;
      // 18f: invokevirtual a/Qy.Jn ()Lnet/minecraft/resources/Identifier;
      // 192: aload 17
      // 194: invokevirtual a/v3.z6 ()La/Qy;
      // 197: invokevirtual a/Qy.Jo ()Lnet/minecraft/resources/Identifier;
      // 19a: aload 0
      // 19b: getfield a/Wb.Y La/br;
      // 19e: invokevirtual a/br.T ()La/od;
      // 1a1: aload 0
      // 1a2: getfield a/Wb.Y La/br;
      // 1a5: invokevirtual a/br.Q ()F
      // 1a8: bipush 8
      // 1aa: anewarray 4
      // 1ad: dup_x1
      // 1ae: swap
      // 1af: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1b2: bipush 7
      // 1b4: swap
      // 1b5: aastore
      // 1b6: dup_x1
      // 1b7: swap
      // 1b8: bipush 6
      // 1ba: swap
      // 1bb: aastore
      // 1bc: dup_x1
      // 1bd: swap
      // 1be: bipush 5
      // 1bf: swap
      // 1c0: aastore
      // 1c1: dup_x1
      // 1c2: swap
      // 1c3: bipush 4
      // 1c4: swap
      // 1c5: aastore
      // 1c6: dup_x1
      // 1c7: swap
      // 1c8: bipush 3
      // 1c9: swap
      // 1ca: aastore
      // 1cb: dup_x1
      // 1cc: swap
      // 1cd: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1d0: bipush 2
      // 1d1: swap
      // 1d2: aastore
      // 1d3: dup_x1
      // 1d4: swap
      // 1d5: bipush 1
      // 1d6: swap
      // 1d7: aastore
      // 1d8: dup_x2
      // 1d9: dup_x2
      // 1da: pop
      // 1db: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1de: bipush 0
      // 1df: swap
      // 1e0: aastore
      // 1e1: invokevirtual a/Wb.H ([Ljava/lang/Object;)V
      // 1e4: goto 1f1
      // 1e7: ldc2_w 5547015220070205588
      // 1ea: lload 3
      // 1eb: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0: athrow
      // 1f1: iload 15
      // 1f3: ifne 2fb
      // 1f6: aload 0
      // 1f7: lload 11
      // 1f9: aload 18
      // 1fb: fload 1
      // 1fc: aload 17
      // 1fe: aload 17
      // 200: invokevirtual a/v3.z6 ()La/Qy;
      // 203: invokevirtual a/Qy.Jn ()Lnet/minecraft/resources/Identifier;
      // 206: aload 17
      // 208: invokevirtual a/v3.z6 ()La/Qy;
      // 20b: invokevirtual a/Qy.Jo ()Lnet/minecraft/resources/Identifier;
      // 20e: bipush 6
      // 210: anewarray 4
      // 213: dup_x1
      // 214: swap
      // 215: bipush 5
      // 216: swap
      // 217: aastore
      // 218: dup_x1
      // 219: swap
      // 21a: bipush 4
      // 21b: swap
      // 21c: aastore
      // 21d: dup_x1
      // 21e: swap
      // 21f: bipush 3
      // 220: swap
      // 221: aastore
      // 222: dup_x1
      // 223: swap
      // 224: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 227: bipush 2
      // 228: swap
      // 229: aastore
      // 22a: dup_x1
      // 22b: swap
      // 22c: bipush 1
      // 22d: swap
      // 22e: aastore
      // 22f: dup_x2
      // 230: dup_x2
      // 231: pop
      // 232: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 235: bipush 0
      // 236: swap
      // 237: aastore
      // 238: invokevirtual a/Wb.s ([Ljava/lang/Object;)V
      // 23b: iload 15
      // 23d: ifne 2fb
      // 240: goto 24d
      // 243: ldc2_w 5547015220070205588
      // 246: lload 3
      // 247: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24c: athrow
      // 24d: aload 0
      // 24e: lload 11
      // 250: aload 18
      // 252: fload 1
      // 253: aload 17
      // 255: aload 17
      // 257: invokevirtual a/v3.z6 ()La/Qy;
      // 25a: invokevirtual a/Qy.Jn ()Lnet/minecraft/resources/Identifier;
      // 25d: aload 17
      // 25f: invokevirtual a/v3.z6 ()La/Qy;
      // 262: invokevirtual a/Qy.Jo ()Lnet/minecraft/resources/Identifier;
      // 265: bipush 6
      // 267: anewarray 4
      // 26a: dup_x1
      // 26b: swap
      // 26c: bipush 5
      // 26d: swap
      // 26e: aastore
      // 26f: dup_x1
      // 270: swap
      // 271: bipush 4
      // 272: swap
      // 273: aastore
      // 274: dup_x1
      // 275: swap
      // 276: bipush 3
      // 277: swap
      // 278: aastore
      // 279: dup_x1
      // 27a: swap
      // 27b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 27e: bipush 2
      // 27f: swap
      // 280: aastore
      // 281: dup_x1
      // 282: swap
      // 283: bipush 1
      // 284: swap
      // 285: aastore
      // 286: dup_x2
      // 287: dup_x2
      // 288: pop
      // 289: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 28c: bipush 0
      // 28d: swap
      // 28e: aastore
      // 28f: invokevirtual a/Wb.s ([Ljava/lang/Object;)V
      // 292: aload 0
      // 293: lload 9
      // 295: aload 18
      // 297: fload 1
      // 298: aload 17
      // 29a: aload 17
      // 29c: invokevirtual a/v3.z6 ()La/Qy;
      // 29f: invokevirtual a/Qy.Jn ()Lnet/minecraft/resources/Identifier;
      // 2a2: aload 17
      // 2a4: invokevirtual a/v3.z6 ()La/Qy;
      // 2a7: invokevirtual a/Qy.Jo ()Lnet/minecraft/resources/Identifier;
      // 2aa: aload 0
      // 2ab: getfield a/Wb.Y La/br;
      // 2ae: invokevirtual a/br.T ()La/od;
      // 2b1: fconst_0
      // 2b2: bipush 8
      // 2b4: anewarray 4
      // 2b7: dup_x1
      // 2b8: swap
      // 2b9: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2bc: bipush 7
      // 2be: swap
      // 2bf: aastore
      // 2c0: dup_x1
      // 2c1: swap
      // 2c2: bipush 6
      // 2c4: swap
      // 2c5: aastore
      // 2c6: dup_x1
      // 2c7: swap
      // 2c8: bipush 5
      // 2c9: swap
      // 2ca: aastore
      // 2cb: dup_x1
      // 2cc: swap
      // 2cd: bipush 4
      // 2ce: swap
      // 2cf: aastore
      // 2d0: dup_x1
      // 2d1: swap
      // 2d2: bipush 3
      // 2d3: swap
      // 2d4: aastore
      // 2d5: dup_x1
      // 2d6: swap
      // 2d7: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2da: bipush 2
      // 2db: swap
      // 2dc: aastore
      // 2dd: dup_x1
      // 2de: swap
      // 2df: bipush 1
      // 2e0: swap
      // 2e1: aastore
      // 2e2: dup_x2
      // 2e3: dup_x2
      // 2e4: pop
      // 2e5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2e8: bipush 0
      // 2e9: swap
      // 2ea: aastore
      // 2eb: invokevirtual a/Wb.H ([Ljava/lang/Object;)V
      // 2ee: goto 2fb
      // 2f1: ldc2_w 5547015220070205588
      // 2f4: lload 3
      // 2f5: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fa: athrow
      // 2fb: return
      // try (33 -> 37): 38 a/Pl
      // try (35 -> 43): 43 a/Pl
      // try (47 -> 81): 82 a/Pl
      // try (50 -> 87): 87 a/Pl
      // try (92 -> 97): 98 a/Pl
      // try (94 -> 103): 104 a/Pl
      // try (108 -> 112): 113 a/Pl
      // try (110 -> 118): 119 a/Pl
      // try (175 -> 183): 183 a/Pl
      // try (176 -> 251): 252 a/Pl
      // try (256 -> 307): 308 a/Pl
      // try (258 -> 421): 422 a/Pl
   }

   private boolean x(Object[] param1) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast net/minecraft/client/player/AbstractClientPlayer
      // 11: astore 5
      // 13: dup
      // 14: bipush 2
      // 15: aaload
      // 16: checkcast net/minecraft/world/phys/Vec3
      // 19: astore 6
      // 1b: pop
      // 1c: getstatic a/Wb.a J
      // 1f: lload 3
      // 20: lxor
      // 21: lstore 3
      // 22: ldc2_w -7811467403570402477
      // 25: lload 3
      // 26: invokedynamic z (JJ)I bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: istore 7
      // 2d: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 30: getfield net/minecraft/client/Minecraft.options Lnet/minecraft/client/Options;
      // 33: invokevirtual net/minecraft/client/Options.getCameraType ()Lnet/minecraft/client/CameraType;
      // 36: invokevirtual net/minecraft/client/CameraType.isFirstPerson ()Z
      // 39: iload 7
      // 3b: ifne 92
      // 3e: ifeq 84
      // 41: goto 4e
      // 44: ldc2_w -7811233425043253258
      // 47: lload 3
      // 48: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: aload 6
      // 50: aload 5
      // 52: invokevirtual net/minecraft/client/player/AbstractClientPlayer.position ()Lnet/minecraft/world/phys/Vec3;
      // 55: lconst_1
      // 56: lload 3
      // 57: lcmp
      // 58: ifge ad
      // 5b: iload 7
      // 5d: ifne ad
      // 60: goto 6d
      // 63: ldc2_w -7811233425043253258
      // 66: lload 3
      // 67: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: invokevirtual net/minecraft/world/phys/Vec3.distanceToSqr (Lnet/minecraft/world/phys/Vec3;)D
      // 70: ldc2_w 9.999999747378752E-6
      // 73: dcmpl
      // 74: ifle 93
      // 77: goto 84
      // 7a: ldc2_w -7811233425043253258
      // 7d: lload 3
      // 7e: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: athrow
      // 84: bipush 0
      // 85: goto 92
      // 88: ldc2_w -7811233425043253258
      // 8b: lload 3
      // 8c: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91: athrow
      // 92: ireturn
      // 93: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 96: getfield net/minecraft/client/Minecraft.gameRenderer Lnet/minecraft/client/renderer/GameRenderer;
      // 99: invokevirtual net/minecraft/client/renderer/GameRenderer.mainCamera ()Lnet/minecraft/client/Camera;
      // 9c: invokevirtual net/minecraft/client/Camera.position ()Lnet/minecraft/world/phys/Vec3;
      // 9f: aload 5
      // a1: aload 1
      // a2: bipush 3
      // a3: aaload
      // a4: checkcast java/lang/Float
      // a7: invokevirtual java/lang/Float.floatValue ()F
      // aa: invokevirtual net/minecraft/client/player/AbstractClientPlayer.getEyePosition (F)Lnet/minecraft/world/phys/Vec3;
      // ad: invokevirtual net/minecraft/world/phys/Vec3.distanceToSqr (Lnet/minecraft/world/phys/Vec3;)D
      // b0: ldc2_w 9.999999747378752E-6
      // b3: dcmpg
      // b4: iload 7
      // b6: ifne ca
      // b9: ifgt cd
      // bc: goto c9
      // bf: ldc2_w -7811233425043253258
      // c2: lload 3
      // c3: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c8: athrow
      // c9: bipush 1
      // ca: goto ce
      // cd: bipush 0
      // ce: ireturn
      // try (26 -> 33): 34 a/Pl
      // try (32 -> 47): 48 a/Pl
      // try (38 -> 56): 57 a/Pl
      // try (52 -> 62): 63 a/Pl
      // try (79 -> 85): 86 a/Pl
   }

   private void H(Object[] var1) {
      Identifier var8 = (Identifier)var1[5];
      v3 var10 = (v3)var1[3];
      PoseStack var2 = (PoseStack)var1[1];
      Identifier var9 = (Identifier)var1[4];
      float var4 = (Float)var1[2];
      long var6 = (Long)var1[0];
      var6 = a ^ var6;
      long var11 = var6 ^ 133783023338048L;
      P(() -> {
         var11 = a ^ var11;
         long var8x = var11 ^ 26013059808581L;
         Object[] var10008 = new Object[]{null, var2, var4, var10, var9, var8};
         var10008[0] = var8x;
         this.s(var10008);
      }, br.P().z((od)var1[6], CNW.o, (Float)var1[7]));
   }

   public static void P(Runnable param0, br param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Wb.a J
      // 03: ldc2_w 5263878404746
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -5090884461881687876
      // 0b: lload 2
      // 0c: invokedynamic z (JJ)I bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 0
      // 14: ifnull 41
      // 17: aload 1
      // 18: iload 4
      // 1a: ifeq 3b
      // 1d: goto 2a
      // 20: ldc2_w -5090763104659784393
      // 23: lload 2
      // 24: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: ifnull 41
      // 2d: goto 3a
      // 30: ldc2_w -5090763104659784393
      // 33: lload 2
      // 34: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aload 1
      // 3b: invokevirtual a/br.T ()La/od;
      // 3e: ifnonnull 4c
      // 41: return
      // 42: ldc2_w -5090763104659784393
      // 45: lload 2
      // 46: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: getstatic a/Wb.C La/BK;
      // 4f: aload 0
      // 50: invokevirtual a/BK.j (Ljava/lang/Runnable;)La/jf;
      // 53: aload 1
      // 54: invokevirtual a/br.T ()La/od;
      // 57: aload 1
      // 58: invokevirtual a/br.Q ()F
      // 5b: invokestatic a/w6.A (La/od;F)La/w6;
      // 5e: invokestatic a/e5.O (La/rq;La/w6;)V
      // 61: return
      // try (8 -> 13): 14 a/Pl
      // try (10 -> 19): 20 a/Pl
      // try (25 -> 28): 28 a/Pl
   }

   private void s(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 5
      // 003: aaload
      // 004: checkcast net/minecraft/resources/Identifier
      // 007: astore 3
      // 008: dup
      // 009: bipush 4
      // 00a: aaload
      // 00b: checkcast net/minecraft/resources/Identifier
      // 00e: astore 2
      // 00f: dup
      // 010: bipush 3
      // 011: aaload
      // 012: checkcast a/v3
      // 015: astore 4
      // 017: dup
      // 018: bipush 1
      // 019: aaload
      // 01a: checkcast com/mojang/blaze3d/vertex/PoseStack
      // 01d: astore 5
      // 01f: dup
      // 020: bipush 2
      // 021: aaload
      // 022: checkcast java/lang/Float
      // 025: invokevirtual java/lang/Float.floatValue ()F
      // 028: fstore 6
      // 02a: dup
      // 02b: bipush 0
      // 02c: aaload
      // 02d: checkcast java/lang/Long
      // 030: invokevirtual java/lang/Long.longValue ()J
      // 033: lstore 7
      // 035: pop
      // 036: getstatic a/Wb.a J
      // 039: lload 7
      // 03b: lxor
      // 03c: lstore 7
      // 03e: lload 7
      // 040: dup2
      // 041: ldc2_w 126528052316836
      // 044: lxor
      // 045: lstore 9
      // 047: dup2
      // 048: ldc2_w 60928633403518
      // 04b: lxor
      // 04c: lstore 11
      // 04e: dup2
      // 04f: ldc2_w 54085305357107
      // 052: lxor
      // 053: lstore 13
      // 055: dup2
      // 056: ldc2_w 74980427298509
      // 059: lxor
      // 05a: lstore 15
      // 05c: dup2
      // 05d: ldc2_w 124302207454079
      // 060: lxor
      // 061: lstore 17
      // 063: pop2
      // 064: aload 0
      // 065: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 068: invokevirtual net/minecraft/client/player/RemotePlayer.position ()Lnet/minecraft/world/phys/Vec3;
      // 06b: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 06e: getfield net/minecraft/client/Minecraft.gameRenderer Lnet/minecraft/client/renderer/GameRenderer;
      // 071: invokevirtual net/minecraft/client/renderer/GameRenderer.mainCamera ()Lnet/minecraft/client/Camera;
      // 074: invokevirtual net/minecraft/client/Camera.position ()Lnet/minecraft/world/phys/Vec3;
      // 077: invokevirtual net/minecraft/world/phys/Vec3.subtract (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 07a: astore 20
      // 07c: ldc2_w 3233553060470396218
      // 07f: lload 7
      // 081: invokedynamic z (JJ)I bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: aload 5
      // 088: invokevirtual com/mojang/blaze3d/vertex/PoseStack.pushPose ()V
      // 08b: aload 5
      // 08d: aload 20
      // 08f: getfield net/minecraft/world/phys/Vec3.x D
      // 092: aload 20
      // 094: getfield net/minecraft/world/phys/Vec3.y D
      // 097: aload 20
      // 099: getfield net/minecraft/world/phys/Vec3.z D
      // 09c: invokevirtual com/mojang/blaze3d/vertex/PoseStack.translate (DDD)V
      // 09f: fload 6
      // 0a1: aload 0
      // 0a2: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 0a5: getfield net/minecraft/client/player/RemotePlayer.yBodyRotO F
      // 0a8: aload 0
      // 0a9: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 0ac: getfield net/minecraft/client/player/RemotePlayer.yBodyRot F
      // 0af: invokestatic net/minecraft/util/Mth.lerp (FFF)F
      // 0b2: fstore 21
      // 0b4: aload 5
      // 0b6: getstatic com/mojang/math/Axis.YP Lcom/mojang/math/Axis;
      // 0b9: ldc_w 180.0
      // 0bc: fload 21
      // 0be: fsub
      // 0bf: invokeinterface com/mojang/math/Axis.rotationDegrees (F)Lorg/joml/Quaternionf; 2
      // 0c4: invokevirtual com/mojang/blaze3d/vertex/PoseStack.mulPose (Lorg/joml/Quaternionfc;)V
      // 0c7: aload 0
      // 0c8: aload 5
      // 0ca: aload 4
      // 0cc: lload 17
      // 0ce: fload 6
      // 0d0: bipush 4
      // 0d1: anewarray 4
      // 0d4: dup_x1
      // 0d5: swap
      // 0d6: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0d9: bipush 3
      // 0da: swap
      // 0db: aastore
      // 0dc: dup_x2
      // 0dd: dup_x2
      // 0de: pop
      // 0df: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e2: bipush 2
      // 0e3: swap
      // 0e4: aastore
      // 0e5: dup_x1
      // 0e6: swap
      // 0e7: bipush 1
      // 0e8: swap
      // 0e9: aastore
      // 0ea: dup_x1
      // 0eb: swap
      // 0ec: bipush 0
      // 0ed: swap
      // 0ee: aastore
      // 0ef: invokevirtual a/Wb.I ([Ljava/lang/Object;)V
      // 0f2: aload 0
      // 0f3: aload 5
      // 0f5: bipush 1
      // 0f6: anewarray 4
      // 0f9: dup_x1
      // 0fa: swap
      // 0fb: bipush 0
      // 0fc: swap
      // 0fd: aastore
      // 0fe: invokevirtual a/Wb.S ([Ljava/lang/Object;)V
      // 101: istore 19
      // 103: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 106: invokevirtual net/minecraft/client/Minecraft.getEntityRenderDispatcher ()Lnet/minecraft/client/renderer/entity/EntityRenderDispatcher;
      // 109: aload 0
      // 10a: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 10d: invokevirtual net/minecraft/client/renderer/entity/EntityRenderDispatcher.getPlayerRenderer (Lnet/minecraft/client/player/AbstractClientPlayer;)Lnet/minecraft/client/renderer/entity/player/AvatarRenderer;
      // 110: astore 22
      // 112: new net/minecraft/client/renderer/entity/state/AvatarRenderState
      // 115: dup
      // 116: invokespecial net/minecraft/client/renderer/entity/state/AvatarRenderState.<init> ()V
      // 119: astore 23
      // 11b: aload 22
      // 11d: aload 0
      // 11e: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 121: aload 23
      // 123: fload 6
      // 125: invokevirtual net/minecraft/client/renderer/entity/player/AvatarRenderer.extractRenderState (Lnet/minecraft/world/entity/Avatar;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V
      // 128: aload 23
      // 12a: aload 4
      // 12c: invokevirtual a/v3.z6 ()La/Qy;
      // 12f: invokevirtual a/Qy.BJ ()Lnet/minecraft/world/entity/player/PlayerSkin;
      // 132: putfield net/minecraft/client/renderer/entity/state/AvatarRenderState.skin Lnet/minecraft/world/entity/player/PlayerSkin;
      // 135: aload 23
      // 137: aload 4
      // 139: invokevirtual a/v3.ZU ()La/fw;
      // 13c: invokevirtual a/fw.bS ()F
      // 13f: putfield net/minecraft/client/renderer/entity/state/AvatarRenderState.swimAmount F
      // 142: aload 23
      // 144: aload 4
      // 146: invokevirtual a/v3.ZU ()La/fw;
      // 149: invokevirtual a/fw.b5 ()Z
      // 14c: iload 19
      // 14e: ifeq 181
      // 151: putfield net/minecraft/client/renderer/entity/state/AvatarRenderState.isInWater Z
      // 154: aload 23
      // 156: aload 4
      // 158: invokevirtual a/v3.XK ()La/P1;
      // 15b: invokevirtual a/P1.N9 ()Lnet/minecraft/world/entity/Pose;
      // 15e: getstatic net/minecraft/world/entity/Pose.SWIMMING Lnet/minecraft/world/entity/Pose;
      // 161: if_acmpne 184
      // 164: goto 172
      // 167: ldc2_w 3233462486734547121
      // 16a: lload 7
      // 16c: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: athrow
      // 172: bipush 1
      // 173: goto 181
      // 176: ldc2_w 3233462486734547121
      // 179: lload 7
      // 17b: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: athrow
      // 181: goto 185
      // 184: bipush 0
      // 185: putfield net/minecraft/client/renderer/entity/state/AvatarRenderState.isVisuallySwimming Z
      // 188: aload 23
      // 18a: aload 4
      // 18c: invokevirtual a/v3.XK ()La/P1;
      // 18f: invokevirtual a/P1.F3 ()Z
      // 192: putfield net/minecraft/client/renderer/entity/state/AvatarRenderState.isFallFlying Z
      // 195: aload 23
      // 197: aload 4
      // 199: invokevirtual a/v3.XK ()La/P1;
      // 19c: invokevirtual a/P1.F3 ()Z
      // 19f: ifeq 1b3
      // 1a2: ldc_w 20.0
      // 1a5: goto 1b4
      // 1a8: ldc2_w 3233462486734547121
      // 1ab: lload 7
      // 1ad: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: athrow
      // 1b3: fconst_0
      // 1b4: putfield net/minecraft/client/renderer/entity/state/AvatarRenderState.fallFlyingTimeInTicks F
      // 1b7: lconst_1
      // 1b8: lload 7
      // 1ba: lcmp
      // 1bb: ifge 1df
      // 1be: aload 23
      // 1c0: bipush 0
      // 1c1: iload 19
      // 1c3: ifeq 20c
      // 1c6: putfield net/minecraft/client/renderer/entity/state/AvatarRenderState.shouldApplyFlyingYRot Z
      // 1c9: aload 23
      // 1cb: fconst_0
      // 1cc: putfield net/minecraft/client/renderer/entity/state/AvatarRenderState.flyingYRot F
      // 1cf: aload 23
      // 1d1: aload 4
      // 1d3: invokevirtual a/v3.hs ()La/dM;
      // 1d6: invokevirtual a/dM.e0 ()Lnet/minecraft/world/item/ItemStack;
      // 1d9: invokevirtual net/minecraft/world/item/ItemStack.copy ()Lnet/minecraft/world/item/ItemStack;
      // 1dc: putfield net/minecraft/client/renderer/entity/state/AvatarRenderState.chestEquipment Lnet/minecraft/world/item/ItemStack;
      // 1df: aload 23
      // 1e1: aload 4
      // 1e3: invokevirtual a/v3.z6 ()La/Qy;
      // 1e6: invokevirtual a/Qy.BJ ()Lnet/minecraft/world/entity/player/PlayerSkin;
      // 1e9: invokevirtual net/minecraft/world/entity/player/PlayerSkin.cape ()Lnet/minecraft/core/ClientAsset$Texture;
      // 1ec: ifnull 20f
      // 1ef: goto 1fd
      // 1f2: ldc2_w 3233462486734547121
      // 1f5: lload 7
      // 1f7: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fc: athrow
      // 1fd: bipush 1
      // 1fe: goto 20c
      // 201: ldc2_w 3233462486734547121
      // 204: lload 7
      // 206: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: athrow
      // 20c: goto 210
      // 20f: bipush 0
      // 210: putfield net/minecraft/client/renderer/entity/state/AvatarRenderState.showCape Z
      // 213: aload 0
      // 214: lload 11
      // 216: aload 23
      // 218: aload 4
      // 21a: bipush 3
      // 21b: anewarray 4
      // 21e: dup_x1
      // 21f: swap
      // 220: bipush 2
      // 221: swap
      // 222: aastore
      // 223: dup_x1
      // 224: swap
      // 225: bipush 1
      // 226: swap
      // 227: aastore
      // 228: dup_x2
      // 229: dup_x2
      // 22a: pop
      // 22b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 22e: bipush 0
      // 22f: swap
      // 230: aastore
      // 231: invokevirtual a/Wb.T ([Ljava/lang/Object;)V
      // 234: aload 0
      // 235: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 238: getfield net/minecraft/client/player/RemotePlayer.walkAnimation Lnet/minecraft/world/entity/WalkAnimationState;
      // 23b: checkcast net/minecraft/world/entity/WalkAnimationState
      // 23e: astore 24
      // 240: aload 23
      // 242: aload 0
      // 243: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 246: getfield net/minecraft/client/player/RemotePlayer.walkAnimation Lnet/minecraft/world/entity/WalkAnimationState;
      // 249: invokevirtual net/minecraft/world/entity/WalkAnimationState.speed ()F
      // 24c: putfield net/minecraft/client/renderer/entity/state/AvatarRenderState.walkAnimationSpeed F
      // 24f: aload 23
      // 251: aload 24
      // 253: getfield net/minecraft/world/entity/WalkAnimationState.position F
      // 256: putfield net/minecraft/client/renderer/entity/state/AvatarRenderState.walkAnimationPos F
      // 259: aload 0
      // 25a: getfield a/Wb.R Lnet/minecraft/client/model/player/PlayerModel;
      // 25d: aload 23
      // 25f: invokevirtual net/minecraft/client/model/player/PlayerModel.setupAnim (Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;)V
      // 262: aload 0
      // 263: getfield a/Wb.R Lnet/minecraft/client/model/player/PlayerModel;
      // 266: getfield net/minecraft/client/model/player/PlayerModel.leftPants Lnet/minecraft/client/model/geom/ModelPart;
      // 269: bipush 1
      // 26a: putfield net/minecraft/client/model/geom/ModelPart.visible Z
      // 26d: aload 0
      // 26e: getfield a/Wb.R Lnet/minecraft/client/model/player/PlayerModel;
      // 271: getfield net/minecraft/client/model/player/PlayerModel.rightPants Lnet/minecraft/client/model/geom/ModelPart;
      // 274: bipush 1
      // 275: putfield net/minecraft/client/model/geom/ModelPart.visible Z
      // 278: aload 0
      // 279: getfield a/Wb.R Lnet/minecraft/client/model/player/PlayerModel;
      // 27c: getfield net/minecraft/client/model/player/PlayerModel.leftSleeve Lnet/minecraft/client/model/geom/ModelPart;
      // 27f: bipush 1
      // 280: putfield net/minecraft/client/model/geom/ModelPart.visible Z
      // 283: aload 0
      // 284: getfield a/Wb.R Lnet/minecraft/client/model/player/PlayerModel;
      // 287: getfield net/minecraft/client/model/player/PlayerModel.rightSleeve Lnet/minecraft/client/model/geom/ModelPart;
      // 28a: bipush 1
      // 28b: putfield net/minecraft/client/model/geom/ModelPart.visible Z
      // 28e: aload 0
      // 28f: getfield a/Wb.R Lnet/minecraft/client/model/player/PlayerModel;
      // 292: getfield net/minecraft/client/model/player/PlayerModel.jacket Lnet/minecraft/client/model/geom/ModelPart;
      // 295: bipush 1
      // 296: putfield net/minecraft/client/model/geom/ModelPart.visible Z
      // 299: aload 0
      // 29a: getfield a/Wb.R Lnet/minecraft/client/model/player/PlayerModel;
      // 29d: getfield net/minecraft/client/model/player/PlayerModel.hat Lnet/minecraft/client/model/geom/ModelPart;
      // 2a0: bipush 1
      // 2a1: putfield net/minecraft/client/model/geom/ModelPart.visible Z
      // 2a4: aload 0
      // 2a5: getfield a/Wb.P Lnet/minecraft/client/model/player/PlayerModel;
      // 2a8: getfield net/minecraft/client/model/player/PlayerModel.leftPants Lnet/minecraft/client/model/geom/ModelPart;
      // 2ab: bipush 1
      // 2ac: putfield net/minecraft/client/model/geom/ModelPart.visible Z
      // 2af: aload 0
      // 2b0: getfield a/Wb.P Lnet/minecraft/client/model/player/PlayerModel;
      // 2b3: getfield net/minecraft/client/model/player/PlayerModel.rightPants Lnet/minecraft/client/model/geom/ModelPart;
      // 2b6: bipush 1
      // 2b7: putfield net/minecraft/client/model/geom/ModelPart.visible Z
      // 2ba: aload 0
      // 2bb: getfield a/Wb.P Lnet/minecraft/client/model/player/PlayerModel;
      // 2be: getfield net/minecraft/client/model/player/PlayerModel.leftSleeve Lnet/minecraft/client/model/geom/ModelPart;
      // 2c1: bipush 1
      // 2c2: putfield net/minecraft/client/model/geom/ModelPart.visible Z
      // 2c5: aload 0
      // 2c6: getfield a/Wb.P Lnet/minecraft/client/model/player/PlayerModel;
      // 2c9: getfield net/minecraft/client/model/player/PlayerModel.rightSleeve Lnet/minecraft/client/model/geom/ModelPart;
      // 2cc: bipush 1
      // 2cd: putfield net/minecraft/client/model/geom/ModelPart.visible Z
      // 2d0: aload 0
      // 2d1: getfield a/Wb.P Lnet/minecraft/client/model/player/PlayerModel;
      // 2d4: getfield net/minecraft/client/model/player/PlayerModel.jacket Lnet/minecraft/client/model/geom/ModelPart;
      // 2d7: bipush 1
      // 2d8: putfield net/minecraft/client/model/geom/ModelPart.visible Z
      // 2db: aload 0
      // 2dc: getfield a/Wb.P Lnet/minecraft/client/model/player/PlayerModel;
      // 2df: getfield net/minecraft/client/model/player/PlayerModel.hat Lnet/minecraft/client/model/geom/ModelPart;
      // 2e2: bipush 1
      // 2e3: putfield net/minecraft/client/model/geom/ModelPart.visible Z
      // 2e6: aload 23
      // 2e8: fconst_0
      // 2e9: invokestatic net/minecraft/client/renderer/entity/LivingEntityRenderer.getOverlayCoords (Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;F)I
      // 2ec: istore 25
      // 2ee: aload 23
      // 2f0: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.lightCoords I
      // 2f3: istore 26
      // 2f5: aload 0
      // 2f6: lload 13
      // 2f8: aload 23
      // 2fa: bipush 2
      // 2fb: anewarray 4
      // 2fe: dup_x1
      // 2ff: swap
      // 300: bipush 1
      // 301: swap
      // 302: aastore
      // 303: dup_x2
      // 304: dup_x2
      // 305: pop
      // 306: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 309: bipush 0
      // 30a: swap
      // 30b: aastore
      // 30c: invokevirtual a/Wb.C ([Ljava/lang/Object;)Lnet/minecraft/resources/Identifier;
      // 30f: astore 27
      // 311: aload 3
      // 312: ifnull 34d
      // 315: aload 0
      // 316: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 319: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST Lnet/minecraft/world/entity/EquipmentSlot;
      // 31c: invokevirtual net/minecraft/client/player/RemotePlayer.getItemBySlot (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
      // 31f: getstatic net/minecraft/world/item/Items.ELYTRA Lnet/minecraft/world/item/Item;
      // 322: invokevirtual net/minecraft/world/item/ItemStack.is (Ljava/lang/Object;)Z
      // 325: iload 19
      // 327: ifeq 34a
      // 32a: goto 338
      // 32d: ldc2_w 3233462486734547121
      // 330: lload 7
      // 332: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 337: athrow
      // 338: ifne 34d
      // 33b: goto 349
      // 33e: ldc2_w 3233462486734547121
      // 341: lload 7
      // 343: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 348: athrow
      // 349: bipush 1
      // 34a: goto 34e
      // 34d: bipush 0
      // 34e: istore 28
      // 350: aload 0
      // 351: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 354: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST Lnet/minecraft/world/entity/EquipmentSlot;
      // 357: invokevirtual net/minecraft/client/player/RemotePlayer.getItemBySlot (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
      // 35a: getstatic net/minecraft/world/item/Items.ELYTRA Lnet/minecraft/world/item/Item;
      // 35d: invokevirtual net/minecraft/world/item/ItemStack.is (Ljava/lang/Object;)Z
      // 360: ifeq 385
      // 363: aload 27
      // 365: ifnull 385
      // 368: goto 376
      // 36b: ldc2_w 3233462486734547121
      // 36e: lload 7
      // 370: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 375: athrow
      // 376: bipush 1
      // 377: goto 386
      // 37a: ldc2_w 3233462486734547121
      // 37d: lload 7
      // 37f: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 384: athrow
      // 385: bipush 0
      // 386: istore 29
      // 388: aload 0
      // 389: getfield a/Wb.Y La/br;
      // 38c: invokevirtual a/br.T ()Z
      // 38f: iload 19
      // 391: ifeq 558
      // 394: ifeq 541
      // 397: goto 3a5
      // 39a: ldc2_w 3233462486734547121
      // 39d: lload 7
      // 39f: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a4: athrow
      // 3a5: aload 0
      // 3a6: aload 5
      // 3a8: aload 0
      // 3a9: getfield a/Wb.R Lnet/minecraft/client/model/player/PlayerModel;
      // 3ac: aload 0
      // 3ad: getfield a/Wb.P Lnet/minecraft/client/model/player/PlayerModel;
      // 3b0: lload 9
      // 3b2: dup2_x1
      // 3b3: pop2
      // 3b4: aload 2
      // 3b5: iload 26
      // 3b7: iload 25
      // 3b9: bipush 7
      // 3bb: anewarray 4
      // 3be: dup_x1
      // 3bf: swap
      // 3c0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3c3: bipush 6
      // 3c5: swap
      // 3c6: aastore
      // 3c7: dup_x1
      // 3c8: swap
      // 3c9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3cc: bipush 5
      // 3cd: swap
      // 3ce: aastore
      // 3cf: dup_x1
      // 3d0: swap
      // 3d1: bipush 4
      // 3d2: swap
      // 3d3: aastore
      // 3d4: dup_x1
      // 3d5: swap
      // 3d6: bipush 3
      // 3d7: swap
      // 3d8: aastore
      // 3d9: dup_x2
      // 3da: dup_x2
      // 3db: pop
      // 3dc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3df: bipush 2
      // 3e0: swap
      // 3e1: aastore
      // 3e2: dup_x1
      // 3e3: swap
      // 3e4: bipush 1
      // 3e5: swap
      // 3e6: aastore
      // 3e7: dup_x1
      // 3e8: swap
      // 3e9: bipush 0
      // 3ea: swap
      // 3eb: aastore
      // 3ec: invokevirtual a/Wb.d ([Ljava/lang/Object;)V
      // 3ef: aload 23
      // 3f1: iload 19
      // 3f3: ifeq 4a1
      // 3f6: goto 404
      // 3f9: ldc2_w 3233462486734547121
      // 3fc: lload 7
      // 3fe: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 403: athrow
      // 404: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.isInvisible Z
      // 407: ifne 49f
      // 40a: goto 418
      // 40d: ldc2_w 3233462486734547121
      // 410: lload 7
      // 412: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 417: athrow
      // 418: iload 28
      // 41a: lload 7
      // 41c: ldc2_w -5044085120664879903
      // 41f: lcmp
      // 420: ifle 4a4
      // 423: iload 19
      // 425: ifeq 4a4
      // 428: goto 436
      // 42b: ldc2_w 3233462486734547121
      // 42e: lload 7
      // 430: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 435: athrow
      // 436: ifeq 49f
      // 439: goto 447
      // 43c: ldc2_w 3233462486734547121
      // 43f: lload 7
      // 441: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 446: athrow
      // 447: aload 0
      // 448: aload 5
      // 44a: aload 0
      // 44b: getfield a/Wb.h Lnet/minecraft/client/model/player/PlayerCapeModel;
      // 44e: aload 0
      // 44f: getfield a/Wb.A Lnet/minecraft/client/model/player/PlayerCapeModel;
      // 452: lload 9
      // 454: dup2_x1
      // 455: pop2
      // 456: aload 3
      // 457: iload 26
      // 459: iload 25
      // 45b: bipush 7
      // 45d: anewarray 4
      // 460: dup_x1
      // 461: swap
      // 462: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 465: bipush 6
      // 467: swap
      // 468: aastore
      // 469: dup_x1
      // 46a: swap
      // 46b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 46e: bipush 5
      // 46f: swap
      // 470: aastore
      // 471: dup_x1
      // 472: swap
      // 473: bipush 4
      // 474: swap
      // 475: aastore
      // 476: dup_x1
      // 477: swap
      // 478: bipush 3
      // 479: swap
      // 47a: aastore
      // 47b: dup_x2
      // 47c: dup_x2
      // 47d: pop
      // 47e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 481: bipush 2
      // 482: swap
      // 483: aastore
      // 484: dup_x1
      // 485: swap
      // 486: bipush 1
      // 487: swap
      // 488: aastore
      // 489: dup_x1
      // 48a: swap
      // 48b: bipush 0
      // 48c: swap
      // 48d: aastore
      // 48e: invokevirtual a/Wb.d ([Ljava/lang/Object;)V
      // 491: goto 49f
      // 494: ldc2_w 3233462486734547121
      // 497: lload 7
      // 499: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49e: athrow
      // 49f: aload 23
      // 4a1: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.isInvisible Z
      // 4a4: iload 19
      // 4a6: ifeq 4bc
      // 4a9: ifne 66a
      // 4ac: goto 4ba
      // 4af: ldc2_w 3233462486734547121
      // 4b2: lload 7
      // 4b4: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b9: athrow
      // 4ba: iload 29
      // 4bc: ifeq 66a
      // 4bf: aload 5
      // 4c1: lload 7
      // 4c3: lconst_0
      // 4c4: lcmp
      // 4c5: iflt 66c
      // 4c8: invokevirtual com/mojang/blaze3d/vertex/PoseStack.pushPose ()V
      // 4cb: iload 19
      // 4cd: aload 5
      // 4cf: fconst_0
      // 4d0: fconst_0
      // 4d1: ldc_w 0.125
      // 4d4: invokevirtual com/mojang/blaze3d/vertex/PoseStack.translate (FFF)V
      // 4d7: aload 0
      // 4d8: getfield a/Wb.s Lnet/minecraft/client/model/object/equipment/ElytraModel;
      // 4db: aload 23
      // 4dd: invokevirtual net/minecraft/client/model/object/equipment/ElytraModel.setupAnim (Lnet/minecraft/client/renderer/entity/state/HumanoidRenderState;)V
      // 4e0: aload 0
      // 4e1: aload 5
      // 4e3: aload 0
      // 4e4: getfield a/Wb.s Lnet/minecraft/client/model/object/equipment/ElytraModel;
      // 4e7: aload 0
      // 4e8: getfield a/Wb.b Lnet/minecraft/client/model/object/equipment/ElytraModel;
      // 4eb: lload 9
      // 4ed: dup2_x1
      // 4ee: pop2
      // 4ef: aload 27
      // 4f1: iload 26
      // 4f3: iload 25
      // 4f5: bipush 7
      // 4f7: anewarray 4
      // 4fa: dup_x1
      // 4fb: swap
      // 4fc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4ff: bipush 6
      // 501: swap
      // 502: aastore
      // 503: dup_x1
      // 504: swap
      // 505: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 508: bipush 5
      // 509: swap
      // 50a: aastore
      // 50b: dup_x1
      // 50c: swap
      // 50d: bipush 4
      // 50e: swap
      // 50f: aastore
      // 510: dup_x1
      // 511: swap
      // 512: bipush 3
      // 513: swap
      // 514: aastore
      // 515: dup_x2
      // 516: dup_x2
      // 517: pop
      // 518: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 51b: bipush 2
      // 51c: swap
      // 51d: aastore
      // 51e: dup_x1
      // 51f: swap
      // 520: bipush 1
      // 521: swap
      // 522: aastore
      // 523: dup_x1
      // 524: swap
      // 525: bipush 0
      // 526: swap
      // 527: aastore
      // 528: invokevirtual a/Wb.d ([Ljava/lang/Object;)V
      // 52b: aload 5
      // 52d: invokevirtual com/mojang/blaze3d/vertex/PoseStack.popPose ()V
      // 530: ifne 66a
      // 533: goto 541
      // 536: ldc2_w 3233462486734547121
      // 539: lload 7
      // 53b: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 540: athrow
      // 541: ldc_w 0.75
      // 544: fconst_1
      // 545: fconst_1
      // 546: fconst_1
      // 547: invokestatic net/minecraft/util/ARGB.colorFromFloat (FFFF)I
      // 54a: goto 558
      // 54d: ldc2_w 3233462486734547121
      // 550: lload 7
      // 552: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 557: athrow
      // 558: istore 30
      // 55a: aload 0
      // 55b: lload 15
      // 55d: bipush 1
      // 55e: anewarray 4
      // 561: dup_x2
      // 562: dup_x2
      // 563: pop
      // 564: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 567: bipush 0
      // 568: swap
      // 569: aastore
      // 56a: invokevirtual a/Wb.Z ([Ljava/lang/Object;)La/Ki;
      // 56d: astore 31
      // 56f: aload 31
      // 571: aload 0
      // 572: getfield a/Wb.R Lnet/minecraft/client/model/player/PlayerModel;
      // 575: aload 5
      // 577: aload 0
      // 578: getfield a/Wb.R Lnet/minecraft/client/model/player/PlayerModel;
      // 57b: aload 2
      // 57c: invokevirtual net/minecraft/client/model/player/PlayerModel.renderType (Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/rendertype/RenderType;
      // 57f: iload 26
      // 581: iload 25
      // 583: iload 30
      // 585: invokevirtual a/Ki.s (Lnet/minecraft/client/model/Model;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;III)V
      // 588: aload 23
      // 58a: iload 19
      // 58c: ifeq 5f9
      // 58f: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.isInvisible Z
      // 592: ifne 5f7
      // 595: goto 5a3
      // 598: ldc2_w 3233462486734547121
      // 59b: lload 7
      // 59d: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a2: athrow
      // 5a3: iload 28
      // 5a5: lconst_0
      // 5a6: lload 7
      // 5a8: lcmp
      // 5a9: ifge 5fc
      // 5ac: iload 19
      // 5ae: ifeq 5fc
      // 5b1: goto 5bf
      // 5b4: ldc2_w 3233462486734547121
      // 5b7: lload 7
      // 5b9: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5be: athrow
      // 5bf: ifeq 5f7
      // 5c2: goto 5d0
      // 5c5: ldc2_w 3233462486734547121
      // 5c8: lload 7
      // 5ca: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5cf: athrow
      // 5d0: aload 31
      // 5d2: aload 0
      // 5d3: getfield a/Wb.h Lnet/minecraft/client/model/player/PlayerCapeModel;
      // 5d6: aload 5
      // 5d8: aload 0
      // 5d9: getfield a/Wb.h Lnet/minecraft/client/model/player/PlayerCapeModel;
      // 5dc: aload 3
      // 5dd: invokevirtual net/minecraft/client/model/player/PlayerCapeModel.renderType (Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/rendertype/RenderType;
      // 5e0: iload 26
      // 5e2: iload 25
      // 5e4: iload 30
      // 5e6: invokevirtual a/Ki.s (Lnet/minecraft/client/model/Model;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;III)V
      // 5e9: goto 5f7
      // 5ec: ldc2_w 3233462486734547121
      // 5ef: lload 7
      // 5f1: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f6: athrow
      // 5f7: aload 23
      // 5f9: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.isInvisible Z
      // 5fc: iload 19
      // 5fe: ifeq 614
      // 601: ifne 658
      // 604: goto 612
      // 607: ldc2_w 3233462486734547121
      // 60a: lload 7
      // 60c: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 611: athrow
      // 612: iload 29
      // 614: ifeq 658
      // 617: aload 5
      // 619: invokevirtual com/mojang/blaze3d/vertex/PoseStack.pushPose ()V
      // 61c: aload 5
      // 61e: fconst_0
      // 61f: fconst_0
      // 620: ldc_w 0.125
      // 623: invokevirtual com/mojang/blaze3d/vertex/PoseStack.translate (FFF)V
      // 626: aload 0
      // 627: getfield a/Wb.s Lnet/minecraft/client/model/object/equipment/ElytraModel;
      // 62a: aload 23
      // 62c: invokevirtual net/minecraft/client/model/object/equipment/ElytraModel.setupAnim (Lnet/minecraft/client/renderer/entity/state/HumanoidRenderState;)V
      // 62f: aload 31
      // 631: aload 0
      // 632: getfield a/Wb.s Lnet/minecraft/client/model/object/equipment/ElytraModel;
      // 635: aload 5
      // 637: aload 27
      // 639: invokestatic net/minecraft/client/renderer/rendertype/RenderTypes.armorCutoutNoCull (Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/rendertype/RenderType;
      // 63c: iload 26
      // 63e: iload 25
      // 640: iload 30
      // 642: invokevirtual a/Ki.s (Lnet/minecraft/client/model/Model;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;III)V
      // 645: aload 5
      // 647: invokevirtual com/mojang/blaze3d/vertex/PoseStack.popPose ()V
      // 64a: goto 658
      // 64d: ldc2_w 3233462486734547121
      // 650: lload 7
      // 652: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 657: athrow
      // 658: aload 31
      // 65a: invokevirtual a/Ki.g ()V
      // 65d: goto 66a
      // 660: astore 32
      // 662: aload 31
      // 664: invokevirtual a/Ki.g ()V
      // 667: aload 32
      // 669: athrow
      // 66a: aload 5
      // 66c: invokevirtual com/mojang/blaze3d/vertex/PoseStack.popPose ()V
      // 66f: return
      // try (764 -> 788): 789 a/Pl
      // try (755 -> 758): 759 a/Pl
      // try (730 -> 748): 749 a/Pl
      // try (718 -> 731): 732 a/Pl
      // try (711 -> 725): 726 a/Pl
      // try (696 -> 713): 714 a/Pl
      // try (594 -> 677): 678 a/Pl
      // try (593 -> 667): 668 a/Pl
      // try (584 -> 587): 588 a/Pl
      // try (517 -> 577): 578 a/Pl
      // try (505 -> 518): 519 a/Pl
      // try (498 -> 512): 513 a/Pl
      // try (436 -> 500): 501 a/Pl
      // try (430 -> 493): 494 a/Pl
      // try (425 -> 431): 432 a/Pl
      // try (410 -> 419): 419 a/Pl
      // try (403 -> 412): 413 a/Pl
      // try (380 -> 394): 395 a/Pl
      // try (378 -> 388): 389 a/Pl
      // try (219 -> 241): 242 a/Pl
      // try (210 -> 235): 236 a/Pl
      // try (192 -> 205): 205 a/Pl
      // try (172 -> 185): 186 a/Pl
      // try (150 -> 179): 180 a/Pl
      // try (696 -> 793): 796 null
      // try (796 -> 797): 796 null
   }

   private Ki Z(Object[] param1) {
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
      // 0c: getstatic a/Wb.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 6467255094521127179
      // 15: lload 2
      // 16: invokedynamic z (JJ)I bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: istore 4
      // 1d: aload 0
      // 1e: iload 4
      // 20: ifne 4f
      // 23: getfield a/Wb.H La/Ki;
      // 26: ifnonnull 4e
      // 29: goto 36
      // 2c: ldc2_w 6467368502612417966
      // 2f: lload 2
      // 30: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: new a/Ki
      // 3a: dup
      // 3b: invokespecial a/Ki.<init> ()V
      // 3e: putfield a/Wb.H La/Ki;
      // 41: goto 4e
      // 44: ldc2_w 6467368502612417966
      // 47: lload 2
      // 48: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: aload 0
      // 4f: getfield a/Wb.H La/Ki;
      // 52: areturn
      // try (16 -> 21): 22 a/Pl
      // try (19 -> 31): 32 a/Pl
   }

   private void d(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 5
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast net/minecraft/client/model/Model
      // 012: astore 2
      // 013: dup
      // 014: bipush 5
      // 015: aaload
      // 016: checkcast java/lang/Integer
      // 019: invokevirtual java/lang/Integer.intValue ()I
      // 01c: istore 3
      // 01d: dup
      // 01e: bipush 3
      // 01f: aaload
      // 020: checkcast net/minecraft/client/model/Model
      // 023: astore 7
      // 025: dup
      // 026: bipush 6
      // 028: aaload
      // 029: checkcast java/lang/Integer
      // 02c: invokevirtual java/lang/Integer.intValue ()I
      // 02f: istore 9
      // 031: pop
      // 032: getstatic a/Wb.a J
      // 035: lload 5
      // 037: lxor
      // 038: lstore 5
      // 03a: lload 5
      // 03c: dup2
      // 03d: ldc2_w 132687565044787
      // 040: lxor
      // 041: lstore 10
      // 043: dup2
      // 044: ldc2_w 13464557358519
      // 047: lxor
      // 048: lstore 12
      // 04a: dup2
      // 04b: ldc2_w 118532582136651
      // 04e: lxor
      // 04f: dup2
      // 050: bipush 48
      // 052: lushr
      // 053: l2i
      // 054: istore 14
      // 056: dup2
      // 057: bipush 16
      // 059: lshl
      // 05a: bipush 48
      // 05c: lushr
      // 05d: l2i
      // 05e: istore 15
      // 060: dup2
      // 061: bipush 32
      // 063: lshl
      // 064: bipush 32
      // 066: lushr
      // 067: l2i
      // 068: istore 16
      // 06a: pop2
      // 06b: pop2
      // 06c: ldc2_w 7325650294695418956
      // 06f: lload 5
      // 071: invokedynamic z (JJ)I bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: getstatic com/mojang/blaze3d/vertex/DefaultVertexFormat.POSITION_TEX Lcom/mojang/blaze3d/vertex/VertexFormat;
      // 079: invokevirtual com/mojang/blaze3d/vertex/VertexFormat.getVertexSize ()I
      // 07c: sipush 30931
      // 07f: ldc2_w 525581296238093805
      // 082: lload 5
      // 084: lxor
      // 085: invokedynamic m (IJ)I bsm=a/Wb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: imul
      // 08b: invokestatic a/s9.B (I)La/ir;
      // 08e: astore 18
      // 090: istore 17
      // 092: getstatic com/mojang/blaze3d/vertex/DefaultVertexFormat.POSITION_TEX Lcom/mojang/blaze3d/vertex/VertexFormat;
      // 095: invokevirtual com/mojang/blaze3d/vertex/VertexFormat.getVertexSize ()I
      // 098: sipush 30931
      // 09b: ldc2_w 525581296238093805
      // 09e: lload 5
      // 0a0: lxor
      // 0a1: invokedynamic m (IJ)I bsm=a/Wb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: imul
      // 0a7: invokestatic a/s9.B (I)La/ir;
      // 0aa: astore 19
      // 0ac: new com/mojang/blaze3d/vertex/BufferBuilder
      // 0af: dup
      // 0b0: aload 18
      // 0b2: invokevirtual a/ir.j ()Lcom/mojang/blaze3d/vertex/ByteBufferBuilder;
      // 0b5: getstatic com/mojang/blaze3d/PrimitiveTopology.QUADS Lcom/mojang/blaze3d/PrimitiveTopology;
      // 0b8: getstatic com/mojang/blaze3d/vertex/DefaultVertexFormat.POSITION_TEX Lcom/mojang/blaze3d/vertex/VertexFormat;
      // 0bb: invokespecial com/mojang/blaze3d/vertex/BufferBuilder.<init> (Lcom/mojang/blaze3d/vertex/ByteBufferBuilder;Lcom/mojang/blaze3d/PrimitiveTopology;Lcom/mojang/blaze3d/vertex/VertexFormat;)V
      // 0be: astore 20
      // 0c0: new com/mojang/blaze3d/vertex/BufferBuilder
      // 0c3: dup
      // 0c4: aload 19
      // 0c6: invokevirtual a/ir.j ()Lcom/mojang/blaze3d/vertex/ByteBufferBuilder;
      // 0c9: getstatic com/mojang/blaze3d/PrimitiveTopology.QUADS Lcom/mojang/blaze3d/PrimitiveTopology;
      // 0cc: getstatic com/mojang/blaze3d/vertex/DefaultVertexFormat.POSITION_TEX Lcom/mojang/blaze3d/vertex/VertexFormat;
      // 0cf: invokespecial com/mojang/blaze3d/vertex/BufferBuilder.<init> (Lcom/mojang/blaze3d/vertex/ByteBufferBuilder;Lcom/mojang/blaze3d/PrimitiveTopology;Lcom/mojang/blaze3d/vertex/VertexFormat;)V
      // 0d2: astore 21
      // 0d4: aload 2
      // 0d5: iload 17
      // 0d7: ifeq 115
      // 0da: aload 1
      // 0db: bipush 0
      // 0dc: aaload
      // 0dd: checkcast com/mojang/blaze3d/vertex/PoseStack
      // 0e0: aload 20
      // 0e2: iload 3
      // 0e3: iload 9
      // 0e5: fconst_1
      // 0e6: fconst_1
      // 0e7: fconst_1
      // 0e8: fconst_1
      // 0e9: invokestatic net/minecraft/util/ARGB.colorFromFloat (FFFF)I
      // 0ec: invokevirtual net/minecraft/client/model/Model.renderToBuffer (Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;III)V
      // 0ef: aload 7
      // 0f1: instanceof net/minecraft/client/model/HumanoidModel
      // 0f4: ifeq 134
      // 0f7: goto 105
      // 0fa: ldc2_w 7325529484913041863
      // 0fd: lload 5
      // 0ff: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: athrow
      // 105: aload 7
      // 107: goto 115
      // 10a: ldc2_w 7325529484913041863
      // 10d: lload 5
      // 10f: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: athrow
      // 115: checkcast net/minecraft/client/model/HumanoidModel
      // 118: astore 22
      // 11a: aload 0
      // 11b: lload 10
      // 11d: aload 22
      // 11f: bipush 2
      // 120: anewarray 4
      // 123: dup_x1
      // 124: swap
      // 125: bipush 1
      // 126: swap
      // 127: aastore
      // 128: dup_x2
      // 129: dup_x2
      // 12a: pop
      // 12b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 12e: bipush 0
      // 12f: swap
      // 130: aastore
      // 131: invokevirtual a/Wb.G ([Ljava/lang/Object;)V
      // 134: new com/mojang/blaze3d/vertex/PoseStack
      // 137: dup
      // 138: invokespecial com/mojang/blaze3d/vertex/PoseStack.<init> ()V
      // 13b: astore 22
      // 13d: aload 0
      // 13e: aload 22
      // 140: bipush 1
      // 141: anewarray 4
      // 144: dup_x1
      // 145: swap
      // 146: bipush 0
      // 147: swap
      // 148: aastore
      // 149: invokevirtual a/Wb.S ([Ljava/lang/Object;)V
      // 14c: aload 7
      // 14e: aload 22
      // 150: aload 21
      // 152: iload 3
      // 153: iload 9
      // 155: fconst_1
      // 156: fconst_1
      // 157: fconst_1
      // 158: fconst_1
      // 159: invokestatic net/minecraft/util/ARGB.colorFromFloat (FFFF)I
      // 15c: invokevirtual net/minecraft/client/model/Model.renderToBuffer (Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;III)V
      // 15f: aload 20
      // 161: invokevirtual com/mojang/blaze3d/vertex/BufferBuilder.build ()Lcom/mojang/blaze3d/vertex/MeshData;
      // 164: astore 23
      // 166: aload 21
      // 168: invokevirtual com/mojang/blaze3d/vertex/BufferBuilder.build ()Lcom/mojang/blaze3d/vertex/MeshData;
      // 16b: astore 24
      // 16d: aload 23
      // 16f: iload 17
      // 171: ifeq 1b4
      // 174: ifnull 1b2
      // 177: goto 185
      // 17a: ldc2_w 7325529484913041863
      // 17d: lload 5
      // 17f: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: athrow
      // 185: aload 24
      // 187: lload 5
      // 189: lconst_1
      // 18a: lcmp
      // 18b: iflt 1b4
      // 18e: iload 17
      // 190: ifeq 1b4
      // 193: goto 1a1
      // 196: ldc2_w 7325529484913041863
      // 199: lload 5
      // 19b: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0: athrow
      // 1a1: ifnonnull 253
      // 1a4: goto 1b2
      // 1a7: ldc2_w 7325529484913041863
      // 1aa: lload 5
      // 1ac: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: athrow
      // 1b2: aload 24
      // 1b4: iload 17
      // 1b6: lload 5
      // 1b8: lconst_0
      // 1b9: lcmp
      // 1ba: ifle 1e8
      // 1bd: ifeq 1e6
      // 1c0: ifnull 1e4
      // 1c3: goto 1d1
      // 1c6: ldc2_w 7325529484913041863
      // 1c9: lload 5
      // 1cb: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: athrow
      // 1d1: aload 24
      // 1d3: invokevirtual com/mojang/blaze3d/vertex/MeshData.close ()V
      // 1d6: goto 1e4
      // 1d9: ldc2_w 7325529484913041863
      // 1dc: lload 5
      // 1de: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: athrow
      // 1e4: aload 23
      // 1e6: iload 17
      // 1e8: ifeq 1fe
      // 1eb: ifnull 201
      // 1ee: goto 1fc
      // 1f1: ldc2_w 7325529484913041863
      // 1f4: lload 5
      // 1f6: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fb: athrow
      // 1fc: aload 23
      // 1fe: invokevirtual com/mojang/blaze3d/vertex/MeshData.close ()V
      // 201: aload 19
      // 203: lload 5
      // 205: ldc2_w -5014442976998820070
      // 208: lcmp
      // 209: ifle 237
      // 20c: iload 17
      // 20e: ifeq 237
      // 211: ifnull 235
      // 214: goto 222
      // 217: ldc2_w 7325529484913041863
      // 21a: lload 5
      // 21c: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: athrow
      // 222: aload 19
      // 224: invokevirtual a/ir.close ()V
      // 227: goto 235
      // 22a: ldc2_w 7325529484913041863
      // 22d: lload 5
      // 22f: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 234: athrow
      // 235: aload 18
      // 237: iload 17
      // 239: ifeq 24f
      // 23c: ifnull 252
      // 23f: goto 24d
      // 242: ldc2_w 7325529484913041863
      // 245: lload 5
      // 247: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24c: athrow
      // 24d: aload 18
      // 24f: invokevirtual a/ir.close ()V
      // 252: return
      // 253: getstatic com/mojang/blaze3d/vertex/DefaultVertexFormat.POSITION_TEX_COLOR Lcom/mojang/blaze3d/vertex/VertexFormat;
      // 256: invokevirtual com/mojang/blaze3d/vertex/VertexFormat.getVertexSize ()I
      // 259: sipush 30931
      // 25c: ldc2_w 525581296238093805
      // 25f: lload 5
      // 261: lxor
      // 262: invokedynamic m (IJ)I bsm=a/Wb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 267: imul
      // 268: invokestatic a/s9.B (I)La/ir;
      // 26b: astore 25
      // 26d: aload 0
      // 26e: aload 23
      // 270: lload 12
      // 272: aload 24
      // 274: aload 25
      // 276: invokevirtual a/ir.j ()Lcom/mojang/blaze3d/vertex/ByteBufferBuilder;
      // 279: bipush 4
      // 27a: anewarray 4
      // 27d: dup_x1
      // 27e: swap
      // 27f: bipush 3
      // 280: swap
      // 281: aastore
      // 282: dup_x1
      // 283: swap
      // 284: bipush 2
      // 285: swap
      // 286: aastore
      // 287: dup_x2
      // 288: dup_x2
      // 289: pop
      // 28a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 28d: bipush 1
      // 28e: swap
      // 28f: aastore
      // 290: dup_x1
      // 291: swap
      // 292: bipush 0
      // 293: swap
      // 294: aastore
      // 295: invokevirtual a/Wb.L ([Ljava/lang/Object;)Lcom/mojang/blaze3d/vertex/MeshData;
      // 298: astore 26
      // 29a: aload 26
      // 29c: iload 17
      // 29e: ifeq 372
      // 2a1: ifnonnull 370
      // 2a4: goto 2b2
      // 2a7: ldc2_w 7325529484913041863
      // 2aa: lload 5
      // 2ac: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b1: athrow
      // 2b2: aload 25
      // 2b4: iload 17
      // 2b6: ifeq 2cc
      // 2b9: ifnull 2cf
      // 2bc: goto 2ca
      // 2bf: ldc2_w 7325529484913041863
      // 2c2: lload 5
      // 2c4: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c9: athrow
      // 2ca: aload 25
      // 2cc: invokevirtual a/ir.close ()V
      // 2cf: aload 24
      // 2d1: ldc2_w -203691229278993116
      // 2d4: lload 5
      // 2d6: lcmp
      // 2d7: ifgt 305
      // 2da: iload 17
      // 2dc: ifeq 305
      // 2df: ifnull 303
      // 2e2: goto 2f0
      // 2e5: ldc2_w 7325529484913041863
      // 2e8: lload 5
      // 2ea: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ef: athrow
      // 2f0: aload 24
      // 2f2: invokevirtual com/mojang/blaze3d/vertex/MeshData.close ()V
      // 2f5: goto 303
      // 2f8: ldc2_w 7325529484913041863
      // 2fb: lload 5
      // 2fd: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 302: athrow
      // 303: aload 23
      // 305: iload 17
      // 307: ifeq 31d
      // 30a: ifnull 320
      // 30d: goto 31b
      // 310: ldc2_w 7325529484913041863
      // 313: lload 5
      // 315: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31a: athrow
      // 31b: aload 23
      // 31d: invokevirtual com/mojang/blaze3d/vertex/MeshData.close ()V
      // 320: aload 19
      // 322: lconst_1
      // 323: lload 5
      // 325: lcmp
      // 326: ifgt 354
      // 329: iload 17
      // 32b: ifeq 354
      // 32e: ifnull 352
      // 331: goto 33f
      // 334: ldc2_w 7325529484913041863
      // 337: lload 5
      // 339: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33e: athrow
      // 33f: aload 19
      // 341: invokevirtual a/ir.close ()V
      // 344: goto 352
      // 347: ldc2_w 7325529484913041863
      // 34a: lload 5
      // 34c: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 351: athrow
      // 352: aload 18
      // 354: iload 17
      // 356: ifeq 36c
      // 359: ifnull 36f
      // 35c: goto 36a
      // 35f: ldc2_w 7325529484913041863
      // 362: lload 5
      // 364: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 369: athrow
      // 36a: aload 18
      // 36c: invokevirtual a/ir.close ()V
      // 36f: return
      // 370: aload 26
      // 372: astore 27
      // 374: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 377: invokevirtual net/minecraft/client/Minecraft.getTextureManager ()Lnet/minecraft/client/renderer/texture/TextureManager;
      // 37a: aload 1
      // 37b: bipush 4
      // 37c: aaload
      // 37d: checkcast net/minecraft/resources/Identifier
      // 380: invokevirtual net/minecraft/client/renderer/texture/TextureManager.getTexture (Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/texture/AbstractTexture;
      // 383: astore 28
      // 385: ldc2_w 3534053936363059146
      // 388: lload 5
      // 38a: lcmp
      // 38b: ifle 3ae
      // 38e: iload 17
      // 390: getstatic a/n_.g4 La/n_;
      // 393: invokestatic a/QD.J (La/gv;)Lcom/mojang/blaze3d/pipeline/RenderPipeline;
      // 396: aload 26
      // 398: aload 0
      // 399: aload 28
      // 39b: iload 14
      // 39d: i2c
      // 39e: iload 15
      // 3a0: i2c
      // 3a1: iload 16
      // 3a3: invokedynamic accept (La/Wb;Lnet/minecraft/client/renderer/texture/AbstractTexture;CCI)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, a/Wb.lambda$renderRevealModel$0 (Lnet/minecraft/client/renderer/texture/AbstractTexture;CCILcom/mojang/blaze3d/systems/RenderPass;)V, (Lcom/mojang/blaze3d/systems/RenderPass;)V ]
      // 3a8: invokestatic a/C.i (Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lcom/mojang/blaze3d/vertex/MeshData;Ljava/util/function/Consumer;)V
      // 3ab: ifeq 3cd
      // 3ae: aload 27
      // 3b0: lload 5
      // 3b2: lconst_1
      // 3b3: lcmp
      // 3b4: iflt 3bc
      // 3b7: ifnull 3fe
      // 3ba: aload 27
      // 3bc: invokevirtual com/mojang/blaze3d/vertex/MeshData.close ()V
      // 3bf: goto 3cd
      // 3c2: ldc2_w 7325529484913041863
      // 3c5: lload 5
      // 3c7: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cc: athrow
      // 3cd: goto 3fe
      // 3d0: astore 28
      // 3d2: iload 17
      // 3d4: ifeq 3ef
      // 3d7: aload 27
      // 3d9: ifnull 3fb
      // 3dc: goto 3ea
      // 3df: ldc2_w 7325529484913041863
      // 3e2: lload 5
      // 3e4: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e9: athrow
      // 3ea: aload 27
      // 3ec: invokevirtual com/mojang/blaze3d/vertex/MeshData.close ()V
      // 3ef: goto 3fb
      // 3f2: astore 29
      // 3f4: aload 28
      // 3f6: aload 29
      // 3f8: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 3fb: aload 28
      // 3fd: athrow
      // 3fe: aload 25
      // 400: iload 17
      // 402: ifeq 418
      // 405: ifnull 44c
      // 408: goto 416
      // 40b: ldc2_w 7325529484913041863
      // 40e: lload 5
      // 410: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 415: athrow
      // 416: aload 25
      // 418: invokevirtual a/ir.close ()V
      // 41b: goto 44c
      // 41e: astore 26
      // 420: iload 17
      // 422: ifeq 43d
      // 425: aload 25
      // 427: ifnull 449
      // 42a: goto 438
      // 42d: ldc2_w 7325529484913041863
      // 430: lload 5
      // 432: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 437: athrow
      // 438: aload 25
      // 43a: invokevirtual a/ir.close ()V
      // 43d: goto 449
      // 440: astore 27
      // 442: aload 26
      // 444: aload 27
      // 446: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 449: aload 26
      // 44b: athrow
      // 44c: aload 24
      // 44e: lconst_0
      // 44f: lload 5
      // 451: lcmp
      // 452: ifge 4ae
      // 455: iload 17
      // 457: ifeq 4ae
      // 45a: ifnull 4ac
      // 45d: goto 46b
      // 460: ldc2_w 7325529484913041863
      // 463: lload 5
      // 465: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46a: athrow
      // 46b: aload 24
      // 46d: invokevirtual com/mojang/blaze3d/vertex/MeshData.close ()V
      // 470: goto 4ac
      // 473: ldc2_w 7325529484913041863
      // 476: lload 5
      // 478: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47d: athrow
      // 47e: astore 25
      // 480: iload 17
      // 482: ifeq 49d
      // 485: aload 24
      // 487: ifnull 4a9
      // 48a: goto 498
      // 48d: ldc2_w 7325529484913041863
      // 490: lload 5
      // 492: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 497: athrow
      // 498: aload 24
      // 49a: invokevirtual com/mojang/blaze3d/vertex/MeshData.close ()V
      // 49d: goto 4a9
      // 4a0: astore 26
      // 4a2: aload 25
      // 4a4: aload 26
      // 4a6: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 4a9: aload 25
      // 4ab: athrow
      // 4ac: aload 23
      // 4ae: iload 17
      // 4b0: ifeq 4c6
      // 4b3: ifnull 4fa
      // 4b6: goto 4c4
      // 4b9: ldc2_w 7325529484913041863
      // 4bc: lload 5
      // 4be: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c3: athrow
      // 4c4: aload 23
      // 4c6: invokevirtual com/mojang/blaze3d/vertex/MeshData.close ()V
      // 4c9: goto 4fa
      // 4cc: astore 24
      // 4ce: iload 17
      // 4d0: ifeq 4eb
      // 4d3: aload 23
      // 4d5: ifnull 4f7
      // 4d8: goto 4e6
      // 4db: ldc2_w 7325529484913041863
      // 4de: lload 5
      // 4e0: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e5: athrow
      // 4e6: aload 23
      // 4e8: invokevirtual com/mojang/blaze3d/vertex/MeshData.close ()V
      // 4eb: goto 4f7
      // 4ee: astore 25
      // 4f0: aload 24
      // 4f2: aload 25
      // 4f4: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 4f7: aload 24
      // 4f9: athrow
      // 4fa: aload 19
      // 4fc: lconst_1
      // 4fd: lload 5
      // 4ff: lcmp
      // 500: ifgt 55c
      // 503: iload 17
      // 505: ifeq 55c
      // 508: ifnull 55a
      // 50b: goto 519
      // 50e: ldc2_w 7325529484913041863
      // 511: lload 5
      // 513: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 518: athrow
      // 519: aload 19
      // 51b: invokevirtual a/ir.close ()V
      // 51e: goto 55a
      // 521: ldc2_w 7325529484913041863
      // 524: lload 5
      // 526: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52b: athrow
      // 52c: astore 20
      // 52e: iload 17
      // 530: ifeq 54b
      // 533: aload 19
      // 535: ifnull 557
      // 538: goto 546
      // 53b: ldc2_w 7325529484913041863
      // 53e: lload 5
      // 540: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 545: athrow
      // 546: aload 19
      // 548: invokevirtual a/ir.close ()V
      // 54b: goto 557
      // 54e: astore 21
      // 550: aload 20
      // 552: aload 21
      // 554: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 557: aload 20
      // 559: athrow
      // 55a: aload 18
      // 55c: iload 17
      // 55e: ifeq 574
      // 561: ifnull 5a8
      // 564: goto 572
      // 567: ldc2_w 7325529484913041863
      // 56a: lload 5
      // 56c: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 571: athrow
      // 572: aload 18
      // 574: invokevirtual a/ir.close ()V
      // 577: goto 5a8
      // 57a: astore 19
      // 57c: iload 17
      // 57e: ifeq 599
      // 581: aload 18
      // 583: ifnull 5a5
      // 586: goto 594
      // 589: ldc2_w 7325529484913041863
      // 58c: lload 5
      // 58e: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 593: athrow
      // 594: aload 18
      // 596: invokevirtual a/ir.close ()V
      // 599: goto 5a5
      // 59c: astore 20
      // 59e: aload 19
      // 5a0: aload 20
      // 5a2: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 5a5: aload 19
      // 5a7: athrow
      // 5a8: return
      // try (197 -> 210): 211 java/lang/Throwable
      // try (191 -> 204): 205 java/lang/Throwable
      // try (188 -> 192): 193 java/lang/Throwable
      // try (110 -> 132): 133 java/lang/Throwable
      // try (107 -> 126): 127 java/lang/Throwable
      // try (405 -> 431): 445 java/lang/Throwable
      // try (455 -> 457): 458 java/lang/Throwable
      // try (320 -> 324): 325 java/lang/Throwable
      // try (288 -> 329): 476 java/lang/Throwable
      // try (446 -> 450): 451 java/lang/Throwable
      // try (431 -> 439): 440 java/lang/Throwable
      // try (403 -> 464): 476 java/lang/Throwable
      // try (486 -> 488): 489 java/lang/Throwable
      // try (188 -> 215): 515 java/lang/Throwable
      // try (329 -> 333): 334 java/lang/Throwable
      // try (222 -> 230): 231 java/lang/Throwable
      // try (216 -> 223): 224 java/lang/Throwable
      // try (278 -> 340): 515 java/lang/Throwable
      // try (477 -> 481): 482 java/lang/Throwable
      // try (464 -> 468): 469 java/lang/Throwable
      // try (403 -> 495): 515 java/lang/Throwable
      // try (525 -> 527): 528 java/lang/Throwable
      // try (185 -> 235): 546 java/lang/Throwable
      // try (347 -> 355): 356 java/lang/Throwable
      // try (340 -> 348): 349 java/lang/Throwable
      // try (236 -> 239): 240 java/lang/Throwable
      // try (278 -> 360): 546 java/lang/Throwable
      // try (516 -> 520): 521 java/lang/Throwable
      // try (502 -> 511): 511 java/lang/Throwable
      // try (495 -> 503): 504 java/lang/Throwable
      // try (403 -> 534): 546 java/lang/Throwable
      // try (556 -> 558): 559 java/lang/Throwable
      // try (91 -> 246): 585 java/lang/Throwable
      // try (361 -> 364): 365 java/lang/Throwable
      // try (253 -> 261): 262 java/lang/Throwable
      // try (246 -> 254): 255 java/lang/Throwable
      // try (278 -> 371): 585 java/lang/Throwable
      // try (547 -> 551): 552 java/lang/Throwable
      // try (535 -> 538): 539 java/lang/Throwable
      // try (403 -> 565): 585 java/lang/Throwable
      // try (595 -> 597): 598 java/lang/Throwable
      // try (81 -> 266): 616 java/lang/Throwable
      // try (378 -> 386): 387 java/lang/Throwable
      // try (371 -> 379): 380 java/lang/Throwable
      // try (267 -> 270): 271 java/lang/Throwable
      // try (278 -> 391): 616 java/lang/Throwable
      // try (586 -> 590): 591 java/lang/Throwable
      // try (572 -> 581): 581 java/lang/Throwable
      // try (565 -> 573): 574 java/lang/Throwable
      // try (392 -> 395): 396 java/lang/Throwable
      // try (403 -> 604): 616 java/lang/Throwable
      // try (617 -> 621): 622 java/lang/Throwable
      // try (605 -> 608): 609 java/lang/Throwable
      // try (626 -> 628): 629 java/lang/Throwable
   }

   private MeshData L(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 5
      // 00c: dup
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast com/mojang/blaze3d/vertex/MeshData
      // 012: astore 2
      // 013: dup
      // 014: bipush 0
      // 015: aaload
      // 016: checkcast com/mojang/blaze3d/vertex/MeshData
      // 019: astore 3
      // 01a: pop
      // 01b: getstatic a/Wb.a J
      // 01e: lload 5
      // 020: lxor
      // 021: lstore 5
      // 023: ldc2_w 7767755312739865129
      // 026: lload 5
      // 028: invokedynamic z (JJ)I bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: aload 3
      // 02e: invokevirtual com/mojang/blaze3d/vertex/MeshData.vertexBuffer ()Ljava/nio/ByteBuffer;
      // 031: invokevirtual java/nio/ByteBuffer.duplicate ()Ljava/nio/ByteBuffer;
      // 034: invokestatic java/nio/ByteOrder.nativeOrder ()Ljava/nio/ByteOrder;
      // 037: invokevirtual java/nio/ByteBuffer.order (Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;
      // 03a: astore 8
      // 03c: aload 2
      // 03d: invokevirtual com/mojang/blaze3d/vertex/MeshData.vertexBuffer ()Ljava/nio/ByteBuffer;
      // 040: invokevirtual java/nio/ByteBuffer.duplicate ()Ljava/nio/ByteBuffer;
      // 043: invokestatic java/nio/ByteOrder.nativeOrder ()Ljava/nio/ByteOrder;
      // 046: invokevirtual java/nio/ByteBuffer.order (Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;
      // 049: astore 9
      // 04b: aload 3
      // 04c: invokevirtual com/mojang/blaze3d/vertex/MeshData.drawState ()Lcom/mojang/blaze3d/vertex/MeshData$DrawState;
      // 04f: invokevirtual com/mojang/blaze3d/vertex/MeshData$DrawState.vertexCount ()I
      // 052: istore 10
      // 054: istore 7
      // 056: iload 10
      // 058: iload 7
      // 05a: ifeq 088
      // 05d: aload 2
      // 05e: invokevirtual com/mojang/blaze3d/vertex/MeshData.drawState ()Lcom/mojang/blaze3d/vertex/MeshData$DrawState;
      // 061: invokevirtual com/mojang/blaze3d/vertex/MeshData$DrawState.vertexCount ()I
      // 064: if_icmpeq 082
      // 067: goto 075
      // 06a: ldc2_w 7767845336125108130
      // 06d: lload 5
      // 06f: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: athrow
      // 075: aconst_null
      // 076: areturn
      // 077: ldc2_w 7767845336125108130
      // 07a: lload 5
      // 07c: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: athrow
      // 082: getstatic com/mojang/blaze3d/vertex/DefaultVertexFormat.POSITION_TEX Lcom/mojang/blaze3d/vertex/VertexFormat;
      // 085: invokevirtual com/mojang/blaze3d/vertex/VertexFormat.getVertexSize ()I
      // 088: istore 11
      // 08a: ldc_w Infinity
      // 08d: fstore 12
      // 08f: ldc_w -Infinity
      // 092: fstore 13
      // 094: bipush 0
      // 095: istore 14
      // 097: iload 14
      // 099: iload 10
      // 09b: if_icmpge 0cb
      // 09e: aload 9
      // 0a0: iload 14
      // 0a2: iload 11
      // 0a4: imul
      // 0a5: bipush 4
      // 0a6: iadd
      // 0a7: invokevirtual java/nio/ByteBuffer.getFloat (I)F
      // 0aa: iload 7
      // 0ac: ifeq 0dd
      // 0af: fstore 15
      // 0b1: iload 7
      // 0b3: fload 12
      // 0b5: fload 15
      // 0b7: invokestatic java/lang/Math.min (FF)F
      // 0ba: fstore 12
      // 0bc: fload 13
      // 0be: fload 15
      // 0c0: invokestatic java/lang/Math.max (FF)F
      // 0c3: fstore 13
      // 0c5: iinc 14 1
      // 0c8: ifne 097
      // 0cb: fload 13
      // 0cd: lload 5
      // 0cf: lconst_0
      // 0d0: lcmp
      // 0d1: ifle 0aa
      // 0d4: fload 12
      // 0d6: fsub
      // 0d7: ldc_w 1.0E-4
      // 0da: invokestatic java/lang/Math.max (FF)F
      // 0dd: fstore 14
      // 0df: new com/mojang/blaze3d/vertex/BufferBuilder
      // 0e2: dup
      // 0e3: aload 1
      // 0e4: bipush 3
      // 0e5: aaload
      // 0e6: checkcast com/mojang/blaze3d/vertex/ByteBufferBuilder
      // 0e9: getstatic com/mojang/blaze3d/PrimitiveTopology.QUADS Lcom/mojang/blaze3d/PrimitiveTopology;
      // 0ec: getstatic com/mojang/blaze3d/vertex/DefaultVertexFormat.POSITION_TEX_COLOR Lcom/mojang/blaze3d/vertex/VertexFormat;
      // 0ef: invokespecial com/mojang/blaze3d/vertex/BufferBuilder.<init> (Lcom/mojang/blaze3d/vertex/ByteBufferBuilder;Lcom/mojang/blaze3d/PrimitiveTopology;Lcom/mojang/blaze3d/vertex/VertexFormat;)V
      // 0f2: astore 15
      // 0f4: bipush 0
      // 0f5: istore 16
      // 0f7: iload 16
      // 0f9: iload 10
      // 0fb: if_icmpge 1f8
      // 0fe: iload 16
      // 100: iload 11
      // 102: imul
      // 103: istore 17
      // 105: lconst_0
      // 106: aload 8
      // 108: iload 17
      // 10a: invokevirtual java/nio/ByteBuffer.getFloat (I)F
      // 10d: fstore 18
      // 10f: lload 5
      // 111: aload 8
      // 113: iload 17
      // 115: bipush 4
      // 116: iadd
      // 117: invokevirtual java/nio/ByteBuffer.getFloat (I)F
      // 11a: fstore 19
      // 11c: lcmp
      // 11d: aload 8
      // 11f: iload 17
      // 121: sipush 212
      // 124: ldc2_w 798272624468890510
      // 127: lload 5
      // 129: lxor
      // 12a: invokedynamic m (IJ)I bsm=a/Wb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: iadd
      // 130: invokevirtual java/nio/ByteBuffer.getFloat (I)F
      // 133: fstore 20
      // 135: aload 8
      // 137: iload 17
      // 139: sipush 22907
      // 13c: ldc2_w 4633438466513357352
      // 13f: lload 5
      // 141: lxor
      // 142: invokedynamic m (IJ)I bsm=a/Wb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: iadd
      // 148: invokevirtual java/nio/ByteBuffer.getFloat (I)F
      // 14b: fstore 21
      // 14d: aload 8
      // 14f: iload 17
      // 151: sipush 21374
      // 154: ldc2_w 4329055468022120481
      // 157: lload 5
      // 159: lxor
      // 15a: invokedynamic m (IJ)I bsm=a/Wb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: iadd
      // 160: invokevirtual java/nio/ByteBuffer.getFloat (I)F
      // 163: fstore 22
      // 165: aload 9
      // 167: iload 17
      // 169: bipush 4
      // 16a: iadd
      // 16b: invokevirtual java/nio/ByteBuffer.getFloat (I)F
      // 16e: fstore 23
      // 170: fload 23
      // 172: fload 12
      // 174: fsub
      // 175: fload 14
      // 177: fdiv
      // 178: fconst_0
      // 179: fconst_1
      // 17a: invokestatic net/minecraft/util/Mth.clamp (FFF)F
      // 17d: fstore 24
      // 17f: fload 24
      // 181: ldc_w 255.0
      // 184: fmul
      // 185: invokestatic net/minecraft/util/Mth.floor (F)I
      // 188: istore 25
      // 18a: ifgt 1db
      // 18d: aload 15
      // 18f: iload 7
      // 191: ifeq 1fa
      // 194: fload 18
      // 196: fload 19
      // 198: fload 20
      // 19a: invokevirtual com/mojang/blaze3d/vertex/BufferBuilder.addVertex (FFF)Lcom/mojang/blaze3d/vertex/VertexConsumer;
      // 19d: sipush 10478
      // 1a0: ldc2_w 5224025707879480242
      // 1a3: lload 5
      // 1a5: lxor
      // 1a6: invokedynamic m (IJ)I bsm=a/Wb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: iload 25
      // 1ad: sipush 10478
      // 1b0: ldc2_w 5224025707879480242
      // 1b3: lload 5
      // 1b5: lxor
      // 1b6: invokedynamic m (IJ)I bsm=a/Wb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bb: sipush 10478
      // 1be: ldc2_w 5224025707879480242
      // 1c1: lload 5
      // 1c3: lxor
      // 1c4: invokedynamic m (IJ)I bsm=a/Wb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: invokestatic net/minecraft/util/ARGB.color (IIII)I
      // 1cc: invokeinterface com/mojang/blaze3d/vertex/VertexConsumer.setColor (I)Lcom/mojang/blaze3d/vertex/VertexConsumer; 2
      // 1d1: fload 21
      // 1d3: fload 22
      // 1d5: invokeinterface com/mojang/blaze3d/vertex/VertexConsumer.setUv (FF)Lcom/mojang/blaze3d/vertex/VertexConsumer; 3
      // 1da: pop
      // 1db: iload 7
      // 1dd: iinc 16 1
      // 1e0: ifne 0f7
      // 1e3: lload 5
      // 1e5: lconst_0
      // 1e6: lcmp
      // 1e7: ifle 18d
      // 1ea: goto 1f8
      // 1ed: ldc2_w 7767845336125108130
      // 1f0: lload 5
      // 1f2: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: athrow
      // 1f8: aload 15
      // 1fa: invokevirtual com/mojang/blaze3d/vertex/BufferBuilder.build ()Lcom/mojang/blaze3d/vertex/MeshData;
      // 1fd: areturn
      // try (42 -> 49): 50 a/Pl
      // try (45 -> 56): 56 a/Pl
      // try (186 -> 218): 223 a/Pl
   }

   private void G(Object[] var1) {
      HumanoidModel var2 = (HumanoidModel)var1[1];
      long var3 = (Long)var1[0];
      var3 = a ^ var3;
      long var5 = var3 ^ 36094841417274L;
      ModelPart var10002 = var2.head;
      this.o(new Object[]{var5, var10002});
      var10002 = var2.hat;
      this.o(new Object[]{var5, var10002});
      var10002 = var2.body;
      this.o(new Object[]{var5, var10002});
      var10002 = var2.rightArm;
      this.o(new Object[]{var5, var10002});
      var10002 = var2.leftArm;
      this.o(new Object[]{var5, var10002});
      var10002 = var2.rightLeg;
      this.o(new Object[]{var5, var10002});
      var10002 = var2.leftLeg;
      this.o(new Object[]{var5, var10002});
   }

   private void o(Object[] var1) {
      long var3 = (Long)var1[0];
      ModelPart var2 = (ModelPart)var1[1];
      var3 = a ^ var3;
      int var5 = c<"z">(4008240374056095595L, var3);

      ModelPart var10000;
      label32: {
         try {
            var10000 = var2;
            if (var5 != 0) {
               break label32;
            }

            if (var2 == null) {
               return;
            }
         } catch (Pl var8) {
            throw c<"z">(var8, 4008443633903154126L, var3);
         }

         var10000 = var2;
      }

      for (ModelPart var7 : var10000.getAllParts()) {
         var7.resetPose();
         if (var5 != 0) {
            break;
         }
      }
   }

   private void L(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast net/minecraft/world/entity/player/PlayerModelType
      // 011: astore 2
      // 012: pop
      // 013: getstatic a/Wb.a J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: ldc2_w 5764655500494465227
      // 01c: lload 3
      // 01d: invokedynamic z (JJ)I bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: istore 5
      // 024: aload 0
      // 025: iload 5
      // 027: ifne 0a8
      // 02a: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 02d: ifnull 072
      // 030: goto 03d
      // 033: ldc2_w 5764837320939164782
      // 036: lload 3
      // 037: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: athrow
      // 03d: aload 0
      // 03e: lload 3
      // 03f: lconst_0
      // 040: lcmp
      // 041: ifle 0b0
      // 044: iload 5
      // 046: ifne 0b0
      // 049: goto 056
      // 04c: ldc2_w 5764837320939164782
      // 04f: lload 3
      // 050: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: athrow
      // 056: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 059: invokevirtual net/minecraft/client/player/RemotePlayer.level ()Lnet/minecraft/world/level/Level;
      // 05c: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 05f: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 062: if_acmpeq 0af
      // 065: goto 072
      // 068: ldc2_w 5764837320939164782
      // 06b: lload 3
      // 06c: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: athrow
      // 072: aload 0
      // 073: new net/minecraft/client/player/RemotePlayer
      // 076: dup
      // 077: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 07a: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 07d: new com/mojang/authlib/GameProfile
      // 080: dup
      // 081: invokestatic java/util/UUID.randomUUID ()Ljava/util/UUID;
      // 084: sipush 25929
      // 087: ldc2_w 6715769001420981688
      // 08a: lload 3
      // 08b: lxor
      // 08c: invokedynamic g (IJ)Ljava/lang/String; bsm=a/Wb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: invokespecial com/mojang/authlib/GameProfile.<init> (Ljava/util/UUID;Ljava/lang/String;)V
      // 094: invokespecial net/minecraft/client/player/RemotePlayer.<init> (Lnet/minecraft/client/multiplayer/ClientLevel;Lcom/mojang/authlib/GameProfile;)V
      // 097: putfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 09a: aload 0
      // 09b: goto 0a8
      // 09e: ldc2_w 5764837320939164782
      // 0a1: lload 3
      // 0a2: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: athrow
      // 0a8: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 0ab: bipush -1
      // 0ac: invokevirtual net/minecraft/client/player/RemotePlayer.setId (I)V
      // 0af: aload 0
      // 0b0: iload 5
      // 0b2: lload 3
      // 0b3: ldc2_w -7130090596632612264
      // 0b6: lcmp
      // 0b7: iflt 0f7
      // 0ba: ifne 0f5
      // 0bd: getfield a/Wb.h Lnet/minecraft/client/model/player/PlayerCapeModel;
      // 0c0: ifnonnull 0f4
      // 0c3: goto 0d0
      // 0c6: ldc2_w 5764837320939164782
      // 0c9: lload 3
      // 0ca: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: athrow
      // 0d0: aload 0
      // 0d1: new net/minecraft/client/model/player/PlayerCapeModel
      // 0d4: dup
      // 0d5: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 0d8: invokevirtual net/minecraft/client/Minecraft.getEntityModels ()Lnet/minecraft/client/model/geom/EntityModelSet;
      // 0db: getstatic net/minecraft/client/model/geom/ModelLayers.PLAYER_CAPE Lnet/minecraft/client/model/geom/ModelLayerLocation;
      // 0de: invokevirtual net/minecraft/client/model/geom/EntityModelSet.bakeLayer (Lnet/minecraft/client/model/geom/ModelLayerLocation;)Lnet/minecraft/client/model/geom/ModelPart;
      // 0e1: invokespecial net/minecraft/client/model/player/PlayerCapeModel.<init> (Lnet/minecraft/client/model/geom/ModelPart;)V
      // 0e4: putfield a/Wb.h Lnet/minecraft/client/model/player/PlayerCapeModel;
      // 0e7: goto 0f4
      // 0ea: ldc2_w 5764837320939164782
      // 0ed: lload 3
      // 0ee: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: athrow
      // 0f4: aload 0
      // 0f5: iload 5
      // 0f7: lconst_1
      // 0f8: lload 3
      // 0f9: lcmp
      // 0fa: ifge 13a
      // 0fd: ifne 138
      // 100: getfield a/Wb.s Lnet/minecraft/client/model/object/equipment/ElytraModel;
      // 103: ifnonnull 137
      // 106: goto 113
      // 109: ldc2_w 5764837320939164782
      // 10c: lload 3
      // 10d: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: athrow
      // 113: aload 0
      // 114: new net/minecraft/client/model/object/equipment/ElytraModel
      // 117: dup
      // 118: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 11b: invokevirtual net/minecraft/client/Minecraft.getEntityModels ()Lnet/minecraft/client/model/geom/EntityModelSet;
      // 11e: getstatic net/minecraft/client/model/geom/ModelLayers.ELYTRA Lnet/minecraft/client/model/geom/ModelLayerLocation;
      // 121: invokevirtual net/minecraft/client/model/geom/EntityModelSet.bakeLayer (Lnet/minecraft/client/model/geom/ModelLayerLocation;)Lnet/minecraft/client/model/geom/ModelPart;
      // 124: invokespecial net/minecraft/client/model/object/equipment/ElytraModel.<init> (Lnet/minecraft/client/model/geom/ModelPart;)V
      // 127: putfield a/Wb.s Lnet/minecraft/client/model/object/equipment/ElytraModel;
      // 12a: goto 137
      // 12d: ldc2_w 5764837320939164782
      // 130: lload 3
      // 131: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: athrow
      // 137: aload 0
      // 138: iload 5
      // 13a: lload 3
      // 13b: lconst_0
      // 13c: lcmp
      // 13d: iflt 17d
      // 140: ifne 17b
      // 143: getfield a/Wb.A Lnet/minecraft/client/model/player/PlayerCapeModel;
      // 146: ifnonnull 17a
      // 149: goto 156
      // 14c: ldc2_w 5764837320939164782
      // 14f: lload 3
      // 150: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: athrow
      // 156: aload 0
      // 157: new net/minecraft/client/model/player/PlayerCapeModel
      // 15a: dup
      // 15b: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 15e: invokevirtual net/minecraft/client/Minecraft.getEntityModels ()Lnet/minecraft/client/model/geom/EntityModelSet;
      // 161: getstatic net/minecraft/client/model/geom/ModelLayers.PLAYER_CAPE Lnet/minecraft/client/model/geom/ModelLayerLocation;
      // 164: invokevirtual net/minecraft/client/model/geom/EntityModelSet.bakeLayer (Lnet/minecraft/client/model/geom/ModelLayerLocation;)Lnet/minecraft/client/model/geom/ModelPart;
      // 167: invokespecial net/minecraft/client/model/player/PlayerCapeModel.<init> (Lnet/minecraft/client/model/geom/ModelPart;)V
      // 16a: putfield a/Wb.A Lnet/minecraft/client/model/player/PlayerCapeModel;
      // 16d: goto 17a
      // 170: ldc2_w 5764837320939164782
      // 173: lload 3
      // 174: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: athrow
      // 17a: aload 0
      // 17b: iload 5
      // 17d: lload 3
      // 17e: lconst_1
      // 17f: lcmp
      // 180: ifle 1c0
      // 183: ifne 1be
      // 186: getfield a/Wb.b Lnet/minecraft/client/model/object/equipment/ElytraModel;
      // 189: ifnonnull 1bd
      // 18c: goto 199
      // 18f: ldc2_w 5764837320939164782
      // 192: lload 3
      // 193: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: athrow
      // 199: aload 0
      // 19a: new net/minecraft/client/model/object/equipment/ElytraModel
      // 19d: dup
      // 19e: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 1a1: invokevirtual net/minecraft/client/Minecraft.getEntityModels ()Lnet/minecraft/client/model/geom/EntityModelSet;
      // 1a4: getstatic net/minecraft/client/model/geom/ModelLayers.ELYTRA Lnet/minecraft/client/model/geom/ModelLayerLocation;
      // 1a7: invokevirtual net/minecraft/client/model/geom/EntityModelSet.bakeLayer (Lnet/minecraft/client/model/geom/ModelLayerLocation;)Lnet/minecraft/client/model/geom/ModelPart;
      // 1aa: invokespecial net/minecraft/client/model/object/equipment/ElytraModel.<init> (Lnet/minecraft/client/model/geom/ModelPart;)V
      // 1ad: putfield a/Wb.b Lnet/minecraft/client/model/object/equipment/ElytraModel;
      // 1b0: goto 1bd
      // 1b3: ldc2_w 5764837320939164782
      // 1b6: lload 3
      // 1b7: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: athrow
      // 1bd: aload 0
      // 1be: iload 5
      // 1c0: ifne 1e4
      // 1c3: getfield a/Wb.R Lnet/minecraft/client/model/player/PlayerModel;
      // 1c6: ifnull 203
      // 1c9: goto 1d6
      // 1cc: ldc2_w 5764837320939164782
      // 1cf: lload 3
      // 1d0: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d5: athrow
      // 1d6: aload 0
      // 1d7: goto 1e4
      // 1da: ldc2_w 5764837320939164782
      // 1dd: lload 3
      // 1de: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: athrow
      // 1e4: getfield a/Wb.v Lnet/minecraft/world/entity/player/PlayerModelType;
      // 1e7: lconst_0
      // 1e8: lload 3
      // 1e9: lcmp
      // 1ea: ifgt 211
      // 1ed: iload 5
      // 1ef: ifne 211
      // 1f2: aload 2
      // 1f3: if_acmpeq 2b3
      // 1f6: goto 203
      // 1f9: ldc2_w 5764837320939164782
      // 1fc: lload 3
      // 1fd: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: athrow
      // 203: aload 2
      // 204: goto 211
      // 207: ldc2_w 5764837320939164782
      // 20a: lload 3
      // 20b: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 210: athrow
      // 211: getstatic net/minecraft/world/entity/player/PlayerModelType.SLIM Lnet/minecraft/world/entity/player/PlayerModelType;
      // 214: if_acmpne 225
      // 217: bipush 1
      // 218: goto 226
      // 21b: ldc2_w 5764837320939164782
      // 21e: lload 3
      // 21f: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 224: athrow
      // 225: bipush 0
      // 226: istore 6
      // 228: aload 0
      // 229: new net/minecraft/client/model/player/PlayerModel
      // 22c: dup
      // 22d: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 230: invokevirtual net/minecraft/client/Minecraft.getEntityModels ()Lnet/minecraft/client/model/geom/EntityModelSet;
      // 233: iload 6
      // 235: ifeq 248
      // 238: getstatic net/minecraft/client/model/geom/ModelLayers.PLAYER_SLIM Lnet/minecraft/client/model/geom/ModelLayerLocation;
      // 23b: goto 24b
      // 23e: ldc2_w 5764837320939164782
      // 241: lload 3
      // 242: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 247: athrow
      // 248: getstatic net/minecraft/client/model/geom/ModelLayers.PLAYER Lnet/minecraft/client/model/geom/ModelLayerLocation;
      // 24b: invokevirtual net/minecraft/client/model/geom/EntityModelSet.bakeLayer (Lnet/minecraft/client/model/geom/ModelLayerLocation;)Lnet/minecraft/client/model/geom/ModelPart;
      // 24e: iload 6
      // 250: invokespecial net/minecraft/client/model/player/PlayerModel.<init> (Lnet/minecraft/client/model/geom/ModelPart;Z)V
      // 253: putfield a/Wb.R Lnet/minecraft/client/model/player/PlayerModel;
      // 256: aload 0
      // 257: new net/minecraft/client/model/player/PlayerModel
      // 25a: dup
      // 25b: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 25e: invokevirtual net/minecraft/client/Minecraft.getEntityModels ()Lnet/minecraft/client/model/geom/EntityModelSet;
      // 261: iload 6
      // 263: ifeq 26c
      // 266: getstatic net/minecraft/client/model/geom/ModelLayers.PLAYER_SLIM Lnet/minecraft/client/model/geom/ModelLayerLocation;
      // 269: goto 26f
      // 26c: getstatic net/minecraft/client/model/geom/ModelLayers.PLAYER Lnet/minecraft/client/model/geom/ModelLayerLocation;
      // 26f: invokevirtual net/minecraft/client/model/geom/EntityModelSet.bakeLayer (Lnet/minecraft/client/model/geom/ModelLayerLocation;)Lnet/minecraft/client/model/geom/ModelPart;
      // 272: iload 6
      // 274: invokespecial net/minecraft/client/model/player/PlayerModel.<init> (Lnet/minecraft/client/model/geom/ModelPart;Z)V
      // 277: putfield a/Wb.P Lnet/minecraft/client/model/player/PlayerModel;
      // 27a: aload 0
      // 27b: getfield a/Wb.R Lnet/minecraft/client/model/player/PlayerModel;
      // 27e: invokevirtual net/minecraft/client/model/player/PlayerModel.getHead ()Lnet/minecraft/client/model/geom/ModelPart;
      // 281: new org/joml/Vector3f
      // 284: dup
      // 285: ldc_w -0.3
      // 288: ldc_w -0.3
      // 28b: ldc_w -0.3
      // 28e: invokespecial org/joml/Vector3f.<init> (FFF)V
      // 291: invokevirtual net/minecraft/client/model/geom/ModelPart.offsetScale (Lorg/joml/Vector3f;)V
      // 294: aload 0
      // 295: getfield a/Wb.P Lnet/minecraft/client/model/player/PlayerModel;
      // 298: invokevirtual net/minecraft/client/model/player/PlayerModel.getHead ()Lnet/minecraft/client/model/geom/ModelPart;
      // 29b: new org/joml/Vector3f
      // 29e: dup
      // 29f: ldc_w -0.3
      // 2a2: ldc_w -0.3
      // 2a5: ldc_w -0.3
      // 2a8: invokespecial org/joml/Vector3f.<init> (FFF)V
      // 2ab: invokevirtual net/minecraft/client/model/geom/ModelPart.offsetScale (Lorg/joml/Vector3f;)V
      // 2ae: aload 0
      // 2af: aload 2
      // 2b0: putfield a/Wb.v Lnet/minecraft/world/entity/player/PlayerModelType;
      // 2b3: return
      // try (21 -> 26): 27 a/Pl
      // try (24 -> 38): 39 a/Pl
      // try (31 -> 48): 49 a/Pl
      // try (43 -> 70): 71 a/Pl
      // try (79 -> 87): 88 a/Pl
      // try (85 -> 101): 102 a/Pl
      // try (107 -> 115): 116 a/Pl
      // try (113 -> 129): 130 a/Pl
      // try (135 -> 143): 144 a/Pl
      // try (141 -> 157): 158 a/Pl
      // try (163 -> 171): 172 a/Pl
      // try (169 -> 185): 186 a/Pl
      // try (191 -> 195): 196 a/Pl
      // try (193 -> 201): 202 a/Pl
      // try (206 -> 215): 216 a/Pl
      // try (213 -> 221): 222 a/Pl
      // try (226 -> 230): 230 a/Pl
      // try (236 -> 245): 245 a/Pl
   }

   private void a(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast net/minecraft/world/phys/Vec3
      // 007: astore 4
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast a/v3
      // 00f: astore 5
      // 011: dup
      // 012: bipush 0
      // 013: aaload
      // 014: checkcast java/lang/Long
      // 017: invokevirtual java/lang/Long.longValue ()J
      // 01a: lstore 2
      // 01b: pop
      // 01c: getstatic a/Wb.a J
      // 01f: lload 2
      // 020: lxor
      // 021: lstore 2
      // 022: aload 0
      // 023: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 026: aload 4
      // 028: invokevirtual net/minecraft/client/player/RemotePlayer.setPos (Lnet/minecraft/world/phys/Vec3;)V
      // 02b: aload 0
      // 02c: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 02f: aload 4
      // 031: getfield net/minecraft/world/phys/Vec3.x D
      // 034: putfield net/minecraft/client/player/RemotePlayer.xo D
      // 037: aload 0
      // 038: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 03b: aload 4
      // 03d: getfield net/minecraft/world/phys/Vec3.y D
      // 040: putfield net/minecraft/client/player/RemotePlayer.yo D
      // 043: ldc2_w -1211184236665382918
      // 046: lload 2
      // 047: invokedynamic z (JJ)I bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: aload 0
      // 04d: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 050: aload 4
      // 052: getfield net/minecraft/world/phys/Vec3.z D
      // 055: putfield net/minecraft/client/player/RemotePlayer.zo D
      // 058: aload 0
      // 059: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 05c: aload 5
      // 05e: invokevirtual a/v3.fu ()La/mu;
      // 061: invokevirtual a/mu.tR ()La/CJ6;
      // 064: invokevirtual a/CJ6.zY ()F
      // 067: invokevirtual net/minecraft/client/player/RemotePlayer.setYRot (F)V
      // 06a: aload 0
      // 06b: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 06e: aload 5
      // 070: invokevirtual a/v3.fu ()La/mu;
      // 073: invokevirtual a/mu.tR ()La/CJ6;
      // 076: invokevirtual a/CJ6.zN ()F
      // 079: invokevirtual net/minecraft/client/player/RemotePlayer.setXRot (F)V
      // 07c: aload 0
      // 07d: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 080: aload 5
      // 082: invokevirtual a/v3.fu ()La/mu;
      // 085: invokevirtual a/mu.to ()La/CJ6;
      // 088: invokevirtual a/CJ6.zY ()F
      // 08b: putfield net/minecraft/client/player/RemotePlayer.yRotO F
      // 08e: aload 0
      // 08f: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 092: aload 5
      // 094: invokevirtual a/v3.fu ()La/mu;
      // 097: invokevirtual a/mu.to ()La/CJ6;
      // 09a: invokevirtual a/CJ6.zN ()F
      // 09d: putfield net/minecraft/client/player/RemotePlayer.xRotO F
      // 0a0: aload 0
      // 0a1: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 0a4: aload 5
      // 0a6: invokevirtual a/v3.fu ()La/mu;
      // 0a9: invokevirtual a/mu.tR ()La/CJ6;
      // 0ac: invokevirtual a/CJ6.zv ()F
      // 0af: putfield net/minecraft/client/player/RemotePlayer.yBodyRot F
      // 0b2: aload 0
      // 0b3: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 0b6: aload 5
      // 0b8: invokevirtual a/v3.fu ()La/mu;
      // 0bb: invokevirtual a/mu.to ()La/CJ6;
      // 0be: invokevirtual a/CJ6.zv ()F
      // 0c1: putfield net/minecraft/client/player/RemotePlayer.yBodyRotO F
      // 0c4: aload 0
      // 0c5: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 0c8: aload 5
      // 0ca: invokevirtual a/v3.fu ()La/mu;
      // 0cd: invokevirtual a/mu.tR ()La/CJ6;
      // 0d0: invokevirtual a/CJ6.z5 ()F
      // 0d3: putfield net/minecraft/client/player/RemotePlayer.yHeadRot F
      // 0d6: aload 0
      // 0d7: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 0da: aload 5
      // 0dc: invokevirtual a/v3.fu ()La/mu;
      // 0df: invokevirtual a/mu.to ()La/CJ6;
      // 0e2: invokevirtual a/CJ6.z5 ()F
      // 0e5: putfield net/minecraft/client/player/RemotePlayer.yHeadRotO F
      // 0e8: aload 0
      // 0e9: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 0ec: aload 5
      // 0ee: invokevirtual a/v3.XK ()La/P1;
      // 0f1: invokevirtual a/P1.T_ ()I
      // 0f4: putfield net/minecraft/client/player/RemotePlayer.hurtTime I
      // 0f7: aload 0
      // 0f8: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 0fb: aload 5
      // 0fd: invokevirtual a/v3.XK ()La/P1;
      // 100: invokevirtual a/P1.TE ()I
      // 103: putfield net/minecraft/client/player/RemotePlayer.deathTime I
      // 106: aload 0
      // 107: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 10a: aload 5
      // 10c: invokevirtual a/v3.XK ()La/P1;
      // 10f: invokevirtual a/P1.N9 ()Lnet/minecraft/world/entity/Pose;
      // 112: invokevirtual net/minecraft/client/player/RemotePlayer.setPose (Lnet/minecraft/world/entity/Pose;)V
      // 115: aload 0
      // 116: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 119: aload 5
      // 11b: invokevirtual a/v3.XK ()La/P1;
      // 11e: invokevirtual a/P1.FT ()Z
      // 121: invokevirtual net/minecraft/client/player/RemotePlayer.setShiftKeyDown (Z)V
      // 124: aload 0
      // 125: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 128: aload 5
      // 12a: invokevirtual a/v3.XK ()La/P1;
      // 12d: invokevirtual a/P1.Fi ()Z
      // 130: invokevirtual net/minecraft/client/player/RemotePlayer.setSprinting (Z)V
      // 133: aload 0
      // 134: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 137: aload 5
      // 139: invokevirtual a/v3.ZU ()La/fw;
      // 13c: invokevirtual a/fw.bk ()Z
      // 13f: invokevirtual net/minecraft/client/player/RemotePlayer.setOnGround (Z)V
      // 142: istore 6
      // 144: aload 0
      // 145: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 148: aload 5
      // 14a: invokevirtual a/v3.ZU ()La/fw;
      // 14d: invokevirtual a/fw.qc ()Lnet/minecraft/world/phys/Vec3;
      // 150: invokevirtual net/minecraft/client/player/RemotePlayer.setDeltaMovement (Lnet/minecraft/world/phys/Vec3;)V
      // 153: aload 0
      // 154: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 157: getstatic net/minecraft/world/InteractionHand.MAIN_HAND Lnet/minecraft/world/InteractionHand;
      // 15a: aload 5
      // 15c: invokevirtual a/v3.hs ()La/dM;
      // 15f: invokevirtual a/dM.es ()Lnet/minecraft/world/item/ItemStack;
      // 162: invokevirtual net/minecraft/world/item/ItemStack.copy ()Lnet/minecraft/world/item/ItemStack;
      // 165: invokevirtual net/minecraft/client/player/RemotePlayer.setItemInHand (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
      // 168: aload 0
      // 169: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 16c: getstatic net/minecraft/world/InteractionHand.OFF_HAND Lnet/minecraft/world/InteractionHand;
      // 16f: aload 5
      // 171: invokevirtual a/v3.hs ()La/dM;
      // 174: invokevirtual a/dM.eH ()Lnet/minecraft/world/item/ItemStack;
      // 177: invokevirtual net/minecraft/world/item/ItemStack.copy ()Lnet/minecraft/world/item/ItemStack;
      // 17a: invokevirtual net/minecraft/client/player/RemotePlayer.setItemInHand (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
      // 17d: aload 0
      // 17e: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 181: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST Lnet/minecraft/world/entity/EquipmentSlot;
      // 184: aload 5
      // 186: invokevirtual a/v3.hs ()La/dM;
      // 189: invokevirtual a/dM.e0 ()Lnet/minecraft/world/item/ItemStack;
      // 18c: invokevirtual net/minecraft/world/item/ItemStack.copy ()Lnet/minecraft/world/item/ItemStack;
      // 18f: invokevirtual net/minecraft/client/player/RemotePlayer.setItemSlot (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
      // 192: aload 0
      // 193: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 196: getfield net/minecraft/client/player/RemotePlayer.walkAnimation Lnet/minecraft/world/entity/WalkAnimationState;
      // 199: checkcast net/minecraft/world/entity/WalkAnimationState
      // 19c: astore 7
      // 19e: aload 0
      // 19f: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 1a2: getfield net/minecraft/client/player/RemotePlayer.walkAnimation Lnet/minecraft/world/entity/WalkAnimationState;
      // 1a5: aload 5
      // 1a7: invokevirtual a/v3.ZU ()La/fw;
      // 1aa: invokevirtual a/fw.bZ ()F
      // 1ad: invokevirtual net/minecraft/world/entity/WalkAnimationState.setSpeed (F)V
      // 1b0: aload 7
      // 1b2: aload 5
      // 1b4: invokevirtual a/v3.ZU ()La/fw;
      // 1b7: invokevirtual a/fw.bc ()F
      // 1ba: putfield net/minecraft/world/entity/WalkAnimationState.position F
      // 1bd: aload 0
      // 1be: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 1c1: aload 5
      // 1c3: iload 6
      // 1c5: ifne 1f0
      // 1c8: invokevirtual a/v3.XK ()La/P1;
      // 1cb: invokevirtual a/P1.F3 ()Z
      // 1ce: ifeq 1ee
      // 1d1: goto 1de
      // 1d4: ldc2_w -1210913012147885217
      // 1d7: lload 2
      // 1d8: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: athrow
      // 1de: getstatic net/minecraft/world/entity/Pose.FALL_FLYING Lnet/minecraft/world/entity/Pose;
      // 1e1: goto 1f6
      // 1e4: ldc2_w -1210913012147885217
      // 1e7: lload 2
      // 1e8: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: athrow
      // 1ee: aload 5
      // 1f0: invokevirtual a/v3.XK ()La/P1;
      // 1f3: invokevirtual a/P1.N9 ()Lnet/minecraft/world/entity/Pose;
      // 1f6: invokevirtual net/minecraft/client/player/RemotePlayer.setPose (Lnet/minecraft/world/entity/Pose;)V
      // 1f9: aload 5
      // 1fb: invokevirtual a/v3.XK ()La/P1;
      // 1fe: invokevirtual a/P1.F3 ()Z
      // 201: dup
      // 202: istore 9
      // 204: iload 6
      // 206: ifne 255
      // 209: ifeq 238
      // 20c: goto 219
      // 20f: ldc2_w -1210913012147885217
      // 212: lload 2
      // 213: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218: athrow
      // 219: iload 9
      // 21b: sipush 15600
      // 21e: ldc2_w 3071857622673828701
      // 221: lload 2
      // 222: lxor
      // 223: invokedynamic m (IJ)I bsm=a/Wb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 228: ixor
      // 229: istore 10
      // 22b: iload 6
      // 22d: lload 2
      // 22e: ldc2_w -6762763032117245059
      // 231: lcmp
      // 232: ifle 39a
      // 235: ifeq 387
      // 238: iload 9
      // 23a: sipush 7591
      // 23d: ldc2_w 1480886962781522447
      // 240: lload 2
      // 241: lxor
      // 242: invokedynamic m (IJ)I bsm=a/Wb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 247: ixor
      // 248: goto 255
      // 24b: ldc2_w -1210913012147885217
      // 24e: lload 2
      // 24f: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: athrow
      // 255: istore 10
      // 257: iload 6
      // 259: lload 2
      // 25a: ldc2_w -3784373151651434103
      // 25d: lcmp
      // 25e: ifle 39a
      // 261: ifeq 387
      // 264: aload 0
      // 265: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 268: invokevirtual net/minecraft/client/player/RemotePlayer.startFallFlying ()V
      // 26b: iload 6
      // 26d: ifeq 305
      // 270: goto 27d
      // 273: ldc2_w -1210913012147885217
      // 276: lload 2
      // 277: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27c: athrow
      // 27d: aload 0
      // 27e: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 281: invokevirtual net/minecraft/client/player/RemotePlayer.isFallFlying ()Z
      // 284: iload 6
      // 286: ifne 2e4
      // 289: lload 2
      // 28a: ldc2_w -7154691108332762788
      // 28d: lcmp
      // 28e: ifle 2e8
      // 291: goto 29e
      // 294: ldc2_w -1210913012147885217
      // 297: lload 2
      // 298: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29d: athrow
      // 29e: dup
      // 29f: lload 2
      // 2a0: lconst_1
      // 2a1: lcmp
      // 2a2: ifle 2d6
      // 2a5: istore 9
      // 2a7: ifeq 2c7
      // 2aa: iload 9
      // 2ac: sipush 12499
      // 2af: lconst_1
      // 2b0: lload 2
      // 2b1: lcmp
      // 2b2: ifge 399
      // 2b5: ldc2_w 1763679825678313331
      // 2b8: lload 2
      // 2b9: lxor
      // 2ba: invokedynamic m (IJ)I bsm=a/Wb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bf: ixor
      // 2c0: istore 10
      // 2c2: iload 6
      // 2c4: ifeq 387
      // 2c7: iload 9
      // 2c9: sipush 19843
      // 2cc: ldc2_w 7297623065531013664
      // 2cf: lload 2
      // 2d0: lxor
      // 2d1: invokedynamic m (IJ)I bsm=a/Wb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d6: ixor
      // 2d7: goto 2e4
      // 2da: ldc2_w -1210913012147885217
      // 2dd: lload 2
      // 2de: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e3: athrow
      // 2e4: istore 10
      // 2e6: iload 6
      // 2e8: lload 2
      // 2e9: lconst_1
      // 2ea: lcmp
      // 2eb: iflt 39a
      // 2ee: ifeq 387
      // 2f1: aload 0
      // 2f2: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 2f5: invokevirtual net/minecraft/client/player/RemotePlayer.stopFallFlying ()V
      // 2f8: goto 305
      // 2fb: ldc2_w -1210913012147885217
      // 2fe: lload 2
      // 2ff: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 304: athrow
      // 305: aload 5
      // 307: invokevirtual a/v3.hs ()La/dM;
      // 30a: invokevirtual a/dM.cD ()Lnet/minecraft/world/InteractionHand;
      // 30d: astore 8
      // 30f: lload 2
      // 310: ldc2_w -3780487665918619345
      // 313: lcmp
      // 314: ifle 344
      // 317: iload 6
      // 319: ifne 344
      // 31c: aload 8
      // 31e: ifnull 349
      // 321: goto 32e
      // 324: ldc2_w -1210913012147885217
      // 327: lload 2
      // 328: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32d: athrow
      // 32e: aload 0
      // 32f: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 332: aload 8
      // 334: invokevirtual net/minecraft/client/player/RemotePlayer.startUsingItem (Lnet/minecraft/world/InteractionHand;)V
      // 337: goto 344
      // 33a: ldc2_w -1210913012147885217
      // 33d: lload 2
      // 33e: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 343: athrow
      // 344: iload 6
      // 346: ifeq 386
      // 349: aload 0
      // 34a: iload 6
      // 34c: ifne 380
      // 34f: goto 35c
      // 352: ldc2_w -1210913012147885217
      // 355: lload 2
      // 356: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35b: athrow
      // 35c: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 35f: invokevirtual net/minecraft/client/player/RemotePlayer.isUsingItem ()Z
      // 362: ifeq 386
      // 365: goto 372
      // 368: ldc2_w -1210913012147885217
      // 36b: lload 2
      // 36c: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 371: athrow
      // 372: aload 0
      // 373: goto 380
      // 376: ldc2_w -1210913012147885217
      // 379: lload 2
      // 37a: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37f: athrow
      // 380: getfield a/Wb.V Lnet/minecraft/client/player/RemotePlayer;
      // 383: invokevirtual net/minecraft/client/player/RemotePlayer.stopUsingItem ()V
      // 386: return
      // 387: iload 10
      // 389: iload 9
      // 38b: ixor
      // 38c: sipush 12499
      // 38f: ldc2_w 1763679825678313331
      // 392: lload 2
      // 393: lxor
      // 394: invokedynamic m (IJ)I bsm=a/Wb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 399: ixor
      // 39a: tableswitch 30 0 3 -169 -310 -285 -149
      // 3b8: aconst_null
      // 3b9: athrow
      // try (172 -> 192): 193 a/Pl
      // try (189 -> 199): 199 a/Pl
      // try (212 -> 215): 216 a/Pl
      // try (228 -> 241): 242 a/Pl
      // try (247 -> 258): 259 a/Pl
      // try (253 -> 268): 273 a/Pl
      // try (296 -> 305): 306 a/Pl
      // try (311 -> 320): 321 a/Pl
      // try (333 -> 337): 338 a/Pl
      // try (335 -> 346): 347 a/Pl
      // try (351 -> 356): 357 a/Pl
      // try (353 -> 364): 365 a/Pl
      // try (361 -> 370): 371 a/Pl
   }

   private void S(Object[] var1) {
      PoseStack var2 = (PoseStack)var1[0];
      var2.scale(-1.0F, -1.0F, 1.0F);
      var2.scale(0.9375F, 0.9375F, 0.9375F);
      var2.translate(0.0F, -1.501F, 0.0F);
   }

   private void I(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 5
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast com/mojang/blaze3d/vertex/PoseStack
      // 012: astore 2
      // 013: dup
      // 014: bipush 1
      // 015: aaload
      // 016: checkcast a/v3
      // 019: astore 4
      // 01b: dup
      // 01c: bipush 3
      // 01d: aaload
      // 01e: checkcast java/lang/Float
      // 021: invokevirtual java/lang/Float.floatValue ()F
      // 024: fstore 3
      // 025: pop
      // 026: getstatic a/Wb.a J
      // 029: lload 5
      // 02b: lxor
      // 02c: lstore 5
      // 02e: lload 5
      // 030: dup2
      // 031: ldc2_w 107140887129359
      // 034: lxor
      // 035: lstore 7
      // 037: pop2
      // 038: ldc2_w 2626427887447252375
      // 03b: lload 5
      // 03d: invokedynamic z (JJ)I bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: istore 9
      // 044: aload 4
      // 046: invokevirtual a/v3.XK ()La/P1;
      // 049: invokevirtual a/P1.F3 ()Z
      // 04c: dup
      // 04d: istore 23
      // 04f: iload 9
      // 051: ifeq 0a3
      // 054: ifne 084
      // 057: goto 065
      // 05a: ldc2_w 2626302681787080732
      // 05d: lload 5
      // 05f: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: athrow
      // 065: iload 23
      // 067: sipush 9900
      // 06a: ldc2_w 4168447816587639363
      // 06d: lload 5
      // 06f: lxor
      // 070: invokedynamic m (IJ)I bsm=a/Wb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: ixor
      // 076: istore 24
      // 078: iload 9
      // 07a: lload 5
      // 07c: lconst_1
      // 07d: lcmp
      // 07e: iflt 2fb
      // 081: ifne 2e7
      // 084: iload 23
      // 086: sipush 24390
      // 089: ldc2_w 8569916973507117985
      // 08c: lload 5
      // 08e: lxor
      // 08f: invokedynamic m (IJ)I bsm=a/Wb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: ixor
      // 095: goto 0a3
      // 098: ldc2_w 2626302681787080732
      // 09b: lload 5
      // 09d: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: athrow
      // 0a3: istore 24
      // 0a5: iload 9
      // 0a7: lconst_0
      // 0a8: lload 5
      // 0aa: lcmp
      // 0ab: ifge 2fb
      // 0ae: ifne 2e7
      // 0b1: aload 4
      // 0b3: invokevirtual a/v3.ZU ()La/fw;
      // 0b6: invokevirtual a/fw.bS ()F
      // 0b9: fconst_0
      // 0ba: fcmpl
      // 0bb: dup
      // 0bc: iload 9
      // 0be: ifeq 11f
      // 0c1: lload 5
      // 0c3: lconst_1
      // 0c4: lcmp
      // 0c5: iflt 2fa
      // 0c8: goto 0d6
      // 0cb: ldc2_w 2626302681787080732
      // 0ce: lload 5
      // 0d0: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: athrow
      // 0d6: istore 23
      // 0d8: lload 5
      // 0da: lconst_1
      // 0db: lcmp
      // 0dc: ifle 103
      // 0df: ifle 101
      // 0e2: iload 23
      // 0e4: sipush 12103
      // 0e7: ldc2_w 4743558255201186731
      // 0ea: lconst_1
      // 0eb: lload 5
      // 0ed: lcmp
      // 0ee: ifgt 2f5
      // 0f1: lload 5
      // 0f3: lxor
      // 0f4: invokedynamic m (IJ)I bsm=a/Wb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: ixor
      // 0fa: istore 24
      // 0fc: iload 9
      // 0fe: ifne 2e7
      // 101: iload 23
      // 103: sipush 18106
      // 106: ldc2_w 4931035518296857180
      // 109: lload 5
      // 10b: lxor
      // 10c: invokedynamic m (IJ)I bsm=a/Wb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: goto 11f
      // 114: ldc2_w 2626302681787080732
      // 117: lload 5
      // 119: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: athrow
      // 11f: ixor
      // 120: lload 5
      // 122: lconst_0
      // 123: lcmp
      // 124: iflt 2fb
      // 127: istore 24
      // 129: iload 9
      // 12b: ifne 2e7
      // 12e: aload 2
      // 12f: iload 9
      // 131: ifeq 1ce
      // 134: goto 142
      // 137: ldc2_w 2626302681787080732
      // 13a: lload 5
      // 13c: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: athrow
      // 142: getstatic com/mojang/math/Axis.XP Lcom/mojang/math/Axis;
      // 145: aload 4
      // 147: invokevirtual a/v3.ZU ()La/fw;
      // 14a: invokevirtual a/fw.bS ()F
      // 14d: lload 7
      // 14f: dup2_x1
      // 150: pop2
      // 151: aload 4
      // 153: invokevirtual a/v3.ZU ()La/fw;
      // 156: invokevirtual a/fw.b5 ()Z
      // 159: fload 3
      // 15a: aload 4
      // 15c: invokevirtual a/v3.fu ()La/mu;
      // 15f: invokevirtual a/mu.to ()La/CJ6;
      // 162: invokevirtual a/CJ6.zN ()F
      // 165: aload 4
      // 167: invokevirtual a/v3.fu ()La/mu;
      // 16a: invokevirtual a/mu.tR ()La/CJ6;
      // 16d: invokevirtual a/CJ6.zN ()F
      // 170: invokestatic net/minecraft/util/Mth.lerp (FFF)F
      // 173: bipush 4
      // 174: anewarray 4
      // 177: dup_x1
      // 178: swap
      // 179: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 17c: bipush 3
      // 17d: swap
      // 17e: aastore
      // 17f: dup_x1
      // 180: swap
      // 181: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 184: bipush 2
      // 185: swap
      // 186: aastore
      // 187: dup_x1
      // 188: swap
      // 189: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 18c: bipush 1
      // 18d: swap
      // 18e: aastore
      // 18f: dup_x2
      // 190: dup_x2
      // 191: pop
      // 192: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 195: bipush 0
      // 196: swap
      // 197: aastore
      // 198: invokestatic a/Wb.F ([Ljava/lang/Object;)F
      // 19b: invokeinterface com/mojang/math/Axis.rotationDegrees (F)Lorg/joml/Quaternionf; 2
      // 1a0: invokevirtual com/mojang/blaze3d/vertex/PoseStack.mulPose (Lorg/joml/Quaternionfc;)V
      // 1a3: aload 4
      // 1a5: invokevirtual a/v3.XK ()La/P1;
      // 1a8: invokevirtual a/P1.N9 ()Lnet/minecraft/world/entity/Pose;
      // 1ab: getstatic net/minecraft/world/entity/Pose.SWIMMING Lnet/minecraft/world/entity/Pose;
      // 1ae: if_acmpne 1d8
      // 1b1: goto 1bf
      // 1b4: ldc2_w 2626302681787080732
      // 1b7: lload 5
      // 1b9: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: athrow
      // 1bf: aload 2
      // 1c0: goto 1ce
      // 1c3: ldc2_w 2626302681787080732
      // 1c6: lload 5
      // 1c8: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: athrow
      // 1ce: fconst_0
      // 1cf: ldc_w -1.0
      // 1d2: ldc_w 0.3
      // 1d5: invokevirtual com/mojang/blaze3d/vertex/PoseStack.translate (FFF)V
      // 1d8: return
      // 1d9: fload 3
      // 1da: aload 4
      // 1dc: invokevirtual a/v3.fu ()La/mu;
      // 1df: invokevirtual a/mu.to ()La/CJ6;
      // 1e2: invokevirtual a/CJ6.zN ()F
      // 1e5: aload 4
      // 1e7: invokevirtual a/v3.fu ()La/mu;
      // 1ea: invokevirtual a/mu.tR ()La/CJ6;
      // 1ed: invokevirtual a/CJ6.zN ()F
      // 1f0: invokestatic net/minecraft/util/Mth.lerp (FFF)F
      // 1f3: fstore 10
      // 1f5: aload 2
      // 1f6: getstatic com/mojang/math/Axis.XP Lcom/mojang/math/Axis;
      // 1f9: ldc_w -90.0
      // 1fc: fload 10
      // 1fe: fsub
      // 1ff: invokeinterface com/mojang/math/Axis.rotationDegrees (F)Lorg/joml/Quaternionf; 2
      // 204: invokevirtual com/mojang/blaze3d/vertex/PoseStack.mulPose (Lorg/joml/Quaternionfc;)V
      // 207: aload 4
      // 209: invokevirtual a/v3.ZU ()La/fw;
      // 20c: invokevirtual a/fw.qc ()Lnet/minecraft/world/phys/Vec3;
      // 20f: astore 11
      // 211: aload 11
      // 213: invokevirtual net/minecraft/world/phys/Vec3.horizontalDistanceSqr ()D
      // 216: dstore 12
      // 218: dload 12
      // 21a: ldc2_w 1.0E-7
      // 21d: dcmpg
      // 21e: ifgt 22d
      // 221: return
      // 222: ldc2_w 2626302681787080732
      // 225: lload 5
      // 227: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22c: athrow
      // 22d: fload 3
      // 22e: aload 4
      // 230: invokevirtual a/v3.fu ()La/mu;
      // 233: invokevirtual a/mu.to ()La/CJ6;
      // 236: invokevirtual a/CJ6.zY ()F
      // 239: aload 4
      // 23b: invokevirtual a/v3.fu ()La/mu;
      // 23e: invokevirtual a/mu.tR ()La/CJ6;
      // 241: invokevirtual a/CJ6.zY ()F
      // 244: invokestatic net/minecraft/util/Mth.lerp (FFF)F
      // 247: fstore 14
      // 249: fload 10
      // 24b: fload 14
      // 24d: invokestatic net/minecraft/world/phys/Vec3.directionFromRotation (FF)Lnet/minecraft/world/phys/Vec3;
      // 250: astore 15
      // 252: aload 15
      // 254: invokevirtual net/minecraft/world/phys/Vec3.horizontalDistanceSqr ()D
      // 257: dstore 16
      // 259: dload 16
      // 25b: iload 9
      // 25d: ifeq 2a8
      // 260: ldc2_w 1.0E-7
      // 263: lconst_0
      // 264: lload 5
      // 266: lcmp
      // 267: ifge 2a7
      // 26a: dcmpg
      // 26b: ifgt 288
      // 26e: goto 27c
      // 271: ldc2_w 2626302681787080732
      // 274: lload 5
      // 276: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27b: athrow
      // 27c: return
      // 27d: ldc2_w 2626302681787080732
      // 280: lload 5
      // 282: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 287: athrow
      // 288: aload 11
      // 28a: getfield net/minecraft/world/phys/Vec3.x D
      // 28d: aload 15
      // 28f: getfield net/minecraft/world/phys/Vec3.x D
      // 292: dmul
      // 293: aload 11
      // 295: getfield net/minecraft/world/phys/Vec3.z D
      // 298: aload 15
      // 29a: getfield net/minecraft/world/phys/Vec3.z D
      // 29d: dmul
      // 29e: dadd
      // 29f: dload 12
      // 2a1: dload 16
      // 2a3: dmul
      // 2a4: invokestatic java/lang/Math.sqrt (D)D
      // 2a7: ddiv
      // 2a8: dstore 18
      // 2aa: aload 11
      // 2ac: getfield net/minecraft/world/phys/Vec3.x D
      // 2af: aload 15
      // 2b1: getfield net/minecraft/world/phys/Vec3.z D
      // 2b4: dmul
      // 2b5: aload 11
      // 2b7: getfield net/minecraft/world/phys/Vec3.z D
      // 2ba: aload 15
      // 2bc: getfield net/minecraft/world/phys/Vec3.x D
      // 2bf: dmul
      // 2c0: dsub
      // 2c1: dstore 20
      // 2c3: dload 20
      // 2c5: invokestatic java/lang/Math.signum (D)D
      // 2c8: dload 18
      // 2ca: ldc2_w -1.0
      // 2cd: dconst_1
      // 2ce: invokestatic net/minecraft/util/Mth.clamp (DDD)D
      // 2d1: invokestatic java/lang/Math.acos (D)D
      // 2d4: dmul
      // 2d5: d2f
      // 2d6: fstore 22
      // 2d8: aload 2
      // 2d9: getstatic com/mojang/math/Axis.YP Lcom/mojang/math/Axis;
      // 2dc: fload 22
      // 2de: invokeinterface com/mojang/math/Axis.rotation (F)Lorg/joml/Quaternionf; 2
      // 2e3: invokevirtual com/mojang/blaze3d/vertex/PoseStack.mulPose (Lorg/joml/Quaternionfc;)V
      // 2e6: return
      // 2e7: iload 24
      // 2e9: iload 23
      // 2eb: ixor
      // 2ec: sipush 9900
      // 2ef: ldc2_w 4168447816587639363
      // 2f2: lload 5
      // 2f4: lxor
      // 2f5: invokedynamic m (IJ)I bsm=a/Wb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fa: ixor
      // 2fb: tableswitch 29 0 3 -586 -461 -290 -291
      // 318: aconst_null
      // 319: athrow
      // try (43 -> 46): 47 a/Pl
      // try (59 -> 72): 73 a/Pl
      // try (78 -> 92): 97 a/Pl
      // try (119 -> 127): 128 a/Pl
      // try (138 -> 143): 144 a/Pl
      // try (140 -> 203): 204 a/Pl
      // try (148 -> 209): 210 a/Pl
      // try (244 -> 249): 249 a/Pl
      // try (271 -> 281): 282 a/Pl
      // try (274 -> 287): 287 a/Pl
   }

   static float F(Object[] var0) {
      float var1 = (Float)var0[3];
      long var4 = (Long)var0[0];
      boolean var2 = (Boolean)var0[2];
      float var3 = (Float)var0[1];
      var4 = a ^ var4;

      float var10000;
      float var10001;
      try {
         var10000 = var3;
         var10001 = 0.0F;
         if (var2) {
            return Mth.lerp(var3, 0.0F, -90.0F - var1);
         }
      } catch (Pl var6) {
         throw c<"z">(var6, 769976435010047681L, var4);
      }

      return Mth.lerp(var10000, var10001, -90.0F);
   }

   private void T(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast a/v3
      // 007: astore 4
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast net/minecraft/client/renderer/entity/state/AvatarRenderState
      // 00f: astore 5
      // 011: dup
      // 012: bipush 0
      // 013: aaload
      // 014: checkcast java/lang/Long
      // 017: invokevirtual java/lang/Long.longValue ()J
      // 01a: lstore 2
      // 01b: pop
      // 01c: getstatic a/Wb.a J
      // 01f: lload 2
      // 020: lxor
      // 021: lstore 2
      // 022: ldc2_w 6301447811463606200
      // 025: lload 2
      // 026: invokedynamic z (JJ)I bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: istore 6
      // 02d: aload 4
      // 02f: invokevirtual a/v3.hs ()La/dM;
      // 032: invokevirtual a/dM.e0 ()Lnet/minecraft/world/item/ItemStack;
      // 035: getstatic net/minecraft/world/item/Items.ELYTRA Lnet/minecraft/world/item/Item;
      // 038: invokevirtual net/minecraft/world/item/ItemStack.is (Ljava/lang/Object;)Z
      // 03b: ifne 049
      // 03e: return
      // 03f: ldc2_w 6301598249689305885
      // 042: lload 2
      // 043: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: athrow
      // 049: ldc_w 0.2617994
      // 04c: fstore 7
      // 04e: fconst_0
      // 04f: fstore 8
      // 051: ldc_w -0.2617994
      // 054: fstore 9
      // 056: aload 4
      // 058: invokevirtual a/v3.XK ()La/P1;
      // 05b: invokevirtual a/P1.F3 ()Z
      // 05e: iload 6
      // 060: ifne 13d
      // 063: ifeq 119
      // 066: goto 073
      // 069: ldc2_w 6301598249689305885
      // 06c: lload 2
      // 06d: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: athrow
      // 073: fconst_1
      // 074: fstore 10
      // 076: iload 6
      // 078: aload 4
      // 07a: invokevirtual a/v3.ZU ()La/fw;
      // 07d: invokevirtual a/fw.qc ()Lnet/minecraft/world/phys/Vec3;
      // 080: astore 11
      // 082: ldc2_w 3020856871748147908
      // 085: lload 2
      // 086: lcmp
      // 087: ifle 116
      // 08a: ifne 114
      // 08d: aload 11
      // 08f: getfield net/minecraft/world/phys/Vec3.y D
      // 092: dconst_0
      // 093: dcmpg
      // 094: ifge 0f4
      // 097: goto 0a4
      // 09a: ldc2_w 6301598249689305885
      // 09d: lload 2
      // 09e: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: athrow
      // 0a4: aload 11
      // 0a6: iload 6
      // 0a8: ifne 0e1
      // 0ab: goto 0b8
      // 0ae: ldc2_w 6301598249689305885
      // 0b1: lload 2
      // 0b2: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: athrow
      // 0b8: invokevirtual net/minecraft/world/phys/Vec3.lengthSqr ()D
      // 0bb: ldc2_w 1.0E-7
      // 0be: dcmpl
      // 0bf: ifle 0f4
      // 0c2: goto 0cf
      // 0c5: ldc2_w 6301598249689305885
      // 0c8: lload 2
      // 0c9: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: athrow
      // 0cf: aload 11
      // 0d1: invokevirtual net/minecraft/world/phys/Vec3.normalize ()Lnet/minecraft/world/phys/Vec3;
      // 0d4: goto 0e1
      // 0d7: ldc2_w 6301598249689305885
      // 0da: lload 2
      // 0db: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: athrow
      // 0e1: astore 12
      // 0e3: fconst_1
      // 0e4: aload 12
      // 0e6: getfield net/minecraft/world/phys/Vec3.y D
      // 0e9: dneg
      // 0ea: ldc2_w 1.5
      // 0ed: invokestatic java/lang/Math.pow (DD)D
      // 0f0: d2f
      // 0f1: fsub
      // 0f2: fstore 10
      // 0f4: fload 10
      // 0f6: ldc_w 0.34906584
      // 0f9: fmul
      // 0fa: fconst_1
      // 0fb: fload 10
      // 0fd: fsub
      // 0fe: fload 7
      // 100: fmul
      // 101: fadd
      // 102: fstore 7
      // 104: fload 10
      // 106: ldc_w -1.5707964
      // 109: fmul
      // 10a: fconst_1
      // 10b: fload 10
      // 10d: fsub
      // 10e: fload 9
      // 110: fmul
      // 111: fadd
      // 112: fstore 9
      // 114: iload 6
      // 116: ifeq 14f
      // 119: aload 5
      // 11b: iload 6
      // 11d: ifne 15f
      // 120: goto 12d
      // 123: ldc2_w 6301598249689305885
      // 126: lload 2
      // 127: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: athrow
      // 12d: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.isCrouching Z
      // 130: goto 13d
      // 133: ldc2_w 6301598249689305885
      // 136: lload 2
      // 137: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: athrow
      // 13d: ifeq 14f
      // 140: ldc_w 0.6981317
      // 143: fstore 7
      // 145: ldc_w 0.08726646
      // 148: fstore 8
      // 14a: ldc_w -0.7853982
      // 14d: fstore 9
      // 14f: aload 5
      // 151: fload 7
      // 153: putfield net/minecraft/client/renderer/entity/state/AvatarRenderState.elytraRotX F
      // 156: aload 5
      // 158: fload 8
      // 15a: putfield net/minecraft/client/renderer/entity/state/AvatarRenderState.elytraRotY F
      // 15d: aload 5
      // 15f: fload 9
      // 161: putfield net/minecraft/client/renderer/entity/state/AvatarRenderState.elytraRotZ F
      // 164: return
      // try (26 -> 33): 33 a/Pl
      // try (43 -> 49): 50 a/Pl
      // try (65 -> 71): 72 a/Pl
      // try (66 -> 79): 80 a/Pl
      // try (76 -> 88): 89 a/Pl
      // try (84 -> 95): 96 a/Pl
      // try (130 -> 135): 136 a/Pl
      // try (132 -> 141): 142 a/Pl
   }

   private void u(Object[] var1) {
      AbstractClientPlayer var2 = (AbstractClientPlayer)var1[1];
      long var3 = (Long)var1[0];
      var3 = a ^ var3;

      try {
         if (var2 == null) {
            return;
         }
      } catch (Pl var5) {
         throw c<"z">(var5, -8064332694194449285L, var3);
      }

      this.I = v3.o(var2);
   }

   private Identifier C(Object[] param1) {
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
      // 04: checkcast net/minecraft/client/renderer/entity/state/AvatarRenderState
      // 07: astore 4
      // 09: dup
      // 0a: bipush 0
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 2
      // 13: pop
      // 14: getstatic a/Wb.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: ldc2_w 8952788832545883611
      // 1d: lload 2
      // 1e: invokedynamic z (JJ)I bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: istore 5
      // 25: aload 4
      // 27: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.skin Lnet/minecraft/world/entity/player/PlayerSkin;
      // 2a: iload 5
      // 2c: ifeq 54
      // 2f: invokevirtual net/minecraft/world/entity/player/PlayerSkin.elytra ()Lnet/minecraft/core/ClientAsset$Texture;
      // 32: ifnull 5d
      // 35: goto 42
      // 38: ldc2_w 8952804637456562256
      // 3b: lload 2
      // 3c: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: aload 4
      // 44: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.skin Lnet/minecraft/world/entity/player/PlayerSkin;
      // 47: goto 54
      // 4a: ldc2_w 8952804637456562256
      // 4d: lload 2
      // 4e: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Wb.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: invokevirtual net/minecraft/world/entity/player/PlayerSkin.elytra ()Lnet/minecraft/core/ClientAsset$Texture;
      // 57: invokeinterface net/minecraft/core/ClientAsset$Texture.texturePath ()Lnet/minecraft/resources/Identifier; 1
      // 5c: areturn
      // 5d: getstatic a/Wb.L Lnet/minecraft/resources/Identifier;
      // 60: areturn
      // try (21 -> 27): 28 a/Pl
      // try (25 -> 34): 35 a/Pl
   }

   static {
      long var27 = a ^ 50011985455480L;
      a();
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var27 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)(var27 << var19 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var25 = new String[8];
      int var23 = 0;
      String var22 = "CÜ,6@ý\u0006\u000fm%ð;C7û@Ó4\u008c\u0006\u0002´Z¨¬ÉÇ\u0004¸Áq-0¹RN7Bè»A¸ë\u0015P¸\u000bg}åûTÇ\u0001`\u001aRd+ÞMdÒ\u0017\u0097\u008f\u0005êå\u0090È~UÂ%%,ª®Äs Ò×\u008d»1´ç\u008d0nPÆA\b\u009e\u0005ú1ù05G$F\b|ä×Â¢¦\f\u0018\u008eõÊ\u000e¬¯,\u0085\u008bsüú/f\u0013ÙÛ\u0094ªJ>Õ\n<\u0018\u0016@ÑO{\u0013I\u008e%¤ÁO\u0085Y8.\u008aÐ5\u0088ø}èË Ò{hÍÃÔ\u0096\rÄ¯\u008c\u0018n×QÅ\u0014l\u0095äV:\u0014\u0007\u008e¶$¾\u008c×x4";
      int var24 = "CÜ,6@ý\u0006\u000fm%ð;C7û@Ó4\u008c\u0006\u0002´Z¨¬ÉÇ\u0004¸Áq-0¹RN7Bè»A¸ë\u0015P¸\u000bg}åûTÇ\u0001`\u001aRd+ÞMdÒ\u0017\u0097\u008f\u0005êå\u0090È~UÂ%%,ª®Äs Ò×\u008d»1´ç\u008d0nPÆA\b\u009e\u0005ú1ù05G$F\b|ä×Â¢¦\f\u0018\u008eõÊ\u000e¬¯,\u0085\u008bsüú/f\u0013ÙÛ\u0094ªJ>Õ\n<\u0018\u0016@ÑO{\u0013I\u008e%¤ÁO\u0085Y8.\u008aÐ5\u0088ø}èË Ò{hÍÃÔ\u0096\rÄ¯\u008c\u0018n×QÅ\u0014l\u0095äV:\u0014\u0007\u008e¶$¾\u008c×x4"
         .length();
      char var21 = ' ';
      int var31 = -1;

      label64:
      while (true) {
         String var32 = var22.substring(++var31, var31 + var21);
         int var10001 = -1;

         while (true) {
            byte[] var26 = var18.doFinal(var32.getBytes("ISO-8859-1"));
            String var45 = a(var26).intern();
            switch (var10001) {
               case 0:
                  var25[var23++] = var45;
                  if ((var31 += var21) >= var24) {
                     c = var25;
                     d = new ConcurrentHashMap();
                     i = new HashMap(13);
                     Cipher var7;
                     var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var27 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var8 = 1; var8 < 8; var8++) {
                        var10003[var8] = (byte)(var27 << var8 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var13 = new long[13];
                     int var10 = 0;
                     String var11 = "©³#¦ \u0099WWÃ|\u0098>c,Ai\u0000}¼\u0004~ ³\u0091ÕÁµË«9LÈü%G\u0004JxEtÓ\u0013zW;>\u001f~òÿÍ\u0089K\u0001\u0011Uxì=o\u001d,Ú:wl³m+f:0b\u0094 N\u0017~)\u009bÐT§&²R\u0005j";
                     int var12 = "©³#¦ \u0099WWÃ|\u0098>c,Ai\u0000}¼\u0004~ ³\u0091ÕÁµË«9LÈü%G\u0004JxEtÓ\u0013zW;>\u001f~òÿÍ\u0089K\u0001\u0011Uxì=o\u001d,Ú:wl³m+f:0b\u0094 N\u0017~)\u009bÐT§&²R\u0005j"
                        .length();
                     byte var9 = 0;

                     label46:
                     while (true) {
                        var10001 = var9;
                        var9 += 8;
                        byte[] var14 = var11.substring(var10001, var9).getBytes("ISO-8859-1");
                        long[] var35 = var13;
                        var10001 = var10++;
                        long var49 = (var14[0] & 255L) << 56
                           | (var14[1] & 255L) << 48
                           | (var14[2] & 255L) << 40
                           | (var14[3] & 255L) << 32
                           | (var14[4] & 255L) << 24
                           | (var14[5] & 255L) << 16
                           | (var14[6] & 255L) << 8
                           | var14[7] & 255L;
                        byte var54 = -1;

                        while (true) {
                           long var15 = var49;
                           byte[] var17 = var7.doFinal(
                              new byte[]{
                                 (byte)(var15 >>> 56),
                                 (byte)(var15 >>> 48),
                                 (byte)(var15 >>> 40),
                                 (byte)(var15 >>> 32),
                                 (byte)(var15 >>> 24),
                                 (byte)(var15 >>> 16),
                                 (byte)(var15 >>> 8),
                                 (byte)var15
                              }
                           );
                           long var57 = (var17[0] & 255L) << 56
                              | (var17[1] & 255L) << 48
                              | (var17[2] & 255L) << 40
                              | (var17[3] & 255L) << 32
                              | (var17[4] & 255L) << 24
                              | (var17[5] & 255L) << 16
                              | (var17[6] & 255L) << 8
                              | var17[7] & 255L;
                           switch (var54) {
                              case 0:
                                 var35[var10001] = var57;
                                 if (var9 >= var12) {
                                    f = var13;
                                    g = new ConcurrentHashMap();
                                    Cipher var2;
                                    var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)(var27 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var3 = 1; var3 < 8; var3++) {
                                       var10003[var3] = (byte)(var27 << var3 * 8 >>> 56);
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long var4 = -8153783135229949526L;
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
                                    long var52 = (var6[0] & 255L) << 56
                                       | (var6[1] & 255L) << 48
                                       | (var6[2] & 255L) << 40
                                       | (var6[3] & 255L) << 32
                                       | (var6[4] & 255L) << 24
                                       | (var6[5] & 255L) << 16
                                       | (var6[6] & 255L) << 8
                                       | var6[7] & 255L;
                                    byte var43 = -1;
                                    long var0 = var52;
                                    U = vQ.Q(var0, Lx.z);
                                    C = new BK();
                                    L = Identifier.withDefaultNamespace("textures/entity/equipment/wings/elytra.png");
                                    return;
                                 }
                                 break;
                              default:
                                 var35[var10001] = var57;
                                 if (var9 < var12) {
                                    continue label46;
                                 }

                                 var11 = "\r\u0091\u0005PzA\u009c¸?è>\u001coOÎ©";
                                 var12 = "\r\u0091\u0005PzA\u009c¸?è>\u001coOÎ©".length();
                                 var9 = 0;
                           }

                           byte var42 = var9;
                           var9 += 8;
                           var14 = var11.substring(var42, var9).getBytes("ISO-8859-1");
                           var35 = var13;
                           var10001 = var10++;
                           var49 = (var14[0] & 255L) << 56
                              | (var14[1] & 255L) << 48
                              | (var14[2] & 255L) << 40
                              | (var14[3] & 255L) << 32
                              | (var14[4] & 255L) << 24
                              | (var14[5] & 255L) << 16
                              | (var14[6] & 255L) << 8
                              | var14[7] & 255L;
                           var54 = 0;
                        }
                     }
                  }

                  var21 = var22.charAt(var31);
                  break;
               default:
                  var25[var23++] = var45;
                  if ((var31 += var21) < var24) {
                     var21 = var22.charAt(var31);
                     continue label64;
                  }

                  var22 = "ò&oh\u008c\u000enzz\u0015BlKaØÅ£2Ï;µá\u001e\u0099Hf0©þn\u0015Whx@\u007f~ \u0084r©\u000eÔÒ[\u0093í©.÷ NxYêyÅæ\u0080\u007f@á2½\u0013ªv\u001bÜ@)Ø\u0095Ùè\u0092\u001fïúHd¬¦þ\u008e\u0087\u0002 zï\u0096ßm\u008d\u0093ì\"";
                  var24 = "ò&oh\u008c\u000enzz\u0015BlKaØÅ£2Ï;µá\u001e\u0099Hf0©þn\u0015Whx@\u007f~ \u0084r©\u000eÔÒ[\u0093í©.÷ NxYêyÅæ\u0080\u007f@á2½\u0013ªv\u001bÜ@)Ø\u0095Ùè\u0092\u001fïúHd¬¦þ\u008e\u0087\u0002 zï\u0096ßm\u008d\u0093ì\""
                     .length();
                  var21 = 24;
                  var31 = -1;
            }

            var32 = var22.substring(++var31, var31 + var21);
            var10001 = 0;
         }
      }
   }

   private static Throwable a(Throwable var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 12529;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = d.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])e.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/Wb", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = c[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = d.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/Wb" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 30868;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = g.get(var14);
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
      long var5 = f[var3];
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
      Object[] var9 = (Object[])i.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            i.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/Wb", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = g.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/Wb" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (m[var4] != null) {
         return var4;
      }

      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 12;
         case 1 -> 11;
         case 2 -> 4;
         case 3 -> 21;
         case 4 -> 57;
         case 5 -> 50;
         case 6 -> 59;
         case 7 -> 3;
         case 8 -> 62;
         case 9 -> 63;
         case 10 -> 24;
         case 11 -> 37;
         case 12 -> 16;
         case 13 -> 20;
         case 14 -> 33;
         case 15 -> 22;
         case 16 -> 47;
         case 17 -> 28;
         case 18 -> 45;
         case 19 -> 34;
         case 20 -> 30;
         case 21 -> 6;
         case 22 -> 17;
         case 23 -> 13;
         case 24 -> 26;
         case 25 -> 48;
         case 26 -> 31;
         case 27 -> 8;
         case 28 -> 60;
         case 29 -> 54;
         case 30 -> 41;
         case 31 -> 18;
         case 32 -> 15;
         case 33 -> 7;
         case 34 -> 19;
         case 35 -> 58;
         case 36 -> 43;
         case 37 -> 14;
         case 38 -> 61;
         case 39 -> 23;
         case 40 -> 35;
         case 41 -> 2;
         case 42 -> 5;
         case 43 -> 40;
         case 44 -> 25;
         case 45 -> 27;
         case 46 -> 1;
         case 47 -> 9;
         case 48 -> 10;
         case 49 -> 55;
         case 50 -> 39;
         case 51 -> 44;
         case 52 -> 42;
         case 53 -> 51;
         case 54 -> 32;
         case 55 -> 49;
         case 56 -> 0;
         case 57 -> 53;
         case 58 -> 52;
         case 59 -> 46;
         case 60 -> 36;
         case 61 -> 29;
         case 62 -> 38;
         default -> 56;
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

      m[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      k[0] = "=\u0015m\"";
      k[1] = int.class;
      m[1] = "java/lang/Integer";
      k[2] = "QA8#";
      k[3] = "n\u0019\u000f>A-e\u0016\u001eq;)v\u0017\u000e>\r-a";
      k[4] = "\u0014\u0016O!\"/\u001f\u0019^nC!\u0014\u0012Z4";
      k[5] = "{nHcrnva_\u0000\u000f\u0012$9\\nsv$xG:I";
      k[6] = "&8vk\u0010o'3#ky9\u001ff%a\u00134y.<>\u001bP%?\"o\u001d6m&}gy";
      k[7] = "Z#\u00195vBW,\u000eV\u0003>\u0005t\r8wZ\u00055\u0016lM";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(m[var4], false, Wb.class.getClassLoader());
            k[var4] = var5;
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = m[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            k[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  k[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(309835427931134L, 0L);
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = m[var4];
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
            k[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(309835427931134L, 0L);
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
                  k[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(309835427931134L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'G' && var8 != 232 && var8 != 211 && var8 != 222) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)k[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'i') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'z') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)k[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'G') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 232) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 211) {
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
         throw new RuntimeException("a/Wb" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
