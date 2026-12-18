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

public class CFu {
   private static final zg m;
   private static final zg N;
   private static final zg R;
   private static final long a = odd.ms(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[8];
   private static final String[] f = new String[8];

   public static void m(List<vK> param0, F6 param1, CNw param2, f_ param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CFu.a J
      // 003: ldc2_w 39376454699065
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 128823931930668
      // 00f: lxor
      // 010: lstore 6
      // 012: pop2
      // 013: ldc2_w -5499530885502251121
      // 016: lload 4
      // 018: invokedynamic Õ (JJ)Z bsm=a/CFu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: istore 8
      // 01f: aload 0
      // 020: invokeinterface java/util/List.isEmpty ()Z 1
      // 025: ifeq 034
      // 028: return
      // 029: ldc2_w -5499652506506406826
      // 02c: lload 4
      // 02e: invokedynamic Õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: athrow
      // 034: invokestatic a/ia.N ()La/ia;
      // 037: invokeinterface a/ia.R ()La/nf; 1
      // 03c: astore 9
      // 03e: aload 9
      // 040: invokeinterface a/nf.v ()La/g8; 1
      // 045: astore 10
      // 047: invokestatic a/yr.s ()La/g8;
      // 04a: astore 11
      // 04c: new a/WU
      // 04f: dup
      // 050: invokespecial a/WU.<init> ()V
      // 053: aload 10
      // 055: invokevirtual a/WU.w (La/g8;)La/WU;
      // 058: astore 12
      // 05a: aload 9
      // 05c: invokeinterface a/nf.E ()La/mz; 1
      // 061: astore 13
      // 063: aload 0
      // 064: invokeinterface java/util/List.size ()I 1
      // 069: getstatic a/gY.m I
      // 06c: imul
      // 06d: invokestatic java/nio/ByteBuffer.allocate (I)Ljava/nio/ByteBuffer;
      // 070: invokestatic java/nio/ByteOrder.nativeOrder ()Ljava/nio/ByteOrder;
      // 073: invokevirtual java/nio/ByteBuffer.order (Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;
      // 076: astore 14
      // 078: bipush 0
      // 079: istore 15
      // 07b: aload 0
      // 07c: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 081: astore 16
      // 083: aload 16
      // 085: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 08a: ifeq 129
      // 08d: aload 16
      // 08f: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 094: checkcast a/vK
      // 097: astore 17
      // 099: iload 8
      // 09b: ifne 148
      // 09e: aload 17
      // 0a0: iload 8
      // 0a2: ifne 0cb
      // 0a5: goto 0b3
      // 0a8: ldc2_w -5499652506506406826
      // 0ab: lload 4
      // 0ad: invokedynamic Õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: athrow
      // 0b3: invokevirtual a/vK.UD ()F
      // 0b6: fconst_0
      // 0b7: fcmpg
      // 0b8: ifle 083
      // 0bb: goto 0c9
      // 0be: ldc2_w -5499652506506406826
      // 0c1: lload 4
      // 0c3: invokedynamic Õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: athrow
      // 0c9: aload 17
      // 0cb: invokevirtual a/vK.UY ()F
      // 0ce: fconst_0
      // 0cf: fcmpg
      // 0d0: ifgt 0e6
      // 0d3: iload 8
      // 0d5: ifeq 083
      // 0d8: goto 0e6
      // 0db: ldc2_w -5499652506506406826
      // 0de: lload 4
      // 0e0: invokedynamic Õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: athrow
      // 0e6: aload 14
      // 0e8: aload 10
      // 0ea: aload 12
      // 0ec: aload 13
      // 0ee: aload 17
      // 0f0: invokevirtual a/vK.DD ()La/mz;
      // 0f3: getstatic a/CFu.m La/zg;
      // 0f6: getstatic a/CFu.N La/zg;
      // 0f9: getstatic a/CFu.R La/zg;
      // 0fc: aload 17
      // 0fe: invokevirtual a/vK.UD ()F
      // 101: aload 17
      // 103: invokevirtual a/vK.UN ()F
      // 106: fconst_0
      // 107: getstatic a/ni.H La/ni;
      // 10a: aload 17
      // 10c: invokevirtual a/vK.U8 ()F
      // 10f: aload 17
      // 111: invokevirtual a/vK.Ug ()F
      // 114: aload 17
      // 116: invokevirtual a/vK.ER ()I
      // 119: aload 17
      // 11b: invokevirtual a/vK.UY ()F
      // 11e: invokestatic a/gY.k (Ljava/nio/ByteBuffer;La/g8;La/WU;La/mz;La/mz;La/zg;La/zg;La/zg;FFFLa/ni;FFIF)V
      // 121: iload 8
      // 123: iinc 15 1
      // 126: ifeq 083
      // 129: iload 15
      // 12b: iload 8
      // 12d: ifne 14a
      // 130: ifne 142
      // 133: goto 141
      // 136: ldc2_w -5499652506506406826
      // 139: lload 4
      // 13b: invokedynamic Õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: athrow
      // 141: return
      // 142: aload 14
      // 144: invokevirtual java/nio/ByteBuffer.flip ()Ljava/nio/ByteBuffer;
      // 147: pop
      // 148: iload 15
      // 14a: istore 16
      // 14c: aload 1
      // 14d: invokevirtual a/F6.C ()La/F6;
      // 150: astore 17
      // 152: aload 9
      // 154: aload 14
      // 156: iload 16
      // 158: aload 11
      // 15a: aload 17
      // 15c: lload 6
      // 15e: aload 2
      // 15f: aload 3
      // 160: invokedynamic run (Ljava/nio/ByteBuffer;ILa/g8;La/F6;JLa/CNw;La/f_;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/CFu.lambda$render$0 (Ljava/nio/ByteBuffer;ILa/g8;La/F6;JLa/CNw;La/f_;)V, ()V ]
      // 165: invokeinterface a/nf.e (Ljava/lang/Runnable;)V 2
      // 16a: return
      // try (14 -> 18): 18 a/Pl
      // try (59 -> 64): 65 a/Pl
      // try (61 -> 73): 74 a/Pl
      // try (79 -> 85): 86 a/Pl
      // try (117 -> 121): 122 a/Pl
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static void M(Object[] var0) {
      CNw var3 = (CNw)var0[5];
      ByteBuffer var5 = (ByteBuffer)var0[0];
      F6 var1 = (F6)var0[4];
      long var7 = (Long)var0[3];
      f_ var4 = (f_)var0[6];
      int var2 = (Integer)var0[1];
      g8 var6 = (g8)var0[2];
      var7 = a ^ var7;
      long var9 = var7 ^ 16236616342151L;
      boolean var11 = b<"Õ">(-249959005779103629L, var7);

      gU var10000;
      label48: {
         try {
            if (var4 == f_.j) {
               var10000 = oU.m();
               break label48;
            }
         } catch (Pl var16) {
            throw b<"Õ">(var16, -250094677969003652L, var7);
         }

         var10000 = oU.r(var1.b());
      }

      gU var12 = var10000;

      label40: {
         label39: {
            label38: {
               try {
                  var10000 = var12;
                  if (var7 < -1880952295574680008L || !var11) {
                     break label38;
                  }

                  if (var12 == null) {
                     break label39;
                  }
               } catch (Pl var15) {
                  throw b<"Õ">(var15, -250094677969003652L, var7);
               }

               var10000 = var12;
            }

            try {
               if (var10000.qR().T() != null) {
                  break label40;
               }
            } catch (Pl var14) {
               throw b<"Õ">(var14, -250094677969003652L, var7);
            }
         }

         try {
            return;
         } catch (Pl var13) {
            throw b<"Õ">(var13, -250094677969003652L, var7);
         }
      }

      ia.N().K().n(n_.gg, var5, gY.m, var2, a<"d">(15681, 1570149375642061039L ^ var7), var7x -> {
         var9 = a ^ var9;
         int var8 = (int)((var9 ^ 131804198377319L) >>> 32);
         int var9x = (int)((var9 ^ 131804198377319L) << 32 >>> 32);
         var12.Y(var7x);
         var7x.H(var6xx -> {
            long var7xx = ((long)var8 << 32 | (long)var9x << 32 >>> 32) ^ a;
            yr.T(var6xx, var6, var1);
            var6xx.N(a<"d">(12794, 7297140771039971765L ^ var7xx), var4.n());
            Ww.z(var6xx, var3);
         });
      });
   }

   public static void e() {
      oU.e();
   }

   static {
      a();
      long var0 = a ^ 33215115941731L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[2];
      int var7 = 0;
      String var6 = "\u008aY½\u0011O=\u009a\u009a²Uéî\u001eÖm\u0088D¯ù\u000eæ\u00196i(-ñ\u00ad9£lð\u008a\u007f\u009cû»¿ä\u0081\n\u0013Ý3¥5\u008d;:&\u008c\u0084>©\u007f\u0099,\u0091\u001cèÿÉ\u0081øç";
      int var8 = "\u008aY½\u0011O=\u009a\u009a²Uéî\u001eÖm\u0088D¯ù\u000eæ\u00196i(-ñ\u00ad9£lð\u008a\u007f\u009cû»¿ä\u0081\n\u0013Ý3¥5\u008d;:&\u008c\u0084>©\u007f\u0099,\u0091\u001cèÿÉ\u0081øç"
         .length();
      char var5 = 24;
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            b = var9;
            c = new ConcurrentHashMap();
            m = new zg(1.0F, 0.0F, 0.0F);
            N = new zg(0.0F, 1.0F, 0.0F);
            R = new zg(0.0F, 0.0F, 1.0F);
            return;
         }

         var5 = var6.charAt(var4);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 2345;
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
         throw new RuntimeException("a/CFu", var11);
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
         throw new RuntimeException("a/CFu" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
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
         case 0 -> 56;
         case 1 -> 38;
         case 2 -> 29;
         case 3 -> 32;
         case 4 -> 57;
         case 5 -> 19;
         case 6 -> 10;
         case 7 -> 52;
         case 8 -> 1;
         case 9 -> 25;
         case 10 -> 37;
         case 11 -> 14;
         case 12 -> 26;
         case 13 -> 31;
         case 14 -> 18;
         case 15 -> 21;
         case 16 -> 33;
         case 17 -> 49;
         case 18 -> 2;
         case 19 -> 51;
         case 20 -> 24;
         case 21 -> 9;
         case 22 -> 54;
         case 23 -> 22;
         case 24 -> 13;
         case 25 -> 41;
         case 26 -> 46;
         case 27 -> 45;
         case 28 -> 30;
         case 29 -> 42;
         case 30 -> 0;
         case 31 -> 43;
         case 32 -> 61;
         case 33 -> 4;
         case 34 -> 3;
         case 35 -> 58;
         case 36 -> 48;
         case 37 -> 8;
         case 38 -> 39;
         case 39 -> 50;
         case 40 -> 53;
         case 41 -> 47;
         case 42 -> 5;
         case 43 -> 7;
         case 44 -> 40;
         case 45 -> 62;
         case 46 -> 35;
         case 47 -> 55;
         case 48 -> 11;
         case 49 -> 60;
         case 50 -> 6;
         case 51 -> 12;
         case 52 -> 34;
         case 53 -> 63;
         case 54 -> 15;
         case 55 -> 36;
         case 56 -> 28;
         case 57 -> 59;
         case 58 -> 16;
         case 59 -> 44;
         case 60 -> 20;
         case 61 -> 23;
         case 62 -> 17;
         default -> 27;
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

   private static void a() {
      e[0] = ">Sgr";
      e[1] = boolean.class;
      f[1] = "java/lang/Boolean";
      e[2] = "\u0010\u0018K\"1";
      e[3] = "qSEs";
      e[4] = "&\u0003)\b\b\\-\f8GiR&\u0007<\u001d";
      e[5] = "qOcv-\u001c%K!vJ\fH\u0013:xz\n0E;v2erM,:%\u001d$L\"rJ";
      e[6] = "\b\u0004;/!\u0002P\u00039W\u0004{\u0015[9n8AV\tzW";
      e[7] = "A8\u001fJ`\u0014\u0019?\u001d2\u007fm\\g\u001d\u000byW\u001f5^2";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, CFu.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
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
            var12 = b(342326606176975L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(342326606176975L, 0L);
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
            var23 = b(342326606176975L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 218 && var8 != 'M' && var8 != 181 && var8 != 'D') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 221) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 213) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 218) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'M') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 181) {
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
         throw new RuntimeException("a/CFu" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
