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

public class HR implements K8 {
   private pD s;
   private pD T;
   private pD i;
   private pD d;
   private pD g;
   private static final long a = odd.Uw(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final ConcurrentMap h;
   private static final Map j;
   private static final Object[] l = new Object[36];
   private static final String[] m = new String[36];

   public HR() {
      long var1 = a ^ 107740128736193L;
      super();
      this.s = d<"ú">(8037404777656839489L, var1);
      this.T = d<"ú">(8037404777656839489L, var1);
      this.i = d<"ú">(8037404777656839489L, var1);
      this.d = d<"ú">(8037404777656839489L, var1);
      this.g = d<"ú">(8037404777656839489L, var1);
   }

   public static HR X(pD var0, pD var1, pD var2, pD var3, pD var4) {
      long var5 = a ^ 116873111867915L;
      long var7 = var5 ^ 139453385925256L;
      HR var9 = new HR();
      var9.s = d<"d">(new Object[]{var7, var0}, -8192788358337563346L, var5);
      var9.T = d<"d">(new Object[]{var7, var1}, -8192788358337563346L, var5);
      var9.i = d<"d">(new Object[]{var7, var2}, -8192788358337563346L, var5);
      var9.d = d<"d">(new Object[]{var7, var3}, -8192788358337563346L, var5);
      var9.g = d<"d">(new Object[]{var7, var4}, -8192788358337563346L, var5);
      return var9;
   }

   @Override
   public void f(C0E var1) {
      long var2 = a ^ 34348665460977L;
      long var4 = var2 ^ 44451676277412L;
      this.s = d<"K">(
         this, new Object[]{var4, var1, a<"d">(20131, 1950594177674322699L ^ var2), a<"d">(17429, 6109928236477131188L ^ var2)}, 4952338019697594478L, var2
      );
      this.T = d<"K">(
         this, new Object[]{var4, var1, a<"d">(31825, 2175022165377192433L ^ var2), a<"d">(32318, 8829453727401743260L ^ var2)}, 4952338019697594478L, var2
      );
      this.i = d<"K">(
         this, new Object[]{var4, var1, a<"d">(27118, 7626125342026138698L ^ var2), a<"d">(6794, 6762372874908890916L ^ var2)}, 4952338019697594478L, var2
      );
      this.d = d<"K">(
         this, new Object[]{var4, var1, a<"d">(28578, 15325410377925128L ^ var2), a<"d">(18396, 1573109154607377017L ^ var2)}, 4952338019697594478L, var2
      );
      this.g = d<"K">(
         this, new Object[]{var4, var1, a<"d">(1465, 5459988207996790802L ^ var2), a<"d">(27654, 3622436268200001957L ^ var2)}, 4952338019697594478L, var2
      );
   }

   @Override
   public C0E Z() {
      long var1 = a ^ 27123320349737L;
      long var3 = var1 ^ 91386308787559L;
      C0E var5 = new C0E();
      String var10003 = a<"d">(20131, 1950586986920550355L ^ var1);
      String var10004 = a<"d">(17429, 6109929824460346732L ^ var1);
      pD var10005 = this.s;
      d<"K">(this, new Object[]{var3, var5, var10003, var10004, var10005}, 8677460644431444420L, var1);
      var10003 = a<"d">(31825, 2175023892965862697L ^ var1);
      var10004 = a<"d">(32318, 8829451054905601860L ^ var1);
      var10005 = this.T;
      d<"K">(this, new Object[]{var3, var5, var10003, var10004, var10005}, 8677460644431444420L, var1);
      var10003 = a<"d">(27118, 7626132393284188306L ^ var1);
      var10004 = a<"d">(6794, 6762367988322618364L ^ var1);
      var10005 = this.i;
      d<"K">(this, new Object[]{var3, var5, var10003, var10004, var10005}, 8677460644431444420L, var1);
      var10003 = a<"d">(28578, 15329354175364816L ^ var1);
      var10004 = a<"d">(18396, 1573104165152265889L ^ var1);
      var10005 = this.d;
      d<"K">(this, new Object[]{var3, var5, var10003, var10004, var10005}, 8677460644431444420L, var1);
      var10003 = a<"d">(1465, 5459983215922468042L ^ var1);
      var10004 = a<"d">(27654, 3622438921294757245L ^ var1);
      var10005 = this.g;
      d<"K">(this, new Object[]{var3, var5, var10003, var10004, var10005}, 8677460644431444420L, var1);
      return var5;
   }

   private pD T(Object[] var1) {
      long var2 = (Long)var1[0];
      C0E var4 = (C0E)var1[1];
      var2 = a ^ var2;
      CJQ var7 = kd.v(var4, (String)var1[2]);
      pD var8 = CJL.z(var7);

      try {
         if (var8 == null) {
            return d<"d">(kd.q(var4, (String)var1[3], 0), 1320003260542556809L, var2);
         }
      } catch (IllegalArgumentException var9) {
         throw d<"d">(var9, 1320107370997335106L, var2);
      }

      return var8;
   }

   private void Y(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 3
      // 03: aaload
      // 04: checkcast java/lang/String
      // 07: astore 6
      // 09: dup
      // 0a: bipush 4
      // 0b: aaload
      // 0c: checkcast a/pD
      // 0f: astore 7
      // 11: dup
      // 12: bipush 2
      // 13: aaload
      // 14: checkcast java/lang/String
      // 17: astore 5
      // 19: dup
      // 1a: bipush 0
      // 1b: aaload
      // 1c: checkcast java/lang/Long
      // 1f: invokevirtual java/lang/Long.longValue ()J
      // 22: lstore 3
      // 23: dup
      // 24: bipush 1
      // 25: aaload
      // 26: checkcast a/C0E
      // 29: astore 2
      // 2a: pop
      // 2b: getstatic a/HR.a J
      // 2e: lload 3
      // 2f: lxor
      // 30: lstore 3
      // 31: ldc2_w 1821194746646453015
      // 34: lload 3
      // 35: invokedynamic d (JJ)I bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: istore 8
      // 3c: aload 2
      // 3d: aload 6
      // 3f: iload 8
      // 41: ifeq df
      // 44: aload 7
      // 46: ldc2_w 1822005516570075641
      // 49: lload 3
      // 4a: invokedynamic d (Ljava/lang/Object;JJ)La/od; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: ldc2_w 1822102618583615085
      // 52: lload 3
      // 53: invokedynamic K (Ljava/lang/Object;JJ)I bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5b: invokevirtual a/C0E.n (Ljava/lang/String;Ljava/lang/Number;)V
      // 5e: aload 7
      // 60: instanceof a/MU
      // 63: ifne cf
      // 66: goto 73
      // 69: ldc2_w 1822421069258280793
      // 6c: lload 3
      // 6d: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: athrow
      // 73: aload 7
      // 75: instanceof a/sz
      // 78: lload 3
      // 79: ldc2_w -177698738669693539
      // 7c: lcmp
      // 7d: ifle cc
      // 80: iload 8
      // 82: ifeq cc
      // 85: goto 92
      // 88: ldc2_w 1822421069258280793
      // 8b: lload 3
      // 8c: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91: athrow
      // 92: ifeq e7
      // 95: goto a2
      // 98: ldc2_w 1822421069258280793
      // 9b: lload 3
      // 9c: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: athrow
      // a2: ldc2_w 1821831350503979468
      // a5: lload 3
      // a6: invokedynamic ú (JJ)La/m; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab: aload 7
      // ad: ldc2_w 1823284586463992286
      // b0: lload 3
      // b1: invokedynamic K (Ljava/lang/Object;JJ)La/m; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b6: ldc2_w 1822380793297748153
      // b9: lload 3
      // ba: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf: goto cc
      // c2: ldc2_w 1822421069258280793
      // c5: lload 3
      // c6: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cb: athrow
      // cc: ifne e7
      // cf: aload 2
      // d0: aload 5
      // d2: goto df
      // d5: ldc2_w 1822421069258280793
      // d8: lload 3
      // d9: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // de: athrow
      // df: aload 7
      // e1: invokestatic a/CJL.e (La/pD;)La/C0E;
      // e4: invokevirtual a/C0E.w (Ljava/lang/String;La/CJQ;)V
      // e7: return
      // try (36 -> 52): 53 java/lang/IllegalArgumentException
      // try (40 -> 65): 66 java/lang/IllegalArgumentException
      // try (57 -> 71): 72 java/lang/IllegalArgumentException
      // try (70 -> 86): 87 java/lang/IllegalArgumentException
      // try (91 -> 94): 95 java/lang/IllegalArgumentException
   }

   private static pD N(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 1
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast a/pD
      // 11: astore 3
      // 12: pop
      // 13: getstatic a/HR.a J
      // 16: lload 1
      // 17: lxor
      // 18: lstore 1
      // 19: aload 3
      // 1a: instanceof a/sz
      // 1d: ifne 34
      // 20: aload 3
      // 21: instanceof a/MU
      // 24: ifeq 40
      // 27: goto 34
      // 2a: ldc2_w -1114687746101598572
      // 2d: lload 1
      // 2e: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: athrow
      // 34: aload 3
      // 35: areturn
      // 36: ldc2_w -1114687746101598572
      // 39: lload 1
      // 3a: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: new java/lang/IllegalArgumentException
      // 43: dup
      // 44: aconst_null
      // 45: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 48: athrow
      // try (17 -> 23): 24 java/lang/IllegalArgumentException
      // try (20 -> 30): 30 java/lang/IllegalArgumentException
   }

   @Generated
   public pD q() {
      return this.s;
   }

   @Generated
   public pD m() {
      return this.T;
   }

   @Generated
   public pD X() {
      return this.i;
   }

   @Generated
   public pD r() {
      return this.d;
   }

   @Generated
   public pD E() {
      return this.g;
   }

   @Generated
   @Override
   public boolean equals(Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/HR.a J
      // 003: ldc2_w 46681493797599
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 7393112318683561321
      // 00b: lload 2
      // 00c: invokedynamic d (JJ)I bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 4
      // 013: aload 1
      // 014: iload 4
      // 016: ifne 037
      // 019: aload 0
      // 01a: if_acmpne 036
      // 01d: goto 02a
      // 020: ldc2_w 7392878539703365771
      // 023: lload 2
      // 024: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: athrow
      // 02a: bipush 1
      // 02b: ireturn
      // 02c: ldc2_w 7392878539703365771
      // 02f: lload 2
      // 030: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: athrow
      // 036: aload 1
      // 037: iload 4
      // 039: ifne 05c
      // 03c: instanceof a/HR
      // 03f: ifne 05b
      // 042: goto 04f
      // 045: ldc2_w 7392878539703365771
      // 048: lload 2
      // 049: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: athrow
      // 04f: bipush 0
      // 050: ireturn
      // 051: ldc2_w 7392878539703365771
      // 054: lload 2
      // 055: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: athrow
      // 05b: aload 1
      // 05c: checkcast a/HR
      // 05f: astore 5
      // 061: aload 5
      // 063: iload 4
      // 065: ifne 08f
      // 068: aload 0
      // 069: ldc2_w 7393778042656549773
      // 06c: lload 2
      // 06d: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: ifne 08e
      // 075: goto 082
      // 078: ldc2_w 7392878539703365771
      // 07b: lload 2
      // 07c: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: athrow
      // 082: bipush 0
      // 083: ireturn
      // 084: ldc2_w 7392878539703365771
      // 087: lload 2
      // 088: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: aload 0
      // 08f: ldc2_w 7392753790523951952
      // 092: lload 2
      // 093: invokedynamic K (Ljava/lang/Object;JJ)La/pD; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: astore 6
      // 09a: aload 5
      // 09c: ldc2_w 7392753790523951952
      // 09f: lload 2
      // 0a0: invokedynamic K (Ljava/lang/Object;JJ)La/pD; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: astore 7
      // 0a7: aload 6
      // 0a9: iload 4
      // 0ab: ifne 0e7
      // 0ae: ifnonnull 0e5
      // 0b1: goto 0be
      // 0b4: ldc2_w 7392878539703365771
      // 0b7: lload 2
      // 0b8: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: athrow
      // 0be: aload 7
      // 0c0: iload 4
      // 0c2: ifne 117
      // 0c5: goto 0d2
      // 0c8: ldc2_w 7392878539703365771
      // 0cb: lload 2
      // 0cc: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: athrow
      // 0d2: ifnull 10d
      // 0d5: goto 0e2
      // 0d8: ldc2_w 7392878539703365771
      // 0db: lload 2
      // 0dc: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: athrow
      // 0e2: goto 101
      // 0e5: aload 6
      // 0e7: iload 4
      // 0e9: ifne 117
      // 0ec: aload 7
      // 0ee: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 0f1: ifne 10d
      // 0f4: goto 101
      // 0f7: ldc2_w 7392878539703365771
      // 0fa: lload 2
      // 0fb: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: athrow
      // 101: bipush 0
      // 102: ireturn
      // 103: ldc2_w 7392878539703365771
      // 106: lload 2
      // 107: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: athrow
      // 10d: aload 0
      // 10e: ldc2_w 7391700302061825297
      // 111: lload 2
      // 112: invokedynamic K (Ljava/lang/Object;JJ)La/pD; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: astore 8
      // 119: aload 5
      // 11b: ldc2_w 7391700302061825297
      // 11e: lload 2
      // 11f: invokedynamic K (Ljava/lang/Object;JJ)La/pD; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: astore 9
      // 126: aload 8
      // 128: iload 4
      // 12a: ifne 166
      // 12d: ifnonnull 164
      // 130: goto 13d
      // 133: ldc2_w 7392878539703365771
      // 136: lload 2
      // 137: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: athrow
      // 13d: aload 9
      // 13f: iload 4
      // 141: ifne 196
      // 144: goto 151
      // 147: ldc2_w 7392878539703365771
      // 14a: lload 2
      // 14b: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: athrow
      // 151: ifnull 18c
      // 154: goto 161
      // 157: ldc2_w 7392878539703365771
      // 15a: lload 2
      // 15b: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: athrow
      // 161: goto 180
      // 164: aload 8
      // 166: iload 4
      // 168: ifne 196
      // 16b: aload 9
      // 16d: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 170: ifne 18c
      // 173: goto 180
      // 176: ldc2_w 7392878539703365771
      // 179: lload 2
      // 17a: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: athrow
      // 180: bipush 0
      // 181: ireturn
      // 182: ldc2_w 7392878539703365771
      // 185: lload 2
      // 186: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: athrow
      // 18c: aload 0
      // 18d: ldc2_w 7393502444519945531
      // 190: lload 2
      // 191: invokedynamic K (Ljava/lang/Object;JJ)La/pD; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: astore 10
      // 198: aload 5
      // 19a: ldc2_w 7393502444519945531
      // 19d: lload 2
      // 19e: invokedynamic K (Ljava/lang/Object;JJ)La/pD; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: astore 11
      // 1a5: aload 10
      // 1a7: iload 4
      // 1a9: ifne 1e5
      // 1ac: ifnonnull 1e3
      // 1af: goto 1bc
      // 1b2: ldc2_w 7392878539703365771
      // 1b5: lload 2
      // 1b6: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bb: athrow
      // 1bc: aload 11
      // 1be: iload 4
      // 1c0: ifne 215
      // 1c3: goto 1d0
      // 1c6: ldc2_w 7392878539703365771
      // 1c9: lload 2
      // 1ca: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: athrow
      // 1d0: ifnull 20b
      // 1d3: goto 1e0
      // 1d6: ldc2_w 7392878539703365771
      // 1d9: lload 2
      // 1da: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: athrow
      // 1e0: goto 1ff
      // 1e3: aload 10
      // 1e5: iload 4
      // 1e7: ifne 215
      // 1ea: aload 11
      // 1ec: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 1ef: ifne 20b
      // 1f2: goto 1ff
      // 1f5: ldc2_w 7392878539703365771
      // 1f8: lload 2
      // 1f9: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fe: athrow
      // 1ff: bipush 0
      // 200: ireturn
      // 201: ldc2_w 7392878539703365771
      // 204: lload 2
      // 205: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20a: athrow
      // 20b: aload 0
      // 20c: ldc2_w 7393052510693058744
      // 20f: lload 2
      // 210: invokedynamic K (Ljava/lang/Object;JJ)La/pD; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 215: astore 12
      // 217: aload 5
      // 219: ldc2_w 7393052510693058744
      // 21c: lload 2
      // 21d: invokedynamic K (Ljava/lang/Object;JJ)La/pD; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 222: astore 13
      // 224: aload 12
      // 226: iload 4
      // 228: ifne 264
      // 22b: ifnonnull 262
      // 22e: goto 23b
      // 231: ldc2_w 7392878539703365771
      // 234: lload 2
      // 235: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23a: athrow
      // 23b: aload 13
      // 23d: iload 4
      // 23f: ifne 294
      // 242: goto 24f
      // 245: ldc2_w 7392878539703365771
      // 248: lload 2
      // 249: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24e: athrow
      // 24f: ifnull 28a
      // 252: goto 25f
      // 255: ldc2_w 7392878539703365771
      // 258: lload 2
      // 259: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25e: athrow
      // 25f: goto 27e
      // 262: aload 12
      // 264: iload 4
      // 266: ifne 294
      // 269: aload 13
      // 26b: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 26e: ifne 28a
      // 271: goto 27e
      // 274: ldc2_w 7392878539703365771
      // 277: lload 2
      // 278: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27d: athrow
      // 27e: bipush 0
      // 27f: ireturn
      // 280: ldc2_w 7392878539703365771
      // 283: lload 2
      // 284: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 289: athrow
      // 28a: aload 0
      // 28b: ldc2_w 7393644856203143272
      // 28e: lload 2
      // 28f: invokedynamic K (Ljava/lang/Object;JJ)La/pD; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 294: astore 14
      // 296: aload 5
      // 298: ldc2_w 7393644856203143272
      // 29b: lload 2
      // 29c: invokedynamic K (Ljava/lang/Object;JJ)La/pD; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a1: astore 15
      // 2a3: aload 14
      // 2a5: iload 4
      // 2a7: ifne 2db
      // 2aa: ifnonnull 2d9
      // 2ad: goto 2ba
      // 2b0: ldc2_w 7392878539703365771
      // 2b3: lload 2
      // 2b4: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b9: athrow
      // 2ba: aload 15
      // 2bc: ifnull 301
      // 2bf: goto 2cc
      // 2c2: ldc2_w 7392878539703365771
      // 2c5: lload 2
      // 2c6: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cb: athrow
      // 2cc: goto 2f5
      // 2cf: ldc2_w 7392878539703365771
      // 2d2: lload 2
      // 2d3: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d8: athrow
      // 2d9: aload 14
      // 2db: aload 15
      // 2dd: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 2e0: iload 4
      // 2e2: ifne 302
      // 2e5: ifne 301
      // 2e8: goto 2f5
      // 2eb: ldc2_w 7392878539703365771
      // 2ee: lload 2
      // 2ef: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f4: athrow
      // 2f5: bipush 0
      // 2f6: ireturn
      // 2f7: ldc2_w 7392878539703365771
      // 2fa: lload 2
      // 2fb: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 300: athrow
      // 301: bipush 1
      // 302: ireturn
      // try (8 -> 13): 14 java/lang/IllegalArgumentException
      // try (11 -> 20): 20 java/lang/IllegalArgumentException
      // try (25 -> 29): 30 java/lang/IllegalArgumentException
      // try (27 -> 36): 36 java/lang/IllegalArgumentException
      // try (43 -> 51): 52 java/lang/IllegalArgumentException
      // try (46 -> 58): 58 java/lang/IllegalArgumentException
      // try (72 -> 76): 77 java/lang/IllegalArgumentException
      // try (75 -> 84): 85 java/lang/IllegalArgumentException
      // try (81 -> 90): 91 java/lang/IllegalArgumentException
      // try (97 -> 102): 103 java/lang/IllegalArgumentException
      // try (99 -> 109): 109 java/lang/IllegalArgumentException
      // try (123 -> 127): 128 java/lang/IllegalArgumentException
      // try (126 -> 135): 136 java/lang/IllegalArgumentException
      // try (132 -> 141): 142 java/lang/IllegalArgumentException
      // try (148 -> 153): 154 java/lang/IllegalArgumentException
      // try (150 -> 160): 160 java/lang/IllegalArgumentException
      // try (174 -> 178): 179 java/lang/IllegalArgumentException
      // try (177 -> 186): 187 java/lang/IllegalArgumentException
      // try (183 -> 192): 193 java/lang/IllegalArgumentException
      // try (199 -> 204): 205 java/lang/IllegalArgumentException
      // try (201 -> 211): 211 java/lang/IllegalArgumentException
      // try (225 -> 229): 230 java/lang/IllegalArgumentException
      // try (228 -> 237): 238 java/lang/IllegalArgumentException
      // try (234 -> 243): 244 java/lang/IllegalArgumentException
      // try (250 -> 255): 256 java/lang/IllegalArgumentException
      // try (252 -> 262): 262 java/lang/IllegalArgumentException
      // try (276 -> 280): 281 java/lang/IllegalArgumentException
      // try (279 -> 287): 288 java/lang/IllegalArgumentException
      // try (285 -> 293): 293 java/lang/IllegalArgumentException
      // try (298 -> 303): 304 java/lang/IllegalArgumentException
      // try (302 -> 310): 310 java/lang/IllegalArgumentException
   }

   @Generated
   protected boolean V(Object var1) {
      return var1 instanceof HR;
   }

   @Generated
   @Override
   public int hashCode() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/HR.a J
      // 003: ldc2_w 130163912122920
      // 006: lxor
      // 007: lstore 1
      // 008: sipush 2509
      // 00b: ldc2_w 242069722694601304
      // 00e: lload 1
      // 00f: lxor
      // 010: invokedynamic e (IJ)I bsm=a/HR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 015: istore 4
      // 017: ldc2_w 4498744652305196446
      // 01a: lload 1
      // 01b: invokedynamic d (JJ)I bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: bipush 1
      // 021: istore 5
      // 023: aload 0
      // 024: ldc2_w 4498826036040831911
      // 027: lload 1
      // 028: invokedynamic K (Ljava/lang/Object;JJ)La/pD; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: astore 6
      // 02f: istore 3
      // 030: iload 5
      // 032: sipush 2509
      // 035: ldc2_w 242069722694601304
      // 038: lload 1
      // 039: lxor
      // 03a: invokedynamic e (IJ)I bsm=a/HR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: imul
      // 040: aload 6
      // 042: iload 3
      // 043: ifne 072
      // 046: ifnonnull 070
      // 049: goto 056
      // 04c: ldc2_w 4498985845168334972
      // 04f: lload 1
      // 050: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: athrow
      // 056: sipush 25846
      // 059: ldc2_w 5570664506247653218
      // 05c: lload 1
      // 05d: lxor
      // 05e: invokedynamic e (IJ)I bsm=a/HR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: goto 075
      // 066: ldc2_w 4498985845168334972
      // 069: lload 1
      // 06a: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: athrow
      // 070: aload 6
      // 072: invokevirtual java/lang/Object.hashCode ()I
      // 075: iadd
      // 076: istore 5
      // 078: aload 0
      // 079: ldc2_w 4495652725667575270
      // 07c: lload 1
      // 07d: invokedynamic K (Ljava/lang/Object;JJ)La/pD; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: astore 7
      // 084: iload 5
      // 086: sipush 2509
      // 089: ldc2_w 242069722694601304
      // 08c: lload 1
      // 08d: lxor
      // 08e: invokedynamic e (IJ)I bsm=a/HR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: imul
      // 094: aload 7
      // 096: iload 3
      // 097: ifne 0c6
      // 09a: ifnonnull 0c4
      // 09d: goto 0aa
      // 0a0: ldc2_w 4498985845168334972
      // 0a3: lload 1
      // 0a4: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: athrow
      // 0aa: sipush 25846
      // 0ad: ldc2_w 5570664506247653218
      // 0b0: lload 1
      // 0b1: lxor
      // 0b2: invokedynamic e (IJ)I bsm=a/HR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: goto 0c9
      // 0ba: ldc2_w 4498985845168334972
      // 0bd: lload 1
      // 0be: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: athrow
      // 0c4: aload 7
      // 0c6: invokevirtual java/lang/Object.hashCode ()I
      // 0c9: iadd
      // 0ca: istore 5
      // 0cc: aload 0
      // 0cd: ldc2_w 4498431217404980684
      // 0d0: lload 1
      // 0d1: invokedynamic K (Ljava/lang/Object;JJ)La/pD; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: astore 8
      // 0d8: iload 5
      // 0da: sipush 2509
      // 0dd: ldc2_w 242069722694601304
      // 0e0: lload 1
      // 0e1: lxor
      // 0e2: invokedynamic e (IJ)I bsm=a/HR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: imul
      // 0e8: aload 8
      // 0ea: iload 3
      // 0eb: ifne 11a
      // 0ee: ifnonnull 118
      // 0f1: goto 0fe
      // 0f4: ldc2_w 4498985845168334972
      // 0f7: lload 1
      // 0f8: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: athrow
      // 0fe: sipush 25846
      // 101: ldc2_w 5570664506247653218
      // 104: lload 1
      // 105: lxor
      // 106: invokedynamic e (IJ)I bsm=a/HR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: goto 11d
      // 10e: ldc2_w 4498985845168334972
      // 111: lload 1
      // 112: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: aload 8
      // 11a: invokevirtual java/lang/Object.hashCode ()I
      // 11d: iadd
      // 11e: istore 5
      // 120: aload 0
      // 121: ldc2_w 4498596851172192335
      // 124: lload 1
      // 125: invokedynamic K (Ljava/lang/Object;JJ)La/pD; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: astore 9
      // 12c: iload 5
      // 12e: sipush 2509
      // 131: ldc2_w 242069722694601304
      // 134: lload 1
      // 135: lxor
      // 136: invokedynamic e (IJ)I bsm=a/HR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: imul
      // 13c: aload 9
      // 13e: iload 3
      // 13f: ifne 16e
      // 142: ifnonnull 16c
      // 145: goto 152
      // 148: ldc2_w 4498985845168334972
      // 14b: lload 1
      // 14c: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: athrow
      // 152: sipush 25846
      // 155: ldc2_w 5570664506247653218
      // 158: lload 1
      // 159: lxor
      // 15a: invokedynamic e (IJ)I bsm=a/HR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: goto 171
      // 162: ldc2_w 4498985845168334972
      // 165: lload 1
      // 166: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: athrow
      // 16c: aload 9
      // 16e: invokevirtual java/lang/Object.hashCode ()I
      // 171: iadd
      // 172: istore 5
      // 174: aload 0
      // 175: ldc2_w 4498212862560678047
      // 178: lload 1
      // 179: invokedynamic K (Ljava/lang/Object;JJ)La/pD; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: astore 10
      // 180: iload 5
      // 182: sipush 2509
      // 185: ldc2_w 242069722694601304
      // 188: lload 1
      // 189: lxor
      // 18a: invokedynamic e (IJ)I bsm=a/HR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: imul
      // 190: aload 10
      // 192: iload 3
      // 193: ifne 1c2
      // 196: ifnonnull 1c0
      // 199: goto 1a6
      // 19c: ldc2_w 4498985845168334972
      // 19f: lload 1
      // 1a0: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: athrow
      // 1a6: sipush 25846
      // 1a9: ldc2_w 5570664506247653218
      // 1ac: lload 1
      // 1ad: lxor
      // 1ae: invokedynamic e (IJ)I bsm=a/HR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: goto 1c5
      // 1b6: ldc2_w 4498985845168334972
      // 1b9: lload 1
      // 1ba: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf: athrow
      // 1c0: aload 10
      // 1c2: invokevirtual java/lang/Object.hashCode ()I
      // 1c5: iadd
      // 1c6: istore 5
      // 1c8: iload 5
      // 1ca: ldc2_w 4498260854532729987
      // 1cd: lload 1
      // 1ce: invokedynamic d (JJ)Z bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d3: ifne 1f0
      // 1d6: iinc 3 1
      // 1d9: iload 3
      // 1da: ldc2_w 4498712350759514672
      // 1dd: lload 1
      // 1de: invokedynamic d (IJJ)V bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: goto 1f0
      // 1e6: ldc2_w 4498985845168334972
      // 1e9: lload 1
      // 1ea: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/HR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: athrow
      // 1f0: ireturn
      // try (21 -> 32): 33 java/lang/IllegalArgumentException
      // try (31 -> 43): 43 java/lang/IllegalArgumentException
      // try (56 -> 67): 68 java/lang/IllegalArgumentException
      // try (66 -> 78): 78 java/lang/IllegalArgumentException
      // try (91 -> 102): 103 java/lang/IllegalArgumentException
      // try (101 -> 113): 113 java/lang/IllegalArgumentException
      // try (126 -> 137): 138 java/lang/IllegalArgumentException
      // try (136 -> 148): 148 java/lang/IllegalArgumentException
      // try (161 -> 172): 173 java/lang/IllegalArgumentException
      // try (171 -> 183): 183 java/lang/IllegalArgumentException
      // try (191 -> 201): 202 java/lang/IllegalArgumentException
   }

