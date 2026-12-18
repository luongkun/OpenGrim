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

public class im {
   public static final int f;
   public static final int I;
   public static final int R;
   static final float t = 96.0F;
   private float g;
   private float F;
   private int d;
   private String Y;
   private String p;
   private String W;
   private String i;
   private int G;
   private boolean h;
   private boolean c;
   private static AY[] U;
   private static final long a = odd.kH(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final long[] e;
   private static final ConcurrentMap j;
   private static final Map k;
   private static final Object[] l = new Object[12];
   private static final String[] m = new String[12];

   public im() {
      long var1 = a ^ 27608840400842L;
      super();
      this.Y = b;
      this.p = "";
      this.W = "";
      this.i = "";
      this.G = a<"a">(4741, 5302752943599076387L ^ var1);
      this.h = (boolean)a<"a">(2277, 312922145137843780L ^ var1);
   }

   public float z() {
      return this.g;
   }

   public float o() {
      return this.F;
   }

   public int I() {
      return this.d;
   }

   public String W() {
      return this.Y;
   }

   public String I() {
      return this.p;
   }

   public String F() {
      return this.W;
   }

   public String f() {
      return this.i;
   }

   public void C(int param1, String param2, String param3, double param4, double param6, double param8) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/im.a J
      // 003: ldc2_w 127176834710459
      // 006: lxor
      // 007: lstore 10
      // 009: dload 4
      // 00b: dload 4
      // 00d: dmul
      // 00e: dload 6
      // 010: dload 6
      // 012: dmul
      // 013: dadd
      // 014: invokestatic java/lang/Math.sqrt (D)D
      // 017: dstore 13
      // 019: ldc2_w 5961665468209835607
      // 01c: lload 10
      // 01e: invokedynamic Â (JJ)[La/AY; bsm=a/im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: dload 13
      // 025: dload 8
      // 027: dmul
      // 028: dstore 15
      // 02a: astore 12
      // 02c: dload 15
      // 02e: aload 12
      // 030: ifnonnull 05c
      // 033: ldc2_w 96.0
      // 036: dcmpl
      // 037: ifle 05f
      // 03a: goto 048
      // 03d: ldc2_w 5961719120737922215
      // 040: lload 10
      // 042: invokedynamic Â (Ljava/lang/Object;JJ)La/Pl; bsm=a/im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: athrow
      // 048: ldc2_w 96.0
      // 04b: dload 15
      // 04d: ddiv
      // 04e: goto 05c
      // 051: ldc2_w 5961719120737922215
      // 054: lload 10
      // 056: invokedynamic Â (Ljava/lang/Object;JJ)La/Pl; bsm=a/im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: athrow
      // 05c: goto 060
      // 05f: dconst_1
      // 060: dstore 17
      // 062: aload 12
      // 064: ldc 120.0
      // 066: fstore 19
      // 068: fload 19
      // 06a: f2d
      // 06b: dload 4
      // 06d: dload 8
      // 06f: dmul
      // 070: dload 17
      // 072: dmul
      // 073: dadd
      // 074: d2f
      // 075: ldc 48.0
      // 077: fsub
      // 078: fstore 20
      // 07a: fload 19
      // 07c: f2d
      // 07d: dload 6
      // 07f: dload 8
      // 081: dmul
      // 082: dload 17
      // 084: dmul
      // 085: dadd
      // 086: d2f
      // 087: ldc 23.0
      // 089: fsub
      // 08a: fstore 21
      // 08c: dload 13
      // 08e: invokestatic java/lang/Math.round (D)J
      // 091: l2i
      // 092: istore 22
      // 094: ifnonnull 1c1
      // 097: fload 20
      // 099: aload 0
      // 09a: getfield a/im.g F
      // 09d: fcmpl
      // 09e: ifne 185
      // 0a1: goto 0af
      // 0a4: ldc2_w 5961719120737922215
      // 0a7: lload 10
      // 0a9: invokedynamic Â (Ljava/lang/Object;JJ)La/Pl; bsm=a/im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: athrow
      // 0af: fload 21
      // 0b1: aload 0
      // 0b2: getfield a/im.F F
      // 0b5: fcmpl
      // 0b6: aload 12
      // 0b8: ifnonnull 1c3
      // 0bb: goto 0c9
      // 0be: ldc2_w 5961719120737922215
      // 0c1: lload 10
      // 0c3: invokedynamic Â (Ljava/lang/Object;JJ)La/Pl; bsm=a/im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: athrow
      // 0c9: ifne 185
      // 0cc: goto 0da
      // 0cf: ldc2_w 5961719120737922215
      // 0d2: lload 10
      // 0d4: invokedynamic Â (Ljava/lang/Object;JJ)La/Pl; bsm=a/im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: athrow
      // 0da: iload 1
      // 0db: aload 12
      // 0dd: ifnonnull 1c3
      // 0e0: goto 0ee
      // 0e3: ldc2_w 5961719120737922215
      // 0e6: lload 10
      // 0e8: invokedynamic Â (Ljava/lang/Object;JJ)La/Pl; bsm=a/im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: athrow
      // 0ee: aload 0
      // 0ef: getfield a/im.d I
      // 0f2: if_icmpne 185
      // 0f5: goto 103
      // 0f8: ldc2_w 5961719120737922215
      // 0fb: lload 10
      // 0fd: invokedynamic Â (Ljava/lang/Object;JJ)La/Pl; bsm=a/im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: athrow
      // 103: aload 2
      // 104: aload 0
      // 105: getfield a/im.Y Ljava/lang/String;
      // 108: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 10b: aload 12
      // 10d: ifnonnull 1c3
      // 110: goto 11e
      // 113: ldc2_w 5961719120737922215
      // 116: lload 10
      // 118: invokedynamic Â (Ljava/lang/Object;JJ)La/Pl; bsm=a/im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: athrow
      // 11e: ifeq 185
      // 121: goto 12f
      // 124: ldc2_w 5961719120737922215
      // 127: lload 10
      // 129: invokedynamic Â (Ljava/lang/Object;JJ)La/Pl; bsm=a/im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: athrow
      // 12f: aload 3
      // 130: aload 0
      // 131: getfield a/im.W Ljava/lang/String;
      // 134: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 137: aload 12
      // 139: ifnonnull 1c3
      // 13c: goto 14a
      // 13f: ldc2_w 5961719120737922215
      // 142: lload 10
      // 144: invokedynamic Â (Ljava/lang/Object;JJ)La/Pl; bsm=a/im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: athrow
      // 14a: ifeq 185
      // 14d: goto 15b
      // 150: ldc2_w 5961719120737922215
      // 153: lload 10
      // 155: invokedynamic Â (Ljava/lang/Object;JJ)La/Pl; bsm=a/im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: athrow
      // 15b: iload 22
      // 15d: aload 0
      // 15e: aload 12
      // 160: ifnonnull 1c4
      // 163: goto 171
      // 166: ldc2_w 5961719120737922215
      // 169: lload 10
      // 16b: invokedynamic Â (Ljava/lang/Object;JJ)La/Pl; bsm=a/im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: athrow
      // 171: getfield a/im.G I
      // 174: if_icmpeq 1fb
      // 177: goto 185
      // 17a: ldc2_w 5961719120737922215
      // 17d: lload 10
      // 17f: invokedynamic Â (Ljava/lang/Object;JJ)La/Pl; bsm=a/im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: athrow
      // 185: aload 0
      // 186: fload 20
      // 188: putfield a/im.g F
      // 18b: aload 0
      // 18c: aload 12
      // 18e: ifnonnull 1ea
      // 191: goto 19f
      // 194: ldc2_w 5961719120737922215
      // 197: lload 10
      // 199: invokedynamic Â (Ljava/lang/Object;JJ)La/Pl; bsm=a/im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: athrow
      // 19f: fload 21
      // 1a1: putfield a/im.F F
      // 1a4: aload 0
      // 1a5: iload 1
      // 1a6: putfield a/im.d I
      // 1a9: aload 0
      // 1aa: aload 2
      // 1ab: putfield a/im.Y Ljava/lang/String;
      // 1ae: aload 0
      // 1af: aload 3
      // 1b0: putfield a/im.W Ljava/lang/String;
      // 1b3: goto 1c1
      // 1b6: ldc2_w 5961719120737922215
      // 1b9: lload 10
      // 1bb: invokedynamic Â (Ljava/lang/Object;JJ)La/Pl; bsm=a/im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: athrow
      // 1c1: iload 22
      // 1c3: aload 0
      // 1c4: getfield a/im.G I
      // 1c7: if_icmpeq 1e9
      // 1ca: aload 0
      // 1cb: iload 22
      // 1cd: putfield a/im.G I
      // 1d0: aload 0
      // 1d1: iload 22
      // 1d3: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001m" ]
      // 1d8: putfield a/im.i Ljava/lang/String;
      // 1db: goto 1e9
      // 1de: ldc2_w 5961719120737922215
      // 1e1: lload 10
      // 1e3: invokedynamic Â (Ljava/lang/Object;JJ)La/Pl; bsm=a/im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: athrow
      // 1e9: aload 0
      // 1ea: sipush 2277
      // 1ed: ldc2_w 312951516188822069
      // 1f0: lload 10
      // 1f2: lxor
      // 1f3: invokedynamic a (IJ)I bsm=a/im.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: putfield a/im.h Z
      // 1fb: ldc2_w 5961805726632626924
      // 1fe: lload 10
      // 200: invokedynamic Â (JJ)Z bsm=a/im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 205: ifeq 224
      // 208: bipush 5
      // 209: anewarray 149
      // 20c: ldc2_w 5961908041467952247
      // 20f: lload 10
      // 211: invokedynamic Â (Ljava/lang/Object;JJ)V bsm=a/im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 216: goto 224
      // 219: ldc2_w 5961719120737922215
      // 21c: lload 10
      // 21e: invokedynamic Â (Ljava/lang/Object;JJ)La/Pl; bsm=a/im.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: athrow
      // 224: return
      // try (21 -> 27): 28 a/Pl
      // try (24 -> 35): 36 a/Pl
      // try (74 -> 80): 81 a/Pl
      // try (75 -> 91): 92 a/Pl
      // try (85 -> 97): 98 a/Pl
      // try (96 -> 105): 106 a/Pl
      // try (102 -> 113): 114 a/Pl
      // try (110 -> 124): 125 a/Pl
      // try (118 -> 130): 131 a/Pl
      // try (129 -> 141): 142 a/Pl
      // try (135 -> 147): 148 a/Pl
      // try (146 -> 156): 157 a/Pl
      // try (152 -> 163): 164 a/Pl
      // try (161 -> 174): 175 a/Pl
      // try (168 -> 190): 191 a/Pl
      // try (197 -> 206): 207 a/Pl
      // try (218 -> 227): 228 a/Pl
   }

