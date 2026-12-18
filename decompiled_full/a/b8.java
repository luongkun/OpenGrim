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

public class b8 {
   private static final jI i;
   private final Hx c;
   private static final long a = odd.cq(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[12];
   private static final String[] g = new String[12];

   public b8(Hx var1) {
      this.c = var1;
   }

   public void e(rq param1, rq param2, ib param3, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/b8.a J
      // 003: ldc2_w 60775964903544
      // 006: lxor
      // 007: lstore 6
      // 009: lload 6
      // 00b: dup2
      // 00c: ldc2_w 85902371937022
      // 00f: lxor
      // 010: lstore 8
      // 012: pop2
      // 013: getstatic a/b8.i La/jI;
      // 016: aload 1
      // 017: invokeinterface a/jI.f (La/rq;)V 2
      // 01c: getstatic a/b8.i La/jI;
      // 01f: invokeinterface a/jI.r ()V 1
      // 024: ldc2_w 1795997517741590508
      // 027: lload 6
      // 029: invokedynamic è (JJ)[La/AY; bsm=a/b8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: aload 3
      // 02f: invokeinterface a/ib.color ()La/od; 1
      // 034: astore 11
      // 036: astore 10
      // 038: aload 3
      // 039: aload 10
      // 03b: ifnonnull 061
      // 03e: instanceof a/kO
      // 041: ifeq 06e
      // 044: goto 052
      // 047: ldc2_w 1796032052184876245
      // 04a: lload 6
      // 04c: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/b8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: athrow
      // 052: aload 3
      // 053: goto 061
      // 056: ldc2_w 1796032052184876245
      // 059: lload 6
      // 05b: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/b8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: athrow
      // 061: checkcast a/kO
      // 064: astore 13
      // 066: aload 13
      // 068: invokevirtual a/kO.kn ()La/od;
      // 06b: goto 070
      // 06e: aload 11
      // 070: astore 12
      // 072: aload 3
      // 073: aload 10
      // 075: ifnonnull 09b
      // 078: instanceof a/Pn
      // 07b: ifeq 0a8
      // 07e: goto 08c
      // 081: ldc2_w 1796032052184876245
      // 084: lload 6
      // 086: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/b8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: athrow
      // 08c: aload 3
      // 08d: goto 09b
      // 090: ldc2_w 1796032052184876245
      // 093: lload 6
      // 095: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/b8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: athrow
      // 09b: checkcast a/Pn
      // 09e: astore 15
      // 0a0: aload 15
      // 0a2: invokevirtual a/Pn.Ff ()D
      // 0a5: goto 0a9
      // 0a8: dconst_1
      // 0a9: dstore 13
      // 0ab: invokestatic a/ia.N ()La/ia;
      // 0ae: invokeinterface a/ia.K ()La/pX; 1
      // 0b3: getstatic a/n_.l La/n_;
      // 0b6: getstatic a/b8.i La/jI;
      // 0b9: lload 8
      // 0bb: aload 1
      // 0bc: aload 3
      // 0bd: dload 4
      // 0bf: aload 11
      // 0c1: aload 12
      // 0c3: dload 13
      // 0c5: invokedynamic accept (JLa/rq;La/ib;DLa/od;La/od;D)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, a/b8.lambda$render$0 (JLa/rq;La/ib;DLa/od;La/od;DLa/So;)V, (La/So;)V ]
      // 0ca: invokeinterface a/pX.h (La/n_;La/rq;Ljava/util/function/Consumer;)V 4
      // 0cf: aload 0
      // 0d0: getfield a/b8.c La/Hx;
      // 0d3: getstatic a/b8.i La/jI;
      // 0d6: aload 1
      // 0d7: aload 2
      // 0d8: aload 3
      // 0d9: invokeinterface a/ib.blendMode ()La/KO; 1
      // 0de: dconst_1
      // 0df: invokevirtual a/Hx.E (La/rq;La/rq;La/rq;La/KO;D)V
      // 0e2: aload 10
      // 0e4: ifnull 11c
      // 0e7: ldc2_w 1795922952735614022
      // 0ea: lload 6
      // 0ec: invokedynamic è (JJ)Z bsm=a/b8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: ifeq 111
      // 0f4: goto 102
      // 0f7: ldc2_w 1796032052184876245
      // 0fa: lload 6
      // 0fc: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/b8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: athrow
      // 102: bipush 0
      // 103: goto 112
      // 106: ldc2_w 1796032052184876245
      // 109: lload 6
      // 10b: invokedynamic è (Ljava/lang/Object;JJ)La/Pl; bsm=a/b8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: athrow
      // 111: bipush 1
      // 112: ldc2_w 1795877958701615833
      // 115: lload 6
      // 117: invokedynamic è (ZJJ)V bsm=a/b8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: return
      // try (22 -> 27): 28 a/Pl
      // try (25 -> 33): 34 a/Pl
      // try (45 -> 50): 51 a/Pl
      // try (48 -> 56): 57 a/Pl
      // try (68 -> 96): 97 a/Pl
      // try (92 -> 103): 103 a/Pl
   }

   public static void q() {
      i.Q();
   }

   static {
      a();
      long var0 = a ^ 16931124528890L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[7];
      int var7 = 0;
      String var6 = "w\"[k\u008eè\u0019P\u000b|w\u009dQq\u0016½\u0099\u0000ý|ø\u0093¤äUT\u009cu\u000eåÝ¨(\u008f|ú¯×Î\u0016\u008cHÃ\u0013´ZfR`U\u0098íã:÷\u008a·ö\u009aü^ÖÃåi\ntÁU¥K\u00127\u0018l\u009c|j¬ñ\u0019W\u0095\u0014xòÚ_ðj\u00899Ô\u009b¹D[Ô\u0010µ7\u009c\u0083VøÙùtÃÆ\u0013)Cp§ MyÔYBµ>|\u00ad\u001eç÷\u0013{\u0099\u0094'Ô©fyFêõe©R\u0085\u001eY®^";
      int var8 = "w\"[k\u008eè\u0019P\u000b|w\u009dQq\u0016½\u0099\u0000ý|ø\u0093¤äUT\u009cu\u000eåÝ¨(\u008f|ú¯×Î\u0016\u008cHÃ\u0013´ZfR`U\u0098íã:÷\u008a·ö\u009aü^ÖÃåi\ntÁU¥K\u00127\u0018l\u009c|j¬ñ\u0019W\u0095\u0014xòÚ_ðj\u00899Ô\u009b¹D[Ô\u0010µ7\u009c\u0083VøÙùtÃÆ\u0013)Cp§ MyÔYBµ>|\u00ad\u001eç÷\u0013{\u0099\u0094'Ô©fyFêõe©R\u0085\u001eY®^"
         .length();
      char var5 = ' ';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     b = var9;
                     d = new ConcurrentHashMap();
                     i = ia.N().K().A(ef.U, false);
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "\u0001\u0094\u008c1\u0000\u0080=\u00ad´¹Ó\u0092\r¹\u0019ÕW¹\u001cGH\u009cDt ?1U}\u0086\u0081]¿\u0011ø\u0011ì_õC\u001c²â\u009f\f3\u0085$\u0007ZÒc¼\u000b\u0016¡&";
                  var8 = "\u0001\u0094\u008c1\u0000\u0080=\u00ad´¹Ó\u0092\r¹\u0019ÕW¹\u001cGH\u009cDt ?1U}\u0086\u0081]¿\u0011ø\u0011ì_õC\u001c²â\u009f\f3\u0085$\u0007ZÒc¼\u000b\u0016¡&"
                     .length();
                  var5 = 24;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 7220;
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
         throw new RuntimeException("a/b8", var11);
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
         throw new RuntimeException("a/b8" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 21;
         case 1 -> 13;
         case 2 -> 32;
         case 3 -> 60;
         case 4 -> 12;
         case 5 -> 3;
         case 6 -> 36;
         case 7 -> 5;
         case 8 -> 47;
         case 9 -> 58;
         case 10 -> 16;
         case 11 -> 15;
         case 12 -> 17;
         case 13 -> 6;
         case 14 -> 27;
         case 15 -> 9;
         case 16 -> 48;
         case 17 -> 29;
         case 18 -> 61;
         case 19 -> 50;
         case 20 -> 26;
         case 21 -> 57;
         case 22 -> 20;
         case 23 -> 25;
         case 24 -> 4;
         case 25 -> 10;
         case 26 -> 8;
         case 27 -> 24;
         case 28 -> 53;
         case 29 -> 7;
         case 30 -> 63;
         case 31 -> 52;
         case 32 -> 44;
         case 33 -> 56;
         case 34 -> 2;
         case 35 -> 18;
         case 36 -> 23;
         case 37 -> 30;
         case 38 -> 19;
         case 39 -> 59;
         case 40 -> 31;
         case 41 -> 62;
         case 42 -> 41;
         case 43 -> 45;
         case 44 -> 42;
         case 45 -> 14;
         case 46 -> 39;
         case 47 -> 54;
         case 48 -> 1;
         case 49 -> 37;
         case 50 -> 51;
         case 51 -> 46;
         case 52 -> 22;
         case 53 -> 35;
         case 54 -> 11;
         case 55 -> 55;
         case 56 -> 43;
         case 57 -> 34;
         case 58 -> 33;
         case 59 -> 38;
         case 60 -> 28;
         case 61 -> 49;
         case 62 -> 0;
         default -> 40;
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
      f[0] = "n?^{";
      f[1] = boolean.class;
      g[1] = "java/lang/Boolean";
      f[2] = void.class;
      g[2] = "java/lang/Void";
      f[3] = "\u0010 \u0016)";
      f[4] = "?\u0001\u0019q";
      f[5] = "r4e#";
      f[6] = "_1\u001e`71?";
      f[7] = "/\n\bic2$\u0005\u0019&\u0002</\u000e\u001d|";
      f[8] = "=\u0002|Siz9Shk\u0018\u0000.\u0013d\u001bke1\u00118k";
      f[9] = "\u0011X\u001ab:o\u0015\t\u000eZz\u0015\u0002I\u0002*8p\u001dK^Z;m\u001bCZ!=q\u000eUe";
      f[10] = "cD\u001f$KE+\b\u000fgr\u001cYA\u001dtIHdE\u0012 Bub\u0015\u001c!OHf\u001aH*r";
      f[11] = "dx\u0018l{h-$\u001cc\u0011\t_\"\u0012m!hd&\b'sU";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, b8.class.getClassLoader());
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
            var12 = b(527637381366293L, 0L);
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
            var23 = b(527637381366293L, 0L);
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
            var23 = b(527637381366293L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 223 && var8 != 203 && var8 != 237 && var8 != 'q') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 252) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 232) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 223) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 203) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 237) {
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
         throw new RuntimeException("a/b8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
