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
import java.util.Map;
import java.util.Objects;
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

public class CE4 {
   private final Map<String, y6<?>> R = new HashMap<>();
   private final Map<String, Z2<?>> F = new HashMap<>();
   private final Map<String, _A<?>> G = new HashMap<>();
   private final Map<String, C0k> u = new HashMap<>();
   private final Map<String, _A<?>> b = new HashMap<>();
   private static boolean l;
   private static final long a = odd.ZT(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[50];
   private static final String[] g = new String[50];

   public <M> void K(PC<M> var1, CFD<M> var2) {
      long var3 = a ^ 5427847796964L;
      long var5 = var3 ^ 43133139003895L;
      b<"º">(this, new Object[]{var5, var1, Objects.requireNonNull(var2, null)}, -1220752032529649082L, var3);
   }

   public <M> void F(PC<M> var1) {
      long var2 = a ^ 43520102880452L;
      long var4 = var2 ^ 4679968286167L;
      b<"º">(this, new Object[]{var4, var1, null}, -6688084016734749082L, var2);
   }

   private void W(Object[] param1) {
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
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast a/PC
      // 011: astore 5
      // 013: pop
      // 014: getstatic a/CE4.a J
      // 017: lload 3
      // 018: lxor
      // 019: lstore 3
      // 01a: ldc2_w 3536683867788371910
      // 01d: lload 3
      // 01e: invokedynamic i (JJ)[La/AY; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: aload 5
      // 025: aconst_null
      // 026: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 029: pop
      // 02a: astore 6
      // 02c: aload 5
      // 02e: ldc2_w 3536581364523781286
      // 031: lload 3
      // 032: invokedynamic º (Ljava/lang/Object;JJ)La/ma; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: ldc2_w 3538508749630967621
      // 03a: lload 3
      // 03b: invokedynamic º (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: astore 7
      // 042: aload 0
      // 043: getfield a/CE4.R Ljava/util/Map;
      // 046: aload 7
      // 048: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 04d: checkcast a/y6
      // 050: astore 8
      // 052: aload 8
      // 054: aload 6
      // 056: ifnull 0ab
      // 059: ifnull 0a9
      // 05c: goto 069
      // 05f: ldc2_w 3539586870147552782
      // 062: lload 3
      // 063: invokedynamic i (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: athrow
      // 069: aload 8
      // 06b: lload 3
      // 06c: lconst_0
      // 06d: lcmp
      // 06e: iflt 0ab
      // 071: aload 6
      // 073: ifnull 0ab
      // 076: goto 083
      // 079: ldc2_w 3539586870147552782
      // 07c: lload 3
      // 07d: invokedynamic i (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: athrow
      // 083: ldc2_w 3537911061594564838
      // 086: lload 3
      // 087: invokedynamic º (Ljava/lang/Object;JJ)La/PC; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: aload 5
      // 08e: if_acmpne 0a9
      // 091: goto 09e
      // 094: ldc2_w 3539586870147552782
      // 097: lload 3
      // 098: invokedynamic i (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: athrow
      // 09e: return
      // 09f: ldc2_w 3539586870147552782
      // 0a2: lload 3
      // 0a3: invokedynamic i (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: athrow
      // 0a9: aload 8
      // 0ab: ifnull 108
      // 0ae: sipush 25943
      // 0b1: ldc2_w 2904423996950801721
      // 0b4: lload 3
      // 0b5: lxor
      // 0b6: invokedynamic h (IJ)Ljava/lang/String; bsm=a/CE4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: aload 7
      // 0bd: aload 8
      // 0bf: ldc2_w 3537911061594564838
      // 0c2: lload 3
      // 0c3: invokedynamic º (Ljava/lang/Object;JJ)La/PC; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: ldc2_w 3538168728410965433
      // 0cb: lload 3
      // 0cc: invokedynamic º (Ljava/lang/Object;JJ)Ljava/lang/Class; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: aload 5
      // 0d3: ldc2_w 3538168728410965433
      // 0d6: lload 3
      // 0d7: invokedynamic º (Ljava/lang/Object;JJ)Ljava/lang/Class; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: bipush 4
      // 0dd: anewarray 4
      // 0e0: dup_x1
      // 0e1: swap
      // 0e2: bipush 3
      // 0e3: swap
      // 0e4: aastore
      // 0e5: dup_x1
      // 0e6: swap
      // 0e7: bipush 2
      // 0e8: swap
      // 0e9: aastore
      // 0ea: dup_x1
      // 0eb: swap
      // 0ec: bipush 1
      // 0ed: swap
      // 0ee: aastore
      // 0ef: dup_x1
      // 0f0: swap
      // 0f1: bipush 0
      // 0f2: swap
      // 0f3: aastore
      // 0f4: ldc2_w 3536815250399596864
      // 0f7: lload 3
      // 0f8: invokedynamic i (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: athrow
      // 0fe: ldc2_w 3539586870147552782
      // 101: lload 3
      // 102: invokedynamic i (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: athrow
      // 108: aload 5
      // 10a: ldc2_w 3536492111827040945
      // 10d: lload 3
      // 10e: invokedynamic º (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 118: astore 9
      // 11a: aload 9
      // 11c: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 121: ifeq 146
      // 124: aload 9
      // 126: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 12b: checkcast a/_A
      // 12e: aload 6
      // 130: ifnull 166
      // 133: astore 10
      // 135: aload 6
      // 137: aload 0
      // 138: aload 10
      // 13a: ldc2_w 3538256681117118990
      // 13d: lload 3
      // 13e: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: ifnonnull 11a
      // 146: lload 3
      // 147: lconst_0
      // 148: lcmp
      // 149: iflt 167
      // 14c: aload 0
      // 14d: getfield a/CE4.R Ljava/util/Map;
      // 150: aload 7
      // 152: new a/y6
      // 155: dup
      // 156: aload 5
      // 158: aload 1
      // 159: bipush 2
      // 15a: aaload
      // 15b: checkcast a/CFD
      // 15e: invokespecial a/y6.<init> (La/PC;La/CFD;)V
      // 161: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 166: pop
      // 167: return
      // try (39 -> 43): 44 java/lang/IllegalArgumentException
      // try (42 -> 55): 56 java/lang/IllegalArgumentException
      // try (48 -> 65): 66 java/lang/IllegalArgumentException
      // try (60 -> 71): 71 java/lang/IllegalArgumentException
      // try (76 -> 120): 120 java/lang/IllegalArgumentException
   }

   public void v(Z2<?> var1) {
      long var2 = a ^ 116731505517186L;
      String var4 = b<"º">(b<"º">(Objects.requireNonNull(var1, null), -3071201928296850882L, var2), -3066962601836517841L, var2);
      Z2 var5 = this.F.get(var4);

      try {
         if (var5 == var1) {
            return;
         }
      } catch (IllegalArgumentException var8) {
         throw b<"i">(var8, -3068871145990000008L, var2);
      }

      try {
         if (var5 != null) {
            throw b<"i">(
               new Object[]{
                  a<"h">(990, 6288780068086116292L ^ var2), var4, b<"º">(var5, -3070346551819154238L, var2), b<"º">(var1, -3070346551819154238L, var2)
               },
               -3070534887445793482L,
               var2
            );
         }
      } catch (IllegalArgumentException var9) {
         throw b<"i">(var9, -3068871145990000008L, var2);
      }

      for (_A var7 : b<"º">(var1, -3067897109813708482L, var2)) {
         b<"º">(this, var7, -3067963143675537800L, var2);
      }

      this.F.put(var4, var1);
   }

   public void B(C0k param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CE4.a J
      // 03: ldc2_w 118988495493978
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -1388556342048671128
      // 0b: lload 2
      // 0c: invokedynamic i (JJ)[La/AY; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 1
      // 12: aconst_null
      // 13: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 16: checkcast a/C0k
      // 19: ldc2_w -1389673478748531964
      // 1c: lload 2
      // 1d: invokedynamic º (Ljava/lang/Object;JJ)La/ti; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: ldc2_w -1389969987250044856
      // 25: lload 2
      // 26: invokedynamic º (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: astore 5
      // 2d: astore 4
      // 2f: aload 0
      // 30: getfield a/CE4.u Ljava/util/Map;
      // 33: aload 5
      // 35: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 3a: checkcast a/C0k
      // 3d: astore 6
      // 3f: aload 6
      // 41: aload 4
      // 43: ifnull 64
      // 46: aload 1
      // 47: if_acmpne 62
      // 4a: goto 57
      // 4d: ldc2_w -1391282563284481120
      // 50: lload 2
      // 51: invokedynamic i (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: return
      // 58: ldc2_w -1391282563284481120
      // 5b: lload 2
      // 5c: invokedynamic i (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: athrow
      // 62: aload 6
      // 64: aload 4
      // 66: ifnull 8f
      // 69: ifnull 8e
      // 6c: goto 79
      // 6f: ldc2_w -1391282563284481120
      // 72: lload 2
      // 73: invokedynamic i (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: new java/lang/IllegalArgumentException
      // 7c: dup
      // 7d: aconst_null
      // 7e: pop
      // 7f: aconst_null
      // 80: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 83: athrow
      // 84: ldc2_w -1391282563284481120
      // 87: lload 2
      // 88: invokedynamic i (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: athrow
      // 8e: aload 1
      // 8f: ldc2_w -1390247237907548785
      // 92: lload 2
      // 93: invokedynamic º (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 9d: astore 7
      // 9f: aload 7
      // a1: invokeinterface java/util/Iterator.hasNext ()Z 1
      // a6: ifeq d8
      // a9: aload 7
      // ab: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // b0: checkcast a/_A
      // b3: astore 8
      // b5: aload 0
      // b6: aload 4
      // b8: ifnull e4
      // bb: aload 8
      // bd: ldc2_w -1390378821557899360
      // c0: lload 2
      // c1: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c6: aload 4
      // c8: ifnonnull 9f
      // cb: goto d8
      // ce: ldc2_w -1391282563284481120
      // d1: lload 2
      // d2: invokedynamic i (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d7: athrow
      // d8: aload 0
      // d9: getfield a/CE4.u Ljava/util/Map;
      // dc: aload 5
      // de: aload 1
      // df: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // e4: pop
      // e5: return
      // try (25 -> 30): 31 java/lang/IllegalArgumentException
      // try (28 -> 36): 36 java/lang/IllegalArgumentException
      // try (41 -> 44): 45 java/lang/IllegalArgumentException
      // try (43 -> 56): 56 java/lang/IllegalArgumentException
      // try (73 -> 82): 83 java/lang/IllegalArgumentException
   }

   public void c(_A<?> var1) {
      long var2 = a ^ 42404055125154L;
      Objects.requireNonNull(var1, null);
      String var4 = b<"º">(b<"º">(var1, -341191060985776626L, var2), -338516512387347404L, var2);
      _A var5 = this.G.get(var4);

      try {
         if (var5 == var1) {
            return;
         }
      } catch (IllegalArgumentException var10) {
         throw b<"i">(var10, -339633328235815848L, var2);
      }

      try {
         if (var5 != null) {
            throw b<"i">(
               new Object[]{
                  a<"h">(21479, 8973646431325786588L ^ var2), var4, b<"º">(var5, -338069868006820123L, var2), b<"º">(var1, -338069868006820123L, var2)
               },
               -341419854217716970L,
               var2
            );
         }
      } catch (IllegalArgumentException var11) {
         throw b<"i">(var11, -339633328235815848L, var2);
      }

      for (String var7 : b<"º">(b<"º">(var1, -341191060985776626L, var2), -337804787800857693L, var2)) {
         _A var8 = this.b.get(var7);

         try {
            if (var8 != null) {
               Object var10002 = null;
               b<"º">(b<"º">(var8, -341191060985776626L, var2), -338516512387347404L, var2);
               Object var10004 = null;
               throw new IllegalArgumentException((String)null);
            }
         } catch (IllegalArgumentException var9) {
            throw b<"i">(var9, -339633328235815848L, var2);
         }
      }

      this.G.put(var4, var1);

      for (String var14 : b<"º">(b<"º">(var1, -341191060985776626L, var2), -337804787800857693L, var2)) {
         this.b.put(var14, var1);
      }

      for (_A var15 : b<"º">(var1, -338326048202029321L, var2)) {
         b<"º">(this, var15, -338848056886314920L, var2);
      }
   }

   public Set<String> j() {
      return Collections.unmodifiableSet(this.F.keySet());
   }

   public Set<String> M() {
      return Collections.unmodifiableSet(this.R.keySet());
   }

   public Set<String> L() {
      return Collections.unmodifiableSet(this.u.keySet());
   }

   public Set<String> h() {
      return Collections.unmodifiableSet(this.G.keySet());
   }

   public @Nullable PC<?> Q(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CE4.a J
      // 03: ldc2_w 29397984911446
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -2902941758870421148
      // 0b: lload 2
      // 0c: invokedynamic i (JJ)[La/AY; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/CE4.R Ljava/util/Map;
      // 15: aload 1
      // 16: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 1b: checkcast a/y6
      // 1e: astore 5
      // 20: astore 4
      // 22: aload 5
      // 24: aload 4
      // 26: ifnull 49
      // 29: ifnonnull 47
      // 2c: goto 39
      // 2f: ldc2_w -2901059893860962132
      // 32: lload 2
      // 33: invokedynamic i (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: aconst_null
      // 3a: goto 52
      // 3d: ldc2_w -2901059893860962132
      // 40: lload 2
      // 41: invokedynamic i (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: aload 5
      // 49: ldc2_w -2901635678997311932
      // 4c: lload 2
      // 4d: invokedynamic º (Ljava/lang/Object;JJ)La/PC; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: areturn
      // try (14 -> 18): 19 java/lang/IllegalArgumentException
      // try (17 -> 25): 25 java/lang/IllegalArgumentException
   }

   public @Nullable Z2<?> O(String var1) {
      return this.F.get(var1);
   }

   public @Nullable C0k q(String var1) {
      return this.u.get(var1);
   }

   public @Nullable _A<?> W(String var1) {
      return this.G.get(var1);
   }

   public @Nullable _A<?> L(String var1) {
      return this.b.get(var1);
   }

   public <M> M W(PC<M> param1, Uj param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CE4.a J
      // 003: ldc2_w 73402670839093
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -9019032579276418041
      // 00b: lload 3
      // 00c: invokedynamic i (JJ)[La/AY; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 0
      // 012: getfield a/CE4.R Ljava/util/Map;
      // 015: aload 1
      // 016: ldc2_w -9019214059213914265
      // 019: lload 3
      // 01a: invokedynamic º (Ljava/lang/Object;JJ)La/ma; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01f: ldc2_w -9017780473732973436
      // 022: lload 3
      // 023: invokedynamic º (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 02d: checkcast a/y6
      // 030: astore 6
      // 032: astore 5
      // 034: aload 6
      // 036: aload 5
      // 038: ifnull 04d
      // 03b: ifnull 06c
      // 03e: goto 04b
      // 041: ldc2_w -9016763790323833393
      // 044: lload 3
      // 045: invokedynamic i (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: athrow
      // 04b: aload 6
      // 04d: aload 5
      // 04f: ifnull 095
      // 052: ldc2_w -9018447501062546649
      // 055: lload 3
      // 056: invokedynamic º (Ljava/lang/Object;JJ)La/PC; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: aload 1
      // 05c: if_acmpeq 093
      // 05f: goto 06c
      // 062: ldc2_w -9016763790323833393
      // 065: lload 3
      // 066: invokedynamic i (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: athrow
      // 06c: new java/lang/IllegalArgumentException
      // 06f: dup
      // 070: aload 1
      // 071: ldc2_w -9019214059213914265
      // 074: lload 3
      // 075: invokedynamic º (Ljava/lang/Object;JJ)La/ma; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: ldc2_w -9017780473732973436
      // 07d: lload 3
      // 07e: invokedynamic º (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: pop
      // 084: aconst_null
      // 085: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 088: athrow
      // 089: ldc2_w -9016763790323833393
      // 08c: lload 3
      // 08d: invokedynamic i (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: athrow
      // 093: aload 6
      // 095: ldc2_w -9018375169862971152
      // 098: lload 3
      // 099: invokedynamic º (Ljava/lang/Object;JJ)La/CFD; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: astore 7
      // 0a0: aload 7
      // 0a2: aload 5
      // 0a4: ifnull 0f1
      // 0a7: ifnonnull 0de
      // 0aa: goto 0b7
      // 0ad: ldc2_w -9016763790323833393
      // 0b0: lload 3
      // 0b1: invokedynamic i (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: athrow
      // 0b7: new java/lang/IllegalStateException
      // 0ba: dup
      // 0bb: aload 1
      // 0bc: ldc2_w -9019214059213914265
      // 0bf: lload 3
      // 0c0: invokedynamic º (Ljava/lang/Object;JJ)La/ma; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: ldc2_w -9017780473732973436
      // 0c8: lload 3
      // 0c9: invokedynamic º (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: pop
      // 0cf: aconst_null
      // 0d0: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 0d3: athrow
      // 0d4: ldc2_w -9016763790323833393
      // 0d7: lload 3
      // 0d8: invokedynamic i (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: athrow
      // 0de: aload 7
      // 0e0: aload 2
      // 0e1: aconst_null
      // 0e2: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 0e5: checkcast a/Uj
      // 0e8: ldc2_w -9018171722278902647
      // 0eb: lload 3
      // 0ec: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: astore 8
      // 0f3: aload 1
      // 0f4: aload 5
      // 0f6: ifnull 17a
      // 0f9: ldc2_w -9017544369112582536
      // 0fc: lload 3
      // 0fd: invokedynamic º (Ljava/lang/Object;JJ)Ljava/lang/Class; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: aload 8
      // 104: invokevirtual java/lang/Class.isInstance (Ljava/lang/Object;)Z
      // 107: ifne 16b
      // 10a: goto 117
      // 10d: ldc2_w -9016763790323833393
      // 110: lload 3
      // 111: invokedynamic i (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: athrow
      // 117: new java/lang/IllegalStateException
      // 11a: dup
      // 11b: aload 1
      // 11c: ldc2_w -9019214059213914265
      // 11f: lload 3
      // 120: invokedynamic º (Ljava/lang/Object;JJ)La/ma; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: ldc2_w -9017780473732973436
      // 128: lload 3
      // 129: invokedynamic º (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: aload 8
      // 130: ifnonnull 14e
      // 133: goto 140
      // 136: ldc2_w -9016763790323833393
      // 139: lload 3
      // 13a: invokedynamic i (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: athrow
      // 140: aconst_null
      // 141: goto 156
      // 144: ldc2_w -9016763790323833393
      // 147: lload 3
      // 148: invokedynamic i (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: athrow
      // 14e: aload 8
      // 150: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 153: invokevirtual java/lang/Class.getName ()Ljava/lang/String;
      // 156: aload 1
      // 157: ldc2_w -9017544369112582536
      // 15a: lload 3
      // 15b: invokedynamic º (Ljava/lang/Object;JJ)Ljava/lang/Class; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: invokevirtual java/lang/Class.getName ()Ljava/lang/String;
      // 163: pop
      // 164: pop
      // 165: pop
      // 166: aconst_null
      // 167: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 16a: athrow
      // 16b: aload 1
      // 16c: ldc2_w -9017544369112582536
      // 16f: lload 3
      // 170: invokedynamic º (Ljava/lang/Object;JJ)Ljava/lang/Class; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: aload 8
      // 177: invokevirtual java/lang/Class.cast (Ljava/lang/Object;)Ljava/lang/Object;
      // 17a: aload 5
      // 17c: ifnonnull 1b0
      // 17f: ldc2_w -9017727519594460014
      // 182: lload 3
      // 183: invokedynamic i (JJ)Z bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: ifeq 1a6
      // 18b: goto 198
      // 18e: ldc2_w -9016763790323833393
      // 191: lload 3
      // 192: invokedynamic i (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: athrow
      // 198: bipush 0
      // 199: goto 1a7
      // 19c: ldc2_w -9016763790323833393
      // 19f: lload 3
      // 1a0: invokedynamic i (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: athrow
      // 1a6: bipush 1
      // 1a7: ldc2_w -9019564388040235624
      // 1aa: lload 3
      // 1ab: invokedynamic i (ZJJ)V bsm=a/CE4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: areturn
      // try (20 -> 24): 25 java/lang/IllegalArgumentException
      // try (30 -> 37): 38 java/lang/IllegalArgumentException
      // try (32 -> 55): 55 java/lang/IllegalArgumentException
      // try (64 -> 68): 69 java/lang/IllegalArgumentException
      // try (67 -> 86): 86 java/lang/IllegalArgumentException
      // try (99 -> 108): 109 java/lang/IllegalArgumentException
      // try (102 -> 124): 125 java/lang/IllegalArgumentException
      // try (113 -> 131): 131 java/lang/IllegalArgumentException
      // try (155 -> 161): 162 java/lang/IllegalArgumentException
      // try (157 -> 168): 168 java/lang/IllegalArgumentException
   }

   private static IllegalArgumentException i(Object[] var0) {
      Object var10002 = null;
      Object var10003 = null;
      ((Class)var0[2]).getName();
      ((Class)var0[3]).getName();
      return new IllegalArgumentException((String)null);
   }

   public static void D(boolean var0) {
      l = var0;
   }

   public static boolean m() {
      return l;
   }

   public static boolean p() {
      boolean var0 = m();
      return !var0;
   }

   static {
      long var9 = a ^ 34387334104348L;
      a();
      b<"i">(true, -937604676332041361L, var9);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[3];
      int var5 = 0;
      String var4 = "\u000e\u0013ß\u007fØ]°ê®\u001bQ{ï\u001e0C \u0086O>Å¦àÉ^qÜ HÁCyï\u0089Eó\u0006\u008ccÌ>[Z\u000b°g×Lm\u0010\u009c\u0013KçNÉì\u0010`\u000b\u001cM @ÈY";
      int var6 = "\u000e\u0013ß\u007fØ]°ê®\u001bQ{ï\u001e0C \u0086O>Å¦àÉ^qÜ HÁCyï\u0089Eó\u0006\u008ccÌ>[Z\u000b°g×Lm\u0010\u009c\u0013KçNÉì\u0010`\u000b\u001cM @ÈY"
         .length();
      char var3 = 16;
      int var2 = -1;

      while (true) {
         byte[] var8 = var0.doFinal(var4.substring(++var2, var2 + var3).getBytes("ISO-8859-1"));
         String var13 = a(var8).intern();
         byte var10001 = -1;
         var7[var5++] = var13;
         if ((var2 += var3) >= var6) {
            c = var7;
            d = new ConcurrentHashMap();
            return;
         }

         var3 = var4.charAt(var2);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 14719;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = d.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])e.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/CE4", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = c[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = d.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/CE4" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 0;
         case 1 -> 57;
         case 2 -> 45;
         case 3 -> 1;
         case 4 -> 32;
         case 5 -> 50;
         case 6 -> 58;
         case 7 -> 3;
         case 8 -> 24;
         case 9 -> 22;
         case 10 -> 53;
         case 11 -> 6;
         case 12 -> 63;
         case 13 -> 51;
         case 14 -> 17;
         case 15 -> 55;
         case 16 -> 20;
         case 17 -> 41;
         case 18 -> 28;
         case 19 -> 56;
         case 20 -> 36;
         case 21 -> 10;
         case 22 -> 12;
         case 23 -> 13;
         case 24 -> 11;
         case 25 -> 34;
         case 26 -> 62;
         case 27 -> 52;
         case 28 -> 31;
         case 29 -> 40;
         case 30 -> 42;
         case 31 -> 60;
         case 32 -> 19;
         case 33 -> 15;
         case 34 -> 30;
         case 35 -> 37;
         case 36 -> 49;
         case 37 -> 27;
         case 38 -> 29;
         case 39 -> 16;
         case 40 -> 7;
         case 41 -> 43;
         case 42 -> 18;
         case 43 -> 2;
         case 44 -> 54;
         case 45 -> 8;
         case 46 -> 46;
         case 47 -> 26;
         case 48 -> 44;
         case 49 -> 35;
         case 50 -> 61;
         case 51 -> 38;
         case 52 -> 47;
         case 53 -> 25;
         case 54 -> 21;
         case 55 -> 23;
         case 56 -> 48;
         case 57 -> 4;
         case 58 -> 59;
         case 59 -> 9;
         case 60 -> 5;
         case 61 -> 14;
         case 62 -> 39;
         default -> 33;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      f[0] = "G\u00167\u0014\u0016";
      f[1] = "|$W\u0004";
      f[2] = void.class;
      g[2] = "java/lang/Void";
      f[3] = "V,0=[]#\f;2J\u0012B\u000209NH6";
      f[4] = "y;by3+r4s6T+\u007f?syq\u0006a=aux)g\u001fl{x7g3{v";
      f[5] = "\u001a\"ZS";
      f[6] = "\f#2\u001a\u001dw\u0012+(U\u007fk\u00156";
      f[7] = ";^Gt";
      f[8] = "s\u007f4m";
      f[9] = "q`\u001a\u0002_\f\u0011";
      f[10] = "MU1G:+FZ \bG3U])A";
      f[11] = "7\u0019*=8]<\u0016;rU]<\u000b/";
      f[12] = "\u0018}\f\u0000[4m]\u0007\u000fJ{\fS\f\u0004N!x";
      f[13] = boolean.class;
      g[13] = "java/lang/Boolean";
      f[14] = "W\u0014B[";
      f[15] = "\u0006j\"G\u0017";
      f[16] = "hqN?";
      f[17] = ".OOcWm%@^,6c.KZv";
      f[18] = "\u0013nt4";
      f[19] = "-\u0017\u0015a";
      f[20] = "66r2";
      f[21] = "_d\u001e\u0014\u0012";
      f[22] = "K?[4";
      f[23] = "^.t\\\u000f,S7w\u0007i}2;\u007f\u000b\u000ffI2cT\u0014\u0016";
      f[24] = "\u0005F\u0012\u0004-v\u0006G\b\u0000\u0014hl\u001b\u0016\u001dl \u0000K\u001a\u0015u\u0010UO\u0013\u0002f`\u0005\u0015\nC\u0014";
      f[25] = "WP+Zuv\u000e\u0015%0k\u001dWO2Ltv\b\u0014u@\n&\n\u00172\\q!\u0019Gp0";
      f[26] = "5*&q\u001equk:|d_\f}d3\u0001-|(:h\r\u0015";
      f[27] = "{R51r\"vK6j\u0014[\u0017\u0015\"ou$wT!(-\u0018";
      f[28] = "\u0014ruWk\u0004B5'RV\u001a/0%\u0014-\u001d\u0013g Lia";
      f[29] = "\u0003!dhDFUf6myn8b\"lEGD?:.\u0012#";
      f[30] = "\u001f{O`\u0006qF>A\n5\u001a\u001ebIrIvNnAky#JgVx\ts\u0010~\u0017\n";
      f[31] = ")N[\u0019Z<i\u000fG\u0014 \u0002\u0010KY_@4*D\u0019\r[X";
      f[32] = "\u0016\u0017N`m\u0018CI\u0015lU.(,Nd<T\u0018SOnm\u0006z";
      f[33] = "E\"\u001bz$V\u0018:Y-@s\u0005_]')\u0016\u001a \\-xDx";
      f[34] = "K5*\u0019=^H40\u001d\u0004q\"h.\u0000|\bN8\"\be8";
      f[35] = "DR]+LbH\u001b\u0004z0\u001eo*YrY`HUXx\b2*";
      f[36] = "\bV\u001ecmt^\u0011LfPk3\u0017W&1-SVTai\u0011";
      f[37] = "\b\u0002Z?\u001dbQGTU\t\t\u0001G@(\u0018mA\u0006\\%b0]\u001eC'\u0012`\u0007\u0007\u0002U";
      f[38] = "Mwb4]\u0004@nao;R!3ll@B\u001ddi4\u0004>";
      f[39] = "'d]9O\u001fu \\z%CIcQ?^Yu4Tg\u001a%";
      f[40] = "%<,\u0005W\u0001jdf\u001f:$E\u0004f\u0010\u0001\u0001%a0WS\u0004\u0018";
      f[41] = "\u0016\u000b\u0002\u0018\t\u001fYSH\u0002d\u0013J3\u001a\u000f\u0004\u001f\u0015\u000b\r\u0011\u000fR+";
      f[42] = "r^w\u0001.+'\u0000,\r\u0016\u001b\\et\u000f( bY#\npd\u001e";
      f[43] = "\u0012^Y\u0013)F\u001bB\u0006\bYm%0W\u00140\u0001\u001dOV\u001eaS\u007f";
      f[44] = "[\u0015#lzkL\u000b(!D\u001f2\u0003#p!!V\u0013x++SYQ8p'(J\u0019-oD";
      f[45] = "x\nh\u0018+|8Kt\u0015QiA\rz[*d}Z\u007f\u0003n\u0018";
      f[46] = ".;\u001b=\u0004\u0017nz\u00070~\u0013\u0017?\u0010x\u001fOw~\u0013?Gs";
      f[47] = "9yDP Nk=E\u0013J\u0014W,[Sr\bi \u0012\n#t";
      f[48] = "22\u000169~kw\u000f\\/\u00159![&*n>2\u000bdF.ou\u00180=)|%Z\\";
      f[49] = "\u0002k/\u0005f\u007f[.!oF\u0014\u0002t6\u0013g\u007f]/q\u001f\u0019-Ww6\u001di}\rnwo";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, CE4.class.getClassLoader());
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

      String var6 = g[var4];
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
            var12 = b(1220954116260235L, 0L);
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

      String var6 = g[var4];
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
            var23 = b(1220954116260235L, 0L);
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
            var23 = b(1220954116260235L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'J' && var8 != 'z' && var8 != 'W' && var8 != 253) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 186) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'i') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'J') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'z') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'W') {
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
         throw new RuntimeException("a/CE4" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
