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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class _a extends _A<Nk> {
   public static final _a h;
   public static final long c;
   public static final long y;
   public static final long z;
   public static final long v;
   public static final long H;
   public static final long Q;
   public static final long D;
   public static final long A;
   public static final long g;
   public static final long S;
   public static final long F;
   private static final long a = odd.AI(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final ConcurrentMap i;
   private static final Map j;
   private static final Object[] k = new Object[27];
   private static final String[] l = new String[27];

   private _a(long var1) {
      var1 = a ^ var1;
      String var10003 = a<"o">(31932, 2447149384733860626L ^ var1);
      FC[] var10004 = new FC[b<"o">(14864, 444488307012425579L ^ var1)];
      var10004[0] = new FC(a<"o">(25500, 5988941542040878140L ^ var1), new lR(d<"ô">(-3612575213795956672L, var1), null, false));
      var10004[1] = new FC(a<"o">(29391, 2135407037366152549L ^ var1), new lR(d<"ô">(-3613183179004760100L, var1), null, false));
      var10004[2] = new FC(a<"o">(21208, 6554239978295233904L ^ var1), new lR(d<"ô">(-3613472788623054253L, var1), null, false));
      var10004[3] = new FC(
         a<"o">(3550, 6047438570490614389L ^ var1), new lR(d<"ô">(-3614111754939509148L, var1), a<"o">(13227, 4832815263447968777L ^ var1), false)
      );
      var10004[4] = new FC(a<"o">(25088, 2435795353550667169L ^ var1), new lR(d<"ô">(-3613183179004760100L, var1), null, false));
      var10004[5] = new FC(a<"o">(15327, 8793083769082733683L ^ var1), new lR(d<"ô">(-3613183179004760100L, var1), null, false));
      var10004[b<"o">(975, 8501890618233286320L ^ var1)] = new FC(
         a<"o">(14308, 2625511644648171591L ^ var1), new lR(d<"ô">(-3613472788623054253L, var1), null, false)
      );
      var10004[b<"o">(31069, 6009309061900866599L ^ var1)] = new FC(
         a<"o">(32630, 2062309750615351504L ^ var1), new lR(d<"ô">(-3612575213795956672L, var1), null, false)
      );
      var10004[b<"o">(15379, 979582745419075949L ^ var1)] = new FC(
         a<"o">(2858, 3818446573432362117L ^ var1), new lR(d<"ô">(-3613472788623054253L, var1), null, false)
      );
      var10004[b<"o">(5312, 7231619931953822136L ^ var1)] = new FC(
         a<"o">(8123, 2819347718263095318L ^ var1), new lR(d<"ô">(-3613472788623054253L, var1), null, false)
      );
      var10004[b<"o">(17044, 6355550653602803693L ^ var1)] = new FC(
         a<"o">(474, 4039368908369026675L ^ var1), new lR(d<"ô">(-3613183179004760100L, var1), null, false)
      );
      super(new QR(var10003, List.of(var10004), List.of()), Nk.class);
   }

   @Override
   public List<_A<?>> y() {
      long var1 = a ^ 92989831175991L;
      return List.of(d<"ô">(-3013644770442099637L, var1));
   }

   public boolean H(Nk param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_a.a J
      // 03: ldc2_w 138315408309450
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 8491172557938080703
      // 0b: lload 3
      // 0c: invokedynamic ¥ (JJ)[I bsm=a/_a.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: iload 2
      // 14: aload 5
      // 16: ifnonnull 63
      // 19: tableswitch 98 2 9 57 98 98 98 77 98 84 91
      // 48: ldc2_w 8489475584566406731
      // 4b: lload 3
      // 4c: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/_a.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: aload 1
      // 53: invokevirtual a/Nk.R1 ()Z
      // 56: goto 63
      // 59: ldc2_w 8489475584566406731
      // 5c: lload 3
      // 5d: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/_a.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: goto 90
      // 66: aload 1
      // 67: invokevirtual a/Nk.RZ ()Z
      // 6a: goto 90
      // 6d: aload 1
      // 6e: invokevirtual a/Nk.RY ()Z
      // 71: goto 90
      // 74: aload 1
      // 75: invokevirtual a/Nk.RM ()Z
      // 78: goto 90
      // 7b: aload 0
      // 7c: iload 2
      // 7d: ldc2_w 8491320414795960926
      // 80: lload 3
      // 81: invokedynamic ô (JJ)La/f9; bsm=a/_a.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: ldc2_w 8491342435683916565
      // 89: lload 3
      // 8a: invokedynamic Þ (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/_a.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: athrow
      // 90: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public int D(Nk param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_a.a J
      // 03: ldc2_w 102134785279624
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -8100685607343341059
      // 0b: lload 3
      // 0c: invokedynamic ¥ (JJ)[I bsm=a/_a.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: iload 2
      // 14: aload 5
      // 16: ifnonnull 6b
      // 19: tableswitch 106 1 10 65 106 106 85 92 106 106 106 106 99
      // 50: ldc2_w -8101258604718238711
      // 53: lload 3
      // 54: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/_a.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: aload 1
      // 5b: invokevirtual a/Nk.G3 ()I
      // 5e: goto 6b
      // 61: ldc2_w -8101258604718238711
      // 64: lload 3
      // 65: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/_a.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: athrow
      // 6b: goto 98
      // 6e: aload 1
      // 6f: invokevirtual a/Nk.Go ()I
      // 72: goto 98
      // 75: aload 1
      // 76: invokevirtual a/Nk.GL ()I
      // 79: goto 98
      // 7c: aload 1
      // 7d: invokevirtual a/Nk.GX ()I
      // 80: goto 98
      // 83: aload 0
      // 84: iload 2
      // 85: ldc2_w -8100810884426469997
      // 88: lload 3
      // 89: invokedynamic ô (JJ)La/f9; bsm=a/_a.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: ldc2_w -8100445360809565865
      // 91: lload 3
      // 92: invokedynamic Þ (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/_a.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: athrow
      // 98: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public float t(Nk var1, int var2) {
      long var3 = a ^ 88359203691801L;
      throw d<"Þ">(this, var2, d<"ô">(-3169029682359661935L, var3), -3169298954951689530L, var3);
   }

   public CharSequence D(Nk var1, int var2) {
      long var3 = a ^ 114120859021505L;

      try {
         switch (var2) {
            case 0:
               return var1.mG();
            case 7:
               return var1.Fe();
            default:
               throw d<"Þ">(this, var2, d<"ô">(8780876554737622086L, var3), 8780986772036769566L, var3);
         }
      } catch (Pl var5) {
         throw d<"¥">(var5, 8780813205332730432L, var3);
      }
   }

   public Object z(Nk var1, int var2) {
      long var3 = a ^ 89347747738341L;

      try {
         switch (var2) {
            case 3:
               return var1.RF();
         }
      } catch (Pl var5) {
         throw d<"¥">(var5, -288369334057033628L, var3);
      }

      throw d<"Þ">(this, var2, d<"ô">(-289827664804814778L, var3), -290373898813876934L, var3);
   }

   static {
      long var31 = a ^ 41304165655021L;
      long var33 = var31 ^ 91696310119475L;
      b();
      Cipher var22;
      Cipher var10000 = var22 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var23 = 1; var23 < 8; var23++) {
         var10003[var23] = (byte)(var31 << var23 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var29 = new String[13];
      int var27 = 0;
      String var26 = "ßÃ>r¤ú\u001b@\u0001ÁôààÐ\u00ad\u0003\u0010{6\u000bÁR9[Pþ*2IZï\u007f¸ 4¼\u0002,[ª\u009b\u008dð«\u008b\u0010ë v\u001b\u007f]80=)3\u0095¡\u008e¬¶ªÃåR\u0010Öz>\u008bðq\u000fyªý\\\u0096¥s\u0017Ý \u009f\u0006½i¤È¹ÛôÂÔ´7_Ý&\u00078}ôúzû&L\u008ep'@}j¨\u0010³i\u0010,_Óã]Zrs-\u0089¯Rè\u0010\u008d\u001d«\u009bI\u009a¿ú!\u0010ç²ß®\ni\u0010ÀL\u0007\r~3é|ñ\u00921m\rHV°\u0010\u009fp\u009eve\u0016{Ù\u009båIüõC2×\u0010Â\u009c-/\u0088¿w¿\u0000`Ü\u0088á \u0084G\u0010\u0007\u001cRÒèRéQþÀ'>%ª³Ï";
      int var28 = "ßÃ>r¤ú\u001b@\u0001ÁôààÐ\u00ad\u0003\u0010{6\u000bÁR9[Pþ*2IZï\u007f¸ 4¼\u0002,[ª\u009b\u008dð«\u008b\u0010ë v\u001b\u007f]80=)3\u0095¡\u008e¬¶ªÃåR\u0010Öz>\u008bðq\u000fyªý\\\u0096¥s\u0017Ý \u009f\u0006½i¤È¹ÛôÂÔ´7_Ý&\u00078}ôúzû&L\u008ep'@}j¨\u0010³i\u0010,_Óã]Zrs-\u0089¯Rè\u0010\u008d\u001d«\u009bI\u009a¿ú!\u0010ç²ß®\ni\u0010ÀL\u0007\r~3é|ñ\u00921m\rHV°\u0010\u009fp\u009eve\u0016{Ù\u009båIüõC2×\u0010Â\u009c-/\u0088¿w¿\u0000`Ü\u0088á \u0084G\u0010\u0007\u001cRÒèRéQþÀ'>%ª³Ï"
         .length();
      char var25 = 16;
      int var38 = -1;

      label81:
      while (true) {
         String var39 = var26.substring(++var38, var38 + var25);
         int var10001 = -1;

         while (true) {
            byte[] var30 = var22.doFinal(var39.getBytes("ISO-8859-1"));
            String var55 = a(var30).intern();
            switch (var10001) {
               case 0:
                  var29[var27++] = var55;
                  if ((var38 += var25) >= var28) {
                     b = var29;
                     d = new ConcurrentHashMap();
                     j = new HashMap(13);
                     Cipher var11;
                     var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var12 = 1; var12 < 8; var12++) {
                        var10003[var12] = (byte)(var31 << var12 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var17 = new long[6];
                     int var14 = 0;
                     String var15 = "<ô\u0083Èöwz¥¿Íú[\u0000nî\rb!\u009b\u0017é\u0085\u00adáïÝ\u0083)n\u0086\u0082\u000b";
                     int var16 = "<ô\u0083Èöwz¥¿Íú[\u0000nî\rb!\u009b\u0017é\u0085\u00adáïÝ\u0083)n\u0086\u0082\u000b".length();
                     byte var13 = 0;

                     label63:
                     while (true) {
                        var10001 = var13;
                        var13 += 8;
                        byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
                        long[] var42 = var17;
                        var10001 = var14++;
                        long var59 = (var18[0] & 255L) << 56
                           | (var18[1] & 255L) << 48
                           | (var18[2] & 255L) << 40
                           | (var18[3] & 255L) << 32
                           | (var18[4] & 255L) << 24
                           | (var18[5] & 255L) << 16
                           | (var18[6] & 255L) << 8
                           | var18[7] & 255L;
                        byte var65 = -1;

                        while (true) {
                           long var19 = var59;
                           byte[] var21 = var11.doFinal(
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
                           long var70 = (var21[0] & 255L) << 56
                              | (var21[1] & 255L) << 48
                              | (var21[2] & 255L) << 40
                              | (var21[3] & 255L) << 32
                              | (var21[4] & 255L) << 24
                              | (var21[5] & 255L) << 16
                              | (var21[6] & 255L) << 8
                              | var21[7] & 255L;
                           switch (var65) {
                              case 0:
                                 var42[var10001] = var70;
                                 if (var13 >= var16) {
                                    f = var17;
                                    i = new ConcurrentHashMap();
                                    Cipher var1;
                                    var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var2 = 1; var2 < 8; var2++) {
                                       var10003[var2] = (byte)(var31 << var2 * 8 >>> 56);
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long[] var0 = new long[11];
                                    int var4 = 0;
                                    String var5 = "ÁDìq,è \u0004©ý¹\"T¯zï\u0083À\u008dm\u0088\u009a?!õµR\fÖ\u0001Ïÿ\u0083£5t\u0006Ý\u0085©ªÄ\u0081ä^ùß\u0011<ÖO#\u008a\u000e\f´õ>·È\u009fÐöååp\u001c#tZÚü";
                                    int var6 = "ÁDìq,è \u0004©ý¹\"T¯zï\u0083À\u008dm\u0088\u009a?!õµR\fÖ\u0001Ïÿ\u0083£5t\u0006Ý\u0085©ªÄ\u0081ä^ùß\u0011<ÖO#\u008a\u000e\f´õ>·È\u009fÐöååp\u001c#tZÚü"
                                       .length();
                                    byte var3 = 0;

                                    label47:
                                    while (true) {
                                       int var51 = var3;
                                       var3 += 8;
                                       byte[] var7 = var5.substring(var51, var3).getBytes("ISO-8859-1");
                                       long[] var44 = var0;
                                       var51 = var4++;
                                       long var62 = (var7[0] & 255L) << 56
                                          | (var7[1] & 255L) << 48
                                          | (var7[2] & 255L) << 40
                                          | (var7[3] & 255L) << 32
                                          | (var7[4] & 255L) << 24
                                          | (var7[5] & 255L) << 16
                                          | (var7[6] & 255L) << 8
                                          | var7[7] & 255L;
                                       byte var68 = -1;

                                       while (true) {
                                          long var8 = var62;
                                          byte[] var10 = var1.doFinal(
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
                                          var70 = (var10[0] & 255L) << 56
                                             | (var10[1] & 255L) << 48
                                             | (var10[2] & 255L) << 40
                                             | (var10[3] & 255L) << 32
                                             | (var10[4] & 255L) << 24
                                             | (var10[5] & 255L) << 16
                                             | (var10[6] & 255L) << 8
                                             | var10[7] & 255L;
                                          switch (var68) {
                                             case 0:
                                                var44[var51] = var70;
                                                if (var3 >= var6) {
                                                   H = var0[0];
                                                   S = var0[3];
                                                   D = var0[5];
                                                   A = var0[4];
                                                   c = var0[9];
                                                   y = var0[2];
                                                   g = var0[8];
                                                   F = var0[7];
                                                   z = var0[10];
                                                   v = var0[6];
                                                   Q = var0[1];
                                                   h = new _a(var33);
                                                   return;
                                                }
                                                break;
                                             default:
                                                var44[var51] = var70;
                                                if (var3 < var6) {
                                                   continue label47;
                                                }

                                                var5 = "¯\u0017,\u0003 ÛÆ\u0081\u009e¥Ä_ëS\u008dÈ";
                                                var6 = "¯\u0017,\u0003 ÛÆ\u0081\u009e¥Ä_ëS\u008dÈ".length();
                                                var3 = 0;
                                          }

                                          byte var53 = var3;
                                          var3 += 8;
                                          var7 = var5.substring(var53, var3).getBytes("ISO-8859-1");
                                          var44 = var0;
                                          var51 = var4++;
                                          var62 = (var7[0] & 255L) << 56
                                             | (var7[1] & 255L) << 48
                                             | (var7[2] & 255L) << 40
                                             | (var7[3] & 255L) << 32
                                             | (var7[4] & 255L) << 24
                                             | (var7[5] & 255L) << 16
                                             | (var7[6] & 255L) << 8
                                             | var7[7] & 255L;
                                          var68 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 var42[var10001] = var70;
                                 if (var13 < var16) {
                                    continue label63;
                                 }

                                 var15 = "ak\n}\nTfëE\u009fó\u0084ËÞ+\u0002";
                                 var16 = "ak\n}\nTfëE\u009fó\u0084ËÞ+\u0002".length();
                                 var13 = 0;
                           }

                           byte var50 = var13;
                           var13 += 8;
                           var18 = var15.substring(var50, var13).getBytes("ISO-8859-1");
                           var42 = var17;
                           var10001 = var14++;
                           var59 = (var18[0] & 255L) << 56
                              | (var18[1] & 255L) << 48
                              | (var18[2] & 255L) << 40
                              | (var18[3] & 255L) << 32
                              | (var18[4] & 255L) << 24
                              | (var18[5] & 255L) << 16
                              | (var18[6] & 255L) << 8
                              | var18[7] & 255L;
                           var65 = 0;
                        }
                     }
                  }

                  var25 = var26.charAt(var38);
                  break;
               default:
                  var29[var27++] = var55;
                  if ((var38 += var25) < var28) {
                     var25 = var26.charAt(var38);
                     continue label81;
                  }

                  var26 = "-{ó\u0013\u009c\u0019(9DÈ¥ð>«Ï\u0018\u0010¦iââ.\u0096Ù b*£¢à3å\u001e";
                  var28 = "-{ó\u0013\u009c\u0019(9DÈ¥ð>«Ï\u0018\u0010¦iââ.\u0096Ù b*£¢à3å\u001e".length();
                  var25 = 16;
                  var38 = -1;
            }

            var39 = var26.substring(++var38, var38 + var25);
            var10001 = 0;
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 4724;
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
         throw new RuntimeException("a/_a", var11);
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
      var10000 = d.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/_a" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 8356;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = i.get(var14);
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
      long var5 = f[var3];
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
      Object[] var9 = (Object[])j.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            j.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/_a", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = i.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/_a" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      }

      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 7;
         case 1 -> 33;
         case 2 -> 1;
         case 3 -> 46;
         case 4 -> 57;
         case 5 -> 21;
         case 6 -> 45;
         case 7 -> 12;
         case 8 -> 4;
         case 9 -> 37;
         case 10 -> 42;
         case 11 -> 62;
         case 12 -> 24;
         case 13 -> 49;
         case 14 -> 39;
         case 15 -> 10;
         case 16 -> 58;
         case 17 -> 61;
         case 18 -> 51;
         case 19 -> 48;
         case 20 -> 17;
         case 21 -> 26;
         case 22 -> 50;
         case 23 -> 34;
         case 24 -> 60;
         case 25 -> 56;
         case 26 -> 9;
         case 27 -> 43;
         case 28 -> 6;
         case 29 -> 5;
         case 30 -> 31;
         case 31 -> 47;
         case 32 -> 53;
         case 33 -> 38;
         case 34 -> 59;
         case 35 -> 15;
         case 36 -> 28;
         case 37 -> 44;
         case 38 -> 55;
         case 39 -> 0;
         case 40 -> 52;
         case 41 -> 2;
         case 42 -> 22;
         case 43 -> 8;
         case 44 -> 13;
         case 45 -> 3;
         case 46 -> 40;
         case 47 -> 27;
         case 48 -> 23;
         case 49 -> 25;
         case 50 -> 20;
         case 51 -> 16;
         case 52 -> 19;
         case 53 -> 29;
         case 54 -> 18;
         case 55 -> 30;
         case 56 -> 54;
         case 57 -> 41;
         case 58 -> 11;
         case 59 -> 14;
         case 60 -> 35;
         case 61 -> 36;
         case 62 -> 63;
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

      l[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      k[0] = "\u0005Rbv";
      k[1] = "E@\u0000\u0012";
      k[2] = "n\u001aPb";
      k[3] = int.class;
      l[3] = "java/lang/Integer";
      k[4] = "!\u001c~^AD*\u0013o\u0011=]%\taR\nm3\u001emO\u001bA$\u0013";
      k[5] = "\u0004UV'";
      k[6] = "\u000bg";
      k[7] = "d\"H<";
      k[8] = "z&21\u00071q)#~f?z\"'$";
      k[9] = "1\u0006s3";
      k[10] = float.class;
      l[10] = "java/lang/Float";
      k[11] = boolean.class;
      l[11] = "java/lang/Boolean";
      k[12] = "N\u0013,4 \u000eE\u001c={M\nE\u0000\t0\u007f\u0017A\u001c90";
      k[13] = "\u001dV1y\u0000F\u001eZo?zQ#\u0001g9\u0005A^\u0002kgC";
      k[14] = "\u0011G\u001d3$DIVQH}u\f[Qq$\u000b\u001eY\u0017Hj\bO\u001f\\6x\n\t&";
      k[15] = "\u0013F^\u0006>&X\u0019JN\u0004\n*\u001eO\u000e|m[U\u0010\u001a4";
      k[16] = "q\u0006YE\u0017\u001a:YM\r-\u0012H^HMUQ9\u0015\u0017Y\u001d";
      k[17] = ",\u0004r?\u0003\u001dt\u0015>DP,u\u0002y'K\u0017vYm:3\u0015.\u0015{~B^q\u00013D\b\u00176\u00152{RI,Y\u0003";
      k[18] = ":PJ}\u001f\u0019bA\u0006\u0006o(d\u000bGiJI>]Te/\u0012>KX~\u0014\u0011e_E\u0006\u001f\u00126V\u0005dK\u0012)R;";
      k[19] = "\\\u007f@1\u0006[\u0004n\fJJj\u0002$M%S\u000bXr^)6PXdR2\rS\u0003pOJ\t\u000b\u0000}RrXQ\u0005\"1";
      k[20] = "w)F&90<vRn\u0003\u0002NqW.{{?:\b:3";
      k[21] = "e,g-7 .sse\r>\\tv%uk-?)1=";
      k[22] = "\u0004hE\u0017m\\_wG\u0013\u0012&?5S\u0016`\b\u0001pB\u0011/b";
      k[23] = "m\u001f$0ab5\u000ehK\u001dS3D)$42i\u0012:(Qii\u000463jj2\u0010+Ka?wE57-mm\u001cU";
      k[24] = "\u0010\u000ejF<\u0013H\u001f&=@\"NUgRiC\u0014\u0003t^\f\u0018\u0014\u0015xE7\u001bO\u0001e=6E\t\fc\u00065\u001e\u001d\u0011\u001b";
      k[25] = "\u0012tZ\u001f>vY+NW\u0004M+,K\u0017|=Zg\u0014\u00034";
      k[26] = "+CTO!esR\u00184cTu\u0018Y[t5/NJW\u0011n/XFL*mtL[4,3:[\u0019RvevP%";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4], false, _a.class.getClassLoader());
            k[var4] = var5;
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = l[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            k[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  k[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(578306044832651L, 0L);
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = l[var4];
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
            k[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(578306044832651L, 0L);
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
                  k[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(578306044832651L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 206 && var8 != 'v' && var8 != 244 && var8 != 'f') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)k[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 222) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 165) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)k[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 206) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'v') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 244) {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/_a" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
