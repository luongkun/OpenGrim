package a;

import com.mojang.blaze3d.platform.NativeImage;
import java.io.IOException;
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
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Supplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.renderer.texture.AbstractTexture;
import org.jspecify.annotations.Nullable;

public class AA implements HD {
   public static final AA w;
   private final AtomicLong Q = new AtomicLong();
   private final Map<String, Supplier<AbstractTexture>> y = new ConcurrentHashMap<>();
   private final Map<String, AbstractTexture> a = new HashMap<>();
   private static final long b = odd.Wo(MethodHandles.lookup().lookupClass());
   private static final String c;
   private static final Object[] d = new Object[8];
   private static final String[] e = new String[8];

   @Override
   public @Nullable yR I(byte[] var1, dx var2) {
      long var3 = b ^ 127567372176319L;
      long var5 = var3 ^ 133845992163544L;
      long var7 = var3 ^ 76093795593490L;
      int var10000 = a<"J">(1175481270537234640L, var3);
      byte[] var10 = (byte[])var1.clone();
      int var9 = var10000;

      try {
         NativeImage var11 = NativeImage.read((byte[])var1.clone());

         yR var12;
         try {
            var12 = this.n(new Object[]{var5, (Supplier<AbstractTexture>)() -> {
               var7 = b ^ var7;
               long var4 = var7 ^ 17418841085162L;
               return m(new Object[]{var4, new R3((byte[])var10.clone()), var2});
            }});
         } catch (Throwable var16) {
            try {
               if (var9 == 0 || var11 == null) {
                  throw var16;
               }
            } catch (Throwable var15) {
               throw a<"J">(var15, 1175583406255363186L, var3);
            }

            try {
               var11.close();
            } catch (Throwable var14) {
               var16.addSuppressed(var14);
            }

            throw var16;
         }

         label48: {
            try {
               var19 = var11;
               if (var9 == 0) {
                  break label48;
               }

               if (var11 == null) {
                  return var12;
               }
            } catch (Throwable var17) {
               throw a<"J">(var17, 1175583406255363186L, var3);
            }

            var19 = var11;
         }

         var19.close();
         return var12;
      } catch (IOException var18) {
         return null;
      }
   }

   @Override
   public yR H(int var1, int var2, int[] var3) {
      long var4 = b ^ 81387296847169L;
      long var6 = var4 ^ 78870931633702L;
      int[] var8 = (int[])var3.clone();
      return this.n(new Object[]{var6, (Supplier<AbstractTexture>)() -> new R3(var1, var2, var8)});
   }

   @Override
   public @Nullable yR v(long var1, int var3, int var4) {
      long var5 = b ^ 19584547791492L;
      long var7 = var5 ^ 31271777837539L;

      R3 var9;
      try {
         var9 = Jt.y(var1, var3, var4);
      } catch (IllegalStateException var11) {
         return null;
      }

      yR var10 = this.n(new Object[]{var7, (Supplier<AbstractTexture>)() -> Jt.y(var1, var3, var4)});
      this.a.put(var10.jX(), var9);
      return var10;
   }

   @Override
   public yR t(long var1, int var3, int var4, int var5) {
      long var6 = b ^ 62043161844805L;
      long var8 = var6 ^ 59182127079202L;
      return this.n(new Object[]{var8, (Supplier<AbstractTexture>)() -> Jt.v(var1, var3, var4, var5)});
   }

