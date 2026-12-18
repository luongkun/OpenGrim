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

public class _I extends _A<CEh> {
   public static final _I U;
   public static final long s;
   public static final long b;
   public static final long f;
   public static final long V;
   public static final long z;
   public static final long x;
   public static final long a;
   public static final long R;
   public static final long T;
   public static final long w;
   public static final long F;
   private static final long c = odd.zG(MethodHandles.lookup().lookupClass());
   private static final String[] d;
   private static final ConcurrentMap e;
   private static final Map g = new HashMap(13);
   private static final long[] h;
   private static final ConcurrentMap i;
   private static final Map j;
   private static final Object[] k = new Object[7];
   private static final String[] l = new String[7];

   private _I(short var1, long var2) {
      long var4 = ((long)var1 << 48 | var2 << 16 >>> 16) ^ c;
      String var10003 = a<"j">(22495, 8203502340980440316L ^ var4);
      FC[] var10004 = new FC[b<"t">(1983, 6898611886840964702L ^ var4)];
      var10004[0] = new FC(a<"j">(19437, 7541026284842148037L ^ var4), new lR(f9.g, null, false));
      var10004[1] = new FC(a<"j">(19987, 5002194018271847732L ^ var4), new lR(f9.K, null, false));
      var10004[2] = new FC(a<"j">(16908, 1696132843618986285L ^ var4), new lR(f9.g, null, false));
      var10004[3] = new FC(a<"j">(21198, 4508646938819656174L ^ var4), new lR(f9.q, null, false));
      var10004[4] = new FC(a<"j">(223, 7780752706076847101L ^ var4), new lR(f9.K, null, false));
      var10004[5] = new FC(a<"j">(17320, 3034347367489661059L ^ var4), new lR(f9.q, null, false));
      var10004[b<"t">(14351, 4144720334422628847L ^ var4)] = new FC(
         a<"j">(18907, 8931330190741889778L ^ var4), new lR(f9.B, a<"j">(5729, 1126527250792004932L ^ var4), false)
      );
      var10004[b<"t">(16165, 4068347623799480000L ^ var4)] = new FC(a<"j">(21147, 4674857363426539953L ^ var4), new lR(f9.K, null, false));
      var10004[b<"t">(21700, 9007289138430784800L ^ var4)] = new FC(a<"j">(30939, 7233961920815027188L ^ var4), new lR(f9.q, null, false));
      var10004[b<"t">(12870, 2539961763845886884L ^ var4)] = new FC(a<"j">(23537, 4704382125547286743L ^ var4), new lR(f9.g, null, false));
      var10004[b<"t">(4591, 94476623700029452L ^ var4)] = new FC(a<"j">(1344, 7777793937317703268L ^ var4), new lR(f9.g, null, false));
      super(new QR(var10003, List.of(var10004), List.of()), CEh.class);
   }

   @Override
   public List<_A<?>> y() {
      return List.of(SD.p);
   }

