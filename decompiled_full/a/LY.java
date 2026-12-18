package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Arrays;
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

public class LY {
   private final yo m;
   private final byte[] S;
   private final ByteBuffer j;
   private static final long a = odd.wt(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[57];
   private static final String[] f = new String[57];

   LY(yo var1, long var2) {
      var2 = a ^ var2;
      super();
      this.m = var1;
      this.S = new byte[b<"E">(var1, -3248016971837095379L, var2)];
      this.j = ByteBuffer.wrap(this.S).order(ByteOrder.nativeOrder());
   }

   public LY x(String var1, float var2) {
      long var3 = a ^ 32468469129825L;
      long var5 = var3 ^ 17150178487240L;
      long var7 = var3 ^ 100842507550552L;
      Object[] var10006 = new Object[]{null, null, null, 1};
      var10006[2] = 0;
      var10006[1] = var1;
      var10006[0] = var5;
      LO var9 = b<"E">(this, var10006, -1178254904150594805L, var3);
      Object[] var10007 = new Object[]{null, null, null, null, var2};
      var10007[3] = 0;
      var10007[2] = var7;
      var10007[1] = 0;
      var10007[0] = var9;
      b<"E">(this, var10007, -1178883333855270263L, var3);
      return this;
   }

   public LY G(String var1, float var2, float var3) {
      long var4 = a ^ 3132869456537L;
      long var6 = var4 ^ 18450580273968L;
      long var8 = var4 ^ 75771608870816L;
      Object[] var10006 = new Object[]{null, null, null, 2};
      var10006[2] = 0;
      var10006[1] = var1;
      var10006[0] = var6;
      LO var10 = b<"E">(this, var10006, 9177738140553477107L, var4);
      Object[] var10007 = new Object[]{null, null, null, null, var2};
      var10007[3] = 0;
      var10007[2] = var8;
      var10007[1] = 0;
      var10007[0] = var10;
      b<"E">(this, var10007, 9177171126800759409L, var4);
      var10007 = new Object[]{null, null, null, null, var3};
      var10007[3] = 1;
      var10007[2] = var8;
      var10007[1] = 0;
      var10007[0] = var10;
      b<"E">(this, var10007, 9177171126800759409L, var4);
      return this;
   }

   public LY T(String var1, float var2, float var3, float var4) {
      long var5 = a ^ 68635396586017L;
      long var7 = var5 ^ 48871857517448L;
      long var9 = var5 ^ 132340595042072L;
      Object[] var10006 = new Object[]{null, null, null, 3};
      var10006[2] = 0;
      var10006[1] = var1;
      var10006[0] = var7;
      LO var11 = b<"E">(this, var10006, -583818119114198197L, var5);
      Object[] var10007 = new Object[]{null, null, null, null, var2};
      var10007[3] = 0;
      var10007[2] = var9;
      var10007[1] = 0;
      var10007[0] = var11;
      b<"E">(this, var10007, -584377023991729463L, var5);
      var10007 = new Object[]{null, null, null, null, var3};
      var10007[3] = 1;
      var10007[2] = var9;
      var10007[1] = 0;
      var10007[0] = var11;
      b<"E">(this, var10007, -584377023991729463L, var5);
      var10007 = new Object[]{null, null, null, null, var4};
      var10007[3] = 2;
      var10007[2] = var9;
      var10007[1] = 0;
      var10007[0] = var11;
      b<"E">(this, var10007, -584377023991729463L, var5);
      return this;
   }

   public LY V(String var1, float var2, float var3, float var4, float var5) {
      long var6 = a ^ 25668199166335L;
      long var8 = var6 ^ 5802068736214L;
      long var10 = var6 ^ 89510501297222L;
      Object[] var10006 = new Object[]{null, null, null, 4};
      var10006[2] = 0;
      var10006[1] = var1;
      var10006[0] = var8;
      LO var12 = b<"E">(this, var10006, -235324386103986155L, var6);
      Object[] var10007 = new Object[]{null, null, null, null, var2};
      var10007[3] = 0;
      var10007[2] = var10;
      var10007[1] = 0;
      var10007[0] = var12;
      b<"E">(this, var10007, -234810580536870505L, var6);
      var10007 = new Object[]{null, null, null, null, var3};
      var10007[3] = 1;
      var10007[2] = var10;
      var10007[1] = 0;
      var10007[0] = var12;
      b<"E">(this, var10007, -234810580536870505L, var6);
      var10007 = new Object[]{null, null, null, null, var4};
      var10007[3] = 2;
      var10007[2] = var10;
      var10007[1] = 0;
      var10007[0] = var12;
      b<"E">(this, var10007, -234810580536870505L, var6);
      var10007 = new Object[]{null, null, null, null, var5};
      var10007[3] = 3;
      var10007[2] = var10;
      var10007[1] = 0;
      var10007[0] = var12;
      b<"E">(this, var10007, -234810580536870505L, var6);
      return this;
   }

   public LY Q(String param1, CNk param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/LY.a J
      // 003: ldc2_w 126811757341708
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 106975159756197
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 58708847063349
      // 014: lxor
      // 015: lstore 7
      // 017: pop2
      // 018: aload 0
      // 019: lload 5
      // 01b: aload 1
      // 01c: bipush 0
      // 01d: sipush 3432
      // 020: ldc2_w 563943232733465900
      // 023: lload 3
      // 024: lxor
      // 025: invokedynamic l (IJ)I bsm=a/LY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: bipush 4
      // 02b: anewarray 4
      // 02e: dup_x1
      // 02f: swap
      // 030: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 033: bipush 3
      // 034: swap
      // 035: aastore
      // 036: dup_x1
      // 037: swap
      // 038: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 03b: bipush 2
      // 03c: swap
      // 03d: aastore
      // 03e: dup_x1
      // 03f: swap
      // 040: bipush 1
      // 041: swap
      // 042: aastore
      // 043: dup_x2
      // 044: dup_x2
      // 045: pop
      // 046: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 049: bipush 0
      // 04a: swap
      // 04b: aastore
      // 04c: ldc2_w -6789016208985053850
      // 04f: lload 3
      // 050: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)La/LO; bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: astore 10
      // 057: aload 0
      // 058: aload 10
      // 05a: bipush 0
      // 05b: lload 7
      // 05d: bipush 0
      // 05e: aload 2
      // 05f: ldc2_w -6790066140359342790
      // 062: lload 3
      // 063: invokedynamic E (Ljava/lang/Object;JJ)D bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: d2f
      // 069: bipush 5
      // 06a: anewarray 4
      // 06d: dup_x1
      // 06e: swap
      // 06f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 072: bipush 4
      // 073: swap
      // 074: aastore
      // 075: dup_x1
      // 076: swap
      // 077: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 07a: bipush 3
      // 07b: swap
      // 07c: aastore
      // 07d: dup_x2
      // 07e: dup_x2
      // 07f: pop
      // 080: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 083: bipush 2
      // 084: swap
      // 085: aastore
      // 086: dup_x1
      // 087: swap
      // 088: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 08b: bipush 1
      // 08c: swap
      // 08d: aastore
      // 08e: dup_x1
      // 08f: swap
      // 090: bipush 0
      // 091: swap
      // 092: aastore
      // 093: ldc2_w -6787297335916108572
      // 096: lload 3
      // 097: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: aload 0
      // 09d: aload 10
      // 09f: bipush 0
      // 0a0: lload 7
      // 0a2: bipush 1
      // 0a3: aload 2
      // 0a4: ldc2_w -6788828337313496728
      // 0a7: lload 3
      // 0a8: invokedynamic E (Ljava/lang/Object;JJ)D bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: d2f
      // 0ae: bipush 5
      // 0af: anewarray 4
      // 0b2: dup_x1
      // 0b3: swap
      // 0b4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0b7: bipush 4
      // 0b8: swap
      // 0b9: aastore
      // 0ba: dup_x1
      // 0bb: swap
      // 0bc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0bf: bipush 3
      // 0c0: swap
      // 0c1: aastore
      // 0c2: dup_x2
      // 0c3: dup_x2
      // 0c4: pop
      // 0c5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c8: bipush 2
      // 0c9: swap
      // 0ca: aastore
      // 0cb: dup_x1
      // 0cc: swap
      // 0cd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d0: bipush 1
      // 0d1: swap
      // 0d2: aastore
      // 0d3: dup_x1
      // 0d4: swap
      // 0d5: bipush 0
      // 0d6: swap
      // 0d7: aastore
      // 0d8: ldc2_w -6787297335916108572
      // 0db: lload 3
      // 0dc: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: aload 0
      // 0e2: aload 10
      // 0e4: bipush 0
      // 0e5: lload 7
      // 0e7: bipush 2
      // 0e8: fconst_0
      // 0e9: bipush 5
      // 0ea: anewarray 4
      // 0ed: dup_x1
      // 0ee: swap
      // 0ef: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0f2: bipush 4
      // 0f3: swap
      // 0f4: aastore
      // 0f5: dup_x1
      // 0f6: swap
      // 0f7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0fa: bipush 3
      // 0fb: swap
      // 0fc: aastore
      // 0fd: dup_x2
      // 0fe: dup_x2
      // 0ff: pop
      // 100: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 103: bipush 2
      // 104: swap
      // 105: aastore
      // 106: dup_x1
      // 107: swap
      // 108: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 10b: bipush 1
      // 10c: swap
      // 10d: aastore
      // 10e: dup_x1
      // 10f: swap
      // 110: bipush 0
      // 111: swap
      // 112: aastore
      // 113: ldc2_w -6787297335916108572
      // 116: lload 3
      // 117: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: aload 0
      // 11d: aload 10
      // 11f: bipush 0
      // 120: lload 7
      // 122: bipush 3
      // 123: aload 2
      // 124: ldc2_w -6787355067042704587
      // 127: lload 3
      // 128: invokedynamic E (Ljava/lang/Object;JJ)D bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: d2f
      // 12e: bipush 5
      // 12f: anewarray 4
      // 132: dup_x1
      // 133: swap
      // 134: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 137: bipush 4
      // 138: swap
      // 139: aastore
      // 13a: dup_x1
      // 13b: swap
      // 13c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 13f: bipush 3
      // 140: swap
      // 141: aastore
      // 142: dup_x2
      // 143: dup_x2
      // 144: pop
      // 145: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 148: bipush 2
      // 149: swap
      // 14a: aastore
      // 14b: dup_x1
      // 14c: swap
      // 14d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 150: bipush 1
      // 151: swap
      // 152: aastore
      // 153: dup_x1
      // 154: swap
      // 155: bipush 0
      // 156: swap
      // 157: aastore
      // 158: ldc2_w -6787297335916108572
      // 15b: lload 3
      // 15c: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: aload 0
      // 162: aload 10
      // 164: bipush 0
      // 165: lload 7
      // 167: bipush 4
      // 168: aload 2
      // 169: ldc2_w -6788640691381090260
      // 16c: lload 3
      // 16d: invokedynamic E (Ljava/lang/Object;JJ)D bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: d2f
      // 173: bipush 5
      // 174: anewarray 4
      // 177: dup_x1
      // 178: swap
      // 179: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 17c: bipush 4
      // 17d: swap
      // 17e: aastore
      // 17f: dup_x1
      // 180: swap
      // 181: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 184: bipush 3
      // 185: swap
      // 186: aastore
      // 187: dup_x2
      // 188: dup_x2
      // 189: pop
      // 18a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 18d: bipush 2
      // 18e: swap
      // 18f: aastore
      // 190: dup_x1
      // 191: swap
      // 192: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 195: bipush 1
      // 196: swap
      // 197: aastore
      // 198: dup_x1
      // 199: swap
      // 19a: bipush 0
      // 19b: swap
      // 19c: aastore
      // 19d: ldc2_w -6787297335916108572
      // 1a0: lload 3
      // 1a1: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: ldc2_w -6789107177885844648
      // 1a9: lload 3
      // 1aa: invokedynamic h (JJ)[I bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: aload 0
      // 1b0: aload 10
      // 1b2: bipush 0
      // 1b3: lload 7
      // 1b5: bipush 5
      // 1b6: fconst_0
      // 1b7: bipush 5
      // 1b8: anewarray 4
      // 1bb: dup_x1
      // 1bc: swap
      // 1bd: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1c0: bipush 4
      // 1c1: swap
      // 1c2: aastore
      // 1c3: dup_x1
      // 1c4: swap
      // 1c5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1c8: bipush 3
      // 1c9: swap
      // 1ca: aastore
      // 1cb: dup_x2
      // 1cc: dup_x2
      // 1cd: pop
      // 1ce: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d1: bipush 2
      // 1d2: swap
      // 1d3: aastore
      // 1d4: dup_x1
      // 1d5: swap
      // 1d6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1d9: bipush 1
      // 1da: swap
      // 1db: aastore
      // 1dc: dup_x1
      // 1dd: swap
      // 1de: bipush 0
      // 1df: swap
      // 1e0: aastore
      // 1e1: ldc2_w -6787297335916108572
      // 1e4: lload 3
      // 1e5: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ea: astore 9
      // 1ec: aload 0
      // 1ed: aload 10
      // 1ef: bipush 0
      // 1f0: lload 7
      // 1f2: sipush 24636
      // 1f5: ldc2_w 5238729439064301695
      // 1f8: lload 3
      // 1f9: lxor
      // 1fa: invokedynamic l (IJ)I bsm=a/LY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ff: aload 2
      // 200: ldc2_w -6788823560525284774
      // 203: lload 3
      // 204: invokedynamic E (Ljava/lang/Object;JJ)D bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: d2f
      // 20a: bipush 5
      // 20b: anewarray 4
      // 20e: dup_x1
      // 20f: swap
      // 210: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 213: bipush 4
      // 214: swap
      // 215: aastore
      // 216: dup_x1
      // 217: swap
      // 218: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 21b: bipush 3
      // 21c: swap
      // 21d: aastore
      // 21e: dup_x2
      // 21f: dup_x2
      // 220: pop
      // 221: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 224: bipush 2
      // 225: swap
      // 226: aastore
      // 227: dup_x1
      // 228: swap
      // 229: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 22c: bipush 1
      // 22d: swap
      // 22e: aastore
      // 22f: dup_x1
      // 230: swap
      // 231: bipush 0
      // 232: swap
      // 233: aastore
      // 234: ldc2_w -6787297335916108572
      // 237: lload 3
      // 238: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23d: aload 0
      // 23e: aload 10
      // 240: bipush 0
      // 241: lload 7
      // 243: sipush 24609
      // 246: ldc2_w 6921158385790099552
      // 249: lload 3
      // 24a: lxor
      // 24b: invokedynamic l (IJ)I bsm=a/LY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 250: aload 2
      // 251: ldc2_w -6789999506512224159
      // 254: lload 3
      // 255: invokedynamic E (Ljava/lang/Object;JJ)D bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25a: d2f
      // 25b: bipush 5
      // 25c: anewarray 4
      // 25f: dup_x1
      // 260: swap
      // 261: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 264: bipush 4
      // 265: swap
      // 266: aastore
      // 267: dup_x1
      // 268: swap
      // 269: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 26c: bipush 3
      // 26d: swap
      // 26e: aastore
      // 26f: dup_x2
      // 270: dup_x2
      // 271: pop
      // 272: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 275: bipush 2
      // 276: swap
      // 277: aastore
      // 278: dup_x1
      // 279: swap
      // 27a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 27d: bipush 1
      // 27e: swap
      // 27f: aastore
      // 280: dup_x1
      // 281: swap
      // 282: bipush 0
      // 283: swap
      // 284: aastore
      // 285: ldc2_w -6787297335916108572
      // 288: lload 3
      // 289: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28e: aload 0
      // 28f: aload 10
      // 291: bipush 0
      // 292: lload 7
      // 294: sipush 25379
      // 297: ldc2_w 7899475624372413283
      // 29a: lload 3
      // 29b: lxor
      // 29c: invokedynamic l (IJ)I bsm=a/LY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a1: fconst_1
      // 2a2: bipush 5
      // 2a3: anewarray 4
      // 2a6: dup_x1
      // 2a7: swap
      // 2a8: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2ab: bipush 4
      // 2ac: swap
      // 2ad: aastore
      // 2ae: dup_x1
      // 2af: swap
      // 2b0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2b3: bipush 3
      // 2b4: swap
      // 2b5: aastore
      // 2b6: dup_x2
      // 2b7: dup_x2
      // 2b8: pop
      // 2b9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2bc: bipush 2
      // 2bd: swap
      // 2be: aastore
      // 2bf: dup_x1
      // 2c0: swap
      // 2c1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2c4: bipush 1
      // 2c5: swap
      // 2c6: aastore
      // 2c7: dup_x1
      // 2c8: swap
      // 2c9: bipush 0
      // 2ca: swap
      // 2cb: aastore
      // 2cc: ldc2_w -6787297335916108572
      // 2cf: lload 3
      // 2d0: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d5: aload 0
      // 2d6: aload 9
      // 2d8: ifnull 30c
      // 2db: ldc2_w -6788105022280622610
      // 2de: lload 3
      // 2df: invokedynamic h (JJ)Z bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e4: ifeq 302
      // 2e7: goto 2f4
      // 2ea: ldc2_w -6788342669460018557
      // 2ed: lload 3
      // 2ee: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f3: athrow
      // 2f4: bipush 0
      // 2f5: goto 303
      // 2f8: ldc2_w -6788342669460018557
      // 2fb: lload 3
      // 2fc: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 301: athrow
      // 302: bipush 1
      // 303: ldc2_w -6790272366458775973
      // 306: lload 3
      // 307: invokedynamic h (ZJJ)V bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30c: areturn
      // try (319 -> 469): 470 java/lang/IllegalArgumentException
      // try (465 -> 476): 476 java/lang/IllegalArgumentException
   }

   public LY Z(String var1, float[] var2) {
      long var3 = a ^ 72841463365859L;
      long var5 = var3 ^ 79616104364893L;
      long var7 = var3 ^ 14539767859805L;
      Object[] var10006 = new Object[]{null, null, null, var2.length};
      var10006[2] = 0;
      var10006[1] = var1;
      var10006[0] = var5;
      LO var9 = b<"E">(this, var10006, -3665245389281474259L, var3);
      var10006 = new Object[]{null, null, 0, var2};
      var10006[1] = var7;
      var10006[0] = var9;
      b<"E">(this, var10006, -3665593575244958699L, var3);
      return this;
   }

   public LY r(String var1, FloatBuffer var2) {
      long var3 = a ^ 37743133079156L;
      long var5 = var3 ^ 44003719957962L;
      long var7 = var3 ^ 44457621918411L;
      Object[] var10006 = new Object[]{null, null, null, var2.remaining()};
      var10006[2] = 0;
      var10006[1] = var1;
      var10006[0] = var5;
      LO var9 = b<"E">(this, var10006, 8914047326763089850L, var3);
      var10006 = new Object[]{null, null, var2, var7};
      var10006[1] = 0;
      var10006[0] = var9;
      b<"E">(this, var10006, 8913440727514999785L, var3);
      return this;
   }

   public LY y(String var1, int var2) {
      long var3 = a ^ 111512563282029L;
      long var5 = var3 ^ 90618445298207L;
      Object[] var10005 = new Object[]{null, null, var5};
      var10005[1] = 0;
      var10005[0] = var1;
      LO var7 = b<"E">(this, var10005, -4778811738164005998L, var3);
      this.j.putInt(b<"E">(var7, -4781421612335695046L, var3), var2);
      return this;
   }

   public LY B(String var1, int var2, float var3) {
      long var4 = a ^ 126302146574714L;
      long var6 = var4 ^ 106385053249747L;
      long var8 = var4 ^ 58203732845635L;
      Object[] var10006 = new Object[]{null, null, null, 1};
      var10006[2] = var2;
      var10006[1] = var1;
      var10006[0] = var6;
      LO var10 = b<"E">(this, var10006, -811052343251898352L, var4);
      Object[] var10007 = new Object[]{null, null, null, null, var3};
      var10007[3] = 0;
      var10007[2] = var8;
      var10007[1] = var2;
      var10007[0] = var10;
      b<"E">(this, var10007, -812710057574092398L, var4);
      return this;
   }

   public LY k(String var1, int var2, float var3, float var4) {
      long var5 = a ^ 58772691921479L;
      long var7 = var5 ^ 43338983465966L;
      long var9 = var5 ^ 126738229770110L;
      Object[] var10006 = new Object[]{null, null, null, 2};
      var10006[2] = var2;
      var10006[1] = var1;
      var10006[0] = var7;
      LO var11 = b<"E">(this, var10006, -1764329564156140755L, var5);
      Object[] var10007 = new Object[]{null, null, null, null, var3};
      var10007[3] = 0;
      var10007[2] = var9;
      var10007[1] = var2;
      var10007[0] = var11;
      b<"E">(this, var10007, -1763745117064093009L, var5);
      var10007 = new Object[]{null, null, null, null, var4};
      var10007[3] = 1;
      var10007[2] = var9;
      var10007[1] = var2;
      var10007[0] = var11;
      b<"E">(this, var10007, -1763745117064093009L, var5);
      return this;
   }

   public LY P(String var1, int var2, float var3, float var4, float var5) {
      long var6 = a ^ 25022068717723L;
      long var8 = var6 ^ 5357273231666L;
      long var10 = var6 ^ 88998060156322L;
      Object[] var10006 = new Object[]{null, null, null, 3};
      var10006[2] = var2;
      var10006[1] = var1;
      var10006[0] = var8;
      LO var12 = b<"E">(this, var10006, 3846061085323440625L, var6);
      Object[] var10007 = new Object[]{null, null, null, null, var3};
      var10007[3] = 0;
      var10007[2] = var10;
      var10007[1] = var2;
      var10007[0] = var12;
      b<"E">(this, var10007, 3844324332867711091L, var6);
      var10007 = new Object[]{null, null, null, null, var4};
      var10007[3] = 1;
      var10007[2] = var10;
      var10007[1] = var2;
      var10007[0] = var12;
      b<"E">(this, var10007, 3844324332867711091L, var6);
      var10007 = new Object[]{null, null, null, null, var5};
      var10007[3] = 2;
      var10007[2] = var10;
      var10007[1] = var2;
      var10007[0] = var12;
      b<"E">(this, var10007, 3844324332867711091L, var6);
      return this;
   }

   public LY o(String var1, int var2, float var3, float var4, float var5, float var6) {
      long var7 = a ^ 45247690891095L;
      long var9 = var7 ^ 65119175350014L;
      long var11 = var7 ^ 122147037790830L;
      Object[] var10006 = new Object[]{null, null, null, 4};
      var10006[2] = var2;
      var10006[1] = var1;
      var10006[0] = var9;
      LO var14 = b<"E">(this, var10006, -7884734458779756995L, var7);
      b<"h">(-7884847955822639101L, var7);
      Object[] var10008 = new Object[]{null, null, null, null, var3};
      var10008[3] = 0;
      var10008[2] = var11;
      var10008[1] = var2;
      var10008[0] = var14;
      b<"E">(this, var10008, -7884123468227749953L, var7);
      var10008 = new Object[]{null, null, null, null, var4};
      var10008[3] = 1;
      var10008[2] = var11;
      var10008[1] = var2;
      var10008[0] = var14;
      b<"E">(this, var10008, -7884123468227749953L, var7);

      try {
         Object[] var10007 = new Object[]{null, null, null, null, var5};
         var10007[3] = 2;
         var10007[2] = var11;
         var10007[1] = var2;
         var10007[0] = var14;
         b<"E">(this, var10007, -7884123468227749953L, var7);
         var10007 = new Object[]{null, null, null, null, var6};
         var10007[3] = 3;
         var10007[2] = var11;
         var10007[1] = var2;
         var10007[0] = var14;
         b<"E">(this, var10007, -7884123468227749953L, var7);
         if (!b<"h">(-7885558548607961442L, var7)) {
            b<"h">(new int[5], -7881320776797088728L, var7);
         }

         return this;
      } catch (IllegalArgumentException var15) {
         throw b<"h">(var15, -7885332097643030056L, var7);
      }
   }

   public LY E(String var1, int var2, float[] var3) {
      long var4 = a ^ 11999417758859L;
      long var6 = var4 ^ 27450827488546L;
      long var8 = var4 ^ 76893356703285L;
      Object[] var10006 = new Object[]{null, null, null, var3.length};
      var10006[2] = var2;
      var10006[1] = var1;
      var10006[0] = var6;
      LO var10 = b<"E">(this, var10006, 4129774496689438177L, var4);
      var10006 = new Object[]{null, null, var2, var3};
      var10006[1] = var8;
      var10006[0] = var10;
      b<"E">(this, var10006, 4127965528244682877L, var4);
      return this;
   }

   public LY K(String var1, int var2, int var3) {
      long var4 = a ^ 43295076990212L;
      long var6 = var4 ^ 18009354286966L;
      Object[] var10005 = new Object[]{null, null, var6};
      var10005[1] = var2;
      var10005[0] = var1;
      LO var8 = b<"E">(this, var10005, 8126466255853174523L, var4);
      this.j.putInt(b<"E">(var8, 8128355674494940755L, var4) + var2 * b<"E">(var8, 8125383040702399680L, var4), var3);
      return this;
   }

   public void o() {
      Arrays.fill(this.S, (byte)0);
   }

   public void a(ByteBuffer var1) {
      var1.put(this.S);
   }

   private LO y(Object[] var1) {
      long var5 = (Long)var1[0];
      String var4 = (String)var1[1];
      int var2 = (Integer)var1[3];
      int var3 = (Integer)var1[2];
      var5 = a ^ var5;
      long var7 = var5 ^ 9283631208661L;
      long var9 = var5 ^ 51380222811958L;
      int[] var10000 = b<"h">(5305921676970808114L, var5);
      LO var15 = b<"E">(this, new Object[]{var4, var7}, 5305848382928389837L, var5);
      int[] var14 = var10000;
      LO var18 = var15;
      if (var14 == null) {
         String var11 = var4;
         int var12 = var3;
         LO var13 = var15;

         try {
            Object[] var10005 = new Object[]{null, var13, var12, var11};
            var10005[0] = var9;
            b<"h">(var10005, 5305604311187705329L, var5);
            if (var2 != b<"E">(b<"E">(var15, 5305999382484747637L, var5), 5306718500180897955L, var5)) {
               Object var10002 = null;
               throw new IllegalArgumentException((String)null);
            }
         } catch (IllegalArgumentException var16) {
            throw b<"h">(var16, 5305419667955352297L, var5);
         }

         var18 = var15;
      }

      return var18;
   }

   private LO L(Object[] param1) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/String
      // 011: astore 5
      // 013: dup
      // 014: bipush 3
      // 015: aaload
      // 016: checkcast java/lang/Integer
      // 019: invokevirtual java/lang/Integer.intValue ()I
      // 01c: istore 4
      // 01e: dup
      // 01f: bipush 2
      // 020: aaload
      // 021: checkcast java/lang/Integer
      // 024: invokevirtual java/lang/Integer.intValue ()I
      // 027: istore 6
      // 029: pop
      // 02a: getstatic a/LY.a J
      // 02d: lload 2
      // 02e: lxor
      // 02f: lstore 2
      // 030: lload 2
      // 031: dup2
      // 032: ldc2_w 17839587257026
      // 035: lxor
      // 036: lstore 7
      // 038: dup2
      // 039: ldc2_w 60417206742305
      // 03c: lxor
      // 03d: lstore 9
      // 03f: pop2
      // 040: ldc2_w -309213528530919131
      // 043: lload 2
      // 044: invokedynamic h (JJ)[I bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: aload 0
      // 04a: aload 5
      // 04c: lload 7
      // 04e: bipush 2
      // 04f: anewarray 4
      // 052: dup_x2
      // 053: dup_x2
      // 054: pop
      // 055: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 058: bipush 1
      // 059: swap
      // 05a: aastore
      // 05b: dup_x1
      // 05c: swap
      // 05d: bipush 0
      // 05e: swap
      // 05f: aastore
      // 060: ldc2_w -309287440201304870
      // 063: lload 2
      // 064: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)La/LO; bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: astore 12
      // 06b: lload 9
      // 06d: aload 12
      // 06f: iload 6
      // 071: aload 5
      // 073: bipush 4
      // 074: anewarray 4
      // 077: dup_x1
      // 078: swap
      // 079: bipush 3
      // 07a: swap
      // 07b: aastore
      // 07c: dup_x1
      // 07d: swap
      // 07e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 081: bipush 2
      // 082: swap
      // 083: aastore
      // 084: dup_x1
      // 085: swap
      // 086: bipush 1
      // 087: swap
      // 088: aastore
      // 089: dup_x2
      // 08a: dup_x2
      // 08b: pop
      // 08c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08f: bipush 0
      // 090: swap
      // 091: aastore
      // 092: ldc2_w -308967944336474138
      // 095: lload 2
      // 096: invokedynamic h (Ljava/lang/Object;JJ)V bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: astore 11
      // 09d: aload 12
      // 09f: ldc2_w -309153964673550494
      // 0a2: lload 2
      // 0a3: invokedynamic E (Ljava/lang/Object;JJ)La/SU; bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: ldc2_w -310088581151587660
      // 0ab: lload 2
      // 0ac: invokedynamic E (Ljava/lang/Object;JJ)I bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: istore 13
      // 0b3: iload 4
      // 0b5: aload 12
      // 0b7: ldc2_w -309363519204406278
      // 0ba: lload 2
      // 0bb: invokedynamic E (Ljava/lang/Object;JJ)I bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: iload 6
      // 0c2: isub
      // 0c3: aload 11
      // 0c5: ifnonnull 0ec
      // 0c8: iload 13
      // 0ca: imul
      // 0cb: if_icmpgt 0f0
      // 0ce: goto 0db
      // 0d1: ldc2_w -308572044615667458
      // 0d4: lload 2
      // 0d5: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: athrow
      // 0db: iload 4
      // 0dd: iload 13
      // 0df: goto 0ec
      // 0e2: ldc2_w -308572044615667458
      // 0e5: lload 2
      // 0e6: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: athrow
      // 0ec: irem
      // 0ed: ifeq 108
      // 0f0: new java/lang/IllegalArgumentException
      // 0f3: dup
      // 0f4: aconst_null
      // 0f5: iload 4
      // 0f7: pop
      // 0f8: pop
      // 0f9: aconst_null
      // 0fa: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 0fd: athrow
      // 0fe: ldc2_w -308572044615667458
      // 101: lload 2
      // 102: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: athrow
      // 108: aload 12
      // 10a: areturn
      // try (104 -> 116): 117 java/lang/IllegalArgumentException
      // try (113 -> 123): 124 java/lang/IllegalArgumentException
      // try (128 -> 139): 139 java/lang/IllegalArgumentException
   }

