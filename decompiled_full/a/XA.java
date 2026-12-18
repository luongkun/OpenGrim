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

public class XA extends PC<cO> {
   public static final XA B;
   private static final long a = odd.YG(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final ConcurrentMap g;
   private static final Map h;
   private static final Object[] i = new Object[7];
   private static final String[] k = new String[7];

   private XA(long var1) {
      var1 = a ^ var1;
      String var10003 = a<"c">(23085, 3447950171315827060L ^ var1);
      CNr[] var10004 = new CNr[b<"m">(20032, 3662202159590516806L ^ var1)];
      var10004[0] = new CNr(a<"c">(4543, 3520015087505292008L ^ var1), new lR(f9.g, null, false), true);
      var10004[1] = new CNr(a<"c">(9769, 4564514643421498746L ^ var1), new lR(f9.g, null, false), true);
      var10004[2] = new CNr(a<"c">(32300, 7056894837961643383L ^ var1), new lR(f9.K, null, false), true);
      var10004[3] = new CNr(a<"c">(11999, 2131404547714647433L ^ var1), new lR(f9.q, null, false), true);
      var10004[4] = new CNr(a<"c">(19047, 5913418713375924531L ^ var1), new lR(f9.B, a<"c">(27476, 2714414316061605899L ^ var1), false), true);
      var10004[5] = new CNr(a<"c">(25139, 239227564762220902L ^ var1), new lR(f9.q, null, false), true);
      var10004[b<"m">(15200, 5727191997292240224L ^ var1)] = new CNr(a<"c">(2657, 8174187842496733489L ^ var1), new lR(f9.q, null, false), true);
      var10004[b<"m">(6332, 5914983045640060601L ^ var1)] = new CNr(a<"c">(10031, 8124360113358441585L ^ var1), new lR(f9.K, null, false), true);
      var10004[b<"m">(19897, 4369552319175306168L ^ var1)] = new CNr(a<"c">(21869, 8752876144515644988L ^ var1), new lR(f9.g, null, false), true);
      var10004[b<"m">(21751, 5010460526959145712L ^ var1)] = new CNr(a<"c">(24539, 7352305490797655169L ^ var1), new lR(f9.q, null, false), true);
      var10004[b<"m">(28034, 546886525014117254L ^ var1)] = new CNr(a<"c">(17064, 7847284171818920419L ^ var1), new lR(f9.q, null, false), true);
      super(
         new ma(
            var10003,
            List.of(var10004),
            List.of(
               new Fn(a<"c">(28431, 3346965507168846941L ^ var1), List.of()),
               new Fn(a<"c">(22915, 7814874051755569886L ^ var1), List.of()),
               new Fn(a<"c">(4521, 7491391074226649841L ^ var1), List.of()),
               new Fn(a<"c">(505, 3972596052079815333L ^ var1), List.of())
            ),
            List.of()
         ),
         cO.class
      );
   }

   @Override
   public List<_A<?>> s() {
      return List.of(_q.K);
   }

   public HQ a(cO var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.h;
            case 1:
               return var1.Q;
            case 2:
               return var1.H;
            case 3:
               return var1.c;
            case 4:
               return var1.V;
            case 5:
               return var1.O;
            case 6:
               return var1.W;
            case 7:
               return var1.X;
            case 8:
               return var1.w;
            case 9:
               return var1.x;
            case 10:
               return var1.a;
            default:
               throw this.b(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public void W(cO param1, int param2, DA param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/XA.a J
      // 03: ldc2_w 105572868346133
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w 4258796274785302317
      // 0c: lload 4
      // 0e: invokedynamic ß (JJ)[I bsm=a/XA.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 6
      // 15: iload 2
      // 16: tableswitch 122 0 3 30 53 76 99
      // 34: aload 1
      // 35: invokevirtual a/cO.E ()V
      // 38: aload 6
      // 3a: ifnull a1
      // 3d: goto 4b
      // 40: ldc2_w 4258894041962834966
      // 43: lload 4
      // 45: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/XA.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: aload 1
      // 4c: invokevirtual a/cO.C ()V
      // 4f: aload 6
      // 51: ifnull a1
      // 54: goto 62
      // 57: ldc2_w 4258894041962834966
      // 5a: lload 4
      // 5c: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/XA.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: athrow
      // 62: aload 1
      // 63: invokevirtual a/cO.i ()V
      // 66: aload 6
      // 68: ifnull a1
      // 6b: goto 79
      // 6e: ldc2_w 4258894041962834966
      // 71: lload 4
      // 73: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/XA.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: aload 1
      // 7a: invokevirtual a/cO.n ()V
      // 7d: aload 6
      // 7f: ifnull a1
      // 82: goto 90
      // 85: ldc2_w 4258894041962834966
      // 88: lload 4
      // 8a: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/XA.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: athrow
      // 90: aload 0
      // 91: iload 2
      // 92: invokevirtual a/XA.F (I)Ljava/lang/IndexOutOfBoundsException;
      // 95: athrow
      // 96: ldc2_w 4258894041962834966
      // 99: lload 4
      // 9b: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/XA.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0: athrow
      // a1: return
      // try (8 -> 14): 15 a/Pl
      // try (10 -> 23): 24 a/Pl
      // try (19 -> 32): 33 a/Pl
      // try (28 -> 41): 42 a/Pl
      // try (37 -> 50): 50 a/Pl
   }

   public Object G(cO var1, int var2) {
      throw this.P(var2);
   }

   static {
      long var20 = a ^ 107116486919767L;
      long var22 = var20 ^ 54430128508621L;
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[17];
      int var16 = 0;
      String var15 = "xÓ÷W«¤<>èÄ¼P¢ïº^\u0010ÎU©Þß\u008fª\f1Î\u001aÖ|\u0016`ã \u0007ßÕ;8g¿&¨e#\u0019«\u0081õXsBåÚ\u007f[dþç\u009d®¼ÚÜò_\u0018\u007f\u0014N\u001cÕJÜ\u001eáZ\u0084Ü]~\u009aQª\u0010vÉ\tÎYh \u001bÏl¸=|ëB\b¬\u009dÊ\u0081Ý¥G×W¯\u0013òó\u001bT6Y\u007fá45aí\u0010þAf¹<\t¥F\u0087QØ2Plh/\u0010V\u0082¤ø¬ê\u0083£<\u008fÄ¢¹\\\u00008\u0018s«\u0081\u0082V\nG_\u0087T}eb÷R=ð\u008f¡`TúCë\u0010)]²Ä_¾¼_w&\u0099A='\u008dê\u0018,\u0002BT(Å¡:÷â\u0099~oô:¸Á·\u0083E¨ÈeL\u0010{½qé\u0010÷\fÌ\u0011Å\u000eÈ\u008bE\u007fl\u0010ö\u0081cà\u0081(ÿ\u00015¨ß·üm·á\u0010Å½\u0002Ã´¢^gl\u0088m\r½\u009e\u0081^\u0018[».ÓeDe\\üÑMàÆ\u0004eÌ~ä?\u0083\u0083[=`\u0010\u0011h-\u009e¼é\u0018jT¾\u0006¼\u009c\u00ad¥?";
      int var17 = "xÓ÷W«¤<>èÄ¼P¢ïº^\u0010ÎU©Þß\u008fª\f1Î\u001aÖ|\u0016`ã \u0007ßÕ;8g¿&¨e#\u0019«\u0081õXsBåÚ\u007f[dþç\u009d®¼ÚÜò_\u0018\u007f\u0014N\u001cÕJÜ\u001eáZ\u0084Ü]~\u009aQª\u0010vÉ\tÎYh \u001bÏl¸=|ëB\b¬\u009dÊ\u0081Ý¥G×W¯\u0013òó\u001bT6Y\u007fá45aí\u0010þAf¹<\t¥F\u0087QØ2Plh/\u0010V\u0082¤ø¬ê\u0083£<\u008fÄ¢¹\\\u00008\u0018s«\u0081\u0082V\nG_\u0087T}eb÷R=ð\u008f¡`TúCë\u0010)]²Ä_¾¼_w&\u0099A='\u008dê\u0018,\u0002BT(Å¡:÷â\u0099~oô:¸Á·\u0083E¨ÈeL\u0010{½qé\u0010÷\fÌ\u0011Å\u000eÈ\u008bE\u007fl\u0010ö\u0081cà\u0081(ÿ\u00015¨ß·üm·á\u0010Å½\u0002Ã´¢^gl\u0088m\r½\u009e\u0081^\u0018[».ÓeDe\\üÑMàÆ\u0004eÌ~ä?\u0083\u0083[=`\u0010\u0011h-\u009e¼é\u0018jT¾\u0006¼\u009c\u00ad¥?"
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
                     b = var18;
                     c = new ConcurrentHashMap();
                     h = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[6];
                     int var3 = 0;
                     String var4 = "\u0001)\u001eY\r¯«Âya\u0019\u0015÷\u0013N'\u0082Á\u0097\u000e\u0098îÂ¹\u0014ý}\u008f\u0096\u0015\u009c*";
                     int var5 = "\u0001)\u001eY\r¯«Âya\u0019\u0015÷\u0013N'\u0082Á\u0097\u000e\u0098îÂ¹\u0014ý}\u008f\u0096\u0015\u009c*".length();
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
                                    B = new XA(var22);
                                    return;
                                 }
                                 break;
                              default:
                                 var30[var10001] = var47;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "éCÅ\u009f2\u0082\u000eÓ\u001f¶ÊK·9\u001fÁ";
                                 var5 = "éCÅ\u009f2\u0082\u000eÓ\u001f¶ÊK·9\u001fÁ".length();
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

                  var15 = "\u001f ½(\u0082¡\u0003ù\u0089\u001e\u0089'®½xq\u0010\u0016á\r\u0084W`>éUý¢w;Áz\u0092";
                  var17 = "\u001f ½(\u0082¡\u0003ù\u0089\u001e\u0089'®½xq\u0010\u0016á\r\u0084W`>éUý¢w;Áz\u0092".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 9153;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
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
         throw new RuntimeException("a/XA", var11);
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
         throw new RuntimeException("a/XA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 28319;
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
      Object[] var9 = (Object[])h.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            h.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/XA", var15);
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
         throw new RuntimeException("a/XA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      }

      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 15;
         case 1 -> 1;
         case 2 -> 25;
         case 3 -> 8;
         case 4 -> 27;
         case 5 -> 11;
         case 6 -> 51;
         case 7 -> 28;
         case 8 -> 58;
         case 9 -> 57;
         case 10 -> 60;
         case 11 -> 41;
         case 12 -> 23;
         case 13 -> 36;
         case 14 -> 59;
         case 15 -> 14;
         case 16 -> 2;
         case 17 -> 48;
         case 18 -> 6;
         case 19 -> 17;
         case 20 -> 26;
         case 21 -> 61;
         case 22 -> 46;
         case 23 -> 38;
         case 24 -> 44;
         case 25 -> 35;
         case 26 -> 52;
         case 27 -> 39;
         case 28 -> 37;
         case 29 -> 9;
         case 30 -> 50;
         case 31 -> 21;
         case 32 -> 49;
         case 33 -> 34;
         case 34 -> 63;
         case 35 -> 45;
         case 36 -> 10;
         case 37 -> 54;
         case 38 -> 30;
         case 39 -> 29;
         case 40 -> 56;
         case 41 -> 12;
         case 42 -> 40;
         case 43 -> 3;
         case 44 -> 7;
         case 45 -> 47;
         case 46 -> 53;
         case 47 -> 32;
         case 48 -> 22;
         case 49 -> 42;
         case 50 -> 55;
         case 51 -> 33;
         case 52 -> 0;
         case 53 -> 31;
         case 54 -> 43;
         case 55 -> 16;
         case 56 -> 62;
         case 57 -> 20;
         case 58 -> 5;
         case 59 -> 18;
         case 60 -> 24;
         case 61 -> 13;
         case 62 -> 4;
         default -> 19;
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

      k[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      i[0] = "rs\u0018@";
      i[1] = "{\u0013";
      i[2] = "e:V\u0006";
      i[3] = "Q\u001e\u0004\\";
      i[4] = "W5\u00015-<\\:\u0010zL2W1\u0014 ";
      i[5] = "\u0012C}\\1CY\u0018=-s-\u0010\u0018n\u00166\u0016XH0D\u000f";
      i[6] = "9\u001e\nCUem\u0010\u001d\u0010*`\u0000U\u001d\u0016T6p\u0005\u001e\u0013T\t:\u0003\u0018\u0001\u0015yj\u0000\u001d\u0001*";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4], false, XA.class.getClassLoader());
            i[var4] = var5;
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            i[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(288026397065809L, 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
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
            i[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(288026397065809L, 0L);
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
            var23 = f(288026397065809L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 186 && var8 != 204 && var8 != 'r' && var8 != 237) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'g') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 223) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 186) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 204) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'r') {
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
         throw new RuntimeException("a/XA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