   public void G(String var1) {
      long var2 = a ^ 81924566879534L;

      try {
         if (!var1.equals(this.p)) {
            this.p = var1;
            this.h = (boolean)a<"a">(2277, 312976632663096480L ^ var2);
         }
      } catch (Pl var4) {
         throw b<"Â">(var4, 2605753342978660914L, var2);
      }
   }

   boolean j(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      boolean var4 = this.h;
      this.h = (boolean)a<"a">(21809, 8382326172376574338L ^ var2);
      return var4;
   }

   boolean U(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      AY[] var4 = b<"Â">(1749481124171834540L, var2);

      boolean var10000;
      label22: {
         label21: {
            try {
               var10000 = this.c;
               if (var4 != null) {
                  break label22;
               }

               if (!this.c) {
                  break label21;
               }
            } catch (Pl var6) {
               throw b<"Â">(var6, 1749427505739310684L, var2);
            }

            var10000 = false;
            break label22;
         }

         var10000 = true;
      }

      boolean var5 = var10000;
      this.c = (boolean)a<"a">(2277, 312898224321298638L ^ var2);
      return var5;
   }

   boolean Q() {
      long var1 = a ^ 82169317703757L;
      boolean var4 = this.c;
      AY[] var10000 = b<"Â">(7586927344953857441L, var1);
      this.c = (boolean)a<"a">(21809, 8382440858893102097L ^ var1);
      AY[] var3 = var10000;

      try {
         if (var3 != null) {
            return var4;
         }

         if (!var4) {
            return true;
         }
      } catch (Pl var5) {
         throw b<"Â">(var5, 7587016044419274577L, var1);
      }

      return false;
   }

