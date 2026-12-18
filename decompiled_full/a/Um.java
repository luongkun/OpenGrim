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
import org.jspecify.annotations.Nullable;

public class Um extends UI<dF> {
   private static final long b = odd.KH(MethodHandles.lookup().lookupClass());
   private static final String c;
   private static final long[] d;
   private static final ConcurrentMap e;
   private static final Map f;
   private static final Object[] i = new Object[7];
   private static final String[] j = new String[7];

   public Um() {
      long var1 = b ^ 87143151374417L;
      super(a<"c">(25325, 6357802501285532939L ^ var1), De.S, c, dF::new);
   }

   @Override
   public void X() {
      long var1 = b ^ 101452235796837L;
      AY[] var3 = c<"q">(-8211672342779558414L, var1);

      int var10000;
      label20: {
         try {
            var10000 = _P.w().m(hD.class).L();
            if (var3 == null) {
               break label20;
            }

            if (var10000 != 0) {
               return;
            }
         } catch (Pl var4) {
            throw c<"q">(var4, -8211585097967324756L, var1);
         }

         var10000 = a<"c">(26354, 222701072900239397L ^ var1);
      }

      int[] var5 = new int[var10000];
      var5[0] = a<"c">(1716, 7648725123449802846L ^ var1);
      var5[1] = a<"c">(24799, 5648252301587691057L ^ var1);
      var5[2] = a<"c">(30582, 9033172195832373644L ^ var1);
      var5[3] = a<"c">(12122, 7458281931852085642L ^ var1);
      var5[4] = a<"c">(5684, 1553672061585604833L ^ var1);
      var5[5] = a<"c">(12106, 7513943583018416555L ^ var1);
      var5[a<"c">(31694, 3946470987521273093L ^ var1)] = a<"c">(5268, 2489285563076854368L ^ var1);
      var5[a<"c">(20919, 801138264933304190L ^ var1)] = a<"c">(9937, 5443368294289403943L ^ var1);
      var5[a<"c">(14348, 4243761680459919082L ^ var1)] = a<"c">(30582, 9033172195832373644L ^ var1);
      var5[a<"c">(17320, 1703132944762410335L ^ var1)] = a<"c">(9833, 5228306717840240824L ^ var1);
      var5[a<"c">(19282, 2097791077442493834L ^ var1)] = a<"c">(27300, 3835746305732197499L ^ var1);
      var5[a<"c">(6245, 8170411011033484951L ^ var1)] = a<"c">(12106, 7513943583018416555L ^ var1);
      var5[a<"c">(8939, 1223057955084399631L ^ var1)] = a<"c">(16969, 3244499076188673190L ^ var1);
      var5[a<"c">(13795, 1607465933453747007L ^ var1)] = a<"c">(5268, 2489285563076854368L ^ var1);
      var5[a<"c">(7855, 5463038137605376077L ^ var1)] = a<"c">(22782, 3112857689446026794L ^ var1);
      var5[a<"c">(14931, 438242321475562638L ^ var1)] = a<"c">(31907, 1739814205274597979L ^ var1);
      var5[a<"c">(17199, 8041956993520637392L ^ var1)] = a<"c">(24262, 5311440561375774778L ^ var1);
      var5[a<"c">(4994, 6762599168434292045L ^ var1)] = a<"c">(28613, 7992938063095707941L ^ var1);
      var5[a<"c">(14460, 5958879992822460045L ^ var1)] = a<"c">(5268, 2489285563076854368L ^ var1);
      var5[a<"c">(32563, 2904075534702160362L ^ var1)] = a<"c">(19958, 6301541997477337886L ^ var1);
      var5[a<"c">(23796, 515204405616871992L ^ var1)] = a<"c">(31907, 1739814205274597979L ^ var1);
      var5[a<"c">(7292, 4408744282901858959L ^ var1)] = a<"c">(9833, 5228306717840240824L ^ var1);
      var5[a<"c">(22326, 3177104212848345555L ^ var1)] = a<"c">(5268, 2489285563076854368L ^ var1);
      var5[a<"c">(23868, 2581694975025449962L ^ var1)] = a<"c">(22782, 3112857689446026794L ^ var1);
      var5[a<"c">(6713, 3601524907325934805L ^ var1)] = a<"c">(31907, 1739814205274597979L ^ var1);
      var5[a<"c">(30054, 6069778758731342749L ^ var1)] = a<"c">(24262, 5311440561375774778L ^ var1);
      var5[a<"c">(8443, 6753900886768416284L ^ var1)] = a<"c">(28613, 7992938063095707941L ^ var1);
      var5[a<"c">(29612, 7306122268244190546L ^ var1)] = a<"c">(12106, 7513943583018416555L ^ var1);
      var5[a<"c">(4601, 4908744565660370722L ^ var1)] = a<"c">(9379, 1764584997096419961L ^ var1);
      var5[a<"c">(13858, 3886098519863451867L ^ var1)] = a<"c">(5268, 2489285563076854368L ^ var1);
      var5[a<"c">(12079, 981838884267751914L ^ var1)] = a<"c">(9937, 5443368294289403943L ^ var1);
      var5[a<"c">(23674, 2023323170700790410L ^ var1)] = a<"c">(30582, 9033172195832373644L ^ var1);
      var5[a<"c">(5268, 2489285563076854368L ^ var1)] = a<"c">(9833, 5228306717840240824L ^ var1);
      var5[a<"c">(9984, 4602195268185780685L ^ var1)] = a<"c">(27300, 3835746305732197499L ^ var1);
      var5[a<"c">(18321, 5299750699489923407L ^ var1)] = a<"c">(12106, 7513943583018416555L ^ var1);
      var5[a<"c">(8388, 8082339115759203879L ^ var1)] = a<"c">(16969, 3244499076188673190L ^ var1);
      var5[a<"c">(7689, 7558859326673045699L ^ var1)] = a<"c">(5268, 2489285563076854368L ^ var1);
      var5[a<"c">(30608, 2350768838498263421L ^ var1)] = a<"c">(16969, 3244499076188673190L ^ var1);
      var5[a<"c">(9439, 5473869266545766924L ^ var1)] = a<"c">(31907, 1739814205274597979L ^ var1);
      var5[a<"c">(25030, 4752829961823401742L ^ var1)] = a<"c">(5268, 2489285563076854368L ^ var1);
      var5[a<"c">(17545, 2835641669403873908L ^ var1)] = a<"c">(21856, 8597388374963684235L ^ var1);
      var5[a<"c">(18198, 6790951025353593298L ^ var1)] = a<"c">(31907, 1739814205274597979L ^ var1);
      var5[a<"c">(10528, 9080293446574473173L ^ var1)] = a<"c">(9833, 5228306717840240824L ^ var1);
      var5[a<"c">(26419, 2832521146251096538L ^ var1)] = a<"c">(28613, 7992938063095707941L ^ var1);
      var5[a<"c">(20057, 4807062631093442711L ^ var1)] = a<"c">(9984, 4602195268185780685L ^ var1);
      sm.e(N9.N(var5));
   }

