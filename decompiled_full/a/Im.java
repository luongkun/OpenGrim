package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.time.LocalTime;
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
import lombok.Generated;

public class Im {
   static gI X;
   static vQ S;
   static N9 n;
   private final N9 W;
   private final N9 Z;
   private final aZ v;
   private final long t;
   private LocalTime G;
   private sn N;
   private final ZE T;
   private final Le m;
   private final Le f;
   private final Le c;
   private static final long a = odd.UC(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap d;
   private static final Map e;
   private static final Object[] g = new Object[39];
   private static final String[] h = new String[39];

   public Im(N9 var1, sn var2) {
      this(n, var1, var2);
   }

   public Im(N9 param1, N9 param2, sn param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Im.a J
      // 03: ldc2_w 119657011018053
      // 06: lxor
      // 07: lstore 4
      // 09: aload 0
      // 0a: invokespecial java/lang/Object.<init> ()V
      // 0d: aload 0
      // 0e: ldc2_w 2755364391288647538
      // 11: lload 4
      // 13: invokedynamic J (JJ)La/aZ; bsm=a/Im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18: putfield a/Im.v La/aZ;
      // 1b: aload 0
      // 1c: new a/ZE
      // 1f: dup
      // 20: invokespecial a/ZE.<init> ()V
      // 23: putfield a/Im.T La/ZE;
      // 26: aload 0
      // 27: aload 0
      // 28: getfield a/Im.T La/ZE;
      // 2b: fconst_0
      // 2c: ldc2_w 2752645693264770293
      // 2f: lload 4
      // 31: invokedynamic E (Ljava/lang/Object;FJJ)La/Le; bsm=a/Im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: putfield a/Im.m La/Le;
      // 39: ldc2_w 2755491540085980080
      // 3c: lload 4
      // 3e: invokedynamic J (JJ)Z bsm=a/Im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: aload 0
      // 44: aload 0
      // 45: getfield a/Im.T La/ZE;
      // 48: fconst_0
      // 49: ldc2_w 2752645693264770293
      // 4c: lload 4
      // 4e: invokedynamic E (Ljava/lang/Object;FJJ)La/Le; bsm=a/Im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: putfield a/Im.f La/Le;
      // 56: aload 0
      // 57: aload 0
      // 58: getfield a/Im.T La/ZE;
      // 5b: fconst_0
      // 5c: ldc2_w 2755107442573894628
      // 5f: lload 4
      // 61: invokedynamic E (Ljava/lang/Object;FJJ)La/Le; bsm=a/Im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: putfield a/Im.c La/Le;
      // 69: aload 0
      // 6a: aload 1
      // 6b: putfield a/Im.W La/N9;
      // 6e: istore 6
      // 70: aload 0
      // 71: aload 2
      // 72: putfield a/Im.Z La/N9;
      // 75: aload 0
      // 76: sipush 1342
      // 79: ldc2_w 3358261519921871651
      // 7c: lload 4
      // 7e: lxor
      // 7f: invokedynamic q (IJ)J bsm=a/Im.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: putfield a/Im.t J
      // 87: aload 0
      // 88: invokestatic java/time/LocalTime.now ()Ljava/time/LocalTime;
      // 8b: putfield a/Im.G Ljava/time/LocalTime;
      // 8e: aload 0
      // 8f: aload 3
      // 90: putfield a/Im.N La/sn;
      // 93: iload 6
      // 95: ifeq cd
      // 98: ldc2_w 2755518425642056000
      // 9b: lload 4
      // 9d: invokedynamic J (JJ)Z bsm=a/Im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: ifeq c2
      // a5: goto b3
      // a8: ldc2_w 2755234135306804267
      // ab: lload 4
      // ad: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/Im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2: athrow
      // b3: bipush 0
      // b4: goto c3
      // b7: ldc2_w 2755234135306804267
      // ba: lload 4
      // bc: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/Im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c1: athrow
      // c2: bipush 1
      // c3: ldc2_w 2756110591730396039
      // c6: lload 4
      // c8: invokedynamic J (ZJJ)V bsm=a/Im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cd: return
      // try (47 -> 69): 70 a/Pl
      // try (65 -> 76): 76 a/Pl
   }

   public boolean v() {
      long var1 = a ^ 111843084911776L;
      boolean var3 = b<"J">(2005859925415216913L, var1);

      try {
         boolean var10000 = n.equals(this.W);
         if (!var3) {
            return var10000;
         }

         if (!var10000) {
            return true;
         }
      } catch (Pl var4) {
         throw b<"J">(var4, 2006784309910053326L, var1);
      }

      return false;
   }

   public void p() {
      long var1 = a ^ 66786493161725L;
      boolean var3 = b<"J">(-4646262794428440056L, var1);

      Im var10000;
      boolean var10001;
      label22: {
         label21: {
            try {
               var10000 = this;
               var10001 = b<"E">(this.v, this.t, -4645674908331976926L, var1);
               if (var3) {
                  break label22;
               }

               if (!var10001) {
                  break label21;
               }
            } catch (Pl var4) {
               throw b<"J">(var4, -4646344037921487469L, var1);
            }

            var10001 = false;
            break label22;
         }

         var10001 = true;
      }

      b<"E">(var10000, var10001, -4645618003708543100L, var1);
   }

   public void Y(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Im.a J
      // 03: ldc2_w 19188647276679
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -1153197118139600270
      // 0b: lload 2
      // 0c: invokedynamic J (JJ)Z bsm=a/Im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: getstatic a/Im.X La/gI;
      // 14: iload 1
      // 15: ldc2_w -1153275452506017765
      // 18: lload 2
      // 19: invokedynamic E (Ljava/lang/Object;ZJJ)La/t; bsm=a/Im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e: astore 5
      // 20: istore 4
      // 22: aload 0
      // 23: getfield a/Im.m La/Le;
      // 26: iload 1
      // 27: ifeq 38
      // 2a: fconst_1
      // 2b: goto 39
      // 2e: ldc2_w -1153216752354732567
      // 31: lload 2
      // 32: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/Im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: fconst_0
      // 39: aload 5
      // 3b: ldc2_w -1157206496117227981
      // 3e: lload 2
      // 3f: invokedynamic E (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/Im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: aload 0
      // 45: getfield a/Im.f La/Le;
      // 48: iload 1
      // 49: ifeq 5a
      // 4c: fconst_1
      // 4d: goto 5b
      // 50: ldc2_w -1153216752354732567
      // 53: lload 2
      // 54: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/Im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: fconst_0
      // 5b: aload 5
      // 5d: ldc2_w -1157206496117227981
      // 60: lload 2
      // 61: invokedynamic E (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/Im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: ldc2_w -1152942632602439550
      // 69: lload 2
      // 6a: invokedynamic J (JJ)Z bsm=a/Im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: ifeq 9c
      // 72: iload 4
      // 74: ifeq 92
      // 77: goto 84
      // 7a: ldc2_w -1153216752354732567
      // 7d: lload 2
      // 7e: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/Im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: athrow
      // 84: bipush 0
      // 85: goto 93
      // 88: ldc2_w -1153216752354732567
      // 8b: lload 2
      // 8c: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/Im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91: athrow
      // 92: bipush 1
      // 93: ldc2_w -1153029744972561476
      // 96: lload 2
      // 97: invokedynamic J (ZJJ)V bsm=a/Im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: return
      // try (14 -> 20): 20 a/Pl
      // try (25 -> 35): 35 a/Pl
      // try (40 -> 50): 51 a/Pl
      // try (48 -> 57): 57 a/Pl
   }

   public float l() {
      long var1 = a ^ 45360729205392L;
      return b<"E">(this.m, 8495727368810553623L, var1);
   }

   public float s() {
      long var1 = a ^ 9500998681430L;
      return b<"E">(this.f, 2026834111842486481L, var1);
   }

   public float y(float var1) {
      long var2 = a ^ 21076608744370L;
      b<"E">(this.c, var1, S, 2649740054245651718L, var2);
      return b<"E">(this.c, 2649481545381064757L, var2);
   }

   public boolean z() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Im.a J
      // 03: ldc2_w 82408192406154
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 3313542885726548283
      // 0b: lload 1
      // 0c: invokedynamic J (JJ)Z bsm=a/Im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifeq 45
      // 17: getfield a/Im.v La/aZ;
      // 1a: aload 0
      // 1b: getfield a/Im.t J
      // 1e: ldc2_w 3310226017122436437
      // 21: lload 1
      // 22: invokedynamic E (Ljava/lang/Object;JJJ)Z bsm=a/Im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: ifeq 9b
      // 2a: goto 37
      // 2d: ldc2_w 3311175942026827748
      // 30: lload 1
      // 31: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/Im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: aload 0
      // 38: goto 45
      // 3b: ldc2_w 3311175942026827748
      // 3e: lload 1
      // 3f: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/Im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: getfield a/Im.m La/Le;
      // 48: iload 3
      // 49: ifeq 78
      // 4c: ldc2_w 3313664944736188685
      // 4f: lload 1
      // 50: invokedynamic E (Ljava/lang/Object;JJ)F bsm=a/Im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: fconst_0
      // 56: fcmpl
      // 57: ifne 9b
      // 5a: goto 67
      // 5d: ldc2_w 3311175942026827748
      // 60: lload 1
      // 61: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/Im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: aload 0
      // 68: getfield a/Im.f La/Le;
      // 6b: goto 78
      // 6e: ldc2_w 3311175942026827748
      // 71: lload 1
      // 72: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/Im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: ldc2_w 3313664944736188685
      // 7b: lload 1
      // 7c: invokedynamic E (Ljava/lang/Object;JJ)F bsm=a/Im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: fconst_0
      // 82: fcmpl
      // 83: iload 3
      // 84: ifeq 98
      // 87: ifne 9b
      // 8a: goto 97
      // 8d: ldc2_w 3311175942026827748
      // 90: lload 1
      // 91: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/Im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: athrow
      // 97: bipush 1
      // 98: goto 9c
      // 9b: bipush 0
      // 9c: ireturn
      // try (8 -> 18): 19 a/Pl
      // try (11 -> 24): 25 a/Pl
      // try (29 -> 38): 39 a/Pl
      // try (32 -> 45): 46 a/Pl
      // try (50 -> 58): 59 a/Pl
   }

