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

public class Io extends Ik {
   private final IW fx;
   private static final long db = odd.JX(MethodHandles.lookup().lookupClass());
   private static final String[] eb;
   private static final ConcurrentMap gb;
   private static final Map ib = new HashMap(13);
   private static final Object[] ub = new Object[52];
   private static final String[] vb = new String[52];

   Io(long var1, QE var3, Ft var4) {
      var1 = db ^ var1;
      long var5 = var1 ^ 69665804103419L;
      super();
      this.fx = new IW(var3, var5, var4);
      h<"t">(this, this.fx, -5839933674957348366L, var1);
   }

   public static Io b(QE var0, float var1) {
      long var2 = db ^ 22050702720868L;
      long var4 = var2 ^ 119927134212505L;
      long var6 = var2 ^ 125268308503653L;
      Object[] var10010 = new Object[]{null, var6, b<"t">(15011, 8432657805260024652L ^ var2)};
      var10010[0] = var1;
      return new Io(var4, var0, new Ef(h<"V">(var10010, -8185608574854388882L, var2), h<"t">(Objects.requireNonNull(var0, null), -8186993201085628106L, var2)));
   }

   public static Io c(QE var0, float var1) {
      long var2 = db ^ 22653479386197L;
      long var4 = var2 ^ 120425763951272L;
      long var6 = var2 ^ 99994921737248L;
      long var8 = var2 ^ 124769703669588L;
      Object[] var10010 = new Object[]{null, var8, b<"t">(19681, 6319845538886753854L ^ var2)};
      var10010[0] = var1;
      return new Io(
         var4, var0, new vJ(var6, h<"V">(var10010, -8261887830352748449L, var2), h<"t">(Objects.requireNonNull(var0, null), -8263835269651054073L, var2))
      );
   }

   public void Y(int var1, int var2) {
      long var3 = db ^ 106302700199260L;
      long var5 = var3 ^ 52766072559090L;
      long var7 = var3 ^ 57717461225466L;
      IW var10000 = this.fx;
      Object[] var10004 = new Object[]{null, h<"t">(this, -1415792286006957546L, var3)};
      var10004[0] = var5;
      h<"t">(var10000, var10004, -1415328015560479622L, var3);
      var10000 = this.fx;
      Object[] var10005 = new Object[]{null, null, var7};
      var10005[1] = var2;
      var10005[0] = var1;
      h<"t">(var10000, var10005, -1417110020196568812L, var3);
   }

   public void T(int var1, int var2) {
      long var3 = db ^ 569736499705L;
      long var5 = var3 ^ 87787778660695L;
      long var7 = var3 ^ 127064516909302L;
      IW var10000 = this.fx;
      Object[] var10004 = new Object[]{null, h<"t">(this, -2233934670044649805L, var3)};
      var10004[0] = var5;
      h<"t">(var10000, var10004, -2234103719370825505L, var3);
      var10000 = this.fx;
      Object[] var10005 = new Object[]{null, null, var7};
      var10005[1] = var2;
      var10005[0] = var1;
      h<"t">(var10000, var10005, -2234732010607088715L, var3);
   }

   public void d(int var1, int var2) {
      long var3 = db ^ 39457520536828L;
      long var5 = var3 ^ 119511270491218L;
      long var7 = var3 ^ 132018638688221L;
      IW var10000 = this.fx;
      Object[] var10004 = new Object[]{null, h<"t">(this, 4465982202093566902L, var3)};
      var10004[0] = var5;
      h<"t">(var10000, var10004, 4466442625289436634L, var3);
      var10000 = this.fx;
      Object[] var10005 = new Object[]{null, null, var2};
      var10005[1] = var7;
      var10005[0] = var1;
      h<"t">(var10000, var10005, 4465459926064060715L, var3);
   }

   public void U() {
      long var1 = db ^ 15376366579071L;
      long var3 = var1 ^ 127488320921999L;
      long var5 = var1 ^ 73319914399185L;
      IW var10000 = this.fx;
      Object[] var10004 = new Object[]{null, h<"t">(this, -2559886028385019339L, var1)};
      var10004[0] = var5;
      h<"t">(var10000, var10004, -2560063318678381479L, var1);
      h<"t">(this.fx, new Object[]{var3}, -2559860434397743955L, var1);
   }

