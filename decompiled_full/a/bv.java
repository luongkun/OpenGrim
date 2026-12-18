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
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Function;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class bv extends A7<Set<Xp>, bv> {
   private static final String n;
   private static final String q;
   private final Set<CND> p;
   private final Lp<Xp> C;
   private JY w;
   private static int a;
   private static final long c = odd.vD(MethodHandles.lookup().lookupClass());
   private static final String[] d;
   private static final ConcurrentMap e;
   private static final Map i = new HashMap(13);
   private static final Object[] j = new Object[14];
   private static final String[] k = new String[14];

   public bv(N9 var1) {
      long var2 = c ^ 49993972498939L;
      super(var1, Set.of(Xp.X(li.V)));
      int var10000 = c<"T">(1356646819032251759L, var2);
      this.p = new LinkedHashSet<>();
      bv var5 = this;
      this.C = new Lp<>(var1x -> var5.y(var1x));
      int var4 = var10000;

      try {
         this.w = JY.L;
         if (c<"T">(1355965209130187135L, var2)) {
            c<"T">(++var4, 1355904062791033923L, var2);
         }
      } catch (Pl var6) {
         throw c<"T">(var6, 1355667433611258671L, var2);
      }
   }

   public bv(xr var1, N9 var2) {
      long var3 = c ^ 135883462569914L;
      int var10000 = c<"T">(-4858660562711080146L, var3);
      super(var1, var2, Set.of(Xp.X(li.V)));
      int var5 = var10000;
      this.p = new LinkedHashSet<>();
      bv var6 = this;
      this.C = new Lp<>(var1x -> var5.y(var1x));
      this.w = JY.L;
      if (var5 == 0) {
         label18: {
            try {
               if (c<"T">(-4859020622849001527L, var3)) {
                  var8 = false;
                  break label18;
               }
            } catch (Pl var7) {
               throw c<"T">(var7, -4859073159060896402L, var3);
            }

            var8 = true;
         }

         c<"T">(var8, -4858927685480505427L, var3);
      }
   }

   public bv D(ED var1) {
      Set var10000;
      label16: {
         try {
            switch (Us.g[var1.ordinal()]) {
               case 1:
                  var10000 = a.E.o;
                  break label16;
            }
         } catch (Pl var3) {
            throw a(var3);
         }

         var10000 = a.E.S;
      }

      Set var2 = var10000;
      this.p.clear();
      this.p.addAll(var2);
      return this.M(new Object[0]);
   }

   public final bv O(CND... var1) {
      Collections.addAll(this.p, var1);
      return this.M(new Object[0]);
   }

   public bv f(Function<Xp, List<AY>> var1) {
      this.C.A(var1);
      return this;
   }

   public Set<Xp> l() {
      return this.w.Q();
   }

   public boolean R(Xp param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bv.c J
      // 03: ldc2_w 77629291479713
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 1263731361483308597
      // 0b: lload 2
      // 0c: invokedynamic T (JJ)I bsm=a/bv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 1
      // 14: ifnull 6e
      // 17: aload 0
      // 18: iload 4
      // 1a: ifeq 4f
      // 1d: goto 2a
      // 20: ldc2_w 1263866331679811701
      // 23: lload 2
      // 24: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/bv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: getfield a/bv.w La/JY;
      // 2d: aload 1
      // 2e: invokevirtual a/JY.I (La/Xp;)Z
      // 31: ifeq 6e
      // 34: goto 41
      // 37: ldc2_w 1263866331679811701
      // 3a: lload 2
      // 3b: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/bv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: aload 0
      // 42: goto 4f
      // 45: ldc2_w 1263866331679811701
      // 48: lload 2
      // 49: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/bv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: getfield a/bv.C La/Lp;
      // 52: invokevirtual a/Lp.O ()Z
      // 55: iload 4
      // 57: ifeq 6b
      // 5a: ifeq 6e
      // 5d: goto 6a
      // 60: ldc2_w 1263866331679811701
      // 63: lload 2
      // 64: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/bv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: athrow
      // 6a: bipush 1
      // 6b: goto 6f
      // 6e: bipush 0
      // 6f: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (10 -> 22): 23 a/Pl
      // try (18 -> 28): 29 a/Pl
      // try (33 -> 38): 39 a/Pl
   }

   public List<AY> Z(Xp param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bv.c J
      // 03: ldc2_w 29328423342843
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -9092605597496479348
      // 0b: lload 2
      // 0c: invokedynamic T (JJ)I bsm=a/bv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 0
      // 14: iload 4
      // 16: ifne 3b
      // 19: aload 1
      // 1a: invokevirtual a/bv.R (La/Xp;)Z
      // 1d: ifeq 45
      // 20: goto 2d
      // 23: ldc2_w -9092631799803185105
      // 26: lload 2
      // 27: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/bv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: athrow
      // 2d: aload 0
      // 2e: goto 3b
      // 31: ldc2_w -9092631799803185105
      // 34: lload 2
      // 35: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/bv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: getfield a/bv.C La/Lp;
      // 3e: aload 1
      // 3f: invokevirtual a/Lp.C (Ljava/lang/Object;)Ljava/util/List;
      // 42: goto 48
      // 45: invokestatic java/util/List.of ()Ljava/util/List;
      // 48: areturn
      // try (8 -> 14): 15 a/Pl
      // try (11 -> 20): 21 a/Pl
   }

   public List<AY> E() {
      return this.C.g();
   }

   @Override
   public List<AY> H() {
      return this.C.g();
   }

   @Override
   public List<Er> R() {
      return this.C.D(var0 -> a.cb.q(var0.C()));
   }

   public void N(Xp var1) {
      try {
         if (this.f().contains(var1)) {
            return;
         }
      } catch (Pl var3) {
         throw a(var3);
      }

      LinkedHashSet var2 = new LinkedHashSet<>(this.f());
      var2.add(var1);
      this.A(var2);
   }

   public void u(Xp var1) {
      try {
         if (!this.f().contains(var1)) {
            return;
         }
      } catch (Pl var3) {
         throw a(var3);
      }

      LinkedHashSet var2 = new LinkedHashSet<>(this.f());
      var2.remove(var1);
      this.A(var2);
   }

   public boolean y(Xp var1) {
      return this.f().contains(var1);
   }

   public boolean C(CND param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bv.c J
      // 03: ldc2_w 57385246783195
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 2734773839255013967
      // 0b: lload 2
      // 0c: invokedynamic T (JJ)I bsm=a/bv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/bv.w La/JY;
      // 15: aload 1
      // 16: invokevirtual a/JY.t (La/CND;)Ljava/util/List;
      // 19: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 1e: astore 5
      // 20: istore 4
      // 22: aload 5
      // 24: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 29: ifeq 74
      // 2c: aload 5
      // 2e: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 33: checkcast a/Xp
      // 36: astore 6
      // 38: aload 0
      // 39: invokevirtual a/bv.f ()Ljava/lang/Object;
      // 3c: checkcast java/util/Set
      // 3f: aload 6
      // 41: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 46: iload 4
      // 48: ifeq 75
      // 4b: iload 4
      // 4d: ifeq 6e
      // 50: goto 5d
      // 53: ldc2_w 2733778501259877391
      // 56: lload 2
      // 57: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/bv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: ifeq 6f
      // 60: goto 6d
      // 63: ldc2_w 2733778501259877391
      // 66: lload 2
      // 67: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/bv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: bipush 1
      // 6e: ireturn
      // 6f: iload 4
      // 71: ifne 22
      // 74: bipush 0
      // 75: ireturn
      // try (21 -> 30): 31 a/Pl
      // try (28 -> 36): 37 a/Pl
   }

   public boolean Z(SI param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bv.c J
      // 03: ldc2_w 8765927370398
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 9058688941067129354
      // 0b: lload 2
      // 0c: invokedynamic T (JJ)I bsm=a/bv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 1
      // 14: ifnonnull 23
      // 17: bipush 0
      // 18: ireturn
      // 19: ldc2_w 9058259311963309130
      // 1c: lload 2
      // 1d: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/bv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: athrow
      // 23: aload 0
      // 24: getfield a/bv.w La/JY;
      // 27: aload 1
      // 28: invokevirtual a/JY.b (La/SI;)La/Xp;
      // 2b: astore 5
      // 2d: aload 5
      // 2f: iload 4
      // 31: ifeq 55
      // 34: ifnull 78
      // 37: goto 44
      // 3a: ldc2_w 9058259311963309130
      // 3d: lload 2
      // 3e: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/bv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: athrow
      // 44: aload 0
      // 45: invokevirtual a/bv.f ()Ljava/lang/Object;
      // 48: goto 55
      // 4b: ldc2_w 9058259311963309130
      // 4e: lload 2
      // 4f: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/bv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: checkcast java/util/Set
      // 58: aload 5
      // 5a: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 5f: iload 4
      // 61: ifeq 75
      // 64: ifeq 78
      // 67: goto 74
      // 6a: ldc2_w 9058259311963309130
      // 6d: lload 2
      // 6e: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/bv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: athrow
      // 74: bipush 1
      // 75: goto 79
      // 78: bipush 0
      // 79: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (21 -> 25): 26 a/Pl
      // try (24 -> 32): 33 a/Pl
      // try (37 -> 43): 44 a/Pl
   }

   protected Set<Xp> X(Set<Xp> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bv.c J
      // 03: ldc2_w 140082754014340
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 2283314742866341875
      // 0b: lload 2
      // 0c: invokedynamic T (JJ)I bsm=a/bv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 1
      // 14: iload 4
      // 16: ifne 3e
      // 19: invokeinterface java/util/Set.isEmpty ()Z 1
      // 1e: ifeq 41
      // 21: goto 2e
      // 24: ldc2_w 2283076824441611856
      // 27: lload 2
      // 28: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/bv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: athrow
      // 2e: invokestatic java/util/Set.of ()Ljava/util/Set;
      // 31: goto 3e
      // 34: ldc2_w 2283076824441611856
      // 37: lload 2
      // 38: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/bv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: goto 4c
      // 41: new java/util/LinkedHashSet
      // 44: dup
      // 45: aload 1
      // 46: invokespecial java/util/LinkedHashSet.<init> (Ljava/util/Collection;)V
      // 49: invokestatic java/util/Collections.unmodifiableSet (Ljava/util/Set;)Ljava/util/Set;
      // 4c: areturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 19): 20 a/Pl
   }

   @Override
   protected CJQ j() {
      long var1 = c ^ 103353311734564L;
      CJG var4 = new CJG();
      int var10000 = c<"T">(8650490881683675056L, var1);
      Iterator var5 = this.f().iterator();
      int var3 = var10000;

      while (true) {
         if (var5.hasNext()) {
            Xp var6 = (Xp)var5.next();

            try {
               if (var3 == 0) {
                  break;
               }

               var4.R(var6.d());
               if (var3 != 0) {
                  continue;
               }
            } catch (Pl var8) {
               throw c<"T">(var8, 8651200336945512944L, var1);
            }
         }

         try {
            if (!this.C.O()) {
               return var4;
            }
            break;
         } catch (Pl var7) {
            throw c<"T">(var7, 8651200336945512944L, var1);
         }
      }

      C0E var9 = new C0E();
      var9.w(b<"s">(11429, 2315276961793118730L ^ var1), var4);
      var9.w(b<"s">(8086, 4889892027074289978L ^ var1), this.C.K(this.w::I, Xp::d));
      return var9;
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
      // 00: getstatic a/bv.c J
      // 03: ldc2_w 94665335520603
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 112379154558307
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -1265265383774020052
      // 14: lload 2
      // 15: invokedynamic T (JJ)I bsm=a/bv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: istore 6
      // 1c: aload 1
      // 1d: iload 6
      // 1f: ifne 5a
      // 22: invokevirtual a/CJQ.p ()Z
      // 25: ifne 59
      // 28: goto 35
      // 2b: ldc2_w -1265450773165369457
      // 2e: lload 2
      // 2f: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/bv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: aload 0
      // 36: lload 4
      // 38: aload 1
      // 39: bipush 2
      // 3a: anewarray 184
      // 3d: dup_x1
      // 3e: swap
      // 3f: bipush 1
      // 40: swap
      // 41: aastore
      // 42: dup_x2
      // 43: dup_x2
      // 44: pop
      // 45: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 48: bipush 0
      // 49: swap
      // 4a: aastore
      // 4b: invokevirtual a/bv.h ([Ljava/lang/Object;)V
      // 4e: return
      // 4f: ldc2_w -1265450773165369457
      // 52: lload 2
      // 53: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/bv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: aload 1
      // 5a: invokevirtual a/CJQ.e ()La/C0E;
      // 5d: astore 7
      // 5f: iload 6
      // 61: ifne e6
      // 64: aload 7
      // 66: sipush 11429
      // 69: ldc2_w 2315289765832787061
      // 6c: lload 2
      // 6d: lxor
      // 6e: invokedynamic s (IJ)Ljava/lang/String; bsm=a/bv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: invokevirtual a/C0E.M (Ljava/lang/String;)Z
      // 76: ifeq bf
      // 79: goto 86
      // 7c: ldc2_w -1265450773165369457
      // 7f: lload 2
      // 80: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/bv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: athrow
      // 86: aload 0
      // 87: aload 7
      // 89: sipush 11429
      // 8c: ldc2_w 2315289765832787061
      // 8f: lload 2
      // 90: lxor
      // 91: invokedynamic s (IJ)Ljava/lang/String; bsm=a/bv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: invokevirtual a/C0E.k (Ljava/lang/String;)La/CJQ;
      // 99: lload 4
      // 9b: dup2_x1
      // 9c: pop2
      // 9d: bipush 2
      // 9e: anewarray 184
      // a1: dup_x1
      // a2: swap
      // a3: bipush 1
      // a4: swap
      // a5: aastore
      // a6: dup_x2
      // a7: dup_x2
      // a8: pop
      // a9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // ac: bipush 0
      // ad: swap
      // ae: aastore
      // af: invokevirtual a/bv.h ([Ljava/lang/Object;)V
      // b2: goto bf
      // b5: ldc2_w -1265450773165369457
      // b8: lload 2
      // b9: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/bv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: athrow
      // bf: aload 0
      // c0: getfield a/bv.C La/Lp;
      // c3: aload 7
      // c5: sipush 8086
      // c8: ldc2_w 4889898757612353349
      // cb: lload 2
      // cc: lxor
      // cd: invokedynamic s (IJ)Ljava/lang/String; bsm=a/bv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d2: invokevirtual a/C0E.k (Ljava/lang/String;)La/CJQ;
      // d5: aload 0
      // d6: getfield a/bv.w La/JY;
      // d9: dup
      // da: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // dd: pop
      // de: invokedynamic apply (La/JY;)Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/JY.z (Ljava/lang/String;)La/Xp;, (Ljava/lang/String;)La/Xp; ]
      // e3: invokevirtual a/Lp.E (La/CJQ;Ljava/util/function/Function;)V
      // e6: return
      // try (14 -> 19): 20 a/Pl
      // try (17 -> 43): 43 a/Pl
      // try (50 -> 60): 61 a/Pl
      // try (52 -> 91): 92 a/Pl
   }

   private bv M(Object[] var1) {
      this.w = new JY(this.p);
      this.C.O(this.w::I);
      return this;
   }

   private void h(Object[] param1) {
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
      // 04: checkcast a/CJQ
      // 07: astore 4
      // 09: dup
      // 0a: bipush 0
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 2
      // 13: pop
      // 14: getstatic a/bv.c J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: ldc2_w 5781143408293879910
      // 1d: lload 2
      // 1e: invokedynamic T (JJ)I bsm=a/bv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: istore 5
      // 25: aload 4
      // 27: invokevirtual a/CJQ.G ()Z
      // 2a: ifne 38
      // 2d: return
      // 2e: ldc2_w 5781029431351159237
      // 31: lload 2
      // 32: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/bv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: new java/util/LinkedHashSet
      // 3b: dup
      // 3c: invokespecial java/util/LinkedHashSet.<init> ()V
      // 3f: astore 6
      // 41: aload 4
      // 43: invokevirtual a/CJQ.n ()La/CJG;
      // 46: invokevirtual a/CJG.iterator ()Ljava/util/Iterator;
      // 49: astore 7
      // 4b: aload 7
      // 4d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 52: ifeq a2
      // 55: aload 7
      // 57: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 5c: checkcast a/CJQ
      // 5f: astore 8
      // 61: iload 5
      // 63: aload 0
      // 64: getfield a/bv.w La/JY;
      // 67: aload 8
      // 69: invokevirtual a/CJQ.s ()Ljava/lang/String;
      // 6c: invokevirtual a/JY.z (Ljava/lang/String;)La/Xp;
      // 6f: astore 9
      // 71: ifne b1
      // 74: aload 9
      // 76: ifnull 9d
      // 79: goto 86
      // 7c: ldc2_w 5781029431351159237
      // 7f: lload 2
      // 80: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/bv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: athrow
      // 86: aload 6
      // 88: aload 9
      // 8a: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 8f: pop
      // 90: goto 9d
      // 93: ldc2_w 5781029431351159237
      // 96: lload 2
      // 97: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/bv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: athrow
      // 9d: iload 5
      // 9f: ifeq 4b
      // a2: aload 0
      // a3: aload 6
      // a5: invokevirtual a/bv.A (Ljava/lang/Object;)La/A7;
      // a8: ldc2_w 7363666191539355841
      // ab: lload 2
      // ac: lcmp
      // ad: ifle 5c
      // b0: pop
      // b1: return
      // try (21 -> 25): 25 a/Pl
      // try (51 -> 54): 55 a/Pl
      // try (52 -> 63): 64 a/Pl
   }

   public static void Q(int var0) {
      a = var0;
   }

   public static int b() {
      return a;
   }

   public static int F() {
      int var0 = b();
      return var0 == 0 ? 2 : 0;
   }

   static {
      long var9 = c ^ 72042549714301L;
      a();
      c<"T">(63, 5645068009954769093L, var9);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[4];
      int var5 = 0;
      String var4 = "\u009eçìI\t\u0006¸\u0012Ó}RW\u0098¸B4Z8léë\u0082\u008a* ¡\u000f\u0003\u0013\u0081\u009cÌò·@È\u0082î\u0004\u0018\u001aÚ\u0084µ\u0093b\u0001øüHçì#\u000fò\u0015®";
      int var6 = "\u009eçìI\t\u0006¸\u0012Ó}RW\u0098¸B4Z8léë\u0082\u008a* ¡\u000f\u0003\u0013\u0081\u009cÌò·@È\u0082î\u0004\u0018\u001aÚ\u0084µ\u0093b\u0001øüHçì#\u000fò\u0015®"
         .length();
      char var3 = 24;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var4.substring(++var12, var12 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = b(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var19;
                  if ((var12 += var3) >= var6) {
                     d = var7;
                     e = new ConcurrentHashMap();
                     q = b<"s">(2628, 8868029365052342960L ^ var9);
                     n = b<"s">(30745, 7836787220641083630L ^ var9);
                     return;
                  }

                  var3 = var4.charAt(var12);
                  break;
               default:
                  var7[var5++] = var19;
                  if ((var12 += var3) < var6) {
                     var3 = var4.charAt(var12);
                     continue label27;
                  }

                  var4 = "TÑ=\u008c\u001f\u00181÷e<Ø+UµlÈ\u0010Z\u0000É=Þ×\u008bÿ¨²äÏUM\u0090Í";
                  var6 = "TÑ=\u008c\u001f\u00181÷e<Ø+UµlÈ\u0010Z\u0000É=Þ×\u008bÿ¨²äÏUM\u0090Í".length();
                  var3 = 16;
                  var12 = -1;
            }

            var13 = var4.substring(++var12, var12 + var3);
            var10001 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 18083;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = e.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])i.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            i.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/bv", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = d[var5].getBytes("ISO-8859-1");
      String var13 = b(((Cipher)var4[0]).doFinal(var9));
      var10000 = e.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/bv" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      }

      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 29;
         case 1 -> 18;
         case 2 -> 35;
         case 3 -> 40;
         case 4 -> 1;
         case 5 -> 42;
         case 6 -> 52;
         case 7 -> 7;
         case 8 -> 60;
         case 9 -> 31;
         case 10 -> 10;
         case 11 -> 17;
         case 12 -> 39;
         case 13 -> 23;
         case 14 -> 8;
         case 15 -> 41;
         case 16 -> 59;
         case 17 -> 12;
         case 18 -> 5;
         case 19 -> 46;
         case 20 -> 13;
         case 21 -> 27;
         case 22 -> 20;
         case 23 -> 34;
         case 24 -> 28;
         case 25 -> 4;
         case 26 -> 44;
         case 27 -> 43;
         case 28 -> 61;
         case 29 -> 16;
         case 30 -> 30;
         case 31 -> 56;
         case 32 -> 0;
         case 33 -> 26;
         case 34 -> 57;
         case 35 -> 25;
         case 36 -> 36;
         case 37 -> 37;
         case 38 -> 3;
         case 39 -> 63;
         case 40 -> 22;
         case 41 -> 9;
         case 42 -> 14;
         case 43 -> 51;
         case 44 -> 33;
         case 45 -> 24;
         case 46 -> 45;
         case 47 -> 38;
         case 48 -> 54;
         case 49 -> 48;
         case 50 -> 6;
         case 51 -> 55;
         case 52 -> 15;
         case 53 -> 58;
         case 54 -> 2;
         case 55 -> 47;
         case 56 -> 21;
         case 57 -> 50;
         case 58 -> 11;
         case 59 -> 19;
         case 60 -> 32;
         case 61 -> 49;
         case 62 -> 53;
         default -> 62;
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

      k[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      j[0] = "Z\u001d9\u0005";
      j[1] = "P2u5";
      j[2] = int.class;
      k[2] = "java/lang/Integer";
      j[3] = "d\u00160E";
      j[4] = boolean.class;
      k[4] = "java/lang/Boolean";
      j[5] = void.class;
      k[5] = "java/lang/Void";
      j[6] = "pz</>){u-`_'p~):";
      j[7] = "0\u0015Ga%\u001bk\u0006Z\u000b.\"7\u001bEt;\u00186\u0000\\uD";
      j[8] = "c`7\u0014\u000e28\"p\u0000w\u0002Yfe\u000b\u0011$<:uJ\fK";
      j[9] = "[\u00111y\u0006H\u0000\u0002,\u0013\u000eq\\\f&.\rNU\u00028ogH\t\u0005~yXA\u0007\u001b?\u0013";
      j[10] = "e\u00077 .t>\u0014*J\u0001Mb\t550wc\u0012,4O";
      j[11] = "\u00001c^@X[s$J9Y:71A_N_k!\u0000B!\u0001w%BZXCpkU9";
      j[12] = "^\u0018$'#_\u0005\u000b9M\u001bfY\u0016&2=\\X\r?3B]\u001b\u0016/.;\u001f\u001cX8M";
      j[13] = "PNC\u0012k\u0001\u000b\f\u0004\u0006\u0012\u0018jH\u0011\rt\u0017\u000f\u0014\u0001Lix";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4], false, bv.class.getClassLoader());
            j[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = f(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            j[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  j[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(428411656475999L, 0L);
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = f(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = e(var23, var10, var15, var13, var14);
         if (var26 != null) {
            j[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(428411656475999L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = f(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  j[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(428411656475999L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 221 && var8 != 200 && var8 != 'I' && var8 != 'y') {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)j[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'h') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'T') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)j[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 221) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 200) {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/bv" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
