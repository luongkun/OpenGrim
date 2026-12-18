package a;

import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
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
import org.jspecify.annotations.Nullable;

public class CPQ implements W1 {
   private static final int B;
   private static final int H;
   private TR[] F;
   private final ArrayDeque<TR> q;
   private GpuDevice h;
   private CommandEncoder S;
   private TR w;
   private int E;
   private boolean X;
   private @Nullable String P;
   private double J;
   private static final long a = odd.vO(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map f;
   private static final Object[] g = new Object[7];
   private static final String[] i = new String[7];

   public CPQ() {
      long var1 = a ^ 86486652959325L;
      super();
      this.q = new ArrayDeque<>();
      this.X = (boolean)a<"f">(3866, 5486096831370841826L ^ var1);
      this.J = 1.0;
   }

   @Override
   public void W() {
      long var1 = a ^ 720019478299L;
      this.X = (boolean)a<"f">(3866, 5486165065964594084L ^ var1);
      this.P = null;
   }

   @Override
   public void h() {
      long var1 = a ^ 114453993477126L;
      long var3 = var1 ^ 98161091468460L;
      this.s(new Object[]{var3});
      this.X = (boolean)a<"f">(636, 2018367948266155482L ^ var1);
   }

   @Override
   public void P() {
      this.S = null;
   }

   @Override
   public @Nullable r8 R(Qe param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CPQ.a J
      // 003: ldc2_w 13785448699408
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 28100687538550
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 90597861105721
      // 014: lxor
      // 015: lstore 6
      // 017: dup2
      // 018: ldc2_w 94424084389530
      // 01b: lxor
      // 01c: lstore 8
      // 01e: pop2
      // 01f: ldc2_w -9051537753282742096
      // 022: lload 2
      // 023: invokedynamic Y (JJ)[La/AY; bsm=a/CPQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: astore 10
      // 02a: aload 0
      // 02b: aload 10
      // 02d: ifnonnull 050
      // 030: getfield a/CPQ.X Z
      // 033: ifne 04f
      // 036: goto 043
      // 039: ldc2_w -9051484180893592976
      // 03c: lload 2
      // 03d: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CPQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: athrow
      // 043: aconst_null
      // 044: areturn
      // 045: ldc2_w -9051484180893592976
      // 048: lload 2
      // 049: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CPQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: athrow
      // 04f: aload 0
      // 050: lload 6
      // 052: bipush 1
      // 053: anewarray 4
      // 056: dup_x2
      // 057: dup_x2
      // 058: pop
      // 059: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 05c: bipush 0
      // 05d: swap
      // 05e: aastore
      // 05f: invokevirtual a/CPQ.T ([Ljava/lang/Object;)La/TR;
      // 062: astore 11
      // 064: aload 11
      // 066: aload 10
      // 068: ifnonnull 07f
      // 06b: ifnonnull 07d
      // 06e: goto 07b
      // 071: ldc2_w -9051484180893592976
      // 074: lload 2
      // 075: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CPQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: athrow
      // 07b: aconst_null
      // 07c: areturn
      // 07d: aload 11
      // 07f: lload 8
      // 081: bipush 1
      // 082: anewarray 4
      // 085: dup_x2
      // 086: dup_x2
      // 087: pop
      // 088: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08b: bipush 0
      // 08c: swap
      // 08d: aastore
      // 08e: invokevirtual a/TR.R ([Ljava/lang/Object;)I
      // 091: istore 12
      // 093: iload 12
      // 095: ifge 09a
      // 098: aconst_null
      // 099: areturn
      // 09a: aload 0
      // 09b: aload 10
      // 09d: ifnonnull 0cb
      // 0a0: getfield a/CPQ.S Lcom/mojang/blaze3d/systems/CommandEncoder;
      // 0a3: ifnonnull 0ca
      // 0a6: goto 0b3
      // 0a9: ldc2_w -9051484180893592976
      // 0ac: lload 2
      // 0ad: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CPQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: athrow
      // 0b3: aload 0
      // 0b4: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 0b7: invokevirtual com/mojang/blaze3d/systems/GpuDevice.createCommandEncoder ()Lcom/mojang/blaze3d/systems/CommandEncoder;
      // 0ba: putfield a/CPQ.S Lcom/mojang/blaze3d/systems/CommandEncoder;
      // 0bd: goto 0ca
      // 0c0: ldc2_w -9051484180893592976
      // 0c3: lload 2
      // 0c4: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CPQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: athrow
      // 0ca: aload 0
      // 0cb: getfield a/CPQ.S Lcom/mojang/blaze3d/systems/CommandEncoder;
      // 0ce: aload 11
      // 0d0: bipush 0
      // 0d1: anewarray 4
      // 0d4: invokevirtual a/TR.z ([Ljava/lang/Object;)Lcom/mojang/blaze3d/systems/GpuQueryPool;
      // 0d7: iload 12
      // 0d9: invokevirtual com/mojang/blaze3d/systems/CommandEncoder.writeTimestamp (Lcom/mojang/blaze3d/systems/GpuQueryPool;I)V
      // 0dc: new a/xN
      // 0df: dup
      // 0e0: aload 11
      // 0e2: aload 1
      // 0e3: iload 12
      // 0e5: invokespecial a/xN.<init> (La/TR;La/Qe;I)V
      // 0e8: areturn
      // 0e9: astore 11
      // 0eb: aload 0
      // 0ec: lload 4
      // 0ee: aload 11
      // 0f0: bipush 2
      // 0f1: anewarray 4
      // 0f4: dup_x1
      // 0f5: swap
      // 0f6: bipush 1
      // 0f7: swap
      // 0f8: aastore
      // 0f9: dup_x2
      // 0fa: dup_x2
      // 0fb: pop
      // 0fc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ff: bipush 0
      // 100: swap
      // 101: aastore
      // 102: invokevirtual a/CPQ.o ([Ljava/lang/Object;)V
      // 105: aconst_null
      // 106: areturn
      // try (51 -> 55): 56 java/lang/RuntimeException
      // try (25 -> 34): 34 java/lang/RuntimeException
      // try (22 -> 27): 28 java/lang/RuntimeException
      // try (38 -> 61): 113 java/lang/RuntimeException
      // try (62 -> 78): 113 java/lang/RuntimeException
      // try (82 -> 93): 94 java/lang/RuntimeException
      // try (79 -> 84): 85 java/lang/RuntimeException
      // try (79 -> 112): 113 java/lang/RuntimeException
   }

   @Override
   public void G(@Nullable r8 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CPQ.a J
      // 03: ldc2_w 39713025604013
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 53985447954123
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -1306234343193700595
      // 14: lload 2
      // 15: invokedynamic Y (JJ)[La/AY; bsm=a/CPQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: astore 6
      // 1c: aload 6
      // 1e: aload 1
      // 1f: checkcast a/xN
      // 22: astore 7
      // 24: ifnonnull 81
      // 27: aload 7
      // 29: ifnonnull 44
      // 2c: goto 39
      // 2f: ldc2_w -1306180712821916211
      // 32: lload 2
      // 33: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CPQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: return
      // 3a: ldc2_w -1306180712821916211
      // 3d: lload 2
      // 3e: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CPQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: athrow
      // 44: aload 0
      // 45: getfield a/CPQ.S Lcom/mojang/blaze3d/systems/CommandEncoder;
      // 48: aload 7
      // 4a: invokevirtual a/xN.n8 ()La/TR;
      // 4d: bipush 0
      // 4e: anewarray 4
      // 51: invokevirtual a/TR.z ([Ljava/lang/Object;)Lcom/mojang/blaze3d/systems/GpuQueryPool;
      // 54: aload 7
      // 56: invokevirtual a/xN.xr ()I
      // 59: bipush 1
      // 5a: iadd
      // 5b: invokevirtual com/mojang/blaze3d/systems/CommandEncoder.writeTimestamp (Lcom/mojang/blaze3d/systems/GpuQueryPool;I)V
      // 5e: aload 7
      // 60: invokevirtual a/xN.n8 ()La/TR;
      // 63: aload 7
      // 65: invokevirtual a/xN.kx ()La/Qe;
      // 68: aload 7
      // 6a: invokevirtual a/xN.xr ()I
      // 6d: bipush 2
      // 6e: anewarray 4
      // 71: dup_x1
      // 72: swap
      // 73: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 76: bipush 1
      // 77: swap
      // 78: aastore
      // 79: dup_x1
      // 7a: swap
      // 7b: bipush 0
      // 7c: swap
      // 7d: aastore
      // 7e: invokevirtual a/TR.u ([Ljava/lang/Object;)V
      // 81: goto a0
      // 84: astore 8
      // 86: aload 0
      // 87: lload 4
      // 89: aload 8
      // 8b: bipush 2
      // 8c: anewarray 4
      // 8f: dup_x1
      // 90: swap
      // 91: bipush 1
      // 92: swap
      // 93: aastore
      // 94: dup_x2
      // 95: dup_x2
      // 96: pop
      // 97: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9a: bipush 0
      // 9b: swap
      // 9c: aastore
      // 9d: invokevirtual a/CPQ.o ([Ljava/lang/Object;)V
      // a0: return
      // try (19 -> 27): 27 java/lang/RuntimeException
      // try (18 -> 21): 22 java/lang/RuntimeException
      // try (31 -> 63): 64 java/lang/RuntimeException
   }

   @Override
   public void Y() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CPQ.a J
      // 03: ldc2_w 63966128877035
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 103678621873404
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w -461252849361419445
      // 13: lload 1
      // 14: invokedynamic Y (JJ)[La/AY; bsm=a/CPQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: astore 5
      // 1b: aload 0
      // 1c: aconst_null
      // 1d: aload 5
      // 1f: ifnonnull 68
      // 22: putfield a/CPQ.S Lcom/mojang/blaze3d/systems/CommandEncoder;
      // 25: aload 0
      // 26: getfield a/CPQ.w La/TR;
      // 29: ifnull 6b
      // 2c: goto 39
      // 2f: ldc2_w -461164052670617205
      // 32: lload 1
      // 33: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CPQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: aload 0
      // 3a: getfield a/CPQ.w La/TR;
      // 3d: lload 3
      // 3e: bipush 1
      // 3f: anewarray 4
      // 42: dup_x2
      // 43: dup_x2
      // 44: pop
      // 45: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 48: bipush 0
      // 49: swap
      // 4a: aastore
      // 4b: invokevirtual a/TR.j ([Ljava/lang/Object;)V
      // 4e: aload 0
      // 4f: getfield a/CPQ.q Ljava/util/ArrayDeque;
      // 52: aload 0
      // 53: getfield a/CPQ.w La/TR;
      // 56: invokevirtual java/util/ArrayDeque.addLast (Ljava/lang/Object;)V
      // 59: aload 0
      // 5a: aconst_null
      // 5b: goto 68
      // 5e: ldc2_w -461164052670617205
      // 61: lload 1
      // 62: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CPQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: putfield a/CPQ.w La/TR;
      // 6b: return
      // try (14 -> 22): 23 java/lang/RuntimeException
      // try (18 -> 47): 48 java/lang/RuntimeException
   }