   public void D(int var1) {
      long var2 = db ^ 63748439753607L;
      long var4 = var2 ^ 121559881929822L;
      IW var10000 = this.fx;
      Object[] var10004 = new Object[]{null, var4};
      var10004[0] = var1;
      h<"t">(var10000, var10004, -5584426482268413735L, var2);
   }

   public void w() {
      long var1 = db ^ 77277632409555L;
      long var3 = var1 ^ 11624986204757L;
      h<"t">(this.fx, new Object[]{var3}, -2391006362899144249L, var1);
   }

   public void d() {
      long var1 = db ^ 121638267888487L;
      long var3 = var1 ^ 74251864974954L;
      long var5 = var1 ^ 75997891852737L;
      IW var10001 = this.fx;
      Object[] var10005 = new Object[]{null, h<"t">(this, 5936050408505054253L, var1)};
      var10005[0] = var5;
      float var7 = h<"t">(var10001, var10005, 5936325121031144683L, var1);
      var10005 = new Object[]{null, null, h<"t">(this, 5939730521705959609L, var1)};
      var10005[1] = var3;
      var10005[0] = var7;
      h<"t">(this, var10005, 5939891813773919860L, var1);
   }

   @Override
   public void G(float var1) {
      long var2 = db ^ 59592439149454L;
      long var4 = var2 ^ 118290607406460L;
      h<"t">(this.fx, new Object[]{var4}, 4795291883925849780L, var2);
      super.G(var1);
   }

   @Override
   public void L(float var1) {
      long var2 = db ^ 110586545186428L;
      long var4 = var2 ^ 81067206288241L;
      super.L(var1);
      float var10001 = h<"t">(this, -2919990245493567178L, var2);
      Object[] var10005 = new Object[]{null, null, h<"t">(this, -2921390014525483614L, var2)};
      var10005[1] = var4;
      var10005[0] = var10001;
      h<"t">(this, var10005, -2921228599983914129L, var2);
   }

   @Override
   protected boolean k() {
      return false;
   }

