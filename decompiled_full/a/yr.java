package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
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

public class yr {
   private static final long a = odd.os(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long e;
   private static final Object[] f = new Object[12];
   private static final String[] g = new String[12];

   public static void o(List<oz> param0, F6 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/yr.a J
      // 003: ldc2_w 48841796684632
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 32484653493803
      // 00d: lxor
      // 00e: dup2
      // 00f: bipush 48
      // 011: lushr
      // 012: l2i
      // 013: istore 4
      // 015: dup2
      // 016: bipush 16
      // 018: lshl
      // 019: bipush 48
      // 01b: lushr
      // 01c: l2i
      // 01d: istore 5
      // 01f: dup2
      // 020: bipush 32
      // 022: lshl
      // 023: bipush 32
      // 025: lushr
      // 026: l2i
      // 027: istore 6
      // 029: pop2
      // 02a: pop2
      // 02b: ldc2_w 3479095240279914313
      // 02e: lload 2
      // 02f: invokedynamic Ù (JJ)Ljava/lang/String; bsm=a/yr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: astore 7
      // 036: aload 0
      // 037: invokeinterface java/util/List.isEmpty ()Z 1
      // 03c: ifeq 04a
      // 03f: return
      // 040: ldc2_w 3479134990437404678
      // 043: lload 2
      // 044: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/yr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: athrow
      // 04a: invokestatic a/ia.N ()La/ia;
      // 04d: invokeinterface a/ia.R ()La/nf; 1
      // 052: astore 8
      // 054: aload 8
      // 056: invokeinterface a/nf.v ()La/g8; 1
      // 05b: astore 9
      // 05d: invokestatic a/yr.s ()La/g8;
      // 060: astore 10
      // 062: new a/WU
      // 065: dup
      // 066: invokespecial a/WU.<init> ()V
      // 069: aload 9
      // 06b: invokevirtual a/WU.w (La/g8;)La/WU;
      // 06e: astore 11
      // 070: aload 8
      // 072: invokeinterface a/nf.E ()La/mz; 1
      // 077: astore 12
      // 079: aload 0
      // 07a: invokeinterface java/util/List.size ()I 1
      // 07f: getstatic a/gY.m I
      // 082: imul
      // 083: invokestatic java/nio/ByteBuffer.allocate (I)Ljava/nio/ByteBuffer;
      // 086: invokestatic java/nio/ByteOrder.nativeOrder ()Ljava/nio/ByteOrder;
      // 089: invokevirtual java/nio/ByteBuffer.order (Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;
      // 08c: astore 13
      // 08e: bipush 0
      // 08f: istore 14
      // 091: aload 0
      // 092: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 097: astore 15
      // 099: aload 15
      // 09b: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0a0: ifeq 164
      // 0a3: aload 15
      // 0a5: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0aa: checkcast a/oz
      // 0ad: astore 16
      // 0af: aload 7
      // 0b1: ifnull 182
      // 0b4: aload 16
      // 0b6: invokevirtual a/oz.u7 ()F
      // 0b9: aload 7
      // 0bb: ifnull 0e2
      // 0be: goto 0cb
      // 0c1: ldc2_w 3479134990437404678
      // 0c4: lload 2
      // 0c5: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/yr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: athrow
      // 0cb: fconst_0
      // 0cc: fcmpg
      // 0cd: ifle 099
      // 0d0: goto 0dd
      // 0d3: ldc2_w 3479134990437404678
      // 0d6: lload 2
      // 0d7: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/yr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: athrow
      // 0dd: aload 16
      // 0df: invokevirtual a/oz.uC ()F
      // 0e2: fconst_0
      // 0e3: fcmpg
      // 0e4: ifgt 0f9
      // 0e7: aload 7
      // 0e9: ifnonnull 099
      // 0ec: goto 0f9
      // 0ef: ldc2_w 3479134990437404678
      // 0f2: lload 2
      // 0f3: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/yr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: athrow
      // 0f9: aload 13
      // 0fb: aload 9
      // 0fd: aload 11
      // 0ff: aload 12
      // 101: aload 16
      // 103: invokevirtual a/oz.XI ()La/mz;
      // 106: aload 16
      // 108: invokevirtual a/oz.WK ()La/cI;
      // 10b: bipush 1
      // 10c: anewarray 4
      // 10f: dup_x1
      // 110: swap
      // 111: bipush 0
      // 112: swap
      // 113: aastore
      // 114: invokestatic a/yr.L ([Ljava/lang/Object;)La/zg;
      // 117: aload 16
      // 119: invokevirtual a/oz.W0 ()La/cI;
      // 11c: bipush 1
      // 11d: anewarray 4
      // 120: dup_x1
      // 121: swap
      // 122: bipush 0
      // 123: swap
      // 124: aastore
      // 125: invokestatic a/yr.L ([Ljava/lang/Object;)La/zg;
      // 128: aload 16
      // 12a: invokevirtual a/oz.WB ()La/cI;
      // 12d: bipush 1
      // 12e: anewarray 4
      // 131: dup_x1
      // 132: swap
      // 133: bipush 0
      // 134: swap
      // 135: aastore
      // 136: invokestatic a/yr.L ([Ljava/lang/Object;)La/zg;
      // 139: aload 16
      // 13b: invokevirtual a/oz.u7 ()F
      // 13e: aload 16
      // 140: invokevirtual a/oz.uL ()F
      // 143: aload 16
      // 145: invokevirtual a/oz.uu ()F
      // 148: aload 16
      // 14a: invokevirtual a/oz.op ()La/ni;
      // 14d: fconst_0
      // 14e: fconst_0
      // 14f: aload 16
      // 151: invokevirtual a/oz.Uh ()I
      // 154: aload 16
      // 156: invokevirtual a/oz.uC ()F
      // 159: invokestatic a/gY.k (Ljava/nio/ByteBuffer;La/g8;La/WU;La/mz;La/mz;La/zg;La/zg;La/zg;FFFLa/ni;FFIF)V
      // 15c: aload 7
      // 15e: iinc 14 1
      // 161: ifnonnull 099
      // 164: iload 14
      // 166: aload 7
      // 168: ifnull 184
      // 16b: ifne 17c
      // 16e: goto 17b
      // 171: ldc2_w 3479134990437404678
      // 174: lload 2
      // 175: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/yr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: athrow
      // 17b: return
      // 17c: aload 13
      // 17e: invokevirtual java/nio/ByteBuffer.flip ()Ljava/nio/ByteBuffer;
      // 181: pop
      // 182: iload 14
      // 184: istore 15
      // 186: aload 1
      // 187: invokevirtual a/F6.C ()La/F6;
      // 18a: astore 16
      // 18c: aload 8
      // 18e: aload 13
      // 190: iload 4
      // 192: i2c
      // 193: iload 15
      // 195: iload 5
      // 197: i2c
      // 198: aload 10
      // 19a: iload 6
      // 19c: aload 16
      // 19e: invokedynamic run (Ljava/nio/ByteBuffer;CICLa/g8;ILa/F6;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/yr.lambda$render$0 (Ljava/nio/ByteBuffer;CICLa/g8;ILa/F6;)V, ()V ]
      // 1a3: invokeinterface a/nf.e (Ljava/lang/Runnable;)V 2
      // 1a8: return
      // try (33 -> 37): 37 a/Pl
      // try (78 -> 84): 85 a/Pl
      // try (80 -> 92): 93 a/Pl
      // try (99 -> 104): 105 a/Pl
      // try (163 -> 167): 168 a/Pl
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static void C(Object[] var0) {
      ByteBuffer var1 = (ByteBuffer)var0[1];
      long var4 = (Long)var0[0];
      g8 var3 = (g8)var0[3];
      F6 var2 = (F6)var0[4];
      int var6 = (Integer)var0[2];
      var4 = a ^ var4;
      String var10000 = b<"Ù">(8104917168890034043L, var4);
      gU var8 = oU.r(var2.b());
      String var7 = var10000;

      label31: {
         label30: {
            label29: {
               try {
                  var13 = var8;
                  if (var7 == null) {
                     break label29;
                  }

                  if (var8 == null) {
                     break label30;
                  }
               } catch (Pl var11) {
                  throw b<"Ù">(var11, 8104816172968579124L, var4);
               }

               var13 = var8;
            }

            try {
               if (var13.qR().T() != null) {
                  break label31;
               }
            } catch (Pl var10) {
               throw b<"Ù">(var10, 8104816172968579124L, var4);
            }
         }

         try {
            return;
         } catch (Pl var9) {
            throw b<"Ù">(var9, 8104816172968579124L, var4);
         }
      }

      ia.N().K().n(n_.I, var1, gY.m, var6, a<"e">(20807, 1498953938800004555L ^ var4), var3x -> {
         var8.Y(var3x);
         var3x.H(var2xx -> T(var2xx, var3, var2));
      });
   }

   public static void T(RE var0, g8 var1, F6 var2) {
      long var3 = a ^ 135481678237215L;
      var0.q(a<"e">(7483, 40154539625759943L ^ var3), var1.O(new float[(int)e]));
      var0.O(a<"e">(13902, 5186430649417494451L ^ var3), var2.h());
      var0.O(a<"e">(31853, 2557833927492281750L ^ var3), var2.y());
      b<"Ù">(3823395433407705614L, var3);
      var0.O(a<"e">(16506, 4621635607020444032L ^ var3), var2.S());

      try {
         var0.O(a<"e">(9931, 3864073746386452277L ^ var3), var2.e());
         var0.O(a<"e">(9866, 6023852182785490802L ^ var3), var2.I());
         var0.O(a<"e">(952, 932108258599361095L ^ var3), var2.R());
         if (b<"Ù">(3823524898281238685L, var3)) {
            b<"Ù">("KMAWjc", 3823443656456536429L, var3);
         }
      } catch (Pl var6) {
         throw b<"Ù">(var6, 3823285074323330369L, var3);
      }
   }

   public static g8 s() {
      return new g8().o(0.5F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.5F, 0.5F, 0.0F, 1.0F).w(ia.N().R().L());
   }

   private static zg L(Object[] var0) {
      cI var1 = (cI)var0[0];
      return new zg((float)var1.Cf(), (float)var1.CF(), (float)var1.CV());
   }

   static {
      a();
      long var5 = a ^ 5922666791768L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[8];
      int var12 = 0;
      String var11 = "Oø\u0085\u009eÈø½~\u0004«©\u008eí\u008dñ\u000eI©ªÇÃ\u0000A!³Ùm\u0090í\u009czw(\u009ej\\\u008eÅ\u0002G°Çk\u0012\u009aÝø÷ »TRá¡ñÉ\u0010B'/\u0098¶Rº¡ú\u0000\u009eFI¾\u0014Æ\u0018.\u0087`¼ù\f`\u009f#Ø,Á\u0002~\u0015Ê\u0080E,VÉ\u008aÔê(çòXz\b_VÈ§Å\u0085;\u009e\u0092*ÕÊ¸ê\u00adY,\u001a\u0089\u0088\u008c\u0085º\u0000ÎM\u0018ésTE\u0011</\u0099(w*©òù\u001f\u0016Rþ\u0006\u0087SM\u000b\u0001kbÿ]'8i)!Ê\u001fz\u008b0ç#Ý¤ÁÅ¦{|ñ:\u0018¨f-\u009a(¢Ñ1\u0082Ð\"\u0005Ì¨-õ×HâN¿ê¹\u009c";
      int var13 = "Oø\u0085\u009eÈø½~\u0004«©\u008eí\u008dñ\u000eI©ªÇÃ\u0000A!³Ùm\u0090í\u009czw(\u009ej\\\u008eÅ\u0002G°Çk\u0012\u009aÝø÷ »TRá¡ñÉ\u0010B'/\u0098¶Rº¡ú\u0000\u009eFI¾\u0014Æ\u0018.\u0087`¼ù\f`\u009f#Ø,Á\u0002~\u0015Ê\u0080E,VÉ\u008aÔê(çòXz\b_VÈ§Å\u0085;\u009e\u0092*ÕÊ¸ê\u00adY,\u001a\u0089\u0088\u008c\u0085º\u0000ÎM\u0018ésTE\u0011</\u0099(w*©òù\u001f\u0016Rþ\u0006\u0087SM\u000b\u0001kbÿ]'8i)!Ê\u001fz\u008b0ç#Ý¤ÁÅ¦{|ñ:\u0018¨f-\u009a(¢Ñ1\u0082Ð\"\u0005Ì¨-õ×HâN¿ê¹\u009c"
         .length();
      char var10 = ' ';
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var11.substring(++var17, var17 + var10);
         byte var10001 = -1;

         while (true) {
            byte[] var15 = var7.doFinal(var18.getBytes("ISO-8859-1"));
            String var26 = a(var15).intern();
            switch (var10001) {
               case 0:
                  var14[var12++] = var26;
                  if ((var17 += var10) >= var13) {
                     b = var14;
                     c = new ConcurrentHashMap();
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 4971570416397748670L;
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
                     long var30 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     var10001 = -1;
                     e = var30;
                     return;
                  }

                  var10 = var11.charAt(var17);
                  break;
               default:
                  var14[var12++] = var26;
                  if ((var17 += var10) < var13) {
                     var10 = var11.charAt(var17);
                     continue label37;
                  }

                  var11 = "ì\u00193¡W\u0090jåÐI&¸ÅH\u0005Ô0%E[¸Çcs(ùµ\u0017\u0013ÎLÀW´CÔ\u0097\u0084.#¥ l¥ig\u0001[ÝAP¦ü¼\u001f\u0081\u0088\u009er},Þ&ú\u0084";
                  var13 = "ì\u00193¡W\u0090jåÐI&¸ÅH\u0005Ô0%E[¸Çcs(ùµ\u0017\u0013ÎLÀW´CÔ\u0097\u0084.#¥ l¥ig\u0001[ÝAP¦ü¼\u001f\u0081\u0088\u009er},Þ&ú\u0084"
                     .length();
                  var10 = 24;
                  var17 = -1;
            }

            var18 = var11.substring(++var17, var17 + var10);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 27895;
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
         throw new RuntimeException("a/yr", var11);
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
         throw new RuntimeException("a/yr" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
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
         case 0 -> 45;
         case 1 -> 41;
         case 2 -> 36;
         case 3 -> 44;
         case 4 -> 13;
         case 5 -> 54;
         case 6 -> 16;
         case 7 -> 32;
         case 8 -> 28;
         case 9 -> 47;
         case 10 -> 37;
         case 11 -> 2;
         case 12 -> 43;
         case 13 -> 20;
         case 14 -> 53;
         case 15 -> 30;
         case 16 -> 7;
         case 17 -> 38;
         case 18 -> 26;
         case 19 -> 50;
         case 20 -> 58;
         case 21 -> 9;
         case 22 -> 25;
         case 23 -> 14;
         case 24 -> 10;
         case 25 -> 27;
         case 26 -> 63;
         case 27 -> 62;
         case 28 -> 61;
         case 29 -> 52;
         case 30 -> 22;
         case 31 -> 29;
         case 32 -> 5;
         case 33 -> 12;
         case 34 -> 48;
         case 35 -> 24;
         case 36 -> 17;
         case 37 -> 4;
         case 38 -> 33;
         case 39 -> 8;
         case 40 -> 23;
         case 41 -> 60;
         case 42 -> 42;
         case 43 -> 1;
         case 44 -> 21;
         case 45 -> 15;
         case 46 -> 57;
         case 47 -> 34;
         case 48 -> 51;
         case 49 -> 6;
         case 50 -> 40;
         case 51 -> 11;
         case 52 -> 49;
         case 53 -> 46;
         case 54 -> 0;
         case 55 -> 19;
         case 56 -> 59;
         case 57 -> 39;
         case 58 -> 31;
         case 59 -> 18;
         case 60 -> 3;
         case 61 -> 35;
         case 62 -> 56;
         default -> 55;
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

   private static void a() {
      f[0] = "fJ\u0006o";
      f[1] = "7_R>";
      f[2] = "\u0016\u000bp/";
      f[3] = "u\by0Y@~\u0007h\u007f$Xm\u0000a6";
      f[4] = void.class;
      g[4] = "java/lang/Void";
      f[5] = "\nuX?";
      f[6] = boolean.class;
      g[6] = "java/lang/Boolean";
      f[7] = "\b\u0000\u0006\u001d\u0013\u0011\u0003\u000f\u0017Rr\u001f\b\u0004\u0013\b";
      f[8] = "2tUq8lyn\u0011\u0003k\u001e:yQ9e%</\u0010o\u0002'h)Pd9!>h\u0006\u0003";
      f[9] = "!\u0017]m+!(P\u001bjY\u0004\u0018QIq5%~\b]~<N";
      f[10] = "\u000b#L#&3\u0002d\n$T32eX?87T<L01\\\t`T=-9\u000b-KmT";
      f[11] = "}\u001a(7%:-K%?\\1FG0`!j&\u0018&(=Q";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, yr.class.getClassLoader());
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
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
            var12 = b(493308206643248L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(493308206643248L, 0L);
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
            var23 = b(493308206643248L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'e' && var8 != 'v' && var8 != 'Z' && var8 != 'W') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 236) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 217) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'e') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'v') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Z') {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/yr" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
