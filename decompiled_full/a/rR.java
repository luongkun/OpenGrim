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
import lombok.Generated;

public class rR extends rK<bu> {
   private static final vQ f;
   private boolean Y;
   private float e;
   private final Le h;
   private static final long a = odd.oD(MethodHandles.lookup().lookupClass());
   private static final long[] o;
   private static final ConcurrentMap p;
   private static final Map t = new HashMap(13);
   private static final Object[] z = new Object[13];
   private static final String[] A = new String[13];

   public rR(bu var1, N9 var2) {
      long var3 = a ^ 60889906668370L;
      super(var1, var2);
      this.Y = (boolean)b<"a">(707, 2134352215759028332L ^ var3);
      this.h = this.I.e(0.0F);
   }

   public float M(float var1) {
      this.h.s(var1, f);
      return this.h.D();
   }

   public <T extends rR> T K(float var1) {
      this.e = var1;
      return (T)this;
   }

   public <T extends rR> T O() {
      this.r.M(this);
      return (T)this;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public <T extends rR> T J() {
      long var1 = a ^ 87398448671697L;
      AY[] var3 = e<"z">(571022127424800989L, var1);
      int var4;
      int var10000 = var4 = this.r.k(this);

      label108: {
         int var5;
         label113: {
            label106: {
               label114: {
                  try {
                     if (var3 == null) {
                        break label106;
                     }

                     if (var10000 != 0) {
                        break label114;
                     }
                  } catch (Pl var17) {
                     throw e<"z">(var17, 571063790475930411L, var1);
                  }

                  var5 = var4 ^ b<"a">(31827, 475758814268831323L ^ var1);

                  try {
                     if (var3 != null) {
                        break label113;
                     }
                  } catch (Pl var16) {
                     throw e<"z">(var16, 571063790475930411L, var1);
                  }
               }

               try {
                  var10000 = var4 ^ b<"a">(24649, 2185066612138945122L ^ var1);
               } catch (Pl var11) {
                  throw e<"z">(var11, 571063790475930411L, var1);
               }
            }

            var5 = var10000;

            try {
               if (var3 == null) {
                  break label108;
               }
            } catch (Pl var12) {
               throw e<"z">(var12, 571063790475930411L, var1);
            }
         }

         label94:
         while (true) {
            switch (var5 ^ var4 ^ b<"a">(24649, 2185066612138945122L ^ var1)) {
               case 0:
                  var10000 = this.Y;
                  if (var3 != null) {
                     var4 = this.Y;
                     if (!this.Y) {
                        var5 = var4 ^ b<"a">(19393, 6504353158610551233L ^ var1);

                        try {
                           if (var3 != null) {
                              break;
                           }
                        } catch (Pl var15) {
                           throw e<"z">(var15, 571063790475930411L, var1);
                        }
                     }

                     try {
                        var10000 = var4 ^ b<"a">(22768, 1294046419188323030L ^ var1);
                     } catch (Pl var10) {
                        throw e<"z">(var10, 571063790475930411L, var1);
                     }
                  }

                  var5 = var10000;

                  try {
                     if (var3 != null) {
                        break;
                     }
                  } catch (Pl var14) {
                     throw e<"z">(var14, 571063790475930411L, var1);
                  }
               case 1:
                  try {
                     int[] var21 = new int[b<"a">(528, 1540204243765905454L ^ var1)];
                     var21[0] = b<"a">(2883, 9181778161264607596L ^ var1);
                     var21[1] = b<"a">(12983, 797740198877558968L ^ var1);
                     var21[2] = b<"a">(10597, 6705568437190878051L ^ var1);
                     var21[3] = b<"a">(1133, 8941561059355250247L ^ var1);
                     var21[4] = b<"a">(18767, 4010213003787699059L ^ var1);
                     var21[5] = b<"a">(5685, 5593309784413756456L ^ var1);
                     var21[b<"a">(260, 4404716762596068123L ^ var1)] = b<"a">(31720, 7587950294626939370L ^ var1);
                     var21[b<"a">(21545, 2566060169180487228L ^ var1)] = b<"a">(5685, 5593309784413756456L ^ var1);
                     var21[b<"a">(4794, 4161649901649877138L ^ var1)] = b<"a">(20178, 8162184152987567341L ^ var1);
                     var21[b<"a">(21621, 6976083442543205976L ^ var1)] = b<"a">(5685, 5593309784413756456L ^ var1);
                     var21[b<"a">(19758, 7210887835579385607L ^ var1)] = b<"a">(27284, 8395652546179637428L ^ var1);
                     var21[b<"a">(149, 2486975422349429389L ^ var1)] = b<"a">(18746, 1045628119898489646L ^ var1);
                     var21[b<"a">(5316, 8746395224380432074L ^ var1)] = b<"a">(18767, 4010213003787699059L ^ var1);
                     var21[b<"a">(27460, 7778106531023462720L ^ var1)] = b<"a">(26315, 930145851734535386L ^ var1);
                     var21[b<"a">(13805, 856713582708686835L ^ var1)] = b<"a">(29032, 7082204956695378797L ^ var1);
                     var21[b<"a">(28849, 5817518283999820464L ^ var1)] = b<"a">(27284, 8395652546179637428L ^ var1);
                     var21[b<"a">(4293, 318534186314226407L ^ var1)] = b<"a">(27284, 8395652546179637428L ^ var1);
                     var21[b<"a">(31300, 3616615628900708447L ^ var1)] = b<"a">(25481, 1605368417049389443L ^ var1);
                     var21[b<"a">(16096, 2847179469750957262L ^ var1)] = b<"a">(18746, 1045628119898489646L ^ var1);
                     var21[b<"a">(5349, 8040895160396177126L ^ var1)] = b<"a">(18767, 4010213003787699059L ^ var1);
                     var21[b<"a">(3780, 3470808415465391299L ^ var1)] = b<"a">(25700, 4413107930141994563L ^ var1);
                     var21[b<"a">(31769, 4574344745157801508L ^ var1)] = b<"a">(5685, 5593309784413756456L ^ var1);
                     var21[b<"a">(20924, 3194820717517740953L ^ var1)] = b<"a">(18767, 4010213003787699059L ^ var1);
                     var21[b<"a">(24969, 3312499920364710788L ^ var1)] = b<"a">(30518, 435056150192897301L ^ var1);
                     var21[b<"a">(28996, 2575923462628555607L ^ var1)] = b<"a">(27284, 8395652546179637428L ^ var1);
                     var21[b<"a">(22611, 3541007302975033970L ^ var1)] = b<"a">(1133, 8941561059355250247L ^ var1);
                     var21[b<"a">(26099, 7391581681601884131L ^ var1)] = b<"a">(5685, 5593309784413756456L ^ var1);
                     var21[b<"a">(19324, 7167100301525287270L ^ var1)] = b<"a">(31720, 7587950294626939370L ^ var1);
                     var21[b<"a">(6075, 6841256051519184311L ^ var1)] = b<"a">(5685, 5593309784413756456L ^ var1);
                     var21[b<"a">(10744, 4226236693199512558L ^ var1)] = b<"a">(26315, 930145851734535386L ^ var1);
                     var21[b<"a">(24130, 2252820089650254942L ^ var1)] = b<"a">(18746, 1045628119898489646L ^ var1);
                     var21[b<"a">(15531, 3789625812249966258L ^ var1)] = b<"a">(5685, 5593309784413756456L ^ var1);
                     var21[b<"a">(18767, 4010213003787699059L ^ var1)] = b<"a">(26679, 1893581794042323488L ^ var1);
                     var21[b<"a">(25948, 4470648418028269432L ^ var1)] = b<"a">(25948, 4470648418028269432L ^ var1);
                     sm.o(N9.N(var21));
                     return (T)this;
                  } catch (Pl var8) {
                     throw e<"z">(var8, 571063790475930411L, var1);
                  }
               case 4:
                  break label94;
               case 5:
                  var10000 = this.r.S().size();
                  int var10002 = this.r.X();
                  int var10001 = var10000;
                  var10000 = var10002;
                  if (var3 != null) {
                     if ((var4 = var10000) > var10002) {
                        var5 = var4 ^ b<"a">(16554, 4217562149763254945L ^ var1);

                        try {
                           if (var3 != null) {
                              break;
                           }
                        } catch (Pl var13) {
                           throw e<"z">(var13, 571063790475930411L, var1);
                        }
                     }

                     try {
                        var10000 = var4;
                        var10001 = b<"a">(31891, 6460538881631336065L ^ var1);
                     } catch (Pl var9) {
                        throw e<"z">(var9, 571063790475930411L, var1);
                     }
                  }

                  var5 = var10000 ^ var10001;
                  if (var3 != null) {
                     break;
                  }
               case 2:
                  this.r.k(this);
               case 3:
                  try {
                     if (!e<"z">(570882320521602732L, var1)) {
                        e<"z">(new AY[2], 571252726046995300L, var1);
                     }

                     return (T)this;
                  } catch (Pl var7) {
                     throw e<"z">(var7, 571063790475930411L, var1);
                  }
               default:
                  throw null;
            }
         }
      }

      try {
         this.r.M(this);
         return (T)this;
      } catch (Pl var6) {
         throw e<"z">(var6, 571063790475930411L, var1);
      }
   }

   public <T extends rR> T u() {
      long var1 = a ^ 14334771652109L;
      this.Y = (boolean)b<"a">(15765, 5851015714163145280L ^ var1);
      return (T)this;
   }

   @Override
   public boolean P() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/rR.a J
      // 03: ldc2_w 113777084490795
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4028885899834833113
      // 0b: lload 1
      // 0c: invokedynamic z (JJ)[La/AY; bsm=a/rR.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnull 38
      // 17: getfield a/rR.G Z
      // 1a: ifeq 5a
      // 1d: goto 2a
      // 20: ldc2_w -4028756314616290095
      // 23: lload 1
      // 24: invokedynamic z (Ljava/lang/Object;JJ)La/Pl; bsm=a/rR.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: goto 38
      // 2e: ldc2_w -4028756314616290095
      // 31: lload 1
      // 32: invokedynamic z (Ljava/lang/Object;JJ)La/Pl; bsm=a/rR.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: getfield a/rR.r La/bP;
      // 3b: checkcast a/bu
      // 3e: aload 0
      // 3f: invokevirtual a/bu.k (La/rR;)Z
      // 42: aload 3
      // 43: ifnull 57
      // 46: ifeq 5a
      // 49: goto 56
      // 4c: ldc2_w -4028756314616290095
      // 4f: lload 1
      // 50: invokedynamic z (Ljava/lang/Object;JJ)La/Pl; bsm=a/rR.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: bipush 1
      // 57: goto 5b
      // 5a: bipush 0
      // 5b: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 19): 20 a/Pl
      // try (24 -> 31): 32 a/Pl
   }

