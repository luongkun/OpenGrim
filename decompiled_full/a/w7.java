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

public class w7 {
   private final CNw T = new CNw(od.L);
   private @Nullable yZ K;
   private @Nullable Hs F;
   private @Nullable pD m;
   private int H;
   private int Z;
   private ls M = ls.G(0.0, 0.0);
   private Gz P = Gz.G;
   private static String B;
   private static final long a = odd.yp(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[8];
   private static final String[] c = new String[8];

   public void F(pD param1, @Nullable yZ param2, ls param3, Gz param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/w7.a J
      // 03: ldc2_w 72641839039156
      // 06: lxor
      // 07: lstore 5
      // 09: lload 5
      // 0b: dup2
      // 0c: ldc2_w 8251356401215
      // 0f: lxor
      // 10: lstore 7
      // 12: pop2
      // 13: ldc2_w 4226171272865982182
      // 16: lload 5
      // 18: invokedynamic d (JJ)Ljava/lang/String; bsm=a/w7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: aload 0
      // 1e: getfield a/w7.T La/CNw;
      // 21: aload 1
      // 22: invokevirtual a/CNw.D (La/pD;)V
      // 25: astore 9
      // 27: aload 0
      // 28: aload 0
      // 29: getfield a/w7.T La/CNw;
      // 2c: invokestatic a/w8.q (La/CNw;)La/w8;
      // 2f: getstatic a/w8.K La/w8;
      // 32: if_acmpne 44
      // 35: aload 2
      // 36: goto 45
      // 39: ldc2_w 4226217362302976944
      // 3c: lload 5
      // 3e: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/w7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: athrow
      // 44: aconst_null
      // 45: putfield a/w7.K La/yZ;
      // 48: aload 0
      // 49: aload 9
      // 4b: ifnonnull 8f
      // 4e: aload 4
      // 50: putfield a/w7.P La/Gz;
      // 53: aload 0
      // 54: getfield a/w7.K La/yZ;
      // 57: ifnonnull 80
      // 5a: goto 68
      // 5d: ldc2_w 4226217362302976944
      // 60: lload 5
      // 62: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/w7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: aload 0
      // 69: aconst_null
      // 6a: putfield a/w7.F La/Hs;
      // 6d: aload 9
      // 6f: ifnull d9
      // 72: goto 80
      // 75: ldc2_w 4226217362302976944
      // 78: lload 5
      // 7a: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/w7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: athrow
      // 80: aload 0
      // 81: goto 8f
      // 84: ldc2_w 4226217362302976944
      // 87: lload 5
      // 89: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/w7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: athrow
      // 8f: aload 1
      // 90: aload 0
      // 91: getfield a/w7.K La/yZ;
      // 94: invokeinterface a/yZ.B ()La/FR; 1
      // 99: invokeinterface a/FR.O ()I 1
      // 9e: aload 0
      // 9f: getfield a/w7.K La/yZ;
      // a2: invokeinterface a/yZ.B ()La/FR; 1
      // a7: invokeinterface a/FR.T ()I 1
      // ac: aload 3
      // ad: lload 7
      // af: bipush 5
      // b0: anewarray 4
      // b3: dup_x2
      // b4: dup_x2
      // b5: pop
      // b6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b9: bipush 4
      // ba: swap
      // bb: aastore
      // bc: dup_x1
      // bd: swap
      // be: bipush 3
      // bf: swap
      // c0: aastore
      // c1: dup_x1
      // c2: swap
      // c3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // c6: bipush 2
      // c7: swap
      // c8: aastore
      // c9: dup_x1
      // ca: swap
      // cb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // ce: bipush 1
      // cf: swap
      // d0: aastore
      // d1: dup_x1
      // d2: swap
      // d3: bipush 0
      // d4: swap
      // d5: aastore
      // d6: invokevirtual a/w7.N ([Ljava/lang/Object;)V
      // d9: aload 0
      // da: aload 3
      // db: putfield a/w7.M La/ls;
      // de: return
      // try (18 -> 26): 26 a/Pl
      // try (31 -> 40): 41 a/Pl
      // try (35 -> 50): 51 a/Pl
      // try (45 -> 56): 57 a/Pl
   }

   public void b(So param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/w7.a J
      // 03: ldc2_w 85847633190780
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 7453013607640365870
      // 0b: lload 3
      // 0c: invokedynamic d (JJ)Ljava/lang/String; bsm=a/w7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: aload 0
      // 14: aload 5
      // 16: ifnonnull 3f
      // 19: getfield a/w7.K La/yZ;
      // 1c: ifnonnull 3e
      // 1f: goto 2c
      // 22: ldc2_w 7453042104605154936
      // 25: lload 3
      // 26: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/w7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: aload 1
      // 2d: aload 2
      // 2e: invokeinterface a/So.D (Ljava/lang/String;)V 2
      // 33: return
      // 34: ldc2_w 7453042104605154936
      // 37: lload 3
      // 38: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/w7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: aload 0
      // 3f: getfield a/w7.F La/Hs;
      // 42: invokevirtual a/Hs.vS ()Z
      // 45: ifeq 6d
      // 48: aload 1
      // 49: aload 2
      // 4a: aload 0
      // 4b: getfield a/w7.K La/yZ;
      // 4e: invokeinterface a/yZ.B ()La/FR; 1
      // 53: getstatic a/CB.A La/CB;
      // 56: invokeinterface a/So.W (Ljava/lang/String;La/FR;La/CB;)V 4
      // 5b: aload 5
      // 5d: ifnull 85
      // 60: goto 6d
      // 63: ldc2_w 7453042104605154936
      // 66: lload 3
      // 67: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/w7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: aload 1
      // 6e: aload 2
      // 6f: aload 0
      // 70: getfield a/w7.K La/yZ;
      // 73: invokeinterface a/So.X (Ljava/lang/String;La/yZ;)V 3
      // 78: goto 85
      // 7b: ldc2_w 7453042104605154936
      // 7e: lload 3
      // 7f: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/w7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: athrow
      // 85: return
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 22): 22 a/Pl
      // try (27 -> 39): 40 a/Pl
      // try (30 -> 49): 50 a/Pl
   }

