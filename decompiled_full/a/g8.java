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

public class g8 {
   private float U;
   private float L;
   private float h;
   private float K;
   private float g;
   private float F;
   private float a;
   private float c;
   private float B;
   private float e;
   private float l;
   private float q;
   private float C;
   private float w;
   private float V;
   private float O;
   private static final long b = odd.Dr(MethodHandles.lookup().lookupClass());
   private static final long[] d;
   private static final ConcurrentMap f;
   private static final Map i = new HashMap(13);
   private static final Object[] j = new Object[15];
   private static final String[] k = new String[15];

   public g8() {
      this.U = 1.0F;
      this.F = 1.0F;
      this.l = 1.0F;
      this.O = 1.0F;
   }

   public g8(g8 var1) {
      this.z(var1);
   }

   public static g8 d(LI var0) {
      return new g8()
         .o(
            (float)var0.lB(),
            (float)var0.lC(),
            (float)var0.l9(),
            (float)var0.lu(),
            (float)var0.lU(),
            (float)var0.lF(),
            (float)var0.l7(),
            (float)var0.lj(),
            (float)var0.l8(),
            (float)var0.lH(),
            (float)var0.lP(),
            (float)var0.lO(),
            (float)var0.lX(),
            (float)var0.lo(),
            (float)var0.l5(),
            (float)var0.la()
         );
   }

   public float X() {
      return this.U;
   }

   public float c() {
      return this.L;
   }

   public float V() {
      return this.h;
   }

   public float I() {
      return this.K;
   }

   public float a() {
      return this.g;
   }

   public float k() {
      return this.F;
   }

   public float b() {
      return this.a;
   }

   public float i() {
      return this.c;
   }

   public float C() {
      return this.B;
   }

   public float O() {
      return this.e;
   }

   public float A() {
      return this.l;
   }

   public float T() {
      return this.q;
   }

   public float J() {
      return this.C;
   }

   public float w() {
      return this.w;
   }

   public float Q() {
      return this.V;
   }

   public float L() {
      return this.O;
   }

   public g8 z(g8 var1) {
      return this.o(var1.U, var1.L, var1.h, var1.K, var1.g, var1.F, var1.a, var1.c, var1.B, var1.e, var1.l, var1.q, var1.C, var1.w, var1.V, var1.O);
   }

   public g8 o(
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      float var15,
      float var16
   ) {
      this.U = var1;
      this.L = var2;
      this.h = var3;
      this.K = var4;
      this.g = var5;
      this.F = var6;
      this.a = var7;
      this.c = var8;
      this.B = var9;
      this.e = var10;
      this.l = var11;
      this.q = var12;
      this.C = var13;
      this.w = var14;
      this.V = var15;
      this.O = var16;
      return this;
   }

   public g8 z(WU var1) {
      return this.o(var1.S(), var1.a(), var1.e(), 0.0F, var1.U(), var1.T(), var1.W(), 0.0F, var1.Q(), var1.w(), var1.c(), 0.0F, 0.0F, 0.0F, 0.0F, 1.0F);
   }

   public g8 C(float var1, float var2, float var3, float var4) {
      float var5 = var4 * var4;
      float var6 = var1 * var1;
      float var7 = var2 * var2;
      float var8 = var3 * var3;
      float var9 = var3 * var4;
      float var10 = var9 + var9;
      float var11 = var1 * var2;
      float var12 = var11 + var11;
      float var13 = var1 * var3;
      float var14 = var13 + var13;
      float var15 = var2 * var4;
      float var16 = var15 + var15;
      float var17 = var2 * var3;
      float var18 = var17 + var17;
      float var19 = var1 * var4;
      float var20 = var19 + var19;
      return this.o(
         var5 + var6 - var8 - var7,
         var12 + var10,
         var14 - var16,
         0.0F,
         -var10 + var12,
         var7 - var8 + var5 - var6,
         var18 + var20,
         0.0F,
         var16 + var14,
         var18 - var20,
         var8 - var7 - var6 + var5,
         0.0F,
         0.0F,
         0.0F,
         0.0F,
         1.0F
      );
   }

