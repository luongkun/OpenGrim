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

public class AS extends AI {
   private final bZ k;
   private final bZ D;
   private static final long a = odd.cE(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final long[] i;
   private static final ConcurrentMap j;
   private static final Map n;
   private static final Object[] o = new Object[7];
   private static final String[] p = new String[7];

   public AS(xr var1) {
      long var2 = a ^ 93789390124663L;
      long var4 = var2 ^ 98656094722532L;
      int[] var10002 = new int[c<"o">(18553, 639860389300964412L ^ var2)];
      var10002[0] = c<"o">(25704, 7060035974702407723L ^ var2);
      var10002[1] = c<"o">(26716, 1077510504335846422L ^ var2);
      var10002[2] = c<"o">(25043, 1998929606508848516L ^ var2);
      var10002[3] = c<"o">(8915, 8399482831354816149L ^ var2);
      var10002[4] = c<"o">(4952, 3761375393082201880L ^ var2);
      var10002[5] = c<"o">(424, 7516892301481657825L ^ var2);
      var10002[c<"o">(30712, 4275161161410818992L ^ var2)] = c<"o">(25043, 1998929606508848516L ^ var2);
      var10002[c<"o">(18510, 2765079779374107676L ^ var2)] = c<"o">(30938, 8965598107275639945L ^ var2);
      super(var1, N9.N(var10002));
      this.k = new bZ(
         N9.N(
            new int[]{
               c<"o">(19882, 5605630132872972774L ^ var2),
               c<"o">(27268, 473392633567981269L ^ var2),
               c<"o">(3287, 2909148528585394325L ^ var2),
               c<"o">(1297, 8195999194693779804L ^ var2)
            }
         )
      );
      bZ var12 = this.k;
      int[] var10003 = new int[c<"o">(12529, 7501263997605377191L ^ var2)];
      var10003[0] = c<"o">(31288, 7368441775365963391L ^ var2);
      var10003[1] = c<"o">(27268, 473392633567981269L ^ var2);
      var10003[2] = c<"o">(3094, 2013763363004663895L ^ var2);
      var10003[3] = c<"o">(3287, 2909148528585394325L ^ var2);
      var10003[4] = c<"o">(8915, 8399482831354816149L ^ var2);
      var10003[5] = c<"o">(19882, 5605630132872972774L ^ var2);
      var10003[c<"o">(30712, 4275161161410818992L ^ var2)] = c<"o">(27268, 473392633567981269L ^ var2);
      var10003[c<"o">(18510, 2765079779374107676L ^ var2)] = c<"o">(3287, 2909148528585394325L ^ var2);
      var10003[c<"o">(18553, 639860389300964412L ^ var2)] = c<"o">(1297, 8195999194693779804L ^ var2);
      new ri(var12, N9.N(var10003));
      bZ var13 = this.k;
      var10003 = new int[c<"o">(18553, 639860389300964412L ^ var2)];
      var10003[0] = c<"o">(12924, 1457663613226546739L ^ var2);
      var10003[1] = c<"o">(11369, 3375063209482446882L ^ var2);
      var10003[2] = c<"o">(11369, 3375063209482446882L ^ var2);
      var10003[3] = c<"o">(8915, 8399482831354816149L ^ var2);
      var10003[4] = c<"o">(19882, 5605630132872972774L ^ var2);
      var10003[5] = c<"o">(27268, 473392633567981269L ^ var2);
      var10003[c<"o">(30712, 4275161161410818992L ^ var2)] = c<"o">(3287, 2909148528585394325L ^ var2);
      var10003[c<"o">(18510, 2765079779374107676L ^ var2)] = c<"o">(1297, 8195999194693779804L ^ var2);
      new ri(var13, N9.N(var10003));
      this.D = new bZ(
         N9.N(
            new int[]{
               c<"o">(19178, 5643164470410350244L ^ var2),
               c<"o">(31923, 677189507955046647L ^ var2),
               c<"o">(3094, 2013763363004663895L ^ var2),
               c<"o">(3287, 2909148528585394325L ^ var2),
               c<"o">(9520, 6677100707184959840L ^ var2)
            }
         )
      );
      CNb[] var7 = CNb.values();
      AY[] var10000 = d<"Ý">(7106622795284927242L, var2);
      int var8 = var7.length;
      AY[] var6 = var10000;
      int var9 = 0;

      while (true) {
         if (var9 < var8) {
            CNb var10 = var7[var9];

            try {
               new ri(this.D, N9.W(E(new Object[]{var4, var10})));
               if (var6 != null) {
                  break;
               }

               var9++;
               if (var6 == null) {
                  continue;
               }
            } catch (MatchException var11) {
               throw d<"Ý">(var11, 7106444554117544627L, var2);
            }
         }

         this.D.u(CNb.q.ordinal());
         this.u(this.k, this.D);
         break;
      }
   }

   public M3 T() {
      try {
         if (this.k.X() == 0) {
            return M3.i;
         }
      } catch (MatchException var1) {
         throw a(var1);
      }

      return M3.x;
   }

   public CNb J() {
      return CNb.values()[this.D.X()];
   }

   public AS P(M3 var1) {
      bZ var10000;
      byte var10001;
      label16: {
         try {
            var10000 = this.k;
            if (var1 == M3.x) {
               var10001 = 1;
               break label16;
            }
         } catch (MatchException var2) {
            throw a(var2);
         }

         var10001 = 0;
      }

      var10000.u(var10001);
      return this;
   }

   public AS k(CNb param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/AS.a J
      // 03: ldc2_w 61000419983006
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 7671505865386744803
      // 0b: lload 2
      // 0c: invokedynamic Ý (JJ)[La/AY; bsm=a/AS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: getfield a/AS.D La/bZ;
      // 17: aload 1
      // 18: aload 4
      // 1a: ifnonnull 41
      // 1d: ifnonnull 40
      // 20: goto 2d
      // 23: ldc2_w 7671402150525301338
      // 26: lload 2
      // 27: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/AS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: athrow
      // 2d: getstatic a/CNb.q La/CNb;
      // 30: invokevirtual a/CNb.ordinal ()I
      // 33: goto 44
      // 36: ldc2_w 7671402150525301338
      // 39: lload 2
      // 3a: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/AS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: aload 1
      // 41: invokevirtual a/CNb.ordinal ()I
      // 44: invokevirtual a/bZ.u (I)La/bZ;
      // 47: pop
      // 48: aload 0
      // 49: areturn
      // try (8 -> 14): 15 java/lang/MatchException
      // try (13 -> 22): 22 java/lang/MatchException
   }

   private static String E(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;

      try {
         switch (pE.R[((CNb)var0[1]).ordinal()]) {
            case 1:
               return b<"o">(26919, 3940363077909434772L ^ var1);
            case 2:
               return b<"o">(32679, 1473042307564259094L ^ var1);
            case 3:
               return b<"o">(4349, 5331953705392285775L ^ var1);
            case 4:
               return b<"o">(31725, 7677686618526630749L ^ var1);
            default:
               throw new MatchException(null, null);
         }
      } catch (MatchException var3) {
         throw d<"Ý">(var3, 3427897886635210686L, var1);
      }
   }

   @Generated
   public bZ q() {
      return this.k;
   }

   @Generated
   public bZ Q() {
      return this.D;
   }

   static {
      a();
      long var11 = a ^ 75240224489892L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[4];
      int var18 = 0;
      String var17 = "[\u0006{ÝÑ÷\u0015\u0096\u0013wþTf\u0016ÜA\u0010_\u000e\u009d\u0001ZM\"\u0093>9já¼\u0097~Y";
      int var19 = "[\u0006{ÝÑ÷\u0015\u0096\u0013wþTf\u0016ÜA\u0010_\u000e\u009d\u0001ZM\"\u0093>9já¼\u0097~Y".length();
      char var16 = 16;
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var17.substring(++var24, var24 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = b(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     c = var20;
                     d = new ConcurrentHashMap();
                     n = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[22];
                     int var3 = 0;
                     String var4 = "(Q°\u0081\u0096©Ñ¥\u0099ø\u008dt\u0099}Å¨µ\f·Ë6Mï\u0007V2¥\\Â\u009bmP½\u0099\u0004\u009cUC\u0086b|¤\u0006\r\u009e¨Ð®î\u0004y¸_ m9¢Í\u0084n\u0092Ó7{ \u001a®[n'i£\u0014\fñea\u0086å\u0014\u0088¬\u0097¾Ö\u009b\u0014oðr®fÄ\"Óàí=À%h#ëá´½?3\u0095\u00911heCb ª#ô\u0013ì\u0091Ý×w¦Ù9«d©\u0091\u001cVZ\u0086ö{À\u008fÄú°f\u0018\u0090\nH\u0084\u009f¥É94Ú\u0018¥Ü0Ç";
                     int var5 = "(Q°\u0081\u0096©Ñ¥\u0099ø\u008dt\u0099}Å¨µ\f·Ë6Mï\u0007V2¥\\Â\u009bmP½\u0099\u0004\u009cUC\u0086b|¤\u0006\r\u009e¨Ð®î\u0004y¸_ m9¢Í\u0084n\u0092Ó7{ \u001a®[n'i£\u0014\fñea\u0086å\u0014\u0088¬\u0097¾Ö\u009b\u0014oðr®fÄ\"Óàí=À%h#ëá´½?3\u0095\u00911heCb ª#ô\u0013ì\u0091Ý×w¦Ù9«d©\u0091\u001cVZ\u0086ö{À\u008fÄú°f\u0018\u0090\nH\u0084\u009f¥É94Ú\u0018¥Ü0Ç"
                        .length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var40 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var43 = -1;

                        while (true) {
                           long var8 = var40;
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
                           long var45 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var43) {
                              case 0:
                                 var28[var10001] = var45;
                                 if (var2 >= var5) {
                                    i = var6;
                                    j = new ConcurrentHashMap();
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "YEßú\u007f¶HN)\"¯.Ü L\u0016";
                                 var5 = "YEßú\u007f¶HN)\"¯.Ü L\u0016".length();
                                 var2 = 0;
                           }

                           byte var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var40 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var43 = 0;
                        }
                     }
                  }

                  var16 = var17.charAt(var24);
                  break;
               default:
                  var20[var18++] = var36;
                  if ((var24 += var16) < var19) {
                     var16 = var17.charAt(var24);
                     continue label54;
                  }

                  var17 = "!h\u0000;\u0005\u009eKÓ7äÏ\u008bQbî9\u0010\u008ex2Ê\u000bX\u0016]\u0018-k!¤ÚMÙ";
                  var19 = "!h\u0000;\u0005\u009eKÓ7äÏ\u008bQbî9\u0010\u008ex2Ê\u000bX\u0016]\u0018-k!¤ÚMÙ".length();
                  var16 = 16;
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
            var10001 = 0;
         }
      }
   }

   private static MatchException a(MatchException var0) {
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 5921;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = d.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])e.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/AS", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = c[var5].getBytes("ISO-8859-1");
      String var13 = b(((Cipher)var4[0]).doFinal(var9));
      var10000 = d.putIfAbsent(var10, var13);
      if (var10000 == null) {
         var10000 = var13;
      }

      return (String)var10000;
   }

   private static String b(int var0, long var1, String var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("b", 0, var4, var5, var7));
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
         throw new RuntimeException("a/AS" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 9948;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = j.get(var14);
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
      long var5 = i[var3];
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
      Object[] var9 = (Object[])n.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            n.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/AS", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = j.putIfAbsent(var14, var17);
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

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = c(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/AS" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (p[var4] != null) {
         return var4;
      }

      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 10;
         case 1 -> 63;
         case 2 -> 31;
         case 3 -> 9;
         case 4 -> 37;
         case 5 -> 19;
         case 6 -> 61;
         case 7 -> 33;
         case 8 -> 59;
         case 9 -> 13;
         case 10 -> 23;
         case 11 -> 12;
         case 12 -> 55;
         case 13 -> 60;
         case 14 -> 53;
         case 15 -> 25;
         case 16 -> 36;
         case 17 -> 20;
         case 18 -> 41;
         case 19 -> 49;
         case 20 -> 35;
         case 21 -> 2;
         case 22 -> 46;
         case 23 -> 44;
         case 24 -> 56;
         case 25 -> 0;
         case 26 -> 57;
         case 27 -> 16;
         case 28 -> 21;
         case 29 -> 40;
         case 30 -> 58;
         case 31 -> 24;
         case 32 -> 43;
         case 33 -> 39;
         case 34 -> 7;
         case 35 -> 54;
         case 36 -> 38;
         case 37 -> 14;
         case 38 -> 5;
         case 39 -> 6;
         case 40 -> 30;
         case 41 -> 62;
         case 42 -> 42;
         case 43 -> 29;
         case 44 -> 48;
         case 45 -> 17;
         case 46 -> 51;
         case 47 -> 34;
         case 48 -> 32;
         case 49 -> 47;
         case 50 -> 3;
         case 51 -> 11;
         case 52 -> 45;
         case 53 -> 4;
         case 54 -> 28;
         case 55 -> 1;
         case 56 -> 27;
         case 57 -> 50;
         case 58 -> 18;
         case 59 -> 8;
         case 60 -> 22;
         case 61 -> 15;
         case 62 -> 52;
         default -> 26;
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

      p[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      o[0] = "$XC9";
      o[1] = "\"`\\\u0013\u0019k)oM\\zf<bB7Od-q^\u001bXi";
      o[2] = "k%E>";
      o[3] = "(%TGf\u0004H";
      o[4] = "z2Bt9\rq=S;X\u0003z6Wa";
      o[5] = "|;>X3\b!+)fcw#8)\u001cx\u001c~/n_\nNs*(\u0014a\u0013dmkf";
      o[6] = "ks`wJ\u001b9q568\"R&!3EYbu46Ti";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = o[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(p[var4], false, AS.class.getClassLoader());
            o[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = f(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = p[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            o[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  o[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(330841197138413L, 0L);
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = f(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = p[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = e(var23, var10, var15, var13, var14);
         if (var26 != null) {
            o[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(330841197138413L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = f(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  o[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(330841197138413L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 200 && var8 != 'S' && var8 != 248 && var8 != 209) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)o[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'Y') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 221) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)o[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 200) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'S') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 248) {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/AS" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
