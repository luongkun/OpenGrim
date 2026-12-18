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

public class SZ extends _A<Vg> {
   public static final SZ L;
   public static final long R;
   public static final long M;
   public static final long u;
   public static final long x;
   private static final long a = odd.uL(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[25];
   private static final String[] f = new String[25];

   private SZ(long var1) {
      var1 = a ^ var1;
      super(
         new QR(
            a<"m">(7744, 4299015004939065701L ^ var1),
            List.of(
               new FC(a<"m">(22091, 7817513993822654826L ^ var1), new lR(b<"Ò">(243040041205778847L, var1), null, false)),
               new FC(a<"m">(21867, 290455523807351372L ^ var1), new lR(b<"Ò">(241277164177132992L, var1), null, false)),
               new FC(a<"m">(4628, 8755892418441123122L ^ var1), new lR(b<"Ò">(241277164177132992L, var1), null, false)),
               new FC(a<"m">(6848, 7211509670226730468L ^ var1), new lR(b<"Ò">(242942185099979848L, var1), null, false))
            ),
            List.of()
         ),
         Vg.class
      );
   }

   @Override
   public List<_A<?>> y() {
      return List.of();
   }

   public boolean q(Vg param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/SZ.a J
      // 03: ldc2_w 94909405262650
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -4419166166062586217
      // 0b: lload 3
      // 0c: invokedynamic Ð (JJ)I bsm=a/SZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 5
      // 13: iload 2
      // 14: iload 5
      // 16: ifne 4b
      // 19: lookupswitch 53 1 0 29
      // 2c: ldc2_w -4418796099576208603
      // 2f: lload 3
      // 30: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/SZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: bipush 0
      // 38: anewarray 107
      // 3b: invokevirtual a/Vg.w ([Ljava/lang/Object;)Z
      // 3e: goto 4b
      // 41: ldc2_w -4418796099576208603
      // 44: lload 3
      // 45: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/SZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: goto 63
      // 4e: aload 0
      // 4f: iload 2
      // 50: ldc2_w -4419314959543859093
      // 53: lload 3
      // 54: invokedynamic Ò (JJ)La/f9; bsm=a/SZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: ldc2_w -4419459252301013177
      // 5c: lload 3
      // 5d: invokedynamic q (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/SZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 20): 21 a/Pl
   }

   public int T(Vg param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/SZ.a J
      // 03: ldc2_w 92886019376898
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -5290429297278858539
      // 0b: lload 3
      // 0c: invokedynamic Ð (JJ)I bsm=a/SZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 5
      // 13: iload 2
      // 14: iload 5
      // 16: ifeq 53
      // 19: lookupswitch 72 2 1 37 2 61
      // 34: ldc2_w -5290240339918809315
      // 37: lload 3
      // 38: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/SZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: aload 1
      // 3f: bipush 0
      // 40: anewarray 107
      // 43: invokevirtual a/Vg.U ([Ljava/lang/Object;)I
      // 46: goto 53
      // 49: ldc2_w -5290240339918809315
      // 4c: lload 3
      // 4d: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/SZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: goto 76
      // 56: aload 1
      // 57: bipush 0
      // 58: anewarray 107
      // 5b: invokevirtual a/Vg.m ([Ljava/lang/Object;)I
      // 5e: goto 76
      // 61: aload 0
      // 62: iload 2
      // 63: ldc2_w -5290267545495488500
      // 66: lload 3
      // 67: invokedynamic Ò (JJ)La/f9; bsm=a/SZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: ldc2_w -5290903748261270657
      // 6f: lload 3
      // 70: invokedynamic q (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/SZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: athrow
      // 76: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 20): 21 a/Pl
   }

   public float P(Vg var1, int var2) {
      long var3 = a ^ 104253733466654L;
      throw b<"q">(this, var2, b<"Ò">(-4357001088568638931L, var3), -4355291206744940957L, var3);
   }

   public CharSequence o(Vg var1, int var2) {
      long var3 = a ^ 78721999916425L;

      try {
         switch (var2) {
            case 3:
               return var1.X();
         }
      } catch (Pl var5) {
         throw b<"Ð">(var5, 8943684396831301014L, var3);
      }

      throw b<"q">(this, var2, b<"Ò">(8941906664395051791L, var3), 8942456645443478004L, var3);
   }

   public Object R(Vg var1, int var2) {
      long var3 = a ^ 2097835123071L;
      throw b<"q">(this, var2, b<"Ò">(-8004173262424952729L, var3), -8002972953650295550L, var3);
   }

   static {
      long var20 = a ^ 61164286401360L;
      long var22 = var20 ^ 25458570385420L;
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[5];
      int var16 = 0;
      String var15 = "\u001b\u0089?³\u001b+¦|\u0095O\u009e{æ\u000bÎ\u009b£Ãg¦c\u0012Ú=Ë\u0090~\u009eùÚ=\u0085\u0010 \u001a\u0090'l-<âDMÊ\u009d7å\u0097s\u0010#[>±\u0092ÃFÈ\u0016{¿Ä\u0019\u0011U/";
      int var17 = "\u001b\u0089?³\u001b+¦|\u0095O\u009e{æ\u000bÎ\u009b£Ãg¦c\u0012Ú=Ë\u0090~\u009eùÚ=\u0085\u0010 \u001a\u0090'l-<âDMÊ\u009d7å\u0097s\u0010#[>±\u0092ÃFÈ\u0016{¿Ä\u0019\u0011U/"
         .length();
      char var14 = ' ';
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
                     long[] var0 = new long[4];
                     int var4 = 0;
                     String var5 = "Ç§ÿ)|\u0002K+ë\tIOC\u008d\u0016\u0089";
                     int var6 = "Ç§ÿ)|\u0002K+ë\tIOC\u008d\u0016\u0089".length();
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
                                    R = var0[0];
                                    u = var0[2];
                                    M = var0[1];
                                    x = var0[3];
                                    L = new SZ(var22);
                                    return;
                                 }
                                 break;
                              default:
                                 var30[var10001] = var47;
                                 if (var3 < var6) {
                                    continue label36;
                                 }

                                 var5 = ".f¥B+\u008a¨U3\u009a\t\u0093\u0001Ò\f\u0019";
                                 var6 = ".f¥B+\u008a¨U3\u009a\t\u0093\u0001Ò\f\u0019".length();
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

                  var15 = "#\u0004Eã\u0083Á9Ã|:Ðä6W²Á\u0010\u0016Ñô\u009b\u0080Ó&\u008fé\u0096T\u0006L¢sL";
                  var17 = "#\u0004Eã\u0083Á9Ã|:Ðä6W²Á\u0010\u0016Ñô\u009b\u0080Ó&\u008fé\u0096T\u0006L¢sL".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 1145;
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
         throw new RuntimeException("a/SZ", var11);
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
         throw new RuntimeException("a/SZ" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 53;
         case 1 -> 42;
         case 2 -> 7;
         case 3 -> 58;
         case 4 -> 45;
         case 5 -> 19;
         case 6 -> 28;
         case 7 -> 17;
         case 8 -> 15;
         case 9 -> 26;
         case 10 -> 2;
         case 11 -> 57;
         case 12 -> 10;
         case 13 -> 50;
         case 14 -> 60;
         case 15 -> 56;
         case 16 -> 51;
         case 17 -> 9;
         case 18 -> 48;
         case 19 -> 38;
         case 20 -> 12;
         case 21 -> 36;
         case 22 -> 52;
         case 23 -> 34;
         case 24 -> 3;
         case 25 -> 33;
         case 26 -> 0;
         case 27 -> 20;
         case 28 -> 30;
         case 29 -> 46;
         case 30 -> 61;
         case 31 -> 14;
         case 32 -> 59;
         case 33 -> 31;
         case 34 -> 21;
         case 35 -> 27;
         case 36 -> 5;
         case 37 -> 18;
         case 38 -> 25;
         case 39 -> 47;
         case 40 -> 23;
         case 41 -> 6;
         case 42 -> 63;
         case 43 -> 11;
         case 44 -> 24;
         case 45 -> 32;
         case 46 -> 54;
         case 47 -> 35;
         case 48 -> 13;
         case 49 -> 39;
         case 50 -> 1;
         case 51 -> 55;
         case 52 -> 37;
         case 53 -> 49;
         case 54 -> 41;
         case 55 -> 62;
         case 56 -> 40;
         case 57 -> 4;
         case 58 -> 22;
         case 59 -> 43;
         case 60 -> 16;
         case 61 -> 44;
         case 62 -> 8;
         default -> 29;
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
      e[0] = "Gvti";
      e[1] = int.class;
      f[1] = "java/lang/Integer";
      e[2] = "W3mq";
      e[3] = "`\\j\u001dE[kS{R9BdIu\u0011\u000err^y\f\u001f^eS";
      e[4] = "$5Tn";
      e[5] = "WzR0";
      e[6] = "o\u001a\u0014V";
      e[7] = float.class;
      f[7] = "java/lang/Float";
      e[8] = "\"!y\u0002k%).hM\u0006!)2\\\u00064<-.l\u0006";
      e[9] = "43t`z%?<e/\u001b+47au";
      e[10] = boolean.class;
      f[10] = "java/lang/Boolean";
      e[11] = "'B\"RbR}Eiio0'\u0010*ReHa@o\u0007\f\t~\tc\u0015k@f\t3i6T`Ck\u000esWc\u0017S";
      e[12] = "9O6MV7pW6\u001d*\r\u0000\u0016&\r\u001a,g_>\rJ";
      e[13] = "i1BI}X )B\u0019\u0001FPhR\t1C7!J\ta";
      e[14] = "z\u0014m/'] \u0013&\u00140?\u007fJ#+.T>VndI\u0006*V'}1@z\u0013r\u0014wM&Fei$\u0006~M\u001c";
      e[15] = "P\u0019n\t}h\u000b[/\u0015\u001fMj^{\u0013$o\u0012\u0018+Vq\u0006";
      e[16] = "O 8\f4s\u0015's7\u0006\u0011J~v\b=z\u000bb;GZ(\u001fbr^\"nO''7cx\u000f  O%(JuI";
      e[17] = "\u0012TUgr\u0015HS\u001e\\{w\u0017\n\u001bc{\u001cV\u0016V,\u001cNB\u0016\u001f5d\b\u0012SJ\\!\fD\fD1z\u0017T\u0004$";
      e[18] = "hOi\u0001?D3\r(\u001d]hR\b|\u001bfC*N,^3*";
      e[19] = "\u0010Z\t~\u000fvYB\t.s~)\u0003\u0019>CmNJ\u0001>\u0013";
      e[20] = "]\u001b8C\u0004\u0000\u0014\u00038\u0013x$dB(\u0003H\u001b\u0003\u000b0\u0003\u0018";
      e[21] = "P>>\u000b%g\n9u0\"\u0005U9?M1<\u0013f*TK9Uu2Jr\u007f\n`+0";
      e[22] = "8,,5nlb+g\u000eX\u000e=rb1ge|n/~\u00007hnfgxq8+3\u000e=g0o&qen`~]";
      e[23] = "f\\5A{|<[~zO\u001ec\u0002{Eru\"\u001e6\n\u0015'6\u001e\u007f\u0013maf[*z+roV:\u0014,z3\rD";
      e[24] = "#\u0001hux:j\u0019h%\u0004\u0017\u001aXx54!}\u0011`5d";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, SZ.class.getClassLoader());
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
            var12 = f(646682572881263L, 0L);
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
            var23 = f(646682572881263L, 0L);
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
            var23 = f(646682572881263L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 212 && var8 != 'J' && var8 != 210 && var8 != 254) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'q') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 208) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 212) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'J') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 210) {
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
         throw new RuntimeException("a/SZ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
