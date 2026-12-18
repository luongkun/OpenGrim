package a;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class jq {
   private static final int k;
   private final List<QN> p;
   private final List<QN> C;
   private final List<QN> a;
   private final List<QN> c;
   private static String[] N;
   private static final long b = odd.gu(MethodHandles.lookup().lookupClass());
   private static final Object[] d = new Object[13];
   private static final String[] e = new String[13];

   private jq(List<QN> var1, List<QN> var2, List<QN> var3, List<QN> var4) {
      this.p = List.copyOf(var1);
      this.C = List.copyOf(var2);
      this.a = List.copyOf(var3);
      this.c = List.copyOf(var4);
   }

   public static jq J(int param0, int param1, boolean[] param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/jq.b J
      // 003: ldc2_w 30829189366120
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 42636300776863
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 48654995281138
      // 014: lxor
      // 015: lstore 7
      // 017: pop2
      // 018: ldc2_w -7847515176606737670
      // 01b: lload 3
      // 01c: invokedynamic ß (JJ)[Ljava/lang/String; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: astore 9
      // 023: iload 0
      // 024: aload 9
      // 026: ifnonnull 03a
      // 029: ifle 064
      // 02c: goto 039
      // 02f: ldc2_w -7847197370281113676
      // 032: lload 3
      // 033: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: athrow
      // 039: iload 1
      // 03a: aload 9
      // 03c: ifnonnull 05e
      // 03f: ifle 064
      // 042: goto 04f
      // 045: ldc2_w -7847197370281113676
      // 048: lload 3
      // 049: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: athrow
      // 04f: aload 2
      // 050: arraylength
      // 051: goto 05e
      // 054: ldc2_w -7847197370281113676
      // 057: lload 3
      // 058: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: athrow
      // 05e: iload 0
      // 05f: iload 1
      // 060: imul
      // 061: if_icmpeq 077
      // 064: new java/lang/IllegalArgumentException
      // 067: dup
      // 068: aconst_null
      // 069: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 06c: athrow
      // 06d: ldc2_w -7847197370281113676
      // 070: lload 3
      // 071: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: athrow
      // 077: new java/util/ArrayList
      // 07a: dup
      // 07b: invokespecial java/util/ArrayList.<init> ()V
      // 07e: astore 10
      // 080: new java/util/ArrayList
      // 083: dup
      // 084: invokespecial java/util/ArrayList.<init> ()V
      // 087: astore 11
      // 089: new java/util/ArrayList
      // 08c: dup
      // 08d: invokespecial java/util/ArrayList.<init> ()V
      // 090: astore 12
      // 092: new java/util/ArrayList
      // 095: dup
      // 096: invokespecial java/util/ArrayList.<init> ()V
      // 099: astore 13
      // 09b: aload 2
      // 09c: iload 0
      // 09d: iload 1
      // 09e: bipush 1
      // 09f: lload 5
      // 0a1: aload 10
      // 0a3: bipush 6
      // 0a5: anewarray 4
      // 0a8: dup_x1
      // 0a9: swap
      // 0aa: bipush 5
      // 0ab: swap
      // 0ac: aastore
      // 0ad: dup_x2
      // 0ae: dup_x2
      // 0af: pop
      // 0b0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b3: bipush 4
      // 0b4: swap
      // 0b5: aastore
      // 0b6: dup_x1
      // 0b7: swap
      // 0b8: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0bb: bipush 3
      // 0bc: swap
      // 0bd: aastore
      // 0be: dup_x1
      // 0bf: swap
      // 0c0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c3: bipush 2
      // 0c4: swap
      // 0c5: aastore
      // 0c6: dup_x1
      // 0c7: swap
      // 0c8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0cb: bipush 1
      // 0cc: swap
      // 0cd: aastore
      // 0ce: dup_x1
      // 0cf: swap
      // 0d0: bipush 0
      // 0d1: swap
      // 0d2: aastore
      // 0d3: invokestatic a/jq.Q ([Ljava/lang/Object;)V
      // 0d6: aload 2
      // 0d7: iload 0
      // 0d8: iload 1
      // 0d9: bipush 0
      // 0da: lload 5
      // 0dc: aload 11
      // 0de: bipush 6
      // 0e0: anewarray 4
      // 0e3: dup_x1
      // 0e4: swap
      // 0e5: bipush 5
      // 0e6: swap
      // 0e7: aastore
      // 0e8: dup_x2
      // 0e9: dup_x2
      // 0ea: pop
      // 0eb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ee: bipush 4
      // 0ef: swap
      // 0f0: aastore
      // 0f1: dup_x1
      // 0f2: swap
      // 0f3: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0f6: bipush 3
      // 0f7: swap
      // 0f8: aastore
      // 0f9: dup_x1
      // 0fa: swap
      // 0fb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0fe: bipush 2
      // 0ff: swap
      // 100: aastore
      // 101: dup_x1
      // 102: swap
      // 103: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 106: bipush 1
      // 107: swap
      // 108: aastore
      // 109: dup_x1
      // 10a: swap
      // 10b: bipush 0
      // 10c: swap
      // 10d: aastore
      // 10e: invokestatic a/jq.Q ([Ljava/lang/Object;)V
      // 111: aload 2
      // 112: iload 0
      // 113: iload 1
      // 114: bipush 1
      // 115: lload 7
      // 117: aload 12
      // 119: bipush 6
      // 11b: anewarray 4
      // 11e: dup_x1
      // 11f: swap
      // 120: bipush 5
      // 121: swap
      // 122: aastore
      // 123: dup_x2
      // 124: dup_x2
      // 125: pop
      // 126: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 129: bipush 4
      // 12a: swap
      // 12b: aastore
      // 12c: dup_x1
      // 12d: swap
      // 12e: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 131: bipush 3
      // 132: swap
      // 133: aastore
      // 134: dup_x1
      // 135: swap
      // 136: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 139: bipush 2
      // 13a: swap
      // 13b: aastore
      // 13c: dup_x1
      // 13d: swap
      // 13e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 141: bipush 1
      // 142: swap
      // 143: aastore
      // 144: dup_x1
      // 145: swap
      // 146: bipush 0
      // 147: swap
      // 148: aastore
      // 149: invokestatic a/jq.f ([Ljava/lang/Object;)V
      // 14c: aload 2
      // 14d: iload 0
      // 14e: iload 1
      // 14f: bipush 0
      // 150: lload 7
      // 152: aload 13
      // 154: bipush 6
      // 156: anewarray 4
      // 159: dup_x1
      // 15a: swap
      // 15b: bipush 5
      // 15c: swap
      // 15d: aastore
      // 15e: dup_x2
      // 15f: dup_x2
      // 160: pop
      // 161: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 164: bipush 4
      // 165: swap
      // 166: aastore
      // 167: dup_x1
      // 168: swap
      // 169: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 16c: bipush 3
      // 16d: swap
      // 16e: aastore
      // 16f: dup_x1
      // 170: swap
      // 171: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 174: bipush 2
      // 175: swap
      // 176: aastore
      // 177: dup_x1
      // 178: swap
      // 179: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 17c: bipush 1
      // 17d: swap
      // 17e: aastore
      // 17f: dup_x1
      // 180: swap
      // 181: bipush 0
      // 182: swap
      // 183: aastore
      // 184: invokestatic a/jq.f ([Ljava/lang/Object;)V
      // 187: new a/jq
      // 18a: dup
      // 18b: aload 10
      // 18d: aload 11
      // 18f: aload 12
      // 191: aload 13
      // 193: invokespecial a/jq.<init> (Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V
      // 196: aload 9
      // 198: ifnull 1cc
      // 19b: ldc2_w -7847400145026764389
      // 19e: lload 3
      // 19f: invokedynamic ß (JJ)Z bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: ifeq 1c2
      // 1a7: goto 1b4
      // 1aa: ldc2_w -7847197370281113676
      // 1ad: lload 3
      // 1ae: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: athrow
      // 1b4: bipush 0
      // 1b5: goto 1c3
      // 1b8: ldc2_w -7847197370281113676
      // 1bb: lload 3
      // 1bc: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: athrow
      // 1c2: bipush 1
      // 1c3: ldc2_w -7847265601477043659
      // 1c6: lload 3
      // 1c7: invokedynamic ß (ZJJ)V bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: areturn
      // try (18 -> 22): 23 java/lang/IllegalArgumentException
      // try (28 -> 31): 32 java/lang/IllegalArgumentException
      // try (30 -> 38): 39 java/lang/IllegalArgumentException
      // try (43 -> 52): 52 java/lang/IllegalArgumentException
      // try (72 -> 261): 262 java/lang/IllegalArgumentException
      // try (257 -> 268): 268 java/lang/IllegalArgumentException
   }

   public void Z(Pose var1, S3 var2, VertexConsumer var3, float var4, int var5, int var6) {
      long var7 = b ^ 106255697832860L;
      long var9 = var7 ^ 45258390919612L;
      List var10003 = this.p;
      Object[] var10011 = new Object[]{null, null, null, null, null, null, null, null, null, var9};
      var10011[8] = var6;
      var10011[7] = var5;
      var10011[6] = var4;
      var10011[5] = 0.0F;
      var10011[4] = 1.0F;
      var10011[3] = var10003;
      var10011[2] = var3;
      var10011[1] = var2;
      var10011[0] = var1;
      Y(var10011);
      var10003 = this.C;
      var10011 = new Object[]{null, null, null, null, null, null, null, null, null, var9};
      var10011[8] = var6;
      var10011[7] = var5;
      var10011[6] = var4;
      var10011[5] = 0.0F;
      var10011[4] = -1.0F;
      var10011[3] = var10003;
      var10011[2] = var3;
      var10011[1] = var2;
      var10011[0] = var1;
      Y(var10011);
      a<"ß">(-437840733439774706L, var7);
      List var10004 = this.a;
      Object[] var10012 = new Object[]{null, null, null, null, null, null, null, null, null, var9};
      var10012[8] = var6;
      var10012[7] = var5;
      var10012[6] = var4;
      var10012[5] = 1.0F;
      var10012[4] = 0.0F;
      var10012[3] = var10004;
      var10012[2] = var3;
      var10012[1] = var2;
      var10012[0] = var1;
      Y(var10012);

      try {
         var10003 = this.c;
         var10011 = new Object[]{null, null, null, null, null, null, null, null, null, var9};
         var10011[8] = var6;
         var10011[7] = var5;
         var10011[6] = var4;
         var10011[5] = -1.0F;
         var10011[4] = 0.0F;
         var10011[3] = var10003;
         var10011[2] = var3;
         var10011[1] = var2;
         var10011[0] = var1;
         Y(var10011);
         if (!a<"ß">(-437953557406491793L, var7)) {
            a<"ß">(new String[2], -437696944772043439L, var7);
         }
      } catch (IllegalArgumentException var12) {
         throw a<"ß">(var12, -437593279656252096L, var7);
      }
   }

   int Z(Object[] var1) {
      return this.p.size() + this.C.size() + this.a.size() + this.c.size();
   }

   private static void Q(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 6
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast [Z
      // 012: astore 1
      // 013: dup
      // 014: bipush 3
      // 015: aaload
      // 016: checkcast java/lang/Boolean
      // 019: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 01c: istore 4
      // 01e: dup
      // 01f: bipush 4
      // 020: aaload
      // 021: checkcast java/lang/Long
      // 024: invokevirtual java/lang/Long.longValue ()J
      // 027: lstore 2
      // 028: dup
      // 029: bipush 2
      // 02a: aaload
      // 02b: checkcast java/lang/Integer
      // 02e: invokevirtual java/lang/Integer.intValue ()I
      // 031: istore 7
      // 033: pop
      // 034: getstatic a/jq.b J
      // 037: lload 2
      // 038: lxor
      // 039: lstore 2
      // 03a: lload 2
      // 03b: dup2
      // 03c: ldc2_w 45534800476394
      // 03f: lxor
      // 040: dup2
      // 041: bipush 48
      // 043: lushr
      // 044: l2i
      // 045: istore 8
      // 047: dup2
      // 048: bipush 16
      // 04a: lshl
      // 04b: bipush 48
      // 04d: lushr
      // 04e: l2i
      // 04f: istore 9
      // 051: dup2
      // 052: bipush 32
      // 054: lshl
      // 055: bipush 32
      // 057: lushr
      // 058: l2i
      // 059: istore 10
      // 05b: pop2
      // 05c: dup2
      // 05d: ldc2_w 135727332527791
      // 060: lxor
      // 061: lstore 11
      // 063: pop2
      // 064: ldc2_w 8427646843003256087
      // 067: lload 2
      // 068: invokedynamic ß (JJ)[Ljava/lang/String; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: bipush 0
      // 06e: istore 18
      // 070: astore 17
      // 072: iload 18
      // 074: iload 6
      // 076: if_icmpge 2d7
      // 079: bipush -1
      // 07a: istore 19
      // 07c: bipush 0
      // 07d: istore 20
      // 07f: iload 20
      // 081: iload 7
      // 083: if_icmpgt 2c9
      // 086: iload 20
      // 088: aload 17
      // 08a: ifnonnull 074
      // 08d: lconst_0
      // 08e: lload 2
      // 08f: lcmp
      // 090: ifgt 07d
      // 093: aload 17
      // 095: ifnonnull 113
      // 098: iload 7
      // 09a: if_icmpge 1aa
      // 09d: goto 0aa
      // 0a0: ldc2_w 8427401698581618777
      // 0a3: lload 2
      // 0a4: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: athrow
      // 0aa: aload 1
      // 0ab: iload 6
      // 0ad: iload 7
      // 0af: iload 18
      // 0b1: lload 2
      // 0b2: lconst_1
      // 0b3: lcmp
      // 0b4: ifle 12a
      // 0b7: aload 17
      // 0b9: ifnonnull 12a
      // 0bc: goto 0c9
      // 0bf: ldc2_w 8427401698581618777
      // 0c2: lload 2
      // 0c3: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: athrow
      // 0c9: iload 20
      // 0cb: istore 13
      // 0cd: istore 14
      // 0cf: istore 15
      // 0d1: istore 16
      // 0d3: lload 11
      // 0d5: iload 16
      // 0d7: iload 15
      // 0d9: iload 14
      // 0db: iload 13
      // 0dd: bipush 6
      // 0df: anewarray 4
      // 0e2: dup_x1
      // 0e3: swap
      // 0e4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e7: bipush 5
      // 0e8: swap
      // 0e9: aastore
      // 0ea: dup_x1
      // 0eb: swap
      // 0ec: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ef: bipush 4
      // 0f0: swap
      // 0f1: aastore
      // 0f2: dup_x1
      // 0f3: swap
      // 0f4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f7: bipush 3
      // 0f8: swap
      // 0f9: aastore
      // 0fa: dup_x1
      // 0fb: swap
      // 0fc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ff: bipush 2
      // 100: swap
      // 101: aastore
      // 102: dup_x2
      // 103: dup_x2
      // 104: pop
      // 105: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 108: bipush 1
      // 109: swap
      // 10a: aastore
      // 10b: dup_x1
      // 10c: swap
      // 10d: bipush 0
      // 10e: swap
      // 10f: aastore
      // 110: invokestatic a/jq.M ([Ljava/lang/Object;)Z
      // 113: ifeq 1aa
      // 116: aload 1
      // 117: iload 6
      // 119: iload 7
      // 11b: iload 18
      // 11d: goto 12a
      // 120: ldc2_w 8427401698581618777
      // 123: lload 2
      // 124: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: athrow
      // 12a: iload 4
      // 12c: aload 17
      // 12e: ifnonnull 142
      // 131: ifeq 145
      // 134: goto 141
      // 137: ldc2_w 8427401698581618777
      // 13a: lload 2
      // 13b: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: athrow
      // 141: bipush -1
      // 142: goto 146
      // 145: bipush 1
      // 146: iadd
      // 147: iload 20
      // 149: istore 13
      // 14b: istore 14
      // 14d: istore 15
      // 14f: istore 16
      // 151: lload 11
      // 153: iload 16
      // 155: iload 15
      // 157: iload 14
      // 159: iload 13
      // 15b: bipush 6
      // 15d: anewarray 4
      // 160: dup_x1
      // 161: swap
      // 162: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 165: bipush 5
      // 166: swap
      // 167: aastore
      // 168: dup_x1
      // 169: swap
      // 16a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 16d: bipush 4
      // 16e: swap
      // 16f: aastore
      // 170: dup_x1
      // 171: swap
      // 172: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 175: bipush 3
      // 176: swap
      // 177: aastore
      // 178: dup_x1
      // 179: swap
      // 17a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 17d: bipush 2
      // 17e: swap
      // 17f: aastore
      // 180: dup_x2
      // 181: dup_x2
      // 182: pop
      // 183: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 186: bipush 1
      // 187: swap
      // 188: aastore
      // 189: dup_x1
      // 18a: swap
      // 18b: bipush 0
      // 18c: swap
      // 18d: aastore
      // 18e: invokestatic a/jq.M ([Ljava/lang/Object;)Z
      // 191: aload 17
      // 193: ifnonnull 1a7
      // 196: ifne 1aa
      // 199: goto 1a6
      // 19c: ldc2_w 8427401698581618777
      // 19f: lload 2
      // 1a0: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: athrow
      // 1a6: bipush 1
      // 1a7: goto 1ab
      // 1aa: bipush 0
      // 1ab: istore 21
      // 1ad: iload 21
      // 1af: aload 17
      // 1b1: ifnonnull 20c
      // 1b4: ifeq 1fd
      // 1b7: goto 1c4
      // 1ba: ldc2_w 8427401698581618777
      // 1bd: lload 2
      // 1be: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: athrow
      // 1c4: iload 19
      // 1c6: lconst_0
      // 1c7: lload 2
      // 1c8: lcmp
      // 1c9: ifgt 20c
      // 1cc: aload 17
      // 1ce: ifnonnull 20c
      // 1d1: goto 1de
      // 1d4: ldc2_w 8427401698581618777
      // 1d7: lload 2
      // 1d8: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: athrow
      // 1de: ifge 1fd
      // 1e1: goto 1ee
      // 1e4: ldc2_w 8427401698581618777
      // 1e7: lload 2
      // 1e8: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: athrow
      // 1ee: iload 20
      // 1f0: istore 19
      // 1f2: lload 2
      // 1f3: lconst_1
      // 1f4: lcmp
      // 1f5: iflt 2c4
      // 1f8: aload 17
      // 1fa: ifnull 2c1
      // 1fd: iload 21
      // 1ff: goto 20c
      // 202: ldc2_w 8427401698581618777
      // 205: lload 2
      // 206: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: athrow
      // 20c: aload 17
      // 20e: lconst_0
      // 20f: lload 2
      // 210: lcmp
      // 211: ifge 22b
      // 214: ifnonnull 229
      // 217: ifne 2c1
      // 21a: goto 227
      // 21d: ldc2_w 8427401698581618777
      // 220: lload 2
      // 221: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: athrow
      // 227: iload 19
      // 229: aload 17
      // 22b: ifnonnull 2bf
      // 22e: iflt 2c1
      // 231: goto 23e
      // 234: ldc2_w 8427401698581618777
      // 237: lload 2
      // 238: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23d: athrow
      // 23e: aload 0
      // 23f: bipush 5
      // 240: aaload
      // 241: checkcast java/util/List
      // 244: iload 6
      // 246: iload 7
      // 248: iload 18
      // 24a: iload 19
      // 24c: iload 8
      // 24e: i2s
      // 24f: iload 20
      // 251: iload 4
      // 253: iload 9
      // 255: i2c
      // 256: iload 10
      // 258: bipush 9
      // 25a: anewarray 4
      // 25d: dup_x1
      // 25e: swap
      // 25f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 262: bipush 8
      // 264: swap
      // 265: aastore
      // 266: dup_x1
      // 267: swap
      // 268: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 26b: bipush 7
      // 26d: swap
      // 26e: aastore
      // 26f: dup_x1
      // 270: swap
      // 271: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 274: bipush 6
      // 276: swap
      // 277: aastore
      // 278: dup_x1
      // 279: swap
      // 27a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 27d: bipush 5
      // 27e: swap
      // 27f: aastore
      // 280: dup_x1
      // 281: swap
      // 282: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 285: bipush 4
      // 286: swap
      // 287: aastore
      // 288: dup_x1
      // 289: swap
      // 28a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 28d: bipush 3
      // 28e: swap
      // 28f: aastore
      // 290: dup_x1
      // 291: swap
      // 292: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 295: bipush 2
      // 296: swap
      // 297: aastore
      // 298: dup_x1
      // 299: swap
      // 29a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 29d: bipush 1
      // 29e: swap
      // 29f: aastore
      // 2a0: dup_x1
      // 2a1: swap
      // 2a2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2a5: bipush 0
      // 2a6: swap
      // 2a7: aastore
      // 2a8: invokestatic a/jq.r ([Ljava/lang/Object;)La/QN;
      // 2ab: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 2b0: pop
      // 2b1: bipush -1
      // 2b2: goto 2bf
      // 2b5: ldc2_w 8427401698581618777
      // 2b8: lload 2
      // 2b9: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2be: athrow
      // 2bf: istore 19
      // 2c1: iinc 20 1
      // 2c4: aload 17
      // 2c6: ifnull 07f
      // 2c9: lload 2
      // 2ca: lconst_1
      // 2cb: lcmp
      // 2cc: ifle 2dd
      // 2cf: iinc 18 1
      // 2d2: aload 17
      // 2d4: ifnull 072
      // 2d7: lconst_0
      // 2d8: lload 2
      // 2d9: lcmp
      // 2da: ifge 079
      // 2dd: return
      // try (83 -> 91): 92 java/lang/IllegalArgumentException
      // try (89 -> 106): 107 java/lang/IllegalArgumentException
      // try (160 -> 165): 166 java/lang/IllegalArgumentException
      // try (170 -> 174): 175 java/lang/IllegalArgumentException
      // try (188 -> 235): 236 java/lang/IllegalArgumentException
      // try (244 -> 248): 249 java/lang/IllegalArgumentException
      // try (247 -> 260): 261 java/lang/IllegalArgumentException
      // try (253 -> 266): 267 java/lang/IllegalArgumentException
      // try (277 -> 280): 281 java/lang/IllegalArgumentException
      // try (285 -> 292): 293 java/lang/IllegalArgumentException
      // try (298 -> 301): 302 java/lang/IllegalArgumentException
      // try (300 -> 381): 382 java/lang/IllegalArgumentException
   }

   private static void f(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 3
      // 00d: aaload
      // 00e: checkcast java/lang/Boolean
      // 011: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 014: istore 6
      // 016: dup
      // 017: bipush 4
      // 018: aaload
      // 019: checkcast java/lang/Long
      // 01c: invokevirtual java/lang/Long.longValue ()J
      // 01f: lstore 3
      // 020: dup
      // 021: bipush 2
      // 022: aaload
      // 023: checkcast java/lang/Integer
      // 026: invokevirtual java/lang/Integer.intValue ()I
      // 029: istore 7
      // 02b: dup
      // 02c: bipush 0
      // 02d: aaload
      // 02e: checkcast [Z
      // 031: astore 5
      // 033: pop
      // 034: getstatic a/jq.b J
      // 037: lload 3
      // 038: lxor
      // 039: lstore 3
      // 03a: lload 3
      // 03b: dup2
      // 03c: ldc2_w 125302135795650
      // 03f: lxor
      // 040: lstore 8
      // 042: dup2
      // 043: ldc2_w 68973933008421
      // 046: lxor
      // 047: lstore 10
      // 049: pop2
      // 04a: ldc2_w 6167695777148476538
      // 04d: lload 3
      // 04e: invokedynamic ß (JJ)[Ljava/lang/String; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: bipush 0
      // 054: istore 17
      // 056: astore 16
      // 058: iload 17
      // 05a: iload 7
      // 05c: if_icmpge 2a5
      // 05f: bipush -1
      // 060: istore 18
      // 062: bipush 0
      // 063: istore 19
      // 065: iload 19
      // 067: iload 2
      // 068: if_icmpgt 297
      // 06b: iload 19
      // 06d: aload 16
      // 06f: ifnonnull 05a
      // 072: lload 3
      // 073: lconst_0
      // 074: lcmp
      // 075: iflt 063
      // 078: aload 16
      // 07a: ifnonnull 0f7
      // 07d: iload 2
      // 07e: if_icmpge 18e
      // 081: goto 08e
      // 084: ldc2_w 6168013625962332468
      // 087: lload 3
      // 088: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: aload 5
      // 090: iload 2
      // 091: iload 7
      // 093: iload 19
      // 095: lconst_1
      // 096: lload 3
      // 097: lcmp
      // 098: ifge 10e
      // 09b: aload 16
      // 09d: ifnonnull 10e
      // 0a0: goto 0ad
      // 0a3: ldc2_w 6168013625962332468
      // 0a6: lload 3
      // 0a7: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: athrow
      // 0ad: iload 17
      // 0af: istore 12
      // 0b1: istore 13
      // 0b3: istore 14
      // 0b5: istore 15
      // 0b7: lload 8
      // 0b9: iload 15
      // 0bb: iload 14
      // 0bd: iload 13
      // 0bf: iload 12
      // 0c1: bipush 6
      // 0c3: anewarray 4
      // 0c6: dup_x1
      // 0c7: swap
      // 0c8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0cb: bipush 5
      // 0cc: swap
      // 0cd: aastore
      // 0ce: dup_x1
      // 0cf: swap
      // 0d0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d3: bipush 4
      // 0d4: swap
      // 0d5: aastore
      // 0d6: dup_x1
      // 0d7: swap
      // 0d8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0db: bipush 3
      // 0dc: swap
      // 0dd: aastore
      // 0de: dup_x1
      // 0df: swap
      // 0e0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e3: bipush 2
      // 0e4: swap
      // 0e5: aastore
      // 0e6: dup_x2
      // 0e7: dup_x2
      // 0e8: pop
      // 0e9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ec: bipush 1
      // 0ed: swap
      // 0ee: aastore
      // 0ef: dup_x1
      // 0f0: swap
      // 0f1: bipush 0
      // 0f2: swap
      // 0f3: aastore
      // 0f4: invokestatic a/jq.M ([Ljava/lang/Object;)Z
      // 0f7: ifeq 18e
      // 0fa: aload 5
      // 0fc: iload 2
      // 0fd: iload 7
      // 0ff: iload 19
      // 101: goto 10e
      // 104: ldc2_w 6168013625962332468
      // 107: lload 3
      // 108: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: athrow
      // 10e: iload 17
      // 110: iload 6
      // 112: aload 16
      // 114: ifnonnull 128
      // 117: ifeq 12b
      // 11a: goto 127
      // 11d: ldc2_w 6168013625962332468
      // 120: lload 3
      // 121: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: athrow
      // 127: bipush -1
      // 128: goto 12c
      // 12b: bipush 1
      // 12c: iadd
      // 12d: istore 12
      // 12f: istore 13
      // 131: istore 14
      // 133: istore 15
      // 135: lload 8
      // 137: iload 15
      // 139: iload 14
      // 13b: iload 13
      // 13d: iload 12
      // 13f: bipush 6
      // 141: anewarray 4
      // 144: dup_x1
      // 145: swap
      // 146: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 149: bipush 5
      // 14a: swap
      // 14b: aastore
      // 14c: dup_x1
      // 14d: swap
      // 14e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 151: bipush 4
      // 152: swap
      // 153: aastore
      // 154: dup_x1
      // 155: swap
      // 156: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 159: bipush 3
      // 15a: swap
      // 15b: aastore
      // 15c: dup_x1
      // 15d: swap
      // 15e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 161: bipush 2
      // 162: swap
      // 163: aastore
      // 164: dup_x2
      // 165: dup_x2
      // 166: pop
      // 167: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 16a: bipush 1
      // 16b: swap
      // 16c: aastore
      // 16d: dup_x1
      // 16e: swap
      // 16f: bipush 0
      // 170: swap
      // 171: aastore
      // 172: invokestatic a/jq.M ([Ljava/lang/Object;)Z
      // 175: aload 16
      // 177: ifnonnull 18b
      // 17a: ifne 18e
      // 17d: goto 18a
      // 180: ldc2_w 6168013625962332468
      // 183: lload 3
      // 184: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: athrow
      // 18a: bipush 1
      // 18b: goto 18f
      // 18e: bipush 0
      // 18f: istore 20
      // 191: iload 20
      // 193: aload 16
      // 195: ifnonnull 1f2
      // 198: ifeq 1e3
      // 19b: goto 1a8
      // 19e: ldc2_w 6168013625962332468
      // 1a1: lload 3
      // 1a2: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: athrow
      // 1a8: iload 18
      // 1aa: lload 3
      // 1ab: ldc2_w 458124201172906394
      // 1ae: lcmp
      // 1af: ifgt 1f2
      // 1b2: aload 16
      // 1b4: ifnonnull 1f2
      // 1b7: goto 1c4
      // 1ba: ldc2_w 6168013625962332468
      // 1bd: lload 3
      // 1be: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: athrow
      // 1c4: ifge 1e3
      // 1c7: goto 1d4
      // 1ca: ldc2_w 6168013625962332468
      // 1cd: lload 3
      // 1ce: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d3: athrow
      // 1d4: iload 19
      // 1d6: istore 18
      // 1d8: lconst_1
      // 1d9: lload 3
      // 1da: lcmp
      // 1db: ifgt 292
      // 1de: aload 16
      // 1e0: ifnull 28f
      // 1e3: iload 20
      // 1e5: goto 1f2
      // 1e8: ldc2_w 6168013625962332468
      // 1eb: lload 3
      // 1ec: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: athrow
      // 1f2: aload 16
      // 1f4: lload 3
      // 1f5: lconst_1
      // 1f6: lcmp
      // 1f7: ifle 211
      // 1fa: ifnonnull 20f
      // 1fd: ifne 28f
      // 200: goto 20d
      // 203: ldc2_w 6168013625962332468
      // 206: lload 3
      // 207: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: athrow
      // 20d: iload 18
      // 20f: aload 16
      // 211: ifnonnull 28d
      // 214: iflt 28f
      // 217: goto 224
      // 21a: ldc2_w 6168013625962332468
      // 21d: lload 3
      // 21e: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: athrow
      // 224: aload 0
      // 225: bipush 5
      // 226: aaload
      // 227: checkcast java/util/List
      // 22a: iload 2
      // 22b: iload 7
      // 22d: iload 18
      // 22f: iload 19
      // 231: iload 17
      // 233: iload 6
      // 235: lload 10
      // 237: bipush 7
      // 239: anewarray 4
      // 23c: dup_x2
      // 23d: dup_x2
      // 23e: pop
      // 23f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 242: bipush 6
      // 244: swap
      // 245: aastore
      // 246: dup_x1
      // 247: swap
      // 248: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 24b: bipush 5
      // 24c: swap
      // 24d: aastore
      // 24e: dup_x1
      // 24f: swap
      // 250: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 253: bipush 4
      // 254: swap
      // 255: aastore
      // 256: dup_x1
      // 257: swap
      // 258: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 25b: bipush 3
      // 25c: swap
      // 25d: aastore
      // 25e: dup_x1
      // 25f: swap
      // 260: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 263: bipush 2
      // 264: swap
      // 265: aastore
      // 266: dup_x1
      // 267: swap
      // 268: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 26b: bipush 1
      // 26c: swap
      // 26d: aastore
      // 26e: dup_x1
      // 26f: swap
      // 270: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 273: bipush 0
      // 274: swap
      // 275: aastore
      // 276: invokestatic a/jq.o ([Ljava/lang/Object;)La/QN;
      // 279: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 27e: pop
      // 27f: bipush -1
      // 280: goto 28d
      // 283: ldc2_w 6168013625962332468
      // 286: lload 3
      // 287: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28c: athrow
      // 28d: istore 18
      // 28f: iinc 19 1
      // 292: aload 16
      // 294: ifnull 065
      // 297: lload 3
      // 298: lconst_1
      // 299: lcmp
      // 29a: ifle 2ab
      // 29d: iinc 17 1
      // 2a0: aload 16
      // 2a2: ifnull 058
      // 2a5: lload 3
      // 2a6: lconst_0
      // 2a7: lcmp
      // 2a8: ifle 05f
      // 2ab: return
      // try (64 -> 72): 73 java/lang/IllegalArgumentException
      // try (70 -> 87): 88 java/lang/IllegalArgumentException
      // try (141 -> 146): 147 java/lang/IllegalArgumentException
      // try (151 -> 156): 157 java/lang/IllegalArgumentException
      // try (169 -> 216): 217 java/lang/IllegalArgumentException
      // try (225 -> 229): 230 java/lang/IllegalArgumentException
      // try (228 -> 241): 242 java/lang/IllegalArgumentException
      // try (234 -> 247): 248 java/lang/IllegalArgumentException
      // try (258 -> 261): 262 java/lang/IllegalArgumentException
      // try (266 -> 273): 274 java/lang/IllegalArgumentException
      // try (279 -> 282): 283 java/lang/IllegalArgumentException
      // try (281 -> 347): 348 java/lang/IllegalArgumentException
   }

   private static QN r(Object[] var0) {
      byte var5 = (Boolean)var0[6];
      int var2 = (Integer)var0[7];
      int var6 = (Integer)var0[2];
      int var1 = (Integer)var0[1];
      int var7 = (Integer)var0[8];
      int var4 = (Integer)var0[0];
      int var8 = (Integer)var0[4];
      int var9 = (Integer)var0[3];
      int var3 = (Integer)var0[5];
      long var10 = ((long)var8 << 48 | (long)var2 << 48 >>> 16 | (long)var7 << 32 >>> 32) ^ b;
      String[] var12 = a<"ß">(2192418664035833743L, var10);

      float var10000;
      int var10001;
      byte var10002;
      label36: {
         label35: {
            try {
               var10000 = 1.0F;
               var10001 = var6;
               var10002 = var5;
               if (var12 != null) {
                  break label36;
               }

               if (var5 != 0) {
                  break label35;
               }
            } catch (IllegalArgumentException var20) {
               throw a<"ß">(var20, 2192171371987421889L, var10);
            }

            var10002 = 1;
            break label36;
         }

         var10002 = 0;
      }

      float var13 = var10000 - (float)(var10001 + var10002) / var4;
      float var14 = 1.0F - (float)var9 / var1;
      float var15 = 1.0F - (float)var3 / var1;
      float var16 = (var6 + 0.5F) / var4;
      float var17 = (float)var9 / var1;
      float var18 = (float)var3 / var1;

      try {
         if (var5 != 0) {
            return new QN(var13, var14, var13, var15, var16, var17, var16, var18);
         }
      } catch (IllegalArgumentException var19) {
         throw a<"ß">(var19, 2192171371987421889L, var10);
      }

      return new QN(var13, var15, var13, var14, var16, var18, var16, var17);
   }

   private static QN o(Object[] var0) {
      int var8 = (Integer)var0[4];
      int var7 = (Integer)var0[3];
      int var1 = (Integer)var0[1];
      int var4 = (Integer)var0[0];
      byte var2 = (Boolean)var0[5];
      int var3 = (Integer)var0[2];
      long var5 = (Long)var0[6];
      var5 = b ^ var5;
      String[] var10000 = a<"ß">(-3328419071532394451L, var5);
      float var10 = 1.0F - (float)var3 / var4;
      String[] var9 = var10000;
      float var11 = 1.0F - (float)var7 / var4;

      int var10001;
      byte var10002;
      label36: {
         label35: {
            try {
               var19 = 1.0F;
               var10001 = var8;
               var10002 = var2;
               if (var9 != null) {
                  break label36;
               }

               if (var2 != 0) {
                  break label35;
               }
            } catch (IllegalArgumentException var17) {
               throw a<"ß">(var17, -3328664345072597661L, var5);
            }

            var10002 = 1;
            break label36;
         }

         var10002 = 0;
      }

      float var12 = var19 - (float)(var10001 + var10002) / var1;
      float var13 = (float)var3 / var4;
      float var14 = (float)var7 / var4;
      float var15 = (var8 + 0.5F) / var1;

      try {
         if (var2 != 0) {
            return new QN(var11, var12, var10, var12, var14, var15, var13, var15);
         }
      } catch (IllegalArgumentException var16) {
         throw a<"ß">(var16, -3328664345072597661L, var5);
      }

      return new QN(var10, var12, var11, var12, var13, var15, var14, var15);
   }

   private static boolean M(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 4
      // 03: aaload
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 5
      // 0c: dup
      // 0d: bipush 3
      // 0e: aaload
      // 0f: checkcast java/lang/Integer
      // 12: invokevirtual java/lang/Integer.intValue ()I
      // 15: istore 6
      // 17: dup
      // 18: bipush 0
      // 19: aaload
      // 1a: checkcast [Z
      // 1d: astore 1
      // 1e: dup
      // 1f: bipush 1
      // 20: aaload
      // 21: checkcast java/lang/Long
      // 24: invokevirtual java/lang/Long.longValue ()J
      // 27: lstore 3
      // 28: dup
      // 29: bipush 5
      // 2a: aaload
      // 2b: checkcast java/lang/Integer
      // 2e: invokevirtual java/lang/Integer.intValue ()I
      // 31: istore 2
      // 32: dup
      // 33: bipush 2
      // 34: aaload
      // 35: checkcast java/lang/Integer
      // 38: invokevirtual java/lang/Integer.intValue ()I
      // 3b: istore 7
      // 3d: pop
      // 3e: getstatic a/jq.b J
      // 41: lload 3
      // 42: lxor
      // 43: lstore 3
      // 44: ldc2_w 7505349041436271050
      // 47: lload 3
      // 48: invokedynamic ß (JJ)[Ljava/lang/String; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: astore 8
      // 4f: iload 5
      // 51: aload 8
      // 53: ifnonnull 68
      // 56: iflt fd
      // 59: goto 66
      // 5c: ldc2_w 7505664562264095876
      // 5f: lload 3
      // 60: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: iload 5
      // 68: aload 8
      // 6a: lconst_0
      // 6b: lload 3
      // 6c: lcmp
      // 6d: ifgt 95
      // 70: ifnonnull 93
      // 73: iload 7
      // 75: if_icmpge fd
      // 78: goto 85
      // 7b: ldc2_w 7505664562264095876
      // 7e: lload 3
      // 7f: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: athrow
      // 85: iload 2
      // 86: goto 93
      // 89: ldc2_w 7505664562264095876
      // 8c: lload 3
      // 8d: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: athrow
      // 93: aload 8
      // 95: lload 3
      // 96: lconst_0
      // 97: lcmp
      // 98: ifle b1
      // 9b: ifnonnull af
      // 9e: iflt fd
      // a1: goto ae
      // a4: ldc2_w 7505664562264095876
      // a7: lload 3
      // a8: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad: athrow
      // ae: iload 2
      // af: aload 8
      // b1: lload 3
      // b2: ldc2_w -6696727582407759638
      // b5: lcmp
      // b6: iflt e6
      // b9: ifnonnull e4
      // bc: iload 6
      // be: if_icmpge fd
      // c1: goto ce
      // c4: ldc2_w 7505664562264095876
      // c7: lload 3
      // c8: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cd: athrow
      // ce: aload 1
      // cf: iload 2
      // d0: iload 7
      // d2: imul
      // d3: iload 5
      // d5: iadd
      // d6: baload
      // d7: goto e4
      // da: ldc2_w 7505664562264095876
      // dd: lload 3
      // de: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e3: athrow
      // e4: aload 8
      // e6: ifnonnull fa
      // e9: ifeq fd
      // ec: goto f9
      // ef: ldc2_w 7505664562264095876
      // f2: lload 3
      // f3: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/jq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f8: athrow
      // f9: bipush 1
      // fa: goto fe
      // fd: bipush 0
      // fe: ireturn
      // try (45 -> 49): 50 java/lang/IllegalArgumentException
      // try (55 -> 63): 64 java/lang/IllegalArgumentException
      // try (61 -> 69): 70 java/lang/IllegalArgumentException
      // try (74 -> 81): 82 java/lang/IllegalArgumentException
      // try (87 -> 95): 96 java/lang/IllegalArgumentException
      // try (93 -> 107): 108 java/lang/IllegalArgumentException
      // try (112 -> 115): 116 java/lang/IllegalArgumentException
   }

   private static void Y(Object[] var0) {
      float var8 = (Float)var0[5];
      List var10 = (List)var0[3];
      S3 var5 = (S3)var0[1];
      float var2 = (Float)var0[6];
      float var11 = (Float)var0[4];
      int var1 = (Integer)var0[7];
      int var6 = (Integer)var0[8];
      VertexConsumer var7 = (VertexConsumer)var0[2];
      Pose var9 = (Pose)var0[0];
      long var3 = (Long)var0[9];
      var3 = b ^ var3;
      String[] var12 = a<"ß">(-5610790922464298048L, var3);

      try {
         if (var10.isEmpty()) {
            return;
         }
      } catch (IllegalArgumentException var17) {
         throw a<"ß">(var17, -5610545649669183858L, var3);
      }

      Matrix4f var13 = var9.pose();
      Vector3f var14 = var9.transformNormal(var11, var8, 0.0F, new Vector3f());

      for (QN var16 : var10) {
         float var10004 = var16.an;
         float var10005 = var16.aB;
         float var10007 = var16.a_;
         float var10008 = var16.a1;
         Object[] var10013 = new Object[]{null, null, null, null, null, null, null, null, null, var6, var14};
         var10013[8] = var1;
         var10013[7] = var10008;
         var10013[6] = var10007;
         var10013[5] = 0.0F;
         var10013[4] = var10005;
         var10013[3] = var10004;
         var10013[2] = var7;
         var10013[1] = var13;
         var10013[0] = var5;
         B(var10013);
         var10004 = var16.al;
         var10005 = var16.a6;
         var10007 = var16.av;
         var10008 = var16.a4;
         var10013 = new Object[]{null, null, null, null, null, null, null, null, null, var6, var14};
         var10013[8] = var1;
         var10013[7] = var10008;
         var10013[6] = var10007;
         var10013[5] = 0.0F;
         var10013[4] = var10005;
         var10013[3] = var10004;
         var10013[2] = var7;
         var10013[1] = var13;
         var10013[0] = var5;
         B(var10013);
         var10004 = var16.al;
         var10005 = var16.a6;
         float var10006 = -var2;
         var10007 = var16.av;
         var10008 = var16.a4;
         var10013 = new Object[]{null, null, null, null, null, null, null, null, null, var6, var14};
         var10013[8] = var1;
         var10013[7] = var10008;
         var10013[6] = var10007;
         var10013[5] = var10006;
         var10013[4] = var10005;
         var10013[3] = var10004;
         var10013[2] = var7;
         var10013[1] = var13;
         var10013[0] = var5;
         B(var10013);
         var10004 = var16.an;
         var10005 = var16.aB;
         var10006 = -var2;
         var10007 = var16.a_;
         var10008 = var16.a1;
         var10013 = new Object[]{null, null, null, null, null, null, null, null, null, var6, var14};
         var10013[8] = var1;
         var10013[7] = var10008;
         var10013[6] = var10007;
         var10013[5] = var10006;
         var10013[4] = var10005;
         var10013[3] = var10004;
         var10013[2] = var7;
         var10013[1] = var13;
         var10013[0] = var5;
         B(var10013);
         if (var12 != null) {
            break;
         }
      }
   }

   private static void B(Object[] var0) {
      Vector3f var9 = (Vector3f)var0[10];
      S3 var7 = (S3)var0[0];
      var7.Y(0, (Matrix4f)var0[1], (Float)var0[3], (Float)var0[4], (Float)var0[5]);
      var7.O((VertexConsumer)var0[2], 0, -1, (Float)var0[6], (Float)var0[7], (Integer)var0[8], (Integer)var0[9], var9.x, var9.y, var9.z);
   }

   public static void i(String[] var0) {
      N = var0;
   }

   public static String[] b() {
      return N;
   }

   static {
      long var7 = b ^ 130743064906642L;
      a();
      if (a<"ß">(-2746513631497744384L, var7) != null) {
         a<"ß">(new String[1], -2746374738300793505L, var7);
      }

      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var7 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var7 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 5579999807530990868L;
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
      long var9 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var10001 = -1;
      long var0 = var9;
      k = (int)var0;
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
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
         case 0 -> 2;
         case 1 -> 39;
         case 2 -> 48;
         case 3 -> 42;
         case 4 -> 3;
         case 5 -> 19;
         case 6 -> 8;
         case 7 -> 26;
         case 8 -> 55;
         case 9 -> 28;
         case 10 -> 1;
         case 11 -> 18;
         case 12 -> 23;
         case 13 -> 54;
         case 14 -> 16;
         case 15 -> 41;
         case 16 -> 27;
         case 17 -> 47;
         case 18 -> 25;
         case 19 -> 40;
         case 20 -> 5;
         case 21 -> 17;
         case 22 -> 58;
         case 23 -> 57;
         case 24 -> 32;
         case 25 -> 22;
         case 26 -> 35;
         case 27 -> 46;
         case 28 -> 63;
         case 29 -> 4;
         case 30 -> 9;
         case 31 -> 6;
         case 32 -> 62;
         case 33 -> 49;
         case 34 -> 11;
         case 35 -> 53;
         case 36 -> 59;
         case 37 -> 60;
         case 38 -> 14;
         case 39 -> 52;
         case 40 -> 10;
         case 41 -> 43;
         case 42 -> 34;
         case 43 -> 15;
         case 44 -> 7;
         case 45 -> 36;
         case 46 -> 31;
         case 47 -> 12;
         case 48 -> 20;
         case 49 -> 33;
         case 50 -> 50;
         case 51 -> 61;
         case 52 -> 44;
         case 53 -> 45;
         case 54 -> 21;
         case 55 -> 56;
         case 56 -> 51;
         case 57 -> 13;
         case 58 -> 30;
         case 59 -> 29;
         case 60 -> 24;
         case 61 -> 37;
         case 62 -> 0;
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

      e[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      d[0] = "\toQ\u001a";
      d[1] = "#[\n\u0016K\u0011V{\u0001\u0019Z^+c\u0012\u001eS\u0017C";
      d[2] = "dj\u001be:?oe\n*]?bn\nex\u0012|l\u0018iq=zN\u0015gq#zb\u0002j";
      d[3] = "T'2V>'!\u00079Y/h\\\u001f*^&!4";
      d[4] = void.class;
      e[4] = "java/lang/Void";
      d[5] = "\u0006\u00100U";
      d[6] = boolean.class;
      e[6] = "java/lang/Boolean";
      d[7] = ")^dfZO\"Qu);A)Zqs";
      d[8] = "\u0000 \u0000\n\u0012\u000fB9\fr\b?\u0006?Z\n\u0004\u0003Z5\u0002Ib";
      d[9] = "k_~\u0011\r\u001e0Je\u0013<1P\u0011y\u0003\r\u0019`\u0014e\u0010Bx";
      d[10] = "S<Y*r\u0018\u0011%URc(U#\u0003*d\u0014\t)[i\u0002\u0012\u0010?\u0004nb\u0016Q$ER";
      d[11] = "\"R%\u0016_myG>\u0014ns\u0019\u001c\"\u0004_j)\u0019>\u0017\u0010\u000b#_&@Rk'\u001e=\u0001n";
      d[12] = "Q.+Kw,\u00137'3n\u001cT<2Rc \r82O\u0007%\u0000-/W;|\u0004-23";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4], false, jq.class.getClassLoader());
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
            var12 = b(522015776113848L, 0L);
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
            var23 = b(522015776113848L, 0L);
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
            var23 = b(522015776113848L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'q' && var8 != 'j' && var8 != 170 && var8 != 'w') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'G') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 223) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'q') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'j') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 170) {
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
         throw new RuntimeException("a/jq" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
