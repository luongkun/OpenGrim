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

public class uf extends xC {
   private final bZ w;
   private final ri U;
   private final ri a;
   private final ri F;
   private final ri q;
   private final bN g;
   static double I;
   static double E;
   static double f;
   private static final long b = odd.EB(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map h = new HashMap(13);
   private static final Object[] j = new Object[7];
   private static final String[] k = new String[7];

   public uf() {
      long var1 = b ^ 32947822868232L;
      super(eu.B(a<"e">(27388, 3757618216023355141L ^ var1), false, zO.Z));
      int[] var10004 = new int[a<"e">(1985, 3938104552288420384L ^ var1)];
      var10004[0] = a<"e">(291, 6242736376772723910L ^ var1);
      var10004[1] = a<"e">(6388, 2524653611085012246L ^ var1);
      var10004[2] = a<"e">(7745, 7219658003873471417L ^ var1);
      var10004[3] = a<"e">(31821, 7999704697212434852L ^ var1);
      var10004[4] = a<"e">(7745, 7219658003873471417L ^ var1);
      var10004[5] = a<"e">(5210, 3282288560927150514L ^ var1);
      this.w = new bZ(this, N9.N(var10004));
      bZ var10003 = this.w;
      var10004 = new int[a<"e">(1985, 3938104552288420384L ^ var1)];
      var10004[0] = a<"e">(27582, 8140981096263970372L ^ var1);
      var10004[1] = a<"e">(7483, 6445201457156167872L ^ var1);
      var10004[2] = a<"e">(31821, 7999704697212434852L ^ var1);
      var10004[3] = a<"e">(5210, 3282288560927150514L ^ var1);
      var10004[4] = a<"e">(28384, 2343021559606831883L ^ var1);
      var10004[5] = a<"e">(24398, 6293179407351863968L ^ var1);
      this.U = new ri(var10003, N9.N(var10004));
      this.a = new ri(
         this.w,
         N9.N(
            new int[]{
               a<"e">(14282, 2553023072446919200L ^ var1),
               a<"e">(3534, 161122227803981870L ^ var1),
               a<"e">(15281, 3471636846816017997L ^ var1),
               a<"e">(11410, 2816527131168680319L ^ var1)
            }
         )
      );
      this.F = new ri(
         this.w,
         N9.N(
            new int[]{
               a<"e">(14282, 2553023072446919200L ^ var1),
               a<"e">(3534, 161122227803981870L ^ var1),
               a<"e">(15281, 3471636846816017997L ^ var1),
               a<"e">(14282, 2553023072446919200L ^ var1),
               a<"e">(3887, 1960608808273644235L ^ var1)
            }
         )
      );
      this.q = new ri(
         this.w,
         N9.N(new int[]{a<"e">(31725, 4836381424209952267L ^ var1), a<"e">(15281, 3471636846816017997L ^ var1), a<"e">(301, 6001388932404806850L ^ var1)})
      );
      this.g = new bN(
            this,
            N9.N(
               new int[]{
                  a<"e">(28640, 3251566066393180675L ^ var1),
                  a<"e">(17744, 5705026006886006972L ^ var1),
                  a<"e">(5210, 3282288560927150514L ^ var1),
                  a<"e">(11670, 2280162090065438833L ^ var1),
                  a<"e">(28384, 2343021559606831883L ^ var1)
               }
            )
         )
         .N(0.001)
         .j(0.1F)
         .B(5.0)
         .F(I);
      this.g.P(this.U::P);
   }

   public float q() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/uf.b J
      // 03: ldc2_w 92195443564356
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -2478968638463666799
      // 0b: lload 1
      // 0c: invokedynamic ô (JJ)[Ljava/lang/String; bsm=a/uf.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 3d
      // 17: getfield a/uf.a La/ri;
      // 1a: invokevirtual a/ri.P ()Z
      // 1d: ifeq 3c
      // 20: goto 2d
      // 23: ldc2_w -2479207442979696652
      // 26: lload 1
      // 27: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/uf.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: athrow
      // 2d: getstatic a/uf.I D
      // 30: d2f
      // 31: freturn
      // 32: ldc2_w -2479207442979696652
      // 35: lload 1
      // 36: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/uf.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: aload 0
      // 3d: getfield a/uf.F La/ri;
      // 40: aload 3
      // 41: ifnonnull 7b
      // 44: invokevirtual a/ri.P ()Z
      // 47: ifeq 66
      // 4a: goto 57
      // 4d: ldc2_w -2479207442979696652
      // 50: lload 1
      // 51: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/uf.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: getstatic a/uf.E D
      // 5a: d2f
      // 5b: freturn
      // 5c: ldc2_w -2479207442979696652
      // 5f: lload 1
      // 60: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/uf.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: aload 0
      // 67: aload 3
      // 68: ifnonnull 91
      // 6b: getfield a/uf.q La/ri;
      // 6e: goto 7b
      // 71: ldc2_w -2479207442979696652
      // 74: lload 1
      // 75: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/uf.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: invokevirtual a/ri.P ()Z
      // 7e: ifeq 90
      // 81: getstatic a/uf.f D
      // 84: d2f
      // 85: freturn
      // 86: ldc2_w -2479207442979696652
      // 89: lload 1
      // 8a: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/uf.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: athrow
      // 90: aload 0
      // 91: getfield a/uf.g La/bN;
      // 94: invokevirtual a/bN.O ()F
      // 97: freturn
      // try (8 -> 14): 15 a/Pl
      // try (11 -> 22): 22 a/Pl
      // try (27 -> 32): 33 a/Pl
      // try (30 -> 40): 40 a/Pl
      // try (44 -> 48): 49 a/Pl
      // try (53 -> 58): 58 a/Pl
   }

