package a;

import com.mojang.blaze3d.systems.GpuSurface;
import com.mojang.blaze3d.systems.SurfaceException;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentMap;
import native.Loader;

public class y9 extends yn {
   private GpuSurface z;
   private boolean e;
   private static long b;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map f;
   private static Object[] g;
   private static String[] h;

   @Override
   public native int z();

   @Override
   public native boolean i();

   @Override
   public native long R(long var1);

   @Override
   public native void d();

   @Override
   public boolean A() {
      return true;
   }

   @Override
   public boolean n(GpuSurface param1, GpuTextureView param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/y9.b J
      // 03: ldc2_w 9471225386610
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -320291509668759334
      // 0b: lload 3
      // 0c: invokedynamic á (JJ)[I bsm=a/y9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: aload 0
      // 14: getfield a/y9.e Z
      // 17: aload 5
      // 19: ifnonnull 5c
      // 1c: ifne 3c
      // 1f: goto 2c
      // 22: ldc2_w -321868410721436497
      // 25: lload 3
      // 26: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/y9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: aload 1
      // 2d: invokevirtual com/mojang/blaze3d/systems/GpuSurface.present ()V
      // 30: bipush 0
      // 31: ireturn
      // 32: ldc2_w -321868410721436497
      // 35: lload 3
      // 36: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/y9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: aload 1
      // 3d: aload 5
      // 3f: ifnonnull 94
      // 42: aload 0
      // 43: getfield a/y9.z Lcom/mojang/blaze3d/systems/GpuSurface;
      // 46: ldc2_w -321781915124644918
      // 49: lload 3
      // 4a: invokedynamic á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/y9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: goto 5c
      // 52: ldc2_w -321868410721436497
      // 55: lload 3
      // 56: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/y9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: ifeq 7f
      // 5f: aload 1
      // 60: aload 0
      // 61: getfield a/y9.z Lcom/mojang/blaze3d/systems/GpuSurface;
      // 64: ldc2_w -321802154793706976
      // 67: lload 3
      // 68: invokedynamic á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/y9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: aload 5
      // 6f: ifnull 97
      // 72: goto 7f
      // 75: ldc2_w -321868410721436497
      // 78: lload 3
      // 79: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/y9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: athrow
      // 7f: aload 1
      // 80: invokevirtual com/mojang/blaze3d/systems/GpuSurface.present ()V
      // 83: aload 0
      // 84: getfield a/y9.z Lcom/mojang/blaze3d/systems/GpuSurface;
      // 87: goto 94
      // 8a: ldc2_w -321868410721436497
      // 8d: lload 3
      // 8e: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/y9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: athrow
      // 94: invokevirtual com/mojang/blaze3d/systems/GpuSurface.present ()V
      // 97: bipush 1
      // 98: istore 6
      // 9a: aload 0
      // 9b: sipush 6657
      // 9e: ldc2_w 6129613194060714517
      // a1: lload 3
      // a2: lxor
      // a3: invokedynamic j (IJ)I bsm=a/y9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: putfield a/y9.e Z
      // ab: iload 6
      // ad: ireturn
      // ae: astore 7
      // b0: aload 0
      // b1: sipush 6657
      // b4: ldc2_w 6129613194060714517
      // b7: lload 3
      // b8: lxor
      // b9: invokedynamic j (IJ)I bsm=a/y9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: putfield a/y9.e Z
      // c1: aload 7
      // c3: athrow
      // try (40 -> 57): 58 java/lang/IllegalStateException
      // try (39 -> 48): 49 java/lang/IllegalStateException
      // try (26 -> 34): 35 java/lang/IllegalStateException
      // try (12 -> 22): 22 java/lang/IllegalStateException
      // try (8 -> 13): 14 java/lang/IllegalStateException
      // try (26 -> 65): 74 null
      // try (74 -> 75): 74 null
   }

   @Override
   public native void C();

