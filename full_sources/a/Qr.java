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
import org.jspecify.annotations.Nullable;

public class Qr {
   private final Wf Y;
   private final CNw c = new CNw(od.L);
   private @Nullable pD t;
   private final CNw p = new CNw(od.L);
   private @Nullable pD h;
   private @Nullable gD y;
   private @Nullable pD Z;
   private @Nullable od W;
   private float H = Float.NaN;
   private double F = Double.NaN;
   private static final long a = odd.WM(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] d = new String[7];

   Qr(Wf var1) {
      this.Y = var1;
   }

   boolean f(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;

      try {
         if (this.Y.G() == iZ.A) {
            return true;
         }
      } catch (Pl var4) {
         throw a<"v">(var4, 3929678592694483529L, var2);
      }

      return false;
   }

   boolean P(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;

      try {
         if (this.Y.G() == iZ.V) {
            return true;
         }
      } catch (Pl var4) {
         throw a<"v">(var4, -9183048105995580337L, var2);
      }

      return false;
   }

   @Nullable rq I(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;

      try {
         if (!jX.H(this.Y.X())) {
            return null;
         }
      } catch (Pl var6) {
         throw a<"v">(var6, 7832935266674712692L, var2);
      }

      jI var4 = jX.o();

      try {
         if (var4.T() == null) {
            return null;
         }
      } catch (Pl var5) {
         throw a<"v">(var5, 7832935266674712692L, var2);
      }

      return var4;
   }

   float H(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      float var4 = Math.max(0.0F, this.Y.X());
      if (CN.V()) {
         var4 = Math.max(var4, F6.i(this.Y.d())) + Math.max(0.0F, this.Y.D());
      }

      return var4;
   }

   void J(Object[] var1) {
      jX.H(this.Y.X(), (VX)var1[0]);
   }

   void L(Object[] var1) {
      jX.D((VX)var1[0]);
   }

   CNw O(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/Qr.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -4672045644743437747
      // 15: lload 2
      // 16: invokedynamic v (JJ)[La/AY; bsm=a/Qr.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 4
      // 1f: aload 0
      // 20: getfield a/Qr.Y La/Wf;
      // 23: invokevirtual a/Wf.u ()La/pD;
      // 26: astore 5
      // 28: ifnonnull 54
      // 2b: aload 5
      // 2d: aload 0
      // 2e: getfield a/Qr.t La/pD;
      // 31: if_acmpeq 66
      // 34: goto 41
      // 37: ldc2_w -4672108796876590103
      // 3a: lload 2
      // 3b: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qr.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: aload 0
      // 42: aload 5
      // 44: putfield a/Qr.t La/pD;
      // 47: goto 54
      // 4a: ldc2_w -4672108796876590103
      // 4d: lload 2
      // 4e: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qr.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: aload 0
      // 55: getfield a/Qr.c La/CNw;
      // 58: aload 5
      // 5a: invokestatic a/CN.M ()F
      // 5d: f2d
      // 5e: invokeinterface a/pD.c (D)La/pD; 3
      // 63: invokevirtual a/CNw.D (La/pD;)V
      // 66: aload 0
      // 67: getfield a/Qr.c La/CNw;
      // 6a: areturn
      // try (21 -> 26): 27 a/Pl
      // try (22 -> 34): 35 a/Pl
   }

   CNw l(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/Qr.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -8691490933177374203
      // 15: lload 2
      // 16: invokedynamic v (JJ)[La/AY; bsm=a/Qr.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 4
      // 1f: aload 0
      // 20: getfield a/Qr.Y La/Wf;
      // 23: invokevirtual a/Wf.u ()La/pD;
      // 26: astore 5
      // 28: ifnonnull 54
      // 2b: aload 5
      // 2d: aload 0
      // 2e: getfield a/Qr.h La/pD;
      // 31: if_acmpeq 60
      // 34: goto 41
      // 37: ldc2_w -8691588859496608863
      // 3a: lload 2
      // 3b: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qr.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: aload 0
      // 42: aload 5
      // 44: putfield a/Qr.h La/pD;
      // 47: goto 54
      // 4a: ldc2_w -8691588859496608863
      // 4d: lload 2
      // 4e: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qr.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: aload 0
      // 55: getfield a/Qr.p La/CNw;
      // 58: aload 5
      // 5a: invokestatic a/CN.j (La/pD;)La/pD;
      // 5d: invokevirtual a/CNw.D (La/pD;)V
      // 60: aload 0
      // 61: getfield a/Qr.p La/CNw;
      // 64: areturn
      // try (21 -> 26): 27 a/Pl
      // try (22 -> 34): 35 a/Pl
   }

