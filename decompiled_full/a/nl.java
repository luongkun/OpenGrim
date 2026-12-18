package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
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
import org.jspecify.annotations.Nullable;

public class nl {
   private static final int o;
   private static final C0J[] u;
   private static final f7[] e;
   private static final long[] E;
   private static final ThreadLocal<ArrayDeque<pv>> Y;
   private final cP w;
   private final Runnable n;
   private final Runnable T;
   private final Runnable Z;
   private C0J[] y;
   private f7[] G;
   private long[] V;
   private @Nullable pv v;
   private int z;
   private int J;
   private int H;
   private int F;
   private static final long a = odd.CO(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map f;
   private static final Object[] g = new Object[56];
   private static final String[] h = new String[56];

   public nl(cP var1) {
      long var2 = a ^ 132895501302047L;
      long var4 = (var2 ^ 79289777454238L) >>> 32;
      int var6 = (int)((var2 ^ 79289777454238L) << 32 >>> 32);
      long var7 = var2 ^ 3657091970532L;
      long var9 = var2 ^ 114754966626258L;
      super();
      this.n = this::o;
      this.T = this::E;
      this.Z = this::u;
      this.y = u;
      this.G = e;
      this.V = E;
      this.w = Objects.requireNonNull(var1, null);
   }

   public nl u(C0J var1) {
      long var2 = a ^ 68952914240440L;
      long var4 = var2 ^ 27499696883080L;
      Object[] var10005 = new Object[]{null, null, var4};
      var10005[1] = 0L;
      var10005[0] = var1;
      return b<"£">(this, var10005, 7488260439974955702L, var2);
   }

   nl G(Object[] param1) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 5
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 3
      // 016: dup
      // 017: bipush 0
      // 018: aaload
      // 019: checkcast a/C0J
      // 01c: astore 2
      // 01d: pop
      // 01e: getstatic a/nl.a J
      // 021: lload 5
      // 023: lxor
      // 024: lstore 5
      // 026: lload 5
      // 028: dup2
      // 029: ldc2_w 92952382937171
      // 02c: lxor
      // 02d: lstore 7
      // 02f: pop2
      // 030: ldc2_w -6468816175219877265
      // 033: lload 5
      // 035: invokedynamic ì (JJ)[La/AY; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: astore 9
      // 03c: aload 0
      // 03d: aload 9
      // 03f: ifnull 142
      // 042: getfield a/nl.z I
      // 045: aload 0
      // 046: getfield a/nl.y [La/C0J;
      // 049: arraylength
      // 04a: if_icmpne 0fe
      // 04d: goto 05b
      // 050: ldc2_w -6469764767374902566
      // 053: lload 5
      // 055: invokedynamic ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: athrow
      // 05b: aload 0
      // 05c: aload 9
      // 05e: ifnull 0c8
      // 061: goto 06f
      // 064: ldc2_w -6469764767374902566
      // 067: lload 5
      // 069: invokedynamic ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: athrow
      // 06f: getfield a/nl.v La/pv;
      // 072: ifnonnull 0b9
      // 075: goto 083
      // 078: ldc2_w -6469764767374902566
      // 07b: lload 5
      // 07d: invokedynamic ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: athrow
      // 083: aload 0
      // 084: lload 5
      // 086: ldc2_w -7074965974349204646
      // 089: lcmp
      // 08a: ifle 134
      // 08d: lload 7
      // 08f: bipush 1
      // 090: anewarray 4
      // 093: dup_x2
      // 094: dup_x2
      // 095: pop
      // 096: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 099: bipush 0
      // 09a: swap
      // 09b: aastore
      // 09c: ldc2_w -6469663065017699521
      // 09f: lload 5
      // 0a1: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: aload 9
      // 0a8: ifnonnull 0fe
      // 0ab: goto 0b9
      // 0ae: ldc2_w -6469764767374902566
      // 0b1: lload 5
      // 0b3: invokedynamic ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: athrow
      // 0b9: aload 0
      // 0ba: goto 0c8
      // 0bd: ldc2_w -6469764767374902566
      // 0c0: lload 5
      // 0c2: invokedynamic ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: athrow
      // 0c8: getfield a/nl.z I
      // 0cb: bipush 2
      // 0cc: invokestatic java/lang/Math.multiplyExact (II)I
      // 0cf: istore 10
      // 0d1: aload 0
      // 0d2: aload 0
      // 0d3: getfield a/nl.y [La/C0J;
      // 0d6: iload 10
      // 0d8: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
      // 0db: checkcast [La/C0J;
      // 0de: putfield a/nl.y [La/C0J;
      // 0e1: aload 0
      // 0e2: aload 0
      // 0e3: getfield a/nl.G [La/f7;
      // 0e6: iload 10
      // 0e8: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
      // 0eb: checkcast [La/f7;
      // 0ee: putfield a/nl.G [La/f7;
      // 0f1: aload 0
      // 0f2: aload 0
      // 0f3: getfield a/nl.V [J
      // 0f6: iload 10
      // 0f8: invokestatic java/util/Arrays.copyOf ([JI)[J
      // 0fb: putfield a/nl.V [J
      // 0fe: aload 0
      // 0ff: getfield a/nl.y [La/C0J;
      // 102: aload 0
      // 103: getfield a/nl.z I
      // 106: aload 2
      // 107: aastore
      // 108: aload 0
      // 109: getfield a/nl.G [La/f7;
      // 10c: aload 0
      // 10d: getfield a/nl.z I
      // 110: aload 0
      // 111: getfield a/nl.w La/cP;
      // 114: ldc2_w -6467907675984000314
      // 117: lload 5
      // 119: invokedynamic £ (Ljava/lang/Object;JJ)La/f7; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: aastore
      // 11f: aload 0
      // 120: getfield a/nl.V [J
      // 123: aload 0
      // 124: getfield a/nl.z I
      // 127: lload 3
      // 128: lastore
      // 129: aload 0
      // 12a: dup
      // 12b: getfield a/nl.z I
      // 12e: bipush 1
      // 12f: iadd
      // 130: putfield a/nl.z I
      // 133: aload 0
      // 134: getfield a/nl.w La/cP;
      // 137: ldc2_w -6468330432659569879
      // 13a: lload 5
      // 13c: invokedynamic £ (Ljava/lang/Object;JJ)V bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: aload 0
      // 142: ldc2_w -6469267937357303918
      // 145: lload 5
      // 147: invokedynamic ì (JJ)Z bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: lconst_0
      // 14d: lload 5
      // 14f: lcmp
      // 150: ifge 157
      // 153: ifeq 172
      // 156: bipush 1
      // 157: anewarray 208
      // 15a: ldc2_w -6468270275795333327
      // 15d: lload 5
      // 15f: invokedynamic ì (Ljava/lang/Object;JJ)V bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: goto 172
      // 167: ldc2_w -6469764767374902566
      // 16a: lload 5
      // 16c: invokedynamic ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: athrow
      // 172: areturn
      // try (33 -> 41): 42 a/Pl
      // try (36 -> 49): 50 a/Pl
      // try (46 -> 56): 57 a/Pl
      // try (54 -> 81): 82 a/Pl
      // try (61 -> 87): 88 a/Pl
      // try (150 -> 163): 164 a/Pl
   }

