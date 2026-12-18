package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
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

public class TS {
   public static final String M;
   private final List<CJI> g;
   private final List<N1> V;
   private final Set<Ie> E;
   private final Map<String, CJI> n;
   private final Map<String, N1> N;
   private final List<CJI> Q;
   private static String q;
   private static final long a = odd.GO(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long e;
   private static final Object[] f = new Object[34];
   private static final String[] h = new String[34];

   public TS(List<CJI> param1, List<N1> param2, Set<Ie> param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/TS.a J
      // 003: ldc2_w 15754995407076
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 66211079140776
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 54147533594794
      // 016: lxor
      // 017: lstore 8
      // 019: dup2
      // 01a: ldc2_w 87212848702064
      // 01d: lxor
      // 01e: lstore 10
      // 020: dup2
      // 021: ldc2_w 50260610753013
      // 024: lxor
      // 025: lstore 12
      // 027: dup2
      // 028: ldc2_w 114953347651005
      // 02b: lxor
      // 02c: lstore 14
      // 02e: pop2
      // 02f: ldc2_w -2399277208683759953
      // 032: lload 4
      // 034: invokedynamic X (JJ)Ljava/lang/String; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: aload 0
      // 03a: invokespecial java/lang/Object.<init> ()V
      // 03d: aload 0
      // 03e: aconst_null
      // 03f: aload 1
      // 040: ldc2_w -2398850058703229074
      // 043: lload 4
      // 045: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: putfield a/TS.g Ljava/util/List;
      // 04d: aload 0
      // 04e: aconst_null
      // 04f: aload 2
      // 050: ldc2_w -2398850058703229074
      // 053: lload 4
      // 055: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: putfield a/TS.V Ljava/util/List;
      // 05d: aload 0
      // 05e: aload 3
      // 05f: lload 6
      // 061: bipush 2
      // 062: anewarray 4
      // 065: dup_x2
      // 066: dup_x2
      // 067: pop
      // 068: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 06b: bipush 1
      // 06c: swap
      // 06d: aastore
      // 06e: dup_x1
      // 06f: swap
      // 070: bipush 0
      // 071: swap
      // 072: aastore
      // 073: ldc2_w -2398273057151679535
      // 076: lload 4
      // 078: invokedynamic X (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: putfield a/TS.E Ljava/util/Set;
      // 080: astore 16
      // 082: aload 0
      // 083: aload 0
      // 084: aload 16
      // 086: ifnull 18a
      // 089: getfield a/TS.g Ljava/util/List;
      // 08c: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/CJI.sj ()Ljava/lang/String;, (La/CJI;)Ljava/lang/String; ]
      // 091: sipush 9010
      // 094: ldc2_w 8799963603555258627
      // 097: lload 4
      // 099: lxor
      // 09a: invokedynamic j (IJ)Ljava/lang/String; bsm=a/TS.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: lload 8
      // 0a1: bipush 4
      // 0a2: anewarray 4
      // 0a5: dup_x2
      // 0a6: dup_x2
      // 0a7: pop
      // 0a8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ab: bipush 3
      // 0ac: swap
      // 0ad: aastore
      // 0ae: dup_x1
      // 0af: swap
      // 0b0: bipush 2
      // 0b1: swap
      // 0b2: aastore
      // 0b3: dup_x1
      // 0b4: swap
      // 0b5: bipush 1
      // 0b6: swap
      // 0b7: aastore
      // 0b8: dup_x1
      // 0b9: swap
      // 0ba: bipush 0
      // 0bb: swap
      // 0bc: aastore
      // 0bd: ldc2_w -2398333980427921591
      // 0c0: lload 4
      // 0c2: invokedynamic X (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: putfield a/TS.n Ljava/util/Map;
      // 0ca: aload 0
      // 0cb: aload 0
      // 0cc: getfield a/TS.V Ljava/util/List;
      // 0cf: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/N1.L7 ()Ljava/lang/String;, (La/N1;)Ljava/lang/String; ]
      // 0d4: sipush 30131
      // 0d7: ldc2_w 4334129905371924353
      // 0da: lload 4
      // 0dc: lxor
      // 0dd: invokedynamic j (IJ)Ljava/lang/String; bsm=a/TS.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: lload 8
      // 0e4: bipush 4
      // 0e5: anewarray 4
      // 0e8: dup_x2
      // 0e9: dup_x2
      // 0ea: pop
      // 0eb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ee: bipush 3
      // 0ef: swap
      // 0f0: aastore
      // 0f1: dup_x1
      // 0f2: swap
      // 0f3: bipush 2
      // 0f4: swap
      // 0f5: aastore
      // 0f6: dup_x1
      // 0f7: swap
      // 0f8: bipush 1
      // 0f9: swap
      // 0fa: aastore
      // 0fb: dup_x1
      // 0fc: swap
      // 0fd: bipush 0
      // 0fe: swap
      // 0ff: aastore
      // 100: ldc2_w -2398333980427921591
      // 103: lload 4
      // 105: invokedynamic X (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: putfield a/TS.N Ljava/util/Map;
      // 10d: aload 0
      // 10e: getfield a/TS.g Ljava/util/List;
      // 111: lload 10
      // 113: dup2_x1
      // 114: pop2
      // 115: aload 0
      // 116: getfield a/TS.n Ljava/util/Map;
      // 119: aload 0
      // 11a: getfield a/TS.N Ljava/util/Map;
      // 11d: bipush 4
      // 11e: anewarray 4
      // 121: dup_x1
      // 122: swap
      // 123: bipush 3
      // 124: swap
      // 125: aastore
      // 126: dup_x1
      // 127: swap
      // 128: bipush 2
      // 129: swap
      // 12a: aastore
      // 12b: dup_x1
      // 12c: swap
      // 12d: bipush 1
      // 12e: swap
      // 12f: aastore
      // 130: dup_x2
      // 131: dup_x2
      // 132: pop
      // 133: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 136: bipush 0
      // 137: swap
      // 138: aastore
      // 139: ldc2_w -2397863767549764840
      // 13c: lload 4
      // 13e: invokedynamic X (Ljava/lang/Object;JJ)V bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: aload 0
      // 144: aload 0
      // 145: getfield a/TS.g Ljava/util/List;
      // 148: lload 12
      // 14a: bipush 2
      // 14b: anewarray 4
      // 14e: dup_x2
      // 14f: dup_x2
      // 150: pop
      // 151: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 154: bipush 1
      // 155: swap
      // 156: aastore
      // 157: dup_x1
      // 158: swap
      // 159: bipush 0
      // 15a: swap
      // 15b: aastore
      // 15c: ldc2_w -2398599918749145989
      // 15f: lload 4
      // 161: invokedynamic X (Ljava/lang/Object;JJ)Z bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: ifeq 189
      // 169: goto 177
      // 16c: ldc2_w -2398172625542184464
      // 16f: lload 4
      // 171: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: athrow
      // 177: aload 0
      // 178: getfield a/TS.g Ljava/util/List;
      // 17b: goto 1b4
      // 17e: ldc2_w -2398172625542184464
      // 181: lload 4
      // 183: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: athrow
      // 189: aload 0
      // 18a: getfield a/TS.g Ljava/util/List;
      // 18d: aload 0
      // 18e: getfield a/TS.n Ljava/util/Map;
      // 191: lload 14
      // 193: bipush 3
      // 194: anewarray 4
      // 197: dup_x2
      // 198: dup_x2
      // 199: pop
      // 19a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19d: bipush 2
      // 19e: swap
      // 19f: aastore
      // 1a0: dup_x1
      // 1a1: swap
      // 1a2: bipush 1
      // 1a3: swap
      // 1a4: aastore
      // 1a5: dup_x1
      // 1a6: swap
      // 1a7: bipush 0
      // 1a8: swap
      // 1a9: aastore
      // 1aa: ldc2_w -2398690351583468005
      // 1ad: lload 4
      // 1af: invokedynamic X (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: putfield a/TS.Q Ljava/util/List;
      // 1b7: aload 16
      // 1b9: ifnonnull 1f1
      // 1bc: ldc2_w -2399075856471037957
      // 1bf: lload 4
      // 1c1: invokedynamic X (JJ)Z bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c6: ifeq 1e6
      // 1c9: goto 1d7
      // 1cc: ldc2_w -2398172625542184464
      // 1cf: lload 4
      // 1d1: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: athrow
      // 1d7: bipush 0
      // 1d8: goto 1e7
      // 1db: ldc2_w -2398172625542184464
      // 1de: lload 4
      // 1e0: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: athrow
      // 1e6: bipush 1
      // 1e7: ldc2_w -2399189362010234687
      // 1ea: lload 4
      // 1ec: invokedynamic X (ZJJ)V bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: return
      // try (67 -> 203): 204 java/lang/IllegalArgumentException
      // try (71 -> 211): 211 java/lang/IllegalArgumentException
      // try (242 -> 249): 250 java/lang/IllegalArgumentException
      // try (245 -> 256): 256 java/lang/IllegalArgumentException
   }

   protected TS(List<CJI> var1, Map<String, CJI> var2, Map<String, N1> var3, Set<Ie> var4) {
      long var5 = a ^ 94939071409850L;
      long var7 = var5 ^ 110206455235574L;
      super();
      this.g = List.copyOf(var1);
      b<"X">(2948263583084003569L, var5);
      this.V = List.copyOf(var3.values());
      this.E = b<"X">(new Object[]{var4, var7}, 2948106581617833359L, var5);

      try {
         this.n = Collections.unmodifiableMap(var2);
         this.N = Collections.unmodifiableMap(var3);
         this.Q = this.g;
         if (b<"X">(2948432915686391284L, var5)) {
            b<"X">("lB0iI", 2947794436080956921L, var5);
         }
      } catch (IllegalArgumentException var10) {
         throw b<"X">(var10, 2948066344517105582L, var5);
      }
   }

   private static Set W(Object[] param0) {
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
      // 0e: checkcast java/util/Set
      // 11: astore 1
      // 12: pop
      // 13: getstatic a/TS.a J
      // 16: lload 2
      // 17: lxor
      // 18: lstore 2
      // 19: ldc2_w -5960224007541504686
      // 1c: lload 2
      // 1d: invokedynamic X (JJ)Ljava/lang/String; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: astore 4
      // 24: aload 1
      // 25: aload 4
      // 27: ifnull 54
      // 2a: invokeinterface java/util/Set.isEmpty ()Z 1
      // 2f: ifeq 4d
      // 32: goto 3f
      // 35: ldc2_w -5959683446418476531
      // 38: lload 2
      // 39: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: invokestatic java/util/Set.of ()Ljava/util/Set;
      // 42: areturn
      // 43: ldc2_w -5959683446418476531
      // 46: lload 2
      // 47: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: aload 1
      // 4e: invokestatic java/util/EnumSet.copyOf (Ljava/util/Collection;)Ljava/util/EnumSet;
      // 51: invokestatic java/util/Collections.unmodifiableSet (Ljava/util/Set;)Ljava/util/Set;
      // 54: areturn
      // try (21 -> 26): 27 java/lang/IllegalArgumentException
      // try (24 -> 33): 33 java/lang/IllegalArgumentException
   }

   public @Nullable CJI d(String var1) {
      return this.n.get(var1);
   }

   public @Nullable N1 r(String var1) {
      return this.N.get(var1);
   }

   public boolean J(String var1) {
      return this.N.containsKey(var1);
   }

   private static Map G(Object[] param0) {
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
      // 04: checkcast java/util/function/Function
      // 07: astore 3
      // 08: dup
      // 09: bipush 3
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 1
      // 12: dup
      // 13: bipush 0
      // 14: aaload
      // 15: checkcast java/util/List
      // 18: astore 4
      // 1a: pop
      // 1b: getstatic a/TS.a J
      // 1e: lload 1
      // 1f: lxor
      // 20: lstore 1
      // 21: new java/util/HashMap
      // 24: dup
      // 25: getstatic a/TS.e J
      // 28: l2i
      // 29: aload 4
      // 2b: invokeinterface java/util/List.size ()I 1
      // 30: bipush 2
      // 31: imul
      // 32: invokestatic java/lang/Math.max (II)I
      // 35: invokespecial java/util/HashMap.<init> (I)V
      // 38: astore 6
      // 3a: ldc2_w -555338237294374832
      // 3d: lload 1
      // 3e: invokedynamic X (JJ)Ljava/lang/String; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: aload 4
      // 45: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 4a: astore 7
      // 4c: astore 5
      // 4e: aload 7
      // 50: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 55: ifeq b6
      // 58: aload 7
      // 5a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 5f: astore 8
      // 61: aload 6
      // 63: lconst_0
      // 64: lload 1
      // 65: lcmp
      // 66: ifgt 80
      // 69: aload 5
      // 6b: ifnull b8
      // 6e: aload 3
      // 6f: aload 8
      // 71: invokeinterface java/util/function/Function.apply (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 76: checkcast java/lang/String
      // 79: aload 8
      // 7b: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 80: ifnull b1
      // 83: goto 90
      // 86: ldc2_w -555914780059621617
      // 89: lload 1
      // 8a: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: athrow
      // 90: new java/lang/IllegalArgumentException
      // 93: dup
      // 94: aconst_null
      // 95: aload 3
      // 96: aload 8
      // 98: invokeinterface java/util/function/Function.apply (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 9d: checkcast java/lang/String
      // a0: pop
      // a1: pop
      // a2: aconst_null
      // a3: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // a6: athrow
      // a7: ldc2_w -555914780059621617
      // aa: lload 1
      // ab: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0: athrow
      // b1: aload 5
      // b3: ifnonnull 4e
      // b6: aload 6
      // b8: areturn
      // try (46 -> 60): 61 java/lang/IllegalArgumentException
      // try (53 -> 77): 77 java/lang/IllegalArgumentException
   }

   public List<CJI> S() {
      return this.g;
   }

   public List<N1> s() {
      return this.V;
   }

   public Set<Ie> S() {
      return this.E;
   }

   public List<CJI> e() {
      return this.Q;
   }

   private static List n(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/util/List
      // 007: astore 4
      // 009: dup
      // 00a: bipush 2
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: getstatic a/TS.a J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: lload 2
      // 01b: dup2
      // 01c: ldc2_w 8904576689205
      // 01f: lxor
      // 020: lstore 5
      // 022: dup2
      // 023: ldc2_w 125805096196870
      // 026: lxor
      // 027: lstore 7
      // 029: pop2
      // 02a: ldc2_w 5574422125022946631
      // 02d: lload 2
      // 02e: invokedynamic X (JJ)Ljava/lang/String; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: new java/util/LinkedHashMap
      // 036: dup
      // 037: invokespecial java/util/LinkedHashMap.<init> ()V
      // 03a: astore 10
      // 03c: new java/util/HashMap
      // 03f: dup
      // 040: invokespecial java/util/HashMap.<init> ()V
      // 043: astore 11
      // 045: astore 9
      // 047: aload 4
      // 049: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 04e: astore 12
      // 050: aload 12
      // 052: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 057: ifeq 0f1
      // 05a: aload 12
      // 05c: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 061: checkcast a/CJI
      // 064: astore 13
      // 066: aload 10
      // 068: aload 13
      // 06a: ldc2_w 5575272067389889535
      // 06d: lload 2
      // 06e: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: aload 13
      // 075: ldc2_w 5575139435989092100
      // 078: lload 2
      // 079: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: invokeinterface java/util/List.size ()I 1
      // 083: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 086: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 08b: pop
      // 08c: aload 13
      // 08e: ldc2_w 5575139435989092100
      // 091: lload 2
      // 092: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 09c: astore 14
      // 09e: aload 14
      // 0a0: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0a5: ifeq 0e6
      // 0a8: aload 14
      // 0aa: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0af: checkcast java/lang/String
      // 0b2: astore 15
      // 0b4: aload 9
      // 0b6: ifnull 050
      // 0b9: aload 11
      // 0bb: aload 15
      // 0bd: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/TS.lambda$resolveExecutionOrder$0 (Ljava/lang/String;)Ljava/util/List;, (Ljava/lang/String;)Ljava/util/List; ]
      // 0c2: invokeinterface java/util/Map.computeIfAbsent (Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object; 3
      // 0c7: checkcast java/util/List
      // 0ca: lload 2
      // 0cb: lconst_1
      // 0cc: lcmp
      // 0cd: ifle 097
      // 0d0: aload 13
      // 0d2: ldc2_w 5575272067389889535
      // 0d5: lload 2
      // 0d6: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0e0: pop
      // 0e1: aload 9
      // 0e3: ifnonnull 09e
      // 0e6: lload 2
      // 0e7: lconst_1
      // 0e8: lcmp
      // 0e9: iflt 050
      // 0ec: aload 9
      // 0ee: ifnonnull 050
      // 0f1: new java/util/ArrayDeque
      // 0f4: dup
      // 0f5: invokespecial java/util/ArrayDeque.<init> ()V
      // 0f8: lload 2
      // 0f9: lconst_1
      // 0fa: lcmp
      // 0fb: iflt 061
      // 0fe: astore 12
      // 100: aload 10
      // 102: aload 12
      // 104: lload 7
      // 106: invokedynamic accept (Ljava/util/ArrayDeque;J)Ljava/util/function/BiConsumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)V, a/TS.lambda$resolveExecutionOrder$1 (Ljava/util/ArrayDeque;JLjava/lang/String;Ljava/lang/Integer;)V, (Ljava/lang/String;Ljava/lang/Integer;)V ]
      // 10b: invokeinterface java/util/Map.forEach (Ljava/util/function/BiConsumer;)V 2
      // 110: new java/util/ArrayList
      // 113: dup
      // 114: aload 4
      // 116: invokeinterface java/util/List.size ()I 1
      // 11b: invokespecial java/util/ArrayList.<init> (I)V
      // 11e: astore 13
      // 120: aload 12
      // 122: invokevirtual java/util/ArrayDeque.isEmpty ()Z
      // 125: ifne 1d3
      // 128: aload 12
      // 12a: invokevirtual java/util/ArrayDeque.removeFirst ()Ljava/lang/Object;
      // 12d: checkcast java/lang/String
      // 130: astore 14
      // 132: aload 9
      // 134: lconst_0
      // 135: lload 2
      // 136: lcmp
      // 137: ifgt 161
      // 13a: aload 13
      // 13c: aload 0
      // 13d: bipush 1
      // 13e: aaload
      // 13f: checkcast java/util/Map
      // 142: aload 14
      // 144: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 149: checkcast a/CJI
      // 14c: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 151: pop
      // 152: ifnull 239
      // 155: aload 11
      // 157: aload 14
      // 159: invokestatic java/util/List.of ()Ljava/util/List;
      // 15c: invokeinterface java/util/Map.getOrDefault (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 161: checkcast java/util/List
      // 164: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 169: astore 15
      // 16b: aload 15
      // 16d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 172: ifeq 1c8
      // 175: aload 15
      // 177: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 17c: checkcast java/lang/String
      // 17f: astore 16
      // 181: aload 9
      // 183: aload 10
      // 185: aload 16
      // 187: invokedynamic apply ()Ljava/util/function/BiFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, a/TS.lambda$resolveExecutionOrder$2 (Ljava/lang/String;Ljava/lang/Integer;)Ljava/lang/Integer;, (Ljava/lang/String;Ljava/lang/Integer;)Ljava/lang/Integer; ]
      // 18c: invokeinterface java/util/Map.computeIfPresent (Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object; 3
      // 191: checkcast java/lang/Integer
      // 194: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 197: checkcast java/lang/Integer
      // 19a: invokevirtual java/lang/Integer.intValue ()I
      // 19d: istore 17
      // 19f: ifnull 120
      // 1a2: lload 2
      // 1a3: ldc2_w -8820931858104441129
      // 1a6: lcmp
      // 1a7: iflt 132
      // 1aa: iload 17
      // 1ac: ifne 1c3
      // 1af: aload 12
      // 1b1: aload 16
      // 1b3: invokevirtual java/util/ArrayDeque.addLast (Ljava/lang/Object;)V
      // 1b6: goto 1c3
      // 1b9: ldc2_w 5575359308609786392
      // 1bc: lload 2
      // 1bd: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: athrow
      // 1c3: aload 9
      // 1c5: ifnonnull 16b
      // 1c8: lload 2
      // 1c9: lconst_0
      // 1ca: lcmp
      // 1cb: ifle 120
      // 1ce: aload 9
      // 1d0: ifnonnull 120
      // 1d3: lload 2
      // 1d4: lconst_0
      // 1d5: lcmp
      // 1d6: ifle 128
      // 1d9: aload 13
      // 1db: aload 9
      // 1dd: ifnull 23e
      // 1e0: invokeinterface java/util/List.size ()I 1
      // 1e5: aload 4
      // 1e7: invokeinterface java/util/List.size ()I 1
      // 1ec: if_icmpeq 239
      // 1ef: goto 1fc
      // 1f2: ldc2_w 5575359308609786392
      // 1f5: lload 2
      // 1f6: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fb: athrow
      // 1fc: new java/lang/IllegalArgumentException
      // 1ff: dup
      // 200: lload 5
      // 202: aload 4
      // 204: aload 13
      // 206: bipush 3
      // 207: anewarray 4
      // 20a: dup_x1
      // 20b: swap
      // 20c: bipush 2
      // 20d: swap
      // 20e: aastore
      // 20f: dup_x1
      // 210: swap
      // 211: bipush 1
      // 212: swap
      // 213: aastore
      // 214: dup_x2
      // 215: dup_x2
      // 216: pop
      // 217: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 21a: bipush 0
      // 21b: swap
      // 21c: aastore
      // 21d: ldc2_w 5571303273358864100
      // 220: lload 2
      // 221: invokedynamic X (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 229: pop
      // 22a: aconst_null
      // 22b: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 22e: athrow
      // 22f: ldc2_w 5575359308609786392
      // 232: lload 2
      // 233: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 238: athrow
      // 239: aload 13
      // 23b: invokestatic java/util/List.copyOf (Ljava/util/Collection;)Ljava/util/List;
      // 23e: areturn
      // try (167 -> 176): 177 java/lang/IllegalArgumentException
      // try (193 -> 200): 201 java/lang/IllegalArgumentException
      // try (196 -> 237): 237 java/lang/IllegalArgumentException
   }

   private static List I(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 1
      // 0b: pop
      // 0c: getstatic a/TS.a J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: new java/util/HashMap
      // 15: dup
      // 16: invokespecial java/util/HashMap.<init> ()V
      // 19: invokestatic java/util/Collections.newSetFromMap (Ljava/util/Map;)Ljava/util/Set;
      // 1c: astore 6
      // 1e: ldc2_w 8015402945093044007
      // 21: lload 1
      // 22: invokedynamic X (JJ)Ljava/lang/String; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: aload 6
      // 29: aload 0
      // 2a: bipush 2
      // 2b: aaload
      // 2c: checkcast java/util/List
      // 2f: invokeinterface java/util/Set.addAll (Ljava/util/Collection;)Z 2
      // 34: pop
      // 35: new java/util/ArrayList
      // 38: dup
      // 39: invokespecial java/util/ArrayList.<init> ()V
      // 3c: astore 7
      // 3e: astore 5
      // 40: aload 0
      // 41: bipush 1
      // 42: aaload
      // 43: checkcast java/util/List
      // 46: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 4b: astore 8
      // 4d: aload 8
      // 4f: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 54: ifeq a6
      // 57: aload 8
      // 59: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 5e: checkcast a/CJI
      // 61: astore 9
      // 63: aload 6
      // 65: aload 9
      // 67: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 6c: aload 5
      // 6e: ifnull a0
      // 71: ifne a1
      // 74: goto 81
      // 77: ldc2_w 8016295332212945016
      // 7a: lload 1
      // 7b: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: athrow
      // 81: aload 7
      // 83: aload 9
      // 85: ldc2_w 8016237489974458783
      // 88: lload 1
      // 89: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 93: goto a0
      // 96: ldc2_w 8016295332212945016
      // 99: lload 1
      // 9a: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f: athrow
      // a0: pop
      // a1: aload 5
      // a3: ifnonnull 4d
      // a6: aload 7
      // a8: lconst_1
      // a9: lload 1
      // aa: lcmp
      // ab: ifge 5e
      // ae: areturn
      // try (45 -> 51): 52 java/lang/IllegalArgumentException
      // try (50 -> 62): 63 java/lang/IllegalArgumentException
   }

   private static void L(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 1
      // 00b: pop
      // 00c: getstatic a/TS.a J
      // 00f: lload 1
      // 010: lxor
      // 011: lstore 1
      // 012: ldc2_w 8831968704275944074
      // 015: lload 1
      // 016: invokedynamic X (JJ)Ljava/lang/String; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b: aload 0
      // 01c: bipush 1
      // 01d: aaload
      // 01e: checkcast java/util/List
      // 021: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 026: astore 7
      // 028: astore 6
      // 02a: aload 7
      // 02c: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 031: ifeq 18a
      // 034: aload 7
      // 036: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 03b: checkcast a/CJI
      // 03e: astore 8
      // 040: aload 8
      // 042: ldc2_w 8832676085507879113
      // 045: lload 1
      // 046: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 050: astore 9
      // 052: aload 9
      // 054: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 059: ifeq 0f6
      // 05c: aload 9
      // 05e: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 063: checkcast java/lang/String
      // 066: astore 10
      // 068: aload 10
      // 06a: aload 8
      // 06c: ldc2_w 8832262258303216690
      // 06f: lload 1
      // 070: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: lconst_0
      // 076: lload 1
      // 077: lcmp
      // 078: ifge 116
      // 07b: aload 6
      // 07d: ifnull 116
      // 080: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 083: lconst_1
      // 084: lload 1
      // 085: lcmp
      // 086: ifgt 0cd
      // 089: aload 6
      // 08b: ifnull 0cd
      // 08e: goto 09b
      // 091: ldc2_w 8832262681662891477
      // 094: lload 1
      // 095: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: athrow
      // 09b: ifeq 0c0
      // 09e: goto 0ab
      // 0a1: ldc2_w 8832262681662891477
      // 0a4: lload 1
      // 0a5: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: athrow
      // 0ab: new java/lang/IllegalArgumentException
      // 0ae: dup
      // 0af: aconst_null
      // 0b0: pop
      // 0b1: aconst_null
      // 0b2: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 0b5: athrow
      // 0b6: ldc2_w 8832262681662891477
      // 0b9: lload 1
      // 0ba: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: athrow
      // 0c0: aload 0
      // 0c1: bipush 2
      // 0c2: aaload
      // 0c3: checkcast java/util/Map
      // 0c6: aload 10
      // 0c8: invokeinterface java/util/Map.containsKey (Ljava/lang/Object;)Z 2
      // 0cd: ifne 0f1
      // 0d0: new java/lang/IllegalArgumentException
      // 0d3: dup
      // 0d4: aconst_null
      // 0d5: aload 8
      // 0d7: ldc2_w 8832262258303216690
      // 0da: lload 1
      // 0db: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: pop
      // 0e1: pop
      // 0e2: aconst_null
      // 0e3: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 0e6: athrow
      // 0e7: ldc2_w 8832262681662891477
      // 0ea: lload 1
      // 0eb: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: athrow
      // 0f1: aload 6
      // 0f3: ifnonnull 052
      // 0f6: ldc2_w 982770512080035871
      // 0f9: lload 1
      // 0fa: lcmp
      // 0fb: ifle 185
      // 0fe: aload 8
      // 100: ldc2_w 8831710340593409637
      // 103: lload 1
      // 104: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: sipush 10605
      // 10c: ldc2_w 7783777534465490811
      // 10f: lload 1
      // 110: lxor
      // 111: invokedynamic j (IJ)Ljava/lang/String; bsm=a/TS.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 119: lload 1
      // 11a: lconst_0
      // 11b: lcmp
      // 11c: iflt 157
      // 11f: aload 6
      // 121: ifnull 157
      // 124: ifne 185
      // 127: goto 134
      // 12a: ldc2_w 8832262681662891477
      // 12d: lload 1
      // 12e: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: athrow
      // 134: aload 0
      // 135: bipush 3
      // 136: aaload
      // 137: checkcast java/util/Map
      // 13a: aload 8
      // 13c: ldc2_w 8831710340593409637
      // 13f: lload 1
      // 140: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: invokeinterface java/util/Map.containsKey (Ljava/lang/Object;)Z 2
      // 14a: goto 157
      // 14d: ldc2_w 8832262681662891477
      // 150: lload 1
      // 151: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: athrow
      // 157: ifne 185
      // 15a: new java/lang/IllegalArgumentException
      // 15d: dup
      // 15e: aload 8
      // 160: ldc2_w 8831710340593409637
      // 163: lload 1
      // 164: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: aload 8
      // 16b: ldc2_w 8832262258303216690
      // 16e: lload 1
      // 16f: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: pop
      // 175: pop
      // 176: aconst_null
      // 177: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 17a: athrow
      // 17b: ldc2_w 8832262681662891477
      // 17e: lload 1
      // 17f: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: athrow
      // 185: aload 6
      // 187: ifnonnull 02a
      // 18a: return
      // try (42 -> 60): 61 java/lang/IllegalArgumentException
      // try (53 -> 66): 67 java/lang/IllegalArgumentException
      // try (65 -> 78): 78 java/lang/IllegalArgumentException
      // try (88 -> 101): 101 java/lang/IllegalArgumentException
      // try (120 -> 128): 129 java/lang/IllegalArgumentException
      // try (127 -> 142): 143 java/lang/IllegalArgumentException
      // try (147 -> 163): 163 java/lang/IllegalArgumentException
   }

   private static boolean C(Object[] var0) {
      long var2 = (Long)var0[1];
      List var1 = (List)var0[0];
      var2 = a ^ var2;
      String var10000 = b<"X">(4112936934470865167L, var2);
      HashSet var5 = new HashSet(Math.max((int)e, var1.size() * 2));
      Iterator var6 = var1.iterator();
      String var4 = var10000;

      label60:
      while (true) {
         Iterator var12 = var6;

         label57:
         while (true) {
            boolean var13 = var12.hasNext();

            do {
               while (var13) {
                  CJI var7 = (CJI)var6.next();

                  label50:
                  while (true) {
                     Iterator var8 = b<"ò">(var7, 4113645724486120268L, var2).iterator();

                     while (true) {
                        if (!var8.hasNext()) {
                           break label50;
                        }

                        var12 = var8;
                        if (var4 == null) {
                           continue label57;
                        }

                        String var9 = (String)var8.next();
                        if (var2 < 1L) {
                           break;
                        }

                        try {
                           boolean var14 = var5.contains(var9);
                           if (var4 == null) {
                              return var14;
                           }

                           if (!var14) {
                              return false;
                           }
                        } catch (IllegalArgumentException var10) {
                           throw b<"X">(var10, 4114006352029869648L, var2);
                        }

                        if (var4 == null) {
                           break label50;
                        }
                     }
                  }

                  var13 = var5.add(b<"ò">(var7, 4113789071544086455L, var2));
                  if (4409917229932070228L >= var2) {
                     if (var4 != null) {
                        continue label60;
                     }
                     break;
                  }
               }

               var13 = true;
            } while (0L > var2);

            return true;
         }
      }
   }

   public static void h(String var0) {
      q = var0;
   }

   public static String Q() {
      return q;
   }

   static {
      long var14 = a ^ 84919610598493L;
      a();
      b<"X">("HrRjyb", 2454373873364467486L, var14);
      Cipher var5;
      Cipher var10000 = var5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)(var14 << var6 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var12 = new String[4];
      int var10 = 0;
      String var9 = "ß(,\u009biH\u0010ê¨j\u00ad\u0095\u000e!8ÛKy®ñ.~Þ0¾íÙ\u00ad\u0089\u001cU³\u0010\u0086\u001d#àÜ3ÊAOoG=ÖÉ¡7";
      int var11 = "ß(,\u009biH\u0010ê¨j\u00ad\u0095\u000e!8ÛKy®ñ.~Þ0¾íÙ\u00ad\u0089\u001cU³\u0010\u0086\u001d#àÜ3ÊAOoG=ÖÉ¡7".length();
      char var8 = ' ';
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var9.substring(++var17, var17 + var8);
         byte var10001 = -1;

         while (true) {
            byte[] var13 = var5.doFinal(var18.getBytes("ISO-8859-1"));
            String var26 = a(var13).intern();
            switch (var10001) {
               case 0:
                  var12[var10++] = var26;
                  if ((var17 += var8) >= var11) {
                     b = var12;
                     c = new ConcurrentHashMap();
                     M = a<"j">(12284, 3893906166300402037L ^ var14);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 8351748802448272940L;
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
                     long var30 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     var10001 = -1;
                     e = var30;
                     return;
                  }

                  var8 = var9.charAt(var17);
                  break;
               default:
                  var12[var10++] = var26;
                  if ((var17 += var8) < var11) {
                     var8 = var9.charAt(var17);
                     continue label37;
                  }

                  var9 = "Ps\r¨p£6K¥\u009f\u0084±z»±D(àKa¸Å\u0014öæ\u0001á'\u0093R\u001eÚqWùPJ¡\u00057\u000eÏüþue\u000eè\u001ev\u000e\fªxë\u0087E";
                  var11 = "Ps\r¨p£6K¥\u009f\u0084±z»±D(àKa¸Å\u0014öæ\u0001á'\u0093R\u001eÚqWùPJ¡\u00057\u000eÏüþue\u000eè\u001ev\u000e\fªxë\u0087E".length();
                  var8 = 16;
                  var17 = -1;
            }

            var18 = var9.substring(++var17, var17 + var8);
            var10001 = 0;
         }
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 27779;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])d.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/TS", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = b[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = c.putIfAbsent(var10, var13);
      if (var10000 == null) {
         var10000 = var13;
      }