   gD O(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: pop
      // 00c: getstatic a/Qr.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: ldc2_w 3945695412824873893
      // 015: lload 2
      // 016: invokedynamic v (JJ)[La/AY; bsm=a/Qr.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b: astore 4
      // 01d: aload 4
      // 01f: aload 0
      // 020: getfield a/Qr.y La/gD;
      // 023: astore 5
      // 025: ifnonnull 12c
      // 028: aload 5
      // 02a: lconst_0
      // 02b: lload 2
      // 02c: lcmp
      // 02d: ifge 12a
      // 030: ifnull 0f7
      // 033: goto 040
      // 036: ldc2_w 3945496193996028417
      // 039: lload 2
      // 03a: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qr.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: athrow
      // 040: aload 0
      // 041: aload 4
      // 043: ifnonnull 12d
      // 046: goto 053
      // 049: ldc2_w 3945496193996028417
      // 04c: lload 2
      // 04d: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qr.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: athrow
      // 053: getfield a/Qr.Y La/Wf;
      // 056: invokevirtual a/Wf.U ()La/pD;
      // 059: aload 0
      // 05a: getfield a/Qr.Z La/pD;
      // 05d: if_acmpne 0f7
      // 060: goto 06d
      // 063: ldc2_w 3945496193996028417
      // 066: lload 2
      // 067: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qr.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: athrow
      // 06d: aload 0
      // 06e: aload 4
      // 070: ifnonnull 12d
      // 073: goto 080
      // 076: ldc2_w 3945496193996028417
      // 079: lload 2
      // 07a: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qr.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: athrow
      // 080: getfield a/Qr.Y La/Wf;
      // 083: invokevirtual a/Wf.d ()La/od;
      // 086: aload 0
      // 087: getfield a/Qr.W La/od;
      // 08a: if_acmpne 0f7
      // 08d: goto 09a
      // 090: ldc2_w 3945496193996028417
      // 093: lload 2
      // 094: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qr.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: athrow
      // 09a: aload 0
      // 09b: aload 4
      // 09d: ifnonnull 12d
      // 0a0: goto 0ad
      // 0a3: ldc2_w 3945496193996028417
      // 0a6: lload 2
      // 0a7: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qr.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: athrow
      // 0ad: getfield a/Qr.Y La/Wf;
      // 0b0: invokevirtual a/Wf.D ()F
      // 0b3: aload 0
      // 0b4: getfield a/Qr.H F
      // 0b7: fcmpl
      // 0b8: ifne 0f7
      // 0bb: goto 0c8
      // 0be: ldc2_w 3945496193996028417
      // 0c1: lload 2
      // 0c2: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qr.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: athrow
      // 0c8: aload 0
      // 0c9: aload 4
      // 0cb: ifnonnull 12d
      // 0ce: goto 0db
      // 0d1: ldc2_w 3945496193996028417
      // 0d4: lload 2
      // 0d5: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qr.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: athrow
      // 0db: getfield a/Qr.Y La/Wf;
      // 0de: invokevirtual a/Wf.X ()F
      // 0e1: f2d
      // 0e2: aload 0
      // 0e3: getfield a/Qr.F D
      // 0e6: dcmpl
      // 0e7: ifeq 132
      // 0ea: goto 0f7
      // 0ed: ldc2_w 3945496193996028417
      // 0f0: lload 2
      // 0f1: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/Qr.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: athrow
      // 0f7: aload 0
      // 0f8: aload 0
      // 0f9: getfield a/Qr.Y La/Wf;
      // 0fc: invokevirtual a/Wf.U ()La/pD;
      // 0ff: putfield a/Qr.Z La/pD;
      // 102: aload 0
      // 103: aload 0
      // 104: getfield a/Qr.Y La/Wf;
      // 107: invokevirtual a/Wf.d ()La/od;
      // 10a: putfield a/Qr.W La/od;
      // 10d: aload 0
      // 10e: aload 0
      // 10f: getfield a/Qr.Y La/Wf;
      // 112: invokevirtual a/Wf.D ()F
      // 115: putfield a/Qr.H F
      // 118: aload 0
      // 119: aload 0
      // 11a: getfield a/Qr.Y La/Wf;
      // 11d: invokevirtual a/Wf.X ()F
      // 120: f2d
      // 121: putfield a/Qr.F D
      // 124: invokestatic a/D.q ()La/D;
      // 127: invokevirtual a/D.M ()La/gD;
      // 12a: astore 5
      // 12c: aload 0
      // 12d: aload 5
      // 12f: putfield a/Qr.y La/gD;
      // 132: aload 5
      // 134: areturn
      // try (20 -> 27): 28 a/Pl
      // try (21 -> 35): 36 a/Pl
      // try (32 -> 45): 46 a/Pl
      // try (40 -> 53): 54 a/Pl
      // try (50 -> 63): 64 a/Pl
      // try (58 -> 71): 72 a/Pl
      // try (68 -> 82): 83 a/Pl
      // try (76 -> 90): 91 a/Pl
      // try (87 -> 102): 103 a/Pl
   }

