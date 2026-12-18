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
import org.jspecify.annotations.Nullable;

public class me {
   private final kp K = new kp(2);
   private final gP g = new gP();
   private @Nullable Po j;
   private String q = "";
   private float o;
   private boolean A;
   private float t;
   private float X;
   private float s;
   private float D;
   private static int[] x;
   private static final long a = odd.BM(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[52];
   private static final String[] f = new String[52];

   public boolean R(Po param1, String param2, float param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/me.a J
      // 003: ldc2_w 12229668458115
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w -8044369569368362687
      // 00c: lload 4
      // 00e: invokedynamic u (JJ)[I bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 6
      // 015: aload 1
      // 016: aload 6
      // 018: ifnull 10c
      // 01b: aload 0
      // 01c: getfield a/me.j La/Po;
      // 01f: if_acmpne 0fc
      // 022: goto 030
      // 025: ldc2_w -8047707003657384507
      // 028: lload 4
      // 02a: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: athrow
      // 030: aload 2
      // 031: aload 0
      // 032: getfield a/me.q Ljava/lang/String;
      // 035: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 038: dup
      // 039: istore 12
      // 03b: aload 6
      // 03d: ifnull 088
      // 040: ifeq 069
      // 043: goto 051
      // 046: ldc2_w -8047707003657384507
      // 049: lload 4
      // 04b: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: athrow
      // 051: iload 12
      // 053: sipush 32400
      // 056: ldc2_w 9091402861138156967
      // 059: lload 4
      // 05b: lxor
      // 05c: invokedynamic g (IJ)I bsm=a/me.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: ixor
      // 062: istore 13
      // 064: aload 6
      // 066: ifnonnull 378
      // 069: iload 12
      // 06b: sipush 27755
      // 06e: ldc2_w 6163745896503906143
      // 071: lload 4
      // 073: lxor
      // 074: invokedynamic g (IJ)I bsm=a/me.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: ixor
      // 07a: goto 088
      // 07d: ldc2_w -8047707003657384507
      // 080: lload 4
      // 082: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: athrow
      // 088: istore 13
      // 08a: aload 6
      // 08c: ifnonnull 378
      // 08f: fload 3
      // 090: aload 0
      // 091: getfield a/me.o F
      // 094: fcmpl
      // 095: dup
      // 096: aload 6
      // 098: ifnull 0e4
      // 09b: goto 0a9
      // 09e: ldc2_w -8047707003657384507
      // 0a1: lload 4
      // 0a3: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: athrow
      // 0a9: istore 12
      // 0ab: ifne 0c6
      // 0ae: iload 12
      // 0b0: sipush 22726
      // 0b3: ldc2_w 1390008000310492144
      // 0b6: lload 4
      // 0b8: lxor
      // 0b9: invokedynamic g (IJ)I bsm=a/me.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: ixor
      // 0bf: istore 13
      // 0c1: aload 6
      // 0c3: ifnonnull 378
      // 0c6: iload 12
      // 0c8: sipush 30497
      // 0cb: ldc2_w 61685305678566420
      // 0ce: lload 4
      // 0d0: lxor
      // 0d1: invokedynamic g (IJ)I bsm=a/me.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: goto 0e4
      // 0d9: ldc2_w -8047707003657384507
      // 0dc: lload 4
      // 0de: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: athrow
      // 0e4: ixor
      // 0e5: istore 13
      // 0e7: aload 6
      // 0e9: ifnonnull 378
      // 0ec: aload 0
      // 0ed: getfield a/me.A Z
      // 0f0: ireturn
      // 0f1: ldc2_w -8047707003657384507
      // 0f4: lload 4
      // 0f6: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: athrow
      // 0fc: aload 0
      // 0fd: aload 1
      // 0fe: putfield a/me.j La/Po;
      // 101: aload 0
      // 102: aload 2
      // 103: putfield a/me.q Ljava/lang/String;
      // 106: aload 0
      // 107: fload 3
      // 108: putfield a/me.o F
      // 10b: aload 1
      // 10c: ldc2_w -8044135819846462743
      // 10f: lload 4
      // 111: invokedynamic j (JJ)La/tG; bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: fload 3
      // 117: ldc2_w -8044211411033200173
      // 11a: lload 4
      // 11c: invokedynamic j (JJ)La/fQ; bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: ldc2_w -8044460485165545397
      // 124: lload 4
      // 126: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;FLjava/lang/Object;JJ)La/a1; bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: astore 7
      // 12d: aload 1
      // 12e: aload 2
      // 12f: ldc2_w -8047878244809607501
      // 132: lload 4
      // 134: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: istore 8
      // 13b: aload 0
      // 13c: aload 7
      // 13e: ifnull 16b
      // 141: iload 8
      // 143: aload 6
      // 145: ifnull 168
      // 148: goto 156
      // 14b: ldc2_w -8047707003657384507
      // 14e: lload 4
      // 150: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: athrow
      // 156: iflt 16b
      // 159: goto 167
      // 15c: ldc2_w -8047707003657384507
      // 15f: lload 4
      // 161: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: athrow
      // 167: bipush 1
      // 168: goto 16c
      // 16b: bipush 0
      // 16c: putfield a/me.A Z
      // 16f: aload 0
      // 170: aload 6
      // 172: ifnull 1d8
      // 175: getfield a/me.A Z
      // 178: ifne 196
      // 17b: goto 189
      // 17e: ldc2_w -8047707003657384507
      // 181: lload 4
      // 183: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: athrow
      // 189: bipush 0
      // 18a: ireturn
      // 18b: ldc2_w -8047707003657384507
      // 18e: lload 4
      // 190: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: athrow
      // 196: aload 0
      // 197: getfield a/me.K La/kp;
      // 19a: new java/lang/String
      // 19d: dup
      // 19e: iload 8
      // 1a0: invokestatic java/lang/Character.toChars (I)[C
      // 1a3: invokespecial java/lang/String.<init> ([C)V
      // 1a6: ldc2_w -8044054243078699052
      // 1a9: lload 4
      // 1ab: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: aload 0
      // 1b1: getfield a/me.g La/gP;
      // 1b4: aload 0
      // 1b5: getfield a/me.K La/kp;
      // 1b8: aload 7
      // 1ba: ldc Infinity
      // 1bc: ldc2_w -8043498953334602275
      // 1bf: lload 4
      // 1c1: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;FJJ)Z bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c6: pop
      // 1c7: aload 7
      // 1c9: ldc2_w -8045109509251571854
      // 1cc: lload 4
      // 1ce: invokedynamic l (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d3: invokeinterface java/util/List.getFirst ()Ljava/lang/Object; 1
      // 1d8: checkcast a/eS
      // 1db: ldc2_w -8047746254222330464
      // 1de: lload 4
      // 1e0: invokedynamic l (Ljava/lang/Object;JJ)La/aO; bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: astore 9
      // 1e7: aload 9
      // 1e9: iload 8
      // 1eb: ldc2_w -8047547794382277138
      // 1ee: lload 4
      // 1f0: invokedynamic l (Ljava/lang/Object;IJJ)I bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f5: istore 10
      // 1f7: iload 10
      // 1f9: ifge 20b
      // 1fc: aconst_null
      // 1fd: goto 22d
      // 200: ldc2_w -8047707003657384507
      // 203: lload 4
      // 205: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20a: athrow
      // 20b: aload 9
      // 20d: ldc2_w -8043620943393985132
      // 210: lload 4
      // 212: invokedynamic l (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 217: iload 10
      // 219: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 21e: checkcast a/L4
      // 221: iload 8
      // 223: ldc2_w -8043946087732216378
      // 226: lload 4
      // 228: invokedynamic l (Ljava/lang/Object;IJJ)La/k_; bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22d: astore 11
      // 22f: aload 6
      // 231: ifnull 2d4
      // 234: aload 11
      // 236: ifnull 298
      // 239: goto 247
      // 23c: ldc2_w -8047707003657384507
      // 23f: lload 4
      // 241: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 246: athrow
      // 247: aload 11
      // 249: ldc2_w -8047425677006729738
      // 24c: lload 4
      // 24e: invokedynamic l (Ljava/lang/Object;JJ)D bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 253: aload 6
      // 255: ifnull 293
      // 258: goto 266
      // 25b: ldc2_w -8047707003657384507
      // 25e: lload 4
      // 260: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 265: athrow
      // 266: dconst_0
      // 267: dcmpg
      // 268: ifle 298
      // 26b: goto 279
      // 26e: ldc2_w -8047707003657384507
      // 271: lload 4
      // 273: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 278: athrow
      // 279: aload 11
      // 27b: ldc2_w -8044907693197133386
      // 27e: lload 4
      // 280: invokedynamic l (Ljava/lang/Object;JJ)D bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 285: goto 293
      // 288: ldc2_w -8047707003657384507
      // 28b: lload 4
      // 28d: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 292: athrow
      // 293: dconst_0
      // 294: dcmpg
      // 295: ifgt 2d9
      // 298: aload 0
      // 299: fconst_0
      // 29a: putfield a/me.t F
      // 29d: aload 0
      // 29e: fconst_0
      // 29f: putfield a/me.X F
      // 2a2: aload 0
      // 2a3: aload 0
      // 2a4: getfield a/me.g La/gP;
      // 2a7: ldc2_w -8044862914728652643
      // 2aa: lload 4
      // 2ac: invokedynamic l (Ljava/lang/Object;JJ)F bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b1: putfield a/me.s F
      // 2b4: aload 0
      // 2b5: aload 0
      // 2b6: getfield a/me.g La/gP;
      // 2b9: ldc2_w -8044112051398417702
      // 2bc: lload 4
      // 2be: invokedynamic l (Ljava/lang/Object;JJ)F bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c3: putfield a/me.D F
      // 2c6: goto 2d4
      // 2c9: ldc2_w -8047707003657384507
      // 2cc: lload 4
      // 2ce: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d3: athrow
      // 2d4: aload 6
      // 2d6: ifnonnull 346
      // 2d9: aload 0
      // 2da: aload 11
      // 2dc: ldc2_w -8044523415571604363
      // 2df: lload 4
      // 2e1: invokedynamic l (Ljava/lang/Object;JJ)D bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e6: fload 3
      // 2e7: f2d
      // 2e8: dmul
      // 2e9: d2f
      // 2ea: putfield a/me.t F
      // 2ed: aload 0
      // 2ee: aload 0
      // 2ef: getfield a/me.g La/gP;
      // 2f2: ldc2_w -8045031851268337690
      // 2f5: lload 4
      // 2f7: invokedynamic l (Ljava/lang/Object;JJ)F bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fc: aload 11
      // 2fe: ldc2_w -8043675098900483726
      // 301: lload 4
      // 303: invokedynamic l (Ljava/lang/Object;JJ)D bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 308: fload 3
      // 309: f2d
      // 30a: dmul
      // 30b: d2f
      // 30c: fsub
      // 30d: putfield a/me.X F
      // 310: aload 0
      // 311: aload 11
      // 313: ldc2_w -8047425677006729738
      // 316: lload 4
      // 318: invokedynamic l (Ljava/lang/Object;JJ)D bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31d: fload 3
      // 31e: f2d
      // 31f: dmul
      // 320: d2f
      // 321: putfield a/me.s F
      // 324: aload 0
      // 325: aload 11
      // 327: ldc2_w -8044907693197133386
      // 32a: lload 4
      // 32c: invokedynamic l (Ljava/lang/Object;JJ)D bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 331: fload 3
      // 332: f2d
      // 333: dmul
      // 334: d2f
      // 335: putfield a/me.D F
      // 338: goto 346
      // 33b: ldc2_w -8047707003657384507
      // 33e: lload 4
      // 340: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 345: athrow
      // 346: aload 0
      // 347: aload 0
      // 348: getfield a/me.g La/gP;
      // 34b: ldc2_w -8047505450634429194
      // 34e: lload 4
      // 350: invokedynamic l (Ljava/lang/Object;JJ)I bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 355: aload 6
      // 357: ifnull 36c
      // 35a: ifle 36f
      // 35d: goto 36b
      // 360: ldc2_w -8047707003657384507
      // 363: lload 4
      // 365: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36a: athrow
      // 36b: bipush 1
      // 36c: goto 370
      // 36f: bipush 0
      // 370: putfield a/me.A Z
      // 373: aload 0
      // 374: getfield a/me.A Z
      // 377: ireturn
      // 378: iload 13
      // 37a: iload 12
      // 37c: ixor
      // 37d: sipush 32400
      // 380: ldc2_w 9091402861138156967
      // 383: lload 4
      // 385: lxor
      // 386: invokedynamic g (IJ)I bsm=a/me.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38b: ixor
      // 38c: tableswitch 32 0 3 -765 -672 -656 -656
      // 3ac: aconst_null
      // 3ad: athrow
      // try (8 -> 14): 15 a/Pl
      // try (25 -> 28): 29 a/Pl
      // try (41 -> 50): 51 a/Pl
      // try (56 -> 65): 66 a/Pl
      // try (80 -> 88): 89 a/Pl
      // try (95 -> 100): 100 a/Pl
      // try (131 -> 137): 138 a/Pl
      // try (134 -> 143): 144 a/Pl
      // try (151 -> 157): 158 a/Pl
      // try (155 -> 164): 164 a/Pl
      // try (204 -> 208): 208 a/Pl
      // try (224 -> 228): 229 a/Pl
      // try (226 -> 239): 240 a/Pl
      // try (233 -> 247): 248 a/Pl
      // try (244 -> 256): 257 a/Pl
      // try (261 -> 284): 285 a/Pl
      // try (289 -> 337): 338 a/Pl
      // try (342 -> 351): 352 a/Pl
   }

   public void u(KN param1, float param2, float param3, float param4, float param5, float param6, float param7, Is param8) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/me.a J
      // 003: ldc2_w 36488501362950
      // 006: lxor
      // 007: lstore 9
      // 009: ldc2_w 6906694781694705348
      // 00c: lload 9
      // 00e: invokedynamic u (JJ)[I bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 11
      // 015: aload 0
      // 016: getfield a/me.A Z
      // 019: aload 11
      // 01b: ifnull 054
      // 01e: ifeq 057
      // 021: goto 02f
      // 024: ldc2_w 6905679791412134464
      // 027: lload 9
      // 029: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: athrow
      // 02f: fload 7
      // 031: aload 11
      // 033: ifnull 07c
      // 036: goto 044
      // 039: ldc2_w 6905679791412134464
      // 03c: lload 9
      // 03e: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: athrow
      // 044: fconst_0
      // 045: fcmpg
      // 046: goto 054
      // 049: ldc2_w 6905679791412134464
      // 04c: lload 9
      // 04e: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: athrow
      // 054: ifgt 058
      // 057: return
      // 058: aload 1
      // 059: ldc2_w 6906830055224217164
      // 05c: lload 9
      // 05e: invokedynamic l (Ljava/lang/Object;JJ)V bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: aload 1
      // 064: fload 2
      // 065: fload 4
      // 067: fconst_2
      // 068: fdiv
      // 069: fadd
      // 06a: fload 3
      // 06b: fload 5
      // 06d: fconst_2
      // 06e: fdiv
      // 06f: fadd
      // 070: ldc2_w 6905145637633639366
      // 073: lload 9
      // 075: invokedynamic l (Ljava/lang/Object;FFJJ)V bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: fload 6
      // 07c: aload 11
      // 07e: ifnull 0b6
      // 081: fconst_0
      // 082: fcmpl
      // 083: ifeq 0b4
      // 086: goto 094
      // 089: ldc2_w 6905679791412134464
      // 08c: lload 9
      // 08e: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: athrow
      // 094: aload 1
      // 095: fload 6
      // 097: f2d
      // 098: invokestatic java/lang/Math.toRadians (D)D
      // 09b: d2f
      // 09c: ldc2_w 6907251540484351914
      // 09f: lload 9
      // 0a1: invokedynamic l (Ljava/lang/Object;FJJ)V bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: goto 0b4
      // 0a9: ldc2_w 6905679791412134464
      // 0ac: lload 9
      // 0ae: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: athrow
      // 0b4: fload 7
      // 0b6: fconst_1
      // 0b7: fcmpl
      // 0b8: ifeq 0d8
      // 0bb: aload 1
      // 0bc: fload 7
      // 0be: fload 7
      // 0c0: ldc2_w 6907369626911630005
      // 0c3: lload 9
      // 0c5: invokedynamic l (Ljava/lang/Object;FFJJ)V bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: goto 0d8
      // 0cd: ldc2_w 6905679791412134464
      // 0d0: lload 9
      // 0d2: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: athrow
      // 0d8: aload 1
      // 0d9: aload 0
      // 0da: getfield a/me.g La/gP;
      // 0dd: aload 0
      // 0de: getfield a/me.s F
      // 0e1: fneg
      // 0e2: fconst_2
      // 0e3: fdiv
      // 0e4: aload 0
      // 0e5: getfield a/me.t F
      // 0e8: fsub
      // 0e9: aload 0
      // 0ea: getfield a/me.D F
      // 0ed: fneg
      // 0ee: fconst_2
      // 0ef: fdiv
      // 0f0: aload 0
      // 0f1: getfield a/me.X F
      // 0f4: fsub
      // 0f5: aload 8
      // 0f7: ldc2_w 6905561907424862740
      // 0fa: lload 9
      // 0fc: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;FFLjava/lang/Object;JJ)V bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: aload 1
      // 102: ldc2_w 6907040631854990994
      // 105: lload 9
      // 107: invokedynamic l (Ljava/lang/Object;JJ)V bsm=a/me.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: return
      // try (8 -> 13): 14 a/Pl
      // try (12 -> 21): 22 a/Pl
      // try (18 -> 28): 29 a/Pl
      // try (54 -> 59): 60 a/Pl
      // try (56 -> 72): 73 a/Pl
      // try (78 -> 87): 88 a/Pl
   }