   public g8 w(float var1, float var2, float var3) {
      return this.o(1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, var1, var2, var3, 1.0F);
   }

   public g8 w(g8 var1) {
      long var2 = b ^ 131307489596493L;
      int[] var4 = b<"Â">(-162526657000610547L, var2);

      try {
         g8 var10000 = this.o(
            this.U * var1.U + (this.g * var1.L + (this.B * var1.h + this.C * var1.K)),
            this.L * var1.U + (this.F * var1.L + (this.e * var1.h + this.w * var1.K)),
            this.h * var1.U + (this.a * var1.L + (this.l * var1.h + this.V * var1.K)),
            this.K * var1.U + (this.c * var1.L + (this.q * var1.h + this.O * var1.K)),
            this.U * var1.g + (this.g * var1.F + (this.B * var1.a + this.C * var1.c)),
            this.L * var1.g + (this.F * var1.F + (this.e * var1.a + this.w * var1.c)),
            this.h * var1.g + (this.a * var1.F + (this.l * var1.a + this.V * var1.c)),
            this.K * var1.g + (this.c * var1.F + (this.q * var1.a + this.O * var1.c)),
            this.U * var1.B + (this.g * var1.e + (this.B * var1.l + this.C * var1.q)),
            this.L * var1.B + (this.F * var1.e + (this.e * var1.l + this.w * var1.q)),
            this.h * var1.B + (this.a * var1.e + (this.l * var1.l + this.V * var1.q)),
            this.K * var1.B + (this.c * var1.e + (this.q * var1.l + this.O * var1.q)),
            this.U * var1.C + (this.g * var1.w + (this.B * var1.V + this.C * var1.O)),
            this.L * var1.C + (this.F * var1.w + (this.e * var1.V + this.w * var1.O)),
            this.h * var1.C + (this.a * var1.w + (this.l * var1.V + this.V * var1.O)),
            this.K * var1.C + (this.c * var1.w + (this.q * var1.V + this.O * var1.O))
         );
         if (b<"Â">(-162213826843140934L, var2)) {
            b<"Â">(new int[4], -162461257904184173L, var2);
         }

         return var10000;
      } catch (Pl var5) {
         throw b<"Â">(var5, -162338647170820086L, var2);
      }
   }

   public g8 d(float var1, float var2, float var3) {
      return this.o(
         this.U * var1,
         this.L * var1,
         this.h * var1,
         this.K * var1,
         this.g * var2,
         this.F * var2,
         this.a * var2,
         this.c * var2,
         this.B * var3,
         this.e * var3,
         this.l * var3,
         this.q * var3,
         this.C,
         this.w,
         this.V,
         this.O
      );
   }

