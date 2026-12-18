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

public interface l5 {
   long a = odd.ny(MethodHandles.lookup().lookupClass());
   Object[] b = new Object[44];
   String[] c = new String[44];

   void h(AY var1);

   static l5 f(AY param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/l5.a J
      // 003: ldc2_w 96433463028908
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 53182611630314
      // 00d: lxor
      // 00e: lstore 3
      // 00f: dup2
      // 010: ldc2_w 124872437500762
      // 013: lxor
      // 014: dup2
      // 015: bipush 8
      // 017: lushr
      // 018: lstore 5
      // 01a: dup2
      // 01b: bipush 56
      // 01d: lshl
      // 01e: bipush 56
      // 020: lushr
      // 021: l2i
      // 022: istore 7
      // 024: pop2
      // 025: dup2
      // 026: ldc2_w 102866389972270
      // 029: lxor
      // 02a: dup2
      // 02b: bipush 48
      // 02d: lushr
      // 02e: l2i
      // 02f: istore 8
      // 031: dup2
      // 032: bipush 16
      // 034: lshl
      // 035: bipush 32
      // 037: lushr
      // 038: l2i
      // 039: istore 9
      // 03b: dup2
      // 03c: bipush 48
      // 03e: lshl
      // 03f: bipush 48
      // 041: lushr
      // 042: l2i
      // 043: istore 10
      // 045: pop2
      // 046: dup2
      // 047: ldc2_w 52509739144519
      // 04a: lxor
      // 04b: dup2
      // 04c: bipush 8
      // 04e: lushr
      // 04f: lstore 11
      // 051: dup2
      // 052: bipush 56
      // 054: lshl
      // 055: bipush 56
      // 057: lushr
      // 058: l2i
      // 059: istore 13
      // 05b: pop2
      // 05c: dup2
      // 05d: ldc2_w 38726913023772
      // 060: lxor
      // 061: lstore 14
      // 063: dup2
      // 064: ldc2_w 55998854062649
      // 067: lxor
      // 068: lstore 16
      // 06a: dup2
      // 06b: ldc2_w 27608532343367
      // 06e: lxor
      // 06f: lstore 18
      // 071: pop2
      // 072: ldc2_w 4808416991112752464
      // 075: lload 1
      // 076: invokedynamic þ (JJ)Z bsm=a/l5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: istore 20
      // 07d: aload 0
      // 07e: iload 20
      // 080: ifeq 0ba
      // 083: instanceof a/AQ
      // 086: ifeq 0b9
      // 089: goto 096
      // 08c: ldc2_w 4807647208648845069
      // 08f: lload 1
      // 090: invokedynamic þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/l5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: aload 0
      // 097: checkcast a/AQ
      // 09a: astore 21
      // 09c: aload 21
      // 09e: ldc2_w 4808112941207700876
      // 0a1: lload 1
      // 0a2: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/l5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: checkcast java/lang/Boolean
      // 0aa: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0ad: istore 22
      // 0af: iload 22
      // 0b1: lload 14
      // 0b3: invokedynamic h (ZJ)La/l5; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (La/AY;)V, a/l5.lambda$capture$0 (ZJLa/AY;)V, (La/AY;)V ]
      // 0b8: areturn
      // 0b9: aload 0
      // 0ba: iload 20
      // 0bc: ifeq 0ef
      // 0bf: instanceof a/AO
      // 0c2: ifeq 0ee
      // 0c5: goto 0d2
      // 0c8: ldc2_w 4807647208648845069
      // 0cb: lload 1
      // 0cc: invokedynamic þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/l5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: athrow
      // 0d2: aload 0
      // 0d3: checkcast a/AO
      // 0d6: astore 21
      // 0d8: aload 21
      // 0da: ldc2_w 4807069936926355893
      // 0dd: lload 1
      // 0de: invokedynamic Ø (Ljava/lang/Object;JJ)Z bsm=a/l5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: istore 22
      // 0e5: lload 3
      // 0e6: iload 22
      // 0e8: invokedynamic h (JZ)La/l5; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (La/AY;)V, a/l5.lambda$capture$1 (JZLa/AY;)V, (La/AY;)V ]
      // 0ed: areturn
      // 0ee: aload 0
      // 0ef: iload 20
      // 0f1: ifeq 125
      // 0f4: instanceof a/bZ
      // 0f7: ifeq 124
      // 0fa: goto 107
      // 0fd: ldc2_w 4807647208648845069
      // 100: lload 1
      // 101: invokedynamic þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/l5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: athrow
      // 107: aload 0
      // 108: checkcast a/bZ
      // 10b: astore 21
      // 10d: aload 21
      // 10f: ldc2_w 4807473230022678412
      // 112: lload 1
      // 113: invokedynamic Ø (Ljava/lang/Object;JJ)I bsm=a/l5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: istore 22
      // 11a: iload 22
      // 11c: lload 16
      // 11e: invokedynamic h (IJ)La/l5; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (La/AY;)V, a/l5.lambda$capture$2 (IJLa/AY;)V, (La/AY;)V ]
      // 123: areturn
      // 124: aload 0
      // 125: iload 20
      // 127: ifeq 164
      // 12a: instanceof a/bu
      // 12d: ifeq 163
      // 130: goto 13d
      // 133: ldc2_w 4807647208648845069
      // 136: lload 1
      // 137: invokedynamic þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/l5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: athrow
      // 13d: aload 0
      // 13e: checkcast a/bu
      // 141: astore 21
      // 143: aload 21
      // 145: ldc2_w 4807213746811230753
      // 148: lload 1
      // 149: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/l5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: invokestatic java/util/List.copyOf (Ljava/util/Collection;)Ljava/util/List;
      // 151: astore 22
      // 153: aload 22
      // 155: iload 8
      // 157: i2s
      // 158: iload 9
      // 15a: iload 10
      // 15c: i2s
      // 15d: invokedynamic h (Ljava/util/List;SIS)La/l5; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (La/AY;)V, a/l5.lambda$capture$3 (Ljava/util/List;SISLa/AY;)V, (La/AY;)V ]
      // 162: areturn
      // 163: aload 0
      // 164: iload 20
      // 166: ifeq 19d
      // 169: instanceof a/bJ
      // 16c: ifeq 19c
      // 16f: goto 17c
      // 172: ldc2_w 4807647208648845069
      // 175: lload 1
      // 176: invokedynamic þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/l5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: athrow
      // 17c: aload 0
      // 17d: checkcast a/bJ
      // 180: astore 21
      // 182: aload 21
      // 184: ldc2_w 4807998061390488773
      // 187: lload 1
      // 188: invokedynamic Ø (Ljava/lang/Object;JJ)La/D0; bsm=a/l5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: astore 22
      // 18f: aload 22
      // 191: lload 5
      // 193: iload 7
      // 195: i2b
      // 196: invokedynamic h (La/D0;JB)La/l5; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (La/AY;)V, a/l5.lambda$capture$4 (La/D0;JBLa/AY;)V, (La/AY;)V ]
      // 19b: areturn
      // 19c: aload 0
      // 19d: iload 20
      // 19f: ifeq 1dc
      // 1a2: instanceof a/bN
      // 1a5: ifeq 1db
      // 1a8: goto 1b5
      // 1ab: ldc2_w 4807647208648845069
      // 1ae: lload 1
      // 1af: invokedynamic þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/l5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: athrow
      // 1b5: aload 0
      // 1b6: checkcast a/bN
      // 1b9: astore 21
      // 1bb: aload 21
      // 1bd: ldc2_w 4807742758387231547
      // 1c0: lload 1
      // 1c1: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/l5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c6: checkcast java/lang/Double
      // 1c9: invokevirtual java/lang/Double.doubleValue ()D
      // 1cc: dstore 22
      // 1ce: lload 11
      // 1d0: iload 13
      // 1d2: i2b
      // 1d3: dload 22
      // 1d5: invokedynamic h (JBD)La/l5; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (La/AY;)V, a/l5.lambda$capture$5 (JBDLa/AY;)V, (La/AY;)V ]
      // 1da: areturn
      // 1db: aload 0
      // 1dc: iload 20
      // 1de: ifeq 202
      // 1e1: instanceof a/b0
      // 1e4: ifeq 225
      // 1e7: goto 1f4
      // 1ea: ldc2_w 4807647208648845069
      // 1ed: lload 1
      // 1ee: invokedynamic þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/l5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: athrow
      // 1f4: aload 0
      // 1f5: goto 202
      // 1f8: ldc2_w 4807647208648845069
      // 1fb: lload 1
      // 1fc: invokedynamic þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/l5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: athrow
      // 202: checkcast a/b0
      // 205: astore 21
      // 207: new java/util/HashSet
      // 20a: dup
      // 20b: aload 21
      // 20d: ldc2_w 4807896217014332110
      // 210: lload 1
      // 211: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=a/l5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 216: invokespecial java/util/HashSet.<init> (Ljava/util/Collection;)V
      // 219: astore 22
      // 21b: lload 18
      // 21d: aload 22
      // 21f: invokedynamic h (JLjava/util/Set;)La/l5; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (La/AY;)V, a/l5.lambda$capture$6 (JLjava/util/Set;La/AY;)V, (La/AY;)V ]
      // 224: areturn
      // 225: invokedynamic h ()La/l5; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (La/AY;)V, a/l5.lambda$capture$7 (La/AY;)V, (La/AY;)V ]
      // 22a: areturn
      // try (79 -> 84): 85 a/Pl
      // try (104 -> 108): 109 a/Pl
      // try (126 -> 130): 131 a/Pl
      // try (148 -> 152): 153 a/Pl
      // try (175 -> 179): 180 a/Pl
      // try (199 -> 203): 204 a/Pl
      // try (225 -> 229): 230 a/Pl
      // try (227 -> 235): 236 a/Pl
   }