   @Override
   public void F(QH param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CPQ.a J
      // 03: ldc2_w 30783345104615
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 119029136436208
      // 0d: lxor
      // 0e: lstore 4
      // 10: dup2
      // 11: ldc2_w 16459688569217
      // 14: lxor
      // 15: lstore 6
      // 17: pop2
      // 18: ldc2_w -4425511039280924601
      // 1b: lload 2
      // 1c: invokedynamic Y (JJ)[La/AY; bsm=a/CPQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: astore 8
      // 23: aload 0
      // 24: aload 8
      // 26: ifnonnull 48
      // 29: getfield a/CPQ.X Z
      // 2c: ifne 47
      // 2f: goto 3c
      // 32: ldc2_w -4425423874945363321
      // 35: lload 2
      // 36: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CPQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: return
      // 3d: ldc2_w -4425423874945363321
      // 40: lload 2
      // 41: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CPQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: aload 0
      // 48: getfield a/CPQ.q Ljava/util/ArrayDeque;
      // 4b: invokevirtual java/util/ArrayDeque.isEmpty ()Z
      // 4e: ifne b1
      // 51: aload 0
      // 52: getfield a/CPQ.q Ljava/util/ArrayDeque;
      // 55: invokevirtual java/util/ArrayDeque.peekFirst ()Ljava/lang/Object;
      // 58: checkcast a/TR
      // 5b: aload 1
      // 5c: aload 0
      // 5d: getfield a/CPQ.J D
      // 60: lload 4
      // 62: bipush 3
      // 63: anewarray 4
      // 66: dup_x2
      // 67: dup_x2
      // 68: pop
      // 69: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6c: bipush 2
      // 6d: swap
      // 6e: aastore
      // 6f: dup_x2
      // 70: dup_x2
      // 71: pop
      // 72: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 75: bipush 1
      // 76: swap
      // 77: aastore
      // 78: dup_x1
      // 79: swap
      // 7a: bipush 0
      // 7b: swap
      // 7c: aastore
      // 7d: invokevirtual a/TR.a ([Ljava/lang/Object;)Z
      // 80: ifne 84
      // 83: return
      // 84: goto a4
      // 87: astore 9
      // 89: aload 0
      // 8a: lload 6
      // 8c: aload 9
      // 8e: bipush 2
      // 8f: anewarray 4
      // 92: dup_x1
      // 93: swap
      // 94: bipush 1
      // 95: swap
      // 96: aastore
      // 97: dup_x2
      // 98: dup_x2
      // 99: pop
      // 9a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9d: bipush 0
      // 9e: swap
      // 9f: aastore
      // a0: invokevirtual a/CPQ.o ([Ljava/lang/Object;)V
      // a3: return
      // a4: aload 0
      // a5: getfield a/CPQ.q Ljava/util/ArrayDeque;
      // a8: invokevirtual java/util/ArrayDeque.removeFirst ()Ljava/lang/Object;
      // ab: pop
      // ac: aload 8
      // ae: ifnull 47
      // b1: return
      // try (21 -> 29): 29 java/lang/RuntimeException
      // try (18 -> 23): 24 java/lang/RuntimeException
      // try (37 -> 68): 70 java/lang/RuntimeException
   }

