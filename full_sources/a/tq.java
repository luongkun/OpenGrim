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

public class tq {
   private final CD z;
   private final boolean r;
   private OB[] t;
   private int I;
   private static final long a = odd.DW(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[31];
   private static final String[] f = new String[31];

   tq(CD var1, int var2, short var3, short var4, boolean var5) {
      long var6 = ((long)var2 << 32 | (long)var3 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ a;
      super();
      this.t = new OB[a<"n">(22163, 1891766489980275006L ^ var6)];
      this.z = var1;
      this.r = var5;
   }

   void M(Object[] param1) {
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
      // 004: checkcast a/CPg
      // 007: astore 4
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: getstatic a/tq.a J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: lload 2
      // 01b: dup2
      // 01c: ldc2_w 1474538408019
      // 01f: lxor
      // 020: lstore 5
      // 022: dup2
      // 023: ldc2_w 32384150200598
      // 026: lxor
      // 027: lstore 7
      // 029: dup2
      // 02a: ldc2_w 46564711418074
      // 02d: lxor
      // 02e: lstore 9
      // 030: pop2
      // 031: ldc2_w 415804413348443183
      // 034: lload 2
      // 035: invokedynamic ¢ (JJ)I bsm=a/tq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: lload 7
      // 03c: aload 4
      // 03e: bipush 2
      // 03f: anewarray 4
      // 042: dup_x1
      // 043: swap
      // 044: bipush 1
      // 045: swap
      // 046: aastore
      // 047: dup_x2
      // 048: dup_x2
      // 049: pop
      // 04a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 04d: bipush 0
      // 04e: swap
      // 04f: aastore
      // 050: ldc2_w 415608050774581700
      // 053: lload 2
      // 054: invokedynamic ¢ (Ljava/lang/Object;JJ)I bsm=a/tq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: istore 12
      // 05b: istore 11
      // 05d: bipush 0
      // 05e: istore 13
      // 060: iload 13
      // 062: aload 0
      // 063: getfield a/tq.I I
      // 066: if_icmpge 135
      // 069: aload 0
      // 06a: getfield a/tq.t [La/OB;
      // 06d: iload 13
      // 06f: aaload
      // 070: astore 14
      // 072: ldc2_w -449400978973229915
      // 075: lload 2
      // 076: lcmp
      // 077: ifge 07f
      // 07a: iload 11
      // 07c: ifne 187
      // 07f: aload 0
      // 080: aload 14
      // 082: lload 5
      // 084: bipush 2
      // 085: anewarray 4
      // 088: dup_x2
      // 089: dup_x2
      // 08a: pop
      // 08b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08e: bipush 1
      // 08f: swap
      // 090: aastore
      // 091: dup_x1
      // 092: swap
      // 093: bipush 0
      // 094: swap
      // 095: aastore
      // 096: ldc2_w 415525794505353083
      // 099: lload 2
      // 09a: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/tq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: lconst_1
      // 0a0: lload 2
      // 0a1: lcmp
      // 0a2: ifge 104
      // 0a5: iload 11
      // 0a7: ifne 104
      // 0aa: goto 0b7
      // 0ad: ldc2_w 416173851281477083
      // 0b0: lload 2
      // 0b1: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/tq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: athrow
      // 0b7: ifeq 107
      // 0ba: goto 0c7
      // 0bd: ldc2_w 416173851281477083
      // 0c0: lload 2
      // 0c1: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/tq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: athrow
      // 0c7: aload 4
      // 0c9: iload 12
      // 0cb: aload 14
      // 0cd: lload 9
      // 0cf: bipush 4
      // 0d0: anewarray 4
      // 0d3: dup_x2
      // 0d4: dup_x2
      // 0d5: pop
      // 0d6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d9: bipush 3
      // 0da: swap
      // 0db: aastore
      // 0dc: dup_x1
      // 0dd: swap
      // 0de: bipush 2
      // 0df: swap
      // 0e0: aastore
      // 0e1: dup_x1
      // 0e2: swap
      // 0e3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e6: bipush 1
      // 0e7: swap
      // 0e8: aastore
      // 0e9: dup_x1
      // 0ea: swap
      // 0eb: bipush 0
      // 0ec: swap
      // 0ed: aastore
      // 0ee: ldc2_w 415895617571516224
      // 0f1: lload 2
      // 0f2: invokedynamic ¢ (Ljava/lang/Object;JJ)Z bsm=a/tq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: goto 104
      // 0fa: ldc2_w 416173851281477083
      // 0fd: lload 2
      // 0fe: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/tq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: athrow
      // 104: ifne 12d
      // 107: aload 14
      // 109: ldc2_w 416411417562456805
      // 10c: lload 2
      // 10d: invokedynamic õ (Ljava/lang/Object;JJ)La/C0; bsm=a/tq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: aload 0
      // 113: getfield a/tq.z La/CD;
      // 116: bipush 0
      // 117: ldc2_w 416078248808890713
      // 11a: lload 2
      // 11b: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=a/tq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: goto 12d
      // 123: ldc2_w 416173851281477083
      // 126: lload 2
      // 127: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/tq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: athrow
      // 12d: iinc 13 1
      // 130: iload 11
      // 132: ifeq 060
      // 135: lconst_0
      // 136: lload 2
      // 137: lcmp
      // 138: ifgt 187
      // 13b: iload 12
      // 13d: iload 11
      // 13f: lconst_1
      // 140: lload 2
      // 141: lcmp
      // 142: ifgt 14d
      // 145: ifne 188
      // 148: aload 0
      // 149: getfield a/tq.t [La/OB;
      // 14c: arraylength
      // 14d: if_icmple 184
      // 150: goto 15d
      // 153: ldc2_w 416173851281477083
      // 156: lload 2
      // 157: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/tq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: athrow
      // 15d: aload 0
      // 15e: aload 0
      // 15f: getfield a/tq.t [La/OB;
      // 162: iload 12
      // 164: bipush 2
      // 165: aload 0
      // 166: getfield a/tq.t [La/OB;
      // 169: arraylength
      // 16a: imul
      // 16b: invokestatic java/lang/Math.max (II)I
      // 16e: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
      // 171: checkcast [La/OB;
      // 174: putfield a/tq.t [La/OB;
      // 177: goto 184
      // 17a: ldc2_w 416173851281477083
      // 17d: lload 2
      // 17e: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/tq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: athrow
      // 184: bipush 0
      // 185: istore 13
      // 187: bipush 0
      // 188: istore 14
      // 18a: iload 14
      // 18c: iload 12
      // 18e: if_icmpge 21a
      // 191: iload 11
      // 193: ifne 24a
      // 196: aload 4
      // 198: iload 14
      // 19a: ldc2_w 416365663374974106
      // 19d: lload 2
      // 19e: invokedynamic õ (Ljava/lang/Object;IJJ)La/OB; bsm=a/tq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: astore 15
      // 1a5: iload 11
      // 1a7: lconst_0
      // 1a8: lload 2
      // 1a9: lcmp
      // 1aa: ifge 217
      // 1ad: ifne 215
      // 1b0: aload 0
      // 1b1: aload 15
      // 1b3: lload 5
      // 1b5: bipush 2
      // 1b6: anewarray 4
      // 1b9: dup_x2
      // 1ba: dup_x2
      // 1bb: pop
      // 1bc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1bf: bipush 1
      // 1c0: swap
      // 1c1: aastore
      // 1c2: dup_x1
      // 1c3: swap
      // 1c4: bipush 0
      // 1c5: swap
      // 1c6: aastore
      // 1c7: ldc2_w 415525794505353083
      // 1ca: lload 2
      // 1cb: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/tq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: ifeq 212
      // 1d3: goto 1e0
      // 1d6: ldc2_w 416173851281477083
      // 1d9: lload 2
      // 1da: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/tq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: athrow
      // 1e0: aload 15
      // 1e2: ldc2_w 416411417562456805
      // 1e5: lload 2
      // 1e6: invokedynamic õ (Ljava/lang/Object;JJ)La/C0; bsm=a/tq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: aload 0
      // 1ec: getfield a/tq.z La/CD;
      // 1ef: bipush 1
      // 1f0: ldc2_w 416078248808890713
      // 1f3: lload 2
      // 1f4: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=a/tq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f9: aload 0
      // 1fa: getfield a/tq.t [La/OB;
      // 1fd: iload 13
      // 1ff: iinc 13 1
      // 202: aload 15
      // 204: aastore
      // 205: goto 212
      // 208: ldc2_w 416173851281477083
      // 20b: lload 2
      // 20c: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/tq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 211: athrow
      // 212: iinc 14 1
      // 215: iload 11
      // 217: ifeq 18a
      // 21a: lconst_0
      // 21b: lload 2
      // 21c: lcmp
      // 21d: ifge 24a
      // 220: iload 13
      // 222: aload 0
      // 223: getfield a/tq.I I
      // 226: if_icmpge 244
      // 229: aload 0
      // 22a: getfield a/tq.t [La/OB;
      // 22d: iload 13
      // 22f: aload 0
      // 230: getfield a/tq.I I
      // 233: aconst_null
      // 234: invokestatic java/util/Arrays.fill ([Ljava/lang/Object;IILjava/lang/Object;)V
      // 237: goto 244
      // 23a: ldc2_w 416173851281477083
      // 23d: lload 2
      // 23e: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/tq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 243: athrow
      // 244: aload 0
      // 245: iload 13
      // 247: putfield a/tq.I I
      // 24a: return
      // try (70 -> 98): 99 a/Pl
      // try (72 -> 104): 105 a/Pl
      // try (103 -> 141): 142 a/Pl
      // try (146 -> 157): 158 a/Pl
      // try (165 -> 180): 181 a/Pl
      // try (176 -> 198): 199 a/Pl
      // try (218 -> 245): 246 a/Pl
      // try (224 -> 266): 267 a/Pl
      // try (278 -> 289): 290 a/Pl
   }

   void z(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      int var10000 = b<"¢">(2092237198107897328L, var2);
      int var5 = 0;
      int var4 = var10000;

      label33:
      while (var5 < this.I) {
         while (true) {
            try {
               var10000 = var4;
               if (var2 > 1L) {
                  if (var4 == 0) {
                     return;
                  }

                  b<"õ">(b<"õ">(this.t[var5], 2091950984439347754L, var2), this.z, false, 2092288551507351958L, var2);
                  var10000 = var4;
                  this.t[var5] = null;
                  var5++;
               }

               if (var10000 != 0) {
                  break;
               }
            } catch (Pl var6) {
               throw b<"¢">(var6, 2092469884238910740L, var2);
            }

            if (var2 >= 0L) {
               break label33;
            }
         }
      }

      this.I = a<"n">(17198, 1890039765292853177L ^ var2);
   }

   private boolean r(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast a/OB
      // 07: astore 2
      // 08: dup
      // 09: bipush 1
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 3
      // 12: pop
      // 13: getstatic a/tq.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: ldc2_w 2694096970527626377
      // 1c: lload 3
      // 1d: invokedynamic ¢ (JJ)I bsm=a/tq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: istore 5
      // 24: aload 0
      // 25: iload 5
      // 27: ifne 6e
      // 2a: getfield a/tq.r Z
      // 2d: ifeq 60
      // 30: goto 3d
      // 33: ldc2_w 2693410872962674045
      // 36: lload 3
      // 37: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/tq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 2
      // 3e: ldc2_w 2694048274076622045
      // 41: lload 3
      // 42: invokedynamic õ (Ljava/lang/Object;JJ)La/CJ2; bsm=a/tq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: ldc2_w 2693912044726208071
      // 4a: lload 3
      // 4b: invokedynamic õ (Ljava/lang/Object;JJ)Z bsm=a/tq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: ifeq ad
      // 53: goto 60
      // 56: ldc2_w 2693410872962674045
      // 59: lload 3
      // 5a: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/tq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: athrow
      // 60: aload 0
      // 61: goto 6e
      // 64: ldc2_w 2693410872962674045
      // 67: lload 3
      // 68: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/tq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: getfield a/tq.z La/CD;
      // 71: ldc2_w 2693634906356838612
      // 74: lload 3
      // 75: invokedynamic R (JJ)La/CD; bsm=a/tq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: if_acmpne a9
      // 7d: aload 2
      // 7e: ldc2_w 2693740907146859725
      // 81: lload 3
      // 82: invokedynamic õ (Ljava/lang/Object;JJ)Z bsm=a/tq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: iload 5
      // 89: ifne aa
      // 8c: goto 99
      // 8f: ldc2_w 2693410872962674045
      // 92: lload 3
      // 93: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/tq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: athrow
      // 99: ifne ad
      // 9c: goto a9
      // 9f: ldc2_w 2693410872962674045
      // a2: lload 3
      // a3: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/tq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: athrow
      // a9: bipush 1
      // aa: goto ae
      // ad: bipush 0
      // ae: ireturn
      // try (21 -> 26): 27 a/Pl
      // try (24 -> 39): 40 a/Pl
      // try (31 -> 45): 46 a/Pl
      // try (50 -> 61): 62 a/Pl
      // try (55 -> 67): 68 a/Pl
   }

   private static int a(Object[] param0) {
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
      // 04: checkcast a/CPg
      // 07: astore 1
      // 08: dup
      // 09: bipush 0
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 2
      // 12: pop
      // 13: getstatic a/tq.a J
      // 16: lload 2
      // 17: lxor
      // 18: lstore 2
      // 19: ldc2_w 5486820480186334428
      // 1c: lload 2
      // 1d: invokedynamic ¢ (JJ)I bsm=a/tq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: bipush 0
      // 23: istore 5
      // 25: istore 4
      // 27: iload 5
      // 29: aload 1
      // 2a: ldc2_w 5487262087798437192
      // 2d: lload 2
      // 2e: invokedynamic õ (Ljava/lang/Object;JJ)I bsm=a/tq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: if_icmpge b3
      // 36: aload 1
      // 37: iload 4
      // 39: lload 2
      // 3a: lconst_0
      // 3b: lcmp
      // 3c: ifle 44
      // 3f: ifeq b4
      // 42: iload 5
      // 44: ldc2_w 5486588846996837753
      // 47: lload 2
      // 48: invokedynamic õ (Ljava/lang/Object;IJJ)La/OB; bsm=a/tq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: astore 7
      // 4f: iload 4
      // 51: lload 2
      // 52: lconst_0
      // 53: lcmp
      // 54: iflt 5f
      // 57: ifeq ae
      // 5a: aload 7
      // 5c: instanceof a/IA
      // 5f: ifeq ab
      // 62: goto 6f
      // 65: ldc2_w 5487063061914125368
      // 68: lload 2
      // 69: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/tq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: aload 7
      // 71: checkcast a/IA
      // 74: astore 6
      // 76: iload 4
      // 78: lload 2
      // 79: lconst_1
      // 7a: lcmp
      // 7b: iflt b0
      // 7e: ifeq ae
      // 81: aload 6
      // 83: ldc2_w 5486746652281634403
      // 86: lload 2
      // 87: invokedynamic õ (Ljava/lang/Object;JJ)Z bsm=a/tq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: ifne ab
      // 8f: goto 9c
      // 92: ldc2_w 5487063061914125368
      // 95: lload 2
      // 96: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/tq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: athrow
      // 9c: iload 5
      // 9e: bipush 1
      // 9f: iadd
      // a0: ireturn
      // a1: ldc2_w 5487063061914125368
      // a4: lload 2
      // a5: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/tq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: athrow
      // ab: iinc 5 1
      // ae: iload 4
      // b0: ifne 27
      // b3: aload 1
      // b4: ldc2_w 5487262087798437192
      // b7: lload 2
      // b8: invokedynamic õ (Ljava/lang/Object;JJ)I bsm=a/tq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd: ireturn
      // try (41 -> 50): 51 a/Pl
      // try (58 -> 69): 70 a/Pl
      // try (64 -> 78): 78 a/Pl
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private static boolean R(Object[] var0) {
      int var2 = (Integer)var0[1];
      OB var3 = (OB)var0[2];
      long var4 = (Long)var0[3];
      var4 = a ^ var4;
      int var10000 = b<"¢">(-1879921866881526512L, var4);
      int var7 = 0;
      int var6 = var10000;

      label27:
      while (var7 < var2 || -16965303541045914L > var4) {
         do {
            try {
               if (b<"õ">((CPg)var0[0], var7, -1880129351214924619L, var4) == var3) {
                  return true;
               }
            } catch (Pl var8) {
               throw b<"¢">(var8, -1879758176713265676L, var4);
            }

            var7++;
            if (var6 != 0) {
               continue label27;
            }
         } while (-16965303541045914L > var4);

         return false;
      }

      return false;
   }

   static {
      a();
      long var0 = a ^ 104383004782691L;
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
      String var6 = "+×ï8ü\u0003JÞáëßÚÒ¡²´";
      int var7 = "+×ï8ü\u0003JÞáëßÚÒ¡²´".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31129;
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
         throw new RuntimeException("a/tq", var15);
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
         throw new RuntimeException("a/tq" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 48;
         case 1 -> 22;
         case 2 -> 49;
         case 3 -> 33;
         case 4 -> 54;
         case 5 -> 1;
         case 6 -> 29;
         case 7 -> 13;
         case 8 -> 21;
         case 9 -> 36;
         case 10 -> 19;
         case 11 -> 28;
         case 12 -> 24;
         case 13 -> 56;
         case 14 -> 9;
         case 15 -> 37;
         case 16 -> 12;
         case 17 -> 41;
         case 18 -> 57;
         case 19 -> 25;
         case 20 -> 44;
         case 21 -> 61;
         case 22 -> 3;
         case 23 -> 50;
         case 24 -> 11;
         case 25 -> 40;
         case 26 -> 20;
         case 27 -> 55;
         case 28 -> 42;
         case 29 -> 5;
         case 30 -> 6;
         case 31 -> 0;
         case 32 -> 14;
         case 33 -> 7;
         case 34 -> 63;
         case 35 -> 45;
         case 36 -> 34;
         case 37 -> 31;
         case 38 -> 43;
         case 39 -> 52;
         case 40 -> 62;
         case 41 -> 30;
         case 42 -> 2;
         case 43 -> 17;
         case 44 -> 39;
         case 45 -> 51;
         case 46 -> 59;
         case 47 -> 58;
         case 48 -> 35;
         case 49 -> 26;
         case 50 -> 23;
         case 51 -> 32;
         case 52 -> 60;
         case 53 -> 16;
         case 54 -> 4;
         case 55 -> 53;
         case 56 -> 46;
         case 57 -> 38;
         case 58 -> 10;
         case 59 -> 15;
         case 60 -> 27;
         case 61 -> 47;
         case 62 -> 18;
         default -> 8;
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
      e[0] = "BHl$d";
      e[1] = int.class;
      f[1] = "java/lang/Integer";
      e[2] = ")[/6";
      e[3] = "/\u0005L*\u000f\tZ%G%\u001eF;+L.\u001a\u001cO";
      e[4] = boolean.class;
      f[4] = "java/lang/Boolean";
      e[5] = "\u0012i\u0017m\u0010MgI\u001cb\u0001\u0002\u0006G\u0017i\u0005Xr";
      e[6] = "PJW\u0019\u0015\u0014%j\\\u0016\u0004[DdW\u001d\u0000\u00010";
      e[7] = "\\?/Hj";
      e[8] = "\u0004M\f\u0012";
      e[9] = "qm\u0000u";
      e[10] = "IaN\u0015";
      e[11] = void.class;
      f[11] = "java/lang/Void";
      e[12] = "-)\u0004e";
      e[13] = "^Z+?";
      e[14] = "HB-=-";
      e[15] = "U\u0005\u001c\u001eF\u000e^\n\rQ'\u0000U\u0001\t\u000b";
      e[16] = "^^n(t P\u000ecG#P\u0000R}:u<@\u0017x*E";
      e[17] = "\u0011K\u0016}8%\u0012YNuAq,RH!='\u0014D\u000e 8\u0018";
      e[18] = "\u000bchH^/\tpl\u000b&\b20b\u0019]8U4h\u0010DR\t4{EB,Lc<\u0004&";
      e[19] = "i<,U\r\u0004d4g\u001d`\u0018Utk\u0011\u001dX94.\u0014\rh";
      e[20] = "\u000bz\u0000\u0013e\u007f\ti\u0004P\u001dx2)\nBfhU-\u0000K\u007f\u0002\t-\u0013\u001ey|LzT_\u001d";
      e[21] = "\n$pr[D\t6(z\"\u00157o)i\u0013\u001dI*~.Ry";
      e[22] = "lYFme'nJB.\u001d3U\nL<f02\u000eF5\u007fZl\u000bT,-6,NQ<\u001d";
      e[23] = "_S\u00182\u0000!I\u0015\u00197?\u007f6W\u001a3\u000e}H\u0012MtO\u0019";
      e[24] = "o[\u007fxy!bS40\u0014\u0011S\u00138<i}?S}9yMnZd&mpmH<.\u0014";
      e[25] = "&n\bdmG%|Pl\u0014\b\u001b \u000e`.B#r\bhqz";
      e[26] = "f\\2L?E1S!\u0016MEW\bt\u0000|N)M#G=*";
      e[27] = "r8@<CQ(8Ay)PM;\u0018a\u0010K=a\u0018`U";
      e[28] = "E7s\"hW\u00171{}P\u001f{o-|i\u0005\u000b5-},o@hl)4\u0011\u0005?+hP_K4xw.\u0005\t0o\u0018";
      e[29] = "7Iw!g\u00039\u0019zN4siEd3f\u001f)\u0000a#V";
      e[30] = "%&hV-\u0012'5l\u0015U\u0006\u001cyb\u001b6W&-|\u0007.o,-w\tmUx3k\u0011U";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, tq.class.getClassLoader());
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
            var12 = b(1123970631989354L, 0L);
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
            var23 = b(1123970631989354L, 0L);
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
            var23 = b(1123970631989354L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 206 && var8 != 'z' && var8 != 'R' && var8 != 'f') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 245) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 162) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 206) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'z') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'R') {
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
         throw new RuntimeException("a/tq" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
