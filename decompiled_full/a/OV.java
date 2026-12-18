package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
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

public class OV implements PD {
   private static final int s;
   private static final int h;
   private static final int a;
   private static final int X;
   private static final int q;
   private static final int e;
   private final JX I;
   private CJ2[] V;
   private int[] E;
   private boolean[] n;
   private float[] H;
   private int U;
   private long M;
   private static int G;
   private static final long b = odd.SX(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map f = new HashMap(13);
   private static final Object[] g = new Object[35];
   private static final String[] i = new String[35];

   public OV() {
      long var1 = b ^ 105173081722861L;
      super();
      this.I = new JX(this);
      this.V = new CJ2[a<"j">(22815, 2257220846988060760L ^ var1)];
      this.E = new int[a<"j">(22815, 2257220846988060760L ^ var1)];
      this.n = new boolean[a<"j">(22815, 2257220846988060760L ^ var1)];
      this.H = new float[a<"j">(15719, 3528908966746885157L ^ var1)];
   }

   @Override
   public int t() {
      return this.U;
   }

   @Override
   public CJ2 B(int var1) {
      return this.V[Objects.checkIndex(var1, this.U)];
   }

   public OB K(int var1) {
      long var2 = b ^ 50901308000947L;
      return b<"c">(b<"c">(this, var1, -7200897135909205404L, var2), -7201128045452941447L, var2);
   }

   @Override
   public int y(int var1) {
      return this.E[Objects.checkIndex(var1, this.U)];
   }

   public boolean c(int var1) {
      return this.n[Objects.checkIndex(var1, this.U)];
   }

   public float z(int var1) {
      long var2 = b ^ 60078794712775L;
      long var4 = (var2 ^ 787256376886L) >>> 8;
      int var6 = (int)((var2 ^ 787256376886L) << 56 >>> 56);
      byte var10003 = (byte)var6;
      Object[] var10006 = new Object[]{null, null, null, 0};
      var10006[2] = Integer.valueOf(var10003);
      var10006[1] = var1;
      var10006[0] = var4;
      return b<"c">(this, var10006, -1123757163545843317L, var2);
   }

   public float D(int var1) {
      long var2 = b ^ 114570218744236L;
      long var4 = (var2 ^ 103491903549789L) >>> 8;
      int var6 = (int)((var2 ^ 103491903549789L) << 56 >>> 56);
      byte var10003 = (byte)var6;
      Object[] var10006 = new Object[]{null, null, null, 1};
      var10006[2] = Integer.valueOf(var10003);
      var10006[1] = var1;
      var10006[0] = var4;
      return b<"c">(this, var10006, -68466283732293920L, var2);
   }

   public float L(int var1) {
      long var2 = b ^ 54617329163495L;
      long var4 = (var2 ^ 8521040364566L) >>> 8;
      int var6 = (int)((var2 ^ 8521040364566L) << 56 >>> 56);
      byte var10003 = (byte)var6;
      Object[] var10006 = new Object[]{null, null, null, 2};
      var10006[2] = Integer.valueOf(var10003);
      var10006[1] = var1;
      var10006[0] = var4;
      return b<"c">(this, var10006, -8482640017007848533L, var2);
   }

   public float S(int var1) {
      long var2 = b ^ 45293989926966L;
      long var4 = (var2 ^ 34233963462855L) >>> 8;
      int var6 = (int)((var2 ^ 34233963462855L) << 56 >>> 56);
      byte var10003 = (byte)var6;
      Object[] var10006 = new Object[]{null, null, null, 3};
      var10006[2] = Integer.valueOf(var10003);
      var10006[1] = var1;
      var10006[0] = var4;
      return b<"c">(this, var10006, 5662857916895795066L, var2);
   }

   @Override
   public long r() {
      return this.M;
   }

   void i(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      Arrays.fill(this.V, 0, this.U, null);
      this.U = a<"j">(9078, 7909163349307440454L ^ var2);
      this.M++;
   }

   void g(Object[] var1) {
      long var3 = (Long)var1[1];
      var3 = b ^ var3;
      long var5 = var3 ^ 135862763176101L;
      OB var10001 = b<"c">((cJ)var1[0], 1275701656246169806L, var3);
      Object[] var10005 = new Object[]{null, null, -1};
      var10005[1] = var5;
      var10005[0] = var10001;
      b<"c">(this, var10005, 1276574045470067755L, var3);
   }

   private void S(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 4
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast a/OB
      // 012: astore 5
      // 014: dup
      // 015: bipush 1
      // 016: aaload
      // 017: checkcast java/lang/Long
      // 01a: invokevirtual java/lang/Long.longValue ()J
      // 01d: lstore 2
      // 01e: pop
      // 01f: getstatic a/OV.b J
      // 022: lload 2
      // 023: lxor
      // 024: lstore 2
      // 025: lload 2
      // 026: dup2
      // 027: ldc2_w 67456160183212
      // 02a: lxor
      // 02b: lstore 6
      // 02d: dup2
      // 02e: ldc2_w 62888765707942
      // 031: lxor
      // 032: lstore 8
      // 034: pop2
      // 035: ldc2_w -8668075596078423021
      // 038: lload 2
      // 039: invokedynamic î (JJ)I bsm=a/OV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: iload 4
      // 040: istore 11
      // 042: istore 10
      // 044: aload 5
      // 046: ldc2_w -8667237284827366126
      // 049: lload 2
      // 04a: invokedynamic c (Ljava/lang/Object;JJ)La/CJ2; bsm=a/OV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: astore 12
      // 051: iload 10
      // 053: ifne 0e1
      // 056: aload 12
      // 058: ldc2_w -8667309281581817436
      // 05b: lload 2
      // 05c: invokedynamic c (Ljava/lang/Object;JJ)Z bsm=a/OV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: ifeq 0a6
      // 064: goto 071
      // 067: ldc2_w -8667931752367135861
      // 06a: lload 2
      // 06b: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/OV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: athrow
      // 071: aload 0
      // 072: aload 12
      // 074: iload 4
      // 076: bipush 0
      // 077: lload 6
      // 079: bipush 4
      // 07a: anewarray 4
      // 07d: dup_x2
      // 07e: dup_x2
      // 07f: pop
      // 080: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 083: bipush 3
      // 084: swap
      // 085: aastore
      // 086: dup_x1
      // 087: swap
      // 088: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 08b: bipush 2
      // 08c: swap
      // 08d: aastore
      // 08e: dup_x1
      // 08f: swap
      // 090: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 093: bipush 1
      // 094: swap
      // 095: aastore
      // 096: dup_x1
      // 097: swap
      // 098: bipush 0
      // 099: swap
      // 09a: aastore
      // 09b: ldc2_w -8666321730618039253
      // 09e: lload 2
      // 09f: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/OV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: istore 11
      // 0a6: aload 0
      // 0a7: getfield a/OV.I La/JX;
      // 0aa: iload 11
      // 0ac: ldc2_w -8668205503481223754
      // 0af: lload 2
      // 0b0: invokedynamic A (Ljava/lang/Object;IJJ)V bsm=a/OV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: aload 0
      // 0b6: getfield a/OV.I La/JX;
      // 0b9: aload 5
      // 0bb: ldc2_w -8668130675600859826
      // 0be: lload 2
      // 0bf: invokedynamic A (Ljava/lang/Object;La/OB;JJ)V bsm=a/OV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: aload 5
      // 0c6: aload 0
      // 0c7: getfield a/OV.I La/JX;
      // 0ca: ldc2_w -8667594536336155175
      // 0cd: lload 2
      // 0ce: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/OV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: aload 0
      // 0d4: getfield a/OV.I La/JX;
      // 0d7: aconst_null
      // 0d8: ldc2_w -8668130675600859826
      // 0db: lload 2
      // 0dc: invokedynamic A (Ljava/lang/Object;La/OB;JJ)V bsm=a/OV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: bipush 0
      // 0e2: istore 13
      // 0e4: iload 13
      // 0e6: aload 5
      // 0e8: ldc2_w -8667848138929695440
      // 0eb: lload 2
      // 0ec: invokedynamic c (Ljava/lang/Object;JJ)I bsm=a/OV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: if_icmpge 14f
      // 0f4: aload 0
      // 0f5: aload 5
      // 0f7: iload 10
      // 0f9: lload 2
      // 0fa: lconst_1
      // 0fb: lcmp
      // 0fc: iflt 167
      // 0ff: ifne 165
      // 102: iload 13
      // 104: ldc2_w -8667618448627561854
      // 107: lload 2
      // 108: invokedynamic c (Ljava/lang/Object;IJJ)La/OB; bsm=a/OV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: lload 8
      // 10f: iload 11
      // 111: bipush 3
      // 112: anewarray 4
      // 115: dup_x1
      // 116: swap
      // 117: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 11a: bipush 2
      // 11b: swap
      // 11c: aastore
      // 11d: dup_x2
      // 11e: dup_x2
      // 11f: pop
      // 120: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 123: bipush 1
      // 124: swap
      // 125: aastore
      // 126: dup_x1
      // 127: swap
      // 128: bipush 0
      // 129: swap
      // 12a: aastore
      // 12b: ldc2_w -8668285826019583448
      // 12e: lload 2
      // 12f: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/OV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: iload 10
      // 136: iinc 13 1
      // 139: ifeq 0e4
      // 13c: lload 2
      // 13d: lconst_1
      // 13e: lcmp
      // 13f: ifle 0f4
      // 142: goto 14f
      // 145: ldc2_w -8667931752367135861
      // 148: lload 2
      // 149: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/OV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: athrow
      // 14f: bipush 0
      // 150: istore 13
      // 152: iload 13
      // 154: aload 5
      // 156: ldc2_w -8667983271158987583
      // 159: lload 2
      // 15a: invokedynamic c (Ljava/lang/Object;JJ)I bsm=a/OV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: if_icmpge 19f
      // 162: aload 0
      // 163: aload 5
      // 165: iload 13
      // 167: ldc2_w -8666209591176956657
      // 16a: lload 2
      // 16b: invokedynamic c (Ljava/lang/Object;IJJ)La/IA; bsm=a/OV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: lload 8
      // 172: iload 11
      // 174: bipush 3
      // 175: anewarray 4
      // 178: dup_x1
      // 179: swap
      // 17a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 17d: bipush 2
      // 17e: swap
      // 17f: aastore
      // 180: dup_x2
      // 181: dup_x2
      // 182: pop
      // 183: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 186: bipush 1
      // 187: swap
      // 188: aastore
      // 189: dup_x1
      // 18a: swap
      // 18b: bipush 0
      // 18c: swap
      // 18d: aastore
      // 18e: ldc2_w -8668285826019583448
      // 191: lload 2
      // 192: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/OV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: iload 10
      // 199: iinc 13 1
      // 19c: ifeq 152
      // 19f: lconst_0
      // 1a0: lload 2
      // 1a1: lcmp
      // 1a2: ifge 197
      // 1a5: return
      // try (44 -> 51): 52 java/lang/IllegalArgumentException
      // try (123 -> 163): 168 java/lang/IllegalArgumentException
   }

   private int t(Object[] var1) {
      CJ2 var6 = (CJ2)var1[0];
      int var3 = (Integer)var1[1];
      long var4 = (Long)var1[3];
      boolean var2 = (Boolean)var1[2];
      var4 = b ^ var4;
      int var7 = b<"î">(-2108024099631660775L, var4);

      label20: {
         try {
            if (var7 != 0) {
               return this.U++;
            }

            if (this.U != this.V.length) {
               break label20;
            }
         } catch (IllegalArgumentException var9) {
            throw b<"î">(var9, -2107872001070823807L, var4);
         }

         int var8 = Math.multiplyExact(this.U, 2);
         this.V = Arrays.copyOf(this.V, var8);
         this.E = Arrays.copyOf(this.E, var8);
         this.n = Arrays.copyOf(this.n, var8);
         this.H = Arrays.copyOf(this.H, Math.multiplyExact(var8, 4));
      }

      this.V[this.U] = var6;
      this.E[this.U] = var3;
      this.n[this.U] = var2;
      return this.U++;
   }

   private float q(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 3
      // 03: aaload
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 6
      // 0c: dup
      // 0d: bipush 2
      // 0e: aaload
      // 0f: checkcast java/lang/Integer
      // 12: invokevirtual java/lang/Integer.intValue ()I
      // 15: istore 5
      // 17: dup
      // 18: bipush 1
      // 19: aaload
      // 1a: checkcast java/lang/Integer
      // 1d: invokevirtual java/lang/Integer.intValue ()I
      // 20: istore 2
      // 21: dup
      // 22: bipush 0
      // 23: aaload
      // 24: checkcast java/lang/Long
      // 27: invokevirtual java/lang/Long.longValue ()J
      // 2a: lstore 3
      // 2b: pop
      // 2c: lload 3
      // 2d: bipush 8
      // 2f: lshl
      // 30: iload 5
      // 32: i2l
      // 33: bipush 56
      // 35: lshl
      // 36: bipush 56
      // 38: lushr
      // 39: lor
      // 3a: getstatic a/OV.b J
      // 3d: lxor
      // 3e: lstore 7
      // 40: ldc2_w 6410493674087824209
      // 43: lload 7
      // 45: invokedynamic î (JJ)I bsm=a/OV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: istore 9
      // 4c: aload 0
      // 4d: iload 9
      // 4f: ifne 85
      // 52: iload 2
      // 53: ldc2_w 6409929811202615832
      // 56: lload 7
      // 58: invokedynamic c (Ljava/lang/Object;IJJ)Z bsm=a/OV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: ifne 84
      // 60: goto 6e
      // 63: ldc2_w 6410655116654034121
      // 66: lload 7
      // 68: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/OV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: new java/lang/IllegalArgumentException
      // 71: dup
      // 72: iload 2
      // 73: pop
      // 74: aconst_null
      // 75: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 78: athrow
      // 79: ldc2_w 6410655116654034121
      // 7c: lload 7
      // 7e: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/OV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: athrow
      // 84: aload 0
      // 85: getfield a/OV.H [F
      // 88: iload 2
      // 89: bipush 4
      // 8a: imul
      // 8b: iload 6
      // 8d: iadd
      // 8e: faload
      // 8f: freturn
      // try (43 -> 51): 52 java/lang/IllegalArgumentException
      // try (46 -> 63): 63 java/lang/IllegalArgumentException
   }

   public static void X(int var0) {
      G = var0;
   }

   public static int e() {
      return G;
   }

   public static int k() {
      int var0 = e();
      return var0 == 0 ? 48 : 0;
   }

   static {
      long var11 = b ^ 39222864953073L;
      a();
      b<"î">(0, -1702478029130380078L, var11);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[9];
      int var3 = 0;
      String var4 = "8\u0007g\u001aò\u0099ÿÎ\u0018\u0091;syíÛ\u0007\u0090ÏËZ\u009et$GÀË\u0091\u0089Äúk\u00ad\u009e'¾p\u0011CË\u0007\u0085×\u0011-f\u0096óBHo\u0013\u00866\u008d\u008f\u0004";
      int var5 = "8\u0007g\u001aò\u0099ÿÎ\u0018\u0091;syíÛ\u0007\u0090ÏËZ\u009et$GÀË\u0091\u0089Äúk\u00ad\u009e'¾p\u0011CË\u0007\u0085×\u0011-f\u0096óBHo\u0013\u00866\u008d\u008f\u0004"
         .length();
      byte var2 = 0;

      label23:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var14 = var6;
         var10001 = var3++;
         long var17 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var8 = var17;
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
            long var21 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var2 >= var5) {
                     c = var6;
                     d = new ConcurrentHashMap();
                     h = a<"j">(19024, var11 ^ 8187590820596468228L);
                     a = a<"j">(15001, var11 ^ 4579674322631801539L);
                     q = a<"j">(9630, var11 ^ 4901509067247035846L);
                     X = a<"j">(3563, var11 ^ 7938615737348361655L);
                     e = a<"j">(6616, var11 ^ 4257780658908010885L);
                     s = a<"j">(21238, var11 ^ 7483530373536404137L);
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "^vÃïåXZ(9&r\u0084W\"\u0090\u0080";
                  var5 = "^vÃïåXZ(9&r\u0084W\"\u0090\u0080".length();
                  var2 = 0;
            }

            byte var16 = var2;
            var2 += 8;
            var7 = var4.substring(var16, var2).getBytes("ISO-8859-1");
            var14 = var6;
            var10001 = var3++;
            var17 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 26635;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = d.get(var14);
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
      long var5 = c[var3];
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
      Object[] var9 = (Object[])f.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            f.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/OV", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = d.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/OV" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      }

      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 44;
         case 1 -> 53;
         case 2 -> 43;
         case 3 -> 38;
         case 4 -> 4;
         case 5 -> 27;
         case 6 -> 19;
         case 7 -> 26;
         case 8 -> 47;
         case 9 -> 30;
         case 10 -> 28;
         case 11 -> 25;
         case 12 -> 41;
         case 13 -> 8;
         case 14 -> 24;
         case 15 -> 33;
         case 16 -> 58;
         case 17 -> 23;
         case 18 -> 39;
         case 19 -> 59;
         case 20 -> 15;
         case 21 -> 34;
         case 22 -> 49;
         case 23 -> 48;
         case 24 -> 40;
         case 25 -> 17;
         case 26 -> 63;
         case 27 -> 20;
         case 28 -> 3;
         case 29 -> 6;
         case 30 -> 2;
         case 31 -> 5;
         case 32 -> 56;
         case 33 -> 50;
         case 34 -> 42;
         case 35 -> 55;
         case 36 -> 61;
         case 37 -> 16;
         case 38 -> 54;
         case 39 -> 1;
         case 40 -> 29;
         case 41 -> 57;
         case 42 -> 13;
         case 43 -> 52;
         case 44 -> 0;
         case 45 -> 51;
         case 46 -> 10;
         case 47 -> 37;
         case 48 -> 62;
         case 49 -> 18;
         case 50 -> 45;
         case 51 -> 46;
         case 52 -> 36;
         case 53 -> 32;
         case 54 -> 22;
         case 55 -> 60;
         case 56 -> 7;
         case 57 -> 9;
         case 58 -> 14;
         case 59 -> 35;
         case 60 -> 31;
         case 61 -> 11;
         case 62 -> 12;
         default -> 21;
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

