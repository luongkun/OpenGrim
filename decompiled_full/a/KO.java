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

public enum KO {
   l,
   O,
   s,
   T,
   q,
   B,
   N,
   v,
   Z,
   r,
   S,
   x,
   n,
   d,
   u,
   k,
   e,
   R,
   h;

   private final int t;
   private static final long a = odd.RO(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map f;
   private static final Object[] g = new Object[12];
   private static final String[] i = new String[12];

   KO(int var3) {
      this.t = var3;
   }

   public int b() {
      return this.t;
   }

   public static KO i(int param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/KO.a J
      // 03: ldc2_w 49555286042086
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -7486926863013800290
      // 0b: lload 1
      // 0c: invokedynamic i (JJ)[I bsm=a/KO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: ldc2_w -7486717766584050710
      // 14: lload 1
      // 15: invokedynamic i (JJ)[La/KO; bsm=a/KO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: astore 4
      // 1c: astore 3
      // 1d: aload 4
      // 1f: arraylength
      // 20: istore 5
      // 22: bipush 0
      // 23: istore 6
      // 25: iload 6
      // 27: iload 5
      // 29: if_icmpge 61
      // 2c: aload 4
      // 2e: iload 6
      // 30: aaload
      // 31: astore 7
      // 33: aload 3
      // 34: ifnull 5d
      // 37: aload 7
      // 39: getfield a/KO.t I
      // 3c: iload 0
      // 3d: if_icmpne 5a
      // 40: goto 4d
      // 43: ldc2_w -7486826102290314351
      // 46: lload 1
      // 47: invokedynamic i (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/KO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: aload 7
      // 4f: areturn
      // 50: ldc2_w -7486826102290314351
      // 53: lload 1
      // 54: invokedynamic i (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/KO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: iinc 6 1
      // 5d: aload 3
      // 5e: ifnonnull 25
      // 61: new java/lang/IllegalArgumentException
      // 64: dup
      // 65: iload 0
      // 66: pop
      // 67: aconst_null
      // 68: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 6b: athrow
      // try (24 -> 30): 31 java/lang/IllegalArgumentException
      // try (26 -> 37): 37 java/lang/IllegalArgumentException
   }

   public boolean W() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/KO.a J
      // 03: ldc2_w 87906679052937
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -1768096826400708111
      // 0b: lload 1
      // 0c: invokedynamic i (JJ)[I bsm=a/KO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnull 38
      // 17: getstatic a/KO.O La/KO;
      // 1a: if_acmpeq 4c
      // 1d: goto 2a
      // 20: ldc2_w -1768206351545830146
      // 23: lload 1
      // 24: invokedynamic i (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/KO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: goto 38
      // 2e: ldc2_w -1768206351545830146
      // 31: lload 1
      // 32: invokedynamic i (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/KO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: getstatic a/KO.l La/KO;
      // 3b: if_acmpeq 4c
      // 3e: bipush 1
      // 3f: goto 4d
      // 42: ldc2_w -1768206351545830146
      // 45: lload 1
      // 46: invokedynamic i (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/KO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: bipush 0
      // 4d: ireturn
      // try (8 -> 13): 14 java/lang/IllegalArgumentException
      // try (11 -> 19): 20 java/lang/IllegalArgumentException
      // try (24 -> 28): 28 java/lang/IllegalArgumentException
   }

