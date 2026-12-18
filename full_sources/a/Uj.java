package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.function.BooleanSupplier;
import java.util.function.IntSupplier;
import java.util.function.Supplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class Uj {
   private final yT J;
   private final @Nullable Uj t;
   private final List<Vw> U = new ArrayList<>();
   private final List<Uj> s = new ArrayList<>(0);
   private final List<Runnable> e = new ArrayList<>(0);
   private boolean o;
   private static boolean n;
   private static final long a = odd.VY(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] c = new Object[52];
   private static final String[] d = new String[52];

   Uj(yT var1, @Nullable Uj var2) {
      this.J = var1;
      this.t = var2;
   }

   public HO u(boolean var1) {
      long var2 = a ^ 13797141222339L;
      long var4 = var2 ^ 46882671193692L;
      a<"t">(this, new Object[]{var4}, -2449778190895107164L, var2);
      return new HO(this.J, var1);
   }

   public Lu d(int var1) {
      long var2 = a ^ 106471186567071L;
      long var4 = var2 ^ 78040025854464L;
      a<"t">(this, new Object[]{var4}, 4781925528250626040L, var2);
      return new Lu(this.J, var1);
   }

   public L0 Y(float var1) {
      long var2 = a ^ 19517575560826L;
      long var4 = var2 ^ 61502177248229L;
      long var6 = var2 ^ 80429959568861L;
      a<"t">(this, new Object[]{var4}, 3727220152654716445L, var2);
      return new L0(var6, this.J, var1);
   }

   public LA O(int var1) {
      long var2 = a ^ 27653219400049L;
      long var4 = var2 ^ 69309381756142L;
      long var10001 = var2 ^ 120647912900425L;
      int var6 = (int)((var2 ^ 120647912900425L) >>> 32);
      int var7 = (int)((var2 ^ 120647912900425L) << 32 >>> 48);
      int var8 = (int)(var10001 << 48 >>> 48);
      a<"t">(this, new Object[]{var4}, -814388343158564586L, var2);
      return new LA(var6, this.J, (short)var7, var1, var8);
   }

   public <T> L2<T> w(T var1) {
      long var2 = a ^ 84153115889823L;
      long var4 = var2 ^ 117264180423936L;
      a<"t">(this, new Object[]{var4}, 2115816278736597240L, var2);
      return new L2<>(this.J, (T)var1);
   }

   public <T> LM<T> c(int var1) {
      long var2 = a ^ 129586409047579L;
      long var4 = var2 ^ 92309360540548L;
      long var6 = var2 ^ 119703501898224L;
      a<"t">(this, new Object[]{var4}, 5465358806833702524L, var2);
      return new LM<>(var6, this.J, var1);
   }

   public <T> Lv<T> f(VR var1, T var2) {
      long var3 = a ^ 65331175064884L;
      long var5 = var3 ^ 32181187410091L;

      try {
         a<"t">(this, new Object[]{var5}, -3965537873444559533L, var3);
         if (a<"ß">(Objects.requireNonNull(var1, null), -3965611651102342310L, var3) != this.J) {
            throw new IllegalArgumentException((String)null);
         }
      } catch (IllegalArgumentException var7) {
         throw a<"G">(var7, -3966429452304031462L, var3);
      }

      return new Lv<>(this.J, var1, (T)var2);
   }

   public LE i(BooleanSupplier var1, HQ... var2) {
      long var3 = a ^ 31183440194251L;
      long var5 = var3 ^ 64268425090900L;
      long var7 = var3 ^ 135117521932522L;
      a<"t">(this, new Object[]{var5}, 7424381240974838444L, var3);
      Objects.requireNonNull(var1, null);
      LE var9 = new LE(var7, this.J, var1, var2);
      a<"t">(this, new Object[]{a<"t">(var9, new Object[0], 7424460494564373439L, var3)}, 7425212121773413694L, var3);
      return var9;
   }

   public LP i(IntSupplier var1, HQ... var2) {
      long var3 = a ^ 117832463606948L;
      long var5 = var3 ^ 84683323283771L;
      long var7 = (var3 ^ 134107569701198L) >>> 32;
      int var9 = (int)((var3 ^ 134107569701198L) << 32 >>> 32);
      a<"t">(this, new Object[]{var5}, -6239803183978003261L, var3);
      Objects.requireNonNull(var1, null);
      LP var10 = new LP(var7, this.J, var1, var2, var9);
      a<"t">(this, new Object[]{a<"t">(var10, new Object[0], -6240741215468850921L, var3)}, -6240634060478588079L, var3);
      return var10;
   }

   public LJ s(EQ var1, HQ... var2) {
      long var3 = a ^ 137361089868121L;
      long var5 = var3 ^ 99789332171974L;
      long var7 = var3 ^ 1927195184794L;
      a<"t">(this, new Object[]{var5}, -244650310533476034L, var3);
      Objects.requireNonNull(var1, null);
      LJ var9 = new LJ(this.J, var7, var1, var2);
      a<"t">(this, new Object[]{a<"t">(var9, new Object[0], -244223771261098957L, var3)}, -244945196466499924L, var3);
      return var9;
   }

   public <T> Lt<T> K(Supplier<T> var1, HQ... var2) {
      long var3 = a ^ 23102544998677L;
      long var5 = var3 ^ 56269032983690L;
      long var7 = var3 ^ 133162991142475L;
      a<"t">(this, new Object[]{var5}, -4839475992928071310L, var3);
      Objects.requireNonNull(var1, null);
      Lt var9 = new Lt(this.J, var1, var2, var7);
      a<"t">(this, new Object[]{a<"t">(var9, new Object[0], -4840024533222536293L, var3)}, -4839770586938454304L, var3);
      return var9;
   }

   public VR a(Runnable var1, HQ... var2) {
      long var3 = a ^ 120864998599483L;
      long var5 = var3 ^ 83300052588196L;
      long var7 = var3 ^ 20459629302237L;
      a<"t">(this, new Object[]{var5}, -1803477424373003428L, var3);
      Objects.requireNonNull(var1, null);
      VR var9 = new VR(var7, this.J, this, var1, var2, a<"t">(this.J, new Object[0], -1801758656093192807L, var3));
      a<"t">(this, new Object[]{var9}, -1802611221898980146L, var3);
      return var9;
   }

   public VR g(VR var1, Runnable var2, HQ... var3) {
      long var4 = a ^ 90135888815691L;
      long var6 = var4 ^ 131759813925844L;
      long var8 = var4 ^ 51182420827309L;

      try {
         a<"t">(this, new Object[]{var6}, 3137037245364782636L, var4);
         Objects.requireNonNull(var2, null);
         if (!this.U.contains(Objects.requireNonNull(var1, null))) {
            throw new IllegalArgumentException((String)null);
         }
      } catch (IllegalArgumentException var11) {
         throw a<"G">(var11, 3137605950020289125L, var4);
      }

      VR var10 = new VR(var8, this.J, this, var2, var3, a<"t">(var1, new Object[0], 3136072012460575546L, var4));
      a<"t">(var1, 3137161207146654431L, var4);
      a<"t">(this, new Object[]{var10}, 3137859622136240574L, var4);
      return var10;
   }

   public Uj M() {
      long var1 = a ^ 1720295013025L;
      long var3 = var1 ^ 43702715631422L;
      a<"t">(this, new Object[]{var3}, -620741745183581498L, var1);
      Uj var5 = new Uj(this.J, this);
      this.s.add(var5);
      return var5;
   }

   public void U(Runnable var1) {
      long var2 = a ^ 59236931022278L;
      long var4 = var2 ^ 21783830777945L;
      long var6 = var2 ^ 23112452784823L;
      a<"t">(this, new Object[]{var4}, 6919106669133303201L, var2);
      a<"t">(this.J, new Object[]{this, var6, Objects.requireNonNull(var1, null)}, 6918979540846122828L, var2);
   }

   public void B(Runnable var1) {
      long var2 = a ^ 129030874091280L;
      long var4 = var2 ^ 91764294660751L;
      a<"t">(this, new Object[]{var4}, 203746519179554679L, var2);
      this.e.add(Objects.requireNonNull(var1, null));
   }

   public void y() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Uj.a J
      // 003: ldc2_w 57857591629265
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 82429174055310
      // 00d: lxor
      // 00e: lstore 3
      // 00f: dup2
      // 010: ldc2_w 33107052376191
      // 013: lxor
      // 014: lstore 5
      // 016: dup2
      // 017: ldc2_w 28246897604273
      // 01a: lxor
      // 01b: dup2
      // 01c: bipush 32
      // 01e: lushr
      // 01f: l2i
      // 020: istore 7
      // 022: dup2
      // 023: bipush 32
      // 025: lshl
      // 026: bipush 48
      // 028: lushr
      // 029: l2i
      // 02a: istore 8
      // 02c: dup2
      // 02d: bipush 48
      // 02f: lshl
      // 030: bipush 48
      // 032: lushr
      // 033: l2i
      // 034: istore 9
      // 036: pop2
      // 037: pop2
      // 038: ldc2_w 1738278206691635933
      // 03b: lload 1
      // 03c: invokedynamic G (JJ)Z bsm=a/Uj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: istore 10
      // 043: aload 0
      // 044: iload 10
      // 046: ifne 084
      // 049: getfield a/Uj.J La/yT;
      // 04c: lload 5
      // 04e: bipush 1
      // 04f: anewarray 4
      // 052: dup_x2
      // 053: dup_x2
      // 054: pop
      // 055: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 058: bipush 0
      // 059: swap
      // 05a: aastore
      // 05b: ldc2_w 1734017110357865863
      // 05e: lload 1
      // 05f: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Uj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: aload 0
      // 065: getfield a/Uj.o Z
      // 068: ifeq 083
      // 06b: goto 078
      // 06e: ldc2_w 1734280140987085311
      // 071: lload 1
      // 072: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Uj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: athrow
      // 078: return
      // 079: ldc2_w 1734280140987085311
      // 07c: lload 1
      // 07d: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Uj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: athrow
      // 083: aload 0
      // 084: getstatic a/Uj.b J
      // 087: l2i
      // 088: putfield a/Uj.o Z
      // 08b: aconst_null
      // 08c: astore 11
      // 08e: aload 0
      // 08f: getfield a/Uj.s Ljava/util/List;
      // 092: invokeinterface java/util/List.size ()I 1
      // 097: bipush 1
      // 098: isub
      // 099: istore 12
      // 09b: iload 12
      // 09d: iflt 0db
      // 0a0: aload 0
      // 0a1: getfield a/Uj.s Ljava/util/List;
      // 0a4: iload 12
      // 0a6: iload 10
      // 0a8: ifne 1a0
      // 0ab: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0b0: checkcast a/Uj
      // 0b3: ldc2_w 1734871951458520360
      // 0b6: lload 1
      // 0b7: invokedynamic t (Ljava/lang/Object;JJ)V bsm=a/Uj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: goto 0d3
      // 0bf: astore 13
      // 0c1: aload 11
      // 0c3: aload 13
      // 0c5: ldc2_w 1734436963033824261
      // 0c8: lload 1
      // 0c9: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Uj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: checkcast java/lang/RuntimeException
      // 0d1: astore 11
      // 0d3: iinc 12 -1
      // 0d6: iload 10
      // 0d8: ifeq 09b
      // 0db: aload 0
      // 0dc: getfield a/Uj.U Ljava/util/List;
      // 0df: invokeinterface java/util/List.size ()I 1
      // 0e4: bipush 1
      // 0e5: isub
      // 0e6: istore 12
      // 0e8: iload 12
      // 0ea: iflt 136
      // 0ed: aload 0
      // 0ee: getfield a/Uj.U Ljava/util/List;
      // 0f1: iload 12
      // 0f3: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0f8: checkcast a/Vw
      // 0fb: iload 10
      // 0fd: ifne 1a5
      // 100: lload 3
      // 101: bipush 1
      // 102: anewarray 4
      // 105: dup_x2
      // 106: dup_x2
      // 107: pop
      // 108: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10b: bipush 0
      // 10c: swap
      // 10d: aastore
      // 10e: ldc2_w 1733910575278662167
      // 111: lload 1
      // 112: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Uj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: goto 12e
      // 11a: astore 13
      // 11c: aload 11
      // 11e: aload 13
      // 120: ldc2_w 1734436963033824261
      // 123: lload 1
      // 124: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Uj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: checkcast java/lang/RuntimeException
      // 12c: astore 11
      // 12e: iinc 12 -1
      // 131: iload 10
      // 133: ifeq 0e8
      // 136: aload 0
      // 137: getfield a/Uj.U Ljava/util/List;
      // 13a: invokeinterface java/util/List.clear ()V 1
      // 13f: aload 0
      // 140: getfield a/Uj.J La/yT;
      // 143: iload 7
      // 145: aload 0
      // 146: iload 8
      // 148: i2c
      // 149: iload 9
      // 14b: i2s
      // 14c: bipush 4
      // 14d: anewarray 4
      // 150: dup_x1
      // 151: swap
      // 152: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 155: bipush 3
      // 156: swap
      // 157: aastore
      // 158: dup_x1
      // 159: swap
      // 15a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 15d: bipush 2
      // 15e: swap
      // 15f: aastore
      // 160: dup_x1
      // 161: swap
      // 162: bipush 1
      // 163: swap
      // 164: aastore
      // 165: dup_x1
      // 166: swap
      // 167: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 16a: bipush 0
      // 16b: swap
      // 16c: aastore
      // 16d: ldc2_w 1734849826244935691
      // 170: lload 1
      // 171: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Uj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: aload 0
      // 177: getfield a/Uj.e Ljava/util/List;
      // 17a: invokeinterface java/util/List.size ()I 1
      // 17f: bipush 1
      // 180: isub
      // 181: istore 12
      // 183: iload 12
      // 185: iflt 1cc
      // 188: aload 0
      // 189: getfield a/Uj.e Ljava/util/List;
      // 18c: iload 10
      // 18e: ifne 1e2
      // 191: iload 12
      // 193: goto 1a0
      // 196: ldc2_w 1734280140987085311
      // 199: lload 1
      // 19a: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Uj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: athrow
      // 1a0: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 1a5: checkcast java/lang/Runnable
      // 1a8: invokeinterface java/lang/Runnable.run ()V 1
      // 1ad: goto 1c4
      // 1b0: astore 13
      // 1b2: aload 11
      // 1b4: aload 13
      // 1b6: ldc2_w 1734436963033824261
      // 1b9: lload 1
      // 1ba: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Uj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf: checkcast java/lang/RuntimeException
      // 1c2: astore 11
      // 1c4: iinc 12 -1
      // 1c7: iload 10
      // 1c9: ifeq 183
      // 1cc: aload 0
      // 1cd: iload 10
      // 1cf: ifne 225
      // 1d2: getfield a/Uj.e Ljava/util/List;
      // 1d5: goto 1e2
      // 1d8: ldc2_w 1734280140987085311
      // 1db: lload 1
      // 1dc: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Uj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: athrow
      // 1e2: invokeinterface java/util/List.clear ()V 1
      // 1e7: aload 0
      // 1e8: getfield a/Uj.t La/Uj;
      // 1eb: ifnull 217
      // 1ee: aload 0
      // 1ef: getfield a/Uj.t La/Uj;
      // 1f2: aload 0
      // 1f3: bipush 1
      // 1f4: anewarray 4
      // 1f7: dup_x1
      // 1f8: swap
      // 1f9: bipush 0
      // 1fa: swap
      // 1fb: aastore
      // 1fc: ldc2_w 1734946099539973644
      // 1ff: lload 1
      // 200: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Uj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 205: iload 10
      // 207: ifeq 23b
      // 20a: goto 217
      // 20d: ldc2_w 1734280140987085311
      // 210: lload 1
      // 211: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Uj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 216: athrow
      // 217: aload 0
      // 218: goto 225
      // 21b: ldc2_w 1734280140987085311
      // 21e: lload 1
      // 21f: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Uj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 224: athrow
      // 225: getfield a/Uj.J La/yT;
      // 228: aload 0
      // 229: bipush 1
      // 22a: anewarray 4
      // 22d: dup_x1
      // 22e: swap
      // 22f: bipush 0
      // 230: swap
      // 231: aastore
      // 232: ldc2_w 1734057987752409322
      // 235: lload 1
      // 236: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Uj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23b: aload 11
      // 23d: iload 10
      // 23f: ifne 254
      // 242: ifnull 255
      // 245: goto 252
      // 248: ldc2_w 1734280140987085311
      // 24b: lload 1
      // 24c: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Uj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 251: athrow
      // 252: aload 11
      // 254: athrow
      // 255: return
      // try (44 -> 67): 67 java/lang/RuntimeException
      // try (41 -> 61): 62 java/lang/RuntimeException
      // try (85 -> 95): 96 java/lang/RuntimeException
      // try (115 -> 135): 136 java/lang/RuntimeException
      // try (194 -> 199): 200 java/lang/RuntimeException
      // try (194 -> 207): 208 java/lang/RuntimeException
      // try (219 -> 223): 224 java/lang/RuntimeException
      // try (228 -> 247): 248 java/lang/RuntimeException
      // try (232 -> 253): 254 java/lang/RuntimeException
      // try (270 -> 274): 275 java/lang/RuntimeException
   }

   public boolean z() {
      return this.o;
   }

   void K(Object[] var1) {
      this.U.remove(var1[0]);
   }

   private void t(Object[] var1) {
      this.s.remove(var1[0]);
   }

   private void z(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 24789485707374L;

      try {
         a<"t">(this.J, new Object[]{var4}, -174589089895258077L, var2);
         if (this.o) {
            throw new IllegalStateException((String)null);
         }
      } catch (IllegalArgumentException var6) {
         throw a<"G">(var6, -173899424658992008L, var2);
      }
   }

   private void X(Object[] var1) {
      this.U.add((Vw)var1[0]);
   }

   public static void x(boolean var0) {
      n = var0;
   }

   public static boolean e() {
      return n;
   }

   public static boolean n() {
      boolean var0 = e();
      return !var0;
   }

   static {
      long var5 = a ^ 79126310529108L;
      a();
      if (a<"G">(-1901950908808589480L, var5)) {
         a<"G">(true, -1904694766697457308L, var5);
      }

      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -6853497386016084276L;
      byte[] var4 = var0.doFinal(
         new byte[]{
            (byte)(var2 >>> 56),
            (byte)(var2 >>> 48),
            (byte)(var2 >>> 40),
            (byte)(var2 >>> 32),
            (byte)(var2 >>> 24),
            (byte)(var2 >>> 16),
            (byte)(var2 >>> 8),
            (byte)var2
         }
      );
      long var7 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      byte var10001 = -1;
      b = var7;
   }

   private static RuntimeException a(RuntimeException var0) {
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
         case 0 -> 42;
         case 1 -> 9;
         case 2 -> 53;
         case 3 -> 60;
         case 4 -> 18;
         case 5 -> 39;
         case 6 -> 25;
         case 7 -> 17;
         case 8 -> 6;
         case 9 -> 24;
         case 10 -> 58;
         case 11 -> 11;
         case 12 -> 14;
         case 13 -> 1;
         case 14 -> 29;
         case 15 -> 61;
         case 16 -> 35;
         case 17 -> 30;
         case 18 -> 21;
         case 19 -> 13;
         case 20 -> 10;
         case 21 -> 20;
         case 22 -> 51;
         case 23 -> 31;
         case 24 -> 26;
         case 25 -> 37;
         case 26 -> 5;
         case 27 -> 22;
         case 28 -> 8;
         case 29 -> 62;
         case 30 -> 7;
         case 31 -> 33;
         case 32 -> 40;
         case 33 -> 54;
         case 34 -> 36;
         case 35 -> 46;
         case 36 -> 41;
         case 37 -> 23;
         case 38 -> 4;
         case 39 -> 15;
         case 40 -> 28;
         case 41 -> 59;
         case 42 -> 27;
         case 43 -> 57;
         case 44 -> 47;
         case 45 -> 12;
         case 46 -> 44;
         case 47 -> 32;
         case 48 -> 50;
         case 49 -> 63;
         case 50 -> 34;
         case 51 -> 43;
         case 52 -> 2;
         case 53 -> 16;
         case 54 -> 45;
         case 55 -> 49;
         case 56 -> 19;
         case 57 -> 0;
         case 58 -> 3;
         case 59 -> 52;
         case 60 -> 55;
         case 61 -> 48;
         case 62 -> 56;
         default -> 38;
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
      c[0] = "JQh-";
      c[1] = "\u0015C`\u0016\u0007c`ck\u0019\u0016,\u0001m`\u0012\u0012vu";
      c[2] = void.class;
      d[2] = "java/lang/Void";
      c[3] = boolean.class;
      d[3] = "java/lang/Boolean";
      c[4] = "-oKA";
      c[5] = "b=\u0019\u0010\u000f.\u0017\u001d\u0012\u001f\u001eav\u0013\u0019\u0014\u001a;\u0002";
      c[6] = "R-bP";
      c[7] = "ME[,*&8eP#;iYk[(?3-";
      c[8] = "T\u0018\u001d\u0013[p!8\u0016\u001cJ?@6\u001d\u0017Ne4";
      c[9] = "\u000fmc+rX\u0004brd\u000eA\u000bx|'9q\u001dop:(]\nb";
      c[10] = "5gan";
      c[11] = "K`a\u0013_\u001f@op\\%\u001bSn`\u0013\u0013\u001fD";
      c[12] = "gV=\u0005C>\u0012v6\nRqsx=\u0001V+\u0007";
      c[13] = "\u001fa\u007f\u000e>sjAt\u0001/<\u000bO\u007f\n+f\u007f";
      c[14] = "d\u000fLp7T\u0011/G\u007f&\u001bp!Lt\"A\u0004";
      c[15] = "\u0000*\r++\u007fu\n\u0006$:0\u0014\u0004\r/>j`";
      c[16] = long.class;
      d[16] = "java/lang/Long";
      c[17] = "2qXY";
      c[18] = "o\u0004\u0011&\u0012\u000f\u001a$\u001a)\u0003@{*\u0011\"\u0007\u001a\u000f";
      c[19] = "$W\to";
      c[20] = "@s~T";
      c[21] = "\u0005!`\u00189^p\u0001k\u0017(\u0011\u0011\u000f`\u001c,Ke";
      c[22] = "y0Bz^h\f\u0010IuO'm\u001eB~K}\u0019";
      c[23] = "r:\u0004rAm\u0007\u001a\u000f}P\"f\u0014\u0004vTx\u0012";
      c[24] = "P\u001dGJ";
      c[25] = "`uT\u001bj\u001c\u0015U_\u0014{St[T\u001f\u007f\t\u0000";
      c[26] = "|?\u0014&";
      c[27] = "yD\u0002Q\u007fp\fd\t^n?mj\u0002Uje\u0019";
      c[28] = "\n0\f\"Jr\u007f\u0010\u0007-[=\u001e\u001e\f&_gj";
      c[29] = "NVd*Q|EYue0rNRq?";
      c[30] = "\"\r\u0015.\bF6\u0005\u001a`5[N\u0006\u001c:\u0005P6\u001f\u0017g\u0005<$\u000eF'V_ TC?5";
      c[31] = "\u001b\rH5M \u0007GZ\u0005K\u001dB\u001f\bk\u0017w\u0011\u000eLn-";
      c[32] = "KW\u0001M;jNX\u000f\fJ_pX\u001fYzb\bA\u0014\u0004z\u000eIZ\u001fM%s\u0013\u0003ARJ";
      c[33] = "\u001a\u001f>\u0003U|H\u001e.JeQ&\u00105\u0014Ul^\t>IU\u0000\u001f\u00125\u0000\n}EKk\u001fe";
      c[34] = "\u001d\u000bnQ{Q\u001b\u0014g\u0014B{w\u0016`NrG\u000f\u000fk\u0013r+K\u0019kYrW\u0019\u0018{\u0010B";
      c[35] = "\u0007I8xsW\u0002F69\u0002P<F&l2_D_-123\u0005D&xmN_\u001dxg\u0002";
      c[36] = "\u001f\u000b^Av\u0007\u0003ALq\u007f:B\u0010[\u0010n\u0002\u0000AH\u001e\u0016\u0004\u001c\n@\t.FM\u0019Nq";
      c[37] = "Wj\u000e_#?\u0006}\u001d\u0005\u0019\u0015:f\r\u000b)?B\u007f\u0006V)S\u0006i\u0006\u001c)/Th\u0016U\u0019";
      c[38] = "n<<<r/7`1?LkQ6h57u4t}+4\u0011aod+(t#zz(L!8cz4)c-}yP";
      c[39] = "\u0006;\u001d\u00149\u001c\u001aq\u000f$\t!\u0007 \u0007\u00145Y\u001e+Z\u0014Y\u0018\u0005 \u0013K$B\\~\f$";
      c[40] = "pk\u0000X<kdc\u000f\u0016\u0001~\u001c9\u0004Wp`x<\u000bY1";
      c[41] = ".\u0001-- B+\u000e#lQC\u0015\u000e39aJm\u00178da&,\f3->[vUm2Q";
      c[42] = "\u0005/S el\u0001q\u0017#\u0001oes\u000f 1y\u001dj\u0004}1\u0015Y|\u000471i\u000b}\u0014~\u0001";
      c[43] = "50P\u0019CK)zB)Qv4+J\u0019O\u000e- \u0017\u0019#O6+^F^\u0015ouA)";
      c[44] = "p`\r2\u007f\u0005uo\u0003s\u000e1Ko\u0013&>\r3v\u0018{>arm\u00132a\u001c(4M-\u000e";
      c[45] = "p\f\u0000phJd\u0004\u000f>US\u001c\\\ta$_a\u0006P?;0";
      c[46] = "3y|_iL/3nouq2bf_e\t+i;_\tH0br\u0000t\u0012i<mo";
      c[47] = "F\u0003\n}\u001eIZI\u0018M\u000ft\u001c\u0018\u0015<\u0011\tFAK#~";
      c[48] = ";\u007f3#\u0010M'5!\u0013\u0000pbms}J\u001a1|7xpI8d=|\r\u0013a:\"\u0013";
      c[49] = "mCzfShs\u0002zn!A\f\u0018vd\u0011\u007ft\u0001}9\u0011\u00130\u0017}s\u0011ob\u0016m:!";
      c[50] = "\u000ey\u0019c^T\u000bv\u0017\"/i5v\u0007w\u001f\\Mo\f*\u001f0\ft\u0007c@MV-Y|/";
      c[51] = "!*<BJ\u0004$%2\u0003;;\u001a%\"V\u000b\fb<)\u000b\u000b`p-xKX\u0003tw}S;";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, Uj.class.getClassLoader());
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
            var12 = b(2064628172966308L, 0L);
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
            var23 = b(2064628172966308L, 0L);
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
            var23 = b(2064628172966308L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 223 && var8 != 238 && var8 != 235 && var8 != 'l') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 't') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'G') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 223) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 238) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 235) {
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
         throw new RuntimeException("a/Uj" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
