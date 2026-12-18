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

public class _w extends _A<nY> {
   public static final _w v;
   public static final long Z;
   public static final long e;
   public static final long M;
   public static final long p;
   public static final long O;
   private static final long a = odd.IG(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] f = new Object[7];
   private static final String[] g = new String[7];

   private _w(byte var1, long var2) {
      long var4 = ((long)var1 << 56 | var2 << 8 >>> 8) ^ a;
      super(
         new QR(
            a<"g">(20955, 2448060134214532971L ^ var4),
            List.of(
               new FC(a<"g">(1512, 2729452675034721117L ^ var4), new lR(f9.q, null, false)),
               new FC(a<"g">(7366, 1207180593873203828L ^ var4), new lR(f9.U, null, false)),
               new FC(a<"g">(7464, 5191369964707853211L ^ var4), new lR(f9.U, null, false)),
               new FC(a<"g">(15889, 1892435976654557351L ^ var4), new lR(f9.B, a<"g">(13939, 3489616228909914308L ^ var4), true)),
               new FC(a<"g">(19646, 3758176255584789007L ^ var4), new lR(f9.B, a<"g">(13939, 3489616228909914308L ^ var4), true))
            ),
            List.of()
         ),
         nY.class
      );
   }

   @Override
   public List<_A<?>> y() {
      return List.of(Sg.U);
   }

   public boolean x(nY param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_w.a J
      // 03: ldc2_w 16764691917048
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 2760195148109916484
      // 0b: lload 3
      // 0c: invokedynamic õ (JJ)Ljava/lang/String; bsm=a/_w.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: iload 2
      // 14: aload 5
      // 16: ifnonnull 47
      // 19: lookupswitch 49 1 0 29
      // 2c: ldc2_w 2760417277982811294
      // 2f: lload 3
      // 30: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/_w.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: invokevirtual a/nY.SM ()Z
      // 3a: goto 47
      // 3d: ldc2_w 2760417277982811294
      // 40: lload 3
      // 41: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/_w.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: goto 53
      // 4a: aload 0
      // 4b: iload 2
      // 4c: getstatic a/f9.q La/f9;
      // 4f: invokevirtual a/_w.k (ILa/f9;)Ljava/lang/RuntimeException;
      // 52: athrow
      // 53: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public int R(nY var1, int var2) {
      throw this.k(var2, f9.K);
   }

   public float p(nY var1, int var2) {
      throw this.k(var2, f9.g);
   }

