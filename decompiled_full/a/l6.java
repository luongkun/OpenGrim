package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.network.chat.FontDescription.Resource;
import org.jspecify.annotations.Nullable;

public class l6 {
   private static final long a = odd.bp(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[8];
   private static final String[] f = new String[8];

   public static sa h(FormattedText var0) {
      long var1 = a ^ 43395629703132L;
      long var3 = var1 ^ 58152616284169L;
      ArrayList var5 = new ArrayList();
      var0.visit((var3x, var4) -> {
         var3 = a ^ var3;
         long var5x = var3 ^ 19513087740873L;
         var5.add(new Bh<>(var4, c(new Object[]{var3x, var5x})));
         return Optional.empty();
      }, Style.EMPTY);
      return new sa(var5);
   }

   public static List<Bh<Style>> Z(FormattedText var0) {
      ArrayList var1 = new ArrayList();
      var0.visit((var1x, var2) -> {
         var1.add(new Bh<>(var2, var1x));
         return Optional.empty();
      }, Style.EMPTY);
      return var1;
   }

   public static Component O(sa var0) {
      long var1 = a ^ 27496148073301L;
      long var3 = (var1 ^ 31013859248341L) >>> 16;
      int var5 = (int)((var1 ^ 31013859248341L) << 48 >>> 48);
      int var10000 = b<"ô">(7030277038252190093L, var1);
      MutableComponent var7 = Component.empty();
      Iterator var8 = var0.fa().iterator();
      int var6 = var10000;

      while (true) {
         if (var8.hasNext()) {
            Bh var9 = (Bh)var8.next();

            try {
               var11 = var7;
               if (var6 == 0) {
                  break;
               }

               MutableComponent var10001 = Component.literal(var9.Ag());
               OX var10002 = (OX)var9.ad();
               Object[] var10006 = new Object[]{null, null, Integer.valueOf((short)var5)};
               var10006[1] = var3;
               var10006[0] = var10002;
               var7.append(var10001.setStyle(U(var10006)));
               if (var6 != 0) {
                  continue;
               }
            } catch (Pl var10) {
               throw b<"ô">(var10, 7030225972754843541L, var1);
            }
         }

         var11 = var7;
         break;
      }

      return var11;
   }

   public static Component X(List<Bh<Style>> var0) {
      long var1 = a ^ 130243984235904L;
      int var10000 = b<"ô">(524035843343247005L, var1);
      MutableComponent var4 = Component.empty();
      int var3 = var10000;
      Iterator var5 = var0.iterator();

      while (true) {
         if (var5.hasNext()) {
            Bh var6 = (Bh)var5.next();

            try {
               var8 = var4;
               if (var3 != 0) {
                  break;
               }

               var4.append(Component.literal(var6.Ag()).setStyle((Style)var6.ad()));
               if (var3 == 0) {
                  continue;
               }
            } catch (Pl var7) {
               throw b<"ô">(var7, 523840545954357568L, var1);
            }
         }

         var8 = var4;
         break;
      }

      return var8;
   }

   private static OX c(Object[] var0) {
      Style var3 = (Style)var0[0];
      long var1 = (Long)var0[1];
      var1 = a ^ var1;
      long var4 = var1 ^ 128415699030564L;
      int var10000 = b<"ô">(6834657312851842756L, var1);
      TextColor var7 = var3.getColor();
      int var6 = var10000;

      label104: {
         label103: {
            try {
               var16 = var3.isBold();
               if (var6 == 0) {
                  break label104;
               }

               if (var16 != 0) {
                  break label103;
               }
            } catch (Pl var14) {
               throw b<"ô">(var14, 6834628517734594780L, var1);
            }

            var16 = 0;
            break label104;
         }

         var16 = 1;
      }

      byte var10001;
      label95: {
         label94: {
            try {
               var10001 = var3.isItalic();
               if (var6 == 0) {
                  break label95;
               }

               if (var10001 != 0) {
                  break label94;
               }
            } catch (Pl var13) {
               throw b<"ô">(var13, 6834628517734594780L, var1);
            }

            var10001 = 0;
            break label95;
         }

         var10001 = 2;
      }

      label86: {
         label85: {
            try {
               var10000 = var16 | var10001;
               var10001 = var3.isUnderlined();
               if (var6 == 0) {
                  break label86;
               }

               if (var10001 != 0) {
                  break label85;
               }
            } catch (Pl var12) {
               throw b<"ô">(var12, 6834628517734594780L, var1);
            }

            var10001 = (byte)0;
            break label86;
         }

         var10001 = (byte)4;
      }

      label77: {
         label76: {
            try {
               var10000 |= var10001;
               var10001 = var3.isStrikethrough();
               if (var6 == 0) {
                  break label77;
               }

               if (var10001 != 0) {
                  break label76;
               }
            } catch (Pl var11) {
               throw b<"ô">(var11, 6834628517734594780L, var1);
            }

            var10001 = 0;
            break label77;
         }

         var10001 = a<"f">(5396, 3456158077165305234L ^ var1);
      }

      label68: {
         label67: {
            try {
               var10000 |= var10001;
               var10001 = var3.isObfuscated();
               if (var6 == 0) {
                  break label68;
               }

               if (var10001 != 0) {
                  break label67;
               }
            } catch (Pl var10) {
               throw b<"ô">(var10, 6834628517734594780L, var1);
            }

            var10001 = 0;
            break label68;
         }

         var10001 = a<"f">(25752, 8318062210988280863L ^ var1);
      }

      int var8 = var10000 | var10001;

      int var10002;
      label58: {
         try {
            var20 = new OX;
            var24 = var20;
            if (var7 == null) {
               var10002 = -1;
               break label58;
            }
         } catch (Pl var9) {
            throw b<"ô">(var9, 6834628517734594780L, var1);
         }

         var10002 = var7.getValue();
      }

      var24./* $VF: Unable to resugar constructor */<init>(var10002, var8, v(new Object[]{var4, var3}));
      return var20;
   }

   private static @Nullable D7 v(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/l6.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -7621916904721909791
      // 15: lload 2
      // 16: invokedynamic ô (JJ)I bsm=a/l6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 0
      // 1c: bipush 1
      // 1d: aaload
      // 1e: checkcast net/minecraft/network/chat/Style
      // 21: invokevirtual net/minecraft/network/chat/Style.getFont ()Lnet/minecraft/network/chat/FontDescription;
      // 24: astore 6
      // 26: istore 4
      // 28: aload 6
      // 2a: iload 4
      // 2c: ifne 51
      // 2f: instanceof net/minecraft/network/chat/FontDescription$Resource
      // 32: ifeq 73
      // 35: goto 42
      // 38: ldc2_w -7622004729160863684
      // 3b: lload 2
      // 3c: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/l6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: aload 6
      // 44: goto 51
      // 47: ldc2_w -7622004729160863684
      // 4a: lload 2
      // 4b: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/l6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: checkcast net/minecraft/network/chat/FontDescription$Resource
      // 54: astore 5
      // 56: aload 5
      // 58: iload 4
      // 5a: ifne 81
      // 5d: getstatic net/minecraft/network/chat/FontDescription.DEFAULT Lnet/minecraft/network/chat/FontDescription$Resource;
      // 60: invokevirtual net/minecraft/network/chat/FontDescription$Resource.equals (Ljava/lang/Object;)Z
      // 63: ifeq 7f
      // 66: goto 73
      // 69: ldc2_w -7622004729160863684
      // 6c: lload 2
      // 6d: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/l6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: athrow
      // 73: aconst_null
      // 74: areturn
      // 75: ldc2_w -7622004729160863684
      // 78: lload 2
      // 79: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/l6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: athrow
      // 7f: aload 5
      // 81: invokevirtual net/minecraft/network/chat/FontDescription$Resource.id ()Lnet/minecraft/resources/Identifier;
      // 84: invokestatic a/sU.F (Lnet/minecraft/resources/Identifier;)La/D7;
      // 87: areturn
      // try (22 -> 27): 28 a/Pl
      // try (25 -> 33): 34 a/Pl
      // try (40 -> 46): 47 a/Pl
      // try (43 -> 53): 53 a/Pl
   }

   private static Style U(Object[] var0) {
      int var1 = (Integer)var0[2];
      OX var2 = (OX)var0[0];
      long var3 = (Long)var0[1];
      long var5 = (var3 << 16 | (long)var1 << 48 >>> 48) ^ a;
      long var7 = var5 ^ 71062881236208L;
      int var10000 = b<"ô">(3711512689736602201L, var5);
      Style var10001 = Style.EMPTY;
      Object[] var10005 = new Object[]{null, var2.h()};
      var10005[0] = var7;
      var10001 = var10001.withBold(M(var10005));
      var10005 = new Object[]{null, var2.Q()};
      var10005[0] = var7;
      var10001 = var10001.withItalic(M(var10005));
      var10005 = new Object[]{null, var2.m()};
      var10005[0] = var7;
      var10001 = var10001.withUnderlined(M(var10005));
      var10005 = new Object[]{null, var2.j()};
      var10005[0] = var7;
      var10001 = var10001.withStrikethrough(M(var10005));
      var10005 = new Object[]{null, var2.E()};
      var10005[0] = var7;
      Style var10 = var10001.withObfuscated(M(var10005));
      int var9 = var10000;

      label35: {
         label34: {
            try {
               var14 = var2;
               if (var9 != 0) {
                  break label35;
               }

               if (!var2.P()) {
                  break label34;
               }
            } catch (Pl var13) {
               throw b<"ô">(var13, 3711318768616428932L, var5);
            }

            var10 = var10.withColor(var2.tG());
         }

         var14 = var2;
      }

      D7 var11 = var14.bd();

      try {
         if (var11 == null) {
            return var10;
         }
      } catch (Pl var12) {
         throw b<"ô">(var12, 3711318768616428932L, var5);
      }

      return var10.withFont(new Resource(sU.X(var11)));
   }

   private static @Nullable Boolean M(Object[] var0) {
      boolean var1 = (Boolean)var0[1];
      long var2 = (Long)var0[0];
      var2 = a ^ var2;

      try {
         if (var1) {
            return Boolean.TRUE;
         }
      } catch (Pl var4) {
         throw b<"ô">(var4, -2471000843506304080L, var2);
      }

      return null;
   }

   static {
      a();
      long var0 = a ^ 10087625356535L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[2];
      int var5 = 0;
      String var6 = "\u0011<P9\u009fz\t\u0002VÍh3ìôËß";
      int var7 = "\u0011<P9\u009fz\t\u0002VÍh3ìôËß".length();
      byte var4 = 0;

      do {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         var10001 = var5++;
         long var10 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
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
         long var10004 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var14 = -1;
         var8[var10001] = var10004;
      } while (var4 < var7);

      b = var8;
      c = new ConcurrentHashMap();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 13918;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = c.get(var14);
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
      long var5 = b[var3];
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
      Object[] var9 = (Object[])d.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/l6", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = c.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/l6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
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
         case 0 -> 26;
         case 1 -> 48;
         case 2 -> 24;
         case 3 -> 63;
         case 4 -> 59;
         case 5 -> 2;
         case 6 -> 30;
         case 7 -> 15;
         case 8 -> 56;
         case 9 -> 61;
         case 10 -> 57;
         case 11 -> 3;
         case 12 -> 0;
         case 13 -> 13;
         case 14 -> 21;
         case 15 -> 19;
         case 16 -> 51;
         case 17 -> 9;
         case 18 -> 6;
         case 19 -> 32;
         case 20 -> 23;
         case 21 -> 27;
         case 22 -> 28;
         case 23 -> 36;
         case 24 -> 5;
         case 25 -> 1;
         case 26 -> 37;
         case 27 -> 14;
         case 28 -> 54;
         case 29 -> 53;
         case 30 -> 44;
         case 31 -> 49;
         case 32 -> 12;
         case 33 -> 46;
         case 34 -> 35;
         case 35 -> 39;
         case 36 -> 62;
         case 37 -> 25;
         case 38 -> 31;
         case 39 -> 4;
         case 40 -> 29;
         case 41 -> 58;
         case 42 -> 41;
         case 43 -> 16;
         case 44 -> 7;
         case 45 -> 45;
         case 46 -> 22;
         case 47 -> 40;
         case 48 -> 20;
         case 49 -> 18;
         case 50 -> 17;
         case 51 -> 43;
         case 52 -> 42;
         case 53 -> 10;
         case 54 -> 47;
         case 55 -> 55;
         case 56 -> 8;
         case 57 -> 11;
         case 58 -> 34;
         case 59 -> 60;
         case 60 -> 50;
         case 61 -> 52;
         case 62 -> 38;
         default -> 33;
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

   private static void a() {
      e[0] = "v8\r4";
      e[1] = "G\u0016b5";
      e[2] = "\u000eV\u0019w";
      e[3] = int.class;
      f[3] = "java/lang/Integer";
      e[4] = "\nU\u0011V|^\u0001Z\u0000\u0019\u001dP\nQ\u0004C";
      e[5] = "Q$#\u001b5\u0017X3- \"sF.%\u00191\u001eD4c 0\u0017Ds&M2\r\u0002J";
      e[6] = "\u0006[( Q\nYN?zo\"?\u001ax&\u0010\u0002\u0005\u0011%a\u0013{";
      e[7] = "\u007fP\u0003D9\\ E\u0014\u001e\u0007]F\u0011SBxT|\u001a\u000e\u0005{-";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, l6.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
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
            var12 = b(347087574348743L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(347087574348743L, 0L);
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
            var23 = b(347087574348743L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 164 && var8 != 'A' && var8 != 214 && var8 != 240) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'r') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 244) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 164) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'A') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 214) {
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
         throw new RuntimeException("a/l6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
