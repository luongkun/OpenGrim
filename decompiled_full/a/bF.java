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
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import lombok.Generated;
import org.jspecify.annotations.Nullable;

public class bF extends A7<String, bF> {
   private int d;
   private String s;
   private final List<T_> i;
   private static boolean p;
   private static final long a = odd.iD(MethodHandles.lookup().lookupClass());
   private static final String c;
   private static final long e;
   private static final Object[] j = new Object[11];
   private static final String[] k = new String[11];

   public bF(N9 var1) {
      long var2 = a ^ 118058063129288L;
      super(var1, "");
      this.d = (int)e;
      this.s = c;
      this.i = new ArrayList<>();
   }

   public bF(xr var1, N9 var2) {
      long var3 = a ^ 76453195742297L;
      super(var1, var2, "");
      this.d = (int)e;
      this.s = c;
      this.i = new ArrayList<>();
   }

   public bF M(int var1) {
      this.d = Math.max(0, var1);
      return this.A(this.f());
   }

   public bF F(String var1) {
      long var2 = a ^ 48151918973000L;
      String[] var4 = b<"t">(2468281648948956424L, var2);

      bF var10000;
      String var10001;
      label22: {
         label21: {
            try {
               var10000 = this;
               var10001 = var1;
               if (var4 != null) {
                  break label22;
               }

               if (var1 == null) {
                  break label21;
               }
            } catch (Pl var5) {
               throw b<"t">(var5, 2468751037758364564L, var2);
            }

            var10001 = var1;
            break label22;
         }

         var10001 = "";
      }

      var10000.s = var10001;
      return this;
   }

   public int[] R() {
      return a.cb.q(this.f());
   }

   public bF d(T_ var1) {
      this.i.add(Objects.requireNonNull(var1, null));
      return this;
   }

   public @Nullable String Q() {
      long var1 = a ^ 49648874489443L;
      String[] var10000 = b<"t">(-5446505640971838685L, var1);
      String var4 = this.f().trim();
      Iterator var5 = this.i.iterator();
      String[] var3 = var10000;

      while (var5.hasNext()) {
         T_ var6 = (T_)var5.next();
         String var7 = var6.Q(var4);

         try {
            if (var3 != null) {
               return var7;
            }

            if (var7 != null) {
               return var7;
            }
         } catch (Pl var8) {
            throw b<"t">(var8, -5446605593798816321L, var1);
         }

         if (var3 != null) {
            break;
         }
      }

      return null;
   }