   protected void q(dF param1, @Nullable z1 param2, boolean param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Um.b J
      // 003: ldc2_w 3145452201095
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w -2600801178378842096
      // 00c: lload 4
      // 00e: invokedynamic q (JJ)[La/AY; bsm=a/Um.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: invokestatic a/_P.w ()La/gt;
      // 016: ldc a/hD
      // 018: invokevirtual a/gt.m (Ljava/lang/Class;)La/xC;
      // 01b: checkcast a/hD
      // 01e: astore 7
      // 020: astore 6
      // 022: aload 7
      // 024: aload 6
      // 026: ifnull 04d
      // 029: invokevirtual a/hD.L ()Z
      // 02c: ifeq 053
      // 02f: goto 03d
      // 032: ldc2_w -2600608584732351410
      // 035: lload 4
      // 037: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/Um.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: athrow
      // 03d: aload 7
      // 03f: goto 04d
      // 042: ldc2_w -2600608584732351410
      // 045: lload 4
      // 047: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/Um.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: athrow
      // 04d: invokevirtual a/hD.z ()La/CEs;
      // 050: goto 054
      // 053: aconst_null
      // 054: astore 8
      // 056: aload 8
      // 058: aload 6
      // 05a: ifnull 085
      // 05d: ifnonnull 083
      // 060: goto 06e
      // 063: ldc2_w -2600608584732351410
      // 066: lload 4
      // 068: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/Um.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: athrow
      // 06e: iload 3
      // 06f: ifeq 083
      // 072: goto 080
      // 075: ldc2_w -2600608584732351410
      // 078: lload 4
      // 07a: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/Um.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: athrow
      // 080: aload 2
      // 081: astore 8
      // 083: aload 8
      // 085: aload 6
      // 087: ifnull 09d
      // 08a: ifnull 0f8
      // 08d: goto 09b
      // 090: ldc2_w -2600608584732351410
      // 093: lload 4
      // 095: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/Um.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: athrow
      // 09b: aload 8
      // 09d: invokeinterface a/CEs.K ()La/RR; 1
      // 0a2: invokevirtual a/RR.u ()Ljava/lang/String;
      // 0a5: astore 9
      // 0a7: invokestatic a/_P.w ()La/gt;
      // 0aa: ldc_w a/xx
      // 0ad: invokevirtual a/gt.m (Ljava/lang/Class;)La/xC;
      // 0b0: checkcast a/xx
      // 0b3: astore 10
      // 0b5: aload 1
      // 0b6: getfield a/dF.V La/LA;
      // 0b9: aload 9
      // 0bb: aload 6
      // 0bd: ifnull 0f0
      // 0c0: invokevirtual a/LA.M (Ljava/lang/CharSequence;)V
      // 0c3: aload 1
      // 0c4: getfield a/dF.z La/LA;
      // 0c7: aload 8
      // 0c9: aload 2
      // 0ca: if_acmpne 0f3
      // 0cd: goto 0db
      // 0d0: ldc2_w -2600608584732351410
      // 0d3: lload 4
      // 0d5: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/Um.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: athrow
      // 0db: aload 10
      // 0dd: aload 9
      // 0df: invokevirtual a/xx.o (Ljava/lang/String;)Ljava/lang/String;
      // 0e2: goto 0f0
      // 0e5: ldc2_w -2600608584732351410
      // 0e8: lload 4
      // 0ea: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/Um.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: athrow
      // 0f0: goto 0f5
      // 0f3: aload 9
      // 0f5: invokevirtual a/LA.M (Ljava/lang/CharSequence;)V
      // 0f8: aload 1
      // 0f9: aload 8
      // 0fb: ifnull 10d
      // 0fe: bipush 1
      // 0ff: goto 10e
      // 102: ldc2_w -2600608584732351410
      // 105: lload 4
      // 107: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/Um.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: athrow
      // 10d: bipush 0
      // 10e: invokevirtual a/dF.J (Z)V
      // 111: return
      // try (13 -> 18): 19 a/Pl
      // try (16 -> 24): 25 a/Pl
      // try (33 -> 37): 38 a/Pl
      // try (36 -> 44): 45 a/Pl
      // try (52 -> 55): 56 a/Pl
      // try (69 -> 80): 81 a/Pl
      // try (74 -> 88): 89 a/Pl
      // try (96 -> 101): 101 a/Pl
   }

