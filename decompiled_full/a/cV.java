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

public class cV {
   private final Lr O;
   private @Nullable FO K;
   private @Nullable e_ h;
   private @Nullable ls U;
   private @Nullable Ag z;
   private @Nullable pD M;
   private float J;
   private boolean H;
   private @Nullable G4 g;
   private @Nullable G4 P;
   private static final long a = odd.TM(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[7];
   private static final String[] f = new String[7];

   cV(Lr var1) {
      this.O = var1;
   }

   void Q(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast a/WC
      // 007: astore 3
      // 008: dup
      // 009: bipush 3
      // 00a: aaload
      // 00b: checkcast a/G4
      // 00e: astore 2
      // 00f: dup
      // 010: bipush 0
      // 011: aaload
      // 012: checkcast java/lang/Long
      // 015: invokevirtual java/lang/Long.longValue ()J
      // 018: lstore 4
      // 01a: dup
      // 01b: bipush 2
      // 01c: aaload
      // 01d: checkcast a/Ra
      // 020: astore 6
      // 022: pop
      // 023: getstatic a/cV.a J
      // 026: lload 4
      // 028: lxor
      // 029: lstore 4
      // 02b: ldc2_w -6682871945311799886
      // 02e: lload 4
      // 030: invokedynamic V (JJ)[La/AY; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: aload 6
      // 037: invokevirtual a/Ra.c ()F
      // 03a: fconst_0
      // 03b: invokestatic java/lang/Math.max (FF)F
      // 03e: fstore 8
      // 040: astore 7
      // 042: aload 6
      // 044: invokevirtual a/Ra.n ()F
      // 047: fconst_0
      // 048: invokestatic java/lang/Math.max (FF)F
      // 04b: fstore 9
      // 04d: aload 7
      // 04f: aload 3
      // 050: bipush 0
      // 051: anewarray 4
      // 054: invokevirtual a/WC.w ([Ljava/lang/Object;)F
      // 057: aload 6
      // 059: invokevirtual a/Ra.v ()F
      // 05c: fsub
      // 05d: fstore 10
      // 05f: aload 3
      // 060: bipush 0
      // 061: anewarray 4
      // 064: invokevirtual a/WC.c ([Ljava/lang/Object;)F
      // 067: aload 6
      // 069: invokevirtual a/Ra.l ()F
      // 06c: fsub
      // 06d: fstore 11
      // 06f: aload 0
      // 070: getfield a/cV.K La/FO;
      // 073: astore 14
      // 075: ifnonnull 342
      // 078: aload 14
      // 07a: instanceof a/fI
      // 07d: ifeq 2d4
      // 080: goto 08e
      // 083: ldc2_w -6682973975511555603
      // 086: lload 4
      // 088: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: aload 14
      // 090: checkcast a/fI
      // 093: astore 12
      // 095: aload 7
      // 097: ifnonnull 342
      // 09a: aload 12
      // 09c: invokevirtual a/fI.hU ()La/RA;
      // 09f: astore 14
      // 0a1: lconst_0
      // 0a2: lload 4
      // 0a4: lcmp
      // 0a5: ifge 342
      // 0a8: aload 14
      // 0aa: instanceof a/RA
      // 0ad: ifeq 2d4
      // 0b0: aload 14
      // 0b2: astore 13
      // 0b4: lconst_0
      // 0b5: lload 4
      // 0b7: lcmp
      // 0b8: ifgt 0c0
      // 0bb: aload 7
      // 0bd: ifnonnull 342
      // 0c0: aload 12
      // 0c2: invokevirtual a/fI.Be ()D
      // 0c5: fload 8
      // 0c7: f2d
      // 0c8: dcmpl
      // 0c9: ifne 2d4
      // 0cc: goto 0da
      // 0cf: ldc2_w -6682973975511555603
      // 0d2: lload 4
      // 0d4: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: athrow
      // 0da: aload 12
      // 0dc: invokevirtual a/fI.B4 ()D
      // 0df: fload 9
      // 0e1: f2d
      // 0e2: dcmpl
      // 0e3: lload 4
      // 0e5: lconst_0
      // 0e6: lcmp
      // 0e7: iflt 124
      // 0ea: aload 7
      // 0ec: ifnonnull 124
      // 0ef: goto 0fd
      // 0f2: ldc2_w -6682973975511555603
      // 0f5: lload 4
      // 0f7: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: athrow
      // 0fd: ifne 2d4
      // 100: goto 10e
      // 103: ldc2_w -6682973975511555603
      // 106: lload 4
      // 108: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: athrow
      // 10e: aload 2
      // 10f: aload 0
      // 110: getfield a/cV.g La/G4;
      // 113: invokevirtual a/G4.equals (Ljava/lang/Object;)Z
      // 116: goto 124
      // 119: ldc2_w -6682973975511555603
      // 11c: lload 4
      // 11e: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: athrow
      // 124: aload 7
      // 126: ifnonnull 173
      // 129: ifeq 2d4
      // 12c: goto 13a
      // 12f: ldc2_w -6682973975511555603
      // 132: lload 4
      // 134: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: athrow
      // 13a: aload 12
      // 13c: invokevirtual a/fI.BV ()D
      // 13f: aload 3
      // 140: bipush 0
      // 141: anewarray 4
      // 144: invokevirtual a/WC.W ([Ljava/lang/Object;)F
      // 147: f2d
      // 148: ldc2_w 6441914597052373715
      // 14b: lload 4
      // 14d: lcmp
      // 14e: iflt 192
      // 151: aload 7
      // 153: ifnonnull 192
      // 156: goto 164
      // 159: ldc2_w -6682973975511555603
      // 15c: lload 4
      // 15e: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: athrow
      // 164: dcmpl
      // 165: goto 173
      // 168: ldc2_w -6682973975511555603
      // 16b: lload 4
      // 16d: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: athrow
      // 173: ifne 2d4
      // 176: aload 12
      // 178: invokevirtual a/fI.Bo ()D
      // 17b: aload 3
      // 17c: bipush 0
      // 17d: anewarray 4
      // 180: invokevirtual a/WC.z ([Ljava/lang/Object;)F
      // 183: f2d
      // 184: goto 192
      // 187: ldc2_w -6682973975511555603
      // 18a: lload 4
      // 18c: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: athrow
      // 192: aload 7
      // 194: ifnonnull 1d9
      // 197: dcmpl
      // 198: ifne 2d4
      // 19b: goto 1a9
      // 19e: ldc2_w -6682973975511555603
      // 1a1: lload 4
      // 1a3: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: athrow
      // 1a9: aload 13
      // 1ab: invokevirtual a/RA._5 ()D
      // 1ae: fload 10
      // 1b0: lload 4
      // 1b2: lconst_0
      // 1b3: lcmp
      // 1b4: ifle 1f2
      // 1b7: aload 7
      // 1b9: ifnonnull 1f2
      // 1bc: goto 1ca
      // 1bf: ldc2_w -6682973975511555603
      // 1c2: lload 4
      // 1c4: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: athrow
      // 1ca: f2d
      // 1cb: goto 1d9
      // 1ce: ldc2_w -6682973975511555603
      // 1d1: lload 4
      // 1d3: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d8: athrow
      // 1d9: dcmpl
      // 1da: ifne 2d4
      // 1dd: aload 13
      // 1df: invokevirtual a/RA._S ()D
      // 1e2: fload 11
      // 1e4: goto 1f2
      // 1e7: ldc2_w -6682973975511555603
      // 1ea: lload 4
      // 1ec: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: athrow
      // 1f2: aload 7
      // 1f4: ifnonnull 23f
      // 1f7: f2d
      // 1f8: dcmpl
      // 1f9: ifne 2d4
      // 1fc: goto 20a
      // 1ff: ldc2_w -6682973975511555603
      // 202: lload 4
      // 204: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: athrow
      // 20a: aload 13
      // 20c: invokevirtual a/RA._p ()D
      // 20f: aload 3
      // 210: lconst_1
      // 211: lload 4
      // 213: lcmp
      // 214: ifgt 258
      // 217: aload 7
      // 219: ifnonnull 258
      // 21c: goto 22a
      // 21f: ldc2_w -6682973975511555603
      // 222: lload 4
      // 224: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 229: athrow
      // 22a: bipush 0
      // 22b: anewarray 4
      // 22e: invokevirtual a/WC.v ([Ljava/lang/Object;)F
      // 231: goto 23f
      // 234: ldc2_w -6682973975511555603
      // 237: lload 4
      // 239: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23e: athrow
      // 23f: f2d
      // 240: dcmpl
      // 241: ifne 2d4
      // 244: aload 13
      // 246: invokevirtual a/RA._y ()D
      // 249: aload 3
      // 24a: goto 258
      // 24d: ldc2_w -6682973975511555603
      // 250: lload 4
      // 252: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 257: athrow
      // 258: bipush 0
      // 259: anewarray 4
      // 25c: invokevirtual a/WC.F ([Ljava/lang/Object;)F
      // 25f: f2d
      // 260: dcmpl
      // 261: ldc2_w 5649328355999612531
      // 264: lload 4
      // 266: lcmp
      // 267: iflt 29d
      // 26a: aload 7
      // 26c: ifnonnull 29d
      // 26f: ifne 2d4
      // 272: goto 280
      // 275: ldc2_w -6682973975511555603
      // 278: lload 4
      // 27a: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27f: athrow
      // 280: aload 3
      // 281: bipush 0
      // 282: anewarray 4
      // 285: invokevirtual a/WC.V ([Ljava/lang/Object;)La/G4;
      // 288: aload 0
      // 289: getfield a/cV.P La/G4;
      // 28c: invokevirtual a/G4.equals (Ljava/lang/Object;)Z
      // 28f: goto 29d
      // 292: ldc2_w -6682973975511555603
      // 295: lload 4
      // 297: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29c: athrow
      // 29d: aload 7
      // 29f: ifnonnull 2d0
      // 2a2: ifeq 2d4
      // 2a5: goto 2b3
      // 2a8: ldc2_w -6682973975511555603
      // 2ab: lload 4
      // 2ad: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b2: athrow
      // 2b3: aload 13
      // 2b5: invokevirtual a/RA._4 ()D
      // 2b8: aload 3
      // 2b9: bipush 0
      // 2ba: anewarray 4
      // 2bd: invokevirtual a/WC.r ([Ljava/lang/Object;)F
      // 2c0: f2d
      // 2c1: dcmpl
      // 2c2: goto 2d0
      // 2c5: ldc2_w -6682973975511555603
      // 2c8: lload 4
      // 2ca: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cf: athrow
      // 2d0: ifne 2d4
      // 2d3: return
      // 2d4: aload 0
      // 2d5: new a/fI
      // 2d8: dup
      // 2d9: fload 8
      // 2db: f2d
      // 2dc: fload 9
      // 2de: f2d
      // 2df: aload 2
      // 2e0: aload 3
      // 2e1: bipush 0
      // 2e2: anewarray 4
      // 2e5: invokevirtual a/WC.W ([Ljava/lang/Object;)F
      // 2e8: f2d
      // 2e9: aload 3
      // 2ea: bipush 0
      // 2eb: anewarray 4
      // 2ee: invokevirtual a/WC.z ([Ljava/lang/Object;)F
      // 2f1: f2d
      // 2f2: new a/RA
      // 2f5: dup
      // 2f6: fload 10
      // 2f8: f2d
      // 2f9: fload 11
      // 2fb: f2d
      // 2fc: aload 3
      // 2fd: bipush 0
      // 2fe: anewarray 4
      // 301: invokevirtual a/WC.v ([Ljava/lang/Object;)F
      // 304: f2d
      // 305: aload 3
      // 306: bipush 0
      // 307: anewarray 4
      // 30a: invokevirtual a/WC.F ([Ljava/lang/Object;)F
      // 30d: f2d
      // 30e: aload 3
      // 30f: bipush 0
      // 310: anewarray 4
      // 313: invokevirtual a/WC.V ([Ljava/lang/Object;)La/G4;
      // 316: aload 3
      // 317: bipush 0
      // 318: anewarray 4
      // 31b: invokevirtual a/WC.r ([Ljava/lang/Object;)F
      // 31e: f2d
      // 31f: invokespecial a/RA.<init> (DDDDLa/G4;D)V
      // 322: invokespecial a/fI.<init> (DDLa/G4;DDLa/RA;)V
      // 325: bipush 1
      // 326: anewarray 4
      // 329: dup_x1
      // 32a: swap
      // 32b: bipush 0
      // 32c: swap
      // 32d: aastore
      // 32e: invokevirtual a/cV.N ([Ljava/lang/Object;)V
      // 331: aload 0
      // 332: aload 2
      // 333: putfield a/cV.g La/G4;
      // 336: aload 0
      // 337: aload 3
      // 338: bipush 0
      // 339: anewarray 4
      // 33c: invokevirtual a/WC.V ([Ljava/lang/Object;)La/G4;
      // 33f: putfield a/cV.P La/G4;
      // 342: return
      // try (61 -> 65): 66 a/Pl
      // try (91 -> 99): 100 a/Pl
      // try (93 -> 115): 116 a/Pl
      // try (104 -> 121): 122 a/Pl
      // try (120 -> 130): 131 a/Pl
      // try (135 -> 138): 139 a/Pl
      // try (137 -> 156): 157 a/Pl
      // try (143 -> 162): 163 a/Pl
      // try (167 -> 175): 176 a/Pl
      // try (180 -> 184): 185 a/Pl
      // try (182 -> 198): 199 a/Pl
      // try (189 -> 204): 205 a/Pl
      // try (209 -> 214): 215 a/Pl
      // try (219 -> 224): 225 a/Pl
      // try (221 -> 238): 239 a/Pl
      // try (229 -> 246): 247 a/Pl
      // try (251 -> 257): 258 a/Pl
      // try (262 -> 274): 275 a/Pl
      // try (273 -> 286): 287 a/Pl
      // try (291 -> 294): 295 a/Pl
      // try (293 -> 307): 308 a/Pl
   }

   void v(Object[] param1) {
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
      // 004: checkcast [F
      // 007: astore 4
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: getstatic a/cV.a J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: lload 2
      // 01b: dup2
      // 01c: ldc2_w 35158163994819
      // 01f: lxor
      // 020: lstore 5
      // 022: pop2
      // 023: ldc2_w 1553730774596813692
      // 026: lload 2
      // 027: invokedynamic V (JJ)[La/AY; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: astore 10
      // 02e: aload 10
      // 030: aload 0
      // 031: getfield a/cV.K La/FO;
      // 034: astore 12
      // 036: ifnonnull 219
      // 039: aload 12
      // 03b: instanceof a/By
      // 03e: ifeq 1a6
      // 041: goto 04e
      // 044: ldc2_w 1553478143646340899
      // 047: lload 2
      // 048: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: athrow
      // 04e: aload 12
      // 050: checkcast a/By
      // 053: astore 11
      // 055: lconst_1
      // 056: lload 2
      // 057: lcmp
      // 058: ifge 060
      // 05b: aload 10
      // 05d: ifnonnull 219
      // 060: aload 11
      // 062: invokevirtual a/By.aL ()La/pL;
      // 065: lload 5
      // 067: dup2_x1
      // 068: pop2
      // 069: aload 4
      // 06b: bipush 0
      // 06c: bipush 4
      // 06d: anewarray 4
      // 070: dup_x1
      // 071: swap
      // 072: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 075: bipush 3
      // 076: swap
      // 077: aastore
      // 078: dup_x1
      // 079: swap
      // 07a: bipush 2
      // 07b: swap
      // 07c: aastore
      // 07d: dup_x1
      // 07e: swap
      // 07f: bipush 1
      // 080: swap
      // 081: aastore
      // 082: dup_x2
      // 083: dup_x2
      // 084: pop
      // 085: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 088: bipush 0
      // 089: swap
      // 08a: aastore
      // 08b: invokestatic a/cV.I ([Ljava/lang/Object;)Z
      // 08e: ifeq 1a6
      // 091: goto 09e
      // 094: ldc2_w 1553478143646340899
      // 097: lload 2
      // 098: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: athrow
      // 09e: aload 11
      // 0a0: aload 10
      // 0a2: ifnonnull 0fd
      // 0a5: goto 0b2
      // 0a8: ldc2_w 1553478143646340899
      // 0ab: lload 2
      // 0ac: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: athrow
      // 0b2: invokevirtual a/By.au ()La/pL;
      // 0b5: lload 5
      // 0b7: dup2_x1
      // 0b8: pop2
      // 0b9: aload 4
      // 0bb: bipush 2
      // 0bc: bipush 4
      // 0bd: anewarray 4
      // 0c0: dup_x1
      // 0c1: swap
      // 0c2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c5: bipush 3
      // 0c6: swap
      // 0c7: aastore
      // 0c8: dup_x1
      // 0c9: swap
      // 0ca: bipush 2
      // 0cb: swap
      // 0cc: aastore
      // 0cd: dup_x1
      // 0ce: swap
      // 0cf: bipush 1
      // 0d0: swap
      // 0d1: aastore
      // 0d2: dup_x2
      // 0d3: dup_x2
      // 0d4: pop
      // 0d5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d8: bipush 0
      // 0d9: swap
      // 0da: aastore
      // 0db: invokestatic a/cV.I ([Ljava/lang/Object;)Z
      // 0de: ifeq 1a6
      // 0e1: goto 0ee
      // 0e4: ldc2_w 1553478143646340899
      // 0e7: lload 2
      // 0e8: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: athrow
      // 0ee: aload 11
      // 0f0: goto 0fd
      // 0f3: ldc2_w 1553478143646340899
      // 0f6: lload 2
      // 0f7: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: athrow
      // 0fd: invokevirtual a/By.a0 ()La/pL;
      // 100: aload 4
      // 102: bipush 4
      // 103: aload 10
      // 105: ifnonnull 162
      // 108: istore 7
      // 10a: astore 8
      // 10c: astore 9
      // 10e: lload 2
      // 10f: lconst_0
      // 110: lcmp
      // 111: ifle 219
      // 114: lload 5
      // 116: aload 9
      // 118: aload 8
      // 11a: iload 7
      // 11c: bipush 4
      // 11d: anewarray 4
      // 120: dup_x1
      // 121: swap
      // 122: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 125: bipush 3
      // 126: swap
      // 127: aastore
      // 128: dup_x1
      // 129: swap
      // 12a: bipush 2
      // 12b: swap
      // 12c: aastore
      // 12d: dup_x1
      // 12e: swap
      // 12f: bipush 1
      // 130: swap
      // 131: aastore
      // 132: dup_x2
      // 133: dup_x2
      // 134: pop
      // 135: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 138: bipush 0
      // 139: swap
      // 13a: aastore
      // 13b: invokestatic a/cV.I ([Ljava/lang/Object;)Z
      // 13e: ifeq 1a6
      // 141: aload 11
      // 143: invokevirtual a/By.aT ()La/pL;
      // 146: aload 4
      // 148: sipush 16661
      // 14b: ldc2_w 4759238264367486872
      // 14e: lload 2
      // 14f: lxor
      // 150: invokedynamic o (IJ)I bsm=a/cV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: goto 162
      // 158: ldc2_w 1553478143646340899
      // 15b: lload 2
      // 15c: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: athrow
      // 162: istore 7
      // 164: astore 8
      // 166: astore 9
      // 168: lconst_0
      // 169: lload 2
      // 16a: lcmp
      // 16b: ifgt 219
      // 16e: lload 5
      // 170: aload 9
      // 172: aload 8
      // 174: iload 7
      // 176: bipush 4
      // 177: anewarray 4
      // 17a: dup_x1
      // 17b: swap
      // 17c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 17f: bipush 3
      // 180: swap
      // 181: aastore
      // 182: dup_x1
      // 183: swap
      // 184: bipush 2
      // 185: swap
      // 186: aastore
      // 187: dup_x1
      // 188: swap
      // 189: bipush 1
      // 18a: swap
      // 18b: aastore
      // 18c: dup_x2
      // 18d: dup_x2
      // 18e: pop
      // 18f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 192: bipush 0
      // 193: swap
      // 194: aastore
      // 195: invokestatic a/cV.I ([Ljava/lang/Object;)Z
      // 198: ifeq 1a6
      // 19b: return
      // 19c: ldc2_w 1553478143646340899
      // 19f: lload 2
      // 1a0: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: athrow
      // 1a6: aload 0
      // 1a7: new a/By
      // 1aa: dup
      // 1ab: new a/pL
      // 1ae: dup
      // 1af: aload 4
      // 1b1: bipush 0
      // 1b2: faload
      // 1b3: f2d
      // 1b4: aload 4
      // 1b6: bipush 1
      // 1b7: faload
      // 1b8: f2d
      // 1b9: invokespecial a/pL.<init> (DD)V
      // 1bc: new a/pL
      // 1bf: dup
      // 1c0: aload 4
      // 1c2: bipush 2
      // 1c3: faload
      // 1c4: f2d
      // 1c5: aload 4
      // 1c7: bipush 3
      // 1c8: faload
      // 1c9: f2d
      // 1ca: invokespecial a/pL.<init> (DD)V
      // 1cd: new a/pL
      // 1d0: dup
      // 1d1: aload 4
      // 1d3: bipush 4
      // 1d4: faload
      // 1d5: f2d
      // 1d6: aload 4
      // 1d8: bipush 5
      // 1d9: faload
      // 1da: f2d
      // 1db: invokespecial a/pL.<init> (DD)V
      // 1de: new a/pL
      // 1e1: dup
      // 1e2: aload 4
      // 1e4: sipush 16661
      // 1e7: ldc2_w 4759238264367486872
      // 1ea: lload 2
      // 1eb: lxor
      // 1ec: invokedynamic o (IJ)I bsm=a/cV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: faload
      // 1f2: f2d
      // 1f3: aload 4
      // 1f5: sipush 22525
      // 1f8: ldc2_w 831173297630478705
      // 1fb: lload 2
      // 1fc: lxor
      // 1fd: invokedynamic o (IJ)I bsm=a/cV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: faload
      // 203: f2d
      // 204: invokespecial a/pL.<init> (DD)V
      // 207: ldc2_w 1.5
      // 20a: invokespecial a/By.<init> (La/pL;La/pL;La/pL;La/pL;D)V
      // 20d: bipush 1
      // 20e: anewarray 4
      // 211: dup_x1
      // 212: swap
      // 213: bipush 0
      // 214: swap
      // 215: aastore
      // 216: invokevirtual a/cV.N ([Ljava/lang/Object;)V
      // 219: return
      // try (31 -> 35): 36 a/Pl
      // try (47 -> 83): 84 a/Pl
      // try (49 -> 91): 92 a/Pl
      // try (88 -> 129): 130 a/Pl
      // try (96 -> 135): 136 a/Pl
      // try (152 -> 191): 192 a/Pl
      // try (203 -> 235): 235 a/Pl
   }

   void c(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 8
      // 00c: dup
      // 00d: bipush 5
      // 00e: aaload
      // 00f: checkcast java/lang/Float
      // 012: invokevirtual java/lang/Float.floatValue ()F
      // 015: fstore 2
      // 016: dup
      // 017: bipush 2
      // 018: aaload
      // 019: checkcast java/lang/Double
      // 01c: invokevirtual java/lang/Double.doubleValue ()D
      // 01f: dstore 6
      // 021: dup
      // 022: bipush 1
      // 023: aaload
      // 024: checkcast java/lang/Float
      // 027: invokevirtual java/lang/Float.floatValue ()F
      // 02a: fstore 3
      // 02b: dup
      // 02c: bipush 4
      // 02d: aaload
      // 02e: checkcast java/lang/Double
      // 031: invokevirtual java/lang/Double.doubleValue ()D
      // 034: dstore 10
      // 036: dup
      // 037: bipush 0
      // 038: aaload
      // 039: checkcast java/lang/Long
      // 03c: invokevirtual java/lang/Long.longValue ()J
      // 03f: lstore 4
      // 041: pop
      // 042: getstatic a/cV.a J
      // 045: lload 4
      // 047: lxor
      // 048: lstore 4
      // 04a: ldc2_w -7788187213051656935
      // 04d: lload 4
      // 04f: invokedynamic V (JJ)[La/AY; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: astore 12
      // 056: aload 12
      // 058: aload 0
      // 059: getfield a/cV.K La/FO;
      // 05c: astore 14
      // 05e: ifnonnull 191
      // 061: aload 14
      // 063: instanceof a/NU
      // 066: ifeq 165
      // 069: goto 077
      // 06c: ldc2_w -7788367310592339642
      // 06f: lload 4
      // 071: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: athrow
      // 077: aload 14
      // 079: checkcast a/NU
      // 07c: astore 13
      // 07e: lload 4
      // 080: lconst_1
      // 081: lcmp
      // 082: ifle 08a
      // 085: aload 12
      // 087: ifnonnull 191
      // 08a: aload 13
      // 08c: invokevirtual a/NU.rY ()D
      // 08f: fload 3
      // 090: f2d
      // 091: dcmpl
      // 092: ifne 165
      // 095: goto 0a3
      // 098: ldc2_w -7788367310592339642
      // 09b: lload 4
      // 09d: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: athrow
      // 0a3: aload 13
      // 0a5: lconst_0
      // 0a6: lload 4
      // 0a8: lcmp
      // 0a9: ifge 0e6
      // 0ac: aload 12
      // 0ae: ifnonnull 0e6
      // 0b1: goto 0bf
      // 0b4: ldc2_w -7788367310592339642
      // 0b7: lload 4
      // 0b9: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: invokevirtual a/NU.rA ()D
      // 0c2: dload 6
      // 0c4: dcmpl
      // 0c5: ifne 165
      // 0c8: goto 0d6
      // 0cb: ldc2_w -7788367310592339642
      // 0ce: lload 4
      // 0d0: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: athrow
      // 0d6: aload 13
      // 0d8: goto 0e6
      // 0db: ldc2_w -7788367310592339642
      // 0de: lload 4
      // 0e0: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: athrow
      // 0e6: invokevirtual a/NU.rG ()D
      // 0e9: ldc2_w -5326632289736485650
      // 0ec: lload 4
      // 0ee: lcmp
      // 0ef: ifgt 13a
      // 0f2: aload 12
      // 0f4: ifnonnull 13a
      // 0f7: dload 8
      // 0f9: dcmpl
      // 0fa: ifne 165
      // 0fd: goto 10b
      // 100: ldc2_w -7788367310592339642
      // 103: lload 4
      // 105: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: athrow
      // 10b: aload 13
      // 10d: lload 4
      // 10f: ldc2_w 264076924362646524
      // 112: lcmp
      // 113: ifgt 150
      // 116: aload 12
      // 118: ifnonnull 150
      // 11b: goto 129
      // 11e: ldc2_w -7788367310592339642
      // 121: lload 4
      // 123: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: athrow
      // 129: invokevirtual a/NU.rp ()D
      // 12c: goto 13a
      // 12f: ldc2_w -7788367310592339642
      // 132: lload 4
      // 134: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: athrow
      // 13a: dload 10
      // 13c: dcmpl
      // 13d: ifne 165
      // 140: aload 13
      // 142: goto 150
      // 145: ldc2_w -7788367310592339642
      // 148: lload 4
      // 14a: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: athrow
      // 150: invokevirtual a/NU.rl ()D
      // 153: fload 2
      // 154: f2d
      // 155: dcmpl
      // 156: ifne 165
      // 159: return
      // 15a: ldc2_w -7788367310592339642
      // 15d: lload 4
      // 15f: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: athrow
      // 165: aload 0
      // 166: new a/NU
      // 169: dup
      // 16a: new a/pL
      // 16d: dup
      // 16e: fload 3
      // 16f: f2d
      // 170: fload 3
      // 171: f2d
      // 172: invokespecial a/pL.<init> (DD)V
      // 175: fload 3
      // 176: f2d
      // 177: fload 3
      // 178: f2d
      // 179: dload 6
      // 17b: dload 8
      // 17d: dload 10
      // 17f: fload 2
      // 180: f2d
      // 181: bipush 1
      // 182: invokespecial a/NU.<init> (La/pL;DDDDDDZ)V
      // 185: bipush 1
      // 186: anewarray 4
      // 189: dup_x1
      // 18a: swap
      // 18b: bipush 0
      // 18c: swap
      // 18d: aastore
      // 18e: invokevirtual a/cV.N ([Ljava/lang/Object;)V
      // 191: return
      // try (50 -> 54): 55 a/Pl
      // try (66 -> 74): 75 a/Pl
      // try (68 -> 86): 87 a/Pl
      // try (79 -> 95): 96 a/Pl
      // try (91 -> 101): 102 a/Pl
      // try (106 -> 116): 117 a/Pl
      // try (113 -> 128): 129 a/Pl
      // try (121 -> 134): 135 a/Pl
      // try (139 -> 143): 144 a/Pl
      // try (148 -> 154): 154 a/Pl
   }

   void T(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Float
      // 007: invokevirtual java/lang/Float.floatValue ()F
      // 00a: fstore 6
      // 00c: dup
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast java/lang/Integer
      // 012: invokevirtual java/lang/Integer.intValue ()I
      // 015: istore 5
      // 017: dup
      // 018: bipush 1
      // 019: aaload
      // 01a: checkcast java/lang/Float
      // 01d: invokevirtual java/lang/Float.floatValue ()F
      // 020: fstore 2
      // 021: dup
      // 022: bipush 0
      // 023: aaload
      // 024: checkcast java/lang/Long
      // 027: invokevirtual java/lang/Long.longValue ()J
      // 02a: lstore 3
      // 02b: pop
      // 02c: getstatic a/cV.a J
      // 02f: lload 3
      // 030: lxor
      // 031: lstore 3
      // 032: ldc2_w 5614462861424515865
      // 035: lload 3
      // 036: invokedynamic V (JJ)[La/AY; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: astore 7
      // 03d: aload 7
      // 03f: aload 0
      // 040: getfield a/cV.K La/FO;
      // 043: astore 9
      // 045: ifnonnull 104
      // 048: aload 9
      // 04a: instanceof a/IB
      // 04d: ifeq 0dc
      // 050: goto 05d
      // 053: ldc2_w 5614425184932253510
      // 056: lload 3
      // 057: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: athrow
      // 05d: aload 9
      // 05f: checkcast a/IB
      // 062: astore 8
      // 064: lload 3
      // 065: ldc2_w -665602868411621144
      // 068: lcmp
      // 069: ifle 071
      // 06c: aload 7
      // 06e: ifnonnull 104
      // 071: aload 8
      // 073: invokevirtual a/IB.gE ()D
      // 076: fload 2
      // 077: f2d
      // 078: dcmpl
      // 079: ifne 0dc
      // 07c: goto 089
      // 07f: ldc2_w 5614425184932253510
      // 082: lload 3
      // 083: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: athrow
      // 089: aload 8
      // 08b: lload 3
      // 08c: lconst_1
      // 08d: lcmp
      // 08e: iflt 0c7
      // 091: aload 7
      // 093: ifnonnull 0c7
      // 096: goto 0a3
      // 099: ldc2_w 5614425184932253510
      // 09c: lload 3
      // 09d: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: athrow
      // 0a3: invokevirtual a/IB.dy ()I
      // 0a6: iload 5
      // 0a8: if_icmpne 0dc
      // 0ab: goto 0b8
      // 0ae: ldc2_w 5614425184932253510
      // 0b1: lload 3
      // 0b2: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: athrow
      // 0b8: aload 8
      // 0ba: goto 0c7
      // 0bd: ldc2_w 5614425184932253510
      // 0c0: lload 3
      // 0c1: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: athrow
      // 0c7: invokevirtual a/IB.gm ()D
      // 0ca: fload 6
      // 0cc: f2d
      // 0cd: dcmpl
      // 0ce: ifne 0dc
      // 0d1: return
      // 0d2: ldc2_w 5614425184932253510
      // 0d5: lload 3
      // 0d6: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: athrow
      // 0dc: aload 0
      // 0dd: new a/IB
      // 0e0: dup
      // 0e1: new a/pL
      // 0e4: dup
      // 0e5: fload 2
      // 0e6: f2d
      // 0e7: fload 2
      // 0e8: f2d
      // 0e9: invokespecial a/pL.<init> (DD)V
      // 0ec: fload 2
      // 0ed: f2d
      // 0ee: iload 5
      // 0f0: dconst_0
      // 0f1: fload 6
      // 0f3: f2d
      // 0f4: dconst_1
      // 0f5: invokespecial a/IB.<init> (La/pL;DIDDD)V
      // 0f8: bipush 1
      // 0f9: anewarray 4
      // 0fc: dup_x1
      // 0fd: swap
      // 0fe: bipush 0
      // 0ff: swap
      // 100: aastore
      // 101: invokevirtual a/cV.N ([Ljava/lang/Object;)V
      // 104: return
      // try (38 -> 42): 43 a/Pl
      // try (54 -> 62): 63 a/Pl
      // try (56 -> 74): 75 a/Pl
      // try (67 -> 82): 83 a/Pl
      // try (79 -> 88): 89 a/Pl
      // try (93 -> 99): 99 a/Pl
   }

   FO k(Object[] var1) {
      return Objects.requireNonNull(this.K, null);
   }

   e_ D(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      AY[] var10000 = b<"V">(-6308454721571897728L, var2);
      e_ var5 = this.h;
      AY[] var4 = var10000;

      try {
         if (var4 != null) {
            return var5;
         }

         if (var5 != null) {
            return var5;
         }
      } catch (Pl var6) {
         throw b<"V">(var6, -6308636981829948705L, var2);
      }

      var5 = new e_(this.O, this.k(new Object[0]));
      this.h = var5;
      return var5;
   }

   ls e(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      AY[] var10000 = b<"V">(-3537092225273276390L, var2);
      ls var5 = this.U;
      AY[] var4 = var10000;

      try {
         if (var4 != null) {
            return var5;
         }

         if (var5 != null) {
            return var5;
         }
      } catch (Pl var6) {
         throw b<"V">(var6, -3537194255540138939L, var2);
      }

      var5 = this.k(new Object[0]).l();
      this.U = var5;
      return var5;
   }

   Ag q(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Float
      // 007: invokevirtual java/lang/Float.floatValue ()F
      // 00a: fstore 2
      // 00b: dup
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 4
      // 016: dup
      // 017: bipush 3
      // 018: aaload
      // 019: checkcast java/lang/Boolean
      // 01c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 01f: istore 6
      // 021: dup
      // 022: bipush 0
      // 023: aaload
      // 024: checkcast a/pD
      // 027: astore 3
      // 028: pop
      // 029: getstatic a/cV.a J
      // 02c: lload 4
      // 02e: lxor
      // 02f: lstore 4
      // 031: ldc2_w 4551990693850753496
      // 034: lload 4
      // 036: invokedynamic V (JJ)[La/AY; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: aload 0
      // 03c: getfield a/cV.z La/Ag;
      // 03f: astore 8
      // 041: astore 7
      // 043: aload 8
      // 045: ifnull 0ad
      // 048: aload 3
      // 049: aload 7
      // 04b: ifnonnull 0bc
      // 04e: goto 05c
      // 051: ldc2_w 4551747960453184903
      // 054: lload 4
      // 056: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: athrow
      // 05c: aload 0
      // 05d: getfield a/cV.M La/pD;
      // 060: if_acmpne 0ad
      // 063: goto 071
      // 066: ldc2_w 4551747960453184903
      // 069: lload 4
      // 06b: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: athrow
      // 071: fload 2
      // 072: aload 0
      // 073: getfield a/cV.J F
      // 076: fcmpl
      // 077: ldc2_w 5257702100617336403
      // 07a: lload 4
      // 07c: lcmp
      // 07d: iflt 0a6
      // 080: aload 7
      // 082: ifnonnull 0a6
      // 085: goto 093
      // 088: ldc2_w 4551747960453184903
      // 08b: lload 4
      // 08d: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: athrow
      // 093: ifne 0ad
      // 096: goto 0a4
      // 099: ldc2_w 4551747960453184903
      // 09c: lload 4
      // 09e: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: athrow
      // 0a4: iload 6
      // 0a6: aload 0
      // 0a7: getfield a/cV.H Z
      // 0aa: if_icmpeq 107
      // 0ad: aload 3
      // 0ae: goto 0bc
      // 0b1: ldc2_w 4551747960453184903
      // 0b4: lload 4
      // 0b6: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: athrow
      // 0bc: fload 2
      // 0bd: f2d
      // 0be: invokestatic a/LG.e (La/pD;D)La/LG;
      // 0c1: astore 9
      // 0c3: iload 6
      // 0c5: ifeq 0de
      // 0c8: aload 9
      // 0ca: getstatic a/sE.i La/sE;
      // 0cd: invokevirtual a/LG.T (La/sE;)La/LG;
      // 0d0: goto 0e6
      // 0d3: ldc2_w 4551747960453184903
      // 0d6: lload 4
      // 0d8: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: athrow
      // 0de: aload 9
      // 0e0: getstatic a/CEO.I La/CEO;
      // 0e3: invokevirtual a/LG.s (La/CEO;)La/LG;
      // 0e6: invokevirtual a/LG.i ()Ljava/util/Optional;
      // 0e9: invokevirtual java/util/Optional.orElseThrow ()Ljava/lang/Object;
      // 0ec: checkcast a/Ag
      // 0ef: astore 8
      // 0f1: aload 0
      // 0f2: aload 8
      // 0f4: putfield a/cV.z La/Ag;
      // 0f7: aload 0
      // 0f8: aload 3
      // 0f9: putfield a/cV.M La/pD;
      // 0fc: aload 0
      // 0fd: fload 2
      // 0fe: putfield a/cV.J F
      // 101: aload 0
      // 102: iload 6
      // 104: putfield a/cV.H Z
      // 107: aload 8
      // 109: areturn
      // try (36 -> 41): 42 a/Pl
      // try (38 -> 49): 50 a/Pl
      // try (46 -> 64): 65 a/Pl
      // try (54 -> 70): 71 a/Pl
      // try (76 -> 80): 81 a/Pl
      // try (89 -> 95): 95 a/Pl
   }

   private void N(Object[] var1) {
      this.K = (FO)var1[0];
      this.h = null;
      this.U = null;
   }

   private static boolean I(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 3
      // 03: aaload
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 5
      // 0c: dup
      // 0d: bipush 2
      // 0e: aaload
      // 0f: checkcast [F
      // 12: astore 4
      // 14: dup
      // 15: bipush 0
      // 16: aaload
      // 17: checkcast java/lang/Long
      // 1a: invokevirtual java/lang/Long.longValue ()J
      // 1d: lstore 1
      // 1e: dup
      // 1f: bipush 1
      // 20: aaload
      // 21: checkcast a/pL
      // 24: astore 3
      // 25: pop
      // 26: getstatic a/cV.a J
      // 29: lload 1
      // 2a: lxor
      // 2b: lstore 1
      // 2c: ldc2_w 1078572063587342340
      // 2f: lload 1
      // 30: invokedynamic V (JJ)[La/AY; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: astore 6
      // 37: aload 3
      // 38: aload 6
      // 3a: ifnonnull 65
      // 3d: invokevirtual a/pL.v5 ()D
      // 40: aload 4
      // 42: iload 5
      // 44: faload
      // 45: f2d
      // 46: dcmpl
      // 47: ifne 8a
      // 4a: goto 57
      // 4d: ldc2_w 1078399215886437467
      // 50: lload 1
      // 51: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: aload 3
      // 58: goto 65
      // 5b: ldc2_w 1078399215886437467
      // 5e: lload 1
      // 5f: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: invokevirtual a/pL.vD ()D
      // 68: aload 4
      // 6a: iload 5
      // 6c: bipush 1
      // 6d: iadd
      // 6e: faload
      // 6f: f2d
      // 70: dcmpl
      // 71: aload 6
      // 73: ifnonnull 87
      // 76: ifne 8a
      // 79: goto 86
      // 7c: ldc2_w 1078399215886437467
      // 7f: lload 1
      // 80: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/cV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: athrow
      // 86: bipush 1
      // 87: goto 8b
      // 8a: bipush 0
      // 8b: ireturn
      // try (32 -> 42): 43 a/Pl
      // try (35 -> 48): 49 a/Pl
      // try (53 -> 64): 65 a/Pl
   }

   static {
      a();
      long var0 = a ^ 83939649372246L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[2];
      int var5 = 0;
      String var6 = "/Ç\u007f¤f°£IP7\u007f«D \u0088\u0000";
      int var7 = "/Ç\u007f¤f°£IP7\u007f«D \u0088\u0000".length();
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
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 17154;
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
         throw new RuntimeException("a/cV", var15);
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
         throw new RuntimeException("a/cV" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 10;
         case 1 -> 62;
         case 2 -> 11;
         case 3 -> 2;
         case 4 -> 34;
         case 5 -> 23;
         case 6 -> 44;
         case 7 -> 29;
         case 8 -> 0;
         case 9 -> 27;
         case 10 -> 26;
         case 11 -> 8;
         case 12 -> 19;
         case 13 -> 48;
         case 14 -> 18;
         case 15 -> 47;
         case 16 -> 49;
         case 17 -> 33;
         case 18 -> 56;
         case 19 -> 13;
         case 20 -> 43;
         case 21 -> 15;
         case 22 -> 7;
         case 23 -> 63;
         case 24 -> 24;
         case 25 -> 6;
         case 26 -> 32;
         case 27 -> 4;
         case 28 -> 55;
         case 29 -> 52;
         case 30 -> 5;
         case 31 -> 36;
         case 32 -> 16;
         case 33 -> 14;
         case 34 -> 40;
         case 35 -> 54;
         case 36 -> 1;
         case 37 -> 57;
         case 38 -> 51;
         case 39 -> 12;
         case 40 -> 53;
         case 41 -> 22;
         case 42 -> 61;
         case 43 -> 31;
         case 44 -> 42;
         case 45 -> 21;
         case 46 -> 9;
         case 47 -> 30;
         case 48 -> 46;
         case 49 -> 50;
         case 50 -> 3;
         case 51 -> 39;
         case 52 -> 58;
         case 53 -> 20;
         case 54 -> 59;
         case 55 -> 38;
         case 56 -> 37;
         case 57 -> 35;
         case 58 -> 17;
         case 59 -> 60;
         case 60 -> 28;
         case 61 -> 45;
         case 62 -> 25;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      e[0] = "0\u001ch-";
      e[1] = "F6]f";
      e[2] = "1\u0019eu";
      e[3] = "Y\u0006v\u0007^\u00189";
      e[4] = "\u0003C52\u000fi\bL$}ng\u0003G '";
      e[5] = "oy'\u0001wKbuu>`!t18\u0004eC5n<>p\u0019q3(\\1Fu\t";
      e[6] = "9pQft;j!_$\r\u001f\u0000+H 5.1(\u0000\"hB";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, cV.class.getClassLoader());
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
            var12 = b(320276390006917L, 0L);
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
            var23 = b(320276390006917L, 0L);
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
            var23 = b(320276390006917L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'A' && var8 != 212 && var8 != 229 && var8 != 203) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 210) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'V') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'A') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 212) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 229) {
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
         throw new RuntimeException("a/cV" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
