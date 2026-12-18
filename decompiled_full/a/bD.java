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
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Function;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class bD<T extends RV> extends AY {
   private static final String v;
   private final List<T> H = new ArrayList<>();
   private final List<T> s = Collections.unmodifiableList(this.H);
   private final Function<jW, T> N;
   private static final long a = odd.yD(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] i = new Object[8];
   private static final String[] j = new String[8];

   public bD(xr var1, N9 var2, Function<jW, T> var3) {
      super(var1, var2);
      this.N = var3;
   }

   public List<T> s() {
      return this.s;
   }

   @Override
   public List<AY> H() {
      long var1 = a ^ 27696835595178L;
      ArrayList var4 = new ArrayList();
      int var10000 = c<"m">(-7378359153093157484L, var1);
      Iterator var5 = this.H.iterator();
      int var3 = var10000;

      while (true) {
         if (var5.hasNext()) {
            RV var6 = (RV)var5.next();

            try {
               var8 = var4;
               if (var3 != 0) {
                  break;
               }

               var4.addAll(var6.U());
               if (var3 == 0) {
                  continue;
               }
            } catch (RuntimeException var7) {
               throw c<"m">(var7, -7378452863452204271L, var1);
            }
         }

         var8 = var4;
         break;
      }

      return var8;
   }

   @Override
   public List<Er> R() {
      long var1 = a ^ 129192783580460L;
      int var10000 = c<"m">(-6981439617767174697L, var1);
      ArrayList var4 = new ArrayList(this.H.size());
      Iterator var5 = this.H.iterator();
      int var3 = var10000;

      while (true) {
         if (var5.hasNext()) {
            RV var6 = (RV)var5.next();

            try {
               var8 = var4;
               if (var3 == 0) {
                  break;
               }

               var4.add(new Er(a.cb.q(var6.F()), var6.U()));
               if (var3 != 0) {
                  continue;
               }
            } catch (RuntimeException var7) {
               throw c<"m">(var7, -6981682756505651817L, var1);
            }
         }

         var8 = var4;
         break;
      }

      return var8;
   }

   public T a(jW var1) {
      long var2 = a ^ 35706486886485L;
      long var4 = var2 ^ 117303703184964L;
      RV var6 = this.q(new Object[]{var4, var1});
      this.H.add((T)var6);
      this.c();
      return (T)var6;
   }

   public void e(T param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bD.a J
      // 03: ldc2_w 114915395915719
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -2452231248861114564
      // 0b: lload 2
      // 0c: invokedynamic m (JJ)I bsm=a/bD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 0
      // 14: iload 4
      // 16: ifeq 40
      // 19: getfield a/bD.H Ljava/util/List;
      // 1c: aload 1
      // 1d: invokeinterface java/util/List.remove (Ljava/lang/Object;)Z 2
      // 22: ifeq 43
      // 25: goto 32
      // 28: ldc2_w -2452481001509488772
      // 2b: lload 2
      // 2c: invokedynamic m (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/bD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: athrow
      // 32: aload 0
      // 33: goto 40
      // 36: ldc2_w -2452481001509488772
      // 39: lload 2
      // 3a: invokedynamic m (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/bD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: invokevirtual a/bD.c ()V
      // 43: return
      // try (8 -> 15): 16 java/lang/RuntimeException
      // try (11 -> 21): 22 java/lang/RuntimeException
   }

   public void V(T param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bD.a J
      // 03: ldc2_w 138377512903586
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -1039493743417269415
      // 0b: lload 3
      // 0c: invokedynamic m (JJ)I bsm=a/bD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/bD.H Ljava/util/List;
      // 15: aload 1
      // 16: invokeinterface java/util/List.indexOf (Ljava/lang/Object;)I 2
      // 1b: istore 6
      // 1d: istore 5
      // 1f: iload 6
      // 21: iload 5
      // 23: ifeq 48
      // 26: ifge 37
      // 29: goto 36
      // 2c: ldc2_w -1039736830410630375
      // 2f: lload 3
      // 30: invokedynamic m (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/bD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: return
      // 37: iload 2
      // 38: i2l
      // 39: bipush 0
      // 3a: aload 0
      // 3b: getfield a/bD.H Ljava/util/List;
      // 3e: invokeinterface java/util/List.size ()I 1
      // 43: bipush 1
      // 44: isub
      // 45: invokestatic java/lang/Math.clamp (JII)I
      // 48: istore 7
      // 4a: iload 5
      // 4c: ifeq 88
      // 4f: iload 6
      // 51: iload 7
      // 53: if_icmpeq 8c
      // 56: goto 63
      // 59: ldc2_w -1039736830410630375
      // 5c: lload 3
      // 5d: invokedynamic m (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/bD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: aload 0
      // 64: getfield a/bD.H Ljava/util/List;
      // 67: iload 6
      // 69: invokeinterface java/util/List.remove (I)Ljava/lang/Object; 2
      // 6e: pop
      // 6f: aload 0
      // 70: getfield a/bD.H Ljava/util/List;
      // 73: iload 7
      // 75: aload 1
      // 76: invokeinterface java/util/List.add (ILjava/lang/Object;)V 3
      // 7b: goto 88
      // 7e: ldc2_w -1039736830410630375
      // 81: lload 3
      // 82: invokedynamic m (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/bD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: athrow
      // 88: aload 0
      // 89: invokevirtual a/bD.c ()V
      // 8c: return
      // try (13 -> 17): 18 java/lang/RuntimeException
      // try (33 -> 38): 39 java/lang/RuntimeException
      // try (35 -> 53): 54 java/lang/RuntimeException
   }

   public void U(T param1, String param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bD.a J
      // 03: ldc2_w 22979232701426
      // 06: lxor
      // 07: lstore 4
      // 09: lload 4
      // 0b: dup2
      // 0c: ldc2_w 133547798396604
      // 0f: lxor
      // 10: lstore 6
      // 12: pop2
      // 13: ldc2_w 703283707986811657
      // 16: lload 4
      // 18: invokedynamic m (JJ)I bsm=a/bD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: istore 8
      // 1f: aload 0
      // 20: iload 8
      // 22: ifeq 70
      // 25: getfield a/bD.H Ljava/util/List;
      // 28: aload 1
      // 29: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 2e: ifeq 73
      // 31: goto 3f
      // 34: ldc2_w 703254097980760905
      // 37: lload 4
      // 39: invokedynamic m (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/bD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: aload 1
      // 40: aload 2
      // 41: lload 6
      // 43: iload 3
      // 44: bipush 3
      // 45: anewarray 149
      // 48: dup_x1
      // 49: swap
      // 4a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4d: bipush 2
      // 4e: swap
      // 4f: aastore
      // 50: dup_x2
      // 51: dup_x2
      // 52: pop
      // 53: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 56: bipush 1
      // 57: swap
      // 58: aastore
      // 59: dup_x1
      // 5a: swap
      // 5b: bipush 0
      // 5c: swap
      // 5d: aastore
      // 5e: invokevirtual a/RV.b ([Ljava/lang/Object;)V
      // 61: aload 0
      // 62: goto 70
      // 65: ldc2_w 703254097980760905
      // 68: lload 4
      // 6a: invokedynamic m (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/bD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: invokevirtual a/bD.c ()V
      // 73: return
      // try (14 -> 21): 22 java/lang/RuntimeException
      // try (17 -> 52): 53 java/lang/RuntimeException
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private RV q(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      RV var6 = this.N.apply((jW)var1[1]);
      int var10000 = c<"m">(-5327544622768446245L, var2);
      this.y(var6.U());
      Iterator var7 = var6.U().iterator();
      int var5 = var10000;

      label20:
      while (true) {
         Object var11;
         if (var7.hasNext()) {
            var11 = var7.next();
         } else {
            var11 = var6;
            if (var2 >= 0L) {
               return var6;
            }
         }

         do {
            AY var8 = (AY)var11;
            bD var9 = this;
            var8.Z(() -> var9.c());
            if (var5 != 0) {
               continue label20;
            }

            var11 = var6;
         } while (var2 < 0L);

         return var6;
      }
   }

   @Override
   protected CJQ j() {
      long var1 = a ^ 96525790800444L;
      int var10000 = c<"m">(8650521952066726599L, var1);
      CJG var4 = new CJG();
      int var3 = var10000;

      for (RV var6 : this.H) {
         C0E var7 = Xj.p(var6.U());
         C0E var8 = new C0E();
         Iterator var9 = var6.Z().entrySet().iterator();

         while (true) {
            if (var9.hasNext()) {
               Entry var10 = (Entry)var9.next();

               try {
                  var12 = var8;
                  if (var3 == 0) {
                     break;
                  }

                  var8.n((String)var10.getKey(), (Number)var10.getValue());
                  if (var3 != 0) {
                     continue;
                  }
               } catch (RuntimeException var11) {
                  throw c<"m">(var11, 8650349234685694599L, var1);
               }
            }

            var12 = var7;
            break;
         }

         var12.w(b<"q">(15327, 1939371649135345289L ^ var1), var8);
         var4.e(var7);
         if (var3 == 0) {
            break;
         }
      }

      return var4;
   }

   @Override
   protected void r(CJQ param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/bD.a J
      // 003: ldc2_w 101348437949507
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 25269177731666
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 41268253125112
      // 014: lxor
      // 015: lstore 6
      // 017: pop2
      // 018: ldc2_w -1264517068912776579
      // 01b: lload 2
      // 01c: invokedynamic m (JJ)I bsm=a/bD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: istore 8
      // 023: aload 1
      // 024: invokevirtual a/CJQ.G ()Z
      // 027: ifne 035
      // 02a: return
      // 02b: ldc2_w -1264599815327595272
      // 02e: lload 2
      // 02f: invokedynamic m (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/bD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: athrow
      // 035: new java/util/ArrayList
      // 038: dup
      // 039: invokespecial java/util/ArrayList.<init> ()V
      // 03c: astore 9
      // 03e: aload 1
      // 03f: invokevirtual a/CJQ.n ()La/CJG;
      // 042: invokevirtual a/CJG.iterator ()Ljava/util/Iterator;
      // 045: astore 10
      // 047: aload 10
      // 049: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 04e: ifeq 115
      // 051: aload 10
      // 053: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 058: checkcast a/CJQ
      // 05b: astore 11
      // 05d: iload 8
      // 05f: ifne 12e
      // 062: aload 11
      // 064: iload 8
      // 066: ifne 09d
      // 069: goto 076
      // 06c: ldc2_w -1264599815327595272
      // 06f: lload 2
      // 070: invokedynamic m (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/bD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: athrow
      // 076: invokevirtual a/CJQ.p ()Z
      // 079: ifne 09b
      // 07c: goto 089
      // 07f: ldc2_w -1264599815327595272
      // 082: lload 2
      // 083: invokedynamic m (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/bD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: athrow
      // 089: iload 8
      // 08b: ifeq 047
      // 08e: goto 09b
      // 091: ldc2_w -1264599815327595272
      // 094: lload 2
      // 095: invokedynamic m (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/bD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: athrow
      // 09b: aload 11
      // 09d: invokevirtual a/CJQ.e ()La/C0E;
      // 0a0: astore 12
      // 0a2: aload 0
      // 0a3: getstatic a/LC.e La/CNH;
      // 0a6: invokestatic a/jW.N (La/CNH;)La/jW;
      // 0a9: lload 4
      // 0ab: dup2_x1
      // 0ac: pop2
      // 0ad: bipush 2
      // 0ae: anewarray 149
      // 0b1: dup_x1
      // 0b2: swap
      // 0b3: bipush 1
      // 0b4: swap
      // 0b5: aastore
      // 0b6: dup_x2
      // 0b7: dup_x2
      // 0b8: pop
      // 0b9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0bc: bipush 0
      // 0bd: swap
      // 0be: aastore
      // 0bf: invokevirtual a/bD.q ([Ljava/lang/Object;)La/RV;
      // 0c2: astore 13
      // 0c4: aload 13
      // 0c6: invokevirtual a/RV.U ()Ljava/util/List;
      // 0c9: aload 12
      // 0cb: invokestatic a/Xj.z (Ljava/lang/Iterable;La/CJQ;)V
      // 0ce: aload 0
      // 0cf: aload 13
      // 0d1: aload 12
      // 0d3: sipush 15327
      // 0d6: ldc2_w 1939366826369640694
      // 0d9: lload 2
      // 0da: lxor
      // 0db: invokedynamic q (IJ)Ljava/lang/String; bsm=a/bD.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: invokevirtual a/C0E.k (Ljava/lang/String;)La/CJQ;
      // 0e3: lload 6
      // 0e5: dup2_x1
      // 0e6: pop2
      // 0e7: bipush 3
      // 0e8: anewarray 149
      // 0eb: dup_x1
      // 0ec: swap
      // 0ed: bipush 2
      // 0ee: swap
      // 0ef: aastore
      // 0f0: dup_x2
      // 0f1: dup_x2
      // 0f2: pop
      // 0f3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f6: bipush 1
      // 0f7: swap
      // 0f8: aastore
      // 0f9: dup_x1
      // 0fa: swap
      // 0fb: bipush 0
      // 0fc: swap
      // 0fd: aastore
      // 0fe: invokevirtual a/bD.m ([Ljava/lang/Object;)V
      // 101: aload 9
      // 103: aload 13
      // 105: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 10a: pop
      // 10b: goto 110
      // 10e: astore 14
      // 110: iload 8
      // 112: ifeq 047
      // 115: aload 0
      // 116: getfield a/bD.H Ljava/util/List;
      // 119: invokeinterface java/util/List.clear ()V 1
      // 11e: aload 0
      // 11f: getfield a/bD.H Ljava/util/List;
      // 122: aload 9
      // 124: invokeinterface java/util/List.addAll (Ljava/util/Collection;)Z 2
      // 129: pop
      // 12a: aload 0
      // 12b: invokevirtual a/bD.c ()V
      // 12e: return
      // try (51 -> 60): 61 java/lang/RuntimeException
      // try (43 -> 53): 54 java/lang/RuntimeException
      // try (41 -> 46): 47 java/lang/RuntimeException
      // try (18 -> 22): 22 java/lang/RuntimeException
      // try (90 -> 130): 131 java/lang/RuntimeException
   }

   private void m(Object[] param1) {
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
      // 0c: bipush 2
      // 0d: aaload
      // 0e: checkcast a/CJQ
      // 11: astore 5
      // 13: dup
      // 14: bipush 0
      // 15: aaload
      // 16: checkcast a/RV
      // 19: astore 2
      // 1a: pop
      // 1b: getstatic a/bD.a J
      // 1e: lload 3
      // 1f: lxor
      // 20: lstore 3
      // 21: lload 3
      // 22: dup2
      // 23: ldc2_w 27143973069508
      // 26: lxor
      // 27: lstore 6
      // 29: pop2
      // 2a: ldc2_w 1565741384485818804
      // 2d: lload 3
      // 2e: invokedynamic m (JJ)I bsm=a/bD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: istore 8
      // 35: aload 5
      // 37: iload 8
      // 39: ifne 4e
      // 3c: ifnull 66
      // 3f: goto 4c
      // 42: ldc2_w 1565586058718035761
      // 45: lload 3
      // 46: invokedynamic m (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/bD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: aload 5
      // 4e: iload 8
      // 50: ifne 73
      // 53: invokevirtual a/CJQ.p ()Z
      // 56: ifne 71
      // 59: goto 66
      // 5c: ldc2_w 1565586058718035761
      // 5f: lload 3
      // 60: invokedynamic m (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/bD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: return
      // 67: ldc2_w 1565586058718035761
      // 6a: lload 3
      // 6b: invokedynamic m (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/bD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: athrow
      // 71: aload 5
      // 73: invokevirtual a/CJQ.e ()La/C0E;
      // 76: invokevirtual a/C0E.O ()Ljava/util/Set;
      // 79: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 7e: astore 9
      // 80: aload 9
      // 82: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 87: ifeq f6
      // 8a: aload 9
      // 8c: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 91: checkcast java/util/Map$Entry
      // 94: astore 10
      // 96: lconst_0
      // 97: aload 10
      // 99: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 9e: checkcast java/lang/String
      // a1: invokestatic a/D7.m (Ljava/lang/String;)La/D7;
      // a4: astore 11
      // a6: lload 3
      // a7: lcmp
      // a8: ifge e4
      // ab: aload 11
      // ad: ifnull f1
      // b0: aload 2
      // b1: aload 11
      // b3: invokevirtual a/D7.toString ()Ljava/lang/String;
      // b6: aload 10
      // b8: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // bd: checkcast a/CJQ
      // c0: invokevirtual a/CJQ.Q ()I
      // c3: lload 6
      // c5: dup2_x1
      // c6: pop2
      // c7: bipush 3
      // c8: anewarray 149
      // cb: dup_x1
      // cc: swap
      // cd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // d0: bipush 2
      // d1: swap
      // d2: aastore
      // d3: dup_x2
      // d4: dup_x2
      // d5: pop
      // d6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // d9: bipush 1
      // da: swap
      // db: aastore
      // dc: dup_x1
      // dd: swap
      // de: bipush 0
      // df: swap
      // e0: aastore
      // e1: invokevirtual a/RV.b ([Ljava/lang/Object;)V
      // e4: goto f1
      // e7: ldc2_w 1565586058718035761
      // ea: lload 3
      // eb: invokedynamic m (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/bD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f0: athrow
      // f1: iload 8
      // f3: ifeq 80
      // f6: return
      // try (32 -> 36): 37 java/lang/RuntimeException
      // try (42 -> 46): 47 java/lang/RuntimeException
      // try (44 -> 52): 52 java/lang/RuntimeException
      // try (77 -> 110): 111 java/lang/RuntimeException
   }

   static {
      a();
      long var0 = a ^ 19653330803545L;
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
      String var6 = "Ã1\u009b¢;\u0018·®muê\"\u0085\u0096Ë\u0014#\u0098¨M\u0096Ën·/\u00874Ý$q\u0085\r\u0018pßÌI$\u0017í\f0\u0013o\u0091~¤\u008e9\u0097\u0002g£»Î®\u0082";
      int var8 = "Ã1\u009b¢;\u0018·®muê\"\u0085\u0096Ë\u0014#\u0098¨M\u0096Ën·/\u00874Ý$q\u0085\r\u0018pßÌI$\u0017í\f0\u0013o\u0091~¤\u008e9\u0097\u0002g£»Î®\u0082"
         .length();
      char var5 = ' ';
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = b(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            c = var9;
            d = new ConcurrentHashMap();
            v = b<"q">(16121, 205226716046297803L ^ var0);
            return;
         }

         var5 = var6.charAt(var4);
      }
   }

   private static RuntimeException a(RuntimeException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 15706;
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
         throw new RuntimeException("a/bD", var11);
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
      String var13 = b(((Cipher)var4[0]).doFinal(var9));
      var10000 = d.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/bD" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      }

      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 30;
         case 1 -> 10;
         case 2 -> 37;
         case 3 -> 38;
         case 4 -> 20;
         case 5 -> 59;
         case 6 -> 46;
         case 7 -> 63;
         case 8 -> 4;
         case 9 -> 26;
         case 10 -> 55;
         case 11 -> 39;
         case 12 -> 41;
         case 13 -> 42;
         case 14 -> 14;
         case 15 -> 32;
         case 16 -> 51;
         case 17 -> 11;
         case 18 -> 0;
         case 19 -> 6;
         case 20 -> 8;
         case 21 -> 24;
         case 22 -> 45;
         case 23 -> 1;
         case 24 -> 5;
         case 25 -> 60;
         case 26 -> 13;
         case 27 -> 57;
         case 28 -> 47;
         case 29 -> 27;
         case 30 -> 40;
         case 31 -> 15;
         case 32 -> 16;
         case 33 -> 34;
         case 34 -> 29;
         case 35 -> 21;
         case 36 -> 54;
         case 37 -> 36;
         case 38 -> 18;
         case 39 -> 25;
         case 40 -> 22;
         case 41 -> 61;
         case 42 -> 56;
         case 43 -> 23;
         case 44 -> 2;
         case 45 -> 53;
         case 46 -> 9;
         case 47 -> 19;
         case 48 -> 3;
         case 49 -> 48;
         case 50 -> 33;
         case 51 -> 62;
         case 52 -> 31;
         case 53 -> 7;
         case 54 -> 12;
         case 55 -> 50;
         case 56 -> 52;
         case 57 -> 44;
         case 58 -> 28;
         case 59 -> 49;
         case 60 -> 43;
         case 61 -> 58;
         case 62 -> 35;
         default -> 17;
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

      j[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      i[0] = "XWxe";
      i[1] = "qeHF\u0016ZzjY\tjCupWJ]scg[WL_tj";
      i[2] = "/\u000epw";
      i[3] = int.class;
      j[3] = "java/lang/Integer";
      i[4] = "&02mxg-?#\"\u0019i&4'x";
      i[5] = "\u0017ey'/$\t:v_}YK>>0)b\u0016s|.\u0014`N;hb/=\u0003yv_";
      i[6] = "Hvw\u001cb^\u0015b(\u0006\u0000[q6}\u001dj\u001a\fs-\n1%";
      i[7] = ">C\rF\u0016pcWR\\tU\u0007\u0003\u0007G\u001e4zFWPE\u000b";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4], false, bD.class.getClassLoader());
            i[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = d(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            i[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  i[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(298618293370417L, 0L);
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = d(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = c(var23, var10, var15, var13, var14);
         if (var26 != null) {
            i[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(298618293370417L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = d(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  i[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(298618293370417L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 241 && var8 != 'n' && var8 != 'I' && var8 != 222) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'f') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'm') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 241) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'n') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'I') {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/bD" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
