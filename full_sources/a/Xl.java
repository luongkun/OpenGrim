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

public class Xl extends PC<jl> {
   public static final Xl K;
   private static final long a = odd.VH(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[25];
   private static final String[] g = new String[25];

   private Xl(long var1) {
      var1 = a ^ var1;
      super(
         new ma(
            a<"o">(21014, 3487976435694669708L ^ var1),
            List.of(
               new CNr(a<"o">(16761, 8348759301635906799L ^ var1), new lR(b<"h">(849631355143945771L, var1), null, false), true),
               new CNr(
                  a<"o">(12143, 3752101460514075377L ^ var1),
                  new lR(b<"h">(849549951070063471L, var1), a<"o">(19051, 4325619801607673847L ^ var1), false),
                  false
               ),
               new CNr(a<"o">(20555, 7546759715716402652L ^ var1), new lR(b<"h">(849631355143945771L, var1), null, false), true),
               new CNr(a<"o">(975, 6177366258685238866L ^ var1), new lR(b<"h">(850494307203239403L, var1), null, false), true)
            ),
            List.of(
               new Fn(a<"o">(26975, 8555646412741424324L ^ var1), List.of()),
               new Fn(a<"o">(1403, 1125327226012260580L ^ var1), List.of()),
               new Fn(a<"o">(23021, 3167611616486589557L ^ var1), List.of()),
               new Fn(a<"o">(2338, 1726085486478578875L ^ var1), List.of()),
               new Fn(a<"o">(29702, 1350468851481913747L ^ var1), List.of())
            ),
            List.of()
         ),
         jl.class
      );
   }

   @Override
   public List<_A<?>> s() {
      long var1 = a ^ 138463931599329L;
      return List.of(b<"h">(8394195720657762745L, var1));
   }

   public HQ m(jl var1, int var2) {
      long var3 = a ^ 113832343498072L;
      long var5 = var3 ^ 79025182847142L;

      try {
         switch (var2) {
            case 0:
               return var1.H;
            case 1:
               return var1.K(new Object[]{var5});
            case 2:
               return var1.B;
            case 3:
               return var1.Y;
            default:
               throw b<"Æ">(this, var2, -8015008636302919336L, var3);
         }
      } catch (Pl var7) {
         throw b<"H">(var7, -8015753841334624100L, var3);
      }
   }

   public void z(jl param1, int param2, DA param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Xl.a J
      // 003: ldc2_w 4507133893742
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 90830039307118
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 140723294370553
      // 016: lxor
      // 017: lstore 8
      // 019: dup2
      // 01a: ldc2_w 60554187591870
      // 01d: lxor
      // 01e: lstore 10
      // 020: dup2
      // 021: ldc2_w 46260140864210
      // 024: lxor
      // 025: lstore 12
      // 027: pop2
      // 028: ldc2_w 2446037950191626493
      // 02b: lload 4
      // 02d: invokedynamic H (JJ)[I bsm=a/Xl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: astore 14
      // 034: iload 2
      // 035: tableswitch 210 0 4 35 58 96 134 172
      // 058: aload 1
      // 059: invokevirtual a/jl.d ()V
      // 05c: aload 14
      // 05e: ifnull 11f
      // 061: goto 06f
      // 064: ldc2_w 2446635228576240042
      // 067: lload 4
      // 069: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: athrow
      // 06f: aload 1
      // 070: lload 8
      // 072: bipush 1
      // 073: anewarray 133
      // 076: dup_x2
      // 077: dup_x2
      // 078: pop
      // 079: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 07c: bipush 0
      // 07d: swap
      // 07e: aastore
      // 07f: invokevirtual a/jl.G ([Ljava/lang/Object;)V
      // 082: aload 14
      // 084: ifnull 11f
      // 087: goto 095
      // 08a: ldc2_w 2446635228576240042
      // 08d: lload 4
      // 08f: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: athrow
      // 095: aload 1
      // 096: lload 6
      // 098: bipush 1
      // 099: anewarray 133
      // 09c: dup_x2
      // 09d: dup_x2
      // 09e: pop
      // 09f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a2: bipush 0
      // 0a3: swap
      // 0a4: aastore
      // 0a5: invokevirtual a/jl.E ([Ljava/lang/Object;)V
      // 0a8: aload 14
      // 0aa: ifnull 11f
      // 0ad: goto 0bb
      // 0b0: ldc2_w 2446635228576240042
      // 0b3: lload 4
      // 0b5: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: athrow
      // 0bb: aload 1
      // 0bc: lload 12
      // 0be: bipush 1
      // 0bf: anewarray 133
      // 0c2: dup_x2
      // 0c3: dup_x2
      // 0c4: pop
      // 0c5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c8: bipush 0
      // 0c9: swap
      // 0ca: aastore
      // 0cb: invokevirtual a/jl.A ([Ljava/lang/Object;)V
      // 0ce: aload 14
      // 0d0: ifnull 11f
      // 0d3: goto 0e1
      // 0d6: ldc2_w 2446635228576240042
      // 0d9: lload 4
      // 0db: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: athrow
      // 0e1: aload 1
      // 0e2: lload 10
      // 0e4: bipush 1
      // 0e5: anewarray 133
      // 0e8: dup_x2
      // 0e9: dup_x2
      // 0ea: pop
      // 0eb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ee: bipush 0
      // 0ef: swap
      // 0f0: aastore
      // 0f1: invokevirtual a/jl.g ([Ljava/lang/Object;)V
      // 0f4: aload 14
      // 0f6: ifnull 11f
      // 0f9: goto 107
      // 0fc: ldc2_w 2446635228576240042
      // 0ff: lload 4
      // 101: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: athrow
      // 107: aload 0
      // 108: iload 2
      // 109: ldc2_w 2446133531417210712
      // 10c: lload 4
      // 10e: invokedynamic Æ (Ljava/lang/Object;IJJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/Xl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: athrow
      // 114: ldc2_w 2446635228576240042
      // 117: lload 4
      // 119: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: athrow
      // 11f: return
      // try (26 -> 32): 33 a/Pl
      // try (28 -> 51): 52 a/Pl
      // try (37 -> 70): 71 a/Pl
      // try (56 -> 89): 90 a/Pl
      // try (75 -> 108): 109 a/Pl
      // try (94 -> 119): 119 a/Pl
   }

   public Object X(jl var1, int var2) {
      long var3 = a ^ 16221492921673L;
      throw b<"Æ">(this, var2, -5127963548271687067L, var3);
   }

   static {
      long var9 = a ^ 2905520958159L;
      long var11 = var9 ^ 96334373216513L;
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[11];
      int var5 = 0;
      String var4 = "ßÍÒyî\u0081%\u008dÌ\u009bb\u0001ÊØP\u0090\u0010¹@(¹ýx\u001dde P;I^0Û\u0010H×½Ný»,×B³\u000b°³N>)\u0010ÿ\u0000¢¦Ú\u0086\f3ñ\u0089\u0088]±ÒË<\u0010\u008eÀí\u0097\fK{ü2ë\u008d\n.A84\u0018'\u009alðÜÂU].{ZL\u0084ÝwÞ>ÝÍYÚ6óÚ\u0010\u0093µ\u009aå#I§¨\u008e\\\u0016\u000bX\u0084\u009d¹\u0010ó'\u0014§\u0089\u0098\u0081xÄ!û´´JN\u0088\u0018ÖÍLÐFÒK\u008d0\u0088â\u00ad\u001dåñø\u0000aÃ0/*\u0018_";
      int var6 = "ßÍÒyî\u0081%\u008dÌ\u009bb\u0001ÊØP\u0090\u0010¹@(¹ýx\u001dde P;I^0Û\u0010H×½Ný»,×B³\u000b°³N>)\u0010ÿ\u0000¢¦Ú\u0086\f3ñ\u0089\u0088]±ÒË<\u0010\u008eÀí\u0097\fK{ü2ë\u008d\n.A84\u0018'\u009alðÜÂU].{ZL\u0084ÝwÞ>ÝÍYÚ6óÚ\u0010\u0093µ\u009aå#I§¨\u008e\\\u0016\u000bX\u0084\u009d¹\u0010ó'\u0014§\u0089\u0098\u0081xÄ!û´´JN\u0088\u0018ÖÍLÐFÒK\u008d0\u0088â\u00ad\u001dåñø\u0000aÃ0/*\u0018_"
         .length();
      char var3 = 16;
      int var14 = -1;

      label27:
      while (true) {
         String var15 = var4.substring(++var14, var14 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var15.getBytes("ISO-8859-1"));
            String var21 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var21;
                  if ((var14 += var3) >= var6) {
                     b = var7;
                     c = new ConcurrentHashMap();
                     K = new Xl(var11);
                     return;
                  }

                  var3 = var4.charAt(var14);
                  break;
               default:
                  var7[var5++] = var21;
                  if ((var14 += var3) < var6) {
                     var3 = var4.charAt(var14);
                     continue label27;
                  }

                  var4 = "\u0013\u0090\u0010\u0006 «Õ2\u001b\u000bKç¼\u0016ßÊ\u009e(Í\u0018·\u0080g%\tÀ2\u008dº=\u0007£\u0018\u0013?\u000b1=\u008e\u0095R½îð;©ä³«±\u000b¤\u0001P±Xh";
                  var6 = "\u0013\u0090\u0010\u0006 «Õ2\u001b\u000bKç¼\u0016ßÊ\u009e(Í\u0018·\u0080g%\tÀ2\u008dº=\u0007£\u0018\u0013?\u000b1=\u008e\u0095R½îð;©ä³«±\u000b¤\u0001P±Xh"
                     .length();
                  var3 = ' ';
                  var14 = -1;
            }

            var15 = var4.substring(++var14, var14 + var3);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 22097;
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
         throw new RuntimeException("a/Xl", var11);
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
         throw new RuntimeException("a/Xl" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 33;
         case 1 -> 30;
         case 2 -> 13;
         case 3 -> 18;
         case 4 -> 16;
         case 5 -> 8;
         case 6 -> 4;
         case 7 -> 61;
         case 8 -> 36;
         case 9 -> 28;
         case 10 -> 59;
         case 11 -> 22;
         case 12 -> 52;
         case 13 -> 56;
         case 14 -> 39;
         case 15 -> 0;
         case 16 -> 19;
         case 17 -> 54;
         case 18 -> 2;
         case 19 -> 46;
         case 20 -> 47;
         case 21 -> 34;
         case 22 -> 20;
         case 23 -> 50;
         case 24 -> 40;
         case 25 -> 12;
         case 26 -> 7;
         case 27 -> 15;
         case 28 -> 27;
         case 29 -> 55;
         case 30 -> 24;
         case 31 -> 53;
         case 32 -> 29;
         case 33 -> 58;
         case 34 -> 42;
         case 35 -> 45;
         case 36 -> 17;
         case 37 -> 1;
         case 38 -> 60;
         case 39 -> 21;
         case 40 -> 3;
         case 41 -> 63;
         case 42 -> 48;
         case 43 -> 41;
         case 44 -> 5;
         case 45 -> 9;
         case 46 -> 10;
         case 47 -> 32;
         case 48 -> 62;
         case 49 -> 6;
         case 50 -> 26;
         case 51 -> 37;
         case 52 -> 51;
         case 53 -> 35;
         case 54 -> 57;
         case 55 -> 49;
         case 56 -> 44;
         case 57 -> 23;
         case 58 -> 38;
         case 59 -> 25;
         case 60 -> 14;
         case 61 -> 43;
         case 62 -> 31;
         default -> 11;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      f[0] = "\u000b\u0001gp";
      f[1] = "6\u0014v\r";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "m\u0016\u001d3{Mf\u0019\f|\u001cOc\u0012\u0013\u001d UH\u0011)= Oc\u0004.*6Dw\u0003\u0002=;";
      f[4] = "\u0011r.j";
      f[5] = "6\u001ejL";
      f[6] = "Rj3\b";
      f[7] = "A\u0012";
      f[8] = "Ki}i";
      f[9] = void.class;
      g[9] = "java/lang/Void";
      f[10] = "\u0003k\u0001\f";
      f[11] = "\u0000]\b\u0002W&\u000bR\u0019M6(\u0000Y\u001d\u0017";
      f[12] = "Ki2m";
      f[13] = "Nz\u00125K_Z)@\u000fS'VeD`\\H[sA\u000fHU\u0019x\u001f`EC\u001c\u0017";
      f[14] = "2'%\u000e^2&tw4\u007fJb;vM^%=0<M/pbt3RMtd'p4\u0010:=0qIO/4uN";
      f[15] = "(`\u001c9>*phEs\u000eJ\u0017<\u001bg4'*d\u0013>~";
      f[16] = "1D(4\b\u001fiLq~8[\u000e\u0018/j\u0002\u00123@'3H";
      f[17] = "msCKaL5{\u001a\u0001Q\u001aR/D\u0015kAowLL!";
      f[18] = "8qqU:\u0000,\"#o9xhm\"\u0016:\u00177fh\u0016KBh\"g\t)Fnq$ov\t<c`\u000b&@*z\u001aQ7B7ma\u0012{Bb\u001c";
      f[19] = "DEfK\nmP\u00164q\u001e\u0015\u0014Y5\b\nzKR\u007f\b{/\u0014\u0016p\u0017\u0019+\u0012E3q@hWTq\t\u0015-PH\r";
      f[20] = "'\t_klW3Z\rQS/w^\n,{MsXYo\u001d\u0015)\u001fQ8|D7\u001fZQ";
      f[21] = "\u0010.ylk\u0018\u00170$0\u000b/,||.0\u001dV*e-os";
      f[22] = "\u0016$~z_\u0006\u0002w,@v~Fs+=H\u001cBux~.D\u00182p)O\u0015\u00062{@";
      f[23] = "\u0019\u0018\u001c\u0000Er\rKN:^\nIOIGRhMI\u001a\u000440\u0017\u000e\u0012SUa\t\u000e\u0019:";
      f[24] = "*b\u0005$\u00033|=\u0018phV\u001a5\u0018aWe'cG|\u0003";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, Xl.class.getClassLoader());
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  f[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(805799582831995L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(805799582831995L, 0L);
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
                  f[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(805799582831995L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 253 && var8 != 'A' && var8 != 'h' && var8 != 165) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 198) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'H') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 253) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'A') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'h') {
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
         throw new RuntimeException("a/Xl" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