   public void a(RE var1) {
      Ww.P(var1, this.T, this.F, this.M, this.P);
   }

   private void N(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 4
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 5
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast java/lang/Integer
      // 012: invokevirtual java/lang/Integer.intValue ()I
      // 015: istore 3
      // 016: dup
      // 017: bipush 2
      // 018: aaload
      // 019: checkcast java/lang/Integer
      // 01c: invokevirtual java/lang/Integer.intValue ()I
      // 01f: istore 2
      // 020: dup
      // 021: bipush 0
      // 022: aaload
      // 023: checkcast a/pD
      // 026: astore 7
      // 028: dup
      // 029: bipush 3
      // 02a: aaload
      // 02b: checkcast a/ls
      // 02e: astore 4
      // 030: pop
      // 031: getstatic a/w7.a J
      // 034: lload 5
      // 036: lxor
      // 037: lstore 5
      // 039: ldc2_w -3708120137259167542
      // 03c: lload 5
      // 03e: invokedynamic d (JJ)Ljava/lang/String; bsm=a/w7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: astore 8
      // 045: aload 0
      // 046: aload 8
      // 048: ifnonnull 103
      // 04b: getfield a/w7.F La/Hs;
      // 04e: ifnull 0ea
      // 051: goto 05f
      // 054: ldc2_w -3707880533775436388
      // 057: lload 5
      // 059: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/w7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: athrow
      // 05f: aload 7
      // 061: aload 0
      // 062: getfield a/w7.m La/pD;
      // 065: if_acmpne 0ea
      // 068: goto 076
      // 06b: ldc2_w -3707880533775436388
      // 06e: lload 5
      // 070: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/w7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: athrow
      // 076: iload 3
      // 077: aload 0
      // 078: lload 5
      // 07a: lconst_1
      // 07b: lcmp
      // 07c: iflt 0c9
      // 07f: aload 8
      // 081: ifnonnull 0c9
      // 084: goto 092
      // 087: ldc2_w -3707880533775436388
      // 08a: lload 5
      // 08c: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/w7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: athrow
      // 092: getfield a/w7.H I
      // 095: if_icmpne 0ea
      // 098: goto 0a6
      // 09b: ldc2_w -3707880533775436388
      // 09e: lload 5
      // 0a0: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/w7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: athrow
      // 0a6: iload 2
      // 0a7: aload 8
      // 0a9: ifnonnull 0e6
      // 0ac: goto 0ba
      // 0af: ldc2_w -3707880533775436388
      // 0b2: lload 5
      // 0b4: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/w7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: athrow
      // 0ba: aload 0
      // 0bb: goto 0c9
      // 0be: ldc2_w -3707880533775436388
      // 0c1: lload 5
      // 0c3: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/w7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: athrow
      // 0c9: getfield a/w7.Z I
      // 0cc: if_icmpne 0ea
      // 0cf: aload 4
      // 0d1: aload 0
      // 0d2: getfield a/w7.M La/ls;
      // 0d5: invokevirtual a/ls.equals (Ljava/lang/Object;)Z
      // 0d8: goto 0e6
      // 0db: ldc2_w -3707880533775436388
      // 0de: lload 5
      // 0e0: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/w7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: athrow
      // 0e6: ifeq 0ea
      // 0e9: return
      // 0ea: aload 0
      // 0eb: aload 7
      // 0ed: iload 3
      // 0ee: iload 2
      // 0ef: aload 4
      // 0f1: invokestatic a/Hs.R (La/pD;IILa/ls;)La/Hs;
      // 0f4: putfield a/w7.F La/Hs;
      // 0f7: aload 0
      // 0f8: aload 7
      // 0fa: putfield a/w7.m La/pD;
      // 0fd: aload 0
      // 0fe: iload 3
      // 0ff: putfield a/w7.H I
      // 102: aload 0
      // 103: iload 2
      // 104: putfield a/w7.Z I
      // 107: return
      // try (38 -> 43): 44 a/Pl
      // try (41 -> 52): 53 a/Pl
      // try (48 -> 65): 66 a/Pl
      // try (57 -> 72): 73 a/Pl
      // try (70 -> 80): 81 a/Pl
      // try (77 -> 86): 87 a/Pl
      // try (91 -> 97): 98 a/Pl
   }