   @Override
   public void o() {
      long var1 = a ^ 33652011464098L;
      long var3 = var1 ^ 87571776590031L;
      this.X = (boolean)a<"f">(636, 2018413592316972158L ^ var1);
      this.j(new Object[]{var3});
   }

   @Override
   public @Nullable String D() {
      return this.P;
   }

   private void o(Object[] var1) {
      RuntimeException var2 = (RuntimeException)var1[1];
      long var3 = (Long)var1[0];
      var3 = a ^ var3;
      this.X = (boolean)a<"f">(636, 2018386828895834825L ^ var3);
      this.P = var2.getClass().getSimpleName() + b + var2.getMessage();
   }

   private void j(Object[] param1) {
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
      // 0c: getstatic a/CPQ.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -6526784437871419458
      // 15: lload 2
      // 16: invokedynamic Y (JJ)[La/AY; bsm=a/CPQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 0
      // 1e: aload 4
      // 20: ifnonnull c0
      // 23: getfield a/CPQ.F [La/TR;
      // 26: ifnull a1
      // 29: goto 36
      // 2c: ldc2_w -6526589539414297218
      // 2f: lload 2
      // 30: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CPQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: getfield a/CPQ.F [La/TR;
      // 3a: astore 5
      // 3c: aload 5
      // 3e: arraylength
      // 3f: istore 6
      // 41: bipush 0
      // 42: istore 7
      // 44: iload 7
      // 46: iload 6
      // 48: if_icmpge a1
      // 4b: aload 5
      // 4d: iload 7
      // 4f: aaload
      // 50: astore 8
      // 52: aload 4
      // 54: lload 2
      // 55: lconst_1
      // 56: lcmp
      // 57: ifle 5f
      // 5a: ifnonnull c4
      // 5d: aload 4
      // 5f: lconst_0
      // 60: lload 2
      // 61: lcmp
      // 62: ifgt 9e
      // 65: ifnonnull 9c
      // 68: goto 75
      // 6b: ldc2_w -6526589539414297218
      // 6e: lload 2
      // 6f: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CPQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: athrow
      // 75: aload 8
      // 77: ifnull 99
      // 7a: goto 87
      // 7d: ldc2_w -6526589539414297218
      // 80: lload 2
      // 81: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CPQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: athrow
      // 87: aload 8
      // 89: invokevirtual a/TR.close ()V
      // 8c: goto 99
      // 8f: ldc2_w -6526589539414297218
      // 92: lload 2
      // 93: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CPQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: athrow
      // 99: iinc 7 1
      // 9c: aload 4
      // 9e: ifnull 44
      // a1: aload 0
      // a2: aconst_null
      // a3: putfield a/CPQ.F [La/TR;
      // a6: lload 2
      // a7: aload 0
      // a8: getfield a/CPQ.q Ljava/util/ArrayDeque;
      // ab: invokevirtual java/util/ArrayDeque.clear ()V
      // ae: ldc2_w 8846978528686825285
      // b1: aload 0
      // b2: aconst_null
      // b3: putfield a/CPQ.h Lcom/mojang/blaze3d/systems/GpuDevice;
      // b6: lcmp
      // b7: ifge c4
      // ba: aload 0
      // bb: aconst_null
      // bc: putfield a/CPQ.S Lcom/mojang/blaze3d/systems/CommandEncoder;
      // bf: aload 0
      // c0: aconst_null
      // c1: putfield a/CPQ.w La/TR;
      // c4: return
      // try (16 -> 21): 22 java/lang/RuntimeException
      // try (41 -> 53): 54 java/lang/RuntimeException
      // try (47 -> 60): 61 java/lang/RuntimeException
      // try (58 -> 67): 68 java/lang/RuntimeException
   }

