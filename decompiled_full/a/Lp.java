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
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.Map.Entry;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class Lp<K> {
   private final Consumer<List<AY>> r;
   private final Map<K, List<AY>> o;
   private Function<K, List<AY>> i;
   private List<AY> z;
   private static String[] M;
   private static final long a = odd.sD(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[14];
   private static final String[] c = new String[14];

   public Lp(Consumer<List<AY>> var1) {
      long var2 = a ^ 76298310183619L;
      a<"µ">(3441092228456715640L, var2);
      super();
      this.o = new LinkedHashMap<>();
      this.z = List.of();
      this.r = var1;

      try {
         if (!a<"µ">(3440821267839833373L, var2)) {
            a<"µ">(new String[1], 3440957775554957893L, var2);
         }
      } catch (Pl var5) {
         throw a<"µ">(var5, 3440769704104114066L, var2);
      }
   }

   public void A(Function<K, List<AY>> var1) {
      this.i = var1;
      this.o.clear();
      this.z = List.of();
   }

   public boolean O() {
      try {
         if (this.i != null) {
            return true;
         }
      } catch (Pl var1) {
         throw a(var1);
      }

      return false;
   }

   public List<AY> C(K var1) {
      long var2 = a ^ 69819137217734L;
      long var4 = var2 ^ 75861797848904L;
      long var6 = var2 ^ 29845691705139L;
      String[] var10000 = a<"µ">(-7943138343096243331L, var2);
      List var9 = this.o.get(var1);
      String[] var8 = var10000;

      try {
         if (var8 == null) {
            return var9;
         }

         if (var9 != null) {
            return var9;
         }
      } catch (Pl var10) {
         throw a<"µ">(var10, -7942824495599941225L, var2);
      }

      var9 = this.L(new Object[]{var1, var6});
      this.o.put((K)var1, var9);
      this.z = this.T(new Object[]{var4});
      return var9;
   }

   public List<AY> g() {
      return this.z;
   }

   public List<Er> D(Function<K, int[]> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Lp.a J
      // 03: ldc2_w 9430868014346
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 8072837370977733297
      // 0b: lload 2
      // 0c: invokedynamic µ (JJ)[Ljava/lang/String; bsm=a/Lp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: new java/util/ArrayList
      // 14: dup
      // 15: aload 0
      // 16: getfield a/Lp.o Ljava/util/Map;
      // 19: invokeinterface java/util/Map.size ()I 1
      // 1e: invokespecial java/util/ArrayList.<init> (I)V
      // 21: astore 5
      // 23: astore 4
      // 25: aload 0
      // 26: getfield a/Lp.o Ljava/util/Map;
      // 29: invokeinterface java/util/Map.entrySet ()Ljava/util/Set; 1
      // 2e: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 33: astore 6
      // 35: aload 6
      // 37: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 3c: ifeq ce
      // 3f: aload 6
      // 41: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 46: checkcast java/util/Map$Entry
      // 49: astore 7
      // 4b: aload 7
      // 4d: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 52: checkcast java/util/List
      // 55: invokeinterface java/util/List.isEmpty ()Z 1
      // 5a: aload 4
      // 5c: ifnull a4
      // 5f: ifne a5
      // 62: goto 6f
      // 65: ldc2_w 8073085131778713691
      // 68: lload 2
      // 69: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Lp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: aload 5
      // 71: new a/Er
      // 74: dup
      // 75: aload 1
      // 76: aload 7
      // 78: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 7d: invokeinterface java/util/function/Function.apply (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 82: checkcast [I
      // 85: aload 7
      // 87: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 8c: checkcast java/util/List
      // 8f: invokespecial a/Er.<init> ([ILjava/util/List;)V
      // 92: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 97: goto a4
      // 9a: ldc2_w 8073085131778713691
      // 9d: lload 2
      // 9e: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Lp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: athrow
      // a4: pop
      // a5: aload 4
      // a7: ifnonnull 35
      // aa: ldc2_w 8072730175771165382
      // ad: lload 2
      // ae: invokedynamic µ (JJ)Z bsm=a/Lp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: ifeq c4
      // b6: bipush 0
      // b7: goto c5
      // ba: ldc2_w 8073085131778713691
      // bd: lload 2
      // be: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Lp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c3: athrow
      // c4: bipush 1
      // c5: ldc2_w 8073128995765690167
      // c8: lload 2
      // c9: invokedynamic µ (ZJJ)V bsm=a/Lp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ce: aload 5
      // d0: areturn
      // try (27 -> 34): 35 a/Pl
      // try (33 -> 52): 53 a/Pl
      // try (60 -> 66): 66 a/Pl
   }

   public void O(Predicate<K> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Lp.a J
      // 03: ldc2_w 132715339708689
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 4169506351775
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w 4328815721925838506
      // 14: lload 2
      // 15: invokedynamic µ (JJ)[Ljava/lang/String; bsm=a/Lp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: astore 6
      // 1c: aload 0
      // 1d: aload 6
      // 1f: ifnull 53
      // 22: getfield a/Lp.o Ljava/util/Map;
      // 25: invokeinterface java/util/Map.keySet ()Ljava/util/Set; 1
      // 2a: aload 1
      // 2b: invokeinterface java/util/function/Predicate.negate ()Ljava/util/function/Predicate; 1
      // 30: invokeinterface java/util/Set.removeIf (Ljava/util/function/Predicate;)Z 2
      // 35: ifeq 69
      // 38: goto 45
      // 3b: ldc2_w 4328570572382151744
      // 3e: lload 2
      // 3f: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Lp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: aload 0
      // 46: goto 53
      // 49: ldc2_w 4328570572382151744
      // 4c: lload 2
      // 4d: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Lp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: aload 0
      // 54: lload 4
      // 56: bipush 1
      // 57: anewarray 5
      // 5a: dup_x2
      // 5b: dup_x2
      // 5c: pop
      // 5d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 60: bipush 0
      // 61: swap
      // 62: aastore
      // 63: invokevirtual a/Lp.T ([Ljava/lang/Object;)Ljava/util/List;
      // 66: putfield a/Lp.z Ljava/util/List;
      // 69: return
      // try (14 -> 23): 24 a/Pl
      // try (17 -> 29): 30 a/Pl
   }

   public C0E K(Predicate<K> var1, Function<K, String> var2) {
      long var3 = a ^ 121887722715565L;
      C0E var6 = new C0E();
      String[] var10000 = a<"µ">(-238940808361556458L, var3);
      Iterator var7 = this.o.entrySet().iterator();
      String[] var5 = var10000;

      while (var7.hasNext()) {
         Entry var8 = (Entry)var7.next();

         label36: {
            try {
               var11 = var1;
               if (var5 == null) {
                  break label36;
               }

               if (!var1.test(var8.getKey())) {
                  continue;
               }
            } catch (Pl var10) {
               throw a<"µ">(var10, -239189479761648388L, var3);
            }

            var11 = var8.getValue();
         }

         try {
            if (((List)var11).isEmpty() && var5 != null) {
               continue;
            }
         } catch (Pl var9) {
            throw a<"µ">(var9, -239189479761648388L, var3);
         }

         var6.w((String)var2.apply(var8.getKey()), Xj.p((Iterable<? extends AY>)var8.getValue()));
         if (var5 == null) {
            break;
         }
      }

      return var6;
   }

   public void E(CJQ param1, Function<String, K> param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Lp.a J
      // 03: ldc2_w 2102630449129
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -4977757782844145582
      // 0b: lload 3
      // 0c: invokedynamic µ (JJ)[Ljava/lang/String; bsm=a/Lp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: aload 1
      // 14: aload 5
      // 16: ifnull 2a
      // 19: ifnull 42
      // 1c: goto 29
      // 1f: ldc2_w -4978072576893148488
      // 22: lload 3
      // 23: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Lp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: athrow
      // 29: aload 1
      // 2a: aload 5
      // 2c: ifnull 4e
      // 2f: invokevirtual a/CJQ.p ()Z
      // 32: ifne 4d
      // 35: goto 42
      // 38: ldc2_w -4978072576893148488
      // 3b: lload 3
      // 3c: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Lp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: return
      // 43: ldc2_w -4978072576893148488
      // 46: lload 3
      // 47: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Lp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: aload 1
      // 4e: invokevirtual a/CJQ.e ()La/C0E;
      // 51: invokevirtual a/C0E.O ()Ljava/util/Set;
      // 54: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 59: astore 6
      // 5b: aload 6
      // 5d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 62: ifeq e1
      // 65: aload 6
      // 67: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 6c: checkcast java/util/Map$Entry
      // 6f: astore 7
      // 71: aload 7
      // 73: aload 5
      // 75: ifnull b5
      // 78: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 7d: checkcast a/CJQ
      // 80: invokevirtual a/CJQ.p ()Z
      // 83: ifne a5
      // 86: goto 93
      // 89: ldc2_w -4978072576893148488
      // 8c: lload 3
      // 8d: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Lp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: athrow
      // 93: aload 5
      // 95: ifnonnull 5b
      // 98: goto a5
      // 9b: ldc2_w -4978072576893148488
      // 9e: lload 3
      // 9f: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Lp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: athrow
      // a5: aload 2
      // a6: aload 7
      // a8: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // ad: checkcast java/lang/String
      // b0: invokeinterface java/util/function/Function.apply (Ljava/lang/Object;)Ljava/lang/Object; 2
      // b5: astore 8
      // b7: aload 8
      // b9: ifnull dc
      // bc: aload 0
      // bd: aload 8
      // bf: invokevirtual a/Lp.C (Ljava/lang/Object;)Ljava/util/List;
      // c2: aload 7
      // c4: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // c9: checkcast a/CJQ
      // cc: invokestatic a/Xj.z (Ljava/lang/Iterable;La/CJQ;)V
      // cf: goto dc
      // d2: ldc2_w -4978072576893148488
      // d5: lload 3
      // d6: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Lp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // db: athrow
      // dc: aload 5
      // de: ifnonnull 5b
      // e1: return
      // try (8 -> 12): 13 a/Pl
      // try (18 -> 22): 23 a/Pl
      // try (20 -> 28): 28 a/Pl
      // try (44 -> 51): 52 a/Pl
      // try (47 -> 58): 59 a/Pl
      // try (69 -> 78): 79 a/Pl
   }

   private List L(Object[] param1) {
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
      // 0b: pop
      // 0c: getstatic a/Lp.a J
      // 0f: lload 3
      // 10: lxor
      // 11: lstore 3
      // 12: ldc2_w 8355915275630758223
      // 15: lload 3
      // 16: invokedynamic µ (JJ)[Ljava/lang/String; bsm=a/Lp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 0
      // 1c: getfield a/Lp.i Ljava/util/function/Function;
      // 1f: aload 1
      // 20: bipush 0
      // 21: aaload
      // 22: invokeinterface java/util/function/Function.apply (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 27: checkcast java/util/List
      // 2a: astore 6
      // 2c: astore 5
      // 2e: new java/util/ArrayList
      // 31: dup
      // 32: invokespecial java/util/ArrayList.<init> ()V
      // 35: astore 7
      // 37: aload 5
      // 39: ifnull b7
      // 3c: aload 6
      // 3e: ifnull a6
      // 41: goto 4e
      // 44: ldc2_w 8356159029276535717
      // 47: lload 3
      // 48: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Lp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: aload 6
      // 50: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 55: astore 8
      // 57: aload 8
      // 59: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 5e: ifeq a6
      // 61: aload 8
      // 63: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 68: checkcast a/AY
      // 6b: astore 9
      // 6d: lconst_1
      // 6e: lload 3
      // 6f: lcmp
      // 70: ifgt 78
      // 73: aload 5
      // 75: ifnull b7
      // 78: aload 9
      // 7a: ifnull a1
      // 7d: goto 8a
      // 80: ldc2_w 8356159029276535717
      // 83: lload 3
      // 84: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Lp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: athrow
      // 8a: aload 7
      // 8c: aload 9
      // 8e: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 93: pop
      // 94: goto a1
      // 97: ldc2_w 8356159029276535717
      // 9a: lload 3
      // 9b: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Lp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0: athrow
      // a1: aload 5
      // a3: ifnonnull 57
      // a6: lload 3
      // a7: lconst_0
      // a8: lcmp
      // a9: ifle b7
      // ac: aload 0
      // ad: getfield a/Lp.r Ljava/util/function/Consumer;
      // b0: aload 7
      // b2: invokeinterface java/util/function/Consumer.accept (Ljava/lang/Object;)V 2
      // b7: aload 7
      // b9: areturn
      // try (28 -> 32): 33 a/Pl
      // try (51 -> 55): 56 a/Pl
      // try (53 -> 64): 65 a/Pl
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private List T(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      ArrayList var5 = new ArrayList();
      String[] var10000 = a<"µ">(1408909191889955124L, var2);
      Iterator var6 = this.o.values().iterator();
      String[] var4 = var10000;

      label24:
      while (true) {
         List var9;
         if (var6.hasNext()) {
            var9 = (List)var6.next();
         } else {
            var9 = var5;
            if (var2 >= 1L) {
               var10 = Collections.unmodifiableList(var5);
               break;
            }
         }

         do {
            if (var4 == null) {
               return var9;
            }

            List var7 = var9;
            var5.addAll(var7);
            if (var4 != null) {
               continue label24;
            }

            var9 = var5;
         } while (var2 < 1L);

         var10 = Collections.unmodifiableList(var5);
         break;
      }

      return var10;
   }

   public static void o(String[] var0) {
      M = var0;
   }

   public static String[] e() {
      return M;
   }

   static {
      long var0 = a ^ 50007591964145L;
      a();
      if (a<"µ">(-8578408163740962230L, var0) == null) {
         a<"µ">(new String[4], -8578560408577641097L, var0);
      }
   }

   private static Pl a(Pl var0) {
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
         case 0 -> 10;
         case 1 -> 52;
         case 2 -> 13;
         case 3 -> 33;
         case 4 -> 21;
         case 5 -> 47;
         case 6 -> 34;
         case 7 -> 46;
         case 8 -> 36;
         case 9 -> 18;
         case 10 -> 57;
         case 11 -> 7;
         case 12 -> 61;
         case 13 -> 37;
         case 14 -> 44;
         case 15 -> 16;
         case 16 -> 56;
         case 17 -> 4;
         case 18 -> 8;
         case 19 -> 15;
         case 20 -> 9;
         case 21 -> 41;
         case 22 -> 50;
         case 23 -> 60;
         case 24 -> 49;
         case 25 -> 0;
         case 26 -> 32;
         case 27 -> 25;
         case 28 -> 43;
         case 29 -> 3;
         case 30 -> 14;
         case 31 -> 51;
         case 32 -> 30;
         case 33 -> 42;
         case 34 -> 63;
         case 35 -> 35;
         case 36 -> 28;
         case 37 -> 19;
         case 38 -> 59;
         case 39 -> 40;
         case 40 -> 26;
         case 41 -> 29;
         case 42 -> 48;
         case 43 -> 6;
         case 44 -> 17;
         case 45 -> 31;
         case 46 -> 24;
         case 47 -> 20;
         case 48 -> 54;
         case 49 -> 38;
         case 50 -> 58;
         case 51 -> 2;
         case 52 -> 11;
         case 53 -> 23;
         case 54 -> 12;
         case 55 -> 53;
         case 56 -> 22;
         case 57 -> 62;
         case 58 -> 39;
         case 59 -> 27;
         case 60 -> 45;
         case 61 -> 55;
         case 62 -> 1;
         default -> 5;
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
      b[0] = "*K\u0017\u000f";
      b[1] = "Q]-\u00033y$}&\f\"6Ye5\u000b+\u007f1";
      b[2] = void.class;
      c[2] = "java/lang/Void";
      b[3] = "\u0001xlYo[tXgV~\u0014\t@tQw]a";
      b[4] = "+B\rK";
      b[5] = ";\u001aa?";
      b[6] = boolean.class;
      c[6] = "java/lang/Boolean";
      b[7] = "F\u0006\u0002%:WM\t\u0013j[YF\u0002\u00170";
      b[8] = "1`\u0005!C9hfAYHAk%\u0007?\u00100;sY9!zi%XhP*?{^Y";
      b[9] = "sY\u0000D#X:Z\u0017\u001bJmH\n\r\u0007*I\"J\u0015\u0016s$";
      b[10] = "\tZLw7\u0019P\\\b\u000f2aR@\u001ddn\u001e\u0017Z\u001dkUX\u0013\\\u0011f0P\u0005HJ\u000f";
      b[11] = "\u0010\t\u0010\u0002FqY\n\u0007]/u+Z\u001dAO`A\u001a\u0005P\u0016\r\u0012\u001d\u001bXFh\u001a\u000b\u000f\u0003/";
      b[12] = "\u001d\u0017'\u001b\u0002]D\u0011cc\r%F\rv\b[Z\u0003\u0017v\u0007`";
      b[13] = "bI^\u0006$Y+JIYMEY\u001aSE-H3ZKTt%";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, Lp.class.getClassLoader());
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
            var12 = b(543399832180694L, 0L);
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
            var23 = b(543399832180694L, 0L);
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
            var23 = b(543399832180694L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 220 && var8 != 'U' && var8 != 'n' && var8 != 241) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'E') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 181) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 220) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'U') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'n') {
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
         throw new RuntimeException("a/Lp" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