   public long Z() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bF.a J
      // 03: ldc2_w 83792901398738
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -3252866754922267246
      // 0b: lload 1
      // 0c: invokedynamic t (JJ)[Ljava/lang/String; bsm=a/bF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: invokevirtual a/bF.f ()Ljava/lang/Object;
      // 15: checkcast java/lang/String
      // 18: invokevirtual java/lang/String.trim ()Ljava/lang/String;
      // 1b: astore 4
      // 1d: astore 3
      // 1e: aload 4
      // 20: aload 3
      // 21: ifnonnull 47
      // 24: invokevirtual java/lang/String.isEmpty ()Z
      // 27: ifeq 45
      // 2a: goto 37
      // 2d: ldc2_w -3253670395493012722
      // 30: lload 1
      // 31: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/bF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: lconst_0
      // 38: goto 4a
      // 3b: ldc2_w -3253670395493012722
      // 3e: lload 1
      // 3f: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/bF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: aload 4
      // 47: invokestatic java/lang/Long.parseLong (Ljava/lang/String;)J
      // 4a: lreturn
      // try (13 -> 18): 19 a/Pl
      // try (16 -> 25): 25 a/Pl
   }

   public static @Nullable String G(bF... param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bF.a J
      // 03: ldc2_w 115874729533271
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 4
      // 0b: aload 4
      // 0d: arraylength
      // 0e: istore 5
      // 10: ldc2_w 3269151246910931479
      // 13: lload 1
      // 14: invokedynamic t (JJ)[Ljava/lang/String; bsm=a/bF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: bipush 0
      // 1a: istore 6
      // 1c: astore 3
      // 1d: iload 6
      // 1f: iload 5
      // 21: if_icmpge 5c
      // 24: aload 4
      // 26: iload 6
      // 28: aaload
      // 29: astore 7
      // 2b: aload 3
      // 2c: aload 7
      // 2e: invokevirtual a/bF.Q ()Ljava/lang/String;
      // 31: astore 8
      // 33: ifnonnull 58
      // 36: aload 8
      // 38: ifnull 55
      // 3b: goto 48
      // 3e: ldc2_w 3268911107324499083
      // 41: lload 1
      // 42: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/bF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: aload 8
      // 4a: areturn
      // 4b: ldc2_w 3268911107324499083
      // 4e: lload 1
      // 4f: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/bF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: iinc 6 1
      // 58: aload 3
      // 59: ifnull 1d
      // 5c: aconst_null
      // 5d: areturn
      // try (26 -> 29): 30 a/Pl
      // try (27 -> 36): 36 a/Pl
   }

   protected String x(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bF.a J
      // 03: ldc2_w 44281336693426
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -5711942461305561102
      // 0b: lload 2
      // 0c: invokedynamic t (JJ)[Ljava/lang/String; bsm=a/bF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 1
      // 14: aload 4
      // 16: ifnonnull 2b
      // 19: ifnonnull 2e
      // 1c: goto 29
      // 1f: ldc2_w -5712604539662087826
      // 22: lload 2
      // 23: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/bF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: athrow
      // 29: ldc ""
      // 2b: goto 2f
      // 2e: aload 1
      // 2f: astore 5
      // 31: aload 5
      // 33: aload 4
      // 35: ifnonnull 66
      // 38: invokevirtual java/lang/String.length ()I
      // 3b: aload 0
      // 3c: getfield a/bF.d I
      // 3f: if_icmple 69
      // 42: goto 4f
      // 45: ldc2_w -5712604539662087826
      // 48: lload 2
      // 49: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/bF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: aload 5
      // 51: bipush 0
      // 52: aload 0
      // 53: getfield a/bF.d I
      // 56: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 59: goto 66
      // 5c: ldc2_w -5712604539662087826
      // 5f: lload 2
      // 60: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/bF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: goto 6b
      // 69: aload 5
      // 6b: areturn
      // try (8 -> 12): 13 a/Pl
      // try (21 -> 28): 29 a/Pl
      // try (24 -> 38): 39 a/Pl
   }

   @Override
   protected CJQ j() {
      return new C0N(this.f());
   }

   @Override
   protected void r(CJQ var1) {
      this.A(var1.s());
   }

   @Generated
   public int o() {
      return this.d;
   }

   @Generated
   public String l() {
      return this.s;
   }

   public static void Y(boolean var0) {
      p = var0;
   }

   public static boolean N() {
      return p;
   }

   public static boolean V() {
      boolean var0 = N();
      return !var0;
   }

   static {
      long var8 = a ^ 70454122831363L;
      a();
      if (!b<"t">(7785246297644718486L, var8)) {
         b<"t">(true, 7785098187417421921L, var8);
      }

      Cipher var5;
      Cipher var10000 = var5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var8 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)(var8 << var6 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var7 = var5.doFinal("<\u0000^påÞ3Û&¬àâ²}\"#".getBytes("ISO-8859-1"));
      String var12 = b(var7).intern();
      byte var10001 = -1;
      c = var12;
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var8 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var8 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 239386511215911397L;
      byte[] var4 = var0.doFinal(
         new byte[]{
            (byte)(var2 >>> 56),
            (byte)(var2 >>> 48),
            (byte)(var2 >>> 40),
            (byte)(var2 >>> 32),
            (byte)(var2 >>> 24),
            (byte)(var2 >>> 16),
            (byte)(var2 >>> 8),
            (byte)var2
         }
      );
      long var14 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      var10001 = -1;
      e = var14;
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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

   private static int i(long var0, long var2) {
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
         case 0 -> 53;
         case 1 -> 24;
         case 2 -> 63;
         case 3 -> 5;
         case 4 -> 11;
         case 5 -> 18;
         case 6 -> 58;
         case 7 -> 31;
         case 8 -> 51;
         case 9 -> 14;
         case 10 -> 37;
         case 11 -> 8;
         case 12 -> 52;
         case 13 -> 4;
         case 14 -> 21;
         case 15 -> 48;
         case 16 -> 2;
         case 17 -> 56;
         case 18 -> 15;
         case 19 -> 36;
         case 20 -> 34;
         case 21 -> 39;
         case 22 -> 0;
         case 23 -> 35;
         case 24 -> 3;
         case 25 -> 9;
         case 26 -> 17;
         case 27 -> 47;
         case 28 -> 19;
         case 29 -> 46;
         case 30 -> 27;
         case 31 -> 10;
         case 32 -> 57;
         case 33 -> 61;
         case 34 -> 7;
         case 35 -> 25;
         case 36 -> 62;
         case 37 -> 40;
         case 38 -> 42;
         case 39 -> 22;
         case 40 -> 38;
         case 41 -> 33;
         case 42 -> 50;
         case 43 -> 12;
         case 44 -> 32;
         case 45 -> 49;
         case 46 -> 23;
         case 47 -> 55;
         case 48 -> 60;
         case 49 -> 16;
         case 50 -> 28;
         case 51 -> 1;
         case 52 -> 41;
         case 53 -> 6;
         case 54 -> 59;
         case 55 -> 29;
         case 56 -> 45;
         case 57 -> 26;
         case 58 -> 20;
         case 59 -> 44;
         case 60 -> 13;
         case 61 -> 54;
         case 62 -> 43;
         default -> 30;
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
      j[0] = "o\u001bXQ";
      j[1] = "\u001e_n7s\fk\u007fe8bC\u0016gv?k\n~";
      j[2] = "\u0012\b`\u0001";
      j[3] = "4NSK";
      j[4] = boolean.class;
      k[4] = "java/lang/Boolean";
      j[5] = void.class;
      k[5] = "java/lang/Void";
      j[6] = "Oi60\b Df'\u007fi.Om#%";
      j[7] = "yUR\u0014[P+MR\f5@@\bO\u001dVY+W\u0011ZQ)zPU\u0006EB%\u000e\u0012\u00015";
      j[8] = "zRvi57j\u001bt\u0017%K*Ya{<zn\u001bwn^";
      j[9] = "s\u0007e\u007fY\u0011!\u001feg79JZdtF\u000ev\u0001feIhq\u001b~aN\f*Q'd7";
      j[10] = "m\u001d.q3y?\u0005.i]FT@/z,fh\u001b-k#\u0000";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4], false, bF.class.getClassLoader());
            j[var4] = var5;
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            j[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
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
            var12 = j(472280133491032L, 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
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
            j[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(472280133491032L, 0L);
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
            var23 = j(472280133491032L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 192 && var8 != 234 && var8 != 212 && var8 != 217) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)j[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 220) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 't') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)j[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 192) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 234) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 212) {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/bF" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
