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
import lombok.Generated;

public class AZ {
   private static final vQ q;
   private static final vQ Q;
   private static final double y = 7.0E7;
   private final Uk r;
   private C0D O;
   private final jO n;
   private final ZE u;
   private final Le C;
   private final Le e;
   private long R;
   private zr J;
   private mz t;
   private float N;
   private float k;
   private float f;
   private float l;
   private float d;
   private static final long a = odd.EC(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map g = new HashMap(13);
   private static final Object[] h = new Object[13];
   private static final String[] i = new String[13];

   public AZ(Uk var1) {
      long var2 = a ^ 131923034267325L;
      super();
      this.n = new jO();
      this.u = new ZE();
      this.C = this.u.s(0.0F);
      b<"û">(3869497438811446230L, var2);
      this.e = this.u.s(0.0F);

      try {
         this.R = a<"i">(18255, 4005412643591810573L ^ var2);
         this.r = var1;
         if (b<"û">(3869264118667485228L, var2)) {
            b<"û">(new String[4], 3869634616167481725L, var2);
         }
      } catch (Pl var5) {
         throw b<"û">(var5, 3869699082382208702L, var2);
      }
   }

   public boolean d(zr param1, boolean param2, float param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/AZ.a J
      // 003: ldc2_w 102960859346197
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w 2169359756887191678
      // 00c: lload 4
      // 00e: invokedynamic û (JJ)[Ljava/lang/String; bsm=a/AZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: aload 0
      // 014: aload 1
      // 015: putfield a/AZ.J La/zr;
      // 018: aload 0
      // 019: fload 3
      // 01a: putfield a/AZ.N F
      // 01d: astore 6
      // 01f: aload 0
      // 020: getfield a/AZ.C La/Le;
      // 023: iload 2
      // 024: ifeq 036
      // 027: fconst_1
      // 028: goto 037
      // 02b: ldc2_w 2169543767489627414
      // 02e: lload 4
      // 030: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/AZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: athrow
      // 036: fconst_0
      // 037: getstatic a/AZ.q La/vQ;
      // 03a: invokevirtual a/Le.s (FLa/t;)V
      // 03d: aload 0
      // 03e: aload 6
      // 040: ifnonnull 084
      // 043: aload 0
      // 044: getfield a/AZ.C La/Le;
      // 047: invokevirtual a/Le.D ()F
      // 04a: putfield a/AZ.k F
      // 04d: aload 0
      // 04e: getfield a/AZ.k F
      // 051: fconst_0
      // 052: fcmpl
      // 053: ifne 083
      // 056: goto 064
      // 059: ldc2_w 2169543767489627414
      // 05c: lload 4
      // 05e: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/AZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: athrow
      // 064: aload 0
      // 065: sipush 18255
      // 068: ldc2_w 4005459064549000613
      // 06b: lload 4
      // 06d: lxor
      // 06e: invokedynamic i (IJ)J bsm=a/AZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: putfield a/AZ.R J
      // 076: bipush 0
      // 077: ireturn
      // 078: ldc2_w 2169543767489627414
      // 07b: lload 4
      // 07d: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/AZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: athrow
      // 083: aload 0
      // 084: getfield a/AZ.e La/Le;
      // 087: aload 1
      // 088: invokeinterface a/zr.J ()I 1
      // 08d: ifle 09f
      // 090: fconst_1
      // 091: goto 0a0
      // 094: ldc2_w 2169543767489627414
      // 097: lload 4
      // 099: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/AZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: athrow
      // 09f: fconst_0
      // 0a0: getstatic a/AZ.Q La/vQ;
      // 0a3: invokevirtual a/Le.s (FLa/t;)V
      // 0a6: aload 0
      // 0a7: aload 0
      // 0a8: aload 6
      // 0aa: ifnonnull 0e1
      // 0ad: getfield a/AZ.e La/Le;
      // 0b0: invokevirtual a/Le.D ()F
      // 0b3: putfield a/AZ.f F
      // 0b6: aload 0
      // 0b7: aload 0
      // 0b8: getfield a/AZ.r La/Uk;
      // 0bb: invokevirtual a/Uk.u ()La/An;
      // 0be: invokevirtual a/An.F ()Z
      // 0c1: ifeq 0e7
      // 0c4: goto 0d2
      // 0c7: ldc2_w 2169543767489627414
      // 0ca: lload 4
      // 0cc: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/AZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: athrow
      // 0d2: aload 0
      // 0d3: goto 0e1
      // 0d6: ldc2_w 2169543767489627414
      // 0d9: lload 4
      // 0db: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/AZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: athrow
      // 0e1: getfield a/AZ.f F
      // 0e4: goto 0e8
      // 0e7: fconst_0
      // 0e8: putfield a/AZ.l F
      // 0eb: aload 6
      // 0ed: aload 0
      // 0ee: aload 1
      // 0ef: fload 3
      // 0f0: invokeinterface a/zr.h (F)La/mz; 2
      // 0f5: putfield a/AZ.t La/mz;
      // 0f8: ldc 10.0
      // 0fa: aload 0
      // 0fb: getfield a/AZ.r La/Uk;
      // 0fe: invokevirtual a/Uk.c ()La/bN;
      // 101: invokevirtual a/bN.O ()F
      // 104: fadd
      // 105: fconst_1
      // 106: ldc 0.5
      // 108: aload 0
      // 109: getfield a/AZ.l F
      // 10c: fmul
      // 10d: fadd
      // 10e: fmul
      // 10f: fstore 7
      // 111: aload 0
      // 112: getfield a/AZ.u La/ZE;
      // 115: invokevirtual a/ZE.h ()J
      // 118: lstore 8
      // 11a: ifnonnull 162
      // 11d: aload 0
      // 11e: getfield a/AZ.R J
      // 121: lconst_0
      // 122: lcmp
      // 123: iflt 15c
      // 126: goto 134
      // 129: ldc2_w 2169543767489627414
      // 12c: lload 4
      // 12e: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/AZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: athrow
      // 134: aload 0
      // 135: dup
      // 136: getfield a/AZ.d F
      // 139: fload 7
      // 13b: lload 8
      // 13d: aload 0
      // 13e: getfield a/AZ.R J
      // 141: lsub
      // 142: l2f
      // 143: fmul
      // 144: f2d
      // 145: ldc2_w 7.0E7
      // 148: ddiv
      // 149: d2f
      // 14a: fadd
      // 14b: putfield a/AZ.d F
      // 14e: goto 15c
      // 151: ldc2_w 2169543767489627414
      // 154: lload 4
      // 156: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/AZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: athrow
      // 15c: aload 0
      // 15d: lload 8
      // 15f: putfield a/AZ.R J
      // 162: bipush 1
      // 163: ireturn
      // try (14 -> 20): 20 a/Pl
      // try (25 -> 39): 40 a/Pl
      // try (30 -> 53): 53 a/Pl
      // try (58 -> 64): 64 a/Pl
      // try (69 -> 84): 85 a/Pl
      // try (75 -> 90): 91 a/Pl
      // try (123 -> 129): 130 a/Pl
      // try (124 -> 150): 151 a/Pl
   }

   public void s() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/AZ.a J
      // 03: ldc2_w 129905902660273
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4485806544749514790
      // 0b: lload 1
      // 0c: invokedynamic û (JJ)[Ljava/lang/String; bsm=a/AZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 3d
      // 17: getfield a/AZ.O La/C0D;
      // 1a: ifnonnull 35
      // 1d: goto 2a
      // 20: ldc2_w -4485603861708596558
      // 23: lload 1
      // 24: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/AZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: return
      // 2b: ldc2_w -4485603861708596558
      // 2e: lload 1
      // 2f: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/AZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: aload 0
      // 36: getfield a/AZ.O La/C0D;
      // 39: invokestatic a/Rc.e (La/C0D;)V
      // 3c: aload 0
      // 3d: aconst_null
      // 3e: putfield a/AZ.O La/C0D;
      // 41: return
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 19): 19 a/Pl
   }

   public void i(pD param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/AZ.a J
      // 03: ldc2_w 60053493640808
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -8834243813433382141
      // 0b: lload 2
      // 0c: invokedynamic û (JJ)[Ljava/lang/String; bsm=a/AZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 4
      // 16: ifnonnull 38
      // 19: getfield a/AZ.O La/C0D;
      // 1c: ifnonnull 37
      // 1f: goto 2c
      // 22: ldc2_w -8834180423162241429
      // 25: lload 2
      // 26: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/AZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: return
      // 2d: ldc2_w -8834180423162241429
      // 30: lload 2
      // 31: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/AZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: aload 0
      // 38: aload 4
      // 3a: ifnonnull 66
      // 3d: getfield a/AZ.r La/Uk;
      // 40: invokevirtual a/Uk.V ()La/AR;
      // 43: invokevirtual a/AR.H ()Z
      // 46: ifne 65
      // 49: goto 56
      // 4c: ldc2_w -8834180423162241429
      // 4f: lload 2
      // 50: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/AZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: aload 0
      // 57: invokevirtual a/AZ.s ()V
      // 5a: return
      // 5b: ldc2_w -8834180423162241429
      // 5e: lload 2
      // 5f: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/AZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: aload 0
      // 66: getfield a/AZ.O La/C0D;
      // 69: astore 5
      // 6b: aload 0
      // 6c: aconst_null
      // 6d: putfield a/AZ.O La/C0D;
      // 70: invokestatic a/ia.N ()La/ia;
      // 73: invokeinterface a/ia.z ()La/CEv; 1
      // 78: aload 0
      // 79: aload 1
      // 7a: invokevirtual a/AZ.S (La/pD;)La/jO;
      // 7d: aload 5
      // 7f: invokedynamic run (La/C0D;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/AZ.lambda$flush$0 (La/C0D;)V, ()V ]
      // 84: invokeinterface a/CEv.Y (La/jO;Ljava/lang/Runnable;)V 3
      // 89: return
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 19): 19 a/Pl
      // try (24 -> 30): 31 a/Pl
      // try (26 -> 38): 38 a/Pl
   }

   public jO S(pD var1) {
      BT var2 = this.r.V().G();
      return this.n.r(var2.j().O()).I(this.r.V().j(var1)).w(var2.F().c()).i(xJ.P).x(var2.R().O());
   }

   public void i() {
      this.C.I(0.0F);
   }

   public pD U() {
      pD var1 = this.r.o().C();
      od var2 = C0b.S(this.r.u().x().C());
      return var1.x(var1.y(var1x -> var2), this.l);
   }

   public pD j() {
      return this.U().c(this.k);
   }

   public i3 f() {
      try {
         if (this.r.v().f()) {
            return i3.Z;
         }
      } catch (Pl var1) {
         throw a(var1);
      }

      return i3.o;
   }

   public bT g(yR var1, pD var2) {
      return this.R(a2.C, a2.T(var1, var2));
   }

   public bT R(CPq var1, Ey var2) {
      return this.Z(var1, var2, this.f());
   }

   public bT Z(CPq param1, Ey param2, i3 param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/AZ.a J
      // 03: ldc2_w 114374763477370
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w -7893639626439623663
      // 0c: lload 4
      // 0e: invokedynamic û (JJ)[Ljava/lang/String; bsm=a/AZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 6
      // 15: aload 0
      // 16: aload 6
      // 18: ifnonnull 45
      // 1b: getfield a/AZ.O La/C0D;
      // 1e: ifnonnull 44
      // 21: goto 2f
      // 24: ldc2_w -7893419065598391943
      // 27: lload 4
      // 29: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/AZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: aload 0
      // 30: invokestatic a/Rc.I ()La/C0D;
      // 33: putfield a/AZ.O La/C0D;
      // 36: goto 44
      // 39: ldc2_w -7893419065598391943
      // 3c: lload 4
      // 3e: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/AZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: athrow
      // 44: aload 0
      // 45: getfield a/AZ.O La/C0D;
      // 48: aload 1
      // 49: aload 2
      // 4a: aload 3
      // 4b: invokevirtual a/C0D.x (La/CPq;La/Ey;La/i3;)La/bT;
      // 4e: areturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 21): 22 a/Pl
   }

   @Generated
   public Uk z() {
      return this.r;
   }

   @Generated
   public C0D r() {
      return this.O;
   }

   @Generated
   public jO H() {
      return this.n;
   }

   @Generated
   public ZE j() {
      return this.u;
   }

   @Generated
   public Le p() {
      return this.C;
   }

   @Generated
   public Le J() {
      return this.e;
   }

   @Generated
   public long d() {
      return this.R;
   }

   @Generated
   public zr V() {
      return this.J;
   }

   @Generated
   public mz w() {
      return this.t;
   }

   @Generated
   public float N() {
      return this.N;
   }

   @Generated
   public float e() {
      return this.k;
   }

   @Generated
   public float G() {
      return this.f;
   }

   @Generated
   public float t() {
      return this.l;
   }

   @Generated
   public float M() {
      return this.d;
   }

   static {
      long var11 = a ^ 41003255858430L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[3];
      int var3 = 0;
      String var4 = "¡le\u0013Í\u0002\u0007¯\u0096\u0097uêò@X\u0090\t\u0095.y÷<\u009bÀ";
      int var5 = "¡le\u0013Í\u0002\u0007¯\u0096\u0097uêò@X\u0090\t\u0095.y÷<\u009bÀ".length();
      byte var2 = 0;

      do {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         var10001 = var3++;
         long var8 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte[] var10 = var0.doFinal(
            new byte[]{
               (byte)(var8 >>> 56),
               (byte)(var8 >>> 48),
               (byte)(var8 >>> 40),
               (byte)(var8 >>> 32),
               (byte)(var8 >>> 24),
               (byte)(var8 >>> 16),
               (byte)(var8 >>> 8),
               (byte)var8
            }
         );
         long var10004 = (var10[0] & 255L) << 56
            | (var10[1] & 255L) << 48
            | (var10[2] & 255L) << 40
            | (var10[3] & 255L) << 32
            | (var10[4] & 255L) << 24
            | (var10[5] & 255L) << 16
            | (var10[6] & 255L) << 8
            | var10[7] & 255L;
         byte var14 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      b = var6;
      c = new ConcurrentHashMap();
      q = vQ.Q(a<"i">(23145, 1614150475160463721L ^ var11), Lx.z);
      Q = vQ.Q(a<"i">(13052, 1791002814321148415L ^ var11), Lx.w);
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static long a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 7411;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = c.get(var14);
      if (var10000 != null) {
         return (Long)var10000;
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
      Object[] var9 = (Object[])g.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            g.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/AZ", var15);
      }

      long var16 = (var10[0] & 255L) << 56
         | (var10[1] & 255L) << 48
         | (var10[2] & 255L) << 40
         | (var10[3] & 255L) << 32
         | (var10[4] & 255L) << 24
         | (var10[5] & 255L) << 16
         | (var10[6] & 255L) << 8
         | var10[7] & 255L;
      Long var17 = var16;
      var10000 = c.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Long)var10000;
   }

   private static long a(int var0, long var1, long var3, int var5, long var6) {
      if (var0 == var5 && var1 == var6) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static long a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = a(var4, var5);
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
         throw new RuntimeException("a/AZ" + " : " + var1 + " : " + var2.toString(), var5);
      }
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
         case 0 -> 51;
         case 1 -> 16;
         case 2 -> 44;
         case 3 -> 20;
         case 4 -> 29;
         case 5 -> 4;
         case 6 -> 1;
         case 7 -> 53;
         case 8 -> 10;
         case 9 -> 48;
         case 10 -> 60;
         case 11 -> 37;
         case 12 -> 13;
         case 13 -> 8;
         case 14 -> 26;
         case 15 -> 22;
         case 16 -> 39;
         case 17 -> 2;
         case 18 -> 63;
         case 19 -> 56;
         case 20 -> 7;
         case 21 -> 62;
         case 22 -> 17;
         case 23 -> 61;
         case 24 -> 59;
         case 25 -> 15;
         case 26 -> 38;
         case 27 -> 43;
         case 28 -> 30;
         case 29 -> 32;
         case 30 -> 11;
         case 31 -> 31;
         case 32 -> 34;
         case 33 -> 45;
         case 34 -> 28;
         case 35 -> 58;
         case 36 -> 33;
         case 37 -> 18;
         case 38 -> 3;
         case 39 -> 54;
         case 40 -> 40;
         case 41 -> 42;
         case 42 -> 9;
         case 43 -> 24;
         case 44 -> 5;
         case 45 -> 12;
         case 46 -> 50;
         case 47 -> 23;
         case 48 -> 14;
         case 49 -> 6;
         case 50 -> 52;
         case 51 -> 57;
         case 52 -> 27;
         case 53 -> 0;
         case 54 -> 19;
         case 55 -> 35;
         case 56 -> 36;
         case 57 -> 55;
         case 58 -> 49;
         case 59 -> 25;
         case 60 -> 46;
         case 61 -> 21;
         case 62 -> 47;
         default -> 41;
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
      h[0] = "+^lB";
      h[1] = "l\"\u001ar\u007f8\u0019\u0002\u0011}nwd\u001a\u0002zg>\f";
      h[2] = "\u001ck/\u007f";
      h[3] = "dLG9";
      h[4] = "\u0011J]-";
      h[5] = boolean.class;
      i[5] = "java/lang/Boolean";
      h[6] = "1B66G}Db=9V29z.>_{Q";
      h[7] = void.class;
      i[7] = "java/lang/Void";
      h[8] = ";Zb\u0007]+0UsH<%;^w\u0012";
      h[9] = "Ca\"\u007fq^Qjj\u000e{\"\u001d{ppeXQ&}>\u0017";
      h[10] = "\u0015+a@m\u0016]#qU\u0001\u0003,\u007fyF;PL/ \u0007<j\u0016,h\u0004;\nFu)\u0003\u0001";
      h[11] = "\u0001\t@\t(]\u0013\u0002\bx(!_\u0013\u0012\u0006<[\u0013N\u001fHN\u001cZ\u0013\u0019\u001drBZ\u001eAx";
      h[12] = "r8b\u0003\u0005\u00137=a\u0006w\u0019Iol\u0015\r\b)i:\u0013\u000by";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, AZ.class.getClassLoader());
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
            var12 = b(628222010066657L, 0L);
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
            var23 = b(628222010066657L, 0L);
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
            var23 = b(628222010066657L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 208 && var8 != 'o' && var8 != 'b' && var8 != 'E') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 237) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 251) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 208) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'o') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'b') {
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
         throw new RuntimeException("a/AZ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
