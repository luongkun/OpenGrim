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

public class _h extends _A<nB> {
   public static final _h P;
   public static final long l;
   public static final long B;
   public static final long Q;
   public static final long S;
   public static final long o;
   public static final long r;
   public static final long F;
   public static final long h;
   public static final long z;
   private static final long a = odd.GI(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[25];
   private static final String[] f = new String[25];

   private _h(long var1) {
      var1 = a ^ var1;
      super(
         new QR(
            a<"i">(31784, 305698966397848097L ^ var1),
            List.of(
               new FC(a<"i">(9716, 7413783063707636723L ^ var1), new lR(b<"F">(-3113147405484571549L, var1), null, false)),
               new FC(a<"i">(4194, 8482587853491136104L ^ var1), new lR(b<"F">(-3112769727108624922L, var1), null, false)),
               new FC(a<"i">(17597, 2957070123507200691L ^ var1), new lR(b<"F">(-3113147405484571549L, var1), null, false)),
               new FC(a<"i">(29103, 3843375639951738793L ^ var1), new lR(b<"F">(-3112751376835696636L, var1), null, false)),
               new FC(a<"i">(22274, 3256137534728675591L ^ var1), new lR(b<"F">(-3112769727108624922L, var1), null, false)),
               new FC(a<"i">(4571, 3725556822751143891L ^ var1), new lR(b<"F">(-3112751376835696636L, var1), null, false)),
               new FC(a<"i">(32501, 7225776163748579578L ^ var1), new lR(b<"F">(-3113331317167937206L, var1), null, false)),
               new FC(a<"i">(32483, 8082676998680774894L ^ var1), new lR(b<"F">(-3113147405484571549L, var1), null, false)),
               new FC(a<"i">(19062, 3913223875568155773L ^ var1), new lR(b<"F">(-3112769727108624922L, var1), null, false))
            ),
            List.of(a<"i">(20945, 781256144568494045L ^ var1))
         ),
         nB.class
      );
   }

   @Override
   public List<_A<?>> y() {
      return List.of();
   }

   public boolean a(nB param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_h.a J
      // 03: ldc2_w 3314187884872
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 31694176684029
      // 0d: lxor
      // 0e: lstore 5
      // 10: pop2
      // 11: ldc2_w 3109369156732643779
      // 14: lload 3
      // 15: invokedynamic d (JJ)[I bsm=a/_h.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: astore 7
      // 1c: iload 2
      // 1d: aload 7
      // 1f: ifnull 63
      // 22: lookupswitch 101 3 1 44 4 68 8 79
      // 44: ldc2_w 3109420645511341071
      // 47: lload 3
      // 48: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/_h.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: aload 1
      // 4f: bipush 0
      // 50: anewarray 128
      // 53: invokevirtual a/nB.Y ([Ljava/lang/Object;)Z
      // 56: goto 63
      // 59: ldc2_w 3109420645511341071
      // 5c: lload 3
      // 5d: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/_h.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: goto 9c
      // 66: aload 1
      // 67: bipush 0
      // 68: anewarray 128
      // 6b: invokevirtual a/nB.q ([Ljava/lang/Object;)Z
      // 6e: goto 9c
      // 71: aload 1
      // 72: lload 5
      // 74: bipush 1
      // 75: anewarray 128
      // 78: dup_x2
      // 79: dup_x2
      // 7a: pop
      // 7b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7e: bipush 0
      // 7f: swap
      // 80: aastore
      // 81: invokevirtual a/nB.n ([Ljava/lang/Object;)Z
      // 84: goto 9c
      // 87: aload 0
      // 88: iload 2
      // 89: ldc2_w 3107799381821960714
      // 8c: lload 3
      // 8d: invokedynamic F (JJ)La/f9; bsm=a/_h.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: ldc2_w 3107961860582478538
      // 95: lload 3
      // 96: invokedynamic x (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/_h.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: athrow
      // 9c: ireturn
      // try (14 -> 18): 18 a/Pl
      // try (17 -> 26): 27 a/Pl
   }

   public int A(nB param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_h.a J
      // 03: ldc2_w 10559558009330
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -5504321925640130183
      // 0b: lload 3
      // 0c: invokedynamic d (JJ)[I bsm=a/_h.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: iload 2
      // 14: aload 5
      // 16: ifnull 57
      // 19: lookupswitch 83 3 0 45 2 65 7 76
      // 3c: ldc2_w -5504266244377690955
      // 3f: lload 3
      // 40: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/_h.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: aload 1
      // 47: invokevirtual a/nB.X ()I
      // 4a: goto 57
      // 4d: ldc2_w -5504266244377690955
      // 50: lload 3
      // 51: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/_h.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: goto 81
      // 5a: aload 1
      // 5b: bipush 0
      // 5c: anewarray 128
      // 5f: invokevirtual a/nB.e ([Ljava/lang/Object;)I
      // 62: goto 81
      // 65: aload 1
      // 66: invokevirtual a/nB.w ()I
      // 69: goto 81
      // 6c: aload 0
      // 6d: iload 2
      // 6e: ldc2_w -5504017724758252747
      // 71: lload 3
      // 72: invokedynamic F (JJ)La/f9; bsm=a/_h.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: ldc2_w -5504603529124083088
      // 7a: lload 3
      // 7b: invokedynamic x (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/_h.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: athrow
      // 81: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public float M(nB var1, int var2) {
      long var3 = a ^ 33553285757171L;
      long var5 = var3 ^ 15221739972154L;

      try {
         switch (var2) {
            case 6:
               return var1.g(new Object[]{var5});
         }
      } catch (Pl var7) {
         throw b<"d">(var7, 5376730735252620724L, var3);
      }

      throw b<"x">(this, var2, b<"F">(5376175699822360349L, var3), 5375801931739132785L, var3);
   }

   public CharSequence U(nB var1, int var2) {
      long var3 = a ^ 49512227910042L;
      long var5 = var3 ^ 10772111604771L;
      long var7 = var3 ^ 111513987752632L;

      try {
         switch (var2) {
            case 3:
               return var1.i(new Object[]{var7});
            case 5:
               return var1.u(new Object[]{var5});
            default:
               throw b<"x">(this, var2, b<"F">(4896328034112585530L, var3), 4896429689146931736L, var3);
         }
      } catch (Pl var9) {
         throw b<"d">(var9, 4896766972819426525L, var3);
      }
   }

   public Object x(nB var1, int var2) {
      long var3 = a ^ 115042776358590L;
      throw b<"x">(this, var2, b<"F">(7841387899784635638L, var3), 7842976396989650236L, var3);
   }

   static {
      long var20 = a ^ 54963532557116L;
      long var22 = var20 ^ 118621267083250L;
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[11];
      int var16 = 0;
      String var15 = "ä\u009b%Ü)8ç¡Þ\u0012EUºmvÐ\u0010+\u0085¶õÃ\u008b\n¹o\"m±\u0019egý\u0010åWÑ÷\u0017< \u0082ó@Áê\u008b\f9\u001f .ó\u0091>[¨\u0087wÎ\tý^~\u0019*\u0013J¹iU\u001cül)\u0091&\u009c0gDs\u0014 »¨\u00ad5Â\n\u001a\u0016\u0016õ\u0004 ªÜ4 uá¶óù\u0094\u0018uç=\u0095#M\u001bz\"\u0010?\u001f\u0090\u0099\u0095Þ¡ï§{g&ï\bØT Úu\u009e,\u0014¼JÚ&Â3ÍSFY\u0080\u0094TÂZûÐQg{¯Î\b\u0001ìXi\u0010|SÓ\u0081\u0099ºB\u0006\u008bi¸\u0003\u0089U½(\u0010½\u0013Î»V\bm´Ò\u001c\u0089ì\u0090\u0007É\u0018";
      int var17 = "ä\u009b%Ü)8ç¡Þ\u0012EUºmvÐ\u0010+\u0085¶õÃ\u008b\n¹o\"m±\u0019egý\u0010åWÑ÷\u0017< \u0082ó@Áê\u008b\f9\u001f .ó\u0091>[¨\u0087wÎ\tý^~\u0019*\u0013J¹iU\u001cül)\u0091&\u009c0gDs\u0014 »¨\u00ad5Â\n\u001a\u0016\u0016õ\u0004 ªÜ4 uá¶óù\u0094\u0018uç=\u0095#M\u001bz\"\u0010?\u001f\u0090\u0099\u0095Þ¡ï§{g&ï\bØT Úu\u009e,\u0014¼JÚ&Â3ÍSFY\u0080\u0094TÂZûÐQg{¯Î\b\u0001ìXi\u0010|SÓ\u0081\u0099ºB\u0006\u008bi¸\u0003\u0089U½(\u0010½\u0013Î»V\bm´Ò\u001c\u0089ì\u0090\u0007É\u0018"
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
                     Cipher var1;
                     var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var2 = 1; var2 < 8; var2++) {
                        var10003[var2] = (byte)(var20 << var2 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var0 = new long[9];
                     int var4 = 0;
                     String var5 = "î}\u000eø\u0011;\u009b\u0081b\u0012ÞcoÇj::\u009etó¡\u0097P)Pc]#¬þ\u0000Èéë\fU4\u0083(ßÊÉ\u0099V©\u0016\u0005þl \u0017õ\fîçS";
                     int var6 = "î}\u000eø\u0011;\u009b\u0081b\u0012ÞcoÇj::\u009etó¡\u0097P)Pc]#¬þ\u0000Èéë\fU4\u0083(ßÊÉ\u0099V©\u0016\u0005þl \u0017õ\fîçS"
                        .length();
                     byte var3 = 0;

                     label36:
                     while (true) {
                        var10001 = var3;
                        var3 += 8;
                        byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
                        long[] var30 = var0;
                        var10001 = var4++;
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
                                 if (var3 >= var6) {
                                    o = var0[1];
                                    F = var0[0];
                                    S = var0[7];
                                    z = var0[6];
                                    r = var0[8];
                                    h = var0[4];
                                    l = var0[3];
                                    Q = var0[2];
                                    B = var0[5];
                                    P = new _h(var22);
                                    return;
                                 }
                                 break;
                              default:
                                 var30[var10001] = var47;
                                 if (var3 < var6) {
                                    continue label36;
                                 }

                                 var5 = "\t¢ìeÖÝ\u008ek~û®:£-°ì";
                                 var6 = "\t¢ìeÖÝ\u008ek~û®:£-°ì".length();
                                 var3 = 0;
                           }

                           byte var36 = var3;
                           var3 += 8;
                           var7 = var5.substring(var36, var3).getBytes("ISO-8859-1");
                           var30 = var0;
                           var10001 = var4++;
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

                  var15 = "\u001c\u0095ñrü=ñJ\u0083¡\u0016 é[!T\u0010\u0002¡\u0082ÌÀ+Õ\u007f+2»_\u0016Ù\u009dª";
                  var17 = "\u001c\u0095ñrü=ñJ\u0083¡\u0016 é[!T\u0010\u0002¡\u0082ÌÀ+Õ\u007f+2»_\u0016Ù\u009dª".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 8897;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])d.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/_h", var11);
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
         throw new RuntimeException("a/_h" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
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
         case 0 -> 42;
         case 1 -> 58;
         case 2 -> 7;
         case 3 -> 10;
         case 4 -> 62;
         case 5 -> 45;
         case 6 -> 15;
         case 7 -> 53;
         case 8 -> 5;
         case 9 -> 48;
         case 10 -> 23;
         case 11 -> 6;
         case 12 -> 25;
         case 13 -> 30;
         case 14 -> 16;
         case 15 -> 26;
         case 16 -> 47;
         case 17 -> 18;
         case 18 -> 61;
         case 19 -> 50;
         case 20 -> 28;
         case 21 -> 0;
         case 22 -> 51;
         case 23 -> 21;
         case 24 -> 41;
         case 25 -> 59;
         case 26 -> 24;
         case 27 -> 2;
         case 28 -> 29;
         case 29 -> 9;
         case 30 -> 38;
         case 31 -> 40;
         case 32 -> 46;
         case 33 -> 8;
         case 34 -> 3;
         case 35 -> 35;
         case 36 -> 44;
         case 37 -> 57;
         case 38 -> 20;
         case 39 -> 27;
         case 40 -> 32;
         case 41 -> 11;
         case 42 -> 36;
         case 43 -> 63;
         case 44 -> 52;
         case 45 -> 4;
         case 46 -> 39;
         case 47 -> 49;
         case 48 -> 13;
         case 49 -> 55;
         case 50 -> 1;
         case 51 -> 14;
         case 52 -> 60;
         case 53 -> 37;
         case 54 -> 33;
         case 55 -> 22;
         case 56 -> 34;
         case 57 -> 12;
         case 58 -> 17;
         case 59 -> 31;
         case 60 -> 19;
         case 61 -> 54;
         case 62 -> 43;
         default -> 56;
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

   private static void b() {
      e[0] = "\u0005I R";
      e[1] = "_6&i";
      e[2] = int.class;
      f[2] = "java/lang/Integer";
      e[3] = "y\u0015hx\u001f\u007fr\u001ay7r{r\u0006M|@fv\u001a}|";
      e[4] = "K\u0001i\b";
      e[5] = "cUFu\u0013\u000bhZW:o\u0012g@YyX\"qWUdI\u000efZ";
      e[6] = "Jitj";
      e[7] = "_\tTbD\u000bT\u0006E-%\u0005_\rAw";
      e[8] = float.class;
      f[8] = "java/lang/Float";
      e[9] = "Y\nF`";
      e[10] = "\t\"";
      e[11] = boolean.class;
      f[11] = "java/lang/Boolean";
      e[12] = "\u0010\u0004X4JgA\u0002Jn3Y*CFh\f}I\u0012@zV";
      e[13] = "\u0017{? x\u0014F}-z\u0001\u000e-<!|>\u000eNm'nd";
      e[14] = "VJ)v\u0007iX\b4\u0015r\u000f\u0017\u001b`iX6\tL+\u0015\u0002a\u0017N*~\u0004i\u000f\u0013[,UpT\u00030*]h\tr";
      e[15] = "_8_aQ4QzB\u0002\u000eRXnR>\u001c9^fJcmh\u001cc\u0012{\u000e9\u001aqH\u0002V4\f}Mo\u0015<\u000eb-";
      e[16] = "N\u001bf\t#\r@Y{jZk\u000fJ/\u0016|R\u0011\u001ddj&\u0005\u000f\u001fe\u0001 \r\u0017B\u0014W|Z\u0002Sq\u0004{\u0015\b#";
      e[17] = "x:ig\u0002Rvxt\u0004N49k x]\r'<k\u0004\u0007Z9>jo\u0001R!c\u001b9Q\n(8b~\u0007\u000e{\u0002";
      e[18] = "2*.\u00127|<h3qb\u001a0\u007f;\u0018du5x1\u001e\u000b&au5\u001ed#f\u007f3q";
      e[19] = "P[<'\u0007<UQ7f\u007f\u0015nU'c\u00124\u0000U}%\u0005[";
      e[20] = "0\u007f{w\u0015U>=f\u0014t3q.2hJ\noyy\u0014\u0010]q{x\u007f\u0016Ui&\t.OAi~{uCLvG";
      e[21] = "\u007fM?\u0015#0.K-OZ<E\n!Ie*&['[?";
      e[22] = "\u0005\u000b\nn\u000bmT\r\u00184rM?L\u00142Mw\\\u001d\u0012 \u0017";
      e[23] = "TcZOQ9Z!G,\u0004_\u00152\u0013P\u000ef\u000beX,T1\u0015gYGR9\r:(\u0013\u0016`\u0011 UOU \u0017[";
      e[24] = "xId9zv)Ovc\u0003_B\u000eze<l!_|wf";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, _h.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(553440544444445L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(553440544444445L, 0L);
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
            var23 = f(553440544444445L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 's' && var8 != 254 && var8 != 'F' && var8 != 'C') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'x') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'd') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 's') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 254) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'F') {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/_h" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
