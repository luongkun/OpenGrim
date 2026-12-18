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
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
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

public class AG extends A7<fv, AG> {
   private static final String T;
   private static final String J;
   private static final String A;
   private static final String C;
   private static final String N;
   private static final String i;
   private static final String V;
   private static final String x;
   private static final String H;
   private static final String K;
   private static final String n;
   private boolean P;
   private boolean t;
   private boolean c;
   private pD o;
   private static int[] w;
   private static final long a = odd.bD(MethodHandles.lookup().lookupClass());
   private static final String[] d;
   private static final ConcurrentMap e;
   private static final Map j = new HashMap(13);
   private static final long[] k;
   private static final ConcurrentMap p;
   private static final Map q;
   private static final Object[] s = new Object[16];
   private static final String[] z = new String[16];

   public AG(N9 var1) {
      long var2 = a ^ 127575974412815L;
      super(var1, fv.N(od.T));
      this.P = (boolean)c<"b">(13849, 4037242183621225065L ^ var2);
      this.t = (boolean)c<"b">(13849, 4037242183621225065L ^ var2);
   }

   public AG(xr var1, N9 var2) {
      long var3 = a ^ 66029167340597L;
      super(var1, var2, fv.N(od.T));
      this.P = (boolean)c<"b">(13849, 4037303799294215251L ^ var3);
      this.t = (boolean)c<"b">(13849, 4037303799294215251L ^ var3);
   }

   public od C() {
      return this.f().Fs();
   }

   public List<Q2> e() {
      return this.f().Wx();
   }

   public dK i() {
      return this.f().iF();
   }

   public float c() {
      return this.f().o0();
   }

   public float W() {
      return this.f().o8();
   }

   public boolean P() {
      return this.f().xR();
   }

   public boolean C() {
      return this.f().xN();
   }

   public boolean l() {
      return this.f().x2();
   }

   public <T extends AG> T m(boolean var1) {
      this.A(this.f().Z(var1));
      return (T)this.V(new Object[0]);
   }

   public <T extends AG> T p(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/AG.a J
      // 03: ldc2_w 101807197299169
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 4257050299258339684
      // 0b: lload 2
      // 0c: invokedynamic Å (JJ)[Ljava/lang/String; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: iload 1
      // 14: aload 4
      // 16: ifnonnull 4c
      // 19: ifeq 62
      // 1c: goto 29
      // 1f: ldc2_w 4257586300913848774
      // 22: lload 2
      // 23: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: athrow
      // 29: aload 0
      // 2a: aload 4
      // 2c: ifnonnull 7a
      // 2f: goto 3c
      // 32: ldc2_w 4257586300913848774
      // 35: lload 2
      // 36: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: getfield a/AG.P Z
      // 3f: goto 4c
      // 42: ldc2_w 4257586300913848774
      // 45: lload 2
      // 46: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: ifne 62
      // 4f: aload 0
      // 50: bipush 0
      // 51: anewarray 127
      // 54: invokevirtual a/AG.V ([Ljava/lang/Object;)La/AG;
      // 57: areturn
      // 58: ldc2_w 4257586300913848774
      // 5b: lload 2
      // 5c: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: athrow
      // 62: aload 0
      // 63: aload 0
      // 64: invokevirtual a/AG.f ()Ljava/lang/Object;
      // 67: checkcast a/fv
      // 6a: iload 1
      // 6b: invokevirtual a/fv.m (Z)La/fv;
      // 6e: invokevirtual a/AG.A (Ljava/lang/Object;)La/A7;
      // 71: pop
      // 72: aload 0
      // 73: bipush 0
      // 74: anewarray 127
      // 77: invokevirtual a/AG.V ([Ljava/lang/Object;)La/AG;
      // 7a: areturn
      // try (8 -> 12): 13 java/lang/IllegalArgumentException
      // try (11 -> 20): 21 java/lang/IllegalArgumentException
      // try (17 -> 26): 27 java/lang/IllegalArgumentException
      // try (31 -> 37): 37 java/lang/IllegalArgumentException
   }

   public <T extends AG> T F(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/AG.a J
      // 03: ldc2_w 136379654806655
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -8752125546295051014
      // 0b: lload 2
      // 0c: invokedynamic Å (JJ)[Ljava/lang/String; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 4
      // 16: ifnonnull 49
      // 19: iload 1
      // 1a: putfield a/AG.P Z
      // 1d: iload 1
      // 1e: ifne 41
      // 21: goto 2e
      // 24: ldc2_w -8751658800987001768
      // 27: lload 2
      // 28: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: athrow
      // 2e: aload 0
      // 2f: bipush 0
      // 30: invokevirtual a/AG.p (Z)La/AG;
      // 33: pop
      // 34: goto 41
      // 37: ldc2_w -8751658800987001768
      // 3a: lload 2
      // 3b: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: aload 0
      // 42: bipush 0
      // 43: anewarray 127
      // 46: invokevirtual a/AG.V ([Ljava/lang/Object;)La/AG;
      // 49: areturn
      // try (8 -> 15): 16 java/lang/IllegalArgumentException
      // try (11 -> 24): 25 java/lang/IllegalArgumentException
   }

   public <T extends AG> T J(boolean var1) {
      this.t = var1;
      return (T)this.V(new Object[0]);
   }

   public <T extends AG> T x(boolean var1) {
      this.A(this.f().z(var1));
      return (T)this.V(new Object[0]);
   }

   public <T extends AG> T e() {
      long var1 = a ^ 14131610309944L;
      String[] var3 = f<"Å">(5750328151264458173L, var1);

      AG var10000;
      try {
         var10000 = this;
         boolean var10001 = this.l();
         if (var3 != null) {
            return this.x(var10001);
         }

         if (!var10001) {
            return this.x(true);
         }
      } catch (IllegalArgumentException var4) {
         throw f<"Å">(var4, 5750160366701274399L, var1);
      }

      return var10000.x(false);
   }