   private void s(Object[] param1) {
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
      // 0c: getstatic a/CPQ.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 100996853101824
      // 17: lxor
      // 18: lstore 4
      // 1a: pop2
      // 1b: ldc2_w 624685618027426425
      // 1e: lload 2
      // 1f: invokedynamic Y (JJ)[La/AY; bsm=a/CPQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: astore 6
      // 26: aload 0
      // 27: aload 6
      // 29: ifnonnull cc
      // 2c: getfield a/CPQ.F [La/TR;
      // 2f: ifnull b9
      // 32: goto 3f
      // 35: ldc2_w 624739227654920377
      // 38: lload 2
      // 39: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CPQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: aload 0
      // 40: getfield a/CPQ.F [La/TR;
      // 43: astore 7
      // 45: aload 7
      // 47: arraylength
      // 48: istore 8
      // 4a: bipush 0
      // 4b: istore 9
      // 4d: iload 9
      // 4f: iload 8
      // 51: if_icmpge b9
      // 54: aload 7
      // 56: iload 9
      // 58: aaload
      // 59: astore 10
      // 5b: aload 6
      // 5d: lload 2
      // 5e: lconst_0
      // 5f: lcmp
      // 60: ifle 68
      // 63: ifnonnull d0
      // 66: aload 6
      // 68: lload 2
      // 69: lconst_0
      // 6a: lcmp
      // 6b: ifle b6
      // 6e: ifnonnull b4
      // 71: goto 7e
      // 74: ldc2_w 624739227654920377
      // 77: lload 2
      // 78: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CPQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: athrow
      // 7e: aload 10
      // 80: ifnull b1
      // 83: goto 90
      // 86: ldc2_w 624739227654920377
      // 89: lload 2
      // 8a: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CPQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: athrow
      // 90: aload 10
      // 92: lload 4
      // 94: bipush 1
      // 95: anewarray 4
      // 98: dup_x2
      // 99: dup_x2
      // 9a: pop
      // 9b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9e: bipush 0
      // 9f: swap
      // a0: aastore
      // a1: invokevirtual a/TR.l ([Ljava/lang/Object;)V
      // a4: goto b1
      // a7: ldc2_w 624739227654920377
      // aa: lload 2
      // ab: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CPQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0: athrow
      // b1: iinc 9 1
      // b4: aload 6
      // b6: ifnull 4d
      // b9: aload 0
      // ba: getfield a/CPQ.q Ljava/util/ArrayDeque;
      // bd: invokevirtual java/util/ArrayDeque.clear ()V
      // c0: lconst_0
      // c1: aload 0
      // c2: aconst_null
      // c3: putfield a/CPQ.S Lcom/mojang/blaze3d/systems/CommandEncoder;
      // c6: lload 2
      // c7: lcmp
      // c8: ifge d0
      // cb: aload 0
      // cc: aconst_null
      // cd: putfield a/CPQ.w La/TR;
      // d0: return
      // try (22 -> 27): 28 java/lang/RuntimeException
      // try (47 -> 59): 60 java/lang/RuntimeException
      // try (53 -> 66): 67 java/lang/RuntimeException
      // try (64 -> 83): 84 java/lang/RuntimeException
   }