   public static void u(AY[] var0) {
      U = var0;
   }

   public static AY[] R() {
      return U;
   }

   static {
      long var14 = a ^ 134428307189526L;
      a();
      if (b<"Â">(5048850474139990778L, var14) != null) {
         b<"Â">(new AY[4], 5049091737537800410L, var14);
      }

      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var14 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var13 = var11.doFinal("6+\u0096n\u0085x^«Öéö´Êÿµ2".getBytes("ISO-8859-1"));
      String var22 = a(var13).intern();
      int var10001 = -1;
      b = var22;
      k = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[6];
      int var3 = 0;
      String var4 = "H¼v\u0093¼§\t4}*\u0014èÍ\u009e\u0095{ò«a=Ì8\u008a\u0015¾\"\u00ad\u008cåIG\u0094";
      int var5 = "H¼v\u0093¼§\t4}*\u0014èÍ\u009e\u0095{ò«a=Ì8\u008a\u0015¾\"\u00ad\u008cåIG\u0094".length();
      byte var2 = 0;

      label33:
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
                     e = var6;
                     j = new ConcurrentHashMap();
                     R = a<"a">(19732, var14 ^ 5342782429149109096L);
                     f = a<"a">(28878, var14 ^ 5891246299304437431L);
                     I = a<"a">(28245, var14 ^ 5374794146467592237L);
                     return;
                  }
                  break;
               default:
                  var18[var10001] = var29;
                  if (var2 < var5) {
                     continue label33;
                  }

