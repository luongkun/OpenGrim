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

public class Xn extends PC<we> {
   public static final Xn k;
   private static final long a = odd.iJ(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[28];
   private static final String[] g = new String[28];

   private Xn(long var1) {
      var1 = a ^ var1;
      super(
         new ma(
            a<"q">(21135, 8926233616173383794L ^ var1),
            List.of(
               new CNr(a<"q">(23189, 5311997744986835049L ^ var1), new lR(b<"ç">(-6122168446483463029L, var1), null, false), true),
               new CNr(a<"q">(3377, 7319504774248472513L ^ var1), new lR(b<"ç">(-6122168446483463029L, var1), null, false), true),
               new CNr(
                  a<"q">(5598, 8078773895732758315L ^ var1),
                  new lR(b<"ç">(-6120784124653480190L, var1), a<"q">(20835, 2787589079074489232L ^ var1), false),
                  false
               ),
               new CNr(a<"q">(20531, 6970870124341379789L ^ var1), new lR(b<"ç">(-6122168446483463029L, var1), null, false), true),
               new CNr(a<"q">(8583, 3762800900419957631L ^ var1), new lR(b<"ç">(-6122150522064255876L, var1), null, false), true),
               new CNr(a<"q">(30870, 6651534732816673389L ^ var1), new lR(b<"ç">(-6122168446483463029L, var1), null, false), true),
               new CNr(a<"q">(9337, 6796090924280526478L ^ var1), new lR(b<"ç">(-6122150522064255876L, var1), null, false), true)
            ),
            List.of(
               new Fn(a<"q">(29617, 2512330267269488965L ^ var1), List.of()),
               new Fn(a<"q">(28571, 8033629176152849770L ^ var1), List.of(new lR(b<"ç">(-6120565995448579284L, var1), null, false))),
               new Fn(a<"q">(25259, 346956646778007636L ^ var1), List.of()),
               new Fn(a<"q">(30737, 2192761437555157731L ^ var1), List.of(new lR(b<"ç">(-6120565995448579284L, var1), null, false))),
               new Fn(a<"q">(19609, 8241981130555088483L ^ var1), List.of()),
               new Fn(a<"q">(20198, 8362746614284737567L ^ var1), List.of())
            ),
            List.of()
         ),
         we.class
      );
   }

   @Override
   public List<_A<?>> s() {
      long var1 = a ^ 108188070177590L;
      return List.of(b<"ç">(8394407101381659785L, var1));
   }

   public HQ Y(we var1, int var2) {
      long var3 = a ^ 76313548936487L;

      try {
         switch (var2) {
            case 0:
               return var1.V;
            case 1:
               return var1.H;
            case 2:
               return var1.Z;
            case 3:
               return var1.R;
            case 4:
               return var1.M;
            case 5:
               return var1.J;
            case 6:
               return var1.h;
            default:
               throw b<"o">(this, var2, 5362218076884045006L, var3);
         }
      } catch (Pl var5) {
         throw b<"x">(var5, 5363116993450354849L, var3);
      }
   }

   public void e(we param1, int param2, DA param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Xn.a J
      // 003: ldc2_w 139037978295892
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 112922947162989
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 8828257958322
      // 016: lxor
      // 017: lstore 8
      // 019: dup2
      // 01a: ldc2_w 81782426714113
      // 01d: lxor
      // 01e: lstore 10
      // 020: dup2
      // 021: ldc2_w 16110814737738
      // 024: lxor
      // 025: lstore 12
      // 027: pop2
      // 028: ldc2_w -2224975724041781470
      // 02b: lload 4
      // 02d: invokedynamic x (JJ)[Ljava/lang/String; bsm=a/Xn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: astore 14
      // 034: iload 2
      // 035: tableswitch 284 0 5 39 62 120 143 208 246
      // 05c: aload 1
      // 05d: invokevirtual a/we.S ()V
      // 060: aload 14
      // 062: ifnull 169
      // 065: goto 073
      // 068: ldc2_w -2225159325552245806
      // 06b: lload 4
      // 06d: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: athrow
      // 073: aload 1
      // 074: aload 3
      // 075: bipush 0
      // 076: ldc2_w -2225252272541335949
      // 079: lload 4
      // 07b: invokedynamic o (Ljava/lang/Object;IJJ)I bsm=a/Xn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: lload 8
      // 082: bipush 2
      // 083: anewarray 196
      // 086: dup_x2
      // 087: dup_x2
      // 088: pop
      // 089: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08c: bipush 1
      // 08d: swap
      // 08e: aastore
      // 08f: dup_x1
      // 090: swap
      // 091: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 094: bipush 0
      // 095: swap
      // 096: aastore
      // 097: invokevirtual a/we.A ([Ljava/lang/Object;)V
      // 09a: aload 14
      // 09c: ifnull 169
      // 09f: goto 0ad
      // 0a2: ldc2_w -2225159325552245806
      // 0a5: lload 4
      // 0a7: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: athrow
      // 0ad: aload 1
      // 0ae: invokevirtual a/we.y ()V
      // 0b1: aload 14
      // 0b3: ifnull 169
      // 0b6: goto 0c4
      // 0b9: ldc2_w -2225159325552245806
      // 0bc: lload 4
      // 0be: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: athrow
      // 0c4: aload 1
      // 0c5: aload 3
      // 0c6: bipush 0
      // 0c7: ldc2_w -2225252272541335949
      // 0ca: lload 4
      // 0cc: invokedynamic o (Ljava/lang/Object;IJJ)I bsm=a/Xn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: lload 12
      // 0d3: bipush 2
      // 0d4: anewarray 196
      // 0d7: dup_x2
      // 0d8: dup_x2
      // 0d9: pop
      // 0da: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0dd: bipush 1
      // 0de: swap
      // 0df: aastore
      // 0e0: dup_x1
      // 0e1: swap
      // 0e2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e5: bipush 0
      // 0e6: swap
      // 0e7: aastore
      // 0e8: ldc2_w -2224785295944874735
      // 0eb: lload 4
      // 0ed: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Xn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: aload 14
      // 0f4: ifnull 169
      // 0f7: goto 105
      // 0fa: ldc2_w -2225159325552245806
      // 0fd: lload 4
      // 0ff: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: athrow
      // 105: aload 1
      // 106: lload 6
      // 108: bipush 1
      // 109: anewarray 196
      // 10c: dup_x2
      // 10d: dup_x2
      // 10e: pop
      // 10f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 112: bipush 0
      // 113: swap
      // 114: aastore
      // 115: invokevirtual a/we.q ([Ljava/lang/Object;)V
      // 118: aload 14
      // 11a: ifnull 169
      // 11d: goto 12b
      // 120: ldc2_w -2225159325552245806
      // 123: lload 4
      // 125: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: athrow
      // 12b: aload 1
      // 12c: lload 10
      // 12e: bipush 1
      // 12f: anewarray 196
      // 132: dup_x2
      // 133: dup_x2
      // 134: pop
      // 135: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 138: bipush 0
      // 139: swap
      // 13a: aastore
      // 13b: invokevirtual a/we.l ([Ljava/lang/Object;)V
      // 13e: aload 14
      // 140: ifnull 169
      // 143: goto 151
      // 146: ldc2_w -2225159325552245806
      // 149: lload 4
      // 14b: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: athrow
      // 151: aload 0
      // 152: iload 2
      // 153: ldc2_w -2225786753319242795
      // 156: lload 4
      // 158: invokedynamic o (Ljava/lang/Object;IJJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/Xn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: athrow
      // 15e: ldc2_w -2225159325552245806
      // 161: lload 4
      // 163: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: athrow
      // 169: return
      // try (26 -> 32): 33 a/Pl
      // try (28 -> 62): 63 a/Pl
      // try (37 -> 71): 72 a/Pl
      // try (67 -> 103): 104 a/Pl
      // try (76 -> 122): 123 a/Pl
      // try (108 -> 141): 142 a/Pl
      // try (127 -> 152): 152 a/Pl
   }

   public Object j(we var1, int var2) {
      long var3 = a ^ 17901327877597L;
      throw b<"o">(this, var2, -7307435187963193894L, var3);
   }

   static {
      long var9 = a ^ 49512585421759L;
      long var11 = var9 ^ 92145814620341L;
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[15];
      int var5 = 0;
      String var4 = "ú´8\u0016U\u0005CDc\u00adå\u008e\u0096\u0013ïæ\u0010Â6\u0003î\u0017kèãu\u009d\u001a\u00adyzÆq \u0019F4R\u009c\u0019Ã~:/\\\u0016\u000eFKÛ)j×*ùâOÁÃÙÅÜ©-ßÐ\u0010Åß\u00922Ò÷ÏÚ*S\u008a\u0090a`bÉ\u0018ÕH\u00ad\u0088\u0015pØ\u0005SË\u0007\u0091«\u007f\u0019þ`\u009eèív\u007fY=\u0010ó\u000eË|\u0000\u001d\\Þ\u00934È]-m1z\u0010\u001bÈY:ð\u008eù\u0018ó4jä\u007fU\b \u0010¸Í{\u0095ro£_}¨\u0006]ø\u0093c#\u0010³\u008b\u0015\u0017ØVì¢!ÉG\u000bk\u000b\u008a\u0017\u0018¸\u009b`ÿï8*èO·\u0005\u008bÅ¿®Zã{X¡\rB9\u0005 c¸Ø\u001f\u0017ØÃ\u0094TÏP1\u0004¥pF¿è;¹-\u009bVg!A£d\u0092Í\u0000Ð\u0010ä\u0014\u0014\u009cì\b\u0004®Ö\u0092Xbhy\u0091H\u0010&\u0081'v}\u009aÓ\u008a&yÝc\u000f\u009a09";
      int var6 = "ú´8\u0016U\u0005CDc\u00adå\u008e\u0096\u0013ïæ\u0010Â6\u0003î\u0017kèãu\u009d\u001a\u00adyzÆq \u0019F4R\u009c\u0019Ã~:/\\\u0016\u000eFKÛ)j×*ùâOÁÃÙÅÜ©-ßÐ\u0010Åß\u00922Ò÷ÏÚ*S\u008a\u0090a`bÉ\u0018ÕH\u00ad\u0088\u0015pØ\u0005SË\u0007\u0091«\u007f\u0019þ`\u009eèív\u007fY=\u0010ó\u000eË|\u0000\u001d\\Þ\u00934È]-m1z\u0010\u001bÈY:ð\u008eù\u0018ó4jä\u007fU\b \u0010¸Í{\u0095ro£_}¨\u0006]ø\u0093c#\u0010³\u008b\u0015\u0017ØVì¢!ÉG\u000bk\u000b\u008a\u0017\u0018¸\u009b`ÿï8*èO·\u0005\u008bÅ¿®Zã{X¡\rB9\u0005 c¸Ø\u001f\u0017ØÃ\u0094TÏP1\u0004¥pF¿è;¹-\u009bVg!A£d\u0092Í\u0000Ð\u0010ä\u0014\u0014\u009cì\b\u0004®Ö\u0092Xbhy\u0091H\u0010&\u0081'v}\u009aÓ\u008a&yÝc\u000f\u009a09"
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
                     k = new Xn(var11);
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

                  var4 = "WØNÏxZK\u0080¬Ã\u0091%ë¥y° \u0006=?\u0005¡Zj\u008c2\u0087\u0081§|[\u0081\bæ!\u0094L\u0014í\u0001\u0007Ò{ÓA÷§ì\u0003";
                  var6 = "WØNÏxZK\u0080¬Ã\u0091%ë¥y° \u0006=?\u0005¡Zj\u008c2\u0087\u0081§|[\u0081\bæ!\u0094L\u0014í\u0001\u0007Ò{ÓA÷§ì\u0003".length();
                  var3 = 16;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 14835;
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
         throw new RuntimeException("a/Xn", var11);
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
         throw new RuntimeException("a/Xn" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 47;
         case 1 -> 16;
         case 2 -> 6;
         case 3 -> 0;
         case 4 -> 34;
         case 5 -> 26;
         case 6 -> 39;
         case 7 -> 1;
         case 8 -> 52;
         case 9 -> 14;
         case 10 -> 25;
         case 11 -> 37;
         case 12 -> 8;
         case 13 -> 5;
         case 14 -> 50;
         case 15 -> 3;
         case 16 -> 62;
         case 17 -> 56;
         case 18 -> 28;
         case 19 -> 49;
         case 20 -> 55;
         case 21 -> 27;
         case 22 -> 13;
         case 23 -> 42;
         case 24 -> 10;
         case 25 -> 30;
         case 26 -> 21;
         case 27 -> 24;
         case 28 -> 18;
         case 29 -> 4;
         case 30 -> 48;
         case 31 -> 53;
         case 32 -> 63;
         case 33 -> 36;
         case 34 -> 59;
         case 35 -> 38;
         case 36 -> 60;
         case 37 -> 17;
         case 38 -> 35;
         case 39 -> 33;
         case 40 -> 58;
         case 41 -> 57;
         case 42 -> 44;
         case 43 -> 12;
         case 44 -> 9;
         case 45 -> 45;
         case 46 -> 19;
         case 47 -> 11;
         case 48 -> 2;
         case 49 -> 7;
         case 50 -> 41;
         case 51 -> 43;
         case 52 -> 29;
         case 53 -> 32;
         case 54 -> 15;
         case 55 -> 20;
         case 56 -> 61;
         case 57 -> 31;
         case 58 -> 51;
         case 59 -> 46;
         case 60 -> 23;
         case 61 -> 22;
         case 62 -> 54;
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

   private static void b() {
      f[0] = "\u001c iV";
      f[1] = "\u0004\u0006` ";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "\u001eX\nm";
      f[4] = "KZb7";
      f[5] = ".\u0011>md^%\u001e/\"\u0003\\ \u00150C?F\u000b\u0016\nc?\\ \u0003\rt)W4\u0004!c$";
      f[6] = "p\u000bu(";
      f[7] = "?z\nZr\u000e4u\u001b\u0015\u0013\u0000?~\u001fO";
      f[8] = "\u001a&ia";
      f[9] = "\b)]\u0016s\u0007}\tV\u0019bH\u0000\u0011E\u001ek\u0001h";
      f[10] = "L;\u0010c\u001d\u001c9\u001b\u001bl\fSX\u0015\u0010g\b\t,";
      f[11] = void.class;
      g[11] = "java/lang/Void";
      f[12] = "[oi\"";
      f[13] = "\n\tgVnO^N<l>~^P<\u00131\u0010\u0002V?\u0005TB\\F<\u001c)\f\u0019N7l";
      f[14] = "\r\riF'\u001cV\u001f/A[>6[}\u0005a\u001fI\u0000oCf";
      f[15] = "\u0007\u001f;S@!\\\r}T<'<I/\u0010\u0006\"C\u0012=V\u0001";
      f[16] = "'sD_GKs4\u001fe\u0010zsvE\u0000\u0002\u0019-/B\u0017}C-/\u0002\u0000\u0013\u001f+,\u0014e@\u00048tA\u001c\u001e\u0015:+}UL\u001c6?\u0018]\u0017\u0002#M";
      f[17] = "\u001cQF]\u0016<B@D\u0002*,!\u0016S\u0006U OJU\u0005CE\u0018HV\u001bO+DNU\r*";
      f[18] = "\u0002t> \b\u0004V3e\u001a[5S6j&\fS\u0012,jk2\t\u0013';$TH\t'v\u001a";
      f[19] = "\"h\u007f\u0014-\u001eyz9\u0013Q\n\u0019>kWk\u001dfey\u0011l";
      f[20] = "X}c\u000eKR\u0003o%\t7nc+wM\rQ\u001cpe\u000b\n";
      f[21] = "\u000b$E)VvU}B>)u2!\u00101QlPb\u0001=\u0014\u0015";
      f[22] = ")_4\u0001'y}\u0018o;EH}\u0006oDx&!\u0000lR\u001dt\u007f\u0010oK`::\u0018d;";
      f[23] = "\u0003^|E|%]\u0007{R\u0003\b:Z-_o!S\u0007\u007fByF\nT\"\\q#\u0002\u000f<I\u0003";
      f[24] = "\u0019r/DJ\u0007M5t~!6Mw.\u001b\u000fU\u0013.)\fp\u000f\u0013.i\u001b\u001eS\u0015-\u007f~J\b\u001a0/\u0018\u0001M\r2\u0016";
      f[25] = "\u0012O\u000e$!\u0004F\bU\u001eU5F\u0016Ua~[\u001a\u0010Vw\u001b\tD\u0000UnfG\u0001\b^\u001e";
      f[26] = "\u0000\u0012\r\u001a\\wTUV \u0004FT\u0017\fE\u0019%\nN\u000bRf\u007f\nNKE\b#\fM] [,\u0016TJ\u0019\u0003=PW4";
      f[27] = "*f}ZLG%.$\u00016Z\u001a.8V\u0007Lk!p\u000f\\";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, Xn.class.getClassLoader());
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
            var12 = f(541082485671184L, 0L);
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
            var23 = f(541082485671184L, 0L);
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
            var23 = f(541082485671184L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 238 && var8 != 241 && var8 != 231 && var8 != 'T') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'o') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'x') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 238) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 241) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 231) {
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
         throw new RuntimeException("a/Xn" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
