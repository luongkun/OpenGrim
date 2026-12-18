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
import org.jspecify.annotations.Nullable;

public class cg implements se {
   private final A1 c;
   private final aV D;
   private final CJ9 i;
   private final pY U;
   private final Qr b;
   private final Pq<nR> Z;
   private final oj E;
   private final fs e;
   private final E6 d;
   private static final long a = odd.YM(MethodHandles.lookup().lookupClass());
   private static final Object[] f = new Object[7];
   private static final String[] g = new String[7];

   public cg(A1 var1, E6 var2) {
      this(var1, var2, new Wf());
   }

   public cg(A1 var1, E6 var2, Wf var3) {
      long var4 = a ^ 39129938731493L;
      long var6 = (var4 ^ 126611020431497L) >>> 16;
      int var8 = (int)((var4 ^ 126611020431497L) << 48 >>> 48);
      long var9 = var4 ^ 42411963320050L;
      super();
      this.D = new aV(new iC(), new Kl());
      this.i = new CJ9();
      this.U = new pY();
      this.Z = new Pq<>(() -> {
         var9 = a ^ var9;
         long var3x = var9 ^ 1562367655834L;
         return new nR(this.D, this.i, this.U, var3x, this.H(new Object[0]));
      });
      this.E = new oj(var6, (short)var8, this);
      this.e = new fs();
      this.c = Objects.requireNonNull(var1, null);
      this.d = Objects.requireNonNull(var2, null);
      this.b = new Qr(Objects.requireNonNull(var3, null));
   }

   Qr H(Object[] var1) {
      return this.b;
   }

   @Override
   public Is A(pD var1) {
      long var2 = a ^ 115683017659153L;
      long var4 = var2 ^ 137259041155975L;
      long var6 = var2 ^ 107402643570132L;
      fs var10000 = this.e;
      Object[] var10006 = new Object[]{null, null, Z(new Object[]{var4, var1}), ia.N().K().M()};
      var10006[1] = var6;
      var10006[0] = this;
      return var10000.I(var10006);
   }

   @Override
   public nP h(pD var1, vZ var2) {
      long var3 = a ^ 105639078033928L;
      long var5 = var3 ^ 129693298131614L;
      return new za(this, CFd.j(this.c, Z(new Object[]{var5, var1}), var2));
   }

   @Override
   public CJs w(pD var1) {
      long var2 = a ^ 88146259808076L;
      long var4 = var2 ^ 76741264439258L;
      return new zG(this, new CNw(Z(new Object[]{var4, var1})));
   }

   @Override
   public @Nullable L4 h(CFp var1) {
      return this.d.K(Objects.requireNonNull(var1, null));
   }

   public KN g(_F var1, LB var2) {
      long var3 = a ^ 41463888223853L;
      long var5 = var3 ^ 342380999802L;
      Objects.requireNonNull(var1, null);
      Objects.requireNonNull(var2, null);
      nR var7 = this.Z.K(ia.N().K().M());
      this.E.s(new Object[]{var1, var7, var2, var5});
      var1.c(var7);
      return this.E;
   }

