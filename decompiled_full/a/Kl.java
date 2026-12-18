package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.IdentityHashMap;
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

public class Kl {
   private final Map<CPS, Map<yZ, yR>> G = new EnumMap<>(CPS.class);
   private Map<String, TN> B = new HashMap<>();
   private final Map<String, String> J = new HashMap<>();
   private long h;
   private static int f;
   private static final long a = odd.Uq(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final ConcurrentMap g;
   private static final Map i;
   private static final long j;
   private static final Object[] k = new Object[11];
   private static final String[] l = new String[11];

   public yR B(yZ var1) {
      return this.G(var1, CPS.T);
   }

   public yR G(yZ var1, CPS var2) {
      Objects.requireNonNull(var1, null);
      Objects.requireNonNull(var2, null);
      Map var3 = this.G.computeIfAbsent(var2, var0 -> new IdentityHashMap<>());
      return var3.computeIfAbsent(var1, var2x -> this.w(var2, (var1xx, var3x) -> var2x));
   }

   public yR w(CPS var1, TN var2) {
      long var3 = a ^ 61319111280717L;
      int var10000 = c<"Ó">(-3464104714070415046L, var3);
      Objects.requireNonNull(var1, null);
      Objects.requireNonNull(var2, null);
      int var5 = var10000;
      String var6 = a<"w">(29711, 6534782511340458409L ^ var3) + this.h++;

      try {
         this.B.put(var6, var2);
         yR var9 = new yR(var6, var1);
         if (c<"Ó">(-3463963251243714110L, var3)) {
            c<"Ó">(++var5, -3463604933655213630L, var3);
         }

         return var9;
      } catch (Pl var7) {
         throw c<"Ó">(var7, -3464036929088713564L, var3);
      }
   }

   public @Nullable yZ j(yR param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Kl.a J
      // 03: ldc2_w 110024149559336
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 31444860133650
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -5798291294944835233
      // 14: lload 2
      // 15: invokedynamic Ó (JJ)I bsm=a/Kl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: aload 0
      // 1b: getfield a/Kl.B Ljava/util/Map;
      // 1e: aload 1
      // 1f: invokevirtual a/yR.jX ()Ljava/lang/String;
      // 22: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 27: checkcast a/TN
      // 2a: astore 7
      // 2c: istore 6
      // 2e: aload 7
      // 30: iload 6
      // 32: ifeq 47
      // 35: ifnull 4f
      // 38: goto 45
      // 3b: ldc2_w -5798359162193417023
      // 3e: lload 2
      // 3f: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Kl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: aload 7
      // 47: dconst_0
      // 48: bipush 1
      // 49: invokeinterface a/TN.t (DZ)La/yZ; 4
      // 4e: areturn
      // 4f: aload 1
      // 50: invokevirtual a/yR.jX ()Ljava/lang/String;
      // 53: bipush 68
      // 55: ldc2_w 4870223587475260805
      // 58: lload 2
      // 59: lxor
      // 5a: invokedynamic w (IJ)Ljava/lang/String; bsm=a/Kl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: iload 6
      // 61: ifeq a4
      // 64: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 67: ifeq 93
      // 6a: goto 77
      // 6d: ldc2_w -5798359162193417023
      // 70: lload 2
      // 71: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Kl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: athrow
      // 77: invokestatic a/ia.N ()La/ia;
      // 7a: invokeinterface a/ia.s ()La/HD; 1
      // 7f: aload 1
      // 80: invokevirtual a/yR.jX ()Ljava/lang/String;
      // 83: invokeinterface a/HD.N (Ljava/lang/String;)La/yZ; 2
      // 88: areturn
      // 89: ldc2_w -5798359162193417023
      // 8c: lload 2
      // 8d: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Kl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: athrow
      // 93: aload 1
      // 94: invokevirtual a/yR.jX ()Ljava/lang/String;
      // 97: sipush 1036
      // 9a: ldc2_w 3688776862486462926
      // 9d: lload 2
      // 9e: lxor
      // 9f: invokedynamic w (IJ)Ljava/lang/String; bsm=a/Kl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // a7: ifeq e0
      // aa: invokestatic a/ia.N ()La/ia;
      // ad: invokeinterface a/ia.K ()La/pX; 1
      // b2: aload 0
      // b3: aload 1
      // b4: invokevirtual a/yR.jX ()Ljava/lang/String;
      // b7: lload 4
      // b9: dup2_x1
      // ba: pop2
      // bb: bipush 2
      // bc: anewarray 4
      // bf: dup_x1
      // c0: swap
      // c1: bipush 1
      // c2: swap
      // c3: aastore
      // c4: dup_x2
      // c5: dup_x2
      // c6: pop
      // c7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // ca: bipush 0
      // cb: swap
      // cc: aastore
      // cd: invokevirtual a/Kl.V ([Ljava/lang/Object;)Ljava/lang/String;
      // d0: invokeinterface a/pX.n (Ljava/lang/String;)La/yZ; 2
      // d5: areturn
      // d6: ldc2_w -5798359162193417023
      // d9: lload 2
      // da: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Kl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // df: athrow
      // e0: invokestatic a/ia.N ()La/ia;
      // e3: invokeinterface a/ia.K ()La/pX; 1
      // e8: aload 1
      // e9: invokevirtual a/yR.jX ()Ljava/lang/String;
      // ec: invokeinterface a/pX.c (Ljava/lang/String;)La/yZ; 2
      // f1: areturn
      // try (21 -> 25): 26 a/Pl
      // try (35 -> 46): 47 a/Pl
      // try (44 -> 57): 57 a/Pl
      // try (68 -> 95): 95 a/Pl
   }

   public yZ q(pD param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Kl.a J
      // 003: ldc2_w 58984257624330
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 84855573909552
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: aload 1
      // 012: dup
      // 013: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 016: pop
      // 017: astore 11
      // 019: ldc2_w 6821270616234145917
      // 01c: lload 2
      // 01d: invokedynamic Ó (JJ)I bsm=a/Kl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: bipush 0
      // 023: istore 12
      // 025: istore 6
      // 027: aload 11
      // 029: iload 6
      // 02b: ifeq 06d
      // 02e: iload 12
      // 030: invokedynamic typeSwitch (La/pD;I)I bsm=java/lang/runtime/SwitchBootstraps.typeSwitch (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ a/CPb, a/C3, a/RO, a/DT ]
      // 035: tableswitch 166 0 3 41 79 104 133
      // 054: ldc2_w 6821342262383123939
      // 057: lload 2
      // 058: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Kl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: athrow
      // 05e: aload 11
      // 060: goto 06d
      // 063: ldc2_w 6821342262383123939
      // 066: lload 2
      // 067: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Kl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: athrow
      // 06d: checkcast a/CPb
      // 070: astore 13
      // 072: iload 6
      // 074: aload 13
      // 076: invokevirtual a/CPb.Y5 ()La/yR;
      // 079: astore 7
      // 07b: dconst_0
      // 07c: dstore 8
      // 07e: bipush 0
      // 07f: istore 10
      // 081: ifne 0e7
      // 084: aload 11
      // 086: checkcast a/C3
      // 089: astore 14
      // 08b: iload 6
      // 08d: aload 14
      // 08f: invokevirtual a/C3.fS ()La/yR;
      // 092: astore 7
      // 094: dconst_0
      // 095: dstore 8
      // 097: bipush 1
      // 098: istore 10
      // 09a: ifne 0e7
      // 09d: aload 11
      // 09f: checkcast a/RO
      // 0a2: astore 15
      // 0a4: iload 6
      // 0a6: aload 15
      // 0a8: invokevirtual a/RO.sE ()La/yR;
      // 0ab: astore 7
      // 0ad: aload 15
      // 0af: invokevirtual a/RO.L3 ()D
      // 0b2: dstore 8
      // 0b4: bipush 1
      // 0b5: istore 10
      // 0b7: ifne 0e7
      // 0ba: aload 11
      // 0bc: checkcast a/DT
      // 0bf: astore 16
      // 0c1: iload 6
      // 0c3: aload 16
      // 0c5: invokevirtual a/DT.zw ()La/yR;
      // 0c8: astore 7
      // 0ca: aload 16
      // 0cc: invokevirtual a/DT.aO ()D
      // 0cf: dstore 8
      // 0d1: aload 16
      // 0d3: invokevirtual a/DT.s9 ()Z
      // 0d6: istore 10
      // 0d8: ifne 0e7
      // 0db: aconst_null
      // 0dc: areturn
      // 0dd: ldc2_w 6821342262383123939
      // 0e0: lload 2
      // 0e1: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Kl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: athrow
      // 0e7: aload 0
      // 0e8: getfield a/Kl.B Ljava/util/Map;
      // 0eb: aload 7
      // 0ed: invokevirtual a/yR.jX ()Ljava/lang/String;
      // 0f0: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 0f5: checkcast a/TN
      // 0f8: astore 11
      // 0fa: aload 11
      // 0fc: iload 6
      // 0fe: ifeq 113
      // 101: ifnull 11d
      // 104: goto 111
      // 107: ldc2_w 6821342262383123939
      // 10a: lload 2
      // 10b: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Kl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: athrow
      // 111: aload 11
      // 113: dload 8
      // 115: iload 10
      // 117: invokeinterface a/TN.t (DZ)La/yZ; 4
      // 11c: areturn
      // 11d: aload 7
      // 11f: invokevirtual a/yR.jX ()Ljava/lang/String;
      // 122: bipush 68
      // 124: ldc2_w 4870312289717318823
      // 127: lload 2
      // 128: lxor
      // 129: invokedynamic w (IJ)Ljava/lang/String; bsm=a/Kl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 131: dup
      // 132: istore 17
      // 134: iload 6
      // 136: ifeq 17d
      // 139: ifeq 160
      // 13c: goto 149
      // 13f: ldc2_w 6821342262383123939
      // 142: lload 2
      // 143: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Kl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: athrow
      // 149: iload 17
      // 14b: sipush 5006
      // 14e: ldc2_w 2939636875866425852
      // 151: lload 2
      // 152: lxor
      // 153: invokedynamic g (IJ)I bsm=a/Kl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: ixor
      // 159: istore 18
      // 15b: iload 6
      // 15d: ifne 267
      // 160: iload 17
      // 162: sipush 20852
      // 165: ldc2_w 4740886301134260999
      // 168: lload 2
      // 169: lxor
      // 16a: invokedynamic g (IJ)I bsm=a/Kl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: ixor
      // 170: goto 17d
      // 173: ldc2_w 6821342262383123939
      // 176: lload 2
      // 177: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Kl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: athrow
      // 17d: istore 18
      // 17f: iload 6
      // 181: ifne 267
      // 184: invokestatic a/ia.N ()La/ia;
      // 187: invokeinterface a/ia.s ()La/HD; 1
      // 18c: aload 7
      // 18e: invokevirtual a/yR.jX ()Ljava/lang/String;
      // 191: invokeinterface a/HD.N (Ljava/lang/String;)La/yZ; 2
      // 196: areturn
      // 197: ldc2_w 6821342262383123939
      // 19a: lload 2
      // 19b: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Kl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0: athrow
      // 1a1: aload 7
      // 1a3: invokevirtual a/yR.jX ()Ljava/lang/String;
      // 1a6: sipush 1036
      // 1a9: ldc2_w 3688864494476292332
      // 1ac: lload 2
      // 1ad: lxor
      // 1ae: invokedynamic w (IJ)Ljava/lang/String; bsm=a/Kl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 1b6: dup
      // 1b7: iload 6
      // 1b9: ifeq 1f4
      // 1bc: istore 17
      // 1be: ifeq 1d8
      // 1c1: iload 17
      // 1c3: sipush 28983
      // 1c6: ldc2_w 3251170861843196743
      // 1c9: lload 2
      // 1ca: lxor
      // 1cb: invokedynamic g (IJ)I bsm=a/Kl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: ixor
      // 1d1: istore 18
      // 1d3: iload 6
      // 1d5: ifne 267
      // 1d8: iload 17
      // 1da: sipush 2311
      // 1dd: ldc2_w 1212410256850506614
      // 1e0: lload 2
      // 1e1: lxor
      // 1e2: invokedynamic g (IJ)I bsm=a/Kl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e7: goto 1f4
      // 1ea: ldc2_w 6821342262383123939
      // 1ed: lload 2
      // 1ee: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Kl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: athrow
      // 1f4: ixor
      // 1f5: istore 18
      // 1f7: iload 6
      // 1f9: ifne 267
      // 1fc: invokestatic a/ia.N ()La/ia;
      // 1ff: invokeinterface a/ia.K ()La/pX; 1
      // 204: aload 0
      // 205: aload 7
      // 207: invokevirtual a/yR.jX ()Ljava/lang/String;
      // 20a: lload 4
      // 20c: dup2_x1
      // 20d: pop2
      // 20e: bipush 2
      // 20f: anewarray 4
      // 212: dup_x1
      // 213: swap
      // 214: bipush 1
      // 215: swap
      // 216: aastore
      // 217: dup_x2
      // 218: dup_x2
      // 219: pop
      // 21a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 21d: bipush 0
      // 21e: swap
      // 21f: aastore
      // 220: invokevirtual a/Kl.V ([Ljava/lang/Object;)Ljava/lang/String;
      // 223: invokeinterface a/pX.n (Ljava/lang/String;)La/yZ; 2
      // 228: areturn
      // 229: invokestatic a/ia.N ()La/ia;
      // 22c: invokeinterface a/ia.K ()La/pX; 1
      // 231: aload 7
      // 233: invokevirtual a/yR.jX ()Ljava/lang/String;
      // 236: invokeinterface a/pX.c (Ljava/lang/String;)La/yZ; 2
      // 23b: astore 12
      // 23d: aload 12
      // 23f: iload 6
      // 241: ifeq 256
      // 244: ifnull 259
      // 247: goto 254
      // 24a: ldc2_w 6821342262383123939
      // 24d: lload 2
      // 24e: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/Kl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 253: athrow
      // 254: aload 12
      // 256: goto 266
      // 259: invokestatic a/ia.N ()La/ia;
      // 25c: invokeinterface a/ia.K ()La/pX; 1
      // 261: invokeinterface a/pX.E ()La/yZ; 1
      // 266: areturn
      // 267: iload 18
      // 269: iload 17
      // 26b: ixor
      // 26c: sipush 2311
      // 26f: ldc2_w 1212410256850506614
      // 272: lload 2
      // 273: lxor
      // 274: invokedynamic g (IJ)I bsm=a/Kl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 279: ixor
      // 27a: tableswitch 30 0 3 -81 -246 -126 -217
      // 298: aconst_null
      // 299: athrow
      // try (21 -> 27): 27 a/Pl
      // try (24 -> 32): 33 a/Pl
      // try (86 -> 89): 89 a/Pl
      // try (100 -> 104): 105 a/Pl
      // try (124 -> 127): 128 a/Pl
      // try (140 -> 149): 150 a/Pl
      // try (155 -> 163): 163 a/Pl
      // try (188 -> 196): 197 a/Pl
      // try (236 -> 240): 241 a/Pl
   }

   private String V(Object[] var1) {
      long var3 = (Long)var1[0];
      String var2 = (String)var1[1];
      var3 = a ^ var3;
      long var5 = var3 ^ 35729651118708L;
      return this.J.computeIfAbsent(var2, var2x -> {
         var5 = a ^ var5;
         return var2x.substring(a<"w">(1036, 3688755840341365416L ^ var5).length());
      });
   }

   public void l() {
      long var1 = a ^ 31413176317014L;
      this.G.clear();
      this.B.clear();
      this.J.clear();
      this.h = j;
   }

   public static void E(int var0) {
      f = var0;
   }

   public static int F() {
      return f;
   }

   public static int n() {
      int var0 = F();
      return var0 == 0 ? 70 : 0;
   }

   static {
      long var25 = a ^ 59354005056529L;
      a();
      c<"Ó">(0, 7760493353053679006L, var25);
      Cipher var16;
      Cipher var10000 = var16 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var17 = 1; var17 < 8; var17++) {
         var10003[var17] = (byte)(var25 << var17 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var23 = new String[3];
      int var21 = 0;
      String var20 = "¡±è¹\u008b\u0096ÖP\u001cÃ\f^\\ô>¤Ì¾èx\u008cTá\\ \u0086J\b©òèF\u0098Ê»\u0012Î¾U¯baÞën\t\u0083ES\u008f§7áÛh\u0004o \tBJ&\u001eß\u0017\u001c\u0015\u0082Â\u001eL\t´oõÑ¶ð\u008c¬C\u0012ð\u009bÂlü´²:";
      int var22 = "¡±è¹\u008b\u0096ÖP\u001cÃ\f^\\ô>¤Ì¾èx\u008cTá\\ \u0086J\b©òèF\u0098Ê»\u0012Î¾U¯baÞën\t\u0083ES\u008f§7áÛh\u0004o \tBJ&\u001eß\u0017\u001c\u0015\u0082Â\u001eL\t´oõÑ¶ð\u008c¬C\u0012ð\u009bÂlü´²:"
         .length();
      char var19 = 24;
      int var18 = -1;

      while (true) {
         byte[] var24 = var16.doFinal(var20.substring(++var18, var18 + var19).getBytes("ISO-8859-1"));
         String var37 = a(var24).intern();
         int var10001 = -1;
         var23[var21++] = var37;
         if ((var18 += var19) >= var22) {
            b = var23;
            c = new ConcurrentHashMap();
            i = new HashMap(13);
            Cipher var5;
            var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var6 = 1; var6 < 8; var6++) {
               var10003[var6] = (byte)(var25 << var6 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var11 = new long[4];
            int var8 = 0;
            String var9 = "ô\u0086Òz5)ùªØÒóÇ, \u0084\u0017";
            int var10 = "ô\u0086Òz5)ùªØÒóÇ, \u0084\u0017".length();
            byte var7 = 0;

            label42:
            while (true) {
               var10001 = var7;
               var7 += 8;
               byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
               long[] var30 = var11;
               var10001 = var8++;
               long var40 = (var12[0] & 255L) << 56
                  | (var12[1] & 255L) << 48
                  | (var12[2] & 255L) << 40
                  | (var12[3] & 255L) << 32
                  | (var12[4] & 255L) << 24
                  | (var12[5] & 255L) << 16
                  | (var12[6] & 255L) << 8
                  | var12[7] & 255L;
               byte var45 = -1;

               while (true) {
                  long var13 = var40;
                  byte[] var15 = var5.doFinal(
                     new byte[]{
                        (byte)(var13 >>> 56),
                        (byte)(var13 >>> 48),
                        (byte)(var13 >>> 40),
                        (byte)(var13 >>> 32),
                        (byte)(var13 >>> 24),
                        (byte)(var13 >>> 16),
                        (byte)(var13 >>> 8),
                        (byte)var13
                     }
                  );
                  long var48 = (var15[0] & 255L) << 56
                     | (var15[1] & 255L) << 48
                     | (var15[2] & 255L) << 40
                     | (var15[3] & 255L) << 32
                     | (var15[4] & 255L) << 24
                     | (var15[5] & 255L) << 16
                     | (var15[6] & 255L) << 8
                     | var15[7] & 255L;
                  switch (var45) {
                     case 0:
                        var30[var10001] = var48;
                        if (var7 >= var10) {
                           e = var11;
                           g = new ConcurrentHashMap();
                           Cipher var0;
                           var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                           var10002 = SecretKeyFactory.getInstance("DES");
                           var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                           for (int var1 = 1; var1 < 8; var1++) {
                              var10003[var1] = (byte)(var25 << var1 * 8 >>> 56);
                           }

                           var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                           long var2 = -1478487395817558466L;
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
                           long var43 = (var4[0] & 255L) << 56
                              | (var4[1] & 255L) << 48
                              | (var4[2] & 255L) << 40
                              | (var4[3] & 255L) << 32
                              | (var4[4] & 255L) << 24
                              | (var4[5] & 255L) << 16
                              | (var4[6] & 255L) << 8
                              | var4[7] & 255L;
                           byte var36 = -1;
                           j = var43;
                           return;
                        }
                        break;
                     default:
                        var30[var10001] = var48;
                        if (var7 < var10) {
                           continue label42;
                        }

                        var9 = "5\u0002ÆÇ\u001fP\u008c[JYI\u009fÐf=\u009b";
                        var10 = "5\u0002ÆÇ\u001fP\u008c[JYI\u009fÐf=\u009b".length();
                        var7 = 0;
                  }

                  byte var35 = var7;
                  var7 += 8;
                  var12 = var9.substring(var35, var7).getBytes("ISO-8859-1");
                  var30 = var11;
                  var10001 = var8++;
                  var40 = (var12[0] & 255L) << 56
                     | (var12[1] & 255L) << 48
                     | (var12[2] & 255L) << 40
                     | (var12[3] & 255L) << 32
                     | (var12[4] & 255L) << 24
                     | (var12[5] & 255L) << 16
                     | (var12[6] & 255L) << 8
                     | var12[7] & 255L;
                  var45 = 0;
               }
            }
         }

         var19 = var20.charAt(var18);
      }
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 10825;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])d.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/Kl", var11);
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
         throw new RuntimeException("a/Kl" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 1242;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = g.get(var14);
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
      long var5 = e[var3];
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
      Object[] var9 = (Object[])i.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            i.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/Kl", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = g.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/Kl" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 31;
         case 1 -> 20;
         case 2 -> 9;
         case 3 -> 39;
         case 4 -> 34;
         case 5 -> 25;
         case 6 -> 40;
         case 7 -> 50;
         case 8 -> 0;
         case 9 -> 29;
         case 10 -> 52;
         case 11 -> 57;
         case 12 -> 62;
         case 13 -> 59;
         case 14 -> 3;
         case 15 -> 46;
         case 16 -> 28;
         case 17 -> 14;
         case 18 -> 16;
         case 19 -> 19;
         case 20 -> 61;
         case 21 -> 35;
         case 22 -> 32;
         case 23 -> 51;
         case 24 -> 1;
         case 25 -> 5;
         case 26 -> 6;
         case 27 -> 33;
         case 28 -> 43;
         case 29 -> 22;
         case 30 -> 13;
         case 31 -> 47;
         case 32 -> 63;
         case 33 -> 44;
         case 34 -> 41;
         case 35 -> 18;
         case 36 -> 30;
         case 37 -> 49;
         case 38 -> 56;
         case 39 -> 26;
         case 40 -> 24;
         case 41 -> 27;
         case 42 -> 23;
         case 43 -> 60;
         case 44 -> 17;
         case 45 -> 55;
         case 46 -> 2;
         case 47 -> 12;
         case 48 -> 53;
         case 49 -> 8;
         case 50 -> 45;
         case 51 -> 54;
         case 52 -> 15;
         case 53 -> 36;
         case 54 -> 7;
         case 55 -> 58;
         case 56 -> 42;
         case 57 -> 11;
         case 58 -> 48;
         case 59 -> 37;
         case 60 -> 4;
         case 61 -> 21;
         case 62 -> 38;
         default -> 10;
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
      k[0] = "^K'W";
      k[1] = int.class;
      l[1] = "java/lang/Integer";
      k[2] = void.class;
      l[2] = "java/lang/Void";
      k[3] = "78]G";
      k[4] = "\u0007{;-";
      k[5] = boolean.class;
      l[5] = "java/lang/Boolean";
      k[6] = "]\n\u0015 @\fV\u0005\u0004o!\u0002]\u000e\u00005";
      k[7] = "4dc\u00053\u0001-~eb\u0017{(`;\u000e:\u0001*17b`Ceh6S7B+1Y";
      k[8] = "A\u00003\u007fUNX\u001a5\u0018Z4]\u0004kt\\N_Ug\u0018";
      k[9] = "~\u0011#\u007f\u0002Zg\u000b%\u0018\u0002 %\u0018szROuO)|k\u001as\u001e{!\u0004J$D}\u0018";
      k[10] = "\u001a2a\u000e\u0003HZs#\u00003\u0014!7e\u0003JISk9\u0014Zt";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4], false, Kl.class.getClassLoader());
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
            var12 = b(434312488586121L, 0L);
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
            var23 = b(434312488586121L, 0L);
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
            var23 = b(434312488586121L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'O' && var8 != 253 && var8 != 165 && var8 != 'Z') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)k[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == '$') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 211) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)k[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'O') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 253) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 165) {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Kl" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