   public void o() {
      long var1 = a ^ 120211603294414L;
      b<"E">(this.T, 6319928013318324295L, var1);
   }

   @Generated
   public N9 p() {
      return this.W;
   }

   @Generated
   public N9 r() {
      return this.Z;
   }

   @Generated
   public aZ w() {
      return this.v;
   }

   @Generated
   public long P() {
      return this.t;
   }

   @Generated
   public LocalTime c() {
      return this.G;
   }

   @Generated
   public sn U() {
      return this.N;
   }

   @Generated
   public ZE o() {
      return this.T;
   }

   @Generated
   public Le E() {
      return this.m;
   }

   @Generated
   public Le B() {
      return this.f;
   }

   @Generated
   public Le q() {
      return this.c;
   }

   @Generated
   public Im x(LocalTime var1) {
      this.G = var1;
      return this;
   }

   @Generated
   public Im X(sn var1) {
      this.N = var1;
      return this;
   }

   static {
      long var22 = a ^ 7957456117159L;
      a();
      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)(var22 << var13 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var11 = new long[15];
      int var15 = 0;
      String var16 = "Ì×Ð\u0083Àé)ªn\u0092tLP´ÉrÒ\u0006¢j\u0096\u009cJ\\6½*0\u0096&·6\u0087ËDÿ®Cu\u0005«\u0097Y¡±\u0089rï¼tãN¼æ9#r¸Ï{#¶\u0099ë\u00940O%\u000f¼\u0084;ø\u0099(\u001c~\u0097Ã'ç£\u0002»\u0003Ó\u0014,®\u009aÔU\u00ad\u0091_\t3P[C3ækâ";
      int var17 = "Ì×Ð\u0083Àé)ªn\u0092tLP´ÉrÒ\u0006¢j\u0096\u009cJ\\6½*0\u0096&·6\u0087ËDÿ®Cu\u0005«\u0097Y¡±\u0089rï¼tãN¼æ9#r¸Ï{#¶\u0099ë\u00940O%\u000f¼\u0084;ø\u0099(\u001c~\u0097Ã'ç£\u0002»\u0003Ó\u0014,®\u009aÔU\u00ad\u0091_\t3P[C3ækâ"
         .length();
      byte var14 = 0;

      label41:
      while (true) {
         int var10001 = var14;
         var14 += 8;
         byte[] var18 = var16.substring(var10001, var14).getBytes("ISO-8859-1");
         long[] var25 = var11;
         var10001 = var15++;
         long var32 = (var18[0] & 255L) << 56
            | (var18[1] & 255L) << 48
            | (var18[2] & 255L) << 40
            | (var18[3] & 255L) << 32
            | (var18[4] & 255L) << 24
            | (var18[5] & 255L) << 16
            | (var18[6] & 255L) << 8
            | var18[7] & 255L;
         byte var35 = -1;

         while (true) {
            long var19 = var32;
            byte[] var21 = var12.doFinal(
               new byte[]{
                  (byte)(var19 >>> 56),
                  (byte)(var19 >>> 48),
                  (byte)(var19 >>> 40),
                  (byte)(var19 >>> 32),
                  (byte)(var19 >>> 24),
                  (byte)(var19 >>> 16),
                  (byte)(var19 >>> 8),
                  (byte)var19
               }
            );
            long var39 = (var21[0] & 255L) << 56
               | (var21[1] & 255L) << 48
               | (var21[2] & 255L) << 40
               | (var21[3] & 255L) << 32
               | (var21[4] & 255L) << 24
               | (var21[5] & 255L) << 16
               | (var21[6] & 255L) << 8
               | var21[7] & 255L;
            switch (var35) {
               case 0:
                  var25[var10001] = var39;
                  if (var14 >= var17) {
                     e = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var22 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "t\u0095mþ3\u0001ªå\tN ¯ûZ@\u0089Ý2@+\u0088¯Ö\u007f";
                     int var5 = "t\u0095mþ3\u0001ªå\tN ¯ûZ@\u0089Ý2@+\u0088¯Ö\u007f".length();
                     byte var2 = 0;

                     do {
                        int var30 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var30, var2).getBytes("ISO-8859-1");
                        var30 = var3++;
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
                        var39 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var38 = -1;
                        var6[var30] = var39;
                     } while (var2 < var5);

                     b = var6;
                     d = new ConcurrentHashMap();
                     X = new gI(
                        b<"J">(a<"q">(10662, 420470260228551515L ^ var22), b<"q">(-9017189891900930753L, var22), -9020672085433102787L, var22),
                        b<"J">(a<"q">(10662, 420470260228551515L ^ var22), b<"q">(-9016759026891901575L, var22), -9020672085433102787L, var22)
                     );
                     S = b<"J">(a<"q">(26362, 4139042007216045062L ^ var22), b<"q">(-9020631687694846235L, var22), -9020672085433102787L, var22);
                     int[] var27 = new int[(int)var11[3]];
                     var27[0] = (int)var11[13];
                     var27[1] = (int)var11[12];
                     var27[2] = (int)var11[5];
                     var27[3] = (int)var11[9];
                     var27[4] = (int)var11[2];
                     var27[5] = (int)var11[9];
                     var27[(int)var11[0]] = (int)var11[8];
                     var27[(int)var11[10]] = (int)var11[11];
                     var27[(int)var11[1]] = (int)var11[5];
                     var27[(int)var11[4]] = (int)var11[9];
                     var27[(int)var11[6]] = (int)var11[12];
                     var27[(int)var11[14]] = (int)var11[7];
                     n = b<"J">(var27, -9020548771023083171L, var22);
                     return;
                  }
                  break;
               default:
                  var25[var10001] = var39;
                  if (var14 < var17) {
                     continue label41;
                  }

                  var16 = "*\u0011y\u000f~4^\u0015¬ÇÖ?c\u00952\u0006";
                  var17 = "*\u0011y\u000f~4^\u0015¬ÇÖ?c\u00952\u0006".length();
                  var14 = 0;
            }

            byte var29 = var14;
            var14 += 8;
            var18 = var16.substring(var29, var14).getBytes("ISO-8859-1");
            var25 = var11;
            var10001 = var15++;
            var32 = (var18[0] & 255L) << 56
               | (var18[1] & 255L) << 48
               | (var18[2] & 255L) << 40
               | (var18[3] & 255L) << 32
               | (var18[4] & 255L) << 24
               | (var18[5] & 255L) << 16
               | (var18[6] & 255L) << 8
               | var18[7] & 255L;
            var35 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static long a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 22565;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = d.get(var14);
      if (var10000 != null) {
         return (Long)var10000;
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
         throw new RuntimeException("a/Im", var15);
      }

      long var16 = (var10[0] & 255L) << 56
         | (var10[1] & 255L) << 48
         | (var10[2] & 255L) << 40
         | (var10[3] & 255L) << 32
         | (var10[4] & 255L) << 24
         | (var10[5] & 255L) << 16
         | (var10[6] & 255L) << 8
         | var10[7] & 255L;
      Long var17 = var16;
      var10000 = d.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Long)var10000;
   }