   @Override
   public void u(yR param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/AA.b J
      // 03: ldc2_w 71692573140554
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 95737495792420
      // 0d: lxor
      // 0e: lstore 4
      // 10: dup2
      // 11: ldc2_w 125018227907026
      // 14: lxor
      // 15: lstore 6
      // 17: pop2
      // 18: ldc2_w -4781161041307776553
      // 1b: lload 2
      // 1c: invokedynamic J (JJ)I bsm=a/AA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: aload 0
      // 22: getfield a/AA.y Ljava/util/Map;
      // 25: aload 1
      // 26: invokevirtual a/yR.jX ()Ljava/lang/String;
      // 29: invokeinterface java/util/Map.remove (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 2e: pop
      // 2f: istore 8
      // 31: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 34: iload 8
      // 36: ifne 8c
      // 39: invokevirtual net/minecraft/client/Minecraft.isSameThread ()Z
      // 3c: ifeq 7c
      // 3f: goto 4c
      // 42: ldc2_w -4781213323120313977
      // 45: lload 2
      // 46: invokedynamic J (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/AA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: aload 0
      // 4d: aload 1
      // 4e: invokevirtual a/yR.jX ()Ljava/lang/String;
      // 51: lload 6
      // 53: dup2_x1
      // 54: pop2
      // 55: bipush 2
      // 56: anewarray 4
      // 59: dup_x1
      // 5a: swap
      // 5b: bipush 1
      // 5c: swap
      // 5d: aastore
      // 5e: dup_x2
      // 5f: dup_x2
      // 60: pop
      // 61: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 64: bipush 0
      // 65: swap
      // 66: aastore
      // 67: invokevirtual a/AA.w ([Ljava/lang/Object;)V
      // 6a: iload 8
      // 6c: ifeq 98
      // 6f: goto 7c
      // 72: ldc2_w -4781213323120313977
      // 75: lload 2
      // 76: invokedynamic J (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/AA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: athrow
      // 7c: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 7f: goto 8c
      // 82: ldc2_w -4781213323120313977
      // 85: lload 2
      // 86: invokedynamic J (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/AA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: athrow
      // 8c: aload 0
      // 8d: aload 1
      // 8e: lload 4
      // 90: invokedynamic run (La/AA;La/yR;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/AA.lambda$release$0 (La/yR;J)V, ()V ]
      // 95: invokevirtual net/minecraft/client/Minecraft.execute (Ljava/lang/Runnable;)V
      // 98: return
      // try (24 -> 29): 30 java/lang/IllegalStateException
      // try (27 -> 57): 58 java/lang/IllegalStateException
      // try (34 -> 63): 64 java/lang/IllegalStateException
   }

   @Override
   public CompletableFuture<@Nullable D7> q(byte[] var1) {
      return V3.p.submit(() -> {
         R3 var1x;
         try {
            var1x = new R3(var1);
         } catch (IllegalStateException var3) {
            return null;
         }

         var1x.I(Dq.N());
         return sU.F(var1x.d());
      });
   }

   @Override
   public @Nullable yZ N(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/AA.b J
      // 03: ldc2_w 4084038516084
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 7393593715303013915
      // 0b: lload 2
      // 0c: invokedynamic J (JJ)I bsm=a/AA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/AA.a Ljava/util/Map;
      // 15: aload 1
      // 16: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 1b: checkcast net/minecraft/client/renderer/texture/AbstractTexture
      // 1e: astore 5
      // 20: istore 4
      // 22: aload 5
      // 24: iload 4
      // 26: ifeq 53
      // 29: ifnull 49
      // 2c: goto 39
      // 2f: ldc2_w 7393772947170435769
      // 32: lload 2
      // 33: invokedynamic J (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/AA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: aload 5
      // 3b: invokestatic a/La.a (Lnet/minecraft/client/renderer/texture/AbstractTexture;)La/yZ;
      // 3e: areturn
      // 3f: ldc2_w 7393772947170435769
      // 42: lload 2
      // 43: invokedynamic J (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/AA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: aload 0
      // 4a: getfield a/AA.y Ljava/util/Map;
      // 4d: aload 1
      // 4e: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 53: checkcast java/util/function/Supplier
      // 56: astore 6
      // 58: iload 4
      // 5a: ifeq 87
      // 5d: aload 6
      // 5f: ifnonnull 7b
      // 62: goto 6f
      // 65: ldc2_w 7393772947170435769
      // 68: lload 2
      // 69: invokedynamic J (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/AA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: aconst_null
      // 70: areturn
      // 71: ldc2_w 7393772947170435769
      // 74: lload 2
      // 75: invokedynamic J (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/AA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: aload 6
      // 7d: invokeinterface java/util/function/Supplier.get ()Ljava/lang/Object; 1
      // 82: checkcast net/minecraft/client/renderer/texture/AbstractTexture
      // 85: astore 5
      // 87: goto 99
      // 8a: astore 7
      // 8c: aload 0
      // 8d: getfield a/AA.y Ljava/util/Map;
      // 90: aload 1
      // 91: invokeinterface java/util/Map.remove (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 96: pop
      // 97: aconst_null
      // 98: areturn
      // 99: aload 0
      // 9a: getfield a/AA.a Ljava/util/Map;
      // 9d: aload 1
      // 9e: aload 5
      // a0: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // a5: pop
      // a6: aload 5
      // a8: invokestatic a/La.a (Lnet/minecraft/client/renderer/texture/AbstractTexture;)La/yZ;
      // ab: areturn
      // try (38 -> 47): 47 java/lang/IllegalStateException
      // try (36 -> 40): 41 java/lang/IllegalStateException
      // try (17 -> 26): 26 java/lang/IllegalStateException
      // try (14 -> 18): 19 java/lang/IllegalStateException
      // try (51 -> 55): 56 java/lang/IllegalStateException
   }

