package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Avatar;

public enum ng {
   G,
   r,
   J,
   u,
   w,
   N;

   private final Identifier g;
   private final Identifier j;
   private final Identifier q;
   private final Identifier T;
   private static final ng[] f;
   private static final long a = odd.Pt(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] c = new Object[13];
   private static final String[] d = new String[13];

   ng(Identifier var3, Identifier var4, Identifier var5, Identifier var6) {
      this.g = var3;
      this.j = var4;
      this.q = var5;
      this.T = var6;
   }

   public Identifier I(boolean param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/ng.a J
      // 03: ldc2_w 68220069857346
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -6783603865110055127
      // 0b: lload 3
      // 0c: invokedynamic f (JJ)[I bsm=a/ng.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: iload 1
      // 14: aload 5
      // 16: ifnonnull 51
      // 19: ifeq 50
      // 1c: goto 29
      // 1f: ldc2_w -6783685701389990991
      // 22: lload 3
      // 23: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/ng.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: athrow
      // 29: iload 2
      // 2a: ifeq 4b
      // 2d: goto 3a
      // 30: ldc2_w -6783685701389990991
      // 33: lload 3
      // 34: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/ng.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aload 0
      // 3b: getfield a/ng.T Lnet/minecraft/resources/Identifier;
      // 3e: goto 4f
      // 41: ldc2_w -6783685701389990991
      // 44: lload 3
      // 45: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/ng.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: aload 0
      // 4c: getfield a/ng.q Lnet/minecraft/resources/Identifier;
      // 4f: areturn
      // 50: iload 2
      // 51: ifeq 65
      // 54: aload 0
      // 55: getfield a/ng.j Lnet/minecraft/resources/Identifier;
      // 58: goto 69
      // 5b: ldc2_w -6783685701389990991
      // 5e: lload 3
      // 5f: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/ng.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: aload 0
      // 66: getfield a/ng.g Lnet/minecraft/resources/Identifier;
      // 69: ldc2_w -6783692758772411264
      // 6c: lload 3
      // 6d: invokedynamic f (JJ)Z bsm=a/ng.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: ifne 8e
      // 75: bipush 3
      // 76: newarray 10
      // 78: ldc2_w -6784088160201213402
      // 7b: lload 3
      // 7c: invokedynamic f (Ljava/lang/Object;JJ)V bsm=a/ng.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: goto 8e
      // 84: ldc2_w -6783685701389990991
      // 87: lload 3
      // 88: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/ng.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: athrow
      // 8e: areturn
      // try (8 -> 12): 13 a/Pl
      // try (11 -> 19): 20 a/Pl
      // try (17 -> 27): 27 a/Pl
      // try (35 -> 39): 39 a/Pl
      // try (45 -> 54): 55 a/Pl
   }

   public static ng S(Avatar param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/ng.a J
      // 03: ldc2_w 120383809678790
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 315145662605054637
      // 0b: lload 1
      // 0c: invokedynamic f (JJ)[I bsm=a/ng.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 3c
      // 17: getstatic net/minecraft/world/effect/MobEffects.POISON Lnet/minecraft/core/Holder;
      // 1a: invokevirtual net/minecraft/world/entity/Avatar.hasEffect (Lnet/minecraft/core/Holder;)Z
      // 1d: ifeq 3b
      // 20: goto 2d
      // 23: ldc2_w 315202210276402741
      // 26: lload 1
      // 27: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/ng.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: athrow
      // 2d: getstatic a/ng.J La/ng;
      // 30: areturn
      // 31: ldc2_w 315202210276402741
      // 34: lload 1
      // 35: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/ng.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: aload 0
      // 3c: aload 3
      // 3d: ifnonnull 65
      // 40: getstatic net/minecraft/world/effect/MobEffects.WITHER Lnet/minecraft/core/Holder;
      // 43: invokevirtual net/minecraft/world/entity/Avatar.hasEffect (Lnet/minecraft/core/Holder;)Z
      // 46: ifeq 64
      // 49: goto 56
      // 4c: ldc2_w 315202210276402741
      // 4f: lload 1
      // 50: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/ng.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: getstatic a/ng.u La/ng;
      // 59: areturn
      // 5a: ldc2_w 315202210276402741
      // 5d: lload 1
      // 5e: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/ng.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: aload 0
      // 65: invokevirtual net/minecraft/world/entity/Avatar.isFullyFrozen ()Z
      // 68: ifeq 79
      // 6b: getstatic a/ng.N La/ng;
      // 6e: areturn
      // 6f: ldc2_w 315202210276402741
      // 72: lload 1
      // 73: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/ng.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: getstatic a/ng.r La/ng;
      // 7c: areturn
      // try (8 -> 14): 15 a/Pl
      // try (11 -> 21): 21 a/Pl
      // try (26 -> 31): 32 a/Pl
      // try (28 -> 38): 38 a/Pl
      // try (43 -> 47): 47 a/Pl
   }