   @Generated
   public float c() {
      return this.e;
   }

   static {
      long var18 = a ^ 111856521970106L;
      a();
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var18 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var18 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var13 = new long[52];
      int var10 = 0;
      String var11 = "EAÆû\u001cro±´É\u001aÏ\u0084oÕÄ\u0015è-sÞÝ¬\u0099Ñ\u0080d\u0088×®\u0092¼f¸;ó>*\u0083oÃ\b¯ìôºâVò\u008e\u0083åÄý,ëSü\r\u0091+\u0016\bd$ªgù<²¨\u007fÁ#&\u0087fþ\u0018\u0011¨Êé¤\u0082,*?\t\u0003\u0018ÈMRx\u0018DËY\u0088f¥\u0098G\u0096µMwéé\u0016~ó\rº\u0099\b\u008f°E`/s`5\u00905§öL$e<\u0085+\u0002\"ùä÷}ô\u008e\u000f\u0091O\u0001\u008aç\u008bñ\bð&ó\tÙ{$¯6ó#\u0088tDïÔ_uQæH%¹mG-\u0088Uµrþ¯à\u0099\u0086Bà.EæÀÒÅb\u001c!×C±K\u0097¿g¤\u0006§\u008f\u0085³?l§£\u0090\u001có,·\u0094\t¯\u008bÖá±ã®E²¡I¥:PA¤\bÊ\u0088\u000e9£a.£ê*\u00ad?Àf°)\u009fGf<\u0098é\u0011\u001b/\u0097K\u008fs=üË®Ä\u0003Û\u009c\u0016dðÞ\u0095óB&º\féå\u0019$m.Z\u0098À\u0003\u0093Æ½*¡fg\u0002þøÔÙÀE\u0084\u0088\u008b\u0010\bØcü\u008b]õ\u009dð\u009fPoB\u00ad,\u0016\u0083y$JE\u0002\u0016^\u0004*\u0096\u0013Ý\u0091åe¡rYð0XlölÛ/ß×ê\u0018¶ãxú:ÕN;8¾'\u0007\u0094aù\u0090zÒw¢0ûÃ\tý\u0005ÁU\u009e\u008dFF \u0014\u0083=ðï/";
      int var12 = "EAÆû\u001cro±´É\u001aÏ\u0084oÕÄ\u0015è-sÞÝ¬\u0099Ñ\u0080d\u0088×®\u0092¼f¸;ó>*\u0083oÃ\b¯ìôºâVò\u008e\u0083åÄý,ëSü\r\u0091+\u0016\bd$ªgù<²¨\u007fÁ#&\u0087fþ\u0018\u0011¨Êé¤\u0082,*?\t\u0003\u0018ÈMRx\u0018DËY\u0088f¥\u0098G\u0096µMwéé\u0016~ó\rº\u0099\b\u008f°E`/s`5\u00905§öL$e<\u0085+\u0002\"ùä÷}ô\u008e\u000f\u0091O\u0001\u008aç\u008bñ\bð&ó\tÙ{$¯6ó#\u0088tDïÔ_uQæH%¹mG-\u0088Uµrþ¯à\u0099\u0086Bà.EæÀÒÅb\u001c!×C±K\u0097¿g¤\u0006§\u008f\u0085³?l§£\u0090\u001có,·\u0094\t¯\u008bÖá±ã®E²¡I¥:PA¤\bÊ\u0088\u000e9£a.£ê*\u00ad?Àf°)\u009fGf<\u0098é\u0011\u001b/\u0097K\u008fs=üË®Ä\u0003Û\u009c\u0016dðÞ\u0095óB&º\féå\u0019$m.Z\u0098À\u0003\u0093Æ½*¡fg\u0002þøÔÙÀE\u0084\u0088\u008b\u0010\bØcü\u008b]õ\u009dð\u009fPoB\u00ad,\u0016\u0083y$JE\u0002\u0016^\u0004*\u0096\u0013Ý\u0091åe¡rYð0XlölÛ/ß×ê\u0018¶ãxú:ÕN;8¾'\u0007\u0094aù\u0090zÒw¢0ûÃ\tý\u0005ÁU\u009e\u008dFF \u0014\u0083=ðï/"
         .length();
      byte var9 = 0;

      label33:
      while (true) {
         int var10001 = var9;
         var9 += 8;
         byte[] var14 = var11.substring(var10001, var9).getBytes("ISO-8859-1");
         long[] var21 = var13;
         var10001 = var10++;
         long var26 = (var14[0] & 255L) << 56
            | (var14[1] & 255L) << 48
            | (var14[2] & 255L) << 40
            | (var14[3] & 255L) << 32
            | (var14[4] & 255L) << 24
            | (var14[5] & 255L) << 16
            | (var14[6] & 255L) << 8
            | var14[7] & 255L;
         byte var30 = -1;

         while (true) {
            long var15 = var26;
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
            long var33 = (var17[0] & 255L) << 56
               | (var17[1] & 255L) << 48
               | (var17[2] & 255L) << 40
               | (var17[3] & 255L) << 32
               | (var17[4] & 255L) << 24
               | (var17[5] & 255L) << 16
               | (var17[6] & 255L) << 8
               | var17[7] & 255L;
            switch (var30) {
               case 0:
                  var21[var10001] = var33;
                  if (var9 >= var12) {
                     o = var13;
                     p = new ConcurrentHashMap();
                     Cipher var2;
                     var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var18 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var3 = 1; var3 < 8; var3++) {
                        var10003[var3] = (byte)(var18 << var3 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var4 = 3841073573098403847L;
                     byte[] var6 = var2.doFinal(
                        new byte[]{
                           (byte)(var4 >>> 56),
                           (byte)(var4 >>> 48),
                           (byte)(var4 >>> 40),
                           (byte)(var4 >>> 32),
                           (byte)(var4 >>> 24),
                           (byte)(var4 >>> 16),
                           (byte)(var4 >>> 8),
                           (byte)var4
                        }
                     );
                     long var29 = (var6[0] & 255L) << 56
                        | (var6[1] & 255L) << 48
                        | (var6[2] & 255L) << 40
                        | (var6[3] & 255L) << 32
                        | (var6[4] & 255L) << 24
                        | (var6[5] & 255L) << 16
                        | (var6[6] & 255L) << 8
                        | var6[7] & 255L;
                     byte var25 = -1;
                     long var0 = var29;
                     f = vQ.Q(var0, Lx.S);
                     return;
                  }
                  break;
               default:
                  var21[var10001] = var33;
                  if (var9 < var12) {
                     continue label33;
                  }

                  var11 = "c¯\u0080õN^º.¾\u0087n9\u0083\u001cÕ9";
                  var12 = "c¯\u0080õN^º.¾\u0087n9\u0083\u001cÕ9".length();
                  var9 = 0;
            }

            byte var24 = var9;
            var9 += 8;
            var14 = var11.substring(var24, var9).getBytes("ISO-8859-1");
            var21 = var13;
            var10001 = var10++;
            var26 = (var14[0] & 255L) << 56
               | (var14[1] & 255L) << 48
               | (var14[2] & 255L) << 40
               | (var14[3] & 255L) << 32
               | (var14[4] & 255L) << 24
               | (var14[5] & 255L) << 16
               | (var14[6] & 255L) << 8
               | var14[7] & 255L;
            var30 = 0;
         }
      }
   }

   private static Pl b(Pl var0) {
      return var0;
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 19937;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = p.get(var14);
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
      long var5 = o[var3];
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
      Object[] var9 = (Object[])t.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            t.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/rR", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = p.putIfAbsent(var14, var17);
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

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/rR" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (A[var4] != null) {
         return var4;
      }

      Object var5 = z[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 48;
         case 1 -> 34;
         case 2 -> 50;
         case 3 -> 58;
         case 4 -> 17;
         case 5 -> 29;
         case 6 -> 30;
         case 7 -> 53;
         case 8 -> 3;
         case 9 -> 36;
         case 10 -> 21;
         case 11 -> 49;
         case 12 -> 16;
         case 13 -> 35;
         case 14 -> 23;
         case 15 -> 55;
         case 16 -> 56;
         case 17 -> 22;
         case 18 -> 39;
         case 19 -> 14;
         case 20 -> 52;
         case 21 -> 7;
         case 22 -> 59;
         case 23 -> 28;
         case 24 -> 19;
         case 25 -> 51;
         case 26 -> 18;
         case 27 -> 33;
         case 28 -> 41;
         case 29 -> 38;
         case 30 -> 2;
         case 31 -> 5;
         case 32 -> 15;
         case 33 -> 57;
         case 34 -> 1;
         case 35 -> 27;
         case 36 -> 13;
         case 37 -> 63;
         case 38 -> 8;
         case 39 -> 60;
         case 40 -> 45;
         case 41 -> 32;
         case 42 -> 37;
         case 43 -> 44;
         case 44 -> 42;
         case 45 -> 31;
         case 46 -> 25;
         case 47 -> 9;
         case 48 -> 26;
         case 49 -> 0;
         case 50 -> 11;
         case 51 -> 24;
         case 52 -> 6;
         case 53 -> 43;
         case 54 -> 12;
         case 55 -> 62;
         case 56 -> 20;
         case 57 -> 54;
         case 58 -> 47;
         case 59 -> 40;
         case 60 -> 46;
         case 61 -> 61;
         case 62 -> 4;
         default -> 10;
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

      A[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      z[0] = "\u0006Sa\u0019";
      z[1] = "W<\u0010U";
      z[2] = "$J\u0002/";
      z[3] = "8]4R%3X";
      z[4] = "M``\u001d\u001e`-";
      z[5] = void.class;
      A[5] = "java/lang/Void";
      z[6] = "5QHp";
      z[7] = boolean.class;
      A[7] = "java/lang/Boolean";
      z[8] = "\u0019;\u0001\u0002m\u001e\u00124\u0010M\f\u0010\u0019?\u0014\u0017";
      z[9] = "j\u007f04^\r*pf.5|V}f*UH.z$ P5";
      z[10] = "V\u0014]N0D]J\u0014((>G\u0015ZX(\u0003\\\u0012\u0001(>\u0001\u0005Z\u000e\u0015%\u0006^*";
      z[11] = "%\u001b\u0004}~Ex\u000f\u001dx\u001cl\u001c]\u0013'\u007fAn\u0005B~g!";
      z[12] = "'UElR5zA\\i0-\u001e\u0013R6S1lK\u0003oKQ%WBpPofFQl0";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = z[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(A[var4], false, rR.class.getClassLoader());
            z[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = d(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = z[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = A[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            z[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  z[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(620914081379093L, 0L);
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = d(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = z[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = A[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = c(var23, var10, var15, var13, var14);
         if (var26 != null) {
            z[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(620914081379093L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = d(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  z[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(620914081379093L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'p' && var8 != 'T' && var8 != 204 && var8 != 'r') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)z[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'k') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'z') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)z[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'p') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'T') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 204) {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/rR" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