   @Override
   public boolean J(GpuTextureView param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/y9.b J
      // 03: ldc2_w 135349111283468
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 44986097312566
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w 8282237456953782692
      // 14: lload 2
      // 15: invokedynamic á (JJ)[I bsm=a/y9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: aload 0
      // 1b: ldc2_w 8282542119331305690
      // 1e: lload 2
      // 1f: invokedynamic ß (Ljava/lang/Object;JJ)[I bsm=a/y9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: astore 7
      // 26: astore 6
      // 28: aload 7
      // 2a: bipush 0
      // 2b: iaload
      // 2c: aload 6
      // 2e: ifnonnull 68
      // 31: ifle 67
      // 34: goto 41
      // 37: ldc2_w 8283823848641787345
      // 3a: lload 2
      // 3b: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/y9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: aload 7
      // 43: bipush 1
      // 44: iaload
      // 45: aload 6
      // 47: ifnonnull a2
      // 4a: goto 57
      // 4d: ldc2_w 8283823848641787345
      // 50: lload 2
      // 51: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/y9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: ifgt 69
      // 5a: goto 67
      // 5d: ldc2_w 8283823848641787345
      // 60: lload 2
      // 61: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/y9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: bipush 0
      // 68: ireturn
      // 69: aload 0
      // 6a: aload 0
      // 6b: aload 7
      // 6d: bipush 0
      // 6e: iaload
      // 6f: aload 7
      // 71: bipush 1
      // 72: iaload
      // 73: lload 4
      // 75: bipush 3
      // 76: anewarray 117
      // 79: dup_x2
      // 7a: dup_x2
      // 7b: pop
      // 7c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7f: bipush 2
      // 80: swap
      // 81: aastore
      // 82: dup_x1
      // 83: swap
      // 84: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 87: bipush 1
      // 88: swap
      // 89: aastore
      // 8a: dup_x1
      // 8b: swap
      // 8c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 8f: bipush 0
      // 90: swap
      // 91: aastore
      // 92: ldc2_w 8282497653853585961
      // 95: lload 2
      // 96: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/y9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: putfield a/y9.e Z
      // 9e: aload 0
      // 9f: getfield a/y9.e Z
      // a2: aload 6
      // a4: ifnonnull b8
      // a7: ifne b9
      // aa: goto b7
      // ad: ldc2_w 8283823848641787345
      // b0: lload 2
      // b1: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/y9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b6: athrow
      // b7: bipush 1
      // b8: ireturn
      // b9: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // bc: invokevirtual com/mojang/blaze3d/systems/GpuDevice.createCommandEncoder ()Lcom/mojang/blaze3d/systems/CommandEncoder;
      // bf: astore 8
      // c1: aload 0
      // c2: getfield a/y9.z Lcom/mojang/blaze3d/systems/GpuSurface;
      // c5: aload 8
      // c7: aload 1
      // c8: invokevirtual com/mojang/blaze3d/systems/GpuSurface.blitFromTexture (Lcom/mojang/blaze3d/systems/CommandEncoder;Lcom/mojang/blaze3d/textures/GpuTextureView;)V
      // cb: bipush 1
      // cc: ireturn
      // try (19 -> 25): 26 java/lang/IllegalStateException
      // try (24 -> 35): 36 java/lang/IllegalStateException
      // try (30 -> 41): 42 java/lang/IllegalStateException
      // try (84 -> 87): 88 java/lang/IllegalStateException
   }

   private boolean g(Object[] var1) {
      int var4 = (Integer)var1[0];
      int var5 = (Integer)var1[1];
      long var2 = (Long)var1[2];
      var2 = b ^ var2;
      long var6 = var2 ^ 7589944533252L;

      try {
         Object[] var10005 = new Object[]{null, null, var6};
         var10005[1] = var5;
         var10005[0] = var4;
         b<"ß">(this, var10005, 8951303442704324272L, var2);

         try {
            return b<"á">(this.z, 8952819125582159949L, var2);
         } catch (SurfaceException var9) {
            var10005 = new Object[]{null, null, var6};
            var10005[1] = var5;
            var10005[0] = var4;
            b<"ß">(this, var10005, 8951303442704324272L, var2);
            return b<"á">(this.z, 8952819125582159949L, var2);
         }
      } catch (SurfaceException var10) {
         throw new IllegalStateException(var10);
      }
   }

