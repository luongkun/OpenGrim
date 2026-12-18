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

public class CFB {
   private static String v;
   private static final long a = odd.Ks(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[12];
   private static final String[] f = new String[12];

   public static List<eM> c(String param0, od param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CFB.a J
      // 003: ldc2_w 38287703213807
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 101697150451258
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: ldc2_w -489986949355869343
      // 014: lload 2
      // 015: invokedynamic q (JJ)Ljava/lang/String; bsm=a/CFB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: new java/util/ArrayList
      // 01d: dup
      // 01e: invokespecial java/util/ArrayList.<init> ()V
      // 021: astore 7
      // 023: astore 6
      // 025: aload 1
      // 026: invokevirtual a/od.m ()I
      // 029: sipush 20018
      // 02c: ldc2_w 8816575884011465638
      // 02f: lload 2
      // 030: lxor
      // 031: invokedynamic e (IJ)I bsm=a/CFB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: iand
      // 037: istore 8
      // 039: new a/eJ
      // 03c: dup
      // 03d: iload 8
      // 03f: invokespecial a/eJ.<init> (I)V
      // 042: astore 9
      // 044: new java/lang/StringBuilder
      // 047: dup
      // 048: invokespecial java/lang/StringBuilder.<init> ()V
      // 04b: astore 10
      // 04d: bipush 0
      // 04e: istore 11
      // 050: iload 11
      // 052: aload 0
      // 053: invokevirtual java/lang/String.length ()I
      // 056: if_icmpge 2cd
      // 059: aload 0
      // 05a: iload 11
      // 05c: invokevirtual java/lang/String.charAt (I)C
      // 05f: istore 12
      // 061: aload 6
      // 063: ifnull 31a
      // 066: iload 12
      // 068: aload 6
      // 06a: ifnull 0ba
      // 06d: goto 07a
      // 070: ldc2_w -490655760450389764
      // 073: lload 2
      // 074: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: athrow
      // 07a: sipush 23117
      // 07d: ldc2_w 212804517115887576
      // 080: lload 2
      // 081: lxor
      // 082: invokedynamic e (IJ)I bsm=a/CFB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: if_icmpne 2b0
      // 08a: goto 097
      // 08d: ldc2_w -490655760450389764
      // 090: lload 2
      // 091: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: athrow
      // 097: iload 11
      // 099: aload 6
      // 09b: ifnull 0d3
      // 09e: goto 0ab
      // 0a1: ldc2_w -490655760450389764
      // 0a4: lload 2
      // 0a5: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: athrow
      // 0ab: bipush 1
      // 0ac: iadd
      // 0ad: goto 0ba
      // 0b0: ldc2_w -490655760450389764
      // 0b3: lload 2
      // 0b4: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: athrow
      // 0ba: aload 0
      // 0bb: invokevirtual java/lang/String.length ()I
      // 0be: if_icmpge 2b0
      // 0c1: aload 10
      // 0c3: invokevirtual java/lang/StringBuilder.isEmpty ()Z
      // 0c6: goto 0d3
      // 0c9: ldc2_w -490655760450389764
      // 0cc: lload 2
      // 0cd: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: athrow
      // 0d3: aload 6
      // 0d5: ifnull 12d
      // 0d8: ifne 121
      // 0db: goto 0e8
      // 0de: ldc2_w -490655760450389764
      // 0e1: lload 2
      // 0e2: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: athrow
      // 0e8: aload 7
      // 0ea: aload 9
      // 0ec: aload 10
      // 0ee: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0f1: lload 4
      // 0f3: bipush 2
      // 0f4: anewarray 4
      // 0f7: dup_x2
      // 0f8: dup_x2
      // 0f9: pop
      // 0fa: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fd: bipush 1
      // 0fe: swap
      // 0ff: aastore
      // 100: dup_x1
      // 101: swap
      // 102: bipush 0
      // 103: swap
      // 104: aastore
      // 105: invokevirtual a/eJ.O ([Ljava/lang/Object;)La/eM;
      // 108: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 10d: pop
      // 10e: aload 10
      // 110: bipush 0
      // 111: invokevirtual java/lang/StringBuilder.setLength (I)V
      // 114: goto 121
      // 117: ldc2_w -490655760450389764
      // 11a: lload 2
      // 11b: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: athrow
      // 121: aload 0
      // 122: iinc 11 1
      // 125: iload 11
      // 127: invokevirtual java/lang/String.charAt (I)C
      // 12a: invokestatic java/lang/Character.toLowerCase (C)C
      // 12d: istore 13
      // 12f: iload 13
      // 131: aload 6
      // 133: ifnull 1a4
      // 136: invokestatic a/Kf.n (C)Z
      // 139: ifeq 1a2
      // 13c: goto 149
      // 13f: ldc2_w -490655760450389764
      // 142: lload 2
      // 143: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: athrow
      // 149: new a/eJ
      // 14c: dup
      // 14d: iload 13
      // 14f: aload 1
      // 150: invokevirtual a/od.S ()F
      // 153: invokestatic a/Kf.D (CF)La/od;
      // 156: invokevirtual a/od.m ()I
      // 159: sipush 20018
      // 15c: ldc2_w 8816575884011465638
      // 15f: lload 2
      // 160: lxor
      // 161: invokedynamic e (IJ)I bsm=a/CFB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: iand
      // 167: invokespecial a/eJ.<init> (I)V
      // 16a: astore 9
      // 16c: aload 6
      // 16e: ifnonnull 2c5
      // 171: ldc2_w -489828674732525271
      // 174: lload 2
      // 175: invokedynamic q (JJ)Z bsm=a/CFB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: ifeq 198
      // 17d: goto 18a
      // 180: ldc2_w -490655760450389764
      // 183: lload 2
      // 184: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: athrow
      // 18a: bipush 0
      // 18b: goto 199
      // 18e: ldc2_w -490655760450389764
      // 191: lload 2
      // 192: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: athrow
      // 198: bipush 1
      // 199: ldc2_w -489935017452638461
      // 19c: lload 2
      // 19d: invokedynamic q (ZJJ)V bsm=a/CFB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: iload 13
      // 1a4: tableswitch 226 107 114 192 48 156 120 84 226 226 210
      // 1d4: aload 9
      // 1d6: sipush 17004
      // 1d9: ldc2_w 4863875544201553914
      // 1dc: lload 2
      // 1dd: lxor
      // 1de: invokedynamic e (IJ)I bsm=a/CFB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: putfield a/eJ.V Z
      // 1e6: aload 6
      // 1e8: ifnonnull 2c5
      // 1eb: goto 1f8
      // 1ee: ldc2_w -490655760450389764
      // 1f1: lload 2
      // 1f2: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: athrow
      // 1f8: aload 9
      // 1fa: sipush 17004
      // 1fd: ldc2_w 4863875544201553914
      // 200: lload 2
      // 201: lxor
      // 202: invokedynamic e (IJ)I bsm=a/CFB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 207: putfield a/eJ.l Z
      // 20a: aload 6
      // 20c: ifnonnull 2c5
      // 20f: goto 21c
      // 212: ldc2_w -490655760450389764
      // 215: lload 2
      // 216: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b: athrow
      // 21c: aload 9
      // 21e: sipush 17004
      // 221: ldc2_w 4863875544201553914
      // 224: lload 2
      // 225: lxor
      // 226: invokedynamic e (IJ)I bsm=a/CFB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22b: putfield a/eJ.H Z
      // 22e: aload 6
      // 230: ifnonnull 2c5
      // 233: goto 240
      // 236: ldc2_w -490655760450389764
      // 239: lload 2
      // 23a: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23f: athrow
      // 240: aload 9
      // 242: sipush 17004
      // 245: ldc2_w 4863875544201553914
      // 248: lload 2
      // 249: lxor
      // 24a: invokedynamic e (IJ)I bsm=a/CFB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24f: putfield a/eJ.j Z
      // 252: aload 6
      // 254: ifnonnull 2c5
      // 257: goto 264
      // 25a: ldc2_w -490655760450389764
      // 25d: lload 2
      // 25e: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 263: athrow
      // 264: aload 6
      // 266: ifnonnull 2c5
      // 269: goto 276
      // 26c: ldc2_w -490655760450389764
      // 26f: lload 2
      // 270: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 275: athrow
      // 276: new a/eJ
      // 279: dup
      // 27a: iload 8
      // 27c: invokespecial a/eJ.<init> (I)V
      // 27f: astore 9
      // 281: aload 6
      // 283: ifnonnull 2c5
      // 286: aload 10
      // 288: sipush 23117
      // 28b: ldc2_w 212804517115887576
      // 28e: lload 2
      // 28f: lxor
      // 290: invokedynamic e (IJ)I bsm=a/CFB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 295: invokevirtual java/lang/StringBuilder.append (C)Ljava/lang/StringBuilder;
      // 298: iload 13
      // 29a: invokevirtual java/lang/StringBuilder.append (C)Ljava/lang/StringBuilder;
      // 29d: pop
      // 29e: aload 6
      // 2a0: ifnonnull 2c5
      // 2a3: goto 2b0
      // 2a6: ldc2_w -490655760450389764
      // 2a9: lload 2
      // 2aa: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2af: athrow
      // 2b0: aload 10
      // 2b2: iload 12
      // 2b4: invokevirtual java/lang/StringBuilder.append (C)Ljava/lang/StringBuilder;
      // 2b7: pop
      // 2b8: goto 2c5
      // 2bb: ldc2_w -490655760450389764
      // 2be: lload 2
      // 2bf: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c4: athrow
      // 2c5: iinc 11 1
      // 2c8: aload 6
      // 2ca: ifnonnull 050
      // 2cd: aload 10
      // 2cf: invokevirtual java/lang/StringBuilder.isEmpty ()Z
      // 2d2: aload 6
      // 2d4: ifnull 319
      // 2d7: ifne 31a
      // 2da: goto 2e7
      // 2dd: ldc2_w -490655760450389764
      // 2e0: lload 2
      // 2e1: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e6: athrow
      // 2e7: aload 7
      // 2e9: aload 9
      // 2eb: aload 10
      // 2ed: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 2f0: lload 4
      // 2f2: bipush 2
      // 2f3: anewarray 4
      // 2f6: dup_x2
      // 2f7: dup_x2
      // 2f8: pop
      // 2f9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2fc: bipush 1
      // 2fd: swap
      // 2fe: aastore
      // 2ff: dup_x1
      // 300: swap
      // 301: bipush 0
      // 302: swap
      // 303: aastore
      // 304: invokevirtual a/eJ.O ([Ljava/lang/Object;)La/eM;
      // 307: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 30c: goto 319
      // 30f: ldc2_w -490655760450389764
      // 312: lload 2
      // 313: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 318: athrow
      // 319: pop
      // 31a: aload 7
      // 31c: areturn
      // try (46 -> 51): 52 a/Pl
      // try (48 -> 62): 63 a/Pl
      // try (56 -> 70): 71 a/Pl
      // try (67 -> 77): 78 a/Pl
      // try (82 -> 87): 88 a/Pl
      // try (92 -> 95): 96 a/Pl
      // try (94 -> 125): 126 a/Pl
      // try (136 -> 141): 142 a/Pl
      // try (161 -> 167): 168 a/Pl
      // try (163 -> 174): 174 a/Pl
      // try (183 -> 193): 194 a/Pl
      // try (184 -> 207): 208 a/Pl
      // try (198 -> 221): 222 a/Pl
      // try (212 -> 235): 236 a/Pl
      // try (226 -> 242): 243 a/Pl
      // try (252 -> 266): 267 a/Pl
      // try (254 -> 275): 276 a/Pl
      // try (283 -> 288): 289 a/Pl
      // try (287 -> 314): 315 a/Pl
   }

   public static List<eM> B(int[] var0, od var1) {
      return c(cb.p(var0), var1);
   }

   public static void L(String var0) {
      v = var0;
   }

   public static String J() {
      return v;
   }

   static {
      long var11 = a ^ 109420651675998L;
      a();
      b<"q">("X5dMkb", -107268726041395849L, var11);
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
      String var4 = "@\fÊý£×\u000e\u000bð;É¶¤l\u0006\u008e\u009a|íYÈ\u009a'_";
      int var5 = "@\fÊý£×\u000e\u000bð;É¶¤l\u0006\u008e\u009a|íYÈ\u009a'_".length();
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
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 23717;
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
         throw new RuntimeException("a/CFB", var15);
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
         throw new RuntimeException("a/CFB" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 63;
         case 1 -> 31;
         case 2 -> 43;
         case 3 -> 34;
         case 4 -> 14;
         case 5 -> 7;
         case 6 -> 30;
         case 7 -> 51;
         case 8 -> 28;
         case 9 -> 49;
         case 10 -> 24;
         case 11 -> 40;
         case 12 -> 16;
         case 13 -> 21;
         case 14 -> 23;
         case 15 -> 37;
         case 16 -> 29;
         case 17 -> 22;
         case 18 -> 62;
         case 19 -> 19;
         case 20 -> 48;
         case 21 -> 4;
         case 22 -> 45;
         case 23 -> 35;
         case 24 -> 57;
         case 25 -> 2;
         case 26 -> 59;
         case 27 -> 32;
         case 28 -> 18;
         case 29 -> 6;
         case 30 -> 52;
         case 31 -> 47;
         case 32 -> 12;
         case 33 -> 36;
         case 34 -> 15;
         case 35 -> 61;
         case 36 -> 10;
         case 37 -> 44;
         case 38 -> 53;
         case 39 -> 0;
         case 40 -> 56;
         case 41 -> 20;
         case 42 -> 8;
         case 43 -> 3;
         case 44 -> 42;
         case 45 -> 26;
         case 46 -> 39;
         case 47 -> 38;
         case 48 -> 5;
         case 49 -> 60;
         case 50 -> 54;
         case 51 -> 58;
         case 52 -> 33;
         case 53 -> 50;
         case 54 -> 1;
         case 55 -> 11;
         case 56 -> 46;
         case 57 -> 55;
         case 58 -> 27;
         case 59 -> 17;
         case 60 -> 41;
         case 61 -> 9;
         case 62 -> 13;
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
      e[0] = "[4\"G[";
      e[1] = "i\u0000IW:_b\u000fX\u0018GGq\bQQ";
      e[2] = void.class;
      f[2] = "java/lang/Void";
      e[3] = "\u000b\u001dnH";
      e[4] = "i[\"U";
      e[5] = boolean.class;
      f[5] = "java/lang/Boolean";
      e[6] = "?\u0007/L?\u000e4\b>\u0003^\u0000?\u0003:Y";
      e[7] = "ylD\u0016It~2\f-\u0019J(%\b\u0014\u0019!i8]\u0016ppk`\rD\u001b1v5\u000f-";
      e[8] = "j\u000e\u0018@N\u001dmPP{5#}A\u0004\u0004\u0013M?_\u0015{";
      e[9] = "EWBZvd\u001ePD\u0015\u0004b~SF\u00164sCRH\u0004y\u001aG\fD\u000ez\u007f\u0007\u0014E\u001d\u0004";
      e[10] = "\u007fu\u0019G5Bx+Q|H|h:\u0005\u0003h\u0012*$\u0014|5\u0018h/\u0017\u0019u\u0000i<i";
      e[11] = "@c+&<(\u001bd-iN6{g/j~?Ff!x3V";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, CFB.class.getClassLoader());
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
            var12 = b(492412899482504L, 0L);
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
            var23 = b(492412899482504L, 0L);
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
            var23 = b(492412899482504L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'c' && var8 != 252 && var8 != 225 && var8 != 214) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 209) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'q') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'c') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 252) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 225) {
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
         throw new RuntimeException("a/CFB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
