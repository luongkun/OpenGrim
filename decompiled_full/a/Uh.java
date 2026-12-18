package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class Uh extends UI<cG> {
   private final tx E;
   private final tx u;
   private static AY[] d;
   private static final long b = odd.LG(MethodHandles.lookup().lookupClass());
   private static final String c;
   private static final long e;
   private static final Object[] f = new Object[9];
   private static final String[] i = new String[9];

   public Uh() {
      long var1 = b ^ 17957934798772L;
      super((int)e, De.H, c, cG::new);
      this.E = new tx();
      this.u = new tx();
      QO.f(this);
   }

   @EventHandler
   public void U(YL param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Uh.b J
      // 03: ldc2_w 125704401137673
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -161106794132794917
      // 0b: lload 2
      // 0c: invokedynamic µ (JJ)[La/AY; bsm=a/Uh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 1
      // 14: aload 4
      // 16: ifnull 3d
      // 19: invokevirtual a/YL.s ()La/LD;
      // 1c: getstatic a/LD.z La/LD;
      // 1f: if_acmpne 63
      // 22: goto 2f
      // 25: ldc2_w -162112054603995190
      // 28: lload 2
      // 29: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: aload 1
      // 30: goto 3d
      // 33: ldc2_w -162112054603995190
      // 36: lload 2
      // 37: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: invokevirtual a/YL.n ()La/aW;
      // 40: ifnull 63
      // 43: invokestatic a/ia.N ()La/ia;
      // 46: invokeinterface a/ia.g ()La/eq; 1
      // 4b: invokeinterface a/eq.P ()La/CT; 1
      // 50: getstatic a/CT.W La/CT;
      // 53: if_acmpeq 6e
      // 56: goto 63
      // 59: ldc2_w -162112054603995190
      // 5c: lload 2
      // 5d: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: return
      // 64: ldc2_w -162112054603995190
      // 67: lload 2
      // 68: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: aload 1
      // 6f: invokevirtual a/YL.n ()La/aW;
      // 72: invokevirtual a/aW.w ()I
      // 75: istore 5
      // 77: iload 5
      // 79: getstatic a/CP.ATTACK La/CP;
      // 7c: invokestatic a/ei.v (La/CP;)La/fS;
      // 7f: aload 4
      // 81: ifnull c8
      // 84: invokevirtual a/fS.S ()I
      // 87: if_icmpne b3
      // 8a: goto 97
      // 8d: ldc2_w -162112054603995190
      // 90: lload 2
      // 91: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: athrow
      // 97: aload 0
      // 98: getfield a/Uh.E La/tx;
      // 9b: invokestatic a/aZ.P ()J
      // 9e: invokevirtual a/tx.a (J)V
      // a1: aload 4
      // a3: ifnonnull e5
      // a6: goto b3
      // a9: ldc2_w -162112054603995190
      // ac: lload 2
      // ad: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2: athrow
      // b3: iload 5
      // b5: getstatic a/CP.USE La/CP;
      // b8: invokestatic a/ei.v (La/CP;)La/fS;
      // bb: goto c8
      // be: ldc2_w -162112054603995190
      // c1: lload 2
      // c2: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c7: athrow
      // c8: invokevirtual a/fS.S ()I
      // cb: if_icmpne e5
      // ce: aload 0
      // cf: getfield a/Uh.u La/tx;
      // d2: invokestatic a/aZ.P ()J
      // d5: invokevirtual a/tx.a (J)V
      // d8: goto e5
      // db: ldc2_w -162112054603995190
      // de: lload 2
      // df: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e4: athrow
      // e5: return
      // try (8 -> 14): 15 a/Pl
      // try (11 -> 20): 21 a/Pl
      // try (25 -> 32): 33 a/Pl
      // try (27 -> 38): 38 a/Pl
      // try (46 -> 53): 54 a/Pl
      // try (51 -> 64): 65 a/Pl
      // try (58 -> 72): 73 a/Pl
      // try (77 -> 83): 84 a/Pl
   }

   protected void v(cG var1, @Nullable z1 var2, boolean var3) {
      try {
         if (var2 == null) {
            var1.J(false);
            this.E.A();
            this.u.A();
            return;
         }
      } catch (Pl var6) {
         throw a(var6);
      }

      var1.J(true);
      var1.C.M(ei.v(CP.FORWARD).Y());
      var1.y.M(ei.v(CP.LEFT).Y());
      var1.m.M(ei.v(CP.BACK).Y());
      var1.q.M(ei.v(CP.RIGHT).Y());
      var1.N.B(ei.C(CP.FORWARD));
      var1.b.B(ei.C(CP.LEFT));
      var1.G.B(ei.C(CP.BACK));
      var1.v.B(ei.C(CP.RIGHT));
      var1.D.B(ei.C(CP.ATTACK));
      var1.E.B(ei.C(CP.USE));
      var1.X.B(ei.C(CP.JUMP));
      long var4 = aZ.P();
      var1.z.r(this.E.r(var4));
      var1.U.r(this.u.r(var4));
   }

   public static void B(AY[] var0) {
      d = var0;
   }

   public static AY[] l() {
      return d;
   }

   static {
      long var8 = b ^ 96585262362147L;
      d();
      if (a<"µ">(2587748662574436337L, var8) == null) {
         a<"µ">(new AY[5], 2587880905997658867L, var8);
      }

      Cipher var5;
      Cipher var10000 = var5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var8 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)(var8 << var6 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var7 = var5.doFinal("7B\u0096£ P\u0081ê&ôÚ\u001f/[þ£".getBytes("ISO-8859-1"));
      String var12 = a(var7).intern();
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
      long var2 = 8186411183914534066L;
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

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 3;
         case 1 -> 23;
         case 2 -> 49;
         case 3 -> 4;
         case 4 -> 9;
         case 5 -> 57;
         case 6 -> 48;
         case 7 -> 20;
         case 8 -> 32;
         case 9 -> 63;
         case 10 -> 55;
         case 11 -> 13;
         case 12 -> 12;
         case 13 -> 27;
         case 14 -> 39;
         case 15 -> 53;
         case 16 -> 38;
         case 17 -> 60;
         case 18 -> 36;
         case 19 -> 2;
         case 20 -> 6;
         case 21 -> 28;
         case 22 -> 5;
         case 23 -> 56;
         case 24 -> 21;
         case 25 -> 17;
         case 26 -> 18;
         case 27 -> 40;
         case 28 -> 10;
         case 29 -> 19;
         case 30 -> 33;
         case 31 -> 52;
         case 32 -> 46;
         case 33 -> 14;
         case 34 -> 22;
         case 35 -> 26;
         case 36 -> 37;
         case 37 -> 7;
         case 38 -> 59;
         case 39 -> 30;
         case 40 -> 24;
         case 41 -> 25;
         case 42 -> 16;
         case 43 -> 34;
         case 44 -> 61;
         case 45 -> 58;
         case 46 -> 35;
         case 47 -> 42;
         case 48 -> 31;
         case 49 -> 0;
         case 50 -> 50;
         case 51 -> 45;
         case 52 -> 47;
         case 53 -> 54;
         case 54 -> 51;
         case 55 -> 43;
         case 56 -> 29;
         case 57 -> 15;
         case 58 -> 1;
         case 59 -> 62;
         case 60 -> 44;
         case 61 -> 11;
         case 62 -> 41;
         default -> 8;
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

      i[var4] = new String(var13);
      return var4;
   }

   private static void d() {
      f[0] = "<ke9";
      f[1] = "R0\u0015LPc2";
      f[2] = "\t\u001c\u0004q";
      f[3] = "zE,].e\u001a";
      f[4] = void.class;
      i[4] = "java/lang/Void";
      f[5] = "5YI C=>VXo\"35]\\5";
      f[6] = "t\"GN+?\"t\u0003u&\u0003#sC\u0012/n`c\u001c\u001bB";
      f[7] = "k# Ak'=udzH\u001b<r$\u001dov\u007fb{\u0014\u0002 8f\"\u00069w}y$z";
      f[8] = "\nB6\u001b\u001ce\\\u0014r \u001cY^\u0007z\u0018\u00135\u001e\u001aeRu`\u001a\u000b3F\u0019 \u0007\u0014y ";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, Uh.class.getClassLoader());
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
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
            var12 = j(372923029387735L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(372923029387735L, 0L);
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
            var23 = j(372923029387735L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'B' && var8 != 220 && var8 != 'o' && var8 != 'p') {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 251) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 181) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'B') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 220) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'o') {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Uh" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