   public boolean Y() {
      long var1 = a ^ 80401855415658L;
      AY[] var3 = b<"ì">(-4521826496275104406L, var1);

      try {
         if (var3 == null) {
            return (boolean)this.z;
         }

         if (this.z == 0) {
            return true;
         }
      } catch (Pl var4) {
         throw b<"ì">(var4, -4525031253469913633L, var1);
      }

      return false;
   }

   public void C() {
      long var1 = a ^ 97324832758261L;
      long var3 = var1 ^ 78489319383769L;
      Arrays.fill(this.y, 0, this.z, null);
      Arrays.fill(this.G, 0, this.z, null);
      this.z = a<"l">(31565, 1701669153097366323L ^ var1);
      b<"£">(this, new Object[]{var3}, 6748580753643265331L, var1);
   }

   public void g() {
      long var1 = a ^ 68483962015455L;
      this.J++;

      try {
         b<"£">(this.w, this.n, 5371635828369018040L, var1);
      } finally {
         this.J--;
         b<"£">(this, 5372177460256206621L, var1);
      }
   }

   private void p(Object[] param1) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/nl.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 31832040942403
      // 17: lxor
      // 18: lstore 4
      // 1a: pop2
      // 1b: ldc2_w 8806231467798627939
      // 1e: lload 2
      // 1f: invokedynamic ì (JJ)[La/AY; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: astore 6
      // 26: getstatic a/nl.I Z
      // 29: aload 6
      // 2b: ifnull 61
      // 2e: ifne 82
      // 31: goto 3e
      // 34: ldc2_w 8807604986309584598
      // 37: lload 2
      // 38: invokedynamic ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: aload 0
      // 3f: aload 6
      // 41: ifnull 8e
      // 44: goto 51
      // 47: ldc2_w 8807604986309584598
      // 4a: lload 2
      // 4b: invokedynamic ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: getfield a/nl.z I
      // 54: goto 61
      // 57: ldc2_w 8807604986309584598
      // 5a: lload 2
      // 5b: invokedynamic ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: ifeq 82
      // 64: new java/lang/AssertionError
      // 67: dup
      // 68: aload 0
      // 69: getfield a/nl.z I
      // 6c: getstatic a/nl.b Ljava/lang/String;
      // 6f: invokedynamic makeConcatWithConstants (ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 74: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 77: athrow
      // 78: ldc2_w 8807604986309584598
      // 7b: lload 2
      // 7c: invokedynamic ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: athrow
      // 82: getstatic a/nl.Y Ljava/lang/ThreadLocal;
      // 85: invokevirtual java/lang/ThreadLocal.get ()Ljava/lang/Object;
      // 88: checkcast java/util/ArrayDeque
      // 8b: invokevirtual java/util/ArrayDeque.poll ()Ljava/lang/Object;
      // 8e: checkcast a/pv
      // 91: astore 7
      // 93: aload 7
      // 95: aload 6
      // 97: ifnull ac
      // 9a: ifnull af
      // 9d: goto aa
      // a0: ldc2_w 8807604986309584598
      // a3: lload 2
      // a4: invokedynamic ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a9: athrow
      // aa: aload 7
      // ac: goto b8
      // af: new a/pv
      // b2: dup
      // b3: lload 4
      // b5: invokespecial a/pv.<init> (J)V
      // b8: astore 8
      // ba: aload 0
      // bb: aload 8
      // bd: ldc2_w 8806000957703800655
      // c0: lload 2
      // c1: invokedynamic f (Ljava/lang/Object;JJ)[La/C0J; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c6: putfield a/nl.y [La/C0J;
      // c9: aload 0
      // ca: aload 8
      // cc: ldc2_w 8804609016616463843
      // cf: lload 2
      // d0: invokedynamic f (Ljava/lang/Object;JJ)[La/f7; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d5: putfield a/nl.G [La/f7;
      // d8: aload 0
      // d9: aload 8
      // db: ldc2_w 8806527980408921535
      // de: lload 2
      // df: invokedynamic f (Ljava/lang/Object;JJ)[J bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e4: putfield a/nl.V [J
      // e7: aload 0
      // e8: aload 8
      // ea: putfield a/nl.v La/pv;
      // ed: return
      // try (22 -> 26): 27 a/Pl
      // try (25 -> 34): 35 a/Pl
      // try (31 -> 40): 41 a/Pl
      // try (45 -> 54): 54 a/Pl
      // try (64 -> 68): 69 a/Pl
   }

   private void Y(Object[] param1) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/nl.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -4961245348501797005
      // 15: lload 2
      // 16: invokedynamic ì (JJ)[La/AY; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 0
      // 1c: getfield a/nl.v La/pv;
      // 1f: astore 5
      // 21: astore 4
      // 23: aload 5
      // 25: ifnull 4e
      // 28: aload 0
      // 29: aload 4
      // 2b: ifnull a6
      // 2e: goto 3b
      // 31: ldc2_w -4959871204634794042
      // 34: lload 2
      // 35: invokedynamic ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: getfield a/nl.J I
      // 3e: ifle 59
      // 41: goto 4e
      // 44: ldc2_w -4959871204634794042
      // 47: lload 2
      // 48: invokedynamic ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: return
      // 4f: ldc2_w -4959871204634794042
      // 52: lload 2
      // 53: invokedynamic ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: aload 5
      // 5b: aload 0
      // 5c: getfield a/nl.y [La/C0J;
      // 5f: ldc2_w -4961512899960666529
      // 62: lload 2
      // 63: invokedynamic ß (Ljava/lang/Object;[La/C0J;JJ)V bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: aload 5
      // 6a: aload 0
      // 6b: getfield a/nl.G [La/f7;
      // 6e: ldc2_w -4962869789482750733
      // 71: lload 2
      // 72: invokedynamic ß (Ljava/lang/Object;[La/f7;JJ)V bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: aload 5
      // 79: aload 0
      // 7a: getfield a/nl.V [J
      // 7d: ldc2_w -4960983326384776017
      // 80: lload 2
      // 81: invokedynamic ß (Ljava/lang/Object;[JJJ)V bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: aload 0
      // 87: getstatic a/nl.u [La/C0J;
      // 8a: putfield a/nl.y [La/C0J;
      // 8d: aload 0
      // 8e: getstatic a/nl.e [La/f7;
      // 91: putfield a/nl.G [La/f7;
      // 94: aload 0
      // 95: getstatic a/nl.E [J
      // 98: putfield a/nl.V [J
      // 9b: aload 0
      // 9c: aconst_null
      // 9d: putfield a/nl.v La/pv;
      // a0: getstatic a/nl.Y Ljava/lang/ThreadLocal;
      // a3: invokevirtual java/lang/ThreadLocal.get ()Ljava/lang/Object;
      // a6: checkcast java/util/ArrayDeque
      // a9: aload 5
      // ab: invokevirtual java/util/ArrayDeque.push (Ljava/lang/Object;)V
      // ae: return
      // try (19 -> 24): 25 a/Pl
      // try (21 -> 31): 32 a/Pl
      // try (29 -> 37): 37 a/Pl
   }

   private void o(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/nl.a J
      // 003: lload 1
      // 004: lxor
      // 005: lstore 1
      // 006: lload 1
      // 007: dup2
      // 008: ldc2_w 107248708509783
      // 00b: lxor
      // 00c: lstore 3
      // 00d: dup2
      // 00e: ldc2_w 53126875514709
      // 011: lxor
      // 012: lstore 5
      // 014: dup2
      // 015: ldc2_w 89252156717436
      // 018: lxor
      // 019: lstore 7
      // 01b: pop2
      // 01c: ldc2_w 2794222722514180754
      // 01f: lload 1
      // 020: invokedynamic ì (JJ)[La/AY; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 025: aload 0
      // 026: getfield a/nl.z I
      // 029: istore 10
      // 02b: bipush 0
      // 02c: istore 11
      // 02e: astore 9
      // 030: iload 11
      // 032: iload 10
      // 034: if_icmpge 1ad
      // 037: aload 0
      // 038: getfield a/nl.y [La/C0J;
      // 03b: iload 11
      // 03d: aaload
      // 03e: astore 12
      // 040: aload 9
      // 042: ifnull 1a5
      // 045: aload 12
      // 047: instanceof a/CP7
      // 04a: ifeq 155
      // 04d: goto 05a
      // 050: ldc2_w 2795591928785697319
      // 053: lload 1
      // 054: invokedynamic ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: athrow
      // 05a: aload 12
      // 05c: checkcast a/CP7
      // 05f: astore 13
      // 061: aload 9
      // 063: ifnull 1a5
      // 066: aload 13
      // 068: ldc2_w 2792253544701285368
      // 06b: lload 1
      // 06c: invokedynamic £ (Ljava/lang/Object;JJ)La/vn; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: ldc2_w 2794297826543276918
      // 074: lload 1
      // 075: invokedynamic £ (Ljava/lang/Object;JJ)Z bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: ifeq 155
      // 07d: goto 08a
      // 080: ldc2_w 2795591928785697319
      // 083: lload 1
      // 084: invokedynamic ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: athrow
      // 08a: iload 11
      // 08c: bipush 1
      // 08d: iadd
      // 08e: istore 14
      // 090: iload 14
      // 092: iload 10
      // 094: if_icmpge 113
      // 097: aload 0
      // 098: aload 9
      // 09a: lconst_0
      // 09b: lload 1
      // 09c: lcmp
      // 09d: ifge 13d
      // 0a0: ifnull 114
      // 0a3: iload 11
      // 0a5: aload 9
      // 0a7: ifnull 165
      // 0aa: goto 0b7
      // 0ad: ldc2_w 2795591928785697319
      // 0b0: lload 1
      // 0b1: invokedynamic ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: athrow
      // 0b7: aload 13
      // 0b9: lload 5
      // 0bb: iload 14
      // 0bd: bipush 4
      // 0be: anewarray 4
      // 0c1: dup_x1
      // 0c2: swap
      // 0c3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c6: bipush 3
      // 0c7: swap
      // 0c8: aastore
      // 0c9: dup_x2
      // 0ca: dup_x2
      // 0cb: pop
      // 0cc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0cf: bipush 2
      // 0d0: swap
      // 0d1: aastore
      // 0d2: dup_x1
      // 0d3: swap
      // 0d4: bipush 1
      // 0d5: swap
      // 0d6: aastore
      // 0d7: dup_x1
      // 0d8: swap
      // 0d9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0dc: bipush 0
      // 0dd: swap
      // 0de: aastore
      // 0df: ldc2_w 2795183977154744179
      // 0e2: lload 1
      // 0e3: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: ifeq 113
      // 0eb: goto 0f8
      // 0ee: ldc2_w 2795591928785697319
      // 0f1: lload 1
      // 0f2: invokedynamic ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: athrow
      // 0f8: iinc 14 1
      // 0fb: aload 9
      // 0fd: ifnonnull 090
      // 100: lload 1
      // 101: lconst_1
      // 102: lcmp
      // 103: ifle 146
      // 106: goto 113
      // 109: ldc2_w 2795591928785697319
      // 10c: lload 1
      // 10d: invokedynamic ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: athrow
      // 113: aload 0
      // 114: aload 13
      // 116: iload 11
      // 118: lload 3
      // 119: iload 14
      // 11b: bipush 4
      // 11c: anewarray 4
      // 11f: dup_x1
      // 120: swap
      // 121: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 124: bipush 3
      // 125: swap
      // 126: aastore
      // 127: dup_x2
      // 128: dup_x2
      // 129: pop
      // 12a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 12d: bipush 2
      // 12e: swap
      // 12f: aastore
      // 130: dup_x1
      // 131: swap
      // 132: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 135: bipush 1
      // 136: swap
      // 137: aastore
      // 138: dup_x1
      // 139: swap
      // 13a: bipush 0
      // 13b: swap
      // 13c: aastore
      // 13d: ldc2_w 2795538885535433659
      // 140: lload 1
      // 141: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: aload 9
      // 148: lload 1
      // 149: lconst_0
      // 14a: lcmp
      // 14b: iflt 1aa
      // 14e: iload 14
      // 150: istore 11
      // 152: ifnonnull 1a8
      // 155: aload 0
      // 156: iload 11
      // 158: goto 165
      // 15b: ldc2_w 2795591928785697319
      // 15e: lload 1
      // 15f: invokedynamic ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: athrow
      // 165: putfield a/nl.H I
      // 168: aload 0
      // 169: aload 0
      // 16a: getfield a/nl.G [La/f7;
      // 16d: iload 11
      // 16f: aaload
      // 170: aload 12
      // 172: instanceof a/CPG
      // 175: lload 7
      // 177: dup2_x1
      // 178: pop2
      // 179: aload 0
      // 17a: getfield a/nl.T Ljava/lang/Runnable;
      // 17d: bipush 4
      // 17e: anewarray 4
      // 181: dup_x1
      // 182: swap
      // 183: bipush 3
      // 184: swap
      // 185: aastore
      // 186: dup_x1
      // 187: swap
      // 188: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 18b: bipush 2
      // 18c: swap
      // 18d: aastore
      // 18e: dup_x2
      // 18f: dup_x2
      // 190: pop
      // 191: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 194: bipush 1
      // 195: swap
      // 196: aastore
      // 197: dup_x1
      // 198: swap
      // 199: bipush 0
      // 19a: swap
      // 19b: aastore
      // 19c: ldc2_w 2793760756647280859
      // 19f: lload 1
      // 1a0: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: iinc 11 1
      // 1a8: aload 9
      // 1aa: ifnonnull 030
      // 1ad: return
      // try (35 -> 40): 41 a/Pl
      // try (48 -> 58): 59 a/Pl
      // try (70 -> 80): 81 a/Pl
      // try (77 -> 118): 119 a/Pl
      // try (85 -> 126): 131 a/Pl
      // try (176 -> 179): 180 a/Pl
   }

   private boolean W(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 6
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast java/lang/Integer
      // 012: invokevirtual java/lang/Integer.intValue ()I
      // 015: istore 5
      // 017: dup
      // 018: bipush 2
      // 019: aaload
      // 01a: checkcast java/lang/Long
      // 01d: invokevirtual java/lang/Long.longValue ()J
      // 020: lstore 2
      // 021: dup
      // 022: bipush 1
      // 023: aaload
      // 024: checkcast a/CP7
      // 027: astore 4
      // 029: pop
      // 02a: getstatic a/nl.a J
      // 02d: lload 2
      // 02e: lxor
      // 02f: lstore 2
      // 030: ldc2_w -1887756789404821096
      // 033: lload 2
      // 034: invokedynamic ì (JJ)[La/AY; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: aload 0
      // 03a: getfield a/nl.y [La/C0J;
      // 03d: iload 6
      // 03f: aaload
      // 040: astore 9
      // 042: astore 7
      // 044: aload 9
      // 046: instanceof a/CP7
      // 049: aload 7
      // 04b: ifnull 09c
      // 04e: ifeq 09b
      // 051: goto 05e
      // 054: ldc2_w -1891030268211250899
      // 057: lload 2
      // 058: invokedynamic ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: athrow
      // 05e: aload 9
      // 060: checkcast a/CP7
      // 063: astore 8
      // 065: aload 4
      // 067: ldc2_w -1888602263647743758
      // 06a: lload 2
      // 06b: invokedynamic £ (Ljava/lang/Object;JJ)La/vn; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: aload 8
      // 072: ldc2_w -1888602263647743758
      // 075: lload 2
      // 076: invokedynamic £ (Ljava/lang/Object;JJ)La/vn; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: invokeinterface a/vn.equals (Ljava/lang/Object;)Z 2
      // 080: lconst_0
      // 081: lload 2
      // 082: lcmp
      // 083: ifgt 0b0
      // 086: aload 7
      // 088: ifnull 0b0
      // 08b: ifne 09d
      // 08e: goto 09b
      // 091: ldc2_w -1891030268211250899
      // 094: lload 2
      // 095: invokedynamic ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: athrow
      // 09b: bipush 0
      // 09c: ireturn
      // 09d: aload 0
      // 09e: getfield a/nl.G [La/f7;
      // 0a1: iload 5
      // 0a3: aaload
      // 0a4: aload 0
      // 0a5: getfield a/nl.G [La/f7;
      // 0a8: iload 6
      // 0aa: aaload
      // 0ab: invokeinterface a/f7.equals (Ljava/lang/Object;)Z 2
      // 0b0: aload 7
      // 0b2: ifnull 126
      // 0b5: ifne 125
      // 0b8: goto 0c5
      // 0bb: ldc2_w -1891030268211250899
      // 0be: lload 2
      // 0bf: invokedynamic ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: athrow
      // 0c5: aload 4
      // 0c7: lload 2
      // 0c8: lconst_1
      // 0c9: lcmp
      // 0ca: iflt 107
      // 0cd: aload 7
      // 0cf: ifnull 107
      // 0d2: goto 0df
      // 0d5: ldc2_w -1891030268211250899
      // 0d8: lload 2
      // 0d9: invokedynamic ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: athrow
      // 0df: ldc2_w -1888153969324007436
      // 0e2: lload 2
      // 0e3: invokedynamic £ (Ljava/lang/Object;JJ)Z bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: ifeq 129
      // 0eb: goto 0f8
      // 0ee: ldc2_w -1891030268211250899
      // 0f1: lload 2
      // 0f2: invokedynamic ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: athrow
      // 0f8: aload 8
      // 0fa: goto 107
      // 0fd: ldc2_w -1891030268211250899
      // 100: lload 2
      // 101: invokedynamic ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: athrow
      // 107: ldc2_w -1888153969324007436
      // 10a: lload 2
      // 10b: invokedynamic £ (Ljava/lang/Object;JJ)Z bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: aload 7
      // 112: ifnull 126
      // 115: ifeq 129
      // 118: goto 125
      // 11b: ldc2_w -1891030268211250899
      // 11e: lload 2
      // 11f: invokedynamic ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: athrow
      // 125: bipush 1
      // 126: goto 12a
      // 129: bipush 0
      // 12a: istore 9
      // 12c: aload 0
      // 12d: getfield a/nl.V [J
      // 130: iload 5
      // 132: laload
      // 133: aload 0
      // 134: getfield a/nl.V [J
      // 137: iload 6
      // 139: laload
      // 13a: lcmp
      // 13b: aload 7
      // 13d: ifnull 1b1
      // 140: ifeq 1b0
      // 143: goto 150
      // 146: ldc2_w -1891030268211250899
      // 149: lload 2
      // 14a: invokedynamic ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: athrow
      // 150: aload 4
      // 152: lload 2
      // 153: lconst_0
      // 154: lcmp
      // 155: ifle 192
      // 158: aload 7
      // 15a: ifnull 192
      // 15d: goto 16a
      // 160: ldc2_w -1891030268211250899
      // 163: lload 2
      // 164: invokedynamic ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: athrow
      // 16a: ldc2_w -1887401687299855415
      // 16d: lload 2
      // 16e: invokedynamic £ (Ljava/lang/Object;JJ)Z bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: ifeq 1b4
      // 176: goto 183
      // 179: ldc2_w -1891030268211250899
      // 17c: lload 2
      // 17d: invokedynamic ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: athrow
      // 183: aload 8
      // 185: goto 192
      // 188: ldc2_w -1891030268211250899
      // 18b: lload 2
      // 18c: invokedynamic ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: athrow
      // 192: ldc2_w -1887401687299855415
      // 195: lload 2
      // 196: invokedynamic £ (Ljava/lang/Object;JJ)Z bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: aload 7
      // 19d: ifnull 1b1
      // 1a0: ifeq 1b4
      // 1a3: goto 1b0
      // 1a6: ldc2_w -1891030268211250899
      // 1a9: lload 2
      // 1aa: invokedynamic ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: athrow
      // 1b0: bipush 1
      // 1b1: goto 1b5
      // 1b4: bipush 0
      // 1b5: istore 10
      // 1b7: iload 9
      // 1b9: lload 2
      // 1ba: lconst_1
      // 1bb: lcmp
      // 1bc: ifle 1d6
      // 1bf: aload 7
      // 1c1: ifnull 1d6
      // 1c4: ifeq 1ef
      // 1c7: goto 1d4
      // 1ca: ldc2_w -1891030268211250899
      // 1cd: lload 2
      // 1ce: invokedynamic ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d3: athrow
      // 1d4: iload 10
      // 1d6: aload 7
      // 1d8: ifnull 1ec
      // 1db: ifeq 1ef
      // 1de: goto 1eb
      // 1e1: ldc2_w -1891030268211250899
      // 1e4: lload 2
      // 1e5: invokedynamic ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/nl.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ea: athrow
      // 1eb: bipush 1
      // 1ec: goto 1f0
      // 1ef: bipush 0
      // 1f0: ireturn
      // try (38 -> 43): 44 a/Pl
      // try (51 -> 67): 68 a/Pl
      // try (83 -> 86): 87 a/Pl
      // try (85 -> 98): 99 a/Pl
      // try (91 -> 107): 108 a/Pl
      // try (103 -> 113): 114 a/Pl
      // try (118 -> 124): 125 a/Pl
      // try (133 -> 145): 146 a/Pl
      // try (144 -> 157): 158 a/Pl
      // try (150 -> 166): 167 a/Pl
      // try (162 -> 172): 173 a/Pl
      // try (177 -> 183): 184 a/Pl
      // try (192 -> 200): 201 a/Pl
      // try (206 -> 209): 210 a/Pl
   }

   private void J(Object[] var1) {
      CP7 var3 = (CP7)var1[0];
      long var4 = (Long)var1[2];
      int var2 = (Integer)var1[1];
      var4 = a ^ var4;
      long var7 = var4 ^ 75894979173748L;
      b<"£">(this.w, -9020819212198902658L, var4);
      this.H = var2;
      this.F = (Integer)var1[3];
      f7 var10001 = this.G[var2];
      boolean var10003 = var3 instanceof CPG;
      Object[] var10006 = new Object[]{null, null, null, this.Z};
      var10006[2] = var10003;
      var10006[1] = var7;
      var10006[0] = var10001;
      b<"£">(this, var10006, -9021419577367730989L, var4);
   }

   private void E(long var1, int var3) {
      long var4 = (var1 << 32 | (long)var3 << 32 >>> 32) ^ a;
      b<"£">(this.y[this.H], 5011310421314711290L, var4);
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void u(long var1) {
      var1 = a ^ var1;
      AY[] var10000 = b<"ì">(5544346550469603492L, var1);
      CEE var4 = b<"£">((CP7)this.y[this.H], 5544554115929710551L, var1);
      b<"£">(var4, 5547475087200696450L, var1);
      AY[] var3 = var10000;
      boolean var9 = false /* VF: Semaphore variable */;

      label54: {
         try {
            var9 = true;
            int var5 = this.H;

            label51:
            while (true) {
               if (var5 < this.F) {
                  do {
                     try {
                        var17 = var4;
                        if (var3 == null) {
                           var9 = false;
                           break label54;
                        }

                        b<"£">(var4, (CP7)this.y[var5], 5543960085124791079L, var1);
                        var5++;
                        if (var3 != null) {
                           continue label51;
                        }
                     } catch (Pl var10) {
                        throw b<"ì">(var10, 5547760745369243665L, var1);
                     }
                  } while (var1 < 1L);

                  var9 = false;
                  break;
               }

               var9 = false;
               break;
            }
         } finally {
            if (var9) {
               b<"£">(var4, 5544881947955066902L, var1);
            }
         }

         var17 = var4;
      }

      b<"£">(var17, 5544881947955066902L, var1);
   }

   private void x(Object[] var1) {
      Runnable var3 = (Runnable)var1[3];
      boolean var4 = (Boolean)var1[2];
      long var5 = (Long)var1[1];
      f7 var2 = (f7)var1[0];
      var5 = a ^ var5;

      try {
         if (var4) {
            b<"£">(var2, var3, 6622447829866973220L, var5);
            return;
         }
      } catch (Pl var7) {
         throw b<"ì">(var7, 6622776899482552068L, var5);
      }

      b<"£">(this.w, 6622244599377655979L, var5);
      b<"£">(var2, var3, 6622998420409129317L, var5);
   }

   static {
      a();
      long var11 = a ^ 46780292924638L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal("&7\u000bLÀ\u008eýû8T\u001f¯Í(×\u0000\u008cìÿÝÉT\u0011C@¥ÀH§B¤\n".getBytes("ISO-8859-1"));
      String var21 = a(var15).intern();
      int var10001 = -1;
      b = var21;
      f = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = "a[SÐeí\u00047ßÀ²\u009f\u0088ø1¬";
      int var5 = "a[SÐeí\u00047ßÀ²\u009f\u0088ø1¬".length();
      byte var2 = 0;

      do {
         var10001 = var2;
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
         byte var24 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      c = var6;
      d = new ConcurrentHashMap();
      o = a<"l">(16193, var11 ^ 3434311039635448341L);

      label30: {
         try {
            if (!nl.class.desiredAssertionStatus()) {
               var18 = true;
               break label30;
            }
         } catch (Pl var16) {
            throw a(var16);
         }

         var18 = false;
      }

      I = var18;
      u = new C0J[0];
      e = new f7[0];
      E = new long[0];
      Y = ThreadLocal.withInitial(ArrayDeque::new);
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static String a(byte[] var0) {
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 7637;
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
         throw new RuntimeException("a/nl", var15);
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
         throw new RuntimeException("a/nl" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      }

      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 6;
         case 1 -> 3;
         case 2 -> 25;
         case 3 -> 49;
         case 4 -> 46;
         case 5 -> 54;
         case 6 -> 43;
         case 7 -> 56;
         case 8 -> 60;
         case 9 -> 55;
         case 10 -> 24;
         case 11 -> 39;
         case 12 -> 34;
         case 13 -> 51;
         case 14 -> 11;
         case 15 -> 21;
         case 16 -> 44;
         case 17 -> 9;
         case 18 -> 31;
         case 19 -> 30;
         case 20 -> 38;
         case 21 -> 5;
         case 22 -> 1;
         case 23 -> 50;
         case 24 -> 17;
         case 25 -> 4;
         case 26 -> 13;
         case 27 -> 35;
         case 28 -> 40;
         case 29 -> 10;
         case 30 -> 16;
         case 31 -> 7;
         case 32 -> 37;
         case 33 -> 63;
         case 34 -> 32;
         case 35 -> 33;
         case 36 -> 47;
         case 37 -> 26;
         case 38 -> 52;
         case 39 -> 61;
         case 40 -> 15;
         case 41 -> 8;
         case 42 -> 41;
         case 43 -> 42;
         case 44 -> 22;
         case 45 -> 20;
         case 46 -> 58;
         case 47 -> 59;
         case 48 -> 0;
         case 49 -> 19;
         case 50 -> 23;
         case 51 -> 29;
         case 52 -> 48;
         case 53 -> 2;
         case 54 -> 14;
         case 55 -> 62;
         case 56 -> 18;
         case 57 -> 45;
         case 58 -> 27;
         case 59 -> 36;
         case 60 -> 12;
         case 61 -> 28;
         case 62 -> 57;
         default -> 53;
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

      h[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      g[0] = "1>g%";
      g[1] = "MC-j";
      g[2] = "\u001bO2A\b]no9N\u0019\u0012\u000fa2E\u001dH{";
      g[3] = void.class;
      h[3] = "java/lang/Void";
      g[4] = "v\u001b,=";
      g[5] = "Qr%D";
      g[6] = "K\u0007i\u0000#]+";
      g[7] = "`\u0015\u0015{";
      g[8] = boolean.class;
      h[8] = "java/lang/Boolean";
      g[9] = "(/L\u0003";
      g[10] = "{m_&6?\u001b";
      g[11] = "H%1 Au=\u0005:/P:\\\u000b1$T`(";
      g[12] = "W\r\u0003\t\u001d0\"-\b\u0006\f\u007fC#\u0003\r\b%7";
      g[13] = "=\u0010F\"\u0019";
      g[14] = "@\n\\n\\e5*WaM*T$\\jIp ";
      g[15] = ",x\u001a\u00157OYX\u0011\u001a&\u00008V\u001a\u0011\"ZL";
      g[16] = "\u0007R\u0017lZ";
      g[17] = "\u0010\u0017\\P";
      g[18] = "w|\u000f\u000b~d\u0002\\\u0004\u0004o+cR\u000f\u000fkq\u0017";
      g[19] = "\u0003\u001f-|\u0003m\b\u0010<3\u007ft\u0007\u0010:\u007fAd";
      g[20] = "ddO\u0014";
      g[21] = "\u0010\u0007";
      g[22] = "\u0013z6,6\u0005s";
      g[23] = "\u0017Y\u0012Mf\u0007\u0006.";
      g[24] = "\u0013\u001a]\\\u0011";
      g[25] = "B>uFYhI1d\t8fB:`S";
      g[26] = "TX#>QxES|TjD\\Pc+A9TP\"h(~]\u0002liW \u0006\bzT";
      g[27] = "\u0014W[-Vl\u0005\\\u0004GFPN\f\u0018!I7\bW\u0001\u007f/iFC\u0000!H/\u001dZ^G";
      g[28] = "\u0015+\u001d?V8\u0004 BUW\u0004\u001d#]*Fy\u0015#\u001ci/>\u001cqRhP`G{DU";
      g[29] = "fHHoA/wC\u0017\u0005g\u0013n@\bzQnf@I98.~K\u001fiQjz@\u0004\u0005";
      g[30] = "#\\J$.\u001b}@\u000b3T\u0006\u001dL[>nTrRZ#ej'J\u0000,i\u0015y\u0011\n:T";
      g[31] = "\u001buK\r 8C0\u0017WL\"{pM]>`\u0004.\u0016W(]";
      g[32] = "V\u0007\u0017QZ/\u000eBK\u000b6!6\u0002\u0011\u0001DwI\\J\u000bRJ";
      g[33] = "WR&d4;FYy\u000e=\u0007_Zfq$zWZ'2M=^\bi32c\u0005\u0002\u007f\u000e";
      g[34] = "^{50\u0001\u0013\u0019bnea\u0010b4(<\u000b\u001c\u000bp,7\u0010p";
      g[35] = "I\r\u0005OW\n\rK\u0005T;Hr\n^\u0019I\u0007\rT\u0005\u0013_:";
      g[36] = "g3BUp-4?@\fO1\n2\u0001\u0002\u007f!c=\u0006\rr";
      g[37] = "g7V\r\u007f?\u007fcU\u0017\u0000M\rf\n\u0011`jh>OM:\u0006";
      g[38] = "\\\u0006%\n\u0018t\u0002\u001ad\u001db\\b\u00164\u0010X;\r\b5\rS\u0005X\u0010o\u0002_z\u0006Ke\u0014b";
      g[39] = ",!*/\b@4u)5w%F-26\u001d\u0015/i6=\u0006y";
      g[40] = "v\u0017r+\u001aa-\u0013\"/z\u0012J\u0013(s\u001d`7IwqEQ";
      g[41] = "\n \u001c\u0012\u0005^\u0006#BIjfa!\u0005\u001e\u0000V\be\u0001\u0015\u001b:";
      g[42] = "}L\u00106=?9\n\u0010-QmFKK`#29\u0015\u0010j5\u000f";
      g[43] = "=<c\u00130\u0001u;dWB\u0004\fbr\u001d0Zs<)\u0017&g";
      g[44] = ")wnT. z{l\r\u0011\u001bDw+\fp \u007f#o\u0006)";
      g[45] = "Bc5\u001e:&\u001a&iDV\u0011\"6h\u001d&<\u001b.<\u001e<C\u00186i\fk<Fmc\u001aV";
      g[46] = "=J\u001fQ\u00077y\f\u001fJk_\u0006\u001bEWQ9i\u0005DJZ\u0007<\u001d\u001eEVxbF\u0014Sk";
      g[47] = "{hY0uX?.Y+\u0019'@o\u0002fkU?1Yl}h";
      g[48] = "\"Y\u0003mXgy]Si8\u0010\u001e]Y5_fc\u0007\u00067\u0007W$\bX'\u0005(zSR18";
      g[49] = "\u00171D,\u0011;D=Fu.\u0005z1Yn\u001eg\u0000dP*M";
      g[50] = "5ov\nMH-;u\u00102\u0000_cn\u0013X\u001d6'j\u0018Cq";
      g[51] = "KF\u0017VG\u0019ZMH<q%CNWCWXKN\u0016\u0000>FB\u0011@E\u0002WIN*";
      g[52] = "\u0001fe\r\u0013\u001e\u00192f\u0017lNk<:\u001f\tH\u000f09AR'";
      g[53] = "[L\u0005I4U\u001f\n\u0005RX\u0018`OHU\"\u001f\u0011\u0011T\u00145e";
      g[54] = "\nC;;}j\u001bHdQOVSC6#9)\r\u0018<5\u0004";
      g[55] = "$Id]\u0017J5B;7?v,A$H\u0007\u000b$Ae\u000bnL-\u0013+\n\u0011\u0012v\u0019=7";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, nl.class.getClassLoader());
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

      String var6 = h[var4];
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
            var12 = b(1814745912168364L, 0L);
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

      String var6 = h[var4];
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
            var23 = b(1814745912168364L, 0L);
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
            var23 = b(1814745912168364L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'f' && var8 != 223 && var8 != 'h' && var8 != 'y') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 163) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 236) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'f') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 223) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'h') {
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
         throw new RuntimeException("a/nl" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
