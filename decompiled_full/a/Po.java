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
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class Po {
   private static final int[] h;
   private final TO j;
   private final se y;
   private final Map<IO, Is> G;
   private final Map<IO, pD> z;
   private final Map<IO, pD> k;
   private final tG[] d;
   private final @Nullable aO[] g;
   private final long[] w;
   private final boolean[] F;
   private final List<List<a1>> i;
   private long r;
   private long q;
   private static final long a = odd.cZ(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[82];
   private static final String[] c = new String[82];

   public Po(TO var1, se var2) {
      long var3 = a ^ 75721579698922L;
      super();
      this.G = new HashMap<>();
      this.z = new HashMap<>();
      this.k = new HashMap<>();
      this.d = a<"ò">(6381543642717585176L, var3);
      this.g = new aO[this.d.length * h.length];
      boolean var10000 = a<"ò">(6383141997254604369L, var3);
      this.w = new long[this.g.length];
      boolean var5 = var10000;
      this.F = new boolean[this.g.length];
      this.i = new ArrayList<>(this.g.length);
      this.j = Objects.requireNonNull(var1, null);
      this.y = Objects.requireNonNull(var2, null);
      this.r = a<"À">(var1, 6382704955676669457L, var3);
      int var6 = 0;

      while (var6 < this.g.length) {
         this.i.add(new ArrayList<>());
         var6++;
         if (!var5) {
            label20: {
               try {
                  if (a<"ò">(6382307085932234365L, var3)) {
                     var10000 = false;
                     break label20;
                  }
               } catch (IllegalArgumentException var7) {
                  throw a<"ò">(var7, 6380587278699442264L, var3);
               }

               var10000 = true;
            }

            a<"ò">(var10000, 6383073792595141784L, var3);
            break;
         }
      }
   }

   public int q() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Po.a J
      // 03: ldc2_w 87688471865715
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 3100834582455197162
      // 0b: lload 1
      // 0c: invokedynamic ò (JJ)Z bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/Po.j La/TO;
      // 15: ldc2_w 3101617281485550354
      // 18: lload 1
      // 19: invokedynamic À (Ljava/lang/Object;JJ)La/CD; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e: astore 4
      // 20: istore 3
      // 21: aload 4
      // 23: iload 3
      // 24: ifne 47
      // 27: ifnonnull 45
      // 2a: goto 37
      // 2d: ldc2_w 3104507691874829249
      // 30: lload 1
      // 31: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: bipush 0
      // 38: goto 50
      // 3b: ldc2_w 3104507691874829249
      // 3e: lload 1
      // 3f: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: aload 4
      // 47: ldc2_w 3101840851113225098
      // 4a: lload 1
      // 4b: invokedynamic À (Ljava/lang/Object;JJ)I bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: ireturn
      // try (14 -> 18): 19 java/lang/IllegalArgumentException
      // try (17 -> 25): 25 java/lang/IllegalArgumentException
   }

   public long R() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Po.a J
      // 003: ldc2_w 38708580529228
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 19067569944279
      // 00d: lxor
      // 00e: lstore 3
      // 00f: dup2
      // 010: ldc2_w 21946085837399
      // 013: lxor
      // 014: lstore 5
      // 016: pop2
      // 017: ldc2_w 8518290876739043541
      // 01a: lload 1
      // 01b: invokedynamic ò (JJ)Z bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: aload 0
      // 021: lload 5
      // 023: bipush 1
      // 024: anewarray 4
      // 027: dup_x2
      // 028: dup_x2
      // 029: pop
      // 02a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 02d: bipush 0
      // 02e: swap
      // 02f: aastore
      // 030: ldc2_w 8515127330561858080
      // 033: lload 1
      // 034: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: istore 7
      // 03b: bipush 0
      // 03c: istore 8
      // 03e: iload 8
      // 040: aload 0
      // 041: getfield a/Po.g [La/aO;
      // 044: arraylength
      // 045: if_icmpge 140
      // 048: aload 0
      // 049: iload 7
      // 04b: ifne 141
      // 04e: getfield a/Po.g [La/aO;
      // 051: iload 8
      // 053: aaload
      // 054: astore 9
      // 056: iload 7
      // 058: ifne 13b
      // 05b: aload 0
      // 05c: getfield a/Po.F [Z
      // 05f: iload 8
      // 061: baload
      // 062: ifeq 138
      // 065: goto 072
      // 068: ldc2_w 8514619936284122878
      // 06b: lload 1
      // 06c: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: athrow
      // 072: aload 9
      // 074: iload 7
      // 076: ifne 10c
      // 079: goto 086
      // 07c: ldc2_w 8514619936284122878
      // 07f: lload 1
      // 080: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: athrow
      // 086: ifnull 0cb
      // 089: goto 096
      // 08c: ldc2_w 8514619936284122878
      // 08f: lload 1
      // 090: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: aload 9
      // 098: iload 7
      // 09a: ifne 10c
      // 09d: goto 0aa
      // 0a0: ldc2_w 8514619936284122878
      // 0a3: lload 1
      // 0a4: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: athrow
      // 0aa: ldc2_w 8518218128562485554
      // 0ad: lload 1
      // 0ae: invokedynamic À (Ljava/lang/Object;JJ)J bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: aload 0
      // 0b4: getfield a/Po.w [J
      // 0b7: iload 8
      // 0b9: laload
      // 0ba: lcmp
      // 0bb: ifeq 138
      // 0be: goto 0cb
      // 0c1: ldc2_w 8514619936284122878
      // 0c4: lload 1
      // 0c5: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: athrow
      // 0cb: aload 0
      // 0cc: iload 7
      // 0ce: ifne 12f
      // 0d1: goto 0de
      // 0d4: ldc2_w 8514619936284122878
      // 0d7: lload 1
      // 0d8: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: athrow
      // 0de: iload 8
      // 0e0: lload 3
      // 0e1: bipush 2
      // 0e2: anewarray 4
      // 0e5: dup_x2
      // 0e6: dup_x2
      // 0e7: pop
      // 0e8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0eb: bipush 1
      // 0ec: swap
      // 0ed: aastore
      // 0ee: dup_x1
      // 0ef: swap
      // 0f0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f3: bipush 0
      // 0f4: swap
      // 0f5: aastore
      // 0f6: ldc2_w 8518182913824729860
      // 0f9: lload 1
      // 0fa: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)La/aO; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: goto 10c
      // 102: ldc2_w 8514619936284122878
      // 105: lload 1
      // 106: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: athrow
      // 10c: ifnonnull 121
      // 10f: aload 9
      // 111: ifnull 138
      // 114: goto 121
      // 117: ldc2_w 8514619936284122878
      // 11a: lload 1
      // 11b: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: athrow
      // 121: aload 0
      // 122: goto 12f
      // 125: ldc2_w 8514619936284122878
      // 128: lload 1
      // 129: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: athrow
      // 12f: dup
      // 130: getfield a/Po.q J
      // 133: lconst_1
      // 134: ladd
      // 135: putfield a/Po.q J
      // 138: iinc 8 1
      // 13b: iload 7
      // 13d: ifeq 03e
      // 140: aload 0
      // 141: getfield a/Po.r J
      // 144: aload 0
      // 145: getfield a/Po.q J
      // 148: ladd
      // 149: lreturn
      // try (46 -> 53): 54 java/lang/IllegalArgumentException
      // try (48 -> 61): 62 java/lang/IllegalArgumentException
      // try (58 -> 67): 68 java/lang/IllegalArgumentException
      // try (66 -> 75): 76 java/lang/IllegalArgumentException
      // try (72 -> 89): 90 java/lang/IllegalArgumentException
      // try (80 -> 97): 98 java/lang/IllegalArgumentException
      // try (94 -> 122): 123 java/lang/IllegalArgumentException
      // try (127 -> 130): 131 java/lang/IllegalArgumentException
      // try (128 -> 136): 137 java/lang/IllegalArgumentException
   }

   private void F(Object[] param1) {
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
      // 0c: getstatic a/Po.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -4751243686629535532
      // 15: lload 2
      // 16: invokedynamic ò (JJ)Z bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: istore 4
      // 1d: iload 4
      // 1f: aload 0
      // 20: getfield a/Po.j La/TO;
      // 23: ldc2_w -4749427824586764140
      // 26: lload 2
      // 27: invokedynamic À (Ljava/lang/Object;JJ)J bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: lstore 5
      // 2e: ifeq 78
      // 31: lload 5
      // 33: aload 0
      // 34: getfield a/Po.r J
      // 37: lcmp
      // 38: ifeq 7e
      // 3b: goto 48
      // 3e: ldc2_w -4753216755208530211
      // 41: lload 2
      // 42: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: aload 0
      // 49: getfield a/Po.G Ljava/util/Map;
      // 4c: invokeinterface java/util/Map.clear ()V 1
      // 51: aload 0
      // 52: getfield a/Po.z Ljava/util/Map;
      // 55: invokeinterface java/util/Map.clear ()V 1
      // 5a: aload 0
      // 5b: getfield a/Po.k Ljava/util/Map;
      // 5e: invokeinterface java/util/Map.clear ()V 1
      // 63: aload 0
      // 64: getfield a/Po.g [La/aO;
      // 67: aconst_null
      // 68: invokestatic java/util/Arrays.fill ([Ljava/lang/Object;Ljava/lang/Object;)V
      // 6b: goto 78
      // 6e: ldc2_w -4753216755208530211
      // 71: lload 2
      // 72: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: aload 0
      // 79: lload 5
      // 7b: putfield a/Po.r J
      // 7e: return
      // try (23 -> 29): 30 java/lang/IllegalArgumentException
      // try (24 -> 47): 48 java/lang/IllegalArgumentException
   }

   public Is h(IO var1) {
      long var2 = a ^ 17998754944717L;
      long var4 = var2 ^ 35869871483094L;
      a<"À">(this, new Object[]{var4}, 6100966113150515361L, var2);
      boolean var10000 = a<"ò">(6104135620809941588L, var2);
      Is var7 = this.G.get(var1);
      boolean var6 = var10000;

      try {
         if (var6) {
            return var7;
         }

         if (var7 != null) {
            return var7;
         }
      } catch (IllegalArgumentException var10) {
         throw a<"ò">(var10, 6101025998163721343L, var2);
      }

      pD var8 = a<"À">(this.j, a<"À">(var1, 6100802575039947267L, var2), 6103826569333778916L, var2);

      pD var10001;
      label27: {
         try {
            var12 = this.y;
            if (a<"À">(var1, 6100481735383366536L, var2) == 1.0F) {
               var10001 = var8;
               break label27;
            }
         } catch (IllegalArgumentException var9) {
            throw a<"ò">(var9, 6101025998163721343L, var2);
         }

         var10001 = a<"À">(var8, a<"À">(var1, 6100481735383366536L, var2), 6103715774975608622L, var2);
      }

      var7 = a<"À">(var12, var10001, 6100603471955513918L, var2);
      this.G.put(var1, var7);
      return var7;
   }

   public pD A(IO var1) {
      long var2 = a ^ 84535686343277L;
      long var4 = var2 ^ 136491042444406L;
      boolean var10000 = a<"ò">(7500291894405258996L, var2);
      a<"À">(this, new Object[]{var4}, 7496981447465698305L, var2);
      pD var7 = this.z.get(var1);
      boolean var6 = var10000;

      try {
         if (var6) {
            return var7;
         }

         if (var7 != null) {
            return var7;
         }
      } catch (IllegalArgumentException var10) {
         throw a<"ò">(var10, 7497207426887942367L, var2);
      }

      pD var8 = a<"À">(this.j, a<"À">(var1, 7496869549290053283L, var2), 7500034139854214468L, var2);

      label27: {
         try {
            if (a<"À">(var1, 7496557611414947624L, var2) == 1.0F) {
               var12 = var8;
               break label27;
            }
         } catch (IllegalArgumentException var9) {
            throw a<"ò">(var9, 7497207426887942367L, var2);
         }

         var12 = a<"À">(var8, a<"À">(var1, 7496557611414947624L, var2), 7499792539662531470L, var2);
      }

      var7 = var12;
      this.z.put(var1, var7);
      return var7;
   }

   public pD T(IO var1) {
      long var2 = a ^ 29792292359519L;
      long var4 = var2 ^ 48214171939652L;
      boolean var10000 = a<"ò">(-8133459055329926684L, var2);
      a<"À">(this, new Object[]{var4}, -8126473822868217037L, var2);
      boolean var6 = var10000;
      pD var7 = this.k.get(var1);

      try {
         if (!var6) {
            return var7;
         }

         if (var7 != null) {
            return var7;
         }
      } catch (IllegalArgumentException var8) {
         throw a<"ò">(var8, -8126400743728125971L, var2);
      }

      var7 = a<"À">(a<"À">(this.j, a<"À">(var1, -8126625850533693039L, var2), -8131479291195100554L, var2), 0.0, -8131589500301517636L, var2);
      this.k.put(var1, var7);
      return var7;
   }

   public Is h(IO var1, IO var2, float var3) {
      long var4 = a ^ 134789295741741L;
      long var6 = var4 ^ 113728671640736L;
      return a<"À">(
         this.y,
         a<"ò">(
            Math.toRadians(var3),
            new od[]{a<"À">(this, new Object[]{var6, var1}, -2785697767666307477L, var4), a<"À">(this, new Object[]{var6, var2}, -2785697767666307477L, var4)},
            null,
            -2786908499782326877L,
            var4
         ),
         -2789460721834991650L,
         var4
      );
   }

   private od X(Object[] param1) {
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
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast a/IO
      // 11: astore 2
      // 12: pop
      // 13: getstatic a/Po.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: lload 3
      // 1a: dup2
      // 1b: ldc2_w 8245298235432
      // 1e: lxor
      // 1f: lstore 5
      // 21: pop2
      // 22: ldc2_w 8612602346715994434
      // 25: lload 3
      // 26: invokedynamic ò (JJ)Z bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: bipush 1
      // 2c: anewarray 314
      // 2f: astore 8
      // 31: istore 7
      // 33: aload 0
      // 34: getfield a/Po.j La/TO;
      // 37: aload 2
      // 38: ldc2_w 8619422388242432311
      // 3b: lload 3
      // 3c: invokedynamic À (Ljava/lang/Object;JJ)La/c1; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: ldc2_w 8611186554801294032
      // 44: lload 3
      // 45: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pD; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: aload 8
      // 4c: lload 5
      // 4e: invokedynamic apply ([La/od;J)Ljava/util/function/UnaryOperator; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/Po.lambda$first$0 ([La/od;JLa/od;)La/od;, (La/od;)La/od; ]
      // 53: ldc2_w 8611608752481549669
      // 56: lload 3
      // 57: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pD; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: pop
      // 5d: aload 8
      // 5f: iload 7
      // 61: ifeq 8e
      // 64: bipush 0
      // 65: aaload
      // 66: ifnonnull 8c
      // 69: goto 76
      // 6c: ldc2_w 8619612278470123339
      // 6f: lload 3
      // 70: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: athrow
      // 76: ldc2_w 8617997092736067532
      // 79: lload 3
      // 7a: invokedynamic o (JJ)La/od; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: goto 90
      // 82: ldc2_w 8619612278470123339
      // 85: lload 3
      // 86: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: athrow
      // 8c: aload 8
      // 8e: bipush 0
      // 8f: aaload
      // 90: astore 9
      // 92: aload 2
      // 93: ldc2_w 8619171369654851772
      // 96: lload 3
      // 97: invokedynamic À (Ljava/lang/Object;JJ)F bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: fconst_1
      // 9d: fcmpl
      // 9e: ifne b0
      // a1: aload 9
      // a3: goto d2
      // a6: ldc2_w 8619612278470123339
      // a9: lload 3
      // aa: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af: athrow
      // b0: aload 9
      // b2: aload 9
      // b4: ldc2_w 8619362069966526949
      // b7: lload 3
      // b8: invokedynamic À (Ljava/lang/Object;JJ)F bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd: aload 2
      // be: ldc2_w 8619171369654851772
      // c1: lload 3
      // c2: invokedynamic À (Ljava/lang/Object;JJ)F bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c7: fmul
      // c8: f2d
      // c9: ldc2_w 8619769420230185403
      // cc: lload 3
      // cd: invokedynamic À (Ljava/lang/Object;DJJ)La/od; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d2: areturn
      // try (30 -> 52): 53 java/lang/IllegalArgumentException
      // try (49 -> 61): 61 java/lang/IllegalArgumentException
      // try (69 -> 78): 78 java/lang/IllegalArgumentException
   }

   public Is q(pD var1) {
      long var2 = a ^ 61787949309102L;
      return a<"À">(this.y, var1, 6830442095426951261L, var2);
   }

   public nP x(pD var1, vZ var2) {
      long var3 = a ^ 132076246230079L;
      return a<"À">(this.y, var1, var2, 2757970429426956272L, var3);
   }

   public CJs p(pD var1) {
      long var2 = a ^ 92829007919507L;
      return a<"À">(this.y, var1, -290678870756561464L, var2);
   }

   public @Nullable a1 Z(tG var1, float var2, fQ var3) {
      long var4 = a ^ 132554868748390L;
      return a<"À">(this, var1, var2, var3, false, 3610853787531299648L, var4);
   }

   public @Nullable a1 G(tG var1, float var2, fQ var3, boolean var4) {
      long var5 = a ^ 42746009136322L;
      return a<"À">(this, var1, var2, var3, var4, 0, -1243581014150328601L, var5);
   }

   public @Nullable a1 Y(tG param1, float param2, fQ param3, boolean param4, int param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Po.a J
      // 003: ldc2_w 12135248345893
      // 006: lxor
      // 007: lstore 6
      // 009: lload 6
      // 00b: dup2
      // 00c: ldc2_w 103978856046772
      // 00f: lxor
      // 010: lstore 8
      // 012: dup2
      // 013: ldc2_w 132471188887203
      // 016: lxor
      // 017: lstore 10
      // 019: pop2
      // 01a: aload 1
      // 01b: invokevirtual a/tG.ordinal ()I
      // 01e: getstatic a/Po.h [I
      // 021: arraylength
      // 022: imul
      // 023: iload 5
      // 025: lload 10
      // 027: bipush 2
      // 028: anewarray 4
      // 02b: dup_x2
      // 02c: dup_x2
      // 02d: pop
      // 02e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 031: bipush 1
      // 032: swap
      // 033: aastore
      // 034: dup_x1
      // 035: swap
      // 036: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 039: bipush 0
      // 03a: swap
      // 03b: aastore
      // 03c: ldc2_w -478404953009613233
      // 03f: lload 6
      // 041: invokedynamic ò (Ljava/lang/Object;JJ)I bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: iadd
      // 047: istore 13
      // 049: ldc2_w -477904557202944068
      // 04c: lload 6
      // 04e: invokedynamic ò (JJ)Z bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: aload 0
      // 054: iload 13
      // 056: lload 8
      // 058: bipush 2
      // 059: anewarray 4
      // 05c: dup_x2
      // 05d: dup_x2
      // 05e: pop
      // 05f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 062: bipush 1
      // 063: swap
      // 064: aastore
      // 065: dup_x1
      // 066: swap
      // 067: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 06a: bipush 0
      // 06b: swap
      // 06c: aastore
      // 06d: ldc2_w -485887571373755726
      // 070: lload 6
      // 072: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)La/aO; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: astore 14
      // 079: istore 12
      // 07b: aload 14
      // 07d: iload 12
      // 07f: ifne 0ab
      // 082: ifnonnull 0a0
      // 085: goto 093
      // 088: ldc2_w -485498680301383273
      // 08b: lload 6
      // 08d: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: athrow
      // 093: aconst_null
      // 094: areturn
      // 095: ldc2_w -485498680301383273
      // 098: lload 6
      // 09a: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: athrow
      // 0a0: aload 0
      // 0a1: getfield a/Po.i Ljava/util/List;
      // 0a4: iload 13
      // 0a6: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0ab: checkcast java/util/List
      // 0ae: astore 15
      // 0b0: bipush 0
      // 0b1: istore 16
      // 0b3: iload 16
      // 0b5: aload 15
      // 0b7: invokeinterface java/util/List.size ()I 1
      // 0bc: if_icmpge 172
      // 0bf: aload 15
      // 0c1: iload 16
      // 0c3: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0c8: checkcast a/a1
      // 0cb: iload 12
      // 0cd: ifne 182
      // 0d0: astore 17
      // 0d2: iload 12
      // 0d4: ifne 16d
      // 0d7: aload 17
      // 0d9: ldc2_w -484971252767606513
      // 0dc: lload 6
      // 0de: invokedynamic À (Ljava/lang/Object;JJ)F bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: fload 2
      // 0e4: fcmpl
      // 0e5: ifne 16a
      // 0e8: goto 0f6
      // 0eb: ldc2_w -485498680301383273
      // 0ee: lload 6
      // 0f0: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: athrow
      // 0f6: aload 17
      // 0f8: iload 12
      // 0fa: ifne 137
      // 0fd: goto 10b
      // 100: ldc2_w -485498680301383273
      // 103: lload 6
      // 105: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: athrow
      // 10b: ldc2_w -477816369393670514
      // 10e: lload 6
      // 110: invokedynamic À (Ljava/lang/Object;JJ)La/fQ; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: aload 3
      // 116: if_acmpne 16a
      // 119: goto 127
      // 11c: ldc2_w -485498680301383273
      // 11f: lload 6
      // 121: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: athrow
      // 127: aload 17
      // 129: goto 137
      // 12c: ldc2_w -485498680301383273
      // 12f: lload 6
      // 131: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: athrow
      // 137: iload 12
      // 139: ifne 169
      // 13c: ldc2_w -485666717927354527
      // 13f: lload 6
      // 141: invokedynamic À (Ljava/lang/Object;JJ)Z bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: iload 4
      // 148: if_icmpne 16a
      // 14b: goto 159
      // 14e: ldc2_w -485498680301383273
      // 151: lload 6
      // 153: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: athrow
      // 159: aload 17
      // 15b: goto 169
      // 15e: ldc2_w -485498680301383273
      // 161: lload 6
      // 163: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: athrow
      // 169: areturn
      // 16a: iinc 16 1
      // 16d: iload 12
      // 16f: ifeq 0b3
      // 172: aload 14
      // 174: fload 2
      // 175: aload 3
      // 176: iload 4
      // 178: ldc2_w -477669995551999254
      // 17b: lload 6
      // 17d: invokedynamic ò (Ljava/lang/Object;FLjava/lang/Object;ZJJ)La/a1; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: astore 16
      // 184: aload 15
      // 186: aload 16
      // 188: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 18d: pop
      // 18e: aload 16
      // 190: areturn
      // try (67 -> 71): 72 java/lang/IllegalArgumentException
      // try (70 -> 78): 78 java/lang/IllegalArgumentException
      // try (101 -> 110): 111 java/lang/IllegalArgumentException
      // try (103 -> 118): 119 java/lang/IllegalArgumentException
      // try (115 -> 128): 129 java/lang/IllegalArgumentException
      // try (123 -> 134): 135 java/lang/IllegalArgumentException
      // try (139 -> 146): 147 java/lang/IllegalArgumentException
      // try (141 -> 152): 153 java/lang/IllegalArgumentException
   }

   public int u(CharSequence var1) {
      long var2 = a ^ 28327299227386L;
      return a<"À">(this.j, var1, -2549949980931896886L, var2);
   }

   public float j(tG var1) {
      long var2 = a ^ 124794429423008L;
      return a<"À">(a<"À">(this.j, var1, -16520681046354170L, var2), -16448833156712777L, var2);
   }

   private @Nullable aO M(Object[] param1) {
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
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 2
      // 15: pop
      // 16: getstatic a/Po.a J
      // 19: lload 3
      // 1a: lxor
      // 1b: lstore 3
      // 1c: lload 3
      // 1d: dup2
      // 1e: ldc2_w 100321798986622
      // 21: lxor
      // 22: lstore 5
      // 24: pop2
      // 25: ldc2_w -2621580959351181956
      // 28: lload 3
      // 29: invokedynamic ò (JJ)Z bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: aload 0
      // 2f: getfield a/Po.F [Z
      // 32: iload 2
      // 33: bipush 1
      // 34: bastore
      // 35: aload 0
      // 36: getfield a/Po.g [La/aO;
      // 39: iload 2
      // 3a: aaload
      // 3b: astore 8
      // 3d: istore 7
      // 3f: aload 8
      // 41: iload 7
      // 43: ifne 85
      // 46: ifnonnull 88
      // 49: goto 56
      // 4c: ldc2_w -2629174390978890921
      // 4f: lload 3
      // 50: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: aload 0
      // 57: iload 2
      // 58: lload 5
      // 5a: bipush 2
      // 5b: anewarray 4
      // 5e: dup_x2
      // 5f: dup_x2
      // 60: pop
      // 61: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 64: bipush 1
      // 65: swap
      // 66: aastore
      // 67: dup_x1
      // 68: swap
      // 69: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 6c: bipush 0
      // 6d: swap
      // 6e: aastore
      // 6f: ldc2_w -2621129819997763923
      // 72: lload 3
      // 73: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)La/aO; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: goto 85
      // 7b: ldc2_w -2629174390978890921
      // 7e: lload 3
      // 7f: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: athrow
      // 85: goto 8a
      // 88: aload 8
      // 8a: areturn
      // try (38 -> 42): 43 java/lang/IllegalArgumentException
      // try (41 -> 68): 69 java/lang/IllegalArgumentException
   }

   private static int p(Object[] param0) {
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
      // 0a: lstore 1
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 3
      // 15: pop
      // 16: getstatic a/Po.a J
      // 19: lload 1
      // 1a: lxor
      // 1b: lstore 1
      // 1c: ldc2_w -5942111666691990677
      // 1f: lload 1
      // 20: invokedynamic ò (JJ)Z bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: bipush 0
      // 26: istore 5
      // 28: istore 4
      // 2a: iload 5
      // 2c: getstatic a/Po.h [I
      // 2f: arraylength
      // 30: if_icmpge 6d
      // 33: getstatic a/Po.h [I
      // 36: iload 5
      // 38: iaload
      // 39: iload 4
      // 3b: lload 1
      // 3c: lconst_1
      // 3d: lcmp
      // 3e: iflt 45
      // 41: ifne 64
      // 44: iload 3
      // 45: if_icmpne 65
      // 48: goto 55
      // 4b: ldc2_w -5939001919534447296
      // 4e: lload 1
      // 4f: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: iload 5
      // 57: goto 64
      // 5a: ldc2_w -5939001919534447296
      // 5d: lload 1
      // 5e: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: ireturn
      // 65: iinc 5 1
      // 68: iload 4
      // 6a: ifeq 2a
      // 6d: lload 1
      // 6e: ldc2_w -5620396792102459346
      // 71: lcmp
      // 72: ifle 33
      // 75: new java/lang/IllegalArgumentException
      // 78: dup
      // 79: iload 3
      // 7a: pop
      // 7b: aconst_null
      // 7c: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 7f: athrow
      // try (28 -> 39): 40 java/lang/IllegalArgumentException
      // try (37 -> 45): 46 java/lang/IllegalArgumentException
   }

   private @Nullable aO K(Object[] param1) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 2
      // 015: pop
      // 016: getstatic a/Po.a J
      // 019: lload 3
      // 01a: lxor
      // 01b: lstore 3
      // 01c: ldc2_w -9037561190899338122
      // 01f: lload 3
      // 020: invokedynamic ò (JJ)Z bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 025: aload 0
      // 026: getfield a/Po.j La/TO;
      // 029: aload 0
      // 02a: getfield a/Po.d [La/tG;
      // 02d: iload 2
      // 02e: getstatic a/Po.h [I
      // 031: arraylength
      // 032: idiv
      // 033: aaload
      // 034: ldc2_w -9040359025489302967
      // 037: lload 3
      // 038: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)La/t_; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: ldc2_w -9040288794465269791
      // 040: lload 3
      // 041: invokedynamic À (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: astore 6
      // 048: getstatic a/Po.h [I
      // 04b: iload 2
      // 04c: getstatic a/Po.h [I
      // 04f: arraylength
      // 050: irem
      // 051: iaload
      // 052: istore 7
      // 054: aconst_null
      // 055: astore 8
      // 057: bipush 0
      // 058: istore 9
      // 05a: istore 5
      // 05c: iload 9
      // 05e: aload 6
      // 060: invokeinterface java/util/List.size ()I 1
      // 065: if_icmpge 115
      // 068: iload 5
      // 06a: ifne 12e
      // 06d: aload 6
      // 06f: iload 9
      // 071: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 076: checkcast a/CFp
      // 079: astore 10
      // 07b: aload 0
      // 07c: getfield a/Po.y La/se;
      // 07f: iload 7
      // 081: ifne 093
      // 084: aload 10
      // 086: goto 0a7
      // 089: ldc2_w -9040646221051368867
      // 08c: lload 3
      // 08d: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: athrow
      // 093: new a/CFp
      // 096: dup
      // 097: aload 10
      // 099: ldc2_w -9038164034311102912
      // 09c: lload 3
      // 09d: invokedynamic À (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: iload 7
      // 0a4: invokespecial a/CFp.<init> (Ljava/lang/String;I)V
      // 0a7: ldc2_w -9040565251063972766
      // 0aa: lload 3
      // 0ab: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)La/L4; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: astore 11
      // 0b2: iload 5
      // 0b4: lload 3
      // 0b5: lconst_1
      // 0b6: lcmp
      // 0b7: ifle 112
      // 0ba: ifne 110
      // 0bd: aload 11
      // 0bf: ifnull 10d
      // 0c2: goto 0cf
      // 0c5: ldc2_w -9040646221051368867
      // 0c8: lload 3
      // 0c9: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: athrow
      // 0cf: aload 8
      // 0d1: iload 5
      // 0d3: ifne 105
      // 0d6: goto 0e3
      // 0d9: ldc2_w -9040646221051368867
      // 0dc: lload 3
      // 0dd: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: athrow
      // 0e3: ifnonnull 103
      // 0e6: goto 0f3
      // 0e9: ldc2_w -9040646221051368867
      // 0ec: lload 3
      // 0ed: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: athrow
      // 0f3: new java/util/ArrayList
      // 0f6: dup
      // 0f7: aload 6
      // 0f9: invokeinterface java/util/List.size ()I 1
      // 0fe: invokespecial java/util/ArrayList.<init> (I)V
      // 101: astore 8
      // 103: aload 8
      // 105: aload 11
      // 107: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 10c: pop
      // 10d: iinc 9 1
      // 110: iload 5
      // 112: ifeq 05c
      // 115: lconst_0
      // 116: lload 3
      // 117: lcmp
      // 118: ifgt 12e
      // 11b: aload 8
      // 11d: ifnonnull 12e
      // 120: aconst_null
      // 121: goto 137
      // 124: ldc2_w -9040646221051368867
      // 127: lload 3
      // 128: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: athrow
      // 12e: new a/aO
      // 131: dup
      // 132: aload 8
      // 134: invokespecial a/aO.<init> (Ljava/util/List;)V
      // 137: astore 9
      // 139: aload 0
      // 13a: getfield a/Po.g [La/aO;
      // 13d: iload 2
      // 13e: aload 9
      // 140: aastore
      // 141: aload 0
      // 142: getfield a/Po.i Ljava/util/List;
      // 145: iload 2
      // 146: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 14b: checkcast java/util/List
      // 14e: invokeinterface java/util/List.clear ()V 1
      // 153: aload 0
      // 154: getfield a/Po.w [J
      // 157: iload 2
      // 158: aload 9
      // 15a: iload 5
      // 15c: ifne 17f
      // 15f: ifnonnull 17d
      // 162: goto 16f
      // 165: ldc2_w -9040646221051368867
      // 168: lload 3
      // 169: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: athrow
      // 16f: lconst_0
      // 170: goto 188
      // 173: ldc2_w -9040646221051368867
      // 176: lload 3
      // 177: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: athrow
      // 17d: aload 9
      // 17f: ldc2_w -9037062192990548591
      // 182: lload 3
      // 183: invokedynamic À (Ljava/lang/Object;JJ)J bsm=a/Po.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: lastore
      // 189: aload 9
      // 18b: areturn
      // try (60 -> 66): 66 java/lang/IllegalArgumentException
      // try (82 -> 90): 91 java/lang/IllegalArgumentException
      // try (88 -> 98): 99 java/lang/IllegalArgumentException
      // try (95 -> 104): 105 java/lang/IllegalArgumentException
      // try (126 -> 130): 130 java/lang/IllegalArgumentException
      // try (139 -> 157): 158 java/lang/IllegalArgumentException
      // try (156 -> 164): 164 java/lang/IllegalArgumentException
   }

   static {
      long var11 = a ^ 6709700041173L;
      a();
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var11 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var0 = new long[4];
      int var4 = 0;
      String var5 = "xÛéÌRÖ¯\u009f\u0013sB\u0001\u0010\u0000gb";
      int var6 = "xÛéÌRÖ¯\u009f\u0013sB\u0001\u0010\u0000gb".length();
      byte var3 = 0;

      label24:
      while (true) {
         int var10001 = var3;
         var3 += 8;
         byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
         long[] var14 = var0;
         var10001 = var4++;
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
            byte[] var10 = var1.doFinal(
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
                  if (var3 >= var6) {
                     h = new int[]{0, (int)var0[0], (int)var0[1], (int)var0[3], (int)var0[2]};
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var3 < var6) {
                     continue label24;
                  }

                  var5 = "êÙ\u009c¥\u0093õö\u008aOÜÿö¼ï¾P";
                  var6 = "êÙ\u009c¥\u0093õö\u008aOÜÿö¼ï¾P".length();
                  var3 = 0;
            }

            byte var16 = var3;
            var3 += 8;
            var7 = var5.substring(var16, var3).getBytes("ISO-8859-1");
            var14 = var0;
            var10001 = var4++;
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
         case 0 -> 12;
         case 1 -> 28;
         case 2 -> 16;
         case 3 -> 14;
         case 4 -> 13;
         case 5 -> 40;
         case 6 -> 4;
         case 7 -> 62;
         case 8 -> 34;
         case 9 -> 10;
         case 10 -> 57;
         case 11 -> 7;
         case 12 -> 41;
         case 13 -> 32;
         case 14 -> 2;
         case 15 -> 45;
         case 16 -> 55;
         case 17 -> 36;
         case 18 -> 47;
         case 19 -> 25;
         case 20 -> 33;
         case 21 -> 29;
         case 22 -> 6;
         case 23 -> 18;
         case 24 -> 42;
         case 25 -> 50;
         case 26 -> 23;
         case 27 -> 5;
         case 28 -> 8;
         case 29 -> 60;
         case 30 -> 15;
         case 31 -> 56;
         case 32 -> 44;
         case 33 -> 46;
         case 34 -> 31;
         case 35 -> 58;
         case 36 -> 9;
         case 37 -> 48;
         case 38 -> 27;
         case 39 -> 52;
         case 40 -> 35;
         case 41 -> 39;
         case 42 -> 17;
         case 43 -> 0;
         case 44 -> 49;
         case 45 -> 1;
         case 46 -> 11;
         case 47 -> 63;
         case 48 -> 61;
         case 49 -> 22;
         case 50 -> 26;
         case 51 -> 20;
         case 52 -> 37;
         case 53 -> 38;
         case 54 -> 51;
         case 55 -> 59;
         case 56 -> 53;
         case 57 -> 3;
         case 58 -> 54;
         case 59 -> 21;
         case 60 -> 24;
         case 61 -> 30;
         case 62 -> 19;
         default -> 43;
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
      b[0] = "MUe\u007f";
      b[1] = "\u0012\u0003A9";
      b[2] = "V6\u0017k";
      b[3] = "\u000f6\u0019A";
      b[4] = "DGT!";
      b[5] = "dgw\u001f";
      b[6] = float.class;
      c[6] = "java/lang/Float";
      b[7] = "BPvD";
      b[8] = boolean.class;
      c[8] = "java/lang/Boolean";
      b[9] = int.class;
      c[9] = "java/lang/Integer";
      b[10] = "\u0004mlD";
      b[11] = "@\u0012el";
      b[12] = "\u0002Wj.";
      b[13] = "^\u001an\u000b";
      b[14] = "H\\+8";
      b[15] = "{AV?\u0001OpNGpfO}EG?CbcGU3JMeeX=JSeIO0";
      b[16] = double.class;
      c[16] = "java/lang/Double";
      b[17] = "\u0007Vg\t~Wrvl\u0006o\u0018\u0013xg\rkBg";
      b[18] = void.class;
      c[18] = "java/lang/Void";
      b[19] = "<:,\r";
      b[20] = "[-GZ;\u0013P\"V\u0015V\u0017P>b^d\nT\"R^";
      b[21] = "[\u000e\f\u0001";
      b[22] = "U\u007fO{";
      b[23] = "\u0006T.z1\u001ast%u U\u0012z.~$\u000ff";
      b[24] = "4p\u0002\u0011\"SAP\t\u001e3\u001c ^\u0002\u00157FT";
      b[25] = long.class;
      c[25] = "java/lang/Long";
      b[26] = "UY;j";
      b[27] = "\u0014\fP:E@t";
      b[28] = "\u0010c";
      b[29] = "h-<H";
      b[30] = "L\t\u001ceDh9)\u0017jU'X'\u001caQ},";
      b[31] = "srf\u0002";
      b[32] = "Yt\u0015~\u0015";
      b[33] = "&_\u001fH&\u001aS\u007f\u0014G7U2q\u001fL3\u000fF";
      b[34] = "\u0016#Ir";
      b[35] = "\"7\f\tfW<?\u0016F.W&5\u000e\u0001'Lf\u0003\u0014\t:[\u0007&\u001f\u001a)V'$";
      b[36] = ":h\u0007\u0000\\7$`\u001dO>+#}";
      b[37] = "\"\u001bI\u0006t";
      b[38] = "\u0003?\u0016\n`L\b0\u0007E\u001dT\u001b7\u000e\f";
      b[39] = "$j\u0003N";
      b[40] = "e`Rx";
      b[41] = "]\u001fC)]g=";
      b[42] = "\u0014W\u0005Agv\u001fX\u0014\u000e\u0006x\u0014S\u0010T";
      b[43] = "\u0016uOr_q\u0003h\\u-\u0017\u0017\u000bHt\u0016v\u0002fX}H1n";
      b[44] = "IO;%)\"KL=|Y\u001a%\u001d\u007f\u007f>wH^}z?K";
      b[45] = "0J\u0015I*9'\u0002\nCI?KMD\u0017.{&\u000eF\u0012/G \u000e\u0005\u0017095\u000bGOI";
      b[46] = "\fd\u007f&\u0018\u0002Vlyjq\u001dm?vd\u000b\u000f\rk\u007fg\u0001r\f-x$\t\t\b%{?q\u0011Tkaf\f\u0012\u0011({[\u0012MSieb\u000f\u0002\rn\u001d";
      b[47] = "j+\u001dXX^0(E\u0007 `Q}X\fA\u000bo<F\u0019]1m:L\u0018\u001dUj$FX \f<\u007f\u0019\u0013\u0019Ro8^b\u001e\u000fh!\u001a\u000f]\rm &\\O\u0000.,\u001b\u001a\u001aR7F\u0019_\u0018V#>C\rB_Q";
      b[48] = "'\f;x[=tU=%b+\u0016\u0002\"\"\u0003>,\u0002<ySE/X\"!\u0018?sC.\u007fb";
      b[49] = "P\u0017cI\u001b\u007f\u0003Ne\u0014\"jaNgIA?PS4S\u0019\u0007";
      b[50] = "\u0000'm\u001beX\u001dtwC]8fzcI\"\u0003[<6\u001b;i";
      b[51] = "J\"+=A&]j47\"81%zcEd\\fxfDX";
      b[52] = "^\t\u0012AqL\u001e\u001bC!\u007f'Y\u0012\r\u0019e]\u0005\t\u0001G\u001f\u001e\u0010\u0007BXnY\\\u0015\u000e!%AP\b\u0017SrI\u0006\u001ds";
      b[53] = "t[o\u001a7`.X7EOwOPj\u0010+pu\u00072O3\u000fqYe_%27\f7FO";
      b[54] = "`}*~\u001c/3$,#%\fQ\"&}\u001am4$#`\u001aW";
      b[55] = "\u0010\u0014(\u0012`pL\u000f$L\u001aa)\u0015=\u0015`wIA4\u0016j\n\u0010\u0014(\u0012`pL\u000f$L\u001a";
      b[56] = "KMW>\u0015\"\u0011N\u000fam\u0002p\u001b\u0012j\fwNZ\f\u007f\u0010ML\\\u0006~P)KB\f>mp\u001d\u0019SuT.N^\u0014\u0004SsIGPi\u0010qLFl;Pu\u0017R\u0014a\u0002/\u001e ";
      b[57] = "%x\f'\u0016M\u007f{Txnr\u001es\t-\n]$$Qr\u0012\"zw] \u000fK{i^cn";
      b[58] = "\u000bhkbI\\Qk3=1p0cnhUL\n467M3^{<`A\u0002M|?>1";
      b[59] = "vag^\u0000]efd\u0000p\u0007\u0018\u007f`\u0004OV}ye\u0019Ol";
      b[60] = "\u0002ta\b\u0018\u0001\u0000wgQh\u0005n&%R\u000fT\u0003e'W\u000eh";
      b[61] = "\u0006&!drX\\t{m\u0000ck\u001b$n9\u001fH\"z=~X9";
      b[62] = ">\u0000= \u0004;b\u001b1~~0\u0007\f8g\u000e#f\u0011 eDA>\u0000= \u0004;b\u001b1~~";
      b[63] = "\u000f\u000e\u001d\n\tWU\\G\u0003{M0][\u0001C_\u0001N\\\u0002\u001d/\fOO\u0017FK\u000bQEW{\u0012]\n\u001a\u001cBL\u000eM]mE\u0011\tT\u0019\u0000\u0006\u0013\fU%RF\u0017WA]\b\u0014M^3";
      b[64] = "\u001a|#JDFZnr*U-\u001dg<\u0012PWA|0L*HC0.VK\u0015Ov9*";
      b[65] = "Sd~]nK\u0007{!\u001dQT]\u0018\"\u001e;^Q|%\u00001\u001el";
      b[66] = "8\u00197 ?0x\u000bf@\u0018[?\u0002(x+!c\u0019$&Qkz\u00136/8=`Rl@";
      b[67] = "XE[\\\u000f,\u0002F\u0003\u0003w\u0006cN^V\u0013<Y\u0019\u0006\t\u000bC\rV\f^\u0007r\u001eQ\u000f\u0000w";
      b[68] = "b`b\rt619dPM2Sd{\u0002,tm%e\u00170N=bgU*)j-a\u0003M";
      b[69] = "R\u001e6r<,\u0005Q0$[\nd#,( ,\rFj68(<";
      b[70] = "5c\u000f\u0012|3t}\u001a\u000eFsgy\u001c\u001e=\rua\f\u0013>62 \u001eIF";
      b[71] = "i\u0019\u0017H:I>V\u0011\u001e]|8$I\r7T:@N\u0013=\u0014\u0007";
      b[72] = "8\u0003KCcob\u0000\u0013\u001c\u001bi\u0003\u0007\n\u0019yinV\u001eCd\u0000j\u0014\u0010\u001brm;\u0000J\u0006\u001b";
      b[73] = "g=\r;?6'/\\[1]!3\u0012$#c4.\u0001#Q'92\u0003fa`6&P[";
      b[74] = "^Y\u0000\u000f{\u001d_G\u0003L\u001a\u0011:Q\u0001\r`\tZ\u0005\b\u000ejt^Y\u0000\u000f{\u001d_G\u0003L\u001a";
      b[75] = "dxXr\u001617!^//*U*\u0003mHv:(Bl]Ik(\u000elEt-}\\u/";
      b[76] = "b\u001c\u0013/FZc\u0002\u0010l'h\u0006B\u0005x]\u000ebE\u001br\u001d3";
      b[77] = "\u0006E\u0012\u0006\tlRZMF6Mv9CG\rbB\u0003CYV29";
      b[78] = "\u007f}7\u0012?y%/m\u001bM]>@1Ktf|-rIqg@";
      b[79] = "@u?zC\u0014\u001avg%;5{~:p_\u0004A)b/G{\u0010e{yB\u0005\u0005`9!;";
      b[80] = "\u0005iB#)A_;\u0018*[[{TF81C\u00070A&;\u0003:";
      b[81] = "\u000fH39sZ\u000eV0z\u0012wkN;n/R\u0002O%ml";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, Po.class.getClassLoader());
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
            var12 = b(2996366004582465L, 0L);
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
            var23 = b(2996366004582465L, 0L);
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
            var23 = b(2996366004582465L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 239 && var8 != 'q' && var8 != 'o' && var8 != 'r') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 192) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 242) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 239) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'q') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'o') {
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
         throw new RuntimeException("a/Po" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