   public void y() {
      this.a.values().forEach(AbstractTexture::close);
      this.a.clear();
   }

   private yR n(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      String var5 = c + this.Q.incrementAndGet();
      this.y.put(var5, (Supplier<AbstractTexture>)var1[1]);
      return new yR(var5, CPS.T);
   }

   private void w(Object[] var1) {
      long var3 = (Long)var1[0];
      var3 = b ^ var3;
      int var10000 = a<"J">(9194488585445066521L, var3);
      AbstractTexture var6 = this.a.remove(var1[1]);
      int var5 = var10000;

      label20: {
         try {
            var9 = var6;
            if (var5 == 0) {
               break label20;
            }

            if (var6 == null) {
               return;
            }
         } catch (IllegalStateException var7) {
            throw a<"J">(var7, 9194597519543811003L, var3);
         }

         var9 = var6;
      }

      var9.close();
   }

   private static R3 m(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast a/R3
      // 07: astore 2
      // 08: dup
      // 09: bipush 2
      // 0a: aaload
      // 0b: checkcast a/dx
      // 0e: astore 1
      // 0f: dup
      // 10: bipush 0
      // 11: aaload
      // 12: checkcast java/lang/Long
      // 15: invokevirtual java/lang/Long.longValue ()J
      // 18: lstore 3
      // 19: pop
      // 1a: getstatic a/AA.b J
      // 1d: lload 3
      // 1e: lxor
      // 1f: lstore 3
      // 20: ldc2_w 3001816894528708058
      // 23: lload 3
      // 24: invokedynamic J (JJ)I bsm=a/AA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: istore 5
      // 2b: aload 1
      // 2c: iload 5
      // 2e: ifne 71
      // 31: getstatic a/dx.F La/dx;
      // 34: if_acmpne 63
      // 37: goto 44
      // 3a: ldc2_w 3001869064466591114
      // 3d: lload 3
      // 3e: invokedynamic J (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/AA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: athrow
      // 44: aload 2
      // 45: lload 3
      // 46: lconst_1
      // 47: lcmp
      // 48: iflt 8d
      // 4b: invokestatic a/Dq.N ()Lcom/mojang/blaze3d/textures/GpuSampler;
      // 4e: invokevirtual a/R3.I (Lcom/mojang/blaze3d/textures/GpuSampler;)V
      // 51: iload 5
      // 53: ifeq 8c
      // 56: goto 63
      // 59: ldc2_w 3001869064466591114
      // 5c: lload 3
      // 5d: invokedynamic J (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/AA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: aload 1
      // 64: goto 71
      // 67: ldc2_w 3001869064466591114
      // 6a: lload 3
      // 6b: invokedynamic J (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/AA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: athrow
      // 71: getstatic a/dx.S La/dx;
      // 74: if_acmpne 8c
      // 77: aload 2
      // 78: bipush 1
      // 79: invokestatic a/Dq.w (Z)Lcom/mojang/blaze3d/textures/GpuSampler;
      // 7c: invokevirtual a/R3.I (Lcom/mojang/blaze3d/textures/GpuSampler;)V
      // 7f: goto 8c
      // 82: ldc2_w 3001869064466591114
      // 85: lload 3
      // 86: invokedynamic J (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/AA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: athrow
      // 8c: aload 2
      // 8d: areturn
      // try (26 -> 31): 32 java/lang/IllegalStateException
      // try (29 -> 45): 46 java/lang/IllegalStateException
      // try (36 -> 51): 52 java/lang/IllegalStateException
      // try (56 -> 62): 63 java/lang/IllegalStateException
   }

