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
import java.util.Iterator;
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

public class Xj {
   private static final String v;
   private static final String C;
   private static String k;
   private static final long a = odd.XC(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[13];
   private static final String[] f = new String[13];

   public static C0E p(Iterable<? extends AY> var0) {
      return R(var0, new C0E());
   }

   public static C0E R(Iterable<? extends AY> var0, C0E var1) {
      long var2 = a ^ 28483307074663L;
      String var10000 = b<"ó">(8582931505130889099L, var2);
      Iterator var5 = var0.iterator();
      String var4 = var10000;

      while (var5.hasNext()) {
         AY var6 = (AY)var5.next();
         CJQ var7 = var6.u();

         try {
            if (var7 != null) {
               var1.w(var6.f(), var7);
            }
         } catch (RuntimeException var9) {
            throw b<"ó">(var9, 8582993151976687097L, var2);
         }

         if (var4 != null) {
            break;
         }
      }

      try {
         if (b<"ó">(8583149865554771015L, var2)) {
            b<"ó">("kSe8p", 8582742267180600578L, var2);
         }

         return var1;
      } catch (RuntimeException var8) {
         throw b<"ó">(var8, 8582993151976687097L, var2);
      }
   }

   public static void z(Iterable<? extends AY> param0, CJQ param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Xj.a J
      // 03: ldc2_w 60076515979861
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -1067742344560289351
      // 0b: lload 2
      // 0c: invokedynamic ó (JJ)Ljava/lang/String; bsm=a/Xj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 1
      // 14: aload 4
      // 16: ifnonnull 2a
      // 19: ifnull 42
      // 1c: goto 29
      // 1f: ldc2_w -1067698872070126645
      // 22: lload 2
      // 23: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Xj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: athrow
      // 29: aload 1
      // 2a: aload 4
      // 2c: ifnonnull 4e
      // 2f: invokevirtual a/CJQ.p ()Z
      // 32: ifne 4d
      // 35: goto 42
      // 38: ldc2_w -1067698872070126645
      // 3b: lload 2
      // 3c: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Xj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: return
      // 43: ldc2_w -1067698872070126645
      // 46: lload 2
      // 47: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Xj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: aload 1
      // 4e: invokevirtual a/CJQ.e ()La/C0E;
      // 51: astore 5
      // 53: aload 0
      // 54: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 59: astore 6
      // 5b: aload 6
      // 5d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 62: ifeq c8
      // 65: aload 6
      // 67: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 6c: checkcast a/AY
      // 6f: astore 7
      // 71: aload 5
      // 73: aload 7
      // 75: invokevirtual a/AY.f ()Ljava/lang/String;
      // 78: invokevirtual a/C0E.k (Ljava/lang/String;)La/CJQ;
      // 7b: astore 8
      // 7d: aload 8
      // 7f: aload 4
      // 81: ifnonnull 96
      // 84: ifnull c3
      // 87: goto 94
      // 8a: ldc2_w -1067698872070126645
      // 8d: lload 2
      // 8e: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Xj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: athrow
      // 94: aload 8
      // 96: invokevirtual a/CJQ.k ()Z
      // 99: aload 4
      // 9b: ifnonnull c2
      // 9e: ifne c3
      // a1: goto ae
      // a4: ldc2_w -1067698872070126645
      // a7: lload 2
      // a8: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Xj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad: athrow
      // ae: aload 7
      // b0: aload 8
      // b2: invokestatic a/Xj.p (La/AY;La/CJQ;)Z
      // b5: goto c2
      // b8: ldc2_w -1067698872070126645
      // bb: lload 2
      // bc: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Xj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c1: athrow
      // c2: pop
      // c3: aload 4
      // c5: ifnull 5b
      // c8: return
      // try (8 -> 12): 13 java/lang/RuntimeException
      // try (18 -> 22): 23 java/lang/RuntimeException
      // try (20 -> 28): 28 java/lang/RuntimeException
      // try (50 -> 54): 55 java/lang/RuntimeException
      // try (60 -> 64): 65 java/lang/RuntimeException
      // try (63 -> 72): 73 java/lang/RuntimeException
   }

   public static boolean p(AY var0, CJQ var1) {
      try {
         var0.f(var1);
         return true;
      } catch (RuntimeException var3) {
         return false;
      }
   }

   public static boolean N(CJQ param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Xj.a J
      // 03: ldc2_w 99315588885617
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 8001472733526804381
      // 0b: lload 1
      // 0c: invokedynamic ó (JJ)Ljava/lang/String; bsm=a/Xj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 38
      // 17: invokevirtual a/CJQ.y ()Z
      // 1a: ifeq 56
      // 1d: goto 2a
      // 20: ldc2_w 8001394022753852911
      // 23: lload 1
      // 24: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Xj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: goto 38
      // 2e: ldc2_w 8001394022753852911
      // 31: lload 1
      // 32: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Xj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: invokevirtual a/CJQ.T ()La/C0N;
      // 3b: invokevirtual a/C0N.W ()Z
      // 3e: aload 3
      // 3f: ifnonnull 53
      // 42: ifeq 56
      // 45: goto 52
      // 48: ldc2_w 8001394022753852911
      // 4b: lload 1
      // 4c: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Xj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: bipush 1
      // 53: goto 57
      // 56: bipush 0
      // 57: ireturn
      // try (8 -> 13): 14 java/lang/RuntimeException
      // try (11 -> 19): 20 java/lang/RuntimeException
      // try (24 -> 29): 30 java/lang/RuntimeException
   }

   public static boolean T(CJQ param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Xj.a J
      // 03: ldc2_w 44873693856699
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 54187862763415639
      // 0b: lload 1
      // 0c: invokedynamic ó (JJ)Ljava/lang/String; bsm=a/Xj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 3a
      // 17: invokevirtual a/CJQ.p ()Z
      // 1a: ifne 39
      // 1d: goto 2a
      // 20: ldc2_w 54284968848601637
      // 23: lload 1
      // 24: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Xj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: invokevirtual a/CJQ.i ()Z
      // 2e: ireturn
      // 2f: ldc2_w 54284968848601637
      // 32: lload 1
      // 33: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Xj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: aload 0
      // 3a: invokevirtual a/CJQ.e ()La/C0E;
      // 3d: invokestatic a/Xj.f (La/C0E;)Ljava/lang/Boolean;
      // 40: astore 4
      // 42: aload 4
      // 44: aload 3
      // 45: ifnonnull 6b
      // 48: ifnonnull 69
      // 4b: goto 58
      // 4e: ldc2_w 54284968848601637
      // 51: lload 1
      // 52: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Xj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: aload 0
      // 59: invokevirtual a/CJQ.i ()Z
      // 5c: goto 6e
      // 5f: ldc2_w 54284968848601637
      // 62: lload 1
      // 63: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Xj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: aload 4
      // 6b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 6e: ireturn
      // try (8 -> 13): 14 java/lang/RuntimeException
      // try (11 -> 21): 21 java/lang/RuntimeException
      // try (29 -> 33): 34 java/lang/RuntimeException
      // try (32 -> 41): 41 java/lang/RuntimeException
   }

   public static Boolean f(C0E param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Xj.a J
      // 03: ldc2_w 131608266755460
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 5692511374690674280
      // 0b: lload 1
      // 0c: invokedynamic ó (JJ)Ljava/lang/String; bsm=a/Xj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 5a
      // 17: sipush 20889
      // 1a: ldc2_w 7182632310060783346
      // 1d: lload 1
      // 1e: lxor
      // 1f: invokedynamic i (IJ)Ljava/lang/String; bsm=a/Xj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: invokevirtual a/C0E.M (Ljava/lang/String;)Z
      // 27: ifeq 59
      // 2a: goto 37
      // 2d: ldc2_w 5692414249565256730
      // 30: lload 1
      // 31: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Xj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: aload 0
      // 38: sipush 20889
      // 3b: ldc2_w 7182632310060783346
      // 3e: lload 1
      // 3f: lxor
      // 40: invokedynamic i (IJ)Ljava/lang/String; bsm=a/Xj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: invokevirtual a/C0E.k (Ljava/lang/String;)La/CJQ;
      // 48: invokevirtual a/CJQ.i ()Z
      // 4b: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 4e: areturn
      // 4f: ldc2_w 5692414249565256730
      // 52: lload 1
      // 53: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Xj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: aload 0
      // 5a: aload 3
      // 5b: ifnonnull 9c
      // 5e: sipush 10844
      // 61: ldc2_w 1836642010971434292
      // 64: lload 1
      // 65: lxor
      // 66: invokedynamic i (IJ)Ljava/lang/String; bsm=a/Xj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: invokevirtual a/C0E.M (Ljava/lang/String;)Z
      // 6e: ifeq a5
      // 71: goto 7e
      // 74: ldc2_w 5692414249565256730
      // 77: lload 1
      // 78: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Xj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: athrow
      // 7e: aload 0
      // 7f: sipush 10844
      // 82: ldc2_w 1836642010971434292
      // 85: lload 1
      // 86: lxor
      // 87: invokedynamic i (IJ)Ljava/lang/String; bsm=a/Xj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: invokevirtual a/C0E.k (Ljava/lang/String;)La/CJQ;
      // 8f: goto 9c
      // 92: ldc2_w 5692414249565256730
      // 95: lload 1
      // 96: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Xj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: athrow
      // 9c: invokevirtual a/CJQ.i ()Z
      // 9f: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // a2: goto a6
      // a5: aconst_null
      // a6: aload 3
      // a7: ifnull db
      // aa: ldc2_w 5691666852273092623
      // ad: lload 1
      // ae: invokedynamic ó (JJ)Z bsm=a/Xj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: ifeq d1
      // b6: goto c3
      // b9: ldc2_w 5692414249565256730
      // bc: lload 1
      // bd: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Xj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c2: athrow
      // c3: bipush 0
      // c4: goto d2
      // c7: ldc2_w 5692414249565256730
      // ca: lload 1
      // cb: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Xj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d0: athrow
      // d1: bipush 1
      // d2: ldc2_w 5692319903979150220
      // d5: lload 1
      // d6: invokedynamic ó (ZJJ)V bsm=a/Xj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // db: areturn
      // try (8 -> 18): 19 java/lang/RuntimeException
      // try (11 -> 33): 33 java/lang/RuntimeException
      // try (38 -> 47): 48 java/lang/RuntimeException
      // try (40 -> 59): 60 java/lang/RuntimeException
      // try (68 -> 74): 75 java/lang/RuntimeException
      // try (70 -> 81): 81 java/lang/RuntimeException
   }

   public static void Y(String var0) {
      k = var0;
   }

   public static String Z() {
      return k;
   }

   static {
      long var9 = a ^ 65539636249756L;
      a();
      b<"ó">(null, -4042221587295011335L, var9);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[4];
      int var5 = 0;
      String var4 = "3üIL\u009fÏ\u0088~§~IMð¥Òâ\u0010é\u0012\u0090ù[æ\f\u0081ú7^ð_;ÙT";
      int var6 = "3üIL\u009fÏ\u0088~§~IMð¥Òâ\u0010é\u0012\u0090ù[æ\f\u0081ú7^ð_;ÙT".length();
      char var3 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var4.substring(++var12, var12 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var19;
                  if ((var12 += var3) >= var6) {
                     b = var7;
                     c = new ConcurrentHashMap();
                     v = a<"i">(16032, 4984429302329897169L ^ var9);
                     C = a<"i">(5636, 5481135738739415158L ^ var9);
                     return;
                  }

                  var3 = var4.charAt(var12);
                  break;
               default:
                  var7[var5++] = var19;
                  if ((var12 += var3) < var6) {
                     var3 = var4.charAt(var12);
                     continue label27;
                  }

                  var4 = "ÎANz¨#\u0004\u0018\ff¸zn^9Ã\u0010fÉ¦\u0000ø\u0019n§s\u009aâ\u000b«*Ù\u000b";
                  var6 = "ÎANz¨#\u0004\u0018\ff¸zn^9Ã\u0010fÉ¦\u0000ø\u0019n§s\u009aâ\u000b«*Ù\u000b".length();
                  var3 = 16;
                  var12 = -1;
            }

            var13 = var4.substring(++var12, var12 + var3);
            var10001 = 0;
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 2452;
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
         throw new RuntimeException("a/Xj", var11);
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
         throw new RuntimeException("a/Xj" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 14;
         case 1 -> 24;
         case 2 -> 61;
         case 3 -> 6;
         case 4 -> 49;
         case 5 -> 28;
         case 6 -> 52;
         case 7 -> 12;
         case 8 -> 50;
         case 9 -> 63;
         case 10 -> 21;
         case 11 -> 10;
         case 12 -> 15;
         case 13 -> 8;
         case 14 -> 53;
         case 15 -> 1;
         case 16 -> 13;
         case 17 -> 41;
         case 18 -> 3;
         case 19 -> 56;
         case 20 -> 57;
         case 21 -> 60;
         case 22 -> 62;
         case 23 -> 46;
         case 24 -> 39;
         case 25 -> 25;
         case 26 -> 38;
         case 27 -> 17;
         case 28 -> 32;
         case 29 -> 2;
         case 30 -> 23;
         case 31 -> 34;
         case 32 -> 51;
         case 33 -> 22;
         case 34 -> 26;
         case 35 -> 40;
         case 36 -> 58;
         case 37 -> 36;
         case 38 -> 20;
         case 39 -> 48;
         case 40 -> 30;
         case 41 -> 29;
         case 42 -> 9;
         case 43 -> 47;
         case 44 -> 31;
         case 45 -> 33;
         case 46 -> 44;
         case 47 -> 37;
         case 48 -> 11;
         case 49 -> 0;
         case 50 -> 5;
         case 51 -> 19;
         case 52 -> 42;
         case 53 -> 35;
         case 54 -> 27;
         case 55 -> 7;
         case 56 -> 16;
         case 57 -> 54;
         case 58 -> 18;
         case 59 -> 45;
         case 60 -> 59;
         case 61 -> 43;
         case 62 -> 4;
         default -> 55;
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
      e[0] = "OKe\u0003";
      e[1] = "dd P6`ok1\u001fKx|l8V";
      e[2] = void.class;
      f[2] = "java/lang/Void";
      e[3] = "Ok'\u0001";
      e[4] = boolean.class;
      f[4] = "java/lang/Boolean";
      e[5] = "&xY\u00189~-wHWEg\"mF\u0014rW4zJ\tc{#w";
      e[6] = "39M9\u0018\u001286\\vy\u001c3=X,";
      e[7] = "wF\u000fs+w'C\u0018gJ\u0006M\u0018\u0018$*~$\u001f\u0019!rO";
      e[8] = "(;B7{ix>U#\u001a)\u0012eU`z`{bTe\"Q+,G6 ;ynBg\u001a";
      e[9] = "\u0001=T<\u0011w\u0007$\u0013E>\u0007T1Y}\n\u007f]'\u00027o>\u001f\"\u0006\u007f\u0005l]'WE";
      e[10] = "-y]<@@+`\u001aEW0}'\u0019;C\r{!\u001a{>\fyf\u001e8\u0003\n\u007fe^E";
      e[11] = "/\u0011(\u0016P\u0012)\boo|bz\u001d%WK\u001as\u000b~\u001d.";
      e[12] = "8T?i|hhQ(}\u001d0\u0002\n(>}ak\r);%P";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, Xj.class.getClassLoader());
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
            var12 = b(492546247585187L, 0L);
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
            var23 = b(492546247585187L, 0L);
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
            var23 = b(492546247585187L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'r' && var8 != 222 && var8 != 'P' && var8 != 192) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'k') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 243) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'r') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 222) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'P') {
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
         throw new RuntimeException("a/Xj" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