      i[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      g[0] = "2%\u001b|";
      g[1] = "V\u0007q\t";
      g[2] = "/\u0003\u001dh";
      g[3] = "gN)tR\u0005\u0012n\"{CJs`)pG\u0010\u0007";
      g[4] = void.class;
      i[4] = "java/lang/Void";
      g[5] = int.class;
      i[5] = "java/lang/Integer";
      g[6] = "\f\u0015h[f";
      g[7] = "4;-I\u001d\u000eA\u001b&F\fA \u0015-M\b\u001bT";
      g[8] = float.class;
      i[8] = "java/lang/Float";
      g[9] = boolean.class;
      i[9] = "java/lang/Boolean";
      g[10] = ".y#)_>%v2f8>(}2)\u001d\u00136\u007f %\u0014<0]-+\u0014\"0q:&";
      g[11] = ".WVJ";
      g[12] = "L\u00040;";
      g[13] = "[w\n&";
      g[14] = "qvzZc5\u0004VqUrzeXz^v \u0011";
      g[15] = "ef?Hp\u001fni.\u0007\u0011\u0011eb*]";
      g[16] = "[\u007fNkA\t\u0001/\n\u0007ZmC{S:G\\\u00012F\u0007";
      g[17] = "+ :wr\u001ay3)/\u0015 \u0012d|hy\u001ath9ipj.6/zi\u0016r2/|\u0015";
      g[18] = "3\rR0\u000b(qDG\r\u0004\u0019q[Zd\u0011e-_Zbm";
      g[19] = "v\u001cbqX\u0003*\u0018bw$\u0004JLlfE\u001a;\u001bp}\u001a\u007f";
      g[20] = "yZ\u0014r\u001f1;\u0013\u0001O:\u0000;^\b#\tf7\u001b\t*y~?\u0005N)H<v\u0010s";
      g[21] = "ul}\u0015:0)h}\u0013F\u0015I|*\u001b{*x>c\u000eF";
      g[22] = "\u0016 \u0018PGTD3\u000b\b O/d^OLTIh\u001bNE$\u00119\u001cUEUF%\u0007\n ";
      g[23] = ",5\u001eMpmn|\u000bpy\\mh\u001b\u0013ul-i\u0013O\u0016gld\u0000\u0001jfo7Fp";
      g[24] = "\u00020=3MjP#.k*s;ww>\u0015{[p#nI\u001a\u0004x.hKz\u0003,~4*";
      g[25] = "\u000b\u0000UkoTII@VReI\u0004I:y\u0003EAH3\t";
      g[26] = "\u001aSZd\u0019UH@I<~\\#BLc\u0013C\u0018\u0011\u0011~\u0012%\u001eTC~D^SJ\u0018<~";
      g[27] = "\u001fT\n\u007f\t|]\u001d\u001fB\u001fM]P\u0016.\u001f+Q\u0015\u0017'o";
      g[28] = ")Az]i#{\u0011=\u0018\u0007?\u0019\u001c{]k(\u007f\u0010>\\b";
      g[29] = "8\u0016*\u0005Ctj\u00059]$_\u0001\u0007<\u0002Ib:Ta\u001fH\u0004:P9\u0018Ux;Sj^$";
      g[30] = "w\u0005\u0000fe\u001b%\u0016\u0013>\u0002\u0006NAFyn\u001b(M\u0003xgk";
      g[31] = ">\u001a!h\u0011LlJf-\u007fS\u000e\u0005$tBQ?Gma";
      g[32] = " ;cG\"\u001abrvz6+b?\u007f\u00164Mnz~\u001fD\u001a7sn\u0010!\u0017$3bz";
      g[33] = "<JuIJ\u000enYf\u0011-\u0002\u0005[cN@\u0018>\b>SA~9\u000etA]\u00185KuH-";
      g[34] = "uAD=}6'RWe\u001a\u0016L\u0005\u0002\"v6*\tG#\u007fFw\u0007W k:v\u0004\u0004f\u001a";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, OV.class.getClassLoader());
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            g[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  g[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(1113604129371390L, 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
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
            g[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1113604129371390L, 0L);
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
                  g[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(1113604129371390L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'F' && var8 != 'A' && var8 != 254 && var8 != 'Y') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'c') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 238) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'F') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'A') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 254) {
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
         throw new RuntimeException("a/OV" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
