package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class cz {
   private static final int Z;
   private final Lc C;
   private final ArrayDeque<mz> s = new ArrayDeque<>(5);
   private static final long a = odd.gk(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[56];
   private static final String[] c = new String[56];

   public cz(Lc var1) {
      this.C = var1;
   }

   public void Z() {
      this.s.clear();
   }

   public void t(na param1, mz param2, boolean param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/cz.a J
      // 03: ldc2_w 117870558828074
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w 2708185865487671830
      // 0c: lload 4
      // 0e: invokedynamic ¤ (JJ)Z bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: istore 6
      // 15: iload 3
      // 16: ifne 30
      // 19: aload 0
      // 1a: ldc2_w 2707000821956324287
      // 1d: lload 4
      // 1f: invokedynamic a (Ljava/lang/Object;JJ)V bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: return
      // 25: ldc2_w 2706843874164895103
      // 28: lload 4
      // 2a: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: aload 1
      // 31: ifnull 59
      // 34: aload 2
      // 35: iload 6
      // 37: ifeq 65
      // 3a: goto 48
      // 3d: ldc2_w 2706843874164895103
      // 40: lload 4
      // 42: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: ifnonnull 5a
      // 4b: goto 59
      // 4e: ldc2_w 2706843874164895103
      // 51: lload 4
      // 53: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: return
      // 5a: aload 1
      // 5b: ldc2_w 2709720120543801924
      // 5e: lload 4
      // 60: invokedynamic a (Ljava/lang/Object;JJ)La/mz; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: ldc2_w 2709582590073884013
      // 68: lload 4
      // 6a: invokedynamic Õ (Ljava/lang/Object;JJ)D bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: aload 1
      // 70: ldc2_w 2709720120543801924
      // 73: lload 4
      // 75: invokedynamic a (Ljava/lang/Object;JJ)La/mz; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: ldc2_w 2706905971777529098
      // 7d: lload 4
      // 7f: invokedynamic Õ (Ljava/lang/Object;JJ)D bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: invokestatic java/lang/Math.atan2 (DD)D
      // 87: d2f
      // 88: fstore 7
      // 8a: ldc2_w 2709793868611016165
      // 8d: lload 4
      // 8f: invokedynamic Û (JJ)La/mx; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: ldc2_w 2708794009045779690
      // 97: lload 4
      // 99: invokedynamic a (Ljava/lang/Object;JJ)La/z1; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e: ldc2_w 2708545161423634677
      // a1: lload 4
      // a3: invokedynamic a (Ljava/lang/Object;JJ)La/mz; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: aload 2
      // a9: ldc2_w 2709622738352535569
      // ac: lload 4
      // ae: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mz; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: fload 7
      // b5: ldc2_w 2707050043336960012
      // b8: lload 4
      // ba: invokedynamic a (Ljava/lang/Object;FJJ)La/mz; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf: astore 8
      // c1: aload 0
      // c2: getfield a/cz.s Ljava/util/ArrayDeque;
      // c5: aload 8
      // c7: invokevirtual java/util/ArrayDeque.addLast (Ljava/lang/Object;)V
      // ca: aload 0
      // cb: iload 6
      // cd: ifeq fd
      // d0: getfield a/cz.s Ljava/util/ArrayDeque;
      // d3: invokevirtual java/util/ArrayDeque.size ()I
      // d6: bipush 4
      // d7: if_icmple fe
      // da: goto e8
      // dd: ldc2_w 2706843874164895103
      // e0: lload 4
      // e2: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e7: athrow
      // e8: aload 0
      // e9: getfield a/cz.s Ljava/util/ArrayDeque;
      // ec: invokevirtual java/util/ArrayDeque.removeFirst ()Ljava/lang/Object;
      // ef: goto fd
      // f2: ldc2_w 2706843874164895103
      // f5: lload 4
      // f7: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // fc: athrow
      // fd: pop
      // fe: return
      // try (8 -> 15): 15 a/Pl
      // try (19 -> 24): 25 a/Pl
      // try (21 -> 30): 31 a/Pl
      // try (71 -> 82): 83 a/Pl
      // try (78 -> 90): 91 a/Pl
   }

   public @Nullable mz g() {
      long var1 = a ^ 98610681423173L;
      boolean var3 = a<"¤">(-2956674017340426070L, var1);

      try {
         if (this.s.isEmpty()) {
            return null;
         }
      } catch (Pl var7) {
         throw a<"¤">(var7, -2954477126257959408L, var1);
      }

      mz var4 = a<"Û">(-2956239984162598366L, var1);
      Iterator var5 = this.s.iterator();

      mz var10000;
      while (true) {
         if (var5.hasNext()) {
            var10000 = (mz)var5.next();
            if (var3) {
               break;
            }

            mz var6 = var10000;
            var4 = a<"a">(var4, var6, -2956015208613166445L, var1);
            if (!var3) {
               continue;
            }
         }

         var10000 = a<"a">(var4, 1.0 / this.s.size(), -2955500117445219402L, var1);
         break;
      }

      return var10000;
   }

   public mz G(na param1, boolean param2, float param3, float param4, int param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/cz.a J
      // 003: ldc2_w 15346313679279
      // 006: lxor
      // 007: lstore 6
      // 009: lload 6
      // 00b: dup2
      // 00c: ldc2_w 110180015990530
      // 00f: lxor
      // 010: lstore 8
      // 012: dup2
      // 013: ldc2_w 36810967165455
      // 016: lxor
      // 017: lstore 10
      // 019: pop2
      // 01a: ldc2_w -6765078442066342848
      // 01d: lload 6
      // 01f: invokedynamic ¤ (JJ)Z bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: istore 12
      // 026: iload 2
      // 027: ifne 042
      // 02a: aload 0
      // 02b: ldc2_w -6767691838108259270
      // 02e: lload 6
      // 030: invokedynamic a (Ljava/lang/Object;JJ)V bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: aconst_null
      // 036: areturn
      // 037: ldc2_w -6767288530997548294
      // 03a: lload 6
      // 03c: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: athrow
      // 042: aload 1
      // 043: ifnonnull 053
      // 046: aconst_null
      // 047: areturn
      // 048: ldc2_w -6767288530997548294
      // 04b: lload 6
      // 04d: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: athrow
      // 053: ldc2_w -6768151351035197927
      // 056: lload 6
      // 058: invokedynamic ¤ (JJ)La/tS; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: fload 4
      // 05f: f2d
      // 060: ldc2_w -6768682541874628009
      // 063: lload 6
      // 065: invokedynamic ¤ (Ljava/lang/Object;DJJ)Z bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: ifeq 07a
      // 06d: aconst_null
      // 06e: areturn
      // 06f: ldc2_w -6767288530997548294
      // 072: lload 6
      // 074: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: athrow
      // 07a: aload 0
      // 07b: aload 1
      // 07c: ldc2_w -6768619656795039269
      // 07f: lload 6
      // 081: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mz; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: astore 13
      // 088: aload 13
      // 08a: iload 12
      // 08c: ifne 0cb
      // 08f: ifnonnull 0ad
      // 092: goto 0a0
      // 095: ldc2_w -6767288530997548294
      // 098: lload 6
      // 09a: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: athrow
      // 0a0: aconst_null
      // 0a1: areturn
      // 0a2: ldc2_w -6767288530997548294
      // 0a5: lload 6
      // 0a7: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: athrow
      // 0ad: ldc2_w -6764835533894069664
      // 0b0: lload 6
      // 0b2: invokedynamic Û (JJ)La/mx; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: ldc2_w -6768075666291440785
      // 0ba: lload 6
      // 0bc: invokedynamic a (Ljava/lang/Object;JJ)La/z1; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: ldc2_w -6767843989684435088
      // 0c4: lload 6
      // 0c6: invokedynamic a (Ljava/lang/Object;JJ)La/mz; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: astore 14
      // 0cd: aload 13
      // 0cf: aload 14
      // 0d1: ldc2_w -6764436048798253164
      // 0d4: lload 6
      // 0d6: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mz; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: astore 15
      // 0dd: aload 0
      // 0de: aload 13
      // 0e0: lload 8
      // 0e2: aload 15
      // 0e4: fload 3
      // 0e5: bipush 4
      // 0e6: anewarray 4
      // 0e9: dup_x1
      // 0ea: swap
      // 0eb: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0ee: bipush 3
      // 0ef: swap
      // 0f0: aastore
      // 0f1: dup_x1
      // 0f2: swap
      // 0f3: bipush 2
      // 0f4: swap
      // 0f5: aastore
      // 0f6: dup_x2
      // 0f7: dup_x2
      // 0f8: pop
      // 0f9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fc: bipush 1
      // 0fd: swap
      // 0fe: aastore
      // 0ff: dup_x1
      // 100: swap
      // 101: bipush 0
      // 102: swap
      // 103: aastore
      // 104: ldc2_w -6767401779205569056
      // 107: lload 6
      // 109: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mz; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: astore 16
      // 110: aload 0
      // 111: ldc2_w -6764576265169404884
      // 114: lload 6
      // 116: invokedynamic a (Ljava/lang/Object;JJ)La/mz; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: astore 17
      // 11d: aload 17
      // 11f: iload 12
      // 121: ifne 18f
      // 124: ifnonnull 184
      // 127: goto 135
      // 12a: ldc2_w -6767288530997548294
      // 12d: lload 6
      // 12f: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: athrow
      // 135: aload 0
      // 136: getfield a/cz.C La/Lc;
      // 139: bipush 0
      // 13a: anewarray 4
      // 13d: ldc2_w -6767485205898400553
      // 140: lload 6
      // 142: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)La/FK; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: astore 18
      // 149: aload 18
      // 14b: ifnonnull 15e
      // 14e: aload 16
      // 150: goto 183
      // 153: ldc2_w -6767288530997548294
      // 156: lload 6
      // 158: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: athrow
      // 15e: aload 16
      // 160: aload 18
      // 162: ldc2_w -6768393146159147464
      // 165: lload 6
      // 167: invokedynamic a (Ljava/lang/Object;JJ)D bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: dconst_0
      // 16d: aload 18
      // 16f: ldc2_w -6768282801120780530
      // 172: lload 6
      // 174: invokedynamic a (Ljava/lang/Object;JJ)D bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: ldc2_w -6768275897011222293
      // 17c: lload 6
      // 17e: invokedynamic a (Ljava/lang/Object;DDDJJ)La/mz; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: areturn
      // 184: aload 1
      // 185: ldc2_w -6764482707420908095
      // 188: lload 6
      // 18a: invokedynamic a (Ljava/lang/Object;JJ)La/mz; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: ldc2_w -6764624598933353752
      // 192: lload 6
      // 194: invokedynamic Õ (Ljava/lang/Object;JJ)D bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: aload 1
      // 19a: ldc2_w -6764482707420908095
      // 19d: lload 6
      // 19f: invokedynamic a (Ljava/lang/Object;JJ)La/mz; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: ldc2_w -6767297920766811505
      // 1a7: lload 6
      // 1a9: invokedynamic Õ (Ljava/lang/Object;JJ)D bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: invokestatic java/lang/Math.atan2 (DD)D
      // 1b1: d2f
      // 1b2: fstore 18
      // 1b4: aload 13
      // 1b6: aload 17
      // 1b8: fload 18
      // 1ba: fneg
      // 1bb: ldc2_w -6767721199564443767
      // 1be: lload 6
      // 1c0: invokedynamic a (Ljava/lang/Object;FJJ)La/mz; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: ldc2_w -6768827163144243591
      // 1c8: lload 6
      // 1ca: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mz; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: astore 19
      // 1d1: aload 16
      // 1d3: aload 19
      // 1d5: aload 0
      // 1d6: iload 5
      // 1d8: lload 10
      // 1da: bipush 2
      // 1db: anewarray 4
      // 1de: dup_x2
      // 1df: dup_x2
      // 1e0: pop
      // 1e1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e4: bipush 1
      // 1e5: swap
      // 1e6: aastore
      // 1e7: dup_x1
      // 1e8: swap
      // 1e9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1ec: bipush 0
      // 1ed: swap
      // 1ee: aastore
      // 1ef: ldc2_w -6767537036818100383
      // 1f2: lload 6
      // 1f4: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f9: ldc2_w -6767931816000309421
      // 1fc: lload 6
      // 1fe: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;DJJ)La/mz; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 203: areturn
      // try (18 -> 26): 26 a/Pl
      // try (30 -> 34): 34 a/Pl
      // try (38 -> 49): 49 a/Pl
      // try (59 -> 63): 64 a/Pl
      // try (62 -> 70): 70 a/Pl
      // try (129 -> 133): 134 a/Pl
      // try (146 -> 150): 150 a/Pl
   }

   public mz J(na param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/cz.a J
      // 003: ldc2_w 48539261672709
      // 006: lxor
      // 007: lstore 2
      // 008: aload 1
      // 009: ldc2_w -1246274181806580022
      // 00c: lload 2
      // 00d: invokedynamic Û (JJ)La/mx; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 012: ldc2_w -1245009064449306683
      // 015: lload 2
      // 016: invokedynamic a (Ljava/lang/Object;JJ)La/z1; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b: ldc2_w -1244708255306314790
      // 01e: lload 2
      // 01f: invokedynamic a (Ljava/lang/Object;JJ)La/mz; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: ldc2_w -1246169406320369330
      // 027: lload 2
      // 028: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mz; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: astore 5
      // 02f: aload 5
      // 031: dconst_0
      // 032: ldc2_w -0.1
      // 035: dconst_0
      // 036: ldc2_w -1245138378015472575
      // 039: lload 2
      // 03a: invokedynamic a (Ljava/lang/Object;DDDJJ)La/mz; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: astore 6
      // 041: ldc2_w -1244629962378794695
      // 044: lload 2
      // 045: invokedynamic ¤ (JJ)Z bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: aload 6
      // 04c: aload 1
      // 04d: ldc2_w -1245919292159477397
      // 050: lload 2
      // 051: invokedynamic a (Ljava/lang/Object;JJ)La/mz; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: ldc2_w -1246121010297656613
      // 059: lload 2
      // 05a: invokedynamic a (Ljava/lang/Object;JJ)La/mz; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: ldc2_w 3.0
      // 062: ldc2_w -1244258177422371850
      // 065: lload 2
      // 066: invokedynamic a (Ljava/lang/Object;DJJ)La/mz; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: ldc2_w -1244565392233989421
      // 06e: lload 2
      // 06f: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mz; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: astore 7
      // 076: aload 6
      // 078: aload 7
      // 07a: ldc2_w -1246316648737129018
      // 07d: lload 2
      // 07e: invokedynamic ¤ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/mz; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: astore 8
      // 085: istore 4
      // 087: aload 8
      // 089: ifnonnull 09a
      // 08c: aconst_null
      // 08d: goto 0d2
      // 090: ldc2_w -1243025108320082352
      // 093: lload 2
      // 094: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: athrow
      // 09a: new a/mz
      // 09d: dup
      // 09e: aload 8
      // 0a0: ldc2_w -1243103769540678107
      // 0a3: lload 2
      // 0a4: invokedynamic Õ (Ljava/lang/Object;JJ)D bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: ldc2_w -1246274181806580022
      // 0ac: lload 2
      // 0ad: invokedynamic Û (JJ)La/mx; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: ldc2_w -1245009064449306683
      // 0b5: lload 2
      // 0b6: invokedynamic a (Ljava/lang/Object;JJ)La/z1; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: ldc2_w -1244766517421995259
      // 0be: lload 2
      // 0bf: invokedynamic a (Ljava/lang/Object;JJ)D bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: aload 8
      // 0c6: ldc2_w -1246063243570117054
      // 0c9: lload 2
      // 0ca: invokedynamic Õ (Ljava/lang/Object;JJ)D bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: invokespecial a/mz.<init> (DDD)V
      // 0d2: ldc2_w -1244512520595726316
      // 0d5: lload 2
      // 0d6: invokedynamic ¤ (JJ)Z bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: ifne 108
      // 0de: iload 4
      // 0e0: ifeq 0fe
      // 0e3: goto 0f0
      // 0e6: ldc2_w -1243025108320082352
      // 0e9: lload 2
      // 0ea: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: athrow
      // 0f0: bipush 0
      // 0f1: goto 0ff
      // 0f4: ldc2_w -1243025108320082352
      // 0f7: lload 2
      // 0f8: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: athrow
      // 0fe: bipush 1
      // 0ff: ldc2_w -1244328487416058114
      // 102: lload 2
      // 103: invokedynamic ¤ (ZJJ)V bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: areturn
      // try (52 -> 56): 56 a/Pl
      // try (80 -> 86): 87 a/Pl
      // try (84 -> 93): 93 a/Pl
   }

   private mz w(Object[] var1) {
      float var2 = (Float)var1[3];
      long var4 = (Long)var1[1];
      mz var6 = (mz)var1[0];
      var4 = a ^ var4;

      try {
         if (var2 <= 0.0F) {
            return var6;
         }
      } catch (Pl var7) {
         throw a<"¤">(var7, -5286967314818990513L, var4);
      }

      return a<"a">(var6, a<"a">(a<"a">((mz)var1[2], -5283870760041778492L, var4), var2, -5285948582293074967L, var4), -5284186283822519519L, var4);
   }

   private double v(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 2
      // 15: pop
      // 16: getstatic a/cz.a J
      // 19: lload 3
      // 1a: lxor
      // 1b: lstore 3
      // 1c: ldc2_w 8910480618322607147
      // 1f: lload 3
      // 20: invokedynamic ¤ (JJ)Z bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: istore 5
      // 27: iload 2
      // 28: iload 5
      // 2a: ifeq 50
      // 2d: ifgt 49
      // 30: goto 3d
      // 33: ldc2_w 8911971046265271106
      // 36: lload 3
      // 37: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: dconst_1
      // 3e: dreturn
      // 3f: ldc2_w 8911971046265271106
      // 42: lload 3
      // 43: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: aload 0
      // 4a: getfield a/cz.s Ljava/util/ArrayDeque;
      // 4d: invokevirtual java/util/ArrayDeque.size ()I
      // 50: i2d
      // 51: iload 2
      // 52: i2d
      // 53: ddiv
      // 54: dconst_0
      // 55: dconst_1
      // 56: ldc2_w 8911750782618363219
      // 59: lload 3
      // 5a: invokedynamic ¤ (DDDJJ)D bsm=a/cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: dreturn
      // try (22 -> 26): 27 a/Pl
      // try (25 -> 33): 33 a/Pl
   }

   static {
      a();
      long var2 = a ^ 883960511396L;
      Cipher var4;
      Cipher var10000 = var4 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var5 = 1; var5 < 8; var5++) {
         var10003[var5] = (byte)(var2 << var5 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var6 = -8839567865782705487L;
      byte[] var8 = var4.doFinal(
         new byte[]{
            (byte)(var6 >>> 56),
            (byte)(var6 >>> 48),
            (byte)(var6 >>> 40),
            (byte)(var6 >>> 32),
            (byte)(var6 >>> 24),
            (byte)(var6 >>> 16),
            (byte)(var6 >>> 8),
            (byte)var6
         }
      );
      long var9 = (var8[0] & 255L) << 56
         | (var8[1] & 255L) << 48
         | (var8[2] & 255L) << 40
         | (var8[3] & 255L) << 32
         | (var8[4] & 255L) << 24
         | (var8[5] & 255L) << 16
         | (var8[6] & 255L) << 8
         | var8[7] & 255L;
      byte var10001 = -1;
      long var0 = var9;
      Z = (int)var0;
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
         case 0 -> 11;
         case 1 -> 31;
         case 2 -> 44;
         case 3 -> 58;
         case 4 -> 30;
         case 5 -> 18;
         case 6 -> 47;
         case 7 -> 10;
         case 8 -> 57;
         case 9 -> 48;
         case 10 -> 43;
         case 11 -> 35;
         case 12 -> 41;
         case 13 -> 15;
         case 14 -> 33;
         case 15 -> 7;
         case 16 -> 21;
         case 17 -> 34;
         case 18 -> 59;
         case 19 -> 19;
         case 20 -> 20;
         case 21 -> 62;
         case 22 -> 36;
         case 23 -> 24;
         case 24 -> 28;
         case 25 -> 61;
         case 26 -> 38;
         case 27 -> 54;
         case 28 -> 55;
         case 29 -> 25;
         case 30 -> 6;
         case 31 -> 13;
         case 32 -> 53;
         case 33 -> 52;
         case 34 -> 17;
         case 35 -> 5;
         case 36 -> 4;
         case 37 -> 46;
         case 38 -> 40;
         case 39 -> 49;
         case 40 -> 27;
         case 41 -> 23;
         case 42 -> 42;
         case 43 -> 63;
         case 44 -> 12;
         case 45 -> 14;
         case 46 -> 22;
         case 47 -> 60;
         case 48 -> 56;
         case 49 -> 51;
         case 50 -> 26;
         case 51 -> 45;
         case 52 -> 16;
         case 53 -> 9;
         case 54 -> 3;
         case 55 -> 32;
         case 56 -> 39;
         case 57 -> 29;
         case 58 -> 50;
         case 59 -> 8;
         case 60 -> 37;
         case 61 -> 0;
         case 62 -> 2;
         default -> 1;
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
      b[0] = "J\u001ez\u001e";
      b[1] = boolean.class;
      c[1] = "java/lang/Boolean";
      b[2] = "d6B\\";
      b[3] = "-p\u001bo";
      b[4] = "O3@\r";
      b[5] = double.class;
      c[5] = "java/lang/Double";
      b[6] = "sk.z";
      b[7] = "bP:g";
      b[8] = "\u001fR$@";
      b[9] = "RH5 ";
      b[10] = "|k\b\u0016";
      b[11] = "'\u0012#d";
      b[12] = void.class;
      c[12] = "java/lang/Void";
      b[13] = "7XC\u0004";
      b[14] = " wC.";
      b[15] = "\u0019nS=";
      b[16] = float.class;
      c[16] = "java/lang/Float";
      b[17] = "\u0001M'pn\u0006tm,\u007f\u007fI\u0015c't{\u0013a";
      b[18] = "atsz3w\u0014Txu\"8uZs~&b\u0001";
      b[19] = "K0\u0001~";
      b[20] = "VF$$H-#f/+YbBh$ ]86";
      b[21] = "k700";
      b[22] = "\u0006?t<YI\r0es8G\u0006;a)";
      b[23] = "HK|GOPIR! o0\rQ}JZZ\u0018D= ";
      b[24] = "*/y\u0014Z>\u007f$l\u00127\u001b\u0016|aAJd(?mHZ";
      b[25] = "B4-;$\u0001\u001d ,-\u001a\u0012\u007fi?y\"\u0003\u000e3 >`hF-x{q\u0019\u001c2?9\u001aQ\u0002jz(k\u000b\u001d-8C";
      b[26] = "%\u0010\u0015X0M\u007f\u000fR\u001a[w\u001cTRZcWm\u000eM\u001d!<";
      b[27] = "\t1L>`F\u0006%Wk\u001e\u00167c@n&\u0010F9_)d{\u000e'\u0007lu\nT8@.\u001e";
      b[28] = "7li ~cn7(f\u0004c\rojc<g|5u$~\f";
      b[29] = "\u0005+\u0002](\u0013_4E\u001fC><mB\u0018!\u0018L,D\u001d$";
      b[30] = "\"|\u0012@G\fxcU\u0002,\u0017\u001b8UB\u0014\u0016jbJ\u0005V}\"|\u0012@G\fxcU\u0002,";
      b[31] = "`^S[[boJH\u000e%?d5\u001bL\u001fg5DASX%^";
      b[32] = "v`\u00134\u001fL,\u007fTvt@O$T6LV>~Kq\u000e=v`\u00134\u001fL,\u007fTvt";
      b[33] = "\f5mU\u000f\u0010\r,02*pI/lX\u001a\u001a\\:,2";
      b[34] = "n U`X\"o9\b\u0007YB:=\u0017?]\".i\u0014a#y)-\u000f}S8/(\n\u0007[(j:\u0003mN=*P";
      b[35] = "LS1*u\u001cMS1'\u0013e|\u00156~yB\u0016\u0000#>\u0013";
      b[36] = "|=(;4{}$u\\=\u001b9')6!q,2i\\\u007fx><{&!d.&\u0010";
      b[37] = "bY.\u0019No;\u0002o_4BX];\u0011^~eR/\n\u000b\u0000a\u001ejX_q;\u0001-\u001a4";
      b[38] = "$R\\\u0019HEwZ\\N2\u001dsb\r]O\u0018o\u0012L[J\u001d\u0015";
      b[39] = "h_\t\u001b0d2@NY[JQ\u0019I^9o!XO[<\u0015h_\t\u001b0d2@NY[";
      b[40] = "%5 \")\u0011\u007f*g`B\u0010\u001cs`g \u001al2fb%`'2gx8\u0010f4b}B[f5x`2\u001a`0}\u001a{\u001d&pqk!\u0002a2\u001a";
      b[41] = "i\u0005\u001d#\u0006':\r\u001dt|\u007f;5Lg\u0001z\"E\ra\u0004\u007fX";
      b[42] = "`\u0012yN\u0007_#\u001ep^<+]L~\u000eX\u001ac\u001c>\u000f\u0007a";
      b[43] = "~xMeJ*xq\u00029+\u0018\u0017!^!\u0013*w5\n\"MT";
      b[44] = ")I\u0013\u0003jSsVTA\u0001E\u0010\rT\u00019IaWKF{\"+NTY{RjHQ\\\u0001\u001bm\u000e\u0011PpArIS;";
      b[45] = "rH\u000b\u000b\u0004W(WLIoIK\fL\tWM:VSN\u0015";
      b[46] = "\u0013pCXJaC0B\u000711,w\u0003\u0006\t4]-\u001cAK_";
      b[47] = "qEowH\u0011!\u0005n(3FN@(nQU>\u0001.kT/";
      b[48] = "F\u0014~9xw\u001fO?\u007f\u0002J|\u001ec?ss\u0006@\u007f/i\u0018";
      b[49] = "\u0018\u0003?^vrB\u001cx\u001c\u001d^!\u00145\u000f|;\\\u0012w\u0001e\u0003\u0018\u0003?^vrB\u001cx\u001c\u001d";
      b[50] = "6G)\u001dM9o\u001ch[7(\f\u0010k\u0015Q&h\u00165\u0006IV7\u0007*\u0006M&v\u0001/\u00037";
      b[51] = "]\u0012w&Eo_\u0011m\"+60OveI+@\u000ep`LQ\u000b\u000eqzQ!J\bt\u007f+jJ\tnb[+L\fk\u0018\u0010+M\u0016vhQ-H\u0013\f";
      b[52] = "b\u0011jjR.;J+,(>XF(bN1<@vqVAaV.+C0;Iii(";
      b[53] = "\u000b#=Q;J\u001au7\u001b\u0001Ug$f\u0010gC\u0003\"8\u0003\u007f3Vy0_{\f\u0005q0\b\u0001";
      b[54] = "\u0018-*A.JAvk\u0007TL\",n\t2YSs0\u0002?%\u0019-e^(TFsnST";
      b[55] = "}\u0003,E\u001cl'\u001ck\u0007wyDEl\u0000\u0015g4\u0004j\u0005\u0010";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, cz.class.getClassLoader());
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
            var12 = b(1609784933271227L, 0L);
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
            var23 = b(1609784933271227L, 0L);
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
            var23 = b(1609784933271227L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 213 && var8 != 'T' && var8 != 219 && var8 != 'R') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'a') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 164) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 213) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'T') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 219) {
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
         throw new RuntimeException("a/cz" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