   private TR T(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: pop
      // 00c: getstatic a/CPQ.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 96895432645948
      // 017: lxor
      // 018: lstore 4
      // 01a: dup2
      // 01b: ldc2_w 30895763294007
      // 01e: lxor
      // 01f: lstore 6
      // 021: dup2
      // 022: ldc2_w 42853325809265
      // 025: lxor
      // 026: lstore 8
      // 028: pop2
      // 029: ldc2_w -709251037954634502
      // 02c: lload 2
      // 02d: invokedynamic Y (JJ)[La/AY; bsm=a/CPQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: astore 10
      // 034: aload 0
      // 035: aload 10
      // 037: ifnonnull 05b
      // 03a: getfield a/CPQ.w La/TR;
      // 03d: ifnull 05f
      // 040: goto 04d
      // 043: ldc2_w -709058871063386566
      // 046: lload 2
      // 047: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CPQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: athrow
      // 04d: aload 0
      // 04e: goto 05b
      // 051: ldc2_w -709058871063386566
      // 054: lload 2
      // 055: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CPQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: athrow
      // 05b: getfield a/CPQ.w La/TR;
      // 05e: areturn
      // 05f: invokestatic com/mojang/blaze3d/systems/RenderSystem.tryGetDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 062: astore 11
      // 064: aload 11
      // 066: lload 2
      // 067: lconst_1
      // 068: lcmp
      // 069: ifle 0a3
      // 06c: aload 10
      // 06e: ifnonnull 0a3
      // 071: ifnonnull 08d
      // 074: goto 081
      // 077: ldc2_w -709058871063386566
      // 07a: lload 2
      // 07b: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CPQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: athrow
      // 081: aconst_null
      // 082: areturn
      // 083: ldc2_w -709058871063386566
      // 086: lload 2
      // 087: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CPQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: athrow
      // 08d: aload 0
      // 08e: aload 10
      // 090: ifnonnull 0f5
      // 093: getfield a/CPQ.h Lcom/mojang/blaze3d/systems/GpuDevice;
      // 096: goto 0a3
      // 099: ldc2_w -709058871063386566
      // 09c: lload 2
      // 09d: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CPQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: athrow
      // 0a3: ifnull 0f4
      // 0a6: aload 0
      // 0a7: lconst_0
      // 0a8: lload 2
      // 0a9: lcmp
      // 0aa: ifge 0f5
      // 0ad: aload 10
      // 0af: ifnonnull 0f5
      // 0b2: goto 0bf
      // 0b5: ldc2_w -709058871063386566
      // 0b8: lload 2
      // 0b9: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CPQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: getfield a/CPQ.h Lcom/mojang/blaze3d/systems/GpuDevice;
      // 0c2: aload 11
      // 0c4: if_acmpeq 0f4
      // 0c7: goto 0d4
      // 0ca: ldc2_w -709058871063386566
      // 0cd: lload 2
      // 0ce: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CPQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: athrow
      // 0d4: aload 0
      // 0d5: lload 6
      // 0d7: bipush 1
      // 0d8: anewarray 4
      // 0db: dup_x2
      // 0dc: dup_x2
      // 0dd: pop
      // 0de: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e1: bipush 0
      // 0e2: swap
      // 0e3: aastore
      // 0e4: invokevirtual a/CPQ.j ([Ljava/lang/Object;)V
      // 0e7: goto 0f4
      // 0ea: ldc2_w -709058871063386566
      // 0ed: lload 2
      // 0ee: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CPQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: athrow
      // 0f4: aload 0
      // 0f5: aload 10
      // 0f7: ifnonnull 129
      // 0fa: getfield a/CPQ.F [La/TR;
      // 0fd: ifnonnull 1bc
      // 100: goto 10d
      // 103: ldc2_w -709058871063386566
      // 106: lload 2
      // 107: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CPQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: athrow
      // 10d: aload 0
      // 10e: bipush 4
      // 10f: anewarray 8
      // 112: putfield a/CPQ.F [La/TR;
      // 115: aload 0
      // 116: aload 11
      // 118: putfield a/CPQ.h Lcom/mojang/blaze3d/systems/GpuDevice;
      // 11b: aload 0
      // 11c: goto 129
      // 11f: ldc2_w -709058871063386566
      // 122: lload 2
      // 123: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CPQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: athrow
      // 129: aload 11
      // 12b: invokevirtual com/mojang/blaze3d/systems/GpuDevice.getDeviceInfo ()Lcom/mojang/blaze3d/systems/DeviceInfo;
      // 12e: invokevirtual com/mojang/blaze3d/systems/DeviceInfo.timestampPeriod ()F
      // 131: f2d
      // 132: putfield a/CPQ.J D
      // 135: bipush 0
      // 136: istore 12
      // 138: iload 12
      // 13a: aload 0
      // 13b: getfield a/CPQ.F [La/TR;
      // 13e: arraylength
      // 13f: if_icmpge 188
      // 142: aload 0
      // 143: getfield a/CPQ.F [La/TR;
      // 146: iload 12
      // 148: new a/TR
      // 14b: dup
      // 14c: aload 11
      // 14e: sipush 3994
      // 151: ldc2_w 8699743568864007779
      // 154: lload 2
      // 155: lxor
      // 156: invokedynamic f (IJ)I bsm=a/CPQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: invokevirtual com/mojang/blaze3d/systems/GpuDevice.createTimestampQueryPool (I)Lcom/mojang/blaze3d/systems/GpuQueryPool;
      // 15e: invokespecial a/TR.<init> (Lcom/mojang/blaze3d/systems/GpuQueryPool;)V
      // 161: aastore
      // 162: lconst_0
      // 163: lload 2
      // 164: lcmp
      // 165: ifge 170
      // 168: aload 10
      // 16a: ifnonnull 1bc
      // 16d: iinc 12 1
      // 170: aload 10
      // 172: ifnull 138
      // 175: lload 2
      // 176: lconst_0
      // 177: lcmp
      // 178: ifle 162
      // 17b: goto 188
      // 17e: ldc2_w -709058871063386566
      // 181: lload 2
      // 182: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CPQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: athrow
      // 188: goto 1bc
      // 18b: astore 12
      // 18d: aload 0
      // 18e: lload 6
      // 190: bipush 1
      // 191: anewarray 4
      // 194: dup_x2
      // 195: dup_x2
      // 196: pop
      // 197: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19a: bipush 0
      // 19b: swap
      // 19c: aastore
      // 19d: invokevirtual a/CPQ.j ([Ljava/lang/Object;)V
      // 1a0: aload 0
      // 1a1: lload 4
      // 1a3: aload 12
      // 1a5: bipush 2
      // 1a6: anewarray 4
      // 1a9: dup_x1
      // 1aa: swap
      // 1ab: bipush 1
      // 1ac: swap
      // 1ad: aastore
      // 1ae: dup_x2
      // 1af: dup_x2
      // 1b0: pop
      // 1b1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b4: bipush 0
      // 1b5: swap
      // 1b6: aastore
      // 1b7: invokevirtual a/CPQ.o ([Ljava/lang/Object;)V
      // 1ba: aconst_null
      // 1bb: areturn
      // 1bc: bipush 0
      // 1bd: istore 12
      // 1bf: iload 12
      // 1c1: aload 0
      // 1c2: getfield a/CPQ.F [La/TR;
      // 1c5: arraylength
      // 1c6: if_icmpge 23c
      // 1c9: aload 0
      // 1ca: getfield a/CPQ.E I
      // 1cd: iload 12
      // 1cf: iadd
      // 1d0: aload 0
      // 1d1: getfield a/CPQ.F [La/TR;
      // 1d4: arraylength
      // 1d5: irem
      // 1d6: istore 13
      // 1d8: aload 10
      // 1da: lload 2
      // 1db: lconst_1
      // 1dc: lcmp
      // 1dd: iflt 239
      // 1e0: ifnonnull 237
      // 1e3: aload 0
      // 1e4: getfield a/CPQ.F [La/TR;
      // 1e7: iload 13
      // 1e9: aaload
      // 1ea: lload 8
      // 1ec: bipush 1
      // 1ed: anewarray 4
      // 1f0: dup_x2
      // 1f1: dup_x2
      // 1f2: pop
      // 1f3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1f6: bipush 0
      // 1f7: swap
      // 1f8: aastore
      // 1f9: invokevirtual a/TR.p ([Ljava/lang/Object;)Z
      // 1fc: ifeq 234
      // 1ff: goto 20c
      // 202: ldc2_w -709058871063386566
      // 205: lload 2
      // 206: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CPQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: athrow
      // 20c: aload 0
      // 20d: iload 13
      // 20f: bipush 1
      // 210: iadd
      // 211: aload 0
      // 212: getfield a/CPQ.F [La/TR;
      // 215: arraylength
      // 216: irem
      // 217: putfield a/CPQ.E I
      // 21a: aload 0
      // 21b: aload 0
      // 21c: getfield a/CPQ.F [La/TR;
      // 21f: iload 13
      // 221: aaload
      // 222: putfield a/CPQ.w La/TR;
      // 225: aload 0
      // 226: getfield a/CPQ.w La/TR;
      // 229: areturn
      // 22a: ldc2_w -709058871063386566
      // 22d: lload 2
      // 22e: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/CPQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 233: athrow
      // 234: iinc 12 1
      // 237: aload 10
      // 239: ifnull 1bf
      // 23c: aconst_null
      // 23d: areturn
      // try (151 -> 174): 179 java/lang/RuntimeException
      // try (119 -> 134): 135 java/lang/RuntimeException
      // try (117 -> 121): 122 java/lang/RuntimeException
      // try (91 -> 111): 112 java/lang/RuntimeException
      // try (79 -> 94): 95 java/lang/RuntimeException
      // try (78 -> 86): 87 java/lang/RuntimeException
      // try (69 -> 73): 74 java/lang/RuntimeException
      // try (57 -> 65): 65 java/lang/RuntimeException
      // try (50 -> 58): 59 java/lang/RuntimeException
      // try (33 -> 41): 42 java/lang/RuntimeException
      // try (30 -> 35): 36 java/lang/RuntimeException
      // try (144 -> 183): 184 java/lang/RuntimeException
      // try (233 -> 255): 256 java/lang/RuntimeException
      // try (239 -> 278): 278 java/lang/RuntimeException
   }