   private static ng[] j(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      ng[] var10000 = new ng[(int)b];
      var10000[0] = G;
      var10000[1] = r;
      var10000[2] = J;
      var10000[3] = u;
      var10000[4] = w;
      var10000[5] = N;
      return var10000;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var14 = a ^ 14481345084729L;
      long var16 = var14 ^ 50971884631313L;
      a();
      Cipher var6;
      Cipher var10000 = var6 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var7 = 1; var7 < 8; var7++) {
         var10003[var7] = (byte)(var14 << var7 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var5 = new String[28];
      int var11 = 0;
      String var10 = "8kLÇà÷\u000b~\u0084cD4\u009e[Tç¢\u0097\u008c\u009b\u0010ênó\u00188kLÇà÷\u000b~uSvy\t\u009cwâ)Íìæ\u0019ClW(8kLÇà÷\u000b~uSvy\t\u009cwâ½½\u000fºCYaà\u0010æ\u0013*.Fzõ6\u0018\u0083®³\u0096'Æ(8kLÇà÷\u000b~eîÞ#F\u0093Ø¾awj&\u0086w\u000e\u0002óÀÞ\u0018¾\u0095é\u009c\u00adÿy×\u0095\u0017vÒ\b\u0001µ#¹áP*s\u00188kLÇà÷\u000b~uSvy\t\u009cwâåéé\u0015©\u001d\u0002\u009d\u0010\u0098ÍÕîÇ\u008d\u0093\u0004ò%¢£kè|¯ 8kLÇà÷\u000b~5Ô\u0006çä(êîáÿ\r[q¤§%Ty´4Ñý\u0004Þ\u0010ïr£q\u0090Ç½\u0011\u0098¬è\"pô\u0090\u00ad\u00188kLÇà÷\u000b~5Ô\u0006çä(êî#\u007f\u0087\u0005ìª8ã\u0010^x\u001b\u0088J@MNläu+\u0002\u0084\u0000{\u00108kLÇà÷\u000b~Õ\u000e¢\t\u0005©}\u0083(8kLÇà÷\u000b~uSvy\t\u009cwâ½½\u000fºCYaàá|$\u0011t\u0082¡*\u0092¿û]MR²&\u00188kLÇà÷\u000b~eîÞ#F\u0093Ø¾\u0003A\u0088^Vð(þ 8kLÇà÷\u000b~\u0019Õ\bÁõD\u001f\u000e*\r¶£O¹§.\u009c\u001d\u0003\båð'Ü\u00188kLÇà÷\u000b~\u0019Õ\bÁõD\u001f\u000eI~o}Øcaã\u00188kLÇà÷\u000b~\u0084cD4\u009e[Tç±wÍúá:\u0094×\u00188kLÇà÷\u000b~eîÞ#F\u0093Ø¾½\u00022J\u0012/c7\u0010£µ}6ú*\u0012!§\u001cg\u008fÎÓr\\(8kLÇà÷\u000b~CE(%×X\u0006\u0002\u0086¤Î{\u0081 \u0011º\u001fìáY¦\tðí\u0013\u0090²3üÎV( 8kLÇà÷\u000b~CE(%×X\u0006\u0002kPÍÿÕøc\u001a\u007fòÜ9 b$õ\bó*®\nIÓxÃ\u00108kLÇà÷\u000b~/:è\u0085\fb_: 8kLÇà÷\u000b~CE(%×X\u0006\u0002ßõ]\u0098h¥ôÔÿ½ü3kW)ø\u00188kLÇà÷\u000b~5Ô\u0006çä(êîè+x³.Þ\n\u0099(8kLÇà÷\u000b~CE(%×X\u0006\u0002\u0086¤Î{\u0081 \u0011ºø»~mI\u0019T&\u0014úîDGvÂÚ";
      int var12 = "8kLÇà÷\u000b~\u0084cD4\u009e[Tç¢\u0097\u008c\u009b\u0010ênó\u00188kLÇà÷\u000b~uSvy\t\u009cwâ)Íìæ\u0019ClW(8kLÇà÷\u000b~uSvy\t\u009cwâ½½\u000fºCYaà\u0010æ\u0013*.Fzõ6\u0018\u0083®³\u0096'Æ(8kLÇà÷\u000b~eîÞ#F\u0093Ø¾awj&\u0086w\u000e\u0002óÀÞ\u0018¾\u0095é\u009c\u00adÿy×\u0095\u0017vÒ\b\u0001µ#¹áP*s\u00188kLÇà÷\u000b~uSvy\t\u009cwâåéé\u0015©\u001d\u0002\u009d\u0010\u0098ÍÕîÇ\u008d\u0093\u0004ò%¢£kè|¯ 8kLÇà÷\u000b~5Ô\u0006çä(êîáÿ\r[q¤§%Ty´4Ñý\u0004Þ\u0010ïr£q\u0090Ç½\u0011\u0098¬è\"pô\u0090\u00ad\u00188kLÇà÷\u000b~5Ô\u0006çä(êî#\u007f\u0087\u0005ìª8ã\u0010^x\u001b\u0088J@MNläu+\u0002\u0084\u0000{\u00108kLÇà÷\u000b~Õ\u000e¢\t\u0005©}\u0083(8kLÇà÷\u000b~uSvy\t\u009cwâ½½\u000fºCYaàá|$\u0011t\u0082¡*\u0092¿û]MR²&\u00188kLÇà÷\u000b~eîÞ#F\u0093Ø¾\u0003A\u0088^Vð(þ 8kLÇà÷\u000b~\u0019Õ\bÁõD\u001f\u000e*\r¶£O¹§.\u009c\u001d\u0003\båð'Ü\u00188kLÇà÷\u000b~\u0019Õ\bÁõD\u001f\u000eI~o}Øcaã\u00188kLÇà÷\u000b~\u0084cD4\u009e[Tç±wÍúá:\u0094×\u00188kLÇà÷\u000b~eîÞ#F\u0093Ø¾½\u00022J\u0012/c7\u0010£µ}6ú*\u0012!§\u001cg\u008fÎÓr\\(8kLÇà÷\u000b~CE(%×X\u0006\u0002\u0086¤Î{\u0081 \u0011º\u001fìáY¦\tðí\u0013\u0090²3üÎV( 8kLÇà÷\u000b~CE(%×X\u0006\u0002kPÍÿÕøc\u001a\u007fòÜ9 b$õ\bó*®\nIÓxÃ\u00108kLÇà÷\u000b~/:è\u0085\fb_: 8kLÇà÷\u000b~CE(%×X\u0006\u0002ßõ]\u0098h¥ôÔÿ½ü3kW)ø\u00188kLÇà÷\u000b~5Ô\u0006çä(êîè+x³.Þ\n\u0099(8kLÇà÷\u000b~CE(%×X\u0006\u0002\u0086¤Î{\u0081 \u0011ºø»~mI\u0019T&\u0014úîDGvÂÚ"
         .length();
      char var9 = 24;
      int var19 = -1;

      label37:
      while (true) {
         String var20 = var10.substring(++var19, var19 + var9);
         byte var10001 = -1;

         while (true) {
            byte[] var13 = var6.doFinal(var20.getBytes("ISO-8859-1"));
            String var28 = a(var13).intern();
            switch (var10001) {
               case 0:
                  var5[var11++] = var28;
                  if ((var19 += var9) >= var12) {
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 3114945929782158983L;
                     byte[] var4 = var0.doFinal(
                        new byte[]{
                           (byte)(var2 >>> 56),
                           (byte)(var2 >>> 48),
                           (byte)(var2 >>> 40),
                           (byte)(var2 >>> 32),
                           (byte)(var2 >>> 24),
                           (byte)(var2 >>> 16),
                           (byte)(var2 >>> 8),
                           (byte)var2
                        }
                     );
                     long var32 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     var10001 = -1;
                     b = var32;
                     G = new ng(
                        Identifier.withDefaultNamespace(var5[15]),
                        Identifier.withDefaultNamespace(var5[15]),
                        Identifier.withDefaultNamespace(var5[14]),
                        Identifier.withDefaultNamespace(var5[14])
                     );
                     r = new ng(
                        Identifier.withDefaultNamespace(var5[22]),
                        Identifier.withDefaultNamespace(var5[11]),
                        Identifier.withDefaultNamespace(var5[16]),
                        Identifier.withDefaultNamespace(var5[0])
                     );
                     J = new ng(
                        Identifier.withDefaultNamespace(var5[13]),
                        Identifier.withDefaultNamespace(var5[17]),
                        Identifier.withDefaultNamespace(var5[27]),
                        Identifier.withDefaultNamespace(var5[3])
                     );
                     u = new ng(
                        Identifier.withDefaultNamespace(var5[1]),
                        Identifier.withDefaultNamespace(var5[5]),
                        Identifier.withDefaultNamespace(var5[12]),
                        Identifier.withDefaultNamespace(var5[2])
                     );
                     w = new ng(
                        Identifier.withDefaultNamespace(var5[20]),
                        Identifier.withDefaultNamespace(var5[23]),
                        Identifier.withDefaultNamespace(var5[25]),
                        Identifier.withDefaultNamespace(var5[19])
                     );
                     N = new ng(
                        Identifier.withDefaultNamespace(var5[9]),
                        Identifier.withDefaultNamespace(var5[24]),
                        Identifier.withDefaultNamespace(var5[26]),
                        Identifier.withDefaultNamespace(var5[7])
                     );
                     f = j(new Object[]{var16});
                     return;
                  }

                  var9 = var10.charAt(var19);
                  break;
               default:
                  var5[var11++] = var28;
                  if ((var19 += var9) < var12) {
                     var9 = var10.charAt(var19);
                     continue label37;
                  }

                  var10 = "8kLÇà÷\u000b~5Ô\u0006çä(êîáÿ\r[q¤§%)~\u001ap§ÄÉ\u009c(8kLÇà÷\u000b~eîÞ#F\u0093Ø¾awj&\u0086w\u000e\u0002þâ¡ÏO\u009b$À¶c\u0010~¸ú\u0095$";
                  var12 = "8kLÇà÷\u000b~5Ô\u0006çä(êîáÿ\r[q¤§%)~\u001ap§ÄÉ\u009c(8kLÇà÷\u000b~eîÞ#F\u0093Ø¾awj&\u0086w\u000e\u0002þâ¡ÏO\u009b$À¶c\u0010~¸ú\u0095$"
                     .length();
                  var9 = ' ';
                  var19 = -1;
            }

            var20 = var10.substring(++var19, var19 + var9);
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

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 24;
         case 1 -> 12;
         case 2 -> 49;
         case 3 -> 0;
         case 4 -> 8;
         case 5 -> 52;
         case 6 -> 27;
         case 7 -> 53;
         case 8 -> 14;
         case 9 -> 35;
         case 10 -> 28;
         case 11 -> 54;
         case 12 -> 63;
         case 13 -> 44;
         case 14 -> 1;
         case 15 -> 32;
         case 16 -> 29;
         case 17 -> 16;
         case 18 -> 43;
         case 19 -> 59;
         case 20 -> 40;
         case 21 -> 23;
         case 22 -> 20;
         case 23 -> 7;
         case 24 -> 5;
         case 25 -> 19;
         case 26 -> 58;
         case 27 -> 56;
         case 28 -> 38;
         case 29 -> 18;
         case 30 -> 34;
         case 31 -> 41;
         case 32 -> 2;
         case 33 -> 62;
         case 34 -> 45;
         case 35 -> 36;
         case 36 -> 48;
         case 37 -> 9;
         case 38 -> 22;
         case 39 -> 26;
         case 40 -> 30;
         case 41 -> 21;
         case 42 -> 42;
         case 43 -> 39;
         case 44 -> 6;
         case 45 -> 3;
         case 46 -> 46;
         case 47 -> 61;
         case 48 -> 37;
         case 49 -> 50;
         case 50 -> 17;
         case 51 -> 33;
         case 52 -> 11;
         case 53 -> 10;
         case 54 -> 25;
         case 55 -> 57;
         case 56 -> 47;
         case 57 -> 13;
         case 58 -> 31;
         case 59 -> 51;
         case 60 -> 55;
         case 61 -> 4;
         case 62 -> 60;
         default -> 15;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      c[0] = "`IYO";
      c[1] = "IH\u0010\u0005";
      c[2] = "\u000b\u001f\u000e|";
      c[3] = boolean.class;
      d[3] = "java/lang/Boolean";
      c[4] = "\u0014|Dy";
      c[5] = "E\u0001";
      c[6] = "m\u0013";
      c[7] = void.class;
      d[7] = "java/lang/Void";
      c[8] = "E\u0014\u0013-i\u0000N\u001b\u0002b\b\u000eE\u0010\u00068";
      c[9] = "OZC'!%\u0019\u0014B9_\u0007v\u0010\\d.u\u001dLV\"$N";
      c[10] = "\u001e\u0016\u000f\u001eN+\u001f\u001fWcKFXQ\u000b\u0012C4E\u0007KcXy\u001b\u001fS\u0011E/[n";
      c[11] = "\\v\u0007b[\u0016\r\"Qi*\u0007g!\u0005>G\u000e\u0019$\u0012~\u0010m";
      c[12] = "6o'uN\fg;q~?\u001a\r8%)R\u0014s=2i\u0005w05-}X\u000btg9v?";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, ng.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(626203762582637L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(626203762582637L, 0L);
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
                  c[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(626203762582637L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'n' && var8 != 204 && var8 != 242 && var8 != 'S') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 229) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'f') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'n') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 204) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 242) {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/ng" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
