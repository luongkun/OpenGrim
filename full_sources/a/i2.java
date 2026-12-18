package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class i2 {
   private final String s;
   private final List<Fr> w;
   private final int N;
   private final boolean D;
   private final i1 J;
   private static boolean h;
   private static final long a = odd.gZ(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final Object[] c = new Object[24];
   private static final String[] d = new String[24];

   i2(String var1, long var2, short var4, List var5) {
      long var6 = (var2 << 16 | (long)var4 << 48 >>> 48) ^ a;
      long var8 = var6 ^ 13857892131074L;
      super();
      this.s = var1;
      this.w = List.copyOf(var5);
      int var10 = 0;
      int var11 = 0;
      Iterator var12 = this.w.iterator();

      while (true) {
         if (var12.hasNext()) {
            Fr var13 = (Fr)var12.next();
            if (var4 > 0) {
               break;
            }

            int var10000;
            int var10001;
            var10000 = var10;
            var10001 = a<"z">(var13, 6128354734269501372L, var6);
            label23:
            if (var4 < 0) {
               var10 |= var10001;

               try {
                  var10000 = var11;
                  if (a<"z">(var13, 6128292632240274238L, var6) != null) {
                     var10001 = 1;
                     break label23;
                  }
               } catch (Pl var14) {
                  throw a<"ÿ">(var14, 6128488303585740318L, var6);
               }

               var10001 = 0;
            }

            var11 = var10000 | var10001;
            if (var4 < 0) {
               continue;
            }
         }

         this.N = var10;
         this.D = (boolean)var11;
         List var10002 = this.w;
         this.J = a<"ÿ">(new Object[]{var8, var10002}, 6128556548344845463L, var6);
         break;
      }
   }

   public static i2 U(String var0) {
      long var1 = a ^ 107800257180198L;
      long var3 = var1 ^ 77215401122511L;
      return a<"ÿ">(new Object[]{var3, var0}, -3557629168351681041L, var1);
   }

   public String R() {
      return this.s;
   }

   public List<Fr> A() {
      return this.w;
   }

   public boolean L(CD param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/i2.a J
      // 03: ldc2_w 63028749644212
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 5563239753140260682
      // 0b: lload 2
      // 0c: invokedynamic ÿ (JJ)Z bsm=a/i2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 0
      // 14: getfield a/i2.N I
      // 17: iload 4
      // 19: ifne 45
      // 1c: aload 1
      // 1d: ldc2_w 5563284516748004007
      // 20: lload 2
      // 21: invokedynamic z (Ljava/lang/Object;JJ)I bsm=a/i2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: iand
      // 27: ifeq 48
      // 2a: goto 37
      // 2d: ldc2_w 5563580498582986279
      // 30: lload 2
      // 31: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/i2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: bipush 1
      // 38: goto 45
      // 3b: ldc2_w 5563580498582986279
      // 3e: lload 2
      // 3f: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/i2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: goto 49
      // 48: bipush 0
      // 49: ireturn
      // try (8 -> 18): 19 a/Pl
      // try (12 -> 24): 25 a/Pl
   }

   public boolean P() {
      return this.D;
   }

   public i2 g(i2 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/i2.a J
      // 03: ldc2_w 1336776916141
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 81111926811045
      // 0d: lxor
      // 0e: dup2
      // 0f: bipush 16
      // 11: lushr
      // 12: lstore 4
      // 14: dup2
      // 15: bipush 48
      // 17: lshl
      // 18: bipush 48
      // 1a: lushr
      // 1b: l2i
      // 1c: istore 6
      // 1e: pop2
      // 1f: pop2
      // 20: ldc2_w 12843879554777683
      // 23: lload 2
      // 24: invokedynamic ÿ (JJ)Z bsm=a/i2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: istore 7
      // 2b: aload 1
      // 2c: getfield a/i2.w Ljava/util/List;
      // 2f: iload 7
      // 31: ifne 6b
      // 34: invokeinterface java/util/List.isEmpty ()Z 1
      // 39: ifeq 55
      // 3c: goto 49
      // 3f: ldc2_w 12656034782057278
      // 42: lload 2
      // 43: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/i2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: aload 0
      // 4a: areturn
      // 4b: ldc2_w 12656034782057278
      // 4e: lload 2
      // 4f: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/i2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: aload 0
      // 56: iload 7
      // 58: ifne 81
      // 5b: getfield a/i2.w Ljava/util/List;
      // 5e: goto 6b
      // 61: ldc2_w 12656034782057278
      // 64: lload 2
      // 65: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/i2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: athrow
      // 6b: invokeinterface java/util/List.isEmpty ()Z 1
      // 70: ifeq 82
      // 73: aload 1
      // 74: goto 81
      // 77: ldc2_w 12656034782057278
      // 7a: lload 2
      // 7b: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/i2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: athrow
      // 81: areturn
      // 82: new java/util/ArrayList
      // 85: dup
      // 86: aload 0
      // 87: getfield a/i2.w Ljava/util/List;
      // 8a: invokeinterface java/util/List.size ()I 1
      // 8f: aload 1
      // 90: getfield a/i2.w Ljava/util/List;
      // 93: invokeinterface java/util/List.size ()I 1
      // 98: iadd
      // 99: invokespecial java/util/ArrayList.<init> (I)V
      // 9c: astore 8
      // 9e: aload 8
      // a0: aload 0
      // a1: getfield a/i2.w Ljava/util/List;
      // a4: invokeinterface java/util/List.addAll (Ljava/util/Collection;)Z 2
      // a9: pop
      // aa: aload 8
      // ac: aload 1
      // ad: getfield a/i2.w Ljava/util/List;
      // b0: invokeinterface java/util/List.addAll (Ljava/util/Collection;)Z 2
      // b5: pop
      // b6: new a/i2
      // b9: dup
      // ba: aload 0
      // bb: getfield a/i2.s Ljava/lang/String;
      // be: aload 1
      // bf: getfield a/i2.s Ljava/lang/String;
      // c2: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001 \u0001" ]
      // c7: lload 4
      // c9: iload 6
      // cb: i2s
      // cc: aload 8
      // ce: invokespecial a/i2.<init> (Ljava/lang/String;JSLjava/util/List;)V
      // d1: areturn
      // try (25 -> 31): 32 a/Pl
      // try (29 -> 38): 38 a/Pl
      // try (42 -> 46): 47 a/Pl
      // try (51 -> 54): 55 a/Pl
   }

   public boolean x() {
      long var1 = a ^ 51212516097201L;
      long var3 = var1 ^ 61418502884065L;
      return a<"z">(this.J, new Object[]{var3}, -9209465118437376336L, var1);
   }

   i1 S(Object[] var1) {
      return this.J;
   }

   @Override
   public boolean equals(Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/i2.a J
      // 03: ldc2_w 23448560132153
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 2069609668859368519
      // 0b: lload 2
      // 0c: invokedynamic ÿ (JJ)Z bsm=a/i2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 1
      // 14: iload 4
      // 16: ifeq 3a
      // 19: instanceof a/i2
      // 1c: ifeq 66
      // 1f: goto 2c
      // 22: ldc2_w 2069653600945508266
      // 25: lload 2
      // 26: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/i2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: aload 1
      // 2d: goto 3a
      // 30: ldc2_w 2069653600945508266
      // 33: lload 2
      // 34: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/i2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: checkcast a/i2
      // 3d: astore 5
      // 3f: aload 0
      // 40: getfield a/i2.w Ljava/util/List;
      // 43: aload 5
      // 45: getfield a/i2.w Ljava/util/List;
      // 48: invokeinterface java/util/List.equals (Ljava/lang/Object;)Z 2
      // 4d: iload 4
      // 4f: ifeq 63
      // 52: ifeq 66
      // 55: goto 62
      // 58: ldc2_w 2069653600945508266
      // 5b: lload 2
      // 5c: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/i2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: athrow
      // 62: bipush 1
      // 63: goto 67
      // 66: bipush 0
      // 67: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 19): 20 a/Pl
      // try (26 -> 34): 35 a/Pl
   }

   @Override
   public int hashCode() {
      return this.w.hashCode();
   }

   @Override
   public String toString() {
      long var1 = a ^ 102855057548713L;
      return b + this.w;
   }

   public static void i(boolean var0) {
      h = var0;
   }

   public static boolean Y() {
      return h;
   }

   public static boolean e() {
      boolean var0 = Y();
      return !var0;
   }

   static {
      long var3 = a ^ 21160173794823L;
      a();
      if (a<"ÿ">(-8464599641325958919L, var3)) {
         a<"ÿ">(true, -8466209323028488871L, var3);
      }

      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var3 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var3 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var2 = var0.doFinal("\u0004k\nÂ\u0098\u0014à\u000f".getBytes("ISO-8859-1"));
      String var5 = a(var2).intern();
      byte var10001 = -1;
      b = var5;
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

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 23;
         case 1 -> 56;
         case 2 -> 21;
         case 3 -> 48;
         case 4 -> 22;
         case 5 -> 45;
         case 6 -> 43;
         case 7 -> 16;
         case 8 -> 13;
         case 9 -> 60;
         case 10 -> 62;
         case 11 -> 6;
         case 12 -> 47;
         case 13 -> 3;
         case 14 -> 30;
         case 15 -> 40;
         case 16 -> 63;
         case 17 -> 37;
         case 18 -> 2;
         case 19 -> 46;
         case 20 -> 5;
         case 21 -> 51;
         case 22 -> 12;
         case 23 -> 41;
         case 24 -> 57;
         case 25 -> 29;
         case 26 -> 8;
         case 27 -> 54;
         case 28 -> 19;
         case 29 -> 53;
         case 30 -> 49;
         case 31 -> 50;
         case 32 -> 24;
         case 33 -> 35;
         case 34 -> 10;
         case 35 -> 61;
         case 36 -> 31;
         case 37 -> 42;
         case 38 -> 38;
         case 39 -> 15;
         case 40 -> 59;
         case 41 -> 17;
         case 42 -> 25;
         case 43 -> 18;
         case 44 -> 39;
         case 45 -> 4;
         case 46 -> 11;
         case 47 -> 1;
         case 48 -> 33;
         case 49 -> 27;
         case 50 -> 32;
         case 51 -> 34;
         case 52 -> 58;
         case 53 -> 28;
         case 54 -> 52;
         case 55 -> 44;
         case 56 -> 9;
         case 57 -> 20;
         case 58 -> 14;
         case 59 -> 26;
         case 60 -> 36;
         case 61 -> 0;
         case 62 -> 55;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      c[0] = "E\u0001]\u001a";
      c[1] = "* 3\u001d";
      c[2] = boolean.class;
      d[2] = "java/lang/Boolean";
      c[3] = "bpv7";
      c[4] = int.class;
      d[4] = "java/lang/Integer";
      c[5] = "]A?\u0000";
      c[6] = "EQ\u0016$f;0q\u001d+wtQ\u007f\u0016 s.%";
      c[7] = "\bA-c";
      c[8] = "\u0015A+4\u0000F`a ;\u0011\t\u0001o+0\u0015Su";
      c[9] = "\u0004sP9";
      c[10] = "\u001aJUTJs\u0011ED\u001b7k\u0002BMR";
      c[11] = "gu\u0016Tb#\u0012U\u001d[sls[\u0016Pw6\u0007";
      c[12] = void.class;
      d[12] = "java/lang/Void";
      c[13] = "\u0010F#\u0001L\u0017\u001bI2N-\u0019\u0010B6\u0014";
      c[14] = "\u0000K\\V6U\u0018\u0015R9l9\\TT_nW\u0003H]\u0007\r\t\u000e\u0011\u0011Em\u0000\u000f\u0012E9";
      c[15] = "\"lJ\u000f\u001a\u0013hh\u0013\\\"s\u0019!\u0011WAJ|/S\u000b_(|t_\t\u0019Dd*Qf";
      c[16] = "rpH\u001d{ys-K\u0006\u0016O\u0013\u0014\u0019\\.l,$@\u0006\u007f{L";
      c[17] = ")W $5N(\n#?X@[3u9e\u001ez]p1fM\u0017";
      c[18] = "\r4\u0004!/h\u0015j\nN}\u0004Ql\u0016)$\u007f\u00054L6\u0014=U3\u0013~oi\ri\fN";
      c[19] = "vqSod%n/]\u0000\u000eI*n[f<'urR>_";
      c[20] = "\u0012-1\u0010k\u0017_\"f\u000fW\u0002/t2X4\fJzp\u0004*n\u0016>t\u000f4\u0000I\"}WW";
      c[21] = "\u0013\u0018t>5l^\u0017#!\t{.AwvjwKO5*t\u0015\u0013\u0018t>5l^\u0017#!\t";
      c[22] = "[\u00007R\u0015E[\u0011'^d*aPz\u0016\u001d\u001bQ\t G\n{";
      c[23] = "\u0006Zj=k+\u001e\u0004dR=GZEb43)\u0005YklP";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, i2.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(938354271373998L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(938354271373998L, 0L);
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
                  c[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(938354271373998L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'x' && var8 != 222 && var8 != 221 && var8 != 202) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'z') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 255) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'x') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 222) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 221) {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/i2" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