   @Override
   protected void I(float param1, float param2, float param3, float param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Io.db J
      // 003: ldc2_w 28023631737626
      // 006: lxor
      // 007: lstore 5
      // 009: lload 5
      // 00b: dup2
      // 00c: ldc2_w 57542951302679
      // 00f: lxor
      // 010: lstore 7
      // 012: dup2
      // 013: ldc2_w 94763272420276
      // 016: lxor
      // 017: lstore 9
      // 019: dup2
      // 01a: ldc2_w 17809601645147
      // 01d: lxor
      // 01e: lstore 11
      // 020: dup2
      // 021: ldc2_w 140630786938609
      // 024: lxor
      // 025: lstore 13
      // 027: dup2
      // 028: ldc2_w 75710023974376
      // 02b: lxor
      // 02c: lstore 15
      // 02e: dup2
      // 02f: ldc2_w 35555632869106
      // 032: lxor
      // 033: lstore 17
      // 035: pop2
      // 036: aload 0
      // 037: getfield a/Io.fx La/IW;
      // 03a: lload 13
      // 03c: bipush 1
      // 03d: anewarray 69
      // 040: dup_x2
      // 041: dup_x2
      // 042: pop
      // 043: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 046: bipush 0
      // 047: swap
      // 048: aastore
      // 049: ldc2_w -9072346473924601137
      // 04c: lload 5
      // 04e: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Io.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: aload 0
      // 054: getfield a/Io.fx La/IW;
      // 057: aload 0
      // 058: ldc2_w -9071268104366767024
      // 05b: lload 5
      // 05d: invokedynamic t (Ljava/lang/Object;JJ)F bsm=a/Io.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: lload 9
      // 064: dup2_x1
      // 065: pop2
      // 066: bipush 2
      // 067: anewarray 69
      // 06a: dup_x1
      // 06b: swap
      // 06c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 06f: bipush 1
      // 070: swap
      // 071: aastore
      // 072: dup_x2
      // 073: dup_x2
      // 074: pop
      // 075: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 078: bipush 0
      // 079: swap
      // 07a: aastore
      // 07b: ldc2_w -9070874750273093060
      // 07e: lload 5
      // 080: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Io.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: ldc2_w -9070928357015319556
      // 088: lload 5
      // 08a: invokedynamic V (JJ)[I bsm=a/Io.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: aload 0
      // 090: aload 0
      // 091: getfield a/Io.fx La/IW;
      // 094: lload 11
      // 096: bipush 1
      // 097: anewarray 69
      // 09a: dup_x2
      // 09b: dup_x2
      // 09c: pop
      // 09d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a0: bipush 0
      // 0a1: swap
      // 0a2: aastore
      // 0a3: ldc2_w -9070784226876113850
      // 0a6: lload 5
      // 0a8: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/Io.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: aload 0
      // 0ae: getfield a/Io.fx La/IW;
      // 0b1: lload 17
      // 0b3: bipush 1
      // 0b4: anewarray 69
      // 0b7: dup_x2
      // 0b8: dup_x2
      // 0b9: pop
      // 0ba: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0bd: bipush 0
      // 0be: swap
      // 0bf: aastore
      // 0c0: ldc2_w -9070464492531779212
      // 0c3: lload 5
      // 0c5: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/Io.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: fload 3
      // 0cb: fload 4
      // 0cd: invokestatic java/lang/Math.clamp (FFF)F
      // 0d0: lload 7
      // 0d2: dup2_x1
      // 0d3: pop2
      // 0d4: bipush 3
      // 0d5: anewarray 69
      // 0d8: dup_x1
      // 0d9: swap
      // 0da: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0dd: bipush 2
      // 0de: swap
      // 0df: aastore
      // 0e0: dup_x2
      // 0e1: dup_x2
      // 0e2: pop
      // 0e3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e6: bipush 1
      // 0e7: swap
      // 0e8: aastore
      // 0e9: dup_x1
      // 0ea: swap
      // 0eb: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0ee: bipush 0
      // 0ef: swap
      // 0f0: aastore
      // 0f1: ldc2_w -9073684524334049783
      // 0f4: lload 5
      // 0f6: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Io.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: pop
      // 0fc: astore 19
      // 0fe: aload 0
      // 0ff: ldc2_w -9071268104366767024
      // 102: lload 5
      // 104: invokedynamic t (Ljava/lang/Object;JJ)F bsm=a/Io.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: fstore 20
      // 10b: aload 0
      // 10c: fload 1
      // 10d: fload 2
      // 10e: aload 19
      // 110: ifnonnull 1be
      // 113: fload 3
      // 114: fload 4
      // 116: invokespecial a/Ik.I (FFFF)V
      // 119: aload 0
      // 11a: ldc2_w -9071268104366767024
      // 11d: lload 5
      // 11f: invokedynamic t (Ljava/lang/Object;JJ)F bsm=a/Io.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: fload 20
      // 126: fcmpl
      // 127: ifeq 195
      // 12a: goto 138
      // 12d: ldc2_w -9071144121532477162
      // 130: lload 5
      // 132: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Io.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: athrow
      // 138: aload 0
      // 139: getfield a/Io.fx La/IW;
      // 13c: lload 15
      // 13e: bipush 1
      // 13f: anewarray 69
      // 142: dup_x2
      // 143: dup_x2
      // 144: pop
      // 145: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 148: bipush 0
      // 149: swap
      // 14a: aastore
      // 14b: ldc2_w -9072391764882422240
      // 14e: lload 5
      // 150: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Io.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: aload 0
      // 156: getfield a/Io.fx La/IW;
      // 159: aload 0
      // 15a: ldc2_w -9071268104366767024
      // 15d: lload 5
      // 15f: invokedynamic t (Ljava/lang/Object;JJ)F bsm=a/Io.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: lload 9
      // 166: dup2_x1
      // 167: pop2
      // 168: bipush 2
      // 169: anewarray 69
      // 16c: dup_x1
      // 16d: swap
      // 16e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 171: bipush 1
      // 172: swap
      // 173: aastore
      // 174: dup_x2
      // 175: dup_x2
      // 176: pop
      // 177: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 17a: bipush 0
      // 17b: swap
      // 17c: aastore
      // 17d: ldc2_w -9070874750273093060
      // 180: lload 5
      // 182: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Io.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: goto 195
      // 18a: ldc2_w -9071144121532477162
      // 18d: lload 5
      // 18f: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Io.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: athrow
      // 195: aload 0
      // 196: aload 0
      // 197: getfield a/Io.fx La/IW;
      // 19a: lload 11
      // 19c: bipush 1
      // 19d: anewarray 69
      // 1a0: dup_x2
      // 1a1: dup_x2
      // 1a2: pop
      // 1a3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1a6: bipush 0
      // 1a7: swap
      // 1a8: aastore
      // 1a9: ldc2_w -9070784226876113850
      // 1ac: lload 5
      // 1ae: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/Io.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: aload 0
      // 1b4: ldc2_w -9073804724398554940
      // 1b7: lload 5
      // 1b9: invokedynamic t (Ljava/lang/Object;JJ)F bsm=a/Io.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: lload 7
      // 1c0: dup2_x1
      // 1c1: pop2
      // 1c2: bipush 3
      // 1c3: anewarray 69
      // 1c6: dup_x1
      // 1c7: swap
      // 1c8: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1cb: bipush 2
      // 1cc: swap
      // 1cd: aastore
      // 1ce: dup_x2
      // 1cf: dup_x2
      // 1d0: pop
      // 1d1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d4: bipush 1
      // 1d5: swap
      // 1d6: aastore
      // 1d7: dup_x1
      // 1d8: swap
      // 1d9: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1dc: bipush 0
      // 1dd: swap
      // 1de: aastore
      // 1df: ldc2_w -9073684524334049783
      // 1e2: lload 5
      // 1e4: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Io.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: ifeq 242
      // 1ec: aload 0
      // 1ed: fload 1
      // 1ee: aload 19
      // 1f0: ifnonnull 260
      // 1f3: goto 201
      // 1f6: ldc2_w -9071144121532477162
      // 1f9: lload 5
      // 1fb: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Io.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 200: athrow
      // 201: fload 2
      // 202: fload 3
      // 203: fload 4
      // 205: invokespecial a/Ik.I (FFFF)V
      // 208: aload 19
      // 20a: ifnull 195
      // 20d: goto 21b
      // 210: ldc2_w -9071144121532477162
      // 213: lload 5
      // 215: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Io.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21a: athrow
      // 21b: ldc2_w -9070599867930233542
      // 21e: lload 5
      // 220: invokedynamic V (JJ)Z bsm=a/Io.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: ifeq 237
      // 228: bipush 0
      // 229: goto 238
      // 22c: ldc2_w -9071144121532477162
      // 22f: lload 5
      // 231: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Io.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 236: athrow
      // 237: bipush 1
      // 238: ldc2_w -9073731644571471897
      // 23b: lload 5
      // 23d: invokedynamic V (ZJJ)V bsm=a/Io.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 242: aload 0
      // 243: aload 0
      // 244: getfield a/Io.fx La/IW;
      // 247: lload 11
      // 249: bipush 1
      // 24a: anewarray 69
      // 24d: dup_x2
      // 24e: dup_x2
      // 24f: pop
      // 250: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 253: bipush 0
      // 254: swap
      // 255: aastore
      // 256: ldc2_w -9070784226876113850
      // 259: lload 5
      // 25b: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/Io.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 260: ldc2_w -9070698444823685473
      // 263: lload 5
      // 265: invokedynamic t (Ljava/lang/Object;FJJ)V bsm=a/Io.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26a: aload 0
      // 26b: getfield a/Io.fx La/IW;
      // 26e: lload 15
      // 270: bipush 1
      // 271: anewarray 69
      // 274: dup_x2
      // 275: dup_x2
      // 276: pop
      // 277: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 27a: bipush 0
      // 27b: swap
      // 27c: aastore
      // 27d: ldc2_w -9072391764882422240
      // 280: lload 5
      // 282: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Io.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 287: return
      // try (143 -> 158): 159 java/lang/IllegalArgumentException
      // try (148 -> 205): 206 java/lang/IllegalArgumentException
      // try (230 -> 262): 263 java/lang/IllegalArgumentException
      // try (258 -> 273): 274 java/lang/IllegalArgumentException
      // try (278 -> 284): 284 java/lang/IllegalArgumentException
   }

