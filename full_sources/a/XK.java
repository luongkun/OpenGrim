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

public class XK extends PC<b1> {
   public static final XK R;
   private static final long a = odd.BJ(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[28];
   private static final String[] g = new String[28];

   private XK(long var1) {
      var1 = a ^ var1;
      super(
         new ma(
            a<"b">(15436, 6433689610899685807L ^ var1),
            List.of(
               new CNr(a<"b">(26076, 5176636415249209394L ^ var1), new lR(b<"ë">(8168725312480876361L, var1), null, false), true),
               new CNr(a<"b">(3161, 3786421530396438962L ^ var1), new lR(b<"ë">(8168725312480876361L, var1), null, false), true),
               new CNr(
                  a<"b">(27842, 4863566329890459942L ^ var1),
                  new lR(b<"ë">(8168620027238972878L, var1), a<"b">(1416, 7216188865107507305L ^ var1), false),
                  false
               ),
               new CNr(a<"b">(29024, 388660402534501514L ^ var1), new lR(b<"ë">(8168725312480876361L, var1), null, false), true),
               new CNr(
                  a<"b">(30982, 3389656911476049135L ^ var1), new lR(b<"ë">(8169469101240609705L, var1), a<"b">(22128, 147592176219646869L ^ var1), true), true
               ),
               new CNr(a<"b">(4114, 4147463976145333744L ^ var1), new lR(b<"ë">(8167989353917528030L, var1), null, false), true)
            ),
            List.of(
               new Fn(a<"b">(16573, 778051638283304273L ^ var1), List.of()),
               new Fn(a<"b">(11159, 3920231114713798263L ^ var1), List.of()),
               new Fn(a<"b">(25041, 8724976042483047478L ^ var1), List.of()),
               new Fn(a<"b">(12177, 1082161620786975358L ^ var1), List.of()),
               new Fn(a<"b">(8148, 7140202034110702137L ^ var1), List.of())
            ),
            List.of(new eg(a<"b">(6101, 7961485565402622525L ^ var1), a<"b">(15093, 3439394883118237459L ^ var1)))
         ),
         b1.class
      );
   }

   @Override
   public List<_A<?>> s() {
      long var1 = a ^ 68280411421634L;
      return List.of(b<"ë">(8394289132720147503L, var1), b<"ë">(8393808230521614662L, var1));
   }

   public HQ D(b1 var1, int var2) {
      long var3 = a ^ 14033899168221L;

      try {
         switch (var2) {
            case 0:
               return var1.u;
            case 1:
               return var1.r;
            case 2:
               return var1.C;
            case 3:
               return var1.g;
            case 4:
               return var1.U;
            case 5:
               return var1.f;
            default:
               throw b<"ß">(this, var2, -5881380833896066363L, var3);
         }
      } catch (Pl var5) {
         throw b<"æ">(var5, -5881284736399464526L, var3);
      }
   }

   public void x(b1 param1, int param2, DA param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/XK.a J
      // 03: ldc2_w 139216745912024
      // 06: lxor
      // 07: lstore 4
      // 09: lload 4
      // 0b: dup2
      // 0c: ldc2_w 78350037666514
      // 0f: lxor
      // 10: lstore 6
      // 12: dup2
      // 13: ldc2_w 27439876635175
      // 16: lxor
      // 17: lstore 8
      // 19: pop2
      // 1a: ldc2_w 6440612186598376711
      // 1d: lload 4
      // 1f: invokedynamic æ (JJ)Z bsm=a/XK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: istore 10
      // 26: iload 2
      // 27: tableswitch 186 0 4 33 56 83 110 148
      // 48: aload 1
      // 49: invokevirtual a/b1.y ()V
      // 4c: iload 10
      // 4e: ifeq f9
      // 51: goto 5f
      // 54: ldc2_w 6441283190287454391
      // 57: lload 4
      // 59: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/XK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: aload 1
      // 60: bipush 0
      // 61: anewarray 199
      // 64: invokevirtual a/b1.A ([Ljava/lang/Object;)V
      // 67: iload 10
      // 69: ifeq f9
      // 6c: goto 7a
      // 6f: ldc2_w 6441283190287454391
      // 72: lload 4
      // 74: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/XK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: athrow
      // 7a: aload 1
      // 7b: bipush 0
      // 7c: anewarray 199
      // 7f: invokevirtual a/b1.a ([Ljava/lang/Object;)V
      // 82: iload 10
      // 84: ifeq f9
      // 87: goto 95
      // 8a: ldc2_w 6441283190287454391
      // 8d: lload 4
      // 8f: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/XK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: athrow
      // 95: aload 1
      // 96: lload 6
      // 98: bipush 1
      // 99: anewarray 199
      // 9c: dup_x2
      // 9d: dup_x2
      // 9e: pop
      // 9f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a2: bipush 0
      // a3: swap
      // a4: aastore
      // a5: invokevirtual a/b1.n ([Ljava/lang/Object;)V
      // a8: iload 10
      // aa: ifeq f9
      // ad: goto bb
      // b0: ldc2_w 6441283190287454391
      // b3: lload 4
      // b5: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/XK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ba: athrow
      // bb: aload 1
      // bc: lload 8
      // be: bipush 1
      // bf: anewarray 199
      // c2: dup_x2
      // c3: dup_x2
      // c4: pop
      // c5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c8: bipush 0
      // c9: swap
      // ca: aastore
      // cb: invokevirtual a/b1.J ([Ljava/lang/Object;)V
      // ce: iload 10
      // d0: ifeq f9
      // d3: goto e1
      // d6: ldc2_w 6441283190287454391
      // d9: lload 4
      // db: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/XK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e0: athrow
      // e1: aload 0
      // e2: iload 2
      // e3: ldc2_w 6442205822099320552
      // e6: lload 4
      // e8: invokedynamic ß (Ljava/lang/Object;IJJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/XK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ed: athrow
      // ee: ldc2_w 6441283190287454391
      // f1: lload 4
      // f3: invokedynamic æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/XK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f8: athrow
      // f9: return
      // try (18 -> 24): 25 a/Pl
      // try (20 -> 35): 36 a/Pl
      // try (29 -> 46): 47 a/Pl
      // try (40 -> 65): 66 a/Pl
      // try (51 -> 84): 85 a/Pl
      // try (70 -> 95): 95 a/Pl
   }

   public Object c(b1 var1, int var2) {
      long var3 = a ^ 34741003355048L;

      try {
         switch (var2) {
            case 0:
               return var1.b;
         }
      } catch (Pl var5) {
         throw b<"æ">(var5, -8352934954866145849L, var3);
      }

      throw b<"ß">(this, var2, -8352294986325933962L, var3);
   }

   static {
      long var9 = a ^ 137870332243170L;
      long var11 = var9 ^ 110671269977531L;
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[16];
      int var5 = 0;
      String var4 = "\u0017|>å ÛfÇÒ\"§t\u0019g\u0099A/¦Þ¢\\`\u008eÝ\u0010Ô)\u009dfBn¶\r\u0089\u001a,Þö7\u009cM c:Ðí¬}\blø!;à»æÛ\u008a\u001bçØÈ>¢*v\u0088Æ\u001dÚ\u009fÂ¤í\u0010\u008b\u0004ÀÇ®à\u000eä]ãQ\u0012És,\u0099\u0010\u0098T`ßIÃ\u009cEá\u0010\t\u0099/Îng\u0010\u0097\u0015#÷elÓ4I:ºîvÐ\nå\u0010\u009b»}r\u001d\u001e\u0003û¹ì\b\u001eÃÁ{À\u0018aÍÛÖv?d\u0095\b\rp\u0015ýØMóV\u0011+[¿wD\\\u0010Û¥f=^?·ÚiC\u0001;jÙf\u009f\u0010uÖ\u0011\u0089Q¥\u008a\u001e£Ü\u009aú\u009dhãÑ\u0018\u009b§'[)cóT7aî÷vÚ\bÀ\u009bf¾E+q\u001b\u0082\u0010\u0017¦pÇxÇÛ\u0014\u0004F\u0091\u0087Îk*è 5\u0017\u009dê\u008bÚ\\e_\u00ad´0F¸f\u0012è\"Å?\u0095Ý\u0095{\u0018\u0094*×äåï\u0087\u0010U\u009bfP\u008b\u007fôù\u0085É>|\u0005ª% ";
      int var6 = "\u0017|>å ÛfÇÒ\"§t\u0019g\u0099A/¦Þ¢\\`\u008eÝ\u0010Ô)\u009dfBn¶\r\u0089\u001a,Þö7\u009cM c:Ðí¬}\blø!;à»æÛ\u008a\u001bçØÈ>¢*v\u0088Æ\u001dÚ\u009fÂ¤í\u0010\u008b\u0004ÀÇ®à\u000eä]ãQ\u0012És,\u0099\u0010\u0098T`ßIÃ\u009cEá\u0010\t\u0099/Îng\u0010\u0097\u0015#÷elÓ4I:ºîvÐ\nå\u0010\u009b»}r\u001d\u001e\u0003û¹ì\b\u001eÃÁ{À\u0018aÍÛÖv?d\u0095\b\rp\u0015ýØMóV\u0011+[¿wD\\\u0010Û¥f=^?·ÚiC\u0001;jÙf\u009f\u0010uÖ\u0011\u0089Q¥\u008a\u001e£Ü\u009aú\u009dhãÑ\u0018\u009b§'[)cóT7aî÷vÚ\bÀ\u009bf¾E+q\u001b\u0082\u0010\u0017¦pÇxÇÛ\u0014\u0004F\u0091\u0087Îk*è 5\u0017\u009dê\u008bÚ\\e_\u00ad´0F¸f\u0012è\"Å?\u0095Ý\u0095{\u0018\u0094*×äåï\u0087\u0010U\u009bfP\u008b\u007fôù\u0085É>|\u0005ª% "
         .length();
      char var3 = 24;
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
                     R = new XK(var11);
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

                  var4 = ">»ø]Ò\u0011âH\u000bö\u0091\u0018ïÃ(õm\u0084\u009eç`Xrx\u0010\u009d¾èÀ¸1.\u0092eÅ\u001a1\u0000\u0089ó\u001f";
                  var6 = ">»ø]Ò\u0011âH\u000bö\u0091\u0018ïÃ(õm\u0084\u009eç`Xrx\u0010\u009d¾èÀ¸1.\u0092eÅ\u001a1\u0000\u0089ó\u001f".length();
                  var3 = 24;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 19640;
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
         throw new RuntimeException("a/XK", var11);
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
         throw new RuntimeException("a/XK" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 17;
         case 1 -> 29;
         case 2 -> 58;
         case 3 -> 10;
         case 4 -> 53;
         case 5 -> 54;
         case 6 -> 28;
         case 7 -> 57;
         case 8 -> 32;
         case 9 -> 47;
         case 10 -> 21;
         case 11 -> 36;
         case 12 -> 9;
         case 13 -> 38;
         case 14 -> 56;
         case 15 -> 34;
         case 16 -> 52;
         case 17 -> 22;
         case 18 -> 25;
         case 19 -> 63;
         case 20 -> 24;
         case 21 -> 49;
         case 22 -> 59;
         case 23 -> 20;
         case 24 -> 8;
         case 25 -> 19;
         case 26 -> 16;
         case 27 -> 4;
         case 28 -> 40;
         case 29 -> 35;
         case 30 -> 44;
         case 31 -> 50;
         case 32 -> 51;
         case 33 -> 1;
         case 34 -> 61;
         case 35 -> 27;
         case 36 -> 14;
         case 37 -> 48;
         case 38 -> 55;
         case 39 -> 18;
         case 40 -> 30;
         case 41 -> 5;
         case 42 -> 45;
         case 43 -> 0;
         case 44 -> 43;
         case 45 -> 7;
         case 46 -> 46;
         case 47 -> 13;
         case 48 -> 41;
         case 49 -> 31;
         case 50 -> 3;
         case 51 -> 26;
         case 52 -> 42;
         case 53 -> 12;
         case 54 -> 23;
         case 55 -> 37;
         case 56 -> 62;
         case 57 -> 60;
         case 58 -> 39;
         case 59 -> 33;
         case 60 -> 11;
         case 61 -> 15;
         case 62 -> 2;
         default -> 6;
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
      f[0] = "8%*$";
      f[1] = "A\u0006i^U";
      f[2] = boolean.class;
      g[2] = "java/lang/Boolean";
      f[3] = "\u0015!t\u001e";
      f[4] = int.class;
      g[4] = "java/lang/Integer";
      f[5] = "\u0007\u0006@\u00054u\f\tQJSw\t\u0002N+om\"\u0001t\u000bow\t\u0014s\u001cy|\u001d\u0013_\u000bt";
      f[6] = "\u0002t\u007f{";
      f[7] = "r&,]";
      f[8] = "Un\fB";
      f[9] = "\u0019i\\\f";
      f[10] = "%}\f1";
      f[11] = "ro{U";
      f[12] = void.class;
      g[12] = "java/lang/Void";
      f[13] = "XlE:_UScTu>[XhP/";
      f[14] = "\"1A<\u0017F>g\\S.}\"1A<\u0017F>g\\";
      f[15] = "j\u007ff<CF+\u007f>+rVS~~{HD4~:zH/";
      f[16] = "wb/(F]k42G[fwb/(F]k42";
      f[17] = "TPFTDO\u001eD@\b*=n\u0004MXF\u0001\u0012\u0005C\\JqU\u0007\u001f\u000e\u0010\u001cTWD]*OQKEMNJ\u0004Y\u001a1";
      f[18] = "g\u0016\u0017/=\u0011-\u0002\u0011sSw]DLvl\u00150E\u001c-?/f\u0006\u0011{iN3D\b-S";
      f[19] = "j7~\u007fd\f8lyb\u000foT8v)`Xkj-.}";
      f[20] = "*-Ka_b`9M=1\u0012\u0010\u007f\u00108\u000ef}~@c]\\+=M5\u000b=~\u007fTc1";
      f[21] = "\u00059\u001aH~@O-\u001c\u0014\u0010\u0015?m\u0011D|\u000eCl\u001f@p~\u0004nC\u0012*\u0013\u0005>\u0018A\u0010OS?C\u0014wNQ3F-";
      f[22] = "\u0014\u0012^\r\ft^\u0006XQb:.FU\u0001\u000e:RG[\u0005\u0002J\u0015E\u0007WX'\u0014\u0015\\\u0004bz\u001e\u0014F\u0005X(\u0016\u0005JhR;\u001e@RP\u000e:A\u0007;";
      f[23] = "bE0t\u0018A~\u0013-\u001b\u0017zbE0t\u0018A~\u0013-";
      f[24] = "\ns!K%Z@g'\u0017K\u000e0!z\u0012t^] *I'd\u000bc'\u001fq\u0005^!>IK";
      f[25] = " S!H2 jG'\u0014\\w\u001a\u0006(Dl&~T!\u001db\u001e&V-\u001ddzt_t\u0013\\";
      f[26] = "E$VX\u0018%DjCJg=z+\u000f\\\n!\u0001*AI\u0018";
      f[27] = "\u001cq%sgu\u0000'8\u001cIN\u001cq%sgu\u0000'8";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, XK.class.getClassLoader());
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
            var12 = f(951976673737921L, 0L);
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
            var23 = f(951976673737921L, 0L);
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
            var23 = f(951976673737921L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 170 && var8 != 246 && var8 != 235 && var8 != 'X') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 223) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 230) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 170) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 246) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 235) {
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
         throw new RuntimeException("a/XK" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
