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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public enum CP {
   FORWARD,
   BACK,
   LEFT,
   RIGHT,
   JUMP,
   SNEAK,
   SPRINT,
   ATTACK,
   USE,
   PICK_ITEM,
   DROP,
   HOTBAR_1,
   HOTBAR_2,
   HOTBAR_3,
   HOTBAR_4,
   HOTBAR_5,
   HOTBAR_6,
   HOTBAR_7,
   HOTBAR_8,
   HOTBAR_9;

   public static final int HOTBAR_SLOTS;
   private static final CP[] F;
   private static final long a = odd.db(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d;
   private static final Object[] e = new Object[12];
   private static final String[] f = new String[12];

   public static CP r(int param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CP.a J
      // 03: ldc2_w 91843075146746
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 6841806188502664764
      // 0b: lload 1
      // 0c: invokedynamic X (JJ)I bsm=a/CP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: iload 0
      // 13: iload 3
      // 14: ifne 28
      // 17: iflt 38
      // 1a: goto 27
      // 1d: ldc2_w 6841687506510855496
      // 20: lload 1
      // 21: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: athrow
      // 27: iload 0
      // 28: sipush 13029
      // 2b: ldc2_w 2902507443218039926
      // 2e: lload 1
      // 2f: lxor
      // 30: invokedynamic k (IJ)I bsm=a/CP.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: if_icmplt 4d
      // 38: new java/lang/IllegalArgumentException
      // 3b: dup
      // 3c: iload 0
      // 3d: pop
      // 3e: aconst_null
      // 3f: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 42: athrow
      // 43: ldc2_w 6841687506510855496
      // 46: lload 1
      // 47: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: getstatic a/CP.F [La/CP;
      // 50: getstatic a/CP.HOTBAR_1 La/CP;
      // 53: invokevirtual a/CP.ordinal ()I
      // 56: iload 0
      // 57: iadd
      // 58: aaload
      // 59: iload 3
      // 5a: ifeq 8e
      // 5d: ldc2_w 6841549812163284886
      // 60: lload 1
      // 61: invokedynamic X (JJ)Z bsm=a/CP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: ifeq 84
      // 69: goto 76
      // 6c: ldc2_w 6841687506510855496
      // 6f: lload 1
      // 70: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: athrow
      // 76: bipush 0
      // 77: goto 85
      // 7a: ldc2_w 6841687506510855496
      // 7d: lload 1
      // 7e: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: athrow
      // 84: bipush 1
      // 85: ldc2_w 6841668121650593330
      // 88: lload 1
      // 89: invokedynamic X (ZJJ)V bsm=a/CP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: areturn
      // try (8 -> 12): 13 java/lang/IllegalArgumentException
      // try (18 -> 31): 31 java/lang/IllegalArgumentException
      // try (35 -> 47): 48 java/lang/IllegalArgumentException
      // try (43 -> 54): 54 java/lang/IllegalArgumentException
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var20 = a ^ 59618993914424L;
      long var22 = var20 ^ 52204191320578L;
      a();
      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)(var20 << var13 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var11 = new String[20];
      int var17 = 0;
      String var16 = "\u00adÏ¨I\u0012+q©§ç\u0010äÅ»\u009ee\b\u0013c¦¶\u009càII\u0010íÔÖ\u008e<õ\u008d5·øQ\u0082Ò6õe\u0010%êÀj²x®éé°£üpß\u0092ý\bvc\u009eïÆ¤F\u0087\b`^Ö \u0018y\u0081\u0005\bßùõk\u0097\u0003(°\bHe\u0018\u0083º¢´\u0017\b-Û²z9=\u0095¦\b\t\u0089y7×K\u0013}\bû$3µ\u0000\u0081\u000e«\u0010ó.\u008aYÆ0Í\u0015:´\u000em\u0091\u0088V£\u0010\u0089\u0004\u0013A§x\u0007\u0099óBËWà§)P\bÙvúZúTzÿ\u0010F¢ò\u001cÈ\u001bd\u0095ííì+\u0092G'í\u0010ÍS\u009f\u0095\u00839\u0093G\u0085\u008e\fbDÅÛ?\b\u0015à\u009d\u001b\u0012¨ |\u0010ÊªoDy\"û1¡fÓ\fÿyá\u0081";
      int var18 = "\u00adÏ¨I\u0012+q©§ç\u0010äÅ»\u009ee\b\u0013c¦¶\u009càII\u0010íÔÖ\u008e<õ\u008d5·øQ\u0082Ò6õe\u0010%êÀj²x®éé°£üpß\u0092ý\bvc\u009eïÆ¤F\u0087\b`^Ö \u0018y\u0081\u0005\bßùõk\u0097\u0003(°\bHe\u0018\u0083º¢´\u0017\b-Û²z9=\u0095¦\b\t\u0089y7×K\u0013}\bû$3µ\u0000\u0081\u000e«\u0010ó.\u008aYÆ0Í\u0015:´\u000em\u0091\u0088V£\u0010\u0089\u0004\u0013A§x\u0007\u0099óBËWà§)P\bÙvúZúTzÿ\u0010F¢ò\u001cÈ\u001bd\u0095ííì+\u0092G'í\u0010ÍS\u009f\u0095\u00839\u0093G\u0085\u008e\fbDÅÛ?\b\u0015à\u009d\u001b\u0012¨ |\u0010ÊªoDy\"û1¡fÓ\fÿyá\u0081"
         .length();
      char var15 = 16;
      int var26 = -1;

      label54:
      while (true) {
         String var27 = var16.substring(++var26, var26 + var15);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var12.doFinal(var27.getBytes("ISO-8859-1"));
            String var38 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var11[var17++] = var38;
                  if ((var26 += var15) >= var18) {
                     d = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[16];
                     int var3 = 0;
                     String var4 = "x\u0080×KV>\"8\u0095¿K\n¼\u009eU²Û\u008c\u0005\u0007\u0080\u0004a¨¥\u0003MEºb\u0097\u0088\u0011t\u000f\u0080\u0011\u0019e\bÊ°ïÆú×\u0015\u0086\u00ad\u000fLìrÙN/\u0098\u0004ù¥)7ÐÐ\u008e ¼\u001d\u00953vHB\u0014ùZÓÄ:mÞ\u0000ì¤Ìÿø8º\u009dö\u008b?H\u000eùkHW\u001e\u009eMåK°ýÑ\r<Æ í";
                     int var5 = "x\u0080×KV>\"8\u0095¿K\n¼\u009eU²Û\u008c\u0005\u0007\u0080\u0004a¨¥\u0003MEºb\u0097\u0088\u0011t\u000f\u0080\u0011\u0019e\bÊ°ïÆú×\u0015\u0086\u00ad\u000fLìrÙN/\u0098\u0004ù¥)7ÐÐ\u008e ¼\u001d\u00953vHB\u0014ùZÓÄ:mÞ\u0000ì¤Ìÿø8º\u009dö\u008b?H\u000eùkHW\u001e\u009eMåK°ýÑ\r<Æ í"
                        .length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var30 = var6;
                        var10001 = var3++;
                        long var42 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var45 = -1;

                        while (true) {
                           long var8 = var42;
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
                           long var47 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var45) {
                              case 0:
                                 var30[var10001] = var47;
                                 if (var2 >= var5) {
                                    b = var6;
                                    c = new ConcurrentHashMap();
                                    HOTBAR_SLOTS = a<"k">(23203, var20 ^ 6583191988059401717L);
                                    FORWARD = new CP();
                                    BACK = new CP();
                                    LEFT = new CP();
                                    RIGHT = new CP();
                                    JUMP = new CP();
                                    SNEAK = new CP();
                                    SPRINT = new CP();
                                    ATTACK = new CP();
                                    USE = new CP();
                                    PICK_ITEM = new CP();
                                    DROP = new CP();
                                    HOTBAR_1 = new CP();
                                    HOTBAR_2 = new CP();
                                    HOTBAR_3 = new CP();
                                    HOTBAR_4 = new CP();
                                    HOTBAR_5 = new CP();
                                    HOTBAR_6 = new CP();
                                    HOTBAR_7 = new CP();
                                    HOTBAR_8 = new CP();
                                    HOTBAR_9 = new CP();
                                    F = values();
                                    return;
                                 }
                                 break;
                              default:
                                 var30[var10001] = var47;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "\u008cáf æ\u0015ôT{\u0003~¯\u000f\u008e²b";
                                 var5 = "\u008cáf æ\u0015ôT{\u0003~¯\u000f\u008e²b".length();
                                 var2 = 0;
                           }

                           byte var36 = var2;
                           var2 += 8;
                           var7 = var4.substring(var36, var2).getBytes("ISO-8859-1");
                           var30 = var6;
                           var10001 = var3++;
                           var42 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var45 = 0;
                        }
                     }
                  }

                  var15 = var16.charAt(var26);
                  break;
               default:
                  var11[var17++] = var38;
                  if ((var26 += var15) < var18) {
                     var15 = var16.charAt(var26);
                     continue label54;
                  }

                  var16 = "\u000f(Õ\u0006è'ª»È[r\r?â¼Â\u0010Ç\u0088íõ\u0083Gö*jü\u001eÄèÌ+3";
                  var18 = "\u000f(Õ\u0006è'ª»È[r\r?â¼Â\u0010Ç\u0088íõ\u0083Gö*jü\u001eÄèÌ+3".length();
                  var15 = 16;
                  var26 = -1;
            }

            var27 = var16.substring(++var26, var26 + var15);
            var10001 = 0;
         }
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 10338;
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
         throw new RuntimeException("a/CP", var15);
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
         throw new RuntimeException("a/CP" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 30;
         case 1 -> 56;
         case 2 -> 33;
         case 3 -> 16;
         case 4 -> 18;
         case 5 -> 12;
         case 6 -> 11;
         case 7 -> 5;
         case 8 -> 58;
         case 9 -> 27;
         case 10 -> 53;
         case 11 -> 29;
         case 12 -> 32;
         case 13 -> 54;
         case 14 -> 13;
         case 15 -> 34;
         case 16 -> 3;
         case 17 -> 47;
         case 18 -> 35;
         case 19 -> 6;
         case 20 -> 19;
         case 21 -> 4;
         case 22 -> 28;
         case 23 -> 2;
         case 24 -> 60;
         case 25 -> 62;
         case 26 -> 14;
         case 27 -> 39;
         case 28 -> 59;
         case 29 -> 23;
         case 30 -> 15;
         case 31 -> 42;
         case 32 -> 63;
         case 33 -> 40;
         case 34 -> 36;
         case 35 -> 10;
         case 36 -> 43;
         case 37 -> 41;
         case 38 -> 26;
         case 39 -> 44;
         case 40 -> 46;
         case 41 -> 17;
         case 42 -> 49;
         case 43 -> 24;
         case 44 -> 37;
         case 45 -> 51;
         case 46 -> 55;
         case 47 -> 38;
         case 48 -> 52;
         case 49 -> 25;
         case 50 -> 31;
         case 51 -> 48;
         case 52 -> 21;
         case 53 -> 7;
         case 54 -> 0;
         case 55 -> 61;
         case 56 -> 20;
         case 57 -> 45;
         case 58 -> 50;
         case 59 -> 22;
         case 60 -> 8;
         case 61 -> 9;
         case 62 -> 57;
         default -> 1;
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
      e[0] = "\bf\u0004o";
      e[1] = boolean.class;
      f[1] = "java/lang/Boolean";
      e[2] = void.class;
      f[2] = "java/lang/Void";
      e[3] = "w\\+\u0006";
      e[4] = ":\u0014\u0002l\f]1\u001b\u0013#k]<\u0010\u0013lNp\"\u0012\u0001`G_$0\fnGA$\u001c\u001bc";
      e[5] = "=(;\u0004";
      e[6] = int.class;
      f[6] = "java/lang/Integer";
      e[7] = "kn:\r0R`a+BQ\\kj/\u0018";
      e[8] = "p*\u000bh\u007f!-m\u001eVVSw.\u000f'um7~\u0011h\u001f";
      e[9] = "x\u0007d]BQ%@qcZ#\u007f\u0003`\u0012H\u001d?S~]\"\u001a4H|\u000fO\u001d-V\u007fc";
      e[10] = "3\u0019[[q#5\\BF\u0017q\t\u0019I\u0007&ys^KRi\u00182I\u001e\nvbuKKE\u0017";
      e[11] = "\u001bj,\u0004Q(\\l,Z!\u0005'jy\u0014Q*\u001amy\u0007PL";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, CP.class.getClassLoader());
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
            var12 = b(502489386507997L, 0L);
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
            var23 = b(502489386507997L, 0L);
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
            var23 = b(502489386507997L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 163 && var8 != 217 && var8 != 'c' && var8 != 'm') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'K') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'X') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 163) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 217) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'c') {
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
         throw new RuntimeException("a/CP" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