   public pD C() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/AG.a J
      // 03: ldc2_w 89901086046520
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 32742932034266
      // 0d: lxor
      // 0e: lstore 3
      // 0f: dup2
      // 10: ldc2_w 82294423736127
      // 13: lxor
      // 14: lstore 5
      // 16: pop2
      // 17: ldc2_w -2031939384162690627
      // 1a: lload 1
      // 1b: invokedynamic Å (JJ)[Ljava/lang/String; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: aload 0
      // 21: invokevirtual a/AG.f ()Ljava/lang/Object;
      // 24: checkcast a/fv
      // 27: astore 8
      // 29: astore 7
      // 2b: aload 8
      // 2d: aload 7
      // 2f: ifnonnull 54
      // 32: invokevirtual a/fv.xR ()Z
      // 35: ifne 68
      // 38: goto 45
      // 3b: ldc2_w -2031983822524724961
      // 3e: lload 1
      // 3f: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: aload 8
      // 47: goto 54
      // 4a: ldc2_w -2031983822524724961
      // 4d: lload 1
      // 4e: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: invokevirtual a/fv.xN ()Z
      // 57: ifeq 68
      // 5a: invokestatic a/Kf.I ()La/od;
      // 5d: areturn
      // 5e: ldc2_w -2031983822524724961
      // 61: lload 1
      // 62: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: aload 0
      // 69: aload 7
      // 6b: ifnonnull 91
      // 6e: getfield a/AG.o La/pD;
      // 71: ifnull 90
      // 74: goto 81
      // 77: ldc2_w -2031983822524724961
      // 7a: lload 1
      // 7b: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: athrow
      // 81: aload 0
      // 82: getfield a/AG.o La/pD;
      // 85: areturn
      // 86: ldc2_w -2031983822524724961
      // 89: lload 1
      // 8a: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: athrow
      // 90: aload 0
      // 91: aload 8
      // 93: aload 7
      // 95: ifnonnull d2
      // 98: invokevirtual a/fv.xR ()Z
      // 9b: ifeq d0
      // 9e: goto ab
      // a1: ldc2_w -2031983822524724961
      // a4: lload 1
      // a5: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: athrow
      // ab: lload 3
      // ac: aload 8
      // ae: bipush 2
      // af: anewarray 127
      // b2: dup_x1
      // b3: swap
      // b4: bipush 1
      // b5: swap
      // b6: aastore
      // b7: dup_x2
      // b8: dup_x2
      // b9: pop
      // ba: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // bd: bipush 0
      // be: swap
      // bf: aastore
      // c0: invokestatic a/AG.T ([Ljava/lang/Object;)La/pD;
      // c3: goto e9
      // c6: ldc2_w -2031983822524724961
      // c9: lload 1
      // ca: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cf: athrow
      // d0: aload 8
      // d2: lload 5
      // d4: bipush 2
      // d5: anewarray 127
      // d8: dup_x2
      // d9: dup_x2
      // da: pop
      // db: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // de: bipush 1
      // df: swap
      // e0: aastore
      // e1: dup_x1
      // e2: swap
      // e3: bipush 0
      // e4: swap
      // e5: aastore
      // e6: invokestatic a/AG.R ([Ljava/lang/Object;)La/pD;
      // e9: putfield a/AG.o La/pD;
      // ec: aload 0
      // ed: getfield a/AG.o La/pD;
      // f0: areturn
      // try (22 -> 27): 28 java/lang/IllegalArgumentException
      // try (25 -> 33): 34 java/lang/IllegalArgumentException
      // try (38 -> 42): 42 java/lang/IllegalArgumentException
      // try (46 -> 51): 52 java/lang/IllegalArgumentException
      // try (49 -> 59): 59 java/lang/IllegalArgumentException
      // try (64 -> 69): 70 java/lang/IllegalArgumentException
      // try (67 -> 92): 92 java/lang/IllegalArgumentException
   }

   public <T extends AG> T Y(pD param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/AG.a J
      // 003: ldc2_w 140432525311876
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 116979035142774
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: ldc2_w -6525373232980287743
      // 014: lload 2
      // 015: invokedynamic Å (JJ)[Ljava/lang/String; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: astore 6
      // 01c: aload 1
      // 01d: ifnonnull 030
      // 020: getstatic a/od.L La/od;
      // 023: goto 031
      // 026: ldc2_w -6525470660618645597
      // 029: lload 2
      // 02a: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: athrow
      // 030: aload 1
      // 031: astore 7
      // 033: aload 7
      // 035: aload 6
      // 037: ifnonnull 0d5
      // 03a: instanceof a/MU
      // 03d: ifeq 0d3
      // 040: goto 04d
      // 043: ldc2_w -6525470660618645597
      // 046: lload 2
      // 047: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: athrow
      // 04d: aload 7
      // 04f: checkcast a/MU
      // 052: astore 8
      // 054: aload 6
      // 056: ifnonnull 0ca
      // 059: aload 0
      // 05a: getfield a/AG.P Z
      // 05d: ifne 098
      // 060: goto 06d
      // 063: ldc2_w -6525470660618645597
      // 066: lload 2
      // 067: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: athrow
      // 06d: aload 0
      // 06e: aload 0
      // 06f: invokevirtual a/AG.f ()Ljava/lang/Object;
      // 072: checkcast a/fv
      // 075: bipush 0
      // 076: invokevirtual a/fv.Z (Z)La/fv;
      // 079: aload 7
      // 07b: invokestatic a/C0b.S (La/pD;)La/od;
      // 07e: invokevirtual a/fv.K (La/od;)La/fv;
      // 081: invokevirtual a/AG.A (Ljava/lang/Object;)La/A7;
      // 084: pop
      // 085: aload 0
      // 086: bipush 0
      // 087: anewarray 127
      // 08a: invokevirtual a/AG.V ([Ljava/lang/Object;)La/AG;
      // 08d: areturn
      // 08e: ldc2_w -6525470660618645597
      // 091: lload 2
      // 092: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: athrow
      // 098: aload 0
      // 099: aload 0
      // 09a: invokevirtual a/AG.f ()Ljava/lang/Object;
      // 09d: lload 4
      // 09f: dup2_x1
      // 0a0: pop2
      // 0a1: checkcast a/fv
      // 0a4: aload 8
      // 0a6: bipush 3
      // 0a7: anewarray 127
      // 0aa: dup_x1
      // 0ab: swap
      // 0ac: bipush 2
      // 0ad: swap
      // 0ae: aastore
      // 0af: dup_x1
      // 0b0: swap
      // 0b1: bipush 1
      // 0b2: swap
      // 0b3: aastore
      // 0b4: dup_x2
      // 0b5: dup_x2
      // 0b6: pop
      // 0b7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ba: bipush 0
      // 0bb: swap
      // 0bc: aastore
      // 0bd: invokestatic a/AG.W ([Ljava/lang/Object;)La/fv;
      // 0c0: invokevirtual a/AG.A (Ljava/lang/Object;)La/A7;
      // 0c3: pop
      // 0c4: aload 0
      // 0c5: aload 8
      // 0c7: putfield a/AG.o La/pD;
      // 0ca: aload 0
      // 0cb: bipush 0
      // 0cc: anewarray 127
      // 0cf: invokevirtual a/AG.V ([Ljava/lang/Object;)La/AG;
      // 0d2: areturn
      // 0d3: aload 7
      // 0d5: aload 6
      // 0d7: ifnonnull 0fc
      // 0da: instanceof a/sz
      // 0dd: ifeq 106
      // 0e0: goto 0ed
      // 0e3: ldc2_w -6525470660618645597
      // 0e6: lload 2
      // 0e7: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: athrow
      // 0ed: aload 7
      // 0ef: goto 0fc
      // 0f2: ldc2_w -6525470660618645597
      // 0f5: lload 2
      // 0f6: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: athrow
      // 0fc: checkcast a/sz
      // 0ff: astore 8
      // 101: aload 6
      // 103: ifnull 119
      // 106: new java/lang/IllegalArgumentException
      // 109: dup
      // 10a: aconst_null
      // 10b: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 10e: athrow
      // 10f: ldc2_w -6525470660618645597
      // 112: lload 2
      // 113: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: athrow
      // 119: aload 0
      // 11a: aload 0
      // 11b: invokevirtual a/AG.f ()Ljava/lang/Object;
      // 11e: checkcast a/fv
      // 121: aload 8
      // 123: invokeinterface a/sz.j ()La/od; 1
      // 128: aload 7
      // 12a: invokeinterface a/pD.properties ()La/m; 1
      // 12f: invokevirtual a/fv.V (La/od;La/m;)La/fv;
      // 132: invokevirtual a/AG.A (Ljava/lang/Object;)La/A7;
      // 135: pop
      // 136: aload 0
      // 137: aload 7
      // 139: putfield a/AG.o La/pD;
      // 13c: aload 0
      // 13d: bipush 0
      // 13e: anewarray 127
      // 141: invokevirtual a/AG.V ([Ljava/lang/Object;)La/AG;
      // 144: ldc2_w -6525252526419361063
      // 147: lload 2
      // 148: invokedynamic Å (JJ)Z bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: ifeq 16a
      // 150: bipush 5
      // 151: anewarray 254
      // 154: ldc2_w -6525215699147265497
      // 157: lload 2
      // 158: invokedynamic Å (Ljava/lang/Object;JJ)V bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: goto 16a
      // 160: ldc2_w -6525470660618645597
      // 163: lload 2
      // 164: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: athrow
      // 16a: areturn
      // try (14 -> 18): 18 java/lang/IllegalArgumentException
      // try (24 -> 29): 30 java/lang/IllegalArgumentException
      // try (37 -> 42): 43 java/lang/IllegalArgumentException
      // try (39 -> 63): 63 java/lang/IllegalArgumentException
      // try (106 -> 110): 111 java/lang/IllegalArgumentException
      // try (108 -> 116): 117 java/lang/IllegalArgumentException
      // try (123 -> 130): 130 java/lang/IllegalArgumentException
      // try (134 -> 161): 162 java/lang/IllegalArgumentException
   }

   public <T extends AG> T w(od param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/AG.a J
      // 03: ldc2_w 12233993677142
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 8332577431186557395
      // 0b: lload 2
      // 0c: invokedynamic Å (JJ)[Ljava/lang/String; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 1
      // 14: aload 4
      // 16: ifnonnull 2c
      // 19: ifnonnull 2f
      // 1c: goto 29
      // 1f: ldc2_w 8332410936313141617
      // 22: lload 2
      // 23: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: athrow
      // 29: getstatic a/od.L La/od;
      // 2c: goto 30
      // 2f: aload 1
      // 30: astore 5
      // 32: aload 4
      // 34: ifnonnull 77
      // 37: aload 0
      // 38: invokevirtual a/AG.C ()La/od;
      // 3b: invokevirtual a/od.m ()I
      // 3e: aload 5
      // 40: invokevirtual a/od.m ()I
      // 43: if_icmpne 66
      // 46: goto 53
      // 49: ldc2_w 8332410936313141617
      // 4c: lload 2
      // 4d: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: aload 0
      // 54: bipush 0
      // 55: anewarray 127
      // 58: invokevirtual a/AG.V ([Ljava/lang/Object;)La/AG;
      // 5b: areturn
      // 5c: ldc2_w 8332410936313141617
      // 5f: lload 2
      // 60: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: aload 0
      // 67: aload 0
      // 68: invokevirtual a/AG.f ()Ljava/lang/Object;
      // 6b: checkcast a/fv
      // 6e: aload 5
      // 70: invokevirtual a/fv.K (La/od;)La/fv;
      // 73: invokevirtual a/AG.A (Ljava/lang/Object;)La/A7;
      // 76: pop
      // 77: aload 0
      // 78: bipush 0
      // 79: anewarray 127
      // 7c: invokevirtual a/AG.V ([Ljava/lang/Object;)La/AG;
      // 7f: areturn
      // try (8 -> 12): 13 java/lang/IllegalArgumentException
      // try (21 -> 29): 30 java/lang/IllegalArgumentException
      // try (23 -> 39): 39 java/lang/IllegalArgumentException
   }

   public <T extends AG> T k(int var1) {
      return this.w(od.A(var1));
   }

   public <T extends AG> T f(List<Q2> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/AG.a J
      // 03: ldc2_w 23915159656804
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 257089899466832353
      // 0b: lload 2
      // 0c: invokedynamic Å (JJ)[Ljava/lang/String; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 4
      // 15: aload 1
      // 16: aload 0
      // 17: invokevirtual a/AG.C ()La/od;
      // 1a: invokestatic a/fv.A (Ljava/util/List;La/od;)Ljava/util/List;
      // 1d: astore 5
      // 1f: ifnonnull 61
      // 22: aload 0
      // 23: invokevirtual a/AG.e ()Ljava/util/List;
      // 26: aload 5
      // 28: invokeinterface java/util/List.equals (Ljava/lang/Object;)Z 2
      // 2d: ifeq 50
      // 30: goto 3d
      // 33: ldc2_w 256904710622423363
      // 36: lload 2
      // 37: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 0
      // 3e: bipush 0
      // 3f: anewarray 127
      // 42: invokevirtual a/AG.V ([Ljava/lang/Object;)La/AG;
      // 45: areturn
      // 46: ldc2_w 256904710622423363
      // 49: lload 2
      // 4a: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: aload 0
      // 51: aload 0
      // 52: invokevirtual a/AG.f ()Ljava/lang/Object;
      // 55: checkcast a/fv
      // 58: aload 5
      // 5a: invokevirtual a/fv.K (Ljava/util/List;)La/fv;
      // 5d: invokevirtual a/AG.A (Ljava/lang/Object;)La/A7;
      // 60: pop
      // 61: aload 0
      // 62: bipush 0
      // 63: anewarray 127
      // 66: invokevirtual a/AG.V ([Ljava/lang/Object;)La/AG;
      // 69: areturn
      // try (14 -> 20): 21 java/lang/IllegalArgumentException
      // try (15 -> 30): 30 java/lang/IllegalArgumentException
   }

   public <T extends AG> T T(dK param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/AG.a J
      // 03: ldc2_w 125752249721618
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 4172367867150042007
      // 0b: lload 2
      // 0c: invokedynamic Å (JJ)[Ljava/lang/String; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 1
      // 14: aload 4
      // 16: ifnonnull 2c
      // 19: ifnonnull 2f
      // 1c: goto 29
      // 1f: ldc2_w 4172253998502515509
      // 22: lload 2
      // 23: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: athrow
      // 29: getstatic a/dK.o La/dK;
      // 2c: goto 30
      // 2f: aload 1
      // 30: astore 5
      // 32: aload 4
      // 34: ifnonnull 71
      // 37: aload 0
      // 38: invokevirtual a/AG.i ()La/dK;
      // 3b: aload 5
      // 3d: if_acmpne 60
      // 40: goto 4d
      // 43: ldc2_w 4172253998502515509
      // 46: lload 2
      // 47: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: aload 0
      // 4e: bipush 0
      // 4f: anewarray 127
      // 52: invokevirtual a/AG.V ([Ljava/lang/Object;)La/AG;
      // 55: areturn
      // 56: ldc2_w 4172253998502515509
      // 59: lload 2
      // 5a: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: athrow
      // 60: aload 0
      // 61: aload 0
      // 62: invokevirtual a/AG.f ()Ljava/lang/Object;
      // 65: checkcast a/fv
      // 68: aload 5
      // 6a: invokevirtual a/fv.o (La/dK;)La/fv;
      // 6d: invokevirtual a/AG.A (Ljava/lang/Object;)La/A7;
      // 70: pop
      // 71: aload 0
      // 72: bipush 0
      // 73: anewarray 127
      // 76: invokevirtual a/AG.V ([Ljava/lang/Object;)La/AG;
      // 79: areturn
      // try (8 -> 12): 13 java/lang/IllegalArgumentException
      // try (21 -> 27): 28 java/lang/IllegalArgumentException
      // try (23 -> 37): 37 java/lang/IllegalArgumentException
   }

   public <T extends AG> T O(float param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/AG.a J
      // 03: ldc2_w 90186198853994
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 3719720546130168303
      // 0b: lload 2
      // 0c: invokedynamic Å (JJ)[Ljava/lang/String; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 4
      // 15: fload 1
      // 16: invokestatic a/fv.e (F)F
      // 19: fstore 5
      // 1b: ifnonnull 5b
      // 1e: aload 0
      // 1f: invokevirtual a/AG.c ()F
      // 22: fload 5
      // 24: invokestatic java/lang/Float.compare (FF)I
      // 27: ifne 4a
      // 2a: goto 37
      // 2d: ldc2_w 3719677244726450509
      // 30: lload 2
      // 31: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: aload 0
      // 38: bipush 0
      // 39: anewarray 127
      // 3c: invokevirtual a/AG.V ([Ljava/lang/Object;)La/AG;
      // 3f: areturn
      // 40: ldc2_w 3719677244726450509
      // 43: lload 2
      // 44: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: aload 0
      // 4b: aload 0
      // 4c: invokevirtual a/AG.f ()Ljava/lang/Object;
      // 4f: checkcast a/fv
      // 52: fload 5
      // 54: invokevirtual a/fv.d (F)La/fv;
      // 57: invokevirtual a/AG.A (Ljava/lang/Object;)La/A7;
      // 5a: pop
      // 5b: aload 0
      // 5c: bipush 0
      // 5d: anewarray 127
      // 60: invokevirtual a/AG.V ([Ljava/lang/Object;)La/AG;
      // 63: areturn
      // try (12 -> 18): 19 java/lang/IllegalArgumentException
      // try (13 -> 28): 28 java/lang/IllegalArgumentException
   }

   public <T extends AG> T T(float var1) {
      this.A(this.f().H(fv.G(var1)));
      return (T)this.V(new Object[0]);
   }

   protected void w() {
      long var1 = a ^ 10533744823192L;
      this.c = (boolean)c<"b">(13849, 4037292293194671102L ^ var1);
      this.A(this.f().z(false));
   }

   @Override
   protected void i() {
      this.o = null;
   }

   @Override
   protected CJQ j() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/AG.a J
      // 003: ldc2_w 8486067430139
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: invokevirtual a/AG.f ()Ljava/lang/Object;
      // 00c: checkcast a/fv
      // 00f: astore 4
      // 011: new a/C0E
      // 014: dup
      // 015: invokespecial a/C0E.<init> ()V
      // 018: astore 5
      // 01a: ldc2_w 8650939419397702270
      // 01d: lload 1
      // 01e: invokedynamic Å (JJ)[Ljava/lang/String; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: aload 5
      // 025: sipush 8295
      // 028: ldc2_w 3434776265937577785
      // 02b: lload 1
      // 02c: lxor
      // 02d: invokedynamic h (IJ)Ljava/lang/String; bsm=a/AG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: aload 4
      // 034: invokevirtual a/fv.Fs ()La/od;
      // 037: invokevirtual a/od.m ()I
      // 03a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 03d: invokevirtual a/C0E.n (Ljava/lang/String;Ljava/lang/Number;)V
      // 040: aload 5
      // 042: sipush 22893
      // 045: ldc2_w 2004676909359242789
      // 048: lload 1
      // 049: lxor
      // 04a: invokedynamic h (IJ)Ljava/lang/String; bsm=a/AG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: aload 4
      // 051: invokevirtual a/fv.xR ()Z
      // 054: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 057: invokevirtual a/C0E.z (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 05a: astore 3
      // 05b: aload 5
      // 05d: sipush 26860
      // 060: ldc2_w 154928749404237729
      // 063: lload 1
      // 064: lxor
      // 065: invokedynamic h (IJ)Ljava/lang/String; bsm=a/AG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: aload 4
      // 06c: invokevirtual a/fv.iF ()La/dK;
      // 06f: invokevirtual a/dK.name ()Ljava/lang/String;
      // 072: invokevirtual a/C0E.R (Ljava/lang/String;Ljava/lang/String;)V
      // 075: aload 5
      // 077: sipush 286
      // 07a: ldc2_w 3398013097073526344
      // 07d: lload 1
      // 07e: lxor
      // 07f: invokedynamic h (IJ)Ljava/lang/String; bsm=a/AG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: aload 4
      // 086: invokevirtual a/fv.o0 ()F
      // 089: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 08c: invokevirtual a/C0E.n (Ljava/lang/String;Ljava/lang/Number;)V
      // 08f: aload 5
      // 091: sipush 16655
      // 094: ldc2_w 245504399297283648
      // 097: lload 1
      // 098: lxor
      // 099: invokedynamic h (IJ)Ljava/lang/String; bsm=a/AG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: aload 4
      // 0a0: invokevirtual a/fv.o8 ()F
      // 0a3: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0a6: invokevirtual a/C0E.n (Ljava/lang/String;Ljava/lang/Number;)V
      // 0a9: new a/CJG
      // 0ac: dup
      // 0ad: invokespecial a/CJG.<init> ()V
      // 0b0: astore 6
      // 0b2: aload 4
      // 0b4: invokevirtual a/fv.Wx ()Ljava/util/List;
      // 0b7: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0bc: astore 7
      // 0be: aload 7
      // 0c0: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0c5: ifeq 154
      // 0c8: aload 7
      // 0ca: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0cf: checkcast a/Q2
      // 0d2: astore 8
      // 0d4: aload 3
      // 0d5: new a/C0E
      // 0d8: dup
      // 0d9: invokespecial a/C0E.<init> ()V
      // 0dc: astore 9
      // 0de: aload 9
      // 0e0: sipush 2087
      // 0e3: ldc2_w 5475627568464973682
      // 0e6: lload 1
      // 0e7: lxor
      // 0e8: invokedynamic h (IJ)Ljava/lang/String; bsm=a/AG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: aload 8
      // 0ef: invokevirtual a/Q2.T2 ()F
      // 0f2: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0f5: invokevirtual a/C0E.n (Ljava/lang/String;Ljava/lang/Number;)V
      // 0f8: ifnonnull 182
      // 0fb: aload 9
      // 0fd: sipush 8295
      // 100: ldc2_w 3434776265937577785
      // 103: lload 1
      // 104: lxor
      // 105: invokedynamic h (IJ)Ljava/lang/String; bsm=a/AG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: aload 8
      // 10c: invokevirtual a/Q2.Kj ()La/od;
      // 10f: invokevirtual a/od.m ()I
      // 112: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 115: invokevirtual a/C0E.n (Ljava/lang/String;Ljava/lang/Number;)V
      // 118: aload 3
      // 119: aload 6
      // 11b: aload 9
      // 11d: invokevirtual a/CJG.e (La/CJQ;)V
      // 120: ifnull 0be
      // 123: goto 130
      // 126: ldc2_w 8651317091503592156
      // 129: lload 1
      // 12a: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: athrow
      // 130: ldc2_w 8651095379058368422
      // 133: lload 1
      // 134: invokedynamic Å (JJ)Z bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: ifeq 14a
      // 13c: bipush 0
      // 13d: goto 14b
      // 140: ldc2_w 8651317091503592156
      // 143: lload 1
      // 144: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: athrow
      // 14a: bipush 1
      // 14b: ldc2_w 8651391217278380639
      // 14e: lload 1
      // 14f: invokedynamic Å (ZJJ)V bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: aload 5
      // 156: sipush 3097
      // 159: ldc2_w 2716133818843745102
      // 15c: lload 1
      // 15d: lxor
      // 15e: invokedynamic h (IJ)Ljava/lang/String; bsm=a/AG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: aload 6
      // 165: invokevirtual a/C0E.w (Ljava/lang/String;La/CJQ;)V
      // 168: aload 5
      // 16a: sipush 15693
      // 16d: ldc2_w 2743017448804055575
      // 170: lload 1
      // 171: lxor
      // 172: invokedynamic h (IJ)Ljava/lang/String; bsm=a/AG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: aload 4
      // 179: invokevirtual a/fv.xN ()Z
      // 17c: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 17f: invokevirtual a/C0E.z (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 182: aload 0
      // 183: invokevirtual a/AG.C ()La/pD;
      // 186: astore 7
      // 188: aload 7
      // 18a: aload 3
      // 18b: ifnonnull 1b0
      // 18e: instanceof a/MU
      // 191: ifne 260
      // 194: goto 1a1
      // 197: ldc2_w 8651317091503592156
      // 19a: lload 1
      // 19b: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0: athrow
      // 1a1: aload 7
      // 1a3: goto 1b0
      // 1a6: ldc2_w 8651317091503592156
      // 1a9: lload 1
      // 1aa: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: athrow
      // 1b0: instanceof a/sz
      // 1b3: dup
      // 1b4: istore 10
      // 1b6: aload 3
      // 1b7: ifnonnull 1fd
      // 1ba: ifeq 1e0
      // 1bd: goto 1ca
      // 1c0: ldc2_w 8651317091503592156
      // 1c3: lload 1
      // 1c4: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: athrow
      // 1ca: iload 10
      // 1cc: sipush 7172
      // 1cf: ldc2_w 7584205762919784591
      // 1d2: lload 1
      // 1d3: lxor
      // 1d4: invokedynamic b (IJ)I bsm=a/AG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: ixor
      // 1da: istore 11
      // 1dc: aload 3
      // 1dd: ifnull 2f5
      // 1e0: iload 10
      // 1e2: sipush 5632
      // 1e5: ldc2_w 7725185147961043586
      // 1e8: lload 1
      // 1e9: lxor
      // 1ea: invokedynamic b (IJ)I bsm=a/AG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: ixor
      // 1f0: goto 1fd
      // 1f3: ldc2_w 8651317091503592156
      // 1f6: lload 1
      // 1f7: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fc: athrow
      // 1fd: istore 11
      // 1ff: aload 3
      // 200: ifnull 2f5
      // 203: getstatic a/m.Q La/m;
      // 206: aload 7
      // 208: invokeinterface a/pD.properties ()La/m; 1
      // 20d: invokevirtual a/m.equals (Ljava/lang/Object;)Z
      // 210: dup
      // 211: aload 3
      // 212: ifnonnull 259
      // 215: goto 222
      // 218: ldc2_w 8651317091503592156
      // 21b: lload 1
      // 21c: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: athrow
      // 222: istore 10
      // 224: ifne 23d
      // 227: iload 10
      // 229: sipush 26169
      // 22c: ldc2_w 2677025029001714366
      // 22f: lload 1
      // 230: lxor
      // 231: invokedynamic b (IJ)I bsm=a/AG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 236: ixor
      // 237: istore 11
      // 239: aload 3
      // 23a: ifnull 2f5
      // 23d: iload 10
      // 23f: sipush 2252
      // 242: ldc2_w 8304252836194022465
      // 245: lload 1
      // 246: lxor
      // 247: invokedynamic b (IJ)I bsm=a/AG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24c: goto 259
      // 24f: ldc2_w 8651317091503592156
      // 252: lload 1
      // 253: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 258: athrow
      // 259: ixor
      // 25a: istore 11
      // 25c: aload 3
      // 25d: ifnull 2f5
      // 260: aload 5
      // 262: sipush 11441
      // 265: ldc2_w 8093673509189938145
      // 268: lload 1
      // 269: lxor
      // 26a: invokedynamic h (IJ)Ljava/lang/String; bsm=a/AG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26f: aload 7
      // 271: invokestatic a/CJL.e (La/pD;)La/C0E;
      // 274: invokevirtual a/C0E.w (Ljava/lang/String;La/CJQ;)V
      // 277: aload 0
      // 278: getfield a/AG.c Z
      // 27b: dup
      // 27c: istore 10
      // 27e: aload 3
      // 27f: ifnonnull 2c5
      // 282: ifeq 2a8
      // 285: goto 292
      // 288: ldc2_w 8651317091503592156
      // 28b: lload 1
      // 28c: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 291: athrow
      // 292: iload 10
      // 294: sipush 16222
      // 297: ldc2_w 2253501946396361681
      // 29a: lload 1
      // 29b: lxor
      // 29c: invokedynamic b (IJ)I bsm=a/AG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a1: ixor
      // 2a2: istore 11
      // 2a4: aload 3
      // 2a5: ifnull 2f5
      // 2a8: iload 10
      // 2aa: sipush 4837
      // 2ad: ldc2_w 338532812482211435
      // 2b0: lload 1
      // 2b1: lxor
      // 2b2: invokedynamic b (IJ)I bsm=a/AG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b7: ixor
      // 2b8: goto 2c5
      // 2bb: ldc2_w 8651317091503592156
      // 2be: lload 1
      // 2bf: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c4: athrow
      // 2c5: istore 11
      // 2c7: aload 3
      // 2c8: ifnull 2f5
      // 2cb: aload 5
      // 2cd: sipush 4822
      // 2d0: ldc2_w 5915926209753011608
      // 2d3: lload 1
      // 2d4: lxor
      // 2d5: invokedynamic h (IJ)Ljava/lang/String; bsm=a/AG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2da: aload 4
      // 2dc: invokevirtual a/fv.x2 ()Z
      // 2df: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 2e2: invokevirtual a/C0E.z (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 2e5: goto 2f2
      // 2e8: ldc2_w 8651317091503592156
      // 2eb: lload 1
      // 2ec: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f1: athrow
      // 2f2: aload 5
      // 2f4: areturn
      // 2f5: iload 11
      // 2f7: iload 10
      // 2f9: ixor
      // 2fa: sipush 16222
      // 2fd: ldc2_w 2253501946396361681
      // 300: lload 1
      // 301: lxor
      // 302: invokedynamic b (IJ)I bsm=a/AG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 307: ixor
      // 308: tableswitch 40 0 5 -61 -261 -145 -168 -22 -145
      // 330: aconst_null
      // 331: athrow
      // try (87 -> 114): 115 java/lang/IllegalArgumentException
      // try (119 -> 125): 125 java/lang/IllegalArgumentException
      // try (154 -> 159): 160 java/lang/IllegalArgumentException
      // try (157 -> 165): 166 java/lang/IllegalArgumentException
      // try (173 -> 176): 177 java/lang/IllegalArgumentException
      // try (189 -> 198): 199 java/lang/IllegalArgumentException
      // try (204 -> 213): 214 java/lang/IllegalArgumentException
      // try (228 -> 236): 237 java/lang/IllegalArgumentException
      // try (258 -> 261): 262 java/lang/IllegalArgumentException
      // try (274 -> 283): 284 java/lang/IllegalArgumentException
      // try (289 -> 301): 302 java/lang/IllegalArgumentException
   }

   @Override
   protected void r(CJQ param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/AG.a J
      // 003: ldc2_w 13541995476100
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 135740850682548
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 11501216101659
      // 014: lxor
      // 015: lstore 6
      // 017: pop2
      // 018: ldc2_w -1265154746344057855
      // 01b: lload 2
      // 01c: invokedynamic Å (JJ)[Ljava/lang/String; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: aload 0
      // 022: invokevirtual a/AG.l ()Z
      // 025: istore 9
      // 027: astore 8
      // 029: aload 0
      // 02a: getfield a/AG.c Z
      // 02d: dup
      // 02e: istore 16
      // 030: aload 8
      // 032: ifnonnull 079
      // 035: ifeq 05c
      // 038: goto 045
      // 03b: ldc2_w -1265321374494571357
      // 03e: lload 2
      // 03f: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: athrow
      // 045: iload 16
      // 047: sipush 4254
      // 04a: ldc2_w 2579412591764634219
      // 04d: lload 2
      // 04e: lxor
      // 04f: invokedynamic b (IJ)I bsm=a/AG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: ixor
      // 055: istore 17
      // 057: aload 8
      // 059: ifnull 409
      // 05c: iload 16
      // 05e: sipush 26670
      // 061: ldc2_w 8511504600869503698
      // 064: lload 2
      // 065: lxor
      // 066: invokedynamic b (IJ)I bsm=a/AG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: ixor
      // 06c: goto 079
      // 06f: ldc2_w -1265321374494571357
      // 072: lload 2
      // 073: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: athrow
      // 079: istore 17
      // 07b: aload 8
      // 07d: ifnull 409
      // 080: aload 1
      // 081: invokestatic a/Xj.N (La/CJQ;)Z
      // 084: aload 8
      // 086: ifnonnull 0d0
      // 089: goto 096
      // 08c: ldc2_w -1265321374494571357
      // 08f: lload 2
      // 090: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: dup
      // 097: istore 16
      // 099: ifeq 0b3
      // 09c: iload 16
      // 09e: sipush 20326
      // 0a1: ldc2_w 3535002454545638801
      // 0a4: lload 2
      // 0a5: lxor
      // 0a6: invokedynamic b (IJ)I bsm=a/AG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: ixor
      // 0ac: istore 17
      // 0ae: aload 8
      // 0b0: ifnull 409
      // 0b3: iload 16
      // 0b5: sipush 27667
      // 0b8: ldc2_w 45937194781705961
      // 0bb: lload 2
      // 0bc: lxor
      // 0bd: invokedynamic b (IJ)I bsm=a/AG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: ixor
      // 0c3: goto 0d0
      // 0c6: ldc2_w -1265321374494571357
      // 0c9: lload 2
      // 0ca: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: athrow
      // 0d0: istore 17
      // 0d2: aload 8
      // 0d4: ifnull 409
      // 0d7: aload 0
      // 0d8: aload 1
      // 0d9: invokevirtual a/CJQ.i ()Z
      // 0dc: invokevirtual a/AG.x (Z)La/AG;
      // 0df: pop
      // 0e0: return
      // 0e1: ldc2_w -1265321374494571357
      // 0e4: lload 2
      // 0e5: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: athrow
      // 0eb: aload 1
      // 0ec: invokevirtual a/CJQ.p ()Z
      // 0ef: aload 8
      // 0f1: ifnonnull 12d
      // 0f4: dup
      // 0f5: istore 16
      // 0f7: ifne 111
      // 0fa: iload 16
      // 0fc: sipush 17406
      // 0ff: ldc2_w 4796603197179472136
      // 102: lload 2
      // 103: lxor
      // 104: invokedynamic b (IJ)I bsm=a/AG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: ixor
      // 10a: istore 17
      // 10c: aload 8
      // 10e: ifnull 409
      // 111: iload 16
      // 113: bipush 7
      // 115: ldc2_w 3310106804133292788
      // 118: lload 2
      // 119: lxor
      // 11a: invokedynamic b (IJ)I bsm=a/AG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: ixor
      // 120: goto 12d
      // 123: ldc2_w -1265321374494571357
      // 126: lload 2
      // 127: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: athrow
      // 12d: istore 17
      // 12f: aload 8
      // 131: ifnull 409
      // 134: aload 0
      // 135: aload 1
      // 136: invokevirtual a/CJQ.Q ()I
      // 139: invokestatic a/od.A (I)La/od;
      // 13c: iload 9
      // 13e: invokestatic a/fv.x (La/od;Z)La/fv;
      // 141: invokevirtual a/AG.A (Ljava/lang/Object;)La/A7;
      // 144: pop
      // 145: return
      // 146: aload 1
      // 147: invokevirtual a/CJQ.e ()La/C0E;
      // 14a: astore 10
      // 14c: aload 0
      // 14d: getfield a/AG.c Z
      // 150: ifeq 165
      // 153: aload 10
      // 155: invokestatic a/Xj.f (La/C0E;)Ljava/lang/Boolean;
      // 158: goto 166
      // 15b: ldc2_w -1265321374494571357
      // 15e: lload 2
      // 15f: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: athrow
      // 165: aconst_null
      // 166: astore 11
      // 168: aload 11
      // 16a: aload 8
      // 16c: ifnonnull 181
      // 16f: ifnull 186
      // 172: goto 17f
      // 175: ldc2_w -1265321374494571357
      // 178: lload 2
      // 179: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: athrow
      // 17f: aload 11
      // 181: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 184: istore 9
      // 186: aload 0
      // 187: invokevirtual a/AG.C ()La/od;
      // 18a: iload 9
      // 18c: invokestatic a/fv.x (La/od;Z)La/fv;
      // 18f: astore 12
      // 191: aload 8
      // 193: aload 10
      // 195: sipush 11441
      // 198: ldc2_w 8093684087096475038
      // 19b: lload 2
      // 19c: lxor
      // 19d: invokedynamic h (IJ)Ljava/lang/String; bsm=a/AG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: invokevirtual a/C0E.k (Ljava/lang/String;)La/CJQ;
      // 1a5: invokestatic a/CJL.z (La/CJQ;)La/pD;
      // 1a8: astore 13
      // 1aa: ifnonnull 1f4
      // 1ad: aload 13
      // 1af: ifnull 1f5
      // 1b2: goto 1bf
      // 1b5: ldc2_w -1265321374494571357
      // 1b8: lload 2
      // 1b9: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: athrow
      // 1bf: aload 0
      // 1c0: aload 12
      // 1c2: aload 10
      // 1c4: aload 13
      // 1c6: lload 4
      // 1c8: bipush 4
      // 1c9: anewarray 127
      // 1cc: dup_x2
      // 1cd: dup_x2
      // 1ce: pop
      // 1cf: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d2: bipush 3
      // 1d3: swap
      // 1d4: aastore
      // 1d5: dup_x1
      // 1d6: swap
      // 1d7: bipush 2
      // 1d8: swap
      // 1d9: aastore
      // 1da: dup_x1
      // 1db: swap
      // 1dc: bipush 1
      // 1dd: swap
      // 1de: aastore
      // 1df: dup_x1
      // 1e0: swap
      // 1e1: bipush 0
      // 1e2: swap
      // 1e3: aastore
      // 1e4: invokevirtual a/AG.I ([Ljava/lang/Object;)V
      // 1e7: goto 1f4
      // 1ea: ldc2_w -1265321374494571357
      // 1ed: lload 2
      // 1ee: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: athrow
      // 1f4: return
      // 1f5: aload 10
      // 1f7: aload 8
      // 1f9: ifnonnull 23d
      // 1fc: sipush 8295
      // 1ff: ldc2_w 3434783305738383686
      // 202: lload 2
      // 203: lxor
      // 204: invokedynamic h (IJ)Ljava/lang/String; bsm=a/AG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: invokevirtual a/C0E.M (Ljava/lang/String;)Z
      // 20c: ifeq 23b
      // 20f: goto 21c
      // 212: ldc2_w -1265321374494571357
      // 215: lload 2
      // 216: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b: athrow
      // 21c: aload 10
      // 21e: sipush 8295
      // 221: ldc2_w 3434783305738383686
      // 224: lload 2
      // 225: lxor
      // 226: invokedynamic h (IJ)Ljava/lang/String; bsm=a/AG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22b: invokevirtual a/C0E.k (Ljava/lang/String;)La/CJQ;
      // 22e: invokevirtual a/CJQ.Q ()I
      // 231: invokestatic a/od.A (I)La/od;
      // 234: iload 9
      // 236: invokestatic a/fv.x (La/od;Z)La/fv;
      // 239: astore 12
      // 23b: aload 10
      // 23d: lload 6
      // 23f: bipush 2
      // 240: anewarray 127
      // 243: dup_x2
      // 244: dup_x2
      // 245: pop
      // 246: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 249: bipush 1
      // 24a: swap
      // 24b: aastore
      // 24c: dup_x1
      // 24d: swap
      // 24e: bipush 0
      // 24f: swap
      // 250: aastore
      // 251: invokestatic a/AG.u ([Ljava/lang/Object;)Ljava/util/List;
      // 254: astore 14
      // 256: aload 14
      // 258: invokeinterface java/util/List.isEmpty ()Z 1
      // 25d: aload 8
      // 25f: ifnonnull 2b9
      // 262: ifne 288
      // 265: goto 272
      // 268: ldc2_w -1265321374494571357
      // 26b: lload 2
      // 26c: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 271: athrow
      // 272: aload 12
      // 274: aload 14
      // 276: aload 12
      // 278: invokevirtual a/fv.Fs ()La/od;
      // 27b: invokestatic a/fv.A (Ljava/util/List;La/od;)Ljava/util/List;
      // 27e: invokevirtual a/fv.K (Ljava/util/List;)La/fv;
      // 281: astore 12
      // 283: aload 8
      // 285: ifnull 2ff
      // 288: aload 10
      // 28a: aload 8
      // 28c: ifnonnull 301
      // 28f: goto 29c
      // 292: ldc2_w -1265321374494571357
      // 295: lload 2
      // 296: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29b: athrow
      // 29c: sipush 16671
      // 29f: ldc2_w 1007199021808128044
      // 2a2: lload 2
      // 2a3: lxor
      // 2a4: invokedynamic h (IJ)Ljava/lang/String; bsm=a/AG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a9: invokevirtual a/C0E.M (Ljava/lang/String;)Z
      // 2ac: goto 2b9
      // 2af: ldc2_w -1265321374494571357
      // 2b2: lload 2
      // 2b3: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b8: athrow
      // 2b9: ifeq 2ff
      // 2bc: new a/Q2
      // 2bf: dup
      // 2c0: fconst_0
      // 2c1: aload 12
      // 2c3: invokevirtual a/fv.Fs ()La/od;
      // 2c6: invokespecial a/Q2.<init> (FLa/od;)V
      // 2c9: new a/Q2
      // 2cc: dup
      // 2cd: fconst_1
      // 2ce: aload 10
      // 2d0: sipush 16671
      // 2d3: ldc2_w 1007199021808128044
      // 2d6: lload 2
      // 2d7: lxor
      // 2d8: invokedynamic h (IJ)Ljava/lang/String; bsm=a/AG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2dd: invokevirtual a/C0E.k (Ljava/lang/String;)La/CJQ;
      // 2e0: invokevirtual a/CJQ.Q ()I
      // 2e3: invokestatic a/od.A (I)La/od;
      // 2e6: invokespecial a/Q2.<init> (FLa/od;)V
      // 2e9: invokestatic java/util/List.of (Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;
      // 2ec: astore 15
      // 2ee: aload 12
      // 2f0: aload 15
      // 2f2: aload 12
      // 2f4: invokevirtual a/fv.Fs ()La/od;
      // 2f7: invokestatic a/fv.A (Ljava/util/List;La/od;)Ljava/util/List;
      // 2fa: invokevirtual a/fv.K (Ljava/util/List;)La/fv;
      // 2fd: astore 12
      // 2ff: aload 10
      // 301: sipush 22893
      // 304: ldc2_w 2004665747063015514
      // 307: lload 2
      // 308: lxor
      // 309: invokedynamic h (IJ)Ljava/lang/String; bsm=a/AG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30e: invokevirtual a/C0E.M (Ljava/lang/String;)Z
      // 311: ifeq 37d
      // 314: aload 12
      // 316: aload 10
      // 318: sipush 22893
      // 31b: ldc2_w 2004665747063015514
      // 31e: lload 2
      // 31f: lxor
      // 320: invokedynamic h (IJ)Ljava/lang/String; bsm=a/AG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 325: invokevirtual a/C0E.k (Ljava/lang/String;)La/CJQ;
      // 328: invokevirtual a/CJQ.i ()Z
      // 32b: aload 8
      // 32d: ifnonnull 35e
      // 330: goto 33d
      // 333: ldc2_w -1265321374494571357
      // 336: lload 2
      // 337: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33c: athrow
      // 33d: ifeq 377
      // 340: goto 34d
      // 343: ldc2_w -1265321374494571357
      // 346: lload 2
      // 347: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34c: athrow
      // 34d: aload 0
      // 34e: getfield a/AG.P Z
      // 351: goto 35e
      // 354: ldc2_w -1265321374494571357
      // 357: lload 2
      // 358: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35d: athrow
      // 35e: aload 8
      // 360: ifnonnull 374
      // 363: ifeq 377
      // 366: goto 373
      // 369: ldc2_w -1265321374494571357
      // 36c: lload 2
      // 36d: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 372: athrow
      // 373: bipush 1
      // 374: goto 378
      // 377: bipush 0
      // 378: invokevirtual a/fv.m (Z)La/fv;
      // 37b: astore 12
      // 37d: aload 12
      // 37f: aload 10
      // 381: sipush 26860
      // 384: ldc2_w 154917921450146270
      // 387: lload 2
      // 388: lxor
      // 389: invokedynamic h (IJ)Ljava/lang/String; bsm=a/AG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38e: ldc_w a/dK
      // 391: aload 12
      // 393: invokevirtual a/fv.iF ()La/dK;
      // 396: invokestatic a/kd.x (La/C0E;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Enum;)Ljava/lang/Enum;
      // 399: checkcast a/dK
      // 39c: invokevirtual a/fv.o (La/dK;)La/fv;
      // 39f: astore 12
      // 3a1: aload 12
      // 3a3: aload 10
      // 3a5: sipush 286
      // 3a8: ldc2_w 3398002269943091255
      // 3ab: lload 2
      // 3ac: lxor
      // 3ad: invokedynamic h (IJ)Ljava/lang/String; bsm=a/AG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b2: aload 12
      // 3b4: invokevirtual a/fv.o0 ()F
      // 3b7: invokestatic a/kd.N (La/C0E;Ljava/lang/String;F)F
      // 3ba: invokestatic a/fv.e (F)F
      // 3bd: invokevirtual a/fv.d (F)La/fv;
      // 3c0: astore 12
      // 3c2: aload 12
      // 3c4: aload 10
      // 3c6: sipush 16655
      // 3c9: ldc2_w 245515536471265343
      // 3cc: lload 2
      // 3cd: lxor
      // 3ce: invokedynamic h (IJ)Ljava/lang/String; bsm=a/AG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d3: aload 12
      // 3d5: invokevirtual a/fv.o8 ()F
      // 3d8: invokestatic a/kd.N (La/C0E;Ljava/lang/String;F)F
      // 3db: invokestatic a/fv.G (F)F
      // 3de: invokevirtual a/fv.H (F)La/fv;
      // 3e1: astore 12
      // 3e3: aload 12
      // 3e5: aload 10
      // 3e7: sipush 15693
      // 3ea: ldc2_w 2743022237085166696
      // 3ed: lload 2
      // 3ee: lxor
      // 3ef: invokedynamic h (IJ)Ljava/lang/String; bsm=a/AG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f4: aload 12
      // 3f6: invokevirtual a/fv.xN ()Z
      // 3f9: invokestatic a/kd.y (La/C0E;Ljava/lang/String;Z)Z
      // 3fc: invokevirtual a/fv.Z (Z)La/fv;
      // 3ff: astore 12
      // 401: aload 0
      // 402: aload 12
      // 404: invokevirtual a/AG.A (Ljava/lang/Object;)La/A7;
      // 407: pop
      // 408: return
      // 409: iload 17
      // 40b: iload 16
      // 40d: ixor
      // 40e: sipush 27667
      // 411: ldc2_w 45937194781705961
      // 414: lload 2
      // 415: lxor
      // 416: invokedynamic b (IJ)I bsm=a/AG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41b: ixor
      // 41c: tableswitch 40 0 5 -817 -744 -726 -924 -837 -817
      // 444: aconst_null
      // 445: athrow
      // try (25 -> 28): 29 java/lang/IllegalArgumentException
      // try (41 -> 50): 51 java/lang/IllegalArgumentException
      // try (56 -> 62): 63 java/lang/IllegalArgumentException
      // try (78 -> 87): 88 java/lang/IllegalArgumentException
      // try (93 -> 101): 101 java/lang/IllegalArgumentException
      // try (120 -> 129): 130 java/lang/IllegalArgumentException
      // try (149 -> 155): 155 java/lang/IllegalArgumentException
      // try (161 -> 165): 166 java/lang/IllegalArgumentException
      // try (188 -> 191): 192 java/lang/IllegalArgumentException
      // try (189 -> 226): 227 java/lang/IllegalArgumentException
      // try (232 -> 242): 243 java/lang/IllegalArgumentException
      // try (277 -> 282): 283 java/lang/IllegalArgumentException
      // try (294 -> 299): 300 java/lang/IllegalArgumentException
      // try (296 -> 310): 311 java/lang/IllegalArgumentException
      // try (345 -> 363): 364 java/lang/IllegalArgumentException
      // try (352 -> 369): 370 java/lang/IllegalArgumentException
      // try (368 -> 376): 377 java/lang/IllegalArgumentException
      // try (381 -> 384): 385 java/lang/IllegalArgumentException
   }

   private void I(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast a/pD
      // 007: astore 3
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast a/fv
      // 00e: astore 2
      // 00f: dup
      // 010: bipush 3
      // 011: aaload
      // 012: checkcast java/lang/Long
      // 015: invokevirtual java/lang/Long.longValue ()J
      // 018: lstore 5
      // 01a: pop
      // 01b: getstatic a/AG.a J
      // 01e: lload 5
      // 020: lxor
      // 021: lstore 5
      // 023: lload 5
      // 025: dup2
      // 026: ldc2_w 68303458963764
      // 029: lxor
      // 02a: lstore 7
      // 02c: pop2
      // 02d: ldc2_w -3588414640806988733
      // 030: lload 5
      // 032: invokedynamic Å (JJ)[Ljava/lang/String; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: aload 1
      // 038: bipush 1
      // 039: aaload
      // 03a: checkcast a/C0E
      // 03d: sipush 15693
      // 040: ldc2_w 2742986440233536554
      // 043: lload 5
      // 045: lxor
      // 046: invokedynamic h (IJ)Ljava/lang/String; bsm=a/AG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: bipush 0
      // 04c: invokestatic a/kd.y (La/C0E;Ljava/lang/String;Z)Z
      // 04f: istore 10
      // 051: astore 9
      // 053: aload 3
      // 054: aload 9
      // 056: ifnonnull 0eb
      // 059: instanceof a/MU
      // 05c: ifeq 0ea
      // 05f: goto 06d
      // 062: ldc2_w -3588652594288204575
      // 065: lload 5
      // 067: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: athrow
      // 06d: aload 3
      // 06e: checkcast a/MU
      // 071: astore 11
      // 073: lconst_0
      // 074: lload 5
      // 076: lcmp
      // 077: ifge 07f
      // 07a: aload 9
      // 07c: ifnonnull 0e9
      // 07f: aload 0
      // 080: lconst_0
      // 081: lload 5
      // 083: lcmp
      // 084: ifge 0e4
      // 087: getfield a/AG.P Z
      // 08a: ifne 0ba
      // 08d: goto 09b
      // 090: ldc2_w -3588652594288204575
      // 093: lload 5
      // 095: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: athrow
      // 09b: aload 0
      // 09c: aload 2
      // 09d: aload 11
      // 09f: invokestatic a/C0b.S (La/pD;)La/od;
      // 0a2: invokevirtual a/fv.K (La/od;)La/fv;
      // 0a5: iload 10
      // 0a7: invokevirtual a/fv.Z (Z)La/fv;
      // 0aa: invokevirtual a/AG.A (Ljava/lang/Object;)La/A7;
      // 0ad: pop
      // 0ae: return
      // 0af: ldc2_w -3588652594288204575
      // 0b2: lload 5
      // 0b4: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: athrow
      // 0ba: aload 0
      // 0bb: lload 7
      // 0bd: aload 2
      // 0be: aload 11
      // 0c0: bipush 3
      // 0c1: anewarray 127
      // 0c4: dup_x1
      // 0c5: swap
      // 0c6: bipush 2
      // 0c7: swap
      // 0c8: aastore
      // 0c9: dup_x1
      // 0ca: swap
      // 0cb: bipush 1
      // 0cc: swap
      // 0cd: aastore
      // 0ce: dup_x2
      // 0cf: dup_x2
      // 0d0: pop
      // 0d1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d4: bipush 0
      // 0d5: swap
      // 0d6: aastore
      // 0d7: invokestatic a/AG.W ([Ljava/lang/Object;)La/fv;
      // 0da: iload 10
      // 0dc: invokevirtual a/fv.Z (Z)La/fv;
      // 0df: invokevirtual a/AG.A (Ljava/lang/Object;)La/A7;
      // 0e2: pop
      // 0e3: aload 0
      // 0e4: aload 11
      // 0e6: putfield a/AG.o La/pD;
      // 0e9: return
      // 0ea: aload 3
      // 0eb: aload 9
      // 0ed: ifnonnull 113
      // 0f0: instanceof a/sz
      // 0f3: ifeq 126
      // 0f6: goto 104
      // 0f9: ldc2_w -3588652594288204575
      // 0fc: lload 5
      // 0fe: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: athrow
      // 104: aload 3
      // 105: goto 113
      // 108: ldc2_w -3588652594288204575
      // 10b: lload 5
      // 10d: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: athrow
      // 113: checkcast a/sz
      // 116: astore 11
      // 118: ldc2_w -4305119809960847805
      // 11b: lload 5
      // 11d: lcmp
      // 11e: ifge 152
      // 121: aload 9
      // 123: ifnull 132
      // 126: return
      // 127: ldc2_w -3588652594288204575
      // 12a: lload 5
      // 12c: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: athrow
      // 132: aload 0
      // 133: aload 2
      // 134: aload 11
      // 136: invokeinterface a/sz.j ()La/od; 1
      // 13b: aload 3
      // 13c: invokeinterface a/pD.properties ()La/m; 1
      // 141: invokevirtual a/fv.V (La/od;La/m;)La/fv;
      // 144: iload 10
      // 146: invokevirtual a/fv.Z (Z)La/fv;
      // 149: invokevirtual a/AG.A (Ljava/lang/Object;)La/A7;
      // 14c: pop
      // 14d: aload 0
      // 14e: aload 3
      // 14f: putfield a/AG.o La/pD;
      // 152: return
      // try (44 -> 49): 50 java/lang/IllegalArgumentException
      // try (61 -> 70): 71 java/lang/IllegalArgumentException
      // try (63 -> 85): 85 java/lang/IllegalArgumentException
      // try (122 -> 126): 127 java/lang/IllegalArgumentException
      // try (124 -> 132): 133 java/lang/IllegalArgumentException
      // try (143 -> 146): 146 java/lang/IllegalArgumentException
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private static fv W(Object[] var0) {
      long var1 = (Long)var0[0];
      MU var3 = (MU)var0[2];
      var1 = a ^ var1;
      long var10001 = var1 ^ 22470349947671L;
      int var5 = (int)((var1 ^ 22470349947671L) >>> 48);
      int var6 = (int)((var1 ^ 22470349947671L) << 16 >>> 32);
      int var7 = (int)(var10001 << 48 >>> 48);
      String[] var10000 = f<"Å">(-4183561352301478015L, var1);
      ArrayList var9 = new ArrayList(var3.m_().size());
      String[] var8 = var10000;
      Iterator var10 = var3.m_().iterator();

      while (true) {
         if (var10.hasNext()) {
            b5 var11 = (b5)var10.next();
            var9.add(new Q2((float)var11.VP(), var11.Zy()));
            if (var8 == null) {
               continue;
            }
         }

         do {
            if (var1 > 0L) {
               fv var15 = (fv)var0[1];
               List var16 = List.copyOf(var9);
               dK var10002 = var3.bV();
               char var10003 = (char)var5;
               Object[] var10008 = new Object[]{null, null, var3, Integer.valueOf((char)var7)};
               var10008[1] = var6;
               var10008[0] = Integer.valueOf(var10003);
               return var15.N(var16, var10002, t(var10008), var3.properties(), var3.pg());
            }

            b5 var13 = (b5)var0[1];
            var9.add(new Q2((float)var13.VP(), var13.Zy()));
         } while (var8 != null);
      }
   }

   private static List u(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: pop
      // 00c: getstatic a/AG.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: ldc2_w 115988461121092588
      // 015: lload 2
      // 016: invokedynamic Å (JJ)[Ljava/lang/String; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b: aload 0
      // 01c: bipush 0
      // 01d: aaload
      // 01e: checkcast a/C0E
      // 021: sipush 3097
      // 024: ldc2_w 2716224885917364956
      // 027: lload 2
      // 028: lxor
      // 029: invokedynamic h (IJ)Ljava/lang/String; bsm=a/AG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: invokevirtual a/C0E.k (Ljava/lang/String;)La/CJQ;
      // 031: astore 5
      // 033: astore 4
      // 035: aload 5
      // 037: aload 4
      // 039: ifnonnull 04e
      // 03c: ifnull 054
      // 03f: goto 04c
      // 042: ldc2_w 116524575526955854
      // 045: lload 2
      // 046: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: athrow
      // 04c: aload 5
      // 04e: invokevirtual a/CJQ.G ()Z
      // 051: ifne 062
      // 054: invokestatic java/util/List.of ()Ljava/util/List;
      // 057: areturn
      // 058: ldc2_w 116524575526955854
      // 05b: lload 2
      // 05c: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: athrow
      // 062: new java/util/ArrayList
      // 065: dup
      // 066: invokespecial java/util/ArrayList.<init> ()V
      // 069: astore 6
      // 06b: aload 5
      // 06d: invokevirtual a/CJQ.n ()La/CJG;
      // 070: invokevirtual a/CJG.iterator ()Ljava/util/Iterator;
      // 073: astore 7
      // 075: aload 7
      // 077: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 07c: ifeq 16d
      // 07f: aload 7
      // 081: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 086: checkcast a/CJQ
      // 089: astore 8
      // 08b: aload 8
      // 08d: aload 4
      // 08f: ifnonnull 0b9
      // 092: invokevirtual a/CJQ.p ()Z
      // 095: ifne 0b7
      // 098: goto 0a5
      // 09b: ldc2_w 116524575526955854
      // 09e: lload 2
      // 09f: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: athrow
      // 0a5: aload 4
      // 0a7: ifnull 075
      // 0aa: goto 0b7
      // 0ad: ldc2_w 116524575526955854
      // 0b0: lload 2
      // 0b1: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: athrow
      // 0b7: aload 8
      // 0b9: invokevirtual a/CJQ.e ()La/C0E;
      // 0bc: astore 9
      // 0be: aload 9
      // 0c0: lconst_0
      // 0c1: lload 2
      // 0c2: lcmp
      // 0c3: ifgt 0fa
      // 0c6: aload 4
      // 0c8: ifnonnull 0fa
      // 0cb: sipush 2087
      // 0ce: ldc2_w 5475545048928335584
      // 0d1: lload 2
      // 0d2: lxor
      // 0d3: invokedynamic h (IJ)Ljava/lang/String; bsm=a/AG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: invokevirtual a/C0E.M (Ljava/lang/String;)Z
      // 0db: ifeq 168
      // 0de: goto 0eb
      // 0e1: ldc2_w 116524575526955854
      // 0e4: lload 2
      // 0e5: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: athrow
      // 0eb: aload 9
      // 0ed: goto 0fa
      // 0f0: ldc2_w 116524575526955854
      // 0f3: lload 2
      // 0f4: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: athrow
      // 0fa: sipush 8295
      // 0fd: ldc2_w 3434728803016089259
      // 100: lload 2
      // 101: lxor
      // 102: invokedynamic h (IJ)Ljava/lang/String; bsm=a/AG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: invokevirtual a/C0E.M (Ljava/lang/String;)Z
      // 10a: aload 4
      // 10c: ifnonnull 167
      // 10f: ifeq 168
      // 112: goto 11f
      // 115: ldc2_w 116524575526955854
      // 118: lload 2
      // 119: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: athrow
      // 11f: aload 6
      // 121: new a/Q2
      // 124: dup
      // 125: aload 9
      // 127: sipush 2087
      // 12a: ldc2_w 5475545048928335584
      // 12d: lload 2
      // 12e: lxor
      // 12f: invokedynamic h (IJ)Ljava/lang/String; bsm=a/AG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: invokevirtual a/C0E.k (Ljava/lang/String;)La/CJQ;
      // 137: invokevirtual a/CJQ.C ()F
      // 13a: aload 9
      // 13c: sipush 8295
      // 13f: ldc2_w 3434728803016089259
      // 142: lload 2
      // 143: lxor
      // 144: invokedynamic h (IJ)Ljava/lang/String; bsm=a/AG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: invokevirtual a/C0E.k (Ljava/lang/String;)La/CJQ;
      // 14c: invokevirtual a/CJQ.Q ()I
      // 14f: invokestatic a/od.A (I)La/od;
      // 152: invokespecial a/Q2.<init> (FLa/od;)V
      // 155: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 15a: goto 167
      // 15d: ldc2_w 116524575526955854
      // 160: lload 2
      // 161: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: athrow
      // 167: pop
      // 168: aload 4
      // 16a: ifnull 075
      // 16d: lload 2
      // 16e: lconst_1
      // 16f: lcmp
      // 170: ifle 075
      // 173: aload 6
      // 175: areturn
      // try (27 -> 31): 32 java/lang/IllegalArgumentException
      // try (37 -> 41): 41 java/lang/IllegalArgumentException
      // try (60 -> 65): 66 java/lang/IllegalArgumentException
      // try (63 -> 72): 73 java/lang/IllegalArgumentException
      // try (80 -> 94): 95 java/lang/IllegalArgumentException
      // try (87 -> 100): 101 java/lang/IllegalArgumentException
      // try (105 -> 114): 115 java/lang/IllegalArgumentException
      // try (113 -> 141): 142 java/lang/IllegalArgumentException
   }

   private static pD R(Object[] param0) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast a/fv
      // 11: astore 1
      // 12: pop
      // 13: getstatic a/AG.a J
      // 16: lload 2
      // 17: lxor
      // 18: lstore 2
      // 19: ldc2_w -5331118629038584716
      // 1c: lload 2
      // 1d: invokedynamic Å (JJ)[Ljava/lang/String; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: astore 4
      // 24: aload 1
      // 25: aload 4
      // 27: ifnonnull 51
      // 2a: invokevirtual a/fv.ph ()La/m;
      // 2d: getstatic a/m.Q La/m;
      // 30: invokevirtual a/m.equals (Ljava/lang/Object;)Z
      // 33: ifeq 57
      // 36: goto 43
      // 39: ldc2_w -5330600296886723370
      // 3c: lload 2
      // 3d: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: aload 1
      // 44: goto 51
      // 47: ldc2_w -5330600296886723370
      // 4a: lload 2
      // 4b: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: invokevirtual a/fv.Fs ()La/od;
      // 54: goto 66
      // 57: new a/Wi
      // 5a: dup
      // 5b: aload 1
      // 5c: invokevirtual a/fv.ph ()La/m;
      // 5f: aload 1
      // 60: invokevirtual a/fv.Fs ()La/od;
      // 63: invokespecial a/Wi.<init> (La/m;La/od;)V
      // 66: areturn
      // try (21 -> 28): 29 java/lang/IllegalArgumentException
      // try (24 -> 34): 35 java/lang/IllegalArgumentException
   }

   private static pD T(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Could not find destination nodes for stat id {Do}:31 from source 28_tail
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.setEdges(FlattenStatementsHelper.java:563)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.buildDirectGraph(FlattenStatementsHelper.java:50)
      //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SFormsConstructor.splitVariables(SFormsConstructor.java:74)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:54)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:43)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:317)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast a/fv
      // 07: astore 3
      // 08: dup
      // 09: bipush 0
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 1
      // 12: pop
      // 13: getstatic a/AG.a J
      // 16: lload 1
      // 17: lxor
      // 18: lstore 1
      // 19: ldc2_w 5467749026063577489
      // 1c: lload 1
      // 1d: invokedynamic Å (JJ)[Ljava/lang/String; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: aload 3
      // 23: invokevirtual a/fv.Wx ()Ljava/util/List;
      // 26: astore 5
      // 28: aload 5
      // 2a: invokeinterface java/util/List.size ()I 1
      // 2f: anewarray 47
      // 32: astore 6
      // 34: aload 5
      // 36: invokeinterface java/util/List.size ()I 1
      // 3b: newarray 6
      // 3d: astore 7
      // 3f: bipush 0
      // 40: istore 8
      // 42: astore 4
      // 44: iload 8
      // 46: aload 5
      // 48: invokeinterface java/util/List.size ()I 1
      // 4d: if_icmpge 7a
      // 50: aload 5
      // 52: iload 8
      // 54: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 59: checkcast a/Q2
      // 5c: astore 9
      // 5e: aload 4
      // 60: aload 6
      // 62: iload 8
      // 64: aload 9
      // 66: invokevirtual a/Q2.Kj ()La/od;
      // 69: aastore
      // 6a: aload 7
      // 6c: iload 8
      // 6e: aload 9
      // 70: invokevirtual a/Q2.T2 ()F
      // 73: fastore
      // 74: iinc 8 1
      // 77: ifnull 44
      // 7a: aload 3
      // 7b: lload 1
      // 7c: lconst_0
      // 7d: lcmp
      // 7e: ifle 59
      // 81: invokevirtual a/fv.Bw ()La/Gz;
      // 84: astore 8
      // 86: aload 8
      // 88: ifnonnull ab
      // 8b: aload 3
      // 8c: invokevirtual a/fv.iF ()La/dK;
      // 8f: aload 3
      // 90: invokevirtual a/fv.o0 ()F
      // 93: f2d
      // 94: invokestatic java/lang/Math.toRadians (D)D
      // 97: aload 6
      // 99: aload 7
      // 9b: invokestatic a/Ea.B (La/dK;D[La/od;[F)La/MU;
      // 9e: goto bb
      // a1: ldc2_w 5467563852370043187
      // a4: lload 1
      // a5: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/AG.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: athrow
      // ab: aload 3
      // ac: invokevirtual a/fv.iF ()La/dK;
      // af: aload 6
      // b1: aload 7
      // b3: aload 8
      // b5: invokestatic a/Ea.j (La/dK;[La/od;[FLa/Gz;)La/pD;
      // b8: checkcast a/MU
      // bb: astore 9
      // bd: aload 3
      // be: invokevirtual a/fv.pC ()La/m;
      // c1: astore 10
      // c3: new a/MU
      // c6: dup
      // c7: new a/m
      // ca: dup
      // cb: aload 10
      // cd: invokevirtual a/m.fJ ()Z
      // d0: aload 3
      // d1: invokevirtual a/fv.o8 ()F
      // d4: f2d
      // d5: aload 10
      // d7: invokevirtual a/m.Ci ()La/KO;
      // da: invokespecial a/m.<init> (ZDLa/KO;)V
      // dd: aload 9
      // df: invokevirtual a/MU.bV ()La/dK;
      // e2: aload 9
      // e4: invokevirtual a/MU.m_ ()Ljava/util/List;
      // e7: aload 9
      // e9: invokevirtual a/MU.pg ()La/Gz;
      // ec: invokespecial a/MU.<init> (La/m;La/dK;Ljava/util/List;La/Gz;)V
      // ef: areturn
      // try (63 -> 75): 75 java/lang/IllegalArgumentException
   }

   private static float t(Object[] var0) {
      int var1 = (Integer)var0[0];
      int var2 = (Integer)var0[1];
      int var4 = (Integer)var0[3];
      long var5 = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ a;
      Gz var7 = ((MU)var0[2]).pg().m();
      double var8 = Math.toDegrees(Math.atan2(var7.P(), var7.p()));
      return Math.floorMod((int)Math.round(var8), c<"b">(12324, 5452224184442218684L ^ var5));
   }

   private AG V(Object[] var1) {
      return this;
   }

   @Generated
   public boolean m() {
      return this.P;
   }

   @Generated
   public boolean c() {
      return this.t;
   }

   public static void Q(int[] var0) {
      w = var0;
   }

   public static int[] b() {
      return w;
   }

   static {
      long var20 = a ^ 105830422218418L;
      a();
      f<"Å">(null, -7185682684329971833L, var20);
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[22];
      int var16 = 0;
      String var15 = "ø\u009aÀ¥h4í\r\u001a§C.íf\u0085ÑÌ\u001b<\t¢²M\u0013µz5!\nÃÝ¶ &Àùc\fWþl»¾¤\u009c\u0089£©XØôB\u001e\u0084Ý¨ \u000bn ~È\u0091îv gK¡*ìW\u001böuê¯©\u00ad³\u0093¢Þ)\u0082¸]\r.k\u009f3\u009a\u0097\u0083Ñ Õ\u0010jg¼u\u000e\tB\u0003\u0082ò¡î\u00adAµG ¤¡LN±@{s\u007fúz+©ú((\u0098ÆYtÿrbõq\u0082òí¥?âÆ\u0010\u008da\u001c.\u009fr\u009aÇ\u0086\u001a:V¨|<½\u0010r\u0084$=\u0002eZ.us4£\u0099\"Ê¼\u0010ø_²þ±¦\u000fÈ&¡Jië\u0089_Ð\u0018Í\u008bïù\u000fF\u0088\u009f©\u0007jæ+\u001di\u0018xïq¤4k\u0011\u0015\u0010³\u007fâ\u0000XÂ\u0080õ{\u0087P\u008e\u009ax\u0005y\u0018\u0081M!;ÏüÕ\u0005\u0014XýÕ\u000eè#íÞhjüI\u0007\b; s®¶3î\u009dï}ß\u0019%Ç:>únõ9\u009fL\u0019ÎDÑOÍêH\u009dúTu \u001eÇù¶iQá(\u009f\u001cxPR\u00adE\u0083¢#1c¢óå\u0082!\u0014\u0095\u0082÷\u0013úÆ\u0010\u0082éå\u0000[\u0001Gþ\u001d^($Ù<þ\u009b\u0018;ârÞ=:KÖ\u0093Ï¥IÜy\u001bâê¢V\u0088K\u0018OÚ\u0010p\u0082÷ðC©Mýd»ÿ³©ÑlÆ\u0018ôÜ[ya\u0080\twá&=|~}\u0000ÒÁð\u0017üøêhX ì0=4@C«Äõ\u001ceöÁf\u00adaW¾\u0089}8Ñ\u0012g\u0015\u0013n¬o\u009c\u0097? \u000b¥âwÙXÆÅQNÖÄ\u0005º\f\u000bÂ\u0092Ä¢D¦}æ\u0002ß^<j`\u0083c\u0010dJã\nOK\u0015\u0091/oéÊ5°ó\u0097";
      int var17 = "ø\u009aÀ¥h4í\r\u001a§C.íf\u0085ÑÌ\u001b<\t¢²M\u0013µz5!\nÃÝ¶ &Àùc\fWþl»¾¤\u009c\u0089£©XØôB\u001e\u0084Ý¨ \u000bn ~È\u0091îv gK¡*ìW\u001böuê¯©\u00ad³\u0093¢Þ)\u0082¸]\r.k\u009f3\u009a\u0097\u0083Ñ Õ\u0010jg¼u\u000e\tB\u0003\u0082ò¡î\u00adAµG ¤¡LN±@{s\u007fúz+©ú((\u0098ÆYtÿrbõq\u0082òí¥?âÆ\u0010\u008da\u001c.\u009fr\u009aÇ\u0086\u001a:V¨|<½\u0010r\u0084$=\u0002eZ.us4£\u0099\"Ê¼\u0010ø_²þ±¦\u000fÈ&¡Jië\u0089_Ð\u0018Í\u008bïù\u000fF\u0088\u009f©\u0007jæ+\u001di\u0018xïq¤4k\u0011\u0015\u0010³\u007fâ\u0000XÂ\u0080õ{\u0087P\u008e\u009ax\u0005y\u0018\u0081M!;ÏüÕ\u0005\u0014XýÕ\u000eè#íÞhjüI\u0007\b; s®¶3î\u009dï}ß\u0019%Ç:>únõ9\u009fL\u0019ÎDÑOÍêH\u009dúTu \u001eÇù¶iQá(\u009f\u001cxPR\u00adE\u0083¢#1c¢óå\u0082!\u0014\u0095\u0082÷\u0013úÆ\u0010\u0082éå\u0000[\u0001Gþ\u001d^($Ù<þ\u009b\u0018;ârÞ=:KÖ\u0093Ï¥IÜy\u001bâê¢V\u0088K\u0018OÚ\u0010p\u0082÷ðC©Mýd»ÿ³©ÑlÆ\u0018ôÜ[ya\u0080\twá&=|~}\u0000ÒÁð\u0017üøêhX ì0=4@C«Äõ\u001ceöÁf\u00adaW¾\u0089}8Ñ\u0012g\u0015\u0013n¬o\u009c\u0097? \u000b¥âwÙXÆÅQNÖÄ\u0005º\f\u000bÂ\u0092Ä¢D¦}æ\u0002ß^<j`\u0083c\u0010dJã\nOK\u0015\u0091/oéÊ5°ó\u0097"
         .length();
      char var14 = ' ';
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var15.substring(++var24, var24 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = b(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var36;
                  if ((var24 += var14) >= var17) {
                     d = var18;
                     e = new ConcurrentHashMap();
                     i = b<"h">(29066, 1267376109984469648L ^ var20);
                     x = b<"h">(20279, 8952743612454956070L ^ var20);
                     K = b<"h">(28275, 4522954049195003233L ^ var20);
                     H = b<"h">(1174, 4832208264102651789L ^ var20);
                     J = b<"h">(27528, 7595155722411952285L ^ var20);
                     T = b<"h">(23722, 2161617886419976119L ^ var20);
                     A = b<"h">(4782, 3292834567142748598L ^ var20);
                     N = b<"h">(29806, 1245740164390115198L ^ var20);
                     V = b<"h">(4588, 5447822047751647980L ^ var20);
                     n = b<"h">(17943, 586781462001607937L ^ var20);
                     C = b<"h">(10766, 2042156122837977370L ^ var20);
                     q = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[14];
                     int var3 = 0;
                     String var4 = "ö/\u0091B¯\u0011X¨óZ\u00adËJ\fw¨¨Ë\u009a\r|÷Q÷Z\u0085\u0005²ÿ\u009f\u0094\u0012\u0096¤\u008d\u0005À|\u0092\u001b$®y|\u001e9\u0003\u009c¿\u008aîZh±\u0012\"ü\tÍ\u001aS*=Ç\nFbRT\u0091³ÒêQ\u0086\u007fÃPý\u0018\u0099\u001c]©WZlñ\r\u0012\bÅ\u00177öÙ";
                     int var5 = "ö/\u0091B¯\u0011X¨óZ\u00adËJ\fw¨¨Ë\u009a\r|÷Q÷Z\u0085\u0005²ÿ\u009f\u0094\u0012\u0096¤\u008d\u0005À|\u0092\u001b$®y|\u001e9\u0003\u009c¿\u008aîZh±\u0012\"ü\tÍ\u001aS*=Ç\nFbRT\u0091³ÒêQ\u0086\u007fÃPý\u0018\u0099\u001c]©WZlñ\r\u0012\bÅ\u00177öÙ"
                        .length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var40 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var43 = -1;

                        while (true) {
                           long var8 = var40;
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
                           long var45 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var43) {
                              case 0:
                                 var28[var10001] = var45;
                                 if (var2 >= var5) {
                                    k = var6;
                                    p = new ConcurrentHashMap();
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "ç4yEi\u007f º Æ{ZßÌë±";
                                 var5 = "ç4yEi\u007f º Æ{ZßÌë±".length();
                                 var2 = 0;
                           }

                           byte var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var40 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var43 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var24);
                  break;
               default:
                  var18[var16++] = var36;
                  if ((var24 += var14) < var17) {
                     var14 = var15.charAt(var24);
                     continue label54;
                  }

                  var15 = "µÎ«hÁu+¢\u0018-ûº9w}\u0084º\u0080\u001a4\u0099\u0098å\u009d\u0095UV\u0094_úØ\r\u0018ÌÄ\u0086\u0002¯¸Ë<!'¼ó}\u001f÷\fÂ(xLÇÛe.";
                  var17 = "µÎ«hÁu+¢\u0018-ûº9w}\u0084º\u0080\u001a4\u0099\u0098å\u009d\u0095UV\u0094_úØ\r\u0018ÌÄ\u0086\u0002¯¸Ë<!'¼ó}\u001f÷\fÂ(xLÇÛe."
                     .length();
                  var14 = ' ';
                  var24 = -1;
            }

            var25 = var15.substring(++var24, var24 + var14);
            var10001 = 0;
         }
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 16208;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = e.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])j.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            j.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/AG", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = d[var5].getBytes("ISO-8859-1");
      String var13 = b(((Cipher)var4[0]).doFinal(var9));
      var10000 = e.putIfAbsent(var10, var13);
      if (var10000 == null) {
         var10000 = var13;
      }

      return (String)var10000;
   }

   private static String b(int var0, long var1, String var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("b", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/AG" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 1155;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = p.get(var14);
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
      long var5 = k[var3];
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
      Object[] var9 = (Object[])q.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            q.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/AG", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = p.putIfAbsent(var14, var17);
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

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = c(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/AG" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (z[var4] != null) {
         return var4;
      }

      Object var5 = s[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 14;
         case 1 -> 34;
         case 2 -> 18;
         case 3 -> 39;
         case 4 -> 58;
         case 5 -> 15;
         case 6 -> 60;
         case 7 -> 12;
         case 8 -> 19;
         case 9 -> 8;
         case 10 -> 44;
         case 11 -> 46;
         case 12 -> 7;
         case 13 -> 45;
         case 14 -> 24;
         case 15 -> 35;
         case 16 -> 40;
         case 17 -> 32;
         case 18 -> 28;
         case 19 -> 6;
         case 20 -> 27;
         case 21 -> 49;
         case 22 -> 16;
         case 23 -> 43;
         case 24 -> 4;
         case 25 -> 47;
         case 26 -> 21;
         case 27 -> 62;
         case 28 -> 1;
         case 29 -> 48;
         case 30 -> 23;
         case 31 -> 31;
         case 32 -> 10;
         case 33 -> 26;
         case 34 -> 3;
         case 35 -> 56;
         case 36 -> 54;
         case 37 -> 50;
         case 38 -> 33;
         case 39 -> 0;
         case 40 -> 41;
         case 41 -> 42;
         case 42 -> 36;
         case 43 -> 13;
         case 44 -> 51;
         case 45 -> 38;
         case 46 -> 17;
         case 47 -> 52;
         case 48 -> 57;
         case 49 -> 29;
         case 50 -> 25;
         case 51 -> 2;
         case 52 -> 63;
         case 53 -> 59;
         case 54 -> 22;
         case 55 -> 37;
         case 56 -> 30;
         case 57 -> 5;
         case 58 -> 61;
         case 59 -> 53;
         case 60 -> 11;
         case 61 -> 55;
         case 62 -> 20;
         default -> 9;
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

      z[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      s[0] = "f\u0001q:";
      s[1] = "a \fC+\u000f\u0014\u0000\u0007L:@i\u0018\u0014K3\t\u0001";
      s[2] = "Mm*\u0018";
      s[3] = "\u0006x=<U\u0012\rw,s2\u0012\u0000|,<\u0017?\u001e~>0\u001e\u0010\u0018\\3>\u001e\u000e\u0018p$3";
      s[4] = "$#N\u001a";
      s[5] = boolean.class;
      z[5] = "java/lang/Boolean";
      s[6] = void.class;
      z[6] = "java/lang/Void";
      s[7] = "_04n\tX*\u0010?a\u0018\u0017W\b,f\u0011^?";
      s[8] = "1/";
      s[9] = "\u001d(?\u0005;}\u0016'.JZs\u001d,*\u0010";
      s[10] = "A\u0007\u0002\u001dDr\u0001\b_\u0016yozV\u0015\u000b\u0004j\u001cTQ\u0015\u0006\u0017F]\u0005_\u0018j\u0016\nW\u0007y";
      s[11] = "3\u0015dP)*f\u0002bID)\nQ|\u0003#\u007ft\tzC:@0\n-T{>h\fmMD";
      s[12] = "jpDa\u001cRs{J[\u0016l<4A P\u001c}yFdm";
      s[13] = "\u0012y0/LgGn66!T+:73[a\u0014c4tX\r\u00177#t@pG`q,!";
      s[14] = "\u001e\u001fEa\u0000|^\u0010\u0018j=y%NRw@dCL\u0016iB\u0019";
      s[15] = "QI4L`fHB:v|X\u0007\r1\r,(F@6I\u0011d\nXi\u0017l4]\n1v";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = s[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(z[var4], false, AG.class.getClassLoader());
            s[var4] = var5;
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
      Object var5 = s[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = z[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            s[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  s[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(683520169650639L, 0L);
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
      Object var5 = s[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = z[var4];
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
            s[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(683520169650639L, 0L);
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
                  s[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(683520169650639L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 211 && var8 != 214 && var8 != 'J' && var8 != 207) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)s[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 232) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 197) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)s[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 211) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 214) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'J') {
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

   private static CallSite f(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/AG" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