   @Nullable rq d(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 76462859703098L;

      try {
         if (!jX.N(this.O(new Object[]{var4}).Tl())) {
            return null;
         }
      } catch (Pl var8) {
         throw a<"v">(var8, -8366521006746089692L, var2);
      }

      jI var6 = jX.t();

      try {
         if (var6.T() == null) {
            return null;
         }
      } catch (Pl var7) {
         throw a<"v">(var7, -8366521006746089692L, var2);
      }

      return var6;
   }

   static {
      a();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 38;
         case 1 -> 26;
         case 2 -> 32;
         case 3 -> 44;
         case 4 -> 10;
         case 5 -> 53;
         case 6 -> 54;
         case 7 -> 2;
         case 8 -> 12;
         case 9 -> 36;
         case 10 -> 21;
         case 11 -> 57;
         case 12 -> 27;
         case 13 -> 33;
         case 14 -> 42;
         case 15 -> 62;
         case 16 -> 41;
         case 17 -> 61;
         case 18 -> 7;
         case 19 -> 23;
         case 20 -> 3;
         case 21 -> 22;
         case 22 -> 52;
         case 23 -> 39;
         case 24 -> 50;
         case 25 -> 9;
         case 26 -> 55;
         case 27 -> 20;
         case 28 -> 47;
         case 29 -> 8;
         case 30 -> 31;
         case 31 -> 45;
         case 32 -> 29;
         case 33 -> 17;
         case 34 -> 4;
         case 35 -> 40;
         case 36 -> 16;
         case 37 -> 11;
         case 38 -> 25;
         case 39 -> 43;
         case 40 -> 1;
         case 41 -> 60;
         case 42 -> 34;
         case 43 -> 51;
         case 44 -> 35;
         case 45 -> 46;
         case 46 -> 49;
         case 47 -> 30;
         case 48 -> 58;
         case 49 -> 28;
         case 50 -> 5;
         case 51 -> 48;
         case 52 -> 18;
         case 53 -> 13;
         case 54 -> 19;
         case 55 -> 56;
         case 56 -> 15;
         case 57 -> 63;
         case 58 -> 37;
         case 59 -> 24;
         case 60 -> 6;
         case 61 -> 0;
         case 62 -> 14;
         default -> 59;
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
      b[0] = "_?,h";
      b[1] = "S4y(;\u00183";
      b[2] = "3oB'";
      b[3] = "dJ<\u0018";
      b[4] = "g(\u001f8R\tl'\u000ew3\u0007g,\n-";
      b[5] = "\u0005av'\rdEk1~du< sx\u001byN+,3\u0006\u001c\u0006$w=\u0001n\r{< d";
      b[6] = "6\r\bgy^l\u000e\f^K!2\u0015\u0002 t\u001d5\u001c\\b\u0016";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, Qr.class.getClassLoader());
            b[var4] = var5;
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
      Object var5 = b[var4];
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
            b[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  b[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(335652778216320L, 0L);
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
      Object var5 = b[var4];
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
            b[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(335652778216320L, 0L);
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
                  b[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(335652778216320L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'F' && var8 != 'k' && var8 != 'K' && var8 != 236) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 206) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'v') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'F') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'k') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'K') {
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
         throw new RuntimeException("a/Qr" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