   public g8 Y() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/g8.b J
      // 003: ldc2_w 81657837357237
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: getfield a/g8.U F
      // 00c: aload 0
      // 00d: getfield a/g8.F F
      // 010: fmul
      // 011: aload 0
      // 012: getfield a/g8.L F
      // 015: aload 0
      // 016: getfield a/g8.g F
      // 019: fmul
      // 01a: fsub
      // 01b: fstore 4
      // 01d: aload 0
      // 01e: getfield a/g8.U F
      // 021: aload 0
      // 022: getfield a/g8.a F
      // 025: fmul
      // 026: aload 0
      // 027: getfield a/g8.h F
      // 02a: aload 0
      // 02b: getfield a/g8.g F
      // 02e: fmul
      // 02f: fsub
      // 030: fstore 5
      // 032: aload 0
      // 033: getfield a/g8.U F
      // 036: aload 0
      // 037: getfield a/g8.c F
      // 03a: fmul
      // 03b: aload 0
      // 03c: getfield a/g8.K F
      // 03f: aload 0
      // 040: getfield a/g8.g F
      // 043: fmul
      // 044: fsub
      // 045: fstore 6
      // 047: aload 0
      // 048: getfield a/g8.L F
      // 04b: aload 0
      // 04c: getfield a/g8.a F
      // 04f: fmul
      // 050: aload 0
      // 051: getfield a/g8.h F
      // 054: aload 0
      // 055: getfield a/g8.F F
      // 058: fmul
      // 059: fsub
      // 05a: fstore 7
      // 05c: aload 0
      // 05d: getfield a/g8.L F
      // 060: aload 0
      // 061: getfield a/g8.c F
      // 064: fmul
      // 065: aload 0
      // 066: getfield a/g8.K F
      // 069: aload 0
      // 06a: getfield a/g8.F F
      // 06d: fmul
      // 06e: fsub
      // 06f: fstore 8
      // 071: ldc2_w 7009478942240799221
      // 074: lload 1
      // 075: invokedynamic Â (JJ)[I bsm=a/g8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: aload 0
      // 07b: getfield a/g8.h F
      // 07e: aload 0
      // 07f: getfield a/g8.c F
      // 082: fmul
      // 083: aload 0
      // 084: getfield a/g8.K F
      // 087: aload 0
      // 088: getfield a/g8.a F
      // 08b: fmul
      // 08c: fsub
      // 08d: fstore 9
      // 08f: aload 0
      // 090: getfield a/g8.B F
      // 093: aload 0
      // 094: getfield a/g8.w F
      // 097: fmul
      // 098: aload 0
      // 099: getfield a/g8.e F
      // 09c: aload 0
      // 09d: getfield a/g8.C F
      // 0a0: fmul
      // 0a1: fsub
      // 0a2: fstore 10
      // 0a4: aload 0
      // 0a5: getfield a/g8.B F
      // 0a8: aload 0
      // 0a9: getfield a/g8.V F
      // 0ac: fmul
      // 0ad: aload 0
      // 0ae: getfield a/g8.l F
      // 0b1: aload 0
      // 0b2: getfield a/g8.C F
      // 0b5: fmul
      // 0b6: fsub
      // 0b7: fstore 11
      // 0b9: astore 3
      // 0ba: aload 0
      // 0bb: getfield a/g8.B F
      // 0be: aload 0
      // 0bf: getfield a/g8.O F
      // 0c2: fmul
      // 0c3: aload 0
      // 0c4: getfield a/g8.q F
      // 0c7: aload 0
      // 0c8: getfield a/g8.C F
      // 0cb: fmul
      // 0cc: fsub
      // 0cd: fstore 12
      // 0cf: aload 0
      // 0d0: getfield a/g8.e F
      // 0d3: aload 0
      // 0d4: getfield a/g8.V F
      // 0d7: fmul
      // 0d8: aload 0
      // 0d9: getfield a/g8.l F
      // 0dc: aload 0
      // 0dd: getfield a/g8.w F
      // 0e0: fmul
      // 0e1: fsub
      // 0e2: fstore 13
      // 0e4: aload 0
      // 0e5: getfield a/g8.e F
      // 0e8: aload 0
      // 0e9: getfield a/g8.O F
      // 0ec: fmul
      // 0ed: aload 0
      // 0ee: getfield a/g8.q F
      // 0f1: aload 0
      // 0f2: getfield a/g8.w F
      // 0f5: fmul
      // 0f6: fsub
      // 0f7: fstore 14
      // 0f9: aload 0
      // 0fa: getfield a/g8.l F
      // 0fd: aload 0
      // 0fe: getfield a/g8.O F
      // 101: fmul
      // 102: aload 0
      // 103: getfield a/g8.q F
      // 106: aload 0
      // 107: getfield a/g8.V F
      // 10a: fmul
      // 10b: fsub
      // 10c: fstore 15
      // 10e: fconst_1
      // 10f: fload 4
      // 111: fload 15
      // 113: fmul
      // 114: fload 5
      // 116: fload 14
      // 118: fmul
      // 119: fsub
      // 11a: fload 6
      // 11c: fload 13
      // 11e: fmul
      // 11f: fadd
      // 120: fload 7
      // 122: fload 12
      // 124: fmul
      // 125: fadd
      // 126: fload 8
      // 128: fload 11
      // 12a: fmul
      // 12b: fsub
      // 12c: fload 9
      // 12e: fload 10
      // 130: fmul
      // 131: fadd
      // 132: fdiv
      // 133: fstore 16
      // 135: aload 0
      // 136: aload 0
      // 137: getfield a/g8.F F
      // 13a: fload 15
      // 13c: fmul
      // 13d: aload 0
      // 13e: getfield a/g8.a F
      // 141: fneg
      // 142: fload 14
      // 144: fmul
      // 145: aload 0
      // 146: getfield a/g8.c F
      // 149: fload 13
      // 14b: fmul
      // 14c: fadd
      // 14d: fadd
      // 14e: fload 16
      // 150: fmul
      // 151: aload 0
      // 152: getfield a/g8.L F
      // 155: fneg
      // 156: fload 15
      // 158: fmul
      // 159: aload 0
      // 15a: getfield a/g8.h F
      // 15d: fload 14
      // 15f: fmul
      // 160: aload 0
      // 161: getfield a/g8.K F
      // 164: fneg
      // 165: fload 13
      // 167: fmul
      // 168: fadd
      // 169: fadd
      // 16a: fload 16
      // 16c: fmul
      // 16d: aload 0
      // 16e: getfield a/g8.w F
      // 171: fload 9
      // 173: fmul
      // 174: aload 0
      // 175: getfield a/g8.V F
      // 178: fneg
      // 179: fload 8
      // 17b: fmul
      // 17c: aload 0
      // 17d: getfield a/g8.O F
      // 180: fload 7
      // 182: fmul
      // 183: fadd
      // 184: fadd
      // 185: fload 16
      // 187: fmul
      // 188: aload 0
      // 189: getfield a/g8.e F
      // 18c: fneg
      // 18d: fload 9
      // 18f: fmul
      // 190: aload 0
      // 191: getfield a/g8.l F
      // 194: fload 8
      // 196: fmul
      // 197: aload 0
      // 198: getfield a/g8.q F
      // 19b: fneg
      // 19c: fload 7
      // 19e: fmul
      // 19f: fadd
      // 1a0: fadd
      // 1a1: fload 16
      // 1a3: fmul
      // 1a4: aload 0
      // 1a5: getfield a/g8.g F
      // 1a8: fneg
      // 1a9: fload 15
      // 1ab: fmul
      // 1ac: aload 0
      // 1ad: getfield a/g8.a F
      // 1b0: fload 12
      // 1b2: fmul
      // 1b3: aload 0
      // 1b4: getfield a/g8.c F
      // 1b7: fneg
      // 1b8: fload 11
      // 1ba: fmul
      // 1bb: fadd
      // 1bc: fadd
      // 1bd: fload 16
      // 1bf: fmul
      // 1c0: aload 0
      // 1c1: getfield a/g8.U F
      // 1c4: fload 15
      // 1c6: fmul
      // 1c7: aload 0
      // 1c8: getfield a/g8.h F
      // 1cb: fneg
      // 1cc: fload 12
      // 1ce: fmul
      // 1cf: aload 0
      // 1d0: getfield a/g8.K F
      // 1d3: fload 11
      // 1d5: fmul
      // 1d6: fadd
      // 1d7: fadd
      // 1d8: fload 16
      // 1da: fmul
      // 1db: aload 0
      // 1dc: getfield a/g8.C F
      // 1df: fneg
      // 1e0: fload 9
      // 1e2: fmul
      // 1e3: aload 0
      // 1e4: getfield a/g8.V F
      // 1e7: fload 6
      // 1e9: fmul
      // 1ea: aload 0
      // 1eb: getfield a/g8.O F
      // 1ee: fneg
      // 1ef: fload 5
      // 1f1: fmul
      // 1f2: fadd
      // 1f3: fadd
      // 1f4: fload 16
      // 1f6: fmul
      // 1f7: aload 0
      // 1f8: getfield a/g8.B F
      // 1fb: fload 9
      // 1fd: fmul
      // 1fe: aload 0
      // 1ff: getfield a/g8.l F
      // 202: fneg
      // 203: fload 6
      // 205: fmul
      // 206: aload 0
      // 207: getfield a/g8.q F
      // 20a: fload 5
      // 20c: fmul
      // 20d: fadd
      // 20e: fadd
      // 20f: fload 16
      // 211: fmul
      // 212: aload 0
      // 213: getfield a/g8.g F
      // 216: fload 14
      // 218: fmul
      // 219: aload 0
      // 21a: getfield a/g8.F F
      // 21d: fneg
      // 21e: fload 12
      // 220: fmul
      // 221: aload 0
      // 222: getfield a/g8.c F
      // 225: fload 10
      // 227: fmul
      // 228: fadd
      // 229: fadd
      // 22a: fload 16
      // 22c: fmul
      // 22d: aload 0
      // 22e: getfield a/g8.U F
      // 231: fneg
      // 232: fload 14
      // 234: fmul
      // 235: aload 0
      // 236: getfield a/g8.L F
      // 239: fload 12
      // 23b: fmul
      // 23c: aload 0
      // 23d: getfield a/g8.K F
      // 240: fneg
      // 241: fload 10
      // 243: fmul
      // 244: fadd
      // 245: fadd
      // 246: fload 16
      // 248: fmul
      // 249: aload 0
      // 24a: getfield a/g8.C F
      // 24d: fload 8
      // 24f: fmul
      // 250: aload 0
      // 251: getfield a/g8.w F
      // 254: fneg
      // 255: fload 6
      // 257: fmul
      // 258: aload 0
      // 259: getfield a/g8.O F
      // 25c: fload 4
      // 25e: fmul
      // 25f: fadd
      // 260: fadd
      // 261: fload 16
      // 263: fmul
      // 264: aload 0
      // 265: getfield a/g8.B F
      // 268: fneg
      // 269: fload 8
      // 26b: fmul
      // 26c: aload 0
      // 26d: getfield a/g8.e F
      // 270: fload 6
      // 272: fmul
      // 273: aload 0
      // 274: getfield a/g8.q F
      // 277: fneg
      // 278: fload 4
      // 27a: fmul
      // 27b: fadd
      // 27c: fadd
      // 27d: fload 16
      // 27f: fmul
      // 280: aload 0
      // 281: getfield a/g8.g F
      // 284: fneg
      // 285: fload 13
      // 287: fmul
      // 288: aload 0
      // 289: getfield a/g8.F F
      // 28c: fload 11
      // 28e: fmul
      // 28f: aload 0
      // 290: getfield a/g8.a F
      // 293: fneg
      // 294: fload 10
      // 296: fmul
      // 297: fadd
      // 298: fadd
      // 299: fload 16
      // 29b: fmul
      // 29c: aload 0
      // 29d: getfield a/g8.U F
      // 2a0: fload 13
      // 2a2: fmul
      // 2a3: aload 0
      // 2a4: getfield a/g8.L F
      // 2a7: fneg
      // 2a8: fload 11
      // 2aa: fmul
      // 2ab: aload 0
      // 2ac: getfield a/g8.h F
      // 2af: fload 10
      // 2b1: fmul
      // 2b2: fadd
      // 2b3: fadd
      // 2b4: fload 16
      // 2b6: fmul
      // 2b7: aload 0
      // 2b8: getfield a/g8.C F
      // 2bb: fneg
      // 2bc: fload 7
      // 2be: fmul
      // 2bf: aload 0
      // 2c0: getfield a/g8.w F
      // 2c3: fload 5
      // 2c5: fmul
      // 2c6: aload 0
      // 2c7: getfield a/g8.V F
      // 2ca: fneg
      // 2cb: fload 4
      // 2cd: fmul
      // 2ce: fadd
      // 2cf: fadd
      // 2d0: fload 16
      // 2d2: fmul
      // 2d3: aload 0
      // 2d4: getfield a/g8.B F
      // 2d7: fload 7
      // 2d9: fmul
      // 2da: aload 0
      // 2db: getfield a/g8.e F
      // 2de: fneg
      // 2df: fload 5
      // 2e1: fmul
      // 2e2: aload 0
      // 2e3: getfield a/g8.l F
      // 2e6: fload 4
      // 2e8: fmul
      // 2e9: fadd
      // 2ea: fadd
      // 2eb: fload 16
      // 2ed: fmul
      // 2ee: invokevirtual a/g8.o (FFFFFFFFFFFFFFFF)La/g8;
      // 2f1: aload 3
      // 2f2: ifnull 326
      // 2f5: ldc2_w 7009428001388956210
      // 2f8: lload 1
      // 2f9: invokedynamic Â (JJ)Z bsm=a/g8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fe: ifeq 31c
      // 301: goto 30e
      // 304: ldc2_w 7009708733784999154
      // 307: lload 1
      // 308: invokedynamic Â (Ljava/lang/Object;JJ)La/Pl; bsm=a/g8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30d: athrow
      // 30e: bipush 0
      // 30f: goto 31d
      // 312: ldc2_w 7009708733784999154
      // 315: lload 1
      // 316: invokedynamic Â (Ljava/lang/Object;JJ)La/Pl; bsm=a/g8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31b: athrow
      // 31c: bipush 1
      // 31d: ldc2_w 7009597066155984377
      // 320: lload 1
      // 321: invokedynamic Â (ZJJ)V bsm=a/g8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 326: areturn
      // try (178 -> 466): 467 a/Pl
      // try (462 -> 473): 473 a/Pl
   }

   public g8 B() {
      float var1 = this.U * this.F;
      float var2 = this.L * this.g;
      float var3 = this.h * this.g;
      float var4 = this.U * this.a;
      float var5 = this.L * this.a;
      float var6 = this.h * this.F;
      float var7 = (var1 - var2) * this.l + (var3 - var4) * this.e + (var5 - var6) * this.B;
      float var8 = 1.0F / var7;
      float var9 = this.g * this.l;
      float var10 = this.g * this.e;
      float var11 = this.F * this.l;
      float var12 = this.F * this.B;
      float var13 = this.a * this.e;
      float var14 = this.a * this.B;
      float var15 = this.B * this.h;
      float var16 = this.B * this.L;
      float var17 = this.e * this.h;
      float var18 = this.e * this.U;
      float var19 = this.l * this.L;
      float var20 = this.l * this.U;
      float var21 = (var15 * this.w - var16 * this.V + var18 * this.V - var17 * this.C + var19 * this.C - var20 * this.w) * var8;
      float var22 = (var6 * this.C - var5 * this.C + var4 * this.w - var3 * this.w + var2 * this.V - var1 * this.V) * var8;
      float var23 = (var9 * this.w - var10 * this.V + var12 * this.V - var11 * this.C + var13 * this.C - var14 * this.w) * var8;
      return this.o(
         (var11 - var13) * var8,
         (var17 - var19) * var8,
         (var5 - var6) * var8,
         0.0F,
         (var14 - var9) * var8,
         (var20 - var15) * var8,
         (var3 - var4) * var8,
         0.0F,
         (var10 - var12) * var8,
         (var16 - var18) * var8,
         (var1 - var2) * var8,
         0.0F,
         var23,
         var21,
         var22,
         1.0F
      );
   }

   public float L(float var1, float var2, float var3) {
      return this.U * var1 + (this.g * var2 + (this.B * var3 + this.C));
   }

   public float d(float var1, float var2, float var3) {
      return this.L * var1 + (this.F * var2 + (this.e * var3 + this.w));
   }

   public float o(float var1, float var2, float var3) {
      return this.h * var1 + (this.a * var2 + (this.l * var3 + this.V));
   }

   public zg k(float var1, float var2, float var3, zg var4) {
      return var4.Y(this.L(var1, var2, var3), this.d(var1, var2, var3), this.o(var1, var2, var3));
   }

   public zg t(zg var1) {
      return this.k(var1.a(), var1.Y(), var1.B(), var1);
   }

   public LI K() {
      return new LI(this.U, this.g, this.B, this.C, this.L, this.F, this.e, this.w, this.h, this.a, this.l, this.V, this.K, this.c, this.q, this.O);
   }

   public float[] O(float[] var1) {
      long var2 = b ^ 122621842010086L;
      var1[0] = this.U;
      var1[1] = this.L;
      var1[2] = this.h;
      var1[3] = this.K;
      var1[4] = this.g;
      var1[5] = this.F;
      var1[a<"o">(22192, 1315001792658379014L ^ var2)] = this.a;
      var1[a<"o">(30533, 3856967671010537724L ^ var2)] = this.c;
      var1[a<"o">(23986, 4366067928815507968L ^ var2)] = this.B;
      var1[a<"o">(4101, 8730207091836442544L ^ var2)] = this.e;
      var1[a<"o">(1614, 3433367093502034426L ^ var2)] = this.l;
      var1[a<"o">(2199, 1606858761897299744L ^ var2)] = this.q;
      var1[a<"o">(3528, 2132689275019119216L ^ var2)] = this.C;
      var1[a<"o">(23023, 5309954434959777375L ^ var2)] = this.w;
      var1[a<"o">(6492, 7082787222835519215L ^ var2)] = this.V;
      var1[a<"o">(6851, 8065848678784720242L ^ var2)] = this.O;
      return var1;
   }

   static {
      d();
      long var0 = b ^ 44357704302729L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[10];
      int var5 = 0;
      String var6 = "Ü\u0080ÛÅ\u008eõ\u0090¶\u0092!q¹\u007fÏÁ*H\u009a\u008c\u0086\u008c%:\r%m\u008b<H\u009bì°\u00905^ó\u008bÓ>ábÂ<ßõ\u001aÔ³\u0085\u0012\u001drF\u001b?¯ÛêÞº`\u0000X+";
      int var7 = "Ü\u0080ÛÅ\u008eõ\u0090¶\u0092!q¹\u007fÏÁ*H\u009a\u008c\u0086\u008c%:\r%m\u008b<H\u009bì°\u00905^ó\u008bÓ>ábÂ<ßõ\u001aÔ³\u0085\u0012\u001drF\u001b?¯ÛêÞº`\u0000X+"
         .length();
      byte var4 = 0;

      label23:
      while (true) {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         long[] var14 = var8;
         var10001 = var5++;
         long var17 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var10 = var17;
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
            long var21 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var4 >= var7) {
                     d = var8;
                     f = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "#´Ý¼T}¨ \u0084\u001dü\u0017`3à ";
                  var7 = "#´Ý¼T}¨ \u0084\u001dü\u0017`3à ".length();
                  var4 = 0;
            }

            byte var16 = var4;
            var4 += 8;
            var9 = var6.substring(var16, var4).getBytes("ISO-8859-1");
            var14 = var8;
            var10001 = var5++;
            var17 = (var9[0] & 255L) << 56
               | (var9[1] & 255L) << 48
               | (var9[2] & 255L) << 40
               | (var9[3] & 255L) << 32
               | (var9[4] & 255L) << 24
               | (var9[5] & 255L) << 16
               | (var9[6] & 255L) << 8
               | var9[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 423;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = f.get(var14);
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
      long var5 = d[var3];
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
         throw new RuntimeException("a/g8", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = f.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/g8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      }

      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 37;
         case 1 -> 2;
         case 2 -> 59;
         case 3 -> 54;
         case 4 -> 0;
         case 5 -> 46;
         case 6 -> 23;
         case 7 -> 47;
         case 8 -> 50;
         case 9 -> 10;
         case 10 -> 31;
         case 11 -> 32;
         case 12 -> 21;
         case 13 -> 11;
         case 14 -> 14;
         case 15 -> 25;
         case 16 -> 29;
         case 17 -> 35;
         case 18 -> 22;
         case 19 -> 15;
         case 20 -> 20;
         case 21 -> 8;
         case 22 -> 51;
         case 23 -> 28;
         case 24 -> 44;
         case 25 -> 3;
         case 26 -> 38;
         case 27 -> 56;
         case 28 -> 4;
         case 29 -> 53;
         case 30 -> 40;
         case 31 -> 13;
         case 32 -> 63;
         case 33 -> 9;
         case 34 -> 19;
         case 35 -> 42;
         case 36 -> 27;
         case 37 -> 48;
         case 38 -> 45;
         case 39 -> 34;
         case 40 -> 24;
         case 41 -> 52;
         case 42 -> 61;
         case 43 -> 43;
         case 44 -> 26;
         case 45 -> 18;
         case 46 -> 17;
         case 47 -> 39;
         case 48 -> 33;
         case 49 -> 41;
         case 50 -> 16;
         case 51 -> 36;
         case 52 -> 49;
         case 53 -> 55;
         case 54 -> 1;
         case 55 -> 5;
         case 56 -> 12;
         case 57 -> 57;
         case 58 -> 7;
         case 59 -> 60;
         case 60 -> 62;
         case 61 -> 58;
         case 62 -> 6;
         default -> 30;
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

      k[var4] = new String(var13);
      return var4;
   }

   private static void d() {
      j[0] = "\nD6+";
      j[1] = "OO";
      j[2] = "7\u0019!\u0006";
      j[3] = boolean.class;
      k[3] = "java/lang/Boolean";
      j[4] = void.class;
      k[4] = "java/lang/Void";
      j[5] = "Q]E'";
      j[6] = "\u001c\u0010Rm";
      j[7] = "\\y";
      j[8] = "%\u001b<KXO.\u0014-\u00049A%\u001f)^";
      j[9] = "`iU<'Gi#Wa\u0016\u007fY!Z-lQbi\u0004)o6";
      j[10] = "Q\u0007fq\u0019\u0019J\u001dd\tl(\u0007G'6MPX\u0019&7(";
      j[11] = "VC\ng-(MY\b\u001fY\u0019\u0000\u0003K ya_]J!\u001c\"\u0004X\u0014aqr[\u0006\u0014\u001f";
      j[12] = "~jrB~Bw p\u001fOKG\"}S5T|j#W63|!{J1^,~%JO";
      j[13] = "X\b<\u0015`\u0004_\u0010p\u0015\u001b\u001fcQh\u0014}\u0017Y\\=\u0002xv_\u0004}\u000ezLRQk\u000b\u001b";
      j[14] = "c!_v\u0019\u001djk]+(\fZiPgR\u000ba!\u000ecQl";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4], false, g8.class.getClassLoader());
            j[var4] = var5;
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            j[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  j[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(610716922038978L, 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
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
            j[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(610716922038978L, 0L);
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
                  j[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(610716922038978L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 199 && var8 != 'o' && var8 != 'a' && var8 != 238) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)j[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 214) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 194) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)j[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 199) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'o') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'a') {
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
         throw new RuntimeException("a/g8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