   static {
      a();
      long var0 = b ^ 55415538455385L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("FfÑ\bD\u001f\u0084´ÐW\ba\u001cÚÓT".getBytes("ISO-8859-1"));
      String var5 = b(var4).intern();
      byte var10001 = -1;
      c = var5;
      w = new AA();
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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
         case 0 -> 13;
         case 1 -> 21;
         case 2 -> 58;
         case 3 -> 61;
         case 4 -> 44;
         case 5 -> 52;
         case 6 -> 12;
         case 7 -> 20;
         case 8 -> 3;
         case 9 -> 50;
         case 10 -> 29;
         case 11 -> 39;
         case 12 -> 38;
         case 13 -> 59;
         case 14 -> 5;
         case 15 -> 9;
         case 16 -> 55;
         case 17 -> 27;
         case 18 -> 32;
         case 19 -> 17;
         case 20 -> 41;
         case 21 -> 19;
         case 22 -> 54;
         case 23 -> 22;
         case 24 -> 18;
         case 25 -> 36;
         case 26 -> 30;
         case 27 -> 48;
         case 28 -> 53;
         case 29 -> 6;
         case 30 -> 33;
         case 31 -> 1;
         case 32 -> 23;
         case 33 -> 24;
         case 34 -> 47;
         case 35 -> 16;
         case 36 -> 15;
         case 37 -> 45;
         case 38 -> 10;
         case 39 -> 57;
         case 40 -> 2;
         case 41 -> 28;
         case 42 -> 34;
         case 43 -> 37;
         case 44 -> 43;
         case 45 -> 60;
         case 46 -> 49;
         case 47 -> 7;
         case 48 -> 11;
         case 49 -> 42;
         case 50 -> 31;
         case 51 -> 40;
         case 52 -> 0;
         case 53 -> 4;
         case 54 -> 62;
         case 55 -> 56;
         case 56 -> 35;
         case 57 -> 26;
         case 58 -> 8;
         case 59 -> 25;
         case 60 -> 14;
         case 61 -> 51;
         case 62 -> 46;
         default -> 63;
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
      d[0] = "'\u0018(m";
      d[1] = "L\u001a'ztEG\u001565\u000eAT\u0014&z8EC";
      d[2] = "\bj5!";
      d[3] = int.class;
      e[3] = "java/lang/Integer";
      d[4] = "\u0018G\u000fz\r\u001c\u0013H\u001e5l\u0012\u0018C\u001ao";
      d[5] = "*-\u00143#:b-\u0017-@\t\u0013y\u0001s9*y%\u0006\"\"P";
      d[6] = "+<^5'5c<]+D/\u0012hKu=%x4L$&_";
      d[7] = "\u0010\u001cYod\u0019\u0015N\\\u00104x\u0005J\u0017+8\n\u0012I\f\u0010$B\fK\u0002b3A\u0017p";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4], false, AA.class.getClassLoader());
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
            var12 = b(312206015715324L, 0L);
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
            var23 = b(312206015715324L, 0L);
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
            var23 = b(312206015715324L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'x' && var8 != 164 && var8 != 'f' && var8 != 170) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'w') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'J') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'x') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 164) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'f') {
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
         throw new RuntimeException("a/AA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
