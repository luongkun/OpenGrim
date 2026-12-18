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
import java.util.List;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.function.BooleanSupplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class oN implements F5 {
   private final gF b;
   private final CE4 v = new CE4();
   private final qk S = new qk();
   private @Nullable Pe B;
   private @Nullable BV w;
   private float U = 1.0F;
   private long c;
   private float n = Float.NaN;
   private float R = Float.NaN;
   private boolean d;
   private final List<BooleanSupplier> a = new ArrayList<>();
   private static int V;
   private static final long e = odd.PM(MethodHandles.lookup().lookupClass());
   private static final String f;
   private static final long g;
   private static final Object[] h = new Object[16];
   private static final String[] i = new String[16];

   public oN(gF var1) {
      this.b = Objects.requireNonNull(var1, null);
      sN.s(this.v);
      this.v.v(ZQ.J);
   }

   public CE4 e() {
      return this.v;
   }

   public float h() {
      return this.U;
   }

   public long l() {
      return this.c;
   }

   public void u(BooleanSupplier var1) {
      this.a.add(Objects.requireNonNull(var1, null));
   }

   public qk J() {
      return this.S;
   }

   public void N(float var1, float var2) {
      long var3 = e ^ 93413310468111L;
      this.q();
      a<"k">(4012235669637516123L, var3);
      Objects.requireNonNull(this.w).B().L(var1, var2);

      try {
         if (a<"k">(4012291293966355416L, var3)) {
            a<"k">(new String[3], 4012576775520225071L, var3);
         }
      } catch (Pl var6) {
         throw a<"k">(var6, 4012162475206688080L, var3);
      }
   }

   public O V(gM var1) {
      return O.t(this.q(), this.v, var1, this.S);
   }

   public Pe q() {
      long var1 = e ^ 105540711717763L;
      String[] var10000 = a<"k">(-4890249363450445609L, var1);
      Pe var4 = this.B;
      String[] var3 = var10000;

      try {
         if (var3 == null) {
            return var4;
         }

         if (var4 != null) {
            return var4;
         }
      } catch (Pl var6) {
         throw a<"k">(var6, -4890315957592312100L, var1);
      }

      var4 = this.b.h().e(ka.k);
      BV var5 = new BV(this.b.a(), var4);
      var5.o(Q.R, new cJ(this.S));
      var5.B().L(new R());
      this.B = var4;
      this.w = var5;
      this.b.S(new NS(f, var5, () -> this.U));
      return var4;
   }

   @EventHandler(priority = Priority.HIGH)
   public void M(JR param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/oN.e J
      // 003: ldc2_w 61684284942671
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 62437942408836
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 85879311158427
      // 014: lxor
      // 015: lstore 6
      // 017: pop2
      // 018: ldc2_w 5687553722208563739
      // 01b: lload 2
      // 01c: invokedynamic k (JJ)[Ljava/lang/String; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: aload 0
      // 022: getfield a/oN.w La/BV;
      // 025: astore 9
      // 027: astore 8
      // 029: aload 1
      // 02a: invokevirtual a/JR.w ()Z
      // 02d: ifne 07f
      // 030: aload 9
      // 032: ifnull 07f
      // 035: goto 042
      // 038: ldc2_w 5687620195817669648
      // 03b: lload 2
      // 03c: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: athrow
      // 042: aload 0
      // 043: aload 8
      // 045: ifnull 079
      // 048: goto 055
      // 04b: ldc2_w 5687620195817669648
      // 04e: lload 2
      // 04f: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: athrow
      // 055: getfield a/oN.S La/qk;
      // 058: invokevirtual a/qk.E ()Z
      // 05b: ifeq 07f
      // 05e: goto 06b
      // 061: ldc2_w 5687620195817669648
      // 064: lload 2
      // 065: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: athrow
      // 06b: aload 0
      // 06c: goto 079
      // 06f: ldc2_w 5687620195817669648
      // 072: lload 2
      // 073: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: athrow
      // 079: getfield a/oN.d Z
      // 07c: ifeq 08a
      // 07f: return
      // 080: ldc2_w 5687620195817669648
      // 083: lload 2
      // 084: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: athrow
      // 08a: aload 1
      // 08b: invokevirtual a/JR.H ()La/aW;
      // 08e: lload 6
      // 090: bipush 2
      // 091: anewarray 4
      // 094: dup_x2
      // 095: dup_x2
      // 096: pop
      // 097: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 09a: bipush 1
      // 09b: swap
      // 09c: aastore
      // 09d: dup_x1
      // 09e: swap
      // 09f: bipush 0
      // 0a0: swap
      // 0a1: aastore
      // 0a2: invokestatic a/oN.u ([Ljava/lang/Object;)La/fS;
      // 0a5: astore 10
      // 0a7: aload 10
      // 0a9: getstatic a/fS.NONE La/fS;
      // 0ac: if_acmpne 0ba
      // 0af: return
      // 0b0: ldc2_w 5687620195817669648
      // 0b3: lload 2
      // 0b4: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: athrow
      // 0ba: aload 0
      // 0bb: lload 4
      // 0bd: bipush 1
      // 0be: anewarray 4
      // 0c1: dup_x2
      // 0c2: dup_x2
      // 0c3: pop
      // 0c4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c7: bipush 0
      // 0c8: swap
      // 0c9: aastore
      // 0ca: invokevirtual a/oN.O ([Ljava/lang/Object;)Z
      // 0cd: istore 11
      // 0cf: aload 0
      // 0d0: aload 8
      // 0d2: ifnull 120
      // 0d5: aload 9
      // 0d7: invokevirtual a/BV.B ()La/oB;
      // 0da: aload 10
      // 0dc: aload 1
      // 0dd: invokevirtual a/JR.G ()D
      // 0e0: aload 0
      // 0e1: getfield a/oN.U F
      // 0e4: f2d
      // 0e5: ddiv
      // 0e6: d2f
      // 0e7: aload 1
      // 0e8: invokevirtual a/JR.X ()D
      // 0eb: aload 0
      // 0ec: getfield a/oN.U F
      // 0ef: f2d
      // 0f0: ddiv
      // 0f1: d2f
      // 0f2: invokestatic java/lang/System.nanoTime ()J
      // 0f5: invokevirtual a/oB.P (La/fS;FFJ)Z
      // 0f8: putfield a/oN.d Z
      // 0fb: aload 0
      // 0fc: getfield a/oN.S La/qk;
      // 0ff: invokevirtual a/qk.I ()Z
      // 102: ifne 175
      // 105: goto 112
      // 108: ldc2_w 5687620195817669648
      // 10b: lload 2
      // 10c: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: athrow
      // 112: aload 0
      // 113: goto 120
      // 116: ldc2_w 5687620195817669648
      // 119: lload 2
      // 11a: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: athrow
      // 120: getfield a/oN.S La/qk;
      // 123: invokevirtual a/qk.l ()Z
      // 126: aload 8
      // 128: ifnull 13d
      // 12b: ifne 175
      // 12e: goto 13b
      // 131: ldc2_w 5687620195817669648
      // 134: lload 2
      // 135: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: athrow
      // 13b: iload 11
      // 13d: aload 8
      // 13f: ifnull 172
      // 142: ifne 175
      // 145: goto 152
      // 148: ldc2_w 5687620195817669648
      // 14b: lload 2
      // 14c: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: athrow
      // 152: aload 0
      // 153: lload 4
      // 155: bipush 1
      // 156: anewarray 4
      // 159: dup_x2
      // 15a: dup_x2
      // 15b: pop
      // 15c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 15f: bipush 0
      // 160: swap
      // 161: aastore
      // 162: invokevirtual a/oN.O ([Ljava/lang/Object;)Z
      // 165: goto 172
      // 168: ldc2_w 5687620195817669648
      // 16b: lload 2
      // 16c: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: athrow
      // 172: ifeq 187
      // 175: aload 1
      // 176: bipush 1
      // 177: invokevirtual a/JR.e (Z)V
      // 17a: goto 187
      // 17d: ldc2_w 5687620195817669648
      // 180: lload 2
      // 181: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: athrow
      // 187: return
      // try (21 -> 26): 27 a/Pl
      // try (24 -> 34): 35 a/Pl
      // try (31 -> 42): 43 a/Pl
      // try (39 -> 48): 49 a/Pl
      // try (53 -> 56): 56 a/Pl
      // try (79 -> 83): 83 a/Pl
      // try (100 -> 127): 128 a/Pl
      // try (103 -> 133): 134 a/Pl
      // try (138 -> 143): 144 a/Pl
      // try (149 -> 152): 153 a/Pl
      // try (151 -> 169): 170 a/Pl
      // try (174 -> 178): 179 a/Pl
   }

   @EventHandler(priority = Priority.HIGH)
   public void L(JK param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/oN.e J
      // 03: ldc2_w 62723460056425
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 63614824913570
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w 7118008394280803901
      // 14: lload 2
      // 15: invokedynamic k (JJ)[Ljava/lang/String; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: aload 0
      // 1b: getfield a/oN.w La/BV;
      // 1e: astore 7
      // 20: astore 6
      // 22: aload 1
      // 23: invokevirtual a/JK.y ()La/fS;
      // 26: astore 8
      // 28: aload 1
      // 29: invokevirtual a/JK.w ()Z
      // 2c: ifne b2
      // 2f: aload 7
      // 31: ifnull b2
      // 34: goto 41
      // 37: ldc2_w 7118077186906974262
      // 3a: lload 2
      // 3b: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: aload 0
      // 42: lload 4
      // 44: bipush 1
      // 45: anewarray 4
      // 48: dup_x2
      // 49: dup_x2
      // 4a: pop
      // 4b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4e: bipush 0
      // 4f: swap
      // 50: aastore
      // 51: invokevirtual a/oN.O ([Ljava/lang/Object;)Z
      // 54: ifeq b2
      // 57: goto 64
      // 5a: ldc2_w 7118077186906974262
      // 5d: lload 2
      // 5e: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: aload 8
      // 66: aload 6
      // 68: ifnull 9a
      // 6b: goto 78
      // 6e: ldc2_w 7118077186906974262
      // 71: lload 2
      // 72: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: getstatic a/fS.NONE La/fS;
      // 7b: if_acmpeq b2
      // 7e: goto 8b
      // 81: ldc2_w 7118077186906974262
      // 84: lload 2
      // 85: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: athrow
      // 8b: aload 8
      // 8d: goto 9a
      // 90: ldc2_w 7118077186906974262
      // 93: lload 2
      // 94: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: athrow
      // 9a: invokevirtual a/fS.i ()Z
      // 9d: aload 6
      // 9f: ifnull c5
      // a2: ifeq b3
      // a5: goto b2
      // a8: ldc2_w 7118077186906974262
      // ab: lload 2
      // ac: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1: athrow
      // b2: return
      // b3: aload 7
      // b5: invokevirtual a/BV.B ()La/oB;
      // b8: aload 8
      // ba: aload 1
      // bb: invokevirtual a/JK.J ()I
      // be: bipush 0
      // bf: invokestatic java/lang/System.nanoTime ()J
      // c2: invokevirtual a/oB.Z (La/fS;IZJ)Z
      // c5: ifne dd
      // c8: aload 8
      // ca: getstatic a/fS.ESCAPE La/fS;
      // cd: if_acmpne ef
      // d0: goto dd
      // d3: ldc2_w 7118077186906974262
      // d6: lload 2
      // d7: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dc: athrow
      // dd: aload 1
      // de: bipush 1
      // df: invokevirtual a/JK.e (Z)V
      // e2: goto ef
      // e5: ldc2_w 7118077186906974262
      // e8: lload 2
      // e9: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ee: athrow
      // ef: return
      // try (20 -> 25): 26 a/Pl
      // try (23 -> 43): 44 a/Pl
      // try (30 -> 51): 52 a/Pl
      // try (48 -> 58): 59 a/Pl
      // try (56 -> 64): 65 a/Pl
      // try (69 -> 73): 74 a/Pl
      // try (87 -> 91): 92 a/Pl
      // try (88 -> 99): 100 a/Pl
   }

   @EventHandler(priority = Priority.HIGH)
   public void d(Je param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/oN.e J
      // 03: ldc2_w 86356526164312
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 86152624486035
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -3532711711020305908
      // 14: lload 2
      // 15: invokedynamic k (JJ)[Ljava/lang/String; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: aload 0
      // 1b: getfield a/oN.w La/BV;
      // 1e: astore 7
      // 20: astore 6
      // 22: aload 1
      // 23: invokevirtual a/Je.w ()Z
      // 26: ifne 70
      // 29: aload 7
      // 2b: ifnull 70
      // 2e: goto 3b
      // 31: ldc2_w -3532780353050098681
      // 34: lload 2
      // 35: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: aload 0
      // 3c: lload 4
      // 3e: bipush 1
      // 3f: anewarray 4
      // 42: dup_x2
      // 43: dup_x2
      // 44: pop
      // 45: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 48: bipush 0
      // 49: swap
      // 4a: aastore
      // 4b: invokevirtual a/oN.O ([Ljava/lang/Object;)Z
      // 4e: aload 6
      // 50: ifnull 80
      // 53: goto 60
      // 56: ldc2_w -3532780353050098681
      // 59: lload 2
      // 5a: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: athrow
      // 60: ifne 71
      // 63: goto 70
      // 66: ldc2_w -3532780353050098681
      // 69: lload 2
      // 6a: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: return
      // 71: aload 7
      // 73: invokevirtual a/BV.B ()La/oB;
      // 76: aload 1
      // 77: invokevirtual a/Je.G ()C
      // 7a: invokestatic java/lang/System.nanoTime ()J
      // 7d: invokevirtual a/oB.w (IJ)Z
      // 80: ifeq 95
      // 83: aload 1
      // 84: bipush 1
      // 85: invokevirtual a/Je.e (Z)V
      // 88: goto 95
      // 8b: ldc2_w -3532780353050098681
      // 8e: lload 2
      // 8f: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: athrow
      // 95: return
      // try (17 -> 22): 23 a/Pl
      // try (20 -> 41): 42 a/Pl
      // try (27 -> 47): 48 a/Pl
      // try (59 -> 63): 64 a/Pl
   }

   @EventHandler(priority = Priority.HIGH)
   public void i(Jz param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/oN.e J
      // 003: ldc2_w 27632030616607
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 28523412214740
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: ldc2_w -6071381430728140981
      // 014: lload 2
      // 015: invokedynamic k (JJ)[Ljava/lang/String; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: aload 0
      // 01b: getfield a/oN.w La/BV;
      // 01e: astore 7
      // 020: aload 0
      // 021: lload 4
      // 023: bipush 1
      // 024: anewarray 4
      // 027: dup_x2
      // 028: dup_x2
      // 029: pop
      // 02a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 02d: bipush 0
      // 02e: swap
      // 02f: aastore
      // 030: invokevirtual a/oN.O ([Ljava/lang/Object;)Z
      // 033: istore 8
      // 035: astore 6
      // 037: aload 1
      // 038: invokevirtual a/Jz.w ()Z
      // 03b: ifne 09d
      // 03e: aload 7
      // 040: ifnull 09d
      // 043: goto 050
      // 046: ldc2_w -6071312617698877120
      // 049: lload 2
      // 04a: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: athrow
      // 050: iload 8
      // 052: aload 6
      // 054: ifnull 0ca
      // 057: goto 064
      // 05a: ldc2_w -6071312617698877120
      // 05d: lload 2
      // 05e: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: athrow
      // 064: ifne 09e
      // 067: goto 074
      // 06a: ldc2_w -6071312617698877120
      // 06d: lload 2
      // 06e: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: athrow
      // 074: aload 0
      // 075: getfield a/oN.S La/qk;
      // 078: invokevirtual a/qk.E ()Z
      // 07b: aload 6
      // 07d: ifnull 0ca
      // 080: goto 08d
      // 083: ldc2_w -6071312617698877120
      // 086: lload 2
      // 087: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: athrow
      // 08d: ifne 09e
      // 090: goto 09d
      // 093: ldc2_w -6071312617698877120
      // 096: lload 2
      // 097: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: athrow
      // 09d: return
      // 09e: aload 7
      // 0a0: invokevirtual a/BV.B ()La/oB;
      // 0a3: fconst_0
      // 0a4: aload 1
      // 0a5: invokevirtual a/Jz.Q ()D
      // 0a8: dneg
      // 0a9: d2f
      // 0aa: ldc_w 40.0
      // 0ad: fmul
      // 0ae: aload 1
      // 0af: invokevirtual a/Jz.C ()D
      // 0b2: aload 0
      // 0b3: getfield a/oN.U F
      // 0b6: f2d
      // 0b7: ddiv
      // 0b8: d2f
      // 0b9: aload 1
      // 0ba: invokevirtual a/Jz.B ()D
      // 0bd: aload 0
      // 0be: getfield a/oN.U F
      // 0c1: f2d
      // 0c2: ddiv
      // 0c3: d2f
      // 0c4: invokestatic java/lang/System.nanoTime ()J
      // 0c7: invokevirtual a/oB.I (FFFFJ)Z
      // 0ca: istore 9
      // 0cc: iload 8
      // 0ce: aload 6
      // 0d0: ifnull 109
      // 0d3: ifeq 102
      // 0d6: goto 0e3
      // 0d9: ldc2_w -6071312617698877120
      // 0dc: lload 2
      // 0dd: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: athrow
      // 0e3: iload 9
      // 0e5: ifeq 11e
      // 0e8: goto 0f5
      // 0eb: ldc2_w -6071312617698877120
      // 0ee: lload 2
      // 0ef: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: athrow
      // 0f5: goto 10c
      // 0f8: ldc2_w -6071312617698877120
      // 0fb: lload 2
      // 0fc: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: athrow
      // 102: aload 0
      // 103: getfield a/oN.S La/qk;
      // 106: invokevirtual a/qk.g ()Z
      // 109: ifeq 11e
      // 10c: aload 1
      // 10d: bipush 1
      // 10e: invokevirtual a/Jz.e (Z)V
      // 111: goto 11e
      // 114: ldc2_w -6071312617698877120
      // 117: lload 2
      // 118: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: athrow
      // 11e: return
      // try (30 -> 35): 36 a/Pl
      // try (33 -> 43): 44 a/Pl
      // try (40 -> 49): 50 a/Pl
      // try (48 -> 59): 60 a/Pl
      // try (54 -> 65): 66 a/Pl
      // try (97 -> 101): 102 a/Pl
      // try (100 -> 108): 109 a/Pl
      // try (106 -> 114): 114 a/Pl
      // try (121 -> 125): 126 a/Pl
   }

   @EventHandler(priority = Priority.HIGH)
   public void U(Ja param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/oN.e J
      // 003: ldc2_w 72639042572281
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 57252726041133
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: ldc2_w 7518836477413889197
      // 014: lload 2
      // 015: invokedynamic k (JJ)[Ljava/lang/String; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: aload 0
      // 01b: getfield a/oN.w La/BV;
      // 01e: astore 7
      // 020: astore 6
      // 022: aload 7
      // 024: ifnull 04d
      // 027: aload 0
      // 028: aload 6
      // 02a: ifnull 059
      // 02d: goto 03a
      // 030: ldc2_w 7518766614808683174
      // 033: lload 2
      // 034: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: athrow
      // 03a: getfield a/oN.d Z
      // 03d: ifne 058
      // 040: goto 04d
      // 043: ldc2_w 7518766614808683174
      // 046: lload 2
      // 047: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: athrow
      // 04d: return
      // 04e: ldc2_w 7518766614808683174
      // 051: lload 2
      // 052: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: athrow
      // 058: aload 0
      // 059: getfield a/oN.S La/qk;
      // 05c: invokevirtual a/qk.I ()Z
      // 05f: aload 6
      // 061: ifnull 09e
      // 064: ifne 09d
      // 067: goto 074
      // 06a: ldc2_w 7518766614808683174
      // 06d: lload 2
      // 06e: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: athrow
      // 074: aload 0
      // 075: getfield a/oN.S La/qk;
      // 078: invokevirtual a/qk.l ()Z
      // 07b: aload 6
      // 07d: ifnull 09e
      // 080: goto 08d
      // 083: ldc2_w 7518766614808683174
      // 086: lload 2
      // 087: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: athrow
      // 08d: ifeq 0a1
      // 090: goto 09d
      // 093: ldc2_w 7518766614808683174
      // 096: lload 2
      // 097: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: athrow
      // 09d: bipush 1
      // 09e: goto 0a2
      // 0a1: bipush 0
      // 0a2: istore 8
      // 0a4: aload 0
      // 0a5: getstatic a/oN.g J
      // 0a8: l2i
      // 0a9: putfield a/oN.d Z
      // 0ac: aload 1
      // 0ad: invokevirtual a/Ja.c ()La/aW;
      // 0b0: lload 4
      // 0b2: bipush 2
      // 0b3: anewarray 4
      // 0b6: dup_x2
      // 0b7: dup_x2
      // 0b8: pop
      // 0b9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0bc: bipush 1
      // 0bd: swap
      // 0be: aastore
      // 0bf: dup_x1
      // 0c0: swap
      // 0c1: bipush 0
      // 0c2: swap
      // 0c3: aastore
      // 0c4: invokestatic a/oN.u ([Ljava/lang/Object;)La/fS;
      // 0c7: astore 9
      // 0c9: aload 7
      // 0cb: invokevirtual a/BV.B ()La/oB;
      // 0ce: aload 9
      // 0d0: aload 6
      // 0d2: ifnull 0f8
      // 0d5: getstatic a/fS.NONE La/fS;
      // 0d8: if_acmpne 0fb
      // 0db: goto 0e8
      // 0de: ldc2_w 7518766614808683174
      // 0e1: lload 2
      // 0e2: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: athrow
      // 0e8: getstatic a/fS.MOUSE_LEFT La/fS;
      // 0eb: goto 0f8
      // 0ee: ldc2_w 7518766614808683174
      // 0f1: lload 2
      // 0f2: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: athrow
      // 0f8: goto 0fd
      // 0fb: aload 9
      // 0fd: aload 1
      // 0fe: invokevirtual a/Ja.S ()D
      // 101: aload 0
      // 102: getfield a/oN.U F
      // 105: f2d
      // 106: ddiv
      // 107: d2f
      // 108: aload 1
      // 109: invokevirtual a/Ja.M ()D
      // 10c: aload 0
      // 10d: getfield a/oN.U F
      // 110: f2d
      // 111: ddiv
      // 112: d2f
      // 113: invokestatic java/lang/System.nanoTime ()J
      // 116: invokevirtual a/oB.F (La/fS;FFJ)Z
      // 119: pop
      // 11a: iload 8
      // 11c: ifeq 131
      // 11f: aload 1
      // 120: bipush 1
      // 121: invokevirtual a/Ja.e (Z)V
      // 124: goto 131
      // 127: ldc2_w 7518766614808683174
      // 12a: lload 2
      // 12b: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: athrow
      // 131: return
      // try (17 -> 22): 23 a/Pl
      // try (19 -> 29): 30 a/Pl
      // try (27 -> 35): 35 a/Pl
      // try (40 -> 45): 46 a/Pl
      // try (44 -> 55): 56 a/Pl
      // try (50 -> 61): 62 a/Pl
      // try (93 -> 100): 101 a/Pl
      // try (98 -> 106): 107 a/Pl
      // try (113 -> 135): 136 a/Pl
   }

   @EventHandler(priority = Priority.HIGH)
   public void d(J9 var1) {
      long var2 = e ^ 705830086986L;
      long var4 = var2 ^ 104338936463256L;
      this.N(new Object[]{var4});
   }

   @Override
   public @Nullable oD f(cC param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/oN.e J
      // 03: ldc2_w 17090793919518
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 8340394291816173386
      // 0b: lload 2
      // 0c: invokedynamic k (JJ)[Ljava/lang/String; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 1
      // 14: getstatic a/cC.W La/cC;
      // 17: if_acmpne 67
      // 1a: aload 0
      // 1b: aload 4
      // 1d: ifnull 4e
      // 20: goto 2d
      // 23: ldc2_w 8340468587904629057
      // 26: lload 2
      // 27: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: athrow
      // 2d: getfield a/oN.w La/BV;
      // 30: ifnull 67
      // 33: goto 40
      // 36: ldc2_w 8340468587904629057
      // 39: lload 2
      // 3a: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: aload 0
      // 41: goto 4e
      // 44: ldc2_w 8340468587904629057
      // 47: lload 2
      // 48: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: getfield a/oN.S La/qk;
      // 51: invokevirtual a/qk.x ()I
      // 54: ifle 67
      // 57: getstatic a/oD.H La/oD;
      // 5a: goto 68
      // 5d: ldc2_w 8340468587904629057
      // 60: lload 2
      // 61: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: aconst_null
      // 68: areturn
      // try (8 -> 14): 15 a/Pl
      // try (11 -> 21): 22 a/Pl
      // try (19 -> 27): 28 a/Pl
      // try (32 -> 37): 37 a/Pl
   }

   @Override
   public void x(cC param1, J param2, Dw param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/oN.e J
      // 003: ldc2_w 68955111988806
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 57051736901026
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 106617312544916
      // 016: lxor
      // 017: lstore 8
      // 019: dup2
      // 01a: ldc2_w 115995795537041
      // 01d: lxor
      // 01e: lstore 10
      // 020: pop2
      // 021: ldc2_w -5051005411983768302
      // 024: lload 4
      // 026: invokedynamic k (JJ)[Ljava/lang/String; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: aload 0
      // 02c: getfield a/oN.w La/BV;
      // 02f: astore 13
      // 031: astore 12
      // 033: aload 13
      // 035: ifnonnull 044
      // 038: return
      // 039: ldc2_w -5050933491280366823
      // 03c: lload 4
      // 03e: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: athrow
      // 044: invokestatic java/lang/System.nanoTime ()J
      // 047: lstore 14
      // 049: invokestatic a/ia.N ()La/ia;
      // 04c: invokeinterface a/ia.J ()La/nQ; 1
      // 051: astore 16
      // 053: aload 0
      // 054: lload 10
      // 056: bipush 1
      // 057: anewarray 4
      // 05a: dup_x2
      // 05b: dup_x2
      // 05c: pop
      // 05d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 060: bipush 0
      // 061: swap
      // 062: aastore
      // 063: invokestatic a/oN.s ([Ljava/lang/Object;)F
      // 066: putfield a/oN.U F
      // 069: aload 16
      // 06b: invokeinterface a/nQ.s ()I 1
      // 070: i2f
      // 071: aload 0
      // 072: getfield a/oN.U F
      // 075: fdiv
      // 076: fstore 17
      // 078: aload 16
      // 07a: invokeinterface a/nQ.T ()I 1
      // 07f: i2f
      // 080: aload 0
      // 081: getfield a/oN.U F
      // 084: fdiv
      // 085: fstore 18
      // 087: invokestatic a/ia.N ()La/ia;
      // 08a: invokeinterface a/ia.g ()La/eq; 1
      // 08f: invokeinterface a/eq.P ()La/CT; 1
      // 094: getstatic a/CT.n La/CT;
      // 097: if_acmpne 0a9
      // 09a: bipush 1
      // 09b: goto 0aa
      // 09e: ldc2_w -5050933491280366823
      // 0a1: lload 4
      // 0a3: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: athrow
      // 0a9: bipush 0
      // 0aa: istore 19
      // 0ac: iload 19
      // 0ae: aload 12
      // 0b0: ifnull 154
      // 0b3: ifeq 12c
      // 0b6: goto 0c4
      // 0b9: ldc2_w -5050933491280366823
      // 0bc: lload 4
      // 0be: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: athrow
      // 0c4: aload 0
      // 0c5: getfield a/oN.S La/qk;
      // 0c8: bipush 1
      // 0c9: aload 12
      // 0cb: ifnull 106
      // 0ce: goto 0dc
      // 0d1: ldc2_w -5050933491280366823
      // 0d4: lload 4
      // 0d6: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: athrow
      // 0dc: invokevirtual a/qk.z (Z)V
      // 0df: aload 0
      // 0e0: getfield a/oN.S La/qk;
      // 0e3: invokestatic a/Wh.R ()Z
      // 0e6: ifne 109
      // 0e9: goto 0f7
      // 0ec: ldc2_w -5050933491280366823
      // 0ef: lload 4
      // 0f1: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: athrow
      // 0f7: bipush 1
      // 0f8: goto 106
      // 0fb: ldc2_w -5050933491280366823
      // 0fe: lload 4
      // 100: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: athrow
      // 106: goto 10a
      // 109: bipush 0
      // 10a: invokevirtual a/qk.S (Z)V
      // 10d: aload 12
      // 10f: aload 0
      // 110: lload 6
      // 112: aload 13
      // 114: bipush 2
      // 115: anewarray 4
      // 118: dup_x1
      // 119: swap
      // 11a: bipush 1
      // 11b: swap
      // 11c: aastore
      // 11d: dup_x2
      // 11e: dup_x2
      // 11f: pop
      // 120: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 123: bipush 0
      // 124: swap
      // 125: aastore
      // 126: invokevirtual a/oN.C ([Ljava/lang/Object;)V
      // 129: ifnonnull 16a
      // 12c: aload 0
      // 12d: aload 12
      // 12f: ifnull 158
      // 132: goto 140
      // 135: ldc2_w -5050933491280366823
      // 138: lload 4
      // 13a: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: athrow
      // 140: getfield a/oN.S La/qk;
      // 143: invokevirtual a/qk.E ()Z
      // 146: goto 154
      // 149: ldc2_w -5050933491280366823
      // 14c: lload 4
      // 14e: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: athrow
      // 154: ifeq 16a
      // 157: aload 0
      // 158: lload 8
      // 15a: bipush 1
      // 15b: anewarray 4
      // 15e: dup_x2
      // 15f: dup_x2
      // 160: pop
      // 161: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 164: bipush 0
      // 165: swap
      // 166: aastore
      // 167: invokevirtual a/oN.N ([Ljava/lang/Object;)V
      // 16a: aload 13
      // 16c: fload 17
      // 16e: fload 18
      // 170: invokevirtual a/BV.J (FF)V
      // 173: aload 3
      // 174: invokevirtual a/Dw.k ()La/_F;
      // 177: astore 20
      // 179: aload 20
      // 17b: invokevirtual a/_F.S ()La/lf;
      // 17e: astore 21
      // 180: aload 21
      // 182: invokeinterface a/lf.T ()V 1
      // 187: aload 21
      // 189: aload 0
      // 18a: getfield a/oN.U F
      // 18d: aload 0
      // 18e: getfield a/oN.U F
      // 191: invokeinterface a/lf.p (FF)V 3
      // 196: aload 0
      // 197: getfield a/oN.b La/gF;
      // 19a: invokevirtual a/gF.S ()La/cg;
      // 19d: aload 20
      // 19f: aload 13
      // 1a1: getstatic a/LB.g La/LB;
      // 1a4: invokevirtual a/cg.T (La/_F;La/BV;La/LB;)V
      // 1a7: aload 21
      // 1a9: invokeinterface a/lf.e ()V 1
      // 1ae: aload 0
      // 1af: invokestatic java/lang/System.nanoTime ()J
      // 1b2: lload 14
      // 1b4: lsub
      // 1b5: putfield a/oN.c J
      // 1b8: goto 1d1
      // 1bb: astore 22
      // 1bd: aload 21
      // 1bf: invokeinterface a/lf.e ()V 1
      // 1c4: aload 0
      // 1c5: invokestatic java/lang/System.nanoTime ()J
      // 1c8: lload 14
      // 1ca: lsub
      // 1cb: putfield a/oN.c J
      // 1ce: aload 22
      // 1d0: athrow
      // 1d1: return
      // try (135 -> 145): 146 a/Pl
      // try (114 -> 138): 139 a/Pl
      // try (96 -> 107): 108 a/Pl
      // try (86 -> 101): 102 a/Pl
      // try (80 -> 91): 92 a/Pl
      // try (77 -> 81): 82 a/Pl
      // try (64 -> 71): 71 a/Pl
      // try (25 -> 28): 28 a/Pl
      // try (175 -> 188): 196 null
      // try (196 -> 197): 196 null
   }

   private boolean O(Object[] param1) {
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
      // 0c: getstatic a/oN.e J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -2321580948252744899
      // 15: lload 2
      // 16: invokedynamic k (JJ)[Ljava/lang/String; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: bipush 0
      // 1c: istore 5
      // 1e: astore 4
      // 20: iload 5
      // 22: aload 0
      // 23: getfield a/oN.a Ljava/util/List;
      // 26: invokeinterface java/util/List.size ()I 1
      // 2b: if_icmpge 78
      // 2e: aload 0
      // 2f: getfield a/oN.a Ljava/util/List;
      // 32: iload 5
      // 34: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 39: checkcast java/util/function/BooleanSupplier
      // 3c: invokeinterface java/util/function/BooleanSupplier.getAsBoolean ()Z 1
      // 41: aload 4
      // 43: lconst_1
      // 44: lload 2
      // 45: lcmp
      // 46: ifge 4e
      // 49: ifnull 7f
      // 4c: aload 4
      // 4e: ifnull 6f
      // 51: goto 5e
      // 54: ldc2_w -2321511069267700426
      // 57: lload 2
      // 58: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: ifeq 70
      // 61: goto 6e
      // 64: ldc2_w -2321511069267700426
      // 67: lload 2
      // 68: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: bipush 1
      // 6f: ireturn
      // 70: iinc 5 1
      // 73: aload 4
      // 75: ifnonnull 20
      // 78: lconst_0
      // 79: lload 2
      // 7a: lcmp
      // 7b: ifgt 2e
      // 7e: bipush 0
      // 7f: ireturn
      // try (23 -> 37): 38 a/Pl
      // try (35 -> 43): 44 a/Pl
   }

   private void C(Object[] param1) {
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
      // 0a: lstore 3
      // 0b: pop
      // 0c: getstatic a/oN.e J
      // 0f: lload 3
      // 10: lxor
      // 11: lstore 3
      // 12: ldc2_w -7212765591929100526
      // 15: lload 3
      // 16: invokedynamic k (JJ)[Ljava/lang/String; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 0
      // 1c: getfield a/oN.U F
      // 1f: f2d
      // 20: invokestatic a/G6.Q (D)F
      // 23: fstore 6
      // 25: astore 5
      // 27: aload 0
      // 28: getfield a/oN.U F
      // 2b: f2d
      // 2c: invokestatic a/G6.s (D)F
      // 2f: fstore 7
      // 31: aload 5
      // 33: ifnull 8f
      // 36: fload 6
      // 38: aload 0
      // 39: getfield a/oN.n F
      // 3c: fcmpl
      // 3d: ifne 76
      // 40: goto 4d
      // 43: ldc2_w -7212698978732076775
      // 46: lload 3
      // 47: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: fload 7
      // 4f: aload 0
      // 50: getfield a/oN.R F
      // 53: fcmpl
      // 54: aload 5
      // 56: ifnull a2
      // 59: goto 66
      // 5c: ldc2_w -7212698978732076775
      // 5f: lload 3
      // 60: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: ifeq a3
      // 69: goto 76
      // 6c: ldc2_w -7212698978732076775
      // 6f: lload 3
      // 70: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: athrow
      // 76: aload 0
      // 77: fload 6
      // 79: putfield a/oN.n F
      // 7c: aload 0
      // 7d: fload 7
      // 7f: putfield a/oN.R F
      // 82: goto 8f
      // 85: ldc2_w -7212698978732076775
      // 88: lload 3
      // 89: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: athrow
      // 8f: aload 1
      // 90: bipush 1
      // 91: aaload
      // 92: checkcast a/BV
      // 95: invokevirtual a/BV.B ()La/oB;
      // 98: fload 6
      // 9a: fload 7
      // 9c: invokestatic java/lang/System.nanoTime ()J
      // 9f: invokevirtual a/oB.a (FFJ)Z
      // a2: pop
      // a3: return
      // try (26 -> 33): 34 a/Pl
      // try (28 -> 44): 45 a/Pl
      // try (38 -> 50): 51 a/Pl
      // try (49 -> 61): 62 a/Pl
   }

   private void N(Object[] param1) {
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
      // 0c: getstatic a/oN.e J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 1644175586529012260
      // 15: lload 2
      // 16: invokedynamic k (JJ)[Ljava/lang/String; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 4
      // 1f: aload 0
      // 20: getfield a/oN.w La/BV;
      // 23: astore 5
      // 25: ifnull 6e
      // 28: aload 5
      // 2a: ifnull 52
      // 2d: goto 3a
      // 30: ldc2_w 1644107892876614703
      // 33: lload 2
      // 34: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aload 5
      // 3c: invokevirtual a/BV.B ()La/oB;
      // 3f: invokestatic java/lang/System.nanoTime ()J
      // 42: invokevirtual a/oB.f (J)V
      // 45: goto 52
      // 48: ldc2_w 1644107892876614703
      // 4b: lload 2
      // 4c: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/oN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: aload 0
      // 53: getstatic a/oN.g J
      // 56: l2i
      // 57: putfield a/oN.d Z
      // 5a: aload 0
      // 5b: ldc NaN
      // 5d: putfield a/oN.n F
      // 60: aload 0
      // 61: ldc NaN
      // 63: putfield a/oN.R F
      // 66: aload 0
      // 67: getfield a/oN.S La/qk;
      // 6a: bipush 0
      // 6b: invokevirtual a/qk.z (Z)V
      // 6e: return
      // try (20 -> 23): 24 a/Pl
      // try (21 -> 32): 33 a/Pl
   }

   private static fS u(Object @Nullable [] var0) {
      long var1 = (Long)var0[1];
      aW var3 = (aW)var0[0];
      var1 = e ^ var1;

      try {
         if (var3 == null) {
            return fS.NONE;
         }
      } catch (Pl var4) {
         throw a<"k">(var4, -6496685276904280279L, var1);
      }

      try {
         switch (wU.L[var3.ordinal()]) {
            case 1:
               return fS.MOUSE_LEFT;
            case 2:
               return fS.MOUSE_RIGHT;
            case 3:
               return fS.MOUSE_MIDDLE;
         }
      } catch (Pl var5) {
         throw a<"k">(var5, -6496685276904280279L, var1);
      }

      return fS.NONE;
   }

   private static float s(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = e ^ var1;

      try {
         if (_P.L() == null) {
            return 1.0F;
         }
      } catch (Pl var3) {
         throw a<"k">(var3, -6713737973601851350L, var1);
      }

      return Math.max(0.25F, _P.L().J() / 100.0F);
   }

   public static void t(int var0) {
      V = var0;
   }

   public static int G() {
      return V;
   }

   public static int B() {
      int var0 = G();
      return var0 == 0 ? 92 : 0;
   }

   static {
      long var8 = e ^ 140694534608380L;
      a();
      if (a<"k">(-982631432342728780L, var8) != 0) {
         a<"k">(17, -982403448555429597L, var8);
      }

      Cipher var5;
      Cipher var10000 = var5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var8 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)(var8 << var6 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var7 = var5.doFinal("Ûè(õ\u001cc\u0095\u0081".getBytes("ISO-8859-1"));
      String var12 = a(var7).intern();
      byte var10001 = -1;
      f = var12;
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var8 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var8 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 4881731854043160227L;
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
      g = var14;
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
      if (i[var4] != null) {
         return var4;
      }

      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 29;
         case 1 -> 13;
         case 2 -> 25;
         case 3 -> 9;
         case 4 -> 20;
         case 5 -> 33;
         case 6 -> 41;
         case 7 -> 1;
         case 8 -> 3;
         case 9 -> 51;
         case 10 -> 15;
         case 11 -> 8;
         case 12 -> 53;
         case 13 -> 30;
         case 14 -> 0;
         case 15 -> 45;
         case 16 -> 35;
         case 17 -> 27;
         case 18 -> 50;
         case 19 -> 52;
         case 20 -> 37;
         case 21 -> 56;
         case 22 -> 36;
         case 23 -> 49;
         case 24 -> 60;
         case 25 -> 43;
         case 26 -> 46;
         case 27 -> 5;
         case 28 -> 32;
         case 29 -> 14;
         case 30 -> 61;
         case 31 -> 58;
         case 32 -> 4;
         case 33 -> 34;
         case 34 -> 21;
         case 35 -> 28;
         case 36 -> 18;
         case 37 -> 31;
         case 38 -> 12;
         case 39 -> 22;
         case 40 -> 2;
         case 41 -> 24;
         case 42 -> 62;
         case 43 -> 40;
         case 44 -> 11;
         case 45 -> 39;
         case 46 -> 44;
         case 47 -> 38;
         case 48 -> 10;
         case 49 -> 6;
         case 50 -> 55;
         case 51 -> 57;
         case 52 -> 26;
         case 53 -> 16;
         case 54 -> 63;
         case 55 -> 19;
         case 56 -> 47;
         case 57 -> 54;
         case 58 -> 17;
         case 59 -> 59;
         case 60 -> 23;
         case 61 -> 48;
         case 62 -> 7;
         default -> 42;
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

   private static void a() {
      h[0] = "0\u0016s\t";
      h[1] = "S\u0016U`";
      h[2] = "\u0012Ak\u0000";
      h[3] = "\u00024duC\u000bw\u0014ozRD\n\f|}[\rb";
      h[4] = int.class;
      i[4] = "java/lang/Integer";
      h[5] = void.class;
      i[5] = "java/lang/Void";
      h[6] = "'3\u000fG";
      h[7] = boolean.class;
      i[7] = "java/lang/Boolean";
      h[8] = "\u0007:!\u0019\u0014dr\u001a*\u0016\u0005+\u000f\u00029\u0011\fbg";
      h[9] = "91O\u001flx2>^P\rv95Z\n";
      h[10] = "gHSD\u0003 ?\u0012\u000e9+PdSY^Z-f\u001d\u0003\u0002a";
      h[11] = "W AZ\u001b?\u001eo\u0018\u0001  noA\bP%V=\u0016\u0004ZAU/\u0015\u0011M~\u0012=\u001c\u0003 ";
      h[12] = "\u0007Vv\u0013k#N\u0019/HP\u0018>\u0019vA 9\u0006K!M*]";
      h[13] = "\\d\u0004\u000b7=\u0004>Yv<M\\6_\u00122#_d]\u0010Ut\\5\u0001\u0011;w\u000e7\u0003v";
      h[14] = "J!N\u0014N\u0003\u0012{\u0013iPsI:D\u000e\u0017\u000eKt\u001eR,H\r#_\u0004\u0013\u000f\u001f*Mi";
      h[15] = "B'\u0005-\\^\u0011-\u001d{f\u0003~p\u000b}\\Z\u0018&](\u0018c";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, oN.class.getClassLoader());
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            h[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  h[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(655065656914873L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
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
            h[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(655065656914873L, 0L);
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
                  h[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(655065656914873L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'X' && var8 != 'K' && var8 != 222 && var8 != 'S') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 219) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'k') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'X') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'K') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 222) {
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
         throw new RuntimeException("a/oN" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