   public static void T(int[] var0) {
      x = var0;
   }

   public static int[] q() {
      return x;
   }

   static {
      long var11 = a ^ 103081498148767L;
      a();
      int[] var10000 = new int[3];
      b<"u">(var10000, -6826631820144272812L, var11);
      Cipher var0;
      Cipher var14 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var14.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[4];
      int var3 = 0;
      String var4 = "Bw¹+\tE\u0012K\n\u0085]å±\u0094\u008eT";
      int var5 = "Bw¹+\tE\u0012K\n\u0085]å±\u0094\u008eT".length();
      byte var2 = 0;

      label23:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var15 = var6;
         var10001 = var3++;
         long var18 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var20 = -1;

         while (true) {
            long var8 = var18;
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
            long var22 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var20) {
               case 0:
                  var15[var10001] = var22;
                  if (var2 >= var5) {
                     b = var6;
                     c = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var15[var10001] = var22;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "ß\u0098¨¤\u0080ë5\u0093p@EÃÁR\u008a\u000f";
                  var5 = "ß\u0098¨¤\u0080ë5\u0093p@EÃÁR\u008a\u000f".length();
                  var2 = 0;
            }

            byte var17 = var2;
            var2 += 8;
            var7 = var4.substring(var17, var2).getBytes("ISO-8859-1");
            var15 = var6;
            var10001 = var3++;
            var18 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var20 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 29538;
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
         throw new RuntimeException("a/me", var15);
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
         throw new RuntimeException("a/me" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 2;
         case 1 -> 22;
         case 2 -> 10;
         case 3 -> 30;
         case 4 -> 23;
         case 5 -> 55;
         case 6 -> 5;
         case 7 -> 60;
         case 8 -> 7;
         case 9 -> 40;
         case 10 -> 58;
         case 11 -> 11;
         case 12 -> 42;
         case 13 -> 20;
         case 14 -> 56;
         case 15 -> 43;
         case 16 -> 39;
         case 17 -> 17;
         case 18 -> 18;
         case 19 -> 48;
         case 20 -> 16;
         case 21 -> 26;
         case 22 -> 33;
         case 23 -> 52;
         case 24 -> 32;
         case 25 -> 59;
         case 26 -> 54;
         case 27 -> 63;
         case 28 -> 19;
         case 29 -> 44;
         case 30 -> 35;
         case 31 -> 12;
         case 32 -> 37;
         case 33 -> 47;
         case 34 -> 61;
         case 35 -> 31;
         case 36 -> 57;
         case 37 -> 62;
         case 38 -> 49;
         case 39 -> 53;
         case 40 -> 0;
         case 41 -> 14;
         case 42 -> 24;
         case 43 -> 51;
         case 44 -> 45;
         case 45 -> 1;
         case 46 -> 46;
         case 47 -> 50;
         case 48 -> 34;
         case 49 -> 29;
         case 50 -> 15;
         case 51 -> 41;
         case 52 -> 13;
         case 53 -> 3;
         case 54 -> 28;
         case 55 -> 9;
         case 56 -> 27;
         case 57 -> 21;
         case 58 -> 4;
         case 59 -> 6;
         case 60 -> 38;
         case 61 -> 36;
         case 62 -> 8;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      e[0] = "k\u0006qt";
      e[1] = "E$O\n";
      e[2] = "`w\u0005?";
      e[3] = float.class;
      f[3] = "java/lang/Float";
      e[4] = boolean.class;
      f[4] = "java/lang/Boolean";
      e[5] = "R376";
      e[6] = "B~hyGeIqy6*aImM}\u0018|Mq}}";
      e[7] = int.class;
      f[7] = "java/lang/Integer";
      e[8] = "MX\u001b:";
      e[9] = "\u0013zm ";
      e[10] = "#6%\u0011";
      e[11] = "\u0018F2s";
      e[12] = "8\"zX";
      e[13] = "hV~z";
      e[14] = "|W\n#";
      e[15] = double.class;
      f[15] = "java/lang/Double";
      e[16] = "cE";
      e[17] = "ecuk";
      e[18] = "^Xl64w@PvyVkGM";
      e[19] = void.class;
      f[19] = "java/lang/Void";
      e[20] = "xc";
      e[21] = "(:O`";
      e[22] = "\"Q\u0012X";
      e[23] = "@#*J\u0003\u000fK,;\u0005b\u0001@'?_";
      e[24] = "Y+K75.YbR1YI49C0gjO?\u00108Y/R5T0eeDbLScsZ'Ko)e\r?(=!zW#A6+n\t[D0;xW4\u0010*bm4";
      e[25] = "Q\u000f\u0000\u0017K'R\bI\u00155 jLTLKaS\u0016\u0001\u0018L]WLK\u001e\\0\u0015OZ\u000e5";
      e[26] = "\u007fNyjr\u0002<[h`\u0000\u0001B\fb6z\t,Pzzbh|H)}a\u0006 Pee\u0000";
      e[27] = "\\P!\u0005Z\u000e\u000b\u0016f\u00064*=*-P\tQ\u0001I\"Z\u0004\u0016l";
      e[28] = "\u0001?\u0003\u000fEf\u000e5\u000eH(e08\u0002AAl]z\u0001PQ\u0005\r9NXAhO:_H(";
      e[29] = "D\u0019\b0B0DP\u00116.i)S\r:Rh\u0015\u0019\u001bmJ\u000b\u0013\u000f\u0005(M7Y\u0019R0.gJ\u000b\u00067A3PR\u0013T";
      e[30] = "o2S\u0014o]\u007fmR\u0011\u0000+W\u000b\u0006\b:\u001c:e\u0003\tq\\\u0006";
      e[31] = "T6\u0000\u00133xRe\b->\u0003\u000ba\u0013D%nIb\u0002TL";
      e[32] = "\u001c*OB8V\u001ccVDT<q`JH(\u000eM*\\\u001f0m\u001d9NK7\u0002I#\u0017^T";
      e[33] = ";k\u0000}\"\u001c\"7\u0011\u007fA7PfW3(\u001f=$T\"8v9bW .N)=V%A";
      e[34] = "\u007f=6z\u001eU\u007ft/|r0\u0012w3p\u000e\r.=%'\u0016n(+;b\u0011Rb=lzr\u0002q/8}\u001dVkv-\u001e";
      e[35] = "\f\u0011m' `O\u0004|-RV1\u0000l6>rO\u001ff,/\n]\u000en'1e\t\u001472R";
      e[36] = "rp`e4s}zm\"YW\u001aJ6>>r\"7$\"btC";
      e[37] = "W\u0007a\u0006|MGX`\u0003\u0013;G>4\u001a)\f\u0002P1\u001bbL>";
      e[38] = ">\u007f&+\\x8,.\u0015I\u0003e) k\\obju*#:'/7xBma}5\u0015\u0019e2h&)SsepE/]m`$5z\u0012{%\u0014";
      e[39] = ":Znyj.:\u0013w\u007f\u0006mWFn\u007fkv8\u0012t&~\u0015";
      e[40] = "`\u001epLj{c\u00199N\u0014S[_:T/9g\u0000wS%\u0001a\u0007%Pw=+\u0011rH\u00141kQ{\u001dih9\u000et,-z`\u0013&Mz<2\u0011K";
      e[41] = "!\u0002kFk'1]jC\u0004Q5;>Z>ftU;[u&H";
      e[42] = "T\nYrF-TC@t*L9\u0016YtGuVBC-R\u0016";
      e[43] = "w\u001b\u0013^Ij4\u000e\u0002T;yJ\n\u0012OWx4\u0015\u0018UF\u0000";
      e[44] = "v8\u0013\\y7)u\u0014VAkHw\u001a\u001fz3t(W\u0018p";
      e[45] = "\u000bc5hk\u0011R1jgZ-;c5hj]F:g7e";
      e[46] = "\u0018C\u0012:V\u0010\u001f\u0000G{)2!B\u0018\u007fW@\u0018\u0018M+P|M\u001d\u0015)J\u0013\u0019\u0007L<)";
      e[47] = "\bUQ\u0017H\u0015\u000e\u0006Y)VnPX\\UTR\u001aN\u000bM7";
      e[48] = "e\br{CVc[zEv-=\u0005\u007f9_\u0011w\u0013(!<";
      e[49] = "BV\u000ef\u0006\u0000\u0015\u0010\\dk.0-^q\f\u0003\u001aPLmP\u0005{";
      e[50] = "\u0012NJ_%o\u0014\u001dBa=\u0014JCG\u001d9(\u0000U\u0010\u0005Z";
      e[51] = "R\u0019\u0019u-gBF\u0018pB\u0011_ Lix&\u0007NIh3f;";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, me.class.getClassLoader());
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
            var12 = b(1664061121747175L, 0L);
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
            var23 = b(1664061121747175L, 0L);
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
            var23 = b(1664061121747175L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 238 && var8 != 'M' && var8 != 'j' && var8 != 255) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'l') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'u') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 238) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'M') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'j') {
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
         throw new RuntimeException("a/me" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