                  var4 = "ä\u001aþ @\u0091\u0015KÍZ\u009bý\u0086>\u00adA";
                  var5 = "ä\u001aþ @\u0091\u0015KÍZ\u009bý\u0086>\u00adA".length();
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 4202;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = j.get(var14);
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
      long var5 = e[var3];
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
      Object[] var9 = (Object[])k.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            k.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/im", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = j.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/im" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (m[var4] != null) {
         return var4;
      }

      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 46;
         case 1 -> 5;
         case 2 -> 36;
         case 3 -> 37;
         case 4 -> 22;
         case 5 -> 42;
         case 6 -> 13;
         case 7 -> 43;
         case 8 -> 35;
         case 9 -> 4;
         case 10 -> 59;
         case 11 -> 2;
         case 12 -> 56;
         case 13 -> 26;
         case 14 -> 19;
         case 15 -> 6;
         case 16 -> 17;
         case 17 -> 33;
         case 18 -> 9;
         case 19 -> 32;
         case 20 -> 21;
         case 21 -> 3;
         case 22 -> 54;
         case 23 -> 25;
         case 24 -> 29;
         case 25 -> 62;
         case 26 -> 50;
         case 27 -> 47;
         case 28 -> 16;
         case 29 -> 38;
         case 30 -> 27;
         case 31 -> 28;
         case 32 -> 44;
         case 33 -> 61;
         case 34 -> 23;
         case 35 -> 1;
         case 36 -> 8;
         case 37 -> 51;
         case 38 -> 39;
         case 39 -> 7;
         case 40 -> 52;
         case 41 -> 49;
         case 42 -> 58;
         case 43 -> 12;
         case 44 -> 0;
         case 45 -> 11;
         case 46 -> 24;
         case 47 -> 48;
         case 48 -> 55;
         case 49 -> 57;
         case 50 -> 30;
         case 51 -> 40;
         case 52 -> 41;
         case 53 -> 18;
         case 54 -> 53;
         case 55 -> 15;
         case 56 -> 45;
         case 57 -> 34;
         case 58 -> 20;
         case 59 -> 31;
         case 60 -> 60;
         case 61 -> 10;
         case 62 -> 63;
         default -> 14;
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

      m[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      l[0] = "\fu>\f";
      l[1] = "@\u007fGd";
      l[2] = "t\u0006no\u0002^\u0014";
      l[3] = "\u0017\u001cjZ\u000bSw";
      l[4] = void.class;
      m[4] = "java/lang/Void";
      l[5] = "dj^[";
      l[6] = boolean.class;
      m[6] = "java/lang/Boolean";
      l[7] = "*\u00167\u0018`D!\u0019&W\u0001J*\u0012\"\r";
      l[8] = "3Zl@^ov\u0015{<\u0007\u000b0\u0011<]\u00162gN3\u0004n23\u0015cDWel\u001a:<";
      l[9] = "I\u001eTLP4\fQC0:PI\bAQ\u0001kHSXL`";
      l[10] = "R&Qi\u0014t\u0017iF\u0015Y\u0010R0DtE+Sk]i$*\u0014fX*D}\u001ajE\u0015";
      l[11] = "4C\u0011Z\u0014(t\t\u001a\nqs\u000f\u000e\u0013]@of\u000f\u0015\u000f\r\u0013";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = l[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(m[var4], false, im.class.getClassLoader());
            l[var4] = var5;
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
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = m[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            l[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  l[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(517391530520634L, 0L);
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
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = m[var4];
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
            l[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(517391530520634L, 0L);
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
                  l[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(517391530520634L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 217 && var8 != 224 && var8 != 'Z' && var8 != 'l') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)l[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 221) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 194) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)l[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 217) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 224) {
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
         throw new RuntimeException("a/im" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
