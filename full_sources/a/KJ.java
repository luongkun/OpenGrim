package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;
import org.jspecify.annotations.Nullable;

public class KJ {
   private static final float J = 72.0F;
   private final Hp Y = new Hp();
   private final Sj D = new Sj();
   private final kp Q = new kp(2);
   private final gP h = new gP();
   private int @Nullable [] p;
   private @Nullable Is S;
   private @Nullable Is V;
   private @Nullable Po F;
   private @Nullable a1 H;
   private static String[] v;
   private static final long a = odd.rM(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[60];
   private static final String[] c = new String[60];

   public void p(KN param1, Po param2, gJ param3, float param4, float param5, float param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/KJ.a J
      // 003: ldc2_w 54548460151741
      // 006: lxor
      // 007: lstore 7
      // 009: ldc2_w 6918952144367933402
      // 00c: lload 7
      // 00e: invokedynamic q (JJ)[Ljava/lang/String; bsm=a/KJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: aload 0
      // 014: getfield a/KJ.Y La/Hp;
      // 017: fload 6
      // 019: fconst_2
      // 01a: fdiv
      // 01b: f2d
      // 01c: ldc2_w 6917964463157577959
      // 01f: lload 7
      // 021: invokedynamic õ (Ljava/lang/Object;DJJ)La/G4; bsm=a/KJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: astore 10
      // 028: astore 9
      // 02a: aload 3
      // 02b: invokevirtual a/gJ.p ()La/yR;
      // 02e: astore 11
      // 030: aload 9
      // 032: ifnull 07b
      // 035: aload 11
      // 037: ifnull 07c
      // 03a: goto 048
      // 03d: ldc2_w 6919077210585506959
      // 040: lload 7
      // 042: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/KJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: athrow
      // 048: aload 1
      // 049: aload 0
      // 04a: getfield a/KJ.D La/Sj;
      // 04d: aload 11
      // 04f: ldc2_w 6918888837361278740
      // 052: lload 7
      // 054: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Sj; bsm=a/KJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: fload 4
      // 05b: fload 5
      // 05d: fload 6
      // 05f: fload 6
      // 061: aload 10
      // 063: ldc2_w 6917648062177846196
      // 066: lload 7
      // 068: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;FFFFLjava/lang/Object;JJ)V bsm=a/KJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: goto 07b
      // 070: ldc2_w 6919077210585506959
      // 073: lload 7
      // 075: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/KJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: athrow
      // 07b: return
      // 07c: aload 3
      // 07d: invokevirtual a/gJ.I ()[I
      // 080: astore 12
      // 082: aload 9
      // 084: ifnull 0e0
      // 087: aload 12
      // 089: aload 0
      // 08a: getfield a/KJ.p [I
      // 08d: if_acmpne 0c7
      // 090: goto 09e
      // 093: ldc2_w 6919077210585506959
      // 096: lload 7
      // 098: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/KJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: athrow
      // 09e: aload 0
      // 09f: aload 9
      // 0a1: ifnull 0dc
      // 0a4: goto 0b2
      // 0a7: ldc2_w 6919077210585506959
      // 0aa: lload 7
      // 0ac: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/KJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: athrow
      // 0b2: getfield a/KJ.F La/Po;
      // 0b5: aload 2
      // 0b6: if_acmpeq 184
      // 0b9: goto 0c7
      // 0bc: ldc2_w 6919077210585506959
      // 0bf: lload 7
      // 0c1: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/KJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: athrow
      // 0c7: aload 0
      // 0c8: aload 12
      // 0ca: putfield a/KJ.p [I
      // 0cd: aload 0
      // 0ce: goto 0dc
      // 0d1: ldc2_w 6919077210585506959
      // 0d4: lload 7
      // 0d6: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/KJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: athrow
      // 0dc: aload 2
      // 0dd: putfield a/KJ.F La/Po;
      // 0e0: aload 12
      // 0e2: ldc2_w 6919750683798997794
      // 0e5: lload 7
      // 0e7: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/KJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: astore 13
      // 0ee: aload 0
      // 0ef: aload 2
      // 0f0: aload 13
      // 0f2: ldc2_w 6919197678300219264
      // 0f5: lload 7
      // 0f7: invokedynamic q (Ljava/lang/Object;JJ)La/MU; bsm=a/KJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: ldc2_w 6917529843177497183
      // 0ff: lload 7
      // 101: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/KJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: putfield a/KJ.S La/Is;
      // 109: aload 0
      // 10a: aload 2
      // 10b: ldc2_w 6919218158591676386
      // 10e: lload 7
      // 110: invokedynamic ì (JJ)La/od; bsm=a/KJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: ldc2_w 6919451158738090064
      // 118: lload 7
      // 11a: invokedynamic q (Ljava/lang/Object;JJ)La/Wi; bsm=a/KJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: ldc2_w 6917529843177497183
      // 122: lload 7
      // 124: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/KJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: putfield a/KJ.V La/Is;
      // 12c: aload 0
      // 12d: aload 2
      // 12e: ldc2_w 6917699387432863569
      // 131: lload 7
      // 133: invokedynamic ì (JJ)La/tG; bsm=a/KJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: ldc 32.0
      // 13a: ldc2_w 6917848323801134899
      // 13d: lload 7
      // 13f: invokedynamic ì (JJ)La/fQ; bsm=a/KJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: ldc2_w 6919546564159243682
      // 147: lload 7
      // 149: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;FLjava/lang/Object;JJ)La/a1; bsm=a/KJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: putfield a/KJ.H La/a1;
      // 151: aload 0
      // 152: getfield a/KJ.Q La/kp;
      // 155: aload 13
      // 157: ldc2_w 6917938786623679704
      // 15a: lload 7
      // 15c: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/KJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: ldc2_w 6918202486836353567
      // 164: lload 7
      // 166: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/KJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: aload 0
      // 16c: getfield a/KJ.h La/gP;
      // 16f: aload 0
      // 170: getfield a/KJ.Q La/kp;
      // 173: aload 0
      // 174: getfield a/KJ.H La/a1;
      // 177: ldc Infinity
      // 179: ldc2_w 6919336735444712242
      // 17c: lload 7
      // 17e: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;FJJ)Z bsm=a/KJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: pop
      // 184: aload 1
      // 185: fload 4
      // 187: fload 5
      // 189: fload 6
      // 18b: fload 6
      // 18d: aload 10
      // 18f: aload 0
      // 190: getfield a/KJ.S La/Is;
      // 193: ldc2_w 6919703554156868247
      // 196: lload 7
      // 198: invokedynamic õ (Ljava/lang/Object;FFFFLjava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/KJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: aload 1
      // 19e: ldc2_w 6917787573337136457
      // 1a1: lload 7
      // 1a3: invokedynamic õ (Ljava/lang/Object;JJ)V bsm=a/KJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: fload 6
      // 1aa: ldc 72.0
      // 1ac: fdiv
      // 1ad: fstore 13
      // 1af: aload 0
      // 1b0: getfield a/KJ.h La/gP;
      // 1b3: ldc2_w 6918131687966479223
      // 1b6: lload 7
      // 1b8: invokedynamic õ (Ljava/lang/Object;JJ)F bsm=a/KJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: bipush 1
      // 1be: aload 0
      // 1bf: getfield a/KJ.h La/gP;
      // 1c2: ldc2_w 6918031447888226808
      // 1c5: lload 7
      // 1c7: invokedynamic õ (Ljava/lang/Object;JJ)I bsm=a/KJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: invokestatic java/lang/Math.max (II)I
      // 1cf: i2f
      // 1d0: fdiv
      // 1d1: aload 0
      // 1d2: getfield a/KJ.h La/gP;
      // 1d5: ldc2_w 6918345006858786963
      // 1d8: lload 7
      // 1da: invokedynamic õ (Ljava/lang/Object;JJ)F bsm=a/KJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: fsub
      // 1e0: fstore 14
      // 1e2: aload 0
      // 1e3: getfield a/KJ.h La/gP;
      // 1e6: ldc2_w 6918345006858786963
      // 1e9: lload 7
      // 1eb: invokedynamic õ (Ljava/lang/Object;JJ)F bsm=a/KJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0: fload 14
      // 1f2: fsub
      // 1f3: fstore 15
      // 1f5: aload 1
      // 1f6: fload 4
      // 1f8: fload 6
      // 1fa: aload 0
      // 1fb: getfield a/KJ.h La/gP;
      // 1fe: ldc2_w 6918242920992184168
      // 201: lload 7
      // 203: invokedynamic õ (Ljava/lang/Object;JJ)F bsm=a/KJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 208: fload 13
      // 20a: fmul
      // 20b: fsub
      // 20c: fconst_2
      // 20d: fdiv
      // 20e: fadd
      // 20f: fload 5
      // 211: fload 6
      // 213: fload 15
      // 215: fload 13
      // 217: fmul
      // 218: fsub
      // 219: fconst_2
      // 21a: fdiv
      // 21b: fadd
      // 21c: fload 14
      // 21e: fload 13
      // 220: fmul
      // 221: fsub
      // 222: ldc2_w 6918859564821124709
      // 225: lload 7
      // 227: invokedynamic õ (Ljava/lang/Object;FFJJ)V bsm=a/KJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22c: aload 1
      // 22d: fload 13
      // 22f: fload 13
      // 231: ldc2_w 6919042345765276438
      // 234: lload 7
      // 236: invokedynamic õ (Ljava/lang/Object;FFJJ)V bsm=a/KJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23b: aload 1
      // 23c: aload 0
      // 23d: getfield a/KJ.h La/gP;
      // 240: fconst_0
      // 241: fconst_0
      // 242: aload 0
      // 243: getfield a/KJ.V La/Is;
      // 246: ldc2_w 6918674406240779206
      // 249: lload 7
      // 24b: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;FFLjava/lang/Object;JJ)V bsm=a/KJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 250: aload 1
      // 251: ldc2_w 6919370880645700585
      // 254: lload 7
      // 256: invokedynamic õ (Ljava/lang/Object;JJ)V bsm=a/KJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25b: return
      // try (21 -> 25): 26 a/Pl
      // try (23 -> 45): 46 a/Pl
      // try (54 -> 60): 61 a/Pl
      // try (56 -> 68): 69 a/Pl
      // try (65 -> 76): 77 a/Pl
      // try (73 -> 85): 86 a/Pl
   }

   public static void h(String[] var0) {
      v = var0;
   }

   public static String[] i() {
      return v;
   }

   static {
      long var0 = a ^ 35989718459507L;
      a();
      if (a<"q">(2867420179972689940L, var0) == null) {
         a<"q">(new String[3], 2866922411791209034L, var0);
      }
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
         case 0 -> 49;
         case 1 -> 56;
         case 2 -> 14;
         case 3 -> 19;
         case 4 -> 13;
         case 5 -> 59;
         case 6 -> 18;
         case 7 -> 26;
         case 8 -> 5;
         case 9 -> 12;
         case 10 -> 55;
         case 11 -> 46;
         case 12 -> 3;
         case 13 -> 32;
         case 14 -> 40;
         case 15 -> 34;
         case 16 -> 16;
         case 17 -> 24;
         case 18 -> 47;
         case 19 -> 0;
         case 20 -> 38;
         case 21 -> 21;
         case 22 -> 50;
         case 23 -> 35;
         case 24 -> 42;
         case 25 -> 7;
         case 26 -> 31;
         case 27 -> 9;
         case 28 -> 27;
         case 29 -> 41;
         case 30 -> 10;
         case 31 -> 2;
         case 32 -> 25;
         case 33 -> 44;
         case 34 -> 58;
         case 35 -> 43;
         case 36 -> 29;
         case 37 -> 22;
         case 38 -> 17;
         case 39 -> 48;
         case 40 -> 37;
         case 41 -> 52;
         case 42 -> 1;
         case 43 -> 20;
         case 44 -> 36;
         case 45 -> 53;
         case 46 -> 28;
         case 47 -> 62;
         case 48 -> 61;
         case 49 -> 11;
         case 50 -> 30;
         case 51 -> 15;
         case 52 -> 45;
         case 53 -> 4;
         case 54 -> 33;
         case 55 -> 51;
         case 56 -> 8;
         case 57 -> 54;
         case 58 -> 63;
         case 59 -> 39;
         case 60 -> 23;
         case 61 -> 57;
         case 62 -> 6;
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

      c[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      b[0] = "H\u0007\u000bs";
      b[1] = "&!=7lpS\u000168}?.\u0019%?tvF";
      b[2] = void.class;
      c[2] = "java/lang/Void";
      b[3] = "'[\t]wPR{\u0002Rf\u001f/c\u0011UoVG";
      b[4] = "(\u001f\u0005J";
      b[5] = "I^'$";
      b[6] = float.class;
      c[6] = "java/lang/Float";
      b[7] = "[%\u001a~";
      b[8] = "Ehb\u0002";
      b[9] = "nao\u007f";
      b[10] = "GTVN";
      b[11] = "7\u0002b,_9<\rsc\"!/\nz*";
      b[12] = "c9tP";
      b[13] = "vN+}";
      b[14] = ",\u0006b\\";
      b[15] = "\u0015\u000bI_";
      b[16] = boolean.class;
      c[16] = "java/lang/Boolean";
      b[17] = "r\u0006\ny";
      b[18] = "s7V;";
      b[19] = "/\u00075#";
      b[20] = "rw4\u0000";
      b[21] = "Lv)\u0003";
      b[22] = "e\u0005nD";
      b[23] = "PKa\u001b";
      b[24] = "\u000bi";
      b[25] = "3\b_X";
      b[26] = "~ryL";
      b[27] = "Fpu0";
      b[28] = int.class;
      c[28] = "java/lang/Integer";
      b[29] = "\u001aC\u001c7";
      b[30] = double.class;
      c[30] = "java/lang/Double";
      b[31] = "&3D\u001f0Z-<UP]^- a\u001boC)<Q\u001b";
      b[32] = "p\u0014Db\u0004\u001b{\u001bU-e\u0015p\u0010Qw";
      b[33] = "Lp\u000f=r\u001e\u001av\u00113\u0014{w$\u00042)LJm\\3e'KpQ*-L\u001bx\u00182\u0014\u001b\u0018.\u0007t\u007fK\u0010g\u001fM)J\u001e`\u001atv\u001d\bn`tyD\u0012\"_toHO\u001f";
      b[34] = "3+\u0003V#[|/\\LA\"\u000ei\u0018F1P08\n\t<k3+\u0003V#[|/\\LA";
      b[35] = "}\u001c0T%y+\u001a.ZC\"FO0\u0015$y-\u001f8\\<@z\u001cnCz+*\u0014'[Cy+\u0010:\u0019|y=\u001cg$";
      b[36] = "E\\zjKX\u0013Zdd-?~\u000fz+JX\u0015_rbRaB\\$}\u0014\n\u0012Tme-X\u0013Pp'\u0012X\u0005\\-\u001a";
      b[37] = "lyu7\u001775=wK\u000fEo 2!S{%$v,n";
      b[38] = "Z\u0017O[\u001c\u0000\u0000T[\u0013,\u0016e\u001e\b\u001b\u0014\u0019\u0015_\\\u0011MiUCPRM\u0006U\\J\u0006,";
      b[39] = "\u0017\f~\u0015p\u0001NH|i`s\u001fReWf\u000e\u001fP=P\tBKV:\u0006tBI\u000e=i";
      b[40] = "/&N\u007f@\u001ef~O3+I\u0014+\u000e LDl3V;F#}2\txNE/:Q=+\u001f{sV{@Os:NBA\u001d\u007f<K Q\u001c}31";
      b[41] = "\u0018Z2\u0019X3BZ&\u0014=\u0010rN=\u001aO)\r\u0014=\u000eB";
      b[42] = "\u0017RjT\u0012H\u000eFvOsT|^o_\u0001J\u0003\u0004oK\f/\u0010H~\u0016\u0001W\u0015Rp\u0015s";
      b[43] = ":\u001a_\\V\u0017l\u001cAR0V\u0001L]OU\u0013>LKC\b.";
      b[44] = "\u0019,.\\E+@h, \\Y\u001auiJ\u0001gPq-G<`Mt1\u001d\u0003`[xl ";
      b[45] = "&& Ie\n7v*N\u0014%Ks{Jw\u0017vd|](wwrtG-\u001c'z=_\u0014\u0019*q$Au\t*w; }\u0007s' F/\u000f+bE";
      b[46] = "u\u0007*nPk{\u0007\",\"r\u001a\u0007y\u007f]kd^2uO\n*Y3-Rzk\r9t\"";
      b[47] = "IAe`jK\u001fG{n\f(r\u0012e!kK\u0019BmhsrNA;w5\u0019\u001eIro\fN\u001d\u001fm)g\u001e\u0015Vu\u00100\u001dCI3{`\u0015\nQ\npw\u0011\u001b@{a5\u001cI.7}e\r\b\u0017h*s\u0003r\u0017gsiOM\u0017q\u007f4r";
      b[48] = "\";\rP\u001a\u0014t=\u0013^|i\u00195[\u0010C\u001dsj\u001eX\u001d-%;SGEFu3\u001a_|\u0011ve\u0005\u0019\u0017A~,\u001d @B(3[K\u0010Ja+b\u001c\u0013\u001c~m\tL\u001bUfT\u0002[\u001fDw%\u0013\u0019\u0012\u0016\u0019m\u000fC\u0019\u0010&m\u0019OD-";
      b[49] = "tFRb#\\e\u0016XeRX\u0019\u001cKdo\u001d%\u0019\\b*!$\u0010^t(\u0018{GHzR";
      b[50] = "==,g.:k;2iHY\u0006k.t->9k8xp\u0003";
      b[51] = "\n~I> b\u001dy^a@\u0005d.\u001d7#?Y9\u001a |";
      b[52] = "IzI?fx\u00139]wVRvs\u000e\u007fna\u00062Zu7\u0011F}@7&a\u0007)JnV";
      b[53] = "6fb6wF&fd)\u0016fXio;wF9yo=h";
      b[54] = "\u0002\u00073|qFK_20\u001a:9\u00010(z\u0010K\u0012&9s{";
      b[55] = "n:|\u0015\u001a>qwq\u0019\" \ros\rY!bb}\u0002ILmp}\u0001L=|2pS\"";
      b[56] = "e\u0011EyS+}I^s4\u001d\fK\u001e _2lMX|DS5CD{\tl5UH&4";
      b[57] = "$il\u000e-Vm1mBF\n\u001f1|\u0002!RtatK9k";
      b[58] = "\u000fNGU&FF\u0016F\u0019M14\u0016WY*B_F_\u00102{";
      b[59] = "uo+1L\u0010<7*}'JN7;=@\u0014%g3tX-";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, KJ.class.getClassLoader());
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
            var12 = b(2270732698786692L, 0L);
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
            var23 = b(2270732698786692L, 0L);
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
            var23 = b(2270732698786692L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 255 && var8 != 228 && var8 != 236 && var8 != 204) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 245) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'q') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 255) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 228) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 236) {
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
         throw new RuntimeException("a/KJ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