   private LO G(Object[] param1) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/lang/String
      // 11: astore 2
      // 12: pop
      // 13: getstatic a/LY.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: lload 3
      // 1a: dup2
      // 1b: ldc2_w 59439117191250
      // 1e: lxor
      // 1f: lstore 5
      // 21: pop2
      // 22: ldc2_w 6681186561224132136
      // 25: lload 3
      // 26: invokedynamic h (JJ)[I bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: aload 0
      // 2c: getfield a/LY.m La/yo;
      // 2f: lload 5
      // 31: aload 2
      // 32: bipush 2
      // 33: anewarray 4
      // 36: dup_x1
      // 37: swap
      // 38: bipush 1
      // 39: swap
      // 3a: aastore
      // 3b: dup_x2
      // 3c: dup_x2
      // 3d: pop
      // 3e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 41: bipush 0
      // 42: swap
      // 43: aastore
      // 44: ldc2_w 6681750536053821847
      // 47: lload 3
      // 48: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)La/LO; bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: astore 8
      // 4f: astore 7
      // 51: aload 8
      // 53: aload 7
      // 55: ifnonnull 9a
      // 58: ldc2_w 6681246397459665007
      // 5b: lload 3
      // 5c: invokedynamic E (Ljava/lang/Object;JJ)La/SU; bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: ldc2_w 6680011795704030259
      // 64: lload 3
      // 65: invokedynamic E (Ljava/lang/Object;JJ)La/a4; bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: ldc2_w 6681705715146714510
      // 6d: lload 3
      // 6e: invokedynamic æ (JJ)La/a4; bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: if_acmpeq 98
      // 76: goto 83
      // 79: ldc2_w 6681828319716612083
      // 7c: lload 3
      // 7d: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: athrow
      // 83: new java/lang/IllegalArgumentException
      // 86: dup
      // 87: aconst_null
      // 88: pop
      // 89: aconst_null
      // 8a: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 8d: athrow
      // 8e: ldc2_w 6681828319716612083
      // 91: lload 3
      // 92: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: athrow
      // 98: aload 8
      // 9a: areturn
      // try (49 -> 62): 63 java/lang/IllegalArgumentException
      // try (52 -> 74): 74 java/lang/IllegalArgumentException
   }

   private LO F(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast java/lang/String
      // 011: astore 3
      // 012: dup
      // 013: bipush 2
      // 014: aaload
      // 015: checkcast java/lang/Long
      // 018: invokevirtual java/lang/Long.longValue ()J
      // 01b: lstore 4
      // 01d: pop
      // 01e: getstatic a/LY.a J
      // 021: lload 4
      // 023: lxor
      // 024: lstore 4
      // 026: lload 4
      // 028: dup2
      // 029: ldc2_w 52160602250899
      // 02c: lxor
      // 02d: lstore 6
      // 02f: dup2
      // 030: ldc2_w 12803711868141
      // 033: lxor
      // 034: lstore 8
      // 036: pop2
      // 037: ldc2_w 754720968009355497
      // 03a: lload 4
      // 03c: invokedynamic h (JJ)[I bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: aload 0
      // 042: getfield a/LY.m La/yo;
      // 045: lload 6
      // 047: aload 3
      // 048: bipush 2
      // 049: anewarray 4
      // 04c: dup_x1
      // 04d: swap
      // 04e: bipush 1
      // 04f: swap
      // 050: aastore
      // 051: dup_x2
      // 052: dup_x2
      // 053: pop
      // 054: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 057: bipush 0
      // 058: swap
      // 059: aastore
      // 05a: ldc2_w 755269696778913622
      // 05d: lload 4
      // 05f: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)La/LO; bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: astore 14
      // 066: astore 13
      // 068: aload 14
      // 06a: aload 13
      // 06c: ifnonnull 0e2
      // 06f: iload 2
      // 070: aload 3
      // 071: astore 10
      // 073: istore 11
      // 075: astore 12
      // 077: lload 8
      // 079: aload 12
      // 07b: iload 11
      // 07d: aload 10
      // 07f: bipush 4
      // 080: anewarray 4
      // 083: dup_x1
      // 084: swap
      // 085: bipush 3
      // 086: swap
      // 087: aastore
      // 088: dup_x1
      // 089: swap
      // 08a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 08d: bipush 2
      // 08e: swap
      // 08f: aastore
      // 090: dup_x1
      // 091: swap
      // 092: bipush 1
      // 093: swap
      // 094: aastore
      // 095: dup_x2
      // 096: dup_x2
      // 097: pop
      // 098: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 09b: bipush 0
      // 09c: swap
      // 09d: aastore
      // 09e: ldc2_w 755036959516167722
      // 0a1: lload 4
      // 0a3: invokedynamic h (Ljava/lang/Object;JJ)V bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: aload 14
      // 0aa: lconst_1
      // 0ab: lload 4
      // 0ad: lcmp
      // 0ae: ifge 0d4
      // 0b1: ldc2_w 754800767519245998
      // 0b4: lload 4
      // 0b6: invokedynamic E (Ljava/lang/Object;JJ)La/SU; bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: ldc2_w 753563667198898930
      // 0be: lload 4
      // 0c0: invokedynamic E (Ljava/lang/Object;JJ)La/a4; bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: ldc2_w 753449343116995359
      // 0c8: lload 4
      // 0ca: invokedynamic æ (JJ)La/a4; bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: if_acmpne 10d
      // 0d2: aload 14
      // 0d4: goto 0e2
      // 0d7: ldc2_w 755344748067602738
      // 0da: lload 4
      // 0dc: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: athrow
      // 0e2: aload 13
      // 0e4: ifnonnull 125
      // 0e7: ldc2_w 754800767519245998
      // 0ea: lload 4
      // 0ec: invokedynamic E (Ljava/lang/Object;JJ)La/SU; bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: ldc2_w 756153129859937144
      // 0f4: lload 4
      // 0f6: invokedynamic E (Ljava/lang/Object;JJ)I bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: bipush 1
      // 0fc: if_icmpeq 123
      // 0ff: goto 10d
      // 102: ldc2_w 755344748067602738
      // 105: lload 4
      // 107: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: athrow
      // 10d: new java/lang/IllegalArgumentException
      // 110: dup
      // 111: aconst_null
      // 112: pop
      // 113: aconst_null
      // 114: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 117: athrow
      // 118: ldc2_w 755344748067602738
      // 11b: lload 4
      // 11d: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: athrow
      // 123: aload 14
      // 125: areturn
      // try (67 -> 115): 116 java/lang/IllegalArgumentException
      // try (120 -> 130): 131 java/lang/IllegalArgumentException
      // try (122 -> 142): 142 java/lang/IllegalArgumentException
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static void X(Object[] var0) {
      int var4 = (Integer)var0[2];
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      int[] var5 = b<"h">(-2640392459975704117L, var1);

      label28: {
         int var10000;
         label27: {
            try {
               var10000 = var4;
               if (var5 != null) {
                  break label27;
               }

               if (var4 < 0) {
                  break label28;
               }
            } catch (IllegalArgumentException var8) {
               throw b<"h">(var8, -2640875476104703984L, var1);
            }

            var10000 = var4;
         }

         try {
            if (var10000 < b<"E">((LO)var0[1], -2640541600342119660L, var1)) {
               return;
            }
         } catch (IllegalArgumentException var7) {
            throw b<"h">(var7, -2640875476104703984L, var1);
         }
      }

      try {
         Object var10002 = null;
         throw new IllegalArgumentException((String)null);
      } catch (IllegalArgumentException var6) {
         throw b<"h">(var6, -2640875476104703984L, var1);
      }
   }

   private void N(Object[] var1) {
      long var3 = (Long)var1[1];
      int var6 = (Integer)var1[2];
      float[] var2 = (float[])var1[3];
      LO var5 = (LO)var1[0];
      var3 = a ^ var3;
      long var7 = var3 ^ 67240866191944L;
      int[] var10000 = b<"h">(5383269125638836261L, var3);
      int var10 = 0;
      int[] var9 = var10000;
      int var11 = b<"E">(b<"E">(var5, 5383472035908683362L, var3), 5382396683959317428L, var3);
      int var12 = var2.length / var11;
      int var13 = 0;

      while (var13 < var12) {
         int var14 = 0;

         label40: {
            label39:
            while (true) {
               if (var14 < var11) {
                  do {
                     try {
                        var10000 = var9;
                        if (var3 < 0L) {
                           break label40;
                        }

                        if (var9 != null) {
                           break label39;
                        }

                        int var10002 = var6 + var13;
                        Object[] var10007 = new Object[]{null, null, null, null, var2[var10++]};
                        var10007[3] = var14;
                        var10007[2] = var7;
                        var10007[1] = var10002;
                        var10007[0] = var5;
                        b<"E">(this, var10007, 5382827717283221401L, var3);
                        var14++;
                        if (var9 == null) {
                           continue label39;
                        }
                     } catch (IllegalArgumentException var15) {
                        throw b<"h">(var15, 5384051208669200894L, var3);
                     }
                  } while (0L > var3);
               }

               var13++;
               break;
            }

            var10000 = var9;
         }

         if (var10000 != null) {
            break;
         }
      }
   }

   private void k(Object[] var1) {
      int var4 = (Integer)var1[1];
      FloatBuffer var3 = (FloatBuffer)var1[2];
      long var5 = (Long)var1[3];
      LO var2 = (LO)var1[0];
      var5 = a ^ var5;
      long var7 = var5 ^ 132068449645641L;
      int var10 = var3.position();
      int var11 = b<"E">(b<"E">(var2, 2644926283890387043L, var5), 2644554706488516021L, var5);
      int[] var10000 = b<"h">(2644865897632677412L, var5);
      int var12 = var3.remaining() / var11;
      int[] var9 = var10000;
      int var13 = 0;

      while (var13 < var12) {
         int var14 = 0;

         label40: {
            label39:
            while (true) {
               if (var14 < var11) {
                  do {
                     try {
                        var10000 = var9;
                        if (var5 <= 1L) {
                           break label40;
                        }

                        if (var9 != null) {
                           break label39;
                        }

                        int var10002 = var4 + var13;
                        Object[] var10007 = new Object[]{null, null, null, null, var3.get(var10++)};
                        var10007[3] = var14;
                        var10007[2] = var7;
                        var10007[1] = var10002;
                        var10007[0] = var2;
                        b<"E">(this, var10007, 2644422703821119896L, var5);
                        var14++;
                        if (var9 == null) {
                           continue label39;
                        }
                     } catch (IllegalArgumentException var15) {
                        throw b<"h">(var15, 2645507673068072959L, var5);
                     }
                  } while (1L > var5);
               }

               var13++;
               break;
            }

            var10000 = var9;
         }

         if (var10000 != null) {
            break;
         }
      }
   }

   private void D(Object[] param1) {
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
      // 04: checkcast a/LO
      // 07: astore 4
      // 09: dup
      // 0a: bipush 3
      // 0b: aaload
      // 0c: checkcast java/lang/Integer
      // 0f: invokevirtual java/lang/Integer.intValue ()I
      // 12: istore 2
      // 13: dup
      // 14: bipush 1
      // 15: aaload
      // 16: checkcast java/lang/Integer
      // 19: invokevirtual java/lang/Integer.intValue ()I
      // 1c: istore 5
      // 1e: dup
      // 1f: bipush 2
      // 20: aaload
      // 21: checkcast java/lang/Long
      // 24: invokevirtual java/lang/Long.longValue ()J
      // 27: lstore 6
      // 29: pop
      // 2a: getstatic a/LY.a J
      // 2d: lload 6
      // 2f: lxor
      // 30: lstore 6
      // 32: ldc2_w -7119558202898839646
      // 35: lload 6
      // 37: invokedynamic h (JJ)[I bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: astore 8
      // 3e: aload 4
      // 40: ldc2_w -7119374634814877211
      // 43: lload 6
      // 45: invokedynamic E (Ljava/lang/Object;JJ)La/SU; bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: ldc2_w -7118511940880137425
      // 4d: lload 6
      // 4f: invokedynamic E (Ljava/lang/Object;JJ)Z bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: aload 8
      // 56: ifnonnull bb
      // 59: ifeq ba
      // 5c: goto 6a
      // 5f: ldc2_w -7119919182203496839
      // 62: lload 6
      // 64: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: athrow
      // 6a: iload 2
      // 6b: aload 4
      // 6d: ldc2_w -7119374634814877211
      // 70: lload 6
      // 72: invokedynamic E (Ljava/lang/Object;JJ)La/SU; bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: ldc2_w -7118584680421991857
      // 7a: lload 6
      // 7c: invokedynamic E (Ljava/lang/Object;JJ)I bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: idiv
      // 82: sipush 21840
      // 85: ldc2_w 4943387280733121000
      // 88: lload 6
      // 8a: lxor
      // 8b: invokedynamic l (IJ)I bsm=a/LY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: imul
      // 91: iload 2
      // 92: aload 4
      // 94: ldc2_w -7119374634814877211
      // 97: lload 6
      // 99: invokedynamic E (Ljava/lang/Object;JJ)La/SU; bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e: ldc2_w -7118584680421991857
      // a1: lload 6
      // a3: invokedynamic E (Ljava/lang/Object;JJ)I bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: irem
      // a9: bipush 4
      // aa: imul
      // ab: iadd
      // ac: goto bd
      // af: ldc2_w -7119919182203496839
      // b2: lload 6
      // b4: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9: athrow
      // ba: iload 2
      // bb: bipush 4
      // bc: imul
      // bd: istore 9
      // bf: aload 0
      // c0: getfield a/LY.j Ljava/nio/ByteBuffer;
      // c3: aload 4
      // c5: ldc2_w -7115708118655444063
      // c8: lload 6
      // ca: invokedynamic E (Ljava/lang/Object;JJ)I bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cf: iload 5
      // d1: aload 4
      // d3: ldc2_w -7119771468108650190
      // d6: lload 6
      // d8: invokedynamic E (Ljava/lang/Object;JJ)I bsm=a/LY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dd: imul
      // de: iadd
      // df: iload 9
      // e1: iadd
      // e2: aload 1
      // e3: bipush 4
      // e4: aaload
      // e5: checkcast java/lang/Float
      // e8: invokevirtual java/lang/Float.floatValue ()F
      // eb: invokevirtual java/nio/ByteBuffer.putFloat (IF)Ljava/nio/ByteBuffer;
      // ee: pop
      // ef: return
      // try (33 -> 43): 44 java/lang/IllegalArgumentException
      // try (42 -> 76): 76 java/lang/IllegalArgumentException
   }

   static {
      a();
      long var0 = a ^ 27855072255024L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[5];
      int var5 = 0;
      String var6 = "µ\u0092Þ'X·ÈØ´àVö$ª\u001do\u0015\u008e\u000fË\u001bü°L";
      int var7 = "µ\u0092Þ'X·ÈØ´àVö$ª\u001do\u0015\u008e\u000fË\u001bü°L".length();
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
                     b = var8;
                     c = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "¥ RøPqËa§Õµ\u0093¼<\u0089\u0001";
                  var7 = "¥ RøPqËa§Õµ\u0093¼<\u0089\u0001".length();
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

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 24963;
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
         throw new RuntimeException("a/LY", var15);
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
         throw new RuntimeException("a/LY" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 38;
         case 1 -> 44;
         case 2 -> 1;
         case 3 -> 52;
         case 4 -> 61;
         case 5 -> 55;
         case 6 -> 37;
         case 7 -> 43;
         case 8 -> 40;
         case 9 -> 63;
         case 10 -> 4;
         case 11 -> 35;
         case 12 -> 3;
         case 13 -> 30;
         case 14 -> 12;
         case 15 -> 11;
         case 16 -> 46;
         case 17 -> 31;
         case 18 -> 20;
         case 19 -> 0;
         case 20 -> 56;
         case 21 -> 54;
         case 22 -> 57;
         case 23 -> 7;
         case 24 -> 26;
         case 25 -> 59;
         case 26 -> 36;
         case 27 -> 51;
         case 28 -> 25;
         case 29 -> 17;
         case 30 -> 21;
         case 31 -> 32;
         case 32 -> 22;
         case 33 -> 48;
         case 34 -> 53;
         case 35 -> 33;
         case 36 -> 15;
         case 37 -> 34;
         case 38 -> 23;
         case 39 -> 6;
         case 40 -> 27;
         case 41 -> 13;
         case 42 -> 41;
         case 43 -> 50;
         case 44 -> 8;
         case 45 -> 2;
         case 46 -> 14;
         case 47 -> 62;
         case 48 -> 16;
         case 49 -> 47;
         case 50 -> 24;
         case 51 -> 42;
         case 52 -> 9;
         case 53 -> 49;
         case 54 -> 28;
         case 55 -> 18;
         case 56 -> 39;
         case 57 -> 60;
         case 58 -> 29;
         case 59 -> 45;
         case 60 -> 5;
         case 61 -> 19;
         case 62 -> 58;
         default -> 10;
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
      e[0] = "\u0019l\u001d\u0011";
      e[1] = int.class;
      f[1] = "java/lang/Integer";
      e[2] = "~,I\u0013";
      e[3] = "@9";
      e[4] = ") qw";
      e[5] = "\r3me\u0012|\u0006<|*u|\u000b7|ePQ\u00155niY~\u0013\u0017cgY`\u0013;tj";
      e[6] = "$4X?";
      e[7] = "_TO\u001b";
      e[8] = "h9\u001e\b";
      e[9] = "\u000e-@\u0001/A{\rK\u000e>\u000e\u001a\u0003@\u0005:Tn";
      e[10] = "=1\u001dE\u0016";
      e[11] = double.class;
      f[11] = "java/lang/Double";
      e[12] = "&:\u001a/";
      e[13] = boolean.class;
      f[13] = "java/lang/Boolean";
      e[14] = void.class;
      f[14] = "java/lang/Void";
      e[15] = "jQ6\r\u0001S\u001fq=\u0002\u0010\u001c~\u007f6\t\u0014F\n";
      e[16] = "A\u000b7=\u001cr4+<2\r=U%79\tg!";
      e[17] = "\u0007\tK\f|Br)@\u0003m\r\u0013'K\biWg";
      e[18] = ":\"c\u007f\u00022O\u0002hp\u0013}.\fc{\u0017'Z";
      e[19] = "P\u001cZ\u007fHr%<QpY=D2Z{]g0";
      e[20] = "\u001eB";
      e[21] = "O\u000e\u001c\u0007\u0002f:.\u0017\b\u0013)[ \u001c\u0003\u0017s/";
      e[22] = "\u0018*\u0003 \u0001\u0017m\n\b/\u0010X\f\u0004\u0003$\u0014\u0002x";
      e[23] = "~UL6wx\u000buG9f7j{L2bm\u001e";
      e[24] = "Jct|gpAle3\u0006~Jgai";
      e[25] = "xz\u0007ky\u0018,'\u0016nE GrF.z\u000b;#\f~=d";
      e[26] = "Y\f>v\u0012\u0005@Hc\f\u0003\u001b2Kcr\u0013\fV\u00170g\u0006g";
      e[27] = ".\u0003S;\u000bRq\r\u000e;0\u0014\u0013W\u0006cTP*\b\b>T";
      e[28] = "M\u0011\tm26O\u0018\u0013oM?=jU>q8JS\n0,8q";
      e[29] = "A0\fx\u001av\u0015\"\u0006``aqb\fg\thLm\u0013`Q\u0019\u0018n\rn\u0007r\u0018b\u0000x`";
      e[30] = "\u0014g\u0011@\u000e\u001e@:\u0000E2\u001a+oP\u0005\r\rW>\u001aUJb";
      e[31] = "\u00003A8aS\u0002.\u001bl\u0000f9$\u0014<cCG \u001c-{#Pt\u001c;gHPx\u0011-\u0000";
      e[32] = "\u000bUIl*\u0015\u0012\u0011\u0014\u0016;1`\u0012\u0014h+\u001c\u0004NG}>w";
      e[33] = "Xs\t<\"e\u001f4J9GGb`[(9l\u0007?\u0004>y\u0017\u000b2R9 |\u000b>_/G";
      e[34] = "I@?31\u001f\u001dR5+K\u0010y\u0012?,\"\u0001D\u001d +zp";
      e[35] = "fncYJ\u00112|iA07V<cFY\u000fk3|A\u0001~";
      e[36] = ">Dd\"\u000f&aJ9\"4A\u0003\u00101zP$:O?'P";
      e[37] = "}\u000e\u0007*fw,JAo\u0001B@\u001aU/\u007f`%E\n9?\u001b+\u000bW(\u007fy2O\nR";
      e[38] = "+U\u0014fcBl\u0012Wc\u0006Y\u0011\u0012LdjK(\u0012Wo>0*MCc}\t*VH7\u0006";
      e[39] = "\u0014\f3lv7SKpi\u0013&.\u001faxm>K@>n-EGMhit.GAe\u007f\u0013";
      e[40] = "}/g'?\u0019)rv\"\u0003,B'&b<\n>vl2{e";
      e[41] = "Q\tD\f\u0018b\u0005TU\t$gn\u0001\u0005I\u001bq\u0012PO\u0019\\\u001e";
      e[42] = "Rx\u0005\u001a\f \u0006%\u0014\u001f0\u0010mpD_\u000f3\u0011!\u000e\u000fH\\";
      e[43] = "p\fW\rOwiH\nw^g\u001bK\n\tN~\u007f\u0017Y\u001c[\u0015";
      e[44] = "b\tJ\b\u007f\"%N\t\r\u001a\u001fX\u001a\u0018\u001cd+=EG\n$P3\u000b\u001a\u001bd2*OGa";
      e[45] = "\u0013q\u001e6I~\u0011lDb(O*fK2KnTbC#S\u000e";
      e[46] = "\r7\u001et\b+\u0014sC\u000e?\u0006fu\toL6\fw\u0000uNI";
      e[47] = "\u001cFl\u00025\u000e[\u0001/\u0007P\r&U>\u0016.\u0007C\na\u0000n|MD<\u0011.\u001eT\u0000ak";
      e[48] = "C#z{2\t\u0004d9~W5y0(o)\u0000\u001cowyi{\u0012!*h)\u0019\u000bew\u0012";
      e[49] = "$\u0001m\tM0&\bw\u000b26$z5\u0002L%s\u001eiQY0\u0018";
      e[50] = ")m0\nCl+d*\b<O\u0015'7UUw(((R\r\u0006";
      e[51] = "gR\u0001\u0006~\u0013e[\u001b\u0004\u0001\u0015&)Y\r\u007f\u00060M\u0005^j\u0013[";
      e[52] = "Z\u001c\u0005^n\u001f\u000eA\u0014[R;e\u0014D\u001bm\f\u0019E\u000eK*c";
      e[53] = "Z;\u0011P>`\u001d|RU[T`(CD%i\u0005w\u001cRe\u0012\tzJU<y\tvGC[";
      e[54] = "g\u0003ys\u0017G6G?6plZAtu\u000f@>\u001d'`\u001a+";
      e[55] = "\u001eE6Y\u0000pY\u0002u\\eN$VdM\u001byA\t;[[\u0002M\u0004m\\\u0002iM\b`Je";
      e[56] = "_r0\\\u000e&\u00185sYk\u0010eabH\u0015/\u0000>=^UT\u000ep`O\u00156\u00174=5";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, LY.class.getClassLoader());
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
            var12 = b(1709654547006297L, 0L);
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
            var23 = b(1709654547006297L, 0L);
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
            var23 = b(1709654547006297L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'g' && var8 != 'm' && var8 != 230 && var8 != 'Q') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'E') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'h') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'g') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'm') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 230) {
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
         throw new RuntimeException("a/LY" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