   @Generated
   @Override
   public String toString() {
      long var1 = a ^ 131774111462964L;
      String var10000 = String.valueOf(d<"K">(this, 3058801536287770555L, var1));
      String var10001 = String.valueOf(d<"K">(this, 3062383901558874618L, var1));
      String var10002 = String.valueOf(d<"K">(this, 3058404708933155280L, var1));
      String var10003 = String.valueOf(d<"K">(this, 3058572772581778515L, var1));
      String var3 = String.valueOf(d<"K">(this, 3058187685549155459L, var1));
      String var4 = var10003;
      String var5 = var10002;
      String var6 = var10001;
      String var7 = var10000;
      return a<"d">(5392, 7655472664468133496L ^ var1)
         + var7
         + a<"d">(13261, 8390513586359775407L ^ var1)
         + var6
         + a<"d">(11422, 3253637958626488308L ^ var1)
         + var5
         + a<"d">(6717, 2505021109180504401L ^ var1)
         + var4
         + a<"d">(5757, 6317362134903624980L ^ var1)
         + var3
         + ")";
   }

   static {
      a();
      long var11 = a ^ 120372787348856L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[15];
      int var18 = 0;
      String var17 = "K¶ó[üÖØ¬\u0094Ô\u0092D\u001b\u001eT\u0086\u0011f~õãðµ´¼·E\u0006nÍ£ç§#ãZz\u0095a5n \u00927»²öE\u008a\tÏì\u0088@e©\u0018F,£!N'ËGâÞ¾nÍí±tÓì)ÈbC§Ò áã\u0092nh¾\u009f¯)ç°d\bç¤2¨\u0085\u0001z\u001fôí\u009boV|\u0003\t\u0010³¹0\u0011\u0094ëG©Æ\u009e·\u0084ªÌafÙ\u009a\u00904±X%£\u0015W\u009e;Ëô_¿y\u00ad\u001bU@·*\u0094Y.±`jòo\u008aþÞ\u00188Z\u0014\u001a\u0011Ø\u0091û>\u0084Ë±\nÚÄ \u001bº\u0095ÓÎÆ\u0090F£¤ö\u0096>T\u0099c\u000b¥Î}³ùWiôÅ\u0012t\u0099¾;ûèìy\u001f5\u0001*ó[\u0018í@î%7²î}ý;1\u0098JÝWïì\\/æ-Õäm(#ª\u000eÊæXØ¬\u008f¬Êdõ®å\u0013Íô\u0082\u009b\u009a\u0001ö®;\u0000Zþ¹]2)\u0019{\r#¶½\u00816 fE~ù\u0084à`ØÈ³÷$(\u0095ï-q÷ð\u008câ\u0091\u0003¦%>ZÜ\u0019±FÊ \u0098göm¾8\u000fN\u0083\u0005Ñ¯æ0\u000b\u0098:Í<\u009f\u001b-{tqífÖ ÿÖ}\u0018fNÞÈ\u0088\u0012ßúY\u009cëw\u0088ûp\u00ad«Z\u0091õK ÿ\u0094\u0018¡X¨\u0093\u000bo£àÉZ\u0011P&9\u0080fMzã%¿ÝBì\u0018¹jÐÔÈóÞr\u0004þUÉ\u0003?\u0098\u00ad#\u00862Í\u0091ú§·8,RTt×¦U0®Ý\u000b!\u009b\u009díÍ\u000eú5w×9\u008cÿ±ä§Ö«^\u000e\u0014`}b%cv×\rð?¦è¤Hè\u008a[¡Ï\u0080í\u0084Úß";
      int var19 = "K¶ó[üÖØ¬\u0094Ô\u0092D\u001b\u001eT\u0086\u0011f~õãðµ´¼·E\u0006nÍ£ç§#ãZz\u0095a5n \u00927»²öE\u008a\tÏì\u0088@e©\u0018F,£!N'ËGâÞ¾nÍí±tÓì)ÈbC§Ò áã\u0092nh¾\u009f¯)ç°d\bç¤2¨\u0085\u0001z\u001fôí\u009boV|\u0003\t\u0010³¹0\u0011\u0094ëG©Æ\u009e·\u0084ªÌafÙ\u009a\u00904±X%£\u0015W\u009e;Ëô_¿y\u00ad\u001bU@·*\u0094Y.±`jòo\u008aþÞ\u00188Z\u0014\u001a\u0011Ø\u0091û>\u0084Ë±\nÚÄ \u001bº\u0095ÓÎÆ\u0090F£¤ö\u0096>T\u0099c\u000b¥Î}³ùWiôÅ\u0012t\u0099¾;ûèìy\u001f5\u0001*ó[\u0018í@î%7²î}ý;1\u0098JÝWïì\\/æ-Õäm(#ª\u000eÊæXØ¬\u008f¬Êdõ®å\u0013Íô\u0082\u009b\u009a\u0001ö®;\u0000Zþ¹]2)\u0019{\r#¶½\u00816 fE~ù\u0084à`ØÈ³÷$(\u0095ï-q÷ð\u008câ\u0091\u0003¦%>ZÜ\u0019±FÊ \u0098göm¾8\u000fN\u0083\u0005Ñ¯æ0\u000b\u0098:Í<\u009f\u001b-{tqífÖ ÿÖ}\u0018fNÞÈ\u0088\u0012ßúY\u009cëw\u0088ûp\u00ad«Z\u0091õK ÿ\u0094\u0018¡X¨\u0093\u000bo£àÉZ\u0011P&9\u0080fMzã%¿ÝBì\u0018¹jÐÔÈóÞr\u0004þUÉ\u0003?\u0098\u00ad#\u00862Í\u0091ú§·8,RTt×¦U0®Ý\u000b!\u009b\u009díÍ\u000eú5w×9\u008cÿ±ä§Ö«^\u000e\u0014`}b%cv×\rð?¦è¤Hè\u008a[¡Ï\u0080í\u0084Úß"
         .length();
      char var16 = '8';
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var17.substring(++var23, var23 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var33;
                  if ((var23 += var16) >= var19) {
                     b = var20;
                     c = new ConcurrentHashMap();
                     j = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "Oab©°ùÓ\u0014_\u001a\u0014\u009bò`2I";
                     int var5 = "Oab©°ùÓ\u0014_\u001a\u0014\u009bò`2I".length();
                     byte var2 = 0;

                     do {
                        var10001 = var2;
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
                        byte var38 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     f = var6;
                     h = new ConcurrentHashMap();
                     return;
                  }

                  var16 = var17.charAt(var23);
                  break;
               default:
                  var20[var18++] = var33;
                  if ((var23 += var16) < var19) {
                     var16 = var17.charAt(var23);
                     continue label45;
                  }

                  var17 = "½f\u0015Ïàä\u0096ß\u0018t5\u0089àú\u008cà\\Óík\u009a(Ìí\u0018¬êãÇ\fJ\u001fM3\u009cU$nò\u0003ý,g\u0096\u0094ßå³\u0006";
                  var19 = "½f\u0015Ïàä\u0096ß\u0018t5\u0089àú\u008cà\\Óík\u009a(Ìí\u0018¬êãÇ\fJ\u001fM3\u009cU$nò\u0003ý,g\u0096\u0094ßå³\u0006".length();
                  var16 = 24;
                  var23 = -1;
            }

            var24 = var17.substring(++var23, var23 + var16);
            var10001 = 0;
         }
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 10523;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])e.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/HR", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = b[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = c.putIfAbsent(var10, var13);
      if (var10000 == null) {
         var10000 = var13;
      }

      return (String)var10000;
   }

   private static String a(int var0, long var1, String var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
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
         throw new RuntimeException("a/HR" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 32254;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = h.get(var14);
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
      long var5 = f[var3];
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
         throw new RuntimeException("a/HR", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = h.putIfAbsent(var14, var17);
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

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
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
         throw new RuntimeException("a/HR" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (m[var4] != null) {
         return var4;
      }

      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 26;
         case 1 -> 18;
         case 2 -> 27;
         case 3 -> 21;
         case 4 -> 2;
         case 5 -> 61;
         case 6 -> 23;
         case 7 -> 49;
         case 8 -> 28;
         case 9 -> 38;
         case 10 -> 4;
         case 11 -> 8;
         case 12 -> 32;
         case 13 -> 9;
         case 14 -> 52;
         case 15 -> 33;
         case 16 -> 20;
         case 17 -> 37;
         case 18 -> 14;
         case 19 -> 42;
         case 20 -> 11;
         case 21 -> 51;
         case 22 -> 13;
         case 23 -> 57;
         case 24 -> 12;
         case 25 -> 31;
         case 26 -> 58;
         case 27 -> 48;
         case 28 -> 40;
         case 29 -> 0;
         case 30 -> 53;
         case 31 -> 62;
         case 32 -> 22;
         case 33 -> 35;
         case 34 -> 30;
         case 35 -> 46;
         case 36 -> 63;
         case 37 -> 29;
         case 38 -> 54;
         case 39 -> 3;
         case 40 -> 50;
         case 41 -> 17;
         case 42 -> 56;
         case 43 -> 24;
         case 44 -> 10;
         case 45 -> 59;
         case 46 -> 34;
         case 47 -> 60;
         case 48 -> 19;
         case 49 -> 1;
         case 50 -> 43;
         case 51 -> 41;
         case 52 -> 7;
         case 53 -> 16;
         case 54 -> 45;
         case 55 -> 15;
         case 56 -> 39;
         case 57 -> 36;
         case 58 -> 47;
         case 59 -> 55;
         case 60 -> 6;
         case 61 -> 44;
         case 62 -> 5;
         default -> 25;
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

      m[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      l[0] = "^Gi\b";
      l[1] = int.class;
      m[1] = "java/lang/Integer";
      l[2] = "5G,I";
      l[3] = "B\u00178t }I\u0018);G}D\u0013)tbPZ\u0011;xk\u007f\\36vka\\\u001f!{";
      l[4] = "2AM7i>GaF8xq&oM3|+R";
      l[5] = "0\u000bkI";
      l[6] = "H,i9O";
      l[7] = "g\u0017+\u0007n\u0013l\u0018:H\u000f\u001dg\u0013>\u0012";
      l[8] = boolean.class;
      m[8] = "java/lang/Boolean";
      l[9] = "\u0015]\fPhj`}\u0007_y%\u0001s\fT}\u007fu";
      l[10] = "g'\u001e";
      l[11] = "f|r8C";
      l[12] = "Go\\\u0005l}2OW\n}2SA\\\u0001yh'";
      l[13] = void.class;
      m[13] = "java/lang/Void";
      l[14] = "PeSU";
      l[15] = "O\"Fi\u0019j\u0006%\u0010ary\u000e?\u0001v\b}\u00155\u0002\u001bM>\u0015*@xNe\u001f?y";
      l[16] = "\f\u0004\fi\u001a\u0004\u000f_\u0006|#\nJF\u0004\u007fXg\u000e\u0004\u0015|A\u0005_T\r!#Y\f\u0001RyB\bRPP\u001b";
      l[17] = "LC;\u001bg/\u0017J-NX0u\u001e-\u001a*\"\u001eW*L\"I";
      l[18] = "\u0007$D$mI\u0001yYF\u001e\"\u0011$E+f\u0012\u0013v\u000bF;A\u0014%\u0001-=\u001c\tG";
      l[19] = "\u001d\u001e(v.jF\u0017>#\u0011e$Bz9v5B\u0017:uv\f\u001eF5/(jK\u0006y/\u0011";
      l[20] = "I<\u0011\"h!\u00125\u0007wW\u0001pj\u001a|:>Id\u0019|kGK Bn<,\u0002'\u0014fW";
      l[21] = "Kv\u001fF'v\u0010\u007f\t\u0013\u0018jr+\tGj{\u0019b\u000e\u0011b\u0010";
      l[22] = "!O\u0004\u000e7]\u007fY\u0002\r\tx\u001dN\n\u0013d\u0006-LX]\t";
      l[23] = "\u0016/Z\u001d%4H9\\\u001e\u001b:*.T\u0000vo\u001a,\u0006N\u001bo\u0016lN\u0015b4\u0011$\\~";
      l[24] = "#6[l<% mQy\u0005\u001f\u001c6\u0005\u007fw\u007f\u007f5^ub";
      l[25] = "!\u0019\u0004\u007fq2!\u000b\u001cr\u0012\u001cHN@&-7)\u001f\u001ew/U";
      l[26] = "e)L-p\u001c> ZxO+\\\u007fGs\"\u0003eqDsszms\u0018j$\u00036tPxO";
      l[27] = "\u0019wu?\u0015LB~cj*z *c>XAKcdhP*";
      l[28] = "#Ji;\u0010d%\u0017tYO\u000f5Jh4\u001b?7\u0018&Y";
      l[29] = "H\u001b|\u0006\u0017N\u001e\u001faAlyx\u0018w\u0000\u001eI\u0013QpV\u0016\"\u0014@r]VI\u0012\u001do?";
      l[30] = "\n.:\u0005M?Q',Pr\u00143s,\u0004\u00002X:+R\bY";
      l[31] = "P\u0002r\u00016\u0016\u000b\u000bdT\t.iY!Gn\u0012\u000b\bq_3pW[$\u0000k\u0011\u0006\u0005u\u0002\t";
      l[32] = "\u0007& \u0000#)\\/6U\u001c\u0013>p+^q6\u0007~(^ O\u0005:sLw$L=%D\u001c";
      l[33] = ">/<ySX`9:zmS\u0002.2d\u0000\u00032,`*m";
      l[34] = "x\u0015_A#d#\u001cI\u0014\u001cgAHI@ni*\u0001N\u0016f\u0002";
      l[35] = "`sa*GPf.|H9;`sa*GPf.|";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = l[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(m[var4], false, HR.class.getClassLoader());
            l[var4] = var5;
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
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = m[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            l[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  l[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(529560080970662L, 0L);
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
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = m[var4];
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
            l[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(529560080970662L, 0L);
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
                  l[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(529560080970662L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 238 && var8 != 213 && var8 != 250 && var8 != 'I') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)l[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'K') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'd') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)l[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 238) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 213) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 250) {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/HR" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
