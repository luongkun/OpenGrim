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
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public enum CNS {
   N,
   P,
   e,
   S,
   Q,
   h,
   X;

   private static final List<CNS> t;
   private static final List<CNS> y;
   private static final List<CNS> T;
   private static final List<CNS> f;
   private final String U;
   private final Predicate<SI> q;
   private static final long a = odd.uD(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d;
   private static final Object[] g = new Object[8];
   private static final String[] i = new String[8];

   CNS(String var3, Predicate<SI> var4) {
      this.U = var3;
      this.q = var4;
   }

   public static List<CNS> g(CND var0) {
      try {
         if (var0 == li.I) {
            return T;
         }
      } catch (Pl var3) {
         throw a(var3);
      }

      try {
         if (var0 == li.b) {
            return f;
         }
      } catch (Pl var1) {
         throw a(var1);
      }

      try {
         if (ia.N().l().l(var0, Hn.t)) {
            return y;
         }
      } catch (Pl var2) {
         throw a(var2);
      }

      return t;
   }

   public String V(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CNS.a J
      // 03: ldc2_w 124475716659668
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 7639199474400894183
      // 0b: lload 2
      // 0c: invokedynamic Ó (JJ)I bsm=a/CNS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 0
      // 14: iload 4
      // 16: ifne 3e
      // 19: getfield a/CNS.U Ljava/lang/String;
      // 1c: invokevirtual java/lang/String.isEmpty ()Z
      // 1f: ifeq 3d
      // 22: goto 2f
      // 25: ldc2_w 7639123420609146593
      // 28: lload 2
      // 29: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/CNS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: aload 1
      // 30: goto 47
      // 33: ldc2_w 7639123420609146593
      // 36: lload 2
      // 37: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/CNS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 0
      // 3e: getfield a/CNS.U Ljava/lang/String;
      // 41: aload 1
      // 42: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001 \u0001" ]
      // 47: areturn
      // try (8 -> 14): 15 a/Pl
      // try (11 -> 21): 21 a/Pl
   }

   public boolean r(SI var1) {
      return this.q.test(var1);
   }

   private static boolean y(long param0, SI param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CNS.a J
      // 03: lload 0
      // 04: lxor
      // 05: lstore 0
      // 06: ldc2_w -2686836883416586451
      // 09: lload 0
      // 0a: invokedynamic Ó (JJ)I bsm=a/CNS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f: istore 3
      // 10: aload 2
      // 11: iload 3
      // 12: ifeq 36
      // 15: instanceof a/zr
      // 18: ifeq 5a
      // 1b: goto 28
      // 1e: ldc2_w -2686679854244503980
      // 21: lload 0
      // 22: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/CNS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: athrow
      // 28: aload 2
      // 29: goto 36
      // 2c: ldc2_w -2686679854244503980
      // 2f: lload 0
      // 30: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/CNS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: checkcast a/zr
      // 39: astore 4
      // 3b: aload 4
      // 3d: invokeinterface a/zr.N ()Z 1
      // 42: iload 3
      // 43: ifeq 57
      // 46: ifeq 5a
      // 49: goto 56
      // 4c: ldc2_w -2686679854244503980
      // 4f: lload 0
      // 50: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/CNS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: bipush 1
      // 57: goto 5b
      // 5a: bipush 0
      // 5b: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 19): 20 a/Pl
      // try (26 -> 31): 32 a/Pl
   }

   private static boolean F(long param0, SI param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CNS.a J
      // 03: lload 0
      // 04: lxor
      // 05: lstore 0
      // 06: ldc2_w 3017871306173800197
      // 09: lload 0
      // 0a: invokedynamic Ó (JJ)I bsm=a/CNS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f: istore 3
      // 10: aload 2
      // 11: iload 3
      // 12: ifne 36
      // 15: instanceof a/zr
      // 18: ifeq 8b
      // 1b: goto 28
      // 1e: ldc2_w 3017935955233811715
      // 21: lload 0
      // 22: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/CNS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: athrow
      // 28: aload 2
      // 29: goto 36
      // 2c: ldc2_w 3017935955233811715
      // 2f: lload 0
      // 30: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/CNS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: checkcast a/zr
      // 39: astore 4
      // 3b: aload 4
      // 3d: lload 0
      // 3e: lconst_1
      // 3f: lcmp
      // 40: iflt 6e
      // 43: iload 3
      // 44: ifne 6e
      // 47: invokeinterface a/zr.c ()La/CND; 1
      // 4c: getstatic a/li.I La/CND;
      // 4f: if_acmpne 8b
      // 52: goto 5f
      // 55: ldc2_w 3017935955233811715
      // 58: lload 0
      // 59: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/CNS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: aload 4
      // 61: goto 6e
      // 64: ldc2_w 3017935955233811715
      // 67: lload 0
      // 68: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/CNS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: invokeinterface a/zr.D ()Z 1
      // 73: iload 3
      // 74: ifne 88
      // 77: ifeq 8b
      // 7a: goto 87
      // 7d: ldc2_w 3017935955233811715
      // 80: lload 0
      // 81: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/CNS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: athrow
      // 87: bipush 1
      // 88: goto 8c
      // 8b: bipush 0
      // 8c: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 19): 20 a/Pl
      // try (26 -> 36): 37 a/Pl
      // try (33 -> 42): 43 a/Pl
      // try (47 -> 51): 52 a/Pl
   }

   private static boolean U(char param0, short param1, int param2, SI param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: iload 0
      // 01: i2l
      // 02: bipush 48
      // 04: lshl
      // 05: iload 1
      // 06: i2l
      // 07: bipush 48
      // 09: lshl
      // 0a: bipush 16
      // 0c: lushr
      // 0d: lor
      // 0e: iload 2
      // 0f: i2l
      // 10: bipush 32
      // 12: lshl
      // 13: bipush 32
      // 15: lushr
      // 16: lor
      // 17: getstatic a/CNS.a J
      // 1a: lxor
      // 1b: lstore 4
      // 1d: ldc2_w 7380214967862562959
      // 20: lload 4
      // 22: invokedynamic Ó (JJ)I bsm=a/CNS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: istore 6
      // 29: aload 3
      // 2a: iload 6
      // 2c: ifne 52
      // 2f: instanceof a/zr
      // 32: ifeq aa
      // 35: goto 43
      // 38: ldc2_w 7380194024935285385
      // 3b: lload 4
      // 3d: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/CNS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: aload 3
      // 44: goto 52
      // 47: ldc2_w 7380194024935285385
      // 4a: lload 4
      // 4c: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/CNS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: checkcast a/zr
      // 55: astore 7
      // 57: aload 7
      // 59: iload 2
      // 5a: ifle 8b
      // 5d: iload 6
      // 5f: ifne 8b
      // 62: invokeinterface a/zr.c ()La/CND; 1
      // 67: getstatic a/li.b La/CND;
      // 6a: if_acmpne aa
      // 6d: goto 7b
      // 70: ldc2_w 7380194024935285385
      // 73: lload 4
      // 75: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/CNS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: aload 7
      // 7d: goto 8b
      // 80: ldc2_w 7380194024935285385
      // 83: lload 4
      // 85: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/CNS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: athrow
      // 8b: invokeinterface a/zr.N ()Z 1
      // 90: iload 6
      // 92: ifne a7
      // 95: ifeq aa
      // 98: goto a6
      // 9b: ldc2_w 7380194024935285385
      // 9e: lload 4
      // a0: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/CNS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: athrow
      // a6: bipush 1
      // a7: goto ab
      // aa: bipush 0
      // ab: ireturn
      // try (25 -> 30): 31 a/Pl
      // try (28 -> 36): 37 a/Pl
      // try (43 -> 51): 52 a/Pl
      // try (48 -> 57): 58 a/Pl
      // try (62 -> 66): 67 a/Pl
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var20 = a ^ 86942607851834L;
      long var22 = var20 ^ 137533963364570L;
      int var24 = (int)((var20 ^ 128568161414643L) >>> 48);
      long var25 = (var20 ^ 128568161414643L) << 16 >>> 16;
      long var10001 = var20 ^ 24781762766672L;
      int var27 = (int)((var20 ^ 24781762766672L) >>> 48);
      int var28 = (int)((var20 ^ 24781762766672L) << 16 >>> 48);
      int var29 = (int)(var10001 << 32 >>> 32);
      long var30 = var20 ^ 104714911751053L;
      int var32 = (int)((var20 ^ 28159338118568L) >>> 56);
      long var33 = (var20 ^ 28159338118568L) << 8 >>> 8;
      long var35 = var20 ^ 130287888857179L;
      long var37 = var20 ^ 4334766446955L;
      a();
      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)(var20 << var13 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var11 = new String[10];
      int var17 = 0;
      String var16 = "oA\u00ad\u0083\u009e2\u008a\n\býg7²Ù'ý\u0003\b:Ì>\u0013\u008aÈY\u009f\b\u00adÎ\u0099\u0080=:\u00053\bÌ\u0097YY\b\u001aíx\bCTd»ºçø}\u0010öÖ$\u00adì_ËU\u0001Nw\u0097Íä\u001en\bRâ«{Ùv¦t";
      int var18 = "oA\u00ad\u0083\u009e2\u008a\n\býg7²Ù'ý\u0003\b:Ì>\u0013\u008aÈY\u009f\b\u00adÎ\u0099\u0080=:\u00053\bÌ\u0097YY\b\u001aíx\bCTd»ºçø}\u0010öÖ$\u00adì_ËU\u0001Nw\u0097Íä\u001en\bRâ«{Ùv¦t"
         .length();
      char var15 = '\b';
      int var40 = -1;

      label45:
      while (true) {
         String var41 = var16.substring(++var40, var40 + var15);
         byte var44 = -1;

         while (true) {
            byte[] var19 = var12.doFinal(var41.getBytes("ISO-8859-1"));
            String var51 = a(var19).intern();
            switch (var44) {
               case 0:
                  var11[var17++] = var51;
                  if ((var40 += var15) >= var18) {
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
                     String var4 = "À~\u009b\u0080Æ\u00179z\u0094D¯é/\nM¹";
                     int var5 = "À~\u009b\u0080Æ\u00179z\u0094D¯é/\nM¹".length();
                     byte var2 = 0;

                     do {
                        byte var48 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var48, var2).getBytes("ISO-8859-1");
                        int var49 = var3++;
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
                        byte var56 = -1;
                        var6[var49] = var10004;
                     } while (var2 < var5);

                     b = var6;
                     c = new ConcurrentHashMap();
                     N = new CNS("", var0x -> true);
                     P = new CNS("", var2x -> {
                        var35 = a ^ var35;
                        long var3x = var35 ^ 45040793804800L;
                        int var5x = b<"Ó">(-5088969357879278341L, var35);

                        try {
                           boolean var10000x = y(var3x, var2x);
                           if (var5x == 0) {
                              return var10000x;
                           }

                           if (!var10000x) {
                              return true;
                           }
                        } catch (Pl var6x) {
                           throw b<"Ó">(var6x, -5088830445550453374L, var35);
                        }

                        return false;
                     });
                     e = new CNS(var11[1], CNS::y);
                     S = new CNS("", var3x -> {
                        long var4x = ((long)var0x << 56 | var33 << 8 >>> 8) ^ a;
                        long var6x = var4x ^ 111323146294948L;
                        int var8x = b<"Ó">(-4858322432709440905L, var4x);

                        try {
                           boolean var10000x = F(var6x, var3x);
                           if (var8x != 0) {
                              return var10000x;
                           }

                           if (!var10000x) {
                              return true;
                           }
                        } catch (Pl var9) {
                           throw b<"Ó">(var9, -4858336950625978255L, var4x);
                        }

                        return false;
                     });
                     Q = new CNS(var11[4], CNS::F);
                     h = new CNS("", var3x -> {
                        long var4x = ((long)var0x << 48 | var25 << 16 >>> 16) ^ a;
                        long var10001x = var4x ^ 109755128678773L;
                        int var6x = (int)((var4x ^ 109755128678773L) >>> 48);
                        int var7x = (int)((var4x ^ 109755128678773L) << 16 >>> 48);
                        int var8x = (int)(var10001x << 32 >>> 32);
                        int var9 = b<"Ó">(-1384672106615825876L, var4x);

                        try {
                           boolean var10000x = U((char)var6x, (short)var7x, var8x, var3x);
                           if (var9 != 0) {
                              return var10000x;
                           }

                           if (!var10000x) {
                              return true;
                           }
                        } catch (Pl var10x) {
                           throw b<"Ó">(var10x, -1384622438418487254L, var4x);
                        }

                        return false;
                     });
                     X = new CNS(var11[5], CNS::U);
                     t = List.of(N);
                     y = List.of(P, e);
                     T = List.of(S, Q);
                     f = List.of(h, X);
                     return;
                  }

                  var15 = var16.charAt(var40);
                  break;
               default:
                  var11[var17++] = var51;
                  if ((var40 += var15) < var18) {
                     var15 = var16.charAt(var40);
                     continue label45;
                  }

                  var16 = "\u0015rJÁB\u0086NS\u0010)ð«¥pz\rÜ\u0015'kå\u0012³_Å";
                  var18 = "\u0015rJÁB\u0086NS\u0010)ð«¥pz\rÜ\u0015'kå\u0012³_Å".length();
                  var15 = '\b';
                  var40 = -1;
            }

            var41 = var16.substring(++var40, var40 + var15);
            var44 = 0;
         }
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 30552;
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
         throw new RuntimeException("a/CNS", var15);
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
         throw new RuntimeException("a/CNS" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 16;
         case 1 -> 63;
         case 2 -> 12;
         case 3 -> 4;
         case 4 -> 32;
         case 5 -> 42;
         case 6 -> 8;
         case 7 -> 15;
         case 8 -> 48;
         case 9 -> 27;
         case 10 -> 37;
         case 11 -> 19;
         case 12 -> 51;
         case 13 -> 62;
         case 14 -> 40;
         case 15 -> 2;
         case 16 -> 26;
         case 17 -> 7;
         case 18 -> 43;
         case 19 -> 28;
         case 20 -> 13;
         case 21 -> 23;
         case 22 -> 29;
         case 23 -> 52;
         case 24 -> 53;
         case 25 -> 44;
         case 26 -> 3;
         case 27 -> 46;
         case 28 -> 55;
         case 29 -> 9;
         case 30 -> 49;
         case 31 -> 5;
         case 32 -> 11;
         case 33 -> 20;
         case 34 -> 30;
         case 35 -> 60;
         case 36 -> 24;
         case 37 -> 17;
         case 38 -> 35;
         case 39 -> 56;
         case 40 -> 10;
         case 41 -> 6;
         case 42 -> 14;
         case 43 -> 22;
         case 44 -> 34;
         case 45 -> 41;
         case 46 -> 0;
         case 47 -> 39;
         case 48 -> 18;
         case 49 -> 1;
         case 50 -> 21;
         case 51 -> 47;
         case 52 -> 36;
         case 53 -> 59;
         case 54 -> 54;
         case 55 -> 61;
         case 56 -> 57;
         case 57 -> 45;
         case 58 -> 31;
         case 59 -> 50;
         case 60 -> 58;
         case 61 -> 25;
         case 62 -> 38;
         default -> 33;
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
      g[0] = "w\u0010\u000b\u000e";
      g[1] = int.class;
      i[1] = "java/lang/Integer";
      g[2] = "\u0019Vte<";
      g[3] = "Y0{Q";
      g[4] = "X1,^l@S>=\u0011\rNX59K";
      g[5] = "73VFq\u00075.M-$mc:WR*S=)[HN";
      g[6] = "\u0003`oVb/\u0001}t=\u0013EWinB9{\tzbX]";
      g[7] = "\u0014\u001f*z8\u0000@\u001c\"+_P.\u001c xa\tOF!*39\u0014J.$oXNK|v_";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, CNS.class.getClassLoader());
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
            var12 = b(349254586491438L, 0L);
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
            var23 = b(349254586491438L, 0L);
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
            var23 = b(349254586491438L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 181 && var8 != 'v' && var8 != 'Q' && var8 != 221) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'g') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 211) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 181) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'v') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Q') {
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
         throw new RuntimeException("a/CNS" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