   public boolean h() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/KO.a J
      // 03: ldc2_w 43812087320828
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -1368217536651992188
      // 0b: lload 1
      // 0c: invokedynamic i (JJ)[I bsm=a/KO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnull 38
      // 17: getstatic a/KO.k La/KO;
      // 1a: if_acmpeq 96
      // 1d: goto 2a
      // 20: ldc2_w -1368116156857876853
      // 23: lload 1
      // 24: invokedynamic i (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/KO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: goto 38
      // 2e: ldc2_w -1368116156857876853
      // 31: lload 1
      // 32: invokedynamic i (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/KO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: aload 3
      // 39: ifnull 5d
      // 3c: getstatic a/KO.e La/KO;
      // 3f: if_acmpeq 96
      // 42: goto 4f
      // 45: ldc2_w -1368116156857876853
      // 48: lload 1
      // 49: invokedynamic i (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/KO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: aload 0
      // 50: goto 5d
      // 53: ldc2_w -1368116156857876853
      // 56: lload 1
      // 57: invokedynamic i (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/KO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: aload 3
      // 5e: ifnull 82
      // 61: getstatic a/KO.R La/KO;
      // 64: if_acmpeq 96
      // 67: goto 74
      // 6a: ldc2_w -1368116156857876853
      // 6d: lload 1
      // 6e: invokedynamic i (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/KO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: athrow
      // 74: aload 0
      // 75: goto 82
      // 78: ldc2_w -1368116156857876853
      // 7b: lload 1
      // 7c: invokedynamic i (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/KO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: athrow
      // 82: getstatic a/KO.h La/KO;
      // 85: if_acmpeq 96
      // 88: bipush 1
      // 89: goto 97
      // 8c: ldc2_w -1368116156857876853
      // 8f: lload 1
      // 90: invokedynamic i (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/KO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: athrow
      // 96: bipush 0
      // 97: ireturn
      // try (8 -> 13): 14 java/lang/IllegalArgumentException
      // try (11 -> 19): 20 java/lang/IllegalArgumentException
      // try (24 -> 28): 29 java/lang/IllegalArgumentException
      // try (26 -> 34): 35 java/lang/IllegalArgumentException
      // try (39 -> 43): 44 java/lang/IllegalArgumentException
      // try (41 -> 49): 50 java/lang/IllegalArgumentException
      // try (54 -> 58): 58 java/lang/IllegalArgumentException
   }

   public boolean Q() {
      try {
         if (this != l) {
            return true;
         }
      } catch (IllegalArgumentException var1) {
         throw a(var1);
      }

      return false;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var20 = a ^ 3056789815744L;
      long var22 = var20 ^ 60077944009187L;
      a();
      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)(var20 << var13 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var11 = new String[19];
      int var17 = 0;
      String var16 = "¨\u0089\u0099A\u001b\u0096\u00188\u0010*0píÈ\u0010\u008c\u009aQÇ\u0082Æ}\u0002æñ\b¨\u000eEÔ3þ\u009c^\b.#H\u0001e{Iá\u0010yVP[[¥Ì\u0097\u001b\u00887±C.Ë0\u0010lA\u0098®¨\u0091ÀÝ\u0010`\u0083¦V=\u0083×\u0010\u008c¨F\u0000\u008eá<\u009b°b)âÐ4\b5\bi\u0099Þ`ÅÁÞª\u0010h:RiôÄþ\u008b<¿§p%[\u008b\u0005\u0010\u001c´Í%\u001b\fæ\u001e`é/\r`/½í\u0010üI9/@\u0097G\u000fG¯P·ê?Å\u008d\u0010Ê-\u007f4Ñ|¸Ò\u001f\u001be[í<@+\u0010\u0099\b\u001a\u0097\u009eÁû\u0081\nÕ¸îå^\u001fS\b\nÅ\tÞGõ\u001eº\u0010ß\u0002Í®Ý&Då\u0018puh\u0000¤{¤\u0010-ýLH\n\u0081±\u001f\u008f\u000b×Ã\u0005 àN\b\u0012¤àÍ@ª\u0005N";
      int var18 = "¨\u0089\u0099A\u001b\u0096\u00188\u0010*0píÈ\u0010\u008c\u009aQÇ\u0082Æ}\u0002æñ\b¨\u000eEÔ3þ\u009c^\b.#H\u0001e{Iá\u0010yVP[[¥Ì\u0097\u001b\u00887±C.Ë0\u0010lA\u0098®¨\u0091ÀÝ\u0010`\u0083¦V=\u0083×\u0010\u008c¨F\u0000\u008eá<\u009b°b)âÐ4\b5\bi\u0099Þ`ÅÁÞª\u0010h:RiôÄþ\u008b<¿§p%[\u008b\u0005\u0010\u001c´Í%\u001b\fæ\u001e`é/\r`/½í\u0010üI9/@\u0097G\u000fG¯P·ê?Å\u008d\u0010Ê-\u007f4Ñ|¸Ò\u001f\u001be[í<@+\u0010\u0099\b\u001a\u0097\u009eÁû\u0081\nÕ¸îå^\u001fS\b\nÅ\tÞGõ\u001eº\u0010ß\u0002Í®Ý&Då\u0018puh\u0000¤{¤\u0010-ýLH\n\u0081±\u001f\u008f\u000b×Ã\u0005 àN\b\u0012¤àÍ@ª\u0005N"
         .length();
      char var15 = '\b';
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
                     f = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[14];
                     int var3 = 0;
                     String var4 = "¹!lYÿ\u0013\u0080¸m<\u0019síãÁó\u001bä\u008e½\u0096äªi\u0016»ö4óÓ²¥uEká k\u0099È)\u001e\u0011\u0094\tKÎÈ\u0013V\u001b\u0003\u009dùqân\u0092ERÍ\"?I!\u0096ÿê¦,×¯1\u0004m%°[°¦\u008döZ]áº°\u009b{\u0082§èH\tÚ\u0001";
                     int var5 = "¹!lYÿ\u0013\u0080¸m<\u0019síãÁó\u001bä\u008e½\u0096äªi\u0016»ö4óÓ²¥uEká k\u0099È)\u001e\u0011\u0094\tKÎÈ\u0013V\u001b\u0003\u009dùqân\u0092ERÍ\"?I!\u0096ÿê¦,×¯1\u0004m%°[°¦\u008döZ]áº°\u009b{\u0082§èH\tÚ\u0001"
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
                                    l = new KO(0);
                                    O = new KO(1);
                                    s = new KO(2);
                                    T = new KO(3);
                                    q = new KO(4);
                                    B = new KO(5);
                                    N = new KO(a<"d">(28366, 6044077786282912568L ^ var20));
                                    v = new KO(a<"d">(5550, 6358802379257057372L ^ var20));
                                    Z = new KO(a<"d">(15904, 4162915198644173776L ^ var20));
                                    r = new KO(a<"d">(32615, 4404552712236890768L ^ var20));
                                    S = new KO(a<"d">(29019, 5909575482779595937L ^ var20));
                                    x = new KO(a<"d">(7680, 1862010314383498237L ^ var20));
                                    n = new KO(a<"d">(25147, 8750034435406882766L ^ var20));
                                    d = new KO(a<"d">(2382, 7648941352249920690L ^ var20));
                                    u = new KO(a<"d">(31073, 7191153014448454805L ^ var20));
                                    k = new KO(a<"d">(27643, 4018469776251022848L ^ var20));
                                    e = new KO(a<"d">(2586, 4454620488810074089L ^ var20));
                                    R = new KO(a<"d">(28751, 8643723009644656062L ^ var20));
                                    h = new KO(a<"d">(492, 8315427789674513427L ^ var20));
                                    return;
                                 }
                                 break;
                              default:
                                 var30[var10001] = var47;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "é¥\u0091I²8¯n#+ÝÑ<\u0004C\u008b";
                                 var5 = "é¥\u0091I²8¯n#+ÝÑ<\u0004C\u008b".length();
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

                  var16 = ";·b5õ5l´\u0010,Ç&PQÌ\u008d/mp\u009c\u0081:¸\u008dp";
                  var18 = ";·b5õ5l´\u0010,Ç&PQÌ\u008d/mp\u009c\u0081:¸\u008dp".length();
                  var15 = '\b';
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 14794;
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
         throw new RuntimeException("a/KO", var15);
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
         throw new RuntimeException("a/KO" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 34;
         case 1 -> 50;
         case 2 -> 9;
         case 3 -> 7;
         case 4 -> 3;
         case 5 -> 12;
         case 6 -> 41;
         case 7 -> 33;
         case 8 -> 0;
         case 9 -> 47;
         case 10 -> 5;
         case 11 -> 43;
         case 12 -> 59;
         case 13 -> 44;
         case 14 -> 29;
         case 15 -> 35;
         case 16 -> 17;
         case 17 -> 30;
         case 18 -> 60;
         case 19 -> 23;
         case 20 -> 11;
         case 21 -> 26;
         case 22 -> 63;
         case 23 -> 39;
         case 24 -> 48;
         case 25 -> 8;
         case 26 -> 62;
         case 27 -> 21;
         case 28 -> 52;
         case 29 -> 28;
         case 30 -> 25;
         case 31 -> 13;
         case 32 -> 10;
         case 33 -> 53;
         case 34 -> 6;
         case 35 -> 24;
         case 36 -> 16;
         case 37 -> 45;
         case 38 -> 49;
         case 39 -> 57;
         case 40 -> 15;
         case 41 -> 46;
         case 42 -> 36;
         case 43 -> 40;
         case 44 -> 2;
         case 45 -> 22;
         case 46 -> 19;
         case 47 -> 58;
         case 48 -> 31;
         case 49 -> 14;
         case 50 -> 61;
         case 51 -> 27;
         case 52 -> 1;
         case 53 -> 32;
         case 54 -> 54;
         case 55 -> 38;
         case 56 -> 56;
         case 57 -> 55;
         case 58 -> 51;
         case 59 -> 37;
         case 60 -> 18;
         case 61 -> 4;
         case 62 -> 20;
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

      i[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      g[0] = "[\u0000+r";
      g[1] = "57_g-B>8N(JB33Ngoo-1\\kf@+\u0013Qef^+?Fh";
      g[2] = "~GT\u0011";
      g[3] = "{'";
      g[4] = "sDv5D*\u0006d}:Uegjv1Q?\u0013";
      g[5] = "R\u0006DDyQ2";
      g[6] = "\u00147|pr\u0014t";
      g[7] = "I0=\u0005\u0005PB?,Jd^I4(\u0010";
      g[8] = "*z\u001cF\u0003,2i\u0010~\u001aV1i\fAH';\u007fB~\u0001&<&H\u000f\u000b0r\u0019";
      g[9] = "l\u000f\tK{\u0015iUE_\u001a\nUW\u0005T\u007f\n2\u0004\u0007Z`r";
      g[10] = "wDw\r\u000f\u0013oW{5\u0001\u0000zZuN\u007fUb\u001acE\u001f\u001by\u001dt5";
      g[11] = "c+4\u0011Fq{88)P\u000b03<I\neaskU67vu YVymr7)";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, KO.class.getClassLoader());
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
            var12 = b(525907976693986L, 0L);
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
            var23 = b(525907976693986L, 0L);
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
            var23 = b(525907976693986L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'V' && var8 != 229 && var8 != 193 && var8 != 'd') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 209) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'i') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'V') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 229) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 193) {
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
         throw new RuntimeException("a/KO" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
