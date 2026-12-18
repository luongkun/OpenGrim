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

public class gl {
   private static final float M = 4.0F;
   private final tO l;
   private @Nullable Il w;
   private @Nullable Il z;
   private @Nullable Il G;
   private float r;
   private float a;
   private static int p;
   private static final long b = odd.yX(MethodHandles.lookup().lookupClass());
   private static final Object[] c = new Object[33];
   private static final String[] d = new String[33];

   public gl(tO var1) {
      this.l = var1;
   }

   public boolean f() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/gl.b J
      // 03: ldc2_w 67583093755423
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 928518034437750546
      // 0b: lload 1
      // 0c: invokedynamic h (JJ)I bsm=a/gl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifeq 38
      // 17: getfield a/gl.G La/Il;
      // 1a: ifnonnull 71
      // 1d: goto 2a
      // 20: ldc2_w 929987242373719032
      // 23: lload 1
      // 24: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/gl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: goto 38
      // 2e: ldc2_w 929987242373719032
      // 31: lload 1
      // 32: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/gl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: iload 3
      // 39: ifeq 5d
      // 3c: getfield a/gl.w La/Il;
      // 3f: ifnonnull 63
      // 42: goto 4f
      // 45: ldc2_w 929987242373719032
      // 48: lload 1
      // 49: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/gl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: aload 0
      // 50: goto 5d
      // 53: ldc2_w 929987242373719032
      // 56: lload 1
      // 57: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/gl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: getfield a/gl.z La/Il;
      // 60: ifnull 71
      // 63: bipush 1
      // 64: goto 72
      // 67: ldc2_w 929987242373719032
      // 6a: lload 1
      // 6b: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/gl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: athrow
      // 71: bipush 0
      // 72: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 19): 20 a/Pl
      // try (24 -> 28): 29 a/Pl
      // try (26 -> 34): 35 a/Pl
      // try (39 -> 43): 43 a/Pl
   }

   public boolean E() {
      try {
         if (this.G != null) {
            return true;
         }
      } catch (Pl var1) {
         throw a(var1);
      }

      return false;
   }

   public void h(CPg param1, float param2, float param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/gl.b J
      // 003: ldc2_w 27336486254927
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w -4921616836196169662
      // 00c: lload 4
      // 00e: invokedynamic h (JJ)I bsm=a/gl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: aload 0
      // 014: ldc2_w -4920979645743082724
      // 017: lload 4
      // 019: invokedynamic w (Ljava/lang/Object;JJ)V bsm=a/gl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01e: bipush 0
      // 01f: istore 7
      // 021: istore 6
      // 023: iload 7
      // 025: aload 1
      // 026: ldc2_w -4921196775117927967
      // 029: lload 4
      // 02b: invokedynamic w (Ljava/lang/Object;JJ)I bsm=a/gl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: if_icmpge 16f
      // 033: iload 6
      // 035: ifeq 179
      // 038: aload 1
      // 039: iload 7
      // 03b: ldc2_w -4920360014851018168
      // 03e: lload 4
      // 040: invokedynamic w (Ljava/lang/Object;IJJ)La/OB; bsm=a/gl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: astore 8
      // 047: aload 8
      // 049: iload 6
      // 04b: ifeq 139
      // 04e: instanceof a/Il
      // 051: ifeq 137
      // 054: goto 062
      // 057: ldc2_w -4920217968055282520
      // 05a: lload 4
      // 05c: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/gl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: athrow
      // 062: aload 8
      // 064: iload 6
      // 066: ifeq 139
      // 069: goto 077
      // 06c: ldc2_w -4920217968055282520
      // 06f: lload 4
      // 071: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/gl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: athrow
      // 077: checkcast a/Il
      // 07a: astore 9
      // 07c: aload 9
      // 07e: ldc2_w -4920466212804490922
      // 081: lload 4
      // 083: invokedynamic w (Ljava/lang/Object;JJ)Z bsm=a/gl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: ifeq 137
      // 08b: aload 9
      // 08d: ldc2_w -4920713142798355293
      // 090: lload 4
      // 092: invokedynamic w (Ljava/lang/Object;JJ)La/tA; bsm=a/gl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: ldc2_w -4920542352502964875
      // 09a: lload 4
      // 09c: invokedynamic á (JJ)La/tA; bsm=a/gl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: if_acmpne 0f7
      // 0a4: goto 0b2
      // 0a7: ldc2_w -4920217968055282520
      // 0aa: lload 4
      // 0ac: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/gl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: athrow
      // 0b2: aload 0
      // 0b3: aload 0
      // 0b4: iload 6
      // 0b6: ifeq 0ec
      // 0b9: goto 0c7
      // 0bc: ldc2_w -4920217968055282520
      // 0bf: lload 4
      // 0c1: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/gl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: athrow
      // 0c7: getfield a/gl.w La/Il;
      // 0ca: ifnonnull 0eb
      // 0cd: goto 0db
      // 0d0: ldc2_w -4920217968055282520
      // 0d3: lload 4
      // 0d5: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/gl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: athrow
      // 0db: aload 9
      // 0dd: goto 0ef
      // 0e0: ldc2_w -4920217968055282520
      // 0e3: lload 4
      // 0e5: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/gl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: athrow
      // 0eb: aload 0
      // 0ec: getfield a/gl.w La/Il;
      // 0ef: putfield a/gl.w La/Il;
      // 0f2: iload 6
      // 0f4: ifne 137
      // 0f7: aload 0
      // 0f8: aload 0
      // 0f9: iload 6
      // 0fb: ifeq 131
      // 0fe: goto 10c
      // 101: ldc2_w -4920217968055282520
      // 104: lload 4
      // 106: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/gl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: athrow
      // 10c: getfield a/gl.z La/Il;
      // 10f: ifnonnull 130
      // 112: goto 120
      // 115: ldc2_w -4920217968055282520
      // 118: lload 4
      // 11a: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/gl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: athrow
      // 120: aload 9
      // 122: goto 134
      // 125: ldc2_w -4920217968055282520
      // 128: lload 4
      // 12a: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/gl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: athrow
      // 130: aload 0
      // 131: getfield a/gl.z La/Il;
      // 134: putfield a/gl.z La/Il;
      // 137: aload 8
      // 139: ldc2_w -4921665337039653974
      // 13c: lload 4
      // 13e: invokedynamic w (Ljava/lang/Object;JJ)Z bsm=a/gl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: ifeq 159
      // 146: iload 6
      // 148: ifne 16f
      // 14b: goto 159
      // 14e: ldc2_w -4920217968055282520
      // 151: lload 4
      // 153: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/gl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: athrow
      // 159: iinc 7 1
      // 15c: iload 6
      // 15e: ifne 023
      // 161: goto 16f
      // 164: ldc2_w -4920217968055282520
      // 167: lload 4
      // 169: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/gl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: athrow
      // 16f: aload 0
      // 170: fload 2
      // 171: putfield a/gl.r F
      // 174: aload 0
      // 175: fload 3
      // 176: putfield a/gl.a F
      // 179: return
      // try (28 -> 33): 34 a/Pl
      // try (31 -> 41): 42 a/Pl
      // try (48 -> 61): 62 a/Pl
      // try (53 -> 70): 71 a/Pl
      // try (66 -> 77): 78 a/Pl
      // try (75 -> 84): 84 a/Pl
      // try (90 -> 97): 98 a/Pl
      // try (93 -> 104): 105 a/Pl
      // try (102 -> 111): 111 a/Pl
      // try (119 -> 125): 126 a/Pl
      // try (123 -> 133): 134 a/Pl
   }

   public @Nullable Il N(float param1, float param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/gl.b J
      // 03: ldc2_w 80153178971633
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 6848115140558800957
      // 0b: lload 3
      // 0c: invokedynamic h (JJ)I bsm=a/gl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: fload 1
      // 12: aload 0
      // 13: getfield a/gl.r F
      // 16: fsub
      // 17: invokestatic java/lang/Math.abs (F)F
      // 1a: fstore 6
      // 1c: istore 5
      // 1e: fload 2
      // 1f: aload 0
      // 20: getfield a/gl.a F
      // 23: fsub
      // 24: invokestatic java/lang/Math.abs (F)F
      // 27: fstore 7
      // 29: aload 0
      // 2a: iload 5
      // 2c: ifne 8e
      // 2f: getfield a/gl.z La/Il;
      // 32: ifnull 8d
      // 35: goto 42
      // 38: ldc2_w 6848162940573315094
      // 3b: lload 3
      // 3c: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/gl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: fload 7
      // 44: iload 5
      // 46: ifne 78
      // 49: goto 56
      // 4c: ldc2_w 6848162940573315094
      // 4f: lload 3
      // 50: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/gl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: ldc 4.0
      // 58: fcmpl
      // 59: iflt 8d
      // 5c: goto 69
      // 5f: ldc2_w 6848162940573315094
      // 62: lload 3
      // 63: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/gl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: fload 7
      // 6b: goto 78
      // 6e: ldc2_w 6848162940573315094
      // 71: lload 3
      // 72: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/gl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: fload 6
      // 7a: fcmpl
      // 7b: iflt 8d
      // 7e: aload 0
      // 7f: getfield a/gl.z La/Il;
      // 82: areturn
      // 83: ldc2_w 6848162940573315094
      // 86: lload 3
      // 87: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/gl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: athrow
      // 8d: aload 0
      // 8e: getfield a/gl.w La/Il;
      // 91: ifnull df
      // 94: fload 6
      // 96: iload 5
      // 98: ifne ca
      // 9b: goto a8
      // 9e: ldc2_w 6848162940573315094
      // a1: lload 3
      // a2: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/gl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: athrow
      // a8: ldc 4.0
      // aa: fcmpl
      // ab: iflt df
      // ae: goto bb
      // b1: ldc2_w 6848162940573315094
      // b4: lload 3
      // b5: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/gl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ba: athrow
      // bb: fload 6
      // bd: goto ca
      // c0: ldc2_w 6848162940573315094
      // c3: lload 3
      // c4: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/gl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c9: athrow
      // ca: fload 7
      // cc: fcmpl
      // cd: iflt df
      // d0: aload 0
      // d1: getfield a/gl.w La/Il;
      // d4: areturn
      // d5: ldc2_w 6848162940573315094
      // d8: lload 3
      // d9: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/gl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // de: athrow
      // df: aconst_null
      // e0: areturn
      // try (20 -> 25): 26 a/Pl
      // try (23 -> 33): 34 a/Pl
      // try (30 -> 41): 42 a/Pl
      // try (38 -> 47): 48 a/Pl
      // try (52 -> 58): 58 a/Pl
      // try (63 -> 68): 69 a/Pl
      // try (65 -> 76): 77 a/Pl
      // try (73 -> 82): 83 a/Pl
      // try (87 -> 93): 93 a/Pl
   }

   public void d(Il var1, float var2, float var3, long var4) {
      long var6 = b ^ 50919259227357L;
      long var10001 = var6 ^ 103458782535582L;
      int var8 = (int)((var6 ^ 103458782535582L) >>> 32);
      int var9 = (int)((var6 ^ 103458782535582L) << 32 >>> 48);
      int var10 = (int)(var10001 << 48 >>> 48);
      this.G = var1;
      this.w = null;
      this.z = null;
      Object[] var10009 = new Object[]{null, null, null, null, null, Integer.valueOf((short)var10)};
      var10009[4] = var9;
      var10009[3] = var3;
      var10009[2] = var8;
      var10009[1] = var2;
      var10009[0] = var1;
      a<"w">(var1, a<"w">(this, var10009, 442918974931255147L, var6), var4, 443216501773292485L, var6);
   }

   public void Y(float var1, float var2, long var3) {
      long var5 = b ^ 5812490291365L;
      long var10001 = var5 ^ 128774340072422L;
      int var7 = (int)((var5 ^ 128774340072422L) >>> 32);
      int var8 = (int)((var5 ^ 128774340072422L) << 32 >>> 48);
      int var9 = (int)(var10001 << 48 >>> 48);
      int var10000 = a<"h">(-8477751396407166552L, var5);
      Il var11 = this.G;
      int var10 = var10000;

      label20: {
         try {
            var13 = var11;
            if (var10 == 0) {
               break label20;
            }

            if (var11 == null) {
               return;
            }
         } catch (Pl var12) {
            throw a<"h">(var12, -8476405317696740030L, var5);
         }

         var13 = var11;
      }

      Object[] var10009 = new Object[]{null, null, null, null, null, Integer.valueOf((short)var9)};
      var10009[4] = var8;
      var10009[3] = var2;
      var10009[2] = var7;
      var10009[1] = var1;
      var10009[0] = var11;
      a<"w">(var13, a<"w">(this, var10009, -8476412830604709101L, var5), var3, -8476811282359905363L, var5);
   }

   public void q(long var1) {
      long var3 = b ^ 85212814088077L;
      Il var6 = this.G;
      int var10000 = a<"h">(6156617283482216064L, var3);
      this.G = null;
      int var5 = var10000;

      label20: {
         try {
            var8 = var6;
            if (var5 == 0) {
               break label20;
            }

            if (var6 == null) {
               return;
            }
         } catch (Pl var7) {
            throw a<"h">(var7, 6157980414273976938L, var3);
         }

         var8 = var6;
      }

      a<"w">(var8, var1, true, 6158532349214068386L, var3);
   }

   public void J() {
      long var1 = b ^ 76408858070247L;
      int var10000 = a<"h">(1017648553388808491L, var1);
      Il var4 = this.G;
      this.G = null;
      int var3 = var10000;

      label20: {
         try {
            this.w = null;
            this.z = null;
            var6 = var4;
            if (var3 != 0) {
               break label20;
            }

            if (var4 == null) {
               return;
            }
         } catch (Pl var5) {
            throw a<"h">(var5, 1017675462715416832L, var1);
         }

         var6 = var4;
      }

      a<"w">(var6, 0L, false, 1017119125370852808L, var1);
   }

   private float C(Object[] var1) {
      Il var2 = (Il)var1[0];
      float var6 = (Float)var1[1];
      int var7 = (Integer)var1[4];
      int var4 = (Integer)var1[2];
      int var3 = (Integer)var1[5];
      float var5 = (Float)var1[3];
      long var8 = ((long)var4 << 32 | (long)var7 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ b;
      int var10 = a<"w">(this.l, var2, -7257684792032242634L, var8);

      try {
         if (var10 < 0) {
            return a<"w">(a<"w">(var2, -7258673290804571055L, var8), var6, var5, -7257710997793076148L, var8);
         }
      } catch (Pl var11) {
         throw a<"h">(var11, -7258182204570717094L, var8);
      }

      return a<"w">(
         a<"w">(var2, -7258673290804571055L, var8),
         a<"w">(this.l, var10, var6, var5, -7258059137954329836L, var8),
         a<"w">(this.l, var10, var6, var5, -7256579759481601133L, var8),
         -7257710997793076148L,
         var8
      );
   }

   public static void I(int var0) {
      p = var0;
   }

   public static int i() {
      return p;
   }

   public static int w() {
      int var0 = i();
      return var0 == 0 ? 125 : 0;
   }

   static {
      long var0 = b ^ 86689102932576L;
      a();
      if (a<"h">(7536882132289224620L, var0) != 0) {
         a<"h">(86, 7537826787932111337L, var0);
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 43;
         case 1 -> 9;
         case 2 -> 23;
         case 3 -> 16;
         case 4 -> 45;
         case 5 -> 12;
         case 6 -> 32;
         case 7 -> 57;
         case 8 -> 20;
         case 9 -> 53;
         case 10 -> 42;
         case 11 -> 3;
         case 12 -> 21;
         case 13 -> 27;
         case 14 -> 49;
         case 15 -> 28;
         case 16 -> 31;
         case 17 -> 30;
         case 18 -> 17;
         case 19 -> 34;
         case 20 -> 51;
         case 21 -> 6;
         case 22 -> 25;
         case 23 -> 60;
         case 24 -> 55;
         case 25 -> 39;
         case 26 -> 5;
         case 27 -> 62;
         case 28 -> 26;
         case 29 -> 19;
         case 30 -> 54;
         case 31 -> 46;
         case 32 -> 18;
         case 33 -> 56;
         case 34 -> 41;
         case 35 -> 50;
         case 36 -> 47;
         case 37 -> 11;
         case 38 -> 2;
         case 39 -> 8;
         case 40 -> 38;
         case 41 -> 40;
         case 42 -> 14;
         case 43 -> 58;
         case 44 -> 0;
         case 45 -> 10;
         case 46 -> 36;
         case 47 -> 52;
         case 48 -> 63;
         case 49 -> 33;
         case 50 -> 44;
         case 51 -> 4;
         case 52 -> 15;
         case 53 -> 35;
         case 54 -> 48;
         case 55 -> 29;
         case 56 -> 37;
         case 57 -> 1;
         case 58 -> 59;
         case 59 -> 22;
         case 60 -> 13;
         case 61 -> 24;
         case 62 -> 61;
         default -> 7;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      c[0] = "\fhy\u0001";
      c[1] = int.class;
      d[1] = "java/lang/Integer";
      c[2] = void.class;
      d[2] = "java/lang/Void";
      c[3] = "\u001c\u007fcN";
      c[4] = float.class;
      d[4] = "java/lang/Float";
      c[5] = "!\u0001h7";
      c[6] = "1tC\u001f";
      c[7] = "\bi\u0001\u0017";
      c[8] = "\u0006\u001a\u0011k";
      c[9] = "wH\u0017uK%\u0002h\u001czZjcf\u0017q^0\u0017";
      c[10] = long.class;
      d[10] = "java/lang/Long";
      c[11] = boolean.class;
      d[11] = "java/lang/Boolean";
      c[12] = "qX\u001b\u0014\u007f";
      c[13] = "b]!CN%iR0\f/+bY4V";
      c[14] = "aB\u0010=Tri\u0003\u0004QWB|@\u0006h[9;D\u0019Q";
      c[15] = "2n&W\u0002\u0014d{6_e\f\u000e45\u0002\\\u001f1usT_p";
      c[16] = "8\u0015;\u001e\u001f.fO'\\} \u0002Jm]\u0017o9\b!@\u001d^9@$OLe{\f9E}e3\t6\u0014F'\u007f\u0014<%";
      c[17] = "j\u001eR1Y7b_F]y\u00076_J'\u0000>nSF6;";
      c[18] = "ol&\u001a{@,*n_\u001b~Qm?YgGmni^g%n,d\u001ct\u001a/j2\u001f\u001b\u001c/#.\u001e\"D#/?%";
      c[19] = "\u0005:Ydv;Y3Xk\u000e>>v\u0001hk2Z \u0014xcUFw\u001b<c.\u0001s\u0004\u0005";
      c[20] = "e`%\u0002t^;k'\bEAUb}\u0013|\\.%y\fE";
      c[21] = "\u0013H2]q^OA3R\t\u007f(@2C0]S\u00076\\\t\u000b\u0019@e\r2IU]o<2\u0001PR>\u0007pMMX\u000f\u00078HB\t4EtUH8";
      c[22] = "\u0013<Aep\u0007\u001b}U\tS7\u000e>W0\u007fLI:H\t+I\u0007y\u00130sE\u000bh(";
      c[23] = "e\u000b\u0016!b(&M^d\u00021[\u000eUfh|`L\u0019{bMd^\u0018b`qg\b\u001fb\u0002t%D\u001e%;,)H\u000f\u001e";
      c[24] = "FS;\"G\u0003\u0018X9(v0vQc3O\u0001\r\u0016g,vP\u0013D;+\u0012\u0006\u0006T3L";
      c[25] = "Y\u0001\u001e\u001b\u007f!Q@\nwb\u0011D\u0003\bNpj\u0003\u0007\u0017w";
      c[26] = "P\u0013pf4!XRd\n?\u0011\b\u0016z39\u007f[\u0012gtV,\u000fO e8\u007f\u000bRg\n";
      c[27] = "\u0002+f\u001a,$\njrv\u0005\u0014Yq1\u001dtn\u0000v>IN/VleGum\u001aqov";
      c[28] = "vA\u001bQw\u000f5\u0007S\u0014\u0017\bHDX\u0016}[s\u0006\u0014\u000bwjw\u0014\u0015\u0012uVtB\u0012\u0012\u0017S6\u000e\u0013U.\u000b:\u0002\u0002n";
      c[29] = "yz\u001afl\u0015:<R#\f\bG~\f>7\u00127 V\"up";
      c[30] = "a\u0013=D^U\"Uu\u0001>a_\u00121K\u0007_`Sw\u001d\u00040";
      c[31] = "\tC\u007fr\u0000YW\u0019c0bh3\u001d|.YKCC&2\u001b";
      c[32] = "p.m}vC,'lr\u000eGK&mc7@0ai|\u000e\u0016z&:-5T6;0\u001c5\u001c34a'wP.>P'?U!okesH+^";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, gl.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(929456410657131L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(929456410657131L, 0L);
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
                  c[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(929456410657131L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'B' && var8 != 217 && var8 != 225 && var8 != 'X') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'w') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'h') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'B') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 217) {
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
         throw new RuntimeException("a/gl" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
