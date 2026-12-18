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
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class bM extends bu {
   private final rR c;
   private final rR O;
   private final Set<wX> t;
   private final Set<wX> K;
   private static final long e = odd.WD(MethodHandles.lookup().lookupClass());
   private static final long[] n;
   private static final ConcurrentMap o;
   private static final Map p = new HashMap(13);
   private static final Object[] A = new Object[7];
   private static final String[] B = new String[7];

   public bM(xr var1, N9 var2) {
      long var3 = e ^ 40678744753472L;
      super(var1, var2);
      this.c = new rR(
         this,
         N9.N(new int[]{c<"m">(7129, 4421331172332806798L ^ var3), c<"m">(23200, 5229802890220856309L ^ var3), c<"m">(21552, 3765701943339347305L ^ var3)})
      );
      int[] var10004 = new int[c<"m">(18544, 2882471456503099693L ^ var3)];
      var10004[0] = c<"m">(18597, 2764629966053863934L ^ var3);
      var10004[1] = c<"m">(30391, 584294655319134185L ^ var3);
      var10004[2] = c<"m">(7491, 4038615989199893L ^ var3);
      var10004[3] = c<"m">(16295, 8424139101516498683L ^ var3);
      var10004[4] = c<"m">(21552, 3765701943339347305L ^ var3);
      var10004[5] = c<"m">(20224, 3894279783011808858L ^ var3);
      var10004[c<"m">(20342, 282892798790792750L ^ var3)] = c<"m">(5200, 7091898855815130383L ^ var3);
      this.O = new rR(this, N9.N(var10004));
      this.t = new HashSet<>();
      this.K = new HashSet<>();
   }

   public bM H() {
      this.c.O();
      return this;
   }

   public void R(CEs param1, wX param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bM.e J
      // 03: ldc2_w 16829295046797
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -5114918968124639753
      // 0b: lload 3
      // 0c: invokedynamic À (JJ)[La/AY; bsm=a/bM.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: aload 1
      // 14: getstatic a/an.L La/mx;
      // 17: invokeinterface a/mx.B ()La/z1; 1
      // 1c: if_acmpne 3f
      // 1f: aload 0
      // 20: getfield a/bM.t Ljava/util/Set;
      // 23: aload 2
      // 24: invokevirtual a/wX.D ()La/wX;
      // 27: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 2c: pop
      // 2d: aload 5
      // 2f: ifnull 83
      // 32: goto 3f
      // 35: ldc2_w -5114747089328741710
      // 38: lload 3
      // 39: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/bM.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: invokestatic a/_P.l ()La/Gr;
      // 42: aload 1
      // 43: invokevirtual a/Gr.V (La/CEs;)Z
      // 46: aload 5
      // 48: ifnonnull 82
      // 4b: goto 58
      // 4e: ldc2_w -5114747089328741710
      // 51: lload 3
      // 52: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/bM.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: ifeq 83
      // 5b: goto 68
      // 5e: ldc2_w -5114747089328741710
      // 61: lload 3
      // 62: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/bM.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: aload 0
      // 69: getfield a/bM.K Ljava/util/Set;
      // 6c: aload 2
      // 6d: invokevirtual a/wX.D ()La/wX;
      // 70: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 75: goto 82
      // 78: ldc2_w -5114747089328741710
      // 7b: lload 3
      // 7c: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/bM.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: athrow
      // 82: pop
      // 83: return
      // try (8 -> 20): 21 a/Pl
      // try (12 -> 30): 31 a/Pl
      // try (25 -> 36): 37 a/Pl
      // try (35 -> 46): 47 a/Pl
   }

   public void D(Predicate<wX> var1) {
      this.t.removeIf(var1);
      this.K.removeIf(var1);
   }

   public boolean u() {
      long var1 = e ^ 89819182187343L;
      AY[] var3 = h<"À">(5388124513794786869L, var1);

      try {
         boolean var10000 = this.S().isEmpty();
         if (var3 != null) {
            return var10000;
         }

         if (!var10000) {
            return true;
         }
      } catch (Pl var4) {
         throw h<"À">(var4, 5388163749235200368L, var1);
      }

      return false;
   }

   public boolean i(wX param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bM.e J
      // 03: ldc2_w 32532232962314
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 613398383898543216
      // 0b: lload 2
      // 0c: invokedynamic À (JJ)[La/AY; bsm=a/bM.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 4
      // 16: ifnonnull 5c
      // 19: getfield a/bM.c La/rR;
      // 1c: invokevirtual a/rR.P ()Z
      // 1f: ifeq 5b
      // 22: goto 2f
      // 25: ldc2_w 613569578719466293
      // 28: lload 2
      // 29: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/bM.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: aload 0
      // 30: getfield a/bM.t Ljava/util/Set;
      // 33: aload 1
      // 34: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 39: aload 4
      // 3b: ifnonnull a4
      // 3e: goto 4b
      // 41: ldc2_w 613569578719466293
      // 44: lload 2
      // 45: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/bM.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: ifne a3
      // 4e: goto 5b
      // 51: ldc2_w 613569578719466293
      // 54: lload 2
      // 55: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/bM.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: aload 0
      // 5c: aload 4
      // 5e: ifnonnull 85
      // 61: getfield a/bM.O La/rR;
      // 64: invokevirtual a/rR.P ()Z
      // 67: ifeq a7
      // 6a: goto 77
      // 6d: ldc2_w 613569578719466293
      // 70: lload 2
      // 71: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/bM.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: athrow
      // 77: aload 0
      // 78: goto 85
      // 7b: ldc2_w 613569578719466293
      // 7e: lload 2
      // 7f: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/bM.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: athrow
      // 85: getfield a/bM.K Ljava/util/Set;
      // 88: aload 1
      // 89: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 8e: aload 4
      // 90: ifnonnull a4
      // 93: ifeq a7
      // 96: goto a3
      // 99: ldc2_w 613569578719466293
      // 9c: lload 2
      // 9d: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/bM.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: athrow
      // a3: bipush 1
      // a4: goto a8
      // a7: bipush 0
      // a8: ireturn
      // try (8 -> 14): 15 a/Pl
      // try (11 -> 25): 26 a/Pl
      // try (19 -> 31): 32 a/Pl
      // try (37 -> 42): 43 a/Pl
      // try (39 -> 48): 49 a/Pl
      // try (53 -> 59): 60 a/Pl
   }

   static {
      d();
      long var0 = e ^ 50363430405468L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[11];
      int var5 = 0;
      String var6 = "KD³ª·YÝ$A¼\u0083\u0004è\u008b>£\u009a\u0019úöÒ\u0007ïfÁ]\u0083g³ÀåØ\u0088½rïP×3BâªÚ\u009b\u0082\u0010Y\u000b\u009fY!Âk~g\\]ãÔ_Ï\u008dí´Âó¶éËÐ\u0091Á";
      int var7 = "KD³ª·YÝ$A¼\u0083\u0004è\u008b>£\u009a\u0019úöÒ\u0007ïfÁ]\u0083g³ÀåØ\u0088½rïP×3BâªÚ\u009b\u0082\u0010Y\u000b\u009fY!Âk~g\\]ãÔ_Ï\u008dí´Âó¶éËÐ\u0091Á"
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
                     n = var8;
                     o = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "\u0015äØ ¬K\u0081ë_`Ã?Þ\u0084Èì";
                  var7 = "\u0015äØ ¬K\u0081ë_`Ã?Þ\u0084Èì".length();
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

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 13719;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = o.get(var14);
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
      long var5 = n[var3];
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
      Object[] var9 = (Object[])p.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            p.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/bM", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = o.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int b(int var0, long var1, int var3, int var4, long var5) {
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
      var1.setTarget(MethodHandles.insertArguments("b", 0, var4, var5, var7));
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
         throw new RuntimeException("a/bM" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int q(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (B[var4] != null) {
         return var4;
      }

      Object var5 = A[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 10;
         case 1 -> 29;
         case 2 -> 32;
         case 3 -> 23;
         case 4 -> 41;
         case 5 -> 11;
         case 6 -> 44;
         case 7 -> 15;
         case 8 -> 35;
         case 9 -> 8;
         case 10 -> 52;
         case 11 -> 4;
         case 12 -> 47;
         case 13 -> 16;
         case 14 -> 26;
         case 15 -> 0;
         case 16 -> 19;
         case 17 -> 7;
         case 18 -> 53;
         case 19 -> 27;
         case 20 -> 22;
         case 21 -> 24;
         case 22 -> 17;
         case 23 -> 37;
         case 24 -> 63;
         case 25 -> 60;
         case 26 -> 20;
         case 27 -> 25;
         case 28 -> 33;
         case 29 -> 34;
         case 30 -> 57;
         case 31 -> 40;
         case 32 -> 3;
         case 33 -> 13;
         case 34 -> 48;
         case 35 -> 9;
         case 36 -> 46;
         case 37 -> 51;
         case 38 -> 30;
         case 39 -> 18;
         case 40 -> 50;
         case 41 -> 42;
         case 42 -> 58;
         case 43 -> 39;
         case 44 -> 43;
         case 45 -> 28;
         case 46 -> 54;
         case 47 -> 31;
         case 48 -> 55;
         case 49 -> 36;
         case 50 -> 38;
         case 51 -> 12;
         case 52 -> 14;
         case 53 -> 1;
         case 54 -> 59;
         case 55 -> 21;
         case 56 -> 6;
         case 57 -> 62;
         case 58 -> 56;
         case 59 -> 45;
         case 60 -> 61;
         case 61 -> 2;
         case 62 -> 49;
         default -> 5;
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

      B[var4] = new String(var13);
      return var4;
   }

   private static void d() {
      A[0] = "hKm\r";
      A[1] = "bC\u0019\u0013";
      A[2] = "/\fx\n";
      A[3] = "m\\u\u001cdk\r";
      A[4] = "\b\u0018'oW\u001c\u0003\u00176 6\u0012\b\u001c2z";
      A[5] = ":U\u0003?F>2K\u001f0v\u0014\u0003\b\u0005\u007fL ;\u0003\u0003t\u0004_";
      A[6] = "mS\u0017@rheT\u0010+d\r{]SN=v8BV+th|]\u001dP7wy8";
   }

   private static Class r(long var0, long var2) {
      Class var5 = null;
      int var4 = q(var0, var2);
      Object var6 = A[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(B[var4], false, bM.class.getClassLoader());
            A[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field i(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field j(Class var0, String var1, Class var2) {
      Field var3 = i(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = j(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field s(long var0, long var2) {
      int var4 = q(var0, var2);
      Object var5 = A[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = B[var4];
      int var7 = var6.indexOf(8);
      Class var8 = r(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = r(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = i(var12, var10, var11);
         if (var13 != null) {
            A[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = j(var14[var15], var10, var11);
               if (var13 != null) {
                  A[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = r(316146302010495L, 0L);
         }
      }
   }

   private static Method i(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method j(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = i(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = j(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method t(long var0, long var2) {
      int var4 = q(var0, var2);
      Object var5 = A[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = B[var4];
      int var7 = var6.indexOf(8);
      Class var8 = r(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = r(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = i(var23, var10, var15, var13, var14);
         if (var26 != null) {
            A[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = r(316146302010495L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = j(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  A[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = r(316146302010495L, 0L);
         }
      }
   }

   private static MethodHandle e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'j' && var8 != 'C' && var8 != 234 && var8 != 213) {
            var11 = t(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)A[q(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 181) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 192) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = s(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)A[q(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'j') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'C') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 234) {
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

   private static Object e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = e(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite h(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/bM" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
