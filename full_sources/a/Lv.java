package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public non-sealed class Lv<T> extends LZ<T> {
   private final VR l;
   private T Y;
   private static final long a = odd.SY(MethodHandles.lookup().lookupClass());
   private static final String c;
   private static final Object[] d = new Object[20];
   private static final String[] f = new String[20];

   Lv(yT var1, VR var2, T var3) {
      super(var1);
      this.l = var2;
      this.Y = Objects.requireNonNull((T)var3, (String)null);
   }

   @Override
   public T V() {
      long var1 = a ^ 89159950682343L;
      long var3 = var1 ^ 131828289362176L;
      a<"ã">(this, new Object[]{var3}, -396511259273641165L, var1);
      return this.Y;
   }

   public void L(T var1) {
      long var2 = a ^ 93897088724126L;
      long var4 = var2 ^ 34033687679756L;
      long var6 = var2 ^ 108348153365547L;
      Objects.requireNonNull(var1, (String)null);
      yT var10000 = a<"j">(this, -2449403918805828499L, var2);
      VR var10002 = this.l;
      a<"ã">(var10000, new Object[]{var4, var10002}, -2448092899387591454L, var2);
      this.Y = (T)var1;
      a<"ã">(a<"j">(this, -2449403918805828499L, var2), new Object[]{this, var6}, -2448041238726984289L, var2);
   }

   @Override
   void t(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast a/Vw
      // 11: astore 2
      // 12: pop
      // 13: lload 3
      // 14: dup2
      // 15: ldc2_w 0
      // 18: lxor
      // 19: lstore 5
      // 1b: pop2
      // 1c: ldc2_w -7047106261238292592
      // 1f: lload 3
      // 20: invokedynamic g (JJ)Z bsm=a/Lv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: istore 7
      // 27: getstatic a/Lv.K Z
      // 2a: iload 7
      // 2c: ifeq 50
      // 2f: ifne be
      // 32: goto 3f
      // 35: ldc2_w -7046990077826071631
      // 38: lload 3
      // 39: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/Lv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: aload 2
      // 40: instanceof a/VR
      // 43: goto 50
      // 46: ldc2_w -7046990077826071631
      // 49: lload 3
      // 4a: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/Lv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: iload 7
      // 52: ifeq a2
      // 55: ifeq a1
      // 58: goto 65
      // 5b: ldc2_w -7046990077826071631
      // 5e: lload 3
      // 5f: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/Lv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: aload 2
      // 66: checkcast a/VR
      // 69: astore 8
      // 6b: aload 8
      // 6d: bipush 0
      // 6e: anewarray 47
      // 71: ldc2_w -7047204461561963527
      // 74: lload 3
      // 75: invokedynamic ã (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/Lv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: aload 0
      // 7b: getfield a/Lv.l La/VR;
      // 7e: bipush 0
      // 7f: anewarray 47
      // 82: ldc2_w -7047204461561963527
      // 85: lload 3
      // 86: invokedynamic ã (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/Lv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: lcmp
      // 8c: iload 7
      // 8e: ifeq a2
      // 91: ifle a5
      // 94: goto a1
      // 97: ldc2_w -7046990077826071631
      // 9a: lload 3
      // 9b: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/Lv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0: athrow
      // a1: bipush 1
      // a2: goto a6
      // a5: bipush 0
      // a6: ifne be
      // a9: new java/lang/AssertionError
      // ac: dup
      // ad: getstatic a/Lv.c Ljava/lang/String;
      // b0: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // b3: athrow
      // b4: ldc2_w -7046990077826071631
      // b7: lload 3
      // b8: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/Lv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd: athrow
      // be: aload 0
      // bf: aload 2
      // c0: lload 5
      // c2: bipush 2
      // c3: anewarray 47
      // c6: dup_x2
      // c7: dup_x2
      // c8: pop
      // c9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // cc: bipush 1
      // cd: swap
      // ce: aastore
      // cf: dup_x1
      // d0: swap
      // d1: bipush 0
      // d2: swap
      // d3: aastore
      // d4: invokespecial a/LZ.t ([Ljava/lang/Object;)V
      // d7: return
      // try (23 -> 27): 28 a/Pl
      // try (26 -> 34): 35 a/Pl
      // try (39 -> 42): 43 a/Pl
      // try (50 -> 67): 68 a/Pl
      // try (75 -> 81): 81 a/Pl
   }

   static {
      b();
      long var0 = a ^ 29937683245296L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal(
         "ìäÂN\u0017É d%r\u0097Ñé`\u0090$0\u0018\u0089¼ÃX\u0095ñjÙ§k~ â\u0017'(ëª\u001a\n%\u001e¶Ë8\u0083\f\u0097òL;ÙvÂÃÍ\u0016QÙaØ_&!Ö©"
            .getBytes("ISO-8859-1")
      );
      String var7 = b(var4).intern();
      byte var10001 = -1;
      c = var7;

      label22: {
         try {
            if (!Lv.class.desiredAssertionStatus()) {
               var6 = true;
               break label22;
            }
         } catch (Pl var5) {
            throw a(var5);
         }

         var6 = false;
      }

      K = var6;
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

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 37;
         case 1 -> 18;
         case 2 -> 24;
         case 3 -> 42;
         case 4 -> 25;
         case 5 -> 8;
         case 6 -> 48;
         case 7 -> 29;
         case 8 -> 36;
         case 9 -> 31;
         case 10 -> 55;
         case 11 -> 4;
         case 12 -> 51;
         case 13 -> 20;
         case 14 -> 49;
         case 15 -> 21;
         case 16 -> 3;
         case 17 -> 12;
         case 18 -> 26;
         case 19 -> 40;
         case 20 -> 1;
         case 21 -> 47;
         case 22 -> 9;
         case 23 -> 46;
         case 24 -> 14;
         case 25 -> 0;
         case 26 -> 17;
         case 27 -> 50;
         case 28 -> 5;
         case 29 -> 27;
         case 30 -> 22;
         case 31 -> 59;
         case 32 -> 38;
         case 33 -> 23;
         case 34 -> 32;
         case 35 -> 41;
         case 36 -> 52;
         case 37 -> 54;
         case 38 -> 10;
         case 39 -> 45;
         case 40 -> 60;
         case 41 -> 30;
         case 42 -> 56;
         case 43 -> 39;
         case 44 -> 53;
         case 45 -> 2;
         case 46 -> 11;
         case 47 -> 43;
         case 48 -> 58;
         case 49 -> 19;
         case 50 -> 61;
         case 51 -> 62;
         case 52 -> 44;
         case 53 -> 16;
         case 54 -> 15;
         case 55 -> 35;
         case 56 -> 6;
         case 57 -> 63;
         case 58 -> 34;
         case 59 -> 13;
         case 60 -> 7;
         case 61 -> 28;
         case 62 -> 33;
         default -> 57;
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
      d[0] = "HQrg";
      d[1] = "T\rul";
      d[2] = "5\u001ff\u0017I,@?m\u0018Xc!1f\u0013\\9U";
      d[3] = void.class;
      f[3] = "java/lang/Void";
      d[4] = "+v\"~\u0019/^V)q\b`?X\"z\f:K";
      d[5] = "8&\u000f\u007f";
      d[6] = "a2]s\u001d:\u0014\u0012V|\fuu\u001c]w\b/\u0001";
      d[7] = long.class;
      f[7] = "java/lang/Long";
      d[8] = "&\t{\u0011";
      d[9] = boolean.class;
      f[9] = "java/lang/Boolean";
      d[10] = "oF\u001e\u001d";
      d[11] = "is?M=?\u001cS4B,p}]?I(*\t";
      d[12] = "\u001f7 \u0011|r\u001481^\u001d|\u001f35\u0004";
      d[13] = "u\r??:l\"J3dTuI\n%%lh;X7eo\u0012tT39?u'R10T";
      d[14] = "J9_N=\u0013\u00138L\u0002P\u0010wwIWh\u0010J6KN-}";
      d[15] = "2iZe[&9`#G+\u007fy3B=H==gF";
      d[16] = "vW9\"K\u0011}^@);Ne^;!]Ib\u0002y@\u0004\u0013dF!&\u0003\u00148\u0004@";
      d[17] = "\u0011s\u0003N F\u001azzfP\u0019\u0019gBV\"K\u000b'A,j\u001d\u001dk\u001bK9X\u001d(z";
      d[18] = "\u0015*\u0007|+OWnSx\u0011m,/Nc)V^}\\#*,\u0016+JopKEnJ,\u0011";
      d[19] = "rk\u00066;40/R2\u0001+KnO)9-9<]i:WqjK%`0\"/Kf\u0001";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, Lv.class.getClassLoader());
            d[var4] = var5;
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
      Object var5 = d[var4];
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
            d[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  d[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(849091630248496L, 0L);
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
      Object var5 = d[var4];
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
            d[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(849091630248496L, 0L);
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
                  d[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(849091630248496L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'j' && var8 != 199 && var8 != 'p' && var8 != 'o') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)d[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 227) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'g') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)d[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'j') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 199) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'p') {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Lv" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
