package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.SwitchBootstraps;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class CNw {
   public static final int o;
   public static final int x;
   public static final int Z;
   public static final int T;
   private static final int s;
   private static final int c;
   private pD S;
   private boolean A;
   private Pu e;
   private ac z;
   private boolean V;
   private double t;
   private KO w;
   private @Nullable dK f;
   private final by Y;
   private int d;
   private double[] g;
   private double[] a;
   private static String[] X;
   private static final long b = odd.JR(MethodHandles.lookup().lookupClass());
   private static final long[] h;
   private static final ConcurrentMap i;
   private static final Map j = new HashMap(13);
   private static final Object[] k = new Object[78];
   private static final String[] l = new String[78];

   public CNw(pD var1) {
      long var2 = b ^ 28512104905550L;
      long var4 = var2 ^ 3676818717429L;
      super();
      this.Y = new by();
      this.g = new double[a<"g">(31580, 3761326343196205271L ^ var2)];
      this.a = new double[0];
      b<"Ã">(this, new Object[]{Objects.requireNonNull(var1, null), var4}, -1665603555559399618L, var2);
   }

   public void D(pD param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CNw.b J
      // 03: ldc2_w 12474348648690
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 19714026109257
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: aload 1
      // 12: aconst_null
      // 13: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 16: pop
      // 17: aload 1
      // 18: aload 0
      // 19: getfield a/CNw.S La/pD;
      // 1c: if_acmpne 33
      // 1f: aload 0
      // 20: getfield a/CNw.A Z
      // 23: ifeq 5f
      // 26: goto 33
      // 29: ldc2_w 3123900618305503266
      // 2c: lload 2
      // 2d: invokedynamic å (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CNw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: aload 0
      // 34: aload 1
      // 35: lload 4
      // 37: bipush 2
      // 38: anewarray 4
      // 3b: dup_x2
      // 3c: dup_x2
      // 3d: pop
      // 3e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 41: bipush 1
      // 42: swap
      // 43: aastore
      // 44: dup_x1
      // 45: swap
      // 46: bipush 0
      // 47: swap
      // 48: aastore
      // 49: ldc2_w 3125081228965698690
      // 4c: lload 2
      // 4d: invokedynamic Ã (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CNw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: goto 5f
      // 55: ldc2_w 3123900618305503266
      // 58: lload 2
      // 59: invokedynamic å (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CNw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: return
      // try (10 -> 21): 22 java/lang/MatchException
      // try (18 -> 46): 47 java/lang/MatchException
   }

   public void y(CNw var1) {
      long var2 = b ^ 47050191352657L;
      long var4 = var2 ^ 109691230319852L;

      try {
         if (var1 == this) {
            return;
         }
      } catch (MatchException var7) {
         throw b<"å">(var7, -6847315737735427199L, var2);
      }

      try {
         this.S = var1.S;
         this.A = var1.A;
         this.e = var1.e;
         this.z = var1.z;
         this.V = var1.V;
         this.t = var1.t;
         this.w = var1.w;
         this.f = var1.f;
         b<"Ã">(this.Y, var1.Y, -6846828992536549257L, var2);
         this.d = var1.d;
         int var10002 = this.d;
         Object[] var10005 = new Object[]{null, null, b<"Ã">(var1, -6852443770727203782L, var2)};
         var10005[1] = var10002;
         var10005[0] = var4;
         b<"Ã">(this, var10005, -6847605252156993149L, var2);
         System.arraycopy(var1.g, 0, this.g, 0, this.d * 4);
         if (this.z == b<"ë">(-6853291808545369924L, var2)) {
            System.arraycopy(var1.a, 0, this.a, 0, this.d);
         }
      } catch (MatchException var6) {
         throw b<"å">(var6, -6847315737735427199L, var2);
      }
   }

   public boolean e(CNw param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CNw.b J
      // 003: ldc2_w 56227277698939
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 122977351741696
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: aload 0
      // 012: getfield a/CNw.e La/Pu;
      // 015: aload 1
      // 016: getfield a/CNw.e La/Pu;
      // 019: if_acmpne 07c
      // 01c: aload 0
      // 01d: getfield a/CNw.z La/ac;
      // 020: aload 1
      // 021: getfield a/CNw.z La/ac;
      // 024: if_acmpne 07c
      // 027: goto 034
      // 02a: ldc2_w 7265268772729933739
      // 02d: lload 2
      // 02e: invokedynamic å (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CNw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: athrow
      // 034: aload 0
      // 035: getfield a/CNw.d I
      // 038: aload 1
      // 039: getfield a/CNw.d I
      // 03c: if_icmpne 07c
      // 03f: goto 04c
      // 042: ldc2_w 7265268772729933739
      // 045: lload 2
      // 046: invokedynamic å (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CNw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: athrow
      // 04c: aload 0
      // 04d: getfield a/CNw.w La/KO;
      // 050: aload 1
      // 051: getfield a/CNw.w La/KO;
      // 054: if_acmpne 07c
      // 057: goto 064
      // 05a: ldc2_w 7265268772729933739
      // 05d: lload 2
      // 05e: invokedynamic å (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CNw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: athrow
      // 064: aload 0
      // 065: getfield a/CNw.V Z
      // 068: aload 1
      // 069: getfield a/CNw.V Z
      // 06c: if_icmpeq 088
      // 06f: goto 07c
      // 072: ldc2_w 7265268772729933739
      // 075: lload 2
      // 076: invokedynamic å (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CNw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: athrow
      // 07c: bipush 0
      // 07d: ireturn
      // 07e: ldc2_w 7265268772729933739
      // 081: lload 2
      // 082: invokedynamic å (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CNw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: athrow
      // 088: aload 0
      // 089: getfield a/CNw.z La/ac;
      // 08c: ldc2_w 7263794379617719446
      // 08f: lload 2
      // 090: invokedynamic ë (JJ)La/ac; bsm=a/CNw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: if_acmpne 0dd
      // 098: aload 0
      // 099: getfield a/CNw.f La/dK;
      // 09c: aload 1
      // 09d: getfield a/CNw.f La/dK;
      // 0a0: if_acmpne 0d1
      // 0a3: goto 0b0
      // 0a6: ldc2_w 7265268772729933739
      // 0a9: lload 2
      // 0aa: invokedynamic å (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CNw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: athrow
      // 0b0: aload 0
      // 0b1: getfield a/CNw.Y La/by;
      // 0b4: aload 1
      // 0b5: getfield a/CNw.Y La/by;
      // 0b8: ldc2_w 7265929750140537745
      // 0bb: lload 2
      // 0bc: invokedynamic Ã (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/CNw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: ifne 0dd
      // 0c4: goto 0d1
      // 0c7: ldc2_w 7265268772729933739
      // 0ca: lload 2
      // 0cb: invokedynamic å (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CNw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: athrow
      // 0d1: bipush 0
      // 0d2: ireturn
      // 0d3: ldc2_w 7265268772729933739
      // 0d6: lload 2
      // 0d7: invokedynamic å (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CNw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: athrow
      // 0dd: aload 0
      // 0de: getfield a/CNw.e La/Pu;
      // 0e1: ldc2_w 7265202533070156443
      // 0e4: lload 2
      // 0e5: invokedynamic ë (JJ)La/Pu; bsm=a/CNw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: if_acmpne 127
      // 0ed: aload 0
      // 0ee: getfield a/CNw.S La/pD;
      // 0f1: aload 1
      // 0f2: getfield a/CNw.S La/pD;
      // 0f5: lload 4
      // 0f7: bipush 3
      // 0f8: anewarray 4
      // 0fb: dup_x2
      // 0fc: dup_x2
      // 0fd: pop
      // 0fe: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 101: bipush 2
      // 102: swap
      // 103: aastore
      // 104: dup_x1
      // 105: swap
      // 106: bipush 1
      // 107: swap
      // 108: aastore
      // 109: dup_x1
      // 10a: swap
      // 10b: bipush 0
      // 10c: swap
      // 10d: aastore
      // 10e: ldc2_w 7264399362200954494
      // 111: lload 2
      // 112: invokedynamic å (Ljava/lang/Object;JJ)Z bsm=a/CNw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: ifeq 135
      // 11a: goto 127
      // 11d: ldc2_w 7265268772729933739
      // 120: lload 2
      // 121: invokedynamic å (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CNw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: athrow
      // 127: bipush 1
      // 128: goto 136
      // 12b: ldc2_w 7265268772729933739
      // 12e: lload 2
      // 12f: invokedynamic å (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CNw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: athrow
      // 135: bipush 0
      // 136: ireturn
      // try (10 -> 20): 21 java/lang/MatchException
      // try (15 -> 30): 31 java/lang/MatchException
      // try (25 -> 40): 41 java/lang/MatchException
      // try (35 -> 50): 51 java/lang/MatchException
      // try (45 -> 57): 57 java/lang/MatchException
      // try (61 -> 72): 73 java/lang/MatchException
      // try (67 -> 85): 86 java/lang/MatchException
      // try (77 -> 92): 92 java/lang/MatchException
      // try (96 -> 130): 131 java/lang/MatchException
      // try (102 -> 137): 137 java/lang/MatchException
   }

   public pD O() {
      return this.S;
   }

   public Pu Q() {
      return this.e;
   }

   public ac x() {
      return this.z;
   }

   public boolean e() {
      return this.V;
   }

   public double I() {
      return this.t;
   }

   public KO Q() {
      return this.w;
   }

   public int y() {
      return this.d;
   }

   public int N() {
      long var1 = b ^ 99267203215625L;

      try {
         if (this.z == b<"ë">(2502954571213345508L, var1)) {
            return this.d;
         }
      } catch (MatchException var3) {
         throw b<"å">(var3, 2495278003672910297L, var1);
      }

      return 0;
   }

   public double T(int var1) {
      long var2 = b ^ 112925613565458L;
      double[] var10000 = this.g;
      Object[] var10005 = new Object[]{null, 0};
      var10005[0] = var1;
      return var10000[b<"Ã">(this, var10005, -5351416963962269333L, var2)];
   }

   public double K(int var1) {
      long var2 = b ^ 65314913589078L;
      double[] var10000 = this.g;
      Object[] var10005 = new Object[]{null, 1};
      var10005[0] = var1;
      return var10000[b<"Ã">(this, var10005, -8863172800535617489L, var2)];
   }

   public double m(int var1) {
      long var2 = b ^ 97671137097955L;
      double[] var10000 = this.g;
      Object[] var10005 = new Object[]{null, 2};
      var10005[0] = var1;
      return var10000[b<"Ã">(this, var10005, -1492154928574181478L, var2)];
   }

   public double F(int var1) {
      long var2 = b ^ 50435301861309L;
      double[] var10000 = this.g;
      Object[] var10005 = new Object[]{null, 3};
      var10005[0] = var1;
      return var10000[b<"Ã">(this, var10005, -858857163860029244L, var2)];
   }

   public double R(int var1) {
      long var2 = b ^ 34891683078175L;
      return b<"Ã">(this, var1, -5498128610223200579L, var2) * this.t;
   }

   public double P(int var1) {
      long var2 = b ^ 140467399442224L;
      long var4 = var2 ^ 65160555013803L;
      b<"Ã">(this, new Object[]{var4}, -6008268399961663690L, var2);
      return this.a[Objects.checkIndex(var1, this.d)];
   }

   public dK g() {
      long var1 = b ^ 102521862657945L;
      long var3 = var1 ^ 28297291009538L;
      b<"Ã">(this, new Object[]{var3}, 303840443770224543L, var1);
      return this.f;
   }

   public CNk H() {
      long var1 = b ^ 25438843668646L;
      long var3 = var1 ^ 91949678956861L;
      b<"Ã">(this, new Object[]{var3}, 1947876498331082912L, var1);
      return this.Y;
   }

   public void i(double var1) {
      long var3 = b ^ 106206478777074L;
      this.t = b<"å">(null, var1, 2980493536208606131L, var3);
      this.A = (boolean)a<"g">(29283, 7379710951303129180L ^ var3);
   }

   public void y(int var1, double var2, double var4, double var6, double var8) {
      long var10 = b ^ 35270532813472L;
      Object[] var10004 = new Object[]{null, 0};
      var10004[0] = var1;
      int var12 = b<"Ã">(this, var10004, -4536896965471443495L, var10);
      this.g[var12] = b<"å">(null, var2, -4535521093981881375L, var10);
      this.g[var12 + 1] = b<"å">(null, var4, -4535521093981881375L, var10);
      this.g[var12 + 2] = b<"å">(null, var6, -4535521093981881375L, var10);
      this.g[var12 + 3] = b<"å">(null, var8, -4535521093981881375L, var10);
      this.A = (boolean)a<"g">(29283, 7379781921613496334L ^ var10);
   }

   public void x(int var1, double var2) {
      long var4 = b ^ 32913848693915L;
      long var6 = var4 ^ 98325098163456L;
      b<"Ã">(this, new Object[]{var6}, -1786462752544072547L, var4);
      this.a[Objects.checkIndex(var1, this.d)] = b<"å">(null, var2, -1786334334127628838L, var4);
      this.A = (boolean)a<"g">(29283, 7379848883016918581L ^ var4);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private void H(Object[] var1) {
      long var3 = (Long)var1[1];
      pD var2 = (pD)var1[0];
      var3 = b ^ var3;
      long var5 = var3 ^ 101631743384384L;
      m var7 = b<"Ã">(var2, 4734356334476480799L, var3);
      this.V = b<"Ã">(var7, 4732138224850404327L, var3);
      this.t = b<"Ã">(var7, 4735114539957633991L, var3);
      this.w = b<"Ã">(var7, 4734873714162726681L, var3);
      pD var8 = var2;
      int var9 = 0;

      label68:
      while (true) {
         switch (SwitchBootstraps.typeSwitch<"typeSwitch",N,ny,CPb,DT,RO,C3>(var8, var9)) {
            case 0:
               N var10 = (N)var8;
               b<"Ã">(this, new Object[]{var5, b<"ë">(4731880680944823503L, var3), var10}, 4735393132654009602L, var3);
               if (-4447084722618819801L < var3) {
                  break label68;
               }
            case 1:
               ny var11 = (ny)var8;
               b<"Ã">(this, new Object[]{var5, b<"ë">(4735464121111796082L, var3), b<"Ã">(var11, 4733875985134357356L, var3)}, 4735393132654009602L, var3);
               if (0L <= var3) {
                  break label68;
               }
            case 2:
               CPb var12 = (CPb)var8;
               b<"Ã">(this, new Object[]{var5, b<"ë">(4734506965379979260L, var3), b<"Ã">(var12, 4731591892138631187L, var3)}, 4735393132654009602L, var3);
               if (var3 >= 1L) {
                  break label68;
               }
            case 3:
            case 4:
            case 5:
               label73: {
                  pD var10000;
                  label58: {
                     try {
                        var10000 = var8;
                        if (var3 <= 0L) {
                           break label58;
                        }

                        if (var8 instanceof DT) {
                           break label73;
                        }
                     } catch (MatchException var17) {
                        throw b<"å">(var17, 4734441279771011788L, var3);
                     }

                     try {
                        var10000 = var8;
                     } catch (MatchException var14) {
                        throw b<"å">(var14, 4734441279771011788L, var3);
                     }
                  }

                  label52: {
                     try {
                        if (var3 < 0L) {
                           break label52;
                        }

                        if (var10000 instanceof RO) {
                           break label73;
                        }
                     } catch (MatchException var16) {
                        throw b<"å">(var16, 4734441279771011788L, var3);
                     }

                     try {
                        var10000 = var8;
                     } catch (MatchException var13) {
                        throw b<"å">(var13, 4734441279771011788L, var3);
                     }
                  }

                  label46: {
                     try {
                        var19 = var10000 instanceof C3;
                        if (0L >= var3) {
                           break label46;
                        }

                        if (var19 != 0) {
                           break label73;
                        }
                     } catch (MatchException var15) {
                        throw b<"å">(var15, 4734441279771011788L, var3);
                     }

                     var19 = a<"g">(14052, 8439538335045616702L ^ var3);
                  }

                  var9 = var19;
                  if (var3 >= 1L) {
                     break;
                  }
               }

               b<"Ã">(this, new Object[]{var5, b<"ë">(4734506965379979260L, var3), b<"ë">(4732008448730801533L, var3)}, 4735393132654009602L, var3);
               break label68;
            default:
               throw new MatchException(null, null);
         }
      }

      this.S = var2;
      this.A = (boolean)a<"g">(9625, 1713905494835009351L ^ var3);
   }

   private void v(Object[] var1) {
      N var2 = (N)var1[2];
      long var4 = (Long)var1[0];
      var4 = b ^ var4;
      long var6 = var4 ^ 17391770492230L;
      long var8 = var4 ^ 80551613444026L;
      this.e = (Pu)var1[1];
      this.f = null;
      N var10 = var2;

      label35: {
         label34: {
            try {
               switch (var10) {
                  case sz var30:
                     break;
                  case Bc var31:
                     break label34;
                  case MU var32:
                     break label35;
                  default:
                     throw new MatchException(null, null);
               }
            } catch (MatchException var18) {
               throw b<"å">(var18, -8551457666444385749L, var4);
            }

            sz var12 = (sz)var10;
            this.z = b<"ë">(-8553301726781277116L, var4);
            this.d = a<"g">(29283, 7379753005641762901L ^ var4);
            long var27;
            int var10000 = (var27 = 0L - var4) == 0L ? 0 : (var27 < 0L ? -1 : 1);
            Object[] var10006 = new Object[]{null, b<"Ã">(var12, -8552717672712494587L, var4), var8};
            var10006[0] = 0;
            b<"Ã">(this, var10006, -8550238551473667774L, var4);
            if (var10000 <= 0) {
               return;
            }
         }

         Bc var13 = (Bc)var10;
         this.z = b<"ë">(-8552105829095171049L, var4);
         this.d = a<"g">(12031, 1448707562829141192L ^ var4);
         long var28;
         int var20 = (var28 = 0L - var4) == 0L ? 0 : (var28 < 0L ? -1 : 1);
         Object[] var22 = new Object[]{null, null, 0};
         var22[1] = 4;
         var22[0] = var6;
         b<"Ã">(this, var22, -8551764635478820823L, var4);
         var22 = new Object[]{null, b<"Ã">(var13, -8550205107631647687L, var4), var8};
         var22[0] = 0;
         b<"Ã">(this, var22, -8550238551473667774L, var4);
         var22 = new Object[]{null, b<"Ã">(var13, -8550554669672264334L, var4), var8};
         var22[0] = 1;
         b<"Ã">(this, var22, -8550238551473667774L, var4);
         var22 = new Object[]{null, b<"Ã">(var13, -8550331749264882919L, var4), var8};
         var22[0] = 2;
         b<"Ã">(this, var22, -8550238551473667774L, var4);
         var22 = new Object[]{null, b<"Ã">(var13, -8552829738969207638L, var4), var8};
         var22[0] = 3;
         b<"Ã">(this, var22, -8550238551473667774L, var4);
         if (var20 < 0) {
            return;
         }
      }

      MU var14 = (MU)var10;
      List var15 = b<"Ã">(var14, -8551228799392868409L, var4);
      this.z = b<"ë">(-8552798057466218218L, var4);
      this.d = var15.size();
      this.f = b<"Ã">(var14, -8552982314249525105L, var4);
      b<"Ã">(this.Y, b<"Ã">(var14, -8552609565256329639L, var4), -8552525631278454648L, var4);
      int var10002 = this.d;
      Object[] var10005 = new Object[]{null, null, this.d};
      var10005[1] = var10002;
      var10005[0] = var6;
      b<"Ã">(this, var10005, -8551764635478820823L, var4);
      int var16 = 0;

      while (var16 < this.d) {
         b5 var17 = (b5)var15.get(var16);
         this.a[var16] = b<"Ã">(var17, -8551650111758312151L, var4);
         Object[] var10007 = new Object[]{null, b<"Ã">(var17, -8550447207104366620L, var4), var8};
         var10007[0] = var16;
         b<"Ã">(this, var10007, -8550238551473667774L, var4);
         long var29;
         int var21 = (var29 = 1L - var4) == 0L ? 0 : (var29 < 0L ? -1 : 1);
         var16++;
         if (var21 >= 0) {
            break;
         }
      }
   }

   private void D(Object[] var1) {
      long var4 = (Long)var1[2];
      od var2 = (od)var1[1];
      int var3 = (Integer)var1[0];
      var4 = b ^ var4;
      int var6 = var3 * 4;
      this.g[var6] = b<"Ã">(var2, 3840686545822283291L, var4);
      this.g[var6 + 1] = b<"Ã">(var2, 3840463151361518924L, var4);
      this.g[var6 + 2] = b<"Ã">(var2, 3841197740640768832L, var4);
      this.g[var6 + 3] = b<"Ã">(var2, 3841789398462707186L, var4);
   }

   private void U(Object[] var1) {
      long var2 = (Long)var1[0];
      int var4 = (Integer)var1[2];
      int var5 = (Integer)var1[1];
      var2 = b ^ var2;

      try {
         if (this.g.length < var5 * 4) {
            this.g = Arrays.copyOf(this.g, var5 * 4);
         }
      } catch (MatchException var6) {
         throw b<"å">(var6, 5166278571870219466L, var2);
      }

      try {
         CNw var10000 = this;
         if (var2 > -303653112598788430L) {
            if (this.a.length >= var4) {
               return;
            }

            var10000 = this;
         }

         var10000.a = Arrays.copyOf(this.a, var4);
      } catch (MatchException var7) {
         throw b<"å">(var7, 5166278571870219466L, var2);
      }
   }

   private int R(Object[] var1) {
      int var2 = (Integer)var1[1];
      return Objects.checkIndex((Integer)var1[0], this.d) * 4 + var2;
   }

   private void L(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;

      try {
         if (this.z != b<"ë">(1840009081465514449L, var2)) {
            String.valueOf(this.z);
            throw new IllegalStateException((String)null);
         }
      } catch (MatchException var4) {
         throw b<"å">(var4, 1843172324520964844L, var2);
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static boolean e(Object[] var0) {
      pD var1 = (pD)var0[0];
      pD var2 = (pD)var0[1];
      long var3 = (Long)var0[2];
      var3 = b ^ var3;

      label47: {
         try {
            if (var1.equals(var2)) {
               break label47;
            }

            if (!(var1 instanceof CPb)) {
               return false;
            }
         } catch (MatchException var9) {
            throw b<"å">(var9, 5076782801674398988L, var3);
         }

         CPb var6 = (CPb)var1;
         pD var10000 = var2;
         if (var3 > 0L) {
            if (!(var2 instanceof CPb)) {
               return false;
            }

            var10000 = var2;
         }

         CPb var5 = (CPb)var10000;

         try {
            boolean var11 = b<"Ã">(var6, var5, 5073976184983654380L, var3);
            if (var3 >= 1817245756302085608L) {
               return var11;
            }

            if (!var11) {
               return false;
            }
         } catch (MatchException var8) {
            throw b<"å">(var8, 5076782801674398988L, var3);
         }
      }

      try {
         return true;
      } catch (MatchException var7) {
         throw b<"å">(var7, 5076782801674398988L, var3);
      }
   }

   public static void M(String[] var0) {
      X = var0;
   }

   public static String[] o() {
      return X;
   }

   static {
      long var11 = b ^ 37944321307211L;
      a();
      b<"å">(null, 7054461304160697817L, var11);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[10];
      int var3 = 0;
      String var4 = "ÕÃNÐ£&\u001d¦æ\u0083¶ñ¥\u001bÌï#´\u009e\u0006ÏI?¼äTp\fh6ZhwÅÛ\u009c\u0007ð5\u0095oOiý\u001e\u0090*\\\u008e\u009e\u0082¼fX\u0015i\" \u000b@ôJ¿\u008b";
      int var5 = "ÕÃNÐ£&\u001d¦æ\u0083¶ñ¥\u001bÌï#´\u009e\u0006ÏI?¼äTp\fh6ZhwÅÛ\u009c\u0007ð5\u0095oOiý\u001e\u0090*\\\u008e\u009e\u0082¼fX\u0015i\" \u000b@ôJ¿\u008b"
         .length();
      byte var2 = 0;

      label23:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var14 = var6;
         var10001 = var3++;
         long var17 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var8 = var17;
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
            long var21 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var2 >= var5) {
                     h = var6;
                     i = new ConcurrentHashMap();
                     x = a<"g">(29983, var11 ^ 92954395451746192L);
                     T = a<"g">(26274, var11 ^ 1034179055408575528L);
                     c = a<"g">(17225, var11 ^ 8835268641924993474L);
                     o = a<"g">(16038, var11 ^ 2535367068684692526L);
                     Z = a<"g">(30726, var11 ^ 7143356540313135754L);
                     s = a<"g">(17225, var11 ^ 8835268641924993474L);
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "©ÏÉIÀ\u008bo4\u0003¸jYò«¥7";
                  var5 = "©ÏÉIÀ\u008bo4\u0003¸jYò«¥7".length();
                  var2 = 0;
            }

            byte var16 = var2;
            var2 += 8;
            var7 = var4.substring(var16, var2).getBytes("ISO-8859-1");
            var14 = var6;
            var10001 = var3++;
            var17 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 29539;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = i.get(var14);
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
      long var5 = h[var3];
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
      Object[] var9 = (Object[])j.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            j.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/CNw", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = i.putIfAbsent(var14, var17);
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

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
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
         throw new RuntimeException("a/CNw" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      }

      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 43;
         case 1 -> 50;
         case 2 -> 58;
         case 3 -> 14;
         case 4 -> 53;
         case 5 -> 63;
         case 6 -> 51;
         case 7 -> 11;
         case 8 -> 15;
         case 9 -> 3;
         case 10 -> 7;
         case 11 -> 13;
         case 12 -> 16;
         case 13 -> 1;
         case 14 -> 26;
         case 15 -> 22;
         case 16 -> 54;
         case 17 -> 57;
         case 18 -> 35;
         case 19 -> 25;
         case 20 -> 41;
         case 21 -> 32;
         case 22 -> 45;
         case 23 -> 5;
         case 24 -> 4;
         case 25 -> 21;
         case 26 -> 6;
         case 27 -> 8;
         case 28 -> 38;
         case 29 -> 28;
         case 30 -> 12;
         case 31 -> 2;
         case 32 -> 36;
         case 33 -> 33;
         case 34 -> 48;
         case 35 -> 40;
         case 36 -> 59;
         case 37 -> 0;
         case 38 -> 27;
         case 39 -> 49;
         case 40 -> 44;
         case 41 -> 56;
         case 42 -> 30;
         case 43 -> 31;
         case 44 -> 17;
         case 45 -> 52;
         case 46 -> 10;
         case 47 -> 60;
         case 48 -> 39;
         case 49 -> 23;
         case 50 -> 24;
         case 51 -> 29;
         case 52 -> 9;
         case 53 -> 46;
         case 54 -> 61;
         case 55 -> 19;
         case 56 -> 55;
         case 57 -> 20;
         case 58 -> 34;
         case 59 -> 47;
         case 60 -> 42;
         case 61 -> 62;
         case 62 -> 18;
         default -> 37;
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

      l[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      k[0] = "\u001b$^0";
      k[1] = double.class;
      l[1] = "java/lang/Double";
      k[2] = "\u0015Th\u001e0";
      k[3] = "\u0014\u0011;\u0006,Ma10\t=\u0002\u0000?;\u00029Xt";
      k[4] = void.class;
      l[4] = "java/lang/Void";
      k[5] = "\u0013?)j";
      k[6] = "su\u0015<";
      k[7] = "\u001c\u000f2`";
      k[8] = "s7\"v";
      k[9] = "X_\n/";
      k[10] = "(V4fd\u0005]v?iuJ<x4bq\u0010H";
      k[11] = "_E\u0003\u001a";
      k[12] = "\u0006%:\u0015";
      k[13] = "\u001ec iN\u0006kC+f_I\nM m[\u0013~";
      k[14] = "\u0010\u0005Af";
      k[15] = "j9lj\u0007";
      k[16] = "b/4l\u0018\u0017i %#{\u001a|-*HN\u0018m>6dY\u0015";
      k[17] = "J\u007f,x\niTw67huSj";
      k[18] = "nZ\u0007^I\"\u001bz\fQXmzt\u0007Z\\7\u000e";
      k[19] = "qpY\u00052<\u0004PR\n#se^Y\u0001')\u0011";
      k[20] = int.class;
      l[20] = "java/lang/Integer";
      k[21] = "v@\u0002nd";
      k[22] = boolean.class;
      l[22] = "java/lang/Boolean";
      k[23] = "V!grh\u0004#\u0001l}yKB\u000fgv}\u00116";
      k[24] = "(?:L";
      k[25] = "$I\tV";
      k[26] = "Ly,`{:Gv=/\u0006\"Tq4f";
      k[27] = "kp\u001c5PV\u001eP\u0017:A\u0019cH\u0004=HP\u000b";
      k[28] = "f\u0019X%";
      k[29] = "\u0012jk";
      k[30] = "\u0004~\u0015b";
      k[31] = "F\\o";
      k[32] = "f\u0003W[{\u0017\u0013#\\TjXr-W_n\u0002\u0006";
      k[33] = "Q7>Z";
      k[34] = "XO\u001bxRuS@\n73{XK\u000em";
      k[35] = "T:\noaj\u000f%\rr\u0001|L;H}{xW1K\u0010bn[3\r(laW00";
      k[36] = "l2iD[\u001an uLbc}LjD_\u001c17wQ\u000bF\u000f";
      k[37] = "nm\u0015<+n1%MtSIWy\u001fp0f8'\u0014}!\rl'\u0018=9o%%\u001e`S";
      k[38] = "\\\\UIs\u001fU\\L\tH]mDR\f,LVW_\ns'\u0003NQM(Y\u0015J\u0014QH";
      k[39] = "\u000b<\u0000\\6,T<\u001c\u0011[*k;\u0003U& \bg\u001cH>LR1WK>*\u0016e\u000e\u0011[u\u0000`\u000bH=1T9Q-";
      k[40] = ">1\u0007\tvhay_A\u000eN\u0007!\u001bFt58=\u001dPk\u000b<{\n\bdiuy\fU\u000e";
      k[41] = "\u0006\"\u001a\u0000\u0017~_|Z\u001fmLFFY\u001d\u0007cT=\r\u0018S\u0003";
      k[42] = "Kjs_$/\u0019y`JVC\u0007\u0001$[<q\u0018zp^h\u0011";
      k[43] = "%\b\n{h\u0018z@R3\u00105\u001c\u0014\u00002b\u0003}\u0004\u001d)\u007f{%\u0012V-u\u001daF\u000fw\u0010";
      k[44] = "\u007f0v{\u0010f&n6djT1T5f\u0000{-/acT\u001b";
      k[45] = "\u000e2k\u0013zsQz3[\u0002\\7&a_a{XxjRp\u0010\fxf\u0012hrEz`O\u0002";
      k[46] = "S\u0011-=x@\nOm\"\u0002r1un h]\u0001\u000e:%<=";
      k[47] = "MrN\u0016\u0016%\u0012:\u0016^n\u0006tfDZ\r-\u001b8OW\u001cFO8C\u0017\u0004$\u0006:EJn";
      k[48] = "\\o\u00130\u001bc\u0003'Kxcme{\u0019|\u0000k\n%\u0012q\u0011\u0000\u000b}\ty\u0003~\u001dyLec";
      k[49] = "BxZ\nTO\u001d0\u0002B,R{lPFOG\u00142[K^,@2W\u000bFN\t0QV,";
      k[50] = "\t\"+a\u001f|\u001co?<qXf<>>Jw\u0003)s*\u0017";
      k[51] = "B\u0004|\u001evAAG\u007f\u001c\u001ae~\u0004zTjW\u0004\u00079Wh";
      k[52] = "Rqi\u0016Cq\u0006t=vLVl4hLKo\np<\u0015\u0011\n";
      k[53] = "n?n3Wdg?wsl=_'iv\b7d4dpW\\n?n3Wdg?wsl";
      k[54] = "\"\u000e\u001d~\\Q,\u0001\u0011}a):dIz[\u000f$\u0002\r.\u0002UA";
      k[55] = "^R\b2\u001b\"\nW\\R\u0014\u0003`\u0017\th\u0013<\u0006S]1IY";
      k[56] = "\bA\u0016\u0018'\u0001W\tNP_?1U\u001cT<\t^\u000b\u0017Y-b\n\u000b\u001b\u00195\u0000C\t\u001dD_";
      k[57] = "w~{Gvo%mhR\u0004\u000f\u0012\u0015+T>7/so\u0000gmJ";
      k[58] = " '\u0005U\u0004V.(\tV9%\"M\u000e\u0004A^2!Q\u0004\u0007\u0007C";
      k[59] = "h\u0016J`A-7^\u0012(9\u0014Q\u0002@,Z%>\\K!KN<\u000bU\"A/,\u0016N?9";
      k[60] = "}eAJT.\"-\u0019\u0002,$D~F\u0004I<}wG\u001aAM.uY\u001f]t'tG\u0017,";
      k[61] = "'WBL\u0010|2\u001aV\u0011~pHIW\u0013Ew-\\\u001a\u0007\u0018";
      k[62] = "vb dF&\"gt\u0004I<H'!>N8.cug\u0014]";
      k[63] = "\r!>U\u00152Xe.Iw0d\u001c*\u001e\u001cdR|-Z\u001d93";
      k[64] = "7\u0018\u000e4)\u0004\"U\u001aiG\u0006X\u0006\u001bk|\u000f=\u0013V\u007f!";
      k[65] = "wP/e#1#U{\u0005\u0011JwP/e#1#U{";
      k[66] = "g\u0006\u000e[^\u001adE\rY2\u0010[\u0006\b\u0011B\f!\u0005K\u0012@";
      k[67] = "/\u000e]Js.!\u0001QINx\u000ed^F2o,\u001aHBwsL";
      k[68] = "^(pb\u0014yV(hqu`37xa\fhC?xy\u001f\t]9vb\u0015wK=3~u";
      k[69] = "S]a2PX\f\u00159z(}jAk{ZC\u000bQv`G;";
      k[70] = "\u0003\u0001mDOZVE}X-Wc<,NFL\u0002Ry\rDM=";
      k[71] = "N\u001dZ \u000fh\u001a\u0018\u000e@\u0000LpX[z\u0007v\u0016\u001c\u000f#]\u0013";
      k[72] = "C\u007f/':\u0006\u001a!o8@4\u0019\u001bl:*\u001b\u0011`8?~{";
      k[73] = ">f3tNf=%0v\"n\u0002f5>Rpxev=P";
      k[74] = "9#TQ*th%\\\u0011\u0012w\t%A\u0000r{rqDT\u0012";
      k[75] = "?\u001c\u001aBFl7\u001c\u0002Q'A\nn\u0004_\u001a$l\u0015\u0019JN~R";
      k[76] = "Q%%gY\u0015\u0004a5{;\n\u0000\u0018jt_L\n`*mJ\u001bo";
      k[77] = "\u001dc3=\u0013\u0001\u0014c*}(Z,{4xLR\u0017h9~\u00139\u001dc3=\u0013\u0001\u0014c*}(";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4], false, CNw.class.getClassLoader());
            k[var4] = var5;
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = l[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            k[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  k[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(2421590894382004L, 0L);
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = l[var4];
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
            k[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(2421590894382004L, 0L);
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
                  k[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(2421590894382004L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 246 && var8 != 208 && var8 != 235 && var8 != 'c') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)k[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 195) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 229) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)k[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 246) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 208) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 235) {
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
         throw new RuntimeException("a/CNw" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
