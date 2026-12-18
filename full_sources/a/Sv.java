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

public class Sv extends _A<Ds> {
   public static final Sv Q;
   public static final long w;
   public static final long q;
   public static final long L;
   public static final long E;
   public static final long g;
   public static final long f;
   private static final long a = odd.zL(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[25];
   private static final String[] h = new String[25];

   private Sv(byte var1, int var2, int var3) {
      long var4 = ((long)var1 << 56 | (long)var2 << 32 >>> 8 | (long)var3 << 40 >>> 40) ^ a;
      super(
         new QR(
            a<"n">(2233, 2777897282679757575L ^ var4),
            List.of(
               new FC(a<"n">(20155, 2825029876486774017L ^ var4), new lR(b<"t">(3030293762808908959L, var4), null, false)),
               new FC(a<"n">(131, 2369867653008937784L ^ var4), new lR(b<"t">(3029649821729036380L, var4), null, false)),
               new FC(a<"n">(5400, 1416317195684497056L ^ var4), new lR(b<"t">(3029649821729036380L, var4), null, false)),
               new FC(a<"n">(5275, 4737298079569102628L ^ var4), new lR(b<"t">(3029649821729036380L, var4), null, false)),
               new FC(a<"n">(32185, 961960258605035013L ^ var4), new lR(b<"t">(3030217731899412093L, var4), null, false)),
               new FC(a<"n">(8039, 5009772318810754270L ^ var4), new lR(b<"t">(3030293762808908959L, var4), null, false))
            ),
            List.of()
         ),
         Ds.class
      );
   }

   @Override
   public List<_A<?>> y() {
      return List.of();
   }

   public boolean R(Ds param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Sv.a J
      // 03: ldc2_w 136996137446069
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -3576847090154809612
      // 0b: lload 3
      // 0c: invokedynamic ð (JJ)I bsm=a/Sv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 5
      // 13: iload 2
      // 14: iload 5
      // 16: ifne 4f
      // 19: lookupswitch 64 2 0 37 5 57
      // 34: ldc2_w -3576947854219874419
      // 37: lload 3
      // 38: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Sv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: aload 1
      // 3f: invokevirtual a/Ds.r ()Z
      // 42: goto 4f
      // 45: ldc2_w -3576947854219874419
      // 48: lload 3
      // 49: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Sv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: goto 6e
      // 52: aload 1
      // 53: invokevirtual a/Ds.S ()Z
      // 56: goto 6e
      // 59: aload 0
      // 5a: iload 2
      // 5b: ldc2_w -3577015866390714167
      // 5e: lload 3
      // 5f: invokedynamic t (JJ)La/f9; bsm=a/Sv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: ldc2_w -3576826822151262052
      // 67: lload 3
      // 68: invokedynamic Ö (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Sv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public int s(Ds param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Sv.a J
      // 03: ldc2_w 2644968775519
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -308889925598408544
      // 0b: lload 3
      // 0c: invokedynamic ð (JJ)I bsm=a/Sv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 5
      // 13: iload 2
      // 14: iload 5
      // 16: ifeq 53
      // 19: tableswitch 83 1 3 37 61 72
      // 34: ldc2_w -308956032974464409
      // 37: lload 3
      // 38: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Sv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: aload 1
      // 3f: bipush 0
      // 40: anewarray 136
      // 43: invokevirtual a/Ds.F ([Ljava/lang/Object;)I
      // 46: goto 53
      // 49: ldc2_w -308956032974464409
      // 4c: lload 3
      // 4d: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Sv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: goto 81
      // 56: aload 1
      // 57: bipush 0
      // 58: anewarray 136
      // 5b: invokevirtual a/Ds.x ([Ljava/lang/Object;)I
      // 5e: goto 81
      // 61: aload 1
      // 62: bipush 0
      // 63: anewarray 136
      // 66: invokevirtual a/Ds.H ([Ljava/lang/Object;)I
      // 69: goto 81
      // 6c: aload 0
      // 6d: iload 2
      // 6e: ldc2_w -308738934964368928
      // 71: lload 3
      // 72: invokedynamic t (JJ)La/f9; bsm=a/Sv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: ldc2_w -308795590351616650
      // 7a: lload 3
      // 7b: invokedynamic Ö (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Sv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: athrow
      // 81: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 20): 21 a/Pl
   }

   public float d(Ds var1, int var2) {
      long var3 = a ^ 82589473136200L;
      throw b<"Ö">(this, var2, b<"t">(4224444124753443726L, var3), 4224861822458217569L, var3);
   }

   public CharSequence c(Ds var1, int var2) {
      long var3 = a ^ 129860713576555L;

      try {
         switch (var2) {
            case 4:
               return var1.E(new Object[0]);
         }
      } catch (Pl var5) {
         throw b<"ð">(var5, -7169121049403409069L, var3);
      }

      throw b<"Ö">(this, var2, b<"t">(-7168231552847251211L, var3), -7169022007345028542L, var3);
   }

   public Object G(Ds var1, int var2) {
      long var3 = a ^ 100340605116132L;
      throw b<"Ö">(this, var2, b<"t">(-5040496429783126817L, var3), -5040186390867753779L, var3);
   }

   static {
      long var20 = a ^ 40868872824037L;
      long var10001 = var20 ^ 112625608068843L;
      int var22 = (int)((var20 ^ 112625608068843L) >>> 56);
      int var23 = (int)((var20 ^ 112625608068843L) << 8 >>> 32);
      int var24 = (int)(var10001 << 40 >>> 40);
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[7];
      int var16 = 0;
      String var15 = "~\u0007JIÊZ\u0018\u0098\u0015\u0007þCùC\b\u0004\u00104Hê\u00830xé\u0080c8\u001d\u009e=Jf\u0099\u0010[K\u0017\u0018Í_v(Ì{õô&wQ\u008c\u0010y\u0013W;åôÈL\u0012dÝÍ¤'\u009f· ø¡\u0007¾\u001cMj'ô¬Bº¦\fA\u0097¯O\u009a8\u001f°¶=uÞ@Ï¤ü\tÄ";
      int var17 = "~\u0007JIÊZ\u0018\u0098\u0015\u0007þCùC\b\u0004\u00104Hê\u00830xé\u0080c8\u001d\u009e=Jf\u0099\u0010[K\u0017\u0018Í_v(Ì{õô&wQ\u008c\u0010y\u0013W;åôÈL\u0012dÝÍ¤'\u009f· ø¡\u0007¾\u001cMj'ô¬Bº¦\fA\u0097¯O\u009a8\u001f°¶=uÞ@Ï¤ü\tÄ"
         .length();
      char var14 = 16;
      int var27 = -1;

      label54:
      while (true) {
         String var28 = var15.substring(++var27, var27 + var14);
         byte var32 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var28.getBytes("ISO-8859-1"));
            String var40 = a(var19).intern();
            switch (var32) {
               case 0:
                  var18[var16++] = var40;
                  if ((var27 += var14) >= var17) {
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
                     long[] var0 = new long[6];
                     int var4 = 0;
                     String var5 = "Þ\u0012\u00042ä¯ \u009a\u008f[ ÿid`ÜfÕ;zyÉ\u0016£\u008c\u009aµ\u0082Øl½§";
                     int var6 = "Þ\u0012\u00042ä¯ \u009a\u008f[ ÿid`ÜfÕ;zyÉ\u0016£\u008c\u009aµ\u0082Øl½§".length();
                     byte var3 = 0;

                     label36:
                     while (true) {
                        byte var36 = var3;
                        var3 += 8;
                        byte[] var7 = var5.substring(var36, var3).getBytes("ISO-8859-1");
                        long[] var31 = var0;
                        int var37 = var4++;
                        long var44 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var47 = -1;

                        while (true) {
                           long var8 = var44;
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
                           long var49 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var47) {
                              case 0:
                                 var31[var37] = var49;
                                 if (var3 >= var6) {
                                    E = var0[1];
                                    g = var0[2];
                                    w = var0[4];
                                    q = var0[3];
                                    L = var0[0];
                                    f = var0[5];
                                    Q = new Sv((byte)var22, var23, var24);
                                    return;
                                 }
                                 break;
                              default:
                                 var31[var37] = var49;
                                 if (var3 < var6) {
                                    continue label36;
                                 }

                                 var5 = "\u0007¹BÚÌ\u00ad¹\u001dÚà\u00999\u001bm\tb";
                                 var6 = "\u0007¹BÚÌ\u00ad¹\u001dÚà\u00999\u001bm\tb".length();
                                 var3 = 0;
                           }

                           byte var38 = var3;
                           var3 += 8;
                           var7 = var5.substring(var38, var3).getBytes("ISO-8859-1");
                           var31 = var0;
                           var37 = var4++;
                           var44 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var47 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var27);
                  break;
               default:
                  var18[var16++] = var40;
                  if ((var27 += var14) < var17) {
                     var14 = var15.charAt(var27);
                     continue label54;
                  }

                  var15 = "\u008cñÆåµ\u0091mR¤4mîòìÁW\u0010Ï\"§ò,ÏÍ\r¬ IìôäøÚ";
                  var17 = "\u008cñÆåµ\u0091mR¤4mîòìÁW\u0010Ï\"§ò,ÏÍ\r¬ IìôäøÚ".length();
                  var14 = 16;
                  var27 = -1;
            }

            var28 = var15.substring(++var27, var27 + var14);
            var32 = 0;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 31156;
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
         throw new RuntimeException("a/Sv", var11);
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
         throw new RuntimeException("a/Sv" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 62;
         case 1 -> 59;
         case 2 -> 49;
         case 3 -> 20;
         case 4 -> 30;
         case 5 -> 50;
         case 6 -> 57;
         case 7 -> 43;
         case 8 -> 24;
         case 9 -> 27;
         case 10 -> 33;
         case 11 -> 0;
         case 12 -> 13;
         case 13 -> 41;
         case 14 -> 3;
         case 15 -> 47;
         case 16 -> 2;
         case 17 -> 14;
         case 18 -> 34;
         case 19 -> 9;
         case 20 -> 1;
         case 21 -> 45;
         case 22 -> 54;
         case 23 -> 12;
         case 24 -> 58;
         case 25 -> 35;
         case 26 -> 22;
         case 27 -> 32;
         case 28 -> 26;
         case 29 -> 61;
         case 30 -> 39;
         case 31 -> 19;
         case 32 -> 56;
         case 33 -> 63;
         case 34 -> 7;
         case 35 -> 5;
         case 36 -> 28;
         case 37 -> 15;
         case 38 -> 23;
         case 39 -> 21;
         case 40 -> 18;
         case 41 -> 10;
         case 42 -> 42;
         case 43 -> 29;
         case 44 -> 37;
         case 45 -> 4;
         case 46 -> 36;
         case 47 -> 38;
         case 48 -> 44;
         case 49 -> 60;
         case 50 -> 11;
         case 51 -> 51;
         case 52 -> 48;
         case 53 -> 46;
         case 54 -> 6;
         case 55 -> 17;
         case 56 -> 31;
         case 57 -> 52;
         case 58 -> 40;
         case 59 -> 16;
         case 60 -> 53;
         case 61 -> 55;
         case 62 -> 25;
         default -> 8;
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

      h[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      e[0] = "|f\u0006\n";
      e[1] = "7)\u001fe";
      e[2] = "\u0006+_+";
      e[3] = int.class;
      h[3] = "java/lang/Integer";
      e[4] = "\u0019n\\\u0012";
      e[5] = "tLEtlC\u007fCT;\u0010ZpYZx'jfNVe6FqC";
      e[6] = "\u0006h\u0003P";
      e[7] = "r\r<\u0003\u0016;y\u0002-L{?y\u001e\u0019\u0007I\"}\u0002)\u0007";
      e[8] = float.class;
      h[8] = "java/lang/Float";
      e[9] = "v\u0018\u001cX\u000bQ}\u0017\r\u0017j_v\u001c\tM";
      e[10] = boolean.class;
      h[10] = "java/lang/Boolean";
      e[11] = "8rnz.*f \"G\b\u0015=5!>,{ds\"-R/h3a%($:' Gmva'})(+0\"\u001e";
      e[12] = ":YMucukGIr\u0011\u0011\u0000\u001cVjj>9MHnm";
      e[13] = "x1\u0012_ \u001d&c^b'\"}v]\u001b\"L$0^\b\\\u0018(p\u001d\u0000&\u0013zd\\bfK;u\u0000\u0018m\u0019/4b";
      e[14] = "\u001e\u001f\u001altcO\u0001\u001ek\u0006#$Z\u0001s}(\u001d\u000b\u001fwz";
      e[15] = "\b4Q\u0015apVf\u001d(vO\rs\u001eQc!T5\u001dB\u001duXu^Jg~\na\u001f( \"\u00002@C\"/\f?!";
      e[16] = "S\bP#\u0016\u0018\u0014\u0004T2p0j@V9\u000f\u0019\u0010K\u0004-N{";
      e[17] = "8]L\u001bApf\u000f\u0000&TO~VZ\u001eG7o\r@&B\u007fg^F^S$}f";
      e[18] = "j=WYp1-1SH\u0016\u0010SuQCi0)~\u0003W(R";
      e[19] = "\u001c'\u000ft!+BuCI>\u0014\u001fu\u00056?n\u0014'\u0011w].Zx\u0004;d\u007fD|\u0003IfjGe\u001a9cf@u\u007f";
      e[20] = "\u0011G\u0001b\u001b~@Y\u0005ei\u0004+\u0002\u001a}\u00125\u0012S\u0004y\u0015";
      e[21] = "\u00186=\u007f\u0018:I(9xjl\"s&`\u0011q\u001b\"8d\u0016";
      e[22] = "X\u001ds3XX\u0006O?\u000ekg]Z<wZ\t\u0004\u001c?d$]\b\\|l^VZH=\u000e\u001a\u0006\u001cBod\u0014W\u001f@\u0003";
      e[23] = "QE3q\u0000\u0012\u0000[7vrak\u0000(n\tYRQ6j\u000e";
      e[24] = "|=0=6y\"o|\u0000&Fyz\u007fy4( <|jJ|,|?b0w~h~\u0000t{<a#>s,4c@";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, Sv.class.getClassLoader());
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

      String var6 = h[var4];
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
            var12 = f(662537160617459L, 0L);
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

      String var6 = h[var4];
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
            var23 = f(662537160617459L, 0L);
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
            var23 = f(662537160617459L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 233 && var8 != 221 && var8 != 't' && var8 != 'S') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 214) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 240) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 233) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 221) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 't') {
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
         throw new RuntimeException("a/Sv" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
