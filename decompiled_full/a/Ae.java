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
import lombok.Generated;

public class Ae extends AU {
   private final bN E;
   private final bN Z;
   private static final long a = odd.VD(MethodHandles.lookup().lookupClass());
   private static final String d;
   private static final long[] i;
   private static final ConcurrentMap q;
   private static final Map s;
   private static final Object[] t = new Object[7];
   private static final String[] v = new String[7];

   public Ae(xr var1) {
      long var2 = a ^ 29326866575294L;
      int[] var10002 = new int[c<"w">(32353, 2859013664908042116L ^ var2)];
      var10002[0] = c<"w">(1580, 3988297751893125074L ^ var2);
      var10002[1] = c<"w">(24656, 6672021184243483060L ^ var2);
      var10002[2] = c<"w">(13137, 4066588050658431658L ^ var2);
      var10002[3] = c<"w">(22960, 4458494416264525910L ^ var2);
      var10002[4] = c<"w">(9377, 8000447307635787101L ^ var2);
      var10002[5] = c<"w">(9949, 6315954083650602794L ^ var2);
      var10002[c<"w">(19219, 7518692846406691558L ^ var2)] = c<"w">(16380, 7261496155873287686L ^ var2);
      var10002[c<"w">(30597, 7487586154249737846L ^ var2)] = c<"w">(9377, 8000447307635787101L ^ var2);
      var10002[c<"w">(20928, 2492325843008614450L ^ var2)] = c<"w">(21223, 568518863640752920L ^ var2);
      var10002[c<"w">(16068, 6524580432293928754L ^ var2)] = c<"w">(22960, 4458494416264525910L ^ var2);
      super(var1, N9.N(var10002));
      int[] var10003 = new int[c<"w">(32353, 2859013664908042116L ^ var2)];
      var10003[0] = c<"w">(18420, 5919741737550276115L ^ var2);
      var10003[1] = c<"w">(16380, 7261496155873287686L ^ var2);
      var10003[2] = c<"w">(16869, 5244526547563831317L ^ var2);
      var10003[3] = c<"w">(9377, 8000447307635787101L ^ var2);
      var10003[4] = c<"w">(31395, 1027056986840357714L ^ var2);
      var10003[5] = c<"w">(16380, 7261496155873287686L ^ var2);
      var10003[c<"w">(19219, 7518692846406691558L ^ var2)] = c<"w">(21223, 568518863640752920L ^ var2);
      var10003[c<"w">(30597, 7487586154249737846L ^ var2)] = c<"w">(22960, 4458494416264525910L ^ var2);
      var10003[c<"w">(20928, 2492325843008614450L ^ var2)] = c<"w">(11095, 7010701647033010863L ^ var2);
      var10003[c<"w">(16068, 6524580432293928754L ^ var2)] = c<"w">(13137, 4066588050658431658L ^ var2);
      this.E = new bN(N9.N(var10003)).N(1.0).j(0.0).B(100.0).F(50.0).P(d);
      var10003 = new int[c<"w">(20928, 2492325843008614450L ^ var2)];
      var10003[0] = c<"w">(9187, 6402967534036451863L ^ var2);
      var10003[1] = c<"w">(1713, 1714559937608034124L ^ var2);
      var10003[2] = c<"w">(16869, 5244526547563831317L ^ var2);
      var10003[3] = c<"w">(22960, 4458494416264525910L ^ var2);
      var10003[4] = c<"w">(9377, 8000447307635787101L ^ var2);
      var10003[5] = c<"w">(23748, 2397732921215352125L ^ var2);
      var10003[c<"w">(19219, 7518692846406691558L ^ var2)] = c<"w">(11095, 7010701647033010863L ^ var2);
      var10003[c<"w">(30597, 7487586154249737846L ^ var2)] = c<"w">(13137, 4066588050658431658L ^ var2);
      this.Z = new bN(N9.N(var10003)).N(1.0).j(0.0).B(100.0).F(50.0).P(d);
      this.P(true);
      this.u(this.E, this.Z);
   }