   private static long a(int var0, long var1, long var3, int var5, long var6) {
      if (var0 == var5 && var1 == var6) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static long a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = a(var4, var5);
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
         throw new RuntimeException("a/Im" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      }

      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 52;
         case 1 -> 10;
         case 2 -> 18;
         case 3 -> 23;
         case 4 -> 16;
         case 5 -> 54;
         case 6 -> 34;
         case 7 -> 37;
         case 8 -> 14;
         case 9 -> 45;
         case 10 -> 41;
         case 11 -> 13;
         case 12 -> 56;
         case 13 -> 43;
         case 14 -> 27;
         case 15 -> 53;
         case 16 -> 35;
         case 17 -> 12;
         case 18 -> 59;
         case 19 -> 20;
         case 20 -> 60;
         case 21 -> 11;
         case 22 -> 61;
         case 23 -> 2;
         case 24 -> 17;
         case 25 -> 57;
         case 26 -> 30;
         case 27 -> 40;
         case 28 -> 47;
         case 29 -> 28;
         case 30 -> 9;
         case 31 -> 62;
         case 32 -> 51;
         case 33 -> 29;
         case 34 -> 25;
         case 35 -> 63;
         case 36 -> 58;
         case 37 -> 48;
         case 38 -> 55;
         case 39 -> 24;
         case 40 -> 7;
         case 41 -> 26;
         case 42 -> 15;
         case 43 -> 6;
         case 44 -> 46;
         case 45 -> 44;
         case 46 -> 33;
         case 47 -> 42;
         case 48 -> 3;
         case 49 -> 38;
         case 50 -> 36;
         case 51 -> 19;
         case 52 -> 8;
         case 53 -> 5;
         case 54 -> 21;
         case 55 -> 39;
         case 56 -> 32;
         case 57 -> 49;
         case 58 -> 1;
         case 59 -> 31;
         case 60 -> 4;
         case 61 -> 22;
         case 62 -> 0;
         default -> 50;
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

      h[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      g[0] = "FB\u0019N";
      g[1] = float.class;
      h[1] = "java/lang/Float";
      g[2] = " \u0014vv";
      g[3] = boolean.class;
      h[3] = "java/lang/Boolean";
      g[4] = void.class;
      h[4] = "java/lang/Void";
      g[5] = "\u0006)h\u001f";
      g[6] = long.class;
      h[6] = "java/lang/Long";
      g[7] = "i_<\n";
      g[8] = "\u001dAzV%";
      g[9] = "\u0012\u0015&3";
      g[10] = "\u007f,\u0018";
      g[11] = "A$\u00057";
      g[12] = "\u001a\b\u0004/";
      g[13] = "<\u000e:Z";
      g[14] = "YC\u0001'";
      g[15] = "*<$H";
      g[16] = "|\u0015F@";
      g[17] = "Dn";
      g[18] = "=\u0018\"ko\u001a6\u00173$\u000e\u0014=\u001c7~";
      g[19] = "p!\u0010]\u007fQ~aXB\u00074A(XAb\u0002yrO\u0018c";
      g[20] = "\u00005k\f\u007f*E}w\u0019@\u0017:7%M/8\u0004s~\fqF\u0001c{\u0001{$Zho\u0005@";
      g[21] = "\u0010a\\@d\u000bUmQM\u001b!,aG\u0001c\u000bG%Q\u0006bj\u0016l\u000f\u0012eTR7NL\u001b";
      g[22] = "oC\u0013\r\u0017e2\u0018VIrlP\u001c^\u0007\u001djnX\u0005FC\u0014kH\u0000KIv0C\u0014Or";
      g[23] = "9Kr8~YwE`;\u0011\u000e\t\u001ac4mSkAh ih";
      g[24] = "[\u0018&\"\u001eu\u0015\u00164!q)k\t!y\u000b\"\u001bCe1q~UJ81\u001b5\u0000\u0002Y";
      g[25] = "\u001fi!\u00100D\u0011)i\u000fH\u0000.`i\f-\u0017\u0016:~U,";
      g[26] = "we\u0016Yk\u001d2-\nLT\u0018M`UBe\n!3\u0019\u00148qpa\u0003\u0019/\u001d#-UDT";
      g[27] = "^c'MC\"\n $\t?\u0011`\"gBP-^f<\u0003\u000eS_#gHA*\u0005u'C?";
      g[28] = "B\n\u001f++{\u0007\u0006\u0012&T[~\n@uie\u001fOLxd\u001a";
      g[29] = "Of\u001e(m\u001c\nxU;\u0015\u001cr&^vz\u001aLb\u00057$d";
      g[30] = "O/f\u007ff>\u0012t#;\u0003/pp+ul1N4p42O";
      g[31] = "Jj)\u001b$0\u000ftb\b\\\u0004w*iE36In2\u0004mHL~7\tg*\u0017u#\r\\";
      g[32] = "g\u0011\u000fAC>iQG^;NV\u0018G]^mnBP\u0004_";
      g[33] = "\f9im:M\f/g7Tyezur,A\u000e>cu- T?lk9\u0018\u000e(5jTI\u001a\"n`9I\f,4\u000e";
      g[34] = "kr76l^ '\u007fWg4*47-zD`p\u007fW#\u000f`vq.yY }\u000flr[-wm7yO)L";
      g[35] = "O\u0000-N.s\u0015\u001f,\u0005^J%\u00123\b&1\u001aH\"\u00050\fO\u0000-N.s\u0015\u001f,\u0005^";
      g[36] = "rB\u0019X|Q7\\RK\u0004LO\u0002Y\u0006kWqF\u0002G5)";
      g[37] = "GA\u0011\u000fv\u0002\tO\u0003\f\u0019HwP\u0016TcU\u0007\u001aR\u001c\u0019\tI\u0013\u000f\u001csB\u001c[n";
      g[38] = "\u001a42}\u0005.Qaz\u001c9D[r2f\u00134\u00116z\u001c";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, Im.class.getClassLoader());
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

      String var6 = h[var4];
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
            var12 = b(1305051773822077L, 0L);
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

      String var6 = h[var4];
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
            var23 = b(1305051773822077L, 0L);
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
            var23 = b(1305051773822077L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 225 && var8 != 'C' && var8 != 'q' && var8 != 'r') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'E') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'J') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 225) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'C') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'q') {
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
         throw new RuntimeException("a/Im" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