   static {
      d();
      long var11 = b ^ 86158759636799L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal("3<\u0093\u0010 Ô\u0095>&\u0005\u0090\u0098Ý\u0013±Þ".getBytes("ISO-8859-1"));
      String var22 = a(var15).intern();
      int var10001 = -1;
      c = var22;
      f = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[58];
      int var3 = 0;
      String var4 = "Þj\u000eNjÚv\u0014\u001b\u0088Ô\u001fd·Ð\u0016á\u0001KKE)ræD¢°¥»Ä¿\u0091\u0015Èw\u0003¿ø)ÚÚýs\u001a?\u008aõ~í{éÛÖ\rßVR,Ý~RWÖC\u0005þ*\u008c´\u0081±\n\u0081e\bgLòÏ|*YkÔ×\u0015ËÓ8«W=u\u0019\u001d\u0095\r\u001bjª\u0017ñ\u0013îÀ\u0012®f?\u009cXTxS\u008d\u0099\u009a`oÙR\u008ej\u0013>ëB¨È\"ª°W\u009c\u0018§Ó\u0013kOàmïìéÈÕAS[¬Ø°\u0084\u0007;G±ø\u00198}õ¹\u000fÊ\u0002X8°\u008f\u009fyaß\u0085y+\u001c\u000f7\u0010\bY§Jâ×!HYC@®\u0092\u0012ª|3æ\u00032L\u001d\u001e\u0098__\\\u0002\b\u001a1å<á|ð\u001d\u0099;´Ý\bÃ\u0096\u008d·|U\u0091\f»\u001fÖ°uñ{§]ÚòÐC\u009e;\u008a\u0099\u0090\u009dÊ(vÀ\u0002%?_bØñ\u001aº,£\u009c»5·Q3*õ\u0099÷\u0092ïQØ@\u0089ý\u0001\u008c)\u0092\u0000C:\"!÷0w´t²\u0086E\u0015¸\u0003tW\u000b`å\u009a\u001f\u0091äÁ¤\u0097\u000b\u0095hVÃÒ^±°õ\u0017øçª¶eâ\\;£çüGùÐðÐäç\u0084íu\t¢ñUv\u001aK£;6#þ0~Ã\u009cXÕËùF,?\u009c*Í²\u009cüR%\u0096ä&í&\u0092ó½xcyÃ\u0096dÐ^ô\u00adEãL.1êÙö\u001cË8¡\r&fKÑm¾S¼\u000fõ\u0081M \u008f¦ËÄÒoÕ\u001f\u0083m\u009fÍrlìj\u0018\u009b|\u0018Ûô6ÈAµ";
      int var5 = "Þj\u000eNjÚv\u0014\u001b\u0088Ô\u001fd·Ð\u0016á\u0001KKE)ræD¢°¥»Ä¿\u0091\u0015Èw\u0003¿ø)ÚÚýs\u001a?\u008aõ~í{éÛÖ\rßVR,Ý~RWÖC\u0005þ*\u008c´\u0081±\n\u0081e\bgLòÏ|*YkÔ×\u0015ËÓ8«W=u\u0019\u001d\u0095\r\u001bjª\u0017ñ\u0013îÀ\u0012®f?\u009cXTxS\u008d\u0099\u009a`oÙR\u008ej\u0013>ëB¨È\"ª°W\u009c\u0018§Ó\u0013kOàmïìéÈÕAS[¬Ø°\u0084\u0007;G±ø\u00198}õ¹\u000fÊ\u0002X8°\u008f\u009fyaß\u0085y+\u001c\u000f7\u0010\bY§Jâ×!HYC@®\u0092\u0012ª|3æ\u00032L\u001d\u001e\u0098__\\\u0002\b\u001a1å<á|ð\u001d\u0099;´Ý\bÃ\u0096\u008d·|U\u0091\f»\u001fÖ°uñ{§]ÚòÐC\u009e;\u008a\u0099\u0090\u009dÊ(vÀ\u0002%?_bØñ\u001aº,£\u009c»5·Q3*õ\u0099÷\u0092ïQØ@\u0089ý\u0001\u008c)\u0092\u0000C:\"!÷0w´t²\u0086E\u0015¸\u0003tW\u000b`å\u009a\u001f\u0091äÁ¤\u0097\u000b\u0095hVÃÒ^±°õ\u0017øçª¶eâ\\;£çüGùÐðÐäç\u0084íu\t¢ñUv\u001aK£;6#þ0~Ã\u009cXÕËùF,?\u009c*Í²\u009cüR%\u0096ä&í&\u0092ó½xcyÃ\u0096dÐ^ô\u00adEãL.1êÙö\u001cË8¡\r&fKÑm¾S¼\u000fõ\u0081M \u008f¦ËÄÒoÕ\u001f\u0083m\u009fÍrlìj\u0018\u009b|\u0018Ûô6ÈAµ"
         .length();
      byte var2 = 0;

      label29:
      while (true) {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var18 = var6;
         var10001 = var3++;
         long var24 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var27 = -1;

         while (true) {
            long var8 = var24;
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
            long var29 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var27) {
               case 0:
                  var18[var10001] = var29;
                  if (var2 >= var5) {
                     d = var6;
                     e = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var18[var10001] = var29;
                  if (var2 < var5) {
                     continue label29;
                  }

                  var4 = "Æ\\dã\u0092\u0013ªvzI\"\u0007iðbÒ";
                  var5 = "Æ\\dã\u0092\u0013ªvzI\"\u0007iðbÒ".length();
                  var2 = 0;
            }

            byte var21 = var2;
            var2 += 8;
            var7 = var4.substring(var21, var2).getBytes("ISO-8859-1");
            var18 = var6;
            var10001 = var3++;
            var24 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var27 = 0;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 22775;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = e.get(var14);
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
      long var5 = d[var3];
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
         throw new RuntimeException("a/Um", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = e.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int b(int var0, long var1, int var3, int var4, long var5) {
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
      var1.setTarget(MethodHandles.insertArguments("b", 0, var4, var5, var7));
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
         throw new RuntimeException("a/Um" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      }

      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 4;
         case 1 -> 12;
         case 2 -> 47;
         case 3 -> 14;
         case 4 -> 57;
         case 5 -> 28;
         case 6 -> 6;
         case 7 -> 15;
         case 8 -> 1;
         case 9 -> 5;
         case 10 -> 22;
         case 11 -> 2;
         case 12 -> 25;
         case 13 -> 59;
         case 14 -> 7;
         case 15 -> 24;
         case 16 -> 62;
         case 17 -> 58;
         case 18 -> 35;
         case 19 -> 38;
         case 20 -> 3;
         case 21 -> 0;
         case 22 -> 9;
         case 23 -> 16;
         case 24 -> 27;
         case 25 -> 51;
         case 26 -> 54;
         case 27 -> 20;
         case 28 -> 11;
         case 29 -> 43;
         case 30 -> 56;
         case 31 -> 53;
         case 32 -> 61;
         case 33 -> 10;
         case 34 -> 30;
         case 35 -> 50;
         case 36 -> 49;
         case 37 -> 23;
         case 38 -> 26;
         case 39 -> 34;
         case 40 -> 36;
         case 41 -> 33;
         case 42 -> 32;
         case 43 -> 31;
         case 44 -> 46;
         case 45 -> 60;
         case 46 -> 44;
         case 47 -> 48;
         case 48 -> 39;
         case 49 -> 8;
         case 50 -> 37;
         case 51 -> 21;
         case 52 -> 40;
         case 53 -> 41;
         case 54 -> 17;
         case 55 -> 45;
         case 56 -> 52;
         case 57 -> 19;
         case 58 -> 18;
         case 59 -> 63;
         case 60 -> 29;
         case 61 -> 55;
         case 62 -> 42;
         default -> 13;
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

      j[var4] = new String(var13);
      return var4;
   }

   private static void d() {
      i[0] = "\u001bSUb";
      i[1] = "xs&\u001a\u0005b\u0018";
      i[2] = ";\r}+";
      i[3] = "/\u0017S\u0018";
      i[4] = "x\u0003\u0015*$^s\f\u0004eEPx\u0007\u0000?";
      i[5] = "\u0014Bf\n\u001du\u001d_ai\u0000N\u0003@=\u0019\u0015)\u0006Spi";
      i[6] = "}<o\u0011+X6<y\u0014K\nDymD4\r\"$qWvc~9}Q%\u0005#%n\u0013K";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4], false, Um.class.getClassLoader());
            i[var4] = var5;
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            i[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  i[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(286933577485118L, 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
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
            i[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(286933577485118L, 0L);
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
                  i[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(286933577485118L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 239 && var8 != 'L' && var8 != 'l' && var8 != 236) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 233) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'q') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 239) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'L') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'l') {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Um" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