   public CharSequence h(nY var1, int var2) {
      try {
         switch (var2) {
            case 1:
               return var1.f3();
            case 2:
               return var1.yj();
            default:
               throw this.k(var2, f9.U);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public Object s(nY var1, int var2) {
      try {
         switch (var2) {
            case 3:
               return var1.xh();
            case 4:
               return var1.xB();
            default:
               throw this.k(var2, f9.B);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   static {
      long var20 = a ^ 78818106815901L;
      int var22 = (int)((var20 ^ 81469459466107L) >>> 56);
      long var23 = (var20 ^ 81469459466107L) << 8 >>> 8;
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[7];
      int var16 = 0;
      String var15 = "\bºD¤,ã·vQ¾×4\u008a\u0011U¹Õ\u0099Uó\\6Õõ\u0010t\f\u009f'$\u000bÁË\u009c'7\u001fÞd\u0013\u001c\u0010\u0011¨7H£×\t(\u0095\u001a+\u001e à3ì\u0018X)ÎÂîÕKç?\u0018/\u0091W¬Y\u0019Ô\u0095,\u0086Ð0û`\u0010\u000bÅ\u0002\u0015[Ó:\u0089Ý\u001cÐ³ÛM\u0095¨";
      int var17 = "\bºD¤,ã·vQ¾×4\u008a\u0011U¹Õ\u0099Uó\\6Õõ\u0010t\f\u009f'$\u000bÁË\u009c'7\u001fÞd\u0013\u001c\u0010\u0011¨7H£×\t(\u0095\u001a+\u001e à3ì\u0018X)ÎÂîÕKç?\u0018/\u0091W¬Y\u0019Ô\u0095,\u0086Ð0û`\u0010\u000bÅ\u0002\u0015[Ó:\u0089Ý\u001cÐ³ÛM\u0095¨"
         .length();
      char var14 = 24;
      int var27 = -1;

      label54:
      while (true) {
         String var28 = var15.substring(++var27, var27 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var28.getBytes("ISO-8859-1"));
            String var39 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var39;
                  if ((var27 += var14) >= var17) {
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
                     long[] var0 = new long[5];
                     int var4 = 0;
                     String var5 = "]üü#\r3\u001d°\u0095\u0016\u001e>\u000bÚT\u0096\u0083È%è>á\u000f\u0006";
                     int var6 = "]üü#\r3\u001d°\u0095\u0016\u001e>\u000bÚT\u0096\u0083È%è>á\u000f\u0006".length();
                     byte var3 = 0;

                     label36:
                     while (true) {
                        var10001 = var3;
                        var3 += 8;
                        byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
                        long[] var31 = var0;
                        var10001 = var4++;
                        long var43 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var46 = -1;

                        while (true) {
                           long var8 = var43;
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
                           long var48 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var46) {
                              case 0:
                                 var31[var10001] = var48;
                                 if (var3 >= var6) {
                                    p = var0[0];
                                    e = var0[3];
                                    O = var0[1];
                                    Z = var0[2];
                                    M = var0[4];
                                    v = new _w((byte)var22, var23);
                                    return;
                                 }
                                 break;
                              default:
                                 var31[var10001] = var48;
                                 if (var3 < var6) {
                                    continue label36;
                                 }

                                 var5 = "L\u0002L\u0098\u0089§2$\u00ad·fwïB\u008a`";
                                 var6 = "L\u0002L\u0098\u0089§2$\u00ad·fwïB\u008a`".length();
                                 var3 = 0;
                           }

                           byte var37 = var3;
                           var3 += 8;
                           var7 = var5.substring(var37, var3).getBytes("ISO-8859-1");
                           var31 = var0;
                           var10001 = var4++;
                           var43 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var46 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var27);
                  break;
               default:
                  var18[var16++] = var39;
                  if ((var27 += var14) < var17) {
                     var14 = var15.charAt(var27);
                     continue label54;
                  }

                  var15 = "¼SÙÒ\u0094\u0010øÈÎý\u0002ý \u001d2Ð\u0010\u0095\u0094\u008a\u008dZ+\u0082 \u008eÕ\u0092\u001b*i@9";
                  var17 = "¼SÙÒ\u0094\u0010øÈÎý\u0002ý \u001d2Ð\u0010\u0095\u0094\u008a\u008dZ+\u0082 \u008eÕ\u0092\u001b*i@9".length();
                  var14 = 16;
                  var27 = -1;
            }

            var28 = var15.substring(++var27, var27 + var14);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 7253;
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
         throw new RuntimeException("a/_w", var11);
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
         throw new RuntimeException("a/_w" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 15;
         case 1 -> 34;
         case 2 -> 14;
         case 3 -> 16;
         case 4 -> 20;
         case 5 -> 56;
         case 6 -> 11;
         case 7 -> 8;
         case 8 -> 63;
         case 9 -> 1;
         case 10 -> 18;
         case 11 -> 60;
         case 12 -> 24;
         case 13 -> 35;
         case 14 -> 33;
         case 15 -> 29;
         case 16 -> 32;
         case 17 -> 58;
         case 18 -> 38;
         case 19 -> 31;
         case 20 -> 21;
         case 21 -> 26;
         case 22 -> 51;
         case 23 -> 54;
         case 24 -> 55;
         case 25 -> 3;
         case 26 -> 10;
         case 27 -> 17;
         case 28 -> 27;
         case 29 -> 22;
         case 30 -> 62;
         case 31 -> 9;
         case 32 -> 59;
         case 33 -> 5;
         case 34 -> 42;
         case 35 -> 50;
         case 36 -> 47;
         case 37 -> 46;
         case 38 -> 57;
         case 39 -> 37;
         case 40 -> 6;
         case 41 -> 12;
         case 42 -> 23;
         case 43 -> 36;
         case 44 -> 61;
         case 45 -> 2;
         case 46 -> 52;
         case 47 -> 13;
         case 48 -> 19;
         case 49 -> 25;
         case 50 -> 44;
         case 51 -> 43;
         case 52 -> 49;
         case 53 -> 0;
         case 54 -> 39;
         case 55 -> 40;
         case 56 -> 4;
         case 57 -> 30;
         case 58 -> 48;
         case 59 -> 53;
         case 60 -> 45;
         case 61 -> 41;
         case 62 -> 28;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      f[0] = "\r3\u0005G";
      f[1] = "$\u0002L\u001c";
      f[2] = "kjE3";
      f[3] = "\u0010\u0006\u0018'\u0016`\u001b\t\thkx\b\u000e\u0000!";
      f[4] = "0\u0019{V]U;\u0016j\u0019<[0\u001dnC";
      f[5] = "\u0018m7qt\u0000\u0011d10\u000b5!524j\u0019N?/*dx";
      f[6] = "F!q-\u001c)\u000e.s\u0014\u0018M\u0003,'e\u001e&Ny'\u0014\r!\u00121%\u007f@t\u0012@";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, _w.class.getClassLoader());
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
            var12 = f(315628601736641L, 0L);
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
            var23 = f(315628601736641L, 0L);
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
            var23 = f(315628601736641L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 234 && var8 != 'd' && var8 != 237 && var8 != 201) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'j') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 245) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 234) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'd') {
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
         throw new RuntimeException("a/_w" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