   public void T(_F param1, BV param2, LB param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/cg.a J
      // 03: ldc2_w 116604568457940
      // 06: lxor
      // 07: lstore 4
      // 09: lload 4
      // 0b: dup2
      // 0c: ldc2_w 33559606713977
      // 0f: lxor
      // 10: lstore 6
      // 12: pop2
      // 13: ldc2_w -1067445062461023630
      // 16: lload 4
      // 18: invokedynamic î (JJ)[La/AY; bsm=a/cg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: aload 0
      // 1e: aload 1
      // 1f: aload 3
      // 20: invokevirtual a/cg.g (La/_F;La/LB;)La/KN;
      // 23: astore 9
      // 25: astore 8
      // 27: bipush 0
      // 28: istore 10
      // 2a: aload 2
      // 2b: aload 9
      // 2d: invokevirtual a/BV.x (La/KN;)V
      // 30: aload 8
      // 32: ifnonnull 78
      // 35: bipush 1
      // 36: istore 10
      // 38: iload 10
      // 3a: ifeq 54
      // 3d: aload 0
      // 3e: invokevirtual a/cg.u ()V
      // 41: aload 8
      // 43: ifnull c5
      // 46: goto 54
      // 49: ldc2_w -1067531535969663274
      // 4c: lload 4
      // 4e: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: aload 0
      // 55: getfield a/cg.E La/oj;
      // 58: lload 6
      // 5a: bipush 1
      // 5b: anewarray 4
      // 5e: dup_x2
      // 5f: dup_x2
      // 60: pop
      // 61: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 64: bipush 0
      // 65: swap
      // 66: aastore
      // 67: invokevirtual a/oj.t ([Ljava/lang/Object;)V
      // 6a: goto 78
      // 6d: ldc2_w -1067531535969663274
      // 70: lload 4
      // 72: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: goto c5
      // 7b: astore 11
      // 7d: aload 8
      // 7f: ifnonnull 99
      // 82: iload 10
      // 84: ifeq 9e
      // 87: aload 0
      // 88: invokevirtual a/cg.u ()V
      // 8b: goto 99
      // 8e: ldc2_w -1067531535969663274
      // 91: lload 4
      // 93: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: athrow
      // 99: aload 8
      // 9b: ifnull c2
      // 9e: aload 0
      // 9f: getfield a/cg.E La/oj;
      // a2: lload 6
      // a4: bipush 1
      // a5: anewarray 4
      // a8: dup_x2
      // a9: dup_x2
      // aa: pop
      // ab: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // ae: bipush 0
      // af: swap
      // b0: aastore
      // b1: invokevirtual a/oj.t ([Ljava/lang/Object;)V
      // b4: goto c2
      // b7: ldc2_w -1067531535969663274
      // ba: lload 4
      // bc: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c1: athrow
      // c2: aload 11
      // c4: athrow
      // c5: return
      // try (21 -> 28): 58 null
      // try (30 -> 52): 53 java/lang/IllegalArgumentException
      // try (28 -> 34): 35 java/lang/IllegalArgumentException
      // try (58 -> 61): 58 null
      // try (61 -> 65): 66 java/lang/IllegalArgumentException
      // try (70 -> 85): 86 java/lang/IllegalArgumentException
   }

   public void u() {
      long var1 = a ^ 50607062959320L;
      long var3 = var1 ^ 79094403002466L;
      this.E.V(new Object[]{var3});
   }

   public void e() {
      long var1 = a ^ 43928842383984L;
      long var3 = var1 ^ 24111882811840L;
      this.U.b(new Object[]{var3});
   }

   public long l() {
      return this.U.L(new Object[0]);
   }

   static pD Z(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast a/pD
      // 07: astore 1
      // 08: dup
      // 09: bipush 0
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 2
      // 12: pop
      // 13: getstatic a/cg.a J
      // 16: lload 2
      // 17: lxor
      // 18: lstore 2
      // 19: ldc2_w 8689555804761330634
      // 1c: lload 2
      // 1d: invokedynamic î (JJ)[La/AY; bsm=a/cg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: astore 4
      // 24: aload 1
      // 25: aload 4
      // 27: ifnonnull 8a
      // 2a: aconst_null
      // 2b: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 2e: pop
      // 2f: aload 1
      // 30: lload 2
      // 31: lconst_0
      // 32: lcmp
      // 33: iflt 78
      // 36: instanceof a/N
      // 39: ifne 77
      // 3c: goto 49
      // 3f: ldc2_w 8689538324945162094
      // 42: lload 2
      // 43: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: aload 1
      // 4a: lload 2
      // 4b: ldc2_w -2282748088703456325
      // 4e: lcmp
      // 4f: ifle 8a
      // 52: aload 4
      // 54: ifnonnull 8a
      // 57: goto 64
      // 5a: ldc2_w 8689538324945162094
      // 5d: lload 2
      // 5e: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: instanceof a/ny
      // 67: ifeq 98
      // 6a: goto 77
      // 6d: ldc2_w 8689538324945162094
      // 70: lload 2
      // 71: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: athrow
      // 77: aload 1
      // 78: aload 4
      // 7a: ifnonnull b1
      // 7d: goto 8a
      // 80: ldc2_w 8689538324945162094
      // 83: lload 2
      // 84: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: athrow
      // 8a: invokeinterface a/pD.properties ()La/m; 1
      // 8f: invokevirtual a/m.Ci ()La/KO;
      // 92: getstatic a/KO.O La/KO;
      // 95: if_acmpeq b0
      // 98: new java/lang/IllegalArgumentException
      // 9b: dup
      // 9c: aload 1
      // 9d: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // a0: pop
      // a1: aconst_null
      // a2: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // a5: athrow
      // a6: ldc2_w 8689538324945162094
      // a9: lload 2
      // aa: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af: athrow
      // b0: aload 1
      // b1: areturn
      // try (21 -> 34): 35 java/lang/IllegalArgumentException
      // try (24 -> 46): 47 java/lang/IllegalArgumentException
      // try (39 -> 53): 54 java/lang/IllegalArgumentException
      // try (51 -> 61): 62 java/lang/IllegalArgumentException
      // try (66 -> 78): 78 java/lang/IllegalArgumentException
   }

