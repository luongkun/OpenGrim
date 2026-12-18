package a;

import com.mojang.blaze3d.buffers.GpuBufferSlice.MappedView;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class xE {
   private static final int q;
   private static final int L;
   private static final pg[] h;
   private static int l;
   private static long W;
   private static int Y;
   private static boolean k;
   private static final long a = odd.zr(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long e;
   private static final Object[] f = new Object[14];
   private static final String[] g = new String[14];

   public static void L() {
      long var0 = a ^ 36659795916121L;
      long var2 = var0 ^ 22264294950124L;
      String var4 = b<"k">(-8186576415550377763L, var0);

      byte var10000;
      label22: {
         try {
            var10000 = k;
            if (var4 == null) {
               break label22;
            }

            if (k) {
               return;
            }
         } catch (IllegalStateException var5) {
            throw b<"k">(var5, -8186971932109171595L, var0);
         }

         T(new Object[]{var2});
         l = (l + 1) % h.length;
         h[l].Q();
         W = e;
         var10000 = 0;
      }

      Y = var10000;
   }

   public static Gg N(ByteBuffer param0, int param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/xE.a J
      // 003: ldc2_w 11455104626189
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 13848949977807
      // 00d: lxor
      // 00e: lstore 5
      // 010: pop2
      // 011: ldc2_w 6140476824031505289
      // 014: lload 3
      // 015: invokedynamic k (JJ)Ljava/lang/String; bsm=a/xE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: astore 7
      // 01c: getstatic a/xE.k Z
      // 01f: aload 7
      // 021: ifnull 048
      // 024: ifeq 047
      // 027: goto 034
      // 02a: ldc2_w 6140134019605974817
      // 02d: lload 3
      // 02e: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/xE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: athrow
      // 034: new java/lang/IllegalStateException
      // 037: dup
      // 038: aconst_null
      // 039: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 03c: athrow
      // 03d: ldc2_w 6140134019605974817
      // 040: lload 3
      // 041: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/xE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: athrow
      // 047: iload 1
      // 048: ifgt 05e
      // 04b: new java/lang/IllegalArgumentException
      // 04e: dup
      // 04f: aconst_null
      // 050: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 053: athrow
      // 054: ldc2_w 6140134019605974817
      // 057: lload 3
      // 058: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/xE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: athrow
      // 05e: aload 0
      // 05f: invokevirtual java/nio/ByteBuffer.duplicate ()Ljava/nio/ByteBuffer;
      // 062: astore 8
      // 064: aload 8
      // 066: invokevirtual java/nio/ByteBuffer.remaining ()I
      // 069: istore 9
      // 06b: iload 9
      // 06d: aload 7
      // 06f: ifnull 0ab
      // 072: ifgt 095
      // 075: goto 082
      // 078: ldc2_w 6140134019605974817
      // 07b: lload 3
      // 07c: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/xE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: athrow
      // 082: new java/lang/IllegalArgumentException
      // 085: dup
      // 086: aconst_null
      // 087: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 08a: athrow
      // 08b: ldc2_w 6140134019605974817
      // 08e: lload 3
      // 08f: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/xE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: athrow
      // 095: iload 9
      // 097: iload 1
      // 098: aload 7
      // 09a: ifnull 0c4
      // 09d: irem
      // 09e: goto 0ab
      // 0a1: ldc2_w 6140134019605974817
      // 0a4: lload 3
      // 0a5: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/xE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: athrow
      // 0ab: ifeq 0c1
      // 0ae: new java/lang/IllegalArgumentException
      // 0b1: dup
      // 0b2: aconst_null
      // 0b3: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 0b6: athrow
      // 0b7: ldc2_w 6140134019605974817
      // 0ba: lload 3
      // 0bb: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/xE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: athrow
      // 0c1: iload 9
      // 0c3: iload 1
      // 0c4: aload 2
      // 0c5: lload 5
      // 0c7: bipush 4
      // 0c8: anewarray 4
      // 0cb: dup_x2
      // 0cc: dup_x2
      // 0cd: pop
      // 0ce: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d1: bipush 3
      // 0d2: swap
      // 0d3: aastore
      // 0d4: dup_x1
      // 0d5: swap
      // 0d6: bipush 2
      // 0d7: swap
      // 0d8: aastore
      // 0d9: dup_x1
      // 0da: swap
      // 0db: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0de: bipush 1
      // 0df: swap
      // 0e0: aastore
      // 0e1: dup_x1
      // 0e2: swap
      // 0e3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e6: bipush 0
      // 0e7: swap
      // 0e8: aastore
      // 0e9: invokestatic a/xE.z ([Ljava/lang/Object;)La/Gg;
      // 0ec: astore 10
      // 0ee: aload 10
      // 0f0: invokevirtual a/Gg.K ()Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
      // 0f3: bipush 0
      // 0f4: bipush 1
      // 0f5: invokevirtual com/mojang/blaze3d/buffers/GpuBufferSlice.map (ZZ)Lcom/mojang/blaze3d/buffers/GpuBufferSlice$MappedView;
      // 0f8: astore 11
      // 0fa: aload 11
      // 0fc: invokevirtual com/mojang/blaze3d/buffers/GpuBufferSlice$MappedView.data ()Ljava/nio/ByteBuffer;
      // 0ff: aload 8
      // 101: invokevirtual java/nio/ByteBuffer.put (Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;
      // 104: pop
      // 105: aload 7
      // 107: ifnull 121
      // 10a: aload 11
      // 10c: ifnull 151
      // 10f: aload 11
      // 111: invokevirtual com/mojang/blaze3d/buffers/GpuBufferSlice$MappedView.close ()V
      // 114: goto 121
      // 117: ldc2_w 6140134019605974817
      // 11a: lload 3
      // 11b: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/xE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: athrow
      // 121: goto 151
      // 124: astore 12
      // 126: aload 7
      // 128: ifnull 142
      // 12b: aload 11
      // 12d: ifnull 14e
      // 130: goto 13d
      // 133: ldc2_w 6140134019605974817
      // 136: lload 3
      // 137: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/xE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: athrow
      // 13d: aload 11
      // 13f: invokevirtual com/mojang/blaze3d/buffers/GpuBufferSlice$MappedView.close ()V
      // 142: goto 14e
      // 145: astore 13
      // 147: aload 12
      // 149: aload 13
      // 14b: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 14e: aload 12
      // 150: athrow
      // 151: aload 10
      // 153: aload 7
      // 155: ifnonnull 189
      // 158: ldc2_w 6140222077808641267
      // 15b: lload 3
      // 15c: invokedynamic k (JJ)Z bsm=a/xE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: ifeq 17f
      // 164: goto 171
      // 167: ldc2_w 6140134019605974817
      // 16a: lload 3
      // 16b: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/xE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: athrow
      // 171: bipush 0
      // 172: goto 180
      // 175: ldc2_w 6140134019605974817
      // 178: lload 3
      // 179: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/xE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: athrow
      // 17f: bipush 1
      // 180: ldc2_w 6140364850653820977
      // 183: lload 3
      // 184: invokedynamic k (ZJJ)V bsm=a/xE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: areturn
      // try (77 -> 83): 83 java/lang/Throwable
      // try (67 -> 72): 73 java/lang/Throwable
      // try (52 -> 63): 63 java/lang/Throwable
      // try (49 -> 53): 54 java/lang/Throwable
      // try (33 -> 39): 39 java/lang/Throwable
      // try (17 -> 28): 28 java/lang/Throwable
      // try (14 -> 18): 19 java/lang/Throwable
      // try (125 -> 132): 142 java/lang/Throwable
      // try (143 -> 147): 148 java/lang/Throwable
      // try (132 -> 136): 137 java/lang/Throwable
      // try (152 -> 154): 155 java/lang/Throwable
      // try (161 -> 168): 169 java/lang/Throwable
      // try (164 -> 175): 175 java/lang/Throwable
   }

   public static Gg V(int var0, int var1, String var2, Consumer<ByteBuffer> var3) {
      long var4 = a ^ 57010215394441L;
      long var6 = var4 ^ 58458085539915L;
      String var10000 = b<"k">(7472424585526810893L, var4);
      Object[] var10006 = new Object[]{null, null, var2, var6};
      var10006[1] = var1;
      var10006[0] = var0;
      Gg var9 = z(var10006);
      String var8 = var10000;
      MappedView var10 = var9.K().map(false, true);

      try {
         ByteBuffer var11 = var10.data().order(ByteOrder.nativeOrder());
         int var12 = var11.position();

         try {
            var3.accept(var11);
            if (var11.position() - var12 != var0) {
               throw new IllegalStateException((String)null);
            }
         } catch (Throwable var15) {
            throw b<"k">(var15, 7472064320985496997L, var4);
         }
      } catch (Throwable var17) {
         try {
            if (var8 == null || var10 == null) {
               throw var17;
            }
         } catch (Throwable var16) {
            throw b<"k">(var16, 7472064320985496997L, var4);
         }

         try {
            var10.close();
         } catch (Throwable var13) {
            var17.addSuppressed(var13);
         }

         throw var17;
      }

      label60: {
         label59: {
            try {
               var19 = var10;
               if (var8 == null) {
                  break label59;
               }

               if (var10 == null) {
                  break label60;
               }
            } catch (Throwable var18) {
               throw b<"k">(var18, 7472064320985496997L, var4);
            }

            var19 = var10;
         }

         var19.close();
      }

      try {
         if (b<"k">(7472319532758128275L, var4)) {
            b<"k">("tGZPR", 7472215888375073785L, var4);
         }

         return var9;
      } catch (Throwable var14) {
         throw b<"k">(var14, 7472064320985496997L, var4);
      }
   }

   public static j_ B() {
      long var0 = a ^ 35231858959528L;
      int var3 = 0;
      long var4 = 0L;
      pg[] var6 = h;
      String var10000 = b<"k">(6886691314137276716L, var0);
      int var7 = var6.length;
      String var2 = var10000;
      int var8 = 0;

      while (var8 < var7) {
         pg var9 = var6[var8];
         var3 += var9.N();
         var4 += var9.H();
         var8++;
         if (var2 == null) {
            break;
         }
      }

      return new j_(W, Y, h[l].o(), var3, var4);
   }

   public static void q() {
      long var0 = a ^ 13940852365480L;
      String var2 = b<"k">(-2048471640138441428L, var0);

      try {
         if (k) {
            return;
         }
      } catch (IllegalStateException var8) {
         throw b<"k">(var8, -2048252048660792956L, var0);
      }

      pg[] var3 = h;
      int var4 = var3.length;
      int var5 = 0;

      while (true) {
         if (var5 < var4) {
            pg var6 = var3[var5];

            try {
               var6.f();
               if (var2 == null) {
                  break;
               }

               var5++;
               if (var2 != null) {
                  continue;
               }
            } catch (IllegalStateException var7) {
               throw b<"k">(var7, -2048252048660792956L, var0);
            }
         }

         k = (boolean)a<"x">(31091, 7142163290061931315L ^ var0);
         break;
      }
   }

   private static void T(Object[] param0) {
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
      // 0c: getstatic a/xE.a J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: ldc2_w -5641290908163944696
      // 15: lload 1
      // 16: invokedynamic k (JJ)Ljava/lang/String; bsm=a/xE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: getstatic a/xE.h [La/pg;
      // 1e: getstatic a/xE.l I
      // 21: aaload
      // 22: astore 4
      // 24: astore 3
      // 25: aload 4
      // 27: aload 3
      // 28: ifnull 4d
      // 2b: invokevirtual a/pg.F ()Z
      // 2e: ifeq 59
      // 31: goto 3e
      // 34: ldc2_w -5640930373040723040
      // 37: lload 1
      // 38: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/xE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: aload 4
      // 40: goto 4d
      // 43: ldc2_w -5640930373040723040
      // 46: lload 1
      // 47: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/xE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 50: invokevirtual com/mojang/blaze3d/systems/GpuDevice.createCommandEncoder ()Lcom/mojang/blaze3d/systems/CommandEncoder;
      // 53: invokevirtual com/mojang/blaze3d/systems/CommandEncoder.createFence ()Lcom/mojang/blaze3d/buffers/GpuFence;
      // 56: invokevirtual a/pg.o (Lcom/mojang/blaze3d/buffers/GpuFence;)V
      // 59: return
      // try (20 -> 25): 26 java/lang/IllegalStateException
      // try (23 -> 31): 32 java/lang/IllegalStateException
   }

   private static long t(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 6
      // 0c: dup
      // 0d: bipush 3
      // 0e: aaload
      // 0f: checkcast java/lang/Integer
      // 12: invokevirtual java/lang/Integer.intValue ()I
      // 15: istore 3
      // 16: dup
      // 17: bipush 1
      // 18: aaload
      // 19: checkcast java/lang/Long
      // 1c: invokevirtual java/lang/Long.longValue ()J
      // 1f: lstore 1
      // 20: dup
      // 21: bipush 0
      // 22: aaload
      // 23: checkcast java/lang/Integer
      // 26: invokevirtual java/lang/Integer.intValue ()I
      // 29: istore 5
      // 2b: dup
      // 2c: bipush 4
      // 2d: aaload
      // 2e: checkcast java/lang/Integer
      // 31: invokevirtual java/lang/Integer.intValue ()I
      // 34: istore 4
      // 36: pop
      // 37: iload 5
      // 39: i2l
      // 3a: bipush 32
      // 3c: lshl
      // 3d: iload 6
      // 3f: i2l
      // 40: bipush 48
      // 42: lshl
      // 43: bipush 32
      // 45: lushr
      // 46: lor
      // 47: iload 4
      // 49: i2l
      // 4a: bipush 48
      // 4c: lshl
      // 4d: bipush 48
      // 4f: lushr
      // 50: lor
      // 51: getstatic a/xE.a J
      // 54: lxor
      // 55: lstore 7
      // 57: ldc2_w 34082010203356871
      // 5a: lload 7
      // 5c: invokedynamic k (JJ)Ljava/lang/String; bsm=a/xE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: lload 1
      // 62: iload 3
      // 63: i2l
      // 64: lrem
      // 65: lstore 10
      // 67: astore 9
      // 69: lload 10
      // 6b: aload 9
      // 6d: ifnull 9b
      // 70: lconst_0
      // 71: iload 6
      // 73: iflt 9a
      // 76: lcmp
      // 77: ifne 97
      // 7a: goto 88
      // 7d: ldc2_w 33896916977425007
      // 80: lload 7
      // 82: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/xE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: athrow
      // 88: lload 1
      // 89: goto 9e
      // 8c: ldc2_w 33896916977425007
      // 8f: lload 7
      // 91: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/xE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: athrow
      // 97: lload 1
      // 98: iload 3
      // 99: i2l
      // 9a: ladd
      // 9b: lload 10
      // 9d: lsub
      // 9e: lreturn
      // try (62 -> 70): 71 java/lang/IllegalStateException
      // try (65 -> 77): 77 java/lang/IllegalStateException
   }

   static int M(Object[] var0) {
      return Math.multiplyExact((Integer)var0[0], 4);
   }

   static long T(Object[] var0) {
      int var1 = (Integer)var0[2];
      long var2 = (Long)var0[0];
      long var4 = (Long)var0[1];
      var4 = a ^ var4;
      long var10001 = var4 ^ 98428456407426L;
      int var6 = (int)((var4 ^ 98428456407426L) >>> 32);
      int var7 = (int)((var4 ^ 98428456407426L) << 32 >>> 48);
      int var8 = (int)(var10001 << 48 >>> 48);
      int var10002 = M(new Object[]{var1});
      char var10004 = (char)var7;
      Object[] var10006 = new Object[]{null, null, null, null, Integer.valueOf((short)var8)};
      var10006[3] = var10002;
      var10006[2] = Integer.valueOf(var10004);
      var10006[1] = var2;
      var10006[0] = var6;
      return t(var10006);
   }

   private static Gg z(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 3
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 1
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 3
      // 15: dup
      // 16: bipush 1
      // 17: aaload
      // 18: checkcast java/lang/Integer
      // 1b: invokevirtual java/lang/Integer.intValue ()I
      // 1e: istore 5
      // 20: pop
      // 21: getstatic a/xE.a J
      // 24: lload 1
      // 25: lxor
      // 26: lstore 1
      // 27: ldc2_w 6683667671651230335
      // 2a: lload 1
      // 2b: invokedynamic k (JJ)Ljava/lang/String; bsm=a/xE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: astore 6
      // 32: getstatic a/xE.k Z
      // 35: aload 6
      // 37: ifnull 5e
      // 3a: ifeq 5d
      // 3d: goto 4a
      // 40: ldc2_w 6683430002656397015
      // 43: lload 1
      // 44: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/xE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: new java/lang/IllegalStateException
      // 4d: dup
      // 4e: aconst_null
      // 4f: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 52: athrow
      // 53: ldc2_w 6683430002656397015
      // 56: lload 1
      // 57: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/xE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: iload 3
      // 5e: aload 6
      // 60: lconst_1
      // 61: lload 1
      // 62: lcmp
      // 63: ifge 7d
      // 66: ifnull 7b
      // 69: ifle a4
      // 6c: goto 79
      // 6f: ldc2_w 6683430002656397015
      // 72: lload 1
      // 73: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/xE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: iload 5
      // 7b: aload 6
      // 7d: ifnull a1
      // 80: ifle a4
      // 83: goto 90
      // 86: ldc2_w 6683430002656397015
      // 89: lload 1
      // 8a: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/xE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: athrow
      // 90: iload 3
      // 91: iload 5
      // 93: irem
      // 94: goto a1
      // 97: ldc2_w 6683430002656397015
      // 9a: lload 1
      // 9b: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/xE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0: athrow
      // a1: ifeq b7
      // a4: new java/lang/IllegalArgumentException
      // a7: dup
      // a8: aconst_null
      // a9: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // ac: athrow
      // ad: ldc2_w 6683430002656397015
      // b0: lload 1
      // b1: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/xE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b6: athrow
      // b7: getstatic a/xE.h [La/pg;
      // ba: getstatic a/xE.l I
      // bd: aaload
      // be: iload 3
      // bf: iload 5
      // c1: aload 0
      // c2: bipush 2
      // c3: aaload
      // c4: checkcast java/lang/String
      // c7: invokevirtual a/pg.H (IILjava/lang/String;)La/Gg;
      // ca: astore 7
      // cc: getstatic a/xE.W J
      // cf: iload 3
      // d0: i2l
      // d1: ladd
      // d2: putstatic a/xE.W J
      // d5: getstatic a/xE.Y I
      // d8: bipush 1
      // d9: iadd
      // da: putstatic a/xE.Y I
      // dd: aload 7
      // df: areturn
      // try (28 -> 32): 33 java/lang/IllegalStateException
      // try (31 -> 42): 42 java/lang/IllegalStateException
      // try (47 -> 54): 55 java/lang/IllegalStateException
      // try (60 -> 63): 64 java/lang/IllegalStateException
      // try (62 -> 71): 72 java/lang/IllegalStateException
      // try (76 -> 82): 82 java/lang/IllegalStateException
   }

   static {
      a();
      long var5 = a ^ 58090685065074L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var13 = new long[3];
      int var10 = 0;
      String var11 = "ô\u0014uR$ñ\u0001\u0003mÊ2\u0000ê\u000e/;ÝL¥ d&kà";
      int var12 = "ô\u0014uR$ñ\u0001\u0003mÊ2\u0000ê\u000e/;ÝL¥ d&kà".length();
      byte var9 = 0;

      do {
         int var10001 = var9;
         var9 += 8;
         byte[] var14 = var11.substring(var10001, var9).getBytes("ISO-8859-1");
         var10001 = var10++;
         long var15 = (var14[0] & 255L) << 56
            | (var14[1] & 255L) << 48
            | (var14[2] & 255L) << 40
            | (var14[3] & 255L) << 32
            | (var14[4] & 255L) << 24
            | (var14[5] & 255L) << 16
            | (var14[6] & 255L) << 8
            | var14[7] & 255L;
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
         long var10004 = (var17[0] & 255L) << 56
            | (var17[1] & 255L) << 48
            | (var17[2] & 255L) << 40
            | (var17[3] & 255L) << 32
            | (var17[4] & 255L) << 24
            | (var17[5] & 255L) << 16
            | (var17[6] & 255L) << 8
            | var17[7] & 255L;
         byte var25 = -1;
         var13[var10001] = var10004;
      } while (var9 < var12);

      b = var13;
      c = new ConcurrentHashMap();
      q = a<"x">(5537, var5 ^ 3279110902597193784L);
      L = a<"x">(4475, var5 ^ 7145313139900519648L);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 5179222468451376460L;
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
      long var24 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      byte var22 = -1;
      e = var24;
      h = new pg[3];
      int var18 = 0;

      try {
         while (var18 < h.length) {
            h[var18] = new pg();
            var18++;
         }
      } catch (IllegalStateException var19) {
         throw a(var19);
      }
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 6608;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = c.get(var14);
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
      long var5 = b[var3];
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
      Object[] var9 = (Object[])d.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/xE", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = c.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/xE" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 61;
         case 1 -> 39;
         case 2 -> 45;
         case 3 -> 32;
         case 4 -> 55;
         case 5 -> 41;
         case 6 -> 62;
         case 7 -> 15;
         case 8 -> 16;
         case 9 -> 51;
         case 10 -> 35;
         case 11 -> 27;
         case 12 -> 56;
         case 13 -> 48;
         case 14 -> 29;
         case 15 -> 36;
         case 16 -> 23;
         case 17 -> 31;
         case 18 -> 7;
         case 19 -> 4;
         case 20 -> 44;
         case 21 -> 25;
         case 22 -> 0;
         case 23 -> 3;
         case 24 -> 20;
         case 25 -> 43;
         case 26 -> 60;
         case 27 -> 33;
         case 28 -> 8;
         case 29 -> 18;
         case 30 -> 24;
         case 31 -> 54;
         case 32 -> 9;
         case 33 -> 26;
         case 34 -> 22;
         case 35 -> 34;
         case 36 -> 46;
         case 37 -> 12;
         case 38 -> 53;
         case 39 -> 40;
         case 40 -> 59;
         case 41 -> 28;
         case 42 -> 1;
         case 43 -> 63;
         case 44 -> 49;
         case 45 -> 57;
         case 46 -> 17;
         case 47 -> 13;
         case 48 -> 21;
         case 49 -> 11;
         case 50 -> 30;
         case 51 -> 58;
         case 52 -> 10;
         case 53 -> 2;
         case 54 -> 47;
         case 55 -> 50;
         case 56 -> 5;
         case 57 -> 52;
         case 58 -> 38;
         case 59 -> 19;
         case 60 -> 6;
         case 61 -> 14;
         case 62 -> 37;
         default -> 42;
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
      f[0] = "RZ\u0000d";
      f[1] = "Q\u001eH@wCZ\u0011Y\u000f\rGI\u0010I@;C^";
      f[2] = "zf![";
      f[3] = "sn\u007fenIxan*\u0013Qkfgc";
      f[4] = "U1e2";
      f[5] = boolean.class;
      g[5] = "java/lang/Boolean";
      f[6] = void.class;
      g[6] = "java/lang/Void";
      f[7] = "?s6l}\u000f4|'#\u001c\u0001?w#y";
      f[8] = "\u0004{F\u0001\u0014ZV:\u000e\u001cta?}\u0013\f\u0011\u0014Yy\u0013\u0015\u0019(";
      f[9] = ")z[\u007f\"\u001f!2\t\u0019zt1<\u0007w*Mw:H\u0019h\nt,\u0000 .\f;B";
      f[10] = "#$jD9\u0006qe\"YY\f\u0018\"?I<H~&?P4t$(kA5Dz$,RY";
      f[11] = "IX]/\u0007A\u0011\\\u0019`:Lp\u0007\u001agQ\u0012@_\u0018%T+L\f[&V\u001b\u0012\u0000\u001c5:";
      f[12] = "\b#\u001a}W@P'^2j`1|]5\u0001\u0013\u0001$_w\u0004*";
      f[13] = "Q8\u000f\u00076e\u0003yG\u001aVwj>Z\n3+\f:Z\u0013;\u0017";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, xE.class.getClassLoader());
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
            var12 = b(517566246415077L, 0L);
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
            var23 = b(517566246415077L, 0L);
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
            var23 = b(517566246415077L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'c' && var8 != 'I' && var8 != 163 && var8 != 'p') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'e') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'k') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'c') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'I') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 163) {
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
         throw new RuntimeException("a/xE" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
