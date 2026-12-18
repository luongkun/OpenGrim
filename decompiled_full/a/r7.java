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

public class r7 extends r6 {
   private final bN j;
   private final bN Y;
   private final bN A;
   private long o;
   private double v;
   private static final long a = odd.KC(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap e;
   private static final Map f = new HashMap(13);
   private static final Object[] g = new Object[12];
   private static final String[] h = new String[12];

   public r7(Uk var1) {
      long var2 = a ^ 31941889152113L;
      c<"z">(-2607888288956479655L, var2);
      super(
         var1,
         N9.N(
            new int[]{
               a<"j">(30386, 7289376757525849960L ^ var2),
               a<"j">(8957, 3888971253450208047L ^ var2),
               a<"j">(3118, 7797243916496199148L ^ var2),
               a<"j">(2560, 4319480356067957697L ^ var2)
            }
         )
      );
      Uk var10004 = this.t;
      int[] var10005 = new int[a<"j">(32449, 1513233412127076117L ^ var2)];
      var10005[0] = a<"j">(30386, 7289376757525849960L ^ var2);
      var10005[1] = a<"j">(8957, 3888971253450208047L ^ var2);
      var10005[2] = a<"j">(3118, 7797243916496199148L ^ var2);
      var10005[3] = a<"j">(2560, 4319480356067957697L ^ var2);
      var10005[4] = a<"j">(32460, 5927295251363868441L ^ var2);
      var10005[5] = a<"j">(24556, 1879497898873785893L ^ var2);
      var10005[a<"j">(15706, 8194966348977499281L ^ var2)] = a<"j">(411, 8222927296324325444L ^ var2);
      var10005[a<"j">(4375, 4958738402015428825L ^ var2)] = a<"j">(10555, 499920674489202917L ^ var2);
      var10005[a<"j">(15457, 2380222259058044336L ^ var2)] = a<"j">(22623, 1586571242891282835L ^ var2);
      var10005[a<"j">(26520, 2246748523588925006L ^ var2)] = a<"j">(2822, 8146891672913140427L ^ var2);
      var10005[a<"j">(13599, 8028525310293632215L ^ var2)] = a<"j">(11640, 6832616478665374904L ^ var2);
      this.j = new bN(var10004, N9.N(var10005)).N(1.0).j(0.0).B(100.0).F(35.0);

      try {
         Uk var10003 = this.t;
         int[] var7 = new int[a<"j">(5948, 7668473062925584118L ^ var2)];
         var7[0] = a<"j">(30386, 7289376757525849960L ^ var2);
         var7[1] = a<"j">(8957, 3888971253450208047L ^ var2);
         var7[2] = a<"j">(3118, 7797243916496199148L ^ var2);
         var7[3] = a<"j">(2560, 4319480356067957697L ^ var2);
         var7[4] = a<"j">(32460, 5927295251363868441L ^ var2);
         var7[5] = a<"j">(13215, 2657787151856558672L ^ var2);
         var7[a<"j">(15706, 8194966348977499281L ^ var2)] = a<"j">(2560, 4319480356067957697L ^ var2);
         var7[a<"j">(4375, 4958738402015428825L ^ var2)] = a<"j">(20400, 4225404303672286829L ^ var2);
         var7[a<"j">(15457, 2380222259058044336L ^ var2)] = a<"j">(19427, 1529774865303214651L ^ var2);
         var7[a<"j">(26520, 2246748523588925006L ^ var2)] = a<"j">(8957, 3888971253450208047L ^ var2);
         var7[a<"j">(13599, 8028525310293632215L ^ var2)] = a<"j">(21402, 987574784189596233L ^ var2);
         var7[a<"j">(32449, 1513233412127076117L ^ var2)] = a<"j">(11640, 6832616478665374904L ^ var2);
         var7[a<"j">(31356, 7017631283605416869L ^ var2)] = a<"j">(25903, 30972355646567679L ^ var2);
         var7[a<"j">(16592, 7516440489007976715L ^ var2)] = a<"j">(10555, 499920674489202917L ^ var2);
         var7[a<"j">(26521, 1633562482148062789L ^ var2)] = a<"j">(2822, 8146891672913140427L ^ var2);
         this.Y = new bN(var10003, N9.N(var7)).N(1.0).j(0.0).B(100.0).F(40.0);
         var10003 = this.t;
         int[] var8 = new int[a<"j">(13599, 8028525310293632215L ^ var2)];
         var8[0] = a<"j">(30386, 7289376757525849960L ^ var2);
         var8[1] = a<"j">(8957, 3888971253450208047L ^ var2);
         var8[2] = a<"j">(3118, 7797243916496199148L ^ var2);
         var8[3] = a<"j">(2560, 4319480356067957697L ^ var2);
         var8[4] = a<"j">(32460, 5927295251363868441L ^ var2);
         var8[5] = a<"j">(3372, 2678287993254567163L ^ var2);
         var8[a<"j">(15706, 8194966348977499281L ^ var2)] = a<"j">(19427, 1529774865303214651L ^ var2);
         var8[a<"j">(4375, 4958738402015428825L ^ var2)] = a<"j">(10555, 499920674489202917L ^ var2);
         var8[a<"j">(15457, 2380222259058044336L ^ var2)] = a<"j">(15883, 6777661050560049096L ^ var2);
         var8[a<"j">(26520, 2246748523588925006L ^ var2)] = a<"j">(11640, 6832616478665374904L ^ var2);
         this.A = new bN(var10003, N9.N(var8)).N(1.0).j(0.0).B(100.0).F(0.0);
         this.o = System.nanoTime();
         this.j.P(this::P);
         this.Y.P(this::P);
         this.A.P(this::P);
         if (!c<"z">(-2608030289099947514L, var2)) {
            c<"z">("rucKd", -2607941624753568434L, var2);
         }
      } catch (Pl var5) {
         throw c<"z">(var5, -2608140744968486091L, var2);
      }
   }

   @Override
   public boolean M() {
      return false;
   }

   @Override
   public void B(AZ var1) {
      zr var2 = var1.V();
      float var3 = var1.N();
      pD var4 = var1.U();
      mz var5 = var1.w();
      mz var6 = ia.N().R().E();
      float var7 = var1.V().T();
      long var8 = System.nanoTime();
      float var10 = (float)(var8 - this.o) / 1.0E9F;
      this.o = var8;
      this.v = this.v + var10 * this.t.c().O() * (Math.PI / 10) * (1.0F + 0.5F * var1.t());
      float var11 = var7 * 0.5F + 0.1F;
      float var12 = (float)Math.cos(this.v);
      wp var13 = new wp((float)(var5.W + var7 * 0.5 + Math.sin(this.v) * var11 - var6.W), Math.signum(var12), Math.abs(var12), this.j.O() * 0.001F);
      bO var14 = new bO(var5.b(var6), var13, var4, var1.e(), this.Y.O() * 2.0E-4F, F6.i(this.A.O()), this.A.O() * 0.01F);
      ia.N().z().B(var2, var3, var14, var1.S(var4));
   }

   static {
      d();
      long var0 = a ^ 57684924967215L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[28];
      int var5 = 0;
      String var6 = "É\u0091k#-3ùÏ(©\u008a¤ðÕL\u0014ì\u0083\u007f×\u0089½#\u0011\ná0SZ×é}%TÖîéf\u0019.ð©\t5¯ÖÅ\u008e¢+C@\u0086|\u0007Ðg_EDÑPX\u0012«\u0089\nïû\tõÞ)AÙnwWY·.\u009bâüF½¨3Sl\u009bH«ièà|\u008dþý|ò«A\u0016âM]>>vr\u0000Xf.ªb}Cp;Ýøÿþ\u0005åQx1|lT\r0öÞ´eÕê\f½\u009a*'¤¬r¶\u0080Ì\u009beÐå\u0093è£ö8luüC\u0096LºeJë\u001c'g\u0099\u0081\u008bÍ~yUP¨\u0081\u009f\u0003\u0003N\u0083\u0099¶ÝÚ?É8¿57¥Piã§Î\u0087ß";
      int var7 = "É\u0091k#-3ùÏ(©\u008a¤ðÕL\u0014ì\u0083\u007f×\u0089½#\u0011\ná0SZ×é}%TÖîéf\u0019.ð©\t5¯ÖÅ\u008e¢+C@\u0086|\u0007Ðg_EDÑPX\u0012«\u0089\nïû\tõÞ)AÙnwWY·.\u009bâüF½¨3Sl\u009bH«ièà|\u008dþý|ò«A\u0016âM]>>vr\u0000Xf.ªb}Cp;Ýøÿþ\u0005åQx1|lT\r0öÞ´eÕê\f½\u009a*'¤¬r¶\u0080Ì\u009beÐå\u0093è£ö8luüC\u0096LºeJë\u001c'g\u0099\u0081\u008bÍ~yUP¨\u0081\u009f\u0003\u0003N\u0083\u0099¶ÝÚ?É8¿57¥Piã§Î\u0087ß"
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
                     e = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "TÕ\u0007^.µ\u0001ª¬³\fíù<*¥";
                  var7 = "TÕ\u0007^.µ\u0001ª¬³\fíù<*¥".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 2580;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = e.get(var14);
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
         throw new RuntimeException("a/r7", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = e.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/r7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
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
         case 0 -> 41;
         case 1 -> 61;
         case 2 -> 50;
         case 3 -> 20;
         case 4 -> 35;
         case 5 -> 36;
         case 6 -> 33;
         case 7 -> 43;
         case 8 -> 24;
         case 9 -> 6;
         case 10 -> 31;
         case 11 -> 25;
         case 12 -> 12;
         case 13 -> 11;
         case 14 -> 49;
         case 15 -> 9;
         case 16 -> 22;
         case 17 -> 16;
         case 18 -> 56;
         case 19 -> 32;
         case 20 -> 42;
         case 21 -> 63;
         case 22 -> 23;
         case 23 -> 1;
         case 24 -> 54;
         case 25 -> 13;
         case 26 -> 29;
         case 27 -> 7;
         case 28 -> 37;
         case 29 -> 57;
         case 30 -> 0;
         case 31 -> 59;
         case 32 -> 4;
         case 33 -> 21;
         case 34 -> 40;
         case 35 -> 51;
         case 36 -> 28;
         case 37 -> 48;
         case 38 -> 53;
         case 39 -> 62;
         case 40 -> 34;
         case 41 -> 38;
         case 42 -> 46;
         case 43 -> 14;
         case 44 -> 18;
         case 45 -> 15;
         case 46 -> 30;
         case 47 -> 2;
         case 48 -> 45;
         case 49 -> 26;
         case 50 -> 27;
         case 51 -> 60;
         case 52 -> 17;
         case 53 -> 3;
         case 54 -> 10;
         case 55 -> 58;
         case 56 -> 19;
         case 57 -> 52;
         case 58 -> 44;
         case 59 -> 8;
         case 60 -> 39;
         case 61 -> 5;
         case 62 -> 55;
         default -> 47;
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

   private static void d() {
      g[0] = "b)Zj";
      g[1] = boolean.class;
      h[1] = "java/lang/Boolean";
      g[2] = "*ZZ$";
      g[3] = "0WaT";
      g[4] = "W\u0014\tO";
      g[5] = ">ROnOG5]^!2_&ZWh";
      g[6] = void.class;
      h[6] = "java/lang/Void";
      g[7] = "T\u001f2\u0018g#_\u0010#W\u0006-T\u001b'\r";
      g[8] = "\f<\u0014)W(\rj\u0005\u0015lL\u0005g\u0015hE/@5[w%";
      g[9] = "\"\u000e\u007fL\b+yS{Zq \u001bY{\u0001\u000e$a\u0011i\u0000KI!\u001a=A\u001c3i\b<\u0004q";
      g[10] = "J#]a&\\A|I;\u001b\u0007qq\u00148y^\u00014_utg";
      g[11] = "\u0019)T_\rN\u0012v@\u00050\f\"{\u001d\u0006RLR>VK_u\u001ev@^JO\u001f8@\u00020";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, r7.class.getClassLoader());
            g[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = f(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            g[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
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
            var12 = j(548838257997942L, 0L);
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = f(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = e(var23, var10, var15, var13, var14);
         if (var26 != null) {
            g[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(548838257997942L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = f(var27[var18], var10, var15, var13, var14);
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
            var23 = j(548838257997942L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 196 && var8 != 'U' && var8 != 'e' && var8 != 212) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)g[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 162) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'z') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)g[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 196) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'U') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'e') {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/r7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
