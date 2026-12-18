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

public class uQ extends xC {
   private final AB a;
   private final bN O;
   private final AQ v;
   private static final long b = odd.JB(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map f = new HashMap(13);
   private static final Object[] g = new Object[7];
   private static final String[] h = new String[7];

   public uQ() {
      long var1 = b ^ 28363565518491L;
      super(eu.B(a<"v">(21237, 2391339295769708298L ^ var1), false, zO.Z));
      this.a = new AB(this).U(true).p(true);
      int[] var10004 = new int[a<"v">(25111, 4798888360794453990L ^ var1)];
      var10004[0] = a<"v">(30011, 8661832037125415104L ^ var1);
      var10004[1] = a<"v">(17482, 3070084560861385120L ^ var1);
      var10004[2] = a<"v">(6220, 1654331565025430947L ^ var1);
      var10004[3] = a<"v">(24499, 3742213398199061061L ^ var1);
      var10004[4] = a<"v">(7686, 6767550273408175102L ^ var1);
      var10004[5] = a<"v">(21708, 6746553505476493618L ^ var1);
      var10004[a<"v">(4505, 5761404635552285810L ^ var1)] = a<"v">(5323, 7680425675570315576L ^ var1);
      var10004[a<"v">(25337, 2098483535216998175L ^ var1)] = a<"v">(22963, 6611213856466914395L ^ var1);
      var10004[a<"v">(22867, 7500624756590464163L ^ var1)] = a<"v">(17482, 3070084560861385120L ^ var1);
      var10004[a<"v">(10487, 4692028443739274499L ^ var1)] = a<"v">(24499, 3742213398199061061L ^ var1);
      var10004[a<"v">(8434, 462673032908748059L ^ var1)] = a<"v">(5323, 7680425675570315576L ^ var1);
      var10004[a<"v">(15830, 2930990038284478513L ^ var1)] = a<"v">(11343, 6044147421167925688L ^ var1);
      var10004[a<"v">(27618, 3565715916322831903L ^ var1)] = a<"v">(9894, 7645629956692718431L ^ var1);
      var10004[a<"v">(2894, 3692271836429459104L ^ var1)] = a<"v">(6046, 2703498099916145260L ^ var1);
      this.O = new bN(this, N9.N(var10004)).N(1.0).j(1.0).B(30.0).F(10.0);
      var10004 = new int[a<"v">(27618, 3565715916322831903L ^ var1)];
      var10004[0] = a<"v">(29459, 9014310046022723326L ^ var1);
      var10004[1] = a<"v">(7463, 4186664606158686427L ^ var1);
      var10004[2] = a<"v">(23469, 3249467332676800087L ^ var1);
      var10004[3] = a<"v">(9894, 7645629956692718431L ^ var1);
      var10004[4] = a<"v">(24499, 3742213398199061061L ^ var1);
      var10004[5] = a<"v">(17482, 3070084560861385120L ^ var1);
      var10004[a<"v">(4505, 5761404635552285810L ^ var1)] = a<"v">(5323, 7680425675570315576L ^ var1);
      var10004[a<"v">(25337, 2098483535216998175L ^ var1)] = a<"v">(15072, 2898981610829197077L ^ var1);
      var10004[a<"v">(22867, 7500624756590464163L ^ var1)] = a<"v">(6220, 1654331565025430947L ^ var1);
      var10004[a<"v">(10487, 4692028443739274499L ^ var1)] = a<"v">(24155, 8177768168837761975L ^ var1);
      var10004[a<"v">(8434, 462673032908748059L ^ var1)] = a<"v">(24155, 8177768168837761975L ^ var1);
      var10004[a<"v">(15830, 2930990038284478513L ^ var1)] = a<"v">(21708, 6746553505476493618L ^ var1);
      this.v = new AQ(this, N9.N(var10004)).A(false);
      this.a.H().O();
   }

   @EventHandler
   public void s(YQ param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/uQ.b J
      // 03: ldc2_w 62794282512296
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -3893739584284713474
      // 0b: lload 2
      // 0c: invokedynamic H (JJ)[Ljava/lang/String; bsm=a/uQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: invokestatic a/ia.N ()La/ia;
      // 16: invokeinterface a/ia.z ()La/CEv; 1
      // 1b: invokeinterface a/CEv.B ()Z 1
      // 20: ifeq 2e
      // 23: return
      // 24: ldc2_w -3893785568518354510
      // 27: lload 2
      // 28: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/uQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: athrow
      // 2e: aload 1
      // 2f: invokevirtual a/YQ.A ()La/SI;
      // 32: astore 6
      // 34: aload 6
      // 36: aload 4
      // 38: ifnonnull 5d
      // 3b: instanceof a/CEs
      // 3e: ifeq 67
      // 41: goto 4e
      // 44: ldc2_w -3893785568518354510
      // 47: lload 2
      // 48: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/uQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: aload 6
      // 50: goto 5d
      // 53: ldc2_w -3893785568518354510
      // 56: lload 2
      // 57: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/uQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: checkcast a/CEs
      // 60: astore 5
      // 62: aload 4
      // 64: ifnull 72
      // 67: return
      // 68: ldc2_w -3893785568518354510
      // 6b: lload 2
      // 6c: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/uQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: athrow
      // 72: invokestatic a/cB.M ()La/J;
      // 75: aload 5
      // 77: invokevirtual a/J.j (La/SI;)La/O3;
      // 7a: astore 6
      // 7c: aload 6
      // 7e: ifnull 9a
      // 81: aload 0
      // 82: getfield a/uQ.a La/AB;
      // 85: aload 6
      // 87: invokevirtual a/AB.f (La/O3;)Z
      // 8a: ifne a5
      // 8d: goto 9a
      // 90: ldc2_w -3893785568518354510
      // 93: lload 2
      // 94: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/uQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: athrow
      // 9a: return
      // 9b: ldc2_w -3893785568518354510
      // 9e: lload 2
      // 9f: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/uQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: athrow
      // a5: aload 1
      // a6: aload 0
      // a7: getfield a/uQ.O La/bN;
      // aa: invokevirtual a/bN.c ()I
      // ad: aload 0
      // ae: getfield a/uQ.v La/AQ;
      // b1: invokevirtual a/AQ.f ()Ljava/lang/Object;
      // b4: checkcast java/lang/Boolean
      // b7: invokevirtual java/lang/Boolean.booleanValue ()Z
      // ba: invokevirtual a/YQ.J (IZ)V
      // bd: return
      // try (8 -> 13): 13 a/Pl
      // try (20 -> 25): 26 a/Pl
      // try (23 -> 31): 32 a/Pl
      // try (38 -> 41): 41 a/Pl
      // try (49 -> 56): 57 a/Pl
      // try (51 -> 62): 62 a/Pl
   }

   static {
      a();
      long var0 = b ^ 104658561389539L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[26];
      int var5 = 0;
      String var6 = "Ô4ç¬ûé\u0011\u0017é\u0081ös\u0010 \u0001·!¥M~ñÆ¡\u0088\u0095øÏÒ\u0091óAÙbiî¨\u008bv\u001d\u0093a'\u0010 \u0088q×]¡\rK6\fun>ïU¾6w\u0081Q\u008d©ý¬.\u0092á\u008b\u0011\u0083\u001b\u001b\u001að\u0018Ù}e\u008fÌ\u0081Ú/óivÿf4Üv\u0002\u0089\u0003\u00066}è\u001e\u0010\u0010)Ú9ùÑG\u0002\u000e'\u0003Û\u001dªG/$%\u008a2³\u0090¡|Æe\u0016\u009f-@²_,Fo\u0005jà\u0018£\u0095;~\u009f0\u0000d\u001a\u0080µíE|Q\u0084pMÈ\u0088\n \u008b\u0080@ù\\ØÕ\u0019\u0005êúûôóYçÇû²Ó\u0002¯\u0007W®ÿó*";
      int var7 = "Ô4ç¬ûé\u0011\u0017é\u0081ös\u0010 \u0001·!¥M~ñÆ¡\u0088\u0095øÏÒ\u0091óAÙbiî¨\u008bv\u001d\u0093a'\u0010 \u0088q×]¡\rK6\fun>ïU¾6w\u0081Q\u008d©ý¬.\u0092á\u008b\u0011\u0083\u001b\u001b\u001að\u0018Ù}e\u008fÌ\u0081Ú/óivÿf4Üv\u0002\u0089\u0003\u00066}è\u001e\u0010\u0010)Ú9ùÑG\u0002\u000e'\u0003Û\u001dªG/$%\u008a2³\u0090¡|Æe\u0016\u009f-@²_,Fo\u0005jà\u0018£\u0095;~\u009f0\u0000d\u001a\u0080µíE|Q\u0084pMÈ\u0088\n \u008b\u0080@ù\\ØÕ\u0019\u0005êúûôóYçÇû²Ó\u0002¯\u0007W®ÿó*"
         .length();
      byte var4 = 0;

      label23:
      while (true) {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         long[] var14 = var8;
         var10001 = var5++;
         long var17 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var10 = var17;
            byte[] var12 = var2.doFinal(
               new byte[]{
                  (byte)(var10 >>> 56),
                  (byte)(var10 >>> 48),
                  (byte)(var10 >>> 40),
                  (byte)(var10 >>> 32),
                  (byte)(var10 >>> 24),
                  (byte)(var10 >>> 16),
                  (byte)(var10 >>> 8),
                  (byte)var10
               }
            );
            long var21 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var4 >= var7) {
                     c = var8;
                     d = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "oRÈö¾³\u0016^\u0088á\u001dA\u00000ó²";
                  var7 = "oRÈö¾³\u0016^\u0088á\u001dA\u00000ó²".length();
                  var4 = 0;
            }

            byte var16 = var4;
            var4 += 8;
            var9 = var6.substring(var16, var4).getBytes("ISO-8859-1");
            var14 = var8;
            var10001 = var5++;
            var17 = (var9[0] & 255L) << 56
               | (var9[1] & 255L) << 48
               | (var9[2] & 255L) << 40
               | (var9[3] & 255L) << 32
               | (var9[4] & 255L) << 24
               | (var9[5] & 255L) << 16
               | (var9[6] & 255L) << 8
               | var9[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 15674;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = d.get(var14);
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
      long var5 = c[var3];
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
      Object[] var9 = (Object[])f.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            f.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/uQ", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = d.putIfAbsent(var14, var17);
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

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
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
         throw new RuntimeException("a/uQ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      }

      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 28;
         case 1 -> 34;
         case 2 -> 39;
         case 3 -> 11;
         case 4 -> 35;
         case 5 -> 27;
         case 6 -> 57;
         case 7 -> 46;
         case 8 -> 54;
         case 9 -> 5;
         case 10 -> 43;
         case 11 -> 20;
         case 12 -> 22;
         case 13 -> 62;
         case 14 -> 45;
         case 15 -> 24;
         case 16 -> 36;
         case 17 -> 38;
         case 18 -> 41;
         case 19 -> 2;
         case 20 -> 19;
         case 21 -> 15;
         case 22 -> 17;
         case 23 -> 10;
         case 24 -> 33;
         case 25 -> 32;
         case 26 -> 3;
         case 27 -> 50;
         case 28 -> 14;
         case 29 -> 9;
         case 30 -> 51;
         case 31 -> 48;
         case 32 -> 61;
         case 33 -> 53;
         case 34 -> 55;
         case 35 -> 37;
         case 36 -> 7;
         case 37 -> 31;
         case 38 -> 40;
         case 39 -> 25;
         case 40 -> 0;
         case 41 -> 4;
         case 42 -> 59;
         case 43 -> 6;
         case 44 -> 44;
         case 45 -> 26;
         case 46 -> 16;
         case 47 -> 56;
         case 48 -> 13;
         case 49 -> 18;
         case 50 -> 8;
         case 51 -> 42;
         case 52 -> 30;
         case 53 -> 12;
         case 54 -> 58;
         case 55 -> 1;
         case 56 -> 63;
         case 57 -> 60;
         case 58 -> 23;
         case 59 -> 21;
         case 60 -> 52;
         case 61 -> 47;
         case 62 -> 49;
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

      h[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      g[0] = "D\u0003\u001dV";
      g[1] = "SV=\u001d";
      g[2] = "g\u000e^C";
      g[3] = "v( !:K\u0003\b+.+\u0004~\u00108)\"M\u0016";
      g[4] = "UQ.>QV^^?q0XUU;+";
      g[5] = "\b&Q\u001e{c\u0012'Ja,\u001aSwX\u000b(`\u0013r\u000b\u0019E#U\"X\f?cPqJa";
      g[6] = "z\u0017\u0007\u0000\u0012j+\u0012BW*h@\u0017\u000f\u001bCp:IX\bE\u000b";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, uQ.class.getClassLoader());
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            g[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  g[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(342974123171576L, 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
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
            g[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(342974123171576L, 0L);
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
                  g[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(342974123171576L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 208 && var8 != 'P' && var8 != 223 && var8 != 203) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'R') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'H') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 208) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'P') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 223) {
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
         throw new RuntimeException("a/uQ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
