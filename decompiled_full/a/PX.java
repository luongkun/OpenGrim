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

public class PX {
   public static final int h;
   public static final int L;
   public static final int v;
   public static final int F;
   public static final int O;
   public static final int g;
   public static final int w;
   public static final int P;
   public static final int m;
   private static final long a = odd.Iu(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[55];
   private static final String[] f = new String[55];

   public static void D(int var0, int var1) {
      long var2 = a ^ 73701770345332L;
      long var4 = var2 ^ 89039146352165L;
      Object[] var10004 = new Object[]{null, null, var1};
      var10004[1] = var4;
      var10004[0] = var0;
      b<"k">(var10004, -1533623851192628983L, var2);
   }

   public static int o(Object var0, int var1, boolean var2, int var3, boolean var4, int var5) {
      long var6 = a ^ 99093938031753L;
      long var8 = var6 ^ 139359946263307L;
      Object var10 = G1.J(var0);
      int var10000 = G1.J(var10);
      int var10001 = G1.b(var10);
      int var10002 = CP1.Y(var0);
      Object[] var10010 = new Object[]{null, null, null, null, null, null, null, null, var8};
      var10010[7] = var5;
      var10010[6] = var4;
      var10010[5] = var3;
      var10010[4] = var2;
      var10010[3] = var1;
      var10010[2] = var10002;
      var10010[1] = var10001;
      var10010[0] = var10000;
      return b<"k">(var10010, 2110744590843766451L, var6);
   }

   public static int v(Object var0, int var1) {
      long var2 = a ^ 3684493148842L;
      long var4 = var2 ^ 119151249628240L;
      int var10000 = G1.J(var0);
      Object[] var10004 = new Object[]{null, null, var4};
      var10004[1] = var1;
      var10004[0] = var10000;
      return b<"k">(var10004, 1399500122170154346L, var2);
   }

   public static boolean A(Object var0, int[] var1) {
      long var2 = a ^ 106876707004221L;
      long var4 = var2 ^ 55468834379223L;
      int var10000 = G1.J(var0);
      Object[] var10004 = new Object[]{null, var4, var1};
      var10004[0] = var10000;
      return b<"k">(var10004, 1079401739692256596L, var2);
   }

   public static boolean I(Object var0, int var1) {
      long var2 = a ^ 28119356849775L;
      long var4 = var2 ^ 87107255904602L;
      int var10000 = G1.J(var0);
      Object[] var10004 = new Object[]{null, null, var4};
      var10004[1] = var1;
      var10004[0] = var10000;
      return b<"k">(var10004, 8046634568914932007L, var2);
   }

   public static boolean l(int[] var0) {
      long var1 = a ^ 128252641499476L;
      long var3 = var1 ^ 32651647572472L;
      return b<"k">(new Object[]{var3, var0}, -8604438895810769409L, var1);
   }

   public static boolean g(int[] var0) {
      long var1 = a ^ 7000681521190L;
      long var3 = var1 ^ 66464913976853L;
      return b<"k">(new Object[]{var0, var3}, 8209968266050327782L, var1);
   }

   public static boolean E(Object var0, int var1, int var2) {
      long var3 = a ^ 64828854940610L;
      long var5 = var3 ^ 96800998703704L;
      Object var7 = G1.J(var0);
      int var10001 = G1.J(var7);
      int var10002 = G1.b(var7);
      int var10003 = CP1.Y(var0);
      Object[] var10007 = new Object[]{null, null, null, null, null, var2};
      var10007[4] = var1;
      var10007[3] = var10003;
      var10007[2] = var10002;
      var10007[1] = var10001;
      var10007[0] = var5;
      return b<"k">(var10007, 7063098738250251318L, var3);
   }

   public static int y(Object var0, int var1, int[] var2) {
      long var3 = a ^ 123416596411366L;
      long var5 = var3 ^ 32424617944883L;
      Object var7 = G1.J(var0);
      int var10000 = G1.J(var7);
      int var10001 = G1.b(var7);
      int var10002 = CP1.Y(var0);
      Object[] var10007 = new Object[]{null, null, null, null, var1, var2};
      var10007[3] = var5;
      var10007[2] = var10002;
      var10007[1] = var10001;
      var10007[0] = var10000;
      return b<"k">(var10007, -6763522146674745198L, var3);
   }

   public static int J(Object var0, int var1, long var2, int[] var4) {
      long var5 = a ^ 59874335749646L;
      long var7 = var5 ^ 89715160671605L;
      Object var9 = G1.J(var0);
      int var10000 = G1.J(var9);
      int var10001 = G1.b(var9);
      int var10002 = CP1.Y(var0);
      Object[] var10008 = new Object[]{null, null, null, null, null, var7, var4};
      var10008[4] = var2;
      var10008[3] = var1;
      var10008[2] = var10002;
      var10008[1] = var10001;
      var10008[0] = var10000;
      return b<"k">(var10008, -6356259299735365944L, var5);
   }

   public static boolean Y(int var0) {
      long var1 = a ^ 137454595926251L;
      long var3 = var1 ^ 120036257555681L;
      Object[] var10003 = new Object[]{null, var3};
      var10003[0] = var0;
      return b<"k">(var10003, 4118996334124065688L, var1);
   }

   public static boolean K(int var0) {
      long var1 = a ^ 55985047581121L;
      long var3 = var1 ^ 113416447305454L;
      Object[] var10003 = new Object[]{null, var0};
      var10003[0] = var3;
      return b<"k">(var10003, 6919573980726098276L, var1);
   }

   public static int t(Object var0, int[] var1) {
      long var2 = a ^ 79114947116138L;
      long var4 = var2 ^ 73072142720891L;
      Object[] var10004 = new Object[]{null, G1.J(var0), var1};
      var10004[0] = var4;
      return b<"k">(var10004, 7903770611992949869L, var2);
   }

   public static int R(int[] var0) {
      long var1 = a ^ 64468250074249L;
      long var3 = var1 ^ 22529833804752L;
      return b<"k">(new Object[]{var0, var3}, -3653061121530308592L, var1);
   }

   public static int A(int[] var0) {
      long var1 = a ^ 12447708182908L;
      long var3 = var1 ^ 115639650372882L;
      return b<"k">(new Object[]{var3, var0}, -6287195956644013619L, var1);
   }

   public static int e(Object var0, int var1, wb var2, OS var3, wb var4, double[] var5) {
      long var6 = a ^ 78000958498527L;
      long var8 = var6 ^ 52148641400036L;
      var5[0] = var2.Ih();
      var5[1] = var2.I5();
      var5[2] = var3.yg().F();
      var5[3] = var3.BI().rs();
      var5[4] = var3.co();
      var5[5] = var4.Ih();
      int var10000 = b<"k">(-5253301506283170618L, var6);
      var5[a<"p">(3876, 8617720073058588241L ^ var6)] = var4.I5();
      int var10 = var10000;

      try {
         var10000 = G1.J(var0);
         int var10001 = CP1.Y(var0);
         Object[] var10007 = new Object[]{null, null, null, null, var3.yg().o(), var5};
         var10007[3] = var1;
         var10007[2] = var8;
         var10007[1] = var10001;
         var10007[0] = var10000;
         var10000 = b<"k">(var10007, -5251912599167276575L, var6);
         if (b<"k">(-5252900803892470892L, var6)) {
            b<"k">(++var10, -5252974076421701705L, var6);
         }

         return var10000;
      } catch (Pl var11) {
         throw b<"k">(var11, -5252739514104677428L, var6);
      }
   }

   public static long A(double[] var0, int[] var1) {
      long var2 = a ^ 7205225662363L;
      long var4 = var2 ^ 85442365299900L;
      return b<"k">(new Object[]{var0, var1, var4}, 6222974062298151990L, var2);
   }

   public static int V(long var0) {
      long var2 = a ^ 119298400600537L;
      return (int)(var0 >>> a<"p">(12770, 6693572147087609748L ^ var2));
   }

   public static int r(long var0) {
      return (int)var0;
   }

   public static boolean q(Object var0) {
      long var1 = a ^ 69161721455049L;
      long var3 = var1 ^ 45466174576772L;
      Object[] var10003 = new Object[]{null, G1.J(var0)};
      var10003[0] = var3;
      return b<"k">(var10003, 3462185082848978772L, var1);
   }

   public static void J() {
      long var0 = a ^ 50087906905039L;
      long var2 = var0 ^ 111563707531708L;
      b<"k">(new Object[]{var2}, -2734823560092816474L, var0);
   }

   public static wb f(wb var0, CFl var1, double var2, double var4) {
      long var6 = a ^ 15852929845431L;
      long var8 = var6 ^ 57391203614703L;
      double[] var10000 = new double[a<"p">(3876, 8617640247045781561L ^ var6)];
      var10000[0] = var0.Ih();
      var10000[1] = var0.I5();
      var10000[2] = var1.vm();
      var10000[3] = var1.vI();
      var10000[4] = var2;
      var10000[5] = var4;
      double[] var10 = var10000;

      try {
         if (b<"k">(new Object[]{var10, var8}, 6446185923883683824L, var6)) {
            return new wb(var10[0], var10[1]);
         }
      } catch (Pl var11) {
         throw b<"k">(var11, 6445440137941554596L, var6);
      }

      return var0;
   }

   public static int k(int var0) {
      return var0 & 3;
   }

   public static boolean S(int param0, int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/PX.a J
      // 03: ldc2_w 84608612253539
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -1249000005276728694
      // 0b: lload 2
      // 0c: invokedynamic k (JJ)I bsm=a/PX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: iload 0
      // 14: iload 4
      // 16: ifne 3d
      // 19: bipush 1
      // 1a: bipush 2
      // 1b: iload 1
      // 1c: iadd
      // 1d: ishl
      // 1e: iand
      // 1f: ifeq 40
      // 22: goto 2f
      // 25: ldc2_w -1250154343570955664
      // 28: lload 2
      // 29: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/PX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: bipush 1
      // 30: goto 3d
      // 33: ldc2_w -1250154343570955664
      // 36: lload 2
      // 37: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/PX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: goto 41
      // 40: bipush 0
      // 41: ireturn
      // try (8 -> 18): 19 a/Pl
      // try (11 -> 24): 25 a/Pl
   }

   public static boolean o(int param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/PX.a J
      // 03: ldc2_w 139726344845517
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -6265984853557277996
      // 0b: lload 1
      // 0c: invokedynamic k (JJ)I bsm=a/PX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: iload 0
      // 13: iload 3
      // 14: ifeq 43
      // 17: sipush 11396
      // 1a: ldc2_w 4483263120962399209
      // 1d: lload 1
      // 1e: lxor
      // 1f: invokedynamic p (IJ)I bsm=a/PX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: iand
      // 25: ifeq 46
      // 28: goto 35
      // 2b: ldc2_w -6266551243768076834
      // 2e: lload 1
      // 2f: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/PX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: bipush 1
      // 36: goto 43
      // 39: ldc2_w -6266551243768076834
      // 3c: lload 1
      // 3d: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/PX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: goto 47
      // 46: bipush 0
      // 47: ireturn
      // try (8 -> 18): 19 a/Pl
      // try (11 -> 24): 25 a/Pl
   }

   public static boolean i(int param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/PX.a J
      // 03: ldc2_w 80420155434876
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -669438977865016683
      // 0b: lload 1
      // 0c: invokedynamic k (JJ)I bsm=a/PX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: iload 0
      // 13: iload 3
      // 14: ifne 43
      // 17: sipush 12770
      // 1a: ldc2_w 6693613223953656113
      // 1d: lload 1
      // 1e: lxor
      // 1f: invokedynamic p (IJ)I bsm=a/PX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: iand
      // 25: ifeq 46
      // 28: goto 35
      // 2b: ldc2_w -668350337538475409
      // 2e: lload 1
      // 2f: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/PX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: bipush 1
      // 36: goto 43
      // 39: ldc2_w -668350337538475409
      // 3c: lload 1
      // 3d: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/PX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: goto 47
      // 46: bipush 0
      // 47: ireturn
      // try (8 -> 18): 19 a/Pl
      // try (11 -> 24): 25 a/Pl
   }

   public static int H(int var0) {
      return var0 >> 1;
   }

   public static boolean c(int param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/PX.a J
      // 03: ldc2_w 6373115200454
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 5909220953688076767
      // 0b: lload 1
      // 0c: invokedynamic k (JJ)I bsm=a/PX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: iload 0
      // 13: iload 3
      // 14: ifeq 37
      // 17: bipush 1
      // 18: iand
      // 19: ifeq 3a
      // 1c: goto 29
      // 1f: ldc2_w 5909784870011870933
      // 22: lload 1
      // 23: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/PX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: athrow
      // 29: bipush 1
      // 2a: goto 37
      // 2d: ldc2_w 5909784870011870933
      // 30: lload 1
      // 31: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/PX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: goto 3b
      // 3a: bipush 0
      // 3b: ireturn
      // try (8 -> 14): 15 a/Pl
      // try (11 -> 20): 21 a/Pl
   }

   static {
      a();
      long var0 = a ^ 88411179883914L;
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
      String var6 = " \u0004Æ·,~ûÐ\u0012¤vBµ\u008b\r\u0016Îd\u0004>\u001a\u008a\u008fÈ¡@)½s]±nÿe\n±Û\n±7\u0007Äòyú\u00ad¹gI»#\u0019³a¤*6\u0007¡Y;\u0018:[¢\u0097¡V@\u0081\u009bÙ";
      int var7 = " \u0004Æ·,~ûÐ\u0012¤vBµ\u008b\r\u0016Îd\u0004>\u001a\u008a\u008fÈ¡@)½s]±nÿe\n±Û\n±7\u0007Äòyú\u00ad¹gI»#\u0019³a¤*6\u0007¡Y;\u0018:[¢\u0097¡V@\u0081\u009bÙ"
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
                     b = var8;
                     c = new ConcurrentHashMap();
                     m = a<"p">(15238, var0 ^ 6556997108058806690L);
                     L = a<"p">(11827, var0 ^ 6159119311071530001L);
                     g = a<"p">(9363, var0 ^ 6915337027441411762L);
                     h = a<"p">(9951, var0 ^ 2752276689725113596L);
                     F = a<"p">(9363, var0 ^ 6915337027441411762L);
                     v = a<"p">(2659, var0 ^ 7847933179295230020L);
                     w = a<"p">(6811, var0 ^ 1971855791945971901L);
                     O = a<"p">(29827, var0 ^ 6574905671119673003L);
                     P = a<"p">(29063, var0 ^ 4135543478453408684L);
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "â\u0003ÅÒ\u008e\u009arìm¹X¤ÅL\u00ad ";
                  var7 = "â\u0003ÅÒ\u008e\u009arìm¹X¤ÅL\u00ad ".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 11878;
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
         throw new RuntimeException("a/PX", var15);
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
         throw new RuntimeException("a/PX" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 32;
         case 1 -> 34;
         case 2 -> 55;
         case 3 -> 31;
         case 4 -> 29;
         case 5 -> 7;
         case 6 -> 62;
         case 7 -> 45;
         case 8 -> 63;
         case 9 -> 23;
         case 10 -> 9;
         case 11 -> 58;
         case 12 -> 54;
         case 13 -> 60;
         case 14 -> 22;
         case 15 -> 36;
         case 16 -> 27;
         case 17 -> 40;
         case 18 -> 5;
         case 19 -> 41;
         case 20 -> 38;
         case 21 -> 44;
         case 22 -> 14;
         case 23 -> 48;
         case 24 -> 59;
         case 25 -> 56;
         case 26 -> 21;
         case 27 -> 47;
         case 28 -> 53;
         case 29 -> 18;
         case 30 -> 4;
         case 31 -> 2;
         case 32 -> 6;
         case 33 -> 61;
         case 34 -> 10;
         case 35 -> 1;
         case 36 -> 25;
         case 37 -> 19;
         case 38 -> 57;
         case 39 -> 50;
         case 40 -> 12;
         case 41 -> 24;
         case 42 -> 28;
         case 43 -> 51;
         case 44 -> 43;
         case 45 -> 20;
         case 46 -> 11;
         case 47 -> 33;
         case 48 -> 37;
         case 49 -> 49;
         case 50 -> 26;
         case 51 -> 52;
         case 52 -> 0;
         case 53 -> 42;
         case 54 -> 39;
         case 55 -> 3;
         case 56 -> 30;
         case 57 -> 13;
         case 58 -> 15;
         case 59 -> 16;
         case 60 -> 46;
         case 61 -> 8;
         case 62 -> 17;
         default -> 35;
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
      e[0] = "m\u0017\u0001\u0011";
      e[1] = int.class;
      f[1] = "java/lang/Integer";
      e[2] = "\u0004\u007f\u0000e";
      e[3] = ".\u001aYW";
      e[4] = "*~2\u001f";
      e[5] = "f \u0017\u0003\u001b\f\u0013\u0000\u001c\f\nCr\u000e\u0017\u0007\u000e\u0019\u0006";
      e[6] = long.class;
      f[6] = "java/lang/Long";
      e[7] = "\u0019^sB4,l~xM%c\rpsF!9y";
      e[8] = boolean.class;
      f[8] = "java/lang/Boolean";
      e[9] = "\u0017\u000bG_jeb+LP{*\u0003%G[\u007fpw";
      e[10] = "Jj/l\u001b\u001a?J$c\nU^D/h\u000e\u000f*";
      e[11] = "\"`v\b*\u0005W@}\u0007;J6Nv\f?\u0010B";
      e[12] = "\u0011F]\u0017y2dfV\u0018h}\u0005h]\u0013l'q";
      e[13] = ")'H(6^\\\u0007C''\u0011=\tH,#KI";
      e[14] = "~?=\u0004\u0017z\u000b\u001f6\u000b\u00065j\u0011=\u0000\u0002o\u001e";
      e[15] = "afrP,%\u0014Fy_=juHrT90\u0001";
      e[16] = "2C\u001a\u000es=Gc\u0011\u0001br&m\u001a\nf(R";
      e[17] = "fy&(V>\u0013Y-'GqrW&,C+\u0006";
      e[18] = "o\u000e16pG\u001a.:9a\b{ 12eR\u000f";
      e[19] = "Pn]\u001aR\u001c%NV\u0015CSD@]\u001eG\t0";
      e[20] = void.class;
      f[20] = "java/lang/Void";
      e[21] = "E|\f=\u0014F0\\\u00072\u0005\tQR\f9\u0001S%";
      e[22] = "'e?W!cRE4X0,3K?S4vG";
      e[23] = "@(\u0003\u0011cB5\b\b\u001er\rT\u0006\u0003\u0015vW ";
      e[24] = "u\u001f4(\u001c\u0016\u0000??'\rYa14,\t\u0003\u0015";
      e[25] = "JHuz_\u0005?h~uNJ^fu~J\u0010*";
      e[26] = "\rjx\u0016";
      e[27] = "`J11/o\u0015j:>> td15:z\u0000";
      e[28] = "\u0013\u0012Ji)^f2Af8\u0011\u0007<Jm<Ks";
      e[29] = "{S8f;}p\\))Zs{W-s";
      e[30] = "e>:K\n\u001b&={W:=^ej\u001fA\u0013:mr\u0012\u0003~`;hAXA16rG:";
      e[31] = "\n_2e)\"N\u001cy\u0007\u0000\u001f\r\u001a-}\u007f%S\u00169:@";
      e[32] = "6j\u001eCE\u0002ui__u'\r1N\u0017\u000e\ni9V\u001aLg4oK\\J]jc_\u001bu";
      e[33] = "`:AC\u0016\n#9\u0000_&\u001f[a\u0011\u0017]\u0002?i\t\u001a\u001foe?\u0013IDP42\tO&";
      e[34] = "4N=p_\\n\u0007?a0\fUA\u007fo_\u000ej\u0010ruYl";
      e[35] = "\u00020E\u0013\u0012=Fs\u000eq8\u0000\u0005uZ\u000bD:[yNL{m\u0005#\u0002M\u000b?\u00047Fq";
      e[36] = "\u0006CEkF\u0011E@\u0004wv.=\u0018\u0015?\r\u0019Y\u0010\r2Ot\u0003F\u0017a\u0014KRK\rgv";
      e[37] = "/'YVj\fl$\u0018JZ&\u0014|\t\u0002!\u0004pt\u0011\u000fci(~\u0004N*\u0017f#\n\u0003Z";
      e[38] = "I2)c\u0017b\n1h\u007f'zriy7\\j\u0016aa:\u001e\u0007L7{iE8\u001d:ao'";
      e[39] = "dp\u00064L\b 3MVw5c5\u0019,\u001a\u000f=9\rk%";
      e[40] = "\u001dFXit\u001f^E\u0019uD\u0002&\u001d\b=?\u0017B\u0015\u00100}z\u001fC\rv{@AO\u00191D";
      e[41] = "M\u00047kp<\u000e\u0007vw@\bv_g?;4\u0012W\u007f2yYH\u0001ea\"f\u0019\f\u007fg@";
      e[42] = "\u0010a>a\u0018 Sb\u007f}(\u0007+:n5S(O2v8\u0011E\u0012dk~\u0017\u007fLh\u007f9(";
      e[43] = "}IGS[J>J\u0006OkWF\u0012\u0017\u0007\u0010B\"\u001a\u000f\nR/+I\u001d\u000bW_yH\tOk";
      e[44] = "fS%t)[%Pdh\u0019S]\bu bS9\u0000m- >cVw~{\u00012[mx\u0019";
      e[45] = "{D\u0016|mg8GW`]E@\u001fF(&o$\u0017^%d\u0002yACcb8'MW$]";
      e[46] = "T\u00027LB}\u0017\u0001vPr\u007foYg\u0018\tu\u000bQ\u007f\u0015K\u0018V\u0007bSM\"\b\u000bv\u0014r";
      e[47] = "_\u000b{~N:\u0001\u0003$>w\"fCw6Gs\bI'nHK\\\u0010'?O%V@\u007f0w";
      e[48] = "\\\u001e*,\u001f7\u001f\u001dk0/<gEzxT?\u0003Mbu\u0016R^\u001b\u007f3\u0010h\u0000\u0017kt/";
      e[49] = "\u0003gW]#\u001a@d\u0016A\u001388<\u0007\th\u0012\\4\u001f\u0004*\u007f\u0006b\u0005Wq@Wo\u001fQ\u0013";
      e[50] = "\u001cg=8iA_d|$YA'<ml\"IC4ua`$\u0019bo2;\u001bHou4Y";
      e[51] = "_D5\u0019\u001eC\u001cGt\u0005.Yd\u001feMUK\u0000\u0017}@\u0017&ZAg\u0013L\u0019\u000bL}\u0015.";
      e[52] = "2vR\u001f)\u0010qu\u0013\u0003\u0019\u0018\t-\u0002Kb\u0018m%\u001aF udv\bG%\u00056w\u001c\u0003\u0019";
      e[53] = "bd\u0004\u001f\u0012*!gE\u0003\"1Y?TKY\"=7LF\u001bO`aQ\u0000\u001du>mEG\"";
      e[54] = "g/B[N\u001e$,\u0003G~#\\t\u0012\u000f\u0005\u00168|\n\u0002G{e*\u0017DAA;&\u0003\u0003~";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, PX.class.getClassLoader());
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
            var12 = b(2078518572787788L, 0L);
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
            var23 = b(2078518572787788L, 0L);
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
            var23 = b(2078518572787788L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 224 && var8 != 181 && var8 != 227 && var8 != 229) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'a') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'k') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 224) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 181) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 227) {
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
         throw new RuntimeException("a/PX" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
