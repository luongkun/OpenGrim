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

public class _3 extends _A<sT> {
   public static final _3 y;
   public static final long z;
   public static final long N;
   public static final long s;
   private static final long a = odd.tI(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[25];
   private static final String[] f = new String[25];

   private _3(int var1, int var2, byte var3) {
      long var4 = ((long)var1 << 32 | (long)var2 << 40 >>> 32 | (long)var3 << 56 >>> 56) ^ a;
      super(
         new QR(
            a<"o">(9594, 366661567857182423L ^ var4),
            List.of(
               new FC(a<"o">(15866, 6453591056043990613L ^ var4), new lR(b<"Ì">(-6292134913362117289L, var4), null, false)),
               new FC(a<"o">(18039, 5088521614798530009L ^ var4), new lR(b<"Ì">(-6293115390135411972L, var4), null, false)),
               new FC(a<"o">(30673, 8878973505567495293L ^ var4), new lR(b<"Ì">(-6293115390135411972L, var4), null, false))
            ),
            List.of()
         ),
         sT.class
      );
   }

   @Override
   public List<_A<?>> y() {
      return List.of();
   }

   public boolean Y(sT var1, int var2) {
      long var3 = a ^ 95388929340184L;
      throw b<"k">(this, var2, b<"Ì">(3259435214582038582L, var3), 3259761240078251961L, var3);
   }

   public int O(sT param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_3.a J
      // 03: ldc2_w 76884539149090
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -7708149667584279667
      // 0b: lload 3
      // 0c: invokedynamic S (JJ)[I bsm=a/_3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: iload 2
      // 14: aload 5
      // 16: ifnonnull 47
      // 19: lookupswitch 49 1 0 29
      // 2c: ldc2_w -7708379637289473805
      // 2f: lload 3
      // 30: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/_3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: invokevirtual a/sT.sO ()I
      // 3a: goto 47
      // 3d: ldc2_w -7708379637289473805
      // 40: lload 3
      // 41: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/_3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: goto 5f
      // 4a: aload 0
      // 4b: iload 2
      // 4c: ldc2_w -7708273076178484996
      // 4f: lload 3
      // 50: invokedynamic Ì (JJ)La/f9; bsm=a/_3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ldc2_w -7708213403694018685
      // 58: lload 3
      // 59: invokedynamic k (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/_3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public float O(sT var1, int var2) {
      long var3 = a ^ 38028392194331L;
      throw b<"k">(this, var2, b<"Ì">(9168811320159492364L, var3), 9169201044381640122L, var3);
   }

   public CharSequence h(sT var1, int var2) {
      long var3 = a ^ 69536491805407L;

      try {
         switch (var2) {
            case 1:
               return var1.AZ();
            case 2:
               return var1.Y4();
            default:
               throw b<"k">(this, var2, b<"Ì">(359242257703237290L, var3), 359045989692628606L, var3);
         }
      } catch (Pl var5) {
         throw b<"S">(var5, 358932670438193422L, var3);
      }
   }

   public Object Q(sT var1, int var2) {
      long var3 = a ^ 100554513782837L;
      throw b<"k">(this, var2, b<"Ì">(-8786338583577133726L, var3), -8785975148900524908L, var3);
   }

   static {
      long var20 = a ^ 7027399021432L;
      long var10001 = var20 ^ 46483904068561L;
      int var22 = (int)((var20 ^ 46483904068561L) >>> 32);
      int var23 = (int)((var20 ^ 46483904068561L) << 32 >>> 40);
      int var24 = (int)(var10001 << 56 >>> 56);
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[4];
      int var16 = 0;
      String var15 = "£K\u009c\u001c¾±\u0010\u009b\u0006(¹Ãp¸Ç´ ÓOìKªYàÆ@\u001bÀêÃïþ\u000f\u0010å-Ì\u0016\u0097ÍfDÝ\u000eÛÎ\u0083A\u001f";
      int var17 = "£K\u009c\u001c¾±\u0010\u009b\u0006(¹Ãp¸Ç´ ÓOìKªYàÆ@\u001bÀêÃïþ\u000f\u0010å-Ì\u0016\u0097ÍfDÝ\u000eÛÎ\u0083A\u001f".length();
      char var14 = 16;
      int var26 = -1;

      label45:
      while (true) {
         String var27 = var15.substring(++var26, var26 + var14);
         byte var30 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var27.getBytes("ISO-8859-1"));
            String var37 = a(var19).intern();
            switch (var30) {
               case 0:
                  var18[var16++] = var37;
                  if ((var26 += var14) >= var17) {
                     b = var18;
                     c = new ConcurrentHashMap();
                     Cipher var1;
                     var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var2 = 1; var2 < 8; var2++) {
                        var10003[var2] = (byte)(var20 << var2 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var0 = new long[3];
                     int var4 = 0;
                     String var5 = "e\u000ehdø¿ü±\u0000\fÜ\u0005ä\u001eÀ\u0093Ç'¸\u0097¶´a\u0096";
                     int var6 = "e\u000ehdø¿ü±\u0000\fÜ\u0005ä\u001eÀ\u0093Ç'¸\u0097¶´a\u0096".length();
                     byte var3 = 0;

                     do {
                        byte var34 = var3;
                        var3 += 8;
                        byte[] var7 = var5.substring(var34, var3).getBytes("ISO-8859-1");
                        int var35 = var4++;
                        long var8 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte[] var10 = var1.doFinal(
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
                        long var10004 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var42 = -1;
                        var0[var35] = var10004;
                     } while (var3 < var6);

                     z = var0[0];
                     s = var0[2];
                     N = var0[1];
                     y = new _3(var22, var23, (byte)var24);
                     return;
                  }

                  var14 = var15.charAt(var26);
                  break;
               default:
                  var18[var16++] = var37;
                  if ((var26 += var14) < var17) {
                     var14 = var15.charAt(var26);
                     continue label45;
                  }

                  var15 = ")»+Ü\t\r\u0089±©Ú\u0084³\u0014\u0090þG\u0010°ù\n\"\u009dHü'Ê?\\\u0093P\u0004\u009aÅ";
                  var17 = ")»+Ü\t\r\u0089±©Ú\u0084³\u0014\u0090þG\u0010°ù\n\"\u009dHü'Ê?\\\u0093P\u0004\u009aÅ".length();
                  var14 = 16;
                  var26 = -1;
            }

            var27 = var15.substring(++var26, var26 + var14);
            var30 = 0;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 19205;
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
         throw new RuntimeException("a/_3", var11);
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
         throw new RuntimeException("a/_3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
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
         case 0 -> 0;
         case 1 -> 56;
         case 2 -> 52;
         case 3 -> 33;
         case 4 -> 7;
         case 5 -> 58;
         case 6 -> 26;
         case 7 -> 43;
         case 8 -> 15;
         case 9 -> 18;
         case 10 -> 55;
         case 11 -> 54;
         case 12 -> 45;
         case 13 -> 51;
         case 14 -> 27;
         case 15 -> 2;
         case 16 -> 35;
         case 17 -> 10;
         case 18 -> 57;
         case 19 -> 53;
         case 20 -> 25;
         case 21 -> 4;
         case 22 -> 39;
         case 23 -> 13;
         case 24 -> 48;
         case 25 -> 41;
         case 26 -> 29;
         case 27 -> 19;
         case 28 -> 40;
         case 29 -> 28;
         case 30 -> 61;
         case 31 -> 17;
         case 32 -> 42;
         case 33 -> 60;
         case 34 -> 8;
         case 35 -> 12;
         case 36 -> 23;
         case 37 -> 34;
         case 38 -> 31;
         case 39 -> 59;
         case 40 -> 20;
         case 41 -> 1;
         case 42 -> 49;
         case 43 -> 24;
         case 44 -> 14;
         case 45 -> 38;
         case 46 -> 32;
         case 47 -> 9;
         case 48 -> 50;
         case 49 -> 5;
         case 50 -> 37;
         case 51 -> 46;
         case 52 -> 11;
         case 53 -> 16;
         case 54 -> 62;
         case 55 -> 44;
         case 56 -> 21;
         case 57 -> 36;
         case 58 -> 3;
         case 59 -> 63;
         case 60 -> 30;
         case 61 -> 6;
         case 62 -> 22;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      e[0] = "\u0000b\u000e2";
      e[1] = "\u0017h\u001fL";
      e[2] = "\u0002m3-";
      e[3] = int.class;
      f[3] = "java/lang/Integer";
      e[4] = "\u001aH{\u000b-\u000e\u0011GjDQ\u0017\u001e]d\u0007f'\bJh\u001aw\u000b\u001fG";
      e[5] = "R2$c";
      e[6] = boolean.class;
      f[6] = "java/lang/Boolean";
      e[7] = "I\u0013w\u0018\bVB\u001cfWiXI\u0017b\r";
      e[8] = "xoV'yss`Gh\u0014ws|s#&jw`C#";
      e[9] = "\u001c<|0";
      e[10] = "\u000e\u000b";
      e[11] = float.class;
      f[11] = "java/lang/Float";
      e[12] = "^#\u001dBh\u001f\nx\bL\u0012\u0001gs\u0013\u0006i\\]&H\u0002ia]/\u0011\u0012~\u0010X#\u001aL\u0012\\\u00005\u0015\u0000}\u0013\u00003\u001c|";
      e[13] = "\u001b>\u0017B\bY\u00030\u0002{i%\u001b>\u0017B\bY\u00030\u0002";
      e[14] = "t \\R*&l.IkoZt \\R*&l.I";
      e[15] = "c%\u001d\u0013K^7~\b\u001d1gZu\u0013WJ\u001d` HSJ `)\u0011C]Qe%\u001a\u001d1\u001a=,\u001dA@\u001f1'C-";
      e[16] = "\u0005y`$3AQ\"u*IV<+~hyANcpqp?\u0005b|*7MMle#I";
      e[17] = "pI7u\u001bu$\u0012\"{aRI\u001991\u001a6sLb5\u001a\u000bsE;%\rzvI0{a6r\u001a\"w\u0011j.\u0018cK";
      e[18] = "\u0001[}co\u001fU\u0000hm\u0015\u00028\nt?{\rI\u000fx4%a[Qod)\u001dC_z]/\u001e^Av'+\u001cRV\u0013";
      e[19] = "a`'C\u0011\fyn2znpa`'C\u0011\fyn2";
      e[20] = "\u0012\u0002u\b\u001fb\n\f`1L\u001e\u0012\u0002u\b\u001fb\n\f`";
      e[21] = "V_\u0011\u000b_\u0005\u0015QS\u0016<*h\u001c@\u0005FQ\u0007FN\u000b\u0003n";
      e[22] = "mju}\u000b[91`sqbT:{9\n\u0018no =\n%nfy-\u001dTkjrsq\u0015nl$#\u0000\u001fjgbC";
      e[23] = "\u0002\u000f3xT\u0015\u001a\u0001&A\"i\u0002\u000f3xT\u0015\u001a\u0001&";
      e[24] = "E\u0006\u0014;\\{\u0011]\u00015&T|V\u001a\u007f]8F\u0003A{]\u0005F\n\u0018kJtC\u0006\u00135&9\u0010\b\u001dwYb\u0003\u0012\u0004\u0005";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, _3.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(516324361132874L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(516324361132874L, 0L);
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
            var23 = f(516324361132874L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 164 && var8 != 'I' && var8 != 204 && var8 != 163) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'k') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'S') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 164) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'I') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 204) {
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
         throw new RuntimeException("a/_3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
