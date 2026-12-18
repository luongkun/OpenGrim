package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class cn implements tb<CFv> {
   private static int Z;
   private final WJ U;
   private volatile @Nullable Re I;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] f;

   public cn(WJ var1) {
      this.U = Objects.requireNonNull(var1, null);
   }

   public native void t(@Nullable Re var1);

   public native CFv T(y8 var1);

   public native void e(M var1, CFv var2);

   @Override
   public native void X();

   @Override
   public native boolean d();

   private static native int l(yV var0);

   private static native @Nullable sG w(y8 var0, wX var1);

   private static boolean a(i9 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/cn.a J
      // 03: ldc2_w 100122412722204
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 9035394954940021121
      // 0b: lload 1
      // 0c: invokedynamic å (JJ)Z bsm=a/cn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: invokestatic a/jw.h (La/i9;)Z
      // 16: iload 3
      // 17: ifne 50
      // 1a: ifne 4f
      // 1d: goto 2a
      // 20: ldc2_w 9037140943208293366
      // 23: lload 1
      // 24: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/cn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: invokestatic a/Sm.R (La/i9;)Z
      // 2e: iload 3
      // 2f: ifne 50
      // 32: goto 3f
      // 35: ldc2_w 9037140943208293366
      // 38: lload 1
      // 39: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/cn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: ifeq 53
      // 42: goto 4f
      // 45: ldc2_w 9037140943208293366
      // 48: lload 1
      // 49: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/cn.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: bipush 1
      // 50: goto 54
      // 53: bipush 0
      // 54: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (12 -> 22): 23 a/Pl
      // try (18 -> 28): 29 a/Pl
   }

   static {
      Loader.initClass(cn.class);
      _f32d569bec8e9e704a9ec6512a440fd2();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 212;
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
         throw new RuntimeException("a/cn", var15);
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
         throw new RuntimeException("a/cn" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 7;
         case 1 -> 46;
         case 2 -> 37;
         case 3 -> 63;
         case 4 -> 56;
         case 5 -> 12;
         case 6 -> 3;
         case 7 -> 15;
         case 8 -> 44;
         case 9 -> 52;
         case 10 -> 36;
         case 11 -> 2;
         case 12 -> 31;
         case 13 -> 40;
         case 14 -> 10;
         case 15 -> 60;
         case 16 -> 33;
         case 17 -> 35;
         case 18 -> 49;
         case 19 -> 17;
         case 20 -> 9;
         case 21 -> 27;
         case 22 -> 8;
         case 23 -> 1;
         case 24 -> 42;
         case 25 -> 14;
         case 26 -> 61;
         case 27 -> 0;
         case 28 -> 59;
         case 29 -> 19;
         case 30 -> 57;
         case 31 -> 25;
         case 32 -> 34;
         case 33 -> 32;
         case 34 -> 54;
         case 35 -> 21;
         case 36 -> 13;
         case 37 -> 30;
         case 38 -> 29;
         case 39 -> 18;
         case 40 -> 39;
         case 41 -> 47;
         case 42 -> 58;
         case 43 -> 16;
         case 44 -> 45;
         case 45 -> 28;
         case 46 -> 22;
         case 47 -> 23;
         case 48 -> 4;
         case 49 -> 48;
         case 50 -> 38;
         case 51 -> 55;
         case 52 -> 26;
         case 53 -> 43;
         case 54 -> 53;
         case 55 -> 20;
         case 56 -> 50;
         case 57 -> 51;
         case 58 -> 62;
         case 59 -> 41;
         case 60 -> 6;
         case 61 -> 24;
         case 62 -> 11;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      e[0] = "\u0000`[\u0006";
      e[1] = boolean.class;
      f[1] = "java/lang/Boolean";
      e[2] = "Zb@z";
      e[3] = "\u0007/j|";
      e[4] = "7gd!";
      e[5] = void.class;
      f[5] = "java/lang/Void";
      e[6] = "\u0002\u001b\u0019E";
      e[7] = "\f;>$";
      e[8] = "NwQ?|\u000bP\u007fKp4\u000bJuS7=\u0010\nFU;6\u0017GwS;";
      e[9] = "2!\u0019!;";
      e[10] = "\tJ)\u0011z";
      e[11] = "\u0018^\u0013Ar";
      e[12] = "V\u00155\u000e";
      e[13] = "32-\u001a{o8=<U\u001aa368\u000f";
      e[14] = "~DH{";
      e[15] = ",cH+";
      e[16] = int.class;
      f[16] = "java/lang/Integer";
      e[17] = "!~x";
      e[18] = "C:do";
      e[19] = "Kk\u0019\\r";
      e[20] = "+e`(";
      e[21] = "c\u0004[\u0018\b\u0015>M\tYpy^_Y\\\u0010@$N\r[O%4\u000e\u0018F\u0015_%Z\u001f\u0019pOeO\u0002C\n^1H]&";
      e[22] = "BZtV\u000f>\u0001_h\u0000d6D:1\u0016\u0002b\u0014P>\b](}";
      e[23] = "_\u0011dMM)UFkJ\".\u0016\u0002nJYC^DlO^/\u0013\u0016aG\"zS\u000f?\u001e]}V\u0016w.";
      e[24] = "}YAT!2xEQVYuG\u001b\u0002Ta=8\u001c\u0007M)\r|\\XN4<%F[^Y";
      e[25] = "(cjm\u0014ckfv;\u007fT*\u0003 9\u001clxi*n\u0013k\u0017";
      e[26] = "3eonFW&f#:#=f\u0018y;Y\r<bho^RY";
      e[27] = "nMC\\=]d\\\u0007RP}\u0005Q_\r)G9\u0005ZX!:<\u0001K\u000e`E;\u0004RFP";
      e[28] = "\f\t%9[\nL\u0012d$0\f0S+}\u000e\r\u0000\u000eb/Ou\u000eU 8\tOL\u0010!}0K^\u0013|'W\u0017\u000fR#D\u000b\u000bV\u0004wuR\u0011U\u0014\u001a";
      e[29] = "\u0019ju\u0007;\u0013J\"y<cj\u001dlj\u00041\u0015\u001aisL\u0001";
      e[30] = "amWG\u0019Ltn\u001b\u0013|&B\u0010A\u0012\u0006\u0016njPF\u0001I\u000b";
      e[31] = "\u001epwbT'C9%#,H#+3 Br\u0019>0l\u0016\u0017";
      e[32] = "\u0007\u000fAd/n\u0002\u0013QfW\u0018=M\u0002doaBJ\u0007}'Q";
      e[33] = "\u0000;#B57Ss/yCN\u0004=<A?1\u00038%\t\u000f";
      e[34] = "\u00147p\u001c\u0013\u007fW2lJxYVWc\u001c\u001ayZ3tB\u0002*+";
      e[35] = "\u0014\u0014\u0018e1\u0002\u000bF\u0007pMmy\u0015\u000274BEA\u0007b<";
      e[36] = "\u001dJ\\1\u0002b\u0014T\u001b}2s$\f_&ObJT\u0019~B\u001a\u001e\n\u0005=JtFL]02";
      e[37] = "e9|\u0018 \u0005jx{\u001cJ\u0019\f}8\u0019z\u001cfr&F0";
   }

   private static native Class b(long var0, long var2);

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static native Field b(Class var0, String var1, Class var2);

   private static native Field c(long var0, long var2);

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

   private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(long var0, long var2);

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'Y' && var8 != 233 && var8 != 245 && var8 != 'f') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 237) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 229) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Y') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 233) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 245) {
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

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _f32d569bec8e9e704a9ec6512a440fd2();
}