      return (String)var10000;
   }

   private static String a(int var0, long var1, String var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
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
         throw new RuntimeException("a/TS" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 10;
         case 1 -> 17;
         case 2 -> 6;
         case 3 -> 36;
         case 4 -> 35;
         case 5 -> 40;
         case 6 -> 60;
         case 7 -> 43;
         case 8 -> 42;
         case 9 -> 8;
         case 10 -> 34;
         case 11 -> 16;
         case 12 -> 58;
         case 13 -> 37;
         case 14 -> 54;
         case 15 -> 56;
         case 16 -> 21;
         case 17 -> 61;
         case 18 -> 63;
         case 19 -> 2;
         case 20 -> 14;
         case 21 -> 39;
         case 22 -> 22;
         case 23 -> 23;
         case 24 -> 53;
         case 25 -> 49;
         case 26 -> 25;
         case 27 -> 12;
         case 28 -> 5;
         case 29 -> 33;
         case 30 -> 47;
         case 31 -> 15;
         case 32 -> 29;
         case 33 -> 59;
         case 34 -> 31;
         case 35 -> 24;
         case 36 -> 41;
         case 37 -> 48;
         case 38 -> 27;
         case 39 -> 11;
         case 40 -> 4;
         case 41 -> 51;
         case 42 -> 7;
         case 43 -> 9;
         case 44 -> 26;
         case 45 -> 28;
         case 46 -> 45;
         case 47 -> 57;
         case 48 -> 30;
         case 49 -> 52;
         case 50 -> 19;
         case 51 -> 50;
         case 52 -> 62;
         case 53 -> 18;
         case 54 -> 20;
         case 55 -> 0;
         case 56 -> 1;
         case 57 -> 55;
         case 58 -> 32;
         case 59 -> 44;
         case 60 -> 3;
         case 61 -> 38;
         case 62 -> 46;
         default -> 13;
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
      f[0] = ":pP8";
      f[1] = "=\u0003&-ew6\f7b\u0018o%\u000b>+";
      f[2] = "c5\b2\u007f|}=\u0012}\u001d`z ";
      f[3] = "\u00185(/";
      f[4] = "\b\u001d^W";
      f[5] = boolean.class;
      h[5] = "java/lang/Boolean";
      f[6] = void.class;
      h[6] = "java/lang/Void";
      f[7] = "\u001e>\u0018_ wk\u001e\u0013P18\n\u0010\u0018[5b~";
      f[8] = "\u007fj~#\u0002yabdlame";
      f[9] = "K\u001f VQ\f>?+Y@C_1 RD\u0019+";
      f[10] = "|x\u0012E^0bp\b\n# b";
      f[11] = "\u001b\u0014Lv\u0013E\u0010\u001b]9tE\u001d\u0010]vQh\u0003\u0012OzXG\u00050BtXY\u0005\u001cUy";
      f[12] = "39&\nK\u000eF\u0019-\u0005ZA'\u0017&\u000e^\u001bS";
      f[13] = "\u007f_\u001a\u0001/A\n\u007f\u0011\u000e>\u000ekq\u001a\u0005:T\u001f";
      f[14] = "\u0015df<Q#`Dm3@l\u0001Jf8D6u";
      f[15] = "#d\b?0";
      f[16] = "S\u000eQ.u)&.Z!dfG Q*`<3";
      f[17] = "\u0011h%=zM\u001ag4r\u001bC\u0011l0(";
      f[18] = "\u0019\u0011Y\u0007),\u0014HWv\u0011PZ\u0011Y\u00045:VK\u001bvm!MIH\u0019+\"A\u0018&O%5\u0015\u001aI\t&9Dt";
      f[19] = "d.st\u0004)ulgj>-GQgrA$l;k(\u0003V";
      f[20] = " \u007f@\u0017G\u0014j}E\u001e#(\u001amJ\u0003Q\u0010pa\u0010A#";
      f[21] = "*1\u0013\u0010r\\/&\rBCO\u0011f\u0005L(\u000fq?\u000b\u001c\u007f7-3X\u000b}\u000ek%\u0019\tC";
      f[22] = "}RLW8\u0011xER\u0005\t\u001aF\u0005Z\u000bbB&\\T[5z";
      f[23] = "v$p\u0014\\^s3nFm|MsfH\u0006\r-*h\u0018Q5";
      f[24] = "~I}XG\u0019o\u000biF}\u001du6i^\u0002\u0014v\\e\u0004@f";
      f[25] = "F6Wh\u0010\f\f4Rat&|<Tj\u0015\u0016A&\u0005gLiA2[e\u0018V\u0002(J:t";
      f[26] = "Y=q\u0001k@\u0013?t\b\u000fzc7r\u0003nZ^-#\u000e7%\\<t\u0007~Y\u00040aS\u000f";
      f[27] = "7\u0019[~LN}\u001b^w(B\rI\u0004q\u0014Ap\u0016D(J+=IP)BVb\t\tw(";
      f[28] = "a3o;Y\u0003+1j2=\u0000[9l9\\\u0019f#=4\u0005fb\"emS\t$!i<=";
      f[29] = "\u0007u]\u0016\u001f%MwX\u001f{\u000b=\u007f^\u0014\u001a?\u0000e\u000f\u0019C@\u0006q\r\u0016C _\u007f]A{";
      f[30] = "\u001784vUG\u0006z hoj\u0018Gkd\n\u0005\u0010(-g\u0006T~";
      f[31] = "4NrAKn~LwH/k\u000e\\xU]jdP\"\u0017/7`\u0017e\u0014\u0016qvVg*";
      f[32] = "V<\u0007$\u0005j\u001c>\u0002-aKl6\u0004&\u0000pQ,U+Y\u000fP2Q7_6\u0016$\u00105a";
      f[33] = "^\rEV]J\u0014\u000f@_9nd\u0007FTXPY\u001d\u0017Y\u0001/]\u001cO\u0000W@\u001b\u001fCQ9";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, TS.class.getClassLoader());
            f[var4] = var5;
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
      Object var5 = f[var4];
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
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  f[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(1233118950606038L, 0L);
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
      Object var5 = f[var4];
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1233118950606038L, 0L);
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
                  f[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(1233118950606038L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 181 && var8 != 208 && var8 != 246 && var8 != 'g') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 242) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'X') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 181) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 208) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 246) {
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
         throw new RuntimeException("a/TS" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
