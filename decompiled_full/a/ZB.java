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

public class ZB extends Z2<IH> {
   public static final ZB w;
   private static final long a = odd.OL(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final ConcurrentMap g;
   private static final Map i;
   private static final Object[] j = new Object[46];
   private static final String[] l = new String[46];

   private ZB(long var1) {
      var1 = a ^ var1;
      String var10003 = a<"i">(27427, 7169789925822070718L ^ var1);
      List var10004 = List.of(
         new rr(a<"i">(954, 8081793619657135914L ^ var1), new lR(d<"ú">(-8517464270840637709L, var1), null, false), false),
         new rr(a<"i">(26831, 2868940804672846928L ^ var1), new lR(d<"ú">(-8517464270840637709L, var1), null, false), false),
         new rr(a<"i">(9898, 6545370727165932094L ^ var1), new lR(d<"ú">(-8517464270840637709L, var1), null, false), false),
         new rr(a<"i">(17096, 8880517180893845062L ^ var1), new lR(d<"ú">(-8517464270840637709L, var1), null, false), false),
         new rr(a<"i">(28649, 9140799079294008188L ^ var1), new lR(d<"ú">(-8517464270840637709L, var1), null, false), false),
         new rr(a<"i">(29488, 4404620642927503273L ^ var1), new lR(d<"ú">(-8517464270840637709L, var1), null, false), false),
         new rr(a<"i">(19349, 8209590178272501532L ^ var1), new lR(d<"ú">(-8517464270840637709L, var1), null, false), false),
         new rr(a<"i">(23179, 576939791707262488L ^ var1), new lR(d<"ú">(-8517464270840637709L, var1), null, false), false),
         new rr(a<"i">(647, 2496808701517010442L ^ var1), new lR(d<"ú">(-8517464270840637709L, var1), null, false), false)
      );
      Bn[] var10005 = new Bn[b<"k">(4733, 7134670144129327842L ^ var1)];
      var10005[0] = new Bn(a<"i">(15810, 614178269690145098L ^ var1), null);
      var10005[1] = new Bn(a<"i">(28504, 2787375730442763206L ^ var1), null);
      var10005[2] = new Bn(a<"i">(14645, 7579114408050732451L ^ var1), null);
      var10005[3] = new Bn(a<"i">(24294, 9136690349628410487L ^ var1), null);
      var10005[4] = new Bn(a<"i">(23873, 1394968032926157259L ^ var1), null);
      var10005[5] = new Bn(a<"i">(23327, 7929379425621954439L ^ var1), null);
      var10005[b<"k">(15852, 7539991207671287152L ^ var1)] = new Bn(a<"i">(24976, 7123337802109744386L ^ var1), null);
      var10005[b<"k">(18355, 8006990496115078954L ^ var1)] = new Bn(a<"i">(21606, 7569915197759340778L ^ var1), null);
      var10005[b<"k">(10714, 6571140713070385476L ^ var1)] = new Bn(a<"i">(28039, 3773166905816447260L ^ var1), null);
      var10005[b<"k">(18, 3312975714731552911L ^ var1)] = new Bn(
         a<"i">(5205, 2946101829356781769L ^ var1), new lR(d<"ú">(-8519469020453633210L, var1), a<"i">(15499, 6312036437651335172L ^ var1), false)
      );
      var10005[b<"k">(3737, 7370788352689929729L ^ var1)] = new Bn(a<"i">(23244, 2549929941677297243L ^ var1), null);
      var10005[b<"k">(26246, 6783691105624987164L ^ var1)] = new Bn(
         a<"i">(23675, 1790722499312077025L ^ var1), new lR(d<"ú">(-8519469020453633210L, var1), a<"i">(15499, 6312036437651335172L ^ var1), false)
      );
      super(new C7(var10003, var10004, List.of(var10005)), IH.class);
   }

   @Override
   public List<_A<?>> d() {
      long var1 = a ^ 60625469020020L;
      return List.of(d<"ú">(8628146741475655721L, var1));
   }

   public My k(IH var1, int var2) {
      long var3 = a ^ 130105065723270L;

      try {
         switch (var2) {
            case 0:
               return d<"õ">(var1, 3837391513191706204L, var3);
            case 1:
               return d<"õ">(var1, 3840939590788576046L, var3);
            case 2:
               return d<"õ">(var1, 3841089505546285342L, var3);
            case 3:
               return d<"õ">(var1, 3840865159448810418L, var3);
            case 4:
               return d<"õ">(var1, 3840449497261914842L, var3);
            case 5:
               return d<"õ">(var1, 3837230915030191812L, var3);
            case 6:
               return d<"õ">(var1, 3840700788248116322L, var3);
            case 7:
               return d<"õ">(var1, 3837712367577137142L, var3);
            case 8:
               return d<"õ">(var1, 3837634116381149311L, var3);
            default:
               throw d<"ï">(this, var2, 3841222604853309249L, var3);
         }
      } catch (Pl var5) {
         throw d<"ø">(var5, 3841153008637260656L, var3);
      }
   }

   public f3 D(IH var1, int var2) {
      long var3 = a ^ 75449575134920L;

      try {
         switch (var2) {
            case 0:
               return d<"õ">(var1, 3895042113998753268L, var3);
            case 1:
               return d<"õ">(var1, 3894754253695961097L, var3);
            case 2:
               return d<"õ">(var1, 3895183893947958190L, var3);
            case 3:
               return d<"õ">(var1, 3891111082840313243L, var3);
            case 4:
               return d<"õ">(var1, 3894905522541775062L, var3);
            case 5:
               return d<"õ">(var1, 3894948956307339552L, var3);
            case 6:
               return d<"õ">(var1, 3891816082458464173L, var3);
            case 7:
               return d<"õ">(var1, 3895116004213645348L, var3);
            case 8:
               return d<"õ">(var1, 3891647443956584177L, var3);
            case 9:
               return d<"õ">(var1, 3891506493431900505L, var3);
            case 10:
               return d<"õ">(var1, 3891745557323037335L, var3);
            case 11:
               return d<"õ">(var1, 3891539856869361183L, var3);
            default:
               throw d<"ï">(this, var2, 3891980158779917951L, var3);
         }
      } catch (Pl var5) {
         throw d<"ø">(var5, 3891310763961823294L, var3);
      }
   }

   public IH l() {
      return new IH();
   }

   static {
      long var20 = a ^ 82993178614894L;
      long var22 = var20 ^ 661693961645L;
      a();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[23];
      int var16 = 0;
      String var15 = "ª/i\u0098JëÑú\u0006Å/\u008eWr¶ü\u0010<ÿ[aSnNÉ\u0089\u0086k¤\u007f¤u]\u0010ß?O*\u009fH:si\u0090\u0090\u000eø<N9\u0010À\u0081)\u00922¨¦4J²Ô\u0096\u008dk\u0016ó ,´Ðô\u0096\u0090\u008b`ïXýä\u009bI{5\\Î¸\u000e+\u001a½\u0090KwÿÈrý]\u00ad\u0010JÆDÔ ¤\u009bo#\u001d\u0087\u0098²¡wÓ\u00103ádv+Ü}¤\u007fðfs\u009f\u00053\u0088\u0018#\u0082\f[&\u008b\u0080g*øÑ\t\u0001\u001e\u001cÒ¢`\u00adõ\u0091C\u0017E\u0018ÎÈÕ\u001fU\u001f´eRìHB]T\u0086\u009bQ+ÉP÷Û\u008c\u0007\u0018\u0005ÝQþµ\u001en©Ø£ió,§\u001d\u0089Ö@\u00824ÿ)xó\u0018Â\u00121ÚûàßjgKz¶\u0016\u009dÇV\u0017×\u001b\u001b\u0018&E.\u0010\u009b²{8n9\u0095\t;FHéÜ\fIg @\u008e\u0086®`}º¶©©J]e>º\u0003ÀF«æ§m¨\u0089¥Q\u009bú\u0015a(¤ ¾au\u0097$$ò|>9\u0088\u0001~G½ÞB¯3dH\u0095¾\u0014K¬²Ë¯é+ã \u0003,ÕkW\u0007mÇÑ9¯\u0014\u008d¥t¬\u000fÞßîþyu··ÜE³j\bÁ\u008d ~_ì£À$\u001c·1ÌÐ\u0002\u00adÜ\u00930\u0080.Qa.\u009eÀåÀ\u008d\u0015 L\u0086ö]\u0018.ßÞC\u0015CXNªbñÆ\u001a»®;á\u008cÛÔ\n\u0085\u0081B\u0010\"iP¢-\u001c\u0098\u0014\u001b<©\u009d÷4OÞ\u0010oqÖLÒÂYq¯¸\u0084_\u0098Á¦\b\u0010\u0001\u007f\u009f°W\u0098lÅON¬I\u0013yÊ\f\u0010¼\u008c\f\u0085¸´È7h\u0081S÷=\u0085¡ö";
      int var17 = "ª/i\u0098JëÑú\u0006Å/\u008eWr¶ü\u0010<ÿ[aSnNÉ\u0089\u0086k¤\u007f¤u]\u0010ß?O*\u009fH:si\u0090\u0090\u000eø<N9\u0010À\u0081)\u00922¨¦4J²Ô\u0096\u008dk\u0016ó ,´Ðô\u0096\u0090\u008b`ïXýä\u009bI{5\\Î¸\u000e+\u001a½\u0090KwÿÈrý]\u00ad\u0010JÆDÔ ¤\u009bo#\u001d\u0087\u0098²¡wÓ\u00103ádv+Ü}¤\u007fðfs\u009f\u00053\u0088\u0018#\u0082\f[&\u008b\u0080g*øÑ\t\u0001\u001e\u001cÒ¢`\u00adõ\u0091C\u0017E\u0018ÎÈÕ\u001fU\u001f´eRìHB]T\u0086\u009bQ+ÉP÷Û\u008c\u0007\u0018\u0005ÝQþµ\u001en©Ø£ió,§\u001d\u0089Ö@\u00824ÿ)xó\u0018Â\u00121ÚûàßjgKz¶\u0016\u009dÇV\u0017×\u001b\u001b\u0018&E.\u0010\u009b²{8n9\u0095\t;FHéÜ\fIg @\u008e\u0086®`}º¶©©J]e>º\u0003ÀF«æ§m¨\u0089¥Q\u009bú\u0015a(¤ ¾au\u0097$$ò|>9\u0088\u0001~G½ÞB¯3dH\u0095¾\u0014K¬²Ë¯é+ã \u0003,ÕkW\u0007mÇÑ9¯\u0014\u008d¥t¬\u000fÞßîþyu··ÜE³j\bÁ\u008d ~_ì£À$\u001c·1ÌÐ\u0002\u00adÜ\u00930\u0080.Qa.\u009eÀåÀ\u008d\u0015 L\u0086ö]\u0018.ßÞC\u0015CXNªbñÆ\u001a»®;á\u008cÛÔ\n\u0085\u0081B\u0010\"iP¢-\u001c\u0098\u0014\u001b<©\u009d÷4OÞ\u0010oqÖLÒÂYq¯¸\u0084_\u0098Á¦\b\u0010\u0001\u007f\u009f°W\u0098lÅON¬I\u0013yÊ\f\u0010¼\u008c\f\u0085¸´È7h\u0081S÷=\u0085¡ö"
         .length();
      char var14 = 16;
      int var26 = -1;

      label54:
      while (true) {
         String var27 = var15.substring(++var26, var26 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var27.getBytes("ISO-8859-1"));
            String var38 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var38;
                  if ((var26 += var14) >= var17) {
                     c = var18;
                     d = new ConcurrentHashMap();
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[7];
                     int var3 = 0;
                     String var4 = "\u0001ÇÐ]F\u009aaA\"ª\u008cd\u008c\\´|Ç¥õ+ïÀß\u009f\u0081áÉ\u001co\u0017\rºµo\u0003`\r\t!q";
                     int var5 = "\u0001ÇÐ]F\u009aaA\"ª\u008cd\u008c\\´|Ç¥õ+ïÀß\u009f\u0081áÉ\u001co\u0017\rºµo\u0003`\r\t!q".length();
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
                                    f = var6;
                                    g = new ConcurrentHashMap();
                                    w = new ZB(var22);
                                    return;
                                 }
                                 break;
                              default:
                                 var30[var10001] = var47;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "ÿñy\u0017é§f\u0002B\u0087\u0096\u0092\u0007pz£";
                                 var5 = "ÿñy\u0017é§f\u0002B\u0087\u0096\u0092\u0007pz£".length();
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

                  var14 = var15.charAt(var26);
                  break;
               default:
                  var18[var16++] = var38;
                  if ((var26 += var14) < var17) {
                     var14 = var15.charAt(var26);
                     continue label54;
                  }

                  var15 = "%\u0090\u0004\u008c£\u00911Ä¼\u0089õ\u0005:V(´\u0010×$)\u0096ØÅ\u0083À:ì# í³l\"";
                  var17 = "%\u0090\u0004\u008c£\u00911Ä¼\u0089õ\u0005:V(´\u0010×$)\u0096ØÅ\u0083À:ì# í³l\"".length();
                  var14 = 16;
                  var26 = -1;
            }

            var27 = var15.substring(++var26, var26 + var14);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 7519;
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
         throw new RuntimeException("a/ZB", var11);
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
         throw new RuntimeException("a/ZB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31071;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = g.get(var14);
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
      Object[] var9 = (Object[])i.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            i.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/ZB", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = g.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/ZB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      }

      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 57;
         case 1 -> 40;
         case 2 -> 21;
         case 3 -> 14;
         case 4 -> 63;
         case 5 -> 8;
         case 6 -> 38;
         case 7 -> 30;
         case 8 -> 46;
         case 9 -> 33;
         case 10 -> 26;
         case 11 -> 60;
         case 12 -> 47;
         case 13 -> 36;
         case 14 -> 16;
         case 15 -> 18;
         case 16 -> 53;
         case 17 -> 56;
         case 18 -> 37;
         case 19 -> 45;
         case 20 -> 19;
         case 21 -> 32;
         case 22 -> 4;
         case 23 -> 24;
         case 24 -> 2;
         case 25 -> 5;
         case 26 -> 34;
         case 27 -> 6;
         case 28 -> 42;
         case 29 -> 59;
         case 30 -> 0;
         case 31 -> 35;
         case 32 -> 23;
         case 33 -> 43;
         case 34 -> 10;
         case 35 -> 52;
         case 36 -> 12;
         case 37 -> 41;
         case 38 -> 62;
         case 39 -> 9;
         case 40 -> 11;
         case 41 -> 54;
         case 42 -> 13;
         case 43 -> 20;
         case 44 -> 44;
         case 45 -> 55;
         case 46 -> 31;
         case 47 -> 22;
         case 48 -> 28;
         case 49 -> 51;
         case 50 -> 39;
         case 51 -> 3;
         case 52 -> 15;
         case 53 -> 50;
         case 54 -> 7;
         case 55 -> 1;
         case 56 -> 58;
         case 57 -> 27;
         case 58 -> 49;
         case 59 -> 25;
         case 60 -> 61;
         case 61 -> 48;
         case 62 -> 29;
         default -> 17;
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

   private static void a() {
      j[0] = "q\u00155V";
      j[1] = "\u000f\u0011;\u001c";
      j[2] = "\u0002s<E";
      j[3] = int.class;
      l[3] = "java/lang/Integer";
      j[4] = "1W\bJ";
      j[5] = "\u0007=}_";
      j[6] = "r\u000f|A";
      j[7] = "kY)r";
      j[8] = "$\u0018y@";
      j[9] = "O\u001fpI";
      j[10] = ";\u001a\u0004\u0019\u0004;0\u0015\u0015Vc95\u001e\n7_#\u001e\u001d0\u0017_95\b7\u0000I2!\u000f\u001b\u0017D";
      j[11] = "p\u001dq\u0007";
      j[12] = "V\"fi";
      j[13] = "\b\u001b>\u001d";
      j[14] = "\u0014v:e";
      j[15] = "\u0017\u0010\u0005T\u007fg\u001c\u001f\u0014\u001b\u001ei\u0017\u0014\u0010A";
      j[16] = "\u001cB'\u0014\u000f|V\u00070LoY'\u0003+\u0011_~\u001a\u0001qI\u0001";
      j[17] = "C\u001fCB u\u001eOGL[N\rq\u0012Zep@\nS\u000e<k";
      j[18] = "I)\u0003`/4\u0006cZ\u001c9\u000e\u000b4\u0004xjiH \u0002vP3[g^&7pOaP\u001c";
      j[19] = "\u0016YXFzVY\u0013\u0001:ZlSN_@a\u0002\u0013Q\u000b\\\u0005S\tN]]a\t\u0018\u0013\u001b:";
      j[20] = "%a$E?\u0016u0$\u0005Y\u0005L6z\u0014h\u001d!f+\u0014(";
      j[21] = "\u0011]\u0010{B?\u0014Y\u0011j#\u001dX'UdD(S\u001e\nwB+";
      j[22] = "Y^g[#p\\ZfJBR\u000e$\"D%g\u001b\u001d}W#d";
      j[23] = "\u0015(T\u0001\n\u0015_mCYj..iX\u0004Z\u0017\u0013k\u0002\\\u0004";
      j[24] = "P\u00014Ebh\rQ0K\u0019S\u001foe]'mS\u0014$\t~v";
      j[25] = "/]F\u0003q`e\u0018Q[\u0011[k \u0015\u0001u+m\u001d\u0017[-u";
      j[26] = "q%41<y;`#i\\zJd84l{wfbl2";
      j[27] = "\u0017\u0019(V+\u0004JI,XP?HwyNn\u0001\u0014\f8\u001a7\u001a";
      j[28] = "{+\u0018\\S\r4aA M7><\u001fZHY~#KF,\bd<\u001dGHRua[ ";
      j[29] = "Fo!maW\u001b?%c\u001al:\u0001pu$REz1!}I";
      j[30] = "=;p\u001bV+),\u0014>i&/2{K\u001b28";
      j[31] = " \u001d^\u001d\u0016W}MZ\u0013ml`s\u000f\u0005SR#\bNQ\nI";
      j[32] = "Dw\u0001$\u0016J\u0019'\u0005*mq \u0019P<SOGb\u0011h\nT";
      j[33] = "W353\bt\u001dv\"khHl~3l\u000f2\u0017?g5\u0014";
      j[34] = "}:\u0003Q\u0006Yi-gG9To3\b\u0001K@x";
      j[35] = "qHI[=\u0015;\r^\u0003]\u0017J\tE^m\u0017w\u000b\u001f\u00063";
      j[36] = "{)\u0011\u0011;\u000b4cHm\b1=#P\f%L8'Q\u001dD\u000bcgR\t*K|3Nm\u007f\r=c\u0010\u0017{N}2(";
      j[37] = "\u001c\t&%;wAY\"+@LZg{7$%[Zym|{";
      j[38] = "=T\u0010o\b\u0015w\u0011\u00077h\u0001\u0006\u0015\u001cjX\u0017;\u0017F2\u0006";
      j[39] = ":\u0011&52!?\u0015'$S\u0003dkb77lzV`mo2";
      j[40] = "#q\u001eS\u001b\u0014i4\t\u000b{>\u00180\u0012VK\u0016%2H\u000e\u0015";
      j[41] = "\u007f \u001eU^\u00065e\t\r>\u001cDa\u0012P\u000e\u0004ycH\bP";
      j[42] = "mqIsZ=6qN(fg!\u000b\u0006xXj`pG,\u0001q";
      j[43] = "F\u007f\u001b(S|\t5BTOF\u0000uZ5M;\u0005q[$,|^1X0B<AeDT\u001d{\u0006}\u00199K9\\w\"";
      j[44] = "V5\u0001\u0006\t0\u000be\u0005\br\u000b\r[P\u001eL5U \u0011J\u0015.";
      j[45] = "!o\u0016x_^n%O\u0004DdgeWeA\u0019baVt ";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4], false, ZB.class.getClassLoader());
            j[var4] = var5;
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
      Object var5 = j[var4];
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
            j[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  j[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(1056393678583463L, 0L);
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
      Object var5 = j[var4];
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
            j[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(1056393678583463L, 0L);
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
                  j[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(1056393678583463L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 245 && var8 != 211 && var8 != 250 && var8 != 212) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)j[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 239) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 248) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)j[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 245) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 211) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 250) {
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
         throw new RuntimeException("a/ZB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
