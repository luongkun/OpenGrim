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
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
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
import org.jspecify.annotations.NonNull;

public class C0S<T> {
   private final Map<Long, is<T>> b = new LinkedHashMap<>();
   private double[] O;
   private Object[] y;
   private int e;
   private int h;
   private static boolean E;
   private static final long a = odd.TO(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map f = new HashMap(13);
   private static final long[] g;
   private static final ConcurrentMap i;
   private static final Map j;
   private static final Object[] k = new Object[52];
   private static final String[] l = new String[52];

   private C0S() {
   }

   public C0S<T> l(T param1, fV param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/C0S.a J
      // 03: ldc2_w 50177751981344
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 6247135120994076687
      // 0b: lload 3
      // 0c: invokedynamic Õ (JJ)Z bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 5
      // 13: aload 0
      // 14: aload 1
      // 15: aload 2
      // 16: ldc2_w 6250356253039357022
      // 19: lload 3
      // 1a: invokedynamic Ú (Ljava/lang/Object;JJ)D bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f: aload 2
      // 20: ldc2_w 6250002847319024261
      // 23: lload 3
      // 24: invokedynamic Ú (Ljava/lang/Object;JJ)D bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: aload 2
      // 2a: ldc2_w 6250911485748274506
      // 2d: lload 3
      // 2e: invokedynamic Ú (Ljava/lang/Object;JJ)D bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: aload 2
      // 34: ldc2_w 6247484635210406047
      // 37: lload 3
      // 38: invokedynamic Ú (Ljava/lang/Object;JJ)D bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: aload 2
      // 3e: ldc2_w 6246733908317807290
      // 41: lload 3
      // 42: invokedynamic Ú (Ljava/lang/Object;JJ)D bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: aload 2
      // 48: ldc2_w 6249911573496561171
      // 4b: lload 3
      // 4c: invokedynamic Ú (Ljava/lang/Object;JJ)D bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: ldc2_w 6250011879499761583
      // 54: lload 3
      // 55: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;DDDDDDJJ)La/C0S; bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: ldc2_w 6247258041874766548
      // 5d: lload 3
      // 5e: invokedynamic Õ (JJ)Z bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: ifeq 90
      // 66: iload 5
      // 68: ifeq 86
      // 6b: goto 78
      // 6e: ldc2_w 6247448301783537635
      // 71: lload 3
      // 72: invokedynamic Õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: bipush 0
      // 79: goto 87
      // 7c: ldc2_w 6247448301783537635
      // 7f: lload 3
      // 80: invokedynamic Õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: athrow
      // 86: bipush 1
      // 87: ldc2_w 6249147539833481223
      // 8a: lload 3
      // 8b: invokedynamic Õ (ZJJ)V bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: areturn
      // try (8 -> 43): 44 a/Pl
      // try (41 -> 50): 50 a/Pl
   }

   public Wy<T> P() {
      long var1 = a ^ 114987499397982L;
      long var3 = var1 ^ 49672549461376L;
      long var5 = var1 ^ 119725729869756L;
      boolean var7 = c<"Õ">(7551425506799990385L, var1);

      try {
         if (this.b.isEmpty()) {
            return c<"Õ">(7549073216638372933L, var1);
         }
      } catch (Pl var12) {
         throw c<"Õ">(var12, 7551727434307463581L, var1);
      }

      List var8 = new ArrayList<>(this.b.values());
      int var9 = 0;

      while (var8.size() > a<"p">(8651, 2173608193046368509L ^ var1) && var9 < a<"p">(13484, 200996669957031324L ^ var1)) {
         var8 = c<"Ú">(this, new Object[]{var5, var8}, 7551573272188820947L, var1);
         var9++;
         if (var7) {
            break;
         }
      }

      this.O = new double[this.h * a<"p">(30649, 6878050639978464908L ^ var1)];
      this.y = new Object[this.h];
      this.e = a<"p">(15564, 2371499520506908155L ^ var1);
      ArrayList var13 = new ArrayList(var8.size());

      for (is var11 : var8) {
         var13.add(c<"Ú">(this, new Object[]{var3, var11}, 7548963836586682041L, var1));
         if (var7) {
            break;
         }
      }

      return new Wy<>(this.O, this.y, List.copyOf(var13));
   }

   public C0S<T> a(T param1, double param2, double param4, double param6, double param8, double param10, double param12) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/C0S.a J
      // 003: ldc2_w 137291065638694
      // 006: lxor
      // 007: lstore 14
      // 009: lload 14
      // 00b: dup2
      // 00c: ldc2_w 44804723417781
      // 00f: lxor
      // 010: lstore 16
      // 012: dup2
      // 013: ldc2_w 139613548341913
      // 016: lxor
      // 017: lstore 18
      // 019: pop2
      // 01a: ldc2_w -813997920232691191
      // 01d: lload 14
      // 01f: invokedynamic Õ (JJ)Z bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: dload 2
      // 025: dload 8
      // 027: lload 16
      // 029: bipush 3
      // 02a: anewarray 5
      // 02d: dup_x2
      // 02e: dup_x2
      // 02f: pop
      // 030: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 033: bipush 2
      // 034: swap
      // 035: aastore
      // 036: dup_x2
      // 037: dup_x2
      // 038: pop
      // 039: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 03c: bipush 1
      // 03d: swap
      // 03e: aastore
      // 03f: dup_x2
      // 040: dup_x2
      // 041: pop
      // 042: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 045: bipush 0
      // 046: swap
      // 047: aastore
      // 048: ldc2_w -812007409975853718
      // 04b: lload 14
      // 04d: invokedynamic Õ (Ljava/lang/Object;JJ)I bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: istore 21
      // 054: dload 4
      // 056: dload 10
      // 058: lload 16
      // 05a: bipush 3
      // 05b: anewarray 5
      // 05e: dup_x2
      // 05f: dup_x2
      // 060: pop
      // 061: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 064: bipush 2
      // 065: swap
      // 066: aastore
      // 067: dup_x2
      // 068: dup_x2
      // 069: pop
      // 06a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 06d: bipush 1
      // 06e: swap
      // 06f: aastore
      // 070: dup_x2
      // 071: dup_x2
      // 072: pop
      // 073: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 076: bipush 0
      // 077: swap
      // 078: aastore
      // 079: ldc2_w -812007409975853718
      // 07c: lload 14
      // 07e: invokedynamic Õ (Ljava/lang/Object;JJ)I bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: istore 22
      // 085: dload 6
      // 087: dload 12
      // 089: lload 16
      // 08b: bipush 3
      // 08c: anewarray 5
      // 08f: dup_x2
      // 090: dup_x2
      // 091: pop
      // 092: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 095: bipush 2
      // 096: swap
      // 097: aastore
      // 098: dup_x2
      // 099: dup_x2
      // 09a: pop
      // 09b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 09e: bipush 1
      // 09f: swap
      // 0a0: aastore
      // 0a1: dup_x2
      // 0a2: dup_x2
      // 0a3: pop
      // 0a4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0a7: bipush 0
      // 0a8: swap
      // 0a9: aastore
      // 0aa: ldc2_w -812007409975853718
      // 0ad: lload 14
      // 0af: invokedynamic Õ (Ljava/lang/Object;JJ)I bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: istore 23
      // 0b6: iload 21
      // 0b8: iload 22
      // 0ba: lload 18
      // 0bc: iload 23
      // 0be: bipush 4
      // 0bf: anewarray 5
      // 0c2: dup_x1
      // 0c3: swap
      // 0c4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c7: bipush 3
      // 0c8: swap
      // 0c9: aastore
      // 0ca: dup_x2
      // 0cb: dup_x2
      // 0cc: pop
      // 0cd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d0: bipush 2
      // 0d1: swap
      // 0d2: aastore
      // 0d3: dup_x1
      // 0d4: swap
      // 0d5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d8: bipush 1
      // 0d9: swap
      // 0da: aastore
      // 0db: dup_x1
      // 0dc: swap
      // 0dd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e0: bipush 0
      // 0e1: swap
      // 0e2: aastore
      // 0e3: ldc2_w -810655180833678852
      // 0e6: lload 14
      // 0e8: invokedynamic Õ (Ljava/lang/Object;JJ)J bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: lstore 24
      // 0ef: istore 20
      // 0f1: aload 0
      // 0f2: getfield a/C0S.b Ljava/util/Map;
      // 0f5: lload 24
      // 0f7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fa: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 0ff: checkcast a/is
      // 102: astore 26
      // 104: iload 20
      // 106: ifne 175
      // 109: aload 26
      // 10b: ifnonnull 146
      // 10e: goto 11c
      // 111: ldc2_w -813686578428021275
      // 114: lload 14
      // 116: invokedynamic Õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: athrow
      // 11c: new a/is
      // 11f: dup
      // 120: iload 21
      // 122: iload 22
      // 124: iload 23
      // 126: invokestatic java/util/List.of ()Ljava/util/List;
      // 129: new java/util/ArrayList
      // 12c: dup
      // 12d: invokespecial java/util/ArrayList.<init> ()V
      // 130: invokespecial a/is.<init> (IIILjava/util/List;Ljava/util/List;)V
      // 133: astore 26
      // 135: aload 0
      // 136: getfield a/C0S.b Ljava/util/Map;
      // 139: lload 24
      // 13b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 13e: aload 26
      // 140: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 145: pop
      // 146: aload 26
      // 148: ldc2_w -812511420918263164
      // 14b: lload 14
      // 14d: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: new a/pS
      // 155: dup
      // 156: aload 1
      // 157: dload 2
      // 158: dload 4
      // 15a: dload 6
      // 15c: dload 8
      // 15e: dload 10
      // 160: dload 12
      // 162: invokespecial a/pS.<init> (Ljava/lang/Object;DDDDDD)V
      // 165: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 16a: pop
      // 16b: aload 0
      // 16c: dup
      // 16d: getfield a/C0S.h I
      // 170: bipush 1
      // 171: iadd
      // 172: putfield a/C0S.h I
      // 175: aload 0
      // 176: iload 20
      // 178: ifeq 1b0
      // 17b: ldc2_w -813768993117407022
      // 17e: lload 14
      // 180: invokedynamic Õ (JJ)Z bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: ifeq 1a5
      // 188: goto 196
      // 18b: ldc2_w -813686578428021275
      // 18e: lload 14
      // 190: invokedynamic Õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: athrow
      // 196: bipush 0
      // 197: goto 1a6
      // 19a: ldc2_w -813686578428021275
      // 19d: lload 14
      // 19f: invokedynamic Õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: athrow
      // 1a5: bipush 1
      // 1a6: ldc2_w -813188611122946001
      // 1a9: lload 14
      // 1ab: invokedynamic Õ (ZJJ)V bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: areturn
      // try (150 -> 154): 155 a/Pl
      // try (199 -> 206): 207 a/Pl
      // try (202 -> 213): 213 a/Pl
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private List l(Object[] var1) {
      long var3 = (Long)var1[0];
      var3 = a ^ var3;
      long var5 = var3 ^ 128744641708536L;
      long var7 = var3 ^ 4251238847176L;
      boolean var10000 = c<"Õ">(5541779621524703082L, var3);
      LinkedHashMap var10 = new LinkedHashMap();
      boolean var9 = var10000;
      Iterator var11 = ((List)var1[1]).iterator();

      label24:
      while (true) {
         Object var17;
         if (var11.hasNext()) {
            var17 = var11.next();
         } else {
            var17 = this;
            if (var3 > 0L) {
               var20 = c<"Ú">(this, new Object[]{var10, var5}, 5541464966503795460L, var3);
               break;
            }
         }

         do {
            is var12 = (is)var17;
            int var18 = c<"Ú">(var12, 5540562777549765396L, var3) >> 1;
            int var10001 = c<"Ú">(var12, 5541934622727229069L, var3) >> 1;
            Object[] var10005 = new Object[]{null, null, null, c<"Ú">(var12, 5542793280532028136L, var3) >> 1};
            var10005[2] = var7;
            var10005[1] = var10001;
            var10005[0] = var18;
            long var13 = c<"Õ">(var10005, 5543513670093676973L, var3);
            List var19 = var10.computeIfAbsent(var13, C0S::lambda$merge$0);
            if (!var9) {
               return var19;
            }

            List var15 = var19;
            var15.add(var12);
            if (var9) {
               continue label24;
            }

            var17 = this;
         } while (var3 <= 0L);

         var20 = c<"Ú">(this, new Object[]{var10, var5}, 5541464966503795460L, var3);
         break;
      }

      return var20;
   }

   private @NonNull List R(Object[] param1) {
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
      // 004: checkcast java/util/Map
      // 007: astore 2
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 3
      // 012: pop
      // 013: getstatic a/C0S.a J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: ldc2_w -4141037278126893003
      // 01c: lload 3
      // 01d: invokedynamic Õ (JJ)Z bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: new java/util/ArrayList
      // 025: dup
      // 026: aload 2
      // 027: invokeinterface java/util/Map.size ()I 1
      // 02c: invokespecial java/util/ArrayList.<init> (I)V
      // 02f: astore 6
      // 031: istore 5
      // 033: aload 2
      // 034: invokeinterface java/util/Map.values ()Ljava/util/Collection; 1
      // 039: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 03e: astore 7
      // 040: aload 7
      // 042: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 047: ifeq 121
      // 04a: aload 7
      // 04c: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 051: checkcast java/util/List
      // 054: astore 8
      // 056: aload 8
      // 058: invokeinterface java/util/List.getFirst ()Ljava/lang/Object; 1
      // 05d: checkcast a/is
      // 060: astore 9
      // 062: aload 9
      // 064: ldc2_w -4140645447733776007
      // 067: lload 3
      // 068: invokedynamic Ú (Ljava/lang/Object;JJ)I bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: bipush 1
      // 06e: ishr
      // 06f: istore 10
      // 071: aload 9
      // 073: ldc2_w -4141736367371598624
      // 076: lload 3
      // 077: invokedynamic Ú (Ljava/lang/Object;JJ)I bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: bipush 1
      // 07d: ishr
      // 07e: istore 11
      // 080: aload 9
      // 082: ldc2_w -4141475997471010683
      // 085: lload 3
      // 086: invokedynamic Ú (Ljava/lang/Object;JJ)I bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: bipush 1
      // 08c: ishr
      // 08d: istore 12
      // 08f: aload 8
      // 091: invokeinterface java/util/List.size ()I 1
      // 096: iload 5
      // 098: lconst_1
      // 099: lload 3
      // 09a: lcmp
      // 09b: ifgt 0a2
      // 09e: ifne 11b
      // 0a1: bipush 1
      // 0a2: if_icmpne 0f5
      // 0a5: goto 0b2
      // 0a8: ldc2_w -4140714733771929639
      // 0ab: lload 3
      // 0ac: invokedynamic Õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: athrow
      // 0b2: aload 6
      // 0b4: new a/is
      // 0b7: dup
      // 0b8: iload 10
      // 0ba: iload 11
      // 0bc: iload 12
      // 0be: aload 9
      // 0c0: ldc2_w -4142141839846470571
      // 0c3: lload 3
      // 0c4: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: aload 9
      // 0cb: ldc2_w -4141784884165271368
      // 0ce: lload 3
      // 0cf: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: invokespecial a/is.<init> (IIILjava/util/List;Ljava/util/List;)V
      // 0d7: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0dc: lconst_0
      // 0dd: lload 3
      // 0de: lcmp
      // 0df: ifge 11e
      // 0e2: pop
      // 0e3: iload 5
      // 0e5: ifeq 11c
      // 0e8: goto 0f5
      // 0eb: ldc2_w -4140714733771929639
      // 0ee: lload 3
      // 0ef: invokedynamic Õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: athrow
      // 0f5: aload 6
      // 0f7: new a/is
      // 0fa: dup
      // 0fb: iload 10
      // 0fd: iload 11
      // 0ff: iload 12
      // 101: aload 8
      // 103: invokestatic java/util/List.of ()Ljava/util/List;
      // 106: invokespecial a/is.<init> (IIILjava/util/List;Ljava/util/List;)V
      // 109: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 10e: goto 11b
      // 111: ldc2_w -4140714733771929639
      // 114: lload 3
      // 115: invokedynamic Õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: athrow
      // 11b: pop
      // 11c: iload 5
      // 11e: ifeq 040
      // 121: aload 6
      // 123: ldc2_w 2619335608897158787
      // 126: lload 3
      // 127: lcmp
      // 128: ifle 054
      // 12b: areturn
      // try (63 -> 73): 74 a/Pl
      // try (71 -> 101): 102 a/Pl
      // try (78 -> 116): 117 a/Pl
   }

   private LT j(Object[] param1) {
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
      // 004: checkcast a/is
      // 007: astore 4
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: getstatic a/C0S.a J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: lload 2
      // 01b: dup2
      // 01c: ldc2_w 6104285531029
      // 01f: lxor
      // 020: lstore 5
      // 022: pop2
      // 023: ldc2_w 5681614037260701796
      // 026: lload 2
      // 027: invokedynamic Õ (JJ)Z bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: aload 0
      // 02d: getfield a/C0S.e I
      // 030: istore 8
      // 032: ldc2_w Infinity
      // 035: dstore 9
      // 037: istore 7
      // 039: ldc2_w Infinity
      // 03c: dstore 11
      // 03e: ldc2_w Infinity
      // 041: dstore 13
      // 043: ldc2_w -Infinity
      // 046: dstore 15
      // 048: ldc2_w -Infinity
      // 04b: dstore 17
      // 04d: ldc2_w -Infinity
      // 050: dstore 19
      // 052: invokestatic java/util/List.of ()Ljava/util/List;
      // 055: astore 21
      // 057: aload 4
      // 059: iload 7
      // 05b: ifne 08b
      // 05e: ldc2_w 5680471403879433220
      // 061: lload 2
      // 062: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: invokeinterface java/util/List.isEmpty ()Z 1
      // 06c: ifeq 1df
      // 06f: goto 07c
      // 072: ldc2_w 5681300512857182088
      // 075: lload 2
      // 076: invokedynamic Õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: athrow
      // 07c: aload 4
      // 07e: goto 08b
      // 081: ldc2_w 5681300512857182088
      // 084: lload 2
      // 085: invokedynamic Õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: athrow
      // 08b: ldc2_w 5680268125902973161
      // 08e: lload 2
      // 08f: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 099: astore 22
      // 09b: aload 22
      // 09d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0a2: ifeq 1d2
      // 0a5: aload 22
      // 0a7: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0ac: checkcast a/pS
      // 0af: astore 23
      // 0b1: iload 7
      // 0b3: aload 0
      // 0b4: getfield a/C0S.e I
      // 0b7: sipush 30649
      // 0ba: ldc2_w 6878006247321215129
      // 0bd: lload 2
      // 0be: lxor
      // 0bf: invokedynamic p (IJ)I bsm=a/C0S.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: imul
      // 0c5: istore 24
      // 0c7: aload 0
      // 0c8: getfield a/C0S.O [D
      // 0cb: iload 24
      // 0cd: aload 23
      // 0cf: ldc2_w 5680698227705774387
      // 0d2: lload 2
      // 0d3: invokedynamic Ú (Ljava/lang/Object;JJ)D bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: dastore
      // 0d9: aload 0
      // 0da: getfield a/C0S.O [D
      // 0dd: iload 24
      // 0df: bipush 1
      // 0e0: iadd
      // 0e1: aload 23
      // 0e3: ldc2_w 5682179782216262317
      // 0e6: lload 2
      // 0e7: invokedynamic Ú (Ljava/lang/Object;JJ)D bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: dastore
      // 0ed: aload 0
      // 0ee: getfield a/C0S.O [D
      // 0f1: iload 24
      // 0f3: bipush 2
      // 0f4: iadd
      // 0f5: aload 23
      // 0f7: ldc2_w 5681694913697079099
      // 0fa: lload 2
      // 0fb: invokedynamic Ú (Ljava/lang/Object;JJ)D bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: dastore
      // 101: lconst_0
      // 102: lload 2
      // 103: lcmp
      // 104: ifgt 1cf
      // 107: aload 0
      // 108: getfield a/C0S.O [D
      // 10b: iload 24
      // 10d: bipush 3
      // 10e: iadd
      // 10f: aload 23
      // 111: ldc2_w 5680594351128140283
      // 114: lload 2
      // 115: invokedynamic Ú (Ljava/lang/Object;JJ)D bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: dastore
      // 11b: aload 0
      // 11c: getfield a/C0S.O [D
      // 11f: iload 24
      // 121: bipush 4
      // 122: iadd
      // 123: aload 23
      // 125: ldc2_w 5679730621982870938
      // 128: lload 2
      // 129: invokedynamic Ú (Ljava/lang/Object;JJ)D bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: dastore
      // 12f: aload 0
      // 130: getfield a/C0S.O [D
      // 133: iload 24
      // 135: bipush 5
      // 136: iadd
      // 137: aload 23
      // 139: ldc2_w 5681446366906049007
      // 13c: lload 2
      // 13d: invokedynamic Ú (Ljava/lang/Object;JJ)D bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: dastore
      // 143: aload 0
      // 144: getfield a/C0S.y [Ljava/lang/Object;
      // 147: aload 0
      // 148: dup
      // 149: getfield a/C0S.e I
      // 14c: dup_x1
      // 14d: bipush 1
      // 14e: iadd
      // 14f: putfield a/C0S.e I
      // 152: aload 23
      // 154: ldc2_w 5679765115699740866
      // 157: lload 2
      // 158: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: aastore
      // 15e: dload 9
      // 160: aload 23
      // 162: ldc2_w 5680698227705774387
      // 165: lload 2
      // 166: invokedynamic Ú (Ljava/lang/Object;JJ)D bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: invokestatic java/lang/Math.min (DD)D
      // 16e: dstore 9
      // 170: dload 11
      // 172: aload 23
      // 174: ldc2_w 5682179782216262317
      // 177: lload 2
      // 178: invokedynamic Ú (Ljava/lang/Object;JJ)D bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: invokestatic java/lang/Math.min (DD)D
      // 180: dstore 11
      // 182: dload 13
      // 184: aload 23
      // 186: ldc2_w 5681694913697079099
      // 189: lload 2
      // 18a: invokedynamic Ú (Ljava/lang/Object;JJ)D bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: invokestatic java/lang/Math.min (DD)D
      // 192: dstore 13
      // 194: ifne 30b
      // 197: dload 15
      // 199: aload 23
      // 19b: ldc2_w 5680594351128140283
      // 19e: lload 2
      // 19f: invokedynamic Ú (Ljava/lang/Object;JJ)D bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: invokestatic java/lang/Math.max (DD)D
      // 1a7: dstore 15
      // 1a9: iload 7
      // 1ab: dload 17
      // 1ad: aload 23
      // 1af: ldc2_w 5679730621982870938
      // 1b2: lload 2
      // 1b3: invokedynamic Ú (Ljava/lang/Object;JJ)D bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: invokestatic java/lang/Math.max (DD)D
      // 1bb: dstore 17
      // 1bd: dload 19
      // 1bf: aload 23
      // 1c1: ldc2_w 5681446366906049007
      // 1c4: lload 2
      // 1c5: invokedynamic Ú (Ljava/lang/Object;JJ)D bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ca: invokestatic java/lang/Math.max (DD)D
      // 1cd: dstore 19
      // 1cf: ifeq 09b
      // 1d2: lload 2
      // 1d3: ldc2_w 8244487511042318378
      // 1d6: lcmp
      // 1d7: ifge 30b
      // 1da: iload 7
      // 1dc: ifeq 30b
      // 1df: new java/util/ArrayList
      // 1e2: dup
      // 1e3: aload 4
      // 1e5: ldc2_w 5680471403879433220
      // 1e8: lload 2
      // 1e9: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ee: invokeinterface java/util/List.size ()I 1
      // 1f3: invokespecial java/util/ArrayList.<init> (I)V
      // 1f6: astore 22
      // 1f8: aload 4
      // 1fa: ldc2_w 5680471403879433220
      // 1fd: lload 2
      // 1fe: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 203: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 208: astore 23
      // 20a: aload 23
      // 20c: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 211: ifeq 2fe
      // 214: aload 23
      // 216: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 21b: checkcast a/is
      // 21e: astore 24
      // 220: iload 7
      // 222: aload 0
      // 223: lload 5
      // 225: aload 24
      // 227: bipush 2
      // 228: anewarray 5
      // 22b: dup_x1
      // 22c: swap
      // 22d: bipush 1
      // 22e: swap
      // 22f: aastore
      // 230: dup_x2
      // 231: dup_x2
      // 232: pop
      // 233: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 236: bipush 0
      // 237: swap
      // 238: aastore
      // 239: ldc2_w 5680840392009564332
      // 23c: lload 2
      // 23d: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)La/LT; bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 242: astore 25
      // 244: aload 22
      // 246: aload 25
      // 248: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 24d: pop
      // 24e: dload 9
      // 250: aload 25
      // 252: ldc2_w 5680554269402972114
      // 255: lload 2
      // 256: invokedynamic Ú (Ljava/lang/Object;JJ)La/fV; bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25b: ldc2_w 5680961570519741493
      // 25e: lload 2
      // 25f: invokedynamic Ú (Ljava/lang/Object;JJ)D bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: invokestatic java/lang/Math.min (DD)D
      // 267: dstore 9
      // 269: dload 11
      // 26b: aload 25
      // 26d: ldc2_w 5680554269402972114
      // 270: lload 2
      // 271: invokedynamic Ú (Ljava/lang/Object;JJ)La/fV; bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 276: ldc2_w 5681033574293535470
      // 279: lload 2
      // 27a: invokedynamic Ú (Ljava/lang/Object;JJ)D bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27f: invokestatic java/lang/Math.min (DD)D
      // 282: dstore 11
      // 284: dload 13
      // 286: aload 25
      // 288: ldc2_w 5680554269402972114
      // 28b: lload 2
      // 28c: invokedynamic Ú (Ljava/lang/Object;JJ)La/fV; bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 291: ldc2_w 5680410731562630433
      // 294: lload 2
      // 295: invokedynamic Ú (Ljava/lang/Object;JJ)D bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29a: invokestatic java/lang/Math.min (DD)D
      // 29d: dstore 13
      // 29f: dload 15
      // 2a1: aload 25
      // 2a3: ldc2_w 5680554269402972114
      // 2a6: lload 2
      // 2a7: lconst_0
      // 2a8: lload 2
      // 2a9: lcmp
      // 2aa: ifge 2e8
      // 2ad: invokedynamic Ú (Ljava/lang/Object;JJ)La/fV; bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b2: ldc2_w 5681550116878106868
      // 2b5: lload 2
      // 2b6: invokedynamic Ú (Ljava/lang/Object;JJ)D bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bb: invokestatic java/lang/Math.max (DD)D
      // 2be: dstore 15
      // 2c0: ifne 30b
      // 2c3: dload 17
      // 2c5: aload 25
      // 2c7: ldc2_w 5680554269402972114
      // 2ca: lload 2
      // 2cb: invokedynamic Ú (Ljava/lang/Object;JJ)La/fV; bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d0: ldc2_w 5682336509196221137
      // 2d3: lload 2
      // 2d4: invokedynamic Ú (Ljava/lang/Object;JJ)D bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d9: invokestatic java/lang/Math.max (DD)D
      // 2dc: dstore 17
      // 2de: iload 7
      // 2e0: dload 19
      // 2e2: aload 25
      // 2e4: ldc2_w 5680554269402972114
      // 2e7: lload 2
      // 2e8: invokedynamic Ú (Ljava/lang/Object;JJ)La/fV; bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ed: ldc2_w 5681089582140581496
      // 2f0: lload 2
      // 2f1: invokedynamic Ú (Ljava/lang/Object;JJ)D bsm=a/C0S.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f6: invokestatic java/lang/Math.max (DD)D
      // 2f9: dstore 19
      // 2fb: ifeq 20a
      // 2fe: aload 22
      // 300: lload 2
      // 301: lconst_0
      // 302: lcmp
      // 303: iflt 21b
      // 306: invokestatic java/util/List.copyOf (Ljava/util/Collection;)Ljava/util/List;
      // 309: astore 21
      // 30b: new a/LT
      // 30e: dup
      // 30f: new a/fV
      // 312: dup
      // 313: dload 9
      // 315: dload 11
      // 317: dload 13
      // 319: dload 15
      // 31b: dload 17
      // 31d: dload 19
      // 31f: invokespecial a/fV.<init> (DDDDDD)V
      // 322: iload 8
      // 324: aload 0
      // 325: getfield a/C0S.e I
      // 328: aload 21
      // 32a: invokespecial a/LT.<init> (La/fV;IILjava/util/List;)V
      // 32d: areturn
      // try (44 -> 52): 53 a/Pl
      // try (47 -> 58): 59 a/Pl
   }

   private static int T(Object[] var0) {
      double var1 = (Double)var0[0];
      double var3 = (Double)var0[1];
      long var5 = (Long)var0[2];
      var5 = a ^ var5;
      return Math.floorDiv((int)Math.floor((var1 + var3) * 0.5), a<"p">(24140, 2167375847192746534L ^ var5));
   }

   private static long F(Object[] var0) {
      long var3 = (Long)var0[2];
      int var1 = (Integer)var0[0];
      int var2 = (Integer)var0[3];
      int var5 = (Integer)var0[1];
      var3 = a ^ var3;
      return (var1 & b<"o">(5472, 5407726417096753941L ^ var3)) << a<"p">(9352, 6008853210559998152L ^ var3)
         | (var5 & b<"o">(14240, 7074166550635373012L ^ var3)) << a<"p">(7102, 970176646195009529L ^ var3)
         | var2 & b<"o">(5472, 5407726417096753941L ^ var3);
   }

   private static List lambda$merge$0(Long var0) {
      return new ArrayList();
   }

   public static void S(boolean var0) {
      E = var0;
   }

   public static boolean d() {
      return E;
   }

   public static boolean Z() {
      boolean var0 = d();
      return !var0;
   }

   static {
      long var22 = a ^ 110416942132637L;
      a();
      c<"Õ">(false, -6484014281421612870L, var22);
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var22 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var17 = new long[7];
      int var14 = 0;
      String var15 = "\u0099Ø¿\u008c4ú\u0083g\u0016¾\u0082üª¿(ùi|\f«\u0003\u001b<üÕNÐ\u000e»ÍÈ£øª\u009cÖAv\u0090}";
      int var16 = "\u0099Ø¿\u008c4ú\u0083g\u0016¾\u0082üª¿(ùi|\f«\u0003\u001b<üÕNÐ\u000e»ÍÈ£øª\u009cÖAv\u0090}".length();
      byte var13 = 0;

      label41:
      while (true) {
         int var10001 = var13;
         var13 += 8;
         byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
         long[] var25 = var17;
         var10001 = var14++;
         long var31 = (var18[0] & 255L) << 56
            | (var18[1] & 255L) << 48
            | (var18[2] & 255L) << 40
            | (var18[3] & 255L) << 32
            | (var18[4] & 255L) << 24
            | (var18[5] & 255L) << 16
            | (var18[6] & 255L) << 8
            | var18[7] & 255L;
         byte var34 = -1;

         while (true) {
            long var19 = var31;
            byte[] var21 = var11.doFinal(
               new byte[]{
                  (byte)(var19 >>> 56),
                  (byte)(var19 >>> 48),
                  (byte)(var19 >>> 40),
                  (byte)(var19 >>> 32),
                  (byte)(var19 >>> 24),
                  (byte)(var19 >>> 16),
                  (byte)(var19 >>> 8),
                  (byte)var19
               }
            );
            long var38 = (var21[0] & 255L) << 56
               | (var21[1] & 255L) << 48
               | (var21[2] & 255L) << 40
               | (var21[3] & 255L) << 32
               | (var21[4] & 255L) << 24
               | (var21[5] & 255L) << 16
               | (var21[6] & 255L) << 8
               | var21[7] & 255L;
            switch (var34) {
               case 0:
                  var25[var10001] = var38;
                  if (var13 >= var16) {
                     c = var17;
                     d = new ConcurrentHashMap();
                     j = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var22 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "Õ,\u008d¨¾ñ!\u0000@ Môõ\u001c×\u0016";
                     int var5 = "Õ,\u008d¨¾ñ!\u0000@ Môõ\u001c×\u0016".length();
                     byte var2 = 0;

                     do {
                        int var29 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var29, var2).getBytes("ISO-8859-1");
                        var29 = var3++;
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
                        var38 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var37 = -1;
                        var6[var29] = var38;
                     } while (var2 < var5);

                     g = var6;
                     i = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var25[var10001] = var38;
                  if (var13 < var16) {
                     continue label41;
                  }

                  var15 = "Cî¤-µºù\u0086äÖº\\\u0084x1Õ";
                  var16 = "Cî¤-µºù\u0086äÖº\\\u0084x1Õ".length();
                  var13 = 0;
            }

            byte var28 = var13;
            var13 += 8;
            var18 = var15.substring(var28, var13).getBytes("ISO-8859-1");
            var25 = var17;
            var10001 = var14++;
            var31 = (var18[0] & 255L) << 56
               | (var18[1] & 255L) << 48
               | (var18[2] & 255L) << 40
               | (var18[3] & 255L) << 32
               | (var18[4] & 255L) << 24
               | (var18[5] & 255L) << 16
               | (var18[6] & 255L) << 8
               | var18[7] & 255L;
            var34 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 6653;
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
         throw new RuntimeException("a/C0S", var15);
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
         throw new RuntimeException("a/C0S" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 970;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = i.get(var14);
      if (var10000 != null) {
         return (Long)var10000;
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
      long var5 = g[var3];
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
      Object[] var9 = (Object[])j.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            j.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/C0S", var15);
      }

      long var16 = (var10[0] & 255L) << 56
         | (var10[1] & 255L) << 48
         | (var10[2] & 255L) << 40
         | (var10[3] & 255L) << 32
         | (var10[4] & 255L) << 24
         | (var10[5] & 255L) << 16
         | (var10[6] & 255L) << 8
         | var10[7] & 255L;
      Long var17 = var16;
      var10000 = i.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Long)var10000;
   }

   private static long a(int var0, long var1, long var3, int var5, long var6) {
      if (var0 == var5 && var1 == var6) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static long b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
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
         throw new RuntimeException("a/C0S" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      }

      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 37;
         case 1 -> 0;
         case 2 -> 44;
         case 3 -> 33;
         case 4 -> 26;
         case 5 -> 28;
         case 6 -> 16;
         case 7 -> 39;
         case 8 -> 38;
         case 9 -> 7;
         case 10 -> 5;
         case 11 -> 41;
         case 12 -> 32;
         case 13 -> 62;
         case 14 -> 13;
         case 15 -> 57;
         case 16 -> 56;
         case 17 -> 52;
         case 18 -> 10;
         case 19 -> 48;
         case 20 -> 1;
         case 21 -> 49;
         case 22 -> 42;
         case 23 -> 46;
         case 24 -> 31;
         case 25 -> 51;
         case 26 -> 9;
         case 27 -> 17;
         case 28 -> 30;
         case 29 -> 19;
         case 30 -> 14;
         case 31 -> 63;
         case 32 -> 43;
         case 33 -> 4;
         case 34 -> 59;
         case 35 -> 55;
         case 36 -> 6;
         case 37 -> 18;
         case 38 -> 25;
         case 39 -> 53;
         case 40 -> 22;
         case 41 -> 12;
         case 42 -> 11;
         case 43 -> 15;
         case 44 -> 23;
         case 45 -> 35;
         case 46 -> 21;
         case 47 -> 45;
         case 48 -> 54;
         case 49 -> 60;
         case 50 -> 34;
         case 51 -> 20;
         case 52 -> 2;
         case 53 -> 50;
         case 54 -> 24;
         case 55 -> 40;
         case 56 -> 47;
         case 57 -> 61;
         case 58 -> 3;
         case 59 -> 8;
         case 60 -> 58;
         case 61 -> 27;
         case 62 -> 36;
         default -> 29;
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

      l[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      k[0] = "\tsjY\u0010";
      k[1] = "\"lYoUtWLR`D;6BYk@aB";
      k[2] = "m\u0004J\u0001\u00197s\fPN{+t\u0011";
      k[3] = "\u0004\u0007G@";
      k[4] = int.class;
      l[4] = "java/lang/Integer";
      k[5] = boolean.class;
      l[5] = "java/lang/Boolean";
      k[6] = "/.~=}[Z\u000eu2l\u0014;\u0000~9hNO";
      k[7] = long.class;
      l[7] = "java/lang/Long";
      k[8] = "$Bg\u0002";
      k[9] = void.class;
      l[9] = "java/lang/Void";
      k[10] = "\u0006%\u0003\u0019";
      k[11] = " rGU)@URLZ8\u000f4\\GQ<U@";
      k[12] = "/^(1";
      k[13] = double.class;
      l[13] = "java/lang/Double";
      k[14] = "ZuY`\u001c)QzH/}'ZqLu";
      k[15] = "UFm\u001c";
      k[16] = "N\thd";
      k[17] = "\u001f*%h\u0012oj\n.g\u0003 \u000b\u0004%l\u0007z\u007f";
      k[18] = "K4\u0018p\u001b\n>\u0014\u0013\u007f\nE_\u001a\u0018t\u000e\u001f+";
      k[19] = "=EO\u0010";
      k[20] = "Hyi^5 Dbu,PQB|y\u001d05Kav\u001c\nhJle\u0017t#Yh<,";
      k[21] = "Hj.\u0015~\u0014\u0018?8XO!z\u0004p\u0016\"\u0018[:pG+P!";
      k[22] = "a(<\u0000O\u0010#u0\u0017v\u0001_-0\u0007\b\u0016ny,\u001c\u0012ya{\"\f\u0010\u0004&k)\u0006v";
      k[23] = "\u0017\u001a\u0010\u0000KaE\u001d\u0013V&\u001fhqX\u0003K/]OXRBg'";
      k[24] = "Rb5-w8\u0003`1rF!8\u0006d-%d\u0002d%m)eh";
      k[25] = "\u0018J\u00108e_\u0014Q\fJ3.FV\u00017&^\u0004T\u001f'Z\u0011\u0019J\u00006*S\u001bT\u0010J";
      k[26] = "\tK/Ph/[L,\u0006\u0005QE gShaC\u001eg\u0002a)9";
      k[27] = "\u001b>Vs\u0005yKk@>4L\u001eP\bpYu\bn\b!P=r";
      k[28] = "4z7\u0010'\u0016d/!]\u0016#b\u0014i\u0013{\u001a'*iBrR]";
      k[29] = "\u0004^1x)b\bE-\nz\u0013^B%ty\"\n^>n\u0016";
      k[30] = "79\u0015&#:ud\u00191\u001a3\t<\u0019!d<8h\u0005:~S";
      k[31] = "+\u0013?bz\u0002'\b#\u0010!s!\u0016/!\u007f\u0017(\u000b  EJ)\u00063+;\u0001:\u0002j\u0010";
      k[32] = "#X\u0005bA5/C\u0019\u0010\u001cD)]\u0015!D  @\u001a ~.(XYu\u0010$?MU\u0010";
      k[33] = ">\u007f^;%!2dBIFP4zNx 4=gAy\u001ako`\n#x*/l\u000bI";
      k[34] = "\u000bD\u0001[\nQYC\u0002\rg/\u0001/IX\n\u001fA\u0011I\t\u0003W;";
      k[35] = "\\\u0012G\"\u0017\u000bN\u0016M%)(0\u0011P`\u0013PU\u0003Tj\u0014n";
      k[36] = "2\u0018f&U1`\u001fep8O<s.%U\u007fxM.t\\7\u0002";
      k[37] = "1\u0006\u000bv\u0002\u001bc\u0001\b oeamCu\u0002U{SC$\u000b\u001d\u0001";
      k[38] = "a\u0012J\u0014 vm\tVfv\u0007iQ\u001b\u0001nhc\u0014B\r\u001f6>\u0003U\u001c!6o\n\u001df.9m\u001c]X.hdT'W!jr\u0014\u0019Wpc:n\u0016XruzP\u0016\t{=\u0000_\u0019\u000bm}>_H\u0002%\u00071PJ\u0014e91\u0001C\\\u001ff|\u0003UYnjg\u001f'";
      k[39] = "A l}K=\u0010\"h\"z$?D=}\u0019a\u0011&|=\u0015`{";
      k[40] = "M\u007fD\u0017\u0005J\u001c}@H4o\u0014\u001b\u0017D]NLe\\WY\u0017w";
      k[41] = "Sv|s^#_m`\u00013R\tjh\u007f\u000ec]vsea";
      k[42] = "x4-V+R*3.\u0000F,'_eU+\u001c2ae\u0004\"TH";
      k[43] = "1t\u001e\fE\n`v\u001aSt\u0013F\u0010O\f\u0017Var\u000eL\u001bW\u000b";
      k[44] = "\u0012K*q6c\u0018\\?}SV;!f+*0\u0015\u001d4,)fx";
      k[45] = "P!\u001bV-4\u0001#\u001f\t\u001c\u0011\u001aEH\u0005u0Q;\u0003\u0016qij";
      k[46] = "r\u001dtn0!\"Hb#\u0001\u0014bs*ml-aM*<ee\u001b";
      k[47] = "\"P@;A\u0019r\u0005Vvp,+>\u001e8\u001d\u00151\u0000\u001ei\u0014]K";
      k[48] = "k\u001cC\u000e_R;IUCngkr\u001d\r\u0003^xL\u001d\\\n\u0016\u0002";
      k[49] = "Je\tP~\u0007F~\u0015\"\u001av\u0010y\u001d\\.GDe\u0006FAHFk\u0016D<\u000fV`\u001c\"";
      k[50] = "5+a\u001e\u0018]90}li,?.q]\u001dH63~\\'\u0011n,a\u001dU\u0013%kal";
      k[51] = "\\\u0002_{#l\fWI6\u0012^GlYy.uD\u0003S<wy5";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4], false, C0S.class.getClassLoader());
            k[var4] = var5;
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = l[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            k[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  k[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(1035715119161556L, 0L);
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = l[var4];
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
            k[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1035715119161556L, 0L);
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
                  k[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(1035715119161556L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 248 && var8 != 254 && var8 != 242 && var8 != 232) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)k[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 218) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 213) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)k[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 248) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 254) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 242) {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/C0S" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