   public static void M(String var0) {
      B = var0;
   }

   public static String A() {
      return B;
   }

   static {
      long var0 = a ^ 11189267889400L;
      a();
      if (a<"d">(4965825921919899818L, var0) != null) {
         a<"d">("nNFv8b", 4965940805515155399L, var0);
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      }

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 60;
         case 1 -> 6;
         case 2 -> 45;
         case 3 -> 13;
         case 4 -> 0;
         case 5 -> 30;
         case 6 -> 24;
         case 7 -> 25;
         case 8 -> 43;
         case 9 -> 26;
         case 10 -> 37;
         case 11 -> 11;
         case 12 -> 48;
         case 13 -> 29;
         case 14 -> 12;
         case 15 -> 57;
         case 16 -> 56;
         case 17 -> 46;
         case 18 -> 3;
         case 19 -> 22;
         case 20 -> 20;
         case 21 -> 54;
         case 22 -> 51;
         case 23 -> 55;
         case 24 -> 49;
         case 25 -> 14;
         case 26 -> 4;
         case 27 -> 44;
         case 28 -> 33;
         case 29 -> 28;
         case 30 -> 7;
         case 31 -> 5;
         case 32 -> 53;
         case 33 -> 9;
         case 34 -> 59;
         case 35 -> 8;
         case 36 -> 36;
         case 37 -> 34;
         case 38 -> 1;
         case 39 -> 2;
         case 40 -> 19;
         case 41 -> 27;
         case 42 -> 16;
         case 43 -> 18;
         case 44 -> 62;
         case 45 -> 23;
         case 46 -> 42;
         case 47 -> 50;
         case 48 -> 21;
         case 49 -> 10;
         case 50 -> 32;
         case 51 -> 35;
         case 52 -> 63;
         case 53 -> 47;
         case 54 -> 41;
         case 55 -> 39;
         case 56 -> 31;
         case 57 -> 15;
         case 58 -> 17;
         case 59 -> 38;
         case 60 -> 52;
         case 61 -> 40;
         case 62 -> 61;
         default -> 58;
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

      c[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      b[0] = "\u0011M\u001f\u007f";
      b[1] = "6}Z~I2=rK14*.uBx";
      b[2] = "B\u0006ae";
      b[3] = void.class;
      c[3] = "java/lang/Void";
      b[4] = "y_\u001d?7FrP\fpVHy[\b*";
      b[5] = "m\u0012\u001aYj;xR\u001b%D\u0006{PL\u001eutfT\u001c%";
      b[6] = "[yQ{[lN9P\u0007UQ\f~\u0006{\u00072Ln\u00067<hO<B<_(_<\u000e\u0007";
      b[7] = "i7\u0015Jh8|w\u00146J\u0005\u007fuC\rwwbq\u001365bl8\u0000Dol:sz";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, w7.class.getClassLoader());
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

      String var6 = c[var4];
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
            var12 = b(313796495006019L, 0L);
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

      String var6 = c[var4];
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
            var23 = b(313796495006019L, 0L);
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
            var23 = b(313796495006019L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'I' && var8 != 'z' && var8 != 'k' && var8 != 'y') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'X') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'd') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'I') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'z') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'k') {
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
         throw new RuntimeException("a/w7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
