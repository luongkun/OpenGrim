package a;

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
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.renderer.SubmitNodeCollector;
import org.joml.Matrix4fc;
import org.jspecify.annotations.Nullable;

public class k3 {
   public static final k3 s;
   public static final k3 M;
   private final String g;
   private final Consumer<Runnable> T;
   private final Runnable u;
   private final Runnable Z;
   private @Nullable Ki v;
   private boolean l;
   private static final long a = odd.hv(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d;
   private static final Object[] e = new Object[16];
   private static final String[] f = new String[16];

   private k3(String var1, long var2, Consumer var4) {
      var2 = a ^ var2;
      long var5 = var2 ^ 127568753464459L;
      super();
      this.u = this::H;
      this.Z = this::V;
      this.g = var1;
      this.T = var4;
   }

   public void c() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/k3.a J
      // 03: ldc2_w 67311749907640
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 7580965535992099164
      // 0b: lload 1
      // 0c: invokedynamic ý (JJ)Ljava/lang/String; bsm=a/k3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: sipush 9718
      // 15: ldc2_w 9179346280804332784
      // 18: lload 1
      // 19: lxor
      // 1a: invokedynamic e (IJ)I bsm=a/k3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f: putfield a/k3.l Z
      // 22: astore 3
      // 23: aload 0
      // 24: aload 3
      // 25: ifnonnull 49
      // 28: getfield a/k3.v La/Ki;
      // 2b: ifnull 55
      // 2e: goto 3b
      // 31: ldc2_w 7581193107989562571
      // 34: lload 1
      // 35: invokedynamic ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/k3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: aload 0
      // 3c: goto 49
      // 3f: ldc2_w 7581193107989562571
      // 42: lload 1
      // 43: invokedynamic ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/k3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: getfield a/k3.v La/Ki;
      // 4c: ldc2_w 7580848458255645281
      // 4f: lload 1
      // 50: invokedynamic ø (Ljava/lang/Object;JJ)V bsm=a/k3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: return
      // try (15 -> 20): 21 a/Pl
      // try (18 -> 26): 27 a/Pl
   }