   private void Y(Object[] param1) throws SurfaceException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 3
      // 0b: pop
      // 0c: getstatic a/y9.b J
      // 0f: lload 3
      // 10: lxor
      // 11: lstore 3
      // 12: ldc2_w 8125132651146326934
      // 15: lload 3
      // 16: invokedynamic á (JJ)[I bsm=a/y9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: new com/mojang/blaze3d/systems/GpuSurface$Configuration
      // 1e: dup
      // 1f: aload 1
      // 20: bipush 0
      // 21: aaload
      // 22: checkcast java/lang/Integer
      // 25: invokevirtual java/lang/Integer.intValue ()I
      // 28: aload 1
      // 29: bipush 1
      // 2a: aaload
      // 2b: checkcast java/lang/Integer
      // 2e: invokevirtual java/lang/Integer.intValue ()I
      // 31: aload 0
      // 32: getfield a/y9.z Lcom/mojang/blaze3d/systems/GpuSurface;
      // 35: invokevirtual com/mojang/blaze3d/systems/GpuSurface.supportedPresentModes ()Ljava/util/Collection;
      // 38: bipush 0
      // 39: invokestatic com/mojang/blaze3d/systems/GpuSurface$PresentMode.getSupportedVsyncMode (Ljava/util/Collection;Z)Lcom/mojang/blaze3d/systems/GpuSurface$PresentMode;
      // 3c: invokespecial com/mojang/blaze3d/systems/GpuSurface$Configuration.<init> (IILcom/mojang/blaze3d/systems/GpuSurface$PresentMode;)V
      // 3f: astore 7
      // 41: astore 6
      // 43: aload 0
      // 44: aload 6
      // 46: ifnonnull a8
      // 49: getfield a/y9.z Lcom/mojang/blaze3d/systems/GpuSurface;
      // 4c: invokevirtual com/mojang/blaze3d/systems/GpuSurface.isSuboptimal ()Z
      // 4f: ifne 9a
      // 52: goto 5f
      // 55: ldc2_w 8125659122450888675
      // 58: lload 3
      // 59: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/y9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: aload 0
      // 60: aload 6
      // 62: ifnonnull a8
      // 65: goto 72
      // 68: ldc2_w 8125659122450888675
      // 6b: lload 3
      // 6c: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/y9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: athrow
      // 72: getfield a/y9.z Lcom/mojang/blaze3d/systems/GpuSurface;
      // 75: invokevirtual com/mojang/blaze3d/systems/GpuSurface.currentConfiguration ()Ljava/util/Optional;
      // 78: aload 7
      // 7a: dup
      // 7b: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 7e: pop
      // 7f: invokedynamic test (Lcom/mojang/blaze3d/systems/GpuSurface$Configuration;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, com/mojang/blaze3d/systems/GpuSurface$Configuration.equals (Ljava/lang/Object;)Z, (Lcom/mojang/blaze3d/systems/GpuSurface$Configuration;)Z ]
      // 84: invokevirtual java/util/Optional.filter (Ljava/util/function/Predicate;)Ljava/util/Optional;
      // 87: invokevirtual java/util/Optional.isEmpty ()Z
      // 8a: ifeq b0
      // 8d: goto 9a
      // 90: ldc2_w 8125659122450888675
      // 93: lload 3
      // 94: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/y9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: athrow
      // 9a: aload 0
      // 9b: goto a8
      // 9e: ldc2_w 8125659122450888675
      // a1: lload 3
      // a2: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/y9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: athrow
      // a8: getfield a/y9.z Lcom/mojang/blaze3d/systems/GpuSurface;
      // ab: aload 7
      // ad: invokevirtual com/mojang/blaze3d/systems/GpuSurface.configure (Lcom/mojang/blaze3d/systems/GpuSurface$Configuration;)V
      // b0: return
      // try (35 -> 41): 42 com/mojang/blaze3d/systems/SurfaceException
      // try (38 -> 49): 50 com/mojang/blaze3d/systems/SurfaceException
      // try (46 -> 64): 65 com/mojang/blaze3d/systems/SurfaceException
      // try (54 -> 70): 71 com/mojang/blaze3d/systems/SurfaceException
   }

   static {
      Loader.initClass(y9.class);
      _aa3ff89afca836ddf9d3fc1c89f84ad1();
   }

   private static native Exception a(Exception var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int e(long var0, long var2);

   private static native void b();

   private static native Class f(long var0, long var2);

   private static native Field c(Class var0, String var1, Class var2);

   private static native Field d(Class var0, String var1, Class var2);

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            g[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(798629717294581L, 0L);
         }
      }
   }

   private static native Method c(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method h(long var0, long var2);

   private static native MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _aa3ff89afca836ddf9d3fc1c89f84ad1();
}