   public boolean S(CEh param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_I.c J
      // 03: ldc2_w 6167625411282
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 1236348219537556981
      // 0b: lload 3
      // 0c: invokedynamic K (JJ)[Ljava/lang/String; bsm=a/_I.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: iload 2
      // 14: aload 5
      // 16: ifnonnull 57
      // 19: lookupswitch 79 3 3 45 5 65 8 72
      // 3c: ldc2_w 1236407432958243355
      // 3f: lload 3
      // 40: invokedynamic K (Ljava/lang/Object;JJ)La/Pl; bsm=a/_I.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: aload 1
      // 47: invokevirtual a/CEh.uy ()Z
      // 4a: goto 57
      // 4d: ldc2_w 1236407432958243355
      // 50: lload 3
      // 51: invokedynamic K (Ljava/lang/Object;JJ)La/Pl; bsm=a/_I.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: goto 71
      // 5a: aload 1
      // 5b: invokevirtual a/CEh.uN ()Z
      // 5e: goto 71
      // 61: aload 1
      // 62: invokevirtual a/CEh.uJ ()Z
      // 65: goto 71
      // 68: aload 0
      // 69: iload 2
      // 6a: getstatic a/f9.q La/f9;
      // 6d: invokevirtual a/_I.k (ILa/f9;)Ljava/lang/RuntimeException;
      // 70: athrow
      // 71: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public int q(CEh param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_I.c J
      // 03: ldc2_w 134875827743038
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 1352235545914967577
      // 0b: lload 3
      // 0c: invokedynamic K (JJ)[Ljava/lang/String; bsm=a/_I.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: iload 2
      // 14: aload 5
      // 16: ifnonnull 57
      // 19: lookupswitch 79 3 1 45 4 65 7 72
      // 3c: ldc2_w 1352457805356003831
      // 3f: lload 3
      // 40: invokedynamic K (Ljava/lang/Object;JJ)La/Pl; bsm=a/_I.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: aload 1
      // 47: invokevirtual a/CEh.d0 ()I
      // 4a: goto 57
      // 4d: ldc2_w 1352457805356003831
      // 50: lload 3
      // 51: invokedynamic K (Ljava/lang/Object;JJ)La/Pl; bsm=a/_I.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: goto 71
      // 5a: aload 1
      // 5b: invokevirtual a/CEh.dZ ()I
      // 5e: goto 71
      // 61: aload 1
      // 62: invokevirtual a/CEh.d ()I
      // 65: goto 71
      // 68: aload 0
      // 69: iload 2
      // 6a: getstatic a/f9.K La/f9;
      // 6d: invokevirtual a/_I.k (ILa/f9;)Ljava/lang/RuntimeException;
      // 70: athrow
      // 71: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public float U(CEh var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.E5();
            case 2:
               return var1.ES();
            case 9:
               return var1.Er();
            case 10:
               return var1.ED();
            default:
               throw this.k(var2, f9.g);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public CharSequence x(CEh var1, int var2) {
      throw this.k(var2, f9.U);
   }

   public Object N(CEh var1, int var2) {
      try {
         switch (var2) {
            case 6:
               return var1.py();
         }
      } catch (Pl var3) {
         throw a(var3);
      }

      throw this.k(var2, f9.B);
   }

   static {
      long var31 = c ^ 13924636822775L;
      int var33 = (int)((var31 ^ 75214871772060L) >>> 48);
      long var34 = (var31 ^ 75214871772060L) << 16 >>> 16;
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
      String var26 = "\u007f½Û®6ø\u0013¼vÔá\u0016£e·ú^ûL\u008b¢XÓÆIQ5òª£Ïô\u0010\u009a;@\u0096r.H\"\tê¯3Õ\u0088°\u0090\u0010»Ç\n\u0091åPQ.£þCq\u0094¡\u0090\r\u0010T=e6\u009dÞ\u0011»rJ¾µþ{°¤\u0010G¤ÜM»\u009d¤·[\u0016ÏMáì\u008a\u0083\u0010'µ\u000f¨Ø@\u0098\u0087\u009e\u000b \u0086&µ=% }]]\u001dÃÞi\u0094åØ¦:«ý¸·¼º\n5ÈÿRì\u0014u\u000b®ùNÞ(\u0010¯½å\u0010\u0084l¥\u0088Qæ\u001b5z©\u0016Ó\u0010À7»«\n*5\u001fu\u008dð¿'\u0098\u0000#\u0010\u0006èfY¶ª\u0098p:Ç\nÒ\u000eS\u001dQ\u0010±ÆôP¯~Z\u007f\u0089²@\u007f\u000e\u008b¥N";
      int var28 = "\u007f½Û®6ø\u0013¼vÔá\u0016£e·ú^ûL\u008b¢XÓÆIQ5òª£Ïô\u0010\u009a;@\u0096r.H\"\tê¯3Õ\u0088°\u0090\u0010»Ç\n\u0091åPQ.£þCq\u0094¡\u0090\r\u0010T=e6\u009dÞ\u0011»rJ¾µþ{°¤\u0010G¤ÜM»\u009d¤·[\u0016ÏMáì\u008a\u0083\u0010'µ\u000f¨Ø@\u0098\u0087\u009e\u000b \u0086&µ=% }]]\u001dÃÞi\u0094åØ¦:«ý¸·¼º\n5ÈÿRì\u0014u\u000b®ùNÞ(\u0010¯½å\u0010\u0084l¥\u0088Qæ\u001b5z©\u0016Ó\u0010À7»«\n*5\u001fu\u008dð¿'\u0098\u0000#\u0010\u0006èfY¶ª\u0098p:Ç\nÒ\u000eS\u001dQ\u0010±ÆôP¯~Z\u007f\u0089²@\u007f\u000e\u008b¥N"
         .length();
      char var25 = ' ';
      int var39 = -1;

      label81:
      while (true) {
         String var40 = var26.substring(++var39, var39 + var25);
         int var10001 = -1;

         while (true) {
            byte[] var30 = var22.doFinal(var40.getBytes("ISO-8859-1"));
            String var56 = a(var30).intern();
            switch (var10001) {
               case 0:
                  var29[var27++] = var56;
                  if ((var39 += var25) >= var28) {
                     d = var29;
                     e = new ConcurrentHashMap();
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
                     String var15 = "ä\u0097röòñ\u0010«qhnz\u008dòðA\u0015k´\u001c¸9\u001c=\u001c=\u0002\u0003u\u0080Â~";
                     int var16 = "ä\u0097röòñ\u0010«qhnz\u008dòðA\u0015k´\u001c¸9\u001c=\u001c=\u0002\u0003u\u0080Â~".length();
                     byte var13 = 0;

                     label63:
                     while (true) {
                        var10001 = var13;
                        var13 += 8;
                        byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
                        long[] var43 = var17;
                        var10001 = var14++;
                        long var60 = (var18[0] & 255L) << 56
                           | (var18[1] & 255L) << 48
                           | (var18[2] & 255L) << 40
                           | (var18[3] & 255L) << 32
                           | (var18[4] & 255L) << 24
                           | (var18[5] & 255L) << 16
                           | (var18[6] & 255L) << 8
                           | var18[7] & 255L;
                        byte var66 = -1;

                        while (true) {
                           long var19 = var60;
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
                           long var71 = (var21[0] & 255L) << 56
                              | (var21[1] & 255L) << 48
                              | (var21[2] & 255L) << 40
                              | (var21[3] & 255L) << 32
                              | (var21[4] & 255L) << 24
                              | (var21[5] & 255L) << 16
                              | (var21[6] & 255L) << 8
                              | var21[7] & 255L;
                           switch (var66) {
                              case 0:
                                 var43[var10001] = var71;
                                 if (var13 >= var16) {
                                    h = var17;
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
                                    String var5 = "\u0095ÄÌçd%\u008eÏösýåÂÜ§ë\u0097sÂ×\u0099 iú¢³Ý,\t\u001f\u0099\u0098&\nîSUCµÞ\u0014(µkF³Í&|q\u0082Å¼\u008a8\u008a1ÿóè¹Ý3\u00ad\u0096\u0091×¹\u0093 \u00ad\b";
                                    int var6 = "\u0095ÄÌçd%\u008eÏösýåÂÜ§ë\u0097sÂ×\u0099 iú¢³Ý,\t\u001f\u0099\u0098&\nîSUCµÞ\u0014(µkF³Í&|q\u0082Å¼\u008a8\u008a1ÿóè¹Ý3\u00ad\u0096\u0091×¹\u0093 \u00ad\b"
                                       .length();
                                    byte var3 = 0;

                                    label47:
                                    while (true) {
                                       int var52 = var3;
                                       var3 += 8;
                                       byte[] var7 = var5.substring(var52, var3).getBytes("ISO-8859-1");
                                       long[] var45 = var0;
                                       var52 = var4++;
                                       long var63 = (var7[0] & 255L) << 56
                                          | (var7[1] & 255L) << 48
                                          | (var7[2] & 255L) << 40
                                          | (var7[3] & 255L) << 32
                                          | (var7[4] & 255L) << 24
                                          | (var7[5] & 255L) << 16
                                          | (var7[6] & 255L) << 8
                                          | var7[7] & 255L;
                                       byte var69 = -1;

                                       while (true) {
                                          long var8 = var63;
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
                                          var71 = (var10[0] & 255L) << 56
                                             | (var10[1] & 255L) << 48
                                             | (var10[2] & 255L) << 40
                                             | (var10[3] & 255L) << 32
                                             | (var10[4] & 255L) << 24
                                             | (var10[5] & 255L) << 16
                                             | (var10[6] & 255L) << 8
                                             | var10[7] & 255L;
                                          switch (var69) {
                                             case 0:
                                                var45[var52] = var71;
                                                if (var3 >= var6) {
                                                   a = var0[10];
                                                   V = var0[9];
                                                   T = var0[7];
                                                   b = var0[8];
                                                   x = var0[2];
                                                   R = var0[4];
                                                   f = var0[0];
                                                   w = var0[3];
                                                   F = var0[1];
                                                   z = var0[6];
                                                   s = var0[5];
                                                   U = new _I((short)var33, var34);
                                                   return;
                                                }
                                                break;
                                             default:
                                                var45[var52] = var71;
                                                if (var3 < var6) {
                                                   continue label47;
                                                }

                                                var5 = "´+ÎÇÅ\u001f\u008d\u0081l\u0019ZøÍTs_";
                                                var6 = "´+ÎÇÅ\u001f\u008d\u0081l\u0019ZøÍTs_".length();
                                                var3 = 0;
                                          }

                                          byte var54 = var3;
                                          var3 += 8;
                                          var7 = var5.substring(var54, var3).getBytes("ISO-8859-1");
                                          var45 = var0;
                                          var52 = var4++;
                                          var63 = (var7[0] & 255L) << 56
                                             | (var7[1] & 255L) << 48
                                             | (var7[2] & 255L) << 40
                                             | (var7[3] & 255L) << 32
                                             | (var7[4] & 255L) << 24
                                             | (var7[5] & 255L) << 16
                                             | (var7[6] & 255L) << 8
                                             | var7[7] & 255L;
                                          var69 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 var43[var10001] = var71;
                                 if (var13 < var16) {
                                    continue label63;
                                 }

                                 var15 = "m\u0093È+IîM\u000bóxº¶ô`xõ";
                                 var16 = "m\u0093È+IîM\u000bóxº¶ô`xõ".length();
                                 var13 = 0;
                           }

                           byte var51 = var13;
                           var13 += 8;
                           var18 = var15.substring(var51, var13).getBytes("ISO-8859-1");
                           var43 = var17;
                           var10001 = var14++;
                           var60 = (var18[0] & 255L) << 56
                              | (var18[1] & 255L) << 48
                              | (var18[2] & 255L) << 40
                              | (var18[3] & 255L) << 32
                              | (var18[4] & 255L) << 24
                              | (var18[5] & 255L) << 16
                              | (var18[6] & 255L) << 8
                              | var18[7] & 255L;
                           var66 = 0;
                        }
                     }
                  }

                  var25 = var26.charAt(var39);
                  break;
               default:
                  var29[var27++] = var56;
                  if ((var39 += var25) < var28) {
                     var25 = var26.charAt(var39);
                     continue label81;
                  }

                  var26 = "Ú0ÌnäÐò5w^Ü\u0087U\u0080=ÿ \t\u001aûl÷»kuõÀé\u0092\u0088U{UpXF]\tùÚ\rìj\u0017D7ò¸S";
                  var28 = "Ú0ÌnäÐò5w^Ü\u0087U\u0080=ÿ \t\u001aûl÷»kuõÀé\u0092\u0088U{UpXF]\tùÚ\rìj\u0017D7ò¸S".length();
                  var25 = 16;
                  var39 = -1;
            }

            var40 = var26.substring(++var39, var39 + var25);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 7240;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = e.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])g.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            g.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/_I", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = d[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = e.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/_I" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 22154;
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
      long var5 = h[var3];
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
         throw new RuntimeException("a/_I", var15);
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
         throw new RuntimeException("a/_I" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 54;
         case 1 -> 10;
         case 2 -> 5;
         case 3 -> 17;
         case 4 -> 36;
         case 5 -> 37;
         case 6 -> 60;
         case 7 -> 56;
         case 8 -> 1;
         case 9 -> 40;
         case 10 -> 41;
         case 11 -> 39;
         case 12 -> 31;
         case 13 -> 12;
         case 14 -> 49;
         case 15 -> 19;
         case 16 -> 50;
         case 17 -> 46;
         case 18 -> 22;
         case 19 -> 15;
         case 20 -> 33;
         case 21 -> 0;
         case 22 -> 59;
         case 23 -> 3;
         case 24 -> 30;
         case 25 -> 21;
         case 26 -> 18;
         case 27 -> 57;
         case 28 -> 63;
         case 29 -> 52;
         case 30 -> 38;
         case 31 -> 25;
         case 32 -> 13;
         case 33 -> 24;
         case 34 -> 23;
         case 35 -> 14;
         case 36 -> 35;
         case 37 -> 48;
         case 38 -> 7;
         case 39 -> 16;
         case 40 -> 62;
         case 41 -> 58;
         case 42 -> 34;
         case 43 -> 11;
         case 44 -> 27;
         case 45 -> 55;
         case 46 -> 45;
         case 47 -> 53;
         case 48 -> 4;
         case 49 -> 32;
         case 50 -> 20;
         case 51 -> 9;
         case 52 -> 44;
         case 53 -> 2;
         case 54 -> 51;
         case 55 -> 28;
         case 56 -> 61;
         case 57 -> 8;
         case 58 -> 29;
         case 59 -> 42;
         case 60 -> 6;
         case 61 -> 26;
         case 62 -> 47;
         default -> 43;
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
      k[0] = "\u0001|G9";
      k[1] = "u.\u001bM\u0017L\u0000\u000e\u0010B\u0006\u0003}\u0016\u0003E\u000fJ\u0015";
      k[2] = "\u000b5U\u001f";
      k[3] = "\r\u0005i{";
      k[4] = "Ve\"*F4]j3e':Va7?";
      k[5] = "n&(<q*mv-AsEvh$3r~wq,A";
      k[6] = "\u0004,CJ\u0013|\u0001/J]#v=j\u001a\u0013\u001d{Yl\u0019\u0011C\u001f\u0007l\u0019\u0012G{\u0001o\u001bL#";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4], false, _I.class.getClassLoader());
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
            var12 = f(318756814533849L, 0L);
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
            var23 = f(318756814533849L, 0L);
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
            var23 = f(318756814533849L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'c' && var8 != 'N' && var8 != 213 && var8 != 231) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)k[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 186) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'K') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)k[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'c') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'N') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 213) {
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
         throw new RuntimeException("a/_I" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