   @Generated
   public bZ i() {
      return this.w;
   }

   @Generated
   public ri A() {
      return this.U;
   }

   @Generated
   public ri n() {
      return this.a;
   }

   @Generated
   public ri z() {
      return this.F;
   }

   @Generated
   public ri O() {
      return this.q;
   }

   @Generated
   public bN d() {
      return this.g;
   }

   static {
      a();
      long var0 = b ^ 34891174241505L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[21];
      int var5 = 0;
      String var6 = "kà\nÛ¿r\u0080ä\tä\tó\u0091\u0005q}\u0018\u00ad¼×¼¾Ï\u001a.\u008a ºL\u001cï\u00808pµ4³\f\u008ft¹gìù+~\u0097\u0003!\u0007\u009fb°'ÎÎ7·\u001e_«Ê%¢\u000boþÛ\u009cë80áÊ9¸KÙÍñg\u0099È\u0010\u0090ô××{!\u0014KðÌ¯Ë\u0087>u¾\u001eÃ\u0082\u0006ß3¦w÷¨\u0098\u009b\u008e\u0084\u008fü§ÝGì,%\u0087Ë\u0089&£\u001e\u001a¯Tÿh\tÑ\u0016=4èèÿÜ=\u0007kZû\u008dCô\u0096;";
      int var7 = "kà\nÛ¿r\u0080ä\tä\tó\u0091\u0005q}\u0018\u00ad¼×¼¾Ï\u001a.\u008a ºL\u001cï\u00808pµ4³\f\u008ft¹gìù+~\u0097\u0003!\u0007\u009fb°'ÎÎ7·\u001e_«Ê%¢\u000boþÛ\u009cë80áÊ9¸KÙÍñg\u0099È\u0010\u0090ô××{!\u0014KðÌ¯Ë\u0087>u¾\u001eÃ\u0082\u0006ß3¦w÷¨\u0098\u009b\u008e\u0084\u008fü§ÝGì,%\u0087Ë\u0089&£\u001e\u001a¯Tÿh\tÑ\u0016=4èèÿÜ=\u0007kZû\u008dCô\u0096;"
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
                     I = 1.7777777777777777;
                     E = 1.6;
                     f = 1.3333333333333333;
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "\u000eÈôHs{dH\u001egA89dF\u001d";
                  var7 = "\u000eÈôHs{dH\u001egA89dF\u001d".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 12349;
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
      Object[] var9 = (Object[])h.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            h.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/uf", var15);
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
         throw new RuntimeException("a/uf" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      }

      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 15;
         case 1 -> 35;
         case 2 -> 53;
         case 3 -> 55;
         case 4 -> 46;
         case 5 -> 52;
         case 6 -> 6;
         case 7 -> 39;
         case 8 -> 20;
         case 9 -> 1;
         case 10 -> 38;
         case 11 -> 26;
         case 12 -> 34;
         case 13 -> 17;
         case 14 -> 47;
         case 15 -> 62;
         case 16 -> 5;
         case 17 -> 59;
         case 18 -> 22;
         case 19 -> 32;
         case 20 -> 27;
         case 21 -> 48;
         case 22 -> 58;
         case 23 -> 30;
         case 24 -> 13;
         case 25 -> 45;
         case 26 -> 54;
         case 27 -> 9;
         case 28 -> 49;
         case 29 -> 33;
         case 30 -> 36;
         case 31 -> 24;
         case 32 -> 3;
         case 33 -> 43;
         case 34 -> 56;
         case 35 -> 42;
         case 36 -> 19;
         case 37 -> 28;
         case 38 -> 31;
         case 39 -> 60;
         case 40 -> 44;
         case 41 -> 12;
         case 42 -> 18;
         case 43 -> 50;
         case 44 -> 8;
         case 45 -> 63;
         case 46 -> 57;
         case 47 -> 23;
         case 48 -> 29;
         case 49 -> 10;
         case 50 -> 2;
         case 51 -> 61;
         case 52 -> 41;
         case 53 -> 14;
         case 54 -> 40;
         case 55 -> 21;
         case 56 -> 51;
         case 57 -> 16;
         case 58 -> 11;
         case 59 -> 0;
         case 60 -> 37;
         case 61 -> 4;
         case 62 -> 25;
         default -> 7;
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

      k[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      j[0] = "cmRn";
      j[1] = "\n\\\u0013\u0012";
      j[2] = "7F^|";
      j[3] = "EzBC\u0007#0ZIL\u0016lMBZK\u001f%%";
      j[4] = "|6\u0010W\u0002Gw9\u0001\u0018cI|2\u0005B";
      j[5] = "1\"\"\t\u000eW;/ex\u00155,r C\u0012[#.dx\u0002\u0004oxs\u0016\rX+C";
      j[6] = ".1\u0010\u007f-:i4@(V=\u0017kD/lf/nQ|1^";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4], false, uf.class.getClassLoader());
            j[var4] = var5;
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            j[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  j[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(297318636810722L, 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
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
            j[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(297318636810722L, 0L);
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
                  j[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(297318636810722L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 233 && var8 != 'l' && var8 != 'U' && var8 != 237) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)j[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 252) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 244) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)j[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 233) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'l') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'U') {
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
         throw new RuntimeException("a/uf" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