   private boolean y(Object[] var1) {
      long var3 = (Long)var1[1];
      float var5 = (Float)var1[2];
      var3 = db ^ var3;
      long var6 = var3 ^ 122573448450409L;
      long var8 = var3 ^ 100882113817067L;
      IW var10000 = this.fx;
      float var10001 = Math.clamp((Float)var1[0], 0.0F, Math.max(0.0F, h<"t">(this.fx, new Object[]{var8}, -8861317082952073619L, var3) - var5));
      Object[] var10005 = new Object[]{null, null, var6};
      var10005[1] = var5;
      var10005[0] = var10001;
      return h<"t">(var10000, var10005, -8861587440345688444L, var3);
   }

   private static float Z(Object[] param0) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/lang/Float
      // 11: invokevirtual java/lang/Float.floatValue ()F
      // 14: fstore 1
      // 15: pop
      // 16: getstatic a/Io.db J
      // 19: lload 2
      // 1a: lxor
      // 1b: lstore 2
      // 1c: ldc2_w -3240157519200724247
      // 1f: lload 2
      // 20: invokedynamic V (JJ)[I bsm=a/Io.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: astore 4
      // 27: fload 1
      // 28: aload 4
      // 2a: ifnonnull 4d
      // 2d: fconst_0
      // 2e: fcmpl
      // 2f: ifle 65
      // 32: goto 3f
      // 35: ldc2_w -3239810908507062269
      // 38: lload 2
      // 39: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Io.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: fload 1
      // 40: goto 4d
      // 43: ldc2_w -3239810908507062269
      // 46: lload 2
      // 47: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Io.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: aload 4
      // 4f: ifnonnull 7d
      // 52: invokestatic java/lang/Float.isFinite (F)Z
      // 55: ifne 7c
      // 58: goto 65
      // 5b: ldc2_w -3239810908507062269
      // 5e: lload 2
      // 5f: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Io.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: new java/lang/IllegalArgumentException
      // 68: dup
      // 69: aconst_null
      // 6a: fload 1
      // 6b: pop
      // 6c: pop
      // 6d: aconst_null
      // 6e: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 71: athrow
      // 72: ldc2_w -3239810908507062269
      // 75: lload 2
      // 76: invokedynamic V (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Io.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: athrow
      // 7c: fload 1
      // 7d: freturn
      // try (22 -> 28): 29 java/lang/IllegalArgumentException
      // try (25 -> 34): 35 java/lang/IllegalArgumentException
      // try (39 -> 43): 44 java/lang/IllegalArgumentException
      // try (41 -> 57): 57 java/lang/IllegalArgumentException
   }

   static {
      u();
      long var0 = db ^ 95766352395021L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[2];
      int var7 = 0;
      String var6 = "ÈyÏ\u001ekÐë±)\u000b#3ûØñë0bªÝô\u0097¥¶PE\u0013\u00978oÄ\u0016\nIG\\%h1ã îÏbËÇ¹\u008cW\f\u0011¾\u0004|§Y\u0092\u0011\b\u009f_ë&ï¹¸^~ìe[ùB";
      int var8 = "ÈyÏ\u001ekÐë±)\u000b#3ûØñë0bªÝô\u0097¥¶PE\u0013\u00978oÄ\u0016\nIG\\%h1ã îÏbËÇ¹\u008cW\f\u0011¾\u0004|§Y\u0092\u0011\b\u009f_ë&ï¹¸^~ìe[ùB"
         .length();
      char var5 = '(';
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = b(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            eb = var9;
            gb = new ConcurrentHashMap();
            return;
         }

         var5 = var6.charAt(var4);
      }
   }

   private static IllegalArgumentException b(IllegalArgumentException var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 24452;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = gb.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])ib.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            ib.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/Io", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = eb[var5].getBytes("ISO-8859-1");
      String var13 = b(((Cipher)var4[0]).doFinal(var9));
      var10000 = gb.putIfAbsent(var10, var13);
      if (var10000 == null) {
         var10000 = var13;
      }

      return (String)var10000;
   }

   private static String b(int var0, long var1, String var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("b", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Io" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (vb[var4] != null) {
         return var4;
      }

      Object var5 = ub[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 2;
         case 1 -> 7;
         case 2 -> 47;
         case 3 -> 20;
         case 4 -> 9;
         case 5 -> 4;
         case 6 -> 63;
         case 7 -> 43;
         case 8 -> 1;
         case 9 -> 33;
         case 10 -> 42;
         case 11 -> 38;
         case 12 -> 21;
         case 13 -> 17;
         case 14 -> 26;
         case 15 -> 35;
         case 16 -> 13;
         case 17 -> 48;
         case 18 -> 41;
         case 19 -> 8;
         case 20 -> 15;
         case 21 -> 51;
         case 22 -> 30;
         case 23 -> 55;
         case 24 -> 44;
         case 25 -> 62;
         case 26 -> 60;
         case 27 -> 3;
         case 28 -> 40;
         case 29 -> 12;
         case 30 -> 59;
         case 31 -> 27;
         case 32 -> 6;
         case 33 -> 49;
         case 34 -> 53;
         case 35 -> 61;
         case 36 -> 54;
         case 37 -> 45;
         case 38 -> 11;
         case 39 -> 31;
         case 40 -> 19;
         case 41 -> 14;
         case 42 -> 23;
         case 43 -> 39;
         case 44 -> 37;
         case 45 -> 34;
         case 46 -> 28;
         case 47 -> 5;
         case 48 -> 16;
         case 49 -> 46;
         case 50 -> 58;
         case 51 -> 57;
         case 52 -> 29;
         case 53 -> 25;
         case 54 -> 56;
         case 55 -> 36;
         case 56 -> 18;
         case 57 -> 52;
         case 58 -> 10;
         case 59 -> 50;
         case 60 -> 0;
         case 61 -> 24;
         case 62 -> 22;
         default -> 32;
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

      vb[var4] = new String(var13);
      return var4;
   }

   private static void u() {
      ub[0] = "\u0000~P}";
      ub[1] = "\u000f#'\u001b";
      ub[2] = void.class;
      vb[2] = "java/lang/Void";
      ub[3] = float.class;
      vb[3] = "java/lang/Float";
      ub[4] = "_mvq";
      ub[5] = "c\u001b-_\u007fv\u0016;&Pn9w5-[jc\u0003";
      ub[6] = "Tc\u0010\u0019eL!C\u001b\u0016t\u0003@M\u0010\u001dpY4";
      ub[7] = "s\u0001(mm>\u0006!#b|qg/(ix+\u0013";
      ub[8] = "{/K\u0019#Vp ZVDV}+Z\u0019a{c)H\u0015hTe\u000bE\u001bhJe'R\u0016";
      ub[9] = "-tD}";
      ub[10] = "s.";
      ub[11] = "v_@\t4%\u0003\u007fK\u0006%jbq@\r!0\u0016";
      ub[12] = "\u001cX\u0007hlfix\fg})\bv\u0007lys|";
      ub[13] = boolean.class;
      vb[13] = "java/lang/Boolean";
      ub[14] = "wDN\u0011";
      ub[15] = "xPMY9M\rpFV(\u0002l~M],X\u0018";
      ub[16] = "`wE*U\u0000\u0015WN%DOtYE.@\u0015\u0000";
      ub[17] = "\u0015.X6}\u0007`\u000eS9lH\u0001\u0000X2h\u0012u";
      ub[18] = "]:nFg3(\u001aeIv|I\u0014nBr&=";
      ub[19] = "\u001e\u0002\u000fhF}k\"\u0004gW2\n,\u000flSh~";
      ub[20] = "b#Ij<o\u0017\u0003Be- v\rIn)z\u0002";
      ub[21] = "2~%-";
      ub[22] = int.class;
      vb[22] = "java/lang/Integer";
      ub[23] = "t_\u0011bjf\u0001\u007f\u001am{)`q\u0011f\u007fs\u0014";
      ub[24] = "8\u0006n!kOM&e.z\u0000,(n%~ZX";
      ub[25] = "WeG\u0016\u00125\"EL\u0019\u0003zCKG\u0012\u0007 7";
      ub[26] = "\u0007voI\u000b\u0013rVdF\u001a\\\u0013XoM\u001e\u0006g";
      ub[27] = "e+3)\u001eyn$\"f\u007fwe/&<";
      ub[28] = "eOYu2X4\u001cX\u0015\u0002)a\n\u001ad<S$B\u0018,^";
      ub[29] = "\u0010,*;<r\u0016or3\u0002d+p\"-?b\u0015xh8p\u001e\u0012qu-2.\u0015ts{\u0002";
      ub[30] = "?[X/m\u0007n\bYOpv`W\u000fr}Hh\u001d\u001a=\u0001Ge\u001f\u000f6m\u0016;X\u0007O";
      ub[31] = "bRS51h:\u0017A5K+S\u001c[,$*?M\u0005k,SjMX;{cmH^mK";
      ub[32] = "yS7b\u001fJ(\u00006\u0002\u0002;}\u0016ts\u0011A8^v;s";
      ub[33] = "V\t\u00013:\nPJY;\u0004?mU\t%9\u001aS]C0vf\\PA%}\n\r\u000e\u0006-\u0004";
      ub[34] = "Q#Q\u0011\u0011(\u0000pPq\u0017YQ\"\u0016\t\u00114\u0012f\u000bA}gR`\u0011\u001d\u0010$\u0016}Yq";
      ub[35] = "<gk'.G:$3/\u0010@\u0007;c1-W93)$b+>:41 \u001b9?2g\u0010";
      ub[36] = ":\u0000b0;)kScP2X{D6;=)iV<Pn8cSj`i=e\u0005Z";
      ub[37] = "\rN@AGy\u000b\r\u0018Iyu6\u0012HWDi\b\u001a\u0002B\u000b\u0015\u000f\u0013\u001fWI%\b\u0016\u0019\u0001y";
      ub[38] = "1\u0005z\u000b|\u00167F\"\u0003B\u0005\nYr\u001d\u007f\u00064Q8\b0z3X%\u001drJ4]#KB";
      ub[39] = "FX+\u00045,\u001f\ns_\u000b)xV,\u0003:<\u001f\u0000([{P";
      ub[40] = ".r^7p\u000f\u007f!_WE~*7\u001d&~\u0004o\u007f\u001fn\u001cGp)\tg,@u/_W";
      ub[41] = "U=1KB.S~iC|\u001cna9]A>PisH\u000eBTyrC\u001e8\u00111p\u000b|";
      ub[42] = "r^4@32*\u001b&@IiC\u0010<Y&p/Ab\u001e.\t";
      ub[43] = "}\u0019l\u000e!C{Z4\u0006\u001fuFEd\u0018\"SxM.\rm/\u007fD3\u0018/\u001fxA5N\u001f";
      ub[44] = "%\u001eOQ.\t#]\u0017Y\u0010/\u001eBGG-\u0019 J\rRbe$Z\fYr\u001fa\u0012\u000e\u0011\u0010";
      ub[45] = ";\u0006]F\f@=E\u0005N2o\u0000ZUP\u000fP>R\u001fE@,:B\u001eNPV\u007f\n\u001c\u00062";
      ub[46] = "Tt\u0014W\u0006\fBv\b\u001b\u007fz9b\u0016\\@C^t\u001eO\u0004=";
      ub[47] = "k(^_Rtmk\u0006WlAPtVIQdn|\u001c\\\u001e\u0018iu\u0001I\\(np\u0007\u001fl";
      ub[48] = "-h&pAG++~x\u007fJ\u00164.fBW(<ds\r+/5yfO\u001b(0\u007f0\u007f";
      ub[49] = "1GmOu;7\u00045GK1\n\u001beYv+4\u0013/L9W3\u001a2Y{g4\u001f4\u000fK";
      ub[50] = "` 6<Z\u00111s7\\d`?,aaJ^7ft.6Z'g\u007f>L\u001foe7\\";
      ub[51] = "\"=D|OG$~\u001ctqs\u0019aLjLW'i\u0006\u007f\u0003+ `\u001bjA\u001b'e\u001d<q";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = ub[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(vb[var4], false, Io.class.getClassLoader());
            ub[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = h(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = ub[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = vb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = g(var12, var10, var11);
         if (var13 != null) {
            ub[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = h(var14[var15], var10, var11);
               if (var13 != null) {
                  ub[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = n(1919087963367090L, 0L);
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = h(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = ub[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = vb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = g(var23, var10, var15, var13, var14);
         if (var26 != null) {
            ub[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = n(1919087963367090L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = h(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  ub[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = n(1919087963367090L, 0L);
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'N' && var8 != 162 && var8 != 254 && var8 != 223) {
            var11 = p(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)ub[m(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 't') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'V') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)ub[m(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'N') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 162) {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite h(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Io" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