   static {
      a();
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
         case 0 -> 63;
         case 1 -> 54;
         case 2 -> 47;
         case 3 -> 6;
         case 4 -> 30;
         case 5 -> 9;
         case 6 -> 29;
         case 7 -> 35;
         case 8 -> 5;
         case 9 -> 55;
         case 10 -> 49;
         case 11 -> 15;
         case 12 -> 11;
         case 13 -> 46;
         case 14 -> 42;
         case 15 -> 7;
         case 16 -> 51;
         case 17 -> 60;
         case 18 -> 48;
         case 19 -> 3;
         case 20 -> 8;
         case 21 -> 14;
         case 22 -> 41;
         case 23 -> 13;
         case 24 -> 61;
         case 25 -> 18;
         case 26 -> 31;
         case 27 -> 39;
         case 28 -> 36;
         case 29 -> 33;
         case 30 -> 21;
         case 31 -> 12;
         case 32 -> 52;
         case 33 -> 19;
         case 34 -> 0;
         case 35 -> 20;
         case 36 -> 26;
         case 37 -> 10;
         case 38 -> 59;
         case 39 -> 23;
         case 40 -> 32;
         case 41 -> 16;
         case 42 -> 34;
         case 43 -> 27;
         case 44 -> 45;
         case 45 -> 28;
         case 46 -> 40;
         case 47 -> 4;
         case 48 -> 62;
         case 49 -> 50;
         case 50 -> 1;
         case 51 -> 37;
         case 52 -> 2;
         case 53 -> 17;
         case 54 -> 38;
         case 55 -> 58;
         case 56 -> 57;
         case 57 -> 43;
         case 58 -> 44;
         case 59 -> 25;
         case 60 -> 53;
         case 61 -> 24;
         case 62 -> 22;
         default -> 56;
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
      b[0] = "7:-B";
      b[1] = "\u000e\u000en1";
      b[2] = "g\u0019r\u0018";
      b[3] = double.class;
      c[3] = "java/lang/Double";
      b[4] = "\\50J[";
      b[5] = boolean.class;
      c[5] = "java/lang/Boolean";
      b[6] = "\u0007\u0000=\u001a";
      b[7] = "4Ie3";
      b[8] = ",\\\\}";
      b[9] = void.class;
      c[9] = "java/lang/Void";
      b[10] = "E6uZYF[>o\u0015;Z\\#";
      b[11] = "!0\u0005w";
      b[12] = "m\u001e{qEps\u0016a>8`s";
      b[13] = "04&]";
      b[14] = "S-X4;qX\"I{Z\u007fS)M!";
      b[15] = "{\u007fx\b";
      b[16] = "\u0005\nwY";
      b[17] = int.class;
      c[17] = "java/lang/Integer";
      b[18] = "l\u0002\u001b\t";
      b[19] = "0\u0011\u0011b";
      b[20] = "\u001bx[-";
      b[21] = "<\u0011DD\u0006/7\u001f\\BjXUN\u0018S\u000e+;\u0017MG\u0003\u0016<\u0011DD\u0006/7\u001f\\Bj";
      b[22] = "\u0001eD\"\u001dO\u0018iG& Rj.\u0000$\u001bF\u0004v\u0000&E\"\u0007~D|ND\u0000%\b; ";
      b[23] = "E~f?TN\f<2>%M~\u007f/l\u001eQ\u0010'/n@5";
      b[24] = "5\u0006#\u00148\u0002~\u0001 \tA\u001a\u0005\r%H8\u0006eG-D~b";
      b[25] = "n\u0014\f\u0004M42\bQ^+\u0001WO[\tFifC_\u0019\u001aY";
      b[26] = "wQ^lh'<V]q\u00117GZX0h#'\u0010P<.GwQ^lh'<V]q\u0011";
      b[27] = ";r.u8\u0004gw:fQ\u0018\n&3n>\u0010z6151v";
      b[28] = "bcEb\u001ef`lGRO\u001d9p\u0005-Fs| \u0018,&$l`\u00062Ha<}\u0007R";
      b[29] = "H0m\u0001.z\u0014,0[Hwqmh\u0019,*\u001f4=\r!\u0017Kk/\u0006uy\u0012>;\u000bH.\u0016n7\u0004%r\n3mb";
      b[30] = "\u0003\u0013HWWU\b\u001dPQ;\u0002j\u001fDPT\n\u001a\u000fF\u000b[l";
      b[31] = "\u0000\u001ajY=DIX>XLc;\u001b#\nw[UC#\b)?";
      b[32] = "\u001a\u000f\u0013\u0015WM\u0017\u0002LA5w'^\u0011\u001aXO\u001c\u0003J\fK2\u0019\u0000BAYQB\u0007RL5";
      b[33] = "V_\u0002GH\n\nZ\u0016T!1g\u000b\u001f\\N\u001e\u0017\u001b\u001d\u0007Ax\u000b\u000bJIK\u001c\u0018\u0001\n\u0007!";
      b[34] = "7wF\u001e{b3~\f\u001a\nS]-M\u00111g`=\u0001\u00101\u0003";
      b[35] = "KSE\u00028SF^\u001aVZOv\u0002G\r7QM_\u001c\u001b$,ME\u0018\\>B\u0015E\u001a\u0002Z";
      b[36] = "\u001d[]\u0016Ua\u0004W^\u0012hhv\u0010\u0019\u0010Sh\u0018H\u0019\u0012\r\f";
      b[37] = "\b\u000fp\f\u0018^\f\u0006:\bimbU{\u0003R[_E7\u0002R?\\^$\\\u0005\\\u0007Y4Qi";
      b[38] = "\\\u000f\u0012;w}Q\u0002Mo\u0015Ya_\u0017.id[\u0019D?k\u0002";
      b[39] = "J,L5\u0006MF(\\i6\u0005\bB\u0018dM\u0018K,A1Y\u0015v";
      b[40] = ">iT\u0004r~3d\u000bP\u0010b\u00038V\u000b}|8e\r\u001dn\u0001=f\u0005P|bfa\u0015]\u0010";
      b[41] = "j\u0017\u007f\u001b14f\u0013oG\u0001|ly+Jzak\u0017r\u001fnlV";
      b[42] = " >2R,}-3m\u0006Ny\u001dn7G2d'(dV0\u0002";
      b[43] = "`0\u001c\u0006>8d9V\u0002O\"\n>\u001c\u00173?0xO\u00061Y";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, l5.class.getClassLoader());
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
            var12 = b(1053250641349793L, 0L);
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
            var23 = b(1053250641349793L, 0L);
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
            var23 = b(1053250641349793L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 232 && var8 != 206 && var8 != 213 && var8 != 226) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 216) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 254) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 232) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 206) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 213) {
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
         throw new RuntimeException("a/l5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