   static {
      a();
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 43;
         case 1 -> 5;
         case 2 -> 34;
         case 3 -> 8;
         case 4 -> 44;
         case 5 -> 29;
         case 6 -> 45;
         case 7 -> 14;
         case 8 -> 59;
         case 9 -> 50;
         case 10 -> 58;
         case 11 -> 47;
         case 12 -> 10;
         case 13 -> 24;
         case 14 -> 38;
         case 15 -> 9;
         case 16 -> 25;
         case 17 -> 42;
         case 18 -> 2;
         case 19 -> 32;
         case 20 -> 41;
         case 21 -> 15;
         case 22 -> 28;
         case 23 -> 40;
         case 24 -> 17;
         case 25 -> 60;
         case 26 -> 53;
         case 27 -> 13;
         case 28 -> 61;
         case 29 -> 3;
         case 30 -> 54;
         case 31 -> 51;
         case 32 -> 63;
         case 33 -> 26;
         case 34 -> 12;
         case 35 -> 22;
         case 36 -> 16;
         case 37 -> 49;
         case 38 -> 4;
         case 39 -> 19;
         case 40 -> 20;
         case 41 -> 35;
         case 42 -> 31;
         case 43 -> 33;
         case 44 -> 11;
         case 45 -> 6;
         case 46 -> 56;
         case 47 -> 62;
         case 48 -> 46;
         case 49 -> 30;
         case 50 -> 57;
         case 51 -> 48;
         case 52 -> 23;
         case 53 -> 36;
         case 54 -> 0;
         case 55 -> 39;
         case 56 -> 37;
         case 57 -> 55;
         case 58 -> 1;
         case 59 -> 27;
         case 60 -> 52;
         case 61 -> 7;
         case 62 -> 21;
         default -> 18;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      f[0] = "@1xS";
      f[1] = "-\u0016P\u000b*\u0012&\u0019ADM\u0012+\u0012A\u000bh?5\u0010S\u0007a\u001032^\ta\u000e3\u001eI\u0004";
      f[2] = "ZM\u001a8";
      f[3] = "cw&)H-\u0003";
      f[4] = "e+\u0010Iz\u0006n$\u0001\u0006\u001b\be/\u0005\\";
      f[5] = "Z\n}?D[P\u0010,\u000eR4SVy0\u0005H\u001bWyt;\rUU{0GETU?\u000e";
      f[6] = "@+?RWA@\u007fdN-~yu6Q\u001c\u0019\t4iRR#";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, cg.class.getClassLoader());
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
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
            var12 = b(313281601188216L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(313281601188216L, 0L);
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
            var23 = b(313281601188216L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 197 && var8 != 165 && var8 != 'X' && var8 != 201) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'Z') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 238) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 197) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 165) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'X') {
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
         throw new RuntimeException("a/cg" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