   public SubmitNodeCollector q() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/k3.a J
      // 03: ldc2_w 35602707822288
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -7251672105543515340
      // 0b: lload 1
      // 0c: invokedynamic ý (JJ)Ljava/lang/String; bsm=a/k3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 54
      // 17: getfield a/k3.v La/Ki;
      // 1a: ifnonnull 42
      // 1d: goto 2a
      // 20: ldc2_w -7251407073648675165
      // 23: lload 1
      // 24: invokedynamic ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/k3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: new a/Ki
      // 2e: dup
      // 2f: invokespecial a/Ki.<init> ()V
      // 32: putfield a/k3.v La/Ki;
      // 35: goto 42
      // 38: ldc2_w -7251407073648675165
      // 3b: lload 1
      // 3c: invokedynamic ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/k3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: aload 0
      // 43: sipush 24050
      // 46: ldc2_w 4763518560756121245
      // 49: lload 1
      // 4a: lxor
      // 4b: invokedynamic e (IJ)I bsm=a/k3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: putfield a/k3.l Z
      // 53: aload 0
      // 54: getfield a/k3.v La/Ki;
      // 57: ldc2_w -7251623861531849254
      // 5a: lload 1
      // 5b: invokedynamic ø (Ljava/lang/Object;JJ)Lnet/minecraft/client/renderer/SubmitNodeStorage; bsm=a/k3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: areturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 23): 24 a/Pl
   }

   public void h(Matrix4fc param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/k3.a J
      // 03: ldc2_w 84797108302272
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -7184209138522766300
      // 0b: lload 2
      // 0c: invokedynamic ý (JJ)Ljava/lang/String; bsm=a/k3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 4
      // 16: ifnonnull 38
      // 19: getfield a/k3.l Z
      // 1c: ifne 37
      // 1f: goto 2c
      // 22: ldc2_w -7183876023074786893
      // 25: lload 2
      // 26: invokedynamic ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/k3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: return
      // 2d: ldc2_w -7183876023074786893
      // 30: lload 2
      // 31: invokedynamic ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/k3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: aload 0
      // 38: sipush 9718
      // 3b: ldc2_w 9179434356074135944
      // 3e: lload 2
      // 3f: lxor
      // 40: invokedynamic e (IJ)I bsm=a/k3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: putfield a/k3.l Z
      // 48: invokestatic com/mojang/blaze3d/systems/RenderSystem.getModelViewStack ()Lorg/joml/Matrix4fStack;
      // 4b: astore 5
      // 4d: aload 5
      // 4f: invokevirtual org/joml/Matrix4fStack.pushMatrix ()Lorg/joml/Matrix4fStack;
      // 52: pop
      // 53: aload 5
      // 55: aload 1
      // 56: invokevirtual org/joml/Matrix4fStack.mul (Lorg/joml/Matrix4fc;)Lorg/joml/Matrix4f;
      // 59: pop
      // 5a: aload 0
      // 5b: getfield a/k3.g Ljava/lang/String;
      // 5e: aload 0
      // 5f: getfield a/k3.u Ljava/lang/Runnable;
      // 62: ldc2_w -7183853292111272711
      // 65: lload 2
      // 66: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/k3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: aload 5
      // 6d: invokevirtual org/joml/Matrix4fStack.popMatrix ()Lorg/joml/Matrix4fStack;
      // 70: pop
      // 71: goto 7f
      // 74: astore 6
      // 76: aload 5
      // 78: invokevirtual org/joml/Matrix4fStack.popMatrix ()Lorg/joml/Matrix4fStack;
      // 7b: pop
      // 7c: aload 6
      // 7e: athrow
      // 7f: return
      // try (11 -> 19): 19 a/Pl
      // try (8 -> 13): 14 a/Pl
      // try (39 -> 46): 50 null
   }

   private void H() {
      this.T.accept(this.Z);
   }

   private void V(long var1) {
      var1 = a ^ var1;
      b<"ø">(this.v, 7213721366162190074L, var1);
   }

   static {
      long var20 = a ^ 129862950937079L;
      long var22 = var20 ^ 51437333462253L;
      a();
      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)(var20 << var13 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var11 = new String[2];
      int var17 = 0;
      String var16 = "\u0007\u008eù\u0014»\u009dC\n6]\fÏh\u0013\u0084\u009c\u0010Tdöe\u0000ï\u0087\u000fóÊc\u00adO\u009a3o";
      int var18 = "\u0007\u008eù\u0014»\u009dC\n6]\fÏh\u0013\u0084\u009c\u0010Tdöe\u0000ï\u0087\u000fóÊc\u00adO\u009a3o".length();
      char var15 = 16;
      int var14 = -1;

      while (true) {
         byte[] var19 = var12.doFinal(var16.substring(++var14, var14 + var15).getBytes("ISO-8859-1"));
         String var29 = a(var19).intern();
         int var10001 = -1;
         var11[var17++] = var29;
         if ((var14 += var15) >= var18) {
            d = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[2];
            int var3 = 0;
            String var4 = "ØË\u0099ç,\u0098Ó¿tnqÒ\u00adv§\u001d";
            int var5 = "ØË\u0099ç,\u0098Ó¿tnqÒ\u00adv§\u001d".length();
            byte var2 = 0;

            do {
               var10001 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
               var10001 = var3++;
               long var8 = (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L;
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
               long var10004 = (var10[0] & 255L) << 56
                  | (var10[1] & 255L) << 48
                  | (var10[2] & 255L) << 40
                  | (var10[3] & 255L) << 32
                  | (var10[4] & 255L) << 24
                  | (var10[5] & 255L) << 16
                  | (var10[6] & 255L) << 8
                  | var10[7] & 255L;
               byte var33 = -1;
               var6[var10001] = var10004;
            } while (var2 < var5);

            b = var6;
            c = new ConcurrentHashMap();
            s = new k3(var11[1], var22, C0l::n);
            M = new k3(var11[0], var22, C0l::f);
            return;
         }

         var15 = var16.charAt(var14);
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 30769;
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
         throw new RuntimeException("a/k3", var15);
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
         throw new RuntimeException("a/k3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 1;
         case 1 -> 39;
         case 2 -> 16;
         case 3 -> 57;
         case 4 -> 13;
         case 5 -> 43;
         case 6 -> 45;
         case 7 -> 25;
         case 8 -> 54;
         case 9 -> 18;
         case 10 -> 49;
         case 11 -> 22;
         case 12 -> 10;
         case 13 -> 61;
         case 14 -> 14;
         case 15 -> 28;
         case 16 -> 17;
         case 17 -> 29;
         case 18 -> 24;
         case 19 -> 2;
         case 20 -> 23;
         case 21 -> 55;
         case 22 -> 9;
         case 23 -> 58;
         case 24 -> 0;
         case 25 -> 12;
         case 26 -> 26;
         case 27 -> 52;
         case 28 -> 44;
         case 29 -> 37;
         case 30 -> 30;
         case 31 -> 19;
         case 32 -> 5;
         case 33 -> 8;
         case 34 -> 3;
         case 35 -> 35;
         case 36 -> 40;
         case 37 -> 4;
         case 38 -> 56;
         case 39 -> 31;
         case 40 -> 38;
         case 41 -> 51;
         case 42 -> 6;
         case 43 -> 36;
         case 44 -> 27;
         case 45 -> 20;
         case 46 -> 59;
         case 47 -> 15;
         case 48 -> 41;
         case 49 -> 63;
         case 50 -> 50;
         case 51 -> 53;
         case 52 -> 46;
         case 53 -> 60;
         case 54 -> 42;
         case 55 -> 47;
         case 56 -> 11;
         case 57 -> 21;
         case 58 -> 33;
         case 59 -> 48;
         case 60 -> 62;
         case 61 -> 7;
         case 62 -> 34;
         default -> 32;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      e[0] = "}\u00043m";
      e[1] = void.class;
      f[1] = "java/lang/Void";
      e[2] = "UVZ<";
      e[3] = "&\u0003\u0018B9\u001e-\f\t\rD\u0006>\u000b\u0000D";
      e[4] = "*\b\u001e#";
      e[5] = "f\u00026Q\u000edm\r'\u001er}b\r!RLm";
      e[6] = "8mgO";
      e[7] = "|~p}";
      e[8] = "\u0004O\u0000bXI\u0004O\u0017>TF\u001e\u0004\u0017 \\E\u0004^Z>PN\u000eO\u0006)G\u000e9_\u0016!\\T$E\u0010)fT\u0005X\u0015+P";
      e[9] = "9(+lv\u00152':#\u0017\u001b9,>y";
      e[10] = "\u001fini\u0007\u001d\u0019ehQ2'\u000ei8nG\u0016\u00192bQ";
      e[11] = "\u007f\fh'x2yV,g\u0006\u0006E\f){:,5Xofg@";
      e[12] = "'(**{k!$,\u0012wQu7!,`o*{~r\n";
      e[13] = "+G\u000bg\"\u0019-K\r_<#:G]`b\u0012-\u001c\u0007_";
      e[14] = "z\u0007\"}L5=\b||6w@B` \n`0\u0016&=W\f{\t|)N~}Ck~6r\"D%s\u0007ey\u001e\u001a";
      e[15] = "(@Z'\u001b{%\\\u0011&!*\u0014\u001d\u001d.^'q_S%FC(_\f>E&j\u0011\u0007&!";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, k3.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  e[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(636779061818506L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(636779061818506L, 0L);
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
                  e[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(636779061818506L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'R' && var8 != 'k' && var8 != 'I' && var8 != 196) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 248) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 253) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'R') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'k') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'I') {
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
         throw new RuntimeException("a/k3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
