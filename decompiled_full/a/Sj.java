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
import org.jspecify.annotations.Nullable;

public class Sj extends Ss {
   private static final int X;
   private @Nullable yR g;
   private @Nullable String G;
   private int I;
   private static int[] L;
   private static final long a = odd.ZL(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final ConcurrentMap f;
   private static final Map h;
   private static final Object[] i = new Object[26];
   private static final String[] l = new String[26];

   public Sj() {
      long var1 = a ^ 25128949219123L;
      super();
      this.I = b<"a">(10185, 755535031010205358L ^ var1);
   }

   public Sj A(@Nullable yR var1) {
      long var2 = a ^ 831632046741L;
      return d<"J">(this, var1, -1, 7600341770013541738L, var2);
   }

   public Sj o(@Nullable yR param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Sj.a J
      // 03: ldc2_w 50403459142276
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -9121540308309523928
      // 0b: lload 3
      // 0c: invokedynamic B (JJ)[I bsm=a/Sj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: aload 1
      // 14: aload 5
      // 16: ifnull 40
      // 19: aload 0
      // 1a: getfield a/Sj.g La/yR;
      // 1d: if_acmpeq c1
      // 20: goto 2d
      // 23: ldc2_w -9121859024516887818
      // 26: lload 3
      // 27: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/Sj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: athrow
      // 2d: aload 0
      // 2e: aload 1
      // 2f: putfield a/Sj.g La/yR;
      // 32: aload 1
      // 33: goto 40
      // 36: ldc2_w -9121859024516887818
      // 39: lload 3
      // 3a: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/Sj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: aload 5
      // 42: ifnull 65
      // 45: ifnonnull 64
      // 48: goto 55
      // 4b: ldc2_w -9121859024516887818
      // 4e: lload 3
      // 4f: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/Sj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: ldc ""
      // 57: goto 6e
      // 5a: ldc2_w -9121859024516887818
      // 5d: lload 3
      // 5e: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/Sj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: aload 1
      // 65: ldc2_w -9121738906276176801
      // 68: lload 3
      // 69: invokedynamic J (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/Sj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: astore 6
      // 70: aload 0
      // 71: aload 6
      // 73: aload 5
      // 75: ifnull ba
      // 78: sipush 607
      // 7b: ldc2_w 1358307829056239028
      // 7e: lload 3
      // 7f: lxor
      // 80: invokedynamic t (IJ)Ljava/lang/String; bsm=a/Sj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 88: ifeq bd
      // 8b: goto 98
      // 8e: ldc2_w -9121859024516887818
      // 91: lload 3
      // 92: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/Sj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: athrow
      // 98: aload 6
      // 9a: sipush 607
      // 9d: ldc2_w 1358307829056239028
      // a0: lload 3
      // a1: lxor
      // a2: invokedynamic t (IJ)Ljava/lang/String; bsm=a/Sj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: invokevirtual java/lang/String.length ()I
      // aa: invokevirtual java/lang/String.substring (I)Ljava/lang/String;
      // ad: goto ba
      // b0: ldc2_w -9121859024516887818
      // b3: lload 3
      // b4: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/Sj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9: athrow
      // ba: goto be
      // bd: aconst_null
      // be: putfield a/Sj.G Ljava/lang/String;
      // c1: aload 0
      // c2: iload 2
      // c3: putfield a/Sj.I I
      // c6: aload 0
      // c7: areturn
      // try (8 -> 14): 15 a/Pl
      // try (11 -> 23): 24 a/Pl
      // try (28 -> 31): 32 a/Pl
      // try (30 -> 38): 38 a/Pl
      // try (47 -> 58): 59 a/Pl
      // try (51 -> 71): 72 a/Pl
   }

   @Override
   protected boolean F(_F param1, ME param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Sj.a J
      // 03: ldc2_w 52304608223255
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 8357208866393239739
      // 0b: lload 3
      // 0c: invokedynamic B (JJ)[I bsm=a/Sj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/Sj.g La/yR;
      // 15: astore 6
      // 17: astore 5
      // 19: aload 6
      // 1b: ifnonnull 2a
      // 1e: bipush 0
      // 1f: ireturn
      // 20: ldc2_w 8357458016952006757
      // 23: lload 3
      // 24: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/Sj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: getfield a/Sj.G Ljava/lang/String;
      // 2e: aload 5
      // 30: ifnull 7a
      // 33: ifnull 6f
      // 36: goto 43
      // 39: ldc2_w 8357458016952006757
      // 3c: lload 3
      // 3d: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/Sj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: ldc2_w 8357364449618731324
      // 46: lload 3
      // 47: invokedynamic B (JJ)La/ia; bsm=a/Sj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: ldc2_w 8356731295807592005
      // 4f: lload 3
      // 50: invokedynamic J (Ljava/lang/Object;JJ)La/pX; bsm=a/Sj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: aload 0
      // 56: getfield a/Sj.G Ljava/lang/String;
      // 59: ldc2_w 8356807169392758521
      // 5c: lload 3
      // 5d: invokedynamic J (Ljava/lang/Object;Ljava/lang/Object;JJ)La/yZ; bsm=a/Sj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: goto c1
      // 65: ldc2_w 8357458016952006757
      // 68: lload 3
      // 69: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/Sj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: aload 6
      // 71: ldc2_w 8357010261959028428
      // 74: lload 3
      // 75: invokedynamic J (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/Sj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: sipush 27997
      // 7d: ldc2_w 5300346445204711462
      // 80: lload 3
      // 81: lxor
      // 82: invokedynamic t (IJ)Ljava/lang/String; bsm=a/Sj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 8a: ifeq c0
      // 8d: ldc2_w 8357364449618731324
      // 90: lload 3
      // 91: invokedynamic B (JJ)La/ia; bsm=a/Sj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: ldc2_w 8357137705448630181
      // 99: lload 3
      // 9a: invokedynamic J (Ljava/lang/Object;JJ)La/HD; bsm=a/Sj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f: aload 6
      // a1: ldc2_w 8357010261959028428
      // a4: lload 3
      // a5: invokedynamic J (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/Sj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: ldc2_w 8357333823102134927
      // ad: lload 3
      // ae: invokedynamic J (Ljava/lang/Object;Ljava/lang/Object;JJ)La/yZ; bsm=a/Sj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: goto c1
      // b6: ldc2_w 8357458016952006757
      // b9: lload 3
      // ba: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/Sj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf: athrow
      // c0: aconst_null
      // c1: astore 7
      // c3: aload 5
      // c5: ifnull fb
      // c8: aload 7
      // ca: ifnonnull e6
      // cd: goto da
      // d0: ldc2_w 8357458016952006757
      // d3: lload 3
      // d4: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/Sj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d9: athrow
      // da: bipush 0
      // db: ireturn
      // dc: ldc2_w 8357458016952006757
      // df: lload 3
      // e0: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/Sj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e5: athrow
      // e6: aload 2
      // e7: aload 7
      // e9: fconst_0
      // ea: fconst_0
      // eb: fconst_1
      // ec: fconst_1
      // ed: aload 0
      // ee: getfield a/Sj.I I
      // f1: ldc2_w 8357086135118010137
      // f4: lload 3
      // f5: invokedynamic J (Ljava/lang/Object;Ljava/lang/Object;FFFFIJJ)La/ME; bsm=a/Sj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // fa: pop
      // fb: bipush 1
      // fc: ireturn
      // try (11 -> 15): 15 a/Pl
      // try (19 -> 24): 25 a/Pl
      // try (23 -> 41): 41 a/Pl
      // try (49 -> 70): 70 a/Pl
      // try (76 -> 80): 81 a/Pl
      // try (78 -> 87): 87 a/Pl
   }

   @Override
   public String toString() {
      long var1 = a ^ 84057794236500L;
      return a<"t">(29951, 4555411112991211973L ^ var1) + this.g;
   }

   public static void g(int[] var0) {
      L = var0;
   }

   public static int[] Z() {
      return L;
   }

   static {
      long var20 = a ^ 89454686003206L;
      b();
      int[] var10000 = new int[5];
      d<"B">(var10000, -869807804674023363L, var20);
      Cipher var11;
      Cipher var23 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var23.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[3];
      int var16 = 0;
      String var15 = "AÈã .×.RÞÆ\u0081È\u008b¿û¾\u00180¦Ãª\u0084\u009dè.\u0083þöÂ½v+Õø}pn=®ã\u0013 \u0010t\u009a\u008e\u0018\fh°\u0083}Ò£&ïú¯\u0086ê\bL=\u007f÷34ð\u008cü\f×¡`";
      int var17 = "AÈã .×.RÞÆ\u0081È\u008b¿û¾\u00180¦Ãª\u0084\u009dè.\u0083þöÂ½v+Õø}pn=®ã\u0013 \u0010t\u009a\u008e\u0018\fh°\u0083}Ò£&ïú¯\u0086ê\bL=\u007f÷34ð\u008cü\f×¡`"
         .length();
      char var14 = 16;
      int var13 = -1;

      while (true) {
         byte[] var19 = var11.doFinal(var15.substring(++var13, var13 + var14).getBytes("ISO-8859-1"));
         String var28 = a(var19).intern();
         int var10001 = -1;
         var18[var16++] = var28;
         if ((var13 += var14) >= var17) {
            b = var18;
            c = new ConcurrentHashMap();
            h = new HashMap(13);
            Cipher var0;
            Cipher var24 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
            }

            var24.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[2];
            int var3 = 0;
            String var4 = "¥1Ï¿¡í05øÿ\u0003\bÍ¤Lx";
            int var5 = "¥1Ï¿¡í05øÿ\u0003\bÍ¤Lx".length();
            byte var2 = 0;

            do {
               var10001 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
               var10001 = var3++;
               long var8 = (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L;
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
               long var10004 = (var10[0] & 255L) << 56
                  | (var10[1] & 255L) << 48
                  | (var10[2] & 255L) << 40
                  | (var10[3] & 255L) << 32
                  | (var10[4] & 255L) << 24
                  | (var10[5] & 255L) << 16
                  | (var10[6] & 255L) << 8
                  | var10[7] & 255L;
               byte var32 = -1;
               var6[var10001] = var10004;
            } while (var2 < var5);

            e = var6;
            f = new ConcurrentHashMap();
            X = b<"a">(18258, var20 ^ 4508997018431545601L);
            return;
         }

         var14 = var15.charAt(var13);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 30342;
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
         throw new RuntimeException("a/Sj", var11);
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
         throw new RuntimeException("a/Sj" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 21949;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = f.get(var14);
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
         throw new RuntimeException("a/Sj", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = f.putIfAbsent(var14, var17);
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

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Sj" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      }

      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 44;
         case 1 -> 27;
         case 2 -> 1;
         case 3 -> 5;
         case 4 -> 49;
         case 5 -> 17;
         case 6 -> 26;
         case 7 -> 19;
         case 8 -> 45;
         case 9 -> 29;
         case 10 -> 7;
         case 11 -> 56;
         case 12 -> 35;
         case 13 -> 33;
         case 14 -> 25;
         case 15 -> 0;
         case 16 -> 2;
         case 17 -> 58;
         case 18 -> 47;
         case 19 -> 28;
         case 20 -> 46;
         case 21 -> 6;
         case 22 -> 43;
         case 23 -> 4;
         case 24 -> 63;
         case 25 -> 22;
         case 26 -> 3;
         case 27 -> 21;
         case 28 -> 8;
         case 29 -> 23;
         case 30 -> 32;
         case 31 -> 50;
         case 32 -> 9;
         case 33 -> 57;
         case 34 -> 18;
         case 35 -> 42;
         case 36 -> 55;
         case 37 -> 59;
         case 38 -> 15;
         case 39 -> 62;
         case 40 -> 61;
         case 41 -> 40;
         case 42 -> 41;
         case 43 -> 38;
         case 44 -> 39;
         case 45 -> 48;
         case 46 -> 37;
         case 47 -> 14;
         case 48 -> 31;
         case 49 -> 52;
         case 50 -> 36;
         case 51 -> 16;
         case 52 -> 30;
         case 53 -> 11;
         case 54 -> 60;
         case 55 -> 54;
         case 56 -> 13;
         case 57 -> 24;
         case 58 -> 53;
         case 59 -> 51;
         case 60 -> 10;
         case 61 -> 34;
         case 62 -> 20;
         default -> 12;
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

      l[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      i[0] = "H~[$";
      i[1] = ":w";
      i[2] = void.class;
      l[2] = "java/lang/Void";
      i[3] = "*+)+";
      i[4] = "\bOfi";
      i[5] = "#b59k|(m$v\u0016d;j-?";
      i[6] = "\tJ\u001f\u0014";
      i[7] = "D)/_";
      i[8] = float.class;
      l[8] = "java/lang/Float";
      i[9] = int.class;
      l[9] = "java/lang/Integer";
      i[10] = "W\rZV";
      i[11] = "5\u001b6i";
      i[12] = "\rB>8";
      i[13] = "\u0002{";
      i[14] = "\\V(xBBWY97#L\\R=m";
      i[15] = "]\u000e3\t\u0005\u0011Z^=1\u0013(V\u0000dM\rD\u0016\u0013hU|\u0011\u001c\u000ebP\u0017\u0019\u0005]$1";
      i[16] = "\u001d)Xs\u0000zK\"\u00059|\\'i\u00133\rfG?\u0018nG\u001a";
      i[17] = "f \f\\+-$-\u0007]\u0013\u0017]uQWm#a0\u0005U#Qa\"\u0000\u0002.=cyRK\u0013";
      i[18] = "[\u000b+nBC\\[%V\\z^W;,]\u000b\u000bX0/;D\u001d\f}2G\u0019]\u0007-V\u0001\u0017\u000b^8o\u0006G\u0005f";
      i[19] = "\u0005gUI\u000e3\u00027[q\u001e\n\u000fdDK\u001ajYgQIw:Qq\u0005\u001c\u0017lRd\u0007q";
      i[20] = "C\buK\u000b8\u0010\u0017}\u00120\u0004~Uz\u001d\b`\u0012W!OA]C\u0010 \u000eH\"\u0011\u0014)\u000b0`\u0007Xk\fO2\u0003Qnt\r$O\u0013i\u000b_ F\u0016\u0011IIl\u0004\u0011n\u001bMe\u0001i/\bZa\u001a\u0015rHQ1~Tp\u0010\u000ff\u001b\u0007o\u0018V]";
      i[21] = "N\u0002@ob|\u001b\rKl\u0004o!3\u0006-is\u0003\u000fCyk=q";
      i[22] = "h^#$<:o\u000e-\u001c\u0017\u0003cPt`4o#CxxE";
      i[23] = "6;\u0015\u0013\u0000N`0HY|U\fzM\u0007\u001a\u0016p8@\f\u001b.";
      i[24] = "\u0004K\t9\u000b\u0019Z\f\u0004!a\u001b4I\u00010\u001f\u000f\b\fU2Q}\b\u001ePe\\\u0011\nE\u0002,a";
      i[25] = "\fO}sidZD 9\u0015G6\u0005r2qnR[5?i\u0004";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4], false, Sj.class.getClassLoader());
            i[var4] = var5;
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = l[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            i[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  i[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(1006529389269477L, 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = l[var4];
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
            i[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(1006529389269477L, 0L);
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
                  i[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(1006529389269477L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 242 && var8 != 'n' && var8 != 'j' && var8 != 218) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'J') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'B') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 242) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'n') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'j') {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Sj" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