   static {
      a();
      long var11 = a ^ 93071619839452L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal("\u00123\u009aZ\u0017ffd".getBytes("ISO-8859-1"));
      String var22 = a(var15).intern();
      int var10001 = -1;
      b = var22;
      f = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[5];
      int var3 = 0;
      String var4 = "³Ü\u000fìW\u0005â\rINY\u0002_\u0000/µ¯\u001f¬j\u001aÁ=\u0080";
      int var5 = "³Ü\u000fìW\u0005â\rINY\u0002_\u0000/µ¯\u001f¬j\u001aÁ=\u0080".length();
      byte var2 = 0;

      label29:
      while (true) {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var18 = var6;
         var10001 = var3++;
         long var24 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var27 = -1;

         while (true) {
            long var8 = var24;
            byte[] var10 = var0.doFinal(
               new byte[]{
                  (byte)(var8 >>> 56),
                  (byte)(var8 >>> 48),
                  (byte)(var8 >>> 40),
                  (byte)(var8 >>> 32),
                  (byte)(var8 >>> 24),
                  (byte)(var8 >>> 16),
                  (byte)(var8 >>> 8),
                  (byte)var8
               }
            );
            long var29 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var27) {
               case 0:
                  var18[var10001] = var29;
                  if (var2 >= var5) {
                     c = var6;
                     d = new ConcurrentHashMap();
                     B = a<"f">(17748, var11 ^ 6889647462617574186L);
                     H = a<"f">(23364, var11 ^ 8290846443615909177L);
                     return;
                  }
                  break;
               default:
                  var18[var10001] = var29;
                  if (var2 < var5) {
                     continue label29;
                  }

                  var4 = "\u0018v\u0013Î\u0088Y×Ë\u0010èÊÊÂÕJ\"";
                  var5 = "\u0018v\u0013Î\u0088Y×Ë\u0010èÊÊÂÕJ\"".length();
                  var2 = 0;
            }

            byte var21 = var2;
            var2 += 8;
            var7 = var4.substring(var21, var2).getBytes("ISO-8859-1");
            var18 = var6;
            var10001 = var3++;
            var24 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var27 = 0;
         }
      }
   }

   private static RuntimeException a(RuntimeException var0) {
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 12242;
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
      Object[] var9 = (Object[])f.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            f.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/CPQ", var15);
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
         throw new RuntimeException("a/CPQ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      }

      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 59;
         case 1 -> 23;
         case 2 -> 51;
         case 3 -> 44;
         case 4 -> 52;
         case 5 -> 4;
         case 6 -> 29;
         case 7 -> 32;
         case 8 -> 16;
         case 9 -> 45;
         case 10 -> 0;
         case 11 -> 63;
         case 12 -> 22;
         case 13 -> 8;
         case 14 -> 56;
         case 15 -> 54;
         case 16 -> 11;
         case 17 -> 12;
         case 18 -> 33;
         case 19 -> 10;
         case 20 -> 26;
         case 21 -> 46;
         case 22 -> 25;
         case 23 -> 36;
         case 24 -> 17;
         case 25 -> 9;
         case 26 -> 50;
         case 27 -> 21;
         case 28 -> 20;
         case 29 -> 58;
         case 30 -> 30;
         case 31 -> 15;
         case 32 -> 38;
         case 33 -> 61;
         case 34 -> 27;
         case 35 -> 49;
         case 36 -> 43;
         case 37 -> 39;
         case 38 -> 47;
         case 39 -> 31;
         case 40 -> 28;
         case 41 -> 48;
         case 42 -> 41;
         case 43 -> 62;
         case 44 -> 1;
         case 45 -> 18;
         case 46 -> 6;
         case 47 -> 24;
         case 48 -> 2;
         case 49 -> 7;
         case 50 -> 13;
         case 51 -> 3;
         case 52 -> 55;
         case 53 -> 53;
         case 54 -> 14;
         case 55 -> 42;
         case 56 -> 5;
         case 57 -> 57;
         case 58 -> 19;
         case 59 -> 34;
         case 60 -> 40;
         case 61 -> 35;
         case 62 -> 37;
         default -> 60;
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

   private static void a() {
      g[0] = "V;W&\u0003";
      g[1] = "\u0016`\u0001~)d\u001do\u00101U}\u0012u\u001erbM\u0004b\u0012osa\u0013o";
      g[2] = "W7&M";
      g[3] = "\u0006wK<{bf";
      g[4] = "<Lf\u0015\u001fx7CwZ~v<Hs\u0000";
      g[5] = "+] 3[y.^bvd\u0010\u0012\u00053+_|{Z>1\u001bB";
      g[6] = "\u0015,\u0017\u000f|5\u000b)\u0006ho\t\u000fzB\u0001xhA)\u001chxfN|\u0003\t65\u0010\u0015";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, CPQ.class.getClassLoader());
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            g[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  g[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(330604200392787L, 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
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
            g[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(330604200392787L, 0L);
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
                  g[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(330604200392787L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 197 && var8 != 'i' && var8 != 'K' && var8 != 214) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'W') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'Y') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 197) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'i') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'K') {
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
         throw new RuntimeException("a/CPQ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