   public float S() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Ae.a J
      // 03: ldc2_w 85651259796577
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -7209364583033634583
      // 0b: lload 1
      // 0c: invokedynamic Ä (JJ)[La/AY; bsm=a/Ae.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 38
      // 17: invokevirtual a/Ae.F ()Z
      // 1a: ifeq 41
      // 1d: goto 2a
      // 20: ldc2_w -7209148103033268832
      // 23: lload 1
      // 24: invokedynamic Ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ae.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: goto 38
      // 2e: ldc2_w -7209148103033268832
      // 31: lload 1
      // 32: invokedynamic Ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ae.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: getfield a/Ae.E La/bN;
      // 3b: invokevirtual a/bN.O ()F
      // 3e: goto 43
      // 41: ldc 100.0
      // 43: freturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 19): 20 a/Pl
   }

   public float V() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Ae.a J
      // 03: ldc2_w 27707279589593
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 8596076253190777937
      // 0b: lload 1
      // 0c: invokedynamic Ä (JJ)[La/AY; bsm=a/Ae.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 38
      // 17: invokevirtual a/Ae.F ()Z
      // 1a: ifeq 41
      // 1d: goto 2a
      // 20: ldc2_w 8596141523578501400
      // 23: lload 1
      // 24: invokedynamic Ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ae.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: goto 38
      // 2e: ldc2_w 8596141523578501400
      // 31: lload 1
      // 32: invokedynamic Ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ae.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: getfield a/Ae.Z La/bN;
      // 3b: invokevirtual a/bN.O ()F
      // 3e: goto 43
      // 41: ldc 100.0
      // 43: freturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 19): 20 a/Pl
   }

   @Generated
   public bN I() {
      return this.E;
   }

   @Generated
   public bN g() {
      return this.Z;
   }

   static {
      a();
      long var11 = a ^ 140649886983875L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal("ª\u001dÝ:¢ïÒÇ".getBytes("ISO-8859-1"));
      String var22 = c(var15).intern();
      int var10001 = -1;
      d = var22;
      s = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[20];
      int var3 = 0;
      String var4 = "tQ}ÌÑ²´`# â]\fï\u0007\u0016J²Õ>Ä³\u0012Ê:wßà\u0092\u009a?oÇú;¢\röb\u001c&Ñ^D\b)\u0099½ê\u0087ëo1À\u001dc?ÇÖÖ\u0090\u001fçp$\\³åÃ¤Õ;\u0006ID<²À\u001f^\u0019^HøýZnc=\u009628ëÄÝb®Ë\u0016C\u008bòË\u008e !\u0015þÅð\u0007©à\b\u0017\"\u0011\u0010Ê\u0088\"Û\u0013\u00adµÃÓ\u0016\u0004ß):Ç\u0086\u0015s+\u0000(<\u0006\u0081Í%";
      int var5 = "tQ}ÌÑ²´`# â]\fï\u0007\u0016J²Õ>Ä³\u0012Ê:wßà\u0092\u009a?oÇú;¢\röb\u001c&Ñ^D\b)\u0099½ê\u0087ëo1À\u001dc?ÇÖÖ\u0090\u001fçp$\\³åÃ¤Õ;\u0006ID<²À\u001f^\u0019^HøýZnc=\u009628ëÄÝb®Ë\u0016C\u008bòË\u008e !\u0015þÅð\u0007©à\b\u0017\"\u0011\u0010Ê\u0088\"Û\u0013\u00adµÃÓ\u0016\u0004ß):Ç\u0086\u0015s+\u0000(<\u0006\u0081Í%"
         .length();
      byte var2 = 0;

      label29:
      while (true) {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var18 = var6;
         var10001 = var3++;
         long var24 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var27 = -1;

         while (true) {
            long var8 = var24;
            byte[] var10 = var0.doFinal(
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
            long var29 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var27) {
               case 0:
                  var18[var10001] = var29;
                  if (var2 >= var5) {
                     i = var6;
                     q = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var18[var10001] = var29;
                  if (var2 < var5) {
                     continue label29;
                  }

                  var4 = "¯£\u0084È ¹BË\u008e©ô\u008eåx/µ";
                  var5 = "¯£\u0084È ¹BË\u008e©ô\u008eåx/µ".length();
                  var2 = 0;
            }

            byte var21 = var2;
            var2 += 8;
            var7 = var4.substring(var21, var2).getBytes("ISO-8859-1");
            var18 = var6;
            var10001 = var3++;
            var24 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var27 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static String c(byte[] var0) {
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

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31195;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = q.get(var14);
      if (var10000 != null) {
         return (Integer)var10000;
      }

      byte[] var4 = new byte[]{
         (byte)(var1 >>> 56),
         (byte)(var1 >>> 48),
         (byte)(var1 >>> 40),
         (byte)(var1 >>> 32),
         (byte)(var1 >>> 24),
         (byte)(var1 >>> 16),
         (byte)(var1 >>> 8),
         (byte)var1
      };
      long var5 = i[var3];
      byte[] var7 = new byte[]{
         (byte)(var5 >>> 56),
         (byte)(var5 >>> 48),
         (byte)(var5 >>> 40),
         (byte)(var5 >>> 32),
         (byte)(var5 >>> 24),
         (byte)(var5 >>> 16),
         (byte)(var5 >>> 8),
         (byte)var5
      };
      Long var8 = Thread.currentThread().threadId();
      Object[] var9 = (Object[])s.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            s.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/Ae", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = q.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int a(int var0, long var1, int var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = c(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Ae" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (v[var4] != null) {
         return var4;
      }

      Object var5 = t[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 59;
         case 1 -> 2;
         case 2 -> 34;
         case 3 -> 6;
         case 4 -> 14;
         case 5 -> 57;
         case 6 -> 54;
         case 7 -> 47;
         case 8 -> 27;
         case 9 -> 53;
         case 10 -> 58;
         case 11 -> 49;
         case 12 -> 52;
         case 13 -> 46;
         case 14 -> 23;
         case 15 -> 8;
         case 16 -> 12;
         case 17 -> 33;
         case 18 -> 26;
         case 19 -> 42;
         case 20 -> 31;
         case 21 -> 41;
         case 22 -> 28;
         case 23 -> 48;
         case 24 -> 35;
         case 25 -> 11;
         case 26 -> 0;
         case 27 -> 55;
         case 28 -> 13;
         case 29 -> 61;
         case 30 -> 25;
         case 31 -> 38;
         case 32 -> 16;
         case 33 -> 44;
         case 34 -> 3;
         case 35 -> 36;
         case 36 -> 43;
         case 37 -> 32;
         case 38 -> 39;
         case 39 -> 1;
         case 40 -> 5;
         case 41 -> 30;
         case 42 -> 60;
         case 43 -> 51;
         case 44 -> 21;
         case 45 -> 7;
         case 46 -> 20;
         case 47 -> 9;
         case 48 -> 56;
         case 49 -> 29;
         case 50 -> 10;
         case 51 -> 63;
         case 52 -> 40;
         case 53 -> 4;
         case 54 -> 18;
         case 55 -> 17;
         case 56 -> 50;
         case 57 -> 37;
         case 58 -> 45;
         case 59 -> 22;
         case 60 -> 15;
         case 61 -> 19;
         case 62 -> 24;
         default -> 62;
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

      v[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      t[0] = "~E\u0017E";
      t[1] = "!+\u0017|";
      t[2] = "HBk%";
      t[3] = ">\u000f\\\u000ee~^";
      t[4] = "&\u0010&iA[-\u001f7& U&\u00143|";
      t[5] = "\u001d%`1[{_,e$#S$x1sXhK$&+X\u0018";
      t[6] = "B7\nC$&\u00142\u001a>vE\\gYAn+Kl\u000b>m+\u0013v\u0015Pz A\t";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = t[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(v[var4], false, Ae.class.getClassLoader());
            t[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = h(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = t[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = v[var4];
      int var7 = var6.indexOf(8);
      Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = g(var12, var10, var11);
         if (var13 != null) {
            t[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = h(var14[var15], var10, var11);
               if (var13 != null) {
                  t[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = n(302193828019909L, 0L);
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = h(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = t[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = v[var4];
      int var7 = var6.indexOf(8);
      Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = g(var23, var10, var15, var13, var14);
         if (var26 != null) {
            t[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = n(302193828019909L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = h(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  t[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = n(302193828019909L, 0L);
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'T' && var8 != 193 && var8 != 192 && var8 != 207) {
            var11 = p(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)t[m(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 't') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 196) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)t[m(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'T') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 193) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 192) {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Ae" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
