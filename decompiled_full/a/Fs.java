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

public class Fs {
   private static final int J;
   private float[] z;
   private int t;
   private static final long a = odd.UM(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[7];
   private static final String[] f = new String[7];

   public Fs() {
      long var1 = a ^ 1886961757932L;
      super();
      this.z = new float[a<"j">(14666, 5055498487113273425L ^ var1)];
   }

   void M(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      this.t = a<"j">(12189, 1899988610167962983L ^ var2);
   }

   void Z(Object[] param1) {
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
      // 004: checkcast java/lang/Float
      // 007: invokevirtual java/lang/Float.floatValue ()F
      // 00a: fstore 7
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast java/lang/Float
      // 012: invokevirtual java/lang/Float.floatValue ()F
      // 015: fstore 2
      // 016: dup
      // 017: bipush 4
      // 018: aaload
      // 019: checkcast java/lang/Float
      // 01c: invokevirtual java/lang/Float.floatValue ()F
      // 01f: fstore 6
      // 021: dup
      // 022: bipush 3
      // 023: aaload
      // 024: checkcast java/lang/Long
      // 027: invokevirtual java/lang/Long.longValue ()J
      // 02a: lstore 3
      // 02b: dup
      // 02c: bipush 1
      // 02d: aaload
      // 02e: checkcast java/lang/Float
      // 031: invokevirtual java/lang/Float.floatValue ()F
      // 034: fstore 5
      // 036: pop
      // 037: getstatic a/Fs.a J
      // 03a: lload 3
      // 03b: lxor
      // 03c: lstore 3
      // 03d: ldc2_w -7969724703603294644
      // 040: lload 3
      // 041: invokedynamic î (JJ)[La/AY; bsm=a/Fs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: bipush 0
      // 047: istore 9
      // 049: bipush 0
      // 04a: istore 10
      // 04c: astore 8
      // 04e: iload 10
      // 050: aload 0
      // 051: getfield a/Fs.t I
      // 054: if_icmpge 17d
      // 057: iload 10
      // 059: bipush 4
      // 05a: imul
      // 05b: istore 11
      // 05d: lload 3
      // 05e: ldc2_w -7491232573531456824
      // 061: lcmp
      // 062: iflt 06a
      // 065: aload 8
      // 067: ifnonnull 189
      // 06a: fload 2
      // 06b: aload 0
      // 06c: getfield a/Fs.z [F
      // 06f: iload 11
      // 071: faload
      // 072: fcmpg
      // 073: aload 8
      // 075: ifnonnull 14e
      // 078: goto 085
      // 07b: ldc2_w -7969957361298958139
      // 07e: lload 3
      // 07f: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: athrow
      // 085: ifgt 13f
      // 088: goto 095
      // 08b: ldc2_w -7969957361298958139
      // 08e: lload 3
      // 08f: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: athrow
      // 095: fload 5
      // 097: aload 0
      // 098: getfield a/Fs.z [F
      // 09b: iload 11
      // 09d: bipush 1
      // 09e: iadd
      // 09f: faload
      // 0a0: fcmpg
      // 0a1: aload 8
      // 0a3: ifnonnull 14e
      // 0a6: goto 0b3
      // 0a9: ldc2_w -7969957361298958139
      // 0ac: lload 3
      // 0ad: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: athrow
      // 0b3: ifgt 13f
      // 0b6: goto 0c3
      // 0b9: ldc2_w -7969957361298958139
      // 0bc: lload 3
      // 0bd: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: athrow
      // 0c3: aload 0
      // 0c4: getfield a/Fs.z [F
      // 0c7: iload 11
      // 0c9: bipush 2
      // 0ca: iadd
      // 0cb: faload
      // 0cc: fload 7
      // 0ce: fcmpg
      // 0cf: aload 8
      // 0d1: ifnonnull 14e
      // 0d4: goto 0e1
      // 0d7: ldc2_w -7969957361298958139
      // 0da: lload 3
      // 0db: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: athrow
      // 0e1: ifgt 13f
      // 0e4: goto 0f1
      // 0e7: ldc2_w -7969957361298958139
      // 0ea: lload 3
      // 0eb: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: athrow
      // 0f1: aload 0
      // 0f2: getfield a/Fs.z [F
      // 0f5: iload 11
      // 0f7: bipush 3
      // 0f8: iadd
      // 0f9: faload
      // 0fa: fload 6
      // 0fc: fcmpg
      // 0fd: ldc2_w 8478795983044723959
      // 100: lload 3
      // 101: lcmp
      // 102: iflt 14e
      // 105: aload 8
      // 107: ifnonnull 14e
      // 10a: goto 117
      // 10d: ldc2_w -7969957361298958139
      // 110: lload 3
      // 111: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: athrow
      // 117: ifgt 13f
      // 11a: goto 127
      // 11d: ldc2_w -7969957361298958139
      // 120: lload 3
      // 121: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: athrow
      // 127: aload 8
      // 129: lload 3
      // 12a: lconst_0
      // 12b: lcmp
      // 12c: iflt 17a
      // 12f: ifnull 175
      // 132: goto 13f
      // 135: ldc2_w -7969957361298958139
      // 138: lload 3
      // 139: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: athrow
      // 13f: iload 9
      // 141: goto 14e
      // 144: ldc2_w -7969957361298958139
      // 147: lload 3
      // 148: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: athrow
      // 14e: iload 10
      // 150: if_icmpeq 172
      // 153: aload 0
      // 154: getfield a/Fs.z [F
      // 157: iload 11
      // 159: aload 0
      // 15a: getfield a/Fs.z [F
      // 15d: iload 9
      // 15f: bipush 4
      // 160: imul
      // 161: bipush 4
      // 162: invokestatic java/lang/System.arraycopy (Ljava/lang/Object;ILjava/lang/Object;II)V
      // 165: goto 172
      // 168: ldc2_w -7969957361298958139
      // 16b: lload 3
      // 16c: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: athrow
      // 172: iinc 9 1
      // 175: iinc 10 1
      // 178: aload 8
      // 17a: ifnull 04e
      // 17d: lconst_0
      // 17e: lload 3
      // 17f: lcmp
      // 180: ifge 189
      // 183: aload 0
      // 184: iload 9
      // 186: putfield a/Fs.t I
      // 189: return
      // try (56 -> 66): 67 a/Pl
      // try (58 -> 72): 73 a/Pl
      // try (71 -> 87): 88 a/Pl
      // try (77 -> 93): 94 a/Pl
      // try (92 -> 108): 109 a/Pl
      // try (98 -> 114): 115 a/Pl
      // try (113 -> 133): 134 a/Pl
      // try (119 -> 139): 140 a/Pl
      // try (138 -> 150): 151 a/Pl
      // try (144 -> 156): 157 a/Pl
      // try (161 -> 173): 174 a/Pl
   }

   boolean v(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      AY[] var4 = b<"î">(2313385861623205683L, var2);

      try {
         if (var4 != null) {
            return (boolean)this.t;
         }

         if (this.t == 0) {
            return true;
         }
      } catch (Pl var5) {
         throw b<"î">(var5, 2313183026829568442L, var2);
      }

      return false;
   }

   void Y(Object[] param1) {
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
      // 04: checkcast java/lang/Float
      // 07: invokevirtual java/lang/Float.floatValue ()F
      // 0a: fstore 2
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 4
      // 16: dup
      // 17: bipush 4
      // 18: aaload
      // 19: checkcast java/lang/Float
      // 1c: invokevirtual java/lang/Float.floatValue ()F
      // 1f: fstore 7
      // 21: dup
      // 22: bipush 2
      // 23: aaload
      // 24: checkcast java/lang/Float
      // 27: invokevirtual java/lang/Float.floatValue ()F
      // 2a: fstore 3
      // 2b: dup
      // 2c: bipush 3
      // 2d: aaload
      // 2e: checkcast java/lang/Float
      // 31: invokevirtual java/lang/Float.floatValue ()F
      // 34: fstore 6
      // 36: pop
      // 37: getstatic a/Fs.a J
      // 3a: lload 4
      // 3c: lxor
      // 3d: lstore 4
      // 3f: ldc2_w -7721158542420345871
      // 42: lload 4
      // 44: invokedynamic î (JJ)[La/AY; bsm=a/Fs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: astore 8
      // 4b: aload 0
      // 4c: getfield a/Fs.t I
      // 4f: bipush 4
      // 50: imul
      // 51: aload 8
      // 53: ifnonnull 99
      // 56: aload 0
      // 57: getfield a/Fs.z [F
      // 5a: arraylength
      // 5b: lload 4
      // 5d: lconst_1
      // 5e: lcmp
      // 5f: iflt 98
      // 62: if_icmpne 93
      // 65: goto 73
      // 68: ldc2_w -7721368041667551880
      // 6b: lload 4
      // 6d: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: athrow
      // 73: aload 0
      // 74: aload 0
      // 75: getfield a/Fs.z [F
      // 78: aload 0
      // 79: getfield a/Fs.z [F
      // 7c: arraylength
      // 7d: bipush 2
      // 7e: imul
      // 7f: invokestatic java/util/Arrays.copyOf ([FI)[F
      // 82: putfield a/Fs.z [F
      // 85: goto 93
      // 88: ldc2_w -7721368041667551880
      // 8b: lload 4
      // 8d: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: athrow
      // 93: aload 0
      // 94: getfield a/Fs.t I
      // 97: bipush 4
      // 98: imul
      // 99: istore 9
      // 9b: aload 0
      // 9c: getfield a/Fs.z [F
      // 9f: iload 9
      // a1: fload 2
      // a2: fastore
      // a3: aload 0
      // a4: getfield a/Fs.z [F
      // a7: iload 9
      // a9: bipush 1
      // aa: iadd
      // ab: fload 3
      // ac: fastore
      // ad: aload 0
      // ae: getfield a/Fs.z [F
      // b1: iload 9
      // b3: bipush 2
      // b4: iadd
      // b5: fload 6
      // b7: fastore
      // b8: aload 0
      // b9: getfield a/Fs.z [F
      // bc: iload 9
      // be: bipush 3
      // bf: iadd
      // c0: fload 7
      // c2: fastore
      // c3: aload 0
      // c4: dup
      // c5: getfield a/Fs.t I
      // c8: bipush 1
      // c9: iadd
      // ca: putfield a/Fs.t I
      // cd: return
      // try (40 -> 54): 55 a/Pl
      // try (46 -> 69): 70 a/Pl
   }

   boolean M(Object[] param1) {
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
      // 004: checkcast java/lang/Float
      // 007: invokevirtual java/lang/Float.floatValue ()F
      // 00a: fstore 7
      // 00c: dup
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast java/lang/Float
      // 012: invokevirtual java/lang/Float.floatValue ()F
      // 015: fstore 2
      // 016: dup
      // 017: bipush 3
      // 018: aaload
      // 019: checkcast java/lang/Float
      // 01c: invokevirtual java/lang/Float.floatValue ()F
      // 01f: fstore 3
      // 020: dup
      // 021: bipush 4
      // 022: aaload
      // 023: checkcast java/lang/Long
      // 026: invokevirtual java/lang/Long.longValue ()J
      // 029: lstore 5
      // 02b: dup
      // 02c: bipush 1
      // 02d: aaload
      // 02e: checkcast java/lang/Float
      // 031: invokevirtual java/lang/Float.floatValue ()F
      // 034: fstore 4
      // 036: pop
      // 037: getstatic a/Fs.a J
      // 03a: lload 5
      // 03c: lxor
      // 03d: lstore 5
      // 03f: ldc2_w -3262902848497533538
      // 042: lload 5
      // 044: invokedynamic î (JJ)[La/AY; bsm=a/Fs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: bipush 0
      // 04a: istore 9
      // 04c: astore 8
      // 04e: iload 9
      // 050: aload 0
      // 051: getfield a/Fs.t I
      // 054: if_icmpge 12f
      // 057: iload 9
      // 059: bipush 4
      // 05a: imul
      // 05b: aload 8
      // 05d: ifnonnull 130
      // 060: istore 10
      // 062: aload 8
      // 064: lload 5
      // 066: lconst_1
      // 067: lcmp
      // 068: ifle 12c
      // 06b: ifnonnull 12a
      // 06e: aload 0
      // 06f: getfield a/Fs.z [F
      // 072: iload 10
      // 074: faload
      // 075: fload 2
      // 076: fcmpg
      // 077: ifge 127
      // 07a: goto 088
      // 07d: ldc2_w -3263129785581937897
      // 080: lload 5
      // 082: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: athrow
      // 088: fload 7
      // 08a: aload 0
      // 08b: getfield a/Fs.z [F
      // 08e: iload 10
      // 090: bipush 2
      // 091: iadd
      // 092: faload
      // 093: lconst_0
      // 094: lload 5
      // 096: lcmp
      // 097: ifgt 0f1
      // 09a: aload 8
      // 09c: ifnonnull 0f1
      // 09f: goto 0ad
      // 0a2: ldc2_w -3263129785581937897
      // 0a5: lload 5
      // 0a7: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: athrow
      // 0ad: fcmpg
      // 0ae: ifge 127
      // 0b1: goto 0bf
      // 0b4: ldc2_w -3263129785581937897
      // 0b7: lload 5
      // 0b9: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: aload 0
      // 0c0: getfield a/Fs.z [F
      // 0c3: iload 10
      // 0c5: bipush 1
      // 0c6: iadd
      // 0c7: faload
      // 0c8: lload 5
      // 0ca: lconst_1
      // 0cb: lcmp
      // 0cc: iflt 105
      // 0cf: aload 8
      // 0d1: ifnonnull 105
      // 0d4: goto 0e2
      // 0d7: ldc2_w -3263129785581937897
      // 0da: lload 5
      // 0dc: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: athrow
      // 0e2: fload 3
      // 0e3: goto 0f1
      // 0e6: ldc2_w -3263129785581937897
      // 0e9: lload 5
      // 0eb: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: athrow
      // 0f1: fcmpg
      // 0f2: ifge 127
      // 0f5: fload 4
      // 0f7: goto 105
      // 0fa: ldc2_w -3263129785581937897
      // 0fd: lload 5
      // 0ff: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: athrow
      // 105: aload 0
      // 106: getfield a/Fs.z [F
      // 109: iload 10
      // 10b: bipush 3
      // 10c: iadd
      // 10d: faload
      // 10e: fcmpg
      // 10f: aload 8
      // 111: ifnonnull 126
      // 114: ifge 127
      // 117: goto 125
      // 11a: ldc2_w -3263129785581937897
      // 11d: lload 5
      // 11f: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/Fs.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: athrow
      // 125: bipush 1
      // 126: ireturn
      // 127: iinc 9 1
      // 12a: aload 8
      // 12c: ifnull 04e
      // 12f: bipush 0
      // 130: ireturn
      // try (52 -> 65): 66 a/Pl
      // try (58 -> 83): 84 a/Pl
      // try (70 -> 90): 91 a/Pl
      // try (88 -> 107): 108 a/Pl
      // try (95 -> 113): 114 a/Pl
      // try (118 -> 121): 122 a/Pl
      // try (126 -> 136): 137 a/Pl
   }

   static {
      a();
      long var0 = a ^ 12298244666713L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[3];
      int var5 = 0;
      String var6 = "\t\u009cgiX~el\u008fá\u0095èx9\u008f\"]át\u0001¤\u0089@À";
      int var7 = "\t\u009cgiX~el\u008fá\u0095èx9\u008f\"]át\u0001¤\u0089@À".length();
      byte var4 = 0;

      do {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         var10001 = var5++;
         long var10 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte[] var12 = var2.doFinal(
            new byte[]{
               (byte)(var10 >>> 56),
               (byte)(var10 >>> 48),
               (byte)(var10 >>> 40),
               (byte)(var10 >>> 32),
               (byte)(var10 >>> 24),
               (byte)(var10 >>> 16),
               (byte)(var10 >>> 8),
               (byte)var10
            }
         );
         long var10004 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var14 = -1;
         var8[var10001] = var10004;
      } while (var4 < var7);

      b = var8;
      c = new ConcurrentHashMap();
      J = a<"j">(11925, var0 ^ 44503200738614330L);
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 1833;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = c.get(var14);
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
      Object[] var9 = (Object[])d.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/Fs", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = c.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/Fs" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 33;
         case 1 -> 58;
         case 2 -> 29;
         case 3 -> 24;
         case 4 -> 40;
         case 5 -> 15;
         case 6 -> 43;
         case 7 -> 32;
         case 8 -> 50;
         case 9 -> 62;
         case 10 -> 28;
         case 11 -> 13;
         case 12 -> 56;
         case 13 -> 55;
         case 14 -> 59;
         case 15 -> 18;
         case 16 -> 6;
         case 17 -> 7;
         case 18 -> 22;
         case 19 -> 0;
         case 20 -> 63;
         case 21 -> 47;
         case 22 -> 8;
         case 23 -> 51;
         case 24 -> 21;
         case 25 -> 12;
         case 26 -> 46;
         case 27 -> 25;
         case 28 -> 30;
         case 29 -> 35;
         case 30 -> 26;
         case 31 -> 34;
         case 32 -> 53;
         case 33 -> 1;
         case 34 -> 41;
         case 35 -> 17;
         case 36 -> 10;
         case 37 -> 19;
         case 38 -> 48;
         case 39 -> 16;
         case 40 -> 39;
         case 41 -> 3;
         case 42 -> 4;
         case 43 -> 37;
         case 44 -> 38;
         case 45 -> 31;
         case 46 -> 2;
         case 47 -> 49;
         case 48 -> 45;
         case 49 -> 14;
         case 50 -> 54;
         case 51 -> 9;
         case 52 -> 57;
         case 53 -> 36;
         case 54 -> 42;
         case 55 -> 52;
         case 56 -> 44;
         case 57 -> 61;
         case 58 -> 5;
         case 59 -> 23;
         case 60 -> 11;
         case 61 -> 27;
         case 62 -> 20;
         default -> 60;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      e[0] = "\u001djxL";
      e[1] = "!.xa=jA";
      e[2] = "j3iU";
      e[3] = "\u001c<6r";
      e[4] = "~Q}hB#u^l'#-~Uh}";
      e[5] = "2\u0003S\u0016DHu\u0013O\u000fy\u001e\u000bEU\u000b\u0000M;\u0000Y\u0019Cw1\u001fV\u0011CGt\u0013DRy";
      e[6] = "Dc\u0016V^n\u0017mC&b\t\u001e'@\u001d\u0001b\u001cf\u000b\u0019?";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, Fs.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  e[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(288581682778889L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(288581682778889L, 0L);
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
                  e[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(288581682778889L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'F' && var8 != 'i' && var8 != 162 && var8 != 248) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'm') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 238) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'F') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'i') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 162) {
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
         throw new RuntimeException("a/Fs" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
